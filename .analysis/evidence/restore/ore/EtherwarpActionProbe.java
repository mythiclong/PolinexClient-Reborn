import java.lang.reflect.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.Path;
import java.security.MessageDigest;
import java.util.*;
import java.util.jar.JarFile;
import net.minecraft.core.BlockPos;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ServerboundUseItemPacket;
import net.minecraft.world.phys.Vec3;
import org.objectweb.asm.*;
import org.objectweb.asm.commons.ClassRemapper;
import org.objectweb.asm.commons.Remapper;
import org.objectweb.asm.tree.*;
import static org.objectweb.asm.Opcodes.*;

/**
 * Enter the original aiming and movement routines and then consume the actual
 * interaction queue. Only a test listener sees the constructed Minecraft packet.
 * World hits, cooldown ages, player changes, input sinks and module callbacks
 * are under fixture control. No client, sockets or physical input are involved.
 */
public final class EtherwarpActionProbe {
    static final String G="me/octo/client/llIlIlIIlIIlIlIllIIIIIIIIlIIIIlIIlIIllllllIIIllIIllllIlIlllIIIIllIIIIlllllIlIIllllIIl", Q="me/octo/client/utils/player/IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll", MATH="me/octo/client/utils/IlIIIllIllIIIIIIIIllIIIIIlIlIIIlIllIlllIlIlIlIIIllIlIIIlIIlIlIllIllIIlllIlllIllllIlIl", ANGLES="me/octo/client/utils/player/lIlIIIlIlIllllllIllllIIIIllIlllIIllIlllIlIIllIlllllllIllIIIIlIIIIIIIIllllIIIlllIlIlII", BLOCKS="me/octo/client/utils/lIllIIlIlIlIlllllIlIIIIlIIlllllllIlllIllIIIlllIIlIIlIllllllllIlIlIlllIlIIIIllIlIIIllI";
    static final BlockPos TARGET=new BlockPos(-13,78,9);
    static final Vec3 AIM=new Vec3(-12.375,79,9.625);
    static final RuntimeException FAULT=new RuntimeException();
    static final List<String> log=new ArrayList<>();
    static final ArrayDeque<Runnable> tasks=new ArrayDeque<>();
    static final Map<String,Boolean> keys=new TreeMap<>();
    static int[] guard;
    static boolean queueMode,hit,shift,sneak,dropOnUse,dropOnPitch,switchOnUse,throwOnClick;
    static int draw,read,mode,timers,mask;
    static long[] ages;
    static BlockPos actual;
    static double angle,range;
    static Vec3 eye,current;
    static String fault;
    static Client client;
    static Macro module;
    static void check(boolean b,Object why){if(!b)throw new AssertionError(why);}
    static void note(String op){
        log.add(op);
        if(op.equals(fault))throw FAULT;
    }
    public static class Base {
        public static final Source RANDOM=new Source();
        public Client a(){note("client");return client;}
    }
    public static final class Source {
        public Draw a(){note("delaySource");return new Draw();}
    }
    public static final class Draw {
        public int nextInt(int bound){note("bound"+bound);check(draw>=0&&draw<bound,"delay");return draw;}
    }
    public static final class Timer {
        final int id;
        public Timer(){id=timers++;}
        Timer(int id){this.id=id;}
        public boolean a(Number ms){
            boolean passed=ages[id]>=ms.longValue();
            note("elapsed"+id+"/"+ms.getClass().getSimpleName()+"/"+ms+"/"+passed);
            return passed;
        }
        public void f(){note("reset"+id);ages[id]=0;}
    }
    public static final class Guard {
        public static int[] l(){note("guard");return guard;}
    }
    public static final class QueueGuard {
        public static Base[] h(){note("mode");return queueMode?new Base[0]:null;}
    }
    public static final class Player {
        public static final Player INSTANCE=new Player();
        public static Vec3 w(){note("origin");return current;}
        public Timer k(){note("playerTimer");return new Timer(11);}
    }
    public static final class Planner {
        public static final Planner INSTANCE=new Planner();
        public Vec3 k(){note("eye");return eye;}
        public double i(){note("range");return range;}
        public Hit a(Vec3 v,float yaw,float pitch,double length){
            check(v==eye,"view");note("trace/"+yaw+"/"+pitch+"/"+length);return new Hit();
        }
    }
    public static final class Hit {
        public boolean a(){note("validHit");return hit;}
        public BlockPos b(){note("block");return actual;}
    }
    public static final class Faces {
        public static final Faces INSTANCE=new Faces();
        public List<Vec3> b(BlockPos b,Vec3 p){
            check(b==TARGET,b);note("sample"+read+"/"+p);
            return (mask&(1<<read++))==0?List.of():List.of(p);
        }
    }
    public static final class Rotation {
        public static final Rotation INSTANCE=new Rotation();
        public static void a(Vec3 point){note("look/"+point);}
        public double c(Vec3 point){note("angle/"+point);return angle;}
    }
    public static final class Keys {
        public static final Keys INSTANCE=new Keys();
        public void p(){
            note("release");
            for(String s:List.of("forward","left","right","backward"))keys.put(s,false);
        }
        public void a(String key,boolean value){note(key+"="+value);keys.put(key,value);}
        public boolean a(String key){note("down/"+key);return sneak;}
    }
    public static class Macro {}
    public static final class Gemstone extends Macro {}
    public enum Reason { FAILSAFE }
    public static final class Modules {
        public static final Modules INSTANCE=new Modules();
        public Macro a(){note("module");return module;}
        public Macro a(Reason reason){note("stop/"+reason);return module;}
        public boolean d(){note("restart");return module!=null;}
    }
    public static final class Tick {}
    public record Button(int code){}
    public static final class Buttons {
        public static final Buttons MOUSE=new Buttons();
        public Button getOrCreate(int code){note("button"+code);return new Button(code);}
    }
    public static final class Input {
        public static void click(Button key){note("click"+key.code);if(throwOnClick)throw FAULT;}
    }
    public interface Sync {void invokeEnsureHasSentCarriedItem();}
    public static final class GameMode implements Sync {
        public void invokeEnsureHasSentCarriedItem(){note("sync");}
    }
    public static final class Client {
        public Actor player;
        public GameMode gameMode;
        final Listener listener=new Listener();
        public Listener getConnection(){note("connection");return mode==2?null:listener;}
        public void execute(Runnable task){note("queued");tasks.add(task);}
    }
    public static final class Actor {
        final int id;
        Actor(int id){this.id=id;}
        public final Menu inventoryMenu=new Menu();
        public boolean isShiftKeyDown(){note("shift");return shift;}
        public float getYRot(){
            note("yaw"+id);
            if(dropOnPitch)client.player=null;
            else if(switchOnUse)client.player=new Actor(3);
            return 23.25f+id;
        }
        public float getXRot(){note("pitch"+id);return -9.75f-id;}
    }
    public static final class Menu {
        public int incrementStateId(){
            note("sequence");if(dropOnUse)client.player=null;else if(switchOnUse)client.player=new Actor(2);
            return ++stateId;
        }
    }
    static int stateId;
    public static final class Listener {
        public void send(Packet<?> packet){
            note("send");
            var use=(ServerboundUseItemPacket)packet;
            note("packet/"+use.getHand()+"/"+use.getSequence()+"/"+use.getYRot()+"/"+use.getXRot());
        }
    }
    static final Remapper names=new Remapper(ASM9){
        public String map(String s){
            Class<?> c=switch(s){
                case "me/octo/client/utils/lllIlIIllIlIIIIIllllIllIlllllIlIIIIIIlIlIllIIlIIlllIllIlllllIIIIIIlIIIIIlIllllIlllIll" -> Base.class;
                case "me/octo/client/utils/lllIlIIllIlIIIIIllllIllIlllllIlIIIIIIlIlIllIIlIIlllIllIlllllIIIIIIlIIIIIlIllllIlllIll$llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll" -> Source.class;
                case "java/security/SecureRandom" -> Draw.class;
                case "me/octo/client/utils/lIIllIIIlllIIIlIIIIllllllIIlllIIllllIIIllllllllIIlIIIlllIllllIlllIllIIIIIIllIIIlllIlI" -> Timer.class;
                case "me/octo/client/IllIllllIlIllIIIlIlIlIllllllllIlIlIIllIIIIIllllIIlllIllIlIlIIIIIlIlllIlllIllIIlllllll" -> Guard.class;
                case "me/octo/client/utils/player/IlIllIIllIIIlllIlIIlIlIIIIIIlIIlIIlllIIIlIllIllllIlIIlIIlllIIIllIllIllIIlIIIlllllIllI$llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll" -> QueueGuard.class;
                case "me/octo/client/utils/player/IllIIlIIIIlIIIlIlIlllllIIIIlllllIlIllIllIIllIIlllIllllIIIlIIIllIIlIIIIllIlIlIIIlllIll" -> Player.class;
                case "me/octo/client/utils/player/llllIllIIlllIllIIlllIllIIIIlIlIIIIIllIIIlIlllIIllIIllllllIlIlllIIIllIlIIlIlIIllIIIIll" -> Planner.class;
                case "me/octo/client/utils/player/llllIllIIlllIllIIlllIllIIIIlIlIIIIIllIIIlIlllIIllIIllllllIlIlllIIIllIlIIlIlIIllIIIIll$IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI" -> Hit.class;
                case "me/octo/client/utils/llIIlIllllIllllIlIIIlllIllllIlllIlIllIIIIlIlIlllIIIllIIlllIIllllIlllIIIllIlIIIIIIIlll" -> Faces.class;
                case "me/octo/client/utils/player/lllIlIIllIlIIIIIllllIllIlllllIlIIIIIIlIlIllIIlIIlllIllIlllllIIIIIIlIIIIIlIllllIlllIll" -> Rotation.class;
                case "me/octo/client/utils/player/llIIlllIIllIlllllllIllIlIIIIllllllIlIlIIllllllIllllIIIIlIIIlllllIlllIlIIlIlIllIIIlIIl" -> Keys.class;
                case "me/octo/client/IllIllIlIIIlIllIllIllllllIlIllllllllIllIIlllIIIIIIIlllIIIllIlIllIIIlllIIllIIIlIIlIIlI" -> Macro.class;
                case "me/octo/client/IIlIIIllllIIlIlIlIllIIlIIlIllIllllIIllIlIIIllllIIllIlIIllllIlllIIIlllIIIIIIIIIIIlIIll" -> Gemstone.class;
                case "me/octo/client/IllIIlIIlIlIlIIIlIlIllIlllIIIllIIIIlllIllIlIIIlIllIIIlIlIlIIIIIIIlllIIIIlIIIIIIlIlIlI$llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll" -> Reason.class;
                case "me/octo/client/IllIIlIIlIlIlIIIlIlIllIlllIIIllIIIIlllIllIlIIIlIllIIIlIlIlIIIIIIIlllIIIIlIIIIIIlIlIlI" -> Modules.class;
                case "me/octo/client/events/impl/llIlIIIIlIlllIIllllIIllIllIIIlIIIIIIIlIIIllIIllIllllllllllIllIIIllIlIlIlIlIIlIIIllIII" -> Tick.class;
                case "com/mojang/blaze3d/platform/InputConstants$Type" -> Buttons.class;
                case "net/minecraft/client/KeyMapping" -> Input.class;
                case "com/mojang/blaze3d/platform/InputConstants$Key" -> Button.class;
                case "net/minecraft/client/Minecraft" -> Client.class;
                case "net/minecraft/client/player/LocalPlayer" -> Actor.class;
                case "net/minecraft/world/inventory/InventoryMenu" -> Menu.class;
                case "net/minecraft/client/multiplayer/ClientPacketListener" -> Listener.class;
                case "net/minecraft/client/multiplayer/MultiPlayerGameMode" -> GameMode.class;
                case "me/octo/client/mixin/accessors/MultiPlayerGameModeAccessor" -> Sync.class;
                default -> null;
            };
            return c==null?s:c.getName();
        }
        public String mapFieldName(String owner,String name,String desc){
            if(owner.equals("me/octo/client/utils/lllIlIIllIlIIIIIllllIllIlllllIlIIIIIIlIlIllIIlIIlllIllIlllllIIIIIIlIIIIIlIllllIlllIll")&&name.equals("IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl"))return "RANDOM";
            if(owner.equals("me/octo/client/IllIIlIIlIlIlIIIlIlIllIlllIIIllIIIIlllIllIlIIIlIllIIIlIlIlIIIIIIIlllIIIIlIIIIIIlIlIlI$llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll")&&name.equals("lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII"))return "FAILSAFE";
            if(Set.of("me/octo/client/utils/player/IllIIlIIIIlIIIlIlIlllllIIIIlllllIlIllIllIIllIIlllIllllIIIlIIIllIIlIIIIllIlIlIIIlllIll","me/octo/client/utils/player/llllIllIIlllIllIIlllIllIIIIlIlIIIIIllIIIlIlllIIllIIllllllIlIlllIIIllIlIIlIlIIllIIIIll","me/octo/client/utils/player/lllIlIIllIlIIIIIllllIllIlllllIlIIIIIIlIlIllIIlIIlllIllIlllllIIIIIIlIIIIIlIllllIlllIll","me/octo/client/utils/player/llIIlllIIllIlllllllIllIlIIIIllllllIlIlIIllllllIllllIIIIlIIIlllllIlllIlIIlIlIllIIIlIIl","me/octo/client/utils/llIIlIllllIllllIlIIIlllIllllIlllIlIllIIIIlIlIlllIIIllIIlllIIllllIlllIIIllIlIIIIIIIlll","me/octo/client/IllIIlIIlIlIlIIIlIlIllIlllIIIllIIIIlllIllIlIIIlIllIIIlIlIlIIIIIIIlllIIIIlIIIIIIlIlIlI").contains(owner)
                    &&(name.equals("IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI")||name.equals("IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl")))return "INSTANCE";
            return name;
        }
    };
    static Model intervening;
    public static void afterPendingRead(){
        if(intervening==null)return;
        Model model=intervening;intervening=null;
        note("between");
        try{
            check((boolean)model.requests.get(2).invoke(model.queue),"interleaved request refused");
        }catch(ReflectiveOperationException e){throw new AssertionError(e);}
    }
    static final class Model extends ClassLoader {
        final Class<?> g,q;
        final Object queue;
        final Method exact,adjacent,aim,fallback,step,tryUse,failure,dispatch;
        final List<Method> requests;
        final List<Field> fields,flags;
        Class<?> put(ClassNode c){
            ClassWriter w=new ClassWriter(ClassWriter.COMPUTE_MAXS);
            c.accept(new ClassRemapper(w,names));
            byte[] data=w.toByteArray();
            return defineClass(c.name.replace('/','.'),data,0,data.length);
        }
        Class<?> project(JarFile jar,String owner,Set<String> methods)throws Exception{
            ClassNode c=SnowRouteProbe.read(jar,owner);
            c.methods.removeIf(m->!methods.contains(m.name+m.desc)
                    &&!(owner.equals(G)&&m.name.startsWith("lambda$")&&m.desc.equals("(Z)V")));
            check(c.methods.stream().map(m->m.name+m.desc).toList().containsAll(methods),owner);
            c.fields.removeIf(f->(f.access&ACC_STATIC)!=0&&(!owner.equals(Q)||f.name.length()<3));
            c.innerClasses.clear();c.nestMembers=null;c.nestHostClass=null;c.interfaces.clear();
            if(owner.equals(Q)){
                MethodNode tick=SnowRouteProbe.require(c,"a","(Lme/octo/client/events/impl/llIlIIIIlIlllIIllllIIllIllIIIlIIIIIIIlIIIllIIllIllllllllllIllIIIllIlIlIlIlIIlIIIllIII;)V");
                // Insert only in this isolated test class. Group 11 schedules a real queue request
                // just after the first pending read. Later stores cannot change the value on the stack.
                AbstractInsnNode first=Arrays.stream(tick.instructions.toArray())
                    .filter(n->n instanceof FieldInsnNode f&&f.getOpcode()==GETSTATIC&&f.owner.equals(Q)
                            &&f.name.equals("lIIIIIIlllIlllllIlllIllIIIlIlllIllIlIllIIIlllIlIllIlIllllllIIlIIlIlllIIIlIIIlIIlIlIIl")&&f.desc.equals("Z")).findFirst().orElseThrow();
                tick.instructions.insert(first,new MethodInsnNode(INVOKESTATIC,"EtherwarpActionProbe",
                        "afterPendingRead","()V",false));
                check(tick.visibleAnnotations!=null&&tick.visibleAnnotations.stream()
                    .anyMatch(a->a.desc.endsWith("/SubscribeEvent;")&&a.values!=null&&a.values.stream()
                        .anyMatch(v->v instanceof String[] e&&e[1].equals("LOWEST"))),"tick priority");
            }
            return put(c);
        }
        void singleton(ClassNode c,String field)throws Exception{
            Class<?> type=put(c);
            type.getDeclaredField(field).set(null,type.getConstructor().newInstance());
        }
        static List<Field> fields(Class<?> type,String...list)throws Exception{
            List<Field> all=new ArrayList<>();
            for(String s:list){
                Field f=type.getDeclaredField(s);f.setAccessible(true);all.add(f);
            }
            return all;
        }
        Model(Path path)throws Exception{
            try(var jar=new JarFile(path.toFile())){
                singleton(SnowRouteProbe.body(jar,MATH,Set.of("IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl"),"a","(Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;)D","d","(D)D"),"IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl");
                singleton(SnowRouteProbe.body(jar,BLOCKS,Set.of("IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI"),"d","(Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/phys/Vec3;"),"IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI");
                project(jar,"me/octo/client/utils/player/lllllIllIlIIllIIlIllllIlIIlIlllllIlIllllIIIlIllIlllllllllIllIIlllIIIIIlIllIIllllIlllI",Set.of("<init>(FF)V","a()F"));
                project(jar,"me/octo/client/utils/player/lIlIIIlIlIllllllIllllIIIIllIlllIIllIlllIlIIllIlllllllIllIIIIlIIIIIIIIllllIIIlllIlIlII$llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll",Set.of("<init>(F)V","c()Lnet/minecraft/world/phys/Vec3;","d()Lnet/minecraft/world/phys/Vec3;"));
                singleton(SnowRouteProbe.body(jar,ANGLES,Set.of("IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI"),"b","(Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;)Lme/octo/client/utils/player/lIlIIIlIlIllllllIllllIIIIllIlllIIllIlllIlIIllIlllllllIllIIIIlIIIIIIIIllllIIIlllIlIlII$llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll;","a","(Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;)Lme/octo/client/utils/player/lllllIllIlIIllIIlIllllIlIIlIlllllIlIllllIIIlIllIlllllllllIllIIlllIIIIIlIllIIllllIlllI;",
                        "a","(D)F"),"IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI");
                q=project(jar,Q,Set.of("<init>()V","g()Lme/octo/client/utils/lIIllIIIlllIIIlIIIIllllllIIlllIIllllIIIllllllllIIlIIIlllIllllIlllIllIIIIIIllIIIlllIlI;","h()Z","a(Lme/octo/client/events/impl/llIlIIIIlIlllIIllllIIllIllIIIlIIIIIIIlIIIllIIllIllllllllllIllIIIllIlIlIlIlIIlIIIllIII;)V","i()Z","j()Z",
                        "k()Z","l()V","m()V","n()V","o()V","p()V","q()V","r()V"));
                g=project(jar,G,Set.of("<init>()V","a(Lnet/minecraft/core/BlockPos;)Z","a(Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/phys/Vec3;Z)V","a(Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/phys/Vec3;ZZZ)V","b(Lnet/minecraft/core/BlockPos;)Z","i()Z",
                        "j()Z","k()V","n()V","a(Z)V","l()V"));
            }
            var ctor=q.getDeclaredConstructor();ctor.setAccessible(true);queue=ctor.newInstance();
            q.getField("IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI").set(null,queue);
            fields(q,"IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll").getFirst().set(null,new Timer(10));
            fields=fields(g,"IIllIlIlIIIIIIIIIlIlIlIIllllIIlllIlllIlIIIlIllIIIIIlllIIIlllIIIIllIlIlllIlIIllIIIlIlI","IlllIIllIlIllIIllIIIIlIlIllIlIIlllIIIIlIIIIIIIIIIlIlIIlllIllIlIlIlIllIIllIIlIIlIllllI","lIllllIIIIIIlIlIIlIIlIlIllIIIlllllIlllIIIIlIlllIIIlIIlIIllllIllllIllIlIIllIlIllIIIlII","IIIllIIlIIlllllIlIlIIIIllIIIIlIlIlllIlIlIlIlIIlIIIlIIllIllIIIIIllllllIlIlIIIIIIIlllll","IIllIIllIllIIlIlIlIllIlIIlIIlIIlIIIIIlIIIIIllIllIIIIIllllIIIlIIllllIIIIllIIllIllIllll");
            flags=fields(q,"lIlIIllIIIIIIIIlIllIllIllIIIlIlllIlIlIllIlIIlllIllIIIllllllIlIlIIlIIIllIIIlIIlIIIIlll","lIIIIIIlllIlllllIlllIllIIIlIlllIllIlIllIIIlllIlIllIlIllllllIIlIIlIlllIIIlIIIlIIlIlIIl","IlIIlllIllIIlIlllIlIIlIIlIIIlllIIIllIlIllllllIlllIIIIIIlIlIIIIllIIlllIIlIlIIIIlllllII","llIllIllIllllllIllIlIIIlIllIIlIlIllIllIllIIIllIIlIlIIIllllllllIllIlllllIlIIlIlIlllllI");
            exact=g.getDeclaredMethod("a",BlockPos.class);
            adjacent=g.getDeclaredMethod("b",BlockPos.class);
            aim=g.getDeclaredMethod("a",BlockPos.class,Vec3.class,boolean.class,boolean.class,boolean.class);
            fallback=g.getDeclaredMethod("a",BlockPos.class,Vec3.class,boolean.class);
            step=g.getDeclaredMethod("k");tryUse=g.getDeclaredMethod("i");failure=g.getDeclaredMethod("n");
            for(Method m:List.of(exact,adjacent,aim,fallback,step,tryUse,failure))m.setAccessible(true);
            dispatch=q.getDeclaredMethod("a",Tick.class);
            requests=List.of(q.getDeclaredMethod("i"),q.getDeclaredMethod("j"),q.getDeclaredMethod("k"));
        }
        String state(Object subject)throws Exception{
            List<Object> state=new ArrayList<>();
            for(Field f:fields)state.add(f.get(subject));
            for(Field f:flags)state.add(f.get(null));
            return state+"/"+Arrays.toString(ages)+"/"+keys+"/"+tasks.size()+"/"+stateId;
        }
    }
    static final double[] ANGLES_TO_TRY={0,Math.nextDown(.25),.25,Math.nextUp(.25),1.99,2,Math.nextUp(2.),
            Double.NaN,-1,Double.POSITIVE_INFINITY,Double.NEGATIVE_INFINITY,.125};
    static final String[] FAULTS={"guard","shift","eye","trace","validHit","block","release","module","sync",
            "sequence","send","mode","connection","origin","queued","restart","delaySource","playerTimer","reset10",
            "left=true","click0","click1","yaw1","pitch1","stop/FAILSAFE","reset1","reset9","client"};
    static final int GROUPS=12,REPEATS=1024;
    static void setup(Model m,Object instance,int group,int seed)throws Exception{
        Random r=new Random(580193L*seed+group*99);
        tasks.clear();keys.clear();log.clear();ages=new long[12];read=0;
        keys.put("forward",true);keys.put("right",true);
        stateId=109;mode=seed%12;
        guard=seed%17==3?null:new int[]{1};queueMode=seed%19!=7;
        shift=r.nextBoolean();sneak=r.nextBoolean();hit=seed%5!=0;
        module=seed%6==0?null:seed%3==1?new Gemstone():new Macro();
        client=new Client();client.player=mode==1?null:new Actor(1);
        client.gameMode=mode==4?null:new GameMode();
        dropOnUse=seed%37==8;dropOnPitch=seed%43==12;switchOnUse=seed%3==0;
        throwOnClick=seed%47==29;
        angle=ANGLES_TO_TRY[seed%ANGLES_TO_TRY.length];
        eye=new Vec3(r.nextDouble()*8,77.27,r.nextDouble()*8);
        current=new Vec3(eye.x,76,eye.z);range=57+seed%7;
        actual=switch(seed%7){
            case 0 -> null;case 1 -> TARGET.above(2);case 2 -> TARGET.above(3);
            case 3 -> TARGET.east();case 4 -> TARGET.offset(-1,-1,2);
            default -> new BlockPos(-13,78,9);
        };
        draw=switch(seed%3){case 1->0;case 2->74;default->r.nextInt(75);};
        mask=switch(seed%8){case 0->0;case 1->0xfffff;case 2->1;case 3->2;default->r.nextInt(1<<20);};
        fault=seed%4==2?FAULTS[(seed/4+group)%FAULTS.length]:null;
        ages[5]=249+r.nextInt(3);ages[6]=199+r.nextInt(3);ages[9]=29999+r.nextInt(3);
        ages[10]=99+r.nextInt(4);ages[11]=99+r.nextInt(4);
        m.fields.get(0).set(instance,seed%5!=1);
        m.fields.get(1).set(instance,Vec3.ZERO);
        m.fields.get(2).set(instance,seed%16);
        m.fields.get(3).set(instance,(seed/8)%4);
        m.fields.get(4).set(instance,(seed/3)%4);
        m.flags.get(0).set(null,100);
        m.flags.get(1).set(null,group==10||(seed&63)==0);
        m.flags.get(2).set(null,group==10||r.nextBoolean());
        m.flags.get(3).set(null,group==10||r.nextBoolean());
    }
    record Snap(String result,List<String> log,String state){}
    static Snap exercise(Model m,int group,int seed)throws Exception{
        timers=0;
        var instance=m.g.getConstructor().newInstance();
        check(timers==10,timers);setup(m,instance,group,seed);
        String result="done";
        try{
            switch(group){
                case 0,1,2 -> {
                    boolean onTarget=(boolean)m.exact.invoke(instance,TARGET);
                    note("target="+onTarget);
                    m.aim.invoke(instance,TARGET,AIM,group==2,onTarget,group==1);
                }
                case 3 -> m.fallback.invoke(instance,TARGET,current,seed%2==0);
                case 4 -> result=String.valueOf(m.tryUse.invoke(instance));
                case 5 -> {
                    for(int j=0;j<17;j++)m.step.invoke(instance);
                }
                case 6 -> {
                    m.failure.invoke(instance);
                    // The action captures the decision. Callback mode is read on the game thread.
                    if((seed&4)!=0)guard=null;
                    if((seed&8)!=0)module=null;
                    while(!tasks.isEmpty())tasks.removeFirst().run();
                }
                case 7,8,9 -> {
                    int first=group-7;
                    result=String.valueOf(m.requests.get(first).invoke(m.queue));
                    note("first="+result);
                    if(seed%3!=0)result+="/"+m.requests.get((first+1+seed%2)%3).invoke(m.queue);
                }
                case 10 -> { if(seed%5==2)queueMode=false; }
                case 11 -> {
                    fault=null;queueMode=true;
                    m.flags.get(1).set(null,false);
                    ages[10]=ages[11]=101;
                    intervening=m;
                }
                default -> throw new AssertionError(group);
            }
            if(group!=6&&group!=5){
                note("drain");
                m.dispatch.invoke(m.queue,group!=11&&seed%113==0?null:new Tick());
                note("again");m.dispatch.invoke(m.queue,new Tick());
            }
        }catch(InvocationTargetException|RuntimeException thrown){
            Throwable e=thrown instanceof InvocationTargetException?thrown.getCause():thrown;
            if(e==FAULT)result="fault";
            else if(e instanceof NullPointerException&&(dropOnUse||dropOnPitch||seed%113==0)){
                if(log.getLast().equals("mode")&&seed%113==0&&e.getMessage()!=null&&e.getMessage().contains("event"))
                    result="null-event";
                else if(log.getLast().equals("client")&&(dropOnUse||dropOnPitch))result="lost-player";
                else throw thrown;
            }else throw thrown;
        }
        check(intervening==null,"unused interleave");
        return new Snap(result,List.copyOf(log),m.state(instance));
    }
    public record Trace(int cases,int sends,int attacks,int uses,int doubleReads,int samples,int nextDirections,
                        int stopped,int restarts,int origins,int faults,int errors,int interleavings,String sha256){}
    public static Trace actions(Path first,Path second)throws Exception{
        Model reference=new Model(first),candidate=second==null?null:new Model(second);
        var digest=MessageDigest.getInstance("SHA-256");
        int interleavings=0,sends=0,attacks=0,uses=0,swaps=0,samples=0,steps=0,stopped=0,restarts=0,origins=0,faults=0,errors=0;
        for(int group=0;group<GROUPS;group++)for(int seed=0;seed<REPEATS;seed++){
            Snap a=exercise(reference,group,seed);
            if(candidate!=null){
                Snap b=exercise(candidate,group,seed);
                if(!a.equals(b))throw new AssertionError("changed "+group+"/"+seed+" "+a+" vs "+b);
            }
            digest.update((group+"/"+seed+"/"+a+"\n").getBytes(StandardCharsets.UTF_8));
            if(a.result.equals("fault"))faults++;
            if(a.result.equals("null-event")||a.result.equals("lost-player"))errors++;
            for(String call:a.log){
                if(call.startsWith("packet/")){
                    sends++;
                    if(call.endsWith("/25.25/-12.75"))swaps++;
                }
                if(call.equals("click0"))attacks++;
                if(call.equals("click1"))uses++;
                if(call.startsWith("sample"))samples++;
                if(group==5&&call.endsWith("=true")&&!call.startsWith("sneak"))steps++;
                if(call.equals("stop/FAILSAFE"))stopped++;
                if(call.equals("restart"))restarts++;
                if(call.equals("origin"))origins++;
                if(call.equals("between"))interleavings++;
            }
        }
        check(sends>0&&attacks>0&&uses>0&&swaps>0&&samples>0&&steps>0&&stopped>0&&restarts>0&&
                origins>0&&faults>0&&errors>0,"coverage");
        return new Trace(GROUPS*REPEATS,sends,attacks,uses,swaps,samples,steps,stopped,restarts,origins,faults,
                errors,interleavings,HexFormat.of().formatHex(digest.digest()));
    }
    public static void main(String[] args)throws Exception{
        System.out.println("PASS Etherwarp action "+actions(Path.of(args[0]),Path.of(args[1])));
    }
}
