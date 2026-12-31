import java.lang.reflect.*;
import java.nio.file.Path;
import java.util.*;
import java.util.jar.JarFile;
import net.minecraft.world.phys.Vec3;
import org.objectweb.asm.*;
import org.objectweb.asm.commons.ClassRemapper;
import org.objectweb.asm.commons.Remapper;
import org.objectweb.asm.tree.*;
import static org.objectweb.asm.Opcodes.*;

/**
 * Execute the real projected lookahead method and the five distance helpers.
 * Isolate line of sight, the entity-point provider, the client and player state.
 * Compare both the returned vector and every observable cache and input access.
 */
public final class WalkLookaheadProbe {
    static final String SELF="WalkLookaheadProbe";
    static final String PACKAGE="me/octo/client/", UTIL=PACKAGE+"utils/", PATH=UTIL+"player/pathfinder/";
    static final String WALK=PACKAGE+"IIIIIllIIlIIlllIIllllllIllIlIlIllllllllIIIIlIlIIIIlIlIlIlIllIlIIIIIIlllIIIIllIlllIlll", MATH=UTIL+"IlIIIllIllIIIIIIIIllIIIIIlIlIIIlIllIlllIlIlIlIIIllIlIIIlIIlIlIllIllIIlllIlllIllllIlIl", PROVIDER=UTIL+"llIIlIllllIllllIlIIIlllIllllIlllIlIllIIIIlIlIlllIIIllIIlllIIllllIlllIIIllIlIIIIIIIlll";
    static final String NODE=PATH+"IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI$IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll", KIND=PATH+"IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI$llIIlllIIllIlllllllIllIlIIIIllllllIlIlIIllllllIllllIIIIlIIIlllllIlllIlIIlIlIllIIIlIIl";
    static final String V="Lnet/minecraft/world/phys/Vec3;", PAIR="("+V+V+")";
    static final String LOOK="(Ljava/util/List;)"+V;
    static final String ERROR="(Ljava/lang/Throwable;)Ljava/lang/Throwable;";
    static final Map<String,String> FIELDS=Map.of(
        "lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI","client","IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll","cursor","IlIIlllIllIIlIlllIlIIlIIlIIIlllIIIllIlIllllllIlllIIIIIIlIlIIIIllIIlllIIlIlIIIIlllllII","target","lIlIIllIIIIIIIIlIllIllIllIIIlIlllIlIlIllIlIIlllIllIIIllllllIlIlIIlIIIllIIIlIIlIIIIlll","fixed",
        "IIlllllIlIIlIllIllllIlIIlIIIlllllIIllIlIlIlIIIIlllIIlllIllIllIIIIIllllIIIIllllIIlIlII","ahead","lIllIIllIlllIlIlllIllIlIlIIIllllllllllIlllIllIlIIlIIlllIlIIlllIlIIIlllIIllIIllIllIlII","cached","IIlllllIlIlIIIIIlIIlllllIIIIllIlIIIIllIIllIIIIllIIIIIIIIlllIllIllIlIllIIlllIlllIlIlll","cacheCursor","llIlIIlIlIIllIlIIIlIIlIlIIIlIlIIIIIIIIIllllIlIllIIlIIlIllIIIIIIlIlIllIIIllIlllllIlllI","cacheTick");
    static final Map<String,Class<?>> TYPES=Map.ofEntries(
        Map.entry("net/minecraft/client/Minecraft",Client.class),
        Map.entry("net/minecraft/client/player/LocalPlayer",Player.class),
        Map.entry("net/minecraft/client/multiplayer/ClientLevel",Level.class),
        Map.entry("net/minecraft/world/entity/Entity",Entity.class),
        Map.entry(PACKAGE+"IllIllllIlIllIIIlIlIlIllllllllIlIlIIllIIIIIllllIIlllIllIlIlIIIIIlIlllIlllIllIIlllllll",Guard.class), Map.entry(UTIL+"player/IIlllIlIIIlllllllIIlllllIIIlIIllIIlllIlllllIIlIllllIIlllIIllllIIlIlIllllIllIlllllIlll",Position.class),
        Map.entry(UTIL+"player/IllIIlIIIIlIIIlIlIlllllIIIIlllllIlIllIllIIllIIlllIllllIIIlIIIllIIlIIIIllIlIlIIIlllIll",Origin.class), Map.entry(PROVIDER,Points.class),
        Map.entry(NODE,Node.class), Map.entry(KIND,Kind.class));
    static final Remapper NAMES=new Remapper(ASM9) {
        public String map(String name) {
            var cls=TYPES.get(name);
            return cls==null?name:cls.getName().replace('.','/');
        }
        public String mapFieldName(String owner,String name,String desc) {
            if(owner.equals(WALK)) return FIELDS.getOrDefault(name,name);
            if(name.equals("IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl")&&(owner.equals(MATH)||owner.equals(PROVIDER))) return "INSTANCE";
            if(owner.equals(KIND)&&name.equals("lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII")) return "SPECIAL";
            return name;
        }
    };

    static final ArrayList<String> log=new ArrayList<>();
    static Scene sample;
    static int rays;
    static String format(Vec3 p) {
        if(p==null) return "null";
        return Double.toHexString(p.x)+","+Double.toHexString(p.y)+","+Double.toHexString(p.z);
    }
    public enum Kind { BASIC, SPECIAL }
    public record Node(int id,Vec3 point,Kind kind) {
        public Vec3 b(){log.add("point:"+id);return point;}
        public Kind c(){log.add("kind:"+id);return kind;}
    }
    public static final class Guard {
        static final int[] VALUE={1};
        public static int[] l(){log.add("guard");return sample.guard?VALUE:null;}
    }
    public static class Entity {
        public Vec3 getEyePosition(){log.add("entity-eye");return sample.targetEye;}
        public Vec3 getDeltaMovement(){log.add("velocity");return sample.velocity;}
    }
    public static final class Player extends Entity {
        public int tickCount;
        public Vec3 getEyePosition(){log.add("eye");return sample.nullEye?null:sample.eye;}
        public double getEyeY(){log.add("height");return sample.eye.y;}
    }
    public static final class Level {
        public Entity getEntity(int id){log.add("entity:"+id);return sample.present?sample.entity:null;}
    }
    public static final class Client { public Level level; public Player player; }
    public static final class Position {
        public static Vec3 a(Entity e){log.add("position:"+(e instanceof Player));return sample.position;}
    }
    public static final class Origin {
        public static Vec3 u(){log.add("from-eye");return sample.eye;}
        public static Vec3 w(){log.add("from-feet");return sample.position;}
    }
    public static final class Points {
        public static final Points INSTANCE=new Points();
        public static List<Vec3> a(Points p,Object e,List<?> list,Vec3 start,double x,double y,double z,int mask,Object marker){
            log.add("provider:"+(p==INSTANCE)+":"+(e==sample.entity)+":"+list+":"+format(start)+":"+x+","+y+","+z+":"+mask+":"+marker);
            return sample.points;
        }
    }
    public static boolean visible(Vec3 from,Vec3 to) {
        log.add("ray:"+format(from)+":"+format(to));
        if(sample.failAt==rays) throw new kotlin.NoWhenBranchMatchedException();
        return (sample.sight&(1<<rays++))!=0;
    }
    static final class Scene {
        int cursor,ahead,sight,tick=8,cacheTick=5,cacheCursor,failAt=-1;
        boolean guard=true,player=true,level=true,present=true,nullEye;
        Integer target;
        Vec3 position=Vec3.ZERO,eye=new Vec3(0,1.625,0),targetEye=new Vec3(2,1.625,0);
        Vec3 fixed,cached,velocity=new Vec3(3,4,0);
        List<Vec3> points=List.of(new Vec3(2,3,4),new Vec3(5,6,7));
        final Entity entity=new Entity();
        final ArrayList<Node> path=new ArrayList<>();
        Scene(double... xs){for(double x:xs)add(new Vec3(x,0,0),Kind.BASIC);}
        void add(Vec3 pos,Kind kind){path.add(new Node(path.size(),pos,kind));}
        List<Node> tracked(){
            return new AbstractList<>() {
                public Node get(int i){log.add("get:"+i);return path.get(i);}
                public int size(){log.add("size");return path.size();}
            };
        }
    }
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

    static ClassNode walk(ClassNode src){
        ClassNode c=base(src,FIELDS.keySet());
        c.methods.add(require(src,"f",LOOK)); c.methods.add(require(src,"a",ERROR));
        String type=PAIR+"Z";
        require(src,"b",type);
        MethodVisitor m=c.visitMethod(ACC_PRIVATE,"b",type,null,null);
        m.visitCode();m.visitVarInsn(ALOAD,1);m.visitVarInsn(ALOAD,2);
        m.visitMethodInsn(INVOKESTATIC,SELF,"visible",type,false);
        m.visitInsn(IRETURN);m.visitMaxs(2,3);m.visitEnd();
        return c;
    }
    static ClassNode math(ClassNode src){
        ClassNode c=base(src,Set.of("IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl"));
        for(String n:List.of("a","b","c")) c.methods.add(require(src,n,PAIR+"D"));
        for(String n:List.of("b","c")) c.methods.add(require(src,n,"("+V+"Z)D"));
        return c;
    }
    static final class Loader extends ClassLoader {
        Loader(){super(WalkLookaheadProbe.class.getClassLoader());}
        Class<?> define(ClassNode c){
            ClassWriter writer=new ClassWriter(ClassWriter.COMPUTE_MAXS);
            c.accept(new ClassRemapper(writer,NAMES));
            byte[] bytes=writer.toByteArray();
            return defineClass(c.name.replace('/','.'),bytes,0,bytes.length);
        }
    }
    record Result(String value,String state,List<String> events) {}
    static final class Runner {
        final Object subject;
        final Method test;
        final Field client,target,fixed,cursor,ahead,cached,cacheCursor,cacheTick;
        Runner(Path archive) throws Exception {
            Loader loader=new Loader();
            try(var jar=new JarFile(archive.toFile())){
                Class<?> math=loader.define(math(read(jar,MATH)));
                math.getField("INSTANCE").set(null,math.getConstructor().newInstance());
                Class<?> w=loader.define(walk(read(jar,WALK)));
                subject=w.getConstructor().newInstance();test=w.getDeclaredMethod("f",List.class);test.setAccessible(true);
                client=w.getField("client");target=w.getField("target");fixed=w.getField("fixed");
                cursor=w.getField("cursor");ahead=w.getField("ahead");cached=w.getField("cached");
                cacheCursor=w.getField("cacheCursor");cacheTick=w.getField("cacheTick");
            }
        }
        Result run(Scene s) throws Exception {
            sample=s; log.clear(); rays=0;
            Client mc=new Client();
            if(s.player){mc.player=new Player();mc.player.tickCount=s.tick;}
            if(s.level)mc.level=new Level();
            client.set(subject,mc);target.set(subject,s.target);fixed.set(subject,s.fixed);
            cursor.setInt(subject,s.cursor);ahead.setInt(subject,s.ahead);cached.set(subject,s.cached);
            cacheCursor.setInt(subject,s.cacheCursor);cacheTick.setInt(subject,s.cacheTick);
            Vec3 p=null;String error=null;
            try{p=(Vec3)test.invoke(subject,s.tracked());}
            catch(InvocationTargetException ex){
                Throwable t=ex.getCause();
                if(!(t instanceof IndexOutOfBoundsException||t instanceof ClassCastException||
                     t instanceof NullPointerException||t instanceof kotlin.NoWhenBranchMatchedException))throw ex;
                error=t.getClass().getName();
            }
            String value=error!=null?error:format(p);
            Vec3 last=(Vec3)cached.get(subject);
            String state=ahead.getInt(subject)+"/"+cacheCursor.getInt(subject)+"/"+cacheTick.getInt(subject)
                +"/"+format(last)+"/"+(p!=null&&p==last)+"/"+(p!=null&&p==s.fixed)+"/"+(p!=null&&p==s.cached);
            return new Result(value,state,List.copyOf(log));
        }
    }

    interface Check {void run(String name,Scene s,String expected) throws Exception;}
    static final double[] EDGES={1.5,3.0,4.5,6.0,10.0,12.0};
    static double[] around(double v){return new double[]{Math.nextDown(v),v,Math.nextUp(v)};}
    static void cases(Check check) throws Exception {
        Scene s=new Scene(3,5,6); s.sight=63;
        double height=1.6+0.4*(s.eye.y-1.6);
        check.run("clear",s,format(new Vec3(6,height,0)));
        s.sight=0;check.run("blocked",s,format(new Vec3(3,height,0)));
        s.player=false;check.run("no-player",s,format(new Vec3(3,1.6,0)));
        s.player=true;s.target=23;s.level=false;
        check.run("no-world",s,format(new Vec3(3,height,0)));
        s.level=true;check.run("lead",s,format(new Vec3(2+0.3*(3.0/5.0),3,4)));
        s.targetEye=null;check.run("null-entity-eye",s,"java.lang.NullPointerException");
        s=new Scene(3,5,6);s.failAt=0;
        check.run("rethrow",s,"kotlin.NoWhenBranchMatchedException");
        s.failAt=-1;s.nullEye=true;check.run("null-eye",s,"java.lang.NullPointerException");
        s.guard=false;check.run("invalid-guard",s,"java.lang.ClassCastException");
        s.player=false;check.run("invalid-guard-null",s,"java.lang.NullPointerException");
        check.run("empty",new Scene(),"java.lang.IndexOutOfBoundsException");
        s=new Scene(2);s.cursor=-1;check.run("negative",s,"java.lang.IndexOutOfBoundsException");
        s=new Scene(0,1,2,3,4,5,6,7,8,9);s.sight=63;
        check.run("six-step-limit",s,format(new Vec3(6,height,0)));
        s=new Scene(17,3,7,9);s.ahead=3;s.sight=0;
        check.run("no-backtrack",s,format(new Vec3(9,height,0)));
        for(double edge:EDGES)for(double x:around(edge))for(double y:new double[]{0,4,17})
            for(double span:new double[]{0,1,Math.nextDown(10.0),10.0,Math.nextUp(10.0),24})
            for(Kind kind:Kind.values())for(int mask:new int[]{0,1,32}){
                s=new Scene();s.sight=mask;
                s.add(new Vec3(x,y,0),Kind.BASIC);
                s.add(new Vec3(x,y,span),kind);
                s.add(new Vec3(21,0,0),Kind.BASIC);
                check.run("length",s,null);
            }
        for(double x:around(4.5))for(int mask=0;mask<64;mask++){
            s=new Scene(13,19,18,17,16,15,x,22);s.sight=mask;
            check.run("sight",s,null);
        }
        for(double x:around(10))for(int flags=0;flags<128;flags++){
            s=new Scene(3,7,9);s.target=73;
            s.level=(flags&1)!=0;s.present=(flags&2)!=0;
            if((flags&4)!=0)s.points=List.of();
            if((flags&8)!=0)s.fixed=new Vec3(x,s.eye.y,0);
            if((flags&16)!=0)s.velocity=new Vec3(-2,3,5);
            if((flags&32)!=0)s.velocity=Vec3.ZERO;
            s.targetEye=new Vec3(x,s.eye.y,0);
            s.player=(flags&64)==0;check.run("entity",s,null);
        }
        for(int cursor=0;cursor<4;cursor++)for(int ahead=0;ahead<4;ahead++)
            for(int old=-1;old<4;old++)for(int ticks:new int[]{-1,0,1,2,3,4,Integer.MIN_VALUE,Integer.MAX_VALUE}){
                s=new Scene(14,12,16,4);s.cursor=cursor;s.ahead=ahead;
                s.cached=new Vec3(.5,-.25,.75);s.cacheCursor=old;s.cacheTick=0;s.tick=ticks;
                check.run("cache",s,null);
            }
        for(long seed:new long[]{0x4c4f43414cL,0x484f4c444f5554L}){
            Random gen=new Random(seed);
            for(int i=0;i<4096;i++){
                s=new Scene();int count=gen.nextInt(13)+1;
                for(int j=0;j<count;j++)s.add(new Vec3(gen.nextDouble()*26-13,gen.nextInt(8)-4,gen.nextDouble()*16-8),
                    gen.nextInt(4)==0?Kind.SPECIAL:Kind.BASIC);
                s.position=new Vec3(gen.nextDouble()*8-4,gen.nextDouble()*5-2.5,gen.nextDouble()*8-4);
                s.eye=s.position.add(0,1.4+gen.nextDouble()*.4,0);
                s.cursor=gen.nextInt(count);s.ahead=gen.nextInt(count);
                s.sight=gen.nextInt(3)==0?0:gen.nextInt(64);
                s.cacheCursor=gen.nextInt(count);s.cacheTick=gen.nextInt(10);
                if(gen.nextBoolean())s.cached=new Vec3(1,2,3);
                if(gen.nextInt(12)==0)s.fixed=new Vec3(4,3,2);
                if(gen.nextInt(16)==0){s.target=2;s.present=gen.nextBoolean();}
                check.run(seed==0x4c4f43414cL?"seed":"holdout",s,null);
            }
        }
    }
    static int total,different,outputs,states,events;
    static final Map<String,Integer> groups=new TreeMap<>();
    static Runner original,current;
    static void compare(String label,Scene s,String expected) throws Exception {
        Result a=original.run(s),b=current.run(s);
        if(expected!=null&&!expected.equals(a.value()))throw new AssertionError(label+" "+expected+" vs "+a);
        total++;groups.merge(label,1,Integer::sum);
        if(!a.equals(b)){
            if(!a.value().equals(b.value()))outputs++;
            if(!a.state().equals(b.state()))states++;
            if(!a.events().equals(b.events()))events++;
            if(++different<=4)System.out.println("difference "+label+" "+a+" vs "+b);
        }
    }
    public static void main(String[] args) throws Exception {
        original=new Runner(Path.of(args[0]));current=new Runner(Path.of(args[1]));
        cases(WalkLookaheadProbe::compare);
        System.out.println("groups "+groups);
        if(different!=0)throw new AssertionError("differences "+different+"/"+total+" outcomes="+outputs+" states="+states+" events="+events);
        System.out.println("PASS "+total+" lookahead cases with entity, visibility, distance, cache, invalid input and exception traces");
    }
}
