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
 * Keep the WALK arrival predicate, both mathematical projections, the legacy
 * lateral-distance method, the velocity default bridge, XZ bounds and drop check.
 * Isolate world, terrain, collision prediction and player samples in this loader.
 */
public final class WalkArrivalProbe {
    static final String WALK="me/octo/client/IllIllllIlIllIIIlIlIlIllllllllIlIlIIllIIIIIllllIIlllIllIlIlIIIIIlIlllIlllIllIIlllllll", NODE="me/octo/client/utils/player/pathfinder/IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI$IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll", KIND="me/octo/client/utils/player/pathfinder/IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI$llIIlllIIllIlllllllIllIlIIIIllllllIlIlIIllllllIllllIIIIlIIIlllllIlllIlIIlIlIllIIIlIIl";
    static final String MATH="me/octo/client/utils/IlIIIllIllIIIIIIIIllIIIIIlIlIIIlIllIlllIlIlIlIIIllIlIIIlIIlIlIllIllIIlllIlllIllllIlIl", GEOM="me/octo/client/utils/lIllIIlIlIlIlllllIlIIIIlIIlllllllIlllIllIIIlllIIlIIlIllllllllIlIlIlllIlIIIIllIlIIIllI", VIEW="me/octo/client/utils/player/lIlIIIlIlIllllllIllllIIIIllIlllIIllIlllIlIIllIlllllllIllIIIIlIIIIIIIIllllIIIlllIlIlII", VECTOR="me/octo/client/utils/player/lIlIIIlIlIllllllIllllIIIIllIlllIIllIlllIlIIllIlllllllIllIIIIlIIIIIIIIllllIIIlllIlIlII$llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll";
    static final String GATE="me/octo/client/utils/llIIlIllllIllllIlIIIlllIllllIlllIlIllIIIIlIlIlllIIIllIIlllIIllllIlllIIIllIlIIIIIIIlll", FLAG="me/octo/client/utils/lllIlIIllIlIIIIIllllIllIlllllIlIIIIIIlIlIllIIlIIlllIllIlllllIIIIIIlIIIIIlIllllIlllIll", HEADING="me/octo/client/utils/player/lllllIllIlIIllIIlIllllIlIIlIlllllIlIllllIIIlIllIlllllllllIllIIlllIIIIIlIllIIllllIlllI";
    static final String MC="net/minecraft/client/Minecraft", PLAYER="net/minecraft/client/player/LocalPlayer";
    static final String V="Lnet/minecraft/world/phys/Vec3;", B="Lnet/minecraft/core/BlockPos;";
    static final String THREE="("+V+V+V+")D", FOUR="("+V+V+V+V+")Z";
    static final String DEFAULT="(L"+GEOM+";"+V+V+V+"IZDZZDILjava/lang/Object;)Z";
    static final String FULL="("+V+V+V+"IZDZZD)Z";
    static final String ERROR="(Lkotlin/NoWhenBranchMatchedException;)Lkotlin/NoWhenBranchMatchedException;";
    static final String SELF="WalkArrivalProbe";
    static final Map<String,Class<?>> MOCK=Map.of(MC,Client.class,PLAYER,Player.class,NODE,Node.class,
        KIND,Kind.class,VIEW,View.class,VECTOR,Basis.class,GATE,Gate.class,FLAG,Flag.class,HEADING,Yaw.class);
    static final Map<String,String> FIELDS=Map.of("lIlIIllIIIIIIIIlIllIllIllIIIlIlllIlIlIllIlIIlllIllIIIllllllIlIlIIlIIIllIIIlIIlIIIIlll","client","llIllIllIllllllIllIlIIIlIllIIlIlIllIllIllIIIllIIlIlIIIllllllllIllIlllllIlIIlIlIlllllI","route","lIIIIIIlllIlllllIlllIllIIIlIlllIllIlIllIIIlllIlIllIlIllllllIIlIIlIlllIIIlIIIlIIlIlIIl","cursor",
        "IIllllIllllIIIIllIIlIllIIlIllIlIlllIlIlIlIIIllIllIllIllIlIIIlllIlllIlIllllIlIIlIIllll","special","llIIllIIllIlIIlIIllllIlIlIIllIlIIIlIIlIIIIlIIIIllIllllIIlIIlllIllIllIlIllIIlllIlIlIlI","guard");
    static final Remapper TYPES=new Remapper(ASM9) {
        public String map(String name) {
            var type=MOCK.get(name);
            return type==null?name:type.getName().replace('.','/');
        }
        public String mapFieldName(String owner,String name,String type) {
            if (owner.equals(WALK)) return FIELDS.getOrDefault(name,name);
            if (owner.equals(KIND)) {
                if (name.equals("lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII")) return "SECOND";
                if (name.equals("IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl")) return "THIRD";
            }
            if (owner.equals(MATH) && name.equals("lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI")) return "flags";
            if (owner.equals(MATH)||owner.equals(VIEW)||owner.equals(GEOM)) return "INSTANCE";
            return name;
        }
    };
    static final ArrayList<Object> log=new ArrayList<>();
    static Sample sample;
    static int simulations, motions;
    public enum Kind { FIRST, SECOND, THIRD, FOURTH }
    public static final class Node {
        final int id;
        final Vec3 point;
        final Kind kind;
        Node(int i,Vec3 p,Kind k){id=i;point=p;kind=k;}
        public BlockPos a() { log.add("block"+id); return BlockPos.containing(point); }
        public Vec3 b() { log.add("point"+id); return point; }
        public Kind c() { log.add("kind"+id); return kind; }
    }
    public static final class Client { public Player player=new Player(); }
    public static final class Player {
        public Vec3 getDeltaMovement() {
            log.add("velocity"+(++motions));
            return sample.nullVelocity==motions ? null : new Vec3(0.12*motions,-.0625,0.03125);
        }
        public boolean onGround(){ log.add("ground");return sample.ground; }
        public double getY(){ log.add("playerY");return sample.playerY; }
        public float getYRot(){ log.add("yaw");return sample.yaw; }
    }
    public static final class Yaw {
        final float angle;
        Yaw(float angle){this.angle=angle;}
        public float a(){return angle;}
    }
    public static final class View {
        public static final View INSTANCE=new View();
        public Basis d(float yaw){ log.add("basis:"+yaw);return new Basis(yaw); }
        public Yaw a(Vec3 start,Vec3 end) {
            log.add("lateral");
            return new Yaw((float)(Math.toDegrees(Math.atan2(end.z-start.z,end.x-start.x))-90.0));
        }
    }
    public static final class Basis {
        final double angle;
        Basis(float yaw){angle=Math.toRadians(yaw);}
        public Vec3 c(){log.add("c");return new Vec3(Math.cos(angle),0,Math.sin(angle));}
        public Vec3 e(){log.add("e");return new Vec3(-Math.sin(angle),0,Math.cos(angle));}
    }
    public static final class Gate {
        public static int c(){log.add("geometry-mode");return sample.geometryMode;}
    }
    public static final class Flag {
        public static Flag[] f(){return new Flag[0];}
    }
    public static boolean terrain(BlockPos current,BlockPos previous,BlockPos next) {
        log.add(List.of("terrain",current,previous,next));
        return sample.terrain;
    }
    public static boolean recovery(int ticks,int limit,double distance) {
        log.add(List.of("recovery",ticks,limit,distance));
        return sample.recovery;
    }
    public static void projection(Vec3 start,Vec3 end,Vec3 point) {
        log.add(Arrays.asList("projection",start,end,point));
    }
    public static void rectangle(Vec3 a,Vec3 b,Vec3 c,Vec3 p) {
        log.add(Arrays.asList("rectangle",a,b,c,p));
    }
    public static void enter(Vec3 a,Vec3 b,Vec3 velocity,int mask,Object marker) {
        log.add(Arrays.asList("bridge",a,b,velocity,mask,marker));
    }
    public static boolean simulate(Vec3 a,Vec3 b,Vec3 vel,int ticks,boolean x,double margin,boolean y,boolean z,double distance) {
        log.add(Arrays.asList("simulation",a,b,vel,ticks,x,margin,y,z,distance));
        int serial=simulations++;
        if (sample.fail==serial) throw new kotlin.NoWhenBranchMatchedException();
        if (sample.targetSensitive && serial==3)return a==sample.node.point;
        return ((sample.bits>>>serial)&1)!=0;
    }
    static final class Sample {
        final String id;
        final List<Node> nodes;
        final Node node;
        final Vec3 xyz;
        final int cursor;
        int bits, geometryMode=1, fail=-1, nullVelocity;
        boolean special, terrain, recovery, noPlayer, noRoute, noClient, noGuard, targetSensitive, flags;
        boolean ground=true;
        float yaw;
        double playerY;
        Sample(String id,List<Node> nodes,int cursor,Vec3 xyz) {
            this.id=id;this.nodes=nodes;this.cursor=cursor;this.xyz=xyz;
            this.node=nodes.get(Math.max(0,Math.min(cursor,nodes.size()-1)));
            this.playerY=xyz.y;
        }
        List<Node> route() {
            if (noRoute)return null;
            return new AbstractList<>() {
                public int size(){log.add("size");return nodes.size();}
                public Node get(int i){log.add("get"+i);return nodes.get(i);}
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
    static void delegate(ClassNode c,String name,String type,String target,int... loads) {
        MethodVisitor m=c.visitMethod(ACC_PUBLIC,name,type,null,null);
        m.visitCode();int n=1;
        for(int op:loads){m.visitVarInsn(op,n);n+=op==DLOAD?2:1;}
        m.visitMethodInsn(INVOKESTATIC,SELF,target,type,false);
        m.visitInsn(IRETURN);m.visitMaxs(n,n);m.visitEnd();
    }
    static void trace(MethodNode m,String name,String type,int... slots) {
        var code=new InsnList();
        for(int slot:slots)code.add(new VarInsnNode(slot<0?ILOAD:ALOAD,Math.abs(slot)));
        code.add(new MethodInsnNode(INVOKESTATIC,SELF,name,type,false));
        m.instructions.insert(code);
    }
    static ClassNode walk(ClassNode src) {
        ClassNode c=base(src,FIELDS.keySet());
        c.methods.add(require(src,"a","(L"+NODE+";"+V+")Z"));
        c.methods.add(require(src,"l","()[I"));
        c.methods.add(require(src,"a",ERROR));
        c.methods.add(require(src,"a","("+V+V+")Z"));
        c.methods.add(require(src,"c","()D"));
        require(src,"a","("+B+B+B+")Z");require(src,"a","(IID)Z");
        delegate(c,"a","("+B+B+B+")Z","terrain",ALOAD,ALOAD,ALOAD);
        delegate(c,"a","(IID)Z","recovery",ILOAD,ILOAD,DLOAD);
        return c;
    }
    static ClassNode math(ClassNode src) {
        ClassNode c=base(src, Set.of("IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl","lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI"));
        MethodNode projected=require(src,"a",THREE), rectangle=require(src,"a",FOUR);
        trace(projected,"projection","("+V+V+V+")V",1,2,3);
        trace(rectangle,"rectangle","("+V+V+V+V+")V",1,2,3,4);
        c.methods.add(projected);c.methods.add(rectangle);
        c.methods.add(require(src,"b","()[L"+FLAG+";"));
        c.methods.add(require(src,"b","([L"+FLAG+";)V"));
        c.methods.add(require(src,"c",THREE));
        c.methods.add(require(src,"d","(D)D"));
        return c;
    }
    static ClassNode geometry(ClassNode src) {
        ClassNode c=base(src, Set.of("IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI"));
        MethodNode bridge=require(src,"a",DEFAULT);
        trace(bridge,"enter","("+V+V+V+"ILjava/lang/Object;)V",1,2,3,-12,13);
        c.methods.add(bridge);
        c.methods.add(require(src,"a","("+V+V+"D)Z"));
        c.methods.add(require(src,"a",ERROR));
        require(src,"a",FULL);
        delegate(c,"a",FULL,"simulate",ALOAD,ALOAD,ALOAD,ILOAD,ILOAD,DLOAD,ILOAD,ILOAD,DLOAD);
        return c;
    }
    static final class Loader extends ClassLoader {
        Loader(){ super(WalkArrivalProbe.class.getClassLoader()); }
        Class<?> define(ClassNode c) {
            ClassWriter w=new ClassWriter(ClassWriter.COMPUTE_MAXS);
            c.accept(new ClassRemapper(w,TYPES));
            byte[] buf=w.toByteArray();
            return defineClass(c.name.replace('/','.'),buf,0,buf.length);
        }
    }
    record Result(String value, List<Object> trace) {}
    static final class Runner {
        final Object walker;
        final Method test;
        final Field guard, route, client, index, special, flags;
        Runner(Path jar) throws Exception {
            Loader loader=new Loader();
            try(var jf=new JarFile(jar.toFile())){
                Class<?> math=loader.define(math(read(jf,MATH)));
                Class<?> geometry=loader.define(geometry(read(jf,GEOM)));
                Class<?> w=loader.define(walk(read(jf,WALK)));
                math.getField("INSTANCE").set(null,math.getConstructor().newInstance());
                geometry.getField("INSTANCE").set(null,geometry.getConstructor().newInstance());
                flags=math.getField("flags");walker=w.getConstructor().newInstance();
                guard=w.getField("guard");route=w.getField("route");client=w.getField("client");
                index=w.getField("cursor");special=w.getField("special");
                test=w.getDeclaredMethod("a",Node.class,Vec3.class);test.setAccessible(true);
            }
        }
        Result run(Sample x) throws Exception {
            sample=x;
            motions=simulations=0;
            log.clear();
            Client c=new Client();
            if(x.noPlayer)c.player=null;
            client.set(walker,x.noClient?null:c);
            flags.set(null,x.flags?new Flag[1]:null);
            guard.set(null,x.noGuard?null:new int[1]);
            route.set(walker,x.route());index.set(walker,x.cursor);special.set(walker,x.special);
            String result;
            try{ result=test.invoke(walker,x.node,x.xyz).toString(); }
            catch(InvocationTargetException err) {
                Throwable ex=err.getCause();
                if(!(ex instanceof kotlin.NoWhenBranchMatchedException || ex instanceof IndexOutOfBoundsException
                    || ex instanceof NullPointerException)) throw err;
                result=ex.getClass().getName();
            }
            return new Result(result,List.copyOf(log));
        }
    }
    static int sequence, total, different, outcome, thrown;
    static final Map<String,Integer> groups=new TreeMap<>();
    static final Set<String> seenOps=new TreeSet<>();
    static Runner original, current;
    static void trial(Sample x,String expected) throws Exception {
        Result a=original.run(x), b=current.run(x);
        total++;
        if(!a.value.equals("true")&&!a.value.equals("false"))thrown++;
        if(expected!=null&&!a.value.equals(expected))throw new AssertionError("reference "+x.id+" expected "+expected+" got "+a);
        if(!a.equals(b)) {
            boolean actual=!a.value.equals(b.value);
            if(actual)outcome++;
            if(different<4||x.id.startsWith("anchor-")) {
                System.out.println("difference "+x.id+" reference "+a.value+" rebuilt "+b.value);
                int n=Math.min(a.trace.size(),b.trace.size()),i=0;
                while(i<n && Objects.equals(a.trace.get(i),b.trace.get(i)))i++;
                if(i<n)System.out.println("first effect "+i+" "+a.trace.get(i)+" vs "+b.trace.get(i));
            }
            different++;
        }
        for(Object evt:a.trace)if(evt instanceof List<?> t)seenOps.add(String.valueOf(t.get(0)));
        groups.merge(x.id.split("-")[0],1,Integer::sum);
    }
    static Node n(int i,double x,double y,double z,Kind kind){return new Node(i,new Vec3(x,y,z),kind);}
    static List<Node> line(){
        return List.of(n(0,0,64,0,Kind.FIRST),n(1,1,64,0,Kind.FIRST),n(2,2,64,0,Kind.FIRST));
    }
    @FunctionalInterface interface Check {
        void test(Sample sample,String expected) throws Exception;
    }
    static void controls(Check check) throws Exception {
        Sample x=new Sample("anchor-reverse",line(),0,new Vec3(2.25,64,0));
        x.bits=7;x.targetSensitive=true;
        check.test(x,"false");
        x=new Sample("anchor-passed",line().subList(0,2),1,new Vec3(2.25,64,0));
        check.test(x,"true");
        x=new Sample("anchor-air",List.of(n(0,-2,65,-1,Kind.FIRST),n(1,0,65,-1,Kind.FIRST),
            n(2,1.5,65,-1,Kind.FIRST)),2,new Vec3(0,64,0));
        x.ground=false;
        check.test(x,"true");
        x=new Sample("anchor-guard",line(),0,Vec3.ZERO);x.noClient=x.noGuard=true;check.test(x,"false");
        x=new Sample("anchor-client",line(),0,Vec3.ZERO);x.noPlayer=true;check.test(x,"false");
        x=new Sample("anchor-route",line(),0,Vec3.ZERO);x.noRoute=true;check.test(x,"false");
        for(int i=1;i<=2;i++){
            x=new Sample("anchor-velocity"+i,line(),0,Vec3.ZERO);x.nullVelocity=i;
            check.test(x,"java.lang.NullPointerException");
        }
        for(int i=0;i<4;i++){
            x=new Sample("throw-"+i,line(),0,Vec3.ZERO);
            x.fail=i;x.bits=15;
            check.test(x,"kotlin.NoWhenBranchMatchedException");
        }
    }
    static void thresholdCases(Check check) throws Exception {
        // A single first node suppresses reverse shortcuts, segment projection and the drop rule.
        // Reach the final half-open interval on each axis with exactly representable positions.
        for(int axis=0;axis<2;axis++) for(double edge:new double[]{-.5,.5}) {
            for(double coordinate:new double[]{Math.nextDown(edge),edge,Math.nextUp(edge)}) {
                Sample one=new Sample("interval-"+axis+"-"+Double.toHexString(coordinate),
                    List.of(n(0,0,0,0,Kind.FIRST)),0,new Vec3(axis==0?coordinate:0,0,axis==1?coordinate:0));
                check.test(one,Boolean.toString(coordinate>=-.5 && coordinate<.5));
            }
        }
        for(Kind kind:Kind.values())for(double radius:new double[]{.5,.7,.8,1,1.5,2})
        for(int axis=0;axis<2;axis++)for(int polarity:new int[]{1,-1})
        for(double delta:new double[]{Math.nextDown(radius),radius,Math.nextUp(radius)})
        for(boolean ground:new boolean[]{false,true})for(int i=0;i<3;i++){
            List<Node> route=new ArrayList<>(line());
            route.set(i,n(i,0,0,0,kind));
            Sample s=new Sample("edge-"+(++sequence),route,i,new Vec3(axis==0?polarity*delta:0,0,axis==1?polarity*delta:0));
            s.playerY=0;s.ground=ground;s.special=true;s.bits=3;
            check.test(s,null);
        }
        for(double limit:new double[]{.5,-.5,.51,-.51,-6,-2,0})for(double y:new double[]{Math.nextDown(limit),limit,Math.nextUp(limit)})
        for(boolean ground:new boolean[]{false,true})for(boolean blocked:new boolean[]{false,true})
        for(boolean recovery:new boolean[]{false,true})for(Kind kind:Kind.values()) for(double x:new double[]{0,.5,1.5}) {
            List<Node> nodes=List.of(n(0,-4,1,0,Kind.FIRST),n(1,0,4,0,Kind.FIRST),n(2,x,y,0,kind));
            Sample s=new Sample("height-"+(++sequence),nodes,2,Vec3.ZERO);
            s.ground=ground;s.terrain=blocked;s.recovery=recovery;
            check.test(s,null);
        }
        for(int index:new int[]{-2,-1,0,1,Integer.MIN_VALUE,Integer.MAX_VALUE}){
            Sample x=new Sample("cursor-"+index,line(),index,new Vec3(3,64,0));check.test(x,null);
        }
    }
    static void randomCases(Check check,long seed,int count) throws Exception {
        Random rng=new Random(seed);
        for(int i=0;i<count;i++) {
            int len=1+rng.nextInt(6),idx=rng.nextInt(len);
            List<Node> nodes=new ArrayList<>();
            for(int j=0;j<len;j++)nodes.add(n(j,rng.nextInt(16)/4.0-2,rng.nextInt(12)-5,
                rng.nextInt(20)/4.0-2,Kind.values()[rng.nextInt(4)]));
            Vec3 q=nodes.get(idx).point.add((rng.nextDouble()-.5)*4.4,(rng.nextDouble()-.5)*14,(rng.nextDouble()-.5)*4.4);
            Sample s=new Sample("seed"+seed+"-"+i,nodes,idx,q);
            s.yaw=rng.nextInt(721)-360;s.bits=rng.nextInt(16);s.ground=rng.nextBoolean();
            s.recovery=rng.nextBoolean();s.special=rng.nextBoolean();s.terrain=rng.nextBoolean();
            s.geometryMode=i%19==0?0:1;s.flags=i%23==0;s.playerY+=rng.nextDouble()-.5;
            s.nullVelocity=i%811==0?2:0;
            check.test(s,null);
        }
    }
    static void cases(Check check) throws Exception {
        sequence=0;
        controls(check);
        thresholdCases(check);
        randomCases(check,0x4c4f43414cL,4096);
        randomCases(check,0x484f4c444f5554L,4096);
    }
    public static void main(String[] args) throws Exception {
        original=new Runner(Path.of(args[0]));current=new Runner(Path.of(args[1]));
        cases(WalkArrivalProbe::trial);
        if(!seenOps.containsAll(Set.of("terrain","recovery","simulation","bridge","projection","rectangle")))
            throw new AssertionError("unexercised branch "+seenOps);
        System.out.println("groups "+groups+" reference exceptions "+thrown+" trace markers "+seenOps);
        if(different!=0)throw new AssertionError("differences "+different+"/"+total+" including "+outcome+" outcomes");
        System.out.println("PASS "+total+" WALK arrival comparisons including masks, projections, height edges and effects");
    }
}
