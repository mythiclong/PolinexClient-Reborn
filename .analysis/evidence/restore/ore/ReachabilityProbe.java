import java.io.*;
import java.lang.reflect.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.Path;
import java.security.MessageDigest;
import java.util.*;
import java.util.jar.JarFile;
import it.unimi.dsi.fastutil.longs.*;
import net.minecraft.core.BlockPos;
import org.objectweb.asm.*;
import org.objectweb.asm.commons.ClassRemapper;
import org.objectweb.asm.commons.Remapper;
import org.objectweb.asm.tree.*;
import static org.objectweb.asm.Opcodes.*;

/** WALK preflight and path search. Use the actual queue, bounds, coordinate
 * code, guard initialization, default arguments, report formatting and parents.
 * World classification, player lookup, time and notification output are controlled. */
public final class ReachabilityProbe {
    static final String U="me/octo/client/utils/",P=U+"player/pathfinder/",MC="net/minecraft/";
    static final String G=P+"IlIllIIllIIIlllIlIIlIlIIIIIIlIIlIIlllIIIlIllIllllIlIIlIIlllIIIllIllIllIIlIIIlllllIllI", H=G+"$IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI",N=G+"$IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll",BOX=G+"$llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll",DIR=G+"$IIlllIlIIIlllllllIIlllllIIIlIIllIIlllIlllllIIlIllllIIlllIIllllIIlIlIllllIllIlllllIlll";
    static final String PRIMARY=P+"IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI", FLAGS=PRIMARY+"$llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll",PACK=U+"IIllIIIIllIlIIIlIIIIlIIlIIllIlIIlIIlIlIlIlIIIIlllIIIIlIllllIlIllIIIIIIlllIlllIIIIllII",COORD=U+"llIIlIllllIllllIlIIIlllIllllIlllIlIllIIIIlIlIlllIIIllIIlllIIllllIlllIIIllIlIIIIIIIlll";
    static final String BP="L"+MC+"core/BlockPos;",L="Ljava/util/List;",SELF="L"+G+";",D="ZILjava/lang/Object;)";
    static final String LOADER=U+"lllIlIIllIlIIIIIllllIllIlllllIlIIIIIIlIlIllIIlIIlllIllIlllllIIIIIIlIIIIIlIllllIlllIll", SINGLE="IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI";
    static final String COST="IIllllIllIlIIIIIllIIllIlllIIlIIIIlIllIIlllllIIlllIIIllIlllIIlIlIIlIIlIIIlIIlllIlIIIII",CLOSED="IIIllIllIllllIIlIIIIIIIlIlIIllIIlIlIIlIIlIllIllIIIlIIllIIlllIlIlllIlllIlIlIlIllIIIIII",PARENT="lIIIIlllllIlIllIllllllllllllIIllIllIIlllllIlIIIlIlIIIIIIlIIllIIIIIlIIIllIIIIlIIlIIlII",LINKS="IlllllIllIlIIlIllllIlIlIIlIIllIlIIlIIllIlllllllllIlIIlIIlIlIlIIIllIlIllllIIIlIIlllIIl",ENABLED="IlllIIllIlIllIIllIIIIlIlIllIlIIlllIIIIlIIIIIIIIIIlIlIIlllIllIlIlIlIllIIllIIlIIlIllllI",QUEUE="IIllIlIlIIIIIIIIIlIlIlIIllllIIlllIlllIlIIIlIllIIIIIlllIIIlllIIIIllIlIlllIlIIllIIIlIlI";
    static final Set<String> methods=Set.of(
        "<init>()V","<clinit>()V","a("+BP+BP+"Z)Z","b("+BP+BP+"Z)"+L,
        "a("+BP+"Z)Z","b("+BP+"Z)"+L,"a("+SELF+BP+D+"Z","b("+SELF+BP+D+L,
        "a("+SELF+BP+BP+D+"Z","b("+SELF+BP+BP+D+L,"b(JJ)D","a(JJ)"+L,"a(L"+N+";JZ)V",
        "b(J)Z","c(J)Z","b(Z)V");
    static final Map<String,Class<?>> BOUNDARIES=Map.of(
        LOADER,Environment.class,PRIMARY,Primary.class,U+"player/IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI",Messages.class,
        MC+"client/Minecraft",Client.class,MC+"client/player/LocalPlayer",Player.class,
        MC+"world/entity/Entity",Entity.class);
    static void check(boolean pass,String why){if(!pass)throw new AssertionError(why);}
    static long key(int i,int j,int k){return ((i&0x3ffffffL)<<38)|((j&4095L)<<26)|(k&0x3ffffffL);}
    static long key(BlockPos p){return key(p.getX(),p.getY(),p.getZ());}
    static final class Loader extends ClassLoader {
        final Map<String,byte[]> definitions=new HashMap<>();
        Loader(Path path)throws Exception{
            super(ReachabilityProbe.class.getClassLoader());
            try(JarFile jar=new JarFile(path.toFile())){
                for(String name:List.of(G,H,N,BOX,BOX+"$IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI",DIR,FLAGS,FLAGS+"$IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll",PACK,COORD,COORD+"$llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll")){
                    try(InputStream in=jar.getInputStream(Objects.requireNonNull(jar.getEntry(name+".class"),name))){
                        byte[] original=in.readAllBytes();
                        definitions.put(name.replace('/','.'),name.equals(G)||name.equals(PACK)?lift(name,original):original);
                    }
                }
            }
        }
        @Override protected Class<?> findClass(String name)throws ClassNotFoundException{
            var bytes=definitions.get(name);
            if(bytes==null)throw new ClassNotFoundException(name);
            return defineClass(name,bytes,0,bytes.length);
        }
        Class<?> type(String key)throws Exception{
            Class<?> c=Class.forName(key.replace('/','.'),true,this);
            check(c.getClassLoader()==this,"unexpected parent "+key);
            return c;
        }
        static byte[] lift(String name,byte[] bytes){
            ClassNode input=new ClassNode();
            new ClassReader(bytes).accept(input,ClassReader.SKIP_DEBUG);
            check(input.name.equals(name),"class mismatch");
            if(name.equals(G)){
                Set<String> wanted=new HashSet<>(methods);
                input.methods.removeIf(m->!wanted.remove(m.name+m.desc));
                check(wanted.isEmpty(),"missing "+wanted);
                for(MethodNode m:input.methods)for(var ins:m.instructions)
                    if(ins instanceof MethodInsnNode call && call.owner.equals("java/lang/System") && call.name.equals("nanoTime"))
                        call.owner="ReachabilityProbe";
            }
            ClassWriter out=new ClassWriter(0);
            input.accept(new ClassRemapper(out,new Remapper(ASM9){
                @Override public String map(String key){
                    Class<?> substitute=BOUNDARIES.get(key);
                    return substitute==null?key:org.objectweb.asm.Type.getInternalName(substitute);
                }
            }));
            return out.toByteArray();
        }
    }
    public static class Entity {}
    public static class Player extends Entity {}
    public static class Client {public final Player player=new Player();}
    static final Client client=new Client();
    public static class Primary {
        public static final Primary IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI=new Primary();
        public boolean k(){active.events.add("ready");return active.ready;}
        public BlockPos a(Entity player){
            check(player==client.player,"actor");active.events.add("player");return active.start;
        }
    }
    public static class Environment {
        public Client a(){active.events.add("client");return client;}
        public byte d(long code){
            World w=active;w.reads++;w.order=31*w.order+code;
            if(w.reads>8_000_000)throw new AssertionError("unexpected terrain loop");
            if(w.fail==w.reads)throw w.injected;
            if(w.straight){
                int x=(int)(code>>38);
                return (byte)(x>=0&&x<=20003&&code==key(x,64,0)?1:0);
            }
            return w.terrain.get(code);
        }
    }
    public static class Messages {
        public static void c(String text){
            active.events.add("message="+text);
            if(active.fail<0 && active.fail==--active.messages)throw active.injected;
        }
    }
    public static long nanoTime(){active.events.add("clock");return 1_000_000L*++active.ticks;}
    static class TrackedParents extends Long2LongOpenHashMap {
        int reads;
        long order;
        @Override public long get(long code){
            if(++reads>30000)throw new AssertionError("predecessor loop");
            order=31*order+code;return super.get(code);
        }
    }
    static class World {
        final List<String> events=new ArrayList<>();
        final Long2ByteOpenHashMap terrain=new Long2ByteOpenHashMap();
        final HashMap<Long,List<Long>> links=new HashMap<>();
        final RuntimeException injected=new IllegalStateException("boundary");
        int reads,ticks,fail,messages;
        long order;
        BlockPos start=new BlockPos(41,127,41),goal=new BlockPos(51,161,59);
        boolean ready=true,enabled=true,straight;
        void put(BlockPos p,int type){terrain.put(key(p),(byte)type);}
        void linked(){put(start,1);put(goal,1);links.put(key(start),List.of(key(goal)));}
    }
    static World active;

    static Method method(Class<?> c,String name,Class<?>... args)throws Exception{
        Method m=c.getDeclaredMethod(name,args);m.setAccessible(true);return m;
    }
    record Snapshot(String value,List<String> events,long order,int reads,long parentOrder,int parentReads,
                    int closed,int costs,int parents,double goalCost,long predecessor,boolean queued){}
    static class Engine {
        final Class<?> c;
        final Object self;
        final Map<String,Field> fields=new HashMap<>();
        final Method[][][] request=new Method[2][2][2];
        final Method state,trace,clearBody,clearHead,peek;
        final Long2DoubleOpenHashMap costs;
        final LongOpenHashSet closed;
        final TrackedParents parents=new TrackedParents();
        final Object queue;
        Object field(String label)throws Exception{return fields.get(label).get(null);}
        void set(String label,Object value)throws Exception{fields.get(label).set(null,value);}
        Engine(Path archive)throws Exception{
            Loader loader=new Loader(archive);
            c=loader.type(G);
            for(var f:c.getDeclaredFields()){f.setAccessible(true);fields.put(f.getName(),f);}
            self=field(SINGLE);
            for(int route=0;route<2;route++){
                String name=route==0?"a":"b";
                request[route][0][0]=method(c,name,BlockPos.class,BlockPos.class,boolean.class);
                request[route][0][1]=method(c,name,c,BlockPos.class,BlockPos.class,boolean.class,int.class,Object.class);
                request[route][1][0]=method(c,name,BlockPos.class,boolean.class);
                request[route][1][1]=method(c,name,c,BlockPos.class,boolean.class,int.class,Object.class);
            }
            var flag=loader.type(FLAGS);
            state=method(flag,"b",int.class);
            check(method(flag,"j").invoke(null).equals(0)&&method(flag,"k").invoke(null).equals(111),"initial guard");
            Class<?> pack=loader.type(PACK);
            Object codec=pack.getField(SINGLE).get(null);
            check(method(pack,"c",long.class).invoke(codec,key(2,-1,-20)).equals(-1)
                && method(pack,"d",long.class).invoke(codec,key(2,-1,-20)).equals(-20),"coordinate signs");
            trace=method(c,"a",long.class,long.class);
            clearBody=method(c,"b",long.class);clearHead=method(c,"c",long.class);
            costs=(Long2DoubleOpenHashMap)field(COST);closed=(LongOpenHashSet)field(CLOSED);
            parents.defaultReturnValue(((Long2LongOpenHashMap)field(PARENT)).defaultReturnValue());
            check(parents.defaultReturnValue()==-1L && costs.defaultReturnValue()==Double.POSITIVE_INFINITY,"cost defaults");
            set(PARENT,parents);
            queue=field(QUEUE);peek=method(loader.type(H),"c");
        }
        void init(World w,int mode)throws Exception{
            active=w;
            state.invoke(null,mode);
            set(ENABLED,w.enabled);set(LINKS,w.links);
            parents.reads=0;parents.order=0;
        }
        Snapshot run(World w,int route,int player,int bridge,boolean report,int mask,int mode)throws Exception {
            init(w,mode);
            costs.clear();parents.clear();closed.clear();
            method(queue.getClass(),"b").invoke(queue);
            String value;
            try {
                Method m=request[route][player][bridge];
                Object output=bridge==0
                    ? (player==0?m.invoke(self,w.start,w.goal,report):m.invoke(self,w.goal,report))
                    : (player==0?m.invoke(null,self,w.start,w.goal,report,mask,null):m.invoke(null,self,w.goal,report,mask,null));
                value=output==null?"null":output.getClass().getName()+"="+output;
            } catch(InvocationTargetException ex){
                if(ex.getCause()==w.injected)value="propagated";
                else if((w.start==null||w.goal==null)&&ex.getCause() instanceof NullPointerException)value="null-input";
                else throw ex;
            }
            long target=w.goal==null?0:key(w.goal);
            long order=parents.order;int reads=parents.reads;
            return new Snapshot(value,w.events,w.order,w.reads,order,reads,closed.size(),costs.size(),parents.size(),
                    costs.get(target),parents.get(target),(boolean)peek.invoke(queue));
        }
    }
    static World make(int pattern){
        World w=new World();
        switch(pattern){
            case 0 -> w.linked();
            case 1 -> {w.start=new BlockPos(-4,76,-1);w.goal=new BlockPos(-25,71,-13);w.linked();}
            case 2 -> {w.goal=w.start;w.linked();}
            case 3 -> {w.enabled=false;w.linked();}
            case 4 -> {w.ready=false;w.linked();}
            case 5 -> {w.put(w.start,1);w.put(w.goal,1);}
            case 6 -> {w.start=null;}
            case 7 -> {w.goal=null;}
            case 8 -> {w.start=new BlockPos(0,0,0);w.goal=new BlockPos(1,-1,0);w.put(w.start,1);w.put(w.goal,1);}
            case 9 -> {w.goal=w.start.offset(1,1,0);w.put(w.start,2);w.put(w.goal,1);}
            case 10 -> {w.goal=w.start.offset(1,0,0);w.put(w.start,1);w.put(w.goal,1);}
            case 11 -> {w.start=new BlockPos(0,64,0);w.goal=new BlockPos(20003,64,0);w.straight=true;}
            case 12 -> {w.goal=w.start.offset(3,0,0);w.linked();for(int i=1;i<=2;i++)w.put(w.start.offset(i,0,0),1);}
            case 13 -> {w.linked();w.links.put(key(w.start),List.of(key(w.start),key(w.goal),key(w.goal)));}
            case 14 -> {w.linked();w.links.put(key(w.start),List.of());}
            default -> throw new AssertionError("pattern "+pattern);
        }
        return w;
    }

    static World randomMap(int seed){
        var random=new SplittableRandom(seed);
        World w=new World();
        int base=seed%2==0?0:-29;
        w.start=new BlockPos(-4,base,-2);
        w.goal=new BlockPos(4,base,2);
        for(int x=-5;x<=5;x++)for(int z=-3;z<=3;z++){
            if(random.nextInt(6)==0)continue;
            w.put(new BlockPos(x,base+random.nextInt(-1,2),z),random.nextInt(1,16));
            if(random.nextInt(8)==0)w.put(new BlockPos(x,base+3,z),3);
        }
        w.put(w.start,1);w.put(w.goal,1);
        if(seed%4==0)w.links.put(key(w.start),List.of(key(w.goal)));
        if(seed%5==0)w.links.put(key(w.start),List.of(key(0,base,2),key(3,base,-1)));
        return w;
    }
    static String control(Engine e,int mode,int type)throws Exception{
        var w=new World();
        e.init(w,mode);
        long p=key(-1,-3,-33);
        w.terrain.put(p,(byte)type);
        Object body=e.clearBody.invoke(e.self,p),head=e.clearHead.invoke(e.self,p);
        return body+"/"+head+"/"+w.reads+"/"+w.order;
    }
    static String chain(Engine e,int n,int missing,int mode)throws Exception{
        World w=new World();e.init(w,mode);
        e.parents.clear();
        long start=key(1,0,0),last=start;
        for(int i=1;i<n;i++){
            long next=key(1+i,-i,-i-1);
            if(i!=missing)e.parents.put(next,last);
            last=next;
        }
        Object out=e.trace.invoke(e.self,start,last);
        return out.getClass().getName()+"/"+out+"/"+e.parents.order+"/"+e.parents.reads;
    }
    static String edge(Engine e,int mode,int map,int status,boolean track)throws Exception {
        World w=make(map);
        e.init(w,mode);
        e.costs.clear();e.parents.clear();e.closed.clear();
        Class<?> heap=e.queue.getClass();
        method(heap,"b").invoke(e.queue);
        Class<?> node=Class.forName(N.replace('/','.'),true,e.c.getClassLoader());
        var ctor=node.getConstructor(long.class,byte.class,double.class,double.class);
        var position=method(node,"a");var price=method(node,"c");var height=method(node,"e");
        long start=key(w.start),target=key(w.goal);
        var from=ctor.newInstance(start,(byte)1,0.0,1.0);
        method(node,"b",double.class).invoke(from,w.start.getY()+1.0);
        switch(status){
            case 1 -> e.closed.add(target);
            case 2 -> e.costs.put(target,5.0);
            case 3 -> {
                e.costs.put(target,12.0);
                method(heap,"a",node).invoke(e.queue,ctor.newInstance(target,(byte)1,12.0,4.0));
            }
            case 4 -> {e.closed.add(start);w.links.put(start,List.of(start,target));}
            case 5 -> {e.closed.add(target);w.links.put(start,List.of(target));}
            case 6 -> w.links.put(start,List.of(target,target,start));
            case 7 -> w.links.clear();
            case 8 -> w.links.put(start,List.of());
            case 9 -> w.links.put(start,Collections.singletonList(null));
            case 10 -> {w.links.clear();e.costs.put(target,1.1);}
        }
        String failure="";
        try {
            method(e.c,"a",node,long.class,boolean.class).invoke(e.self,from,target,track);
        } catch(InvocationTargetException ex) {
            if(mode!=0 && ex.getCause() instanceof NoSuchElementException)failure="exhausted";
            else if(status==9 && ex.getCause() instanceof NullPointerException)failure="null-link";
            else throw ex;
        }
        var nodes=new ArrayList<String>();
        // Heap.c() flips its interpretation for the alternate guard. Observe without popping.
        var lists=Arrays.stream(heap.getDeclaredFields()).filter(f->f.getType()==ArrayList.class).toList();
        check(lists.size()==1,"queue storage");
        Field storage=lists.getFirst();storage.setAccessible(true);
        for(Object n:(List<?>)storage.get(e.queue)){
            nodes.add(position.invoke(n)+"/"+price.invoke(n)+"/"+height.invoke(n));
        }
        if(mode==0 && (map==0 || map==1) && status==0) {
            String exact=target+"/5.0/"+(w.goal.getY()+1.0);
            check(nodes.equals(List.of(exact)),"unexpected height or cost "+nodes);
            check(e.parents.get(target)==(track?start:-1L),"tracking mismatch");
        }
        return nodes+"/"+failure+"/"+e.parents.get(target)+"/"+e.costs.get(target)+"/"+w.order+"/"+w.reads;
    }
    public record Trace(int cases,String sha256,int searches,int messages,int links,int propagated){}
    @FunctionalInterface interface Trial {String run(Engine e)throws Exception;}
    static class Checks {
        final MessageDigest digest=MessageDigest.getInstance("SHA-256");
        final Engine ref,actual;
        final Map<String,Integer> differences=new TreeMap<>();
        int cases,searches,messages,links,propagated;
        Checks(Path first,Path second)throws Exception{ref=new Engine(first);actual=second==null?null:new Engine(second);}
        void mismatch(String group,String label,String expected,String observed){
            if(differences.merge(group,1,Integer::sum)==1)
                System.out.println("first "+group+"/"+label+" expected="+trim(expected)+" candidate="+trim(observed));
        }
        static String trim(String text){return text.substring(0,Math.min(290,text.length()));}
        void test(String group,String label,Trial t)throws Exception{
            String result=t.run(ref);
            digest.update((group+"\t"+label+"\t"+result+"\n").getBytes(StandardCharsets.UTF_8));
            cases++;
            if(actual==null)return;
            String other;
            try {other=t.run(actual);}
            catch(InvocationTargetException failed){
                if(failed.getCause() instanceof ClassCastException && (group.equals("search") || group.equals("edge"))){
                    mismatch("bad-cast",label,result,failed.getCause().getClass().getName());return;
                }
                if(failed.getCause() instanceof AssertionError err && group.equals("chain") && "predecessor loop".equals(err.getMessage())){
                    mismatch("parent-loop",label,result,err.getMessage());return;
                }
                throw failed;
            }
            if(!result.equals(other))mismatch(group,label,result,other);
        }
        void search(int pattern,int route,int actor,int bridge,boolean report,int mask,int mode,int failure)throws Exception{
            String label=pattern+"/"+route+"/"+actor+"/"+bridge+"/"+report+"/"+mask+"/"+mode+"/"+failure;
            test("search",label,e->{
                World w=pattern>=100?randomMap(pattern-100):make(pattern);
                w.fail=failure;
                Snapshot v=e.run(w,route,actor,bridge,report,mask,mode);
                if(e==ref){
                    searches++;
                    for(String event:v.events())if(event.startsWith("message="))messages++;
                    if(v.value.equals("propagated"))propagated++;
                    if(mode==0 && failure==0 && bridge==0 && pattern<=1){
                        links++;
                        check(v.goalCost==5 && v.closed==1,"configured edge was not walked");
                        check(route==0?v.value.endsWith("=true"):v.predecessor==key(w.start),"special edge parent");
                        check(v.events.contains("message=RESULT: SUCCESS")==report,"success toggle");
                    }
                    if(pattern==11 && mode==0 && failure==0){
                        check(v.closed==20001 && v.goalCost==Double.POSITIVE_INFINITY,"visited limit");
                        check(v.events.contains("message=RESULT: FAIL")==report,"limit toggle");
                    }
                }
                return v.toString();
            });
        }
        Trace all()throws Exception{
            for(int mode:new int[]{0,1,-17})for(int map:new int[]{0,1,3,5,8,10,12,13})
                for(int status=0;status<=10;status++)for(boolean track:new boolean[]{false,true}){
                    int state=status;
                    test("edge",mode+"/"+map+"/"+state+"/"+track,e->edge(e,mode,map,state,track));
                }
            for(int path=0;path<2;path++)for(boolean report:new boolean[]{false,true}){
                for(int pattern:new int[]{0,1,2,3,4,5,6,7,8,9,10,12,13,14})for(int player=0;player<2;player++){
                    search(pattern,path,player,0,report,0,0,0);
                    for(int mask:new int[]{0,1,2,3,4,6,7,-1})search(pattern,path,player,1,report,mask,0,0);
                }
                search(11,path,0,0,report,0,0,0);
                for(int pattern:new int[]{0,3,5,8,10})for(int fail:new int[]{1,2,17,-1,-2})
                    search(pattern,path,0,0,report,0,0,fail);
                for(int alt:new int[]{1,-17})for(int mask:new int[]{0,2,4,6,-1})for(int player=0;player<2;player++)
                    for(int pattern:new int[]{0,2,4,5})search(pattern,path,player,1,report,mask,alt,0);
            }
            for(int i=0;i<384;i++)for(int path=0;path<2;path++)search(100+i,path,i%2,0,i%3==0,0,0,0);
            for(int mode:new int[]{0,1,-17})for(int code=-128;code<=127;code++){
                int value=code;
                test("clearance",mode+"/"+code,e->control(e,mode,value));
            }
            for(int mode:new int[]{0,1,-17})for(int n:new int[]{1,2,3,7,15,33})
                for(int missing=-1;missing<n;missing++){
                    int gap=missing;test("chain",mode+"/"+n+"/"+gap,e->chain(e,n,gap,mode));
                }
            var t=new Trace(cases,HexFormat.of().formatHex(digest.digest()),searches,messages,links,propagated);
            System.out.println(t+" differences="+differences);
            if(!differences.isEmpty())throw new AssertionError("WALK search mismatches "+differences);
            return t;
        }
    }
    public static Trace compare(Path a,Path b)throws Exception{return new Checks(a,b).all();}
    public static void main(String[] args)throws Exception{
        Trace t=compare(Path.of(args[0]),Path.of(args[1]));
        System.out.println("PASS "+t.cases()+" WALK search checks");
    }
}
