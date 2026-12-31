package me.octo.client;

import com.mojang.blaze3d.buffers.GpuBufferSlice;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.GpuSampler;
import it.unimi.dsi.fastutil.ints.IntArrayList;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import me.octo.client.events.impl.IIIIlllIlllIllIlllIIlIlIlIIIlIlIlllIlIlIlIIIlIlIllIlllIlIllllIlIlIIllllIllIllIlIIlIIl;
import me.octo.client.events.impl.IlIIIllIllIIIIIIIIllIIIIIlIlIIIlIllIlllIlIlIlIIIllIlIIIlIIlIlIllIllIIlllIlllIllllIlIl;
import me.octo.client.events.impl.base.EventPriority;
import me.octo.client.events.impl.base.annotations.SubscribeEvent;
import me.octo.client.utils.lllIlIIIIllIIIlIllIllIlIIlIllIIlIlllIIlllIlIllIllIllIIIlllIIlIIIlIIIlIllIlllIIllIIIlI;
import net.minecraft.core.BlockPos;
import net.minecraft.world.phys.AABB;
import org.jetbrains.annotations.NotNull;

public final class IlIIIIIlllIIIIIIIlIlIIIIIIIIIlIllIllllllIlIlIlIllllllIlIIlIIIIlIllIIllIllIIIIlIIIlIII {
   @NotNull
   public static IlIIIIIlllIIIIIIIlIlIIIIIIIIIlIllIllllllIlIlIlIllllllIlIIlIIIIlIllIIllIllIIIIlIIIlIII IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl;
   @NotNull
   private static ObjectArrayList<AABB> lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII;
   @NotNull
   private static IntArrayList IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl;
   @NotNull
   private static Object lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI;
   @NotNull
   private static lIlIlIllIIlIIlIIIIlIIlIIlIIIllIIIIllIllIIllIlllIIIlllIIIIIllIlllIIIIIIIlIIIIllIlIIlIl IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII;
   @NotNull
   private static Lazy IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI;
   @NotNull
   private static Lazy IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll;
   private static int lIlIIllIIIIIIIIlIllIllIllIIIlIlllIlIlIllIlIIlllIllIIIllllllIlIlIIlIIIllIIIlIIlIIIIlll;
   private static String[] a;
   private static String[] b;

   private IlIIIIIlllIIIIIIIlIlIIIIIIIIIlIllIllllllIlIlIlIllllllIlIIlIIIIlIllIIllIllIIIIlIIIlIII() {
   }

   private final GpuBufferSlice a() {
      Lazy var1 = IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI;
      return (GpuBufferSlice)var1.getValue();
   }

   private final GpuSampler b() {
      Lazy var1 = IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll;
      Object var10000 = var1.getValue();
      short var10002 = 15297;
      short var10003 = -27836;
      Intrinsics.checkNotNullExpressionValue(var10000, "getValue(...)");
      return (GpuSampler)var10000;
   }

   @JvmStatic
   public static final void a(@NotNull AABB param0, int param1) {
      boolean var2 = IIllIlllIlIIllIlIIIlllIIIIIIllllllIIlIIIIlllIIIllllIIIIIIIlIllIllIIIIllIIIlIllIlIIIlI.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll.c();
      Object var3 = param0;
      if (!var2) {
         Intrinsics.checkNotNullParameter(param0, "box");
         if ((param1 >>> 24) == 0) {
            return;
         }
         var3 = lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI;
      }
      synchronized (var3) {
         int var4 = lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII.size();
         if (!var2 && var4 < 32768) {
            lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII.add(param0);
            IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl.add(param1);
         }
      }
   }

   @JvmStatic
   public static final void a(@NotNull AABB[] param0, @NotNull int[] param1, int param2) {
      boolean var3 = IIllIlllIlIIllIlIIIlllIIIIIIllllllIIlIIIIlllIIIllllIIIIIIIlIllIllIIIIllIIIlIllIlIIIlI.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll.c();
      Intrinsics.checkNotNullParameter(param0, "boxArr");
      Intrinsics.checkNotNullParameter(param1, "argbArr");
      int var4 = param2;
      if (!var3) {
         if (param2 <= 0) {
            return;
         }
         var4 = Math.min(param2, Math.min(param0.length, param1.length));
      }
      synchronized (lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI) {
         int var7 = 32768 - lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII.size();
         if (!var3) {
            if (var7 <= 0) {
               return;
            }
            int var8 = Math.min(var4, var7);
            for (int var9 = 0; var9 < var8; var9++) {
               if ((param1[var9] >>> 24) != 0) {
                  lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII.add(param0[var9]);
                  IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl.add(param1[var9]);
               }
            }
         }
      }
   }

   @JvmStatic
   public static final void a(@NotNull AABB var0, @NotNull llllllIllIlllIllIllllIIllIlllIIIlIIIlllIIllIIIIllIIlllIIlIlIllIllIIIlIllIIIIllIIlIIll var1) {
      short var10001 = 15319;
      short var10002 = -16386;
      Intrinsics.checkNotNullParameter(var0, "box");
      var10001 = 15305;
      var10002 = 3956;
      Intrinsics.checkNotNullParameter(var1, "color");
      a(var0, var1.h());
   }

   @JvmStatic
   public static final void a(@NotNull BlockPos var0, int var1) {
      short var10001 = 15310;
      short var10002 = 10411;
      Intrinsics.checkNotNullParameter(var0, "pos");
      a(new AABB(var0.getX(), var0.getY(), var0.getZ(), var0.getX() + 1.0, var0.getY() + 1.0, var0.getZ() + 1.0), var1);
   }

   // $VF: Extended synchronized range to monitorexit
   @JvmStatic
   public static final void c() {
      Object var0 = lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI;
      synchronized (var0) {
         boolean var1 = false;
         lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII.clear();
         IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl.clear();
         Unit var4 = Unit.INSTANCE;
      }
   }

   @SubscribeEvent(
      priority = EventPriority.LOW
   )
   public final void a(@NotNull IlIIIllIllIIIIIIIIllIIIIIlIlIIIlIllIlllIlIlIlIIIllIlIIIlIIlIlIllIllIIlllIlllIllllIlIl param1) {
      boolean var2 = IIllIlllIlIIllIlIIIlllIIIIIIllllllIIlIIIIlllIIIllllIIIIIIIlIllIllIIIIllIIIlIllIlIIIlI.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll.b();
      Intrinsics.checkNotNullParameter(param1, "event");
      if (!var2) {
         return;
      }
      if (me.octo.client.utils.lIlIIIlIlIllllllIllllIIIIllIlllIIllIlllIlIIllIlllllllIllIIIIlIIIIIIIIllllIIIlllIlIlII.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII.level == null) {
         c();
         return;
      }

      Object[] var3;
      int[] var4;
      synchronized (lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI) {
         if (lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII.isEmpty()) {
            return;
         }
         var3 = lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII.toArray(new AABB[lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII.size()]);
         var4 = IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl.toIntArray();
         Intrinsics.checkNotNullExpressionValue(var4, "toIntArray(...)");
         lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII.clear();
         IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl.clear();
      }
      var var5 = me.octo.client.utils.lIlIIIlIlIllllllIllllIIIIllIlllIIllIlllIlIIllIlllllllIllIIIIlIIIIIIIIllllIIIlllIlIlII.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII.getMainRenderTarget();
      if (var5 == null) {
         return;
      }
      com.mojang.blaze3d.pipeline.RenderTarget var6;
      try {
         var6 = IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII.d();
      } catch (Throwable var8) {
         lllIlIIIIllIIIlIllIllIlIIlIllIIlIlllIIlllIlIllIllIllIIIlllIIlIIIlIIIlIllIlllIIllIIIlI.c("[BlockFill] mask init failed: " + var8.getMessage());
         return;
      }
      var var7 = var6.getColorTextureView();
      if (var7 == null) {
         return;
      }

      try {
         var var8 = param1.k();
         IIllIlIllIllllIIllllllIIlIlIIIlllIlIIllIllIllIIlIIIlIlIIIllIIIllllIlIIIIllllIIlIlIlIl var10 = IIllIlIllIllllIIllllllIIlIlIIIlllIlIIllIllIllIIlIIIlIlIIIllIIIllllIlIIIIllllIIlIlIlIl.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII;
         var var11 = me.octo.client.utils.lIlIIIlIlIllllllIllllIIIIllIlllIIllIlllIlIIllIlllllllIllIIIIlIIIIIIIIllllIIIlllIlIlII.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII.gameRenderer.getMainCamera();
         Intrinsics.checkNotNullExpressionValue(var11, "getMainCamera(...)");
         org.lwjgl.opengl.GL11C.glEnable(2848);
         IIllIlllIlIIllIlIIIlllIIIIIIllllllIIlIIIIlllIIIllllIIIIIIIlIllIllIIIIllIIIlIllIlIIIlI var13 = IIllIlllIlIIllIlIIIlllIIIIIIllllllIIlIIIIlllIIIllllIIIIIIIlIllIllIIIIllIIIlIllIlIIIlI.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.b(var6, var8, var11);
         try {
            IIllIlIllIllllIIllllllIIlIlIIIlllIlIIllIllIllIIlIIIlIlIIIllIIIllllIlIIIIllllIIlIlIlIl var17 = switch (lllIIIlIIIlllllIllIIIllllIlIlIIIIllIIlIIIlIlIIlIllIlllIIllIlIlIIlllIIIlIlIIIIIlllllll$llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl[var10.ordinal()]) {
               case 1 -> IIllIlIllIllllIIllllllIIlIlIIIlllIlIIllIllIllIIlIIIlIlIIIllIIIllllIlIIIIllllIIlIlIlIl.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII;
               case 2 -> IIllIlIllIllllIIllllllIIlIlIIIlllIlIIllIllIllIIlIIIlIlIIIllIIIllllIlIIIIllllIIlIlIlIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl;
               default -> throw new kotlin.NoWhenBranchMatchedException();
            };
            IIllIlIllIllllIIllllllIIlIlIIIlllIlIIllIllIllIIlIIIlIlIIIllIIIllllIlIIIIllllIIlIlIlIl var19 = var13.d();
            var13.a(var17);
            try {
               var var24 = var13.b();
               var24.pushPose();
               try {
                  var var28 = var13.c().position();
                  Intrinsics.checkNotNullExpressionValue(var28, "position(...)");
                  var24.translate(-var28.x, -var28.y, -var28.z);
                  var var36 = var13.a(IIIlIIIIlIlllllllllIlIIllIIIIIIIIIIIIlllIIIlIllIIIlIllIllIIIllIIIIlllIlIlIIllIIIIlIIl.llIlIIlIlIIllIlIIIlIIlIlIIIlIlIIIIIIIIIllllIlIllIIlIIlIllIIIIIIlIlIllIIIllIlllllIlllI, kotlin.collections.MapsKt.emptyMap(), kotlin.collections.MapsKt.emptyMap());
                  try {
                     var var37 = var13.b().last();
                     Intrinsics.checkNotNullExpressionValue(var37, "last(...)");
                     var var40 = var37.pose();
                     Intrinsics.checkNotNullExpressionValue(var40, "pose(...)");
                     for (int var41 = 0, var42 = var3.length; var41 < var42; var41++) {
                        lIllIlIIIIIIIIlllIIIIlIIIlIlIlIlIlIIIlIIlIIlllIllIIIIlllIIlIIIIlIlllIIIlIIllllIlllllI.b(var36, var40, ((AABB[])var3)[var41], new llllllIllIlllIllIllllIIllIlllIIIlIIIlllIIllIIIIllIIlllIIlIlIllIllIIIlIllIIIIllIIlIIll(var4[var41]), 0, 8, null);
                     }
                  } finally {
                     IIllIlllIlIIllIlIIIlllIIIIIIllllllIIlIIIIlllIIIllllIIIIIIIlIllIllIIIIllIIIlIllIlIIIlI.a(var13, var36, false, 2, null);
                  }
               } finally {
                  var24.popPose();
               }
            } finally {
               var13.a(var19);
            }
         } finally {
            var13.f();
            org.lwjgl.opengl.GL11C.glDisable(2848);
         }

         GpuBufferSlice var14 = this.a();
         var var15 = lIIIllIlllllIIIllIllIlllIIIlIIIIIIIIlllllIIIlIIlllIlIIlIllIlIlIlIIIIIIIIlIIIlllIlIIlI.a().createCommandEncoder().mapBuffer(var14, false, true);
         Intrinsics.checkNotNullExpressionValue(var15, "mapBuffer(...)");
         Throwable var16 = null;
         try {
            var var17 = com.mojang.blaze3d.buffers.Std140Builder.intoBuffer(var15.data());
            Intrinsics.checkNotNullExpressionValue(var17, "intoBuffer(...)");
            var17.putVec4(1.0F, 0.0F, 0.0F, 0.0F);
         } catch (Throwable var18) {
            var16 = var18;
            throw var18;
         } finally {
            kotlin.jdk7.AutoCloseableKt.closeFinally(var15, var16);
         }

         var var19 = lIIIIIlllIlllllIlIllIlIlIIIlIlIlllIllllllIIlIlIIlIIlllIlIllIllllllIllIIIIIllllIIIlIIl.a(var5, IlIIIIIlllIIIIIIIlIlIIIIIIIIIlIllIllllllIlIlIlIllllllIlIIlIIIIlIllIIllIllIIIIlIIIlIII::g, null, null, false, false, 30, null);
         Throwable var20 = null;
         try {
            var19.setPipeline(IIIlIIIIlIlllllllllIlIIllIIIIIIIIIIIIlllIIIlIllIIIlIllIllIIIllIIIIlllIlIlIIllIIIIlIIl.IlllllIllIlIIlIllllIlIlIIlIIllIlIIlIIllIlllllllllIlIIlIIlIlIlIIIllIlIllllIIIlIIlllIIl);
            var19.bindTexture("MaskSampler", var7, IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.b());
            var19.setUniform(llIIlIllIllllIIIIlllIlIllIlIIIlllIllIlllIIlIIllIlIllIlIIllIIlIIIIlIIlIlIllllIIIIIlIll.IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII.a(), IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.a());
            var19.draw(0, 3);
         } catch (Throwable var21) {
            var20 = var21;
            throw var21;
         } finally {
            kotlin.jdk7.AutoCloseableKt.closeFinally(var19, var20);
         }
      } catch (Throwable var22) {
         lllIlIIIIllIIIlIllIllIlIIlIllIIlIlllIIlllIlIllIllIllIIIlllIIlIIIlIIIlIllIlllIIllIIIlI.c("[BlockFill] render failed: " + var22.getMessage());
      }
   }

   @SubscribeEvent
   public final void a(@NotNull IIIIlllIlllIllIlllIIlIlIlIIIlIlIlllIlIlIlIIIlIlIllIlllIlIllllIlIlIIllllIllIllIlIIlIIl var1) {
      short var10001 = 15307;
      short var10002 = -12756;
      Intrinsics.checkNotNullParameter(var1, "event");
      c();

      try {
         IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII.close();
      } catch (Throwable var3) {
         String var10000 = var3.getMessage();
         var10001 = 15309;
         var10002 = 22979;
         lllIlIIIIllIIIlIllIllIlIIlIllIIlIlllIIlllIlIllIllIllIIIlllIIlIIIlIIIlIllIlllIIllIIIlI.c("[BlockFill] close failed: " + var10000);
      }
   }

   private static final String d() {
      short var10000 = 15325;
      short var10001 = -28375;
      return "Polinex Block Fill UBO";
   }

   private static final GpuBufferSlice e() {
      return llIIlIllIllllIIIIlllIlIllIlIIIlllIllIlllIIlIIllIlIllIlIIllIIlIIIIlIIlIlIllllIIIIIlIll.IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII
         .a(IlIIIIIlllIIIIIIIlIlIIIIIIIIIlIllIllllllIlIlIlIllllllIlIIlIIIIlIllIIllIllIIIIlIIIlIII::d);
   }

   private static final GpuSampler f() {
      return RenderSystem.getSamplerCache().getClampToEdge(FilterMode.LINEAR);
   }

   private static final String g() {
      short var10000 = 15323;
      short var10001 = 17644;
      return "Polinex Block Fill Blit";
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static {
      char[] var20 = null; // PX-FIX
   pxClinit: {
      String[] var5 = new String[26];
      int var3 = 0;
      String var2 = "\u001aÐêQU[\u009c\u000fNýùFé\u0007\u0098oÔ+êßs\u00138\u0017É`\u008còÜRm7\u0002-0åÂ¾\u008c\u0000ð=\u001d)ÆÒ×\r¨d\u009brØN£wDà\u009e\u001b<\u0016ép\u0088ð\\\u0012}?\u0000,pÅÊº\u008d\u0080Ð-\u0019<h£\t\u009f\u0018}ñXô%Ïü\u0012ÝùÇ®¡u:=\u001fbÞ<^¾<NÁ\u001e\t\u000eÎÐõíG\u0093¹*\r^ëE\u0083\u0003pØ°+\u0018s\u0004\u0081\u001bz\u0081\u0090@RÌ.b½ç\u001eÿj\u0093\u008bE4'\u00ad\u0093Ý%\u0000\u0006\u0090ñ÷\u000fÃzË\u0096\u0003\b!(q^Ú\u001bu\u008bø\tj\"\\h|ô¡Ïl\u0005\u009b \\Çô\u001e\u009bþ¬¯Õ1ÞÝ£\u0010Ý\u0001\rH\u0086µnÌE\u0099RÃL¾_4ç.\u009b\u0097\u0003\u0016\u0094\u0017\t0x\u0088ýæuòÿ\u0006\u00055\u0098Fë\u0099\u0006\u001f 6Ò\u0001l\u0005\u0089v\u001e\r¼\u000b\u009a\u0087GÃd2õï\u0088e\u0097\u001a\u0006Ç\u001f\u0088£Õ\u0010Az\u0083æsd\u000bxik\u0005\u0000Èî¬f\u0093*x\u0017i£\u0098\u008a^]=Ö\b\u0011qbêN\u0089\u001ePþ\t^IÈ\u0095\u0003WÀ?\u0003{©á";
      int var4 = "\u001aÐêQU[\u009c\u000fNýùFé\u0007\u0098oÔ+êßs\u00138\u0017É`\u008còÜRm7\u0002-0åÂ¾\u008c\u0000ð=\u001d)ÆÒ×\r¨d\u009brØN£wDà\u009e\u001b<\u0016ép\u0088ð\\\u0012}?\u0000,pÅÊº\u008d\u0080Ð-\u0019<h£\t\u009f\u0018}ñXô%Ïü\u0012ÝùÇ®¡u:=\u001fbÞ<^¾<NÁ\u001e\t\u000eÎÐõíG\u0093¹*\r^ëE\u0083\u0003pØ°+\u0018s\u0004\u0081\u001bz\u0081\u0090@RÌ.b½ç\u001eÿj\u0093\u008bE4'\u00ad\u0093Ý%\u0000\u0006\u0090ñ÷\u000fÃzË\u0096\u0003\b!(q^Ú\u001bu\u008bø\tj\"\\h|ô¡Ïl\u0005\u009b \\Çô\u001e\u009bþ¬¯Õ1ÞÝ£\u0010Ý\u0001\rH\u0086µnÌE\u0099RÃL¾_4ç.\u009b\u0097\u0003\u0016\u0094\u0017\t0x\u0088ýæuòÿ\u0006\u00055\u0098Fë\u0099\u0006\u001f 6Ò\u0001l\u0005\u0089v\u001e\r¼\u000b\u009a\u0087GÃd2õï\u0088e\u0097\u001a\u0006Ç\u001f\u0088£Õ\u0010Az\u0083æsd\u000bxik\u0005\u0000Èî¬f\u0093*x\u0017i£\u0098\u008a^]=Ö\b\u0011qbêN\u0089\u001ePþ\t^IÈ\u0095\u0003WÀ?\u0003{©á"
         .length();
      char var1 = 7;
      int var8 = -1;

      label52:
      while (true) {
         byte var10000 = 8;
         String var10001 = var2.substring(++var8, var8 + var1);
         short var10002 = -1;

         while (true) {
            label47: {
               char[] var25 = var10001.toCharArray();
               int var10004 = var25.length;
               int var6 = 0;
               byte var28 = var10000;
               var20 = var25;
               int var14 = var10004;
               byte var34;
               char[] var38;
               int var10006;
               if (var10004 <= 1) {
                  var38 = var25;
                  var34 = var10000;
                  var10006 = var6;
               } else {
                  var28 = var10000;
                  var14 = var10004;
                  if (var10004 <= var6) {
                     break label47;
                  }

                  var38 = var25;
                  var34 = var10000;
                  var10006 = var6;
               }

               while (true) {
                  var38[var10006] = (char)(var38[var10006] ^ var34 ^ switch (var6 % 7) {
                     case 0 -> 116;
                     case 1 -> 58;
                     case 2 -> 4;
                     case 3 -> 91;
                     case 4 -> 75;
                     case 5 -> 79;
                     default -> 77;
                  });
                  var6++;
                  if (var28 == 0) {
                     var10006 = var28;
                     var38 = var20;
                     var34 = var28;
                  } else {
                     if (var14 <= var6) {
                        break;
                     }

                     var38 = var20;
                     var34 = var28;
                     var10006 = var6;
                  }
               }
            }

            String var30 = new String(var20).intern();
            switch (var10002) {
               case 0:
                  var5[var3++] = var30;
                  if ((var8 += var1) >= var4) {
                     a = var5;
                     b = new String[26];
                     IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl = new IlIIIIIlllIIIIIIIlIlIIIIIIIIIlIllIllllllIlIlIlIllllllIlIIlIIIIlIllIIllIllIIIIlIIIlIII();
                     lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII = new ObjectArrayList();
                     IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl = new IntArrayList();
                     lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI = new Object();
                     var10002 = 15308;
                     short var31 = -3270;
                     IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII = new lIlIlIllIIlIIlIIIIlIIlIIlIIIllIIIIllIllIIllIlllIIIlllIIIIIllIlllIIIIIIIlIIIIllIlIIlIl(
                        "Polinex Block Fill Mask", false, 0, 4, null
                     );
                     IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI = LazyKt.lazy(
                        IlIIIIIlllIIIIIIIlIlIIIIIIIIIlIllIllllllIlIlIlIllllllIlIIlIIIIlIllIIllIllIIIIlIIIlIII::e
                     );
                     IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll = LazyKt.lazy(
                        IlIIIIIlllIIIIIIIlIlIIIIIIIIIlIllIllllllIlIlIlIllllllIlIIlIIIIlIllIIllIllIIIIlIIIlIII::f
                     );
                     llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl
                        .lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII
                        .a(IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl);
                     break pxClinit;
                  }

                  var1 = var2.charAt(var8);
                  break;
               default:
                  var5[var3++] = var30;
                  if ((var8 += var1) < var4) {
                     var1 = var2.charAt(var8);
                     continue label52;
                  }

                  var2 = "Üã\u0095\u0084\u0099?T\u0085\u0091¦V¡W\u000efÿ\u008d\u0097\nÁ£\u0011D2ýõ%#";
                  var4 = "Üã\u0095\u0084\u0099?T\u0085\u0091¦V¡W\u000efÿ\u008d\u0097\nÁ£\u0011D2ýõ%#".length();
                  var1 = '\r';
                  var8 = -1;
            }

            var10000 = 81;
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
      int var2 = (var0 ^ 15321) & 65535;
      if (b[var2] == null) {
         char[] var3 = a[var2].toCharArray();

         short var4 = switch (var3[0] & 0xFF) {
            case 0 -> 44;
            case 1 -> 197;
            case 2 -> 108;
            case 3 -> 206;
            case 4 -> 232;
            case 5 -> 248;
            case 6 -> 95;
            case 7 -> 52;
            case 8 -> 43;
            case 9 -> 179;
            case 10 -> 101;
            case 11 -> 244;
            case 12 -> 67;
            case 13 -> 37;
            case 14 -> 193;
            case 15 -> 173;
            case 16 -> 204;
            case 17 -> 109;
            case 18 -> 58;
            case 19 -> 13;
            case 20 -> 97;
            case 21 -> 245;
            case 22 -> 24;
            case 23 -> 2;
            case 24 -> 175;
            case 25 -> 170;
            case 26 -> 178;
            case 27 -> 230;
            case 28 -> 6;
            case 29 -> 196;
            case 30 -> 53;
            case 31 -> 235;
            case 32 -> 51;
            case 33 -> 251;
            case 34 -> 143;
            case 35 -> 39;
            case 36 -> 22;
            case 37 -> 216;
            case 38 -> 255;
            case 39 -> 205;
            case 40 -> 202;
            case 41 -> 167;
            case 42 -> 102;
            case 43 -> 125;
            case 44 -> 242;
            case 45 -> 240;
            case 46 -> 131;
            case 47 -> 212;
            case 48 -> 177;
            case 49 -> 10;
            case 50 -> 188;
            case 51 -> 29;
            case 52 -> 121;
            case 53 -> 112;
            case 54 -> 94;
            case 55 -> 207;
            case 56 -> 41;
            case 57 -> 128;
            case 58 -> 26;
            case 59 -> 116;
            case 60 -> 63;
            case 61 -> 12;
            case 62 -> 0;
            case 63 -> 236;
            case 64 -> 77;
            case 65 -> 49;
            case 66 -> 174;
            case 67 -> 3;
            case 68 -> 103;
            case 69 -> 90;
            case 70 -> 161;
            case 71 -> 80;
            case 72 -> 234;
            case 73 -> 74;
            case 74 -> 61;
            case 75 -> 120;
            case 76 -> 139;
            case 77 -> 187;
            case 78 -> 115;
            case 79 -> 107;
            case 80 -> 76;
            case 81 -> 192;
            case 82 -> 147;
            case 83 -> 4;
            case 84 -> 21;
            case 85 -> 135;
            case 86 -> 19;
            case 87 -> 73;
            case 88 -> 153;
            case 89 -> 208;
            case 90 -> 30;
            case 91 -> 111;
            case 92 -> 221;
            case 93 -> 50;
            case 94 -> 164;
            case 95 -> 180;
            case 96 -> 79;
            case 97 -> 209;
            case 98 -> 201;
            case 99 -> 28;
            case 100 -> 171;
            case 101 -> 213;
            case 102 -> 219;
            case 103 -> 110;
            case 104 -> 113;
            case 105 -> 1;
            case 106 -> 246;
            case 107 -> 38;
            case 108 -> 149;
            case 109 -> 159;
            case 110 -> 5;
            case 111 -> 152;
            case 112 -> 132;
            case 113 -> 172;
            case 114 -> 60;
            case 115 -> 253;
            case 116 -> 233;
            case 117 -> 27;
            case 118 -> 96;
            case 119 -> 144;
            case 120 -> 136;
            case 121 -> 89;
            case 122 -> 162;
            case 123 -> 185;
            case 124 -> 118;
            case 125 -> 214;
            case 126 -> 33;
            case 127 -> 241;
            case 128 -> 183;
            case 129 -> 88;
            case 130 -> 114;
            case 131 -> 181;
            case 132 -> 165;
            case 133 -> 36;
            case 134 -> 42;
            case 135 -> 23;
            case 136 -> 190;
            case 137 -> 106;
            case 138 -> 150;
            case 139 -> 83;
            case 140 -> 59;
            case 141 -> 168;
            case 142 -> 222;
            case 143 -> 47;
            case 144 -> 9;
            case 145 -> 215;
            case 146 -> 223;
            case 147 -> 68;
            case 148 -> 126;
            case 149 -> 100;
            case 150 -> 123;
            case 151 -> 210;
            case 152 -> 158;
            case 153 -> 71;
            case 154 -> 138;
            case 155 -> 92;
            case 156 -> 239;
            case 157 -> 124;
            case 158 -> 247;
            case 159 -> 93;
            case 160 -> 151;
            case 161 -> 238;
            case 162 -> 142;
            case 163 -> 17;
            case 164 -> 134;
            case 165 -> 217;
            case 166 -> 56;
            case 167 -> 54;
            case 168 -> 11;
            case 169 -> 98;
            case 170 -> 35;
            case 171 -> 104;
            case 172 -> 157;
            case 173 -> 199;
            case 174 -> 145;
            case 175 -> 15;
            case 176 -> 78;
            case 177 -> 154;
            case 178 -> 8;
            case 179 -> 46;
            case 180 -> 228;
            case 181 -> 7;
            case 182 -> 32;
            case 183 -> 249;
            case 184 -> 243;
            case 185 -> 40;
            case 186 -> 127;
            case 187 -> 252;
            case 188 -> 163;
            case 189 -> 69;
            case 190 -> 237;
            case 191 -> 117;
            case 192 -> 160;
            case 193 -> 34;
            case 194 -> 105;
            case 195 -> 148;
            case 196 -> 129;
            case 197 -> 48;
            case 198 -> 55;
            case 199 -> 195;
            case 200 -> 226;
            case 201 -> 84;
            case 202 -> 198;
            case 203 -> 70;
            case 204 -> 146;
            case 205 -> 119;
            case 206 -> 86;
            case 207 -> 133;
            case 208 -> 25;
            case 209 -> 82;
            case 210 -> 203;
            case 211 -> 18;
            case 212 -> 227;
            case 213 -> 169;
            case 214 -> 182;
            case 215 -> 64;
            case 216 -> 194;
            case 217 -> 141;
            case 218 -> 231;
            case 219 -> 66;
            case 220 -> 176;
            case 221 -> 45;
            case 222 -> 211;
            case 223 -> 184;
            case 224 -> 224;
            case 225 -> 140;
            case 226 -> 85;
            case 227 -> 122;
            case 228 -> 62;
            case 229 -> 155;
            case 230 -> 220;
            case 231 -> 99;
            case 232 -> 20;
            case 233 -> 65;
            case 234 -> 91;
            case 235 -> 31;
            case 236 -> 200;
            case 237 -> 191;
            case 238 -> 75;
            case 239 -> 225;
            case 240 -> 130;
            case 241 -> 218;
            case 242 -> 189;
            case 243 -> 16;
            case 244 -> 250;
            case 245 -> 156;
            case 246 -> 137;
            case 247 -> 87;
            case 248 -> 186;
            case 249 -> 166;
            case 250 -> 81;
            case 251 -> 57;
            case 252 -> 14;
            case 253 -> 254;
            case 254 -> 229;
            default -> 72;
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
