import java.io.IOException;
import java.lang.classfile.*;
import java.lang.classfile.instruction.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.time.LocalDateTime;
import java.util.*;
import java.util.zip.*;
import javax.tools.*;

/**
 * JDK 25 source launcher for this project's JavaCompile and fast compilation tasks.
 * A nested class can exceed the 255-character limit for a single filename even on
 * long-path-enabled Windows. Compile into ZipFS so javac never truncates a name.
 * Keep ordinary classes in the usual output directory for Loom and other tools.
 */
public final class ArchiveJavac {
    private static boolean compile(Path sources, Path classpath, Path archive, List<String> flags) throws IOException {
        JavaCompiler javac = ToolProvider.getSystemJavaCompiler();
        if (javac == null) throw new IllegalStateException("Use the project JDK to launch ArchiveJavac");
        List<String> files = Files.readAllLines(sources, StandardCharsets.UTF_8);
        List<String> options = new ArrayList<>(flags);
        options.add("-classpath");
        options.add(Files.readString(classpath, StandardCharsets.UTF_8).strip());
        try (var fs = FileSystems.newFileSystem(archive, Map.of("create", "true", "noCompression", "true"));
             var manager = javac.getStandardFileManager(null, Locale.ENGLISH, StandardCharsets.UTF_8)) {
            manager.setLocationFromPaths(StandardLocation.CLASS_OUTPUT, List.of(fs.getPath("/")));
            return javac.getTask(null, manager, null, options, null, manager.getJavaFileObjectsFromStrings(files)).call();
        }
    }

    // The original enum fields are obfuscated independently of the public Enum.name() strings.
    // Keep all field references intact and replace just javac's implicit constructor name.
    private record EnumName(String field, String name) {}

    private static Map<String, List<EnumName>> enumNames(Path table) throws IOException {
        Map<String, List<EnumName>> result = new TreeMap<>();
        for (String row : Files.readAllLines(table, StandardCharsets.UTF_8)) {
            if (row.isBlank() || row.startsWith("#")) continue;
            String[] parts = row.split("\t", -1);
            if (parts.length != 4 || !parts[0].startsWith("me/octo/client/") || parts[2].isEmpty()
                    || parts[3].isEmpty()) throw new IOException("Invalid enum entry " + row);
            var group = result.computeIfAbsent(parts[0], k -> new ArrayList<>());
            if (!parts[1].equals(Integer.toString(group.size())) ||
                    group.stream().anyMatch(e -> e.field().equals(parts[2]) || e.name().equals(parts[3]))) {
                throw new IOException("Enum order or duplicate in " + row);
            }
            group.add(new EnumName(parts[2], parts[3]));
        }
        if (result.isEmpty()) throw new IOException("Empty enum name table " + table);
        return result;
    }

    private static final class EnumInitializer implements CodeTransform {
        final String owner;
        final List<EnumName> constants;
        int next;
        Instruction prev, before;
        boolean ordinalDue, fieldDue;
        String allocated;

        EnumInitializer(String owner, List<EnumName> constants) {
            this.owner = owner;
            this.constants = constants;
        }

        private void require(boolean check) {
            if (!check) throw new IllegalStateException("Unexpected enum constructor at " + owner + " #" + next);
        }

        private boolean isConstant(String type) {
            // A constant with its own method overrides is compiled into an anonymous subclass.
            return type.equals(owner) || (type.startsWith(owner + "$") &&
                    type.substring(owner.length() + 1).matches("[0-9]+"));
        }

        @Override public void accept(CodeBuilder builder, CodeElement element) {
            if (!(element instanceof Instruction insn)) {
                builder.with(element);
                return;
            }
            if (before instanceof NewObjectInstruction allocation &&
                    isConstant(allocation.className().asInternalName()) && prev.opcode() == Opcode.DUP) {
                require(!fieldDue && next < constants.size());
                allocated = allocation.className().asInternalName();
                var value = constants.get(next);
                require(insn instanceof ConstantInstruction load && value.field().equals(load.constantValue()));
                builder.ldc(value.name());
                ordinalDue = true;
                fieldDue = true;
            } else {
                if (ordinalDue) {
                    require(insn instanceof ConstantInstruction number && Integer.valueOf(next).equals(number.constantValue()));
                    ordinalDue = false;
                }
                if (insn instanceof FieldInstruction store && insn.opcode() == Opcode.PUTSTATIC &&
                        store.owner().asInternalName().equals(owner) && store.type().equalsString("L" + owner + ";")
                        && fieldDue) {
                    require(constants.get(next).field().equals(store.name().stringValue()));
                    require(prev instanceof InvokeInstruction init && init.opcode() == Opcode.INVOKESPECIAL &&
                            init.owner().asInternalName().equals(allocated) && init.name().equalsString("<init>") &&
                            init.type().stringValue().startsWith("(Ljava/lang/String;I"));
                    fieldDue = false;
                    next++;
                }
                builder.with(element);
            }
            before = prev;
            prev = insn;
        }

        byte[] restore(byte[] code) {
            ClassFile file = ClassFile.of();
            var model = file.parse(code);
            require(model.thisClass().asInternalName().equals(owner) &&
                    model.superclass().orElseThrow().asInternalName().equals("java/lang/Enum"));
            require(model.fields().stream().filter(f -> (f.flags().flagsMask() & ClassFile.ACC_ENUM) != 0)
                    .map(f -> f.fieldName().stringValue()).toList().equals(constants.stream().map(EnumName::field).toList()));
            var output = file.transformClass(model, ClassTransform.transformingMethodBodies(
                    m -> m.methodName().equalsString("<clinit>"), this));
            require(!fieldDue && !ordinalDue && next == constants.size());
            return output;
        }
    }

    // javac adds values() and valueOf(String) to each source enum. In this distribution
    // their public counterparts have other names. Keeping the standard methods also
    // changes Class.getEnumConstants() and the original lookup methods' exception paths.
    private record EnumApi(String copy, String lookup) {
        static Map<String, EnumApi> read(Path table) throws IOException {
            Map<String, EnumApi> result = new TreeMap<>();
            for (String row : Files.readAllLines(table, StandardCharsets.UTF_8)) {
                if (row.isBlank() || row.startsWith("#")) continue;
                String[] parts = row.split("\t", -1);
                if (parts.length != 3 || !parts[0].startsWith("me/octo/client/") ||
                        parts[1].isBlank() || parts[2].isBlank() ||
                        result.putIfAbsent(parts[0], new EnumApi(parts[1], parts[2])) != null)
                    throw new IOException("Invalid enum API entry " + row);
            }
            if (result.isEmpty()) throw new IOException("Empty enum API table " + table);
            return result;
        }

        static boolean generated(String owner, String name, String descriptor) {
            return name.equals("values") && descriptor.equals("()[L" + owner + ";")
                    || name.equals("valueOf") && descriptor.equals("(Ljava/lang/String;)L" + owner + ";");
        }

        private static boolean references(Map<String, EnumApi> map, java.lang.classfile.constantpool.MemberRefEntry ref) {
            if (!ref.name().equalsString("values") && !ref.name().equalsString("valueOf")) return false;
            String owner = ref.owner().asInternalName();
            return map.containsKey(owner) && generated(owner, ref.name().stringValue(), ref.type().stringValue());
        }

        private static void requireMethod(ClassModel model, String name, String descriptor) {
            if (model.methods().stream().noneMatch(m -> m.methodName().equalsString(name)
                    && m.methodType().equalsString(descriptor) && (m.flags().flagsMask() & ClassFile.ACC_STATIC) != 0))
                throw new IllegalStateException("Missing enum method " + model.thisClass().asInternalName()
                        + "." + name + descriptor);
        }

        static byte[] restore(Map<String, EnumApi> map, String owner, byte[] bytes) {
            var cf = ClassFile.of();
            var model = cf.parse(bytes);
            EnumApi api = map.get(owner);
            boolean uses = false;
            for (var entry : model.constantPool()) {
                if (entry instanceof java.lang.classfile.constantpool.MethodRefEntry ref && references(map, ref)) uses = true;
                if (entry instanceof java.lang.classfile.constantpool.MethodHandleEntry handle && references(map, handle.reference()))
                    throw new IllegalStateException("Unmapped enum method reference in " + owner);
            }
            if (api == null && !uses) return bytes;
            if (api != null) {
                String list = "()[L" + owner + ";";
                String parse = "(Ljava/lang/String;)L" + owner + ";";
                requireMethod(model, api.copy(), list);
                requireMethod(model, api.lookup(), parse);
                requireMethod(model, "values", list);
                requireMethod(model, "valueOf", parse);
                requireMethod(model, "$values", list);
            }
            ClassTransform remove = ClassTransform.dropping(element -> api != null &&
                    element instanceof MethodModel m && generated(owner,
                    m.methodName().stringValue(), m.methodType().stringValue()));
            if (!uses) return cf.transformClass(model, remove);
            CodeTransform rebind = (builder, element) -> {
                if (element instanceof InvokeInstruction call && call.opcode() == Opcode.INVOKESTATIC
                        && references(map, call.method())) {
                    String target = call.owner().asInternalName();
                    var methods = map.get(target);
                    // The private array builders construct fresh arrays directly. Invoking
                    // the public clone from within the same enum could read an unset field.
                    String name = call.name().equalsString("valueOf") ? methods.lookup() :
                            owner.equals(target) ? "$values" : methods.copy();
                    builder.invokestatic(call.owner().asSymbol(), name, call.typeSymbol());
                } else {
                    builder.with(element);
                }
            };
            return cf.transformClass(model, remove.andThen(ClassTransform.transformingMethodBodies(rebind)));
        }
    }

    private static void publish(Path archive, Path destination, Path overflow) throws IOException {
        int ordinary = 0, oversized = 0, fixedEnums = 0, fixedNames = 0;
        Path launcher = Path.of(System.getProperty("jdk.launcher.sourcefile"));
        var names = enumNames(launcher.resolveSibling("enum-names.tsv"));
        var api = EnumApi.read(launcher.resolveSibling("enum-api.tsv"));
        try (ZipFile compiled = new ZipFile(archive.toFile());
             var extra = new ZipOutputStream(Files.newOutputStream(overflow))) {
            for (var entry : compiled.stream().filter(e -> !e.isDirectory())
                    .sorted(Comparator.comparing(ZipEntry::getName)).toList()) {
                String name = entry.getName();
                Path target = destination.resolve(name).normalize();
                if (!target.startsWith(destination) || !name.endsWith(".class")) {
                    throw new IOException("Unexpected compiler output: " + name);
                }
                String owner = name.substring(0, name.length() - ".class".length());
                var constants = names.get(owner);
                try (var source = compiled.getInputStream(entry)) {
                    byte[] bytes = source.readAllBytes();
                    if (constants != null) {
                        bytes = new EnumInitializer(owner, constants).restore(bytes);
                        fixedEnums++;
                        fixedNames += constants.size();
                    }
                    bytes = EnumApi.restore(api, owner, bytes);
                    if (target.getFileName().toString().length() > 255) {
                        var item = new ZipEntry(name);
                        item.setTimeLocal(LocalDateTime.of(1980, 2, 1, 0, 0));
                        extra.putNextEntry(item);
                        extra.write(bytes);
                        extra.closeEntry();
                        oversized++;
                    } else {
                        Files.createDirectories(target.getParent());
                        Files.write(target, bytes, StandardOpenOption.CREATE_NEW);
                        ordinary++;
                    }
                }
            }
        }
        System.out.printf("Restored %d enum names in %d classes%n", fixedNames, fixedEnums);
        System.out.printf("javac wrote %d classes, %d with long filenames in %s%n", ordinary + oversized, oversized, overflow);
    }

    public static void main(String[] args) throws IOException {
        if (args.length < 4) throw new IllegalArgumentException("Expected source list, classpath file, class directory, overflow JAR and compiler flags");
        Path output = Path.of(args[2]).toAbsolutePath().normalize();
        Path overflow = Path.of(args[3]).toAbsolutePath().normalize();
        if (!overflow.toString().endsWith(".jar") || output.getParent() == null
                || output.equals(Path.of("").toAbsolutePath()) || Files.isSymbolicLink(output)) {
            throw new IllegalArgumentException("Expected a dedicated class output directory and overflow JAR");
        }
        Files.createDirectories(output);
        Files.createDirectories(overflow.getParent());
        // Only generated classes in this compile task's dedicated output are disposable.
        try (var paths = Files.walk(output)) {
            for (var file : paths.filter(p -> p.toString().endsWith(".class"))
                    .filter(p -> Files.isRegularFile(p, LinkOption.NOFOLLOW_LINKS)).toList()) {
                Files.delete(file);
            }
        }
        Files.deleteIfExists(overflow);

        Path staging = Files.createTempDirectory(overflow.getParent(), "javac-");
        Path archive = staging.resolve("classes.jar");
        boolean ok;
        try {
            ok = compile(Path.of(args[0]), Path.of(args[1]), archive, Arrays.asList(args).subList(4, args.length));
            if (ok) publish(archive, output, overflow);
        } finally {
            Files.deleteIfExists(archive);
            Files.delete(staging);
        }
        if (!ok) System.exit(1);
    }
}
