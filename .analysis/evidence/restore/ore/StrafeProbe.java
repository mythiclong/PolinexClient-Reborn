import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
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

/**
 * Compare movement dispatch and Ghost's direct pursuit of a visible target.
 * Each loader executes its own position lookup, angle math, eight directions,
 * movement bridge, stop logic and key assignment. All keys are memory objects.
 */
public final class StrafeProbe extends ClassLoader {
    static final String C="me/octo/client/",U=C+"utils/",P=U+"player/",PF=P+"pathfinder/";
    static final String G=C+"llllIIIIlllIlllllIllIIlIIIIIIllllIllIllIlIlIlIIIIlIlIllIllIIIIIllllIlIllllIIlIIllIlIl",K=P+"llIIlllIIllIlllllllIllIlIIIIllllllIlIlIIllllllIllllIIIIlIIIlllllIlllIlIIlIlIllIIIlIIl",D=PF+"IIlllIlIIIlllllllIIlllllIIIlIIllIIlllIlllllIIlIllllIIlllIIllllIIlIlIllllIllIlllllIlll",A=P+"lIlIIIlIlIllllllIllllIIIIllIlllIIllIlllIlIIllIlllllllIllIIIIlIIIIIIIIllllIIIlllIlIlII",POS=P+"IIlllIlIIIlllllllIIlllllIIIlIIllIIlllIlllllIIlIllllIIlllIIllllIIlIlIllllIllIlllllIlll",R=P+"lllllIllIlIIllIIlIllllIlIIlIlllllIlIllllIIIlIllIlllllllllIllIIlllIIIIIlIllIIllllIlllI";
    static final String V="Lnet/minecraft/world/phys/Vec3;",Y="L"+R+";",B="IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI";
    static final String MC="net/minecraft/client/",E="net/minecraft/world/entity/";
    static final String SET="a(Ljava/lang/String;Z)V",POINT="a("+V+"Z)V";
    static final String MASK="a(L"+K+";"+V+"ZILjava/lang/Object;)V";
    static final String DIRECT="a(L"+E+"LivingEntity;D)V";
    static final String IDENTITY="a(Lkotlin/NoWhenBranchMatchedException;)Lkotlin/NoWhenBranchMatchedException;";
    static final String STOP="IIIlIIllIIlIlIlIlllIIIIlIlIIIIlIllllllIIlllIllIlllIlIllIIllllIIIllllIIlIlIllIIIIllIll",MARGIN="lIIIIIIIllIllIlIIIlllIlIIlIIllIllllIlIlIIlIIllIIllIIIlIIlllIlIIIIIlllllIllllllIIlIllI",ROUTE="IllllIIIIIllllIllIllIIIllllIlIIlIIIllIllIlIIlIllIIllllIIIlIIllllIllllIIlIlllIllIIlllI";
    static final String[] LABELS={"forward","backward","right","left","jump","sneak","sprint","attack","use"};

    enum Entry { KEY,CLEAR,MOVE,DEFAULT,CHASE,STOP }
    static class Scene {
        Entry entry;
        String name;
        int initial,mask,missing=-1,gate,macro,fail;
        boolean value,noOptions,idle,noTarget,readBack;
        double distance=5,limit=3.4,margin=1.5;
        Vec3 point=new Vec3(1,64,0);
        float yaw;
        Scene(Entry e){entry=e;}
    }
    static void require(boolean ok,Object what){if(!ok)throw new AssertionError(what);}
    static Scene s;
    static int bits,gates,checks;
    static List<String> events;
    static final class Failure extends RuntimeException {}
    static final Failure INJECTED=new Failure();
    static void log(String msg){
        events.add(msg);
        if(events.size()==s.fail)throw INJECTED;
    }
    public static class State {}
    public static class Guard {
        public static State[] h(){
            log("keys?");
            return (s.gate&(1<<gates++))==0?new State[0]:null;
        }
        public static String d(){
            log("macro?");
            return (s.macro&(1<<checks++))==0?"on":null;
        }
    }
    public static class Bounds {public static int k(){return 111;}}
    public static class Client {
        public Options options;
        public Client(){if(!s.noOptions)options=new Options();}
    }
    public static class Access {
        public Client a(){log("client");return new Client();}
    }
    public static class Key {
        final int at;
        Key(int n){at=n;}
        public boolean isDown(){log("read="+LABELS[at]);return (bits&(1<<at))!=0;}
        public void setDown(boolean value) {
            log(LABELS[at]+"="+value);
            bits=value ? bits|1<<at : bits&~(1<<at);
        }
    }
    public static class Options {
        static Key key(int n){return s.missing==n?null:new Key(n);}
        public Key keyUp=key(0),keyDown=key(1),keyRight=key(2),keyLeft=key(3),keyJump=key(4),
                keyShift=key(5),keySprint=key(6),keyAttack=key(7),keyUse=key(8);
    }
    public static class Entity {
        public double getX(){log("x");return s.point.x;}
        public double getY(){log("y");return s.point.y;}
        public double getZ(){log("z");return s.point.z;}
    }
    public static class Target extends Entity {}
    public static class Angle {
        final float yaw,pitch;
        public Angle(float y,float p){yaw=y;pitch=p;}
        public float a(){return yaw;}
        public float b(){return pitch;}
        public static String h(){return "normal";}
    }
    public static class Player {
        public static final Player IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI=new Player();
        public static Vec3 u(){log("origin");return new Vec3(0,65.625,0);}
        public Angle o(){log("look");return new Angle(s.yaw,0);}
    }
    public static class Route {
        public boolean a(){log("idle?");return s.idle;}
        public void v(){log("stop-route");}
        public void b(boolean value){log("mode="+value);}
    }
    public static class View {
        public static final View IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI=new View();
        public void j(){log("stop-view");}
    }
    public static class Motion {
        public static final Motion IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI=new Motion();
        public void h(){log("reset");}
    }
    static final Map<String,Class<?>> TYPES=Map.ofEntries(
        Map.entry(MC+"Minecraft",Client.class),Map.entry(MC+"Options",Options.class),
        Map.entry(MC+"KeyMapping",Key.class),Map.entry(E+"Entity",Entity.class),
        Map.entry(E+"LivingEntity",Target.class),Map.entry(R,Angle.class),Map.entry(P+"IllIIlIIIIlIIIlIlIlllllIIIIlllllIlIllIllIIllIIlllIllllIIIlIIIllIIlIIIIllIlIlIIIlllIll",Player.class),
        Map.entry(U+"lllIlIIllIlIIIIIllllIllIlllllIlIIIIIIlIlIllIIlIIlllIllIlllllIIIIIIlIIIIIlIllllIlllIll",State.class),Map.entry(P+"IlIllIIllIIIlllIlIIlIlIIIIIIlIIlIIlllIIIlIllIllllIlIIlIIlllIIIllIllIllIIlIIIlllllIllI$llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll",Guard.class),
        Map.entry(PF+"IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI$llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll",Bounds.class),Map.entry(G+"$llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll",Guard.class),
        Map.entry(C+"IIIIIllIIlIIlllIIllllllIllIlIlIllllllllIIIIlIlIIIIlIlIlIlIllIlIIIIIIlllIIIIllIlllIlll",Route.class),Map.entry(PF+"llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll",View.class),Map.entry(P+"lIIlIIlllIllIlIIIlIlIIlIlIIllllIIIIlIlIllIlllllllIIllIlllIIllIllIlIlIIllIllIlIIllIlII",Motion.class));
    static final Remapper MAP=new Remapper(Opcodes.ASM9) {
        @Override public String map(String name){
            Class<?> t=TYPES.get(name);
            return t==null?name:Type.getInternalName(t);
        }
    };
    Class<?> loadParts(JarFile jar,String name,Set<String> fields,Class<?> parent,String... parts)throws Exception{
        var src=WalkArrivalProbe.read(jar,name);
        var dst=WalkArrivalProbe.base(src,fields);
        dst.superName=Type.getInternalName(parent);
        for(var i:dst.methods.getFirst().instructions)if(i instanceof MethodInsnNode m)m.owner=dst.superName;
        for(String spec:parts){
            int at=spec.indexOf('(');
            dst.methods.add(WalkArrivalProbe.require(src,spec.substring(0,at),spec.substring(at)));
        }
        var w=new ClassWriter(ClassWriter.COMPUTE_MAXS);
        dst.accept(new ClassRemapper(w,MAP));
        byte[] b=w.toByteArray();
        Class<?> type=defineClass(name.replace('/','.'),b,0,b.length);
        if(fields.contains(B))type.getField(B).set(null,type.getConstructor().newInstance());
        return type;
    }
    static Method method(Class<?> type,String sig){
        int pos=sig.indexOf('(');
        String desc=MAP.mapMethodDesc(sig.substring(pos));
        for(Method m:type.getDeclaredMethods()){
            if(m.getName().equals(sig.substring(0,pos)) && Type.getMethodDescriptor(m).equals(desc)){
                m.setAccessible(true);return m;
            }
        }
        throw new AssertionError(sig);
    }
    final Object ghost,keys;
    final Method set,clear,move,bridge,chase,stop,read;
    final java.lang.reflect.Field limit,margin;
    StrafeProbe(Path input)throws Exception{
        super(StrafeProbe.class.getClassLoader());
        try(var jar=new JarFile(input.toFile())){
            loadParts(jar,A,Set.of(B),Object.class,"a("+V+V+")"+Y,"a("+V+")"+Y,"a("+Y+Y+")"+Y,"a(D)F","c(F)F");
            loadParts(jar,POS,Set.of(),Object.class,"a(L"+E+"Entity;)"+V);
            loadParts(jar,D,Set.of(B),Object.class,"a("+V+")Ljava/util/ArrayList;","g()Ljava/util/List;");
            Class<?> control=loadParts(jar,K,Set.of(B),Access.class,SET,POINT,MASK,"a(Ljava/lang/String;)Z","p()V","a(L"+MC+"KeyMapping;Z)V");
            keys=control.getField(B).get(null);
            read=method(control,"a(Ljava/lang/String;)Z");
            set=method(control,SET);clear=method(control,"p()V");move=method(control,POINT);bridge=method(control,MASK);
            Class<?> macro=loadParts(jar,G,Set.of(STOP,MARGIN,ROUTE),Object.class,DIRECT,"bm()V","bl()V",IDENTITY);
            ghost=macro.getConstructor().newInstance();
            macro.getField(ROUTE).set(null,new Route());
            limit=macro.getField(STOP);margin=macro.getField(MARGIN);
            chase=method(macro,DIRECT);stop=method(macro,"bm()V");
        }
    }
    record Result(int bits,List<String> events,String fault){}
    Result run(Scene input)throws Exception{
        s=input;bits=input.initial;gates=checks=0;events=new ArrayList<>();
        limit.setDouble(ghost,input.limit);margin.setDouble(ghost,input.margin);
        String fault="";
        try {
            switch(input.entry){
                case KEY -> {
                    set.invoke(keys,input.name,input.value);
                    if(input.readBack)events.add("held="+read.invoke(keys,input.name));
                }
                case CLEAR -> clear.invoke(keys);
                case MOVE -> move.invoke(keys,input.point,input.value);
                case DEFAULT -> bridge.invoke(null,keys,input.point,input.value,input.mask,null);
                case STOP -> stop.invoke(ghost);
                case CHASE -> chase.invoke(ghost,input.noTarget?null:new Target(),input.distance);
            }
        } catch(InvocationTargetException x){
            Throwable cause=x.getCause();
            if(cause==INJECTED)fault="injected";
            else if(cause instanceof NullPointerException &&
                    ((s.entry==Entry.KEY && s.name==null) || s.missing!=-1 || s.noTarget || s.point==null)){
                String msg=String.valueOf(cause.getMessage());
                fault="null:"+(msg.contains("parameter ")?msg.substring(msg.lastIndexOf("parameter ")):msg);
            }else throw x;
        }
        return new Result(bits,List.copyOf(events),fault);
    }

    public record Trace(int cases,String sha256,int named,int chases,int stops,int left,int sprint,
                        int movement,int injected,int nullChecks,int alternatives) {}
    static final class Matrix {
        final StrafeProbe base,other;
        final MessageDigest digest=MessageDigest.getInstance("SHA-256");
        final Map<String,Integer> differences=new TreeMap<>();
        int cases,named,chases,stops,left,sprint,movement,injected,nullChecks,alternatives;
        Matrix(Path ref,Path against)throws Exception{
            base=new StrafeProbe(ref);other=against==null?null:new StrafeProbe(against);
        }
        Result sample(String group,Scene scene)throws Exception {
            Result expected=base.run(scene);
            cases++;
            if(scene.entry==Entry.KEY)named++;
            if(scene.entry==Entry.CHASE)chases++;
            if(scene.gate!=0 || scene.macro!=0)alternatives++;
            if(expected.events.contains("stop-route"))stops++;
            if(expected.events.contains("left=true"))left++;
            if(expected.events.contains("sprint=true"))sprint++;
            if(expected.events.contains("look"))movement++;
            if(expected.fault.equals("injected"))injected++;
            if(expected.fault.startsWith("null:"))nullChecks++;
            digest.update((cases+"|"+group+"|"+scene.entry+"|"+scene.initial+"|"+expected+"\n")
                    .getBytes(StandardCharsets.UTF_8));
            if(other!=null){
                Result candidate=other.run(scene);
                if(!expected.equals(candidate) && differences.merge(group,1,Integer::sum)==1){
                    System.out.println("first "+group+" "+scene.entry+" "+scene.name+" expected="+expected+" actual="+candidate);
                }
            }
            return expected;
        }
        void keys()throws Exception {
            for(int at=0;at<LABELS.length;at++){
                String label=LABELS[at];
                char[] chars=label.toCharArray();chars[0]++;chars[1]-=31;
                String collision=new String(chars);
                require(collision.hashCode()==label.hashCode()&&!collision.equals(label),collision);
                for(int initial=0;initial<512;initial++)for(boolean down:new boolean[]{true,false}){
                    var edit=new Scene(Entry.KEY);edit.name=label;edit.initial=initial;edit.value=down;edit.readBack=true;
                    Result r=sample("named",edit);
                    int goal=down?initial|(1<<at):initial&~(1<<at);
                    require(r.bits==goal&&r.fault.isEmpty()&&r.events.contains("held="+down),r);
                    if(initial%17==0){
                        edit.name=collision;
                        r=sample("collision",edit);
                        require(r.bits==initial&&!r.events.contains("held=true")&&r.events.size()==5,r);
                    }
                }
                for(int mode=0;mode<4;mode++){
                    Scene t=new Scene(Entry.KEY);t.name=label;t.value=true;t.missing=at;
                    t.gate=mode&1;t.noOptions=(mode&2)!=0;
                    Result r=sample("absent-key",t);
                    require(r.bits==0&&(r.fault.startsWith("null:")== (mode==0)),r);
                }
            }
            for(String key:new String[]{"Left","l"," forward","left ",null,"","north","alt","向左"}){
                Scene t=new Scene(Entry.KEY);t.name=key;t.initial=8;
                var r=sample("unknown",t);
                require(r.bits==8 && r.fault.isEmpty()==(key!=null),r);
            }
            for(int initial=0;initial<512;initial++){
                Scene t=new Scene(Entry.CLEAR);t.initial=initial;
                var r=sample("release",t);
                require(r.bits==(initial&~15)&&r.events.equals(List.of("keys?","client","forward=false",
                        "backward=false","right=false","left=false")),r);
            }
        }
        void directions()throws Exception {
            Vec3[] arc={new Vec3(0,64,1),new Vec3(-1,64,1),new Vec3(-1,64,0),new Vec3(-1,64,-1),
                    new Vec3(0,64,-1),new Vec3(1,64,-1),new Vec3(1,64,0),new Vec3(1,64,1)};
            int[] expect={1,5,4,6,2,10,8,9};
            for(int i=0;i<8;i++)for(int initial=0;initial<16;initial++)for(boolean sneak:new boolean[]{false,true}){
                Scene t=new Scene(Entry.MOVE);t.initial=initial;t.point=arc[i];t.value=sneak;
                var r=sample("octant",t);
                require(r.bits==(expect[i]|(sneak?32:0))&&r.fault.isEmpty(),r);
            }
            for(int x=-24;x<=24;x++)for(float yaw:new float[]{x*22.5f,Math.nextUp(x*22.5f),Math.nextDown(x*22.5f)})
                for(int mask:new int[]{0,1,2,3,-1,0x40000002})for(int start:new int[]{0,15,511}){
                    Scene t=new Scene(Entry.DEFAULT);
                    t.initial=start;t.point=arc[Math.floorMod(x,8)];t.mask=mask;t.value=true;t.yaw=yaw;
                    var r=sample("default",t);
                    require((r.bits&15)!=0&&r.fault.isEmpty()&&((r.bits&32)!=0)==((start&32)!=0||(mask&2)==0),r);
                }
            for(int stage=0;stage<128;stage++)for(int mask=0;mask<4;mask++){
                Scene t=new Scene(Entry.DEFAULT);t.value=true;t.point=arc[7];t.mask=mask;t.gate=stage;
                sample("guard",t);
            }
            for(Entry entry:new Entry[]{Entry.MOVE,Entry.DEFAULT}){
                Scene t=new Scene(entry);t.point=null;
                require(sample("no-point",t).fault.startsWith("null:"),entry);
            }
        }
        void pursuit()throws Exception {
            final double near=3.4,at=near+1.5;
            for(double distance:new double[]{Double.NEGATIVE_INFINITY,-1,-0.0,0,Math.nextDown(near),near,
                    Math.nextUp(near),Math.nextDown(at),at,Math.nextUp(at),5,6.5,Double.POSITIVE_INFINITY,Double.NaN})
                for(boolean idle:new boolean[]{true,false})for(int start=0;start<128;start++){
                    Scene t=new Scene(Entry.CHASE);
                    t.initial=start;t.idle=idle;t.distance=distance;
                    Result r=sample("chase",t);
                    int goal=(start&~79)|(distance<=near?0:8)|(distance>at?64:0);
                    require(r.bits==goal&&r.fault.isEmpty()&&r.events.contains("stop-route")!=idle
                            &&r.events.contains("x")!=(distance<=near)&&r.events.getLast().equals("sprint="+(distance>at)),r);
                }
            for(int gate=0;gate<16;gate++)for(int macro=0;macro<4;macro++)for(double range:new double[]{1,3.4,4.9,6.5,Double.NaN}){
                var t=new Scene(Entry.CHASE);t.initial=77;t.distance=range;t.macro=macro;t.gate=gate;
                sample("switching",t);
            }
            for(int macro=0;macro<2;macro++){
                Scene t=new Scene(Entry.STOP);t.macro=macro;
                var r=sample("cancel",t);require((macro==0)==r.events.contains("reset"),r);
            }
            for(double d:new double[]{1,5}){
                Scene t=new Scene(Entry.CHASE);t.noTarget=true;t.distance=d;
                require(sample("missing",t).fault.isEmpty()==(d<=near),d);
            }
            var random=new SplittableRandom(0x5d1862c3ab0638e7L);
            for(int i=0;i<1536;i++){
                Scene t=new Scene(Entry.CHASE);
                t.point=new Vec3(random.nextDouble(-8,8),random.nextDouble(-32,196),random.nextDouble(-8,8));
                t.distance=random.nextDouble(0,6.5);t.yaw=(float)random.nextDouble(-720,720);
                t.initial=random.nextInt(512);t.idle=random.nextBoolean();
                t.limit=random.nextDouble(.25,5);t.margin=random.nextDouble(0,2);
                t.noOptions=i%19==0;
                sample("holdout",t);
            }
            for(Entry entry:Entry.values())for(int i=0;i<16;i++){
                var t=new Scene(entry);t.name=LABELS[i%9];t.value=true;t.readBack=true;
                t.distance=i%3==1?3.4:5.25;t.yaw=i*22.5f;t.initial=511;
                // The final KEY element records the harness readback after the game call.
                int n=sample("clean",t).events.size()-(entry==Entry.KEY?1:0);
                for(int step=1;step<=n;step++){
                    t.fail=step;
                    var r=sample("fault",t);
                    require(r.fault.equals("injected") && r.events.size()==step,r);
                }
            }
        }
        Trace all()throws Exception{
            keys();directions();pursuit();
            var result=new Trace(cases,HexFormat.of().formatHex(digest.digest()),named,chases,stops,left,sprint,
                    movement,injected,nullChecks,alternatives);
            System.out.println(result+" differences="+differences);
            require(differences.isEmpty(),differences);
            return result;
        }
    }
    public static Trace compare(Path ref,Path rebuilt)throws Exception{return new Matrix(ref,rebuilt).all();}
    public static void main(String... args)throws Exception {
        var result=compare(Path.of(args[0]),Path.of(args[1]));
        System.out.println("PASS "+result.cases+" movement key and Ghost pursuit checks");
    }
}
