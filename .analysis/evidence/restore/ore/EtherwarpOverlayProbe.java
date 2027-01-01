import java.io.PrintStream;
import java.lang.reflect.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.Path;
import java.security.MessageDigest;
import java.util.*;
import java.util.jar.JarFile;
import net.minecraft.core.BlockPos;
import net.minecraft.core.component.DataComponents;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket.PosRot;
import net.minecraft.network.protocol.game.ServerboundUseItemPacket;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.component.CustomData;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;
import org.objectweb.asm.*;
import org.objectweb.asm.commons.ClassRemapper;
import org.objectweb.asm.commons.Remapper;
import org.objectweb.asm.tree.*;
import static org.objectweb.asm.Opcodes.*;

/**
 * Exercise both overlay subscribers, the captured Runnable, main hand tags and
 * landing geometry. Draw operations and outgoing packets are observed entirely
 * in memory. The crosshair hit is an input to the render event, not a write to
 * the overlay field. The two events run against the same module instance.
 */
public final class EtherwarpOverlayProbe {
    static final PrintStream OUT=System.out;
    static final String SELF="EtherwarpOverlayProbe",OWNER="me/octo/client/IIlIIlIlIlIlllIllIIllIllllIIlllIlIIllIIlIIlIIlIlllllIIllIllllIIlllIlIIIllllIIlIlIIlll",HIT="me/octo/client/utils/player/llllIllIIlllIllIIlllIllIIIIlIlIIIIIllIIIlIlllIIllIIllllllIlIlllIIIllIlIIlIlIIllIIIIll$IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI",TARGET="me/octo/client/utils/player/llllIllIIlllIllIIlllIllIIIIlIlIIIIIllIIIlIlllIIllIIllllllIlIlllIIIllIlIIlIlIIllIIIIll";
    static final List<String> log=SnowRouteProbe.log;
    static final BlockPos POS=new BlockPos(-18,70,22);
    static final RuntimeException FAULT=new RuntimeException();
    static final Client CLIENT=new Client();
    static final Actor A=new Actor(1), B=new Actor(2);
    static final Listener LISTENER=new Listener();
    static final List<Runnable> queue=new ArrayList<>();
    static Object projected;
    static ItemStack hand;
    static boolean shift,sneak,alternate,showMiss,terrainAlternate;
    static int mode,fault,draws,queued,packets,moved,stopped,calls,swap;
    static void check(boolean ok,Object reason){if(!ok)throw new AssertionError(reason);}
    public static void mark(String op){log.add(op);}
    public static final class Frame {}
    public static final class Use {
        public final Packet<?> packet;
        Use(Packet<?> packet){this.packet=packet;}
    }
    public static final class Base {}
    public static final class Guard {
        public static String l(){mark("guard");return alternate?"alt":null;}
        public static Base[] h(){mark("terrain");return terrainAlternate?null:new Base[0];}
    }
    public static final class Keys {
        public static final Keys INSTANCE=new Keys();
        public boolean a(String key){mark(key);return sneak;}
    }
    public static final class Color {
        public static final Color INVALID=new Color(0x778899);
        final int value;
        public Color(int value){this.value=value;}
        public int o(){mark("color/"+value);return value;}
        public Color a(float f){mark("alpha/"+f);return new Color(value^0x53000000);}
    }
    public record Paint(int value) {}
    public static final class Options {
        static final Options INSTANCE=new Options();
        public static Options a(){return INSTANCE;}
        public static Options b(){return INSTANCE;}
        public static Options c(){return INSTANCE;}
        public boolean ae(){mark("show");return showMiss;}
        public int x(){mark("mode");return mode;}
        public int j(){mark("rgb");return 0x123456;}
    }
    public static final class Draw {
        public static void a(BlockPos block,Paint fill,Paint outline,float width,Paint side,Paint top,
                             float scale,boolean z,float offset,int mask,Object unused){
            check(side==null&&top==null&&scale==0&&!z&&offset==0&&unused==null,"defaults");
            mark("draw/"+block+"/"+fill+"/"+outline+"/"+width+"/"+mask);
            draws++;
        }
    }
    public static final class Window {}
    public static final class Client {
        public Window screen;
        public Actor player;
        public SnowRouteProbe.Level level;
        public void executeIfPossible(Runnable action){
            mark(action==null?"empty-task":"queue");
            if(fault==1)throw FAULT;
            if(action!=null){queued++;queue.add(action);}
        }
    }
    public static Client client(){
        if(++calls==swap)CLIENT.player=null;
        mark("client/"+(CLIENT.player==null?0:CLIENT.player.id));
        return CLIENT;
    }
    public static final class Actor {
        final int id;
        public Listener connection;
        Actor(int id){this.id=id;}
        public ItemStack getMainHandItem(){mark("held");return hand;}
        public boolean isShiftKeyDown(){mark("shift");return shift;}
        public float getYRot(){mark("yaw/"+id);return id*57.5f;}
        public float getXRot(){mark("pitch/"+id);return id*-31.125f;}
        public boolean onGround(){mark("ground/"+id);return id==2;}
        public void setPos(double x,double y,double z){
            mark("position/"+id+"/"+x+"/"+y+"/"+z);moved++;
            if(fault==3)throw FAULT;
        }
        public void setDeltaMovement(double x,double y,double z){
            mark("delta/"+id+"/"+x+"/"+y+"/"+z);stopped++;
        }
    }
    public static final class Listener {
        public void send(Packet<?> packet){
            PosRot p=(PosRot)packet;
            mark("send/"+p.getX(0)+"/"+p.getY(0)+"/"+p.getZ(0)+"/"+p.getYRot(0)+"/"+p.getXRot(0)
                    +"/"+p.isOnGround()+"/"+p.horizontalCollision());
            packets++;if(fault==2)throw FAULT;
        }
    }
    public static Object crosshair(double reach){mark("trace/"+reach);return projected;}
    static final Remapper names=new Remapper(ASM9){
        public String map(String owner){
            Class<?> type=switch(owner){
                case "me/octo/client/lIIllIlllllllIIlIllIIIIIIllIlIlllIIIIlIIlIllIlllIllIllIlIlllIlIIlIIIlIIIlllIIllllIIIl$llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll","me/octo/client/utils/player/IlIllIIllIIIlllIlIIlIlIIIIIIlIIlIIlllIIIlIllIllllIlIIlIIlllIIIllIllIllIIlIIIlllllIllI$llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll" -> Guard.class;
                case "me/octo/client/utils/lllIlIIllIlIIIIIllllIllIlllllIlIIIIIIlIlIllIIlIIlllIllIlllllIIIIIIlIIIIIlIllllIlllIll" -> Base.class;
                case "me/octo/client/utils/player/llIIlllIIllIlllllllIllIlIIIIllllllIlIlIIllllllIllllIIIIlIIIlllllIlllIlIIlIlIllIIIlIIl" -> Keys.class;
                case "me/octo/client/IIIIIlIllllIlIIlIlllIIlIlllllIlllIlIlIlIIIlIlIlllllIIlIllIIIIlIlIlIIIIIIllIlIllIlIlll","me/octo/client/IllIIlllIlIIllIIIlIIIIIIlIIIIIIlIlIlIIlIIlIllIllllIIlIllllllIIlIllIlIlIIIIIllIllIIlIl","me/octo/client/llllIIllIIlIlIlIIIllIlIllIIlIlllllIIlllllIIIlIllIlIIllllIlIIIIllIlIlIllIIlllIlIIlllII","me/octo/client/lIIlIlIIlIIIlIlIlIIlllIllIllllIlllIlIIIllIlIlIllIlIIIIlllIlIlIlIIlIlllIIIIIllIllllIII" -> Options.class;
                case "me/octo/client/utils/llIIIIlIIIllIIllIllIIllIlIIlIlIlllIlllIlIlIlIIlIlIIIIllllllIllIIIIlIllIllIIIlIIlIllll" -> Color.class;
                case "me/octo/client/llllllIllIlllIllIllllIIllIlllIIIlIIIlllIIllIIIIllIIlllIIlIlIllIllIIIlIllIIIIllIIlIIll" -> Paint.class;
                case "me/octo/client/IIIIIlIllIlllIlllIIIIlIIIIlIllllIIllIIIIIlllIllIllllIIllllIllllllIIIIIlIlIlIIlIlIIIll" -> Draw.class;
                case "me/octo/client/events/impl/IlIIIllIllIIIIIIIIllIIIIIlIlIIIlIllIlllIlIlIlIIIllIlIIIlIIlIlIllIllIIlllIlllIllllIlIl" -> Frame.class;
                case "me/octo/client/events/impl/IlIIIlIlIIlIlllIlIIlIIllIllIlllllIIIlIllllIlIIIlIlIlllllIIIIIllIlllIlIlllllIlllIlIIll" -> Use.class;
                case "net/minecraft/client/Minecraft" -> Client.class;
                case "net/minecraft/client/player/LocalPlayer" -> Actor.class;
                case "net/minecraft/client/gui/screens/Screen" -> Window.class;
                case "net/minecraft/client/multiplayer/ClientPacketListener" -> Listener.class;
                case "net/minecraft/client/multiplayer/ClientLevel" -> SnowRouteProbe.Level.class;
                default -> null;
            };
            return type==null?owner:type.getName();
        }
        public String mapFieldName(String owner,String name,String desc){
            if(owner.equals("me/octo/client/utils/player/llIIlllIIllIlllllllIllIlIIIIllllllIlIlIIllllllIllllIIIIlIIIlllllIlllIlIIlIlIllIIIlIIl")&&name.equals("IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI"))return "INSTANCE";
            if(owner.equals("me/octo/client/events/impl/IlIIIlIlIIlIlllIlIIlIIllIllIlllllIIIlIllllIlIIIlIlIlllllIIIIIllIlllIlIlllllIlllIlIIll")&&name.equals("IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI"))return "packet";
            if(owner.equals("me/octo/client/utils/llIIIIlIIIllIIllIllIIllIlIIlIlIlllIlllIlIlIlIIlIlIIIIllllllIllIIIIlIllIllIIIlIIlIllll")&&name.equals("IllIlllIlIIlIlIllIlllIlIlIIIIIIIllllllIIIIIllIIIlIlIllllIlllIllIllllIllllIlllllIllIIl"))return "INVALID";
            if(owner.equals("me/octo/client/utils/lIllIIlIlIlIlllllIlIIIIlIIlllllllIlllIllIIIlllIIlIIlIllllllllIlIlIlllIlIIIIllIlIIIllI")&&name.equals("IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI"))return "INSTANCE";
            return name;
        }
    };
    static void access(ClassNode c,String name){
        MethodVisitor mv=c.visitMethod(ACC_PUBLIC,name,"()Lnet/minecraft/client/Minecraft;",null,null);
        mv.visitCode();mv.visitMethodInsn(INVOKESTATIC,SELF,"client","()Lnet/minecraft/client/Minecraft;",false);
        mv.visitInsn(ARETURN);mv.visitMaxs(1,1);mv.visitEnd();
    }
    static InsnList marker(String text){
        var op=new InsnList();op.add(new LdcInsnNode(text));
        op.add(new MethodInsnNode(INVOKESTATIC,SELF,"mark","(Ljava/lang/String;)V",false));return op;
    }
    static final class Model extends ClassLoader {
        final Constructor<?> create,hit;
        final Method render,packet;
        final Field last;
        Class<?> install(ClassNode c,Remapper remap){
            c.innerClasses.clear();c.nestHostClass=null;c.nestMembers=null;
            ClassWriter writer=new ClassWriter(ClassWriter.COMPUTE_MAXS);
            c.accept(new ClassRemapper(writer,remap));
            byte[] bytes=writer.toByteArray();
            return defineClass(c.name.replace('/','.'),bytes,0,bytes.length);
        }
        void single(ClassNode c,String field,Remapper remap)throws Exception{
            Class<?> type=install(c,remap);
            type.getField(field).set(null,type.getConstructor().newInstance());
        }
        Model(Path path)throws Exception{
            try(var jar=new JarFile(path.toFile())){
                single(SnowRouteProbe.terrain(jar),"INSTANCE",SnowRouteProbe.NAMES);
                var tags=SnowRouteProbe.body(jar,"me/octo/client/utils/player/IlIllIIllIIIlllIlIIlIlIIIIIIlIIlIIlllIIIlIllIllllIlIIlIIlllIIIllIllIllIIlIIIlllllIllI",Set.of("IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI"),"a","(Lnet/minecraft/world/item/ItemStack;)Lnet/minecraft/nbt/CompoundTag;","a","(Lnet/minecraft/nbt/CompoundTag;)Ljava/lang/String;");
                SnowRouteProbe.require(tags,"a","(Lnet/minecraft/nbt/CompoundTag;)Ljava/lang/String;").instructions.insert(marker("id"));
                single(tags,"IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI",names);

                ClassNode h=SnowRouteProbe.read(jar,HIT);
                h.fields.removeIf(f->(f.access&ACC_STATIC)!=0);
                h.methods.removeIf(m->!Set.of("a()Z","b()Lnet/minecraft/core/BlockPos;","<init>(ZLnet/minecraft/core/BlockPos;Lnet/minecraft/world/level/block/state/BlockState;)V").contains(m.name+m.desc));
                SnowRouteProbe.require(h,"a","()Z").instructions.insert(marker("valid"));
                SnowRouteProbe.require(h,"b","()Lnet/minecraft/core/BlockPos;").instructions.insert(marker("block"));
                hit=install(h,names).getConstructor(boolean.class,BlockPos.class,BlockState.class);

                var target=SnowRouteProbe.body(jar,TARGET,Set.of("IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI"),"b","(Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/phys/Vec3;","c","(Lnet/minecraft/core/BlockPos;)D","a","(Lkotlin/NoWhenBranchMatchedException;)Lkotlin/NoWhenBranchMatchedException;");
                access(target,"a");
                var ray=target.visitMethod(ACC_PUBLIC,"a","(D)Lme/octo/client/utils/player/llllIllIIlllIllIIlllIllIIIIlIlIIIIIllIIIlIlllIIllIIllllllIlIlllIIIllIlIIlIlIIllIIIIll$IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI;",null,null);
                ray.visitCode();ray.visitVarInsn(DLOAD,1);
                ray.visitMethodInsn(INVOKESTATIC,SELF,"crosshair","(D)Ljava/lang/Object;",false);
                ray.visitTypeInsn(CHECKCAST,HIT);ray.visitInsn(ARETURN);ray.visitMaxs(2,3);ray.visitEnd();
                single(target,"IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI",names);

                var c=SnowRouteProbe.body(jar,OWNER,Set.of("lIIlIlIlIllIlIIIlllIllllIllIIlllllIlIlIIlIIlIIlIIlllIlllIIllIIlllIIIIIlIIIIIlIlllllIl"),"a","(Lme/octo/client/events/impl/IlIIIllIllIIIIIIIIllIIIIIlIlIIIlIllIlllIlIlIlIIIllIlIIIlIIlIlIllIllIIlllIlllIllllIlIl;)V","a","(Lme/octo/client/events/impl/IlIIIlIlIIlIlllIlIIlIIllIllIlllllIIIlIllllIlIIIlIlIlllllIIIIIllIlllIlIlllllIlllIlIIll;)V","ag","()Z","a","(Lme/octo/client/IIlIIlIlIlIlllIllIIllIllllIIlllIlIIllIIlIIlIIlIlllllIIllIllllIIlllIlIIIllllIIlIlIIlll;Lnet/minecraft/world/phys/Vec3;)V");
                access(c,"ap");
                for(var m:SnowRouteProbe.read(jar,OWNER).methods)if(m.name.startsWith("lambda$"))c.methods.add(m);
                for(var m:c.methods)for(var insn:m.instructions.toArray()){
                    if(insn instanceof FieldInsnNode f&&f.getOpcode()==GETFIELD){
                        if(f.owner.equals(OWNER)&&f.name.equals("lIIlIlIlIllIlIIIlllIllllIllIIlllllIlIlIIlIIlIIlIIlllIlllIIllIIlllIIIIIlIIIIIlIlllllIl"))m.instructions.insertBefore(insn,marker("read-hit"));
                        if(f.name.equals("connection"))m.instructions.insertBefore(insn,marker("read-connection"));
                    }
                }
                Class<?> type=install(c,names);
                create=type.getConstructor();
                last=type.getField("lIIlIlIlIllIlIIIlllIllllIllIIlllllIlIlIIlIIlIIlIIlllIlllIIllIIlllIIIIIlIIIIIlIlllllIl");
                render=type.getMethod("a",Frame.class);packet=type.getMethod("a",Use.class);
            }
        }
    }
    static ItemStack item(int kind,int tune){
        if(kind==0)return null;
        if(kind==1)return ItemStack.EMPTY;
        ItemStack stack=new ItemStack(Items.DIAMOND_SHOVEL);
        CompoundTag tag=new CompoundTag();
        if(kind==2||kind==3)tag.putInt("ethermerge",1);
        if(kind==4||kind==5)tag.putInt("ethermerge",2);
        if(kind==6)tag.putString("ethermerge","1");
        if(kind==7)tag.putInt("ethermerge",-1);
        if(kind==3||kind==4||kind==8)tag.putString("id","ETHERWARP_CONDUIT");
        if(kind==9)tag.putString("id","etherwarp_conduit");
        if(tune!=0)tag.putInt("tuned_transmission",tune);
        stack.set(DataComponents.CUSTOM_DATA,CustomData.of(tag));return stack;
    }
    static BlockState surface(int i){
        return switch(i%8){
            case 0 -> Blocks.STONE.defaultBlockState();
            case 1 -> Blocks.WHITE_CARPET.defaultBlockState();
            case 2 -> SnowRouteProbe.snow(i/8%8+1);
            case 3 -> Blocks.STONE_SLAB.defaultBlockState();
            case 4 -> Blocks.AIR.defaultBlockState();
            case 5 -> Blocks.SOUL_SAND.defaultBlockState();
            case 6 -> Blocks.FARMLAND.defaultBlockState();
            default -> Blocks.OAK_FENCE.defaultBlockState();
        };
    }
    record Snap(String result,List<String> steps,int drawn,int tasks,int sent,int positioned,int halted){}
    static Snap run(Model m,int group,int i)throws Exception{
        log.clear();queue.clear();draws=queued=packets=moved=stopped=calls=swap=0;
        fault=0;shift=true;sneak=false;alternate=false;terrainAlternate=false;
        mode=i%4;showMiss=(i&4)!=0;
        SnowRouteProbe.sample=new SnowRouteProbe.Sample().at(POS,surface(i));
        CLIENT.level=SnowRouteProbe.client.level=i%23==16?null:new SnowRouteProbe.Level();
        CLIENT.screen=null;CLIENT.player=A;A.connection=B.connection=LISTENER;
        Object self=m.create.newInstance();
        hand=item(2,3);
        int kind=group==0||group==1?i%10:2;
        int tune=new int[]{0,5,-61,Integer.MAX_VALUE,Integer.MIN_VALUE}[i/7%5];
        int hit=group==2?i%5:0;
        if(group==0){
            hand=item(kind,tune);shift=i/10%2==1;sneak=i/20%2==1;
            CLIENT.screen=i/40%2==1?new Window():null;
            alternate=i/80%2==1;
            hit=i/160%5;
        }
        projected=hit==1?null:m.hit.newInstance(hit!=2&&hit!=4,hit>2?null:POS,surface(i));
        String outcome="ok";
        try{
            if(group!=2||i%19!=3)m.render.invoke(self,new Frame());
            mark(m.last.get(self)==projected?"cached":"unset");
            if(group==0)return new Snap(outcome,List.copyOf(log),draws,queued,packets,moved,stopped);
            if(group==1){
                hand=item(kind,tune);shift=i/10%2==1;sneak=i/20%2==1;
                CLIENT.screen=i/40%2==1?new Window():null;
                alternate=i/80%2==1;
                if(i/160%2==1)CLIENT.player=null;
            }
            Packet<?> incoming=new ServerboundUseItemPacket(i%2==0?InteractionHand.MAIN_HAND:InteractionHand.OFF_HAND,
                    481,-11.25f,41f);
            if(group==1&&i/320%2==1)incoming=new PosRot(0,0,0,1f,2f,true,false);
            if(group==2){
                alternate=i/5%2==1;
                if(i/10%2==1)CLIENT.screen=new Window();
                if(i/20%2==1)sneak=true;
                if(i/40%2==1)shift=false;
            }
            if(group==3){
                terrainAlternate=i%19==5;
                if(i%29==8)SnowRouteProbe.sample.fail=true;
                fault=i/17%4;
            }
            if(group==4){
                // A later frame that rejects the held item must leave the previous hit in place.
                hand=item(1,0);
                projected=null;
                m.render.invoke(self,new Frame());
                hand=item(8,0);
            }
            mark("packet");m.packet.invoke(self,new Use(incoming));
            check(queue.size()<=1,"task count");
            if(!queue.isEmpty()){
                // Mutations here must not change the captured point. The actor is looked up again.
                CLIENT.player=i%11==1?null:i%3==0?A:B;
                if(i%13==2)A.connection=B.connection=null;
                SnowRouteProbe.sample=new SnowRouteProbe.Sample().at(POS,Blocks.GOLD_BLOCK.defaultBlockState());
                calls=0;swap=group==3?i%8:0;
                mark("drain");queue.removeFirst().run();
            }
        }catch(Throwable error){
            Throwable cause=error instanceof InvocationTargetException?error.getCause():error;
            if(cause==FAULT)outcome="injected/"+fault;
            else if(cause instanceof kotlin.NoWhenBranchMatchedException&&SnowRouteProbe.sample.fail)outcome="terrain-error";
            else if(cause instanceof ClassCastException&&cause.getMessage()!=null&&cause.getMessage().contains("Integer")
                    &&cause.getMessage().contains("Boolean"))outcome="integer-cast";
            else throw error;
        }
        return new Snap(outcome,List.copyOf(log),draws,queued,packets,moved,stopped);
    }
    public record Trace(int cases,int draws,int tasks,int sent,int moves,int stops,int faults,int terrainErrors,String sha256){}
    public static Trace overlay(Path archive,Path next)throws Exception{
        // Bootstrap alone leaves item components unbound in 26.1.2. Use the
        // vanilla registry initializers in this standalone regression JVM.
        if(!Items.DIAMOND_SHOVEL.builtInRegistryHolder().areComponentsBound()){
            var registries=net.minecraft.data.registries.VanillaRegistries.createLookup();
            for(var pending:net.minecraft.core.registries.BuiltInRegistries.DATA_COMPONENT_INITIALIZERS.build(registries))
                pending.apply();
        }
        Model reference=new Model(archive),candidate=next==null?null:new Model(next);
        int[] sizes={2400,1280,640,1088,160};
        MessageDigest md=MessageDigest.getInstance("SHA-256");
        int count=0,painted=0,tasks=0,sent=0,positions=0,zeros=0,faults=0,terrainErrors=0;
        int differences=0,casts=0,missing=0,other=0;
        String first=null;
        for(int g=0;g<sizes.length;g++)for(int i=0;i<sizes[g];i++){
            Snap a=run(reference,g,i);
            check(!a.result.equals("integer-cast")&&!a.steps.contains("empty-task"),"invalid handoff");
            if(candidate!=null){
                Snap b=run(candidate,g,i);
                if(!a.equals(b)){
                    differences++;
                    if(b.result.equals("integer-cast"))casts++;
                    if(b.tasks<a.tasks)missing++;
                    if(!a.result.equals(b.result)||a.drawn!=b.drawn||a.tasks!=b.tasks||a.sent!=b.sent
                            ||a.positioned!=b.positioned||a.halted!=b.halted)other++;
                    if(first==null){
                        int j=0;
                        while(j<a.steps.size()&&j<b.steps.size()&&a.steps.get(j).equals(b.steps.get(j)))j++;
                        first=g+"/"+i+" at "+j+" "+a.steps.stream().skip(j).limit(3).toList()
                                +" vs "+b.steps.stream().skip(j).limit(3).toList();
                    }
                }
            }
            count++;painted+=a.drawn;tasks+=a.tasks;sent+=a.sent;positions+=a.positioned;zeros+=a.halted;
            if(a.result.startsWith("injected/"))faults++;
            if(a.result.equals("terrain-error"))terrainErrors++;
            md.update((g+"/"+i+"/"+a+"\n").getBytes(StandardCharsets.UTF_8));
        }
        check(differences==0,"changed "+first+" total="+differences+" casts="+casts+" missing="+missing+" effects="+other);
        check(painted>0&&tasks>sent&&sent>0&&positions>zeros&&zeros>0&&faults>0&&terrainErrors>0,"coverage");
        return new Trace(count,painted,tasks,sent,positions,zeros,faults,terrainErrors,HexFormat.of().formatHex(md.digest()));
    }
    public static void main(String[] args)throws Exception{
        net.minecraft.SharedConstants.tryDetectVersion();net.minecraft.server.Bootstrap.bootStrap();
        OUT.println("PASS Etherwarp overlay "+overlay(Path.of(args[0]),Path.of(args[1])));
    }
}
