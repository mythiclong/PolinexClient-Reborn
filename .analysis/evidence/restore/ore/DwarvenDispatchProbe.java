import java.lang.reflect.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.Path;
import java.security.MessageDigest;
import java.util.*;
import kotlin.Pair;
import org.objectweb.asm.*;
import org.objectweb.asm.commons.ClassRemapper;
import org.objectweb.asm.commons.Remapper;
import org.objectweb.asm.tree.*;
import static org.objectweb.asm.Opcodes.*;
import net.minecraft.core.BlockPos;
import net.minecraft.world.phys.Vec3;

/**
 * Dwarven Commission V2. Execute the real tick, three dispatch tables, the
 * Titanium predicate, flag reset and the default route bridge from each jar.
 * Record targets and interaction order before any world action is performed.
 */
public final class DwarvenDispatchProbe {
    static final String P="me/octo/client/",U=P+"utils/",PL=U+"player/",MC="net/minecraft/";
    static final String OWNER=P+"IllIlIlIIlIIllIlIIIIIIlllIIIIlIlllllllIllllIIIlIIlIIllllIlIlIlIlllllllIIlllIIIlIlIlII",TABLE=OWNER+"$IlIllIIllIIIlllIlIIlIlIIIIIIlIIlIIlllIIIlIllIllllIlIIlIIlllIIIllIllIllIIlIIIlllllIllI",PENDING=OWNER+"$IllIIlIllIIIllIlIIlIIIlllllllllIIIIIIIIIlIlllIIIlIlIIIlIlIIlllIIIlIllllIIlIlIIlIlllIl",STATE=P+"IllllllIllIIIllIllIIlIIIllIllIlIlIlIllllllllIIlllIllllIllIlIIIIlIIlIIIlIIlIlIIlIIIIlI$IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll",ZONE=P+"IIIIIIIIlIIIIIlIlllIllllIllllIlIlllIIllIIlllIIIlIIIlllIlIlIlIIlllIIlllIIIIIlIIIlIIllI";
    static final String KW="Lkotlin/NoWhenBranchMatchedException;";
    static final String DEFAULT="a(L"+OWNER+";Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/phys/Vec3;ILjava/lang/Object;)Z";
    public enum State { S0, lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII, S2, S3, S4, S5, IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll, S7, S8, S9, S10, S11, S12, S13, S14, S15, S16, S17, S18, S19, S20, S21, lllllIllllIlIIIIIIlllIIllllllIlIlIIlIIllIIlllllIIlIIIIIIlllllIIllllllllIIIlllIlllllll, S23, S24, S25, S26, S27, S28, S29, S30, S31, lIIlllIlIIlIIIllIllllllIIIIIIllIIllIIIIIllIllIllllllIIlIIlIIIlllIIIIIlIIllIlIIIIIIIlI, lIlllllIIIIlllllIlIIIIIIIllllIlIllIllIIlIIIIIIIIIlIlIIIlIIlIlIIIlIlllIllIIllIllIllllI, IlllllIllIlIIlIllllIlIlIIlIIllIlIIlIIllIlllllllllIlIIlIIlIlIlIIIllIlIllllIIIlIIlllIIl, IlllIIllIlIllIIllIIIIlIlIllIlIIlllIIIIlIIIIIIIIIIlIlIIlllIllIlIlIlIllIIllIIlIIlIllllI, IIllIlIlIIIIIIIIIlIlIlIIllllIIlllIlllIlIIIlIllIIIIIlllIIIlllIIIIllIlIlllIlIIllIIIlIlI, S37, S38, S39, S40, S41, S42, S43, S44, S45, S46, S47, S48 }
    public enum Zone { S0, S1, S2, lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI, S4, S5, S6, S7, S8, S9, S10, S11, S12, S13, S14, llIIlIIIlIlIlIIIllIlIlllllllllIllIlIlIIIlIlIllIllIIIllIIlllllIIllIlIIlIllllIlIllIlllI, S16, S17, S18, S19, S20, S21, S22, S23, S24, S25, S26, S27, S28, S29, S30 }
    public enum Pending { IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl,lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII,IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl,lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI }
    public enum Mode { WALK,lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII }
    public enum Operation { IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll }
    static final BlockPos CONTACT=new BlockPos(42,147,-3);
    static final Vec3 SPOT=CONTACT.getCenter();
    static BlockPos point(int id){return new BlockPos(120+id,74+id,56-id);}
    static BlockPos stance(int id){return point(id).offset(1,2,3);}
    static String at(BlockPos p){return p==null?"null":p.getX()+","+p.getY()+","+p.getZ();}
    static void check(boolean ok,Object detail){if(!ok)throw new AssertionError(detail);}
    static class Scene {
        int state=22,zone=15,pending=-1,fail,slot=3,mask=-1;
        boolean alt,secondGuard,missing,halt,done,busy,finish=true,task=true,hasPending,shouldTravel;
        boolean restock,tracking,blocked,titanium=true,adaptive=true,active,previous,teleport,success=true;
        boolean noRoute,noContact,noLevel,noEntities,noPrimary,noList,slayer,canFight,scanned=true,auto=true;
        boolean miner,onGround=true,inventory=true,attack,using,held=true,backup,pass=true,hit,collision,jump;
        boolean ready=true,ray=true,injectedOther,hasAccess=true,interact=true,bridge;
        int alternatives=1;
        Integer swap=4,fallback=3;
        long elapsed=2700,occupied=850,visibility=345,delay=650,move=70;
        double distance=12,playerY=64,near=2.1,speed=.2,deltaY=0;
        float yaw=3;
        int[] ranks={2,9,1,5,8,15,3,0,6};
        int banned,unavailable,loopMode;
        int[] order;
        final List<Entity> entities=new ArrayList<>();
        final List<Pair<String,Vec3>> contacts=new ArrayList<>();
        Scene(){}
        Scene(int state){this.state=state;}
    }
    static Scene s;
    static final ArrayList<String> log=new ArrayList<>();
    static RuntimeException fault;
    static int calls;
    static void event(String label){
        log.add(label);
        if(log.size()==s.fail){
            fault=s.injectedOther?new IllegalArgumentException(label):new kotlin.NoWhenBranchMatchedException();
            throw fault;
        }
    }
    public static class Flag {
        public static int c(){event("tick-guard");return s.alt?0:1;}
        public static int d(){event("route-guard");return s.secondGuard?1:0;}
    }
    public interface Text {String getString();}
    public static class Entity {
        final String name;
        final double y,distance;
        Entity(String name,double y,double d){this.name=name;this.y=y;distance=d;}
        public Text getName(){event("name="+name);return ()->{event("text");return name;};}
        public double getY(){event("y="+name);return y;}
    }
    public static final class Remote extends Entity {Remote(String n,double d){super(n,64,d);}}
    public static final class Player extends Entity {
        Player(){super("local",s.playerY,0);}
        public boolean onGround(){event("onGround");return s.onGround;}
        public Inventory getInventory(){event("inventory");return new Inventory();}
    }
    public static final class Inventory {public void setSelectedSlot(int id){event("select="+id);}}
    public static final class Level {
        public Iterable<Entity> entitiesForRendering(){event("entities");return s.noEntities?null:s.entities;}
    }
    public static final class Game {
        public Player player=s.missing?null:new Player();
        public Level level=s.noLevel?null:new Level();
    }
    public static final class Timer {
        final String id;
        long age;
        Timer(String id,long age){this.id=id;this.age=age;}
        public boolean a(Number ms){event(id+"?"+ms.getClass().getSimpleName()+ms);return age>=ms.longValue();}
        public void f(){event(id+".reset");age=0;}
    }
    public static final class Message {public static void c(String msg){event("warn="+msg);}}
    public static final class Name {
        public static Vec3 a(Entity e){event("locate="+e.name);return new Vec3(e.distance,e.y,1);}
        public static String a(Remote e){event("remote="+e.name);return e.name;}
    }
    public static final class Position {
        public static Vec3 a(Entity e){event("feet="+e.name);return new Vec3(e.distance,e.y,2);}
    }
    public static final class Settings {
        public static final Settings IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl=new Settings();
        public Toggle c(){event("switch-tool");return new Toggle(s.backup);}
        public Toggle g(){event("adaptive");return new Toggle(s.adaptive);}
        public Toggle b(){event("mining-option");return new Toggle(s.ready);}
        public Toggle f(){event("retarget");return new Toggle(s.auto);}
        public Limit e(){event("limit");return new Limit();}
        public ListSetting a(){event("abilities");return new ListSetting();}
    }
    public record Toggle(boolean enabled){public boolean al(){event("enabled="+enabled);return enabled;}}
    public static final class Limit {public int M(){event("limit-value");return 13;}}
    public static final class ListSetting {public boolean c(String key){event("option="+key);return s.ready;}}
    public static final class Slots {
        public static final Slots IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI=new Slots();
        public Slot t(){event("main-slot");return s.held?new Slot(3):null;}
        public Integer G(){event("swap");return s.swap;}
        public Slot q(){event("fallback-slot");return s.fallback==null?null:new Slot(s.fallback);}
    }
    public record Slot(int id){public int b(){event("slot="+id);return id;}}
    public static final class Hit {}
    public static final class Held {
        public static final Held IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI=new Held();
        public static boolean n(){event("halt");return s.halt;}
        public int K(){event("active-slot");return s.slot;}
        public boolean b(int n){event("equip="+n);return s.success;}
        public Hit H(){event("hit");return s.hit?new Hit():null;}
        public Timer j(){event("motion");return new Timer("move",s.move);}
        public static Vec3 g(){event("offset");return new Vec3(0,1,0);}
        public double Q(){event("speed");return s.speed;}
        public boolean P(){event("collision");return s.collision;}
    }
    public static final class Keys {
        public static final Keys IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI=new Keys();
        public void t(){event("release");}
        public void p(){event("clear");}
        public boolean a(String k){event("held="+k);return s.attack;}
        public void a(String k,boolean down){event(k+"="+down);}
        public boolean j(){event("obstacle");return s.jump;}
        public static void a(Keys self,Vec3 from,Vec3 to,boolean flag,double distance,int mask,Object marker){
            check(self==IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI&&!flag&&distance==0&&marker==null,"movement args");
            event("approach="+mask+"/"+from+"/"+to);
        }
    }
    public static final class Actions {
        public static final Actions IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI=new Actions();
        public void a(Entity e){event("click="+e.name);}
        public boolean k(){event("use");return s.interact;}
    }
    public static final class Available {
        public static final Available IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI=new Available();
        public boolean g(){event("available");return s.inventory;}
    }
    public static final class Aim {
        public static final Aim IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI=new Aim();
        public static Aim a(Vec3 to){event("aim="+to);return IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI;}
        public static Aim a(float x,float y){event("aim="+x+"/"+y);return IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI;}
        public void g(){event("reset-aim");}
    }
    public static final class Facing {
        public static final Facing IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI=new Facing();
        public Yaw c(Vec3 to){event("facing="+to);return new Yaw();}
    }
    public static final class Yaw {public float a(){event("yaw");return s.yaw;}}
    public static final class Distances {
        public static final Distances IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl=new Distances();
        public double a(Vec3 a,Vec3 b){event("travel-distance="+a+"/"+b);return s.distance;}
        public double b(Vec3 a,boolean eye){event("distance="+a+"/"+eye);return eye&&a.z==1?a.x:s.distance;}
        public double c(Vec3 a,Vec3 b){event("contact="+a+"/"+b);return Math.abs(a.x-b.x);}
    }
    public static final class Terrain {
        public static final Terrain IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI=new Terrain();
        public Vec3 g(BlockPos p){event("surface="+at(p));return new Vec3(p.getX()+.5,64+s.deltaY,p.getZ()+.5);}
        public boolean a(Vec3 a,Vec3 b,double range){
            event("near="+a+"/"+b+"/"+range);
            return b.z==1?b.x<=range:s.near<=range;
        }
        public static boolean a(Terrain self,Vec3 from,Vec3 to,Vec3 auxiliary,int code,boolean flag,double n,
                                boolean first,boolean second,double d,int mask,Object marker){
            check(self==IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI&&auxiliary==null&&code==0&&!flag&&n==0&&!first&&second&&d==0&&marker==null,"sight args");
            event("ray="+mask+"/"+from+"/"+to);return s.ray;
        }
    }
    public static final class Destination {
        public Zone a(){event("zone");return Zone.values()[s.zone];}
        public Vec3 c(){event("destination");return SPOT;}
    }
    public static final class Destinations {
        public static final Destinations IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI=new Destinations();
        public static Destination a(Destinations self,Zone z,int code,int mask,Object marker){
            check(self==IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI&&marker==null,"destination args");
            event("destination="+z.ordinal()+"/"+code+"/"+mask);return new Destination();
        }
    }
    public static final class Location {
        public static final Location llIlIIlIlIIllIlIIIlIIlIlIIIlIlIIIIIIIIIllllIlIllIIlIIlIllIIIIIIlIlIllIIIllIlllllIlllI=new Location();
        public Contact S(){event("emissary");return new Contact();}
    }
    public static final class Contact {
        public BlockPos a(){event("contact-block");return CONTACT;}
        public Vec3 b(){event("contact-spot");return SPOT;}
    }
    public static final class RouteAccess {public static final Executors IllIlllIlIIlIlIllIlllIlIlIIIIIIIllllllIIIIIllIIIlIlIllllIlllIllIllllIllllIlllllIllIIl=new Executors();}
    public static final class Executors {
        public Walker e(){event("walker");return new Walker();}
        public Direct f(){event("direct");return new Direct();}
        public Combat g(){event("mob-A");return new Combat();}
        public Special h(){event("mob-B");return new Special();}
    }
    public static final class Walker {
        public boolean d(){event("idle");return !s.active;}
        public void k(){event("stop");}
    }
    public static final class Direct {
        public boolean a(BlockPos p,Integer slot){event("direct="+at(p)+"/"+slot);return s.success;}
    }
    public static final class Combat {
        public boolean c(){event("combat");return s.active;}
        public boolean o(){event("start-A");return s.success;}
    }
    public static final class Special {
        public boolean c(){event("combat");return s.active;}
        public void c(boolean b){event("option-C="+b);}
        public void b(boolean b){event("option-B="+b);}
        public boolean o(){event("start-B");return s.success;}
    }
    public static final class Mining {public static final MineAccess lIllllIlllIIllIllllllIIIIIIIIIIllIIlllIIIlllIIlIIIIllIIllIIllIIllIIIIlllIIIlIlllIlIlI=new MineAccess();}
    public static final class MineAccess {public Miner a(){event("miner");return new Miner();}}
    public static final class Miner {
        public boolean b(){event("running");return s.miner;}
        public void a(Operation op){event("operation="+op.ordinal());}
        public void k(boolean b){event("titanium="+b);}
        public void a(int v){event("range="+v);}
        public void d(boolean b){event("mine-d="+b);}
        public void l(boolean b){event("mine-l="+b);}
        public void c(boolean b){event("ability="+b);}
        public void c(BlockPos p){event("mine="+at(p));}
        public boolean aa(){event("scan");return s.scanned;}
        public void j(boolean b){event("end="+b);}
    }
    public static final class PendingTask {}
    public static final class Task {
        public String a(){event("task");return s.slayer?"Goblin Slayer":s.titanium?"Titanium Miner":"Mithril Miner";}
        public List<?> c(){event("points");return List.of(point(1),point(2));}
    }
    public record Point(int id){
        public BlockPos a(){event("point="+id);return point(id);}
        public Mode b(){event("type="+id);return s.teleport?Mode.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII:Mode.WALK;}
    }
    public static final class Option {
        final int id,serial;
        Option(int id,int serial){this.id=id;this.serial=serial;}
        public Point a(){event("option="+serial);return new Point(id);}
        public BlockPos b(){event("stance="+serial);return stance(id);}
        @Override public boolean equals(Object other){return other instanceof Option o&&o.id==id;}
        @Override public int hashCode(){return id;}
    }
    public static final class Route {
        final Option current;
        final List<Option> options;
        public Route(Option c,List<Option> list){current=c;options=list;}
        public Option a(){event("current");return current;}
        public List<Option> b(){event("alternatives");return options;}
    }
    public static final class Ranking {
        public static final Ranking IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI=new Ranking();
        public int a(BlockPos p){int id=p.getX()-120;event("rank="+id);return s.ranks[id];}
    }
    public static final class Find {
        public static final Find IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl=new Find();
        public boolean a(BlockPos p,List<?> others){
            int id=p.getX()-120;
            check(others==nearby,"player list identity");
            event("occupied="+id);return (s.unavailable&(1<<id))!=0;
        }
        public Route a(List<?> points,Set<?> banned,List<?> others,boolean titanium,boolean option){
            check(others==nearby,"solver player list identity");
            event("recompute="+points+"/"+banned+"/"+titanium+"/"+option);
            return s.blocked?null:new Route(new Option(8,80),List.of());
        }
    }
    static final List<Vec3> nearby=List.of(new Vec3(20,35,80));
    public static class Host {
        public boolean IllllIlIIllIlIlIlllIlllIIllIIlIllIIlIIIIllIllIIIIllIIlIlIlIIlIllIIIllIlIllIlIlllIlIll,lIlIlIIllIIIllIIlllllIlIIlIllIlIIlIllIIIlIIlllIlIllllllllllIIIIlIIIlIllIIlIlIlIlIlIIl,IlllllIlIIIIIIlIIIllIIIIIIIIIIIllIllllllIIlIIllIIIIIIlllllIIIIIlIlllIIIlIllIlllIllllI,IIIIlIIIlIllllIlIIlIlIlllllIIlIllIIIlIlllIIllIIlIIIIlIIlIIIIIIlllIIlIlIllIIlIIIllllIl,llIIIlIIlllllllllllIIllllIllIIIIlIlIIIlIlllIlIllIIlIlIllIlIIllllIllIIlllIlllllllIlIlI=true,IllllIlIIIIIIIlIllIlIIIlIllIIlllIIllIIllIIIIIllIIIlIllIlIlIIIlIIIIIlIIIlllIllllllIIII=true;
        public String IIllIIllIllIIlIlIlIllIlIIlIIlIIlIIIIIlIIIIIllIllIIIIIllllIIIlIIllllIIIIllIIllIllIllll;
        public int llIllllIIlllIlIIllIIIIIIIIIIlIIlIlIllIIlIIlIlIlIllIllllllllIIllllIlIllIllIIIIllIIIlll=520;
        public Task lIIlIIIIIIIIIIlIlllIlIlIIlllIlIllIIIIIlllIlIlIlllIIIlIlllllllllllllllllllIIIllIIIlIIl,IIIlIIllIIlIlIlIlllIIIIlIlIIIIlIllllllIIlllIllIlllIlIllIIllllIIIllllIIlIlIllIIIIllIll;
        public Route lIIIIlIIIIlIIllIlIlIIlIlIlIIlIIlIllIIllllIlIllIllIIllIIIIllllllIlIlIlIIllIIlIIIlIlllI;
        public BlockPos llIlllIlIlllllllIlllIIlllIlIIIllllIIlIlIIIIIIIIlIIIIIIIIlIIllIIIIIIIIlIllllIlllIlllIl;
        public Timer IllIIlIlIlIlIIllIIllIIIIIIIIIlllIIlllIlIllIIlIlllIIIIIlIllllIIlIlIllllIllllllIIIIIllI=new Timer("delay",s.delay),IllIIlIllIIIlIllIlIIlIIIIlllIIIIIIlIllIllIllIIlIIIIIlIIIlIIlllIlllIIlllIIIlIIlIlIlIII=new Timer("occupied",s.occupied),
                lIIIlIlIlIIlIIlIllIlIIlllIIIlIIlIlIIIlIlIIlIllIlllllIllIIIIlIlIlIIllIllIlIllIlIIIIIll=new Timer("titanium",s.elapsed),lIIIIIIIllIllIlIIIlllIlIIlIIllIllllIlIlIIlIIllIIllIIIlIIlllIlIIIIIlllllIllllllIIlIllI=new Timer("visibility",s.visibility);
        public ArrayList<BlockPos> lllIIllIIIlIllIllIlllIIlllIIIIlIIIllIIIlIlIIlIIlIllIlllIIllIlIllllIIlIIIllllIllIlIllI=new ArrayList<>();
        public List<Pair<String,Vec3>> IIIIlIlllIIlllIIIIlllIlIIlllIIlIIlllllIlIIllIIIlllIIlIIlIIlIlIllIIIllIIlIlIIllIIIlIlI=s.contacts;
        public Pending IlIIlIlIIllIllllllIlIIlIIIIIllIIIIIIlIIIIllIIIIlIIlIIIIIlIlllIlIlIlIllIIIIlIIIllIIIIl;
        public PendingTask IlIIlIIllIIlllIllllllIlIllIIlllIIlIlIIlllIlIllIIIllIlIIllllIlIIIlIlIlllIllIllIlllllII;
        public Contact IIIIIIIIllIllIIIlIllIllllIlIIlIIIIllIIIIIllIIIllIIlllIIlIIIlIIllIIllIIlIlIIIIIIIlllII;
        final Game game=new Game();
        public Game ap(){event("client");return game;}
        public State W(){event("state");return State.values()[s.state];}
        public void aO(){event("cleanup");}
        public void bD(){event("rearm");}
        public boolean by(){event("return");return s.shouldTravel;}
        public void a(Zone z,int wait){event("travel="+z.ordinal()+"/"+wait);}
        public void a(Contact c){event("navigate");}
        public void a(PendingTask q){event("resume="+(q!=null));}
        public void a(State state){event("switch="+state.ordinal());}
        public boolean aK(){event("arrived");return s.finish;}
        public Destination aJ(){event("arrival");return new Destination();}
        public void ba(){event("restart");}
        public void bz(){event("next");}
        public void bA(){event("halt-route");}
        public boolean e(int mode){event("restock="+mode);return s.restock;}
        public void e(String msg){event("log="+msg);}
        public void bE(){event("delay-update");}
        public boolean f(String task){event("slayer="+task);return s.canFight;}
        public void bx(){event("continue");}
        public List<Vec3> bs(){event("nearby");return nearby;}
        public void bq(){event("no-target");}
        public Slot X(){event("selected-slot");return s.hasAccess?new Slot(6):null;}
        public boolean a(BlockPos target,Vec3 aim){
            event("request="+at(target)+"/"+aim);calls++;
            return s.success;
        }
    }

    static final Map<String,Class<?>> TYPES=Map.ofEntries(
        Map.entry(P+"llIIllIlIIIIllIIlIIIlIllIllIllIIIllllIIlIIlIlIllIIllIIlIlIIIllllllllIIIIllIIlIIlIlIll$IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI",Flag.class),Map.entry(STATE,State.class),Map.entry(ZONE,Zone.class),
        Map.entry(PENDING,Pending.class),Map.entry(OWNER+"$IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll",PendingTask.class),
        Map.entry(MC+"client/Minecraft",Game.class),Map.entry(MC+"client/multiplayer/ClientLevel",Level.class),
        Map.entry(MC+"client/player/LocalPlayer",Player.class),Map.entry(MC+"client/player/RemotePlayer",Remote.class),
        Map.entry(MC+"world/entity/Entity",Entity.class),Map.entry(MC+"world/entity/player/Inventory",Inventory.class),
        Map.entry(MC+"world/phys/EntityHitResult",Hit.class),Map.entry(MC+"network/chat/Component",Text.class),
        Map.entry(P+"IllllllIllIIIllIllIIlIIIllIllIlIlIlIllllllllIIlllIllllIllIlIIIIlIIlIIIlIIlIlIIlIIIIlI",RouteAccess.class),Map.entry(P+"IllllllIllIIIllIllIIlIIIllIllIlIlIlIllllllllIIlllIllllIllIlIIIIlIIlIIIlIIlIlIIlIIIIlI$llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll",Executors.class),Map.entry(P+"IllIllllIlIllIIIlIlIlIllllllllIlIlIIllIIIIIllllIIlllIllIlIlIIIIIlIlllIlllIllIIlllllll",Walker.class),
        Map.entry(P+"llIlIlIIlIIlIlIllIIIIIIIIlIIIIlIIlIIllllllIIIllIIllllIlIlllIIIIllIIIIlllllIlIIllllIIl",Direct.class),Map.entry(P+"llIIIIlIIIIIIlllIIlIIIIIIlIIIlIIllIlllIlIIIlllIlIIIllIlIIIllIlIlIIlIIlIIIlIlIIllllIll",Combat.class),Map.entry(P+"lIlIIlIlIllIlIllIlIIlIIlllIlIIIllllllIIllIlIIIIIllIlIIllIlllllIlIIIlIllIIIlIllIllIIIl",Special.class),
        Map.entry(P+"lIllIIIIIlIIllIlllIIlIIIIIlIlIlIlIIIllIIlIlIlIIIIIIlllIIIlIllIlIIlIIllIIllIlIIIIIlIll",Mining.class),Map.entry(P+"lIllIIIIIlIIllIlllIIlIIIIIlIlIlIlIIIllIIlIlIlIIIIIIlllIIIlIllIlIIlIIllIIllIlIIIIIlIll$llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll",MineAccess.class),Map.entry(P+"IIlIIlIlIlIIIlIIIIIlIlllllIlIIIlllIllllIlIIlIlIIIllllIllIllllIlIlIIIlIIlIIlllllIIlIII",Miner.class),
        Map.entry(P+"IIlIIlIlIlIIIlIIIIIlIlllllIlIIIlllIllllIlIIlIlIIIllllIllIllllIlIlIIIlIIlIIlllllIIlIII$IIIIIIIIlIIIIIlIlllIllllIllllIlIlllIIllIIlllIIIlIIIlllIlIlIlIIlllIIlllIIIIIlIIIlIIllI",Operation.class),Map.entry(P+"llIlIIIllIlIlllIlllIIIIllIIlIlIllIllIIIIlIllIIIIIIlIllllllIlIIIIIlllIIlIIlllllIIlIIIl",Task.class),Map.entry(P+"lIIlIlIlIllIIIlllIlIlllIIlIlIlIIlIlIllIIlIlIIlIlIlIIIIIlllIlllllIllIlIIllIlIlllIlllll",Point.class),
        Map.entry(P+"lIlIIlIlIIlllIllIIlIIIlIllIlIlIlIlIlllIllllllIIIllIIIIlIIllIlIIIIIIIIllllIIIIIlIIIlIl",Find.class),Map.entry(P+"lIlIIlIlIIlllIllIIlIIIlIllIlIlIlIlIlllIllllllIIIllIIIIlIIllIlIIIIIIIIllllIIIIIlIIIlIl$IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI",Option.class),Map.entry(P+"lIlIIlIlIIlllIllIIlIIIlIllIlIlIlIlIlllIllllllIIIllIIIIlIIllIlIIIIIIIIllllIIIIIlIIIlIl$llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll",Route.class),
        Map.entry(P+"IIllIIIlIllllIlIlIIIlIIIlIIIlIIllIIllIIlIllIIIIlIlIIllIIllIIllllIlIIllIIIIIIllIllIlll",Mode.class),Map.entry(P+"llIllllIIIIlIIlllIIllIIlIIlIllIlllIIllIIlIIlIllIllllIlIlIIIllIIlIllIIlIIlIIlIIlIlIIll",Ranking.class),Map.entry(P+"IIIIlIIllIIIIIIlllIllIIIllIllllIllllIIlIlIlIlIIlllIlIIllIIIlIlIlIIlIllIIlIllIIIIlIIIl",Location.class),
        Map.entry(P+"lIllllIllllIIllIlIllIlIlIIIIlIIlllllllIlIIIIIIlIlIlIIIlIIIIllIllllIllllIIIlllIIIIlIlI",Destination.class),Map.entry(P+"IlIllIlIlllIlIIIIIIIlIIlIllIllIIlllIIIIIIIlIllllIlIlIlIIlIIllIIlIIIIllIIllllIIIllIIIl",Settings.class),Map.entry(P+"IllIIlllIlIIllIIIlIIIIIIlIIIIIIlIlIlIIlIIlIllIllllIIlIllllllIIlIllIlIlIIIIIllIllIIlIl",Toggle.class),
        Map.entry(P+"IllIIlIllIIIllIlllllIIlIIIllllIlIllllllIIIllIllIIIIIIIIIIllIIIllIllIlIIllIIlIllIIIIIl",Limit.class),Map.entry(P+"lIIlIlIIlIIIlIlIlIIlllIllIllllIlllIlIIIllIlIlIllIlIIIIlllIlIlIlIIlIlllIIIIIllIllllIII",ListSetting.class),Map.entry(U+"IIlllIllIIllIIllIlIIlIlIlIlllllllIllIllIIIIllllIlIIIIIIlIllIIlllIlIlIIIIllllIlllllIIl",Destinations.class),
        Map.entry(U+"IllllIIlIIIlIIIIlIlIIlIIIllIllIIIIIlIIIllIlIIlIllllllIIIlllllIIIIlIllIlIlllIllIIIIIll",Contact.class),Map.entry(U+"lIIllIlIIllIIIlIIlIIlIIllIIllIIIllIIIlIlIIlIlIlIlIlIllIllIlIIlIIIllIlIIIlIIlIIlIIIlII",Slots.class),Map.entry(U+"lIIllIIIlllIIIlIIIIllllllIIlllIIllllIIIllllllllIIlIIIlllIllllIlllIllIIIIIIllIIIlllIlI",Timer.class),
        Map.entry(U+"lIllIIlIlIlIlllllIlIIIIlIIlllllllIlllIllIIIlllIIlIIlIllllllllIlIlIlllIlIIIIllIlIIIllI",Terrain.class),Map.entry(U+"IlIIIllIllIIIIIIIIllIIIIIlIlIIIlIllIlllIlIlIlIIIllIlIIIlIIlIlIllIllIIlllIlllIllllIlIl",Distances.class),Map.entry(PL+"IlIllIIllIIIlllIlIIlIlIIIIIIlIIlIIlllIIIlIllIllllIlIIlIIlllIIIllIllIllIIlIIIlllllIllI$llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll",Slot.class),
        Map.entry(PL+"IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI",Message.class),Map.entry(PL+"IllIIlIIIIlIIIlIlIlllllIIIIlllllIlIllIllIIllIIlllIllllIIIlIIIllIIlIIIIllIlIlIIIlllIll",Held.class),Map.entry(PL+"llIIlllIIllIlllllllIllIlIIIIllllllIlIlIIllllllIllllIIIIlIIIlllllIlllIlIIlIlIllIIIlIIl",Keys.class),
        Map.entry(PL+"llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll",Available.class),Map.entry(PL+"IllIIlIllIIIllIlIIlIIIlllllllllIIIIIIIIIlIlllIIIlIlIIIlIlIIlllIIIlIllllIIlIlIIlIlllIl",Aim.class),Map.entry(PL+"IIlllIlIIIlllllllIIlllllIIIlIIllIIlllIlllllIIlIllllIIlllIIllllIIlIlIllllIllIlllllIlll",Name.class),
        Map.entry(PL+"llIlIIIIlIlllIIllllIIllIllIIIlIIIIIIIlIIIllIIllIllllllllllIllIIIllIlIlIlIlIIlIIIllIII",Position.class),Map.entry(PL+"IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll",Actions.class),Map.entry(PL+"lIlIIIlIlIllllllIllllIIIIllIlllIIllIlllIlIIllIlllllllIllIIIIlIIIIIIIIllllIIIlllIlIlII",Facing.class),
        Map.entry(PL+"lllllIllIlIIllIIlIllllIlIIlIlllllIlIllllIIIlIllIlllllllllIllIIlllIIIIIlIllIIllllIlllI",Yaw.class));

    /** Keep all tick instructions. A dead NOP immediately after GOTO in the
     * reference has no verifier frame. Duplicate the next block's existing
     * expanded frame for this single neutral instruction, without changing
     * labels, jump targets, handlers or opcodes. Keep JVM verification enabled.
     */
    static final class Fixture extends ClassLoader {
        Fixture(){super(DwarvenDispatchProbe.class.getClassLoader());}
        Class<?> extract(Path jar,String... keys)throws Exception{
            for(String companion:List.of(PENDING,STATE,ZONE,TABLE)){
                byte[] data=MethodFixture.bytes(jar,companion);
                defineClass(companion.replace('/','.'),data,0,data.length);
            }
            var src=new ClassNode();
            new ClassReader(MethodFixture.bytes(jar,OWNER)).accept(src,ClassReader.SKIP_DEBUG|ClassReader.EXPAND_FRAMES);
            check(OWNER.equals(src.name),src.name);
            var dst=new ClassNode();
            String parent=Host.class.getName().replace('.','/');
            dst.visit(src.version,ACC_PUBLIC|ACC_SUPER,OWNER,null,parent,null);
            var ctor=dst.visitMethod(ACC_PUBLIC,"<init>","()V",null,null);
            ctor.visitCode();ctor.visitVarInsn(ALOAD,0);
            ctor.visitMethodInsn(INVOKESPECIAL,parent,"<init>","()V",false);
            ctor.visitInsn(RETURN);ctor.visitMaxs(1,1);ctor.visitEnd();
            Set<String> missing=new HashSet<>(List.of(keys));
            int frames=0;
            for(var m:src.methods)if(missing.remove(m.name+m.desc)){
                if(m.name.equals("aC")){
                    for(var op:m.instructions){
                        if(op.getOpcode()!=NOP||!(op.getPrevious() instanceof JumpInsnNode jump)||jump.getOpcode()!=GOTO)continue;
                        if(op.getNext()!=jump.label||!(jump.label.getNext() instanceof FrameNode next))
                            throw new AssertionError("unrecognized dead instruction");
                        check(next.type==F_NEW&&next.stack.isEmpty(),"invalid NOP frame");
                        m.instructions.insertBefore(op,new FrameNode(F_NEW,next.local.size(),next.local.toArray(),0,new Object[0]));
                        frames++;
                    }
                }
                dst.methods.add(m);
            }
            check(missing.isEmpty()&&frames<=1,missing);
            System.out.println("Verifier frames copied="+frames);
            ClassWriter output=new ClassWriter(0);
            dst.accept(new ClassRemapper(output,new Remapper(ASM9){
                @Override public String map(String name){
                    if(OWNER.equals(name))return parent+"$Subject";
                    Class<?> alias=TYPES.get(name);
                    return alias==null?name:alias.getName().replace('.','/');
                }
            }));
            byte[] code=output.toByteArray();
            return defineClass(Host.class.getName()+"$Subject",code,0,code.length);
        }
    }

    record Result(String error,String route,boolean replaced,int requests,int interacted,boolean item,boolean ready,
                  boolean reset,boolean flag,boolean lock,boolean waiting,boolean work,boolean previous,boolean pending,
                  int after,String last,List<String> blacklist,List<String> steps){}
    static final class Tick {
        final Class<?> type;
        final Method tick,bridge;
        Tick(Path jar)throws Exception{
            type=new Fixture().extract(jar,
                    "aC()V","a("+KW+")"+KW,"bp()Z","br()V",DEFAULT);
            tick=type.getDeclaredMethod("aC");
            bridge=type.getDeclaredMethod("a",type,BlockPos.class,Vec3.class,int.class,Object.class);
            bridge.setAccessible(true);
            var table=Class.forName(TABLE.replace('/','.'),true,type.getClassLoader());
            int[] states=new int[49],zones=new int[31];
            states[1]=1;states[32]=2;states[33]=3;states[22]=4;states[6]=5;states[34]=6;states[35]=7;states[36]=8;
            zones[3]=1;zones[15]=2;
            verify(table,"IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl",states);verify(table,"lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII",zones);verify(table,"IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl",new int[]{1,2,3,4});
        }
        static void verify(Class<?> table,String name,int[] expected)throws Exception{
            Field f=table.getDeclaredField(name);f.setAccessible(true);
            int[] actual=(int[])f.get(null);
            check(Arrays.equals(actual,expected),Arrays.toString(actual));
        }
        static String describe(Route r){
            if(r==null)return "-";
            String name=r.current==null?"none":String.valueOf(r.current.serial);
            return name+"/"+(r.options==null?"-":r.options.stream().map(e->e.serial).toList());
        }
        Result run(Scene in)throws Exception{
            s=in;
            log.clear();calls=0;fault=null;
            Host h=(Host)type.getConstructor().newInstance();
            h.IIllIIllIllIIlIlIlIllIlIIlIIlIIlIIIIIlIIIIIllIllIIIIIllllIIIlIIllllIIIIllIIllIllIllll=s.titanium?"Titanium Miner":"Mithril Miner";
            h.lIIlIIIIIIIIIIlIlllIlIlIIlllIlIllIIIIIlllIlIlIlllIIIlIlllllllllllllllllllIIIllIIIlIIl=s.task?new Task():null;
            h.IllllIlIIllIlIlIlllIlllIIllIIlIllIIlIIIIllIllIIIIllIIlIlIlIIlIllIIIllIlIllIlIlllIlIll=s.done;h.lIlIlIIllIIIllIIlllllIlIIlIllIlIIlIllIIIlIIlllIlIllllllllllIIIIlIIIlIllIIlIlIlIlIlIIl=s.busy;h.IlllllIlIIIIIIlIIIllIIIIIIIIIIIllIllllllIIlIIllIIIIIIlllllIIIIIlIlllIIIlIllIlllIllllI=s.using;h.IIIIlIIIlIllllIlIIlIlIlllllIIlIllIIIlIlllIIllIIlIIIIlIIlIIIIIIlllIIlIlIllIIlIIIllllIl=s.tracking;
            h.IlIIlIlIIllIllllllIlIIlIIIIIllIIIIIIlIIIIllIIIIlIIlIIIIIlIlllIlIlIlIllIIIIlIIIllIIIIl=s.pending<0?null:Pending.values()[s.pending];
            h.IlIIlIIllIIlllIllllllIlIllIIlllIIlIlIIlllIlIllIIIllIlIIllllIlIIIlIlIlllIllIllIlllllII=s.hasPending?new PendingTask():null;
            h.IIIIIIIIllIllIIIlIllIllllIlIIlIIIIllIIIIIllIIIllIIlllIIlIIIlIIllIIllIIlIlIIIIIIIlllII=s.noContact?null:new Contact();
            var primary=new Option(0,0);
            List<Option> options=new ArrayList<>();
            int total=s.order==null?s.alternatives:s.order.length;
            for(int i=0;i<total;i++){
                int id=s.order==null?i+1:s.order[i];
                Option item=new Option(id,i+1);
                if(s.loopMode==1&&i==total-1&&i>0)item=options.getFirst();
                if(s.loopMode==2&&i==0)item=primary;
                options.add(item);
            }
            Route initial=s.noRoute?null:new Route(s.noPrimary?null:primary,s.noList?null:options);
            h.lIIIIlIIIIlIIllIlIlIIlIlIlIIlIIlIllIIllllIlIllIllIIllIIIIllllllIlIlIlIIllIIlIIIlIlllI=initial;
            h.llIlllIlIlllllllIlllIIlllIlIIIllllIIlIlIIIIIIIIlIIIIIIIIlIIllIIIIIIIIlIllllIlllIlllIl=s.previous?stance(0):null;
            for(int i=0;i<9;i++)if((s.banned&(1<<i))!=0)h.lllIIllIIIlIllIllIlllIIlllIIIIlIIIllIIIlIlIIlIIlIllIlllIIllIlIllllIIlIIIllllIllIlIllI.add(point(i));
            String error="";
            try{
                if(s.bridge){
                    Object ok=bridge.invoke(null,h,stance(0),SPOT,s.mask,null);
                    log.add("bridge="+ok);
                }else tick.invoke(h);
                check(fault==null,"lost exception");
            }catch(InvocationTargetException wrap){
                Throwable t=wrap.getCause();
                if(t==fault&&fault!=null)error="same/"+t.getClass().getSimpleName();
                else if(t instanceof ClassCastException&&String.valueOf(t.getMessage()).contains(Player.class.getName())
                        &&(s.state==22||s.state==6||s.state==34||s.state==35))error="invalid-player-cast";
                else throw new AssertionError(s.state+" "+log,t);
            }
            return new Result(error,describe(h.lIIIIlIIIIlIIllIlIlIIlIlIlIIlIIlIllIIllllIlIllIllIIllIIIIllllllIlIlIlIIllIIlIIIlIlllI),h.lIIIIlIIIIlIIllIlIlIIlIlIlIIlIIlIllIIllllIlIllIllIIllIIIIllllllIlIlIlIIllIIlIIIlIlllI!=initial,calls,
                    (int)log.stream().filter(v->v.startsWith("click=")).count(),h.IlllllIlIIIIIIlIIIllIIIIIIIIIIIllIllllllIIlIIllIIIIIIlllllIIIIIlIlllIIIlIllIlllIllllI,h.IIIIlIIIlIllllIlIIlIlIlllllIIlIllIIIlIlllIIllIIlIIIIlIIlIIIIIIlllIIlIlIllIIlIIIllllIl,h.IllllIlIIllIlIlIlllIlllIIllIIlIllIIlIIIIllIllIIIIllIIlIlIlIIlIllIIIllIlIllIlIlllIlIll,h.lIlIlIIllIIIllIIlllllIlIIlIllIlIIlIllIIIlIIlllIlIllllllllllIIIIlIIIlIllIIlIlIlIlIlIIl,h.llIIIlIIlllllllllllIIllllIllIIIIlIlIIIlIlllIlIllIIlIlIllIlIIllllIllIIlllIlllllllIlIlI,h.IllllIlIIIIIIIlIllIlIIIlIllIIlllIIllIIllIIIIIllIIIlIllIlIlIIIlIIIIIlIIIlllIllllllIIII,
                    h.lIIlIIIIIIIIIIlIlllIlIlIIlllIlIllIIIIIlllIlIlIlllIIIlIlllllllllllllllllllIIIllIIIlIIl!=null,h.IIIlIIllIIlIlIlIlllIIIIlIlIIIIlIllllllIIlllIllIlllIlIllIIllllIIIllllIIlIlIllIIIIllIll!=null,h.IlIIlIIllIIlllIllllllIlIllIIlllIIlIlIIlllIlIllIIIllIlIIllllIlIIIlIlIlllIllIllIlllllII!=null,h.IlIIlIlIIllIllllllIlIIlIIIIIllIIIIIIlIIIIllIIIIlIIlIIIIIlIlllIlIlIlIllIIIIlIIIllIIIIl==null?-1:h.IlIIlIlIIllIllllllIlIIlIIIIIllIIIIIIlIIIIllIIIIlIIlIIIIIlIlllIlIlIlIllIIIIlIIIllIIIIl.ordinal(),at(h.llIlllIlIlllllllIlllIIlllIlIIIllllIIlIlIIIIIIIIlIIIIIIIIlIIllIIIIIIIIlIllllIlllIlllIl),
                    h.lllIIllIIIlIllIllIlllIIlllIIIIlIIIllIIIlIlIIlIIlIllIlllIIllIlIllllIIlIIIllllIllIlIllI.stream().map(DwarvenDispatchProbe::at).toList(),List.copyOf(log));
        }
    }

    public record Trace(int cases,String sha256,int waiting,int ranked,int swapped,int requests,int contacts,
                        int warnings,int propagated,int masks){}
    static final class Matrix {
        final Tick reference,rebuilt;
        final MessageDigest digest=MessageDigest.getInstance("SHA-256");
        final Map<String,Integer> groups=new TreeMap<>(),divergences=new TreeMap<>();
        int cases,waiting,ranked,swapped,requests,contacts,warnings,propagated,masks,wrong,casts;
        Matrix(Path a,Path b)throws Exception{
            reference=new Tick(a);
            rebuilt=b==null?null:new Tick(b);
        }
        Result test(String key,Scene input)throws Exception{
            Result a=reference.run(input);
            check(a.error.isEmpty()||a.error.startsWith("same/"),a);
            if(rebuilt!=null){
                Result b=rebuilt.run(input);
                if(b.error.equals("invalid-player-cast"))casts++;
                if(!a.equals(b)){
                    if(!divergences.containsKey(key)){
                        System.out.println("first "+key+" state="+input.state+" ms="+input.occupied+"/"+input.elapsed
                                +" blocked="+input.unavailable+" ignored="+input.banned+" expected="+a.route
                                +" observed="+b.route+" problem="+b.error+" requests="+a.requests+"/"+b.requests);
                        if(wrong<3)System.out.println("steps "+a.steps+" versus "+b.steps);
                    }
                    wrong++;
                    divergences.merge(key,1,Integer::sum);
                }
            }
            cases++;
            requests+=a.requests;contacts+=a.interacted;
            if(a.steps.contains("occupied?Long750")&&!a.steps.contains("occupied.reset")&&a.error.isEmpty())waiting++;
            if(a.steps.contains("rank=0"))ranked++;
            if(a.steps.stream().anyMatch(e->e.startsWith("log=occupied")))swapped++;
            if(a.steps.stream().anyMatch(e->e.startsWith("warn=")))warnings++;
            if(a.error.startsWith("same/"))propagated++;
            if(input.bridge)masks++;
            groups.merge(key,1,Integer::sum);
            digest.update((cases+"/"+key+"/"+a+"\n").getBytes(StandardCharsets.UTF_8));
            return a;
        }
        Scene emissary(boolean match){
            Scene entry=new Scene(32);entry.distance=2;
            entry.contacts.add(new Pair<>("Known",SPOT));
            entry.entities.add(new Entity("Decoration",64,SPOT.x));
            if(match)entry.entities.add(new Remote("Known",SPOT.x));
            entry.entities.add(new Remote("Unknown",SPOT.x));
            return entry;
        }
        Scene hazard(int state){
            Scene entry=new Scene(state);
            entry.entities.add(new Entity("Unrelated",64,1));
            entry.entities.add(new Entity(state==6?"Level 42 Star Sentry":"Black Hole!",65,2));
            return entry;
        }
        void witnesses()throws Exception{
            Scene in=new Scene();
            in.unavailable=3;in.occupied=749;
            Result r=test("busy",in);
            check(r.route.equals("0/[1]")&&!r.replaced&&r.requests==0&&r.steps.getLast().equals("occupied?Long750"),r);
            in.occupied=750;
            r=test("retry",in);
            check(r.route.equals("80/[]")&&r.requests==1&&!r.lock&&!r.waiting,r);

            in=new Scene();in.alternatives=0;in.elapsed=2500;
            r=test("single",in);
            check(!r.replaced&&r.steps.contains("rank=0")&&r.requests==1,r);
            in.alternatives=2;in.ranks[2]=in.ranks[1]=in.ranks[0];
            r=test("tie",in);
            check(!r.replaced&&r.requests==1,r);
            in.ranks[2]=in.ranks[1]=8;
            r=test("better",in);
            check(r.route.equals("1/[0, 2]")&&r.requests==1&&r.last.equals(at(stance(1))),r);
            in.elapsed=2499;
            r=test("early",in);
            check(!r.replaced&&!r.steps.contains("rank=0"),r);
            in=new Scene();in.unavailable=1;in.order=new int[]{1,1,2};
            r=test("identity",in);
            check(r.route.equals("1/[2, 3]"),r);
            in.loopMode=1;
            r=test("alias",in);
            check(r.route.equals("1/[2]"),r);
            r=test("stranger",emissary(false));check(r.interacted==0,r);
            r=test("known",emissary(true));check(r.interacted==1&&r.steps.contains("click=Known"),r);
            for(int state:new int[]{6,34,35}){
                r=test("hazard",hazard(state));check(r.steps.getLast().equals("travel=3/5000"),r);
            }
        }
        void table()throws Exception{
            for(int state=0;state<49;state++)for(int flags=0;flags<16;flags++){
                Scene in=new Scene(state);in.alt=(flags&1)!=0;in.halt=(flags&2)!=0;in.missing=(flags&4)!=0;
                in.done=(flags&8)!=0;
                test("states",in);
            }
            for(int zone=0;zone<31;zone++)for(int pending=-1;pending<=3;pending++)for(int flags=0;flags<8;flags++){
                Scene in=new Scene(1);
                in.zone=zone;in.pending=pending;in.banned=3;in.hasPending=(flags&1)!=0;
                in.finish=(flags&2)==0;in.task=(flags&4)==0;
                test("arrival",in);
            }
            for(int mask=-4;mask<32;mask++)for(int flags=0;flags<4;flags++){
                Scene in=new Scene();
                in.bridge=true;in.mask=mask;in.secondGuard=(flags&1)!=0;in.success=(flags&2)!=0;
                test("mask",in);
            }
        }
        void selection()throws Exception{
            for(long time:new long[]{0,749,750,751})for(int banned=0;banned<16;banned++)
                for(int occupied=0;occupied<16;occupied++)for(int flags=0;flags<4;flags++){
                    Scene in=new Scene();in.alternatives=3;in.occupied=time;
                    in.unavailable=occupied;in.banned=banned;in.blocked=(flags&1)!=0;
                    in.titanium=(flags&2)==0;in.elapsed=2499;in.adaptive=(occupied&1)!=0;
                    test("occupied",in);
                }
            for(int flags=0;flags<256;flags++){
                Scene in=new Scene();
                in.noPrimary=(flags&1)!=0;in.noRoute=(flags&2)!=0;in.blocked=(flags&4)!=0;
                in.restock=(flags&8)!=0;in.task=(flags&16)==0;in.titanium=(flags&32)==0;
                in.noList=(flags&64)!=0;in.unavailable=in.noList?1:0;
                in.occupied=(flags&128)==0?500:1000;
                test("absent",in);
            }
            for(long time:new long[]{2499,2500,2501})for(int order=0;order<5;order++){
                for(int scores=0;scores<64;scores++)for(int dup=0;dup<3;dup++){
                    Scene in=new Scene();
                    in.elapsed=time;in.order=switch(order){
                        case 0->new int[0];case 1->new int[]{1};case 2->new int[]{2,1};case 3->new int[]{1,2,1};
                        default->new int[]{0,1,2,0};
                    };
                    for(int id=0;id<3;id++)in.ranks[id]=switch((scores>>(id*2))&3){
                        case 0->Integer.MIN_VALUE;case 1->0;case 2->1;default->Integer.MAX_VALUE;
                    };
                    in.loopMode=dup;in.active=(scores&1)!=0;in.previous=(scores&2)!=0;
                    test("titanium",in);
                }
            }
        }
        void walking()throws Exception{
            for(double distance:new double[]{0,Math.nextDown(6d),6,Math.nextUp(6d),18,Double.NaN})
                for(int flags=0;flags<256;flags++){
                    Scene in=new Scene();in.elapsed=2490;in.distance=distance;
                    in.teleport=(flags&1)!=0;in.active=(flags&2)!=0;in.previous=(flags&4)!=0;
                    in.slayer=(flags&8)!=0;in.canFight=(flags&16)!=0;in.visibility=(flags&32)==0?300:299;
                    in.success=(flags&64)!=0;in.hasAccess=(flags&128)!=0;
                    test("movement",in);
                }
            for(double near:new double[]{.5,.7,1,1.5,2,3})
                for(double dy:new double[]{0,.5,2.5,-2.5,Double.NaN})
                    for(int bits=0;bits<64;bits++){
                        Scene in=new Scene();in.elapsed=2200;in.distance=3;in.deltaY=dy;in.near=near;
                        in.move=switch(bits&3){case 0->99;case 1->100;case 2->499;default->500;};
                        in.speed=(bits&4)!=0?.45:.2;in.jump=(bits&8)!=0;in.collision=(bits&16)!=0;
                        in.ray=(bits&32)==0;
                        test("arrival-keys",in);
                    }
        }
        void contactsAndMining()throws Exception{
            for(int flags=0;flags<512;flags++){
                Scene in=emissary((flags&1)!=0);in.backup=(flags&2)!=0;
                in.swap=(flags&4)!=0?null:2;in.noLevel=(flags&8)!=0;in.noContact=(flags&16)!=0;
                in.distance=(flags&32)!=0?3:2;in.yaw=(flags&64)!=0?10:Math.nextDown(10f);
                in.delay=(flags&128)!=0?500:499;in.restock=(flags&256)!=0;
                test("emissary",in);
            }
            for(int flags=0;flags<1024;flags++){
                Scene in=new Scene(33);
                in.inventory=(flags&1)!=0;in.attack=(flags&2)!=0;in.held=(flags&4)!=0;in.using=(flags&8)!=0;
                in.slot=(flags&16)!=0?3:4;in.backup=(flags&32)!=0;in.hit=(flags&64)!=0;
                in.distance=(flags&128)!=0?1:2;in.delay=(flags&256)!=0?520:399;in.swap=(flags&512)!=0?null:4;
                test("inventory",in);
            }
            for(int state:new int[]{6,34,35})for(int flags=0;flags<1024;flags++){
                Scene in=new Scene(state);in.done=(flags&1)!=0;in.busy=(flags&2)!=0;in.shouldTravel=(flags&4)!=0;
                in.held=(flags&8)==0;in.miner=(flags&16)!=0;in.tracking=(flags&32)!=0;
                in.scanned=(flags&64)!=0;in.onGround=(flags&128)==0;in.auto=(flags&256)==0;
                in.active=(flags&512)!=0;test("mining",in);
            }
            for(int state:new int[]{6,34,35})for(double d:new double[]{3,Math.nextUp(3d),Math.nextDown(30d),30,Double.NaN})
                for(double h:new double[]{61,67,Math.nextUp(67d),Double.NaN})for(int flags=0;flags<4;flags++){
                    Scene in=new Scene(state);
                    in.noLevel=(flags&1)!=0;in.noEntities=(flags&2)!=0;
                    in.entities.add(new Entity("Star Sentry Black Hole",h,d));
                    test("events",in);
                }
        }
        void faults()throws Exception{
            var busy=new Scene();busy.unavailable=1;
            var walk=new Scene();walk.elapsed=150;walk.distance=3;walk.near=1;
            var mine=new Scene(6);mine.miner=true;mine.tracking=true;
            for(Scene in:List.of(new Scene(),busy,walk,mine,hazard(34),emissary(true),new Scene(33))){
                int count=test("baseline",in).steps.size();
                for(int f=1;f<=count;f++)for(int k=0;k<2;k++){
                    in.fail=f;in.injectedOther=k!=0;
                    Result r=test("failure",in);
                    check(r.error.startsWith("same/"),r);
                }
            }
        }
        void random(long seed,String group)throws Exception{
            Random rng=new Random(seed);
            for(int i=0;i<1024;i++){
                Scene in=new Scene();
                in.alternatives=rng.nextInt(9);in.active=rng.nextBoolean();in.noRoute=rng.nextInt(8)==0;
                in.previous=rng.nextBoolean();in.titanium=rng.nextBoolean();in.adaptive=rng.nextBoolean();
                in.banned=rng.nextInt(512);in.unavailable=rng.nextInt(512);
                in.occupied=rng.nextLong(1500);in.elapsed=rng.nextLong(5000);in.blocked=rng.nextBoolean();
                in.distance=rng.nextDouble(10);in.near=rng.nextDouble(3);in.visibility=rng.nextLong(700);
                in.ray=rng.nextBoolean();in.jump=rng.nextBoolean();in.success=rng.nextBoolean();
                for(int j=0;j<in.ranks.length;j++)in.ranks[j]=rng.nextInt(9);
                test(group,in);
            }
        }
        Trace all()throws Exception{
            witnesses();table();selection();walking();contactsAndMining();faults();
            random(0x4457415256454eL,"seed");random(0x544954414eL,"holdout");
            Trace t=new Trace(cases,HexFormat.of().formatHex(digest.digest()),waiting,ranked,swapped,requests,contacts,warnings,propagated,masks);
            System.out.println(t+" differences="+wrong+" invalidPlayerCasts="+casts+" byGroup="+divergences+" groups="+groups);
            check(wrong==0&&casts==0,"dispatch differences "+wrong);
            return t;
        }
    }
    public static Trace compare(Path first,Path second)throws Exception{return new Matrix(first,second).all();}
    public static void main(String[] args)throws Exception{
        Trace t=compare(Path.of(args[0]),Path.of(args[1]));
        System.out.println("PASS "+t.cases()+" Dwarven Commission V2 checks");
    }
}
