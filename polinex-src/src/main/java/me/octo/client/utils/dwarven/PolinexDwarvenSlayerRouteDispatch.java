package me.octo.client.utils.dwarven;

import dev.jnic.PdfVaZ.JNICLoader;
import java.lang.reflect.Method;

public final class PolinexDwarvenSlayerRouteDispatch {
   private static volatile Class<?> blockPosClass;
   private static volatile Method getX;
   private static volatile Method getY;
   private static volatile Method getZ;

   private PolinexDwarvenSlayerRouteDispatch() {
   }

   public static boolean isGoblinTarget(Object var0) {
      if (var0 == null) {
         return false;
      }
      try {
         ensureAccess(var0.getClass());
         return ((Number)getX.invoke(var0)).intValue() == 5
            && ((Number)getY.invoke(var0)).intValue() == 127
            && ((Number)getZ.invoke(var0)).intValue() == 151;
      } catch (Exception failure) {
         // The original predicate rejects objects without readable coordinates and retains the last valid cache.
         return false;
      }
   }

   private static void ensureAccess(Class<?> var0) throws Exception {
      if (blockPosClass == var0 && getX != null && getY != null && getZ != null) {
         return;
      }
      Method var1 = findNoArg(var0, "getX");
      Method var2 = findNoArg(var0, "getY");
      Method var3 = findNoArg(var0, "getZ");
      if (var1 == null || var2 == null || var3 == null) {
         throw new NoSuchMethodException("BlockPos coordinate accessors");
      }
      var1.setAccessible(true);
      var2.setAccessible(true);
      var3.setAccessible(true);
      getX = var1;
      getY = var2;
      getZ = var3;
      blockPosClass = var0;
   }

   private static Method findNoArg(Class<?> var0, String var1) {
      for (Class<?> var2 = var0; var2 != null; var2 = var2.getSuperclass()) {
         try {
            return var2.getDeclaredMethod(var1);
         } catch (NoSuchMethodException var3) {
            // The next superclass may declare the coordinate getter.
         }
      }

      return null;
   }

   public static void $jnicLoader() {
      JNICLoader.init();
   }

   static {
      $jnicLoader();
   }
}
