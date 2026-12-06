import java.io.*;
import java.lang.reflect.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.*;
import java.util.jar.JarFile;
import kotlin.Unit;
import org.objectweb.asm.*;

// Isolated callback probe. It does NOT run the native File resolver or real cache I/O.
public class R2010CacheInitProbe implements Opcodes {
    private static final String PREFIX = "me.octo.client.utils.";
    private static final String OWNER = PREFIX + "IIllIlllllIlllIIIlIIllIIlllIllllIllIIIIllIIIIIllIIlIlIlllllIlIIIllIlIllllIIIIlllIIIII";
    private static final String ENUM = OWNER + "$llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll";
    private static final String COUNTER = PREFIX + "llIIlIllllIllllIlIIIlllIllllIlllIlIllIIIIlIlIlllIIIllIIlllIIllllIlllIIIllIlIIIIIIIlll";
    private static final List<Integer> visits = new ArrayList<>();
    private static int gate, gateReads;
    private static Throwable failure;

    public static int readGate() { gateReads++; return gate; }
    public static File visit(Enum<?> kind) throws Throwable {
        visits.add(kind.ordinal());
        if (kind.ordinal() == 0 && failure != null) throw failure;
        return new File("not-opened");
    }

    private static String internal(String name) { return name.replace('.', '/'); }

    private static byte[] ownerFixture(byte[] original) {
        ClassWriter writer = new ClassWriter(0);
        int[] replaced = {0, 0};
        new ClassReader(original).accept(new ClassVisitor(ASM9, writer) {
            public MethodVisitor visitMethod(int access, String name, String desc, String signature, String[] errors) {
                if (name.equals("<clinit>")) { replaced[0]++; return null; }
                if (name.equals("a") && desc.equals("(L" + internal(ENUM) + ";)Ljava/io/File;")) {
                    if ((access & ACC_NATIVE) == 0) throw new AssertionError("Expected native file resolver");
                    replaced[1]++;
                    MethodVisitor mv = super.visitMethod(access & ~ACC_NATIVE, name, desc, signature, errors);
                    mv.visitCode();
                    mv.visitVarInsn(ALOAD, 0);
                    mv.visitMethodInsn(INVOKESTATIC, "R2010CacheInitProbe", "visit", "(Ljava/lang/Enum;)Ljava/io/File;", false);
                    mv.visitInsn(ARETURN);
                    mv.visitMaxs(1, 1);
                    mv.visitEnd();
                    return null;
                }
                return super.visitMethod(access, name, desc, signature, errors);
            }
        }, 0);
        if (!Arrays.equals(replaced, new int[]{1, 1})) throw new AssertionError(Arrays.toString(replaced));
        return writer.toByteArray();
    }

    private static byte[] counterFixture() {
        ClassWriter writer = new ClassWriter(0);
        writer.visit(V25, ACC_PUBLIC | ACC_SUPER, internal(COUNTER), null, "java/lang/Object", null);
        MethodVisitor mv = writer.visitMethod(ACC_PUBLIC | ACC_STATIC, "c", "()I", null, null);
        mv.visitCode();
        mv.visitMethodInsn(INVOKESTATIC, "R2010CacheInitProbe", "readGate", "()I", false);
        mv.visitInsn(IRETURN);
        mv.visitMaxs(1, 0);
        mv.visitEnd();
        writer.visitEnd();
        return writer.toByteArray();
    }

    private static void run(Method callback, String label, int value, Throwable injected, List<Integer> expected, String expectedErr) throws Exception {
        gate = value; gateReads = 0; failure = injected; visits.clear();
        PrintStream saved = System.err;
        ByteArrayOutputStream bytes = new ByteArrayOutputStream();
        Object result = null;
        Throwable actual = null;
        try (PrintStream recorder = new PrintStream(bytes, true, StandardCharsets.UTF_8)) {
            System.setErr(recorder);
            try { result = callback.invoke(null); }
            catch (InvocationTargetException e) { actual = e.getCause(); }
            finally { System.setErr(saved); }
        }
        Throwable expectedFailure = injected instanceof Error ? injected : null;
        if (gateReads != 1 || !visits.equals(expected) || actual != expectedFailure
                || (expectedFailure == null && result != Unit.INSTANCE)
                || !bytes.toString(StandardCharsets.UTF_8).equals(expectedErr)) {
            throw new AssertionError(label + ": reads=" + gateReads + ", visits=" + visits + ", result=" + result + ", thrown=" + actual + ", stderr=" + bytes);
        }
        System.out.println(label + ": gateReads=1, visits=" + visits + ", " + (actual == null ? "Unit" : "propagated Error") + ", stderr=" + bytes.toString(StandardCharsets.UTF_8).stripTrailing());
    }

    public static void main(String[] args) throws Exception {
        Path compiled = Path.of(args[0]);
        boolean requireLabels = Arrays.asList(args).contains("--require-labels");
        ClassLoader isolated = new ClassLoader(R2010CacheInitProbe.class.getClassLoader()) {
            @Override protected Class<?> findClass(String name) throws ClassNotFoundException {
                try {
                    byte[] content;
                    if (name.equals(COUNTER)) content = counterFixture();
                    else if (name.equals(OWNER)) content = ownerFixture(Files.readAllBytes(compiled.resolve(internal(name) + ".class")));
                    else if (name.equals(ENUM)) content = Files.readAllBytes(compiled.resolve(internal(name) + ".class"));
                    else return super.findClass(name);
                    return defineClass(name, content, 0, content.length);
                } catch (IOException e) { throw new ClassNotFoundException(name, e); }
            }
        };
        Method callback = Class.forName(OWNER, true, isolated).getDeclaredMethod("lambda$init$0");
        callback.setAccessible(true);
        Class<?> types = Class.forName(ENUM, true, isolated);
        Object[] entries = (Object[]) types.getMethod("a").invoke(null);
        if (entries.length != 9) throw new AssertionError("Expected nine rebuilt enum entries");
        List<Integer> all = Arrays.stream(entries).map(entry -> ((Enum<?>) entry).ordinal()).toList();
        try (JarFile original = new JarFile(args[1])) {
            ClassLoader originalEnum = new ClassLoader(R2010CacheInitProbe.class.getClassLoader()) {
                @Override protected Class<?> findClass(String name) throws ClassNotFoundException {
                    if (!name.equals(ENUM)) return super.findClass(name);
                    try (InputStream input = original.getInputStream(original.getJarEntry(internal(name) + ".class"))) {
                        byte[] bytes = input.readAllBytes();
                        return defineClass(name, bytes, 0, bytes.length);
                    } catch (IOException e) { throw new ClassNotFoundException(name, e); }
                }
            };
            Class<?> originalType = Class.forName(ENUM, true, originalEnum);
            Object[] originalEntries = (Object[]) originalType.getMethod("a").invoke(null);
            if (originalEntries.length != entries.length) throw new AssertionError("Enum array sizes differ");
            if (requireLabels) {
                try {
                    originalType.getMethod("a", String.class).invoke(null, "HUB");
                    throw new AssertionError("Original lookup unexpectedly accepted HUB in isolated JDK");
                } catch (InvocationTargetException e) {
                    if (originalType.getEnumConstants() != null || !(e.getCause() instanceof IllegalArgumentException)
                            || !e.getCause().getMessage().endsWith("is not an enum class")) throw e;
                    System.out.println("original-valueOf: IllegalArgumentException (renamed values() not visible to JDK)");
                }
            }
            var originalLabel = originalType.getMethod("b");
            var currentLabel = types.getMethod("b");
            for (int i = 0; i < entries.length; i++) {
                Enum<?> reference = (Enum<?>) originalEntries[i];
                Enum<?> rebuilt = (Enum<?>) entries[i];
                var field = originalType.getField(rebuilt.name());
                if (field.get(null) != reference || reference.ordinal() != rebuilt.ordinal()) {
                    throw new AssertionError("Rebuilt enum field order/ordinal differs at " + i);
                }
                String originalText = (String) originalLabel.invoke(reference);
                String rebuiltText = (String) currentLabel.invoke(rebuilt);
                if (requireLabels && (originalText != rebuiltText || rebuiltText != rebuiltText.intern())) {
                    throw new AssertionError("Label value or intern identity differs at " + i);
                }
                System.out.printf("enum[%d]: original-name=%s, name-match=%b, original-label=%s, label-match=%b%n",
                        i, reference.name(), reference.name().equals(rebuilt.name()), originalText, originalText == rebuiltText);
            }
        }
        if (requireLabels) {
            // Negative acceptance case: the inherited name() and Enum.valueOf still depend on javac's enum name.
            try {
                types.getMethod("a", String.class).invoke(null, "HUB");
                throw new AssertionError("Expected existing raw name/valueOf gap; update this test when fixing it");
            } catch (InvocationTargetException e) {
                if (!(e.getCause() instanceof IllegalArgumentException)
                        || !e.getCause().getMessage().startsWith("No enum constant ")) throw e;
                if (types.getMethod("a", String.class).invoke(null, ((Enum<?>) entries[0]).name()) != entries[0]) {
                    throw new AssertionError("Rebuilt lookup did not resolve its javac name");
                }
                System.out.println("rebuilt-valueOf: IllegalArgumentException (No enum constant for HUB); javac name resolves");
            }
        }
        String prefix = "Failed to initialize pathfinder cache for " + (requireLabels ? "HUB" : types.getMethod("b").invoke(entries[0])) + ": ";
        run(callback, "zero", 0, null, List.of(0), "");
        run(callback, "positive", 1, null, all, "");
        run(callback, "negative", -1, null, all, "");
        run(callback, "exception-continues", 1, new IOException("expected"), all, prefix + "expected" + System.lineSeparator());
        run(callback, "exception-zero", 0, new IOException(), List.of(0), prefix + "null" + System.lineSeparator());
        run(callback, "error-propagates", 1, new AssertionError("expected"), List.of(0), "");
    }
}
