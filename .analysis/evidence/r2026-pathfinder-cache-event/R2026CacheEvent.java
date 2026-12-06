import java.io.*;
import java.lang.invoke.MethodHandles;
import java.lang.reflect.*;
import java.nio.file.*;
import java.util.*;
import java.util.zip.*;
import org.objectweb.asm.*;
import static org.objectweb.asm.Opcodes.*;

// Executes the selected JVM method from each artifact, replacing the host dependencies with traced fixtures.
public class R2026CacheEvent {
    static final String OWNER = "me/octo/client/utils/player/pathfinder/IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI";
    static final String EVENT = "(Lme/octo/client/events/impl/llIlIIIIlIlllIIllllIIllIllIIIlIIIIIIIlIIIllIIllIllllllllllIllIIIllIlIlIlIlIIlIIIllIII;)V";
    static final String SELF = "R2026CacheEvent";
    static final String OBJ = "Ljava/lang/Object;";
    static final String LAST = "IIlIllIIlllllIlIlllllllIllllIIlIIIllIIllIIllIlIIIllllIIIlllIllIIIIlIlIIIllIllllIlIlll";
    static final String READY = "lIllllIlllIIllIllllllIIIIIIIIIIllIIlllIIIlllIIlIIIIllIIllIIllIIllIIIIlllIIIlIlllIlIlI";
    static final String MAP = "lIlIllIlIlIIlIllIlllllIlIllIlIIllIlIIIIlllIIIIlIIIIIlllIIIlIIIIlIIIIllllllIIIIllIIllI";
    static final String PATH = "llIlIIllIIllIIlIIlIlIlIIlIlllIlIlIIIIllIlllIlIllIIlIIIIIIIlIIllllIIIIlIIllIlIIIIIllll";
    static final String REGISTRY = "me/octo/client/utils/IIlllIllIIllIIllIlIIlIlIlIlllllllIllIllIIIIllllIlIIIIIIlIllIIlllIlIlIIIIllllIlllllIIl";
    static final String COMPUTE = "me/octo/client/utils/player/pathfinder/IlIllIIllIIIlllIlIIlIlIIIIIIlIIlIIlllIIIlIllIllllIlIIlIIlllIIIllIllIllIIlIIIlllllIllI";
    static final String TOOLS = "me/octo/client/utils/player/IlIllIIllIIIlllIlIIlIlIIIIIIlIIlIIlllIIIlIllIllllIlIIlIIlllIIIllIllIllIIlIIIlllllIllI";
    static final String EXEC = "me/octo/client/utils/IIIlIIIIlIlIIllIIIIIlIlllIIIIlllIllllIllllIllllIIllllIlIIIlIlIIIIIIlllIIIlllIllIIIlII";
    enum Region { DEFAULT, A, B }
    static final List<String> trace = new ArrayList<>();
    static final RuntimeException fault = new IllegalStateException("injected");
    static final Object task = new Object();
    static final HashMap<Long, Byte> cache = new HashMap<>();
    static Region last, current;
    static boolean ready, path, player, hasTool;
    static int mode, faultSite, calls;
    public static Object getLast() { trace.add("getLast"); return last; }
    public static void setLast(Object r) { last=(Region)r; trace.add("setLast:"+last); }
    public static boolean getReady() { trace.add("getReady"); return ready; }
    public static void setReady(boolean value) { ready=value; trace.add("setReady:"+value); }
    public static boolean getPath() { trace.add("getPath"); return path; }
    public static void setPath(boolean value) { path=value; trace.add("setPath:"+value); }
    public static Object getMap() { trace.add("getMap"); return cache; }
    public static Object sentinel() { trace.add("defaultRegion"); return Region.DEFAULT; }
    public static Object registry() { trace.add("registry"); return SELF; }
    public static Object compute() { trace.add("compute"); return SELF; }
    public static Object tools() { trace.add("tools"); return SELF; }
    public static Object executor() { trace.add("executor"); return SELF; }
    public static Object region(Object receiver) { if (receiver != SELF) throw new AssertionError(); trace.add("region"); if (++calls==faultSite) throw fault; return current; }
    public static int mode() { trace.add("mode"); return mode; }
    public static Throwable identity(Throwable t) { return t; }
    public static void param(Object value, String name) { trace.add("param:"+name); if (value==null) throw new NullPointerException(name); }
    public static void clear(Object map) { if (map!=cache) throw new AssertionError(); cache.clear(); trace.add("clear"); }
    public static void publish(Object receiver, Object map) { if (receiver!=SELF || map!=cache || !cache.isEmpty()) throw new AssertionError(); trace.add("publish"); }
    public static Object task() { trace.add("task"); return task; }
    public static Object enqueue(Object receiver,Object body) { if (receiver!=SELF || body!=task) throw new AssertionError(); trace.add("enqueue"); if (faultSite==4) throw fault; return new Object(); }
    public static Object minecraft(Object receiver) { if (receiver==null) throw new AssertionError(); trace.add("minecraft"); return SELF; }
    public static Object player(Object receiver) { if (receiver!=SELF) throw new AssertionError(); trace.add("player"); return player?SELF:null; }
    public static Object tool(Object receiver) { if (receiver!=SELF) throw new AssertionError(); trace.add("tool"); if (faultSite==5) throw fault; return hasTool?SELF:null; }
    public static void update(Object receiver,boolean value) { if (receiver!=SELF) throw new AssertionError(); trace.add("update:"+value); if (faultSite==6) throw fault; }

    static Method extract(Path archive, String name) throws Exception {
        var out=new ClassWriter(ClassWriter.COMPUTE_FRAMES | ClassWriter.COMPUTE_MAXS);
        out.visit(V25, ACC_FINAL | ACC_PUBLIC, name, null, "java/lang/Object", null);
        byte[] bytes;
        if (Files.isDirectory(archive)) bytes=Files.readAllBytes(archive.resolve(OWNER+".class"));
        else try(var zip=new ZipFile(archive.toFile())) { bytes=zip.getInputStream(zip.getEntry(OWNER+".class")).readAllBytes(); }
        new ClassReader(bytes).accept(new ClassVisitor(ASM9) {
            public MethodVisitor visitMethod(int access,String method,String desc,String sig,String[] ex) {
                if (!method.equals("a") || !desc.equals(EVENT)) return null;
                return new MethodVisitor(ASM9, out.visitMethod(ACC_PUBLIC|ACC_STATIC,"event","("+OBJ+OBJ+")V",null,null)) {
                    void call(String method,String desc) { super.visitMethodInsn(INVOKESTATIC, SELF, method, desc, false); }
                    @Override public void visitInvokeDynamicInsn(String m,String d,Handle h,Object... args) {
                        if (!m.equals("invoke") || !d.equals("()Lkotlin/jvm/functions/Function0;") || args.length!=3 || !(args[1] instanceof Handle body) || !body.getOwner().equals(OWNER) || !body.getDesc().equals("()Lkotlin/Unit;")) throw new AssertionError(m+d);
                        call("task","()"+OBJ);
                    }
                    @Override public void visitFieldInsn(int op,String host,String f,String d) {
                        if (host.equals(OWNER)) {
                            String v=switch(f) { case LAST -> "Last"; case READY -> "Ready"; case MAP -> "Map"; case PATH -> "Path"; default -> throw new AssertionError(f); };
                            String type=d.equals("Z")?"Z":OBJ;
                            call((op==GETSTATIC?"get":"set")+v,op==GETSTATIC?"()"+type:"("+type+")V"); return;
                        }
                        if (op==GETFIELD && host.equals("net/minecraft/client/Minecraft") && f.equals("player")) { call("player","("+OBJ+")"+OBJ); return; }
                        String target=switch(host) { case REGISTRY -> "registry"; case COMPUTE -> "compute"; case TOOLS -> "tools"; case EXEC -> "executor"; default -> "sentinel"; };
                        if (op!=GETSTATIC || !d.equals("L"+host+";") || (target.equals("sentinel")&&!host.endsWith("IIIlIIllI"))) throw new AssertionError(host+"."+f+d);
                        call(target,"()"+OBJ);
                    }
                    @Override public void visitMethodInsn(int op,String host,String m,String d,boolean itf) {
                        if (host.startsWith(OWNER+"$") && m.equals("k") && d.equals("()I")) call("mode","()I");
                        else if (host.equals("kotlin/jvm/internal/Intrinsics") && m.equals("checkNotNullParameter")) call("param",d);
                        else if (host.equals(OWNER) && d.equals("(Ljava/lang/Throwable;)Ljava/lang/Throwable;")) call("identity",d);
                        else if (host.equals(OWNER) && d.equals("()Lnet/minecraft/client/Minecraft;")) call("minecraft","("+OBJ+")"+OBJ);
                        else if (host.equals(REGISTRY) && m.equals("g")) call("region","("+OBJ+")"+OBJ);
                        else if (host.equals("it/unimi/dsi/fastutil/longs/Long2ByteOpenHashMap") && m.equals("clear")) call("clear","("+OBJ+")V");
                        else if (host.equals(COMPUTE) && m.equals("a") && d.equals("(Lit/unimi/dsi/fastutil/longs/Long2ByteOpenHashMap;)V")) call("publish","("+OBJ+OBJ+")V");
                        else if (host.equals(COMPUTE) && m.equals("a") && d.equals("(Z)V")) call("update","("+OBJ+"Z)V");
                        else if (host.equals(TOOLS) && m.equals("n")) call("tool","("+OBJ+")"+OBJ);
                        else if (host.equals(EXEC) && m.equals("a") && d.equals("(Lkotlin/jvm/functions/Function0;)Ljava/util/concurrent/Future;")) call("enqueue","("+OBJ+OBJ+")"+OBJ);
                        else throw new AssertionError(host+"."+m+d);
                    }
                };
            }
        },ClassReader.SKIP_DEBUG | ClassReader.SKIP_FRAMES);
        out.visitEnd();
        return MethodHandles.lookup().defineClass(out.toByteArray()).getMethod("event",Object.class,Object.class);
    }

    record Input(int gate,Region current,Region last,boolean ready,boolean present,boolean tool,int fault,boolean event) {}
    record Result(List<String> trace,Region last,boolean ready,boolean path,Map<Long,Byte> cache,String exception) {}
    static Result invoke(Method m,Input i) throws Exception {
        mode=i.gate; current=i.current; last=i.last; ready=i.ready; player=i.present; hasTool=i.tool; faultSite=i.fault;
        cache.clear(); cache.put(42L,(byte)7); trace.clear(); calls=0; path=false; String thrown="none";
        try { m.invoke(null, SELF, i.event?SELF:null); }
        catch(InvocationTargetException e) { var t=e.getCause(); thrown=t==fault?"same injected exception":t.getClass().getName()+":"+t.getMessage(); }
        return new Result(List.copyOf(trace),last,ready,path,Map.copyOf(cache),thrown);
    }
    public static void main(String[] args) throws Exception {
        Method original=extract(Path.of(args[0]),"R2026OriginalEvent"), rebuilt=extract(Path.of(args[1]),"R2026RebuiltEvent");
        int cases=0, diff=0;
        for (int gate:new int[]{0,111}) for(var current:Region.values()) for(var last:Region.values())
        for(boolean ready:new boolean[]{false,true}) for(boolean present:new boolean[]{false,true}) for(boolean tool:new boolean[]{false,true})
        for(int fault=0;fault<=6;fault++) for(boolean event:new boolean[]{false,true}) {
            var in=new Input(gate,current,last,ready,present,tool,fault,event);
            var a=invoke(original,in); var b=invoke(rebuilt,in); cases++;
            if(!a.equals(b)) { if(diff++==0) System.out.println("First mismatch: "+in+"\noriginal="+a+"\nrebuilt="+b); }
        }
        System.out.printf("cases=%d mismatches=%d%n",cases,diff);
        if(diff!=0) System.exit(2);
    }
}
