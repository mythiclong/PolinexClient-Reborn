import java.lang.reflect.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.Path;
import java.security.MessageDigest;
import java.util.*;
import java.util.jar.JarFile;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import org.objectweb.asm.Type;

/**
 * Exercise the movement and stall clocks, segment projection, swept endpoint
 * test and route joining. Retain the archive's position helper, timers,
 * reachability and physics. The clock value, player and world are scripted.
 */
public final class WalkStallProbe extends WalkDispatchProbe {
    static final String TIMER="me/octo/client/utils/lIIllIIIlllIIIlIIIIllllllIIlllIIllllIIIllllllllIIlIIIlllIllllIlllIllIIIIIIllIIIlllIlI";
    static final Map<String,String> CLOCKS=Map.of("IIIlIIIIIlIllIIllIlIIllIIllIlllIllIIIllIlIlIlIIIIIllIIIIlIlllIIIIIllIIlIIlIllIllIIIll","motion","IIIlllIIIIlIIllIlIIIllIIIllllllIIIIIIlIIIlllllIIIlllllIIIIIlIIlIIlIIIIIIIIlIlllIIlIlI","stall");
    public static class Moving extends Body {public double xo,yo,zo;}
    public static class Environment {public Moving player;public ClientLevel level;}
    public static class Controller extends Host {
        public Vec3 lastMotion,lastHorizontal;
        public Environment environment;
    }
    @Override Join bindings(boolean walk){
        return new Join(walk){
            @Override public String map(String name){
                if(name.equals(TIMER))return name;
                if(walk && name.equals("net/minecraft/client/player/LocalPlayer"))return Type.getInternalName(Moving.class);
                if(walk && name.equals("net/minecraft/client/Minecraft"))return Type.getInternalName(Environment.class);
                return super.map(name);
            }
            @Override public String mapFieldName(String owner,String name,String desc){
                if(owner.equals(W)){
                    if(CLOCKS.containsKey(name))return CLOCKS.get(name);
                    if(name.equals("lIIlllIlIIlIIIllIllllllIIIIIIllIIllIIIIIllIllIllllllIIlIIlIIIlllIIIIIlIIllIlIIIIIIIlI"))return "lastMotion";
                    if(name.equals("lIlllllIIIIlllllIlIIIIIIIllllIlIllIllIIlIIIIIIIIIlIlIIIlIIlIlIIIlIlllIllIIllIllIllllI"))return "lastHorizontal";
                    if(name.equals("lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI"))return "environment";
                }
                return super.mapFieldName(owner,name,desc);
            }
        };
    }
    Class<?> clock;
    @Override Class<?> joined(JarFile jar,String name,Set<String> fields,Class<?> parent,String... specs)throws Exception{
        var list=new LinkedHashSet<>(Arrays.asList(specs));
        if(name.equals(MATH))list.add("a(Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;)D");
        if(name.equals(W)){
            clock=super.joined(jar,TIMER,Set.of("lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII","IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl","lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI","IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII",
                "IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI","IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll","a"),Object.class,"a(Ljava/lang/Number;)Z","f()V","i()[Ljava/lang/String;");
            fields=CLOCKS.keySet();parent=Controller.class;
            list.addAll(List.of("c(Lnet/minecraft/world/phys/Vec3;)V","a(Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;)D","b(Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;)D","a(Ljava/util/List;)Z","a(Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/client/player/LocalPlayer;Lnet/minecraft/world/phys/Vec3;D)Z","a(Ljava/util/List;Lnet/minecraft/world/phys/Vec3;)Z","b(Ljava/util/List;Lnet/minecraft/world/phys/Vec3;)I"));
        }
        return super.joined(jar,name,fields,parent,list.toArray(String[]::new));
    }
    enum Task { TIMERS, PROJECTION, DISTANCE, NEAR, CROSSED, ADVANCE, JOIN }
    final Field now,anchor,pausedAt,paused,delay,motion,stall;
    final Method[] entries;
    WalkStallProbe(Path archive)throws Exception{
        super(archive);
        now=clock.getField("IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI");anchor=clock.getField("lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII");
        pausedAt=clock.getField("IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl");paused=clock.getField("lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI");delay=clock.getField("IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII");
        motion=walker.getField("motion");stall=walker.getField("stall");
        entries=new Method[]{
            walker.getDeclaredMethod("c",Vec3.class),
            walker.getDeclaredMethod("a",Vec3.class,Vec3.class,Vec3.class),
            walker.getDeclaredMethod("b",Vec3.class,Vec3.class,Vec3.class),
            walker.getDeclaredMethod("a",List.class),
            walker.getDeclaredMethod("a",Vec3.class,Vec3.class,Moving.class,Vec3.class,double.class),
            walker.getDeclaredMethod("a",List.class,Vec3.class),
            walker.getDeclaredMethod("b",List.class,Vec3.class)};
        for(Method m:entries)m.setAccessible(true);
    }
    static final Vec3 ORIGIN=new Vec3(0,64,0);
    static class Input extends Setup {
        final Task task;
        long time=37;
        Vec3 from=ORIGIN,xz=ORIGIN,previous=ORIGIN;
        List<Node> path=new ArrayList<>();
        Input(Task t){
            task=t;start=ORIGIN;end=new Vec3(0,64,10);position=new Vec3(0,64,9);
            radius=1.65;cursor=1;
            path.add(new Node(0,start,Kind.WALK));path.add(new Node(1,end,Kind.WALK));
            path.add(new Node(2,new Vec3(0,64,11),Kind.WALK));
        }
    }
    record Time(long base,long secondary,boolean stopped,long expiry){}
    record Observation(Object answer,Time movement,Time horizontal,Vec3 lastMotion,Vec3 lastHorizontal,
                       boolean wroteMotion,boolean wroteHorizontal,int cursor,int steps,int contacts,boolean blocked,
                       double rise,String fault,List<Object> events){
        String brief(){return answer+" clocks="+movement.base+"/"+horizontal.base+" steps="+steps+" "+fault;}
    }
    Time timer(Controller h,Field field)throws Exception{
        var t=field.get(h);
        return new Time(anchor.getLong(t),pausedAt.getLong(t),paused.getBoolean(t),delay.getLong(t));
    }
    Controller start(Input x)throws Exception{
        Controller h=(Controller)walker.getConstructor().newInstance();
        h.lastMotion=x.from;h.lastHorizontal=x.xz;h.cursor=x.cursor;
        for(var slot:List.of(motion,stall)){
            Object t=clock.getConstructor().newInstance();
            slot.set(h,t);anchor.setLong(t,slot==motion?7:9);
            pausedAt.setLong(t,6);paused.setBoolean(t,true);delay.setLong(t,51L);
        }
        return h;
    }
    Observation read(Controller h,Input x)throws Exception{
        test=x;WalkSegmentProbe.plan=x;reset(x);terrain(x);
        WalkSegmentProbe.guards=WalkSegmentProbe.calls=0;
        rise.setDouble(null,0);set.invoke(simulator,x.blocked);
        h.environment=new Environment();h.environment.level=client.level;
        if(!x.noPlayer){
            Moving p=new Moving();p.xo=x.previous.x;p.yo=x.previous.y;p.zo=x.previous.z;
            h.environment.player=p;
        }
        client.player=h.environment.player;
        h.ice=x.ice;h.margin=x.margin;h.tickLimit=x.observedTicks;h.route=x.noRoute?null:x.path;
        now.setLong(null,x.time);
        Object[] args=switch(x.task){
            case TIMERS->new Object[]{x.position};
            case PROJECTION,DISTANCE->new Object[]{x.start,x.end,x.position};
            case NEAR->new Object[]{x.path};
            case CROSSED->new Object[]{x.start,x.end,h.environment.player,x.position,x.radius};
            case ADVANCE,JOIN->new Object[]{x.path,x.position};
        };
        Object answer=null;String fault="ok";
        try{
            answer=entries[x.task.ordinal()].invoke(h,args);
        }catch(InvocationTargetException e){
            Throwable cause=e.getCause();
            if(cause==FAILURE)fault="injected";
            else if(cause instanceof ClassCastException && x.guard==1 && (x.task==Task.NEAR || x.task==Task.ADVANCE))fault="cast";
            else if(cause instanceof IndexOutOfBoundsException && (x.cursor<0 || x.cursor>=x.path.size()-1))fault="bounds";
            else if(cause instanceof NullPointerException && x.noVelocity && cause.getMessage().contains("getDeltaMovement(...)"))fault="velocity";
            else if(cause instanceof NullPointerException && (x.xz==null || x.from==null || x.position==null ||
                    x.start==null || x.end==null || Collections.frequency(x.path,null)>0))fault="null";
            else throw e;
        }
        return new Observation(answer,timer(h,motion),timer(h,stall),h.lastMotion,h.lastHorizontal,
            h.lastMotion==x.position,h.lastHorizontal==x.position,h.cursor,WalkSegmentProbe.calls,contacts,
            (boolean)get.invoke(simulator),rise.getDouble(null),fault,log);
    }
    public record Trace(int cases,int timers,int movement,int horizontal,int projections,int crossed,
                        int near,int advances,int joins,int simulated,int injected,int invalid,
                        int differences,int ordinary,String sha256){}
    static class Checks {
        final WalkStallProbe ref,other;
        final MessageDigest hash;
        int cases,timers,movement,horizontal,projections,crossed,near,advances,joins,simulated,injected,invalid,
            differences,ordinary;
        final Map<String,Integer> changes=new TreeMap<>();
        Checks(Path a,Path b)throws Exception{
            ref=new WalkStallProbe(a);other=b==null?null:new WalkStallProbe(b);
            hash=MessageDigest.getInstance("SHA-256");
        }
        void add(String s){hash.update(s.getBytes(StandardCharsets.UTF_8));}
        void number(double n){add(Math.round(n*1e8)+";");}
        List<Observation> series(String name,Input... frames)throws Exception{
            var h=ref.start(frames[0]);var k=other==null?null:other.start(frames[0]);
            var list=new ArrayList<Observation>();
            for(Input x:frames){
                Observation a=ref.read(h,x),b=other==null?a:other.read(k,x);
                list.add(a);cases++;simulated+=a.steps;
                if(!a.equals(b)){
                    differences++;
                    if(x.guard==0)ordinary++;
                    if(changes.merge(name+"-"+x.guard,1,Integer::sum)==1)
                        System.out.println("first "+name+" guard="+x.guard+" ref="+a.brief()+" new="+b.brief());
                }
                if(a.fault.equals("injected"))injected++;
                else if(!a.fault.equals("ok"))invalid++;
                switch(x.task){
                    case TIMERS->{timers++;if(a.wroteMotion)movement++;if(a.wroteHorizontal)horizontal++;}
                    case PROJECTION,DISTANCE->projections++;
                    case CROSSED->{if(Boolean.TRUE.equals(a.answer))crossed++;}
                    case NEAR->{if(Boolean.TRUE.equals(a.answer))near++;}
                    case ADVANCE->{if(Boolean.TRUE.equals(a.answer))advances++;}
                    case JOIN->{if(a.answer instanceof Integer index && index>0)joins++;}
                }
                add(name+"|"+x.task+"|"+x.guard+"|"+x.time+"|"+a.answer+"|"+a.movement+"|"+a.horizontal+"|"+
                    a.lastMotion+"|"+a.lastHorizontal+"|"+a.wroteMotion+"|"+a.wroteHorizontal+"|"+a.cursor+
                    "|"+a.steps+"|"+a.contacts+"|"+a.blocked+"|"+a.fault+"|");
                number(a.rise);
                for(Object event:a.events){
                    if(event instanceof AABB box){
                        add("B");number(box.minX);number(box.minY);number(box.minZ);
                        number(box.maxX);number(box.maxY);number(box.maxZ);
                    }else add(event+"|");
                }
                add("\n");
            }
            return list;
        }
        Observation once(String name,Input x)throws Exception{return series(name,x).getFirst();}
        static Input at(double x,double y,double z,long tick,int guard){
            var f=new Input(Task.TIMERS);f.time=tick;f.position=new Vec3(x,y,z);f.guard=guard;return f;
        }
        void timing()throws Exception{
            var line=series("progress",at(0,65,0,10,0),at(0,66,0,11,0),at(1,66,0,12,0),
                at(Math.nextUp(1.0),66,0,13,0),at(1,68,0,14,1),at(1,68,0,15,0));
            System.out.println("timeline "+line.stream().map(Observation::brief).toList());
            check(line.stream().map(z->z.movement.base).toList().equals(List.of(7L,11L,11L,13L,13L,15L)),line);
            check(line.stream().map(z->z.horizontal.base).toList().equals(List.of(9L,9L,9L,13L,14L,14L)),line);
            for(int guard=0;guard<3;guard++)for(double x:new double[]{-1.2,-1,-0.5,0,Math.nextDown(1.0),1,Math.nextUp(1.0),2,Double.NaN})
                for(double y:new double[]{64,65,66})for(int mask=0;mask<8;mask++){
                    var f=at(x,y,0,20+mask,guard);
                    if((mask&1)!=0)f.from=new Vec3(0,66,0);
                    if((mask&2)!=0)f.xz=new Vec3(2,64,0);
                    if((mask&4)!=0)f.xz=null;
                    once("axes",f);
                }
            for(int i=0;i<2;i++){
                var f=at(0,64,0,20,i);f.from=null;check(once("missing-anchor",f).fault.equals("null"),i);
            }
        }
        void geometry()throws Exception{
            double[] progress={-.1,0,.15,.15000001,.6499999,.65,.8,.9,1,1.01,1.8,Double.NaN};
            for(Task id:List.of(Task.PROJECTION,Task.DISTANCE))for(int guard=0;guard<=1;guard++)
                for(double length:new double[]{0,Math.nextDown(.001),.001,Math.nextUp(.001),4,15,-10})
                    for(double along:progress)for(double offset:new double[]{0,1.65,Math.nextUp(1.65),-2}){
                        var x=new Input(id);x.guard=guard;x.position=new Vec3(offset,73,length*along);
                        x.end=new Vec3(0,82,length);
                        var a=once("projection",x);
                        if(guard==0 && length==0 && id==Task.PROJECTION && Double.isFinite(along))
                            check(a.answer.equals(Math.abs(offset)<=1.65?1.0:0.0),a);
                    }
            for(double prev:new double[]{0,7,8.95,9,9.9,10.05,10.1,11})for(double now:progress)
                for(double x:new double[]{0,1.65,2.1,Math.nextUp(2.1),-4})for(int guard=0;guard<=3;guard++){
                    var f=new Input(Task.CROSSED);f.previous=new Vec3(0,65,prev);
                    f.position=new Vec3(x,63,now*10);f.guard=guard;once("cross",f);
                }
            for(double d:new double[]{Math.nextDown(.05),.05,Math.nextUp(.05)}){
                var f=new Input(Task.CROSSED);
                f.start=new Vec3(0,64,-1);f.end=ORIGIN;f.position=new Vec3(0,64,d);
                check(once("minimum",f).answer.equals(d>=.05),d);
            }
            for(double d:new double[]{Math.nextDown(8.0),8,Math.nextUp(8.0)}){
                var f=new Input(Task.NEAR);f.position=new Vec3(0,70,d);
                check(once("eighty",f).answer.equals(d>=8),d);
            }
            var f=new Input(Task.CROSSED);
            f.previous=new Vec3(-6,64,9);f.position=new Vec3(6,64,11);
            check(once("sweep",f).answer.equals(true),"sweep passes across endpoint");
        }
        static Input route(Task t,int warp,int i,int guard){
            var x=new Input(t);x.cursor=i;x.guard=guard;
            if(warp>=0)x.path.set(warp,new Node(warp,x.path.get(warp).position(),Kind.SECOND));
            return x;
        }
        void routes()throws Exception{
            for(Task t:List.of(Task.ADVANCE,Task.NEAR,Task.JOIN)){
                for(int i=-1;i<=3;i++)for(int guard=0;guard<4;guard++)for(int warp=-1;warp<=2;warp++)
                    for(int flags=0;flags<8;flags++){
                        var x=route(t,warp,i,guard);x.noPlayer=(flags&1)!=0;
                        x.noVelocity=(flags&2)!=0;x.wasGrounded=(flags&4)==0;
                        once("route",x);
                    }
                for(int i=0;i<3;i++){
                    var x=new Input(t);x.path.set(i,null);
                    once("null-node",x);
                }
                for(int n=0;n<=1;n++){
                    var x=new Input(t);x.path=x.path.subList(0,n);x.cursor=0;
                    once("short-route",x);
                }
            }
            for(Task t:List.of(Task.JOIN,Task.ADVANCE))
                for(double z:new double[]{-1,1.5,Math.nextUp(1.5),6.49999,6.5,7.95,9.9,10,11,16})
                    for(double x:new double[]{0,1.65+.4,Math.nextUp(1.65+.4),3})
                        for(Zone zone:Zone.values()){
                            Input f=new Input(t);f.position=new Vec3(x,64,z);f.zone=zone;
                            once("edges",f);
                        }
            var warp=route(Task.JOIN,1,1,0);warp.position=new Vec3(0,64,11);
            check(once("warp-stop",warp).answer.equals(1),"cannot bypass warp");
            var flat=route(Task.ADVANCE,-1,1,0);
            check(once("walk",flat).answer.equals(true),"ordinary advance");
        }
        void generated()throws Exception{
            Random r=new Random(479311);
            for(int i=0;i<1000;i++){
                var task=Task.values()[r.nextInt(Task.values().length)];
                var f=new Input(task);f.position=new Vec3(r.nextGaussian(),64+r.nextDouble(),r.nextDouble()*6);
                f.end=new Vec3(r.nextGaussian(),64,r.nextDouble()*6);f.previous=f.position.add(r.nextGaussian(),.2,r.nextGaussian());
                f.guard=i%11==0?1:0;f.from=f.previous;f.xz=r.nextBoolean()?f.previous:ORIGIN;
                f.wasGrounded=r.nextBoolean();f.sprint=r.nextBoolean();
                f.zone=Zone.values()[r.nextInt(Zone.values().length)];
                f.velocity=new Vec3(r.nextGaussian()*.1,0,r.nextGaussian()*.1);
                f.observedTicks=1+r.nextInt(16);f.ice=r.nextBoolean();
                f.path.clear();int n=2+r.nextInt(8);
                for(int j=0;j<n;j++)f.path.add(new Node(j,new Vec3(r.nextGaussian()*.5,64+r.nextInt(3),j),
                    r.nextInt(7)==0?Kind.SECOND:r.nextBoolean()?Kind.WALK:Kind.JUMP));
                f.cursor=r.nextInt(n-1);
                once("generated",f);
            }
        }
        void failures()throws Exception{
            for(Task t:Task.values()){
                var x=new Input(t);
                int n=once("base",x).events.size();
                for(int i=1;i<=n;i++){
                    if(i>25 && i<=n-8 && i%17!=0)continue;
                    x.fail=i;
                    var a=once("failure",x);
                    check(a.fault.equals("injected") && a.events.size()==i,a.brief());
                }
            }
        }
        Trace all()throws Exception{
            timing();geometry();routes();generated();failures();
            var t=new Trace(cases,timers,movement,horizontal,projections,crossed,near,advances,joins,simulated,
                injected,invalid,differences,ordinary,HexFormat.of().formatHex(hash.digest()));
            System.out.println("changed "+changes);
            System.out.println(t);
            check(differences==0,t);
            return t;
        }
    }
    public static Trace stall(Path a,Path b)throws Exception{return new Checks(a,b).all();}
    public static void main(String... args)throws Exception{
        stall(Path.of(args[0]),Path.of(args[1]));
        System.out.println("PASS WALK movement timers, horizontal projection, stall advance and route join");
    }
}
