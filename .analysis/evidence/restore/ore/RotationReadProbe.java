import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Field;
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
 * Exercise rotation setters, frame decisions and step calculation from each input archive.
 * A test-only callback runs a real stop or setter immediately AFTER a selected field read.
 * The value already on the operand stack stays there. Compare ordinary runs with an
 * independent loader that has no read callbacks.
 */
public final class RotationReadProbe extends ClassLoader {
    static final String C="me/octo/client/",U=C+"utils/",P=U+"player/",PF=P+"pathfinder/";
    static final String CTRL=PF+"llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll", V="Lnet/minecraft/world/phys/Vec3;", R=P+"lllllIllIlIIllIIlIllllIlIIlIlllllIlIllllIIIlIllIlllllllllIllIIlllIIIIIlIllIIllllIlllI",Y="L"+R+";";
    static final String ANGLES=P+"lIlIIIlIlIllllllIllllIIIIllIlllIIllIlllIlIIllIlllllllIllIIIIlIIIIIIIIllllIIIlllIlIlII", MATH=U+"IlIIIllIllIIIIIIIIllIIIIIlIlIIIlIllIlllIlIlIlIIIllIlIIIlIIlIlIllIllIIlllIlllIllllIlIl", FRAME=C+"events/impl/IIllIlllIIIIIllllIlllIIllIIIlIIllIIllIIlIllIIllIIIlIllIIlIIIIIlIIIIlIlIIIIIIlIlllIllI";
    static final String ACTIVE="lIlIIllIIIIIIIIlIllIllIllIIIlIlllIlIlIllIlIIlllIllIIIllllllIlIlIIlIIIllIIIlIIlIIIIlll",POINT="IlIIlllIllIIlIlllIlIIlIIlIIIlllIIIllIlIllllllIlllIIIIIIlIlIIIIllIIlllIIlIlIIIIlllllII",FIXED="llIllIllIllllllIllIlIIIlIllIIlIlIllIllIllIIIllIIlIlIIIllllllllIllIlllllIlIIlIlIlllllI",BASE="lllIlIIIIIllIIIIlllIlllIIIlllIllllIIIlIIlIlIIlllIIIIIlIllIlIlIlllIlIIlllIIlIlIIlllIlI",SPEED="IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll",FLAT="lIIIIIIlllIlllllIlllIllIIIlIlllIllIlIllIIIlllIlIllIlIllllllIIlIIlIlllIIIlIIIlIIlIlIIl",BEGIN="lIIlIlIlIllIlIIIlllIllllIllIIlllllIlIlIIlIIlIIlIIlllIlllIIllIIlllIIIIIlIIIIIlIlllllIl",PERIOD="lIlIIIlIlIllllIlIIllIIllIIIIllllIIlIIlllIlIIIlIIlIIIlllIlIllIIlIllllIIIlIlIllIIllIlll";
    static final String STEP="a("+V+"FF)"+Y,EVENT="a(L"+FRAME+";)V",AIM="a("+V+")V",SET="a("+Y+")V",FLATTEN="a("+V+"Z)V";
    static final String ONE="IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI",HELPER="IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl";
    static final Vec3 ORIGIN=new Vec3(0,64,0),EAST=new Vec3(1,64,0),WEST=new Vec3(-1,64,0);
    static void check(boolean ok,Object why){if(!ok)throw new AssertionError(why);}
    enum Entry { STEP,EVENT,AIM,SET,FLATTEN,STOP }
    enum Interrupt { NONE,CANCEL,RETARGET,ANGLE }
    static final class Scene {
        Entry entry;
        int mode,guard,fail;
        boolean active=true,flat,busy,allow=true,missing,absent;
        float yaw,pitch,toYaw=100,toPitch=25,speed=1;
        long elapsed=150;
        Vec3 point=EAST;
        Interrupt interrupt=Interrupt.NONE;
        String when="point";
        Scene(Entry e,int mode){entry=e;this.mode=mode;}
    }
    static final class Failure extends RuntimeException {}
    static final Failure INJECTED=new Failure();
    static final long NOW=100000;
    static Scene s;
    static RotationReadProbe current;
    static Client game;
    static List<String> trace,reads;
    static boolean nested,switched;
    static void log(String action){
        trace.add(action);
        if(trace.size()==s.fail)throw INJECTED;
    }
    public static class Event {}
    public static class Guard {
        public static int j(){log("guard");return s.guard;}
    }
    public static class Clock {public static long currentTimeMillis(){log("time");return NOW;}}
    public static class Gate {public static boolean j(){log("busy");return s.busy;}}
    public static class Activity {
        public static final Last IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI=new Last();
    }
    public static class Last {public long a(){log("last");return NOW-s.elapsed;}}
    public static class Sensor {
        public static final Sensor IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI=new Sensor();
        public static Vec3 u(){log("eye");return ORIGIN;}
        public StrafeProbe.Angle o(){log("initial");return new StrafeProbe.Angle(game.player.yaw,game.player.pitch);}
    }
    public static class Timer {
        final String label;
        Timer(String id){label=id;}
        public boolean a(Number n){log(label+"?"+n);return s.allow;}
        public void f(){log(label+".reset");}
    }
    public static class Player {
        float yaw=s.yaw,pitch=s.pitch;
        public float getYRot(){log("yaw");return yaw;}
        public float getXRot(){log("pitch");return pitch;}
        public void setYRot(float v){log("yaw="+Float.toHexString(v));yaw=v;}
        public void setXRot(float v){log("pitch="+Float.toHexString(v));pitch=v;}
    }
    public static class Client {public Player player=s.missing?null:new Player();}
    public static class Access {public Client a(){log("client");return game;}}
    static final Map<String,Class<?>> TYPES=Map.ofEntries(
        Map.entry("net/minecraft/client/Minecraft",Client.class),Map.entry("net/minecraft/client/player/LocalPlayer",Player.class),
        Map.entry(FRAME,Event.class),Map.entry(U+"lIIllIIIlllIIIlIIIIllllllIIlllIIllllIIIllllllllIIlIIIlllIllllIlllIllIIIIIIllIIIlllIlI",Timer.class),Map.entry("java/lang/System",Clock.class),
        Map.entry(P+"lllIlIIIIllIIIlIllIllIlIIlIllIIlIlllIIlllIlIllIllIllIIIlllIIlIIIlIIIlIllIlllIIllIIIlI",Gate.class),Map.entry(P+"llIlllIlIIIIlIlIIIIlIIIlIIIIIIlIlIIIIlIllIllllllIlIIlIIIlllIIlllIIllIIIIllIllllIlIIII",Activity.class),Map.entry(P+"llIlllIlIIIIlIlIIIIlIIIlIIIIIIlIlIIIIlIllIllllllIlIIlIIIlllIIlllIIllIIIIllIllllIlIIII$llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll",Last.class),
        Map.entry(P+"IllIIlIIIIlIIIlIlIlllllIIIIlllllIlIllIllIIllIIlllIllllIIIlIIIllIIlIIIIllIlIlIIIlllIll",Sensor.class),Map.entry(PF+"IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI$llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll",Guard.class),Map.entry(R,StrafeProbe.Angle.class));
    static final Remapper MAP=new Remapper(ASM9){
        @Override public String map(String name){
            Class<?> t=TYPES.get(name);
            return t==null?name:Type.getInternalName(t);
        }
    };
    static final Map<String,String> TRACKED=Map.of(ACTIVE,"active",POINT,"point",FIXED,"angle");
    public static void afterRead(String label)throws Throwable {
        if(nested)return;
        reads.add(label);
        if(switched || s.interrupt==Interrupt.NONE || !s.when.equals(label))return;
        switched=true;nested=true;log("interrupt="+s.interrupt);
        try{
            switch(s.interrupt){
                case CANCEL -> current.stop.invoke(current.owner);
                case RETARGET -> current.aim.invoke(current.owner,WEST);
                case ANGLE -> current.set.invoke(current.owner,new StrafeProbe.Angle(-88,-28));
                default -> throw new AssertionError(s.interrupt);
            }
        }catch(InvocationTargetException ex){throw ex.getCause();}
        finally{nested=false;}
    }
    final boolean observing;
    Class<?> select(JarFile jar,String name,Set<String> fields,Class<?> parent,String... parts)throws Exception{
        var src=WalkArrivalProbe.read(jar,name);
        var dst=WalkArrivalProbe.base(src,fields);
        dst.superName=Type.getInternalName(parent);
        for(var i:dst.methods.getFirst().instructions)if(i instanceof MethodInsnNode m)m.owner=dst.superName;
        for(String spec:parts){
            int at=spec.indexOf('(');
            MethodNode method=WalkArrivalProbe.require(src,spec.substring(0,at),spec.substring(at));
            if(observing&&name.equals(CTRL)){
                for(AbstractInsnNode ins:method.instructions.toArray()){
                    if(ins instanceof FieldInsnNode f&&f.getOpcode()==GETSTATIC&&f.owner.equals(CTRL)&&TRACKED.containsKey(f.name)){
                        var callback=new InsnList();
                        callback.add(new LdcInsnNode(TRACKED.get(f.name)));
                        callback.add(new MethodInsnNode(INVOKESTATIC,"RotationReadProbe","afterRead","(Ljava/lang/String;)V",false));
                        method.instructions.insert(ins,callback);
                    }
                }
            }
            dst.methods.add(method);
        }
        var out=new ClassWriter(ClassWriter.COMPUTE_MAXS);
        dst.accept(new ClassRemapper(out,MAP));
        byte[] bytes=out.toByteArray();
        Class<?> loaded=defineClass(name.replace('/','.'),bytes,0,bytes.length);
        if(!name.equals(CTRL))loaded.getField(fields.iterator().next()).set(null,loaded.getConstructor().newInstance());
        return loaded;
    }
    static Method method(Class<?> owner,String spec){
        int at=spec.indexOf('(');
        String desc=MAP.mapMethodDesc(spec.substring(at));
        for(Method m:owner.getDeclaredMethods()){
            if(spec.substring(0,at).equals(m.getName())&&desc.equals(Type.getMethodDescriptor(m))){
                m.setAccessible(true);return m;
            }
        }
        throw new AssertionError(spec);
    }
    final Object owner;
    final Method event,step,aim,set,flatten,stop;
    final Field active,point,angle,start,flat,speed;
    RotationReadProbe(Path jar,boolean observe)throws Exception{
        super(RotationReadProbe.class.getClassLoader());
        observing=observe;
        try(var input=new JarFile(jar.toFile())){
            select(input,MATH,Set.of(HELPER),Object.class,"a(FFF)F","a(FF)F");
            select(input,ANGLES,Set.of(ONE),Object.class,"a("+V+V+")"+Y,"a("+Y+Y+")"+Y,"a(D)F","c(F)F");
            Class<?> c=select(input,CTRL,Set.of(ACTIVE,POINT,FIXED,SPEED,BASE,FLAT,BEGIN,PERIOD),Access.class,
                    STEP,EVENT,AIM,SET,FLATTEN,"j()V","g()F","b(F)F","a("+Y+"FF)"+Y);
            owner=c.getConstructor().newInstance();
            event=method(c,EVENT);step=method(c,STEP);aim=method(c,AIM);set=method(c,SET);
            flatten=method(c,FLATTEN);stop=method(c,"j()V");
            active=c.getField(ACTIVE);point=c.getField(POINT);angle=c.getField(FIXED);
            start=c.getField(BASE);flat=c.getField(FLAT);speed=c.getField(SPEED);
            c.getField(BEGIN).set(null,new Timer("begin"));c.getField(PERIOD).set(null,new Timer("period"));
        }
    }
    static String value(Object input){
        if(input==null)return "-";
        var r=(StrafeProbe.Angle)input;
        return Float.toHexString(r.a())+"/"+Float.toHexString(r.b());
    }
    record Output(String step,String view,boolean active,boolean flat,String point,String fixed,String initial,List<String> calls,String fault){}
    record Result(Output output,List<String> reads,boolean switched){}
    Result run(Scene input)throws Exception{
        current=this;s=input;game=new Client();trace=new ArrayList<>();reads=new ArrayList<>();
        nested=switched=false;
        active.setBoolean(null,s.active);flat.setBoolean(null,s.flat);speed.setFloat(null,s.speed);
        point.set(null,(s.mode&1)!=0?s.point:null);
        angle.set(null,(s.mode&2)!=0?new StrafeProbe.Angle(s.toYaw,s.toPitch):null);
        start.set(null,new StrafeProbe.Angle(5,-3));
        Object delta=null;
        String fault="";
        try{
            switch(s.entry){
                case STEP -> delta=step.invoke(owner,ORIGIN,s.yaw,s.pitch);
                case EVENT -> event.invoke(owner,s.absent?null:new Event());
                case AIM -> aim.invoke(owner,s.absent?null:WEST);
                case SET -> set.invoke(owner,s.absent?null:new StrafeProbe.Angle(-80,32));
                case FLATTEN -> flatten.invoke(owner,s.absent?null:WEST,!s.flat);
                case STOP -> stop.invoke(owner);
            }
        }catch(InvocationTargetException ex){
            Throwable e=ex.getCause();
            if(e==INJECTED)fault="injected";
            else if(e instanceof NullPointerException&&(s.missing||s.absent||s.guard!=0||switched)){
                String text=String.valueOf(e.getMessage());
                fault=text.contains("parameter ")?"null:"+text.substring(text.lastIndexOf("parameter ")):"null";
            }else throw ex;
        }
        String view=game.player==null?"absent":Float.toHexString(game.player.yaw)+"/"+Float.toHexString(game.player.pitch);
        return new Result(new Output(value(delta),view,active.getBoolean(null),flat.getBoolean(null),String.valueOf(point.get(null)),
                value(angle.get(null)),value(start.get(null)),List.copyOf(trace),fault),List.copyOf(reads),switched);
    }

    public record Trace(int cases,String sha256,int unobserved,int interruptions,int moves,int cancels,
                        int retained,int injected,int invalid,int alternateNulls){}
    static final class Matrix {
        final RotationReadProbe base,other,plain,plainOther;
        final MessageDigest digest=MessageDigest.getInstance("SHA-256");
        int cases,unobserved,interruptions,moves,cancels,retained,injected,invalid,alternateNulls;
        int outputChanges,readChanges,badNulls;
        Map<String,Integer> diff=new TreeMap<>();
        Matrix(Path ref,Path rebuilt)throws Exception{
            base=new RotationReadProbe(ref,true);
            plain=new RotationReadProbe(ref,false);
            other=rebuilt==null?null:new RotationReadProbe(rebuilt,true);
            plainOther=rebuilt==null?null:new RotationReadProbe(rebuilt,false);
        }
        Result sample(String label,Scene t)throws Exception{
            Result r=base.run(t);
            for(String f:TRACKED.values())check(Collections.frequency(r.reads,f)<=1,r);
            Output out=r.output;
            if(t.interrupt==Interrupt.NONE){
                check(plain.run(t).output.equals(out),r);unobserved++;
            }
            if(r.switched)interruptions++;
            if(out.calls.stream().anyMatch(x->x.startsWith("yaw=")))moves++;
            if(r.switched&&t.interrupt==Interrupt.CANCEL)cancels++;
            if(r.switched&&t.when.equals("angle")&&!out.step.equals("-"))retained++;
            if(out.fault.equals("injected"))injected++;
            else if(!out.fault.isEmpty()){
                if(t.absent||t.missing)invalid++;
                else if(t.guard!=0&&t.entry==Entry.EVENT&&t.active)alternateNulls++;
                else throw new AssertionError(r);
            }
            cases++;
            digest.update((cases+"|"+label+"|"+r+"\n").getBytes(StandardCharsets.UTF_8));
            if(other!=null){
                Result got=other.run(t);
                if(t.interrupt==Interrupt.NONE)check(plainOther.run(t).output.equals(got.output),got);
                if(!out.equals(got.output))outputChanges++;
                if(!r.reads.equals(got.reads))readChanges++;
                if(out.fault.isEmpty()&&got.output.fault.startsWith("null"))badNulls++;
                if(!r.equals(got)&&diff.merge(label,1,Integer::sum)==1){
                    System.out.println("first "+label+" "+t.entry+" "+t.interrupt+" "+t.when+" expected="+r+" actual="+got);
                }
            }
            return r;
        }
        void controls()throws Exception{
            Scene t=new Scene(Entry.STEP,1);
            Result before=sample("direct",t);
            check(!before.output.step.equals("-")&&before.reads.equals(List.of("point")),before);
            t.interrupt=Interrupt.CANCEL;
            var after=sample("cancel",t);
            check(after.switched&&!after.output.active&&after.output.point.equals("null")&&after.output.step.equals(before.output.step),after);
            t=new Scene(Entry.STEP,2);t.toYaw=-100;
            before=sample("fallback",t);
            t.when="angle";t.interrupt=Interrupt.RETARGET;
            after=sample("fallback-switch",t);
            check(after.switched && after.output.fixed.equals("-")&&!after.output.step.equals("-")
                    // Retargeting also resets the starting rotation, so the step magnitude can change.
                    &&before.output.step.startsWith("-0x")&&after.output.step.startsWith("-0x"),after);
            for(Entry entry:Entry.values())for(int state=0;state<4;state++)for(boolean flat:new boolean[]{true,false}){
                var q=new Scene(entry,state);q.flat=flat;q.yaw=34;q.pitch=-17;
                var r=sample("base",q);
                if(entry==Entry.STOP)check(!r.output.active&&!r.output.flat&&r.output.point.equals("null"),r);
                if(entry==Entry.SET)check(r.output.flat==flat&&r.output.point.equals("null")&&
                        r.output.calls.contains("initial")==((state&2)==0),r);
                if(entry==Entry.AIM||entry==Entry.FLATTEN)
                    check(r.output.flat==(entry==Entry.FLATTEN&&!flat)&&r.output.fixed.equals("-")&&
                            r.output.calls.contains("initial")==((state&1)==0),r);
                int steps=r.output.calls.size();
                for(int i=1;i<=steps;i++){
                    q.fail=i;
                    var injected=sample("fault",q);
                    check(injected.output.fault.equals("injected")&&injected.output.calls.size()==i,injected);
                }
            }
            for(Entry entry:new Entry[]{Entry.EVENT,Entry.AIM,Entry.SET,Entry.FLATTEN}){
                var absent=new Scene(entry,0);absent.absent=true;
                var r=sample("null-argument",absent);
                check(r.output.fault.startsWith("null:"),r);
            }
            t=new Scene(Entry.EVENT,1);t.missing=true;
            check(sample("missing-player",t).output.fault.equals("null"),"player check");
        }
        void frames()throws Exception{
            for(int mode=0;mode<4;mode++)for(int flags=0;flags<16;flags++)
                for(long elapsed:new long[]{Long.MIN_VALUE,0,1,149,150,151,Long.MAX_VALUE}){
                    Scene t=new Scene(Entry.EVENT,mode);
                    t.active=(flags&1)!=0;t.allow=(flags&2)!=0;t.busy=(flags&4)!=0;t.flat=(flags&8)!=0;
                    t.elapsed=elapsed;
                    var r=sample("timer",t);
                    boolean go=t.active&&!t.busy&&elapsed>=150L&&t.allow;
                    check(r.output.calls.contains("period.reset")==go,r);
                    if(go&&mode==0)check(!r.output.active,r);
                    if(!go)check(r.output.active==t.active,r);
                }
            for(Entry entry:Entry.values())for(int state=0;state<4;state++)
                for(int guard:new int[]{-1,1,109})for(boolean enabled:new boolean[]{false,true}){
                    Scene t=new Scene(entry,state);t.guard=guard;t.active=enabled;
                    var r=sample("alternate",t);
                    check(r.output.fault.equals("null")==(entry==Entry.EVENT&&enabled),r);
                }
        }
        void interactions()throws Exception{
            for(Entry entry:Entry.values())for(int mode=0;mode<4;mode++)
                for(String when:List.of("active","point","angle"))
                    for(Interrupt action:List.of(Interrupt.CANCEL,Interrupt.RETARGET,Interrupt.ANGLE))
                        for(int flags=0;flags<8;flags++){
                            Scene t=new Scene(entry,mode);t.when=when;t.interrupt=action;
                            t.yaw=(flags&1)!=0?0:139;t.pitch=(flags&1)!=0?21:-60;
                            t.active=(flags&2)!=0;t.flat=(flags&4)!=0;
                            Result r=sample("interleaving",t);check(r.output.fault.isEmpty(),r);
                        }
            for(float f:new float[]{-180,-90,-35.000004f,-35,-34.999996f,-0f,0f,39.999996f,40,40.000004f,180,Float.NaN})
                for(float speed:new float[]{-1,0,1,2,10,Float.NaN})
                    for(float yaw:new float[]{-359.9f,-180,-.1f,0,.1f,180,359.9f})
                        for(boolean flat:new boolean[]{false,true}){
                            Scene t=new Scene(Entry.STEP,2);
                            t.yaw=yaw;t.toYaw=0;t.toPitch=f;t.speed=speed;t.flat=flat;sample("limits",t);
                        }
            var random=new SplittableRandom(0x54bd879190fc6ebfL);
            for(int i=0;i<4096;i++){
                Scene t=new Scene((i&1)==0?Entry.EVENT:Entry.STEP,1+random.nextInt(2));
                t.point=new Vec3(random.nextDouble(-30,30),random.nextDouble(30,95),random.nextDouble(-30,30));
                t.flat=random.nextBoolean();t.speed=(float)random.nextDouble(0,15);
                t.yaw=(float)random.nextDouble(-720,720);t.pitch=(float)random.nextDouble(-90,90);
                t.toPitch=(float)random.nextDouble(-90,90);t.toYaw=(float)random.nextDouble(-720,720);
                if(i%4<2){
                    t.when=t.mode==1?"point":"angle";
                    t.interrupt=Interrupt.values()[random.nextInt(1,4)];
                }
                sample("holdout",t);
            }
        }
        Trace all()throws Exception{
            controls();frames();interactions();
            var result=new Trace(cases,HexFormat.of().formatHex(digest.digest()),unobserved,interruptions,moves,
                    cancels,retained,injected,invalid,alternateNulls);
            System.out.println(result+" differences="+diff+" outputChanges="+outputChanges+
                    " readChanges="+readChanges+" unexpectedNulls="+badNulls);
            check(diff.isEmpty(),diff);
            return result;
        }
    }
    public static Trace compare(Path ref,Path rebuilt)throws Exception{return new Matrix(ref,rebuilt).all();}
    public static void main(String... args)throws Exception{
        var trace=compare(Path.of(args[0]),Path.of(args[1]));
        System.out.println("PASS "+trace.cases+" rotation frame and target read cases");
    }
}
