import java.io.IOException;
import java.nio.file.*;
import java.util.*;
import java.util.jar.JarFile;
import org.objectweb.asm.*;
import org.objectweb.asm.commons.*;

/** Load only explicitly named method bodies into a new subclass of the test fixture. */
public final class MethodFixture extends ClassLoader implements Opcodes {
    private MethodFixture() { super(MethodFixture.class.getClassLoader()); }

    public static byte[] bytes(Path source, String owner) throws IOException {
        String file = owner + ".class";
        if (Files.isDirectory(source)) return Files.readAllBytes(source.resolve(file));
        try (var jar = new JarFile(source.toFile())) {
            var entry = Objects.requireNonNull(jar.getJarEntry(file), file);
            try (var stream = jar.getInputStream(entry)) { return stream.readAllBytes(); }
        }
    }

    /** javac renumbers lambda helpers when unrelated methods change. */
    public static String[] withLambdas(Path source, String owner, String method, String... signatures) throws IOException {
        var result = new ArrayList<>(List.of(signatures));
        new ClassReader(bytes(source, owner)).accept(new ClassVisitor(ASM9) {
            @Override public MethodVisitor visitMethod(int flags, String name, String desc, String signature, String[] exceptions) {
                if ((flags & ACC_SYNTHETIC) != 0 && name.startsWith("lambda$" + method + "$")) result.add(name + desc);
                return null;
            }
        }, ClassReader.SKIP_CODE);
        return result.toArray(String[]::new);
    }

    /** Only follow synthetic targets reachable from the selected descriptors, even for overloaded names. */
    public static String[] withClosures(Path source, String owner, String... signatures) throws IOException {
        var edges = new HashMap<String, Set<String>>();
        new ClassReader(bytes(source, owner)).accept(new ClassVisitor(ASM9) {
            @Override public MethodVisitor visitMethod(int flags, String name, String desc, String signature, String[] exceptions) {
                return new MethodVisitor(ASM9) {
                    @Override public void visitInvokeDynamicInsn(String call, String type, Handle bootstrap, Object... args) {
                        for (Object arg : args) {
                            if (arg instanceof Handle h && owner.equals(h.getOwner()) && h.getName().startsWith("lambda$")) {
                                edges.computeIfAbsent(name + desc, key -> new LinkedHashSet<>()).add(h.getName() + h.getDesc());
                            }
                        }
                    }
                };
            }
        }, ClassReader.SKIP_DEBUG | ClassReader.SKIP_FRAMES);
        var selected = new LinkedHashSet<>(List.of(signatures));
        var work = new ArrayDeque<>(selected);
        while (!work.isEmpty()) {
            for (String candidate : edges.getOrDefault(work.remove(), Set.of())) {
                if (selected.add(candidate)) work.add(candidate);
            }
        }
        return selected.toArray(String[]::new);
    }

    public static Class<?> extract(Path source, String owner, Class<?> parent,
                                    Map<String, Class<?>> types, String... signatures) throws IOException {
        return extractWith(source, owner, parent, types, List.of(), signatures);
    }

    /** Optionally load complete, explicitly selected companion classes in the same isolated loader. */
    public static Class<?> extractWith(Path source, String owner, Class<?> parent,
                                        Map<String, Class<?>> types, List<String> companions,
                                        String... signatures) throws IOException {
        var reader = new ClassReader(bytes(source, owner));
        if (!reader.getClassName().equals(owner)) throw new AssertionError(reader.getClassName());
        String base = Type.getInternalName(parent);
        String lifted = base + "$Subject";
        var missing = new LinkedHashSet<>(List.of(signatures));
        var mapper = new Remapper(ASM9) {
            @Override public String map(String type) {
                if (owner.equals(type)) return lifted;
                Class<?> alias = types.get(type);
                return alias == null ? type : Type.getInternalName(alias);
            }
        };
        var writer = new ClassWriter(0);
        writer.visit(V25, ACC_PUBLIC | ACC_SUPER, lifted, null, base, null);
        var ctor = writer.visitMethod(ACC_PUBLIC, "<init>", "()V", null, null);
        ctor.visitCode();
        ctor.visitVarInsn(ALOAD,0);
        ctor.visitMethodInsn(INVOKESPECIAL, base, "<init>", "()V", false);
        ctor.visitInsn(RETURN);
        ctor.visitMaxs(1,1);
        ctor.visitEnd();
        reader.accept(new ClassVisitor(ASM9) {
            @Override public MethodVisitor visitMethod(int flags, String name, String desc, String signature, String[] exceptions) {
                if (!missing.remove(name + desc)) return null;
                if ((flags & (ACC_NATIVE | ACC_ABSTRACT)) != 0 || name.startsWith("<"))
                    throw new IllegalArgumentException(name + desc);
                var m = writer.visitMethod(flags, name, mapper.mapMethodDesc(desc), null, null);
                return new MethodRemapper(m, mapper);
            }
        }, ClassReader.SKIP_DEBUG);
        if (!missing.isEmpty()) throw new AssertionError("Missing signatures " + missing);
        writer.visitEnd();
        var loader = new MethodFixture();
        for (String companion : companions) {
            byte[] extra = bytes(source, companion);
            loader.defineClass(companion.replace('/', '.'), extra, 0, extra.length);
        }
        var data = writer.toByteArray();
        return loader.defineClass(lifted.replace('/', '.'), data, 0, data.length);
    }
}
