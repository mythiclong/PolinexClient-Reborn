import java.lang.reflect.Method;
import java.nio.file.*;
import java.util.*;
import java.util.jar.JarFile;
import org.objectweb.asm.*;
import org.objectweb.asm.commons.*;

public final class WalkWorkerRegression {
    public static class Position {}
    public static class Target {
        final int index;
        Target(int index) { this.index = index; }
        public String toString() { return "#" + index; }
    }
    public static class Entity {}
    public static class Player extends Entity {}
    public static class Level {
        public int firstUnloaded = Integer.MAX_VALUE;
        public boolean isLoaded(Target target) { return target.index < firstUnloaded; }
    }
    public static class Client {
        public Player player;
        public Level level;
    }
    public enum Step { NORMAL, lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII }
    public record Node(Target a, Step c) {}
    public static class Solver {
        public static Solver IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI = new Solver();
        public List<Node> response;
        public int calls;
        public boolean logging;
        public List<Node> a(Object target, boolean logging) {
            if (!(target instanceof Target)) throw new AssertionError(target);
            calls++;
            this.logging = logging;
            return response;
        }
    }
    public static class Simulation {
        public static Simulation IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI = new Simulation();
        public static ArrayList<Position> a(Simulation simulation, Position from, Position to,
                                             double step, double offset, int defaults, Object unused) {
            if (from == null || to == null || defaults != 12 || step != 0 || offset != 0) {
                throw new AssertionError("simulation bridge");
            }
            return new ArrayList<>(List.of(new Position(), new Position()));
        }
    }
    public static class EntityPosition {
        public static Position a(Entity entity) { return new Position(); }
    }
    public static class Timer {
        public int resets;
        public void f() { resets++; }
    }
    public static class Worker {
        public static int[] gate;
        public List<Node> llIllIllIllllllIllIlIIIlIllIIlIlIllIllIllIIIllIIlIlIIIllllllllIllIlllllIlIIlIlIlllllI;
        public int lIlIIIlIlIllllIlIIllIIllIIIIllllIIlIIlllIlIIIlIIlIIIlllIlIllIIlIllllIIIlIlIllIIllIlll = 5, lIIIIIIlllIlllllIlllIllIIIlIlllIllIlIllIIIlllIlIllIlIllllllIIlIIlIlllIIIlIIIlIIlIlIIl = 7, lllIlIIIIIllIIIIlllIlllIIIlllIllllIIIlIIlIlIIlllIIIIIlIllIlIlIlllIlIIlllIIlIlIIlllIlI = 8, lIIlIlIlIllIlIIIlllIllllIllIIlllllIlIlIIlIIlIIlIIlllIlllIIllIIlllIIIIIlIIIIIlIlllllIl = 9;
        public boolean IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll = true, llIIlIIIlIlIlIIIllIlIlllllllllIllIlIlIIIlIlIllIllIIIllIIlllllIIllIlIIlIllllIlIllIlllI, IIllIlIIIIlIllllllllllIlIIllIIIIllIlIllIlllIIlIIlIIIIIlIlIIlIlIIlIllIllIIIIIllllIlIIl = true, IIllllIllllIIIIllIIlIllIIlIllIlIlllIlIlIlIIIllIllIllIllIlIIIlllIlllIlIllllIlIIlIIllll = true;
        public Timer IllIlllIlIIlIlIllIlllIlIlIIIIIIIllllllIIIIIllIIIlIlIllllIlllIllIllllIllllIlllllIllIIl = new Timer(), IlIlIlIIIIIlIllllllIllIIIIllIlIIlIIIlllllIllIIlIIlIIIllIlIlIIllIlIIllIIllllIlIIllIlIl = new Timer();
        public Client lIlIIllIIIIIIIIlIllIllIllIIIlIlllIlIlIllIlIIlllIllIIIllllllIlIlIIlIIIllIIIlIIlIIIIlll = new Client();
        public String message;
        public int stops;
        public static int[] l() { return gate; }
        public void a(String message) { this.message = message; }
        public boolean a(Node node, Position position) { return true; }
        public static kotlin.NoWhenBranchMatchedException a(kotlin.NoWhenBranchMatchedException e) { return e; }
        public void k() { stops++; llIllIllIllllllIllIlIIIlIllIIlIlIllIllIllIIIllIIlIlIIIllllllllIllIlllllIlIIlIlIlllllI = null; llIIlIIIlIlIlIIIllIlIlllllllllIllIlIlIIIlIlIllIllIIIllIIlllllIIllIlIIlIllllIlIllIlllI = false; IIllIlIIIIlIllllllllllIlIIllIIIIllIlIllIlllIIlIIlIIIIIlIlIIlIlIIlIllIllIIIIIllllIlIIl = false; }
    }

    private static final String PREFIX = "me/octo/client/";
    private static final String WALK = PREFIX + "IllIllllIlIllIIIlIlIlIllllllllIlIlIIllIIIIIllllIIlllIllIlIlIIIIIlIlllIlllIllIIlllllll";
    private static final String SOLVER = PREFIX + "utils/player/pathfinder/IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI";
    private static final String METHOD = "(Lnet/minecraft/core/BlockPos;L" + WALK + ";ILnet/minecraft/world/phys/Vec3;)V";

    private static Class<?> loadWorker(byte[] sourceClass) throws Exception {
        Map<String, String> types = new HashMap<>();
        types.put(WALK, Type.getInternalName(Worker.class));
        types.put(SOLVER, Type.getInternalName(Solver.class));
        types.put(SOLVER + "$IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll", Type.getInternalName(Node.class));
        types.put(SOLVER + "$llIIlllIIllIlllllllIllIlIIIIllllllIlIlIIllllllIllllIIIIlIIIlllllIlllIlIIlIlIllIIIlIIl", Type.getInternalName(Step.class));
        types.put(PREFIX + "utils/lIIlIIlllIllIlIIIlIlIIlIlIIllllIIIIlIlIllIlllllllIIllIlllIIllIllIlIlIIllIllIlIIllIlII", Type.getInternalName(Simulation.class));
        types.put(PREFIX + "utils/player/IIlllIlIIIlllllllIIlllllIIIlIIllIIlllIlllllIIlIllllIIlllIIllllIIlIlIllllIllIlllllIlll", Type.getInternalName(EntityPosition.class));
        types.put(PREFIX + "utils/lIIllIIIlllIIIlIIIIllllllIIlllIIllllIIIllllllllIIlIIIlllIllllIlllIllIIIIIIllIIIlllIlI", Type.getInternalName(Timer.class));
        types.put("net/minecraft/core/BlockPos", Type.getInternalName(Target.class));
        types.put("net/minecraft/world/phys/Vec3", Type.getInternalName(Position.class));
        types.put("net/minecraft/world/entity/Entity", Type.getInternalName(Entity.class));
        types.put("net/minecraft/client/player/LocalPlayer", Type.getInternalName(Player.class));
        types.put("net/minecraft/client/multiplayer/ClientLevel", Type.getInternalName(Level.class));
        types.put("net/minecraft/client/Minecraft", Type.getInternalName(Client.class));
        ClassReader template = new ClassReader(Worker.class.getResourceAsStream("WalkWorkerRegression$Worker.class"));
        ClassWriter output = new ClassWriter(template, 0);
        template.accept(output, 0);
        var remapper = new SimpleRemapper(types);
        int[] copied = {0};
        new ClassReader(sourceClass).accept(new ClassVisitor(Opcodes.ASM9) {
            @Override
            public MethodVisitor visitMethod(int access, String name, String descriptor, String signature, String[] exceptions) {
                if (!name.equals("a") || !descriptor.equals(METHOD)) return null;
                copied[0]++;
                var dest = output.visitMethod(Opcodes.ACC_PUBLIC | Opcodes.ACC_STATIC,
                    "runWorker", remapper.mapMethodDesc(descriptor), null, null);
                return new MethodRemapper(dest, remapper);
            }
        }, ClassReader.SKIP_DEBUG | ClassReader.EXPAND_FRAMES);
        require(copied[0] == 1, "worker method");
        byte[] bytes = output.toByteArray();
        class Isolate extends ClassLoader {
            Class<?> define() { return defineClass(Worker.class.getName(), bytes, 0, bytes.length); }
        }
        return new Isolate().define();
    }

    private static void require(boolean test, String check) {
        if (!test) throw new AssertionError(check);
    }

    private static Object field(Class<?> worker, Object instance, String name) throws Exception {
        return worker.getField(name).get(instance);
    }

    private static void cases(Class<?> worker) throws Exception {
        Method run = worker.getMethod("runWorker", Target.class, worker, int.class, Position.class);
        var target = new Target(2);
        var first = new Node(new Target(0), Step.NORMAL);
        var second = new Node(new Target(1), Step.NORMAL);
        var special = new Node(target, Step.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII);
        var all = List.of(first, second, special);
        for (String name : List.of("null gate", "stale", "no path", "unloaded", "no level", "empty",
                                   "prefetch special step", "prefetch exhausted")) {
            var instance = worker.getConstructor().newInstance();
            worker.getField("gate").set(null, name.equals("null gate") ? null : new int[0]);
            Solver.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI = new Solver();
            Solver.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.response = switch (name) {
                case "no path" -> null;
                case "empty" -> List.of();
                case "prefetch exhausted" -> List.of(first, second);
                default -> all;
            };
            var client = (Client) field(worker, instance, "lIlIIllIIIIIIIIlIllIllIllIIIlIlllIlIlIllIlIIlllIllIIIllllllIlIlIIlIIIllIIIlIIlIIIIlll");
            if (name.equals("unloaded")) {
                client.level = new Level();
                client.level.firstUnloaded = 2;
            }
            if (name.startsWith("prefetch")) {
                client.player = new Player();
                worker.getField("llIIlIIIlIlIlIIIllIlIlllllllllIllIlIlIIIlIlIllIllIIIllIIlllllIIllIlIIlIllllIlIllIlllI").setBoolean(instance, true);
            }
            run.invoke(null, target, instance, name.equals("stale") ? 4 : 5, new Position());
            boolean gate = name.equals("null gate");
            boolean stale = name.equals("stale");
            boolean noPath = name.equals("no path");
            boolean exhausted = name.equals("prefetch exhausted");
            boolean published = !gate && !stale && !noPath;
            require(Solver.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.calls == (gate ? 0 : 1), name + " calls");
            require(gate || Solver.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.logging, name + " logging");
            require(field(worker, instance, "IIllIlIIIIlIllllllllllIlIIllIIIIllIlIllIlllIIlIIlIIIIIlIlIIlIlIIlIllIllIIIIIllllIlIIl").equals(gate), name + " computing flag");
            require(field(worker, instance, "llIIlIIIlIlIlIIIllIlIlllllllllIllIlIlIIIlIlIllIllIIIllIIlllllIIllIlIIlIllllIlIllIlllI").equals(published && !exhausted), name + " published flag");
            require(field(worker, instance, "stops").equals(noPath || exhausted ? 1 : 0), name + " stop");
            require(Objects.equals(field(worker, instance, "message"),
                noPath ? "No path was found to #2" : null), name + " notification: [" + field(worker, instance, "message") + "]");
            require(((Timer) field(worker, instance, "IllIlllIlIIlIlIllIlllIlIlIIIIIIIllllllIIIIIllIIIlIlIllllIlllIllIllllIllllIlllllIllIIl")).resets == (published ? 1 : 0), name + " timer 1");
            require(((Timer) field(worker, instance, "IlIlIlIIIIIlIllllllIllIIIIllIlIIlIIIlllllIllIIlIIlIIIllIlIlIIllIlIIllIIllllIlIIllIlIl")).resets == (published ? 1 : 0), name + " timer 2");
            require(field(worker, instance, "lllIlIIIIIllIIIIlllIlllIIIlllIllllIIIlIIlIlIIlllIIIIIlIllIlIlIlllIlIIlllIIlIlIIlllIlI").equals(published ? 0 : 8), name + " progress");
            require(field(worker, instance, "IIllllIllllIIIIllIIlIllIIlIllIlIlllIlIlIlIIIllIllIllIllIlIIIlllIlllIlIllllIlIIlIIllll").equals(!published), name + " movement flag");
            require(field(worker, instance, "lIIlIlIlIllIlIIIlllIllllIllIIlllllIlIlIIlIIlIIlIIlllIlllIIllIIlllIIIIIlIIIIIlIlllllIl").equals(
                !published ? 9 : name.equals("unloaded") ? 1 : Integer.MAX_VALUE), name + " loaded limit");
            require(field(worker, instance, "lIIIIIIlllIlllllIlllIllIIIlIlllIllIlIllIIIlllIlIllIlIllllllIIlIIlIlllIIIlIIIlIIlIlIIl").equals(
                !published ? 7 : name.startsWith("prefetch") ? 2 : 0), name + " cursor");
            var route = field(worker, instance, "llIllIllIllllllIllIlIIIlIllIIlIlIllIllIllIIIllIIlIlIIIllllllllIllIlllllIlIIlIlIlllllI");
            boolean retained = published && !exhausted;
            require(retained ? route != Solver.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.response && route.equals(Solver.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.response) : route == null,
                name + " route copy");
            System.out.println("PASS " + name);
        }
    }

    public static void main(String[] args) throws Exception {
        byte[] original;
        try (var jar = new JarFile(args[0])) {
            try (var input = jar.getInputStream(jar.getJarEntry(WALK + ".class"))) {
                original = input.readAllBytes();
            }
        }
        System.out.println("original");
        cases(loadWorker(original));
        System.out.println("rebuilt");
        cases(loadWorker(Files.readAllBytes(Path.of(args[1]).resolve(WALK + ".class"))));
    }
}
