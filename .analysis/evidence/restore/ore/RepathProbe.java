import java.lang.reflect.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.Path;
import java.security.MessageDigest;
import java.util.*;
import java.util.concurrent.*;
import java.util.jar.JarFile;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import net.minecraft.core.BlockPos;
import net.minecraft.world.phys.Vec3;
import org.objectweb.asm.*;
import org.objectweb.asm.commons.ClassRemapper;
import org.objectweb.asm.commons.Remapper;
import org.objectweb.asm.tree.*;

/**
 * Follow the jam detector into the original asynchronous replan and candidate adoption.
 * Player state, timer readings, terrain, ray tests, action keys and solver output are controlled.
 * The real callback is submitted to a worker after deterministic intervening state changes.
 */
public final class RepathProbe {
    static final String C="me/octo/client/",U=C+"utils/",P=U+"player/",R=P+"pathfinder/";
    static final String ROOT=C+"IIIIIllIIlIIlllIIllllllIllIlIlIllllllllIIIIlIlIIIIlIlIlIlIllIlIIIIIIlllIIIIllIlllIlll", MATH=U+"IlIIIllIllIIIIIIIIllIIIIIlIlIIIlIllIlllIlIlIlIIIllIlIIIlIIlIlIllIllIIlllIlllIllllIlIl", SOLVER=R+"IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI";
    static final String NODE=SOLVER+"$IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll", ACTION=SOLVER+"$llIIlllIIllIlllllllIllIlIIIIllllllIlIlIIllllllIllllIIIIlIIIlllllIlllIlIIlIlIllIIIlIIl";
    static final String SELF="L"+ROOT+";", V="Lnet/minecraft/world/phys/Vec3;", B="Lnet/minecraft/core/BlockPos;";
    static final String E="Lnet/minecraft/world/entity/Entity;", L="Ljava/util/List;", O="Ljava/lang/Object;";
    static final String UNIT="Lkotlin/Unit;", LAUNCH="("+E+L+V+"ZZ)Z";
    static final String[] PARTS={
        "a("+L+"I"+V+")D","d(Z)V","a"+LAUNCH,"a("+SELF+E+L+V+"ZZI"+O+")Z","a("+E+L+V+")V",
        "a(I"+SELF+B+B+"DZ)"+UNIT,"b("+L+V+")I","a("+V+V+V+")D","b("+V+V+V+")D","f()D",
        "a("+L+"I"+L+"I)Z","a("+SELF+B+B+"DI"+O+")Z","a("+B+B+"D)Z","g()V","a(I)V",
        "a(Ljava/lang/Throwable;)Ljava/lang/Throwable;","v()V","w()V","t()V","s()V"
    };
    static final Map<String,Class<?>> TYPES=Map.ofEntries(
            Map.entry(C+"IllIllllIlIllIIIlIlIlIllllllllIlIlIIllIIIIIllllIIlllIllIlIlIIIIIlIlllIlllIllIIlllllll",Guard.class),Map.entry(U+"lIIllIIIlllIIIlIIIIllllllIIlllIIllllIIIllllllllIIlIIIlllIllllIlllIllIIIIIIllIIIlllIlI",Timer.class),Map.entry(U+"IIIlIIIIlIlIIllIIIIIlIlllIIIIlllIllllIllllIllllIIllllIlIIIlIlIIIIIIlllIIIlllIllIIIlII",Queue.class),
            Map.entry(P+"IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI",Message.class),Map.entry(P+"IIlllIlIIIlllllllIIlllllIIIlIIllIIlllIlllllIIlIllllIIlllIIllllIIlIlIllllIllIlllllIlll",Position.class),Map.entry(U+"lIllIIlIlIlIlllllIlIIIIlIIlllllllIlllIllIIIlllIIlIIlIllllllllIlIlIlllIlIIIIllIlIIIllI",Center.class),
            Map.entry("net/minecraft/client/Minecraft",Client.class),
            Map.entry("net/minecraft/client/player/LocalPlayer",Player.class),
            Map.entry("net/minecraft/world/entity/Entity",Entity.class),
            Map.entry(R+"llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll",Rotation.class),Map.entry(P+"llIIlllIIllIlllllllIllIlIIIIllllllIlIlIIllllllIllllIIIIlIIIlllllIlllIlIIlIlIllIIIlIIl",Keys.class),
            Map.entry(SOLVER,Solver.class),Map.entry(NODE,Node.class),Map.entry(ACTION,Action.class));
    static final Map<String,String> FIELDS=Map.ofEntries(
            Map.entry("IlIlIlIIIIIlIllllllIllIIIIllIlIIlIIIlllllIllIIlIIlIIIllIlIlIIllIlIIllIIllllIlIIllIlIl","interrupt"),Map.entry("IllIlllIlIIlIlIllIlllIlIlIIIIIIIllllllIIIIIllIIIlIlIllllIlllIllIllllIllllIlllllIllIIl","deferred"),
            Map.entry("IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl","idle"),Map.entry("IIllllIllllIIIIllIIlIllIIlIllIlIlllIlIlIlIIIllIllIllIllIlIIIlllIlllIlIllllIlIIlIIllll","busy"),Map.entry("llIIllIIllIlIIlIIllllIlIlIIllIlIIIlIIlIIIIlIIIIllIllllIIlIIlllIllIllIlIllIIlllIlIlIlI","pending"),Map.entry("IllIIlllIIIlllllIlIIIllllIllIIlIIIIIlIIIIIIlIlllllllIIIlllIIllllIlIlIlIIlIlIIlllIllll","nextGoal"),
            Map.entry("lllllIllllIlIIIIIIlllIIllllllIlIlIIlIIllIIlllllIIlIIIIIIlllllIIllllllllIIIlllIlllllll","nextIndex"),Map.entry("llllllIIIlIlIIIllllIIIIllIIlIlIlIIIlIIlIlIIIlllIlIllIlllIIllIlIIIIIllIlIlIlIlllllllIl","sampleA"),Map.entry("lIIIIIllIllIllIllllIIlllIlIlllIIIlIllIlIlIIIIIIIIlIIllllIIIIIIIllIlIlIIIlIlIllIllIlll","sampleB"),
            Map.entry("IIllIllIlllIlllIIllIlIIlllIlIIlIIIIIIIlIllIlIlIlIIIlIIIlllIIIIlIllIlIlIlllIIIllIllIll","previous"),Map.entry("IlllllIllIlIIlIllllIlIlIIlIIllIlIIlIIllIlllllllllIlIIlIIlIlIlIIIllIlIllllIIIlIIlllIIl","jams"),Map.entry("IIllIlIlIIIIIIIIIlIlIlIIllllIIlllIlllIlIIIlIllIIIIIlllIIIlllIIIIllIlIlllIlIIllIIIlIlI","keys"),
            Map.entry("IIllllIllIlIIIIIllIIllIlllIIlIIIIlIllIIlllllIIlllIIIllIlllIIlIlIIlIIlIIIlIIlllIlIIIII","shortcut"),Map.entry("lIIIIlllllIlIllIllllllllllllIIllIllIIlllllIlIIIlIlIIIIIIlIIllIIIIIlIIIllIIIIlIIlIIlII","retry"),Map.entry("lIllllIlllIIllIllllllIIIIIIIIIIllIIlllIIIlllIIlIIIIllIIllIIllIIllIIIIlllIIIlIlllIlIlI","sight"),Map.entry("lIlIllIlIlIIlIllIlllllIlIllIlIIllIlIIIIlllIIIIlIIIIIlllIIIlIIIIlIIIIllllllIIIIllIIllI","jam"),
            Map.entry("IIIlllIIlIIIIlIIIIIllIIIIlllIllIlIIIlllIlIlllllllllIlIIIllIIlIIlllIlIlllIllIllIIIIIII","shortMs"),Map.entry("llIllIIIlllIlIIIIlIlIIlIlIllllIlIlllIIlllllIlIllllIIllIIllllIIIllIIIlIIlIIlllIlllllIl","retryMs"),Map.entry("IIIlIIllIIlIlIlIlllIIIIlIlIIIIlIllllllIIlllIllIlllIlIllIIllllIIIllllIIlIlIllIIIIllIll","jamMs"),
            Map.entry("lIlIIIlIlIllllIlIIllIIllIIIIllllIIlIIlllIlIIIlIIlIIIlllIlIllIIlIllllIIIlIlIllIIllIlll","starting"),Map.entry("llIIlIIIlIlIlIIIllIlIlllllllllIllIlIlIIIlIlIllIllIIIllIIlllllIIllIlIIlIllllIlIllIlllI","active"),Map.entry("IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI","route"),
            Map.entry("IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII","goal"),Map.entry("lIIIllIlIIIlllIIllIIlllIIIlIIIllIIlIlllllllllIIIIIIllllllIllIllIIlIIIIIllIIIllIIIIlIl","motion"),Map.entry("IIllIlIIIIlIllllllllllIlIIllIIIIllIlIllIlllIIlIIlIIIIIlIlIIlIlIIlIllIllIIIIIllllIlIIl","generation"),
            Map.entry("IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll","index"),Map.entry("IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl","failed"),Map.entry("lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI","mc"),
            Map.entry("IIIlIIIIIlIllIIllIlIIllIIllIlllIllIIIllIlIlIlIIIIIllIIIIlIlllIIIIIllIIlIIlIllIllIIIll","travel"),Map.entry("IIIlllIIIIlIIllIlIIIllIIIllllllIIIIIIlIIIlllllIIIlllllIIIIIlIIlIIlIIIIIIIIlIlllIIlIlI","lateral"),Map.entry("lIIlllIlIIlIIIllIllllllIIIIIIllIIllIIIIIllIllIllllllIIlIIlIIIlllIIIIIlIIllIlIIIIIIIlI","last"),
            Map.entry("lIlllllIIIIlllllIlIIIIIIIllllIlIllIllIIlIIIIIIIIIlIlIIIlIIlIlIIIlIlllIllIIllIllIllllI","lastXZ"),Map.entry("lllIlIIIIIllIIIIlllIlllIIIlllIllllIIIlIIlIlIIlllIIIIIlIllIlIlIlllIlIIlllIIlIlIIlllIlI","debug"),Map.entry("IIllIlIlIlIIlIIIlIIIIlIlIllllIlIlIIIIlIIlIIlIIlllIllllllIlIIIlIllIllIlllIlIllIllIllIl","prepared"),
            Map.entry("lIIlIlIlIllIlIIIlllIllllIllIIlllllIlIlIIlIIlIIlIIlllIlllIIllIIlllIIIIIlIIIIIlIlllllIl","skip"),Map.entry("lIIIIIlIlIIIIIIlIIlIIIlIlIIIllIlIIlIlIlllIllIllIIIlIlIllIlIlIlIIIIIIIIIllIIIlIIIIllII","clearance"),Map.entry("lIIIIlIIIIlIIllIlIlIIlIlIlIIlIIlIllIIllllIlIllIllIIllIIIIllllllIlIlIlIIllIIlIIIlIlllI","limit"),
            Map.entry("IIlllllIlIIlIllIllllIlIIlIIIlllllIIllIlIlIlIIIIlllIIlllIllIllIIIIIllllIIIIllllIIlIlII","ahead"),Map.entry("IIlllllIlIlIIIIIlIIlllllIIIIllIlIIIIllIIllIIIIllIIIIIIIIlllIllIllIlIllIIlllIlllIlIlll","cacheIndex"),Map.entry("lIllIIllIlllIlIlllIllIlIlIIIllllllllllIlllIllIlIIlIIlllIlIIlllIlIIIlllIIllIIllIllIlII","cache"),
            Map.entry("IllIllIIllIIIIlIIlIlIIlIllIIIlIIlllIlIllIIlIlIIlllllIIIlIlIlIllIIIIIIlIlIIIIlllIllllI","improvement"),Map.entry("lIlIIIIIlIlIIIllIIIIlIlIllllllllllIIIIIIIIIIllIIlIlIIIlllIllIIlIIIlllIlIlIlIlllllIlII","tolerance"),Map.entry("llIlllIlIIllIlIllIIIIIIlllllIlIlIllIlIllIIIlIIIIIlIllIlIllIIIlllIllIlIIIllIllIIlIlllI","slack"));
    static final Remapper LABELS=new Remapper(Opcodes.ASM9) {
        @Override public String map(String owner){
            Class<?> cls=TYPES.get(owner);
            return cls==null?owner:cls.getName().replace('.','/');
        }
        @Override public String mapFieldName(String owner,String name,String type){
            if(owner.equals(ROOT))return FIELDS.getOrDefault(name,name);
            if(owner.equals(ACTION)){
                if(name.equals("lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII"))return "SECOND";
                if(name.equals("IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl"))return "FIRST";
            }
            if((owner.equals(MATH)||owner.equals(U+"IIIlIIIIlIlIIllIIIIIlIlllIIIIlllIllllIllllIllllIIllllIlIIIlIlIIIIIIlllIIIlllIllIIIlII"))&&name.equals("IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl"))return "INSTANCE";
            if((owner.equals(SOLVER)||owner.equals(U+"lIllIIlIlIlIlllllIlIIIIlIIlllllllIlllIllIIIlllIIlIIlIllllllllIlIlIlllIlIIIIllIlIIIllI")||owner.equals(P+"llIIlllIIllIlllllllIllIlIIIIllllllIlIlIIllllllIllllIIIIlIIIlllllIlllIlIIlIlIllIIIlIIl")||owner.equals(R+"llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll"))&&name.equals("IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI"))return "INSTANCE";
            return name;
        }
    };
    static String pt(Vec3 p){
        if(p==null)return "-";
        return Double.toHexString(p.x)+","+Double.toHexString(p.y)+","+Double.toHexString(p.z);
    }
    static String bp(BlockPos p){return p==null?"-":Long.toString(p.asLong());}
    static void check(boolean ok,Object reason){if(!ok)throw new AssertionError(reason);}
    enum Entry { SCORE, RESET, SHIFT, THRESHOLD, PREFIX, LAUNCH, DEFAULT, JAM, WORKER, ADOPT, STOP, DEFER }
    public enum Action { FIRST,SECOND,THIRD,FOURTH }
    static final class Scene {
        Entry mode;
        List<Node> current=List.of(new Node(10,new Vec3(1,0,0),Action.FIRST));
        List<Node> candidate=route(2,Action.FIRST);
        Vec3 from=Vec3.ZERO,now=Vec3.ZERO;
        BlockPos goal=new BlockPos(1,0,0), destination=new BlockPos(4,0,0);
        boolean alternate,reset,forced=true,fixed,noPlayer,noEntity,disabled,stopped,waiting,inFlight;
        boolean paused,ungrounded,blocked=true,predicted,stale,other,quiet;
        int index,mask,jams=5,after,throwAt,collisionMask=255;
        long elapsed=650;
        double limit=.75,supplied=1;
        Scene(Entry mode){this.mode=mode;}
    }
    static List<Node> route(double length,Action action){
        return List.of(new Node(0,Vec3.ZERO,Action.FIRST),new Node(1,new Vec3(length,0,0),action));
    }
    static Scene scene;
    static RuntimeException fault;
    static final List<String> steps=new ArrayList<>();
    static String phase;
    static boolean fired;
    static Function0<Unit> queued;
    static void log(String s){
        steps.add(phase+"/"+s);
        if(steps.size()==scene.throwAt){fired=true;throw fault;}
    }
    static List<Node> observe(List<Node> input,String tag){
        if(input==null)return null;
        return new AbstractList<>() {
            public int size(){log(tag+".size");return input.size();}
            public Node get(int i){log(tag+"["+i+"]");return input.get(i);}
        };
    }
    public record Node(int id,Vec3 pos,Action action){
        public BlockPos a(){log("block="+id);return BlockPos.containing(pos);}
        public Vec3 b(){log("pos="+id);return pos;}
        public Action c(){log("action="+id);return action;}
    }
    public static final class Guard {
        static final int[] ENABLED={1};
        public static int[] l(){log("guard");return scene.alternate?null:ENABLED;}
    }
    public static class Entity {}
    public static final class Player extends Entity {
        public boolean horizontalCollision;
        public Vec3 getDeltaMovement(){log("delta");return Vec3.ZERO;}
        public boolean onGround(){log("ground");return !scene.ungrounded;}
    }
    public static final class Client {public Player player;}
    public static final class Position {
        public static Vec3 a(Entity e){log("player="+(e instanceof Player));return e==null?null:scene.now;}
    }
    public static final class Center {
        public static final Center INSTANCE=new Center();
        public Vec3 g(BlockPos p){log("center="+bp(p));return new Vec3(p.getX()+.5,p.getY()+1.0,p.getZ()+.5);}
    }
    public static final class Message {
        public static void g(String text){log("chat="+text);}
    }
    public record Timer(String id) {
        public void f(){log("reset="+id);}
        public void a(int n){log("offset="+id+"/"+n);}
        public boolean a(Number ms){log("elapsed="+id+"/"+ms);return scene.elapsed>=ms.longValue();}
    }
    public static final class Solver {
        public static final Solver INSTANCE=new Solver();
        public BlockPos a(Entity e){
            log("entity="+(e!=null)+"/lock="+Thread.holdsLock(this));
            return scene.destination;
        }
        public List<Node> a(Object dest,boolean debug){
            log("solve="+bp((BlockPos)dest)+"/"+debug+"/lock="+Thread.holdsLock(this));
            return candidate;
        }
    }
    public static final class Queue {
        public static final Queue INSTANCE=new Queue();
        public Future<?> a(Function0<Unit> task){
            log("queue");
            check(queued==null,"double submit");
            queued=task;
            return new FutureTask<>(task::invoke);
        }
    }
    public static final class Rotation {
        public static final Rotation INSTANCE=new Rotation();
        public void j(){log("clear-aim");}
    }
    public static final class Keys {
        public static final Keys INSTANCE=new Keys();
        public void t(){log("release-keys");}
    }
    public static class Edges {
        public boolean a(int n,double amount){log("predict="+n+"/"+amount);return scene.predicted;}
        public boolean a(Vec3 pos,Node node,Vec3 delta){
            log("visibility="+pt(pos)+"/"+node.id+"/"+pt(delta));
            return (scene.collisionMask&(1<<node.id))!=0;
        }
    }

    private static final class Loader extends ClassLoader {
        Loader(){super(RepathProbe.class.getClassLoader());}
        Class<?> define(ClassNode c){
            ClassWriter writer=new ClassWriter(ClassWriter.COMPUTE_MAXS);
            c.accept(new ClassRemapper(writer,LABELS));
            byte[] data=writer.toByteArray();
            return defineClass(c.name.replace('/','.'),data,0,data.length);
        }
        List<String> names(JarFile jar)throws Exception{
            byte[] raw;
            try(var src=jar.getInputStream(jar.getJarEntry(ACTION+".class"))){raw=src.readAllBytes();}
            var type=defineClass(ACTION.replace('/','.'),raw,0,raw.length);
            List<String> ids=new ArrayList<>();
            for(String name:List.of("IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl","lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII","IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl","lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI")){
                Enum<?> e=(Enum<?>)type.getField(name).get(null);
                check(e.ordinal()==ids.size(),e.ordinal());
                ids.add(e.name());
            }
            return List.copyOf(ids);
        }
    }
    static List<Node> candidate;
    record Result(String value,boolean scheduled,boolean accepted,boolean adopted,String interim,
                  String state,boolean fired,String error,List<String> steps){}
    private static final class Runner {
        final Class<?> type;
        final Map<String,Field> fields=new TreeMap<>();
        final Map<String,Method> methods=new HashMap<>();
        final List<String> actions;
        Object subject;
        Client client;
        List<Node> route;
        Runner(Path archive)throws Exception{
            Loader loader=new Loader();
            try(JarFile jar=new JarFile(archive.toFile())){
                actions=new Loader().names(jar);
                var math=WalkArrivalProbe.read(jar,MATH);
                var dist=WalkArrivalProbe.base(math,Set.of("IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl"));
                for(String name:List.of("a","c"))dist.methods.add(WalkArrivalProbe.require(math,name,"("+V+V+")D"));
                Class<?> geometry=loader.define(dist);
                geometry.getField("INSTANCE").set(null,geometry.getConstructor().newInstance());
                var src=WalkArrivalProbe.read(jar,ROOT);
                var root=WalkArrivalProbe.base(src,FIELDS.keySet());
                root.superName=Edges.class.getName().replace('.','/');
                for(var op:root.methods.getFirst().instructions)if(op instanceof MethodInsnNode call)call.owner=root.superName;
                for(String part:PARTS){
                    int paren=part.indexOf('(');
                    root.methods.add(WalkArrivalProbe.require(src,part.substring(0,paren),part.substring(paren)));
                }
                // Compare the original lambda, a prior anonymous class, or a javac lambda adapter.
                var launch=WalkArrivalProbe.require(src,"a",LAUNCH);
                List<ClassNode> members=new ArrayList<>();
                for(var op:launch.instructions){
                    if(op instanceof InvokeDynamicInsnNode call){
                        for(Object arg:call.bsmArgs)if(arg instanceof Handle h&&h.getOwner().equals(ROOT)){
                            MethodNode body=WalkArrivalProbe.require(src,h.getName(),h.getDesc());
                            if(!root.methods.contains(body))root.methods.add(body);
                        }
                    }
                    if(op instanceof TypeInsnNode alloc&&op.getOpcode()==Opcodes.NEW&&alloc.desc.startsWith(ROOT+"$")){
                        members.add(WalkArrivalProbe.read(jar,alloc.desc));
                    }
                }
                if(!members.isEmpty())root.nestMembers=members.stream().map(m->m.name).toList();
                type=loader.define(root);
                for(ClassNode member:members)loader.define(member);
                for(String name:FIELDS.values())fields.put(name,type.getField(name));
                for(String part:PARTS){
                    int p=part.indexOf('(');
                    String name=part.substring(0,p),desc=LABELS.mapMethodDesc(part.substring(p));
                    for(Method m:type.getDeclaredMethods()){
                        if(m.getName().equals(name)&&org.objectweb.asm.Type.getMethodDescriptor(m).equals(desc)){
                            m.setAccessible(true);methods.put(part,m);
                        }
                    }
                    check(methods.containsKey(part),part);
                }
            }
        }
        void set(String name,Object v)throws ReflectiveOperationException{fields.get(name).set(subject,v);}
        Object get(String name)throws ReflectiveOperationException{return fields.get(name).get(subject);}
        Object call(int idx,Object...args)throws Throwable{
            try{return methods.get(PARTS[idx]).invoke(subject,args);}
            catch(InvocationTargetException e){throw e.getCause();}
        }
        void reset(Scene s)throws Exception{
            steps.clear();phase="call";scene=s;queued=null;fired=false;
            fault=s.other?new IllegalArgumentException("recorded"):new kotlin.NoWhenBranchMatchedException();
            subject=type.getConstructor().newInstance();client=new Client();
            if(!s.noPlayer){client.player=new Player();client.player.horizontalCollision=s.blocked;}
            route=observe(s.current,"old");candidate=observe(s.candidate,"new");
            set("interrupt",true);set("mc",client);set("busy",s.inFlight);set("idle",s.stopped);set("active",!s.disabled);
            set("index",s.index);set("goal",s.goal);set("route",route);
            set("generation",7);set("skip",s.paused);set("starting",s.waiting);
            set("failed",true);set("debug",!s.quiet);set("jams",s.jams);
            set("previous",true);set("sampleA",Vec3.ZERO);set("sampleB",new Vec3(0,1,0));set("keys",new boolean[]{true});
            set("cache",new Vec3(2,2,2));set("cacheIndex",6);set("ahead",4);set("nextIndex",17);
            for(String name:List.of("shortcut","retry","jam","sight","travel","lateral"))set(name,new Timer(name));
            set("shortMs",100L);set("retryMs",450L);set("jamMs",650L);set("limit",6);
            set("motion",1.5);set("improvement",1.25);set("tolerance",.75);set("slack",3.0);set("clearance",.18);
            if(s.mode==Entry.RESET||s.mode==Entry.ADOPT||s.mode==Entry.STOP||s.mode==Entry.DEFER||s.after==-1){
                set("pending",candidate);set("nextGoal",s.destination);
            }
        }
        String state()throws Exception{
            StringBuilder b=new StringBuilder();
            for(String k:List.of("busy","idle","interrupt","deferred","generation","active","failed","previous","prepared","jams","index","ahead",
                     "cacheIndex","nextIndex","sampleA","sampleB","cache","last","lastXZ","goal","nextGoal",
                     "pending","route","keys")){
                Object x=get(k);
                b.append(k).append('=');
                if(x==null)b.append('-');
                else if(x==route)b.append("old");
                else if(x==candidate)b.append("new");
                else if(x instanceof Vec3 v)b.append(pt(v));
                else if(x instanceof BlockPos p)b.append(bp(p));
                else if(x instanceof boolean[] a)b.append(Arrays.toString(a));
                else b.append(x);
                b.append('/');
            }
            return b.toString();
        }
        Result run(Scene s,ExecutorService worker)throws Exception{
            reset(s);
            String value="",error="",interim="";
            boolean scheduled=false,accepted=false;
            Entity target=s.noEntity?null:new Entity();
            try{
                Object output=switch(s.mode){
                    case SCORE -> call(0,route,s.index,s.from);
                    case RESET -> call(1,s.reset);
                    case SHIFT -> call(12,s.goal,s.destination,s.limit);
                    case THRESHOLD -> call(11,subject,s.goal,s.destination,s.limit,s.mask,null);
                    case PREFIX -> call(10,route,s.index,candidate,0);
                    case LAUNCH -> call(2,target,route,s.from,s.fixed,s.forced);
                    case DEFAULT -> call(3,subject,target,route,s.from,s.fixed,s.forced,s.mask,null);
                    case JAM -> call(4,target,route,s.from);
                    case WORKER -> {
                        set("busy",true);
                        yield call(5,s.stale?6:7,subject,s.goal,s.destination,s.supplied,s.forced);
                    }
                    case ADOPT -> call(13);
                    case STOP -> call(16);
                    case DEFER -> call(17);
                };
                value=output instanceof Double d?Double.toHexString(d):String.valueOf(output);
                if(queued!=null){
                    scheduled=true;interim=state();
                    if(s.stale)set("generation",8);
                    switch(s.after){
                        case 1 -> set("idle",true);
                        case 2 -> set("active",false);
                        case 3 -> client.player=null;
                        case 4 -> set("route",null);
                        case 5 -> set("goal",s.destination);
                        case 6 -> set("index",s.index+1);
                        case 10 -> call(16);
                        case 11 -> call(17);
                    }
                    phase="worker";
                    try{
                        Unit completed=worker.submit((Callable<Unit>)queued::invoke).get();
                        check(completed==Unit.INSTANCE,"return");
                    }catch(ExecutionException failure){throw failure.getCause();}
                    phase="adopt";
                    accepted=candidate!=null&&get("pending")==candidate;
                    interim+="|"+state();
                    if(s.after==12)call(16);
                    if(s.after==13)call(17);
                    if(s.after==7)client.player=null;
                    if(s.after==8)set("idle",true);
                    if(s.after==9)set("active",false);
                    call(13);
                }else if(s.mode==Entry.WORKER)accepted=candidate!=null&&get("pending")==candidate;
            }catch(Throwable t){
                if(t==fault)error=phase+"/"+t.getClass().getName()+"/same";
                else if((s.alternate||s.mode==Entry.SCORE)&&(t instanceof IndexOutOfBoundsException||t instanceof NullPointerException))
                    error=phase+"/"+t.getClass().getName();
                else throw new AssertionError(s.mode+" after "+steps,t);
            }
            boolean adopted=candidate!=null&&get("route")==candidate;
            check(!Thread.holdsLock(Solver.INSTANCE),"solver lock retained");
            if(!s.alternate&&s.throwAt==0)check(steps.stream().noneMatch(l->l.contains("Dynamic repath failed")),steps);
            return new Result(value,scheduled,accepted,adopted,interim,state(),fired,error,List.copyOf(steps));
        }
    }


    public record Trace(int cases,String sha256,int scheduled,int accepted,int adopted,int injected,int propagated){}
    static final class Matrix {
        int count,scheduled,accepted,adopted,injected,propagated,changes;
        final Map<String,Integer> groups=new TreeMap<>();
        final Runner first,second;
        final MessageDigest sum=MessageDigest.getInstance("SHA-256");
        final ExecutorService worker;
        Matrix(Path a,Path b,ExecutorService ex)throws Exception{
            worker=ex;
            first=new Runner(a);second=b==null?null:new Runner(b);
            check(first.actions.equals(List.of("WALK","ETHERWARP","JUMP","SWIM")),first.actions);
            if(second!=null)check(first.actions.equals(second.actions),second.actions);
            System.out.println("actions="+first.actions);
        }
        Result test(String name,Scene s)throws Exception{
            Result ref=first.run(s,worker);
            if(second!=null){
                Result actual=second.run(s,worker);
                if(!ref.equals(actual)){
                    if(++changes<=3){
                        System.out.println("first "+name+" "+s.mode+" "+ref.value+"/"+ref.scheduled+"/"+ref.accepted+
                                "/"+ref.adopted+" vs "+actual.value+"/"+actual.scheduled+"/"+actual.accepted+"/"+actual.adopted);
                        int idx=0;
                        while(idx<Math.min(ref.steps.size(),actual.steps.size())&&
                                ref.steps.get(idx).equals(actual.steps.get(idx)))idx++;
                        System.out.println("event "+idx+" "+(idx<ref.steps.size()?ref.steps.get(idx):"-")+" vs "+
                                (idx<actual.steps.size()?actual.steps.get(idx):"-"));
                    }
                    groups.merge(name+"/"+s.mode,1,Integer::sum);
                }
            }
            sum.update((name+"/"+s.mode+"/"+ref+"\n").getBytes(StandardCharsets.UTF_8));
            if(ref.scheduled)scheduled++;
            if(ref.accepted)accepted++;
            if(ref.adopted)adopted++;
            if(ref.fired)injected++;
            if(ref.error.endsWith("/same"))propagated++;
            count++;
            return ref;
        }
        Trace all()throws Exception{
            for(Action kind:Action.values()){
                Scene cost=new Scene(Entry.SCORE);cost.current=route(2,kind);
                Result outcome=test("two-block",cost);
                check(outcome.value.equals(Double.toHexString(kind==Action.SECOND?8:2)),outcome);
                Scene jam=new Scene(Entry.JAM);jam.candidate=cost.current;
                outcome=test("jam",jam);
                check(outcome.scheduled&&outcome.accepted==(kind!=Action.SECOND)&&outcome.adopted==outcome.accepted,outcome);
                check(outcome.steps.contains("call/entity=true/lock=true")&&outcome.steps.stream()
                        .anyMatch(e->e.startsWith("worker/solve=")&&e.endsWith("lock=true")),outcome);
                System.out.println("jam "+first.actions.get(kind.ordinal())+" cost="+
                        (kind==Action.SECOND?8:2)+" scheduled="+outcome.scheduled+" adopted="+outcome.adopted);
            }
            for(boolean alternate:new boolean[]{false,true})for(boolean startup:new boolean[]{false,true}){
                Scene s=new Scene(Entry.RESET);s.alternate=alternate;s.reset=startup;s.inFlight=true;
                Result r=test("reset",s);
                var timers=r.steps.stream().filter(x->x.contains("offset=")).toList();
                check(timers.size()==(alternate?1:startup?4:0),timers);
                check(r.state.contains("pending=-/")&&r.state.contains("jams=0/")&&r.state.contains("busy=false/"),r);
            }
            for(Entry e:Entry.values())for(boolean alternate:new boolean[]{false,true}){
                Scene s=new Scene(e);s.alternate=alternate;s.reset=true;s.mask=4;
                Result r=test("branch",s);
                for(int step=1;step<=r.steps.size();step++)for(boolean other:new boolean[]{false,true}){
                    s.throwAt=step;s.other=other;
                    Result injected=test("fault",s);
                    check(injected.fired,injected);
                    if(injected.error.isEmpty()&&!s.alternate)check(injected.steps.stream()
                            .anyMatch(m->m.contains("Dynamic repath failed")),injected);
                }
            }
            for(boolean alternate:new boolean[]{false,true})for(int size=0;size<=8;size++)
                for(int i:new int[]{Integer.MIN_VALUE,-1,0,1,2,3,9,Integer.MAX_VALUE})
                    for(int action=0;action<4;action++){
                        Scene s=new Scene(Entry.SCORE);s.index=i;s.alternate=alternate;
                        List<Node> list=new ArrayList<>();
                        for(int k=0;k<size;k++)list.add(new Node(k,new Vec3(k*2,k%2,1),Action.values()[(k+action)%4]));
                        s.current=list;
                        test("index",s);
                    }
            for(double x:new double[]{-1,-0.0,0,.75,1,1.5,3,Double.NaN,Double.POSITIVE_INFINITY})
                for(int bits=0;bits<16;bits++)for(boolean alternate:new boolean[]{false,true}){
                    Scene s=new Scene(Entry.SHIFT);s.alternate=alternate;s.limit=x;s.mask=bits;
                    if((bits&1)!=0)s.goal=null;
                    test("motion",s);s.mode=Entry.THRESHOLD;test("default",s);
                }
            for(int n=0;n<8;n++)for(int m=0;m<8;m++)for(boolean alt:new boolean[]{false,true}){
                var s=new Scene(Entry.PREFIX);
                s.alternate=alt;s.current=new ArrayList<>();s.candidate=new ArrayList<>();
                for(int j=0;j<n;j++){
                    var p=new Vec3(j,0,0);
                    s.current.add(new Node(j,p,Action.FIRST));
                    s.candidate.add(new Node(j,p,m==j?Action.THIRD:Action.FIRST));
                }
                var r=test("prefix",s);
                check(r.value.equals(Boolean.toString(alt||n>0&&m>=Math.min(n,4))),r);
            }
            for(double edge:new double[]{1,4,7})for(double x:new double[]{Math.nextDown(edge),edge,Math.nextUp(edge)})
                for(boolean forced:new boolean[]{false,true})for(Action action:Action.values()){
                    Scene s=new Scene(Entry.LAUNCH);s.forced=forced;s.candidate=route(x,action);
                    Result r=test("limit",s);
                    check(r.adopted==(x+(action==Action.SECOND?6:0)<=(forced?7:4)),r);
                }
            for(int mask:new int[]{0,4,8,12,16,31,-1})for(int flags=0;flags<128;flags++){
                Scene s=new Scene(Entry.DEFAULT);s.mask=mask;
                s.noEntity=(flags&1)!=0;s.fixed=(flags&2)!=0;s.forced=(flags&4)!=0;
                s.elapsed=(flags&8)!=0?449:450;
                if((flags&16)!=0)s.destination=null;
                if((flags&32)!=0)s.goal=null;
                s.alternate=(flags&64)!=0;
                test("bridge",s);
            }
            for(Entry end:List.of(Entry.STOP,Entry.DEFER)){
                Scene s=new Scene(end);
                s.inFlight=true;
                Result result=test("end",s);
                check(result.state.contains("idle=true/interrupt=false/deferred="+(end==Entry.DEFER)+"/generation=8/"),result.state);
                check(result.state.contains("route=-/")&&result.state.contains("goal=-/"),result.state);
                check(result.steps.contains("call/release-keys")== (end==Entry.STOP),result.steps);
                check(result.steps.stream().noneMatch(step->step.contains("/offset=")),result.steps);
            }
            for(int flags=0;flags<256;flags++)for(int jam:new int[]{4,5,6})for(long delay:new long[]{649,650,651}){
                Scene s=new Scene(Entry.JAM);s.jams=jam;s.elapsed=delay;
                s.blocked=(flags&1)!=0;s.predicted=(flags&2)!=0;s.paused=(flags&4)!=0;
                s.inFlight=(flags&8)!=0;s.stopped=(flags&16)!=0;s.disabled=(flags&32)!=0;
                s.waiting=(flags&64)!=0;s.noPlayer=(flags&128)!=0;
                var r=test("detector",s);
                check(r.scheduled==(flags<=3&&flags!=0&&jam>=5&&delay>=650),r);
            }
            for(int after=-1;after<=13;after++)for(int flags=0;flags<64;flags++){
                Scene s=new Scene(Entry.LAUNCH);s.after=after;
                s.stale=(flags&1)!=0;s.noEntity=(flags&2)!=0;s.quiet=(flags&4)!=0;
                s.fixed=(flags&8)!=0;s.forced=(flags&16)!=0;
                if((flags&32)!=0)s.candidate=(flags&1)!=0?null:List.of();
                var r=test("intervening",s);
                if(s.stale||after>=1&&after<=4||after>=8)check(!r.adopted,r);
            }
            for(long seed:new long[]{0x504c414eL,0x484f4c444f5554L}){
                Random random=new Random(seed);
                for(int i=0;i<768;i++){
                    Scene s=new Scene(i%3==0?Entry.WORKER:Entry.LAUNCH);
                    s.forced=random.nextBoolean();s.supplied=random.nextDouble(40);
                    s.from=new Vec3(random.nextDouble(-4,4),0,random.nextDouble(-3,3));
                    s.now=s.from.add(random.nextDouble(-2,2),random.nextInt(3)-1,random.nextDouble(-2,2));
                    s.collisionMask=random.nextInt(256);s.ungrounded=random.nextBoolean();
                    s.index=random.nextInt(6)-1;s.after=random.nextInt(10)==0?1:0;
                    s.current=map(random);s.candidate=map(random);
                    test(seed==0x504c414eL?"seed":"holdout",s);
                }
            }
            Trace t=new Trace(count,HexFormat.of().formatHex(sum.digest()),scheduled,accepted,adopted,injected,propagated);
            System.out.println(t+" differences="+changes+" groups="+groups);
            check(changes==0,"repath differences "+changes);
            return t;
        }
        List<Node> map(Random random){
            List<Node> path=new ArrayList<>();
            int n=1+random.nextInt(7);
            for(int i=0;i<n;i++)path.add(new Node(i,new Vec3(random.nextInt(7)-3,random.nextInt(5)-2,
                    random.nextInt(9)-4),Action.values()[random.nextInt(4)]));
            return path;
        }
    }
    public static Trace compare(Path a,Path b)throws Exception{
        try(ExecutorService worker=Executors.newSingleThreadExecutor()){
            return new Matrix(a,b,worker).all();
        }
    }
    public static void main(String[] args)throws Exception{
        var t=compare(Path.of(args[0]),Path.of(args[1]));
        System.out.println("PASS "+t.cases()+" replanning cases");
    }
}
