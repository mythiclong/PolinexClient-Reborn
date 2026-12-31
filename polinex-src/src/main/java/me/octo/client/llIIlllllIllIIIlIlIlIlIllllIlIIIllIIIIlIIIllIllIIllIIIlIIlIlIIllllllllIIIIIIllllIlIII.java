package me.octo.client;

import org.jetbrains.annotations.NotNull;

public interface llIIlllllIllIIIlIlIlIlIllllIlIIIllIIIIlIIIllIllIIllIIIlIIlIlIIllllllllIIIIIIllllIlIII
   extends IlllllIIllIlIIIlIlIIIIllIIlllIIIlIllIlIIIlIIIlIIIIlllIlllIlIlIllIIlIIlIlIIIlIIIllIlll {
   boolean D();

   void E();

   @NotNull
   @Override
   lIIIIlIIllIIlIlIIlIllIIllIIIlIllIIllIIIlIlIllIlIlIIlIlIIlIIlIIlIlIlIllllIIIllIIlIIIll f();

   @NotNull
   String[] F();

   // Kotlin calls the interface default directly. The null branch preserves the JVM's receiver diagnostic.
   public static boolean a(llIIlllllIllIIIlIlIlIlIllllIlIIIllIIIIlIIIllIllIIllIIIlIIlIlIIllllllllIIIIIIllllIlIII var0) {
      return var0 == null ? var0.b() : IlllllIIllIlIIIlIlIIIIllIIlllIIIlIllIlIIIlIIIlIIIIlllIlllIlIlIllIIlIIlIlIIIlIIIllIlll.a(var0);
   }

   public static boolean b(llIIlllllIllIIIlIlIlIlIllllIlIIIllIIIIlIIIllIllIIllIIIlIIlIlIIllllllllIIIIIIllllIlIII var0) {
      return var0 == null ? var0.c() : IlllllIIllIlIIIlIlIIIIllIIlllIIIlIllIlIIIlIIIlIIIIlllIlllIlIlIllIIlIIlIlIIIlIIIllIlll.b(var0);
   }

   public static IlIIIIIlIIlIIIIlIlIIllIlllIlllIllIlIlIllllIIllIIIIllIllIlIlIIIIIIIIIlIlIIlIlIlIlIllIl c(llIIlllllIllIIIlIlIlIlIllllIlIIIllIIIIlIIIllIllIIllIIIlIIlIlIIllllllllIIIIIIllllIlIII var0) {
      return var0 == null ? var0.h() : IlllllIIllIlIIIlIlIIIIllIIlllIIIlIllIlIIIlIIIlIIIIlllIlllIlIlIllIIlIIlIlIIIlIIIllIlll.d(var0);
   }

   public static final class llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll {
      @Deprecated
      public static boolean a(@NotNull llIIlllllIllIIIlIlIlIlIllllIlIIIllIIIIlIIIllIllIIllIIIlIIlIlIIllllllllIIIIIIllllIlIII var0) {
         return llIIlllllIllIIIlIlIlIlIllllIlIIIllIIIIlIIIllIllIIllIIIlIIlIlIIllllllllIIIIIIllllIlIII.a(var0);
      }

      @Deprecated
      public static boolean b(@NotNull llIIlllllIllIIIlIlIlIlIllllIlIIIllIIIIlIIIllIllIIllIIIlIIlIlIIllllllllIIIIIIllllIlIII var0) {
         return llIIlllllIllIIIlIlIlIlIllllIlIIIllIIIIlIIIllIllIIllIIIlIIlIlIIllllllllIIIIIIllllIlIII.b(var0);
      }

      @Deprecated
      @NotNull
      public static IlIIIIIlIIlIIIIlIlIIllIlllIlllIllIlIlIllllIIllIIIIllIllIlIlIIIIIIIIIlIlIIlIlIlIlIllIl c(
         @NotNull llIIlllllIllIIIlIlIlIlIllllIlIIIllIIIIlIIIllIllIIllIIIlIIlIlIIllllllllIIIIIIllllIlIII var0
      ) {
         return llIIlllllIllIIIlIlIlIlIllllIlIIIllIIIIlIIIllIllIIllIIIlIIlIlIIllllllllIIIIIIllllIlIII.c(var0);
      }
   }
}
