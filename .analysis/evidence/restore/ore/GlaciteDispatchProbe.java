import java.lang.reflect.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.Path;
import java.security.MessageDigest;
import java.util.*;
import net.minecraft.core.BlockPos;
import net.minecraft.world.phys.Vec3;

/** Execute the real Glacite Commission tick and Kotlin switch tables in isolation.
 * Observe route requests, slot changes, timer calls, mining and blacklist writes.
 * All player data and downstream actions are in memory. */
public final class GlaciteDispatchProbe {
    private static final String P="me/octo/client/",U=P+"utils/",PL=U+"player/",MC="net/minecraft/";
    private static final String OWNER=P+"IIIlllIlIIlIlllIIIIIIIllIIlllIIlllIIIlIlIlIIlIllIIIlIlIIllIlIIllIIIllIIIIlIllIIIlIlll",TABLE=OWNER+"$llllIllIIlllIllIIlllIllIIIIlIlIIIIIllIIIlIlllIIllIIllllllIlIlllIIIllIlIIlIlIIllIIIIll",STATE=P+"IllllllIllIIIllIllIIlIIIllIllIlIlIlIllllllllIIlllIllllIllIlIIIIlIIlIIIlIIlIlIIlIIIIlI$IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll",
            ZONE=P+"IIIIIIIIlIIIIIlIlllIllllIllllIlIlllIIllIIlllIIIlIIIlllIlIlIlIIlllIIlllIIIIIlIIIlIIllI",GUARD=P+"llIIllIlIIIIllIIlIIIlIllIllIllIIIllllIIlIIlIlIllIIllIIlIlIIIllllllllIIIIllIIlIIlIlIll$IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI";
    private static final String NSEE="Ljava/util/NoSuchElementException;";
    public enum State { S0, S1, S2, S3, S4, S5, IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll, S7, S8, S9, S10, S11, S12, S13, S14, S15, S16, S17, S18, S19, S20, S21, lllllIllllIlIIIIIIlllIIllllllIlIlIIlIIllIIlllllIIlIIIIIIlllllIIllllllllIIIlllIlllllll, llllllIIIlIlIIIllllIIIIllIIlIlIlIIIlIIlIlIIIlllIlIllIlllIIllIlIIIIIllIlIlIlIlllllllIl, S24, S25, S26, S27, S28, S29, S30, S31, S32, S33, S34, S35, S36, S37, S38, S39, S40, S41, S42, S43, S44, S45, S46, S47, S48 }
    public enum Zone { S0, S1, S2, S3, S4, S5, S6, S7, S8, S9, S10, S11, S12, S13, S14, S15, IllIlllIlIIlIlIllIlllIlIlIIIIIIIllllllIIIIIllIIIlIlIllllIlllIllIllllIllllIlllllIllIIl, S17, S18, S19, S20, S21, S22, S23, S24, S25, S26, S27, S28, S29, S30 }
    static final BlockPos ENTRY=new BlockPos(4,64,-15), VEIN=new BlockPos(6,65,-16);
    static final Vec3 EYE=new Vec3(0.25,65.625,0), FEET=new Vec3(0.25,64,0), AIM=new Vec3(6.5,65.75,-15.5);
    static final Vec3 GROUND=new Vec3(4.5,65,-14.5);
    static final class Input {
        int state, zone=16, fault=-1, task=1, activeSlot=2, speed=0, capacity=10;
        boolean missing, halted, reset, busy, travelDone=true, use=true, available=true;
        boolean ready=true, hasTool=true, attack, restock, inUse, useBackup, release, hasNext=true, timed=true;
        boolean aim=true, timeout, pass=true, idle=true, visible=true, accepted=true, miner, mined, ability;
        Integer backup=4;
        double distance=10, retrace=14, reach=8;
        boolean failWithNoSuchElement;
        Input(int state){this.state=state;}
    }
    static Input s;
    static List<String> calls;
    static RuntimeException injected;
    static void check(boolean ok,String why){if(!ok)throw new AssertionError(why);}
    static void hit(String label){
        calls.add(label);
        if(calls.size()==s.fault){
            injected=s.failWithNoSuchElement?new NoSuchElementException(label):new IllegalArgumentException(label);
            throw injected;
        }
    }
    public static class Compatibility {public static void markActive(String name){hit("active="+name);}}
    public static class Game {public Player player;}
    public static class Entity {}
    public static class Player extends Entity {
        public Inventory getInventory(){hit("inventory");return new Inventory();}
        public Vec3 getEyePosition(){hit("eye");return EYE;}
    }
    public static class Inventory {public void setSelectedSlot(int slot){hit("select="+slot);}}
    public static class Held {
        public static final Held IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI=new Held();
        public static boolean n(){hit("halted");return s.halted;}
        public int K(){hit("held");return s.activeSlot;}
        public boolean b(int i){hit("equip="+i);return true;}
    }
    public static class Keys {
        public static final Keys IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI=new Keys();
        public void t(){hit("release");}
        public boolean a(String name){hit("held="+name);return s.attack;}
        public void a(String name,boolean down){hit("key="+name+"/"+down);}
    }
    public static class Counter {
        public static final Counter IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI=new Counter();
        public int g(){hit("count");return s.speed;}
    }
    public static class Settings {
        public static final Settings IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl=new Settings();
        public Limit a(){hit("threshold");return new Limit();}
        public Toggle c(){hit("toggle");return new Toggle();}
        public Options b(){hit("options");return new Options();}
    }
    public static class Limit {public int O(){hit("max");return s.capacity;}}
    public static class Toggle {public boolean al(){hit("backup");return s.useBackup;}}
    public static class Options {public boolean c(String name){hit("option="+name);return s.ability;}}
    public static class Destination {public Zone a(){hit("destination");return Zone.values()[s.zone];}}
    public static class Available {
        public static final Available IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI=new Available();
        public boolean g(){hit("available");return s.available;}
    }
    public static class Slot {
        final int value;
        Slot(int index){value=index;}
        public int b(){hit("slot="+value);return value;}
    }
    public static class Slots {
        public static final Slots IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI=new Slots();
        public Slot t(){hit("tool");return s.hasTool?new Slot(2):null;}
        public Integer G(){hit("backup-slot");return s.backup;}
        public Slot q(){hit("fallback-slot");return s.hasNext?new Slot(6):null;}
    }
    public static class Timer {
        final boolean movement;
        Timer(boolean movement){this.movement=movement;}
        public void f(){hit("reset="+movement);}
        public boolean a(Number timeout){hit("timer="+movement+"/"+timeout);return movement?s.timeout:s.timed;}
    }
    public static class Tool {
        public static final Tool IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI=new Tool();
        public boolean k(){hit("activate-tool");return s.use;}
    }
    public static class Task {
        public BlockPos e(){hit("entry");return s.task==2?null:ENTRY;}
        public BlockPos f(){hit("vein");return s.task==3?null:VEIN;}
        public Vec3 g(){hit("look");return s.aim?AIM:null;}
    }
    public static class Routes {public static final Access IllIlllIlIIlIlIllIlllIlIlIIIIIIIllllllIIIIIllIIIlIlIllllIlllIllIllllIllllIlllllIllIIl=new Access();}
    public static class Access {
        final Executor executor=new Executor();
        public Executor e(){hit("executor");return executor;}
    }
    public static class Executor {
        public boolean d(){hit("idle");return s.idle;}
        public static boolean a(Executor self,Object dest,Vec3 aim,boolean flag,int mask,Object marker) {
            check(self==Routes.IllIlllIlIIlIlIllIlllIlIlIIIIIIIllllllIIIIIllIIIlIlIllllIlllIllIllllIllllIlllllIllIIl.executor && !flag && marker==null,"request receiver and arguments");
            check(dest==ENTRY && (aim==null || aim==AIM),"task target or vector lost");
            hit("request="+mask+"/"+(aim!=null));return s.accepted;
        }
    }
    public static class Position {public static Vec3 a(Entity p){check(p!=null,"player");hit("feet");return FEET;}}
    public static class Distances {
        public static final Distances IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl=new Distances();
        public double a(Vec3 a,Vec3 b){
            if(a==GROUND && b==FEET){hit("distance");return s.distance;}
            if(a==AIM && b==FEET){hit("retrace");return s.retrace;}
            if(a==AIM && b==EYE){hit("reach");return s.reach;}
            throw new AssertionError("vectors");
        }
    }
    public static class Support {
        public static final Support IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI=new Support();
        public Vec3 g(BlockPos p){check(p==ENTRY,"ground");hit("ground");return GROUND;}
    }
    public static class Sight {
        public static final Sight IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl=new Sight();
        public static boolean b(Sight self,BlockPos p,List<?> ignore,Vec3 pos,int mask,Object marker){
            check(self==IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl && p.equals(VEIN) && ignore==null && pos==null && marker==null && mask==6,"ray");
            hit("visible");return s.visible;
        }
    }
    public static class Mining {public static final MineAccess lIllllIlllIIllIllllllIIIIIIIIIIllIIlllIIIlllIIlIIIIllIIllIIllIIllIIIIlllIIIlIlllIlIlI=new MineAccess();}
    public static class MineAccess {
        final Miner m=new Miner();
        public Miner e(){hit("miner");return m;}
    }
    public static class Miner {
        public boolean b(){hit("mining");return s.miner;}
        public boolean c(){hit("finished");return s.mined;}
        public void k(boolean v){hit("mode="+v);}
        public void c(boolean v){hit("ability="+v);}
        public void c(BlockPos p){check(p==VEIN,"vein");hit("mine");}
        public void j(boolean v){hit("stop="+v);}
    }
    public static class Host {
        public boolean IIIlIIllIIlIlIlIlllIIIIlIlIIIIlIllllllIIlllIllIlllIlIllIIllllIIIllllIIlIlIllIIIIllIll,IIllIIllIllIIlIlIlIllIlIIlIIlIIlIIIIIlIIIIIllIllIIIIIllllIIIlIIllllIIIIllIIllIllIllll,lIIIIIIIllIllIlIIIlllIlIIlIIllIllllIlIlIIlIIllIIllIIIlIIlllIlIIIIIlllllIllllllIIlIllI;
        public Timer lIlIlIIllIIIllIIlllllIlIIlIllIlIIlIllIIIlIIlllIlIllllllllllIIIIlIIIlIllIIlIlIlIlIlIIl=new Timer(false),llIlllIlIlllllllIlllIIlllIlIIIllllIIlIlIIIIIIIIlIIIIIIIIlIIllIIIIIIIIlIllllIlllIlllIl=new Timer(true);
        public int lllIIllIIIlIllIllIlllIIlllIIIIlIIIllIIIlIlIIlIIlIllIlllIIllIlIllllIIlIIIllllIllIlIllI=735;
        public Task lIIlIIIIIIIIIIlIlllIlIlIIlllIlIllIIIIIlllIlIlIlllIIIlIlllllllllllllllllllIIIllIIIlIIl;
        public HashSet<BlockPos> lIIIIlIIIIlIIllIlIlIIlIlIlIIlIIlIllIIllllIlIllIllIIllIIIIllllllIlIlIlIIllIIlIIIlIlllI=new HashSet<>();
        final Game client=new Game();
        public Game ap(){hit("client");return client;}
        public void bx(){hit("cleanup");}
        public State W(){hit("state");return State.values()[s.state];}
        public void a(Zone z,int delay){hit("travel="+z.ordinal()+"/"+delay);}
        public boolean aK(){hit("travel-done");return s.travelDone;}
        public Destination aJ(){hit("travel-target");return new Destination();}
        public void ba(){hit("resume");}
        public boolean e(int value){hit("check="+value);return s.restock;}
        public void by(){hit("rearm");}
        public void bs(){hit("reroute");}
        public void br(){hit("start-mining");}
    }

    static final Map<String,Class<?>> TYPES=Map.ofEntries(
        Map.entry(PL+"etherwarp/PolinexGlaciteTunnelEtherwarpCompatibility",Compatibility.class),
        Map.entry(MC+"client/Minecraft",Game.class), Map.entry(MC+"client/player/LocalPlayer",Player.class),
        Map.entry(MC+"world/entity/Entity",Entity.class), Map.entry(MC+"world/entity/player/Inventory",Inventory.class),
        Map.entry(PL+"IllIIlIIIIlIIIlIlIlllllIIIIlllllIlIllIllIIllIIlllIllllIIIlIIIllIIlIIIIllIlIlIIIlllIll",Held.class),Map.entry(PL+"llIIlllIIllIlllllllIllIlIIIIllllllIlIlIIllllllIllllIIIIlIIIlllllIlllIlIIlIlIllIIIlIIl",Keys.class),
        Map.entry(STATE,State.class),Map.entry(ZONE,Zone.class),Map.entry(U+"IllllIIIIIlllIIllIIIIIllIlIllllIIIIllIlIlIIllIIIlllllIIIIIIIIlIIlIlIIIIIlIllIIIlIlIlI",Counter.class),
        Map.entry(P+"lIIIllIIIlllIIIlIIllIIIllIlIIllIIlIIlIIIIlllllIIlIlIlIIIlIIIlIlllIllllIIIIIllllIlIIII",Settings.class),Map.entry(P+"IllIIlIllIIIllIlllllIIlIIIllllIlIllllllIIIllIllIIIIIIIIIIllIIIllIllIlIIllIIlIllIIIIIl",Limit.class),Map.entry(P+"IllIIlllIlIIllIIIlIIIIIIlIIIIIIlIlIlIIlIIlIllIllllIIlIllllllIIlIllIlIlIIIIIllIllIIlIl",Toggle.class),
        Map.entry(P+"lIIlIlIIlIIIlIlIlIIlllIllIllllIlllIlIIIllIlIlIllIlIIIIlllIlIlIlIIlIlllIIIIIllIllllIII",Options.class),Map.entry(P+"lIllllIllllIIllIlIllIlIlIIIIlIIlllllllIlIIIIIIlIlIlIIIlIIIIllIllllIllllIIIlllIIIIlIlI",Destination.class),
        Map.entry(PL+"llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll",Available.class),Map.entry(U+"lIIllIlIIllIIIlIIlIIlIIllIIllIIIllIIIlIlIIlIlIlIlIlIllIllIlIIlIIIllIlIIIlIIlIIlIIIlII",Slots.class),Map.entry(PL+"IlIllIIllIIIlllIlIIlIlIIIIIIlIIlIIlllIIIlIllIllllIlIIlIIlllIIIllIllIllIIlIIIlllllIllI$llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll",Slot.class),
        Map.entry(U+"lIIllIIIlllIIIlIIIIllllllIIlllIIllllIIIllllllllIIlIIIlllIllllIlllIllIIIIIIllIIIlllIlI",Timer.class),Map.entry(PL+"IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll",Tool.class),Map.entry(U+"IllIlIlIlIlIIlIIIlllllIIllIIIlIlIIIIllllIlIllIIIlIlllIlllIlIlIIlIllllIIlllIlllIIIIIII",Task.class),
        Map.entry(P+"IllllllIllIIIllIllIIlIIIllIllIlIlIlIllllllllIIlllIllllIllIlIIIIlIIlIIIlIIlIlIIlIIIIlI",Routes.class),Map.entry(P+"IllllllIllIIIllIllIIlIIIllIllIlIlIlIllllllllIIlllIllllIllIlIIIIlIIlIIIlIIlIlIIlIIIIlI$llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll",Access.class),Map.entry(P+"IllIllllIlIllIIIlIlIlIllllllllIlIlIIllIIIIIllllIIlllIllIlIlIIIIIlIlllIlllIllIIlllllll",Executor.class),
        Map.entry(PL+"IIlllIlIIIlllllllIIlllllIIIlIIllIIlllIlllllIIlIllllIIlllIIllllIIlIlIllllIllIlllllIlll",Position.class),Map.entry(U+"IlIIIllIllIIIIIIIIllIIIIIlIlIIIlIllIlllIlIlIlIIIllIlIIIlIIlIlIllIllIIlllIlllIllllIlIl",Distances.class),Map.entry(U+"lIllIIlIlIlIlllllIlIIIIlIIlllllllIlllIllIIIlllIIlIIlIllllllllIlIlIlllIlIIIIllIlIIIllI",Support.class),
        Map.entry(U+"llIIlIllllIllllIlIIIlllIllllIlllIlIllIIIIlIlIlllIIIllIIlllIIllllIlllIIIllIlIIIIIIIlll",Sight.class),Map.entry(P+"lIllIIIIIlIIllIlllIIlIIIIIlIlIlIlIIIllIIlIlIlIIIIIIlllIIIlIllIlIIlIIllIIllIlIIIIIlIll",Mining.class),Map.entry(P+"lIllIIIIIlIIllIlllIIlIIIIIlIlIlIlIIIllIIlIlIlIIIIIIlllIIIlIllIlIIlIIllIIllIlIIIIIlIll$llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll",MineAccess.class),
        Map.entry(P+"IlIIllIlIllIlIlllIIIIIllIIlIlllIlIIlllllIlIlIIlIIllIIIIIIlIlllIlIlIllIIlIlIlIlIlIIlII",Miner.class));
    static class Tick {
        final Class<?> c;
        final Method method;
        Tick(Path jar)throws Exception{
            c=MethodFixture.extractWith(jar,OWNER,Host.class,TYPES,List.of(GUARD,STATE,ZONE,TABLE),
                    "aC()V","a("+NSEE+")"+NSEE);
            method=c.getDeclaredMethod("aC");
            var table=Class.forName(TABLE.replace('/','.'),true,c.getClassLoader());
            int[] state=new int[49],area=new int[31];
            state[1]=1;state[33]=2;state[23]=3;state[22]=4;state[6]=5;
            area[16]=1;area[3]=2;
            verify(table,"lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII",state);verify(table,"IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl",area);
        }
        static void verify(Class<?> table,String name,int[] expected)throws Exception{
            Field f=table.getDeclaredField(name);f.setAccessible(true);
            int[] actual=(int[])f.get(null);
            check(Arrays.equals(actual,expected),"dispatch table "+Arrays.toString(actual));
        }
        Result run(Input options)throws Exception{
            s=options;calls=new ArrayList<>();injected=null;
            Host h=(Host)c.getConstructor().newInstance();
            h.IIIlIIllIIlIlIlIlllIIIIlIlIIIIlIllllllIIlllIllIlllIlIllIIllllIIIllllIIlIlIllIIIIllIll=s.reset;h.IIllIIllIllIIlIlIlIllIlIIlIIlIIlIIIIIlIIIIIllIllIIIIIllllIIIlIIllllIIIIllIIllIllIllll=s.busy;h.lIIIIIIIllIllIlIIIlllIlIIlIIllIllllIlIlIIlIIllIIllIIIlIIlllIlIIIIIlllllIllllllIIlIllI=s.inUse;
            h.lIIlIIIIIIIIIIlIlllIlIlIIlllIlIllIIIIIlllIlIlIlllIIIlIlllllllllllllllllllIIIllIIIlIIl=s.task==0?null:new Task();h.client.player=s.missing?null:new Player();
            String failure="";
            try {
                method.invoke(h);
                check(injected==null,"injected exception disappeared");
            } catch(InvocationTargetException e){
                if(e.getCause()!=injected || injected==null)throw e;
                failure=injected.getClass().getSimpleName();
            }
            return new Result(List.copyOf(calls),h.IIIlIIllIIlIlIlIlllIIIIlIlIIIIlIllllllIIlllIllIlllIlIllIIllllIIIllllIIlIlIllIIIIllIll,h.IIllIIllIllIIlIlIlIllIlIIlIIlIIlIIIIIlIIIIIllIllIIIIIllllIIIlIIllllIIIIllIIllIllIllll,h.lIIIIIIIllIllIlIIIlllIlIIlIIllIllllIlIlIIlIIllIIllIIIlIIlllIlIIIIIlllllIllllllIIlIllI,h.lIIIIlIIIIlIIllIlIlIIlIlIlIIlIIlIllIIllllIlIllIllIIllIIIIllllllIlIlIlIIllIIlIIIlIlllI.contains(VEIN),h.lIIIIlIIIIlIIllIlIlIIlIlIlIIlIIlIllIIllllIlIllIllIIllIIIIllllllIlIlIlIIllIIlIIIlIlllI.size(),failure);
        }
    }
    record Result(List<String> events,boolean reset,boolean busy,boolean use,boolean excluded,int size,String error){}
    public record Trace(int cases,String sha256,int requests,int rejected,int exceptions){}
    static class Matrix {
        final MessageDigest digest=MessageDigest.getInstance("SHA-256");
        final Tick ref,actual;
        int cases,exceptions,requests,rejected,changes;
        final Set<Integer> affected=new TreeSet<>();
        Matrix(Path jar,Path other)throws Exception{
            ref=new Tick(jar);actual=other==null?null:new Tick(other);
        }
        Result run(Input input)throws Exception{
            Result expected=ref.run(input);
            if(input.fault>0)check(!expected.error().isEmpty(),"missing fault "+input.fault);
            if(!expected.error().isEmpty())exceptions++;
            if(expected.events().stream().anyMatch(x->x.startsWith("request=")))requests++;
            if(expected.excluded())rejected++;
            digest.update((cases+"/"+input.state+"/"+expected+"\n").getBytes(StandardCharsets.UTF_8));
            cases++;
            if(actual!=null){
                Result got=actual.run(input);
                if(!got.equals(expected)){
                    if(affected.add(input.state))System.out.println("state="+input.state+" reference="+expected+" candidate="+got);
                    changes++;
                }
            }
            return expected;
        }
        void faults(Input in)throws Exception{
            Result ok=run(in);
            for(int p=1;p<=ok.events().size();p++)for(int k=0;k<2;k++){
                in.fault=p;in.failWithNoSuchElement=k==1;run(in);
            }
            in.fault=-1;
        }
        Trace all()throws Exception{
            var request=run(new Input(23));
            check(request.events().contains("request=6/false"),"missing entry request");
            var vein=run(new Input(22));
            check(vein.events().contains("request=4/true"),"missing target request");
            var mine=run(new Input(6));
            check(mine.events().contains("mine"),"missing mining target");
            for(int i=0;i<49;i++)run(new Input(i));
            for(int i:new int[]{1,33,23,22,6,10}){
                for(int opt=0;opt<128;opt++){
                    Input d=new Input(i);
                    d.missing=(opt&1)!=0;d.halted=(opt&2)!=0;d.reset=(opt&4)!=0;d.busy=(opt&8)!=0;
                    d.task=(opt>>4)&3;d.speed=(opt&64)==0?0:10;run(d);
                }
                faults(new Input(i));
            }
            for(int i=0;i<31;i++)for(boolean done:new boolean[]{false,true}){
                var d=new Input(1);d.zone=i;d.travelDone=done;run(d);
            }
            for(int opt=0;opt<512;opt++){
                Input in=new Input(33);
                in.available=(opt&1)==0;in.attack=(opt&2)!=0;in.restock=(opt&4)!=0;in.hasTool=(opt&8)==0;
                in.activeSlot=(opt&16)==0?2:4;in.inUse=(opt&32)!=0;in.useBackup=(opt&64)!=0;
                in.timed=(opt&128)==0;in.use=(opt&256)==0;run(in);
            }
            for(Integer b:new Integer[]{1,2,null})for(boolean next:new boolean[]{true,false}){
                Input in=new Input(33);in.inUse=true;in.useBackup=true;in.backup=b;in.hasNext=next;faults(in);
            }
            for(int i=0;i<8;i++){
                Input d=new Input(6);
                d.ability=(i&1)!=0;d.miner=(i&2)!=0;d.mined=(i&4)!=0;faults(d);
            }
            double[] distances={0,3.99,4,4.99,5,5.99,6,25,25.01,Double.NaN,Double.POSITIVE_INFINITY};
            for(int state:new int[]{22,23})for(int mode=0;mode<64;mode++)for(double d:distances)for(int offset=0;offset<distances.length;offset++){
                Input p=new Input(state);p.aim=(mode&1)==0;p.idle=(mode&2)==0;p.timeout=(mode&4)!=0;
                p.accepted=(mode&8)==0;p.visible=(mode&16)==0;p.speed=(mode&32)!=0?12:9;
                p.distance=d;p.retrace=distances[offset];p.reach=distances[(offset+4)%distances.length];
                run(p);
            }
            Input ray=new Input(22);ray.reach=3.0;ray.accepted=false;faults(ray);
            Input reroute=new Input(22);reroute.timeout=true;reroute.retrace=26;faults(reroute);
            Input close=new Input(23);close.distance=5;faults(close);
            Trace t=new Trace(cases,HexFormat.of().formatHex(digest.digest()),requests,rejected,exceptions);
            System.out.println(t+" differences="+changes+" states="+affected);
            if(changes!=0)throw new AssertionError("Glacite dispatch mismatches "+changes);
            return t;
        }
    }
    public static Trace compare(Path jar,Path other)throws Exception{return new Matrix(jar,other).all();}
    public static void main(String[] args)throws Exception{
        Trace t=compare(Path.of(args[0]),Path.of(args[1]));
        System.out.println("PASS "+t.cases()+" Glacite Commission dispatch comparisons");
    }
}
