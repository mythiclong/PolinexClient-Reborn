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
 * Preserve the route decision, circular index, LAST_MINE collection, WARP
 * search and heat and drink transitions. Inputs supply the miner, camera,
 * targets, timers and settings. All state writes occur in projected classes.
 */
public final class GemstoneRouteProbe {
    static final String OWNER="me/octo/client/IIlIIIllllIIlIlIlIllIIlIIlIllIllllIIllIlIIIllllIIllIlIIllllIlllIIIlllIIIIIIIIIIIlIIll";
    static final List<String> log=new ArrayList<>();
    static final NoSuchElementException FAULT=new NoSuchElementException("injected");
    static final RuntimeException BOUND=new RuntimeException("bounded route");
    static ListState route;
    static int guard,scan,flags,failAt,lookups,finishedReads,heat,limit;
    static boolean running,done;
    static double y;
    static void check(boolean ok,Object message){if(!ok)throw new AssertionError(message);}
    static boolean bit(int index){return (flags&(1<<index))!=0;}
    static void note(String op){log.add(op);if(log.size()==failAt)throw FAULT;}
    public static final class Guard {
        public static int d(){note("mode");return guard;}
        public static int c(){note("scan");return scan;}
    }
    public enum Kind {WARP,LAST,OTHER}
    public enum State {HEAT,DRINK,ATTACK,WARP}
    public enum Stage {NONE,OTHER}
    public record Node(int id,Kind type){
        public Kind b(){note("kind/"+id);return type;}
        public BlockPos a(){note("block/"+id);return new BlockPos(id-15,40,id+20);}
        public Vec3 d(){note("center/"+id);return new Vec3(id+.5,40.5,-id);}
    }
    public static final class ListState extends ArrayList<Object> {
        public Object get(int i){
            note("get/"+i);if(++lookups>32)throw BOUND;
            return super.get(i);
        }
        public int size(){note("size");return super.size();}
    }
    public static final class Eyes {public static Vec3 w(){note("player");return new Vec3(3,y,-7);}}
    public static final class Miner {
        public boolean b(){note("active/"+running);return running;}
        public boolean c(){
            boolean value=bit(12)&&finishedReads>0?!done:done;
            finishedReads++;note("finished/"+value);return value;
        }
        public void j(boolean reset){note("stop/"+reset);running=false;done=true;}
        public void c(boolean option){note("option/"+option);}
        public void e(BlockPos p){note("target/"+p);}
        public void e(List<BlockPos> blocks){note("tail/"+blocks);}
        public void c(BlockPos p){note("start/"+p);running=true;done=false;}
    }
    public static final class Miners {
        final Miner miner=new Miner();
        public Miner d(){note("miner");return miner;}
    }
    public static class Base {
        public static final Miners MINERS=new Miners();
        int cursor;
        State state;
        public ArrayList<Object> ac(){note("route");return route;}
        public int a9(){note("cursor/"+cursor);return cursor;}
        public void a(int i){note("select/"+i);cursor=i;}
        public void a(State s){note("state/"+s);state=s;}
        public boolean bs(){note("hostiles");return bit(8);}
        public static boolean a(Base b,Node node,double radius,Vec3 from,int mask,Object marker){
            note("on-point/"+node.id+"/"+radius+"/"+from+"/"+mask+"/"+marker);return bit(2);
        }
    }
    public static final class Hit {}
    public static final class Target {
        public static final Target INSTANCE=new Target();
        public static Hit a(Target t,BlockPos pos,Vec3 from,int mask,Object marker){
            check(t==INSTANCE,"target");note("sight/"+pos+"/"+from+"/"+mask+"/"+marker);
            return bit(3)?new Hit():null;
        }
    }
    public static final class Action {
        public static boolean a(Action a,BlockPos pos,Integer slot,int mask,Object marker){
            check(a==Control.ACTION,"controller");
            note("recover/"+pos+"/"+slot+"/"+mask+"/"+marker);return bit(10);
        }
    }
    public static final class Control {
        public static final Control INSTANCE=new Control();
        static final Action ACTION=new Action();
        public Action f(){note("action");return ACTION;}
    }
    public record Flag(int i){public boolean al(){note("flag/"+i);return bit(i);}}
    public static final class Threshold {public int O(){note("threshold/"+limit);return limit;}}
    public static final class Settings {
        public static final Settings INSTANCE=new Settings();
        public Flag h(){return new Flag(4);}
        public Flag c(){return new Flag(7);}
        public Flag f(){return new Flag(9);}
        public Threshold i(){return new Threshold();}
    }
    public static final class Meter {
        public static final Meter INSTANCE=new Meter();
        public int h(){note("heat/"+heat);return heat;}
    }
    public static final class Slot {}
    public static final class Items {
        public static final Items INSTANCE=new Items();
        public Slot u(){note("coolant");return bit(6)?new Slot():null;}
    }
    public static final class Input {
        public static final Input INSTANCE=new Input();
        public void t(){note("release");}
    }
    public record Timer(String id){
        public boolean a(Number n){note("elapsed/"+id+"/"+n);return bit(5);}
        public void f(){note("reset/"+id);}
    }
    static final Remapper names=new Remapper(ASM9){
        public String map(String name){
            Class<?> c=switch(name){
                case "me/octo/client/llIIllIlIIIIllIIlIIIlIllIllIllIIIllllIIlIIlIlIllIIllIIlIlIIIllllllllIIIIllIIlIIlIlIll$IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI" -> Guard.class;
                case "me/octo/client/IlIlllIIIllllIIIIIlIIIIIIIlIllIlIIIlllIllllIlIlIIIlIlIIllIIllIlIIIlllIIIllllllIIlIlll" -> Node.class;
                case "me/octo/client/IlIllIIllIIIlllIlIIlIlIIIIIIlIIlIIlllIIIlIllIllllIlIIlIIlllIIIllIllIllIIlIIIlllllIllI" -> Kind.class;
                case "me/octo/client/utils/player/IllIIlIIIIlIIIlIlIlllllIIIIlllllIlIllIllIIllIIlllIllllIIIlIIIllIIlIIIIllIlIlIIIlllIll" -> Eyes.class;
                case "me/octo/client/lIllIIIIIlIIllIlllIIlIIIIIlIlIlIlIIIllIIlIlIlIIIIIIlllIIIlIllIlIIlIIllIIllIlIIIIIlIll" -> Base.class;
                case "me/octo/client/lIllIIIIIlIIllIlllIIlIIIIIlIlIlIlIIIllIIlIlIlIIIIIIlllIIIlIllIlIIlIIllIIllIlIIIIIlIll$llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll" -> Miners.class;
                case "me/octo/client/IlIIlIllIlIlllIlIllIIlIIlIlIlIlIlllIIlIIIIIIlIIIIIIIIIlllIIlIIlIIIIIIllIllllIIlllIIIl" -> Miner.class;
                case "me/octo/client/utils/player/llllIllIIlllIllIIlllIllIIIIlIlIIIIIllIIIlIlllIIllIIllllllIlIlllIIIllIlIIlIlIIllIIIIll" -> Target.class;
                case "me/octo/client/utils/player/llllIllIIlllIllIIlllIllIIIIlIlIIIIIllIIIlIlllIIllIIllllllIlIlllIIIllIlIIlIlIIllIIIIll$IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI" -> Hit.class;
                case "me/octo/client/llIlIlIIlIIlIlIllIIIIIIIIlIIIIlIIlIIllllllIIIllIIllllIlIlllIIIIllIIIIlllllIlIIllllIIl" -> Action.class;
                case "me/octo/client/IllllllIllIIIllIllIIlIIIllIllIlIlIlIllllllllIIlllIllllIllIlIIIIlIIlIIIlIIlIlIIlIIIIlI","me/octo/client/IllllllIllIIIllIllIIlIIIllIllIlIlIlIllllllllIIlllIllllIllIlIIIIlIIlIIIlIIlIlIIlIIIIlI$llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll" -> Control.class;
                case "me/octo/client/lllIlIlIIlIIIIIlllllIlIlIIlIIIIllIlIlllIIllIIlIIlIIllIIllllIIIIIlIIlIlllllllIIlIIlllI" -> Settings.class;
                case "me/octo/client/IllIIlllIlIIllIIIlIIIIIIlIIIIIIlIlIlIIlIIlIllIllllIIlIllllllIIlIllIlIlIIIIIllIllIIlIl" -> Flag.class;
                case "me/octo/client/IllIIlIllIIIllIlllllIIlIIIllllIlIllllllIIIllIllIIIIIIIIIIllIIIllIllIlIIllIIlIllIIIIIl" -> Threshold.class;
                case "me/octo/client/utils/lIIllIIIlllIIIlIIIIllllllIIlllIIllllIIIllllllllIIlIIIlllIllllIlllIllIIIIIIllIIIlllIlI" -> Timer.class;
                case "me/octo/client/utils/IllllIIIIIlllIIllIIIIIllIlIllllIIIIllIlIlIIllIIIlllllIIIIIIIIlIIlIlIIIIIlIllIIIlIlIlI" -> Meter.class;
                case "me/octo/client/utils/lIIllIlIIllIIIlIIlIIlIIllIIllIIIllIIIlIlIIlIlIlIlIlIllIllIlIIlIIIllIlIIIlIIlIIlIIIlII" -> Items.class;
                case "me/octo/client/utils/player/IlIllIIllIIIlllIlIIlIlIIIIIIlIIlIIlllIIIlIllIllllIlIIlIIlllIIIllIllIllIIlIIIlllllIllI$llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll" -> Slot.class;
                case "me/octo/client/IllllllIllIIIllIllIIlIIIllIllIlIlIlIllllllllIIlllIllllIllIlIIIIlIIlIIIlIIlIlIIlIIIIlI$IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll" -> State.class;
                case "me/octo/client/IIlIIIllllIIlIlIlIllIIlIIlIllIllllIIllIlIIIllllIIllIlIIllllIlllIIIlllIIIIIIIIIIIlIIll$IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI" -> Stage.class;
                case "me/octo/client/utils/player/llIIlllIIllIlllllllIllIlIIIIllllllIlIlIIllllllIllllIIIIlIIIlllllIlllIlIIlIlIllIIIlIIl" -> Input.class;
                default -> null;
            };
            return c==null?name:c.getName();
        }
        public String mapFieldName(String owner,String name,String desc){
            if(owner.equals("me/octo/client/IlIllIIllIIIlllIlIIlIlIIIIIIlIIlIIlllIIIlIllIllllIlIIlIIlllIIIllIllIllIIlIIIlllllIllI"))return name.equals("lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI")?"WARP":name.equals("IlIIlllIllIIlIlllIlIIlIIlIIIlllIIIllIlIllllllIlllIIIIIIlIlIIIIllIIlllIIlIlIIIIlllllII")?"LAST":name;
            if(owner.equals("me/octo/client/IllllllIllIIIllIllIIlIIIllIllIlIlIlIllllllllIIlllIllllIllIlIIIIlIIlIIIlIIlIlIIlIIIIlI$IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll"))return switch(name){
                case "IIlllllIlIIlIllIllllIlIIlIIIlllllIIllIlIlIlIIIIlllIIlllIllIllIIIIIllllIIIIllllIIlIlII" -> "HEAT";case "IIlllllIlIlIIIIIlIIlllllIIIIllIlIIIIllIIllIIIIllIIIIIIIIlllIllIllIlIllIIlllIlllIlIlll" -> "DRINK";
                case "lIllIIllIlllIlIlllIllIlIlIIIllllllllllIlllIllIlIIlIIlllIlIIlllIlIIIlllIIllIIllIllIlII" -> "WARP";case "IlIIlllIllIIlIlllIlIIlIIlIIIlllIIIllIlIllllllIlllIIIIIIlIlIIIIllIIlllIIlIlIIIIlllllII" -> "ATTACK";default -> name;
            };
            if(owner.equals("me/octo/client/IIlIIIllllIIlIlIlIllIIlIIlIllIllllIIllIlIIIllllIIllIlIIllllIlllIIIlllIIIIIIIIIIIlIIll$IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI"))return name.equals("IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl")?"NONE":name;
            if(owner.equals("me/octo/client/lIllIIIIIlIIllIlllIIlIIIIIlIlIlIlIIIllIIlIlIlIIIIIIlllIIIlIllIlIIlIIllIIllIlIIIIIlIll")&&name.equals("lIllllIlllIIllIllllllIIIIIIIIIIllIIlllIIIlllIIlIIIIllIIllIIllIIllIIIIlllIIIlIlllIlIlI"))return "MINERS";
            if(Set.of("me/octo/client/utils/player/llllIllIIlllIllIIlllIllIIIIlIlIIIIIllIIIlIlllIIllIIllllllIlIlllIIIllIlIIlIlIIllIIIIll","me/octo/client/IllllllIllIIIllIllIIlIIIllIllIlIlIlIllllllllIIlllIllllIllIlIIIIlIIlIIIlIIlIlIIlIIIIlI","me/octo/client/lllIlIlIIlIIIIIlllllIlIlIIlIIIIllIlIlllIIllIIlIIlIIllIIllllIIIIIlIIlIlllllllIIlIIlllI","me/octo/client/utils/IllllIIIIIlllIIllIIIIIllIlIllllIIIIllIlIlIIllIIIlllllIIIIIIIIlIIlIlIIIIIlIllIIIlIlIlI","me/octo/client/utils/lIIllIlIIllIIIlIIlIIlIIllIIllIIIllIIIlIlIIlIlIlIlIlIllIllIlIIlIIIllIlIIIlIIlIIlIIIlII","me/octo/client/utils/player/llIIlllIIllIlllllllIllIlIIIIllllllIlIlIIllllllIllllIIIIlIIIlllllIlllIlIIlIlIllIIIlIIl").contains(owner))return "INSTANCE";
            return name;
        }
    };
    static final class Model extends ClassLoader {
        final Class<?> type;
        final Method decide,wrap,bridge,tail,next,drink,manage;
        final List<Field> fields=new ArrayList<>();
        Model(Path path)throws Exception{
            try(var jar=new JarFile(path.toFile())){
                var c=SnowRouteProbe.body(jar,OWNER,Set.of("lIIlIIIIIIIIIIlIlllIlIlIIlllIlIllIIIIIlllIlIlIlllIIIlIlllllllllllllllllllIIIllIIIlIIl","IIIlIIllIIlIlIlIlllIIIIlIlIIIIlIllllllIIlllIllIlllIlIllIIllllIIIllllIIlIlIllIIIIllIll","llIlllIlIlllllllIlllIIlllIlIIIllllIIlIlIIIIIIIIlIIIIIIIIlIIllIIIIIIIIlIllllIlllIlllIl","lllIIllIIlIIIlllIIlllIIIlIlIllIIIlIIIllIlllIIlIIIlIlIlIIlllIIlllIlIlllIlIIlllIlIIIIIl","llIIIlIIlllllllllllIIllllIllIIIIlIlIIIlIlllIlIllIIlIlIllIlIIllllIllIIlllIlllllllIlIlI",
                        "IllIllIIllIlllIIIllllIllIIIlIIIIllllIIllIlIIIIIIIIlIIllllllIIIllIIIIlIlIlIIlIlIlIlIll","IllIIlIlIlIlIIllIIllIIIIIIIIIlllIIlllIlIllIIlIlllIIIIIlIllllIIlIlIllllIllllllIIIIIllI","llIllllIIlllIlIIllIIIIIIIIIIlIIlIlIllIIlIIlIlIlIllIllllllllIIllllIlIllIllIIIIllIIIlll","lIIIIlIIIIlIIllIlIlIIlIlIlIIlIIlIllIIllllIlIllIllIIllIIIIllllllIlIlIlIIllIIlIIIlIlllI","IIIIIlIIIIllllIlIIIllIIIlIIllIIllIllIIlIIlIllIllIIIIlllIIIlIllIlIllIlllIllIlIllIlllll"),
                        "bp","()V","bq","()V","br","()V","bt","()I","bu","()Ljava/util/List;",
                        "e","(I)I","a","(Lme/octo/client/IIlIIIllllIIlIlIlIllIIlIIlIllIllllIIllIlIIIllllIIllIlIIllllIlllIIIlllIIIIIIIIIIIlIIll;IILjava/lang/Object;)I","a","(Ljava/util/NoSuchElementException;)Ljava/util/NoSuchElementException;");
                c.superName="me/octo/client/lIllIIIIIlIIllIlllIIlIIIIIlIlIlIlIIIllIIlIlIlIIIIIIlllIIIlIllIlIIlIIllIIllIlIIIIIlIll";
                for(var op:SnowRouteProbe.require(c,"<init>","()V").instructions)
                    if(op instanceof MethodInsnNode call)call.owner=c.superName;
                ClassWriter writer=new ClassWriter(ClassWriter.COMPUTE_MAXS);
                c.accept(new ClassRemapper(writer,names));
                byte[] bytes=writer.toByteArray();
                type=defineClass(OWNER.replace('/','.'),bytes,0,bytes.length);
                for(String key:List.of("lIIlIIIIIIIIIIlIlllIlIlIIlllIlIllIIIIIlllIlIlIlllIIIlIlllllllllllllllllllIIIllIIIlIIl","IIIlIIllIIlIlIlIlllIIIIlIlIIIIlIllllllIIlllIllIlllIlIllIIllllIIIllllIIlIlIllIIIIllIll","llIlllIlIlllllllIlllIIlllIlIIIllllIIlIlIIIIIIIIlIIIIIIIIlIIllIIIIIIIIlIllllIlllIlllIl","lllIIllIIlIIIlllIIlllIIIlIlIllIIIlIIIllIlllIIlIIIlIlIlIIlllIIlllIlIlllIlIIlllIlIIIIIl","llIIIlIIlllllllllllIIllllIllIIIIlIlIIIlIlllIlIllIIlIlIllIlIIllllIllIIlllIlllllllIlIlI","IllIllIIllIlllIIIllllIllIIIlIIIIllllIIllIlIIIIIIIIlIIllllllIIIllIIIIlIlIlIIlIlIlIlIll","IllIIlIlIlIlIIllIIllIIIIIIIIIlllIIlllIlIllIIlIlllIIIIIlIllllIIlIlIllllIllllllIIIIIllI","llIllllIIlllIlIIllIIIIIIIIIIlIIlIlIllIIlIIlIlIlIllIllllllllIIllllIlIllIllIIIIllIIIlll",
                        "lIIIIlIIIIlIIllIlIlIIlIlIlIIlIIlIllIIllllIlIllIllIIllIIIIllllllIlIlIlIIllIIlIIIlIlllI","IIIIIlIIIIllllIlIIIllIIIlIIllIIllIllIIlIIlIllIllIIIIlllIIIlIllIlIllIlllIllIlIllIlllll"))fields.add(type.getField(key));
                decide=type.getDeclaredMethod("bp");wrap=type.getDeclaredMethod("e",int.class);
                bridge=type.getDeclaredMethod("a",type,int.class,int.class,Object.class);
                tail=type.getDeclaredMethod("bu");next=type.getDeclaredMethod("bt");
                drink=type.getDeclaredMethod("bq");manage=type.getDeclaredMethod("br");
                for(var f:List.of(decide,wrap,bridge,tail,next,drink,manage))f.setAccessible(true);
            }
        }
        Base create(int initial)throws Exception{
            Base b=(Base)type.getConstructor().newInstance();b.cursor=initial;
            Object[] values={new Vec3(.125,1,-.5),true,true,9,-3,Stage.OTHER,71,5,new Timer("stage"),new Timer("check")};
            for(int i=0;i<fields.size();i++)fields.get(i).set(b,values[i]);
            return b;
        }
        String status(Base b)throws Exception{
            var state=new StringBuilder().append(b.cursor).append('/').append(b.state).append('/').append(running).append('/').append(done);
            for(int i=0;i<8;i++)state.append('/').append(fields.get(i).get(b));
            return state.toString();
        }
    }
    static final double[] LEVELS={39.999999999,40,40.000000001,Double.NaN,Double.POSITIVE_INFINITY,-0.0};
    static final int[] OFFSETS={1,-1,0,6,12,Integer.MIN_VALUE,Integer.MAX_VALUE};
    static ListState waypoints(int variant){
        ListState list=new ListState();
        for(int i=0;i<6;i++)list.add(new Node(i,switch(i){
            case 1,2 -> Kind.LAST;
            case 3,5 -> Kind.WARP;
            default -> Kind.OTHER;
        }));
        switch(variant){
            case 1 -> list.set(1,new Node(1,Kind.WARP));
            case 2 -> list.set(1,null);
            case 3 -> list.set(0,null);
            case 4 -> list.clear();
            case 5 -> list.set(0,"wrong");
            case 6 -> list.set(1,"wrong");
            case 7 -> {list.clear();list.add(new Node(0,Kind.LAST));}
            case 8 -> list.set(1,new Node(1,null));
            case 9 -> list.set(0,new Node(0,Kind.WARP));
            case 10 -> {list.set(4,new Node(4,Kind.LAST));list.set(5,new Node(5,Kind.LAST));}
        }
        return list;
    }
    record Snap(String value,String state,List<String> steps){}
    static Snap run(Model model,int group,int i)throws Exception{
        log.clear();lookups=finishedReads=0;
        // Keep a regular route in the large decision grid. Separate cases
        // exercise repeated, malformed and missing entries against the same code.
        int variant=(group==1||group==2||group==3||group==6)?i%11:0;
        route=waypoints(variant);
        flags=group==0?i:(i*1093+17)&8191;
        running=bit(0);done=bit(1);
        guard=(group==0||group==5)?0:i/11%4==1?1:0;
        scan=(group==0||group==5)?1:i/33%4==3?0:1;
        y=LEVELS[(i/37)%LEVELS.length];
        heat=59+i/41%3;limit=60;
        int cursor=group==0||group==5?0:i%17==14?-1:i%17==13?8:i/121%6;
        failAt=group==5?i%54+1:-1;
        Base macro=model.create(cursor);
        Object value;
        try{
            value=switch(group){
                case 0,1,5 -> model.decide.invoke(macro);
                case 2 -> model.next.invoke(macro);
                case 3 -> model.tail.invoke(macro);
                case 4 -> i%2==0?model.drink.invoke(macro):model.manage.invoke(macro);
                case 6 -> model.bridge.invoke(null,macro,OFFSETS[i%OFFSETS.length],i/3%4,null);
                case 7 -> model.wrap.invoke(macro,OFFSETS[i%OFFSETS.length]);
                default -> throw new AssertionError(group);
            };
        }catch(InvocationTargetException failure){
            Throwable cause=failure.getCause();
            if(cause==FAULT)value="injected";
            else if(cause==BOUND)value="limit";
            else if((group==1||group==2||group==3||group==6)
                    &&(cause instanceof IndexOutOfBoundsException||cause instanceof ClassCastException
                    ||cause instanceof NullPointerException||cause instanceof ArithmeticException)){
                value=cause.getClass().getSimpleName();
            }else throw failure;
        }
        return new Snap(String.valueOf(value),model.status(macro),List.copyOf(log));
    }
    public record Trace(int cases,int ordinary,int recovered,int configured,int waiting,int advanced,int heat,int attacks,
                        int bounded,int interrupted,int invalid,String sha256){}
    public static Trace routes(Path reference,Path other)throws Exception{
        var a=new Model(reference);var b=other==null?null:new Model(other);
        MessageDigest md=MessageDigest.getInstance("SHA-256");
        int[] sizes={8192,1584,1584,1584,128,3240,1056,224};
        int cases=0,recovered=0,configured=0,wait=0,advanced=0,heated=0,attack=0,invalid=0,bounded=0,faults=0;
        int changed=0,ordinary=0,states=0,outputs=0;
        String first=null;
        for(int g=0;g<sizes.length;g++)for(int i=0;i<sizes[g];i++){
            Snap x=run(a,g,i);
            if(b!=null){
                Snap y=run(b,g,i);
                if(!x.equals(y)){
                    changed++;if(g==0)ordinary++;
                    if(!x.state.equals(y.state))states++;
                    if(!x.value.equals(y.value))outputs++;
                    if(first==null){
                        int j=0;
                        while(j<x.steps.size()&&j<y.steps.size()&&x.steps.get(j).equals(y.steps.get(j)))j++;
                        first=g+"/"+i+" at "+j+" "+x.steps.stream().skip(j).limit(3).toList()
                                +" vs "+y.steps.stream().skip(j).limit(3).toList();
                    }
                }
            }
            md.update((g+"/"+i+"/"+x+"\n").getBytes(StandardCharsets.UTF_8));
            cases++;
            if(g==0){
                if(x.steps.stream().anyMatch(s->s.startsWith("recover/")))recovered++;
                else if(x.steps.stream().anyMatch(s->s.startsWith("start/")))configured++;
                else if(x.steps.contains("state/HEAT"))heated++;
                else if(x.steps.contains("state/ATTACK"))attack++;
                else if(x.steps.contains("state/WARP"))advanced++;
                else wait++;
            }
            if(x.value.equals("injected"))faults++;
            if(x.value.equals("limit"))bounded++;
            if(x.value.endsWith("Exception"))invalid++;
        }
        check(changed==0,"changed "+first+" total="+changed+" grid="+ordinary+" states="+states+" outputs="+outputs);
        check(recovered>0&&configured>0&&wait>0&&advanced>0&&heated>0&&attack>0&&bounded>0&&faults>0&&invalid>0,"coverage");
        return new Trace(cases,sizes[0],recovered,configured,wait,advanced,heated,attack,bounded,faults,invalid,
                HexFormat.of().formatHex(md.digest()));
    }
    public static void main(String[] args)throws Exception{
        System.out.println("PASS Gemstone route "+routes(Path.of(args[0]),Path.of(args[1])));
    }
}
