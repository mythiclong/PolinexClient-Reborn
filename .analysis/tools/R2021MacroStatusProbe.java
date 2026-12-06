import java.lang.reflect.*;
import java.util.*;

public final class R2021MacroStatusProbe {
    private static final String STATUS = "$IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI";
    private static final String OUTER = "me.octo.client.utils.IIllIIIlllllIlIIIIlIllllIIlIlllIlIllIlllllllIIIIlIlIIlIllIlIIllllIlllIlIIllIIlIlllIlI";
    private static final String GATE = "me.octo.client.utils.IIllIlllIllIIlIIIIlIllIIlIlIIlIIlllllIlIlIllIIIllIIIIIIllllllllIIlIIllIIllIIllIlllIll";

    public static void main(String[] args) throws Exception {
        Class<?> status = Class.forName(OUTER + STATUS);
        Method parse = status.getDeclaredMethod("b", String.class);
        Class<?> guard = Class.forName(args[0].equals("original") ? GATE + STATUS : GATE + "$PXEvMid");
        Method set = guard.getDeclaredMethod("b", String.class);
        String[] cases = {null, "", "safe", "SAFE", "risky", "RISKY", "unsafe", "UNSAFE", "unknown",
            " safe", "unsafe ", "r\u0080fe", "\u0001", "\u0002", "\u0003", "R\u0130SKY"};
        if (cases[11].hashCode() != "safe".hashCode()) throw new AssertionError("collision fixture");
        int[][] expected = {
            {3,3,0,0,1,1,2,2,3,3,3,3,3,3,3,3},
            {3,3,0,0,1,3,2,2,3,3,3,3,3,3,3,1},
            {-1,0,3,3,3,3,3,3,3,3,3,3,1,2,3,3}
        };
        Locale saved = Locale.getDefault();
        try {
            for (int pass=0; pass<expected.length; pass++) {
                Locale.setDefault(pass == 1 ? Locale.forLanguageTag("tr-TR") : Locale.ROOT);
                set.invoke(null, pass == 2 ? "gate fixture" : null);
                for (int i=0; i<cases.length; i++) {
                    int actual;
                    try { actual = ((Enum<?>) parse.invoke(null, cases[i])).ordinal(); }
                    catch (InvocationTargetException e) {
                        if (!(e.getCause() instanceof NullPointerException)) throw e;
                        actual = -1;
                    }
                    if (actual != expected[pass][i]) throw new AssertionError(pass + "/" + i + ": " + actual);
                }
            }
        } finally {
            set.invoke(null,(Object)null);
            Locale.setDefault(saved);
        }
        System.out.println("48 status cases: normal ROOT, Turkish, and non-null guard; includes collision, null, and exact enum ordinals");
    }
}
