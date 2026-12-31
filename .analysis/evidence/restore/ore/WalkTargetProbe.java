import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.charset.StandardCharsets;
import java.nio.file.Path;
import java.security.MessageDigest;
import java.util.*;
import java.util.jar.JarFile;
import net.minecraft.core.BlockPos;
import net.minecraft.world.phys.Vec3;
import org.objectweb.asm.ClassWriter;
import org.objectweb.asm.Opcodes;
import org.objectweb.asm.commons.ClassRemapper;
import org.objectweb.asm.commons.Remapper;
import org.objectweb.asm.tree.*;

/**
 * Test the waypoint follower directly and through its own tick handler.
 * The separate projected WALK selector takes a List and belongs to another class.
 * Keep both distance functions. Observe key, aim and ray calls at their boundaries.
 */
public final class WalkTargetProbe {
    private static final String C="me/octo/client/", U=C+"utils/", P=U+"player/", R=P+"pathfinder/";
    private static final String WALK=C+"IllIllllIlIllIIIlIlIlIllllllllIlIlIIllIIIIIllllIIlllIllIlIlIIIIIlIlllIlllIllIIlllllll", EVENT=C+"events/impl/llIlIIIIlIlllIIllllIIllIllIIIlIIIIIIIlIIIllIIllIllllllllllIllIIIllIlIlIlIlIIlIIIllIII", MATH=U+"IlIIIllIllIIIIIIIIllIIIIIlIlIIIlIllIlllIlIlIlIIIllIlIIIlIIlIlIllIllIIlllIlllIllllIlIl";
    private static final String NODE=R+"IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI$IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll", KIND=R+"IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI$llIIlllIIllIlllllllIllIlIIIIllllllIlIlIIllllllIllllIIIIlIIIlllllIlllIlIIlIlIllIIIlIIl";
    private static final String V="Lnet/minecraft/world/phys/Vec3;", PAIR="("+V+V+")D";
    private static final String ERROR="(Lkotlin/NoWhenBranchMatchedException;)Lkotlin/NoWhenBranchMatchedException;";
    private static final Map<String,Class<?>> TYPES=Map.ofEntries(
            Map.entry("net/minecraft/client/Minecraft",Client.class),
            Map.entry("net/minecraft/client/player/LocalPlayer",Player.class),
            Map.entry("net/minecraft/world/entity/Entity",Entity.class),
            Map.entry(EVENT,Event.class),Map.entry(NODE,Node.class),Map.entry(KIND,Kind.class),
            Map.entry(P+"IIlllIlIIIlllllllIIlllllIIIlIIllIIlllIlllllIIlIllllIIlllIIllllIIlIlIllllIllIlllllIlll",Position.class),Map.entry(P+"llIIlllIIllIlllllllIllIlIIIIllllllIlIlIIllllllIllllIIIIlIIIlllllIlllIlIIlIlIllIIIlIIl",Keys.class),
            Map.entry(U+"lIllIIlIlIlIlllllIlIIIIlIIlllllllIlllIllIIIlllIIlIIlIllllllllIlIlIlllIlIIIIllIlIIIllI",Sight.class),Map.entry(P+"IllIIlIIIIlIIIlIlIlllllIIIIlllllIlIllIllIIllIIlllIllllIIIlIIIllIIlIIIIllIlIlIIIlllIll",World.class),
            Map.entry(WALK+"$llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll",Request.class),Map.entry(U+"lIIllIIIlllIIIlIIIIllllllIIlllIIllllIIIllllllllIIlIIIlllIllllIlllIllIIIIIIllIIIlllIlI",Timer.class),
            Map.entry(R+"llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll",Rotation.class),Map.entry(C+"IllllllIllIIIllIllIIlIIIllIllIlIlIlIllllllllIIlllIllllIllIlIIIIlIIlIIIlIIlIlIIlIIIIlI",Service.class),
            Map.entry(C+"IllllllIllIIIllIllIIlIIIllIllIlIlIlIllllllllIIlllIllllIllIlIIIIlIIlIIIlIIlIlIIlIIIIlI$llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll",Companion.class),Map.entry(C+"llIlIlIIlIIlIlIllIIIIIIIIlIIIIlIIlIIllllllIIIllIIllllIlIlllIIIIllIIIIlllllIlIIllllIIl",Special.class),
            Map.entry(P+"llllIllIIlllIllIIlllIllIIIIlIlIIIIIllIIIlIlllIIllIIllllllIlIlllIIIllIlIIlIlIIllIIIIll",Sneak.class));
    private static final Map<String,String> FIELDS=Map.ofEntries(
            Map.entry("lIlIIllIIIIIIIIlIllIllIllIIIlIlllIlIlIllIlIIlllIllIIIllllllIlIlIIlIIIllIIIlIIlIIIIlll","client"),Map.entry("llIllIllIllllllIllIlIIIlIllIIlIlIllIllIllIIIllIIlIlIIIllllllllIllIlllllIlIIlIlIlllllI","route"),Map.entry("IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI","target"),
            Map.entry("IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl","radius"),Map.entry("lIIIIIIlllIlllllIlllIllIIIlIlllIllIlIllIIIlllIlIllIlIllllllIIlIIlIlllIIIlIIIlIIlIlIIl","cursor"),Map.entry("lllIlIIIIIllIIIIlllIlllIIIlllIllllIIIlIIlIlIIlllIIIIIlIllIlIlIlllIlIIlllIIlIlIIlllIlI","ahead"),
            Map.entry("IIllllIllllIIIIllIIlIllIIlIllIlIlllIlIlIlIIIllIllIllIllIlIIIlllIlllIlIllllIlIIlIIllll","jump"),Map.entry("IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl","idle"),Map.entry("lIIlIlIlIllIlIIIlllIllllIllIIlllllIlIlIIlIIlIIlIIlllIlllIIllIIlllIIIIIlIIIIIlIlllllIl","loaded"),
            Map.entry("IlIIlllIllIIlIlllIlIIlIIlIIIlllIIIllIlIllllllIlllIIIIIIlIlIIIIllIIlllIIlIlIIIIlllllII","request"),Map.entry("IllIlllIlIIlIlIllIlllIlIlIIIIIIIllllllIIIIIllIIIlIlIllllIlllIllIllllIllllIlllllIllIIl","movement"),Map.entry("IlIlIlIIIIIlIllllllIllIIIIllIlIIlIIIlllllIllIIlIIlIIIllIlIlIIllIlIIllIIllllIlIIllIlIl","horizontal"),
            Map.entry("IIllIlIlIlIIlIIIlIIIIlIlIllllIlIlIIIIlIIlIIlIIlllIllllllIlIIIlIllIllIlllIlIllIllIllIl","release"),Map.entry("IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII","rotate"),Map.entry("llIIllIIllIlIIlIIllllIlIlIIllIlIIIlIIlIIIIlIIIIllIllllIIlIIlllIllIllIlIllIIlllIlIlIlI","flags"));
    private static final Remapper MAPPING=new Remapper(Opcodes.ASM9){
        @Override public String map(String name){
            Class<?> type=TYPES.get(name);
            return type==null?name:type.getName().replace('.','/');
        }
        @Override public String mapFieldName(String owner,String name,String desc){
            if(owner.equals(WALK))return FIELDS.getOrDefault(name,name);
            if(owner.equals(KIND)&&name.equals("lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII"))return "SPECIAL";
            if(owner.equals(MATH)&&name.equals("IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl"))return "INSTANCE";
            if(owner.equals(C+"IllllllIllIIIllIllIIlIIIllIllIlIlIlIllllllllIIlllIllllIllIlIIIIlIIlIIIlIIlIlIIlIIIIlI")&&name.equals("IllIlllIlIIlIlIllIlllIlIlIIIIIIIllllllIIIIIllIIIlIlIllllIlllIllIllllIllllIlllllIllIIl"))return "INSTANCE";
            if(TYPES.containsKey(owner)&&name.equals("IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI"))return "INSTANCE";
            return name;
        }
    };
    private static String vec(Vec3 v){
        if(v==null)return "null";
        return Double.toHexString(v.x)+","+Double.toHexString(v.y)+","+Double.toHexString(v.z);
    }
    private static final class Scene {
        final List<Node> nodes=new ArrayList<>();
        Vec3 feet=Vec3.ZERO, target=new Vec3(0,.5,5), waypoint=new Vec3(1,0,0);
        double eyeY=1.625,radius=12;
        boolean player=true,route=true,guard=true,jump,rotate=true,idle,release,other;
        int cursor,ahead,sight,skip,throwAt;
        Scene(int count){
            for(int i=0;i<count;i++)add(i==0?waypoint:new Vec3(i*2,1,0),Kind.BASIC);
        }
        void add(Vec3 v,Kind k){nodes.add(new Node(nodes.size(),v,k));}
        List<Node> observed(){
            return new AbstractList<>(){
                @Override public Node get(int i){event("get="+i);return nodes.get(i);}
                @Override public int size(){event("size");return nodes.size();}
            };
        }
    }
    private static Scene scene;
    private static final List<String> steps=new ArrayList<>();
    private static int rays;
    private static Vec3 sent;
    private static RuntimeException injected;
    private static void event(String s){
        steps.add(s);
        if(steps.size()==scene.throwAt)throw injected;
    }
    public enum Kind { BASIC, SPECIAL }
    public record Node(int id,Vec3 point,Kind kind){
        public BlockPos a(){event("block="+id);return BlockPos.containing(point);}
        public Vec3 b(){event("point="+id);return point;}
        public Kind c(){event("kind="+id);return kind;}
    }
    public static class Entity {}
    public static final class Event {}
    public static final class Player extends Entity {
        public boolean horizontalCollision;
        public double getEyeY(){event("eye");return scene.eyeY;}
    }
    public static final class Client {public Player player;}
    public static final class Position {
        public static Vec3 a(Entity e){event("position="+(e instanceof Player));return scene.feet;}
    }
    public static final class World {
        public static boolean m(){event("ready");return true;}
        public static boolean n(){event("blocked");return false;}
        public static Vec3 w(){event("feet");return scene.feet;}
    }
    public static final class Request {
        public BlockPos a(){event("goal");return BlockPos.ZERO;}
    }
    public record Timer(String name){
        public boolean a(Number n){event(name+"="+n);return false;}
        public void f(){event("reset="+name);}
    }
    public static final class Keys {
        public static final Keys INSTANCE=new Keys();
        public void a(String key,boolean pressed){event("key="+key+"/"+pressed);}
        public boolean a(String key){event("read="+key);return false;}
    }
    public static final class Sneak {
        public static final Sneak INSTANCE=new Sneak();
        public Timer g(){event("sneak");return new Timer("delay");}
    }
    public static final class Rotation {
        public static final Rotation INSTANCE=new Rotation();
        public void a(float strength){event("strength="+strength);}
        public void a(Vec3 target){event("send="+vec(target));sent=target;}
        public void j(){event("clear");sent=null;}
    }
    public static final class Service {public static final Companion INSTANCE=new Companion();}
    public static final class Companion {
        public Special f(){event("special");return new Special();}
    }
    public static final class Special {
        public static boolean a(Special self,BlockPos p,Integer i,int mask,Object marker){
            event("move="+p.asLong()+"/"+i+"/"+mask+"/"+marker);return true;
        }
    }
    public static final class Sight {
        public static final Sight INSTANCE=new Sight();
        public static boolean a(Sight self,Vec3 from,Vec3 to,Vec3 via,int steps,boolean a,double b,boolean c,boolean d,
                                double e,int mask,Object marker){
            event("ray="+(self==INSTANCE)+"/"+vec(from)+"/"+vec(to)+"/"+vec(via)+"/"+steps+"/"+a+"/"+b+
                    "/"+c+"/"+d+"/"+e+"/"+mask+"/"+marker);
            return (scene.sight&(1<<rays++))!=0;
        }
    }
    public static class Inputs {
        public boolean a(Node node,Vec3 feet){event("reached="+node.id);return node.id<scene.skip;}
        public boolean[] a(Node node){event("inputs="+node.id);return new boolean[]{true,false,false,false};}
        public boolean a(int count,boolean mode){event("retry="+count+"/"+mode);return false;}
        public void a(BlockPos endpoint){event("replan="+endpoint.asLong());}
        public boolean h(){event("jump");return scene.jump;}
        public void i(){event("timers");}
        public void j(){event("release");}
        public void k(){event("finish");}
    }

    private static final class Loader extends ClassLoader {
        Loader(){super(WalkTargetProbe.class.getClassLoader());}
        Class<?> define(ClassNode node){
            ClassWriter writer=new ClassWriter(ClassWriter.COMPUTE_MAXS);
            node.accept(new ClassRemapper(writer,MAPPING));
            byte[] body=writer.toByteArray();
            return defineClass(node.name.replace('/','.'),body,0,body.length);
        }
    }
    private record Result(String target,boolean direct,int cursor,int ahead,boolean release,
                          int rays,String error,List<String> steps){}
    private static final class Runner {
        final Object subject;
        final Method tick,choose;
        final Map<String,java.lang.reflect.Field> fields=new HashMap<>();
        Runner(Path archive)throws Exception{
            Loader loader=new Loader();
            try(JarFile jar=new JarFile(archive.toFile())){
                var math=WalkArrivalProbe.read(jar,MATH);
                var dist=WalkArrivalProbe.base(math,Set.of("IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl"));
                for(String name:List.of("a","c"))dist.methods.add(WalkArrivalProbe.require(math,name,PAIR));
                Class<?> geometry=loader.define(dist);
                geometry.getField("INSTANCE").set(null,geometry.getConstructor().newInstance());
                var src=WalkArrivalProbe.read(jar,WALK);
                var c=WalkArrivalProbe.base(src,FIELDS.keySet());
                c.superName=Inputs.class.getName().replace('.','/');
                for(var op:c.methods.getFirst().instructions)if(op instanceof MethodInsnNode call)call.owner=c.superName;
                c.methods.add(WalkArrivalProbe.require(src,"l","()[I"));
                c.methods.add(WalkArrivalProbe.require(src,"a",ERROR));
                c.methods.add(WalkArrivalProbe.require(src,"a","(L"+WALK+";IZILjava/lang/Object;)Z"));
                c.methods.add(WalkArrivalProbe.require(src,"a","(L"+EVENT+";)V"));
                c.methods.add(WalkArrivalProbe.require(src,"b","("+V+")"+V));
                Class<?> type=loader.define(c);
                subject=type.getConstructor().newInstance();
                tick=type.getDeclaredMethod("a",Event.class);
                choose=type.getDeclaredMethod("b",Vec3.class);choose.setAccessible(true);
                for(String name:FIELDS.values())fields.put(name,type.getField(name));
            }
        }
        void set(String name,Object value)throws ReflectiveOperationException{fields.get(name).set(subject,value);}
        int get(String name)throws ReflectiveOperationException{return fields.get(name).getInt(subject);}
        Result run(Scene s,boolean cycle)throws Exception{
            steps.clear();scene=s;rays=0;sent=null;
            injected=s.other?new IllegalArgumentException("observer"):new kotlin.NoWhenBranchMatchedException();
            Client client=new Client();
            if(s.player)client.player=new Player();
            set("client",client);set("flags",s.guard?new int[]{1}:null);
            set("route",s.route?s.observed():null);
            set("target",s.target);set("radius",s.radius);set("cursor",s.cursor);set("ahead",s.ahead);
            set("jump",s.jump);set("idle",s.idle);set("loaded",s.nodes.size());set("request",new Request());
            set("movement",new Timer("movement"));set("horizontal",new Timer("horizontal"));
            set("release",s.release);set("rotate",s.rotate);
            String error="";
            try{
                if(cycle)tick.invoke(subject,new Event());
                else sent=(Vec3)choose.invoke(subject,s.waypoint);
            }catch(InvocationTargetException thrown){
                Throwable t=thrown.getCause();
                if(t!=injected&&!(t instanceof NullPointerException||t instanceof IndexOutOfBoundsException))throw thrown;
                error=t.getClass().getName()+(t==injected?"/same":"");
            }
            return new Result(vec(sent),sent!=null&&sent==s.target,get("cursor"),get("ahead"),
                    fields.get("release").getBoolean(subject),rays,error,List.copyOf(steps));
        }
    }
    public record Trace(int cases,String sha256,int ticks,int direct,int propagated,int rays){}
    private static void check(boolean result,Object value){if(!result)throw new AssertionError(value);}
    private static double[] around(double value){return new double[]{Math.nextDown(value),value,Math.nextUp(value)};}
    private static final class Matrix {
        int cases,ticks,direct,propagated,rays,changed;
        final Map<String,Integer> groups=new TreeMap<>();
        final Runner first,second;
        final MessageDigest sum=MessageDigest.getInstance("SHA-256");
        Matrix(Path a,Path b)throws Exception{first=new Runner(a);second=b==null?null:new Runner(b);}
        Result test(String group,Scene s,boolean cycle)throws Exception{
            Result actual=first.run(s,cycle);
            if(second!=null){
                Result other=second.run(s,cycle);
                if(!actual.equals(other)){
                    if(++changed<=2)System.out.println("first "+group+" "+cycle+" "+actual+" vs "+other);
                    groups.merge(group+"/"+cycle,1,Integer::sum);
                }
            }
            sum.update((group+"/"+cycle+"/"+actual+"\n").getBytes(StandardCharsets.UTF_8));
            cases++;
            if(cycle)ticks++;
            if(actual.direct)direct++;
            if(actual.error.endsWith("/same"))propagated++;
            rays+=actual.rays;
            return actual;
        }
        void both(String group,Scene s)throws Exception{test(group,s,false);test(group,s,true);}
        Trace all()throws Exception{
            for(boolean cycle:new boolean[]{false,true}){
                var sample=new Scene(3);
                Result r=test("three",sample,cycle);
                check(r.direct&&r.ahead==0&&r.rays==0&&r.error.isEmpty(),r);
                if(cycle)check(r.steps.contains("strength=1.0")&&r.steps.contains("send="+vec(sample.target)),r);
                sample.target=new Vec3(12,0,0);
                r=test("equal",sample,cycle);
                check(!r.direct&&r.ahead==2&&r.rays==2,r);
                sample.target=new Vec3(Math.nextDown(12.0),0,0);
                r=test("below",sample,cycle);
                check(r.direct&&r.ahead==0,r);
                sample=new Scene(4);
                r=test("four",sample,cycle);check(!r.direct&&r.ahead==2,r);
                sample.cursor=2;r=test("penultimate",sample,cycle);check(r.direct&&r.ahead==0,r);
                sample=new Scene(3);sample.target=null;r=test("no-target",sample,cycle);
                check(!r.direct&&r.rays==2,r);
                sample=new Scene(3);sample.rotate=false;
                r=test("disabled",sample,cycle);
                check(cycle?r.steps.contains("clear")&&r.target.equals("null"):r.direct,r);
                for(int count:new int[]{3,4}){
                    var trial=new Scene(count);
                    int steps=test("count",trial,cycle).steps.size();
                    for(int at=1;at<=steps;at++)for(boolean other:new boolean[]{true,false}){
                        trial.throwAt=at;trial.other=other;
                        r=test("injection",trial,cycle);check(r.error.endsWith("/same"),r);
                    }
                }
            }
            for(int n=1;n<=7;n++)for(int c=0;c<n;c++)for(int a=0;a<n;a++)
                for(double v:new double[]{Math.nextDown(12.0),12.0,Math.nextUp(12.0),
                        Double.NaN,Double.POSITIVE_INFINITY,0,4})
                    for(int ray=0;ray<4;ray++){
                        Scene s=new Scene(n);s.target=new Vec3(v,0,0);s.cursor=c;s.ahead=a;s.sight=ray;
                        both("cursor",s);
                    }
            for(double radius:new double[]{-1,-0.0,1.0,5.25,16,Double.NaN,Double.POSITIVE_INFINITY})
                for(int len=1;len<=5;len++)for(double x:around(radius)){
                    Scene s=new Scene(len);s.radius=radius;s.target=new Vec3(0,x,0);
                    both("radius",s);
                }
            for(double v:new double[]{1,1.5,2,3,4.5,6,10,12})for(double x:around(v))
                for(double z:new double[]{Math.nextDown(10.0),10,Math.nextUp(10.0)})
                    for(int flags=0;flags<16;flags++){
                        Scene s=new Scene(0);s.target=null;s.jump=(flags&1)!=0;s.sight=flags>>>2;
                        s.waypoint=new Vec3(x,0,0);s.add(s.waypoint,Kind.BASIC);
                        s.add(new Vec3(x,0,z),(flags&2)==0?Kind.BASIC:Kind.SPECIAL);
                        s.add(new Vec3(4.5,0,0),Kind.BASIC);
                        both("fallback",s);
                    }
            for(int flags=0;flags<32;flags++){
                Scene s=new Scene(3);
                s.guard=(flags&1)==0;s.player=(flags&2)==0;s.route=(flags&4)==0;
                s.idle=(flags&8)!=0;if((flags&16)!=0)s.waypoint=null;
                test("null",s,false);
                if(s.guard)test("tick-null",s,true);
            }
            for(int cursor:new int[]{-3,-1,0,1,4,Integer.MAX_VALUE})for(int n:new int[]{0,1,3,4}){
                Scene s=new Scene(n);s.cursor=cursor;s.target=null;test("bounds",s,false);
            }
            for(long seed:new long[]{0x53484f5254L,0x41494d484f4c44L}){
                Random gen=new Random(seed);
                for(int i=0;i<1024;i++){
                    int n=gen.nextInt(9)+1;
                    var s=new Scene(0);
                    s.feet=new Vec3(gen.nextInt(8)-4,gen.nextInt(7)-3,gen.nextInt(8)-4);
                    s.eyeY=s.feet.y+gen.nextDouble(1.35,1.8);
                    for(int j=0;j<n;j++)s.add(s.feet.add(gen.nextDouble(-8,8),gen.nextInt(9)-4,
                            gen.nextDouble(-8,8)),gen.nextInt(8)==0?Kind.SPECIAL:Kind.BASIC);
                    s.cursor=gen.nextInt(n);s.ahead=gen.nextInt(n);s.waypoint=s.nodes.get(s.cursor).point;
                    s.target=gen.nextBoolean()?null:s.feet.add(gen.nextDouble(13),gen.nextInt(5),gen.nextDouble(9));
                    s.sight=gen.nextInt(4);s.skip=gen.nextInt(n+1);s.jump=gen.nextBoolean();
                    s.rotate=gen.nextInt(8)!=0;s.release=gen.nextBoolean();
                    both(seed==0x53484f5254L?"seed":"holdout",s);
                }
            }
            Trace trace=new Trace(cases,HexFormat.of().formatHex(sum.digest()),ticks,direct,propagated,rays);
            System.out.println(trace+" differences="+changed+" groups="+groups);
            check(changed==0,"WALK target mismatches "+changed);
            return trace;
        }
    }
    public static Trace compare(Path first,Path second)throws Exception{return new Matrix(first,second).all();}
    public static void main(String[] args)throws Exception{
        var t=compare(Path.of(args[0]),Path.of(args[1]));
        System.out.println("PASS "+t.cases+" waypoint follower checks");
    }
}
