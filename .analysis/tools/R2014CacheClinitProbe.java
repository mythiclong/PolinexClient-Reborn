import java.io.File;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.security.MessageDigest;
import java.util.*;
import com.google.gson.Gson;
import org.objectweb.asm.*;

// Original runs its unmodified initializer. Only the Minecraft directory holder is a test fixture.
public class R2014CacheClinitProbe implements Opcodes {
    private static final String OWNER = "me.octo.client.utils.IIllIlllllIlllIIIlIIllIIlllIllllIllIIIIllIIIIIllIIlIlIlllllIlIIIllIlIllllIIIIlllIIIII";
    private static final String BASE = "IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl";
    private static final String GSON = "lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII";

    private static byte[] isolateRebuiltInit(byte[] data) {
        ClassWriter writer = new ClassWriter(0);
        int[] changed = {0};
        new ClassReader(data).accept(new ClassVisitor(ASM9, writer) {
            public MethodVisitor visitMethod(int access, String name, String desc, String signature, String[] errors) {
                if (name.equals("<clinit>")) {
                    changed[0]++;
                    // Untested registration/load bootstrap is not part of this comparison.
                    MethodVisitor mv = super.visitMethod(access, name, desc, signature, errors);
                    mv.visitCode();
                    mv.visitMethodInsn(INVOKESTATIC, OWNER.replace('.', '/'), "$jnicClinit", "()V", false);
                    mv.visitInsn(RETURN);
                    mv.visitMaxs(0, 0);
                    mv.visitEnd();
                    return null;
                }
                return super.visitMethod(access, name, desc, signature, errors);
            }
        }, 0);
        if (changed[0] != 1) throw new AssertionError("Expected exactly one managed clinit");
        return writer.toByteArray();
    }

    private static Object field(Class<?> type, String name) throws ReflectiveOperationException {
        var f = type.getDeclaredField(name);
        f.setAccessible(true);
        return f.get(null);
    }

    private static List<Path> snapshot(Path root) throws Exception {
        if (!Files.exists(root)) return List.of();
        try (var stream = Files.walk(root)) { return stream.sorted().toList(); }
    }

    public static void main(String[] args) throws Exception {
        Path gameDir = Path.of(System.getProperty("r2014.gameDir"));
        if (args.length != 1) throw new IllegalArgumentException("expected rebuilt class root");
        List<Path> before = snapshot(gameDir);
        Class<?> original = Class.forName(OWNER);
        if (!snapshot(gameDir).equals(before)) throw new AssertionError("Original touched fixture files during init");
        ClassLoader isolated = new ClassLoader(R2014CacheClinitProbe.class.getClassLoader()) {
            @Override protected Class<?> loadClass(String name, boolean resolve) throws ClassNotFoundException {
                if (!name.equals(OWNER)) return super.loadClass(name, resolve);
                synchronized (getClassLoadingLock(name)) {
                    Class<?> result = findLoadedClass(name);
                    if (result == null) {
                        try {
                            byte[] data = isolateRebuiltInit(Files.readAllBytes(Path.of(args[0], name.replace('.', '/') + ".class")));
                            result = defineClass(name, data, 0, data.length);
                        } catch (java.io.IOException e) { throw new ClassNotFoundException(name, e); }
                    }
                    if (resolve) resolveClass(result);
                    return result;
                }
            }
        };
        Class<?> rebuilt = Class.forName(OWNER, true, isolated);
        if (!snapshot(gameDir).equals(before)) throw new AssertionError("Rebuilt touched fixture files during init");
        String expectedPath = new File(gameDir.toString()).getAbsolutePath() + "/polinex/pathfind-cache";
        if (!expectedPath.equals(field(original, BASE)) || !expectedPath.equals(field(rebuilt, BASE)))
            throw new AssertionError("Directory construction did not preserve the path and forward slash suffix");
        String[] pool = (String[]) field(original, "a"), rebuiltPool = (String[]) field(rebuilt, "a");
        var digest = MessageDigest.getInstance("SHA-256");
        if (pool.length != 15 || rebuiltPool.length != 15) throw new AssertionError("String pool size");
        for (int i = 0; i < 15; i++) {
            if (pool[i] == null || rebuiltPool[i] != pool[i] || pool[i].intern() != pool[i])
                throw new AssertionError("Pool value or intern identity: " + i);
            System.out.printf("slot %d %d %s%n", i, pool[i].length(), HexFormat.of().formatHex(digest.digest(pool[i].getBytes(StandardCharsets.UTF_16LE))));
        }
        String[] lazy = (String[]) field(original, "b"), rebuiltLazy = (String[]) field(rebuilt, "b");
        if (lazy.length != 15 || rebuiltLazy.length != 15 || Arrays.stream(lazy).anyMatch(Objects::nonNull)
                || Arrays.stream(rebuiltLazy).anyMatch(Objects::nonNull)) throw new AssertionError("Lazy array initialization");
        Gson originalGson = (Gson) field(original, GSON), rebuiltGson = (Gson) field(rebuilt, GSON);
        // Sample set checks defaults affecting serialized cache values; the constructor is also statically decoded.
        for (Object sample : Arrays.asList(null, "<tag>\n", Arrays.asList(1, null, "x"), Map.of("x", true))) {
            String expected = new Gson().toJson(sample);
            if (!expected.equals(originalGson.toJson(sample)) || !expected.equals(rebuiltGson.toJson(sample)))
                throw new AssertionError("Default Gson configuration differs");
        }
        System.out.printf("OK gameDirExists=%b poolInterns=15 nullSlots=15 gsonSamples=4 pathsEqual=true directoryTreeUnchanged=true%n", Files.exists(gameDir));
    }
}
