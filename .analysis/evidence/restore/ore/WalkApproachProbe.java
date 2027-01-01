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
 * Extend the actual movement controller and simulation chain up to the node
 * handoff. Model the keyboard, timer, level, player and mutable key samples.
 * A poison node immediately after a warp makes an unintended read observable.
 */
public final class WalkApproachProbe extends WalkDispatchProbe {
    enum Operation { LEG, POINT, HISTORY, RECORD, BOTH }
    static class Scenario extends Setup {
        Operation op=Operation.LEG;
        List<Node> nodes=List.of(new Node(0,end,Kind.WALK));
        boolean sneakReady,rotatingRead,invalidSample,missingSample;
        int[] samples=new int[0];
    }
    static Scenario current;
    public static class Buttons extends Keys {
        public static final Buttons INSTANCE=new Buttons();
        @Override public void a(String key,boolean down){
            if(!key.equals("sneak")){super.a(key,down);return;}
            event("key:sneak="+down);writes++;
            held=down?held|32:held&~32;
        }
    }
    public static class Delay extends Clock {
        Delay(){super(false);}
        @Override public boolean a(Number n){
            check(n instanceof Integer && n.intValue()==150,n);
            ++timerReads;event("timer:"+n);return current.sneakReady;
        }
    }
    public static class Warp {
        public static final Warp INSTANCE=new Warp();
        public Clock g(){event("sneak-clock");return new Delay();}
    }
    public static class Sample {
        final int bits;
        boolean second;
        Sample(int bits){this.bits=bits;}
        public Sample(boolean forward,boolean left,boolean right,boolean backward){
            this((forward?1:0)|(left?4:0)|(right?8:0)|(backward?2:0));
            event("sample:"+bits);
        }
        public boolean a(){
            event("forward?");
            boolean value=(bits&1)!=0;
            if(current.rotatingRead && second)return !value;
            second=true;
            return value;
        }
        public boolean d(){event("backward?");return (bits&2)!=0;}
    }
    public static class History extends ArrayList<Object> {
        History(Scenario x){
            for(int i:x.samples)super.add(new Sample(i));
            if(x.invalidSample)super.set(super.size()-1,"bad");
            if(x.missingSample)super.set(super.size()-1,null);
        }
        @Override public int size(){event("size");return super.size();}
        @Override public Object get(int i){event("get:"+i);return super.get(i);}
        @Override public Object remove(int i){event("remove:"+i);return super.remove(i);}
        @Override public boolean add(Object item){event("add");return super.add(item);}
        String snapshot(){
            StringBuilder result=new StringBuilder();
            for(Object o:super.toArray())result.append(o instanceof Sample v?Integer.toHexString(v.bits):o==null?"N":"X");
            return result.toString();
        }
    }
    public static class Walker extends Host {public ArrayList<Object> history;}
    @Override Join bindings(boolean walk){
        return new Join(walk){
            @Override public String map(String name){
                if(name.equals("me/octo/client/IIIIIllIIlIIlllIIllllllIllIlIlIllllllllIIIIlIlIIIIlIlIlIlIllIlIIIIIIlllIIIIllIlllIlll$llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll"))return Type.getInternalName(Sample.class);
                if(name.equals(CONTROL))return Type.getInternalName(Buttons.class);
                if(name.equals("me/octo/client/utils/player/llllIllIIlllIllIIlllIllIIIIlIlIIIIIllIIIlIlllIIllIIllllllIlIlllIIIllIlIIlIlIIllIIIIll"))return Type.getInternalName(Warp.class);
                return super.map(name);
            }
            @Override public String mapFieldName(String owner,String name,String desc){
                if(owner.equals(W) && name.equals("IlllIIllIlIllIIllIIIIlIlIllIlIIlllIIIIlIIIIIIIIIIlIlIIlllIllIlIlIlIllIIllIIlIIlIllllI"))return "history";
                if(owner.equals("me/octo/client/utils/player/llllIllIIlllIllIIlllIllIIIIlIlIIIIIllIIIlIlllIIllIIllllllIlIlllIIIllIlIIlIlIIllIIIIll") && name.equals("IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI"))return "INSTANCE";
                return super.mapFieldName(owner,name,desc);
            }
        };
    }
    @Override Class<?> joined(JarFile jar,String name,Set<String> fields,Class<?> parent,String... specs)throws Exception{
        if(!name.equals(W))return super.joined(jar,name,fields,parent,specs);
        var additions=new ArrayList<>(Arrays.asList(specs));
        additions.addAll(List.of("a(Lnet/minecraft/world/phys/Vec3;Z)V","a(Lme/octo/client/utils/player/pathfinder/IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI$IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll;Ljava/util/List;)V","q()Z","r()V"));
        return super.joined(jar,name,fields,Walker.class,additions.toArray(String[]::new));
    }
    final Method leg,point,history,record;
    WalkApproachProbe(Path path)throws Exception{
        super(path);
        leg=walker.getDeclaredMethod("a",Node.class,List.class);
        point=walker.getDeclaredMethod("a",Vec3.class,boolean.class);
        history=walker.getDeclaredMethod("q");
        record=walker.getDeclaredMethod("r");
        for(Method m:List.of(leg,point,history,record))m.setAccessible(true);
    }
    record Snapshot(Object value,String samples,int held,int previous,int side,int writes,int calls,int contacts,
                    boolean blocked,double rise,String fault,List<Object> events){
        String brief(){return value+" keys="+held+" calls="+calls+" events="+events.size()+" "+fault;}
    }
    Snapshot run(Scenario x)throws Exception{
        current=x;test=x;WalkSegmentProbe.plan=x;
        reset(x);terrain(x);
        WalkSegmentProbe.guards=WalkSegmentProbe.calls=writes=jumps=timerReads=0;
        rise.setDouble(null,0);set.invoke(simulator,x.blocked);held=x.held;
        var h=(Walker)walker.getConstructor().newInstance();
        h.world=new World();h.world.level=client.level;
        if(!x.noPlayer){h.world.player=new Body();h.world.player.horizontalCollision=x.wall;}
        client.player=h.world.player;
        h.ticks=x.depth;h.tickLimit=x.observedTicks;h.cursor=x.cursor;h.margin=x.margin;
        h.ice=x.ice;h.previous=decode(x.previous);h.side=x.side;
        h.choices=choices.stream().map(WalkDispatchProbe::decode).toList();
        History memory=new History(x);h.history=memory;h.route=x.nodes;
        Object value=null;String fault="ok";
        try{
            switch(x.op){
                case LEG->leg.invoke(h,x.nodes.get(x.cursor),x.nodes);
                case POINT->point.invoke(h,x.end,x.post);
                case HISTORY->value=history.invoke(h);
                case RECORD->record.invoke(h);
                case BOTH->{record.invoke(h);value=history.invoke(h);}
            }
        }catch(InvocationTargetException e){
            Throwable cause=e.getCause();
            if(cause==FAILURE)fault="injected";
            else if(cause instanceof NullPointerException && (x.missingSample||x.nodes.stream().anyMatch(Objects::isNull)))fault="null-entry";
            else if(cause instanceof ClassCastException && x.invalidSample)fault="bad-entry";
            else if(cause instanceof IndexOutOfBoundsException && x.guard==1 && x.samples.length<8)fault="short";
            else throw e;
        }
        return new Snapshot(value,memory.snapshot(),held,encode(h.previous),h.side,writes,WalkSegmentProbe.calls,contacts,
            (boolean)get.invoke(simulator),rise.getDouble(null),fault,log);
    }
    public record Trace(int cases,int legs,int direct,int queries,int records,int reversals,int writes,int ticks,int injected,
                        int invalid,int differences,int keyDifferences,int historyDifferences,String sha256){}
    static final class Checks {
        final WalkApproachProbe oracle,other;
        final MessageDigest digest;
        int cases,legs,direct,queries,records,reversals,writes,ticks,injected,invalid,differences,keyDifferences,historyDifferences;
        final Map<String,Integer> changes=new TreeMap<>(),keyChanges=new TreeMap<>();
        Checks(Path a,Path b)throws Exception{
            oracle=new WalkApproachProbe(a);other=b==null?null:new WalkApproachProbe(b);
            digest=MessageDigest.getInstance("SHA-256");
        }
        void hash(String text){digest.update(text.getBytes(StandardCharsets.UTF_8));}
        void number(double n){hash(Math.round(n*1e8)+";");}
        Snapshot compare(String group,Scenario x)throws Exception{
            Snapshot a=oracle.run(x),b=other==null?a:other.run(x);
            if(!a.equals(b)){
                ++differences;
                if(a.held!=b.held){++keyDifferences;keyChanges.merge(group,1,Integer::sum);}
                if(!Objects.equals(a.value,b.value) || !a.samples.equals(b.samples))++historyDifferences;
                if(changes.merge(group,1,Integer::sum)==1)System.out.println("first "+group+" ref="+a.brief()+" rebuilt="+b.brief());
            }
            ++cases;
            switch(x.op){
                case LEG->++legs;
                case POINT->++direct;
                case HISTORY->++queries;
                case RECORD->++records;
                case BOTH->{++queries;++records;}
            }
            if(Boolean.TRUE.equals(a.value))++reversals;
            if(a.fault.equals("injected"))++injected;
            else if(!a.fault.equals("ok"))++invalid;
            writes+=a.writes;ticks+=a.calls;
            hash(group+"|"+x.op+"|"+a.value+"|"+a.samples+"|"+a.held+"|"+a.previous+"|"+a.side+"|"+a.blocked+"|"+a.fault+"|");
            number(a.rise);
            for(Object event:a.events){
                if(event instanceof AABB box){
                    hash("B");number(box.minX);number(box.minY);number(box.minZ);
                    number(box.maxX);number(box.maxY);number(box.maxZ);
                }else hash(event+"|");
            }
            hash("\n");
            return a;
        }
        static Node n(int i,double x,double z,Kind k){return new Node(i,new Vec3(x,64,z),k);}
        static Scenario split(double distance,double x,double z){
            Scenario t=new Scenario();
            t.nodes=List.of(n(0,0,distance,Kind.WALK),n(1,0,4,Kind.SECOND),n(2,x,z,Kind.WALK));
            return t;
        }
        void barrier()throws Exception{
            Scenario t=split(.8,3,0);
            var r=compare("barrier",t);
            check(r.held==33 && r.calls>0 && !r.events.contains("kind:2") && !r.events.contains("point:2"),r.brief());
            t.sneakReady=true;
            check(compare("expired",t).held==1,"sneak delay");
            t.nodes=Arrays.asList(t.nodes.get(0),t.nodes.get(1),null);
            check(compare("poison-after",t).fault.equals("ok"),"suffix must not be touched");
            t.nodes=Arrays.asList(t.nodes.get(0),null,t.nodes.get(1));
            check(compare("poison-before",t).fault.equals("null-entry"),"invalid leading data");
            t=split(1,3,0);t.noPlayer=true;
            r=compare("no-player",t);
            check(!r.events.contains("kind:2") && r.writes==0,r.brief());
            t.noPlayer=false;t.guard=1;
            r=compare("alternate-leg",t);
            check(r.events.equals(List.of("guard","kind:0")) && r.held==t.held,r.events);
            t.guard=0;t.cursor=1;
            r=compare("next",t);
            check(r.calls==0 && r.held==33 && !r.events.contains("kind:2"),r.brief());
            t.cursor=2;r=compare("past",t);
            check(!r.events.contains("kind:0") && r.calls>0,r.brief());
            t=split(.5,2,0);
            t.nodes=List.of(t.nodes.get(0),t.nodes.get(2));
            r=compare("no-barrier",t);
            check(r.events.contains("kind:2") && r.events.contains("point:2"),r.brief());
            Random random=new Random(0x4a77a87L);
            for(int i=0;i<1080;i++){
                t=split(random.nextDouble(.01,3.75),random.nextDouble(-3,3),random.nextDouble(-4,1));
                t.sneakReady=(i&1)==0;t.held=random.nextInt(32);t.yaw=random.nextInt(-180,181);
                t.velocity=new Vec3(random.nextDouble(-.11,.11),0,random.nextDouble(-.18,.18));
                t.previous=random.nextBoolean()?choices.get(random.nextInt(choices.size())):-1;
                t.zone=Zone.values()[random.nextInt(Zone.values().length)];
                int index=random.nextInt(7);
                if(index==1)t.cursor=1;
                if(index==2)t.nodes=List.of(t.nodes.get(0),n(3,.15,1.2,Kind.JUMP),t.nodes.get(1),t.nodes.get(2));
                if(index==3){
                    t.nodes=List.of(n(7,0,-.8,Kind.WALK),t.nodes.get(0),t.nodes.get(1),t.nodes.get(2));
                    t.cursor=1;
                }
                if(index==4)t.nodes=List.of(t.nodes.get(0),t.nodes.get(2));
                if(index==5)t.nodes=List.of(t.nodes.get(1),t.nodes.get(0));
                if(index==6)t.guard=1;
                r=compare("route-"+index,t);
                check(r.fault.equals("ok"),r.brief());
            }
        }
        void angles()throws Exception{
            Scenario t=new Scenario();t.op=Operation.POINT;t.held=15;t.post=false;
            check(compare("ahead",t).held==1,"ahead");
            t.yaw=90;check(compare("left-edge",t).held==7,"left edge");
            t.yaw=-90;check(compare("right-edge",t).held==11,"right edge");
            for(float y:new float[]{-180,-160,-90,-20,-0f,0,20,90,160,180,Float.NaN,Float.NEGATIVE_INFINITY,Float.POSITIVE_INFINITY}){
                for(float v:new float[]{Math.nextDown(y),y,Math.nextUp(y)})for(int i=0;i<16;i++){
                    t.yaw=v;t.held=63;t.post=(i&1)==1;t.jumpReady=(i&2)!=0;t.guard=(i&4)==0?0:1;t.noPlayer=(i&8)!=0;
                    var r=compare(t.guard==0?"angle":"alternate-point",t);
                    check(r.fault.equals("ok"),r.brief());
                }
            }
        }
        void samples()throws Exception{
            Scenario t=new Scenario();t.op=Operation.HISTORY;
            t.samples=new int[]{1,1,1,1,2,2,2,2};
            check(Boolean.FALSE.equals(compare("one-turn",t).value),"one reversal");
            t.samples=new int[]{1,1,3,0,2,2,0,1};
            check(Boolean.TRUE.equals(compare("two-turns",t).value),"skip neutral input");
            t.samples=new int[]{1,2,1,0,2,0,0,0,0,0,0,0};
            check(Boolean.FALSE.equals(compare("old",t).value),"last eight only");
            t.samples=new int[]{1,2,1,2,1,2,1};
            check(Boolean.FALSE.equals(compare("short",t).value),"short history");
            t.guard=1;
            check(compare("negative-index",t).fault.equals("short"),"short alternate");
            t.guard=0;t.op=Operation.RECORD;t.samples=new int[43];t.held=13;
            var r=compare("cap",t);
            check(r.samples.equals("0".repeat(39)+"d"),r.samples);
            t.guard=1;
            check(compare("cap-alt",t).samples.length()==42,"alternate removes once");
            t=new Scenario();t.op=Operation.HISTORY;t.samples=new int[8];t.invalidSample=true;
            check(compare("bad-sample",t).fault.equals("bad-entry"),"bad entry");
            t.invalidSample=false;t.missingSample=true;
            check(compare("null-sample",t).fault.equals("null-entry"),"null entry");
            t=new Scenario();t.op=Operation.HISTORY;t.samples=new int[8];
            for(int mask=0;mask<65536;mask++){
                int last=0,a=0,b=0,switches=0;
                for(int j=0;j<8;j++){
                    int bits=(mask>>>(j*2))&3;
                    t.samples[j]=bits;
                    if(bits==1)a++;else if(bits==2)b++;else continue;
                    if(last!=0 && last!=bits)++switches;
                    last=bits;
                }
                boolean expected=a>=2 && b>=2 && switches>=2;
                check(Boolean.valueOf(expected).equals(compare("eight",t).value),mask);
            }
            Random random=new Random(0x8d8c523L);
            for(int i=0;i<1200;i++){
                t.samples=random.ints(8+random.nextInt(39),0,16).toArray();
                t.held=i&15;t.guard=i%17==0?1:0;
                t.op=i%2==0?Operation.BOTH:Operation.HISTORY;
                t.rotatingRead=i%5==0;
                var sample=compare(t.rotatingRead?"mutable":"history",t);
                check(sample.fault.equals("ok"),sample.brief());
            }
        }
        void failures()throws Exception{
            for(Operation op:Operation.values()){
                Scenario t=split(.8,3,.15);t.op=op;t.samples=new int[41];t.samples[37]=3;t.samples[39]=2;
                Snapshot base=compare("failure-base",t);
                int stride=Math.max(1,base.events.size()/240);
                for(int i=1;i<=base.events.size();i+=stride){
                    t.fail=i;
                    var r=compare("failure-"+op,t);
                    check(r.fault.equals("injected") && r.events.size()==i,r.brief());
                }
            }
        }
        Trace all()throws Exception{
            barrier();angles();samples();failures();
            Trace trace=new Trace(cases,legs,direct,queries,records,reversals,writes,ticks,injected,invalid,differences,
                keyDifferences,historyDifferences,HexFormat.of().formatHex(digest.digest()));
            System.out.println("changed "+changes);
            System.out.println("keys "+keyChanges);
            System.out.println(trace);
            check(differences==0,trace);
            return trace;
        }
    }
    public static Trace approach(Path ref,Path rebuilt)throws Exception{return new Checks(ref,rebuilt).all();}
    public static void main(String... args)throws Exception{
        approach(Path.of(args[0]),Path.of(args[1]));
        System.out.println("PASS WALK prefix up to first etherwarp, point control and direction history");
    }
}
