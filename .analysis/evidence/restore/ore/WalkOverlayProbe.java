import java.lang.reflect.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.Path;
import java.security.MessageDigest;
import java.util.*;
import java.util.jar.JarFile;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4f;
import org.joml.Matrix4fc;
import org.joml.Vector3f;
import kotlin.Pair;
import org.objectweb.asm.ClassWriter;
import org.objectweb.asm.commons.ClassRemapper;
import org.objectweb.asm.commons.Remapper;
import org.objectweb.asm.tree.*;
import static org.objectweb.asm.Opcodes.*;

/**
 * WALK overlay to line vertices, including the actual spline, projection, six
 * clipping planes, ARGB conversion, switch initialization and line emitter.
 * The renderer, GL, client, node source and flags live in this test only.
 */
public final class WalkOverlayProbe extends ClassLoader {
    static final int LINE_SMOOTH=2848, BLUE=0xff286ed7;
    static final String WALK="me/octo/client/IIIIIllIIlIIlllIIllllllIllIlIlIllllllllIIIIlIlIIIIlIlIlIlIllIlIIIIIIlllIIIIllIlllIlll", PALETTE="me/octo/client/utils/llIIIIlIIIllIIllIllIIllIlIIlIlIlllIlllIlIlIlIIlIlIIIIllllllIllIIIIlIllIllIIIlIIlIllll", LINES="me/octo/client/lllIIIlIIIlllllIllIIIllllIlIlIIIIllIIlIIIlIlIIlIllIlllIIllIlIlIIlllIIIlIlIIIIIlllllll", SWITCH="me/octo/client/lllIIIlIIIlllllIllIIIllllIlIlIIIIllIIlIIIlIlIIlIllIlllIIllIlIlIIlllIIIlIlIIIIIlllllll$llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll", PROJ="me/octo/client/IllllIllIllllIlllllIlIlIlllIIIIIllllllIIlllIlIIIlIlIIlIIIlIlllIIIllllllIIlIlllIIIlIIl";
    static final Map<String,Class<?>> TYPES=Map.ofEntries(
        Map.entry("me/octo/client/IllIllllIlIllIIIlIlIlIllllllllIlIlIIllIIIIIllllIIlllIllIlIlIIIIIlIlllIlllIllIIlllllll",Flags.class),Map.entry("me/octo/client/lIIIllIlllllIIIllIllIlllIIIlIIIIIIIIlllllIIIlIIlllIlIIlIllIlIlIlIIIIIIIIlIIIlllIlIIlI",ClipMode.class),Map.entry("me/octo/client/utils/lllIlIIllIlIIIIIllllIllIlllllIlIIIIIIlIlIllIIlIIlllIllIlllllIIIIIIlIIIIIlIllllIlllIll",SideEffect.class),
        Map.entry("me/octo/client/events/impl/IlIIIllIllIIIIIIIIllIIIIIlIlIIIlIllIlllIlIlIlIIIllIlIIIlIIlIlIllIllIIlllIlllIllllIlIl",Frame.class),Map.entry("me/octo/client/IIllIlIllIllllIIllllllIIlIlIIIlllIlIIllIllIllIIlIIIlIlIIIllIIIllllIlIIIIllllIIlIlIlIl",Mode.class),Map.entry("me/octo/client/utils/player/pathfinder/IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI$IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll",Node.class),
        Map.entry("me/octo/client/IIllIlllIlIIllIlIIIlllIIIIIIllllllIIlIIIIlllIIIllllIIIIIIIlIllIllIIIIllIIIlIllIlIIIlI",Drawing.class),Map.entry("me/octo/client/IIllIlllIlIIllIlIIIlllIIIIIIllllllIIlIIIIlllIIIllllIIIIIIIlIllIllIIIIllIIIlIllIlIIIlI$llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll",Factory.class),Map.entry("me/octo/client/IIllIIIIIlIIIllIIllIIIlIIIIIllIIIIIIlllllIIllIIIlllIllIIlIIlIIlllIIIllIlIlllllIIIIlII",Settings.class),
        Map.entry("me/octo/client/utils/lIlIIIlIlIllllllIllllIIIIllIlllIIllIlllIlIIllIlllllllIllIIIIlIIIIIIIIllllIIIlllIlIlII",Context.class),Map.entry("me/octo/client/IIIlIIIIlIlllllllllIlIIllIIIIIIIIIIIIlllIIIlIllIIIlIllIllIIIllIIIIlllIlIlIIllIIIIlIIl",Pipelines.class),
        Map.entry("net/minecraft/client/Minecraft",Client.class),
        Map.entry("net/minecraft/client/renderer/GameRenderer",Renderer.class),
        Map.entry("net/minecraft/client/Camera",Camera.class),
        Map.entry("org/lwjgl/opengl/GL11C",GL.class),
        Map.entry("com/mojang/blaze3d/platform/Window",Window.class),
        Map.entry("com/mojang/blaze3d/pipeline/RenderTarget",Target.class),
        Map.entry("com/mojang/blaze3d/pipeline/RenderPipeline",Pipeline.class),
        Map.entry("com/mojang/blaze3d/vertex/VertexConsumer",Vertex.class),
        Map.entry("com/mojang/blaze3d/vertex/PoseStack",Stack.class),
        Map.entry("com/mojang/blaze3d/vertex/PoseStack$Pose",Pose.class));
    static final Remapper MAP=new Remapper(ASM9){
        public String map(String name){
            Class<?> c=TYPES.get(name);
            return c==null?name:c.getName().replace('.','/');
        }
        public String mapFieldName(String owner,String name,String desc){
            if(owner.equals("me/octo/client/IIllIlIllIllllIIllllllIIlIlIIIlllIlIIllIllIllIIlIIIlIlIIIllIIIllllIlIIIIllllIIlIlIlIl")){
                if(name.equals("lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII"))return "BATCH";
                if(name.equals("IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl"))return "IMMEDIATE";
            }
            return name;
        }
    };
    static void require(boolean ok,Object label){if(!ok)throw new AssertionError(label);}
    static final class Failure extends RuntimeException {
        Failure(){super(null,null,false,false);}
    }
    static final class Scene {
        List<Vec3> points;
        boolean stopped,alternate,hidden,collapse,missingFrame,missingTarget,missingCamera,missingPose;
        boolean noPosition,noStack,missingWindow,invalidNode;
        int pass=1,clipFlip=-1,fail=-1,width=1280,height=720;
        Vec3 eye=Vec3.ZERO;
        Matrix4f projection=new Matrix4f(),view=new Matrix4f();
        Scene(Vec3... points){this.points=Arrays.asList(points);}
    }
    public record QuadVertex(int x,int y,int z,int u,int v,int color){}
    public record Result(List<String> events,List<QuadVertex> vertices,String outcome,Mode mode,
                         int flagReads,int clipReads,int gets,int sizes,int begins,int ends,int flushes,int disables) {}
    static final class Log {
        final Scene scene;
        final List<String> events=new ArrayList<>();
        final List<QuadVertex> vertices=new ArrayList<>();
        int flagReads,clipReads,gets,sizes,begins,ends,flushes,disables;
        Mode mode=Mode.IMMEDIATE;
        Log(Scene scene){this.scene=scene;}
        Result finish(String outcome){return new Result(events,vertices,outcome,mode,flagReads,clipReads,gets,sizes,begins,ends,flushes,disables);}
    }
    static Log log;
    static Scene s;
    static void at(String label){
        log.events.add(label);
        if(s.fail==log.events.size())throw new Failure();
    }
    public static class Flags {
        public static int[] l(){++log.flagReads;return s.alternate?null:new int[0];}
    }
    public static class ClipMode {
        public static String[] b(){at("clip");return ++log.clipReads==s.clipFlip?new String[0]:null;}
    }
    public static class SideEffect {
        public static void b(SideEffect[] v){at("unexpected side effect");}
    }
    public static class GL {
        public static void glEnable(int what){require(what==LINE_SMOOTH,what);at("on");}
        public static void glDisable(int what){require(what==LINE_SMOOTH,what);++log.disables;at("off");}
    }
    public static class Node {
        final int index;
        Node(int index){this.index=index;}
        public Vec3 b(){at("point"+index);return s.points.get(index);}
    }
    public static class Nodes extends AbstractList<Object> {
        public int size(){++log.sizes;at("size");return s.points.size();}
        public Object get(int i){
            ++log.gets;at("get"+i);
            Objects.checkIndex(i,s.points.size());
            return s.invalidNode && i==0?"bad":new Node(i);
        }
    }
    public enum Mode { IMMEDIATE,BATCH; public static Mode[] a(){return values();} }
    public static class Settings {
        public static final Settings lIIlIlIlIllIlIIIlllIllllIllIIlllllIlIlIIlIIlIIlIIlllIlllIIllIIlllIIIIIlIIIIIlIlllllIl=new Settings();
        public boolean aA(){at("visibility");return s.hidden;}
    }
    public static class Context { public static final Client lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII=new Client(); }
    public static class Client {
        public final Renderer gameRenderer=new Renderer();
        public Target getMainRenderTarget(){at("target");return s.missingTarget?null:new Target();}
        public Window getWindow(){at("window");return s.missingWindow?null:new Window();}
    }
    public static class Window {
        public int getWidth(){at("width");return s.width;}
        public int getHeight(){at("height");return s.height;}
    }
    public static class Renderer {
        public Camera getMainCamera(){at("camera");return s.missingCamera?null:new Camera();}
    }
    public static class Camera {
        public Vec3 position(){at("eye");return s.noPosition?null:s.eye;}
    }
    public static class Frame {
        public Stack k(){at("stack");return s.noStack?null:new Stack();}
    }
    public static class Target {}
    public static class Pipeline {}
    public static class Pipelines {public static final Pipeline IlIIlllIllIIlIlllIlIIlIIlIIIlllIIIllIlIllllllIlllIIIIIIlIlIIIIllIIlllIIlIlIIIIlllllII=new Pipeline();}
    public static class Stack {
        public Pose last(){at("last");return s.missingPose?null:new Pose();}
    }
    public static class Pose {}
    public static class Factory {
        public static boolean c(){at("line-mode");return s.collapse;}
        public Drawing b(Target target,Stack stack,Camera camera){
            at("factory");Objects.requireNonNull(stack);Objects.requireNonNull(target);Objects.requireNonNull(camera);
            return new Drawing(stack);
        }
    }
    public static class Drawing {
        public static final Factory IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl=new Factory();
        final Stack stack;
        Drawing(Stack stack){this.stack=stack;}
        public Stack b(){at("pose");return stack;}
        public Mode d(){at("save");return log.mode;}
        public void a(Mode mode){at("mode:"+mode);log.mode=mode;}
        public void f(){log.flushes++;at("flush");}
        public Vertex a(Pipeline pipeline,Map<?,?> bindings,Map<?,?> uniforms){
            require(pipeline==Pipelines.IlIIlllIllIIlIlllIlIIlIIlIIIlllIIIllIlIllllllIlllIIIIIIlIlIIIIllIIlllIIlIlIIIIlllllII && bindings.isEmpty() && uniforms.isEmpty(),"pipeline");
            ++log.begins;at("begin");return new Sink();
        }
        public static void a(Drawing drawing,Vertex vertex,boolean flag,int mask,Object marker){
            require(drawing!=null && vertex instanceof Sink && !flag && mask==2 && marker==null,"finish");
            ++log.ends;at("end");
        }
    }
    public interface Vertex {
        Vertex addVertex(float x,float y,float z);
        Vertex setUv(float u,float v);
        Vertex setColor(int color);
    }
    static int bits(float x){return Float.floatToIntBits(x);}
    static final class Sink implements Vertex {
        int x,y,z,u,v;
        public Vertex addVertex(float x,float y,float z){
            at("xyz");this.x=bits(x);this.y=bits(y);this.z=bits(z);return this;
        }
        public Vertex setUv(float u,float v){at("uv");this.u=bits(u);this.v=bits(v);return this;}
        public Vertex setColor(int argb){at("color");log.vertices.add(new QuadVertex(x,y,z,u,v,argb));return this;}
    }
    Class<?> loadBody(JarFile jar,String name,Set<String> fields,String... keys)throws Exception{
        var src=WalkArrivalProbe.read(jar,name);
        var dst=WalkArrivalProbe.base(src,fields);
        for(String key:keys){
            int pos=key.indexOf('(');
            MethodNode method=WalkArrivalProbe.require(src,key.substring(0,pos),key.substring(pos));
            dst.methods.add(method);
        }
        ClassWriter writer=new ClassWriter(0);
        dst.accept(new ClassRemapper(writer,MAP));
        byte[] bytes=writer.toByteArray();
        return defineClass(name.replace('/','.'),bytes,0,bytes.length);
    }
    final int[] branches;
    final Method render,matrices,project;
    final Object controller;
    final Field stopped,path;
    WalkOverlayProbe(Path input)throws Exception{
        try(var jar=new JarFile(input.toFile())){
            Class<?> modes=loadBody(jar,SWITCH,Set.of("IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl"),"<clinit>()V");
            branches=(int[])modes.getField("IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl").get(null);
            require(Arrays.equals(branches,new int[]{2,1}),Arrays.toString(branches));
            loadBody(jar,PALETTE,Set.of("lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII","IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl","lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI","IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII"),"<init>(III)V","o()I");
            Class<?> projection=loadBody(jar,PROJ,Set.of("IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl","lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII"),"a(Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;)Lkotlin/Pair;","a(Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;ILjava/lang/Object;)Lkotlin/Pair;","a(Lorg/joml/Vector4f;Lorg/joml/Vector4f;)Lkotlin/Pair;",
                "a(FLkotlin/jvm/internal/Ref$FloatRef;Lkotlin/jvm/internal/Ref$FloatRef;FF)Z","a(Lorg/joml/Vector4f;Lorg/joml/Vector4f;F)Lorg/joml/Vector4f;","a(Lorg/joml/Matrix4fc;Lorg/joml/Matrix4fc;)V");
            projection.getField("IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl").set(null,projection.getConstructor().newInstance());
            projection.getField("lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII").set(null,new Matrix4f());
            matrices=projection.getMethod("a",Matrix4fc.class,Matrix4fc.class);
            project=projection.getMethod("a",Vec3.class,Vec3.class,Vec3.class,int.class,Object.class);
            loadBody(jar,LINES,Set.of(),"b(Lme/octo/client/IIllIlllIlIIllIlIIIlllIIIIIIllllllIIlIIIIlllIIIllllIIIIIIIlIllIllIIIIllIIIlIllIlIIIlI;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;IFZ)V","a(Lkotlin/NoWhenBranchMatchedException;)Lkotlin/NoWhenBranchMatchedException;");
            Class<?> walk=loadBody(jar,WALK,Set.of("IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl","IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI"),"a(Lme/octo/client/events/impl/IlIIIllIllIIIIIIIIllIIIIIlIlIIIlIllIlllIlIlIlIIIllIlIIIlIIlIlIllIllIIlllIlllIllllIlIl;)V","a(Ljava/lang/Throwable;)Ljava/lang/Throwable;","a(Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;D)Lnet/minecraft/world/phys/Vec3;","a(DDDDDDD)D");
            controller=walk.getConstructor().newInstance();
            render=walk.getMethod("a",Frame.class);
            stopped=walk.getField("IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl");
            path=walk.getField("IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI");
        }
    }
    Result run(Scene scene,boolean direct,int mask)throws Exception{
        s=scene;log=new Log(scene);
        stopped.setBoolean(controller,s.stopped);
        path.set(controller,s.points==null?null:new Nodes());
        matrices.invoke(null,s.projection,s.view);
        int batch=Mode.BATCH.ordinal();
        require(branches[batch]==1,"mapping changed");
        // An isolated class loader can exercise the second case and the default
        // arm without changing any installed class or client setting.
        branches[batch]=s.pass;
        try{
            if(direct){
                var pair=(Pair<?,?>)project.invoke(null,s.points.get(0),s.points.get(1),Vec3.ZERO,mask,null);
                if(pair==null)return log.finish("clipped");
                var x=(Vector3f)pair.getFirst();
                var y=(Vector3f)pair.getSecond();
                return log.finish(bits(x.x)+"/"+bits(x.y)+"/"+bits(x.z)+"/"+bits(y.x)+"/"+bits(y.y)+"/"+bits(y.z));
            }
            render.invoke(controller,s.missingFrame?null:new Frame());
            return log.finish("ok");
        }catch(InvocationTargetException e){
            Throwable cause=e.getCause();
            if(cause instanceof Failure)return log.finish("injected");
            if(cause instanceof kotlin.NoWhenBranchMatchedException || cause instanceof IndexOutOfBoundsException ||
               cause instanceof NullPointerException || cause instanceof ClassCastException){
                return log.finish(cause.getClass().getSimpleName());
            }
            throw e;
        }finally{branches[batch]=1;}
    }
    public record Trace(int cases,int direct,int lines,int vertices,int injected,int rejected,int alternate,int invalid,
                        int differences,int observableDifferences,String sha256){}
    static final class Matrix {
        final WalkOverlayProbe ref,rebuilt;
        final MessageDigest digest;
        int cases,direct,lines,vertices,injected,rejected,alternate,invalid,differences,observableDifferences;
        final Map<String,Integer> groups=new TreeMap<>();
        Matrix(Path a,Path b)throws Exception{
            ref=new WalkOverlayProbe(a);rebuilt=b==null?null:new WalkOverlayProbe(b);
            digest=MessageDigest.getInstance("SHA-256");
        }
        Result compare(String name,Scene x,boolean project,int mask)throws Exception{
            Result r=ref.run(x,project,mask);
            ++cases;if(project)++direct;
            if(!project && x.alternate)++alternate;
            lines+=r.begins;
            vertices+=r.vertices.size();
            if(r.outcome.equals("injected"))++injected;
            if(r.outcome.equals("clipped"))++rejected;
            digest.update((name+" "+r+"\n").getBytes(StandardCharsets.UTF_8));
            if(rebuilt!=null){
                Result y=rebuilt.run(x,project,mask);
                if(!r.equals(y)){
                    ++differences;
                    boolean changed=!r.outcome.equals(y.outcome)||!r.vertices.equals(y.vertices)
                        ||!r.events.equals(y.events)||r.mode!=y.mode;
                    if(changed)++observableDifferences;
                    String group=changed?name:"flag-read-only";
                    if(groups.merge(group,1,Integer::sum)==1){
                        System.out.println("first "+group+" ref="+r.outcome+" current="+y.outcome+
                            " events="+r.events.size()+"/"+y.events.size()+" vertices="+r.vertices.size()+"/"+y.vertices.size());
                    }
                }
            }
            return r;
        }
        Result visit(String label,Scene x)throws Exception{return compare(label,x,false,0);}
        static Vec3 point(double x,double y){return new Vec3(x,y,0);}
        static Scene segment(){return new Scene(point(-.5,0),point(.5,0));}
        static Scene path(int count){
            Vec3[] points=new Vec3[count];
            for(int i=0;i<count;i++)points[i]=point(-.8+i*1.6/Math.max(1,count-1),((i%3)-1)*.125);
            return new Scene(points);
        }
        void controls()throws Exception{
            Scene x=segment();x.stopped=true;
            require(visit("stopped",x).events.isEmpty(),"inactive");
            x=segment();x.points=null;
            require(visit("absent",x).events.isEmpty(),"absent");
            for(int i=0;i<2;i++)require(visit("short",path(i)).events.equals(List.of("size")),"short");
            for(int pass=1;pass<=2;pass++){
                x=segment();x.pass=pass;x.width=800;x.height=500;
                Result r=visit("straight",x);
                require(r.outcome.equals("ok") && r.vertices.size()==4 && r.mode==Mode.IMMEDIATE
                    && r.begins==1 && r.ends==1 && r.flushes==1 && r.disables==1,r);
                for(int i=0;i<4;i++){
                    float sign=i==0||i==3?1:-1;
                    QuadVertex expected=new QuadVertex(bits(i<2?-.5f:.5f),bits(sign*.01f),bits(0),bits(.5f),bits(-sign),BLUE);
                    require(r.vertices.get(i).equals(expected),r.vertices);
                }
                for(int count:new int[]{3,4,6,12,13,14,15,16,17,20,22,24,25,26,31,32,33,34,48,49,50,96,97,128,257}){
                    x=path(count);x.pass=pass;
                    int expected=Math.clamp(96/(count-1),2,8)*(count-1);
                    r=visit("curve",x);
                    require(r.begins==expected && r.vertices.size()==4*expected && r.ends==expected &&
                        r.flushes==1 && r.disables==1 && r.mode==Mode.IMMEDIATE && r.outcome.equals("ok"),count+"/"+r.begins);
                }
            }
            x=segment();x.hidden=true;require(visit("hidden",x).clipReads==0,"visibility");
            x=segment();x.collapse=true;require(visit("collapse",x).vertices.isEmpty(),"coincident");
            x=segment();x.pass=0;
            Result r=visit("unknown-mode",x);
            require(r.outcome.equals("NoWhenBranchMatchedException") && r.flushes==1 && r.disables==1,"unknown mode");
            for(boolean stopped:new boolean[]{false,true})for(int pass:new int[]{1,2})for(int n:new int[]{0,1,2,3,16,100}){
                x=path(n);x.stopped=stopped;x.pass=pass;x.alternate=true;
                r=visit("alternate",x);
                require(r.outcome.equals(n==0?"IndexOutOfBoundsException":"NoWhenBranchMatchedException")
                    && r.ends==0 && r.flushes==1 && r.disables==1 && r.mode==Mode.IMMEDIATE,r);
            }
        }
        void geometry()throws Exception{
            for(int axis=0;axis<3;axis++)for(double sign:new double[]{-1,1}){
                double x=axis==0?sign*2:0,y=axis==1?sign*2:0,z=axis==2?sign*2:0;
                Vec3 outside=new Vec3(x,y,z);
                Scene crossing=new Scene(Vec3.ZERO,outside);
                Result clip=compare("boundary",crossing,true,0);
                require(clip.outcome.equals("0/0/0/"+bits((float)x/2)+"/"+bits((float)y/2)+"/"+bits((float)z/2)),clip);
                Scene gone=new Scene(outside,outside.scale(1.5));
                require(compare("outside",gone,true,0).outcome.equals("clipped"),"outside");
            }
            for(float d:new float[]{-2,-1,Math.nextDown(-1f),-0f,0f,1e-7f,1e-6f,Math.nextUp(1e-6f),1,1.00001f,
                Math.nextUp(1.00001f),Float.MAX_VALUE,Float.NEGATIVE_INFINITY,Float.POSITIVE_INFINITY,Float.NaN}){
                for(int flip=-1;flip<10;flip++){
                    Scene x=new Scene(point(d,.2),point(.1,-.9));
                    x.clipFlip=flip;
                    compare("edge",x,true,4);
                    x.projection.m33(d);
                    compare("w",x,true,0);
                    x=segment();x.clipFlip=flip;x.width=0;x.height=-1;
                    visit("flip",x);
                }
            }
            for(int i=0;i<256;i++){
                Scene x=segment();
                x.eye=point(2,0);
                Result r=compare("camera",x,true,i);
                require(r.outcome.equals("clipped")==((i&4)!=0),i);
                require(r.events.contains("eye")==((i&4)!=0),"camera mask");
            }
            Random rnd=new Random(0x47c628edL);
            for(int i=0;i<1250;i++){
                int count=2+rnd.nextInt(7);
                Vec3 eye=new Vec3(rnd.nextDouble(-1e6,1e6),rnd.nextDouble(40,150),rnd.nextDouble(-1e6,1e6));
                Vec3[] v=new Vec3[count];
                for(int j=0;j<count;j++)v[j]=eye.add(rnd.nextDouble(-3,3),rnd.nextDouble(-2,2),rnd.nextDouble(-4,2));
                Scene x=new Scene(v);x.eye=eye;x.pass=1+i%2;x.width=rnd.nextInt(2,4096);x.height=rnd.nextInt(1,2160);
                x.projection.setPerspective(1.4f,(float)x.width/x.height,.02f,30f);
                x.view.translate(.125f,-.0625f,.5f);
                Result p=compare("projection",x,true,4);
                require(!p.outcome.endsWith("Exception"),p);
                if(i%3==0)continue;
                Result r=visit("random",x);
                require(r.outcome.equals("ok") && r.mode==Mode.IMMEDIATE && r.flushes==1 && r.disables==1 &&
                    r.begins==r.ends && r.vertices.size()==4*r.begins,r.outcome);
            }
        }
        void failures()throws Exception{
            for(int i=0;i<8;i++){
                Scene x=segment();
                switch(i){
                    case 0->x.missingFrame=true;
                    case 1->x.missingCamera=true;
                    case 2->x.missingTarget=true;
                    case 3->x.noStack=true;
                    case 4->x.missingPose=true;
                    case 5->x.noPosition=true;
                    case 6->x.missingWindow=true;
                    case 7->x.invalidNode=true;
                }
                Result result=visit("missing",x);
                require(result.outcome.equals(i==7?"ClassCastException":"NullPointerException"),result);
                ++invalid;
            }
            for(int pass:new int[]{1,2})for(int n:new int[]{2,3}){
                Scene x=path(n);x.pass=pass;
                Result base=visit("before",x);
                for(int at=1;at<=base.events.size();at++){
                    x.fail=at;
                    Result r=visit("fault",x);
                    require(r.outcome.equals("injected"),r.outcome);
                    String step=base.events.get(at-1);
                    if(step.equals("xyz")||step.equals("uv")||step.equals("color")){
                        require(r.begins==r.ends && r.flushes==1 && r.disables==1 && r.mode==Mode.IMMEDIATE,step);
                    }
                    if(step.equals("flush"))require(r.disables==0,step);
                    if(step.equals("factory"))require(r.flushes==0 && r.disables==0,step);
                }
            }
        }
        Trace all()throws Exception{
            controls();geometry();failures();
            Trace result=new Trace(cases,direct,lines,vertices,injected,rejected,alternate,invalid,
                differences,observableDifferences,HexFormat.of().formatHex(digest.digest()));
            System.out.println("changed "+groups);
            System.out.println(result);
            require(differences==0,result);
            return result;
        }
    }
    public static Trace overlay(Path ref,Path candidate)throws Exception{return new Matrix(ref,candidate).all();}
    public static void main(String... args)throws Exception{
        overlay(Path.of(args[0]),Path.of(args[1]));
        System.out.println("PASS WALK route, spline, clip planes, line vertices, mode selection and cleanup");
    }
}
