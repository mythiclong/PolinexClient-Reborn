import java.lang.reflect.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.Path;
import java.security.MessageDigest;
import java.util.*;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

/** Runs the area decisions and Powder Macro's ba() directly from each input.
 * Position, area selection, settings and macro outputs are fixtures. No network,
 * input controller, player, world, timers or live path request are involved.
 */
public final class PowderRegionProbe {
    static final String P="me/octo/client/", ROOT="me/octo/client/utils/player/pathfinder/lIlIIIlIlIllllllIllllIIIIllIlllIIllIlllIlIIllIlllllllIllIIIIlIIIIIIIIllllIIIlllIlIlII", BOUNDS="me/octo/client/utils/player/pathfinder/IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI$llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll", MACRO="me/octo/client/llIIllIlIIIIllIIlIIIlIllIllIllIIIllllIIlIIlIlIllIIllIIlIlIIIllllllllIIIIllIIlIIlIlIll";
    static final String V="Lnet/minecraft/world/phys/Vec3;", L="Ljava/util/List;", END="ILjava/lang/Object;)Z";
    static final String R="L"+ROOT+";";
    static final List<String> NAMES=List.of("Jungle","Mithril Deposits","Precursor Remnants","Goblin Holdout");
    public static class Boxes {
        public static final AABB lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI=new AABB(461,61.5,458,561,256,564);
        public static final AABB IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII=new AABB(483,80,195,515,94,227);
    }
    static void require(boolean test,String reason) {
        if (!test) throw new AssertionError(reason);
    }
    static class Area {
        final Object receiver;
        final Method match,defaultTest,spawn,defaultSpawn,excluded,setMode,mode;
        Area(Path jar)throws Exception {
            Class<?> c=MethodFixture.extractWith(jar,ROOT,Boxes.class,Map.of(),
                    List.of(BOUNDS+"$IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll",BOUNDS),
                    "a("+L+V+"D)Z","a("+R+L+V+"D"+END,
                    "a("+V+"D)Z","a("+R+V+"D"+END,"a("+V+")Z");
            receiver=c.getConstructor().newInstance();
            match=c.getDeclaredMethod("a",List.class,Vec3.class,double.class);
            defaultTest=c.getDeclaredMethod("a",c,List.class,Vec3.class,double.class,int.class,Object.class);
            spawn=c.getDeclaredMethod("a",Vec3.class,double.class);
            defaultSpawn=c.getDeclaredMethod("a",c,Vec3.class,double.class,int.class,Object.class);
            excluded=c.getDeclaredMethod("a",Vec3.class);
            Class<?> bounds=Class.forName(BOUNDS.replace('/','.'),true,c.getClassLoader());
            setMode=bounds.getDeclaredMethod("b",int.class);
            mode=bounds.getDeclaredMethod("k");
            require(mode.invoke(null).equals(111),"unexpected region guard");
        }
        boolean invoke(Method m,Object... args) {
            try {
                return (boolean)m.invoke(Modifier.isStatic(m.getModifiers())?null:receiver,args);
            } catch(InvocationTargetException e) {
                if(e.getCause() instanceof RuntimeException cause)throw cause;
                if(e.getCause() instanceof Error error)throw error;
                throw new AssertionError(e.getCause());
            } catch(ReflectiveOperationException e) { throw new AssertionError(e); }
        }
        boolean test(List<String> names,Vec3 p,double margin,int mask,boolean bridge) {
            return bridge?invoke(defaultTest,receiver,names,p,margin,mask,null):invoke(match,names,p,margin);
        }
        boolean box(Vec3 p,double m,int mask){return invoke(defaultSpawn,receiver,p,m,mask,null);}
    }

    static class Scene {
        final List<String> steps=new ArrayList<>();
        List<String> selected;
        Vec3 position;
        boolean useSelection,avoidOther;
        Region location;
        Area area;
    }
    static Scene scene;
    public static class Player {
        public static Vec3 w(){scene.steps.add("position");return scene.position;}
    }
    public static class Flag {
        final boolean value;
        Flag(boolean value){this.value=value;}
        public boolean al(){return value;}
    }
    public static class Selection {
        public List<String> I(){scene.steps.add("names");return scene.selected;}
    }
    public static class Settings {
        public static final Settings IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl=new Settings();
        public Flag a(){scene.steps.add("avoid");return new Flag(scene.avoidOther);}
        public Flag b(){scene.steps.add("selection");return new Flag(scene.useSelection);}
        public Selection c(){return new Selection();}
    }
    public enum Region { lIIlIlIlIllIlIIIlllIllllIllIIlllllIlIlIIlIIlIIlIIlllIlllIIllIIlllIIIIIlIIIIIlIlllllIl, lIlIIIlIlIllllIlIIllIIllIIIIllllIIlIIlllIlIIIlIIlIIIlllIlIllIIlIllllIIIlIlIllIIllIlll, lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI }
    public static class Location {
        public static final Location IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI=new Location();
        public Region g(){scene.steps.add("zone");return scene.location;}
    }
    public static class Areas {
        public static final Areas IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl=new Areas();
        public static boolean a(Areas caller,List<String> names,Vec3 p,double d,int mask,Object unused) {
            require(caller==IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl && unused==null && p==scene.position,"selection receiver");
            boolean result=scene.area.test(names,p,d,mask,true);
            scene.steps.add("selected="+result+"/"+mask);
            return result;
        }
        public static boolean a(Areas caller,Vec3 p,double d,int mask,Object unused){
            require(caller==IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl && unused==null && p==scene.position,"spawn receiver");
            boolean result=scene.area.box(p,d,mask);
            scene.steps.add("spawn="+result+"/"+mask);
            return result;
        }
        public boolean a(Vec3 p){
            require(this==IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl && p==scene.position,"excluded receiver");
            boolean result=scene.area.invoke(scene.area.excluded,p);
            scene.steps.add("excluded="+result);
            return result;
        }
    }
    public static class Output {
        public void a(Region zone,int delay) {scene.steps.add("travel="+zone.ordinal()+"/"+delay);}
        public void bp() {scene.steps.add("bp");}
        public void br() {scene.steps.add("br");}
    }
    static class PathDecision {
        final Area area;
        final Object receiver;
        final Method enter;
        PathDecision(Path jar)throws Exception{
            area=new Area(jar);
            Class<?> c=MethodFixture.extractWith(jar,MACRO,Output.class,
                    Map.of(P+"utils/player/IllIIlIIIIlIIIlIlIlllllIIIIlllllIlIllIllIIllIIlllIllllIIIlIIIllIIlIIIIllIlIlIIIlllIll",Player.class,P+"lIIIIIIlIIlIIIlIlIlIIlllllIIIIllIIIlIlIIlllIIIlIllIllIllIlllllIIllIlllIIlIlllIIlIlllI",Settings.class,P+"IllIIlllIlIIllIIIlIIIIIIlIIIIIIlIlIlIIlIIlIllIllllIIlIllllllIIlIllIlIlIIIIIllIllIIlIl",Flag.class,
                           P+"utils/IIlllIllIIllIIllIlIIlIlIlIlllllllIllIllIIIIllllIlIIIIIIlIllIIlllIlIlIIIIllllIlllllIIl",Location.class,P+"IIIIIIIIlIIIIIlIlllIllllIllllIlIlllIIllIIlllIIIlIIIlllIlIlIlIIlllIIlllIIIIIlIIIlIIllI",Region.class,P+"lIlIlIlIlllIlIlIllIIIllIIIllIIlIlIlIllllIIlIlIIIIIIIIlIIlIlIlIllllllIllllIIIlIIIIIlII",Selection.class,ROOT,Areas.class),
                    List.of(MACRO+"$IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI"),"ba()V");
            receiver=c.getConstructor().newInstance();
            enter=c.getDeclaredMethod("ba");
            Class<?> guard=Class.forName((MACRO+"$IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI").replace('/','.'),true,c.getClassLoader());
            var getter=java.lang.invoke.MethodHandles.publicLookup().findStatic(guard,"d",java.lang.invoke.MethodType.methodType(int.class));
            try {require((int)getter.invokeExact()==0,"unexpected macro guard");}
            catch(Error|Exception e){throw e;}
            catch(Throwable t){throw new AssertionError(t);}
        }
        String run(List<String> names,Vec3 pos,boolean use,boolean avoid,boolean inZone)throws Exception{
            Scene s=new Scene();
            s.selected=names;s.position=pos;s.area=area;s.useSelection=use;s.avoidOther=avoid;
            s.location=inZone?Region.lIIlIlIlIllIlIIIlllIllllIllIIlllllIlIlIIlIIlIIlIIlllIlllIIllIIlllIIIIIlIIIIIlIlllllIl:Region.lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI;
            scene=s;
            try {enter.invoke(receiver);} finally {scene=null;}
            return s.steps.toString();
        }
    }

    @FunctionalInterface interface Sample{String run(PathDecision r)throws Exception;}
    public record Trace(int cases,String sha256,int macro,int exceptions){}
    static final class TestList extends AbstractList<String>{
        final List<String> events=new ArrayList<>();
        final List<String> data;
        final int emptyAt;
        TestList(List<String> data,int emptyAt){this.data=data;this.emptyAt=emptyAt;}
        public int size(){events.add("size");return data.size();}
        public String get(int i){events.add("get/"+i);return data.get(i);}
        public boolean isEmpty(){events.add("empty");return events.size()==emptyAt || data.isEmpty();}
    }
    static final class Matrix {
        final PathDecision first,second;
        final MessageDigest digest=MessageDigest.getInstance("SHA-256");
        int cases,changes,macro,exceptions;
        final Map<String,Integer> byGroup=new LinkedHashMap<>();
        Matrix(Path a,Path b)throws Exception {
            first=new PathDecision(a);second=b==null?null:new PathDecision(b);
        }
        void record(String group,String label,Sample sample)throws Exception{
            String observed=sample.run(first);
            if(group.equals("macro"))macro++;
            if(observed.startsWith("expected:"))exceptions++;
            digest.update((group+"\t"+label+"\t"+observed+"\n").getBytes(StandardCharsets.UTF_8));
            cases++;
            if(second!=null){
                String other=sample.run(second);
                if(!other.equals(observed)){
                    changes++;
                    if(byGroup.merge(group,1,Integer::sum)==1)
                        System.out.println(group+" "+label+" expected="+observed+" actual="+other);
                }
            }
        }
        void membership(List<String> names,Vec3 p,double margin,int mask,boolean bridge,int emptyAt)throws Exception{
            String key=names+"/"+p+"/"+margin+"/"+mask+"/"+bridge+"/"+emptyAt;
            record("area",key,x->{
                var logged=new TestList(names,emptyAt);
                return x.area.test(logged,p,margin,mask,bridge)+"/"+logged.events;
            });
        }
        String error(PathDecision x,int id) {
            try {
                switch(id) {
                    case 0 -> x.area.test(null,null,0,0,false);
                    case 1 -> x.area.test(List.of(),null,0,0,false);
                    case 2 -> x.area.test(Collections.singletonList(null),Vec3.ZERO,1,4,true);
                    case 3 -> x.area.box(null,0,2);
                    case 4 -> x.area.test(Collections.singletonList(null),Vec3.ZERO,1,0,false);
                    default -> throw new AssertionError(id);
                }
            } catch(NullPointerException expected) {
                String msg=String.valueOf(expected.getMessage());
                return "expected:NullPointerException/"+(msg.contains("parameter names")?"names":
                       msg.contains("parameter playerPos")?"playerPos":"element");
            }
            throw new AssertionError("missing null error "+id);
        }
        void controls(PathDecision r,boolean alternate)throws Exception{
            r.area.setMode.invoke(null,alternate?1:0);
            require(r.area.mode.invoke(null).equals(alternate?0:111),"guard did not change");
        }
        Trace all()throws Exception{
            Vec3 east=new Vec3(564,118,462),west=new Vec3(448,122,458);
            List<String> jungle=List.of("Jungle");
            String wrong=first.run(jungle,east,true,false,true),right=first.run(jungle,west,true,false,true);
            require(wrong.endsWith("travel=1/2000]") && right.endsWith("br]"),"routing "+wrong+" / "+right);
            record("macro","selected-jungle-at-east",r->r.run(jungle,east,true,false,true));
            record("macro","selected-jungle-at-west",r->r.run(jungle,west,true,false,true));
            double pivot=513.5;
            List<Vec3> points=List.of(east,west,new Vec3(564,118,570),new Vec3(440,118,568),
                    new Vec3(510,120,520),new Vec3(499,84,218),new Vec3(561,256,564),
                    new Vec3(513.5,116,513.5),new Vec3(490,80,227));
            double[] boundary={Math.nextDown(pivot),pivot,Math.nextUp(pivot),500,530,Double.NaN,Double.NEGATIVE_INFINITY,Double.POSITIVE_INFINITY};
            for(int selected=0;selected<16;selected++){
                List<String> names=new ArrayList<>();
                for(int bit=0;bit<4;bit++)if((selected&(1<<bit))!=0)names.add(NAMES.get(bit));
                for(Vec3 pos:points){
                    membership(names,pos,0,0,false,0);
                    for(int flags=0;flags<8;flags++){
                        int f=flags;
                        record("macro",selected+"/"+pos+"/"+f,r->r.run(names,pos,(f&1)!=0,(f&2)!=0,(f&4)!=0));
                    }
                }
                for(double x:boundary)for(double z:boundary)for(double margin:new double[]{0,1,-1,13.5,Double.NaN,Double.POSITIVE_INFINITY}){
                    Vec3 p=new Vec3(x,-1000,z);
                    membership(names,p,margin,0,false,0);
                    membership(names,p,margin,4,true,0);
                    membership(names,p,margin,3,true,0);
                }
            }
            String collision="KVngle";
            require(collision.hashCode()=="Jungle".hashCode(),"test collision");
            for(String s:List.of("","Other","jungle",collision,"Jungle","Precursor Remnants")){
                for(Vec3 p:points)for(int early=0;early<=2;early++){
                    membership(List.of(s,"Goblin Holdout",s),p,0,0,false,early);
                }
            }
            for(int i=0;i<5;i++){
                int id=i;record("null",String.valueOf(id),r->error(r,id));
            }
            for(boolean alt:new boolean[]{false,true}){
                controls(first,alt);if(second!=null)controls(second,alt);
                for(int mask:new int[]{-1,0,1,2,3,4,5,6,7,8,16,127,128,Integer.MIN_VALUE}){
                    record("default",alt+"/"+mask,r->r.area.test(jungle,east,99,mask,true)+"/"+r.area.box(east,99,mask));
                }
                if(!alt)membership(List.of(""),east,0,0,false,0);
                membership(List.of(),east,0,0,false,0);
            }
            var trace=new Trace(cases,HexFormat.of().formatHex(digest.digest()),macro,exceptions);
            System.out.println(trace+" differences="+changes+" "+byGroup);
            if(changes!=0)throw new AssertionError("Powder region differences "+changes);
            return trace;
        }
    }
    public static Trace compare(Path a,Path b)throws Exception{return new Matrix(a,b).all();}
    public static void main(String[] args)throws Exception{
        Trace t=compare(Path.of(args[0]),Path.of(args[1]));
        System.out.println("PASS "+t.cases()+" Powder region and dispatch comparisons");
    }
}
