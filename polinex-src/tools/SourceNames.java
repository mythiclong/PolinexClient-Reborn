import com.sun.source.tree.*;
import com.sun.source.util.*;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.*;
import java.util.regex.*;
import javax.lang.model.SourceVersion;
import javax.lang.model.element.*;
import javax.lang.model.type.*;
import javax.lang.model.util.*;
import javax.tools.*;

/**
 * Apply the class, method, field and method parameter subset of Tiny v2 using javac's attributed trees.
 * One source per mapped top-level class. No edits to strings or comments. The reverse
 * transform restores the runtime namespace before packaging the readable sources.
 */
public final class SourceNames {
    record Member(String owner, String name, String descriptor) {}
    record Parameter(Member method, int slot) {}
    record Rename(String before, String after) {}
    record Edit(int end, String replacement) {}
    final Map<String,String> classes = new LinkedHashMap<>();
    final Map<Member,String> members = new LinkedHashMap<>();
    final Map<Parameter,Rename> parameters = new LinkedHashMap<>();
    final Set<Parameter> resolvedParameters = new HashSet<>();
    final Set<String> resolvedTypes = new HashSet<>();
    final Set<Member> resolvedMembers = new HashSet<>();
    final Map<Path,String> output = new TreeMap<>();

    static String simple(String internal) {
        return internal.substring(internal.lastIndexOf('/') + 1);
    }
    static String binaryName(String path) {
        if (path.contains(".") || path.startsWith("/") || path.contains("\\") || path.contains("//")
                || path.endsWith("/") || !SourceVersion.isName(path.replace('/','.')))
            throw new IllegalArgumentException("Invalid binary name " + path);
        return path;
    }
    static String descriptor(String value, Map<String,String> names) {
        return Pattern.compile("L([^;]+);").matcher(value).replaceAll(m ->
            Matcher.quoteReplacement("L" + names.getOrDefault(m.group(1),m.group(1)) + ";"));
    }
    SourceNames(Path mapping, boolean reverse) throws IOException {
        List<String> lines = Files.readAllLines(mapping, StandardCharsets.UTF_8);
        if (lines.isEmpty() || !lines.getFirst().matches("tiny\\t2\\t0\\t[^\\t]+\\t[^\\t]+"))
            throw new IOException("Expected Tiny v2 with two namespaces");
        var forward = new LinkedHashMap<String,String>();
        var names = new LinkedHashMap<Member,String>();
        var arguments = new LinkedHashMap<Member,Map<Integer,Rename>>();
        String owner = null;
        Member method = null;
        for (String line : lines.subList(1,lines.size())) {
            if (line.isBlank()) continue;
            String[] c = line.split("\t",-1);
            if (c.length == 3 && c[0].equals("c")) {
                method = null;
                owner = binaryName(c[1]);
                if (forward.putIfAbsent(owner,binaryName(c[2])) != null)
                    throw new IOException("Duplicate class " + owner);
            } else if (owner != null && c.length == 5 && c[0].isEmpty() && (c[1].equals("m") || c[1].equals("f"))
                    && c[1].equals("m") == c[2].startsWith("(") && SourceVersion.isIdentifier(c[3])
                    && SourceVersion.isIdentifier(c[4]) && !SourceVersion.isKeyword(c[4])) {
                Member key = new Member(owner,c[3],c[2]);
                method = c[1].equals("m") ? key : null;
                if (names.putIfAbsent(key,c[4]) != null)
                    throw new IOException("Duplicate member " + line);
            } else if (method != null && c.length == 6 && c[0].isEmpty() && c[1].isEmpty()
                    && c[2].equals("p") && c[3].matches("[0-9]{1,5}")
                    && SourceVersion.isIdentifier(c[4]) && !SourceVersion.isKeyword(c[4])
                    && SourceVersion.isIdentifier(c[5]) && !SourceVersion.isKeyword(c[5])) {
                int slot = Integer.parseInt(c[3]);
                var entries = arguments.computeIfAbsent(method, ignored -> new LinkedHashMap<>());
                if (entries.putIfAbsent(slot,new Rename(c[4],c[5])) != null)
                    throw new IOException("Duplicate parameter slot " + method + " " + slot);
            } else throw new IOException("Unsupported mapping " + line);
        }
        Set<Member> unique = new HashSet<>();
        for (var pair : forward.entrySet()) {
            String from = pair.getKey(), to = pair.getValue();
            if (classes.containsValue(reverse ? from : to)
                    || classes.putIfAbsent(reverse ? to : from,reverse ? from : to) != null)
                throw new IOException("Ambiguous class " + pair);
        }
        for (var pair : names.entrySet()) {
            var original = pair.getKey();
            var named = new Member(forward.get(original.owner),pair.getValue(),descriptor(original.descriptor,forward));
            if (!unique.add(named)) throw new IOException("Ambiguous member " + named);
            Member input = reverse ? named : original;
            members.put(input, reverse ? original.name : named.name);
            for (var entry : arguments.getOrDefault(original,Map.of()).entrySet()) {
                Rename arg = entry.getValue();
                parameters.put(new Parameter(input,entry.getKey()),reverse ? new Rename(arg.after,arg.before) : arg);
            }
        }
    }

    private final class Unit extends TreePathScanner<Void,Void> {
        final Trees trees;
        final Elements elements;
        final Types types;
        final CompilationUnitTree unit;
        final Map<Element,String> argumentNames = new HashMap<>();
        final String source;
        final NavigableMap<Integer, Edit> edits = new TreeMap<>();

        Unit(JavacTask task, CompilationUnitTree unit) throws IOException {
            this.unit = unit;
            source = unit.getSourceFile().getCharContent(false).toString();
            trees = Trees.instance(task);
            elements = task.getElements();
            types = task.getTypes();
        }
        int start(Tree tree) { return (int)trees.getSourcePositions().getStartPosition(unit,tree); }
        int end(Tree tree) { return (int)trees.getSourcePositions().getEndPosition(unit,tree); }
        String owner(TypeElement type) { return elements.getBinaryName(type).toString().replace('.','/'); }
        String mappedName(TypeElement type) {
            String mapped = classes.get(owner(type));
            // A '$' in a top-level source identifier is literal. For a member,
            // remove only the mapped enclosing type, including its package.
            if (type.getNestingKind() == NestingKind.TOP_LEVEL) return simple(mapped);
            if (type.getEnclosingElement() instanceof TypeElement outer) {
                String enclosing = classes.get(owner(outer));
                if (enclosing != null && mapped.startsWith(enclosing + "$"))
                    return mapped.substring(enclosing.length() + 1);
            }
            throw new IllegalArgumentException("Missing or inconsistent enclosing type for " + mapped);
        }
        String erased(TypeMirror type) {
            return switch (type.getKind()) {
                case INT -> "I"; case SHORT -> "S"; case BYTE -> "B"; case CHAR -> "C";
                case BOOLEAN -> "Z"; case LONG -> "J"; case DOUBLE -> "D"; case FLOAT -> "F"; case VOID -> "V";
                case ARRAY -> "[" + erased(((ArrayType)type).getComponentType());
                case DECLARED -> "L" + owner((TypeElement)((DeclaredType)type).asElement()) + ";";
                case TYPEVAR, INTERSECTION -> erased(types.erasure(type));
                default -> throw new IllegalArgumentException("Unresolved type " + type);
            };
        }
        Member member(Element e) {
            if (e == null || !(e.getEnclosingElement() instanceof TypeElement t) || !classes.containsKey(owner(t)))
                return null;
            String signature;
            if (e instanceof ExecutableElement m && e.getKind() == ElementKind.METHOD) {
                var d = new StringBuilder("(");
                for (var arg : m.getParameters()) d.append(erased(arg.asType()));
                signature = d.append(')').append(erased(m.getReturnType())).toString();
            } else if (e.getKind().isField()) signature = erased(e.asType());
            else return null;
            return new Member(owner(t),e.getSimpleName().toString(),signature);
        }
        void edit(int a, int b, String old, String name) {
            if (old.equals(name)) return;
            if (a < 0 || b < a || b > source.length() || !source.substring(a,b).equals(old))
                throw new IllegalArgumentException("Source position mismatch " + old + " at " + a);
            Edit item = new Edit(b,name);
            Edit other = edits.putIfAbsent(a,item);
            if (other != null && !other.equals(item)) throw new IllegalStateException("Conflicting edits " + a);
        }
        void declaration(Tree node, String old, String name, String before, String after, int from) {
            if (name == null || start(node)<0 || end(node)<0 || name.equals(old)) return;
            String regex = before + "(?<![\\p{javaJavaIdentifierPart}])(" + Pattern.quote(old)
                    + ")(?![\\p{javaJavaIdentifierPart}])" + after;
            Matcher match = Pattern.compile(regex).matcher(source).region(Math.max(from,start(node)), end(node));
            if (!match.find()) throw new IllegalStateException("No declaration for " + old + " at " + start(node));
            edit(match.start(1),match.end(1),old,name);
        }
        void reference(Tree tree, String old) {
            if (end(tree)<0 || start(tree)<0 || old.equals("this") || old.equals("super")) return;
            Element e = trees.getElement(getCurrentPath());
            String target;
            if (e instanceof TypeElement t) {
                String renamed = classes.get(owner(t));
                if (renamed == null) return;
                target = mappedName(t);
            } else if (argumentNames.containsKey(e)) {
                target = argumentNames.get(e);
            } else target = members.get(member(e));
            if (target != null) edit(end(tree)-old.length(),end(tree),old,target);
        }
        @Override public Void visitClass(ClassTree node,Void state) {
            var element = (TypeElement)trees.getElement(getCurrentPath());
            if (element != null && classes.containsKey(owner(element))) {
                String key = owner(element);
                resolvedTypes.add(key);
                declaration(node,node.getSimpleName().toString(),mappedName(element),
                    "\\b(?:class|interface|enum|record)\\s+","",start(node));
            }
            return super.visitClass(node,state);
        }
        // Tiny v2 uses local variable slots. Instance receivers occupy slot zero.
        void bindArguments(Member key, ExecutableElement method) {
            if (parameters.isEmpty()) return;
            int slot = method.getModifiers().contains(Modifier.STATIC) ? 0 : 1;
            Set<String> distinct = new HashSet<>();
            for (VariableElement arg : method.getParameters()) {
                var id = new Parameter(key,slot);
                var name = arg.getSimpleName().toString();
                var rename = parameters.get(id);
                if (rename != null) {
                    if (!name.equals(rename.before))
                        throw new IllegalArgumentException("Wrong parameter at " + id + ", found " + name);
                    name = rename.after;
                    argumentNames.put(arg,name);
                    resolvedParameters.add(id);
                }
                if (!distinct.add(name)) throw new IllegalArgumentException("Parameter name collision " + key + " " + name);
                TypeKind type = arg.asType().getKind();
                slot += type == TypeKind.LONG || type == TypeKind.DOUBLE ? 2 : 1;
            }
        }
        @Override public Void visitMethod(MethodTree node,Void state) {
            Element e = trees.getElement(getCurrentPath());
            if (e != null && e.getKind()==ElementKind.CONSTRUCTOR && e.getEnclosingElement() instanceof TypeElement t) {
                String key = owner(t);
                if (classes.containsKey(key) && end(node)>=0)
                    declaration(node,t.getSimpleName().toString(),mappedName(t),"","\\s*\\(",start(node));
            } else {
                Member key = member(e);
                if (members.containsKey(key)) {
                    resolvedMembers.add(key);
                    bindArguments(key,(ExecutableElement)e);
                    declaration(node,key.name,members.get(key),"","\\s*\\(",end(node.getReturnType()));
                }
            }
            return super.visitMethod(node,state);
        }
        @Override public Void visitVariable(VariableTree node,Void state) {
            Element variable = trees.getElement(getCurrentPath());
            if (argumentNames.containsKey(variable)) {
                // An identifier in an annotation or a preceding comment is not the declaration.
                declaration(node,node.getName().toString(),argumentNames.get(variable),"",
                    "(?:\\s*\\[\\s*\\])*\\s*$",start(node));
            }
            Member key = member(variable);
            if (members.containsKey(key)) {
                resolvedMembers.add(key);
                declaration(node,key.name,members.get(key),"","",Math.max(start(node),end(node.getType())));
            }
            return super.visitVariable(node,state);
        }
        @Override public Void visitIdentifier(IdentifierTree tree,Void state) {
            reference(tree,tree.getName().toString());
            return super.visitIdentifier(tree,state);
        }
        @Override public Void visitMemberReference(MemberReferenceTree tree,Void state) {
            if (tree.getMode() == MemberReferenceTree.ReferenceMode.INVOKE) reference(tree,tree.getName().toString());
            return super.visitMemberReference(tree,state);
        }
        @Override public Void visitMemberSelect(MemberSelectTree tree,Void state) {
            var e = trees.getElement(getCurrentPath());
            if (e instanceof TypeElement t && classes.containsKey(owner(t)) && !t.getNestingKind().isNested()
                    && end(tree)>=0 && start(tree)>=0) {
                edit(start(tree),end(tree),owner(t).replace('/','.'),classes.get(owner(t)).replace('/','.'));
                return null;
            }
            reference(tree,tree.getIdentifier().toString());
            return super.visitMemberSelect(tree,state);
        }
        void translate(String input, String target) {
            String before = input.substring(0,input.lastIndexOf('/')).replace('/','.');
            String after = target.substring(0,target.lastIndexOf('/')).replace('/','.');
            if (!unit.getPackageName().toString().equals(before)) throw new IllegalArgumentException("Package mismatch");
            edit(start(unit.getPackageName()),end(unit.getPackageName()),before,after);
            scan(unit,null);
            var result = new StringBuilder(source);
            int limit = result.length();
            for (var change : edits.descendingMap().entrySet()) {
                if (change.getValue().end > limit) throw new IllegalStateException("Overlapping references");
                limit = change.getKey();
                result.replace(limit,change.getValue().end,change.getValue().replacement);
            }
            if (output.put(Path.of(target + ".java"),result.toString()) != null)
                throw new IllegalStateException("Duplicate target " + target);
            System.out.println(simple(input) + " -> " + simple(target) + " (" + edits.size() + " identifiers)");
        }
    }
    void apply(Path input, Path target, String classpath, String sourcepath) throws IOException {
        Map<Path,String> files = new LinkedHashMap<>();
        for (String name : classes.keySet()) {
            Path file = input.resolve(name + ".java").toAbsolutePath().normalize();
            // Some compiler-generated comparators were recovered as independent
            // top-level files. A member without a file must resolve in its parent.
            if (!Files.isRegularFile(file) && name.contains("$")
                    && classes.keySet().stream().anyMatch(parent -> name.startsWith(parent + "$"))) continue;
            if (!file.startsWith(input.toAbsolutePath().normalize()) || !Files.isRegularFile(file))
                throw new IOException("Missing input " + file);
            files.put(file,name);
        }
        var compiler = ToolProvider.getSystemJavaCompiler();
        if (compiler == null) throw new IllegalStateException("JDK required");
        var errors = new DiagnosticCollector<JavaFileObject>();
        try (var fm = compiler.getStandardFileManager(errors,Locale.ROOT,StandardCharsets.UTF_8)) {
            var options = List.of("--release","25","-proc:none","-implicit:none","-sourcepath",sourcepath,"-classpath",classpath);
            var task = (JavacTask)compiler.getTask(null,fm,errors,options,null,fm.getJavaFileObjectsFromPaths(files.keySet()));
            var units = task.parse();
            task.analyze();
            var problems = errors.getDiagnostics().stream().filter(d -> d.getKind()==Diagnostic.Kind.ERROR).toList();
            if (!problems.isEmpty()) throw new IOException("Unresolved source symbols: " + problems.getFirst());
            for (var unit : units) {
                String key = files.get(Path.of(unit.getSourceFile().toUri()).toAbsolutePath().normalize());
                new Unit(task,unit).translate(key,classes.get(key));
            }
        }
        if (!resolvedTypes.containsAll(classes.keySet()) || !resolvedMembers.containsAll(members.keySet())) {
            var types = new TreeSet<>(classes.keySet());
            types.removeAll(resolvedTypes);
            var missing = new LinkedHashSet<>(members.keySet());
            missing.removeAll(resolvedMembers);
            throw new IOException("Unresolved mappings " + types + " " + missing);
        }
        if (!resolvedParameters.containsAll(parameters.keySet())) {
            var missing = new LinkedHashSet<>(parameters.keySet());
            missing.removeAll(resolvedParameters);
            throw new IOException("Unresolved parameter slots " + missing);
        }
        if (Files.exists(target)) throw new IOException("Use a fresh output directory " + target);
        Files.createDirectories(target);
        for (var item : output.entrySet()) {
            Path file = target.resolve(item.getKey());
            Files.createDirectories(file.getParent());
            Files.writeString(file,item.getValue(),StandardCharsets.UTF_8,StandardOpenOption.CREATE_NEW);
        }
    }
    public static void main(String[] args) throws Exception {
        if (args.length<4 || args.length>6 || !Set.of("forward","reverse").contains(args[0]))
            throw new IllegalArgumentException("forward|reverse names.tiny input-dir new-output-dir [classpath-file] [sourcepath]");
        String cp = args.length>=5 ? Files.readString(Path.of(args[4]),StandardCharsets.UTF_8).strip() : "";
        new SourceNames(Path.of(args[1]),args[0].equals("reverse")).apply(Path.of(args[2]),Path.of(args[3]),cp,args.length==6 ? args[5] : "");
    }
}
