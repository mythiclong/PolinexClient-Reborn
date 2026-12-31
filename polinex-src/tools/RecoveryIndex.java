import java.io.*;
import java.lang.classfile.*;
import java.lang.classfile.attribute.CodeAttribute;
import java.lang.classfile.instruction.*;
import java.lang.constant.DirectMethodHandleDesc;
import java.lang.reflect.AccessFlag;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.security.*;
import java.util.*;
import java.util.zip.*;

/**
 * JDK 25. Emits an instruction index without loading any input class.
 * Usage: java RecoveryIndex.java input.jar NEW_DIRECTORY [internal/package/]
 * The two numeric columns in edges refer to symbols in the same index.
 * No strings from ldc, annotation arguments or class payloads are exported.
 */
public final class RecoveryIndex implements AutoCloseable {
    private final ClassFile cf = ClassFile.of();
    private final Map<Symbol, Integer> symbols = new LinkedHashMap<>();
    private final Set<String> classes = new HashSet<>();
    private final BufferedWriter declarations, edges, branches, handlers, annotations;
    private final Path directory;
    private int methods, calls, fields, handles;

    record Symbol(String owner, String name, String descriptor) {}
    int id(String owner, String name, String descriptor) {
        return symbols.computeIfAbsent(new Symbol(owner, name, descriptor), key -> symbols.size());
    }
    int type(String owner) { return id(owner, "", ""); }

    static BufferedWriter open(Path folder, String name, String columns) throws IOException {
        var file = Files.newBufferedWriter(folder.resolve(name + ".tsv"), StandardCharsets.UTF_8, StandardOpenOption.CREATE_NEW);
        file.write(columns);
        file.write('\n');
        return file;
    }
    static void row(BufferedWriter file, Object... values) throws IOException {
        for (int i = 0; i < values.length; i++) {
            if (i != 0) file.write('\t');
            String s = String.valueOf(values[i]);
            if (s.indexOf('\t') >= 0 || s.indexOf('\n') >= 0 || s.indexOf('\r') >= 0) {
                throw new IOException("TSV delimiter in symbol");
            }
            file.write(s);
        }
        file.write('\n');
    }
    static MessageDigest digest() {
        try { return MessageDigest.getInstance("SHA-256"); }
        catch (NoSuchAlgorithmException e) { throw new AssertionError(e); }
    }
    static String hex(byte[] bytes) { return HexFormat.of().formatHex(bytes); }
    static String fileHash(Path file) throws IOException {
        MessageDigest h = digest();
        try (InputStream in = new DigestInputStream(Files.newInputStream(file), h)) {
            in.transferTo(OutputStream.nullOutputStream());
        }
        return hex(h.digest());
    }
    RecoveryIndex(Path directory) throws IOException {
        this.directory = Files.createDirectory(directory);
        declarations = open(directory,"declarations","id\tkind\tflags\tinstructions\tbytes\thandlers\tshape\tbody_sha256");
        edges = open(directory,"edges","source\tbci\toperation\ttarget");
        branches = open(directory,"branches","source\tbci\toperation\tcase\ttarget_bci");
        handlers = open(directory,"handlers","source\tstart\tend\thandler\tcatch_type");
        annotations = open(directory,"annotations","source\tvisibility\tdescriptor");
    }
    @Override public void close() throws IOException {
        try (declarations; edges; branches; handlers; annotations;
             var table = open(directory,"symbols","id\towner\tname\tdescriptor")) {
            for (var entry : symbols.entrySet()) {
                Symbol key = entry.getKey();
                row(table, entry.getValue(), key.owner(), key.name(), key.descriptor());
            }
        }
    }
    void annotations(int source, AttributedElement element) throws IOException {
        var visible = element.findAttribute(Attributes.runtimeVisibleAnnotations());
        if (visible.isPresent()) for (var a : visible.get().annotations())
            row(annotations, source, "visible", a.className().stringValue());
        var invisible = element.findAttribute(Attributes.runtimeInvisibleAnnotations());
        if (invisible.isPresent()) for (var a : invisible.get().annotations())
            row(annotations, source, "invisible", a.className().stringValue());
    }
    void handle(int caller, int bci, String kind, DirectMethodHandleDesc h) throws IOException {
        String descriptor = h.owner().descriptorString();
        String owner = descriptor.startsWith("L") ? descriptor.substring(1,descriptor.length()-1) : descriptor;
        row(edges, caller, bci, kind + "_" + h.kind(), id(owner, h.methodName(), h.lookupDescriptor()));
        handles++;
    }
    void recordSwitch(CodeAttribute code, int source, int bci, Opcode op, Label other,
                      List<SwitchCase> cases) throws IOException {
        row(branches, source, bci, op, "default", code.labelToBci(other));
        for (var c : cases) row(branches, source, bci, op, c.caseValue(), code.labelToBci(c.target()));
    }
    void method(String owner, MethodModel m) throws IOException {
        int caller = id(owner,m.methodName().stringValue(),m.methodType().stringValue());
        methods++;
        int flags = m.flags().flagsMask();
        annotations(caller,m);
        if (m.code().isEmpty()) {
            String kind = m.flags().has(AccessFlag.NATIVE) ? "native"
                        : m.flags().has(AccessFlag.ABSTRACT) ? "abstract" : "missing-code";
            row(declarations, caller, kind, flags, 0, 0, 0, "", "");
            return;
        }
        CodeAttribute code = (CodeAttribute)m.code().get();
        int bci = 0, count = 0;
        StringJoiner prefix = new StringJoiner(" ");
        for (var element : code) {
            if (!(element instanceof Instruction ins)) continue;
            Opcode op = ins.opcode();
            if (++count <= 4) prefix.add(op.name());
            if (ins instanceof InvokeInstruction call) {
                row(edges, caller, bci, op, id(call.owner().asInternalName(),call.name().stringValue(),call.type().stringValue()));
                calls++;
            } else if (ins instanceof FieldInstruction f) {
                row(edges, caller, bci, op, id(f.owner().asInternalName(),f.name().stringValue(),f.type().stringValue()));
                fields++;
            } else if (ins instanceof InvokeDynamicInstruction dyn) {
                var bootstrap = dyn.bootstrapMethod();
                handle(caller, bci, "BOOTSTRAP", bootstrap);
                boolean lambda = bootstrap.owner().descriptorString().equals("Ljava/lang/invoke/LambdaMetafactory;")
                        && Set.of("metafactory","altMetafactory").contains(bootstrap.methodName());
                int index = 0;
                for (var arg : dyn.bootstrapArgs()) {
                    if (arg instanceof DirectMethodHandleDesc h)
                        handle(caller, bci, lambda && index == 1 ? "LAMBDA" : "ARG_HANDLE", h);
                    index++;
                }
            } else if (ins instanceof ConstantInstruction c && c.constantValue() instanceof DirectMethodHandleDesc h) {
                handle(caller, bci, "LDC_HANDLE", h);
            } else if (ins instanceof NewObjectInstruction n) {
                row(edges, caller, bci, op, type(n.className().asInternalName()));
            } else if (ins instanceof TypeCheckInstruction check) {
                row(edges, caller, bci, op, type(check.type().asInternalName()));
            } else if (ins instanceof BranchInstruction branch) {
                row(branches, caller, bci, op, "", code.labelToBci(branch.target()));
            } else if (ins instanceof LookupSwitchInstruction sw) {
                recordSwitch(code, caller, bci, op, sw.defaultTarget(), sw.cases());
            } else if (ins instanceof TableSwitchInstruction sw) {
                recordSwitch(code, caller, bci, op, sw.defaultTarget(), sw.cases());
            }
            bci += ins.sizeInBytes();
        }
        if (bci != code.codeLength()) throw new IOException("Instruction length mismatch for " + owner);
        for (ExceptionCatch e : code.exceptionHandlers()) {
            row(handlers,caller,code.labelToBci(e.tryStart()),code.labelToBci(e.tryEnd()),code.labelToBci(e.handler()),
                e.catchType().isPresent() ? e.catchType().get().asInternalName() : "*");
        }
        row(declarations, caller, "code", flags, count, bci, code.exceptionHandlers().size(),
            count <= 4 ? prefix.toString() : "", hex(digest().digest(code.codeArray())));
    }
    void read(String file, byte[] bytes) throws IOException {
        ClassModel model = cf.parse(bytes);
        String owner = model.thisClass().asInternalName();
        if (!file.equals(owner + ".class") || !classes.add(owner)) throw new IOException("Invalid or duplicate entry " + file);
        int source = type(owner);
        row(declarations, source, "class", model.flags().flagsMask(), 0, bytes.length, 0, "", hex(digest().digest(bytes)));
        annotations(source,model);
        if (model.superclass().isPresent()) row(edges, source, -1, "EXTENDS", type(model.superclass().get().asInternalName()));
        for (var it : model.interfaces()) row(edges, source, -1, "IMPLEMENTS", type(it.asInternalName()));
        for (var f : model.fields()) {
            int field = id(owner,f.fieldName().stringValue(),f.fieldType().stringValue());
            row(declarations, field, "field", f.flags().flagsMask(), 0, 0, 0, "", "");
            annotations(field,f);
        }
        for (var m : model.methods()) method(owner,m);
    }
    public static void main(String[] args) throws Exception {
        if (args.length < 2 || args.length > 3) throw new IllegalArgumentException("input.jar NEW_DIRECTORY [package/]");
        Path input = Path.of(args[0]), directory = Path.of(args[1]);
        String prefix = args.length == 3 ? args[2] : "me/octo/client/";
        String fingerprint = fileHash(input);
        RecoveryIndex index = new RecoveryIndex(directory);
        try (index; ZipFile jar = new ZipFile(input.toFile())) {
            for (var entry : jar.stream().filter(e -> e.getName().startsWith(prefix) && e.getName().endsWith(".class"))
                    .sorted(Comparator.comparing(ZipEntry::getName)).toList()) {
                try (var bytes = jar.getInputStream(entry)) { index.read(entry.getName(),bytes.readAllBytes()); }
            }
        }
        if (index.classes.isEmpty() || !fileHash(input).equals(fingerprint)) throw new IOException("Empty or changed input");
        try (var info = open(directory,"index","jar_sha256\tclasses\tmethods\tcalls\tfield_operations\thandles")) {
            row(info, fingerprint,index.classes.size(),index.methods,index.calls,index.fields,index.handles);
        }
        System.out.printf("Indexed %d classes, %d declarations of methods, %d invokes, %d field operations, %d handles%n",
            index.classes.size(),index.methods,index.calls,index.fields,index.handles);
    }
}
