import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.charset.StandardCharsets;
import java.nio.file.Path;
import java.security.MessageDigest;
import java.util.*;
import net.minecraft.core.BlockPos;
import net.minecraft.world.phys.Vec3;

/**
 * Exercise the mining candidate scan through its real entry point and directly.
 * The supplied level records every read. The archive supplies the ore predicates.
 */
public class CommissionOreProbe {
    static final String P="me/octo/client/", U=P+"utils/", MC="net/minecraft/";
    static final String BLOCK=MC+"world/level/block/", POS=MC+"core/BlockPos";
    static final String TEST="(L"+BLOCK+"state/BlockState;)Z";
    static final String OWNER=P+"IIlIIlIlIlIIIlIIIIIlIlllllIlIIIlllIllllIlIIlIlIIIllllIllIllllIlIlIIIlIIlIIlllllIIlIII";
    static final Vec3 EYE=new Vec3(12.25,19.0,7.875);
    static final Vec3 BIAS=new Vec3(0.125,-0.125,0.25);
    static final BlockPos ORIGIN=new BlockPos(-16,149,15);
    static final IllegalStateException STOP=new IllegalStateException("controlled terrain failure");
    static StringBuilder log;
    static List<BlockPos> centers;
    static int lookups, checks, fail, pattern, nullGuard;
    static void record(String op) { log.append(op).append(';'); }
    static String at(BlockPos p) { return p.getX()+","+p.getY()+","+p.getZ(); }
    static String vector(Vec3 v) { return v==null?"-":v.x+"/"+v.y+"/"+v.z; }
    static void ensure(boolean value,Object label) { if(!value)throw new AssertionError(label); }

    public static final class Guard {
        public static String d() { record("branch");return nullGuard==0?"ok":null; }
    }
    public enum Material {
        LIGHT_BLUE_WOOL, PRISMARINE, PRISMARINE_WALL, PRISMARINE_BRICKS,
        DARK_PRISMARINE, GRAY_WOOL, CYAN_TERRACOTTA, POLISHED_DIORITE, BEDROCK,
        STONE, AIR, WHITE_WOOL
    }
    static final Material[] TYPES=Material.values();
    public record State(Material material) {
        public boolean is(Object value) {
            int k=((Material)value).ordinal();
            log.append((char)('a'+k));
            if (++checks==-fail) throw STOP;
            return value==material;
        }
    }
    public static class Predicates {
        public static int[] c() { return guard; }
        static final int[] guard={1};
    }
    public static final class Ores {
        public static final Ores IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl=new Ores();
        final Object subject;
        final Method p,k;
        private Ores(){subject=null;p=k=null;}
        Ores(Path file) throws Exception {
            Class<?> type=MethodFixture.extract(file,U+"IIlIIIIlIIIIlllllIlIIlIIllIIlIIllllIlllIlIIlIIlIllIIIIlIlIllIlIIlIlIlIIlIIIIlllIIlIIl",Predicates.class,
                    Map.of(BLOCK+"Block",Material.class,BLOCK+"Blocks",Material.class,
                            BLOCK+"state/BlockState",State.class),
                    "p"+TEST,"k"+TEST,"h"+TEST,"i"+TEST,"j"+TEST);
            subject=type.getConstructor().newInstance();
            p=type.getMethod("p",State.class);
            k=type.getMethod("k",State.class);
        }
        private boolean call(Method method,State state) {
            try { return (boolean)method.invoke(subject,state); }
            catch (InvocationTargetException e) {
                if (e.getCause() instanceof RuntimeException err) throw err;
                throw new AssertionError(e.getCause());
            } catch (ReflectiveOperationException e) { throw new AssertionError(e); }
        }
        public boolean p(State state) { return active.call(active.p,state); }
        public boolean k(State state) { return active.call(active.k,state); }
    }
    static Ores active;

    private static Material material(BlockPos p,int mode,int ordinal) {
        if (mode<TYPES.length) return TYPES[mode];
        return switch(mode) {
            case 12 -> TYPES[Math.floorMod(p.getX()*7+p.getY()*13+p.getZ()*19,TYPES.length)];
            case 13 -> p.equals(ORIGIN.above())?Material.POLISHED_DIORITE:Material.STONE;
            case 14 -> ordinal%3==2?Material.BEDROCK:Material.AIR;
            default -> ordinal==1?Material.STONE:Material.POLISHED_DIORITE;
        };
    }
    public static final class Level {
        public State getBlockState(BlockPos pos) {
            record("read"+at(pos));
            if (++lookups==fail) throw STOP;
            if (fail==Integer.MAX_VALUE) return null;
            return new State(material(pos,pattern,lookups));
        }
    }
    public static final class Client { public Level level=new Level(); }
    public static final class Positions {
        public static final Positions IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI=new Positions();
        public Vec3 g(BlockPos pos) {record("origin"+at(pos));return pos.getCenter();}
        public List<BlockPos> a(double low,double high,Vec3 start,BlockPos pos) {
            ensure(low==0.5 && high==3.0 && pos==ORIGIN && start.equals(ORIGIN.getCenter()),"position inputs");
            record("supports");return centers;
        }
    }
    public static final class Local {
        public static Vec3 w(){record("eye");return EYE;}
    }
    public static final class Clock { public void f(){record("timer");} }
    public static final class Target {}
    public int lIIIlIlIlIllllIllIIIIIlIlIllIIIIlIlIllllIIllllIIIlIllllIllIlIlIlllIllIlIIlIIIlIIIIlIl;
    public boolean IIIIlllIIlIIIIIlIIlIlIllIlIIIIlIllIllIlIlIIIlIIIIIIllIIIIllIllllllllIlllllIIllllIlIll;
    public List<Vec3> lIlllIllllllIlIIlIllIlIllIlIIlIIlIlllIlIIllIlIIIIIlIlIIIIllllIIIIllIllIllIllIlIIIIIII=List.of(BIAS);
    public List<BlockPos> llIIIllllIIIIIIIllIIIlIIlIIIIllIllIlIIllIIIIllllIlIlIllIlIlIllIlIlIIIlllllIIlIIIIIIIl=List.of(ORIGIN.below());
    public Target IIlllIllIIIIIIlIlIIIllIIlIlIllIIIIIIIIIIIIllIIIlIlllIIllIIllIIIllllIlIIllIlIIlIIIlIll=new Target();
    public Vec3 IIIllIlIlIlIlIIIlIIIllllIlIlIIIIIIllIIIlllllIIlIlIIIlIlIlIlIlIlllllIllllllIlIlIIlIIll=EYE,IlllIllllllIIIlIlIlllIlIIlIIIIlIlIIIllllIlllIlIlllIlllIllIIIIlIIllIIIIlIllIIlllllllII=EYE,IlIllllIlIIIIlIIIIIIllIlIllIlIlIIllIlIIlllIIllllllIIIIlIlIlIIlIIlIlIlIlIlIIIIIlllIIlI=BIAS;
    public ArrayList<BlockPos> llIlIIlIIIlIllIIlIIIIIllIIlllIIlIllIlllIIIllIlIlIlllIIlllIlIIIIIIIIIIIIlIlllllIlllIlI=new ArrayList<>(List.of(ORIGIN));
    public boolean IllIlIlIllIlllllIIIIIIIlIllIIllllIIIlIlllllIlIlIIIIlllIIllIIlIllllIlllIIIlIIIIIIlIIIl=true,IlIIlIlIllIlIlIIlIIIlllIlIIIlIlIllllIllIIlIIIlIIlllIIIIlllIIlllIllIIlIIlIlIIllIlIllII=true,IllllllIlIIlIIIlIIlIllIllllIIlIlllllIlIIIllIIIIIIllIllIIllllllllIllIllIIlIIIIIIIlIlIl;
    public HashMap<BlockPos,Long> IIIIIlIllIIIlIllIIIIIIlIlIlllIllIlIlIllIlIlIIlIlIIlIlIIllIIIlIlIlIIIlllIIIIllIlIIlIll=new HashMap<>(Map.of(ORIGIN,2L));
    public BlockPos llllIllIllllIIIlIIIlIIIIIIlIIIIIIlllIIllIllIIlIlIIllIlIIlIIlIlllllIllIIlIIllIlIllllII=ORIGIN;
    public long IIllllIIIlllIIIIIIIIIIlllIlIIlllIllIlIIlIlIlIIllllIlIlllIlIlIllIlIlllIlIIlIIIlIllIlIl=10,lIIIllIIIIlllllllllllllllllllIIlIIIIIlIIllIIlIIlIllIIllllIIIIlllIlIlIlllllIIIIlIlIIIl=7;
    public List<?> IIIlIIIlIllIIIllIllIIlIlIlIIllIIllIIIlIIIlIIlllIIIlllIIIIIIIlIlIlIlIIlIlIIlllIIIllIll=List.of();
    public HashMap<?,?> IIIlIIIlIlllIIllIlIllllIIlIllIllIIIIIIllIlllIlIllllIIllllIIIIlIllIlIlllIIlIlIIllIIIlI=new HashMap<>();
    public Clock IllllIllIlIIIllIlIIlIIllllIllIIllllIIIllIllIIllllIIllIlIlllllIlIlIIIIIllllIIlIlIIllIl=new Clock();
    private final Client client=new Client();
    public Client a(){record("client");return client;}
    public Vec3 g(){record("bias");return BIAS;}
    public void c(BlockPos pos){ensure(pos==ORIGIN,"base position");record("base");}
    String state() {
        return lIlllIllllllIlIIlIllIlIllIlIIlIIlIlllIlIIllIlIIIIIlIlIIIIllllIIIIllIllIllIllIlIIIIIII.stream().map(CommissionOreProbe::vector).toList()+"/"+(IIlllIllIIIIIIlIlIIIllIIlIlIllIIIIIIIIIIIIllIIIlIlllIIllIIllIIIllllIlIIllIlIIlIIIlIll==null)+"/"+vector(IIIllIlIlIlIlIIIlIIIllllIlIlIIIIIIllIIIlllllIIlIlIIIlIlIlIlIlIlllllIllllllIlIlIIlIIll)+"/"
                +llIlIIlIIIlIllIIlIIIIIllIIlllIIlIllIlllIIIllIlIlIlllIIlllIlIIIIIIIIIIIIlIlllllIlllIlI.size()+"/"+IllIlIlIllIlllllIIIIIIIlIllIIllllIIIlIlllllIlIlIIIIlllIIllIIlIllllIlllIIIlIIIIIIlIIIl+"/"+IIIIIlIllIIIlIllIIIIIIlIlIlllIllIlIlIllIlIlIIlIlIIlIlIIllIIIlIlIlIIIlllIIIIllIlIIlIll.size()+"/"+(llllIllIllllIIIlIIIlIIIIIIlIIIIIIlllIIllIllIIlIlIIllIlIIlIIlIlllllIllIIlIIllIlIllllII==null)+"/"+vector(IlllIllllllIIIlIlIlllIlIIlIIIIlIlIIIllllIlllIlIlllIlllIllIIIIlIIllIIIIlIllIIlllllllII)+"/"+IlIIlIlIllIlIlIIlIIIlllIlIIIlIlIllllIllIIlIIIlIIlllIIIIlllIIlllIllIIlIIlIlIIllIlIllII+"/"
                +IIllllIIIlllIIIIIIIIIIlllIlIIlllIllIlIIlIlIlIIllllIlIlllIlIlIllIlIlllIlIIlIIIlIllIlIl+"/"+(IIIlIIIlIllIIIllIllIIlIlIlIIllIIllIIIlIIIlIIlllIIIlllIIIIIIIlIlIlIlIIlIlIIlllIIIllIll==null)+"/"+vector(IlIllllIlIIIIlIIIIIIllIlIllIlIlIIllIlIIlllIIllllllIIIIlIlIlIIlIIlIlIlIlIlIIIIIlllIIlI)+"/"+(IIIlIIIlIlllIIllIlIllllIIlIllIllIIIIIIllIlllIlIllllIIllllIIIIlIllIlIlllIIlIlIIllIIIlI==null)+"/"+IllllllIlIIlIIIlIIlIllIllllIIlIlllllIlIIIllIIIIIIllIllIIllllllllIllIllIIlIIIIIIIlIlIl+"/"+lIIIllIIIIlllllllllllllllllllIIlIIIIIlIIllIIlIIlIllIIllllIIIIlllIlIlIlllllIIIIlIlIIIl;
    }
    private record Scene(int route,int radius,int layout,int type,int fail,boolean alt) {}
    // A first-offset failure makes the largest possible radius a bounded case
    // even in a version that incorrectly skips all level reads.
    private static final class FirstOffset extends BlockPos {
        FirstOffset() { super(10,64,-20); }
        @Override public BlockPos offset(int x,int y,int z) {
            ensure(x==-Integer.MAX_VALUE && y==x && z==x,"first offset");
            record("first");
            throw STOP;
        }
    }
    private static List<BlockPos> centers(int layout) {
        return switch(layout) {
            case 0 -> List.of();
            case 1 -> List.of(ORIGIN);
            case 2 -> List.of(ORIGIN,ORIGIN);
            case 3 -> List.of(ORIGIN,ORIGIN.west(),ORIGIN.above(),ORIGIN.south());
            case 4 -> List.of(new BlockPos(-136,4,-250),ORIGIN.north(),ORIGIN,ORIGIN.south());
            case 5 -> List.of(new BlockPos(Integer.MAX_VALUE,Integer.MIN_VALUE,0));
            case 6 -> Arrays.asList(ORIGIN,null);
            case 7 -> null;
            case 8 -> List.of(new FirstOffset());
            default -> throw new AssertionError(layout);
        };
    }
    private record Output(String status,List<BlockPos> blocks,String state,int reads,int predicates,String trace) {}
    private static final class Runner {
        final Class<?> impl;
        final Method candidates,start;
        final Ores ores;
        Runner(Path file) throws Exception {
            var types=new HashMap<String,Class<?>>();
            types.put(P+"IlIIllIlIllIlIlllIIIIIllIIlIlllIlIIlllllIlIlIIlIIllIIIIIIlIlllIlIlIllIIlIlIlIlIlIIlII$llllIllIIlllIllIIlllIllIIIIlIlIIIIIllIIIlIlllIIllIIllllllIlIlllIIIllIlIIlIlIIllIIIIll",Guard.class);
            types.put(U+"IIlIIIIlIIIIlllllIlIIlIIllIIlIIllllIlllIlIIlIIlIllIIIIlIlIllIlIIlIlIlIIlIIIIlllIIlIIl",Ores.class);
            types.put(U+"lIllIIlIlIlIlllllIlIIIIlIIlllllllIlllIllIIIlllIIlIIlIllllllllIlIlIlllIlIIIIllIlIIIllI",Positions.class);
            types.put(U+"player/IllIIlIIIIlIIIlIlIlllllIIIIlllllIlIllIllIIllIIlllIllllIIIlIIIllIIlIIIIllIlIlIIIlllIll",Local.class);
            types.put(U+"lIIllIIIlllIIIlIIIIllllllIIlllIIllllIIIllllllllIIlIIIlllIllllIlllIllIIIIIIllIIIlllIlI",Clock.class);
            types.put(P+"IIIlIIlIIlIIlllllIIIIlllIllllllllIIIIlllIIlIIIllIlIIIIIlllIllIIllIlIlIlIIlIIIlIllIlll",CommissionOreProbe.class);
            types.put(P+"IIIlIIlIIlIIlllllIIIIlllIllllllllIIIIlllIIlIIIllIlIIIIIlllIllIIllIlIlIlIIlIIIlIllIlll$IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI",Target.class);
            types.put(BLOCK+"Block",Material.class);
            types.put(BLOCK+"Blocks",Material.class);
            types.put(BLOCK+"state/BlockState",State.class);
            types.put(MC+"client/Minecraft",Client.class);
            types.put(MC+"client/multiplayer/ClientLevel",Level.class);
            impl=MethodFixture.extract(file,OWNER,CommissionOreProbe.class,types,
                    "e(Ljava/util/List;)Ljava/util/List;","c(L"+POS+";)V");
            candidates=impl.getDeclaredMethod("e",List.class);
            candidates.setAccessible(true);
            start=impl.getMethod("c",BlockPos.class);
            ores=new Ores(file);
        }

        @SuppressWarnings("unchecked")
        Output run(Scene sc) throws Exception {
            var instance=(CommissionOreProbe)impl.getConstructor().newInstance();
            active=ores;
            instance.lIIIlIlIlIllllIllIIIIIlIlIllIIIIlIlIllllIIllllIIIlIllllIllIlIlIlllIllIlIIlIIIlIIIIlIl=sc.radius;
            instance.IIIIlllIIlIIIIIlIIlIlIllIlIIIIlIllIllIlIlIIIlIIIIIIllIIIIllIllllllllIlllllIIllllIlIll=sc.route==2;
            centers=centers(sc.layout);
            log=new StringBuilder();
            lookups=checks=0;
            nullGuard=sc.alt?1:0;
            pattern=sc.type;
            fail=sc.fail;
            if (fail==Integer.MIN_VALUE) instance.client.level=null;
            String status="ok";
            List<BlockPos> result=null;
            try {
                if(sc.route==0) result=(List<BlockPos>)candidates.invoke(instance,centers);
                else start.invoke(instance,ORIGIN);
            } catch(InvocationTargetException ex) {
                Throwable problem=ex.getCause();
                if(problem==STOP) status="injected";
                else if(problem instanceof NullPointerException) status="null";
                else throw ex;
            }
            if(sc.route!=0) result=instance.llIIIllllIIIIIIIllIIIlIIlIIIIllIllIlIIllIIIIllllIlIlIllIlIlIllIlIlIIIlllllIIlIIIIIIIl;
            return new Output(status,result,instance.state(),lookups,checks,log.toString());
        }
    }

    static List<Scene> cases() {
        var result=new ArrayList<Scene>();
        for(int route=0;route<=2;route++) {
            for (int radius:new int[]{-1,0,1,2})
                for (int layout=0;layout<=5;layout++)
                    for (int type=0;type<=15;type++)
                        result.add(new Scene(route,radius,layout,type,0,false));
            for (int type:new int[]{7,8,9,12,13,14}) {
                result.add(new Scene(route,6,3,type,0,false));
                for(int n:new int[]{1,2,5,21,27,28,42,64,84,107,108,109,152,365}) {
                    result.add(new Scene(route,1,3,type,n,false));
                    result.add(new Scene(route,1,3,type,-n,false));
                }
                for(int n:new int[]{Integer.MAX_VALUE,Integer.MIN_VALUE})
                    result.add(new Scene(route,1,3,type,n,false));
            }
            result.add(new Scene(route,0,1,7,0,true));
            result.add(new Scene(route,Integer.MIN_VALUE,1,7,0,false));
            result.add(new Scene(route,Integer.MAX_VALUE,8,7,0,false));
            result.add(new Scene(route,1,6,7,0,false));
            result.add(new Scene(route,1,7,7,0,false));
        }
        return result;
    }

    // Also check the traversal independently of the archived code. Accepted
    // coordinates suppress repeated reads. Rejected ones may change on a later read.
    private static void verify(Scene sc,Output actual) {
        if(sc.fail!=0 || sc.alt || sc.layout>=6 || sc.radius<0) return;
        var selected=new LinkedHashSet<BlockPos>();
        int n=0;
        for(BlockPos center:centers(sc.layout)) {
            for(int y=-sc.radius;y<=sc.radius;y++) {
                for(int x=-sc.radius;x<=sc.radius;x++) {
                    for(int z=-sc.radius;z<=sc.radius;z++) {
                        BlockPos p=center.offset(x,y,z);
                        if(!selected.contains(p) && material(p,sc.type,++n).ordinal()<=8) selected.add(p);
                    }
                }
            }
        }
        ensure("ok".equals(actual.status) && n==actual.reads && selected.size()==actual.blocks.size()
                && selected.equals(new HashSet<>(actual.blocks)),sc);
        if(sc.route!=0) ensure(actual.trace.endsWith("timer;base;"),sc);
    }

    public record Trace(int cases,int scans,int resets,int accepted,int reads,int tests,int injected,
                        int invalid,int mismatches,String sha256) {}
    public static Trace compare(Path reference,Path candidate) throws Exception {
        var before=new Runner(reference);
        var after=candidate==null?null:new Runner(candidate);
        int count=0,scans=0,resets=0,accepted=0,queries=0,predicates=0,injected=0,invalid=0,different=0;
        var digest=MessageDigest.getInstance("SHA-256");
        for(Scene sc:cases()) {
            var expected=before.run(sc);
            verify(sc,expected);
            var actual=after==null?expected:after.run(sc);
            if (!expected.equals(actual)) {
                if(different<2) System.out.println("different "+sc+" ref="+expected.status+"/"+expected.reads
                        +" test="+actual.status+"/"+actual.reads);
                different++;
            }
            if(sc.type==13 && sc.layout==1 && sc.radius==1 && sc.fail==0) {
                ensure(expected.blocks.equals(List.of(ORIGIN.above())),sc);
                System.out.println("diorite route="+sc.route+" ref="+expected.blocks.size()+" test="
                        +actual.blocks.size()+" terrain="+expected.reads+"/"+actual.reads);
            }
            if ("ok".equals(expected.status)) {
                scans++;
                accepted+=expected.blocks.size();
            }
            if (expected.trace.endsWith("timer;base;")) resets++;
            if ("injected".equals(expected.status)) injected++;
            if ("null".equals(expected.status)) invalid++;
            queries+=expected.reads;
            predicates+=expected.predicates;
            digest.update((sc+"="+expected.status+"/"+expected.state+"/"+expected.reads+"/"+expected.predicates
                    +"/"+expected.trace+"\n").getBytes(StandardCharsets.UTF_8));
            if(expected.blocks!=null) for(BlockPos p:expected.blocks)
                digest.update((at(p)+";").getBytes(StandardCharsets.UTF_8));
            digest.update((byte)10);
            count++;
        }
        return new Trace(count,scans,resets,accepted,queries,predicates,injected,invalid,different,
                HexFormat.of().formatHex(digest.digest()));
    }
    public static void main(String[] args) throws Exception {
        var trace=compare(Path.of(args[0]),Path.of(args[1]));
        System.out.println(trace);
        ensure(trace.mismatches==0 && trace.accepted>0 && trace.invalid>0 && trace.injected>0,trace);
        System.out.println("PASS commission mining candidates and initialization");
    }
}
