import java.lang.reflect.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.Path;
import java.security.MessageDigest;
import java.util.*;
import java.util.jar.JarFile;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.objectweb.asm.ClassWriter;
import org.objectweb.asm.Opcodes;
import org.objectweb.asm.Type;
import org.objectweb.asm.commons.ClassRemapper;
import org.objectweb.asm.commons.Remapper;

/** Keep the actual narrow-segment test and the target rotation facade,
 * inherited active flag and cancellation methods. Entity sight and player
 * state are controlled and rotation listeners report their call order. */
public final class WalkFocusProbe extends ClassLoader {
    static final String WALK="me/octo/client/IIIIIllIIlIIlllIIllllllIllIlIlIllllllllIIIIlIlIIIIlIlIlIlIllIlIIIIIIlllIIIIllIlllIlll",MATH="me/octo/client/utils/IlIIIllIllIIIIIIIIllIIIIIlIlIIIlIllIlllIlIlIlIIIllIlIIIlIIlIlIllIllIIlllIlllIllllIlIl",METRIC="me/octo/client/utils/lIIlIIlllIllIlIIIlIlIIlIlIIllllIIIIlIlIllIlllllllIIllIlllIIllIllIlIlIIllIllIlIIllIlII",POSITION="me/octo/client/utils/player/IIlllIlIIIlllllllIIlllllIIIlIIllIIlllIlllllIIlIllllIIlllIIllllIIlIlIllllIllIlllllIlll";
    static final String FACADE="me/octo/client/utils/player/lllIlIIIIllIIIlIllIllIlIIlIllIIlIlllIIlllIlIllIllIllIIIlllIIlIIIlIIIlIllIlllIIllIIIlI",CHILD="me/octo/client/utils/player/lllIlIIIIllIIIlIllIllIlIIlIllIIlIlllIIlllIlIllIllIllIIIlllIIlIIIlIIIlIllIlllIIllIIIlI$llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll",BASE="me/octo/client/utils/player/llIlllIlIIIIlIlIIIIlIIIlIIIIIIlIlIIIIlIllIllllllIlIIlIIIlllIIlllIIllIIIIllIllllIlIIII",VIEW="me/octo/client/utils/player/lllllIllIlIIllIIlIllllIlIIlIlllllIlIllllIIIlIllIlllllllllIllIIlllIIIIIlIllIIllllIlllI";
    static final Map<String,String> MEMORY=Map.of("lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI","client","IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI","route","IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll","cursor",
        "IlIIlllIllIIlIlllIlIIlIIlIIIlllIIIllIlIllllllIlllIIIIIIlIlIIIIllIIlllIIlIlIIIIlllllII","target","IIIllIIlIIlllllIlIlIIIIllIIIIlIlIlllIlIlIlIlIIlIIIlIIllIllIIIIIllllllIlIlIIIIIIIlllll","side");
    static final Map<String,String> ROTATION=Map.ofEntries(
        Map.entry("lIlIIllIIIIIIIIlIllIllIllIIIlIlllIlIlIllIlIIlllIllIIIllllllIlIlIIlIIIllIIIlIIlIIIIlll","enabled"),Map.entry("IlIIlllIllIIlIlllIlIIlIIlIIIlllIIIllIlIllllllIlllIIIIIIlIlIIIIllIIlllIIlIlIIIIlllllII","reset"),
        Map.entry("IllIIlllIIIlllllIlIIIllllIllIIlIIIIIlIIIIIIlIlllllllIIIlllIIllllIlIlIlIIlIlIIlllIllll","first"),Map.entry("llIIllIIllIlIIlIIllllIlIlIIllIlIIIlIIlIIIIlIIIIllIllllIIlIIlllIllIllIlIllIIlllIlIlIlI","second"),
        Map.entry("IllIlllIlIIlIlIllIlllIlIlIIIIIIIllllllIIIIIllIIIlIlIllllIlllIllIllllIllllIlllllIllIIl","queue"),Map.entry("IIIllIllIllllIIlIIIIIIIlIlIIllIIlIlIIlIIlIllIllIIIlIIllIIlllIlIlllIlllIlIlIlIllIIIIII","listeners"),Map.entry("IIllIlIlIlIIlIIIlIIIIlIlIllllIlIlIIIIlIIlIIlIIlllIllllllIlIIIlIllIllIlllIlIllIllIllIl","point"),
        Map.entry("IIlllllIlIlIIIIIlIIlllllIIIIllIlIIIIllIIllIIIIllIIIIIIIIlllIllIllIlIllIIlllIlllIlIlll","pending"),Map.entry("llIlIIlIlIIllIlIIIlIIlIlIIIlIlIIIIIIIIIllllIlIllIIlIIlIllIIIIIIlIlIllIIIllIlllllIlllI","running"),
        Map.entry("IIllIllIlllIlllIIllIlIIlllIlIIlIIIIIIIlIllIlIlIlIIIlIIIlllIIIIlIllIlIlIlllIIIllIllIll","horizontal"),Map.entry("IIlllllIlIIlIllIllllIlIIlIIIlllllIIllIlIlIlIIIIlllIIlllIllIllIIIIIllllIIIIllllIIlIlII","vertical"));
    static final Map<String,Class<?>> TYPES=Map.ofEntries(
        Map.entry("net/minecraft/world/entity/Entity",Entity.class),
        Map.entry("net/minecraft/client/player/LocalPlayer",Player.class),
        Map.entry("net/minecraft/client/multiplayer/ClientLevel",Level.class),
        Map.entry("net/minecraft/client/Minecraft",Client.class),
        Map.entry("me/octo/client/IllIllllIlIllIIIlIlIlIllllllllIlIlIIllIIIIIllllIIlllIllIlIlIIIIIlIlllIlllIllIIlllllll",Guard.class),Map.entry("me/octo/client/utils/player/pathfinder/IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI$IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll",Node.class),Map.entry("me/octo/client/utils/player/pathfinder/IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI$llIIlllIIllIlllllllIllIlIIIIllllllIlIlIIllllllIllllIIIIlIIIlllllIlllIlIIlIlIllIIIlIIl",Kind.class),
        Map.entry("me/octo/client/utils/player/IllIIlIIIIlIIIlIlIlllllIIIIlllllIlIllIllIIllIIlllIllllIIIlIIIllIIlIIIIllIlIlIIIlllIll",Origin.class),Map.entry("me/octo/client/utils/lllIlIIllIlIIIIIllllIllIlllllIlIIIIIIlIlIllIIlIIlllIllIlllllIIIIIIlIIIIIlIllllIlllIll",Flag.class),Map.entry("me/octo/client/utils/player/IIIIIIIIIIllllIlIIllIlllllIIIlIlIlIllllIIIIllIlIIlllIlllllIlIIIIlIIIIIllllIIIlIlIlllI",Listener.class));
    static final Remapper LABELS=new Remapper(Opcodes.ASM9){
        @Override public String map(String name){
            Class<?> type=TYPES.get(name);
            return type==null?name:Type.getInternalName(type);
        }
        @Override public String mapFieldName(String owner,String name,String desc){
            if(owner.equals(WALK))return MEMORY.getOrDefault(name,name);
            if(owner.equals(BASE))return ROTATION.getOrDefault(name,name);
            if(owner.equals("me/octo/client/utils/player/pathfinder/IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI$llIIlllIIllIlllllllIllIlIIIIllllllIlIlIIllllllIllllIIIIlIIIlllllIlllIlIIlIlIllIIIlIIl")&&name.equals("lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII"))return "WARP";
            return name;
        }
    };
    static void check(boolean ok,Object why){if(!ok)throw new AssertionError(why);}
    public static class Flag {}
    static Scene current;
    static List<String> events;
    static int guards,queries,notices;
    static final kotlin.NoWhenBranchMatchedException FAILURE=new kotlin.NoWhenBranchMatchedException();
    static void event(String action){
        events.add(action);
        if(events.size()==current.failure)throw FAILURE;
    }
    public static class Listener {
        final int id;
        Listener(int n){id=n;}
        public void d(){event("listener:"+id);notices++;}
    }
    public enum Kind { WALK, WARP }
    public record Node(int id,Vec3 point,Kind kind){
        public Vec3 b(){event("point:"+id);return point;}
        public Kind c(){event("kind:"+id);return kind;}
    }
    public static class Guard {
        public static int[] l(){event("mode");return ++guards==current.guard?null:new int[0];}
    }
    public static class Entity {
        public Vec3 getEyePosition(){event("target-eye");return current.targetEye;}
        public double getX(){event("x");return current.position.x;}
        public double getY(){event("y");return current.position.y;}
        public double getZ(){event("z");return current.position.z;}
    }
    public static class Player extends Entity {
        public float getBbWidth(){event("width");return .6F;}
        public float getBbHeight(){event("height");return 1.8F;}
        public boolean hasLineOfSight(Entity e){
            check(e==current.entity,e);
            event("sight");return current.visible;
        }
    }
    public static class Level {
        public Entity getEntity(int id){event("entity:"+id);return current.entity;}
        public Iterable<VoxelShape> getBlockCollisions(Entity player,AABB bounds){
            check(player==current.player,player);
            queries++;event("bounds:"+bounds);
            List<VoxelShape> result=new ArrayList<>();
            for(var cell:current.blocks)if(bounds.intersects(cell.bounds()))result.add(cell);
            return result;
        }
    }
    public static class Client {public Player player;public Level level;}
    public static class Origin {
        public static Vec3 u(){event("eye");return current.eye;}
        public static Vec3 w(){event("position");return current.position;}
    }
    static class Scene {
        int cursor=1,guard,failure,count=3;
        boolean active=true,visible,noLevel,alternate;
        Integer target=24;
        Player player=new Player();
        Entity entity=new Entity();
        Vec3 position=new Vec3(0,64,0),eye=new Vec3(0,65.625,0),targetEye=eye.add(0,0,5);
        List<VoxelShape> blocks=new ArrayList<>();
        List<Node> route=new ArrayList<>();
        Scene(){for(int n=0;n<3;n++)route.add(new Node(n,new Vec3(0,64,2*n-1),Kind.WALK));}
        void wall(int sign,double z1,double z2){
            double x1=sign==1?.42:-1.05;
            blocks.add(Shapes.box(x1,64,z1,x1+.63,67,z2));
        }
    }
    Class<?> section(JarFile jar,String name,Set<String> fields,String... methods)throws Exception{
        var src=WalkArrivalProbe.read(jar,name);
        var part=WalkArrivalProbe.base(src,fields);
        if(name.equals(CHILD)){
            check(src.superName.equals(BASE),src.superName);
            check(src.methods.stream().noneMatch(m->(m.name+m.desc).equals("C()V")||(m.name+m.desc).equals("E()Z")),name);
            part.superName=src.superName;
            part.methods.clear();
        }
        for(var key:methods){
            int i=key.indexOf('(');
            part.methods.add(WalkArrivalProbe.require(src,key.substring(0,i),key.substring(i)));
        }
        var writer=new ClassWriter(ClassWriter.COMPUTE_MAXS);
        part.accept(new ClassRemapper(writer,LABELS));
        byte[] data=writer.toByteArray();
        return defineClass(name.replace('/','.'),data,0,data.length);
    }
    final Class<?> walker;
    final Method focus;
    final Object rotation;
    final Field gate;
    final Map<String,Field> state=new HashMap<>();
    WalkFocusProbe(Path path)throws Exception{
        super(WalkFocusProbe.class.getClassLoader());
        try(var jar=new JarFile(path.toFile())){
            section(jar,POSITION,Set.of(),"a(Lnet/minecraft/world/entity/Entity;)Lnet/minecraft/world/phys/Vec3;");
            var math=section(jar,MATH,Set.of("IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl","lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI"),"a(Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;)D","c(Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;)D","b(Lnet/minecraft/world/phys/Vec3;Z)D","b()[Lme/octo/client/utils/lllIlIIllIlIIIIIllllIllIlllllIlIIIIIIlIlIllIIlIIlllIllIlllllIIIIIIlIIIIIlIllllIlllIll;");
            math.getField("IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl").set(null,math.getConstructor().newInstance());
            var metric=section(jar,METRIC,Set.of("IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI"),"a(Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Z)Lnet/minecraft/world/phys/Vec3;","a(Ljava/lang/NumberFormatException;)Ljava/lang/NumberFormatException;");
            metric.getField("IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI").set(null,metric.getConstructor().newInstance());
            gate=section(jar,VIEW,Set.of("IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl"),"h()Ljava/lang/String;").getField("IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl");
            var base=section(jar,BASE,ROTATION.keySet(),"C()V","E()Z","O()V");
            for(String name:ROTATION.values())state.put(name,base.getField(name));
            var child=section(jar,CHILD,Set.of(),"<init>()V");
            rotation=child.getConstructor().newInstance();
            var api=section(jar,FACADE,Set.of("IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI","IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll"),"i()Z","g()V");
            api.getField("IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI").set(null,api.getConstructor().newInstance());
            api.getField("IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll").set(null,rotation);
            walker=section(jar,WALK,MEMORY.keySet(),"e()Z","a(Lnet/minecraft/world/phys/Vec3;)Z","f(Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;)Z","a(Lnet/minecraft/world/phys/Vec3;D)Z","f()D","a(Ljava/lang/Throwable;)Ljava/lang/Throwable;");
        }
        focus=walker.getDeclaredMethod("e");focus.setAccessible(true);
    }
    record Snapshot(Boolean decision,boolean active,boolean reset,boolean first,boolean second,int queued,
                    boolean pending,boolean running,float horizontal,float vertical,boolean target,int notices,
                    int queries,String fault,List<String> events){
        String brief(){return decision+" active="+active+" queued="+queued+" resets="+notices+" "+fault;}
    }
    boolean flag(String k)throws Exception{return state.get(k).getBoolean(rotation);}
    Snapshot read(Scene x)throws Exception{
        events=new ArrayList<>();current=x;guards=queries=notices=0;
        Object subject=walker.getConstructor().newInstance();
        Client game=new Client();game.player=x.player;game.level=x.noLevel?null:new Level();
        walker.getField("client").set(subject,game);
        walker.getField("target").set(subject,x.target);
        walker.getField("route").set(subject,x.route);
        walker.getField("cursor").setInt(subject,x.cursor);
        walker.getField("side").setDouble(subject,.48);
        gate.set(null,x.alternate?null:"normal");
        var list=new kotlin.collections.ArrayDeque<Integer>();list.add(11);list.add(13);
        state.get("queue").set(rotation,list);
        state.get("enabled").setBoolean(rotation,x.active);
        for(String k:List.of("first","second","pending","running"))state.get(k).setBoolean(rotation,true);
        state.get("reset").setBoolean(rotation,false);
        state.get("horizontal").setFloat(rotation,2.75F);
        state.get("vertical").setFloat(rotation,-3.5F);
        state.get("point").set(rotation,x.eye);
        Listener[] callbacks=new Listener[x.count];
        for(int i=0;i<callbacks.length;i++)callbacks[i]=new Listener(i);
        state.get("listeners").set(rotation,callbacks);
        Boolean result=null;String fault="ok";
        try{result=(Boolean)focus.invoke(subject);}
        catch(InvocationTargetException e){
            Throwable t=e.getCause();
            if(t==FAILURE)fault="injected";
            else if(t instanceof NullPointerException && x.targetEye==null && t.getMessage().contains("getEyePosition(...)"))fault="eye";
            else throw e;
        }
        return new Snapshot(result,flag("enabled"),flag("reset"),flag("first"),flag("second"),list.size(),
            flag("pending"),flag("running"),state.get("horizontal").getFloat(rotation),state.get("vertical").getFloat(rotation),
            state.get("point").get(rotation)==x.eye,notices,queries,fault,events);
    }
    public record Trace(int cases,int yieldAim,int sight,int cleared,int completed,int notices,
                        int collisions,int faults,int differences,int answers,String sha256){}
    static class Cases {
        final WalkFocusProbe ref,other;
        final MessageDigest digest;
        final Map<String,Integer> changed=new TreeMap<>();
        int cases,yieldAim,sight,cleared,completed,notices,collisions,faults,differences,answers;
        Cases(Path a,Path b)throws Exception{
            ref=new WalkFocusProbe(a);other=b==null?null:new WalkFocusProbe(b);
            digest=MessageDigest.getInstance("SHA-256");
        }
        Snapshot compare(String name,Scene x)throws Exception{
            Snapshot a=ref.read(x),b=other==null?a:other.read(x);cases++;
            if(!a.equals(b)){
                differences++;if(!Objects.equals(a.decision,b.decision))answers++;
                if(changed.merge(name,1,Integer::sum)==1)System.out.println("first "+name+" ref="+a.brief()+" new="+b.brief());
            }
            if(Boolean.TRUE.equals(a.decision))yieldAim++;
            if(a.events.contains("sight"))sight++;
            if(a.queued==0)cleared++;
            if(!a.target)completed++;
            if(!a.fault.equals("ok"))faults++;
            notices+=a.notices;collisions+=a.queries;
            digest.update((name+"|"+a+"\n").getBytes(StandardCharsets.UTF_8));
            return a;
        }
        void boundaries()throws Exception{
            for(double distance:new double[]{0,3,Math.nextDown(7.0),7.0,Math.nextUp(7.0),8,Double.NaN})
                for(int flags=0;flags<8;flags++)for(int count=0;count<5;count++){
                    Scene x=new Scene();
                    x.targetEye=x.eye.add(distance,0,0);x.visible=(flags&1)!=0;
                    x.active=(flags&2)==0;x.alternate=(flags&4)!=0;x.count=count;
                    var a=compare("range",x);
                    boolean inRange=!(distance>7);
                    check(a.decision.equals(inRange&&x.visible),a);
                    boolean reset=inRange&&!x.visible&&x.active;
                    check(a.reset==reset && a.queued==(reset?0:2),a);
                    if(reset){
                        check(!a.first&&!a.second&&!a.active,a);
                        boolean interrupted=x.alternate&&count>0;
                        check(a.notices==(interrupted?1:count)&&a.target==interrupted,a);
                        check(a.pending==interrupted&&a.running==interrupted,a);
                    }
                    if(distance==7 && flags<=1 && count==3)System.out.println("seven visible="+x.visible+" "+a.brief());
                }
        }
        void paths()throws Exception{
            for(int bits=0;bits<128;bits++)for(int guard=0;guard<4;guard++){
                Scene x=new Scene();x.guard=guard;x.visible=(bits&1)==0;
                if((bits&2)!=0)x.target=null;
                if((bits&4)!=0)x.entity=null;
                if((bits&8)!=0)x.player=null;
                if((bits&16)!=0)x.noLevel=true;
                if((bits&32)!=0)x.route=null;
                if((bits&64)!=0)x.targetEye=null;
                compare("absent",x);
            }
            for(int sign:new int[]{-1,0,1,2})for(int i=-1;i<=3;i++)for(int flags=0;flags<8;flags++){
                Scene x=new Scene();x.visible=(flags&1)==0;x.cursor=i;
                if((flags&2)!=0)x.route.set(2,new Node(2,new Vec3(0,64,3),Kind.WARP));
                double start=(flags&4)==0?-1.0:.95;
                if(sign!=1 && sign!=0)x.wall(-1,start,4);
                if(sign!=-1 && sign!=0)x.wall(1,start,4);
                var a=compare("corridor",x);
                if(sign==2&&i==1&&start<0)check(!a.events.contains("sight")&&!a.reset&&!a.decision,a);
                if(sign!=2&&i==1)check(a.events.contains("sight"),a);
            }
        }
        void generated()throws Exception{
            Random r=new Random(94013);
            for(int i=0;i<800;i++){
                Scene x=new Scene();x.cursor=r.nextInt(3);x.active=r.nextBoolean();x.visible=r.nextBoolean();
                x.count=r.nextInt(6);x.alternate=i%6==0;
                x.position=x.position.add(r.nextDouble()-.5,0,r.nextDouble()*4-2);x.eye=x.position.add(0,1.625,0);
                x.targetEye=x.eye.add(r.nextGaussian()*4,r.nextGaussian()*2,r.nextGaussian()*4);
                if(r.nextBoolean())x.wall(-1,-.35,2);if(r.nextBoolean())x.wall(1,-2,1.2);
                compare("moving",x);
            }
        }
        void faultCases()throws Exception{
            for(int i=0;i<3;i++){
                Scene x=new Scene();
                if(i==1){x.wall(-1,-1,3);x.wall(1,-1,3);}
                if(i==2)x.visible=true;
                int n=compare("base",x).events.size();
                for(int j=1;j<=n;j++){
                    x.failure=j;var a=compare("failure",x);
                    check(a.events.size()==j&&a.fault.equals("injected"),a);
                }
            }
        }
        Trace all()throws Exception{
            boundaries();paths();generated();faultCases();
            var t=new Trace(cases,yieldAim,sight,cleared,completed,notices,collisions,faults,differences,answers,
                HexFormat.of().formatHex(digest.digest()));
            System.out.println("changed "+changed);System.out.println(t);check(differences==0,t);return t;
        }
    }
    public static Trace focus(Path a,Path b)throws Exception{return new Cases(a,b).all();}
    public static void main(String... args)throws Exception{
        focus(Path.of(args[0]),Path.of(args[1]));
        System.out.println("PASS WALK entity steering priority, narrow paths and rotation release");
    }
}
