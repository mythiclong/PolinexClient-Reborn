import java.lang.reflect.*;
import java.security.MessageDigest;
import java.util.*;

public class R2020MacroDecoderProbe {
    private static final String OWNER = "me.octo.client.utils.IIllIIIlllllIlIIIIlIllllIIlIlllIlIllIlllllllIIIIlIlIIlIllIlIIllllIlllIlIIllIIlIlllIlI";
    private static final int INDEX_XOR = 0xb78a;

    public static void main(String[] args) throws Exception {
        Class<?> type = Class.forName(OWNER);
        Method decode = type.getDeclaredMethod("a", int.class, int.class);
        decode.setAccessible(true);
        Field pool = type.getDeclaredField("a"), cache = type.getDeclaredField("b");
        pool.setAccessible(true);
        cache.setAccessible(true);
        String[] seeds = (String[]) pool.get(null), slots = (String[]) cache.get(null);
        if (seeds.length != 46 || slots.length != 46) throw new AssertionError("array shapes");
        MessageDigest digest = MessageDigest.getInstance("SHA-256");
        Random random = new Random(0x74c458faae1bL);
        int[] keys = {0, 0xff, 0xff00, 0xffff, 0x8001, 0x4ab35cb7, -1, 0x19e0};
        for (int selector = 0; selector < 256; selector++) {
            for (int i = 0; i < keys.length; i++) {
                int slot = (selector + i) % slots.length;
                char[] chars = {(char)((i << 13) | selector), (char)random.nextInt(65536), 0,
                    0xd800, 0xdc00, (char)random.nextInt(65536), 0xffff};
                String previous = seeds[slot];
                seeds[slot] = new String(chars, 0, Math.min(i+1, chars.length));
                compare(decode, seeds, slots, digest, slot, keys[i]);
                seeds[slot] = previous;
            }
        }
        for (int slot = 0; slot < seeds.length; slot++) compare(decode, seeds, slots, digest, slot, random.nextInt());
        System.out.println("2094 cold; 4188 warm aliases; 256 selectors; 46 original slots; SHA-256=" + HexFormat.of().formatHex(digest.digest()));
        slots[0] = null;
        seeds[0] = "";
        String empty = fault(decode, INDEX_XOR);
        seeds[0] = null;
        String missing = fault(decode, INDEX_XOR);
        System.out.println("empty=" + empty);
        System.out.println("null=" + missing);
        System.out.println("oob=" + fault(decode, INDEX_XOR ^ slots.length));
        if (slots[0] != null) throw new AssertionError("failed decode populated cache");
    }

    private static void compare(Method decode, String[] seeds, String[] slots, MessageDigest digest, int slot, int key) throws Exception {
        String original = seeds[slot];
        slots[slot] = null;
        String[] before = slots.clone();
        int index = slot ^ INDEX_XOR;
        String actual = (String)decode.invoke(null, index, key);
        if (actual == null || actual != slots[slot] || actual.intern() != actual) throw new AssertionError("cold identity");
        if (decode.invoke(null, index | 0x9fe80000, ~key) != actual || decode.invoke(null, index, ~key) != actual)
            throw new AssertionError("warm identity");
        before[slot] = actual;
        if (!Arrays.equals(before, slots) || original != seeds[slot]) throw new AssertionError("side effects");
        for (int i=0; i<before.length; i++) if (before[i]!=slots[i]) throw new AssertionError("changed another slot");
        digest.update((byte)(actual.length() & 255));
        digest.update((byte)(actual.length() >>> 8));
        for (int i=0; i<actual.length(); i++) {
            char value = actual.charAt(i);
            digest.update((byte)value);
            digest.update((byte)(value >>> 8));
        }
    }

    private static String fault(Method method, int index) throws Exception {
        try { return "returned:" + method.invoke(null, index, 0); }
        catch (InvocationTargetException e) {
            Throwable error = e.getCause();
            return error.getClass().getName() + ": " + error.getMessage();
        }
    }
}
