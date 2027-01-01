import java.lang.reflect.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.Path;
import java.security.MessageDigest;
import java.util.*;
import java.util.jar.JarFile;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import org.objectweb.asm.Type;

/**
 * Keep one controller across samples. Execute the archive's clock comparison,
 * reset, distance, direct simulation and shortcut selection. Only the current
 * clock value, external mode, player, collision geometry and chat are scripted.
 */
public final class WalkProgressProbe extends WalkDispatchProbe {
    static final String TIMER="me/octo/client/utils/lIIllIIIlllIIIlIIIIllllllIIlllIIllllIIIllllllllIIlIIIlllIllllIlllIllIIIIIIllIIIlllIlI";
    static final Map<String,String> CLOCKS=Map.of("lIllllIlllIIllIllllllIIIIIIIIIIllIIlllIIIlllIIlIIIIllIIllIIllIIllIIIIlllIIIlIlllIlIlI","directClock","IIllllIllIlIIIIIllIIllIlllIIlIIIIlIllIIlllllIIlllIIIllIlllIIlIlIIlIIlIIIlIIlllIlIIIII","shortcutClock","IIIlllIIIIlIIllIlIIIllIIIllllllIIIIIIlIIIlllllIIIlllllIIIIIlIIlIIlIIIIIIIIlIlllIIlIlI","stallClock");
    static final Map<String,String> MEMORY=Map.ofEntries(
        Map.entry("llllllIIIlIlIIIllllIIIIllIIlIlIlIIIlIIlIlIIIlllIlIllIlllIIllIlIIIIIllIlIlIlIlllllllIl","target"),Map.entry("lIIIIIllIllIllIllllIIlllIlIlllIIIlIllIlIlIIIIIIIIlIIllllIIIIIIIllIlIlIIIlIlIllIllIlll","origin"),Map.entry("IIllIllIlllIlllIIllIlIIlllIlIIlIIIIIIIlIllIlIlIlIIIlIIIlllIIIIlIllIlIlIlllIIIllIllIll","canMove"),
        Map.entry("IIlllllIlIIlIllIllllIlIIlIIIlllllIIllIlIlIlIIIIlllIIlllIllIllIIIIIllllIIIIllllIIlIlII","ahead"),Map.entry("IIlllllIlIlIIIIIlIIlllllIIIIllIlIIIIllIIllIIIIllIIIIIIIIlllIllIllIlIllIIlllIlllIlIlll","sampleAt"),Map.entry("lIllIIllIlllIlIlllIllIlIlIIIllllllllllIlllIllIlIIlIIlllIlIIlllIlIIIlllIIllIIllIllIlII","aim"),
        Map.entry("IlllIIllIlIllIIllIIIIlIlIllIlIIlllIIIIlIIIIIIIIIIlIlIIlllIllIlIlIlIllIIllIIlIIlIllllI","history"),Map.entry("lllIlIIIIIllIIIIlllIlllIIIlllIllllIIIlIIlIlIIlllIIIIIlIllIlIlIlllIlIIlllIIlIlIIlllIlI","debug"),Map.entry("IIIlllIIlIIIIlIIIIIllIIIIlllIllIlIIIlllIlIlllllllllIlIIIllIIlIIlllIlIlllIllIllIIIIIII","interval"));
    public static class Chat {public static void g(String value){event("chat:"+value);}}
    public static class RecordList extends ArrayList<Integer> {
        @Override public void clear(){event("trim");super.clear();}
    }
    public static class Walker extends Host {
        public Vec3 target,origin,aim;
        public boolean canMove,debug;
        public int ahead,sampleAt;
        public long interval=100;
        public ArrayList<Integer> history=new RecordList();
    }
    @Override Join bindings(boolean walk){
        return new Join(walk){
            @Override public String map(String name){
                if(name.equals(TIMER))return name;
                if(name.equals("me/octo/client/utils/player/IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI"))return Type.getInternalName(Chat.class);
                return super.map(name);
            }
            @Override public String mapFieldName(String owner,String name,String desc){
                if(owner.equals(W)){
                    if(CLOCKS.containsKey(name))return CLOCKS.get(name);
                    if(MEMORY.containsKey(name))return MEMORY.get(name);
                }
                return super.mapFieldName(owner,name,desc);
            }
        };
    }
    Class<?> clock;
    @Override Class<?> joined(JarFile jar,String name,Set<String> fields,Class<?> parent,String... specs)throws Exception{
        if(!name.equals(W))return super.joined(jar,name,fields,parent,specs);
        clock=super.joined(jar,TIMER,Set.of("lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII","IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl","lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI","IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII",
            "IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI","IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll","a"),Object.class,"a(Ljava/lang/Number;)Z","f()V","i()[Ljava/lang/String;");
        var methods=new ArrayList<>(Arrays.asList(specs));
        methods.addAll(List.of("c(Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;)Z","d(Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;)Z","c(Ljava/util/List;Lnet/minecraft/world/phys/Vec3;)Z","a(I)V","a(Lnet/minecraft/world/phys/Vec3;)Z"));
        return super.joined(jar,W,CLOCKS.keySet(),Walker.class,methods.toArray(String[]::new));
    }
    final Field now,anchor,pausedAt,paused,delay;
    final Method direct,shortcut;
    final Field[] clockFields;
    WalkProgressProbe(Path path)throws Exception{
        super(path);
        direct=walker.getDeclaredMethod("c",Vec3.class,Vec3.class,Vec3.class);
        shortcut=walker.getDeclaredMethod("c",List.class,Vec3.class);
        direct.setAccessible(true);shortcut.setAccessible(true);
        now=clock.getField("IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI");anchor=clock.getField("lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII");
        pausedAt=clock.getField("IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl");paused=clock.getField("lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI");delay=clock.getField("IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII");
        clockFields=new Field[]{walker.getField("directClock"),walker.getField("shortcutClock"),walker.getField("stallClock")};
    }
    static class Input extends Setup {
        boolean skip,debug=true,seed,prior;
        List<Node> path=List.of();
        Vec3 lastTarget,lastPosition;
        int ahead=2;
        long time=251,interval=100,epoch;
        Input(){end=new Vec3(0,64,2.5);}
    }
    record Time(long base,long secondary,boolean stopped,long expiry){}
    record Observation(Boolean answer,boolean cached,Vec3 target,Vec3 origin,boolean newTarget,boolean newOrigin,
                       Time direct,Time shortcut,Time stall,int cursor,int ahead,int sampleAt,Vec3 aim,
                       List<Integer> history,int steps,int contacts,boolean blocked,double rise,String fault,List<Object> events){
        String brief(){return answer+"@"+direct.base+" cursor="+cursor+" steps="+steps+" "+fault;}
    }
    Time time(Object h,int n)throws Exception{
        var t=clockFields[n].get(h);
        return new Time(anchor.getLong(t),pausedAt.getLong(t),paused.getBoolean(t),delay.getLong(t));
    }
    Walker start(Input x)throws Exception{
        Walker h=(Walker)walker.getConstructor().newInstance();
        h.history.addAll(List.of(1,2,3));
        h.canMove=x.prior;h.target=x.lastTarget;h.origin=x.lastPosition;
        h.cursor=x.cursor;h.ahead=x.ahead;h.sampleAt=x.cursor;h.aim=new Vec3(2,66,4);
        for(var slot:clockFields){
            Object t=clock.getConstructor().newInstance();
            slot.set(h,t);anchor.setLong(t,x.epoch);
            pausedAt.setLong(t,x.epoch);delay.setLong(t,-1L);
            if(x.seed){pausedAt.setLong(t,-20);paused.setBoolean(t,true);delay.setLong(t,37L);}
        }
        return h;
    }
    Observation read(Walker h,Input x)throws Exception{
        test=x;WalkSegmentProbe.plan=x;reset(x);terrain(x);
        WalkSegmentProbe.guards=WalkSegmentProbe.calls=0;
        rise.setDouble(null,0);set.invoke(simulator,x.blocked);
        h.world=new World();h.world.level=client.level;
        if(!x.noPlayer)h.world.player=new Body();
        client.player=h.world.player;
        h.ice=x.ice;h.margin=x.margin;h.tickLimit=x.observedTicks;
        h.route=x.noRoute?null:x.path;h.debug=x.debug;h.interval=x.interval;
        now.setLong(null,x.time);
        Boolean result=null;String fault="ok";
        try{
            result=(Boolean)(x.skip?shortcut.invoke(h,x.path,x.position):direct.invoke(h,x.position,x.end,x.velocity));
        }catch(InvocationTargetException e){
            Throwable cause=e.getCause();
            if(cause==FAILURE)fault="injected";
            else if(cause instanceof IndexOutOfBoundsException && x.cursor<0)fault="negative-cursor";
            else if(cause instanceof NullPointerException && Collections.frequency(x.path,null)>0)fault="null-node";
            else throw e;
        }
        return new Observation(result,h.canMove,h.target,h.origin,h.target==x.end,h.origin==x.position,
            time(h,0),time(h,1),time(h,2),h.cursor,h.ahead,h.sampleAt,h.aim,List.copyOf(h.history),
            WalkSegmentProbe.calls,contacts,(boolean)get.invoke(simulator),rise.getDouble(null),fault,log);
    }
    public record Trace(int sequences,int cases,int direct,int shortcuts,int reused,int advanced,int simulated,
                        int failures,int invalid,int differences,int answers,int clocks,String sha256){}
    static class Check {
        final WalkProgressProbe ref,other;
        final MessageDigest hash;
        int sequences,cases,direct,shortcuts,reused,advanced,simulated,failures,invalid,differences,answers,clocks;
        final Map<String,Integer> changed=new TreeMap<>(),results=new TreeMap<>();
        Check(Path a,Path b)throws Exception{
            ref=new WalkProgressProbe(a);other=b==null?null:new WalkProgressProbe(b);
            hash=MessageDigest.getInstance("SHA-256");
        }
        void add(String s){hash.update(s.getBytes(StandardCharsets.UTF_8));}
        void number(double v){add(Math.round(v*1e8)+";");}
        List<Observation> sequence(String name,Input... frames)throws Exception{
            ++sequences;
            Walker p=ref.start(frames[0]),q=other==null?null:other.start(frames[0]);
            var list=new ArrayList<Observation>();
            for(var x:frames){
                long base=ref.time(p,0).base;
                Observation a=ref.read(p,x),b=other==null?a:other.read(q,x);
                list.add(a);
                if(!a.equals(b)){
                    ++differences;
                    if(!Objects.equals(a.answer,b.answer)){
                        ++answers;
                        if(results.merge(name,1,Integer::sum)==1)
                            System.out.println("answer "+name+" t="+x.time+" ref="+a.brief()+" rebuilt="+b.brief());
                    }
                    if(!a.direct.equals(b.direct)||!a.shortcut.equals(b.shortcut)||!a.stall.equals(b.stall))++clocks;
                    if(changed.merge(name,1,Integer::sum)==1)
                        System.out.println("first "+name+" t="+x.time+" ref="+a.brief()+" rebuilt="+b.brief());
                }
                ++cases;simulated+=a.steps;
                if(x.skip){++shortcuts;if(a.cursor>x.cursor)++advanced;}
                else{
                    ++direct;
                    if(x.guard==0 && x.end!=null && a.fault.equals("ok") && base!=x.time && a.direct.base==base)++reused;
                }
                if(a.fault.equals("injected"))++failures;
                else if(!a.fault.equals("ok"))++invalid;
                add(name+"|"+x.time+"|"+a.answer+"|"+a.cached+"|"+a.target+"|"+a.origin+"|"+a.newTarget+"|"+a.newOrigin+
                    "|"+a.direct+"|"+a.shortcut+"|"+a.stall+"|"+a.cursor+"|"+a.ahead+"|"+a.sampleAt+"|"+a.aim+
                    "|"+a.history+"|"+a.steps+"|"+a.contacts+"|"+a.blocked+"|"+a.fault+"|");
                number(a.rise);
                for(Object event:a.events){
                    if(event instanceof AABB box){
                        add("B");number(box.minX);number(box.minY);number(box.minZ);
                        number(box.maxX);number(box.maxY);number(box.maxZ);
                    }else add(event+"|");
                }
                add("\n");
            }
            return list;
        }
        Observation once(String name,Input x)throws Exception{return sequence(name,x).getFirst();}
        static Input sample(long time,boolean wall){
            Input x=new Input();x.time=time;
            if(wall)x.zone=Zone.CROSS;
            return x;
        }
        static Input hit(long age){
            Input x=sample(age,false);
            x.lastTarget=new Vec3(0,64,2.5);x.lastPosition=new Vec3(0,64,0);
            x.seed=true;
            return x;
        }
        static Input path(int count,double step,int warp){
            var x=new Input();x.skip=true;x.path=new ArrayList<>();
            for(int i=0;i<count;i++){
                x.path.add(new Node(i,new Vec3(0,64,step*(i+1)),i==warp?Kind.SECOND:Kind.WALK));
            }
            return x;
        }
        void timing()throws Exception{
            var wall=sequence("blocked",sample(250,false),sample(300,true),sample(350,true),
                sample(351,true),sample(399,false),sample(451,false),sample(452,false));
            System.out.println("timeline "+wall.stream().map(Observation::brief).toList());
            check(wall.stream().map(Observation::answer).toList().equals(List.of(true,true,true,false,false,false,true)),"barrier");
            check(wall.stream().map(x->x.direct.base).toList().equals(List.of(250L,250L,250L,351L,351L,351L,452L)),"anchors");
            for(int i:new int[]{1,2,4,5})check(wall.get(i).steps==0 && !wall.get(i).newTarget,i);
            Input lost=sample(281,false);lost.end=null;
            var reset=sequence("missing",sample(263,false),lost,sample(282,true));
            check(reset.get(1).target==null && reset.get(1).origin==null && !reset.get(1).cached
                && reset.get(1).direct.base==263 && reset.get(2).direct.base==282,"lost");
            long[] ages={-100,0,1,49,50,99,100,101,149,199,200,201,Long.MAX_VALUE};
            for(long age:ages){
                Input t=hit(age);
                var a=once("age",t);
                check(a.direct.equals(age>100?new Time(age,age,false,-1):new Time(0,-20,true,37)),a.brief());
                check(a.answer==(age>100),a.brief());
                t.guard=1;
                a=once("alternate",t);
                check(!a.answer && a.direct.equals(new Time(age,age,false,-1)) && !a.newTarget,a.brief());
                t.end=null;t.prior=true;
                a=once("alternate-lost",t);
                check(a.answer && a.target!=null && a.direct.base==age,a.brief());
            }
            for(boolean player:new boolean[]{false,true})for(boolean vertical:new boolean[]{false,true}){
                double limit=vertical?.6:.4;
                for(double value:new double[]{-Math.nextUp(limit),-limit,-Math.nextDown(limit),0,Math.nextDown(limit),
                        limit,Math.nextUp(limit),Double.NaN,Double.POSITIVE_INFINITY}){
                    var x=hit(39);
                    Vec3 last=Vec3.ZERO,v=vertical?new Vec3(0,value,0):new Vec3(0,0,value);
                    if(player){x.position=v;x.lastPosition=last;x.end=x.lastTarget=new Vec3(0,0,.1);}
                    else{x.end=v;x.lastTarget=last;x.position=x.lastPosition=Vec3.ZERO;}
                    x.observedTicks=0;
                    var a=once("delta",x);
                    check((player?a.newOrigin:a.newTarget)==(Math.abs(value)>limit),a.brief()+" "+value);
                }
            }
        }
        void skips()throws Exception{
            Input run=path(12,.22,-1);run.seed=true;
            var far=once("eight",run);
            check(far.answer && far.cursor==8 && far.ahead==8 && far.sampleAt==-1 && far.aim==null
                && far.history.isEmpty() && far.shortcut.base==251 && far.stall.base==251
                && far.events.contains("chat:§7[GhostPath] Shortcut to node 8/11"),far.brief());
            run=path(10,.22,4);run.ahead=6;
            run.path.set(2,new Node(2,new Vec3(0,81,0),Kind.WALK));
            run.path.set(5,null);
            var barrier=once("warp",run);
            check(barrier.answer && barrier.cursor==3 && barrier.ahead==6 && !barrier.events.contains("point:4"),barrier.brief());
            for(int n=0;n<15;n++)for(int warp=-1;warp<=n;warp++)for(int c=0;c<=Math.min(3,n);c++){
                Input x=path(n,.22,warp);x.cursor=c;x.ahead=c+3;x.noRoute=true;
                int best=Math.min(Math.min(c+8,n-1),warp<c?n-1:warp-1);
                boolean jump=best>c+1;
                var a=once("prefix",x);
                check(a.answer==jump && a.cursor==(jump?best:c) && a.shortcut.base==251
                    && a.stall.base==(jump?251:0) && a.history.isEmpty()==jump,a.brief()+" "+n+" "+warp+" "+c);
            }
            for(long t:new long[]{-1,1,49,99,100,101,201}){
                Input x=path(5,.22,-1);x.time=t;x.debug=false;
                var a=once("cooldown",x);
                check(a.answer==(t>100) && a.shortcut.base==(t>100?t:0),a.brief());
                x.guard=1;
                once("alternate-shortcut",x);
            }
            Input invalid=path(4,.1,-1);invalid.cursor=-1;
            check(once("negative",invalid).fault.equals("negative-cursor"),"negative");
            invalid.cursor=0;invalid.path.set(2,null);
            check(once("hole",invalid).fault.equals("null-node"),"hole");
        }
        void holdout()throws Exception{
            Random r=new Random(75217473L);
            for(int j=0;j<360;j++){
                var row=new Input[9];
                long now=500;
                for(int i=0;i<row.length;i++){
                    Input x=sample(now,r.nextBoolean());
                    x.interval=new long[]{0,50,100,150,202}[j%5];
                    x.velocity=new Vec3(r.nextDouble()*.19,0,r.nextDouble()*.25);
                    if(i==6 && j%3==0)x.end=null;
                    if(i>=5 && j%4==0)x.position=x.position.add(.45,0,0);
                    if(i>2 && j%3==1)x.end=x.end.add(0,.62,0);
                    if(i%4==2 && j%7==0)x.noPlayer=true;
                    x.sprint=r.nextBoolean();x.wasGrounded=r.nextBoolean();
                    x.observedTicks=1+r.nextInt(30);
                    row[i]=x;now+=r.nextInt(113);
                }
                sequence("repeated",row);
            }
            for(int i=0;i<672;i++){
                int n=3+r.nextInt(13);
                Input x=path(n,.15+r.nextDouble()*.84,r.nextInt(n*2)-1);
                x.cursor=r.nextInt(n-1);x.ahead=r.nextInt(10);x.debug=r.nextBoolean();
                x.zone=Zone.values()[r.nextInt(Zone.values().length)];x.solid=.21+r.nextDouble()*.9;
                x.observedTicks=1+r.nextInt(30);x.ice=r.nextBoolean();x.noRoute=i%8==2;
                x.position=new Vec3(.25,64,r.nextDouble()*4);x.guard=i%10==0?1:0;
                if(i%4==0)x.path.set(n-1,new Node(n-1,x.position,Kind.JUMP));
                once("terrain",x);
            }
        }
        void faults()throws Exception{
            for(Input x:List.of(path(5,.35,-1),sample(340,false),sample(340,true),hit(15))){
                var base=once("before-fault",x);
                int n=base.events.size();
                for(int i=1;i<=n;i++){
                    if(i>40 && i<=n-10 && i%31!=0)continue;
                    x.fail=i;
                    var a=once(x.skip?"failure-skip":"failure-direct",x);
                    check(a.fault.equals("injected") && a.events.size()==i,a.brief());
                }
            }
        }
        Trace all()throws Exception{
            timing();skips();holdout();faults();
            var t=new Trace(sequences,cases,direct,shortcuts,reused,advanced,simulated,failures,invalid,
                differences,answers,clocks,HexFormat.of().formatHex(hash.digest()));
            System.out.println("changed "+changed);
            System.out.println("answers "+results);
            System.out.println(t);
            check(differences==0,t);
            return t;
        }
    }
    public static Trace progress(Path ref,Path rebuilt)throws Exception{return new Check(ref,rebuilt).all();}
    public static void main(String... args)throws Exception{
        progress(Path.of(args[0]),Path.of(args[1]));
        System.out.println("PASS WALK direct reach timer, repeated geometry and shortcut progress");
    }
}
