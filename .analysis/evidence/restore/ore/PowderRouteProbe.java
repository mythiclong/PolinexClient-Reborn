import it.unimi.dsi.fastutil.longs.Long2ByteOpenHashMap;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.charset.StandardCharsets;
import java.nio.file.Path;
import java.security.MessageDigest;
import java.util.*;
import java.util.jar.JarFile;
import kotlin.ranges.IntRange;
import net.minecraft.core.BlockPos;
import net.minecraft.world.phys.Vec3;
import org.objectweb.asm.ClassReader;
import org.objectweb.asm.ClassWriter;
import org.objectweb.asm.tree.ClassNode;

/**
 * Run the Powder route filter and its actual neighborhood, cell-cache, coordinate and zone
 * methods from the given archive. A populated cache supplies terrain without a world.
 */
public final class PowderRouteProbe extends ClassLoader {
    private static final String U="me/octo/client/utils/", P=U+"player/pathfinder/";
    private static final String ROOT=P+"lIlIIIlIlIllllllIllllIIIIllIlllIIllIlllIlIIllIlllllllIllIIIIlIIIIIIIIllllIIIlllIlIlII", ZONE=ROOT+"$IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll", FLAGS=P+"IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI$llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll";
    private static final String MATH=U+"IlIIIllIllIIIIIIIIllIIIIIlIlIIIlIllIlllIlIlIlIIIllIlIIIlIIlIlIllIllIIlllIlllIllllIlIl", COORD=U+"IIllIIIIllIlIIIlIIIIlIIlIIllIlIIlIIlIlIlIlIIIIlllIIIIlIllllIlIllIIIIIIlllIlllIIIIllII", AUX=U+"llIIlIllllIllllIlIIIlllIllllIlllIlIllIIIIlIlIlllIIIllIIlllIIllllIlllIIIllIlIIIIIIIlll";
    private static final String RANGE="Lkotlin/ranges/IntRange;", V="Lnet/minecraft/world/phys/Vec3;";
    private static final IntRange SIDE=new IntRange(-1,1), H=new IntRange(0,3);
    private static final BlockPos START=new BlockPos(400,100,400);
    private final Map<String,byte[]> definitions=new HashMap<>();
    private final Object subject;
    private final Constructor<?> zone;
    private final Method score,accept;
    private final Terrain terrain=new Terrain();
    private final Masks masks=new Masks();

    private static void require(boolean condition,Object reason) {
        if (!condition) throw new AssertionError(reason);
    }

    // Strip the game-connected initializer and unrelated methods. The coordinate helper's
    // constructor normally requires Minecraft.getInstance() through its base class.
    // Only that super-constructor call changes. Keep the actual math, coordinate
    // and flag initializers and all instructions in the tested methods.
    private static byte[] select(byte[] bytes, Set<String> fieldNames, Set<String> methods) {
        ClassNode node=new ClassNode();
        new ClassReader(bytes).accept(node,ClassReader.SKIP_DEBUG);
        var required=new HashSet<>(methods);
        node.methods.removeIf(method->!required.remove(method.name+method.desc));
        require(required.isEmpty(),required);
        if (fieldNames!=null) node.fields.removeIf(field->!fieldNames.contains(field.name));
        if (node.name.equals(COORD)) {
            String parent=U+"lllIlIIllIlIIIIIllllIllIlllllIlIIIIIIlIlIllIIlIIlllIllIlllllIIIIIIlIIIIIlIllllIlllIll";
            require(parent.equals(node.superName),node.superName);
            node.superName="java/lang/Object";
            int replaced=0;
            for (var method:node.methods) if (method.name.equals("<init>")) {
                for (var insn:method.instructions) {
                    if (insn instanceof org.objectweb.asm.tree.MethodInsnNode call
                            && call.name.equals("<init>") && call.owner.equals(parent) && call.desc.equals("()V")) {
                        call.owner=node.superName;
                        replaced++;
                    }
                }
            }
            require(replaced==1,"coordinate constructor");
        }
        ClassWriter output=new ClassWriter(0);
        node.accept(output);
        return output.toByteArray();
    }

    private PowderRouteProbe(Path archive) throws Exception {
        super(PowderRouteProbe.class.getClassLoader());
        try (JarFile jar=new JarFile(archive.toFile())) {
            for (String owner:List.of(ROOT,ZONE,MATH,U+"lllIlIIllIlIIIIIllllIllIlllllIlIIIIIIlIlIllIIlIIlllIllIlllllIIIIIIlIIIIIlIllllIlllIll",COORD,AUX,AUX+"$llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll",FLAGS,FLAGS+"$IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll")) {
                byte[] bytes;
                try (var in=jar.getInputStream(Objects.requireNonNull(jar.getJarEntry(owner+".class"),owner))) {
                    bytes=in.readAllBytes();
                }
                if (owner.equals(ROOT)) {
                    bytes=select(bytes,Set.of("IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl","lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII","IIllIlIlIlIIlIIIlIIIIlIlIllllIlIlIIIIlIIlIIlIIlllIllllllIlIIIlIllIllIlllIlIllIllIllIl"),
                            Set.of("<init>()V","d(J)B","a(Ljava/util/List;)Z","a("+RANGE.repeat(3)+"J)D"));
                } else if (owner.equals(COORD)) {
                    bytes=select(bytes,null,Set.of("<init>()V","<clinit>()V","a(III)J",
                            "a(Lnet/minecraft/core/BlockPos;)J","a(JIII)J","b(J)I","c(J)I","d(J)I"));
                } else if (owner.equals(MATH)) {
                    bytes=select(bytes,null,Set.of("<init>()V","<clinit>()V",
                            "a("+V.repeat(4)+")Z","b()[L"+U+"lllIlIIllIlIIIIIllllIllIlllllIlIIIIIIlIlIllIIlIIlllIllIlllllIIIIIIlIIIIIlIllllIlllIll;","b([L"+U+"lllIlIIllIlIIIIIllllIllIlllllIlIIIIIIlIlIllIIlIIlllIllIlllllIIIIIIlIIIIIlIllllIlllIll;)V"));
                }
                definitions.put(owner.replace('/','.'),bytes);
            }
        }
        var flags=type(FLAGS);
        var lookup=java.lang.invoke.MethodHandles.publicLookup();
        var ints=java.lang.invoke.MethodType.methodType(int.class);
        try {
            require((int)lookup.findStatic(flags,"j",ints).invokeExact()==0,"range guard");
            require((int)lookup.findStatic(flags,"k",ints).invokeExact()==111,"count guard");
            require((int)lookup.findStatic(type(AUX),"c",ints).invokeExact()==104,"packed sign");
            require((int)lookup.findStatic(type(AUX),"d",ints).invokeExact()==0,"packed sign");
        } catch (Error|Exception e) {
            throw e;
        } catch (Throwable fault) {
            throw new AssertionError(fault);
        }
        type(COORD);
        type(MATH);
        zone=type(ZONE).getDeclaredConstructor(Vec3.class,Vec3.class,Vec3.class);
        var root=type(ROOT);
        var constructor=root.getDeclaredConstructor();
        constructor.setAccessible(true);
        subject=constructor.newInstance();
        set(root,"IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl",subject);
        set(root,"lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII",masks);
        set(root,"IIllIlIlIlIIlIIIlIIIIlIlIllllIlIlIIIIlIIlIIlIIlllIllllllIlIIIlIllIllIlllIlIllIllIllIl",terrain);
        score=root.getDeclaredMethod("a",IntRange.class,IntRange.class,IntRange.class,long.class);
        accept=root.getDeclaredMethod("a",List.class);
        score.setAccessible(true);
        accept.setAccessible(true);
    }

    private Class<?> type(String name) throws Exception {
        var result=Class.forName(name.replace('/','.'),true,this);
        require(result.getClassLoader()==this,"archive shadowed "+name);
        return result;
    }
    @Override protected Class<?> findClass(String name) throws ClassNotFoundException {
        var data=definitions.get(name);
        if (data==null) throw new ClassNotFoundException(name);
        return defineClass(name,data,0,data.length);
    }
    private static void set(Class<?> type,String name,Object value) throws Exception {
        var f=type.getDeclaredField(name);
        f.setAccessible(true);
        f.set(null,value);
    }

    private static final class Injected extends RuntimeException {}
    private static final Injected INJECTED=new Injected();
    private static final class Terrain extends Long2ByteOpenHashMap {
        final List<Long> reads=new ArrayList<>();
        int pattern,fail;
        @Override public byte get(long key) {
            reads.add(key);
            if (reads.size()==fail) throw INJECTED;
            // Each lookup is a hit. A -1 cache miss would require an actual world.
            return switch (pattern) {
                case 0 -> 1;
                case 1 -> (byte)((key>>>26&4095)==103?0:1);
                case 2 -> 0;
                case 3 -> 2;
                case 4 -> 3;
                case 5 -> (byte)(reads.size()%32<12?0:1);
                case 6 -> (byte)(reads.size()%32<11?0:1);
                default -> (byte)((Long.rotateLeft(key,17)^key^(key>>>26)^pattern)&3);
            };
        }
    }
    private static final class Masks extends ArrayList<Object> {
        int emptyChecks,iterators,steps,fail;
        @Override public boolean isEmpty() {
            emptyChecks++;
            return super.isEmpty();
        }
        @Override public Iterator<Object> iterator() {
            iterators++;
            var delegate=super.iterator();
            return new Iterator<>() {
                public boolean hasNext() { return delegate.hasNext(); }
                public Object next() {
                    if (++steps==fail) throw INJECTED;
                    return delegate.next();
                }
            };
        }
    }
    private static long pack(int x,int y,int z) {
        return (x&0x3ffffffL)<<38 | (y&4095L)<<26 | (z&0x3ffffffL);
    }
    private static long pack(BlockPos p) { return pack(p.getX(),p.getY(),p.getZ()); }
    private record Scene(IntRange x,IntRange z,IntRange y,BlockPos center,int length,
                         int pattern,int mask,int fail) {
        List<BlockPos> path() {
            var points=new ArrayList<BlockPos>();
            for(int i=0;i<length;i++) points.add(center.offset(i,0,0));
            return points;
        }
    }
    private record Result(String output,List<Long> reads,int empties,int iterators,int steps) {
        String brief() { return output+"/"+reads.size()+"/"+empties+"/"+iterators+"/"+steps; }
    }
    private Result run(Scene sc) throws Exception {
        terrain.pattern=sc.pattern;
        terrain.fail=sc.fail;
        terrain.reads.clear();
        masks.clear();
        masks.emptyChecks=masks.iterators=masks.steps=0;
        masks.fail=-sc.fail;
        if (sc.mask!=0) {
            Vec3 low=new Vec3(381,99,381), east=new Vec3(436,105,381), south=new Vec3(381,99,436);
            Object all=zone.newInstance(low,east,south);
            Object far=zone.newInstance(new Vec3(120,1,0),new Vec3(124,18,0),new Vec3(120,1,2));
            switch (sc.mask) {
                case 1 -> masks.add(all);
                case 2 -> { masks.add(all);masks.add(all); }
                case 3 -> { masks.add(far);masks.add(all);masks.add(null); }
                case 4 -> masks.add(zone.newInstance(low,low,south));
                case 5 -> masks.add(zone.newInstance(new Vec3(400.5,100,400.5),
                        new Vec3(401.5,101,400.5),new Vec3(400.5,100,401.5)));
                case 6 -> masks.add(null);
                default -> masks.add(far);
            }
        }
        String result;
        try {
            if (sc.length>=0) result=String.valueOf(accept.invoke(subject,sc.path()));
            else result=String.valueOf(score.invoke(null,sc.x,sc.z,sc.y,pack(sc.center)));
        } catch (InvocationTargetException e) {
            Throwable cause=e.getCause();
            if (cause==INJECTED) result="injected";
            else if (cause instanceof NullPointerException) result="null";
            else throw e;
        }
        return new Result(result,List.copyOf(terrain.reads),masks.emptyChecks,masks.iterators,masks.steps);
    }

    public record Trace(int cases,String sha256,int routes,int accepted,int direct,int injected,
                        int invalid,long reads,long zoneVisits) {}
    private static final class Matrix {
        final PowderRouteProbe reference,rebuilt;
        final MessageDigest digest=MessageDigest.getInstance("SHA-256");
        final Map<String,Integer> differences=new TreeMap<>();
        int cases,routes,accepted,direct,injected,invalid,changed,missed,extra;
        long reads,zoneVisits;
        Matrix(Path input,Path other)throws Exception {
            reference=new PowderRouteProbe(input);
            rebuilt=other==null?null:new PowderRouteProbe(other);
        }
        Result compare(String group,Scene s)throws Exception {
            var first=reference.run(s);
            if (rebuilt!=null) {
                var second=rebuilt.run(s);
                if (!first.equals(second)) {
                    if (!differences.containsKey(group)) {
                        System.out.println("difference "+group+" first="+first.brief()+" second="+second.brief());
                    }
                    differences.merge(group,1,Integer::sum);
                    if (!first.output.equals(second.output)) {
                        changed++;
                        if (first.output.equals("true")) missed++;
                        if (second.output.equals("true")) extra++;
                    }
                }
            }
            cases++;
            if (s.length>=0) routes++; else direct++;
            reads+=first.reads.size();
            zoneVisits+=first.steps;
            switch(first.output) {
                case "true" -> accepted++;
                case "injected" -> injected++;
                case "null" -> invalid++;
            }
            digest.update((group+" "+first.brief()+" "+first.reads+"\n").getBytes(StandardCharsets.UTF_8));
            return first;
        }

        // Generate the full expected cache order independently, using signed input coordinates.
        // Long loop variables let the test enumerate Integer.MAX_VALUE without wrapping.
        static List<Long> keys(Scene sc) {
            var all=new ArrayList<Long>();
            for(var pos:sc.length>=0?sc.path():List.of(sc.center)) {
                for(long x=sc.x.getFirst();x<=sc.x.getLast();x++)
                    for(long z=sc.z.getFirst();z<=sc.z.getLast();z++)
                        if(x!=0||z!=0) for(long y=sc.y.getFirst();y<=sc.y.getLast();y++)
                            all.add(pack(pos.getX()+(int)x,pos.getY()+(int)y,pos.getZ()+(int)z));
            }
            return all;
        }
        Result regular(String group,Scene scene)throws Exception {
            var result=compare(group,scene);
            var wanted=keys(scene);
            require(result.reads.equals(wanted),"packed order "+scene);
            require(result.empties==wanted.size(),result.brief());
            require(result.iterators==(scene.mask==0?0:wanted.size()),result.brief());
            require(!result.output.equals("injected")&&!result.output.equals("null"),scene);
            return result;
        }

        void control()throws Exception {
            var hit=regular("ten points",new Scene(SIDE,SIDE,H,START,10,1,0,0));
            require(hit.output.equals("true")&&hit.reads.size()==320,hit);
            var miss=regular("nine points",new Scene(SIDE,SIDE,H,START,9,1,0,0));
            require(miss.output.equals("false")&&miss.reads.size()==288,miss);
            int[] counts={0,8,32,32,32,12,11};
            for(int pattern=0;pattern<counts.length;pattern++) {
                for(int mask:new int[]{0,1,2,3,4,5,7}) {
                    int n=counts[pattern]+switch(mask) {case 1,2,3->32;case 5->6; default->0;};
                    var raw=regular("zone",new Scene(SIDE,SIDE,H,START,-1,pattern,mask,0));
                    require(raw.output.equals(Double.toString(n)),raw);
                    require(raw.steps==(mask==3?64:mask==0?0:32),raw);
                    for(int length:new int[]{0,1,8,9,10,11,12,20}) {
                        var route=regular("route",new Scene(SIDE,SIDE,H,START,length,pattern,mask,0));
                        // The original divides 8 by the penalty. Zero penalties also qualify.
                        int good=0;
                        for(int at=0;at<length;at++) {
                            int z=(mask==5&&at==2)?4:(mask==5&&at>2)?0:n-counts[pattern];
                            if(counts[pattern]+z<=11) good++;
                        }
                        require(route.output.equals(Boolean.toString(good>=10)),pattern+" "+mask+" "+length+" "+route);
                    }
                }
            }
        }

        void ranges()throws Exception {
            int high=Integer.MAX_VALUE, low=Integer.MIN_VALUE;
            var offsets=List.of(new IntRange(1,0),new IntRange(0,0),new IntRange(-1,0),SIDE,H,
                    new IntRange(high-1,high),new IntRange(low,low+1));
            for (var p:List.of(START,new BlockPos(-1,-1,-1),new BlockPos(33554431,2047,33554431),
                    new BlockPos(-33554432,-2048,-33554432),new BlockPos(high,low,high))) {
                for(var x:offsets) for(var z:offsets) for(var y:offsets) {
                    var scene=new Scene(x,z,y,p,-1,2,0,0);
                    var r=regular("inclusive ranges",scene);
                    require(r.output.equals(Double.toString(r.reads.size())),r);
                }
            }
        }

        void failures()throws Exception {
            for(int length:new int[]{-1,1,9,10,15}) {
                int total=Math.max(1,length)*32;
                for(int fail:new int[]{1,2,31,32,total/2,total-1,total}) {
                    for(int mask:new int[]{0,1,2,3,4,5,7}) {
                        var scene=new Scene(SIDE,SIDE,H,START,length,1,mask,fail);
                        var r=compare("cache exception",scene);
                        require(r.output.equals("injected")&&r.reads.size()==fail&&r.empties==fail-1,r);
                        if(mask!=0) {
                            var iter=compare("zone exception",new Scene(SIDE,SIDE,H,START,length,1,mask,-fail));
                            require(iter.output.equals("injected")&&iter.steps==fail,iter);
                        }
                    }
                }
                var n=compare("null zone",new Scene(SIDE,SIDE,H,START,length,1,6,0));
                require(n.output.equals("null")&&n.reads.size()==1,n);
            }
            for(int i=0;i<3;i++) {
                var sc=new Scene(i==0?null:SIDE,i==1?null:SIDE,i==2?null:H,START,-1,0,0,0);
                var r=compare("null range",sc);
                require(r.output.equals("null")&&r.reads.isEmpty(),r);
            }
            var empty=new IntRange(8,7);
            for(var s:List.of(new Scene(empty,null,null,START,-1,0,0,0),
                    new Scene(SIDE,empty,null,START,-1,0,0,0),
                    new Scene(new IntRange(0,0),new IntRange(0,0),null,START,-1,0,0,0))) {
                var result=compare("short circuit",s);
                require(result.output.equals("0.0")&&result.reads.isEmpty(),result);
            }
        }

        void holdout()throws Exception {
            var rng=new SplittableRandom(849370165L);
            for(int i=0;i<2048;i++) {
                boolean route=i%3==0;
                int dx=rng.nextInt(-4,3), dz=rng.nextInt(-4,3), dy=rng.nextInt(-3,2);
                var pos=new BlockPos(rng.nextInt(378,441),rng.nextInt(95,108),rng.nextInt(376,442));
                var sc=new Scene(route?SIDE:new IntRange(dx,dx+rng.nextInt(-1,6)),
                        route?SIDE:new IntRange(dz,dz+rng.nextInt(-1,6)),
                        route?H:new IntRange(dy,dy+rng.nextInt(-1,6)),pos,
                        route?rng.nextInt(7,19):-1,rng.nextInt(7,1000),rng.nextInt(0,6),0);
                // Mask 3 has a trailing null and is reserved for the known fully covered area.
                if(sc.mask==3) sc=new Scene(sc.x,sc.z,sc.y,pos,sc.length,sc.pattern,7,0);
                regular("holdout",sc);
            }
        }
        Trace all()throws Exception {
            control();ranges();failures();holdout();
            var result=new Trace(cases,HexFormat.of().formatHex(digest.digest()),routes,accepted,direct,
                    injected,invalid,reads,zoneVisits);
            System.out.println(result+" differences="+differences+" changed="+changed+" missed="+missed+" extra="+extra);
            require(differences.isEmpty(),differences);
            return result;
        }
    }
    public static Trace compare(Path reference,Path rebuilt)throws Exception {
        return new Matrix(reference,rebuilt).all();
    }
    public static void main(String... args)throws Exception {
        var result=compare(Path.of(args[0]),Path.of(args[1]));
        System.out.println("PASS "+result.cases()+" Powder route and neighborhood comparisons");
    }
}
