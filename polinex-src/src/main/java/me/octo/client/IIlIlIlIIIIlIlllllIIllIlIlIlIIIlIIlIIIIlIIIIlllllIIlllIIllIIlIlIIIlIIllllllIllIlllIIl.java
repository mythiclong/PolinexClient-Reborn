package me.octo.client;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.buffers.GpuBufferSlice;
import com.mojang.blaze3d.buffers.Std140Builder;
import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.GpuSampler;
import com.mojang.blaze3d.textures.GpuTexture;
import com.mojang.blaze3d.textures.GpuTextureView;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import me.octo.client.events.impl.IIIIlllIlllIllIlllIIlIlIlIIIlIlIlllIlIlIlIIIlIlIllIlllIlIllllIlIlIIllllIllIllIlIIlIIl;
import me.octo.client.events.impl.base.EventPriority;
import me.octo.client.events.impl.base.annotations.SubscribeEvent;
import me.octo.client.utils.lllIlIIIIllIIIlIllIllIlIIlIllIIlIlllIIlllIlIllIllIllIIIlllIIlIIIlIIIlIllIlllIIllIIIlI;
import me.octo.client.utils.IlllIllllIlIIlIlIllIIllIlllIlIlIIIIIllIlIIlIIIlIIlIllIIIIIlIIlIIIlllIllllIlIIlIIIIllI;
import org.jetbrains.annotations.NotNull;
import org.joml.Matrix4f;
import org.joml.Matrix4fc;

public final class IIlIlIlIIIIlIlllllIIllIlIlIlIIIlIIlIIIIlIIIIlllllIIlllIIllIIlIlIIIlIIllllllIllIlllIIl
   extends llIllIlIlIlIllIlIlIIIllIIlllIlIllIIlIIllllIIIlIlIIlllIIIlIllllIlIIIllIIIIIIIIIIIlIlIl {
   @NotNull
   public static IIlIlIlIIIIlIlllllIIllIlIlIlIIIlIIlIIIIlIIIIlllllIIlllIIllIIlIlIIIlIIllllllIllIlllIIl.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll lllIlIIIIIllIIIIlllIlllIIIlllIllllIIIlIIlIlIIlllIIIIIlIllIlIlIlllIlIIlllIIlIlIIlllIlI;
   @NotNull
   private final lIlIlIllIIlIIlIIIIlIIlIIlIIIllIIIIllIllIIllIlllIIIlllIIIIIllIlllIIIIIIIlIIIIllIlIIlIl lIIlIlIlIllIlIIIlllIllllIllIIlllllIlIlIIlIIlIIlIIlllIlllIIllIIlllIIIIIlIIIIIlIlllllIl;
   @NotNull
   private final Lazy lIlIIIlIlIllllIlIIllIIllIIIIllllIIlIIlllIlIIIlIIlIIIlllIlIllIIlIllllIIIlIlIllIIllIlll;
   @NotNull
   private final Lazy IIllIlIIIIlIllllllllllIlIIllIIIIllIlIllIlllIIlIIlIIIIIlIlIIlIlIIlIllIllIIIIIllllIlIIl;
   @NotNull
   private final Lazy llIIlIIIlIlIlIIIllIlIlllllllllIllIlIlIIIlIlIllIllIIIllIIlllllIIllIlIIlIllllIlIllIlllI;
   @NotNull
   private final Matrix4f IllIlllIlIIlIlIllIlllIlIlIIIIIIIllllllIIIIIllIIIlIlIllllIlllIllIllllIllllIlllllIllIIl;
   @NotNull
   private final Matrix4f IlIlIlIIIIIlIllllllIllIIIIllIlIIlIIIlllllIllIIlIIlIIIllIlIlIIllIlIIllIIllllIlIIllIlIl;
   private double IIllllIllllIIIIllIIlIllIIlIllIlIlllIlIlIlIIIllIllIllIllIlIIIlllIlllIlIllllIlIIlIIllll;
   private double IIllIlIlIlIIlIIIlIIIIlIlIllllIlIlIIIIlIIlIIlIIlllIllllllIlIIIlIllIllIlllIlIllIllIllIl;
   private double llIIllIIllIlIIlIIllllIlIlIIllIlIIIlIIlIIIIlIIIIllIllllIIlIIlllIllIllIlIllIIlllIlIlIlI;
   private boolean IllIIlllIIIlllllIlIIIllllIllIIlIIIIIlIIIIIIlIlllllllIIIlllIIllllIlIlIlIIlIlIIlllIllll;
   @NotNull
   private final Matrix4f lllllIllllIlIIIIIIlllIIllllllIlIlIIlIIllIIlllllIIlIIIIIIlllllIIllllllllIIIlllIlllllll;
   @NotNull
   private final Matrix4f llllllIIIlIlIIIllllIIIIllIIlIlIlIIIlIIlIlIIIlllIlIllIlllIIllIlIIIIIllIlIlIlIlllllllIl;
   @NotNull
   private final Matrix4f lIIIIIllIllIllIllllIIlllIlIlllIIIlIllIlIlIIIIIIIIlIIllllIIIIIIIllIlIlIIIlIlIllIllIlll;
   @NotNull
   private final Matrix4f IIllIllIlllIlllIIllIlIIlllIlIIlIIIIIIIlIllIlIlIlIIIlIIIlllIIIIlIllIlIlIlllIIIllIllIll;
   @NotNull
   private final Matrix4f IIlllllIlIIlIllIllllIlIIlIIIlllllIIllIlIlIlIIIIlllIIlllIllIllIIIIIllllIIIIllllIIlIlII;
   private long IIlllllIlIlIIIIIlIIlllllIIIIllIlIIIIllIIllIIIIllIIIIIIIIlllIllIllIlIllIIlllIlllIlIlll;
   private float llIlIIlIlIIllIlIIIlIIlIlIIIlIlIIIIIIIIIllllIlIllIIlIIlIllIIIIIIlIlIllIIIllIlllllIlllI;
   private int lIllIIllIlllIlIlllIllIlIlIIIllllllllllIlllIllIlIIlIIlllIlIIlllIlIIIlllIIllIIllIllIlII;
   private int IIIlIIIIIlIllIIllIlIIllIIllIlllIllIIIllIlIlIlIIIIIllIIIIlIlllIIIIIllIIlIIlIllIllIIIll;
   @JvmField
   @NotNull
   public static IIlIlIlIIIIlIlllllIIllIlIlIlIIIlIIlIIIIlIIIIlllllIIlllIIllIIlIlIIIlIIllllllIllIlllIIl IIIlllIIIIlIIllIlIIIllIIIllllllIIIIIIlIIIlllllIIIlllllIIIIIlIIlIIlIIIIIIIIlIlllIIlIlI;
   private static String[] f;
   private static String[] g;

   private IIlIlIlIIIIlIlllllIIllIlIlIlIIIlIIlIIIIlIIIIlllllIIlllIIllIIlIlIIIlIIllllllIllIlllIIl() {
      short var10001 = -8911;
      short var10002 = 8630;
      var10002 = -8912;
      short var10003 = -23483;
      IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll var3 = IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll.llIllIllIllllllIllIlIIIlIllIIlIlIllIllIllIIIllIIlIlIIIllllllllIllIlllllIlIIlIlIlllllI;
      short var10004 = -8908;
      short var10005 = 30919;
      IIlIIIIlllIIlIlIIlllllIllllllIIllllIllllIlIlIIllIlIIIIIIIllllIllIIlllIIIIlllIIlllIlll[] var1 = new IIlIIIIlllIIlIlIIlllllIllllllIIllllIllllIlIlIIllIlIIIIIIIllllIllIIlllIIIIlllIIlllIlll[]{
         lIIIIlIlIlIllIllllIllIlIIIIIIlllIIlIIlIlIIlIlllllIIlIIlIllIIlIIIIIlIIIIllIlIlIllIllII.a(),
         lIIIIlIlIlIllIllllIllIlIIIIIIlllIIlIIlIlIIlIlllllIIlIIlIllIIlIIIIIlIIIIllIlIlIllIllII.b(),
         lIIIIlIlIlIllIllllIllIlIIIIIIlllIIlIIlIlIIlIlllllIIlIIlIllIIlIIIIIlIIIIllIlIlIllIllII.c()
      };
      super("Motion Blur", "Reprojection motion blur with jittered samples.", var3, "Post", var1);
      var10003 = -8919;
      var10004 = 26338;
      this.lIIlIlIlIllIlIIIlllIllllIllIIlllllIlIlIIlIIlIIlIIlllIlllIIllIIlllIIIIIlIIIIIlIlllllIl = new lIlIlIllIIlIIlIIIIlIIlIIlIIIllIIIIllIllIIllIlllIIIlllIIIIIllIlllIIIIIIIlIIIIllIlIIlIl(
         "Polinex MotionBlur Temp", false, 0, 4, null
      );
      this.lIlIIIlIlIllllIlIIllIIllIIIIllllIIlIIlllIlIIIlIIlIIIlllIlIllIIlIllllIIIlIlIllIIllIlll = LazyKt.lazy(
         IIlIlIlIIIIlIlllllIIllIlIlIlIIIlIIlIIIIlIIIIlllllIIlllIIllIIlIlIIIlIIllllllIllIlllIIl::aJ
      );
      this.IIllIlIIIIlIllllllllllIlIIllIIIIllIlIllIlllIIlIIlIIIIIlIlIIlIlIIlIllIllIIIIIllllIlIIl = LazyKt.lazy(
         IIlIlIlIIIIlIlllllIIllIlIlIlIIIlIIlIIIIlIIIIlllllIIlllIIllIIlIlIIIlIIllllllIllIlllIIl::aK
      );
      this.llIIlIIIlIlIlIIIllIlIlllllllllIllIlIlIIIlIlIllIllIIIllIIlllllIIllIlIIlIllllIlIllIlllI = LazyKt.lazy(
         IIlIlIlIIIIlIlllllIIllIlIlIlIIIlIIlIIIIlIIIIlllllIIlllIIllIIlIlIIIlIIllllllIllIlllIIl::aL
      );
      this.IllIlllIlIIlIlIllIlllIlIlIIIIIIIllllllIIIIIllIIIlIlIllllIlllIllIllllIllllIlllllIllIIl = new Matrix4f();
      this.IlIlIlIIIIIlIllllllIllIIIIllIlIIlIIIlllllIllIIlIIlIIIllIlIlIIllIlIIllIIllllIlIIllIlIl = new Matrix4f();
      this.lllllIllllIlIIIIIIlllIIllllllIlIlIIlIIllIIlllllIIlIIIIIIlllllIIllllllllIIIlllIlllllll = new Matrix4f();
      this.llllllIIIlIlIIIllllIIIIllIIlIlIlIIIlIIlIlIIIlllIlIllIlllIIllIlIIIIIllIlIlIlIlllllllIl = new Matrix4f();
      this.lIIIIIllIllIllIllllIIlllIlIlllIIIlIllIlIlIIIIIIIIlIIllllIIIIIIIllIlIlIIIlIlIllIllIlll = new Matrix4f();
      this.IIllIllIlllIlllIIllIlIIlllIlIIlIIIIIIIlIllIlIlIlIIIlIIIlllIIIIlIllIlIlIlllIIIllIllIll = new Matrix4f();
      this.IIlllllIlIIlIllIllllIlIIlIIIlllllIIllIlIlIlIIIIlllIIlllIllIllIIIIIllllIIIIllllIIlIlII = new Matrix4f();
      this.llIlIIlIlIIllIlIIIlIIlIlIIIlIlIIIIIIIIIllllIlIllIIlIIlIllIIIIIIlIlIllIIIllIlllllIlllI = 60.0F;
      this.lIllIIllIlllIlIlllIllIlIlIIIllllllllllIlllIllIlIIlIIlllIlIIlllIlIIIlllIIllIIllIllIlII = 12;
      this.IIIlIIIIIlIllIIllIlIIllIIllIlllIllIIIllIlIlIlIIIIIllIIIIlIlllIIIIIllIIlIIlIllIllIIIll = -1;
   }

   private final GpuBufferSlice ag() {
      Lazy var1 = this.lIlIIIlIlIllllIlIIllIIllIIIIllllIIlIIlllIlIIIlIIlIIIlllIlIllIIlIllllIIIlIlIllIIllIlll;
      return (GpuBufferSlice)var1.getValue();
   }

   private final GpuSampler ah() {
      Lazy var1 = this.IIllIlIIIIlIllllllllllIlIIllIIIIllIlIllIlllIIlIIlIIIIIlIlIIlIlIIlIllIllIIIIIllllIlIIl;
      Object var10000 = var1.getValue();
      short var10002 = -8920;
      short var10003 = -7537;
      Intrinsics.checkNotNullExpressionValue(var10000, "getValue(...)");
      return (GpuSampler)var10000;
   }

   private final GpuSampler ai() {
      Lazy var1 = this.llIIlIIIlIlIlIIIllIlIlllllllllIllIlIlIIIlIlIllIllIIIllIIlllllIIllIlIIlIllllIlIllIlllI;
      Object var10000 = var1.getValue();
      short var10002 = -8904;
      short var10003 = 27537;
      Intrinsics.checkNotNullExpressionValue(var10000, "getValue(...)");
      return (GpuSampler)var10000;
   }

   public void aB() {
      super.aB();
      this.IllIIlllIIIlllllIlIIIllllIllIIlIIIIIlIIIIIIlIlllllllIIIlllIIllllIlIlIlIIlIlIIlllIllll = false;
      this.IIlllllIlIlIIIIIlIIlllllIIIIllIlIIIIllIIllIIIIllIIIIIIIIlllIllIllIlIllIIlllIlllIlIlll = System.nanoTime();
      this.IIIlIIIIIlIllIIllIlIIllIIllIlllIllIIIllIlIlIlIIIIIllIIIIlIlllIIIIIllIIlIIlIllIllIIIll = -1;
   }

   public void aC() {
      super.aC();

      try {
         this.lIIlIlIlIllIlIIIlllIllllIllIIlllllIlIlIIlIIlIIlIIlllIlllIIllIIlllIIIIIlIIIIIlIlllllIl.close();
      } catch (Throwable var2) {
      }

      this.IllIIlllIIIlllllIlIIIllllIllIIlIIIIIlIIIIIIlIlllllllIIIlllIIllllIlIlIlIIlIlIIlllIllll = false;
   }

   @SubscribeEvent(
      priority = EventPriority.LOWEST
   )
   public final void a(@NotNull me.octo.client.events.impl.IIlIIIlllIIlIllIIlIIIlIlllIIllIlIIIllIlIllIIIIIllIIlIlIIIlllllllllIlllIlIIIlIIIllIllI var1) {
      String var2 = lIIllIlllllllIIlIllIIIIIIllIlIlllIIIIlIIlIllIlllIllIllIlIlllIlIIlIIIlIIIlllIIllllIIIl.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll.l();
      Intrinsics.checkNotNullParameter(var1, "event");
      if (var2 == null && !this.ae()) {
         return;
      }
      if (this.ap().level == null) {
         return;
      }
      float var3 = lIIIIlIlIlIllIllllIllIlIIIIIIlllIIlIIlIlIIlIlllllIIlIIlIllIIlIIIIIlIIIIllIlIlIllIllII.a().n();
      if (var2 == null ? var3 <= 0.0F || !IlIIIIlIlIllIIlllllIllIIlIlIlllIllIllIlllllIIIIIlIIlIlllIllIIIlIIIlllllIIIlIlIlIlIIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.a() : var3 == 0.0F) {
         return;
      }

      long var4 = System.nanoTime();
      float var6 = (float)(var4 - this.IIlllllIlIlIIIIIlIIlllllIIIIllIlIIIIllIIllIIIIllIIIIIIIIlllIllIllIlIllIIlllIlllIlIlll) / 1.0E9F;
      this.IIlllllIlIlIIIIIlIIlllllIIIIllIlIIIIllIIllIIIIllIIIIIIIIlllIllIllIlIllIIlllIlllIlIlll = var4;
      if (var2 == null ? 1.0E-4F <= var6 && var6 <= 1.0F : 1.0E-4F != var6) {
         this.llIlIIlIlIIllIlIIIlIIlIlIIIlIlIIIIIIIIIllllIlIllIIlIIlIllIIIIIIlIlIllIIIllIlllllIlllI = 1.0F / var6;
      }
      if (var2 == null && !this.IllIIlllIIIlllllIlIIIllllIllIIlIIIIIlIIIIIIlIlllllllIIIlllIIllllIlIlIlIIlIlIIlllIllll) {
         this.aG();
         this.IllIIlllIIIlllllIlIIIllllIllIIlIIIIIlIIIIIIlIlllllllIIIlllIIllllIlIlIlIIlIlIIlllIllll = true;
         return;
      }
      RenderTarget var7 = this.ap().getMainRenderTarget();
      if (var7 == null || var2 != null) {
         return;
      }
      GpuTexture var8 = var7.getColorTexture();
      if (var8 == null) {
         return;
      }
      GpuTextureView var9 = var7.getDepthTextureView();
      if (var9 == null) {
         return;
      }

      try {
         RenderTarget var10 = this.lIIlIlIlIllIlIIIlllIllllIllIIlllllIlIlIIlIIlIIlIIlllIlllIIllIIlllIIIIIlIIIIIlIlllllIl.d();
         GpuTextureView var11 = var10.getColorTextureView();
         if (var11 == null) {
            return;
         }
         float var12 = (float)lIIIIlIlIlIllIllllIllIlIIIIIIlllIIlIIlIlIIlIlllllIIlIIlIllIIlIIIIIlIIIIllIlIlIllIllII.c().M() / 100.0F;
         this.lIIIIIllIllIllIllllIIlllIlIlllIIIlIllIlIlIIIIIIIIlIIllllIIIIIIIllIlIlIIIlIlIllIllIlll.set((Matrix4fc)IlIIIIlIlIllIIlllllIllIIlIlIlllIllIllIlllllIIIIIlIIlIlllIllIIIlIIIlllllIIIlIlIlIlIIIl.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl).lerp((Matrix4fc)this.IllIlllIlIIlIlIllIlllIlIlIIIIIIIllllllIIIIIllIIIlIlIllllIlllIllIllllIllllIlllllIllIIl, var12);
         float var13 = (float)(IlIIIIlIlIllIIlllllIllIIlIlIlllIllIllIlllllIIIIIlIIlIlllIllIIIlIIIlllllIIIlIlIlIlIIIl.lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI - this.IIllllIllllIIIIllIIlIllIIlIllIlIlllIlIlIlIIIllIllIllIllIlIIIlllIlllIlIllllIlIIlIIllll);
         float var14 = (float)(IlIIIIlIlIllIIlllllIllIIlIlIlllIllIllIlllllIIIIIlIIlIlllIllIIIlIIIlllllIIIlIlIlIlIIIl.IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII - this.IIllIlIlIlIIlIIIlIIIIlIlIllllIlIlIIIIlIIlIIlIIlllIllllllIlIIIlIllIllIlllIlIllIllIllIl);
         float var15 = (float)(IlIIIIlIlIllIIlllllIllIIlIlIlllIllIllIlllllIIIIIlIIlIlllIllIIIlIIIlllllIIIlIlIlIlIIIl.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI - this.llIIllIIllIlIIlIIllllIlIlIIllIlIIIlIIlIIIIlIIIIllIllllIIlIIlllIllIllIlIllIIlllIlIlIlI);
         this.IIllIllIlllIlllIIllIlIIlllIlIIlIIIIIIIlIllIlIlIlIIIlIIIlllIIIIlIllIlIlIlllIIIllIllIll.identity().translate(var13, var14, var15);
         this.lllllIllllIlIIIIIIlllIIllllllIlIlIIlIIllIIlllllIIlIIIIIIlllllIIllllllllIIIlllIlllllll.set((Matrix4fc)IlIIIIlIlIllIIlllllIllIIlIlIlllIllIllIlllllIIIIIlIIlIlllIllIIIlIIIlllllIIIlIlIlIlIIIl.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl).invert();
         this.llllllIIIlIlIIIllllIIIIllIIlIlIlIIIlIIlIlIIIlllIlIllIlllIIllIlIIIIIllIlIlIlIlllllllIl.set((Matrix4fc)IlIIIIlIlIllIIlllllIllIIlIlIlllIllIllIlllllIIIIIlIIlIlllIllIIIlIIIlllllIIIlIlIlIlIIIl.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII).invert();
         this.IIlllllIlIIlIllIllllIlIIlIIIlllllIIllIlIlIlIIIIlllIIlllIllIllIIIIIllllIIIIllllIIlIlII.set((Matrix4fc)this.IlIlIlIIIIIlIllllllIllIIIIllIlIIlIIIlllllIllIIlIIlIIIllIlIlIIllIlIIllIIllllIlIIllIlIl)
            .mul((Matrix4fc)this.lIIIIIllIllIllIllllIIlllIlIlllIIIlIllIlIlIIIIIIIIlIIllllIIIIIIIllIlIlIIIlIlIllIllIlll)
            .mul((Matrix4fc)this.IIllIllIlllIlllIIllIlIIlllIlIIlIIIIIIIlIllIlIlIlIIIlIIIlllIIIIlIllIlIlIlllIIIllIllIll)
            .mul((Matrix4fc)this.lllllIllllIlIIIIIIlllIIllllllIlIlIIlIIllIIlllllIIlIIIIIIlllllIIllllllllIIIlllIlllllll)
            .mul((Matrix4fc)this.llllllIIIlIlIIIllllIIIIllIIlIlIlIIIlIIlIlIIIlllIlIllIlllIIllIlIIIIIllIlIlIlIlllllllIl);
         int var16 = this.aH();
         int var17 = var16 / 2;
         IlllIllllIlIIlIlIllIIllIlllIlIlIIIIIllIlIIlIIIlIIlIllIIIIIlIIlIIIlllIllllIlIIlIIIIllI.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.b();
         int var18 = IlllIllllIlIIlIlIllIIllIlllIlIlIIIIIllIlIIlIIIlIIlIllIIIIIlIIlIIIlllIllllIlIIlIIIIllI.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.a();
         float var19 = var18 > 0 ? RangesKt.coerceAtLeast(this.llIlIIlIlIIllIlIIIlIIlIlIIIlIlIIIIIIIIIllllIlIllIIlIIlIllIIIIIIlIlIllIIIllIlllllIlllI / (float)var18, 1.0F) : 1.0F;
         float var20 = var3 * var19;
         {
            GpuBufferSlice var21 = this.ag();
            GpuBuffer.MappedView var23 = lIIIllIlllllIIIllIllIlllIIIlIIIIIIIIlllllIIIlIIlllIlIIlIllIlIlIlIIIIIIIIlIIIlllIlIIlI.a().createCommandEncoder().mapBuffer(var21, false, true);
            Intrinsics.checkNotNullExpressionValue(var23, "mapBuffer(...)");
            Throwable var24 = null;
            try {
               Std140Builder var27 = Std140Builder.intoBuffer(var23.data());
               Intrinsics.checkNotNullExpressionValue(var27, "intoBuffer(...)");
               var27.putMat4f((Matrix4fc)this.IIlllllIlIIlIllIllllIlIIlIIIlllllIIllIlIlIlIIIIlllIIlllIllIllIIIIIllllIIIIllllIIlIlII);
               var27.putVec4((float)var16, (float)var17, var20, 0.56F);
               Unit var25 = Unit.INSTANCE;
            } catch (Throwable var26) {
               var24 = var26;
               throw var26;
            } finally {
               AutoCloseableKt.closeFinally(var23, var24);
            }
         }
         {
            GpuTexture var22 = var10.getColorTexture();
            if (var22 != null) {
               int var29 = var8.getWidth(0);
               int var30 = var8.getHeight(0);
               lIIIllIlllllIIIllIllIlllIIIlIIIIIIIIlllllIIIlIIlllIlIIlIllIlIlIlIIIIIIIIlIIIlllIlIIlI.a().createCommandEncoder().copyTextureToTexture(var8, var22, 0, 0, 0, 0, 0, var29, var30);
            }
         }
         RenderPass var21 = lIIIIIlllIlllllIlIllIlIlIIIlIlIlllIllllllIIlIlIIlIIlllIlIllIllllllIllIIIIIllllIIIlIIl.a(var7, IIlIlIlIIIIlIlllllIIllIlIlIlIIIlIIlIIIIlIIIIlllllIIlllIIllIIlIlIIIlIIllllllIllIlllIIl::aM, null, null, false, false, 22, null);
         Throwable var22 = null;
         try {
            var21.setPipeline(IIIlIIIIlIlllllllllIlIIllIIIIIIIIIIIIlllIIIlIllIIIlIllIllIIIllIIIIlllIlIlIIllIIIIlIIl.lIlllllIIIIlllllIlIIIIIIIllllIlIllIllIIlIIIIIIIIIlIlIIIlIIlIlIIIlIlllIllIIllIllIllllI);
            var21.bindTexture("InSampler", var11, this.ah());
            var21.bindTexture("DepthSampler", var9, this.ai());
            var21.setUniform(llIIlIllIllllIIIIlllIlIllIlIIIlllIllIlllIIlIIllIlIllIlIIllIIlIIIIlIIlIlIllllIIIIIlIll.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.a(), this.ag());
            var21.draw(0, 3);
            Unit var23 = Unit.INSTANCE;
         } catch (Throwable var24) {
            var22 = var24;
            throw var24;
         } finally {
            AutoCloseableKt.closeFinally(var21, var22);
         }
         this.aG();
      } catch (Throwable var10) {
         String var11 = var10.getMessage();
         String var12 = "[MotionBlur] pass failed: ";
         lllIlIIIIllIIIlIllIllIlIIlIllIIlIlllIIlllIlIllIllIllIIIlllIIlIIIlIIIlIllIlllIIllIIIlI.c(var12 + var11);
         this.IllIIlllIIIlllllIlIIIllllIllIIlIIIIIlIIIIIIlIlllllllIIIlllIIllllIlIlIlIIlIlIIlllIllll = false;
      }
   }

   private final void aG() {
      this.IllIlllIlIIlIlIllIlllIlIlIIIIIIIllllllIIIIIllIIIlIlIllllIlllIllIllllIllllIlllllIllIIl
         .set(
            (Matrix4fc)IlIIIIlIlIllIIlllllIllIIlIlIlllIllIllIlllllIIIIIlIIlIlllIllIIIlIIIlllllIIIlIlIlIlIIIl.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl
         );
      this.IlIlIlIIIIIlIllllllIllIIIIllIlIIlIIIlllllIllIIlIIlIIIllIlIlIIllIlIIllIIllllIlIIllIlIl
         .set(
            (Matrix4fc)IlIIIIlIlIllIIlllllIllIIlIlIlllIllIllIlllllIIIIIlIIlIlllIllIIIlIIIlllllIIIlIlIlIlIIIl.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII
         );
      this.IIllllIllllIIIIllIIlIllIIlIllIlIlllIlIlIlIIIllIllIllIllIlIIIlllIlllIlIllllIlIIlIIllll = IlIIIIlIlIllIIlllllIllIIlIlIlllIllIllIlllllIIIIIlIIlIlllIllIIIlIIIlllllIIIlIlIlIlIIIl.lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI;
      this.IIllIlIlIlIIlIIIlIIIIlIlIllllIlIlIIIIlIIlIIlIIlllIllllllIlIIIlIllIllIlllIlIllIllIllIl = IlIIIIlIlIllIIlllllIllIIlIlIlllIllIllIlllllIIIIIlIIlIlllIllIIIlIIIlllllIIIlIlIlIlIIIl.IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII;
      this.llIIllIIllIlIIlIIllllIlIlIIllIlIIIlIIlIIIIlIIIIllIllllIIlIIlllIllIllIlIllIIlllIlIlIlI = IlIIIIlIlIllIIlllllIllIIlIlIlllIllIllIlllllIIIIIlIIlIlllIllIIIlIIIlllllIIIlIlIlIlIIIl.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI;
   }

   private final int aH() {
      String var1 = lIIllIlllllllIIlIllIIIIIIllIlIlllIIIIlIIlIllIlllIllIllIlIlllIlIIlIIIlIIIlllIIllllIIIl.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll.l();
      String var3 = lIIIIlIlIlIllIllllIllIlIIIIIIlllIIlIIlIlIIlIlllllIIlIIlIllIIlIIIIIlIIIIllIlIlIllIllII.b().B();
      int var2 = var3.hashCode();
      if (var1 == null) {
         switch (var2) {
            case 2249154:
               var2 = var3.equals("High") ? 16 : 12;
               break;
            case 76596:
               var2 = var3.equals("Low") ? 8 : 12;
               break;
            case 81831820:
               var2 = var3.equals("Ultra") ? 24 : 12;
               break;
            default:
               var2 = 12;
         }
      }

      float var4 = this.llIlIIlIlIIllIlIIIlIIlIlIIIlIlIIIIIIIIIllllIlIllIIlIIlIllIIIIIIlIlIllIIIllIlllllIlllI;
      int var5 = var4 < 30.0F ? -1 : (var4 == 30.0F ? 0 : 1);
      if (var1 == null) {
         var5 = var5 < 0 ? 0 : (this.llIlIIlIlIIllIlIIIlIIlIlIIIlIlIIIIIIIIIllllIlIllIIlIIlIllIIIIIIlIlIllIIIllIlllllIlllI < 60.0F ? 1 : (this.llIlIIlIlIIllIlIIIlIIlIlIIIlIlIIIIIIIIIllllIlIllIIlIIlIllIIIIIIlIlIllIIIllIlllllIlllI > 144.0F ? 3 : 2));
         if (var5 == this.IIIlIIIIIlIllIIllIlIIllIIllIlllIllIIIllIlIlIlIIIIIllIIIIlIlllIIIIIllIIlIIlIllIllIIIll) {
            return this.lIllIIllIlllIlIlllIllIlIlIIIllllllllllIlllIllIlIIlIIlllIlIIlllIlIIIlllIIllIIllIllIlII;
         }
         this.IIIlIIIIIlIllIIllIlIIllIIllIlllIllIIIllIlIlIlIIIIIllIIIIlIlllIIIIIllIIlIIlIllIllIIIll = var5;
      }

      int var6 = var5;
      if (var1 == null) {
         switch (var5) {
            case 0:
               var6 = RangesKt.coerceAtLeast(var2 / 2, 6);
               break;
            case 1:
               var6 = RangesKt.coerceAtLeast(var2 * 3 / 4, 8);
               break;
            case 3:
               var6 = var2 * 5 / 4;
               break;
            case 2:
            default:
               var6 = var2;
         }
      }
      this.lIllIIllIlllIlIlllIllIlIlIIIllllllllllIlllIllIlIIlIIlllIlIIlllIlIIIlllIIllIIllIllIlII = var6;
      return this.lIllIIllIlllIlIlllIllIlIlIIIllllllllllIlllIllIlIIlIIlllIlIIlllIlIIIlllIIllIIllIllIlII;
   }

   @SubscribeEvent
   public final void a(@NotNull IIIIlllIlllIllIlllIIlIlIlIIIlIlIlllIlIlIlIIIlIlIllIlllIlIllllIlIlIIllllIllIllIlIIlIIl var1) {
      short var10001 = -8903;
      short var10002 = -29844;
      Intrinsics.checkNotNullParameter(var1, "event");

      try {
         this.lIIlIlIlIllIlIIIlllIllllIllIIlllllIlIlIIlIIlIIlIIlllIlllIIllIIlllIIIIIlIIIIIlIlllllIl.close();
      } catch (Throwable var3) {
      }

      this.IllIIlllIIIlllllIlIIIllllIllIIlIIIIIlIIIIIIlIlllllllIIIlllIIllllIlIlIlIIlIlIIlllIllll = false;
      this.IIIlIIIIIlIllIIllIlIIllIIllIlllIllIIIllIlIlIlIIIIIllIIIIlIlllIIIIIllIIlIIlIllIllIIIll = -1;
   }

   private static final String aI() {
      short var10000 = -8897;
      short var10001 = -3796;
      return "Polinex MotionBlur UBO";
   }

   private static final GpuBufferSlice aJ() {
      return llIIlIllIllllIIIIlllIlIllIlIIIlllIllIlllIIlIIllIlIllIlIIllIIlIIIIlIIlIlIllllIIIIIlIll.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI
         .a(IIlIlIlIIIIlIlllllIIllIlIlIlIIIlIIlIIIIlIIIIlllllIIlllIIllIIlIlIIIlIIllllllIllIlllIIl::aI);
   }

   private static final GpuSampler aK() {
      return RenderSystem.getSamplerCache().getClampToEdge(FilterMode.LINEAR);
   }

   private static final GpuSampler aL() {
      return RenderSystem.getSamplerCache().getClampToEdge(FilterMode.NEAREST);
   }

   private static final String aM() {
      short var10000 = -8900;
      short var10001 = 17893;
      return "Polinex MotionBlur pass";
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static {
      char[] var20 = null; // PX-FIX
   pxClinit: {
      String[] var5 = new String[18];
      int var3 = 0;
      String var2 = ",\u001e\u0010b\u009d\rà\bÚéâh\u009dïÁ#L\u0083î\u001a\u00949ôÀW(9£i2Éâ\u0080#3èaWu\n\u0094\u00062|Âe\u000f·\u009eÿhe_90iç»ÌÑ¥\u009e\u000e\u001a^Ê³p¿J^\u0010\u0013gC\u008cS\u0017>¡È¨´\u0091´½-ÅBqxý©ñsÚ·²J=ö\u0016\\®\u0084I=\u00ad\u0085:\u000b5\u0086oà>º\u0089\u0011Õûvà\u0018\u0003÷3u\u000bµ8\u001f\u009bTüÑ\u0018óE\u009a/»-&i÷Þàù `æ\u0004Û·VÃ\u0018\u009a\u000bTY¤ñ>²®¾Á\u009dc\u0085VÁ_^\u0005æÁB\u0081¨¹N\u001aë¦¸\u0005\u0094\u009b \u0097½\fÄB\u001d\u0082\u0097\\\u000f¹]¢Çå\tø`\u0015¹Ô¯Ï\u0088ë\u0004TÚ\u009aÚ\u0005íÝ(\u001a\u009a\u0004.\u0011Úy";
      int var4 = ",\u001e\u0010b\u009d\rà\bÚéâh\u009dïÁ#L\u0083î\u001a\u00949ôÀW(9£i2Éâ\u0080#3èaWu\n\u0094\u00062|Âe\u000f·\u009eÿhe_90iç»ÌÑ¥\u009e\u000e\u001a^Ê³p¿J^\u0010\u0013gC\u008cS\u0017>¡È¨´\u0091´½-ÅBqxý©ñsÚ·²J=ö\u0016\\®\u0084I=\u00ad\u0085:\u000b5\u0086oà>º\u0089\u0011Õûvà\u0018\u0003÷3u\u000bµ8\u001f\u009bTüÑ\u0018óE\u009a/»-&i÷Þàù `æ\u0004Û·VÃ\u0018\u009a\u000bTY¤ñ>²®¾Á\u009dc\u0085VÁ_^\u0005æÁB\u0081¨¹N\u001aë¦¸\u0005\u0094\u009b \u0097½\fÄB\u001d\u0082\u0097\\\u000f¹]¢Çå\tø`\u0015¹Ô¯Ï\u0088ë\u0004TÚ\u009aÚ\u0005íÝ(\u001a\u009a\u0004.\u0011Úy"
         .length();
      char var1 = 5;
      int var8 = -1;

      label52:
      while (true) {
         byte var10000 = 5;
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
                     case 0 -> 15;
                     case 1 -> 15;
                     case 2 -> 125;
                     case 3 -> 51;
                     case 4 -> 40;
                     case 5 -> 102;
                     default -> 89;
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
                     f = var5;
                     g = new String[18];
                     lllIlIIIIIllIIIIlllIlllIIIlllIllllIIIlIIlIlIIlllIIIIIlIllIlIlIlllIlIIlllIIlIlIIlllIlI = new IIlIlIlIIIIlIlllllIIllIlIlIlIIIlIIlIIIIlIIIIlllllIIlllIIllIIlIlIIIlIIllllllIllIlllIIl.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll(
                        (kotlin.jvm.internal.DefaultConstructorMarker) null
                     );
                     IIIlllIIIIlIIllIlIIIllIIIllllllIIIIIIlIIIlllllIIIlllllIIIIIlIIlIIlIIIIIIIIlIlllIIlIlI = new IIlIlIlIIIIlIlllllIIllIlIlIlIIIlIIlIIIIlIIIIlllllIIlllIIllIIlIlIIIlIIllllllIllIlllIIl();
                     break pxClinit;
                  }

                  var1 = var2.charAt(var8);
                  break;
               default:
                  var5[var3++] = var29;
                  if ((var8 += var1) < var4) {
                     var1 = var2.charAt(var8);
                     continue label52;
                  }

                  var2 = "]æ|\u0098úO¥¾×}Å¾PÜt\r\u0010\u009d\u0003¦\u0000Ùà\rÒ\u0083D@é\u0085$\u008a.WiÕ\u0092";
                  var4 = "]æ|\u0098úO¥¾×}Å¾PÜt\r\u0010\u009d\u0003¦\u0000Ùà\rÒ\u0083D@é\u0085$\u008a.WiÕ\u0092".length();
                  var1 = 23;
                  var8 = -1;
            }

            var10000 = 58;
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
      int var2 = (var0 ^ -8903) & 65535;
      if (g[var2] == null) {
         char[] var3 = f[var2].toCharArray();

         short var4 = switch (var3[0] & 0xFF) {
            case 0 -> 46;
            case 1 -> 187;
            case 2 -> 184;
            case 3 -> 210;
            case 4 -> 47;
            case 5 -> 209;
            case 6 -> 220;
            case 7 -> 114;
            case 8 -> 137;
            case 9 -> 100;
            case 10 -> 158;
            case 11 -> 157;
            case 12 -> 194;
            case 13 -> 44;
            case 14 -> 73;
            case 15 -> 148;
            case 16 -> 236;
            case 17 -> 54;
            case 18 -> 11;
            case 19 -> 14;
            case 20 -> 64;
            case 21 -> 172;
            case 22 -> 188;
            case 23 -> 132;
            case 24 -> 32;
            case 25 -> 106;
            case 26 -> 20;
            case 27 -> 221;
            case 28 -> 205;
            case 29 -> 189;
            case 30 -> 179;
            case 31 -> 169;
            case 32 -> 227;
            case 33 -> 235;
            case 34 -> 206;
            case 35 -> 59;
            case 36 -> 92;
            case 37 -> 63;
            case 38 -> 41;
            case 39 -> 88;
            case 40 -> 136;
            case 41 -> 213;
            case 42 -> 36;
            case 43 -> 77;
            case 44 -> 156;
            case 45 -> 102;
            case 46 -> 60;
            case 47 -> 203;
            case 48 -> 207;
            case 49 -> 166;
            case 50 -> 165;
            case 51 -> 43;
            case 52 -> 129;
            case 53 -> 160;
            case 54 -> 237;
            case 55 -> 87;
            case 56 -> 49;
            case 57 -> 13;
            case 58 -> 76;
            case 59 -> 42;
            case 60 -> 91;
            case 61 -> 231;
            case 62 -> 162;
            case 63 -> 147;
            case 64 -> 222;
            case 65 -> 28;
            case 66 -> 218;
            case 67 -> 105;
            case 68 -> 246;
            case 69 -> 232;
            case 70 -> 131;
            case 71 -> 204;
            case 72 -> 78;
            case 73 -> 9;
            case 74 -> 202;
            case 75 -> 109;
            case 76 -> 37;
            case 77 -> 239;
            case 78 -> 182;
            case 79 -> 16;
            case 80 -> 3;
            case 81 -> 228;
            case 82 -> 130;
            case 83 -> 5;
            case 84 -> 164;
            case 85 -> 151;
            case 86 -> 38;
            case 87 -> 192;
            case 88 -> 25;
            case 89 -> 175;
            case 90 -> 119;
            case 91 -> 66;
            case 92 -> 111;
            case 93 -> 82;
            case 94 -> 185;
            case 95 -> 251;
            case 96 -> 174;
            case 97 -> 6;
            case 98 -> 214;
            case 99 -> 125;
            case 100 -> 223;
            case 101 -> 138;
            case 102 -> 58;
            case 103 -> 139;
            case 104 -> 170;
            case 105 -> 39;
            case 106 -> 144;
            case 107 -> 173;
            case 108 -> 24;
            case 109 -> 135;
            case 110 -> 123;
            case 111 -> 159;
            case 112 -> 7;
            case 113 -> 26;
            case 114 -> 103;
            case 115 -> 249;
            case 116 -> 107;
            case 117 -> 201;
            case 118 -> 191;
            case 119 -> 217;
            case 120 -> 186;
            case 121 -> 219;
            case 122 -> 128;
            case 123 -> 12;
            case 124 -> 57;
            case 125 -> 199;
            case 126 -> 254;
            case 127 -> 23;
            case 128 -> 153;
            case 129 -> 224;
            case 130 -> 198;
            case 131 -> 247;
            case 132 -> 33;
            case 133 -> 248;
            case 134 -> 83;
            case 135 -> 30;
            case 136 -> 72;
            case 137 -> 181;
            case 138 -> 68;
            case 139 -> 101;
            case 140 -> 75;
            case 141 -> 168;
            case 142 -> 117;
            case 143 -> 18;
            case 144 -> 1;
            case 145 -> 177;
            case 146 -> 116;
            case 147 -> 99;
            case 148 -> 86;
            case 149 -> 127;
            case 150 -> 230;
            case 151 -> 10;
            case 152 -> 8;
            case 153 -> 48;
            case 154 -> 85;
            case 155 -> 19;
            case 156 -> 121;
            case 157 -> 70;
            case 158 -> 155;
            case 159 -> 104;
            case 160 -> 79;
            case 161 -> 183;
            case 162 -> 118;
            case 163 -> 197;
            case 164 -> 0;
            case 165 -> 40;
            case 166 -> 242;
            case 167 -> 81;
            case 168 -> 108;
            case 169 -> 97;
            case 170 -> 62;
            case 171 -> 126;
            case 172 -> 51;
            case 173 -> 141;
            case 174 -> 61;
            case 175 -> 74;
            case 176 -> 245;
            case 177 -> 98;
            case 178 -> 96;
            case 179 -> 89;
            case 180 -> 252;
            case 181 -> 95;
            case 182 -> 133;
            case 183 -> 240;
            case 184 -> 45;
            case 185 -> 27;
            case 186 -> 212;
            case 187 -> 140;
            case 188 -> 176;
            case 189 -> 120;
            case 190 -> 250;
            case 191 -> 196;
            case 192 -> 93;
            case 193 -> 146;
            case 194 -> 56;
            case 195 -> 234;
            case 196 -> 154;
            case 197 -> 229;
            case 198 -> 2;
            case 199 -> 195;
            case 200 -> 71;
            case 201 -> 208;
            case 202 -> 180;
            case 203 -> 31;
            case 204 -> 50;
            case 205 -> 233;
            case 206 -> 65;
            case 207 -> 115;
            case 208 -> 134;
            case 209 -> 69;
            case 210 -> 152;
            case 211 -> 161;
            case 212 -> 52;
            case 213 -> 163;
            case 214 -> 178;
            case 215 -> 124;
            case 216 -> 171;
            case 217 -> 145;
            case 218 -> 200;
            case 219 -> 226;
            case 220 -> 143;
            case 221 -> 211;
            case 222 -> 215;
            case 223 -> 80;
            case 224 -> 190;
            case 225 -> 225;
            case 226 -> 112;
            case 227 -> 53;
            case 228 -> 67;
            case 229 -> 216;
            case 230 -> 244;
            case 231 -> 15;
            case 232 -> 149;
            case 233 -> 35;
            case 234 -> 4;
            case 235 -> 22;
            case 236 -> 150;
            case 237 -> 122;
            case 238 -> 55;
            case 239 -> 142;
            case 240 -> 94;
            case 241 -> 17;
            case 242 -> 90;
            case 243 -> 253;
            case 244 -> 238;
            case 245 -> 110;
            case 246 -> 113;
            case 247 -> 241;
            case 248 -> 84;
            case 249 -> 21;
            case 250 -> 243;
            case 251 -> 167;
            case 252 -> 34;
            case 253 -> 255;
            case 254 -> 193;
            default -> 29;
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

         g[var2] = new String(var3).intern();
      }

      return g[var2];
   }

   public static final class llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll {
      public llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll(kotlin.jvm.internal.DefaultConstructorMarker px) {
         this();
      }

      private llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll() {
      }
   }
}
