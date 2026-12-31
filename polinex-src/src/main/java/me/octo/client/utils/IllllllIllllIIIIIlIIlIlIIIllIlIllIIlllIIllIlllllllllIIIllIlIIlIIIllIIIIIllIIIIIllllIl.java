package me.octo.client.utils;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.lwjgl.nanovg.NVGColor;
import org.lwjgl.nanovg.NVGPaint;
import org.lwjgl.nanovg.NanoVG;

public final class IllllllIllllIIIIIlIIlIlIIIllIlIllIIlllIIllIlllllllllIIIllIlIIlIIIllIIIIIllIIIIIllllIl {
   public static void a(IllllllIllllIIIIIlIIlIlIIIllIlIllIIlllIIllIlllllllllIIIllIlIIlIIIllIIIIIllIIIIIllllIl p0, String p1, float p2, float p3, float p4, float p5, int p6, Object p7) {
      // SYNB1-defaultarg
      if ((p6 & 16) != 0) { p5 = 1.0F; }
      p0.a(p1, p2, p3, p4, p5);
   }

   // The original null branch forwards the complete mask bit as an image ID.
   public static void a(IllllllIllllIIIIIlIIlIlIIIllIlIllIIlllIIllIlllllllllIIIllIlIIlIIIllIIIIIllIIIIIllllIl p0, List p1, String p2, float p3, float p4, float p5, float p6, boolean p7, int p8, Object p9) {
      if (lllIIlIllIIIIIlIIIIlIllllllIIllIlIlIIlllllIIlIIlIIIIlIIllIIIlIlIIIllllIIIIlIlIIIIlIIl.j() == null) {
         p0.a(p1, p2, p3, p4, p5, p6, p8 & 32);
         return;
      }
      if ((p8 & 32) != 0) { p6 = 1.0F; }
      if ((p8 & 64) != 0) { p7 = false; }
      p0.a(p1, p2, p3, p4, p5, p6, p7);
   }

   public static void a(IllllllIllllIIIIIlIIlIlIIIllIlIllIIlllIIllIlllllllllIIIllIlIIlIIIllIIIIIllIIIIIllllIl p0, String p1, String p2, String p3, float p4, float p5, float p6, float p7, boolean p8, int p9, Object p10) {
      if (lllIIlIllIIIIIlIIIIlIllllllIIllIlIlIIlllllIIlIIlIIIIlIIllIIIlIlIIIllllIIIIlIlIIIIlIIl.j() == null) {
         p0.a(p1, p2, p3, p4, p5, p6, p7, p9 & 64);
         return;
      }
      if ((p9 & 64) != 0) { p7 = 1.0F; }
      if ((p9 & 128) != 0) { p8 = false; }
      p0.a(p1, p2, p3, p4, p5, p6, p7, p8);
   }

   static void a(IllllllIllllIIIIIlIIlIlIIIllIlIllIIlllIIllIlllllllllIIIllIlIIlIIIllIIIIIllIIIIIllllIl p0, long p1, String p2, float p3, float p4, float p5, int p6, int p7, int p8, float p9, boolean p10, int p11, Object p12) {
      if (lllIIlIllIIIIIlIIIIlIllllllIIllIlIlIIlllllIIlIIlIIIIlIIllIIIlIlIIIllllIIIIlIlIIIIlIIl.j() == null) {
         p0.a(p1, p2, p3, p4, p5, p6, p7, p8, p9, p11 & 512);
         return;
      }
      if ((p11 & 512) != 0) { p10 = false; }
      p0.a(p1, p2, p3, p4, p5, p6, p7, p8, p9, p10);
   }

   @NotNull
   public static IllllllIllllIIIIIlIIlIlIIIllIlIllIIlllIIllIlllllllllIIIllIlIIlIIIllIIIIIllIIIIIllllIl IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl;
   @NotNull
   private static NVGPaint lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII;
   @NotNull
   private static NVGColor IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl;
   @NotNull
   private static float[] lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI;
   @NotNull
   private static float[] IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII;
   private static float IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI;
   private static String[] a;
   private static String[] b;

   private IllllllIllllIIIIIlIIlIlIIIllIlIllIIlllIIllIlllllllllIIIllIlIIlIIIllIIIIIllIIIIIllllIl() {
   }

   public final void a(@NotNull String var1, float var2, float var3, float var4, float var5) {
      short var10001 = 28202;
      short var10002 = 30920;
      Intrinsics.checkNotNullParameter(var1, "texturePath");
      a(this, var1, var1, var1, var2, var3, var4, var5, false, 128, null);
   }

   public final void a(
      @NotNull List<IllllllIllllIIIIIlIIlIlIIIllIlIllIIlllIIllIlllllllllIIIllIlIIlIIIllIIIIIllIIIIIllllIl.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll> var1,
      @Nullable String var2,
      float var3,
      float var4,
      float var5,
      float var6,
      boolean var7
   ) {
      this.a(var1, var2, var3, var4, var5, var6, var7 ? 1 : 0);
   }

   private final void a(
      @NotNull List<IllllllIllllIIIIIlIIlIlIIIllIlIllIIlllIIllIlllllllllIIIllIlIIlIIIllIIIIIllIIIIIllllIl.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll> var1,
      @Nullable String var2,
      float var3,
      float var4,
      float var5,
      float var6,
      int var7
   ) {
      String var10000 = lllIIlIllIIIIIlIIIIlIllllllIIllIlIlIIlllllIIlIIlIIIIlIIllIIIlIlIIIllllIIIIlIlIIIIlIIl.j();
      short var10002 = 28205;
      short var10003 = 944;
      Intrinsics.checkNotNullParameter(var1, "blocks");
      String var8 = var10000;
      if (!var1.isEmpty()) {
         float var9 = var5 * 0.55F;
         float var10 = var5 * 0.62F;
         float var11 = var3 + var5 * 0.0F;
         float var12 = var4 + var5 * 0.1F;
         float var13 = var3 + var5 * 0.34F;
         float var14 = var4 + var5 * 0.02F;
         float var15 = var3 + var5 * 0.18F;
         float var16 = var4 + var5 * 0.38F;
         // getOrElse(0) tests the size even though both paths read index zero.
         if (var8 != null) {
            var1.size();
         }
         IllllllIllllIIIIIlIIlIlIIIllIlIllIIlllIIllIlllllllllIIIllIlIIlIIIllIIIIIllIIIIIllllIl.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll var17 = var1.get(0);
         IllllllIllllIIIIIlIIlIlIIIllIlIllIIlllIIllIlllllllllIIIllIlIIlIIIllIIIIIllIIIIIllllIl.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll var18 = var8 == null || var1.size() > 1
            ? var1.get(1)
            : var17;
         IllllllIllllIIIIIlIIlIlIIIllIlIllIIlllIIllIlllllllllIIIllIlIIlIIIllIIIIIllIIIIIllllIl.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll var24 = var8 == null || var1.size() > 2
            ? var1.get(2)
            : var18;
         this.a(var17.a(), var17.b(), var17.c(), var11, var12, var9, var6, var7);
         this.a(var18.a(), var18.b(), var18.c(), var13, var14, var9, var6, var7);
         this.a(var24.a(), var24.b(), var24.c(), var15, var16, var10, var6, var7);
         if (var2 != null) {
            label50: {
               float var25 = var5 * 0.7F;
               float var27 = var3 + (var5 - var25) * 0.5F + var5 * 0.04F;
               float var28 = var4 + var5 * 0.12F;
               lllIIlIllIIIIIlIIIIlIllllllIIllIlIlIIlllllIIlIIlIIIIlIIllIIIlIlIIIllllIIIIlIlIIIIlIIl.g();
               lllIIlIllIIIIIlIIIIlIllllllIIllIlIlIIlllllIIlIIlIIIIlIIllIIIlIlIIIllllIIIIlIlIIIIlIIl var35 = lllIIlIllIIIIIlIIIIlIllllllIIllIlIlIIlllllIIlIIlIIIIlIIllIIIlIlIIIllllIIIIlIlIIIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl;
               if (var8 != null) {
                  lllIIlIllIIIIIlIIIIlIllllllIIllIlIlIIlllllIIlIIlIIIIlIIllIIIlIlIIIllllIIIIlIlIIIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl
                     .b(var6);
                  if (var7 != 0) {
                     lllIIlIllIIIIIlIIIIlIllllllIIllIlIlIIlllllIIlIIlIIIIlIIllIIIlIlIIIllllIIIIlIlIIIIlIIl.b(
                        lllIIlIllIIIIIlIIIIlIllllllIIllIlIlIIlllllIIlIIlIIIIlIIllIIIlIlIIIllllIIIIlIlIIIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl,
                        var2,
                        var27,
                        var28,
                        var25,
                        var25,
                        0.0F,
                        32,
                        null);
                     if (var8 != null) {
                        break label50;
                     }
                  }

                  var35 = lllIIlIllIIIIIlIIIIlIllllllIIllIlIlIIlllllIIlIIlIIIIlIIllIIIlIlIIIllllIIIIlIlIIIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl;
               }

               lllIIlIllIIIIIlIIIIlIllllllIIllIlIlIIlllllIIlIIlIIIIlIIllIIIlIlIIIllllIIIIlIlIIIIlIIl.a(var35, var2, var27, var28, var25, var25, 0.0F, 32, null);
            }

            lllIIlIllIIIIIlIIIIlIllllllIIllIlIlIIlllllIIlIIlIIIIlIIllIIIlIlIIIllllIIIIlIlIIIIlIIl.h();
         }
      }
   }

   public final void a(@NotNull String var1, @NotNull String var2, @NotNull String var3, float var4, float var5, float var6, float var7, boolean var8) {
      this.a(var1, var2, var3, var4, var5, var6, var7, var8 ? 1 : 0);
   }

   private final void a(@NotNull String var1, @NotNull String var2, @NotNull String var3, float var4, float var5, float var6, float var7, int var8) {
      short var10001 = 28206;
      short var10002 = -24105;
      Intrinsics.checkNotNullParameter(var1, "topTexture");
      var10001 = 28201;
      var10002 = 25137;
      Intrinsics.checkNotNullParameter(var2, "sideTexture");
      var10001 = 28207;
      var10002 = 13133;
      Intrinsics.checkNotNullParameter(var3, "frontTexture");
      lllIIlIllIIIIIlIIIIlIllllllIIllIlIlIIlllllIIlIIlIIIIlIIllIIIlIlIIIllllIIIIlIlIIIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl
         .c();
      long var9 = lllIIlIllIIIIIlIIIIlIllllllIIllIlIlIIlllllIIlIIlIIIIlIIllIIIlIlIIIllllIIIIlIlIIIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl
         .b();
      float var12 = var5 + (var6 - 0.8165F * var6) * 0.5F;
      float var13 = var4 + var6 * 0.5F;
      float var14 = var12 + 0.8165F * var6 * 0.5F;
      float var15 = 22.5F;
      float var16 = var15 * (float) (Math.PI / 180.0);
      lllIIlIllIIIIIlIIIIlIllllllIIllIlIlIIlllllIIlIIlIIIIlIIllIIIlIlIIIllllIIIIlIlIIIIlIIl.g();
      NanoVG.nvgGlobalAlpha(var9, var7);
      NanoVG.nvgTranslate(var9, var13, var14);
      NanoVG.nvgRotate(var9, var16);
      NanoVG.nvgTranslate(var9, -var13, -var14);
      this.a(var9, var1, var6, var12, var4, 2, 3, 6, 1.0F, var8);
      this.a(var9, var3, var6, var12, var4, 6, 7, 5, 0.8F, var8);
      this.a(var9, var2, var6, var12, var4, 7, 3, 4, 0.6F, var8);
      lllIIlIllIIIIIlIIIIlIllllllIIllIlIlIIlllllIIlIIlIIIIlIIllIIIlIlIIIllllIIIIlIlIIIIlIIl.h();
   }

   private final void a(long var1, String var3, float var4, float var5, float var6, int var7, int var8, int var9, float var10, boolean var11) {
      this.a(var1, var3, var4, var5, var6, var7, var8, var9, var10, var11 ? 1 : 0);
   }

   private final void a(long var1, String var3, float var4, float var5, float var6, int var7, int var8, int var9, float var10, int var11) {
      String var12 = lllIIlIllIIIIIlIIIIlIllllllIIllIlIlIIlllllIIlIIlIIIIlIIllIIIlIlIIIllllIIIIlIlIIIIlIIl.j();
      int var10000 = var11;
      if (var12 != null) {
         var10000 = var11 != 0
            ? lllIIlIllIIIIIlIIIIlIllllllIIllIlIlIIlllllIIlIIlIIIIlIIllIIIlIlIIIllllIIIIlIlIIIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl
               .e(var3)
            : lllIIlIllIIIIIlIIIIlIllllllIIllIlIlIIlllllIIlIIlIIIIlIIllIIIlIlIIIllllIIIIlIlIIIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl
               .c(var3);
      }

      int var13 = var10000;
      float var14 = var6 + lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI[var7] * var4;
      float var15 = var5 + IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII[var7] * var4;
      float var16 = var6 + lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI[var8] * var4;
      float var17 = var5 + IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII[var8] * var4;
      float var18 = var6 + lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI[var9] * var4;
      float var19 = var5 + IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII[var9] * var4;
      float var20 = var16 - var14;
      float var21 = var17 - var15;
      float var22 = var18 - var14;
      float var23 = var19 - var15;
      lllIIlIllIIIIIlIIIIlIllllllIIllIlIlIIlllllIIlIIlIIIIlIIllIIIlIlIIIllllIIIIlIlIIIIlIIl.g();
      NanoVG.nvgTransform(var1, var20, var21, var22, var23, var14, var15);
      NanoVG.nvgImagePattern(
         var1, 0.0F, 0.0F, 1.0F, 1.0F, 0.0F, var13, 1.0F, lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII
      );
      NanoVG.nvgBeginPath(var1);
      NanoVG.nvgRect(var1, 0.0F, 0.0F, 1.0F, 1.0F);
      NanoVG.nvgFillPaint(var1, lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII);
      NanoVG.nvgFill(var1);
      if (var12 != null) {
         if (var10 < 0.95F) {
            NanoVG.nvgBeginPath(var1);
            NanoVG.nvgRect(var1, 0.0F, 0.0F, 1.0F, 1.0F);
            NanoVG.nvgRGBAf(0.0F, 0.0F, 0.0F, 1.0F - var10, IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl);
            NanoVG.nvgFillColor(var1, IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl);
            NanoVG.nvgFill(var1);
         }

         lllIIlIllIIIIIlIIIIlIllllllIIllIlIlIIlllllIIlIIlIIIIlIIllIIIlIlIIIllllIIIIlIlIIIIlIIl.h();
      }
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static {
   pxClinit: { // PX-FIX
      char[] var24 = null; // PX-FIX
      String[] var5 = new String[7];
      int var3 = 0;
      String var2 = "¾¥w+9ãëÿ\u00826,\u000b\u0094\"\u001cGØdÃB,j\u001e\u000b²È#\u0086\u0081xð\u0010à\u0086\u001c\u000b\rò\u0001Á÷¾2T¹CK\f¶\u009f\u001f\u001fL\u0010p\u0006OÎß>";
      int var4 = "¾¥w+9ãëÿ\u00826,\u000b\u0094\"\u001cGØdÃB,j\u001e\u000b²È#\u0086\u0081xð\u0010à\u0086\u001c\u000b\rò\u0001Á÷¾2T¹CK\f¶\u009f\u001f\u001fL\u0010p\u0006OÎß>"
         .length();
      char var1 = 11;
      int var9 = -1;

      label52:
      while (true) {
         byte var10000 = 100;
         String var10001 = var2.substring(++var9, var9 + var1);
         short var10002 = -1;

         while (true) {
            label47: {
               char[] var30 = var10001.toCharArray();
               int var10004 = var30.length;
               int var6 = 0;
               byte var33 = var10000;
               var24 = var30;
               int var18 = var10004;
               byte var40;
               char[] var44;
               int var10006;
               if (var10004 <= 1) {
                  var44 = var30;
                  var40 = var10000;
                  var10006 = var6;
               } else {
                  var33 = var10000;
                  var18 = var10004;
                  if (var10004 <= var6) {
                     break label47;
                  }

                  var44 = var30;
                  var40 = var10000;
                  var10006 = var6;
               }

               while (true) {
                  var44[var10006] = (char)(var44[var10006] ^ var40 ^ switch (var6 % 7) {
                     case 0 -> 6;
                     case 1 -> 17;
                     case 2 -> 36;
                     case 3 -> 116;
                     case 4 -> 53;
                     case 5 -> 98;
                     default -> 40;
                  });
                  var6++;
                  if (var33 == 0) {
                     var10006 = var33;
                     var44 = var24;
                     var40 = var33;
                  } else {
                     if (var18 <= var6) {
                        break;
                     }

                     var44 = var24;
                     var40 = var33;
                     var10006 = var6;
                  }
               }
            }

            String var35 = new String(var24).intern();
            switch (var10002) {
               case 0:
                  var5[var3++] = var35;
                  if ((var9 += var1) >= var4) {
                     a = var5;
                     b = new String[7];
                     IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl = new IllllllIllllIIIIIlIIlIlIIIllIlIllIIlllIIllIlllllllllIIIllIlIIlIIIllIIIIIllIIIIIllllIl();
                     NVGPaint var12 = NVGPaint.malloc();
                     var10002 = 28200;
                     short var36 = -14622;
                     Intrinsics.checkNotNullExpressionValue(var12, "malloc(...)");
                     lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII = var12;
                     NVGColor var13 = NVGColor.malloc();
                     var10002 = 28203;
                     short var37 = 7453;
                     Intrinsics.checkNotNullExpressionValue(var13, "malloc(...)");
                     IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl = var13;
                     float[] var7 = new float[]{1.0F, 0.5774F, 0.366F, 0.7887F, 0.634F, 0.2113F, 0.0F, 0.4226F};
                     lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI = var7;
                     var7 = new float[]{0.5176F, 0.5176F, 0.0F, 0.0F, 0.8165F, 0.8165F, 0.2989F, 0.2989F};
                     IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII = var7;
                     break pxClinit; // PX-FIX
                  }

                  var1 = var2.charAt(var9);
                  break;
               default:
                  var5[var3++] = var35;
                  if ((var9 += var1) < var4) {
                     var1 = var2.charAt(var9);
                     continue label52;
                  }

                  var2 = "«Y0\u0080\u0087qèMªØ\u0006\u0080Ä\u009eg W";
                  var4 = "«Y0\u0080\u0087qèMªØ\u0006\u0080Ä\u009eg W".length();
                  var1 = '\n';
                  var9 = -1;
            }

            var10000 = 67;
            var10001 = var2.substring(++var9, var9 + var1);
            var10002 = 0;
         }
      }
   } // PX-FIX end pxClinit
   }

   private static String a(int var0, int var1) {
      int var2 = (var0 ^ 28203) & 65535;
      if (b[var2] == null) {
         char[] var3 = a[var2].toCharArray();

         short var4 = switch (var3[0] & 0xFF) {
            case 0 -> 30;
            case 1 -> 218;
            case 2 -> 148;
            case 3 -> 101;
            case 4 -> 104;
            case 5 -> 129;
            case 6 -> 20;
            case 7 -> 214;
            case 8 -> 159;
            case 9 -> 43;
            case 10 -> 220;
            case 11 -> 194;
            case 12 -> 37;
            case 13 -> 46;
            case 14 -> 84;
            case 15 -> 91;
            case 16 -> 138;
            case 17 -> 143;
            case 18 -> 51;
            case 19 -> 27;
            case 20 -> 168;
            case 21 -> 89;
            case 22 -> 80;
            case 23 -> 47;
            case 24 -> 213;
            case 25 -> 180;
            case 26 -> 29;
            case 27 -> 38;
            case 28 -> 223;
            case 29 -> 181;
            case 30 -> 219;
            case 31 -> 153;
            case 32 -> 182;
            case 33 -> 50;
            case 34 -> 69;
            case 35 -> 113;
            case 36 -> 125;
            case 37 -> 186;
            case 38 -> 110;
            case 39 -> 237;
            case 40 -> 34;
            case 41 -> 204;
            case 42 -> 216;
            case 43 -> 15;
            case 44 -> 115;
            case 45 -> 184;
            case 46 -> 99;
            case 47 -> 225;
            case 48 -> 211;
            case 49 -> 187;
            case 50 -> 81;
            case 51 -> 161;
            case 52 -> 199;
            case 53 -> 185;
            case 54 -> 158;
            case 55 -> 141;
            case 56 -> 202;
            case 57 -> 42;
            case 58 -> 60;
            case 59 -> 221;
            case 60 -> 166;
            case 61 -> 94;
            case 62 -> 83;
            case 63 -> 18;
            case 64 -> 86;
            case 65 -> 5;
            case 66 -> 0;
            case 67 -> 57;
            case 68 -> 35;
            case 69 -> 121;
            case 70 -> 76;
            case 71 -> 251;
            case 72 -> 56;
            case 73 -> 100;
            case 74 -> 72;
            case 75 -> 242;
            case 76 -> 191;
            case 77 -> 231;
            case 78 -> 98;
            case 79 -> 112;
            case 80 -> 154;
            case 81 -> 252;
            case 82 -> 147;
            case 83 -> 118;
            case 84 -> 178;
            case 85 -> 149;
            case 86 -> 175;
            case 87 -> 116;
            case 88 -> 215;
            case 89 -> 200;
            case 90 -> 33;
            case 91 -> 75;
            case 92 -> 133;
            case 93 -> 238;
            case 94 -> 109;
            case 95 -> 183;
            case 96 -> 123;
            case 97 -> 52;
            case 98 -> 152;
            case 99 -> 247;
            case 100 -> 244;
            case 101 -> 8;
            case 102 -> 229;
            case 103 -> 150;
            case 104 -> 254;
            case 105 -> 63;
            case 106 -> 17;
            case 107 -> 65;
            case 108 -> 255;
            case 109 -> 6;
            case 110 -> 105;
            case 111 -> 224;
            case 112 -> 139;
            case 113 -> 95;
            case 114 -> 127;
            case 115 -> 246;
            case 116 -> 26;
            case 117 -> 4;
            case 118 -> 171;
            case 119 -> 144;
            case 120 -> 59;
            case 121 -> 1;
            case 122 -> 174;
            case 123 -> 22;
            case 124 -> 66;
            case 125 -> 201;
            case 126 -> 228;
            case 127 -> 85;
            case 128 -> 136;
            case 129 -> 198;
            case 130 -> 24;
            case 131 -> 93;
            case 132 -> 45;
            case 133 -> 130;
            case 134 -> 132;
            case 135 -> 235;
            case 136 -> 32;
            case 137 -> 169;
            case 138 -> 7;
            case 139 -> 78;
            case 140 -> 111;
            case 141 -> 212;
            case 142 -> 241;
            case 143 -> 16;
            case 144 -> 164;
            case 145 -> 179;
            case 146 -> 21;
            case 147 -> 14;
            case 148 -> 54;
            case 149 -> 40;
            case 150 -> 13;
            case 151 -> 163;
            case 152 -> 124;
            case 153 -> 176;
            case 154 -> 92;
            case 155 -> 12;
            case 156 -> 53;
            case 157 -> 236;
            case 158 -> 140;
            case 159 -> 58;
            case 160 -> 137;
            case 161 -> 248;
            case 162 -> 19;
            case 163 -> 97;
            case 164 -> 120;
            case 165 -> 250;
            case 166 -> 119;
            case 167 -> 48;
            case 168 -> 103;
            case 169 -> 190;
            case 170 -> 157;
            case 171 -> 232;
            case 172 -> 82;
            case 173 -> 243;
            case 174 -> 39;
            case 175 -> 206;
            case 176 -> 208;
            case 177 -> 10;
            case 178 -> 165;
            case 179 -> 134;
            case 180 -> 188;
            case 181 -> 74;
            case 182 -> 62;
            case 183 -> 135;
            case 184 -> 90;
            case 185 -> 25;
            case 186 -> 253;
            case 187 -> 222;
            case 188 -> 189;
            case 189 -> 11;
            case 190 -> 192;
            case 191 -> 23;
            case 192 -> 107;
            case 193 -> 128;
            case 194 -> 162;
            case 195 -> 41;
            case 196 -> 203;
            case 197 -> 9;
            case 198 -> 102;
            case 199 -> 2;
            case 200 -> 64;
            case 201 -> 172;
            case 202 -> 73;
            case 203 -> 55;
            case 204 -> 239;
            case 205 -> 126;
            case 206 -> 196;
            case 207 -> 217;
            case 208 -> 142;
            case 209 -> 79;
            case 210 -> 28;
            case 211 -> 49;
            case 212 -> 155;
            case 213 -> 146;
            case 214 -> 71;
            case 215 -> 170;
            case 216 -> 77;
            case 217 -> 67;
            case 218 -> 96;
            case 219 -> 145;
            case 220 -> 108;
            case 221 -> 205;
            case 222 -> 249;
            case 223 -> 210;
            case 224 -> 31;
            case 225 -> 106;
            case 226 -> 156;
            case 227 -> 160;
            case 228 -> 209;
            case 229 -> 117;
            case 230 -> 240;
            case 231 -> 68;
            case 232 -> 230;
            case 233 -> 122;
            case 234 -> 36;
            case 235 -> 173;
            case 236 -> 226;
            case 237 -> 197;
            case 238 -> 61;
            case 239 -> 177;
            case 240 -> 245;
            case 241 -> 114;
            case 242 -> 167;
            case 243 -> 227;
            case 244 -> 131;
            case 245 -> 234;
            case 246 -> 70;
            case 247 -> 87;
            case 248 -> 207;
            case 249 -> 3;
            case 250 -> 151;
            case 251 -> 193;
            case 252 -> 233;
            case 253 -> 88;
            case 254 -> 44;
            default -> 195;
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

         b[var2] = new String(var3).intern();
      }

      return b[var2];
   }

   public static final class llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll {
      @NotNull
      private final String IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl;
      @NotNull
      private final String lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII;
      @NotNull
      private final String IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl;
      private static String[] a;
      private static String[] b;

      public llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll(
         @NotNull String var1, @NotNull String var2, @NotNull String var3
      ) {
         short var10001 = -29788;
         short var10002 = -26560;
         Intrinsics.checkNotNullParameter(var1, "top");
         var10001 = -29789;
         var10002 = 3358;
         Intrinsics.checkNotNullParameter(var2, "side");
         var10001 = -29785;
         var10002 = 23108;
         Intrinsics.checkNotNullParameter(var3, "front");
         super();
         this.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl = var1;
         this.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII = var2;
         this.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl = var3;
      }

      @NotNull
      public final String a() {
         return this.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl;
      }

      @NotNull
      public final String b() {
         return this.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII;
      }

      @NotNull
      public final String c() {
         return this.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl;
      }

      @NotNull
      public final String d() {
         return this.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl;
      }

      @NotNull
      public final String e() {
         return this.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII;
      }

      @NotNull
      public final String f() {
         return this.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl;
      }

      @NotNull
      public final IllllllIllllIIIIIlIIlIlIIIllIlIllIIlllIIllIlllllllllIIIllIlIIlIIIllIIIIIllIIIIIllllIl.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll a(
         @NotNull String var1, @NotNull String var2, @NotNull String var3
      ) {
         short var10001 = -29791;
         short var10002 = 19033;
         Intrinsics.checkNotNullParameter(var1, "top");
         var10001 = -29792;
         var10002 = 30555;
         Intrinsics.checkNotNullParameter(var2, "side");
         var10001 = -29790;
         var10002 = 22703;
         Intrinsics.checkNotNullParameter(var3, "front");
         return new IllllllIllllIIIIIlIIlIlIIIllIlIllIIlllIIllIlllllllllIIIllIlIIlIIIllIIIIIllIIIIIllllIl.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll(
            var1, var2, var3
         );
      }

      @NotNull
      @Override
      public String toString() {
         short var10000 = -29786;
         String var1 = this.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl;
         String var2 = this.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII;
         String var3 = this.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl;
         short var10001 = -28340;
         short var10002 = -29787;
         short var10003 = 18020;
         short var10004 = -29784;
         short var10005 = -30733;
         return "BlockTex(top=" + var3 + ", side=" + var2 + ", front=" + var1 + ")";
      }

      @Override
      public int hashCode() {
         int var1 = this.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.hashCode();
         var1 = var1 * 31 + this.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII.hashCode();
         return var1 * 31 + this.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl.hashCode();
      }

      @Override
      public boolean equals(@Nullable Object var1) {
         String var2 = lllIIlIllIIIIIlIIIIlIllllllIIllIlIlIIlllllIIlIIlIIIIlIIllIIIlIlIIIllllIIIIlIlIIIIlIIl.j();
         Object var10000 = this;
         if (var2 != null) {
            if (this == var1) {
               return true;
            }

            var10000 = var1;
         }

         if (var2 != null) {
            if (!(
               var10000 instanceof IllllllIllllIIIIIlIIlIlIIIllIlIllIIlllIIllIlllllllllIIIllIlIIlIIIllIIIIIllIIIIIllllIl.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll
            )) {
               return false;
            }

            var10000 = var1;
         }

         IllllllIllllIIIIIlIIlIlIIIllIlIllIIlllIIllIlllllllllIIIllIlIIlIIIllIIIIIllIIIIIllllIl.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll var3 = (IllllllIllllIIIIIlIIlIlIIIllIlIllIIlllIIllIlllllllllIIIllIlIIlIIIllIIIIIllIIIIIllllIl.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll)var10000;
         boolean var4 = Intrinsics.areEqual(
            this.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl,
            var3.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl
         );
         if (var2 != null) {
            if (!var4) {
               return false;
            }

            var4 = Intrinsics.areEqual(
               this.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII,
               var3.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII
            );
         }

         if (var2 != null) {
            if (!var4) {
               return false;
            }

            var4 = Intrinsics.areEqual(
               this.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl,
               var3.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl
            );
         }

         if (var2 != null) {
            if (!var4) {
               return false;
            }

            var4 = true;
         }

         return var4;
      }

      // $VF: Irreducible bytecode was duplicated to produce valid code
      static {
   pxClinit: { // PX-FIX
      char[] var20 = null; // PX-FIX
         String[] var5 = new String[9];
         int var3 = 0;
         String var2 = "\u0082²qÅ\u0003\b\nÓ\u0005â\u0097Á\u0012Z\u0004õÈ\u009f\u008a\u0003°åÄ\u0007<\u0000\u0005ÿM\u001d\u0016\ræ\u0015á\u0092AÊ!\u0094µÉF'´";
         int var4 = "\u0082²qÅ\u0003\b\nÓ\u0005â\u0097Á\u0012Z\u0004õÈ\u009f\u008a\u0003°åÄ\u0007<\u0000\u0005ÿM\u001d\u0016\ræ\u0015á\u0092AÊ!\u0094µÉF'´"
            .length();
         char var1 = 4;
         int var8 = -1;

         label52:
         while (true) {
            byte var10000 = 38;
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
                        case 0 -> 69;
                        case 1 -> 83;
                        case 2 -> 18;
                        case 3 -> 58;
                        case 4 -> 52;
                        case 5 -> 102;
                        default -> 14;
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
                        a = var5;
                        b = new String[9];
                        break pxClinit; // PX-FIX
                     }

                     var1 = var2.charAt(var8);
                     break;
                  default:
                     var5[var3++] = var29;
                     if ((var8 += var1) < var4) {
                        var1 = var2.charAt(var8);
                        continue label52;
                     }

                     var2 = "\u0015é×5p\b\u0091\u007fMã\u0010\u0005v½";
                     var4 = "\u0015é×5p\b\u0091\u007fMã\u0010\u0005v½".length();
                     var1 = 5;
                     var8 = -1;
               }

               var10000 = 66;
               var10001 = var2.substring(++var8, var8 + var1);
               var10002 = 0;
            }
         }
   } // PX-FIX end pxClinit
      }

      private static String a(int var0, int var1) {
         int var2 = (var0 ^ -29792) & 65535;
         if (b[var2] == null) {
            char[] var3 = a[var2].toCharArray();

            short var4 = switch (var3[0] & 0xFF) {
               case 0 -> 80;
               case 1 -> 85;
               case 2 -> 147;
               case 3 -> 47;
               case 4 -> 40;
               case 5 -> 228;
               case 6 -> 131;
               case 7 -> 74;
               case 8 -> 10;
               case 9 -> 37;
               case 10 -> 29;
               case 11 -> 185;
               case 12 -> 255;
               case 13 -> 159;
               case 14 -> 84;
               case 15 -> 160;
               case 16 -> 236;
               case 17 -> 177;
               case 18 -> 208;
               case 19 -> 243;
               case 20 -> 92;
               case 21 -> 135;
               case 22 -> 156;
               case 23 -> 179;
               case 24 -> 151;
               case 25 -> 86;
               case 26 -> 251;
               case 27 -> 143;
               case 28 -> 98;
               case 29 -> 189;
               case 30 -> 141;
               case 31 -> 1;
               case 32 -> 28;
               case 33 -> 193;
               case 34 -> 2;
               case 35 -> 192;
               case 36 -> 33;
               case 37 -> 217;
               case 38 -> 138;
               case 39 -> 226;
               case 40 -> 221;
               case 41 -> 27;
               case 42 -> 93;
               case 43 -> 125;
               case 44 -> 104;
               case 45 -> 121;
               case 46 -> 184;
               case 47 -> 67;
               case 48 -> 20;
               case 49 -> 52;
               case 50 -> 178;
               case 51 -> 168;
               case 52 -> 14;
               case 53 -> 111;
               case 54 -> 63;
               case 55 -> 4;
               case 56 -> 22;
               case 57 -> 183;
               case 58 -> 62;
               case 59 -> 70;
               case 60 -> 171;
               case 61 -> 245;
               case 62 -> 206;
               case 63 -> 136;
               case 64 -> 100;
               case 65 -> 73;
               case 66 -> 196;
               case 67 -> 129;
               case 68 -> 205;
               case 69 -> 87;
               case 70 -> 99;
               case 71 -> 77;
               case 72 -> 242;
               case 73 -> 144;
               case 74 -> 146;
               case 75 -> 106;
               case 76 -> 35;
               case 77 -> 122;
               case 78 -> 227;
               case 79 -> 25;
               case 80 -> 130;
               case 81 -> 19;
               case 82 -> 167;
               case 83 -> 134;
               case 84 -> 223;
               case 85 -> 114;
               case 86 -> 6;
               case 87 -> 229;
               case 88 -> 209;
               case 89 -> 190;
               case 90 -> 126;
               case 91 -> 65;
               case 92 -> 72;
               case 93 -> 0;
               case 94 -> 21;
               case 95 -> 241;
               case 96 -> 195;
               case 97 -> 166;
               case 98 -> 102;
               case 99 -> 246;
               case 100 -> 211;
               case 101 -> 51;
               case 102 -> 101;
               case 103 -> 173;
               case 104 -> 247;
               case 105 -> 5;
               case 106 -> 186;
               case 107 -> 58;
               case 108 -> 49;
               case 109 -> 139;
               case 110 -> 162;
               case 111 -> 107;
               case 112 -> 56;
               case 113 -> 66;
               case 114 -> 108;
               case 115 -> 252;
               case 116 -> 254;
               case 117 -> 237;
               case 118 -> 95;
               case 119 -> 140;
               case 120 -> 213;
               case 121 -> 15;
               case 122 -> 18;
               case 123 -> 234;
               case 124 -> 127;
               case 125 -> 79;
               case 126 -> 109;
               case 127 -> 39;
               case 128 -> 161;
               case 129 -> 200;
               case 130 -> 249;
               case 131 -> 112;
               case 132 -> 176;
               case 133 -> 133;
               case 134 -> 116;
               case 135 -> 187;
               case 136 -> 34;
               case 137 -> 123;
               case 138 -> 214;
               case 139 -> 117;
               case 140 -> 199;
               case 141 -> 9;
               case 142 -> 132;
               case 143 -> 152;
               case 144 -> 175;
               case 145 -> 82;
               case 146 -> 81;
               case 147 -> 75;
               case 148 -> 198;
               case 149 -> 155;
               case 150 -> 57;
               case 151 -> 215;
               case 152 -> 120;
               case 153 -> 54;
               case 154 -> 90;
               case 155 -> 31;
               case 156 -> 71;
               case 157 -> 38;
               case 158 -> 53;
               case 159 -> 218;
               case 160 -> 163;
               case 161 -> 137;
               case 162 -> 97;
               case 163 -> 78;
               case 164 -> 150;
               case 165 -> 68;
               case 166 -> 154;
               case 167 -> 169;
               case 168 -> 43;
               case 169 -> 16;
               case 170 -> 3;
               case 171 -> 224;
               case 172 -> 113;
               case 173 -> 91;
               case 174 -> 212;
               case 175 -> 172;
               case 176 -> 220;
               case 177 -> 197;
               case 178 -> 191;
               case 179 -> 240;
               case 180 -> 46;
               case 181 -> 12;
               case 182 -> 45;
               case 183 -> 204;
               case 184 -> 235;
               case 185 -> 148;
               case 186 -> 203;
               case 187 -> 32;
               case 188 -> 88;
               case 189 -> 253;
               case 190 -> 210;
               case 191 -> 174;
               case 192 -> 59;
               case 193 -> 238;
               case 194 -> 207;
               case 195 -> 11;
               case 196 -> 61;
               case 197 -> 170;
               case 198 -> 216;
               case 199 -> 83;
               case 200 -> 231;
               case 201 -> 248;
               case 202 -> 124;
               case 203 -> 118;
               case 204 -> 105;
               case 205 -> 23;
               case 206 -> 230;
               case 207 -> 181;
               case 208 -> 222;
               case 209 -> 142;
               case 210 -> 233;
               case 211 -> 153;
               case 212 -> 182;
               case 213 -> 250;
               case 214 -> 24;
               case 215 -> 64;
               case 216 -> 96;
               case 217 -> 115;
               case 218 -> 30;
               case 219 -> 44;
               case 220 -> 17;
               case 221 -> 188;
               case 222 -> 50;
               case 223 -> 239;
               case 224 -> 225;
               case 225 -> 201;
               case 226 -> 180;
               case 227 -> 202;
               case 228 -> 194;
               case 229 -> 110;
               case 230 -> 103;
               case 231 -> 94;
               case 232 -> 13;
               case 233 -> 7;
               case 234 -> 119;
               case 235 -> 145;
               case 236 -> 128;
               case 237 -> 164;
               case 238 -> 89;
               case 239 -> 36;
               case 240 -> 76;
               case 241 -> 55;
               case 242 -> 41;
               case 243 -> 48;
               case 244 -> 69;
               case 245 -> 60;
               case 246 -> 26;
               case 247 -> 158;
               case 248 -> 165;
               case 249 -> 157;
               case 250 -> 219;
               case 251 -> 8;
               case 252 -> 244;
               case 253 -> 42;
               case 254 -> 149;
               default -> 232;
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

            b[var2] = new String(var3).intern();
         }

         return b[var2];
      }

   public static llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll a(llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll var1, String var2, String var3, String var4, int var5, Object var6) {
      if ((var5 & 1) != 0) {
         var2 = var1.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl;
      }
      if ((var5 & 2) != 0) {
         var3 = var1.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII;
      }
      if ((var5 & 4) != 0) {
         var4 = var1.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl;
      }
      return var1.a(var2, var3, var4);
   }

   }
}
