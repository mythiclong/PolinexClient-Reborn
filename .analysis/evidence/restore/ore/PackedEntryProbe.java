import it.unimi.dsi.fastutil.longs.Long2ByteOpenHashMap;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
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

/** Default entries kept together with the real packed search and statistics.
 *  World positions, support resolution, time, postprocessing and chat are boundaries.
 *  Observe the raw boolean slot at the bridge and its zero/nonzero meaning separately.
 */
public final class PackedEntryProbe {
    static final String SELF="PackedEntryProbe", G=NeighborScoreProbe.G,
        MC="net/minecraft/client/Minecraft", PLAYER="net/minecraft/client/player/LocalPlayer",
        ENTITY="net/minecraft/world/entity/Entity", LOG="me/octo/client/utils/player/IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI",
        PLAYER_BRIDGE="(Lme/octo/client/utils/player/pathfinder/IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI;Ljava/lang/Object;ZILjava/lang/Object;)Ljava/util/List;", FROM_BRIDGE="(Lme/octo/client/utils/player/pathfinder/IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI;Ljava/lang/Object;Lnet/minecraft/core/BlockPos;ZILjava/lang/Object;)Ljava/util/List;", START="(Ljava/lang/Object;Z)Ljava/util/List;", SEARCH="(Ljava/lang/Object;Lnet/minecraft/core/BlockPos;Z)Ljava/util/List;";
    static final BlockPos START_POS=new BlockPos(-17,64,15);
    static Run active;
    static final class Stop extends RuntimeException {}
    static void require(boolean value,String why){if(!value)throw new AssertionError(why);}
    public static final class Client {public PrimarySearchProbe.Anchor player;}
    public static final class Geometry {
        public static final Geometry INSTANCE=new Geometry();
        public double i(){active.log("reach");return 5.5;}
        public Vec3 g(BlockPos pos){active.log("ground "+pos.toShortString());return Vec3.atCenterOf(pos);}
    }
    public static void forwarded(int value){active.bits.add(value);}
    public static Client client(){active.log("client");return active.client;}
    public static long time(){
        active.log("clock");
        return active.clock++==0?active.initial:active.end;
    }
    public static BlockPos target(PrimarySearchProbe.Anchor e) {
        active.log(e==null?"absent":e==active.client.player?"player":"entity");
        return e==null?null:e.position;
    }
    public static List<?> steps(List<?> nodes){active.log("steps "+nodes.size());return new ArrayList<>(nodes);}
    public static List<?> finish(List<?> nodes){
        active.log("finish "+nodes.size());
        return active.answer=new ArrayList<>(nodes);
    }
    public static void message(String value){
        active.messages.add(value);
        active.log("chat"+active.messages.size());
    }
    static final Remapper remap=new Remapper(ASM9){
        public String map(String s){
            return switch(s){
                case MC -> SELF+"$Client";
                case ENTITY,PLAYER -> "PrimarySearchProbe$Anchor";
                case "PrimarySearchProbe$Reach","PrimarySearchProbe$Ground" -> SELF+"$Geometry";
                default -> s;
            };
        }
    };
    static NeighborScoreProbe.Loader project(Path path)throws Exception{
        var loader=PrimarySearchProbe.loader(path);
        String key=G.replace('/','.');
        ClassNode c=PrimarySearchProbe.read(loader.definitions.get(key)), full;
        try(JarFile jar=new JarFile(path.toFile());var in=jar.getInputStream(jar.getJarEntry(G+".class"))){
            full=PrimarySearchProbe.read(in.readAllBytes());
        }
        require(c.methods.removeIf(m->m.name.equals("a")&&m.desc.equals("(ZI)V")),"stats boundary");
        PrimarySearchProbe.proxy(c,"a","()L"+MC+";","client");
        Set<String> wanted=new HashSet<>(List.of(PLAYER_BRIDGE,FROM_BRIDGE,START,"(ZI)V"));
        for(MethodNode m:full.methods)if(m.name.equals("a")&&wanted.remove(m.desc))c.methods.add(m);
        require(wanted.isEmpty(),"missing "+wanted);
        int sinks=0, flags=0, clock=0;
        for(MethodNode m:c.methods)for(var insn:m.instructions.toArray())if(insn instanceof MethodInsnNode call){
            if(call.owner.equals("PrimarySearchProbe"))call.owner=SELF;
            if(call.owner.equals(LOG)&&call.name.equals("c")&&call.desc.equals("(Ljava/lang/String;)V")){
                call.owner=SELF;call.name="message";sinks++;
            }
            if(call.owner.equals("java/lang/System")&&call.name.equals("currentTimeMillis")&&call.desc.equals("()J")){
                call.owner=SELF;call.name="time";clock++;
            }
            if((m.desc.equals(PLAYER_BRIDGE)||m.desc.equals(FROM_BRIDGE))&&call.owner.equals(G)
                    &&call.name.equals("a")&&(call.desc.equals(START)||call.desc.equals(SEARCH))){
                m.instructions.insertBefore(call,new InsnNode(DUP));
                m.instructions.insertBefore(call,new MethodInsnNode(INVOKESTATIC,SELF,"forwarded","(I)V",false));flags++;
            }
        }
        require(sinks==5&&flags==2&&clock==1,"links "+sinks+"/"+flags+"/"+clock);
        ClassWriter writer=new ClassWriter(ClassWriter.COMPUTE_MAXS);
        c.accept(new ClassRemapper(writer,remap));
        loader.definitions.put(key,writer.toByteArray());return loader;
    }
    static final class Surface extends Long2ByteOpenHashMap {
        int length, reads;
        @Override public byte get(long position){
            if(++reads>30000)throw new AssertionError("unbounded terrain");
            for(int i=0;i<=length;i++)if(position==NeighborScoreProbe.key(-17+i,64,15))return 1;
            return 0;
        }
    }
    record Case(String api,int mode,int mask,boolean flag,String situation,String failure){}
    record Snapshot(String status,List<String> calls,List<String> messages,String state){}
    record Observation(Snapshot behavior,List<Boolean> forwarded){}
    static final class Run {
        final NeighborScoreProbe.Run s;
        final Method player,from,direct,report;
        final Client client=new Client();
        final Surface surface=new Surface();
        final List<String> events=new ArrayList<>(),messages=new ArrayList<>();
        final List<Integer> bits=new ArrayList<>();
        final Stop fault=new Stop();
        List<?> answer;
        long initial,end;
        int clock;
        String fail;
        Run(Path jar)throws Exception{
            s=new NeighborScoreProbe.Run(project(jar));
            player=NeighborScoreProbe.method(s.solver,"a",s.solver,Object.class,boolean.class,int.class,Object.class);
            from=NeighborScoreProbe.method(s.solver,"a",s.solver,Object.class,BlockPos.class,boolean.class,int.class,Object.class);
            direct=NeighborScoreProbe.method(s.solver,"a",Object.class,boolean.class);
            report=NeighborScoreProbe.method(s.solver,"a",boolean.class,int.class);
        }
        void log(String what){events.add(what);if(what.equals(fail))throw fault;}
        Object get(String name)throws Exception{return s.solver.getField(name).get(null);}
        Observation run(Case c)throws Exception{
            s.reset();active=this;
            events.clear();bits.clear();messages.clear();answer=null;fail=c.failure;
            initial=39581L;end=39980L;clock=0;surface.reads=0;
            String kind=c.situation;
            surface.length=kind.equals("gap")?0:3;
            s.set(PrimarySearchProbe.CACHE,surface);
            s.set(PrimarySearchProbe.READY,!kind.equals("cold"));
            s.set(PrimarySearchProbe.STAMP,-119L);
            s.set(PrimarySearchProbe.GOAL,-84L);
            s.set(PrimarySearchProbe.RAW,null);
            if(c.api.equals("report")){
                s.set(PrimarySearchProbe.STAMP,Long.MAX_VALUE);
                initial=Long.MIN_VALUE+7;
                s.closed.put(14L,null);s.closed.put(19L,null);
                s.offer.invoke(s.queue,s.create(0,1,0,0,0,1.0));
            }
            BlockPos origin=kind.equals("no-start")?null:START_POS;
            BlockPos goal=kind.equals("same")?START_POS:START_POS.offset(3,0,0);
            client.player=kind.equals("no-player")?null:new PrimarySearchProbe.Anchor(kind.equals("floating")?null:origin);
            Object dest=switch(kind){
                case "null" -> null;
                case "entity" -> new PrimarySearchProbe.Anchor(goal);
                case "air" -> new PrimarySearchProbe.Anchor(null);
                case "other" -> "unknown";
                default -> goal;
            };
            s.guard.invoke(null,c.mode);
            Object marker=(c.mask&8)==0?null:c;
            String status;
            try{
                Object result=switch(c.api){
                    case "player" -> player.invoke(null,s.grid,dest,c.flag,c.mask,marker);
                    case "from" -> from.invoke(null,s.grid,dest,origin,c.flag,c.mask,marker);
                    case "direct" -> direct.invoke(s.grid,dest,c.flag);
                    case "report" -> report.invoke(s.grid,c.flag,c.mask);
                    default -> throw new AssertionError(c);
                };
                require(result==null||result==answer,"result identity");
                status=result==null?"none":"route"+answer.size();
            }catch(InvocationTargetException wrapped){
                Throwable t=wrapped.getCause();
                if(t==fault)status="fault-"+fail;
                else if(t instanceof NullPointerException&&(dest==null||origin==null||c.mode!=0)){
                    String msg=String.valueOf(t.getMessage());
                    status="missing-"+(msg.endsWith("target")?"target":msg.endsWith("from")?"from":"position");
                }else if(t instanceof ClassCastException&&c.mode!=0)status="alternate-cast";
                else throw wrapped;
            }
            String state=get(PrimarySearchProbe.STAMP)+"/"+get(PrimarySearchProbe.GOAL)+"/"
                    +get(PrimarySearchProbe.RAW)+"/"+s.count.invoke(s.queue)+"/"+s.closed.size()
                    +"/"+s.costs.size()+"/"+surface.reads;
            require(bits.size()==(c.api.equals("player")||c.api.equals("from")?1:0),"bridge count");
            return new Observation(new Snapshot(status,List.copyOf(events),List.copyOf(messages),state),
                    bits.stream().map(n->n!=0).toList());
        }
    }
    public record Trace(int cases,int routes,int lines,int faults,int alternate,int slots,int outcomes,String sha256){}
    static final class Tests {
        final MessageDigest digest;
        final Run a,b;
        int cases,routes,lines,faults,alternate,slots,outcomes,raw;
        final Map<String,Integer> changed=new TreeMap<>();
        Tests(Path old,Path current)throws Exception{
            a=new Run(old);b=current==null?null:new Run(current);
            digest=MessageDigest.getInstance("SHA-256");
        }
        void one(Case c)throws Exception{
            Observation left=a.run(c);
            Snapshot value=left.behavior;
            cases++;if(value.status.startsWith("route"))routes++;
            if(value.status.startsWith("fault"))faults++;
            if(c.mode!=0)alternate++;
            lines+=value.messages.size();
            digest.update((c+" "+left+"\n").getBytes(StandardCharsets.UTF_8));
            if(b==null)return;
            Observation right=b.run(c);
            if(!a.bits.equals(b.bits))raw++;
            if(!left.forwarded.equals(right.forwarded))slots++;
            if(!value.equals(right.behavior))outcomes++;
            if(!left.equals(right)&&changed.merge(c.api,1,Integer::sum)==1)
                System.out.println("first "+c+" "+a.bits+" "+left+" vs "+b.bits+" "+right);
            if(c.mode==1&&c.situation.equals("same")&&!c.flag&&c.failure.isEmpty()
                    &&(c.api.equals("player")&&c.mask==2||c.api.equals("from")&&c.mask==4))
                System.out.println("slot "+c.api+" "+a.bits+" vs "+b.bits+" status="+value.status);
            if(c.api.equals("player")&&c.mode==0&&c.mask==0&&c.flag&&c.failure.isEmpty()
                    &&(c.situation.equals("line")||c.situation.equals("gap")))
                System.out.println("report "+c.situation+" "+value.status+" "+value.messages);
        }
        Trace all()throws Exception{
            String[] situations={"same","line","entity","gap","cold","air","other","no-player","floating","null","no-start"};
            for(int mode:new int[]{0,1,-1,Integer.MIN_VALUE})for(boolean flag:new boolean[]{false,true}){
                for(String api:new String[]{"player","from"})for(int mask:new int[]{0,1,2,3,4,5,6,7,8,10,12,15,-1,Integer.MIN_VALUE})
                    for(String situation:situations)one(new Case(api,mode,mask,flag,situation,""));
                for(String situation:situations)one(new Case("direct",mode,0,flag,situation,""));
                for(int count:new int[]{Integer.MIN_VALUE,-1,0,1,43,Integer.MAX_VALUE}){
                    for(String failure:new String[]{"","clock","chat1","chat2","chat3","chat4","chat5"})
                        one(new Case("report",mode,count,flag,"direct",failure));
                }
            }
            for(String api:new String[]{"player","from","direct"})for(String type:new String[]{"entity","gap"})
                for(String fault:new String[]{"client","player","entity","clock","reach","steps 4","chat1","chat2","chat3","chat4","chat5"})
                    one(new Case(api,0,0,true,type,fault));
            Trace result=new Trace(cases,routes,lines,faults,alternate,slots,outcomes,HexFormat.of().formatHex(digest.digest()));
            System.out.println("changed "+changed+" rawSlotDeltas="+raw);
            System.out.println(result);
            require(routes>0&&lines>0&&faults>0&&slots==0&&outcomes==0,"trace "+result);
            return result;
        }
    }
    public static Trace entries(Path baseline,Path current)throws Exception{return new Tests(baseline,current).all();}
    public static void main(String[] args)throws Exception{
        entries(Path.of(args[0]),Path.of(args[1]));
        System.out.println("PASS entry bridge truth values, player dispatch, packed search and statistics");
    }
}
