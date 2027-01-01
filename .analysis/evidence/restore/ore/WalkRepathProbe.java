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
import org.objectweb.asm.ClassWriter;
import org.objectweb.asm.Handle;
import org.objectweb.asm.Opcodes;
import org.objectweb.asm.Type;
import org.objectweb.asm.commons.ClassRemapper;
import org.objectweb.asm.tree.*;

/**
 * Run the repath lambda with its cost, join, timers and collision prediction.
 * Retain the volatile publication fields. A pair of latches controls precisely
 * when a caller increments the generation relative to the worker's single check.
 */
public final class WalkRepathProbe extends WalkDispatchProbe {
    static final String TIMER="me/octo/client/utils/lIIllIIIlllIIIlIIIIllllllIIlllIIllllIIIllllllllIIlIIIlllIllllIlllIllIIIIIIllIIIlllIlI";
    static final Map<String,String> VOLATILE=Map.ofEntries(
        Map.entry("IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl","stopped"),Map.entry("IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI","route"),Map.entry("IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll","cursor"),
        Map.entry("lIlIIIlIlIllllIlIIllIIllIIIIllllIIlIIlllIlIIIlIIlIIIlllIlIllIIlIllllIIIlIlIllIIllIlll","computing"),Map.entry("IIllIlIIIIlIllllllllllIlIIllIIIIllIlIllIlllIIlIIlIIIIIlIlIIlIlIIlIllIllIIIIIllllIlIIl","generation"),Map.entry("llIIlIIIlIlIlIIIllIlIlllllllllIllIlIlIIIlIlIllIllIIIllIIlllllIIllIlIIlIllllIlIllIlllI","active"),
        Map.entry("IIllllIllllIIIIllIIlIllIIlIllIlIlllIlIlIlIIIllIllIllIllIlIIIlllIlllIlIllllIlIIlIIllll","busy"),Map.entry("llIIllIIllIlIIlIIllllIlIlIIllIlIIIlIIlIIIIlIIIIllIllllIIlIIlllIllIllIlIllIIlllIlIlIlI","pending"),Map.entry("IllIIlllIIIlllllIlIIIllllIllIIlIIIIIlIIIIIIlIlllllllIIIlllIIllllIlIlIlIIlIlIIlllIllll","target"),
        Map.entry("lllllIllllIlIIIIIIlllIIllllllIlIlIIlIIllIIlllllIIlIIIIIIlllllIIllllllllIIIlllIlllllll","next"));
    static final Map<String,String> NAMES=Map.ofEntries(
        Map.entry("IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII","goal"),Map.entry("lllIlIIIIIllIIIIlllIlllIIIlllIllllIIIlIIlIlIIlllIIIIIlIllIlIlIlllIlIIlllIIlIlIIlllIlI","debug"),Map.entry("IlllllIllIlIIlIllllIlIlIIlIIllIlIIlIIllIlllllllllIlIIlIIlIlIlIIIllIlIllllIIIlIIlllIIl","jams"),
        Map.entry("lIIIIlllllIlIllIllllllllllllIIllIllIIlllllIlIIIlIlIIIIIIlIIllIIIIIlIIIllIIIIlIIlIIlII","repath"),Map.entry("lIlIllIlIlIIlIllIlllllIlIllIlIIllIlIIIIlllIIIIlIIIIIlllIIIlIIIIlIIIIllllllIIIIllIIllI","jam"),Map.entry("llIllIIIlllIlIIIIlIlIIlIlIllllIlIlllIIlllllIlIllllIIllIIllllIIIllIIIlIIlIIlllIlllllIl","interval"),
        Map.entry("lIIIllIlIIIlllIIllIIlllIIIlIIIllIIlIlllllllllIIIIIIllllllIllIllIIlIIIIIllIIIllIIIIlIl","distance"),Map.entry("IllIllIIllIIIIlIIlIlIIlIllIIIlIIlllIlIllIIlIlIIlllllIIIlIlIlIllIIIIIIlIlIIIIlllIllllI","improvement"),Map.entry("lIlIIIIIlIlIIIllIIIIlIlIllllllllllIIIIIIIIIIllIIlIlIIIlllIllIIlIIIlllIlIlIlIlllllIlII","shift"),
        Map.entry("llIlllIlIIllIlIllIIIIIIlllllIlIlIllIlIllIIIlIIIIIlIllIlIllIIIlllIllIlIIIllIllIIlIlllI","allowance"),Map.entry("IIIlIIllIIlIlIlIlllIIIIlIlIIIIlIllllllIIlllIllIlllIlIllIIllllIIIllllIIlIlIllIIIIllIll","cooldown"),Map.entry("lIIIIlIIIIlIIllIlIlIIlIlIlIIlIIlIllIIllllIlIllIllIIllIIIIllllllIlIlIlIIllIIlIIIlIlllI","threshold"));
    static final BlockPos HERE=new BlockPos(0,63,0),THERE=new BlockPos(0,63,10);
    public record Step(int id,Vec3 position,Kind kind,BlockPos block) {
        public BlockPos a(){event("block:"+id);return block;}
        public Vec3 b(){event("point:"+id);return position;}
        public Kind c(){event("kind:"+id);return kind;}
    }
    public static class Controller extends Host {
        public BlockPos goal;
        public boolean debug;
        public int jams,threshold=6;
        public long interval=450,cooldown=650;
        public double distance=1.5,improvement=1.25,shift=.75,allowance=3.0;
    }
    public static class Surface {
        public static final Surface INSTANCE=new Surface();
        public Vec3 g(BlockPos p){
            event("surface:"+p.asLong());
            return new Vec3(p.getX()+.5,p.getY()+1,p.getZ()+.5);
        }
    }
    public static class Chat {
        public static void g(String text){
            event("chat:"+text);
            if(text.contains("repath failed") && input.failChat)throw CHAT;
        }
    }
    enum Barrier { NONE, SOLVING, POSITION }
    static class Gate {
        final CountDownLatch reached=new CountDownLatch(1),resume=new CountDownLatch(1);
        static void await(CountDownLatch latch){
            try{check(latch.await(15,TimeUnit.SECONDS),"worker rendezvous");}
            catch(InterruptedException e){Thread.currentThread().interrupt();throw new AssertionError(e);}
        }
        void meet(Barrier place){
            if(input.barrier!=place || reached.getCount()==0)return;
            event("waiting:"+place);
            reached.countDown();
            await(resume);
        }
    }
    public static class Moving extends Body {
        @Override public double getX(){gate.meet(Barrier.POSITION);return super.getX();}
    }
    public static class Solver {
        public static final Solver INSTANCE=new Solver();
        public BlockPos a(Entity entity){
            event("locate:"+Thread.holdsLock(this));
            check(entity!=null && Thread.holdsLock(this),"support lock");
            return input.resolved;
        }
        public List<Step> a(Object destination,boolean debug){
            event("solve:"+((BlockPos)destination).asLong()+":"+debug+":"+Thread.holdsLock(this));
            check(Thread.holdsLock(this),"search lock");
            gate.meet(Barrier.SOLVING);
            if(input.error==1)throw new IllegalStateException("test fault");
            if(input.error==2)throw new ArithmeticException();
            if(input.error==3)throw new AssertionError("solver failure");
            return input.candidate;
        }
    }
    public static class Queue {
        public static final Queue INSTANCE=new Queue();
        public Future<?> a(Function0<Unit> job){
            event("submit");check(queued==null,"duplicate request");
            queued=new FutureTask<>(job::invoke);return queued;
        }
    }
    static final IllegalArgumentException CHAT=new IllegalArgumentException("chat");
    static FutureTask<Unit> queued;
    static Gate gate;
    static Input input;
    @Override Join bindings(boolean walk){
        return new Join(walk){
            @Override public String map(String name){
                if(name.equals(TIMER))return name;
                if(name.equals(NODE))return Type.getInternalName(Step.class);
                if(name.equals("me/octo/client/utils/player/pathfinder/IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI"))return Type.getInternalName(Solver.class);
                if(name.equals("me/octo/client/utils/IIIlIIIIlIlIIllIIIIIlIlllIIIIlllIllllIllllIllllIIllllIlIIIlIlIIIIIIlllIIIlllIllIIIlII"))return Type.getInternalName(Queue.class);
                if(name.equals("me/octo/client/utils/player/IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI"))return Type.getInternalName(Chat.class);
                if(name.equals("me/octo/client/utils/lIllIIlIlIlIlllllIlIIIIlIIlllllllIlllIllIIIlllIIlIIlIllllllllIlIlIlllIlIIIIllIlIIIllI"))return Type.getInternalName(Surface.class);
                return super.map(name);
            }
            @Override public String mapFieldName(String owner,String name,String desc){
                if(owner.equals(W)){
                    if(VOLATILE.containsKey(name))return VOLATILE.get(name);
                    if(NAMES.containsKey(name))return NAMES.get(name);
                }
                if(owner.equals("me/octo/client/utils/player/pathfinder/IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI")&&name.equals("IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI"))return "INSTANCE";
                if(owner.equals("me/octo/client/utils/IIIlIIIIlIlIIllIIIIIlIlllIIIIlllIllllIllllIllllIIllllIlIIIlIlIIIIIIlllIIIlllIllIIIlII")&&name.equals("IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl"))return "INSTANCE";
                if(owner.equals("me/octo/client/utils/lIllIIlIlIlIlllllIlIIIIlIIlllllllIlllIllIIIlllIIlIIlIllllllllIlIlIlllIlIIIIllIlIIIllI")&&name.equals("IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI"))return "INSTANCE";
                return super.mapFieldName(owner,name,desc);
            }
        };
    }
    Class<?> clock;
    @Override Class<?> joined(JarFile jar,String name,Set<String> fields,Class<?> parent,String... specs)throws Exception{
        var list=new LinkedHashSet<>(Arrays.asList(specs));
        if(name.equals(MATH))list.add("a(Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;)D");
        if(!name.equals(W))return super.joined(jar,name,fields,parent,list.toArray(String[]::new));
        clock=super.joined(jar,TIMER,Set.of("lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII","IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl","lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI","IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII",
            "IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI","IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll","a"),Object.class,"a(Ljava/lang/Number;)Z","f()V","i()[Ljava/lang/String;");
        var src=WalkArrivalProbe.read(jar,W);
        list.addAll(List.of("a(Lnet/minecraft/world/entity/Entity;Ljava/util/List;Lnet/minecraft/world/phys/Vec3;ZZ)Z","a(Lme/octo/client/IIIIIllIIlIIlllIIllllllIllIlIlIllllllllIIIIlIlIIIIlIlIlIlIllIlIIIIIIlllIIIIllIlllIlll;Lnet/minecraft/world/entity/Entity;Ljava/util/List;Lnet/minecraft/world/phys/Vec3;ZZILjava/lang/Object;)Z","a(Lnet/minecraft/world/entity/Entity;Ljava/util/List;Lnet/minecraft/world/phys/Vec3;)V","a(Lnet/minecraft/core/BlockPos;Lnet/minecraft/core/BlockPos;D)Z","a(Lme/octo/client/IIIIIllIIlIIlllIIllllllIllIlIlIllllllllIIIIlIlIIIIlIlIlIlIllIlIIIIIIlllIIIIllIlllIlll;Lnet/minecraft/core/BlockPos;Lnet/minecraft/core/BlockPos;DILjava/lang/Object;)Z","a(Ljava/util/List;ILnet/minecraft/world/phys/Vec3;)D","a(Ljava/util/List;ILjava/util/List;I)Z","a(ILme/octo/client/IIIIIllIIlIIlllIIllllllIllIlIlIllllllllIIIIlIlIIIIlIlIlIlIllIlIIIIIIlllIIIIllIlllIlll;Lnet/minecraft/core/BlockPos;Lnet/minecraft/core/BlockPos;DZ)Lkotlin/Unit;",
            "b(Ljava/util/List;Lnet/minecraft/world/phys/Vec3;)I","a(Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;)D","b(Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;)D"));
        for(var op:WalkArrivalProbe.require(src,"a","(Lnet/minecraft/world/entity/Entity;Ljava/util/List;Lnet/minecraft/world/phys/Vec3;ZZ)Z").instructions)
            if(op instanceof InvokeDynamicInsnNode dyn)
                for(Object arg:dyn.bsmArgs)if(arg instanceof Handle h && h.getOwner().equals(W))list.add(h.getName()+h.getDesc());
        Set<String> shared=new HashSet<>(VOLATILE.keySet());
        shared.addAll(List.of("lIIIIlllllIlIllIllllllllllllIIllIllIIlllllIlIIIlIlIIIIIIlIIllIIIIIlIIIllIIIIlIIlIIlII","lIlIllIlIlIIlIllIlllllIlIllIlIIllIlIIIIlllIIIIlIIIIIlllIIIlIIIIlIIIIllllllIIIIllIIllI"));
        ClassNode root=WalkArrivalProbe.base(src,shared);
        root.superName=Type.getInternalName(Controller.class);
        for(var op:root.methods.getFirst().instructions)if(op instanceof MethodInsnNode call)call.owner=root.superName;
        for(FieldNode field:root.fields)if(VOLATILE.containsKey(field.name)){
            var original=src.fields.stream().filter(f->f.name.equals(field.name)&&f.desc.equals(field.desc)).findFirst().orElseThrow();
            check((original.access&Opcodes.ACC_VOLATILE)!=0,"expected volatile "+field.name);
            field.access|=Opcodes.ACC_VOLATILE;
        }
        for(String spec:list){
            int k=spec.indexOf('(');
            root.methods.add(WalkArrivalProbe.require(src,spec.substring(0,k),spec.substring(k)));
        }
        ClassWriter writer=new ClassWriter(ClassWriter.COMPUTE_MAXS);
        root.accept(new ClassRemapper(writer,bindings(true)));
        byte[] bytes=writer.toByteArray();
        return defineClass(W.replace('/','.'),bytes,0,bytes.length);
    }
    enum Mode { NORMAL, DEFAULT, JAM, WORKER, PREFIX, COST, MOVED, LIMIT }
    static class Input extends Setup {
        Mode mode=Mode.NORMAL;
        Barrier barrier=Barrier.NONE;
        long time=651;
        int priorGeneration=12,jams=5,after,error,join;
        boolean fixed,forced,debug=true,noEntity,collision=true,busy,pending,computing,stopped,inactive,
            failChat;
        double captured=10,limit=1.5;
        BlockPos original=HERE,resolved=THERE,live=HERE;
        List<Step> current=line(10),candidate=line(6),replacement;
        Input(){cursor=0;}
    }
    static Step point(int index,double z,Kind type){
        return new Step(index,new Vec3(0,64,z),type,new BlockPos(0,63,(int)Math.floor(z)));
    }
    static List<Step> line(double distance){return List.of(point(0,0,Kind.WALK),point(1,distance,Kind.WALK));}
    static List<Step> single(double distance){return List.of(point(1,distance,Kind.WALK));}
    final Field now,anchor,repath,jam;
    final Method[] entries;
    final Map<String,Field> stateFields=new HashMap<>();
    WalkRepathProbe(Path archive)throws Exception{
        super(archive);
        now=clock.getField("IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI");anchor=clock.getField("lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII");
        repath=walker.getField("repath");jam=walker.getField("jam");
        for(String name:VOLATILE.values()){
            var field=walker.getField(name);
            check(java.lang.reflect.Modifier.isVolatile(field.getModifiers()),field);
            stateFields.put(name,field);
        }
        entries=new Method[]{
            walker.getDeclaredMethod("a",Entity.class,List.class,Vec3.class,boolean.class,boolean.class),
            walker.getDeclaredMethod("a",walker,Entity.class,List.class,Vec3.class,boolean.class,boolean.class,int.class,Object.class),
            walker.getDeclaredMethod("a",Entity.class,List.class,Vec3.class),
            walker.getDeclaredMethod("a",int.class,walker,BlockPos.class,BlockPos.class,double.class,boolean.class),
            walker.getDeclaredMethod("a",List.class,int.class,List.class,int.class),
            walker.getDeclaredMethod("a",List.class,int.class,Vec3.class),
            walker.getDeclaredMethod("a",BlockPos.class,BlockPos.class,double.class),
            walker.getDeclaredMethod("a",walker,BlockPos.class,BlockPos.class,double.class,int.class,Object.class)};
        for(var m:entries)m.setAccessible(true);
    }
    void write(Object h,String name,Object value)throws Exception{stateFields.get(name).set(h,value);}
    Object read(Object h,String name)throws Exception{return stateFields.get(name).get(h);}
    record Published(String route,BlockPos goal,int start,boolean busy,int generation){}
    Published observe(Controller h,Input x)throws Exception{
        Object replacement=read(h,"pending");
        return new Published(replacement==null?"none":replacement==x.candidate?"candidate":"old",
            (BlockPos)read(h,"target"),(int)read(h,"next"),(boolean)read(h,"busy"),(int)read(h,"generation"));
    }
    record Result(Object answer,boolean scheduled,Published interim,Published result,long timer,long cooldown,int jams,
                  int steps,int contacts,String failure,List<Object> events){
        String brief(){return answer+" queued="+scheduled+" state="+result+" jams="+jams+" "+failure;}
        boolean published(){return result.route.equals("candidate");}
    }
    Result run(Input x)throws Exception{
        test=input=x;WalkSegmentProbe.plan=x;reset(x);terrain(x);
        WalkSegmentProbe.guards=WalkSegmentProbe.calls=0;
        rise.setDouble(null,0);set.invoke(simulator,x.blocked);
        held=x.held;writes=jumps=timerReads=0;gate=new Gate();queued=null;
        var h=(Controller)walker.getConstructor().newInstance();
        h.world=new World();h.world.level=client.level;
        if(!x.noPlayer){
            h.world.player=new Moving();h.world.player.horizontalCollision=x.collision;
        }
        client.player=h.world.player;h.goal=x.original;h.jams=x.jams;h.debug=x.debug;h.ice=x.ice;
        h.tickLimit=x.observedTicks;h.margin=x.margin;
        write(h,"generation",12);write(h,"route",x.current);write(h,"cursor",x.cursor);
        write(h,"active",!x.inactive);write(h,"stopped",x.stopped);write(h,"computing",x.computing);
        write(h,"busy",x.busy||x.mode==Mode.WORKER);write(h,"next",-1);
        if(x.pending)write(h,"pending",x.current);
        now.setLong(null,x.time);
        for(Field slot:List.of(repath,jam)){
            Object t=clock.getConstructor().newInstance();slot.set(h,t);anchor.setLong(t,0);
        }
        Entity entity=x.noEntity?null:new Entity();
        if(x.mode==Mode.WORKER)h.goal=x.live;
        Object[] args=switch(x.mode){
            case NORMAL->new Object[]{entity,x.current,x.position,x.fixed,x.forced};
            case DEFAULT->new Object[]{h,entity,x.current,x.position,x.fixed,x.forced,x.mask,null};
            case JAM->new Object[]{entity,x.current,x.position};
            case WORKER->new Object[]{x.priorGeneration,h,x.original,x.resolved,x.captured,x.forced};
            case PREFIX->new Object[]{x.current,x.cursor,x.candidate,x.join};
            case COST->new Object[]{x.current,x.cursor,x.position};
            case MOVED->new Object[]{x.original,x.resolved,x.limit};
            case LIMIT->new Object[]{h,x.original,x.resolved,x.limit,x.mask,null};
        };
        Object answer=null;String fault="ok";Published interim=null;
        try{
            answer=entries[x.mode.ordinal()].invoke(h,args);
            if(answer==Unit.INSTANCE)answer="unit";
            if(queued!=null){
                interim=observe(h,x);
                check(interim.busy && interim.route.equals("none"),interim);
                h.goal=x.live;
                if(x.after==1)write(h,"generation",13);
                if(x.after==2)write(h,"stopped",true);
                if(x.after==3)write(h,"active",false);
                if(x.after==4)write(h,"route",null);
                if(x.replacement!=null)write(h,"route",x.replacement);
                if(x.barrier==Barrier.NONE)queued.run();
                else{
                    Thread worker=Thread.ofPlatform().daemon().name("walk-repath-test").start(queued);
                    try{
                        Gate.await(gate.reached);
                        check(read(h,"pending")==null && (boolean)read(h,"busy"),"published early");
                        write(h,"generation",13);
                    }finally{
                        gate.resume.countDown();
                        worker.join(15000);
                        check(!worker.isAlive(),"worker did not finish");
                    }
                }
                check(queued.get()==Unit.INSTANCE,"return unit");
            }
        }catch(InvocationTargetException|ExecutionException e){
            Throwable cause=e.getCause();
            if(cause==FAILURE)fault="injected";
            else if(cause==CHAT)fault="chat";
            else if(cause instanceof IndexOutOfBoundsException && (x.mode==Mode.PREFIX || x.mode==Mode.COST))fault="bounds";
            else throw e;
        }
        Published result=observe(h,x);
        if(result.route.equals("candidate")){
            check(result.goal!=null&&result.start>=0&&result.start<x.candidate.size()&&!result.busy,result);
        }
        if(x.error==0 && x.fail==0){
            check(log.stream().noneMatch(e->e instanceof String line && line.contains("Dynamic repath failed")),log);
            if(x.mode!=Mode.PREFIX && x.mode!=Mode.COST)check(fault.equals("ok"),fault);
        }
        check(!Thread.holdsLock(Solver.INSTANCE),"solver monitor not released");
        return new Result(answer,queued!=null,interim,result,anchor.getLong(repath.get(h)),anchor.getLong(jam.get(h)),
            h.jams,WalkSegmentProbe.calls,contacts,fault,log);
    }
    public record Trace(int cases,int scheduled,int accepted,int forced,int rejected,int strict,int prefix,int elapsed,
                        int collisions,int simulated,int races,int late,int errors,int injected,int differences,String sha256){}
    static class Checks {
        final WalkRepathProbe ref,other;
        final MessageDigest hash;
        int cases,scheduled,accepted,forced,rejected,strict,prefix,elapsed,collisions,simulated,races,late,errors,injected,differences;
        final Map<String,Integer> changes=new TreeMap<>();
        Checks(Path a,Path b)throws Exception{
            ref=new WalkRepathProbe(a);other=b==null?null:new WalkRepathProbe(b);
            hash=MessageDigest.getInstance("SHA-256");
        }
        void add(String s){hash.update(s.getBytes(StandardCharsets.UTF_8));}
        void number(double n){add(Math.round(n*1e8)+";");}
        Result compare(String name,Input x)throws Exception{
            var a=ref.run(x);var b=other==null?a:other.run(x);
            cases++;
            if(!a.equals(b)){
                differences++;
                if(changes.merge(name,1,Integer::sum)==1)
                    System.out.println("first "+name+" ref="+a.brief()+" new="+b.brief());
            }
            if(a.scheduled)scheduled++;
            if(a.published()){accepted++;if(x.mode==Mode.JAM||x.forced)forced++;}
            else if(a.scheduled||x.mode==Mode.WORKER)rejected++;
            if(x.barrier!=Barrier.NONE){races++;if(a.published())late++;}
            if(x.mode==Mode.PREFIX && Boolean.TRUE.equals(a.answer))prefix++;
            if(x.mode==Mode.JAM && a.jams>0)collisions++;
            if(a.timer!=0)elapsed++;
            if(name.equals("improvement") && a.published())strict++;
            if(x.fail!=0)injected++;
            if(a.events.stream().anyMatch(e->e instanceof String m&&m.contains("Dynamic repath failed")))errors++;
            simulated+=a.steps;
            add(name+"|"+x.mode+"|"+a.answer+"|"+a.scheduled+"|"+a.interim+"|"+a.result+"|"+a.timer+"|"+
                a.cooldown+"|"+a.jams+"|"+a.steps+"|"+a.contacts+"|"+a.failure+"|");
            for(var event:a.events){
                if(event instanceof AABB box){
                    add("B");number(box.minX);number(box.minY);number(box.minZ);
                    number(box.maxX);number(box.maxY);number(box.maxZ);
                }else add(event+"|");
            }
            add("\n");
            return a;
        }
        static Input scene(Mode mode){var x=new Input();x.mode=mode;return x;}
        static Input cost(double cost,boolean force){
            var x=scene(Mode.WORKER);x.forced=force;x.current=single(10);x.candidate=single(cost);
            x.original=THERE;x.live=THERE;return x;
        }
        void prices()throws Exception{
            for(double d:new double[]{0,5,Math.nextDown(8.75),8.75,Math.nextUp(8.75),10,13,Math.nextUp(13.0),16,
                Math.nextUp(16.0),Double.POSITIVE_INFINITY,Double.NaN}){
                var x=cost(d,false);
                check(compare("improvement",x).published()==(d+1.25<10),d);
                x.original=HERE;
                check(compare("moved-at-start",x).published()==(d<=13),d);
                x.original=THERE;x.live=HERE;
                check(compare("moved-while-running",x).published()==(d<=13),d);
                x.captured=6;
                check(compare("lower-live",x).published()==(d<=9||d+1.25<10),d);
                x=cost(d,true);
                check(compare("backup",x).published()==(d<=16 && (int)Math.floor(d)!=10),d);
            }
            for(int i=0;i<6;i++)for(int side=0;side<3;side++){
                var x=scene(Mode.PREFIX);
                var p=new ArrayList<Step>();var q=new ArrayList<Step>();
                for(int j=0;j<6;j++){
                    p.add(point(j,j,Kind.WALK));
                    q.add(point(j,j+(i!=j?0:side==1?1:side==2?.5:0),i==j&&side==0?Kind.JUMP:Kind.WALK));
                }
                x.current=p;x.candidate=q;
                check(compare("prefix",x).answer.equals(i>=4||side==2),i);
                x.guard=1;check(compare("prefix-alt",x).answer.equals(true),i);
            }
            for(int cursor=-1;cursor<=4;cursor++)for(int guard=0;guard<2;guard++)for(int warp=-1;warp<4;warp++){
                var x=scene(Mode.COST);x.cursor=cursor;x.guard=guard;x.current=new ArrayList<>();
                for(int j=0;j<4;j++)x.current.add(point(j,j,j==warp?Kind.SECOND:Kind.WALK));
                var a=compare("cost",x);
                if(guard==0)check(a.answer.equals(3.0+(warp>Math.clamp(cursor,0,3)?6.0:0)),a);
                x.mode=Mode.PREFIX;x.join=cursor;
                compare("partial",x);
            }
            for(Mode mode:List.of(Mode.MOVED,Mode.LIMIT))for(int shift:new int[]{0,1,2,3})
                for(int mask:new int[]{0,1,4,16,31})for(int guard=0;guard<=2;guard++){
                    var x=scene(mode);x.mask=mask;x.guard=guard;x.limit=1;
                    x.resolved=HERE.offset(shift,50,0);
                    var a=compare("shift",x);
                    if(guard==0)check(a.answer.equals(shift>(mode==Mode.LIMIT&&(mask&4)!=0?.75:1)),a);
                }
        }
        void scheduling()throws Exception{
            for(long ms:new long[]{0,449,450,451,649,650,651,Long.MAX_VALUE}){
                var x=scene(Mode.NORMAL);x.time=ms;var a=compare("clock",x);
                check(a.scheduled==(ms>450) && (a.timer==ms||ms<=450&&a.timer==0),a);
                x=scene(Mode.JAM);x.time=ms;
                var b=compare("jam-timer",x);
                check(b.scheduled==(ms>650) && b.jams==(ms>650?0:6),b);
                x=scene(Mode.DEFAULT);x.time=ms;x.fixed=true;x.forced=true;x.noEntity=true;x.mask=16;
                check(!compare("bridge-off",x).scheduled,x.mask);
                x.mask=4;check(compare("bridge-on",x).scheduled,x.mask);
            }
            for(int bits=0;bits<512;bits++){
                var x=scene(Mode.NORMAL);
                x.busy=(bits&1)!=0;x.pending=(bits&2)!=0;x.computing=(bits&4)!=0;x.stopped=(bits&8)!=0;
                x.inactive=(bits&16)!=0;x.noEntity=(bits&32)!=0;x.fixed=(bits&64)!=0;
                x.forced=(bits&128)!=0;x.guard=bits>>8;
                var a=compare("eligibility",x);
                if(x.guard==0)check(a.scheduled==((bits&31)==0&&(x.forced||(!x.noEntity&&!x.fixed))),bits);
                else check(!a.scheduled && a.answer.equals(x.busy),a);
            }
            for(int jams:new int[]{0,4,5,6,7,Integer.MAX_VALUE})
                for(int flags=0;flags<32;flags++)for(Zone z:Zone.values()){
                    var x=scene(Mode.JAM);x.zone=z;x.jams=jams;x.collision=(flags&1)!=0;
                    x.held=(flags&2)!=0?0:1;x.busy=(flags&4)!=0;x.ice=(flags&8)!=0;x.noPlayer=(flags&16)!=0;
                    x.observedTicks=4;x.velocity=new Vec3(0,0,.31);
                    var a=compare("jam",x);
                    if(x.noPlayer)check(a.jams==jams && !a.scheduled,a);
                    else if(x.ice)check(a.jams==0 && !a.scheduled,a);
                    else if(x.collision)check(a.scheduled==(!x.busy && jams+1>=6),a);
                    else if(x.held==0)check(a.jams==0 && !a.scheduled,a);
                }
        }
        void publication()throws Exception{
            for(int round=0;round<8;round++)for(Barrier b:List.of(Barrier.SOLVING,Barrier.POSITION)){
                var x=new Input();x.barrier=b;x.candidate=line(5);
                var a=compare("generation",x);
                check(a.scheduled && !a.result.busy && a.result.generation==13,a);
                check(a.published()==(b==Barrier.POSITION),a);
                if(round==0)System.out.println("generation "+b+" "+a.brief());
            }
            for(int i=0;i<=4;i++)for(int kind=0;kind<5;kind++)for(int flags=0;flags<8;flags++){
                var x=new Input();x.after=i;
                x.candidate=switch(kind){case 0->null;case 1->List.of();case 2->line(6);case 3->line(16);default->single(6);};
                x.noPlayer=(flags&1)!=0;x.forced=(flags&2)!=0;x.debug=(flags&4)!=0;
                var a=compare("pending",x);
                check(!a.result.busy,a);
                if(i>0||kind<2||x.noPlayer)check(!a.published(),a);
            }
            for(int i=1;i<=3;i++)for(int flags=0;flags<4;flags++){
                var x=new Input();x.error=i;x.debug=(flags&1)==0;x.failChat=(flags&2)!=0;
                var a=compare("diagnostic",x);
                check(a.scheduled&&!a.result.busy&&!a.published(),a);
                check(a.failure.equals(x.failChat && x.debug?"chat":"ok"),a);
                String reason=i==1?"test fault":i==2?"ArithmeticException":"solver failure";
                check(a.events.contains("chat:§c[GhostPath] Dynamic repath failed: "+reason)==x.debug,a);
            }
        }
        void generated()throws Exception{
            Random rnd=new Random(441628L);
            for(int i=0;i<750;i++){
                var x=scene(Mode.values()[rnd.nextInt(4)]);x.jams=rnd.nextInt(12);x.time=rnd.nextInt(1800);
                x.collision=rnd.nextBoolean();x.forced=rnd.nextBoolean();x.fixed=rnd.nextBoolean();
                x.noEntity=i%7==0;x.wasGrounded=rnd.nextBoolean();x.position=new Vec3(.1,64,rnd.nextDouble()*5);
                x.zone=Zone.values()[rnd.nextInt(Zone.values().length)];
                x.mask=rnd.nextInt(32);x.observedTicks=1+rnd.nextInt(16);x.held=rnd.nextInt(16);
                x.current=line(2+rnd.nextDouble()*12);x.cursor=rnd.nextInt(4)-1;
                if(i%4==1)x.replacement=line(rnd.nextDouble()*15);
                x.original=i%7==1?null:HERE;x.live=i%6==1?null:THERE;
                x.candidate=new ArrayList<>();
                for(int j=0,n=1+rnd.nextInt(8);j<n;j++)x.candidate.add(point(j,j*1.5,Kind.values()[rnd.nextInt(3)]));
                x.captured=3+rnd.nextDouble()*10;x.debug=i%3==0;
                compare("matrix",x);
            }
        }
        void faults()throws Exception{
            for(Mode mode:Mode.values()){
                var x=scene(mode);x.candidate=line(4);x.position=new Vec3(0,64,2);
                var base=compare("base",x);
                int n=base.events.size();
                for(int i=1;i<=n;i++){
                    if(i>32&&i<n-10&&i%31!=0)continue;
                    x.fail=i;
                    var a=compare("injected",x);
                    check(a.events.size()>=i,a);
                    check(a.failure.equals("injected")||a.events.stream().anyMatch(e->e.toString().contains("Dynamic repath failed")),a);
                }
            }
        }
        Trace all()throws Exception{
            prices();scheduling();publication();generated();faults();
            var t=new Trace(cases,scheduled,accepted,forced,rejected,strict,prefix,elapsed,collisions,simulated,
                    races,late,errors,injected,differences,HexFormat.of().formatHex(hash.digest()));
            System.out.println("changed "+changes);
            System.out.println(t);
            check(differences==0,t);
            return t;
        }
    }
    public static Trace repath(Path a,Path b)throws Exception{return new Checks(a,b).all();}
    public static void main(String... args)throws Exception{
        repath(Path.of(args[0]),Path.of(args[1]));
        System.out.println("PASS WALK repath scheduling, prediction, worker costs and ordered publication");
    }
}
