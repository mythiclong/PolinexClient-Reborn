import java.lang.reflect.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.Path;
import java.security.MessageDigest;
import java.util.*;
import java.util.jar.JarFile;
import kotlin.Unit;
import net.minecraft.core.BlockPos;
import net.minecraft.world.phys.Vec3;
import org.objectweb.asm.*;
import org.objectweb.asm.commons.ClassRemapper;
import org.objectweb.asm.commons.Remapper;
import org.objectweb.asm.tree.*;

/**
 * Start from a stopped executor, select a real Ghost plan and follow the actual overload.
 * The player, entity landing, sight, settings, feedback and fallback solver are controlled.
 * All selected game methods run together under one isolated loader for each archive.
 */
public final class GhostPrefetchProbe extends ClassLoader {
    static final String C="me/octo/client/",U=C+"utils/",P=U+"player/";
    static final String ROOT=RepathProbe.ROOT,MATH=RepathProbe.MATH,GHOST=C+"llllIIIIlllIlllllIllIIlIIIIIIllllIllIllIlIlIlIIIIlIlIllIllIIIIIllllIlIllllIIlIIllIlIl",PLAN=GHOST+"$IIIIIIIIlIIIIIlIlllIllllIllllIlIlllIIllIIlllIIIlIIIlllIlIlIlIIlllIIlllIIIIIlIIIlIIllI",STATE=GHOST+"$IIllIIIlIllllIlIlIIIlIIIlIIIlIIllIIllIIlIllIIIIlIlIIllIIllIIllllIlIIllIIIIIIllIllIlll";
    static final String V=RepathProbe.V,B=RepathProbe.B,O=RepathProbe.O,L=RepathProbe.L,SELF=RepathProbe.SELF;
    static final String T="Lnet/minecraft/world/entity/LivingEntity;", F="L"+PLAN+";";
    static final String PREFETCH="("+T+F+")Z", CHOOSE="("+T+"Z"+F+")Z";
    static final String NORMAL="("+O+V+"ZZ)Z", PREF="("+O+L+V+"ZZ)Z";
    static final String NORMAL_DEFAULT="("+SELF+O+V+"ZZI"+O+")Z", PREF_DEFAULT="("+SELF+O+L+V+"ZZI"+O+")Z";
    static final String REQUEST="("+B+"Z)V", START="(I"+SELF+"Z"+V+B+")Lkotlin/Unit;";
    static final String[] GHOST_METHODS={
        "a"+PREFETCH,"a"+CHOOSE,"c(I)V","bp()V","c("+T+")V","b("+T+")Z","d("+T+")Z","e(I)V",
        "a(Lkotlin/NoWhenBranchMatchedException;)Lkotlin/NoWhenBranchMatchedException;"
    };
    static final Map<String,String> GHOST_FIELDS=Map.ofEntries(
            Map.entry("lIIlIllIlIlIIlllIlIlIlIIIIIIIIIllIIIIllIIIIIIlIIIIIIIlIlIIllllIIIlllIIlIlllIllIllIllI","manual"),Map.entry("IllllIIIIIllllIllIllIIIllllIlIIlIIIllIllIlIIlIllIIllllIIIlIIllllIllllIIlIlllIllIIlllI","executor"),Map.entry("lIIIIIlIlIIIIIIlIIlIIIlIlIIIllIlIIlIlIlllIllIllIIIlIlIllIlIlIlIIIIIIIIIllIIIlIIIIllII","lastEye"),
            Map.entry("llIIIlIIllIIlllIlllllIlIllIIlIIllllIIlIlIllIIIllIIIIlIlIIlIIIllIlIlllllIIlIIIIlIIIllI","updated"),Map.entry("IllIllIIllIIIIlIIlIlIIlIllIIIlIIlllIlIllIIlIlIIlllllIIIlIlIlIllIIIIIIlIlIIIIlllIllllI","state"),Map.entry("llIlllIlIIllIlIllIIIIIIlllllIlIlIllIlIllIIIlIIIIIlIllIlIllIIIlllIllIlIIIllIllIIlIlllI","selected"),
            Map.entry("IIIllIIlIIlllllIlIlIIIIllIIIIlIlIlllIlIlIlIlIIlIIIlIIllIllIIIIIllllllIlIlIIIIIIIlllll","reach"),Map.entry("llIlllIlIlllllllIlllIIlllIlIIIllllIIlIlIIIIIIIIlIIIIIIIIlIIllIIIIIIIIlIllllIlllIlllIl","nearby"),Map.entry("llllllllllIIIIIlllllIIIlIlIlIlIlIIIlIlIlllIlIllIlIIIlIIIIllIIlIlIIlIIllIllllIIIIllIII","timestamp"),
            Map.entry("IlllIllllllIIIlIlIlllIlIIlIIIIlIlIIIllllIlllIlIlllIlllIllIIIIlIIllIIIIlIllIIlllllllII","hit"),Map.entry("IlIIlIlIllIlIlIIlIIIlllIlIIIlIlIllllIllIIlIIIlIIlllIIIIlllIIlllIllIIlIIlIlIIllIlIllII","count"),Map.entry("IIIlIIIlIllIIIllIllIIlIlIlIIllIIllIIIlIIIlIIlllIIIlllIIIIIIIlIlIlIlIIlIlIIlllIIIllIll","lastId"),
            Map.entry("IlIllllIlIIIIlIIIIIIllIlIllIlIlIIllIlIIlllIIllllllIIIIlIlIlIIlIIlIlIlIlIlIIIIIlllIIlI","waiting"),Map.entry("lIlIllIIlIlIIIIlIIIllIIIIIIlIIlIIlIlIIllIIllllllIlIIIIIlllllIlIlIIIllIlIlIIlllllIllII","pending"),Map.entry("lIIIlIlIlIllllIllIIIIIlIlIllIIIIlIlIllllIIllllIIIlIllllIllIlIlIlllIllIlIIlIIIlIIIIlIl","first"),
            Map.entry("IIIIlllIIlIIIIIlIIlIlIllIlIIIIlIllIllIlIlIIIlIIIIIIllIIIIllIllllllllIlllllIIllllIlIll","second"),Map.entry("lIlllIllllllIlIIlIllIlIllIlIIlIIlIlllIlIIllIlIIIIIlIlIIIIllllIIIIllIllIllIllIlIIIIIII","attempts"),Map.entry("IIlIIIIlllIlIIIlllllllIIIIllIllIIlIIllIlIlllIlIlllIIlllIlIllIllIIIIIIIlllIlIlllllIIII","excluded"),
            Map.entry("lIllIIllIIllIIIlIlIlIIlllllllIllIIllIlIlIIlIlIIlIIlllIIlIlIIlIllIlIllIllIIllIlllIIlII","duration"));
    static final Map<String,String> EXTRA=Map.ofEntries(
            Map.entry("lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII","enabled"),Map.entry("IlIIlllIllIIlIlllIlIIlIIlIIIlllIIIllIlIllllllIlllIIIIIIlIlIIIIllIIlllIIlIlIIIIlllllII","entityId"),Map.entry("lIlIIllIIIIIIIIlIllIllIllIIIlIlllIlIlIllIlIIlllIllIIIllllllIlIlIIlIIIllIIIlIIlIIIIlll","aim"),
            Map.entry("llIllIllIllllllIllIlIIIlIllIIlIlIllIllIllIIIllIIlIlIIIllllllllIllIlllllIlIIlIlIlllllI","area"),Map.entry("lIIIIIIlllIlllllIlllIllIIIlIlllIllIlIllIIIlllIlIllIlIllllllIIlIIlIlllIIIlIIIlIIlIlIIl","fixed"));
    static final Map<String,Class<?>> TYPES=Map.ofEntries(
            Map.entry("net/minecraft/client/Minecraft",Client.class),
            Map.entry("net/minecraft/client/player/LocalPlayer",Player.class),
            Map.entry("net/minecraft/world/entity/Entity",Entity.class),
            Map.entry("net/minecraft/world/entity/LivingEntity",Living.class),
            Map.entry("java/lang/System",Clock.class),Map.entry(P+"IllIIlIIIIlIIIlIlIlllllIIIIlllllIlIllIllIIllIIlllIllllIIIlIIIllIIlIIIIllIlIlIIIlllIll",Origin.class),
            Map.entry(P+"IIlllIlIIIlllllllIIlllllIIIlIIllIIlllIlllllIIlIllllIIlllIIllllIIlIlIllllIllIlllllIlll",Position.class),Map.entry(P+"IlIllIIllIIIlllIlIIlIlIIIIIIlIIlIIlllIIIlIllIllllIlIIlIIlllIIIllIllIllIIlIIIlllllIllI",Region.class),
            Map.entry(P+"IlIllIIllIIIlllIlIIlIlIIIIIIlIIlIIlllIIIlIllIllllIlIIlIIlllIIIllIllIllIIlIIIlllllIllI$llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll",Area.class),Map.entry(P+"IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI",Message.class),
            Map.entry(RepathProbe.SOLVER,Solver.class),Map.entry(GHOST+"$llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll",Flag.class),
            Map.entry(STATE,State.class),Map.entry(C+"lIIlllIllIIlIlIllIIIIIIllIlllIllIIIllIlllIllllIllIIIIllIIlllllIIIIIIIIIIllIIllIIIIIII",Options.class),Map.entry(C+"IllIIlllIlIIllIIIlIIIIIIlIIIIIIlIlIlIIlIIlIllIllllIIlIllllllIIlIllIlIlIIIIIllIllIIlIl",Debug.class));
    static final Remapper MAP=new Remapper(Opcodes.ASM9){
        @Override public String map(String name){
            Class<?> cls=TYPES.get(name);
            return cls==null?RepathProbe.LABELS.map(name):cls.getName().replace('.','/');
        }
        @Override public String mapFieldName(String owner,String name,String type){
            if(owner.equals(GHOST))return GHOST_FIELDS.getOrDefault(name,name);
            if(owner.equals(ROOT)&&EXTRA.containsKey(name))return EXTRA.get(name);
            if(owner.equals(C+"lIIlllIllIIlIlIllIIIIIIllIlllIllIIIllIlllIllllIllIIIIllIIlllllIIIIIIIIIIllIIllIIIIIII")&&name.equals("IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl")||owner.equals(P+"IlIllIIllIIIlllIlIIlIlIIIIIIlIIlIIlllIIIlIllIllllIlIIlIIlllIIIllIllIllIIlIIIlllllIllI")&&name.equals("IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI"))return "INSTANCE";
            if(owner.equals(STATE)){
                if(name.equals("IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl"))return "IDLE";
                if(name.equals("lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII"))return "MOVING";
                if(name.equals("IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl"))return "CLOSE";
            }
            return RepathProbe.LABELS.mapFieldName(owner,name,type);
        }
    };
    public enum State { IDLE,MOVING,CLOSE }
    enum Entry { SELECT, APPLY, PREFETCH_DEFAULT, REQUEST_DEFAULT, PREFETCH_DIRECT, REQUEST_DIRECT }
    static final class Scene {
        Entry mode;
        boolean noPlayer,missing,disabled,alt,empty,debug=true,noRegion,manual,seen=true,noPlan;
        boolean noPath,nullPosition,nullEye,flag,other,active,secondMissing;
        int faultAt,mask=12,targetKind,pathSize=3;
        double distance=12;
        Vec3 start=Vec3.ZERO;
        Scene(Entry e){mode=e;}
    }
    static Scene scene;
    static Client client;
    static Living target;
    static int starts,resolutions;
    static List<RepathProbe.Node> path;
    static void event(String s){RepathProbe.log(s);}
    static void check(boolean ok,Object why){if(!ok)throw new AssertionError(why);}
    public static final class Clock {
        public static long currentTimeMillis(){event("time");return 987654321L;}
    }
    public static final class Flag {
        public static String d(){event("macro-guard");return scene.disabled?null:"enabled";}
    }
    public static final class Options {
        public static final Options INSTANCE=new Options();
        public Debug k(){event("pref");return new Debug();}
    }
    public static final class Debug {
        public boolean al(){event("debug");return scene.debug;}
    }
    public static class Entity {
        public int getId(){event("id");return 23;}
    }
    public static final class Living extends Entity {
        public Vec3 getEyePosition(){event("eye");return scene.nullEye?null:new Vec3(scene.distance,1.625,0);}
    }
    public static final class Player extends Entity {
        public boolean horizontalCollision;
        public boolean hasLineOfSight(Entity e){event("seen="+(e==target));return scene.seen;}
        public Vec3 getDeltaMovement(){event("movement");return Vec3.ZERO;}
        public boolean onGround(){event("ground");return true;}
    }
    public static final class Client {public Player player;}
    public static final class Origin {
        public static Vec3 u(){event("origin-eye");return new Vec3(0,1.625,0);}
        public static Vec3 w(){event("origin-feet");return Vec3.ZERO;}
    }
    public static final class Region {
        public static final Region INSTANCE=new Region();
        public Area n(){event("region");return scene.noRegion?null:new Area();}
    }
    public static final class Area {
        public int b(){event("area");return 78;}
    }
    public static final class Position {
        public static Vec3 a(Entity e){event("start="+(e instanceof Player));return scene.nullPosition?null:scene.start;}
    }
    public static final class Message {
        public static void c(String s){event("error="+s);}
        public static void g(String s){event("report="+s);}
    }
    public static final class Solver {
        public static final Solver INSTANCE=new Solver();
        public BlockPos a(Entity subject){
            event("landing="+(subject==target)+"/lock="+Thread.holdsLock(this));
            return (++resolutions>1?scene.secondMissing:scene.missing)?null:new BlockPos(12,64,-27);
        }
        public List<RepathProbe.Node> a(Object point,boolean debug){event("replan-worker");return RepathProbe.candidate;}
    }
    public static class Feedback {
        public Client ap(){event("client");return client;}
        public void d(Living entity,boolean flag){event("notify="+(entity==target)+"/"+flag);}
    }
    public static Unit capture(int generation,Object executor,boolean debug,Vec3 from,BlockPos destination){
        event("worker="+generation+"/"+(executor!=null)+"/"+debug+"/"+RepathProbe.pt(from)+"/"+RepathProbe.bp(destination));
        starts++;
        return Unit.INSTANCE;
    }

    final Class<?> root,ghost,plan;
    final Map<String,Field> execFields=new TreeMap<>(),macroFields=new TreeMap<>();
    final Method select,apply,prefDefault,requestDefault,prefDirect,requestDirect,stop;
    private Class<?> define(ClassNode c){
        ClassWriter writer=new ClassWriter(ClassWriter.COMPUTE_MAXS);
        c.accept(new ClassRemapper(writer,MAP));
        byte[] data=writer.toByteArray();
        return defineClass(c.name.replace('/','.'),data,0,data.length);
    }
    static MethodNode part(ClassNode src,String text){
        int i=text.indexOf('(');
        return WalkArrivalProbe.require(src,text.substring(0,i),text.substring(i));
    }
    static ClassNode base(ClassNode src,Set<String> keys,Class<?> parent){
        var c=WalkArrivalProbe.base(src,keys);
        c.superName=parent.getName().replace('.','/');
        for(var ins:c.methods.getFirst().instructions)if(ins instanceof MethodInsnNode m)m.owner=c.superName;
        return c;
    }
    static Method get(Class<?> c,String name,String desc){
        String target=MAP.mapMethodDesc(desc);
        for(Method m:c.getDeclaredMethods()){
            if(m.getName().equals(name)&&org.objectweb.asm.Type.getMethodDescriptor(m).equals(target)){
                m.setAccessible(true);return m;
            }
        }
        throw new AssertionError(name+target);
    }
    GhostPrefetchProbe(Path source)throws Exception{
        super(GhostPrefetchProbe.class.getClassLoader());
        try(JarFile jar=new JarFile(source.toFile())){
            var math=WalkArrivalProbe.read(jar,MATH);
            var dist=WalkArrivalProbe.base(math,Set.of("IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl"));
            for(String name:List.of("a","c"))dist.methods.add(part(math,name+"("+V+V+")D"));
            dist.methods.add(part(math,"b("+V+"Z)D"));
            Class<?> geometry=define(dist);
            geometry.getField("INSTANCE").set(null,geometry.getConstructor().newInstance());

            var exec=WalkArrivalProbe.read(jar,ROOT);
            var names=new HashSet<>(RepathProbe.FIELDS.keySet());
            names.addAll(EXTRA.keySet());
            var subject=base(exec,names,RepathProbe.Edges.class);
            for(String text:RepathProbe.PARTS)subject.methods.add(part(exec,text));
            for(String body:List.of("b(Z)V","a"+PREF_DEFAULT,"a"+PREF,"a"+NORMAL_DEFAULT,"a"+NORMAL,"a"+REQUEST))
                subject.methods.add(part(exec,body));
            // Observe the fallback worker's arguments before it would compute a new route.
            var worker=part(exec,"a"+START);
            MethodVisitor start=subject.visitMethod(worker.access,worker.name,START,null,null);
            start.visitCode();
            for(int slot=0;slot<5;slot++)start.visitVarInsn(slot==0||slot==2?Opcodes.ILOAD:Opcodes.ALOAD,slot);
            start.visitMethodInsn(Opcodes.INVOKESTATIC,"GhostPrefetchProbe","capture",START.replace(SELF,O),false);
            start.visitInsn(Opcodes.ARETURN);start.visitMaxs(5,5);start.visitEnd();
            var nested=new ArrayList<ClassNode>();
            for(String spec:List.of("a"+REQUEST,"a"+RepathProbe.LAUNCH)){
                for(var op:part(exec,spec).instructions){
                    if(op instanceof InvokeDynamicInsnNode dyn){
                        for(Object x:dyn.bsmArgs)if(x instanceof Handle h&&ROOT.equals(h.getOwner())){
                            MethodNode body=WalkArrivalProbe.require(exec,h.getName(),h.getDesc());
                            if(body!=worker&&!subject.methods.contains(body))subject.methods.add(body);
                        }
                    }
                    if(op instanceof TypeInsnNode alloc&&op.getOpcode()==Opcodes.NEW&&alloc.desc.startsWith(ROOT+"$"))
                        nested.add(WalkArrivalProbe.read(jar,alloc.desc));
                }
            }
            if(!nested.isEmpty())subject.nestMembers=nested.stream().map(n->n.name).toList();
            root=define(subject);
            for(ClassNode member:nested)define(member);
            for(String name:RepathProbe.FIELDS.values())execFields.put(name,root.getField(name));
            for(String name:EXTRA.values())execFields.put(name,root.getField(name));
            prefDefault=get(root,"a",PREF_DEFAULT);requestDefault=get(root,"a",NORMAL_DEFAULT);
            prefDirect=get(root,"a",PREF);requestDirect=get(root,"a",NORMAL);stop=get(root,"v","()V");

            var info=WalkArrivalProbe.read(jar,PLAN);
            var data=WalkArrivalProbe.base(info,Set.of("IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl","lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII","IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl","lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI"));
            data.methods.add(part(info,"<init>(IIZ"+L+")V"));
            data.methods.add(part(info,"c()Z"));data.methods.add(part(info,"d()"+L));
            plan=define(data);
            var original=WalkArrivalProbe.read(jar,GHOST);
            var macro=base(original,GHOST_FIELDS.keySet(),Feedback.class);
            for(String name:GHOST_METHODS)macro.methods.add(part(original,name));
            ghost=define(macro);
            for(String name:GHOST_FIELDS.values())macroFields.put(name,ghost.getField(name));
            select=get(ghost,"a",CHOOSE);apply=get(ghost,"a",PREFETCH);
        }
    }
    Object executor,macro;
    void exec(String name,Object value)throws Exception{execFields.get(name).set(executor,value);}
    void macro(String name,Object value)throws Exception{macroFields.get(name).set(macro,value);}
    static RepathProbe.Timer timer(String id){return new RepathProbe.Timer(id);}
    Object init(Scene s)throws Exception{
        scene=s;client=new Client();target=new Living();
        if(!s.noPlayer)client.player=new Player();
        starts=0;resolutions=0;
        RepathProbe.scene=new RepathProbe.Scene(RepathProbe.Entry.LAUNCH);
        RepathProbe.scene.alternate=s.alt;
        RepathProbe.steps.clear();RepathProbe.phase="setup";RepathProbe.queued=null;RepathProbe.fired=false;
        RepathProbe.fault=s.other?new IllegalArgumentException("test"):new kotlin.NoWhenBranchMatchedException();
        RepathProbe.candidate=null;
        var nodes=new ArrayList<RepathProbe.Node>();
        for(int i=0;i<(s.empty?0:s.pathSize);i++){
            nodes.add(new RepathProbe.Node(i,new Vec3(i*2,0,0),RepathProbe.Action.values()[i%4]));
        }
        path=s.noPath?null:RepathProbe.observe(nodes,"prefetch");
        executor=root.getConstructor().newInstance();macro=ghost.getConstructor().newInstance();
        exec("mc",client);exec("generation",11);exec("active",true);exec("route",List.of());exec("prepared",false);
        exec("entityId",89);exec("area",22);exec("aim",new Vec3(1,1,1));exec("goal",new BlockPos(1,0,0));
        exec("cacheIndex",7);exec("cache",Vec3.ZERO);exec("ahead",9);
        for(String id:List.of("shortcut","retry","jam","sight","travel","lateral"))exec(id,timer(id));
        exec("shortMs",100L);exec("retryMs",450L);exec("jamMs",650L);exec("motion",1.5);
        exec("improvement",1.25);exec("tolerance",.75);exec("slack",3.0);exec("clearance",.18);
        exec("debug",s.debug);exec("limit",6);
        if(!s.active)stop.invoke(executor);
        macro("executor",executor);macro("manual",99);macro("lastEye",new Vec3(2,1,0));macro("updated",timer("seen"));
        macro("first",timer("first"));macro("second",timer("second"));macro("attempts",7);
        macro("pending",23);macro("state",State.IDLE);macro("selected",19);macro("reach",3.75);macro("nearby",8.0);
        macro("hit",true);macro("count",5);macro("lastId",14);macro("waiting",true);
        macro("excluded",new HashMap<Integer,Long>());macro("duration",750L);
        Object result=s.noPlan?null:plan.getConstructor(int.class,int.class,boolean.class,List.class)
                .newInstance(23,456,s.manual,path);
        RepathProbe.scene.throwAt=s.faultAt;
        RepathProbe.steps.clear();RepathProbe.phase="call";
        return result;
    }
    String state()throws Exception{
        StringBuilder out=new StringBuilder();
        for(var table:List.of(execFields,macroFields))for(var e:table.entrySet()){
            Object val=e.getValue().get(table==execFields?executor:macro);
            if(val instanceof RepathProbe.Timer||val==client||val==executor)continue;
            out.append(e.getKey()).append('=');
            if(val==null)out.append('-');
            else if(val==path)out.append("path");
            else if(val instanceof List<?>)out.append("prior");
            else if(val instanceof Vec3 v)out.append(RepathProbe.pt(v));
            else if(val instanceof BlockPos p)out.append(RepathProbe.bp(p));
            else if(val instanceof boolean[] b)out.append(Arrays.toString(b));
            else out.append(val);
            out.append('/');
        }
        return out.toString();
    }
    record Result(String result,boolean installed,boolean queued,int fallback,boolean faulted,String status,
                  String state,List<String> steps){}
    Result run(Scene s)throws Exception{
        var data=init(s);
        String outcome="",status="";
        Vec3 aim=new Vec3(1,2,3);
        Object input=switch(s.targetKind){
            case 0 -> target;
            case 1 -> new BlockPos(-7,14,2);
            case 2 -> new Object();
            case 3 -> null;
            default -> throw new AssertionError();
        };
        try{
            Object returned=switch(s.mode){
                case SELECT -> select.invoke(macro,target,s.flag,data);
                case APPLY -> apply.invoke(macro,target,data);
                case PREFETCH_DEFAULT -> prefDefault.invoke(null,executor,input,path,aim,true,true,s.mask,null);
                case REQUEST_DEFAULT -> requestDefault.invoke(null,executor,input,aim,true,true,s.mask,null);
                case PREFETCH_DIRECT -> prefDirect.invoke(executor,input,path,aim,true,true);
                case REQUEST_DIRECT -> requestDirect.invoke(executor,input,aim,true,true);
            };
            outcome=String.valueOf(returned);
            if(RepathProbe.queued!=null){
                RepathProbe.phase="drain";
                check(RepathProbe.queued.invoke()==Unit.INSTANCE,"worker did not return Unit");
            }
        }catch(Throwable raw){
            Throwable t=raw instanceof InvocationTargetException?raw.getCause():raw;
            if(t==RepathProbe.fault)status=t.getClass().getName()+"/same";
            else if(t instanceof ClassCastException&&s.alt)status="bad-cast";
            else if(t instanceof NullPointerException&&(s.nullEye||s.noPlan||s.noPath||s.nullPosition)){
                String m=String.valueOf(t.getMessage());
                status="NPE/"+(m.contains("getEyePosition(...)")?"eye":m.contains("prefetchedPath")?"path":
                        m.contains("parameter to")?"distance":"other");
            }else throw new AssertionError(s.mode+" "+RepathProbe.steps,t);
        }
        boolean installed=path!=null&&execFields.get("route").get(executor)==path;
        check(!Thread.holdsLock(Solver.INSTANCE),"solver lock");
        return new Result(outcome,installed,RepathProbe.queued!=null,starts,RepathProbe.fired,status,state(),
                List.copyOf(RepathProbe.steps));
    }

    public record Trace(int cases,String sha256,int selected,int installed,int fallback,int propagated,int blacklisted){}
    private static final class Matrix {
        final GhostPrefetchProbe original,current;
        final MessageDigest digest=MessageDigest.getInstance("SHA-256");
        final Map<String,Integer> groups=new TreeMap<>();
        int count,selected,installed,fallback,propagated,blacklisted,changes,invalidReplans;
        Matrix(Path first,Path second)throws Exception{
            original=new GhostPrefetchProbe(first);
            current=second==null?null:new GhostPrefetchProbe(second);
        }
        Result test(String tag,Scene s)throws Exception{
            Result ref=original.run(s);
            if(current!=null){
                Result other;
                try{
                    other=current.run(s);
                }catch(AssertionError error){
                    // Only the old Entity overload can score this null start. Count it as a failure.
                    if(!s.active||(s.mode!=Entry.APPLY&&s.mode!=Entry.SELECT)||!RepathProbe.steps.contains("call/prefetch[0]")||
                            !(error.getCause() instanceof NullPointerException cause)||
                            !String.valueOf(cause.getMessage()).endsWith("parameter from"))throw error;
                    invalidReplans++;
                    changes++;
                    groups.merge(tag+"/null-replan/"+s.mode,1,Integer::sum);
                    if(invalidReplans==1)System.out.println("first invalid replan: NullPointerException in distance(from, to), parameter from");
                    other=null;
                }
                if(other!=null&&!ref.equals(other)){
                    if(++changes<=3)System.out.println("first "+tag+" "+s.mode+" result/installed/fallback "+
                            ref.result+"/"+ref.installed+"/"+ref.fallback+" vs "+
                            other.result+"/"+other.installed+"/"+other.fallback);
                    groups.merge(tag+"/"+s.mode,1,Integer::sum);
                }
            }
            digest.update((tag+"/"+s.mode+"/"+ref+"\n").getBytes(StandardCharsets.UTF_8));
            count++;
            if(s.mode==Entry.SELECT)selected++;
            if(ref.installed)installed++;
            fallback+=ref.fallback;
            if(ref.status.endsWith("/same"))propagated++;
            if(ref.state.contains("excluded={23=987655071}"))blacklisted++;
            return ref;
        }
        Trace all()throws Exception{
            Scene s=new Scene(Entry.SELECT);
            Result r=test("far",s);
            check(r.installed&&!r.queued&&r.result.equals("true")&&r.state.contains("entityId=23/")&&
                    r.state.contains("state=MOVING/")&&r.state.contains("selected=23/")&&r.state.contains("area=78/")&&
                    r.steps.contains("call/landing=true/lock=true")&&r.steps.contains("call/reset=seen"),r);
            s.mode=Entry.APPLY;
            r=test("apply",s);check(r.installed&&!r.queued&&r.result.equals("true"),r);
            s.active=true;
            r=test("active",s);check(r.installed&&!r.queued&&r.status.isEmpty(),r);
            s.missing=true;
            r=test("lost-active",s);check(!r.installed&&!r.queued&&r.result.equals("false"),r);
            s.missing=false;s.active=false;
            s.mode=Entry.SELECT;s.empty=true;
            r=test("empty",s);check(!r.installed&&r.queued&&r.fallback==1&&r.steps.contains("call/error=Invalid prefetched path target"),r);
            s.empty=false;s.distance=3.75;
            r=test("visible",s);check(!r.installed&&!r.queued&&r.state.contains("state=CLOSE/"),r);
            s.seen=false;r=test("occluded",s);check(r.installed,r);
            s.noPlan=true;s.distance=8;s.seen=true;
            r=test("manual",s);check(!r.queued&&!r.installed&&r.state.contains("manual=23/"),r);
            s.distance=Math.nextUp(8.0);r=test("solve",s);check(r.fallback==1&&!r.installed,r);
            s.missing=true;
            r=test("lost",s);check(r.result.equals("false")&&r.state.contains("excluded={23=987655071}"),r);

            for(Entry mode:Entry.values())for(int variant=0;variant<4;variant++){
                s=new Scene(mode);
                s.missing=variant==1;s.secondMissing=s.missing;s.noPath=variant==2;s.seen=variant!=3;
                s.start=new Vec3(3.5,0,0);s.pathSize=6;
                var expected=test("baseline",s);
                for(int k=1;k<=expected.steps.size();k++)for(boolean other:new boolean[]{false,true}){
                    s.faultAt=k;s.other=other;
                    r=test("inject",s);check(r.faulted&&r.status.endsWith("/same"),r);
                }
            }
            for(boolean near:new boolean[]{false,true}){
                double edge=near?3.75:8;
                for(double distance:new double[]{Math.nextDown(edge),edge,Math.nextUp(edge)})
                    for(int flags=0;flags<512;flags++){
                        s=new Scene(Entry.SELECT);s.distance=distance;
                        s.noPlan=(flags&1)!=0;s.noPath=(flags&2)!=0;s.empty=(flags&4)!=0;s.seen=(flags&8)!=0;
                        s.manual=(flags&16)!=0;s.debug=(flags&32)!=0;s.missing=(flags&64)!=0;
                        s.secondMissing=(flags&128)!=0;s.flag=(flags&256)!=0;
                        test("boundary",s);
                    }
            }
            for(Entry e:List.of(Entry.PREFETCH_DEFAULT,Entry.REQUEST_DEFAULT)){
                for(int mask=0;mask<32;mask++)for(int kind=0;kind<4;kind++)
                    for(int flags=0;flags<16;flags++){
                        s=new Scene(e);s.mask=mask;s.targetKind=kind;
                        s.alt=(flags&1)!=0;s.noRegion=(flags&2)!=0;s.noPlayer=(flags&4)!=0;s.empty=(flags&8)!=0;
                        r=test("mask",s);
                        if(s.alt)check(r.result.equals("false")&&!r.installed&&!r.queued&&r.steps.equals(List.of("call/guard")),r);
                        if(kind==0&&!s.alt&&!s.empty&&e==Entry.PREFETCH_DEFAULT)
                            check(r.installed&&r.state.contains("fixed="+((mask&8)==0)+"/")&&
                                    r.state.contains("debug="+((mask&16)==0)+"/")&&r.state.contains("aim="+
                                    ((mask&4)==0?RepathProbe.pt(new Vec3(1,2,3)):"-")+"/"),r);
                    }
            }
            for(Entry e:Entry.values())for(int flags=0;flags<256;flags++){
                s=new Scene(e);s.noPlayer=(flags&1)!=0;s.disabled=(flags&2)!=0;s.alt=(flags&4)!=0;
                s.noRegion=(flags&8)!=0;s.nullPosition=(flags&16)!=0;s.nullEye=(flags&32)!=0;
                s.noPath=(flags&64)!=0;s.targetKind=(flags&128)!=0?1:0;
                test("null",s);
            }
            for(long seed:new long[]{0x5052454645544348L,0x5345434f4e44L}){
                Random rand=new Random(seed);
                for(int n=0;n<768;n++){
                    s=new Scene(rand.nextInt(3)==0?Entry.APPLY:Entry.SELECT);
                    s.pathSize=1+rand.nextInt(12);s.manual=rand.nextBoolean();s.active=rand.nextBoolean();
                    s.distance=rand.nextDouble(14);s.debug=rand.nextBoolean();s.seen=rand.nextBoolean();
                    s.start=new Vec3(rand.nextDouble(-3,15),rand.nextDouble(-1,1),rand.nextDouble(-2,2));
                    s.missing=rand.nextInt(4)==0;s.secondMissing=rand.nextBoolean();
                    s.noRegion=rand.nextBoolean();s.noPath=rand.nextInt(7)==0;s.flag=rand.nextBoolean();
                    test(seed==0x5052454645544348L?"seed":"holdout",s);
                }
            }
            Trace t=new Trace(count,HexFormat.of().formatHex(digest.digest()),selected,installed,fallback,propagated,blacklisted);
            System.out.println(t+" differences="+changes+" invalidReplans="+invalidReplans+" groups="+groups);
            check(changes==0,"prefetch differences "+changes);
            return t;
        }
    }
    public static Trace compare(Path first,Path second)throws Exception{return new Matrix(first,second).all();}
    public static void main(String[] args)throws Exception{
        var t=compare(Path.of(args[0]),Path.of(args[1]));
        System.out.println("PASS "+t.cases()+" entity prefetch checks");
    }
}
