import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.file.Path;
import java.util.*;
import java.util.jar.JarFile;
import net.minecraft.core.BlockPos;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import org.objectweb.asm.*;
import org.objectweb.asm.commons.*;
import org.objectweb.asm.tree.*;

/**
 * Compare the solver through its public request as well as three internal boundaries.
 * The fixture supplies terrain codes, entity positions, ray hits, mode, clocks and a report
 * sink. Neighbor selection, the heap, point conversion, sampling and smoothing stay in jar.
 */
public final class GridSolverProbe implements Opcodes {
    static final String UTIL = "me/octo/client/utils/";
    static final String BASE = UTIL + "player/pathfinder/";
    static final String OUTER = BASE + "llIlllIlIIIIlIlIIIIlIIIlIIIIIIlIlIIIIlIllIllllllIlIIlIIIlllIIlllIIllIIIIllIllllIlIIII";
    static final String NODE = OUTER + "$IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll";
    static final String POINT = OUTER + "$IIlllIlIIIlllllllIIlllllIIIlIIllIIlllIlllllIIlIllllIIlllIIllllIIlIlIllllIllIlllllIlll";
    static final String DATA = BASE + "IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI";
    static final String POS = "net/minecraft/core/BlockPos";
    static final String ENTITY = "net/minecraft/world/entity/Entity";
    static final String CLIP = "net/minecraft/world/level/ClipContext";
    static final BlockPos START = new BlockPos(0, 64, 0);
    static final Map<String, Class<?>> BOUNDARY = Map.ofEntries(
        Map.entry("net/minecraft/client/Minecraft", Client.class),
        Map.entry("net/minecraft/client/multiplayer/ClientLevel", Level.class),
        Map.entry("net/minecraft/client/player/LocalPlayer", Player.class),
        Map.entry(ENTITY, Player.class),
        Map.entry(CLIP, Ray.class),
        Map.entry(CLIP + "$Block", Ray.Block.class),
        Map.entry(CLIP + "$Fluid", Ray.Fluid.class),
        Map.entry("net/minecraft/world/phys/BlockHitResult", Hit.class),
        Map.entry(DATA + "$IIIIIIIIlIIIIIlIlllIllllIllllIlIlllIIllIIlllIIIlIIIlllIlIlIlIIlllIIlllIIIIIlIIIlIIllI", Delta.class),
        Map.entry(DATA + "$llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll", Mode.class),
        Map.entry(UTIL + "lIIllIIIlllIIIlIIIIllllllIIlllIIllllIIIllllllllIIlIIIlllIllllIlllIllIIIIIIllIIIlllIlI", Clock.class));
    static final Remapper ALIASES = new Remapper(ASM9) {
        @Override public String map(String owner) {
            var replacement = BOUNDARY.get(owner);
            return replacement == null ? owner : Type.getInternalName(replacement);
        }
    };
    public record Delta(int a, int b, int c) {}
    public record Player(BlockPos at) {}
    public static final class Mode {
        static int mode;
        public static int j() { return mode; }
        public static int k() { return 1; }
        public static void b(int value) { throw new AssertionError("unexpected mode update"); }
    }
    public static final class Clock {
        int count;
        public void f() { count = 0; }
        public boolean a(Number timeout) {
            if (++count > 300) throw new AssertionError("grid budget");
            return false;
        }
        public long b() { return count; }
    }
    public static final class Client {
        public Player player = new Player(START);
        public Level level = new Level();
        public static Client getInstance() { return client; }
    }
    public record Hit(HitResult.Type type) {
        public HitResult.Type getType() { return type; }
    }
    public record Ray(Vec3 from, Vec3 to, Block blocks, Fluid fluids, Player player) {
        public enum Block { COLLIDER }
        public enum Fluid { NONE }
        public Ray {
            Objects.requireNonNull(player, "player read before clip construction");
            trace.add("new " + from + " " + to + " " + blocks + " " + fluids + " " + player);
        }
    }
    public static final class Level {
        public net.minecraft.world.level.block.state.BlockState getBlockState(BlockPos p) {
            trace.add("snow-unloaded " + p);
            return null;
        }
        public Hit clip(Ray ray) {
            int index = shots++;
            trace.add("clip " + index);
            if (index == 0) {
                if (scenario.equals("drop-player")) client.player = null;
                if (scenario.equals("drop-level")) client.level = null;
                if (scenario.equals("replace-player")) client.player = new Player(new BlockPos(7, 8, 9));
            }
            if (scenario.equals("null-" + index)) return null;
            return new Hit(scenario.equals("hit-" + index) ? HitResult.Type.BLOCK : HitResult.Type.MISS);
        }
    }
    static String scenario;
    static Client client;
    static int shots;
    static final Map<BlockPos,Byte> terrain = new HashMap<>();
    static final List<String> trace = new ArrayList<>();
    public static BlockPos position(Player p) { trace.add("entity " + p.at); return p.at; }
    public static byte read(BlockPos p) {
        if (trace.size() > 50000) throw new AssertionError("read budget");
        byte value = terrain.getOrDefault(p, (byte)0);
        trace.add(p.toShortString() + "=" + value);
        return value;
    }
    public static void publish(boolean success, int n) { trace.add("publish " + success + " " + n); }

    static final class Memory extends ClassLoader implements AutoCloseable {
        final JarFile jar;
        Memory(Path file) throws Exception {
            super(GridSolverProbe.class.getClassLoader());
            jar = new JarFile(file.toFile());
        }
        public void close() throws Exception { jar.close(); }
        @Override protected Class<?> findClass(String dotted) throws ClassNotFoundException {
            String owner = dotted.replace('.', '/');
            if (!owner.startsWith(UTIL)) throw new ClassNotFoundException(owner);
            var e = jar.getJarEntry(owner + ".class");
            if (e == null) throw new ClassNotFoundException(owner);
            byte[] bytes;
            try (var in = jar.getInputStream(e)) { bytes = in.readAllBytes(); }
            catch (java.io.IOException ex) { throw new ClassNotFoundException(owner, ex); }
            if (owner.equals(OUTER) || owner.startsWith(OUTER + "$") || owner.equals(UTIL + "lllIlIIllIlIIIIIllllIllIlllllIlIIIIIIlIlIllIIlIIlllIllIlllllIIIIIIlIIIIIlIllllIlllIll")) {
                ClassNode tree = new ClassNode();
                new ClassReader(bytes).accept(tree, ClassReader.SKIP_DEBUG);
                if (!tree.name.equals(owner)) throw new AssertionError(tree.name);
                if (owner.equals(OUTER)) {
                    Set<String> seen = new HashSet<>();
                    for (MethodNode m : tree.methods) {
                        if (!m.name.equals("a")) continue;
                        String hook = null;
                        if (m.desc.equals("(L" + POS + ";)B")) hook = "read";
                        if (m.desc.equals("(L" + ENTITY + ";)L" + POS + ";")) hook = "position";
                        if (m.desc.equals("(ZI)V")) hook = "publish";
                        if (hook == null) continue;
                        if (!seen.add(hook)) throw new AssertionError(hook);
                        m.instructions.clear();
                        m.tryCatchBlocks.clear();
                        int index = 1;
                        for (Type arg : Type.getArgumentTypes(m.desc)) {
                            m.visitVarInsn(arg.getOpcode(ILOAD), index);
                            index += arg.getSize();
                        }
                        m.visitMethodInsn(INVOKESTATIC, Type.getInternalName(GridSolverProbe.class), hook, m.desc, false);
                        m.visitInsn(Type.getReturnType(m.desc).getOpcode(IRETURN));
                        m.visitMaxs(3, index);
                    }
                    if (seen.size()!=3) throw new AssertionError(seen.toString());
                }
                ClassWriter out = new ClassWriter(0);
                tree.accept(new ClassRemapper(out, ALIASES));
                bytes = out.toByteArray();
            }
            return defineClass(dotted, bytes, 0, bytes.length);
        }
        Class<?> type(String name) throws Exception { return loadClass(name.replace('/', '.')); }
    }
    record Observation(String result, List<String> effects) {}
    interface Call { String run() throws Exception; }
    static final class Cases {
        final Class<?> outer, node, point;
        final Constructor<?> createNode, createPoint;
        final Method neighbors, convert, line, request, current;
        final Map<String, Observation> results = new LinkedHashMap<>();
        HashMap<BlockPos,ArrayList<BlockPos>> warps, drops;
        Object solver;
        Cases(Memory loader) throws Exception {
            outer = loader.type(OUTER); node = loader.type(NODE); point = loader.type(POINT);
            createNode = node.getConstructor(BlockPos.class, byte.class, Delta.class, double.class);
            createPoint = point.getConstructor(double.class, double.class, double.class, boolean.class, BlockPos.class, boolean.class);
            neighbors = find("a", node, boolean.class);
            convert = find("b", node);
            line = find("a", outer, point, point);
            request = find("a", Object.class, boolean.class, double.class, boolean.class);
            current = find("b");
        }
        Method find(String name, Class<?>... params) throws Exception {
            Method m = outer.getDeclaredMethod(name, params);
            m.setAccessible(true);
            return m;
        }
        String state(Object value, String access) throws Exception {
            var fields = new ArrayList<String>();
            for (char name : access.toCharArray()) {
                Object field = value.getClass().getMethod("" + name).invoke(value);
                fields.add(field instanceof Double d ? Double.toHexString(d) : String.valueOf(field));
            }
            return fields.toString();
        }
        String list(Object values, String access) throws Exception {
            if (values == null) return "null";
            var all = new ArrayList<String>();
            for (Object v : (List<?>) values) all.add(state(v, access));
            return all.toString();
        }
        void check(String name, Call test) throws Exception {
            scenario = name; shots = 0; trace.clear(); terrain.clear(); Mode.mode = 0;
            client = new Client(); warps = new HashMap<>(); drops = new HashMap<>();
            solver = outer.getConstructor(HashMap.class, HashMap.class).newInstance(warps, drops);
            String result;
            try { result = test.run(); }
            catch (InvocationTargetException ex) {
                Throwable cause = ex.getCause();
                if (cause instanceof Error err) throw err;
                result = "THREW " + cause.getClass().getSimpleName() + " " + cause.getMessage();
            }
            if (results.put(name, new Observation(result, List.copyOf(trace))) != null) throw new AssertionError(name);
        }
        void floor(int minX, int maxX, int minZ, int maxZ) {
            for (int x=minX; x<=maxX; x++) for (int z=minZ; z<=maxZ; z++)
                terrain.put(START.offset(x,0,z), scenario.startsWith("request-") ? (byte)9 : (byte)5);
        }
        String around(boolean warp) throws Exception {
            Object start = createNode.newInstance(START,(byte)5,new Delta(0,0,0),0.625);
            return list(neighbors.invoke(solver,start,warp),"abcd");
        }
        String path(Object target, boolean warp, double scale, boolean report) throws Exception {
            Object values = request.invoke(solver,target,warp,scale,report);
            Object saved = current.invoke(solver);
            return list(values,"abcdef") + " / identical=" + (saved == values) + " / corners=" + list(saved,"abcdef");
        }
        String ray(double dy) throws Exception {
            Object from = createPoint.newInstance(0.5,64.625,0.5,false,START,false);
            Object to = createPoint.newInstance(0.5,64.625+dy,2.5,false,START.offset(0,0,2),false);
            return "" + line.invoke(null,solver,from,to);
        }
        void run() throws Exception {
            check("point-api", () -> {
                var signatures=new TreeSet<String>();
                for (var type : List.of(point, Class.forName((OUTER + "$llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll").replace('/','.'),false,outer.getClassLoader()))) {
                    for (var c : type.getDeclaredConstructors()) {
                        signatures.add(type.getName() + Type.getConstructorDescriptor(c));
                    }
                }
                return signatures.toString();
            });
            check("no-ground", () -> around(false));
            check("x-only", () -> { floor(1,1,0,0); return around(false); });
            check("z-only", () -> { floor(0,0,-1,1); return around(false); });
            check("eight", () -> { floor(-1,1,-1,1); return around(false); });
            check("no-side-cut", () -> { floor(-1,1,-1,1); terrain.remove(START.offset(0,0,-1)); return around(false); });
            check("steps", () -> {
                for (int y : new int[] {1,-1,-4,-5}) terrain.put(START.offset(y==1?1:y==-1?-1:0,y,y==-4?1:y==-5?-1:0),(byte)4);
                return around(true);
            });
            for (boolean warp : List.of(true,false)) check("special-" + warp, () -> {
                floor(-1,1,-1,1);
                warps.put(START,new ArrayList<>(List.of(START.offset(-5,3,4), START.offset(7,1,1))));
                drops.put(START,new ArrayList<>(List.of(START.offset(1,-6,3))));
                return around(warp);
            });
            for (int code : new int[] {-128,-1,0,1,3,4,5,6,7,8,9,10,11,12,13,14,15,127}) {
                for (int i=0;i<10;i++) {
                    int kind = i;
                    check("point-" + code + "-" + i, () -> {
                        var pos = new BlockPos(-3,0,8);
                        var delta = new Delta(kind==0?Integer.MIN_VALUE:kind%4-2,kind==9?1:0,kind%5-2);
                        double base = switch (kind) {
                            case 0 -> 1.5625;
                            case 1 -> Math.nextDown(1.5625);
                            case 2 -> Math.nextUp(1.5625);
                            case 3 -> Double.NaN;
                            case 4 -> Double.NEGATIVE_INFINITY;
                            case 5 -> Double.POSITIVE_INFINITY;
                            case 6,7 -> 1.0;
                            default -> 0.625;
                        };
                        Mode.mode = kind == 6 || kind == 7 ? 1 : 0;
                        Object n = createNode.newInstance(pos,(byte)code,delta,base);
                        return state(convert.invoke(solver,n),"abcdef");
                    });
                }
            }
            for (String key : List.of("clear","no-level","no-player","hit-0","hit-1","null-0","null-1",
                    "drop-player","drop-level","replace-player","gap","excluded","first-clearance",
                    "second-clearance","third-clearance","side","up","down")) {
                check(key, () -> {
                    floor(0,0,0,2);
                    BlockPos mid = START.offset(0,0,1);
                    switch (key) {
                        case "no-level" -> client.level=null;
                        case "no-player" -> client.player=null;
                        case "gap" -> terrain.remove(mid);
                        case "excluded" -> terrain.put(mid, (byte)13);
                        case "first-clearance" -> terrain.put(mid.offset(0,1,0),(byte)4);
                        case "second-clearance" -> terrain.put(mid.offset(0,2,0),(byte)4);
                        case "third-clearance" -> terrain.put(mid.offset(0,3,0),(byte)4);
                        case "side" -> { terrain.remove(mid); terrain.put(mid.offset(1,2,0),(byte)4); }
                    }
                    return ray(key.equals("up")?0.75:key.equals("down")?-0.75:0.0);
                });
            }
            check("request-nan-spacing", () -> {
                floor(-2,2,-2,2);
                return path(START.offset(-2,0,2),false,Double.NaN,true);
            });
            check("request-neg-spacing", () -> {
                floor(-2,2,-2,2);
                return path(START.offset(-2,0,2),false,-1.0,false);
            });
            check("request-repeat", () -> {
                floor(-2,2,-2,2);
                String a = path(START.offset(-2,0,2), false,0.5,true);
                String b = path("invalid",false,0.5,true);
                terrain.clear(); floor(-2,0,0,0);
                String c = path(START.offset(1,0,0),false,0.5,true);
                String d = path(START.offset(-2,0,0), false,0.5,true);
                return a + "|" + b + "|" + c + "|" + d;
            });
            // Fixed held-out layouts include gaps, partial blocks, steps and obstructed headroom.
            for (int i = 0; i < 384; i++) {
                int seed = i;
                check("request-grid-" + i, () -> {
                    Random r = new Random(seed < 96 ? 0x51a16728L + seed : 0x3817cbf1L + seed * 167L);
                    for (int x=-3; x<=3; x++) for (int z=-3; z<=3; z++) {
                        if (r.nextInt(10) < 2) continue;
                        int y = r.nextInt(5)==0 ? (r.nextBoolean()?1:-1) : 0;
                        byte code = (byte) (r.nextInt(4)==0 ? (r.nextBoolean()?12:14) : 9);
                        terrain.put(START.offset(x,y,z),code);
                        if (r.nextInt(13)==0) terrain.put(START.offset(x,y+2,z),(byte)9);
                    }
                    var end = START.offset(r.nextBoolean()?3:-3, 0, r.nextInt(7)-3);
                    terrain.put(START, (byte)9);
                    terrain.put(end,(byte)9);
                    if ((seed & 7) == 0) drops.put(START,new ArrayList<>(List.of(end)));
                    return path(end, (seed & 1) != 0, (seed%4+1)*0.25, (seed & 2) != 0);
                });
            }
            check("request-empty", () -> path(null,false,0.625,true));
            check("request-unreachable", () -> { floor(0,0,0,0); return path(START.offset(4,0,0),false,0.625,true); });
            check("request-self", () -> { floor(0,1,0,0); return path(START,false,0.625,true); });
            check("request-snow", () -> { floor(0,1,0,0); terrain.put(START,(byte)5); return path(START.offset(1,0,0),false,0.625,true); });
            check("request-one", () -> { floor(0,1,0,0); return path(START.offset(1,0,0),false,0.625,true); });
            check("request-long", () -> { floor(-1,5,-1,1); return path(START.offset(4,0,0),false,0.625,false); });
            check("request-bend", () -> { floor(0,0,0,4); floor(1,4,4,4); return path(START.offset(4,0,4),false,0.4,true); });
            check("request-diagonal", () -> { floor(-1,4,-1,4); return path(new Player(START.offset(3,0,3)),false,0.5,true); });
            check("request-special", () -> {
                floor(0,0,0,0);
                var end=START.offset(-6,0,0);
                terrain.put(end,(byte)5); warps.put(START,new ArrayList<>(List.of(end)));
                return path(end,true,0.6,true);
            });
        }
    }
    static Map<String,Observation> run(Path file) throws Exception {
        try (Memory memory = new Memory(file)) {
            Cases suite = new Cases(memory);
            suite.run();
            return suite.results;
        }
    }
    public static void main(String[] args) throws Exception {
        var original = run(Path.of(args[0]));
        int unexpected=0;
        for (var row : original.entrySet()) {
            String name=row.getKey(), result=row.getValue().result;
            if (result.startsWith("THREW")) {
                System.out.println("reference " + name + " " + result);
                unexpected++;
            } else if (!name.startsWith("point-") && !name.startsWith("request-grid-")) {
                System.out.println("reference " + name + " " + result.substring(0,Math.min(125,result.length())) + " effects=" + row.getValue().effects.size());
            }
        }
        if (unexpected!=0) throw new AssertionError("reference exceptions " + unexpected);
        for (String name : List.of("clear", "side", "replace-player")) {
            if (!"true".equals(original.get(name).result)) throw new AssertionError(name);
        }
        for (String name : List.of("gap", "no-player", "no-level", "drop-player", "drop-level", "hit-0", "hit-1", "excluded")) {
            if (!"false".equals(original.get(name).result)) throw new AssertionError(name);
        }
        for (String name : List.of("request-one", "request-bend", "request-long", "request-diagonal", "request-special")) {
            if (!original.get(name).result.startsWith("[[")) throw new AssertionError(name);
        }
        if (!original.get("no-player").effects.isEmpty() || original.get("drop-player").effects.size() != 2)
            throw new AssertionError("unexpected ray construction");
        long successes = original.entrySet().stream().filter(e -> e.getKey().startsWith("request-grid-") && e.getValue().result.startsWith("[[")).count();
        if (successes <= 10 || successes >= 384) throw new AssertionError("holdout distribution " + successes);
        System.out.println("grid holdout paths " + successes + "/384");
        var rebuilt = run(Path.of(args[1]));
        int different = 0;
        for (var item: original.entrySet()) {
            String name = item.getKey();
            var expected = item.getValue();
            var got = rebuilt.get(name);
            if (!expected.equals(got)) {
                if ((!name.startsWith("point-") || name.equals("point-0-0")) && (!name.startsWith("request-grid-") || different < 15)) {
                    System.out.println("difference " + name + " " + got.result.substring(0,Math.min(175,got.result.length())) + " effects " + expected.effects.size() + "/" + got.effects.size());
                }
                if (different < 3) {
                    if (!expected.result.equals(got.result)) {
                        System.out.println("reference result " + expected.result.substring(0,Math.min(950,expected.result.length())));
                        System.out.println("tested result " + got.result.substring(0,Math.min(950,got.result.length())));
                    }
                    if (!expected.effects.equals(got.effects)) {
                        int pos=0, limit=Math.min(got.effects.size(),expected.effects.size());
                        while(pos<limit && got.effects.get(pos).equals(expected.effects.get(pos))) ++pos;
                        System.out.println("ordered effects mismatch at " + pos + " expected "
                            + expected.effects.subList(pos,Math.min(pos+4,expected.effects.size())) + " got "
                            + got.effects.subList(pos,Math.min(pos+4,got.effects.size())));
                    }
                }
                different++;
            }
        }
        if (different!=0 || original.size()!=rebuilt.size()) throw new AssertionError("differences " + different + "/" + original.size());
        System.out.println("PASS " + original.size() + " paired grid cases with real BlockPos, Vec3, fastutil and ordered effects");
    }
}
