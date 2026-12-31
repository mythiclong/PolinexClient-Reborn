import java.lang.reflect.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.Path;
import java.security.MessageDigest;
import java.util.*;
import java.util.jar.JarFile;
import net.minecraft.world.phys.Vec3;
import org.objectweb.asm.*;
import org.objectweb.asm.commons.ClassRemapper;
import org.objectweb.asm.commons.Remapper;
import org.objectweb.asm.tree.*;
import static org.objectweb.asm.Opcodes.*;

/**
 * Run area construction, target checks, close-cluster choice and prefetch ranking
 * together from each jar. World observations and outgoing actions are controlled.
 */
public final class GhostTargetProbe extends ClassLoader {
    static final String C="me/octo/client/",U=C+"utils/",P=U+"player/",G=C+"llllIIIIlllIlllllIllIIlIIIIIIllllIllIllIlIlIlIIIIlIlIllIllIIIIIllllIlIllllIIlIIllIlIl";
    static final String AREA=G+"$IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll",RANK=G+"$lIlIIIlIlIllllllIllllIIIIllIlllIIllIlllIlIIllIlllllllIllIIIIlIIIIIIIIllllIIIlllIlIlII",STATE=G+"$IIllIIIlIllllIlIlIIIlIIIlIIIlIIllIIllIIlIllIIIIlIlIIllIIllIIllllIlIIllIIIIIIllIllIlll",PLAN=G+"$IIIIIIIIlIIIIIlIlllIllllIllllIlIlllIIllIIlllIIIlIIIlllIlIlIlIIlllIIlllIIIIIlIIIlIIllI";
    static final String LIVE="net/minecraft/world/entity/LivingEntity",MOB="net/minecraft/world/entity/monster/Creeper";
    static final String T="L"+LIVE+";",K="L"+MOB+";",SELF="L"+G+";",OBJ="Ljava/lang/Object;";
    static final String AREA_CALL="("+K+"Z)Z",ONE="("+K+")Z",VALID="("+T+"Z)Z",SCORE="("+K+")D";
    static final String HOLD="("+SELF+T+"ZI"+OBJ+")V",CLUSTER="("+SELF+"ZZI"+OBJ+")Z";
    static final String FILTER="(Z)Ljava/util/List;",CATCH="a(Lkotlin/NoWhenBranchMatchedException;)Lkotlin/NoWhenBranchMatchedException;";
    static final Map<String,String> FIELDS=Map.ofEntries(
        Map.entry("IllIllIIllIIIIlIIlIlIIlIllIIIlIIlllIlIllIIlIlIIlllllIIIlIlIlIllIIIIIIlIlIIIIlllIllllI","state"),Map.entry("lIIlIllIlIlIIlllIlIlIlIIIIIIIIIllIIIIllIIIIIIlIIIIIIIlIlIIllllIIIlllIIlIlllIllIllIllI","manual"),Map.entry("IllllIIIIIllllIllIllIIIllllIlIIlIIIllIllIlIIlIllIIllllIIIlIIllllIllllIIlIlllIllIIlllI","executor"),
        Map.entry("IIIIlIlllIIlllIIIIlllIlIIlllIIlIIlllllIlIIllIIIlllIIlIIlIIlIlIllIIIllIIlIlIIllIIIlIlI","count"),Map.entry("llIlllIIIIlllllIIIlIIIlIIIIllIllIIIlIlIIIllIIlIlllIIlllIIIlIIIIlIIIlIlIllllIllIlIllIl","radius"),Map.entry("IIlIIIIlllIlIIIlllllllIIIIllIllIIlIIllIlIlllIlIlllIIlllIlIllIllIIIIIIIlllIlIlllllIIII","banned"),
        Map.entry("llIllIlIlIlIIlIIIlIIlIlIIlllIllIlIIllIIlIIIlIlIIllIllIlIlIIIIlIIllllllIllIIIlllIIlIIl","left"),Map.entry("lIIllIlllIIlIlIllIIlIlIIIllIllIllIlllllIIIlllIlllIlIlIIIlIIllIIIIIllIlIIlllIIIIIIIIlI","right"),Map.entry("lIIllIIlIIlIIllllIIlIllllllIlIIIllllIIlIIlIIIIlIlIIIlIIIIlIllIIIIIIlIlIIIlIlllIllIIlI","bottom"),Map.entry("lllIlllIllIIlIlIllIlIIIllIllIIlllllIIIllllIIlIlIIIlIIIlllIlllllIlIlIllIlllllllIllIlIl","top"),
        Map.entry("IlIllIIIIIIIIIIlIllIIlIlIlIllIIIlIIIIllIlllllIIIlIIIIIIlIllIIlIIlIIIIIIllIIllllllIlII","near"),Map.entry("llIlllIIIllllIIllIlIIIllIIIIlIlIllIIIIlIllIIIlIIllIlIllIIIIIlIIIlIIllIllIIIIlIIIllIIl","view"),Map.entry("IlIIlllIIIlIlIllIllllIIIIllIlIIIlIllllIllIIlIlIlIlIlIIIllllIllIlllllIIlIIIlIIIlllIIlI","limit"),Map.entry("IlIIlIlIIIIlllIIIllIIlIIlIIlIIIllllllIIlIlIIlllIIllIlllIlIlIIIlIlIIlIIIlIlIlllIIIlIIl","penalty"),
        Map.entry("IIlIllIllIlllllIIllIlIIIIllllIllllIlIIllIlIlIIllIlllllIllIIIlIlIIIIIIIIlIlIlIIlIIIlll","main"),Map.entry("IlllIIllIlIlllIIllIlIIIllIIIlllllIllIIllIlllIIIlllIIlIllIlIlllIIlIlIlIllIlllIlIIIIlll","second"),Map.entry("IlIlIIlIIIIIIlllllllIIIllllIllIllIlIlIlllllIIIIlIIlllllIlIllIllllIllIlIIlllIIIIIIIIIl","mobs"),Map.entry("IlIIlllIlIlIIllIIIIlIIllIIIIllIlIlllIIlllIlllIIlllIlIIlIIllIlllllIIIIlIIIIIllllllIIIl","plans"));
    static final Map<String,Class<?>> TYPES=Map.ofEntries(
        Map.entry("net/minecraft/client/Minecraft",Client.class),
        Map.entry("net/minecraft/client/player/LocalPlayer",Player.class),
        Map.entry("net/minecraft/world/entity/Entity",Entity.class),Map.entry(LIVE,Living.class),Map.entry(MOB,Creeper.class),
        Map.entry("java/lang/System",Clock.class),Map.entry(PLAN,Plan.class),Map.entry(STATE,State.class),
        Map.entry(C+"lIIlllIllIIlIlIllIIIIIIllIlllIllIIIllIlllIllllIllIIIIllIIlllllIIIIIIIIIIllIIllIIIIIII",Options.class),Map.entry(C+"lIIlIlIIlIIIlIlIlIIlllIllIllllIlllIlIIIllIlIlIllIlIIIIlllIlIlIlIIlIlllIIIIIllIllllIII",AreaSetting.class),Map.entry(C+"IllIIlllIlIIllIIIlIIIIIIlIIIIIIlIlIlIIlIIlIllIllllIIlIllllllIIlIllIlIlIIIIIllIllIIlIl",Switch.class),
        Map.entry(G+"$llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll",Guard.class),Map.entry(P+"llIIlllIIllIlllllllIllIlIIIIllllllIlIlIIllllllIllllIIIIlIIIlllllIlllIlIIlIlIllIIIlIIl",Keys.class),Map.entry(P+"IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI",Message.class),
        Map.entry(C+"IIIIIllIIlIIlllIIllllllIllIlIlIllllllllIIIIlIlIIIIlIlIlIlIllIlIIIIIIlllIIIIllIlllIlll",Executor.class),Map.entry(P+"IIlllIlIIIlllllllIIlllllIIIlIIllIIlllIlllllIIlIllllIIlllIIllllIIlIlIllllIllIlllllIlll",World.class),Map.entry(P+"lIlIIIlIlIllllllIllllIIIIllIlllIIllIlllIlIIllIlllllllIllIIIIlIIIIIIIIllllIIIlllIlIlII",Facing.class),
        Map.entry(P+"lllllIllIlIIllIIlIllllIlIIlIlllllIlIllllIIIlIllIlllllllllIllIIlllIIIIIlIllIIllllIlllI",Yaw.class),Map.entry(U+"IlIIIllIllIIIIIIIIllIIIIIlIlIIIlIllIlllIlIlIlIIIllIlIIIlIIlIlIllIllIIlllIlllIllllIlIl",Metric.class));
    static final Remapper MAP=new Remapper(ASM9){
        @Override public String map(String name){
            Class<?> cls=TYPES.get(name);
            return cls==null?name:cls.getName().replace('.','/');
        }
        @Override public String mapFieldName(String owner,String name,String desc){
            if(owner.equals(G))return FIELDS.getOrDefault(name,name);
            if(owner.equals(STATE)&&name.equals("IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl"))return "CLOSE";
            if(TYPES.containsKey(owner)&&(name.equals("IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl")||name.equals("IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI")))return "INSTANCE";
            return name;
        }
    };
    public enum State { OTHER,CLOSE }
    enum Entry { VALID,SCORE,EXCLUDED,ELIGIBLE,MAIN,SECOND,EXTRA,SPECIAL_A,SPECIAL_B,CALLBACK_A,CALLBACK_B,NEAR,HOLD,HOLD_MASK,ACT_MASK,RESELECT }
    static final long NOW=1234567L;
    static Scene scene;
    static final ArrayList<String> log=new ArrayList<>();
    static RuntimeException fault;
    static boolean fired;
    static int chosen;
    static void event(String value){
        log.add(value);
        if(log.size()==scene.failAt){fired=true;throw fault;}
    }
    static void check(boolean b,Object why){if(!b)throw new AssertionError(why);}
    public static final class Guard {
        public static String d(){event("guard");return scene.alt?null:"on";}
    }
    public static final class Clock {
        public static long currentTimeMillis(){event("time");return NOW;}
    }
    public static final class Options {
        public static final Options INSTANCE=new Options();
        public AreaSetting f(){event("region");return new AreaSetting();}
        public Switch h(){event("extend");return new Switch(scene.extended);}
        public Switch a(){event("toggle");return new Switch(scene.enabled);}
        public Switch k(){event("debug");return new Switch(scene.debug);}
    }
    public record Switch(boolean value){
        public boolean al(){event("switch="+value);return value;}
    }
    public static final class AreaSetting {
        public String B(){event("get");return scene.area;}
        public boolean c(String text){event("equals="+text);return text.equals(scene.area);}
    }
    public static class Entity {
        final int id;
        Entity(int id){this.id=id;}
        public int getId(){event("id"+id);return id;}
        public double getX(){event("x"+id);return 0;}
    }
    public static class Living extends Entity { Living(int id){super(id);} }
    public static final class Player extends Living { Player(){super(901);} }
    public static final class Client { public Player player; }
    public static final class Creeper extends Living {
        double x=131,y=75,z=56,distance=2;
        boolean powered=true,alive=true,nullEye;
        float health=3,angle=12;
        public int tickCount=20;
        Creeper(int id){super(id);}
        Creeper at(double x,double y,double z){this.x=x;this.y=y;this.z=z;return this;}
        Creeper view(double d,float a,int ticks){distance=d;angle=a;tickCount=ticks;return this;}
        public double getX(){event("x"+id);return x;}
        public double getY(){event("y"+id);return y;}
        public double getZ(){event("z"+id);return z;}
        public boolean isAlive(){event("live"+id);return alive;}
        public boolean isPowered(){event("powered"+id);return powered;}
        public float getHealth(){event("health"+id);return health;}
        public Vec3 getEyePosition(){event("eye"+id);return nullEye?null:new Vec3(distance,id,0);}
    }
    public static final class Metric {
        public static final Metric INSTANCE=new Metric();
        public double b(Vec3 eye,boolean flag){event("distance"+(int)eye.y+"/"+flag);return eye.x;}
    }
    public static final class Facing {
        public static final Facing INSTANCE=new Facing();
        public Yaw a(Entity e){event("aim"+e.id);return new Yaw(((Creeper)e).angle);}
    }
    public record Yaw(float angle){
        public float a(){event("yaw");return angle;}
    }
    public static final class World {
        public static final World INSTANCE=new World();
        public Entity b(int id){event("find"+id);return scene.world.get(id);}
    }
    public record Plan(int from,int to,int slot){
        public int a(){event("from"+slot);return from;}
        public int b(){event("to"+slot);return to;}
    }
    public static final class Keys {
        public static final Keys INSTANCE=new Keys();
        public void p(){event("clear");}
        public void a(String k,boolean v){event(k+"="+v);}
    }
    public static final class Message {
        public static void g(String text){event("message="+text);}
    }
    public static final class Executor {
        public void v(){event("stop");}
    }
    // Observe outgoing decisions at their declared boundary. Identity checks
    // distinguish two equal-looking plans with the same destination.
    public static class Actions {
        public Client ap(){event("client");return scene.client;}
        public void bl(){event("reset");}
        public void c(int id){event("select"+id);chosen=id;}
        public void a(Living target,boolean special){event("hold"+target.id+"/"+special);}
        public boolean a(Living target,boolean special,Plan p){
            if(p!=null)check(scene.plans.get(p.slot)==p&&scene.world.get(p.to)==target,"broken plan");
            event("apply"+target.id+"/"+special+"/"+(p==null?"-":p.slot));
            if(scene.reject.contains(target.id))return false;
            chosen=target.id;
            return true;
        }
        public Living g(boolean special){event("first="+special);return scene.first;}
        public Living k(boolean special){event("last="+special);return scene.last;}
        public boolean h(Living target){event("obsolete"+target.id);return false;}
    }
    static final class Scene {
        final Entry entry;
        final Client client=new Client();
        Creeper mob=new Creeper(21);
        Living previous=new Living(9),first,last;
        int kind,mask,failAt;
        boolean alt,special,extended,force,enabled=true,debug=true,other;
        String area="Main Area";
        final List<Creeper> nearby=new ArrayList<>();
        final List<Plan> plans=new ArrayList<>();
        final Map<Integer,Entity> world=new HashMap<>();
        final HashMap<Integer,Long> excluded=new HashMap<>();
        final Set<Integer> reject=new HashSet<>();
        Scene(Entry e){entry=e;client.player=new Player();}
        void add(int from,int id,Entity target){
            plans.add(new Plan(from,id,plans.size()));
            world.put(id,target);
        }
    }

    final Class<?> macro,zone;
    final EnumMap<Entry,Method> methods=new EnumMap<>(Entry.class);
    final Map<String,Field> fields=new TreeMap<>();
    final Object object,main,second;
    static MethodNode part(ClassNode c,String spec){
        int i=spec.indexOf('(');
        return WalkArrivalProbe.require(c,spec.substring(0,i),spec.substring(i));
    }
    static ClassNode body(ClassNode in,Set<String> names,Class<?> parent){
        var c=WalkArrivalProbe.base(in,names);
        c.superName=parent.getName().replace('.','/');
        for(var op:c.methods.getFirst().instructions)if(op instanceof MethodInsnNode m)m.owner=c.superName;
        return c;
    }
    private Class<?> define(ClassNode c){
        ClassWriter out=new ClassWriter(ClassWriter.COMPUTE_MAXS);
        c.accept(new ClassRemapper(out,MAP));
        byte[] bytes=out.toByteArray();
        return defineClass(c.name.replace('/','.'),bytes,0,bytes.length);
    }
    static Method get(Class<?> type,String key){
        int i=key.indexOf('(');
        String desc=MAP.mapMethodDesc(key.substring(i));
        for(Method method:type.getDeclaredMethods()){
            if(method.getName().equals(key.substring(0,i))&&org.objectweb.asm.Type.getMethodDescriptor(method).equals(desc)){
                method.setAccessible(true);
                return method;
            }
        }
        throw new AssertionError(key);
    }
    // Replay the original straight-line initializer expressions including both
    // invokedynamic callbacks. Reject jumps and partial assignments.
    static void initializer(ClassNode outer,ClassNode subject){
        var original=part(outer,"<init>()V");
        Set<String> selected=Set.of("count","radius","left","right","bottom","top",
                "near","view","limit","penalty","main","second");
        var seen=new HashSet<String>();
        var slice=new MethodNode(ACC_PUBLIC,"setup","()V",null,null);
        List<AbstractInsnNode> block=new ArrayList<>();
        for(var op:original.instructions){
            if(op.getOpcode()<0)continue;
            block.add(op);
            if(op instanceof FieldInsnNode put&&put.getOpcode()==PUTFIELD&&put.owner.equals(G)){
                String n=FIELDS.get(put.name);
                if(n!=null&&selected.contains(n)){
                    check(seen.add(n)&&block.getFirst() instanceof VarInsnNode v&&v.getOpcode()==ALOAD&&v.var==0,n);
                    for(var insn:block){
                        check(!(insn instanceof JumpInsnNode),n);
                        slice.instructions.add(insn.clone(Map.of()));
                    }
                }
                block.clear();
            }
        }
        check(seen.equals(selected),seen);
        slice.instructions.add(new InsnNode(RETURN));
        subject.methods.add(slice);
    }
    GhostTargetProbe(Path source)throws Exception{
        super(GhostTargetProbe.class.getClassLoader());
        try(JarFile jar=new JarFile(source.toFile())){
            var area=WalkArrivalProbe.read(jar,AREA);
            var rules=WalkArrivalProbe.base(area,Set.of("IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl","lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII","IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl","lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI","IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII","IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI","IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll","lIlIIllIIIIIIIIlIllIllIllIIIlIlllIlIlIllIlIIlllIllIIIllllllIlIlIIlIIIllIIIlIIlIIIIlll"));
            for(var m:area.methods){
                if(m.name.equals("<init>")&&m.desc.startsWith("(DLjava/lang/Double;DDDD"))rules.methods.add(m);
            }
            check(rules.methods.size()==3,"area constructors");
            for(String key:List.of("a"+AREA_CALL,"a"+ONE,"b"+ONE,"i()Z"))rules.methods.add(part(area,key));
            zone=define(rules);

            var original=WalkArrivalProbe.read(jar,G);
            var subject=body(original,FIELDS.keySet(),Actions.class);
            for(String key:List.of("a(ZZ)Z","h"+FILTER,"e"+VALID,"a"+SCORE,"bs()L"+AREA+";","bt()Z","bu()Z",
                    "a"+AREA_CALL,"b"+ONE,"c"+ONE,"d"+ONE,"f"+VALID,"f(I)Z","e"+ONE,"f"+ONE,"a"+HOLD,"a"+CLUSTER,
                    "c("+SELF+K+")D",CATCH))subject.methods.add(part(original,key));
            initializer(original,subject);
            var cmp=WalkArrivalProbe.read(jar,RANK);
            cmp.methods.removeIf(m->m.name.equals("<clinit>"));
            subject.nestMembers=List.of(RANK);
            macro=define(subject);
            define(cmp);
            for(String n:FIELDS.values())fields.put(n,macro.getField(n));
            methods.put(Entry.VALID,get(macro,"f"+VALID));
            methods.put(Entry.SCORE,get(macro,"a"+SCORE));
            methods.put(Entry.EXCLUDED,get(macro,"d"+ONE));
            methods.put(Entry.ELIGIBLE,get(macro,"a"+AREA_CALL));
            methods.put(Entry.MAIN,get(zone,"a"+AREA_CALL));
            methods.put(Entry.SECOND,get(zone,"a"+AREA_CALL));
            methods.put(Entry.EXTRA,get(macro,"b"+ONE));
            methods.put(Entry.SPECIAL_A,get(zone,"a"+ONE));
            methods.put(Entry.SPECIAL_B,get(zone,"b"+ONE));
            methods.put(Entry.CALLBACK_A,get(macro,"e"+ONE));
            methods.put(Entry.CALLBACK_B,get(macro,"f"+ONE));
            methods.put(Entry.NEAR,get(macro,"h"+FILTER));
            methods.put(Entry.HOLD,get(macro,"a(ZZ)Z"));
            methods.put(Entry.HOLD_MASK,get(macro,"a"+CLUSTER));
            methods.put(Entry.ACT_MASK,get(macro,"a"+HOLD));
            methods.put(Entry.RESELECT,get(macro,"e"+VALID));
            object=macro.getConstructor().newInstance();
            macro.getMethod("setup").invoke(object);
            main=value("main");second=value("second");
            check(main!=null&&second!=null&&main!=second,"regions");
            check(value("count").equals(3)&&value("radius").equals(3.5),"near");
        }
    }
    void set(String name,Object v)throws Exception{fields.get(name).set(object,v);}
    Object value(String name)throws Exception{return fields.get(name).get(object);}
    record Result(String value,String problem,int target,int manual,State state,List<String> events){}
    Result run(Scene s)throws Exception{
        scene=s;
        chosen=-1;
        set("executor",new Executor());set("manual",761);set("state",State.OTHER);
        set("banned",new HashMap<>(s.excluded));set("mobs",new ArrayList<>(s.nearby));set("plans",new ArrayList<>(s.plans));
        log.clear();fired=false;
        fault=s.failAt==0?null:s.other?new IllegalArgumentException("test"):new kotlin.NoWhenBranchMatchedException();
        Method method=methods.get(s.entry);
        String status="",answer="";
        try{
            Object response=switch(s.entry){
                case VALID -> method.invoke(object,s.kind==0?s.mob:s.kind==1?s.previous:null,s.special);
                case SCORE,EXCLUDED,EXTRA -> method.invoke(object,s.mob);
                case ELIGIBLE -> method.invoke(object,s.mob,s.special);
                case MAIN,SECOND -> method.invoke(s.entry==Entry.MAIN?main:second,s.mob,s.extended);
                case SPECIAL_A,SPECIAL_B -> method.invoke(s.extended?second:main,s.mob);
                case CALLBACK_A,CALLBACK_B -> method.invoke(null,s.mob);
                case NEAR -> method.invoke(object,s.special);
                case HOLD -> method.invoke(object,s.special,s.force);
                case HOLD_MASK -> method.invoke(null,object,s.special,s.force,s.mask,null);
                case ACT_MASK -> method.invoke(null,object,s.mob,s.special,s.mask,null);
                case RESELECT -> method.invoke(object,s.previous,s.special);
            };
            if(response instanceof List<?> list)answer=list.stream().map(m->((Entity)m).id).toList().toString();
            else if(response instanceof Double d)answer=Double.toHexString(d);
            else answer=String.valueOf(response);
        }catch(InvocationTargetException wrapped){
            Throwable t=wrapped.getCause();
            if(t==fault&&fired)status="same/"+t.getClass().getSimpleName();
            else if(t instanceof ClassCastException&&s.alt&&(s.kind==1||s.entry==Entry.RESELECT))status="cast";
            else if(t instanceof NullPointerException&&(s.mob==null||s.mob.nullEye)){
                String message=String.valueOf(t.getMessage());
                status="null/"+(message.contains("getEyePosition(...)")?"eye":message.contains("parameter e")?"e":"other");
            }else throw new AssertionError(s.entry+" "+log,t);
        }
        check(!fired||status.startsWith("same/"),"lost exception");
        check(value("banned").equals(s.excluded)&&value("mobs").equals(s.nearby)&&value("plans").equals(s.plans),"mutated input");
        return new Result(answer,status,chosen,(int)value("manual"),(State)value("state"),List.copyOf(log));
    }

    public record Trace(int cases,String sha256,int valid,int accepted,int held,int routed,int faults,int alternate){}
    static final class Matrix {
        final GhostTargetProbe first,second;
        final MessageDigest digest=MessageDigest.getInstance("SHA-256");
        final Map<String,Integer> groups=new TreeMap<>();
        final Map<Entry,Integer> differences=new EnumMap<>(Entry.class);
        int count,valid,accepted,held,routed,faults,alternate,changes;
        Matrix(Path a,Path b)throws Exception{
            first=new GhostTargetProbe(a);
            second=b==null?null:new GhostTargetProbe(b);
        }
        Result test(String label,Scene s)throws Exception{
            Result a=first.run(s);
            if(second!=null){
                Result b=second.run(s);
                if(!a.equals(b)){
                    if(!differences.containsKey(s.entry)){
                        System.out.println("first "+label+" "+s.entry+" "+s.area+" "+s.special+" "+s.extended+" "+s.alt
                            +" "+(s.mob==null?"null":s.mob.x+"/"+s.mob.y+"/"+s.mob.z+"/"+s.mob.distance+"/"+s.mob.angle)
                            +" "+a+" vs "+b);
                    }
                    changes++;
                    differences.merge(s.entry,1,Integer::sum);
                }
            }
            count++;
            if(s.entry==Entry.VALID){valid++;if(a.value.equals("true"))accepted++;}
            if(a.state==State.CLOSE)held++;
            if(s.entry==Entry.RESELECT&&a.events.stream().anyMatch(e->e.startsWith("apply")))routed++;
            if(a.problem.startsWith("same/"))faults++;
            if(s.alt)alternate++;
            groups.merge(label,1,Integer::sum);
            digest.update((count+"/"+label+"/"+s.entry+"/"+a+"\n").getBytes(StandardCharsets.UTF_8));
            return a;
        }
        Scene plans(int flags){
            Scene s=new Scene(Entry.RESELECT);
            s.alt=(flags&1)!=0;s.special=(flags&2)!=0;s.extended=(flags&4)!=0;
            s.first=(flags&8)!=0?new Living(88):null;s.last=(flags&16)!=0?new Living(89):null;
            s.area=(flags&32)!=0?"Both":"Main Area";
            if((flags&64)!=0)s.reject.add(22);
            if((flags&128)!=0)s.excluded.put(24,NOW+1);
            if((flags&256)!=0)s.reject.addAll(List.of(23,24,88,89));
            s.add(10,21,new Creeper(21).view(0,0,1));
            s.add(9,23,new Creeper(23).view(9,0,2));
            s.add(9,22,new Creeper(22).view(2,0,24));
            s.add(9,24,new Creeper(24).view(5,4,22));
            if((flags&512)!=0){
                s.add(9,25,null);
                s.add(9,26,new Entity(26));
                s.add(9,27,new Living(27));
            }
            if((flags&1024)!=0){
                s.nearby.add(new Creeper(31).view(1,45,22));
                s.nearby.add(new Creeper(32).view(2,0,22));
                s.nearby.add(new Creeper(33).view(2,0,22));
            }
            return s;
        }
        void witnesses()throws Exception{
            Result r=test("main",new Scene(Entry.VALID));
            check(r.value.equals("true"),r);
            r=test("bonus",new Scene(Entry.SCORE));
            check(r.value.equals(Double.toHexString(-10.5)),r);
            r=test("plan",plans(0));
            check(r.target==22&&r.events.contains("apply22/false/2"),r);
            r=test("reject",plans(64));
            check(r.target==24&&r.events.contains("apply22/false/2"),r);
            r=test("close-tie",plans(1024));
            check(r.state==State.CLOSE&&r.target==32&&r.manual==-1&&r.events.contains("jump=false")&&
                    r.events.contains("sprint=false")&&!r.events.contains("from0"),r);
            for(long offset=-1;offset<=1;offset++){
                Scene s=new Scene(Entry.VALID);
                s.excluded.put(21,NOW+offset);
                r=test("expiry",s);
                check(r.value.equals(String.valueOf(offset<=0)),r);
            }
        }
        void regions()throws Exception{
            double[][] edges={{-57,76,85,95,96,100,108,109,112,168,182},{76,79,80,81},{36,42,45,74,85,91,97,160}};
            for(Entry e:List.of(Entry.MAIN,Entry.SECOND,Entry.SPECIAL_A,Entry.SPECIAL_B,Entry.EXCLUDED,
                    Entry.ELIGIBLE,Entry.EXTRA,Entry.VALID)){
                for(int axis=0;axis<3;axis++)for(double edge:edges[axis]){
                    for(double point:new double[]{Math.nextDown(edge),edge,Math.nextUp(edge),Double.NaN}){
                        for(int flags=0;flags<8;flags++){
                            Scene s=new Scene(e);
                            s.extended=(flags&1)!=0;s.alt=(flags&2)!=0;s.special=(flags&4)!=0;
                            double[] pos={e==Entry.SECOND?63:e==Entry.EXCLUDED?103:131,77,e==Entry.EXCLUDED?78:86};
                            pos[axis]=point;
                            s.mob.at(pos[0],pos[1],pos[2]);
                            test("boundary",s);
                        }
                    }
                }
            }
            for(Entry e:List.of(Entry.CALLBACK_A,Entry.CALLBACK_B))
                for(double x:new double[]{76,100,101,108,109,168,Double.NaN})
                    for(double y:new double[]{76,79,80,81,82,Double.NaN})
                        for(double z:new double[]{42,45,46,84,85,86,Double.NaN})for(int f=0;f<2;f++){
                            Scene s=new Scene(e);s.alt=f==1;
                            s.mob.at(x,y,z);
                            test("callback",s);
                        }
            for(String name:new String[]{"Main Area","Secondary Area","Both","Unexpected",null}){
                for(double x:new double[]{20,91,96,102,112,131,168,182})for(int flags=0;flags<64;flags++){
                    Scene s=new Scene(Entry.VALID);
                    s.area=name;s.extended=(flags&1)!=0;s.special=(flags&2)!=0;
                    s.mob.at(x,(flags&4)==0?78:80,(flags&8)==0?56:85);
                    s.mob.alive=(flags&16)==0;s.mob.powered=(flags&32)==0;
                    test("settings",s);
                }
            }
            for(float hp:new float[]{0,Math.nextDown(1.4f),1.4f,Math.nextUp(1.4f),Float.NaN,Float.POSITIVE_INFINITY}){
                for(int flags=0;flags<24;flags++){
                    Scene s=new Scene(Entry.VALID);
                    s.mob.health=hp;s.kind=flags/8;s.alt=(flags&1)!=0;
                    s.mob.alive=(flags&2)==0;s.mob.powered=(flags&4)==0;
                    test("health",s);
                }
            }
        }
        void scores()throws Exception{
            for(double d:new double[]{0,2,Math.nextDown(8d),8,Math.nextUp(8d),20,Double.NaN,Double.POSITIVE_INFINITY})
                for(float a:new float[]{0,30,-30,Math.nextDown(100f),-100,Math.nextUp(100f),Math.nextDown(120f),120,
                        Math.nextUp(120f),-121,180,Float.NaN,Float.NEGATIVE_INFINITY})
                    for(int ticks:new int[]{0,19,20,21})for(int flags=0;flags<2;flags++){
                        Scene s=new Scene(Entry.SCORE);s.alt=flags==1;s.mob.view(d,a,ticks);
                        test("score",s);
                    }
        }
        void groupsAndPlans()throws Exception{
            for(Entry e:List.of(Entry.HOLD,Entry.NEAR,Entry.HOLD_MASK,Entry.ACT_MASK)){
                for(int flags=0;flags<512;flags++){
                    Scene s=new Scene(e);
                    s.enabled=(flags&1)==0;s.alt=(flags&2)!=0;s.special=(flags&4)!=0;s.force=(flags&8)!=0;
                    if((flags&16)!=0)s.client.player=null;
                    s.debug=(flags&32)==0;s.mask=(flags>>1)&31;
                    for(int k=0;k<flags/64;k++)s.nearby.add(new Creeper(k+10).view(
                        switch(k){case 0->Math.nextDown(3.5);case 3->3.5;case 4->Double.NaN;default->1.5;},0,15));
                    test("group",s);
                }
            }
            for(Entry e:List.of(Entry.ACT_MASK,Entry.HOLD_MASK)){
                for(int mask=0;mask<32;mask++)for(int flags=0;flags<8;flags++){
                    Scene s=new Scene(e);s.mask=mask;s.alt=(flags&1)!=0;s.special=(flags&2)!=0;s.force=(flags&4)!=0;
                    s.nearby.add(s.mob);
                    test("mask",s);
                }
            }
            for(int flags=0;flags<2048;flags++)test("prefetched",plans(flags));
            for(Entry e:List.of(Entry.MAIN,Entry.SECOND,Entry.SPECIAL_A,Entry.SPECIAL_B,Entry.CALLBACK_A,Entry.CALLBACK_B,Entry.SCORE,Entry.NEAR,Entry.HOLD)){
                for(int f=0;f<4;f++){
                    Scene s=new Scene(e);s.alt=(f&1)!=0;s.extended=(f&2)!=0;
                    if(e==Entry.SCORE||e==Entry.NEAR||e==Entry.HOLD){
                        s.mob.nullEye=true;s.force=true;s.nearby.add(s.mob);
                    }else s.mob=null;
                    test("null",s);
                }
            }
            for(int flags:new int[]{0,64,192,1024}){
                int n=test("base",plans(flags)).events.size();
                for(int i=1;i<=n;i++)for(int k=0;k<2;k++){
                    Scene s=plans(flags);
                    s.failAt=i;s.other=k>0;
                    Result r=test("throw",s);
                    check(r.problem.startsWith("same/"),r);
                }
            }
        }
        void sampled(long seed,String label)throws Exception{
            Random r=new Random(seed);
            for(int i=0;i<1024;i++){
                Scene s=new Scene(Entry.RESELECT);
                s.area=switch(r.nextInt(3)){case 0->"Both";case 1->"Main Area";default->"Secondary Area";};
                s.extended=r.nextBoolean();s.special=r.nextBoolean();s.debug=r.nextBoolean();s.enabled=r.nextBoolean();
                if(r.nextBoolean())s.first=new Living(87);
                if(r.nextBoolean())s.last=new Living(88);
                int count=r.nextInt(13);
                for(int j=1;j<=count;j++){
                    Creeper mob=new Creeper(j).at(r.nextDouble(-60,190),r.nextDouble(60,84),r.nextDouble(25,170))
                            .view(r.nextDouble(14),r.nextFloat(-180,180),r.nextInt(40));
                    mob.powered=r.nextInt(6)!=0;
                    mob.health=r.nextFloat(7);
                    if(r.nextBoolean())s.nearby.add(mob);
                    if(r.nextInt(6)==0)s.excluded.put(j,NOW+r.nextInt(-2,3));
                    if(r.nextInt(4)==0)s.reject.add(j);
                    s.add(r.nextInt(4)==0?14:9,j,mob);
                }
                test(label,s);
            }
        }
        Trace all()throws Exception{
            witnesses();regions();scores();groupsAndPlans();
            sampled(0x544152474554L,"seed");sampled(0x434c5553544552L,"holdout");
            Trace t=new Trace(count,HexFormat.of().formatHex(digest.digest()),valid,accepted,held,routed,faults,alternate);
            System.out.println(t+" differences="+changes+" byEntry="+differences+" groups="+groups);
            check(changes==0,"target divergences "+changes);
            return t;
        }
    }
    public static Trace compare(Path a,Path b)throws Exception{return new Matrix(a,b).all();}
    public static void main(String[] args)throws Exception{
        Trace t=compare(Path.of(args[0]),Path.of(args[1]));
        System.out.println("PASS "+t.cases()+" Ghost target checks");
    }
}
