import java.lang.reflect.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.Path;
import java.security.MessageDigest;
import java.util.*;
import java.util.jar.JarFile;
import kotlin.Pair;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;
import org.objectweb.asm.*;
import org.objectweb.asm.commons.ClassRemapper;
import org.objectweb.asm.commons.Remapper;
import org.objectweb.asm.tree.*;
import static org.objectweb.asm.Opcodes.*;

/**
 * Run the face grid, two-pass aim selection, hit scoring and comparator with
 * real Minecraft vectors and both Direction initializers. Only the input ray
 * results, angular conversion, equipment range and mode are controlled.
 * The cast and emptiness markers run exclusively on the projected classes.
 */
public final class EtherwarpTargetProbe {
    static final String OWNER="me/octo/client/utils/player/llllIllIIlllIllIIlllIllIIIIlIlIIIIIllIIIlIlllIIllIIllllllIlIlllIIIllIlIIlIlIIllIIIIll", HIT="me/octo/client/utils/player/llllIllIIlllIllIIlllIllIIIIlIlIIIIIllIIIlIlllIIllIIllllllIlIlllIIIllIlIIlIlIIllIIIIll$IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI", ORDER="me/octo/client/utils/player/llllIllIIlllIllIIlllIllIIIIlIlIIIIIllIIIlIlllIIllIIllllllIlIlllIIIllIlIIlIlIIllIIIIll$IIlllIlIIIlllllllIIlllllIIIlIIllIIlllIlllllIIlIllllIIlllIIllllIIlIlIllllIllIlllllIlll", SELF="EtherwarpTargetProbe";
    static final String V="Lnet/minecraft/world/phys/Vec3;", OBJ="Ljava/lang/Object;";
    static final BlockPos BLOCK=new BlockPos(-7,38,11);
    static final Vec3 FROM=new Vec3(-6.75,39.625,11.25);
    static final RuntimeException FAULT=new RuntimeException();
    static final List<String> events=new ArrayList<>();
    static final List<Object> hits=new ArrayList<>();
    static Model active;
    static BlockPos target;
    static boolean alternate;
    static double range;
    static int kind,seed,casts,tests,failAt;
    static void check(boolean b,Object why){if(!b)throw new AssertionError(why);}
    public static void event(String op){
        events.add(op);
        if(events.size()==failAt)throw FAULT;
    }
    public static final class Base {}
    public static final class Guard {
        public static Base[] h(){event("guard");return alternate?null:new Base[0];}
    }
    public static final class Timer {}
    public static final class Angles {
        public static final Angles INSTANCE=new Angles();
        public View a(Vec3 from,Vec3 to){
            event("view/"+to);
            return new View((float)(to.x-from.x)*19.25f,(float)(to.y-from.y)*72.75f);
        }
        public View b(float yaw,float pitch){
            event("round/"+yaw+"/"+pitch);return new View(Math.round(yaw),Math.round(pitch));
        }
    }
    public record View(float a,float b){}
    public static final class Vectors {
        public static final Vectors INSTANCE=new Vectors();
        public Vec3 a(float yaw,float pitch){event("unit/"+yaw+"/"+pitch);return new Vec3(yaw,pitch,1);}
    }
    public static void gridStart(double spacing){event("grid/"+spacing);}
    public static double reach(){event("reach");return range;}
    static Object hit(boolean valid,BlockPos block)throws Exception{
        Object h=active.newHit.newInstance(valid,block,null);
        hits.add(h);return h;
    }
    public static Object direct(Vec3 eye,Vec3 end)throws Exception{
        event("ray/"+eye+"/"+end);
        int i=casts++;
        return switch(kind){
            case 0 -> hit(false,target);
            case 1 -> hit((i&1)==0,i%6==0?target:target.above());
            case 2 -> hit(true,target);
            case 3 -> hit(i>=226,target);
            default -> hit((i+seed)%4!=0,(i+seed)%7==2?null:target);
        };
    }
    public static Object test(Vec3 from,float yaw,float pitch,double length)throws Exception{
        check(!(pitch < -90||pitch>90),"pitch");
        event("probe/"+yaw+"/"+pitch+"/"+length);
        int index=tests++;
        return hit(kind==2||(kind!=1&&index%4!=2),index%9==1?target.east():target);
    }
    static final Remapper names=new Remapper(ASM9){
        public String map(String name){
            Class<?> c=switch(name){
                case "me/octo/client/utils/lllIlIIllIlIIIIIllllIllIlllllIlIIIIIIlIlIllIIlIIlllIllIlllllIIIIIIlIIIIIlIllllIlllIll" -> Base.class;
                case "me/octo/client/utils/lIIllIIIlllIIIlIIIIllllllIIlllIIllllIIIllllllllIIlIIIlllIllllIlllIllIIIIIIllIIIlllIlI" -> Timer.class;
                case "me/octo/client/utils/player/IlIllIIllIIIlllIlIIlIlIIIIIIlIIlIIlllIIIlIllIllllIlIIlIIlllIIIllIllIllIIlIIIlllllIllI$llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll" -> Guard.class;
                case "me/octo/client/utils/player/lIlIIIlIlIllllllIllllIIIIllIlllIIllIlllIlIIllIlllllllIllIIIIlIIIIIIIIllllIIIlllIlIlII" -> Angles.class;
                case "me/octo/client/utils/player/lllllIllIlIIllIIlIllllIlIIlIlllllIlIllllIIIlIllIlllllllllIllIIlllIIIIIlIllIIllllIlllI" -> View.class;
                case "me/octo/client/utils/lIIlIIlllIllIlIIIlIlIIlIlIIllllIIIIlIlIllIlllllllIIllIlllIIllIllIlIlIIllIllIlIIllIlII" -> Vectors.class;
                default -> null;
            };
            return c==null?name:c.getName();
        }
        public String mapFieldName(String o,String n,String d){
            if((o.equals("me/octo/client/utils/player/lIlIIIlIlIllllllIllllIIIIllIlllIIllIlllIlIIllIlllllllIllIIIIlIIIIIIIIllllIIIlllIlIlII")||o.equals("me/octo/client/utils/lIIlIIlllIllIlIIIlIlIIlIlIIllllIIIIlIlIllIlllllllIIllIlllIIllIllIlIlIIllIllIlIIllIlII"))&&n.equals("IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI"))return "INSTANCE";
            return n;
        }
    };
    static InsnList marker(String label){
        var code=new InsnList();code.add(new LdcInsnNode(label));
        code.add(new MethodInsnNode(INVOKESTATIC,SELF,"event","(Ljava/lang/String;)V",false));
        return code;
    }
    static void trace(MethodNode m){
        boolean fallback=false,next=false;
        for(AbstractInsnNode n:m.instructions.toArray()){
            if(n instanceof MethodInsnNode call){
                if(call.owner.equals("java/util/Collection")&&call.name.equals("isEmpty"))
                    m.instructions.insertBefore(n,marker("preferred-empty"));
                if(call.owner.equals("java/util/ArrayList")&&call.name.equals("iterator"))fallback=true;
                if(fallback&&call.name.equals("next"))next=true;
                if(next&&call.name.equals("checkNotNullExpressionValue"))
                    m.instructions.insertBefore(n,marker("check-next"));
            }
            if(next&&n instanceof TypeInsnNode cast&&cast.getOpcode()==CHECKCAST&&cast.desc.equals(HIT))
                m.instructions.insertBefore(n,marker("cast-hit"));
        }
        check(fallback&&next,"fallback iterator");
    }
    static void boundary(ClassNode owner,String name,String desc,String fixture,String signature,int...loads){
        MethodVisitor mv=owner.visitMethod(ACC_PUBLIC,name,desc,null,null);
        mv.visitCode();
        for(int i=0;i<loads.length;i+=2)mv.visitVarInsn(loads[i],loads[i+1]);
        mv.visitMethodInsn(INVOKESTATIC,SELF,fixture,signature,false);
        if(signature.endsWith("D"))mv.visitInsn(DRETURN);
        else{mv.visitTypeInsn(CHECKCAST,HIT);mv.visitInsn(ARETURN);}
        mv.visitMaxs(0,0);mv.visitEnd();
    }
    static final class Model extends ClassLoader {
        final Object self;
        final Constructor<?> newHit,newOrder;
        final Method grid,point,find,rank,pick,margin,direction,put,get,
                setPoint,getPoint,setScore,getScore,compare;
        Class<?> install(ClassNode c){
            c.innerClasses.clear();c.nestHostClass=null;c.nestMembers=null;
            ClassWriter writer=new ClassWriter(ClassWriter.COMPUTE_MAXS);
            c.accept(new ClassRemapper(writer,names));
            byte[] data=writer.toByteArray();
            return defineClass(c.name.replace('/','.'),data,0,data.length);
        }
        Model(Path path)throws Exception{
            try(var jar=new JarFile(path.toFile())){
                var math=install(SnowRouteProbe.body(jar,"me/octo/client/utils/IlIIIllIllIIIIIIIIllIIIIIlIlIIIlIllIlllIlIlIlIIIllIlIIIlIIlIlIllIllIIlllIlllIllllIlIl",Set.of("IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl"),"a","(Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;)D"));
                math.getField("IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl").set(null,math.getConstructor().newInstance());
                install(SnowRouteProbe.read(jar,"me/octo/client/utils/player/llllIllIIlllIllIIlllIllIIIIlIlIIIIIllIIIlIlllIIllIIllllllIlIlllIIIllIlIIlIlIIllIIIIll$IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll"));
                install(SnowRouteProbe.read(jar,"me/octo/client/utils/player/llllIllIIlllIllIIlllIllIIIIlIlIIIIIllIIIlIlllIIllIIllllllIlIlllIIIllIlIIlIlIIllIIIIll$llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll"));
                var h=SnowRouteProbe.read(jar,HIT);
                var keep=Set.of("<init>(ZLnet/minecraft/core/BlockPos;Lnet/minecraft/world/level/block/state/BlockState;)V","a(Lnet/minecraft/world/phys/Vec3;)V","a(I)V","e()I","d()Lnet/minecraft/world/phys/Vec3;","a()Z","b()Lnet/minecraft/core/BlockPos;","c()Lnet/minecraft/world/level/block/state/BlockState;");
                h.methods.removeIf(m->!keep.contains(m.name+m.desc));h.fields.removeIf(f->(f.access&ACC_STATIC)!=0);
                check(h.methods.size()==keep.size(),h.methods.size());
                Class<?> hit=install(h);
                newHit=hit.getConstructor(boolean.class,BlockPos.class,BlockState.class);
                setPoint=hit.getMethod("a",Vec3.class);getPoint=hit.getMethod("d");
                setScore=hit.getMethod("a",int.class);getScore=hit.getMethod("e");

                ClassNode c=SnowRouteProbe.body(jar,OWNER,Set.of("IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI","llIllIllIllllllIllIlIIIlIllIIlIlIllIllIllIIIllIIlIlIIIllllllllIllIlllllIlIIlIlIlllllI","llIIlIIIlIlIlIIIllIlIlllllllllIllIlIlIIIlIlIllIllIIIllIIlllllIIllIlIIlIllllIlIllIlllI","IllIlllIlIIlIlIllIlllIlIlIIIIIIIllllllIIIIIllIIIlIlIllllIlllIllIllllIllllIlllllIllIIl","IlIIlllIllIIlIlllIlIIlIIlIIIlllIIIllIlIllllllIlllIIIIIIlIlIIIIllIIlllIIlIlIIIIlllllII"),
                        "g","()Lme/octo/client/utils/lIIllIIIlllIIIlIIIIllllllIIlllIIllllIIIllllllllIIlIIIlllIllllIlllIllIIIIIIllIIIlllIlI;","h","()Lnet/minecraft/core/BlockPos;","a","(Lnet/minecraft/core/BlockPos;)V","b","(Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;","a","(Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/phys/Vec3;D)Lnet/minecraft/world/phys/Vec3;",
                        "b","(Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/phys/Vec3;D)Ljava/util/List;","a","(Lnet/minecraft/core/BlockPos;Lnet/minecraft/core/Direction;DDD)Lnet/minecraft/world/phys/Vec3;","a","(Ljava/util/List;Lnet/minecraft/core/BlockPos;)Lme/octo/client/utils/player/llllIllIIlllIllIIlllIllIIIIlIlIIIIIllIIIlIlllIIllIIllllllIlIlllIIIllIlIIlIlIIllIIIIll$IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI;","a","(Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/core/BlockPos;)D","a","(Lme/octo/client/utils/player/llllIllIIlllIllIIlllIllIIIIlIlIIIIIllIIIlIlllIIllIIllllllIlIlllIIIllIlIIlIlIIllIIIIll;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/core/BlockPos;)D",
                        "m","()[Lkotlin/Pair;","a","(Lnet/minecraft/world/phys/Vec3;DLnet/minecraft/core/BlockPos;FF)Z","b","(Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;)I","a","(Lkotlin/NoWhenBranchMatchedException;)Lkotlin/NoWhenBranchMatchedException;");
                trace(SnowRouteProbe.require(c,"a","(Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/phys/Vec3;D)Lnet/minecraft/world/phys/Vec3;"));
                var start=new InsnList();start.add(new VarInsnNode(DLOAD,3));
                start.add(new MethodInsnNode(INVOKESTATIC,SELF,"gridStart","(D)V",false));
                SnowRouteProbe.require(c,"b","(Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/phys/Vec3;D)Ljava/util/List;").instructions.insert(start);
                boundary(c,"i","()D","reach","()D");
                boundary(c,"a","(Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;)Lme/octo/client/utils/player/llllIllIIlllIllIIlllIllIIIIlIlIIIIIllIIIlIlllIIllIIllllllIlIlllIIIllIlIIlIlIIllIIIIll$IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI;","direct","("+V+V+")"+OBJ,ALOAD,1,ALOAD,2);
                boundary(c,"a","(Lnet/minecraft/world/phys/Vec3;FFD)Lme/octo/client/utils/player/llllIllIIlllIllIIlllIllIIIIlIlIIIIIllIIIlIlllIIllIIllllllIlIlllIIIllIlIIlIlIIllIIIIll$IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI;","test","("+V+"FFD)"+OBJ,ALOAD,1,FLOAD,2,FLOAD,3,DLOAD,4);
                Class<?> type=install(c);
                self=type.getConstructor().newInstance();
                type.getField("IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI").set(null,self);
                type.getField("IlIIlllIllIIlIlllIlIIlIIlIIIlllIIIllIlIllllllIlllIIIIIIlIlIIIIllIIlllIIlIlIIIIlllllII").set(null,new Timer());
                type.getField("llIIlIIIlIlIlIIIllIlIlllllllllIllIlIlIIIlIlIllIllIIIllIIlllllIIllIlIIlIllllIlIllIlllI").set(null,new Pair[]{new Pair<>(0f,0f),new Pair<>(.5f,.5f),new Pair<>(-1f,1.25f)});
                type.getField("IllIlllIlIIlIlIllIlllIlIlIIIIIIIllllllIIIIIllIIIlIlIllllIlllIllIllllIllllIlllllIllIIl").set(null,new Pair[]{new Pair<>(0f,-1f),new Pair<>(1f,.5f)});
                Class<?> order=install(SnowRouteProbe.read(jar,ORDER));
                newOrder=order.getConstructor(BlockPos.class);compare=order.getMethod("compare",Object.class,Object.class);
                grid=type.getDeclaredMethod("b",BlockPos.class,Vec3.class,double.class);
                point=type.getDeclaredMethod("a",BlockPos.class,Direction.class,double.class,double.class,double.class);
                find=type.getDeclaredMethod("b",BlockPos.class,Vec3.class);
                rank=type.getDeclaredMethod("a",List.class,BlockPos.class);
                pick=type.getDeclaredMethod("a",BlockPos.class,Vec3.class,double.class);
                margin=type.getDeclaredMethod("a",Vec3.class,BlockPos.class);
                direction=type.getDeclaredMethod("a",Vec3.class,double.class,BlockPos.class,float.class,float.class);
                put=type.getDeclaredMethod("a",BlockPos.class);get=type.getDeclaredMethod("h");
                for(Method method:List.of(grid,point,find,rank,pick,margin,direction))method.setAccessible(true);
            }
        }
    }
    static final double[] STEPS={2,1,.75,.5,.4,.25,.2,.125};
    static final double[] OFFSETS={0,.1,.239999999,.24,.25,.5,.75,.99,1,1.1,-1,Double.NaN,
            Double.NEGATIVE_INFINITY,Double.POSITIVE_INFINITY,-0.0,Double.MIN_VALUE};
    static final double[] REACH={0,-0.0,-1,1,57,59,Double.NaN,Double.POSITIVE_INFINITY};
    static Object candidate(Model model,Vec3 p,int score)throws Exception{
        Object hit=hit(true,target);
        model.setPoint.invoke(hit,p);model.setScore.invoke(hit,score);
        return hit;
    }
    static Vec3 sample(int s){
        if(s%49==7)return null;
        double x=OFFSETS[s%OFFSETS.length],y=OFFSETS[(s/3)%OFFSETS.length],z=OFFSETS[(s/9)%OFFSETS.length];
        if(s%5==1)y=x;
        return new Vec3(target.getX()+x,target.getY()+y,target.getZ()+z);
    }
    record Snap(String outcome,List<String> log,int rays,int angular,int points,String scores){}
    static Snap run(Model model,int group,int index)throws Exception{
        active=model;seed=index;events.clear();hits.clear();casts=0;tests=0;
        alternate=index%13==2;kind=(index/3)%6;range=REACH[index%REACH.length];
        target=index%7==4?new BlockPos(3000000,-5,-3000000):BLOCK;
        double step=STEPS[(index/7)%STEPS.length];
        Vec3 from=index%15==1?Vec3.ZERO:FROM;
        failAt=index%17==5?1+index%16:-1;
        String outcome;
        int points=0;
        try{
            switch(group){
                case 0 -> {
                    Vec3 p=(Vec3)model.point.invoke(model.self,target,Direction.values()[index%6],
                            OFFSETS[index%16],OFFSETS[(index/7)%16],index%3==0?.05:.5);
                    outcome=p+"/"+model.margin.invoke(model.self,p,target);
                }
                case 1 -> {
                    List<?> samples=(List<?>)model.grid.invoke(model.self,target,from,step);
                    points=samples.size();outcome=samples.toString();
                }
                case 2 -> {
                    Object a=candidate(model,sample(index),index%4);
                    Object b=candidate(model,sample(index+151),index%5-1);
                    if(index%11==0)b=candidate(model,sample(index),index%4);
                    if(index%29==11)model.setScore.invoke(a,Integer.MIN_VALUE);
                    if(index%37==6)b="wrong-type";
                    if(index%73==5)a=null;
                    outcome=String.valueOf(model.compare.invoke(model.newOrder.newInstance(target),a,b));
                }
                case 3 -> {
                    List<Object> inputs=new ArrayList<>();
                    for(int j=0;j<index%9;j++)inputs.add(candidate(model,sample(index+j*17),j%5));
                    if(!inputs.isEmpty()&&index%3==0)inputs.add(inputs.getFirst());
                    Object winner=model.rank.invoke(model.self,inputs,target);
                    outcome="index"+inputs.indexOf(winner);
                }
                case 4 -> outcome=String.valueOf(model.pick.invoke(model.self,target,from,step));
                case 5 -> outcome=String.valueOf(model.direction.invoke(null,from,range,target,22f,
                        new float[]{-135,-90,-45,0,90,179,Float.NaN}[index%7]));
                case 6 -> {
                    // Alternate top-only views with oblique views that also expose two sides.
                    if((index&1)==0&&from!=Vec3.ZERO)from=new Vec3(-6.5,39.625,11.5);
                    target=BLOCK;kind=index%6;
                    outcome=String.valueOf(model.find.invoke(model.self,index%21==3?null:target,index%25==5?null:from));
                }
                case 7 -> {
                    model.put.invoke(model.self,BLOCK);
                    model.put.invoke(model.self,index%5==2?null:target);
                    outcome=String.valueOf(model.get.invoke(model.self)==target);
                }
                default -> throw new AssertionError(group);
            }
        }catch(InvocationTargetException e){
            Throwable t=e.getCause();
            if(t==FAULT)outcome="injected";
            else if(group==2&&(t instanceof NullPointerException||t instanceof ClassCastException))
                outcome=t.getClass().getSimpleName();
            else if((group==6||group==7)&&t instanceof NullPointerException)
                outcome="null/"+t.getMessage()+(group==7?"/"+model.get.invoke(model.self):"");
            else throw e;
        }
        var scores=new StringBuilder();
        for(Object h:hits){
            Object point=model.getPoint.invoke(h);int score=(int)model.getScore.invoke(h);
            if(point!=null||score!=0)scores.append(point).append('/').append(score).append('|');
        }
        return new Snap(outcome,List.copyOf(events),casts,tests,points,scores.toString());
    }
    public record Trace(int cases,int gridPoints,int rays,int angular,int castChecks,int alternateChecks,
                        int selected,int fine,int faults,int exceptional,String sha256){}
    public static Trace aims(Path first,Path second)throws Exception{
        Model original=new Model(first),candidate=second==null?null:new Model(second);
        var md=MessageDigest.getInstance("SHA-256");
        int count=0,grids=0,rays=0,angular=0,checks=0,empty=0,selected=0,fine=0,faults=0,invalid=0;
        int[] sizes={768,512,4096,1024,768,384,54,40};
        for(int group=0;group<sizes.length;group++)for(int index=0;index<sizes[group];index++){
            Snap a=run(original,group,index);
            if(candidate!=null){
                Snap b=run(candidate,group,index);
                if(!a.equals(b)){
                    int i=0;
                    while(i<a.log.size()&&i<b.log.size()&&a.log.get(i).equals(b.log.get(i)))i++;
                    throw new AssertionError("changed "+group+"/"+index+" at "+i+" "+a.log.stream().skip(i).limit(4).toList()
                            +" vs "+b.log.stream().skip(i).limit(4).toList()+" result "+a.outcome.substring(0,Math.min(55,a.outcome.length()))
                            +" vs "+b.outcome.substring(0,Math.min(55,b.outcome.length())));
                }
            }
            count++;grids+=a.points;rays+=a.rays;angular+=a.angular;
            md.update((group+"/"+index+"/"+a+"\n").getBytes(StandardCharsets.UTF_8));
            if(a.outcome.equals("injected"))faults++;
            else if(a.outcome.startsWith("null/")||a.outcome.endsWith("Exception"))invalid++;
            else if((group==4||group==6)&&!a.outcome.equals("null"))selected++;
            if(group==6&&a.log.contains("grid/0.025"))fine++;
            for(String e:a.log){
                if(e.equals("check-next"))checks++;
                if(alternate&&e.equals("preferred-empty"))empty++;
            }
        }
        check(grids>0&&rays>0&&angular>0&&checks>0&&empty>0&&selected>0&&fine>0&&faults>0&&invalid>0,"coverage");
        return new Trace(count,grids,rays,angular,checks,empty,selected,fine,faults,invalid,
                HexFormat.of().formatHex(md.digest()));
    }
    public static void main(String[] args)throws Exception{
        System.out.println("PASS Etherwarp target "+aims(Path.of(args[0]),Path.of(args[1])));
    }
}
