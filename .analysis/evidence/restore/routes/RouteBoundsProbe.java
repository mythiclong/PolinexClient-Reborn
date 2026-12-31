import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.net.URL;
import static org.objectweb.asm.Opcodes.*;
import java.net.URLClassLoader;
import java.nio.file.Path;
import java.util.*;
import net.minecraft.world.phys.Vec3;

/** Compare real profile factories and constructor defaults in separate class loaders. */
public final class RouteBoundsProbe {
    static final String PROFILE = "me.octo.client.IIIIlIIllIlIlIlllllIlIIlIllIllllllIlIIllllIlIIIIIllIIlIlIlllIlIlIIIlllIlIlIllIIIllIlI";
    static final String FACTORIES = "me.octo.client.IIlIIlIIlIlIIIIlIllIIIllllIIIIlIlIlIIlIllIIIllIlIIIIlIIlllIlIIIIllllllIIlllIlIlllIIll";
    static final String BOUNDS = "me.octo.client.utils.player.pathfinder.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI$llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll";
    static final String DEFAULTS = "me.octo.client.utils.player.pathfinder.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI$llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll$IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll";
    static final String LOCATION = "me.octo.client.IIIIIIIIlIIIIIlIlllIllllIllllIlIlllIIllIIlllIIIlIIIlllIlIlIlIIlllIIlllIIIIIlIIIlIIllI";
    static final String SIGNATURE = "(Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Lnet/minecraft/world/phys/Vec3;Lme/octo/client/IIIIIIIIlIIIIIlIlllIllllIllllIlIlllIIllIIlllIIIlIIIlllIlIlIlIIlllIIlllIIIIIlIIIlIIllI;Lme/octo/client/IIIIIIIIlIIIIIlIlllIllllIllllIlIlllIIllIIlllIIIlIIIlllIlIlIlIIlllIIlllIIIIIlIIIlIIllI;Ljava/util/List;Ljava/util/List;Ljava/util/List;Lme/octo/client/utils/player/pathfinder/IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI$llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll;ILkotlin/jvm/internal/DefaultConstructorMarker;)V";
    static final String[] GET = {"a","b","c","d","e","f","g","h","i","j","k"};
    static final MethodHandles.Lookup PUBLIC = MethodHandles.publicLookup();

    // The b and c factories need just two stateless geometry methods. Project their
    // real instructions onto an Object receiver so no client singleton is required.
    static final class Context extends URLClassLoader {
        static final String BOXES = "me.octo.client.utils.lIllIIlIlIlIlllllIlIIIIlIIlllllllIlllIllIIIlllIIlIIlIllllllllIlIlIlllIlIIIIllIlIIIllI";
        Context(Path archive) throws Exception {
            super(new URL[]{archive.toUri().toURL()},RouteBoundsProbe.class.getClassLoader());
        }
        protected Class<?> findClass(String name) throws ClassNotFoundException {
            if(!name.equals(BOXES))return super.findClass(name);
            String id=name.replace('.','/');
            try(var stream=findResource(id+".class").openStream()) {
                var src=new org.objectweb.asm.tree.ClassNode();
                new org.objectweb.asm.ClassReader(stream).accept(src,org.objectweb.asm.ClassReader.SKIP_DEBUG);
                var c=new org.objectweb.asm.ClassWriter(org.objectweb.asm.ClassWriter.COMPUTE_MAXS);
                c.visit(src.version,ACC_SUPER|ACC_PUBLIC,id,null,"java/lang/Object",null);
                int kept=0;
                for(var method:src.methods) {
                    if(method.name.equals("a") && (method.desc.equals("(Lnet/minecraft/core/BlockPos;Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/phys/AABB;")
                        || method.desc.equals("(DDDDDD)Lnet/minecraft/world/phys/AABB;"))) {
                        method.accept(c);
                        kept++;
                    }
                }
                if(kept!=2)throw new AssertionError("AABB helpers "+kept);
                String singleton="IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI";
                c.visitField(ACC_PUBLIC|ACC_STATIC,singleton,"L"+id+";",null,null).visitEnd();
                var init=c.visitMethod(ACC_PRIVATE,"<init>","()V",null,null);
                init.visitCode();init.visitVarInsn(ALOAD,0);
                init.visitMethodInsn(INVOKESPECIAL,"java/lang/Object","<init>","()V",false);
                init.visitInsn(RETURN);init.visitMaxs(1,1);init.visitEnd();
                var publish=c.visitMethod(ACC_STATIC,"<clinit>","()V",null,null);
                publish.visitCode();publish.visitTypeInsn(NEW,id);publish.visitInsn(DUP);
                publish.visitMethodInsn(INVOKESPECIAL,id,"<init>","()V",false);
                publish.visitFieldInsn(PUTSTATIC,id,singleton,"L"+id+";");
                publish.visitInsn(RETURN);publish.visitMaxs(2,0);publish.visitEnd();
                c.visitEnd();byte[] bytes=c.toByteArray();
                return defineClass(name,bytes,0,bytes.length);
            } catch(java.io.IOException e){throw new ClassNotFoundException(name,e);}
        }
    }
    static final class Model implements AutoCloseable {
        final URLClassLoader loader;
        final Class<?> profile, bounds, location, factory;
        final Object defaults, explicit, start, destination, catalog;
        final java.lang.invoke.MethodHandle ctor;
        Model(Path jar) throws Throwable {
            loader=new Context(jar);
            profile=load(PROFILE);bounds=load(BOUNDS);location=load(LOCATION);factory=load(FACTORIES);
            Object companion=bounds.getField("IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl").get(null);
            defaults=load(DEFAULTS).getMethod("a").invoke(companion);
            if(defaults!=bounds.getMethod("i").invoke(null))throw new AssertionError("bounds singleton mismatch");
            explicit=bounds.getConstructor(int.class,int.class,int.class,int.class).newInstance(9,-8,7,-6);
            start=location.getField("lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI").get(null);
            destination=location.getField("llIIlIIIlIlIlIIIllIlIlllllllllIllIlIlIIIlIlIllIllIIIllIIlllllIIllIlIIlIllllIlIllIlllI").get(null);
            catalog=factory.getField("IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl").get(null);
            ctor=PUBLIC.findConstructor(profile, MethodType.fromMethodDescriptorString(SIGNATURE,loader));
            if(start==destination || start==null || destination==null || catalog==null) throw new AssertionError("setup");
        }
        Class<?> load(String name) throws Exception {
            Class<?> c=Class.forName(name,true,loader);
            if(c.getClassLoader()!=loader)throw new AssertionError("archive shadowed "+name);
            return c;
        }
        Object get(Object record,int slot) throws Throwable {
            return profile.getMethod(GET[slot]).invoke(record);
        }
        String describe(Object value) throws Exception {
            StringJoiner text=new StringJoiner(",");
            for(String n:List.of("a","b","c","d"))text.add(String.valueOf(bounds.getMethod(n).invoke(value)));
            return (value==defaults?"default":value==explicit?"supplied":"other")+"["+text+"]";
        }
        String factory(int id) throws Throwable {
            Object p=factory.getMethod(GET[id]).invoke(catalog);
            List<Object> result=new ArrayList<>();
            result.add(describe(get(p,10)));
            for(int field=0;field<10;field++) {
                Object value=get(p,field);
                if(field==8)result.add("priority:"+((List<?>)value).size());
                else if(field==7)result.add("waypoints:"+((List<?>)value).size());
                else if(field==5||field==6)result.add(((Enum<?>)value).name());
                else result.add(value);
            }
            return result.toString();
        }
        String check(int mask,int absent) throws Throwable {
            Object[] args={new ArrayList<>(),new ArrayList<>(),new ArrayList<>(),new ArrayList<>(),Vec3.ZERO,
                start,destination,new ArrayList<>(),new ArrayList<>(List.of("priority")),new ArrayList<>(List.of("idle")),
                explicit,mask,null};
            if(absent>=0)args[absent]=null;
            Object record=ctor.invokeWithArguments(args);
            StringBuilder ids=new StringBuilder();
            for(int i=0;i<11;i++){
                Object actual=get(record,i);
                if(actual==null)throw new AssertionError("uninitialized field "+i);
                if(actual==args[i])ids.append('S');
                else if(i==10 && actual==defaults)ids.append('D');
                else if(i>=8&&i<10&&actual==kotlin.collections.CollectionsKt.emptyList())ids.append('E');
                else ids.append('?');
            }
            return ids+" "+describe(get(record,10));
        }
        public void close() throws Exception { loader.close(); }
    }
    interface Attempt { String invoke() throws Throwable; }
    static String result(Attempt fn) throws Throwable {
        try{return fn.invoke();}
        catch(Throwable error){
            while(error instanceof java.lang.reflect.InvocationTargetException && error.getCause()!=null)error=error.getCause();
            if(!(error instanceof NullPointerException))throw error;
            String text=String.valueOf(error.getMessage());
            return "NPE:"+text.substring(text.lastIndexOf("parameter ")+10);
        }
    }
    static final String DEFAULT="default[2147483647,-2147483648,2147483647,-2147483648]";
    static int count,different,missing;
    static void pair(String label,String left,String right) {
        count++;
        if(left.equals(right))return;
        if(label.startsWith("factory")&&right.equals("NPE:bounds"))missing++;
        if(different++<4)System.out.println("difference "+label+" "+left.substring(0,Math.min(120,left.length()))+" vs "+right.substring(0,Math.min(120,right.length())));
    }
    public static void main(String[] args) throws Throwable {
        try(Model a=new Model(Path.of(args[0])); Model b=new Model(Path.of(args[1]))) {
            if(!a.describe(a.defaults).equals(DEFAULT))throw new AssertionError(a.describe(a.defaults));
            for(int i=0;i<9;i++) {
                int id=i;
                String ref=result(()->a.factory(id));
                if(!ref.startsWith("["+DEFAULT))throw new AssertionError("reference factory "+GET[id]+" "+ref);
                pair("factory-"+GET[i],ref,result(()->b.factory(id)));
            }
            for(int bits=0;bits<8;bits++)for(int noise:new int[]{0,255,2048,Integer.MIN_VALUE,0x7ffff8ff})
            for(int nullAt=-1;nullAt<=10;nullAt++) {
                int mask=(bits<<8)|noise;
                int index=nullAt;
                String ref=result(()->a.check(mask,index));
                if(index>=0 && (index<8 || (mask & (1<<index))==0)) {
                    if(!ref.startsWith("NPE:"))throw new AssertionError("missing validation "+mask+" "+index+" "+ref);
                } else {
                    String expected="SSSSSSSS"+((bits&1)==0?"S":"E")+((bits&2)==0?"S":"E")+((bits&4)==0?"S supplied[9,-8,7,-6]":"D "+DEFAULT);
                    if(!ref.equals(expected))throw new AssertionError(mask+" "+index+" "+ref+" vs "+expected);
                }
                pair("constructor-"+mask+"-"+index,ref,result(()->b.check(mask,index)));
            }
            var ctorTypes=new ArrayList<String>();
            for(Model m:List.of(a,b)) {
                List<String> methods=new ArrayList<>();
                for(var ctor:m.load(DEFAULTS).getDeclaredConstructors())methods.add(MethodType.methodType(void.class,ctor.getParameterTypes()).descriptorString());
                Collections.sort(methods);
                ctorTypes.add(methods.toString());
            }
            pair("companion constructors",ctorTypes.get(0),ctorTypes.get(1));
        }
        if(different!=0)throw new AssertionError("differences "+different+"/"+count+" factory bounds failures "+missing+"/9");
        System.out.println("PASS "+count+" route profile checks, all nine factories, optional lists, default identity, explicit bounds and invalid arguments");
    }
}
