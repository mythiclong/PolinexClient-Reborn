import it.unimi.dsi.fastutil.longs.Long2ByteOpenHashMap;
import java.io.PrintStream;
import java.lang.reflect.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.Path;
import java.security.MessageDigest;
import java.util.*;
import java.util.jar.JarFile;
import kotlin.Pair;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.phys.AABB;
import org.objectweb.asm.*;
import org.objectweb.asm.commons.ClassRemapper;
import org.objectweb.asm.commons.Remapper;
import org.objectweb.asm.tree.*;
import static org.objectweb.asm.Opcodes.*;

/** Ground selection on typed terrain. Keep the archive's coordinate operations,
 * bounds, node, surface centers, squared distances and comparator. Supply an
 * entity box, classified terrain and level states without running a client.
 */
public final class PackedSupportProbe {
    static final PrintStream OUT=System.out;
    static final String SELF="PackedSupportProbe",G=NeighborScoreProbe.G,P=NeighborScoreProbe.PACK,
            SORT="me/octo/client/utils/player/pathfinder/IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI$IlIllIIllIIIlllIlIIlIlIIIIIIlIIlIIlllIIIlIllIllllIlIIlIIlllIIIllIllIllIIlIIIlllllIllI",ENTITY="net/minecraft/world/entity/Entity";
    static final List<String> log=SnowRouteProbe.log;
    static final Stop LIMIT=new Stop(),FAULT=new Stop();
    static final class Stop extends RuntimeException {}
    static int comparisons;
    static void check(boolean ok,Object why){if(!ok)throw new AssertionError(why);}
    public static void comparison(){
        // The original alternate mode jumps to the outer loop comparison without incrementing.
        if(++comparisons>8)throw LIMIT;
    }
    public static final class Actor {
        final AABB box;final double y;
        Actor(AABB box,double y){this.box=box;this.y=y;}
        public AABB getBoundingBox(){log.add("box");return box;}
        public double getY(){log.add("y");return y;}
    }
    static final Remapper names=new Remapper(ASM9){
        public String map(String name){
            return switch(name){
                case ENTITY -> SELF+"$Actor";
                case SnowRouteProbe.MC,SnowRouteProbe.LEVEL -> SnowRouteProbe.NAMES.map(name);
                default -> name;
            };
        }
        public String mapFieldName(String owner,String name,String desc){
            if(owner.equals(SnowRouteProbe.TERRAIN)||owner.equals(SnowRouteProbe.MATH))
                return SnowRouteProbe.NAMES.mapFieldName(owner,name,desc);
            return name;
        }
    };
    static void put(NeighborScoreProbe.Loader loader,ClassNode c,Remapper mapping){
        ClassWriter writer=new ClassWriter(ClassWriter.COMPUTE_MAXS);
        c.accept(new ClassRemapper(writer,mapping));
        loader.definitions.put(c.name.replace('/','.'),writer.toByteArray());
    }
    static ClassNode read(NeighborScoreProbe.Loader loader,String owner){
        ClassNode c=new ClassNode();
        new ClassReader(loader.definitions.get(owner.replace('/','.'))).accept(c,ClassReader.SKIP_DEBUG);
        return c;
    }
    static NeighborScoreProbe.Loader project(Path path)throws Exception{
        var loader=new NeighborScoreProbe.Loader(path,true);
        try(JarFile jar=new JarFile(path.toFile())){
            ClassNode solver=read(loader,G),full=SnowRouteProbe.read(jar,G);
            MethodNode nearest=SnowRouteProbe.require(full,"a","(Lnet/minecraft/core/BlockPos;)Lnet/minecraft/core/BlockPos;");
            AbstractInsnNode comparison=Arrays.stream(nearest.instructions.toArray())
                    .filter(i->i.getOpcode()==IF_ICMPGE||i.getOpcode()==IF_ICMPLT).findFirst().orElseThrow();
            check(comparison.getPrevious().getOpcode()==ICONST_3,"outer X comparison");
            nearest.instructions.insertBefore(comparison,new MethodInsnNode(INVOKESTATIC,SELF,"comparison","()V",false));
            solver.methods.add(nearest);
            solver.methods.add(SnowRouteProbe.require(full,"a","(Lnet/minecraft/world/entity/Entity;)Lnet/minecraft/core/BlockPos;"));
            solver.methods.add(SnowRouteProbe.require(full,"i","()Lnet/minecraft/client/multiplayer/ClientLevel;"));
            SnowRouteProbe.access(solver);put(loader,solver,names);
            ClassNode packed=read(loader,P);
            packed.fields.add(new FieldNode(ACC_PUBLIC|ACC_STATIC,"c","Ljava/lang/String;",null,null));
            packed.methods.add(SnowRouteProbe.require(SnowRouteProbe.read(jar,P),"a","(Lnet/minecraft/core/BlockPos;)J"));
            put(loader,packed,names);
            put(loader,SnowRouteProbe.terrain(jar),SnowRouteProbe.NAMES);
            put(loader,SnowRouteProbe.body(jar,SnowRouteProbe.MATH,Set.of("IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl"),"b","(Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;)D"),SnowRouteProbe.NAMES);
            try(var file=jar.getInputStream(jar.getJarEntry(SORT+".class"))){
                loader.definitions.put(SORT.replace('/','.'),file.readAllBytes());
            }
        }
        return loader;
    }
    static long key(BlockPos p){return NeighborScoreProbe.key(p.getX(),p.getY(),p.getZ());}
    static final class Ground extends Long2ByteOpenHashMap {
        final Long2ByteOpenHashMap blocks=new Long2ByteOpenHashMap();
        int queries,fail;
        public void clear(){log.add("clear");super.clear();}
        public byte get(long p){
            log.add("get "+p);
            if(++queries==fail)throw FAULT;
            check(queries<=4500,"terrain loop");
            byte value=blocks.get(p);put(p,value);return value;
        }
    }
    static final class Closed extends HashMap<Long,Object>{
        boolean fail;
        public boolean containsKey(Object key){
            log.add("closed "+key);if(fail)throw FAULT;
            return super.containsKey(key);
        }
    }
    record Observation(String value,List<String> calls,int cached,int reads,int guards){
        String brief(){return value+" "+calls.subList(0,Math.min(6,calls.size()))+" reads="+reads+" checks="+guards;}
    }
    interface Scene {Object apply(Run run)throws Exception;}
    static final class Run {
        final NeighborScoreProbe.Run state;
        final Method column,nearest,under,x,z;
        final Constructor<?> bounds;
        final Ground ground=new Ground();
        final Closed closed=new Closed();
        final Comparator<Object> order;
        final SnowRouteProbe.Level level=new SnowRouteProbe.Level();
        SnowRouteProbe.Sample sample;
        @SuppressWarnings("unchecked")
        Run(Path archive)throws Exception{
            var loader=project(archive);
            state=new NeighborScoreProbe.Run(loader);
            loader.type(P).getField("c").set(null,"pos");
            for(String name:List.of(SnowRouteProbe.TERRAIN,SnowRouteProbe.MATH)){
                Class<?> cls=loader.type(name);cls.getField("INSTANCE").set(null,cls.getConstructor().newInstance());
            }
            order=(Comparator<Object>)loader.type(SORT).getConstructor().newInstance();
            column=NeighborScoreProbe.method(state.solver,"a",long.class,state.delta);
            nearest=NeighborScoreProbe.method(state.solver,"a",BlockPos.class);
            under=NeighborScoreProbe.method(state.solver,"a",Actor.class);
            x=NeighborScoreProbe.method(state.delta,"a");z=NeighborScoreProbe.method(state.delta,"c");
            bounds=loader.type(NeighborScoreProbe.A).getConstructor(int.class,int.class,int.class,int.class);
            state.set("IIlllllIlIlIIIIIlIIlllllIIIIllIlIIIIllIIllIIIIllIIIIIIIIlllIllIllIlIllIIlllIlllIlIlll",ground);state.set("IIIlIIIIIlIllIIllIlIIllIIllIlllIllIIIllIlIlIlIIIIIllIIIIlIlllIIIIIllIIlIIlIllIllIIIll",closed);
        }
        void limit(int maxX,int minX,int maxZ,int minZ)throws Exception{
            state.set("IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll",bounds.newInstance(maxX,minX,maxZ,minZ));
        }
        void reset()throws Exception{
            comparisons=0;state.guard.invoke(null,0);
            limit(Integer.MAX_VALUE,Integer.MIN_VALUE,Integer.MAX_VALUE,Integer.MIN_VALUE);
            ground.clear();ground.put(529L,(byte)3);ground.blocks.clear();ground.queries=0;ground.fail=0;
            closed.clear();closed.fail=false;
            SnowRouteProbe.client.level=level;
            SnowRouteProbe.sample=sample=new SnowRouteProbe.Sample();log.clear();
        }
        void at(BlockPos p,int terrain){ground.blocks.put(key(p),(byte)terrain);}
        void ladder(BlockPos p,int n){for(int i=0;i<n;i++)sample.at(p.above(i),Blocks.LADDER.defaultBlockState());}
        Object scan(BlockPos p,int dx,int dz)throws Exception{
            return column.invoke(state.grid,key(p),state.direction(dx,101,dz));
        }
        Object near(BlockPos p)throws Exception{return nearest.invoke(state.grid,p);}
        Object feet(AABB box,double y)throws Exception{return under.invoke(state.grid,new Actor(box,y));}
        Observation run(Scene scene)throws Exception{
            reset();String value;
            try{
                Object answer=scene.apply(this);
                if(answer instanceof BlockPos pos)value="at "+pos.toShortString();
                else if(answer==null)value="empty";
                else if(answer instanceof Integer n)value="cmp "+n;
                else{
                    Object delta=state.offset.invoke(answer);
                    value="node "+state.describe(answer)+" "+x.invoke(delta)+"/"+z.invoke(delta);
                }
            }catch(Throwable wrapped){
                Throwable t=wrapped instanceof InvocationTargetException?wrapped.getCause():wrapped;
                if(t==LIMIT)value="bounded";
                else if(t==FAULT)value="fault";
                else if(t instanceof ClassCastException||t instanceof NullPointerException)value=t.getClass().getSimpleName();
                else throw wrapped;
            }
            return new Observation(value,List.copyOf(log),ground.size(),ground.queries,comparisons);
        }
    }
    public record Trace(int cases,int nodes,int supports,int reads,int level,int limits,int faults,
                        int differences,int answers,int calls,String sha256){}
    static final class Matrix {
        final Run left,right;
        final MessageDigest digest;
        final Map<String,Integer> changed=new TreeMap<>(),groups=new TreeMap<>();
        final BlockPos from=new BlockPos(-13,67,-11);
        final AABB small=new AABB(-12.9,68,-10.9,-12.2,69,-10.5);
        int cases,nodes,supports,reads,level,limits,faults,differences,answers,calls;
        Matrix(Path a,Path b)throws Exception{
            left=new Run(a);right=b==null?null:new Run(b);
            digest=MessageDigest.getInstance("SHA-256");
        }
        Observation one(String id,Scene scene)throws Exception{
            Observation a=left.run(scene);
            cases++;groups.merge(id,1,Integer::sum);
            if(a.value.startsWith("node"))nodes++;
            if(a.value.startsWith("at"))supports++;
            if(a.value.equals("fault"))faults++;
            if(a.value.equals("bounded")){limits++;check(id.equals("bounded"),id);}
            if(a.value.endsWith("Exception"))check(id.startsWith("invalid"),id+" "+a.brief());
            reads+=a.reads;for(String s:a.calls)if(s.startsWith("state:"))level++;
            digest.update((id+" "+a+"\n").getBytes(StandardCharsets.UTF_8));
            if(right!=null){
                Observation b=right.run(scene);
                if(!a.equals(b)){
                    differences++;if(!a.value.equals(b.value))answers++;
                    if(!a.calls.equals(b.calls))calls++;
                    if(changed.merge(id,1,Integer::sum)==1)OUT.println("first "+id+" "+a.brief()+" vs "+b.brief());
                }
            }
            return a;
        }
        void columns()throws Exception{
            BlockPos p=from.east();
            for(int dy:new int[]{1,0,-1,-19,-20,-21}){
                Observation a=one("edge",r->{r.at(p.above(dy),1);return r.scan(from,1,0);});
                check(a.value.startsWith("node")== (dy>=-20),a);
                if(dy<=-20)OUT.println("drop "+dy+" "+a.brief());
            }
            for(int dx:new int[]{-1,0,1})for(int dz:new int[]{-1,0,1})if(dx!=0||dz!=0){
                BlockPos q=from.offset(dx,0,dz);
                for(int dy=-22;dy<=2;dy++)for(int option=0;option<13;option++){
                    int offset=dy,k=option;
                    one("column",r->{
                        BlockPos b=q.above(offset);
                        r.at(b,k==1?5:k==2?4:k==3?14:1);
                        switch(k){
                            case 4 -> r.at(b.above(),4);
                            case 5 -> r.at(b.above(),1);
                            case 6 -> r.at(b.above(2),4);
                            case 7 -> r.at(q.above(2),1);
                            case 8 -> r.at(from.above(3),1);
                            case 9 -> r.closed.put(key(b),null);
                            case 10 -> r.closed.put(key(q),null);
                            case 11 -> r.ground.fail=3;
                            case 12 -> r.closed.fail=true;
                        }
                        return r.scan(from,dx,dz);
                    });
                }
            }
            for(int i=-128;i<=127;i++){
                int code=i;
                one("byte",r->{r.at(p,code);return r.scan(from,1,0);});
            }
            for(int mode:new int[]{0,1,-7})for(int x:new int[]{-33554432,-1,0,33554431})
                for(int z:new int[]{-33554432,-1,0,33554431})for(int edge=-1;edge<=1;edge++){
                    BlockPos q=new BlockPos(x,2047,z);
                    int margin=edge;
                    one("bounds",r->{
                        r.limit(x+margin,x-margin,z+margin,z-margin);
                        r.at(q,1);r.state.guard.invoke(null,mode);return r.scan(q.west(),1,0);
                    });
                    one("z-bounds",r->{
                        r.limit(x,x,z+margin,z-margin);
                        r.at(q.above(),1);r.state.guard.invoke(null,mode);return r.scan(q.south(),0,-1);
                    });
                }
            one("invalid-direction",r->r.column.invoke(r.state.grid,key(from),null));
        }
        void nearest()throws Exception{
            Observation empty=one("empty",r->r.near(from));
            check(empty.reads==125&&empty.value.equals("empty")&&empty.guards==6,empty);
            var tie=one("tie",r->{r.at(from.east(),1);r.at(from.west(),1);return r.near(from);});
            check(tie.value.equals("at "+from.west().toShortString()),tie);
            OUT.println("tie "+tie.brief());
            for(int dx=-2;dx<=2;dx++)for(int dz=-2;dz<=2;dz++)for(int dy=-2;dy<=2;dy++){
                BlockPos q=from.offset(dx,dy,dz);
                Observation only=one("single",r->{r.at(q,1);return r.near(from);});
                check(only.value.equals("at "+q.toShortString()),only);
                check(only.calls.stream().filter(t->t.startsWith("state:")).count()==1,only);
            }
            for(int i=0;i<240;i++){
                int seed=i;
                one("snow",r->{
                    var random=new SplittableRandom(938433+seed);
                    for(int k=0;k<30;k++){
                        BlockPos q=from.offset(random.nextInt(-2,3),random.nextInt(-2,3),random.nextInt(-2,3));
                        r.at(q,random.nextInt(0,16));
                        r.sample.at(q,k%3==0?Blocks.STONE.defaultBlockState():SnowRouteProbe.snow(random.nextInt(1,9)));
                    }
                    return r.near(from);
                });
            }
            for(int i:new int[]{1,2,70,124,125})
                check(one("interrupt",r->{r.ground.fail=i;return r.near(from);}).value.equals("fault"),i);
            for(int mode:new int[]{1,-1,Integer.MIN_VALUE}){
                var result=one("bounded",r->{r.state.guard.invoke(null,mode);return r.near(from);});
                check(result.value.equals("bounded")&&result.calls.equals(List.of("clear"))&&result.guards==9,result);
            }
            check(one("invalid-from",r->r.near(null)).calls.isEmpty(),"null from");
        }
        void boxes()throws Exception{
            for(int drop:new int[]{0,1,2,19,128,255,256,257}){
                BlockPos b=from.below(drop);
                var test=one("depth",r->{r.at(b,1);return r.feet(small,68);});
                check(test.value.equals(drop==257?"empty":"at "+b.toShortString()),test);
                if(drop>=256)OUT.println("depth "+drop+" "+test.brief());
                for(int size=0;size<4;size++){
                    int n=size;
                    var ladder=one("ladder",r->{r.ladder(b,n);return r.feet(small,68);});
                    check(ladder.value.equals(drop!=257&&n==3?"at "+b.toShortString():"empty"),ladder);
                }
            }
            for(double y:new double[]{67.99,68,Math.nextDown(68.01),68.01,Math.nextUp(68.01),68.1,-0.02,0,0.01}){
                BlockPos expected=BlockPos.containing(small.minX,y-0.01,small.minZ);
                var observation=one("epsilon",r->{r.at(expected,1);return r.feet(small,y);});
                check(observation.value.equals("at "+expected.toShortString()),observation);
            }
            for(double minX:new double[]{-1.0,-.8,-.5,-.2,0.0})for(double minZ:new double[]{-.98,-.5,-.12,0.0})
                for(double maxX:new double[]{0,.21,.5,.75,2.125})for(double maxZ:new double[]{0,.5,.87,1.9}){
                    AABB box=new AABB(minX,700,minZ,maxX,701,maxZ);
                    for(int choice:new int[]{0,1,2}){
                        one("area",r->{
                            for(double x:new double[]{minX,maxX})for(double z:new double[]{minZ,maxZ}){
                                BlockPos base=BlockPos.containing(x,67,z);
                                if(choice==0)r.at(base,1);
                                else if(choice==1)r.at(base.below(x==minX?1:0),3);
                                else if(z==maxZ)r.ladder(base,3);
                                else r.at(base.below(1),1);
                            }
                            return r.feet(box,68);
                        });
                    }
                }
            for(int code:new int[]{0,1,4,5,8,14})for(int foot:new int[]{0,1,4,5})for(int head:new int[]{0,1,4,5}){
                one("under",r->{
                    r.at(from,code);r.at(from.above(),foot);r.at(from.above(2),head);
                    r.at(from.below(4),1);
                    return r.feet(small,68);
                });
            }
            check(one("no-entity",r->r.under.invoke(r.state.grid,(Object)null)).calls.isEmpty(),"no entity");
            check(one("invalid-box",r->r.feet(null,68)).value.equals("NullPointerException"),"null box");
            for(AABB box:List.of(small,new AABB(-.75,67,-.75,.4,68,.4))){
                var wrong=one("invalid-unweighted",r->{r.state.guard.invoke(null,1);return r.feet(box,68);});
                check(wrong.value.equals("ClassCastException")&&wrong.reads==0,wrong);
            }
            var values=new ArrayList<Object>();
            for(Double d:new Double[]{null,Double.NaN,-0.0,0.0,1.0,-1.0,Double.POSITIVE_INFINITY,Double.NEGATIVE_INFINITY})
                values.add(new Pair<>(from,d));
            values.add(null);values.add(new Pair<>(from,3L));values.add(from);
            for(Object a:values)for(Object b:values)
                one("invalid-comparator-or-value",r->r.order.compare(a,b));
        }
        Trace all()throws Exception{
            columns();nearest();boxes();
            Trace result=new Trace(cases,nodes,supports,reads,level,limits,faults,differences,answers,calls,
                    HexFormat.of().formatHex(digest.digest()));
            OUT.println("groups "+groups);OUT.println("changed "+changed);OUT.println(result);
            check(differences==0,result);return result;
        }
    }
    public static Trace support(Path first,Path second)throws Exception{return new Matrix(first,second).all();}
    public static void main(String[] args)throws Exception{
        net.minecraft.SharedConstants.tryDetectVersion();net.minecraft.server.Bootstrap.bootStrap();
        support(Path.of(args[0]),Path.of(args[1]));
        OUT.println("PASS column bounds, clearance, nearest surfaces, overlap order and ladders");
    }
}
