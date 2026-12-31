package me.octo.client;

import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import me.octo.client.utils.player.IIIlllIIIIIlIIllIllIlllllIIlllIIlllIlIIllIllllllIlIllllllIIlIlllllIlIlIIIlIlllIIlllIl;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class lllIIIllIIlIIllIIIIIIlIIlllIIIIlIIIIIIIIIIllIIIlIlIlIllllIIIIllIlllIIIIlIIllIIIlllIII
   implements lllIIllIlllIIlllllllIIlIllllllIIlIlIIlIIIlIlllIllIlIlIlIllllIlIlIIllIlIIIlIllllIlIllI,
   IlIIIIIlIIlIIIIlIlIIllIlllIlllIllIlIlIllllIIllIIIIllIllIlIlIIIIIIIIIlIlIIlIlIlIlIllIl {
   @NotNull
   public static lllIIIllIIlIIllIIIIIIlIIlllIIIIlIIIIIIIIIIllIIIlIlIlIllllIIIIllIlllIIIIlIIllIIIlllIII.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII;
   @NotNull
   private final lIlIlllllllIIlIlIlllIIllIlllllIlllllllllIIlIlllIlIlIllIlIlIIlIlIIIllllllIIIlIIllllIIl IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl;
   private final int lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI;
   private final int IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII;
   private final int IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI;
   private final int IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll;
   private final float lIlIIllIIIIIIIIlIllIllIllIIIlIlllIlIlIllIlIIlllIllIIIllllllIlIlIIlIIIllIIIlIIlIIIIlll;
   @NotNull
   private final Lazy IlIIlllIllIIlIlllIlIIlIIlIIIlllIIIllIlIllllllIlllIIIIIIlIlIIIIllIIlllIIlIlIIIIlllllII;
   @NotNull
   private static HashMap<String, lllIIIllIIlIIllIIIIIIlIIlllIIIIlIIIIIIIIIIllIIIlIlIlIllllIIIIllIlllIIIIlIIllIIIlllIII.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI> llIllIllIllllllIllIlIIIlIllIIlIlIllIllIllIIIllIIlIlIIIllllllllIllIlllllIlIIlIlIlllllI;
   private static float lIIIIIIlllIlllllIlllIllIIIlIlllIllIlIllIIIlllIlIllIlIllllllIIlIIlIlllIIIlIIIlIIlIlIIl;
   private static float lllIlIIIIIllIIIIlllIlllIIIlllIllllIIIlIIlIlIIlllIIIIIlIllIlIlIlllIlIIlllIIlIlIIlllIlI;
   private static String[] d;
   private static String[] e;

   public lllIIIllIIlIIllIIIIIIlIIlllIIIIlIIIIIIIIIIllIIIlIlIlIllllIIIIllIlllIIIIlIIllIIIlllIII(
      @NotNull lIlIlllllllIIlIlIlllIIllIlllllIlllllllllIIlIlllIlIlIllIlIlIIlIlIIIllllllIIIlIIllllIIl var1
   ) {
      short var10001 = 5973;
      short var10002 = -3108;
      Intrinsics.checkNotNullParameter(var1, "setting");
      super();
      this.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl = var1;
      this.lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI = 24;
      this.IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII = 2;
      this.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI = 110;
      this.IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll = 20;
      this.lIlIIllIIIIIIIIlIllIllIllIIIlIlllIlIlIllIlIIlllIllIIIllllllIlIlIIlIIIllIIIlIIlIIIIlll = 26.0F;
      this.IlIIlllIllIIlIlllIlIIlIIlIIIlllIIIllIlIllllllIlllIIIIIIlIlIIIIllIIlllIIlIlIIIIlllllII = LazyKt.lazy(
         () -> a(this)
      );
   }


   private final float k() {
      return IllIIIlIIIIllIIlIlIIIlllIIllllIllllllIlIlIlIIlllIlIlIllllIIlIlIIlIIIlIIIIlIIlIIIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl
         .aq();
   }

   private final int l() {
      Lazy var1 = this.IlIIlllIllIIlIlllIlIIlIIlIIIlllIIIllIlIllllllIlllIIIIIIlIlIIIIllIIlllIIlIlIIIIlllllII;
      return ((Number)var1.getValue()).intValue();
   }

   @NotNull
   @Override
   public String f() {
      String var10000 = this.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl.Z();
      short var10001 = 5972;
      short var10002 = -6502;
      return var10000 + "_dropdown";
   }

   private final float m() {
      Object var12 = null; // PX-FIX
      String[] var10000 = lllIIllIlllIIlllllllIIlIllllllIIlIlIIlIIIlIlllIllIlIlIlIllllIlIlIIllIlIIIlIllllIlIllI.IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll.e();
      String var2 = this.f();
      String[] var1 = var10000;
      if (var1 != null) {
         lllIIIllIIlIIllIIIIIIlIIlllIIIIlIIIIIIIIIIllIIIlIlIlIllllIIIIllIlllIIIIlIIllIIIlllIII.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI var10 = llIllIllIllllllIllIlIIIlIllIIlIlIllIllIllIIIllIIlIlIIIllllllllIllIlllllIlIIlIlIlllllI.get(
            var2
         );
         if (var10 != null) {
            lllIIIllIIlIIllIIIIIIlIIlllIIIIlIIIIIIIIIIllIIIlIlIlIllllIIIIllIlllIIIIlIIllIIIlllIII.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI var3;
            label36: {
               var3 = var10;
               long var4 = System.currentTimeMillis();
               float var6 = (float)(var4 - var3.b());
               float var7 = RangesKt.coerceIn(var6 / 250.0F, 0.0F, 1.0F);
               float var8 = IIIlllIIIIIlIIllIllIlllllIIlllIIlllIlIIllIllllllIlIllllllIIlIlllllIlIlIIIlIlllIIlllIl.m(var7);
               lllIIIllIIlIIllIIIIIIlIIlllIIIIlIIIIIIIIIIllIIIlIlIlIllllIIIIllIlllIIIIlIIllIIIlllIII.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI var11 = var3;
               if (var1 != null) {
                  if (var3.a()) {
                     var12 = var3.c() + (1.0F - var3.c()) * var8;
                     break label36;
                  }

                  var11 = var3;
               }

               var12 = var11.c() - var3.c() * var8;
            }

            float var9 =((Float)( var12));
            int var13 = ((var3.a()) ? 1 : 0);
            if (var1 != null) {
               if (var13 != 0) {
                  return var9;
               }

               if (var1 == null) {
                  return var9;
               }

               float var15;
               var13 = (var15 = var9 - 0.001F) == 0.0F ? 0 : (var15 < 0.0F ? -1 : 1);
            }

            if (var13 <= 0) {
               llIllIllIllllllIllIlIIIlIllIIlIlIllIllIllIIIllIIlIlIIIllllllllIllIlllllIlIIlIlIlllllI.remove(var2);
               return 0.0F;
            }

            return var9;
         }
      }

      return 0.0F;
   }

   private final void a(int var1) {
      String[] var2;
      long var4;
      lllIIIllIIlIIllIIIIIIlIIlllIIIIlIIIIIIIIIIllIIIlIlIlIllllIIIIllIlllIIIIlIIllIIIlllIII.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI var6;
      label32: {
         String[] var10000 = lllIIllIlllIIlllllllIIlIllllllIIlIlIIlIIIlIlllIllIlIlIlIllllIlIlIIllIlIIIlIllllIlIllI.IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll.e();
         String var3 = this.f();
         var2 = var10000;
         var4 = System.currentTimeMillis();
         var6 = llIllIllIllllllIllIlIIIlIllIIlIlIllIllIllIIIllIIlIlIIIllllllllIllIlllllIlIIlIlIlllllI.get(var3);
         if (var2 != null) {
            if (var6 != null) {
               break label32;
            }

            llIllIllIllllllIllIlIIIlIllIIlIlIllIllIllIIIllIIlIlIIIllllllllIllIlllllIlIIlIlIlllllI.put(
               var3,
               new lllIIIllIIlIIllIIIIIIlIIlllIIIIlIIIIIIIIIIllIIIlIlIlIllllIIIIllIlllIIIIlIIllIIIlllIII.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI(
                  true, var4, 0.0F, 0, 8, null
               )
            );
         }

         if (var2 != null) {
            return;
         }
      }

      float var7 = this.m();
      boolean var10001 = var6.a();
      if (var2 != null) {
         var10001 = !var10001;
      }

      var6.a(var10001);
      var6.a(var4);
      var6.a(var7);
      lllIIIllIIlIIllIIIIIIlIIlllIIIIlIIIIIIIIIIllIIIlIlIlIllllIIIIllIlllIIIIlIIllIIIlllIII.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI var8 = var6;
      if (var2 != null) {
         if (var6.a()) {
            return;
         }

         var8 = var6;
      }

      var8.a(var1);
   }

   private final float b(int var1) {
      Object var14 = null; // PX-FIX
      String[] var10000 = lllIIllIlllIIlllllllIIlIllllllIIlIlIIlIIIlIlllIllIlIlIlIllllIlIlIIllIlIIIlIllllIlIllI.IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll.e();
      String var3 = this.f();
      String[] var2 = var10000;
      if (var2 != null) {
         lllIIIllIIlIIllIIIIIIlIIlllIIIIlIIIIIIIIIIllIIIlIlIlIllllIIIIllIlllIIIIlIIllIIIlllIII.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI var12 = llIllIllIllllllIllIlIIIlIllIIlIlIllIllIllIIIllIIlIlIIIllllllllIllIlllllIlIIlIlIlllllI.get(
            var3
         );
         if (var12 != null) {
            lllIIIllIIlIIllIIIIIIlIIlllIIIIlIIIIIIIIIIllIIIlIlIlIllllIIIIllIlllIIIIlIIllIIIlllIII.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI var4;
            float var7;
            label23: {
               var4 = var12;
               long var5 = System.currentTimeMillis();
               var7 = (float)(var5 - var4.b());
               int var13 = ((var4.a()) ? 1 : 0);
               if (var2 != null) {
                  if (var13 != 0) {
                     var14 = var1 * 20.0F;
                     break label23;
                  }

                  var13 = Math.abs(var1 - var4.d());
               }

               var14 = var13 * 20.0F;
            }

            float var8 =((Float)( var14));
            float var9 = RangesKt.coerceAtLeast(var7 - var8, 0.0F);
            float var10 = RangesKt.coerceIn(var9 / 250.0F, 0.0F, 1.0F);
            float var11 = IIIlllIIIIIlIIllIllIlllllIIlllIIlllIlIIllIllllllIlIllllllIIlIlllllIlIlIIIlIlllIIlllIl.m(var10);
            return var4.a() ? var11 : 1.0F - var11;
         }
      }

      return 0.0F;
   }

   @NotNull
   @Override
   public lIIlllIIlIIIIIllIlIlllIllIIIIlIIlIlIIIlIIIlllllIIllllIIIIIllIIIlIIllllIIIIlIIlIllllll a(
      @NotNull GuiGraphicsExtractor var1,
      @NotNull llIlllIIIIIlllIIlIllllIIlIllIllIIllllIIllllllIIIllIIlIIllIllIIlIlllllllIIIlIlIIIlIlll var2,
      int var3,
      int var4,
      int var5
   ) {
      me.octo.client.utils.llIIIIlIIIllIIllIllIIllIlIIlIlIlllIlllIlIlIlIIlIlIIIIllllllIllIIIIlIllIllIIIlIIlIllll var78;
      me.octo.client.utils.llIIIIlIIIllIIllIllIIllIlIIlIlIlllIlllIlIlIlIIlIlIIIIllllllIllIIIIlIllIllIIIlIIlIllll var69;
      String[] var6;
      llIIIlIIlllIlIlllllIIIlIlIIIllIIIIllIlIIIIIIIIlIllIIlIIllIlIIlllIlIIlIlIIIIIlIlIlIlIl var7;
      String var8;
      double var9;
      float var11;
      int var66;
      label182: {
         short var10001 = 5969;
         short var10002 = 17853;
         Intrinsics.checkNotNullParameter(var1, "drawContext");
         var10001 = 5975;
         var10002 = -30626;
         Intrinsics.checkNotNullParameter(var2, "resolution");
         String[] var10000 = lllIIllIlllIIlllllllIIlIllllllIIlIlIIlIIIlIlllIllIlIlIlIllllIlIlIIllIlIIIlIllllIlIllI.IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll.e();
         var7 = null;
         var8 = this.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl.y();
         var9 = me.octo.client.utils.lIIIIlIIllIIlIlIIlIllIIllIIIlIllIIllIIIlIlIllIlIlIIlIlIIlIIlIIlIlIlIllllIIIllIIlIIIll.a(me.octo.client.utils.lIIIIlIIllIIlIlIIlIllIIllIIIlIllIIllIIIlIlIllIlIlIIlIlIIlIIlIIlIlIlIllllIIIllIIlIIIll.IIllllIllllIIIIllIIlIllIIlIllIlIlllIlIlIlIIIllIllIllIllIlIIIlllIlllIlIllllIlIIlIIllll, var8, false, 2, null)
            + this.IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll;
         var6 = var10000;
         var11 = this.m();
         String var12 = this.f();
         if (var6 != null) {
            lllIIIllIIlIIllIIIIIIlIIlllIIIIlIIIIIIIIIIllIIIlIlIlIllllIIIIllIlllIIIIlIIllIIIlllIII.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI var65 = llIllIllIllllllIllIlIIIlIllIIlIlIllIllIllIIIllIIlIlIIIllllllllIllIlllllIlIIlIlIlllllI.get(
               var12
            );
            if (var65 != null) {
               var66 = (((var65.a()) ? 1 : 0));
               break label182;
            }
         }

         var66 = 0;
      }

      int var13 = var66;
      int var14 = me.octo.client.utils.IlIIIllIllIIIIIIIIllIIIIIlIlIIIlIllIlllIlIlIlIIIllIlIIIlIIlIlIllIllIIlllIlllIllllIlIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl
         .b(this.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI, (int)var9 + 16);
      float var88;
      var66 = ((var88 = var11 - 0.01F) == 0.0F ? 0 : (var88 > 0.0F ? 1 : -1));
      label176:
      if (var6 != null) {
         if (var66 <= 0) {
            var66 = var13;
            if (var6 == null) {
               break label176;
            }

            if (var13 == 0) {
               var66 =( var14);
               break label176;
            }
         }

         var66 =( (int)me.octo.client.utils.IlIIIllIllIIIIIIIIllIIIIIlIlIIIlIllIlllIlIlIlIIIllIlIIIlIIlIlIllIllIIlllIlllIllllIlIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl
            .c(
               (float)this.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI,
               me.octo.client.utils.IlIIIllIllIIIIIIIIllIIIIIlIlIIIlIllIlllIlIlIlIIIllIlIIIlIIlIlIllIllIIlllIlllIllllIlIl.c(
                  (float)var14, (float)(this.l() + 20), var11
               )
            ));
      }

      int var15;
      int var17;
      int var18;
      int var19;
      String[] var20;
      int var22;
      float var23;
      label168: {
         label167: {
            var15 = var66;
            int var16 = (int)var2.e() - 20;
            var17 = var16 - var15;
            var18 = this.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl.a(var1, (int)var2.c(), var3, var17 - 10);
            var19 = (var18 - var3 >> 1) + var3;
            var20 = this.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl.w();
            int var21 = var20.length;
            var22 = var21
                  * (
                     this.lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI
                        + this.IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII
                  )
               + 8;
            var23 = this.lIlIIllIIIIIIIIlIllIllIllIIIlIlllIlIlIllIlIIlllIllIIIllllllIlIlIIlIIIllIIIlIIlIIIIlll + var22 * var11;
            int var24 = (((this.a(var4, var5, var17 - 8, var19 - 13, var17 + var15 + 8, (int)(var19 - 13 + var23))) ? 1 : 0));
            var66 = var24;
            if (var6 != null) {
               if (var24 == 0) {
                  break label167;
               }

               float var89;
               var66 = ((var89 = var11 - 0.1F) == 0.0F ? 0 : (var89 < 0.0F ? -1 : 1));
            }

            if (var66 < 0) {
               var69 = IllIIIlIIIIllIIlIlIIIlllIIllllIllllllIlIlIlIIlllIlIlIllllIIlIlIIlIIIlIIIIlIIlIIIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl
                  .C();
               break label168;
            }
         }

         var69 = IllIIIlIIIIllIIlIlIIIlllIIllllIllllllIlIlIlIIlllIlIlIllllIIlIlIIlIIIlIIIIlIIlIIIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl
            .B();
      }

      me.octo.client.utils.llIIIIlIIIllIIllIllIIllIlIIlIlIlllIlllIlIlIlIIlIlIIIIllllllIllIIIIlIllIllIIIlIIlIllll var25 = var69;
      final float var26 = var17 - 8;
      final float var27 = var19 - 13;
      final float var28 = var15 + 16;
      float var70 = var11;
      if (var6 != null) {
         var70 = var11 > 0.01F ? var11 : 0.0F;
      }

      float var29 = var70;
      float var90;
      var66 = ((var90 = var29 - 0.01F) == 0.0F ? 0 : (var90 > 0.0F ? 1 : -1));
      if (var6 != null) {
         if (var66 > 0) {
            me.octo.client.utils.lIIIIIllIIIlIIlIllIlIllllIlIlIIIllIlllllIlIllIIllllIIlIllIIIlllIIIllIIlIlIlIlIIIIIlIl.a(
               me.octo.client.utils.lIIIIIllIIIlIIlIllIlIllllIlIlIIIllIlllllIlIllIIllllIIlIllIIIlllIIIllIIlIlIlIlIIIIIlIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl,
               var26,
               var27,
               var28,
               var23,
               this.k(),
               IllIIIlIIIIllIIlIlIIIlllIIllllIllllllIlIlIlIIlllIlIlIllllIIlIlIIlIIIlIIIIlIIlIIIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl
                  .ah(),
               var29 * 0.6F,
               4.0F, 0, 256, null);
         }

         me.octo.client.utils.lllIIlIllIIIIIlIIIIlIllllllIIllIlIlIIlllllIIlIIlIIIIlIIllIIIlIlIIIllllIIIIlIlIIIIlIIl.a(
            var26, var27, var28, var23, var25, this.k()
         );
         me.octo.client.utils.lllIIlIllIIIIIlIIIIlIllllllIIllIlIlIIlllllIIlIIlIIIIlIIllIIIlIlIIIllllIIIIlIlIIIIlIIl.a(
            var26,
            var27,
            var28,
            var23,
            1.0F,
            IllIIIlIIIIllIIlIlIIIlllIIllllIllllllIlIlIlIIlllIlIlIllllIIlIlIIlIIIlIIIIlIIlIIIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl
               .y(),
            this.k()
         );
         me.octo.client.utils.lIIIIIllIIIlIIlIllIlIllllIlIlIIIllIlllllIlIllIIllllIIlIllIIIlllIIIllIIlIlIlIlIIIIIlIl var72 = me.octo.client.utils.lIIIIIllIIIlIIlIllIlIllllIlIlIIIllIlllllIlIllIIllllIIlIllIIIlllIIIllIIlIlIlIlIIIIIlIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl;
         String var83 = this.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl.Z();
         short var86 = 5971;
         short var10003 = 26209;
         var72.a("dropmain:" + var83, var26, var27, var28, var23, this.k());
         me.octo.client.utils.lIIIIlIIllIIlIlIIlIllIIllIIIlIllIIllIIIlIlIllIlIlIIlIlIIlIIlIIlIlIlIllllIIIllIIlIIIll.b(me.octo.client.utils.lIIIIlIIllIIlIlIIlIllIIllIIIlIllIIllIIIlIlIllIlIlIIlIlIIlIIlIIlIlIlIllllIIIllIIlIIIll.IIllllIllllIIIIllIIlIllIIlIllIlIlllIlIlIlIIIllIllIllIllIlIIIlllIlllIlIllllIlIIlIIllll, var8, var17, var19 - 7.0, IllIIIlIIIIllIIlIlIIIlllIIllllIllllllIlIlIlIIlllIlIlIllllIIlIlIIlIIIlIIIIlIIlIIIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl
               .a(), false, 16, null);
         this.a(
            var1,
            (float)(var17 + var15 - 12),
            (float)var19,
            IllIIIlIIIIllIIlIlIIIlllIIllllIllllllIlIlIlIIlllIlIlIllllIIlIlIIlIIIlIIIIlIIlIIIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl
               .F()
         );
         var66 = (((this.a(var4, var5, var17 - 8, var19 - 13, var17 + var15 + 8, var19 + 13)) ? 1 : 0));
      }

      label185: {
         int var30 = var66;
         var66 =( var30);
         if (var6 != null) {
            if (var30 == 0) {
               break label185;
            }

            float var95;
            var66 = ((var95 = (float)var5 - (var2.d() + 5.0F)) == 0.0F ? 0 : (var95 > 0.0F ? 1 : -1));
         }

         if (var6 != null) {
            if (var66 <= 0) {
               break label185;
            }

            llIIlIlllllIllIllllIlllIllIIlllllIllllllIlIIllIIIIlllIIIlllllIIIlIllllIllIIlllIlIlIlI.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl
               .a(true);
            var66 =( var4);
         }

         final float var31 = var66;
         final float var32 = var5;
         var7 = new lllIIIllIIlIIllIIIIIIlIIlllIIIIlIIIIIIIIIIllIIIlIlIlIllllIIIIllIlllIIIIlIIllIIIlllIII.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI(this, var28, var31, var32, var26, var27);
      }

      float var92;
      var66 = ((var92 = var11 - 0.01F) == 0.0F ? 0 : (var92 > 0.0F ? 1 : -1));
      label145:
      if (var6 != null) {
         if (var66 > 0) {
            int var62 = var19 + 16;
            float var64 = var22 * var11;
            me.octo.client.utils.lllIIlIllIIIIIlIIIIlIllllllIIllIlIlIIlllllIIlIIlIIIIlIIllIIIlIlIIIllllIIIIlIlIIIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl
               .a((float)(var17 - 6), (float)(var62 - 2), (float)(var15 + 12), var64 + 4.0F);
            int var33 = this.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl.x();
            int var34 = var62;
            int var35 = 0;
            int var36 = var20.length;

            while (var35 < var36) {
               label194: {
                  String var37 = var20[var35];
                  float var38 = this.b(var35);
                  float var75 = var38;
                  if (var6 != null) {
                     float var93;
                     var66 = ((var93 = var38 - 0.02F) == 0.0F ? 0 : (var93 < 0.0F ? -1 : 1));
                     if (var6 == null) {
                        break label145;
                     }

                     if (var66 <= 0) {
                        var34 += this.lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI
                           + this.IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII;
                        if (var6 != null) {
                           break label194;
                        }
                     }

                     var75 = var38;
                  }

                  float var39;
                  float var40;
                  int var43;
                  int var44;
                  label129: {
                     label190: {
                        var39 = var75;
                        var40 = 0.85F + 0.15F * var38;
                        float var41 = (1.0F - var38) * 15.0F;
                        float var42 = (1.0F - var38) * 4.0F;
                        var43 = var34 + (int)var42;
                        var44 = var17 + (int)var41;
                        var66 = (((this.a(
                           var4,
                           var5,
                           var44 - 4,
                           var43 - 2,
                           var44 + var15 - 4,
                           var43 + this.lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI
                        )) ? 1 : 0));
                        if (var6 != null) {
                           if (var66 == 0) {
                              break label190;
                           }

                           float var94;
                           var66 = ((var94 = var11 - 0.8F) == 0.0F ? 0 : (var94 > 0.0F ? 1 : -1));
                        }

                        if (var6 == null) {
                           break label129;
                        }

                        if (var66 > 0) {
                           var66 = 1;
                           break label129;
                        }
                     }

                     var66 = 0;
                  }

                  int var45;
                  label118: {
                     var45 = var66;
                     me.octo.client.utils.lllIIlIllIIIIIlIIIIlIllllllIIllIlIlIIlllllIIlIIlIIIIlIIllIIIlIlIIIllllIIIIlIlIIIIlIIl.g();
                     me.octo.client.utils.lllIIlIllIIIIIlIIIIlIllllllIIllIlIlIIlllllIIlIIlIIIIlIIllIIIlIlIIIllllIIIIlIlIIIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl
                        .b(var39);
                     var66 = var35;
                     if (var6 != null) {
                        if (var35 == var33) {
                           var78 = IllIIIlIIIIllIIlIlIIIlllIIllllIllllllIlIlIlIIlllIlIlIllllIIlIlIIlIIIlIIIIlIIlIIIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl
                              .D();
                           break label118;
                        }

                        var66 =( var45);
                     }

                     var78 = var66 != 0
                        ? IllIIIlIIIIllIIlIlIIIlllIIllllIllllllIlIlIlIIlllIlIlIllllIIlIlIIlIIIlIIIIlIIlIIIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl
                           .E()
                        : new me.octo.client.utils.llIIIIlIIIllIIllIllIIllIlIIlIlIlllIlllIlIlIlIIlIlIIIIllllllIllIIIIlIllIllIIIlIIlIllll(0, 0, 0, 0);
                  }

                  me.octo.client.utils.llIIIIlIIIllIIllIllIIllIlIIlIlIlllIlllIlIlIlIIlIlIIIIllllllIllIIIIlIllIllIIIlIIlIllll var46 = var78;
                  float var47 = var15 - 8;
                  final float var48 = var47 * var40;
                  final float var49 = this.lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI * var40;
                  final float var50 = var44 - 4 + (var47 - var48) * 0.5F;
                  final float var51 = var43 - 2 + (this.lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI - var49) * 0.5F;
                  var66 = (var46.d());
                  if (var6 != null) {
                     if (var66 > 0) {
                        me.octo.client.utils.lllIIlIllIIIIIlIIIIlIllllllIIllIlIlIIlllllIIlIIlIIIIlIIllIIIlIlIIIllllIIIIlIlIIIIlIIl.a(
                           var50, var51, var48, var49, var46, this.k() * 0.6F
                        );
                     }

                     me.octo.client.utils.lIIIIIllIIIlIIlIllIlIllllIlIlIIIllIlllllIlIllIIllllIIlIllIIIlllIIIllIIlIlIlIlIIIIIlIl var80 = me.octo.client.utils.lIIIIIllIIIlIIlIllIlIllllIlIlIIIllIlllllIlIllIIllllIIlIllIIIlllIIIllIIlIlIlIlIIIIIlIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl;
                     String var84 = this.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl.Z();
                     short var87 = 5970;
                     short var10004 = 12230;
                     var80.a("dropitem:" + var84 + ":" + var35, var50, var51, var48, var49, this.k() * 0.6F);
                     var66 = var35;
                  }

                  me.octo.client.utils.llIIIIlIIIllIIllIllIIllIlIIlIlIlllIlllIlIlIlIIlIlIIIIllllllIllIIIIlIllIllIIIlIIlIllll var52 = var66 == var33
                     ? IllIIIlIIIIllIIlIlIIIlllIIllllIllllllIlIlIlIIlllIlIlIllllIIlIlIIlIIIlIIIIlIIlIIIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl
                        .a()
                     : IllIIIlIIIIllIIlIlIIIlllIIllllIllllllIlIlIlIIlllIlIlIllllIIlIlIIlIIIlIIIIlIIlIIIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl
                        .b();
                  me.octo.client.utils.lllIIlIllIIIIIlIIIIlIllllllIIllIlIlIIlllllIIlIIlIIIIlIIllIIIlIlIIIllllIIIIlIlIIIIlIIl.g();
                  float var53 = var44 + (var15 - 8) * 0.5F;
                  float var54 = var43 + this.lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI * 0.5F;
                  me.octo.client.utils.lllIIlIllIIIIIlIIIIlIllllllIIllIlIlIIlllllIIlIIlIIIIlIIllIIIlIlIIIllllIIIIlIlIIIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl
                     .b(var53, var54);
                  me.octo.client.utils.lllIIlIllIIIIIlIIIIlIllllllIIllIlIlIIlllllIIlIIlIIIIlIIllIIIlIlIIIllllIIIIlIlIIIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl
                     .a(var40, var40);
                  me.octo.client.utils.lllIIlIllIIIIIlIIIIlIllllllIIllIlIlIIlllllIIlIIlIIIIlIIllIIIlIlIIIllllIIIIlIlIIIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl
                     .b(-var53, -var54);
                  me.octo.client.utils.lIIIIlIIllIIlIlIIlIllIIllIIIlIllIIllIIIlIlIllIlIlIIlIlIIlIIlIIlIlIlIllllIIIllIIlIIIll.b(me.octo.client.utils.lIIIIlIIllIIlIlIIlIllIIllIIIlIllIIllIIIlIlIllIlIlIIlIlIIlIIlIIlIlIlIllllIIIllIIlIIIll.IIllllIllllIIIIllIIlIllIIlIllIlIlllIlIlIlIIIllIllIllIllIlIIIlllIlllIlIllllIlIIlIIllll, var37, var44, var43 + 3, var52, false, 16, null);
                  me.octo.client.utils.lllIIlIllIIIIIlIIIIlIllllllIIllIlIlIIlllllIIlIIlIIIIlIIllIIIlIlIIIllllIIIIlIlIIIIlIIl.h();
                  me.octo.client.utils.lllIIlIllIIIIIlIIIIlIllllllIIllIlIlIIlllllIIlIIlIIIIlIIllIIIlIlIIIllllIIIIlIlIIIIlIIl.h();
                  var66 =( var45);
                  label108:
                  if (var6 != null) {
                     if (var45 != 0) {
                         float var97;
                         var66 = ((var97 = (float)var5 - (var2.d() + 5.0F)) == 0.0F ? 0 : (var97 > 0.0F ? 1 : -1));
                        if (var6 == null) {
                           break label108;
                        }

                        if (var66 > 0) {
                           llIIlIlllllIllIllllIlllIllIIlllllIllllllIlIIllIIIIlllIIIlllllIIIlIllllIllIIlllIlIlIlI.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl
                              .a(true);
                           final float var55 = var4;
                           final float var56 = var5;
                           final int var35f = var35;
                           var7 = new lllIIIllIIlIIllIIIIIIlIIlllIIIIlIIIIIIIIIIllIIIlIlIlIllllIIIIllIlllIIIIlIIllIIIlllIII.IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll(this, var35f, var48, var49, var55, var56, var50, var51);
                        }
                     }

      var66 = (var34
                        + this.lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI
                        + this.IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII);
                  }

                  var34 = var66;
               }

               var35++;
               if (var6 == null) {
                  break;
               }
            }

            me.octo.client.utils.lllIIlIllIIIIIlIIIIlIllllllIIllIlIlIIlllllIIlIIlIIIIlIIllIIIlIlIIIllllIIIIlIlIIIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl
               .i();
         }

         float var96;
      var66 = (var96 = var11 - 0.0F) == 0.0F ? 0 : (var96 > 0.0F ? 1 : -1);
      }

      int var63 = var6 == null ? var66 : (var66 > 0 ? Math.max((int)(var19 - 13 + var23 + 12), var18) : var18);
      return new lIIlllIIlIIIIIllIlIlllIllIIIIlIIlIlIIIlIIIlllllIIllllIIIIIllIIIlIIllllIIIIlIIlIllllll(var63, var7);
   }

   @Override
   public int a(@NotNull llIlllIIIIIlllIIlIllllIIlIllIllIIllllIIllllllIIIllIIlIIllIllIIlIlllllllIIIlIlIIIlIlll var1) {
      String[] var2;
      IIlIIIIlllIIlIlIIlllllIllllllIIllllIllllIlIlIIllIlIIIIIIIllllIllIIlllIIIIlllIIlllIlll var6;
      label37: {
         String[] var10000 = lllIIllIlllIIlllllllIIlIllllllIIlIlIIlIIIlIlllIllIlIlIlIllllIlIlIIllIlIIIlIllllIlIllI.IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll.e();
         short var10002 = 5974;
         short var10003 = -18733;
         Intrinsics.checkNotNullParameter(var1, "resolution");
         var2 = var10000;
         lIlIlllllllIIlIlIlllIIllIlllllIlllllllllIIlIlllIlIlIllIlIlIIlIlIIIllllllIIIlIIllllIIl var4 = this.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl;
         lIlIlllllllIIlIlIlllIIllIlllllIlllllllllIIlIlllIlIlIllIlIlIIlIlIIIllllllIIIlIIllllIIl var5 = var4;
         if (var2 != null) {
            if (!(var4 instanceof IIlIIIIlllIIlIlIIlllllIllllllIIllllIllllIlIlIIllIlIIIIIIIllllIllIIlllIIIIlllIIlllIlll)) {
               var6 = null;
               break label37;
            }

            var5 = var4;
         }

         var6 = (IIlIIIIlllIIlIlIIlllllIllllllIIllllIllllIlIlIIllIlIIIIIIIllllIllIIlllIIIIlllIIlllIlll)var5;
      }

      IIlIIIIlllIIlIlIIlllllIllllllIIllllIllllIlIlIIllIlIIIIIIIllllIllIIlllIIIIlllIIlllIlll var3 = var6;
      var6 = var3;
      if (var2 != null) {
         if (var3 == null) {
            return 30;
         }

         var6 = var3;
      }

      int var8 = var6.ab().length();
      if (var2 != null) {
         var8 = var8 > 0 ? 1 : 0;
      }

      return var8 != 0 ? 40 : 30;
   }

   @NotNull
   @Override
   public IlllllIIllIlIIIlIlIIIIllIIlllIIIlIllIlIIIlIIIlIIIIlllIlllIlIlIllIIlIIlIlIIIlIIIllIlll c() {
      return this.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl;
   }

   @Override
   public void e() {
   }

   @Override
   public boolean a(int var1, int var2, int var3, int var4, int var5, int var6) {
      String[] var7 = lllIIllIlllIIlllllllIIlIllllllIIlIlIIlIIIlIlllIllIlIlIlIllllIlIlIIllIlIIIlIllllIlIllI.IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll.e();
      int var10000 = var1;
      int var10001 = var3;
      if (var7 != null) {
         if (var1 < var3) {
            return (0 != 0);
         }

         var10000 = var2;
         var10001 = var4;
      }

      if (var7 != null) {
         if (var10000 < var10001) {
            return (0 != 0);
         }

         var10000 = var1;
         var10001 = var5;
      }

      if (var7 != null) {
         if (var10000 >= var10001) {
            return (0 != 0);
         }

         var10000 = var2;
         if (var7 == null) {
            return (var2 != 0);
         }

         var10001 = var6;
      }

      return (var10000 < var10001);
   }

   @Override
   public void i() {
      a(this, 0, 1, null);
   }

   @Override
   public boolean j() {
      String[] var10000 = lllIIllIlllIIlllllllIIlIllllllIIlIlIIlIIIlIlllIllIlIlIlIllllIlIlIIllIlIIIlIllllIlIllI.IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll.e();
      String var2 = this.f();
      String[] var1 = var10000;
      if (var1 != null) {
         lllIIIllIIlIIllIIIIIIlIIlllIIIIlIIIIIIIIIIllIIIlIlIlIllllIIIIllIlllIIIIlIIllIIIlllIII.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI var3 = llIllIllIllllllIllIlIIIlIllIIlIlIllIllIllIIIllIIlIlIIIllllllllIllIlllllIlIIlIlIlllllI.get(
            var2
         );
         if (var3 != null) {
            return var3.a();
         }
      }

      return false;
   }

   @Override
   public float h() {
      return this.m();
   }

   @Override
   public void a(
      @Nullable GuiGraphicsExtractor var1,
      float var2,
      float var3,
      @NotNull me.octo.client.utils.llIIIIlIIIllIIllIllIIllIlIIlIlIlllIlllIlIlIlIIlIlIIIIllllllIllIIIIlIllIllIIIlIIlIllll var4
   ) {
      short var10001 = 5968;
      short var10002 = 19581;
      Intrinsics.checkNotNullParameter(var4, "color");
      float var5 = this.m();
      float var6 = var5 * 180.0F;
      me.octo.client.utils.IIlIlllllIIlIllllIlIlIIIllIlIIlIlllIIllIIIIIlIIIIlIIIIlIlIlIlIllIlllllIIIllIIlllllIll.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl
         .d(var1, var2 + 4, var3, 12.0F, 6.0F, var6, var4, 1.5F);
   }

   private static final int a(lllIIIllIIlIIllIIIIIIlIIlllIIIIlIIIIIIIIIIllIIIlIlIlIllllIIIIllIlllIIIIlIIllIIIlllIII var0) {
      String[] var10000 = lllIIllIlllIIlllllllIIlIllllllIIlIlIIlIIIlIlllIllIlIlIlIllllIlIlIIllIlIIIlIllllIlIllI.IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll.e();
      String[] var2 = var0.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl.w();
      String[] var1 = var10000;
      String[] var3 = var2;
      int var14 = var2.length;
      if (var1 != null) {
         var14 = var14 == 0 ? 1 : 0;
      }

      Double var15;
      if (var14 != 0) {
         var15 = null;
      } else {
         String var4 = var2[0];
         boolean var5 = false;
         double var6 = me.octo.client.utils.lIIIIlIIllIIlIlIIlIllIIllIIIlIllIIllIIIlIlIllIlIlIIlIlIIlIIlIIlIlIlIllllIIIllIIlIIIll.a(me.octo.client.utils.lIIIIlIIllIIlIlIIlIllIIllIIIlIllIIllIIIlIlIllIlIlIIlIlIIlIIlIIlIlIlIllllIIIllIIlIIIll.IIllllIllllIIIIllIIlIllIIlIllIlIlllIlIlIlIIIllIllIllIllIlIIIlllIlllIlIllllIlIIlIIllll, var4, false, 2, null);
         int var8 = 1;
         int var9 = ArraysKt.getLastIndex(var2);
         if (var8 <= var9) {
            do {
               String var10 = var3[var8];
               boolean var11 = false;
               double var12 = me.octo.client.utils.lIIIIlIIllIIlIlIIlIllIIllIIIlIllIIllIIIlIlIllIlIlIIlIlIIlIIlIIlIlIlIllllIIIllIIlIIIll.a(me.octo.client.utils.lIIIIlIIllIIlIlIIlIllIIllIIIlIllIIllIIIlIlIllIlIlIIlIlIIlIIlIIlIlIlIllllIIIllIIlIIIll.IIllllIllllIIIIllIIlIllIIlIllIlIlllIlIlIlIIIllIllIllIllIlIIIlllIlllIlIllllIlIIlIIllll, var10, false, 2, null);
               var6 = Math.max(var6, var12);
               if (var8 == var9) {
                  break;
               }

               var8++;
               if (var1 == null) {
                  return var0.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI;
               }
            } while (var1 != null);
         }

         var15 = var6;
      }

      if (var15 != null) {
         Double var16 = var15 + var0.IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll;
         if (var1 != null) {
            return var16.intValue();
         }
      }

      return var0.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static {
      char[] var20 = null; // PX-FIX
      String[] var5 = new String[8];
      int var3 = 0;
      String var2 = "\u0098&{\u0085ÑÁ\u0086ë¢\u0007\u008e8\u0016|£\u008cú\n\u0016\u007f#\u008fç\u0091ÄÌ\u0093\u001d\n\u009c8rgÍ\u008c\u0081o;i\u0005?\u0019*\b$\u000bd³«û\u0089\u001eÙyc\u0003\u0017";
      int var4 = "\u0098&{\u0085ÑÁ\u0086ë¢\u0007\u008e8\u0016|£\u008cú\n\u0016\u007f#\u008fç\u0091ÄÌ\u0093\u001d\n\u009c8rgÍ\u008c\u0081o;i\u0005?\u0019*\b$\u000bd³«û\u0089\u001eÙyc\u0003\u0017"
         .length();
      char var1 = '\t';
      int var8 = -1;

      label52:
while (true) {
         byte var10000 = 12;
         String var10001 = var2.substring(++var8, var8 + var1);
         byte var10002 = -1;

         while (true) {
            label47: {
               char[] var24 = var10001.toCharArray();
               int var10004 = var24.length;
               int var6 = 0;
               byte var27 = var10000;
               var20 = var24;
               int var14 = var10004;
               byte var32;
               char[] var36;
               int var10006;
               if (var10004 <= 1) {
                  var36 = var24;
                  var32 = var10000;
                  var10006 = var6;
               } else {
                  var27 = var10000;
                  var14 = var10004;
                  if (var10004 <= var6) {
                     break label47;
                  }

                  var36 = var24;
                  var32 = var10000;
                  var10006 = var6;
               }

               while (true) {
                  var36[var10006] = (char)(var36[var10006] ^ var32 ^ switch (var6 % 7) {
                     case 0 -> 2;
                     case 1 -> 91;
                     case 2 -> 99;
                     case 3 -> 32;
                     case 4 -> 19;
                     case 5 -> 30;
                     default -> 66;
                  });
                  var6++;
                  if (var27 == 0) {
                     var10006 = var27;
                     var36 = var20;
                     var32 = var27;
                  } else {
                     if (var14 <= var6) {
                        break;
                     }

                     var36 = var20;
                     var32 = var27;
                     var10006 = var6;
                  }
               }
            }

            String var29 = new String(var20).intern();
            switch (var10002) {
               case 0:
                  var5[var3++] = var29;
                  if ((var8 += var1) >= var4) {
                     d = var5;
                     e = new String[8];
                     lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII = new lllIIIllIIlIIllIIIIIIlIIlllIIIIlIIIIIIIIIIllIIIlIlIlIllllIIIIllIlllIIIIlIIllIIIlllIII.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll(
                        (kotlin.jvm.internal.DefaultConstructorMarker) null
                     );
                     llIllIllIllllllIllIlIIIlIllIIlIlIllIllIllIIIllIIlIlIIIllllllllIllIlllllIlIIlIlIlllllI = new HashMap<>();
                     break label52;
                  }

                  var1 = var2.charAt(var8);
                  break;
               default:
                  var5[var3++] = var29;
                  if ((var8 += var1) < var4) {
                     var1 = var2.charAt(var8);
                     continue label52;
                  }

                  var2 = "BfmJ¸Ø\u0097Ì\u0093\tºòrØ_\u009fã\u0090\u0090";
                  var4 = "BfmJ¸Ø\u0097Ì\u0093\tºòrØ_\u009fã\u0090\u0090".length();
                  var1 = '\t';
                  var8 = -1;
            }

            var10000 = 37;
            var10001 = var2.substring(++var8, var8 + var1);
            var10002 = 0;
         }
      }
   }

   private static String a(int var0, int var1) {
      int var2 = (var0 ^ 5972) & 65535;
      if (e[var2] == null) {
         char[] var3 = d[var2].toCharArray();

         short var4 = switch (var3[0] & 0xFF) {
            case 0 -> 230;
            case 1 -> 15;
            case 2 -> 162;
            case 3 -> 30;
            case 4 -> 4;
            case 5 -> 28;
            case 6 -> 84;
            case 7 -> 99;
            case 8 -> 173;
            case 9 -> 52;
            case 10 -> 152;
            case 11 -> 223;
            case 12 -> 140;
            case 13 -> 132;
            case 14 -> 148;
            case 15 -> 246;
            case 16 -> 228;
            case 17 -> 178;
            case 18 -> 186;
            case 19 -> 210;
            case 20 -> 192;
            case 21 -> 142;
            case 22 -> 51;
            case 23 -> 80;
            case 24 -> 105;
            case 25 -> 107;
            case 26 -> 50;
            case 27 -> 109;
            case 28 -> 252;
            case 29 -> 83;
            case 30 -> 94;
            case 31 -> 53;
            case 32 -> 44;
            case 33 -> 112;
            case 34 -> 144;
            case 35 -> 130;
            case 36 -> 92;
            case 37 -> 98;
            case 38 -> 172;
            case 39 -> 47;
            case 40 -> 38;
            case 41 -> 212;
            case 42 -> 227;
            case 43 -> 34;
            case 44 -> 42;
            case 45 -> 138;
            case 46 -> 242;
            case 47 -> 56;
            case 48 -> 222;
            case 49 -> 43;
            case 50 -> 171;
            case 51 -> 113;
            case 52 -> 156;
            case 53 -> 17;
            case 54 -> 86;
            case 55 -> 81;
            case 56 -> 37;
            case 57 -> 149;
            case 58 -> 208;
            case 59 -> 6;
            case 60 -> 91;
            case 61 -> 97;
            case 62 -> 88;
            case 63 -> 95;
            case 64 -> 70;
            case 65 -> 93;
            case 66 -> 85;
            case 67 -> 183;
            case 68 -> 247;
            case 69 -> 168;
            case 70 -> 147;
            case 71 -> 187;
            case 72 -> 201;
            case 73 -> 124;
            case 74 -> 199;
            case 75 -> 54;
            case 76 -> 23;
            case 77 -> 62;
            case 78 -> 25;
            case 79 -> 27;
            case 80 -> 5;
            case 81 -> 102;
            case 82 -> 12;
            case 83 -> 167;
            case 84 -> 189;
            case 85 -> 139;
            case 86 -> 2;
            case 87 -> 153;
            case 88 -> 13;
            case 89 -> 243;
            case 90 -> 100;
            case 91 -> 245;
            case 92 -> 137;
            case 93 -> 161;
            case 94 -> 55;
            case 95 -> 229;
            case 96 -> 239;
            case 97 -> 79;
            case 98 -> 108;
            case 99 -> 49;
            case 100 -> 134;
            case 101 -> 197;
            case 102 -> 65;
            case 103 -> 14;
            case 104 -> 213;
            case 105 -> 68;
            case 106 -> 175;
            case 107 -> 182;
            case 108 -> 169;
            case 109 -> 45;
            case 110 -> 78;
            case 111 -> 63;
            case 112 -> 69;
            case 113 -> 232;
            case 114 -> 163;
            case 115 -> 66;
            case 116 -> 40;
            case 117 -> 19;
            case 118 -> 179;
            case 119 -> 231;
            case 120 -> 96;
            case 121 -> 22;
            case 122 -> 216;
            case 123 -> 36;
            case 124 -> 226;
            case 125 -> 18;
            case 126 -> 206;
            case 127 -> 185;
            case 128 -> 233;
            case 129 -> 238;
            case 130 -> 180;
            case 131 -> 221;
            case 132 -> 117;
            case 133 -> 159;
            case 134 -> 57;
            case 135 -> 207;
            case 136 -> 82;
            case 137 -> 87;
            case 138 -> 141;
            case 139 -> 72;
            case 140 -> 219;
            case 141 -> 170;
            case 142 -> 58;
            case 143 -> 202;
            case 144 -> 251;
            case 145 -> 3;
            case 146 -> 126;
            case 147 -> 250;
            case 148 -> 218;
            case 149 -> 131;
            case 150 -> 209;
            case 151 -> 118;
            case 152 -> 127;
            case 153 -> 176;
            case 154 -> 119;
            case 155 -> 10;
            case 156 -> 160;
            case 157 -> 104;
            case 158 -> 203;
            case 159 -> 39;
            case 160 -> 211;
            case 161 -> 129;
            case 162 -> 136;
            case 163 -> 103;
            case 164 -> 101;
            case 165 -> 244;
            case 166 -> 135;
            case 167 -> 61;
            case 168 -> 164;
            case 169 -> 125;
            case 170 -> 193;
            case 171 -> 74;
            case 172 -> 248;
            case 173 -> 195;
            case 174 -> 154;
            case 175 -> 59;
            case 176 -> 190;
            case 177 -> 32;
            case 178 -> 166;
            case 179 -> 41;
            case 180 -> 217;
            case 181 -> 253;
            case 182 -> 67;
            case 183 -> 204;
            case 184 -> 64;
            case 185 -> 224;
            case 186 -> 123;
            case 187 -> 8;
            case 188 -> 177;
            case 189 -> 235;
            case 190 -> 236;
            case 191 -> 146;
            case 192 -> 20;
            case 193 -> 9;
            case 194 -> 205;
            case 195 -> 188;
            case 196 -> 73;
            case 197 -> 46;
            case 198 -> 133;
            case 199 -> 255;
            case 200 -> 174;
            case 201 -> 237;
            case 202 -> 106;
            case 203 -> 26;
            case 204 -> 35;
            case 205 -> 241;
            case 206 -> 158;
            case 207 -> 214;
            case 208 -> 155;
            case 209 -> 75;
            case 210 -> 143;
            case 211 -> 60;
            case 212 -> 220;
            case 213 -> 21;
            case 214 -> 150;
            case 215 -> 115;
            case 216 -> 145;
            case 217 -> 196;
            case 218 -> 165;
            case 219 -> 76;
            case 220 -> 90;
            case 221 -> 89;
            case 222 -> 225;
            case 223 -> 191;
            case 224 -> 215;
            case 225 -> 157;
            case 226 -> 116;
            case 227 -> 0;
            case 228 -> 184;
            case 229 -> 110;
            case 230 -> 1;
            case 231 -> 151;
            case 232 -> 122;
            case 233 -> 71;
            case 234 -> 16;
            case 235 -> 254;
            case 236 -> 198;
            case 237 -> 194;
            case 238 -> 120;
            case 239 -> 114;
            case 240 -> 200;
            case 241 -> 128;
            case 242 -> 29;
            case 243 -> 234;
            case 244 -> 48;
            case 245 -> 240;
            case 246 -> 11;
            case 247 -> 33;
            case 248 -> 31;
            case 249 -> 121;
            case 250 -> 77;
            case 251 -> 249;
            case 252 -> 7;
            case 253 -> 111;
            case 254 -> 24;
            default -> 181;
         };
         int var5 = (var1 & 0xFF) - var4;
         if (var5 < 0) {
            var5 += 256;
         }

         int var6 = ((var1 & 65535) >>> 8) - var4;
         if (var6 < 0) {
            var6 += 256;
         }

         for (int var7 = 0; var7 < var3.length; var7++) {
            int var8 = var7 % 2;
            char var10002 = var3[var7];
            if (var8 == 0) {
               var3[var7] = (char)(var10002 ^ var5);
               var5 = ((var5 >>> 3 | var5 << 5) ^ var3[var7]) & 0xFF;
            } else {
               var3[var7] = (char)(var10002 ^ var6);
               var6 = ((var6 >>> 3 | var6 << 5) ^ var3[var7]) & 0xFF;
            }
         }

         e[var2] = new String(var3).intern();
      }

      return e[var2];
   }

   public static final class llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll {
      public llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll(kotlin.jvm.internal.DefaultConstructorMarker px) {
         this();
      }

      private llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll() {
      }

      private static final class IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI {
         private boolean IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl;
         private long lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII;
         private float IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl;
         private int lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI;

         public IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI(boolean var1, long var2, float var4, int var5) {
            this.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl = var1;
            this.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII = var2;
            this.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl = var4;
            this.lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI = var5;
         }

         // PX-FIX RC2a row7: Kotlin default-args ctor sibling, jar descriptor (ZJFIILkotlin/jvm/internal/DefaultConstructorMarker;)V
         // jar bytecode: if ((mask & 8) != 0) var5 = 0; then <init>(ZJFI)V
         public IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI(boolean var1, long var2, float var4, int var5, int var6, kotlin.jvm.internal.DefaultConstructorMarker var7) {
            this(var1, var2, var4, (var6 & 8) != 0 ? 0 : var5);
         }

         public final boolean a() {
            return this.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl;
         }

         public final void a(boolean var1) {
            this.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl = var1;
         }

         public final long b() {
            return this.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII;
         }

         public final void a(long var1) {
            this.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII = var1;
         }

         public final float c() {
            return this.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl;
         }

         public final void a(float var1) {
            this.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl = var1;
         }

         public final int d() {
            return this.lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI;
         }

         public final void a(int var1) {
            this.lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI = var1;
         }
      }
   }
   // --- Phase A L3: descriptor-exact synthetics restored from .analysis/me-octo-only.jar bytecode (javap -v flags); generator .analysis/phaseA/_L3_gen2.py ---
   public static void a(me.octo.client.lllIIIllIIlIIllIIIIIIlIIlllIIIIlIIIIIIIIIIllIIIlIlIlIllllIIIIllIlllIIIIlIIllIIIlllIII var0, int var1, int var2, java.lang.Object var3) {
      String[] var4 = lllIIllIlllIIlllllllIIlIllllllIIlIlIIlIIIlIlllIllIlIlIlIllllIlIlIIllIlIIIlIllllIlIllI.IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll.e();
      int var5 = var2 & 1;
      if (var4 == null) {
         var1 = var5;
      } else if (var5 != 0) {
         var1 = 0;
      }
      var0.a(var1);
   }
   public me.octo.client.lllIIllIlllIIlllllllIIlIllllllIIlIlIIlIIIlIlllIllIlIlIlIllllIlIlIIllIlIIIlIllllIlIllI.IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll g() {
      return me.octo.client.lllIIllIlllIIlllllllIIlIllllllIIlIlIIlIIIlIlllIllIlIlIlIllllIlIlIIllIlIIIlIllllIlIllI.super.g();
   }
   public int a(float var0) {
      return me.octo.client.lllIIllIlllIIlllllllIIlIllllllIIlIlIIlIIIlIlllIllIlIlIlIllllIlIlIIllIlIIIlIllllIlIllI.super.a(var0);
   }
   public int a(float var0, int var1) {
      return me.octo.client.lllIIllIlllIIlllllllIIlIllllllIIlIlIIlIIIlIlllIllIlIlIlIllllIlIlIIllIlIIIlIllllIlIllI.super.a(var0, var1);
   }
   public float a() {
      return me.octo.client.IlIIIIIlIIlIIIIlIlIIllIlllIlllIllIlIlIllllIIllIIIIllIllIlIlIIIIIIIIIlIlIIlIlIlIlIllIl.super.a();
   }
   public int b() {
      return me.octo.client.IlIIIIIlIIlIIIIlIlIIllIlllIlllIllIlIlIllllIIllIIIIllIllIlIlIIIIIIIIIlIlIIlIlIlIlIllIl.super.b();
   }
   public boolean a(net.minecraft.client.gui.GuiGraphicsExtractor var0, int var1, int var2, int var3, int var4, float var5) {
      return me.octo.client.IlIIIIIlIIlIIIIlIlIIllIlllIlllIllIlIlIllllIIllIIIIllIllIlIlIIIIIIIIIlIlIIlIlIlIlIllIl.super.a(var0, var1, var2, var3, var4, var5);
   }
   public boolean b(net.minecraft.client.gui.GuiGraphicsExtractor var0, int var1, int var2, int var3, int var4, float var5) {
      return me.octo.client.IlIIIIIlIIlIIIIlIlIIllIlllIlllIllIlIlIllllIIllIIIIllIllIlIlIIIIIIIIIlIlIIlIlIlIlIllIl.super.b(var0, var1, var2, var3, var4, var5);
   }
   public boolean a(net.minecraft.client.gui.GuiGraphicsExtractor var0, int var1, int var2, float var3, float var4, float var5, float var6) {
      return me.octo.client.IlIIIIIlIIlIIIIlIlIIllIlllIlllIllIlIlIllllIIllIIIIllIllIlIlIIIIIIIIIlIlIIlIlIlIlIllIl.super.a(var0, var1, var2, var3, var4, var5, var6);
   }
   public void a(char var0, int var1) {
      me.octo.client.IlIIIIIlIIlIIIIlIlIIllIlllIlllIllIlIlIllllIIllIIIIllIllIlIlIIIIIIIIIlIlIIlIlIlIlIllIl.super.a(var0, var1);
   }
   public void d() {
      me.octo.client.IlIIIIIlIIlIIIIlIlIIllIlllIlllIllIlIlIllllIIllIIIIllIllIlIlIIIIIIIIIlIlIIlIlIlIlIllIl.super.d();
   }
   public static me.octo.client.lIlIlllllllIIlIlIlllIIllIlllllIlllllllllIIlIlllIlIlIllIlIlIIlIlIIIllllllIIIlIIllllIIl b(me.octo.client.lllIIIllIIlIIllIIIIIIlIIlllIIIIlIIIIIIIIIIllIIIlIlIlIllllIIIIllIlllIIIIlIIllIIIlllIII var0) {
      return var0.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl;
   }
   public static void a(me.octo.client.lllIIIllIIlIIllIIIIIIlIIlllIIIIlIIIIIIIIIIllIIIlIlIlIllllIIIIllIlllIIIIlIIllIIIlllIII var0, int var1) {
      var0.a(var1);
   }

   public static final class IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI implements llIIIlIIlllIlIlllllIIIlIlIIIllIIIIllIlIIIIIIIIlIllIIlIIllIlIIlllIlIIlIlIIIIIlIlIlIlIl {
      private static String b;
      final lllIIIllIIlIIllIIIIIIlIIlllIIIIlIIIIIIIIIIllIIIlIlIlIllllIIIIllIlllIIIIlIIllIIIlllIII this$0;
      final float IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl;
      final float lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII;
      final float IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl;
      final float lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI;
      final float IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII;

      IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI(lllIIIllIIlIIllIIIIIIlIIlllIIIIlIIIIIIIIIIllIIIlIlIlIllllIIIIllIlllIIIIlIIllIIIlllIII var1, float var2, float var3, float var4, float var5, float var6) {
         this.this$0 = var1;
         this.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl = var2;
         this.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII = var3;
         this.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl = var4;
         this.lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI = var5;
         this.IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII = var6;
         super();
      }

      @Override
      public void e() {
         lllIIIllIIlIIllIIIIIIlIIlllIIIIlIIIIIIIIIIllIIIlIlIlIllllIIIIllIlllIIIIlIIllIIIlllIII.a(this.this$0, 0, 1, null);
         float var1 = me.octo.client.utils.lIIIIIllIIIlIIlIllIlIllllIlIlIIIllIlllllIlIllIIllllIIlIllIIIlllIIIllIIlIlIlIlIIIIIlIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.a(this.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl, 26.0F, this.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII, this.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl, this.lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI, this.IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII) + 6.0F;
         me.octo.client.utils.lIIIIIllIIIlIIlIllIlIllllIlIlIIIllIlllllIlIllIIllllIIlIllIIIlllIIIllIIlIlIlIlIIIIIlIl var2 = me.octo.client.utils.lIIIIIllIIIlIIlIllIlIllllIlIlIIIllIlllllIlIllIIllllIIlIllIIIlllIIIllIIlIlIlIlIIIIIlIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl;
         String var3 = lllIIIllIIlIIllIIIIIIlIIlllIIIIlIIIIIIIIIIllIIIlIlIlIllllIIIIllIlllIIIIlIIllIIIlllIII.b(this.this$0).Z();
         me.octo.client.utils.lIIIIIllIIIlIIlIllIlIllllIlIlIIIllIlllllIlIllIIllllIIlIllIIIlllIIIllIIlIlIlIlIIIIIlIl.a(var2, b + var3,
            this.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII, this.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl, IllIIIlIIIIllIIlIlIIIlllIIllllIllllllIlIlIlIIlllIlIlIllllIIlIlIIlIIIlIIIIlIIlIIIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.ah().a(140), var1, 0L, 32, null);
      }

      @Override
      public void a(char var1, int var2) {
         llIIIlIIlllIlIlllllIIIlIlIIIllIIIIllIlIIIIIIIIlIllIIlIIllIlIIlllIlIIlIlIIIIIlIlIlIlIl.super.a(var1, var2);
      }

      @Override
      public void d() {
         llIIIlIIlllIlIlllllIIIlIlIIIllIIIIllIlIIIIIIIIlIllIIlIIllIlIIlllIlIIlIlIIIIIlIlIlIlIl.super.d();
      }

      @Override
      public boolean a(int var1, int var2, int var3, int var4, int var5, int var6) {
         return llIIIlIIlllIlIlllllIIIlIlIIIllIIIIllIlIIIIIIIIlIllIIlIIllIlIIlllIlIIlIlIIIIIlIlIlIlIl.super.a(var1, var2, var3, var4, var5, var6);
      }

      static {
         pxClinit: {
         char[] var10003 = "#Y\u000b\u0001z8m)\u0011".toCharArray();
         int var10004 = var10003.length;
         int var0 = 0;
         byte var6x = 1;
         char[] var10002 = var10003;
         int var1x = var10004;
         byte var10;
         char[] var10005;
         int var10006;
         if (var10004 <= 1) {
            var10005 = var10003;
            var10 = 1;
            var10006 = var0;
         } else {
            var6x = 1;
            var1x = var10004;
            if (var10004 <= var0) {
               String var9x = new String(var10003).intern();
               byte var4x = -1;
               b = var9x;
               break pxClinit;
            }

            var10005 = var10003;
            var10 = 1;
            var10006 = var0;
         }

         while (true) {
            var10005[var10006] = (char)(var10005[var10006] ^ var10 ^ switch (var0 % 7) {
               case 0 -> 70;
               case 1 -> 42;
               case 2 -> 101;
               case 3 -> 112;
               case 4 -> 22;
               case 5 -> 88;
               default -> 5;
            });
            var0++;
            if (var6x == 0) {
               var10006 = var6x;
               var10005 = var10002;
               var10 = var6x;
            } else {
               if (var1x <= var0) {
                  String var8x = new String(var10002).intern();
                  byte var3x = -1;
                  b = var8x;
                  break pxClinit;
               }

               var10005 = var10002;
               var10 = var6x;
               var10006 = var0;
            }
         }
         }
      }
   }

   public static final class IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll implements llIIIlIIlllIlIlllllIIIlIlIIIllIIIIllIlIIIIIIIIlIllIIlIIllIlIIlllIlIIlIlIIIIIlIlIlIlIl {
      private static String b;
      final lllIIIllIIlIIllIIIIIIlIIlllIIIIlIIIIIIIIIIllIIIlIlIlIllllIIIIllIlllIIIIlIIllIIIlllIII this$0;
      final int IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl;
      final float lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII;
      final float IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl;
      final float lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI;
      final float IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII;
      final float IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI;
      final float IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll;

      IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll(lllIIIllIIlIIllIIIIIIlIIlllIIIIlIIIIIIIIIIllIIIlIlIlIllllIIIIllIlllIIIIlIIllIIIlllIII var1, int var2, float var3, float var4, float var5, float var6, float var7, float var8) {
         this.this$0 = var1;
         this.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl = var2;
         this.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII = var3;
         this.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl = var4;
         this.lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI = var5;
         this.IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII = var6;
         this.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI = var7;
         this.IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll = var8;
         super();
      }

      @Override
      public void e() {
         lllIIIllIIlIIllIIIIIIlIIlllIIIIlIIIIIIIIIIllIIIlIlIlIllllIIIIllIlllIIIIlIIllIIIlllIII.b(this.this$0).c(this.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl);
         float var1 = me.octo.client.utils.lIIIIIllIIIlIIlIllIlIllllIlIlIIIllIlllllIlIllIIllllIIlIllIIIlllIIIllIIlIlIlIlIIIIIlIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.a(this.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII, this.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl, this.lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI, this.IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII, this.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI, this.IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll) + 4.0F;
         me.octo.client.utils.lIIIIIllIIIlIIlIllIlIllllIlIlIIIllIlllllIlIllIIllllIIlIllIIIlllIIIllIIlIlIlIlIIIIIlIl var2 = me.octo.client.utils.lIIIIIllIIIlIIlIllIlIllllIlIlIIIllIlllllIlIllIIllllIIlIllIIIlllIIIllIIlIlIlIlIIIIIlIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl;
         String var3 = lllIIIllIIlIIllIIIIIIlIIlllIIIIlIIIIIIIIIIllIIIlIlIlIllllIIIIllIlllIIIIlIIllIIIlllIII.b(this.this$0).Z();
         int var4 = this.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl;
         var2.a(b + var3 + ":" + var4,
            this.lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI, this.IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII, IllIIIlIIIIllIIlIlIIIlllIIllllIllllllIlIlIlIIlllIlIlIllllIIlIlIIlIIIlIIIIlIIlIIIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.ah().a(170), var1, 420L);
         lllIIIllIIlIIllIIIIIIlIIlllIIIIlIIIIIIIIIIllIIIlIlIlIllllIIIIllIlllIIIIlIIllIIIlllIII.a(this.this$0, this.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl);
      }

      @Override
      public void a(char var1, int var2) {
         llIIIlIIlllIlIlllllIIIlIlIIIllIIIIllIlIIIIIIIIlIllIIlIIllIlIIlllIlIIlIlIIIIIlIlIlIlIl.super.a(var1, var2);
      }

      @Override
      public void d() {
         llIIIlIIlllIlIlllllIIIlIlIIIllIIIIllIlIIIIIIIIlIllIIlIIllIlIIlllIlIIlIlIIIIIlIlIlIlIl.super.d();
      }

      @Override
      public boolean a(int var1, int var2, int var3, int var4, int var5, int var6) {
         return llIIIlIIlllIlIlllllIIIlIlIIIllIIIIllIlIIIIIIIIlIllIIlIIllIlIIlllIlIIlIlIIIIIlIlIlIlIl.super.a(var1, var2, var3, var4, var5, var6);
      }

      static {
         pxClinit: {
         char[] var10003 = "\u0015)R\u001dGmJ\u001ca".toCharArray();
         int var10004 = var10003.length;
         int var0 = 0;
         byte var6 = 80;
         char[] var10002 = var10003;
         int var1 = var10004;
         byte var10;
         char[] var10005;
         int var10006;
         if (var10004 <= 1) {
            var10005 = var10003;
            var10 = 80;
            var10006 = var0;
         } else {
            var6 = 80;
            var1 = var10004;
            if (var10004 <= var0) {
               String var9 = new String(var10003).intern();
               byte var4 = -1;
               b = var9;
               break pxClinit;
            }

            var10005 = var10003;
            var10 = 80;
            var10006 = var0;
         }

         while (true) {
            var10005[var10006] = (char)(var10005[var10006] ^ var10 ^ switch (var0 % 7) {
               case 0 -> 33;
               case 1 -> 11;
               case 2 -> 109;
               case 3 -> 61;
               case 4 -> 126;
               case 5 -> 73;
               default -> 127;
            });
            var0++;
            if (var6 == 0) {
               var10006 = var6;
               var10005 = var10002;
               var10 = var6;
            } else {
               if (var1 <= var0) {
                  String var8 = new String(var10002).intern();
                  byte var3 = -1;
                  b = var8;
                  break pxClinit;
               }

               var10005 = var10002;
               var10 = var6;
               var10006 = var0;
            }
         }
         }
      }
   }
}
