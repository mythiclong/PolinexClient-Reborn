import java.lang.reflect.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.Path;
import java.security.MessageDigest;
import java.util.*;
import kotlin.jvm.functions.Function0;
import net.minecraft.core.BlockPos;
import net.minecraft.world.phys.Vec3;

/**
 * Exercise the two mining counters, level particle handler and ray defaults.
 * The archive computes duration, damage, offsets and the ranged ray endpoint.
 * World, equipment, tuning, guard values and the final ray hit are controlled.
 */
public class MiningFeedbackProbe {
    static final String P="me/octo/client/", U=P+"utils/", MC="net/minecraft/";
    static final String OWNER=P+"IIIlIIlIIlIIlllllIIIIlllIllllllllIIIIlllIIlIIIllIlIIIIIlllIllIIllIlIlIlIIlIIIlIllIlll", TARGET=OWNER+"$IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI", EVENT=P+"events/impl/lIIIlIllllIIllIlIlIllIlIllllIIlIIlIIIllllIlIllIIllIIIlllIIIIllIlIIllIlllIIIIllIIlIIlI";
    static final String RAY=U+"llIIlIllllIllllIlIIIlllIllllIlllIlIllIIIIlIlIlllIIIllIIlllIIllllIlllIIIllIlIIIIIIIlll", RATE=U+"lIIllIlIIllIIIlIIlIIlIIllIIllIIIllIIIlIlIIlIlIlIlIlIllIllIlIIlIIIllIlIIIlIIlIIlIIIlII", V="L"+MC+"world/phys/Vec3;", B="L"+MC+"core/BlockPos;";
    static final String RE="a(Ljava/lang/Exception;)Ljava/lang/Exception;";
    static final BlockPos ORE=new BlockPos(19,149,-8);
    static final Vec3 PARTICLE=new Vec3(19.5,149.75,-7.75), FOOT=new Vec3(18,148,-6.5);
    static final NoSuchElementException STOP=new NoSuchElementException("controlled read");
    static final ConcurrentModificationException CHANGED=new ConcurrentModificationException("changed");
    static final String MATERIALS="oihjkqrstuvwxyzABnlm?";
    static StringBuilder log;
    static int step,stopAt;
    static boolean alternate;
    static void event(String op) {
        log.append(op).append(';');
        int k=++step;
        if(k==stopAt) throw STOP;
        if(k==-stopAt) throw CHANGED;
    }
    static void check(boolean value,Object label) { if(!value) throw new AssertionError(label); }
    static String vec(Vec3 v){return v==null?"-":v.x+","+v.y+","+v.z;}
    static Object invoke(Object subject,Method method,Object...args) {
        try { return method.invoke(subject,args); }
        catch (InvocationTargetException ex) {
            if (ex.getCause() instanceof RuntimeException e) throw e;
            if (ex.getCause() instanceof Error e) throw e;
            throw new AssertionError(ex.getCause());
        } catch (ReflectiveOperationException ex) { throw new AssertionError(ex); }
    }

    public enum ToolKind { IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl, OTHER }
    public enum Zone { IllIlllIlIIlIlIllIlllIlIlIIIIIIIllllllIIIIIllIIIlIlIllllIlllIllIllllIllllIlllllIllIIl, OTHER }
    public record Tool(double speed,int level,ToolKind kind) {
        public double b() { event("base");return speed; }
        public double c() { event("mithril");return 42.75; }
        public double d() { event("gem");return 67.5; }
        public ToolKind f() { event("kind");return kind; }
        public double i() { event("resist");return 10.25; }
        public int j() { event("level");return level; }
    }
    public static final class Rules {
        public static final Rules IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl=new Rules();
        static final int[] bits={1};
        public static int[] c() {event("rule");return bits;}
        static boolean is(State s,char code){event("is"+code);return s.material==code;}
        public boolean o(State s){return is(s,'o');}
        public boolean i(State s){return is(s,'i');}
        public boolean h(State s){return is(s,'h');}
        public boolean j(State s){return is(s,'j');}
        public boolean k(State s){return is(s,'k');}
        public boolean q(State s){return is(s,'q');}
        public boolean r(State s){return is(s,'r');}
        public boolean s(State s){return is(s,'s');}
        public boolean t(State s){return is(s,'t');}
        public boolean u(State s){return is(s,'u');}
        public boolean v(State s){return is(s,'v');}
        public boolean w(State s){return is(s,'w');}
        public boolean x(State s){return is(s,'x');}
        public boolean y(State s){return is(s,'y');}
        public boolean z(State s){return is(s,'z');}
        public boolean A(State s){return is(s,'A');}
        public boolean B(State s){return is(s,'B');}
        public boolean n(State s){return is(s,'n');}
        public boolean l(State s){return is(s,'l');}
        public boolean m(State s){return is(s,'m');}
        public boolean D(State s){event("D");return s.bonus==1;}
        public boolean F(State s){event("F");return s.bonus==2;}
    }
    public record State(char material,int bonus) {}
    public static final class Level {
        public State getBlockState(BlockPos p) { event("block"+p.getY());return state; }
    }
    public static final class Player {
        boolean submerged,grounded=true;
        public boolean onGround(){event("ground");return grounded;}
        public boolean isInLiquid(){event("liquid");return submerged;}
        public double blockInteractionRange(){event("range");return 4.75;}
    }
    public static final class Client {public Level level=new Level();public Player player=new Player();}
    public static final class Info {
        public static final Info IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI=new Info();
        int stack,power,heat;
        public int A(){event("bonus");return power;}
        public int j(){event("stack");return stack;}
        public int g(){event("heat");return heat;}
    }
    public static final class Regions {
        public static final Regions IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI=new Regions();
        Zone zone;
        public Zone g(){event("zone");return zone;}
    }
    public static final class TickMode {
        public static final TickMode lIIlIlIlIllIlIIIlllIllllIllIIlllllIlIlIIlIIlIIlIIlllIlllIIllIIlllIIIIIlIIIIIlIlllllIl=new TickMode();
        boolean enabled;
        public boolean aA(){event("glide");return enabled;}
    }
    public static final class Clock { public static double lllIlIIIIIllIIIIlllIlllIIIlllIllllIIIlIIlIlIIlllIIIIIlIllIlIlIlllIlIIlllIIlIlIIlllIlI; }
    public static final class Settings {
        public static final Settings IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl=new Settings();
        public Slider b(){event("threshold");return new Slider(17);}
        public Slider c(){event("regular");return new Slider(3);}
        public Slider d(){event("fast");return new Slider(5);}
    }
    public record Slider(int value) {public int O(){event("option");return value;}}
    static Client client;
    static State state;
    public static class RateBase {
        public static Tool IlIlIlIIIIIlIllllllIllIIIIllIlIIlIIIlllllIllIIlIIlIIIllIlIlIIllIlIIllIIllllIlIIllIlIl;
        public static double llIIlIIIlIlIlIIIllIlIlllllllllIllIlIlIIIlIlIllIllIIIllIIlllllIIllIlIIlIllllIlIllIlllI;
        public static Function0<Number> IllIlllIlIIlIlIllIlllIlIlIIIIIIIllllllIIIIIllIIIlIlIllllIlllIllIllllIllllIlllllIllIIl=()->{event("supplier");return 33.125;};
        public static boolean IIllIlIlIlIIlIIIlIIIIlIlIllllIlIlIIIIlIIlIIlIIlllIllllllIlIIIlIllIllIlllIlIllIllIllIl,fast;
        public static int llllllIIIlIlIIIllllIIIIllIIlIlIlIIIlIIlIlIIIlllIlIllIlllIIllIlIIIIIllIlIlIlIlllllllIl;
        public static double extra;
        public static Exception a(Exception e){return e;}
        public Client a(){event("world");return client;}
        public double A(){event("extra");return extra;}
        public boolean m(){event("fast?");return fast;}
    }
    public static final class Meter {
        public static Meter IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI;
        private final Object actual;
        private final Method ticks,work,current;
        Meter(Path file,Map<String,Class<?>> types) throws Exception {
            var type=MethodFixture.extract(file,RATE,RateBase.class,types,
                    "a("+B+"I)I","a("+B+"DZ)D","g()L"+U+"llIlllllllllllIlIIlIIIIlllIlllIIlIlllllIllIIIllIIlllIlIIlIlIlIlIIllllllIlllIIIlIlIllI$llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll;");
            actual=type.getConstructor().newInstance();
            ticks=type.getMethod("a",BlockPos.class,int.class);
            work=type.getMethod("a",BlockPos.class,double.class,boolean.class);
            current=type.getMethod("g");
        }
        public Tool g(){event("tool");return (Tool)invoke(actual,current);}
        public int a(BlockPos p,int t){event("ticks"+t);return (int)invoke(actual,ticks,p,t);}
        public double a(BlockPos p,double d,boolean boost){
            event("work"+d+"/"+boost);return (double)invoke(actual,work,p,d,boost);
        }
    }
    public static final class Eyes {
        static float height;
        public static float x(){event("height");return height;}
    }
    public enum HitKind { lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII,MISS }
    public record Hit(HitKind kind,BlockPos block) {
        public HitKind b(){event("hit");return kind;}
        public BlockPos c(){event("position");return block;}
    }
    public static class RayBase {
        public static int d(){event("rayGuard");return 0;}
        public static int c(){event("viewGuard");return 1;}
        public Hit a(Vec3 to,List<?> ignore,Vec3 from) {
            event("cast"+vec(to)+"/"+ignore.size()+"/"+vec(from));
            check(ignore.isEmpty(),"expected empty filter");
            return hit;
        }
    }
    public static final class View {
        public static final View IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI=new View();
        public Client a(){event("eyeClient");return client;}
    }
    public static final class Feet {
        public static Vec3 a(Player player){event("feet");return FOOT;}
    }
    static Hit hit;
    static int calls,defaults;
    public static final class Ray {
        public static Ray IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl;
        final Object subject;
        final Method bridge,direct;
        Ray(Path file,Map<String,Class<?>> types)throws Exception {
            var type=MethodFixture.extract(file,RAY,RayBase.class,types,
                    "a(L"+RAY+";"+V+"DLjava/util/List;"+V+"ILjava/lang/Object;)L"+RAY+"$IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI;",
                    "a("+V+"DLjava/util/List;"+V+")L"+RAY+"$IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI;","a()"+V);
            subject=type.getConstructor().newInstance();
            bridge=type.getMethod("a",type,Vec3.class,double.class,List.class,Vec3.class,int.class,Object.class);
            direct=type.getMethod("a",Vec3.class,double.class,List.class,Vec3.class);
        }
        public static Hit a(Ray self,Vec3 to,double range,List<?> ignore,Vec3 from,int mask,Object marker) {
            defaults++;
            calls++;
            event("mask"+mask+"/"+vec(to)+"/"+range);
            check(self==IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl && ignore==null && from==null && marker==null && mask==12,"ray defaults");
            return (Hit)invoke(null,self.bridge,self.subject,to,range,ignore,from,mask,marker);
        }
        public Hit a(Vec3 to,double range,List<?> ignore,Vec3 from) {
            calls++;
            event("direct"+vec(to)+"/"+range);
            return (Hit)invoke(subject,direct,to,range,ignore,from);
        }
    }
    public enum Particle { CRIT,HAPPY_VILLAGER,OTHER }
    public interface Options { Particle getType(); }
    public record Packet(Particle particle) {
        public Options getParticle(){event("particle");return ()->{event("type");return particle;};}
        public double getX(){event("X");return PARTICLE.x;}
        public double getY(){event("Y");return PARTICLE.y;}
        public double getZ(){event("Z");return PARTICLE.z;}
    }
    public record Received(Packet packet) {
        public Packet k(){event("packet");return packet;}
    }
    public static class Target {
        public static String g(){event("guard");return alternate?null:"ready";}
        public BlockPos a(){event("target");return ORE;}
    }
    public static final class Ignored {}
    public Client IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl;
    public Target llIIlIIIlIlIlIIIllIlIlllllllllIllIlIlIIIlIlIllIllIIIllIIlllllIIllIlIIlIllllIlIllIlllI;
    public int IllIlllIlIIlIlIllIlllIlIlIIIIIIIllllllIIIIIllIIIlIlIllllIlllIllIllllIllllIlllllIllIIl;
    public double IlIlIlIIIIIlIllllllIllIIIIllIlIIlIIIlllllIllIIlIIlIIIllIlIlIIllIlIIllIIllllIlIIllIlIl;
    public boolean IllIIlllIIIlllllIlIIIllllIllIIlIIIIIlIIIIIIlIlllllllIIIlllIIllllIlIlIlIIlIlIIlllIllll,llIIllIIllIlIIlIIllllIlIlIIllIlIIIlIIlIIIIlIIIIllIllllIIlIIlllIllIllIlIllIIlllIlIlIlI;
    public Vec3 IIllIlIlIlIIlIIIlIIIIlIlIllllIlIlIIIIlIIlIIlIIlllIllllllIlIIIlIllIllIlllIlIllIllIllIl,llIllllIIlllIlIIllIIIIIIIIIIlIIlIlIllIIlIIlIlIlIllIllllllllIIllllIlIllIllIIIIllIIIlll;
    private boolean near,blocked,canAim;
    public boolean a(BlockPos pos,Vec3 v){event("near"+vec(v));return near;}
    public boolean G(){event("blocked");return blocked;}
    public boolean H(){event("allow");return canAim;}
    public void d(Vec3 p){event("remember"+vec(p));}

    static Map<String,Class<?>> bindings(boolean ignore) {
        var types=new HashMap<String,Class<?>>();
        types.put(MC+"client/Minecraft",Client.class);
        types.put(MC+"client/multiplayer/ClientLevel",Level.class);
        types.put(MC+"client/player/LocalPlayer",Player.class);
        types.put(MC+"world/entity/Entity",Player.class);
        types.put(MC+"world/level/block/state/BlockState",State.class);
        types.put(MC+"network/protocol/game/ClientboundLevelParticlesPacket",Packet.class);
        types.put(MC+"core/particles/ParticleOptions",Options.class);
        for (String id:List.of("ParticleType","ParticleTypes","SimpleParticleType"))
            types.put(MC+"core/particles/"+id,Particle.class);
        types.put(TARGET,Target.class);
        types.put(EVENT,Received.class);
        types.put(P+"IlIIlIllIlIlllIlIllIIlIIlIlIlIlIlllIIlIIIIIIlIIIIIIIIIlllIIlIIlIIIIIIllIllllIIlllIIIl",ignore?MiningFeedbackProbe.class:Ignored.class);
        types.put(RATE,Meter.class);
        types.put(RATE+"$IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI",ToolKind.class);
        types.put(U+"llIlllllllllllIlIIlIIIIlllIlllIIlIlllllIllIIIllIIlllIlIIlIlIlIlIIllllllIlllIIIlIlIllI$llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll",Tool.class);
        types.put(U+"IIlIIIIlIIIIlllllIlIIlIIllIIlIIllllIlllIlIIlIIlIllIIIIlIlIllIlIIlIlIlIIlIIIIlllIIlIIl",Rules.class);
        types.put(U+"IllllIIIIIlllIIllIIIIIllIlIllllIIIIllIlIlIIllIIIlllllIIIIIIIIlIIlIlIIIIIlIllIIIlIlIlI",Info.class);
        types.put(U+"IIlllIllIIllIIllIlIIlIlIlIlllllllIllIllIIIIllllIlIIIIIIlIllIIlllIlIlIIIIllllIlllllIIl",Regions.class);
        types.put(P+"IIIIIIIIlIIIIIlIlllIllllIllllIlIlllIIllIIlllIIIlIIIlllIlIlIlIIlllIIlllIIIIIlIIIlIIllI",Zone.class);
        types.put(P+"llIllIIIlIlIllllllIllllIIIIIIlIlIlIllIIIIIIlIIlIIlIllIlIlIllIlIlIlIllIIIIIllIllIllllI",TickMode.class);
        types.put(U+"lIlIIIlIlIllllllIllllIIIIllIlllIIllIlllIlIIllIlllllllIllIIIIlIIIIIIIIllllIIIlllIlIlII",Clock.class);
        types.put(P+"IIlllIIIIIlIlIlllIlIIIIIllIlIlIlIlIlIIIIllIlIIIIIIlIllllIlIIlIlllllIIllIIllIlIllIlllI",Settings.class);
        types.put(P+"IllIIlIllIIIllIlllllIIlIIIllllIlIllllllIIIllIllIIIIIIIIIIllIIIllIllIlIIllIIlIllIIIIIl",Slider.class);
        types.put(U+"player/IllIIlIIIIlIIIlIlIlllllIIIIlllllIlIllIllIIllIIlllIllllIIIlIIIllIIlIIIIllIlIlIIIlllIll",Eyes.class);
        types.put(U+"player/IIlllIlIIIlllllllIIlllllIIIlIIllIIlllIlllllIIlIllllIIlllIIllllIIlIlIllllIllIlllllIlll",Feet.class);
        types.put(U+"IllIIlIllIIIllIlIIlIIIlllllllllIIIIIIIIIlIlllIIIlIlIIIlIlIIlllIIIlIllllIIlIlIIlIlllIl",View.class);
        types.put(RAY,Ray.class);
        types.put(RAY+"$IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI",Hit.class);
        types.put(RAY+"$IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll",HitKind.class);
        return types;
    }
    enum Mode { START, TICK, PARTICLE, SEQUENCE }
    enum Variant {
        ORDINARY, ALTERNATE, SKIP, SLOW_TOOL, NO_TOOL, NO_WORLD, NO_PLAYER,
        NO_STATE, NO_TARGET, FAR, DISABLED, DONE, BLOCKED, DENIED,
        MISS, OTHER_BLOCK, HAPPY, OTHER, NO_EVENT, NO_PACKET, NO_HIT, NO_BLOCK
    }
    record Scene(Mode mode,Variant variant,char material,double speed,int tuning,float height,int fail) {}
    record Output(String result,int ticks,double work,boolean bonus,String aim,String particle,int rays,int mask,String log) {}
    private static final class Runner {
        final Class<?> subject;
        final Meter meter;
        final Ray ray;
        final Method progress,receive;
        Runner(Path file,boolean skip)throws Exception {
            var aliases=bindings(skip);
            meter=new Meter(file,aliases);
            ray=new Ray(file,aliases);
            subject=MethodFixture.extract(file,OWNER,MiningFeedbackProbe.class,aliases,
                    "a(L"+TARGET+";Z)V","a(L"+EVENT+";)V",RE);
            progress=subject.getDeclaredMethod("a",Target.class,boolean.class);
            progress.setAccessible(true);
            receive=subject.getMethod("a",Received.class);
        }
        Output test(Scene sc) throws Exception {
            var p=(MiningFeedbackProbe)subject.getConstructor().newInstance();
            log=new StringBuilder();
            step=calls=defaults=0;
            stopAt=sc.fail;
            final Variant what=sc.variant;
            alternate=what==Variant.ALTERNATE;
            client=p.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl=new Client();
            int kind=sc.tuning;
            client.player.grounded=(kind&8)==0;
            client.player.submerged=(kind&16)!=0;
            if (what==Variant.NO_PLAYER) client.player=null;
            if (what==Variant.NO_WORLD) client.level=null;
            state=what==Variant.NO_STATE?null:new State(sc.material,kind%3);
            Meter.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI=meter;
            Ray.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl=ray;
            RateBase.IlIlIlIIIIIlIllllllIllIIIIllIlIIlIIIlllllIllIIlIIlIIIllIlIlIIllIlIIllIIllllIlIIllIlIl=what==Variant.NO_TOOL?null:new Tool(sc.speed,what==Variant.SLOW_TOOL?19:20,
                    (kind&2)==0?ToolKind.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl:ToolKind.OTHER);
            RateBase.llIIlIIIlIlIlIIIllIlIlllllllllIllIlIlIIIlIlIllIllIIIllIIlllllIIllIlIIlIllllIlIllIlllI=7.5;
            RateBase.IIllIlIlIlIIlIIIlIIIIlIlIllllIlIlIIIIlIIlIIlIIlllIllllllIlIIIlIllIllIlllIlIllIllIllIl=(kind&1)!=0;
            RateBase.fast=(kind&4)!=0;
            RateBase.llllllIIIlIlIIIllllIIIIllIIlIlIlIIIlIIlIlIIIlllIlIllIlllIIllIlIIIIIllIlIlIlIlllllllIl=kind%4;
            RateBase.extra=(kind&2)!=0?327.25:0;
            Info.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.stack=kind*21;
            Info.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.power=kind%4;
            Info.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.heat=kind*2;
            Clock.lllIlIIIIIllIIIIlllIlllIIIlllIllllIIIlIIlIlIIlllIIIIIlIllIlIlIlllIlIIlllIIlIlIIlllIlI=switch(kind%5){case 1 -> 16.999;case 2 -> 17;case 3 -> Double.NaN;default -> 20;};
            Regions.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.zone=(kind&8)!=0?Zone.IllIlllIlIIlIlIllIlllIlIlIIIIIIIllllllIIIIIllIIIlIlIllllIlllIllIllllIllllIlllllIllIIl:Zone.OTHER;
            TickMode.lIIlIlIlIllIlIIIlllIllllIllIIlllllIlIlIIlIIlIIlIIlllIlllIIllIIlllIIIIIlIIIIIlIlllllIl.enabled=(kind&3)!=0;
            p.llIIlIIIlIlIlIIIllIlIlllllllllIllIlIlIIIlIlIllIllIIIllIIlllllIIllIlIIlIllllIlIllIlllI=what==Variant.NO_TARGET?null:new Target();
            p.IllIlllIlIIlIlIllIlllIlIlIIIIIIIllllllIIIIIllIIIlIlIllllIlllIllIllllIllllIlllllIllIIl=kind==0?0:69;
            p.IlIlIlIIIIIlIllllllIllIIIIllIlIIlIIIlllllIllIIlIIlIIIllIlIlIIllIlIIllIIllllIlIIllIlIl=kind==0?0:563.375;
            p.IllIIlllIIIlllllIlIIIllllIllIIlIIIIIlIIIIIIlIlllllllIIIlllIIllllIlIlIlIIlIlIIlllIllll=(kind&32)!=0;
            p.llIIllIIllIlIIlIIllllIlIlIIllIlIIIlIIlIIIIlIIIIllIllllIIlIIlllIllIllIlIllIIlllIlIlIlI=what!=Variant.DISABLED;
            if(what==Variant.DONE) p.IIllIlIlIlIIlIIIlIIIIlIlIllllIlIlIIIIlIIlIIlIIlllIllllllIlIIIlIllIllIlllIlIllIllIllIl=FOOT;
            p.near=what!=Variant.FAR;
            p.blocked=what==Variant.BLOCKED;
            p.canAim=what!=Variant.DENIED;
            Eyes.height=sc.height;
            hit=what==Variant.NO_HIT?null:new Hit(what==Variant.MISS?HitKind.MISS:HitKind.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII,
                    what==Variant.OTHER_BLOCK?ORE.north():what==Variant.NO_BLOCK?null:ORE);
            Particle particle=what==Variant.HAPPY?Particle.HAPPY_VILLAGER:
                    what==Variant.OTHER?Particle.OTHER:Particle.CRIT;
            Received received=what==Variant.NO_EVENT?null:new Received(what==Variant.NO_PACKET?null:new Packet(particle));
            String status="ok";
            try {
                switch(sc.mode) {
                    case START, TICK -> invoke(p,progress,p.llIIlIIIlIlIlIIIllIlIlllllllllIllIlIlIIIlIlIllIllIIIllIIlllllIIllIlIIlIllllIlIllIlllI,sc.mode==Mode.START);
                    case PARTICLE -> invoke(p,receive,received);
                    case SEQUENCE -> {
                        invoke(p,progress,p.llIIlIIIlIlIlIIIllIlIlllllllllIllIlIlIIIlIlIllIllIIIllIIlllllIIllIlIIlIllllIlIllIlllI,true);
                        event("start="+p.IllIlllIlIIlIlIllIlllIlIlIIIIIIIllllllIIIIIllIIIlIlIllllIlllIllIllllIllllIlllllIllIIl+"/"+p.IlIlIlIIIIIlIllllllIllIIIIllIlIIlIIIlllllIllIIlIIlIIIllIlIlIIllIlIIllIIllllIlIIllIlIl);
                        invoke(p,progress,p.llIIlIIIlIlIlIIIllIlIlllllllllIllIlIlIIIlIlIllIllIIIllIIlllllIIllIlIIlIllllIlIllIlllI,false);
                        event("first="+p.IllIlllIlIIlIlIllIlllIlIlIIIIIIIllllllIIIIIllIIIlIlIllllIlllIllIllllIllllIlllllIllIIl+"/"+p.IlIlIlIIIIIlIllllllIllIIIIllIlIIlIIIlllllIllIIlIIlIIIllIlIlIIllIlIIllIIllllIlIIllIlIl);
                        invoke(p,receive,received);
                        invoke(p,progress,p.llIIlIIIlIlIlIIIllIlIlllllllllIllIlIlIIIlIlIllIllIIIllIIlllllIIllIlIIlIllllIlIllIlllI,false);
                        event("second="+p.IllIlllIlIIlIlIllIlllIlIlIIIIIIIllllllIIIIIllIIIlIlIllllIlllIllIllllIllllIlllllIllIIl+"/"+p.IlIlIlIIIIIlIllllllIllIIIIllIlIIlIIIlllllIllIIlIIlIIIllIlIlIIllIlIIllIIllllIlIIllIlIl);
                        invoke(p,receive,received);
                    }
                }
            } catch(RuntimeException e) {
                if(e==STOP) status="stop";
                else if(e==CHANGED) status="changed";
                else if(e instanceof NullPointerException) status="null";
                else throw e;
            }
            return new Output(status,p.IllIlllIlIIlIlIllIlllIlIlIIIIIIIllllllIIIIIllIIIlIlIllllIlllIllIllllIllllIlllllIllIIl,p.IlIlIlIIIIIlIllllllIllIIIIllIlIIlIIIlllllIllIIlIIlIIIllIlIlIIllIlIIllIIllllIlIIllIlIl,p.IllIIlllIIIlllllIlIIIllllIllIIlIIIIIlIIIIIIlIlllllllIIIlllIIllllIlIlIlIIlIlIIlllIllll,vec(p.IIllIlIlIlIIlIIIlIIIIlIlIllllIlIlIIIIlIIlIIlIIlllIllllllIlIIIlIllIllIlllIlIllIllIllIl),vec(p.llIllllIIlllIlIIllIIIIIIIIIIlIIlIlIllIIlIIlIlIlIllIllllllllIIllllIlIllIllIIIIllIIIlll),calls,defaults,log.toString());
        }
    }
    private static List<Scene> scenes() {
        var cases=new ArrayList<Scene>();
        for (Mode mode:List.of(Mode.START,Mode.TICK)) {
            for (char m:MATERIALS.toCharArray()) {
                for (double base:new double[]{0,100.5,3000,8000,32768,Double.NaN}) {
                    for (int tuning=0;tuning<36;tuning++) {
                        cases.add(new Scene(mode,Variant.ORDINARY,m,base,tuning,1.4f,0));
                    }
                }
            }
        }
        float[] heights={0,1.0f,Math.nextDown(1.27f),1.27f,Math.nextUp(1.27f),1.4f,
                Math.nextDown(1.54f),1.54f,Math.nextUp(1.54f),1.62f,Float.NaN};
        for (Mode mode:List.of(Mode.PARTICLE,Mode.SEQUENCE))
            for (Variant v:Variant.values())
                for(float height:heights) cases.add(new Scene(mode,v,'k',3000,0,height,0));
        for (Mode mode:Mode.values()) {
            for(int fail=1;fail<=164;fail++) {
                cases.add(new Scene(mode,Variant.ORDINARY,'k',3000,0,1.4f,fail));
                cases.add(new Scene(mode,Variant.SLOW_TOOL,'s',12000,9,1.4f,-fail));
            }
        }
        for (Mode mode:List.of(Mode.START,Mode.TICK))
            for(Variant variant:List.of(Variant.ALTERNATE,Variant.NO_TOOL,Variant.NO_WORLD,
                    Variant.NO_PLAYER,Variant.NO_TARGET,Variant.NO_STATE))
                cases.add(new Scene(mode,variant,'k',3000,0,1.4f,0));
        return cases;
    }
    private static void control(Scene sc,Output out) {
        if(sc.fail!=0) return;
        if(sc.variant==Variant.ORDINARY && !out.result.equals("ok")) throw new AssertionError(sc+"/"+out.result);
        if(sc.mode==Mode.SEQUENCE && (sc.variant==Variant.ORDINARY || sc.variant==Variant.HAPPY)) {
            check(out.log.contains("start=63/6300.0;") && out.log.contains("first=62/6200.0;"),sc);
            check(out.ticks==61 && out.work==(sc.variant==Variant.HAPPY?6070.0:6100.0),sc);
        }
        if(sc.mode==Mode.PARTICLE && sc.variant==Variant.ORDINARY) {
            double amount=Math.max(0.0,Math.min(0.27,0.27-((double)sc.height-1.27)));
            check(out.rays==1 && out.mask==1 && out.aim.equals(vec(PARTICLE.subtract(0,amount,0)))
                    && out.particle.equals(vec(PARTICLE)),sc);
        }
        if(sc.mode==Mode.PARTICLE && sc.variant==Variant.HAPPY)
            check(out.bonus && out.rays==0 && out.aim.equals("-"),sc);
    }

    public record Trace(int cases,int sequences,int launches,int aims,int injected,int invalid,
                        int mismatches,int addedNulls,String sha256) {}
    public static Trace compare(Path reference,Path rebuilt) throws Exception {
        Runner[] a={new Runner(reference,false),new Runner(reference,true)};
        Runner[] b=rebuilt==null?null:new Runner[]{new Runner(rebuilt,false),new Runner(rebuilt,true)};
        var digest=MessageDigest.getInstance("SHA-256");
        int cases=0,sequences=0,launches=0,aims=0,injected=0,invalid=0,mismatches=0,added=0;
        int[] errors=new int[Mode.values().length];
        for (Scene sc:scenes()) {
            int index=sc.variant==Variant.SKIP?1:0;
            var expected=a[index].test(sc);
            control(sc,expected);
            var actual=b==null?expected:b[index].test(sc);
            if (!actual.equals(expected)) {
                if (errors[sc.mode.ordinal()]++==0) System.out.println("different "+sc+" expected="+expected+" actual="+actual);
                if ("null".equals(actual.result) && !"null".equals(expected.result)) added++;
                mismatches++;
            }
            if (sc.mode==Mode.SEQUENCE && sc.fail==0 && sc.height==1.4f && sc.variant==Variant.ORDINARY)
                System.out.println("sequence ticks="+expected.ticks+"/"+actual.ticks+" work="+expected.work
                        +"/"+actual.work+" aim="+expected.aim+"/"+actual.aim+" status="+expected.result+"/"+actual.result);
            if (sc.mode==Mode.SEQUENCE) sequences++;
            if (expected.result.equals("stop") || expected.result.equals("changed")) injected++;
            if (expected.result.equals("null")) invalid++;
            if (!expected.particle.equals("-")) aims++;
            launches+=expected.mask;
            digest.update((sc+"="+expected+"\n").getBytes(StandardCharsets.UTF_8));
            cases++;
        }
        System.out.println("differences "+Arrays.toString(errors));
        return new Trace(cases,sequences,launches,aims,injected,invalid,mismatches,added,
                HexFormat.of().formatHex(digest.digest()));
    }
    public static void main(String[] args) throws Exception {
        Trace t=compare(Path.of(args[0]),Path.of(args[1]));
        System.out.println(t);
        check(t.mismatches==0 && t.injected>0 && t.aims>0 && t.launches>0,t);
        System.out.println("PASS mining progress and precision feedback");
    }
}
