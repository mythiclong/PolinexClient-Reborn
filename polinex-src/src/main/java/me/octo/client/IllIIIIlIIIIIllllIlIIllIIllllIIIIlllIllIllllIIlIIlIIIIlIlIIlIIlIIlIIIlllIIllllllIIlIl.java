package me.octo.client;

import kotlin.jvm.internal.Reflection;
import org.jetbrains.annotations.NotNull;

public interface IllIIIIlIIIIIllllIlIIllIIllllIIIIlllIllIllllIIlIIlIIIIlIlIIlIIlIIlIIIlllIIllllllIIlIl {
   String a = "UnknownAction".intern();

   void a(@NotNull lllIlIIlIIIIlIlIlIllllllIIIllllIIlIllIIllllllIIlIllIllIllllllllIIlIIIIIlIIllllIlllIlI var1);

   default boolean a() {
      return false;
   }

   @NotNull
   default String b() {
      String var1 = lllIlIIlIIIIlIlIlIllllllIIIllllIIlIllIIllllllIIlIllIllIllllllllIIlIIIIIlIIllllIlllIlI.r();
      if (var1 != null) {
         String var10000 = Reflection.getOrCreateKotlinClass(this.getClass()).getSimpleName();
         if (var10000 != null) {
            return var10000;
         }
      }

      return a;
   }

   public static boolean a(IllIIIIlIIIIIllllIlIIllIIllllIIIIlllIllIllllIIlIIlIIIIlIlIIlIIlIIlIIIlllIIllllllIIlIl arg0) {
      // The original invokespecial selects the default at offsets 0..1, even on an overriding type.
      if (arg0 == null) {
         return arg0.a();
      }

      return false;
   }

   @NotNull
   public static String b(IllIIIIlIIIIIllllIlIIllIIllllIIIIlllIllIllllIIlIIlIIIIlIlIIlIIlIIlIIIlllIIllllllIIlIl arg0) {
      // The bridge takes the interface body, never a receiver override.
      if (arg0 == null) {
         return arg0.b();
      }

      String var1 = lllIlIIlIIIIlIlIlIllllllIIIllllIIlIllIIllllllIIlIllIllIllllllllIIlIIIIIlIIllllIlllIlI.r();
      if (var1 != null) {
         String var10000 = Reflection.getOrCreateKotlinClass(arg0.getClass()).getSimpleName();
         if (var10000 != null) {
            return var10000;
         }
      }

      return a;
   }


   public static final class llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll {
      @Deprecated
      public static boolean a(@NotNull IllIIIIlIIIIIllllIlIIllIIllllIIIIlllIllIllllIIlIIlIIIIlIlIIlIIlIIlIIIlllIIllllllIIlIl var0) {
         return IllIIIIlIIIIIllllIlIIllIIllllIIIIlllIllIllllIIlIIlIIIIlIlIIlIIlIIlIIIlllIIllllllIIlIl.a(var0);
      }

      @Deprecated
      @NotNull
      public static String b(@NotNull IllIIIIlIIIIIllllIlIIllIIllllIIIIlllIllIllllIIlIIlIIIIlIlIIlIIlIIlIIIlllIIllllllIIlIl var0) {
         return IllIIIIlIIIIIllllIlIIllIIllllIIIIlllIllIllllIIlIIlIIIIlIlIIlIIlIIlIIIlllIIllllllIIlIl.b(var0);
      }
   }
}
