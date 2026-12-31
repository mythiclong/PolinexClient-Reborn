import java.lang.reflect.*;
import java.nio.file.Path;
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
import net.minecraft.world.phys.Vec3;
import org.objectweb.asm.*;
import org.objectweb.asm.commons.ClassRemapper;
import org.objectweb.asm.commons.Remapper;
import org.objectweb.asm.tree.*;
import static org.objectweb.asm.Opcodes.*;

/**
 * Real Minecraft block states, voxel shapes, snow layers and collision checks.
 * Project terrain height, packed positions, chunk classification and both route
 * consumers. Only client, chunk storage, guard state and input maps are fixtures.
 * Route smoothing is out of scope and disabled by the actual call argument.
 */
public final class SnowRouteProbe {
    static final String SELF="SnowRouteProbe", U="me/octo/client/utils/", P=U+"player/pathfinder/";
    static final String TERRAIN=U+"lIllIIlIlIlIlllllIlIIIIlIIlllllllIlllIllIIIlllIIlIIlIllllllllIlIlIlllIlIIIIllIlIIIllI", MATH=U+"IlIIIllIllIIIIIIIIllIIIIIlIlIIIlIllIlllIlIlIlIIIllIlIIIlIIlIlIllIllIIlllIlllIllllIlIl", PACK=U+"IIllIIIIllIlIIIlIIIIlIIlIIllIlIIlIIlIlIlIlIIIIlllIIIIlIllllIlIllIIIIIIlllIlllIIIIllII", GRID=P+"IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI", CONVERT=P+"llllIllIIlllIllIIlllIllIIIIlIlIIIIIllIIIlIlllIIllIIllllllIlIlllIIIllIlIIlIlIIllIIIIll";
    static final String POINT=P+"IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll$llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll", KIND=P+"IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll$IIlllIlIIIlllllllIIlllllIIIlIIllIIlllIlllllIIlIllllIIlllIIllllIIlIlIllllIllIlllllIlll";
    static final String MC="net/minecraft/client/Minecraft", LEVEL="net/minecraft/client/multiplayer/ClientLevel";
    static final String B="Lnet/minecraft/core/BlockPos;", V="Lnet/minecraft/world/phys/Vec3;", L="Ljava/util/List;";
    static final String S="Lnet/minecraft/world/level/block/state/BlockState;", C="L"+LEVEL+";";
    static final BlockPos START=new BlockPos(10,127,71);
    static final Map<String,Class<?>> TYPES=Map.of(
        MC,Client.class,LEVEL,Level.class,"net/minecraft/world/level/chunk/ChunkAccess",Chunk.class,
        U+"llIIlIllllIllllIlIIIlllIllllIlllIlIllIIIIlIlIlllIIIllIIlllIIllllIlllIIIllIlIIIIIIIlll",Guard.class,GRID+"$llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll",Guard.class);
    static final Map<String,String> GRID_FIELDS=Map.of("IIlllllIlIlIIIIIlIIlllllIIIIllIlIIIIllIIllIIIIllIIIIIIIIlllIllIllIlIllIIlllIlllIlIlll","cache","lIlIllIlIlIIlIllIlllllIlIllIlIIllIlIIIIlllIIIIlIIIIIlllIIIlIIIIlIIIIllllllIIIIllIIllI","stored","IIllIlIlIIIIIIIIIlIlIlIIllllIIlllIlllIlIIIlIllIIIIIlllIIIlllIIIIllIlIlllIlIIllIIIlIlI","cursor",
        "IIIllIllIllllIIlIIIIIIIlIlIIllIIlIlIIlIIlIllIllIIIlIIllIIlllIlIlllIlllIlIlIlIllIIIIII","chunk","IIllllIllIlIIIIIllIIllIlllIIlIIIIlIllIIlllllIIlllIIIllIlllIIlIlIIlIIlIIIlIIlllIlIIIII","lastX","lIIIIlllllIlIllIllllllllllllIIllIllIIlllllIlIIIlIlIIIIIIlIIllIIIIIlIIIllIIIIlIIlIIlII","lastZ");
    static final Remapper NAMES=new Remapper(ASM9){
        public String map(String name){
            Class<?> c=TYPES.get(name);
            return c==null?name:c.getName().replace('.','/');
        }
        public String mapFieldName(String owner,String name,String desc){
            if(owner.equals(GRID))return GRID_FIELDS.getOrDefault(name,name);
            if((owner.equals(TERRAIN)||owner.equals(PACK))&&name.equals("IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI"))return "INSTANCE";
            if(owner.equals(MATH)&&name.equals("IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl"))return "INSTANCE";
            return name;
        }
    };
    static final List<String> log=new ArrayList<>();
    static final Client client=new Client();
    static Sample sample;
    public static class Client {public Level level;}
    public static final class Guard {
        public static int c(){return sample.guard?1:0;}
        public static int d(){return sample.guard?0:1;}
        public static int j(){return 0;}
        public static int k(){return 1;}
    }
    public static final class Level implements BlockGetter {
        public int getHeight(){return 384;}
        public int getMinY(){return -64;}
        public BlockEntity getBlockEntity(BlockPos pos){return null;}
        public FluidState getFluidState(BlockPos pos){return getBlockState(pos).getFluidState();}
        public BlockState getBlockState(BlockPos p){
            log.add("state:"+p.asLong());
            if(sample.fail)throw new kotlin.NoWhenBranchMatchedException();
            if(sample.noState)return null;
            return sample.at(p);
        }
        public Chunk getChunk(int x,int z,ChunkStatus status,boolean create){
            if(status!=ChunkStatus.FULL||create)throw new AssertionError("unexpected chunk request");
            log.add("chunk:"+x+","+z);
            return new Chunk();
        }
    }
    public static final class Chunk {
        public BlockState getBlockState(BlockPos pos){
            log.add("cached:"+pos.asLong());
            return sample.at(pos);
        }
    }
    public static Client client(){log.add("client");return client;}
    public static void layer(){log.add("layer");}
    public static void shape(){log.add("shape");}
    static BlockState snow(int layers){return Blocks.SNOW.defaultBlockState().setValue(SnowLayerBlock.LAYERS,layers);}
    static final class Sample {
        final Map<BlockPos,BlockState> blocks=new HashMap<>();
        BlockPos pos=START;
        BlockPos[] line;
        boolean platform,guard=true,world=true,noState,fail;
        double limit=1.0;
        Sample at(BlockPos p,BlockState state){blocks.put(p.immutable(),state);return this;}
        BlockState at(BlockPos p){
            BlockState state=blocks.get(p);
            return state!=null?state:(platform&&p.getY()==pos.getY()-1?Blocks.STONE:Blocks.AIR).defaultBlockState();
        }
    }
    static ClassNode read(JarFile jar,String name) throws Exception {
        ClassNode c=new ClassNode();
        try(var s=jar.getInputStream(Objects.requireNonNull(jar.getJarEntry(name+".class"),name))){
            new ClassReader(s).accept(c,ClassReader.SKIP_DEBUG);
        }
        return c;
    }
    static MethodNode require(ClassNode c,String name,String desc) {
        var found=c.methods.stream().filter(m->m.name.equals(name)&&m.desc.equals(desc)).toList();
        if(found.size()!=1)throw new AssertionError(c.name+"."+name+desc+" matches "+found.size());
        return found.getFirst();
    }
    static ClassNode base(ClassNode src, Set<String> fields) {
        ClassNode c=new ClassNode();
        c.visit(src.version,ACC_PUBLIC|ACC_SUPER,src.name,null,"java/lang/Object",null);
        for(FieldNode f:src.fields)if(fields.contains(f.name)){
            c.fields.add(new FieldNode(ACC_PUBLIC|(f.access&ACC_STATIC),f.name,f.desc,null,null));
        }
        if(c.fields.size()!=fields.size())throw new AssertionError("unresolved fields for "+src.name);
        MethodVisitor m=c.visitMethod(ACC_PUBLIC,"<init>","()V",null,null);
        m.visitCode();m.visitVarInsn(ALOAD,0);
        m.visitMethodInsn(INVOKESPECIAL,"java/lang/Object","<init>","()V",false);
        m.visitInsn(RETURN);m.visitMaxs(1,1);m.visitEnd();
        return c;
    }

    static ClassNode body(JarFile jar,String name,Set<String> fields,String... methods)throws Exception{
        ClassNode src=read(jar,name),c=base(src,fields);
        for(int i=0;i<methods.length;i+=2)c.methods.add(require(src,methods[i],methods[i+1]));
        return c;
    }
    static void access(ClassNode c){
        MethodVisitor mv=c.visitMethod(ACC_PUBLIC,"a","()L"+MC+";",null,null);
        mv.visitCode();mv.visitMethodInsn(INVOKESTATIC,SELF,"client","()L"+MC+";",false);
        mv.visitInsn(ARETURN);mv.visitMaxs(1,1);mv.visitEnd();
    }
    static ClassNode terrain(JarFile jar)throws Exception{
        ClassNode c=body(jar,TERRAIN,Set.of("IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI"),"g","("+B+")"+V,"h","("+B+")D",
            "a","(Lkotlin/NoWhenBranchMatchedException;)Lkotlin/NoWhenBranchMatchedException;");
        access(c);
        for(MethodNode method:c.methods){
            for(var instruction:method.instructions.toArray()){
                if(instruction instanceof MethodInsnNode call&&(call.name.equals("getValue")||call.name.equals("getShape"))){
                    String ref=call.name.equals("getValue")?"layer":"shape";
                    method.instructions.insertBefore(call,new MethodInsnNode(INVOKESTATIC,SELF,ref,"()V",false));
                }
            }
        }
        return c;
    }
    static ClassNode grid(JarFile jar)throws Exception{
        ClassNode c=body(jar,GRID,GRID_FIELDS.keySet(),"a","("+B+")"+B,"a","("+S+B+")B",
                "e","(J)B","c","(J)Z","d","(J)Z","i","()"+C);
        access(c);
        return c;
    }
    static ClassNode convert(JarFile jar)throws Exception{
        ClassNode c=body(jar,CONVERT,Set.of(),"a","([JDDZ)"+L,"a","([JDD"+C+")"+L,"a","("+B+C+")Z");
        access(c);
        return c;
    }
    static ClassNode point(JarFile jar)throws Exception{
        ClassNode c=body(jar,POINT,Set.of("IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl","lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII","IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl"),
            "<init>","("+B+V+"L"+KIND+";)V","a","()"+B,"b","()"+V,"c","()L"+KIND+";");
        c.methods.removeIf(m->m.name.equals("<init>")&&m.desc.equals("()V"));
        return c;
    }
    static final class Loader extends ClassLoader {
        Loader(){super(SnowRouteProbe.class.getClassLoader());}
        Class<?> define(ClassNode c){
            ClassWriter cw=new ClassWriter(ClassWriter.COMPUTE_MAXS);
            c.accept(new ClassRemapper(cw,NAMES));
            byte[] bytes=cw.toByteArray();
            return defineClass(c.name.replace('/','.'),bytes,0,bytes.length);
        }
        Class<?> singleton(ClassNode c)throws Exception{
            Class<?> result=define(c);
            result.getField("INSTANCE").set(null,result.getConstructor().newInstance());
            return result;
        }
    }
    enum Entry { CENTER,HEIGHT,CLASSIFY,ROUTE,NEAREST }
    record Result(String value,List<String> events) {}
    static String vector(Vec3 pos){return pos.x+","+pos.y+","+pos.z;}
    static final class Runner {
        final Class<?> grid;
        final Object terrain,packed,path,converter;
        final Method center,height,kind,nearest,route,encode,pointPos,pointTop,pointType;
        final List<String> kinds;
        Runner(Path jarPath)throws Exception{
            Loader loader=new Loader();
            try(JarFile jar=new JarFile(jarPath.toFile())){
                Class<?> moves=loader.define(read(jar,KIND));
                // The original enum exposes its constants under an obfuscated values() name.
                var entries=new TreeMap<Integer,String>();
                for(Field f:moves.getDeclaredFields())if(f.isEnumConstant()){
                    Enum<?> value=(Enum<?>)f.get(null);
                    if(entries.put(value.ordinal(),value.name())!=null)throw new AssertionError("duplicate ordinal");
                }
                if(entries.size()!=5)throw new AssertionError(entries);
                kinds=List.copyOf(entries.values());
                Class<?> step=loader.define(point(jar));
                pointPos=step.getMethod("a");pointTop=step.getMethod("b");pointType=step.getMethod("c");
                Class<?> p=loader.singleton(body(jar,PACK,Set.of("IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI","c"),
                    "a","(III)J","a","("+B+")J","a","(JIII)J","b","(J)I","c","(J)I","d","(J)I","e","(J)"+B));
                p.getField("c").set(null,"pos");
                packed=p.getField("INSTANCE").get(null);encode=p.getMethod("a",BlockPos.class);
                loader.singleton(body(jar,MATH,Set.of("IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl"),"b","("+V+V+")D"));
                Class<?> g=loader.singleton(terrain(jar));terrain=g.getField("INSTANCE").get(null);
                center=g.getMethod("g",BlockPos.class);height=g.getMethod("h",BlockPos.class);
                grid=loader.define(grid(jar));path=grid.getConstructor().newInstance();
                kind=grid.getDeclaredMethod("a",BlockState.class,BlockPos.class);kind.setAccessible(true);
                nearest=grid.getMethod("a",BlockPos.class);
                Class<?> routeOwner=loader.define(convert(jar));
                converter=routeOwner.getConstructor().newInstance();
                route=routeOwner.getMethod("a",long[].class,double.class,double.class,boolean.class);
            }
        }
        void reset()throws Exception{
            for(String name:List.of("cache","stored")){
                var values=new Long2ByteOpenHashMap();values.defaultReturnValue((byte)-1);
                grid.getField(name).set(null,values);
            }
            grid.getField("cursor").set(null,new BlockPos.MutableBlockPos());
            grid.getField("lastX").setInt(null,Integer.MIN_VALUE);
            grid.getField("lastZ").setInt(null,Integer.MIN_VALUE);
            grid.getField("chunk").set(null,null);
        }
        String route()throws Exception{
            long[] keys=new long[sample.line.length];
            for(int i=0;i<keys.length;i++)keys[i]=(long)encode.invoke(packed,sample.line[i]);
            List<?> routeOut=(List<?>)route.invoke(converter,keys,sample.limit,4.0,false);
            var result=new ArrayList<String>();
            for(Object step:routeOut){
                var pos=(BlockPos)pointPos.invoke(step);
                var vec=(Vec3)pointTop.invoke(step);
                var type=(Enum<?>)pointType.invoke(step);
                result.add(pos.asLong()+"/"+vector(vec)+"/"+type.name());
            }
            return String.join("|",result);
        }
        Result run(Sample input,Entry mode)throws Exception{
            sample=input;client.level=input.world?new Level():null;
            if(mode==Entry.NEAREST)reset();
            log.clear();String value;
            try{
                value=switch(mode){
                    case CENTER -> vector((Vec3)center.invoke(terrain,input.pos));
                    case HEIGHT -> height.invoke(terrain,input.pos).toString();
                    case CLASSIFY -> kind.invoke(path,input.at(input.pos),input.pos).toString();
                    case ROUTE -> route();
                    case NEAREST -> {BlockPos pos=(BlockPos)nearest.invoke(path,input.pos);
                        yield pos==null?"null":Long.toString(pos.asLong());}
                };
            }catch(InvocationTargetException ex){
                Throwable t=ex.getCause();
                if(!(t instanceof kotlin.NoWhenBranchMatchedException||t instanceof NullPointerException||
                    t instanceof NoSuchElementException))throw ex;
                value=t.getClass().getName()+"/"+(t.getMessage()==null?"":t.getMessage());
            }
            return new Result(value,List.copyOf(log));
        }
    }

    interface Check {void run(String label,Sample sample,Entry mode,String expected)throws Exception;}
    static void cases(Check check)throws Exception{
        for(int n=1;n<=8;n++)for(int y:new int[]{-60,-1,0,127,314})for(int x:new int[]{-16,-1,10,31}){
            Sample s=new Sample();s.pos=new BlockPos(x,y,71);s.at(s.pos,snow(n));
            double h=(n-1)*.125;
            check.run("snow",s,Entry.CENTER,vector(new Vec3(x+.5,y+h,71.5)));
            check.run("height",s,Entry.HEIGHT,Double.toString(h));
            check.run("kind",s,Entry.CLASSIFY,Integer.toString(n==1?0:n+6));
        }
        for(BlockState state:List.of(Blocks.AIR.defaultBlockState(),Blocks.STONE.defaultBlockState(),
            Blocks.WATER.defaultBlockState(),Blocks.WHITE_CARPET.defaultBlockState(),Blocks.SOUL_SAND.defaultBlockState(),
            Blocks.OAK_SLAB.defaultBlockState().setValue(SlabBlock.TYPE,SlabType.BOTTOM),
            Blocks.OAK_SLAB.defaultBlockState().setValue(SlabBlock.TYPE,SlabType.TOP),
            Blocks.OAK_STAIRS.defaultBlockState(),Blocks.OAK_STAIRS.defaultBlockState().setValue(StairBlock.HALF,Half.TOP),
            Blocks.OAK_FENCE.defaultBlockState(),Blocks.SNOW_BLOCK.defaultBlockState())){
            Sample s=new Sample().at(START,state);
            for(Entry mode:List.of(Entry.CENTER,Entry.HEIGHT,Entry.CLASSIFY))check.run("blocks",s,mode,null);
        }
        for(int i=0;i<16;i++){
            Sample s=new Sample().at(START,snow(1));
            s.world=(i&1)!=0;s.guard=(i&2)!=0;s.noState=(i&4)!=0;s.fail=(i&8)!=0;
            check.run("fallback",s,Entry.CENTER,(!s.world||!s.guard)?"10.5,128.0,71.5":null);
            check.run("fallback-height",s,Entry.HEIGHT,(!s.world||!s.guard)?"1.0":null);
        }
        Sample invalid=new Sample();invalid.pos=null;
        check.run("null",invalid,Entry.CENTER,null);
        for(int x:new int[]{-17,10,15})for(int left=1;left<=8;left++)for(int right=1;right<=8;right++){
            Sample s=new Sample();s.pos=new BlockPos(x,127,71);
            s.platform=true;s.at(s.pos,snow(left)).at(s.pos.above(),Blocks.STONE.defaultBlockState())
                .at(s.pos.east(),snow(right));
            check.run("nearest",s,Entry.NEAREST,left==1&&right==2?Long.toString(s.pos.west().below().asLong()):null);
        }
        for(int i=1;i<=8;i++)for(int j=1;j<=8;j++)for(int dy=-1;dy<=1;dy++){
            for(double limit:new double[]{.5,.5625,.625,1.0,2.0}){
                Sample s=new Sample();s.limit=limit;
                var next=START.offset(1,dy,0);
                s.line=new BlockPos[]{START,next};s.at(START,snow(i)).at(next,snow(j));
                check.run(i==1&&j==6&&dy==0&&limit==1?"snow-step":"pairs",s,Entry.ROUTE,null);
            }
        }
        for(int n=0;n<3;n++){
            Sample s=new Sample();s.line=n==0?new BlockPos[0]:new BlockPos[]{START};
            s.world=n!=2;s.at(START,snow(1));
            check.run("short",s,Entry.ROUTE,null);
        }
        for(int seed:new int[]{1261,20261231}){
            Random rng=new Random(seed);
            for(int i=0;i<256;i++){
                Sample s=new Sample();
                s.line=new BlockPos[2+rng.nextInt(10)];
                BlockPos p=START;
                for(int j=0;j<s.line.length;j++){
                    s.line[j]=p;s.at(p,snow(1+rng.nextInt(8)));
                    p=p.offset(1,rng.nextInt(3)-1,rng.nextInt(3)-1);
                }
                check.run(seed==1261?"paths":"holdout",s,Entry.ROUTE,null);
            }
        }
    }
    static Runner original,rebuilt;
    static final Map<String,Integer> groups=new TreeMap<>(),differences=new TreeMap<>(),changed=new TreeMap<>();
    static int total,different,outputs,targets,actions;
    static String actions(String s){
        if(s.startsWith("java."))return s;
        return String.join(",",Arrays.stream(s.split("\\|")).map(x->x.substring(x.lastIndexOf('/')+1)).toList());
    }
    static final java.io.PrintStream report=System.out;
    static void check(String label,Sample input,Entry mode,String expected)throws Exception{
        Result a=original.run(input,mode),b=rebuilt.run(input,mode);
        if(expected!=null&&!expected.equals(a.value()))throw new AssertionError(label+" expected="+expected+" actual="+a.value());
        if(label.equals("snow-step")){
            if(!actions(a.value()).equals("WALK,JUMP"))throw new AssertionError(a);
            report.println("snow step "+a.value()+" vs "+b.value());
        }
        if(label.equals("snow")&&Collections.frequency(a.events(),"layer")!=1)throw new AssertionError(a);
        if(label.startsWith("fallback")&&input.world&&input.guard){
            if(input.fail&&!a.value().startsWith("kotlin.NoWhenBranchMatchedException/"))throw new AssertionError(a);
            if(!input.fail&&input.noState&&!a.value().startsWith("java.lang.NullPointerException/getBlockState(...)"))throw new AssertionError(a);
        }
        if(label.equals("null")&&!a.value().startsWith("java.lang.NullPointerException/"))throw new AssertionError(a);
        if(label.equals("short")&&input.line.length==0&&!a.value().startsWith("java.util.NoSuchElementException/"))throw new AssertionError(a);
        if(label.equals("nearest")&&input.pos.equals(START)&&expected!=null)report.println("nearest "+a.value()+" vs "+b.value());
        if(!label.startsWith("fallback")&&!Set.of("null","short").contains(label)&&a.value().startsWith("java."))throw new AssertionError(label+" "+a.value());
        total++;groups.merge(label,1,Integer::sum);
        if(!a.equals(b)){
            differences.merge(label,1,Integer::sum);
            if(!a.value.equals(b.value)){
                outputs++;changed.merge(label,1,Integer::sum);
                if(mode==Entry.NEAREST)targets++;
                if(mode==Entry.ROUTE&&!actions(a.value).equals(actions(b.value)))actions++;
            }
            if(++different<=3)report.println("difference "+label+" "+a.value()+" vs "+b.value());
        }
    }
    public static void main(String[] args)throws Exception{
        net.minecraft.SharedConstants.tryDetectVersion();net.minecraft.server.Bootstrap.bootStrap();
        original=new Runner(Path.of(args[0]));rebuilt=new Runner(Path.of(args[1]));
        report.println("action names "+original.kinds+" vs "+rebuilt.kinds);
        if(!original.kinds.equals(rebuilt.kinds))throw new AssertionError("movement enum names");
        cases(SnowRouteProbe::check);
        report.println("groups "+groups+" different "+differences+" changed values "+changed);
        if(different!=0)throw new AssertionError("differences "+different+"/"+total+" outcomes="+outputs+" changedTargets="+targets+" changedActions="+actions);
        report.println("PASS "+total+" snow layers, shapes, collision, nearest support and path action comparisons using real block states");
    }
}
