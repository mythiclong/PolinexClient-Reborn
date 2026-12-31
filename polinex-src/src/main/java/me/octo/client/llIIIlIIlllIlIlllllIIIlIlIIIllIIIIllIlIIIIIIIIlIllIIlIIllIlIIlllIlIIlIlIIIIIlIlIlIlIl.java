package me.octo.client;

import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import org.jetbrains.annotations.NotNull;

public interface llIIIlIIlllIlIlllllIIIlIlIIIllIIIIllIlIIIIIIIIlIllIIlIIllIlIIlllIlIIlIlIIIIIlIlIlIlIl
   extends IlIIlIIIlIIlIlIIlllIlllIIIlIlIllIllIIIlIlIllIIlIIIlIIllIlllIIllIIIIlIlIlllIllllllIIII {
   @Override
   default void a(char var1, int var2) {
   }

   // The static Kotlin bridges call defaults with invokespecial, even on overrides.
   private void b() {
      IlIIlIIIlIIlIlIIlllIlllIIIlIlIllIllIIIlIlIllIIlIIIlIIllIlllIIllIIIIlIlIlllIllllllIIII.super.d();
   }

   private boolean b(int var1, int var2, int var3, int var4, int var5, int var6) {
      return IlIIlIIIlIIlIlIIlllIlllIIIlIlIllIllIIIlIlIllIIlIIIlIIllIlllIIllIIIIlIlIlllIllllllIIII.super.a(var1, var2, var3, var4, var5, var6);
   }

   // a(CI)V belongs to this interface. Java has no super syntax for that call.
   @SuppressWarnings("unchecked")
   private <T extends Throwable> void b(char var1, int var2) throws T {
      try {
         MethodHandles.lookup().findSpecial(
            llIIIlIIlllIlIlllllIIIlIlIIIllIIIIllIlIIIIIIIIlIllIIlIIllIlIIlllIlIIlIlIIIIIlIlIlIlIl.class,
            "a",
            MethodType.methodType(void.class, char.class, int.class),
            llIIIlIIlllIlIlllllIIIlIlIIIllIIIIllIlIIIIIIIIlIllIIlIIllIlIIlllIlIIlIlIIIIIlIlIlIlIl.class
         ).invokeExact(this, var1, var2);
      } catch (Throwable var3) {
         throw (T)var3;
      }
   }

   // Only a null receiver uses the interface call, retaining the JVM diagnostic.
   public static void a(llIIIlIIlllIlIlllllIIIlIlIIIllIIIIllIlIIIIIIIIlIllIIlIIllIlIIlllIlIIlIlIIIIIlIlIlIlIl var0) {
      if (var0 == null) {
         var0.d();
         return;
      }
      var0.b();
   }

   public static void a(llIIIlIIlllIlIlllllIIIlIlIIIllIIIIllIlIIIIIIIIlIllIIlIIllIlIIlllIlIIlIlIIIIIlIlIlIlIl var0, char var1, int var2) {
      if (var0 == null) {
         var0.a(var1, var2);
         return;
      }
      var0.b(var1, var2);
   }

   public static boolean a(
      llIIIlIIlllIlIlllllIIIlIlIIIllIIIIllIlIIIIIIIIlIllIIlIIllIlIIlllIlIIlIlIIIIIlIlIlIlIl var0,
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
      return var0.b(var1, var2, var3, var4, var5, var6);
   }

   public static final class llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll {
      private static boolean IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl;

      @Deprecated
      public static void a(@NotNull llIIIlIIlllIlIlllllIIIlIlIIIllIIIIllIlIIIIIIIIlIllIIlIIllIlIIlllIlIIlIlIIIIIlIlIlIlIl var0, char var1, int var2) {
         llIIIlIIlllIlIlllllIIIlIlIIIllIIIIllIlIIIIIIIIlIllIIlIIllIlIIlllIlIIlIlIIIIIlIlIlIlIl.a(var0, var1, var2);
      }

      @Deprecated
      public static void a(@NotNull llIIIlIIlllIlIlllllIIIlIlIIIllIIIIllIlIIIIIIIIlIllIIlIIllIlIIlllIlIIlIlIIIIIlIlIlIlIl var0) {
         llIIIlIIlllIlIlllllIIIlIlIIIllIIIIllIlIIIIIIIIlIllIIlIIllIlIIlllIlIIlIlIIIIIlIlIlIlIl.a(var0);
      }

      @Deprecated
      public static boolean a(
         @NotNull llIIIlIIlllIlIlllllIIIlIlIIIllIIIIllIlIIIIIIIIlIllIIlIIllIlIIlllIlIIlIlIIIIIlIlIlIlIl var0,
         int var1,
         int var2,
         int var3,
         int var4,
         int var5,
         int var6
      ) {
         return llIIIlIIlllIlIlllllIIIlIlIIIllIIIIllIlIIIIIIIIlIllIIlIIllIlIIlllIlIIlIlIIIIIlIlIlIlIl.a(var0, var1, var2, var3, var4, var5, var6);
      }

      public static void b(boolean var0) {
         IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl = var0;
      }

      public static boolean b() {
         return IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl;
      }

      public static boolean c() {
         boolean var0 = b();
         return !var0;
      }

      static {
         if (c()) {
            b(true);
         }
      }
   }
}
