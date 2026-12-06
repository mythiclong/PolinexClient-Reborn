import java.io.*;
import java.nio.file.*;
import java.lang.reflect.*;
import org.objectweb.asm.*;
import java.util.*;
public class R2017CacheResolverProbe implements Opcodes {
  static final String OWNER="me.octo.client.utils.IIllIlllllIlllIIIlIIllIIlllIllllIllIIIIllIIIIIllIIlIlIlllllIlIIIllIlIllllIIIIlllIIIII";
  static final String REGION="me.octo.client.utils.IIllIlllllIlllIIIlIIllIIlllIllllIllIIIIllIIIIIllIIlIlIlllllIlIIIllIlIllllIIIIlllIIIII$llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll";
  private static byte[] isolateRebuiltInit(byte[] data) {
        ClassWriter writer = new ClassWriter(0);
        int[] changed = {0};
        new ClassReader(data).accept(new ClassVisitor(ASM9, writer) {
            public MethodVisitor visitMethod(int access, String name, String desc, String signature, String[] errors) {
                if (name.equals("<clinit>")) {
                    changed[0]++;
                    // Untested registration/load bootstrap is not part of this comparison.
                    MethodVisitor mv = super.visitMethod(access, name, desc, signature, errors);
                    mv.visitCode();
                    mv.visitMethodInsn(INVOKESTATIC, OWNER.replace('.', '/'), "$jnicClinit", "()V", false);
                    mv.visitInsn(RETURN);
                    mv.visitMaxs(0, 0);
                    mv.visitEnd();
                    return null;
                }
                return super.visitMethod(access, name, desc, signature, errors);
            }
        }, 0);
        if (changed[0] != 1) throw new AssertionError("Expected exactly one managed clinit");
        return writer.toByteArray();
    }

  static ClassLoader rebuilt(Path root) {
    return new ClassLoader(R2017CacheResolverProbe.class.getClassLoader()) {
      @Override protected Class<?> loadClass(String name, boolean resolve) throws ClassNotFoundException {
        if (!name.equals(OWNER) && !name.startsWith(OWNER + "$")) return super.loadClass(name, resolve);
        synchronized (getClassLoadingLock(name)) {
          Class<?> type = findLoadedClass(name);
          if (type == null) {
            try {
              byte[] body = Files.readAllBytes(root.resolve(name.replace('.', '/') + ".class"));
              if (name.equals(OWNER)) body = isolateRebuiltInit(body);
              type = defineClass(name, body, 0, body.length);
            } catch (IOException e) { throw new ClassNotFoundException(name, e); }
          }
          if (resolve) resolveClass(type);
          return type;
        }
      }
    };
  }
  public static void main(String[] args) throws Exception {
    Path dir=Path.of(System.getProperty("r2017.fixture")).toAbsolutePath().normalize();
    Path base=dir.resolve("polinex/pathfind-cache");
    Files.createDirectories(dir);
    ClassLoader loader = args.length == 1 ? R2017CacheResolverProbe.class.getClassLoader() : rebuilt(Path.of(args[1]));
    var kind=Class.forName(REGION,true,loader);
    Object region=Boolean.getBoolean("r2017.null") ? null : ((Object[])kind.getMethod("a").invoke(null))[Integer.getInteger("r2017.region",0)];
    String label=region==null ? "(null)" : (String)kind.getMethod("b").invoke(region);
    switch (args[0]) {
      case "missing" -> { }
      case "directory" -> Files.createDirectories(base);
      case "target" -> { Files.createDirectories(base); Files.writeString(base.resolve(label+".dat"),"fixture-old"); }
      case "target-directory" -> Files.createDirectories(base.resolve(label+".dat"));
      case "target-empty" -> { Files.createDirectories(base); Files.createFile(base.resolve(label+".dat")); }
      case "parent-file" -> Files.writeString(base.getParent(),"fixture-parent-collision");
      case "base-file" -> { Files.createDirectories(base.getParent()); Files.writeString(base,"fixture-collision"); }
      default -> throw new IllegalArgumentException(args[0]);
    }
    Class<?> owner = Class.forName(OWNER,true,loader);
    var method=owner.getMethod("a", kind);
    String result;
    try { File file=(File)method.invoke(null,region); result=file==null?"null": normalize(dir,file.toPath()); }
    catch (InvocationTargetException e) {
      var t=e.getCause();
      result="throws:"+t.getClass().getName()+":"+t.getMessage();
      for (Throwable extra : t.getSuppressed()) result += ";suppressed:"+extra.getClass().getName()+":"+extra.getMessage();
    }
    var gate=Class.forName("me.octo.client.utils.llIIlIllllIllllIlIIIlllIllllIlllIlIllIIIIlIlIlllIIIllIIlllIIllllIlllIIIllIlIIIIIIIlll"); var http=Class.forName("me.octo.client.utils.IllIIIIIIIllIlIlIllIlIlllllllIlIIlIllIlIlIIIIlIlIllllIIIIIllIllIIlIIIllllIIlllllIIllI");
    System.out.printf("label=%s gateCalls=%d httpCalls=%d httpArg=%s result=%s%n",label,gate.getField("calls").getInt(null),http.getField("calls").getInt(null),http.getField("arg").get(null),result.replace(dir.toString(),"<fixture>"));
    try(var list=Files.walk(dir)) {
      for(Path p:list.sorted().toList()) if(!p.equals(dir)) {
        System.out.printf("%s %s%n",normalize(dir,p),Files.isDirectory(p)?"dir":Base64.getEncoder().encodeToString(Files.readAllBytes(p)));
      }
    }
  }
  static String normalize(Path root,Path p) {
    Path full=p.toAbsolutePath().normalize();
    if (!full.startsWith(root)) throw new AssertionError("Outside fixture: "+full);
    return root.relativize(full).toString().replace('\\','/');
  }
}
