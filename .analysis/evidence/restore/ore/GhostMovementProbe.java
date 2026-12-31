import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.charset.StandardCharsets;
import java.nio.file.Path;
import java.security.MessageDigest;
import java.util.*;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

/** Query the archive's actual avoidance, refresh and nearby-player handlers.
 * All keys and movement requests end at in-memory observers.
 */
public class GhostMovementProbe {
    static final String P="me/octo/client/",U=P+"utils/",PL=U+"player/",MC="net/minecraft/";
    static final String OWNER=P+"llllIIIIlllIlllllIllIIlIIIIIIllllIllIllIlIlIlIIIIlIlIllIllIIIIIllllIlIllllIIlIIllIlIl", EVENT=P+"events/impl/llIlIIIIlIlllIIllllIIllIllIIIlIIIIIIIlIIIllIIllIllllllllllIllIIIllIlIlIlIlIIlIIIllIII";
    static final String LIVING="L"+MC+"world/entity/LivingEntity;";
    static final String CHECK="e(L"+EVENT+";)V",EVADE="g("+LIVING+")Z";
    static final String ERROR="Lkotlin/NoWhenBranchMatchedException;";
    static final long NOW=1876543210000L;
    static final RuntimeException BAD=new IllegalArgumentException("controlled");
    static final RuntimeException FAIL=new kotlin.NoWhenBranchMatchedException();
    static StringBuilder log,keys;
    static int eventCount,stop,rolls,reset,routes;
    static boolean alternate,active,avoid,debug;
    static int counter;
    static String action;
    static float yaw;
    static void witness(String name){
        log.append(name).append(';');
        int n=++eventCount;
        if(n==stop)throw BAD;
        if(n==-stop)throw FAIL;
    }
    static void require(boolean ok,Object label){if(!ok)throw new AssertionError(label);}
    public enum Stage { lllIlIIIIIllIIIIlllIlllIIIlllIllllIIIlIIlIlIIlllIIIIIlIllIlIlIlllIlIIlllIIlIlIIlllIlI,IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI,IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl,OTHER }
    public enum Zone { lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI }
    public static final class Guard {
        public static String d(){witness("guard");return alternate?null:"active";}
    }
    public static final class Toggle {
        final boolean b;
        Toggle(boolean b){this.b=b;}
        public boolean al(){witness("toggle="+b);return b;}
    }
    public static final class Limit {public int M(){witness("radius");return 8;}}
    public static final class Mode {public String y(){witness("mode="+action);return action;}}
    public static final class Settings {
        public static final Settings IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl=new Settings();
        public Toggle a(){witness("avoid");return new Toggle(avoid);}
        public Toggle k(){witness("debug");return new Toggle(debug);}
        public Mode i(){witness("action");return new Mode();}
        public Limit j(){witness("limit");return new Limit();}
    }
    public static class Entity {
        double x,y,z;
        AABB box;
        public double getX(){witness("x");return x;}
        public double getZ(){witness("z");return z;}
        public double getY(){witness("y");return y;}
        public AABB getBoundingBox(){witness("box");return box;}
    }
    public static class Remote extends Entity {
        Remote(double distance){x=distance;}
    }
    public static class Living extends Entity {
        boolean nullEyes;
        public Vec3 getEyePosition(){
            witness("eyes");return nullEyes?null:new Vec3(x,y+1.5,z);
        }
    }
    public static class Player extends Living {}
    public static final class Level {
        Iterable<Entity> entities;
        public Iterable<Entity> entitiesForRendering(){witness("entities");return entities;}
    }
    public static final class Client {
        public Level level=new Level();
        public Player player=new Player();
    }
    public static final class Position {
        public static Vec3 a(Entity entity){witness("position");return new Vec3(entity.x,0,0);}
    }
    public static final class Distance {
        public static final Distance IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl=new Distance();
        public double b(Vec3 pos,boolean flag){require(flag,"distance mode");witness("distance="+pos.x);return pos.x;}
    }
    public static final class Keys {
        public static final Keys IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI=new Keys();
        public void p(){witness("clear");keys.setLength(0);}
        public void a(String key,boolean state){
            witness(key+"="+state);
            if(state)keys.append(key).append('/');
        }
    }
    public static final class View {
        public static final View IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI=new View();
        public Angle c(Vec3 vec){
            witness("look");Objects.requireNonNull(vec);return new Angle();
        }
    }
    public static final class Angle {public float a(){witness("yaw");return yaw;}}
    public static final class Follow {
        public static final Follow IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI=new Follow();
        public void g(){witness("halt");}
    }
    public static final class Watch {
        public boolean a(Number time){
            require(time instanceof Long && time.longValue()==30000L,"interval");
            witness("due="+age);return age>=time.longValue();
        }
        public void f(){witness("reset");reset++;age=0;}
        long age;
    }
    public static final class RandomSource {
        public static final RandomSource Default=new RandomSource();
        public double nextDouble(double low,double high) {
            witness("random="+low+"/"+high);
            require(rolls%2==0?low==2.8 && high==3.0:low==-0.1 && high==0,"bounds");
            return low+(high-low)*(++rolls/12.0);
        }
    }
    public static final class Message {
        public static void g(String text){witness("chat="+text);}
    }
    public static final class Clock {
        public static long currentTimeMillis(){witness("now");return NOW;}
    }
    public static final class Tick {}
    public static final class World {public static boolean m(){witness("valid");return active;}}
    public static final class Counter {public static int c(){witness("counter");return counter;}}
    public static final class Planner {public void v(){witness("clearPlan");}}
    public static final class Walk {public void k(){witness("cancel");}}
    public static final class Executors {public Walk e(){witness("walk");return new Walk();}}
    public static final class Routes {public static final Executors IllIlllIlIIlIlIllIlllIlIlIIIIIIIllllllIIIIIllIIIlIlIllllIlllIllIllllIllllIlllllIllIIl=new Executors();}

    public static final Planner IllllIIIIIllllIllIllIIIllllIlIIlIIIllIllIlIIlIllIIllllIIIlIIllllIllllIIlIlllIllIIlllI=new Planner();
    public double IlIIlIIllIIlllIllllllIlIllIIlllIIlIlIIlllIlIllIIIllIlIIllllIlIIIlIlIlllIllIllIlllllII=0.75,IlIllIIlllIIlIlIIIlllIlIlllIIlIlIIlIlllIIIllllIlIllIIlIlIlIIIIIIIllIlIIlIllIIlllIIllI=35.0;
    public Watch IIIllIlIlIlIlIIIlIIIllllIlIlIIIIIIllIIIlllllIIlIlIIIlIlIlIlIlIlllllIllllllIlIlIIlIIll=new Watch();
    public long IIllIIIIIIlllIIlIIlIIllIlllIlIllIlIllIlIIIlIllIIIlIIllllIIIlllIIIIlIlIlIllIIIllIllIll=30000;
    public double lllllIIIlIIllIIlIllIIIIlIIlIIllIlIlIIlIlIIlIllIIlIIlIIlIIlIlIllIllIIIlllIIlIlllIlIIlI=2.93,IIlllIllIIIIIIlIlIIIllIIlIlIllIIIIIIIIIIIIllIIIlIlllIIllIIllIIIllllIlIIllIlIIlIIIlIll=-0.065;
    public HashMap<Integer,Long> IIlIIIIlllIlIIIlllllllIIIIllIllIIlIIllIlIlllIlIlllIIlllIlIllIllIIIIIIIlllIlIlllllIIII=new HashMap<>();
    public int lIIllllIlIIIIIIIlllIlIIIlIlIlIIlIlIlIIIIlIlIlIIlIIlIIlIllIlIIlIIIIIlIlllIlIllIIIlIlII=41,llIIIllllIIIllIlIlIlIIllIIIlIllIIIllIlIlIIllIIIlIIlIIIIIlIIIIllIlllIlllIIIlIlIlIIIIlI=8,lIIlIllIlIlIIlllIlIlIlIIIIIIIIIllIIIIllIIIIIIlIIIIIIIlIlIIllllIIIlllIIlIlllIllIllIllI=7,IllllIllIlIIIllIlIIlIIllllIllIIllllIIIllIllIIllllIIllIlIlllllIlIlIIIIIllllIIlIlIIllIl=10;
    public boolean IlIllIIlIIlIlIIlIlIllIIIlllIlllllIlIIIIIlIlIlIIllllllIIlIIIlIllIIIIIIIIlIIlllIIIIllIl=true;
    public List<?> IlIIlllIlIlIIllIIIIlIIllIIIIllIlIlllIIlllIlllIIlllIlIIlIIllIlllllIIIIlIIIIIllllllIIIl=List.of(1,2,3);
    private final Client client=new Client();
    private boolean unload;
    private int reads;
    private Stage stage;
    public Client ap(){witness("client");if(unload && ++reads==2) client.level=null;return client;}
    public Stage W(){witness("stage");return stage;}
    public void c(Tick e){witness("baseTick");}
    public void a(Zone z,int delay){
        require(z==Zone.lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI && delay==3000,"travel args");
        witness("travel");routes++;
    }
    static Class<?> lift(Path source)throws Exception {
        var types=new HashMap<String,Class<?>>();
        types.put(OWNER+"$llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll",Guard.class);
        types.put(P+"lIIlllIllIIlIlIllIIIIIIllIlllIllIIIllIlllIllllIllIIIIllIIlllllIIIIIIIIIIllIIllIIIIIII",Settings.class);
        types.put(P+"IllIIlllIlIIllIIIlIIIIIIlIIIIIIlIlIlIIlIIlIllIllllIIlIllllllIIlIllIlIlIIIIIllIllIIlIl",Toggle.class);
        types.put(P+"lllIllllIlIIllIlIIlIIllIIIIIIIIIlIIIIllllIlIllIlllIlIlIlIIIIIIlllIIIIIllIIIIIllIlIIIl",GhostMovementProbe.class);
        types.put(P+"lIIlIlIIlIIIlIlIlIIlllIllIllllIlllIlIIIllIlIlIllIlIIIIlllIlIlIlIIlIlllIIIIIllIllllIII",Mode.class);
        types.put(P+"IllllllIllIIIllIllIIlIIIllIllIlIlIlIllllllllIIlllIllllIllIlIIIIlIIlIIIlIIlIlIIlIIIIlI$IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll",Stage.class);
        types.put(P+"IllllllIllIIIllIllIIlIIIllIllIlIlIlIllllllllIIlllIllllIllIlIIIIlIIlIIIlIIlIlIIlIIIIlI",Routes.class);
        types.put(P+"IllllllIllIIIllIllIIlIIIllIllIlIlIlIllllllllIIlllIllllIllIlIIIIlIIlIIIlIIlIlIIlIIIIlI$llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll",Executors.class);
        types.put(P+"IIIIIIIIlIIIIIlIlllIllllIllllIlIlllIIllIIlllIIIlIIIlllIlIlIlIIlllIIlllIIIIIlIIIlIIllI",Zone.class);
        types.put(P+"IllIllllIlIllIIIlIlIlIllllllllIlIlIIllIIIIIllllIIlllIllIlIlIIIIIlIlllIlllIllIIlllllll",Walk.class);
        types.put(P+"IIIIIllIIlIIlllIIllllllIllIlIlIllllllllIIIIlIlIIIIlIlIlIlIllIlIIIIIIlllIIIIllIlllIlll",Planner.class);
        types.put(P+"IllIIlIllIIIllIlllllIIlIIIllllIlIllllllIIIllIllIIIIIIIIIIllIIIllIllIlIIllIIlIllIIIIIl",Limit.class);
        types.put(U+"lIIllIIIlllIIIlIIIIllllllIIlllIIllllIIIllllllllIIlIIIlllIllllIlllIllIIIIIIllIIIlllIlI",Watch.class);
        types.put(U+"lllIlIllIIlllllllIIlllllIIIlIIIllIllIIIIIIlIllIlllIlllllIIIllIIIIIIlIllIIIIIlllIIIIIl",Counter.class);
        types.put(U+"IlIIIllIllIIIIIIIIllIIIIIlIlIIIlIllIlllIlIlIlIIIllIlIIIlIIlIlIllIllIIlllIlllIllllIlIl",Distance.class);
        types.put(PL+"llIIlllIIllIlllllllIllIlIIIIllllllIlIlIIllllllIllllIIIIlIIIlllllIlllIlIIlIlIllIIIlIIl",Keys.class);
        types.put(PL+"lIlIIIlIlIllllllIllllIIIIllIlllIIllIlllIlIIllIlllllllIllIIIIlIIIIIIIIllllIIIlllIlIlII",View.class);
        types.put(PL+"lllllIllIlIIllIIlIllllIlIIlIlllllIlIllllIIIlIllIlllllllllIllIIlllIIIIIlIllIIllllIlllI",Angle.class);
        types.put(PL+"IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI",Message.class);
        types.put(PL+"IllIIlIIIIlIIIlIlIlllllIIIIlllllIlIllIllIIllIIlllIllllIIIlIIIllIIlIIIIllIlIlIIIlllIll",World.class);
        types.put(PL+"lllIlIIIIllIIIlIllIllIlIIlIllIIlIlllIIlllIlIllIllIllIIIlllIIlIIIlIIIlIllIlllIIllIIIlI",Follow.class);
        types.put(PL+"IIlllIlIIIlllllllIIlllllIIIlIIllIIlllIlllllIIlIllllIIlllIIllllIIlIlIllllIllIlllllIlll",Position.class);
        types.put(EVENT,Tick.class);
        types.put(MC+"client/Minecraft",Client.class);
        types.put(MC+"client/multiplayer/ClientLevel",Level.class);
        types.put(MC+"client/player/LocalPlayer",Player.class);
        types.put(MC+"client/player/RemotePlayer",Remote.class);
        types.put(MC+"world/entity/Entity",Entity.class);
        types.put(MC+"world/entity/LivingEntity",Living.class);
        types.put("kotlin/random/Random",RandomSource.class);
        types.put("kotlin/random/Random$Default",RandomSource.class);
        types.put("java/lang/System",Clock.class);
        return MethodFixture.extract(source,OWNER,GhostMovementProbe.class,types,
                MethodFixture.withClosures(source,OWNER,CHECK,EVADE,"bq()D","bn()V","a("+LIVING+")Z",
                        "by()V","bA()Z","a(L"+P+"IIIIIIIIlIIIIIlIlllIllllIllllIlIlllIIllIIlllIIIlIIIlllIlIlIlIIlllIIlllIIIIIlIIIlIIllI;I)V","bv()V","a("+ERROR+")"+ERROR,
                        "a(JLjava/util/Map$Entry;)Z","a(Lkotlin/jvm/functions/Function1;Ljava/lang/Object;)Z"));
    }

    record Near(double dx,double dz,double dy,double width,float yaw,int flags,int fail) {}
    record Nearby(int stage,String action,double distance,int count,int flags,int fail) {}
    record Refresh(long age,boolean debug,boolean alt,int fail) {}
    record Output(String value,String keys,int travels,int draws,int resets,String state,String events) {}
    private static final class Runner {
        final Class<?> type;
        final Method evade,update,refresh;
        Runner(Path source)throws Exception {
            type=lift(source);
            evade=type.getDeclaredMethod("g",Living.class);
            update=type.getDeclaredMethod("e",Tick.class);
            refresh=type.getDeclaredMethod("bq");
            evade.setAccessible(true);refresh.setAccessible(true);
        }
        GhostMovementProbe fixture(int failure)throws Exception {
            log=new StringBuilder();
            keys=new StringBuilder("forward/");
            stop=failure;eventCount=rolls=reset=routes=0;
            alternate=debug=false;active=avoid=true;
            var h=(GhostMovementProbe)type.getConstructor().newInstance();
            h.IIlIIIIlllIlIIIlllllllIIIIllIllIIlIIllIlIlllIlIlllIIlllIlIllIllIIIIIIIlllIlIlllllIIII.put(1,NOW-1);h.IIlIIIIlllIlIIIlllllllIIIIllIllIIlIIllIlIlllIlIlllIIlllIlIllIllIIIIIIIlllIlIlllllIIII.put(2,NOW);h.IIlIIIIlllIlIIIlllllllIIIIllIllIIlIIllIlIlllIlIlllIIlllIlIllIllIIIIIIIlllIlIlllllIIII.put(3,NOW+1);
            return h;
        }
        static Output result(GhostMovementProbe h,String value) {
            String state=h.lIIllllIlIIIIIIIlllIlIIIlIlIlIIlIlIlIIIIlIlIlIIlIIlIIlIllIlIIlIIIIIlIlllIlIllIIIlIlII+"/"+h.llIIIllllIIIllIlIlIlIIllIIIlIllIIIllIlIlIIllIIIlIIlIIIIIlIIIIllIlllIlllIIIlIlIlIIIIlI+"/"+h.lIIlIllIlIlIIlllIlIlIlIIIIIIIIIllIIIIllIIIIIIlIIIIIIIlIlIIllllIIIlllIIlIlllIllIllIllI+"/"+h.IllllIllIlIIIllIlIIlIIllllIllIIllllIIIllIllIIllllIIllIlIlllllIlIlIIIIIllllIIlIlIIllIl+"/"+h.IlIllIIlIIlIlIIlIlIllIIIlllIlllllIlIIIIIlIlIlIIllllllIIlIIIlIllIIIIIIIIlIIlllIIIIllIl+"/"+h.IlIIlllIlIlIIllIIIIlIIllIIIIllIlIlllIIlllIlllIIlllIlIIlIIllIlllllIIIIlIIIIIllllllIIIl.size()+"/"
                    +new TreeSet<>(h.IIlIIIIlllIlIIIlllllllIIIIllIllIIlIIllIlIlllIlIlllIIlllIlIllIllIIIIIIIlllIlIlllllIIII.keySet())+"/"+h.IIIllIlIlIlIlIIIlIIIllllIlIlIIIIIIllIIIlllllIIlIlIIIlIlIlIlIlIlllllIllllllIlIlIIlIIll.age+"/"+h.lllllIIIlIIllIIlIllIIIIlIIlIIllIlIlIIlIlIIlIllIIlIIlIIlIIlIlIllIllIIIlllIIlIlllIlIIlI+"/"+h.IIlllIllIIIIIIlIlIIIllIIlIlIllIIIIIIIIIIIIllIIIlIlllIIllIIllIIIllllIlIIllIlIIlIIIlIll;
            return new Output(value,keys.toString(),routes,rolls,reset,state,log.toString());
        }
        static String failure(InvocationTargetException wrapper)throws Exception {
            Throwable t=wrapper.getCause();
            if(t==FAIL || t==BAD) return "injected";
            if(t instanceof NullPointerException) return "null";
            throw wrapper;
        }
        Output near(Near n)throws Exception {
            var h=fixture(n.fail);
            alternate=(n.flags&1)!=0;
            avoid=(n.flags&2)==0;
            Living target=new Living();
            target.x=n.dx;target.y=n.dy;target.z=n.dz;
            target.nullEyes=(n.flags&4)!=0;
            target.box=box(n.dx,n.dy,n.dz,n.width);
            h.client.player.box=box(0,0,0,.30);
            if((n.flags&8)!=0)h.client.player=null;
            if((n.flags&16)!=0)target=null;
            if((n.flags&32)!=0)h.IlIllIIlllIIlIlIIIlllIlIlllIIlIlIIlIlllIIIllllIlIllIIlIlIlIIIIIIIllIlIIlIllIIlllIIllI=52;
            yaw=n.yaw;
            String answer;
            try {answer=String.valueOf(evade.invoke(h,target));}
            catch(InvocationTargetException e){answer=failure(e);}
            return result(h,answer);
        }
        Output nearby(Nearby n)throws Exception {
            var h=fixture(n.fail);
            h.stage=Stage.values()[n.stage];
            action=n.action;counter=n.count;
            alternate=(n.flags&1)!=0;active=(n.flags&2)==0;debug=(n.flags&4)!=0;
            var all=new ArrayList<Entity>() {
                public boolean isEmpty(){witness("empty");return super.isEmpty();}
                public Iterator<Entity> iterator(){witness("iterate");return super.iterator();}
            };
            h.unload=(n.flags&256)!=0;
            h.client.level.entities=(n.flags&512)==0?all:all::iterator;
            if((n.flags&8)==0) {
                all.add(new Entity());
                all.add(new Remote(n.distance));
            }
            if((n.flags&16)!=0)all.add(new Remote(6));
            if((n.flags&32)!=0)h.client.level.entities=null;
            if((n.flags&64)!=0)h.client.level=null;
            String answer="ok";
            try {update.invoke(h,(n.flags&128)!=0?null:new Tick());}
            catch(InvocationTargetException e){answer=failure(e);}
            return result(h,answer);
        }
        Output refresh(Refresh n)throws Exception {
            var h=fixture(n.fail);
            debug=n.debug;alternate=n.alt;h.IIIllIlIlIlIlIIIlIIIllllIlIlIIIIIIllIIIlllllIIlIlIIIlIlIlIlIlIlllllIllllllIlIlIIlIIll.age=n.age;
            String answer="";
            try {
                for(int i=0;i<3;i++) {
                    answer+=refresh.invoke(h)+"/";
                    h.IIIllIlIlIlIlIIIlIIIllllIlIlIIIIIIllIIIlllllIIlIlIIIlIlIlIlIlIlllllIllllllIlIlIIlIIll.age+=1;
                }
            } catch(InvocationTargetException e){answer+=failure(e);}
            return result(h,answer);
        }
        Output run(Object scene)throws Exception {
            if(scene instanceof Near t)return near(t);
            if(scene instanceof Nearby t)return nearby(t);
            return refresh((Refresh)scene);
        }
    }
    static AABB box(double x,double y,double z,double r){
        return new AABB(x-r,y,z-r,x+r,y+1.8,z+r);
    }

    static final Near DISTANCE=new Near(.75,0,0,.20,-35,0,0);
    static final Near OVERLAP=new Near(.93,0,0,.60,121,0,0);
    static final Nearby IGNORE=new Nearby(0,"Ignore",4,0,0,0);
    static final Nearby WARP=new Nearby(0,"Warp out",4,0,0,0);
    static final Nearby EARLY=new Nearby(0,"Warp out",4,1,0,0);
    static final Refresh LIMIT=new Refresh(30000,false,false,0);

    static List<Object> scenes() {
        var rows=new ArrayList<Object>(List.of(DISTANCE,OVERLAP,IGNORE,WARP,EARLY,LIMIT));
        for(double x:new double[]{0,.55,.68,Math.nextDown(.75),.75,Math.nextUp(.75),.9,.98,1.2,-.69,Double.NaN})
            for(double z:new double[]{0,.33})
                for(double y:new double[]{Math.nextDown(-.75),-.75,0,1.25,Math.nextUp(1.25),Double.NaN})
                    for(double width:new double[]{.20,.30,.60})
                        for(float angle:new float[]{-179,-121,-120,-35,-34,0,34,35,120,121,179,Float.NaN})
                            rows.add(new Near(x,z,y,width,angle,0,0));
        for(int flag:new int[]{1,2,4,8,16,32})
            for(float angle:new float[]{-52,-37,0,42,52})
                rows.add(new Near(.2,0,.1,.23,angle,flag,0));
        for(int stage=0;stage<4;stage++)
            for(String mode:new String[]{"Ignore","Warp out","Other",null})
                for(int count:new int[]{-20,0,1,19,20})
                    for(double distance:new double[]{6,8,Math.nextUp(8.0),Double.NaN})
                        for(int flags:new int[]{0,1,2,3,4,8,16,32,64,128,256,512,520})
                            rows.add(new Nearby(stage,mode,distance,count,flags,0));
        for(long time:new long[]{-1,0,29997,29998,29999,30000,30001,60123})
            for(int flags=0;flags<4;flags++)
                rows.add(new Refresh(time,(flags&1)!=0,(flags&2)!=0,0));
        for(int index=1;index<=34;index++)
            for(int fail:new int[]{index,-index}) {
                rows.add(new Nearby(1,"Warp out",5,0,4,fail));
                rows.add(new Near(.25,.1,.5,.30,-97,0,fail));
                rows.add(new Refresh(30000,true,false,fail));
            }
        return rows;
    }
    public record Trace(int cases,int evaded,int travels,int refreshed,int injected,int nulls,
                        int nearDiff,int tickDiff,int timeDiff,int differences,String sha256) {}

    static void anchor(Object scene,Output expected) {
        if(scene==DISTANCE)require(expected.value.equals("true") && expected.keys.equals("backward/right/"),expected);
        if(scene==OVERLAP)require(expected.value.equals("true") && expected.keys.equals("forward/left/"),expected);
        if(scene==IGNORE)require(expected.travels==0 && !expected.events.contains("stage;")
                && expected.state.startsWith("41/8/7/10/true/3/[3]/"),expected);
        if(scene==EARLY)require(expected.travels==0 && expected.events.endsWith("baseTick;counter;"),expected);
        if(scene==WARP)require(expected.travels==1 && expected.events.endsWith("travel;walk;cancel;clearPlan;")
                && expected.state.startsWith("42/-1/-1/-1/false/0/[3]/"),expected);
        if(scene==LIMIT)require(expected.draws==2 && expected.resets==1
                && expected.events.contains("reset;debug;toggle=false;"),expected);
    }
    public static Trace compare(Path reference,Path rebuilt)throws Exception {
        Locale before=Locale.getDefault(Locale.Category.FORMAT);
        try {
            Locale.setDefault(Locale.Category.FORMAT,Locale.ROOT);
            Runner oracle=new Runner(reference);
            Runner subject=rebuilt==null?null:new Runner(rebuilt);
            var hash=MessageDigest.getInstance("SHA-256");
            int evaded=0,travelled=0,refreshed=0,injected=0,invalid=0,near=0,tick=0,time=0;
            var rows=scenes();
            for(Object scene:rows) {
                Output expected=oracle.run(scene);
                anchor(scene,expected);
                if(expected.value.equals("true"))evaded++;
                travelled+=expected.travels;
                refreshed+=expected.resets;
                if(expected.value.endsWith("injected"))injected++;
                if(expected.value.endsWith("null"))invalid++;
                hash.update((scene+" -> "+expected+"\n").getBytes(StandardCharsets.UTF_8));
                if(subject!=null) {
                    Output actual=subject.run(scene);
                    if(!expected.equals(actual)){
                        int count=scene instanceof Near ? ++near : scene instanceof Nearby ? ++tick : ++time;
                        if(count<=2 || scene==LIMIT || scene==EARLY || scene==WARP)
                            System.out.println(scene+"\nexpected "+expected+"\nactual "+actual);
                    }
                }
            }
            return new Trace(rows.size(),evaded,travelled,refreshed,injected,invalid,
                    near,tick,time,near+tick+time,HexFormat.of().formatHex(hash.digest()));
        } finally {
            Locale.setDefault(Locale.Category.FORMAT,before);
        }
    }
    public static void main(String[] args)throws Exception {
        var result=compare(Path.of(args[0]),Path.of(args[1]));
        System.out.println(result);
        require(result.differences==0 && result.evaded>0 && result.travels>0
                && result.refreshed>0 && result.injected>0 && result.nulls>0,result);
        System.out.println("PASS Ghost movement and follow cancellation "+result.sha256);
    }
}
