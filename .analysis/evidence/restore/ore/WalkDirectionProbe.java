import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.charset.StandardCharsets;
import java.nio.file.Path;
import java.security.MessageDigest;
import java.util.*;
import java.util.jar.JarFile;
import kotlin.Pair;
import net.minecraft.world.phys.Vec3;
import org.objectweb.asm.*;
import org.objectweb.asm.commons.ClassRemapper;
import org.objectweb.asm.commons.Remapper;
import org.objectweb.asm.tree.*;
import static org.objectweb.asm.Opcodes.*;

/**
 * Exercise the WALK key dispatch, selection, lateral fallback and geometry from
 * each archive. The local player, collision forecasts, route samples after
 * filtering, key sink and special-segment decisions are controlled boundaries.
 */
public final class WalkDirectionProbe extends ClassLoader {
    static final String W="me/octo/client/IIIIIllIIlIIlllIIllllllIllIlIlIllllllllIIIIlIlIIIIlIlIlIlIllIlIIIIIIlllIIIIllIlllIlll", ANGLE="me/octo/client/utils/player/lIlIIIlIlIllllllIllllIIIIllIlllIIllIlllIlIIllIlllllllIllIIIIlIIIIIIIIllllIIIlllIlIlII", BASIS="me/octo/client/utils/player/lIlIIIlIlIllllllIllllIIIIllIlllIIllIlllIlIIllIlllllllIllIIIIlIIIIIIIIllllIIIlllIlIlII$llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll", METRIC="me/octo/client/utils/lIIlIIlllIllIlIIIlIlIIlIlIIllllIIIIlIlIllIlllllllIIllIlllIIllIllIlIlIIllIllIlIIllIlII";
    static final String MATH="me/octo/client/utils/IlIIIllIllIIIIIIIIllIIIIIlIlIIIlIllIlllIlIlIlIIIllIlIIIlIIlIlIllIllIIlllIlllIllllIlIl", POSITION="me/octo/client/utils/player/IIlllIlIIIlllllllIIlllllIIIlIIllIIlllIlllllIIlIllllIIlllIIllllIIlIlIllllIllIlllllIlll", KIND="me/octo/client/utils/player/pathfinder/IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI$llIIlllIIllIlllllllIllIlIIIIllllllIlIlIIllllllIllllIIIIlIIIlllllIlllIlIIlIlIllIIIlIIl", NODE="me/octo/client/utils/player/pathfinder/IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI$IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll";
    static final String SINGLETON="IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI", MATH_INSTANCE="IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl";
    static final Map<String,String> FIELDS=Map.of(
        "lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI","client","IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI","route","IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll","cursor","lIIlIlIlIllIlIIIlllIllllIllIIlllllIlIlIIlIIlIIlIIlllIlllIIllIIlllIIIIIlIIIIIlIlllllIl","ice",
        "IIllIlIlIIIIIIIIIlIlIlIIllllIIlllIlllIlIIIlIllIIIIIlllIIIlllIIIIllIlIlllIlIIllIIIlIlI","previous","IIIllIllIllllIIlIIIIIIIlIlIIllIIlIlIIlIIlIllIllIIIlIIllIIlllIlIlllIlllIlIlIlIllIIIIII","side","lIIIIIlIlIIIIIIlIIlIIIlIlIIIllIlIIlIlIlllIllIllIIIlIlIllIlIlIlIIIIIIIIIllIIIlIIIIllII","margin","lllIIllIIIlIllIllIlllIIlllIIIIlIIIllIIIlIlIIlIIlIllIlllIIllIlIllllIIlIIIllllIllIlIllI","changeCost",
        "lIIIIIIIllIllIlIIIlllIlIIlIIllIllllIlIlIIlIIllIIllIIIlIIlllIlIIIIIlllllIllllllIIlIllI","tolerance","IllIIlIllIIIlIllIlIIlIIIIlllIIIIIIlIllIllIllIIlIIIIIlIIIlIIlllIlllIIlllIIIlIIlIlIlIII","combinations");
    static final Map<String,Class<?>> TYPES=Map.ofEntries(
        Map.entry("me/octo/client/IllIllllIlIllIIIlIlIlIllllllllIlIlIIllIIIIIllllIIlllIllIlIlIIIIIlIlllIlllIllIIlllllll",Mode.class),Map.entry("me/octo/client/utils/lllIlIIllIlIIIIIllllIllIlllllIlIIIIIIlIlIllIIlIIlllIllIlllllIIIIIIlIIIIIlIllllIlllIll",Flag.class),
        Map.entry("me/octo/client/utils/player/IllIIlIIIIlIIIlIlIlllllIIIIlllllIlIllIllIIllIIlllIllllIIIlIIIllIIlIIIIllIlIlIIIlllIll",PlayerView.class),Map.entry("me/octo/client/utils/player/lllllIllIlIIllIIlIllllIlIIlIlllllIlIllllIIIlIllIlllllllllIllIIlllIIIIIlIllIIllllIlllI",View.class),
        Map.entry("me/octo/client/utils/player/llIIlllIIllIlllllllIllIlIIIIllllllIlIlIIllllllIllllIIIIlIIIlllllIlllIlIIlIlIllIIIlIIl",Control.class),Map.entry("me/octo/client/utils/player/pathfinder/IIlllIlIIIlllllllIIlllllIIIlIIllIIlllIlllllIIlIllllIIlllIIllllIIlIlIllllIllIlllllIlll",Fallback.class),
        Map.entry(NODE,Node.class),Map.entry(KIND,Kind.class),
        Map.entry("net/minecraft/client/Minecraft",Client.class),
        Map.entry("net/minecraft/client/player/LocalPlayer",Player.class),
        Map.entry("net/minecraft/world/entity/Entity",Entity.class));
    static final Remapper MAP=new Remapper(ASM9) {
        @Override public String map(String name){
            var mapped=TYPES.get(name);
            return mapped==null?name:Type.getInternalName(mapped);
        }
        @Override public String mapFieldName(String owner,String name,String desc){
            if(owner.equals(W))return FIELDS.getOrDefault(name,name);
            if(owner.equals(KIND)&&name.equals("lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII"))return "SECOND";
            if(name.equals(SINGLETON)||name.equals(MATH_INSTANCE)&&owner.equals(MATH))return "INSTANCE";
            return name;
        }
    };
    static final int[] BITS={1,2,4,8,5,9,6,10};
    static final String[] NAMES={"forward","backward","left","right"};
    static boolean[] decode(int bits) {
        if(bits<0)return null;
        return new boolean[]{(bits&1)!=0,(bits&2)!=0,(bits&4)!=0,(bits&8)!=0};
    }
    static int encode(boolean[] keys){
        if(keys==null)return -1;
        int result=0;
        for(int i=0;i<4;i++)if(keys[i])result|=1<<i;
        return result;
    }
    static void check(boolean ok,Object info){if(!ok)throw new AssertionError(info);}
    static final class Fault extends RuntimeException {}
    static final Fault FAILURE=new Fault();
    static class Scene {
        Vec3 player=new Vec3(0,64,0), goal=new Vec3(0,64,5), before=new Vec3(0,64,-1);
        Vec3 extra=new Vec3(2,64,8), motion=Vec3.ZERO;
        boolean includeNext,second,extend,adjust,ice,constrained,wall,forward,empty,noRoute,noPlayer;
        boolean stopEarly,update,noSamples;
        int blocked,impact,previous=-1,side,fail,nullVelocity,override,initial=15;
        float yaw;
        double tolerance=.03,change=1.2;
    }
    static Scene s;
    static int held,velocities,pairs,metrics,lookups,guardCalls;
    static ArrayList<String> log;
    static void event(String text){
        log.add(text);
        if(log.size()==s.fail)throw FAILURE;
    }
    public static void score(double result){
        metrics++;
        event("metric="+Long.toHexString(Double.doubleToLongBits(result)));
    }
    public static class Mode {
        public static int[] l(){
            guardCalls++;
            return s.stopEarly && guardCalls==1?null:new int[0];
        }
    }
    public static class Flag {}
    public enum Kind { FIRST,SECOND }
    public record Node(int id,Vec3 position,Kind kind) {
        public Vec3 b(){event("point:"+id);return position;}
        public Kind c(){event("kind:"+id);return kind;}
    }
    public static class Entity {
        public double getX(){event("x");return s.player.x;}
        public double getY(){event("y");return s.player.y;}
        public double getZ(){event("z");return s.player.z;}
    }
    public static class Player extends Entity {
        public boolean horizontalCollision=s.wall;
        public Vec3 getDeltaMovement(){
            event("velocity:"+(++velocities));return velocities==s.nullVelocity?null:s.motion;
        }
        public float getYRot(){event("yaw");return s.yaw;}
        public float getXRot(){event("pitch");return 0;}
    }
    public static class Client {public Player player=s.noPlayer?null:new Player();}
    public static class Access {public Client a(){event("client");return new Client();}}
    public record View(float yaw,float pitch) {
        public float a(){return yaw;}
        public float b(){return pitch;}
        public static String h(){return "normal";}
    }
    public static class PlayerView {
        public static final PlayerView INSTANCE=new PlayerView();
        public View o(){event("view");return new View(s.yaw,0);}
        public static Vec3 u(){event("eye");return s.player.add(0,1.625,0);}
    }
    public static class Control {
        public static final Control INSTANCE=new Control();
        public boolean a(String key){check(key.equals("forward"),key);event("held");return s.forward;}
        public void p(){event("release");held=0;}
        public void a(String key,boolean down){
            event("press:"+key+"="+down);
            int bit=Arrays.asList(NAMES).indexOf(key);
            check(bit>=0 && down,key);held|=1<<bit;
        }
    }
    public static class Fallback {
        public static final Fallback INSTANCE=new Fallback();
        public ArrayList<String> a(List<?> points,int count){
            event("fallback:"+points.size()+":"+count);
            check(count==1,count);
            return new ArrayList<>(List.of("backward","left"));
        }
    }
    public static class Host {
        public Client client;
        public List<Node> route;
        public int cursor,side;
        public boolean ice;
        public boolean[] previous;
        public double margin=.18,changeCost,tolerance;
        public List<boolean[]> combinations=Arrays.stream(BITS).mapToObj(WalkDirectionProbe::decode).toList();
        public void d(List<Node> nodes){event("after:"+nodes.size());}
        public Pair<Vec3,Vec3> a(Vec3 from,Vec3 to,List<Node> nodes,Vec3 position){
            event("pair:"+(++pairs));return s.override==pairs?new Pair<>(from,to):null;
        }
        public ArrayList<String> e(Vec3 from,Vec3 to,Vec3 player){
            event("override");return new ArrayList<>(List.of("backward","right"));
        }
        public boolean f(Vec3 from,Vec3 to,Vec3 player){event("constrained");return s.constrained;}
        public boolean a(Vec3 from,Vec3 to,Node node){event("adjust?"+node.id);return s.adjust;}
        public ArrayList<Vec3> a(ArrayList<Vec3> points,Vec3 from,Vec3 to){
            event("adjust:"+points.size());var result=new ArrayList<Vec3>();
            for(Vec3 p:points)result.add(p.add(.125,0,-.125));
            return result;
        }
        public boolean a(Node node){event("special?"+node.id);return s.second;}
        public ArrayList<Vec3> a(ArrayList<Vec3> path,Vec3 player,Vec3 motion,boolean special,double buffer){
            event("filter:"+path.size()+":"+special+":"+buffer);
            return s.noSamples?new ArrayList<>():new ArrayList<>(path);
        }
        public boolean a(Vec3 player,Node node,Vec3 delta){event("extend?"+node.id);return s.extend;}
        public boolean a(int ticks,double f,double strafe,boolean test,double buffer){
            check(f==1 && test && (ticks==5||ticks==7),ticks);
            event("blocked:"+ticks+":"+strafe+":"+buffer);
            int bit=ticks==5?1:strafe<0?2:strafe>0?4:8;
            return (s.blocked&bit)!=0;
        }
        public Integer a(double forward,double strafe,int steps,double buffer){
            int mask=(forward>0?1:forward<0?2:0)|(strafe<0?4:strafe>0?8:0);
            check(steps==6 && mask!=0,mask);
            event("predict:"+mask+":"+buffer);
            lookups++;
            return (s.impact&(1<<mask))==0?null:Integer.valueOf(1+((mask*3+s.impact)&7));
        }
    }

    private Class<?> parts(JarFile jar,String name,Set<String> fields,Class<?> parent,String... methods)throws Exception {
        var src=WalkArrivalProbe.read(jar,name);
        var dst=WalkArrivalProbe.base(src,fields);
        dst.superName=Type.getInternalName(parent);
        if(name.equals(BASIS))dst.methods.clear();
        else for(var insn:dst.methods.getFirst().instructions)if(insn instanceof MethodInsnNode call)call.owner=dst.superName;
        for(String spec:methods){
            int k=spec.indexOf('(');
            MethodNode body=WalkArrivalProbe.require(src,spec.substring(0,k),spec.substring(k));
            if(name.equals(METRIC)&&spec.equals("a(Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;ZZ)D")){
                for(var instr:body.instructions.toArray())if(instr.getOpcode()==DRETURN){
                    var code=new InsnList();
                    code.add(new InsnNode(DUP2));
                    code.add(new MethodInsnNode(INVOKESTATIC,"WalkDirectionProbe","score","(D)V",false));
                    body.instructions.insertBefore(instr,code);
                }
            }
            dst.methods.add(body);
        }
        var writer=new ClassWriter(ClassWriter.COMPUTE_MAXS);
        dst.accept(new ClassRemapper(writer,MAP));
        byte[] b=writer.toByteArray();
        Class<?> type=defineClass(name.replace('/','.'),b,0,b.length);
        if(fields.contains(SINGLETON)||name.equals(MATH))type.getField("INSTANCE").set(null,type.getConstructor().newInstance());
        return type;
    }
    final Class<?> walker;
    final Method move;
    WalkDirectionProbe(Path input)throws Exception {
        super(WalkDirectionProbe.class.getClassLoader());
        try(var jar=new JarFile(input.toFile())){
            parts(jar,MATH,Set.of(MATH_INSTANCE,"lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI"),Object.class,"b()[Lme/octo/client/utils/lllIlIIllIlIIIIIllllIllIlllllIlIIIIIIlIlIllIIlIIlllIllIlllllIIIIIIlIIIIIlIllllIlllIll;","d(D)D","c(Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;)D");
            parts(jar,METRIC,Set.of(SINGLETON),Object.class,"a(Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Z)Lnet/minecraft/world/phys/Vec3;","a(Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;DD)Ljava/util/ArrayList;","a(Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;ZZ)D","a(Ljava/lang/NumberFormatException;)Ljava/lang/NumberFormatException;");
            parts(jar,BASIS,Set.of("IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl","lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII","IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl","lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI","IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII"),Object.class,
                "<init>(F)V","b()Lnet/minecraft/world/phys/Vec3;");
            parts(jar,ANGLE,Set.of(SINGLETON),Access.class,"d(F)Lme/octo/client/utils/player/lIlIIIlIlIllllllIllllIIIIllIlllIIllIlllIlIIllIlllllllIllIIIIlIIIIIIIIllllIIIlllIlIlII$llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll;","c(Lnet/minecraft/world/phys/Vec3;)Lme/octo/client/utils/player/lllllIllIlIIllIIlIllllIlIIlIlllllIlIllllIIIlIllIlllllllllIllIIlllIIIIIlIllIIllllIlllI;","a(Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;)Lme/octo/client/utils/player/lllllIllIlIIllIIlIllllIlIIlIlllllIlIllllIIIlIllIlllllllllIllIIlllIIIIIlIllIIllllIlllI;","a(Lme/octo/client/utils/player/lllllIllIlIIllIIlIllllIlIIlIlllllIlIllllIIIlIllIlllllllllIllIIlllIIIIIlIllIIllllIlllI;)Lme/octo/client/utils/player/lllllIllIlIIllIIlIllllIlIIlIlllllIlIllllIIIlIllIlllllllllIllIIlllIIIIIlIllIIllllIlllI;","a(Lme/octo/client/utils/player/lllllIllIlIIllIIlIllllIlIIlIlllllIlIllllIIIlIllIlllllllllIllIIlllIIIIIlIllIIllllIlllI;Lme/octo/client/utils/player/lllllIllIlIIllIIlIllllIlIIlIlllllIlIllllIIIlIllIlllllllllIllIIlllIIIIIlIllIIllllIlllI;)Lme/octo/client/utils/player/lllllIllIlIIllIIlIllllIlIIlIlllllIlIllllIIIlIllIlllllllllIllIIlllIIIIIlIllIIllllIlllI;","a(D)F","c(F)F");
            parts(jar,POSITION,Set.of(),Object.class,"a(Lnet/minecraft/world/entity/Entity;)Lnet/minecraft/world/phys/Vec3;");
            walker=parts(jar,W,Set.of(),Host.class,"a(Ljava/util/List;Z)V","b(Ljava/util/List;)Ljava/util/ArrayList;","c(Ljava/util/List;)Ljava/util/ArrayList;","a(Ljava/lang/Throwable;)Ljava/lang/Throwable;",
                "f()D","a([Z)D","b([Z)D","a(Lme/octo/client/IIIIIllIIlIIlllIIllllllIllIlIlIllllllllIIIIlIlIIIIlIlIlIlIllIlIIIIIIlllIIIIllIlllIlll;IDDZDILjava/lang/Object;)Z");
            move=walker.getDeclaredMethod("a",List.class,boolean.class);
            move.setAccessible(true);
        }
    }
    record Result(int keys,int prior,int side,int scores,int predictions,int guards,String fault,List<String> events){
        String brief(){return keys+"/"+prior+"/"+side+" "+fault+" scores="+scores;}
    }
    Result run(Scene input)throws Exception{
        s=input;held=s.initial;
        log=new ArrayList<>();
        velocities=metrics=pairs=lookups=guardCalls=0;
        Host h=(Host)walker.getConstructor().newInstance();
        h.client=new Client();h.ice=s.ice;h.side=s.side;h.previous=decode(s.previous);
        h.changeCost=s.change;h.tolerance=s.tolerance;
        var destination=new Node(1,s.goal,Kind.FIRST);
        var next=new Node(2,s.extra,s.second?Kind.SECOND:Kind.FIRST);
        List<Node> path=s.empty?List.of():s.includeNext?List.of(destination,next):List.of(destination);
        if(!s.noRoute && !s.empty){
            h.route=List.of(new Node(0,s.before,Kind.FIRST),destination,next);
            h.cursor=1;
        }
        String fault="ok";
        try {
            move.invoke(h,path,s.update);
        } catch(InvocationTargetException ex) {
            Throwable t=ex.getCause();
            if(t==FAILURE)fault="injected";
            else if(s.nullVelocity!=0 && velocities==s.nullVelocity && t instanceof NullPointerException
                    && String.valueOf(t.getMessage()).contains("getDeltaMovement("))fault="velocity";
            else throw ex;
        }
        return new Result(held,encode(h.previous),h.side,metrics,lookups,guardCalls,fault,List.copyOf(log));
    }

    public record Trace(int cases,int scores,int forecasts,int strafe,int backward,int diagonals,int overrides,
                        int changed,int sideMoves,int sideRight,int failures,int invalid,int differences,int keyDifferences,
                        int sideDifferences,String sha256){}
    private static class Matrix {
        final WalkDirectionProbe original,other;
        final MessageDigest digest=MessageDigest.getInstance("SHA-256");
        int cases,scores,forecasts,strafe,backward,diagonals,overrides,changed,sideMoves,sideRight,failures,invalid;
        int differences,keyDifferences,sideDifferences;
        Matrix(Path source,Path against)throws Exception {
            original=new WalkDirectionProbe(source);
            other=against==null?null:new WalkDirectionProbe(against);
        }
        Result sample(String name,Scene scene)throws Exception{
            var a=original.run(scene);
            Result b=other==null?a:other.run(scene);
            if(name.startsWith("control"))System.out.println(name+" expected="+a.brief()+" observed="+b.brief());
            if(!a.equals(b)){
                if(differences++<2)System.out.println("first "+name+" at "+cases+" expected="+a.brief()+" observed="+b.brief());
                if(a.keys!=b.keys)keyDifferences++;
                if(a.side!=b.side)sideDifferences++;
            }
            if(a.fault.equals("injected"))failures++;
            if(a.fault.equals("velocity"))invalid++;
            if(a.events.contains("override"))overrides++;
            if(a.side!=0 && a.events.contains("eye")){
                sideMoves++;if(a.side>0)sideRight++;
            }
            if((a.keys&12)!=0)strafe++;
            if((a.keys&2)!=0)backward++;
            if((a.keys&3)!=0 && (a.keys&12)!=0)diagonals++;
            if(scene.previous>=0 && scene.previous!=a.prior)changed++;
            scores+=a.scores;forecasts+=a.predictions;cases++;
            // Check the exact double bits in the paired run. Exclude platform-specific
            // last bits of Math.sin/cos from the portable packaged fingerprint.
            String prefix=cases+"|"+name+"|"+a.brief()+"|"+a.predictions+"|"+a.guards+"|";
            digest.update(prefix.getBytes(StandardCharsets.UTF_8));
            for(String e:a.events)digest.update((e.startsWith("metric=")?"metric\n":e+"\n").getBytes(StandardCharsets.UTF_8));
            return a;
        }
        void controls()throws Exception{
            var right=new Scene();right.blocked=1;
            var r=sample("control.forward",right);
            check(r.keys==9 && r.side==1 && r.prior==1,r);
            right.side=-1;
            check(sample("control.sticky",right).keys==5,"lost left preference");
            var east=new Scene();east.goal=new Vec3(7,64,0);east.before=east.player;
            r=sample("control.east",east);
            check(r.keys==4 && r.prior==4 && r.scores>=8,r);
            east.goal=new Vec3(0,64,-9);east.noRoute=true;
            r=sample("control.behind",east);
            check(r.keys==2 && r.prior==2,r);
            var empty=new Scene();empty.empty=true;
            check(sample("control.empty",empty).keys==0,"empty route");
            var fallback=new Scene();fallback.noPlayer=true;
            check(sample("control.player",fallback).keys==6,"fallback");
            fallback.stopEarly=true;
            check(sample("control.short",fallback).keys==2,"first selected key");
        }
        void deterministic()throws Exception{
            for(int i=0;i<32;i++)for(int j=0;j<16;j++)for(int k=0;k<4;k++){
                var t=new Scene();
                t.yaw=(i-16)*22.5F;t.blocked=j;t.side=(k%3)-1;t.noRoute=k==3;
                t.update=(i&1)>0;t.includeNext=(k&1)>0;t.extend=true;t.ice=(j&8)>0;
                t.second=k==3;t.motion=new Vec3(new double[]{0,.08,Math.nextDown(.08),Math.nextUp(.08)}[k],0,0);
                sample("angles",t);
            }
            for(double z:new double[]{0,1e-7,1e-6,1e-5,Math.nextDown(1.65),1.65,Math.nextUp(1.65),3,7}){
                for(int i=0;i<16;i++){
                    var t=new Scene();
                    t.before=t.player;t.goal=new Vec3(0,64,z);
                    t.yaw=i*22.5f;t.previous=BITS[i%8];t.side=(i%3)-1;t.impact=i*71;
                    t.includeNext=(i&2)!=0;t.extend=true;t.constrained=(i&4)!=0;t.noSamples=(i&8)!=0;
                    sample("threshold",t);
                }
            }
        }
        void holdout()throws Exception{
            var random=new SplittableRandom(0x516732afL);
            for(int i=0;i<2816;i++){
                var t=new Scene();
                t.player=new Vec3(random.nextDouble(-80,80),random.nextDouble(-10,200),random.nextDouble(-80,80));
                t.goal=t.player.add(random.nextDouble(-7,7),random.nextDouble(-2,2),random.nextDouble(-7,7));
                t.before=t.player.add(random.nextDouble(-2,2),random.nextDouble(-1,1),random.nextDouble(-2,2));
                t.extra=t.goal.add(random.nextDouble(-3,3),random.nextDouble(-1,1),random.nextDouble(-3,3));
                t.motion=new Vec3(random.nextDouble(-.09,.09),-.04,random.nextDouble(-.09,.09));
                t.yaw=(float)random.nextDouble(-720,720);
                t.change=i%11==0?0:1.2;t.tolerance=i%13==0?.4:.03;
                t.previous=i%5==0?-1:BITS[random.nextInt(8)];
                t.side=random.nextInt(3)-1;t.blocked=random.nextInt(16);t.impact=random.nextInt(2048);
                t.update=random.nextBoolean();t.ice=random.nextBoolean();t.wall=random.nextBoolean();t.forward=random.nextBoolean();
                t.constrained=random.nextBoolean();t.includeNext=random.nextBoolean();t.extend=random.nextBoolean();
                t.noRoute=random.nextBoolean();t.second=random.nextBoolean();t.adjust=random.nextBoolean();
                t.override=i%29==0?1:i%31==0?2:0;t.noSamples=i%113==0;
                t.stopEarly=i%59==0;t.noPlayer=i%73==0;t.initial=random.nextInt(16);
                sample("holdout",t);
            }
        }
        void faults()throws Exception{
            for(int n=1;n<=3;n++){
                var t=new Scene();t.nullVelocity=n;t.includeNext=true;
                check(sample("velocity",t).fault.equals("velocity"),n);
            }
            for(int i=0;i<5;i++){
                var t=new Scene();t.before=t.player;t.goal=t.player.add(0,0,1.5);
                t.update=true;t.adjust=i==1;t.includeNext=i==1;t.extend=true;
                t.blocked=1;t.override=i==2?2:0;t.empty=i==3;t.noPlayer=i==4;
                var base=sample("fault-base",t);
                for(int n=1;n<=base.events.size();n++){
                    t.fail=n;
                    var hit=sample("fault",t);
                    check(hit.fault.equals("injected") && hit.events.size()==n,hit);
                }
            }
        }
        Trace all()throws Exception{
            controls();deterministic();holdout();faults();
            var result=new Trace(cases,scores,forecasts,strafe,backward,diagonals,overrides,changed,
                sideMoves,sideRight,failures,invalid,differences,keyDifferences,sideDifferences,HexFormat.of().formatHex(digest.digest()));
            System.out.println(result);
            check(differences==0,result);
            return result;
        }
    }
    public static Trace compare(Path ref,Path rebuilt)throws Exception{return new Matrix(ref,rebuilt).all();}
    public static void main(String... args)throws Exception{
        compare(Path.of(args[0]),Path.of(args[1]));
        System.out.println("PASS WALK movement dispatch, target scoring, side preference and key state");
    }
}
