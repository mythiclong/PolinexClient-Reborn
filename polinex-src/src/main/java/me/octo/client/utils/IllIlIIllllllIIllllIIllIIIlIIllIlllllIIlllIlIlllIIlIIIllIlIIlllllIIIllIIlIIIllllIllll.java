package me.octo.client.utils;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.buffers.GpuBufferSlice;
import com.mojang.blaze3d.buffers.Std140Builder;
import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.GpuTextureView;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.GpuSampler;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import me.octo.client.IIIlIIIIlIlllllllllIlIIllIIIIIIIIIIIIlllIIIlIllIIIlIllIllIIIllIIIIlllIlIlIIllIIIIlIIl;
import me.octo.client.lIIIIIlllIlllllIlIllIlIlIIIlIlIlllIllllllIIlIlIIlIIlllIlIllIllllllIllIIIIIllllIIIlIIl;
import me.octo.client.lIIIllIlllllIIIllIllIlllIIIlIIIIIIIIlllllIIIlIIlllIlIIlIllIlIlIlIIIIIIIIlIIIlllIlIIlI;
import me.octo.client.llIIlIllIllllIIIIlllIlIllIlIIIlllIllIlllIIlIIllIlIllIlIIllIIlIIIIlIIlIlIllllIIIIIlIll;
import me.octo.client.lIlIlIllIIlIIlIIIIlIIlIIlIIIllIIIIllIllIIllIlllIIIlllIIIIIllIlllIIIIIIIlIIIIllIlIIlIl;
import net.minecraft.client.renderer.MappableRingBuffer;
import org.jetbrains.annotations.NotNull;

public final class IllIlIIllllllIIllllIIllIIIlIIllIlllllIIlllIlIlllIIlIIIllIlIIlllllIIIllIIlIIIllllIllll {
   @NotNull
   public static IllIlIIllllllIIllllIIllIIIlIIllIlllllIIlllIlIlllIIlIIIllIlIIlllllIIIllIIlIIIllllIllll IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl;
   @NotNull
   private static lIlIlIllIIlIIlIIIIlIIlIIlIIIllIIIIllIllIIllIlllIIIlllIIIIIllIlllIIIIIIIlIIIIllIlIIlIl lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII;
   @NotNull
   private static lIlIlIllIIlIIlIIIIlIIlIIlIIIllIIIIllIllIIllIlllIIIlllIIIIIllIlllIIIIIIIlIIIIllIlIIlIl IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl;
   @NotNull
   private static Lazy lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI;
   @NotNull
   private static Lazy IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII;
   private static String[] a;
   private static String[] b;

   private IllIlIIllllllIIllllIIllIIIlIIllIlllllIIlllIlIlllIIlIIIllIlIIlllllIIIllIIlIIIllllIllll() {
   }

   private final MappableRingBuffer a() {
      Lazy var1 = lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI;
      return (MappableRingBuffer)var1.getValue();
   }

   private final GpuSampler b() {
      Lazy var1 = IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII;
      Object var10000 = var1.getValue();
      short var10002 = 7887;
      short var10003 = 32389;
      Intrinsics.checkNotNullExpressionValue(var10000, "getValue(...)");
      return (GpuSampler)var10000;
   }

   public final void a(float var1, float var2, float var3, int var4, float var5, int var6) {
      if (IllllIIIIIIIIlllIlIllIIlllIlIIIlllIllllIIlIlIIIIllllIllIIllIIIIIIlIIllIllIIlIllIllIll.d() != null) {
         return;
      }
      RenderTarget var8 = lIlIIIlIlIllllllIllllIIIIllIlllIIllIlllIlIIllIlllllllIllIIIIlIIIIIIIIllllIIIlllIlIlII.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII.getMainRenderTarget();
      if (var8 == null) {
         return;
      }
      GpuTextureView var9 = var8.getColorTextureView();
      if (var9 == null) {
         return;
      }
      float var10 = var8.width;
      float var11 = var8.height;
      if (var10 < 1.0F || var11 < 1.0F) {
         return;
      }
      int var12 = RangesKt.coerceAtLeast(var6, 1);
      float var13 = RangesKt.coerceIn(var4, 1, 32);
      float var14 = RangesKt.coerceAtLeast(var3, 0.001F);
      try {
         RenderTarget var15 = lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII.d();
         RenderTarget var16 = IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl.d();
         GpuTextureView var17 = var15.getColorTextureView();
         if (var17 == null) {
            return;
         }
         GpuTextureView var18 = var16.getColorTextureView();
         if (var18 == null) {
            return;
         }

         GpuBufferSlice var19 = this.a().currentBuffer().slice();
         Intrinsics.checkNotNullExpressionValue(var19, "slice(...)");
         {
            GpuBuffer.MappedView var22 = lIIIllIlllllIIIllIllIlllIIIlIIIIIIIIlllllIIIlIIlllIlIIlIllIlIlIlIIIIIIIIlIIIlllIlIIlI.a().createCommandEncoder().mapBuffer(var19, false, true);
            Intrinsics.checkNotNullExpressionValue(var22, "mapBuffer(...)");
            Throwable var23 = null;
            try {
               Std140Builder var26 = Std140Builder.intoBuffer(var22.data());
               Intrinsics.checkNotNullExpressionValue(var26, "intoBuffer(...)");
               var26.putVec4(var1, RangesKt.coerceAtLeast(var2, 0.001F), 0.0F, 0.0F);
               Unit var24 = Unit.INSTANCE;
            } catch (Throwable var25) {
               var23 = var25;
               throw var25;
            } finally {
               AutoCloseableKt.closeFinally(var22, var23);
            }
         }
         {
            RenderPass var20 = lIIIIIlllIlllllIlIllIlIlIIIlIlIlllIllllllIIlIlIIlIIlllIlIllIllllllIllIIIIIllllIIIlIIl.a(var15, IllIlIIllllllIIllllIIllIIIlIIllIlllllIIlllIlIlllIIlIIIllIlIIlllllIIIllIIlIIIllllIllll::g, null, null, false, false, 22, null);
            Throwable var21 = null;
            try {
               var20.setPipeline(IIIlIIIIlIlllllllllIlIIllIIIIIIIIIIIIlllIIIlIllIIIlIllIllIIIllIIIIlllIlIlIIllIIIIlIIl.IIIlIIIIIlIllIIllIlIIllIIllIlllIllIIIllIlIlIlIIIIIllIIIIlIlllIIIIIllIIlIIlIllIllIIIll);
               var20.bindTexture("InSampler", var9, IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.b());
               var20.setUniform(llIIlIllIllllIIIIlllIlIllIlIIIlllIllIlllIIlIIllIlIllIlIIllIIlIIIIlIIlIlIllllIIIIIlIll.IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll.a(), var19);
               var20.draw(0, 3);
               Unit var22 = Unit.INSTANCE;
            } catch (Throwable var23) {
               var21 = var23;
               throw var23;
            } finally {
               AutoCloseableKt.closeFinally(var20, var21);
            }
         }
         this.a().rotate();

         for (int var20 = 0; var20 < var12; var20++) {
            GpuBufferSlice var21 = this.a().currentBuffer().slice();
            Intrinsics.checkNotNullExpressionValue(var21, "slice(...)");
            {
               GpuBuffer.MappedView var24 = lIIIllIlllllIIIllIllIlllIIIlIIIIIIIIlllllIIIlIIlllIlIIlIllIlIlIlIIIIIIIIlIIIlllIlIIlI.a().createCommandEncoder().mapBuffer(var21, false, true);
               Intrinsics.checkNotNullExpressionValue(var24, "mapBuffer(...)");
               Throwable var25 = null;
               try {
                  Std140Builder var28 = Std140Builder.intoBuffer(var24.data());
                  Intrinsics.checkNotNullExpressionValue(var28, "intoBuffer(...)");
                  var28.putVec4(1.0F / var10, 0.0F, var14, var13);
                  Unit var26 = Unit.INSTANCE;
               } catch (Throwable var27) {
                  var25 = var27;
                  throw var27;
               } finally {
                  AutoCloseableKt.closeFinally(var24, var25);
               }
            }
            {
               RenderPass var22 = lIIIIIlllIlllllIlIllIlIlIIIlIlIlllIllllllIIlIlIIlIIlllIlIllIllllllIllIIIIIllllIIIlIIl.a(var16, IllIlIIllllllIIllllIIllIIIlIIllIlllllIIlllIlIlllIIlIIIllIlIIlllllIIIllIIlIIIllllIllll::h, null, null, false, false, 22, null);
               Throwable var23 = null;
               try {
                  var22.setPipeline(IIIlIIIIlIlllllllllIlIIllIIIIIIIIIIIIlllIIIlIllIIIlIllIllIIIllIIIIlllIlIlIIllIIIIlIIl.IIIlllIIIIlIIllIlIIIllIIIllllllIIIIIIlIIIlllllIIIlllllIIIIIlIIlIIlIIIIIIIIlIlllIIlIlI);
                  var22.bindTexture("InSampler", var17, IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.b());
                  var22.setUniform(llIIlIllIllllIIIIlllIlIllIlIIIlllIllIlllIIlIIllIlIllIlIIllIIlIIIIlIIlIlIllllIIIIIlIll.IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll.a(), var21);
                  var22.draw(0, 3);
                  Unit var24 = Unit.INSTANCE;
               } catch (Throwable var25) {
                  var23 = var25;
                  throw var25;
               } finally {
                  AutoCloseableKt.closeFinally(var22, var23);
               }
            }
            this.a().rotate();

            GpuBufferSlice var22 = this.a().currentBuffer().slice();
            Intrinsics.checkNotNullExpressionValue(var22, "slice(...)");
            {
               GpuBuffer.MappedView var25 = lIIIllIlllllIIIllIllIlllIIIlIIIIIIIIlllllIIIlIIlllIlIIlIllIlIlIlIIIIIIIIlIIIlllIlIIlI.a().createCommandEncoder().mapBuffer(var22, false, true);
               Intrinsics.checkNotNullExpressionValue(var25, "mapBuffer(...)");
               Throwable var26 = null;
               try {
                  Std140Builder var29 = Std140Builder.intoBuffer(var25.data());
                  Intrinsics.checkNotNullExpressionValue(var29, "intoBuffer(...)");
                  var29.putVec4(0.0F, 1.0F / var11, var14, var13);
                  Unit var27 = Unit.INSTANCE;
               } catch (Throwable var28) {
                  var26 = var28;
                  throw var28;
               } finally {
                  AutoCloseableKt.closeFinally(var25, var26);
               }
            }
            {
               RenderPass var23 = lIIIIIlllIlllllIlIllIlIlIIIlIlIlllIllllllIIlIlIIlIIlllIlIllIllllllIllIIIIIllllIIIlIIl.a(var15, IllIlIIllllllIIllllIIllIIIlIIllIlllllIIlllIlIlllIIlIIIllIlIIlllllIIIllIIlIIIllllIllll::i, null, null, false, false, 22, null);
               Throwable var24 = null;
               try {
                  var23.setPipeline(IIIlIIIIlIlllllllllIlIIllIIIIIIIIIIIIlllIIIlIllIIIlIllIllIIIllIIIIlllIlIlIIllIIIIlIIl.IIIlllIIIIlIIllIlIIIllIIIllllllIIIIIIlIIIlllllIIIlllllIIIIIlIIlIIlIIIIIIIIlIlllIIlIlI);
                  var23.bindTexture("InSampler", var18, IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.b());
                  var23.setUniform(llIIlIllIllllIIIIlllIlIllIlIIIlllIllIlllIIlIIllIlIllIlIIllIIlIIIIlIIlIlIllllIIIIIlIll.IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll.a(), var22);
                  var23.draw(0, 3);
                  Unit var25 = Unit.INSTANCE;
               } catch (Throwable var26) {
                  var24 = var26;
                  throw var26;
               } finally {
                  AutoCloseableKt.closeFinally(var23, var24);
               }
            }
            this.a().rotate();
         }

         GpuBufferSlice var20 = this.a().currentBuffer().slice();
         Intrinsics.checkNotNullExpressionValue(var20, "slice(...)");
         {
            GpuBuffer.MappedView var23 = lIIIllIlllllIIIllIllIlllIIIlIIIIIIIIlllllIIIlIIlllIlIIlIllIlIlIlIIIIIIIIlIIIlllIlIIlI.a().createCommandEncoder().mapBuffer(var20, false, true);
            Intrinsics.checkNotNullExpressionValue(var23, "mapBuffer(...)");
            Throwable var24 = null;
            try {
               Std140Builder var27 = Std140Builder.intoBuffer(var23.data());
               Intrinsics.checkNotNullExpressionValue(var27, "intoBuffer(...)");
               var27.putVec4(var5, 0.0F, 0.0F, 0.0F);
               Unit var25 = Unit.INSTANCE;
            } catch (Throwable var26) {
               var24 = var26;
               throw var26;
            } finally {
               AutoCloseableKt.closeFinally(var23, var24);
            }
         }
         {
            RenderPass var21 = lIIIIIlllIlllllIlIllIlIlIIIlIlIlllIllllllIIlIlIIlIIlllIlIllIllllllIllIIIIIllllIIIlIIl.a(var8, IllIlIIllllllIIllllIIllIIIlIIllIlllllIIlllIlIlllIIlIIIllIlIIlllllIIIllIIlIIIllllIllll::j, null, null, false, false, 22, null);
            Throwable var22 = null;
            try {
               var21.setPipeline(IIIlIIIIlIlllllllllIlIIllIIIIIIIIIIIIlllIIIlIllIIIlIllIllIIIllIIIIlllIlIlIIllIIIIlIIl.lIIlllIlIIlIIIllIllllllIIIIIIllIIllIIIIIllIllIllllllIIlIIlIIIlllIIIIIlIIllIlIIIIIIIlI);
               var21.bindTexture("InSampler", var17, IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.b());
               var21.setUniform(llIIlIllIllllIIIIlllIlIllIlIIIlllIllIlllIIlIIllIlIllIlIIllIIlIIIIlIIlIlIllllIIIIIlIll.IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll.a(), var20);
               var21.draw(0, 3);
               Unit var23 = Unit.INSTANCE;
            } catch (Throwable var24) {
               var22 = var24;
               throw var24;
            } finally {
               AutoCloseableKt.closeFinally(var21, var22);
            }
         }
         this.a().rotate();
      } catch (Throwable var15) {
         String var16 = var15.getMessage();
         String var17 = "[GuiBloom] pass failed: ";
         lllIlIIIIllIIIlIllIllIlIIlIllIIlIlllIIlllIlIllIllIllIIIlllIIlIIIlIIIlIllIlllIIllIIIlI.c(var17 + var16);
      }
   }

   public final void c() {
      try {
         lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII.close();
      } catch (Throwable var3) {
      }

      try {
         IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl.close();
      } catch (Throwable var2) {
      }
   }

   private static final String d() {
      short var10000 = 7897;
      short var10001 = -4079;
      return "Polinex Bloom UBO Ring";
   }

   private static final MappableRingBuffer e() {
      return me.octo.client.llIIlIllIllllIIIIlllIlIllIlIIIlllIllIlllIIlIIllIlIllIlIIllIIlIIIIlIIlIlIllllIIIIIlIll.IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll
         .b(IllIlIIllllllIIllllIIllIIIlIIllIlllllIIlllIlIlllIIlIIIllIlIIlllllIIIllIIlIIIllllIllll::d);
   }

   private static final GpuSampler f() {
      return RenderSystem.getSamplerCache().getClampToEdge(FilterMode.LINEAR);
   }

   private static final String g() {
      short var10000 = 7903;
      short var10001 = -9590;
      return "Polinex Bloom Bright";
   }

   private static final String h() {
      short var10000 = 7893;
      short var10001 = 28357;
      return "Polinex Bloom Blur H";
   }

   private static final String i() {
      short var10000 = 7902;
      short var10001 = -22335;
      return "Polinex Bloom Blur V";
   }

   private static final String j() {
      short var10000 = 7891;
      short var10001 = -27418;
      return "Polinex Bloom Composite";
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static {
      char[] var20 = null; // PX-FIX
   pxClinit: {
      String[] var5 = new String[17];
      int var3 = 0;
      String var2 = "*6àÙlÛÃ\u008d«jä<²°Ë¦\u0089{âQ\u0014k^ÈÔizc¹¿ìfìâªÁûÔ\u0018\u009e¨\u000e³iUÖ^wã>Bµ®JÑ\u001e\u000f\u0014o'ò\u0094¾Ü!Hÿ\u0098\u008e=æ9\nu9IQ÷Ì\u008c\u0085²á\u000eÆIûÒ\u008b÷Y.\u0015·D\n\u008c\u0016\u0016hG¨÷e\u001eâ5\u008f}`Þ\"ìÎ\u001dú}T#iX\u000f®Övâ\u0089jÈï0¶\u0013; 7É\t~\bo7F\u001añGK\u0018\u0086®\u0006ç¦\u0015$3\u008d*¥<0\u001f'8\f¶½6\u0003\\uÐ\u0014ó\u0014Û\u009d\u000bS/\u009c6HWxÄ8\u0005©LR\u008dÿ\tj\u0095í\u0084\u0016lû\u0089\n\u0017\u0087%U»Ú\u0097\u0015\u0004q[¿\u001aÙt§#!bt\u0080ðfÙ\u000f4I#6\u0014&Ì2J\u009dØÂ5o;\u000f\u0087\u008eSé-\u000b\\Ã¢3A\u008bê!\u0080";
      int var4 = "*6àÙlÛÃ\u008d«jä<²°Ë¦\u0089{âQ\u0014k^ÈÔizc¹¿ìfìâªÁûÔ\u0018\u009e¨\u000e³iUÖ^wã>Bµ®JÑ\u001e\u000f\u0014o'ò\u0094¾Ü!Hÿ\u0098\u008e=æ9\nu9IQ÷Ì\u008c\u0085²á\u000eÆIûÒ\u008b÷Y.\u0015·D\n\u008c\u0016\u0016hG¨÷e\u001eâ5\u008f}`Þ\"ìÎ\u001dú}T#iX\u000f®Övâ\u0089jÈï0¶\u0013; 7É\t~\bo7F\u001añGK\u0018\u0086®\u0006ç¦\u0015$3\u008d*¥<0\u001f'8\f¶½6\u0003\\uÐ\u0014ó\u0014Û\u009d\u000bS/\u009c6HWxÄ8\u0005©LR\u008dÿ\tj\u0095í\u0084\u0016lû\u0089\n\u0017\u0087%U»Ú\u0097\u0015\u0004q[¿\u001aÙt§#!bt\u0080ðfÙ\u000f4I#6\u0014&Ì2J\u009dØÂ5o;\u000f\u0087\u008eSé-\u000b\\Ã¢3A\u008bê!\u0080"
         .length();
      char var1 = 20;
      int var8 = -1;

      label52:
      while (true) {
         byte var10000 = 28;
         String var10001 = var2.substring(++var8, var8 + var1);
         short var10002 = -1;

         while (true) {
            label47: {
               char[] var26 = var10001.toCharArray();
               int var10004 = var26.length;
               int var6 = 0;
               byte var29 = var10000;
               var20 = var26;
               int var14 = var10004;
               byte var36;
               char[] var40;
               int var10006;
               if (var10004 <= 1) {
                  var40 = var26;
                  var36 = var10000;
                  var10006 = var6;
               } else {
                  var29 = var10000;
                  var14 = var10004;
                  if (var10004 <= var6) {
                     break label47;
                  }

                  var40 = var26;
                  var36 = var10000;
                  var10006 = var6;
               }

               while (true) {
                  var40[var10006] = (char)(var40[var10006] ^ var36 ^ switch (var6 % 7) {
                     case 0 -> 106;
                     case 1 -> 25;
                     case 2 -> 65;
                     case 3 -> 72;
                     case 4 -> 72;
                     case 5 -> 87;
                     default -> 3;
                  });
                  var6++;
                  if (var29 == 0) {
                     var10006 = var29;
                     var40 = var20;
                     var36 = var29;
                  } else {
                     if (var14 <= var6) {
                        break;
                     }

                     var40 = var20;
                     var36 = var29;
                     var10006 = var6;
                  }
               }
            }

            String var31 = new String(var20).intern();
            switch (var10002) {
               case 0:
                  var5[var3++] = var31;
                  if ((var8 += var1) >= var4) {
                     a = var5;
                     b = new String[17];
                     IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl = new IllIlIIllllllIIllllIIllIIIlIIllIlllllIIlllIlIlllIIlIIIllIlIIlllllIIIllIIlIIIllllIllll();
                     var10002 = 7900;
                     short var32 = 13409;
                     lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII = new lIlIlIllIIlIIlIIIIlIIlIIlIIIllIIIIllIllIIllIlllIIIlllIIIIIllIlllIIIIIIIlIIIIllIlIIlIl(
                        "Polinex Bloom A", false, 0, 4, null
                     );
                     var10002 = 7890;
                     short var33 = 10263;
                     IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl = new lIlIlIllIIlIIlIIIIlIIlIIlIIIllIIIIllIllIIllIlllIIIlllIIIIIllIlllIIIIIIIlIIIIllIlIIlIl(
                        "Polinex Bloom B", false, 0, 4, null
                     );
                     lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI = LazyKt.lazy(
                        IllIlIIllllllIIllllIIllIIIlIIllIlllllIIlllIlIlllIIlIIIllIlIIlllllIIIllIIlIIIllllIllll::e
                     );
                     IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII = LazyKt.lazy(
                        IllIlIIllllllIIllllIIllIIIlIIllIlllllIIlllIlIlllIIlIIIllIlIIlllllIIIllIIlIIIllllIllll::f
                     );
                     break pxClinit;
                  }

                  var1 = var2.charAt(var8);
                  break;
               default:
                  var5[var3++] = var31;
                  if ((var8 += var1) < var4) {
                     var1 = var2.charAt(var8);
                     continue label52;
                  }

                  var2 = "Æ`\u0093Ö\u0000\u0090Þ¢T©\r/A%ïl`\u008c;(¿^ad";
                  var4 = "Æ`\u0093Ö\u0000\u0090Þ¢T©\r/A%ïl`\u008c;(¿^ad".length();
                  var1 = '\n';
                  var8 = -1;
            }

            var10000 = 17;
            var10001 = var2.substring(++var8, var8 + var1);
            var10002 = 0;
         }
      }
   }
}

   private static Throwable a(Throwable var0) {
      return var0;
   }

   private static String a(int var0, int var1) {
      int var2 = (var0 ^ 7903) & 65535;
      if (b[var2] == null) {
         char[] var3 = a[var2].toCharArray();

         short var4 = switch (var3[0] & 0xFF) {
            case 0 -> 35;
            case 1 -> 49;
            case 2 -> 41;
            case 3 -> 217;
            case 4 -> 202;
            case 5 -> 245;
            case 6 -> 254;
            case 7 -> 146;
            case 8 -> 1;
            case 9 -> 80;
            case 10 -> 124;
            case 11 -> 194;
            case 12 -> 23;
            case 13 -> 39;
            case 14 -> 193;
            case 15 -> 14;
            case 16 -> 125;
            case 17 -> 197;
            case 18 -> 85;
            case 19 -> 184;
            case 20 -> 77;
            case 21 -> 28;
            case 22 -> 149;
            case 23 -> 156;
            case 24 -> 92;
            case 25 -> 244;
            case 26 -> 98;
            case 27 -> 87;
            case 28 -> 84;
            case 29 -> 116;
            case 30 -> 195;
            case 31 -> 30;
            case 32 -> 168;
            case 33 -> 190;
            case 34 -> 63;
            case 35 -> 235;
            case 36 -> 118;
            case 37 -> 241;
            case 38 -> 215;
            case 39 -> 21;
            case 40 -> 7;
            case 41 -> 232;
            case 42 -> 176;
            case 43 -> 62;
            case 44 -> 109;
            case 45 -> 12;
            case 46 -> 228;
            case 47 -> 112;
            case 48 -> 128;
            case 49 -> 170;
            case 50 -> 250;
            case 51 -> 199;
            case 52 -> 172;
            case 53 -> 158;
            case 54 -> 145;
            case 55 -> 135;
            case 56 -> 99;
            case 57 -> 58;
            case 58 -> 25;
            case 59 -> 191;
            case 60 -> 177;
            case 61 -> 207;
            case 62 -> 68;
            case 63 -> 196;
            case 64 -> 161;
            case 65 -> 105;
            case 66 -> 5;
            case 67 -> 22;
            case 68 -> 211;
            case 69 -> 238;
            case 70 -> 74;
            case 71 -> 162;
            case 72 -> 17;
            case 73 -> 192;
            case 74 -> 115;
            case 75 -> 251;
            case 76 -> 65;
            case 77 -> 130;
            case 78 -> 229;
            case 79 -> 71;
            case 80 -> 60;
            case 81 -> 234;
            case 82 -> 107;
            case 83 -> 248;
            case 84 -> 82;
            case 85 -> 76;
            case 86 -> 122;
            case 87 -> 119;
            case 88 -> 27;
            case 89 -> 127;
            case 90 -> 153;
            case 91 -> 24;
            case 92 -> 126;
            case 93 -> 249;
            case 94 -> 174;
            case 95 -> 43;
            case 96 -> 73;
            case 97 -> 133;
            case 98 -> 47;
            case 99 -> 206;
            case 100 -> 29;
            case 101 -> 59;
            case 102 -> 220;
            case 103 -> 18;
            case 104 -> 38;
            case 105 -> 201;
            case 106 -> 181;
            case 107 -> 50;
            case 108 -> 200;
            case 109 -> 88;
            case 110 -> 101;
            case 111 -> 208;
            case 112 -> 111;
            case 113 -> 163;
            case 114 -> 186;
            case 115 -> 227;
            case 116 -> 42;
            case 117 -> 106;
            case 118 -> 94;
            case 119 -> 159;
            case 120 -> 11;
            case 121 -> 204;
            case 122 -> 4;
            case 123 -> 230;
            case 124 -> 205;
            case 125 -> 253;
            case 126 -> 166;
            case 127 -> 221;
            case 128 -> 165;
            case 129 -> 233;
            case 130 -> 169;
            case 131 -> 8;
            case 132 -> 10;
            case 133 -> 240;
            case 134 -> 52;
            case 135 -> 148;
            case 136 -> 243;
            case 137 -> 108;
            case 138 -> 78;
            case 139 -> 137;
            case 140 -> 231;
            case 141 -> 140;
            case 142 -> 171;
            case 143 -> 188;
            case 144 -> 96;
            case 145 -> 154;
            case 146 -> 34;
            case 147 -> 198;
            case 148 -> 185;
            case 149 -> 138;
            case 150 -> 67;
            case 151 -> 164;
            case 152 -> 91;
            case 153 -> 218;
            case 154 -> 223;
            case 155 -> 252;
            case 156 -> 246;
            case 157 -> 16;
            case 158 -> 136;
            case 159 -> 86;
            case 160 -> 9;
            case 161 -> 139;
            case 162 -> 155;
            case 163 -> 6;
            case 164 -> 224;
            case 165 -> 48;
            case 166 -> 167;
            case 167 -> 134;
            case 168 -> 15;
            case 169 -> 90;
            case 170 -> 100;
            case 171 -> 44;
            case 172 -> 157;
            case 173 -> 93;
            case 174 -> 214;
            case 175 -> 83;
            case 176 -> 142;
            case 177 -> 226;
            case 178 -> 0;
            case 179 -> 175;
            case 180 -> 179;
            case 181 -> 216;
            case 182 -> 151;
            case 183 -> 213;
            case 184 -> 114;
            case 185 -> 54;
            case 186 -> 13;
            case 187 -> 19;
            case 188 -> 129;
            case 189 -> 33;
            case 190 -> 209;
            case 191 -> 36;
            case 192 -> 55;
            case 193 -> 144;
            case 194 -> 81;
            case 195 -> 70;
            case 196 -> 180;
            case 197 -> 152;
            case 198 -> 32;
            case 199 -> 203;
            case 200 -> 57;
            case 201 -> 110;
            case 202 -> 61;
            case 203 -> 131;
            case 204 -> 210;
            case 205 -> 236;
            case 206 -> 219;
            case 207 -> 117;
            case 208 -> 173;
            case 209 -> 79;
            case 210 -> 120;
            case 211 -> 150;
            case 212 -> 182;
            case 213 -> 3;
            case 214 -> 75;
            case 215 -> 242;
            case 216 -> 104;
            case 217 -> 147;
            case 218 -> 143;
            case 219 -> 123;
            case 220 -> 113;
            case 221 -> 56;
            case 222 -> 53;
            case 223 -> 225;
            case 224 -> 45;
            case 225 -> 212;
            case 226 -> 255;
            case 227 -> 31;
            case 228 -> 2;
            case 229 -> 141;
            case 230 -> 132;
            case 231 -> 237;
            case 232 -> 121;
            case 233 -> 187;
            case 234 -> 189;
            case 235 -> 72;
            case 236 -> 97;
            case 237 -> 160;
            case 238 -> 89;
            case 239 -> 247;
            case 240 -> 64;
            case 241 -> 69;
            case 242 -> 183;
            case 243 -> 66;
            case 244 -> 26;
            case 245 -> 102;
            case 246 -> 95;
            case 247 -> 40;
            case 248 -> 222;
            case 249 -> 37;
            case 250 -> 178;
            case 251 -> 46;
            case 252 -> 20;
            case 253 -> 51;
            case 254 -> 239;
            default -> 103;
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
}
