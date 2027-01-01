import java.io.PrintStream;
import java.lang.reflect.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.Path;
import java.security.MessageDigest;
import java.util.*;
import java.util.jar.JarFile;
import it.unimi.dsi.fastutil.longs.Long2ByteOpenHashMap;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.*;
import net.minecraft.world.level.chunk.status.ChunkStatus;
import net.minecraft.world.level.material.FluidState;
import org.objectweb.asm.*;
import org.objectweb.asm.commons.ClassRemapper;
import org.objectweb.asm.commons.Remapper;
import org.objectweb.asm.tree.*;
import static org.objectweb.asm.Opcodes.*;

/** Cached and absent chunks with the game's actual block states. Retain both
 * map constructors including the distinct defaults and the archive's signed
 * position codec. Client and chunk access are test boundaries. */
public final class PackedChunkProbe {
    static final PrintStream OUT=System.out;
    static final String GRID="me/octo/client/utils/player/pathfinder/IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI", MAP="it/unimi/dsi/fastutil/longs/Long2ByteOpenHashMap";
    static final Remapper NAMES=new Remapper(ASM9){
        @Override public String map(String name){
            return switch(name){
                case "net/minecraft/client/Minecraft"->"PackedChunkProbe$Game";
                case "net/minecraft/client/multiplayer/ClientLevel"->"PackedChunkProbe$Level";
                case "net/minecraft/world/level/chunk/ChunkAccess"->"PackedChunkProbe$Chunk";
                default->name;
            };
        }
        @Override public String mapFieldName(String owner,String name,String desc){
            if(owner.equals(GRID))return SnowRouteProbe.GRID_FIELDS.getOrDefault(name,name);
            return name;
        }
    };
    static void check(boolean ok,Object reason){if(!ok)throw new AssertionError(reason);}
    static final class Fail extends RuntimeException {}
    static final Fail FAULT=new Fail();
    static Game client;
    static ArrayList<String> events;
    static int fail,fetch;
    static boolean absent,noState;
    static BlockState state;
    static void event(String op){events.add(op);if(events.size()==fail)throw FAULT;}
    public static Game access(){event("client");return client;}
    public static class Game {public Level level;}
    public static class Level implements BlockGetter {
        public int getHeight(){return 384;}
        public int getMinY(){return -64;}
        public BlockEntity getBlockEntity(BlockPos pos){return null;}
        public FluidState getFluidState(BlockPos pos){return getBlockState(pos).getFluidState();}
        public BlockState getBlockState(BlockPos p){event("neighbor:"+p.asLong());return Blocks.AIR.defaultBlockState();}
        public Chunk getChunk(int x,int z,ChunkStatus status,boolean create){
            check(status==ChunkStatus.FULL&&!create,status);
            event("fetch:"+x+"/"+z);fetch++;
            return absent?null:new Chunk(fetch);
        }
    }
    public record Chunk(int number){
        public BlockState getBlockState(BlockPos p){
            event("state:"+number+"/"+p.asLong());
            return noState?null:state;
        }
    }

    // The two field initializers are straight-line allocations. Reject changes
    // to their shape instead of supplying the expected defaults in test code.
    static void addMaps(MethodNode init,ClassNode out){
        MethodNode make=new MethodNode(ACC_PUBLIC|ACC_STATIC,"newMaps","()V",null,null);
        for(String field:List.of("IIlllllIlIlIIIIIlIIlllllIIIIllIlIIIIllIIllIIIIllIIIIIIIIlllIllIllIlIllIIlllIlllIlIlll","lIlIllIlIlIIlIllIlllllIlIllIlIIllIlIIIIlllIIIIlIIIIIlllIIIlIIIIlIIIIllllllIIIIllIIllI")){
            List<AbstractInsnNode> selected=new ArrayList<>();
            boolean found=false;
            for(var ins:init.instructions){
                if(ins instanceof TypeInsnNode t&&t.getOpcode()==NEW&&t.desc.equals(MAP))selected.clear();
                if(ins.getOpcode()>=0)selected.add(ins);
                if(ins instanceof FieldInsnNode f&&f.getOpcode()==PUTSTATIC&&f.owner.equals(GRID)&&f.name.equals(field)){
                    found=true;break;
                }
            }
            check(found&&selected.getFirst() instanceof TypeInsnNode t&&t.getOpcode()==NEW&&t.desc.equals(MAP),field);
            for(var ins:selected){
                if(ins instanceof MethodInsnNode call)
                    check(call.owner.equals(MAP)&&Set.of("<init>()V","defaultReturnValue(B)V").contains(call.name+call.desc),field);
                else check(Set.of(NEW,DUP,ASTORE,ALOAD,ISTORE,ICONST_0,ICONST_M1,PUTSTATIC).contains(ins.getOpcode()),field+"/"+ins.getOpcode());
                make.instructions.add(ins.clone(Map.of()));
            }
        }
        make.instructions.add(new InsnNode(RETURN));out.methods.add(make);
    }
    record Step(int x,int y,int z,BlockState block,boolean missing,int stored,int guard,int failAt){
        long key(){return NeighborScoreProbe.key(x,y,z);}
    }
    record Result(Integer value,String error,int lastX,int lastZ,long cursor,int chunk,int entries,
                  Integer entry,List<String> log){
        int calls(String prefix){return(int)log.stream().filter(s->s.startsWith(prefix)).count();}
        String brief(){return value+" "+error+" chunk="+lastX+","+lastZ+" id="+chunk+" cache="+entry;}
    }
    static final class Side {
        final Class<?> grid;
        final Method lookup,classify,mode,make;
        final Object path;
        final Map<String,Field> fields=new HashMap<>();
        final Game game=new Game();
        int requests;
        Long2ByteOpenHashMap primary,stored;
        Side(Path file)throws Exception{
            var loader=new NeighborScoreProbe.Loader(file,false);
            try(var jar=new JarFile(file.toFile())){
                ClassNode src=SnowRouteProbe.read(jar,GRID);
                ClassNode c=SnowRouteProbe.base(src,SnowRouteProbe.GRID_FIELDS.keySet());
                for(String m:List.of("e(J)B","a(Lnet/minecraft/world/level/block/state/BlockState;Lnet/minecraft/core/BlockPos;)B","i()Lnet/minecraft/client/multiplayer/ClientLevel;")){
                    int n=m.indexOf('(');
                    c.methods.add(SnowRouteProbe.require(src,m.substring(0,n),m.substring(n)));
                }
                addMaps(SnowRouteProbe.require(src,"<clinit>","()V"),c);
                var b=c.visitMethod(ACC_PUBLIC,"a","()Lnet/minecraft/client/Minecraft;",null,null);
                b.visitCode();b.visitMethodInsn(INVOKESTATIC,"PackedChunkProbe","access","()Lnet/minecraft/client/Minecraft;",false);
                b.visitInsn(ARETURN);b.visitMaxs(1,1);b.visitEnd();
                var writer=new ClassWriter(ClassWriter.COMPUTE_MAXS);
                c.accept(new ClassRemapper(writer,NAMES));
                check(loader.definitions.put(GRID.replace('/','.'),writer.toByteArray())!=null,GRID);
            }
            var codec=loader.type(NeighborScoreProbe.PACK);
            codec.getField("IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI").set(null,codec.getConstructor().newInstance());
            NeighborScoreProbe.verifyCoordinates(loader,codec);
            Class<?> bounds=loader.type(NeighborScoreProbe.A);
            mode=NeighborScoreProbe.method(bounds,"b",int.class);
            grid=loader.type(GRID);path=grid.getConstructor().newInstance();
            for(String key:SnowRouteProbe.GRID_FIELDS.values())fields.put(key,grid.getField(key));
            lookup=NeighborScoreProbe.method(grid,"e",long.class);
            classify=NeighborScoreProbe.method(grid,"a",BlockState.class,BlockPos.class);
            make=grid.getMethod("newMaps");
            reset(false);
        }
        Object get(String name)throws Exception{return fields.get(name).get(null);}
        void set(String name,Object v)throws Exception{fields.get(name).set(null,v);}
        void reset(boolean existing)throws Exception{
            make.invoke(null);
            primary=(Long2ByteOpenHashMap)get("cache");stored=(Long2ByteOpenHashMap)get("stored");
            check(primary.defaultReturnValue()==-1&&stored.defaultReturnValue()==0,"map defaults");
            game.level=new Level();requests=0;
            set("chunk",existing?new Chunk(-7):null);
            set("lastX",Integer.MAX_VALUE);set("lastZ",Integer.MAX_VALUE);
            set("cursor",new BlockPos.MutableBlockPos(5,6,7));
        }
        Result run(Step x,boolean direct)throws Exception{
            events=new ArrayList<>();client=game;absent=x.missing;state=x.block;noState=state==null;
            fail=x.failAt;fetch=requests;mode.invoke(null,x.guard);
            long pos=x.key();if(x.stored>=0)stored.put(pos,(byte)x.stored);
            String fault="ok";Integer value=null;
            try{
                byte b=direct?(Byte)classify.invoke(path,state,new BlockPos(x.x,x.y,x.z)):(Byte)lookup.invoke(path,pos);
                value=(int)b;
            }catch(InvocationTargetException ex){
                Throwable cause=ex.getCause();
                if(cause==FAULT)fault="injected";
                else if(cause instanceof NullPointerException&&(noState||game.level==null||x.guard!=0&&get("chunk")==null))
                    fault=noState?"state":game.level==null?"level":"chunk";
                else throw ex;
            }
            requests=fetch;
            Chunk chunk=(Chunk)get("chunk");
            return new Result(value,fault,(int)get("lastX"),(int)get("lastZ"),((BlockPos)get("cursor")).asLong(),
                    chunk==null?0:chunk.number,primary.size(),primary.containsKey(pos)?(int)primary.get(pos):null,List.copyOf(events));
        }
    }
    record Material(BlockState state,int expected){}
    static List<Material> materials(){
        var list=new ArrayList<Material>();
        var slab=Blocks.OAK_SLAB.defaultBlockState().setValue(SlabBlock.TYPE,SlabType.BOTTOM);
        var stair=Blocks.OAK_STAIRS.defaultBlockState().setValue(StairBlock.HALF,Half.BOTTOM);
        var gate=Blocks.OAK_FENCE_GATE.defaultBlockState();
        list.add(new Material(Blocks.AIR.defaultBlockState(),0));
        list.add(new Material(Blocks.STONE.defaultBlockState(),1));
        list.add(new Material(Blocks.WATER.defaultBlockState(),5));
        list.add(new Material(Blocks.LAVA.defaultBlockState(),5));
        list.add(new Material(Blocks.TORCH.defaultBlockState(),0));
        list.add(new Material(slab,2));
        list.add(new Material(slab.setValue(SlabBlock.TYPE,SlabType.TOP),1));
        list.add(new Material(slab.setValue(SlabBlock.TYPE,SlabType.DOUBLE),1));
        list.add(new Material(slab.setValue(SlabBlock.WATERLOGGED,true),5));
        list.add(new Material(stair,3));
        list.add(new Material(stair.setValue(StairBlock.HALF,Half.TOP),1));
        list.add(new Material(Blocks.GREEN_CARPET.defaultBlockState(),4));
        list.add(new Material(Blocks.OAK_FENCE.defaultBlockState(),6));
        list.add(new Material(gate,6));
        list.add(new Material(gate.setValue(FenceGateBlock.OPEN,true),0));
        list.add(new Material(Blocks.COBBLESTONE_WALL.defaultBlockState(),6));
        list.add(new Material(Blocks.SNOW_BLOCK.defaultBlockState(),1));
        for(int layers=1;layers<=8;layers++)list.add(new Material(SnowRouteProbe.snow(layers),layers==1?0:6+layers));
        return List.copyOf(list);
    }
    public record Trace(int cases,int direct,int fetched,int chunks,int cached,int fallback,int alternate,int faults,
                        int differences,int answers,int memory,String sha256){}
    static final class Check {
        final Side a,b;
        final MessageDigest digest=MessageDigest.getInstance("SHA-256");
        final List<Material> forms=materials();
        final Map<String,Integer> changed=new TreeMap<>();
        int cases,direct,fetched,chunks,cached,fallback,alternate,faults,differences,answers,memory;
        Check(Path first,Path second)throws Exception{a=new Side(first);b=second==null?null:new Side(second);}
        void reset(boolean existing)throws Exception{a.reset(existing);if(b!=null)b.reset(existing);}
        Result compare(String group,Step x,boolean one)throws Exception{
            boolean hit=!one&&x.guard==0&&a.primary.get(x.key())!=-1;
            Result ref=a.run(x,one),next=b==null?ref:b.run(x,one);cases++;
            if(one)direct++;
            if(!ref.equals(next)){
                differences++;
                if(!Objects.equals(ref.value,next.value)||!ref.error.equals(next.error))answers++;
                if(ref.lastX!=next.lastX||ref.lastZ!=next.lastZ||ref.chunk!=next.chunk||ref.cursor!=next.cursor
                    ||ref.entries!=next.entries||!Objects.equals(ref.entry,next.entry))memory++;
                if(changed.merge(group,1,Integer::sum)==1)OUT.println("first "+group+" "+ref.brief()+" vs "+next.brief());
            }
            if(x.guard!=0)alternate++;
            fetched+=ref.calls("fetch:");chunks+=ref.calls("state:");
            if(hit&&ref.error.equals("ok"))cached++;
            if(!one&&ref.error.equals("ok")&&!hit&&(ref.chunk==0||x.guard!=0))fallback++;
            if(!ref.error.equals("ok"))faults++;
            digest.update((group+"/"+x.key()+"/"+ref+"\n").getBytes(StandardCharsets.UTF_8));return ref;
        }
        void materialsAndEdges()throws Exception{
            for(int guard:new int[]{0,1,-3})for(var m:forms){
                reset(false);
                var x=new Step(-17,-1,-1,m.state,false,-1,guard,0);
                Result r=compare("material",x,true);
                int expected=guard==0?m.expected:m.state.getBlock() instanceof SlabBlock?1:0;
                check(Objects.equals(r.value,expected),m+" "+r);
                if(guard!=0)check(r.log.isEmpty(),r);
            }
            for(int x:new int[]{-33554432,-33,-32,-17,-16,-15,-1,0,15,16,17,33554431})
                for(int y:new int[]{-2048,-1,0,2047})for(int z:new int[]{-17,-16,-1,16,33554431}){
                    reset(false);
                    Material m=forms.get(Math.floorMod(x+y+z,forms.size()));
                    var s=new Step(x,y,z,m.state,false,12,0,0);
                    Result live=compare("live",s,false);
                    check(live.value==m.expected&&live.lastX==(x>>4)&&live.lastZ==(z>>4)
                        &&live.cursor==new BlockPos(x,y,z).asLong()&&live.chunk==1,live);
                    Result hit=compare("hit",new Step(x,y,z,null,true,4,0,0),false);
                    check(hit.log.isEmpty()&&hit.value==m.expected,hit);
                }
        }
        void missing()throws Exception{
            BlockState wet=forms.get(8).state;
            reset(false);
            Result p=compare("empty",new Step(-17,-1,-1,wet,true,-1,0,0),false);
            Result q=compare("saved",new Step(-17,-1,-1,wet,false,6,0,0),false);
            Result r=compare("same",new Step(-17,-2,-1,wet,false,6,0,0),false);
            Result s=compare("cross",new Step(-16,-2,-1,wet,false,6,0,0),false);
            check(p.value==0&&p.calls("fetch:")==1&&p.chunk==0&&p.lastX==-2&&p.lastZ==-1,p);
            check(q.value==0&&q.log.isEmpty(),q);
            check(r.value==6&&r.log.isEmpty()&&r.chunk==0,r);
            check(s.value==5&&s.calls("fetch:")==1&&s.chunk==2,s);
            OUT.println("cross "+p.brief()+" -> "+q.value+" -> "+r.value+" -> "+s.brief());
            Random rng=new Random(63023);
            for(int scene=0;scene<144;scene++){
                reset(false);
                int x=rng.nextInt(-10,11)*16-1,z=rng.nextInt(-10,11)*16;
                for(int j=0;j<26;j++){
                    Material m=forms.get(rng.nextInt(forms.size()));
                    int y=rng.nextInt(-3,4);
                    int dx=j<3?0:rng.nextInt(-1,2),dz=j<3?0:rng.nextInt(-1,2);
                    Step point=new Step(x+dx,y,z+dz,m.state,rng.nextBoolean(),rng.nextInt(-1,16),0,0);
                    compare("sequence",point,false);
                }
            }
        }
        void otherMode()throws Exception{
            for(int guard:new int[]{1,-2})for(boolean existing:new boolean[]{false,true})
                for(int init:new int[]{-128,-1,0,1,15,16,17,127})for(var m:forms){
                    reset(existing);
                    Step s=new Step(-17,64,16,m.state,false,6,guard,0);
                    a.primary.put(s.key(),(byte)init);if(b!=null)b.primary.put(s.key(),(byte)init);
                    Result r=compare("alternate",s,false);
                    check(r.lastX==Integer.MAX_VALUE&&r.lastZ==(init>>4)&&r.cursor==new BlockPos(5,6,7).asLong(),r);
                    if(existing)check(r.value==6&&r.calls("state:")==1,r);
                    else check(r.error.equals("chunk")&&r.entry==init,r);
                }
        }
        void failures()throws Exception{
            for(var m:forms){
                Step s=new Step(-17,0,16,m.state,false,0,0,0);
                reset(false);
                int n=compare("base",s,false).log.size();
                for(int i=1;i<=n;i++){
                    reset(false);
                    Result r=compare("fault",new Step(s.x,s.y,s.z,m.state,false,0,0,i),false);
                    check("injected".equals(r.error)&&r.entry==null,r);
                    Result retry=compare("retry",s,false);
                    check(retry.value==m.expected,retry);
                }
            }
            reset(false);
            Result bad=compare("nullState",new Step(0,0,0,null,false,8,0,0),false);
            check("state".equals(bad.error)&&bad.entry==null,bad);
            reset(false);
            a.game.level=null;if(b!=null)b.game.level=null;
            Result noWorld=compare("nullLevel",new Step(1,2,3,forms.get(3).state,false,5,0,0),false);
            check("level".equals(noWorld.error)&&noWorld.entry==null,noWorld);
        }
        Trace all()throws Exception{
            materialsAndEdges();missing();otherMode();failures();
            Trace t=new Trace(cases,direct,fetched,chunks,cached,fallback,alternate,faults,differences,answers,memory,
                HexFormat.of().formatHex(digest.digest()));
            OUT.println("changed "+changed);OUT.println(t);check(differences==0,t);return t;
        }
    }
    public static Trace chunks(Path first,Path second)throws Exception{return new Check(first,second).all();}
    public static void main(String... args)throws Exception{
        net.minecraft.SharedConstants.tryDetectVersion();net.minecraft.server.Bootstrap.bootStrap();
        chunks(Path.of(args[0]),Path.of(args[1]));
        OUT.println("PASS packed terrain classification, chunk boundaries, missing maps and retries");
    }
}
