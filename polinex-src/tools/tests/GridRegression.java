import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.security.MessageDigest;
import java.util.HexFormat;

/** Offline reference fingerprint of results and ordered effects, not an assertion about a live server. */
public final class GridRegression {
    private static final String EXPECTED = "d3c47162a36e43b10035ef5d3f5cc350ab474723d2dd8e9baeb239e9885dd44f";
    private static void field(MessageDigest md, String text) {
        byte[] value = text.getBytes(StandardCharsets.UTF_8);
        for (int shift = 24; shift >= 0; shift -= 8) md.update((byte)(value.length >>> shift));
        md.update(value);
    }
    public static void main(String[] args) throws Exception {
        if (args.length!=1) throw new IllegalArgumentException("Supply the built mod jar");
        var results = GridSolverProbe.run(Path.of(args[0]));
        MessageDigest md = MessageDigest.getInstance("SHA-256");
        int steps = 0, found = 0, missed = 0;
        for (var entry : results.entrySet()) {
            var got = entry.getValue();
            if (got.result().startsWith("THREW")) throw new AssertionError(entry.getKey() + " " + got.result());
            field(md,entry.getKey());
            field(md,got.result());
            field(md,Integer.toString(got.effects().size()));
            for (String action : got.effects()) field(md,action);
            steps += got.effects().size();
            if (entry.getKey().startsWith("request-grid-")) {
                if (got.result().startsWith("[[")) found++;
                else if (got.result().startsWith("null /")) missed++;
                else throw new AssertionError("Unexpected route shape " + entry.getKey());
            }
        }
        String actual = HexFormat.of().formatHex(md.digest());
        System.out.printf("Grid results cases=%d paths=%d unreachable=%d effects=%d sha256=%s%n",
                results.size(),found,missed,steps,actual);
        if (results.size()!=603 || found!=297 || missed!=87 || !actual.equals(EXPECTED))
            throw new AssertionError("Grid solver behavior differs from the reference");
    }
}
