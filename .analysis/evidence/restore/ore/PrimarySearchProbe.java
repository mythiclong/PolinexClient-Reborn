import java.lang.reflect.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.Path;
import java.security.MessageDigest;
import java.util.*;
import java.util.jar.JarFile;
import it.unimi.dsi.fastutil.longs.Long2ByteOpenHashMap;
import net.minecraft.core.BlockPos;
import net.minecraft.world.phys.Vec3;
import org.objectweb.asm.*;
import org.objectweb.asm.commons.ClassRemapper;
import org.objectweb.asm.commons.Remapper;
import org.objectweb.asm.tree.*;
import static org.objectweb.asm.Opcodes.*;

/** Differential test of the primary queue search on fully classified maps.
 *  It keeps the original lambda, expansion, heap, costs, traceback and state
 *  cleanup. The world, entity targeting, movement postprocessing, clock and
 *  statistics sinks are observable boundaries supplied by this test.
 */
public final class PrimarySearchProbe {
    private static final String G=NeighborScoreProbe.G, N=NeighborScoreProbe.N, P=NeighborScoreProbe.PACK,
            U=NeighborScoreProbe.U, BP="Lnet/minecraft/core/BlockPos;", L="Ljava/util/List;", SELF="PrimarySearchProbe",
            SEARCH="(Ljava/lang/Object;"+BP+"Z)"+L, CHAIN="(L"+N+";)"+L,
            DEST="net/minecraft/world/entity/Entity", POINT=G+"$IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll", KIND=G+"$llIIlllIIllIlllllllIllIlIIIIllllllIlIlIIllllllIllllIIIIlIIIlllllIlllIlIIlIlIllIIIlIIl",
            T=U+"lIllIIlIlIlIlllllIlIIIIlIIlllllllIlllIllIIIlllIIlIIlIllllllllIlIlIlllIlIIIIllIlIIIllI", REACH=U+"player/llllIllIIlllIllIIlllIllIIIIlIlIIIIIllIIIlIlllIIllIIllllllIlIlllIIIllIlIIlIlIIllIIIIll", CHUNK="net/minecraft/world/level/chunk/ChunkAccess";
    static final String CACHE="IIlllllIlIlIIIIIlIIlllllIIIIllIlIIIIllIIllIIIIllIIIIIIIIlllIllIllIlIllIIlllIlllIlIlll", READY="lIllllIlllIIllIllllllIIIIIIIIIIllIIlllIIIlllIIlIIIIllIIllIIllIIllIIIIlllIIIlIlllIlIlI", STAMP="IlllllIllIlIIlIllllIlIlIIlIIllIlIIlIIllIlllllllllIlIIlIIlIlIlIIIllIlIllllIIIlIIlllIIl", GOAL="lIlllllIIIIlllllIlIIIIIIIllllIlIllIllIIlIIIIIIIIIlIlIIIlIIlIlIIIlIlllIllIIllIllIllllI", CURRENT="IIIllIllIllllIIlIIIIIIIlIlIIllIIlIlIIlIIlIllIllIIIlIIllIIlllIlIlllIlllIlIlIlIllIIIIII",
            CX="IIllllIllIlIIIIIllIIllIlllIIlIIIIlIllIIlllllIIlllIIIllIlllIIlIlIIlIIlIIIlIIlllIlIIIII", CZ="lIIIIlllllIlIllIllllllllllllIIllIllIIlllllIlIIIlIlIIIIIIlIIllIIIIIlIIIllIIIIlIIlIIlII", LIMIT="IIIlllIIlIIIIlIIIIIllIIIIlllIllIlIIIlllIlIlllllllllIlIIIllIIlIIlllIlIlllIllIllIIIIIII", RAW="IlllIIllIlIllIIllIIIIlIlIllIlIIlllIIIIlIIIIIIIIIIlIlIIlllIllIlIlIlIllIIllIIlIIlIllllI";
    static final class Sentinel extends RuntimeException {}
    static Run active;
    public static final class Anchor {
        final BlockPos position;
        Anchor(BlockPos pos){position=pos;}
    }
    public record Marker(BlockPos pos, Vec3 center, Action kind) {}
    public enum Action { WALK }
    public static final class Ground {
        public static final Ground INSTANCE=new Ground();
        public Vec3 g(BlockPos pos){
            active.event("ground",pos.toShortString());
            return new Vec3(pos.getX()+.5,pos.getY()+.75,pos.getZ()+.5);
        }
    }
    public static final class Reach {
        public static final Reach INSTANCE=new Reach();
        public double i(){active.event("reach","");return active.distance;}
    }
    public static long time(){active.event("time","");return 654321L;}
    public static BlockPos target(Anchor e){active.event("target","");return e.position;}
    public static List<?> steps(List<?> nodes)throws Exception{
        StringBuilder route=new StringBuilder();
        for(Object n:nodes)route.append(active.state.describe(n)).append(",");
        active.event("steps",route.toString());
        return new ArrayList<>(nodes);
    }
    public static List<?> finish(List<?> nodes) {
        active.event("finish",Integer.toString(nodes.size()));
        active.returned=List.of("reduced",nodes.size());return active.returned;
    }
    public static void report(boolean success,int count){active.event("report",success+"/"+count);}
    static class World extends Long2ByteOpenHashMap {
        final Long2ByteOpenHashMap surface=new Long2ByteOpenHashMap();
        int queries;
        long order;
        @Override public byte get(long key){
            queries++;order=31*order+key;
            if(queries==1)active.event("read",Long.toString(key));
            if(queries>1000000)throw new AssertionError("unbounded lookup");
            if(!containsKey(key))put(key,surface.get(key));
            return super.get(key);
        }
        @Override public void clear(){
            active.event("clear",Integer.toString(size()));super.clear();
        }
    }
    static final Remapper remap=new Remapper(ASM9) {
        public String map(String s) {
            return switch(s){
                case DEST -> SELF+"$Anchor";
                case POINT -> SELF+"$Marker";
                case KIND -> SELF+"$Action";
                case T -> SELF+"$Ground";
                case REACH -> SELF+"$Reach";
                case CHUNK -> "java/lang/Object";
                default -> s;
            };
        }
        public String mapFieldName(String owner,String name,String desc){
            if((owner.equals(T)||owner.equals(REACH))&&name.equals("IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI"))return "INSTANCE";
            if(owner.equals(KIND)&&name.equals("IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl"))return "WALK";
            return name;
        }
    };
    static ClassNode read(byte[] b){
        ClassNode c=new ClassNode();new ClassReader(b).accept(c,ClassReader.SKIP_DEBUG);return c;
    }
    static void proxy(ClassNode c,String method,String desc,String sink) {
        MethodVisitor m=c.visitMethod(ACC_PUBLIC,method,desc,null,null);
        m.visitCode();int i=1;
        for(org.objectweb.asm.Type arg:org.objectweb.asm.Type.getArgumentTypes(desc)){
            m.visitVarInsn(arg.getOpcode(ILOAD),i);i+=arg.getSize();
        }
        m.visitMethodInsn(INVOKESTATIC,SELF,sink,desc,false);
        m.visitInsn(org.objectweb.asm.Type.getReturnType(desc).getOpcode(IRETURN));
        m.visitMaxs(4,i);m.visitEnd();
    }
    static NeighborScoreProbe.Loader loader(Path path)throws Exception {
        var loader=new NeighborScoreProbe.Loader(path,false);
        try(JarFile jar=new JarFile(path.toFile())){
            for(String name:new String[]{G,P}){
                String key=name.replace('/','.');
                ClassNode c=read(loader.definitions.get(key)),full;
                try(var data=jar.getInputStream(jar.getJarEntry(name+".class"))){
                    full=read(data.readAllBytes());
                }
                List<String> keys=name.equals(G)?List.of(READY,STAMP,CURRENT,CX,CZ,LIMIT,RAW):List.of("c");
                for(FieldNode f:full.fields)if(keys.contains(f.name))
                    c.fields.add(new FieldNode(ACC_PUBLIC|ACC_STATIC,f.name,f.desc,null,null));
                if(name.equals(P)&&c.fields.stream().noneMatch(f->f.name.equals("c")))
                    throw new AssertionError("packed field missing");
                Set<String> needed=new HashSet<>(name.equals(G)?
                        List.of("a"+SEARCH,"a"+CHAIN,"m()V"):List.of("a("+BP+")J","e(J)"+BP));
                for(MethodNode m:full.methods)if(needed.remove(m.name+m.desc)){
                    c.methods.add(m);
                    if(!m.desc.equals(SEARCH))continue;
                    for(var insn:m.instructions){
                        if(insn instanceof MethodInsnNode call && call.owner.equals("java/lang/System") && call.name.equals("currentTimeMillis")){
                            call.owner=SELF;call.name="time";
                        }
                        if(insn instanceof InvokeDynamicInsnNode dyn)for(Object arg:dyn.bsmArgs)
                            if(arg instanceof Handle h&&h.getOwner().equals(G) && c.methods.stream().noneMatch(v->v.name.equals(h.getName())&&v.desc.equals(h.getDesc())))
                                c.methods.add(full.methods.stream().filter(v->v.name.equals(h.getName())&&v.desc.equals(h.getDesc())).findFirst().orElseThrow());
                    }
                }
                if(!needed.isEmpty())throw new AssertionError("missing "+needed);
                if(name.equals(G)){
                    proxy(c,"a","(L"+DEST+";)"+BP,"target");
                    proxy(c,"b","("+L+")"+L,"steps");
                    proxy(c,"c","("+L+")"+L,"finish");
                    proxy(c,"a","(ZI)V","report");
                }
                var writer=new ClassWriter(ClassWriter.COMPUTE_MAXS);
                c.accept(new ClassRemapper(writer,remap));
                loader.definitions.put(key,writer.toByteArray());
            }
        }
        return loader;
    }
    record Input(String type,int seed,int pattern,boolean stats,boolean ready,String fail,int mode){}
    static final class Run {
        final NeighborScoreProbe.Run state;
        final Method request,feet,head;
        final NeighborScoreProbe.Run clearState;
        final List<String> events=new ArrayList<>();
        final World map=new World();
        final Sentinel error=new Sentinel();
        final List<String> previous=List.of("old");
        double distance;
        List<?> returned;
        String fail;
        Run(Path p)throws Exception{
            state=new NeighborScoreProbe.Run(loader(p));
            request=NeighborScoreProbe.method(state.solver,"a",Object.class,BlockPos.class,boolean.class);
            clearState=new NeighborScoreProbe.Run(p,true);
            feet=NeighborScoreProbe.method(clearState.solver,"c",long.class);
            head=NeighborScoreProbe.method(clearState.solver,"d",long.class);
        }
        String clearance(int mode,byte code)throws Exception {
            long packed=NeighborScoreProbe.key(-151,91,121);
            clearState.guard.invoke(null,mode);
            clearState.area.reset();clearState.area.put(packed,code);
            Object low=feet.invoke(clearState.grid,packed);
            Object high=head.invoke(clearState.grid,packed);
            if(!clearState.area.reads.equals(List.of(packed,packed)))throw new AssertionError("clearance lookups");
            return low+"/"+high;
        }
        Object get(String key)throws Exception{return state.solver.getField(key).get(null);}
        String sizes()throws Exception{
            return state.count.invoke(state.queue)+"/"+state.closed.size()+"/"+state.costs.size()+"/"
                    +state.heuristics.size()+"/"+state.surroundings.size();
        }
        void event(String phase,String value){
            events.add(phase+"="+value);
            if(phase.equals(fail))throw error;
        }
        static long id(BlockPos p){return NeighborScoreProbe.key(p.getX(),p.getY(),p.getZ());}
        void world(Input test,BlockPos start,BlockPos end)throws Exception{
            map.surface.clear();
            int pattern=test.pattern();
            map.surface.put(id(start),(byte)(pattern==2?2:1));
            if(pattern==1||pattern==2||pattern==3){
                for(int i=1;i<=6;i++)
                    map.surface.put(id(start.offset(i,pattern==3?0:1,0)),(byte)1);
                return;
            }
            if(pattern==4){
                state.set("llIlIIllIIllIIlIIlIlIlIIlIlllIlIlIIIIllIlllIlIllIIlIIIIIIIlIIllllIIIIlIIllIlIIIIIllll",true);
                state.links.put(id(start),List.of(id(end)));
                map.surface.put(id(end),(byte)1);
                return;
            }
            if(pattern==0)return;
            var rng=new SplittableRandom(190014L+test.seed());
            for(int x=-1;x<=7;x++)for(int z=-2;z<=5;z++){
                if(x==0&&z==0)continue;
                if(rng.nextInt(6)==0)continue;
                int y=pattern==5?0:rng.nextInt(-2,2);
                byte k=switch(rng.nextInt(10)){
                    case 0 -> 2;case 1 -> 3;case 2 -> 4;case 3 -> 5;
                    case 4 -> (byte)rng.nextInt(7,15);default -> 1;
                };
                map.surface.put(id(start.offset(x,y,z)),k);
            }
            map.surface.put(id(end),(byte)1);
        }
        String run(Input test)throws Exception{
            active=this;
            state.reset();
            events.clear();fail="";returned=null;
            state.set(CACHE,map);
            map.clear();map.queries=0;map.order=0;events.clear();
            state.set(READY,test.ready());state.set(STAMP,-125L);
            state.set(GOAL,-77L);state.set(CURRENT,new Object());state.set(CX,-9);state.set(CZ,62);
            state.set(LIMIT,-34.5);state.set(RAW,previous);
            // If the entry guard returns early these three sentinels have to survive.
            state.costs.put(-5L,19);state.heuristics.put(-6L,33);state.surroundings.put(-9L,10);
            distance=5.25+test.seed()%12;
            BlockPos base=new BlockPos(test.seed()*11-16,91+test.seed()%7,17-test.seed()*9);
            BlockPos goal=switch(test.pattern()){
                case 0 -> base;
                case 1,2 -> base.offset(5,1,0);
                case 3 -> base.offset(6,0,0);
                case 4 -> base.offset(10,34,18);
                default -> base.offset(6,0,3);
            };
            world(test,base,goal);
            Object destination=switch(test.type()){
                case "null" -> null;
                case "anchor" -> new Anchor(goal);
                case "unresolved" -> new Anchor(null);
                case "unknown" -> "not-a-target";
                default -> goal;
            };
            if(test.type().equals("no-start"))base=null;
            fail=test.fail();
            state.guard.invoke(null,test.mode());
            String status;
            try{
                Object result=request.invoke(state.grid,destination,base,test.stats());
                if(result==null)status="no-path";
                else if(result==returned)status="returned-final";
                else throw new AssertionError("wrong result identity "+result);
            }catch(InvocationTargetException wrapped){
                Throwable cause=wrapped.getCause();
                if(cause==error)status="propagated-"+fail;
                else if((test.type().equals("null")||test.type().equals("no-start"))&&cause instanceof NullPointerException)
                    status=cause.getClass().getName()+":"+cause.getMessage().substring(cause.getMessage().lastIndexOf(' ')+1);
                else if(test.mode()!=0 && (cause instanceof ClassCastException||cause instanceof NullPointerException))
                    status=cause.getClass().getName();
                else throw wrapped;
            }
            Object history=get(RAW);
            String snap=history==previous?"same":String.valueOf(history);
            return status+"|"+events+"|"+snap+"|"+sizes()+"|"+get(GOAL)+"/"+get(STAMP)+"/"+get(CX)+"/"+get(CZ)
                 +"/"+(get(CURRENT)==null)+"/"+get(LIMIT)+"|"+map.queries+"/"+map.order+"/"+map.size();
        }
    }
    public record Trace(int cases,String sha256,int success,int noPath,int errors){}
    static final class Matrix {
        final Run base,current;
        final MessageDigest digest=MessageDigest.getInstance("SHA-256");
        int cases,success,noPath,errors,changed;
        Matrix(Path a,Path b)throws Exception{base=new Run(a);current=b==null?null:new Run(b);}
        void sample(Input test)throws Exception{
            String ref=base.run(test);
            if(test.type().equals("block")&&test.ready()&&test.mode()==0&&test.fail().isEmpty()&&test.pattern()<5){
                boolean expect=test.pattern()!=2;
                if(ref.startsWith("returned-final")!=expect)throw new AssertionError("Unexpected control "+test+" "+ref);
            }
            if(ref.startsWith("returned-final"))success++;
            else if(ref.startsWith("no-path"))noPath++;
            else errors++;
            if(current!=null){
                String got=current.run(test);
                if(!ref.equals(got)&&changed++<3){
                    int i=0;
                    while(i<Math.min(ref.length(),got.length())&&ref.charAt(i)==got.charAt(i))i++;
                    System.out.println("difference "+test+" at "+i+" expected "+shorten(ref,i)+" got "+shorten(got,i));
                }
            }
            digest.update((test+"|"+ref+"\n").getBytes(StandardCharsets.UTF_8));cases++;
        }
        static String shorten(String s,int pos){return s.substring(Math.max(0,pos-16),Math.min(s.length(),pos+84));}
        Trace all()throws Exception{
            for(boolean ready:new boolean[]{true,false})for(boolean stats:new boolean[]{false,true})
                for(String kind:List.of("block","anchor","unresolved","unknown","null","no-start"))
                    for(int pattern=0;pattern<5;pattern++)sample(new Input(kind,5,pattern,stats,ready,"",0));
            for(String phase:List.of("time","target","reach","clear","read","ground","steps","finish","report"))
                for(int pattern=0;pattern<5;pattern++)
                    sample(new Input("anchor",25,pattern,true,true,phase,0));
            for(String kind:List.of("block","anchor","unresolved","unknown"))
                for(boolean stats:new boolean[]{false,true})sample(new Input(kind,3,0,stats,false,"",1));
            for(int seed=0;seed<384;seed++)sample(new Input(seed%3==0?"anchor":"block",seed,5+(seed%2),seed%4==0,true,"",0));
            for(int mode:new int[]{0,1,-17})for(int code=-128;code<=127;code++){
                String value=base.clearance(mode,(byte)code);
                if(current!=null&&!value.equals(current.clearance(mode,(byte)code))&&changed++<3)
                    System.out.println("clearance "+mode+"/"+code+" reference="+value+" rebuilt="+current.clearance(mode,(byte)code));
                digest.update((mode+"|"+code+"|"+value+"\n").getBytes(StandardCharsets.UTF_8));
                cases++;
            }
            Trace t=new Trace(cases,HexFormat.of().formatHex(digest.digest()),success,noPath,errors);
            if(current!=null)System.out.println(t+" differences="+changed);
            if(changed!=0||success<10||noPath<10||errors<10)throw new AssertionError(t);
            return t;
        }
    }
    public static Trace compare(Path first,Path second)throws Exception{return new Matrix(first,second).all();}
    public static void main(String[] args)throws Exception{
        Trace trace=compare(Path.of(args[0]),Path.of(args[1]));
        System.out.println("PASS "+trace.cases()+" primary search and clearance checks");
    }
}
