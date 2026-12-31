import java.lang.reflect.*;
import java.nio.file.Path;
import java.util.*;
import java.util.concurrent.Future;
import java.util.jar.JarFile;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import net.minecraft.core.BlockPos;
import net.minecraft.world.phys.Vec3;
import org.objectweb.asm.*;
import org.objectweb.asm.commons.ClassRemapper;
import org.objectweb.asm.commons.Remapper;
import org.objectweb.asm.tree.*;
import static org.objectweb.asm.Opcodes.*;

/**
 * Exercise the two real miner methods, their lambda, the solver's default bridge
 * and the actual path node constructor/getter. Replace scheduling, world queries,
 * timers, target acquisition and notifications at their boundaries. The scheduler
 * captures each concrete Function0 and runs it after the caller has returned.
 */
public final class MinerRouteCallbackProbe {
    static final String OWNER = "me/octo/client/IIIlIIlIIlIIlllllIIIIlllIllllllllIIIIlllIIlIIIllIlIIIIIlllIllIIllIlIlIlIIlIIIlIllIlll";
    static final String SOLVER = "me/octo/client/utils/player/pathfinder/IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI";
    static final String NODE = "me/octo/client/utils/player/pathfinder/IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI$IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll";
    static final String TYPE = "me/octo/client/utils/player/pathfinder/IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI$llIIlllIIllIlllllllIllIlIIIIllllllIlIlIIllllllIllllIIIIlIIIlllllIlllIlIIlIlIllIIIlIIl";
    static final String GOAL = "me/octo/client/IIIlIIlIIlIIlllllIIIIlllIllllllllIIIIlllIIlIIIllIlIIIIIlllIllIIllIlIlIlIIlIIIlIllIlll$IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI";
    static final String CHECK = "me/octo/client/IIIlIIlIIlIIlllllIIIIlllIllllllllIIIIlllIIlIIIllIlIIIIIlllIllIIllIlIlIlIIlIIIlIllIlll$IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll";
    static final String CLOCK = "me/octo/client/utils/lIIllIIIlllIIIlIIIIllllllIIlllIIllllIIIllllllllIIlIIIlllIllllIlllIllIIIIIIllIIIlllIlI";
    static final String POOL = "me/octo/client/utils/IIIlIIIIlIlIIllIIIIIlIlllIIIIlllIllllIllllIllllIIllllIlIIIlIlIIIIIIlllIIIlllIllIIIlII";
    static final String MESSAGES = "me/octo/client/utils/IlllIlllllIIIlIIllIIIlIlIIlIIIlIlIIIlIllIIIIllllIIIIlIllIllllIlllIlIIlIllIIIlIIIlIlIl";
    static final String MODE = "me/octo/client/utils/player/pathfinder/IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI$llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll";
    static final String WRONG = "me/octo/client/utils/player/pathfinder/IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll";
    static final String SELF = "MinerRouteCallbackProbe";
    static final String POS = "Lnet/minecraft/core/BlockPos;";
    static final String VEC = "Lnet/minecraft/world/phys/Vec3;";
    static final String ENTRY = "(L"+CHECK+";)V";
    static final String REPLY = "("+POS+"IL"+OWNER+";)Lkotlin/Unit;";
    static final String DEFAULT = "(L"+SOLVER+";Ljava/lang/Object;ZILjava/lang/Object;)Ljava/util/List;";
    static final String ROUTE = "(Ljava/lang/Object;Z)Ljava/util/List;";
    static final Map<String,String> FIELDS = Map.ofEntries(
        Map.entry("llllIIlIIIIlIIllIIIIIllIlIlIllIlIllllIlllIIlIllIIlIIIIllllllIllllIIllIIlIIlIlllIlllll", "requestId"),
        Map.entry("IIllllIllIlIIIIIllIIllIlllIIlIIIIlIllIIlllllIIlllIIIllIlllIIlIlIIlIIlIIIlIIlllIlIIIII", "position"),
        Map.entry("IIIllIllIllllIIlIIIIIIIlIlIIllIIlIlIIlIIlIllIllIIIlIIllIIlllIlIlllIlllIlIlIlIllIIIIII", "enabled"),
        Map.entry("llIIlIIIlIlIlIIIllIlIlllllllllIllIlIlIIIlIlIllIllIIIllIIlllllIIllIlIIlIllllIlIllIlllI", "lastGoal"),
        Map.entry("lIllllIlllIIllIllllllIIIIIIIIIIllIIlllIIIlllIIlIIIIllIIllIIllIIllIIIIlllIIIlIlllIlIlI", "points"),
        Map.entry("lIlIllIlIlIIlIllIlllllIlIllIlIIllIlIIIIlllIIIIlIIIIIlllIIIlIIIIlIIIIllllllIIIIllIIllI", "cursor"),
        Map.entry("llIllIIIlllIlIIIIlIlIIlIlIllllIlIlllIIlllllIlIllllIIllIIllllIIIllIIIlIIlIIlllIlllllIl", "timer"),
        Map.entry("lIIIllIlIIIlllIIllIIlllIIIlIIIllIIlIlllllllllIIIIIIllllllIllIllIIlIIIIIllIIIllIIIIlIl", "distance"),
        Map.entry("lIIIIlllllIlIllIllllllllllllIIllIllIIlllllIlIIIlIlIIIIIIlIIllIIIIIlIIIllIIIIlIIlIIlII", "target"),
        Map.entry("IIlIllIIlllllIlIlllllllIllllIIlIIIllIIllIIllIlIIIllllIIIlllIllIIIIlIlIIIllIllllIlIlll", "pending"),
        Map.entry("IIIlllIIlIIIIlIIIIIllIIIIlllIllIlIIIlllIlIlllllllllIlIIIllIIlIIlllIlIlllIllIllIIIIIII", "noticeTimer")
    );
    static final Map<String,Class<?>> REPLACEMENTS = Map.of(
        GOAL, Goal.class, CHECK, Check.class, CLOCK, Clock.class, POOL, Pool.class,
        MESSAGES, Notices.class, MODE, Mode.class, WRONG, Unrelated.class, TYPE, Kind.class
    );
    static final Remapper REMAP = new Remapper(ASM9) {
        public String map(String owner) {
            Class<?> c = REPLACEMENTS.get(owner);
            return c == null ? owner : c.getName().replace('.','/');
        }
        public String mapFieldName(String owner, String field, String descriptor) {
            if (OWNER.equals(owner)) return FIELDS.getOrDefault(field,field);
            if (owner.equals(SOLVER) || owner.equals(POOL) || owner.equals(MESSAGES)) return "INSTANCE";
            return field;
        }
    };

    static final List<String> log = new ArrayList<>();
    static String sentinel;
    static boolean alarm;
    static String scenario;
    static List<?> data;
    static Function0<?> pending;
    static Object provider;
    static int submitted;

    public enum Kind { WALK }
    public static final class Unrelated {
        public static java.security.SecureRandom b() { throw new AssertionError("unrelated static getter"); }
    }
    public static final class Mode {
        public static int j() { log.add("mode"); return 0; } // Reference <clinit> initializes j to zero.
    }
    public static final class Goal {
        final BlockPos block = new BlockPos(3, 66, -31);
        Vec3 projected;
        public static String g() { log.add("guard"); return sentinel; }
        public BlockPos a() { log.add("goal-block"); return block; }
        public void a(Vec3 value) { log.add("goal-update:"+value); projected=value; }
    }
    public static final class Check {
        final Goal goal;
        final Vec3 point;
        Check(Goal g,Vec3 p) { goal=g;point=p; }
        public Vec3 a() { log.add("position"); return point; }
        public Goal c() { log.add("goal"); return goal; }
    }
    public static final class Clock {
        final String id;
        Clock(String s) { id=s; }
        public boolean a(Number n) { log.add("time:"+id+":"+n); return alarm; }
        public void f() { log.add("reset:"+id); }
    }
    public static final class Notices {
        public static final Notices INSTANCE = new Notices();
        public void a(String title,String text) { log.add("notice:"+title+":"+text); }
    }
    public static final class Pool {
        public static final Pool INSTANCE = new Pool();
        public Future<?> a(Function0<?> fn) {
            log.add("schedule"); submitted++;
            if ("reject".equals(scenario)) throw new NoSuchElementException("queue");
            if (pending!=null || fn==null) throw new AssertionError("invalid task submission");
            pending=fn;
            return null; // Future is discarded by both callers.
        }
    }
    public static Vec3 project(BlockPos p, Vec3 q) {
        log.add("project:"+p+":"+q);
        if ("project-error".equals(scenario)) throw new NoSuchElementException("projection");
        return q.add(0.125,0,-0.25);
    }
    public static void defaults(Object self, Object target, boolean flag, int mask, Object marker) {
        log.add("bridge:"+(provider==self)+":"+target+":"+flag+":"+mask+":"+(marker==null));
    }
    public static List<?> request(Object self, Object target, boolean flag) {
        log.add("solve:"+(provider==self)+":"+target+":"+flag);
        if ("solve-error".equals(scenario)) throw new IllegalArgumentException("solver");
        if ("solve-nse".equals(scenario)) throw new NoSuchElementException("solver");
        return data;
    }
    static final class InterruptedList extends AbstractList<Object> {
        public int size() {
            log.add("size");
            if ("size-error".equals(scenario)) throw new IllegalStateException("size");
            return 2;
        }
        public Object get(int i) {
            log.add("get:"+i);
            if (i==1) throw new NoSuchElementException("iterator");
            return first;
        }
    }
    static Object first;
    static ClassNode read(JarFile jar,String name) throws Exception {
        ClassNode c=new ClassNode();
        try(var s=jar.getInputStream(Objects.requireNonNull(jar.getJarEntry(name+".class"),name))) {
            new ClassReader(s).accept(c,ClassReader.SKIP_DEBUG);
        }
        if (!c.name.equals(name)) throw new AssertionError(name);
        return c;
    }
    static ClassNode base(ClassNode source) {
        ClassNode c=new ClassNode();
        c.visit(source.version, ACC_PUBLIC|ACC_SUPER,source.name,null,"java/lang/Object",null);
        return c;
    }
    static void emptyConstructor(ClassNode c) {
        MethodVisitor m=c.visitMethod(ACC_PUBLIC,"<init>","()V",null,null);
        m.visitCode();
        m.visitVarInsn(ALOAD,0);
        m.visitMethodInsn(INVOKESPECIAL,"java/lang/Object","<init>","()V",false);
        m.visitInsn(RETURN);m.visitMaxs(1,1);m.visitEnd();
    }
    static MethodNode require(ClassNode c,String name,String desc) {
        List<MethodNode> methods=c.methods.stream().filter(m->m.name.equals(name)&&m.desc.equals(desc)).toList();
        if (methods.size()!=1) throw new AssertionError(c.name+"."+name+desc);
        return methods.getFirst();
    }
    static ClassNode miner(ClassNode src) {
        ClassNode c=base(src);
        emptyConstructor(c);
        for (FieldNode f:src.fields) if (FIELDS.containsKey(f.name)) {
            if ((f.access & ACC_STATIC)!=0) throw new AssertionError(f.name);
            c.fields.add(f);
        }
        if(c.fields.size()!=FIELDS.size()) throw new AssertionError("field set "+c.fields.size());
        MethodNode enqueue = require(src,"a",ENTRY);
        c.methods.add(enqueue);
        c.methods.add(require(src,"a",REPLY));
        c.methods.add(require(src,"a","(Ljava/lang/Exception;)Ljava/lang/Exception;"));
        int lambdas=0;
        for (AbstractInsnNode op:enqueue.instructions) if (op instanceof InvokeDynamicInsnNode indy) {
            for (Object arg:indy.bsmArgs) if (arg instanceof Handle h && h.getOwner().equals(src.name)) {
                MethodNode impl=require(src,h.getName(),h.getDesc());
                if(!c.methods.contains(impl)) c.methods.add(impl);
                lambdas++;
            }
        }
        if(lambdas!=1)throw new AssertionError("LambdaMetafactory targets "+lambdas);
        String type="("+POS+VEC+")"+VEC;
        require(src,"b",type);
        MethodVisitor p=c.visitMethod(ACC_PRIVATE,"b",type,null,null);
        p.visitCode();p.visitVarInsn(ALOAD,1);p.visitVarInsn(ALOAD,2);
        p.visitMethodInsn(INVOKESTATIC,SELF,"project",type,false);
        p.visitInsn(ARETURN);p.visitMaxs(2,3);p.visitEnd();
        return c;
    }
    static ClassNode solver(ClassNode src) {
        ClassNode c=base(src);
        emptyConstructor(c);
        FieldNode instance=src.fields.stream().filter(f->f.name.equals("IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI")&&f.desc.equals("L"+SOLVER+";")).findFirst().orElseThrow();
        c.fields.add(new FieldNode(ACC_PUBLIC|ACC_STATIC,instance.name,instance.desc,null,null));
        MethodNode bridge=require(src,"a",DEFAULT);
        InsnList trace=new InsnList();
        trace.add(new VarInsnNode(ALOAD,0));trace.add(new VarInsnNode(ALOAD,1));
        trace.add(new VarInsnNode(ILOAD,2));trace.add(new VarInsnNode(ILOAD,3));
        trace.add(new VarInsnNode(ALOAD,4));
        trace.add(new MethodInsnNode(INVOKESTATIC,SELF,"defaults","(Ljava/lang/Object;Ljava/lang/Object;ZILjava/lang/Object;)V",false));
        bridge.instructions.insert(trace);
        c.methods.add(bridge);
        require(src,"a",ROUTE);
        MethodVisitor m=c.visitMethod(ACC_PUBLIC,"a",ROUTE,null,null);
        m.visitCode();m.visitVarInsn(ALOAD,0);m.visitVarInsn(ALOAD,1);m.visitVarInsn(ILOAD,2);
        m.visitMethodInsn(INVOKESTATIC,SELF,"request","(Ljava/lang/Object;Ljava/lang/Object;Z)Ljava/util/List;",false);
        m.visitInsn(ARETURN);m.visitMaxs(3,3);m.visitEnd();
        return c;
    }
    static ClassNode node(ClassNode src) {
        ClassNode c=base(src);
        for(FieldNode f:src.fields) if ((f.access&ACC_STATIC)==0)c.fields.add(f);
        c.methods.add(require(src,"<init>","("+POS+VEC+"L"+TYPE+";)V"));
        c.methods.add(require(src,"b","()"+VEC));
        return c;
    }
    static final class Loader extends ClassLoader {
        Loader(){ super(MinerRouteCallbackProbe.class.getClassLoader()); }
        Class<?> define(ClassNode c) {
            ClassWriter w=new ClassWriter(ClassWriter.COMPUTE_MAXS);
            c.accept(new ClassRemapper(w,REMAP));
            byte[] buf=w.toByteArray();
            return defineClass(c.name.replace('/','.'),buf,0,buf.length);
        }
    }

    static void set(Object r,String name,Object value) throws Exception {
        Field f=r.getClass().getDeclaredField(name);f.setAccessible(true);f.set(r,value);
    }
    static Object get(Object r,String name) throws Exception {
        Field f=r.getClass().getDeclaredField(name);f.setAccessible(true);return f.get(r);
    }
    static String thrown(Throwable t) {
        while (t instanceof InvocationTargetException && t.getCause()!=null)t=t.getCause();
        if(t instanceof LinkageError||t instanceof ReflectiveOperationException||t instanceof AssertionError)
            throw new AssertionError("fixture could not invoke the selected code",t);
        return t.getClass().getName();
    }
    static final Vec3 A=new Vec3(.5,64,-3.5), B=new Vec3(1.75,65.125,-4.5);
    static final Vec3 DEST=new Vec3(-1.01,71.875,13.15);
    static final BlockPos START=BlockPos.containing(DEST);
    static final List<String> CASES=List.of("ok","null-route","empty","duplicates","null-node","wrong-node",
        "size-error","iterator-error","solve-error","solve-nse","reject","project-error");
    static String points(Object raw,Object old) {
        if(raw==null)return "null";
        if(raw==old)return "unchanged";
        if(raw==data)throw new AssertionError("route list published without conversion");
        if(raw.getClass()!=ArrayList.class)return "type:"+raw.getClass();
        List<String> values=new ArrayList<>();
        for(Object v:(List<?>)raw)values.add(v==A?"A":v==B?"B":"unexpected");
        return values.toString();
    }
    static Map<String,String> run(Path path) throws Exception {
        Loader loader=new Loader();
        Class<?> m,n,s;
        try(JarFile archive=new JarFile(path.toFile())) {
            n=loader.define(node(read(archive,NODE)));
            s=loader.define(solver(read(archive,SOLVER)));
            m=loader.define(miner(read(archive,OWNER)));
        }
        provider=s.getConstructor().newInstance();
        s.getField("INSTANCE").set(null,provider);
        var create=n.getConstructor(BlockPos.class,Vec3.class,Kind.class);
        first=create.newInstance(new BlockPos(3,64,-4),A,Kind.WALK);
        Object second=create.newInstance(new BlockPos(4,64,-5),B,Kind.WALK);
        Method queue=m.getDeclaredMethod("a",Check.class);queue.setAccessible(true);
        Method reply=m.getDeclaredMethod("a",BlockPos.class,int.class,m);reply.setAccessible(true);
        Map<String,String> results=new LinkedHashMap<>();
        for(boolean viaQueue:new boolean[]{true,false})
        for(boolean normal:new boolean[]{true,false})
        for(int change=0;change<4;change++)
        for(boolean withGoal:new boolean[]{true,false})
        for(boolean notify:new boolean[]{false,true})
        for(boolean busy:new boolean[]{false,true})
        for(int serial:new int[]{7,Integer.MAX_VALUE})
        for(String key:CASES) {
            if(!viaQueue && (withGoal||notify||!busy||key.equals("reject")||key.equals("project-error")))continue;
            if(viaQueue && change!=0 && (!normal || busy))continue;
            if(viaQueue && key.equals("project-error") && (!withGoal||change!=0))continue;
            log.clear();submitted=0;alarm=notify;pending=null;scenario=key;
            sentinel=normal?"EIDLh":null;
            data=switch(key) {
                case "null-route" -> null;
                case "empty" -> Collections.emptyList();
                case "duplicates" -> List.of(first,second,first,second,first);
                case "null-node" -> Arrays.asList(first,null);
                case "wrong-node" -> List.of("invalid-node");
                case "size-error","iterator-error" -> new InterruptedList();
                default -> List.of(first,second);
            };
            Object recv=m.getConstructor().newInstance();
            Object old=new ArrayList<>(List.of(Vec3.ZERO));
            set(recv,"requestId",serial);set(recv,"pending",busy);set(recv,"enabled",true);
            set(recv,"points",old);set(recv,"cursor",23);
            set(recv,"timer",new Clock("move"));set(recv,"noticeTimer",new Clock("notice"));
            set(recv,"lastGoal",new Goal());set(recv,"target",new Goal());
            Goal goal=withGoal?new Goal():null;
            String status="unused";
            String id=(viaQueue?"enqueue":"reply")+"/"+normal+"/"+change+"/"+withGoal+"/"+notify+"/"+busy+"/"+serial+"/"+key;
            try {
                if (viaQueue) {
                    queue.invoke(recv,new Check(goal,DEST));
                    log.add("returned:"+submitted+":"+get(recv,"requestId")+":"+get(recv,"pending")+":"+get(recv,"cursor"));
                }
                if(!viaQueue||pending!=null) {
                    if((change&1)!=0)set(recv,"requestId",(Integer)get(recv,"requestId")+1);
                    if((change&2)!=0)set(recv,"enabled",false);
                    Object result=viaQueue?pending.invoke():reply.invoke(null,START,serial,recv);
                    status=result==Unit.INSTANCE?"unit":"unexpected-result";
                }
            } catch(Throwable ex) { status=thrown(ex); }
            String fields=String.join("|",status,
                "serial="+get(recv,"requestId"),"enabled="+get(recv,"enabled"),"pending="+get(recv,"pending"),
                "index="+get(recv,"cursor"),"points="+points(get(recv,"points"),old),
                "at="+(get(recv,"position")==DEST),"target="+(get(recv,"target")==goal),
                "lastCleared="+(get(recv,"lastGoal")==null),
                "distance="+get(recv,"distance"),"tasks="+submitted);
            if(results.put(id,fields+" "+log)!=null)throw new AssertionError(id);
        }
        return results;
    }
    static void anchor(Map<String,String> reference,String name,String... required) {
        String actual=reference.get(name);
        for(String assertion:required)if(actual==null||!actual.contains(assertion))
            throw new AssertionError(name+" "+assertion+" in "+actual);
    }
    public static void main(String[] args) throws Exception {
        var source=run(Path.of(args[0]));
        anchor(source,"enqueue/true/0/true/true/false/7/ok","unit|serial=8","pending=false","index=1","points=[A, B]","tasks=1","bridge:true:","false:2:true","notice:Player Check!");
        anchor(source,"enqueue/true/1/false/false/false/7/ok","unit|serial=9","pending=false","index=0","points=null");
        anchor(source,"reply/true/0/false/false/true/7/solve-error","java.lang.IllegalArgumentException","pending=false","points=unchanged");
        anchor(source,"reply/true/0/false/false/true/7/null-route","unit","points=null","index=1");
        anchor(source,"reply/false/0/false/false/true/7/ok","unit","pending=true","points=unchanged");
        var rebuilt=run(Path.of(args[1]));
        if(!source.keySet().equals(rebuilt.keySet()))throw new AssertionError("incomplete cases");
        int delta=0,bad=0,stuck=0;
        for(var e:source.entrySet()){
            String actual=rebuilt.get(e.getKey());
            if(e.getValue().equals(actual))continue;
            if(actual.startsWith("java.lang.ClassCastException") && !e.getValue().startsWith("java.lang.ClassCastException"))bad++;
            if(actual.contains("pending=true") && e.getValue().contains("pending=false"))stuck++;
            if(delta++<3)System.out.println("difference "+e.getKey()+"\nreference "+e.getValue()+"\nrebuilt "+actual);
        }
        if(delta>0)throw new AssertionError("differences "+delta+"/"+source.size()+" unexpectedCast="+bad+" busyNotCleared="+stuck);
        System.out.println("PASS "+source.size()+" miner callback cases including the scheduled lambda, identity, stale results, errors and cleanup");
    }
}
