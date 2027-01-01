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
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import org.objectweb.asm.Handle;
import org.objectweb.asm.Type;
import org.objectweb.asm.tree.InvokeDynamicInsnNode;

/**
 * Keep the actual scheduling lambda, generation checks, installation,
 * catch-up, progress and stop methods. Script the asynchronous dispatch
 * boundary, route search, player, world, keys and timer outputs.
 */
public final class WalkHandoffProbe extends WalkDispatchProbe {
    static final Map<String,String> MEMBERS=Map.ofEntries(
        Map.entry("IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl","stopped"),
        Map.entry("IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl","failed"),
        Map.entry("IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII","goal"),
        Map.entry("lllIlIIIIIllIIIIlllIlllIIIlllIllllIIIlIIlIlIIlllIIIIIlIllIlIlIlllIlIIlllIIlIlIIlllIlI","debug"),
        Map.entry("lIlIIIlIlIllllIlIIllIIllIIIIllllIIlIIlllIlIIIlIIlIIIlllIlIllIIlIllllIIIlIlIllIIllIlll","computing"),
        Map.entry("IIllIlIIIIlIllllllllllIlIIllIIIIllIlIllIlllIIlIIlIIIIIlIlIIlIlIIlIllIllIIIIIllllIlIIl","generation"),
        Map.entry("llIIlIIIlIlIlIIIllIlIlllllllllIllIlIlIIIlIlIllIllIIIllIIlllllIIllIlIIlIllllIlIllIlllI","active"),
        Map.entry("IllIlllIlIIlIlIllIlllIlIlIIIIIIIllllllIIIIIllIIIlIlIllllIlllIllIllllIllllIlllllIllIIl","pendingRelease"),
        Map.entry("IlIlIlIIIIIlIllllllIllIIIIllIlIIlIIIlllllIllIIlIIlIIIllIlIlIIllIlIIllIIllllIlIIllIlIl","prefetch"),
        Map.entry("IIllllIllllIIIIllIIlIllIIlIllIlIlllIlIlIlIIIllIllIllIllIlIIIlllIlllIlIllllIlIIlIIllll","running"),
        Map.entry("IIllIlIlIlIIlIIIlIIIIlIlIllllIlIlIIIIlIIlIIlIIlllIllllllIlIIIlIllIllIlllIlIllIllIllIl","installed"),
        Map.entry("llIIllIIllIlIIlIIllllIlIlIIllIlIIIlIIlIIIIlIIIIllIllllIIlIIlllIllIllIlIllIIlllIlIlIlI","pending"),
        Map.entry("IllIIlllIIIlllllIlIIIllllIllIIlIIIIIlIIIIIIlIlllllllIIIlllIIllllIlIlIlIIlIlIIlllIllll","target"),
        Map.entry("lllllIllllIlIIIIIIlllIIllllllIlIlIIlIIllIIlllllIIlIIIIIIlllllIIllllllllIIIlllIlllllll","next"),
        Map.entry("llllllIIIlIlIIIllllIIIIllIIlIlIlIIIlIIlIlIIIlllIlIllIlllIIllIlIIIIIllIlIlIlIlllllllIl","directTarget"),
        Map.entry("lIIIIIllIllIllIllllIIlllIlIlllIIIlIllIlIlIIIIIIIIlIIllllIIIIIIIllIlIlIIIlIlIllIllIlll","directOrigin"),
        Map.entry("IIllIllIlllIlllIIllIlIIlllIlIIlIIIIIIIlIllIlIlIlIIIlIIIlllIIIIlIllIlIlIlllIIIllIllIll","reachable"),
        Map.entry("IIlllllIlIIlIllIllllIlIIlIIIlllllIIllIlIlIlIIIIlllIIlllIllIllIIIIIllllIIIIllllIIlIlII","ahead"),
        Map.entry("IIlllllIlIlIIIIIlIIlllllIIIIllIlIIIIllIIllIIIIllIIIIIIIIlllIllIllIlIllIIlllIlllIlIlll","sampleAt"),
        Map.entry("lIllIIllIlllIlIlllIllIlIlIIIllllllllllIlllIllIlIIlIIlllIlIIlllIlIIIlllIIllIIllIllIlII","aim"),
        Map.entry("IIIlIIIIIlIllIIllIlIIllIIllIlllIllIIIllIlIlIlIIIIIllIIIIlIlllIIIIIllIIlIIlIllIllIIIll","move"),
        Map.entry("IIIlllIIIIlIIllIlIIIllIIIllllllIIIIIIlIIIlllllIIIlllllIIIIIlIIlIIlIIIIIIIIlIlllIIlIlI","stall"),
        Map.entry("lIIlllIlIIlIIIllIllllllIIIIIIllIIllIIIIIllIllIllllllIIlIIlIIIlllIIIIIlIIllIlIIIIIIIlI","last3d"),
        Map.entry("lIlllllIIIIlllllIlIIIIIIIllllIlIllIllIIlIIIIIIIIIlIlIIIlIIlIlIIIlIlllIllIIllIllIllllI","lastXZ"),
        Map.entry("IlllllIllIlIIlIllllIlIlIIlIIllIlIIlIIllIlllllllllIlIIlIIlIlIlIIIllIlIllllIIIlIIlllIIl","blocked"),
        Map.entry("IIllllIllIlIIIIIllIIllIlllIIlIIIIlIllIIlllllIIlllIIIllIlllIIlIlIIlIIlIIIlIIlllIlIIIII","shortcuts"),
        Map.entry("lIIIIlllllIlIllIllllllllllllIIllIllIIlllllIlIIIlIlIIIIIIlIIllIIIIIlIIIllIIIIlIIlIIlII","repath"),
        Map.entry("lIllllIlllIIllIllllllIIIIIIIIIIllIIlllIIIlllIIlIIIIllIIllIIllIIllIIIIlllIIIlIlllIlIlI","direct"),
        Map.entry("lIlIllIlIlIIlIllIlllllIlIllIlIIllIlIIIIlllIIIIlIIIIIlllIIIlIIIIlIIIIllllllIIIIllIIllI","jam"),
        Map.entry("IIIlllIIlIIIIlIIIIIllIIIIlllIllIlIIIlllIlIlllllllllIlIIIllIIlIIlllIlIlllIllIllIIIIIII","interval"),
        Map.entry("llIllIIIlllIlIIIIlIlIIlIlIllllIlIlllIIlllllIlIllllIIllIIllllIIIllIIIlIIlIIlllIlllllIl","rate"),
        Map.entry("IIIlIIllIIlIlIlIlllIIIIlIlIIIIlIllllllIIlllIllIlllIlIllIIllllIIIllllIIlIlIllIIIIllIll","cooldown"));
    public static class Timer extends Clock {
        final String id;
        Timer(String name){super(true);id=name;}
        public void f(){event("reset:"+id);}
        public void a(int offset){event("offset:"+id+":"+offset);}
    }
    public static class Controller extends Host {
        public boolean stopped,failed,debug,computing,active,pendingRelease,prefetch,running,installed,reachable;
        public int generation,next,ahead,sampleAt,blocked;
        public long interval=100,rate=450,cooldown=650;
        public BlockPos goal,target;
        public List<Node> pending;
        public Vec3 directTarget,directOrigin,aim,last3d,lastXZ;
        public final Timer move=new Timer("move"),stall=new Timer("stall"),shortcuts=new Timer("shortcut"),
            repath=new Timer("repath"),direct=new Timer("direct"),jam=new Timer("jam");
    }
    enum ActionMode { REQUEST, WORKER, ADOPT, EXHAUSTED, ADVANCE }
    enum Route { NULL, EMPTY, ONE, TWO, MATCH, BARRIER, LINE, TURN }
    static final BlockPos DEST=new BlockPos(0,63,10),OTHER=new BlockPos(9,63,-3);
    static class Case extends Setup {
        ActionMode mode=ActionMode.WORKER;
        Route answer=Route.LINE;
        int generation=17,captured=17,pendingIndex=2;
        boolean stopped,failed,report,active=true,prefetch,installed,missingGoal,noDestination,skipQueue;
        boolean emptyOld,noClient,race,solverThrows;
        Vec3 source=new Vec3(0,64,0);
        Case(){cursor=1;}
    }
    static Case trial;
    static Controller current;
    static List<Node> answer;
    static Function0<?> job;
    static int solves,queued,controls,locked;
    static boolean sneaking;
    public static class Buttons extends Keys {
        public static final Buttons INSTANCE=new Buttons();
        public void t(){event("release");controls++;held=0;sneaking=false;}
        @Override public void a(String key,boolean value){
            if(key.equals("sneak")){event("sneak:"+value);sneaking=value;}
            else super.a(key,value);
        }
    }
    public static class Queue {
        public static final Queue INSTANCE=new Queue();
        public Future<?> a(Function0<?> task){
            check(!Thread.holdsLock(Search.INSTANCE),"scheduled under solver lock");
            event("queue:"+current.generation+":"+current.computing);
            check(job==null,"nested pending jobs");++queued;job=task;
            return new CompletableFuture<>();
        }
    }
    public static class Search {
        public static final Search INSTANCE=new Search();
        public List<Node> a(Object goal,boolean report){
            check(Thread.holdsLock(this),"solver lock");++locked;++solves;
            event("solve:"+goal+":"+report);
            if(trial.race){current.generation++;current.goal=OTHER;}
            if(trial.solverThrows)throw FAILURE;
            return answer;
        }
    }
    public static class Chat {
        public static void c(String line){event("warning:"+line);}
        public static void g(String line){event("debug:"+line);}
    }
    public static class Mode {public static int c(){return 111;}}
    @Override Join bindings(boolean walk){
        return new Join(walk){
            @Override public String map(String name){
                if(name.equals("me/octo/client/utils/llIIlIllllIllllIlIIIlllIllllIlllIlIllIIIIlIlIlllIIIllIIlllIIllllIlllIIIllIlIIIIIIIlll"))return Type.getInternalName(Mode.class);
                if(name.equals("me/octo/client/utils/IIIlIIIIlIlIIllIIIIIlIlllIIIIlllIllllIllllIllllIIllllIlIIIlIlIIIIIIlllIIIlllIllIIIlII"))return Type.getInternalName(Queue.class);
                if(name.equals("me/octo/client/utils/player/pathfinder/IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI"))return Type.getInternalName(Search.class);
                if(name.equals("me/octo/client/utils/player/IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI"))return Type.getInternalName(Chat.class);
                if(name.equals("me/octo/client/utils/lIIllIIIlllIIIlIIIIllllllIIlllIIllllIIIllllllllIIlIIIlllIllllIlllIllIIIIIIllIIIlllIlI"))return Type.getInternalName(Timer.class);
                if(name.equals(CONTROL))return Type.getInternalName(Buttons.class);
                return super.map(name);
            }
            @Override public String mapFieldName(String owner,String name,String desc){
                if(owner.equals(W)&&MEMBERS.containsKey(name))return MEMBERS.get(name);
                if(owner.equals("me/octo/client/utils/IIIlIIIIlIlIIllIIIIIlIlllIIIIlllIllllIllllIllllIIllllIlIIIlIlIIIIIIlllIIIlllIllIIIlII")&&name.equals("IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl"))return "INSTANCE";
                if(owner.equals("me/octo/client/utils/player/pathfinder/IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI")&&name.equals("IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI"))return "INSTANCE";
                return super.mapFieldName(owner,name,desc);
            }
        };
    }
    @Override Class<?> parts(JarFile jar,String name,Set<String> fields,Class<?> parent,String... specs)throws Exception{
        if(!name.equals(SIM))return super.parts(jar,name,fields,parent,specs);
        var use=new HashSet<>(fields);use.addAll(List.of("lIlIIllIIIIIIIIlIllIllIllIIIlIlllIlIlIllIlIIlllIllIIIllllllIlIlIIlIIIllIIIlIIlIIIIlll","IlIIlllIllIIlIlllIlIIlIIlIIIlllIIIllIlIllllllIlllIIIIIIlIlIIIIllIIlllIIlIlIIIIlllllII","lIIIIIIlllIlllllIlllIllIIIlIlllIllIlIllIIIlllIlIllIlIllllllIIlIIlIlllIIIlIIIlIIlIlIIl"));
        var extra=new ArrayList<>(Arrays.asList(specs));extra.add("j()V");
        return super.parts(jar,name,use,parent,extra.toArray(String[]::new));
    }
    @Override Class<?> joined(JarFile jar,String name,Set<String> fields,Class<?> parent,String... specs)throws Exception{
        var extra=new LinkedHashSet<>(Arrays.asList(specs));
        if(name.equals(METRIC))extra.add("a(Lme/octo/client/utils/lIIlIIlllIllIlIIIlIlIIlIlIIllllIIIIlIlIllIlllllllIIllIlllIIllIllIlIlIIllIllIlIIllIlII;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;DDILjava/lang/Object;)Ljava/util/ArrayList;");
        if(name.equals(W)){
            var ray=super.joined(jar,"me/octo/client/utils/lIllIIlIlIlIlllllIlIIIIlIIlllllllIlllIllIIIlllIIlIIlIllllllllIlIlIlllIlIIIIllIlIIIllI",Set.of("IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI"),Object.class,"a(Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;D)Z","a(Lkotlin/NoWhenBranchMatchedException;)Lkotlin/NoWhenBranchMatchedException;");
            ray.getField("IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI").set(null,ray.getConstructor().newInstance());
            parent=Controller.class;
            extra.addAll(List.of("a(ILme/octo/client/IIIIIllIIlIIlllIIllllllIllIlIlIllllllllIIIIlIlIIIIlIlIlIlIllIlIIIIIIlllIIIIllIlllIlll;ZLnet/minecraft/world/phys/Vec3;Lnet/minecraft/core/BlockPos;)Lkotlin/Unit;","a(Lnet/minecraft/core/BlockPos;Z)V","g()V","g(Ljava/util/List;)Z","h(Ljava/util/List;)Z","s()V","v()V",
                "w()V","d(Z)V","t()V","a(I)V","b(Ljava/util/List;Lnet/minecraft/world/phys/Vec3;)I","a(Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;)D","b(Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;)D"));
            var full=WalkArrivalProbe.read(jar,name);
            var schedule=WalkArrivalProbe.require(full,"a","(Lnet/minecraft/core/BlockPos;Z)V");
            for(var insn:schedule.instructions)if(insn instanceof InvokeDynamicInsnNode dyn)
                for(Object arg:dyn.bsmArgs)if(arg instanceof Handle h && h.getOwner().equals(name))
                    extra.add(h.getName()+h.getDesc());
        }
        return super.joined(jar,name,fields,parent,extra.toArray(String[]::new));
    }
    final Method request,worker,adopt,exhausted,advance;
    final Field steering,point,pitch;
    final int finals,volatiles,fields;
    WalkHandoffProbe(Path archive)throws Exception{
        super(archive);
        request=walker.getDeclaredMethod("a",BlockPos.class,boolean.class);
        worker=walker.getDeclaredMethod("a",int.class,walker,boolean.class,Vec3.class,BlockPos.class);
        adopt=walker.getDeclaredMethod("g");exhausted=walker.getDeclaredMethod("g",List.class);
        advance=walker.getDeclaredMethod("h",List.class);
        for(Method m:List.of(request,worker,adopt,exhausted,advance))m.setAccessible(true);
        steering=sim.getField("lIlIIllIIIIIIIIlIllIllIllIIIlIlllIlIlIllIlIIlllIllIIIllllllIlIlIIlIIIllIIIlIIlIIIIlll");point=sim.getField("IlIIlllIllIIlIlllIlIIlIIlIIIlllIIIllIlIllllllIlllIIIIIIlIlIIIIllIIlllIIlIlIIIIlllllII");pitch=sim.getField("lIIIIIIlllIlllllIlllIllIIIlIlllIllIlIllIIIlllIlIllIlIllllllIIlIIlIlllIIIlIIIlIIlIlIIl");
        try(var jar=new JarFile(archive.toFile())){
            var list=WalkArrivalProbe.read(jar,W).fields.stream().filter(x->!java.lang.reflect.Modifier.isStatic(x.access)).toList();
            finals=(int)list.stream().filter(f->java.lang.reflect.Modifier.isFinal(f.access)).count();
            volatiles=(int)list.stream().filter(f->java.lang.reflect.Modifier.isVolatile(f.access)).count();
            fields=list.size();
        }
    }
    static final class Tracked extends ArrayList<Node> {
        Tracked(List<Node> seed){super(seed);}
        @Override public int size(){event("size:"+super.size());return super.size();}
        @Override public boolean isEmpty(){event("empty:"+super.isEmpty());return super.isEmpty();}
        @Override public Node get(int n){event("read:"+n);return super.get(n);}
    }
    static Node n(int id,double z,Kind type){return new Node(id,new Vec3(0,64,z),type);}
    static List<Node> route(Route kind){
        Node a=n(0,0,Kind.WALK),b=n(1,.1,Kind.WALK),c=n(2,0,Kind.SECOND),d=n(3,5,Kind.JUMP);
        return switch(kind){
            case NULL->null;
            case EMPTY->new Tracked(List.of());
            case ONE->new Tracked(List.of(a));
            case TWO->new Tracked(List.of(a,d));
            case MATCH->new Tracked(List.of(a,b));
            case BARRIER->new Tracked(List.of(a,b,c,d));
            case LINE->new Tracked(List.of(a,b,n(4,1,Kind.WALK),n(5,3,Kind.WALK),d));
            case TURN->new Tracked(List.of(a,n(6,5,Kind.WALK),new Node(7,new Vec3(6,64,2),Kind.JUMP),c));
        };
    }
    record Reply(String value,String path,int cursor,int ahead,int generation,boolean active,boolean failed,
                 boolean stopped,boolean computing,boolean prefetch,boolean pendingRelease,boolean installed,
                 BlockPos goal,BlockPos pendingGoal,boolean pending,int pendingIndex,Vec3 last3d,Vec3 lastXZ,
                 boolean resetAim,boolean resetTracking,int solves,int queued,int released,boolean sneak,
                 int held,boolean steering,boolean hasTarget,boolean pitch,int ticks,String fault,List<Object> events){
        String brief(){return path+" index="+cursor+" gen="+generation+" active="+active+" computing="+computing+" "+fault;}
    }
    Reply evaluate(Case x)throws Exception{
        trial=x;test=x;WalkSegmentProbe.plan=x;reset(x);terrain(x);job=null;
        WalkSegmentProbe.calls=WalkSegmentProbe.guards=solves=queued=controls=locked=0;
        held=1;sneaking=false;
        rise.setDouble(null,0);set.invoke(simulator,false);
        steering.setBoolean(null,true);point.set(null,x.end);pitch.setBoolean(null,true);
        Controller h=(Controller)walker.getConstructor().newInstance();current=h;
        h.world=new World();h.world.level=client.level;
        client.player=h.world.player=x.noPlayer?null:new Body();
        if(x.noClient)h.world=null;
        h.cursor=x.cursor;h.ahead=12;h.failed=x.failed;h.active=x.active;h.installed=x.installed;
        h.stopped=x.stopped;h.computing=x.mode==ActionMode.WORKER;h.generation=x.generation;h.prefetch=x.prefetch;
        h.goal=x.missingGoal?null:DEST;h.debug=x.report;h.sampleAt=7;h.aim=x.end;
        h.last3d=h.lastXZ=x.end;h.directTarget=x.end;h.directOrigin=x.start;h.reachable=true;
        h.previous=decode(1);h.blocked=9;
        h.tickLimit=x.observedTicks;h.margin=x.margin;
        List<Node> old=route(x.emptyOld?Route.EMPTY:Route.TWO);
        answer=route(x.answer);
        h.route=old;h.pending=answer;h.target=x.noDestination?null:OTHER;h.next=x.pendingIndex;
        Object result=null;
        String fault="ok";
        try{
            switch(x.mode){
                case REQUEST->{
                    request.invoke(h,DEST,x.report);
                    if(job!=null&&!x.skipQueue){
                        var first=job;job=null;result=first.invoke();
                    }
                }
                case WORKER->result=worker.invoke(null,x.captured,h,x.report,x.source,DEST);
                case ADOPT->adopt.invoke(h);
                case EXHAUSTED->result=exhausted.invoke(h,answer);
                case ADVANCE->{h.route=answer;result=advance.invoke(h,answer);}
            }
        }catch(Throwable error){
            Throwable t=error instanceof InvocationTargetException?error.getCause():error;
            if(t==FAILURE)fault="injected";
            else if(t instanceof NullPointerException && (x.answer==Route.NULL || x.noClient))fault="null";
            else if(t instanceof ClassCastException && x.guard==1 && x.mode==ActionMode.ADVANCE)fault="cursor-cast";
            else if(t instanceof IndexOutOfBoundsException && x.mode==ActionMode.ADVANCE)fault="invalid-index";
            else throw error;
        }
        check(!Thread.holdsLock(Search.INSTANCE) && locked==solves,"solver monitor");
        String path=h.route==null?"none":h.route==answer?"new":h.route==old?"old":"unexpected";
        return new Reply(result==Unit.INSTANCE?"unit":String.valueOf(result),path,h.cursor,h.ahead,h.generation,h.active,
            h.failed,h.stopped,h.computing,h.prefetch,h.pendingRelease,h.installed,h.goal,h.target,h.pending!=null,h.next,
            h.last3d,h.lastXZ,h.aim==null && h.sampleAt==-1,
            h.directOrigin==null && h.directTarget==null && !h.reachable && h.previous==null && h.blocked==0,
            solves,queued,controls,sneaking,held,steering.getBoolean(null),point.get(null)!=null,pitch.getBoolean(null),
            WalkSegmentProbe.calls,fault,log);
    }
    public record Trace(int cases,int requests,int solved,int adopted,int advances,int stopped,int deferred,
        int simulated,int injected,int invalid,int differences,int answers,int fields,int finals,int volatiles,String sha256){}
    static class Checks {
        final WalkHandoffProbe ref,other;
        final MessageDigest hash;
        int cases,requests,solved,adopted,advances,stopped,deferred,simulated,injected,invalid,differences,answers;
        final Map<String,Integer> changes=new TreeMap<>();
        Checks(Path a,Path b)throws Exception{
            ref=new WalkHandoffProbe(a);other=b==null?null:new WalkHandoffProbe(b);
            hash=MessageDigest.getInstance("SHA-256");
        }
        void add(String s){hash.update(s.getBytes(StandardCharsets.UTF_8));}
        String brief(Reply r){
            String out=r.toString();
            return out.substring(0,out.indexOf(", events="));
        }
        Reply compare(String group,Case x)throws Exception{
            var a=ref.evaluate(x);var b=other==null?a:other.evaluate(x);
            if(!a.equals(b)){
                ++differences;
                if(!brief(a).equals(brief(b)))++answers;
                if(changes.merge(group,1,Integer::sum)==1)
                    System.out.println("first "+group+" ref="+a.brief()+" rebuilt="+b.brief());
            }
            ++cases;
            if(x.mode==ActionMode.REQUEST)++requests;
            if(x.mode==ActionMode.ADVANCE)++advances;
            if(x.mode==ActionMode.ADOPT && a.path.equals("new"))++adopted;
            if(a.pendingRelease)++deferred;
            if(a.stopped && a.released>0)++stopped;
            solved+=a.solves;simulated+=a.ticks;
            if(a.fault.equals("injected"))++injected;
            else if(!a.fault.equals("ok"))++invalid;
            add(group+"|"+brief(a)+"|");
            for(Object e:a.events){
                if(e instanceof AABB q){
                    for(double d:new double[]{q.minX,q.minY,q.minZ,q.maxX,q.maxY,q.maxZ})add(Math.round(d*1e8)+";");
                }else add(e+"|");
            }
            add("\n");return a;
        }
        static Case setup(ActionMode mode,Route type){Case x=new Case();x.mode=mode;x.answer=type;return x;}
        void basic()throws Exception{
            for(ActionMode action:List.of(ActionMode.WORKER,ActionMode.REQUEST)){
                Case x=setup(action,Route.LINE);
                var a=compare("initial",x);
                check(a.solves==1 && a.queued==(action==ActionMode.REQUEST?1:0)
                    && a.active && a.installed && !a.computing && !a.stopped && a.path.equals("new")
                    && a.cursor==0 && a.ahead==0,a.brief());
                for(Route r:List.of(Route.NULL,Route.EMPTY)){
                    x=setup(action,r);x.report=true;
                    a=compare("empty",x);
                    check(a.failed && !a.computing && a.pendingRelease && a.stopped && a.released==0
                        && a.generation==18 && a.resetTracking && a.events.contains("warning:Path is null or empty"),a.brief());
                }
                x=setup(action,Route.MATCH);x.installed=true;
                a=compare("used",x);
                check(a.pendingRelease && !a.active && a.cursor==2 && !a.computing && a.path.equals("none"),a.brief());
                x.answer=Route.BARRIER;
                a=compare("barrier",x);
                check(a.cursor==2 && a.active && !a.pendingRelease && a.path.equals("new"),a.brief());
                x.solverThrows=true;
                a=compare("thrown",x);
                check(a.failed && !a.computing && a.fault.equals("injected"),a.brief());
            }
            var x=setup(ActionMode.WORKER,Route.LINE);x.race=true;
            var a=compare("stale",x);
            check(a.generation==18 && a.queued==1 && a.stopped && a.computing && a.path.equals("old"),a.brief());
            x=setup(ActionMode.ADVANCE,Route.BARRIER);
            a=compare("warp",x);
            check(a.cursor==2 && a.sneak && a.released==1 && a.held==0 && !a.steering && !a.hasTarget && !a.pitch,a.brief());
            x.cursor=3;
            a=compare("end",x);
            check(a.cursor==4 && a.stopped && a.released==1 && a.resetTracking && !a.pendingRelease,a.brief());
            x.cursor=0;x.guard=1;
            a=compare("cursor-cast",x);
            check(a.cursor==1 && a.fault.equals("cursor-cast") && a.events.size()==1,a.brief());
        }
        void sequences()throws Exception{
            for(int bits=0;bits<32;bits++)for(var r:Route.values())for(var idx:new int[]{-1,0,2,7}){
                var x=setup(ActionMode.ADOPT,r);x.pendingIndex=idx;
                x.stopped=(bits&1)!=0;x.active=(bits&2)!=0;x.noPlayer=(bits&4)!=0;
                x.noDestination=(bits&8)!=0;x.report=(bits&16)!=0;x.failed=true;
                var a=compare("adopt",x);
                if(r==Route.NULL){
                    check(Objects.equals(a.pendingGoal,x.noDestination?null:OTHER),"unpaired goal");
                }else{
                    check(!a.pending && a.pendingGoal==null,"consume");
                    if(!x.noDestination && !x.stopped && x.active && r!=Route.EMPTY){
                        check(a.cursor==Math.clamp(idx,0,answer.size()-1) && a.resetAim && a.ahead==a.cursor
                            && a.last3d.equals(x.noPlayer?Vec3.ZERO:x.position) && a.last3d.equals(a.lastXZ)
                            && a.goal.equals(OTHER) && !a.failed,a.brief());
                    }else check(a.path.equals("old"),a.brief());
                }
            }
            for(var mode:List.of(ActionMode.ADVANCE,ActionMode.EXHAUSTED))for(var r:Route.values())
                for(int index=-2;index<7;index++)for(int guard=0;guard<3;guard++){
                    Case x=setup(mode,r);x.cursor=index;x.guard=guard;
                    compare(mode+"-"+guard,x);
                }
            for(int mask=0;mask<128;mask++)for(var r:Route.values()){
                Case x=setup(ActionMode.WORKER,r);
                x.captured=(mask&1)==0?17:15;
                x.stopped=(mask&2)!=0;x.prefetch=(mask&4)!=0;x.missingGoal=(mask&8)!=0;
                x.installed=(mask&16)!=0;x.noPlayer=(mask&32)!=0;x.guard=(mask>>6);
                x.failed=(mask%5)==0;x.report=(mask%3)==1;
                compare("worker-"+x.guard,x);
            }
            Random rand=new Random(789758);
            for(int i=0;i<600;i++){
                var r=Route.values()[rand.nextInt(Route.values().length)];
                Case x=setup(i%2==0?ActionMode.REQUEST:ActionMode.WORKER,r);
                x.installed=true;x.position=new Vec3(rand.nextDouble()*.45,64,rand.nextDouble()*6);
                x.source=new Vec3(0,64,rand.nextDouble()*3-1);
                x.report=rand.nextBoolean();x.race=i%7==1;x.noPlayer=i%13==1;
                x.zone=Zone.values()[rand.nextInt(Zone.values().length)];x.skipQueue=i%10==0;
                x.failed=rand.nextBoolean();x.wasGrounded=rand.nextBoolean();
                x.sprint=rand.nextBoolean();x.prefetch=rand.nextBoolean();
                x.observedTicks=1+rand.nextInt(25);x.cursor=rand.nextInt(4);
                compare("generated",x);
            }
        }
        void faults()throws Exception{
            for(ActionMode mode:ActionMode.values())for(Route r:List.of(Route.EMPTY,Route.LINE,Route.BARRIER)){
                Case x=setup(mode,r);x.installed=true;x.report=true;
                int count=compare("fault-base",x).events.size();
                for(int i=1;i<=count;i++){
                    if(i>50 && i<=count-10 && i%13!=0)continue;
                    x.fail=i;
                    var a=compare("failure",x);
                    check(a.fault.equals("injected") && a.events.size()==i,a.brief());
                }
            }
        }
        Trace all()throws Exception{
            basic();sequences();faults();
            var t=new Trace(cases,requests,solved,adopted,advances,stopped,deferred,simulated,
                injected,invalid,differences,answers,ref.fields,ref.finals,ref.volatiles,HexFormat.of().formatHex(hash.digest()));
            System.out.println("changed "+changes);
            System.out.println(t);
            if(other!=null)System.out.println("fields "+other.fields+" final="+other.finals+" volatile="+other.volatiles);
            check(differences==0 && (other==null || ref.fields==other.fields && ref.finals==other.finals
                && ref.volatiles==other.volatiles),t);
            return t;
        }
    }
    public static Trace handoff(Path a,Path b)throws Exception{return new Checks(a,b).all();}
    public static void main(String... args)throws Exception{
        handoff(Path.of(args[0]),Path.of(args[1]));
        System.out.println("PASS WALK request, callback, route adoption, cursor and stop");
    }
}
