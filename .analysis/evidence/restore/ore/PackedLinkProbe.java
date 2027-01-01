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
 * Drive the real link pass from execution nodes. Keep the movement samples,
 * squared range, eye height, block-face selection and wrong-block rejection
 * from each archive. Supply the last geometric ray result and loaded chunks.
 */
public final class PackedLinkProbe extends PackedSmoothingProbe {
    static final String TRACE="me/octo/client/utils/llIIlIllllIllllIlIIIlllIllllIlllIlIllIIIIlIlIlllIIIllIIlllIIllllIlllIIIllIlIIIIIIIlll", HEIGHT="me/octo/client/utils/player/IllIIlIIIIlIIIlIlIlllllIIIIlllllIlIllIllIIllIIlllIllllIIIlIIIllIIlIIIIllIlIlIIIlllIll";
    public enum Style { MISS, BLOCK }
    public static final class Miss {
        public Hit a(){event("miss");return new Hit(Style.MISS,null);}
    }
    public record Hit(Style kind,BlockPos block){
        public static final Miss factory=new Miss();
        public Style b(){event("kind:"+kind);return kind;}
        public BlockPos c(){event("hit:"+block.toShortString());return block;}
    }
    enum Sight { ALL, NONE, NEAR, CLIPPED, PARTIAL, FIRST_SIDE, MIDDLE_SIDE, LAST_SIDE }
    static class Chain extends Trial {
        List<Mark> marks=new ArrayList<>();
        Sight sight=Sight.ALL;
        double range=4096,minimum=0;
        boolean enabled=true,missing;
        int farLimit=21,delay;
    }
    record Mark(BlockPos pos,Vec3 feet,Step type){}
    static Chain chain;
    static int casts,views;
    static Vec3 previous;
    static List<Vec3> eyes;
    static List<BlockPos> targets;
    public static class Rays extends Mode {
        public Hit a(Vec3 face,Vec3 eye){
            BlockPos goal=BlockPos.containing(face);
            if(!eye.equals(previous)){
                ++views;eyes.add(eye);previous=eye;
            }
            ++casts;targets.add(goal);event("ray:"+eye+"->"+face);
            boolean visible=views>chain.delay && eye.z>=chain.minimum && switch(chain.sight){
                case ALL,CLIPPED -> true;
                case NONE -> false;
                case NEAR -> goal.getZ()<=chain.farLimit;
                case PARTIAL -> (casts%7==0);
                case FIRST_SIDE -> face.x!=Math.floor(face.x)+.5;
                case MIDDLE_SIDE -> face.y!=Math.floor(face.y)+.5;
                case LAST_SIDE -> face.z!=Math.floor(face.z)+.5;
            };
            if(!visible)return new Hit(Style.MISS,null);
            return new Hit(Style.BLOCK,chain.sight==Sight.CLIPPED?goal.above():goal);
        }
    }
    public static class Terrain extends Surface {
        public boolean root;
        @Override public LevelView i(){
            event(root?"shared-level":"local-level");return new LevelView();
        }
    }
    boolean attaching;
    @Override Join bindings(boolean walk){
        if(walk)return super.bindings(true);
        Join base=super.bindings(false);
        boolean keep=attaching;
        return new Join(false){
            @Override public String map(String name){
                if(keep && (name.equals(TRACE)||name.equals(HEIGHT)))return name;
                if(name.equals("me/octo/client/utils/llIIlIllllIllllIlIIIlllIllllIlllIlIllIIIIlIlIlllIIIllIIlllIIllllIlllIIIllIlIIIIIIIlll$IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI"))return Type.getInternalName(Hit.class);
                if(name.equals("me/octo/client/utils/llIIlIllllIllllIlIIIlllIllllIlllIlIllIIIIlIlIlllIIIllIIlllIIllllIlllIIIllIlIIIIIIIlll$IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll"))return Type.getInternalName(Style.class);
                if(name.equals("me/octo/client/utils/llIIlIllllIllllIlIIIlllIllllIlllIlIllIIIIlIlIlllIIIllIIlllIIllllIlllIIIllIlIIIIIIIlll$IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI$llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll"))return Type.getInternalName(Miss.class);
                return base.map(name);
            }
            @Override public String mapFieldName(String owner,String name,String desc){
                if(owner.equals("me/octo/client/utils/llIIlIllllIllllIlIIIlllIllllIlllIlIllIIIIlIlIlllIIIllIIlllIIllllIlllIIIllIlIIIIIIIlll$IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI") && name.equals("IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl"))return "factory";
                if(owner.equals("me/octo/client/utils/llIIlIllllIllllIlIIIlllIllllIlllIlIllIIIIlIlIlllIIIllIIlllIIllllIlllIIIllIlIIIIIIIlll$IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll") && name.equals("lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII"))return "BLOCK";
                return base.mapFieldName(owner,name,desc);
            }
        };
    }
    @Override Class<?> joined(JarFile jar,String name,Set<String> fields,Class<?> base,String... specs)throws Exception{
        var methods=new ArrayList<>(Arrays.asList(specs));
        if(name.equals(MATH))methods.add("b(Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;)D");
        if(name.equals(RAYS))methods.addAll(List.of("a(Lme/octo/client/utils/lIllIIlIlIlIlllllIlIIIIlIIlllllllIlllIllIIIlllIIlIIlIllllllllIlIlIlllIlIIIIllIlIIIllI;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;IILjava/lang/Object;)Ljava/util/ArrayList;","a(Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;I)Ljava/util/ArrayList;"));
        if(name.equals(SOLVER)){
            attaching=true;
            var ray=super.joined(jar,TRACE,Set.of("IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl"),Rays.class,"a(Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/phys/Vec3;)Lme/octo/client/utils/llIIlIllllIllllIlIIIlllIllllIlllIlIllIIIIlIlIlllIIIllIIlllIIllllIlllIIIllIlIIIIIIIlll$IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI;","a(Lnet/minecraft/world/phys/AABB;Lnet/minecraft/world/phys/Vec3;)Ljava/util/List;");
            ray.getField("IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl").set(null,ray.getConstructor().newInstance());
            super.joined(jar,HEIGHT,Set.of(),Object.class,"B()D");
            methods.add("c(Ljava/util/List;)Ljava/util/List;");
            fields=Set.of("IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI","llIlIIllIIllIIlIIlIlIlIIlIlllIlIlIIIIllIlllIlIllIIlIIIIIIIlIIllllIIIIlIIllIlIIIIIllll","IIIlllIIlIIIIlIIIIIllIIIIlllIllIlIIIlllIlIlllllllllIlIIIllIIlIIlllIlIlllIllIllIIIIIII");base=Terrain.class;
        }
        return super.joined(jar,name,fields,base,methods.toArray(String[]::new));
    }
    final Method link;
    final Field allow,limit;
    PackedLinkProbe(Path archive)throws Exception{
        super(archive,false);
        var cl=solver.getClass();
        var shared=(Terrain)cl.getConstructor().newInstance();
        shared.root=true;cl.getField("IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI").set(null,shared);
        allow=cl.getField("llIlIIllIIllIIlIIlIlIlIIlIlllIlIlIIIIllIlllIlIllIIlIIIIIIIlIIllllIIIIlIIllIlIIIIIllll");limit=cl.getField("IIIlllIIlIIIIlIIIIIllIIIIlllIllIlIIIlllIlIlllllllllIlIIIllIIlIIlllIlIlllIllIllIIIIIII");
        link=cl.getDeclaredMethod("c",List.class);link.setAccessible(true);
    }
    record Reply(List<Mark> result,List<Integer> source,boolean identity,int loaded,int simulated,int contacts,
                 List<Vec3> viewpoints,List<BlockPos> rays,String fault,List<Object> events){
        String brief(){return source+" eyes="+viewpoints.size()+" rays="+rays.size()+" "+fault;}
    }
    @SuppressWarnings("unchecked")
    Reply evaluate(Chain x)throws Exception{
        chain=x;active=x;test=x;WalkSegmentProbe.plan=x;
        reset(x);terrain(x);
        WalkSegmentProbe.calls=WalkSegmentProbe.guards=loads=casts=views=0;
        eyes=new ArrayList<>();targets=new ArrayList<>();previous=null;
        client.player=x.noPlayer?null:new Body();
        rise.setDouble(null,0);set.invoke(simulator,x.blocked);
        allow.setBoolean(null,x.enabled);limit.setDouble(null,x.range);
        List<Output> input=new ArrayList<>();int saved=x.fail;
        x.fail=0;
        for(Mark node:x.marks)input.add(new Output(node.pos,node.feet,node.type));
        if(x.missing)input.set(1,null);
        log.clear();x.fail=saved;
        List<Output> result=null;String fault="ok";
        try{result=(List<Output>)link.invoke(solver,input);}
        catch(InvocationTargetException e){
            Throwable t=e.getCause();
            if(t==FAILURE)fault="injected";
            else if(t instanceof ClassCastException && x.firstK)fault="type-cast";
            else if(t instanceof NoSuchElementException && input.isEmpty())fault="empty";
            else if(t instanceof NullPointerException && x.missing)fault="null";
            else throw e;
        }
        var path=new ArrayList<Mark>();var source=new ArrayList<Integer>();
        if(result!=null)for(Output item:result){
            int index=-1;
            for(int i=0;i<input.size();i++)if(item==input.get(i)){index=i;break;}
            source.add(index);
            path.add(new Mark(item.block(),item.center(),item.type()));
        }
        return new Reply(path,source,input==result,loads,WalkSegmentProbe.calls,contacts,eyes,targets,fault,log);
    }
    public record Trace(int cases,int linked,int late,int samples,int rays,int simulated,int contacts,
                        int failures,int invalid,int differences,int routes,String sha256){}
    static final class Checks {
        final PackedLinkProbe reference,other;
        final MessageDigest hash;
        final Map<String,Integer> changes=new TreeMap<>(),routes=new TreeMap<>();
        int cases,linked,late,samples,rays,simulated,contacts,failures,invalid,differences,outcomes;
        Checks(Path a,Path b)throws Exception{
            reference=new PackedLinkProbe(a);other=b==null?null:new PackedLinkProbe(b);
            hash=MessageDigest.getInstance("SHA-256");
        }
        void add(String text){hash.update(text.getBytes(StandardCharsets.UTF_8));}
        void number(double n){add(Math.round(n*1e8)+";");}
        Reply compare(String group,Chain x)throws Exception{
            Reply a=reference.evaluate(x),b=other==null?a:other.evaluate(x);
            if(!a.equals(b)){
                ++differences;
                if(changes.merge(group,1,Integer::sum)==1)
                    System.out.println("first "+group+" ref="+a.brief()+" rebuilt="+b.brief());
                if(!a.result.equals(b.result)||!a.source.equals(b.source)||a.identity!=b.identity){
                    ++outcomes;routes.merge(group,1,Integer::sum);
                }
            }
            ++cases;
            if(a.source.contains(-1)){
                ++linked;
                if(x.delay>0)++late;
            }
            if(a.fault.equals("injected"))++failures;
            else if(!a.fault.equals("ok"))++invalid;
            samples+=a.viewpoints.size();rays+=a.rays.size();simulated+=a.simulated;contacts+=a.contacts;
            add(group+"|"+a.result+"|"+a.source+"|"+a.identity+"|"+a.loaded+"|"+a.simulated+"|"+a.contacts+"|"+a.fault+"|");
            for(Object e:a.events){
                if(e instanceof AABB box){
                    add("B");number(box.minX);number(box.minY);number(box.minZ);
                    number(box.maxX);number(box.maxY);number(box.maxZ);
                }else add(e+"|");
            }
            add("\n");
            return a;
        }
        static Mark at(int z,Step k){return new Mark(new BlockPos(0,63,z),new Vec3(.5,64,z+.5),k);}
        static Chain road(int distance){
            var x=new Chain();
            x.marks.addAll(List.of(at(0,Step.WALK),at(distance,Step.WALK),at(19,Step.ETHERWARP),
                at(23,Step.ETHERWARP),at(25,Step.WALK)));
            return x;
        }
        void order()throws Exception{
            Chain x=road(8);
            var first=compare("first-visible",x);
            check(first.source.equals(List.of(0,-1,3,4)),first.brief());
            check(first.rays.getFirst().getZ()==23 && first.viewpoints.size()==1,first.brief());
            x.delay=1;
            var second=compare("second-visible",x);
            System.out.println("delayed "+second.brief()+" feet="+second.result.get(1).feet);
            check(second.source.equals(List.of(0,-1,3,4)) && second.rays.size()==7
                && second.viewpoints.size()==2,second.brief());
            Mark launch=second.result.get(1);
            check(launch.type==Step.WALK && launch.feet.add(0,1.27,0).equals(second.viewpoints.getLast())
                && launch.pos.equals(BlockPos.containing(launch.feet.add(0,-.01,0))),launch);
            check(second.events.contains("shared-level"),"filter");
            check(second.events.contains("local-level"),"segment");
            x=road(8);x.sight=Sight.NEAR;
            var near=compare("near",x);
            check(near.source.get(2)==2 && near.rays.getFirst().getZ()==23
                && near.rays.get(3).getZ()==19,near.brief());
            x=road(8);x.unloaded=pack(x.marks.get(3).pos);
            var unloaded=compare("unloaded",x);
            check(unloaded.source.get(2)==2 && unloaded.rays.stream().noneMatch(v->v.getZ()==23),unloaded.brief());
            for(Sight sight:List.of(Sight.CLIPPED,Sight.NONE)){
                x=road(6);x.sight=sight;
                var a=compare("not-visible",x);
                check(a.source.equals(List.of(0,1,2,3,4)) && a.viewpoints.size()>1,a.brief());
            }
            x=road(8);x.marks.removeLast();
            check(compare("final-target",x).source.equals(List.of(0,-1,3,3)),"last occurrence");
            x=road(8);x.marks.set(3,at(23,Step.WALK));x.marks.set(2,at(19,Step.JUMP));
            var none=compare("no-warps",x);
            check(none.rays.isEmpty() && none.simulated>0 && none.source.equals(List.of(0,1,2,3,4)),none.brief());
            x=road(8);x.marks.set(2,at(19,Step.WALK));
            Vec3 eye=first.viewpoints.getFirst(),point=x.marks.get(3).feet;
            double dx=point.x-eye.x,dy=point.y-eye.y,dz=point.z-eye.z;
            double boundary=dx*dx+dy*dy+dz*dz;
            for(double range:new double[]{Math.nextDown(boundary),boundary,Math.nextUp(boundary),Double.NaN}){
                x.range=range;
                var r=compare("radius",x);
                boolean immediate=r.viewpoints.getFirst().equals(eye);
                check(immediate==!(range<boundary),range+" "+r.brief());
            }
        }
        void shortLists()throws Exception{
            for(int count=0;count<4;count++)for(boolean enabled:new boolean[]{true,false})
                for(boolean alternate:new boolean[]{false,true}){
                    Chain x=road(8);x.marks=new ArrayList<>(x.marks.subList(0,count));
                    x.enabled=enabled;x.firstK=alternate;
                    var a=compare("short",x);
                    if(!enabled)check(a.identity && a.result.equals(x.marks),a.brief());
                    else if(count==0)check(a.fault.equals("empty"),a.brief());
                    else if(alternate)check(a.fault.equals("type-cast"),a.brief());
                    else if(count==1)check(a.source.equals(List.of(0,0)),a.brief());
                    else if(count==2)check(a.source.equals(List.of(0,1)),a.brief());
                }
            Chain x=road(2);x.missing=true;
            check(compare("missing",x).fault.equals("null"),"null");
        }
        void holdout()throws Exception{
            Random r=new Random(0x70a77L);
            for(int i=0;i<600;i++){
                Chain x=road(2+r.nextInt(9));x.sight=Sight.values()[r.nextInt(Sight.values().length)];
                x.delay=r.nextInt(6);x.sprint=r.nextBoolean();
                x.minimum=r.nextInt(5);x.range=100+r.nextInt(640);
                x.zone=Zone.values()[r.nextInt(Zone.values().length)];
                x.solid=.4+r.nextDouble()*.5;
                if(i%6==0)x.unloaded=pack(x.marks.get(r.nextInt(5)).pos);
                if(i%7==0){x.obstacle=2;x.offset=1.7;}
                if(i%9==0)x.marks.set(2,at(19,Step.JUMP));
                if(i%19==0)x.noPlayer=true;
                if(i%23==0)x.noLevel=true;
                compare("holdout",x);
            }
        }
        void faults()throws Exception{
            for(Sight s:List.of(Sight.ALL,Sight.CLIPPED)){
                Chain x=road(4);x.sight=s;x.delay=1;
                int n=compare("fault-base",x).events.size();
                for(int i=1;i<=n;i++){
                    if(i>48 && i<=n-30 && i%73!=0)continue;
                    x.fail=i;
                    var a=compare("failure",x);
                    check(a.fault.equals("injected") && a.events.size()==i,a.brief());
                }
            }
        }
        Trace all()throws Exception{
            order();shortLists();holdout();faults();
            Trace t=new Trace(cases,linked,late,samples,rays,simulated,contacts,failures,invalid,differences,
                outcomes,HexFormat.of().formatHex(hash.digest()));
            System.out.println("changed "+changes);
            System.out.println("routes "+routes);
            System.out.println(t);
            check(differences==0,t);
            return t;
        }
    }
    public static Trace links(Path ref,Path rebuilt)throws Exception{return new Checks(ref,rebuilt).all();}
    public static void main(String... args)throws Exception{
        links(Path.of(args[0]),Path.of(args[1]));
        System.out.println("PASS packed etherwarp link candidates, face tests and later launch points");
    }
}
