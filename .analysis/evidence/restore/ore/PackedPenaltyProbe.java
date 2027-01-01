import it.unimi.dsi.fastutil.longs.Long2DoubleOpenHashMap;
import java.lang.reflect.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.Path;
import java.security.MessageDigest;
import java.util.*;

/** Direct checks for both packed estimates. Regular lookup runs on cached
 * terrain. Alternate mode uses NeighborScoreProbe's isolated block lookup.
 * Record the exact double bits, cache writes and iterator side effects. */
public final class PackedPenaltyProbe {
    static long bits(double d){return Double.doubleToRawLongBits(d);}
    static long key(int x,int y,int z){return NeighborScoreProbe.key(x,y,z);}
    static void check(boolean yes,Object why){if(!yes)throw new AssertionError(why);}
    static final class Fail extends RuntimeException {}
    static final Fail FAILURE=new Fail();
    static final class Events {
        final ArrayList<String> log=new ArrayList<>();
        int fail;
        void hit(String op){
            log.add(op);
            if(log.size()==fail)throw FAILURE;
        }
    }
    static final class Cache extends Long2DoubleOpenHashMap {
        final Events events;
        Cache(Events events,long p,Double value){
            this.events=events;
            defaultReturnValue(-1);
            if(value!=null)super.put(p,value.doubleValue());
        }
        @Override public double get(long p){
            events.hit("get:"+p);
            return super.get(p);
        }
        @Override public Double put(Long p,Double value){
            events.hit("boxed:"+p+"/"+bits(value));
            return super.put(p,value);
        }
        @Override public double put(long p,double value){
            events.hit("primitive:"+p+"/"+bits(value));
            return super.put(p,value);
        }
        String snapshot(long p){
            return size()+"/"+(containsKey(p)?Long.toHexString(bits(super.get(p))):"missing");
        }
    }
    static final class Steps extends AbstractList<Object> {
        final Events events;
        final List<Object> points;
        Steps(Events e,List<Object> p){events=e;points=p;}
        public int size(){return points.size();}
        public Object get(int i){return points.get(i);}
        public Iterator<Object> iterator(){
            events.hit("iter");
            return new Iterator<>(){
                int i;
                public boolean hasNext(){events.hit("has:"+i);return i<size();}
                public Object next(){events.hit("next:"+i);return get(i++);}
            };
        }
    }
    static final int[][] SIDES={{1,0},{-1,0},{0,1},{0,-1}};
    static final Double[] VALUES={null,-1.0,-0.0,0.0,Math.nextUp(-1.0),Math.nextDown(-1.0),
        Double.NEGATIVE_INFINITY,Double.POSITIVE_INFINITY,Double.longBitsToDouble(0x7ff80000000000abL),8.25};
    static final class Input {
        int guard,block=2,dy,fail;
        int x=-17,y=64,z=7,tx=-14,tz=10;
        long seed=7;
        Double cached;
        boolean heuristic,empty;
        String direction="normal";
        long pos(){return key(x,y,z);}
    }
    record Result(Long value,String cache,String error,List<String> events,List<Long> lookups){
        String brief(){return value+" cache="+cache+" "+error+" reads="+lookups.size();}
        boolean wrote(){return events.stream().anyMatch(s->s.startsWith("boxed:"));}
    }
    static final class Side {
        final NeighborScoreProbe.Run regular,isolated;
        final Method normalScore,alternateScore;
        Side(Path path)throws Exception{
            regular=new NeighborScoreProbe.Run(path,false);
            isolated=new NeighborScoreProbe.Run(path,true);
            normalScore=NeighborScoreProbe.method(regular.solver,"b",long.class);
            alternateScore=NeighborScoreProbe.method(isolated.solver,"b",long.class);
        }
        Result run(Input x)throws Exception{
            var s=x.guard==0?regular:isolated;
            s.guard.invoke(null,x.guard);
            var log=new Events();log.fail=x.fail;
            var cache=new Cache(log,x.pos(),x.cached);
            s.set("lIlllllIIIIlllllIlIIIIIIIllllIlIllIllIIlIIIIIIIIIlIlIIIlIIlIlIIIlIlllIllIIllIllIllllI",key(x.tx,-2048,x.tz));
            s.set(x.heuristic?"IIIlllIIIIlIIllIlIIIllIIIllllllIIIIIIlIIIlllllIIIlllllIIIIIlIIlIIlIIIIIIIIlIlllIIlIlI":"lIIlllIlIIlIIIllIllllllIIIIIIllIIllIIIIIllIllIllllllIIlIIlIIIlllIIIIIlIIllIlIIIIIIIlI",cache);
            var dirs=new ArrayList<>();
            if(!x.empty){
                for(int[] d:SIDES)dirs.add(s.direction(d[0],0,d[1]));
                switch(x.direction){
                    case "wrong"->dirs.set(0,"invalid");
                    case "last"->dirs.set(3,"invalid");
                    case "null"->dirs.set(0,null);
                    case "normal"->{}
                    default->throw new AssertionError(x.direction);
                }
            }
            s.set("IIlllllIlIIlIllIllllIlIIlIIIlllllIIllIlIlIlIIIIlllIIlllIllIllIIIIIllllIIIIllllIIlIlII",new Steps(log,dirs));
            s.area.reset();s.area.defaultReturnValue((byte)1);
            if(!x.heuristic){
                var rng=new Random(x.seed);
                for(int a=-1;a<=1;a++)for(int b=-1;b<=1;b++)for(int c=-1;c<=5;c++)
                    s.area.put(key(x.x+a,x.y+c,x.z+b),(byte)rng.nextInt(16));
            }
            Object node=x.heuristic?null:s.create(x.pos(),x.block,0,x.dy,0,.5);
            Long answer=null;String error="ok";
            try{
                double actual=x.heuristic?(Double)(x.guard==0?normalScore:alternateScore).invoke(s.grid,x.pos())
                        :(Double)s.terrain.invoke(s.grid,node);
                answer=bits(actual);
            }catch(InvocationTargetException ex){
                Throwable t=ex.getCause();
                if(t==FAILURE)error="injected";
                else if(t instanceof ClassCastException&&(x.direction.equals("wrong")||x.direction.equals("last")))error="cast";
                else if(t instanceof NullPointerException&&x.direction.equals("null"))error="null";
                else throw ex;
            }
            return new Result(answer,cache.snapshot(x.pos()),error,List.copyOf(log.log),List.copyOf(s.area.reads));
        }
    }
    public record Trace(int cases,int ordinary,int alternate,int cast,int boxed,int untouched,int faults,
                        int lookups,int differences,int answers,int caches,String sha256){}
    static final class Check {
        final Side ref,other;
        final MessageDigest digest=MessageDigest.getInstance("SHA-256");
        int cases,ordinary,alternate,cast,boxed,untouched,faults,lookups,differences,answers,caches;
        final Map<String,Integer> changes=new TreeMap<>();
        Check(Path a,Path b)throws Exception{
            ref=new Side(a);other=b==null?null:new Side(b);
        }
        Result compare(String group,Input x)throws Exception{
            Result a=ref.run(x),b=other==null?a:other.run(x);
            if(!a.equals(b)){
                differences++;
                if(!Objects.equals(a.value,b.value)||!a.error.equals(b.error))answers++;
                if(!a.cache.equals(b.cache))caches++;
                if(changes.merge(group,1,Integer::sum)==1)
                    System.out.println("first "+group+" j="+x.guard+" "+a.brief()+" vs "+b.brief());
            }
            cases++;
            if(x.guard==0)ordinary++;else alternate++;
            if(a.wrote())boxed++;
            if("cast".equals(a.error))cast++;
            if("injected".equals(a.error))faults++;
            lookups+=a.lookups.size();
            if(a.events.size()==1&&a.error.equals("ok"))untouched++;
            digest.update((group+"|"+x.pos()+"|"+a+"\n").getBytes(StandardCharsets.UTF_8));
            return a;
        }
        void heuristic()throws Exception{
            int[] axes={-33554432,-33554431,-31,-3,-1,0,1,3,15,16,33554431};
            for(int a:axes)for(int b:axes)for(int guard:new int[]{0,1,-4})for(Double value:VALUES){
                Input x=new Input();x.guard=guard;x.cached=value;x.heuristic=true;
                x.x=a;x.z=b;x.tx=b;x.tz=a;
                Result r=compare("estimate",x);
                double old=value==null?-1.0:value;
                boolean use=guard==0?old!=-1.0:old==-1.0;
                check(r.value==bits(use?old:1.4*Math.abs(a-b))&&r.wrote()!=use,r);
                if(guard==0&&value==null&&a==0&&b==3){
                    check(r.value==0x4010ccccccccccccL,r);
                    System.out.println("diagonal "+Long.toHexString(r.value));
                }
            }
            Random rng=new Random(642031);
            for(int n=0;n<768;n++){
                Input x=new Input();x.heuristic=true;
                x.x=rng.nextInt(-33554432,33554432);x.z=rng.nextInt(-33554432,33554432);
                x.tx=rng.nextInt(-33554432,33554432);x.tz=rng.nextInt(-33554432,33554432);
                x.y=rng.nextInt(-2048,2048);
                compare("estimateHoldout",x);
            }
        }
        void terrain()throws Exception{
            for(int guard:new int[]{0,1,-4})for(int code:new int[]{-128,-1,0,1,2,3,5,7,10,14,15,127})
                for(int dy:new int[]{Integer.MIN_VALUE,-4,-3,-2,0,1,2,3})for(Double value:VALUES){
                    Input x=new Input();x.guard=guard;x.cached=value;x.block=code;x.dy=dy;
                    x.seed=((long)code<<32)+dy;
                    Result r=compare("terrain",x);
                    double old=value==null?-1.0:value;
                    boolean use=guard==0?old!=-1.0:old==-1.0;
                    check(r.error.equals("ok")&&r.wrote()!=use,r);
                    if(use)check(r.value==bits(old)&&r.lookups.isEmpty()&&r.events.size()==1,r);
                    else if(guard!=0){
                        check(r.lookups.size()==(dy>=2?1:0),r);
                        if(dy<2)check(r.value==bits(2.0*(byte)code),r);
                    }
                }
            Random rng=new Random(2438763);
            for(int n=0;n<1536;n++){
                Input x=new Input();x.block=rng.nextInt(16);x.dy=rng.nextInt(-6,4);
                x.x=n%2==0?-33554432:33554431;x.y=(n&2)==0?-2048:2047;x.z=rng.nextInt(-15,16);
                x.seed=rng.nextLong();compare("terrainHoldout",x);
            }
        }
        void invalid()throws Exception{
            for(String dir:List.of("wrong","last","null","normal"))for(int guard:new int[]{0,1,-4})
                for(boolean empty:new boolean[]{true,false})for(int dy:new int[]{-3,0,2})for(Double v:VALUES){
                    Input x=new Input();x.guard=guard;x.cached=v;x.direction=dir;x.empty=empty;x.dy=dy;
                    Result result=compare("directions",x);
                    if(guard!=0&&!empty&&v!=null&&v!=-1.0){
                        if(dir.equals("wrong")){
                            check(result.error.equals("cast")&&!result.wrote()&&result.lookups.isEmpty(),result);
                            if(guard==1&&dy==0&&bits(v)==bits(-0.0))System.out.println("first-invalid "+result.brief());
                        }else check(result.error.equals("ok")&&result.wrote(),result);
                    }
                }
            for(boolean heuristic:new boolean[]{false,true})for(int guard:new int[]{0,1})for(int code:new int[]{1,2}){
                Input x=new Input();x.heuristic=heuristic;x.guard=guard;x.block=code;
                if(guard!=0)x.cached=-0.0;
                int n=compare("baseline",x).events.size();
                for(int i=1;i<=n;i++){
                    x.fail=i;
                    Result r=compare("fault",x);
                    check(r.error.equals("injected")&&r.events.size()==i,r);
                }
            }
        }
        Trace all()throws Exception{
            heuristic();terrain();invalid();
            var t=new Trace(cases,ordinary,alternate,cast,boxed,untouched,faults,lookups,
                differences,answers,caches,HexFormat.of().formatHex(digest.digest()));
            System.out.println("changed "+changes);System.out.println(t);
            check(differences==0,t);return t;
        }
    }
    public static Trace estimates(Path a,Path b)throws Exception{return new Check(a,b).all();}
    public static void main(String... args)throws Exception{
        estimates(Path.of(args[0]),Path.of(args[1]));
        System.out.println("PASS packed estimates, first direction type check, cache and bitwise projections");
    }
}
