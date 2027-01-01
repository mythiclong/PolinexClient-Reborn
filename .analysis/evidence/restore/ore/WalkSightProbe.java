import java.lang.reflect.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.Path;
import java.security.MessageDigest;
import java.util.*;
import java.util.jar.JarFile;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.objectweb.asm.ClassWriter;
import org.objectweb.asm.Opcodes;
import org.objectweb.asm.Type;
import org.objectweb.asm.commons.ClassRemapper;
import org.objectweb.asm.commons.Remapper;

/** Retain both controller methods and the distance and position helpers.
 * Use Minecraft's traversal and voxel intersection against controlled cells.
 * Also script exact hit locations for one-ULP threshold checks. */
public final class WalkSightProbe extends ClassLoader {
    static final String WALK="me/octo/client/IIIIIllIIlIIlllIIllllllIllIlIlIllllllllIIIIlIlIIIIlIlIlIlIllIlIIIIIIlllIIIIllIlllIlll",MATH="me/octo/client/utils/IlIIIllIllIIIIIIIIllIIIIIlIlIIIlIllIlllIlIlIlIIIllIlIIIlIIlIlIllIllIIlllIlllIllllIlIl",POSITION="me/octo/client/utils/player/IIlllIlIIIlllllllIIlllllIIIlIIllIIlllIlllllIIlIllllIIlllIIllllIIlIlIllllIllIlllllIlll",PROVIDER="me/octo/client/utils/llIIlIllllIllllIlIIIlllIllllIlllIlIllIIIIlIlIlllIIIllIIlllIIllllIlllIIIllIlIIIIIIIlll";
    static final String CLIP="net/minecraft/world/level/ClipContext";
    static final Map<String,String> MEMORY=Map.of(
        "lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI","client","IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll","cursor","lIlIIllIIIIIIIIlIllIllIllIIIlIlllIlIlIllIlIIlllIllIIIllllllIlIlIIlIIIllIIIlIIlIIIIlll","fixed","IlIIlllIllIIlIlllIlIIlIIlIIIlllIIIllIlIllllllIlllIIIIIIlIlIIIIllIIlllIIlIlIIIIlllllII","target",
        "IIlllllIlIIlIllIllllIlIIlIIIlllllIIllIlIlIlIIIIlllIIlllIllIllIIIIIllllIIIIllllIIlIlII","ahead","IIlllllIlIlIIIIIlIIlllllIIIIllIlIIIIllIIllIIIIllIIIIIIIIlllIllIllIlIllIIlllIlllIlIlll","cachedCursor","llIlIIlIlIIllIlIIIlIIlIlIIIlIlIIIIIIIIIllllIlIllIIlIIlIllIIIIIIlIlIllIIIllIlllllIlllI","cachedTick","lIllIIllIlllIlIlllIllIlIlIIIllllllllllIlllIllIlIIlIIlllIlIIlllIlIIIlllIIllIIllIllIlII","cached");
    static final Map<String,Class<?>> TYPES=Map.ofEntries(
        Map.entry("net/minecraft/world/entity/Entity",Entity.class),
        Map.entry("net/minecraft/client/player/LocalPlayer",Player.class),
        Map.entry("net/minecraft/client/multiplayer/ClientLevel",Level.class),
        Map.entry("net/minecraft/client/Minecraft",Client.class),
        Map.entry(CLIP,Ray.class),Map.entry(CLIP+"$Block",BlockMode.class),Map.entry(CLIP+"$Fluid",FluidMode.class),
        Map.entry("me/octo/client/IllIllllIlIllIIIlIlIlIllllllllIlIlIIllIIIIIllllIIlllIllIlIlIIIIIlIlllIlllIllIIlllllll",Guard.class),Map.entry("me/octo/client/utils/player/pathfinder/IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI$IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll",Node.class),Map.entry("me/octo/client/utils/player/pathfinder/IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI$llIIlllIIllIlllllllIllIlIIIIllllllIlIlIIllllllIllllIIIIlIIIlllllIlllIlIIlIlIllIIIlIIl",Kind.class),
        Map.entry("me/octo/client/utils/llIIlIllllIllllIlIIIlllIllllIlllIlIllIIIIlIlIlllIIIllIIlllIIllllIlllIIIllIlIIIIIIIlll",Points.class),Map.entry("me/octo/client/utils/player/IllIIlIIIIlIIIlIlIlllllIIIIlllllIlIllIllIIllIIlllIllllIIIlIIIllIIlIIIIllIlIlIIIlllIll",Origin.class));
    static final Remapper LABELS=new Remapper(Opcodes.ASM9){
        @Override public String map(String name){
            Class<?> type=TYPES.get(name);
            return type==null?name:Type.getInternalName(type);
        }
        @Override public String mapFieldName(String owner,String name,String desc){
            if(owner.equals(WALK))return MEMORY.getOrDefault(name,name);
            if(owner.equals(MATH)&&name.equals("IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl"))return "INSTANCE";
            if(owner.equals(PROVIDER)&&name.equals("IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl"))return "INSTANCE";
            if(owner.equals("me/octo/client/utils/player/pathfinder/IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI$llIIlllIIllIlllllllIllIlIIIIllllllIlIlIIllllllIllllIIIIlIIIlllllIlllIlIIlIlIllIIIlIIl")&&name.equals("lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII"))return "WARP";
            return name;
        }
    };
    static void check(boolean ok,Object why){if(!ok)throw new AssertionError(why);}
    enum Style { WORLD, MISS, HIT, NONE, FAIL }
    public enum Kind { WALK, WARP }
    public enum BlockMode { COLLIDER }
    public enum FluidMode { NONE }
    public record Ray(Vec3 from,Vec3 to,BlockMode block,FluidMode fluid,Entity entity){}
    public record Node(int id,Vec3 point,Kind kind){
        public Vec3 b(){log.add("node:"+id);return point;}
        public Kind c(){log.add("kind:"+id);return kind;}
    }
    static String v(Vec3 p){
        return p==null?"-":Double.toHexString(p.x)+","+Double.toHexString(p.y)+","+Double.toHexString(p.z);
    }
    static Frame frame;
    static List<String> log;
    static int guards,clips,steps,hits;
    static final kotlin.NoWhenBranchMatchedException BROKEN=new kotlin.NoWhenBranchMatchedException();
    public static class Guard {
        public static int[] l(){log.add("mode");return ++guards==frame.guard?null:new int[0];}
    }
    public static class Entity {
        public Vec3 getEyePosition(){log.add("target-eye");return frame.targetEye;}
        public Vec3 getDeltaMovement(){log.add("velocity");return frame.velocity;}
        public double getX(){log.add("x");return frame.position.x;}
        public double getY(){log.add("y");return frame.position.y;}
        public double getZ(){log.add("z");return frame.position.z;}
    }
    public static class Player extends Entity {
        public int tickCount;
        @Override public Vec3 getEyePosition(){log.add("eye");return frame.eye;}
        public double getEyeY(){log.add("eye-height");return frame.eye.y;}
    }
    public static class Origin {
        public static Vec3 u(){log.add("viewer-eye");return frame.eye;}
        public static Vec3 w(){log.add("viewer-position");return frame.position;}
    }
    public static class Points {
        public static final Points INSTANCE=new Points();
        public static List<Vec3> a(Points provider,Object target,List<?> points,Vec3 source,double x,double y,double z,int mask,Object arg){
            check(provider==INSTANCE && target==frame.entity && points==null && source==null &&
                  x==0 && y==0 && z==0 && mask==62 && arg==null,"aim provider defaults");
            log.add("provider:"+mask);return frame.points;
        }
    }
    public static class Level {
        public Entity getEntity(int id){log.add("entity:"+id);return frame.entity;}
        public BlockHitResult clip(Ray r){
            check(r.block==BlockMode.COLLIDER&&r.fluid==FluidMode.NONE&&r.entity==frame.viewer,r);
            clips++;log.add("clip:"+v(r.from)+">"+v(r.to));
            BlockHitResult result=switch(frame.style){
                case NONE->null;
                case FAIL->throw BROKEN;
                case HIT->new BlockHitResult(frame.hit,Direction.WEST,BlockPos.containing(frame.hit),false);
                case MISS->miss(r);
                case WORLD->BlockGetter.traverseBlocks(r.from,r.to,r,(ray,pos)->{
                    steps++;
                    VoxelShape shape=frame.cells.get(pos.asLong());
                    return shape==null?null:shape.clip(ray.from,ray.to,pos);
                },WalkSightProbe::miss);
            };
            if(result!=null){
                if(result.getType()==net.minecraft.world.phys.HitResult.Type.BLOCK)hits++;
                log.add(result.getType()+":"+v(result.getLocation()));
            }
            return result;
        }
    }
    static BlockHitResult miss(Ray r){return BlockHitResult.miss(r.to,Direction.EAST,BlockPos.containing(r.to));}
    public static class Client {public Player player;public Level level;}
    static class Frame {
        int tick=8,cursor,ahead,cachedCursor=-1,cachedTick,guard;
        Integer target;
        boolean absent,noLevel,direct;
        Style style=Style.WORLD;
        Vec3 position=new Vec3(.5,64,.5),eye=new Vec3(.5,65.6,.5);
        Vec3 from=Vec3.ZERO,to=new Vec3(5,0,0),hit=new Vec3(4.6,0,0);
        Vec3 targetEye=eye.add(2,0,0),velocity=new Vec3(3,4,0),cached,fixed;
        List<Vec3> points=List.of(new Vec3(3,65,1),new Vec3(4,64,0));
        Player viewer=new Player();
        Entity entity=new Entity();
        final Map<Long,VoxelShape> cells=new HashMap<>();
        final List<Node> path=new ArrayList<>();
        Frame(){
            for(int i=0;i<9;i++)path.add(new Node(i,new Vec3(i+1.5,64,.5),Kind.WALK));
        }
        void fill(int x,int y,int z,VoxelShape shape){cells.put(new BlockPos(x,y,z).asLong(),shape);}
        void wall(int x){for(int y=61;y<=70;y++)for(int z=-2;z<3;z++)fill(x,y,z,Shapes.block());}
        List<Node> track(){
            return new AbstractList<>(){
                public int size(){log.add("size");return path.size();}
                public Node get(int i){log.add("get:"+i);return path.get(i);}
            };
        }
    }
    Class<?> section(JarFile jar,String name,Set<String> fields,String... methods)throws Exception{
        var src=WalkArrivalProbe.read(jar,name);
        var part=WalkArrivalProbe.base(src,fields);
        for(var key:methods){
            int i=key.indexOf('(');
            part.methods.add(WalkArrivalProbe.require(src,key.substring(0,i),key.substring(i)));
        }
        var writer=new ClassWriter(ClassWriter.COMPUTE_MAXS);
        part.accept(new ClassRemapper(writer,LABELS));
        byte[] data=writer.toByteArray();
        return defineClass(name.replace('/','.'),data,0,data.length);
    }
    final Class<?> walker;
    final Method ray,aim;
    final Field client,cursor,cacheIndex,cacheTick,ahead,cached,fixed,target;
    WalkSightProbe(Path path)throws Exception{
        super(WalkSightProbe.class.getClassLoader());
        try(var jar=new JarFile(path.toFile())){
            section(jar,POSITION,Set.of(),"a(Lnet/minecraft/world/entity/Entity;)Lnet/minecraft/world/phys/Vec3;");
            var math=section(jar,MATH,Set.of("IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl"),"a(Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;)D","b(Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;)D","c(Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;)D","c(Lnet/minecraft/world/phys/Vec3;Z)D","b(Lnet/minecraft/world/phys/Vec3;Z)D");
            math.getField("INSTANCE").set(null,math.getConstructor().newInstance());
            walker=section(jar,WALK,MEMORY.keySet(),"f(Ljava/util/List;)Lnet/minecraft/world/phys/Vec3;","b(Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;)Z","a(Ljava/lang/Throwable;)Ljava/lang/Throwable;");
        }
        ray=walker.getDeclaredMethod("b",Vec3.class,Vec3.class);ray.setAccessible(true);
        aim=walker.getDeclaredMethod("f",List.class);aim.setAccessible(true);
        client=walker.getField("client");cursor=walker.getField("cursor");target=walker.getField("target");
        fixed=walker.getField("fixed");ahead=walker.getField("ahead");cached=walker.getField("cached");
        cacheIndex=walker.getField("cachedCursor");cacheTick=walker.getField("cachedTick");
    }
    record Sample(String answer,boolean reuse,boolean locked,int ahead,int index,int tick,String cache,
                  int clips,int hits,int steps,String failure,List<String> events){
        String brief(){return answer+" cursor="+index+"@"+tick+" aim="+ahead+" clips="+clips+" "+failure;}
    }
    Object start(Frame x)throws Exception{
        Object h=walker.getConstructor().newInstance();
        ahead.setInt(h,x.ahead);cached.set(h,x.cached);cacheIndex.setInt(h,x.cachedCursor);cacheTick.setInt(h,x.cachedTick);
        return h;
    }
    Sample inspect(Object h,Frame f)throws Exception{
        frame=f;guards=clips=steps=hits=0;log=new ArrayList<>();
        Client mc=new Client();mc.level=f.noLevel?null:new Level();
        f.viewer.tickCount=f.tick;mc.player=f.absent?null:f.viewer;
        client.set(h,mc);cursor.setInt(h,f.cursor);fixed.set(h,f.fixed);target.set(h,f.target);
        Vec3 prior=(Vec3)cached.get(h);
        Object value=null;String fault="ok";
        try{
            value=f.direct?ray.invoke(h,f.from,f.to):aim.invoke(h,f.track());
        }catch(InvocationTargetException e){
            Throwable cause=e.getCause();
            if(cause==BROKEN)fault="injected";
            else if(cause instanceof ClassCastException && f.guard==1 && !f.direct)fault="cast";
            else if(cause instanceof NullPointerException && f.guard==1 && f.absent)fault="null-cast";
            else if(cause instanceof NullPointerException && f.style==Style.NONE && cause.getMessage().contains("clip(...)"))fault="clip";
            else if(cause instanceof NullPointerException && (f.eye==null||f.targetEye==null)
                    && cause.getMessage().contains("getEyePosition(...)"))fault="eye";
            else if(cause instanceof IndexOutOfBoundsException && !f.direct && (f.cursor<0||f.cursor>=f.path.size()))fault="bounds";
            else throw e;
        }
        String answer=value instanceof Vec3 p?v(p):String.valueOf(value);
        return new Sample(answer,prior!=null&&prior==value,f.fixed!=null&&f.fixed==value,ahead.getInt(h),cacheIndex.getInt(h),
            cacheTick.getInt(h),v((Vec3)cached.get(h)),clips,hits,steps,fault,log);
    }
    public record Trace(int cases,int direct,int rays,int hits,int cells,int reuse,int targets,int fixed,int invalid,int failures,
                        int differences,int results,String sha256){}
    static class Checks {
        final WalkSightProbe ref,other;
        final MessageDigest hash;
        final Map<String,Integer> changes=new TreeMap<>();
        int cases,direct,rays,hits,cells,reuse,targets,fixed,invalid,failures,differences,results;
        Checks(Path a,Path b)throws Exception{
            ref=new WalkSightProbe(a);other=b==null?null:new WalkSightProbe(b);
            hash=MessageDigest.getInstance("SHA-256");
        }
        List<Sample> series(String name,Frame... frames)throws Exception{
            Object p=ref.start(frames[0]),q=other==null?null:other.start(frames[0]);
            var out=new ArrayList<Sample>();
            for(Frame f:frames){
                var a=ref.inspect(p,f);var b=other==null?a:other.inspect(q,f);
                out.add(a);cases++;
                if(!a.equals(b)){
                    differences++;if(!a.answer.equals(b.answer))results++;
                    if(changes.merge(name,1,Integer::sum)==1)System.out.println("first "+name+" ref="+a.brief()+" new="+b.brief());
                }
                rays+=a.clips;hits+=a.hits;cells+=a.steps;
                if(f.direct)direct++;
                if(a.reuse)reuse++;
                if(a.locked)fixed++;
                if(a.events.contains("velocity"))targets++;
                if(a.failure.equals("injected"))failures++;
                else if(!a.failure.equals("ok"))invalid++;
                hash.update((name+"|"+f.guard+"|"+f.tick+"|"+f.cursor+"|"+a+"\n").getBytes(StandardCharsets.UTF_8));
            }
            return out;
        }
        Sample once(String name,Frame f)throws Exception{return series(name,f).getFirst();}
        static Frame clip(Style style){
            Frame f=new Frame();f.direct=true;f.style=style;return f;
        }
        void tolerance()throws Exception{
            for(double d:new double[]{0,.2,.4,1,5,7.125,120}){
                double edge=d-.4;
                for(double t:new double[]{0,Math.nextDown(edge),edge,Math.nextUp(edge),d,2*d,Double.NaN}){
                    var f=clip(Style.HIT);f.to=new Vec3(d,0,0);f.hit=new Vec3(t,0,0);
                    var a=once("tolerance",f);
                    check(a.answer.equals(String.valueOf(f.from.distanceTo(f.hit)>=f.from.distanceTo(f.to)-.4)),a);
                }
            }
            for(Style style:Style.values())for(int mask=0;mask<8;mask++){
                var f=clip(style);f.noLevel=(mask&1)!=0;f.absent=(mask&2)!=0;f.guard=mask>>2;
                var a=once("missing",f);
                if(mask!=0)check(a.clips==0 && a.answer.equals("true"),a);
                else if(style==Style.FAIL)check(a.failure.equals("injected"),a);
                else if(style==Style.NONE)check(a.failure.equals("clip"),a);
            }
        }
        void blocks()throws Exception{
            for(int direction:new int[]{1,-1})for(int base:new int[]{0,-17,15}){
                for(double height:new double[]{.25,.5,.95})for(int axis=0;axis<2;axis++)
                    for(int obstacle=1;obstacle<=6;obstacle++)for(double top:new double[]{.125,.5,.85,1.0}){
                        var f=clip(Style.WORLD);
                        int dx=axis==0?direction:0,dz=axis==0?0:direction;
                        f.from=new Vec3(base+.5,63+height,base+.5);f.to=f.from.add(5*dx,0,5*dz);
                        f.fill(base+dx*obstacle,63,base+dz*obstacle,Shapes.box(0,0,0,1,top,1));
                        var a=once("shape",f);
                        if(height!=top)check(a.answer.equals(String.valueOf(obstacle>5||height>top)),a);
                    }
            }
            var f=clip(Style.WORLD);f.from=new Vec3(.25,65.5,.5);f.to=f.from;
            f.fill(0,65,0,Shapes.block());
            check(once("zero",f).answer.equals("true"),f.to);
        }
        static Frame tick(int tick,int index,boolean wall){
            Frame x=new Frame();x.tick=tick;x.cursor=index;
            if(wall)x.wall(2);return x;
        }
        void tracking()throws Exception{
            var s=series("cache",tick(8,0,false),tick(9,0,true),tick(10,0,true),tick(11,0,true),tick(12,1,false));
            System.out.println("timeline "+s.stream().map(Sample::brief).toList());
            check(s.stream().map(Sample::tick).toList().equals(List.of(8,8,8,11,12)),s);
            check(s.stream().map(Sample::ahead).toList().equals(List.of(6,6,6,3,7)),s);
            check(s.get(1).reuse&&s.get(2).reuse&&!s.get(3).reuse&&!s.get(4).reuse,s);
            var near=tick(10,0,false);near.target=42;near.fixed=near.eye;near.cached=near.eye;
            near.cachedCursor=0;near.cachedTick=9;
            var a=once("lead",near);
            check(a.events.contains("velocity") && !a.locked && !a.reuse && a.clips==0 && a.tick==9,a);
            check(a.answer.equals(v(near.points.getFirst().add(new Vec3(.18,0,0)))),a);
            near.points=List.of();check(once("fixed",near).locked,near.fixed);
            near.noLevel=true;near.fixed=null;
            check(once("reuse",near).reuse,near.cached);
            for(int index:List.of(-1,0,1,3,8,9))for(int guard=0;guard<3;guard++)for(int mask=0;mask<4;mask++){
                var f=tick(10,index,false);f.absent=(mask&1)!=0;f.noLevel=(mask&2)!=0;f.guard=guard;
                once("cursor",f);
            }
            for(int i=0;i<3;i++){
                var f=new Frame();f.target=1;
                if(i==0)f.targetEye=null;
                else{f.target=null;f.style=i==1?Style.NONE:Style.FAIL;}
                once("fault",f);
            }
        }
        void boundaries()throws Exception{
            for(double bound:new double[]{1.5,3,4.5,6,10,12})
                for(double x:new double[]{Math.nextDown(bound),bound,Math.nextUp(bound)})for(int mask=0;mask<32;mask++){
                    Frame f=tick(8,0,false);
                    f.position=Vec3.ZERO;f.eye=new Vec3(0,1.6,0);f.ahead=(mask&1)!=0?4:0;
                    f.path.clear();
                    f.path.add(new Node(0,new Vec3(x,(mask&2)!=0?8:0,0),Kind.WALK));
                    for(int i=1;i<=6;i++)f.path.add(new Node(i,new Vec3(x+i*((mask&4)!=0?11:1),0,0),
                        (mask&8)!=0&&i==1?Kind.WARP:Kind.WALK));
                    if((mask&16)==0)f.wall(1);
                    once("limits",f);
                }
            for(double d:new double[]{Math.nextDown(10.0),10.0,Math.nextUp(10.0)})for(int mask=0;mask<16;mask++){
                var f=tick(8,1,false);f.eye=new Vec3(0,1.625,0);f.target=2;
                f.targetEye=f.eye.add(d,0,0);
                if((mask&1)!=0)f.fixed=f.targetEye;
                if((mask&2)!=0)f.entity=null;
                if((mask&4)!=0)f.points=List.of();
                if((mask&8)!=0)f.velocity=Vec3.ZERO;
                var a=once("focus",f);
                check(a.events.contains("velocity")==((mask&6)==0&&d<10.0),a);
            }
        }
        void generated()throws Exception{
            Random r=new Random(47719);
            for(int i=0;i<425;i++){
                Frame[] frames=new Frame[5];
                for(int k=0;k<5;k++){
                    var f=frames[k]=tick(8+k,k==4?2:1,false);
                    f.target=i%6==1?1:null;f.noLevel=i%23==0;f.absent=i%37==0;f.fixed=i%11==0?f.eye.add(1,.2,1):null;
                    f.position=f.position.add(r.nextDouble(),r.nextDouble(),r.nextGaussian()*.25);
                    f.eye=f.position.add(0,1.6,0);f.guard=i%17==0?2:0;
                    for(int j=0;j<30;j++)f.fill(1+r.nextInt(9),64+r.nextInt(4),r.nextInt(3)-1,
                        r.nextBoolean()?Shapes.block():Shapes.box(0,0,0,1,.5,1));
                    for(int j=0;j<f.path.size();j++){
                        var n=f.path.get(j);
                        f.path.set(j,new Node(j,n.point.add(0,r.nextDouble()*2,r.nextGaussian()*.75),r.nextInt(9)==0?Kind.WARP:Kind.WALK));
                    }
                }
                series("route",frames);
            }
        }
        Trace all()throws Exception{
            tolerance();blocks();tracking();boundaries();generated();
            var t=new Trace(cases,direct,rays,hits,cells,reuse,targets,fixed,invalid,failures,differences,results,
                HexFormat.of().formatHex(hash.digest()));
            System.out.println("changed "+changes);
            System.out.println(t);check(differences==0,t);
            return t;
        }
    }
    public static Trace sight(Path a,Path b)throws Exception{return new Checks(a,b).all();}
    public static void main(String... args)throws Exception{
        sight(Path.of(args[0]),Path.of(args[1]));
        System.out.println("PASS WALK sight tolerance, block traversal, cached aim and target lead");
    }
}
