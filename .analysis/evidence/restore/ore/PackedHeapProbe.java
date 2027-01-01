import it.unimi.dsi.fastutil.longs.Long2IntOpenHashMap;
import java.lang.reflect.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.Path;
import java.security.MessageDigest;
import java.util.*;
import org.objectweb.asm.*;
import org.objectweb.asm.tree.*;
import static org.objectweb.asm.Opcodes.*;

/** Test the archive's open set, full nodes and coordinate classes. Only the
 * two node getters are observed, including reads made before a failed update.
 */
public final class PackedHeapProbe {
    static final String SELF="PackedHeapProbe",NODE=NeighborScoreProbe.N;
    static final long A=NeighborScoreProbe.key(-12,64,-81),B=NeighborScoreProbe.key(-11,65,-81);
    static final double[] SCORES={Double.NEGATIVE_INFINITY,-101.0,-Double.MIN_VALUE,-0.0,0.0,Double.MIN_VALUE,
        1,Math.nextUp(1.0),Double.MAX_VALUE,Double.POSITIVE_INFINITY,Double.longBitsToDouble(0x7ff8000000340022L)};
    static final class Stop extends RuntimeException{}
    static Run active;
    static void check(boolean ok,Object what){if(!ok)throw new AssertionError(what);}
    public static void read(Object node,int kind){
        if(active!=null){
            active.reads.add((kind==0?"p":"f")+active.id(node));
            if(active.reads.size()==active.fail)throw active.stop;
        }
    }
    static NeighborScoreProbe.Loader observe(Path path)throws Exception{
        var loader=new NeighborScoreProbe.Loader(path,false);
        String key=NODE.replace('/','.');
        var c=new ClassNode();new ClassReader(loader.definitions.get(key)).accept(c,0);
        int additions=0;
        for(MethodNode m:c.methods){
            String call=m.name+m.desc;
            if(!call.equals("a()J")&&!call.equals("e()D"))continue;
            var trace=new InsnList();
            trace.add(new VarInsnNode(ALOAD,0));
            trace.add(new InsnNode(call.equals("a()J")?ICONST_0:ICONST_1));
            trace.add(new MethodInsnNode(INVOKESTATIC,SELF,"read","(Ljava/lang/Object;I)V",false));
            m.instructions.insert(trace);additions++;
        }
        check(additions==2,"getters");
        ClassWriter w=new ClassWriter(ClassWriter.COMPUTE_MAXS);c.accept(w);
        loader.definitions.put(key,w.toByteArray());
        return loader;
    }
    static Field field(Class<?> t,String n)throws Exception{
        Field f=t.getDeclaredField(n);f.setAccessible(true);return f;
    }
    static String bits(double d){return Long.toHexString(Double.doubleToRawLongBits(d));}
    record Step(String name,long key,double score,int fail){
        Step(String name,long key,double score){this(name,key,score,0);}
    }
    record Snap(String status,List<String> reads,List<Integer> heap,Map<Long,Integer> index,String node){}
    static final class Run {
        final NeighborScoreProbe.Run state;
        final IdentityHashMap<Object,Integer> ids=new IdentityHashMap<>();
        final ArrayList<String> reads=new ArrayList<>();
        final Stop stop=new Stop();
        final Method remove,replace,nonempty,clear,up,down,total,parent;
        final Field cells,positions;
        List<?> heap;
        Long2IntOpenHashMap index;
        int fail;
        Object latest;
        Run(Path path)throws Exception{
            state=new NeighborScoreProbe.Run(observe(path));
            Class<?> h=state.heap;
            cells=field(h,"IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl");positions=field(h,"lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII");
            remove=NeighborScoreProbe.method(h,"a");replace=NeighborScoreProbe.method(h,"b",state.node);
            clear=NeighborScoreProbe.method(h,"b");nonempty=NeighborScoreProbe.method(h,"d");
            up=NeighborScoreProbe.method(h,"a",int.class);down=NeighborScoreProbe.method(h,"b",int.class);
            total=NeighborScoreProbe.method(state.node,"a",double.class);
            parent=NeighborScoreProbe.method(state.node,"a",Long.class);
        }
        int id(Object node){return ids.get(node);}
        void reset()throws Exception{
            ids.clear();state.reset();latest=null;
            heap=(List<?>)cells.get(state.queue);index=(Long2IntOpenHashMap)positions.get(state.queue);
            check(index.defaultReturnValue()==0&&heap.isEmpty()&&index.isEmpty(),"queue initialization");
        }
        Object node(long key,double score)throws Exception{
            latest=state.create(key,(byte)(ids.size()&15),1,-3,0,.625);
            ids.put(latest,ids.size()+1);total.invoke(latest,score);
            return latest;
        }
        Snap execute(Step step)throws Exception{
            reads.clear();fail=step.fail;Object queue=state.queue;
            Object result;String status;
            try{
                active=this;
                result=switch(step.name){
                    case "push" -> state.offer.invoke(queue,node(step.key,step.score));
                    case "pop" -> remove.invoke(queue);
                    case "get" -> state.get.invoke(queue,step.key);
                    case "has" -> state.check.invoke(queue,step.key);
                    case "replace" -> replace.invoke(queue,node(step.key,step.score));
                    case "up" -> up.invoke(queue,(int)step.key);
                    case "down" -> down.invoke(queue,(int)step.key);
                    case "clear" -> clear.invoke(queue);
                    case "missing-push" -> state.offer.invoke(queue,(Object)null);
                    case "missing-replace" -> replace.invoke(queue,(Object)null);
                    case "guard" -> state.guard.invoke(null,(int)step.key);
                    case "cost" -> state.step.invoke(latest,step.score);
                    case "estimate" -> state.price.invoke(latest,step.score);
                    case "score" -> total.invoke(latest,step.score);
                    case "parent" -> parent.invoke(latest,step.key);
                    case "unlink" -> parent.invoke(latest,(Object)null);
                    case "missing-offset" -> state.nodeCtor.newInstance(step.key,(byte)1,null,step.score);
                    default -> throw new AssertionError(step);
                };
                status=result!=null&&state.node.isInstance(result)?"node"+id(result):String.valueOf(result);
            }catch(InvocationTargetException e){
                Throwable cause=e.getCause();
                if(cause==stop)status="injected";
                else if(cause instanceof IndexOutOfBoundsException||cause instanceof ClassCastException||cause instanceof NullPointerException)
                    status=cause.getClass().getSimpleName();
                else throw e;
            }finally{active=null;}
            String node=latest==null?"none":id(latest)+"/"+state.position.invoke(latest)+"/"+state.block.invoke(latest)+"/"
                +bits((double)state.altitude.invoke(latest))+"/"+bits((double)state.f.invoke(latest))+"/"
                +bits((double)state.h.invoke(latest))+"/"+bits((double)state.g.invoke(latest))+"/"+state.parent.invoke(latest);
            return new Snap(status+"/"+state.count.invoke(queue)+"/"+nonempty.invoke(queue),List.copyOf(reads),
                    heap.stream().map(this::id).toList(),new TreeMap<Long,Integer>(index),node);
        }
    }
    public record Trace(int cases,int queues,int pops,int updates,int reads,int errors,int faults,int differences,
                        int heaps,int indices,int effects,String sha256){}
    static final class Matrix {
        final Run left,right;
        final MessageDigest digest;
        final Map<String,Integer> changes=new TreeMap<>();
        int cases,queues,pops,updates,reads,errors,faults,differences,heaps,indices,effects;
        String category;
        Matrix(Path a,Path b)throws Exception{
            left=new Run(a);right=b==null?null:new Run(b);digest=MessageDigest.getInstance("SHA-256");
        }
        void begin(String name)throws Exception{
            category=name;left.reset();if(right!=null)right.reset();queues++;
        }
        Snap one(String type,long key,double score)throws Exception{return one(new Step(type,key,score));}
        Snap one(Step op)throws Exception{
            Snap a=left.execute(op);cases++;reads+=a.reads.size();
            if(op.name.equals("pop"))pops++;
            if(op.name.equals("replace"))updates++;
            if(a.status.startsWith("injected"))faults++;
            if(a.status.contains("Exception")){
                errors++;
                check(category.equals("invalid")||category.equals("alternate"),category+" "+op+" "+a);
            }
            digest.update((category+" "+op+" "+a+"\n").getBytes(StandardCharsets.UTF_8));
            if(right!=null){
                Snap b=right.execute(op);
                if(!a.equals(b)){
                    differences++;
                    if(!a.heap.equals(b.heap))heaps++;
                    if(!a.index.equals(b.index))indices++;
                    if(!a.reads.equals(b.reads))effects++;
                    if(changes.merge(category,1,Integer::sum)==1)
                        System.out.println("first "+category+" "+op+" "+a.status+" "+a.heap+" vs "+b.status+" "+b.heap);
                }
            }
            return a;
        }
        void score()throws Exception{
            for(double h:SCORES)for(double g:SCORES){
                begin("scores");
                one("push",A,11);
                var a=one("estimate",0,h);
                check(a.node.split("/")[4].equals(bits(11)),a);
                var b=one("cost",0,g);
                check(b.node.split("/")[4].equals(bits(h+g)),b);
                one("parent",B,0);one("unlink",0,0);one("score",0,g);
                one("estimate",0,0);one("cost",0,0);
            }
            begin("invalid");
            for(String op:new String[]{"get","pop","replace","missing-offset","missing-replace","missing-push","up","down"})
                check(one(op,0,0).status.contains("Exception"),op);
            begin("mapping");
            one("push",A,2);one("push",B,5);
            check(one("has",0,0).status.startsWith("false"),"absent position");
            check(one("get",0,0).status.startsWith("node1/"),"map default");
            var missing=one("replace",0,1);
            check(missing.heap.equals(List.of(3,2))&&!missing.index.containsKey(0L),missing);
            System.out.println("missing "+missing.heap+" "+missing.index);
            one("clear",0,0);
            for(long key:new long[]{0,Long.MIN_VALUE,Long.MAX_VALUE,A,A,A,B,B})one("push",key,5);
            for(int i=0;i<8;i++)one("pop",0,0);
        }
        void ties()throws Exception{
            begin("tie");
            for(int i=0;i<4;i++)one("push",i,i==3?3:1);
            Snap tie=one("pop",0,0);
            check(tie.heap.equals(List.of(2,4,3)),tie);System.out.println("tie "+tie.heap+" "+tie.index);
            for(double parent:SCORES)for(double l:SCORES)for(double r:SCORES){
                begin("order");
                one("push",0,0);one("push",A,l);one("push",B,r);
                one("replace",0,parent);
                one("down",0,0);one("up",2,0);
                one("pop",0,0);one("pop",0,0);one("pop",0,0);
            }
        }
        void workloads()throws Exception{
            for(int seed=0;seed<75;seed++){
                begin("mixed");
                var rng=new SplittableRandom(seed+106837L);
                List<Long> keys=new ArrayList<>();
                for(int j=0;j<36;j++){
                    long key=NeighborScoreProbe.key(rng.nextInt(-100,101),j-17,rng.nextInt(-100,101));
                    keys.add(key);
                    one("push",key,rng.nextInt(-20,21));
                }
                for(int j=0;j<36;j++){
                    long key=keys.get(rng.nextInt(keys.size()));
                    one("get",key,0);
                    one("replace",key,rng.nextInt(-200,201));
                }
                for(int j=0;j<36;j++)one("pop",0,0);
                one("clear",0,0);
            }
            for(int n=1;n<17;n++)for(int guard:new int[]{1,-1})for(String op:new String[]{"down","up","push","pop","replace"}){
                begin("alternate");
                for(int j=0;j<n;j++)one("push",j,j+1);
                one("guard",guard,0);
                one(op,op.equals("up")?n-1:0,op.equals("replace")?Double.NaN:-20);
            }
            for(String op:new String[]{"push","replace","pop"})for(int after=1;after<=20;after++){
                begin("exceptions");
                for(int j=0;j<10;j++)one("push",j,j+1);
                one(new Step(op,op.equals("push")?10:0,op.equals("replace")?88:-17,after));
            }
        }
        Trace all()throws Exception{
            score();ties();workloads();
            var t=new Trace(cases,queues,pops,updates,reads,errors,faults,differences,heaps,indices,effects,
                    HexFormat.of().formatHex(digest.digest()));
            System.out.println("changed "+changes);System.out.println(t);
            check(differences==0&&faults>0,t);return t;
        }
    }
    public static Trace heaps(Path a,Path b)throws Exception{return new Matrix(a,b).all();}
    public static void main(String[] args)throws Exception{
        heaps(Path.of(args[0]),Path.of(args[1]));
        System.out.println("PASS packed heap, index, cost updates, IEEE comparisons and failures");
    }
}
