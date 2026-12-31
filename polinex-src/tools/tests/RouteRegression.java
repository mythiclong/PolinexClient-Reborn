import java.nio.charset.StandardCharsets;
import java.nio.file.Path;
import java.security.MessageDigest;
import java.util.HexFormat;

/** Single-archive checks against two offline fingerprints captured from the reference. */
public final class RouteRegression {
    private static final String BOUNDS = "b0d573ca5968f8fb48af7121f8696cbfb42bb455f8c10aa4d61b667838350a9f";
    private static final String MINER = "a256e39ef1527106b78102c2188d90d87a783543c7201666d1d2338e3a987507";
    private static final String WALK = "04be1a522a2041fecd402444540283121d47e7eded4cacfaeacade3821aed2c8";

    private static final class Trace {
        private final MessageDigest digest;
        private int count;
        Trace() throws Exception { digest = MessageDigest.getInstance("SHA-256"); }
        void field(String value) {
            byte[] bytes = value.getBytes(StandardCharsets.UTF_8);
            for (int shift = 24; shift >= 0; shift -= 8) digest.update((byte)(bytes.length >>> shift));
            digest.update(bytes);
        }
        void entry(String id, String result) {
            field(id);
            field(result);
            count++;
        }
        boolean verify(String name, int expectedCount, String expected) {
            String fingerprint = HexFormat.of().formatHex(digest.digest());
            System.out.printf("%s cases=%d sha256=%s%n", name, count, fingerprint);
            return count == expectedCount && expected.equals(fingerprint);
        }
    }

    public static void main(String[] args) throws Throwable {
        if (args.length != 1) throw new IllegalArgumentException("Supply one mod JAR");
        Path archive = Path.of(args[0]);
        Trace mining = new Trace();
        MinerRouteCallbackProbe.run(archive).forEach(mining::entry);
        Trace arrival = new Trace();
        var walker = new WalkArrivalProbe.Runner(archive);
        WalkArrivalProbe.cases((sample, expected) -> {
            var result = walker.run(sample);
            arrival.entry(sample.id, result.value());
            arrival.field(Integer.toString(result.trace().size()));
            for (Object event : result.trace()) arrival.field(String.valueOf(event));
        });
        Trace bounds = new Trace();
        try (var model = new RouteBoundsProbe.Model(archive)) {
            for (int i = 0; i < 9; i++) bounds.entry("factory-" + i, model.factory(i));
            for (int bits = 0; bits < 8; bits++) {
                for (int noise : new int[]{0,255,2048,Integer.MIN_VALUE,0x7ffff8ff}) {
                    int mask = (bits << 8) | noise;
                    for (int at = -1; at <= 10; at++) {
                        int index = at;
                        bounds.entry(mask + "/" + at, RouteBoundsProbe.result(() -> model.check(mask, index)));
                    }
                }
            }
            var signatures = new java.util.ArrayList<String>();
            for (var c : model.load(RouteBoundsProbe.DEFAULTS).getDeclaredConstructors()) {
                signatures.add(java.lang.invoke.MethodType.methodType(void.class, c.getParameterTypes()).descriptorString());
            }
            java.util.Collections.sort(signatures);
            bounds.entry("constructors", signatures.toString());
        }
        boolean profiles = bounds.verify("RouteBounds", 490, BOUNDS);
        boolean miner = mining.verify("MinerRoute", 792, MINER);
        boolean walk = arrival.verify("WalkArrival", 11966, WALK);
        if (!miner || !walk || !profiles) throw new AssertionError("Route behavior diverged from the recorded reference");
    }
}
