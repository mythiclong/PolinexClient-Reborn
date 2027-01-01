import java.lang.reflect.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.Path;
import java.security.MessageDigest;
import java.util.*;
import java.util.jar.JarFile;
import net.minecraft.core.BlockPos;
import net.minecraft.world.phys.Vec3;
import org.objectweb.asm.*;
import org.objectweb.asm.commons.ClassRemapper;
import org.objectweb.asm.commons.Remapper;
import org.objectweb.asm.tree.*;
import static org.objectweb.asm.Opcodes.*;

/**
 * From the route entry points through the real inventory search to the WALK tick.
 * Item construction, text normalization, player samples, route scheduling and
 * the physical warp action are boundaries. No inventory or game is modified.
 */
public final class WalkWarpSlotProbe extends ClassLoader {
    static final String WALK="me/octo/client/IIIIIllIIlIIlllIIllllllIllIlIlIllllllllIIIIlIlIIIIlIlIlIlIllIlIIIIIIlllIIIIllIlllIlll", ITEMS="me/octo/client/utils/player/IlIllIIllIIIlllIlIIlIlIIIIIIlIIlIIlllIIIlIllIllllIlIIlIIlllIIIllIllIllIIlIIIlllllIllI", FOUND="me/octo/client/utils/player/IlIllIIllIIIlllIlIIlIlIIIIIIlIIlIIlllIIIlIllIllllIlIIlIIlllIIIllIllIllIIlIIIlllllIllI$llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll";
    static final Map<String,String> EXTRA=Map.ofEntries(
        Map.entry("IIllIlIIIIlIllllllllllIlIIllIIIIllIlIllIlllIIlIIlIIIIIlIlIIlIlIIlIllIllIIIIIllllIlIIl","generation"),Map.entry("IlIlIlIIIIIlIllllllIllIIIIllIlIIlIIIlllllIllIIlIIlIIIllIlIlIIllIlIIllIIllllIlIIllIlIl","prefetched"),Map.entry("IIIlIIIIIlIllIIllIlIIllIIllIlllIllIIIllIlIlIlIIIIIllIIIIlIlllIIIIIllIIlIIlIllIllIIIll","moveTimer"),
        Map.entry("lIIlllIlIIlIIIllIllllllIIIIIIllIIllIIIIIllIllIllllllIIlIIlIIIlllIIIIIlIIllIlIIIIIIIlI","lastMove"),Map.entry("lIlllllIIIIlllllIlIIIIIIIllllIlIllIllIIlIIIIIIIIIlIlIIIlIIlIlIIIlIlllIllIIllIllIllllI","lastXZ"),Map.entry("lIlIIllIIIIIIIIlIllIllIllIIIlIlllIlIlIllIlIIlllIllIIIllllllIlIlIIlIIIllIIIlIIlIIIIlll","aim"),
        Map.entry("lIIIIIIlllIlllllIlllIllIIIlIlllIllIlIllIIIlllIlIllIlIllllllIIlIIlIlllIIIlIIIlIIlIlIIl","fixed"),Map.entry("lllIlIIIIIllIIIIlllIlllIIIlllIllllIIIlIIlIlIIlllIIIIIlIllIlIlIlllIlIIlllIIlIlIIlllIlI","debug"),Map.entry("lIlIIIlIlIllllIlIIllIIllIIIIllllIIlIIlllIlIIIlIIlIIIlllIlIllIIlIllllIIIlIlIllIIllIlll","computing"),
        Map.entry("IIllIlIlIlIIlIIIlIIIIlIlIllllIlIlIIIIlIIlIIlIIlllIllllllIlIIIlIllIllIlllIlIllIllIllIl","installed"),Map.entry("IIlllllIlIIlIllIllllIlIIlIIIlllllIIllIlIlIlIIIIlllIIlllIllIllIIIIIllllIIIIllllIIlIlII","lookahead"),Map.entry("IIlllllIlIlIIIIIlIIlllllIIIIllIlIIIIllIIllIIIIllIIIIIIIIlllIllIllIlIllIIlllIlllIlIlll","aimCursor"),
        Map.entry("lIllIIllIlllIlIlllIllIlIlIIIllllllllllIlllIllIlIIlIIlllIlIIlllIlIIIlllIIllIIllIllIlII","cached"));
    static final Map<String,Class<?>> BIND=Map.ofEntries(
        Map.entry("net/minecraft/client/Minecraft",Client.class),
        Map.entry("net/minecraft/client/player/LocalPlayer",Avatar.class),
        Map.entry("net/minecraft/world/entity/player/Inventory",Inventory.class),
        Map.entry("net/minecraft/world/item/ItemStack",Item.class),
        Map.entry("net/minecraft/network/chat/Component",Text.class),
        Map.entry("me/octo/client/utils/player/IlIllIIllIIIlllIlIIlIlIIIIIIlIIlIIlllIIIlIllIllllIlIIlIIlllIIIllIllIllIIlIIIlllllIllI$IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI",Tool.class),Map.entry("me/octo/client/utils/lllIlIIllIlIIIIIllllIllIlllllIlIIIIIIlIlIllIIlIIlllIllIlllllIIIIIIlIIIIIlIllllIlllIll",Flag.class),Map.entry("me/octo/client/utils/IIllIIIlIllllIlIlIIIlIIIlIIIlIIllIIllIIlIllIIIIlIlIIllIIllIIllllIlIIllIIIIIIllIllIlll",Format.class),
        Map.entry("me/octo/client/utils/player/IIlllIlIIIlllllllIIlllllIIIlIIllIIlllIlllllIIlIllllIIlllIIllllIIlIlIllllIllIlllllIlll",Position.class),Map.entry("me/octo/client/utils/player/IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI",Messages.class));
    static final Remapper BINDINGS=new Remapper(ASM9){
        @Override public String map(String name){
            Class<?> type=BIND.get(name);
            return type!=null?org.objectweb.asm.Type.getInternalName(type):WalkTickProbe.NAMES.map(name);
        }
        @Override public String mapFieldName(String owner,String name,String desc){
            if(owner.equals(WALK)&&EXTRA.containsKey(name))return EXTRA.get(name);
            if(owner.equals(ITEMS)&&name.equals("IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI"))return "INSTANCE";
            if(owner.equals(FOUND)&&name.equals("IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI"))return "flags";
            if(owner.equals("me/octo/client/utils/IIllIIIlIllllIlIlIIIlIIIlIIIlIIllIIllIIlIllIIIIlIlIIllIIllIIllllIlIIllIIIIIIllIllIlll")&&name.equals("IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI"))return "INSTANCE";
            return WalkTickProbe.NAMES.mapFieldName(owner,name,desc);
        }
    };
    static void check(boolean b,Object why){if(!b)throw new AssertionError(why);}
    static void event(String x){WalkTickProbe.add(x);}
    static Client client;
    static Input input;
    public static class Flag {}
    public enum Tool { TOOL }
    public interface Text {String getString();}
    public static class Format {
        public static final Format INSTANCE=new Format();
        public String a(String s){event("text:"+s);return s;}
    }
    public record Item(int slot,boolean empty,List<Text> lines){
        public boolean isEmpty(){event("empty:"+slot);return empty;}
    }
    public static class Inventory {
        public Item getItem(int i){
            check(i>=0&&i<9,i);
            event("item:"+i);
            boolean first=(input.match&(1<<i))!=0;
            String text=first?"Right Click: eThEr tRANsMission!":"Ether Transmissio";
            return new Item(i,(input.empty&(1<<i))!=0,List.of(()->"Other ability",()->text,()->"End"));
        }
    }
    public static class Avatar extends WalkTickProbe.Entity {
        public boolean horizontalCollision;
        public Inventory getInventory(){event("inventory");return input.missingInventory?null:new Inventory();}
        public Vec3 getDeltaMovement(){event("velocity");return Vec3.ZERO;}
        public boolean onGround(){event("ground");return input.ground;}
        public boolean hasLineOfSight(WalkTickProbe.Entity e){throw new AssertionError("unexpected entity");}
    }
    public static class Client {public Avatar player;public WalkTickProbe.Level level;}
    public static class Position {
        public static Vec3 a(WalkTickProbe.Entity e){
            check(e==client.player,"position source");event("position");return Vec3.ZERO;
        }
    }
    public static class Messages {
        public static void c(String value){event("message:"+value);}
    }
    public static class Hotbar {
        public Client a(){event("client");return client;}
        public List<Text> d(Item item){event("lore:"+item.slot);return item.lines;}
        public Tool h(Item item){event("classify:"+item.slot);return Tool.TOOL;}
    }
    public static class Actions {
        public void d(boolean start){event("reset:"+start);}
        public void a(BlockPos goal,boolean debug){event("schedule:"+(goal==null?"null":goal.asLong())+"/"+debug);}
    }

    static void extend(ClassNode c,Class<?> parent){
        c.superName=org.objectweb.asm.Type.getInternalName(parent);
        var code=WalkTickProbe.require(c,"<init>","()V");
        for(var ins:code.instructions)if(ins instanceof MethodInsnNode m&&m.getOpcode()==INVOKESPECIAL)m.owner=c.superName;
    }
    static void copy(ClassNode from,ClassNode to,String... specs){
        for(String spec:specs){
            int start=spec.indexOf('(');
            MethodNode m=WalkTickProbe.require(from,spec.substring(0,start),spec.substring(start));
            to.methods.removeIf(n->n.name.equals(m.name)&&n.desc.equals(m.desc));
            to.methods.add(m);
        }
    }
    Class<?> project(ClassNode c){
        ClassWriter w=new ClassWriter(ClassWriter.COMPUTE_MAXS);
        c.accept(new ClassRemapper(w,BINDINGS));
        byte[] b=w.toByteArray();return defineClass(c.name.replace('/','.'),b,0,b.length);
    }
    final Class<?> walker;
    final Field itemFlags;
    final Method request,prefetch,tick;
    WalkWarpSlotProbe(Path path)throws Exception{
        super(WalkWarpSlotProbe.class.getClassLoader());
        try(var jar=new JarFile(path.toFile())){
            ClassNode itemSrc=WalkTickProbe.read(jar,FOUND);
            ClassNode item=WalkTickProbe.base(itemSrc,Set.of("lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII","IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl","lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI","IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI"));
            copy(itemSrc,item,"<init>(Lnet/minecraft/world/item/ItemStack;ILme/octo/client/utils/player/IlIllIIllIIIlllIlIIlIlIIIIIIlIIlIIlllIIIlIllIllllIlIIlIIlllIIIllIllIllIIlIIIlllllIllI$IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI;)V","b()I","h()[Lme/octo/client/utils/lllIlIIllIlIIIIIllllIllIlllllIlIIIIIIlIlIllIIlIIlllIllIlllllIIIIIIlIIIIIlIllllIlllIll;");
            itemFlags=project(item).getField("flags");
            ClassNode lookupSrc=WalkTickProbe.read(jar,ITEMS);
            ClassNode lookup=WalkTickProbe.base(lookupSrc,Set.of("IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI"));
            extend(lookup,Hotbar.class);copy(lookupSrc,lookup,"n()Lme/octo/client/utils/player/IlIllIIllIIIlllIlIIlIlIIIIIIlIIlIIlllIIIlIllIllllIlIIlIIlllIIIllIllIllIIlIIIlllllIllI$llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll;","d(Ljava/lang/String;)Lme/octo/client/utils/player/IlIllIIllIIIlllIlIIlIlIIIIIIlIIlIIlllIIIlIllIllllIlIIlIIlllIIIllIllIllIIlIIIlllllIllI$llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll;");
            Class<?> tools=project(lookup);
            tools.getField("INSTANCE").set(null,tools.getConstructor().newInstance());
            Class<?> math=project(WalkTickProbe.math(WalkTickProbe.read(jar,WalkTickProbe.MATH)));
            math.getField("INSTANCE").set(null,math.getConstructor().newInstance());

            ClassNode src=WalkTickProbe.read(jar,WALK), c=WalkTickProbe.walk(src);
            extend(c,Actions.class);
            c.fields.addAll(WalkTickProbe.base(src,EXTRA.keySet()).fields);
            copy(src,c,"a(Ljava/lang/Object;Lnet/minecraft/world/phys/Vec3;ZZ)Z","a(Ljava/lang/Object;Ljava/util/List;Lnet/minecraft/world/phys/Vec3;ZZ)Z","b(Ljava/util/List;Lnet/minecraft/world/phys/Vec3;)I","a(Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;)D","f()D","b(Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;)D","a(I)V","h(Ljava/util/List;)Z");
            walker=project(c);
            request=walker.getDeclaredMethod("a",Object.class,Vec3.class,boolean.class,boolean.class);
            prefetch=walker.getDeclaredMethod("a",Object.class,List.class,Vec3.class,boolean.class,boolean.class);
            tick=walker.getDeclaredMethod("a",WalkTickProbe.Event.class);
        }
    }
    static class Input {
        boolean prefetched=true,fixed=true,debug,guard=true,itemMode=true,ground=true,missingPlayer,missingInventory;
        int match,empty,nodes=1,first=-1,repeat=2;
        boolean invalid,emptyRoute,swap=true,direct;
        double goal=5;
        String failure;
        Input(int match){this.match=match;}
    }
    Object get(Object obj,String name)throws Exception{return walker.getField(name).get(obj);}
    void set(Object obj,String name,Object value)throws Exception{walker.getField(name).set(obj,value);}
    record Result(Boolean accepted,int slot,int index,String state,String error,List<String> log) {
        String brief(){return accepted+" slot="+slot+" cursor="+index+" "+error;}
        long hits(String p){return log.stream().filter(x->x.startsWith(p)).count();}
    }
    Result run(Input x)throws Exception {
        input=x;int initial=x.match;
        var s=new WalkTickProbe.Scene();
        WalkTickProbe.s=s;WalkTickProbe.events.clear();WalkTickProbe.index=0;
        s.special=true;s.nextSpecial=true;s.last=x.emptyRoute?-1:x.nodes-1;s.x=-2.0;
        s.direct=x.direct;s.blockPos=new Vec3(x.goal,0,0);s.guard=x.guard;s.failure=x.failure;
        client=new Client();if(!x.missingPlayer)client.player=new Avatar();
        itemFlags.set(null,x.itemMode?new Flag[0]:null);
        var h=walker.getConstructor().newInstance();
        set(h,"client",client);set(h,"history",new WalkTickProbe.History());
        set(h,"timer",new WalkTickProbe.Timer());set(h,"moveTimer",new WalkTickProbe.Timer());
        set(h,"slot",91);set(h,"shortDelay",51L);set(h,"longDelay",152L);set(h,"generation",Integer.MAX_VALUE);
        set(h,"blocked",true);set(h,"stopped",true);set(h,"computing",true);set(h,"index",77);
        set(h,"lookahead",21);set(h,"aimCursor",53);set(h,"cached",Vec3.ZERO);set(h,"entityId",818);
        List<?> route=s.route();
        Object goal=x.invalid?new Object():new BlockPos(9,71,-11);
        String error="ok";Boolean accepted=null;
        List<String> log=new ArrayList<>();
        int ticks=x.prefetched?x.repeat:0;
        try {
            accepted=(Boolean)(x.prefetched?prefetch.invoke(h,goal,route,Vec3.ZERO,x.fixed,x.debug)
                                     :request.invoke(h,goal,Vec3.ZERO,x.fixed,x.debug));
            if(accepted && x.guard && !x.invalid) {
                if(x.swap)x.match=0x1ff^initial;
                for(int i=0;i<ticks;i++){
                    log.addAll(WalkTickProbe.events);WalkTickProbe.events.clear();
                    event("tick:"+i);
                    s.specialAction=i>=x.first;
                    tick.invoke(h,new WalkTickProbe.Event());
                    if(WalkTickProbe.events.contains("finish"))break;
                }
            }
        }catch(InvocationTargetException ex){
            if(ex.getCause() instanceof kotlin.NoWhenBranchMatchedException&&x.failure!=null)error="injected";
            else throw ex;
        }finally{x.match=initial;}
        log.addAll(WalkTickProbe.events);
        StringBuilder state=new StringBuilder();
        for(String name:List.of("generation","fixed","debug","prefetched","stopped","active","blocked","installed",
                "lookahead","aimCursor","cached","goal","entityId","aim","computing","lastMove","lastXZ"))
            state.append('/').append(get(h,name));
        state.append('/').append(get(h,"path")==route);
        return new Result(accepted,(int)get(h,"slot"),(int)get(h,"index"),state.toString(),error,List.copyOf(log));
    }

    public record Trace(int cases,int selected,int lookups,int ticks,int warps,int shifts,int faults,
                        int differences,int stateDiff,int logDiff,String sha256){}
    static class Cases {
        final WalkWarpSlotProbe ref,other;
        final MessageDigest md=MessageDigest.getInstance("SHA-256");
        int cases,selected,lookups,ticks,warps,shifts,faults,differences,stateDiff,logDiff;
        final Map<String,Integer> changed=new TreeMap<>();
        Cases(Path a,Path b)throws Exception{ref=new WalkWarpSlotProbe(a);other=b==null?null:new WalkWarpSlotProbe(b);}
        Result compare(String group,Input x)throws Exception {
            Result a=ref.run(x),b=other==null?a:other.run(x);cases++;
            if(!a.equals(b)){
                differences++;
                if(!a.log.equals(b.log))logDiff++;
                if(a.slot!=b.slot||a.index!=b.index||!a.state.equals(b.state)||!a.error.equals(b.error)
                        ||!Objects.equals(a.accepted,b.accepted))stateDiff++;
                if(changed.merge(group,1,Integer::sum)==1)System.out.println("first "+group+" "+a.brief()+" vs "+b.brief());
            }
            selected+=a.hits("classify:");lookups+=a.hits("item:");ticks+=a.hits("tick:");
            warps+=a.hits("action:");shifts+=a.hits("key:sneak/true");
            if(!a.error.equals("ok"))faults++;
            md.update((group+"|"+a+"\n").getBytes(StandardCharsets.UTF_8));return a;
        }
        void verify(Input x,Result r){
            check(r.accepted&&r.error.equals("ok"),r);
            int bits=(!x.guard||!x.itemMode||x.missingInventory||x.missingPlayer)?0:(x.match&~x.empty&255);
            int expected=bits==0?0:Integer.numberOfTrailingZeros(bits);
            check(r.slot==expected&&r.hits("classify:")==Math.min(1,bits),r);
            check(r.hits("item:8")==0&&r.hits("client")<=1,r);
            for(String action:r.log)if(action.startsWith("action:"))check(action.endsWith("/"+expected),r);
            if(!x.prefetched){check(r.hits("schedule:")==1&&r.hits("tick:")==0,r);return;}
            if(x.missingPlayer)return;
            if(x.direct && x.goal<1.5){check(r.hits("action:")==0&&r.hits("finish")==1,r);return;}
            int wait=Math.max(0,x.first), advances=Math.min(x.nodes,Math.max(0,x.repeat-wait));
            check(r.index==advances&&r.hits("action:")==Math.min(x.repeat,wait+x.nodes),r);
            check(r.hits("key:sneak/true")==Math.min(advances,x.nodes-1),r);
            check(r.hits("finish")==((advances==x.nodes)?1:0),r);
        }
        void slots()throws Exception{
            for(int mask=0;mask<512;mask++)for(int mode=0;mode<4;mode++){
                Input x=new Input(mask);x.prefetched=(mode&1)!=0;x.empty=(mode&2)==0?0:0b10101110;
                x.fixed=(mask&16)==0;x.debug=(mask&8)!=0;x.first=1;
                Result r=compare("slot",x);verify(x,r);
                if(x.prefetched&&mode==1&&(mask==128||mask==256||mask==136))
                    System.out.println("slot-mask "+mask+" "+r.brief()+" items="+r.hits("item:")+" actions="+r.hits("action:"));
            }
        }
        void chains()throws Exception{
            Random rng=new Random(940529);
            for(int i=0;i<720;i++){
                Input x=new Input(rng.nextInt(512));x.empty=rng.nextInt(512);
                x.nodes=1+rng.nextInt(5);x.first=rng.nextInt(5);x.repeat=1+rng.nextInt(8);
                x.ground=rng.nextBoolean();x.swap=rng.nextBoolean();x.fixed=rng.nextBoolean();
                x.direct=rng.nextBoolean();x.goal=switch(i%4){
                    case 0->Math.nextDown(1.5);case 1->1.5;case 2->Math.nextUp(1.5);default->6;};
                verify(x,compare("chain",x));
            }
        }
        void edges()throws Exception{
            for(int mask=0;mask<512;mask++){
                Input x=new Input(128);
                x.guard=(mask&1)==0;x.itemMode=(mask&2)==0;x.prefetched=(mask&4)==0;
                x.invalid=(mask&8)!=0;x.emptyRoute=(mask&16)!=0;x.missingPlayer=(mask&32)!=0;
                x.missingInventory=(mask&64)!=0;x.debug=(mask&128)!=0;x.fixed=(mask&256)!=0;
                Result r=compare("edge",x);
                if(!x.guard&&x.prefetched)check(r.accepted==x.debug&&r.slot==91&&r.hits("client")==0,r);
                else if(x.guard&&(x.invalid||x.prefetched&&x.emptyRoute))
                    check(!r.accepted&&r.hits("finish")==1&&r.slot==91&&r.hits("message:")==(x.debug?1:0),r);
                else verify(x,r);
            }
            for(boolean prefetched:new boolean[]{true,false}) {
                Input x=new Input(8);x.prefetched=prefetched;x.repeat=1;
                var base=compare("baseline",x);
                for(String action:new LinkedHashSet<>(base.log)){
                    if(action.startsWith("tick:"))continue;
                    x.failure=action;
                    Result a=compare("fault",x);
                    check("injected".equals(a.error)&&action.equals(a.log.getLast()),a);
                }
            }
        }
        Trace all()throws Exception{
            slots();chains();edges();
            Trace out=new Trace(cases,selected,lookups,ticks,warps,shifts,faults,differences,stateDiff,logDiff,
                    HexFormat.of().formatHex(md.digest()));
            System.out.println("changed "+changed);System.out.println(out);check(differences==0,out);return out;
        }
    }
    public static Trace slots(Path a,Path b)throws Exception{return new Cases(a,b).all();}
    public static void main(String... args)throws Exception{
        slots(Path.of(args[0]),Path.of(args[1]));
        System.out.println("PASS inventory selection through WALK request, prefetch and chained Etherwarp ticks");
    }
}
