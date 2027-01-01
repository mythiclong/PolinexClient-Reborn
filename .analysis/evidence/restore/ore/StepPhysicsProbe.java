import java.lang.reflect.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.Path;
import java.security.MessageDigest;
import java.util.*;
import java.util.jar.JarFile;
import net.minecraft.resources.Identifier;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.objectweb.asm.ClassWriter;
import org.objectweb.asm.Type;
import org.objectweb.asm.commons.ClassRemapper;
import org.objectweb.asm.commons.Remapper;
import org.objectweb.asm.tree.*;
import static org.objectweb.asm.Opcodes.*;

/**
 * Isolate WALK prediction from live client state. Use the archive's real
 * simulator, state, heading conversion and position accessor with Minecraft
 * geometry. Only the world query, player attributes and external flags are
 * scripted. No mod bootstrap or original binary is needed in single-jar mode.
 */
public class StepPhysicsProbe extends ClassLoader {
    static final String SIM="me/octo/client/utils/player/pathfinder/llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll", STATE="me/octo/client/utils/player/pathfinder/llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll$IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI", MATH="me/octo/client/utils/IlIIIllIllIIIIIIIIllIIIIIlIlIIIlIllIlllIlIlIlIIIllIlIIIlIIlIlIllIllIIlllIlllIllllIlIl", POSITION="me/octo/client/utils/player/IIlllIlIIIlllllllIIlllllIIIlIIllIIlllIlllllIIlIllllIIlllIIllllIIlIlIllllIllIlllllIlll";
    static final Map<String,Class<?>> TYPES=Map.ofEntries(
        Map.entry("me/octo/client/utils/player/pathfinder/IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI$llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll",Flags.class),
        Map.entry("net/minecraft/client/Minecraft",Client.class),
        Map.entry("net/minecraft/client/player/LocalPlayer",Player.class),
        Map.entry("net/minecraft/client/multiplayer/ClientLevel",ClientLevel.class),
        Map.entry("net/minecraft/world/level/Level",Level.class),
        Map.entry("net/minecraft/world/entity/Entity",Entity.class),
        Map.entry("net/minecraft/core/Holder",Holder.class),
        Map.entry("net/minecraft/world/entity/ai/attributes/Attributes",Stats.class),
        Map.entry("net/minecraft/world/entity/ai/attributes/AttributeInstance",Speed.class),
        Map.entry("net/minecraft/world/entity/ai/attributes/AttributeModifier",Modifier.class),
        Map.entry("net/minecraft/world/effect/MobEffects",Effects.class),
        Map.entry("net/minecraft/world/effect/MobEffectInstance",Boost.class));
    static final Remapper MAP=new Remapper(ASM9) {
        @Override public String map(String name){
            Class<?> mapped=TYPES.get(name);
            return mapped==null?name:Type.getInternalName(mapped);
        }
    };
    static void check(boolean ok,Object detail){if(!ok)throw new AssertionError(detail);}
    enum Entry { STEP, SIMPLE, DEFAULT, DEFAULT_JUMP, SNAPSHOT, GROUND, HEIGHT, AXES, RESOLVE }
    static class Scene {
        Entry entry=Entry.STEP;
        Vec3 position=new Vec3(0,64,0), velocity=Vec3.ZERO;
        float width=.6F,height=1.8F,yaw,pitch=15,step=.6F;
        boolean wasGrounded=true,sprint,usePlayerSpeed,jump,blocked;
        int boost=-1,mods=2,mask,ticks=1,fail;
        double speed=.135,base=.1,margin,forward=1,strafe;
        double obstacle,ceiling,wallX,offset=.35,floor=64;
        boolean air,noPlayer,noLevel,noSpeed,noVelocity,noModifiers,noState,noShapes,noId,nullShape;
        boolean otherJ,otherK,firstJ,firstK;
    }
    static Scene s;
    static Client client;
    static class Failure extends RuntimeException {}
    static final Failure FAILURE=new Failure();
    static int js,ks,contacts;
    static ArrayList<Object> log;
    static void event(Object value){
        log.add(value);
        if(log.size()==s.fail)throw FAILURE;
    }
    public static class Flags {
        public static int j(){event("j");return s.otherJ||(++js==1 && s.firstJ)?111:0;}
        public static int k(){event("k");return s.otherK||(++ks==1 && s.firstK)?0:111;}
    }
    public enum Holder { SPEED, BOOST }
    public static class Stats {public static final Holder MOVEMENT_SPEED=Holder.SPEED;}
    public static class Effects {public static final Holder JUMP_BOOST=Holder.BOOST;}
    public static class Boost {
        public int getAmplifier(){event("amplifier");return s.boost;}
    }
    public static class Modifier {
        final int index;
        Modifier(int i){index=i;}
        public Identifier id(){
            event("id:"+index);
            if(s.noId)return null;
            return Identifier.fromNamespaceAndPath("minecraft",index==0?"662a6b8d-da3e-4c1c-8813-96ea6097278d":"other_"+index);
        }
        public double amount(){throw new AssertionError("Identifier matched UUID");}
    }
    public static class Speed {
        public Set<Modifier> getModifiers(){
            event("modifiers");
            if(s.noModifiers)return null;
            Set<Modifier> all=new LinkedHashSet<>();
            for(int i=0;i<s.mods;i++)all.add(new Modifier(i));
            return all;
        }
        public double getValue(){event("value");return s.speed;}
        public double getBaseValue(){event("base");return s.base;}
    }
    public static class Entity {
        public float maxUpStep(){event("step");return s.step;}
        public double getX(){event("x");return s.position.x;}
        public double getY(){event("y");return s.position.y;}
        public double getZ(){event("z");return s.position.z;}
    }
    public static class Player extends Entity {
        public float getBbWidth(){event("width");return s.width;}
        public float getBbHeight(){event("height");return s.height;}
        public Speed getAttribute(Holder value){
            check(value==Holder.SPEED,value);event("speed");return s.noSpeed?null:new Speed();
        }
        public boolean isSprinting(){event("sprinting");return s.sprint;}
        public Boost getEffect(Holder value){
            check(value==Holder.BOOST,value);event("effect");return s.boost<0?null:new Boost();
        }
        public Vec3 getDeltaMovement(){event("velocity");return s.noVelocity?null:s.velocity;}
        public float getYRot(){event("yaw");return s.yaw;}
        public float getXRot(){event("pitch");return s.pitch;}
        public boolean onGround(){event("onGround");return s.wasGrounded;}
    }
    public static class Level {
        final List<VoxelShape> terrain=new ArrayList<>();
        Level(){
            if(!s.air)terrain.add(Shapes.box(-16,s.floor-2,-16,16,s.floor,16));
            if(s.obstacle>0)terrain.add(Shapes.box(-8,64,s.offset,8,64+s.obstacle,3.5));
            if(s.wallX>0)terrain.add(Shapes.box(s.wallX,64,-12,s.wallX+1,68,12));
            if(s.ceiling>0)terrain.add(Shapes.box(-8,64+s.ceiling,-8,8,65+s.ceiling,8));
        }
        public Iterable<VoxelShape> getBlockCollisions(Entity entity,AABB sweep){
            check(entity==client.player,"collision entity");
            event(sweep);contacts++;
            if(s.noShapes)return null;
            if(s.nullShape)return Collections.singletonList(null);
            List<VoxelShape> result=new ArrayList<>();
            for(var shape:terrain)if(shape.bounds().intersects(sweep))result.add(shape);
            return result;
        }
    }
    public static class ClientLevel extends Level {}
    public static class Client {
        public Player player=s.noPlayer?null:new Player();
        public ClientLevel level=s.noLevel?null:new ClientLevel();
    }
    public static class Access {public Client a(){event("client");return client;}}
    static void reset(Scene scene){
        s=scene;log=new ArrayList<>();js=ks=contacts=0;client=new Client();
    }
    Class<?> parts(JarFile jar,String name,Set<String> fields,Class<?> parent,String... specs)throws Exception{
        ClassNode src=WalkArrivalProbe.read(jar,name);
        ClassNode dst=WalkArrivalProbe.base(src,fields);
        dst.superName=Type.getInternalName(parent);
        if(name.equals(STATE))dst.methods.clear();
        else for(var insn:dst.methods.getFirst().instructions)if(insn instanceof MethodInsnNode m)m.owner=dst.superName;
        for(String spec:specs){
            int k=spec.indexOf('(');
            dst.methods.add(WalkArrivalProbe.require(src,spec.substring(0,k),spec.substring(k)));
        }
        var writer=new ClassWriter(ClassWriter.COMPUTE_MAXS);
        dst.accept(new ClassRemapper(writer,MAP));
        byte[] bytes=writer.toByteArray();
        return defineClass(name.replace('/','.'),bytes,0,bytes.length);
    }
    final Class<?> sim,state;
    final Object simulator;
    final Constructor<?> create;
    final Method[] reads=new Method[5];
    final Method step,simple,defaults,jumpDefaults,snapshot,ground,height,axes,resolve,get,set;
    final Field rise;
    Method find(String name,Class<?>... types)throws Exception{
        var m=sim.getDeclaredMethod(name,types);m.setAccessible(true);return m;
    }
    StepPhysicsProbe(Path archive)throws Exception{
        super(StepPhysicsProbe.class.getClassLoader());
        try(var jar=new JarFile(archive.toFile())){
            var math=parts(jar,MATH,Set.of("IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl","IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl"),Object.class,"f(F)F");
            math.getField("IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl").set(null,math.getConstructor().newInstance());
            math.getField("IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl").setDouble(null,Math.sqrt(2.0));
            parts(jar,POSITION,Set.of(),Object.class,"a(Lnet/minecraft/world/entity/Entity;)Lnet/minecraft/world/phys/Vec3;");
            state=parts(jar,STATE,Set.of("IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl","lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII","IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl","lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI","IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII"),Object.class,
                "<init>(Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;FFZ)V","a()Lnet/minecraft/world/phys/Vec3;","b()Lnet/minecraft/world/phys/Vec3;","c()F","d()F","e()Z");
            create=state.getConstructor(Vec3.class,Vec3.class,float.class,float.class,boolean.class);
            for(int i=0;i<5;i++)reads[i]=state.getMethod(String.valueOf((char)('a'+i)));
            sim=parts(jar,SIM,Set.of("IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI","IIllIlIIIIlIllllllllllIlIIllIIIIllIlIllIlllIIlIIlIIIIIlIlIIlIlIIlIllIllIIIIIllllIlIIl","llIIlIIIlIlIlIIIllIlIlllllllllIllIlIlIIIlIlIllIllIIIllIIlllllIIllIlIIlIllllIlIllIlllI"),Access.class,
                "a(Lme/octo/client/utils/player/pathfinder/llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll;DDLme/octo/client/utils/player/pathfinder/llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll$IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI;ZDILjava/lang/Object;)Lme/octo/client/utils/player/pathfinder/llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll$IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI;","a(Lme/octo/client/utils/player/pathfinder/llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll;DDZLme/octo/client/utils/player/pathfinder/llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll$IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI;ZDILjava/lang/Object;)Lme/octo/client/utils/player/pathfinder/llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll$IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI;","a(DDLme/octo/client/utils/player/pathfinder/llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll$IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI;ZD)Lme/octo/client/utils/player/pathfinder/llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll$IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI;","a(DDZLme/octo/client/utils/player/pathfinder/llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll$IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI;ZD)Lme/octo/client/utils/player/pathfinder/llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll$IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI;","a(Lnet/minecraft/world/level/Level;Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/phys/AABB;Lnet/minecraft/world/phys/Vec3;Z)Lnet/minecraft/world/phys/Vec3;","a(Lnet/minecraft/world/level/Level;Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/phys/AABB;Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;","b(Lnet/minecraft/world/level/Level;Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/phys/AABB;Lnet/minecraft/world/phys/Vec3;)D","c(Lnet/minecraft/world/level/Level;Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/phys/AABB;Lnet/minecraft/world/phys/Vec3;)Z",
                "l()Lme/octo/client/utils/player/pathfinder/llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll$IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI;","k()Z","a(Z)V");
            simulator=sim.getConstructor().newInstance();
            sim.getField("IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI").set(null,simulator);
            rise=sim.getField("IIllIlIIIIlIllllllllllIlIIllIIIIllIlIllIlllIIlIIlIIIIIlIlIIlIlIIlIllIllIIIIIllllIlIIl");
            get=find("k");set=find("a",boolean.class);snapshot=find("l");
            simple=find("a",double.class,double.class,state,boolean.class,double.class);
            step=find("a",double.class,double.class,boolean.class,state,boolean.class,double.class);
            defaults=find("a",sim,double.class,double.class,state,boolean.class,double.class,int.class,Object.class);
            jumpDefaults=find("a",sim,double.class,double.class,boolean.class,state,boolean.class,double.class,int.class,Object.class);
            ground=find("c",Level.class,Entity.class,AABB.class,Vec3.class);
            height=find("b",Level.class,Entity.class,AABB.class,Vec3.class);
            axes=find("a",Level.class,Entity.class,AABB.class,Vec3.class);
            resolve=find("a",Level.class,Entity.class,AABB.class,Vec3.class,boolean.class);
        }
    }
    record Motion(Vec3 position,Vec3 velocity,float yaw,float pitch,boolean grounded) {}
    record Frame(Object value,double rise,boolean blocked) {}
    record Result(List<Frame> frames,List<Object> events,int contacts,String fault) {
        Object value(){return frames.getLast().value;}
        Motion last(){return (Motion)value();}
        String brief(){return frames.getLast()+" probes="+contacts+" "+fault;}
    }
    Object unpack(Object value)throws Exception{
        if(!state.isInstance(value))return value;
        return new Motion((Vec3)reads[0].invoke(value),(Vec3)reads[1].invoke(value),
            (float)reads[2].invoke(value),(float)reads[3].invoke(value),(boolean)reads[4].invoke(value));
    }
    Frame frame(Object value)throws Exception{
        return new Frame(unpack(value),rise.getDouble(null),(boolean)get.invoke(simulator));
    }
    Object initial()throws Exception{
        return s.noState?null:create.newInstance(s.position,s.velocity,s.yaw,s.pitch,s.wasGrounded);
    }
    Result run(Scene scene)throws Exception{
        reset(scene);
        set.invoke(simulator,s.blocked);
        rise.setDouble(null,-.25);
        var frames=new ArrayList<Frame>();
        String fault="ok";
        AABB box=new AABB(-.3,64,-.3,.3,65.8,.3);
        Object input=initial();
        try{
            for(int i=0;i<s.ticks;i++){
                Object next=switch(s.entry){
                    case STEP -> step.invoke(simulator,s.forward,s.strafe,s.jump,input,s.usePlayerSpeed,s.margin);
                    case SIMPLE -> simple.invoke(simulator,s.forward,s.strafe,input,s.usePlayerSpeed,s.margin);
                    case DEFAULT -> defaults.invoke(null,simulator,s.forward,s.strafe,input,s.usePlayerSpeed,s.margin,s.mask,null);
                    case DEFAULT_JUMP -> jumpDefaults.invoke(null,simulator,s.forward,s.strafe,s.jump,input,s.usePlayerSpeed,s.margin,s.mask,null);
                    case SNAPSHOT -> snapshot.invoke(simulator);
                    case GROUND -> ground.invoke(simulator,client.level,client.player,box,s.velocity);
                    case HEIGHT -> height.invoke(simulator,client.level,client.player,box,s.velocity);
                    case AXES -> axes.invoke(simulator,client.level,client.player,box,s.velocity);
                    case RESOLVE -> resolve.invoke(simulator,client.level,client.player,box,s.velocity,s.wasGrounded);
                };
                frames.add(frame(next));
                if(!state.isInstance(next))break;
                input=next;
            }
        }catch(InvocationTargetException e){
            Throwable t=e.getCause();
            if(t==FAILURE)fault="injected";
            else if(t instanceof NullPointerException && (s.noState||s.noVelocity||s.noModifiers||s.noShapes||s.nullShape||s.noId)){
                fault=s.noState?"lastState":s.noVelocity?"getDeltaMovement(...)":s.noModifiers?"getModifiers(...)":
                    s.noShapes?"getBlockCollisions(...)":s.nullShape?"next(...)":"identifier";
                if(!s.noId)check(t.getMessage().contains(fault),t);
            }else throw e;
            frames.add(frame(null));
        }
        return new Result(frames,log,contacts,fault);
    }
    public record Trace(int cases,int steps,int contacts,int blocked,int rises,int jumps,int grounded,
          int nullResults,int injected,int invalid,int differences,int stateDifferences,String sha256) {}
    private static class Matrix {
        final StepPhysicsProbe original,other;
        final MessageDigest digest=MessageDigest.getInstance("SHA-256");
        int cases,steps,contacts,blocked,rises,jumps,grounded,nullResults,injected,invalid,differences,stateDifferences;
        Matrix(Path ref,Path rebuilt)throws Exception{
            original=new StepPhysicsProbe(ref);
            other=rebuilt==null?null:new StepPhysicsProbe(rebuilt);
        }
        void add(String text){digest.update(text.getBytes(StandardCharsets.UTF_8));}
        void scalar(double x){add(Double.isFinite(x)?Math.round(x*1e8)+";":x+";");}
        void vector(Vec3 v){scalar(v.x);scalar(v.y);scalar(v.z);}
        Result sample(String name,Scene test)throws Exception{
            Result a=original.run(test),b=other==null?a:other.run(test);
            if(!a.frames.equals(b.frames))stateDifferences++;
            if(!a.equals(b) && differences++<3)System.out.println(name+"#"+cases+" expected="+a.brief()+" actual="+b.brief());
            cases++;contacts+=a.contacts;
            if(a.fault.equals("injected"))injected++;
            else if(!a.fault.equals("ok"))invalid++;
            add(name+"|"+a.fault+"|");
            // The paired run checks full precision. Avoid libm noise in the portable hash.
            for(var frame:a.frames){
                if(frame.rise>0)rises++;
                if(frame.blocked)blocked++;
                scalar(frame.rise);add(frame.blocked?"t":"f");
                if(frame.value instanceof Motion m){
                    steps++;if(m.grounded)grounded++;if(m.velocity.y>0 && m.grounded && test.jump)jumps++;
                    vector(m.position);vector(m.velocity);scalar(m.yaw);scalar(m.pitch);add(m.grounded?"G":"A");
                }else if(frame.value instanceof Vec3 v)vector(v);
                else {
                    if(frame.value==null && a.fault.equals("ok"))nullResults++;
                    add(String.valueOf(frame.value));
                }
            }
            for(Object item:a.events){
                if(item instanceof AABB box){
                    add("B");scalar(box.minX);scalar(box.minY);scalar(box.minZ);
                    scalar(box.maxX);scalar(box.maxY);scalar(box.maxZ);
                }else add(item+"|");
            }
            add("\n");
            return a;
        }
        void controls()throws Exception{
            var t=new Scene();t.blocked=true;
            var flat=sample("flat",t);
            check(flat.last().grounded && flat.last().position.z>.14 && flat.last().position.y==64 && !flat.frames.getFirst().blocked,flat);
            t.obstacle=.5;
            var step=sample("slab",t);
            check(step.last().position.y==64.5 && step.last().velocity.y==0 && !step.frames.getFirst().blocked,step);
            t.obstacle=1;
            var stop=sample("wall",t);
            check(stop.last().position.z<.051 && stop.frames.getFirst().blocked,stop);
            t.obstacle=.5;t.ceiling=2;
            var roof=sample("roof",t);
            check(roof.frames.getFirst().blocked && roof.last().position.y==64,roof);
            t.obstacle=0;t.ceiling=0;t.boost=2;t.jump=true;
            var jump=sample("jump",t);
            check(jump.last().velocity.y==.42+2*.1 && jump.last().grounded,jump);
            t.ticks=14;
            var chain=sample("jump-arc",t);
            check(chain.frames.size()==14 && ((Motion)chain.frames.get(1).value).velocity.y<jump.last().velocity.y,chain);
            t=new Scene();t.air=true;t.velocity=new Vec3(.25,-.25,0);t.forward=0;
            var falling=sample("fall",t);
            check(!falling.last().grounded && falling.last().velocity.x==.25*.6*.91 && falling.last().velocity.y==(-.25-.08)*.98,falling);
            t.entry=Entry.SNAPSHOT;t.yaw=-123;t.pitch=56;
            var saved=sample("snapshot",t);
            check(saved.last().equals(new Motion(t.position,t.velocity,t.yaw,t.pitch,t.wasGrounded)),saved);
            t=new Scene();t.entry=Entry.GROUND;t.velocity=new Vec3(0,Double.NaN,0);
            check(Boolean.TRUE.equals(sample("nan",t).value()),"unordered velocity");
            t.entry=Entry.RESOLVE;t.air=true;t.velocity=new Vec3(Double.POSITIVE_INFINITY,0,0);
            var infinite=sample("infinite",t);
            check(!infinite.frames.getFirst().blocked && !infinite.events.contains("step"),infinite);
            t=new Scene();t.entry=Entry.HEIGHT;t.obstacle=.5;t.wallX=.4;t.velocity=new Vec3(1,0,1);
            check(Double.valueOf(4).equals(sample("maximum",t).value()),"max bound");
            t.otherK=true;
            check(Double.valueOf(64.5).equals(sample("first-bound",t).value()),"first bound");
        }
        void masks()throws Exception{
            for(var kind:new Entry[]{Entry.DEFAULT,Entry.DEFAULT_JUMP}){
                for(int mask=0;mask<64;mask++)for(int mode=0;mode<3;mode++){
                    var t=new Scene();t.entry=kind;t.mask=mask;t.usePlayerSpeed=true;t.margin=.0625;
                    t.obstacle=1;t.offset=.45;t.jump=true;
                    t.firstJ=kind==Entry.DEFAULT_JUMP && mode==1;
                    t.firstK=kind==Entry.DEFAULT && mode==1;
                    t.otherJ=mode==2;t.otherK=mode==2;
                    var result=sample("mask",t);
                    if(mode==2){check(result.value()==null,result);continue;}
                    int bit=kind==Entry.DEFAULT?8:16;
                    check(result.events.contains("base")==((mask&bit)==0||mode==1),result);
                    var first=(AABB)result.events.stream().filter(AABB.class::isInstance).findFirst().orElseThrow();
                    check(first.maxX==t.width/2.0+((mask&(mode==0?bit*2:bit))==0?t.margin:0),result);
                }
            }
        }
        void boundaries()throws Exception{
            for(double height:new double[]{0,.125,.5,Math.nextDown(.6F),.6F,Math.nextUp(.6F),1,1.5})
            for(double v:new double[]{-.1,-0.,0.,1e-8,.42})
            for(int n=0;n<24;n++){
                var t=new Scene();t.obstacle=height;t.velocity=new Vec3((n%3-1)*.125,v,.12);
                t.jump=(n&1)!=0;t.wasGrounded=(n&2)!=0;t.sprint=(n&4)!=0;t.yaw=(n-12)*15F;
                t.strafe=n%3-1;t.usePlayerSpeed=n%4==1;t.margin=n%3*.01;t.ceiling=n>16?2.15:0;
                t.ticks=4;sample("edge",t);
            }
            for(var entry:new Entry[]{Entry.HEIGHT,Entry.GROUND,Entry.AXES,Entry.RESOLVE}){
                for(int n=0;n<96;n++)for(int mode=0;mode<4;mode++){
                    var t=new Scene();t.entry=entry;t.otherJ=(mode&1)!=0;t.otherK=(mode&2)!=0;
                    t.velocity=new Vec3((n%3-1)*.7,((n/3)%3-1)*.6,((n/9)%3-1)*.9);
                    t.wasGrounded=(n&1)==0;t.air=(n&2)==0;t.obstacle=n%4*.25;
                    t.wallX=n%5*.375;t.ceiling=(n&8)!=0?1.95:0;
                    t.blocked=n%5==2;sample("helper",t);
                }
            }
        }
        void holdout()throws Exception{
            var random=new Random(0x5f1d8a4421L);
            for(int i=0;i<2000;i++){
                var t=new Scene();t.entry=Entry.values()[i%4];t.mask=random.nextInt();
                t.velocity=new Vec3(random.nextDouble(-.5,.5),random.nextDouble(-.4,.1),random.nextDouble(-.3,.6));
                t.position=new Vec3(random.nextDouble(-1,1),i%6==0?64.0001:64,random.nextDouble(-.5,.25));
                t.width=random.nextFloat(.32f,.84f);t.height=random.nextFloat(1.1f,2f);
                t.obstacle=random.nextDouble(0,1.25);t.offset=random.nextDouble(.5,1.1);
                t.yaw=random.nextFloat(-720f,720f);t.pitch=random.nextFloat(-90f,90f);
                t.air=i%11==0;t.sprint=random.nextBoolean();t.usePlayerSpeed=random.nextBoolean();
                t.speed=random.nextDouble(.06,.5);t.base=random.nextDouble(.02,.4);
                t.jump=random.nextBoolean();t.boost=i%6-1;t.step=random.nextFloat(.25f,1.25f);
                t.mods=i%6;t.wasGrounded=random.nextBoolean();t.blocked=random.nextBoolean();
                t.wallX=i%3==0?.625:0;t.ceiling=i%5==0?2.25:0;t.margin=random.nextDouble(-.05,.11);
                t.forward=i%5==0?0:random.nextDouble(-1,1);t.strafe=i%3==0?0:random.nextDouble(-1,1);
                t.ticks=1+i%8;
                sample("holdout",t);
            }
        }
        void exceptions()throws Exception{
            for(int i=0;i<6;i++){
                var t=new Scene();t.noPlayer=i==0||i==4;t.noLevel=i==1;t.noSpeed=i==2;
                if(i==3||i==4){t.entry=Entry.SNAPSHOT;t.otherK=i==3;}
                t.otherJ=i==5;t.blocked=true;
                var r=sample("missing",t);
                check(r.value()==null && r.frames.getFirst().blocked && r.frames.getFirst().rise==-.25,r);
            }
            for(int i=0;i<9;i++){
                var t=new Scene();
                if(i<4){t.entry=Entry.values()[i];t.noState=true;}
                if(i==4){t.entry=Entry.SNAPSHOT;t.noVelocity=true;}
                t.noModifiers=i==5;t.noId=i==6;t.noShapes=i==7;
                if(i==8){t.entry=Entry.HEIGHT;t.nullShape=true;}
                var r=sample("invalid",t);
                check(!r.fault.equals("ok"),r);
            }
            for(var entry:Entry.values()){
                var t=new Scene();t.entry=entry;t.usePlayerSpeed=true;t.boost=1;t.sprint=true;
                t.velocity=new Vec3(.2,-.1,.15);t.obstacle=.5;t.wallX=.35;
                Result result=sample("fault-base",t);
                for(int i=1;i<=result.events.size();i++){
                    t.fail=i;
                    var r=sample("fault",t);
                    check(r.events.size()==i && r.fault.equals("injected"),r);
                }
            }
        }
        Trace all()throws Exception{
            controls();masks();boundaries();holdout();exceptions();
            var result=new Trace(cases,steps,contacts,blocked,rises,jumps,grounded,nullResults,injected,invalid,
                differences,stateDifferences,HexFormat.of().formatHex(digest.digest()));
            System.out.println(result);
            check(differences==0,result);
            return result;
        }
    }
    public static Trace compare(Path ref,Path rebuilt)throws Exception{return new Matrix(ref,rebuilt).all();}
    public static void main(String... args)throws Exception{
        compare(Path.of(args[0]),Path.of(args[1]));
        System.out.println("PASS WALK simulation, real Minecraft collision shapes, steps, jump and default masks");
    }
}
