package me.octo.client.utils;

import com.google.gson.Gson;
import dev.jnic.PdfVaZ.JNICLoader;
import java.io.File;

public class IIllIlllllIlllIIIlIIllIIlllIllllIllIIIIllIIIIIllIIlIlIlllllIlIIIllIlIllllIIIIlllIIIII {
   private static String IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl;
   private static Gson lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII;
   private static String[] a;
   private static String[] b;

   private static String a(
      IIllIlllllIlllIIIlIIllIIlllIllllIllIIIIllIIIIIllIIlIlIlllllIlIIIllIlIllllIIIIlllIIIII.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll var0,
      String var1
   ) {
      // PX-RESTORE R2013: RVA 0xf8d94 calls JNI NewString(NULL, 0), even for null arguments.
      return new String();
   }

   public static String b(
      IIllIlllllIlllIIIlIIllIIlllIllllIllIIIIllIIIIIllIIlIlIlllllIlIIIllIlIllllIIIIlllIIIII.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll var0,
      String var1
   ) {
      // PX-RESTORE R2013: RVA 0xf8dd5 forwards only the private helper result to d(String).
      return IllIIIIIIIllIlIlIllIlIlllllllIlIIlIllIlIlIIIIlIlIllllIIIIIllIllIIlIIIllllIIlllllIIllI.d(a(var0, var1));
   }

   private static String a(File var0) {
      // PX-RESTORE R2016: JNIC RVA 0xf8f14. Capture d() once; its zero branch null-checks and also tests isFile().
      int var1 = llIIlIllllIllllIlIIIlllIllllIlllIlIllIIIIlIlIlllIIIllIIlllIIllllIlllIIIllIlIIIIIIIlll.d();
      if (var1 == 0 && var0 == null) {
         return null;
      }
      try {
         if (!java.util.Objects.requireNonNull(var0).exists() || (var1 == 0 && !var0.isFile())) {
            return null;
         }
      } catch (Exception var8) {
         // The native handler passes the exception through a(Throwable), which returns the same object, then rethrows it.
         a(var8);
         throw var8;
      }

      try {
         byte[] var2 = java.nio.file.Files.readAllBytes(var0.toPath());
         byte[] var3 = java.security.MessageDigest.getInstance("SHA-256").digest(var2);
         StringBuilder var4 = new StringBuilder(var3.length * 2);
         for (int var5 = 0; var5 < var3.length; var5++) {
            var4.append(String.format("%02x", Byte.valueOf(var3[var5])));
            // Nonzero gate returns after the first formatted byte; zero runs the full digest.
            if (var1 != 0) {
               break;
            }
         }
         return var4.toString();
      } catch (Exception var7) {
         System.err.println("Error hashing local pathfinder file: " + var7.getMessage());
         return null;
      }
   }

   public static File a(
      IIllIlllllIlllIIIlIIllIIlllIllllIllIIIIllIIIIIllIIlIlIlllllIlIIIllIlIllllIIIIlllIIIII.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll var0
   ) {
      // PX-RESTORE R2017: RVA 0xfb52b. Capture the resolver gate separately from the hash helper's gate.
      int var1 = llIIlIllllIllllIlIIIlllIllllIlllIlIllIIIIlIlIlllIIIllIIlllIIllllIlllIIIllIlIIIIIIIlll.d();
      File var2 = new File(IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl);
      if (var1 != 0) {
         String var3 = b(var0, a(var2));
         // States -80/-41 check the String directly against JsonObject; this edge never calls Gson.fromJson.
         Throwable var4;
         if (var3 == null) {
            // Null receiver takes five identity/rethrow edges before the parse diagnostic.
            var4 = a(a(a(a(a(new NullPointerException())))));
         } else {
            var4 = new ClassCastException("");
         }
         System.err.println("Error parsing/saving pathfinder response: " + var4.getMessage());
         return var2;
      }

      if (!var2.exists() && !var2.mkdirs()) {
         System.err.println("Failed to create pathfinder cache directory: " + var2.getAbsolutePath());
         return null;
      }
      File var5 = new File(var2, java.util.Objects.requireNonNull(var0).b() + ".dat");
      String var6 = b(var0, a(var5));
      if (var6 != null) {
         try {
            com.google.gson.JsonObject var7 = lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII.fromJson(var6, com.google.gson.JsonObject.class);
            if (var7 != null && !(var7.has("upToDate") && var7.get("upToDate").getAsBoolean())
               && var7.has("data") && !var7.get("data").isJsonNull()) {
               String var8 = var7.get("data").getAsString();
               byte[] var9 = java.util.Base64.getDecoder().decode(var8);
               try (java.io.FileOutputStream var10 = new java.io.FileOutputStream(var5)) {
                  var10.write(var9);
               }
               return var5;
            }
         } catch (Exception var11) {
            System.err.println("Error parsing/saving pathfinder response: " + var11.getMessage());
         }
      }
      return var5.exists() ? var5 : null;
   }

   public static void a() {
      // PX-RESTORE R2009: JNIC RVA 0x102279 submits the no-capture lambda and discards its Future.
      IIIlIIIIlIlIIllIIIIIlIlllIIIIlllIllllIllllIllllIIllllIlIIIlIlIIIIIIlllIIIlllIllIIIlII.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.a(
         IIllIlllllIlllIIIlIIllIIlllIllllIllIIIIllIIIIIllIIlIlIlllllIlIIIllIlIllllIIIIlllIIIII::lambda$init$0
      );
   }

   private static Throwable a(Throwable var0) {
      // PX-RESTORE R2013: RVA 0x104d96 returns the identical argument (including null).
      return var0;
   }

   // PX-RESTORE R2015: first UTF-16 code unit masked to one byte indexes the RVA 0x139880 dispatch table.
   private static final String polinex$cacheKeyMasks =
      "\312\120\276\172\212\116\006\342\174\236\324\376\365\256\104\366\037\300\017\325\113\267\217\340\014\326\323\137\040\157\136\131"
      + "\333\303\344\015\223\041\064\315\347\301\177\141\266\162\016\322\240\163\124\176\200\241\377\103\247\077\343\320\054\123\332\060"
      + "\076\244\245\302\171\367\100\034\207\115\045\127\271\110\027\066\243\277\117\246\020\237\372\355\363\274\055\030\351\053\226\305"
      + "\270\145\073\164\140\056\125\227\336\331\150\067\046\167\166\025\146\154\000\204\361\201\005\352\155\254\111\011\216\346\051\134"
      + "\213\070\316\042\360\052\224\173\151\024\251\063\004\265\230\147\153\321\330\260\130\203\304\205\021\317\341\043\362\033\121\313"
      + "\001\374\356\107\214\337\152\327\105\311\032\373\126\255\370\075\135\371\170\357\132\023\035\062\221\047\232\026\335\061\106\013"
      + "\233\261\050\065\012\375\007\353\112\234\242\252\102\211\002\142\156\235\354\122\250\220\262\210\160\314\206\350\074\264\175\031"
      + "\161\133\003\144\215\253\071\165\364\072\275\307\257\345\022\101\222\202\057\263\143\225\010\272\114\231\044\310\306\036\273\334";

   private static String a(int var0, int var1) {
      // PX-RESTORE R2015: RVA 0x104d9f. Even/odd key streams feed back the decrypted char.
      int slot = (var0 & 0xffff) ^ 0x39b9;
      if (b[slot] == null) {
         // JNI rejects a null receiver with an NPE without a detail message.
         char[] chars = java.util.Objects.requireNonNull(a[slot]).toCharArray();
         if (chars.length == 0) {
            // JNI GetCharArrayRegion checks the same one-code-unit read before entering the loop.
            throw new ArrayIndexOutOfBoundsException("Array region 0..1 out of bounds for length 0");
         }
         int mask = polinex$cacheKeyMasks.charAt(chars[0] & 0xff);
         int even = ((var1 & 0xff) - mask) & 0xff;
         int odd = (((var1 >>> 8) & 0xff) - mask) & 0xff;
         for (int i = 0; i < chars.length; i++) {
            if ((i & 1) == 0) {
               chars[i] = (char)(chars[i] ^ even);
               even = ((even >>> 3) | (even << 5)) ^ chars[i];
               even &= 0xff;
            } else {
               chars[i] = (char)(chars[i] ^ odd);
               odd = ((odd >>> 3) | (odd << 5)) ^ chars[i];
               odd &= 0xff;
            }
         }
         b[slot] = new String(chars).intern();
      }
      return b[slot];
   }

   private static kotlin.Unit lambda$init$0() {
      // PX-RESTORE R2010: JNIC RVA 0x10279f; the captured integer controls the loop tail.
      int v0 = llIIlIllllIllllIlIIIlllIllllIlllIlIllIIIIlIlIlllIIIllIIlllIIllllIlllIIIllIlIIIIIIIlll.c();
      for (llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll v1
         : llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll.a()) {
         try {
            a(v1);
         } catch (Exception v2) {
            System.err.println("Failed to initialize pathfinder cache for " + v1.b() + ": " + v2.getMessage());
         }
         if (v0 == 0) {
            break;
         }
      }
      return kotlin.Unit.INSTANCE;
   }

   static {
      JNICLoader.init();
      $jnicLoader();
      $jnicClinit();
   }

   public static enum llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll {
      // PX-RESTORE R2011: original <clinit> passes these labels to the String constructor.
      IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl("HUB"),
      lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII("DWARVEN_CAMP"),
      IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl("DWARVEN_MINES"),
      lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI("CRIMSON_ISLE"),
      IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII("PARK"),
      IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI("GALATEA"),
      IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll("BARN"),
      lIlIIllIIIIIIIIlIllIllIllIIIlIlllIlIlIllIlIIlllIllIIIllllllIlIlIIlIIIllIIIlIIlIIIIlll("MUSHROOM_DESERT"),
      IlIIlllIllIIlIlllIlIIlIIlIIIlllIIIllIlIllllllIlllIIIIIIlIlIIIIllIIlllIIlIlIIIIlllllII("SPIDER_DEN");

      private final String llIllIllIllllllIllIlIIIlIllIIlIlIllIllIllIIIllIIlIlIIIllllllllIllIlllllIlIIlIlIlllllI;

      public static IIllIlllllIlllIIIlIIllIIlllIllllIllIIIIllIIIIIllIIlIlIlllllIlIIIllIlIllllIIIIlllIIIII.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll[] a() {
         return (IIllIlllllIlllIIIlIIllIIlllIllllIllIIIIllIIIIIllIIlIlIlllllIlIIIllIlIllllIIIIlllIIIII.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll[])lIIIIIIlllIlllllIlllIllIIIlIlllIllIlIllIIIlllIlIllIlIllllllIIlIIlIlllIIIlIIIlIIlIlIIl.clone();
      }

      public static IIllIlllllIlllIIIlIIllIIlllIllllIllIIIIllIIIIIllIIlIlIlllllIlIIIllIlIllllIIIIlllIIIII.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll a(
         String var0
      ) {
         return Enum.valueOf(
            IIllIlllllIlllIIIlIIllIIlllIllllIllIIIIllIIIIIllIIlIlIlllllIlIIIllIlIllllIIIIlllIIIII.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll.class,
            var0
         );
      }

      private llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll(String var3) {
         this.llIllIllIllllllIllIlIIIlIllIIlIlIllIllIllIIIllIIlIlIIIllllllllIllIlllllIlIIlIlIlllllI = var3;
      }

      public String b() {
         return this.llIllIllIllllllIllIlIIIlIllIIlIlIllIllIllIIIllIIlIlIIIllllllllIllIlllllIlIIlIlIlllllI;
      }

      // $VF: Irreducible bytecode was duplicated to produce valid code
      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      private static final llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll[] lIIIIIIlllIlllllIlllIllIIIlIlllIllIlIllIIIlllIlIllIlIllllllIIlIIlIlllIIIlIIIlIIlIlIIl = new llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll[]{IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl, lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII, IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl, lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI, IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII, IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI, IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll, lIlIIllIIIIIIIIlIllIllIllIIIlIlllIlIlIllIlIIlllIllIIIllllllIlIlIIlIIIllIIIlIIlIIIIlll, IlIIlllIllIIlIlllIlIIlIIlIIIlllIIIllIlIllllllIlllIIIIIIlIlIIIIllIIlllIIlIlIIIIlllllII};
   
  // PX-FIX synth restored from jar bytecode
  // PX-FIX synth restored from jar bytecode: anewarray + getstatic*/aastore
  public static final me.octo.client.utils.IIllIlllllIlllIIIlIIllIIlllIllllIllIIIIllIIIIIllIIlIlIlllllIlIIIllIlIllllIIIIlllIIIII.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll[] c() { return new me.octo.client.utils.IIllIlllllIlllIIIlIIllIIlllIllllIllIIIIllIIIIIllIIlIlIlllllIlIIIllIlIllllIIIIlllIIIII.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll[] { IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl, lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII, IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl, lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI, IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII, IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI, IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll, lIlIIllIIIIIIIIlIllIllIllIIIlIlllIlIlIllIlIIlllIllIIIllllllIlIlIIlIIIllIIIlIIlIIIIlll, IlIIlllIllIIlIlllIlIIlIIlIIIlllIIIllIlIllllllIlllIIIIIIlIlIIIIllIIlllIIlIlIIIIlllllII }; }
}

   static void $jnicClinit() {
      // PX-RESTORE R2014: RVA 0x103447, including both UTF-16 seed segments and original field order.
      String[] pool = new String[15];
      int offset = polinex$expandCacheStrings(pool, 0,
         "\335\372\120\062\145\370\304\151\313\147\022\276\175\177\144\033\223\171\205\020\027\312\370\047\004\131\220\313\001\340\316\313\266\044\275\016\232\245\234\123"
         + "\250\247\004\351\146\303\156\055\053\202\366\117\336\160\026\241\326\232\005\044\326\375\124\310\044\236\340\305\035\027\360\122\000\255\206\170\274\025\217\271"
         + "\272\156\336\263\036\043\242\370\050\263\315\057\273\052\161\337\275\344\267\005\073\017\163\117\273\202\106\243\326\260\206\014\152\274\174\035\225\335\251\006"
         + "\045\040\267\235\030\144\175\325\347\254\311\244\250\376\321\131\027\263\335\247\227\076\141\302\304\341\353\251\126\014\162\276\325\203\012\332\264\023\200\127"
         + "\004\357\152\025\137\002\052\165\004\067\306\016\312\105\240\061\161\222\206\012\306\040\054\312\237\050\333\245\132\000\260\037\354\125\242\377\217\241\162\230"
         + "\306\271\074\216\171\112\034\276\050\305\201\052\024\301\072\261\372\302\343\131\032\150\014\101\165\126\265\167\246\016\307\130\026\303\263\323\320\252\076\005"
         + "\154\253\056\045\372\374\264\362\371\340\117\152\240\034\136\251\364\222\112\106\277\025\265\323\003\014\065\320\004\067\130\342\376\231\102\127\044\060\201\356"
         + "\206\007\273\165\173\374\025\076\304\010\301\166\303\341\303\303\344\143\004\352\273\232\007", 42, 0x32);
      polinex$expandCacheStrings(pool, offset,
         "\373\343\135\033\262\307\214\220\003\230\245\010\203\122\120\276\152\363\012\276", 11, 0x47);
      a = pool;
      b = new String[15];
      IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl =
         lIlIIIlIlIllllllIllllIIIIllIlllIIllIlllIlIIllIlllllllIllIIIIlIIIIIIIIllllIIIlllIlIlII.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII.gameDirectory.getAbsolutePath() + "/polinex/pathfind-cache";
      lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII = new Gson();
   }

   private static int polinex$expandCacheStrings(String[] pool, int slot, String seed, int length, int key) {
      // Original shared substring/decrypt/intern loop at 0x1038c2, 0x103bcb, 0x103eb9.
      int end = -1;
      do {
         char[] chars = seed.substring(end + 1, end + 1 + length).toCharArray();
         for (int i = 0; i < chars.length; i++) {
            int mask = switch (i % 7) {
               case 0 -> 0x43;
               case 1 -> 0x40;
               case 2 -> 0x68;
               case 3 -> 0x42;
               case 4 -> 0x58;
               case 5 -> 0x20;
               default -> 0x5b;
            };
            chars[i] = (char)(chars[i] ^ key ^ mask);
         }
         pool[slot++] = new String(chars).intern();
         end += length + 1;
         if (end < seed.length()) {
            length = seed.charAt(end);
         }
      } while (end < seed.length());
      return slot;
   }

    // PX-FIX JNIC placeholder (Phase 2: Ghidra restore)
    private static void $jnicLoader() {
    }
}
