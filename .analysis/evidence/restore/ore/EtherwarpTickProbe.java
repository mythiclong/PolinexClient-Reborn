import java.lang.reflect.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.Path;
import java.security.MessageDigest;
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
 * Replay tick sequences, including the default-mask dispatcher and the real
 * constructor, progress reset, key selection, distance and failure getter.
 * External timers, player, target resolution, compatibility hooks and the
 * downstream action/motion methods provide observations at the boundary.
 */
public final class EtherwarpTickProbe {
    static final String G="me/octo/client/llIlIlIIlIIlIlIllIIIIIIIIlIIIIlIIlIIllllllIIIllIIllllIlIlllIIIIllIIIIlllllIlIIllllIIl", MATH="me/octo/client/utils/IlIIIllIllIIIIIIIIllIIIIIlIlIIIlIllIlllIlIlIlIIIllIlIIIlIIlIlIllIllIIlllIlllIllllIlIl";
    static final BlockPos TARGET=new BlockPos(-9,42,11), OTHER=TARGET.above();
    static final Vec3 EYE=new Vec3(0,1.62,0), AIM=new Vec3(-8.5,43,11.5);
    static final RuntimeException FAULT=new RuntimeException();
    static final List<String> events=new ArrayList<>();
    static Object receiver;
    static BlockPos target,previous;
    static Vec3 current,fresh;
    static int[] guard;
    static int timerCount,checks,visibility;
    static long[] age;
    static boolean reference,override,swim,ground,hasItem,near,shifted,hit,use,advance,clear;
    static double angle;
    static String fault;
    static final Client client=new Client();
    static void check(boolean value,Object why){if(!value)throw new AssertionError(why);}
    static void event(String value){
        events.add(value);
        if(value.equals(fault))throw FAULT;
    }
    public static class Base {
        public Client a(){event("client");return client;}
        public static Base[] f(){event("base");return clear?null:new Base[0];}
        public boolean a(BlockPos b){check(b==target,b);event("hit");return hit;}
        public boolean i(){event("use");return use;}
        public void n(){event("failure");}
        public void a(BlockPos b,Vec3 v,boolean jump,boolean crosshair,boolean valid){
            check(b==target,b);event("aim:"+v+":"+(v==fresh)+":"+jump+":"+crosshair+":"+valid);
        }
        public void a(BlockPos b,Vec3 v,boolean jump){
            check(b==target&&v==current,b);event("noaim:"+jump);
        }
    }
    public static final class Actor {
        public boolean isVisuallySwimming(){event("swim");return swim;}
        public boolean onGround(){event("ground");return ground;}
    }
    public static final class Client {public Actor player;}
    public static final class Timer {
        int id;
        public Timer(){id=timerCount++;event("new:"+id);}
        Timer(int id){this.id=id;}
        public boolean a(Number value){
            boolean result=age[id]>=value.longValue();
            event("elapsed:"+id+":"+value.getClass().getSimpleName()+":"+value+":"+result);
            if(id==1&&advance)age[id]++;
            return result;
        }
        public void f(){event("reset:"+id);age[id]=0;}
        public String toString(){return "timer"+id;}
    }
    public static final class Guard {
        public static int[] l(){event("guard");return guard;}
        public static void b(int[] v){event("set:"+v.length);guard=v;}
    }
    public static final class Player {
        public static final Player INSTANCE=new Player();
        public static Vec3 w(){event("position");return current;}
        public boolean b(int slot){event("select:"+slot);return slot!=0;}
    }
    public static final class Items {
        public static final Items INSTANCE=new Items();
        public Slot n(){event("item");return hasItem?new Slot():null;}
    }
    public static final class Slot {public int b(){event("slot");return 6;}}
    public static final class Planner {
        public static final Planner INSTANCE=new Planner();
        final Timer timer=new Timer(10);
        public BlockPos h(){event("previous");return previous;}
        public Timer g(){event("clock");return timer;}
        public void a(BlockPos p){check(p==target,p);event("remember");previous=p;}
        public Vec3 k(){event("eye");return EYE;}
        public boolean a(BlockPos p,Vec3 eye,Vec3 aim){
            check(p==target&&eye==EYE,p);event("visible:"+aim+":"+(aim==fresh));
            return (visibility&(1<<checks++))!=0;
        }
        public Vec3 b(BlockPos p,Vec3 eye){check(p==target&&eye==EYE,p);event("find");return fresh;}
        public boolean a(BlockPos p,Vec3 v,double x,double z){
            check(p==target&&current==v,p);event("displaced:"+x+":"+z);return shifted;
        }
        public static boolean b(Planner planner,BlockPos p,Vec3 v,double r,int mask,Object marker){
            check(planner==INSTANCE&&p==target&&current==v,p);
            event("near:"+r+":"+mask+":"+marker);return near;
        }
    }
    public static final class Rays {
        public static final Rays INSTANCE=new Rays();
        public List<BlockPos> a(double a,double b){event("rays:"+a+":"+b);return List.of(OTHER);}
    }
    public static final class Rotation {
        public static final Rotation INSTANCE=new Rotation();
        public void h(){event("stop");}
        public double c(Vec3 v){event("angle:"+v);return angle;}
    }
    public static final class Keys {
        public static final Keys INSTANCE=new Keys();
        public void p(){event("release");}
        public void a(String key,boolean down){event(key+":"+down);}
    }
    public static final class Policy {
        public static boolean shouldUseReferenceSemantics(){event("policy");return reference;}
    }
    public static final class Hooks {
        public static void before(Object o,Object p){check(o==receiver&&p==target,"before");event("before");}
        public static boolean after(Object o,Object p,boolean result){
            check(o==receiver&&p==target,"after");event("after:"+result);return override!=result;
        }
        public static void onInternalReset(Object o){check(o==receiver,"reset");event("internal");}
    }
    static final Remapper names=new Remapper(ASM9){
        public String map(String s){
            Class<?> c=switch(s){
                case "me/octo/client/utils/lllIlIIllIlIIIIIllllIllIlllllIlIIIIIIlIlIllIIlIIlllIllIlllllIIIIIIlIIIIIlIllllIlllIll" -> Base.class;
                case "me/octo/client/utils/lIIllIIIlllIIIlIIIIllllllIIlllIIllllIIIllllllllIIlIIIlllIllllIlllIllIIIIIIllIIIlllIlI" -> Timer.class;
                case "me/octo/client/IllIllllIlIllIIIlIlIlIllllllllIlIlIIllIIIIIllllIIlllIllIlIlIIIIIlIlllIlllIllIIlllllll" -> Guard.class;
                case "me/octo/client/utils/player/IllIIlIIIIlIIIlIlIlllllIIIIlllllIlIllIllIIllIIlllIllllIIIlIIIllIIlIIIIllIlIlIIIlllIll" -> Player.class;
                case "me/octo/client/utils/player/IlIllIIllIIIlllIlIIlIlIIIIIIlIIlIIlllIIIlIllIllllIlIIlIIlllIIIllIllIllIIlIIIlllllIllI" -> Items.class;
                case "me/octo/client/utils/player/IlIllIIllIIIlllIlIIlIlIIIIIIlIIlIIlllIIIlIllIllllIlIIlIIlllIIIllIllIllIIlIIIlllllIllI$llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll" -> Slot.class;
                case "me/octo/client/utils/player/llllIllIIlllIllIIlllIllIIIIlIlIIIIIllIIIlIlllIIllIIllllllIlIlllIIIllIlIIlIlIIllIIIIll" -> Planner.class;
                case "me/octo/client/utils/lIllIIlIlIlIlllllIlIIIIlIIlllllllIlllIllIIIlllIIlIIlIllllllllIlIlIlllIlIIIIllIlIIIllI" -> Rays.class;
                case "me/octo/client/utils/player/lllIlIIllIlIIIIIllllIllIlllllIlIIIIIIlIlIllIIlIIlllIllIlllllIIIIIIlIIIIIlIllllIlllIll" -> Rotation.class;
                case "me/octo/client/utils/player/llIIlllIIllIlllllllIllIlIIIIllllllIlIlIIllllllIllllIIIIlIIIlllllIlllIlIIlIlIllIIIlIIl" -> Keys.class;
                case "me/octo/client/utils/player/etherwarp/PolinexGlaciteTunnelEtherwarpCompatibility" -> Policy.class;
                case "me/octo/client/utils/player/etherwarp/PolinexEtherwarpStateGuard" -> Hooks.class;
                case "net/minecraft/client/Minecraft" -> Client.class;
                case "net/minecraft/client/player/LocalPlayer" -> Actor.class;
                default -> null;
            };
            return c==null?s:c.getName();
        }
        public String mapFieldName(String owner,String name,String descriptor){
            if(!owner.equals(G)&&name.equals("IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI"))return "INSTANCE";
            return name;
        }
    };
    static final class Model extends ClassLoader {
        final Class<?> type;
        final Method tick,defaults,failed;
        final List<Field> fields;
        Class<?> put(ClassNode c){
            ClassWriter writer=new ClassWriter(ClassWriter.COMPUTE_MAXS);
            c.accept(new ClassRemapper(writer,names));
            byte[] bytes=writer.toByteArray();
            return defineClass(c.name.replace('/','.'),bytes,0,bytes.length);
        }
        Model(Path path)throws Exception{
            try(var jar=new JarFile(path.toFile())){
                var math=put(SnowRouteProbe.body(jar,MATH,Set.of("IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl"),"a","(Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;)D"));
                math.getField("IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl").set(null,math.getConstructor().newInstance());
                ClassNode c=SnowRouteProbe.read(jar,G);
                var keep=Set.of("<init>()V","a(Lnet/minecraft/core/BlockPos;Ljava/lang/Integer;)Z","a(Lme/octo/client/llIlIlIIlIIlIlIllIIIIIIIIlIIIIlIIlIIllllllIIIllIIllllIlIlllIIIIllIIIIlllllIlIIllllIIl;Lnet/minecraft/core/BlockPos;Ljava/lang/Integer;ILjava/lang/Object;)Z","polinex$etherwarpTickOriginal(Lnet/minecraft/core/BlockPos;Ljava/lang/Integer;)Z","h()Z",
                        "o()V","l()V","m()V","g()Z");
                c.methods.removeIf(m->!keep.contains(m.name+m.desc));
                check(c.methods.size()==keep.size(),c.methods.size());
                c.fields.removeIf(f->(f.access&ACC_STATIC)!=0);
                c.innerClasses.clear();c.nestMembers=null;c.interfaces.clear();
                type=put(c);
            }
            tick=type.getDeclaredMethod("a",BlockPos.class,Integer.class);
            defaults=type.getDeclaredMethod("a",type,BlockPos.class,Integer.class,int.class,Object.class);
            failed=type.getDeclaredMethod("g");
            fields=Arrays.stream(type.getDeclaredFields()).sorted(Comparator.comparing(Field::getName)).toList();
            fields.forEach(f->f.setAccessible(true));
            type.getDeclaredMethod("o");
        }
        void seed(String name,Object value)throws Exception{
            Field f=type.getDeclaredField(name);f.setAccessible(true);f.set(receiver,value);
        }
        String state(boolean constructor)throws Exception{
            List<String> data=new ArrayList<>();
            for(Field f:fields)if(constructor||!Modifier.isFinal(f.getModifiers()))data.add(String.valueOf(f.get(receiver)));
            return data+"/"+failed.invoke(receiver)+"/"+Arrays.toString(age)+"/"+previous+"/"+Arrays.toString(guard);
        }
    }
    static final String[] FAIL_AT={"before","position","previous","slot","jump:true","eye","find",
            "ground","stop","hit","failure","base","after:false","internal"};
    static final double[] DISTANCES={0,.04,Math.nextUp(.04),.5,Math.nextUp(.5),1,Math.nextUp(1.),Double.NaN};
    static final double[] ANGLES={-.01,-0.,0,1.9999,2,Math.nextUp(2.),Double.NaN,Double.POSITIVE_INFINITY};
    static final long[] DELAYS={100,2000,400,900,0,0,0,400,4000,30000,100};
    static final int COUNT=2048;
    record Snap(String outcome,List<String> calls,String fields){}
    static List<Snap> run(Model m,int seed)throws Exception{
        Random random=new Random(7513L*seed+173);
        List<Snap> result=new ArrayList<>();
        events.clear();timerCount=0;fault=null;age=new long[11];
        previous=seed%3==0?null:new BlockPos(-9,42,11);
        guard=seed%9==0?null:new int[]{9};
        reference=(seed&1)==1;override=seed%5==1;
        receiver=m.type.getConstructor().newInstance();
        check(timerCount==10,timerCount);
        result.add(new Snap("ctor",List.copyOf(events),m.state(true)));
        // Non-default fixture values make resets and preservation observable.
        if(seed%3!=0)m.seed("IlllIIllIlIllIIllIIIIlIlIllIlIIlllIIIIlIIIIIIIIIIlIlIIlllIllIlIlIlIllIIllIIlIIlIllllI",Vec3.ZERO);
        m.seed("lIlllllIIIIlllllIlIIIIIIIllllIlIllIllIIlIIIIIIIIIlIlIIIlIIlIlIIIlIlllIllIIllIllIllllI",Vec3.ZERO);
        m.seed("IIllIlIlIIIIIIIIIlIlIlIIllllIIlllIlllIlIIIlIllIIIIIlllIIIlllIIIIllIlIlllIlIIllIIIlIlI",seed%2==0);
        m.seed("lIIIllIlIIIlllIIllIIlllIIIlIIIllIIlIlllllllllIIIIIIllllllIllIllIIlIIIIIllIIIllIIIIlIl",new ArrayList<>(List.of(EYE)));
        m.seed("IllIllIIllIIIIlIIlIlIIlIllIIIlIIlllIlIllIIlIlIIlllllIIIlIlIlIllIIIIIIlIlIIIIlllIllllI",7);
        m.seed("lIlIIIIIlIlIIIllIIIIlIlIllllllllllIIIIIIIIIIllIIlIlIIIlllIllIIlIIIlllIlIlIlIlllllIlII",AIM);
        m.seed("llIlllIlIIllIlIllIIIIIIlllllIlIlIllIlIllIIIlIIIIIlIllIlIllIIIlllIllIlIIIllIllIIlIlllI",1.75);
        m.seed("lIIIIIlIlIIIIIIlIIlIIIlIlIIIllIlIIlIlIlllIllIllIIIlIlIllIlIlIlIIIIIIIIIllIIIlIIIIllII",EYE);
        m.seed("lIllllIIIIIIlIlIIlIIlIlIllIIIlllllIlllIIIIlIlllIIIlIIlIIllllIllllIllIlIIllIlIllIIIlII",13);
        m.seed("IIIllIIlIIlllllIlIlIIIIllIIIIlIlIlllIlIlIlIlIIlIIIlIIllIllIIIIIllllllIlIlIIIIIIIlllll",3);
        m.seed("lIIlIIIIIIIIIIlIlllIlIlIIlllIlIllIIIIIlllIlIlIlllIIIlIlllllllllllllllllllIIIllIIIlIIl",true);
        m.seed("IIllIIllIllIIlIlIlIllIlIIlIIlIIlIIIIIlIIIIIllIllIIIIIllllIIIlIIllllIIIIllIIllIllIllll",2);
        for(int t=0;t<4;t++){
            events.clear();checks=0;
            int k=seed+t;
            target=t==3&&seed%41==0?null:t==3&&seed%3==0?OTHER:TARGET;
            client.player=k%8==0?null:new Actor();
            swim=random.nextBoolean();ground=random.nextBoolean();hasItem=k%5!=0;
            int mask=t==0?-1:(k%4);
            Integer slot=k%3==1?null:Integer.valueOf(k%9);
            current=new Vec3(DISTANCES[(seed+3*t)%8],0,0);
            fresh=t==0||random.nextBoolean()?new Vec3(AIM.x,AIM.y,AIM.z):null;
            visibility=random.nextInt(4);
            angle=ANGLES[(seed+5*t)%8];
            near=random.nextInt(6)==0;shifted=random.nextBoolean();
            hit=random.nextBoolean();use=random.nextBoolean();
            advance=random.nextBoolean();clear=random.nextInt(8)==0;
            for(int i=0;i<age.length;i++)age[i]=Math.max(0,DELAYS[i]+random.nextInt(3)-1);
            if(t==0&&seed%3!=0)age[10]=99;
            if(t==1&&seed%2==0)age[10]=0;
            fault=t==2&&seed%4==1?FAIL_AT[seed/4%FAIL_AT.length]:null;
            String outcome;
            try{
                Object r=mask<0?m.tick.invoke(receiver,target,slot):
                        m.defaults.invoke(null,receiver,target,slot,mask,new Object());
                outcome=String.valueOf(r);
            }catch(InvocationTargetException e){
                Throwable cause=e.getCause();
                if(cause==FAULT)outcome="fault:"+fault;
                else if(target==null&&cause instanceof NullPointerException&&cause.getMessage().contains("pos"))
                    outcome="null:"+cause.getMessage();
                else throw e;
            }
            result.add(new Snap(outcome,List.copyOf(events),m.state(false)));
        }
        return result;
    }
    public record Trace(int cases,int reached,int shifted,int use,int failures,int stale,int held,int retryReads,
                        int faults,int exceptions,String sha256){}
    public static Trace ticks(Path first,Path second)throws Exception{
        Model original=new Model(first),candidate=second==null?null:new Model(second);
        MessageDigest digest=MessageDigest.getInstance("SHA-256");
        int reached=0,displaced=0,used=0,failures=0,stale=0,held=0,retry=0,faults=0,exceptions=0;
        for(int seed=0;seed<COUNT;seed++){
            List<Snap> a=run(original,seed),b=candidate==null?a:run(candidate,seed);
            for(int i=0;i<a.size();i++){
                Snap s=a.get(i);
                if(!s.equals(b.get(i)))throw new AssertionError("changed "+seed+"/"+i+" "+s+" vs "+b.get(i));
                digest.update((seed+"/"+i+"/"+s+"\n").getBytes(StandardCharsets.UTF_8));
                var calls=s.calls;
                if(s.outcome.equals("true"))reached++;
                if(calls.contains("displaced:1.0:1.1")&&calls.contains("release")&&!calls.contains("hit"))displaced++;
                if(calls.contains("use"))used++;
                if(calls.contains("failure"))failures++;
                if(calls.stream().anyMatch(l->l.startsWith("elapsed:7:")&&l.endsWith(":false")))stale++;
                if(!calls.contains("find")&&calls.stream().anyMatch(l->l.startsWith("visible:")))held++;
                if(calls.stream().filter(l->l.startsWith("elapsed:1:")).count()==2)retry++;
                if(s.outcome.startsWith("fault:"))faults++;
                if(s.outcome.startsWith("null:"))exceptions++;
            }
        }
        check(displaced>0&&failures>0&&used>0&&stale>0&&held>0&&retry>0&&faults>0&&exceptions>0,"branch coverage");
        return new Trace(COUNT*4,reached,displaced,used,failures,stale,held,retry,faults,exceptions,
                HexFormat.of().formatHex(digest.digest()));
    }
    public static void main(String[] args)throws Exception{
        System.out.println("PASS Etherwarp tick "+ticks(Path.of(args[0]),Path.of(args[1])));
    }
}
