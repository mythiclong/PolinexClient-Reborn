import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.charset.StandardCharsets;
import java.nio.file.Path;
import java.security.MessageDigest;
import java.util.*;
import java.util.concurrent.*;
import java.util.regex.Pattern;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import org.objectweb.asm.*;
import org.objectweb.asm.commons.ClassRemapper;
import org.objectweb.asm.commons.Remapper;
import org.objectweb.asm.tree.*;
import static org.objectweb.asm.Opcodes.*;

/** Real packet handler, worker, hand-off flags and next tick on a common subject.
 * Most scenes control the two sleeps. Positive controls keep the actual JVM
 * thread and Thread.sleep calls, including an interrupt before the first wait.
 */
public class CommissionCompletionProbe {
    static final String P="me/octo/client/",U=P+"utils/",MC="net/minecraft/";
    static final String OWNER=DwarvenDispatchProbe.OWNER, STATE=DwarvenDispatchProbe.STATE;
    static final String EVENT=P+"events/impl/IlIIIlIlIIlIlllIlIIlIIllIllIlllllIIIlIllllIlIIIlIlIlllllIIIIIllIlllIlIlllllIlllIlIIll", CLEAR=P+"events/impl/IIIIlllIlllIllIlllIIlIlIlIIIlIlIlllIlIlIlIIIlIlIllIlllIlIllllIlIlIIllllIllIllIlIIlIIl";
    static final String CHAT="c(L"+EVENT+";)V", WORK="a(L"+OWNER+";L"+STATE+";)V";
    static final String RESET="b(L"+CLEAR+";)V";
    static final String KW=DwarvenDispatchProbe.KW;
    static final String FINISH="Titanium Miner Commission Complete! Visit an emissary.";
    static final InterruptedException INTERRUPTED=new InterruptedException("controlled wait");
    static final IllegalStateException TIMER_READ=new IllegalStateException("unrelated timer reached");
    static final class Run {
        final Case scene;
        final CountDownLatch started=new CountDownLatch(1);
        volatile Thread thread;
        volatile Throwable thrown;
        Runnable job;
        Function0<?> later;
        int sleep,active,startedCount,delayed,clock;
        Run(Case scene){this.scene=scene;}
    }
    static Run run;
    static void note(String value){DwarvenDispatchProbe.event(value);}
    static void check(boolean v,Object why){if(!v)throw new AssertionError(why);}
    public interface Packet {}
    public record Message(String raw,boolean overlayFlag) implements Packet {
        public boolean overlay(){note("overlay");return overlayFlag;}
        public DwarvenDispatchProbe.Text content(){
            note("content");return ()->{note("string");return raw;};
        }
    }
    public static class Received {
        public final Packet IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI;
        Received(Packet packet){IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI=packet;}
    }
    public static class Cleared {}
    public static class PatternBase {
        public static final Pattern IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll=Pattern.compile("(?i)§[0-9A-FK-OR]");
    }
    public static final class Formatting {
        public static Formatting IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI;
        final Method strip;
        final Object instance;
        Formatting(Path archive) throws Exception {
            Class<?> type=MethodFixture.extract(archive,U+"IIllIIIlIllllIlIlIIIlIIIlIIIlIIllIIllIIlIllIIIIlIlIIllIIllIIllllIlIIllIIIIIIllIllIlll",PatternBase.class,
                    Map.of(),"a(Ljava/lang/String;)Ljava/lang/String;");
            instance=type.getConstructor().newInstance();
            strip=type.getMethod("a",String.class);
        }
        public String a(String raw){
            try {
                String text=(String)strip.invoke(instance,raw);
                note("text="+text);return text;
            }catch(ReflectiveOperationException e){throw new AssertionError(e);}
        }
    }
    public static final class Timers {
        public static final Timers IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl=new Timers();
        public ScheduledFuture<?> a(long delay,Function0<?> f) {
            note("schedule="+delay);
            check(delay==1000 && run.later==null,delay);
            run.delayed++;
            run.later=f;
            return new FutureToken();
        }
    }
    static final class FutureToken extends CompletableFuture<Object> implements ScheduledFuture<Object> {
        public long getDelay(TimeUnit unit){return unit.convert(1000,TimeUnit.MILLISECONDS);}
        public int compareTo(Delayed other){return Long.compare(getDelay(TimeUnit.MILLISECONDS),other.getDelay(TimeUnit.MILLISECONDS));}
    }
    public static final class Delays {
        public static final Delays IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl=new Delays();
        public int f() {
            note("delay-f");
            if (!run.scene.live) return 203;
            run.thread=Thread.currentThread();
            run.thread.setUncaughtExceptionHandler((thread,ex)->run.thrown=ex);
            run.startedCount++;
            run.started.countDown();
            if(run.scene.change==Change.INTERRUPT1) run.thread.interrupt();
            return 1;
        }
        public int g() {
            note("delay-g");
            if (!run.scene.live) return 407;
            check(Thread.currentThread()==run.thread,"worker switched");
            if(run.scene.change==Change.INTERRUPT2) run.thread.interrupt();
            return 1;
        }
    }
    public static final class Queued {
        final Runnable f;
        public Queued(Runnable f){this.f=f;note("new");}
        public void start(){
            note("start");
            check(run.job==null,"duplicate callback");
            run.job=f;run.startedCount++;
        }
        public static void sleep(long ms) throws InterruptedException {
            note("sleep="+ms);
            int nth=++run.sleep;
            Change kind=run.scene.change;
            if (kind==Change.INTERRUPT1 && nth==1 || kind==Change.INTERRUPT2 && nth==2) throw INTERRUPTED;
            if (kind==Change.STAGE1 && nth==1 || kind==Change.STAGE2 && nth==2)
                DwarvenDispatchProbe.s.state=22;
        }
    }
    public static class Host extends DwarvenDispatchProbe.Host {
        public boolean G() {
            note("enabled");
            int n=++run.active;
            return !(run.scene.change==Change.DISABLE1 && n==1 || run.scene.change==Change.DISABLE2 && n==2);
        }
        @Override public DwarvenDispatchProbe.Destination aJ() {
            // This input belongs to the 15-second timer helper. Reaching it
            // instead of the completion worker is the negative control.
            note("timer-read");run.clock++;throw TIMER_READ;
        }
    }

    /** Reuse the dispatch fixture types, retaining the actual tick, state
     * tables and lambda bootstrap targets from the archive under test.
     */
    static final class Loader extends ClassLoader {
        Loader(){super(CommissionCompletionProbe.class.getClassLoader());}
        Class<?> lift(Path archive,boolean live)throws Exception{
            for(String id:List.of(DwarvenDispatchProbe.PENDING,STATE,DwarvenDispatchProbe.ZONE,DwarvenDispatchProbe.TABLE)) {
                byte[] data=MethodFixture.bytes(archive,id);
                defineClass(id.replace('/','.'),data,0,data.length);
            }
            var types=new HashMap<>(DwarvenDispatchProbe.TYPES);
            types.put(EVENT,Received.class);
            types.put(CLEAR,Cleared.class);
            types.put(MC+"network/protocol/Packet",Packet.class);
            types.put(MC+"network/protocol/game/ClientboundSystemChatPacket",Message.class);
            types.put(U+"IIllIIIlIllllIlIlIIIlIIIlIIIlIIllIIllIIlIllIIIIlIlIIllIIllIIllllIlIIllIIIIIIllIllIlll",Formatting.class);
            types.put(U+"IIIlIIIIlIlIIllIIIIIlIlllIIIIlllIllllIllllIllllIIllllIlIIIlIlIIIIIIlllIIIlllIllIIIlII",Timers.class);
            types.put(P+"IIlllllIlIlllIllllIlllIllIllIIllIIIIlllIIlIlllIlIlIlIlIIllllIllIIIlIlIIIIlIIIlllIIllI",Delays.class);
            if (!live) types.put("java/lang/Thread",Queued.class);
            var source=new ClassNode();
            new ClassReader(MethodFixture.bytes(archive,OWNER)).accept(source,ClassReader.SKIP_DEBUG|ClassReader.EXPAND_FRAMES);
            var methods=new HashSet<>(List.of(MethodFixture.withClosures(archive,OWNER,CHAT,RESET,WORK,
                    "a(L"+OWNER+";)J","j(L"+OWNER+";)Lkotlin/Unit;","bt()V",
                    "aC()V","a("+KW+")"+KW,"bp()Z","br()V",DwarvenDispatchProbe.DEFAULT)));
            String parent=Type.getInternalName(Host.class),child=parent+"$Subject";
            var out=new ClassNode();
            out.visit(source.version,ACC_PUBLIC|ACC_SUPER,OWNER,null,parent,null);
            var ctor=out.visitMethod(ACC_PUBLIC,"<init>","()V",null,null);
            ctor.visitCode();ctor.visitVarInsn(ALOAD,0);
            ctor.visitMethodInsn(INVOKESPECIAL,parent,"<init>","()V",false);
            ctor.visitInsn(RETURN);ctor.visitMaxs(1,1);ctor.visitEnd();
            int frames=0;
            for (var m:source.methods) {
                if (!methods.remove(m.name+m.desc) && !(m.name+m.desc).equals(
                        "sneakyThrow(Ljava/lang/Throwable;)Ljava/lang/RuntimeException;"))continue;
                // Same neutral frame repair as DwarvenDispatchProbe. Preserve every opcode.
                if(m.name.equals("aC"))for(var insn:m.instructions){
                    if(insn.getOpcode()!=NOP || !(insn.getPrevious() instanceof JumpInsnNode jump)
                            || jump.getOpcode()!=GOTO)continue;
                    check(insn.getNext()==jump.label,"dead nop target");
                    var frame=(FrameNode)jump.label.getNext();
                    check(frame.type==F_NEW && frame.stack.isEmpty(),"tick frame");
                    m.instructions.insertBefore(insn,new FrameNode(F_NEW,frame.local.size(),frame.local.toArray(),0,new Object[0]));
                    frames++;
                }
                out.methods.add(m);
            }
            check(methods.isEmpty() && frames<=1,methods);
            var writer=new ClassWriter(0);
            out.accept(new ClassRemapper(writer,new Remapper(ASM9){
                @Override public String map(String name) {
                    if(name.equals(OWNER))return child;
                    var a=types.get(name);
                    return a==null?name:Type.getInternalName(a);
                }
            }));
            byte[] raw=writer.toByteArray();
            return defineClass(child.replace('/','.'),raw,0,raw.length);
        }
    }
    enum Change { NORMAL, DISABLE1, DISABLE2, STAGE1, STAGE2, INTERRUPT1, INTERRUPT2,
        AFTER_CAPTURE, GUARD, ALTERNATE, OVERLAY, OTHER_PACKET, NULL_EVENT,
        NULL_PACKET, CLEAR_FLAG, OLD_DONE, OLD_BUSY }
    record Case(int stage,String text,Change change,boolean travel,boolean held,int inject,boolean live) {}
    record Result(String error,int jobs,int delayed,int timer,boolean busy,boolean done,
                  boolean area,boolean route,boolean consumed,boolean returned,List<String> log) {}
    record Program(Class<?> type,Method message,Method tick,Method reset) {
        static Program load(Path file,boolean live)throws Exception {
            var clazz=new Loader().lift(file,live);
            return new Program(clazz,clazz.getMethod("c",Received.class),clazz.getMethod("aC"),
                    clazz.getMethod("b",Cleared.class));
        }
    }
    private static final class Runner {
        final Formatting formatting;
        final Program controlled,real;
        Runner(Path file)throws Exception {
            formatting=new Formatting(file);
            controlled=Program.load(file,false);
            real=Program.load(file,true);
        }
        Result test(Case scene)throws Exception {
            var program=scene.live?real:controlled;
            run=new Run(scene);
            Formatting.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI=formatting;
            var s=DwarvenDispatchProbe.s=new DwarvenDispatchProbe.Scene(scene.stage);
            DwarvenDispatchProbe.log.clear();
            DwarvenDispatchProbe.fault=null;
            DwarvenDispatchProbe.calls=0;
            s.alt=scene.change==Change.ALTERNATE;
            s.secondGuard=scene.change==Change.GUARD;
            s.shouldTravel=scene.travel;
            s.held=scene.held;
            s.fail=scene.inject;
            s.injectedOther=scene.inject<0;
            s.fail=Math.abs(s.fail);
            var h=(Host)program.type.getConstructor().newInstance();
            h.IllllIlIIllIlIlIlllIlllIIllIIlIllIIlIIIIllIllIIIIllIIlIlIlIIlIllIIIllIlIllIlIlllIlIll=scene.change==Change.OLD_DONE || scene.change==Change.GUARD;
            h.lIlIlIIllIIIllIIlllllIlIIlIllIlIIlIllIIIlIIlllIlIllllllllllIIIIlIIIlIllIIlIlIlIlIlIIl=scene.change==Change.OLD_BUSY;
            var area=h.lIIlIIIIIIIIIIlIlllIlIlIIlllIlIllIIIIIlllIlIlIlllIIIlIlllllllllllllllllllIIIllIIIlIIl=new DwarvenDispatchProbe.Task();
            h.lIIIIlIIIIlIIllIlIlIIlIlIlIIlIIlIllIIllllIlIllIllIIllIIIIllllllIlIlIlIIllIIlIIIlIlllI=new DwarvenDispatchProbe.Route(new DwarvenDispatchProbe.Option(0,0),List.of());
            Packet packet=switch(scene.change){
                case OTHER_PACKET -> new Packet(){};
                case NULL_PACKET -> null;
                default -> new Message(scene.text,scene.change==Change.OVERLAY);
            };
            Received event=scene.change==Change.NULL_EVENT?null:new Received(packet);
            String failure="";
            try {
                program.message.invoke(h,event);
                if (scene.live) {
                    check(run.started.await(5,TimeUnit.SECONDS),"worker did not run");
                    run.thread.join(5000);
                    check(!run.thread.isAlive(),"worker not joined");
                    if (run.thrown!=null) throw run.thrown;
                } else if(run.job!=null) {
                    if(scene.change==Change.AFTER_CAPTURE) s.state=22;
                    run.job.run();
                }
                if(run.later!=null) check(run.later.invoke()==Unit.INSTANCE,"scheduled result");
                if(scene.change==Change.CLEAR_FLAG) program.reset.invoke(h,new Cleared());
                if(h.IllllIlIIllIlIlIlllIlllIIllIIlIllIIlIIIIllIllIIIIllIIlIlIlIIlIllIIIllIlIllIlIlllIlIll && !s.alt && !s.secondGuard && (s.state==6 || s.state==34 || s.state==35)) program.tick.invoke(h);
            } catch(Throwable problem) {
                if (problem instanceof InvocationTargetException) problem=problem.getCause();
                if(problem==TIMER_READ) failure="timer";
                else if(problem==INTERRUPTED || (scene.live && problem instanceof InterruptedException))failure="interrupted";
                else if(problem==DwarvenDispatchProbe.fault) failure="same/"+problem.getClass().getSimpleName();
                else if(problem instanceof NullPointerException &&
                        (scene.change==Change.NULL_EVENT || scene.text==null)) failure="bad-input";
                else throw new AssertionError(scene.toString(),problem);
            }
            return new Result(failure,run.startedCount,run.delayed,run.clock,
                    h.lIlIlIIllIIIllIIlllllIlIIlIllIlIIlIllIIIlIIlllIlIllllllllllIIIIlIIIlIllIIlIlIlIlIlIIl,h.IllllIlIIllIlIlIlllIlllIIllIIlIllIIlIIIIllIllIIIIllIIlIlIlIIlIllIIIllIlIllIlIlllIlIll,h.lIIlIIIIIIIIIIlIlllIlIlIIlllIlIllIIIIIlllIlIlIlllIIIlIlllllllllllllllllllIIIllIIIlIIl==area,h.lIIIIlIIIIlIIllIlIlIIlIlIlIIlIIlIllIIllllIlIllIllIIllIIIIllllllIlIlIlIIllIIlIIIlIlllI!=null,h.IIIlIIllIIlIlIlIlllIIIIlIlIIIIlIllllllIIlllIllIlllIlIllIIllllIIIllllIIlIlIllIIIIllIll==area,h.IlIIlIlIIllIllllllIlIIlIIIIIllIIIIIIlIIIIllIIIIlIIlIIIIIlIlllIlIlIlIllIIIIlIIIllIIIIl!=null,List.copyOf(DwarvenDispatchProbe.log));
        }
    }
    static List<Case> cases() {
        var cases=new ArrayList<Case>();
        for(int state=0;state<49;state++) {
            for(String text:new String[]{FINISH,"§aTitanium§r Commission §bComplete! Visit an emissary.",
                    "[MVP] "+FINISH,"From Alex "+FINISH,"Fromage "+FINISH,
                    "from "+FINISH,"X Commission Complete!","Commission Complete! Next",
                    "x Commission complete! Next","x Commission Complete! ","Oh no! Your tool broke",
                    "Oh no! Your "+FINISH,"Commission",""})
                cases.add(new Case(state,text,Change.NORMAL,true,true,0,false));
            for(Change change:Change.values())
                for(int mode=0;mode<4;mode++)
                    cases.add(new Case(state,FINISH,change,(mode&1)!=0,(mode&2)!=0,0,false));
        }
        for(int state:new int[]{6,34,35}) {
            for(int i=1;i<=35;i++) for(int sign:new int[]{1,-1})
                cases.add(new Case(state,FINISH,Change.NORMAL,true,true,sign*i,false));
            cases.add(new Case(state,null,Change.NORMAL,false,false,0,false));
        }
        return cases;
    }
    static void validate(Case sc,Result out){
        if(sc.inject!=0 || !FINISH.equals(sc.text)) return;
        boolean eligible=sc.stage==6 || sc.stage==34 || sc.stage==35;
        boolean started=eligible && !Set.of(Change.ALTERNATE,Change.OVERLAY,Change.NULL_EVENT,
                Change.OTHER_PACKET,Change.NULL_PACKET).contains(sc.change);
        check(out.jobs==(started?1:0) && out.timer==0,sc);
        if (!started) return;
        if (sc.change==Change.NORMAL || sc.change==Change.CLEAR_FLAG) {
            check(out.error.isEmpty() && out.consumed && !out.busy && !out.done && !out.area && !out.route,out);
            check(out.returned==(sc.stage!=6 && sc.travel),out);
            check(out.log.contains("rearm")==sc.held,out);
            check(out.log.contains(out.returned?"travel=15/2000":"navigate"),out);
            if(!sc.live)check(out.log.indexOf("sleep=203")>=0 && out.log.indexOf("sleep=407")>out.log.indexOf("sleep=203"),out);
        }
        if (sc.change==Change.DISABLE1 || sc.change==Change.DISABLE2) {
            check(!out.done && !out.consumed && out.area && out.route && out.busy==(sc.change==Change.DISABLE2),out);
        }
        if (sc.change==Change.AFTER_CAPTURE || sc.change==Change.STAGE1)
            check(!out.busy && !out.done && !out.area && !out.route && !out.consumed,out);
        if (sc.change==Change.STAGE2) check(out.busy && !out.done && out.area && out.route && !out.consumed,out);
        if (sc.change==Change.INTERRUPT1 || sc.change==Change.INTERRUPT2)
            check(out.error.equals("interrupted") && !out.done && out.busy==(sc.change==Change.INTERRUPT2),out);
    }
    public record Trace(int cases,int queued,int scheduled,int consumed,int returned,int interrupted,
                        int exceptions,int threads,int timerReads,int mismatches,String sha256){}
    public static Trace compare(Path reference,Path rebuilt)throws Exception {
        var left=new Runner(reference);
        var right=rebuilt==null?null:new Runner(rebuilt);
        var digest=MessageDigest.getInstance("SHA-256");
        int count=0,workers=0,later=0,handled=0,travel=0,interrupt=0,exceptions=0,threads=0,timers=0,diff=0;
        var all=cases();
        int regular=all.size();
        for(int state:new int[]{6,34,35})
            for(Change kind:List.of(Change.NORMAL,Change.INTERRUPT1,Change.INTERRUPT2,Change.DISABLE1,Change.DISABLE2))
                all.add(new Case(state,FINISH,kind,true,true,0,true));
        for(Case sc:all) {
            // A misdirected worker is handled by the deterministic comparison.
            // Do not start that worker on another JVM thread after the failure.
            if(count==regular && diff>0) break;
            var expected=left.test(sc);
            validate(sc,expected);
            var actual=right==null?expected:right.test(sc);
            if (!expected.equals(actual)) {
                if(diff<2)System.out.println("different "+sc+" ref="+expected+" test="+actual);
                timers+=actual.timer;
                diff++;
            }
            if (sc.live) threads++;
            workers+=expected.jobs;
            later+=expected.delayed;
            if(expected.consumed) handled++;
            if(expected.returned) travel++;
            if(expected.error.equals("interrupted"))interrupt++;
            if(expected.error.startsWith("same/"))exceptions++;
            if(sc.live && sc.change==Change.NORMAL)System.out.println("thread stage="+sc.stage
                    +" consumed="+actual.consumed+" returned="+actual.returned);
            digest.update((sc+"="+expected+"\n").getBytes(StandardCharsets.UTF_8));
            count++;
        }
        return new Trace(count,workers,later,handled,travel,interrupt,exceptions,threads,timers,diff,
                HexFormat.of().formatHex(digest.digest()));
    }
    public static void main(String[] args)throws Exception {
        var trace=compare(Path.of(args[0]),Path.of(args[1]));
        System.out.println(trace);
        check(trace.mismatches==0 && trace.threads==15 && trace.exceptions>0 && trace.returned>0,trace);
        System.out.println("PASS commission completion message, worker and subsequent tick");
    }
}
