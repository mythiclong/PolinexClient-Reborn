import java.io.FileOutputStream;
import java.lang.instrument.*;
import java.security.ProtectionDomain;
import org.objectweb.asm.*;
import static org.objectweb.asm.Opcodes.*;

public class R2017WriteFault {
  public static void premain(String faults, Instrumentation inst) throws Exception {
    inst.addTransformer(new ClassFileTransformer() {
      @Override public byte[] transform(ClassLoader loader, String owner, Class<?> redef, ProtectionDomain domain, byte[] input) {
        if (!"java/io/FileOutputStream".equals(owner)) return null;
        ClassWriter writer = new ClassWriter(ClassWriter.COMPUTE_FRAMES);
        new ClassReader(input).accept(new ClassVisitor(ASM9, writer) {
          @Override public MethodVisitor visitMethod(int access, String name, String desc, String sig, String[] errors) {
            MethodVisitor mv = super.visitMethod(access, name, desc, sig, errors);
            boolean write = name.equals("write") && desc.equals("([B)V");
            boolean close = name.equals("close") && desc.equals("()V");
            if (!(write || close)) return mv;
            String mode = java.util.Arrays.stream(faults.split(",")).filter(s -> s.startsWith(name+"=")).findFirst().orElse("");
            if (mode.isEmpty()) return mv;
            String type = mode.endsWith("=io") ? "java/io/IOException" : "java/lang/AssertionError";
            return new MethodVisitor(ASM9,mv) {
              void inject() {
                Label done = new Label();
                mv.visitVarInsn(ALOAD,0);
                mv.visitFieldInsn(GETFIELD,owner,"path","Ljava/lang/String;");
                mv.visitJumpInsn(IFNULL,done);
                mv.visitVarInsn(ALOAD,0);
                mv.visitFieldInsn(GETFIELD,owner,"path","Ljava/lang/String;");
                mv.visitLdcInsn("HUB.dat");
                mv.visitMethodInsn(INVOKEVIRTUAL,"java/lang/String","endsWith","(Ljava/lang/String;)Z",false);
                mv.visitJumpInsn(IFEQ,done);
                mv.visitTypeInsn(NEW,type);
                mv.visitInsn(DUP);
                mv.visitLdcInsn("r2017-"+name);
                mv.visitMethodInsn(INVOKESPECIAL,type,"<init>",mode.endsWith("=io") ? "(Ljava/lang/String;)V" : "(Ljava/lang/Object;)V",false);
                mv.visitInsn(ATHROW);
                mv.visitLabel(done);
              }
              @Override public void visitCode() { super.visitCode(); if (write) inject(); }
              @Override public void visitInsn(int op) { if (close && op==RETURN) inject(); super.visitInsn(op); }
            };
          }
        },0);
        return writer.toByteArray();
      }
    },true);
    inst.retransformClasses(FileOutputStream.class);
  }
}