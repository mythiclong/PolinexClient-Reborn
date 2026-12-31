package me.octo.client.utils.commission;

import dev.jnic.PdfVaZ.JNICLoader;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Locale;

public final class PolinexRoyalPigeonRecovery {
   private static long lastLogNanos;
   private static String lastLog;
   private static volatile long nextMoveAllowedNanos;

   private PolinexRoyalPigeonRecovery() {
   }

   public static boolean ensureRoyalPigeonHotbar() {
      Object var0;
      Object var1;
      int var2 = -1;
      int var3 = -1;
      try {
         var0 = Class.forName("net.minecraft.client.Minecraft").getMethod("getInstance").invoke(null);
         if (var0 == null || (var1 = getField(var0, "player")) == null) {
            return false;
         }

         Object var4 = invokeNoArgs(var1, "getInventory");
         if (var4 == null) {
            return false;
         }

         Method var5 = findIntMethod(var4.getClass(), "getItem");
         if (var5 == null) {
            return false;
         }

         for (int var6 = 0; var6 < 36; ++var6) {
            Object var7 = var5.invoke(var4, var6);
            if (var6 < 9 && var2 < 0 && isEmpty(var7)) {
               var2 = var6;
            }
            if (isRoyalPigeon(var7)) {
               if (var6 < 9) {
                  log("Royal Pigeon ready in hotbar slot " + var6);
                  return true;
               }
               var3 = var6;
               break;
            }
         }
      } catch (Exception var8) {
         nextMoveAllowedNanos = System.nanoTime() + 250000000L;
         log("Royal Pigeon recovery scan failed: " + var8.getClass().getSimpleName() + ": " + var8.getMessage());
         return false;
      }

      if (var3 < 0) {
         return false;
      }

      long var9 = System.nanoTime();
      if (var9 < nextMoveAllowedNanos) {
         return true;
      }

      // A true result records that the item exists, including while a failed swap is waiting for a retry.
      try {
         Object var11 = getField(var0, "gameMode");
         Object var12 = getField(var1, "inventoryMenu");
         if (var11 == null || var12 == null) {
            nextMoveAllowedNanos = var9 + 250000000L;
            log("Royal Pigeon found in inventory slot " + var3 + ", waiting for inventory controller");
            return true;
         }

         int var13 = getIntField(var12, "containerId", -1);
         if (var13 < 0) {
            nextMoveAllowedNanos = var9 + 250000000L;
            log("Royal Pigeon found in inventory slot " + var3 + ", waiting for container id");
            return true;
         }

         Class<?> var14 = Class.forName("net.minecraft.world.inventory.ClickType");
         Method var15 = findInventoryClick(var11.getClass(), var14, var1.getClass());
         if (var15 == null) {
            nextMoveAllowedNanos = var9 + 250000000L;
            log("Royal Pigeon found in inventory slot " + var3 + ", inventory SWAP method unavailable");
            return true;
         }

         if (var2 < 0) {
            var2 = 8;
         }
         Object var16 = var14.getField("SWAP").get(null);
         var15.invoke(var11, var13, var3, var2, var16, var1);
         nextMoveAllowedNanos = var9 + 350000000L;
         log("Moving Royal Pigeon from inventory slot " + var3 + " to hotbar slot " + var2);
      } catch (Exception var17) {
         nextMoveAllowedNanos = System.nanoTime() + 250000000L;
         log("Royal Pigeon recovery retry failed: " + var17.getClass().getSimpleName() + ": " + var17.getMessage());
      }

      return true;
   }

   public static boolean hasRoyalPigeonAnywhere() {
      try {
         Object var0 = Class.forName("net.minecraft.client.Minecraft").getMethod("getInstance").invoke(null);
         Object var1 = var0 == null ? null : getField(var0, "player");
         Object var2 = var1 == null ? null : invokeNoArgs(var1, "getInventory");
         if (var2 == null) {
            return false;
         }

         Method var3 = findIntMethod(var2.getClass(), "getItem");
         if (var3 != null) {
            for (int var4 = 0; var4 < 36; ++var4) {
               if (isRoyalPigeon(var3.invoke(var2, var4))) {
                  return true;
               }
            }
         }
      } catch (Exception var5) {
         // The read-only check does not schedule retries or emit recovery logs.
         return false;
      }
      return false;
   }

   private static Method findInventoryClick(Class<?> var0, Class<?> var1, Class<?> var2) {
      for (Class<?> var3 = var0; var3 != null; var3 = var3.getSuperclass()) {
         for (Method var4 : var3.getDeclaredMethods()) {
            Class<?>[] var5 = var4.getParameterTypes();
            if (var5.length == 5 && var5[0] == int.class && var5[1] == int.class && var5[2] == int.class
               && (var5[3].isAssignableFrom(var1) || var1.isAssignableFrom(var5[3]))
               && (var5[4].isAssignableFrom(var2) || var2.isAssignableFrom(var5[4]))) {
               var4.trySetAccessible();
               return var4;
            }
         }
      }

      for (Method var6 : var0.getMethods()) {
         Class<?>[] var7 = var6.getParameterTypes();
         if (var7.length == 5 && var7[0] == int.class && var7[1] == int.class && var7[2] == int.class
            && (var7[3].isAssignableFrom(var1) || var1.isAssignableFrom(var7[3]))) {
            return var6;
         }
      }
      return null;
   }

   private static Method findIntMethod(Class<?> var0, String var1) {
      for (Class<?> var2 = var0; var2 != null; var2 = var2.getSuperclass()) {
         try {
            Method var3 = var2.getDeclaredMethod(var1, int.class);
            var3.trySetAccessible();
            return var3;
         } catch (NoSuchMethodException var4) {
            // Continue the search in the superclass.
         }
      }
      return null;
   }

   private static boolean isRoyalPigeon(Object var0) {
      if (isEmpty(var0)) {
         return false;
      }

      try {
         Object var1 = invokeNoArgs(var0, "getHoverName");
         Object var2 = var1 == null ? null : invokeNoArgs(var1, "getString");
         if (var2 != null && stripFormatting(var2.toString()).toLowerCase(Locale.ROOT).contains("royal pigeon")) {
            return true;
         }
      } catch (Exception var3) {
         // When a hover name cannot be read the raw item string is still inspected.
      }

      String var4 = var0.toString().toLowerCase(Locale.ROOT);
      return var4.contains("royal pigeon") || var4.contains("royal_pigeon");
   }

   private static boolean isEmpty(Object var0) {
      if (var0 == null) {
         return true;
      }
      try {
         Method var1 = findNoArgMethod(var0.getClass(), "isEmpty");
         return var1 == null || Boolean.TRUE.equals(var1.invoke(var0));
      } catch (Exception var2) {
         return true;
      }
   }

   private static String stripFormatting(String var0) {
      StringBuilder var1 = new StringBuilder();
      for (int var2 = 0; var2 < var0.length(); ++var2) {
         char var3 = var0.charAt(var2);
         if (var3 == '\u00a7' && var2 + 1 < var0.length()) {
            ++var2;
         } else {
            var1.append(var3);
         }
      }
      return var1.toString();
   }

   private static Object invokeNoArgs(Object var0, String var1) throws Exception {
      Method var2 = findNoArgMethod(var0.getClass(), var1);
      return var2 == null ? null : var2.invoke(var0);
   }

   private static Method findNoArgMethod(Class<?> var0, String var1) {
      for (Class<?> var3 = var0; var3 != null; var3 = var3.getSuperclass()) {
         try {
            Method var4 = var3.getDeclaredMethod(var1);
            var4.trySetAccessible();
            return var4;
         } catch (NoSuchMethodException var5) {
            // Continue the search in the superclass.
         }
      }
      try {
         return var0.getMethod(var1);
      } catch (NoSuchMethodException var6) {
         return null;
      }
   }

   private static Object getField(Object var0, String var1) throws Exception {
      for (Class<?> var3 = var0.getClass(); var3 != null; var3 = var3.getSuperclass()) {
         try {
            Field var4 = var3.getDeclaredField(var1);
            var4.setAccessible(true);
            return var4.get(var0);
         } catch (NoSuchFieldException var5) {
            // Continue the search in the superclass.
         }
      }
      return null;
   }

   private static int getIntField(Object var0, String var1, int var2) {
      try {
         Object var3 = getField(var0, var1);
         return var3 instanceof Number ? ((Number)var3).intValue() : var2;
      } catch (Exception var4) {
         return var2;
      }
   }

   private static void log(String var0) {
      long var1 = System.nanoTime();
      if (!var0.equals(lastLog) || var1 - lastLogNanos >= 2000000000L) {
         lastLog = var0;
         lastLogNanos = var1;
         System.out.println("[PNX Royal Pigeon] " + var0);
      }
   }

   static void $jnicClinit() {
      lastLog = "";
   }

   public static void $jnicLoader() {
      JNICLoader.init();
   }

   static {
      $jnicLoader();
      $jnicClinit();
   }
}
