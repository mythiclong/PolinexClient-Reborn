import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.Map;
import java.util.Set;

/** Load route helpers directly with no JNI loader or game running. */
public final class ManagedRouteInit {
    private static final String BASE = "me.octo.client.utils.";
    private static final String[] NAMES = {
        "commission.PolinexDwarvenClaimPriorityGuard",
        "commission.PolinexRoyalPigeonRecovery",
        "dwarven.PolinexDwarvenGoblinDirectRecovery",
        "dwarven.PolinexDwarvenGoblinDirectRecovery$LiveWorldAccess",
        "dwarven.PolinexDwarvenGoblinDirectRecovery$PlanContext",
        "dwarven.PolinexDwarvenGoblinDirectRecovery$PlayerSnapshot",
        "dwarven.PolinexDwarvenGoblinDirectRecovery$State",
        "dwarven.PolinexDwarvenRouteRecovery",
        "dwarven.PolinexDwarvenRouteRecovery$Access",
        "dwarven.PolinexDwarvenRouteRecovery$ForgeWarpState",
        "dwarven.PolinexDwarvenRouteRecovery$PlayerSnapshot",
        "dwarven.PolinexDwarvenRouteRecovery$State",
        "dwarven.PolinexDwarvenSlayerRouteDispatch",
        "dwarven.PolinexDwarvenSlayerTravelRecovery",
        "dwarven.PolinexDwarvenSlayerTravelRecovery$PlayerSnapshot",
        "dwarven.PolinexDwarvenSlayerTravelRecovery$State",
        "ore.PolinexOreForgeRecovery",
        "ore.PolinexOreForgeRecovery$Snapshot",
        "player.etherwarp.PolinexEtherwarpStateGuard",
        "player.etherwarp.PolinexEtherwarpStateGuard$Access",
        "player.etherwarp.PolinexGlaciteTunnelEtherwarpCompatibility"
    };
    // Guard both the route order and individual landing coordinates.
    private static final Map<String,Integer> POINTS = Map.of(
        "PolinexDwarvenGoblinDirectRecovery.GOBLIN_ROUTE", 299361417,
        "PolinexDwarvenGoblinDirectRecovery.GLACITE_ROUTE", -1247669638,
        "PolinexDwarvenSlayerTravelRecovery.GOBLIN_ROUTE", 76649093,
        "PolinexDwarvenSlayerTravelRecovery.GLACITE_ROUTE", -1247669638
    );
    private static int routes;
    private static Object read(Class<?> c, Object obj, String name) throws ReflectiveOperationException {
        Field field = c.getDeclaredField(name);
        field.setAccessible(true);
        return field.get(obj);
    }
    private static void verify(Class<?> type) throws ReflectiveOperationException {
        for (Field field : type.getDeclaredFields()) {
            if (!java.lang.reflect.Modifier.isStatic(field.getModifiers())) continue;
            String name = field.getName();
            switch (name) {
                case "STATES", "LAST_RESOLVER_LOG", "ACCESS" -> {
                    var value = (Map<?,?>) read(type, null, name);
                    if (!value.isEmpty() || read(Class.forName(type.getName()), null, name) != value)
                        throw new AssertionError(type.getName() + "." + name);
                }
                case "FORGE_WARP_STATE", "STATE" -> {
                    if (read(type, null, name) == null) throw new AssertionError(name);
                }
                case "LOGGED_CALLERS" -> {
                    if (!((Set<?>) read(type, null, name)).isEmpty()) throw new AssertionError(name);
                }
                case "GOBLIN_ROUTE", "GLACITE_ROUTE" -> {
                    Object value = read(type, null, name);
                    int[][] points = (int[][]) read(value.getClass(), value, "points");
                    if (points.length == 0 || Arrays.stream(points).anyMatch(p -> p.length != 4))
                        throw new AssertionError(name);
                    String key = type.getSimpleName() + "." + name;
                    if (!Integer.valueOf(Arrays.deepHashCode(points)).equals(POINTS.get(key)))
                        throw new AssertionError("Unexpected points for " + key);
                    routes++;
                    System.out.println(type.getSimpleName() + "." + name + " points=" + points.length
                            + " hash=" + Arrays.deepHashCode(points));
                }
                case "lastLog" -> {
                    if (type.getName().endsWith("PolinexRoyalPigeonRecovery") && !"".equals(read(type, null, name)))
                        throw new AssertionError(name);
                }
            }
        }
    }
    public static void main(String[] args) throws Exception {
        if (ManagedRouteInit.class.getClassLoader().getResource("dev/jnic/PdfVaZ/JNICLoader.class") != null)
            throw new AssertionError("Unexpected legacy loader on classpath");
        for (String name : NAMES) {
            Class<?> type = Class.forName(BASE + name);
            if (!name.contains("$")) verify(type);
        }
        if (routes != 4) throw new AssertionError("Unexpected route count " + routes);
        System.out.println("PASS managed route initialization classes=" + NAMES.length + " routes=" + routes);
    }
}
