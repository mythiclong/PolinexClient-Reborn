import java.lang.reflect.*;
import java.net.URL;
import java.net.URLClassLoader;
import java.nio.file.*;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.*;

/** Run on a standalone nested jar or class directory. Optional last argument is a trusted reference library. */
public final class OcclusionParity {
    static Map<String, String> types = new HashMap<>();
    static Class<?> load(ClassLoader loader, String key) throws Exception {
        return loader.loadClass(Objects.requireNonNull(types.get(key), key));
    }
    record Summary(String trace,int queries,int visible,int hidden,int chunks,int blocks,int cleanups) {}
    static class Scenario implements InvocationHandler {
        final MessageDigest sha;
        int mode, queries, visible, chunks, blocks, cleanups;
        Scenario() throws Exception { sha = MessageDigest.getInstance("SHA-256"); }
        void event(String row) { sha.update((row + "\n").getBytes(StandardCharsets.UTF_8)); }
        public Object invoke(Object provider, Method method, Object[] args) {
            if (!method.getName().equals("a")) throw new AssertionError(method);
            if (args == null) {
                cleanups++;
                event("cleanup");
                return null;
            }
            if (args.length == 2) {
                chunks++;
                int x = (Integer)args[0], z = (Integer)args[1];
                event("chunk " + x + " " + z);
                return mode != 3 || Math.floorMod(x + z, 3) != 1;
            }
            if (args.length != 3 || !(args[0] instanceof Integer)) throw new AssertionError(method);
            blocks++;
            int x = (Integer)args[0], y = (Integer)args[1], z = (Integer)args[2];
            event("block " + x + " " + y + " " + z);
            return switch (mode) {
                case 0 -> false;
                case 1 -> x == 2 || z == -3;
                case 2 -> y == 65 || y == 62;
                case 3 -> x == 4;
                case 4 -> true;
                default -> Math.floorMod(19*x + 11*y + 5*z + mode, 13) < 3;
            };
        }
        Summary test(ClassLoader loader) throws Exception {
            Class<?> provider = load(loader,"DataProvider");
            Class<?> engine = load(loader,"OcclusionCullingInstance");
            Class<?> vector = load(loader,"Vec3d");
            Class<?> cache = load(loader,"OcclusionCache");
            Class<?> array = load(loader,"ArrayOcclusionCache");
            Class<?> math = load(loader,"MathUtilities");
            Object world = Proxy.newProxyInstance(loader,new Class<?>[]{provider},this);
            var query = engine.getMethod("a",vector,vector,vector);
            var set = vector.getMethod("a",double.class,double.class,double.class);
            var make = vector.getConstructor(double.class,double.class,double.class);
            Object min = make.newInstance(0.0,0.0,0.0);
            Object max = make.newInstance(0.0,0.0,0.0);
            Object eye = make.newInstance(0.125,64.5,0.75);
            for (double x : new double[] {-1025.5,-1024.25,-0.5,-0.0,1.0,1.25,Double.NaN,Double.POSITIVE_INFINITY}) {
                for (String n : List.of("a","b","c")) event(n + " " + math.getMethod(n,double.class).invoke(null,x));
            }
            Random random = new Random(0x75ab9e21L);
            Object memory = array.getConstructor(int.class).newInstance(12);
            var lookup = cache.getMethod("c",int.class,int.class,int.class);
            for (int i=0;i<2048;i++) {
                int x=random.nextInt(24), y=random.nextInt(24), z=random.nextInt(24);
                if ((i%31)==0) cache.getMethod("a").invoke(memory);
                event("read " + lookup.invoke(memory,x,y,z));
                if ((i&2)==0) cache.getMethod((i&1)==0?"a":"b",int.class,int.class,int.class).invoke(memory,x,y,z);
                else cache.getMethod((i&1)==0?"c":"b").invoke(memory);
                int expected = (i&1)+1;
                int state = (Integer)lookup.invoke(memory,x,y,z);
                event("write " + state);
                if ((state & expected)==0) throw new AssertionError("cache state " + i);
            }
            for (mode = 0; mode < 8; mode++) {
                Object target = (mode & 1) == 0
                    ? engine.getConstructor(int.class,provider).newInstance(18,world)
                    : engine.getConstructor(int.class,provider,cache,double.class)
                            .newInstance(18,world,array.getConstructor(int.class).newInstance(18),0.1);
                int before = visible;
                for (int sample=0;sample<160;sample++) {
                    double x = sample < 8 ? 7.25 : random.nextInt(25)-12+0.2;
                    double y = sample < 8 ? 64.25 : 64+random.nextInt(11)-5+0.375;
                    double z = sample < 8 ? 0.25 : random.nextInt(25)-12+0.25;
                    set.invoke(min,x,y,z);
                    set.invoke(max,x+0.45,y+1.7,z+0.45);
                    for (int pass=0;pass<3;pass++) {
                        if (pass!=1) engine.getMethod("a").invoke(target);
                        boolean result = (Boolean)query.invoke(target,min,max,eye);
                        if (result) visible++;
                        queries++;
                        event(mode + " " + sample + " " + pass + " " + result);
                    }
                }
                event("mode " + mode + " " + (visible - before));
            }
            if (visible == 0 || queries == visible || blocks == 0 || chunks == 0 || cleanups == 0)
                throw new AssertionError("missing traversal coverage");
            return new Summary(HexFormat.of().formatHex(sha.digest()),queries,visible,queries-visible,chunks,blocks,cleanups);
        }
    }
    static Summary evaluate(Path source) throws Exception {
        try (var loader = new URLClassLoader(new URL[]{source.toUri().toURL()}, ClassLoader.getPlatformClassLoader())) {
            return new Scenario().test(loader);
        }
    }
    public static void main(String[] args) throws Exception {
        if (args.length < 2 || args.length > 3) throw new IllegalArgumentException("runtime.tiny built [trusted-reference]");
        for (String line : Files.readAllLines(Path.of(args[0]))) {
            String[] fields = line.split("\t");
            if (fields[0].equals("c")) types.put(fields[1].substring(fields[1].lastIndexOf('/')+1),fields[2].replace('/','.'));
        }
        var actual = evaluate(Path.of(args[1]));
        System.out.println("compiled " + actual);
        if (args.length==3) {
            var original = evaluate(Path.of(args[2]));
            System.out.println("reference " + original);
            if (!actual.equals(original)) throw new AssertionError("visibility or callback trace changed");
        }
        // Trace of the bundled 0.0.8-SNAPSHOT provider. Includes callback order and cache state.
        if (!actual.trace().equals("f804fe20ef6a1f10dbb3296f57f6171c36e0b35a0199872c4c67d439045fe764"))
            throw new AssertionError("provider trace differs from the reference");
        System.out.println("PASS occlusion provider, cache reads/writes, repeated queries and resets");
    }
}
