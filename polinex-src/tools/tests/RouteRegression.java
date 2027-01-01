import java.nio.charset.StandardCharsets;
import java.nio.file.Path;
import java.security.MessageDigest;
import java.util.HexFormat;

/** Single-archive checks against offline fingerprints captured from the reference. */
public final class RouteRegression {
    private static final java.io.PrintStream OUTPUT = System.out;
    private static final String BOUNDS = "b0d573ca5968f8fb48af7121f8696cbfb42bb455f8c10aa4d61b667838350a9f";
    private static final String MINER = "a256e39ef1527106b78102c2188d90d87a783543c7201666d1d2338e3a987507";
    private static final String WALK = "04be1a522a2041fecd402444540283121d47e7eded4cacfaeacade3821aed2c8";

    private static final String AHEAD = "127507ec6a232faa671384e5942367777920fb75505e85b292de7031f102876e";
    private static final String TICK = "54d2120b4668a9281fa63b10da1deee1b988771fb22d79944879f96ae2618cca";
    private static final String PRIMARY = "7454d27b76a00e8ec713d75430dc4a9afd45f6ca6265cf869840b120eb4d5a70";
    private static final String POWDER_REGION = "31cf63c892ebd8ff781b5e6ffba4a92f4889ae743304ab39b733c8b6832bba38";
    private static final String GLACITE = "3adfbc973f53cf19305f0a99c1a425ec452ea3a19775089b605528957055e961";
    private static final String REACHABILITY = "d50566c87955a742af1ca6213e70aca4cad497279fb9c628c02a35ed5f421756";
    private static final String NOTIFICATIONS = "54716b998125e2d30eaa01fbdfb9094606dc3c580c3acd31adb85f6243c54829";
    private static final String WALK_TARGET = "5c1992f88e453b9d570f79364436629286564f0a9a989af77efaf2db4df8c964";
    private static final String REPATH = "7045af332e81db47138198107c996140a2da3c84ebe26a938ed2e75e7aaef6a9";
    private static final String GHOST_PREFETCH = "54a6f6a07247037079b943e8006fbda59f21afc13987f81499738ac1b253d853";
    private static final String GHOST_TARGET = "3d23c523bf164a77377fa97242da5afcdfd328bdc7373b0120e344368503cd4f";
    private static final String DWARVEN_DISPATCH = "bb994dbd25eaecc857cee89d0945dfd8a8a3efd36c528fa81ae9d4e4d5ef71bf";
    private static final String COMMISSION_ROUTE = "3914eaf422aeab35368e42395ac19a3ac445c42fa8844528519c2c814b88758a";
    private static final String STRAFE = "55771c465ac9b3491f476fa4d0cadb81fb7d601a5ba8d2e7364e12e360fcc728";
    private static final String ROTATION_READ = "298f6faf74c7d8fd13dca291a0eb5c65efc7a5cabdf35e1807d858535caba1e2";
    private static final String POWDER_ROUTE = "6120ff8048557b12f856034180c6431297564dc55746fadde5c2219167435209";
    private static final String POWDER_CHOICE = "d819bec3bbdeaa550cf0b7e0cfc682a0ecdf568d736ad65e74e19b700d235eed";
    private static final String COMMISSION_PICK = "141b4979b57f11b6eebbde1c9854d9bb202561ef1d78d9167d2ccc98f1c427fe";
    private static final String COMMISSION_ORE = "8d7e3ddb9145efaf697e3a9bc4a66d92aa16e76f67d0da97518ecfc15d135c7c";
    private static final String MINING_FEEDBACK = "2a423f0829550baf70c9aa8942da53f26c0cf9004773acedd73736ca22963ed6";
    private static final String COMMISSION_COMPLETION = "b6390998442b04c9f7fb8d71a66cedb9b14d3fd7c1e8a701726d992089071d89";
    private static final String GHOST_MOVEMENT = "e97c821f98956a435ca3bd7a6bb8c7a3d391b6f341dc8d733b41e606d166ad59";
    private static final String GHOST_STEERING = "fb22ba46923c0579fe8b382d529740f0dbae08c2f2b73d3bf9f5db10df638371";
    private static final String MACRO_STUCK = "e01e7a9c5de9163cf41eafb57416a7d1f525085f8e123b046c54f7fc844af514";
    private static final String GLACITE_AREA = "ebf8090ccf5ebf36a55ee28101715fa3c7eec6b0d6255b0df0d441954086a08d";
    private static final String GLACITE_VEIN = "e8be34ffc0e85296f4a867038c472b8d723c87147d753082a694e94c49c7234d";
    private static final String WALK_DIRECTION = "9cc969ebcba7713c90c2377564a00d9e0861b516de8d5d5c4ad2dc0dfc6b6538";
    private static final String STEP_PHYSICS = "89241236d9381ab377a5ecad361c6e73eb991d13343a54e46cc0a1c3061d3de4";
    private static final String WALK_FORECAST = "366912ff09d5cac38a9ca5e46ae4a804a14871ca67e9538d89ae458764bd191c";
    private static final String WALK_SEGMENTS = "8ae7d86a4f6c02df01acb5e9b0692759330423530800319d0f694ee0f159f2f2";
    private static final String WALK_DISPATCH = "4cebc206223e1746651a4b963d161479964968baf15730e335a3615beb9eab79";
    private static final String WALK_OVERLAY = "f9d653ef06ad9dd2eb7546151fa9ee669883f86672b1ccce8ab685528dee5278";
    private static final String WALK_APPROACH = "f8aeac2fe0496a8ce7341b0fd66bba2c6d015d2977549763b89781d9ca410efe";
    private static final String WALK_PROGRESS = "eb0a7ba47f09bb9c271e8bba8193663dcdf93633bfb530d324309524d2f95344";
    private static final String PACKED_SMOOTHING = "0f476dac59c696037578e49d85dedff1f19b27ec0ea57206d79d25486d9ad80e";
    private static final String PACKED_LINKS = "ea41dac836c04995d5ffbf54e9cfd8e988af4eb1f7463584bbf0e7bf1182bb6d";
    private static final String WALK_HANDOFF = "821cc165d23b1ce70075177a776b38b6ff181ea477372ab8fa0fc8f72b2309ed";
    private static final String WALK_STALL = "da45ae881521f8e41e7e84888c28deb0ac4c2bffa86e347b434d8e8faecf3041";
    private static final String WALK_REPATH = "8381f672263f10eafc8676f5801af913aab58aa4d8056bb66ae3563e1a4cb707";
    private static final String WALK_SIGHT = "746a87d13fe289e95588eb2325abff4d754fddb3e276522f030b47924e2c77ab";
    private static final String WALK_ENDPOINT = "77647fe509a392878f4aa30e54d5416425f26b626cadd84d25a7ab543893e024";
    private static final String WALK_FOCUS = "e0e48d70d9b5ea9011cd02e9f0d6255638c1ed073ba80cc94fa2314b15ddac53";
    private static final String WALK_WARP_SLOT = "6e88bbf0fab7aa65ae75126918321664756b1bf8552a3e110290fec7242e8c51";
    private static final String PACKED_PENALTY = "7a9fb93a6d6f0b6cc86cab4593bb5262f317df08aeabdd011fa6cd1791ffb1e8";
    private static final String PACKED_CHUNKS = "9b1d79a1ab6446f95abbdf5949c3de436b33114c32d5ce42f34666654ec4dba0";
    private static final String PACKED_CACHE = "0e45e9e0bd85c6305ebd91d66c51278f37125e593f74bfe1a943afdc9ae2e283";
    private static final String PACKED_ENTRY = "b409fab71a2cf738ad80d4cb3102e2e96e17fae899297c16dc23b2475bf648dd";
    private static final String PACKED_SUPPORT = "364114b9204d9167387de93da70c08c733b41c418b92d93ad52367e6f8809433";
    private static final String PACKED_HEAP = "55412318b7fd967484cda5cea55de6300e893500815b3adaccdf67ce5127dcaa";
    private static final String ETHERWARP_TICK = "f12d19c33e1dbfefdb93b7a500d3df8eef6685b5b60108bc4f4e2cb3724b6bdb";
    private static final String ETHERWARP_ACTION = "92822b2955223cfcac9fee47addc5419ffcb39df425763e261caac90f73335d7";
    private static final String ETHERWARP_TARGET = "799802ca900ac6362bfc8b4aed1bae290702af94672d19da6da814cdfa50b8bb";
    private static final String ETHERWARP_WORLD = "23e3a8de1d8b5c84559ac45699af805ea0bfa8950e9f98d75464fc78d2d28065";
    private static final String ETHERWARP_OVERLAY = "93c963ed9d89aaa5b430c2fb6ac0feab6fe4a6f2eeb87ec9340a258b0b046bbd";
    private static final String GEMSTONE_ROUTE = "2f9221401f3b80e80df557f2280a310084842201d394f0f17dc16efa7c68aad9";
    private static final String TRACEBACK = "43f26890f46e4128f2db28713d8e4c35bc86a64611faab89f55e051bbd6acca3";
    private static final String NEIGHBOR = "d2d0efdd234ebb8a16086de9414228f26df69b18092c7d0b36094d8b254d2c47";
    private static final String SNOW = "4f228696110e1125539d8b9e7155500dffe28ecaa6a238fe94f795094dd8460c";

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
        void events(java.util.List<String> values) {
            field(Integer.toString(values.size()));
            for (String value : values) field(value);
        }
        boolean verify(String name, int expectedCount, String expected) {
            String fingerprint = HexFormat.of().formatHex(digest.digest());
            OUTPUT.printf("%s cases=%d sha256=%s%n", name, count, fingerprint);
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

        Trace lookahead = new Trace();
        var selector = new WalkLookaheadProbe.Runner(archive);
        WalkLookaheadProbe.cases((id, scene, expected) -> {
            var result = selector.run(scene);
            lookahead.entry(id, result.value());
            lookahead.field(result.state());
            lookahead.events(result.events());
        });
        Trace tick = new Trace();
        var walkerTick = new WalkTickProbe.Runner(archive);
        WalkTickProbe.cases((id, entry, scene, expected) -> {
            var result = walkerTick.run(scene, entry);
            tick.entry(id + "/" + entry.name(), result.value());
            tick.field(result.state());
            tick.events(result.log());
        });
        Trace terrain = new Trace();
        net.minecraft.SharedConstants.tryDetectVersion();
        net.minecraft.server.Bootstrap.bootStrap();
        var ground = new SnowRouteProbe.Runner(archive);
        SnowRouteProbe.cases((id, sample, mode, expected) -> {
            var result = ground.run(sample, mode);
            String value = result.value();
            // Exception messages can include compiler-specific local variable names.
            if (value.startsWith("java.") || value.startsWith("kotlin.")) {
                value = value.substring(0, value.indexOf('/'));
            }
            terrain.entry(id + "/" + mode.name(), value);
            terrain.events(result.events());
        });
        boolean profiles = bounds.verify("RouteBounds", 490, BOUNDS);
        boolean miner = mining.verify("MinerRoute", 792, MINER);
        boolean walk = arrival.verify("WalkArrival", 11966, WALK);
        boolean ahead = lookahead.verify("Lookahead", 11366, AHEAD);
        boolean ticks = tick.verify("WalkTick", 13511, TICK);
        boolean heights = terrain.verify("SnowRoute", 2213, SNOW);
        var neighbor = NeighborScoreProbe.fingerprint(archive);
        OUTPUT.println("NeighborScore cases=" + neighbor.cases() + " sha256=" + neighbor.sha256());
        boolean neighbors = neighbor.cases() == 17421 && NEIGHBOR.equals(neighbor.sha256());
        var chain = TracebackProbe.compare(archive, null);
        OUTPUT.println("Traceback cases=" + chain.cases() + " sha256=" + chain.sha256());
        boolean traceback = chain.cases() == 319 && TRACEBACK.equals(chain.sha256());
        var search = PrimarySearchProbe.compare(archive, null);
        OUTPUT.println("PrimarySearch cases=" + search.cases() + " sha256=" + search.sha256());
        boolean primary = search.cases() == 1325 && search.success() == 227 && search.noPath() == 240
                && search.errors() == 90 && PRIMARY.equals(search.sha256());
        var regions = PowderRegionProbe.compare(archive, null);
        OUTPUT.println("PowderRegion cases=" + regions.cases() + " sha256=" + regions.sha256());
        boolean powder = regions.cases() == 19928 && regions.macro() == 1154
                && regions.exceptions() == 5 && POWDER_REGION.equals(regions.sha256());
        var dispatch = GlaciteDispatchProbe.compare(archive, null);
        OUTPUT.println("GlaciteDispatch cases=" + dispatch.cases() + " sha256=" + dispatch.sha256());
        boolean glacite = dispatch.cases() == 17745 && dispatch.requests() == 7638 && dispatch.rejected() == 1873
                && dispatch.exceptions() == 840 && GLACITE.equals(dispatch.sha256());
        var reach = ReachabilityProbe.compare(archive, null);
        OUTPUT.println("Reachability cases=" + reach.cases() + " sha256=" + reach.sha256());
        boolean reachability = reach.cases() == 3697 && reach.searches() == 2200 && reach.messages() == 918
                && reach.links() == 16 && reach.propagated() == 80 && REACHABILITY.equals(reach.sha256());
        var messages = RouteMessageProbe.compare(archive, null);
        OUTPUT.println("RouteMessages cases=" + messages.cases() + " sha256=" + messages.sha256());
        boolean notifications = messages.cases() == 2196 && messages.queued() == 1430 && messages.deliveries() == 272
                && messages.exceptions() == 1024 && NOTIFICATIONS.equals(messages.sha256());
        var targets = WalkTargetProbe.compare(archive, null);
        OUTPUT.println("WalkTarget cases=" + targets.cases() + " sha256=" + targets.sha256());
        boolean follower = targets.cases() == 14772 && targets.ticks() == 7420 && targets.direct() == 2167
                && targets.propagated() == 232 && targets.rays() == 23024 && WALK_TARGET.equals(targets.sha256());
        var replan = RepathProbe.compare(archive, null);
        OUTPUT.println("Repath cases=" + replan.cases() + " sha256=" + replan.sha256());
        boolean repath = replan.cases() == 7780 && replan.scheduled() == 2133 && replan.accepted() == 1046
                && replan.adopted() == 752 && replan.injected() == 694 && replan.propagated() == 298
                && REPATH.equals(replan.sha256());
        var prefetch = GhostPrefetchProbe.compare(archive, null);
        OUTPUT.println("GhostPrefetch cases=" + prefetch.cases() + " sha256=" + prefetch.sha256());
        boolean ghostPrefetch = prefetch.cases() == 12136 && prefetch.selected() == 4937 && prefetch.installed() == 2261
                && prefetch.fallback() == 1123 && prefetch.propagated() == 1862 && prefetch.blacklisted() == 738
                && GHOST_PREFETCH.equals(prefetch.sha256());
        var ghostTargets = GhostTargetProbe.compare(archive, null);
        OUTPUT.println("GhostTarget cases=" + ghostTargets.cases() + " sha256=" + ghostTargets.sha256());
        boolean ghostTarget = ghostTargets.cases() == 18302 && ghostTargets.valid() == 3444 && ghostTargets.accepted() == 643
                && ghostTargets.held() == 329 && ghostTargets.routed() == 2530 && ghostTargets.faults() == 998
                && ghostTargets.alternate() == 6342 && GHOST_TARGET.equals(ghostTargets.sha256());
        var dwarven = DwarvenDispatchProbe.compare(archive, null);
        OUTPUT.println("DwarvenDispatch cases=" + dwarven.cases() + " sha256=" + dwarven.sha256());
        boolean dwarvenDispatch = dwarven.cases() == 20286 && dwarven.waiting() == 949 && dwarven.ranked() == 2090
                && dwarven.swapped() == 2623 && dwarven.requests() == 8406 && dwarven.contacts() == 9
                && dwarven.warnings() == 36 && dwarven.propagated() == 514 && dwarven.masks() == 144
                && DWARVEN_DISPATCH.equals(dwarven.sha256());
        var applications = CommissionRouteProbe.compare(archive, null);
        OUTPUT.println("CommissionRoute cases=" + applications.cases() + " sha256=" + applications.sha256());
        boolean commissionRoute = applications.cases() == 14827 && applications.ticks() == 5820
                && applications.started() == 3996 && applications.solved() == 3946 && applications.installed() == 2220
                && applications.retries() == 535 && applications.banned() == 1539 && applications.recovery() == 849
                && applications.propagated() == 600 && applications.alternateCasts() == 129
                && COMMISSION_ROUTE.equals(applications.sha256());
        var keys = StrafeProbe.compare(archive, null);
        OUTPUT.println("Strafe cases=" + keys.cases() + " sha256=" + keys.sha256());
        boolean strafe = keys.cases() == 20470 && keys.named() == 9931 && keys.chases() == 5833
                && keys.stops() == 3139 && keys.left() == 4097 && keys.sprint() == 2303
                && keys.movement() == 6742 && keys.injected() == 1183 && keys.nullChecks() == 13
                && keys.alternatives() == 842 && STRAFE.equals(keys.sha256());
        var rotation = RotationReadProbe.compare(archive, null);
        OUTPUT.println("RotationRead cases=" + rotation.cases() + " sha256=" + rotation.sha256());
        boolean rotationRead = rotation.cases() == 7681 && rotation.unobserved() == 3903
                && rotation.interruptions() == 2650 && rotation.moves() == 2211 && rotation.cancels() == 897
                && rotation.retained() == 542 && rotation.injected() == 200 && rotation.invalid() == 5
                && rotation.alternateNulls() == 12 && ROTATION_READ.equals(rotation.sha256());
        var powderRoute = PowderRouteProbe.compare(archive, null);
        OUTPUT.println("PowderRoute cases=" + powderRoute.cases() + " sha256=" + powderRoute.sha256());
        boolean powderRouteOk = powderRoute.cases() == 4672 && powderRoute.routes() == 1445
                && powderRoute.accepted() == 43 && powderRoute.direct() == 3227
                && powderRoute.injected() == 455 && powderRoute.invalid() == 8
                && powderRoute.reads() == 472489 && powderRoute.zoneVisits() == 441941
                && POWDER_ROUTE.equals(powderRoute.sha256());
        var direction = PowderChoiceProbe.compare(archive, null);
        OUTPUT.println("PowderChoice cases=" + direction.cases() + " sha256=" + direction.sha256());
        boolean powderChoiceOk = direction.cases() == 402 && direction.paths() == 217 && direction.turns() == 131
                && direction.attempts() == 8135 && direction.interrupted() == 55
                && direction.noPlayer() == 4 && direction.noSupport() == 2 && direction.reads() == 9748928L
                && POWDER_CHOICE.equals(direction.sha256());
        var picked = CommissionPickProbe.compare(archive, null);
        OUTPUT.println("CommissionPick cases=" + picked.cases() + " sha256=" + picked.sha256());
        boolean commissionPick = picked.cases() == 9316 && picked.assignments() == 3827
                && picked.pending() == 1886 && picked.direct() == 1962 && picked.reads() == 51486
                && picked.failures() == 1608 && COMMISSION_PICK.equals(picked.sha256());
        var ores = CommissionOreProbe.compare(archive, null);
        OUTPUT.println("CommissionOre cases=" + ores.cases() + " sha256=" + ores.sha256());
        boolean commissionOre = ores.cases() == 1725 && ores.scans() == 1278 && ores.resets() == 851
                && ores.accepted() == 68179 && ores.reads() == 176226 && ores.tests() == 1412553
                && ores.injected() == 405 && ores.invalid() == 42 && COMMISSION_ORE.equals(ores.sha256());
        var feedback = MiningFeedbackProbe.compare(archive, null);
        OUTPUT.println("MiningFeedback cases=" + feedback.cases() + " sha256=" + feedback.sha256());
        boolean miningFeedback = feedback.cases() == 10880 && feedback.sequences() == 570
                && feedback.launches() == 597 && feedback.aims() == 436 && feedback.injected() == 581
                && feedback.invalid() == 123 && MINING_FEEDBACK.equals(feedback.sha256());
        var completion = CommissionCompletionProbe.compare(archive, null);
        OUTPUT.println("CommissionCompletion cases=" + completion.cases() + " sha256=" + completion.sha256());
        boolean commissionCompletion = completion.cases() == 4246 && completion.queued() == 324
                && completion.scheduled() == 98 && completion.consumed() == 110 && completion.returned() == 42
                && completion.interrupted() == 30 && completion.exceptions() == 190 && completion.threads() == 15
                && COMMISSION_COMPLETION.equals(completion.sha256());
        var avoidance = GhostMovementProbe.compare(archive, null);
        OUTPUT.println("GhostMovement cases=" + avoidance.cases() + " sha256=" + avoidance.sha256());
        boolean ghostMovement = avoidance.cases() == 9184 && avoidance.evaded() == 1395
                && avoidance.travels() == 235 && avoidance.refreshed() == 69 && avoidance.injected() == 132
                && avoidance.nulls() == 366 && GHOST_MOVEMENT.equals(avoidance.sha256());
        var steering = GhostSteeringProbe.compare(archive, null);
        OUTPUT.println("GhostSteering cases=" + steering.cases() + " sha256=" + steering.sha256());
        boolean ghostSteering = steering.cases() == 8311 && steering.series() == 2256
                && steering.rays() == 368 && steering.backward() == 207 && steering.diagonals() == 2012
                && steering.injected() == 242 && steering.nulls() == 378
                && GHOST_STEERING.equals(steering.sha256());
        var monitor = MacroStuckProbe.compare(archive, null);
        OUTPUT.println("MacroStuck cases=" + monitor.cases() + " sha256=" + monitor.sha256());
        boolean monitorOk = monitor.cases() == 983 && monitor.ticks() == 9610 && monitor.samples() == 6039
                && monitor.callbacks() == 1499 && monitor.stops() == 443 && monitor.failures() == 7
                && monitor.thrown() == 73 && MACRO_STUCK.equals(monitor.sha256());
        var points = GlaciteAreaProbe.compare(archive, null);
        OUTPUT.println("GlaciteArea cases=" + points.cases() + " sha256=" + points.sha256());
        boolean areaPoint = points.cases() == 3342 && points.written() == 1732 && points.transfers() == 702
                && points.scores() == 10174 && points.injected() == 226 && points.invalid() == 586
                && GLACITE_AREA.equals(points.sha256());
        var veins = GlaciteVeinProbe.compare(archive, null);
        OUTPUT.println("GlaciteVein cases=" + veins.cases() + " sha256=" + veins.sha256());
        boolean veinRouting = veins.cases() == 4599 && veins.chosen() == 2350 && veins.attempted() == 6675
                && veins.searches() == 6198 && veins.metrics() == 123236 && veins.hub() == 19
                && veins.errors() == 525 && veins.injected() == 483 && GLACITE_VEIN.equals(veins.sha256());
        var directions = WalkDirectionProbe.compare(archive, null);
        OUTPUT.println("WalkDirection cases=" + directions.cases() + " sha256=" + directions.sha256());
        boolean directionOk = directions.cases() == 5194 && directions.scores() == 544561
                && directions.forecasts() == 34603 && directions.sideMoves() == 288 && directions.sideRight() == 154
                && directions.overrides() == 188 && directions.failures() == 171 && directions.invalid() == 3
                && WALK_DIRECTION.equals(directions.sha256());
        var physics = StepPhysicsProbe.compare(archive, null);
        OUTPUT.println("StepPhysics cases=" + physics.cases() + " sha256=" + physics.sha256());
        boolean physicsOk = physics.cases() == 5064 && physics.steps() == 13122 && physics.contacts() == 59800
                && physics.blocked() == 2430 && physics.rises() == 453 && physics.jumps() == 949
                && physics.injected() == 148 && physics.invalid() == 9 && STEP_PHYSICS.equals(physics.sha256());
        var forecast = WalkForecastProbe.forecast(archive, null);
        OUTPUT.println("WalkForecast cases=" + forecast.cases() + " sha256=" + forecast.sha256());
        boolean forecastOk = forecast.cases() == 8714 && forecast.keyReads() == 23461 && forecast.attempts() == 11646
                && forecast.contacts() == 51279 && forecast.collisions() == 1631 && forecast.retries() == 65
                && forecast.failures() == 374 && forecast.invalid() == 8 && !forecast.extraConstructor()
                && WALK_FORECAST.equals(forecast.sha256());
        var segments = WalkSegmentProbe.segments(archive, null);
        OUTPUT.println("WalkSegments cases=" + segments.cases() + " sha256=" + segments.sha256());
        boolean segmentsOk = segments.cases() == 5689 && segments.ticks() == 7655 && segments.contacts() == 39880
                && segments.selected() == 55 && segments.reachable() == 317 && segments.filtered() == 152
                && segments.injected() == 574 && segments.invalid() == 14 && WALK_SEGMENTS.equals(segments.sha256());
        var walkDispatch = WalkDispatchProbe.dispatch(archive, null);
        OUTPUT.println("WalkDispatch cases=" + walkDispatch.cases() + " sha256=" + walkDispatch.sha256());
        boolean dispatchOk = walkDispatch.cases() == 6636 && walkDispatch.dispatches() == 4279 && walkDispatch.keyWrites() == 3861
                && walkDispatch.jumpWrites() == 702 && walkDispatch.jumps() == 119 && walkDispatch.tickSamples() == 172375
                && walkDispatch.shifts() == 248 && walkDispatch.injected() == 4055 && walkDispatch.invalid() == 3
                && WALK_DISPATCH.equals(walkDispatch.sha256());
        var overlayTrace = WalkOverlayProbe.overlay(archive, null);
        OUTPUT.println("WalkOverlay cases=" + overlayTrace.cases() + " sha256=" + overlayTrace.sha256());
        boolean overlayOk = overlayTrace.cases() == 4097 && overlayTrace.direct() == 1848
                && overlayTrace.lines() == 22772 && overlayTrace.vertices() == 89656 && overlayTrace.injected() == 1156
                && overlayTrace.alternate() == 24 && overlayTrace.rejected() == 889 && overlayTrace.invalid() == 8
                && WALK_OVERLAY.equals(overlayTrace.sha256());
        var legTrace = WalkApproachProbe.approach(archive, null);
        OUTPUT.println("WalkApproach cases=" + legTrace.cases() + " sha256=" + legTrace.sha256());
        boolean approachOk = legTrace.cases() == 68802 && legTrace.legs() == 1331 && legTrace.direct() == 637
                && legTrace.queries() == 66819 && legTrace.records() == 659 && legTrace.reversals() == 18797
                && legTrace.injected() == 336 && legTrace.ticks() == 38596 && legTrace.invalid() == 4
                && WALK_APPROACH.equals(legTrace.sha256());
        var progressTrace = WalkProgressProbe.progress(archive, null);
        OUTPUT.println("WalkProgress cases=" + progressTrace.cases() + " sha256=" + progressTrace.sha256());
        boolean progressOk = progressTrace.sequences() == 1823 && progressTrace.cases() == 4711
                && progressTrace.direct() == 3435 && progressTrace.shortcuts() == 1276
                && progressTrace.reused() == 1340 && progressTrace.advanced() == 652
                && progressTrace.simulated() == 29749 && progressTrace.failures() == 168 && progressTrace.invalid() == 2
                && WALK_PROGRESS.equals(progressTrace.sha256());
        var smoothing = PackedSmoothingProbe.smooth(archive, null);
        OUTPUT.println("PackedSmoothing cases=" + smoothing.cases() + " sha256=" + smoothing.sha256());
        boolean smoothingOk = smoothing.cases() == 2082 && smoothing.paths() == 1478 && smoothing.direct() == 604
                && smoothing.script() == 1394 && smoothing.simulated() == 8518 && smoothing.contacts() == 34054
                && smoothing.loaded() == 2936 && smoothing.terrain() == 3538
                && smoothing.failures() == 285 && smoothing.invalid() == 5
                && PACKED_SMOOTHING.equals(smoothing.sha256());
        var links = PackedLinkProbe.links(archive, null);
        OUTPUT.println("PackedLinks cases=" + links.cases() + " sha256=" + links.sha256());
        boolean linksOk = links.cases() == 849 && links.linked() == 252 && links.late() == 201
                && links.samples() == 3587 && links.rays() == 11850 && links.simulated() == 82280
                && links.contacts() == 330398 && links.failures() == 218 && links.invalid() == 6
                && PACKED_LINKS.equals(links.sha256());
        var placement = WalkHandoffProbe.handoff(archive, null);
        OUTPUT.println("WalkHandoff cases=" + placement.cases() + " sha256=" + placement.sha256());
        boolean handoffOk = placement.cases() == 3422 && placement.requests() == 445 && placement.solved() == 1806
                && placement.adopted() == 108 && placement.advances() == 243 && placement.stopped() == 80
                && placement.deferred() == 239 && placement.simulated() == 577 && placement.injected() == 313
                && placement.invalid() == 161 && placement.fields() == 66 && placement.finals() == 32
                && placement.volatiles() == 13 && WALK_HANDOFF.equals(placement.sha256());
        var recovery = WalkStallProbe.stall(archive, null);
        OUTPUT.println("WalkStall cases=" + recovery.cases() + " sha256=" + recovery.sha256());
        boolean stallOk = recovery.cases() == 7524 && recovery.timers() == 830 && recovery.movement() == 395
                && recovery.horizontal() == 364 && recovery.projections() == 1633 && recovery.crossed() == 993
                && recovery.near() == 253 && recovery.advances() == 78 && recovery.joins() == 492
                && recovery.simulated() == 5552 && recovery.injected() == 93 && recovery.invalid() == 795
                && WALK_STALL.equals(recovery.sha256());
        var replacement = WalkRepathProbe.repath(archive, null);
        OUTPUT.println("WalkRepath cases=" + replacement.cases() + " sha256=" + replacement.sha256());
        boolean replacementOk = replacement.cases() == 3421 && replacement.scheduled() == 675
                && replacement.accepted() == 355 && replacement.forced() == 239 && replacement.rejected() == 601
                && replacement.strict() == 3 && replacement.prefix() == 58 && replacement.elapsed() == 701
                && replacement.collisions() == 803 && replacement.simulated() == 931 && replacement.races() == 16
                && replacement.late() == 8 && replacement.errors() == 161 && replacement.injected() == 211
                && WALK_REPATH.equals(replacement.sha256());
        var targeting = WalkSightProbe.sight(archive, null);
        OUTPUT.println("WalkSight cases=" + targeting.cases() + " sha256=" + targeting.sha256());
        boolean sightOk = targeting.cases() == 3786 && targeting.direct() == 954 && targeting.rays() == 4655
                && targeting.hits() == 3144 && targeting.cells() == 46457 && targeting.reuse() == 634
                && targeting.targets() == 335 && targeting.fixed() == 167 && targeting.invalid() == 43
                && targeting.failures() == 2 && WALK_SIGHT.equals(targeting.sha256());
        var endpoint = WalkEndpointProbe.endpoint(archive, null);
        OUTPUT.println("WalkEndpoint cases=" + endpoint.cases() + " sha256=" + endpoint.sha256());
        boolean endpointOk = endpoint.cases() == 5279 && endpoint.reached() == 3491 && endpoint.missed() == 1701
                && endpoint.reads() == 2380 && endpoint.three() == 155 && endpoint.moves() == 21701
                && endpoint.fromRest() == 189 && endpoint.injected() == 78 && endpoint.invalid() == 9
                && WALK_ENDPOINT.equals(endpoint.sha256());
        var focus = WalkFocusProbe.focus(archive, null);
        OUTPUT.println("WalkFocus cases=" + focus.cases() + " sha256=" + focus.sha256());
        boolean focusOk = focus.cases() == 1856 && focus.yieldAim() == 419 && focus.sight() == 857
                && focus.cleared() == 258 && focus.completed() == 218 && focus.notices() == 595
                && focus.collisions() == 5951 && focus.faults() == 113 && WALK_FOCUS.equals(focus.sha256());
        var warpSlots = WalkWarpSlotProbe.slots(archive, null);
        OUTPUT.println("WalkWarpSlot cases=" + warpSlots.cases() + " sha256=" + warpSlots.sha256());
        boolean warpSlotsOk = warpSlots.cases() == 3350 && warpSlots.selected() == 2595 && warpSlots.lookups() == 8730
                && warpSlots.ticks() == 4452 && warpSlots.warps() == 4316 && warpSlots.shifts() == 820
                && warpSlots.faults() == 68 && WALK_WARP_SLOT.equals(warpSlots.sha256());
        var penalties = PackedPenaltyProbe.estimates(archive, null);
        OUTPUT.println("PackedPenalty cases=" + penalties.cases() + " sha256=" + penalties.sha256());
        boolean penaltyOk = penalties.cases() == 9587 && penalties.ordinary() == 4745 && penalties.alternate() == 4842
                && penalties.cast() == 56 && penalties.boxed() == 6604 && penalties.untouched() == 2892
                && penalties.faults() == 45 && penalties.lookups() == 32114 && PACKED_PENALTY.equals(penalties.sha256());
        var chunks = PackedChunkProbe.chunks(archive, null);
        OUTPUT.println("PackedChunks cases=" + chunks.cases() + " sha256=" + chunks.sha256());
        boolean chunksOk = chunks.cases() == 5322 && chunks.direct() == 75 && chunks.fetched() == 2470
                && chunks.chunks() == 2317 && chunks.cached() == 900 && chunks.fallback() == 1979
                && chunks.alternate() == 850 && chunks.faults() == 498 && PACKED_CHUNKS.equals(chunks.sha256());
        var regionFiles = PackedCacheProbe.caches(archive, null);
        OUTPUT.println("PackedCache cases=" + regionFiles.cases() + " sha256=" + regionFiles.sha256());
        boolean regionFilesOk = regionFiles.cases() == 274 && regionFiles.files() == 106 && regionFiles.queued() == 52
                && regionFiles.opened() == 45 && regionFiles.closed() == 44 && regionFiles.writes() == 2030
                && regionFiles.warnings() == 62 && regionFiles.links() == 32 && PACKED_CACHE.equals(regionFiles.sha256());
        var entryStats = PackedEntryProbe.entries(archive, null);
        OUTPUT.println("PackedEntry cases=" + entryStats.cases() + " sha256=" + entryStats.sha256());
        boolean entryStatsOk = entryStats.cases() == 2954 && entryStats.routes() == 232 && entryStats.lines() == 1398
                && entryStats.faults() == 308 && entryStats.alternate() == 2166 && PACKED_ENTRY.equals(entryStats.sha256());
        var groundChecks = PackedSupportProbe.support(archive, null);
        OUTPUT.println("PackedSupport cases=" + groundChecks.cases() + " sha256=" + groundChecks.sha256());
        boolean groundChecksOk = groundChecks.cases() == 4997 && groundChecks.nodes() == 1563 && groundChecks.supports() == 1685
                && groundChecks.reads() == 101996 && groundChecks.level() == 14919 && groundChecks.limits() == 3
                && groundChecks.faults() == 405 && PACKED_SUPPORT.equals(groundChecks.sha256());
        var heapChecks = PackedHeapProbe.heaps(archive, null);
        OUTPUT.println("PackedHeap cases=" + heapChecks.cases() + " sha256=" + heapChecks.sha256());
        boolean heapChecksOk = heapChecks.cases() == 26197 && heapChecks.queues() == 1750 && heapChecks.pops() == 6755
                && heapChecks.updates() == 4085 && heapChecks.reads() == 142261 && heapChecks.errors() == 44
                && heapChecks.faults() == 53 && PACKED_HEAP.equals(heapChecks.sha256());
        var warpTick = EtherwarpTickProbe.ticks(archive, null);
        OUTPUT.println("EtherwarpTick cases=" + warpTick.cases() + " sha256=" + warpTick.sha256());
        boolean warpTickOk = warpTick.cases() == 8192 && warpTick.reached() == 1713 && warpTick.shifted() == 37
                && warpTick.use() == 1024 && warpTick.failures() == 320 && warpTick.stale() == 384 && warpTick.held() == 949
                && warpTick.retryReads() == 2069 && warpTick.faults() == 260 && warpTick.exceptions() == 44
                && ETHERWARP_TICK.equals(warpTick.sha256());
        var warpAction = EtherwarpActionProbe.actions(archive, null);
        OUTPUT.println("EtherwarpAction cases=" + warpAction.cases() + " sha256=" + warpAction.sha256());
        boolean warpActionOk = warpAction.cases() == 12288 && warpAction.sends() == 1858 && warpAction.attacks() == 2023
                && warpAction.uses() == 2003 && warpAction.doubleReads() == 825 && warpAction.samples() == 18940
                && warpAction.nextDirections() == 4008 && warpAction.stopped() == 773 && warpAction.restarts() == 186
                && warpAction.origins() == 402 && warpAction.faults() == 596 && warpAction.errors() == 179
                && warpAction.interleavings() == 1024 && ETHERWARP_ACTION.equals(warpAction.sha256());
        var warpAim = EtherwarpTargetProbe.aims(archive, null);
        OUTPUT.println("EtherwarpTarget cases=" + warpAim.cases() + " sha256=" + warpAim.sha256());
        boolean warpAimOk = warpAim.cases() == 7646 && warpAim.gridPoints() == 17677 && warpAim.rays() == 81809
                && warpAim.angular() == 21877 && warpAim.castChecks() == 9435 && warpAim.alternateChecks() == 59
                && warpAim.selected() == 472 && warpAim.fine() == 7 && warpAim.faults() == 88 && warpAim.exceptional() == 175
                && ETHERWARP_TARGET.equals(warpAim.sha256());
        var warpWorld = EtherwarpWorldProbe.rays(archive, null);
        OUTPUT.println("EtherwarpWorld cases=" + warpWorld.cases() + " sha256=" + warpWorld.sha256());
        boolean warpWorldOk = warpWorld.cases() == 6909 && warpWorld.reads() == 325033 && warpWorld.rays() == 32915
                && warpWorld.angles() == 3257 && warpWorld.bridges() == 4385 && warpWorld.valid() == 1622
                && warpWorld.rejected() == 788 && warpWorld.selected() == 74 && warpWorld.faults() == 77
                && warpWorld.invalid() == 133 && ETHERWARP_WORLD.equals(warpWorld.sha256());
        var warpOverlay = EtherwarpOverlayProbe.overlay(archive, null);
        OUTPUT.println("EtherwarpOverlay cases=" + warpOverlay.cases() + " sha256=" + warpOverlay.sha256());
        boolean warpOverlayOk = warpOverlay.cases() == 5568 && warpOverlay.draws() == 2083 && warpOverlay.tasks() == 996
                && warpOverlay.sent() == 748 && warpOverlay.moves() == 393 && warpOverlay.stops() == 263
                && warpOverlay.faults() == 555 && warpOverlay.terrainErrors() == 35
                && ETHERWARP_OVERLAY.equals(warpOverlay.sha256());
        var gemRoute = GemstoneRouteProbe.routes(archive, null);
        OUTPUT.println("GemstoneRoute cases=" + gemRoute.cases() + " sha256=" + gemRoute.sha256());
        boolean gemRouteOk = gemRoute.cases() == 17592 && gemRoute.ordinary() == 8192 && gemRoute.recovered() == 2039
                && gemRoute.configured() == 2127 && gemRoute.waiting() == 1062 && gemRoute.advanced() == 1062
                && gemRoute.heat() == 473 && gemRoute.attacks() == 1429 && gemRoute.bounded() == 123
                && gemRoute.interrupted() == 2275 && gemRoute.invalid() == 1443
                && GEMSTONE_ROUTE.equals(gemRoute.sha256());
        if (!miner || !walk || !profiles || !ahead || !ticks || !heights || !neighbors || !traceback || !primary || !powder || !glacite || !reachability || !notifications || !follower || !repath || !ghostPrefetch || !ghostTarget || !dwarvenDispatch || !commissionRoute || !strafe || !rotationRead || !powderRouteOk || !powderChoiceOk || !commissionPick || !commissionOre || !miningFeedback || !commissionCompletion || !ghostMovement || !ghostSteering || !monitorOk || !areaPoint || !veinRouting || !directionOk || !physicsOk || !forecastOk || !segmentsOk || !dispatchOk || !overlayOk || !approachOk || !progressOk || !smoothingOk || !linksOk || !handoffOk || !stallOk || !replacementOk || !sightOk || !endpointOk || !focusOk || !warpSlotsOk || !penaltyOk || !chunksOk || !regionFilesOk || !entryStatsOk || !groundChecksOk || !heapChecksOk || !warpTickOk || !warpActionOk || !warpAimOk || !warpWorldOk || !warpOverlayOk || !gemRouteOk) throw new AssertionError("Route behavior diverged from the recorded reference");
    }
}
