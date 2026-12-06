import java.io.*;
import java.lang.invoke.MethodHandles;
import java.lang.reflect.*;
import java.nio.file.*;
import java.util.*;
import java.util.zip.*;
import org.objectweb.asm.*;
import static org.objectweb.asm.Opcodes.*;
import me.octo.client.IIIIIIIIlIIIIIlIlllIllllIllllIlIlllIIllIIlllIIIlIIIlllIlIlIlIIlllIIlllIIIIIlIIIlIIllI;

// Executes exact archive methods with observable boundaries, without launching or sending telemetry.
public class R2028RegionTick {
    static final String SELF="R2028RegionTick", OBJ="Ljava/lang/Object;", STR="Ljava/lang/String;", MAP="Ljava/util/Map;";
    static final String BASE="me/octo/client/", UT=BASE+"utils/";
    static final String OWNER=UT+"IIlllIllIIllIIllIlIIlIlIlIlllllllIllIllIIIIllllIlIIIIIIlIllIIlllIlIlIIIIllllIlllllIIl";
    static final String EVENT="(L"+BASE+"events/impl/llIlIIIIlIlllIIllllIIllIllIIIlIIIIIIIlIIIllIIllIllllllllllIllIIIllIlIlIlIlIIlIIIllIII;)V";
    static final String GATE=UT+"lIIIllIIIllllIIllIlIlIlIllIIlIlllIIlIllIllIIlIlIIlIIIIlIIlIlIIlllIIlIIlIIlllIIlIllllI", PLAYER=UT+"player/IllIIlIIIIlIIIlIlIlllllIIIIlllllIlIllIllIIllIIlllIllllIIIlIIIllIIlIIIIllIlIlIIIlllIll", TIMER=UT+"lIIllIIIlllIIIlIIIIllllllIIlllIIllllIIIllllllllIIlIIIlllIllllIlllIllIIIIIIllIIIlllIlI", REGION=BASE+"IIIIIIIIlIIIIIlIlllIllllIllllIlIlllIIllIIlllIIIlIIIlllIlIlIlIIlllIIlllIIIIIlIIIlIIllI", TAB=UT+"lIIllIIIlIlIIIlIIIIIlIlIIlIIIIIIIIlIIllIIIIlIlllIIllIIllIIlllllllIIllIllIlllllIlIlIII", TELE=UT+"lIlIIlIlIlIlllIlllIIlllIlIllIIIIIlllIIIIllIIlllIlllllllIllIllIIIIlllIIlIIllIlllIIIlll";
    static final String MACRO_HOST=BASE+"lIlIllIlIlIllIlllllIlIlIIIlIllIIIllIIlllIIIIIIlIlIIllIIlIlllllIIIlllIlIllIIIlllIllIII", MACRO=BASE+"IllIllIlIIIlIllIllIllllllIlIllllllllIllIIlllIIIIIIIlllIIIllIlIllIIIlllIIllIIIlIIlIIlI", CUR="IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll", LAST="lIlIIllIIIIIIIIlIllIllIllIIIlIlllIlIlIllIlIIlllIllIIIllllllIlIlIIlIIIllIIIlIIlIIIIlll", LOCK="IlIIlllIllIIlIlllIlIIlIIlIIIlllIIIllIlIllllllIlllIIIIIIlIlIIIIllIIlllIIlIlIIIIlllllII", RT="L"+REGION+";";
    static final String SWITCH=OWNER+"$llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll";
    static final String LABEL="("+RT+")"+STR, RELAY="(Lkotlin/NoWhenBranchMatchedException;)Lkotlin/NoWhenBranchMatchedException;";
    static final String[] HOSTS={OWNER,SWITCH};
    static final IIIIIIIIlIIIIIlIlllIllllIllllIlIlllIIllIIlllIIIlIIIlllIlIlIlIIlllIIlllIIIIIlIIIlIIllI DEFAULT=IIIIIIIIlIIIIIlIlllIllllIllllIlIlllIIllIIlllIIIlIIIlllIlIlIlIIlllIIlllIIIIIlIIIlIIllI.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl, LOBBY=IIIIIIIIlIIIIIlIlllIllllIllllIlIlllIIllIIlllIIIlIIIlllIlIlIlIIlllIIlllIIIIIlIIIlIIllI.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl, LIMBO=IIIIIIIIlIIIIIlIlllIllllIllllIlIlllIIllIIlllIIIlIIIlllIlIlIlIIlllIIlllIIIIIlIIIlIIllI.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII;
    static final IIIIIIIIlIIIIIlIlllIllllIllllIlIlllIIllIIlllIIIlIIIlllIlIlIlIIlllIIlllIIIIIlIIIlIIllI MINES=IIIIIIIIlIIIIIlIlllIllllIllllIlIlllIIllIIlllIIIlIIIlllIlIlIlIIlllIIlllIIIIIlIIIlIIllI.IIllIlIIIIlIllllllllllIlIIllIIIIllIlIllIlllIIlIIlIIIIIlIlIIlIlIIlIllIllIIIIIllllIlIIl, HUB=IIIIIIIIlIIIIIlIlllIllllIllllIlIlllIIllIIlllIIIlIIIlllIlIlIlIIlllIIlllIIIIIlIIIlIIllI.lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI;
    static final Object RECEIVER=new Object();
    static final List<String> trace=new ArrayList<>();
    static final RuntimeException fault=new kotlin.NoWhenBranchMatchedException();
    static final class Boundaries extends ClassLoader {
        final Path jar; final String target;
        Boundaries(Path jar,String target){super(R2028RegionTick.class.getClassLoader());this.jar=jar;this.target=target;}
        Class<?> holder() throws IOException {
            var code=archive(jar,SWITCH);return defineClass(SWITCH.replace('/','.'),code,0,code.length);
        }
        Class<?> define(byte[] code){return defineClass(target,code,0,code.length);}
    }
    record In(boolean event,boolean gated,boolean world,boolean locked,boolean elapsed,boolean sky,boolean lobby,int lines,IIIIIIIIlIIIIIlIlllIllllIllllIlIlllIIllIIlllIIIlIIIlllIlIlIlIIlllIIlllIIIIIlIIIlIIllI last,int macro,int throwAt){}
    record Result(IIIIIIIIlIIIIIlIlllIllllIllllIlIlllIIllIIlllIIIlIIIlllIlIlIlIIlllIIlllIIIIIlIIIlIIllI current,IIIIIIIIlIIIIIlIlllIllllIllllIlIlllIIllIIlllIIIlIIIlllIlIlIlIIlllIIlllIIIIIlIIIlIIllI last,List<String> trace,String thrown){}
    record Probe(Method tick,Method label,int[] mapping){}
    static In in; static int[] switches; static IIIIIIIIlIIIIIlIlllIllllIllllIlIlllIIllIIlllIIIlIIIlllIlIlIlIIlllIIlllIIIIIlIIIlIIllI current,last;
    static void req(boolean b,Object detail){if(!b)throw new AssertionError(detail);}
    static Object touch(String x){trace.add(x);return RECEIVER;}
    public static String gate(){touch("gate");return in.gated?"on":null;}
    public static boolean world(){touch("world");return in.world;}
    public static boolean locked(){touch("locked");return in.locked;}
    public static IIIIIIIIlIIIIIlIlllIllllIllllIlIlllIIllIIlllIIIlIIIlllIlIlIlIIlllIIlllIIIIIlIIIlIIllI current(){touch("current");return current;}
    public static IIIIIIIIlIIIIIlIlllIllllIllllIlIlllIIllIIlllIIIlIIIlllIlIlIlIIlllIIlllIIIIIlIIIlIIllI last(){touch("last");return last;}
    public static void setCurrent(IIIIIIIIlIIIIIlIlllIllllIllllIlIlllIIllIIlllIIIlIIIlllIlIlIlIIlllIIlllIIIIIlIIIlIIllI r){touch("current="+r);current=r;}
    public static void setLast(IIIIIIIIlIIIIIlIlllIllllIllllIlIlllIIllIIlllIIIlIIIlllIlIlIlIIlllIIlllIIIIIlIIIlIIllI r){touch("last="+r);last=r;}
    public static Object timer(){return touch("timer");}
    public static Object tab(){return touch("tab");}
    public static boolean elapsed(Object o,Number n){req(o==RECEIVER&&n.equals(500),n);touch("elapsed");return in.elapsed;}
    public static void reset(Object o){req(o==RECEIVER,o);touch("reset");}
    public static boolean sky(Object o){req(o==RECEIVER,o);touch("sky");return in.sky;}
    public static boolean lobby(Object o){req(o==RECEIVER,o);touch("lobby");return in.lobby;}
    public static List<String> lines(Object o){req(o==RECEIVER,o);touch("lines");return switch(in.lines){
        case 0->List.of(); case 1->List.of("other","area: ignore","Area: Hub","Area: Dwarven Mines");
        case 2->List.of("Area: Dwarven Mines"); case 3->Arrays.asList("Area: nope",null); case 4->Arrays.asList(null,"Area: Hub"); default->throw fault;};}
    public static IIIIIIIIlIIIIIlIlllIllllIllllIlIlllIIllIIlllIIIlIIIlllIlIlIlIIlllIIlllIIIIIlIIIlIIllI parse(Object o,String name){req(o==RECEIVER,o);touch("parse:"+name);return switch(name){case "Hub"->HUB;case "Dwarven Mines"->MINES;default->DEFAULT;};}
    public static Object macro(){touch("macro");return in.macro==0?null:RECEIVER;}
    public static String macroName(Object o){req(o==RECEIVER,o);touch("macroName");return in.macro==1?null:"macro-fixture";}
    public static boolean emit(String n,Map<?,?> m,boolean a,boolean b){touch(n+" "+m+" "+a+" "+b);if(in.throwAt==1)throw fault;return false;}
    public static int[] switches(){return switches;}
    static byte[] archive(Path p,String n) throws IOException {
        try(var z=new ZipFile(p.toFile());var in=z.getInputStream(Objects.requireNonNull(z.getEntry(n+".class")))){return in.readAllBytes();}
    }
    static Probe extract(Path jar,String target,boolean original) throws Exception {
        var loader=new Boundaries(jar,target); int[] table=null;
        if(original)table=(int[])loader.holder().getField("IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl").get(null);
        if(!original) {
            var holder=Class.forName((OWNER+"$1").replace('/','.'));
            var f=holder.getDeclaredField("$SwitchMap$"+REGION.replace('/','$'));
            f.setAccessible(true);table=(int[])f.get(null);
        }
        var out=new ClassWriter(ClassWriter.COMPUTE_FRAMES); var cr=new ClassReader(archive(jar,OWNER));
        out.visit(cr.readUnsignedShort(6),ACC_PUBLIC,target,null,"java/lang/Object",null);
        int[] found={0};
        cr.accept(new ClassVisitor(ASM9){
            @Override public MethodVisitor visitMethod(int a,String n,String d,String s,String[] e){
                String method,desc;
                if(n.equals("a")&&d.equals(EVENT)){method="tick";desc="("+OBJ+OBJ+")V";}
                else if(n.equals("a")&&d.equals(RELAY)){method="relay";desc=d;}
                else if(n.equals("c")&&d.equals(LABEL)){method="label";desc="("+OBJ+RT+")"+STR;}
                else return null;
                found[0]++;
                return new MethodVisitor(ASM9,out.visitMethod(ACC_PUBLIC|ACC_STATIC,method,desc,null,e)){
                    void call(String m,String d){super.visitMethodInsn(INVOKESTATIC,SELF,m,d,false);}
                    @Override public void visitFieldInsn(int op,String h,String f,String d){
                        if(h.equals(REGION)||!h.startsWith(BASE)){super.visitFieldInsn(op,h,f,d);return;}
                        if(h.equals(OWNER)&&d.equals(RT)&&(f.equals(CUR)||f.equals(LAST))){
                            String m=f.equals(CUR)?"current":"last";
                            if(op==GETSTATIC)call(m,"()"+RT);else if(op==PUTSTATIC)call(f.equals(CUR)?"setCurrent":"setLast","("+RT+")V");else throw new AssertionError(op);return;
                        }
                        req(op==GETSTATIC,h+"."+f+d);
                        if(h.equals(OWNER)&&f.equals(LOCK)&&d.equals("Z"))call("locked","()Z");
                        else if(h.equals(OWNER)&&f.equals("lIIIIIIlllIlllllIlllIllIIIlIlllIllIlIllIIIlllIlIllIlIllllllIIlIIlIlllIIIlIIIlIIlIlIIl")&&d.equals("L"+TIMER+";"))call("timer","()"+OBJ);
                        else if(h.equals(TAB)&&f.equals("IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI")&&d.equals("L"+TAB+";"))call("tab","()"+OBJ);
                        else if(h.equals(MACRO_HOST)&&f.equals("llIIlIIIlIlIlIIIllIlIlllllllllIllIlIlIIIlIlIllIllIIIllIIlllllIIllIlIIlIllllIlIllIlllI")&&d.equals("L"+MACRO+";"))call("macro","()"+OBJ);
                        else if((h.equals(SWITCH)||h.equals(OWNER+"$1"))&&d.equals("[I"))call("switches","()[I");
                        else throw new AssertionError(h+"."+f+d);
                    }
                    @Override public void visitMethodInsn(int op,String h,String m,String d,boolean itf){
                        if(!h.startsWith(BASE)||h.equals(REGION)){super.visitMethodInsn(op,h,m,d,itf);return;}
                        if(h.equals(OWNER)&&m.equals("a")&&op==INVOKESTATIC&&d.equals(RELAY))super.visitMethodInsn(op,target,"relay",d,false);
                        else if(h.equals(OWNER)&&m.equals("c")&&op==INVOKEVIRTUAL&&d.equals(LABEL))super.visitMethodInsn(INVOKESTATIC,target,"label","("+OBJ+RT+")"+STR,false);
                        else if(h.equals(GATE)&&m.equals("c")&&op==INVOKESTATIC&&d.equals("()"+STR))call("gate",d);
                        else if(h.equals(PLAYER)&&m.equals("m")&&op==INVOKESTATIC&&d.equals("()Z"))call("world",d);
                        else if(h.equals(TIMER)&&m.equals("a")&&op==INVOKEVIRTUAL&&d.equals("(Ljava/lang/Number;)Z"))call("elapsed","("+OBJ+"Ljava/lang/Number;)Z");
                        else if(h.equals(TIMER)&&m.equals("f")&&op==INVOKEVIRTUAL&&d.equals("()V"))call("reset","("+OBJ+")V");
                        else if(h.equals(OWNER)&&op==INVOKEVIRTUAL&&d.equals("()Z")&&(m.equals("h")||m.equals("i")))call(m.equals("h")?"sky":"lobby","("+OBJ+")Z");
                        else if(h.equals(OWNER)&&op==INVOKEVIRTUAL&&m.equals("a")&&d.equals("("+STR+")"+RT))call("parse","("+OBJ+STR+")"+RT);
                        else if(h.equals(TAB)&&op==INVOKEVIRTUAL&&m.equals("h")&&d.equals("()Ljava/util/List;"))call("lines","("+OBJ+")Ljava/util/List;");
                        else if(h.equals(MACRO)&&op==INVOKEVIRTUAL&&m.equals("aj")&&d.equals("()"+STR))call("macroName","("+OBJ+")"+STR);
                        else if(h.equals(TELE)&&op==INVOKESTATIC&&m.equals("a")&&d.equals("("+STR+MAP+"ZZ)Z"))call("emit",d);
                        else throw new AssertionError(h+"."+m+d);
                    }
                };
            }
        },ClassReader.SKIP_DEBUG|ClassReader.SKIP_FRAMES);
        req(found[0]>=2,found[0]);out.visitEnd(); Class<?> t=loader.define(out.toByteArray());
        return new Probe(t.getMethod("tick",Object.class,Object.class),t.getMethod("label",Object.class,IIIIIIIIlIIIIIlIlllIllllIllllIlIlllIIllIIlllIIIlIIIlllIlIlIlIIlllIIlllIIIIIlIIIlIIllI.class),table);
    }
    static Result run(Probe p,In fixture) throws Exception {
        in=fixture;switches=p.mapping;current=LIMBO;last=in.last;trace.clear();String thrown="none";
        try {p.tick.invoke(null,RECEIVER,in.event?RECEIVER:null);}
        catch(InvocationTargetException e){Throwable t=e.getCause();thrown=t==fault?"same injected exception":t.getClass().getName();if(t instanceof LinkageError)throw e;}
        return new Result(current,last,List.copyOf(trace),thrown);
    }
    public static void main(String[] args) throws Exception {
        var a=extract(Path.of(args[0]),"R2028Original",true);var b=extract(Path.of(args[1]),"R2028Rebuilt",false);
        int labels=0,diff=0;
        for(var region:IIIIIIIIlIIIIIlIlllIllllIllllIlIlllIIllIIlllIIIlIIIlllIlIlIlIIlllIIlllIIIIIlIIIlIIllI.values()){
            switches=a.mapping; Object x=a.label.invoke(null,RECEIVER,region); switches=b.mapping;Object y=b.label.invoke(null,RECEIVER,region);
            labels++;if(!Objects.equals(x,y)){diff++;System.out.println("label mismatch "+region+": "+x+" vs "+y);} else System.out.println("label OK "+region.name()+" -> "+x);
        }
        int cases=0;
        for(boolean event:new boolean[]{false,true})for(boolean gate:new boolean[]{false,true})for(boolean world:new boolean[]{false,true})
        for(boolean locked:new boolean[]{false,true})for(boolean elapsed:new boolean[]{false,true})for(boolean sky:new boolean[]{false,true})
        for(boolean lobby:new boolean[]{false,true})for(int lines=0;lines<=5;lines++)for(var last:new IIIIIIIIlIIIIIlIlllIllllIllllIlIlllIIllIIlllIIIlIIIlllIlIlIlIIlllIIlllIIIIIlIIIlIIllI[]{DEFAULT,LOBBY,LIMBO,MINES,HUB})
        for(int macro=0;macro<3;macro++)for(int fail=0;fail<=1;fail++) {
            var in=new In(event,gate,world,locked,elapsed,sky,lobby,lines,last,macro,fail);
            var x=run(a,in);var y=run(b,in);cases++;
            if(!x.equals(y)){if(diff++<32)System.out.println("mismatch "+in+"\norig="+x+"\nbuilt="+y);}
        }
        System.out.printf("labels=%d cases=%d mismatches=%d%n",labels,cases,diff);if(diff>0)System.exit(2);
    }
}
