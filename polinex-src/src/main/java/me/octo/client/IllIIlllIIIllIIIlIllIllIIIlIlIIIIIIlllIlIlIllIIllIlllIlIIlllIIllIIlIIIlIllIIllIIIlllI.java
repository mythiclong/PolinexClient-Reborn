package me.octo.client;

import net.minecraft.client.gui.GuiGraphicsExtractor;
import org.jetbrains.annotations.NotNull;

public interface IllIIlllIIIllIIIlIllIllIIIlIlIIIIIIlllIlIlIllIIllIlllIlIIlllIIllIIlIIIlIllIIllIIIlllI
   extends llIIIlIIlllIlIlllllIIIlIlIIIllIIIIllIlIIIIIIIIlIllIIlIIllIlIIlllIlIIlIlIIIIIlIlIlIlIl {
   boolean a(
      @NotNull GuiGraphicsExtractor var1,
      @NotNull llIlllIIIIIlllIIlIllllIIlIllIllIIllllIIllllllIIIllIIlIIllIllIIlIlllllllIIIlIlIIIlIlll var2,
      int var3,
      int var4
   );

   // Only a null receiver uses the interface call, retaining the JVM diagnostic.
   public static void a(IllIIlllIIIllIIIlIllIllIIIlIlIIIIIIlllIlIlIllIIllIlllIlIIlllIIllIIlIIIlIllIIllIIIlllI var0) {
      if (var0 == null) {
         var0.d();
         return;
      }
      llIIIlIIlllIlIlllllIIIlIlIIIllIIIIllIlIIIIIIIIlIllIIlIIllIlIIlllIlIIlIlIIIIIlIlIlIlIl.a(var0);
   }

   public static void a(IllIIlllIIIllIIIlIllIllIIIlIlIIIIIIlllIlIlIllIIllIlllIlIIlllIIllIIlIIIlIllIIllIIIlllI var0, char var1, int var2) {
      if (var0 == null) {
         var0.a(var1, var2);
         return;
      }
      llIIIlIIlllIlIlllllIIIlIlIIIllIIIIllIlIIIIIIIIlIllIIlIIllIlIIlllIlIIlIlIIIIIlIlIlIlIl.a(var0, var1, var2);
   }

   public static boolean a(
      IllIIlllIIIllIIIlIllIllIIIlIlIIIIIIlllIlIlIllIIllIlllIlIIlllIIllIIlIIIlIllIIllIIIlllI var0,
      int var1,
      int var2,
      int var3,
      int var4,
      int var5,
      int var6
   ) {
      if (var0 == null) {
         return var0.a(var1, var2, var3, var4, var5, var6);
      }
      return llIIIlIIlllIlIlllllIIIlIlIIIllIIIIllIlIIIIIIIIlIllIIlIIllIlIIlllIlIIlIlIIIIIlIlIlIlIl.a(var0, var1, var2, var3, var4, var5, var6);
   }

   public static final class llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll {
      @Deprecated
      public static void a(@NotNull IllIIlllIIIllIIIlIllIllIIIlIlIIIIIIlllIlIlIllIIllIlllIlIIlllIIllIIlIIIlIllIIllIIIlllI var0, char var1, int var2) {
         IllIIlllIIIllIIIlIllIllIIIlIlIIIIIIlllIlIlIllIIllIlllIlIIlllIIllIIlIIIlIllIIllIIIlllI.a(var0, var1, var2);
      }

      @Deprecated
      public static void a(@NotNull IllIIlllIIIllIIIlIllIllIIIlIlIIIIIIlllIlIlIllIIllIlllIlIIlllIIllIIlIIIlIllIIllIIIlllI var0) {
         IllIIlllIIIllIIIlIllIllIIIlIlIIIIIIlllIlIlIllIIllIlllIlIIlllIIllIIlIIIlIllIIllIIIlllI.a(var0);
      }

      @Deprecated
      public static boolean a(
         @NotNull IllIIlllIIIllIIIlIllIllIIIlIlIIIIIIlllIlIlIllIIllIlllIlIIlllIIllIIlIIIlIllIIllIIIlllI var0,
         int var1,
         int var2,
         int var3,
         int var4,
         int var5,
         int var6
      ) {
         return IllIIlllIIIllIIIlIllIllIIIlIlIIIIIIlllIlIlIllIIllIlllIlIIlllIIllIIlIIIlIllIIllIIIlllI.a(var0, var1, var2, var3, var4, var5, var6);
      }
   }
}
