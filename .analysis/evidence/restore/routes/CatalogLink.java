import java.lang.classfile.*;
import java.lang.reflect.*;
import java.lang.invoke.*;
import java.nio.file.*;
import java.util.*;
import java.util.jar.JarFile;
import java.io.File;
import java.security.MessageDigest;
import java.util.concurrent.TimeUnit;

public final class CatalogLink {
    static final String OWNER = "me.octo.client.Polinex";
    static final String ENTRY = "me/octo/client/Polinex.class";
    static final String INSTANCE = "IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl";
    static final String DISPLAY = "IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl";
    static final String TYPE = OWNER + "$llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll";
    static final String ROW = "me.octo.client.IlIllllllIlIlIllIlIIlllIIlIIIIllIllIIlIIIIlIIlIlIlllIIlIIllllIIIlIlIIlIIIlllIllIIlIIl";

    // A duplicate native declaration prevents even defineClass in the supplied sample.
    // The overlay is confined to one reference process and never enters the mod.
    static void unique(Path source, Path out) throws Exception {
        try (var file = new JarFile(source.toFile())) {
            var cf = ClassFile.of();
            var raw = file.getInputStream(file.getJarEntry(ENTRY)).readAllBytes();
            var model = cf.parse(raw);
            var seen = new HashSet<String>();
            var removed = new ArrayList<String>();
            byte[] normalized = cf.transformClass(model, (builder, element) -> {
                if (element instanceof MethodModel m) {
                    String k = m.methodName().stringValue() + m.methodType().stringValue();
                    if (!seen.add(k)) {
                        if (!m.flags().has(AccessFlag.NATIVE) || m.code().isPresent()
                            || !(k.equals("$jnicLoader()V") || k.equals("$jnicClinit()V")))
                            throw new IllegalStateException("Unexpected duplicate " + k);
                        removed.add(k);
                        return;
                    }
                }
                builder.with(element);
            });
            if (removed.size()!=2 || new HashSet<>(removed).size()!=2) throw new AssertionError(removed);
            ClassModel parsed = cf.parse(normalized);
            for (MethodModel m : model.methods()) {
                if (m.code().isEmpty()) continue;
                MethodModel check = parsed.methods().stream().filter(c ->
                    c.methodName().equalsString(m.methodName().stringValue()) &&
                    c.methodType().equalsString(m.methodType().stringValue())).findFirst().orElseThrow();
                var oldCode=m.findAttribute(Attributes.code()).orElseThrow();
                var newCode=check.findAttribute(Attributes.code()).orElseThrow();
                if (!Arrays.equals(oldCode.codeArray(),newCode.codeArray()) ||
                    !oldCode.exceptionHandlers().isEmpty() || !newCode.exceptionHandlers().isEmpty())
                    throw new AssertionError("modified Code "+m.methodName());
            }
            Path target=out.resolve(ENTRY);
            Files.createDirectories(target.getParent());
            Files.write(target,normalized,StandardOpenOption.CREATE_NEW);
            System.out.println("No changed Code. Removed duplicate native declarations only "+removed);
        }
    }

    static List<String> child(Path root, String tag, List<Path> classpath) throws Exception {
        Path dir=Files.createDirectory(root.resolve(tag));
        String cp=String.join(File.pathSeparator,classpath.stream().map(p->p.toAbsolutePath().toString()).toList());
        var java=Path.of(System.getProperty("java.home"),"bin","java").toString();
        var builder=new ProcessBuilder(java, "-Xmx208m", "-XX:ActiveProcessorCount=1", "-XX:-UsePerfData",
            "-Duser.home=.", "-Djava.io.tmpdir=.", "-Dfile.encoding=UTF-8", "-Dstdout.encoding=UTF-8",
            "-Dhttp.proxyHost=127.0.0.1","-Dhttp.proxyPort=1","-Dhttps.proxyHost=127.0.0.1","-Dhttps.proxyPort=1",
            "--enable-native-access=ALL-UNNAMED","-cp",cp,CatalogLink.class.getName(),tag);
        for(String k:List.of("JAVA_TOOL_OPTIONS","JDK_JAVA_OPTIONS","_JAVA_OPTIONS","CLASSPATH"))
            builder.environment().remove(k);
        for(String k:List.of("TMP","TEMP","TMPDIR")) builder.environment().put(k,dir.toString());
        var log=dir.resolve("observed.txt");
        var err=dir.resolve("errors.txt");
        Process proc=builder.directory(dir.toFile()).redirectOutput(log.toFile()).redirectError(err.toFile()).start();
        if (!proc.waitFor(30,TimeUnit.SECONDS)) {
            proc.destroyForcibly().waitFor();
            throw new AssertionError("timeout "+tag);
        }
        var rows=Files.readAllLines(log);
        System.out.println(tag+" exit="+proc.exitValue()+" "+rows);
        if (proc.exitValue()!=0 || Files.size(err)!=0 || rows.isEmpty() || !rows.getLast().startsWith("PASS "))
            throw new AssertionError(tag+" "+Files.readString(err));
        return rows;
    }

    static String sha(Path path) throws Exception {
        return HexFormat.of().formatHex(MessageDigest.getInstance("SHA-256").digest(Files.readAllBytes(path)));
    }

    static void compare(Path original, Path rebuilt) throws Exception {
        Path root=Path.of("").toAbsolutePath();
        Path full=original.resolveSibling("cracked.jar");
        if(!sha(original).equals("2b32bb78447d3a5fd35a6d5ec3f8ea340d8ac489a232ac5b05d38fdf351f1230")
            ||!sha(full).equals("d85398cfd774781e888a3f36cfbfa87a4cf04235f8459bb6a00437a5d3c48a26"))
            throw new IllegalArgumentException("Unexpected reference input");
        Path overlay=root.resolve("reference-declarations");
        unique(original,overlay);
        Path resources=Files.createDirectories(root.resolve("fixtures/assets/polinex"));
        Files.writeString(resources.resolve("r2127-fixture.txt"),"catalog probe",StandardOpenOption.CREATE_NEW);
        Path classes=Path.of(CatalogLink.class.getProtectionDomain().getCodeSource().getLocation().toURI());
        var oldPath=new ArrayList<>(List.of(classes,root.resolve("fixtures"),overlay,original));
        var newPath=new ArrayList<>(List.of(classes,root.resolve("fixtures"),rebuilt));
        for(String k:System.getProperty("java.class.path").split(java.util.regex.Pattern.quote(File.pathSeparator))) {
            var entry=Path.of(k);
            if (Files.isDirectory(entry) || entry.endsWith("polinex-deps.jar")) continue;
            if (entry.equals(original) || entry.equals(rebuilt) || entry.equals(full)) throw new AssertionError("mixed classpath");
            oldPath.add(entry);
            newPath.add(entry);
        }
        oldPath.add(full);
        var before=child(root,"reference",oldPath);
        var after=child(root,"managed",newPath);
        if(!before.equals(after)) throw new AssertionError("catalog API mismatch");
        System.out.println("PASS catalog list, static receiver, resource and identifier bridges in separate JVMs");
    }

    public static void main(String[] args) throws Throwable {
        if(args.length==2) {
            compare(Path.of(args[0]),Path.of(args[1]));
            return;
        }
        if(args.length!=1 || !Set.of("reference","managed").contains(args[0])) throw new IllegalArgumentException();
        if ("managed".equals(args[0]) && CatalogLink.class.getClassLoader().getResource("dev/jnic/PdfVaZ/JNICLoader.class")!=null)
            throw new AssertionError("managed test must not have a JNIC implementation");
        Class<?> owner=Class.forName(OWNER, false, CatalogLink.class.getClassLoader());
        System.out.println("defined");
        var lookup=MethodHandles.publicLookup();
        Class<?> companion=Class.forName(TYPE,false,owner.getClassLoader());
        var apiRead=lookup.findStatic(owner,"i",MethodType.methodType(List.class));
        var apiWrite=lookup.findStatic(owner,"a",MethodType.methodType(void.class,List.class));
        var companionRead=lookup.findVirtual(companion,"a",MethodType.methodType(List.class));
        var companionWrite=lookup.findVirtual(companion,"a",MethodType.methodType(void.class,List.class));
        var rawRead=lookup.findStatic(owner,"j",MethodType.methodType(List.class));
        var rawWrite=lookup.findStatic(owner,"b",MethodType.methodType(void.class,List.class));
        Object singleton=lookup.findStaticGetter(owner,INSTANCE,companion).invoke();
        System.out.println("companion present "+(singleton!=null));
        if (singleton==null) throw new IllegalStateException("uninitialized companion");
        var readName=lookup.findStaticGetter(owner,DISPLAY,String.class);
        String name=(String) readName.invoke();
        if(!"Polinex".equals(name) || name=="Polinex") throw new AssertionError("incorrect name identity");
        for(String key:List.of("a","b")) {
            var f=owner.getDeclaredField(key);
            f.setAccessible(true);
            if(f.get(null)!=null) throw new AssertionError("unexpected table "+key);
        }
        var resource=lookup.findStatic(owner,"b",MethodType.methodType(String.class,String.class));
        var identifier=lookup.findStatic(owner,"a",MethodType.methodType(
            Class.forName("net.minecraft.resources.Identifier",false,owner.getClassLoader()),String.class));
        if(!"polinex:walk/check".equals(identifier.invoke("walk/check").toString()))
            throw new AssertionError("identifier");
        for(String path:List.of("r2127-fixture.txt","/assets/polinex/r2127-fixture.txt"))
            if(!"catalog probe".equals(resource.invoke(path))) throw new AssertionError("resource "+path);
        for(var entry:List.of(identifier,resource)) {
            try {
                Object ignored=entry.invoke((String)null);
                throw new AssertionError("missing parameter check");
            } catch(NullPointerException expected) {
                if(!expected.getMessage().contains("path")) throw expected;
                System.out.println("checked null path");
            }
        }
        Object row=lookup.findConstructor(Class.forName(ROW),MethodType.methodType(void.class,
            String.class,String.class,String.class,int.class,boolean.class,String.class,int.class,long.class,
            Long.class,Integer.class)).invoke("test-1","Fixture","WALK",1,false,"local",0,33L,null,null);
        List<Object> mutable=new ArrayList<>();
        List<Object> trap=new AbstractList<>() {
            @Override public Object get(int i){throw new AssertionError("read row");}
            @Override public int size(){throw new AssertionError("read size");}
        };
        var reads=List.of(apiRead,companionRead.bindTo(singleton),rawRead);
        var writes=List.of(apiWrite,companionWrite.bindTo(singleton),rawWrite);
        List<?> initial=(List<?>)rawRead.invoke();
        if(initial!=null) throw new AssertionError("initial state");
        System.out.println("initial null "+(initial==null));
        int total=0;
        try {
            for (var write:writes) for (List<?> input:Arrays.asList(null,mutable,List.of(row),trap,Collections.emptyList(),null)) {
                write.invoke(input);
                for (var read:reads) {
                    List<?> result=(List<?>)read.invoke();
                    if (result!=input) throw new AssertionError("identity "+total);
                    total++;
                }
                if (input==mutable) {
                    mutable.add(row);
                    for (var read:reads) {
                        List<?> result=(List<?>)read.invoke();
                        if(result!=mutable || result.get(0)!=row) throw new AssertionError("live mutation");
                        total++;
                    }
                    mutable.clear();
                }
            }
        } finally {
            rawWrite.invoke(initial);
        }
        for (var read:reads) if (read.invoke()!=initial) throw new AssertionError("restore");
        if(total!=63) throw new AssertionError("coverage");
        // Observe the registered initializer a second time without calling the game entry point.
        var init=owner.getDeclaredMethod("$jnicClinit");
        init.setAccessible(true);
        try {
            apiWrite.invoke(mutable);
            init.invoke(null);
            Object next=lookup.findStaticGetter(owner,INSTANCE,companion).invoke();
            String nextName=(String)readName.invoke();
            if(next==null || next==singleton || nextName==name || !name.equals(nextName)
                || rawRead.invoke()!=mutable || apiRead.invoke()!=mutable || companionRead.invoke(next)!=mutable)
                throw new AssertionError("reinitialization");
        } finally {
            rawWrite.invoke(initial);
        }
        System.out.println("PASS identity and mutation "+total+", restored 3 reads, resource and name, reinitialization");
    }
}
