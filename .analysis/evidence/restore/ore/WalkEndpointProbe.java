import java.lang.reflect.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.Path;
import java.security.MessageDigest;
import java.util.*;
import java.util.jar.JarFile;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import org.objectweb.asm.Type;

/** Check the full node-arrival predicate with actual projection, crossing,
 * movement and reachability methods. Separate the three explicit velocity
 * samples in the predicate from any reads made inside movement simulation. */
public final class WalkEndpointProbe extends WalkDispatchProbe {
    static final StackWalker STACK=StackWalker.getInstance(StackWalker.Option.RETAIN_CLASS_REFERENCE);
    static final String CALLER=W.replace('/','.');
    static final String REVERSE=new Join(true).mapMethodDesc("(Lme/octo/client/utils/player/pathfinder/IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI$IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll;Lnet/minecraft/world/phys/Vec3;)Z");
    static int reads,others,restSteps;
    static Input input;
    public static class Moving extends Body {
        public double xo,yo,zo;
        @Override public Speed getAttribute(Holder holder){
            if(STACK.walk(frames->frames.anyMatch(c->c.getClassName().equals(CALLER)
                    && c.getMethodName().equals("a")&&c.getDescriptor().equals(REVERSE))))restSteps++;
            return super.getAttribute(holder);
        }
        @Override public Vec3 getDeltaMovement(){
            boolean direct=STACK.walk(frames->frames.skip(1).findFirst().map(c->c.getClassName().equals(CALLER)
                && c.getMethodName().equals("a") && c.getDescriptor().equals("(Ljava/util/List;Lme/octo/client/IIIIIllIIlIIlllIIllllllIllIlIlIllllllllIIIIlIlIIIIlIlIlIlIllIlIIIIIIlllIIIIllIlllIlll;)Z")).orElse(false));
            if(!direct){others++;return super.getDeltaMovement();}
            int sample=++reads;
            event("arrival-velocity:"+sample);
            if(sample==input.nullRead)return null;
            return input.motion[sample-1];
        }
    }
    public static class Environment {public Moving player;public ClientLevel level;}
    public static class Controller extends Host {public Environment environment;}
    @Override Join bindings(boolean walk){
        return new Join(walk){
            @Override public String map(String name){
                if(walk && name.equals("net/minecraft/client/player/LocalPlayer"))return Type.getInternalName(Moving.class);
                if(walk && name.equals("net/minecraft/client/Minecraft"))return Type.getInternalName(Environment.class);
                return super.map(name);
            }
            @Override public String mapFieldName(String owner,String name,String desc){
                if(owner.equals(W)&&name.equals("lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI"))return "environment";
                return super.mapFieldName(owner,name,desc);
            }
        };
    }
    @Override Class<?> joined(JarFile jar,String name,Set<String> fields,Class<?> parent,String... specs)throws Exception{
        var list=new LinkedHashSet<>(Arrays.asList(specs));
        if(name.equals(W)){
            list.addAll(List.of("a(Ljava/util/List;Lme/octo/client/IIIIIllIIlIIlllIIllllllIllIlIlIllllllllIIIIlIlIIIIlIlIlIlIllIlIIIIIIlllIIIIllIlllIlll;)Z","a(Ljava/util/List;)Z","a(Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;)D","b(Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;)D","a(Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/client/player/LocalPlayer;Lnet/minecraft/world/phys/Vec3;D)Z","a(Lme/octo/client/utils/player/pathfinder/IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI$IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll;Lnet/minecraft/world/phys/Vec3;)Z"));
            parent=Controller.class;
        }
        return super.joined(jar,name,fields,parent,list.toArray(String[]::new));
    }
    final Method arrival;
    WalkEndpointProbe(Path path)throws Exception{
        super(path);
        arrival=walker.getDeclaredMethod("a",List.class,walker);arrival.setAccessible(true);
    }
    static class Input extends Setup {
        Vec3 prior;
        Vec3[] motion={Vec3.ZERO,Vec3.ZERO,Vec3.ZERO};
        int nullRead;
        List<Node> path=new ArrayList<>();
        List<Node> track(){
            return new AbstractList<>(){
                public int size(){event("size");return path.size();}
                public Node get(int i){event("get:"+i);return path.get(i);}
            };
        }
    }
    record Observation(Boolean answer,int cursor,int velocities,int otherReads,int reverseMoves,int moves,int contacts,boolean blocked,
                       double rise,String fault,List<Object> events){
        String brief(){return answer+" at="+cursor+" reads="+velocities+" moves="+moves+" "+fault;}
    }
    Observation run(Input x)throws Exception{
        test=input=x;WalkSegmentProbe.plan=x;reset(x);terrain(x);
        reads=others=restSteps=WalkSegmentProbe.guards=WalkSegmentProbe.calls=0;
        rise.setDouble(null,0);set.invoke(simulator,x.blocked);
        Controller h=(Controller)walker.getConstructor().newInstance();
        h.environment=new Environment();h.environment.level=client.level;
        if(!x.noPlayer){
            Moving p=h.environment.player=new Moving();
            Vec3 old=x.prior==null?x.position:x.prior;
            p.xo=old.x;p.yo=old.y;p.zo=old.z;
        }
        client.player=h.environment.player;
        h.ice=x.ice;h.cursor=x.cursor;h.margin=x.margin;h.tickLimit=x.observedTicks;
        List<Node> route=x.track();h.route=x.noRoute?null:route;
        Boolean answer=null;String fault="ok";
        try{
            answer=(Boolean)arrival.invoke(null,route,h);
        }catch(InvocationTargetException e){
            Throwable cause=e.getCause();
            if(cause==FAILURE)fault="injected";
            else if(cause instanceof NullPointerException && x.nullRead!=0 && x.nullRead==reads
                    && cause.getMessage().contains("getDeltaMovement(...)"))fault="velocity-"+reads;
            else if(cause instanceof NullPointerException && x.nullAt>=0 && x.path.get(x.nullAt)==null)fault="node";
            else if(cause instanceof IndexOutOfBoundsException && (x.cursor<0 || x.cursor>=x.path.size()))fault="bounds";
            else throw e;
        }
        return new Observation(answer,h.cursor,reads,others,restSteps,WalkSegmentProbe.calls,contacts,(boolean)get.invoke(simulator),
            rise.getDouble(null),fault,log);
    }
    public record Trace(int cases,int reached,int missed,int reads,int three,int moves,int fromRest,
                        int injected,int invalid,int differences,int answers,String sha256){}
    static class Checks {
        final WalkEndpointProbe ref,other;
        final MessageDigest hash;
        int cases,reached,missed,reads,three,moves,fromRest,injected,invalid,differences,answers;
        final Map<String,Integer> changes=new TreeMap<>();
        Checks(Path a,Path b)throws Exception{
            ref=new WalkEndpointProbe(a);other=b==null?null:new WalkEndpointProbe(b);
            hash=MessageDigest.getInstance("SHA-256");
        }
        void add(String s){hash.update(s.getBytes(StandardCharsets.UTF_8));}
        void number(double n){add(Math.round(n*1e8)+";");}
        Observation compare(String name,Input x)throws Exception{
            var a=ref.run(x);var b=other==null?a:other.run(x);
            cases++;reads+=a.velocities;moves+=a.moves;fromRest+=a.reverseMoves;
            if(a.velocities==3)three++;
            if(Boolean.TRUE.equals(a.answer))reached++;
            if(Boolean.FALSE.equals(a.answer))missed++;
            if(a.fault.equals("injected"))injected++;
            else if(!a.fault.equals("ok"))invalid++;
            if(!a.equals(b)){
                differences++;if(!Objects.equals(a.answer,b.answer))answers++;
                if(changes.merge(name,1,Integer::sum)==1)System.out.println("first "+name+" ref="+a.brief()+" new="+b.brief());
            }
            check(a.cursor==x.cursor,a);
            add(name+"|"+x.guard+"|"+a.answer+"|"+a.cursor+"|"+a.velocities+"|"+a.otherReads+"|"+a.reverseMoves+"|"+a.moves+
                "|"+a.contacts+"|"+a.blocked+"|"+a.fault+"|");number(a.rise);
            for(var event:a.events){
                if(event instanceof AABB box){
                    add("B");number(box.minX);number(box.minY);number(box.minZ);
                    number(box.maxX);number(box.maxY);number(box.maxZ);
                }else add(event+"|");
            }
            add("\n");return a;
        }
        static Input route(int cursor,double x,double z,Kind kind,Kind next){
            var t=new Input();t.cursor=cursor;t.position=new Vec3(x,64,z);
            for(int i=0;i<cursor;i++)t.path.add(new Node(i,new Vec3((i-cursor+1)*8,64,0),Kind.WALK));
            t.path.add(new Node(cursor,new Vec3(8,64,0),kind));
            if(next!=null)t.path.add(new Node(cursor+1,new Vec3(10,64,0),next));
            return t;
        }
        static Input overshoot(){
            var x=route(1,8.25,3,Kind.JUMP,Kind.JUMP);
            x.path.set(2,new Node(2,new Vec3(40,64,0),Kind.JUMP));x.observedTicks=1;
            return x;
        }
        void velocities()throws Exception{
            var x=overshoot();
            x.motion=new Vec3[]{Vec3.ZERO,new Vec3(-.12,0,.1),new Vec3(.11,0,.3)};
            var b=compare("overshoot",x);
            check(b.velocities==3 && !b.answer,b);
            for(int i=1;i<=3;i++){
                x.nullRead=i;
                var a=compare("missing-velocity",x);
                check(a.velocities==i && a.fault.equals("velocity-"+i),a);
                if(i==3)System.out.println("third "+a.brief());
            }
        }
        void limits()throws Exception{
            for(int cursor=1;cursor<=4;cursor++){
                double threshold=cursor<3?.9:.8;
                for(double fraction:new double[]{Math.nextDown(threshold),threshold,Math.nextUp(threshold)}){
                    var x=route(cursor,8*fraction,0,Kind.JUMP,null);
                    var a=compare("projection",x);
                    check(a.answer.equals(fraction>=threshold) && a.velocities==0,a);
                    if(fraction==threshold)System.out.println("boundary "+cursor+" at "+fraction+" "+a.brief());
                }
            }
            for(int cursor=0;cursor<=4;cursor++)for(Kind kind:Kind.values())for(int flags=0;flags<8;flags++)
                for(double r:new double[]{.5,1,1.65,2,2.1,2.25})for(double offset:new double[]{Math.nextDown(r),r,Math.nextUp(r)}){
                    var x=route(cursor,8,offset,kind,null);
                    x.wasGrounded=(flags&1)==0;x.inWater=(flags&2)!=0;x.inLava=(flags&4)!=0;
                    compare("distance",x);
                }
            for(int cursor:new int[]{1,3})for(double fraction:new double[]{.7,.8,.9,.92,1,1.25})
                for(double z:new double[]{.5,1.65,2.1,2.25,3})for(int flags=0;flags<8;flags++){
                    var x=route(cursor,8*fraction,z,(flags&1)==0?Kind.JUMP:Kind.SECOND,(flags&2)==0?Kind.WALK:Kind.SECOND);
                    x.ice=(flags&4)!=0;x.prior=new Vec3(x.position.x-.8,65,-1);
                    x.observedTicks=7;
                    compare("segments",x);
                }
        }
        void transitions()throws Exception{
            for(Zone zone:Zone.values())for(Kind current:Kind.values())for(Kind next:Kind.values())
                for(double x:new double[]{6,7.5,8,8.7,9.9,12.5})for(int flags=0;flags<4;flags++){
                    var t=route(1,x,.25,current,next);t.zone=zone;t.wasGrounded=(flags&1)==0;
                    t.ice=(flags&2)!=0;t.observedTicks=10;
                    t.motion[0]=new Vec3(.2,0,0);t.motion[1]=new Vec3(-.2,0,0);
                    compare("movement",t);
                }
            for(int guard=0;guard<=3;guard++)for(int i=0;i<3;i++){
                var x=route(i,6,0,Kind.JUMP,Kind.WALK);x.guard=guard;
                x.noPlayer=true;check(Boolean.FALSE.equals(compare("player",x).answer),i);
                x.noPlayer=false;compare("mode",x);
            }
            for(int slot=0;slot<=2;slot++){
                var x=route(1,6,0,Kind.JUMP,Kind.WALK);x.nullAt=slot;x.path.set(slot,null);
                check(compare("null",x).fault.equals("node"),slot);
            }
            for(int i:new int[]{-1,3,4}){
                var x=route(1,7,0,Kind.JUMP,Kind.WALK);x.cursor=i;
                check(compare("bounds",x).fault.equals("bounds"),i);
            }
        }
        void generated()throws Exception{
            Random r=new Random(82447);
            for(int i=0;i<1000;i++){
                var x=route(r.nextInt(5),r.nextGaussian()*1.45+8,r.nextGaussian()*1.4,
                    Kind.values()[r.nextInt(3)],i%4==0?null:Kind.values()[r.nextInt(3)]);
                x.prior=x.position.add(r.nextGaussian()*.65,0,r.nextGaussian()*.65);
                x.position=x.position.add(0,r.nextDouble()*.4,0);
                x.wasGrounded=r.nextBoolean();x.inWater=i%10==1;x.inLava=i%11==0;
                x.zone=Zone.values()[r.nextInt(Zone.values().length)];x.blocked=r.nextBoolean();x.sprint=r.nextBoolean();
                x.ice=r.nextBoolean();x.observedTicks=1+r.nextInt(12);
                for(int j=0;j<3;j++)x.motion[j]=new Vec3(r.nextDouble()*.4-.2,r.nextDouble()*.21,r.nextDouble()*.4-.2);
                compare("generated",x);
            }
        }
        void failures()throws Exception{
            for(Input x:List.of(overshoot(),route(1,7.5,.1,Kind.JUMP,Kind.WALK),route(3,6.4,0,Kind.JUMP,null))){
                int n=compare("base",x).events.size();
                for(int i=1;i<=n;i++){
                    if(i>24&&i<n-10&&i%23!=0)continue;
                    x.fail=i;
                    var a=compare("failure",x);
                    check(a.fault.equals("injected")&&a.events.size()==i,a);
                }
            }
        }
        Trace all()throws Exception{
            velocities();limits();transitions();generated();failures();
            var t=new Trace(cases,reached,missed,reads,three,moves,fromRest,injected,invalid,differences,answers,
                HexFormat.of().formatHex(hash.digest()));
            System.out.println("changed "+changes);System.out.println(t);
            check(differences==0&&three>0&&fromRest>0,t);return t;
        }
    }
    public static Trace endpoint(Path a,Path b)throws Exception{return new Checks(a,b).all();}
    public static void main(String... args)throws Exception{
        endpoint(Path.of(args[0]),Path.of(args[1]));
        System.out.println("PASS WALK arrival projection, three velocity samples and simulated reachability");
    }
}
