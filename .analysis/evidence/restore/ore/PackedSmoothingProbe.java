import java.lang.reflect.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.Path;
import java.security.MessageDigest;
import java.util.*;
import java.util.jar.JarFile;
import net.minecraft.core.BlockPos;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import org.objectweb.asm.Type;

/**
 * Compare the packed solver's step classification and direct-walk smoothing.
 * Real motion uses the archive's simulator. A separate scripted simulator
 * isolates the 201-attempt boundary and the order of the support scan.
 */
public class PackedSmoothingProbe extends WalkDispatchProbe {
    static final String SOLVER="me/octo/client/utils/player/pathfinder/IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI",COORDS="me/octo/client/utils/IIllIIIIllIlIIIlIIIIlIIlIIllIlIIlIIlIlIlIlIIIIlllIIIIlIllllIlIllIIIIIIlllIlllIIIIllII",RAYS="me/octo/client/utils/lIllIIlIlIlIlllllIlIIIIlIIlllllllIlllIllIIIlllIIlIIlIllllllllIlIlIlllIlIIIIllIlIIIllI";
    public enum Step { WALK, JUMP, ETHERWARP }
    public record Input(long key,double surface,byte terrain) {
        public long a(){event("pos:"+key);return key;}
        public double d(){event("height:"+surface);return surface;}
        public byte b(){event("terrain:"+terrain);return terrain;}
    }
    public record Output(BlockPos block,Vec3 center,Step type) {
        public Output {event("new:"+block.toShortString()+":"+center+":"+type);}
        public BlockPos a(){event("read:"+block.toShortString());return block;}
        public Vec3 b(){event("point:"+center);return center;}
        public Step c(){event("type:"+type);return type;}
    }
    public static class Mode {
        public static int c(){return 111;}
        public static int d(){return 0;}
    }
    static long pack(int x,int y,int z){return ((x&67108863L)<<38)|((y&4095L)<<26)|(z&67108863L);}
    static long pack(BlockPos b){return pack(b.getX(),b.getY(),b.getZ());}
    static Input n(int x,int y,int z,double height,int kind){return new Input(pack(x,y,z),height,(byte)kind);}
    static class Trial extends Setup {
        List<Input> chain;
        Vec3 target=new Vec3(.5,64,1.5),arrived;
        long unloaded=Long.MIN_VALUE;
        int support=63,first=1,stopAt=1;
        byte code=1;
        boolean jam,doubleLayer;
        Trial(){position=new Vec3(.5,64,.5);}
    }
    static Trial active;
    static int checks,loads,tries,queries,scans;
    public static class LevelView {
        public boolean isLoaded(BlockPos p){
            ++loads;event("loaded:"+p.toShortString());return pack(p)!=active.unloaded;
        }
    }
    public static class Surface {
        public LevelView i(){event("level");return new LevelView();}
        public byte e(long key){
            ++queries;event("support:"+key);
            int y=(int)((key>>26)&4095);
            if(active.doubleLayer && y==63)return 1;
            return y==(active.support&4095)?active.code:(byte)0;
        }
    }
    public static class Frame {
        final Vec3 point;
        Frame(Vec3 p){point=p;}
        public Frame(Vec3 p,Vec3 velocity,float yaw,float pitch,boolean grounded){
            this(p);check(velocity==Vec3.ZERO && grounded,"initial state");
            ++checks;tries=0;event("start:"+p+":"+yaw+":"+pitch);
        }
        public Vec3 a(){event("position:"+point);return point;}
    }
    public static class Script {
        public static final Script INSTANCE=new Script();
        public static Frame a(Script self,double forward,double sideways,Frame old,boolean jump,double margin,int mask,Object marker){
            check(self==INSTANCE && forward==1 && sideways==0 && !jump && margin==0 && mask==16 && marker==null,"step arguments");
            ++tries;++scans;event("step:"+old.point);
            if(tries<active.first)return null;
            if(tries<active.stopAt)return new Frame(old.point);
            if(active.arrived!=null)return new Frame(active.arrived);
            return new Frame(active.target);
        }
        public boolean k(){event("collision?");return active.jam;}
    }
    boolean script;
    @Override Join bindings(boolean walk){
        if(walk)return super.bindings(true);
        boolean replace=script;
        return new Join(walk){
            @Override public String map(String name){
                if(name.equals("me/octo/client/utils/player/pathfinder/IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI$llllIllIIlllIllIIlllIllIIIIlIlIIIIIllIIIlIlllIIllIIllllllIlIlllIIIllIlIIlIlIIllIIIIll"))return Type.getInternalName(Input.class);
                if(name.equals(NODE))return Type.getInternalName(Output.class);
                if(name.equals(KIND))return Type.getInternalName(Step.class);
                if(name.equals("me/octo/client/utils/llIIlIllllIllllIlIIIlllIllllIlllIlIllIIIIlIlIlllIIIllIIlllIIllllIlllIIIllIlIIIIIIIlll"))return Type.getInternalName(Mode.class);
                if(name.equals("net/minecraft/client/multiplayer/ClientLevel"))return Type.getInternalName(LevelView.class);
                if(replace && name.equals(SIM))return Type.getInternalName(Script.class);
                if(replace && name.equals(STATE))return Type.getInternalName(Frame.class);
                return super.map(name);
            }
            @Override public String mapFieldName(String owner,String name,String desc){
                if(owner.equals(KIND) && name.equals("lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII"))return "ETHERWARP";
                if(replace && owner.equals(SIM) && name.equals("IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI"))return "INSTANCE";
                return super.mapFieldName(owner,name,desc);
            }
        };
    }
    final Method build,walkDirect;
    final Object solver;
    PackedSmoothingProbe(Path archive,boolean scripted)throws Exception{
        super(archive);
        try(var jar=new JarFile(archive.toFile())){
            var coords=joined(jar,COORDS,Set.of("IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI","c"),Object.class,
                "a(Lnet/minecraft/core/BlockPos;)J","a(III)J","b(J)I","c(J)I","d(J)I","b(JJ)J","a(JIII)J","e(J)Lnet/minecraft/core/BlockPos;");
            coords.getField("IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI").set(null,coords.getConstructor().newInstance());
            var rays=joined(jar,RAYS,Set.of("IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI"),Object.class,"a(Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;D)Z","a(Lkotlin/NoWhenBranchMatchedException;)Lkotlin/NoWhenBranchMatchedException;");
            rays.getField("IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI").set(null,rays.getConstructor().newInstance());
            script=scripted;
            var cl=joined(jar,SOLVER,Set.of(),Surface.class,"b(Ljava/util/List;)Ljava/util/List;","c(Lme/octo/client/utils/player/pathfinder/IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI$llllIllIIlllIllIIlllIllIIIIlIlIIIIIllIIIlIlllIIllIIllllllIlIlllIIIllIlIIlIlIIllIIIIll;)Lnet/minecraft/world/phys/Vec3;","a(Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;)Z");
            solver=cl.getConstructor().newInstance();
            build=cl.getDeclaredMethod("b",List.class);
            walkDirect=cl.getDeclaredMethod("a",Vec3.class,Vec3.class);
            build.setAccessible(true);walkDirect.setAccessible(true);
        }
    }
    record Observation(Object value,int starts,int scriptSteps,int simulated,int loaded,int terrain,int contacts,
                       boolean blocked,double rise,String fault,List<Object> events){
        String shortForm(){return value+" checks="+starts+" steps="+simulated+" reads="+terrain+" "+fault;}
        @SuppressWarnings("unchecked")
        List<Output> nodes(){return (List<Output>)value;}
    }
    Observation read(Trial x)throws Exception{
        active=x;test=x;WalkSegmentProbe.plan=x;reset(x);terrain(x);
        WalkSegmentProbe.guards=WalkSegmentProbe.calls=checks=tries=loads=queries=scans=0;
        if(!x.noPlayer)client.player=new Body();
        rise.setDouble(null,0);set.invoke(simulator,x.blocked);
        Object result=null;String fault="ok";
        try{
            result=x.chain!=null?build.invoke(solver,x.chain):walkDirect.invoke(solver,x.position,x.target);
        }catch(InvocationTargetException e){
            Throwable error=e.getCause();
            if(error==FAILURE)fault="injected";
            else if(error instanceof NoSuchElementException && x.chain!=null && x.chain.isEmpty())fault="empty";
            else if(error instanceof ClassCastException && x.firstK && x.chain!=null && x.chain.size()>1)fault="type-cast";
            else if(error instanceof NullPointerException && x.chain!=null && Collections.frequency(x.chain,null)>0)fault="missing";
            else throw e;
        }
        return new Observation(result,checks,scans,WalkSegmentProbe.calls,loads,queries,contacts,
            (boolean)get.invoke(simulator),rise.getDouble(null),fault,log);
    }
    public record Trace(int cases,int paths,int direct,int script,int simulated,int contacts,int loaded,int terrain,
                        int failures,int invalid,int differences,int outcomes,String sha256){}
    static class Checks {
        final PackedSmoothingProbe ref,other,control,variant;
        final MessageDigest hash;
        int cases,paths,direct,script,simulated,contacts,loaded,terrain,failures,invalid,differences,outcomes;
        final Map<String,Integer> changed=new TreeMap<>(),values=new TreeMap<>();
        Checks(Path a,Path b)throws Exception{
            ref=new PackedSmoothingProbe(a,false);other=b==null?null:new PackedSmoothingProbe(b,false);
            control=new PackedSmoothingProbe(a,true);variant=b==null?null:new PackedSmoothingProbe(b,true);
            hash=MessageDigest.getInstance("SHA-256");
        }
        void add(String text){hash.update(text.getBytes(StandardCharsets.UTF_8));}
        void number(double d){add(Math.round(d*1e8)+";");}
        Observation run(String label,Trial x,boolean model)throws Exception{
            PackedSmoothingProbe left=model?control:ref,right=model?variant:other;
            var a=left.read(x);var b=right==null?a:right.read(x);
            if(!a.equals(b)){
                ++differences;
                if(!Objects.equals(a.value,b.value) || !a.fault.equals(b.fault)){++outcomes;values.merge(label,1,Integer::sum);}
                if(changed.merge(label,1,Integer::sum)==1)
                    System.out.println("first "+label+" ref="+a.shortForm()+" rebuilt="+b.shortForm());
            }
            ++cases;
            if(x.chain!=null)++paths;else ++direct;
            if(model)++script;
            if(a.fault.equals("injected"))++failures;
            else if(!a.fault.equals("ok"))++invalid;
            simulated+=a.simulated;contacts+=a.contacts;loaded+=a.loaded;terrain+=a.terrain;
            add(label+"|"+a.value+"|"+a.starts+"|"+a.scriptSteps+"|"+a.simulated+"|"+a.loaded+"|"+a.terrain+
                "|"+a.contacts+"|"+a.blocked+"|"+a.fault+"|");number(a.rise);
            for(Object event:a.events){
                if(event instanceof AABB box){
                    add("B");number(box.minX);number(box.minY);number(box.minZ);
                    number(box.maxX);number(box.maxY);number(box.maxZ);
                }else add(event+"|");
            }
            add("\n");return a;
        }
        static Trial chain(Input... nodes){
            Trial x=new Trial();x.chain=Arrays.asList(nodes);return x;
        }
        static Trial flat(int count){
            var x=new Trial();x.chain=new ArrayList<>();
            for(int i=0;i<count;i++)x.chain.add(n(0,63,i,64,1));
            return x;
        }
        void types()throws Exception{
            double boundary=.5625;
            for(double rise:new double[]{Double.NEGATIVE_INFINITY,-3,0,Math.nextDown(boundary),boundary,
                    Math.nextUp(boundary),1,Double.POSITIVE_INFINITY,Double.NaN})
                for(int t:new int[]{1,2,3,-1})for(int u:new int[]{1,2,3,4})
                for(int[] delta:new int[][]{{1,0,1},{-1,-8,-1},{0,2,0},{0,3,0},{-2,0,0},{0,0,2}}){
                    int dx=delta[0],dy=delta[1],dz=delta[2];
                    var x=chain(n(-3,0,-7,0,t),n(dx-3,dy,dz-7,rise,u));
                    x.unloaded=x.chain.getLast().key;
                    var a=run(Double.isNaN(rise)?"nan":"height",x,true);
                    Step kind=Math.abs(dx)>1 || Math.abs(dz)>1 || dy>2 ? Step.ETHERWARP :
                        rise>boundary && t!=3 && u!=3? Step.JUMP:Step.WALK;
                    Output goal=a.nodes().getLast();
                    check(a.nodes().size()==2 && goal.type==kind && goal.block.equals(new BlockPos(dx-3,dy,dz-7))
                        && Double.compare(goal.center.y,rise)==0 && a.loaded==1 && a.starts==0,a.shortForm());
                }
            Trial x=chain(n(0,63,0,64,1),n(0,63,1,Double.NaN,1));
            var result=run("loaded-nan",x,true);
            check(result.nodes().getLast().type==Step.WALK && result.starts==1,result.shortForm());
            check(run("empty",flat(0),false).fault.equals("empty"),"empty");
            check(run("null",chain((Input)null),false).fault.equals("missing"),"missing");
            for(int n=1;n<5;n++){
                x=flat(n);x.firstK=true;
                var a=run("alternate",x,true);
                check(n==1?a.nodes().size()==1:a.fault.equals("type-cast"),a.shortForm());
            }
        }
        void support()throws Exception{
            for(int first:new int[]{1,2,30,200,201,202})for(int above=-1;above<=4;above++)
                for(byte code:new byte[]{-1,0,1,2,3})for(boolean jam:new boolean[]{false,true}){
                    Trial x=new Trial();x.first=first;x.jam=jam;x.code=code;
                    x.arrived=x.target.add(0,above,0);
                    var a=run("scan",x,true);
                    boolean match=first<=201 && !jam && code!=0 && above<=2;
                    int count=first>201 || jam?0:code==0?4:Math.min(4,2+above);
                    check(a.value.equals(match) && a.terrain==count && a.scriptSteps==Math.min(201,first),a.shortForm());
                }
            for(double x0:new double[]{Math.nextDown(0.0),0,.5,Math.nextDown(1.0),1.0,Math.nextUp(1.0)})
                for(int wait:new int[]{1,200,201,202}){
                    Trial x=new Trial();x.stopAt=wait;x.arrived=new Vec3(x0,64,1.5);
                    var a=run("half-open",x,true);
                    check(a.value.equals(x0>=0 && x0<1 && wait<=201),a.shortForm());
                }
            var x=new Trial();x.arrived=x.target.add(0,1,0);x.support=64;x.code=2;x.doubleLayer=true;
            var blocked=run("mismatch",x,true);
            check(!((Boolean)blocked.value) && blocked.terrain==2,blocked.shortForm());
            x.code=0;
            var lower=run("lower",x,true);
            check(lower.value.equals(true) && lower.terrain==3,lower.shortForm());
            x=new Trial();x.target=new Vec3(.5,64.015,1.5);x.support=64;
            check(run("floor",x,true).value.equals(true),"y-.01");
        }
        void paths()throws Exception{
            var a=run("open",flat(8),false);
            System.out.println("open "+a.shortForm());
            check(a.nodes().size()==2 && a.nodes().getLast().block.getZ()==7 && a.loaded==7 && a.terrain>0,a.shortForm());
            var x=flat(8);x.unloaded=x.chain.get(4).key;
            a=run("unloaded",x,false);
            check(a.nodes().stream().map(p->p.block.getZ()).toList().equals(List.of(0,3,4,7)),a.shortForm());
            x=flat(7);
            x.chain.set(2,n(0,63,4,64,1));x.chain.set(3,n(0,63,5,64,1));
            a=run("teleport",x,false);
            check(a.nodes().get(2).type==Step.ETHERWARP && a.nodes().get(3).block.getZ()==5,a.shortForm());
            x=flat(6);x.chain.set(1,n(0,63,1,64.8,1));
            a=run("jump",x,false);
            check(a.nodes().get(1).type==Step.JUMP && a.nodes().getLast().block.getZ()==5,a.shortForm());
            x=flat(4);x.obstacle=2.5;x.offset=1.7;
            var obstacle=run("wall",x,false);
            check(obstacle.nodes().size()>2 && obstacle.contacts>0,obstacle.shortForm());
            for(int size=1;size<10;size++)for(int b=0;b<size;b++)for(boolean unloaded:new boolean[]{false,true}){
                x=flat(size);
                if(unloaded)x.unloaded=x.chain.get(b).key;
                else x.chain.set(b,n(0,63,b,(b%3==0?64:65),1));
                var r=run("linear",x,false);
                check(r.nodes().getFirst().block.getZ()==0 && r.nodes().getLast().block.getZ()==size-1,r.shortForm());
            }
        }
        void holdout()throws Exception{
            Random random=new Random(47000473L);
            for(int i=0;i<440;i++){
                var x=new Trial();
                x.zone=Zone.values()[random.nextInt(Zone.values().length)];
                x.solid=.3+random.nextDouble();x.noPlayer=i%13==0;x.sprint=random.nextBoolean();
                x.support=62+random.nextInt(4);x.code=(byte)random.nextInt(4);
                if(i%3==0){
                    x.target=x.position.add(random.nextDouble()*6-3,random.nextDouble()*2-1,random.nextDouble()*5-2);
                    x.obstacle=i%4==0?.53:0;
                }else{
                    int count=2+random.nextInt(9),px=0,pz=0;
                    x.chain=new ArrayList<>();
                    for(int n=0;n<count;n++){
                        px+=random.nextInt(3)-1;pz+=random.nextInt(4)-1;
                        x.chain.add(n(px,63,pz,64+random.nextInt(5)*.25,random.nextInt(4)));
                    }
                    if(i%8==0)x.unloaded=x.chain.get(count-1).key;
                }
                run("holdout",x,false);
            }
        }
        void faults()throws Exception{
            for(boolean model:new boolean[]{true,false})for(Trial x:List.of(flat(4),new Trial())){
                var base=run("base",x,model);
                int n=base.events.size();
                for(int i=1;i<=n;i++){
                    if(i>64 && i<=n-15 && i%37!=0)continue;
                    x.fail=i;
                    var a=run("failure",x,model);
                    check(a.fault.equals("injected") && a.events.size()==i,a.shortForm());
                }
            }
        }
        Trace all()throws Exception{
            types();support();paths();holdout();faults();
            var t=new Trace(cases,paths,direct,script,simulated,contacts,loaded,terrain,failures,invalid,
                differences,outcomes,HexFormat.of().formatHex(hash.digest()));
            System.out.println("changed "+changed);
            System.out.println("outcomes "+values);
            System.out.println(t);
            check(differences==0,t);
            return t;
        }
    }
    public static Trace smooth(Path ref,Path rebuilt)throws Exception{return new Checks(ref,rebuilt).all();}
    public static void main(String... args)throws Exception{
        smooth(Path.of(args[0]),Path.of(args[1]));
        System.out.println("PASS packed step type, movement, direct support and route smoothing");
    }
}
