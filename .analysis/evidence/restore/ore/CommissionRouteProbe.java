import java.lang.reflect.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.Path;
import java.security.MessageDigest;
import java.util.*;
import java.util.jar.JarFile;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import net.minecraft.core.BlockPos;
import net.minecraft.world.phys.Vec3;
import org.objectweb.asm.*;
import org.objectweb.asm.commons.ClassRemapper;
import org.objectweb.asm.commons.Remapper;
import org.objectweb.asm.tree.*;
import static org.objectweb.asm.Opcodes.*;

/**
 * Exercise the Dwarven Commission tick, route retry logic, WALK target conversion,
 * default bridges, start, worker and cleanup together. A controlled queue replaces
 * thread scheduling. No client keys, packets or world state are changed.
 */
public final class CommissionRouteProbe extends ClassLoader {
    static final String C="me/octo/client/",U=C+"utils/",P=U+"player/",PF=P+"pathfinder/",MC="net/minecraft/";
    static final String Z=C+"IllIlIlIIlIIllIlIIIIIIlllIIIIlIlllllllIllllIIIlIIlIIllllIlIlIlIlllllllIIlllIIIlIlIlII",W=C+"IllIllllIlIllIIIlIlIlIllllllllIlIlIIllIIIIIllllIIlllIllIlIlIIIIIlIlllIlllIllIIlllllll",ACCESS=C+"IllllllIllIIIllIllIIlIIIllIllIlIlIlIllllllllIIlllIllllIllIlIIIIlIIlIIIlIIlIlIIlIIIIlI$llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll",STATE=C+"IllllllIllIIIllIllIIlIIIllIllIlIlIlIllllllllIIlllIllllIllIlIIIIlIIlIIIlIIlIlIIlIIIIlI$IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll",ZONE=C+"IIIIIIIIlIIIIIlIlllIllllIllllIlIlllIIllIIlllIIIlIIIlllIlIlIlIIlllIIlllIIIIIlIIIlIIllI";
    static final String PENDING=Z+"$IllIIlIllIIIllIlIIlIIIlllllllllIIIIIIIIIlIlllIIIlIlIIIlIlIIlllIIIlIllllIIlIlIIlIlllIl",TABLE=Z+"$IlIllIIllIIIlllIlIIlIlIIIIIIlIIlIIlllIIIlIllIllllIlIIlIIlllIIIllIllIllIIlIIIlllllIllI",TASK=C+"llIlIIIllIlIlllIlllIIIIllIIlIlIllIllIIIIlIllIIIIIIlIllllllIlIIIIIlllIIlIIlllllIIlIIIl",RECOVERY=C+"lllIllIIllIIIIIIIlIIlIIIIIllllIlIIIIIllllIIlIIIIlllIIIIIIlIIIIlIlIIIIllIIllIIlllIIlll";
    static final String O="Ljava/lang/Object;",V="Lnet/minecraft/world/phys/Vec3;",B="Lnet/minecraft/core/BlockPos;";
    static final String START="a("+O+V+"Z)Z",MASK="a(L"+W+";"+O+V+"ZI"+O+")Z";
    static final String OFFER="a("+B+V+")Z",WORK="a("+B+"L"+W+";I"+V+")V";
    static final String ERR="a(Lkotlin/NoWhenBranchMatchedException;)Lkotlin/NoWhenBranchMatchedException;";
    static final String DEFAULT=DwarvenDispatchProbe.DEFAULT;
    static final Vec3 AIM=new Vec3(2,5,8),BEGIN=new Vec3(1,64,3);
    static final BlockPos GOAL=new BlockPos(23,75,-99);
    static void event(String label){DwarvenDispatchProbe.event(label);}
    static void check(boolean ok,Object why){if(!ok)throw new AssertionError(why);}
    static String at(BlockPos p){return DwarvenDispatchProbe.at(p);}
    enum Entry { REQUEST,TICK,BRIDGE,WALK,WALK_DEFAULT }
    static final class Scene extends DwarvenDispatchProbe.Scene {
        Entry entry;
        int before=22,trial,kind,post,callback,loaded=3,found=3,sequence;
        boolean noGuard,noAim,badEntity,rechase,heldSneak,late,missingAtDrain,computing,again,debug;
        boolean fresh,drain=true;
        long now=300000L,age=5000;
        Scene(Entry entry){this.entry=entry;elapsed=0;mask=4;}
    }
    static Scene s;
    static Object walker;
    static int launches,solves;
    static Job job;
    static Recovery recovery;
    public static class Flag {
        public static int c(){return s.alt?0:1;}
        public static int d(){return s.secondGuard?109:0;}
    }
    public static class Clock {
        public static long currentTimeMillis(){event("now");return s.now;}
    }
    public static class Client {
        public Local player=s.missing?null:new Local();
        public Level level=s.noLevel?null:new Level();
    }
    public static class Entity {}
    public static class Local extends Entity {}
    public static class Level {
        public boolean isLoaded(BlockPos pos){event("loaded="+at(pos));return pos.getX()<s.loaded;}
    }
    public static class Registration {
        public static final Registration IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl=new Registration();
        public final Events lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII=new Events();
    }
    public static class Events {
        public void a(Object object){check(object==walker,"register");event("register");}
        public boolean b(Object object){check(object==walker,"unregister");event("unregister");return true;}
    }
    public static class Out {
        public static void g(String msg){event("walker="+msg);}
    }
    public static class Solving {
        public static final Solving IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI=new Solving();
        public BlockPos a(Entity e){event("landing");return s.badEntity?null:GOAL;}
        public List<Node> a(Object target,boolean debug){
            event("solve="+at((BlockPos)target)+"/"+debug);
            solves++;
            if(s.found<0)return null;
            var answer=new ArrayList<Node>();
            for(int i=0;i<s.found;i++)answer.add(new Node(i));
            return List.copyOf(answer);
        }
    }
    public static class AccessCheck {
        public static final AccessCheck IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI=new AccessCheck();
        public boolean a(BlockPos pos,boolean debug){event("reachable="+at(pos)+"/"+debug);return s.success;}
    }
    public static class Convert {
        public static final Convert IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI=new Convert();
        public BlockPos f(Vec3 input){event("to-block="+input);return BlockPos.containing(input);}
        public static ArrayList<Vec3> a(Convert self,Vec3 from,Vec3 end,double d1,double d2,int mask,Object marker){
            check(self==IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI&&mask==12&&marker==null&&d1==0&&d2==0,"interpolation");
            event("interpolate="+from+"/"+end);
            return new ArrayList<>(List.of(from,end));
        }
    }
    public static class Feet {
        public static Vec3 w(){event("feet");return BEGIN;}
    }
    public static class Eyes {
        public static Vec3 a(Entity e){event("origin="+(e!=null));return s.missingAtDrain&&job!=null?AIM:BEGIN;}
    }
    public static class Hold {
        public static final Hold IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI=new Hold();
        public DwarvenDispatchProbe.Timer g(){event("sneak-time");return new DwarvenDispatchProbe.Timer("sneak",s.late?299:300);}
    }
    public static class Keys {
        public static final Keys IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI=new Keys();
        public boolean a(String key){event("key="+key);return s.heldSneak;}
        public void r(){event("release");}
    }
    public static class Other {
        public static final Other IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI=new Other();
        public void h(){event("release-aim");}
        public void j(){event("release-walk");}
    }
    public static class Job {
        final Runnable task;
        public Job(Runnable task){event("new-thread");this.task=task;}
        public void start(){event("enqueue");check(job==null,"two workers");job=this;launches++;}
    }
    public enum Action { NORMAL,lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII }
    public record Node(int n){
        public BlockPos a(){event("node="+n);return new BlockPos(n,65,6);}
        public Action c(){event("action="+n);return n==s.loaded?Action.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII:Action.NORMAL;}
    }
    public record Snapshot(BlockPos block,Vec3 from,Integer first,Integer second){
        public Snapshot {event("snapshot="+at(block)+"/"+from+"/"+first+"/"+second);}
    }
    public static class Arrival {
        public boolean a(Node node,Vec3 pos){event("in-range="+node.n+"/"+pos);return s.rechase&&node.n<2;}
    }
    public static class Recovery {
        final Function0<?> resume,clear;
        public Recovery(DwarvenDispatchProbe.Zone zone,Function0<?> resume,String reason,int a,int b,long l,int c,
                        Function0<?> clear,int mask,DefaultConstructorMarker marker){
            check(marker==null&&a==0&&b==0&&c==0&&l==0,"recovery defaults");
            event("recovery="+zone.ordinal()+"/"+reason+"/"+mask);
            this.resume=resume;this.clear=clear;
        }
    }
    public static class Handle {}
    public static class Recoveries {
        public Handle a(Recovery request){event("store");recovery=request;return new Handle();}
    }
    public static class Host extends DwarvenDispatchProbe.Host {
        public BlockPos lIIIIIllllIlIllIllIIIlIlIlIlllIIlIIIIIIIIlIlIllIlIIlIIIIlIIIIlIIIIIIIllIlIIIIIlllIIIl;
        public DwarvenDispatchProbe.State lIllllIIIlIllIIIllllIIIlIIIlllIIlllIIllllIIlllIlllIIlIIIllIlllIllIlllIlIIIIIlIIIIIIll;
        public long llIIIIlIlIllIllIllIIIlIllIIlIIlIIllIlIlIIIllIllIlIIllIllIIlIIIIllIIIIllIIIIIIIIlIllII;
        public int IlIllIIlllIIlIlIIIlllIlIlllIIlIlIIlIlllIIIllllIlIllIIlIlIlIIIIIIIllIlIIlIllIIlllIIllI;
        public static List<String> lIlIllIIlIlIIIIlIIIllIIIIIIlIIlIIlIlIIllIIllllllIlIIIIIlllllIlIlIIIllIlIlIIlllllIllII=List.of("Goblin Slayer","Glacite Walker Slayer");
        public Recoveries ae(){event("recovery-access");return new Recoveries();}
        public void b(DwarvenDispatchProbe.State state){event("resume-state="+state.ordinal());}
        public void bB(){event("clear-state");}
    }
    static final Map<String,Class<?>> SHAPES=Map.ofEntries(
        Map.entry("java/lang/Thread",Job.class),Map.entry(MC+"client/Minecraft",Client.class),
        Map.entry(MC+"client/multiplayer/ClientLevel",Level.class),Map.entry(MC+"client/player/LocalPlayer",Local.class),
        Map.entry(MC+"world/entity/Entity",Entity.class),Map.entry(C+"llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll",Registration.class),
        Map.entry(C+"events/impl/base/IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI",Events.class),Map.entry(P+"IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI",Out.class),
        Map.entry(PF+"IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI",Solving.class),Map.entry(PF+"IlIllIIllIIIlllIlIIlIlIIIIIIlIIlIIlllIIIlIllIllllIlIIlIIlllIIIllIllIllIIlIIIlllllIllI",AccessCheck.class),Map.entry(U+"lIIlIIlllIllIlIIIlIlIIlIlIIllllIIIIlIlIllIlllllllIIllIlllIIllIllIlIlIIllIllIlIIllIlII",Convert.class),
        Map.entry(P+"IllIIlIIIIlIIIlIlIlllllIIIIlllllIlIllIllIIllIIlllIllllIIIlIIIllIIlIIIIllIlIlIIIlllIll",Feet.class),Map.entry(P+"IIlllIlIIIlllllllIIlllllIIIlIIllIIlllIlllllIIlIllllIIlllIIllllIIlIlIllllIllIlllllIlll",Eyes.class),Map.entry(P+"llllIllIIlllIllIIlllIllIIIIlIlIIIIIllIIIlIlllIIllIIllllllIlIlllIIIllIlIIlIlIIllIIIIll",Hold.class),
        Map.entry(P+"llIIlllIIllIlllllllIllIlIIIIllllllIlIlIIllllllIllllIIIIlIIIlllllIlllIlIIlIlIllIIIlIIl",Keys.class),Map.entry(P+"lllIlIIllIlIIIIIllllIllIlllllIlIIIIIIlIlIllIIlIIlllIllIlllllIIIIIIlIIIIIlIllllIlllIll",Other.class),Map.entry(PF+"llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll",Other.class),
        Map.entry(U+"lIIllIIIlllIIIlIIIIllllllIIlllIIllllIIIllllllllIIlIIIlllIllllIlllIllIIIIIIllIIIlllIlI",DwarvenDispatchProbe.Timer.class),Map.entry(W+"$llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll",Snapshot.class),
        Map.entry(PF+"IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI$IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll",Node.class),Map.entry(PF+"IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI$llIIlllIIllIlllllllIllIlIIIIllllllIlIlIIllllllIllllIIIIlIIIlllllIlllIlIIlIlIllIIIlIIl",Action.class));
    static final Map<String,String> FIELDS=Map.ofEntries(
        Map.entry("IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl","idle"),Map.entry("lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI","reached"),Map.entry("IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll","debug"),Map.entry("IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI","aim"),
        Map.entry("lIlIIIlIlIllllIlIIllIIllIIIIllllIIlIIlllIlIIIlIIlIIIlllIlIllIIlIllllIIIlIlIllIIllIlll","generation"),Map.entry("IlIIlllIllIIlIlllIlIIlIIlIIIlllIIIllIlIllllllIlllIIIIIIlIlIIIIllIIlllIIlIlIIIIlllllII","snapshot"),Map.entry("IIllIlIlIlIIlIIIlIIIIlIlIllllIlIlIIIIlIIlIIlIIlllIllllllIlIIIlIllIllIlllIlIllIllIllIl","sneak"),
        Map.entry("IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII","stopped"),Map.entry("llIllIllIllllllIllIlIIIlIllIIlIlIllIllIllIIIllIIlIlIIIllllllllIllIlllllIlIIlIlIlllllI","route"),Map.entry("llIIlIIIlIlIlIIIllIlIlllllllllIllIlIlIIIlIlIllIllIIIllIIlllllIIllIlIIlIllllIlIllIlllI","following"),
        Map.entry("IIllIlIIIIlIllllllllllIlIIllIIIIllIlIllIlllIIlIIlIIIIIlIlIIlIlIIlIllIllIIIIIllllIlIIl","running"),Map.entry("llIIllIIllIlIIlIIllllIlIlIIllIlIIIlIIlIIIIlIIIIllIllllIIlIIlllIllIllIlIllIIlllIlIlIlI","guard"),Map.entry("lIlIIllIIIIIIIIlIllIllIllIIIlIlllIlIlIllIlIIlllIllIIIllllllIlIlIIlIIIllIIIlIIlIIIIlll","client"),
        Map.entry("lIIIIIIlllIlllllIlllIllIIIlIlllIllIlIllIIIlllIlIllIlIllllllIIlIIlIlllIIIlIIIlIIlIlIIl","cursor"),Map.entry("lllIlIIIIIllIIIIlllIlllIIIlllIllllIIIlIIlIlIIlllIIIIIlIllIlIlIlllIlIIlllIIlIlIIlllIlI","count"),Map.entry("IIllllIllllIIIIllIIlIllIIlIllIlIlllIlIlIlIIIllIllIllIllIlIIIlllIlllIlIllllIlIIlIIllll","paused"),
        Map.entry("IllIlllIlIIlIlIllIlllIlIlIIIIIIIllllllIIIIIllIIIlIlIllllIlllIllIllllIllllIlllllIllIIl","firstTimer"),Map.entry("IlIlIlIIIIIlIllllllIllIIIIllIlIIlIIIlllllIllIIlIIlIIIllIlIlIIllIlIIllIIllllIlIIllIlIl","secondTimer"),Map.entry("lIIlIlIlIllIlIIIlllIllllIllIIlllllIlIlIIlIIlIIlIIlllIlllIIllIIlllIIIIIlIIIIIlIlllllIl","limit"));

    final Class<?> executor,commission;
    final Method tick,offer,bridge,start,mask,stop;
    static final Remapper WALK_MAP=new Remapper(ASM9){
        @Override public String map(String owner){
            Class<?> type=SHAPES.get(owner);
            return type==null?owner:type.getName().replace('.','/');
        }
        @Override public String mapFieldName(String owner,String name,String type){
            return W.equals(owner)?FIELDS.getOrDefault(name,name):name;
        }
    };
    static final Remapper MACRO_MAP=new Remapper(ASM9){
        @Override public String map(String owner){
            if(owner.equals(C+"IllllllIllIIIllIllIIlIIIllIllIlIlIlIllllllllIIlllIllllIllIlIIIIlIIlIIIlIIlIlIIlIIIIlI")||owner.equals(ACCESS))return ACCESS;
            if(owner.equals(W))return W;
            Class<?> type=switch(owner){
                case "java/lang/System"->Clock.class;
                case C+"llIIllIlIIIIllIIlIIIlIllIllIllIIIllllIIlIIlIlIllIIllIIlIlIIIllllllllIIIIllIIlIIlIlIll$IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI"->Flag.class;
                case RECOVERY->Recoveries.class;
                case RECOVERY+"$llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll"->Recovery.class;
                case RECOVERY+"$IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll"->Handle.class;
                default->DwarvenDispatchProbe.TYPES.get(owner);
            };
            return type==null?owner:type.getName().replace('.','/');
        }
    };
    Class<?> define(ClassNode subject,Remapper names){
        ClassWriter writer=new ClassWriter(0);
        subject.accept(new ClassRemapper(writer,names));
        byte[] code=writer.toByteArray();
        return defineClass(subject.name.replace('/','.'),code,0,code.length);
    }
    static ClassNode read(JarFile jar,String owner)throws Exception{
        try(var in=jar.getInputStream(jar.getJarEntry(owner+".class"))){
            var node=new ClassNode();
            new ClassReader(in).accept(node,ClassReader.EXPAND_FRAMES|ClassReader.SKIP_DEBUG);
            return node;
        }
    }
    static ClassNode extract(ClassNode original,Set<String> fields,Class<?> parent,String... keys){
        var sliced=WalkArrivalProbe.base(original,fields);
        sliced.superName=parent.getName().replace('.','/');
        for(var op:sliced.methods.getFirst().instructions)if(op instanceof MethodInsnNode call)call.owner=sliced.superName;
        Set<String> included=new LinkedHashSet<>();
        var pending=new ArrayDeque<>(List.of(keys));
        while(!pending.isEmpty()){
            String key=pending.remove();
            if(!included.add(key))continue;
            int i=key.indexOf('(');
            MethodNode m=WalkArrivalProbe.require(original,key.substring(0,i),key.substring(i));
            for(var op:m.instructions){
                if(op instanceof InvokeDynamicInsnNode dyn){
                    for(Object arg:dyn.bsmArgs)if(arg instanceof org.objectweb.asm.Handle handle&&handle.getOwner().equals(original.name)){
                        pending.add(handle.getName()+handle.getDesc());
                    }
                }
                // Preserve the dead NOP and copy the next frame as in DwarvenDispatchProbe.
                if(m.name.equals("aC")&&op.getOpcode()==NOP&&op.getPrevious() instanceof JumpInsnNode j&&j.getOpcode()==GOTO){
                    check(op.getNext()==j.label,"dead NOP");
                    FrameNode f=(FrameNode)j.label.getNext();
                    check(f.type==F_NEW&&f.stack.isEmpty(),"NOP frame");
                    m.instructions.insertBefore(op,new FrameNode(F_NEW,f.local.size(),f.local.toArray(),0,new Object[0]));
                }
            }
            sliced.methods.add(m);
        }
        return sliced;
    }
    static Method get(Class<?> type,String desc){
        for(Method m:type.getDeclaredMethods()){
            if((m.getName()+org.objectweb.asm.Type.getMethodDescriptor(m)).equals(desc)){
                m.setAccessible(true);return m;
            }
        }
        throw new AssertionError(desc);
    }
    // Expose the executor from this same isolated loader with the exact e() descriptor.
    static ClassNode access(ClassNode src){
        ClassNode c=WalkArrivalProbe.base(src,Set.of());
        c.visitField(ACC_STATIC|ACC_PUBLIC,"IllIlllIlIIlIlIllIlllIlIlIIIIIIIllllllIIIIIllIIIlIlIllllIlllIllIllllIllllIlllllIllIIl","L"+ACCESS+";",null,null);
        c.visitField(ACC_PUBLIC,"executor","L"+W+";",null,null);
        var e=c.visitMethod(ACC_PUBLIC,"e","()L"+W+";",null,null);
        e.visitCode();e.visitVarInsn(ALOAD,0);e.visitFieldInsn(GETFIELD,ACCESS,"executor","L"+W+";");
        e.visitInsn(ARETURN);e.visitMaxs(1,1);e.visitEnd();
        return c;
    }
    final Object provider;
    final Field binding;
    CommissionRouteProbe(Path path)throws Exception{
        super(CommissionRouteProbe.class.getClassLoader());
        try(var jar=new JarFile(path.toFile())){
            for(String key:List.of(PENDING,STATE,ZONE,TABLE)){
                byte[] bytes=MethodFixture.bytes(path,key);
                defineClass(key.replace('/','.'),bytes,0,bytes.length);
            }
            var subject=extract(read(jar,W),FIELDS.keySet(),Arrival.class,START,MASK,"d()Z","l()[I","k()V",
                    "j()V","a(Ljava/lang/String;)V","a("+B+")V",WORK,ERR);
            executor=define(subject,WALK_MAP);
            Class<?> access=define(access(read(jar,ACCESS)),WALK_MAP);
            provider=access.getConstructor().newInstance();binding=access.getField("executor");
            access.getField("IllIlllIlIIlIlIllIlllIlIlIIIIIIIllllllIIIIIllIIIlIlIllllIlllIllIllllIllllIlllllIllIIl").set(null,provider);

            var macro=extract(read(jar,Z),Set.of(),Host.class,"aC()V","bp()Z","br()V",DEFAULT,OFFER,ERR,
                    "a(L"+TASK+";)Z","bA()V","a(L"+STATE+";Ljava/lang/String;)V",
                    "e(Ljava/lang/String;)V","b(L"+Z+";L"+STATE+";)Lkotlin/Unit;","k(L"+Z+";)Lkotlin/Unit;");
            commission=define(macro,MACRO_MAP);
            start=get(executor,START);mask=get(executor,MASK);stop=get(executor,"k()V");
            tick=get(commission,"aC()V");offer=get(commission,OFFER);bridge=get(commission,DEFAULT);
        }
    }
    void put(String key,Object value)throws Exception{executor.getField(key).set(walker,value);}
    Object value(String key)throws Exception{return executor.getField(key).get(walker);}
    Host setup(Scene input)throws Exception{
        s=input;DwarvenDispatchProbe.s=s;
        DwarvenDispatchProbe.log.clear();DwarvenDispatchProbe.fault=null;
        job=null;recovery=null;launches=solves=0;
        walker=executor.getConstructor().newInstance();
        binding.set(provider,walker);
        put("idle",true);put("stopped",false);put("running",s.computing);put("reached",true);
        put("client",new Client());put("generation",17);put("guard",s.noGuard?null:new int[]{3});
        put("firstTimer",new DwarvenDispatchProbe.Timer("first",900));put("secondTimer",new DwarvenDispatchProbe.Timer("second",901));
        put("route",List.of(new Node(17)));put("following",s.active);put("aim",BEGIN);put("debug",!s.debug);
        put("sneak",!s.heldSneak);put("paused",true);put("cursor",1);put("count",4);put("limit",51);
        Host h=(Host)commission.getConstructor().newInstance();
        h.lIIIIIllllIlIllIllIIIlIlIlIlllIIlIIIIIIIIlIlIllIlIIlIIIIlIIIIlIIIIIIIllIlIIIIIlllIIIl=s.fresh?null:s.entry==Entry.TICK?DwarvenDispatchProbe.stance(0):GOAL;
        h.lIllllIIIlIllIIIllllIIIlIIIlllIIlllIIllllIIlllIlllIIlIIIllIlllIllIlllIlIIIIIlIIIIIIll=s.before<0?null:DwarvenDispatchProbe.State.values()[s.before];
        h.llIIIIlIlIllIllIllIIIlIllIIlIIlIIllIlIlIIIllIllIlIIllIllIIlIIIIllIIIIllIIIIIIIIlIllII=s.now-s.age;h.IlIllIIlllIIlIlIIIlllIlIlllIIlIlIIlIlllIIIllllIlIllIIlIlIlIIIIIIIllIlIIlIllIIlllIIllI=s.trial;
        h.IIllIIllIllIIlIlIlIllIlIIlIIlIIlIIIIIlIIIIIllIllIIIIIllllIIIlIIllllIIIIllIIllIllIllll=s.slayer?"Goblin Slayer":"Mithril Miner";h.lIIlIIIIIIIIIIlIlllIlIlIIlllIlIllIIIIIlllIlIlIlllIIIlIlllllllllllllllllllIIIllIIIlIIl=s.task?new DwarvenDispatchProbe.Task():null;
        h.lIIIIlIIIIlIIllIlIlIIlIlIlIIlIIlIllIIllllIlIllIllIIllIIIIllllllIlIlIlIIllIIlIIIlIlllI=s.noRoute?null:new DwarvenDispatchProbe.Route(s.noPrimary?null:new DwarvenDispatchProbe.Option(0,0),List.of());
        h.llIlllIlIlllllllIlllIIlllIlIIIllllIIlIlIIIIIIIIlIIIIIIIIlIIllIIIIIIIIlIllllIlllIlllIl=s.previous?DwarvenDispatchProbe.stance(0):null;
        return h;
    }
    record Result(String outcome,String error,int launches,int solves,String route,boolean following,boolean running,
                  boolean idle,int generation,String goal,int state,long time,int attempts,int pending,
                  boolean selected,String last,List<String> banned,List<String> steps){}
    Result run(Scene input)throws Exception{
        Host h=setup(input);
        Object target=switch(s.kind){
            case 0->GOAL;case 1->new Entity();case 2->AIM;case 3->null;case 4->"other";default->throw new AssertionError();
        };
        String result="",error="";
        try{
            Vec3 aim=s.noAim?null:AIM;
            Object outcome=switch(s.entry){
                case TICK->tick.invoke(h);
                case BRIDGE->bridge.invoke(null,h,s.kind==3?null:GOAL,aim,s.mask,null);
                case REQUEST->offer.invoke(h,s.kind==3?null:GOAL,aim);
                case WALK->start.invoke(walker,target,aim,s.debug);
                case WALK_DEFAULT->mask.invoke(null,walker,target,aim,s.debug,s.mask,null);
            };
            result=String.valueOf(outcome);
            if(s.sequence>0){
                long time=s.now;
                long[] offsets=switch(s.sequence){
                    case 1->new long[]{2999,3000,3001,6001,6002,9002,9003,12003,12004,15004};
                    case 2->new long[]{4999,5000};
                    case 3->new long[]{9999,10000};
                    case 4->new long[]{120,250,751};
                    default->throw new AssertionError();
                };
                for(long dt:offsets){
                    s.now=time+dt;
                    if(s.sequence==4&&dt==751)s.success=true;
                    result+="/"+offer.invoke(h,GOAL,aim);
                    event("attempt="+dt+"/"+h.llIIIIlIlIllIllIllIIIlIllIIlIIlIIllIlIlIIIllIllIlIIllIllIIlIIIIllIIIIllIIIIIIIIlIllII+"/"+h.IlIllIIlllIIlIlIIIlllIlIlllIIlIlIIlIlllIIIllllIlIllIIlIlIlIIIIIIIllIlIIlIllIIlllIIllI);
                }
                s.now=time;
                if(s.sequence==4)s.success=false;
            }
            if(job!=null&&s.drain){
                if(s.post==1)stop.invoke(walker);
                if(s.post==2)start.invoke(walker,GOAL.above(),null,s.debug);
                if(s.missingAtDrain)((Client)value("client")).player=null;
                event("run");job.task.run();
            }
            if(recovery!=null&&s.callback!=0){
                Object done=(s.callback==1?recovery.resume:recovery.clear).invoke();
                check(done==Unit.INSTANCE,"callback result");
            }
        }catch(Throwable raw){
            Throwable t=raw instanceof InvocationTargetException?raw.getCause():raw;
            if(t==DwarvenDispatchProbe.fault)error="same/"+t.getClass().getSimpleName();
            else if(t instanceof ClassCastException&&s.noGuard&&s.kind==1&&s.entry==Entry.WALK)error="alternate-entity-cast";
            else throw new AssertionError(s.entry+" "+DwarvenDispatchProbe.log,t);
        }
        check(DwarvenDispatchProbe.fault==null||error.startsWith("same/"),"lost exception");
        String route=value("route")+"/"+value("snapshot")+"/"+value("aim")+"/"+value("debug")+"/"+value("reached")
                +"/"+value("sneak")+"/"+value("cursor")+"/"+value("count")+"/"+value("limit")+"/"+value("paused")+"/"+value("stopped");
        return new Result(result,error,launches,solves,route,(boolean)value("following"),(boolean)value("running"),
                (boolean)value("idle"),(int)value("generation"),at(h.lIIIIIllllIlIllIllIIIlIlIlIlllIIlIIIIIIIIlIlIllIlIIlIIIIlIIIIlIIIIIIIllIlIIIIIlllIIIl),h.lIllllIIIlIllIIIllllIIIlIIIlllIIlllIIllllIIlllIlllIIlIIIllIlllIllIlllIlIIIIIlIIIIIIll==null?-1:h.lIllllIIIlIllIIIllllIIIlIIIlllIIlllIIllllIIlllIlllIIlIIIllIlllIllIlllIlIIIIIlIIIIIIll.ordinal(),h.llIIIIlIlIllIllIllIIIlIllIIlIIlIIllIlIlIIIllIllIlIIllIllIIlIIIIllIIIIllIIIIIIIIlIllII,h.IlIllIIlllIIlIlIIIlllIlIlllIIlIlIIlIlllIIIllllIlIllIIlIlIlIIIIIIIllIlIIlIllIIlllIIllI,
                h.IlIIlIlIIllIllllllIlIIlIIIIIllIIIIIIlIIIIllIIIIlIIlIIIIIlIlllIlIlIlIllIIIIlIIIllIIIIl==null?-1:h.IlIIlIlIIllIllllllIlIIlIIIIIllIIIIIIlIIIIllIIIIlIIlIIIIIlIlllIlIlIlIllIIIIlIIIllIIIIl.ordinal(),h.lIIIIlIIIIlIIllIlIlIIlIlIlIIlIIlIllIIllllIlIllIllIIllIIIIllllllIlIlIlIIllIIlIIIlIlllI!=null,at(h.llIlllIlIlllllllIlllIIlllIlIIIllllIIlIlIIIIIIIIlIIIIIIIIlIIllIIIIIIIIlIllllIlllIlllIl),h.lllIIllIIIlIllIllIlllIIlllIIIIlIIIllIIIlIlIIlIIlIllIlllIIllIlIllllIIlIIIllllIllIlIllI.stream().map(CommissionRouteProbe::at).toList(),
                List.copyOf(DwarvenDispatchProbe.log));
    }

    public record Trace(int cases,String sha256,int ticks,int started,int solved,int installed,int retries,
                        int banned,int recovery,int propagated,int alternateCasts){}
    static class Matrix {
        final CommissionRouteProbe reference,candidate;
        final MessageDigest digest=MessageDigest.getInstance("SHA-256");
        final Map<String,Integer> groups=new TreeMap<>(),divergences=new TreeMap<>();
        int cases,ticks,started,solved,installed,retries,banned,recoveries,propagated,alternateCasts,changes;
        Matrix(Path a,Path b)throws Exception{
            reference=new CommissionRouteProbe(a);
            candidate=b==null?null:new CommissionRouteProbe(b);
        }
        Result test(String group,Scene in)throws Exception{
            Result a=reference.run(in);
            if(candidate!=null){
                Result b=candidate.run(in);
                if(!a.equals(b)){
                    if(!divergences.containsKey(group)){
                        System.out.println("first "+group+" "+in.entry+" age="+in.age+" state="+in.state+" attempt="+in.trial+
                                " alt="+in.alt+" nullGuard="+in.noGuard+" expected="+a.outcome+"/"+a.attempts+"/"+a.launches+
                                " actual="+b.outcome+"/"+b.attempts+"/"+b.launches);
                        if(changes<3)System.out.println("detail "+a+" vs "+b);
                    }
                    changes++;divergences.merge(group,1,Integer::sum);
                }
            }
            if(in.entry==Entry.TICK)ticks++;
            started+=a.launches;solved+=a.solves;
            if(a.solves>0&&a.following&&!a.running&&a.route.startsWith("[Node[n=0]"))installed++;
            retries+=(int)a.steps.stream().filter(v->v.equals("travel=15/2000")).count();
            banned+=a.banned.size();
            if(a.steps.contains("store"))recoveries++;
            if(a.error.startsWith("same/"))propagated++;
            if(a.error.equals("alternate-entity-cast"))alternateCasts++;
            cases++;
            groups.merge(group,1,Integer::sum);
            digest.update((cases+"/"+group+"/"+in.entry+"/"+a+"\n").getBytes(StandardCharsets.UTF_8));
            return a;
        }
        void witnesses()throws Exception{
            Scene s=new Scene(Entry.REQUEST);s.success=false;s.age=s.now;
            Result r=test("first-rejection",s);
            check(r.outcome.equals("false")&&r.time==s.now&&r.attempts==0&&r.banned.isEmpty(),r);
            s=new Scene(Entry.REQUEST);s.age=5000;s.success=false;
            r=test("unreachable",s);
            check(!r.selected&&r.banned.equals(List.of(at(DwarvenDispatchProbe.point(0))))&&r.time==0,r);
            s=new Scene(Entry.TICK);
            r=test("tick-success",s);
            check(r.launches==1&&r.solves==1&&r.following&&!r.running&&!r.idle&&r.time==0&&r.generation==18,r);
            s.success=false;s.age=4999;
            r=test("tick-wait",s);
            check(r.launches==0&&r.selected&&r.banned.isEmpty(),r);
            s.age=5000;
            r=test("tick-blacklist",s);
            check(r.banned.size()==1&&!r.selected,r);
            s=new Scene(Entry.REQUEST);s.slayer=true;s.success=false;s.fresh=true;s.sequence=1;s.callback=1;
            r=test("four-retries",s);
            check(r.steps.stream().filter("travel=15/2000"::equals).count()==4&&r.attempts==4
                    &&r.steps.contains("resume-state=22")&&r.steps.contains("store"),r);
            s=new Scene(Entry.REQUEST);s.fresh=true;s.success=false;s.sequence=2;
            r=test("ore-deadline",s);check(r.banned.size()==1,r);
            s.state=32;s.sequence=3;s.callback=2;
            r=test("other-deadline",s);check(r.steps.contains("clear-state"),r);
            s.sequence=4;s.callback=0;
            r=test("retry-success",s);check(r.outcome.equals("false/false/false/true")&&r.time==0&&r.following,r);
            s=new Scene(Entry.WALK);s.post=2;
            r=test("older-worker",s);check(!r.following&&!r.running&&r.generation==19,r);
            s=new Scene(Entry.WALK_DEFAULT);s.noGuard=true;
            r=test("guard-default",s);check(r.steps.isEmpty()&&r.outcome.equals("false"),r);
            s=new Scene(Entry.WALK);s.noGuard=true;s.kind=1;
            r=test("guard-direct",s);check(r.error.equals("alternate-entity-cast"),r);
        }
        void retries()throws Exception{
            for(Entry mode:List.of(Entry.REQUEST,Entry.TICK))for(int state:new int[]{22,32}){
                if(mode==Entry.TICK&&state==32)continue;
                for(long age:new long[]{-1,0,1,2999,3000,3001,4999,5000,5001,9999,10000,10001,42000,300000})
                    for(int flags=0;flags<128;flags++){
                        Scene s=new Scene(mode);s.state=state;s.before=state;s.age=age;s.success=false;
                        s.slayer=(flags&1)!=0;s.task=(flags&2)==0;
                        s.trial=(flags>>2)&7;s.callback=1+((flags>>5)&1);s.adaptive=(flags&64)==0;
                        test("timeout",s);
                    }
            }
            for(int flags=0;flags<256;flags++){
                Scene s=new Scene(Entry.REQUEST);
                s.before=(flags&1)!=0?32:22;s.slayer=(flags&2)!=0;s.fresh=(flags&4)!=0;s.success=(flags&8)!=0;
                s.noRoute=(flags&16)!=0;s.noPrimary=(flags&32)!=0;s.alt=(flags&64)!=0;s.task=(flags&128)==0;
                test("state-change",s);
            }
        }
        void starts()throws Exception{
            for(Entry e:List.of(Entry.BRIDGE,Entry.WALK_DEFAULT))
                for(int mask=-4;mask<32;mask++)for(int flags=0;flags<32;flags++){
                    Scene s=new Scene(e);s.mask=mask;s.debug=true;
                    s.noGuard=(flags&1)!=0;s.secondGuard=(flags&2)!=0;s.success=(flags&4)!=0;
                    s.kind=(flags>>3)&3;
                    test("default",s);
                }
            for(int k=0;k<5;k++)for(int flags=0;flags<256;flags++){
                Scene s=new Scene(Entry.WALK);
                s.kind=k;s.noGuard=(flags&1)!=0;s.success=(flags&2)!=0;s.debug=(flags&4)!=0;
                s.badEntity=(flags&8)!=0;s.noAim=(flags&16)!=0;s.missing=(flags&32)!=0;
                s.heldSneak=(flags&64)!=0;s.late=(flags&128)!=0;
                test("start",s);
            }
            for(int result:new int[]{-1,0,1,2,4,7})for(int post=0;post<3;post++)for(int flags=0;flags<128;flags++){
                Scene s=new Scene(Entry.TICK);
                s.post=post;s.found=result;s.active=result!=0&&(flags&1)!=0;s.rechase=(flags&2)!=0;
                s.loaded=(flags>>2)&3;s.noLevel=(flags&16)!=0;s.missingAtDrain=(flags&32)!=0;s.debug=(flags&64)!=0;
                test("worker",s);
            }
            for(Entry e:Entry.values())for(int flags=0;flags<128;flags++){
                Scene s=new Scene(e);
                s.alt=(flags&1)!=0;s.noGuard=(flags&2)!=0;s.task=(flags&4)!=0;s.computing=(flags&8)!=0;
                s.missing=(flags&16)!=0;s.drain=(flags&32)!=0;s.previous=(flags&64)!=0;
                test("guards",s);
            }
        }
        void failures()throws Exception{
            for(int variant=0;variant<7;variant++){
                Scene s=new Scene(variant==6?Entry.WALK:Entry.TICK);
                s.success=variant==0||variant>=5;s.slayer=variant>=2&&variant<=4;
                s.trial=variant==2?3:4;s.callback=variant==3?1:2;s.found=variant==5?-1:3;
                s.active=variant==6;s.rechase=true;s.debug=true;
                int count=test("baseline",s).steps.size();
                for(int i=1;i<=count;i++)for(int type=0;type<2;type++){
                    s.fail=i;s.injectedOther=type!=0;
                    Result r=test("injected",s);
                    check(r.error.startsWith("same/"),r);
                }
            }
        }
        void sample(long seed,String group)throws Exception{
            Random rng=new Random(seed);
            for(int i=0;i<1024;i++){
                Scene s=new Scene(rng.nextBoolean()?Entry.TICK:Entry.REQUEST);
                s.slayer=rng.nextBoolean();s.trial=rng.nextInt(7);s.success=rng.nextBoolean();
                s.age=rng.nextLong(14001);s.active=rng.nextBoolean();s.post=rng.nextInt(3);
                s.found=1+rng.nextInt(9);s.loaded=rng.nextInt(10);s.rechase=rng.nextBoolean();
                s.callback=rng.nextInt(3);s.previous=rng.nextBoolean();s.adaptive=rng.nextBoolean();
                s.heldSneak=rng.nextBoolean();s.late=rng.nextBoolean();s.noAim=rng.nextBoolean();
                test(group,s);
            }
        }
        Trace all()throws Exception{
            witnesses();retries();starts();failures();
            sample(0x434f4d4d4954L,"seed");sample(0x534c41594552L,"holdout");
            Trace t=new Trace(cases,HexFormat.of().formatHex(digest.digest()),ticks,started,solved,installed,retries,banned,recoveries,propagated,alternateCasts);
            System.out.println(t+" differences="+changes+" byGroup="+divergences+" groups="+groups);
            check(changes==0,"route differences "+changes);
            return t;
        }
    }
    public static Trace compare(Path a,Path b)throws Exception{return new Matrix(a,b).all();}
    public static void main(String[] args)throws Exception{
        var result=compare(Path.of(args[0]),Path.of(args[1]));
        System.out.println("PASS "+result.cases()+" Commission route cases");
    }
}
