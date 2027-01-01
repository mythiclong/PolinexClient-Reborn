import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.reflect.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.Path;
import java.security.MessageDigest;
import java.util.*;
import net.minecraft.core.BlockPos;
import net.minecraft.world.phys.Vec3;

/** Glacite vein selection, area comparator, route defaults and area fallback from each archive.
 * The world, cluster scans, miner, arrival and returned path lengths are controlled in memory.
 */
public final class GlaciteVeinProbe {
    private static final String C="me/octo/client/", U=C+"utils/", PL=U+"player/", PF=PL+"pathfinder/";
    private static final String MC="net/minecraft/", OWNER=C+"IIIlllIlIIlIlllIIIIIIIllIIlllIIlllIIIlIlIlIIlIllIIIlIlIIllIlIIllIIIllIIIIlIllIIIlIlll", CONTROL=C+"llIIllIlIIIIllIIlIIIlIllIllIllIIIllllIIlIIlIlIllIIllIIlIlIIIllllllllIIIIllIIlIIlIlIll$IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI";
    private static final String COMP=OWNER+"$IIIIIIIIlIIIIIlIlllIllllIllllIlIlllIIllIIlllIIIlIIIlllIlIlIlIIlllIIlllIIIIIlIIIlIIllI", WALK=PF+"IlIllIIllIIIlllIlIIlIlIIIIIIlIIlIIlllIIIlIllIllllIlIIlIIlllIIIllIllIllIIlIIIlllllIllI", MODE=PF+"IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI$llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll";
    private static final String POS=MC+"core/BlockPos", B="L"+POS+";", V="L"+MC+"world/phys/Vec3;";
    private static final String ENTITY=MC+"world/entity/Entity", PLAYER=MC+"client/player/LocalPlayer";
    private static final BlockPos HOME=new BlockPos(-5,144,3);
    private static final Vec3 FEET=new Vec3(-4.5,144.5,3.5);

    private record Scene(int count,int seed,int flags,int blacklist,int unloaded,int unusable,
                         int paths,int swap,int fail) {}
    private record Seen(String result,String events,String writes,String rejected,int attempts,int searches,int scores) {}
    private static final int ALT=1,RUNNING=2,NO_WORLD=4,NO_PLAYER=8,NO_FEET=16,NO_TASK=32,
            AREA=64,NO_AREAS=128,BAD_LIST=256,NO_START=512,EMPTY=1024;
    private static Scene scene;
    private static Host host;
    private static Runner runner;
    private static List<BlockPos> veins;
    private static Map<BlockPos,Integer> index,landing;
    private static List<String> changes;
    private static StringBuilder log;
    private static RuntimeException injected;
    private static int calls,miners,surveys,attempts,searches,scores;
    private static void require(boolean ok,Object why) { if(!ok)throw new AssertionError(why); }
    private static boolean has(int mask) {return (scene.flags&mask)!=0;}
    private static boolean bit(int mask,int position) {return (mask&(1<<position))!=0;}
    private static String xyz(BlockPos pos) {
        return pos==null?"-":pos.getX()+","+pos.getY()+","+pos.getZ();
    }
    private static String xyz(Vec3 pos) {
        return pos==null?"-":Double.toHexString(pos.x)+","+Double.toHexString(pos.y)+","+Double.toHexString(pos.z);
    }
    private static void emit(String message) {
        log.append(message).append(';');
        if(++calls==scene.fail) {
            injected=calls%2==0?new NoSuchElementException(message):new IllegalStateException(message);
            throw injected;
        }
    }
    private static Object call(Method m,Object receiver,Object... args) {
        try { return m.invoke(receiver,args); }
        catch (InvocationTargetException e) {
            if(e.getCause() instanceof RuntimeException problem)throw problem;
            throw new AssertionError(e.getCause());
        } catch(ReflectiveOperationException e) {throw new AssertionError(e);}
    }
    private static Method method(Class<?> type,String name,Class<?>... params)throws Exception {
        Method m=type.getDeclaredMethod(name,params);m.setAccessible(true);return m;
    }

    public static final class Player {
        public double getX(){emit("x");return FEET.x;}
        public double getY(){emit("y");return FEET.y;}
        public double getZ(){emit("z");return FEET.z;}
    }
    public static final class World {
        public boolean isLoaded(BlockPos raw) {
            int id=index.get(raw);
            emit("loaded"+id);
            return !bit(scene.unloaded,id);
        }
    }
    public static final class Client {
        public Player player=has(NO_PLAYER)?null:new Player();
        public World level=has(NO_WORLD)?null:new World();
    }
    public static final class Position {
        public static Vec3 a(Player player) {
            emit("feet");
            return has(NO_FEET)?null:(Vec3)call(runner.feet,null,player);
        }
    }
    public static final class Ground {
        public static final Ground IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI=new Ground();
        public Vec3 g(BlockPos point){
            emit("ground"+xyz(point));
            host.replace(4);
            return point.getCenter().add(0.0,-0.5,0.0);
        }
    }
    public static final class Distance {
        public static final Distance IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl=new Distance();
        private double eval(Method m,String kind,Object a,Object b) {
            emit(kind);
            scores++;
            return (Double)call(m,runner.metric,a,b);
        }
        public double b(Vec3 a,Vec3 b){return eval(runner.vv2,"vv2",a,b);}
        public double a(Vec3 a,Vec3 b){return eval(runner.vv,"vv",a,b);}
        public double b(BlockPos a,BlockPos b){return eval(runner.bb2,"bb2",a,b);}
        public double a(BlockPos a,BlockPos b){return eval(runner.bb,"bb",a,b);}
    }
    public static class Capture {
        public Task IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl;
        public Vec3 lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII;
        public HashMap<?,?> IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl;
    }
    public static final class Rank implements Comparator<Object> {
        private final Capture record;
        public Rank(Task task,Vec3 feet,HashMap<?,?> cache) {
            try { record=(Capture)runner.rank.newInstance(); }
            catch(ReflectiveOperationException e){throw new AssertionError(e);}
            record.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl=task;
            record.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII=feet;
            record.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl=cache;
        }
        public int compare(Object left,Object right){
            return (int)call(runner.compare,record,left,right);
        }
    }
    public static final class Sources {
        public static final Sources IllIlllIlIIlIlIllIlllIlIlIIIIIIIllllllIIIIIllIIIlIlIllllIlllIllIllllIllllIlllllIllIIl = new Sources();
        public Miner e() {emit("miner"+miners);return new Miner(miners++);}
    }
    public static final class Miner {
        final int index;
        Miner(int index){this.index=index;}
        public boolean d() {emit("active"+index);return has(RUNNING);}
        public void k() {emit("start"+index);changes.add("start"+index);}
    }
    public static final class Registry {
        public static final Registry lIllllIlllIIllIllllllIIIIIIIIIIllIIlllIIIlllIIlIIIIllIIllIIllIIllIIIIlllIIIlIlllIlIlI = new Registry();
        public Survey e(){emit("survey"+surveys);return new Survey(surveys++);}
    }
    public static final class Survey {
        final int receiver;
        Survey(int receiver){this.receiver=receiver;}
        public ArrayList<BlockPos> g(BlockPos vein) {
            int id=index.get(vein);
            emit("cluster"+receiver+"/"+id);
            var points=new ArrayList<BlockPos>();
            if(!has(EMPTY)){
                points.add(vein);
                if((id&1)==0){
                    points.add(vein.above(2));
                    points.add(vein.east());
                }
            }
            return points;
        }
        public ArrayList<BlockPos> h(List<?> cluster){
            emit("filter"+receiver);
            var filtered=new ArrayList<BlockPos>();
            for(Object pos:cluster)filtered.add((BlockPos)pos);
            return filtered;
        }
        public BlockPos g(List<?> filtered) {
            emit("stand"+receiver);
            if(filtered.isEmpty())return null;
            var point=(BlockPos)filtered.get(0);
            int id=index.get(point);
            if(bit(scene.unusable,id))return null;
            var target=point.below();
            landing.put(target,id);
            return target;
        }
    }
    public static final class Start {
        public static final Start IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI=new Start();
        public BlockPos a(Player player) {
            require(player==host.client.player,player);
            emit("support");
            return has(NO_START)?null:HOME;
        }
    }
    public static class Solver {
        public Client a(){emit("pathClient");return host.client;}
        public List<BlockPos> b(BlockPos start,BlockPos goal,boolean report) {
            require(start==HOME && !report,goal);
            int id=landing.get(goal);
            emit("solve"+id);
            searches++;
            int size=switch(scene.paths) {
                case 0 -> 5;
                case 1 -> 17-id;
                case 2 -> id;
                case 3 -> -1;
                default -> ((scene.seed+id*7)&7)-2;
            };
            return size<0?null:Collections.nCopies(size,goal);
        }
    }
    public static final class Route {
        public static final Route IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI=new Route();
        public static List<?> b(Route receiver,BlockPos goal,boolean report,int mask,Object marker){
            require(receiver==IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI && goal!=null && !report && mask==2 && marker==null,"route defaults");
            emit("route"+landing.get(goal));
            attempts++;
            return (List<?>)call(runner.bridge,null,runner.walker,goal,report,mask,marker);
        }
    }
    public enum Stage { llllllIIIlIlIIIllllIIIIllIIlIlIlIIIlIIlIlIIIlllIlIllIlllIIllIlIIIIIllIlIlIlIlllllllIl,lllllIllllIlIIIIIIlllIIllllllIlIlIIlIIllIIlllllIIlIIIIIIlllllIIllllllllIIIlllIlllllll,OTHER }
    public enum Zone { lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI }
    public static final class Timer { public void f(){emit("timer");} }
    public static final class Chat { public static void c(String msg){emit("chat="+msg);} }
    public static final class Task {
        final String name;
        Task(String name){this.name=name;}
        public List<BlockPos> b(){
            emit("areas"+name);
            if(has(NO_AREAS))return List.of();
            return switch(scene.seed%3) {
                case 0 -> List.of(HOME);
                case 1 -> List.of(HOME.above(7),HOME.east(21));
                default -> List.of(HOME.east(21),HOME.west(13),HOME.south(20));
            };
        }
        @SuppressWarnings({"rawtypes","unchecked"})
        public List<BlockPos> c() {
            emit("candidates");
            return has(BAD_LIST)?(List)List.of("invalid"):veins;
        }
        public void b(BlockPos pos){write("vein",xyz(pos));host.replace(2);}
        public void a(BlockPos target){write("target",xyz(target));host.replace(3);}
        public void a(Vec3 aim){write("aim",xyz(aim));}
        private void write(String kind,String value){
            emit(kind+name);
            changes.add(name+"/"+kind+"="+value);
        }
    }
    public static class Host {
        final Client client=new Client();
        public Task lIIlIIIIIIIIIIlIlllIlIlIIlllIlIllIIIIIlllIlIlIlllIIIlIlllllllllllllllllllIIIllIIIlIIl=has(NO_TASK)?null:new Task("active");
        public HashSet<BlockPos> lIIIIlIIIIlIIllIlIlIIlIlIlIIlIIlIllIIllllIlIllIllIIllIIIIllllllIlIlIlIIllIIlIIIlIlllI=new LinkedHashSet<>();
        public Timer llIlllIlIlllllllIlllIIlllIlIIIllllIIlIlIIIIIIIIlIIIIIIIIlIIllIIIIIIIIlIllllIlllIlllIl=new Timer();
        public Client ap(){emit("client");return client;}
        public Stage W(){emit("state");return has(AREA)?Stage.llllllIIIlIlIIIllllIIIIllIIlIlIlIIIlIIlIlIIIlllIlIllIlllIIllIlIIIIIllIlIlIlIlllllllIl:Stage.OTHER;}
        public void a(Zone area,int wait){
            require(area==Zone.lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI && wait==5000,wait);
            emit("travel");
            changes.add("hub");
        }
        public void a(Stage stage){
            emit(stage==Stage.llllllIIIlIlIIIllllIIIIllIIlIlIlIIIlIIlIlIIIlllIlIllIlllIIllIlIIIIIllIlIlIlIlllllllIl?"moveArea":"moveSpot");
            changes.add(stage==Stage.llllllIIIlIlIIIllllIIIIllIIlIlIlIIIlIIlIlIIIlllIlIllIlllIIllIlIIIIIllIlIlIlIlllllllIl?"area":"spot");
            replace(1);
        }
        void replace(int when) {
            if(Math.abs(scene.swap)==when)lIIlIIIIIIIIIIlIlllIlIlIIlllIlIllIIIIIlllIlIlIlllIIIlIlllllllllllllllllllIIIllIIIlIIl=scene.swap<0?null:new Task("swap"+when);
        }
    }

    public static class Empty {}
    private static final class Runner {
        final Constructor<?> macro,rank;
        final Method choose,compare,vv2,vv,bb2,bb,feet,bridge;
        final Object metric,walker;
        final java.lang.invoke.MethodHandle control;

        Runner(Path source)throws Exception {
            var metricType=MethodFixture.extract(source,U+"IlIIIllIllIIIIIIIIllIIIIIlIlIIIlIllIlllIlIlIlIIIllIlIIIlIIlIlIllIllIIlllIlllIllllIlIl",Empty.class,Map.of(),
                    "b("+V+V+")D","a("+V+V+")D","b("+B+B+")D","a("+B+B+")D");
            metric=metricType.getConstructor().newInstance();
            vv2=method(metricType,"b",Vec3.class,Vec3.class);
            vv=method(metricType,"a",Vec3.class,Vec3.class);
            bb2=method(metricType,"b",BlockPos.class,BlockPos.class);
            bb=method(metricType,"a",BlockPos.class,BlockPos.class);
            var xyz=MethodFixture.extract(source,PL+"IIlllIlIIIlllllllIIlllllIIIlIIllIIlllIlllllIIlIllllIIlllIIllllIIlIlIllllIllIlllllIlll",Empty.class,Map.of(ENTITY,Player.class),
                    "a(L"+ENTITY+";)"+V);
            feet=method(xyz,"a",Player.class);

            var route=MethodFixture.extractWith(source,WALK,Solver.class,Map.of(
                    PF+"IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI",Start.class,ENTITY,Player.class,PLAYER,Player.class,MC+"client/Minecraft",Client.class),
                    List.of(MODE+"$IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll",MODE),"b(L"+WALK+";"+B+"ZILjava/lang/Object;)Ljava/util/List;",
                    "b("+B+"Z)Ljava/util/List;");
            walker=route.getConstructor().newInstance();
            bridge=method(route,"b",route,BlockPos.class,boolean.class,int.class,Object.class);

            Map<String,Class<?>> types=new LinkedHashMap<>();
            types.put(C+"IllllllIllIIIllIllIIlIIIllIllIlIlIlIllllllllIIlllIllllIllIlIIIIlIIlIIIlIIlIlIIlIIIIlI",Sources.class);
            types.put(C+"IllllllIllIIIllIllIIlIIIllIllIlIlIlIllllllllIIlllIllllIllIlIIIIlIIlIIIlIIlIlIIlIIIIlI$llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll",Sources.class);
            types.put(C+"IllIllllIlIllIIIlIlIlIllllllllIlIlIIllIIIIIllllIIlllIllIlIlIIIIIlIlllIlllIllIIlllllll",Miner.class);
            types.put(C+"lIllIIIIIlIIllIlllIIlIIIIIlIlIlIlIIIllIIlIlIlIIIIIIlllIIIlIllIlIIlIIllIIllIlIIIIIlIll",Registry.class);
            types.put(C+"lIllIIIIIlIIllIlllIIlIIIIIlIlIlIlIIIllIIlIlIlIIIIIIlllIIIlIllIlIIlIIllIIllIlIIIIIlIll$llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll",Registry.class);
            types.put(C+"IlIIllIlIllIlIlllIIIIIllIIlIlllIlIIlllllIlIlIIlIIllIIIIIIlIlllIlIlIllIIlIlIlIlIlIIlII",Survey.class);
            types.put(C+"IllllllIllIIIllIllIIlIIIllIllIlIlIlIllllllllIIlllIllllIllIlIIIIlIIlIIIlIIlIlIIlIIIIlI$IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll",Stage.class);
            types.put(C+"IIIIIIIIlIIIIIlIlllIllllIllllIlIlllIIllIIlllIIIlIIIlllIlIlIlIIlllIIlllIIIIIlIIIlIIllI",Zone.class);
            types.put(U+"IlIIIllIllIIIIIIIIllIIIIIlIlIIIlIllIlllIlIlIlIIIllIlIIIlIIlIlIllIllIIlllIlllIllllIlIl",Distance.class);
            types.put(U+"IllIlIlIlIlIIlIIIlllllIIllIIIlIlIIIIllllIlIllIIIlIlllIlllIlIlIIlIllllIIlllIlllIIIIIII",Task.class);
            types.put(U+"lIIllIIIlllIIIlIIIIllllllIIlllIIllllIIIllllllllIIlIIIlllIllllIlllIllIIIIIIllIIIlllIlI",Timer.class);
            types.put(U+"lIllIIlIlIlIlllllIlIIIIlIIlllllllIlllIllIIIlllIIlIIlIllllllllIlIlIlllIlIIIIllIlIIIllI",Ground.class);
            types.put(PL+"IIlllIlIIIlllllllIIlllllIIIlIIllIIlllIlllllIIlIllllIIlllIIllllIIlIlIllllIllIlllllIlll",Position.class);
            types.put(PL+"IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI",Chat.class);
            types.put(PLAYER,Player.class);
            types.put(ENTITY,Player.class);
            types.put(MC+"client/Minecraft",Client.class);
            types.put(MC+"client/multiplayer/ClientLevel",World.class);
            types.put(WALK,Route.class);
            var sort=MethodFixture.extractWith(source,COMP,Capture.class,types,List.of(CONTROL),
                    "compare(Ljava/lang/Object;Ljava/lang/Object;)I");
            rank=sort.getConstructor();
            compare=method(sort,"compare",Object.class,Object.class);
            types.put(COMP,Rank.class);
            var cls=MethodFixture.extractWith(source,OWNER,Host.class,types,List.of(CONTROL),
                    "bs()V","bt()V","a(Ljava/util/NoSuchElementException;)Ljava/util/NoSuchElementException;");
            macro=cls.getConstructor();
            choose=method(cls,"bs");
            var flags=cls.getClassLoader().loadClass(CONTROL.replace('/','.'));
            var lookup=MethodHandles.publicLookup();
            control=lookup.findStatic(flags,"b",MethodType.methodType(void.class,int.class));
            var read=lookup.findStatic(flags,"c",MethodType.methodType(int.class));
            try { require((int)read.invokeExact()==59,"default control"); }
            catch(Throwable e) { throw new AssertionError(e); }
        }
        Seen run(Scene input)throws Exception {
            runner=this;
            scene=input;
            log=new StringBuilder();
            changes=new ArrayList<>();
            calls=miners=surveys=attempts=searches=scores=0;
            injected=null;
            host=(Host)macro.newInstance();
            veins=new ArrayList<>();
            index=new HashMap<>();
            landing=new HashMap<>();
            var rand=new Random(input.seed);
            for(int id=0;id<input.count;id++){
                BlockPos pos=input.seed==0 ? HOME.east(1+id)
                        : HOME.offset(5*id-14,rand.nextInt(23)-11,rand.nextInt(66)-33);
                index.put(pos,id);
                veins.add(pos);
                if(bit(scene.blacklist,id))host.lIIIIlIIIIlIIllIlIlIIlIlIlIIlIIlIllIIllllIlIllIllIIllIIIIllllllIlIlIlIIllIIlIIIlIlllI.add(pos);
            }
            try { control.invokeExact(has(ALT)?0:59); }
            catch(Throwable e) {throw new AssertionError(e);}
            String result="ok";
            try { call(choose,host); }
            catch(RuntimeException ex) {
                if(ex==injected) result="injected";
                else if(ex instanceof IndexOutOfBoundsException) {
                    // Only this upstream failure is expected. Do not allow unrelated index failures.
                    boolean removal=Arrays.stream(ex.getStackTrace()).anyMatch(frame ->
                            frame.getClassName().equals("java.util.ArrayList") && frame.getMethodName().equals("remove"));
                    if(!removal || host.lIIIIlIIIIlIIllIlIlIIlIlIlIIlIIlIllIIllllIlIllIllIIllIIIIllllllIlIlIlIIllIIlIIIlIlllI.isEmpty() || scene.unusable==0 && !has(EMPTY))throw ex;
                    result="index";
                }
                else if(ex instanceof ClassCastException && has(BAD_LIST))result="type";
                else if(ex instanceof NoSuchElementException && has(NO_AREAS))result="empty";
                else throw ex;
            }
            require(injected==null||result.equals("injected"),result);
            return new Seen(result,log.toString(),changes.toString(),
                    host.lIIIIlIIIIlIIllIlIlIIlIlIlIIlIIlIllIIllllIlIllIllIIllIIIIllllllIlIlIlIIllIIlIIIlIlllI.stream().map(index::get).toList().toString(),attempts,searches,scores);
        }
    }

    private static final Scene ALTERNATE=new Scene(5,0,ALT,0,0,0,0,0,0);
    private static final Scene SINGLE=new Scene(1,0,RUNNING,0,0,0,1,0,0);
    private static final Scene TIED=new Scene(3,0,0,0,0,0,0,0,0);
    private static final Scene SHORT=new Scene(3,0,0,0,0,0,1,0,0);
    private static final Scene UNREACHABLE=new Scene(3,0,0,0,0,0,3,0,0);
    private static final Scene REJECT=new Scene(2,0,0,0,0,3,1,0,0);
    private static final Scene NO_LOADED=new Scene(3,0,AREA,1,6,0,0,0,0);
    private static final Scene CHANGED=new Scene(3,0,0,0,0,0,1,2,0);
    private static final Scene WRONG_TYPE=new Scene(1,0,BAD_LIST,0,0,0,1,0,0);
    private static List<Scene> scenes() {
        var result=new ArrayList<>(List.of(ALTERNATE,SINGLE,TIED,SHORT,UNREACHABLE,REJECT,NO_LOADED,CHANGED,WRONG_TYPE));
        for(int f:new int[]{0,ALT,RUNNING,NO_WORLD,NO_PLAYER,NO_FEET,NO_TASK,AREA,NO_AREAS,NO_START,EMPTY,
                ALT|RUNNING,AREA|NO_AREAS,EMPTY|NO_AREAS,RUNNING|NO_START})
            for(int n:new int[]{0,1,2,5,7,10})
                for(int swap=-4;swap<=4;swap++)
                    result.add(new Scene(n,0,f,0,0,0,1,swap,0));
        for(int count=1;count<=9;count++)
            for(int unavailable=0;unavailable<32;unavailable++)
                for(int mode=0;mode<5;mode++)
                    result.add(new Scene(count,0,0,0,0,unavailable,mode,0,0));
        var random=new Random(927143L);
        for(int i=0;i<1700;i++)
            result.add(new Scene(1+random.nextInt(15),i+1,i%17==0?NO_START:0,
                    random.nextInt(127),random.nextInt(128),random.nextInt(129),i%5,i%9-4,0));
        for(int i=1;i<=160;i++)
            for(int flags:new int[]{0,RUNNING,ALT,AREA})
                result.add(new Scene(8,197,flags,1,2,4,4,1,i));
        return result;
    }
    private static void anchor(Scene input,Seen row) {
        if(input==ALTERNATE)require(row.writes.equals("[start0]") && row.events.equals("miner0;start0;client;"),row);
        if(input==NO_LOADED)require(row.writes.endsWith(", hub]"),row);
        if(input==REJECT)require(row.result.equals("index") && row.rejected.equals("[0]") && row.attempts==0,row);
        if(input==SINGLE)require(row.attempts==0 && row.writes.contains("active/vein=-4,144,3"),row);
        if(input==TIED || input==UNREACHABLE)require(row.attempts==3 && row.writes.contains("active/vein=-4,144,3"),row);
        if(input==SHORT || input==CHANGED)require(row.searches==3 && row.writes.contains("active/vein=-2,144,3"),row);
        if(input==CHANGED)require(row.writes.contains("swap2/target=-2,143,3") && row.writes.contains("swap2/aim="),row);
        if(input==WRONG_TYPE)require(row.result.equals("type") && !row.events.contains("loaded"),row);
    }

    public record Trace(int cases,int chosen,int attempted,int searches,int metrics,int hub,int errors,int injected,
                        int different,int decisions,String sha256) {}
    public static Trace compare(Path reference,Path candidate)throws Exception {
        var oracle=new Runner(reference);
        var subject=candidate==null?null:new Runner(candidate);
        var digest=MessageDigest.getInstance("SHA-256");
        int chosen=0,attempted=0,searches=0,metrics=0,hub=0,errors=0,injected=0,different=0,decisions=0;
        var rows=scenes();
        for(var input:rows) {
            var expected=oracle.run(input);
            anchor(input,expected);
            digest.update((input+"="+expected+"\n").getBytes(StandardCharsets.UTF_8));
            if(expected.writes.contains("/vein="))chosen++;
            if(expected.writes.contains("hub"))hub++;
            attempted+=expected.attempts;
            searches+=expected.searches;
            metrics+=expected.scores;
            if(expected.result.equals("index"))errors++;
            if(expected.result.equals("injected"))injected++;
            if(subject==null)continue;
            var actual=subject.run(input);
            if(input==ALTERNATE || input==SINGLE || input==SHORT || input==REJECT || input==CHANGED || input==NO_LOADED)
                System.out.println("control "+input+" expected="+expected.result+expected.writes+
                        " observed="+actual.result+actual.writes+" routes="+expected.attempts+"/"+actual.attempts);
            if(expected.equals(actual))continue;
            if(!expected.writes.equals(actual.writes))decisions++;
            if(++different<=2)System.out.println("diverged "+input+"\nexpected "+expected+"\nactual "+actual);
        }
        return new Trace(rows.size(),chosen,attempted,searches,metrics,hub,errors,injected,different,decisions,
                HexFormat.of().formatHex(digest.digest()));
    }
    public static void main(String[] args)throws Exception {
        Trace result=compare(Path.of(args[0]),Path.of(args[1]));
        System.out.println(result);
        require(result.different==0 && result.chosen>0 && result.attempted>0 && result.searches>0
                && result.hub>0 && result.errors>0 && result.injected>0,result);
        System.out.println("PASS Glacite vein ranking, path selection and area fallback");
    }
}
