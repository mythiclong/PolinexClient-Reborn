import java.lang.reflect.*;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Path;
import java.security.MessageDigest;
import java.util.*;
import java.util.jar.JarFile;
import kotlin.Pair;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;
import org.objectweb.asm.*;
import org.objectweb.asm.commons.ClassRemapper;
import org.objectweb.asm.commons.Remapper;
import org.objectweb.asm.tree.*;
import static org.objectweb.asm.Opcodes.*;

/**
 * Keep the archive's aim grid, yaw and pitch conversion, rounding, normalized
 * rays, block traversal, clearance, ranking and hit objects in one loader.
 * The client, chunk contents, bit sets, aim offsets, sensitivity step and
 * equipment reach are inputs. Bootstrap Minecraft for actual block state ids.
 */
public final class EtherwarpWorldProbe {
    static final String OWNER="me/octo/client/utils/player/llllIllIIlllIllIIlllIllIIIIlIlIIIIIllIIIlIlllIIllIIllllllIlIlllIIIllIlIIlIlIIllIIIIll", HIT="me/octo/client/utils/player/llllIllIIlllIllIIlllIllIIIIlIlIIIIIllIIIlIlllIIllIIllllllIlIlllIIIllIlIIlIlIIllIIIIll$IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI", SELF="EtherwarpWorldProbe";
    static final PrintStream OUT=System.out;
    static final Vec3 START=new Vec3(-16.5,69.5,15.5);
    static final BlockPos ORIGIN=BlockPos.containing(START);
    static final RuntimeException FAULT=new RuntimeException();
    static final Map<BlockPos,BlockState> world=new HashMap<>();
    static final List<String> log=new ArrayList<>();
    static final Client CLIENT=new Client();
    static final Level LEVEL=new Level();
    static final Chunk CHUNK=new Chunk();
    static final Actor ACTOR=new Actor();
    static boolean alternate;
    static int absent,failAt,faultType,reads,rays,angles,bridges;
    static double reach,step;
    static void check(boolean b,Object message){if(!b)throw new AssertionError(message);}
    static BlockState air(){return Blocks.AIR.defaultBlockState();}
    static BlockState solid(){return Blocks.STONE.defaultBlockState();}
    static BlockState plant(){return Blocks.SHORT_GRASS.defaultBlockState();}
    static BlockState water(){return Blocks.WATER.defaultBlockState();}
    public static final class Base {}
    public static final class Guard {
        public static Base[] h(){log.add("guard");return alternate?null:new Base[0];}
    }
    public static final class Client {public Level level;public Actor player;}
    public static final class Actor {
        public float getYRot(){log.add("yaw");return -30.625f;}
        public float getXRot(){log.add("pitch");return 16.25f;}
    }
    public static Client client(){log.add("client");return CLIENT;}
    public static double reach(){log.add("reach");return reach;}
    public static double increment(){log.add("sensitivity");return step;}
    public static final class Level {
        public Chunk getChunk(int x,int z){
            log.add("chunk/"+x+"/"+z);
            if(absent==1||absent==2&&z>0||absent==3&&x<-2)return null;
            return CHUNK;
        }
    }
    public static final class Chunk {
        public BlockState getBlockState(BlockPos p){
            BlockState state=world.getOrDefault(p,air());
            log.add("state/"+p.asLong()+"/"+Block.getId(state));
            if(++reads==failAt){
                if(faultType==0)throw FAULT;
                if(faultType==1)throw new kotlin.NoWhenBranchMatchedException();
                return null;
            }
            return state;
        }
    }
    public static void segment(Vec3 from,Vec3 to){
        rays++;
        log.add("ray/"+from+"/"+to);
    }
    public static void miss(){bridges++;log.add("miss");}
    public static void look(){angles++;log.add("angles");}
    static final Remapper names=new Remapper(ASM9){
        public String map(String name){
            Class<?> type=switch(name){
                case "me/octo/client/utils/lllIlIIllIlIIIIIllllIllIlllllIlIIIIIIlIlIllIIlIIlllIllIlllllIIIIIIlIIIIIlIllllIlllIll" -> Base.class;
                case "me/octo/client/utils/player/IlIllIIllIIIlllIlIIlIlIIIIIIlIIlIIlllIIIlIllIllllIlIIlIIlllIIIllIllIllIIlIIIlllllIllI$llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll" -> Guard.class;
                case "net/minecraft/client/Minecraft" -> Client.class;
                case "net/minecraft/client/player/LocalPlayer" -> Actor.class;
                case "net/minecraft/client/multiplayer/ClientLevel" -> Level.class;
                case "net/minecraft/world/level/chunk/LevelChunk" -> Chunk.class;
                default -> null;
            };
            return type==null?name:type.getName();
        }
    };
    static void supply(ClassNode node,String name,String desc,String callback){
        MethodVisitor mv=node.visitMethod(ACC_PUBLIC,name,desc,null,null);
        mv.visitCode();
        mv.visitMethodInsn(INVOKESTATIC,SELF,callback,desc,false);
        mv.visitInsn(desc.endsWith("D")?DRETURN:ARETURN);
        mv.visitMaxs(2,1);mv.visitEnd();
    }
    static void enter(MethodNode method,String callback,int...slots){
        InsnList code=new InsnList();
        for(int slot:slots)code.add(new VarInsnNode(ALOAD,slot));
        code.add(new MethodInsnNode(INVOKESTATIC,SELF,callback,"("+"Lnet/minecraft/world/phys/Vec3;".repeat(slots.length)+")V",false));
        method.instructions.insert(code);
    }
    static ClassNode retain(JarFile jar,String owner,Set<String> fields,String... methods)throws Exception{
        ClassNode c=SnowRouteProbe.read(jar,owner);
        Set<String> keep=Set.of(methods);
        c.methods.removeIf(m->!keep.contains(m.name+m.desc));
        c.fields.removeIf(f->!fields.contains(f.name));
        check(c.methods.size()==keep.size()&&c.fields.size()==fields.size(),owner);
        for(FieldNode f:c.fields)if((f.access&ACC_STATIC)!=0)f.access=ACC_PUBLIC|ACC_STATIC;
        return c;
    }
    static final class Model extends ClassLoader {
        final Object self,empty;
        final Constructor<?> makeHit;
        final Method trace,project,find,choose,copy,valid,block,state,getAim,setAim,getScore,setScore,pass,clear,mask;
        final BitSet passable=new BitSet(),blocked=new BitSet();
        Class<?> install(ClassNode c){
            c.innerClasses.clear();c.nestHostClass=null;c.nestMembers=null;
            ClassWriter writer=new ClassWriter(ClassWriter.COMPUTE_MAXS);
            c.accept(new ClassRemapper(writer,names));
            byte[] data=writer.toByteArray();
            return defineClass(c.name.replace('/','.'),data,0,data.length);
        }
        void single(ClassNode node,String field)throws Exception{
            var c=install(node);c.getField(field).set(null,c.getConstructor().newInstance());
        }
        Model(Path path)throws Exception{
            try(var jar=new JarFile(path.toFile())){
                single(SnowRouteProbe.body(jar,"me/octo/client/utils/IlIIIllIllIIIIIIIIllIIIIIlIlIIIlIllIlllIlIlIlIIIllIlIIIlIIlIlIllIllIIlllIlllIllllIlIl",Set.of("IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl"),"a","(Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;)D"),"IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl");
                single(SnowRouteProbe.body(jar,"me/octo/client/utils/lIIlIIlllIllIlIIIlIlIIlIlIIllllIIIIlIlIllIlllllllIIllIlllIIllIllIlIlIIllIllIlIIllIlII",Set.of("IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI"),"a","(Lnet/minecraft/world/phys/Vec3;)D","b","(Lnet/minecraft/world/phys/Vec3;)D",
                        "c","(Lnet/minecraft/world/phys/Vec3;)D","e","(Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;","a","(FF)Lnet/minecraft/world/phys/Vec3;"),"IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI");
                var view=install(retain(jar,"me/octo/client/utils/player/lllllIllIlIIllIIlIllllIlIIlIlllllIlIllllIIIlIllIlllllllllIllIIlllIIIIIlIllIIllllIlllI",Set.of("IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl","lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII","IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl"),
                        "<init>(FF)V","a()F","b()F","h()Ljava/lang/String;"));
                view.getField("IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl").set(null,"active");
                var rotation=SnowRouteProbe.body(jar,"me/octo/client/utils/player/lIlIIIlIlIllllllIllllIIIIllIlllIIllIlllIlIIllIlllllllIllIIIIlIIIIIIIIllllIIIlllIlIlII",Set.of("IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI"),"a","(Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;)Lme/octo/client/utils/player/lllllIllIlIIllIIlIllllIlIIlIlllllIlIllllIIIlIllIlllllllllIllIIlllIIIIIlIllIIllllIlllI;","a","(D)F","b","(FF)Lme/octo/client/utils/player/lllllIllIlIIllIIlIllllIlIIlIlllllIlIllllIIIlIllIlllllllllIllIIlllIIIIIlIllIIllllIlllI;");
                supply(rotation,"a","()Lnet/minecraft/client/Minecraft;","client");
                supply(rotation,"m","()D","increment");
                enter(SnowRouteProbe.require(rotation,"a","(Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;)Lme/octo/client/utils/player/lllllIllIlIIllIIlIllllIlIIlIlllllIlIllllIIIlIllIlllllllllIllIIlllIIIIIlIllIIllllIlllI;"),"look");
                single(rotation,"IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI");
                install(SnowRouteProbe.read(jar,"me/octo/client/utils/player/llllIllIIlllIllIIlllIllIIIIlIlIIIIIllIIIlIlllIIllIIllllllIlIlllIIIllIlIIlIlIIllIIIIll$IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll"));
                install(SnowRouteProbe.read(jar,"me/octo/client/utils/player/llllIllIIlllIllIIlllIllIIIIlIlIIIIIllIIIlIlllIIllIIllllllIlIlllIIIllIlIIlIlIIllIIIIll$llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll"));
                var data=retain(jar,HIT,Set.of("lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII","IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl","lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI","IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII","IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI","IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl","IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll"),
                        "<init>(ZLnet/minecraft/core/BlockPos;Lnet/minecraft/world/level/block/state/BlockState;)V","a()Z","b()Lnet/minecraft/core/BlockPos;","c()Lnet/minecraft/world/level/block/state/BlockState;","d()Lnet/minecraft/world/phys/Vec3;","a(Lnet/minecraft/world/phys/Vec3;)V","e()I","a(I)V",
                        "i()Lme/octo/client/utils/player/llllIllIIlllIllIIlllIllIIIIlIlIIIIIllIIIlIlllIIllIIllllllIlIlllIIIllIlIIlIlIIllIIIIll$IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI;","a(ZLnet/minecraft/core/BlockPos;Lnet/minecraft/world/level/block/state/BlockState;)Lme/octo/client/utils/player/llllIllIIlllIllIIlllIllIIIIlIlIIIIIllIIIlIlllIIllIIllllllIlIlllIIIllIlIIlIlIIllIIIIll$IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI;","a(Lme/octo/client/utils/player/llllIllIIlllIllIIlllIllIIIIlIlIIIIIllIIIlIlllIIllIIllllllIlIlllIIIllIlIIlIlIIllIIIIll$IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI;ZLnet/minecraft/core/BlockPos;Lnet/minecraft/world/level/block/state/BlockState;ILjava/lang/Object;)Lme/octo/client/utils/player/llllIllIIlllIllIIlllIllIIIIlIlIIIIIllIIIlIlllIIllIIllllllIlIlllIIIllIlIIlIlIIllIIIIll$IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI;");
                enter(SnowRouteProbe.require(data,"i","()Lme/octo/client/utils/player/llllIllIIlllIllIIlllIllIIIIlIlIIIIIllIIIlIlllIIllIIllllllIlIlllIIIllIlIIlIlIIllIIIIll$IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI;"),"miss");
                Class<?> hit=install(data);
                Class<?> companion=install(retain(jar,"me/octo/client/utils/player/llllIllIIlllIllIIlllIllIIIIlIlIIIIIllIIIlIlllIIllIIllllllIlIlllIIIllIlIIlIlIIllIIIIll$IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI$llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll",Set.of(),"<init>()V","<init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V","a()Lme/octo/client/utils/player/llllIllIIlllIllIIlllIllIIIIlIlIIIIIllIIIlIlllIIllIIllllllIlIlllIIIllIlIIlIlIIllIIIIll$IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI;"));
                makeHit=hit.getConstructor(boolean.class,BlockPos.class,BlockState.class);
                empty=makeHit.newInstance(false,null,null);
                hit.getField("IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll").set(null,empty);
                hit.getField("IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl").set(null,companion.getConstructor(kotlin.jvm.internal.DefaultConstructorMarker.class).newInstance((Object)null));
                copy=hit.getMethod("a",hit,boolean.class,BlockPos.class,BlockState.class,int.class,Object.class);
                valid=hit.getMethod("a");block=hit.getMethod("b");state=hit.getMethod("c");
                getAim=hit.getMethod("d");setAim=hit.getMethod("a",Vec3.class);
                getScore=hit.getMethod("e");setScore=hit.getMethod("a",int.class);

                ClassNode c=SnowRouteProbe.body(jar,OWNER,Set.of("IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI","llIIlIIIlIlIlIIIllIlIlllllllllIllIlIlIIIlIlIllIllIIIllIIlllllIIllIlIIlIllllIlIllIlllI","IllIlllIlIIlIlIllIlllIlIlIIIIIIIllllllIIIIIllIIIlIlIllllIlllIllIllllIllllIlllllIllIIl","IlIlIlIIIIIlIllllllIllIIIIllIlIIlIIIlllllIllIIlIIlIIIllIlIlIIllIlIIllIIllllIlIIllIlIl","IIllllIllllIIIIllIIlIllIIlIllIlIlllIlIlIlIIIllIllIllIllIlIIIlllIlllIlIllllIlIIlIIllll"),
                        "b","(Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;","a","(Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/phys/Vec3;D)Lnet/minecraft/world/phys/Vec3;","b","(Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/phys/Vec3;D)Ljava/util/List;","a","(Lnet/minecraft/core/BlockPos;Lnet/minecraft/core/Direction;DDD)Lnet/minecraft/world/phys/Vec3;","a","(Ljava/util/List;Lnet/minecraft/core/BlockPos;)Lme/octo/client/utils/player/llllIllIIlllIllIIlllIllIIIIlIlIIIIIllIIIlIlllIIllIIllllllIlIlllIIIllIlIIlIlIIllIIIIll$IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI;",
                        "a","(Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/core/BlockPos;)D","a","(Lme/octo/client/utils/player/llllIllIIlllIllIIlllIllIIIIlIlIIIIIllIIIlIlllIIllIIllllllIlIlllIIIllIlIIlIlIIllIIIIll;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/core/BlockPos;)D","m","()[Lkotlin/Pair;","a","(Lnet/minecraft/world/phys/Vec3;DLnet/minecraft/core/BlockPos;FF)Z","b","(Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;)I",
                        "a","(Lkotlin/NoWhenBranchMatchedException;)Lkotlin/NoWhenBranchMatchedException;","a","(Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;)Lme/octo/client/utils/player/llllIllIIlllIllIIlllIllIIIIlIlIIIIIllIIIlIlllIIllIIllllllIlIlllIIIllIlIIlIlIIllIIIIll$IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI;","a","(Lnet/minecraft/world/phys/Vec3;FFD)Lme/octo/client/utils/player/llllIllIIlllIllIIlllIllIIIIlIlIIIIIllIIIlIlllIIllIIllllllIlIlllIIIllIlIIlIlIIllIIIIll$IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI;","a","(Lnet/minecraft/world/level/block/state/BlockState;)Z","b","(Lnet/minecraft/world/level/block/state/BlockState;)Z","l","()Ljava/util/BitSet;");
                supply(c,"i","()D","reach");
                supply(c,"a","()Lnet/minecraft/client/Minecraft;","client");
                enter(SnowRouteProbe.require(c,"a","(Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;)Lme/octo/client/utils/player/llllIllIIlllIllIIlllIllIIIIlIlIIIIIllIIIlIlllIIllIIllllllIlIlllIIIllIlIIlIlIIllIIIIll$IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI;"),"segment",1,2);
                Class<?> type=install(c);
                self=type.getConstructor().newInstance();
                type.getField("IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI").set(null,self);
                type.getField("llIIlIIIlIlIlIIIllIlIlllllllllIllIlIlIIIlIlIllIllIIIllIIlllllIIllIlIIlIllllIlIllIlllI").set(null,new Pair[]{new Pair<>(0f,0f),new Pair<>(.5f,.5f),new Pair<>(-1f,1.25f)});
                type.getField("IllIlllIlIIlIlIllIlllIlIlIIIIIIIllllllIIIIIllIIIlIlIllllIlllIllIllllIllllIlllllIllIIl").set(null,new Pair[]{new Pair<>(0f,-1f),new Pair<>(1f,.5f)});
                type.getField("IlIlIlIIIIIlIllllllIllIIIIllIlIIlIIIlllllIllIIlIIlIIIllIlIlIIllIlIIllIIllllIlIIllIlIl").set(null,passable);type.getField("IIllllIllllIIIIllIIlIllIIlIllIlIlllIlIlIlIIIllIllIllIllIlIIIlllIlllIlIllllIlIIlIIllll").set(null,blocked);
                install(SnowRouteProbe.read(jar,"me/octo/client/utils/player/llllIllIIlllIllIIlllIllIIIIlIlIIIIIllIIIlIlllIIllIIllllllIlIlllIIIllIlIIlIlIIllIIIIll$IIlllIlIIIlllllllIIlllllIIIlIIllIIlllIlllllIIlIllllIIlllIIllllIIlIlIllllIllIlllllIlll"));
                trace=type.getDeclaredMethod("a",Vec3.class,Vec3.class);
                project=type.getMethod("a",Vec3.class,float.class,float.class,double.class);
                find=type.getDeclaredMethod("b",BlockPos.class,Vec3.class);
                choose=type.getDeclaredMethod("a",BlockPos.class,Vec3.class,double.class);
                pass=type.getMethod("a",BlockState.class);clear=type.getMethod("b",BlockState.class);
                mask=type.getMethod("l");
                for(Method method:List.of(trace,find,choose))method.setAccessible(true);
                check(mask.invoke(self)==passable,"state table identity");
            }
        }
        String describe(Object result)throws Exception{
            if(result==empty)return "MISS";
            return valid.invoke(result)+"/"+block.invoke(result)+"/"+state.invoke(result)+"/"+getAim.invoke(result)+"/"+getScore.invoke(result);
        }
    }
    record Snap(String outcome,List<String> log,int reads,int rays,int angles,int bridges){}
    static final double[] lengths={0,1.0/3,Math.nextDown(1.0/3),.5,1,1.25,4.5,15,57,96,204,402,-1,Double.NaN};
    static final float[] yaw={0,90,-90,180,45,-45,135,-125.75f,270};
    static final float[] pitch={0,45,-45,90,-90,15.5f,89.5f,-89.5f};
    static void prepare(Model model,int group,int i){
        world.clear();log.clear();reads=rays=angles=bridges=0;
        alternate=group==0?(i&16)!=0:group==1?(i&32)!=0:i%47==13;
        CLIENT.level=group!=5&&i%109==103?null:LEVEL;
        CLIENT.player=i%11==6?null:ACTOR;
        absent=group==2&&i%13==8?1+(i/13)%3:0;
        failAt=group==2&&i%17==10?1+(i/17)%6:0;
        faultType=(i/43)%3;
        step=i%7==1?0:i%7==2?5.5:.15;
        reach=i%5==4?0:12;
        model.passable.clear();model.blocked.clear();
        for(BlockState state:List.of(air(),plant(),water()))model.passable.set(Block.getId(state));
        model.blocked.set(Block.getId(water()));
    }
    static Object direct(Model m,int i)throws Exception{
        int dx=i%3-1,dy=(i/3)%3-1,dz=(i/9)%3-1;
        double length=lengths[i/27%lengths.length];
        Vec3 start=switch((i/27/lengths.length)%4){
            case 0 -> START;
            case 1 -> new Vec3(-16,69,16);
            case 2 -> new Vec3(-16.00001,69.9999,15.99);
            default -> new Vec3(0.5,-64.5,-.5);
        };
        BlockPos base=BlockPos.containing(start);
        BlockPos end=base.offset(dx,dy,dz);
        switch((i/23)%8){
            case 0 -> world.put(base,solid());
            case 1 -> {world.put(base,solid());world.put(base.above(),water());}
            case 2 -> {world.put(base,solid());world.put(base.above(2),solid());}
            case 3 -> {world.put(base,plant());world.put(end,solid());}
            case 4 -> {world.put(base,water());world.put(end,solid());world.put(end.above(2),plant());}
            case 5 -> world.put(base.offset(dx,0,0),solid());
            case 6 -> world.put(base.offset(dx*5,dy*5,dz*5),solid());
        }
        return m.trace.invoke(m.self,start,start.add(dx*length,dy*length,dz*length));
    }
    static Snap run(Model m,int group,int i)throws Exception{
        prepare(m,group,i);
        String answer;
        try{
            switch(group){
                case 0 -> {
                    Object source=m.makeHit.newInstance(true,ORIGIN,solid());
                    m.setAim.invoke(source,START);m.setScore.invoke(source,999);
                    Object copied=m.copy.invoke(null,(i&64)==0?source:null,false,ORIGIN.above(),water(),(i&8)==0?i&7:i|~7,null);
                    check(copied!=source,"copy identity");
                    answer=m.describe(copied)+"/"+m.describe(source);
                }
                case 1 -> {
                    BlockState s=new BlockState[]{air(),plant(),solid(),water(),null}[i%5];
                    if(s!=null){
                        m.passable.set(Block.getId(s),(i&8)!=0);
                        m.blocked.set(Block.getId(s),(i&16)!=0);
                    }
                    answer=m.pass.invoke(m.self,s)+"/"+m.clear.invoke(m.self,s);
                }
                case 2 -> answer=m.describe(direct(m,i));
                case 3 -> {
                    for(int x=-3;x<=3;x++)for(int z=-3;z<=3;z++)world.put(ORIGIN.offset(x,-2,z),solid());
                    world.put(ORIGIN.east(3),solid());world.put(ORIGIN.south(2),solid());
                    if(i%5==0)world.put(ORIGIN.east(3).above(),water());
                    Vec3 start=i%127==18?null:i%63==12?Vec3.ZERO:START;
                    answer=m.describe(m.project.invoke(m.self,start,yaw[i%yaw.length],pitch[i/yaw.length%pitch.length],
                            lengths[i/yaw.length/pitch.length%lengths.length]));
                }
                case 4,5 -> {
                    BlockPos target=ORIGIN.offset(3+i%3,i%4-2,i%5-2);
                    world.put(target,solid());
                    if(i%7==2)world.put(target.above(2),water());
                    if(i%7==1)world.put(target.above(),solid());
                    if(i%7==3)world.put(target.above(),plant());
                    if(i%7==4)world.put(ORIGIN.east(),solid());
                    if(i%7==6)world.put(ORIGIN.east(),water());
                    Object choice=group==4?m.choose.invoke(m.self,target,START,.4):m.find.invoke(m.self,target,START);
                    answer=String.valueOf(choice);
                }
                default -> throw new AssertionError(group);
            }
        }catch(InvocationTargetException e){
            Throwable cause=e.getCause();
            if(cause==FAULT)answer="fault";
            else if(cause instanceof kotlin.NoWhenBranchMatchedException&&faultType==1&&reads==failAt&&reads>0)answer="branch";
            else if(cause instanceof NullPointerException&&(
                    group==0&&i>=64||group==1&&i%5==4||group==2&&faultType==2&&reads==failAt&&reads>0||group==3&&i%127==18))
                answer="null-input";
            else throw e;
        }
        return new Snap(answer,List.copyOf(log),reads,rays,angles,bridges);
    }
    public record Trace(int cases,int reads,int rays,int angles,int bridges,int valid,int rejected,int selected,
                        int faults,int invalid,String sha256){}
    public static Trace rays(Path archive,Path next)throws Exception{
        Model reference=new Model(archive),candidate=next==null?null:new Model(next);
        MessageDigest digest=MessageDigest.getInstance("SHA-256");
        int[] sizes={128,96,4536,2016,126,7};
        int cases=0,total=0,segments=0,views=0,misses=0,ok=0,rejected=0,selected=0,faults=0,invalid=0;
        int changed=0,results=0,defaults=0,forward=0;
        String first=null;
        for(int group=0;group<sizes.length;group++)for(int i=0;i<sizes[group];i++){
            Snap a=run(reference,group,i);
            if(candidate!=null){
                Snap b=run(candidate,group,i);
                if(!a.equals(b)){
                    changed++;
                    if(!a.outcome.equals(b.outcome))results++;
                    if(group==0)defaults++;
                    if(a.bridges!=b.bridges)forward++;
                    if(first==null)first=group+"/"+i+" "+a.outcome+" vs "+b.outcome;
                }
            }
            digest.update((group+"/"+i+"/"+a+"\n").getBytes(StandardCharsets.UTF_8));
            cases++;total+=a.reads;segments+=a.rays;views+=a.angles;misses+=a.bridges;
            if(a.outcome.equals("null-input"))invalid++;
            else if(a.outcome.equals("fault")||a.outcome.equals("branch"))faults++;
            else if(group>=4&&!a.outcome.equals("null"))selected++;
            else if(group>=2&&a.outcome.startsWith("true/"))ok++;
            else if(group>=2&&a.outcome.startsWith("false/"))rejected++;
        }
        Trace report=new Trace(cases,total,segments,views,misses,ok,rejected,selected,faults,invalid,
                HexFormat.of().formatHex(digest.digest()));
        check(ok>0&&rejected>0&&selected>0&&faults>0&&invalid>0&&misses>0&&views>0,report);
        check(changed==0,"changed "+first+" total="+changed+" results="+results+" defaults="+defaults+" forward="+forward);
        return report;
    }
    public static void main(String[] args)throws Exception{
        net.minecraft.SharedConstants.tryDetectVersion();
        net.minecraft.server.Bootstrap.bootStrap();
        OUT.println("PASS Etherwarp world "+rays(Path.of(args[0]),Path.of(args[1])));
    }
}
