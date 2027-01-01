import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

/** No Minecraft dependencies. Runs as a JDK 25 source file alongside SourceNames.java. */
public final class SourceNamesTest {
    private static final String INPUT = """
        package example;
        public class A {
            int v;
            public A m(long /* v */ v, double x, A peer) {
                java.util.function.LongSupplier s = () -> v + (long)x + this.v + peer.v;
                return "v x peer".isEmpty() || s.getAsLong() < 0 ? this : peer;
            }
            public static int m(double x, int v[]) { return v[(int)x]; }
            int local(int v) { return v; }
        }
        """;
    private static final String EXPECTED = """
        package example;
        public class Sample {
            int count;
            public Sample select(long /* v */ start, double weight, Sample other) {
                java.util.function.LongSupplier s = () -> start + (long)weight + this.count + other.count;
                return "v x peer".isEmpty() || s.getAsLong() < 0 ? this : other;
            }
            public static int lookup(double index, int values[]) { return values[(int)index]; }
            int local(int v) { return v; }
        }
        """;
    private static final String TABLE = """
        tiny\t2\t0\truntime\tnamed
        c\texample/A\texample/Sample
        \tf\tI\tv\tcount
        \tm\t(JDLexample/A;)Lexample/A;\tm\tselect
        \t\tp\t1\tv\tstart
        \t\tp\t3\tx\tweight
        \t\tp\t5\tpeer\tother
        \tm\t(D[I)I\tm\tlookup
        \t\tp\t0\tx\tindex
        \t\tp\t2\tv\tvalues
        """;

    private static void reject(Path base, String table, String reason) throws IOException {
        Path dir = Files.createTempDirectory(base, "invalid-");
        Path output = dir.resolve("out");
        Path mapping = Files.writeString(dir.resolve("test.tiny"), table);
        try {
            new SourceNames(mapping, false).apply(base.resolve("in"), output, "", "");
            throw new AssertionError("Mapping accepted, expected " + reason);
        } catch (IllegalArgumentException | IOException ex) {
            if (!ex.getMessage().contains(reason) || Files.exists(output)) throw ex;
        }
    }

    public static void main(String[] args) throws IOException {
        Path parent = args.length == 0 ? Path.of("build", "tmp", "sourceNamesTest") : Path.of(args[0]);
        Path base = Files.createTempDirectory(Files.createDirectories(parent), "params-");
        Path mapping = Files.writeString(base.resolve("test.tiny"), TABLE);
        Path source = base.resolve("in");
        Path named = base.resolve("named");
        Path reverse = base.resolve("runtime");
        Files.writeString(Files.createDirectories(source.resolve("example")).resolve("A.java"), INPUT);
        new SourceNames(mapping, false).apply(source, named, "", "");
        String result = Files.readString(named.resolve("example/Sample.java"));
        if (!EXPECTED.equals(result)) throw new AssertionError(result);
        new SourceNames(mapping, true).apply(named, reverse, "", "");
        if (!INPUT.equals(Files.readString(reverse.resolve("example/A.java")))) throw new AssertionError("Reverse mapping");
        reject(base, TABLE.replace("1\tv\tstart", "0\tv\tstart"), "Unresolved parameter slots");
        reject(base, TABLE.replace("3\tx\tweight", "2\tx\tweight"), "Unresolved parameter slots");
        reject(base, TABLE.replace("2\tv\tvalues", "1\tv\tvalues"), "Unresolved parameter slots");
        reject(base, TABLE.replace("3\tx\tweight", "3\tv\tweight"), "Wrong parameter at");
        reject(base, TABLE.replace("3\tx\tweight", "3\tx\tstart"), "Parameter name collision");
        reject(base, TABLE + "\t\tp\t0\tx\ta\n", "Duplicate parameter slot");
        reject(base, TABLE.replace("\tf\tI\tv\tcount", "\tf\tI\tv\tcount\n\t\tp\t0\tx\tindex"), "Unsupported mapping");
        reject(base, TABLE.replace("v\tstart", "v\tclass"), "Unsupported mapping");
        System.out.println("PASS source names, overloaded methods, wide slots, lambda capture, round trip and 8 invalid tables");
    }
}
