package me.octo.client.utils.commission;

import dev.jnic.PdfVaZ.JNICLoader;
import java.lang.reflect.Field;

public final class PolinexDwarvenClaimPriorityGuard {
   private static final long CLAIM_HOLD_NANOS = 6000000000L;
   private static volatile long forceClaimUntilNanos;
   private static volatile long lastLogNanos;
   private static volatile String lastLog;

   private PolinexDwarvenClaimPriorityGuard() {
   }

   public static boolean begin() {
      if (!PolinexRoyalPigeonRecovery.ensureRoyalPigeonHotbar()) {
         return false;
      }

      forceClaimUntilNanos = System.nanoTime() + CLAIM_HOLD_NANOS;
      log("holding Royal Pigeon reward-claim state until the reward screen opens");
      return true;
   }

   public static boolean shouldForceClaimState() {
      if (System.nanoTime() >= forceClaimUntilNanos) {
         return false;
      }

      try {
         Object var0 = Class.forName("net.minecraft.client.Minecraft").getMethod("getInstance").invoke(null);
         if (var0 == null || readField(var0, "player") == null) {
            clear();
            return false;
         }
         if (readField(var0, "screen") != null) {
            clear();
            log("reward screen detected; releasing forced Royal Pigeon claim state");
            return false;
         }

         PolinexRoyalPigeonRecovery.ensureRoyalPigeonHotbar();
      } catch (Exception var1) {
         // The original keeps the hold when the client lookup itself fails.
         return true;
      }

      return true;
   }

   public static void clear() {
      forceClaimUntilNanos = 0L;
   }

   private static Object readField(Object var0, String var1) throws Exception {
      for (Class<?> var2 = var0.getClass(); var2 != null; var2 = var2.getSuperclass()) {
         try {
            Field var3 = var2.getDeclaredField(var1);
            var3.trySetAccessible();
            return var3.get(var0);
         } catch (NoSuchFieldException var4) {
            // Continue the search in the superclass.
         }
      }
      return null;
   }

   private static void log(String var0) {
      long var1 = System.nanoTime();
      if (!var0.equals(lastLog) || var1 - lastLogNanos >= 2000000000L) {
         lastLog = var0;
         lastLogNanos = var1;
         System.out.println("[PNX Royal Pigeon] " + var0);
      }
   }

   public static void $jnicLoader() {
      JNICLoader.init();
   }

   static {
      $jnicLoader();
   }
}
