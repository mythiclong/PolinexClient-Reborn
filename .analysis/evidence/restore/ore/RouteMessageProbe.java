import java.lang.reflect.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.Path;
import java.security.MessageDigest;
import java.util.*;
import java.util.concurrent.*;
import com.google.gson.JsonParseException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import org.objectweb.asm.*;
import org.objectweb.asm.commons.ClassRemapper;
import org.objectweb.asm.commons.Remapper;
import org.objectweb.asm.tree.*;

/** Exercise real Kotlin lambda bootstraps, notification filtering, formatting and delivery.
 * Minecraft, the renderer, Adventure-to-game conversion and output use memory recorders.
 * A worker thread submits tasks to a deterministic client-thread queue. */
public final class RouteMessageProbe extends ClassLoader {
    static final String P="me/octo/client/",U=P+"utils/",PL=U+"player/",ROOT=PL+"IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI";
    static final String A="net/kyori/adventure/text/",MC="net/minecraft/",GAME=MC+"network/chat/";
    static final String FN="Lkotlin/jvm/functions/Function0;",S="Ljava/lang/String;",UNIT="Lkotlin/Unit;";
    static final String COMPONENT="L"+A+"Component;",MUTABLE="L"+GAME+"MutableComponent;",ERR="Lcom/google/gson/JsonParseException;";
    static final String INSTANCE="IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI",PARSER="lIIIIIIlllIlllllIlllIllIIIlIlllIllIlIllIIIlllIlIllIlIllllllIIlIIlIlllIIIlIIIlIIlIlIIl";
    static final Map<String,Class<?>> TYPES=Map.ofEntries(
        Map.entry(U+"lllIlIIllIlIIIIIllllIllIlllllIlIIIIIIlIlIllIIlIIlllIllIlllllIIIIIIlIIIIIlIllllIlllIll",Host.class),Map.entry(P+"IIllIIIIIlIIIllIIllIIIlIIIIIllIIIIIIlllllIIllIIIlllIllIIlIIlIIlllIIIllIlIlllllIIIIlII",Preferences.class),Map.entry(PL+"IlIllIIllIIIlllIlIIlIlIIIIIIlIIlIIlllIIIlIllIllllIlIIlIIlllIIIllIllIllIIlIIIlllllIllI$llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll",Guard.class),
        Map.entry(A+"Component",Rich.class),Map.entry(A+"minimessage/MiniMessage",Mini.class),
        Map.entry(MC+"client/Minecraft",Game.class),Map.entry(MC+"client/player/LocalPlayer",Player.class),
        Map.entry(MC+"client/gui/Gui",Gui.class),Map.entry(MC+"client/gui/components/ChatComponent",Chat.class),
        Map.entry(GAME+"Component",Text.class),Map.entry(GAME+"MutableComponent",Mutable.class));
    final Method dispatch,literal,report,append;
    final Object receiver;
    RouteMessageProbe(Path jar)throws Exception{
        super(RouteMessageProbe.class.getClassLoader());
        ClassNode in=new ClassNode();
        new ClassReader(MethodFixture.bytes(jar,ROOT)).accept(in,ClassReader.SKIP_DEBUG);
        String[] bodies={"<init>()V","a("+FN+")V","b("+FN+")V","a("+ERR+")"+ERR,
            "a("+S+")V","q("+S+")"+UNIT,"c("+S+")V","a("+COMPONENT+")V","c("+COMPONENT+")"+UNIT,
            "a("+S+MUTABLE+")V","b("+S+MUTABLE+")"+UNIT};
        var keep=new HashSet<>(List.of(MethodFixture.withClosures(jar,ROOT,bodies)));
        in.methods.removeIf(m->!keep.remove(m.name+m.desc));
        check(keep.isEmpty(),"missing "+keep);
        in.fields.removeIf(f->!f.name.equals(INSTANCE)&&!f.name.equals(PARSER));
        check(in.fields.size()==2,"notification fields");
        ClassWriter writer=new ClassWriter(0);
        var lift=new ClassRemapper(writer,new Remapper(Opcodes.ASM9){
            @Override public String map(String key){
                Class<?> replace=TYPES.get(key);
                return replace==null?key:org.objectweb.asm.Type.getInternalName(replace);
            }
        });
        for(FieldNode field:in.fields)field.access=Opcodes.ACC_PUBLIC|Opcodes.ACC_STATIC;
        in.accept(lift);
        byte[] bytes=writer.toByteArray();
        Class<?> c=defineClass(ROOT.replace('/','.'),bytes,0,bytes.length);
        var ctor=c.getDeclaredConstructor();ctor.setAccessible(true);receiver=ctor.newInstance();
        c.getField(INSTANCE).set(null,receiver);
        c.getField(PARSER).set(null,(Mini)object->{
            hit("parse="+object);
            return input.missing==4?null:new Rich(String.valueOf(object));
        });
        dispatch=method(c,"a",Function0.class);
        literal=method(c,"a",String.class);
        report=method(c,"c",String.class);
        append=method(c,"a",String.class,Mutable.class);
    }
    static Method method(Class<?> c,String name,Class<?>... parameters)throws Exception{
        var m=c.getDeclaredMethod(name,parameters);m.setAccessible(true);return m;
    }
    static void check(boolean valid,String tag){if(!valid)throw new AssertionError(tag);}
    static final class Options {
        final int mode;
        final boolean submitted;
        int missing,fault;
        boolean disabled,absent,alternative,badInput,flip,otherError;
        Options(int mode,boolean submitted){this.mode=mode;this.submitted=submitted;}
    }
    static Thread client;
    static Options input;
    static Game game;
    static List<String> events;
    static RuntimeException marker;
    static boolean wrong;
    static void hit(String event){
        events.add((Thread.currentThread()==client?"client/":"worker/")+event);
        if(input.fault==events.size()){
            marker=input.otherError?new IllegalStateException(event):new JsonParseException(event);
            throw marker;
        }
    }
    public static class Player {}
    public static class Game {
        public final ArrayDeque<Runnable> tasks=new ArrayDeque<>();
        public Player player;
        public Gui gui;
        public boolean isSameThread(){hit("thread");return Thread.currentThread()==client;}
        public void execute(Runnable job){hit("submit");tasks.addLast(Objects.requireNonNull(job));}
    }
    public static class Preferences {
        public static final Preferences lIIlIlIlIllIlIIIlllIllllIllIIlllllIlIlIIlIIlIIlIIlllIlllIIllIIlllIIIIIlIIIIIlIlllllIl=new Preferences();
        public boolean aA(){hit("filter");return input.disabled;}
    }
    public static class Guard {
        public static Host[] h(){hit("player-check");return input.alternative?null:new Host[5];}
    }
    public record Rich(String value) {}
    public interface Mini {Rich deserialize(Object raw);}
    public interface Text {
        String value();
        static Mutable literal(String value){hit("literal="+value);return new Mutable(value);}
        static Mutable empty(){hit("empty");return new Mutable("");}
    }
    public static class Mutable implements Text {
        String text;
        Mutable(String text){this.text=text;}
        public String value(){return text;}
        public Mutable append(Text other){
            hit("append="+other.value());
            text+=other.value();
            return input.missing==5&&other.value().equals("suffix")?null:this;
        }
    }
    public static class Chat {
        public void addClientSystemMessage(Text message){hit("show="+message.value());}
    }
    public static class Gui {
        public Chat getChat(){hit("chat");return input.missing==2?null:new Chat();}
    }
    public static class Host {
        public Game a(){hit("client");return game;}
        public Text b(Rich part){hit("convert="+(part==null?"null":part.value));return new Mutable(part==null?"null":part.value);}
        // Negative control destinations used by the pre-fix build. Never send a message.
        public static void a(Object o){wrong=true;hit("wrong-public-overload");}
        public static java.security.SecureRandom b(){wrong=true;throw new AssertionError("wrong no-argument callback");}
    }
    static final String MESSAGE="RESULT: SUCCESS";
    void issue()throws Throwable{
        try {
            switch(input.mode){
                case 0 -> dispatch.invoke(receiver,input.badInput?null:(Function0<Unit>)()->{hit("callback");return Unit.INSTANCE;});
                case 1 -> literal.invoke(receiver,input.badInput?null:"literal-小路");
                case 2 -> report.invoke(null,input.badInput?null:MESSAGE);
                case 3 -> append.invoke(null,input.badInput?null:"steps",new Mutable("suffix"));
                case 4 -> append.invoke(null,"steps",input.badInput?null:new Mutable("suffix"));
                case 5 -> {
                    for(int i=0;i<5;i++){
                        int n=i;
                        dispatch.invoke(receiver,(Function0<Unit>)()->{hit("callback="+n);return Unit.INSTANCE;});
                    }
                }
                default -> throw new AssertionError(input.mode);
            }
        } catch(InvocationTargetException wrapped){throw wrapped.getCause();}
    }

    record Result(List<String> steps,int pending,String status){}
    Result run(Options cfg,ExecutorService worker)throws Exception{
        input=cfg;game=new Game();events=new ArrayList<>();marker=null;wrong=false;
        game.player=input.absent?null:new Player();game.gui=input.missing==1?null:new Gui();
        int queued=-1;
        String phase="call",status="ok";
        try {
            if(input.submitted){
                Throwable error=worker.submit((Callable<Throwable>)()->{
                    try{issue();return null;}catch(Throwable failure){return failure;}
                }).get();
                if(error!=null)throw error;
            } else issue();
            queued=game.tasks.size();
            if(input.flip)game.player=game.player==null?new Player():null;
            phase="drain";
            while(!game.tasks.isEmpty())game.tasks.removeFirst().run();
            if(marker!=null)throw new AssertionError("lost callback failure");
        } catch(Throwable error){
            if(error==marker)status=phase+"/"+error.getClass().getName();
            else if(wrong && error instanceof AssertionError)status="wrong-callback";
            else if(error instanceof NullPointerException && (input.badInput || input.missing!=0)){
                String msg=String.valueOf(error.getMessage());
                status=phase+"/NPE/"+(msg.contains("deserialize(...)")?"parse":msg.contains("append(...)")?"append":
                        msg.contains("parameter message")?"message":msg.contains("parameter append")?"suffix":"receiver");
            } else throw new AssertionError("unexpected "+input.mode+"/"+input.missing+"/"+phase,error);
        }
        return new Result(List.copyOf(events),queued,status);
    }
    public record Trace(int cases,String sha256,int queued,int deliveries,int exceptions){}
    static final class Matrix {
        final RouteMessageProbe first,other;
        int cases,queued,shown,errors,changes;
        final Map<String,Integer> groups=new TreeMap<>();
        final MessageDigest digest=MessageDigest.getInstance("SHA-256");
        final ExecutorService worker=Executors.newSingleThreadExecutor();
        Matrix(Path ref,Path current)throws Exception{
            first=new RouteMessageProbe(ref);other=current==null?null:new RouteMessageProbe(current);
        }
        Result test(Options cfg)throws Exception{
            Result expected=first.run(cfg,worker);
            if(cfg.fault>0)check(marker!=null && !expected.status.equals("ok"),"fault "+cfg.fault);
            if(expected.pending>0)queued+=expected.pending;
            for(String e:expected.steps)if(e.startsWith("client/show="))shown++;
            if(!expected.status.equals("ok"))errors++;
            String id=cfg.mode+"/"+cfg.submitted;
            digest.update((cases+"/"+id+"/"+expected+"\n").getBytes(StandardCharsets.UTF_8));
            cases++;
            if(other!=null){
                Result actual=other.run(cfg,worker);
                if(!actual.equals(expected)){
                    changes++;
                    if(groups.merge(id,1,Integer::sum)==1)System.out.println("changed "+id+" expected="+expected+" candidate="+actual);
                }
            }
            return expected;
        }
        Trace all()throws Exception{
            client=Thread.currentThread();
            try(worker){
                for(boolean submit:new boolean[]{false,true})for(int mode=0;mode<6;mode++){
                    Options normal=new Options(mode,submit);
                    Result passed=test(normal);
                    check(passed.pending==(submit?(mode==5?5:1):0),"wrong scheduling "+passed);
                    check(passed.status.equals("ok"),"ordinary "+passed);
                    if(mode==5){
                        var delivered=passed.steps.stream().filter(e->e.startsWith("client/callback=")).toList();
                        check(delivered.equals(List.of("client/callback=0","client/callback=1","client/callback=2",
                                "client/callback=3","client/callback=4")),"capture order "+delivered);
                    }
                    if(mode==2)check(passed.steps.stream().anyMatch(x->x.startsWith("client/show=")&&x.endsWith(MESSAGE)),"no output");
                    if(mode==3)check(passed.steps.stream().anyMatch(x->x.startsWith("client/show=")
                        &&x.contains("<dark_gray>» <white>stepssuffix")),"prefix");
                    for(int point=1;point<=passed.steps.size();point++)for(boolean otherError:new boolean[]{false,true}){
                        var cfg=new Options(mode,submit);cfg.fault=point;cfg.otherError=otherError;test(cfg);
                    }
                    for(int flags=0;flags<32;flags++)for(int missing:new int[]{0,1,2,4,5}){
                        Options cfg=new Options(mode,submit);
                        cfg.absent=(flags&1)!=0;cfg.disabled=(flags&2)!=0;cfg.flip=(flags&4)!=0;
                        cfg.alternative=(flags&8)!=0;cfg.badInput=(flags&16)!=0;cfg.missing=missing;
                        test(cfg);
                    }
                }
            }
            Trace t=new Trace(cases,HexFormat.of().formatHex(digest.digest()),queued,shown,errors);
            System.out.println(t+" differences="+changes+" groups="+groups);
            if(changes!=0)throw new AssertionError("Route notification mismatches "+changes);
            return t;
        }
    }
    public static Trace compare(Path first,Path second)throws Exception{return new Matrix(first,second).all();}
    public static void main(String[] args)throws Exception{
        Trace t=compare(Path.of(args[0]),Path.of(args[1]));
        System.out.println("PASS "+t.cases()+" route message comparisons");
    }
}
