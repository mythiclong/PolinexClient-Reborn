import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.reflect.Field;
import java.nio.charset.StandardCharsets;
import java.nio.file.Path;
import java.security.MessageDigest;
import java.util.*;
import java.util.jar.JarFile;
import it.unimi.dsi.fastutil.longs.Long2ByteOpenHashMap;
import it.unimi.dsi.fastutil.longs.Long2DoubleOpenHashMap;
import net.minecraft.core.BlockPos;
import org.objectweb.asm.*;
import org.objectweb.asm.commons.*;

/**
 * Execute Powder's directional search, queue, neighbor expansion, parent chain and choice
 * from each archive. The player, initial support block, clock, event subscription and
 * cached material bytes are inputs. The fixture never supplies a path or a path score.
 */
public final class PowderChoiceProbe extends ClassLoader {
    private static final String C="me/octo/client/",U=C+"utils/",P=U+"player/pathfinder/";
    private static final String ROOT=P+"lIlIIIlIlIllllllIllllIIIIllIlllIIllIlllIlIIllIlllllllIllIIIIlIIIIIIIIllllIIIlllIlIlII", MAIN=P+"IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI", BOX=MAIN+"$llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll", AUX=U+"llIIlIllllIllllIlIIIlllIllllIlllIlIllIIIIlIlIlllIIIllIIlllIIllllIlllIIIllIlIIIIIIIlll";
    private static final String OWNER="IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl", YAW="lIIlIlIlIllIlIIIlllIllllIllIIlllllIlIlIIlIIlIIlIIlllIlllIIllIIlllIIIIIlIIIIIlIlllllIl", GOAL="IIllIlIIIIlIllllllllllIlIIllIIIIllIlIllIlllIIlIIlIIIIIlIlIIlIlIIlIllIllIIIIIllllIlIIl", MODE="IIllIllIlllIlllIIllIlIIlllIlIIlIIIIIIIlIllIlIlIlIIIlIIIlllIIIIlIllIlIlIlllIIIllIllIll";
    private static final BlockPos START=new BlockPos(400,100,400);
    private static void check(boolean ok,Object message){ if(!ok)throw new AssertionError(message); }
    public static class GameBase {}
    public static class Entity {}
    public static final class Player extends Entity {}
    public static final class Client {
        static Client running;
        public Player player;
        public static Client getInstance(){return running;}
    }
    public static final class Support {
        public static final Support IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI=new Support();
        public BlockPos a(Entity entity){
            check(entity!=null && entity==Client.running.player,"landing receiver");
            calls++;
            return start;
        }
    }
    public static final class Clock { public void f(){ resets++; } }
    public static final class Hub {
        public static final Hub IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl=new Hub();
        public final Bus lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII=new Bus();
    }
    public static final class Bus {
        public void a(Object listener){ subscribed.add(listener); }
    }
    private static final Map<String,Class<?>> EXTERNAL=Map.of(
            C+"llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll",Hub.class,C+"events/impl/base/IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI",Bus.class,
            U+"lllIlIIllIlIIIIIllllIllIlllllIlIIIIIIlIlIllIIlIIlllIllIlllllIIIIIIlIIIIIlIllllIlllIll",GameBase.class,U+"lIIllIIIlllIIIlIIIIllllllIIlllIIllllIIIllllllllIIlIIIlllIllllIlllIllIIIIIIllIIIlllIlI",Clock.class,
            MAIN,Support.class,"net/minecraft/client/Minecraft",Client.class,
            "net/minecraft/world/entity/Entity",Entity.class,
            "net/minecraft/client/player/LocalPlayer",Player.class);
    private static final List<Object> subscribed=new ArrayList<>();
    private static BlockPos start;
    private static int calls,resets;
    private final Map<String,byte[]> definitions=new HashMap<>();
    private final Class<?> root;
    private final Client client=new Client();
    private final Object instance;
    private final java.lang.invoke.MethodHandle compute;
    private final Field yaw,goal,mode;
    private final Terrain terrain=new Terrain();
    private final List<Long> targets=new ArrayList<>();

    private PowderChoiceProbe(Path path)throws Exception{
        super(PowderChoiceProbe.class.getClassLoader());
        var mapper=new Remapper(Opcodes.ASM9){
            @Override public String map(String type){
                var replacement=EXTERNAL.get(type);
                return replacement==null?type:Type.getInternalName(replacement);
            }
        };
        try(var input=new JarFile(path.toFile())){
            for(String name:List.of(ROOT,ROOT+"$IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI",ROOT+"$llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll",ROOT+"$IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll",BOX,BOX+"$IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll",MAIN+"$IIIIIIIIlIIIIIlIlllIllllIllllIlIlllIIllIIlllIIIlIIIlllIlIlIlIIlllIIlllIIIIIlIIIlIIllI",
                    U+"IIllIIIIllIlIIIlIIIIlIIlIIllIlIIlIIlIlIlIlIIIIlllIIIIlIllllIlIllIIIIIIlllIlllIIIIllII",U+"IlIIIllIllIIIIIIIIllIIIIIlIlIIIlIllIlllIlIlIlIIIllIlIIIlIIlIlIllIllIIlllIlllIllllIlIl",AUX,AUX+"$llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll")){
                try(var in=input.getInputStream(Objects.requireNonNull(input.getJarEntry(name+".class"),name))){
                    var reader=new ClassReader(in);
                    var output=new ClassWriter(0);
                    reader.accept(new ClassRemapper(output,mapper),ClassReader.SKIP_DEBUG);
                    definitions.put(name.replace('/','.'),output.toByteArray());
                }
            }
        }
        subscribed.clear();
        Client.running=client;
        root=type(ROOT);
        instance=field(OWNER).get(null);
        check(subscribed.size()==1 && subscribed.getFirst()==instance,"registration");
        for(String name:List.of(U+"IIllIIIIllIlIIIlIIIIlIIlIIllIlIIlIIlIlIlIlIIIIlllIIIIlIllllIlIllIIIIIIlllIlllIIIIllII",AUX,BOX,U+"IlIIIllIllIIIIIIIIllIIIIIlIlIIIlIllIlllIlIlIlIIIllIlIIIlIIlIlIllIllIIlllIlllIllllIlIl"))type(name);
        compute=MethodHandles.publicLookup().findVirtual(root,"a",MethodType.methodType(List.class,boolean.class));
        yaw=field(YAW);goal=field(GOAL);mode=field(MODE);
        field("IIllIlIlIlIIlIIIlIIIIlIlIllllIlIlIIIIlIIlIIlIIlllIllllllIlIIIlIllIllIlllIlIllIllIllIl").set(null,terrain);
        // The visited cost map is cleared once per search attempt, after writing its goal.
        field("llIIllIIllIlIIlIIllllIlIlIIllIlIIIlIIlIIIIlIIIIllIllllIIlIIlllIllIllIlIllIIlllIlIlIlI").set(null,new Long2DoubleOpenHashMap(){
            @Override public void clear(){
                try { targets.add(goal.getLong(null)); }
                catch(IllegalAccessException e){ throw new AssertionError(e); }
                super.clear();
            }
        });
    }
    @Override protected Class<?> findClass(String name)throws ClassNotFoundException{
        var bytes=definitions.get(name);
        if(bytes==null)throw new ClassNotFoundException(name);
        return defineClass(name,bytes,0,bytes.length);
    }
    private Class<?> type(String name)throws ClassNotFoundException{
        var cl=Class.forName(name.replace('/','.'),true,this);
        check(cl.getClassLoader()==this,"classpath leak "+name);
        return cl;
    }
    private Field field(String name)throws Exception{
        var result=root.getDeclaredField(name);
        result.setAccessible(true);
        return result;
    }

    private enum Shape { FORWARD,LEFT,RIGHT,BOTH,EMPTY,CROSS,SHORT,OPEN,BAD,RIGHT_BETTER,LEFT_BETTER }
    private record Input(Shape shape,BlockPos at,float angle,boolean mode,boolean player,int fail) {}
    private record Result(List<BlockPos> path,String fault,int angle,boolean mode,int supports,int resets,
                          List<Long> targets,int reads,int clears,long order) {
        String brief(){return "path="+(path==null?null:List.of(path.size(),path.getFirst(),path.getLast()))
                +" turn="+Float.intBitsToFloat(angle)+" tries="+targets.size()+" reads="+reads+" fault="+fault;}
    }
    private static final class Failure extends RuntimeException {}
    private static final Failure INJECTED=new Failure();
    private static final class Terrain extends Long2ByteOpenHashMap {
        long order;
        int reads,clears;
        Input config;
        @Override public void clear(){super.clear();clears++;}
        @Override public byte get(long key){
            if(++reads>3_000_000)throw new AssertionError("terrain read bound");
            if(reads==config.fail)throw INJECTED;
            int dx=(int)(key>>38)-start.getX(),dz=(int)(key<<38>>38)-start.getZ();
            int dy=((int)(key>>>26)<<20>>20)-start.getY();
            boolean pass=switch(config.shape){
                case FORWARD -> dx==0 && dz<=0;
                case LEFT -> dz==0 && dx<=0;
                case RIGHT -> dz==0 && dx>=0;
                case BOTH -> dz==0;
                case EMPTY -> dx==0 && dz==0;
                case CROSS -> dz==0 || dx==0;
                case SHORT -> dx==0 && dz>=-14 && dz<=0;
                case OPEN,BAD -> true;
                case RIGHT_BETTER -> dz==0 || dx>0 && Math.abs(dz)<=2;
                case LEFT_BETTER -> dz==0 || dx<0 && Math.abs(dz)<=2;
            };
            byte value=(byte)(dy==0&&!pass || config.shape==Shape.BAD && dy>0?0:1);
            order=Long.rotateLeft(order^key,13)*0x1b3L+value;
            return value;
        }
    }
    @SuppressWarnings("unchecked")
    private Result run(Input input)throws Exception{
        Client.running=client;
        client.player=input.player?new Player():null;
        start=input.at;
        calls=resets=terrain.reads=terrain.clears=0;
        terrain.order=0L;terrain.config=input;
        yaw.setFloat(null,input.angle);
        mode.setBoolean(null,!input.mode);
        targets.clear();
        List<BlockPos> path=null;
        String fault="";
        try {
            path=(List<BlockPos>)compute.invoke(instance,input.mode);
        } catch (Throwable thrown) {
            if (thrown==INJECTED)fault="injected";
            else if (thrown instanceof ClassCastException)fault="cast";
            else if (thrown instanceof Error e)throw e;
            else throw new AssertionError(input.toString(),thrown);
        }
        return new Result(path==null?null:List.copyOf(path),fault,Float.floatToIntBits(yaw.getFloat(null)),
                mode.getBoolean(null),calls,resets,List.copyOf(targets),terrain.reads,terrain.clears,terrain.order);
    }

    public record Trace(int cases,String sha256,int paths,int turns,int attempts,int interrupted,
                        int noPlayer,int noSupport,long reads) {}
    private static final class Matrix {
        final PowderChoiceProbe oracle,candidate;
        final MessageDigest hash=MessageDigest.getInstance("SHA-256");
        int cases,paths,turns,attempts,interrupted,noPlayer,noSupport,casts;
        long reads;
        final Map<String,Integer> differences=new TreeMap<>();
        Matrix(Path source,Path other)throws Exception {
            oracle=new PowderChoiceProbe(source);
            candidate=other==null?null:new PowderChoiceProbe(other);
        }
        Result sample(String group,Input input)throws Exception{
            var r=oracle.run(input);
            if(candidate!=null) {
                var got=candidate.run(input);
                if(got.fault.equals("cast"))casts++;
                if(!r.equals(got)){
                    if(!differences.containsKey(group)){
                        System.out.println("different "+group+" "+input+" actual="+got.brief()+" expected="+r.brief());
                    }
                    differences.merge(group,1,Integer::sum);
                }
            }
            check(!r.fault.equals("cast"),input);
            if(input.fail>0) {
                check(r.fault.equals("injected") && r.reads==input.fail,input);
                interrupted++;
            } else check(r.fault.isEmpty(),r);
            if(!input.player) {
                noPlayer++;
                check(r.resets==0 && r.clears==0 && r.supports==0 && r.targets.isEmpty() && r.mode!=input.mode,r);
            } else {
                check(r.resets==1 && r.clears==1 && r.supports==1 && r.mode==input.mode,r);
                if(input.at==null) {
                    noSupport++;
                    check(r.reads==0 && r.targets.isEmpty() && r.path==null,r);
                }
            }
            if(r.path!=null) {
                paths++;
                check(r.path.size()>=10 && r.path.getFirst().equals(input.at),r);
                for(int i=1;i<r.path.size();i++){
                    var a=r.path.get(i-1);
                    var b=r.path.get(i);
                    int dx=Math.abs(b.getX()-a.getX()),dz=Math.abs(b.getZ()-a.getZ());
                    check(a.getY()==b.getY() && Math.max(dx,dz)==1,r);
                }
            }
            if(r.angle!=Float.floatToIntBits(input.angle)) {
                turns++;
                float after=Float.intBitsToFloat(r.angle);
                check(r.path!=null && (after==input.angle-90.0f || after==input.angle+90.0f),r);
            }
            check(r.targets.size()<=35,r);
            cases++;
            reads+=r.reads;
            attempts+=r.targets.size();
            hash.update((group+" "+input+" "+r+"\n").getBytes(StandardCharsets.UTF_8));
            return r;
        }

        void controls()throws Exception {
            for(var shape:Shape.values()){
                var r=sample("controls",new Input(shape,START,0,false,true,0));
                int dx=0,dz=0,tries=0,turn=0;
                switch(shape) {
                    case FORWARD,CROSS,OPEN -> {dz=-27;tries=1;}
                    case SHORT -> {dz=-12;tries=2;}
                    case LEFT -> {dx=-12;tries=27;turn=-90;}
                    case RIGHT -> {dx=12;tries=27;turn=90;}
                    case BOTH -> {dx=-12;tries=19;turn=-90;}
                    case EMPTY -> tries=35;
                    case BAD -> tries=31;
                    case RIGHT_BETTER -> {dx=27;tries=19;turn=90;}
                    case LEFT_BETTER -> {dx=-27;tries=19;turn=-90;}
                }
                check(r.targets.size()==tries && r.angle==Float.floatToIntBits(turn),shape+" "+r);
                if(dx==0 && dz==0)check(r.path==null,r);
                else check(r.path.size()==Math.abs(dx+dz)+1 && r.path.getLast().equals(START.offset(dx,0,dz)),r);
                System.out.println("control "+shape+" "+r.brief());
                for(int failure:new int[]{1,2,31,r.reads/2,r.reads}) {
                    sample("failure",new Input(shape,START,0,false,true,failure));
                }
            }
            for(boolean player:new boolean[]{false,true})
                for(boolean mode:new boolean[]{false,true})
                    for(var pos:new BlockPos[]{null,START}) {
                        sample("availability",new Input(Shape.FORWARD,pos,0,mode,player,0));
                    }
        }

        void angles()throws Exception {
            for(float yaw:new float[]{-360,-180,-135,-90,-45,-30,-0.0f,0,29.999f,30,30.001f,45,60,
                    89.999f,90,120,135,180,225,270,360,450,Float.NaN,Float.NEGATIVE_INFINITY}) {
                for(var shape:List.of(Shape.LEFT,Shape.RIGHT,Shape.BOTH,Shape.SHORT,Shape.EMPTY)) {
                    sample("angles",new Input(shape,new BlockPos(-12,-35,-64),yaw,true,true,0));
                }
            }
            var random=new SplittableRandom(0x4c696e654d696e65L);
            for(int i=0;i<208;i++){
                var origin=new BlockPos(random.nextInt(-4096,4097),random.nextInt(-500,501),random.nextInt(-4096,4097));
                var shape=Shape.values()[random.nextInt(Shape.values().length)];
                sample("holdout",new Input(shape,origin,(float)random.nextDouble(-720,720),random.nextBoolean(),true,0));
            }
        }
        Trace all()throws Exception {
            controls();angles();
            var result=new Trace(cases,HexFormat.of().formatHex(hash.digest()),paths,turns,attempts,
                    interrupted,noPlayer,noSupport,reads);
            System.out.println(result+" differences="+differences+" castFailures="+casts);
            check(differences.isEmpty(),differences);
            return result;
        }
    }
    public static Trace compare(Path archive,Path other)throws Exception {
        return new Matrix(archive,other).all();
    }
    public static void main(String... args)throws Exception {
        Trace trace=compare(Path.of(args[0]),Path.of(args[1]));
        System.out.println("PASS "+trace.cases+" Powder directional searches");
    }
}
