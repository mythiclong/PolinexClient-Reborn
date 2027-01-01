import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.charset.StandardCharsets;
import java.nio.file.Path;
import java.security.MessageDigest;
import java.util.*;
import java.util.jar.JarFile;
import kotlin.Pair;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.Shapes;
import org.objectweb.asm.ClassWriter;
import org.objectweb.asm.Type;
import org.objectweb.asm.commons.ClassRemapper;
import org.objectweb.asm.commons.Remapper;
import org.objectweb.asm.tree.*;
import static org.objectweb.asm.Opcodes.*;

/** Link route sample filtering to real prediction, angle and projection methods.
 * The terrain, node values, player, mode and attributes are controlled by the fixture.
 */
public class WalkSegmentProbe extends StepPhysicsProbe {
    static final String WALK="me/octo/client/IIIIIllIIlIIlllIIllllllIllIlIlIllllllllIIIIlIlIIIIlIlIlIlIllIlIIIIIIlllIIIIllIlllIlll", METRIC="me/octo/client/utils/lIIlIIlllIllIlIIIlIlIIlIlIIllllIIIIlIlIllIlllllllIIllIlllIIllIllIlIlIIllIllIlIIllIlII", ANGLE="me/octo/client/utils/player/lIlIIIlIlIllllllIllllIIIIllIlllIIllIlllIlIIllIlllllllIllIIIIlIIIIIIIIllllIIIlllIlIlII", NODE="me/octo/client/utils/player/pathfinder/IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI$IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll", KIND="me/octo/client/utils/player/pathfinder/IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI$llIIlllIIllIlllllllIllIlIIIIllllllIlIlIIllllllIllllIIIIlIIIlllllIlllIlIIlIlIllIIIlIIl";
    static final Map<String,String> FIELDS=Map.of(
        "lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI","world","IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI","route","IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll","cursor","IIllIlIlIIIIIIIIIlIlIlIIllllIIlllIlllIlIIIlIllIIIIIlllIIIlllIIIIllIlIlllIlIIllIIIlIlI","previous",
        "lIIIIIlIlIIIIIIlIIlIIIlIlIIIllIlIIlIlIlllIllIllIIIlIlIllIlIlIlIIIIIIIIIllIIIlIIIIllII","margin","lIllllIIIIIIlIlIIlIIlIlIllIIIlllllIlllIIIIlIlllIIIlIIlIIllllIllllIllIlIIllIlIllIIIlII","tickLimit","IIIllIIlIIlllllIlIlIIIIllIIIIlIlIlllIlIlIlIlIIlIIIlIIllIllIIIIIllllllIlIlIIIIIIIlllll","sideOffset");
    enum Query { SELECT, ROUTE, NARROW, PROBE, KEYS, ADJUST, EXEMPT, REACH, REACH_MASK, EXTEND, EXTEND_MASK, FROM, FILTER }
    static class Plan extends Scene {
        Query query=Query.SELECT;
        int guard,cursor=1,count=4,nullAt=-1,observedTicks=30;
        boolean second,inWater,inLava,noRoute,ignoreHeight,oneSided,wrongType;
        boolean wallsAlongZ=true;
        double radius=.65,limit=1.2,halfSpace=.4,offsetSide=.48,probeRadius=.27;
        Vec3 start=new Vec3(0,64,-1),end=new Vec3(0,64,2),extra=new Vec3(0,64,4);
        double spacing=.75,incrementY;
        Plan(){ticks=8;margin=.18;}
    }
    static Plan plan;
    static int calls,guards;
    public static class Mode {
        public static int[] l(){event("guard");return ++guards==plan.guard?null:new int[0];}
    }
    public enum Kind { WALK, OTHER }
    public record Node(int number,Vec3 position,Kind kind){
        public Vec3 b(){event("node:"+number);return position;}
        public Kind c(){event("kind:"+number);return kind;}
    }
    public static class Flag {}
    public record View(float yaw,float pitch){
        public float a(){return yaw;}
        public float b(){return pitch;}
        public static String h(){return "normal";}
    }
    public static class Eyes {
        public static Vec3 u(){event("eye");return plan.position.add(0,1.625,0);}
    }
    public static class WalkerPlayer extends Player {
        public boolean isInWater(){event("water");return plan.inWater;}
        public boolean isInLava(){event("lava");return plan.inLava;}
        @Override public Speed getAttribute(Holder holder){calls++;return super.getAttribute(holder);}
    }
    public static class WalkerClient {
        public WalkerPlayer player;
        public ClientLevel level;
    }
    public static class Host {
        public WalkerClient world;
        public List<Node> route;
        public int cursor,tickLimit;
        public double margin,sideOffset;
        public boolean[] previous={false,false,true,false};
    }
    static final Map<String,Class<?>> EXTRA=Map.of(
        "me/octo/client/IllIllllIlIllIIIlIlIlIllllllllIlIlIIllIIIIIllllIIlllIllIlIlIIIIIlIlllIlllIllIIlllllll",Mode.class, "me/octo/client/utils/lllIlIIllIlIIIIIllllIllIlllllIlIIIIIIlIlIllIIlIIlllIllIlllllIIIIIIlIIIIIlIllllIlllIll",Flag.class, "me/octo/client/utils/player/IllIIlIIIIlIIIlIlIlllllIIIIlllllIlIllIllIIllIIlllIllllIIIlIIIllIIlIIIIllIlIlIIIlllIll",Eyes.class,
        "me/octo/client/utils/player/lllllIllIlIIllIIlIllllIlIIlIlllllIlIllllIIIlIllIlllllllllIllIIlllIIIIIlIllIIllllIlllI",View.class,NODE,Node.class,KIND,Kind.class);
    static class Geometry extends Remapper {
        final boolean walk;
        Geometry(boolean walk){super(ASM9);this.walk=walk;}
        @Override public String map(String name){
            if(walk && name.equals("net/minecraft/client/player/LocalPlayer"))return Type.getInternalName(WalkerPlayer.class);
            if(walk && name.equals("net/minecraft/client/Minecraft"))return Type.getInternalName(WalkerClient.class);
            Class<?> type=EXTRA.get(name);
            return type==null?MAP.map(name):Type.getInternalName(type);
        }
        @Override public String mapFieldName(String owner,String name,String desc){
            if(owner.equals(WALK))return FIELDS.getOrDefault(name,name);
            if(owner.equals(KIND) && name.equals("IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl"))return "WALK";
            if(owner.equals(KIND) && name.equals("lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII"))return "OTHER";
            return name;
        }
    }
    @Override Class<?> parts(JarFile jar,String name,Set<String> fields,Class<?> parent,String... specs)throws Exception{
        if(!name.equals(MATH))return super.parts(jar,name,fields,parent,specs);
        return unit(jar,name,Set.of("IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl","IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl","lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI"),parent,"f(F)F","b()[Lme/octo/client/utils/lllIlIIllIlIIIIIllllIllIlllllIlIIIIIIlIlIllIIlIIlllIllIlllllIIIIIIlIIIIIlIllllIlllIll;","c(Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;)D");
    }
    Class<?> unit(JarFile jar,String name,Set<String> fields,Class<?> parent,String... specs)throws Exception{
        ClassNode src=WalkArrivalProbe.read(jar,name),dst=WalkArrivalProbe.base(src,fields);
        dst.superName=Type.getInternalName(parent);
        for(var i:dst.methods.getFirst().instructions)if(i instanceof MethodInsnNode m)m.owner=dst.superName;
        for(String spec:specs){
            int k=spec.indexOf('(');
            dst.methods.add(WalkArrivalProbe.require(src,spec.substring(0,k),spec.substring(k)));
        }
        ClassWriter writer=new ClassWriter(ClassWriter.COMPUTE_MAXS);
        dst.accept(new ClassRemapper(writer,new Geometry(name.equals(WALK))));
        byte[] bytes=writer.toByteArray();
        Class<?> type=defineClass(name.replace('/','.'),bytes,0,bytes.length);
        if(name.equals(METRIC)||name.equals(ANGLE))type.getField("IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI").set(null,type.getConstructor().newInstance());
        return type;
    }
    final Class<?> walker;
    final EnumMap<Query,Method> queries=new EnumMap<>(Query.class);
    WalkSegmentProbe(Path archive)throws Exception{
        super(archive);
        try(var jar=new JarFile(archive.toFile())){
            unit(jar,METRIC,Set.of("IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI"),Object.class,"a(Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Z)Lnet/minecraft/world/phys/Vec3;","a(Ljava/lang/NumberFormatException;)Ljava/lang/NumberFormatException;");
            unit(jar,ANGLE,Set.of("IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI"),Access.class,"c(Lnet/minecraft/world/phys/Vec3;)Lme/octo/client/utils/player/lllllIllIlIIllIIlIllllIlIIlIlllllIlIllllIIIlIllIlllllllllIllIIlllIIIIIlIllIIllllIlllI;","a(Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;)Lme/octo/client/utils/player/lllllIllIlIIllIIlIllllIlIIlIlllllIlIllllIIIlIllIlllllllllIllIIlllIIIIIlIllIIllllIlllI;","a(Lme/octo/client/utils/player/lllllIllIlIIllIIlIllllIlIIlIlllllIlIllllIIIlIllIlllllllllIllIIlllIIIIIlIllIIllllIlllI;)Lme/octo/client/utils/player/lllllIllIlIIllIIlIllllIlIIlIlllllIlIllllIIIlIllIlllllllllIllIIlllIIIIIlIllIIllllIlllI;","a(Lme/octo/client/utils/player/lllllIllIlIIllIIlIllllIlIIlIlllllIlIllllIIIlIllIlllllllllIllIIlllIIIIIlIllIIllllIlllI;Lme/octo/client/utils/player/lllllIllIlIIllIIlIllllIlIIlIlllllIlIllllIIIlIllIlllllllllIllIIlllIIIIIlIllIIllllIlllI;)Lme/octo/client/utils/player/lllllIllIlIIllIIlIllllIlIIlIlllllIlIllllIIIlIllIlllllllllIllIIlllIIIIIlIllIIllllIlllI;","a(D)F","c(F)F");
            String[] specs={"a(Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Ljava/util/List;Lnet/minecraft/world/phys/Vec3;)Lkotlin/Pair;","a(Lnet/minecraft/world/phys/Vec3;)Z","f(Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;)Z","a(Lnet/minecraft/world/phys/Vec3;D)Z","e(Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;)Ljava/util/ArrayList;","a(Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lme/octo/client/utils/player/pathfinder/IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI$IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll;)Z","a(Lme/octo/client/utils/player/pathfinder/IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI$IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll;)Z",
                "a(Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;IDDZD)Z","a(Lme/octo/client/IIIIIllIIlIIlllIIllllllIllIlIlIllllllllIIIIlIlIIIIlIlIlIlIllIlIIIIIIlllIIIIllIlllIlll;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;IDDZDILjava/lang/Object;)Z","a(Lnet/minecraft/world/phys/Vec3;Lme/octo/client/utils/player/pathfinder/IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI$IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll;Lnet/minecraft/world/phys/Vec3;)Z","a(Lme/octo/client/IIIIIllIIlIIlllIIllllllIllIlIlIllllllllIIIIlIlIIIIlIlIlIlIllIlIIIIIIlllIIIIllIlllIlll;Lnet/minecraft/world/phys/Vec3;Lme/octo/client/utils/player/pathfinder/IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI$IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll;Lnet/minecraft/world/phys/Vec3;ILjava/lang/Object;)Z","a(Lme/octo/client/utils/player/pathfinder/IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI$IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll;Lnet/minecraft/world/phys/Vec3;)Z","a(Ljava/util/ArrayList;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;ZD)Ljava/util/ArrayList;","f()D","a(Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;)F","a(Ljava/lang/Throwable;)Ljava/lang/Throwable;"};
            walker=unit(jar,WALK,Set.of(),Host.class,specs);
            var map=new Geometry(true);
            for(Query q:Query.values()){
                String spec=specs[q.ordinal()];
                int k=spec.indexOf('(');
                String desc=map.mapMethodDesc(spec.substring(k));
                var matches=Arrays.stream(walker.getDeclaredMethods()).filter(m->m.getName().equals(spec.substring(0,k))
                    && Type.getMethodDescriptor(m).equals(desc)).toList();
                check(matches.size()==1,q);
                var method=matches.getFirst();method.setAccessible(true);queries.put(q,method);
            }
        }
    }
    void walls(Plan t){
        if(t.noLevel||t.halfSpace<=0)return;
        double h=t.halfSpace;
        for(int side=0;side<(t.oneSided?1:2);side++){
            double lo=side==0?h:-h-1;
            client.level.terrain.add(t.wallsAlongZ?Shapes.box(lo,64,-12,lo+1,67,12):Shapes.box(-12,64,lo,12,67,lo+1));
        }
    }
    static int bits(boolean[] keys){
        int result=0;
        for(int i=0;i<4;i++)if(keys[i])result|=1<<i;
        return result;
    }
    record Reaction(Object value,boolean same,int prior,boolean blocked,double rise,int calls,
                  int contacts,int guards,String fault,List<Object> log){
        String brief(){return value+" prior="+prior+" ticks="+calls+" probes="+contacts+" "+fault;}
    }
    @SuppressWarnings({"rawtypes","unchecked"})
    Reaction evaluate(Plan t)throws Exception{
        plan=t;calls=guards=0;reset(t);walls(t);
        rise.setDouble(null,-.125);set.invoke(simulator,t.blocked);
        Host h=(Host)walker.getConstructor().newInstance();
        h.world=new WalkerClient();h.world.player=t.noPlayer?null:new WalkerPlayer();
        client.player=h.world.player;h.world.level=client.level;
        h.margin=t.margin;h.sideOffset=t.offsetSide;h.tickLimit=t.observedTicks;h.cursor=t.cursor;
        Node start=new Node(0,t.start,Kind.WALK),end=new Node(1,t.end,t.second?Kind.OTHER:Kind.WALK);
        Node next=new Node(2,t.extra,t.second?Kind.OTHER:Kind.WALK);
        if(!t.noRoute)h.route=List.of(start,end,next);
        List<Node> upcoming=t.count<1?List.of():t.count<2?List.of(end):List.of(end,next);
        ArrayList<Vec3> points=new ArrayList<>();
        for(int i=0;i<t.count;i++)points.add(t.nullAt==i?null:t.position.add(0,t.incrementY*(i+1),(i+1)*t.spacing));
        if(t.wrongType)((ArrayList)points).add("wrong");
        List<?> initial=new ArrayList<>(points);
        Method m=queries.get(t.query);
        String fault="ok";
        Object result=null;
        try{
            result=switch(t.query){
                case SELECT -> m.invoke(h,t.start,t.end,upcoming,t.position);
                case ROUTE -> m.invoke(h,t.position);
                case NARROW,KEYS -> m.invoke(h,t.start,t.end,t.position);
                case PROBE -> m.invoke(h,t.position,t.probeRadius);
                case ADJUST -> m.invoke(h,t.start,t.end,end);
                case EXEMPT -> m.invoke(h,end);
                case REACH -> m.invoke(h,t.position,t.end,t.velocity,t.ticks,t.radius,t.limit,t.ignoreHeight,t.margin);
                case REACH_MASK -> m.invoke(null,h,t.position,t.end,t.velocity,t.ticks,t.radius,t.limit,t.ignoreHeight,t.margin,t.mask,null);
                case EXTEND -> m.invoke(h,t.position,end,t.velocity);
                case EXTEND_MASK -> m.invoke(null,h,t.position,end,t.velocity,t.mask,null);
                case FROM -> m.invoke(h,start,t.end);
                case FILTER -> m.invoke(h,points,t.position,t.velocity,t.ignoreHeight,t.margin);
            };
        }catch(InvocationTargetException ex){
            Throwable cause=ex.getCause();
            if(cause==FAILURE)fault="injected";
            else if(t.guard==1 && t.query==Query.SELECT && cause instanceof ClassCastException)fault="node-cast";
            else if(t.guard==1 && t.query==Query.FILTER && cause instanceof NoSuchElementException)fault="empty-first";
            else if(t.guard==1 && t.query==Query.FILTER && cause instanceof ArrayIndexOutOfBoundsException)fault="zero-length";
            else if(t.wrongType && cause instanceof ClassCastException)fault="sample-cast";
            else if(t.noShapes && cause instanceof NullPointerException && cause.getMessage().contains("getBlockCollisions(...)"))fault="collisions";
            else if(t.nullAt>=0 && cause instanceof NullPointerException && cause.getMessage().contains("get(...)"))fault="point";
            else throw ex;
        }
        check(initial.equals(points),"mutated inputs");
        return new Reaction(result,result==points,bits(h.previous),(boolean)get.invoke(simulator),rise.getDouble(null),
            calls,contacts,guards,fault,log);
    }
    public record Trace(int cases,int ticks,int contacts,int narrow,int selected,int moving,int back,
        int reachable,int filtered,int same,int invalid,int injected,int differences,String sha256){}
    private static class Matrix {
        final WalkSegmentProbe original,other;
        final MessageDigest digest=MessageDigest.getInstance("SHA-256");
        int cases,ticks,contacts,narrow,selected,moving,back,reachable,filtered,same,invalid,injected,differences;
        final Map<String,Integer> changed=new TreeMap<>();
        Matrix(Path ref,Path built)throws Exception{
            original=new WalkSegmentProbe(ref);other=built==null?null:new WalkSegmentProbe(built);
        }
        void hash(String value){digest.update(value.getBytes(StandardCharsets.UTF_8));}
        void coord(double v){hash(Math.round(v*1e8)+";");}
        Reaction sample(String group,Plan p)throws Exception{
            Reaction a=original.evaluate(p),b=other==null?a:other.evaluate(p);
            if(!a.equals(b)){
                changed.merge(p.query+"."+a.fault,1,Integer::sum);
                if(differences++<3)System.out.println("first "+p.query+" "+group+" expected="+a.brief()+" actual="+b.brief());
            }
            ticks+=a.calls;contacts+=a.contacts;
            if(a.fault.equals("injected"))injected++;
            else if(!a.fault.equals("ok"))invalid++;
            else switch(p.query){
                case SELECT -> {if(a.value instanceof Pair)selected++;}
                case NARROW,ROUTE -> {if(Boolean.TRUE.equals(a.value))narrow++;}
                case KEYS -> {if(a.prior==1)moving++;if(a.prior==2)back++;}
                case FILTER -> {if(((List<?>)a.value).size()<p.count)filtered++;if(a.same)same++;}
                case EXTEND,EXTEND_MASK,FROM,REACH,REACH_MASK -> {if(Boolean.TRUE.equals(a.value))reachable++;}
                default -> {}
            }
            hash((++cases)+"|"+group+"|"+p.query+"|"+a.value+"|"+a.fault+"|"+a.same+"|"+a.prior+"|"+a.blocked+"|");
            coord(a.rise);
            for(Object entry:a.log){
                if(entry instanceof AABB box){
                    hash("B");coord(box.minX);coord(box.minY);coord(box.minZ);coord(box.maxX);coord(box.maxY);coord(box.maxZ);
                }else hash(entry+"|");
            }
            hash("\n");
            return a;
        }
        void controls()throws Exception{
            var t=new Plan();
            var pair=sample("between",t);
            check(new Pair<>(t.start,t.end).equals(pair.value) && pair.contacts==3,pair);
            t.query=Query.NARROW;t.oneSided=true;
            var one=sample("single",t);
            check(Boolean.FALSE.equals(one.value) && one.contacts==3,one);
            t.halfSpace=.24;
            var middle=sample("blocked",t);
            check(Boolean.FALSE.equals(middle.value) && middle.contacts==1,middle);
            t=new Plan();t.query=Query.SELECT;t.start=new Vec3(-1,64,0);t.end=t.position;
            var next=sample("corner",t);
            check(new Pair<>(t.end,t.extra).equals(next.value),next);
            t.second=true;
            check(sample("other",t).value==null,"lookahead kind");
            t=new Plan();t.query=Query.KEYS;
            for(float yaw:new float[]{0,80,80.01F,134.99F,135,180,-180}){
                t.yaw=yaw;
                var keys=sample("yaw",t);
                check(keys.prior==(Math.abs(yaw)<=80?1:Math.abs(yaw)>=135?2:0),keys);
            }
            t.velocity=new Vec3(0,0,Math.nextUp(.08));
            check(sample("speed",t).prior==0,"moving backward");
            t.end=t.start;
            check(sample("zero",t).prior==0,"degenerate segment");
            t=new Plan();t.query=Query.REACH;t.halfSpace=0;t.end=new Vec3(0,64,.65);t.ticks=1;
            check(Boolean.FALSE.equals(sample("strict",t).value),"strict radius");
            t.end=new Vec3(0,64,Math.nextDown(.65));
            check(Boolean.TRUE.equals(sample("inside",t).value),"inside radius");
            t.query=Query.FILTER;t.obstacle=1;t.offset=1.65;t.observedTicks=30;
            var prefix=sample("prefix",t);
            check(prefix.value.equals(List.of(new Vec3(0,64,.75),new Vec3(0,64,1.5))) && !prefix.same,prefix);
            t.observedTicks=0;
            var first=sample("fallback",t);
            check(first.value.equals(List.of(new Vec3(0,64,.75))) && !first.same,first);
            t.count=0;
            check(sample("empty",t).same,"empty input identity");
            t=new Plan();t.query=Query.EXTEND;t.end=new Vec3(0,64.5,1.75);t.halfSpace=0;t.obstacle=.5;t.offset=.87;
            check(Boolean.TRUE.equals(sample("step",t).value),"step up");
        }
        void edges()throws Exception{
            for(double h:new double[]{0,.19,.27,.3,.48,.75,.75000001,1})
            for(int i=0;i<32;i++){
                for(Query q:new Query[]{Query.SELECT,Query.ROUTE,Query.NARROW,Query.PROBE,Query.ADJUST,Query.EXEMPT}){
                    var t=new Plan();t.query=q;t.halfSpace=h;t.oneSided=(i&1)>0;t.wallsAlongZ=(i&2)>0;
                    t.second=(i&4)>0;t.cursor=(i%5)-1;t.noRoute=i%23==0;t.wasGrounded=i%5!=1;
                    t.inWater=i%7==2;t.inLava=i%11==0;t.noPlayer=i%29==0;t.noLevel=i%17==0;
                    t.count=i%4;t.offsetSide=i%3==0?.35:.48;t.probeRadius=(i%6)*.1;
                    double z=new double[]{0,Math.nextDown(1e-6),1e-6,.2,2.4,Math.nextUp(2.4),3,6}[i%8];
                    t.start=new Vec3(-1,64,z);t.end=new Vec3(0,64,z);
                    sample("edge",t);
                }
            }
            for(int n=0;n<256;n++){
                var t=new Plan();t.query=Query.REACH_MASK;t.mask=n;t.ticks=n%5-1;t.radius=.4;t.limit=.3;
                t.end=new Vec3(0,(n&1)==0?64:64.875,(n&2)==0?.55:2);t.ignoreHeight=true;
                t.obstacle=(n&4)==0?.5:1;t.offset=.875;t.observedTicks=12;
                sample("mask",t);
            }
            for(Query q:Query.values())for(int n=0;n<12;n++)for(int j=0;j<4;j++){
                var t=new Plan();t.query=q;t.guard=n;t.mask=j*62;t.count=j;
                t.usePlayerSpeed=true;t.velocity=new Vec3(0,0,.04);t.noVelocity=j==0;t.yaw=j*90;
                t.observedTicks=j+2;t.halfSpace=j%2==1?.36:0;t.obstacle=j*.25;t.offset=.85;
                sample("guard",t);
            }
        }
        void holdout()throws Exception{
            var random=new Random(0x731223061L);
            for(int i=0;i<2660;i++){
                var t=new Plan();t.query=Query.values()[i%Query.values().length];
                t.halfSpace=random.nextDouble(.25,.9);t.offsetSide=random.nextDouble(.2,.9);
                t.wallsAlongZ=random.nextBoolean();t.oneSided=random.nextBoolean();t.margin=random.nextDouble(0,.24);
                t.obstacle=random.nextDouble(0,1.3);t.ceiling=i%11==0?2.125:0;t.offset=random.nextDouble(.55,2);
                t.count=i%7;t.cursor=i%4;t.second=i%8==0;t.noLevel=i%59==0;t.noPlayer=i%61==0;t.noSpeed=i%73==0;
                t.sprint=random.nextBoolean();t.observedTicks=i%14;t.ticks=i%9;t.mask=random.nextInt();t.ignoreHeight=i%3==0;
                t.velocity=new Vec3(random.nextDouble(-.1,.1),random.nextDouble(-.1,.2),random.nextDouble(-.2,.2));
                t.yaw=random.nextFloat(-360,360);t.width=random.nextFloat(.2f,1.1f);t.wasGrounded=random.nextBoolean();
                t.start=new Vec3(random.nextDouble(-2,2),64,random.nextDouble(-2,0));
                t.end=new Vec3(random.nextDouble(-1.1,1.1),64+random.nextDouble(-.12,.12),random.nextDouble(0,3));
                t.spacing=random.nextDouble(.2,1.2);t.incrementY=random.nextDouble(-.5,.5);
                sample("holdout",t);
            }
        }
        void errors()throws Exception{
            for(var q:Query.values()){
                var t=new Plan();t.query=q;t.count=2;t.obstacle=1;t.offset=1;t.observedTicks=4;t.ticks=3;
                var base=sample("base",t);
                for(int i=1;i<=base.log.size();i++){
                    t.fail=i;
                    var fault=sample("injected",t);
                    check(fault.log.size()==i && fault.fault.equals("injected"),fault);
                }
            }
            var t=new Plan();t.guard=1;
            check(sample("node",t).fault.equals("node-cast"),"alternate cast");
            t.query=Query.FILTER;check(sample("zero-length",t).fault.equals("zero-length"),"alternate array");
            t.count=0;check(sample("empty-first",t).fault.equals("empty-first"),"alternate empty");
            t.guard=0;t.count=1;t.nullAt=0;
            check(sample("point",t).fault.equals("point"),"null sample");
            t.nullAt=-1;t.wrongType=true;check(sample("type",t).fault.equals("sample-cast"),"non-point");
            t.query=Query.PROBE;t.noShapes=true;
            check(sample("null-shapes",t).fault.equals("collisions"),"null iterable");
        }
        Trace all()throws Exception{
            controls();edges();holdout();errors();
            var result=new Trace(cases,ticks,contacts,narrow,selected,moving,back,reachable,filtered,same,invalid,injected,
                differences,HexFormat.of().formatHex(digest.digest()));
            System.out.println("changed "+changed);System.out.println(result);
            check(differences==0,result);return result;
        }
    }
    public static Trace segments(Path ref,Path rebuilt)throws Exception{return new Matrix(ref,rebuilt).all();}
    public static void main(String... args)throws Exception{
        segments(Path.of(args[0]),Path.of(args[1]));
        System.out.println("PASS WALK narrow segments, angle selection, reachable prefixes and collision geometry");
    }
}
