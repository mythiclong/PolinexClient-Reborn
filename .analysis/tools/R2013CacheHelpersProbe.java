import java.lang.reflect.*;
import java.nio.file.*;
import java.util.*;
import org.objectweb.asm.*;

// Probe only: retain actual rebuilt methods, omit outer JNIC registration, and replace the HTTP receiver.
public class R2013CacheHelpersProbe implements Opcodes {
    private static final String OWNER = "me/octo/client/utils/IIllIlllllIlllIIIlIIllIIlllIllllIllIIIIllIIIIIllIIlIlIlllllIlIIIllIlIllllIIIIlllIIIII";
    private static final String REGION = OWNER + "$llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll";
    private static final String HTTP = "me/octo/client/utils/IllIIIIIIIllIlIlIllIlIlllllllIlIIlIllIlIlIIIIlIlIllllIIIIIllIllIIlIIIllllIIlllllIIllI";
    private static String observed, response;
    private static int calls;
    private static Throwable failure;

    private static native String empty(Object region, String arg);
    private static native Throwable identity(Throwable value);

    public static String fetch(String input) throws Throwable {
        calls++;
        observed = input;
        if (failure != null) throw failure;
        return response;
    }

    private static byte[] httpFixture() {
        var out = new ClassWriter(0);
        out.visit(V25, ACC_PUBLIC | ACC_SUPER, HTTP, null, "java/lang/Object", null);
        var mv = out.visitMethod(ACC_PUBLIC | ACC_STATIC, "d", "(Ljava/lang/String;)Ljava/lang/String;", null, null);
        mv.visitCode();
        mv.visitVarInsn(ALOAD, 0);
        mv.visitMethodInsn(INVOKESTATIC, "R2013CacheHelpersProbe", "fetch", "(Ljava/lang/String;)Ljava/lang/String;", false);
        mv.visitInsn(ARETURN);
        mv.visitMaxs(1, 1);
        mv.visitEnd();
        out.visitEnd();
        return out.toByteArray();
    }

    private static byte[] removeClinit(byte[] actual) {
        var writer = new ClassWriter(0);
        int[] omitted = {0};
        new ClassReader(actual).accept(new ClassVisitor(ASM9, writer) {
            public MethodVisitor visitMethod(int access, String name, String desc, String signature, String[] errors) {
                if (name.equals("<clinit>")) { omitted[0]++; return null; }
                return super.visitMethod(access, name, desc, signature, errors);
            }
        }, 0);
        if (omitted[0] != 1) throw new AssertionError("Expected one outer initializer");
        return writer.toByteArray();
    }

    private static void freshEmpty(String text, String previous) {
        if (text == null || !text.isEmpty() || text == "" || text == previous)
            throw new AssertionError("Expected a fresh, non-interned empty String");
    }

    public static void main(String[] args) throws Exception {
        if (args.length != 2) throw new IllegalArgumentException("compiled-tree oracle.dll");
        System.load(Path.of(args[1]).toAbsolutePath().toString());
        ClassLoader isolated = new ClassLoader(R2013CacheHelpersProbe.class.getClassLoader()) {
            @Override protected Class<?> findClass(String name) throws ClassNotFoundException {
                String path = name.replace('.', '/');
                if (!Set.of(HTTP, OWNER, REGION).contains(path)) throw new ClassNotFoundException(name);
                try {
                    byte[] data = path.equals(HTTP) ? httpFixture() : Files.readAllBytes(Path.of(args[0], path + ".class"));
                    if (path.equals(OWNER)) data = removeClinit(data);
                    return defineClass(name, data, 0, data.length);
                } catch (java.io.IOException e) { throw new ClassNotFoundException(name, e); }
            }
        };
        Class<?> region = Class.forName(REGION.replace('/', '.'), true, isolated);
        Class<?> owner = Class.forName(OWNER.replace('/', '.'), true, isolated);
        var address = owner.getDeclaredMethod("a", region, String.class);
        address.setAccessible(true);
        var forward = owner.getMethod("b", region, String.class);
        var pass = owner.getDeclaredMethod("a", Throwable.class);
        pass.setAccessible(true);
        List<Object> regions = new ArrayList<>(Arrays.asList((Object[]) region.getMethod("a").invoke(null)));
        if (regions.size() != 9) throw new AssertionError("Region inventory");
        regions.add(null);
        String origLast = null, rebuiltLast = null, forwardedLast = null;
        int cases = 0;
        for (Object entry : regions) for (String arg : new String[]{null, "", "x", "\u0000\ud83d\udca0"}) {
            String original = empty(entry, arg), rebuilt = (String) address.invoke(null, entry, arg);
            freshEmpty(original, origLast);
            freshEmpty(rebuilt, rebuiltLast);
            if (!original.equals(rebuilt)) throw new AssertionError("Original value mismatch");
            origLast = original;
            rebuiltLast = rebuilt;
            calls = 0;
            response = cases % 2 == 0 ? new String("fixture") : null;
            if (forward.invoke(null, entry, arg) != response || calls != 1) throw new AssertionError("Forwarding count/result");
            freshEmpty(observed, forwardedLast);
            forwardedLast = observed;
            cases++;
        }
        for (Throwable value : new Throwable[]{null, new Exception("x"), new AssertionError("y"), new LinkageError("z")}) {
            if (identity(value) != value || pass.invoke(null, value) != value) throw new AssertionError("Throwable identity");
        }
        for (Throwable value : new Throwable[]{new RuntimeException("fail"), new AssertionError("fail")}) {
            calls = 0;
            failure = value;
            try {
                forward.invoke(null, null, null);
                throw new AssertionError("Expected fetch failure");
            } catch (InvocationTargetException e) {
                if (e.getCause() != value || calls != 1) throw e;
            }
        }
        System.out.printf("%d original/rebuilt fresh-empty comparisons; 4 original/rebuilt Throwable identities;%n", cases);
        System.out.printf("%d forwarding result/receiver checks and 2 propagation checks against an isolated HTTP fixture; no HTTP traffic.%n", cases);
    }
}
