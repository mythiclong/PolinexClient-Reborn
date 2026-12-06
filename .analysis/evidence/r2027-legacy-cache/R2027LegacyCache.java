import java.io.*;
import java.lang.invoke.MethodHandles;
import java.lang.reflect.Method;
import java.nio.file.*;
import java.util.*;
import java.util.zip.ZipFile;
import it.unimi.dsi.fastutil.longs.Long2ByteOpenHashMap;
import kotlin.Unit;
import org.objectweb.asm.*;
import static org.objectweb.asm.Opcodes.*;

// Real archive loader, validation, recovery, and coordinate packing, with boundary fixtures.
public class R2027LegacyCache {
    static final String S="R2027LegacyCache", O="Ljava/lang/Object;", U="Lkotlin/Unit;";
    static final String BASE="me/octo/client/", UT=BASE+"utils/";
    static final String N="IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI";
    static final String PF=UT+"player/pathfinder/", OWNER=PF+N;
    static final String REGION=BASE+"IIIIIIIIlIIIIIlIlllIllllIllllIlIlllIIllIIlllIIIlIIIlllIlIlIlIIlllIIlllIIIIIlIIIlIIllI";
    static final String ROOT=BASE+"llIllIIllIlIlIIIIllllIlIIIlIllllIlIIIIIIlIllIIIIIllIIlllIIlIlIlIIlllIIIIIIIllIIllIIIl";
    static final String FOLDER=BASE+"IIIllIlIIllIIlIlllIIIIlllllIllIlIIIIlIIIlIlIIIlIllIllIIlIIllIIIIllIIlIllIlIIllIllIIll";
    static final String REG=UT+"IIlllIllIIllIIllIlIIlIlIlIlllllllIllIllIIIIllllIlIIIIIIlIllIIlllIlIlIIIIllllIlllllIIl";
    static final String POS=UT+"IIllIIIIllIlIIIlIIIIlIIlIIllIlIIlIIlIlIlIlIIIIlllIIIIlIllllIlIllIIIIIIlllIlllIIIIllII";
    static final String INDEX=PF+"IllIIlIIIIlIIIlIlIlllllIIIIlllllIlIllIllIIllIIlllIllllIIIlIIIllIIlIIIIllIlIlIIIlllIll";
    static final String MAP="Lit/unimi/dsi/fastutil/longs/Long2ByteOpenHashMap;", STR="Ljava/lang/String;", HM="Ljava/util/HashMap;", TH="Ljava/lang/Throwable;";
    static final String CACHE_FIELD="lIlIllIlIlIIlIllIlllllIlIllIlIIllIlIIIIlllIIIIlIIIIIlllIIIlIIIIlIIIIllllllIIIIllIIllI";
    static final String READY_FIELD="lIllllIlllIIllIllllllIIIIIIIIIIllIIlllIIIlllIIlIIIIllIIllIIllIIllIIIIlllIIIlIlllIlIlI";
    static final String STAMP_FIELD="IlllllIllIlIIlIllllIlIlIIlIIllIlIIlIIllIlllllllllIlIIlIIlIlIlIIIllIlIllllIIIlIIlllIIl";
    static final Map<String,String> METHODS=Map.of("n","()"+U,"polinex$loadPathfinderCacheOriginal","()"+U,
        "polinex$validPathfinderCache","(Ljava/io/File;)Z","polinex$invalidatePathfinderCache","(Ljava/io/File;)"+U,
        "polinex$recoverPathfinderLoadFailure","("+TH+")"+U,"a","("+TH+")"+TH);
    static final HashMap<Object,Object> index=new HashMap<>(), existing=new HashMap<>();
    static final Long2ByteOpenHashMap map=new Long2ByteOpenHashMap();
    static final List<String> trace=new ArrayList<>();
    enum Region { DEFAULT, FALLBACK, NORMAL }
    static final Object HOST=new Object();
    static Region region;
    static Path root;
    static int gate, ticks;
    static long stamp;
    static boolean ready;
    public static Object host(){return HOST;}
    public static Object current(Object h){require(h==HOST,h);return region;}
    public static Object defaultRegion(){return Region.DEFAULT;}
    public static Object fallback(){return Region.FALLBACK;}
    public static String name(Object r){return ((Region)r).name();}
    public static String root(Object h){require(h==HOST,h);return root.toString();}
    public static String folder(Object h){require(h==HOST,h);return "legacy";}
    public static int mode(){return gate;}
    public static long clock(){return 1000+23*ticks++;}
    public static void writeStamp(long value){stamp=value;}
    public static long readStamp(){return stamp;}
    public static Long2ByteOpenHashMap map(){return map;}
    public static void ready(boolean value){ready=value;trace.add("ready:"+value);}
    public static HashMap<?,?> index(){trace.add("index");return index;}
    public static void install(Object h,HashMap<?,?> v){require(h==HOST,h);trace.add(v==existing?"existing":v.isEmpty()?"fresh":"unexpected");}
    public static void log(String s){trace.add(s);}
    static void require(boolean pass,Object problem){if(!pass)throw new AssertionError(problem);}
    static ClassReader read(ZipFile jar,String h) throws IOException {
        try(var in=jar.getInputStream(Objects.requireNonNull(jar.getEntry(h+".class")))){return new ClassReader(in.readAllBytes());}
    }
    static Method extract(Path jar,String target) throws Exception {
        try(var zip=new ZipFile(jar.toFile())) {
            var reader=read(zip,OWNER); var out=new ClassWriter(ClassWriter.COMPUTE_FRAMES);
            out.visit(reader.readUnsignedShort(6),ACC_PUBLIC,target,null,"java/lang/Object",null);
            int[] found={0};
            read(zip,POS).accept(new ClassVisitor(ASM9){
                @Override public MethodVisitor visitMethod(int a,String n,String d,String s,String[] e){
                    if(!n.equals("a")||!d.equals("(III)J"))return null;
                    found[0]++;return out.visitMethod(ACC_STATIC,"pack","("+O+"III)J",null,null);
                }
            },ClassReader.SKIP_DEBUG|ClassReader.SKIP_FRAMES);
            reader.accept(new ClassVisitor(ASM9){
                @Override public MethodVisitor visitMethod(int a,String n,String d,String s,String[] e){
                    if(!d.equals(METHODS.get(n)))return null;
                    found[0]++;
                    return new MethodVisitor(ASM9,out.visitMethod(ACC_PUBLIC|ACC_STATIC,n,d,null,e)){
                        void call(String m,String desc){super.visitMethodInsn(INVOKESTATIC,S,m,desc,false);}
                        @Override public void visitFieldInsn(int op,String h,String f,String d){
                            if(!h.startsWith(BASE)){super.visitFieldInsn(op,h,f,d);return;}
                            if(h.equals(OWNER)&&f.equals(STAMP_FIELD)&&d.equals("J")&&(op==GETSTATIC||op==PUTSTATIC)){call(op==GETSTATIC?"readStamp":"writeStamp",op==GETSTATIC?"()J":"(J)V");return;}
                            if(h.equals(OWNER)&&f.equals(READY_FIELD)&&op==PUTSTATIC&&d.equals("Z")){call("ready","(Z)V");return;}
                            require(op==GETSTATIC,h+"."+f+d);
                            if(h.equals(OWNER)&&f.equals(CACHE_FIELD)&&d.equals(MAP)){call("map","()"+d);return;}
                            if(h.equals(REGION)&&d.equals("L"+REGION+";")){
                                String name=switch(f){case "llIlIIlIlIIllIlIIIlIIlIlIIIlIlIIIIIIIIIllllIlIllIIlIIlIllIIIIIIlIlIllIIIllIlllllIlllI"->"defaultRegion";
                                    case "llllllIIIlIlIIIllllIIIIllIIlIlIlIIIlIIlIlIIIlllIlIllIlllIIllIlIIIIIllIlIlIlIlllllllIl"->"fallback";
                                    default->throw new AssertionError(f);};
                                call(name,"()"+O);return;
                            }
                            require((Set.of(OWNER,REG,ROOT,POS).contains(h)&&d.equals("L"+h+";"))||(h.equals(FOLDER)&&d.equals("L"+FOLDER+"$"+N+";")),h+"."+f+d);
                            call("host","()"+O);
                        }
                        @Override public void visitMethodInsn(int op,String h,String m,String d,boolean itf){
                            if(h.equals("java/lang/System")&&m.equals("currentTimeMillis")&&d.equals("()J")){call("clock",d);return;}
                            if(!h.startsWith(BASE)){super.visitMethodInsn(op,h,m,d,itf);return;}
                            if(h.equals(OWNER)&&op==INVOKESTATIC&&d.equals(METHODS.get(m))){super.visitMethodInsn(op,target,m,d,false);return;}
                            if(h.startsWith(OWNER+"$")&&m.equals("k")&&op==INVOKESTATIC&&d.equals("()I"))call("mode",d);
                            else if(h.equals(OWNER)&&m.equals("a")&&op==INVOKEVIRTUAL&&d.equals("("+HM+")V"))call("install","("+O+HM+")V");
                            else if(h.equals(REG)&&m.equals("g")&&op==INVOKEVIRTUAL&&d.equals("()L"+REGION+";"))call("current","("+O+")"+O);
                            else if(h.equals(REGION)&&m.equals("name")&&op==INVOKEVIRTUAL&&d.equals("()"+STR))call("name","("+O+")"+STR);
                            else if((h.equals(ROOT)||h.equals(FOLDER+"$"+N))&&op==INVOKEVIRTUAL&&m.equals("a")&&d.equals("()"+STR))call(h.equals(ROOT)?"root":"folder","("+O+")"+STR);
                            else if(h.equals(INDEX)&&m.equals("a")&&op==INVOKESTATIC&&d.equals("()"+HM))call("index",d);
                            else if(h.equals(POS)&&m.equals("a")&&op==INVOKEVIRTUAL&&d.equals("(III)J"))super.visitMethodInsn(INVOKESTATIC,target,"pack","("+O+"III)J",false);
                            else if(h.equals(UT+"player/"+N)&&m.equals("d")&&op==INVOKESTATIC&&d.equals("("+STR+")V"))call("log",d);
                            else throw new AssertionError(h+"."+m+d);
                        }
                    };
                }
            },ClassReader.SKIP_DEBUG|ClassReader.SKIP_FRAMES);
            require(found[0]==METHODS.size()+1,found[0]);out.visitEnd();
            return MethodHandles.lookup().defineClass(out.toByteArray()).getMethod("n");
        }
    }
    record Case(String id,int gate,Region region,Region file,Object seed,byte[] fixture){}
    record Result(boolean ready,long stamp,Map<Long,Byte> cache,List<String> trace,List<String> remaining,String stderr){}
    static byte[] ints(int... values) throws IOException {
        var b=new ByteArrayOutputStream(); var d=new DataOutputStream(b);
        for(int i:values)d.writeInt(i);return b.toByteArray();
    }
    static byte[] populated() throws IOException {
        var b=new ByteArrayOutputStream(); var d=new DataOutputStream(b);
        d.writeInt(2);
        d.writeInt(3);d.writeInt(-2);d.writeInt(3);
        d.writeByte(-128);d.writeInt(0xfffaffef);
        d.writeByte(7);d.writeInt(0xffef); // same effective position; later value wins
        d.writeByte(0);d.writeInt(0);
        d.writeInt(1);d.writeInt(1);d.writeInt(-3);
        d.writeByte(-1);d.writeInt(0x8071);
        return b.toByteArray();
    }
    static Result run(Method m,Path dir,Case c) throws Exception {
        root=dir;gate=c.gate();region=c.region();ticks=0;stamp=-1;ready=false;
        trace.clear();index.clear();map.clear();map.put(123L,(byte)88);
        Path legacy=Files.createDirectories(dir.resolve("legacy"));
        index.put(c.file(),c.seed());
        if(c.fixture()!=null)Files.write(legacy.resolve(c.file()+".dat"),c.fixture(),StandardOpenOption.CREATE_NEW);
        var err=new ByteArrayOutputStream();var prev=System.err;
        try(var capture=new PrintStream(err)){
            System.setErr(capture);try{require(m.invoke(null)==Unit.INSTANCE,"Unit identity");}finally{System.setErr(prev);}
        }
        try(var list=Files.list(legacy)){
            return new Result(ready,stamp,Map.copyOf(map),List.copyOf(trace),list.map(p->p.getFileName().toString()).sorted().toList(),err.toString().strip());
        }
    }
    static long key(int x,int y,int z){return ((x&0x3ffffffL)<<38)|((long)y<<26)|(z&0x3ffffffL);}
    static void assertOriginal(Case c,Result r){
        var expected=Map.of(123L,(byte)88); List<String> t=List.of("ready:true"); String err="";
        boolean ready=true,exists=c.fixture()!=null;
        switch(c.id()){
            case "real", "remap" -> {expected=Map.of(123L,(byte)88,key(-17,255,62),(byte)7,key(-32,0,48),(byte)0,key(17,128,-41),(byte)-1);t=List.of("index","existing","ready:true","Loaded 4 cached states in 23ms.");}
            case "zero-missing" -> {ready=false;t=List.of("ready:false");}
            case "empty" -> t=List.of("index","fresh","ready:true","Loaded 1 cached states in 23ms.");
            case "truncated", "negative-count", "negative-entries", "trailing" -> {expected=Map.of();t=List.of("index","fresh","ready:true");exists=false;err="Polinex: discarded an invalid pathfinder cache; using live chunks.";}
            case "bad-index" -> {expected=Map.of();t=List.of("index","ready:true");err="Polinex: pathfinder cache load failed; using live chunks.";}
        }
        var want=new Result(ready,1000,expected,t,exists?List.of(c.file()+".dat"):List.of(),err);
        require(want.equals(r),c.id()+" actual="+r+" expected="+want);
    }
    public static void main(String[] args) throws Exception {
        var orig=extract(Path.of(args[0]),"R2027Original");var rebuilt=extract(Path.of(args[1]),"R2027Rebuilt");
        Path base=Files.createTempDirectory(Path.of(args[2]),"fixtures-");
        var normal=Region.NORMAL;var def=Region.DEFAULT;var fb=Region.FALLBACK;
        var cases=List.of(new Case("real",111,normal,normal,existing,populated()),new Case("remap",-1,def,fb,existing,populated()),
            new Case("zero-present",0,def,def,existing,populated()),new Case("zero-malformed",0,def,def,null,ints(-1)),
            new Case("zero-missing",0,normal,normal,null,null),new Case("missing",111,normal,normal,null,null),
            new Case("wrong-region",111,def,def,null,populated()),new Case("empty",111,normal,normal,null,ints(0)),
            new Case("truncated",111,normal,normal,null,ints(1,1,1,2)),new Case("negative-count",111,normal,normal,null,ints(-1)),
            new Case("negative-entries",111,normal,normal,null,ints(1,-1,1,2)),new Case("trailing",111,normal,normal,null,ints(0,0)),
            new Case("bad-index",111,normal,normal,new Object(),ints(0)));
        int diff=0;
        for(var c:cases){var a=run(orig,base.resolve("a-"+c.id()),c);var b=run(rebuilt,base.resolve("b-"+c.id()),c);
            assertOriginal(c,a);if(!a.equals(b)){diff++;System.out.println(c.id()+" MISMATCH original="+a+" rebuilt="+b);}else System.out.println(c.id()+" OK "+a);}
        System.out.printf("cases=%d mismatches=%d%n",cases.size(),diff);if(diff>0)System.exit(2);
    }
}
