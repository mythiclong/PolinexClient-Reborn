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
import com.mojang.blaze3d.vertex.PoseStack;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import me.octo.client.events.impl.IIIIlllIlllIllIlllIIlIlIlIIIlIlIlllIlIlIlIIIlIlIllIlllIlIllllIlIlIIllllIllIllIlIIlIIl;
import me.octo.client.events.impl.IlIIIllIllIIIIIIIIllIIIIIlIlIIIlIllIlllIlIlIlIIIllIlIIIlIIlIlIllIllIIlllIlllIllllIlIl;
import me.octo.client.events.impl.base.EventPriority;
import me.octo.client.events.impl.base.annotations.SubscribeEvent;
import me.octo.client.utils.lIlIIIlIlIllllllIllllIIIIllIlllIIllIlllIlIIllIlllllllIllIIIIlIIIIIIIIllllIIIlllIlIlII;
import me.octo.client.utils.lllIlIIIIllIIIlIllIllIlIIlIllIIlIlllIIlllIlIllIllIllIIIlllIIlIIIlIIIlIllIlllIIllIIIlI;
import net.minecraft.client.Camera;
import net.minecraft.client.Minecraft;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.NotNull;
import org.lwjgl.opengl.GL11C;

public final class lIlIIIllllIllllllllIlIIIllIIIIIIIIlIllllllIIllIlllIIIIIlIllIIIIIIlllIlIllIIIIlIIlllIl {
   @NotNull
   public static lIlIIIllllIllllllllIlIIIllIIIIIIIIlIllllllIIllIlllIIIIIlIllIIIIIIlllIlIllIIIIlIIlllIl IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl;
   @NotNull
   private static lIlIlIllIIlIIlIIIIlIIlIIlIIIllIIIIllIllIIllIlllIIIlllIIIIIllIlllIIIIIIIlIIIIllIlIIlIl lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII;
   @NotNull
   private static lIlIlIllIIlIIlIIIIlIIlIIlIIIllIIIIllIllIIllIlllIIIlllIIIIIllIlllIIIIIIIlIIIIllIlIIlIl IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl;
   @NotNull
   private static lIlIlIllIIlIIlIIIIlIIlIIlIIIllIIIIllIllIIllIlllIIIlllIIIIIllIlllIIIIIIIlIIIIllIlIIlIl lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI;
   @NotNull
   private static lIlIlIllIIlIIlIIIIlIIlIIlIIIllIIIIllIllIIllIlllIIIlllIIIIIllIlllIIIIIIIlIIIIllIlIIlIl IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII;
   private static boolean IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI;
   private static boolean IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll;
   private static boolean lIlIIllIIIIIIIIlIllIllIllIIIlIlllIlIlIllIlIIlllIllIIIllllllIlIlIIlIIIllIIIlIIlIIIIlll;
   private static boolean IlIIlllIllIIlIlllIlIIlIIlIIIlllIIIllIlIllllllIlllIIIIIIlIlIIIIllIIlllIIlIlIIIIlllllII;
   private static float llIllIllIllllllIllIlIIIlIllIIlIlIllIllIllIIIllIIlIlIIIllllllllIllIlllllIlIIlIlIlllllI;
   private static float lIIIIIIlllIlllllIlllIllIIIlIlllIllIlIllIIIlllIlIllIlIllllllIIlIIlIlllIIIlIIIlIIlIlIIl;
   private static float lllIlIIIIIllIIIIlllIlllIIIlllIllllIIIlIIlIlIIlllIIIIIlIllIlIlIlllIlIIlllIIlIlIIlllIlI;
   private static boolean lIIlIlIlIllIlIIIlllIllllIllIIlllllIlIlIIlIIlIIlIIlllIlllIIllIIlllIIIIIlIIIIIlIlllllIl;
   private static float lIlIIIlIlIllllIlIIllIIllIIIIllllIIlIIlllIlIIIlIIlIIIlllIlIllIIlIllllIIIlIlIllIIllIlll;
   private static boolean IIllIlIIIIlIllllllllllIlIIllIIIIllIlIllIlllIIlIIlIIIIIlIlIIlIlIIlIllIllIIIIIllllIlIIl;
   private static volatile boolean llIIlIIIlIlIlIIIllIlIlllllllllIllIlIlIIIlIlIllIllIIIllIIlllllIIllIlIIlIllllIlIllIlllI;
   private static volatile float IllIlllIlIIlIlIllIlllIlIlIIIIIIIllllllIIIIIllIIIlIlIllllIlllIllIllllIllllIlllllIllIIl;
   private static volatile float IlIlIlIIIIIlIllllllIllIIIIllIlIIlIIIlllllIllIIlIIlIIIllIlIlIIllIlIIllIIllllIlIIllIlIl;
   private static volatile boolean IIllllIllllIIIIllIIlIllIIlIllIlIlllIlIlIlIIIllIllIllIllIlIIIlllIlllIlIllllIlIIlIIllll;
   @NotNull
   private static Lazy IIllIlIlIlIIlIIIlIIIIlIlIllllIlIlIIIIlIIlIIlIIlllIllllllIlIIIlIllIllIlllIlIllIllIllIl;
   @NotNull
   private static Lazy llIIllIIllIlIIlIIllllIlIlIIllIlIIIlIIlIIIIlIIIIllIllllIIlIIlllIllIllIlIllIIlllIlIlIlI;
   @NotNull
   private static Lazy IllIIlllIIIlllllIlIIIllllIllIIlIIIIIlIIIIIIlIlllllllIIIlllIIllllIlIlIlIIlIlIIlllIllll;
   @NotNull
   private static Lazy lllllIllllIlIIIIIIlllIIllllllIlIlIIlIIllIIlllllIIlIIIIIIlllllIIllllllllIIIlllIlllllll;
   @NotNull
   private static Lazy llllllIIIlIlIIIllllIIIIllIIlIlIlIIIlIIlIlIIIlllIlIllIlllIIllIlIIIIIllIlIlIlIlllllllIl;
   private static String[] a;
   private static String[] b;

   private lIlIIIllllIllllllllIlIIIllIIIIIIIIlIllllllIIllIlllIIIIIlIllIIIIIIlllIlIllIIIIlIIlllIl() {
   }

   private final GpuBufferSlice a() {
      Lazy var1 = IIllIlIlIlIIlIIIlIIIIlIlIllllIlIlIIIIlIIlIIlIIlllIllllllIlIIIlIllIllIlllIlIllIllIllIl;
      return (GpuBufferSlice)var1.getValue();
   }

   private final GpuBufferSlice b() {
      Lazy var1 = llIIllIIllIlIIlIIllllIlIlIIllIlIIIlIIlIIIIlIIIIllIllllIIlIIlllIllIllIlIllIIlllIlIlIlI;
      return (GpuBufferSlice)var1.getValue();
   }

   private final GpuBufferSlice c() {
      Lazy var1 = IllIIlllIIIlllllIlIIIllllIllIIlIIIIIlIIIIIIlIlllllllIIIlllIIllllIlIlIlIIlIlIIlllIllll;
      return (GpuBufferSlice)var1.getValue();
   }

   private final GpuBufferSlice d() {
      Lazy var1 = lllllIllllIlIIIIIIlllIIllllllIlIlIIlIIllIIlllllIIlIIIIIIlllllIIllllllllIIIlllIlllllll;
      return (GpuBufferSlice)var1.getValue();
   }

   private final GpuSampler e() {
      Lazy var1 = llllllIIIlIlIIIllllIIIIllIIlIlIlIIIlIIlIlIIIlllIlIllIlllIIllIlIIIIIllIlIlIlIlllllllIl;
      Object var10000 = var1.getValue();
      short var10002 = -12386;
      short var10003 = -4448;
      Intrinsics.checkNotNullExpressionValue(var10000, "getValue(...)");
      return (GpuSampler)var10000;
   }

   @JvmStatic
   public static final void a(float var0) {
      llIllIllIllllllIllIlIIIlIllIIlIlIllIllIllIIIllIIlIlIIIllllllllIllIlllllIlIIlIlIlllllI = Math.max(
         llIllIllIllllllIllIlIIIlIllIIlIlIllIllIllIIIllIIlIlIIIllllllllIllIlllllIlIIlIlIlllllI, Math.max(0.0F, var0)
      );
   }

   @JvmStatic
   public static final void b(float var0) {
      lIIIIIIlllIlllllIlllIllIIIlIlllIllIlIllIIIlllIlIllIlIllllllIIlIIlIlllIIIlIIIlIIlIlIIl = Math.max(
         lIIIIIIlllIlllllIlllIllIIIlIlllIllIlIllIIIlllIlIllIlIllllllIIlIIlIlllIIIlIIIlIIlIlIIl, Math.max(0.0F, var0)
      );
   }

   @JvmStatic
   public static final void c(float var0) {
      lllIlIIIIIllIIIIlllIlllIIIlllIllllIIIlIIlIlIIlllIIIIIlIllIlIlIlllIlIIlllIIlIlIIlllIlI = Math.max(0.1F, var0);
   }

   @JvmStatic
   public static final void a(boolean var0) {
      lIIlIlIlIllIlIIIlllIllllIllIIlllllIlIlIIlIIlIIlIIlllIlllIIllIIlllIIIIIlIIIIIlIlllllIl = var0;
      IIllIlIIIIlIllllllllllIlIIllIIIIllIlIllIlllIIlIIlIIIIIlIlIIlIlIIlIllIllIIIIIllllIlIIl = var0;
   }

   @JvmStatic
   public static final void d(float var0) {
      llIIlIIIlIlIlIIIllIlIlllllllllIllIlIlIIIlIlIllIllIIIllIIlllllIIllIlIIlIllllIlIllIlllI = true;
      IllIlllIlIIlIlIllIlllIlIlIIIIIIIllllllIIIIIllIIIlIlIllllIlllIllIllllIllllIlllllIllIIl = Math.max(
         IllIlllIlIIlIlIllIlllIlIlIIIIIIIllllllIIIIIllIIIlIlIllllIlllIllIllllIllllIlllllIllIIl, Math.max(0.0F, var0)
      );
   }

   @JvmStatic
   public static final void e(float var0) {
      llIIlIIIlIlIlIIIllIlIlllllllllIllIlIlIIIlIlIllIllIIIllIIlllllIIllIlIIlIllllIlIllIlllI = true;
      IlIlIlIIIIIlIllllllIllIIIIllIlIIlIIIlllllIllIIlIIlIIIllIlIlIIllIlIIllIIllllIlIIllIlIl = Math.max(
         IlIlIlIIIIIlIllllllIllIIIIllIlIIlIIIlllllIllIIlIIlIIIllIlIlIIllIlIIllIIllllIlIIllIlIl, Math.max(0.0F, var0)
      );
      lIlIIIlIlIllllIlIIllIIllIIIIllllIIlIIlllIlIIIlIIlIIIlllIlIllIIlIllllIIIlIlIllIIllIlll = lllIlIIIIIllIIIIlllIlllIIIlllIllllIIIlIIlIlIIlllIIIIIlIllIlIlIlllIlIIlllIIlIlIIlllIlI;
   }

   @JvmStatic
   public static final boolean f() {
      return llIIlIIIlIlIlIIIllIlIlllllllllIllIlIlIIIlIlIllIllIIIllIIlllllIIllIlIIlIllllIlIllIlllI;
   }

   @JvmStatic
   public static final boolean g() {
      boolean var0 = IIllllIllllIIIIllIIlIllIIlIllIlIlllIlIlIlIIIllIllIllIllIlIIIlllIlllIlIllllIlIIlIIllll;
      IIllllIllllIIIIllIIlIllIIlIllIlIlllIlIlIlIIIllIllIllIllIlIIIlllIlllIlIllllIlIIlIIllll = false;
      return var0;
   }

   @JvmStatic
   public static final void a(
      @NotNull IIllIlllIlIIllIlIIIlllIIIIIIllllllIIlIIIIlllIIIllllIIIIIIIlIllIllIIIIllIIIlIllIlIIIlI var0,
      @NotNull AABB var1,
      @NotNull llllllIllIlllIllIllllIIllIlllIIIlIIIlllIIllIIIIllIIlllIIlIlIllIllIIIlIllIIIIllIIlIIll var2
   ) {
      short var10001 = -12380;
      short var10002 = -31037;
      Intrinsics.checkNotNullParameter(var0, "env");
      var10001 = -12369;
      var10002 = -29333;
      Intrinsics.checkNotNullParameter(var1, "box");
      var10001 = -12363;
      var10002 = -3735;
      Intrinsics.checkNotNullParameter(var2, "color");
      a(var0.b(), var3 -> a(var1, var2, var3));
   }

   @JvmStatic
   public static final void b(
      @NotNull IIllIlllIlIIllIlIIIlllIIIIIIllllllIIlIIIIlllIIIllllIIIIIIIlIllIllIIIIllIIIlIllIlIIIlI var0,
      @NotNull AABB var1,
      @NotNull llllllIllIlllIllIllllIIllIlllIIIlIIIlllIIllIIIIllIIlllIIlIlIllIllIIIlIllIIIIllIIlIIll var2
   ) {
      short var10001 = -12375;
      short var10002 = 4324;
      Intrinsics.checkNotNullParameter(var0, "env");
      var10001 = -12383;
      var10002 = -13318;
      Intrinsics.checkNotNullParameter(var1, "box");
      var10001 = -12371;
      var10002 = 9028;
      Intrinsics.checkNotNullParameter(var2, "color");
      b(var0.b(), var3 -> b(var1, var2, var3));
   }

   @JvmStatic
   public static final void a(
      @NotNull PoseStack var0, @NotNull Function1<? super IIllIlllIlIIllIlIIIlllIIIIIIllllllIIlIIIIlllIIIllllIIIIIIIlIllIllIIIIllIIIlIllIlIIIlI, Unit> var1
   ) {
      boolean var2 = IIllIlllIlIIllIlIIIlllIIIIIIllllllIIlIIIIlllIIIllllIIIIIIIlIllIllIIIIllIIIlIllIlIIIlI.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll.b();
      Intrinsics.checkNotNullParameter(var0, "matrices");
      Intrinsics.checkNotNullParameter(var1, "action");
      if (lIlIIIlIlIllllllIllllIIIIllIlllIIllIlllIlIIllIlllllllIllIIIIlIIIIIIIIllllIIIlllIlIlII.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII.level == null) {
         return;
      }
      RenderTarget var3 = IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.h();
      if (var3 == null) {
         return;
      }
      IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI = true;
      try {
         IIllIlIllIllllIIllllllIIlIlIIIlllIlIIllIllIllIIlIIIlIlIIIllIIIllllIlIIIIllllIIlIlIlIl var6 = IIllIlIllIllllIIllllllIIlIlIIIlllIlIIllIllIllIIlIIIlIlIIIllIIIllllIlIIIIllllIIlIlIlIl.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII;
         Camera var7 = lIlIIIlIlIllllllIllllIIIIllIlllIIllIlllIlIIllIlllllllIllIIIIlIIIIIIIIllllIIIlllIlIlII.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII.gameRenderer.getMainCamera();
         Intrinsics.checkNotNullExpressionValue(var7, "getMainCamera(...)");
         GL11C.glEnable(2848);
         IIllIlllIlIIllIlIIIlllIIIIIIllllllIIlIIIIlllIIIllllIIIIIIIlIllIllIIIIllIIIlIllIlIIIlI var9 = IIllIlllIlIIllIlIIIlllIIIIIIllllllIIlIIIIlllIIIllllIIIIIIIlIllIllIIIIllIIIlIllIlIIIlI.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.b(var3, var0, var7);
         try {
            switch (lllIIIlIIIlllllIllIIIllllIlIlIIIIllIIlIIIlIlIIlIllIlllIIllIlIlIIlllIIIlIlIIIIIlllllll$llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl[var6.ordinal()]) {
               case 1: {
                  IIllIlIllIllllIIllllllIIlIlIIIlllIlIIllIllIllIIlIIIlIlIIIllIIIllllIlIIIIllllIIlIlIlIl var13 = IIllIlIllIllllIIllllllIIlIlIIIlllIlIIllIllIllIIlIIIlIlIIIllIIIllllIlIIIIllllIIlIlIlIl.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII;
                  IIllIlIllIllllIIllllllIIlIlIIIlllIlIIllIllIllIIlIIIlIlIIIllIIIllllIlIIIIllllIIlIlIlIl var15 = var9.d();
                  var9.a(var13);
                  try {
                     PoseStack var20 = var9.b();
                     var20.pushPose();
                     try {
                        Vec3 var24 = var9.c().position();
                        Intrinsics.checkNotNullExpressionValue(var24, "position(...)");
                        var20.translate(-var24.x, -var24.y, -var24.z);
                        var1.invoke(var9);
                     } finally {
                        var20.popPose();
                     }
                  } finally {
                     var9.a(var15);
                  }
                  if (var2) {
                     break;
                  }
               }
               case 2: {
                  IIllIlIllIllllIIllllllIIlIlIIIlllIlIIllIllIllIIlIIIlIlIIIllIIIllllIlIIIIllllIIlIlIlIl var13 = IIllIlIllIllllIIllllllIIlIlIIIlllIlIIllIllIllIIlIIIlIlIIIllIIIllllIlIIIIllllIIlIlIlIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl;
                  IIllIlIllIllllIIllllllIIlIlIIIlllIlIIllIllIllIIlIIIlIlIIIllIIIllllIlIIIIllllIIlIlIlIl var15 = var9.d();
                  var9.a(var13);
                  try {
                     PoseStack var20 = var9.b();
                     var20.pushPose();
                     try {
                        Vec3 var24 = var9.c().position();
                        Intrinsics.checkNotNullExpressionValue(var24, "position(...)");
                        var20.translate(-var24.x, -var24.y, -var24.z);
                        var1.invoke(var9);
                     } finally {
                        var20.popPose();
                     }
                  } finally {
                     var9.a(var15);
                  }
                  if (var2) {
                     break;
                  }
               }
               default:
                  throw new NoWhenBranchMatchedException();
            }
         } finally {
            var9.f();
            GL11C.glDisable(2848);
         }
      } catch (Throwable var4) {
         String var5 = var4.getMessage();
         String var6 = "[Outline] paintOutlineMask draw failed: ";
         lllIlIIIIllIIIlIllIllIlIIlIllIIlIlllIIlllIlIllIllIllIIIlllIIlIIIlIIIlIllIlllIIllIIIlI.c(var6 + var5);
      }
   }

   @JvmStatic
   public static final void b(
      @NotNull PoseStack var0, @NotNull Function1<? super IIllIlllIlIIllIlIIIlllIIIIIIllllllIIlIIIIlllIIIllllIIIIIIIlIllIllIIIIllIIIlIllIlIIIlI, Unit> var1
   ) {
      boolean var2 = IIllIlllIlIIllIlIIIlllIIIIIIllllllIIlIIIIlllIIIllllIIIIIIIlIllIllIIIIllIIIlIllIlIIIlI.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll.c();
      Intrinsics.checkNotNullParameter(var0, "matrices");
      Intrinsics.checkNotNullParameter(var1, "action");
      if (lIlIIIlIlIllllllIllllIIIIllIlllIIllIlllIlIIllIlllllllIllIIIIlIIIIIIIIllllIIIlllIlIlII.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII.level == null) {
         return;
      }
      RenderTarget var3 = IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.i();
      if (var3 == null) {
         return;
      }
      IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll = true;
      try {
         IIllIlIllIllllIIllllllIIlIlIIIlllIlIIllIllIllIIlIIIlIlIIIllIIIllllIlIIIIllllIIlIlIlIl var6 = IIllIlIllIllllIIllllllIIlIlIIIlllIlIIllIllIllIIlIIIlIlIIIllIIIllllIlIIIIllllIIlIlIlIl.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII;
         Camera var7 = lIlIIIlIlIllllllIllllIIIIllIlllIIllIlllIlIIllIlllllllIllIIIIlIIIIIIIIllllIIIlllIlIlII.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII.gameRenderer.getMainCamera();
         Intrinsics.checkNotNullExpressionValue(var7, "getMainCamera(...)");
         GL11C.glEnable(2848);
         IIllIlllIlIIllIlIIIlllIIIIIIllllllIIlIIIIlllIIIllllIIIIIIIlIllIllIIIIllIIIlIllIlIIIlI var9 = IIllIlllIlIIllIlIIIlllIIIIIIllllllIIlIIIIlllIIIllllIIIIIIIlIllIllIIIIllIIIlIllIlIIIlI.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.b(var3, var0, var7);
         try {
            switch (lllIIIlIIIlllllIllIIIllllIlIlIIIIllIIlIIIlIlIIlIllIlllIIllIlIlIIlllIIIlIlIIIIIlllllll$llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl[var6.ordinal()]) {
               case 1: {
                  IIllIlIllIllllIIllllllIIlIlIIIlllIlIIllIllIllIIlIIIlIlIIIllIIIllllIlIIIIllllIIlIlIlIl var13 = IIllIlIllIllllIIllllllIIlIlIIIlllIlIIllIllIllIIlIIIlIlIIIllIIIllllIlIIIIllllIIlIlIlIl.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII;
                  IIllIlIllIllllIIllllllIIlIlIIIlllIlIIllIllIllIIlIIIlIlIIIllIIIllllIlIIIIllllIIlIlIlIl var15 = var9.d();
                  var9.a(var13);
                  try {
                     PoseStack var20 = var9.b();
                     var20.pushPose();
                     try {
                        Vec3 var24 = var9.c().position();
                        Intrinsics.checkNotNullExpressionValue(var24, "position(...)");
                        var20.translate(-var24.x, -var24.y, -var24.z);
                        var1.invoke(var9);
                     } finally {
                        var20.popPose();
                     }
                  } finally {
                     var9.a(var15);
                  }
                  if (!var2) {
                     break;
                  }
               }
               case 2: {
                  IIllIlIllIllllIIllllllIIlIlIIIlllIlIIllIllIllIIlIIIlIlIIIllIIIllllIlIIIIllllIIlIlIlIl var13 = IIllIlIllIllllIIllllllIIlIlIIIlllIlIIllIllIllIIlIIIlIlIIIllIIIllllIlIIIIllllIIlIlIlIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl;
                  IIllIlIllIllllIIllllllIIlIlIIIlllIlIIllIllIllIIlIIIlIlIIIllIIIllllIlIIIIllllIIlIlIlIl var15 = var9.d();
                  var9.a(var13);
                  try {
                     PoseStack var20 = var9.b();
                     var20.pushPose();
                     try {
                        Vec3 var24 = var9.c().position();
                        Intrinsics.checkNotNullExpressionValue(var24, "position(...)");
                        var20.translate(-var24.x, -var24.y, -var24.z);
                        var1.invoke(var9);
                     } finally {
                        var20.popPose();
                     }
                  } finally {
                     var9.a(var15);
                  }
                  if (!var2) {
                     break;
                  }
               }
               default:
                  throw new NoWhenBranchMatchedException();
            }
         } finally {
            var9.f();
            GL11C.glDisable(2848);
         }
      } catch (Throwable var4) {
         String var5 = var4.getMessage();
         String var6 = "[Outline] paintGlowMask draw failed: ";
         lllIlIIIIllIIIlIllIllIlIIlIllIIlIlllIIlllIlIllIllIllIIIlllIIlIIIlIIIlIllIlllIIllIIIlI.c(var6 + var5);
      }
   }

   private final RenderTarget h() {
      boolean var1 = IIllIlllIlIIllIlIIIlllIIIIIIllllllIIlIIIIlllIIIllllIIIIIIIlIllIllIIIIllIIIlIllIlIIIlI.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll.c();
      try {
         boolean var2 = lIlIIllIIIIIIIIlIllIllIllIIIlIlllIlIlIllIlIIlllIllIIIllllllIlIlIIlIIIllIIIlIIlIIIIlll;
         if (var1 || var2) {
            lIlIIllIIIIIIIIlIllIllIllIIIlIlllIlIlIllIlIIlllIllIIIllllllIlIlIIlIIIllIIIlIIlIIIIlll = var1 && var2;
            return lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII.d();
         }
         return lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII.c();
      } catch (Throwable var3) {
         String var4 = var3.getMessage();
         String var5 = "[Outline] outline mask init failed: ";
         lllIlIIIIllIIIlIllIllIlIIlIllIIlIlllIIlllIlIllIllIllIIIlllIIlIIIlIIIlIllIlllIIllIIIlI.c(var5 + var4);
         return null;
      }
   }

   private final RenderTarget i() {
      boolean var1 = IIllIlllIlIIllIlIIIlllIIIIIIllllllIIlIIIIlllIIIllllIIIIIIIlIllIllIIIIllIIIlIllIlIIIlI.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll.c();
      try {
         boolean var2 = IlIIlllIllIIlIlllIlIIlIIlIIIlllIIIllIlIllllllIlllIIIIIIlIlIIIIllIIlllIIlIlIIIIlllllII;
         if (var1 || var2) {
            IlIIlllIllIIlIlllIlIIlIIlIIIlllIIIllIlIllllllIlllIIIIIIlIlIIIIllIIlllIIlIlIIIIlllllII = var1 && var2;
            return IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl.d();
         }
         return IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl.c();
      } catch (Throwable var3) {
         String var4 = var3.getMessage();
         String var5 = "[Outline] glow mask init failed: ";
         lllIlIIIIllIIIlIllIllIlIIlIllIIlIlllIIlllIlIllIllIllIIIlllIIlIIIlIIIlIllIlllIIllIIIlI.c(var5 + var4);
         return null;
      }
   }

   @SubscribeEvent(
      priority = EventPriority.LOWEST
   )
   public final void a(@NotNull IlIIIllIllIIIIIIIIllIIIIIlIlIIIlIllIlllIlIlIlIIIllIlIIIlIIlIlIllIllIIlllIlllIllllIlIl var1) {
      Intrinsics.checkNotNullParameter(var1, "event");
      boolean var3 = IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI;
      boolean var4 = IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll;
      lIlIIllIIIIIIIIlIllIllIllIIIlIlllIlIlIllIlIIlllIllIIIllllllIlIlIIlIIIllIIIlIIlIIIIlll = true;
      IlIIlllIllIIlIlllIlIIlIIlIIIlllIIIllIlIllllllIlllIIIIIIlIlIIIIllIIlllIIlIlIIIIlllllII = true;
      boolean var2 = IIllIlllIlIIllIlIIIlllIIIIIIllllllIIlIIIIlllIIIllllIIIIIIIlIllIllIIIIllIIIlIllIlIIIlI.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll.c();
      IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI = false;
      IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll = false;
      float var5 = llIllIllIllllllIllIlIIIlIllIIlIlIllIllIllIIIllIIlIlIIIllllllllIllIlllllIlIIlIlIlllllI;
      float var6 = lIIIIIIlllIlllllIlllIllIIIlIlllIllIlIllIIIlllIlIllIlIllllllIIlIIlIlllIIIlIIIlIIlIlIIl;
      float var7 = lllIlIIIIIllIIIIlllIlllIIIlllIllllIIIlIIlIlIIlllIIIIIlIllIlIlIlllIlIIlllIIlIlIIlllIlI;
      boolean var8 = lIIlIlIlIllIlIIIlllIllllIllIIlllllIlIlIIlIIlIIlIIlllIlllIIllIIlllIIIIIlIIIIIlIlllllIl;
      llIllIllIllllllIllIlIIIlIllIIlIlIllIllIllIIIllIIlIlIIIllllllllIllIlllllIlIIlIlIlllllI = 0.0F;
      lIIIIIIlllIlllllIlllIllIIIlIlllIllIlIllIIIlllIlIllIlIllllllIIlIIlIlllIIIlIIIlIIlIlIIl = 0.0F;

      Minecraft var12 = lIlIIIlIlIllllllIllllIIIIllIlllIIllIlllIlIIllIlllllllIllIIIIlIIIIIIIIllllIIIlllIlIlII.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII;
      if (!var2) {
         if (var12.level == null || lIlIIIlIlIllllllIllllIIIIllIlllIIllIlllIlIIllIlllllllIllIIIIlIIIIIIIIllllIIIlllIlIlII.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII.player == null) {
            return;
         }
         var12 = lIlIIIlIlIllllllIllllIIIIllIlllIIllIlllIlIIllIlllllllIllIIIIlIIIIIIIIllllIIIlllIlIlII.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII;
      }
      RenderTarget var9 = var12.getMainRenderTarget();
      if (var9 == null) {
         return;
      }
      try {
         if (!var2 && var4 && var6 > 0.0F) {
            RenderTarget var10 = IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl.c();
            GpuTextureView var11 = var10 != null ? var10.getColorTextureView() : null;
            if (var11 != null) {
               this.a(var11, var9, var6, var7, var8, this.a());
            }
         }
         if (var2 ? var4 : var3 && var5 > 0.0F) {
            RenderTarget var10 = lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII.c();
            GpuTextureView var11 = !var2 && var10 != null ? var10.getColorTextureView() : null;
            if (!var2 && var11 != null) {
               this.a(var11, var9, var5, this.c());
            }
         }
      } catch (Throwable var10) {
         String var11 = var10.getMessage();
         String var13 = "[Outline] composite failed: ";
         lllIlIIIIllIIIlIllIllIlIIlIllIIlIlllIIlllIlIllIllIllIIIlllIIlIIIlIIIlIllIlllIIllIIIlI.c(var13 + var11);
      }
   }

   @JvmStatic
   public static final void a(@NotNull RenderTarget var0) {
      Intrinsics.checkNotNullParameter(var0, "entityOutlineTarget");
      boolean var1 = IIllIlllIlIIllIlIIIlllIIIIIIllllllIIlIIIIlllIIIllllIIIIIIIlIllIllIIIIllIIIlIllIlIIIlI.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll.c();
      float var2 = IllIlllIlIIlIlIllIlllIlIlIIIIIIIllllllIIIIIllIIIlIlIllllIlllIllIllllIllllIlllllIllIIl;
      float var3 = IlIlIlIIIIIlIllllllIllIIIIllIlIIlIIIlllllIllIIlIIlIIIllIlIlIIllIlIIllIIllllIlIIllIlIl;
      float var4 = lIlIIIlIlIllllIlIIllIIllIIIIllllIIlIIlllIlIIIlIIlIIIlllIlIllIIlIllllIIIlIlIllIIllIlll;
      boolean var5 = IIllIlIIIIlIllllllllllIlIIllIIIIllIlIllIlllIIlIIlIIIIIlIlIIlIlIIlIllIllIIIIIllllIlIIl;
      llIIlIIIlIlIlIIIllIlIlllllllllIllIlIlIIIlIlIllIllIIIllIIlllllIIllIlIIlIllllIlIllIlllI = false;
      IllIlllIlIIlIlIllIlllIlIlIIIIIIIllllllIIIIIllIIIlIlIllllIlllIllIllllIllllIlllllIllIIl = 0.0F;
      IlIlIlIIIIIlIllllllIllIIIIllIlIIlIIIlllllIllIIlIIlIIIllIlIlIIllIlIIllIIllllIlIIllIlIl = 0.0F;

      Minecraft var21 = lIlIIIlIlIllllllIllllIIIIllIlllIIllIlllIlIIllIlllllllIllIIIIlIIIIIIIIllllIIIlllIlIlII.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII;
      if (!var1) {
         if (var21.level == null) {
            return;
         }
         var21 = lIlIIIlIlIllllllIllllIIIIllIlllIIllIlllIlIIllIlllllllIllIIIIlIIIIIIIIllllIIIlllIlIlII.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII;
      }
      if (var21.player == null || var2 <= 0.0F && (var1 || var3 <= 0.0F)) {
         return;
      }
      GpuTexture var6 = var0.getColorTexture();
      if (var6 == null || var1) {
         return;
      }
      RenderTarget var7 = lIlIIIlIlIllllllIllllIIIIllIlllIIllIlllIlIIllIlllllllIllIIIIlIIIIIIIIllllIIIlllIlIlII.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII.getMainRenderTarget();
      if (var7 == null) {
         return;
      }
      try {
         if (var2 > 0.0F) {
            RenderTarget var8 = lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII.a(false);
            GpuTexture var9 = var8.getColorTexture();
            if (var9 == null) {
               return;
            }
            GpuTextureView var10 = var8.getColorTextureView();
            if (var10 == null) {
               return;
            }
            int var18 = var6.getWidth(0);
            int var19 = var6.getHeight(0);
            lIIIllIlllllIIIllIllIlllIIIlIIIIIIIIlllllIIIlIIlllIlIIlIllIlIlIlIIIIIIIIlIIIlllIlIIlI.a().createCommandEncoder().copyTextureToTexture(var6, var9, 0, 0, 0, 0, 0, var18, var19);
            IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.a(var10, var7, var2, IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.d());
         }
         if (var3 > 0.0F) {
            RenderTarget var8 = IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl.a(false);
            GpuTexture var9 = var8.getColorTexture();
            if (var9 == null) {
               return;
            }
            GpuTextureView var10 = var8.getColorTextureView();
            if (var10 == null) {
               return;
            }
            int var18 = var6.getWidth(0);
            int var19 = var6.getHeight(0);
            lIIIllIlllllIIIllIllIlllIIIlIIIIIIIIlllllIIIlIIlllIlIIlIllIlIlIlIIIIIIIIlIIIlllIlIIlI.a().createCommandEncoder().copyTextureToTexture(var6, var9, 0, 0, 0, 0, 0, var18, var19);
            IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.a(var10, var7, var3, var4, var5, IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.b());
         }
         lIIIllIlllllIIIllIllIlllIIIlIIIIIIIIlllllIIIlIIlllIlIIlIllIlIlIlIIIIIIIIlIIIlllIlIIlI.a().createCommandEncoder().clearColorTexture(var6, 0);
         IIllllIllllIIIIllIIlIllIIlIllIlIlllIlIlIlIIIllIllIllIllIlIIIlllIlllIlIllllIlIIlIIllll = true;
      } catch (Throwable var8) {
         String var9 = var8.getMessage();
         String var10 = "[Outline] vanilla silhouette composite failed: ";
         lllIlIIIIllIIIlIllIllIlIIlIllIIlIlllIIlllIlIllIllIllIIIlllIIlIIIlIIIlIllIlllIIllIIIlI.c(var10 + var9);
      }
   }

   @SubscribeEvent
   public final void a(@NotNull IIIIlllIlllIllIlllIIlIlIlIIIlIlIlllIlIlIlIIIlIlIllIlllIlIllllIlIlIIllllIllIllIlIIlIIl var1) {
      short var10001 = -12378;
      short var10002 = 18994;
      Intrinsics.checkNotNullParameter(var1, "event");
      IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI = false;
      IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll = false;
      lIlIIllIIIIIIIIlIllIllIllIIIlIlllIlIlIllIlIIlllIllIIIllllllIlIlIIlIIIllIIIlIIlIIIIlll = true;
      IlIIlllIllIIlIlllIlIIlIIlIIIlllIIIllIlIllllllIlllIIIIIIlIlIIIIllIIlllIIlIlIIIIlllllII = true;
      llIllIllIllllllIllIlIIIlIllIIlIlIllIllIllIIIllIIlIlIIIllllllllIllIlllllIlIIlIlIlllllI = 0.0F;
      lIIIIIIlllIlllllIlllIllIIIlIlllIllIlIllIIIlllIlIllIlIllllllIIlIIlIlllIIIlIIIlIIlIlIIl = 0.0F;
      IllIlllIlIIlIlIllIlllIlIlIIIIIIIllllllIIIIIllIIIlIlIllllIlllIllIllllIllllIlllllIllIIl = 0.0F;
      IlIlIlIIIIIlIllllllIllIIIIllIlIIlIIIlllllIllIIlIIlIIIllIlIlIIllIlIIllIIllllIlIIllIlIl = 0.0F;
      llIIlIIIlIlIlIIIllIlIlllllllllIllIlIlIIIlIlIllIllIIIllIIlllllIIllIlIIlIllllIlIllIlllI = false;
      IIllllIllllIIIIllIIlIllIIlIllIlIlllIlIlIlIIIllIllIllIllIlIIIlllIlllIlIllllIlIIlIIllll = false;

      try {
         lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII.close();
         IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl.close();
         lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI.close();
         IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII.close();
      } catch (Throwable var3) {
         String var4 = var3.getMessage();
         String var5 = "[Outline] FBO close on world change failed: ";
         lllIlIIIIllIIIlIllIllIlIIlIllIIlIlllIIlllIlIllIllIllIIIlllIIlIIIlIIIlIllIlllIIllIIIlI.c(var5 + var4);
      }
   }

   private final void a(GpuTextureView var1, RenderTarget var2, float var3, GpuBufferSlice var4) {
      boolean var5 = IIllIlllIlIIllIlIIIlllIIIIIIllllllIIlIIIIlllIIIllllIIIIIIIlIllIllIIIIllIIIlIllIlIIIlI.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll.b();
      if (var3 <= 0.0F) {
         return;
      }
      RenderTarget var6 = IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII.d();
      if (!var5) {
         return;
      }
      GpuTextureView var7 = var6.getColorTextureView();
      if (var7 == null) {
         return;
      }
      {
         GpuBuffer.MappedView var10 = lIIIllIlllllIIIllIllIlllIIIlIIIIIIIIlllllIIIlIIlllIlIIlIllIlIlIlIIIIIIIIlIIIlllIlIIlI.a().createCommandEncoder().mapBuffer(var4, false, true);
         Intrinsics.checkNotNullExpressionValue(var10, "mapBuffer(...)");
         Throwable var11 = null;
         try {
            Std140Builder var14 = Std140Builder.intoBuffer(var10.data());
            Intrinsics.checkNotNullExpressionValue(var14, "intoBuffer(...)");
            var14.putVec4(0.0F, var3, 0.0F, 0.0F);
            Unit var12 = Unit.INSTANCE;
         } catch (Throwable var13) {
            var11 = var13;
            throw var13;
         } finally {
            AutoCloseableKt.closeFinally(var10, var11);
         }
      }
      {
         RenderPass var8 = lIIIIIlllIlllllIlIllIlIlIIIlIlIlllIllllllIIlIlIIlIIlllIlIllIllllllIllIIIIIllllIIIlIIl.a(var6, lIlIIIllllIllllllllIlIIIllIIIIIIIIlIllllllIIllIlllIIIIIlIllIIIIIIlllIlIllIIIIlIIlllIl::s, null, null, false, false, 30, null);
         Throwable var9 = null;
         try {
            var8.setPipeline(IIIlIIIIlIlllllllllIlIIllIIIIIIIIIIIIlllIIIlIllIIIlIllIllIIIllIIIIlllIlIlIIllIIIIlIIl.IIlllllIlIIlIllIllllIlIIlIIIlllllIIllIlIlIlIIIIlllIIlllIllIllIIIIIllllIIIIllllIIlIlII);
            var8.bindTexture("MaskSampler", var1, IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.e());
            var8.setUniform(llIIlIllIllllIIIIlllIlIllIlIIIlllIllIlllIIlIIllIlIllIlIIllIIlIIIIlIIlIlIllllIIIIIlIll.IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII.a(), var4);
            var8.draw(0, 3);
            Unit var10 = Unit.INSTANCE;
         } catch (Throwable var11) {
            var9 = var11;
            throw var11;
         } finally {
            AutoCloseableKt.closeFinally(var8, var9);
         }
      }
      {
         RenderPass var8 = lIIIIIlllIlllllIlIllIlIlIIIlIlIlllIllllllIIlIlIIlIIlllIlIllIllllllIllIIIIIllllIIIlIIl.a(var2, lIlIIIllllIllllllllIlIIIllIIIIIIIIlIllllllIIllIlllIIIIIlIllIIIIIIlllIlIllIIIIlIIlllIl::t, null, null, false, false, 30, null);
         Throwable var9 = null;
         try {
            var8.setPipeline(IIIlIIIIlIlllllllllIlIIllIIIIIIIIIIIIlllIIIlIllIIIlIllIllIIIllIIIIlllIlIlIIllIIIIlIIl.IIlllllIlIlIIIIIlIIlllllIIIIllIlIIIIllIIllIIIIllIIIIIIIIlllIllIllIlIllIIlllIlllIlIlll);
            var8.bindTexture("MaskSampler", var7, IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.e());
            var8.bindTexture("OriginalMaskSampler", var1, IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.e());
            var8.setUniform(llIIlIllIllllIIIIlllIlIllIlIIIlllIllIlllIIlIIllIlIllIlIIllIIlIIIIlIIlIlIllllIIIIIlIll.IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII.a(), var4);
            var8.draw(0, 3);
            Unit var10 = Unit.INSTANCE;
         } catch (Throwable var11) {
            var9 = var11;
            throw var11;
         } finally {
            AutoCloseableKt.closeFinally(var8, var9);
         }
      }
   }

   private final void a(GpuTextureView var1, RenderTarget var2, float var3, float var4, boolean var5, GpuBufferSlice var6) {
      boolean var7 = IIllIlllIlIIllIlIIIlllIIIIIIllllllIIlIIIIlllIIIllllIIIIIIIlIllIllIIIIllIIIlIllIlIIIlI.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll.b();
      if (var3 <= 0.0F) {
         return;
      }
      RenderTarget var8 = lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI.d();
      if (!var7) {
         return;
      }
      GpuTextureView var9 = var8.getColorTextureView();
      if (var9 == null) {
         return;
      }
      {
         GpuBuffer.MappedView var12 = lIIIllIlllllIIIllIllIlllIIIlIIIIIIIIlllllIIIlIIlllIlIIlIllIlIlIlIIIIIIIIlIIIlllIlIIlI.a().createCommandEncoder().mapBuffer(var6, false, true);
         Intrinsics.checkNotNullExpressionValue(var12, "mapBuffer(...)");
         Throwable var13 = null;
         try {
            Std140Builder var16 = Std140Builder.intoBuffer(var12.data());
            Intrinsics.checkNotNullExpressionValue(var16, "intoBuffer(...)");
            var16.putVec4(0.0F, var5 ? 1.0F : 0.0F, var3, var4);
            Unit var14 = Unit.INSTANCE;
         } catch (Throwable var15) {
            var13 = var15;
            throw var15;
         } finally {
            AutoCloseableKt.closeFinally(var12, var13);
         }
      }
      {
         RenderPass var10 = lIIIIIlllIlllllIlIllIlIlIIIlIlIlllIllllllIIlIlIIlIIlllIlIllIllllllIllIIIIIllllIIIlIIl.a(var8, lIlIIIllllIllllllllIlIIIllIIIIIIIIlIllllllIIllIlllIIIIIlIllIIIIIIlllIlIllIIIIlIIlllIl::u, null, null, false, false, 30, null);
         Throwable var11 = null;
         try {
            var10.setPipeline(IIIlIIIIlIlllllllllIlIIllIIIIIIIIIIIIlllIIIlIllIIIlIllIllIIIllIIIIlllIlIlIIllIIIIlIIl.lIIIIIllIllIllIllllIIlllIlIlllIIIlIllIlIlIIIIIIIIlIIllllIIIIIIIllIlIlIIIlIlIllIllIlll);
            var10.bindTexture("MaskSampler", var1, IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.e());
            var10.setUniform(llIIlIllIllllIIIIlllIlIllIlIIIlllIllIlllIIlIIllIlIllIlIIllIIlIIIIlIIlIlIllllIIIIIlIll.IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII.a(), var6);
            var10.draw(0, 3);
            Unit var12 = Unit.INSTANCE;
         } catch (Throwable var13) {
            var11 = var13;
            throw var13;
         } finally {
            AutoCloseableKt.closeFinally(var10, var11);
         }
      }
      {
         RenderPass var10 = lIIIIIlllIlllllIlIllIlIlIIIlIlIlllIllllllIIlIlIIlIIlllIlIllIllllllIllIIIIIllllIIIlIIl.a(var2, lIlIIIllllIllllllllIlIIIllIIIIIIIIlIllllllIIllIlllIIIIIlIllIIIIIIlllIlIllIIIIlIIlllIl::v, null, null, false, false, 30, null);
         Throwable var11 = null;
         try {
            var10.setPipeline(IIIlIIIIlIlllllllllIlIIllIIIIIIIIIIIIlllIIIlIllIIIlIllIllIIIllIIIIlllIlIlIIllIIIIlIIl.IIllIllIlllIlllIIllIlIIlllIlIIlIIIIIIIlIllIlIlIlIIIlIIIlllIIIIlIllIlIlIlllIIIllIllIll);
            var10.bindTexture("MaskSampler", var9, IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.e());
            var10.bindTexture("OriginalMaskSampler", var1, IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.e());
            var10.setUniform(llIIlIllIllllIIIIlllIlIllIlIIIlllIllIlllIIlIIllIlIllIlIIllIIlIIIIlIIlIlIllllIIIIIlIll.IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII.a(), var6);
            var10.draw(0, 3);
            Unit var12 = Unit.INSTANCE;
         } catch (Throwable var13) {
            var11 = var13;
            throw var13;
         } finally {
            AutoCloseableKt.closeFinally(var10, var11);
         }
      }
   }

   private static final String j() {
      short var10000 = -12394;
      short var10001 = -18244;
      return "Polinex Painted Glow UBO";
   }

   private static final GpuBufferSlice k() {
      return llIIlIllIllllIIIIlllIlIllIlIIIlllIllIlllIIlIIllIlIllIlIIllIIlIIIIlIIlIlIllllIIIIIlIll.IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII
         .a(lIlIIIllllIllllllllIlIIIllIIIIIIIIlIllllllIIllIlllIIIIIlIllIIIIIIlllIlIllIIIIlIIlllIl::j);
   }

   private static final String l() {
      short var10000 = -12364;
      short var10001 = -22210;
      return "Polinex Vanilla Glow UBO";
   }

   private static final GpuBufferSlice m() {
      return llIIlIllIllllIIIIlllIlIllIlIIIlllIllIlllIIlIIllIlIllIlIIllIIlIIIIlIIlIlIllllIIIIIlIll.IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII
         .a(lIlIIIllllIllllllllIlIIIllIIIIIIIIlIllllllIIllIlllIIIIIlIllIIIIIIlllIlIllIIIIlIIlllIl::l);
   }

   private static final String n() {
      short var10000 = -12398;
      short var10001 = -260;
      return "Polinex Painted Outline UBO";
   }

   private static final GpuBufferSlice o() {
      return llIIlIllIllllIIIIlllIlIllIlIIIlllIllIlllIIlIIllIlIllIlIIllIIlIIIIlIIlIlIllllIIIIIlIll.IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII
         .a(lIlIIIllllIllllllllIlIIIllIIIIIIIIlIllllllIIllIlllIIIIIlIllIIIIIIlllIlIllIIIIlIIlllIl::n);
   }

   private static final String p() {
      short var10000 = -12361;
      short var10001 = -27427;
      return "Polinex Vanilla Outline UBO";
   }

   private static final GpuBufferSlice q() {
      return llIIlIllIllllIIIIlllIlIllIlIIIlllIllIlllIIlIIllIlIllIlIIllIIlIIIIlIIlIlIllllIIIIIlIll.IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII
         .a(lIlIIIllllIllllllllIlIIIllIIIIIIIIlIllllllIIllIlllIIIIIlIllIIIIIIlllIlIllIIIIlIIlllIl::p);
   }

   private static final GpuSampler r() {
      return RenderSystem.getSamplerCache().getClampToEdge(FilterMode.LINEAR);
   }

   private static final Unit a(
      AABB var0,
      llllllIllIlllIllIllllIIllIlllIIIlIIIlllIIllIIIIllIIlllIIlIlIllIllIIIlIllIIIIllIIlIIll var1,
      IIllIlllIlIIllIlIIIlllIIIIIIllllllIIlIIIIlllIIIllllIIIIIIIlIllIllIIIIllIIIlIllIlIIIlI var2
   ) {
      short var10001 = -12355;
      short var10002 = 12557;
      Intrinsics.checkNotNullParameter(var2, "$this$paintOutlineMask");
      lllIIIlIIIlllllIllIIIllllIlIlIIIIllIIlIIIlIlIIlIllIlllIIllIlIlIIlllIIIlIlIIIIIlllllll.a(var2, var0, var1, null, 0, 0, 0.0F, 56, null);
      return Unit.INSTANCE;
   }

   private static final Unit b(
      AABB var0,
      llllllIllIlllIllIllllIIllIlllIIIlIIIlllIIllIIIIllIIlllIIlIlIllIllIIIlIllIIIIllIIlIIll var1,
      IIllIlllIlIIllIlIIIlllIIIIIIllllllIIlIIIIlllIIIllllIIIIIIIlIllIllIIIIllIIIlIllIlIIIlI var2
   ) {
      short var10001 = -12358;
      short var10002 = 4893;
      Intrinsics.checkNotNullParameter(var2, "$this$paintGlowMask");
      lllIIIlIIIlllllIllIIIllllIlIlIIIIllIIlIIIlIlIIlIllIlllIIllIlIlIIlllIIIlIlIIIIIlllllll.a(var2, var0, var1, null, 0, 0, 0.0F, 56, null);
      return Unit.INSTANCE;
   }

   private static final String s() {
      short var10000 = -12390;
      short var10001 = -31702;
      return "Polinex Outline H";
   }

   private static final String t() {
      short var10000 = -12359;
      short var10001 = 8234;
      return "Polinex Outline V";
   }

   private static final String u() {
      short var10000 = -12385;
      short var10001 = 7678;
      return "Polinex Glow H";
   }

   private static final String v() {
      short var10000 = -12367;
      short var10001 = 12570;
      return "Polinex Glow V";
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static {
      char[] var20 = null; // PX-FIX
   pxClinit: {
      String[] var5 = new String[47];
      int var3 = 0;
      String var2 = "\u0013`\u009b ¸(p\"\u0092ìã^éÓ\u0013ÝÆO±§[\u009b åê\u008c\u0012ào\\\u0005èZ\"/a¨ dsO; Ý¤\u0098\u0011\u0095Ü\u0095÷{\u009c\u0091\u008e\u0099\u0015ùû{\u0010\u0082Gb\u0006N\u0001ûß¨ø8w~\u0081Ú)\u0092@\u009eXÛ\u0016ßÎzé\u0099\r\u0084\u0088Ã{ëC¢`\u000bÛ§ùÚÇ\u00166\u0013åÚ=kq]\u0099\u0082`:\u009fc5vØEª\u009c³\u0012¹>\u0081àkÁ\u0094×\u0014õ\tÌÙW°\u00ad\u009aÔ\u001cñø2n1\u000es\bÔ¡¬¿§ß³²Ô\u009c{\u0019\u001a\u008eÄ¹\u001arà\\\u0011\u0000P\u007fB 9\u0015&ÞÜªì\u0096È\u001bÞµ!e\u008f \u0080cÓ9³\u009dÖ\u0081R\u0084\u0006ÚpW\u001e\f®4wïp:RRS\u0083\u000f¼±\u009f\u001bëæ\u0002\u0094\u000fãà}y£~\u0090Pàb\u0099\u0007Áòß\u0017\u009c\u0087YÏ\u008d\u0019\u0018¨\u009fj»\u0002\u0006AÁM4øb\u0080¾xRL¡\u0089òIz\u000b¶\u0005ôå´òÅ\r¡;p/§\u0098»Ñ\u0099þ\u0093Úà\u0014¹\u0018HKF\u0018É\u0002EXÙ|øÚÖ\u009c\n}µÜ(W\u0006æ±«õ w¾NòL\u0019pû¦¹¥@w]'\u0001\u0005\u0014FïpCÃj¶rÃW±\u008fú¡W\u000eBñ7v©¿4öòß=\u00adU \u0012\u007fSYMpt÷ax#\u0084\u0016h\f\u0086Æ\\¹\u0003Õ\u009f¥\u000bÏ«'ðj)Ãð\u0090L\"\u0005YQ\u0001ds\u0013úrÙ¶Öc%Kà (ò\u001bãß\u0005\u001e\u0018\u0090%Ñ\u000b6\u0010±ÁcñÖ\u009eÿV¸3ÏÆ&»\u0092èpbl8L\u0091P£\u008fÏý\u0099^B\u0094S\u001e\u0006 /d Ù~\u0003 ºâ\u0005¿±\u0012C?\b*\u0080¸\u008cD\u009esG\u0003)\u008aÓ,\u001bCo\u0019\u009aà\u0006Õz\u001a\\å\u001aLn\u0085ä\u0081»]\u000b\t\u0087¼\u0018¼½\u0015\u009emÖ`\u0011v>\u008d,½åVÍ\u0095¢>\u0015\u0097û\u008d7þ\u0097Þó¯\u007f\u0096¹ 9©ôZ\u0000Ë6b\u000b\u0090TÌ\u000f\u0017Öl\u000fe³\u009c\u000eK®\u0090yÙ\u0013\\E\u0017\u0000SÃÿ`\u0003:eX\r<\u00151\u009e}sM\u0002\u001eîcØþ\u000e\u0018#|,Àô\u0019\u009fWò\u0089\bÃ\n\bû\u008c\u0082\r\u0003®\u009bA\u0018ST\u0015Âí)¼$ë\u009c\fäBÉ\u0081þý9èQú\u0082}Ø\u0011ÚZ$\u0003Ë\u0011x#s|\u001fø JÍ\u008eq\r°ÃR0ã{3\u00ad\u0088q±+¤\u000fñ$Gë\u0090Ú¤\u000e\u001fP¡Øg\u0004Æ\u0013¸\u009e\u0091+ßÐ\u0004=Än¬+\u008bØÍb\\ôØ\u0018\"t;Æ(©\u00044ã\u008aì²ýJÉäßwû(\u0007!ÂÝ\u0011æÍ£ñ;Ofè¸\u001ctÕ|©*E/$C\u0080daûï*4ÿ&ÅU\u001eÇ¸3\u007fF\u008bÝ\u0018uz\u0088¦üS!\u001e%I&È\u00110\u0002\u000f\u001dHÚf#kÒ8Ñ\u0096x\u0000\\\u001f¡\u001b\u0096Î\u00ad\u0091úC^i¨!\u0085ÇÐäl1cÔ~}\u0086ÈµÓ\u0089ÜÑ";
      int var4 = "\u0013`\u009b ¸(p\"\u0092ìã^éÓ\u0013ÝÆO±§[\u009b åê\u008c\u0012ào\\\u0005èZ\"/a¨ dsO; Ý¤\u0098\u0011\u0095Ü\u0095÷{\u009c\u0091\u008e\u0099\u0015ùû{\u0010\u0082Gb\u0006N\u0001ûß¨ø8w~\u0081Ú)\u0092@\u009eXÛ\u0016ßÎzé\u0099\r\u0084\u0088Ã{ëC¢`\u000bÛ§ùÚÇ\u00166\u0013åÚ=kq]\u0099\u0082`:\u009fc5vØEª\u009c³\u0012¹>\u0081àkÁ\u0094×\u0014õ\tÌÙW°\u00ad\u009aÔ\u001cñø2n1\u000es\bÔ¡¬¿§ß³²Ô\u009c{\u0019\u001a\u008eÄ¹\u001arà\\\u0011\u0000P\u007fB 9\u0015&ÞÜªì\u0096È\u001bÞµ!e\u008f \u0080cÓ9³\u009dÖ\u0081R\u0084\u0006ÚpW\u001e\f®4wïp:RRS\u0083\u000f¼±\u009f\u001bëæ\u0002\u0094\u000fãà}y£~\u0090Pàb\u0099\u0007Áòß\u0017\u009c\u0087YÏ\u008d\u0019\u0018¨\u009fj»\u0002\u0006AÁM4øb\u0080¾xRL¡\u0089òIz\u000b¶\u0005ôå´òÅ\r¡;p/§\u0098»Ñ\u0099þ\u0093Úà\u0014¹\u0018HKF\u0018É\u0002EXÙ|øÚÖ\u009c\n}µÜ(W\u0006æ±«õ w¾NòL\u0019pû¦¹¥@w]'\u0001\u0005\u0014FïpCÃj¶rÃW±\u008fú¡W\u000eBñ7v©¿4öòß=\u00adU \u0012\u007fSYMpt÷ax#\u0084\u0016h\f\u0086Æ\\¹\u0003Õ\u009f¥\u000bÏ«'ðj)Ãð\u0090L\"\u0005YQ\u0001ds\u0013úrÙ¶Öc%Kà (ò\u001bãß\u0005\u001e\u0018\u0090%Ñ\u000b6\u0010±ÁcñÖ\u009eÿV¸3ÏÆ&»\u0092èpbl8L\u0091P£\u008fÏý\u0099^B\u0094S\u001e\u0006 /d Ù~\u0003 ºâ\u0005¿±\u0012C?\b*\u0080¸\u008cD\u009esG\u0003)\u008aÓ,\u001bCo\u0019\u009aà\u0006Õz\u001a\\å\u001aLn\u0085ä\u0081»]\u000b\t\u0087¼\u0018¼½\u0015\u009emÖ`\u0011v>\u008d,½åVÍ\u0095¢>\u0015\u0097û\u008d7þ\u0097Þó¯\u007f\u0096¹ 9©ôZ\u0000Ë6b\u000b\u0090TÌ\u000f\u0017Öl\u000fe³\u009c\u000eK®\u0090yÙ\u0013\\E\u0017\u0000SÃÿ`\u0003:eX\r<\u00151\u009e}sM\u0002\u001eîcØþ\u000e\u0018#|,Àô\u0019\u009fWò\u0089\bÃ\n\bû\u008c\u0082\r\u0003®\u009bA\u0018ST\u0015Âí)¼$ë\u009c\fäBÉ\u0081þý9èQú\u0082}Ø\u0011ÚZ$\u0003Ë\u0011x#s|\u001fø JÍ\u008eq\r°ÃR0ã{3\u00ad\u0088q±+¤\u000fñ$Gë\u0090Ú¤\u000e\u001fP¡Øg\u0004Æ\u0013¸\u009e\u0091+ßÐ\u0004=Än¬+\u008bØÍb\\ôØ\u0018\"t;Æ(©\u00044ã\u008aì²ýJÉäßwû(\u0007!ÂÝ\u0011æÍ£ñ;Ofè¸\u001ctÕ|©*E/$C\u0080daûï*4ÿ&ÅU\u001eÇ¸3\u007fF\u008bÝ\u0018uz\u0088¦üS!\u001e%I&È\u00110\u0002\u000f\u001dHÚf#kÒ8Ñ\u0096x\u0000\\\u001f¡\u001b\u0096Î\u00ad\u0091úC^i¨!\u0085ÇÐäl1cÔ~}\u0086ÈµÓ\u0089ÜÑ"
         .length();
      char var1 = 14;
      int var8 = -1;

      label52:
      while (true) {
         byte var10000 = 109;
         String var10001 = var2.substring(++var8, var8 + var1);
         short var10002 = -1;

         while (true) {
            label47: {
               char[] var28 = var10001.toCharArray();
               int var10004 = var28.length;
               int var6 = 0;
               byte var31 = var10000;
               var20 = var28;
               int var14 = var10004;
               byte var40;
               char[] var44;
               int var10006;
               if (var10004 <= 1) {
                  var44 = var28;
                  var40 = var10000;
                  var10006 = var6;
               } else {
                  var31 = var10000;
                  var14 = var10004;
                  if (var10004 <= var6) {
                     break label47;
                  }

                  var44 = var28;
                  var40 = var10000;
                  var10006 = var6;
               }

               while (true) {
                  var44[var10006] = (char)(var44[var10006] ^ var40 ^ switch (var6 % 7) {
                     case 0 -> 6;
                     case 1 -> 99;
                     case 2 -> 73;
                     case 3 -> 15;
                     case 4 -> 41;
                     case 5 -> 113;
                     default -> 63;
                  });
                  var6++;
                  if (var31 == 0) {
                     var10006 = var31;
                     var44 = var20;
                     var40 = var31;
                  } else {
                     if (var14 <= var6) {
                        break;
                     }

                     var44 = var20;
                     var40 = var31;
                     var10006 = var6;
                  }
               }
            }

            String var33 = new String(var20).intern();
            switch (var10002) {
               case 0:
                  var5[var3++] = var33;
                  if ((var8 += var1) >= var4) {
                     a = var5;
                     b = new String[47];
                     IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl = new lIlIIIllllIllllllllIlIIIllIIIIIIIIlIllllllIIllIlllIIIIIlIllIIIIIIlllIlIllIIIIlIIlllIl();
                     var10002 = -12387;
                     short var34 = 30634;
                     lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII = new lIlIlIllIIlIIlIIIIlIIlIIlIIIllIIIIllIllIIllIlllIIIlllIIIIIllIlllIIIIIIIlIIIIllIlIIlIl(
                        "Polinex Outline Mask FBO", false, 0, 4, null
                     );
                     var10002 = -12382;
                     short var35 = 12611;
                     IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl = new lIlIlIllIIlIIlIIIIlIIlIIlIIIllIIIIllIllIIllIlllIIIlllIIIIIllIlllIIIIIIIlIIIIllIlIIlIl(
                        "Polinex Glow Mask FBO", false, 0, 4, null
                     );
                     var10002 = -12393;
                     short var36 = 11357;
                     lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI = new lIlIlIllIIlIIlIIIIlIIlIIlIIIllIIIIllIllIIllIlllIIIlllIIIIIllIlllIIIIIIIlIIIIllIlIIlIl(
                        "Polinex Glow Ping", false, 0, 4, null
                     );
                     var10002 = -12365;
                     short var37 = -27234;
                     IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII = new lIlIlIllIIlIIlIIIIlIIlIIlIIIllIIIIllIllIIllIlllIIIlllIIIIIllIlllIIIIIIIlIIIIllIlIIlIl(
                        "Polinex Outline Ping", false, 0, 4, null
                     );
                     lIlIIllIIIIIIIIlIllIllIllIIIlIlllIlIlIllIlIIlllIllIIIllllllIlIlIIlIIIllIIIlIIlIIIIlll = true;
                     IlIIlllIllIIlIlllIlIIlIIlIIIlllIIIllIlIllllllIlllIIIIIIlIlIIIIllIIlllIIlIlIIIIlllllII = true;
                     lllIlIIIIIllIIIIlllIlllIIIlllIllllIIIlIIlIlIIlllIIIIIlIllIlIlIlllIlIIlllIIlIlIIlllIlI = 1.5F;
                     lIIlIlIlIllIlIIIlllIllllIllIIlllllIlIlIIlIIlIIlIIlllIlllIIllIIlllIIIIIlIIIIIlIlllllIl = true;
                     lIlIIIlIlIllllIlIIllIIllIIIIllllIIlIIlllIlIIIlIIlIIIlllIlIllIIlIllllIIIlIlIllIIllIlll = 1.5F;
                     IIllIlIIIIlIllllllllllIlIIllIIIIllIlIllIlllIIlIIlIIIIIlIlIIlIlIIlIllIllIIIIIllllIlIIl = true;
                     IIllIlIlIlIIlIIIlIIIIlIlIllllIlIlIIIIlIIlIIlIIlllIllllllIlIIIlIllIllIlllIlIllIllIllIl = LazyKt.lazy(
                        lIlIIIllllIllllllllIlIIIllIIIIIIIIlIllllllIIllIlllIIIIIlIllIIIIIIlllIlIllIIIIlIIlllIl::k
                     );
                     llIIllIIllIlIIlIIllllIlIlIIllIlIIIlIIlIIIIlIIIIllIllllIIlIIlllIllIllIlIllIIlllIlIlIlI = LazyKt.lazy(
                        lIlIIIllllIllllllllIlIIIllIIIIIIIIlIllllllIIllIlllIIIIIlIllIIIIIIlllIlIllIIIIlIIlllIl::m
                     );
                     IllIIlllIIIlllllIlIIIllllIllIIlIIIIIlIIIIIIlIlllllllIIIlllIIllllIlIlIlIIlIlIIlllIllll = LazyKt.lazy(
                        lIlIIIllllIllllllllIlIIIllIIIIIIIIlIllllllIIllIlllIIIIIlIllIIIIIIlllIlIllIIIIlIIlllIl::o
                     );
                     lllllIllllIlIIIIIIlllIIllllllIlIlIIlIIllIIlllllIIlIIIIIIlllllIIllllllllIIIlllIlllllll = LazyKt.lazy(
                        lIlIIIllllIllllllllIlIIIllIIIIIIIIlIllllllIIllIlllIIIIIlIllIIIIIIlllIlIllIIIIlIIlllIl::q
                     );
                     llllllIIIlIlIIIllllIIIIllIIlIlIlIIIlIIlIlIIIlllIlIllIlllIIllIlIIIIIllIlIlIlIlllllllIl = LazyKt.lazy(
                        lIlIIIllllIllllllllIlIIIllIIIIIIIIlIllllllIIllIlllIIIIIlIllIIIIIIlllIlIllIIIIlIIlllIl::r
                     );
                     llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl
                        .lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII
                        .a(IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl);
                     break pxClinit;
                  }

                  var1 = var2.charAt(var8);
                  break;
               default:
                  var5[var3++] = var33;
                  if ((var8 += var1) < var4) {
                     var1 = var2.charAt(var8);
                     continue label52;
                  }

                  var2 = "£îOvJ\u0006\u0080|¾\u0094\\6";
                  var4 = "£îOvJ\u0006\u0080|¾\u0094\\6".length();
                  var1 = 5;
                  var8 = -1;
            }

            var10000 = 57;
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
      int var2 = (var0 ^ -12354) & 65535;
      if (b[var2] == null) {
         char[] var3 = a[var2].toCharArray();

         short var4 = switch (var3[0] & 0xFF) {
            case 0 -> 236;
            case 1 -> 218;
            case 2 -> 51;
            case 3 -> 75;
            case 4 -> 111;
            case 5 -> 62;
            case 6 -> 246;
            case 7 -> 135;
            case 8 -> 234;
            case 9 -> 3;
            case 10 -> 74;
            case 11 -> 90;
            case 12 -> 182;
            case 13 -> 157;
            case 14 -> 154;
            case 15 -> 216;
            case 16 -> 78;
            case 17 -> 39;
            case 18 -> 132;
            case 19 -> 142;
            case 20 -> 247;
            case 21 -> 152;
            case 22 -> 82;
            case 23 -> 101;
            case 24 -> 71;
            case 25 -> 180;
            case 26 -> 228;
            case 27 -> 9;
            case 28 -> 6;
            case 29 -> 81;
            case 30 -> 69;
            case 31 -> 167;
            case 32 -> 122;
            case 33 -> 92;
            case 34 -> 124;
            case 35 -> 35;
            case 36 -> 44;
            case 37 -> 191;
            case 38 -> 118;
            case 39 -> 174;
            case 40 -> 140;
            case 41 -> 161;
            case 42 -> 96;
            case 43 -> 103;
            case 44 -> 17;
            case 45 -> 202;
            case 46 -> 68;
            case 47 -> 85;
            case 48 -> 105;
            case 49 -> 56;
            case 50 -> 243;
            case 51 -> 130;
            case 52 -> 138;
            case 53 -> 0;
            case 54 -> 137;
            case 55 -> 34;
            case 56 -> 66;
            case 57 -> 188;
            case 58 -> 26;
            case 59 -> 53;
            case 60 -> 86;
            case 61 -> 41;
            case 62 -> 153;
            case 63 -> 95;
            case 64 -> 89;
            case 65 -> 59;
            case 66 -> 156;
            case 67 -> 131;
            case 68 -> 23;
            case 69 -> 116;
            case 70 -> 162;
            case 71 -> 134;
            case 72 -> 84;
            case 73 -> 163;
            case 74 -> 217;
            case 75 -> 179;
            case 76 -> 49;
            case 77 -> 192;
            case 78 -> 250;
            case 79 -> 87;
            case 80 -> 252;
            case 81 -> 199;
            case 82 -> 235;
            case 83 -> 166;
            case 84 -> 80;
            case 85 -> 227;
            case 86 -> 52;
            case 87 -> 112;
            case 88 -> 220;
            case 89 -> 77;
            case 90 -> 194;
            case 91 -> 186;
            case 92 -> 233;
            case 93 -> 149;
            case 94 -> 1;
            case 95 -> 10;
            case 96 -> 255;
            case 97 -> 2;
            case 98 -> 22;
            case 99 -> 155;
            case 100 -> 248;
            case 101 -> 231;
            case 102 -> 76;
            case 103 -> 244;
            case 104 -> 60;
            case 105 -> 254;
            case 106 -> 50;
            case 107 -> 239;
            case 108 -> 93;
            case 109 -> 27;
            case 110 -> 72;
            case 111 -> 63;
            case 112 -> 108;
            case 113 -> 123;
            case 114 -> 48;
            case 115 -> 219;
            case 116 -> 187;
            case 117 -> 40;
            case 118 -> 20;
            case 119 -> 245;
            case 120 -> 210;
            case 121 -> 158;
            case 122 -> 207;
            case 123 -> 196;
            case 124 -> 57;
            case 125 -> 100;
            case 126 -> 42;
            case 127 -> 106;
            case 128 -> 13;
            case 129 -> 170;
            case 130 -> 249;
            case 131 -> 11;
            case 132 -> 160;
            case 133 -> 184;
            case 134 -> 173;
            case 135 -> 45;
            case 136 -> 5;
            case 137 -> 33;
            case 138 -> 16;
            case 139 -> 8;
            case 140 -> 141;
            case 141 -> 128;
            case 142 -> 115;
            case 143 -> 178;
            case 144 -> 32;
            case 145 -> 150;
            case 146 -> 83;
            case 147 -> 204;
            case 148 -> 114;
            case 149 -> 127;
            case 150 -> 70;
            case 151 -> 7;
            case 152 -> 65;
            case 153 -> 148;
            case 154 -> 165;
            case 155 -> 98;
            case 156 -> 185;
            case 157 -> 46;
            case 158 -> 211;
            case 159 -> 109;
            case 160 -> 159;
            case 161 -> 47;
            case 162 -> 38;
            case 163 -> 189;
            case 164 -> 99;
            case 165 -> 201;
            case 166 -> 190;
            case 167 -> 206;
            case 168 -> 232;
            case 169 -> 55;
            case 170 -> 30;
            case 171 -> 97;
            case 172 -> 110;
            case 173 -> 172;
            case 174 -> 251;
            case 175 -> 25;
            case 176 -> 215;
            case 177 -> 73;
            case 178 -> 176;
            case 179 -> 146;
            case 180 -> 125;
            case 181 -> 31;
            case 182 -> 29;
            case 183 -> 133;
            case 184 -> 58;
            case 185 -> 113;
            case 186 -> 14;
            case 187 -> 119;
            case 188 -> 208;
            case 189 -> 237;
            case 190 -> 143;
            case 191 -> 15;
            case 192 -> 205;
            case 193 -> 94;
            case 194 -> 24;
            case 195 -> 171;
            case 196 -> 253;
            case 197 -> 195;
            case 198 -> 126;
            case 199 -> 168;
            case 200 -> 193;
            case 201 -> 67;
            case 202 -> 36;
            case 203 -> 54;
            case 204 -> 117;
            case 205 -> 242;
            case 206 -> 200;
            case 207 -> 88;
            case 208 -> 91;
            case 209 -> 121;
            case 210 -> 28;
            case 211 -> 12;
            case 212 -> 129;
            case 213 -> 164;
            case 214 -> 107;
            case 215 -> 21;
            case 216 -> 203;
            case 217 -> 43;
            case 218 -> 224;
            case 219 -> 221;
            case 220 -> 64;
            case 221 -> 223;
            case 222 -> 61;
            case 223 -> 102;
            case 224 -> 145;
            case 225 -> 19;
            case 226 -> 37;
            case 227 -> 181;
            case 228 -> 225;
            case 229 -> 226;
            case 230 -> 222;
            case 231 -> 209;
            case 232 -> 18;
            case 233 -> 183;
            case 234 -> 139;
            case 235 -> 197;
            case 236 -> 238;
            case 237 -> 241;
            case 238 -> 198;
            case 239 -> 175;
            case 240 -> 4;
            case 241 -> 177;
            case 242 -> 230;
            case 243 -> 240;
            case 244 -> 212;
            case 245 -> 136;
            case 246 -> 213;
            case 247 -> 229;
            case 248 -> 120;
            case 249 -> 144;
            case 250 -> 214;
            case 251 -> 104;
            case 252 -> 151;
            case 253 -> 79;
            case 254 -> 147;
            default -> 169;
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
