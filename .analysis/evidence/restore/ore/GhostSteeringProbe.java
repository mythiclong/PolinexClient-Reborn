import java.lang.reflect.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.Path;
import java.security.MessageDigest;
import java.util.*;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

/** Compare Ghost's pursuit dispatcher, steering, view math and held keys on a shared sequence.
 * The clocks, player and target are isolated. All key writes stay in this fixture.
 */
public class GhostSteeringProbe {
    static final String P="me/octo/client/",U=P+"utils/",PL=U+"player/",MC="net/minecraft/";
    static final String OWNER=P+"llllIIIIlllIlllllIllIIlIIIIIIllllIllIllIlIlIlIIIIlIlIllIllIIIIIllllIlIllllIIlIIllIlIl", V="L"+MC+"world/phys/Vec3;", ROT="L"+PL+"lllllIllIlIIllIIlIllllIlIIlIlllllIlIllllIIIlIllIlllllllllIllIIlllIIIIIlIllIIllllIlllI;";
    static final String L="L"+MC+"world/entity/LivingEntity;", ERROR="Lkotlin/NoWhenBranchMatchedException;";
    static final String STEP="("+L+"D)V", PICK="a("+V+V+"ZZZ)[Z";
    static final String MASK="a(L"+OWNER+";"+L+"DILjava/lang/Object;)Z";
    static final int[] PATTERNS={1,2,4,8,5,9,6,10};
    static final List<String> NAMES=List.of("forward","backward","left","right","sprint","jump","sneak");
    static final RuntimeException CONTROL=new IllegalStateException("controlled");
    static final RuntimeException KOTLIN=new kotlin.NoWhenBranchMatchedException();

    static Client client;
    static StringBuilder trace;
    static int keyState,calls,fail,clipReads;
    static boolean alternate,jump,avoid,visible;
    static void observe(String action) {
        trace.append(action).append(';');
        int point=++calls;
        if(point==fail)throw CONTROL;
        if(point==-fail)throw KOTLIN;
    }
    static void require(boolean condition,Object description) {
        if(!condition)throw new AssertionError(description);
    }
    public static final class Guard {
        public static String d(){observe("guard");return alternate?null:"ready";}
    }
    public static final class Angle {
        final float yaw,pitch;
        public Angle(float yaw,float pitch){this.yaw=yaw;this.pitch=pitch;}
        public static String h(){return "angle";}
        public float a(){return yaw;}
        public float b(){return pitch;}
    }
    public static abstract class View {
        public static View IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI;
        public abstract float c(float degrees);
        public abstract Angle c(Vec3 target);
        public Client a(){observe("viewClient");return client;}
    }
    public static final class Eyes {
        public static Vec3 u(){observe("origin");return client.player.eyes;}
    }
    public static class Entity {
        int id=13;
        Vec3 pos=Vec3.ZERO;
        public int getId(){observe("id="+id);return id;}
        public double getX(){observe("x");return pos.x;}
        public double getY(){observe("y");return pos.y;}
        public double getZ(){observe("z");return pos.z;}
    }
    public static class Living extends Entity {
        Vec3 velocity=Vec3.ZERO,eyes;
        AABB box;
        public Vec3 getEyePosition(){observe("eyes");return eyes;}
        public AABB getBoundingBox(){observe("box");return box;}
        public Vec3 getDeltaMovement(){observe("targetMotion");return velocity;}
    }
    public static final class Player extends Living {
        float yaw,turn;
        Vec3 look;
        int moves,reads,eyeReads;
        boolean motionShift,loseEyes;
        public boolean hasLineOfSight(Entity target){observe("visible");return visible;}
        public float getYRot(){observe("yaw");return yaw+turn*(reads++);}
        public float getXRot(){observe("pitch");return 0;}
        public Vec3 getLookAngle(){observe("look");clipReads++;return look;}
        public Vec3 getEyePosition(){observe("playerEyes");return loseEyes && ++eyeReads==2?null:eyes;}
        public Vec3 getDeltaMovement(){
            observe("motion");
            return motionShift && ++moves==2?new Vec3(.75,0,.11):velocity;
        }
    }
    public static final class Client {
        public Player player=new Player();
        public Entity crosshairPickEntity;
    }
    public static final class Position {
        public static Vec3 a(Entity entity){observe("position");return entity.pos;}
    }
    public static final class Keys {
        public static final Keys IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI=new Keys();
        public void p(){observe("clear");keyState=0;}
        public boolean j(){observe("jump?");return jump;}
        public void a(String name,boolean on){
            observe(name+"="+on);
            int i=NAMES.indexOf(name);
            require(i>=0,name);
            if(on)keyState|=1<<i;else keyState&=~(1<<i);
        }
    }
    public static final class Toggle {public boolean al(){observe("enabled");return avoid;}}
    public static final class Settings {
        public static final Settings IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl=new Settings();
        public Toggle a(){observe("avoid");return new Toggle();}
        public Toggle k(){throw new AssertionError("unexpected debug");}
    }
    public static final class Clock {
        public boolean a(Number time){
            require(time instanceof Long && time.longValue()==30000,"duration");
            observe("clock");return false;
        }
        public void f(){throw new AssertionError("unexpected reset");}
    }
    public static final class Chat {public static void g(String text){throw new AssertionError(text);}}
    public Clock IIIllIlIlIlIlIIIlIIIllllIlIlIIIIIIllIIIlllllIIlIlIIIlIlIlIlIlIlllllIllllllIlIlIIlIIll=new Clock();
    public long IIllIIIIIIlllIIlIIlIIllIlllIlIllIlIllIlIIIlIllIIIlIIllllIIIlllIIIIlIlIlIllIIIllIllIll=30000;
    public double lllllIIIlIIllIIlIllIIIIlIIlIIllIlIlIIlIlIIlIllIIlIIlIIlIIlIlIllIllIIIlllIIlIlllIlIIlI=2.9,IIlllIllIIIIIIlIlIIIllIIlIlIllIIIIIIIIIIIIllIIIlIlllIIllIIllIIIllllIlIIllIlIIlIIIlIll=-.05,IIIllIIlIIlllllIlIlIIIIllIIIIlIlIlllIlIlIlIlIIlIIIlIIllIllIIIIIllllllIlIlIIIIIIIlllll=3.75,lIlIlIIllIIIllIIlllllIlIIlIllIlIIlIllIIIlIIlllIlIllllllllllIIIIlIIIlIllIIlIlIlIlIlIIl=8,lIIIIIIIllIllIlIIIlllIlIIlIIllIllllIlIlIIlIIllIIllIIIlIIlllIlIIIIIlllllIllllllIIlIllI=1.5,IllIIlIllIIIlIllIlIIlIIIIlllIIIIIIlIllIllIllIIlIIIIIlIIIlIIlllIlllIIlllIIIlIIlIlIlIII=60,lIIIlIlIlIIlIIlIllIlIIlllIIIlIIlIlIIIlIlIIlIllIlllllIllIIIIlIlIlIIllIllIlIllIlIIIIIll=25,IIIIlIIIlIllllIlIIlIlIlllllIIlIllIIIlIlllIIllIIlIIIIlIIlIIIIIIlllIIlIlIllIIlIIIllllIl=12,lllIIllIIlIIIlllIIlllIIIlIlIllIIIlIIIllIlllIIlIIIlIlIlIIlllIIlllIlIlllIlIIlllIlIIIIIl=15;
    public double llIIIlIIlllllllllllIIllllIllIIIIlIlIIIlIlllIlIllIIlIlIllIlIIllllIllIIlllIlllllllIlIlI=18,IllllIlIIIIIIIlIllIlIIIlIllIIlllIIllIIllIIIIIllIIIlIllIlIlIIIlIIIIIlIIIlllIllllllIIII=5,IllIllIIllIlllIIIllllIllIIIlIIIIllllIIllIlIIIIIIIIlIIllllllIIIllIIIIlIlIlIIlIlIlIlIll=.3,IllIIlIlIlIlIIllIIllIIIIIIIIIlllIIlllIlIllIIlIlllIIIIIlIllllIIlIlIllllIllllllIIIIIllI=.5,IIIIIlIIIIllllIlIIIllIIIlIIllIIllIllIIlIIlIllIllIIIIlllIIIlIllIlIllIlllIllIlIllIlllll=30,llIllllIIlllIlIIllIIIIIIIIIIlIIlIlIllIIlIIlIlIlIllIllllllllIIllllIlIllIllIIIIllIIIlll=1,lIIIIIllllIlIllIllIIIlIlIlIlllIIlIIIIIIIIlIlIllIlIIlIIIIlIIIIlIIIIIIIllIlIIIIIlllIIIl=70,lIllllIIIlIllIIIllllIIIlIIIlllIIlllIIllllIIlllIlllIIlIIIllIlllIllIlllIlIIIIIlIIIIIIll=3.35,llIIIIlIlIllIllIllIIIlIllIIlIIlIIllIlIlIIIllIllIlIIllIllIIlIIIIllIIIIllIIIIIIIIlIllII=2.35,IlIIlIlIIllIllllllIlIIlIIIIIllIIIIIIlIIIIllIIIIlIIlIIIIIlIlllIlIlIlIllIIIIlIIIllIIIIl=12;
    public double lIIIlIIllllIIIlIlIIllIlIIIllllIllllIlllIIIlIIIIIlIllllllllIIlIIIIllIIIIlIIIIllllllIlI=-1,IIIIIlIllIIIlIllIIIIIIlIlIlllIllIlIlIllIlIlIIlIlIIlIlIIllIIIlIlIlIIIlllIIIIllIlIIlIll;
    public int llllIllIllllIIIlIIIlIIIIIIlIIIIIIlllIIllIllIIlIlIIllIlIIlIIlIlllllIllIIlIIllIlIllllII=-1,IlIIlIlIllIlIlIIlIIIlllIlIIIlIlIllllIllIIlIIIlIIlllIIIIlllIIlllIllIIlIIlIlIIllIlIllII,IIIlIIIlIllIIIllIllIIlIlIlIIllIIllIIIlIIIlIIlllIIIlllIIIIIIIlIlIlIlIIlIlIIlllIIIllIll=-1;
    public boolean IlllIllllllIIIlIlIlllIlIIlIIIIlIlIIIllllIlllIlIlllIlllIllIIIIlIIllIIIIlIllIIlllllllII,IlIllllIlIIIIlIIIIIIllIlIllIlIlIIllIlIIlllIIllllllIIIIlIlIlIIlIIlIlIlIlIlIIIIIlllIIlI;
    public boolean[] lIllIIIllllllIIIIllIIlIllIlllllIIIIlIIlIIIlllIIIIlIIllIlIllllIlIIIlIIlllllllllllIIllI;
    public List<boolean[]> IllllllIlIIlIIIlIIlIllIllllIIlIlllllIlIIIllIIIIIIllIllIIllllllllIllIllIIlIIIIIIIlIlIl=Arrays.stream(PATTERNS).mapToObj(GhostSteeringProbe::pattern).toList();
    public Client ap(){observe("client");return client;}

    static boolean[] pattern(int mask) {
        return new boolean[]{(mask&1)!=0,(mask&2)!=0,(mask&4)!=0,(mask&8)!=0};
    }
    static int mask(boolean[] value) {
        if(value==null)return -1;
        int bits=0;
        for(int i=0;i<value.length;i++)if(value[i])bits|=1<<i;
        return bits;
    }
    static View angles(Path source)throws Exception {
        var names=Map.<String,Class<?>>of(PL+"lllllIllIlIIllIIlIllllIlIIlIlllllIlIllllIIIlIllIlllllllllIllIIlllIIIIIlIllIIllllIlllI",Angle.class,PL+"IllIIlIIIIlIIIlIlIlllllIIIIlllllIlIllIllIIllIIlllIllllIIIlIIIllIIlIIIIllIlIlIIIlllIll",Eyes.class,
                MC+"client/Minecraft",Client.class,MC+"client/player/LocalPlayer",Player.class);
        Class<?> type=MethodFixture.extract(source,PL+"lIlIIIlIlIllllllIllllIIIIllIlllIIllIlllIlIIllIlllllllIllIIIIlIIIIIIIIllllIIIlllIlIlII",View.class,names,
                "c(F)F","c("+V+")"+ROT,"a("+ROT+")"+ROT,"a("+ROT+ROT+")"+ROT,"a("+V+V+")"+ROT,"a(D)F");
        return (View)type.getConstructor().newInstance();
    }
    static Class<?> lift(Path source)throws Exception {
        var names=new HashMap<String,Class<?>>();
        names.put(OWNER+"$llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll",Guard.class);
        names.put(PL+"llIIlllIIllIlllllllIllIlIIIIllllllIlIlIIllllllIllllIIIIlIIIlllllIlllIlIIlIlIllIIIlIIl",Keys.class);
        names.put(PL+"lIlIIIlIlIllllllIllllIIIIllIlllIIllIlllIlIIllIlllllllIllIIIIlIIIIIIIIllllIIIlllIlIlII",View.class);
        names.put(PL+"lllllIllIlIIllIIlIllllIlIIlIlllllIlIllllIIIlIllIlllllllllIllIIlllIIIIIlIllIIllllIlllI",Angle.class);
        names.put(PL+"IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI",Chat.class);
        names.put(PL+"IIlllIlIIIlllllllIIlllllIIIlIIllIIlllIlllllIIlIllllIIlllIIllllIIlIlIllllIllIlllllIlll",Position.class);
        names.put(P+"lIIlllIllIIlIlIllIIIIIIllIlllIllIIIllIlllIllllIllIIIIllIIlllllIIIIIIIIIIllIIllIIIIIII",Settings.class);
        names.put(P+"IllIIlllIlIIllIIIlIIIIIIlIIIIIIlIlIlIIlIIlIllIllllIIlIllllllIIlIllIlIlIIIIIllIllIIlIl",Toggle.class);
        names.put(U+"lIIllIIIlllIIIlIIIIllllllIIlllIIllllIIIllllllllIIlIIIlllIllllIlllIllIIIIIIllIIIlllIlI",Clock.class);
        names.put(MC+"client/Minecraft",Client.class);
        names.put(MC+"client/player/LocalPlayer",Player.class);
        names.put(MC+"world/entity/LivingEntity",Living.class);
        names.put(MC+"world/entity/Entity",Entity.class);
        return MethodFixture.extract(source,OWNER,GhostSteeringProbe.class,names,
                "f"+STEP,"g"+STEP,"h"+STEP,PICK,"a(DDDDD)D",MASK,"j("+L+"D)Z",
                "a("+L+")Z","h("+L+")Z","c("+L+"Z)"+V,"bq()D","a("+ERROR+")"+ERROR);
    }

    record Pick(double x,double z,float yaw,int allowed,int prior,int flags) {}
    record Travel(double x,double y,double z,float yaw,double distance,double motion,int flags,int fail) {}
    record Ray(double x,double z,int bits,int flags) {}
    record Crossing(double dx,double dz,double vx,double vz,double reach,boolean alt) {}
    record Seen(String answer,int keys,int rays,int selected,int cached,String history,String events) {}
    static final class Runner {
        final Class<?> type;
        final View view;
        final Method choose,dispatch,height,hit,exit;
        Runner(Path source)throws Exception{
            type=lift(source);view=angles(source);
            choose=method("a",Vec3.class,Vec3.class,boolean.class,boolean.class,boolean.class);
            dispatch=method("f",Living.class,double.class);
            height=method("h",Living.class,double.class);
            hit=method("a",type,Living.class,double.class,int.class,Object.class);
            exit=method("a",double.class,double.class,double.class,double.class,double.class);
        }
        Method method(String name,Class<?>... args)throws Exception{
            var result=type.getDeclaredMethod(name,args);
            result.setAccessible(true);
            return result;
        }
        static String snapshot(GhostSteeringProbe h) {
            return keyState+"/"+h.llllIllIllllIIIlIIIlIIIIIIlIIIIIIlllIIllIllIIlIlIIllIlIIlIIlIlllllIllIIlIIllIlIllllII+"/"+Double.toHexString(h.lIIIlIIllllIIIlIlIIllIlIIIllllIllllIlllIIIlIIIIIlIllllllllIIlIIIIllIIIIlIIIIllllllIlI)+"/"+Double.toHexString(h.IIIIIlIllIIIlIllIIIIIIlIlIlllIllIlIlIllIlIlIIlIlIIlIlIIllIIIlIlIlIIIlllIIIIllIlIIlIll)+"/"
                    +h.IlllIllllllIIIlIlIlllIlIIlIIIIlIlIIIllllIlllIlIlllIlllIllIIIIlIIllIIIIlIllIIlllllllII+"/"+h.IlIIlIlIllIlIlIIlIIIlllIlIIIlIlIllllIllIIlIIIlIIlllIIIIlllIIlllIllIIlIIlIlIIllIlIllII+"/"+mask(h.lIllIIIllllllIIIIllIIlIllIlllllIIIIlIIlIIIlllIIIIlIIllIlIllllIlIIIlIIlllllllllllIIllI)+"/"+h.IllllllIlIIlIIIlIIlIllIllllIIlIlllllIlIIIllIIIIIIllIllIIllllllllIllIllIIlIIIIIIIlIlIl.indexOf(h.lIllIIIllllllIIIIllIIlIllIlllllIIIIlIIlIIIlllIIIIlIIllIlIllllIlIIIlIIlllllllllllIIllI);
        }
        static String failure(Throwable t)throws Exception{
            if(t==CONTROL || t==KOTLIN)return "injected";
            if(t instanceof NullPointerException)return "null";
            if(t instanceof ClassCastException && alternate)return "cast";
            if(t instanceof Exception e)throw e;
            throw (Error)t;
        }
        Seen run(Object scene)throws Exception{
            View.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI=view;
            trace=new StringBuilder();client=new Client();
            keyState=16|4;calls=fail=clipReads=0;
            alternate=avoid=jump=false;visible=true;
            var h=(GhostSteeringProbe)type.getConstructor().newInstance();
            Player p=client.player;
            p.pos=new Vec3(0,78.25,0);
            p.eyes=p.pos.add(0,1.62,0);
            p.look=new Vec3(0,0,1);
            var t=new Living();
            String answer="ok",frames="";
            int selection=-1;
            try {
                if(scene instanceof Pick row){
                    p.yaw=row.yaw;
                    alternate=(row.flags&1)!=0;
                    if((row.flags&2)!=0)client.player=null;
                    if((row.flags&4)!=0)p.turn=4.5f;
                    if(row.prior!=0)h.lIllIIIllllllIIIIllIIlIllIlllllIIIIlIIlIIIlllIIIIlIIllIlIllllIlIIIlIIlllllllllllIIllI=pattern(row.prior);
                    if((row.flags&8)!=0){h.IllIIlIllIIIlIllIlIIlIIIIlllIIIIIIlIllIllIllIIlIIIIIlIIIlIIlllIlllIIlllIIIlIIlIlIlIII=-15;h.lIIIlIlIlIIlIIlIllIlIIlllIIIlIIlIlIIIlIlIIlIllIlllllIllIIIIlIlIlIIllIllIlIllIlIIIIIll=5;h.IIIIlIIIlIllllIlIIlIlIlllllIIlIllIIIlIlllIIllIIlIIIIlIIlIIIIIIlllIIlIlIllIIlIIIllllIl=-2;h.lllIIllIIlIIIlllIIlllIIIlIlIllIIIlIIIllIlllIIlIIIlIlIlIIlllIIlllIlIlllIlIIlllIlIIIIIl=6;}
                    boolean[] result=(boolean[])choose.invoke(h,p.pos,new Vec3(row.x,411,row.z),
                            (row.allowed&1)!=0,(row.allowed&2)!=0,(row.allowed&4)!=0);
                    answer="pick="+mask(result);
                    selection=h.IllllllIlIIlIIIlIIlIllIllllIIlIlllllIlIIIllIIIIIIllIllIIllllllllIllIllIIlIIIIIIIlIlIl.indexOf(result);
                }else if(scene instanceof Crossing c){
                    alternate=c.alt;
                    double v=(double)exit.invoke(h,c.dx,c.dz,c.vx,c.vz,c.reach);
                    answer=Double.toHexString(v);
                }else if(scene instanceof Ray r){
                    alternate=(r.flags&1)!=0;
                    t.box=new AABB(r.x-.3,78,r.z-.3,r.x+.3,80,r.z+.3);
                    if((r.flags&2)!=0)client.crosshairPickEntity=t;
                    if((r.flags&4)!=0)client.player=null;
                    if((r.flags&8)!=0)p.loseEyes=true;
                    answer="clip="+hit.invoke(null,h,t,.025,r.bits,null);
                }else{
                    Travel n=(Travel)scene;
                    fail=n.fail;
                    p.yaw=n.yaw;
                    double heading=Math.toRadians(p.yaw);
                    p.look=new Vec3(-Math.sin(heading),0,Math.cos(heading));
                    t.pos=p.pos.add(n.x,n.y,n.z);
                    t.eyes=t.pos.add(0,1.52,0);
                    t.box=new AABB(n.x-.3,t.pos.y,n.z-.3,n.x+.3,t.pos.y+1.8,n.z+.3);
                    p.velocity=new Vec3(n.motion,.025,-.33*n.motion);
                    t.velocity=new Vec3(-.17*n.motion,0,.41*n.motion);
                    int flags=n.flags;
                    alternate=(flags&1)!=0;
                    visible=(flags&2)==0;
                    if((flags&4)!=0)client.crosshairPickEntity=t;
                    if((flags&8)!=0){client.crosshairPickEntity=new Entity();client.crosshairPickEntity.id=17;}
                    if((flags&16)!=0){avoid=h.IlIllllIlIIIIlIIIIIIllIlIllIlIlIIllIlIIlllIIllllllIIIIlIlIlIIlIIlIlIlIlIlIIIIIlllIIlI=true;h.IIIlIIIlIllIIIllIllIIlIlIlIIllIIllIIIlIIIlIIlllIIIlllIIIIIIIlIlIlIlIIlIlIIlllIIIllIll=13;}
                    jump=(flags&32)!=0;
                    p.motionShift=(flags&64)!=0;
                    if((flags&128)!=0){h.lIIIlIIllllIIIlIlIIllIlIIIllllIllllIlllIIIlIIIIIlIllllllllIIlIIIIllIIIIlIIIIllllllIlI=26.875;h.IIIIIlIllIIIlIllIIIIIIlIlIlllIllIlIlIllIlIlIIlIlIIlIlIIllIIIlIlIlIIIlllIIIIllIlIIlIll=.38;h.llllIllIllllIIIlIIIlIIIIIIlIIIIIIlllIIllIllIIlIlIIllIlIIlIIlIlllllIllIIlIIllIlIllllII=t.id;h.IlIIlIlIllIlIlIIlIIIlllIlIIIlIlIllllIllIIlIIIlIIlllIIIIlllIIlllIllIIlIIlIlIIllIlIllII=-1;h.lIllIIIllllllIIIIllIIlIllIlllllIIIIlIIlIIIlllIIIIlIIllIlIllllIlIIIlIIlllllllllllIIllI=pattern(9);}
                    if((flags&256)!=0){h.IlllIllllllIIIlIlIlllIlIIlIIIIlIlIIIllllIlllIlIlllIlllIllIIIIlIIllIIIIlIllIIlllllllII=true;h.IlIIlIlIllIlIlIIlIIIlllIlIIIlIlIllllIllIIlIIIlIIlllIIIIlllIIlllIllIIlIIlIlIIllIlIllII=1;}
                    if((flags&512)!=0)client.player=null;
                    if((flags&1024)!=0)t.eyes=null;
                    if((flags&2048)!=0)p.loseEyes=true;
                    boolean series=(flags&4096)!=0;
                    if((flags&8192)!=0)t.velocity=null;
                    if((flags&16384)!=0)p.velocity=null;
                    if((flags&32768)!=0)p.turn=.625f;
                    for(int i=0;i<(series?4:1);i++){
                        if(i!=0)p.yaw+=i==1?.875f:-4.125f;
                        if(i==3)t.id=14;
                        (alternate?height:dispatch).invoke(h,t,n.distance);
                        if(series)frames+=snapshot(h)+"|";
                    }
                }
            }catch(InvocationTargetException e){answer=failure(e.getCause());}
            return new Seen(answer,keyState,clipReads,selection,mask(h.lIllIIIllllllIIIIllIIlIllIlllllIIIIlIIlIIIlllIIIIlIIllIlIllllIlIIIlIIlllllllllllIIllI),frames+snapshot(h),trace.toString());
        }
    }

    static final Travel DIAGONAL=new Travel(3,0,3,0,Math.hypot(3,3),0,0,0);
    static final Travel LOW=new Travel(0,-1,3,80,3,0,0,0);
    static final Travel LOW_HIT=new Travel(0,-1,3,80,3,0,4,0);
    static final Travel WAIT=new Travel(0,2,2,35,2,0,0,0);
    static final Travel FRACTION=new Travel(0,0,2,26.25f,2,.1,128,0);
    static final Ray DEFAULT=new Ray(.37,2,2,0);
    static final Ray EXPLICIT=new Ray(.37,2,0,0);

    static List<Object> scenes(){
        var list=new ArrayList<Object>(List.of(DIAGONAL,LOW,LOW_HIT,WAIT,FRACTION,DEFAULT,EXPLICIT));
        for(int allowed=0;allowed<8;allowed++)
            for(int previous:new int[]{0,1,4,5,10})
                for(float yaw:new float[]{-361,-180,-135,-90,-67.5f,-22.5f,0,22.5f,90,135,180,361,Float.NaN})
                    for(int flags:new int[]{0,4,8})
                        list.add(new Pick(.375,-.75,yaw,allowed,previous,flags));
        for(double x:new double[]{0,.0009999,.001,Math.nextUp(.001),Double.NaN})
            for(int flags=0;flags<4;flags++)
                list.add(new Pick(x,0,23,7,5,flags));
        for(int bits=0;bits<=3;bits++)
            for(int flags:new int[]{0,1,2,4,8})
                for(double x:new double[]{0,.325,.37,.4})
                    for(double z:new double[]{0,2,4.6,6})
                        list.add(new Ray(x,z,bits,flags));
        for(double v:new double[]{0,1e-6,Math.sqrt(1e-9),.37,1.0,Double.NaN})
            for(double x:new double[]{-.5,0,2.9,3,12})
                for(double z:new double[]{0,.375,3.8})
                    for(boolean alt:new boolean[]{false,true})
                        list.add(new Crossing(x,z,v,-.125*v,2.9,alt));

        // Reach and strafe cutoffs, same target across four updates and a target change.
        for(double y:new double[]{-.75,0,1.25})
            for(double d:new double[]{.00099,.001,1.25,2.9,Math.nextUp(2.9),4.4,Math.nextUp(4.4),7})
                for(float angle:new float[]{-155,-18,-5,0,4.875f,5,17.875f,18,44.625f,148})
                    for(int flags:new int[]{0,16,32,64,128,256,4096,4096+128,4096+32768})
                        list.add(new Travel(0,y,d,angle,d,flags%3==0?0:.125,flags,0));
        for(double y:new double[]{-1,-.75001,1.25001,2})
            for(double d:new double[]{2,2.35,Math.nextUp(2.35),3.35,Math.nextUp(3.35)})
                for(float angle:new float[]{-70,-45,-12,-8,0,7.99f,8,12,69.99f,70,120,Float.NaN})
                    for(int flags:new int[]{0,1,2,4,6,8,32,1024,2048})
                        list.add(new Travel(0,y,d,angle,d,0,flags,0));
        for(int flags:new int[]{0,2,4,16,512,8192,16384,32768})
            list.add(new Travel(1,0,1,36,1.5,.1,flags,0));

        // Fixed independent trajectories include oblique approach and receding targets.
        var random=new Random(0x63ab7c15L);
        for(int i=0;i<1536;i++){
            double x=random.nextDouble()*10-5,z=random.nextDouble()*10-5;
            int flags=(random.nextInt(32)<<4)|4096;
            list.add(new Travel(x,0,z,random.nextFloat()*720-360,Math.hypot(x,z),
                    random.nextDouble()-.5,flags,0));
        }
        for(int step=1;step<=60;step++)
            for(int n:new int[]{step,-step}){
                list.add(new Travel(3,0,3,0,4.25,.14,0,n));
                list.add(new Travel(.2,0,1,48,2,.25,128,n));
                list.add(new Travel(0,-1,3,80,3,0,0,n));
            }
        return list;
    }
    public record Trace(int cases,int series,int rays,int backward,int diagonals,int injected,
                        int nulls,int badKeys,int badHistory,int differences,String sha256) {}
    static void anchor(Object scene,Seen result){
        if(scene==DIAGONAL)require(result.keys==5 && result.cached==5,result);
        if(scene==LOW)require(result.keys==6 && result.rays==1,result);
        if(scene==LOW_HIT)require(result.keys==21 && result.rays==0,result);
        if(scene==WAIT)require(result.keys==4,result);
        if(scene==DEFAULT)require(result.answer.equals("clip=true"),result);
        if(scene==EXPLICIT)require(result.answer.equals("clip=false"),result);
    }
    public static Trace compare(Path reference,Path rebuilt)throws Exception {
        var oracle=new Runner(reference);
        var subject=rebuilt==null?null:new Runner(rebuilt);
        var sha=MessageDigest.getInstance("SHA-256");
        var scenes=scenes();
        int series=0,rays=0,back=0,diagonal=0,thrown=0,nulls=0,badKeys=0,badHistory=0,diff=0;
        var failures=new HashMap<String,Integer>();
        for(Object row:scenes){
            Seen expected=oracle.run(row);
            anchor(row,expected);
            if(expected.history.indexOf('|')!=-1)series++;
            rays+=expected.rays;
            if(expected.answer.equals("injected"))thrown++;
            if(expected.answer.equals("null"))nulls++;
            if(row instanceof Travel && expected.answer.equals("ok") && expected.events.contains("clear;")){
                if((expected.keys&2)!=0)back++;
                if((expected.keys&3)!=0 && (expected.keys&12)!=0)diagonal++;
            }
            sha.update((row+"="+expected+"\n").getBytes(StandardCharsets.UTF_8));
            if(subject==null)continue;
            Seen actual=subject.run(row);
            if(row==DIAGONAL || row==LOW || row==LOW_HIT || row==WAIT || row==FRACTION)
                System.out.println("control "+row+" reference="+expected.history+" observed="+actual.history);
            if(expected.equals(actual))continue;
            diff++;
            if(expected.keys!=actual.keys)badKeys++;
            if(!expected.history.equals(actual.history))badHistory++;
            if(failures.merge(row.getClass().getName(),1,Integer::sum)==1)
                System.out.println("diverged "+row+"\nexpected "+expected+"\nactual "+actual);
        }
        return new Trace(scenes.size(),series,rays,back,diagonal,thrown,nulls,badKeys,badHistory,diff,
                HexFormat.of().formatHex(sha.digest()));
    }
    public static void main(String[] args)throws Exception {
        Trace result=compare(Path.of(args[0]),Path.of(args[1]));
        System.out.println(result);
        require(result.differences==0 && result.series>0 && result.rays>0 && result.backward>0
                && result.diagonals>0 && result.injected>0 && result.nulls>0,result);
        System.out.println("PASS Ghost pursuit, projected steering and height correction");
    }
}
