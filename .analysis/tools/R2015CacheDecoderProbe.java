import java.nio.file.*;
import java.util.*;
import org.objectweb.asm.*;

// Original runs its unmodified initializer. Only the Minecraft directory holder is a test fixture.
public class R2015CacheDecoderProbe implements Opcodes {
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

    private static Object field(Class<?> type, String name) throws ReflectiveOperationException {
        var f = type.getDeclaredField(name);
        f.setAccessible(true);
        return f.get(null);
    }


    private static java.lang.reflect.Method method(Class<?> type) throws Exception {
        var method = type.getDeclaredMethod("a", int.class, int.class);
        method.setAccessible(true);
        return method;
    }

    private static String invoke(java.lang.reflect.Method method, int index, int key) throws Exception {
        return (String) method.invoke(null, index, key);
    }

    private static String observe(java.lang.reflect.Method method, int index) throws Exception {
        try {
            return "unexpected return: " + invoke(method, index, 0);
        } catch (java.lang.reflect.InvocationTargetException e) {
            Throwable cause = e.getCause();
            return cause.getClass().getName() + ": " + cause.getMessage();
        }
    }

    public static void main(String[] args) throws Exception {
        Class<?> original = Class.forName(OWNER);
        ClassLoader isolated = new ClassLoader(R2015CacheDecoderProbe.class.getClassLoader()) {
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

        var nativeMethod = method(original);
        var javaMethod = method(rebuilt);
        String[] pool = (String[]) field(original, "a"), rebuiltPool = (String[]) field(rebuilt, "a");
        String[] lazy = (String[]) field(original, "b"), rebuiltLazy = (String[]) field(rebuilt, "b");
        if (args.length == 2) {
            int index = switch (args[1]) {
                case "empty" -> { pool[0] = rebuiltPool[0] = ""; yield 0x39b9; }
                case "null" -> { pool[0] = rebuiltPool[0] = null; yield 0x39b9; }
                case "oob" -> 0x39b9 ^ 15;
                default -> throw new IllegalArgumentException(args[1]);
            };
            System.out.println("original=" + observe(nativeMethod, index));
            System.out.println("rebuilt=" + observe(javaMethod, index));
            if (lazy[0] != null || rebuiltLazy[0] != null) throw new AssertionError("failure cached a value");
            return;
        }
        int comparisons = 0;
        int[] keys = {0, 0xff, 0xff00, 0xffff, 0x8001, 0x4ab35cb7, -1, 0x19e0};
        var rng = new Random(0x61d997abL);
        for (int selector = 0; selector < 256; selector++) {
            for (int k = 0; k < keys.length; k++) {
                int slot = (selector + k) % pool.length;
                char[] chars = new char[] {(char) ((k << 13) | selector), (char) rng.nextInt(65536),
                    0, 0xd800, 0xdc00, (char) rng.nextInt(65536), 0xffff};
                String previous = pool[slot];
                pool[slot] = rebuiltPool[slot] = new String(chars, 0, k + 1 > chars.length ? chars.length : k + 1);
                compare(nativeMethod, javaMethod, pool, rebuiltPool, lazy, rebuiltLazy, slot, keys[k]);
                pool[slot] = rebuiltPool[slot] = previous;
                comparisons++;
            }
        }
        for (int slot = 0; slot < pool.length; slot++) {
            if (pool[slot] != rebuiltPool[slot]) throw new AssertionError("actual pool differs");
            compare(nativeMethod, javaMethod, pool, rebuiltPool, lazy, rebuiltLazy, slot, rng.nextInt());
            comparisons++;
        }
        System.out.printf("OK cold=%d selectorCoverage=256 actualSlots=15 warmIdentity=%d%n", comparisons, 2 * comparisons);
    }

    private static void compare(java.lang.reflect.Method n, java.lang.reflect.Method j, String[] pool, String[] rebuiltPool,
                                String[] lazy, String[] rebuiltLazy, int slot, int key) throws Exception {
        String seed = pool[slot];
        lazy[slot] = rebuiltLazy[slot] = null;
        String[] before = lazy.clone(), rebuiltBefore = rebuiltLazy.clone();
        int index = slot ^ 0x39b9;
        String expected = invoke(n, index, key), actual = invoke(j, index | 0x9fe80000, key ^ 0xa1150000);
        if (expected == null || actual != expected || lazy[slot] != expected || rebuiltLazy[slot] != expected || expected.intern() != expected)
            throw new AssertionError("cold mismatch at slot=" + slot + " key=" + key + " selector=" + (seed.charAt(0) & 255));
        if (invoke(n, index | 0x9fe80000, ~key) != expected || invoke(j, index, ~key) != expected)
            throw new AssertionError("warm identity/alias");
        if (pool[slot] != seed || rebuiltPool[slot] != seed) throw new AssertionError("seed mutated");
        before[slot] = rebuiltBefore[slot] = expected;
        for (int i = 0; i < before.length; i++)
            if (before[i] != lazy[i] || rebuiltBefore[i] != rebuiltLazy[i]) throw new AssertionError("aliased write");
    }
}
