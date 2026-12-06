public class R2025RayMiss {
    public static void main(String[] args) throws Exception {
        var result = Class.forName(args[0]);
        var sentinel = result.getMethod("i").invoke(null);
        var companionField = result.getDeclaredField("IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl");
        var companion = companionField.get(null);
        if (companion == null) {
            System.out.println("companion_present=false, sentinel_present=" + (sentinel != null));
            System.exit(2);
        }
        if (sentinel == null || companion.getClass().getMethod("a").invoke(companion) != sentinel ||
            companion.getClass().getMethod("a").invoke(companion) != sentinel ||
            !Boolean.FALSE.equals(result.getMethod("a").invoke(sentinel)) ||
            result.getMethod("b").invoke(sentinel) != null || result.getMethod("c").invoke(sentinel) != null) {
            throw new AssertionError("miss singleton differs");
        }
        companion.getClass().getConstructor(kotlin.jvm.internal.DefaultConstructorMarker.class);
        System.out.println("companion_present=true, shared_miss=true, success=false, pos=null, block=null, marker_constructor=true");
    }
}
