import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.jar.JarFile;
import org.objectweb.asm.*;
import org.objectweb.asm.commons.*;

public final class WalkRenderRegression {
    private static final List<String> trace = new ArrayList<>();
    private static final IllegalStateException DRAW_FAILURE = new IllegalStateException("line failure");
    private static boolean failLine;
    private static boolean defaults;

    public record Position(int index) {}
    public record Point(int index) {}
    public record Node(Position a, Point b) {}
    public static class Pose {}
    public static class Event { public Pose k() { trace.add("pose"); return new Pose(); } }
    public static class Target {}
    public static class Camera {}
    public static class GameRenderer {
        public Camera getMainCamera() { trace.add("camera"); return new Camera(); }
    }
    public static class Client {
        public GameRenderer gameRenderer = new GameRenderer();
        public Target getMainRenderTarget() { trace.add("target"); return new Target(); }
    }
    public static class ClientAccess { public static Client lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII = new Client(); }
    public record Color(int r, int g, int b, float alpha) {
        public Color(int r, int g, int b) { this(r, g, b, 1); }
        public Color a(float value) { return new Color(r, g, b, value); }
        public int o() { return (int)(alpha * 255) << 24 | r << 16 | g << 8 | b; }
    }
    public record Paint(int color) {}
    public static class Boxes {
        public static void a(Position p, Paint fill, Paint edge, float width, Paint p4, Paint p5,
                             float radius, boolean option, float secondaryWidth, int mask, Object unused) {
            if (mask != 496 || unused != null) throw new AssertionError("box mask");
            boolean gate = Factory.b();
            a(p, fill, edge, width, p4, p5, gate ? 18 : radius, gate || option, 1.5F);
        }
        public static void a(Position p, Paint fill, Paint edge, float width, Paint p4, Paint p5,
                             float radius, boolean option, float secondaryWidth) {
            if (p4 != null || p5 != null) throw new AssertionError("box paints");
            trace.add("box " + p.index() + " " + fill.color() + " " + edge.color() + " "
                      + width + " " + radius + " " + option + " " + secondaryWidth);
        }
    }
    public enum Mode { IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl, lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII }
    public interface ModeMap { int[] IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl = {2, 1}; }
    public static class GL {
        public static void glEnable(int flag) { trace.add("enable " + flag); }
        public static void glDisable(int flag) { trace.add("disable " + flag); }
    }
    public static class Factory {
        public static boolean b() { trace.add("defaults"); return defaults; }
        public Context b(Target t, Pose p, Camera c) { trace.add("open"); return new Context(); }
    }
    public static class Context {
        public static Factory IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl = new Factory();
        private Mode mode = Mode.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl;
        public Mode d() { trace.add("read mode"); return mode; }
        public void a(Mode value) { mode = value; trace.add("mode " + value); }
        public void f() { trace.add("flush " + mode); }
    }
    public static class Lines {
        public static void b(Context ctx, Point from, Point to, int color, float width, boolean option) {
            trace.add("line " + from.index() + " " + to.index() + " " + color + " " + width + " " + option);
            if (failLine) throw DRAW_FAILURE;
        }
    }
    public static class Executor {
        public static int[] gate;
        public List<Node> llIllIllIllllllIllIlIIIlIllIIlIlIllIllIllIIIllIIlIlIIIllllllllIllIlllllIlIIlIlIlllllI;
        public static int[] l() { return gate; }
        public static kotlin.NoWhenBranchMatchedException a(kotlin.NoWhenBranchMatchedException ex) { return ex; }
    }

    private static final String PKG = "me/octo/client/";
    private static final String OWNER = PKG + "IllIllllIlIllIIIlIlIlIllllllllIlIlIIllIIIIIllllIIlllIllIlIlIIIIIlIlllIlllIllIIlllllll";
    private static final String DESC = "(L" + PKG + "events/impl/IlIIIllIllIIIIIIIIllIIIIIlIlIIIlIllIlllIlIlIlIIIllIlIIIlIIlIlIllIllIIlllIlllIllllIlIl;)V";

    private static Class<?> lift(byte[] code) throws Exception {
        var names = new HashMap<String, String>();
        Map.ofEntries(
            Map.entry(OWNER, Executor.class), Map.entry(PKG + "events/impl/IlIIIllIllIIIIIIIIllIIIIIlIlIIIlIllIlllIlIlIlIIIllIlIIIlIIlIlIllIllIIlllIlllIllllIlIl", Event.class),
            Map.entry(PKG + "utils/player/pathfinder/IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI$IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll", Node.class),
            Map.entry(PKG + "utils/llIIIIlIIIllIIllIllIIllIlIIlIlIlllIlllIlIlIlIIlIlIIIIllllllIllIIIIlIllIllIIIlIIlIllll", Color.class), Map.entry(PKG + "llllllIllIlllIllIllllIIllIlllIIIlIIIlllIIllIIIIllIIlllIIlIlIllIllIIIlIllIIIIllIIlIIll", Paint.class),
            Map.entry(PKG + "IIIIIlIllIlllIlllIIIIlIIIIlIllllIIllIIIIIlllIllIllllIIllllIllllllIIIIIlIlIlIIlIlIIIll", Boxes.class), Map.entry(PKG + "utils/lIlIIIlIlIllllllIllllIIIIllIlllIIllIlllIlIIllIlllllllIllIIIIlIIIIIIIIllllIIIlllIlIlII", ClientAccess.class),
            Map.entry(PKG + "IIllIlIllIllllIIllllllIIlIlIIIlllIlIIllIllIllIIlIIIlIlIIIllIIIllllIlIIIIllllIIlIlIlIl", Mode.class), Map.entry(PKG + "lllIIIlIIIlllllIllIIIllllIlIlIIIIllIIlIIIlIlIIlIllIlllIIllIlIlIIlllIIIlIlIIIIIlllllll$llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll", ModeMap.class),
            Map.entry(PKG + "lllIIIlIIIlllllIllIIIllllIlIlIIIIllIIlIIIlIlIIlIllIlllIIllIlIlIIlllIIIlIlIIIIIlllllll", Lines.class), Map.entry(PKG + "IIllIlllIlIIllIlIIIlllIIIIIIllllllIIlIIIIlllIIIllllIIIIIIIlIllIllIIIIllIIIlIllIlIIIlI", Context.class),
            Map.entry(PKG + "IIllIlllIlIIllIlIIIlllIIIIIIllllllIIlIIIIlllIIIllllIIIIIIIlIllIllIIIIllIIIlIllIlIIIlI$llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll", Factory.class), Map.entry(PKG + "IIllIlllIlIIllIlIIIlllIIIIIIllllllIIlIIIIlllIIIllllIIIIIIIlIllIllIIIIllIIIlIllIlIIIlI$PXEvMid", Factory.class), Map.entry("org/lwjgl/opengl/GL11C", GL.class),
            Map.entry("net/minecraft/client/Minecraft", Client.class),
            Map.entry("net/minecraft/client/Camera", Camera.class),
            Map.entry("net/minecraft/client/renderer/GameRenderer", GameRenderer.class),
            Map.entry("com/mojang/blaze3d/pipeline/RenderTarget", Target.class),
            Map.entry("com/mojang/blaze3d/vertex/PoseStack", Pose.class),
            Map.entry("net/minecraft/core/BlockPos", Position.class),
            Map.entry("net/minecraft/world/phys/Vec3", Point.class)
        ).forEach((name, type) -> names.put(name, Type.getInternalName(type)));

        var template = new ClassReader(Executor.class.getResourceAsStream("WalkRenderRegression$Executor.class"));
        var writer = new ClassWriter(template, 0);
        template.accept(writer, 0);
        var remapper = new SimpleRemapper(names);
        int[] count = {0};
        new ClassReader(code).accept(new ClassVisitor(Opcodes.ASM9) {
            @Override public MethodVisitor visitMethod(int access, String name, String descriptor, String signature, String[] exceptions) {
                if (!"a".equals(name) || !DESC.equals(descriptor)) return null;
                count[0]++;
                return new MethodRemapper(writer.visitMethod(Opcodes.ACC_PUBLIC,
                    "render", remapper.mapMethodDesc(descriptor), null, null), remapper);
            }
        }, ClassReader.SKIP_DEBUG | ClassReader.EXPAND_FRAMES);
        require(count[0] == 1, "descriptor");
        byte[] bytes = writer.toByteArray();
        class Isolate extends ClassLoader {
            Class<?> loadCopy() { return defineClass(Executor.class.getName(), bytes, 0, bytes.length); }
        }
        return new Isolate().loadCopy();
    }

    private static void require(boolean check, String name) {
        if (!check) throw new AssertionError(name + " " + trace);
    }

    private static List<List<String>> scenarios(Class<?> type) throws Exception {
        var method = type.getMethod("render", Event.class);
        var instance = type.getConstructor().newInstance();
        var routes = List.of(
            List.<Node>of(), List.of(new Node(new Position(0), new Point(0))),
            List.of(new Node(new Position(0), new Point(0)), new Node(new Position(1), new Point(1)),
                    new Node(new Position(2), new Point(2)))
        );
        var results = new ArrayList<List<String>>();
        for (String scenario : List.of("null event", "null gate", "null route", "empty route", "single node",
                                       "three nodes", "renderer defaults off", "draw throws")) {
            trace.clear();
            type.getField("gate").set(null, scenario.equals("null gate") ? null : new int[]{1});
            var route = switch (scenario) {
                case "null route" -> null;
                case "empty route" -> routes.get(0);
                case "single node" -> routes.get(1);
                default -> routes.get(2);
            };
            type.getField("llIllIllIllllllIllIlIIIlIllIIlIlIllIllIllIIIllIIlIlIIIllllllllIllIlllllIlIIlIlIlllllI").set(instance, route);
            failLine = scenario.equals("draw throws");
            defaults = !scenario.equals("renderer defaults off");
            try {
                method.invoke(instance, scenario.equals("null event") ? null : new Event());
                require(!failLine && !scenario.equals("null event"), "expected exception");
            } catch (java.lang.reflect.InvocationTargetException ex) {
                require(failLine ? ex.getCause() == DRAW_FAILURE :
                    scenario.equals("null event") && ex.getCause() instanceof NullPointerException, "exception identity");
            }
            if (scenario.startsWith("null")) {
                require(trace.isEmpty(), "early exit");
            } else {
                require(trace.stream().filter(x -> x.startsWith("box ")).count() == route.size(), "box count");
                require(trace.stream().filter(x -> x.startsWith("line ")).count() ==
                    (failLine ? 1 : Math.max(0, route.size() - 1)), "line count");
                require(trace.subList(trace.size() - 3, trace.size()).equals(
                    List.of("mode IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl", "flush IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl", "disable 2848")), "cleanup order");
            }
            results.add(List.copyOf(trace));
            System.out.println("PASS " + scenario);
        }
        return results;
    }

    public static void main(String[] args) throws Exception {
        byte[] original;
        try (var jar = new JarFile(args[0]); var input = jar.getInputStream(jar.getJarEntry(OWNER + ".class"))) {
            original = input.readAllBytes();
        }
        System.out.println("original");
        var expected = scenarios(lift(original));
        System.out.println("rebuilt");
        var actual = scenarios(lift(Files.readAllBytes(Path.of(args[1]).resolve(OWNER + ".class"))));
        require(expected.equals(actual), "full ordered traces differ");
        System.out.println("PASS matched traces");
    }
}
