import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.InvocationTargetException;
import java.nio.file.Path;
import java.util.*;
import java.util.jar.JarFile;
import net.minecraft.core.BlockPos;
import net.minecraft.world.phys.Vec3;
import org.objectweb.asm.*;
import org.objectweb.asm.commons.ClassRemapper;
import org.objectweb.asm.commons.Remapper;
import org.objectweb.asm.tree.*;
import static org.objectweb.asm.Opcodes.*;

/**
 * Compare projected ticks, the entity rotation predicate, path exhaustion and both
 * default bridges. Player samples, movement commands, time, rotation, advancement,
 * lookahead and collision decisions are controlled observation boundaries.
 */
public final class WalkTickProbe {
    static final String SELF="WalkTickProbe", C="me/octo/client/", U=C+"utils/", P=U+"player/", R=P+"pathfinder/";
    static final String W=C+"IIIIIllIIlIIlllIIllllllIllIlIlIllllllllIIIIlIlIIIIlIlIlIlIllIlIIIIIIlllIIIIllIlllIlll", NODE=R+"IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI$IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll", KIND=R+"IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI$llIIlllIIllIlllllllIllIlIIIIllllllIlIlIIllllllIllllIIIIlIIIlllllIlllIlIIlIlIllIIIlIIl", MATH=U+"IlIIIllIllIIIIIIIIllIIIIIlIlIIIlIllIlllIlIlIlIIIllIlIIIlIIlIlIllIllIIlllIlllIllllIlIl";
    static final String E="net/minecraft/world/entity/Entity", EVENT=C+"events/impl/llIlIIIIlIlllIIllllIIllIllIIIlIIIIIIIlIIIllIIllIllllllllllIllIIIllIlIlIlIlIIlIIIllIII";
    static final String V="Lnet/minecraft/world/phys/Vec3;", N="L"+NODE+";", L="Ljava/util/List;", T="L"+E+";";
    static final String TICK="(L"+EVENT+";)V", ARG="(L"+W+";", MARK="ILjava/lang/Object;)Z";
    static final String ROUTE=ARG+T+L+V+"ZZ"+MARK, CHECK=ARG+"IDDZD"+MARK;
    static final Map<String,String> FIELDS=Map.ofEntries(
        Map.entry("IllIlllIlIIlIlIllIlllIlIlIIIIIIIllllllIIIIIllIIIlIlIllllIlllIllIllllIllllIlllllIllIIl","refresh"),Map.entry("IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl","stopped"),Map.entry("llIIlIIIlIlIlIIIllIlIlllllllllIllIlIlIIIlIlIllIllIIIllIIlllllIIllIlIIlIllllIlIllIlllI","active"),
        Map.entry("IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI","path"),Map.entry("IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll","index"),Map.entry("lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI","client"),
        Map.entry("IlIIlllIllIIlIlllIlIIlIIlIIIlllIIIllIlIllllllIlllIIIIIIlIlIIIIllIIlllIIlIlIIIIlllllII","entityId"),Map.entry("IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII","goal"),Map.entry("IlllIIllIlIllIIllIIIIlIlIllIlIIlllIIIIlIIIIIIIIIIlIlIIlllIllIlIlIlIllIIllIIlIIlIllllI","history"),
        Map.entry("IIIlllIIIIlIIllIlIIIllIIIllllllIIIIIIlIIIlllllIIIlllllIIIIIlIIlIIlIIIIIIIIlIlllIIlIlI","timer"),Map.entry("llllIIlIIIIlIIllIIIIIllIlIlIllIlIllllIlllIIlIllIIlIIIIllllllIllllIIllIIlIIlIlllIlllll","shortDelay"),Map.entry("IIlIllIIlllllIlIlllllllIllllIIlIIIllIIllIIllIlIIIllllIIIlllIllIIIIlIlIIIllIllllIlIlll","longDelay"),
        Map.entry("IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl","blocked"),Map.entry("llIllIllIllllllIllIlIIIlIllIIlIlIllIllIllIIIllIIlIlIIIllllllllIllIlllllIlIIlIlIlllllI","slot"),Map.entry("lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII","rotate"));
    static final Map<String,Class<?>> TYPES=Map.ofEntries(
        Map.entry(C+"IllIllllIlIllIIIlIlIlIllllllllIlIlIIllIIIIIllllIIlllIllIlIlIIIIIlIlllIlllIllIIlllllll",Guard.class),Map.entry(EVENT,Event.class),Map.entry(NODE,Node.class),Map.entry(KIND,Kind.class),
        Map.entry(P+"IllIIlIIIIlIIIlIlIlllllIIIIlllllIlIllIllIIllIIlllIllllIIIlIIIllIIlIIIIllIlIlIIIlllIll",World.class),Map.entry(P+"IIlllIlIIIlllllllIIlllllIIIlIIllIIlllIlllllIIlIllllIIlllIIllllIIlIlIllllIllIlllllIlll",Position.class),Map.entry(U+"lIllIIlIlIlIlllllIlIIIIlIIlllllllIlllIllIIIlllIIlIIlIllllllllIlIlIlllIlIIIIllIlIIIllI",Ground.class),
        Map.entry(P+"lllIlIIIIllIIIlIllIllIlIIlIllIIlIlllIIlllIlIllIllIllIIIlllIIlIIIlIIIlIllIlllIIllIIIlI",Assist.class),Map.entry(P+"llIIlllIIllIlllllllIllIlIIIIllllllIlIlIIllllllIllllIIIIlIIIlllllIlllIlIIlIlIllIIIlIIl",Keys.class),Map.entry(P+"llllIllIIlllIllIIlllIllIIIIlIlIIIIIllIIIlIlllIIllIIllllllIlIlllIIIllIlIIlIlIIllIIIIll",Movement.class),
        Map.entry(U+"lIIllIIIlllIIIlIIIIllllllIIlllIIllllIIIllllllllIIlIIIlllIllllIlllIllIIIIIIllIIIlllIlI",Timer.class),Map.entry(R+"llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll",Rotation.class),
        Map.entry(C+"IllllllIllIIIllIllIIlIIIllIllIlIlIlIllllllllIIlllIllllIllIlIIIIlIIlIIIlIIlIlIIlIIIIlI",Root.class),Map.entry(C+"IllllllIllIIIllIllIIlIIIllIllIlIlIlIllllllllIIlllIllllIllIlIIIIlIIlIIIlIIlIlIIlIIIIlI$llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll",Lookup.class),Map.entry(C+"llIlIlIIlIIlIlIllIIIIIIIIlIIIIlIIlIIllllllIIIllIIllllIlIlllIIIIllIIIIlllllIlIIllllIIl",Action.class),
        Map.entry("net/minecraft/client/Minecraft",Client.class),
        Map.entry("net/minecraft/client/player/LocalPlayer",Player.class),
        Map.entry("net/minecraft/client/multiplayer/ClientLevel",Level.class),Map.entry(E,Entity.class));
    static final Remapper NAMES=new Remapper(ASM9) {
        public String map(String owner){
            Class<?> c=TYPES.get(owner);
            return c==null?owner:c.getName().replace('.','/');
        }
        public String mapFieldName(String owner,String name,String type){
            if(owner.equals(W))return FIELDS.getOrDefault(name,name);
            if(owner.equals(KIND)&&name.equals("lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII"))return "SPECIAL";
            if(owner.equals(MATH)&&name.equals("IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl"))return "INSTANCE";
            if(owner.equals(C+"IllllllIllIIIllIllIIlIIIllIllIlIlIlIllllllllIIlllIllllIllIlIIIIlIIlIIIlIIlIlIIlIIIIlI")&&name.equals("IllIlllIlIIlIlIllIlllIlIlIIIIIIIllllllIIIIIllIIIlIlIllllIlllIllIllllIllllIlllllIllIIl"))return "COMPANION";
            if(TYPES.containsKey(owner)&&name.equals("IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI"))return "INSTANCE";
            return name;
        }
    };
    static final Vec3 LOOK=new Vec3(3.25,1.6,1.5), EYE=new Vec3(0,1.5,0), STEP=new Vec3(.1,0,.2);
    static final List<String> events=new ArrayList<>();
    static Scene s;
    static int index,skips,advances;
    static void add(String event){
        if(events.size()>180)throw new AssertionError("unexpected loop "+events);
        events.add(event);
        if(event.equals(s.failure))throw new kotlin.NoWhenBranchMatchedException();
    }
    static String v(Vec3 p){return p==null?"null":Double.toHexString(p.x)+","+Double.toHexString(p.y)+","+Double.toHexString(p.z);}
    public static final class Guard {
        static final int[] VALUE={0};
        public static int[] l(){add("guard");return s.guard?VALUE:null;}
    }
    public static class Event {}
    public enum Kind {NORMAL,SPECIAL}
    public record Node(int id,Vec3 point,Kind kind) {
        public BlockPos a(){add("block"+id);return BlockPos.containing(point);}
        public Vec3 b(){add("point"+id);return point;}
        public Kind c(){add("kind"+id);return kind;}
    }
    public static class Entity {
        public Vec3 getEyePosition(){add("target-eye");return s.targetEye;}
    }
    public static final class Player extends Entity {
        public boolean horizontalCollision;
        public boolean hasLineOfSight(Entity to){add("visible:"+(to==s.entity));return s.visible;}
        public Vec3 getDeltaMovement(){add("movement");return s.noMotion?null:STEP;}
    }
    public static final class Level {
        public Entity getEntity(int id){add("entity:"+id);return s.present?s.entity:null;}
    }
    public static final class Client {public Level level;public Player player;}
    public static final class World {
        public static boolean m(){add("world");return s.world;}
        public static boolean n(){add("abort");return s.abort;}
        public static Vec3 u(){add("origin-eye");return EYE;}
        public static Vec3 w(){add("origin-feet");return Vec3.ZERO;}
    }
    public static final class Position {
        public static Vec3 a(Entity e){
            add(e instanceof Player?"player-pos":"entity-pos");
            return e instanceof Player?Vec3.ZERO:s.targetPos;
        }
    }
    public static final class Ground {
        public static final Ground INSTANCE=new Ground();
        public Vec3 g(BlockPos b){add("ground:"+b.asLong());return s.blockPos;}
    }
    public static final class Assist {
        public static final Assist INSTANCE=new Assist();
        public boolean i(){add("assist");return s.assist;}
        public void g(){add("assist-stop");}
    }
    public static final class Keys {
        public static final Keys INSTANCE=new Keys();
        public void a(String key,boolean down){add("key:"+key+"/"+down);}
    }
    public static final class Movement {
        public static final Movement INSTANCE=new Movement();
        public Timer g(){add("sneak-timer");return new Timer();}
    }
    public static final class Timer {
        public void f(){add("reset");}
        public boolean a(Number n){
            add("timer:"+n.getClass().getSimpleName()+"/"+n);
            return switch(n.intValue()){case 51->s.shortReady;case 152->s.longReady;case 150->s.sneakReady;default->throw new AssertionError(n);};
        }
    }
    public static final class Rotation {
        public static final Rotation INSTANCE=new Rotation();
        public void j(){add("clear");}
        public void a(float strength){add("strength:"+strength);}
        public void a(Vec3 pos){add("aim:"+v(pos));}
    }
    public static final class Root {public static final Lookup COMPANION=new Lookup();}
    public static final class Lookup {
        public Action f(){add("service");return new Action();}
    }
    public static final class Action {
        public boolean a(BlockPos b,Integer slot){add("action:"+b.asLong()+"/"+slot);return s.specialAction;}
    }
    public static final class History extends ArrayList<Integer>{
        public void clear(){WalkTickProbe.add("clear-history");super.clear();}
    }
    static final class Scene {
        int cursor,last=0,skip;
        boolean guard=true,player=true,level=true,present=true,world=true,active=true,rotate=true;
        boolean noEvent,refresh,stopped,abort,noPath,nullNode,noMotion,entityGoal,blockGoal,special,nextSpecial;
        boolean direct,update,early,reach,shortReady,longReady,obstruction,collision,sneakReady,timed;
        boolean visible,assist,prevent,specialAction,advance=true;
        Vec3 blockPos=new Vec3(4,0,0),targetPos=new Vec3(3,0,0),targetEye=new Vec3(5,1.5,0);
        double x=2,y=0;
        String failure;
        final Entity entity=new Entity();
        List<Node> route(){
            if(noPath)return null;
            return new AbstractList<>(){
                public int size(){WalkTickProbe.add("size");return last+1;}
                public Node get(int i){
                    WalkTickProbe.add("get:"+i);Objects.checkIndex(i,last+1);
                    if(nullNode&&i==cursor)return null;
                    boolean useSpecial=i==cursor?special:nextSpecial;
                    return new Node(i,new Vec3(x+i,y,0),useSpecial?Kind.SPECIAL:Kind.NORMAL);
                }
            };
        }
    }

    // The projected class delegates individual physical actions to these trace points.
    public static void stop(){add("stop");}
    public static void prepare(){add("prepare");}
    public static void finish(){add("finish");}
    public static void observe(){add("observe");}
    public static boolean direct(Vec3 from,Vec3 goal,Vec3 motion){add("direct:"+v(from)+"/"+v(goal)+"/"+v(motion));return s.direct;}
    public static void sample(Vec3 from){add("sample:"+v(from));}
    public static boolean update(List<?> path,Vec3 point){
        add("update:"+v(point));
        if(s.update)move();
        return s.update;
    }
    public static boolean route(Entity e,List<?> list,Vec3 from,boolean direct,boolean flag){
        add("route:"+(e==s.entity)+"/"+v(from)+"/"+direct+"/"+flag);
        return direct;
    }
    public static boolean early(){add("early");return s.early;}
    public static boolean reach(Vec3 p,Node n,Vec3 delta){add("reach:"+n.id()+"/"+v(delta));return s.reach;}
    static void move(){
        try{runner.indexField.setInt(runner.subject,++index);}
        catch(IllegalAccessException ex){throw new AssertionError(ex);}
    }
    public static boolean advance(List<?> path){
        add("advance");advances++;
        if(s.advance)move();
        return s.advance;
    }
    public static boolean timed(List<?> path,Vec3 p){add("timed");return s.timed;}
    public static boolean obstruction(int i,double a,double b,boolean flag,double c){
        add("obstruction:"+i+"/"+a+"/"+b+"/"+flag+"/"+c);return s.obstruction;
    }
    public static void face(Vec3 target,boolean mode){add("face:"+v(target)+"/"+mode);}
    public static void jump(){add("j");}
    public static void adjust(){add("l");}
    public static void follow(List<?> route){add("follow");}
    public static void after(){add("m");}
    public static void reset(){add("r");}
    public static boolean skip(List<?> path,Object walker){
        add("skip:"+(walker==runner.subject));
        return skips++<s.skip;
    }
    public static void followNode(Node n,List<?> path){add("node:"+n.id());}
    public static void track(Entity e,List<?> path,Vec3 p){add("track:"+(e==s.entity)+"/"+v(p));}
    public static Vec3 look(List<?> path){add("look");return LOOK;}
    public static boolean prevent(Vec3 p){add("prevent:"+v(p));return s.prevent;}
    public static void routeMask(int mask,Object marker){add("route-mask:"+mask+"/"+marker);}
    public static void checkMask(int mask,Object marker){add("check-mask:"+mask+"/"+marker);}
    static ClassNode read(JarFile jar,String name) throws Exception {
        ClassNode c=new ClassNode();
        try(var s=jar.getInputStream(Objects.requireNonNull(jar.getJarEntry(name+".class"),name))){
            new ClassReader(s).accept(c,ClassReader.SKIP_DEBUG);
        }
        return c;
    }
    static MethodNode require(ClassNode c,String name,String desc) {
        var found=c.methods.stream().filter(m->m.name.equals(name)&&m.desc.equals(desc)).toList();
        if(found.size()!=1)throw new AssertionError(c.name+"."+name+desc+" matches "+found.size());
        return found.getFirst();
    }
    static ClassNode base(ClassNode src, Set<String> fields) {
        ClassNode c=new ClassNode();
        c.visit(src.version,ACC_PUBLIC|ACC_SUPER,src.name,null,"java/lang/Object",null);
        for(FieldNode f:src.fields)if(fields.contains(f.name)){
            c.fields.add(new FieldNode(ACC_PUBLIC|(f.access&ACC_STATIC),f.name,f.desc,null,null));
        }
        if(c.fields.size()!=fields.size())throw new AssertionError("unresolved fields for "+src.name);
        MethodVisitor m=c.visitMethod(ACC_PUBLIC,"<init>","()V",null,null);
        m.visitCode();m.visitVarInsn(ALOAD,0);
        m.visitMethodInsn(INVOKESPECIAL,"java/lang/Object","<init>","()V",false);
        m.visitInsn(RETURN);m.visitMaxs(1,1);m.visitEnd();
        return c;
    }

    static void delegate(ClassNode src,ClassNode c,String name,String descriptor,String to){
        MethodNode original=require(src,name,descriptor);
        boolean isStatic=(original.access&ACC_STATIC)!=0;
        MethodVisitor b=c.visitMethod(ACC_PUBLIC|(isStatic?ACC_STATIC:0),name,descriptor,null,null);
        b.visitCode();
        int slot=isStatic?0:1;
        for(Type type:Type.getArgumentTypes(descriptor)){
            b.visitVarInsn(type.getOpcode(ILOAD),slot);
            slot+=type.getSize();
        }
        b.visitMethodInsn(INVOKESTATIC,SELF,to,descriptor.replace("L"+W+";","Ljava/lang/Object;"),false);
        b.visitInsn(Type.getReturnType(descriptor).getOpcode(IRETURN));
        b.visitMaxs(slot+1,slot);b.visitEnd();
    }
    static void bridge(ClassNode src,ClassNode c,String descriptor,String trace,int mask){
        MethodNode method=require(src,"a",descriptor);
        InsnList code=new InsnList();
        code.add(new VarInsnNode(ILOAD,mask));code.add(new VarInsnNode(ALOAD,mask+1));
        code.add(new MethodInsnNode(INVOKESTATIC,SELF,trace,"(ILjava/lang/Object;)V",false));
        method.instructions.insert(code);c.methods.add(method);
    }
    static ClassNode walk(ClassNode src){
        ClassNode c=base(src,FIELDS.keySet());
        c.methods.add(require(src,"a",TICK));
        c.methods.add(require(src,"a","(Ljava/lang/Throwable;)Ljava/lang/Throwable;"));
        c.methods.add(require(src,"e","()Z"));c.methods.add(require(src,"g","("+L+")Z"));
        bridge(src,c,ROUTE,"routeMask",6);bridge(src,c,CHECK,"checkMask",9);
        String[] names={"s","g","v","k","j","l","m","r"};
        String[] trace={"stop","prepare","finish","observe","jump","adjust","after","reset"};
        for(int i=0;i<names.length;i++)delegate(src,c,names[i],"()V",trace[i]);
        delegate(src,c,"c","("+V+V+V+")Z","direct");
        delegate(src,c,"c","("+V+")V","sample");
        delegate(src,c,"c","("+L+V+")Z","update");
        delegate(src,c,"a","("+T+L+V+"ZZ)Z","route");
        delegate(src,c,"q","()Z","early");
        delegate(src,c,"a","("+V+N+V+")Z","reach");
        delegate(src,c,"h","("+L+")Z","advance");
        delegate(src,c,"a","("+L+V+")Z","timed");
        delegate(src,c,"a","(IDDZD)Z","obstruction");
        delegate(src,c,"a","("+V+"Z)V","face");
        delegate(src,c,"d","("+L+")V","follow");
        delegate(src,c,"a","("+L+"L"+W+";)Z","skip");
        delegate(src,c,"a","("+N+L+")V","followNode");
        delegate(src,c,"a","("+T+L+V+")V","track");
        delegate(src,c,"f","("+L+")"+V,"look");
        delegate(src,c,"a","("+V+")Z","prevent");
        return c;
    }
    static ClassNode math(ClassNode src){
        ClassNode c=base(src,Set.of("IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl"));
        for(String n:List.of("a","c","d"))c.methods.add(require(src,n,"("+V+V+")D"));
        for(String n:List.of("a","b"))c.methods.add(require(src,n,"("+V+"Z)D"));
        return c;
    }
    static final class Loader extends ClassLoader {
        Loader(){super(WalkTickProbe.class.getClassLoader());}
        Class<?> define(ClassNode c){
            ClassWriter writer=new ClassWriter(ClassWriter.COMPUTE_MAXS);
            c.accept(new ClassRemapper(writer,NAMES));
            byte[] b=writer.toByteArray();
            return defineClass(c.name.replace('/','.'),b,0,b.length);
        }
    }
    record Result(String value,String state,List<String> log) {}
    enum Entry {TICK, ENTITY, EXHAUSTED}
    static Runner runner;
    static final class Runner {
        final Object subject;
        final Method tick,entity,end;
        final Map<String,Field> fields=new HashMap<>();
        final Field indexField;
        Runner(Path archive) throws Exception {
            try(var jar=new JarFile(archive.toFile())){
                Loader loader=new Loader();
                Class<?> math=loader.define(math(read(jar,MATH)));
                math.getField("INSTANCE").set(null,math.getConstructor().newInstance());
                Class<?> w=loader.define(walk(read(jar,W)));
                subject=w.getConstructor().newInstance();
                for(String name:FIELDS.values())fields.put(name,w.getField(name));
                indexField=fields.get("index");
                tick=w.getDeclaredMethod("a",Event.class);
                entity=w.getDeclaredMethod("e");entity.setAccessible(true);
                end=w.getDeclaredMethod("g",List.class);end.setAccessible(true);
            }
        }
        void set(String key,Object value)throws IllegalAccessException{fields.get(key).set(subject,value);}
        Object get(String key)throws IllegalAccessException{return fields.get(key).get(subject);}
        Result run(Scene scene,Entry entry) throws Exception {
            runner=this;s=scene;index=s.cursor;skips=0;advances=0;events.clear();
            Client mc=new Client();if(s.level)mc.level=new Level();
            if(s.player){mc.player=new Player();mc.player.horizontalCollision=s.collision;}
            List<Node> path=s.route();
            set("client",mc);set("path",path);set("index",s.cursor);
            set("entityId",s.entityGoal?Integer.valueOf(71):null);set("goal",s.blockGoal?new BlockPos(4,1,7):null);
            set("timer",new Timer());set("shortDelay",51L);set("longDelay",152L);set("slot",6);
            set("refresh",s.refresh);set("active",s.active);set("rotate",s.rotate);set("stopped",s.stopped);
            set("blocked",false);History hist=new History();hist.add(42);set("history",hist);
            String value;
            try{
                Object ret=switch(entry){
                    case TICK -> tick.invoke(subject,s.noEvent?null:new Event());
                    case ENTITY -> entity.invoke(subject);
                    case EXHAUSTED -> end.invoke(subject,path);
                };
                value=String.valueOf(ret);
            }catch(InvocationTargetException e){
                Throwable t=e.getCause();
                if(!(t instanceof kotlin.NoWhenBranchMatchedException||t instanceof IndexOutOfBoundsException
                        ||t instanceof NullPointerException))throw e;
                value=t.getClass().getName();
            }
            String state=get("index")+"/"+get("refresh")+"/"+get("blocked")+"/"+hist+"/"+advances;
            return new Result(value,state,List.copyOf(events));
        }
    }

    interface Check {void run(String label,Entry entry,Scene scene,String... expected) throws Exception;}
    static boolean bit(int i,int bit){return ((i>>>bit)&1)!=0;}
    static void cases(Check check) throws Exception {
        Scene c=new Scene();c.x=1.99;
        check.run("terminal-below",Entry.TICK,c,"+look","+strength:1.0","+clear","-aim:");
        c.x=2;
        check.run("terminal-equal",Entry.TICK,c,"+look","+aim:","-clear");
        c.x=1.99;c.y=25;
        check.run("terminal-vertical",Entry.TICK,c,"+clear","-aim:");
        c.rotate=false;
        check.run("disabled",Entry.TICK,c,"+clear","-look","-aim:");
        c=new Scene();c.special=true;c.specialAction=true;
        check.run("special-ok",Entry.TICK,c,"+advance","-look","-aim:","-key:","-node:");
        c.specialAction=false;
        check.run("special-wait",Entry.TICK,c,"-advance","-look","-key:","-node:");
        c=new Scene();c.entityGoal=true;c.visible=true;
        check.run("visible-route",Entry.TICK,c,"+clear","-aim:","-look");
        c.direct=true;
        check.run("visible-direct",Entry.TICK,c,"+face:","+clear","-aim:","-strength:");
        c.visible=false;c.assist=true;
        check.run("hidden-direct",Entry.TICK,c,"+assist-stop","+aim:","-clear");
        c.targetPos=null;c.blockGoal=true;
        check.run("fallback",Entry.TICK,c,"+face:"+v(c.blockPos),"+aim:");
        c=new Scene();c.noEvent=true;check.run("null-event",Entry.TICK,c,"=java.lang.NullPointerException");
        c=new Scene();c.noMotion=true;check.run("null-motion",Entry.TICK,c,"=java.lang.NullPointerException");
        for(int i=0;i<256;i++){
            c=new Scene();c.guard=bit(i,0);c.refresh=bit(i,1);c.stopped=bit(i,2);
            c.active=bit(i,3);c.world=bit(i,4);c.abort=bit(i,5);c.player=bit(i,6);c.noPath=bit(i,7);
            check.run("gate",Entry.TICK,c);
        }
        for(int j=-3;j<6;j++)for(int k=-1;k<5;k++)for(int i=0;i<4;i++){
            c=new Scene();c.cursor=j;c.last=k;c.noPath=bit(i,0);c.guard=bit(i,1);
            check.run("exhausted",Entry.EXHAUSTED,c);
            c.noPath=false;c.nullNode=bit(i,0);check.run("indices",Entry.TICK,c);
        }
        for(int flags=0;flags<512;flags++){
            c=new Scene();c.guard=bit(flags,0);c.player=bit(flags,1);c.level=bit(flags,2);
            c.present=bit(flags,3);c.entityGoal=bit(flags,4);c.visible=bit(flags,5);
            c.prevent=bit(flags,6);c.assist=bit(flags,7);
            for(double x:new double[]{Math.nextDown(7.0),7,Math.nextUp(7.0)}){
                c.targetEye=bit(flags,8)?new Vec3(x,1.5,0):null;
                check.run("entity",Entry.ENTITY,c);
            }
        }
        for(int i=0;i<2048;i++){
            c=new Scene();c.last=3;c.special=bit(i,0);c.nextSpecial=bit(i,1);c.early=bit(i,2);
            c.reach=bit(i,3);c.shortReady=bit(i,4);c.timed=bit(i,5);c.longReady=bit(i,6);
            c.obstruction=bit(i,7);c.collision=bit(i,8);c.advance=bit(i,9);c.specialAction=bit(i,10);
            check.run("advance",Entry.TICK,c);
        }
        for(double d:new double[]{Math.nextDown(1.5),1.5,Math.nextUp(1.5),Math.nextDown(2.0),2,Math.nextUp(2.0)})
            for(int i=0;i<512;i++){
                c=new Scene();c.blockGoal=bit(i,0);c.entityGoal=bit(i,1);c.visible=bit(i,2);
                c.direct=bit(i,3);c.rotate=bit(i,4);c.sneakReady=bit(i,5);
                c.prevent=bit(i,6);c.assist=bit(i,7);c.last=bit(i,8)?2:0;
                c.x=d;c.blockPos=new Vec3(d,0,0);c.targetPos=new Vec3(0,0,d);
                check.run("edges",Entry.TICK,c);
            }
        for(String point:List.of("prepare","finish","observe","movement","early","target-eye","look","clear","m","r","advance")){
            c=new Scene();c.failure=point;
            if(point.equals("finish"))c.cursor=1;
            if(point.equals("advance")){c.special=true;c.specialAction=true;}
            if(point.equals("target-eye"))c.entityGoal=true;
            if(point.equals("clear"))c.rotate=false;
            check.run("exceptions",Entry.TICK,c,"=kotlin.NoWhenBranchMatchedException");
        }
        for(long seed:new long[]{20261231,0x524f555445L}){
            Random rng=new Random(seed);
            for(int i=0;i<3072;i++){
                c=new Scene();c.last=2+rng.nextInt(6);c.cursor=rng.nextInt(c.last+1);
                c.skip=rng.nextInt(4);c.advance=rng.nextBoolean();c.special=rng.nextInt(6)==0;
                c.nextSpecial=rng.nextBoolean();c.specialAction=rng.nextBoolean();c.x=rng.nextDouble()*9-4;
                c.y=rng.nextInt(4);c.blockGoal=rng.nextBoolean();c.entityGoal=rng.nextBoolean();
                c.visible=rng.nextBoolean();c.present=rng.nextInt(5)!=0;c.level=rng.nextInt(9)!=0;
                c.direct=rng.nextBoolean();c.rotate=rng.nextBoolean();c.prevent=rng.nextBoolean();
                c.sneakReady=rng.nextBoolean();c.assist=rng.nextBoolean();c.refresh=rng.nextInt(5)==0;
                c.update=rng.nextInt(9)==0;c.early=rng.nextBoolean();c.reach=rng.nextBoolean();
                c.shortReady=rng.nextBoolean();c.timed=rng.nextInt(4)==0;c.longReady=rng.nextInt(5)==0;
                c.collision=rng.nextBoolean();c.obstruction=rng.nextBoolean();
                if(rng.nextInt(10)==0)c.targetPos=null;
                check.run(seed==20261231?"seed":"holdout",Entry.TICK,c);
            }
        }
    }
    static Runner original,rebuilt;
    static int total,different,states,actions,results,postClear;
    static final Map<String,Integer> groups=new TreeMap<>();
    static void compare(String label,Entry entry,Scene scene,String... expected)throws Exception{
        Result a=original.run(scene,entry),b=rebuilt.run(scene,entry);
        for(String key:expected){
            boolean ok=switch(key.charAt(0)){
                case '=' -> a.value.equals(key.substring(1));
                case '+' -> a.log.stream().anyMatch(v->v.startsWith(key.substring(1)));
                case '-' -> a.log.stream().noneMatch(v->v.startsWith(key.substring(1)));
                default -> throw new AssertionError(key);
            };
            if(!ok)throw new AssertionError(label+" "+key+" "+a);
        }
        total++;
        if(a.log.contains("clear")&&a.log.stream().anyMatch(x->x.startsWith("aim:")))throw new AssertionError(a);
        if(!a.equals(b)){
            groups.merge(label,1,Integer::sum);
            if(!a.state.equals(b.state))states++;
            if(!a.value.equals(b.value))results++;
            if(!a.log.equals(b.log))actions++;
            if(b.log.contains("clear")&&b.log.stream().anyMatch(x->x.startsWith("aim:")))postClear++;
            if(++different<=3)System.out.println("difference "+label+" "+a+" vs "+b);
        }
    }
    public static void main(String[] args)throws Exception{
        original=new Runner(Path.of(args[0]));rebuilt=new Runner(Path.of(args[1]));
        cases(WalkTickProbe::compare);
        System.out.println("different groups "+groups);
        if(different!=0)throw new AssertionError("differences "+different+"/"+total+" outcomes="+results+" states="+states+" actions="+actions+" aimAfterClear="+postClear);
        System.out.println("PASS "+total+" WALK tick checks for rotation, special nodes, timeouts, control flow, nulls, entity and cursor predicates");
    }
}
