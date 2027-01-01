import java.lang.reflect.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.Path;
import java.security.MessageDigest;
import java.util.*;
import net.minecraft.core.BlockPos;
import net.minecraft.world.phys.Vec3;

/** Compare selection at the start of a Glacite area route, including a task change during dispatch. */
public final class GlaciteAreaProbe {
    private static final String P="me/octo/client/", U=P+"utils/", MC="net/minecraft/";
    private static final String OWNER=P+"IIIlllIlIIlIlllIIIIIIIllIIlllIIlllIIIlIlIlIIlIllIIIlIlIIllIlIIllIIIllIIIIlIllIIIlIlll", GUARD=P+"llIIllIlIIIIllIIlIIIlIllIllIllIIIllllIIlIIlIlIllIIllIIlIlIIIllllllllIIIIllIIlIIlIlIll$IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI", VECTOR="L"+MC+"world/phys/Vec3;";
    private static final String ENTITY=MC+"world/entity/Entity", PLAYER=MC+"client/player/LocalPlayer";
    private record Case(int count,int seed,int missing,int swap,int fault,boolean noSuch,int guard) {}
    private record Seen(String outcome, String steps, String selected, int scores, int writes, boolean moved) {}
    private static Case input;
    private static int calls,scores,writes;
    private static Host host;
    private static Throwable injected;
    private static StringBuilder steps;
    private static String selected;
    private static Method distance,feet;
    private static Object calculator;
    private static final Set<Integer> missingPositions=Set.of(2,3,4);
    private static void require(boolean condition,Object message) {
        if (!condition) throw new AssertionError(message);
    }
    private static Object invoke(Method m,Object target,Object... args) {
        try { return m.invoke(target,args); }
        catch (InvocationTargetException e) {
            if(e.getCause() instanceof RuntimeException failure) throw failure;
            throw new AssertionError(e.getCause());
        } catch (ReflectiveOperationException e) { throw new AssertionError(e); }
    }
    private static void hit(String op) {
        steps.append(op).append(';');
        if (++calls == input.fault) {
            RuntimeException fault=input.noSuch ? new NoSuchElementException(op) : new IllegalArgumentException(op);
            injected=fault;
            throw fault;
        }
    }

    public static class Player {
        final Vec3 value;
        Player(Vec3 value) {this.value=value;}
        public double getX(){hit("x");return value.x;}
        public double getY(){hit("y");return value.y;}
        public double getZ(){hit("z");return value.z;}
    }
    public static final class Client {
        public Player player;
    }
    public static final class Positions {
        public static Vec3 a(Player player) {
            hit("feet");
            if (input.missing==3) return null;
            return (Vec3)invoke(feet,null,player);
        }
    }
    public static final class Distances {
        public static final Distances IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl=new Distances();
        public double b(Vec3 center,Vec3 position) {
            hit("score");
            scores++;
            return (Double)invoke(distance,calculator,center,position);
        }
    }
    public enum Stage { llllllIIIlIlIIIllllIIIIllIIlIlIlIIIlIIlIlIIIlllIlIllIlllIIllIlIIIIIllIlIlIlIlllllllIl }
    public static final class Chat {
        public static void c(String message) {
            require(message.equals("Start Area"),message);
            hit("chat");
            host.replace(1);
        }
    }
    public static final class Point extends BlockPos {
        final int id;
        Point(int id,int x,int y,int z) {super(x,y,z);this.id=id;}
        @Override public Vec3 getCenter() {
            hit("center"+id);
            host.replace(4);
            if (input.missing==6 && id==0) return null;
            return super.getCenter();
        }
    }
    private static final class Locations extends AbstractList<BlockPos> {
        final List<BlockPos> points;
        Locations(List<BlockPos> points){this.points=points;}
        @Override public int size(){return points.size();}
        @Override public BlockPos get(int i){return points.get(i);}
        @Override public Iterator<BlockPos> iterator() {
            hit("iterator");
            var it=points.iterator();
            return new Iterator<>() {
                public boolean hasNext(){hit("more");return it.hasNext();}
                public BlockPos next(){hit("next");return it.next();}
            };
        }
    }
    public static final class Task {
        final String name;
        final List<BlockPos> points;
        Task(String name,List<BlockPos> points){this.name=name;this.points=new Locations(points);}
        public List<BlockPos> b(){
            hit("read"+name);
            host.replace(3);
            return input.missing==5 ? null : points;
        }
        public void a(BlockPos pos){
            hit("write"+name);
            selected=name+"/"+(pos==null?"null":((Point)pos).id);
            writes++;
        }
    }
    public static class Host {
        public Task lIIlIIIIIIIIIIlIlllIlIlIIlllIlIllIIIIIlllIlIlIlllIIIlIlllllllllllllllllllIIIllIIIlIIl;
        Task replacement;
        final Client client=new Client();
        boolean moved;
        public Client ap(){hit("client");return client;}
        public void a(Stage stage){
            require(stage==Stage.llllllIIIlIlIIIllllIIIIllIIlIlIlIIIlIIlIlIIIlllIlIllIlllIIllIlIIIIIllIlIlIlIlllllllIl,stage);
            hit("stage");
            moved=true;
            replace(2);
        }
        void replace(int when) {
            if (Math.abs(input.swap)==when) lIIlIIIIIIIIIIlIlllIlIlIIlllIlIllIIIIIlllIlIlIlllIIIlIlllllllllllllllllllIIIllIIIlIIl=input.swap>0 ? replacement : null;
        }
    }
    public static class StandIn {}
    private static final class Runner {
        final Constructor<?> ctor;
        final Method area,vector,metric;
        final java.lang.invoke.MethodHandle guard;
        final Object calculation;
        Runner(Path source)throws Exception {
            var cls=MethodFixture.extractWith(source,OWNER,Host.class,Map.of(
                    U+"IllIlIlIlIlIIlIIIlllllIIllIIIlIlIIIIllllIlIllIIIlIlllIlllIlIlIIlIllllIIlllIlllIIIIIII",Task.class,P+"IllllllIllIIIllIllIIlIIIllIllIlIlIlIllllllllIIlllIllllIllIlIIIIlIIlIIIlIIlIlIIlIIIIlI$IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll",Stage.class,MC+"client/Minecraft",Client.class,
                    PLAYER,Player.class,ENTITY,Player.class,U+"player/IIlllIlIIIlllllllIIlllllIIIlIIllIIlllIlllllIIlIllllIIlllIIllllIIlIlIllllIllIlllllIlll",Positions.class,
                    U+"IlIIIllIllIIIIIIIIllIIIIIlIlIIIlIllIlllIlIlIlIIIllIlIIIlIIlIlIllIllIIlllIlllIllllIlIl",Distances.class,U+"player/IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI",Chat.class),
                    List.of(GUARD),"bt()V","a(Ljava/util/NoSuchElementException;)Ljava/util/NoSuchElementException;");
            ctor=cls.getConstructor();
            area=cls.getDeclaredMethod("bt");
            area.setAccessible(true);
            var flags=cls.getClassLoader().loadClass(GUARD.replace('/','.'));
            var lookup=java.lang.invoke.MethodHandles.publicLookup();
            var read=lookup.findStatic(flags,"c",java.lang.invoke.MethodType.methodType(int.class));
            guard=lookup.findStatic(flags,"b",java.lang.invoke.MethodType.methodType(void.class,int.class));
            try { require((int)read.invokeExact()==59,"initial guard"); }
            catch(Throwable e) { throw new AssertionError(e); }
            var xyz=MethodFixture.extract(source,U+"player/IIlllIlIIIlllllllIIlllllIIIlIIllIIlllIlllllIIlIllllIIlllIIllllIIlIlIllllIllIlllllIlll",StandIn.class,Map.of(ENTITY,Player.class),
                    "a(L"+ENTITY+";)"+VECTOR);
            vector=xyz.getDeclaredMethod("a",Player.class);
            var squared=MethodFixture.extract(source,U+"IlIIIllIllIIIIIIIIllIIIIIlIlIIIlIllIlllIlIlIlIIIllIlIIIlIIlIlIllIllIIlllIlllIllllIlIl",StandIn.class,Map.of(),"b("+VECTOR+VECTOR+")D");
            metric=squared.getDeclaredMethod("b",Vec3.class,Vec3.class);
            calculation=squared.getConstructor().newInstance();
        }
        Seen run(Case frame)throws Exception {
            input=frame;
            steps=new StringBuilder();
            calls=scores=writes=0;
            selected="-";
            injected=null;
            feet=vector;
            distance=metric;
            calculator=calculation;
            host=(Host)ctor.newInstance();
            try { guard.invokeExact(frame.guard); }
            catch(Throwable e) { throw new AssertionError(e); }
            var random=new Random(frame.seed);
            var list=new ArrayList<BlockPos>();
            for(int i=0;i<frame.count;i++){
                Point point=frame.seed==0 ? new Point(i,i%2==0?-1:1,143,-4) :
                        new Point(i,random.nextInt(33)-17,random.nextInt(45)+117,random.nextInt(37)-23);
                list.add(i==0 && frame.missing==7 ? null : point);
            }
            var position=switch (frame.seed) {
                case 0 -> new Vec3(0.5,143.5,-3.5);
                case 1 -> new Vec3(Double.NaN,143.5,2.5);
                case 2 -> new Vec3(0.2,Double.POSITIVE_INFINITY,-0.5);
                default -> new Vec3(random.nextDouble()*32-18,random.nextDouble()*40+119,random.nextDouble()*37-22);
            };
            host.client.player=frame.missing==2 ? null : new Player(position);
            host.lIIlIIIIIIIIIIlIlllIlIlIIlllIlIllIIIIIlllIlIlIlllIIIlIlllllllllllllllllllIIIllIIIlIIl=frame.missing==4 ? null : new Task("initial",list);
            host.replacement=new Task("new",List.of(new Point(100,1,2,3)));
            String result="ok";
            try { invoke(area,host); }
            catch(RuntimeException ex) {
                if (ex==injected) result="injected";
                else if (ex instanceof NullPointerException || ex instanceof NoSuchElementException)
                    result=ex.getClass().getSimpleName();
                else throw ex;
            }
            if (injected!=null) require(result.equals("injected"),result);
            return new Seen(result,steps.toString(),selected,scores,writes,host.moved);
        }
    }

    private static void anchor(Case test,Seen row) {
        if(test.fault!=0)return;
        if(test.guard==0 || missingPositions.contains(test.missing)) {
            require(row.outcome.equals("ok") && !row.moved && row.writes==0 && row.scores==0,row);
            return;
        }
        require(row.moved,row);
        if(test.swap==-2 || test.swap==-1) {
            require(row.writes==0 && !row.steps.contains("read") && row.outcome.equals("ok"),row);
            return;
        }
        if(test.missing==5 || test.count>1 && (test.missing==6 || test.missing==7)) {
            require(row.outcome.equals("NullPointerException"),row);
            return;
        }
        if(test.count==0) {
            require(row.outcome.equals("NoSuchElementException"),row);
            return;
        }
        require(row.writes==1 && row.outcome.equals("ok") && row.scores==(test.count==1?0:test.count),row);
        require(row.steps.contains("readinitial") && row.selected.startsWith(test.swap==1 || test.swap==2?"new/":"initial/"),row);
        if(test.seed==0 && test.missing==0) require(row.selected.endsWith("/0"),row);
    }
    private static List<Case> cases() {
        var result=new ArrayList<Case>();
        for(int count:new int[]{0,1,2,3,8,17}) {
            for(int missing:new int[]{0,2,3,4,5,6,7})
                for(int swap=-4;swap<=4;swap++)
                    for(int guard:new int[]{0,59,-3})
                        result.add(new Case(count,0,missing,swap,0,false,guard));
            for(int seed=1;seed<=320;seed++) result.add(new Case(count,seed,0,seed%5,0,false,59));
            for(int fault=1;fault<=24;fault++)
                for(boolean noSuch:List.of(false,true))
                    result.add(new Case(count,34,0,2,fault,noSuch,59));
        }
        return result;
    }
    public record Trace(int cases,int written,int transfers,int scores,int injected,int invalid,int different,
                        String sha256) {}
    public static Trace compare(Path reference,Path candidate)throws Exception {
        var oracle=new Runner(reference);
        var subject=candidate==null ? null : new Runner(candidate);
        var digest=MessageDigest.getInstance("SHA-256");
        int writes=0,transfers=0,scores=0,injected=0,invalid=0,diff=0;
        var cases=cases();
        for(Case input:cases){
            var expected=oracle.run(input);
            anchor(input,expected);
            digest.update((input+"="+expected+"\n").getBytes(StandardCharsets.UTF_8));
            writes+=expected.writes;
            if(expected.selected.startsWith("new/"))transfers++;
            scores+=expected.scores;
            if(expected.outcome.equals("injected"))injected++;
            else if(!expected.outcome.equals("ok"))invalid++;
            if(subject==null)continue;
            var result=subject.run(input);
            if(input.fault==0 && input.guard==59 && input.seed==0 &&
                    (input.count==1 && input.swap==0 && (input.missing==0 || input.missing==2 || input.missing==4)
                    || input.count==3 && input.missing==0 && Math.abs(input.swap)==2))
                System.out.println("control "+input+" reference="+expected+" candidate="+result);
            if(!result.equals(expected) && ++diff<=2)
                System.out.println("diverged "+input+"\nexpected "+expected+"\nobserved "+result);
        }
        return new Trace(cases.size(),writes,transfers,scores,injected,invalid,diff,HexFormat.of().formatHex(digest.digest()));
    }
    public static void main(String[] args)throws Exception {
        var result=compare(Path.of(args[0]),Path.of(args[1]));
        System.out.println(result);
        require(result.different==0 && result.transfers>0 && result.injected>0 && result.invalid>0,result);
        System.out.println("PASS Glacite area selection and task transition");
    }
}
