import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.charset.StandardCharsets;
import java.nio.file.Path;
import java.security.MessageDigest;
import java.util.*;
import java.util.jar.JarFile;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import org.objectweb.asm.ClassWriter;
import org.objectweb.asm.Type;
import org.objectweb.asm.commons.ClassRemapper;
import org.objectweb.asm.commons.Remapper;
import org.objectweb.asm.tree.*;
import static org.objectweb.asm.Opcodes.*;

/** Exercise the walker, both collision forecasts and the actual movement simulator together.
 * Key reads can change between calls. World and attribute queries share the StepPhysicsProbe fixture.
 */
public final class WalkForecastProbe extends StepPhysicsProbe {
    static final String WALK="me/octo/client/IIIIIllIIlIIlllIIllllllIllIlIlIllllllllIIIIlIlIIIIlIlIlIlIllIlIIIIIIlllIIIIllIlllIlll", KEYS="me/octo/client/utils/player/llIIlllIIllIlllllllIllIlIIIIllllllIlIlIIllllllIllllIIIIlIIIlllllIlllIlIIlIlIllIIIlIIl", MODE="me/octo/client/IllIllllIlIllIIIlIlIlIllllllllIlIlIIllIIIIIllllIIlllIllIlIlIIIIIlIlllIlllIllIIlllllll";
    enum Query { FORWARD, STRAFE, SNAPSHOT, HELD, HELD_DEFAULT, TICK, TICK_DEFAULT, JUMP_TICK, ANY, ANY_DEFAULT }
    static class Plan extends Scene {
        Query query=Query.ANY;
        int keys,changes,changedKeys,nullGuard,skipSpeed,failKey,failGuard;
        Plan(){ticks=7;}
    }
    static Plan plan;
    static int readsOfKeys,guardCalls,attempts;
    public static class ReadKeys {
        public static final ReadKeys INSTANCE=new ReadKeys();
        public boolean a(String direction){
            int bit=switch(direction){
                case "forward"->1;case "backward"->2;case "left"->4;case "right"->8;
                default->throw new AssertionError(direction);
            };
            readsOfKeys++;
            int now=plan.changes>0 && readsOfKeys>plan.changes?plan.changedKeys:plan.keys;
            boolean down=(now&bit)!=0;
            event(direction+"="+down);
            if(plan.failKey==readsOfKeys)throw new kotlin.NoWhenBranchMatchedException();
            return down;
        }
    }
    public static class Mode {
        public static int[] l(){
            guardCalls++;event("guard");
            if(plan.failGuard==guardCalls)throw new kotlin.NoWhenBranchMatchedException();
            return guardCalls==plan.nullGuard?null:new int[0];
        }
    }
    public static class Host {public Client context;}
    public static class WatchPlayer extends Player {
        @Override public Speed getAttribute(Holder value){
            attempts++;
            Speed result=super.getAttribute(value);
            return attempts==plan.skipSpeed?null:result;
        }
    }
    final Class<?> owner;
    final boolean hasExtra;
    final EnumMap<Query,Method> queries=new EnumMap<>(Query.class);
    static final Remapper FORECAST=new Remapper(ASM9){
        @Override public String map(String name){
            if(name.equals(MODE))return Type.getInternalName(Mode.class);
            if(name.equals(KEYS))return Type.getInternalName(ReadKeys.class);
            return MAP.map(name);
        }
        @Override public String mapFieldName(String owner,String name,String desc){
            if(owner.equals(WALK) && name.equals("lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI"))return "context";
            if(owner.equals(KEYS) && name.equals("IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI"))return "INSTANCE";
            return name;
        }
    };
    WalkForecastProbe(Path archive)throws Exception{
        super(archive);
        try(var jar=new JarFile(archive.toFile())){
            var option=WalkArrivalProbe.read(jar,"me/octo/client/IIIIIllIIlIIlllIIllllllIllIlIlIllllllllIIIIlIlIIIIlIlIlIlIllIlIIIIIIlllIIIIllIlllIlll$llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll");
            for(String desc:List.of("(ZZZZ)V","(ZZZZILkotlin/jvm/internal/DefaultConstructorMarker;)V","()V"))WalkArrivalProbe.require(option,"<init>",desc);
            hasExtra=option.methods.stream().anyMatch(m->m.name.equals("<init>") && m.desc.equals("([Ljava/lang/Object;)V"));
            var src=WalkArrivalProbe.read(jar,WALK);
            var dst=WalkArrivalProbe.base(src,Set.of());
            dst.superName=Type.getInternalName(Host.class);
            for(var i:dst.methods.getFirst().instructions)if(i instanceof MethodInsnNode m)m.owner=dst.superName;
            List<String> specs=List.of("h()D","i()D","u()Lme/octo/client/utils/player/pathfinder/llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll$IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI;","a(ID)Z","a(Lme/octo/client/IIIIIllIIlIIlllIIllllllIllIlIlIllllllllIIIIlIlIIIIlIlIlIlIllIlIIIIIIlllIIIIllIlllIlll;IDILjava/lang/Object;)Z","a(DDID)Ljava/lang/Integer;",
                "a(Lme/octo/client/IIIIIllIIlIIlllIIllllllIllIlIlIllllllllIIIIlIlIIIIlIlIlIlIllIlIIIIIIlllIIIIllIlllIlll;DDIDILjava/lang/Object;)Ljava/lang/Integer;","a(DDZI)Ljava/lang/Integer;","a(IDDZD)Z","a(Lme/octo/client/IIIIIllIIlIIlllIIllllllIllIlIlIllllllllIIIIlIlIIIIlIlIlIlIllIlIIIIIIlllIIIIllIlllIlll;IDDZDILjava/lang/Object;)Z","a(Ljava/lang/Throwable;)Ljava/lang/Throwable;");
            for(String spec:specs){
                int k=spec.indexOf('(');
                dst.methods.add(WalkArrivalProbe.require(src,spec.substring(0,k),spec.substring(k)));
            }
            ClassWriter cw=new ClassWriter(ClassWriter.COMPUTE_MAXS);
            dst.accept(new ClassRemapper(cw,FORECAST));
            byte[] bytes=cw.toByteArray();
            owner=defineClass(WALK.replace('/','.'),bytes,0,bytes.length);
            for(int i=0;i<Query.values().length;i++){
                String spec=specs.get(i);
                String method=spec.substring(0,spec.indexOf('('));
                String desc=FORECAST.mapMethodDesc(spec.substring(method.length()));
                var found=Arrays.stream(owner.getDeclaredMethods()).filter(m->m.getName().equals(method)
                    && Type.getMethodDescriptor(m).equals(desc)).toList();
                check(found.size()==1,method+desc);
                Method m=found.getFirst();m.setAccessible(true);queries.put(Query.values()[i],m);
            }
        }
    }

    record Reading(Frame result,List<Object> log,int attempts,int keys,int guards,int contacts,String fault){
        String brief(){return result+" ticks="+attempts+" keys="+keys+" guards="+guards+" "+fault;}
    }
    Reading evaluate(Plan p)throws Exception{
        plan=p;reset(p);
        guardCalls=readsOfKeys=attempts=0;
        if(!p.noPlayer)client.player=new WatchPlayer();
        set.invoke(simulator,p.blocked);rise.setDouble(null,-.125);
        Host h=(Host)owner.getConstructor().newInstance();h.context=client;
        Method m=queries.get(p.query);
        Object value=null;
        String fault="ok";
        try{
            value=switch(p.query){
                case FORWARD,STRAFE,SNAPSHOT -> m.invoke(h);
                case HELD -> m.invoke(h,p.ticks,p.margin);
                case HELD_DEFAULT -> m.invoke(null,h,p.ticks,p.margin,p.mask,null);
                case TICK -> m.invoke(h,p.forward,p.strafe,p.ticks,p.margin);
                case TICK_DEFAULT -> m.invoke(null,h,p.forward,p.strafe,p.ticks,p.margin,p.mask,null);
                case JUMP_TICK -> m.invoke(h,p.forward,p.strafe,p.jump,p.ticks);
                case ANY -> m.invoke(h,p.ticks,p.forward,p.strafe,p.usePlayerSpeed,p.margin);
                case ANY_DEFAULT -> m.invoke(null,h,p.ticks,p.forward,p.strafe,p.usePlayerSpeed,p.margin,p.mask,null);
            };
        }catch(InvocationTargetException ex){
            Throwable t=ex.getCause();
            if(t==FAILURE)fault="failure";
            else if(t instanceof kotlin.NoWhenBranchMatchedException && (p.failGuard>0||p.failKey>0))fault="branch";
            else if(t instanceof NullPointerException && p.noVelocity && t.getMessage().contains("getDeltaMovement(...)"))fault="velocity";
            else throw ex;
        }
        return new Reading(frame(value),log,attempts,readsOfKeys,guardCalls,contacts,fault);
    }
    public record Trace(int cases,int keyReads,int attempts,int contacts,int collisions,int changes,int nullGuards,
        int retries,int failures,int invalid,int differences,int valueDifferences,int keyDifferences,
        boolean extraConstructor,String sha256){}
    private static class Matrix {
        final WalkForecastProbe original,other;
        final MessageDigest digest=MessageDigest.getInstance("SHA-256");
        final Map<Query,Integer> changed=new EnumMap<>(Query.class);
        int cases,keyReads,attempts,contacts,collisions,changes,nullGuards,retries,failures,invalid;
        int differences,valueDifferences,keyDifferences;
        Matrix(Path source,Path rebuilt)throws Exception{
            original=new WalkForecastProbe(source);
            other=rebuilt==null?null:new WalkForecastProbe(rebuilt);
            check(!original.hasExtra,"unexpected constructor");
        }
        void hash(String text){digest.update(text.getBytes(StandardCharsets.UTF_8));}
        void coord(double v){hash(Math.round(v*1e8)+"|");}
        Reading sample(String group,Plan p)throws Exception{
            Reading a=original.evaluate(p),b=other==null?a:other.evaluate(p);
            if(!a.equals(b)){
                if(!a.result.equals(b.result))valueDifferences++;
                if(a.keys!=b.keys)keyDifferences++;
                if(differences++<4)System.out.println("first "+p.query+" "+group+" expected="+a.brief()+" actual="+b.brief());
                changed.merge(p.query,1,Integer::sum);
            }
            keyReads+=a.keys;attempts+=a.attempts;contacts+=a.contacts;
            if(p.changes>0 && a.keys>p.changes)changes++;
            if(p.nullGuard>0 && a.guards>=p.nullGuard)nullGuards++;
            if(p.skipSpeed>0 && a.attempts>p.skipSpeed)retries++;
            if(a.fault.equals("velocity"))invalid++;
            else if(!a.fault.equals("ok"))failures++;
            if(Boolean.TRUE.equals(a.result.value()) || a.result.value() instanceof Integer)collisions++;
            hash((++cases)+"|"+group+"|"+p.query+"|"+a.fault+"|"+a.result.value()+"|"+a.result.blocked()+"|");
            coord(a.result.rise());
            for(Object event:a.log){
                if(event instanceof AABB box){
                    hash("B");coord(box.minX);coord(box.minY);coord(box.minZ);coord(box.maxX);coord(box.maxY);coord(box.maxZ);
                }else hash(event+"|");
            }
            hash("\n");
            return a;
        }
        void controls()throws Exception{
            var t=new Plan();t.query=Query.FORWARD;t.keys=2;t.changes=2;t.changedKeys=3;
            var read=sample("back-then-forward",t);
            check(read.keys==3 && Double.valueOf(0).equals(read.result.value()),read);
            t.query=Query.STRAFE;t.keys=12;t.changedKeys=8;
            read=sample("both-then-right",t);
            check(read.keys==4 && Double.valueOf(1).equals(read.result.value()),read);
            t=new Plan();t.query=Query.HELD;t.keys=3;
            var idle=sample("opposed",t);
            check(Boolean.FALSE.equals(idle.result.value()) && idle.attempts==0,idle);
            t.query=Query.TICK;t.obstacle=1;
            var wall=sample("wall",t);
            check(Integer.valueOf(1).equals(wall.result.value()) && wall.attempts==1,wall);
            t.obstacle=.5;
            var step=sample("step",t);
            check(step.result.value()==null && step.attempts==7,step);
            t.obstacle=2;t.offset=.64;
            var later=sample("later",t);
            check(later.result.value() instanceof Integer i && i>1 && i==later.attempts,later);
            t.query=Query.JUMP_TICK;t.jump=true;
            var jump=sample("jump",t);
            check(jump.result.value() instanceof Integer && jump.attempts>1,jump);
            t.query=Query.ANY;t.skipSpeed=1;t.offset=.35;
            var retry=sample("recover",t);
            check(Boolean.TRUE.equals(retry.result.value()) && retry.attempts==2,retry);
            for(var q:new Query[]{Query.TICK,Query.JUMP_TICK}){
                t.query=q;
                var stop=sample("missing",t);
                check(stop.result.value()==null && stop.attempts==1,stop);
                t.skipSpeed=0;t.ticks=Integer.MAX_VALUE;
                var bound=sample("upper",t);
                check(Integer.valueOf(1).equals(bound.result.value()),bound);
                t.skipSpeed=1;t.ticks=7;
            }
            t=new Plan();t.obstacle=1;t.nullGuard=1;
            for(var q:new Query[]{Query.ANY,Query.ANY_DEFAULT,Query.HELD_DEFAULT,Query.SNAPSHOT}){
                t.query=q;t.keys=1;t.mask=30;
                var shorted=sample("guard",t);
                check(shorted.log.size()==1 && (q==Query.SNAPSHOT?shorted.result.value()==null:Boolean.FALSE.equals(shorted.result.value())),shorted);
            }
        }
        void keySequences()throws Exception{
            for(var q:new Query[]{Query.FORWARD,Query.STRAFE,Query.HELD,Query.HELD_DEFAULT})
            for(int i=0;i<16;i++)for(int after=0;after<16;after++)for(int j=0;j<4;j++){
                var t=new Plan();t.query=q;t.keys=i;t.changes=j;t.changedKeys=after;
                t.obstacle=1;t.wallX=.4;t.margin=.04;t.mask=after;t.ticks=3;
                sample("read",t);
            }
        }
        void branches()throws Exception{
            for(var q:Query.values())for(int i=0;i<64;i++)for(int k=0;k<4;k++){
                var t=new Plan();t.query=q;t.keys=i%16;t.mask=i;t.nullGuard=k;
                t.margin=.09;t.offset=.46;t.obstacle=1;t.wallX=.51;t.forward=i%3-1;t.strafe=i%5==0?0:1;
                t.ticks=i%10-2;t.usePlayerSpeed=true;t.jump=true;t.noPlayer=i%19==0;
                t.skipSpeed=i%13==0?1:0;
                sample("branch",t);
            }
        }
        void holdout()throws Exception{
            Random random=new Random(0x1f6835caL);
            for(int i=0;i<1650;i++){
                var t=new Plan();t.query=Query.values()[3+i%7];t.keys=random.nextInt(16);
                t.changes=i%5;t.changedKeys=random.nextInt(16);t.mask=random.nextInt();
                t.velocity=new Vec3(random.nextDouble(-.4,.4),random.nextDouble(-.15,.05),random.nextDouble(-.2,.5));
                t.ticks=random.nextInt(1,13);t.boost=i%4-1;t.jump=random.nextBoolean();t.margin=random.nextDouble(-.04,.09);
                t.obstacle=random.nextDouble(0,2);t.wallX=random.nextDouble(.45,1.5);t.offset=random.nextDouble(.45,1.75);
                t.ceiling=i%3==0?2.125:0;t.floor=i%5==0?63.875:64;t.step=random.nextFloat(.25f,1.1f);
                t.forward=i%4==0?0:random.nextDouble(-1,1);t.strafe=i%3==0?0:random.nextDouble(-1,1);
                t.sprint=random.nextBoolean();t.yaw=random.nextFloat(-720,720);t.usePlayerSpeed=random.nextBoolean();
                t.blocked=random.nextBoolean();t.wasGrounded=random.nextBoolean();t.skipSpeed=i%6==0?2:0;
                t.noLevel=i%89==0;t.noSpeed=i%101==0;
                sample("holdout",t);
            }
        }
        void errors()throws Exception{
            for(var q:Query.values()){
                var t=new Plan();t.query=q;t.obstacle=1;t.keys=15;t.changes=2;t.changedKeys=2;
                t.usePlayerSpeed=true;t.ticks=2;t.boost=1;
                var base=sample("base",t);
                for(int i=1;i<=base.log.size();i++){
                    t.fail=i;
                    var failed=sample("injected",t);
                    check(failed.log.size()==i && failed.fault.equals("failure"),failed);
                }
                t.fail=0;
                for(int i=1;i<=base.guards;i++){
                    t.failGuard=i;
                    var read=sample("guard-throw",t);
                    check(read.fault.equals("branch"),read);
                }
                t.failGuard=0;
                for(int i=1;i<=base.keys;i++){
                    t.failKey=i;
                    var read=sample("key-throw",t);
                    check(read.fault.equals("branch"),read);
                }
                t.failKey=0;
                if(q!=Query.FORWARD && q!=Query.STRAFE){
                    t.keys=1;t.changes=0;t.noVelocity=true;
                    var bad=sample("null",t);
                    check(bad.fault.equals("velocity"),bad);
                }
            }
        }
        Trace all()throws Exception{
            controls();keySequences();branches();holdout();errors();
            var trace=new Trace(cases,keyReads,attempts,contacts,collisions,changes,nullGuards,retries,failures,
                invalid,differences,valueDifferences,keyDifferences,other!=null && other.hasExtra,
                HexFormat.of().formatHex(digest.digest()));
            System.out.println("changed "+changed);
            System.out.println(trace);
            check(differences==0 && !trace.extraConstructor,trace);
            return trace;
        }
    }
    public static Trace forecast(Path original,Path rebuilt)throws Exception{return new Matrix(original,rebuilt).all();}
    public static void main(String... args)throws Exception{
        forecast(Path.of(args[0]),Path.of(args[1]));
        System.out.println("PASS WALK held keys, first collision tick, initial jump and retry with Minecraft geometry");
    }
}
