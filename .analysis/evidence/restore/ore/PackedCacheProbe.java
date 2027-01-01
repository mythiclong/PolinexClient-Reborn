import java.io.*;
import java.lang.reflect.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.security.MessageDigest;
import java.util.*;
import java.util.concurrent.*;
import java.util.jar.JarFile;
import it.unimi.dsi.fastutil.longs.Long2ByteOpenHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import net.minecraft.core.BlockPos;
import org.objectweb.asm.*;
import org.objectweb.asm.commons.ClassRemapper;
import org.objectweb.asm.commons.Remapper;
import org.objectweb.asm.tree.*;
import static org.objectweb.asm.Opcodes.*;

/** Real region event, queued callback, link conversion, cache validator, file
 * mapping and recovery. Observe singleton reads and closeFinally in an isolated
 * loader. Files live under a fresh directory in the test working directory. */
public final class PackedCacheProbe extends ClassLoader {
    static final String SELF="PackedCacheProbe",GRID="me/octo/client/utils/player/pathfinder/IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI",POS="me/octo/client/utils/IIllIIIIllIlIIIlIIIIlIIlIIllIlIIlIIlIlIlIlIIIIlllIIIIlIllllIlIllIIIIIIlllIlllIIIIllII",BOUNDS="me/octo/client/utils/player/pathfinder/IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI$llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll";
    static final PrintStream OUT=System.out;
    static final Map<String,String> FIELDS=Map.of(
        "IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI","INSTANCE","lIllllIlllIIllIllllllIIIIIIIIIIllIIlllIIIlllIIlIIIIllIIllIIllIIllIIIIlllIIIlIlllIlIlI","ready","lIlIllIlIlIIlIllIlllllIlIllIlIIllIlIIIIlllIIIIlIIIIIlllIIIlIIIIlIIIIllllllIIIIllIIllI","terrain","IIlIllIIlllllIlIlllllllIllllIIlIIIllIIllIIllIlIIIllllIIIlllIllIIIIlIlIIIllIllllIlIlll","region","IlllllIllIlIIlIllllIlIlIIlIIllIlIIlIIllIlllllllllIlIIlIIlIlIlIIIllIlIllllIIIlIIlllIIl","time",
        "llllIIlIIIIlIIllIIIIIllIlIlIllIlIllllIlllIIlIllIIlIIIIllllllIllllIIllIIlIIlIlllIlllll","links","llIlIIllIIllIIlIIlIlIlIIlIlllIlIlIIIIllIlllIlIllIIlIIIIIIIlIIllllIIIIlIIllIlIIIIIllll","ether");
    static final Map<String,Class<?>> REPLACE=Map.ofEntries(
        Map.entry("me/octo/client/utils/IIlllIllIIllIIllIlIIlIlIlIlllllllIllIllIIIIllllIlIIIIIIlIllIIlllIlIlIIIIllllIlllllIIl",Regions.class),Map.entry("me/octo/client/IIIIIIIIlIIIIIlIlllIllllIllllIlIlllIIllIIlllIIIlIIIlllIlIlIlIIlllIIlllIIIIIlIIIlIIllI",Region.class),Map.entry("me/octo/client/llIllIIllIlIlIIIIllllIlIIIlIllllIlIIIIIIlIllIIIIIllIIlllIIlIlIlIIlllIIIIIIIllIIllIIIl",Root.class),
        Map.entry("me/octo/client/IIIllIlIIllIIlIlllIIIIlllllIllIlIIIIlIIIlIlIIIlIllIllIIlIIllIIIIllIIlIllIlIIllIllIIll",Folder.class),Map.entry("me/octo/client/IIIllIlIIllIIlIlllIIIIlllllIllIlIIIIlIIIlIlIIIlIllIllIIlIIllIIIIllIIlIllIlIIllIllIIll$IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI",Directory.class),Map.entry("me/octo/client/utils/player/pathfinder/IllIIlIIIIlIIIlIlIlllllIIIIlllllIlIllIllIIllIIlllIllllIIIlIIIllIIlIIIIllIlIlIIIlllIll",Library.class),
        Map.entry("me/octo/client/utils/player/IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI",Chat.class),Map.entry("me/octo/client/utils/IIIlIIIIlIlIIllIIIIIlIlllIIIIlllIllllIllllIllllIIllllIlIIIlIlIIIIIIlllIIIlllIllIIIlII",Scheduler.class),Map.entry("me/octo/client/utils/player/pathfinder/IlIllIIllIIIlllIlIIlIlIIIIIIlIIlIIlllIIIlIllIllllIlIIlIIlllIIIllIllIllIIlIIIlllllIllI",Mirror.class),
        Map.entry("me/octo/client/utils/player/IlIllIIllIIIlllIlIIlIlIIIIIIlIIlIIlllIIIlIllIllllIlIIlIIlllIIIllIllIllIIlIIIlllllIllI",Hotbar.class),Map.entry("me/octo/client/utils/player/IlIllIIllIIIlllIlIIlIlIIIIIIlIIlIIlllIIIlIllIllllIlIIlIIlllIIIllIllIllIIlIIIlllllIllI$llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll",Item.class),Map.entry("me/octo/client/events/impl/llIlIIIIlIlllIIllllIIllIllIIIlIIIIIIIlIIIllIIllIllllllllllIllIIIllIlIlIlIlIIlIIIllIII",Event.class),
        Map.entry("net/minecraft/client/Minecraft",Game.class),Map.entry("net/minecraft/client/player/LocalPlayer",Player.class));
    static final Remapper BIND=new Remapper(ASM9){
        @Override public String map(String owner){
            Class<?> replacement=REPLACE.get(owner);
            return replacement==null?owner:org.objectweb.asm.Type.getInternalName(replacement);
        }
        @Override public String mapFieldName(String owner,String field,String desc){
            if(owner.equals(GRID))return FIELDS.getOrDefault(field,field);
            if(owner.equals("me/octo/client/IIIIIIIIlIIIIIlIlllIllllIllllIlIlllIIllIIlllIIIlIIIlllIlIlIlIIlllIIlllIIIIIlIIIlIIllI"))return switch(field){
                case "IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl"->"EMPTY";case "llIlIIlIlIIllIlIIIlIIlIlIIIlIlIIIIIIIIIllllIlIllIIlIIlIllIIIIIIlIlIllIIIllIlllllIlllI"->"ALIAS";case "llllllIIIlIlIIIllllIIIIllIIlIlIlIIIlIIlIlIIIlllIlIllIlllIIllIlIIIIIllIlIlIlIlllllllIl"->"SHARED";
                default->throw new AssertionError(field);
            };
            if(owner.equals("me/octo/client/IIIllIlIIllIIlIlllIIIIlllllIllIlIIIIlIIIlIlIIIlIllIllIIlIIllIIIIllIIlIllIlIIllIllIIll")&&field.equals("lllIlIIIIIllIIIIlllIlllIIIlllIllllIIIlIIlIlIIlllIIIIIlIllIlIlIlllIlIIlllIIlIlIIlllIlI"))return "FOLDER";
            if(owner.equals(POS)&&field.equals("IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI"))return "INSTANCE";
            if(REPLACE.containsKey(owner)&&Set.of("IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI","IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl").contains(field))return "INSTANCE";
            return field;
        }
    };
    static void check(boolean yes,Object info){if(!yes)throw new AssertionError(info);}
    static final class Failure extends Error {}
    static final Failure FAIL=new Failure();
    static final class MissingItem extends RuntimeException {}
    public enum Region {EMPTY,ALIAS,SHARED,OTHER}
    public static class Event {}
    public static class Item {}
    public static class Player {}
    public static class Game {public Player player;}
    static class Sample {
        Region current=Region.OTHER,previous=Region.EMPTY,file=Region.OTHER;
        byte[] bytes;
        int guard,first,second;
        boolean event,ready=true,repeat,noPlayer,item=true,disappear,wrongIndex,repeatAfter,invalid;
        boolean returnsNull,failSubmit,failNotice,failItem,failMirror,failLinks,failStore,failClear;
        boolean failItemError,wrongLinks,aliasCollision,linkMissing;
        Sample(byte[] data){bytes=data;}
    }
    static final class MapData extends Long2ByteOpenHashMap{
        @Override public void clear(){
            mark("clear");if(sample.failClear)throw FAIL;super.clear();
        }
        @Override public void ensureCapacity(int n){
            mark("capacity:"+n);if(sample.failStore)throw FAIL;super.ensureCapacity(n);
        }
        @Override public Byte put(Long key,Byte value){
            mark("store:"+key+"/"+value);return super.put(key,value);
        }
    }
    static class State {
        final Path root,file;
        final Game game=new Game();
        final MapData map=new MapData();
        final List<String> log=new ArrayList<>();
        final List<Function0<Unit>> tasks=new ArrayList<>();
        final HashMap<Region,Object> index=new HashMap<>();
        final HashMap<BlockPos,List<BlockPos>> links=new LinkedHashMap<>();
        final ByteArrayOutputStream warnings=new ByteArrayOutputStream();
        final PrintStream err=new PrintStream(warnings,true,StandardCharsets.UTF_8);
        long now=1000;
        int reads;
        HashMap<?,?> mirror;
        String error="ok";
        State(Path dir,Sample s)throws Exception{
            root=dir;
            file=Files.createDirectories(dir.resolve("data")).resolve(s.file.name()+".dat");
            if(s.bytes!=null)Files.write(file,s.bytes,StandardOpenOption.CREATE_NEW);
            if(!s.noPlayer)game.player=new Player();
            map.put(123L,(byte)88);
            var start=new BlockPos(-19,-2,3);
            var dest=new BlockPos(4,5,-8);
            var positions=new ArrayList<BlockPos>();positions.add(dest);positions.add(s.wrongLinks?null:dest);
            links.put(start,positions);links.put(dest,List.of());
            if(s.aliasCollision)links.put(start.offset(0,4096,0),List.of(start));
            if(!s.linkMissing)index.put(s.file,s.wrongIndex?new Object():links);
        }
    }
    static Sample sample;
    static State state;
    static void mark(String key){state.log.add(key);}
    public static class Regions {
        public static final Regions INSTANCE=new Regions();
        public Region g(){
            int i=state.reads++;
            Region r=(i==0&&sample.first==1)||(i==1&&sample.second==1)?Region.EMPTY:sample.current;
            mark("region:"+r);return r;
        }
    }
    public static class Root {
        public static final Root INSTANCE=new Root();
        public String a(){mark("root");return state.root.toString();}
    }
    public static class Folder {public static final Directory FOLDER=new Directory();}
    public static class Directory {public String a(){mark("folder");return "data";}}
    public static class Library {
        public static HashMap<Region,Object> a(){mark("index");return state.index;}
    }
    public static class Mirror {
        public static final Mirror INSTANCE=new Mirror();
        public void a(Long2ByteOpenHashMap map){
            check(map==state.map,"terrain identity");mark("attach:"+map.size());
            if(sample.failMirror)throw FAIL;
        }
        public void a(HashMap<?,?> map){
            state.mirror=map;mark("links:"+map.size());if(sample.failLinks)throw FAIL;
        }
        public void a(boolean enabled){mark("ether:"+enabled);}
    }
    public static class Hotbar {
        public static final Hotbar INSTANCE=new Hotbar();
        public Item n(){mark("item");if(sample.failItem)throw new MissingItem();if(sample.failItemError)throw FAIL;
            return sample.item?new Item():null;}
    }
    public static class Scheduler {
        public static final Scheduler INSTANCE=new Scheduler();
        public Future<?> a(Function0<Unit> callback){
            mark("submit");if(sample.failSubmit)throw FAIL;
            state.tasks.add(callback);
            return CompletableFuture.completedFuture(null);
        }
    }
    public static class Chat {
        public static void d(String s){mark("notice:"+s);if(sample.failNotice)throw FAIL;}
    }
    public static long time(){long at=state.now;state.now+=23;mark("clock:"+at);return at;}
    public static Game game(){mark("game");return state.game;}
    public static PrintStream warning(){return state.err;}
    public static void singleton(){mark("instance");}
    public static void beforeOpen()throws Exception{
        mark("open");
        if(sample.disappear){
            check(state.file.getParent().getParent().equals(state.root),"fixture boundary");
            Files.delete(state.file);
        }
    }
    public static void finish(Closeable resource,Throwable problem){
        mark("close:"+(resource==null?"none":"channel")+"/"+(problem==null?"ok":"failure"));
        kotlin.io.CloseableKt.closeFinally(resource,problem);
    }
    static MethodInsnNode observation(String name,String desc){return new MethodInsnNode(INVOKESTATIC,SELF,name,desc,false);}
    static void instrument(MethodNode m){
        for(var i:m.instructions.toArray()){
            if(i instanceof FieldInsnNode f&&f.getOpcode()==GETSTATIC){
                if(f.owner.equals(GRID)&&f.name.equals("IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI"))m.instructions.insertBefore(f,observation("singleton","()V"));
                if(f.owner.equals("java/lang/System")&&f.name.equals("err"))
                    m.instructions.set(f,observation("warning","()Ljava/io/PrintStream;"));
            }
            if(i instanceof TypeInsnNode t&&t.getOpcode()==NEW&&t.desc.equals("java/io/RandomAccessFile"))
                m.instructions.insertBefore(t,observation("beforeOpen","()V"));
            if(i instanceof MethodInsnNode call&&call.getOpcode()==INVOKESTATIC){
                if(call.owner.equals("java/lang/System")&&call.name.equals("currentTimeMillis"))
                    m.instructions.set(i,observation("time",call.desc));
                if(call.owner.equals("kotlin/io/CloseableKt")&&call.name.equals("closeFinally"))
                    m.instructions.set(i,observation("finish",call.desc));
            }
        }
    }
    static MethodNode method(ClassNode source,String spec){
        int i=spec.indexOf('(');return SnowRouteProbe.require(source,spec.substring(0,i),spec.substring(i));
    }
    Class<?> define(ClassNode node){
        var writer=new ClassWriter(ClassWriter.COMPUTE_MAXS);
        node.accept(new ClassRemapper(writer,BIND));byte[] data=writer.toByteArray();
        return defineClass(node.name.replace('/','.'),data,0,data.length);
    }
    final Object subject;
    final Method load,event,guard,valid,links;
    final Map<String,Field> fields=new HashMap<>();
    static Method member(Class<?> type,String name,Class<?>...args)throws Exception{
        Method m=type.getDeclaredMethod(name,args);m.setAccessible(true);return m;
    }
    PackedCacheProbe(Path path)throws Exception{
        super(PackedCacheProbe.class.getClassLoader());
        try(var jar=new JarFile(path.toFile())){
            var bounds=define(SnowRouteProbe.body(jar,BOUNDS,Set.of("IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll"),"k","()I","j","()I","b","(I)V"));
            guard=member(bounds,"b",int.class);
            var pack=define(SnowRouteProbe.body(jar,POS,Set.of("IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI","c"),"a","(III)J","a","(Lnet/minecraft/core/BlockPos;)J"));
            pack.getField("INSTANCE").set(null,pack.getConstructor().newInstance());
            pack.getField("c").set(null,"pos");
            var src=SnowRouteProbe.read(jar,GRID);var c=SnowRouteProbe.base(src,FIELDS.keySet());
            var methods=new LinkedHashSet<>(List.of("a(Lme/octo/client/events/impl/llIlIIIIlIlllIIllllIIllIllIIIlIIIIIIIlIIIllIIllIllllllllllIllIIIllIlIlIlIlIIlIIIllIII;)V","n()Lkotlin/Unit;","polinex$loadPathfinderCacheOriginal()Lkotlin/Unit;","polinex$validPathfinderCache(Ljava/io/File;)Z","polinex$invalidatePathfinderCache(Ljava/io/File;)Lkotlin/Unit;",
                "polinex$recoverPathfinderLoadFailure(Ljava/lang/Throwable;)Lkotlin/Unit;","a(Ljava/util/HashMap;)V","a(Ljava/lang/Throwable;)Ljava/lang/Throwable;"));
            int targets=0;
            for(var ins:method(src,"a(Lme/octo/client/events/impl/llIlIIIIlIlllIIllllIIllIllIIIlIIIIIIIlIIIllIIllIllllllllllIllIIIllIlIlIlIlIIlIIIllIII;)V").instructions)if(ins instanceof InvokeDynamicInsnNode dyn)
                for(Object arg:dyn.bsmArgs)if(arg instanceof Handle h&&h.getOwner().equals(GRID)){
                    check(h.getTag()==H_INVOKESTATIC&&h.getDesc().equals("()Lkotlin/Unit;"),h);
                    methods.add(h.getName()+h.getDesc());targets++;
                }
            check(targets==1,targets);
            for(String key:methods){
                var m=method(src,key);instrument(m);c.methods.add(m);
            }
            var access=c.visitMethod(ACC_PUBLIC,"a","()Lnet/minecraft/client/Minecraft;",null,null);
            access.visitCode();access.visitMethodInsn(INVOKESTATIC,SELF,"game","()Lnet/minecraft/client/Minecraft;",false);
            access.visitInsn(ARETURN);access.visitMaxs(1,1);access.visitEnd();
            var grid=define(c);subject=grid.getConstructor().newInstance();
            for(String key:FIELDS.values())fields.put(key,grid.getField(key));
            set("INSTANCE",subject);
            load=member(grid,"n");event=member(grid,"a",Event.class);
            valid=member(grid,"polinex$validPathfinderCache",File.class);
            links=member(grid,"a",HashMap.class);
        }
    }
    void set(String k,Object value)throws Exception{fields.get(k).set(null,value);}
    Object get(String k)throws Exception{return fields.get(k).get(null);}
    static <V> String sorted(Map<Long,V> data){return new TreeMap<>(data).toString();}
    record Result(boolean ready,String region,boolean ether,long stamp,String cache,String links,boolean same,
            boolean remains,int tasks,String fault,String warning,List<String> events){
        int count(String prefix){return(int)events.stream().filter(v->v.startsWith(prefix)).count();}
        String brief(){return region+" ready="+ready+" reads="+count("instance")+" close="+count("close:")+" "+fault;}
    }
    void invoke(Method fn,Object... args)throws Throwable {
        try{
            Object answer=fn.invoke(subject,args);
            if(fn==load)check(answer==Unit.INSTANCE,"Unit");
        }catch(InvocationTargetException ex){throw ex.getCause();}
    }
    void input(Sample x,Path path)throws Exception{
        sample=x;state=new State(path,x);
        guard.invoke(null,x.guard);
        set("region",x.previous);set("time",-1L);set("terrain",state.map);set("ready",x.ready);set("ether",false);
        set("links",new HashMap<Long,List<Long>>(Map.of(-5L,List.of(-7L))));
    }
    void snapshot(String phase)throws Exception{
        check(get("terrain")==state.map,"terrain map replaced");
        mark(phase+":"+get("region")+"/"+get("ready")+"/"+state.map.size()+"/"+state.tasks.size());
    }
    @SuppressWarnings("unchecked")
    Result run(Sample x,Path directory)throws Exception{
        input(x,directory);
        try{
            if(x.event){
                invoke(event,x.returnsNull?null:new Event());snapshot("queued");
                if(x.repeat){invoke(event,new Event());snapshot("again");}
                for(Function0<Unit> task:List.copyOf(state.tasks)){
                    mark("drain");check(task.invoke()==Unit.INSTANCE,"callback result");
                }
                if(x.repeatAfter){invoke(event,new Event());snapshot("later");}
            }else invoke(load);
        }catch(Throwable t){
            if(t==FAIL&&(x.failSubmit||x.failMirror||x.failItemError||x.failClear))state.error="injected";
            else if(t instanceof NullPointerException&&x.returnsNull)state.error="event";
            else throw new AssertionError("unexpected archive exception "+state.log,t);
        }
        var installed=(HashMap<Long,List<Long>>)get("links");
        return new Result((boolean)get("ready"),get("region").toString(),(boolean)get("ether"),(long)get("time"),
            sorted(state.map),sorted(installed),installed==state.mirror,Files.exists(state.file),state.tasks.size(),
            state.error,state.warnings.toString(StandardCharsets.UTF_8).strip(),List.copyOf(state.log));
    }
    record Link(String values,boolean previous,boolean mirrored,boolean isolated,String error,List<String> log){}
    Link transfer(Sample s,Path dir)throws Exception {
        input(s,dir);
        Object old=get("links");String error="ok";
        try{invoke(links,s.linkMissing?null:state.links);}
        catch(Throwable t){
            if(t==FAIL&&s.failLinks)error="forward";
            else if(t instanceof ClassCastException&&s.guard!=0)error="cast";
            else if(t instanceof NullPointerException&&(s.wrongLinks||s.linkMissing))error="null";
            else throw new AssertionError("links",t);
        }
        @SuppressWarnings("unchecked")
        var value=(HashMap<Long,List<Long>>)get("links");
        String before=sorted(value);state.links.clear();
        return new Link(before,old==value,state.mirror==value,before.equals(sorted(value)),error,List.copyOf(state.log));
    }
    static byte[] ints(int... values)throws IOException{
        var bytes=new ByteArrayOutputStream();var writer=new DataOutputStream(bytes);
        for(int value:values)writer.writeInt(value);return bytes.toByteArray();
    }
    static byte[] example()throws IOException{
        var bytes=new ByteArrayOutputStream();var w=new DataOutputStream(bytes);
        w.writeInt(2);
        w.writeInt(3);w.writeInt(-2);w.writeInt(3);
        w.writeByte(-128);w.writeInt(0xfffaffef);w.writeByte(7);w.writeInt(0xffef);
        w.writeByte(0);w.writeInt(0);
        w.writeInt(1);w.writeInt(1);w.writeInt(-3);
        w.writeByte(-1);w.writeInt(0x8071);return bytes.toByteArray();
    }
    static long key(int x,int y,int z){return ((x&0x3ffffffL)<<38)|((y&0xfffL)<<26)|(z&0x3ffffffL);}
    public record Trace(int cases,int files,int queued,int opened,int closed,int writes,int warnings,int links,
                        int differences,int values,int events,String sha256){}
    static final class Cases {
        final PackedCacheProbe ref,other;
        final MessageDigest hash=MessageDigest.getInstance("SHA-256");
        final Map<String,Integer> changed=new TreeMap<>();
        final Path base;
        int cases,files,queued,opened,closed,writes,warnings,linkCount,differences,values,events;
        Cases(Path a,Path b)throws Exception{
            ref=new PackedCacheProbe(a);other=b==null?null:new PackedCacheProbe(b);
            base=Files.createTempDirectory(Path.of(".").toRealPath(),"region-fixture-");
        }
        void digest(String group,Object value){
            hash.update((group+"|"+value+"\n").getBytes(StandardCharsets.UTF_8));cases++;
        }
        Path next(String side)throws IOException{return Files.createDirectory(base.resolve(side+cases));}
        Result compare(String name,Sample s)throws Exception{
            Result a=ref.run(s,next("a")),b=other==null?a:other.run(s,next("b"));
            if(!a.equals(b)){
                if(!a.events.equals(b.events))events++;
                if(a.ready!=b.ready||!a.region.equals(b.region)||a.ether!=b.ether||a.stamp!=b.stamp
                        ||!a.cache.equals(b.cache)||!a.links.equals(b.links)||a.same!=b.same||a.remains!=b.remains
                        ||a.tasks!=b.tasks||!a.fault.equals(b.fault)||!a.warning.equals(b.warning))values++;
                differences++;
                if(changed.merge(name,1,Integer::sum)==1)OUT.println("first "+name+" "+a.brief()+" vs "+b.brief());
            }
            digest(name,a);
            if(s.bytes!=null)files++;
            if(!a.warning.isEmpty())warnings++;
            queued+=a.tasks;opened+=a.count("open");closed+=a.count("close:");writes+=a.count("store:");
            return a;
        }
        void records()throws Exception{
            for(boolean event:new boolean[]{false,true})for(boolean remap:new boolean[]{false,true}){
                Sample x=new Sample(example());x.event=event;x.repeat=event;x.repeatAfter=event;
                if(remap){x.current=Region.ALIAS;x.file=Region.SHARED;}
                Result r=compare("records",x);
                var expected=new TreeMap<Long,Byte>();
                if(!event)expected.put(123L,(byte)88);
                expected.put(key(-17,255,62),(byte)7);expected.put(key(-32,0,48),(byte)0);expected.put(key(17,128,-41),(byte)-1);
                check(r.cache.equals(expected.toString())&&r.ready&&r.same&&r.remains&&r.stamp==1000,r);
                check(r.count("close:channel/ok")==1&&r.count("instance")==8&&r.count("store:")==4,r);
                check(r.count("notice:Loaded "+expected.size()+" cached states in 23ms.")==1,r);
                if(event)check(r.count("submit")==1&&r.count("drain")==1&&r.region.equals(x.current.name()),r);
                if(!event&&!remap)OUT.println("records "+r.brief()+" "+r.cache);
            }
            for(int i=0;i<3;i++){
                Sample x=new Sample(i==0?null:i==1?example():ints(-1));x.guard=1;
                Result r=compare("alternate",x);
                check(r.ready==(i>0)&&r.count("instance")==0&&r.count("index")==0&&r.remains==(i>0),r);
            }
            Result absent=compare("missing",new Sample(null));
            check(absent.ready&&absent.count("instance")==1&&absent.count("index")==0&&!absent.remains,absent);
            Sample x=new Sample(ints(0));x.linkMissing=true;
            Result empty=compare("empty",x);
            check(empty.ready&&empty.warning.isEmpty()&&empty.links.equals("{}")&&empty.same,empty);
            byte[] all=example();
            for(int len=0;len<all.length;len++)reject(Arrays.copyOf(all,len));
            for(byte[] data:new byte[][]{ints(0,0),ints(-1),ints(Integer.MAX_VALUE),ints(1,-1,0,0),
                    ints(1,Integer.MAX_VALUE,0,0),ints(1,2,0,0,0),Arrays.copyOf(all,all.length+1)})reject(data);
        }
        void reject(byte[] data)throws Exception{
            var x=new Sample(data);x.linkMissing=true;
            Result r=compare("malformed",x);
            check(!r.remains&&r.cache.equals("{}")&&r.ready&&r.same&&r.count("open")==0
                &&r.warning.equals("Polinex: discarded an invalid pathfinder cache; using live chunks."),r);
        }
        void randomFiles()throws Exception{
            var rng=new Random(372913);
            for(int i=0;i<36;i++){
                int chunks=1+rng.nextInt(6);
                var bytes=new ByteArrayOutputStream();var w=new DataOutputStream(bytes);w.writeInt(chunks);
                var expected=new TreeMap<Long,Byte>();expected.put(123L,(byte)88);
                for(int j=0;j<chunks;j++){
                    int n=rng.nextInt(40);int cx=rng.nextInt(),cz=rng.nextInt();
                    w.writeInt(n);w.writeInt(cx);w.writeInt(cz);
                    for(int k=0;k<n;k++){
                        byte code=(byte)rng.nextInt();int local=rng.nextInt();
                        w.writeByte(code);w.writeInt(local);
                        expected.put(key((cx<<4)+(local&15),(local>>>8)&255,(cz<<4)+((local>>>4)&15)),code);
                    }
                }
                var r=compare("holdout",new Sample(bytes.toByteArray()));
                check(r.ready&&r.cache.equals(expected.toString())&&r.remains,r);
            }
        }
        void transitions()throws Exception {
            for(int mask=0;mask<128;mask++){
                Sample x=new Sample(null);
                x.event=true;x.guard=mask&1;x.ready=(mask&2)!=0;x.noPlayer=(mask&4)!=0;
                x.current=(mask&8)==0?Region.OTHER:Region.EMPTY;
                x.previous=(mask&16)==0?Region.EMPTY:Region.SHARED;
                x.first=(mask>>5)&1;x.second=(mask>>6)&1;
                Result r=compare("transition",x);
                boolean differs=(x.first==1?Region.EMPTY:x.current)!=x.previous;
                boolean change=differs&&(x.guard!=0||x.second!=1&&x.current!=Region.EMPTY);
                boolean submit=change&&(x.ready||x.guard!=0);
                check(r.tasks==(submit?1:0)&&r.count("attach:")==r.tasks,r);
                check(r.region.equals(submit&&x.guard==0?x.current.name():x.previous.name()),r);
                check(r.count("item")==((x.guard==0&&(x.noPlayer||change&&!x.ready))?0:1),r);
                if(submit)check(r.ready==(x.guard==0)&&r.events.indexOf("submit")<r.events.indexOf("game"),r);
            }
            for(int i=0;i<6;i++){
                Sample x=new Sample(null);x.event=true;
                x.failMirror=i==0;x.failSubmit=i==1;x.failItem=i==2;x.failItemError=i==3;x.returnsNull=i==4;
                x.item=i!=5;
                var r=compare("eventFault",x);
                if(i<2)check(r.fault.equals("injected")&&!r.ready&&r.tasks==0&&r.cache.equals("{}"),r);
                if(i==2)check(r.fault.equals("ok")&&r.ready&&r.count("ether:")==0,r);
                if(i==3)check(r.fault.equals("injected")&&r.tasks==1&&r.count("drain")==0,r);
                if(i==4)check(r.fault.equals("event")&&r.tasks==0,r);
                if(i==5)check(!r.ether&&r.count("ether:false")==1,r);
            }
        }
        void recoveries()throws Exception{
            for(int i=0;i<8;i++){
                Sample x=new Sample(example());
                x.disappear=i==0;x.wrongIndex=i==1||i==6;x.wrongLinks=i==2;x.failLinks=i==3;
                x.failStore=i==4;x.failNotice=i==5||i==7;x.failClear=i==6;
                if(i==7){x.event=true;x.repeatAfter=true;}
                Result r=compare("failure"+i,x);
                if(i==6){
                    check(r.fault.equals("injected")&&r.warning.isEmpty()&&r.remains,r);
                    continue;
                }
                check(r.fault.equals("ok")&&r.ready&&r.remains!=x.disappear&&r.cache.equals("{}"),r);
                check(r.warning.equals("Polinex: pathfinder cache load failed; using live chunks."),r);
                if(i<4)check(r.count("close:")==0,r);
                if(i==4)check(r.count("close:channel/failure")==1,r);
                if(i==5||i==7)check(r.count("close:channel/ok")==1,r);
                if(i==7)check(r.tasks==1,r);
                if(i==0)OUT.println("open-failure "+r.brief());
            }
        }
        void linkCases()throws Exception{
            for(int mask=0;mask<32;mask++){
                Sample x=new Sample(null);x.guard=mask&1;x.failLinks=(mask&2)!=0;x.aliasCollision=(mask&4)!=0;
                x.wrongLinks=(mask&8)!=0;x.linkMissing=(mask&16)!=0;
                Link refLink=ref.transfer(x,next("a")),obs=other==null?refLink:other.transfer(x,next("b"));
                if(!refLink.equals(obs)){differences++;values++;changed.merge("links",1,Integer::sum);}
                digest("links",refLink);linkCount++;
                check(refLink.isolated,refLink);
                if(x.linkMissing||x.guard==0&&x.wrongLinks)
                    check("null".equals(refLink.error)&&refLink.previous&&!refLink.mirrored,refLink);
                else if(x.guard!=0)check("cast".equals(refLink.error)&&refLink.previous,refLink);
                else{
                    long u=key(-19,-2,3),v=key(4,5,-8);
                    var expected=new TreeMap<Long,List<Long>>();
                    expected.put(u,x.aliasCollision?List.of(u):List.of(v,v));expected.put(v,List.of());
                    check(refLink.values.equals(expected.toString())&&!refLink.previous&&refLink.mirrored,refLink);
                    check(refLink.error.equals(x.failLinks?"forward":"ok"),refLink);
                }
            }
        }
        Trace all()throws Exception{
            records();randomFiles();transitions();recoveries();linkCases();
            Trace out=new Trace(cases,files,queued,opened,closed,writes,warnings,linkCount,differences,values,events,
                HexFormat.of().formatHex(hash.digest()));
            OUT.println("changed "+changed);OUT.println(out);check(differences==0,out);return out;
        }
    }
    public static Trace caches(Path original,Path rebuilt)throws Exception{return new Cases(original,rebuilt).all();}
    public static void main(String... args)throws Exception{
        caches(Path.of(args[0]),Path.of(args[1]));
        OUT.println("PASS event, callback, link conversion, mapped cache files, close boundaries and recovery");
    }
}
