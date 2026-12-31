import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.charset.StandardCharsets;
import java.nio.file.Path;
import java.security.MessageDigest;
import java.util.*;
import kotlin.NoWhenBranchMatchedException;
import net.minecraft.core.BlockPos;

/**
 * Run the commission picker and its two callers, including assignment of the
 * chosen task. The fixture supplies parsed commissions, distances, slot data
 * and travel boundaries. No world or server is running in this test.
 */
public class CommissionPickProbe {
    private static final String P="me/octo/client/", U=P+"utils/", MC="net/minecraft/";
    private static final String OWNER=P+"IllIlIlIIlIIllIlIIIIIIlllIIIIlIlllllllIllllIIIlIIlIIllllIlIlIlIlllllllIIlllIIIlIlIlII", ENTRY=OWNER+"$IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll", EVENT=P+"events/impl/llIlIllIllIllIlIllllIIlIlllIIIlllIlIllIllIIlIIIlIIlIIllllllIIlIlIIllIIIlIlIllIIllIllI";
    private static final String ERR="Lkotlin/NoWhenBranchMatchedException;";
    private static final RuntimeException STOP=new IllegalArgumentException("controlled read");
    private static final NoWhenBranchMatchedException BRANCH=new NoWhenBranchMatchedException();
    private static StringBuilder log;
    private static int fail, reads, distances, guard;
    private static double[] scores;

    static void mark(String value) {
        log.append(value).append(';');
        int n=++reads;
        if (fail==n) throw STOP;
        if (fail==-n) throw BRANCH;
    }

    private static final class Observed<T> extends AbstractList<T> {
        final String name;
        final List<T> source;
        Observed(String name,List<T> source) { this.name=name;this.source=source; }
        public int size() { mark(name+"#");return source.size(); }
        public T get(int i) { mark(name+"@"+i);return source.get(i); }
        public Iterator<T> iterator() {
            mark(name+"[");
            var it=source.iterator();
            return new Iterator<T>() {
                public boolean hasNext() { mark(name+"?");return it.hasNext(); }
                public T next() { mark(name+"+");return it.next(); }
            };
        }
    }
    public static final class Flags {
        public static int d() { mark("pickGuard");return guard; }
        public static int c() { mark("active");return 17; }
    }
    public static final class Distance {
        public static final Distance IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl=new Distance();
        public double c(BlockPos point,boolean centered) {
            int k=point.getX();
            if (!centered || point.getY()!=149 || point.getZ()!=-k) throw new AssertionError(point);
            distances++;
            mark("d"+k);
            return scores[k];
        }
    }
    public record Point(int id) {
        public BlockPos a() { mark("p"+id);return new BlockPos(id,149,-id); }
    }
    public record Area(int id, List<Point> points) {
        public List<Point> c() { mark("list"+id);return points; }
    }
    public record Entry(int id,Area area) {
        public Area a() { mark("area"+id);return area; }
        public String b() { mark("name"+id);return "task"+id; }
    }
    public enum Stage { lIIlllIlIIlIIIllIllllllIIIIIIllIIllIIIIIllIllIllllllIIlIIlIIIlllIIIIIlIIllIlIIIIIIIlI,lIlllllIIIIlllllIlIIIIIIIllllIlIllIllIIlIIIIIIIIIlIlIIIlIIlIlIIIlIlllIllIIllIllIllllI,lllllIllllIlIIIIIIlllIIllllllIlIlIIlIIllIIlllllIIlIIIIIIlllllIIllllllllIIIlllIlllllll }
    public static final class Dispatch { public static final int[] IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl={2,3,4}; }
    public enum Region { IIllIlIIIIlIllllllllllIlIIllIIIIllIlIllIlllIIlIIlIIIIIlIlIIlIlIIlIllIllIIIIIllllIlIIl,llIIlIIIlIlIlIIIllIlIlllllllllIllIlIlIIIlIlIllIllIIIllIIlllllIIllIlIIlIllllIlIllIlllI }
    public enum Pending { IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl }
    public static final class Regions {
        public static final Regions IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI=new Regions();
        public Region current;
        public Region g() { mark("region");return current; }
    }
    public static final class Clock {
        public boolean ready=true;
        public void f() { mark("reset"); }
        public boolean a(Number n) { mark("due"+n);return ready; }
    }
    public static final class Options {
        public static final Options IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl=new Options();
        public boolean enabled;
        public Options d() { mark("config");return this; }
        public boolean al() { mark("travel?");return enabled; }
    }
    public record Stack(boolean empty) {
        public boolean isEmpty() { mark("item");return empty; }
    }
    public record Slot(Stack stack) {
        public Stack getItem() { mark("slot");return stack; }
    }
    public record Screen(String title,List<Slot> slots) {
        public String k() { mark("title");return title; }
        public List<Slot> m() { mark("slots");return slots; }
    }
    public static final class Player { public void closeContainer(){mark("close");} }
    public static final class Client { public Player player=new Player(); }
    public static final class Delay {
        public static final Delay IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl=new Delay();
        public int e() { mark("delay");return 83; }
    }
    public enum Input { PICKUP }
    public static final class Click {
        public static final Click IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI=new Click();
        public void a(int slot,int button,Input kind) { mark("click"+slot+"/"+button+"/"+kind); }
    }
    public static final class Contact {}

    public Clock lIIIlIlIlIIlIIlIllIlIIlllIIIlIIlIlIIIlIlIIlIllIlllllIllIIIIlIlIlIIllIllIlIllIlIIIIIll=new Clock(),IllIIlIlIlIlIIllIIllIIIIIIIIIlllIIlllIlIllIIlIlllIIIIIlIllllIIlIlIllllIllllllIIIIIllI=new Clock();
    public int IIIIIlIIIIllllIlIIIllIIIlIIllIIllIllIIlIIlIllIllIIIIlllIIIlIllIlIllIlllIllIlIllIlllll=31,IlIllIIlllIIlIlIIIlllIlIlllIIlIlIIlIlllIIIllllIlIllIIlIlIlIIIIIIIllIlIIlIllIIlllIIllI=9;
    public String IIllIIllIllIIlIlIlIllIlIIlIIlIIlIIIIIlIIIIIllIllIIIIIllllIIIlIIllllIIIIllIIllIllIllll="old";
    public Area lIIlIIIIIIIIIIlIlllIlIlIIlllIlIllIIIIIlllIlIlIlllIIIlIlllllllllllllllllllIIIllIIIlIIl,IIIlIIllIIlIlIlIlllIIIIlIlIIIIlIllllllIIlllIllIlllIlIllIIllllIIIllllIIlIlIllIIIIllIll=new Area(-1,List.of());
    public ArrayList<BlockPos> lllIIllIIIlIllIllIlllIIlllIIIIlIIIllIIIlIlIIlIIlIllIlllIIllIlIllllIIlIIIllllIllIlIllI=new ArrayList<>(List.of(BlockPos.ZERO));
    public Contact lIIIIlIIIIlIIllIlIlIIlIlIlIIlIIlIllIIllllIlIllIllIIllIIIIllllllIlIlIlIIllIIlIIIlIlllI=new Contact();
    public BlockPos llIlllIlIlllllllIlllIIlllIlIIIllllIIlIlIIIIIIIIlIIIIIIIIlIIllIIIIIIIIlIllllIlllIlllIl=BlockPos.ZERO;
    public Entry IlIIlIIllIIlllIllllllIlIllIIlllIIlIlIIlllIlIllIIIllIlIIllllIlIIIlIlIlllIllIllIlllllII;
    public Pending IlIIlIlIIllIllllllIlIIlIIIIIllIIIIIIlIIIIllIIIIlIIlIIIIIlIlllIlIlIlIllIIIIlIIIllIIIIl;
    private final Client client=new Client();
    private List<?> candidates;
    private Integer click;
    private Stage stage=Stage.lIIlllIlIIlIIIllIllllllIIIIIIllIIllIIIIIllIllIllllllIIlIIlIIIlllIIIIIlIIllIlIIIIIIIlI;
    public void br() { mark("resetRoute"); }
    public void bA() { mark("resetTask"); }
    public void aO() { mark("cancel"); }
    public void bF() { mark("empty"); }
    public List<?> bH() { mark("parsed");return candidates; }
    public void a(Region r,int ms) { mark("warp"+r.ordinal()+"/"+ms); }
    public void a(Stage value) { mark("stage"+value.ordinal());stage=value; }
    public Stage W() { mark("state");return stage; }
    public Integer b(Screen event) { mark("claim");return click; }
    public List<?> c(Screen event) { mark("tasks");return candidates; }
    public boolean a(Area area) { mark("in"+area.id());return area.id()<0; }
    public Client ap() { mark("client");return client; }

    private static Class<?> lift(Path file) throws Exception {
        var types=new HashMap<String,Class<?>>();
        types.put(ENTRY,Entry.class);
        types.put(P+"llIIllIlIIIIllIIlIIIlIllIllIllIIIllllIIlIIlIlIllIIllIIlIlIIIllllllllIIIIllIIlIIlIlIll$IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI",Flags.class);
        types.put(P+"llIlIIIllIlIlllIlllIIIIllIIlIlIllIllIIIIlIllIIIIIIlIllllllIlIIIIIlllIIlIIlllllIIlIIIl",Area.class);
        types.put(P+"lIIlIlIlIllIIIlllIlIlllIIlIlIlIIlIlIllIIlIlIIlIlIlIIIIIlllIlllllIllIlIIllIlIlllIlllll",Point.class);
        types.put(U+"IlIIIllIllIIIIIIIIllIIIIIlIlIIIlIllIlllIlIlIlIIIllIlIIIlIIlIlIllIllIIlllIlllIllllIlIl",Distance.class);
        types.put(U+"IIlllIllIIllIIllIlIIlIlIlIlllllllIllIllIIIIllllIlIIIIIIlIllIIlllIlIlIIIIllllIlllllIIl",Regions.class);
        types.put(P+"IIIIIIIIlIIIIIlIlllIllllIllllIlIlllIIllIIlllIIIlIIIlllIlIlIlIIlllIIlllIIIIIlIIIlIIllI",Region.class);
        types.put(P+"IllllllIllIIIllIllIIlIIIllIllIlIlIlIllllllllIIlllIllllIllIlIIIIlIIlIIIlIIlIlIIlIIIIlI$IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll",Stage.class);
        types.put(U+"lIIllIIIlllIIIlIIIIllllllIIlllIIllllIIIllllllllIIlIIIlllIllllIlllIllIIIIIIllIIIlllIlI",Clock.class);
        types.put(P+"lIlIIlIlIIlllIllIIlIIIlIllIlIlIlIlIlllIllllllIIIllIIIIlIIllIlIIIIIIIIllllIIIIIlIIIlIl$llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll",Contact.class);
        types.put(EVENT,Screen.class);
        types.put(OWNER+"$IlIllIIllIIIlllIlIIlIlIIIIIIlIIlIIlllIIIlIllIllllIlIIlIIlllIIIllIllIllIIlIIIlllllIllI",Dispatch.class);
        types.put(OWNER+"$IllIIlIllIIIllIlIIlIIIlllllllllIIIIIIIIIlIlllIIIlIlIIIlIlIIlllIIIlIllllIIlIlIIlIlllIl",Pending.class);
        types.put(P+"IlIllIlIlllIlIIIIIIIlIIlIllIllIIlllIIIIIIIlIllllIlIlIlIIlIIllIIlIIIIllIIllllIIIllIIIl",Options.class);
        types.put(P+"IllIIlllIlIIllIIIlIIIIIIlIIIIIIlIlIlIIlIIlIllIllllIIlIllllllIIlIllIlIlIIIIIllIllIIlIl",Options.class);
        types.put(P+"IIlllllIlIlllIllllIlllIllIllIIllIIIIlllIIlIlllIlIlIlIlIIllllIllIIIlIlIIIIlIIIlllIIllI",Delay.class);
        types.put(U+"player/IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll",Click.class);
        types.put(MC+"client/Minecraft",Client.class);
        types.put(MC+"client/player/LocalPlayer",Player.class);
        types.put(MC+"world/inventory/Slot",Slot.class);
        types.put(MC+"world/inventory/ContainerInput",Input.class);
        types.put(MC+"world/item/ItemStack",Stack.class);
        return MethodFixture.extract(file,OWNER,CommissionPickProbe.class,types,
                "c(Ljava/util/List;)L"+ENTRY+";","a(L"+ENTRY+";)V","ba()V",
                "a(L"+EVENT+";)V","a("+ERR+")"+ERR);
    }
    private static final double[][] PATTERNS={
            {},{4},{9,4,6},{1,7},{Double.NaN,1},{0.0},{-0.0},{Double.POSITIVE_INFINITY},
            {Double.MAX_VALUE},{Double.NaN},{2,5,Double.NaN,1},{Double.MIN_VALUE,Double.NEGATIVE_INFINITY}
    };
    // DIRECT, the region-ready callback, and the two active commission screen states.
    private enum PathKind { DIRECT, REGION, MENU, RETURN }
    private enum Special { NONE, REGION_CHANGE, OTHER, TIMER, CLAIM, BLANK, NO_PLAYER, NO_TASKS,
        NO_TITLE, NO_SLOTS, IGNORE, DISABLED, GUARD, RAW, NULL_ENTRY, NULL_POINT, NULL_LIST }
    private record Case(PathKind path,int[] order,Special variant,int failure) {
        String label(){return path+"/"+Arrays.toString(order)+"/"+variant+"/"+failure;}
    }
    private record Output(String value,int assigned,int pending,int stage,String name,int counter,
                          int history,boolean contact,boolean position,int timer,int requests,String events) {}
    private static final class Runner {
        final Class<?> impl;
        final Method pick,arrival,menu;
        Runner(Path file) throws Exception {
            impl=lift(file);
            pick=impl.getDeclaredMethod("c",List.class);
            pick.setAccessible(true);
            arrival=impl.getMethod("ba");
            menu=impl.getMethod("a",Screen.class);
        }
        Output run(Case sc) throws Exception {
            var subject=(CommissionPickProbe)impl.getConstructor().newInstance();
            var variant=sc.variant;
            log=new StringBuilder();
            guard=variant==Special.GUARD?109:0;
            fail=sc.failure;
            reads=distances=0;
            scores=new double[128];
            int idx=0;
            var values=new ArrayList<Object>();
            for (int i=0;i<sc.order.length;i++) {
                var points=new ArrayList<Point>();
                for (double v:PATTERNS[sc.order[i]]) {
                    scores[idx]=v;
                    points.add(variant==Special.NULL_POINT && idx==0 ? null : new Point(idx));
                    idx++;
                }
                Area area=new Area(i,new Observed<>("v"+i,points));
                values.add(i==0 && variant==Special.RAW?"wrong-type":
                        i==0 && variant==Special.NULL_ENTRY?null:new Entry(i,area));
            }
            subject.candidates=variant==Special.NO_TASKS || variant==Special.NULL_LIST
                    ?null:new Observed<>("entries",values);
            subject.stage=variant==Special.IGNORE?Stage.lllllIllllIlIIIIIIlllIIllllllIlIlIIlIIllIIlllllIIlIIIIIIlllllIIllllllllIIIlllIlllllll:
                    sc.path==PathKind.RETURN?Stage.lIlllllIIIIlllllIlIIIIIIIllllIlIllIllIIlIIIIIIIIIlIlIIIlIIlIlIIIlIlllIllIIllIllIllllI:Stage.lIIlllIlIIlIIIllIllllllIIIIIIllIIllIIIIIllIllIllllllIIlIIlIIIlllIIIIIlIIllIlIIIIIIIlI;
            subject.IllIIlIlIlIlIIllIIllIIIIIIIIIlllIIlllIlIllIIlIlllIIIIIlIllllIIlIlIllllIllllllIIIIIllI.ready=variant!=Special.TIMER;
            if (variant==Special.CLAIM) subject.click=14;
            if (variant==Special.NO_PLAYER) subject.client.player=null;
            Regions.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.current=variant==Special.REGION_CHANGE?Region.llIIlIIIlIlIlIIIllIlIlllllllllIllIlIlIIIlIlIllIllIIIllIIlllllIIllIlIIlIllllIlIllIlllI:Region.IIllIlIIIIlIllllllllllIlIIllIIIIllIlIllIlllIIlIIlIIIIIlIlIIlIlIIlIllIllIIIIIllllIlIIl;
            Options.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.enabled=variant!=Special.DISABLED;
            var slots=new ArrayList<Slot>();
            // The 28th slot is intentionally empty and must not block selection.
            for(int i=0;i<28;i++) slots.add(new Slot(new Stack(i==27 || (i==26 && variant==Special.BLANK))));
            var screen=new Screen(variant==Special.NO_TITLE?null:variant==Special.OTHER?"Other":"Commissions",
                    variant==Special.NO_SLOTS?null:slots);
            String value;
            try {
                if (sc.path==PathKind.DIRECT) {
                    Object answer=pick.invoke(subject,subject.candidates);
                    if (answer==null) value="null";
                    else {
                        int i=((Entry)answer).id;
                        if (answer!=values.get(i)) throw new AssertionError("lost entry identity");
                        value="entry"+i;
                    }
                } else {
                    if (sc.path==PathKind.REGION) arrival.invoke(subject);
                    else menu.invoke(subject,screen);
                    value="ok";
                }
            } catch (InvocationTargetException ex) {
                Throwable e=ex.getCause();
                if (e==STOP || e==BRANCH) value="failure";
                else if (e instanceof ClassCastException) value="cast";
                else if (e instanceof NoSuchElementException) value="empty";
                else if (e instanceof NullPointerException) value="null-read";
                else throw ex;
            }
            if (subject.lIIlIIIIIIIIIIlIlllIlIlIIlllIlIllIIIIIlllIlIlIlllIIIlIlllllllllllllllllllIIIllIIIlIIl!=null && subject.lIIlIIIIIIIIIIlIlllIlIlIIlllIlIllIIIIIlllIlIlIlllIIIlIlllllllllllllllllllIIIllIIIlIIl!=((Entry)values.get(subject.lIIlIIIIIIIIIIlIlllIlIlIIlllIlIllIIIIIlllIlIlIlllIIIlIlllllllllllllllllllIIIllIIIlIIl.id)).area)
                throw new AssertionError("lost area identity");
            if (subject.IlIIlIIllIIlllIllllllIlIllIIlllIIlIlIIlllIlIllIIIllIlIIllllIlIIIlIlIlllIllIllIlllllII!=null && (subject.IlIIlIIllIIlllIllllllIlIllIIlllIIlIlIIlllIlIllIIIllIlIIllllIlIIIlIlIlllIllIllIlllllII!=values.get(subject.IlIIlIIllIIlllIllllllIlIllIIlllIIlIlIIlllIlIllIIIllIlIIllllIlIIIlIlIlllIllIllIlllllII.id) || subject.IlIIlIlIIllIllllllIlIIlIIIIIllIIIIIIlIIIIllIIIIlIIlIIIIIlIlllIlIlIlIllIIIIlIIIllIIIIl!=Pending.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl))
                throw new AssertionError("lost return task");
            return new Output(value,subject.lIIlIIIIIIIIIIlIlllIlIlIIlllIlIllIIIIIlllIlIlIlllIIIlIlllllllllllllllllllIIIllIIIlIIl==null?-1:subject.lIIlIIIIIIIIIIlIlllIlIlIIlllIlIllIIIIIlllIlIlIlllIIIlIlllllllllllllllllllIIIllIIIlIIl.id,subject.IlIIlIIllIIlllIllllllIlIllIIlllIIlIlIIlllIlIllIIIllIlIIllllIlIIIlIlIlllIllIllIlllllII==null?-1:subject.IlIIlIIllIIlllIllllllIlIllIIlllIIlIlIIlllIlIllIIIllIlIIllllIlIIIlIlIlllIllIllIlllllII.id,
                    subject.stage.ordinal(),subject.IIllIIllIllIIlIlIlIllIlIIlIIlIIlIIIIIlIIIIIllIllIIIIIllllIIIlIIllllIIIIllIIllIllIllll,subject.IlIllIIlllIIlIlIIIlllIlIlllIIlIlIIlIlllIIIllllIlIllIIlIlIlIIIIIIIllIlIIlIllIIlllIIllI,subject.lllIIllIIIlIllIllIlllIIlllIIIIlIIIllIIIlIlIIlIIlIllIlllIIllIlIllllIIlIIIllllIllIlIllI.size(),subject.lIIIIlIIIIlIIllIlIlIIlIlIlIIlIIlIllIIllllIlIllIllIIllIIIIllllllIlIlIlIIllIIlIIIlIlllI!=null,
                    subject.llIlllIlIlllllllIlllIIlllIlIIIllllIIlIlIIIIIIIIlIIIIIIIIlIIllIIIIIIIIlIllllIlllIlllIl!=null,subject.IIIIIlIIIIllllIlIIIllIIIlIIllIIllIllIIlIIlIllIllIIIIlllIIIlIllIlIllIlllIllIlIllIlllll,distances,log.toString());
        }
    }

    private static void ensure(boolean value,Object label) {
        if (!value) throw new AssertionError(label);
    }
    private static int winner(int[] order) {
        // Independent ordering control: DoubleStream.min preserves signed zero and propagates NaN.
        return java.util.stream.IntStream.range(0,order.length).boxed()
                .min(Comparator.comparingDouble(i->Arrays.stream(PATTERNS[order[i]]).min().orElse(Double.MAX_VALUE)))
                .orElse(-1);
    }
    private static void regular(Case sc,Output out) {
        if (sc.variant!=Special.NONE || sc.failure!=0) return;
        int best=winner(sc.order);
        ensure(out.requests==(sc.order.length<2?0:Arrays.stream(sc.order).map(i->PATTERNS[i].length).sum()),sc.label());
        if (sc.path==PathKind.DIRECT) {
            ensure(out.value.equals(best<0?"empty":"entry"+best),sc.label());
        } else {
            ensure(out.value.equals("ok"),sc.label());
            if (best<0) {
                ensure(out.pending<0 && out.assigned<0 && !out.events.contains("close;"),sc.label());
                ensure(out.events.contains("empty;")== (sc.path==PathKind.REGION),sc.label());
            } else if (sc.path==PathKind.RETURN) {
                ensure(out.pending==best && out.assigned<0 && out.events.endsWith("warp1/2000;"),sc.label());
            } else {
                ensure(out.assigned==best && out.pending<0 && out.stage==2 && out.name.equals("task"+best)
                        && out.counter==0 && out.history==0 && !out.contact && !out.position,sc.label());
            }
            if (best>=0 && sc.path!=PathKind.REGION) ensure(out.events.indexOf("close;")>=0
                    && out.events.indexOf("close;")<out.events.indexOf("pickGuard;"),sc.label());
        }
    }
    private static List<Case> cases() {
        var all=new ArrayList<Case>();
        int base=PATTERNS.length;
        for (PathKind path:PathKind.values()) {
            for (int len=0,qty=1;len<=3;len++,qty*=base) {
                for (int i=0;i<qty;i++) {
                    int[] order=new int[len];
                    for(int j=0,k=i;j<len;j++,k/=base) order[j]=k%base;
                    all.add(new Case(path,order,Special.NONE,0));
                }
            }
            int[] many={4,0,3,3,2,1,9,7,5,10,1,2,8,6};
            all.add(new Case(path,many,Special.NONE,0));
            for(int n=1;n<=217;n++) for(int sign:new int[]{1,-1})
                all.add(new Case(path,many,Special.NONE,n*sign));
        }
        for (Special special:List.of(Special.GUARD,Special.RAW,Special.NULL_ENTRY,Special.NULL_POINT,Special.NULL_LIST))
            for(int[] order:List.of(new int[]{},new int[]{1},new int[]{2,3}))
                all.add(new Case(PathKind.DIRECT,order,special,0));
        all.add(new Case(PathKind.REGION,new int[]{3},Special.REGION_CHANGE,0));
        for(PathKind path:List.of(PathKind.MENU,PathKind.RETURN))
            for(Special special:List.of(Special.OTHER,Special.NO_TITLE,Special.TIMER,Special.CLAIM,Special.BLANK,
                    Special.NO_PLAYER,Special.NO_TASKS,Special.NO_SLOTS,Special.IGNORE,Special.DISABLED))
                all.add(new Case(path,new int[]{2,3},special,0));
        return all;
    }
    public record Trace(int cases,int assignments,int pending,int direct,int reads,int failures,
                        int casts,int mismatches,String sha256) {}
    public static Trace compare(Path reference,Path candidate) throws Exception {
        var before=new Runner(reference);
        var after=candidate==null?null:new Runner(candidate);
        var digest=MessageDigest.getInstance("SHA-256");
        int total=0,assign=0,pending=0,direct=0,requests=0,injected=0,casts=0,mismatches=0;
        for (Case sc:cases()) {
            var expected=before.run(sc);
            regular(sc,expected);
            if (after!=null) {
                var actual=after.run(sc);
                if (!actual.equals(expected)) {
                    if (mismatches<2) System.out.println("different "+sc.label()+" expected="+expected+" actual="+actual);
                    if (actual.value.equals("cast")) casts++;
                    mismatches++;
                }
            }
            if (expected.assigned>=0) assign++;
            if (expected.pending>=0) pending++;
            if (expected.value.startsWith("entry")) direct++;
            if (expected.value.equals("failure")) injected++;
            requests+=expected.requests;
            if (sc.failure==0 && sc.variant==Special.NONE && Arrays.equals(sc.order,new int[]{1}))
                System.out.println("singleton "+sc.path+" value="+expected.value+" assigned="+expected.assigned
                        +" pending="+expected.pending+" distanceCalls="+expected.requests);
            digest.update((sc.label()+"="+expected+"\n").getBytes(StandardCharsets.UTF_8));
            total++;
        }
        return new Trace(total,assign,pending,direct,requests,injected,casts,mismatches,
                HexFormat.of().formatHex(digest.digest()));
    }
    public static void main(String[] args) throws Exception {
        var trace=compare(Path.of(args[0]),Path.of(args[1]));
        System.out.println(trace);
        ensure(trace.mismatches==0 && trace.assignments>0 && trace.pending>0 && trace.failures>0,trace);
        System.out.println("PASS commission picker, region and commission menu");
    }
}
