import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.charset.StandardCharsets;
import java.nio.file.Path;
import java.security.MessageDigest;
import java.util.*;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.objectweb.asm.*;
import org.objectweb.asm.commons.*;

/** Runs the base macro event subscriber and the entire progress monitor in an isolated JVM fixture. */
public final class MacroStuckProbe implements Opcodes {
    private static final String P = "me/octo/client/";
    private static final String WATCH = P+"IllIIIlIlIIlllllIIllIllIIIIllllIIllIllIIllllIIIllIlllIIIIlllIlIIIIIlIlIIIIIIIlIIlllll", RULE = P+"IllIlIllllIIIIIlllIIllIIIIlllIIllIlIIIlIIIlIIlIllIIIIllIlIlllIIIllIIIllIIIlIIIllllIll", REPORT = P+"IIllIlIIlIIlIllIIlllllllIlllIIlIIllllIlIlIllIlllIIllIIllIlIlllIllIIIlIlIllIlIllllllll", PROGRESS = P+"llIllllIlIllIlIIIlIIIIlIlIIIIlIIIllIIIlIIlIIIllllIIIlIIIIlIlllllIIIlllIIllllIIllIIIlI";
    private static final String BASE = P+"IllllllIllIIIllIllIIlIIIllIllIlIlIlIllllllllIIlllIllllIllIlIIIIlIIlIIIlIIlIlIIlIIIIlI", STAGE = BASE+"$IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll", EVENT = P+"events/impl/llIlIIIIlIlllIIllllIIllIllIIIlIIIIIIIlIIIllIIllIllllllllllIllIIIllIlIlIlIlIIlIIIllIII";
    private static final String SLOT = WATCH+"$IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI";
    private static void require(boolean condition, Object message) {
        if (!condition) throw new AssertionError(message);
    }
    private static Field field(Class<?> type, String name) throws Exception {
        var f = type.getDeclaredField(name);
        f.setAccessible(true);
        return f;
    }
    private static Method method(Class<?> type, String name, Class<?>... args) throws Exception {
        var m = type.getDeclaredMethod(name, args);
        m.setAccessible(true);
        return m;
    }

    private static class Context {
        long time;
        int flags, callbacks, stops, failures, samples;
        final StringBuilder log = new StringBuilder();
        boolean bit(int mask) { return (flags & mask) != 0; }
        void emit(String value) { log.append(value).append(';'); }
    }
    private static Context ctx;
    private static final int GUI=1, PAUSED=2, INVALID=4, BUSY=8, OFF=16, UNREADY=32, ALT=64;
    public static final class Frame {}
    public static final class Clock {
        public static long currentTimeMillis() { ctx.emit("time"); return ctx.time; }
    }
    public static final class Pause {
        public boolean b() { ctx.emit("pause"); return ctx.bit(PAUSED); }
        public boolean f() { ctx.emit("busy"); return ctx.bit(BUSY); }
    }
    public static final class Client {
        public static boolean n() { ctx.emit("gui"); return ctx.bit(GUI); }
        public static boolean m() { ctx.emit("ready"); return !ctx.bit(UNREADY); }
    }
    public static final class Area {
        public static final Area IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI = new Area();
        public boolean g() { ctx.emit("valid"); return !ctx.bit(INVALID); }
    }
    public static final class Chat {
        public static void g(String text) {
            ctx.failures++;
            // A ClassCastException names the isolated loader and its per-instance identity.
            String stable=text.replaceAll("(?<=MacroStuckProbe\\$Archive )@[0-9a-f]+(?=\\))", "@loader");
            ctx.emit("chat="+stable);
        }
    }
    public enum Level { IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII }
    public enum Signal { lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII }
    public static final class Receipt {}
    public static final class Events {
        public static final Events IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl = new Events();
        public Receipt a(Signal signal) {
            require(signal == Signal.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII, signal);
            ctx.emit("notify");
            return new Receipt();
        }
    }
    public static class Inputs {
        public boolean G() { ctx.emit("enabled"); return !ctx.bit(OFF); }
        public void aC() { ctx.emit("work"); }
        public void a(String reason, Level level) {
            require(level == Level.IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII, level);
            ctx.stops++;
            ctx.emit("stop="+reason);
        }
    }

    /** Supply only the environment. Keep the real state enum, switch table, constructors and callbacks. */
    private static final class Archive extends ClassLoader {
        private static final Map<String,Class<?>> EXTERNAL = Map.of(
            "java/lang/System", Clock.class, P+"lllIllIIllIIIIIIIlIIlIIIIIllllIlIIIIIllllIIlIIIIlllIIIIIIlIIIIlIlIIIIllIIllIIlllIIlll", Pause.class,
            P+"utils/player/IllIIlIIIIlIIIlIlIlllllIIIIlllllIlIllIllIIllIIlllIllllIIIlIIIllIIlIIIIllIlIlIIIlllIll", Client.class, P+"utils/player/llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll", Area.class,
            P+"utils/player/IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI", Chat.class, P+"utils/IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll", Level.class,
            P+"IllIIlIIlIlIlIIIlIlIllIlllIIIllIIIIlllIllIlIIIlIllIIIlIlIlIIIIIIIlllIIIIlIIIIIIlIlIlI", Events.class, P+"IllIIlIIlIlIlIIIlIlIllIlllIIIllIIIIlllIllIlIIIlIllIIIlIlIlIIIIIIIlllIIIIlIIIIIIlIlIlI$llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll", Signal.class, P+"IllIllIlIIIlIllIllIllllllIlIllllllllIllIIlllIIIIIIIlllIIIllIlIllIIIlllIIllIIIlIIlIIlI", Receipt.class, EVENT, Frame.class);
        private static final Remapper TYPES = new Remapper(ASM9) {
            @Override public String map(String name) {
                var fixture = EXTERNAL.get(name);
                return fixture == null ? name : Type.getInternalName(fixture);
            }
        };
        Archive(Path source) throws Exception {
            super(MacroStuckProbe.class.getClassLoader());
            for (String entry : List.of(STAGE, WATCH+"$IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll", WATCH+"$llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll", SLOT,
                    PROGRESS+"$llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll", PROGRESS, REPORT, RULE, WATCH, BASE)) {
                var input = new ClassReader(MethodFixture.bytes(source, entry));
                require(input.getClassName().equals(entry), entry);
                var output = new ClassWriter(0);
                if (entry.equals(BASE)) subscriber(input, output);
                else input.accept(new ClassRemapper(output, TYPES), ClassReader.SKIP_DEBUG);
                byte[] value = output.toByteArray();
                defineClass(entry.replace('/', '.'), value, 0, value.length);
            }
        }
        Class<?> type(String internal) throws Exception { return loadClass(internal.replace('/', '.')); }

        // Test-only macro with the archived tick subscriber, two accessors and the rethrow helper.
        private static void subscriber(ClassReader source, ClassWriter out) {
            String parent = Type.getInternalName(Inputs.class);
            out.visit(V25, ACC_PUBLIC|ACC_SUPER, BASE, null, parent, null);
            var ctor = out.visitMethod(ACC_PUBLIC, "<init>", "()V", null, null);
            ctor.visitCode();
            ctor.visitVarInsn(ALOAD, 0);
            ctor.visitMethodInsn(INVOKESPECIAL, parent, "<init>", "()V", false);
            ctor.visitInsn(RETURN);
            ctor.visitMaxs(1, 1);
            ctor.visitEnd();
            var signatures = new HashSet<>(List.of("c(L"+EVENT+";)V", "W()L"+STAGE+";", "ae()L"+P+"lllIllIIllIIIIIIIlIIlIIIIIllllIlIIIIIllllIIlIIIIlllIIIIIIlIIIIlIlIIIIllIIllIIlllIIlll;",
                "b(Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;"));
            var fields = new HashSet<>(List.of("IlIlIlIIIIIlIllllllIllIIIIllIlIIlIIIlllllIllIIlIIlIIIllIlIlIIllIlIIllIIllllIlIIllIlIl", "llllllIIIlIlIIIllllIIIIllIIlIlIlIIIlIIlIlIIIlllIlIllIlllIIllIlIIIIIllIlIlIlIlllllllIl", "lIIIIIllIllIllIllllIIlllIlIlllIIIlIllIlIlIIIIIIIIlIIllllIIIIIIIllIlIlIIIlIlIllIllIlll"));
            source.accept(new ClassVisitor(ASM9) {
                @Override public FieldVisitor visitField(int flags, String name, String desc, String sig, Object value) {
                    if (!fields.remove(name)) return null;
                    return out.visitField(ACC_PUBLIC, name, TYPES.mapDesc(desc), null, null);
                }
                @Override public MethodVisitor visitMethod(int flags, String name, String desc, String sig, String[] exceptions) {
                    if (!signatures.remove(name+desc)) return null;
                    return new MethodRemapper(out.visitMethod(flags, name, TYPES.mapMethodDesc(desc), null, null), TYPES);
                }
            }, ClassReader.SKIP_DEBUG);
            require(signatures.isEmpty() && fields.isEmpty(), signatures+" "+fields);
            out.visitEnd();
        }
    }

    private record Tick(long time, int stage, int flags, String value, String action) {}
    private record Plan(String id, long grace, long timeout, boolean inGui, boolean resetOnStage,
                        int mask, boolean second, List<Tick> ticks) {}
    private record Observed(String events, int samples, int callbacks, int stops, int failures, int thrown) {}

    private static final class Runner {
        final Constructor<?> macroCtor, watcherCtor, ruleCtor, sampleCtor;
        final Method tick, register, clear, reset, clearBudget, mode, previous, since, live, getRule, getStage, age, reason;
        final Field stage, pause, monitor, rules, byRule, budget, lastStage, entered;
        final Object[] states;
        final List<Object> checks = new ArrayList<>();
        Object macro, watch;
        Plan plan;
        Tick current;

        Runner(Path source) throws Exception {
            var loader = new Archive(source);
            var base=loader.type(BASE);
            var phase=loader.type(STAGE);
            var timer=loader.type(WATCH);
            var check=loader.type(RULE);
            var report=loader.type(REPORT);
            var sample=loader.type(PROGRESS);
            var slot=loader.type(SLOT);
            states=(Object[])method(phase,"a").invoke(null);
            require(states.length==49 && (boolean)method(phase,"e").invoke(null), states.length);
            require(method(report,"h").invoke(null)==null, "initial mode");
            macroCtor=base.getConstructor();
            watcherCtor=timer.getConstructor(base);
            ruleCtor=check.getConstructor(String.class, Set.class, Function0.class, Function0.class,
                    long.class, boolean.class, boolean.class, Function1.class, int.class, DefaultConstructorMarker.class);
            sampleCtor=sample.getConstructor(Object.class, boolean.class, int.class, DefaultConstructorMarker.class);
            tick=method(base,"c",Frame.class);
            register=method(timer,"a",check);
            clear=method(timer,"a");
            reset=method(timer,"b");
            clearBudget=method(timer,"c");
            mode=method(report,"b",int[].class);
            previous=method(slot,"a");
            since=method(slot,"b");
            live=method(slot,"c");
            getRule=method(report,"a");
            getStage=method(report,"b");
            age=method(report,"c");
            reason=method(report,"d");
            stage=field(base,"IlIlIlIIIIIlIllllllIllIIIIllIlIIlIIIlllllIllIIlIIlIIIllIlIlIIllIlIIllIIllllIlIIllIlIl");
            pause=field(base,"llllllIIIlIlIIIllllIIIIllIIlIlIlIIIlIIlIlIIIlllIlIllIlllIIllIlIIIIIllIlIlIlIlllllllIl");
            monitor=field(base,"lIIIIIllIllIllIllllIIlllIlIlllIIIlIllIlIlIIIIIIIIlIIllllIIIIIIIllIlIlIIIlIlIllIllIlll");
            rules=field(timer,"IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl");
            byRule=field(timer,"lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI");
            budget=field(timer,"IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII");
            lastStage=field(timer,"IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI");
            entered=field(timer,"IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll");
        }

        private Object progress(int index) {
            ctx.samples++;
            ctx.emit("sample"+index);
            if (index==0) {
                switch(current.action) {
                    case "fail" -> throw new IllegalArgumentException("read");
                    case "error" -> throw new AssertionError("timer");
                    case "badType" -> { return 41; }
                    case "null" -> { return null; }
                }
            }
            try {
                if (index==0 && current.action.equals("register")) register.invoke(watch, checks.get(0));
                if (index==0 && current.action.equals("transition")) stage.set(macro, states[7]);
                String value=current.value==null ? null : new String(current.value);
                return sampleCtor.newInstance(value, false, current.action.equals("idle") && index==0 ? 0 : 2, null);
            } catch (ReflectiveOperationException e) {
                throw new AssertionError("fixture", e);
            }
        }

        private Object timeout(int index) {
            ctx.emit("timeout"+index);
            if (index==0) {
                switch(current.action) {
                    case "timeoutError" -> throw new IllegalStateException("timeout");
                    case "timeoutNull" -> { return null; }
                    case "timeoutInt" -> { return Integer.valueOf(1); }
                }
            }
            return plan.timeout;
        }
        private Unit callback(int index, Object report) {
            try {
                require(getRule.invoke(report)==checks.get(index), index);
                ctx.callbacks++;
                ctx.emit("callback"+index+"@"+ordinal(getStage.invoke(report))+"/"+age.invoke(report)+"/"+reason.invoke(report));
                snapshot();
                if (current.action.equals("callbackError")) throw new IllegalStateException("callback");
                if (current.action.equals("callbackClear")) clear.invoke(watch);
                return Unit.INSTANCE;
            } catch (ReflectiveOperationException e) {
                throw new AssertionError(e);
            }
        }
        private static int ordinal(Object item) { return ((Enum<?>)item).ordinal(); }

        private void attach(int index) throws Exception {
            var active = new LinkedHashSet<>();
            if (plan.id.startsWith("all-")) active.addAll(Arrays.asList(states));
            else active.addAll(List.of(states[6], states[7]));
            Function0<Object> limit=()->timeout(index);
            Function0<Object> getter=()->progress(index);
            Function1<Object, Unit> callback=report->callback(index,report);
            var check=ruleCtor.newInstance("route"+index,active,limit,getter,plan.grace,
                    plan.inGui, plan.resetOnStage, callback, plan.mask, null);
            checks.add(check);
            register.invoke(watch,check);
        }

        private void snapshot() throws ReflectiveOperationException {
            var map=(Map<?,?>)byRule.get(watch);
            ctx.emit("state="+ordinal(lastStage.get(watch))+"/"+entered.get(watch)
                    +"/"+((List<?>)rules.get(watch)).size()+"/"+map.size()+"/"+budget.get(watch));
            for (Object check:checks) {
                var sample=map.get(check);
                if (sample==null) ctx.emit("-");
                else ctx.emit(live.invoke(sample)+"/"+since.invoke(sample)+"/"+previous.invoke(sample));
            }
        }

        Observed run(Plan input) throws Exception {
            ctx=new Context();
            plan=input;
            checks.clear();
            macro=macroCtor.newInstance();
            pause.set(macro,new Pause());
            stage.set(macro,states[0]);
            watch=watcherCtor.newInstance(macro);
            monitor.set(macro,watch);
            attach(0);
            if (plan.second) attach(1);
            int thrown=0;
            for (Tick t:plan.ticks) {
                current=t;
                ctx.time=t.time;
                ctx.flags=t.flags;
                stage.set(macro,states[t.stage]);
                ctx.emit("t="+t.time);
                if (ctx.bit(ALT)) mode.invoke(null,(Object)new int[0]);
                try {
                    switch (t.action) {
                        case "clear" -> clear.invoke(watch);
                        case "reset" -> reset.invoke(watch);
                        case "budget" -> clearBudget.invoke(watch);
                        default -> tick.invoke(macro,new Frame());
                    }
                } catch (InvocationTargetException ex) {
                    Throwable cause=ex.getCause();
                    if (!(cause instanceof NullPointerException || cause instanceof IllegalStateException ||
                            cause instanceof ConcurrentModificationException || cause instanceof NoSuchElementException))
                        throw ex;
                    ctx.emit("throws="+cause.getClass().getSimpleName());
                    thrown++;
                } finally {
                    if (ctx.bit(ALT)) mode.invoke(null,(Object)null);
                }
                snapshot();
            }
            return new Observed(ctx.log.toString(),ctx.samples,ctx.callbacks,ctx.stops,ctx.failures,thrown);
        }
    }

    private static Tick tick(long time) { return new Tick(time,6,0,"ore",""); }
    private static Tick action(long time,String op) { return new Tick(time,6,0,"ore",op); }
    private static Tick flag(long time,int flags) { return new Tick(time,6,flags,"ore",""); }
    private static Tick at(long time,int state) { return new Tick(time,state,0,"ore",""); }
    private static Plan basic(String id, Tick... ticks) {
        return new Plan(id,0,1000,false,true,0,false,List.of(ticks));
    }
    private static List<Plan> cases() {
        var rows=new ArrayList<Plan>();
        rows.add(new Plan("grace",-1,15000,true,false,112,false,
                List.of(tick(0),tick(2999),tick(3000),tick(17999),tick(18000))));
        rows.add(basic("two-then-stop",tick(0),tick(1000),tick(1100),tick(2100),tick(2200),tick(601000)));
        rows.add(basic("expire-one",tick(0),tick(1000),tick(1100),tick(2100),tick(2200),tick(601001)));
        rows.add(basic("expire-both",tick(0),tick(1000),tick(1100),tick(2100),tick(2200),tick(602101)));
        rows.add(basic("backward-clock",tick(0),tick(1000),tick(1100),tick(2100),tick(2200),tick(2199),tick(3200)));
        long low=Long.MIN_VALUE+1500;
        rows.add(basic("clock-wrap",tick(0),tick(1000),action(low,"reset"),tick(low+10),tick(low+1010),
                tick(low+1011),tick(low+2011)));
        rows.add(basic("disabled",flag(1,OFF),flag(2,UNREADY),flag(3,BUSY),flag(4,PAUSED),flag(5,INVALID)));
        rows.add(basic("suspended",tick(0),flag(500,GUI),tick(1000),tick(1999),tick(2000)));
        rows.add(basic("failure",tick(0),action(1000,"fail"),tick(1200),tick(2200)));
        rows.add(basic("no-value",tick(0),new Tick(999,6,0,null,""),new Tick(1999,6,0,null,"")));
        rows.add(basic("alternate",flag(0,ALT),new Tick(1,5,ALT,"",""),tick(2)));
        rows.add(basic("reset-history",tick(0),tick(1000),tick(1100),tick(2100),action(2150,"budget"),tick(2200),tick(3200)));
        for(int state=0;state<49;state++) rows.add(new Plan("all-"+state,0,1000,false,true,0,false,
                List.of(at(0,state),at(1000,state))));
        for(String op:List.of("fail","error","badType","null","timeoutError","timeoutNull","timeoutInt",
                "idle","register","callbackError","callbackClear","transition","clear","reset","budget")) {
            for(boolean two:List.of(false,true)) rows.add(new Plan("action-"+op+"-"+two,0,1000,false,true,0,two,
                    List.of(tick(0),action(1000,op),tick(1001),tick(2001))));
        }
        for(int mask=0;mask<128;mask+=16)
            for(int bits=0;bits<8;bits++)
                for(int f:new int[]{0,GUI,PAUSED,INVALID,BUSY,OFF,UNREADY,ALT,GUI|PAUSED,OFF|INVALID})
                    rows.add(new Plan("state-change",73,1000,(bits&1)!=0,(bits&2)!=0,mask,(bits&4)!=0,
                            List.of(tick(0),tick(72),tick(73),tick(3000),flag(4120,f),at(4210,7),at(4283,7),
                                    at(7210,7),at(8210,7),at(8300,8),tick(10000),tick(13000),tick(14000))));
        for(long timeout:new long[]{-1,0,1,1000,15000,600000,Long.MAX_VALUE})
            for(int wait:new int[]{-1,0,1,3000})
                for(int delta:new int[]{-1,0,1})
                    for(int phase:new int[]{0,1,2}) {
                        long t=Math.max(0,wait);
                        long end=t+timeout+delta;
                        rows.add(new Plan("limit",wait,timeout,false,true,0,false,List.of(
                                tick(0),tick(t),new Tick(end,6,0,phase==0?"ore":phase==1?"new":null,""),tick(end+1))));
                    }
        return rows;
    }
    private static void anchors(Plan plan, Observed result) {
        String s=result.events;
        switch(plan.id) {
            case "grace" -> require(result.samples==3 && result.callbacks==1 && s.contains("callback0@6/15000/route0 stale for 15s;"),result);
            case "two-then-stop" -> require(result.callbacks==2 && result.stops==1 &&
                    s.contains("stop=Stopping: repeated stuck resets (route0);notify;"),result);
            case "expire-one" -> require(result.callbacks==3 && result.stops==0 && s.contains("[2100, 601001]"),result);
            case "expire-both" -> require(result.callbacks==3 && result.stops==0 && s.contains("[602101]"),result);
            case "clock-wrap" -> require(result.callbacks==2 && result.stops==1,result);
            case "disabled" -> require(result.samples==0 && result.callbacks==0,result);
            case "suspended","no-value" -> require(result.callbacks==1,result);
            case "failure" -> require(result.failures==1 && result.callbacks==1 &&
                    s.contains("chat=[MacroStuck] route0 progress failed: read;") && s.contains("false/1000/ore;"),result);
            case "alternate" -> require(result.thrown==1 && s.contains("NoSuchElementException"),result);
            case "reset-history" -> require(result.callbacks==3 && result.stops==0,result);
        }
        if (plan.id.startsWith("all-")) {
            int state=plan.ticks.get(0).stage;
            require(result.callbacks==(state>=2 && state<=4 ? 0 : 1), plan.id+" "+result);
        }
    }
    public record Trace(int cases,int ticks,int samples,int callbacks,int stops,int failures,int thrown,
                        int differences,String sha256) {}
    public static Trace compare(Path reference,Path candidate) throws Exception {
        var original=new Runner(reference);
        var subject=candidate==null ? null : new Runner(candidate);
        var digest=MessageDigest.getInstance("SHA-256");
        int ticks=0,samples=0,callbacks=0,stops=0,failures=0,thrown=0,differences=0;
        var plans=cases();
        for(var plan:plans) {
            var expected=original.run(plan);
            anchors(plan,expected);
            ticks+=plan.ticks.size();
            samples+=expected.samples;
            callbacks+=expected.callbacks;
            stops+=expected.stops;
            failures+=expected.failures;
            thrown+=expected.thrown;
            digest.update((plan+"="+expected+"\n").getBytes(StandardCharsets.UTF_8));
            if(subject==null) continue;
            var actual=subject.run(plan);
            if(Set.of("grace","two-then-stop","expire-one","failure","alternate").contains(plan.id))
                System.out.println("control "+plan.id+" callbacks="+expected.callbacks+"/"+actual.callbacks+
                        " stops="+expected.stops+"/"+actual.stops+" failures="+expected.failures+"/"+actual.failures);
            if(!actual.equals(expected) && ++differences<=2)
                System.out.println("diverged "+plan+"\nexpected "+expected+"\nactual "+actual);
        }
        return new Trace(plans.size(),ticks,samples,callbacks,stops,failures,thrown,differences,
                HexFormat.of().formatHex(digest.digest()));
    }
    public static void main(String[] args) throws Exception {
        Trace result=compare(Path.of(args[0]),Path.of(args[1]));
        System.out.println(result);
        require(result.differences==0 && result.callbacks>0 && result.stops>0 && result.failures>0 && result.thrown>0,result);
        System.out.println("PASS macro progress checks and repeated reset thresholds");
    }
}
