import java.lang.reflect.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.Path;
import java.security.MessageDigest;
import java.util.*;
import java.util.jar.JarFile;
import org.objectweb.asm.*;
import org.objectweb.asm.commons.ClassRemapper;
import org.objectweb.asm.commons.Remapper;
import org.objectweb.asm.tree.*;
import static org.objectweb.asm.Opcodes.*;

/** Replay the exact traceback body with observable parent reads and map lookups.
 *  Node construction, world loading, queue mutation and route smoothing are separate tests.
 */
public final class TracebackProbe {
    static final String SOLVER="me/octo/client/utils/player/pathfinder/IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI", NODE=SOLVER+"$llllIllIIlllIllIIlllIllIIIIlIlIIIIIllIIIlIlllIIllIIllllllIlIlllIIIllIlIIlIlIIllIIIIll", GUARD=SOLVER+"$llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll";
    static final String CHAIN="IIIlIIIIIlIllIIllIlIIllIIllIlllIllIIIllIlIlIlIIIIIllIIIIlIlllIIIIIllIIlIIlIllIllIIIll", DESC="(L"+NODE+";)Ljava/util/List;";
    static final class Stop extends RuntimeException {}
    static final class Session {
        int mode, failAt, operations;
        final Stop stop=new Stop();
        final List<String> events=new ArrayList<>();
        void record(String event) {
            events.add(event);
            if (++operations==failAt) throw stop;
            if (operations>10000)throw new AssertionError("Unexpected parent cycle");
        }
    }
    static Session session;
    public static int j(){session.record("mode");return session.mode;}
    public static final class Point {
        final int id;
        final Long parent;
        Point(int id,Long parent){this.id=id;this.parent=parent;}
        public Long h(){session.record("parent:"+id);return parent;}
    }
    public static final class Store extends HashMap<Long,Object> {
        public Object get(Object key){session.record("get:"+key);return super.get(key);}
    }
    static final class Loader extends ClassLoader {
        Loader(){super(TracebackProbe.class.getClassLoader());}
        Class<?> project(Path archive)throws Exception {
            ClassNode c=new ClassNode();
            try(var j=new JarFile(archive.toFile());var stream=j.getInputStream(j.getJarEntry(SOLVER+".class"))){
                new ClassReader(stream).accept(c,ClassReader.SKIP_DEBUG);
            }
            var targets=c.methods.stream().filter(m->m.name.equals("a") && m.desc.equals(DESC)).toList();
            if(targets.size()!=1)throw new AssertionError("traceback method missing");
            var map=c.fields.stream().filter(f->f.name.equals(CHAIN) && f.desc.equals("Ljava/util/HashMap;")).findFirst().orElseThrow();
            ClassWriter cw=new ClassWriter(ClassWriter.COMPUTE_MAXS);
            Remapper rename=new Remapper(ASM9){
                public String map(String owner) {
                    return switch(owner) {
                        case NODE -> "TracebackProbe$Point";
                        case GUARD -> "TracebackProbe";
                        default -> owner;
                    };
                }
            };
            var out=new ClassRemapper(cw,rename);
            out.visit(c.version,ACC_PUBLIC|ACC_SUPER,SOLVER,null,"java/lang/Object",null);
            out.visitField(ACC_PUBLIC|ACC_STATIC,map.name,map.desc,null,null).visitEnd();
            MethodVisitor init=out.visitMethod(ACC_PUBLIC,"<init>","()V",null,null);
            init.visitCode();
            init.visitVarInsn(ALOAD,0);
            init.visitMethodInsn(INVOKESPECIAL,"java/lang/Object","<init>","()V",false);
            init.visitInsn(RETURN);init.visitMaxs(1,1);init.visitEnd();
            targets.getFirst().accept(out);
            out.visitEnd();
            byte[] code=cw.toByteArray();
            return defineClass(SOLVER.replace('/','.'),code,0,code.length);
        }
    }
    record Case(int length,int missingAt,int mode,int failure,boolean nullKey){}
    static final class Run {
        final Object solver;
        final Method method;
        final Field table;
        Run(Path path)throws Exception {
            var type=new Loader().project(path);
            table=type.getField(CHAIN);
            method=type.getDeclaredMethod("a",Point.class);
            method.setAccessible(true);
            solver=type.getConstructor().newInstance();
        }
        String call(Case data)throws Exception{
            session=new Session();
            session.mode=data.mode();
            session.failAt=data.failure();
            var map=new Store();
            ArrayList<Point> points=new ArrayList<>();
            long key=1L<<44;
            for(int i=0;i<data.length();i++){
                Point p=new Point(i,i==0?null:key+i-1);
                points.add(p);
                if(i!=data.missingAt())map.put(key+i,p);
            }
            if(data.nullKey())map.put(null,new Point(-1,Long.MIN_VALUE));
            var initial=new HashMap<>(map);
            table.set(null,map);
            var end=points.isEmpty()?null:points.getLast();
            String value;
            try{
                Object result=method.invoke(solver,end);
                if(!(result instanceof List<?> list))throw new AssertionError("Traceback did not return a list");
                var ids=new ArrayList<Integer>();
                for(Object o:list) {
                    Point p=(Point)o;
                    if(p.id>=0 && p!=points.get(p.id))throw new AssertionError("node copied");
                    ids.add(p.id);
                }
                boolean mutable;
                try { list.add(null);list.removeLast();mutable=true; }
                catch(UnsupportedOperationException expected){mutable=false;}
                value=result.getClass().getName()+":"+ids+":"+mutable;
            }catch(InvocationTargetException wrapped){
                var cause=wrapped.getCause();
                if(cause==session.stop)value="same-failure";
                else if(cause instanceof ClassCastException)value="wrong-list-cast";
                else throw wrapped;
            }
            if(table.get(null)!=map||!new HashMap<>(map).equals(initial))throw new AssertionError("parent map mutated");
            return value+"|"+session.events;
        }
    }
    record Trace(int cases,String sha256){}
    static Trace compare(Path first,Path second)throws Exception{
        Run expected=new Run(first),other=second==null?null:new Run(second);
        var digest=MessageDigest.getInstance("SHA-256");
        List<Case> cases=new ArrayList<>();
        for(int n:new int[]{1,0,2,3,6,32,130,1024}){
            for(int mode:new int[]{0,1,-17})for(boolean nullKey:new boolean[]{false,true})
                cases.add(new Case(n,-1,mode,0,nullKey));
            if(n>0)for(int stop=1;stop<=Math.min(2*n+1,23);stop++)
                cases.add(new Case(n,-1,0,stop,false));
            for(int gap=0;gap<n-1;gap+=Math.max(1,n/11))cases.add(new Case(n,gap,0,0,false));
        }
        for(int n=2;n<=128;n++)cases.add(new Case(n,n-2,0,0,false));
        int bad=0;
        for(var data:cases){
            String current=expected.call(data);
            if(second==null && current.startsWith("wrong-list-cast"))throw new AssertionError("invalid traceback result "+data);
            if(other!=null){
                String test=other.call(data);
                if(!current.equals(test)){
                    if(bad++==0)System.out.println("first "+data+" reference="+current+" actual="+test);
                }
            }
            digest.update((data+"="+current+"\n").getBytes(StandardCharsets.UTF_8));
        }
        Trace trace=new Trace(cases.size(),HexFormat.of().formatHex(digest.digest()));
        if(other!=null)System.out.println("trace "+trace+" differences="+bad);
        if(bad!=0)throw new AssertionError("Traceback mismatches "+bad);
        return trace;
    }
    public static void main(String[] args)throws Exception{
        Trace trace=compare(Path.of(args[0]),Path.of(args[1]));
        System.out.println("PASS "+trace.cases()+" traceback comparisons");
    }
}
