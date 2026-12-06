import java.io.*;
import java.nio.file.*;
import java.util.*;
import java.nio.charset.StandardCharsets;
import java.lang.reflect.*;
import org.objectweb.asm.*;
public class R2016CacheHashProbe implements Opcodes {
    private static final String OWNER = "me.octo.client.utils.IIllIlllllIlllIIIlIIllIIlllIllllIllIIIIllIIIIIllIIlIlIlllllIlIIIllIlIllllIIIIlllIIIII";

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

    private static Class<?> rebuilt(String classRoot) throws Exception {
        ClassLoader isolated = new ClassLoader(R2016CacheHashProbe.class.getClassLoader()) {
            @Override protected Class<?> loadClass(String name, boolean resolve) throws ClassNotFoundException {
                if (!name.equals(OWNER)) return super.loadClass(name, resolve);
                synchronized (getClassLoadingLock(name)) {
                    Class<?> result = findLoadedClass(name);
                    if (result == null) {
                        try {
                            byte[] data = isolateRebuiltInit(Files.readAllBytes(Path.of(classRoot, name.replace('.', '/') + ".class")));
                            result = defineClass(name, data, 0, data.length);
                        } catch (java.io.IOException e) { throw new ClassNotFoundException(name, e); }
                    }
                    if (resolve) resolveClass(result);
                    return result;
                }
            }
        };
        return Class.forName(OWNER, true, isolated);

    }
    public static final class DigestFixture extends java.security.MessageDigestSpi {
        public DigestFixture() { operations.add("digest-init"); }
        @Override protected void engineUpdate(byte input) { throw new AssertionError("unexpected byte update"); }
        @Override protected void engineUpdate(byte[] input, int offset, int len) {
            operations.add("digest-update:" + len);
            if (offset != 0 || !Arrays.equals(input, new byte[] {0, 1, 2, (byte)0xfd, (byte)0xfe, (byte)0xff}))
                throw new AssertionError("digest input differs");
        }
        @Override protected byte[] engineDigest() {
            operations.add("digest-finish");
            return switch (System.getProperty("r2016.digest")) {
                case "provider-empty" -> new byte[0];
                case "provider-signed" -> new byte[] {(byte)0x80, (byte)0xff, 0, 1, 15, 16, 127};
                case "provider-fail" -> throw new IllegalStateException("fixture-digest");
                default -> throw new AssertionError("unknown digest test");
            };
        }
        @Override protected void engineReset() { }
    }

    private static void installProvider() {
        var provider = new java.security.Provider("HashFixture", "1.0", "R2016 test digest") { };
        provider.put("MessageDigest.SHA-256", DigestFixture.class.getName());
        if (java.security.Security.insertProviderAt(provider, 1) != 1) throw new AssertionError("fixture provider priority");
    }

    static List<String> operations = new ArrayList<>();
    static class Trace extends File {
        final String failure;
        Trace(String path, String failure) { super(path); this.failure = failure; }
        @Override public boolean exists() { operations.add("exists"); if (failure.equals("exists")) throw new IllegalStateException("fixture-exists"); return super.exists(); }
        @Override public boolean isFile() { operations.add("isFile"); if (failure.equals("isfile")) throw new IllegalStateException("fixture-isFile"); if (failure.equals("fake-not-file")) return false; return super.isFile(); }
        @Override public Path toPath() { operations.add("toPath"); if (failure.equals("path")) throw new IllegalStateException("fixture-path"); if (failure.equals("error")) throw new AssertionError("fixture-error"); if (failure.equals("null-message")) throw new IllegalArgumentException(); return super.toPath(); }
    }
    public static void main(String[] args) throws Exception {
        Path root=Path.of("fixtures"); Files.createDirectories(root);
        Files.write(root.resolve("empty"), new byte[0]);
        Files.write(root.resolve("bytes"), new byte[] {0, 1, 2, (byte)0xfd, (byte)0xfe, (byte)0xff});
        Files.writeString(root.resolve("unicode-\u03a9.txt"), "\u4e2d\r\n\u03a9\u0000");
        Files.createDirectories(root.resolve("directory"));
        Class<?> type = args.length == 1 ? Class.forName(OWNER) : rebuilt(args[1]);
        var method = type.getDeclaredMethod("a", File.class); method.setAccessible(true);
        String test = args[0];
        if (test.startsWith("provider-")) { System.setProperty("r2016.digest", test); installProvider(); }
        String name = switch (test) {case "exists-throw", "path-throw", "isfile-throw", "error", "null-message", "fake-not-file", "provider-empty", "provider-signed", "provider-fail" -> "bytes"; default -> test;};
        File fixture = test.equals("null") ? null : new Trace(root.resolve(name).toString(), test.replace("-throw", ""));
        String value;
        try { Object result = method.invoke(null, fixture); value = result == null ? "null" : "base64:" + Base64.getEncoder().encodeToString(((String)result).getBytes(StandardCharsets.UTF_8)); }
        catch(InvocationTargetException e) { var t=e.getCause(); value="throws:" + t.getClass().getName() + ":" + t.getMessage(); }
        int calls=Class.forName("me.octo.client.utils.llIIlIllllIllllIlIIIlllIllllIlllIlIllIIIIlIlIlllIIIllIIlllIIllllIlllIIIllIlIIIIIIIlll").getDeclaredField("calls").getInt(null);
        System.out.printf("%s gate=%s calls=%d ops=%s result=%s%n",test,System.getProperty("r2016.gate"),calls,operations,value);
    }
}
