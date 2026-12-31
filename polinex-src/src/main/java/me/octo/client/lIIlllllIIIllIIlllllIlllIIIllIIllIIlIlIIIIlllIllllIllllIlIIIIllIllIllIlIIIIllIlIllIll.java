package me.octo.client;

import org.jetbrains.annotations.NotNull;

public interface lIIlllllIIIllIIlllllIlllIIIllIIllIIlIlIIIIlllIllllIllllIlIIIIllIllIllIlIIIIllIlIllIll {
   float a();

   void a(float var1);

   float b();

   void b(float var1);

   float c();

   void c(float var1);

   float d();

   void d(float var1);

   void a(float var1, float var2, float var3);

   void e();

   default boolean a(float var1, float var2) {
      return lIIlllllIIIllIIlllllIlllIIIllIIllIIlIlIIIIlllIllllIllllIlIIIIllIllIllIlIIIIllIlIllIll.a(this, var1, var2);
   }

   default boolean a(float var1, float var2, int var3) {
      return false;
   }

   public static final class llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll {
      @Deprecated
      public static boolean a(@NotNull lIIlllllIIIllIIlllllIlllIIIllIIllIIlIlIIIIlllIllllIllllIlIIIIllIllIllIlIIIIllIlIllIll var0, float var1, float var2) {
         return lIIlllllIIIllIIlllllIlllIIIllIIllIIlIlIIIIlllIllllIllllIlIIIIllIllIllIlIIIIllIlIllIll.a(var0, var1, var2);
      }

      @Deprecated
      public static boolean a(
         @NotNull lIIlllllIIIllIIlllllIlllIIIllIIllIIlIlIIIIlllIllllIllllIlIIIIllIllIllIlIIIIllIlIllIll var0, float var1, float var2, int var3
      ) {
         return lIIlllllIIIllIIlllllIlllIIIllIIllIIlIlIIIIlllIllllIllllIlIIIIllIllIllIlIIIIllIlIllIll.a(var0, var1, var2, var3);
      }
   }

   // Both compatibility entries call the interface default directly, even for a button with its own callback.
   public static boolean a(me.octo.client.lIIlllllIIIllIIlllllIlllIIIllIIllIIlIlIIIIlllIllllIllllIlIIIIllIllIllIlIIIIllIlIllIll p1, float p2, float p3) {
      if (p1 == null) {
         return p1.a(p2, p3);
      }
      int[] guard = IlIlIllIlIlllIllIlIIIIllIIIIIIIIlIlllllIlIlllIIIlIllIIIllIlIIlllllIllllIIllIllllIllII.f();
      float left = p1.a();
      if (guard != null) {
         return p2 != left;
      }
      return p2 >= left && p2 <= p1.a() + p1.c() && p3 >= p1.b() && p3 <= p1.b() + p1.d();
   }

   public static boolean a(me.octo.client.lIIlllllIIIllIIlllllIlllIIIllIIllIIlIlIIIIlllIllllIllllIlIIIIllIllIllIlIIIIllIlIllIll p1, float p2, float p3, int p4) {
      return p1 == null ? p1.a(p2, p3, p4) : false;
   }
}
