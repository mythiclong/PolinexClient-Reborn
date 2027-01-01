import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.charset.StandardCharsets;
import java.nio.file.Path;
import java.security.MessageDigest;
import java.util.*;
import java.util.jar.JarFile;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.Shapes;
import org.objectweb.asm.ClassWriter;
import org.objectweb.asm.Type;
import org.objectweb.asm.commons.ClassRemapper;
import org.objectweb.asm.tree.*;
import static org.objectweb.asm.Opcodes.*;

/**
 * Join WALK dispatch, filtering, direction scoring, stepping and jump decisions.
 * The keyboard, timers, view source, player, terrain, route values and missing-player
 * fallback are external test inputs. Nothing here writes to the operating system.
 */
public class WalkDispatchProbe extends StepPhysicsProbe {
    static final String W="me/octo/client/IIIIIllIIlIIlllIIllllllIllIlIlIllllllllIIIIlIlIIIIlIlIlIlIllIlIIIIIIlllIIIIllIlllIlll",METRIC="me/octo/client/utils/lIIlIIlllIllIlIIIlIlIIlIlIIllllIIIIlIlIllIlllllllIIllIlllIIllIllIlIlIIllIllIlIIllIlII",ANGLE="me/octo/client/utils/player/lIlIIIlIlIllllllIllllIIIIllIlllIIllIlllIlIIllIlllllllIllIIIIlIIIIIIIIllllIIIlllIlIlII",HEADING="me/octo/client/utils/player/lIlIIIlIlIllllllIllllIIIIllIlllIIllIlllIlIIllIlllllllIllIIIIlIIIIIIIIllllIIIlllIlIlII$llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll";
    static final String NODE="me/octo/client/utils/player/pathfinder/IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI$IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll",KIND="me/octo/client/utils/player/pathfinder/IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI$llIIlllIIllIlllllllIllIlIIIIllllllIlIlIIllllllIllllIIIIlIIIlllllIlllIlIIlIlIllIIIlIIl",CONTROL="me/octo/client/utils/player/llIIlllIIllIlllllllIllIlIIIIllllllIlIlIIllllllIllllIIIIlIIIlllllIlllIlIIlIlIllIIIlIIl",EYES="me/octo/client/utils/player/IllIIlIIIIlIIIlIlIlllllIIIIlllllIlIllIllIIllIIlllIllllIIIlIIIllIIlIIIIllIlIlIIIlllIll",FALLBACK="me/octo/client/utils/player/pathfinder/IIlllIlIIIlllllllIIlllllIIIlIIllIIlllIlllllIIlIllllIIlllIIllllIIlIlIllllIllIlllllIlll";
    static final Map<String,String> EXTRA=Map.ofEntries(
        Map.entry("lIIlIlIlIllIlIIIlllIllllIllIIlllllIlIlIIlIIlIIlIIlllIlllIIllIIlllIIIIIlIIIIIlIlllllIl","ice"),Map.entry("IIIlllIIIIlIIllIlIIIllIIIllllllIIIIIIlIIIlllllIIIlllllIIIIIlIIlIIlIIIIIIIIlIlllIIlIlI","timer"),Map.entry("IIIllIllIllllIIlIIIIIIIlIlIIllIIlIlIIlIIlIllIllIIIlIIllIIlllIlIlllIlllIlIlIlIllIIIIII","side"),
        Map.entry("llIlIIllIIllIIlIIlIlIlIIlIlllIlIlIIIIllIlllIlIllIIlIIIIIIIlIIllllIIIIlIIllIlIIIIIllll","waitTime"),Map.entry("lIIlIIIIIIIIIIlIlllIlIlIIlllIlIllIIIIIlllIlIlIlllIIIlIlllllllllllllllllllIIIllIIIlIIl","radius"),Map.entry("IIllIIllIllIIlIlIlIllIlIIlIIlIIlIIIIIlIIIIIllIllIIIIIllllIIIlIIllllIIIIllIIllIllIllll","maxShift"),
        Map.entry("llIlllIlIlllllllIlllIIlllIlIIIllllIIlIlIIIIIIIIlIIIIIIIIlIIllIIIIIIIIlIllllIlllIlllIl","ticks"),Map.entry("lIlIIlIIIlIllIIIlIIIIlllllllllIIlllIlIllllIIIIIIlIlIIlIIIIIllIllllIllllIlllIlIlIlllII","lookAhead"),Map.entry("IIIIIIIIllIllIIIlIllIllllIlIIlIIIIllIIIIIllIIIllIIlllIIlIIIlIIllIIllIIlIlIIIIIIIlllII","riseLimit"),
        Map.entry("lIlIlIIllIIIllIIlllllIlIIlIllIlIIlIllIIIlIIlllIlIllllllllllIIIIlIIIlIllIIlIlIlIlIlIIl","nearLimit"),Map.entry("lllIIllIIIlIllIllIlllIIlllIIIIlIIIllIIIlIlIIlIIlIllIlllIIllIlIllllIIlIIIllllIllIlIllI","changeCost"),Map.entry("lIIIIIIIllIllIlIIIlllIlIIlIIllIllllIlIlIIlIIllIIllIIIlIIlllIlIIIIIlllllIllllllIIlIllI","tolerance"),
        Map.entry("IllIIlIllIIIlIllIlIIlIIIIlllIIIIIIlIllIllIllIIlIIIIIlIIIlIIlllIlllIIlllIIIlIIlIlIlIII","choices"));
    enum Action { INPUT, DEFAULT, UPDATE, STUCK, SEARCH, MARKED, BLOCKED, SIDE, JUMP, SHIFT, FLOOR, TRANSLATE }
    enum Zone { OPEN, LEFT, RIGHT, CORRIDOR, CROSS, INSIDE, FACES }
    public enum Kind { WALK, SECOND, JUMP }
    public record Node(int id,Vec3 position,Kind kind){
        public Vec3 b(){event("point:"+id);return position;}
        public Kind c(){event("kind:"+id);return kind;}
    }
    static class Setup extends WalkSegmentProbe.Plan {
        Action action=Action.INPUT;
        Zone zone=Zone.OPEN;
        Kind kind=Kind.WALK;
        int held=1,previous=-1,side,depth=4;
        boolean timerReady=true,jumpReady=true,wall,ice,post=true,empty,only,more,emptyChoices;
        boolean invalidNext,nullFirst,previousAtPlayer;
        double solid=.46;
        Setup(){cursor=0;end=new Vec3(0,64,3);extra=new Vec3(1,64,4);}
    }
    static Setup test;
    static int held,writes,jumps,timerReads;
    static final List<Integer> choices=List.of(1,2,4,8,5,9,6,10);
    static boolean[] decode(int n){
        return n<0?null:new boolean[]{(n&1)!=0,(n&2)!=0,(n&4)!=0,(n&8)!=0};
    }
    static int encode(boolean[] array){return array==null?-1:WalkSegmentProbe.bits(array);}
    static int bit(String key){
        return switch(key){
            case "forward"->1;case "backward"->2;case "left"->4;case "right"->8;case "jump"->16;
            default->throw new AssertionError(key);
        };
    }
    public static class Clock {
        final boolean local;
        Clock(boolean local){this.local=local;}
        public boolean a(Number n){
            if(local)check(n instanceof Long && n.longValue()==500L,n);
            else check(n instanceof Integer && n.intValue()==700,n);
            timerReads++;event("timer:"+n);return test.timerReady;
        }
    }
    public static class Keys {
        public static final Keys INSTANCE=new Keys();
        public void p(){event("release");held&=16;}
        public void a(String key,boolean down){
            event("key:"+key+"="+down);writes++;
            if(key.equals("jump"))jumps++;
            if(down)held|=bit(key);else held&=~bit(key);
        }
        public boolean a(String key){event("read:"+key);return (held&bit(key))!=0;}
        public Clock i(){event("clock");return new Clock(false);}
        public boolean j(){event("canJump");return test.jumpReady;}
    }
    public static class Fallback {
        public static final Fallback INSTANCE=new Fallback();
        public ArrayList<String> a(List<?> positions,int count){
            event("fallback:"+positions.size()+":"+count);
            return new ArrayList<>(List.of("backward","right"));
        }
    }
    public static class Camera {
        public static final Camera INSTANCE=new Camera();
        public WalkSegmentProbe.View o(){event("view");return new WalkSegmentProbe.View(test.yaw,test.pitch);}
        public static Vec3 u(){event("eye");return test.position.add(0,1.625,0);}
        public static Vec3 w(){event("playerPos");return test.position;}
    }
    public static class Body extends WalkSegmentProbe.WalkerPlayer {public boolean horizontalCollision;}
    public static class World {public Body player;public ClientLevel level;}
    public static class Host {
        public World world;
        public List<Node> route;
        public boolean[] previous;
        public boolean ice;
        public int cursor,side,ticks,tickLimit=30;
        public final Clock timer=new Clock(true);
        public long waitTime=500L;
        public double margin=.18,sideOffset=.48,radius=.85,maxShift=.34,lookAhead=5.0,riseLimit=.12,
            nearLimit=2.5,changeCost=1.2,tolerance=.03;
        public List<boolean[]> choices;
    }
    static class Join extends WalkSegmentProbe.Geometry {
        Join(boolean walk){super(walk);}
        @Override public String map(String name){
            if(walk && name.equals("net/minecraft/client/player/LocalPlayer"))return Type.getInternalName(Body.class);
            if(walk && name.equals("net/minecraft/client/Minecraft"))return Type.getInternalName(World.class);
            if(name.equals(NODE))return Type.getInternalName(Node.class);
            if(name.equals(KIND))return Type.getInternalName(Kind.class);
            if(name.equals(EYES))return Type.getInternalName(Camera.class);
            if(name.equals(FALLBACK))return Type.getInternalName(Fallback.class);
            if(name.equals(CONTROL))return Type.getInternalName(Keys.class);
            if(name.equals("me/octo/client/utils/lIIllIIIlllIIIlIIIIllllllIIlllIIllllIIIllllllllIIlIIIlllIllllIlllIllIIIIIIllIIIlllIlI"))return Type.getInternalName(Clock.class);
            return super.map(name);
        }
        @Override public String mapFieldName(String owner,String name,String desc){
            if(owner.equals(W) && EXTRA.containsKey(name))return EXTRA.get(name);
            if(owner.equals(KIND)){
                if(name.equals("lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII"))return "SECOND";
                if(name.equals("IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl"))return "JUMP";
            }
            if((owner.equals(EYES)||owner.equals(FALLBACK)||owner.equals(CONTROL)) && name.equals("IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI"))return "INSTANCE";
            return super.mapFieldName(owner,name,desc);
        }
    }
    @Override Class<?> parts(JarFile jar,String name,Set<String> fields,Class<?> parent,String... specs)throws Exception{
        if(!name.equals(MATH))return super.parts(jar,name,fields,parent,specs);
        return joined(jar,name,Set.of("IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl","IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl","lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI"),parent,"f(F)F","b()[Lme/octo/client/utils/lllIlIIllIlIIIIIllllIllIlllllIlIIIIIIlIlIllIIlIIlllIllIlllllIIIIIIlIIIIIlIllllIlllIll;","c(Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;)D","a(Lnet/minecraft/world/phys/Vec3;Z)D","d(Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;)D","d(D)D");
    }
    Join bindings(boolean walk){return new Join(walk);}
    Class<?> joined(JarFile jar,String name,Set<String> fields,Class<?> parent,String... specs)throws Exception{
        ClassNode src=WalkArrivalProbe.read(jar,name),dst=WalkArrivalProbe.base(src,fields);
        dst.superName=Type.getInternalName(parent);
        if(name.equals(HEADING))dst.methods.clear();
        else for(var i:dst.methods.getFirst().instructions)if(i instanceof MethodInsnNode m)m.owner=dst.superName;
        for(String spec:specs){
            int k=spec.indexOf('(');
            dst.methods.add(WalkArrivalProbe.require(src,spec.substring(0,k),spec.substring(k)));
        }
        ClassWriter writer=new ClassWriter(ClassWriter.COMPUTE_MAXS);
        dst.accept(new ClassRemapper(writer,bindings(name.equals(W))));
        byte[] bytes=writer.toByteArray();
        Class<?> type=defineClass(name.replace('/','.'),bytes,0,bytes.length);
        if(name.equals(METRIC)||name.equals(ANGLE))type.getField("IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI").set(null,type.getConstructor().newInstance());
        return type;
    }
    final Class<?> walker;
    final EnumMap<Action,Method> methods=new EnumMap<>(Action.class);
    WalkDispatchProbe(Path input)throws Exception{
        super(input);
        try(var jar=new JarFile(input.toFile())){
            joined(jar,METRIC,Set.of("IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI"),Object.class,"a(Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Z)Lnet/minecraft/world/phys/Vec3;","a(Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;DD)Ljava/util/ArrayList;","a(Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;ZZ)D","a(Ljava/lang/NumberFormatException;)Ljava/lang/NumberFormatException;");
            joined(jar,HEADING,Set.of("IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl","lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII","IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl","lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI","IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII"),Object.class,
                "<init>(F)V","b()Lnet/minecraft/world/phys/Vec3;");
            joined(jar,ANGLE,Set.of("IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI"),Access.class,"d(F)Lme/octo/client/utils/player/lIlIIIlIlIllllllIllllIIIIllIlllIIllIlllIlIIllIlllllllIllIIIIlIIIIIIIIllllIIIlllIlIlII$llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll;","c(Lnet/minecraft/world/phys/Vec3;)Lme/octo/client/utils/player/lllllIllIlIIllIIlIllllIlIIlIlllllIlIllllIIIlIllIlllllllllIllIIlllIIIIIlIllIIllllIlllI;","a(Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;)Lme/octo/client/utils/player/lllllIllIlIIllIIlIllllIlIIlIlllllIlIllllIIIlIllIlllllllllIllIIlllIIIIIlIllIIllllIlllI;","a(Lme/octo/client/utils/player/lllllIllIlIIllIIlIllllIlIIlIlllllIlIllllIIIlIllIlllllllllIllIIlllIIIIIlIllIIllllIlllI;)Lme/octo/client/utils/player/lllllIllIlIIllIIlIllllIlIIlIlllllIlIllllIIIlIllIlllllllllIllIIlllIIIIIlIllIIllllIlllI;","a(Lme/octo/client/utils/player/lllllIllIlIIllIIlIllllIlIIlIlllllIlIllllIIIlIllIlllllllllIllIIlllIIIIIlIllIIllllIlllI;Lme/octo/client/utils/player/lllllIllIlIIllIIlIllllIlIIlIlllllIlIllllIIIlIllIlllllllllIllIIlllIIIIIlIllIIllllIlllI;)Lme/octo/client/utils/player/lllllIllIlIIllIIlIllllIlIIlIlllllIlIllllIIIlIllIlllllllllIllIIlllIIIIIlIllIIllllIlllI;","a(D)F","c(F)F");
            String[] specs={"a(Ljava/util/List;Z)V","a(Lme/octo/client/IIIIIllIIlIIlllIIllllllIllIlIlIllllllllIIIIlIlIIIIlIlIlIlIllIlIIIIIIlllIIIIllIlllIlll;Ljava/util/List;ZILjava/lang/Object;)V","d(Ljava/util/List;)V","m()V","b(Ljava/util/List;Z)Lme/octo/client/utils/player/pathfinder/IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI$IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll;","e(Ljava/util/List;)Z","n()Z","p()Z",
                "o()Z","g(Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;","b(Lnet/minecraft/world/phys/Vec3;)Z","a(Ljava/util/ArrayList;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;)Ljava/util/ArrayList;","b(Ljava/util/List;)Ljava/util/ArrayList;","c(Ljava/util/List;)Ljava/util/ArrayList;","a(Ljava/lang/Throwable;)Ljava/lang/Throwable;","f()D","a([Z)D","b([Z)D",
                "a(Lme/octo/client/IIIIIllIIlIIlllIIllllllIllIlIlIllllllllIIIIlIlIIIIlIlIlIlIllIlIIIIIIlllIIIIllIlllIlll;IDDZDILjava/lang/Object;)Z","h()D","i()D","u()Lme/octo/client/utils/player/pathfinder/llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll$IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI;","a(ID)Z","a(DDID)Ljava/lang/Integer;","a(DDZI)Ljava/lang/Integer;","a(IDDZD)Z","a(Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Ljava/util/List;Lnet/minecraft/world/phys/Vec3;)Lkotlin/Pair;",
                "f(Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;)Z","a(Lnet/minecraft/world/phys/Vec3;D)Z","e(Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;)Ljava/util/ArrayList;","a(Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lme/octo/client/utils/player/pathfinder/IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI$IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll;)Z","a(Lme/octo/client/utils/player/pathfinder/IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI$IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll;)Z","a(Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;IDDZD)Z","a(Lme/octo/client/IIIIIllIIlIIlllIIllllllIllIlIlIllllllllIIIIlIlIIIIlIlIlIlIllIlIIIIIIlllIIIIllIlllIlll;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;IDDZDILjava/lang/Object;)Z","a(Lnet/minecraft/world/phys/Vec3;Lme/octo/client/utils/player/pathfinder/IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI$IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll;Lnet/minecraft/world/phys/Vec3;)Z","a(Ljava/util/ArrayList;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;ZD)Ljava/util/ArrayList;","a(Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;)F"};
            walker=joined(jar,W,Set.of(),Host.class,specs);
            var map=bindings(true);
            for(Action action:Action.values()){
                String spec=specs[action.ordinal()];
                int k=spec.indexOf('(');
                String desc=map.mapMethodDesc(spec.substring(k));
                var found=Arrays.stream(walker.getDeclaredMethods()).filter(m->m.getName().equals(spec.substring(0,k))
                    && Type.getMethodDescriptor(m).equals(desc)).toList();
                check(found.size()==1,action);
                Method m=found.getFirst();m.setAccessible(true);methods.put(action,m);
            }
        }
    }
    void terrain(Setup t){
        if(t.noLevel)return;
        var shapes=client.level.terrain;
        double h=t.solid;
        if(t.zone==Zone.LEFT||t.zone==Zone.CORRIDOR)shapes.add(Shapes.box(h,64,-12,h+1,67,12));
        if(t.zone==Zone.RIGHT||t.zone==Zone.CORRIDOR)shapes.add(Shapes.box(-h-1,64,-12,-h,67,12));
        if(t.zone==Zone.INSIDE)shapes.add(Shapes.box(-.02,64,-1,.8,67,3));
        if(t.zone==Zone.CROSS)shapes.add(Shapes.box(-.125,64,.88,.125,65.3,1.06));
        if(t.zone==Zone.FACES)shapes.add(Shapes.box(-.02,64,-.02,.02,67,.02));
    }
    record Outcome(Object value,boolean same,int held,int previous,int side,int writes,int jumps,int timers,
              int ticks,int contacts,boolean blocked,double rise,String fault,List<Object> events){
        String brief(){return value+" keys="+held+" jumpWrites="+jumps+" ticks="+ticks+" contacts="+contacts+" "+fault;}
    }
    Outcome evaluate(Setup p)throws Exception{
        test=p;WalkSegmentProbe.plan=p;reset(p);terrain(p);
        WalkSegmentProbe.guards=WalkSegmentProbe.calls=writes=jumps=timerReads=0;
        rise.setDouble(null,0);set.invoke(simulator,p.blocked);
        held=p.held;
        var h=(Host)walker.getConstructor().newInstance();
        h.world=new World();h.world.level=client.level;
        if(!p.noPlayer){h.world.player=new Body();h.world.player.horizontalCollision=p.wall;}
        client.player=h.world.player;
        h.ticks=p.depth;h.tickLimit=p.observedTicks;h.cursor=p.cursor;h.margin=p.margin;
        h.ice=p.ice;h.previous=decode(p.previous);h.side=p.side;
        h.choices=p.emptyChoices?List.of():choices.stream().map(WalkDispatchProbe::decode).toList();
        var before=new Node(0,p.previousAtPlayer?p.position:p.start,Kind.WALK);
        var current=new Node(1,p.end,p.kind);
        var extra=new Node(2,p.extra,p.second?Kind.SECOND:Kind.JUMP);
        var tail=new Node(3,p.extra.add(0,.25,1),Kind.WALK);
        if(!p.noRoute)h.route=p.cursor>0?List.of(before,current,extra,tail):List.of(current,extra,tail);
        List<Node> upcoming=p.empty?List.of():p.more?List.of(current,extra,tail):List.of(current);
        ArrayList<Vec3> points=new ArrayList<>();
        if(!p.empty){
            points.add(p.nullFirst?null:p.position);
            points.add(p.invalidNext?null:p.end);
            points.add(p.extra);
        }
        var original=new ArrayList<>(points);
        var m=methods.get(p.action);
        Object result=null;
        String fault="ok";
        try{
            result=switch(p.action){
                case INPUT->m.invoke(h,upcoming,p.post);
                case DEFAULT->m.invoke(null,h,upcoming,p.post,p.mask,null);
                case UPDATE,MARKED->m.invoke(h,upcoming);
                case STUCK,SIDE,BLOCKED,JUMP->m.invoke(h);
                case SEARCH->m.invoke(h,upcoming,p.only);
                case SHIFT->m.invoke(h,p.position,p.start,p.end);
                case FLOOR->m.invoke(h,p.position);
                case TRANSLATE->m.invoke(h,points,p.start,p.end);
            };
        }catch(InvocationTargetException e){
            Throwable cause=e.getCause();
            if(cause==FAILURE)fault="injected";
            else if(cause instanceof NullPointerException && p.action==Action.TRANSLATE && p.invalidNext)fault="null-vector";
            else if(cause instanceof NullPointerException && p.nullShape && cause.getMessage().contains("next(...)"))fault="null-shape";
            else if(cause instanceof NullPointerException && p.noVelocity && cause.getMessage().contains("getDeltaMovement(...)"))fault="velocity";
            else throw e;
        }
        check(original.equals(points),"samples changed");
        return new Outcome(result,result==points,held,encode(h.previous),h.side,writes,jumps,timerReads,WalkSegmentProbe.calls,
            contacts,(boolean)get.invoke(simulator),rise.getDouble(null),fault,log);
    }
    public record Trace(int cases,int dispatches,int keyWrites,int jumpWrites,int jumps,int sides,int shifts,int tickSamples,
          int contacts,int timers,int injected,int invalid,int differences,int keyDifferences,String sha256){}
    private static class Matrix {
        final WalkDispatchProbe original,other;
        final MessageDigest digest=MessageDigest.getInstance("SHA-256");
        final Map<Action,Integer> changed=new EnumMap<>(Action.class);
        int cases,dispatches,keyWrites,jumpWrites,jumpPressed,sides,shifts,tickSamples,contacts,timers,injected,invalid;
        int differences,keyDifferences;
        Matrix(Path ref,Path built)throws Exception{
            original=new WalkDispatchProbe(ref);other=built==null?null:new WalkDispatchProbe(built);
        }
        void hash(String text){digest.update(text.getBytes(StandardCharsets.UTF_8));}
        void number(double v){hash(Math.round(v*1e8)+";");}
        Outcome sample(String group,Setup t)throws Exception{
            var a=original.evaluate(t);var b=other==null?a:other.evaluate(t);
            if(!a.equals(b)){
                if(a.held!=b.held)keyDifferences++;
                changed.merge(t.action,1,Integer::sum);
                if(differences++<4)System.out.println("first "+t.action+" "+group+" expected="+a.brief()+" actual="+b.brief());
            }
            if(a.fault.equals("injected"))injected++;
            else if(!a.fault.equals("ok"))invalid++;
            if(t.action==Action.INPUT||t.action==Action.DEFAULT)dispatches++;
            if(a.side!=0 && a.writes>0)sides++;
            if(a.value instanceof Vec3 || a.value instanceof List && !a.same)shifts++;
            keyWrites+=a.writes;jumpWrites+=a.jumps;if(a.jumps>0 && (a.held&16)!=0)jumpPressed++;
            tickSamples+=a.ticks;contacts+=a.contacts;timers+=a.timers;
            hash((++cases)+"|"+group+"|"+t.action+"|"+a.value+"|"+a.same+"|"+a.held+"|"+a.previous+"|"+a.side+"|"+a.blocked+"|"+a.fault+"|");
            number(a.rise);
            for(Object e:a.events){
                if(e instanceof AABB bnd){
                    hash("B");number(bnd.minX);number(bnd.minY);number(bnd.minZ);
                    number(bnd.maxX);number(bnd.maxY);number(bnd.maxZ);
                }else hash(e+"|");
            }
            hash("\n");
            return a;
        }
        void controls()throws Exception{
            var t=new Setup();
            var open=sample("open",t);
            check(open.held==1 && open.jumps==1 && open.ticks>0,open.brief());
            t.end=new Vec3(0,65,2);t.kind=Kind.JUMP;
            var raised=sample("rise",t);
            check(raised.held==17 && raised.jumps==1,raised.brief());
            t.jumpReady=false;
            check(sample("capped",t).held==1,"jump unavailable");
            t.jumpReady=true;t.action=Action.DEFAULT;t.post=false;t.mask=2;
            check(sample("default",t).jumps==1,"default jump");
            t.guard=1;
            var raw=sample("direct-bit",t);
            check(raw.jumps==1,raw.brief());
            t.mask=0;t.post=true;
            check(sample("omit",t).jumps==0,"alternate zero mask");
            t=new Setup();t.action=Action.SIDE;t.guard=1;
            var guard=sample("guard",t);
            check(Boolean.TRUE.equals(guard.value) && guard.ticks==0,guard.brief());
            t=new Setup();t.action=Action.STUCK;t.wall=true;
            check(sample("stuck",t).held==17,"stuck key");
            t.timerReady=false;
            check(sample("wait",t).held==1,"wait before stuck jump");
            t=new Setup();t.action=Action.SEARCH;t.only=true;t.kind=Kind.JUMP;t.end=new Vec3(0,65,5);
            check(sample("limit",t).value instanceof Node,"inclusive search distance");
            t.end=new Vec3(0,65,Math.nextUp(5.0));
            check(sample("outside",t).value==null,"past search");
            t=new Setup();t.action=Action.SHIFT;t.zone=Zone.LEFT;
            var lateral=sample("lateral",t);
            check(lateral.value instanceof Vec3 v && v.x<0 && v.z==0 && v.y==0,lateral.brief());
            t.action=Action.TRANSLATE;
            var moved=sample("translate",t);
            check(!moved.same && ((List<?>)moved.value).getFirst().equals(t.position.add((Vec3)lateral.value)),moved.brief());
            t.zone=Zone.CORRIDOR;
            check(sample("cancel",t).same,"opposing walls");
            t.zone=Zone.RIGHT;t.air=true;
            check(sample("unsupported",t).same,"unsupported shift");
            t=new Setup();t.action=Action.INPUT;t.zone=Zone.CORRIDOR;t.yaw=180;
            var reverse=sample("corridor",t);check(reverse.held==2,reverse.brief());
        }
        void deterministic()throws Exception{
            for(Action action:Action.values())for(int i=0;i<96;i++){
                var t=new Setup();t.action=action;t.held=i%32;t.zone=Zone.values()[i%7];
                t.kind=Kind.values()[i%3];t.timerReady=(i&1)!=0;t.jumpReady=(i&2)!=0;t.post=(i&4)!=0;
                t.mask=i%4;t.guard=i%6==0||i%6==1?1:0;t.wall=(i&8)!=0;t.more=(i&16)!=0;
                t.end=new Vec3(0,64+(i%4)*.25,1+i%5);t.extra=new Vec3(1,65,3);
                t.ice=i%9==1;t.inWater=i%19==0;t.inLava=i%31==1;t.depth=2+i%4;
                t.yaw=(i%16)*22.5f;t.empty=i%17==0;t.emptyChoices=i%23==0;t.wasGrounded=i%7!=0;
                t.obstacle=(i%5)*.25;t.offset=.73;t.only=(i&1)==0;t.second=i%5==0;
                t.noLevel=i%29==0;t.noPlayer=i%31==0;t.noSpeed=i%47==0;
                t.cursor=action==Action.INPUT||action==Action.DEFAULT?0:i%7-2;
                sample("matrix",t);
            }
            for(Zone zone:Zone.values())for(double w:new double[]{.18,.25,.3,.46,.7,.85,Math.nextDown(.85),.9}){
                for(int i=0;i<8;i++){
                    var t=new Setup();t.action=i%2==0?Action.SHIFT:Action.TRANSLATE;
                    t.zone=zone;t.solid=w;t.air=i==3;t.nullFirst=i==5;
                    t.end=i==2?t.start:i>4?new Vec3(1,64,1):t.end;
                    t.position=new Vec3(i%3*.015,64,.015);t.obstacle=i%4*.25;t.offset=.74;
                    sample("faces",t);
                }
            }
        }
        void holdout()throws Exception{
            var random=new Random(0x07af249L);
            for(int i=0;i<950;i++){
                var t=new Setup();t.action=i%5<2?Action.INPUT:i%5==2?Action.DEFAULT:i%5==3?Action.UPDATE:Action.JUMP;
                t.more=random.nextBoolean();t.held=random.nextInt(32);t.mask=random.nextInt(8);t.post=random.nextBoolean();
                t.timerReady=random.nextBoolean();t.jumpReady=random.nextBoolean();t.second=random.nextBoolean();
                t.kind=Kind.values()[random.nextInt(3)];t.cursor=random.nextInt(2);
                t.previous=choices.get(random.nextInt(8));t.side=random.nextInt(-1,2);
                t.zone=Zone.values()[random.nextInt(7)];t.solid=random.nextDouble(.35,.9);
                t.obstacle=random.nextDouble(0,1.42);t.offset=random.nextDouble(.58,2.05);t.step=random.nextFloat(.3F,.9F);
                t.velocity=new Vec3(random.nextDouble(-.1,.1),random.nextDouble(-.03,.08),random.nextDouble(-.1,.13));
                t.yaw=random.nextFloat(-360,360);t.wasGrounded=random.nextBoolean();t.ice=i%7==0;
                t.position=new Vec3(random.nextDouble(-.2,.2),64,random.nextDouble(-.2,.2));
                t.end=new Vec3(random.nextDouble(-1,1),64+i%5*.25,random.nextDouble(.2,3.75));
                t.extra=t.end.add(random.nextDouble(-1,1),random.nextDouble(-.5,1.1),.65);
                t.noRoute=i%17==0;t.previousAtPlayer=i%13==0;t.wall=i%9==0;t.sprint=i%4==0;
                sample("holdout",t);
            }
        }
        void faults()throws Exception{
            for(Action action:Action.values()){
                var t=new Setup();t.action=action;t.zone=Zone.LEFT;t.wall=true;t.depth=2;
                t.kind=Kind.JUMP;t.end=new Vec3(0,65,1);t.more=true;
                var base=sample("baseline",t);
                for(int n=1;n<=base.events.size();n++){
                    t.fail=n;
                    var f=sample("fault",t);
                    check(f.fault.equals("injected") && f.events.size()==n,f.brief());
                }
            }
            var t=new Setup();t.action=Action.TRANSLATE;t.zone=Zone.LEFT;t.invalidNext=true;
            check(sample("null",t).fault.equals("null-vector"),"null vector");
            t=new Setup();t.action=Action.SHIFT;t.nullShape=true;
            check(sample("null",t).fault.equals("null-shape"),"null shape");
            t=new Setup();t.noVelocity=true;
            check(sample("null",t).fault.equals("velocity"),"velocity");
        }
        Trace all()throws Exception{
            controls();deterministic();holdout();faults();
            var trace=new Trace(cases,dispatches,keyWrites,jumpWrites,jumpPressed,sides,shifts,tickSamples,
                contacts,timers,injected,invalid,differences,keyDifferences,HexFormat.of().formatHex(digest.digest()));
            System.out.println("changed "+changed);System.out.println(trace);
            check(differences==0,trace);return trace;
        }
    }
    public static Trace dispatch(Path ref,Path built)throws Exception{return new Matrix(ref,built).all();}
    public static void main(String... args)throws Exception{
        dispatch(Path.of(args[0]),Path.of(args[1]));
        System.out.println("PASS joined WALK dispatch, route geometry, shift validation, key selection and jump");
    }
}
