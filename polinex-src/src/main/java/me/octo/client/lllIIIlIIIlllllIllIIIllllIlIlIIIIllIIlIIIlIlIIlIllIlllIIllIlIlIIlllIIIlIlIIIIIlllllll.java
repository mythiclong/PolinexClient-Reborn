package me.octo.client;

import com.mojang.blaze3d.buffers.GpuBufferSlice;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.blaze3d.vertex.PoseStack.Pose;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.InlineMarker;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.client.Camera;
import net.minecraft.client.renderer.texture.AbstractTexture;
import net.minecraft.core.Direction;
import net.minecraft.core.Vec3i;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.joml.Matrix4f;
import org.joml.Matrix4fc;

public final class lllIIIlIIIlllllIllIIIllllIlIlIIIIllIIlIIIlIlIIlIllIlllIIllIlIlIIlllIIIlIlIIIIIlllllll {
   @NotNull
   private static Lazy IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl;
   @JvmField
   @NotNull
   public static AABB lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII;
   @JvmField
   @NotNull
   public static AABB IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl;
   private static String[] a;
   private static String[] b;

   public static final boolean a() {
      Lazy var0 = IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl;
      return (Boolean)var0.getValue();
   }

   public static final void a(
      @NotNull PoseStack param0,
      @NotNull RenderTarget param1,
      @NotNull IIllIlIllIllllIIllllllIIlIlIIIlllIlIIllIllIllIIlIIIlIlIIIllIIIllllIlIIIIllllIIlIlIlIl param2,
      @NotNull Camera param3,
      @NotNull Function1<? super IIllIlllIlIIllIlIIIlllIIIIIIllllllIIlIIIIlllIIIllllIIIIIIIlIllIllIIIIllIIIlIllIlIIIlI, Unit> param4
   ) {
      boolean guard = IIllIlllIlIIllIlIIIlllIIIIIIllllllIIlIIIIlllIIIllllIIIIIIIlIllIllIIIIllIIIlIllIlIIIlI.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll.c();
      Intrinsics.checkNotNullParameter(param0, "poseStack");
      Intrinsics.checkNotNullParameter(param1, "renderTarget");
      Intrinsics.checkNotNullParameter(param2, "mode");
      Intrinsics.checkNotNullParameter(param3, "camera");
      Intrinsics.checkNotNullParameter(param4, "draw");
      org.lwjgl.opengl.GL11C.glEnable(2848);
      IIllIlllIlIIllIlIIIlllIIIIIIllllllIIlIIIIlllIIIllllIIIIIIIlIllIllIIIIllIIIlIllIlIIIlI env = IIllIlllIlIIllIlIIIlllIIIIIIllllllIIlIIIIlllIIIllllIIIIIIIlIllIllIIIIllIIIlIllIlIIIlI.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.b(param1, param0, param3);
      try {
         switch (lllIIIlIIIlllllIllIIIllllIlIlIIIIllIIlIIIlIlIIlIllIlllIIllIlIlIIlllIIIlIlIIIIIlllllll$llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl[param2.ordinal()]) {
            case 1: {
               IIllIlIllIllllIIllllllIIlIlIIIlllIlIIllIllIllIIlIIIlIlIIIllIIIllllIlIIIIllllIIlIlIlIl previous = env.d();
               env.a(IIllIlIllIllllIIllllllIIlIlIIIlllIlIIllIllIllIIlIIIlIlIIIllIIIllllIlIIIIllllIIlIlIlIl.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII);
               try {
                  param4.invoke(env);
               } finally {
                  InlineMarker.finallyStart(1);
                  env.a(previous);
                  InlineMarker.finallyEnd(1);
               }
               if (!guard) {
                  break;
               }
            }
            case 2: {
               IIllIlIllIllllIIllllllIIlIlIIIlllIlIIllIllIllIIlIIIlIlIIIllIIIllllIlIIIIllllIIlIlIlIl previous = env.d();
               env.a(IIllIlIllIllllIIllllllIIlIlIIIlllIlIIllIllIllIIlIIIlIlIIIllIIIllllIlIIIIllllIIlIlIlIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl);
               try {
                  param4.invoke(env);
               } finally {
                  InlineMarker.finallyStart(1);
                  env.a(previous);
                  InlineMarker.finallyEnd(1);
               }
               if (!guard) {
                  break;
               }
            }
            default:
               throw new NoWhenBranchMatchedException();
         }
      } finally {
         InlineMarker.finallyStart(1);
         env.f();
         org.lwjgl.opengl.GL11C.glDisable(2848);
         InlineMarker.finallyEnd(1);
      }
   }

   public static final void a(
      @NotNull IIllIlllIlIIllIlIIIlllIIIIIIllllllIIlIIIIlllIIIllllIIIIIIIlIllIllIIIIllIIIlIllIlIIIlI var0,
      @NotNull Function1<? super IIllIlllIlIIllIlIIIlllIIIIIIllllllIIlIIIIlllIIIllllIIIIIIIlIllIllIIIIllIIIlIllIlIIIlI, Unit> var1
   ) {
      short var10001 = 29416;
      short var10002 = 26561;
      Intrinsics.checkNotNullParameter(var0, "<this>");
      var10001 = 29424;
      var10002 = 953;
      Intrinsics.checkNotNullParameter(var1, "draw");
      boolean var2 = false;
      PoseStack var3 = var0.b();
      boolean var4 = false;
      var3.pushPose();

      try {
         boolean var6 = false;
         Vec3 var10000 = var0.c().position();
         var10002 = 29433;
         short var10003 = -9046;
         Intrinsics.checkNotNullExpressionValue(var10000, "position(...)");
         Vec3 var7 = var10000;
         var3.translate(-var7.x, -var7.y, -var7.z);
         var1.invoke(var0);
      } finally {
         InlineMarker.finallyStart(1);
         var3.popPose();
         InlineMarker.finallyEnd(1);
      }
   }

   public static final void a(
      @NotNull IIllIlllIlIIllIlIIIlllIIIIIIllllllIIlIIIIlllIIIllllIIIIIIIlIllIllIIIIllIIIlIllIlIIIlI var0,
      @NotNull Vec3 var1,
      @NotNull Function1<? super IIllIlllIlIIllIlIIIlllIIIIIIllllllIIlIIIIlllIIIllllIIIIIIIlIllIllIIIIllIIIlIllIlIIIlI, Unit> var2
   ) {
      short var10001 = 29420;
      short var10002 = 23549;
      Intrinsics.checkNotNullParameter(var0, "<this>");
      var10001 = 29439;
      var10002 = -29004;
      Intrinsics.checkNotNullParameter(var1, "pos");
      var10001 = 29397;
      var10002 = 4279;
      Intrinsics.checkNotNullParameter(var2, "draw");
      boolean var3 = false;
      PoseStack var4 = var0.b();
      boolean var5 = false;
      var4.pushPose();

      try {
         boolean var7 = false;
         var4.translate(var0.a(var1));
         var2.invoke(var0);
      } finally {
         InlineMarker.finallyStart(1);
         var4.popPose();
         InlineMarker.finallyEnd(1);
      }
   }

   public static final void a(
      @NotNull IIllIlllIlIIllIlIIIlllIIIIIIllllllIIlIIIIlllIIIllllIIIIIIIlIllIllIIIIllIIIlIllIlIIIlI var0,
      @NotNull Vec3i var1,
      @NotNull Function1<? super IIllIlllIlIIllIlIIIlllIIIIIIllllllIIlIIIIlllIIIllllIIIIIIIlIllIllIIIIllIIIlIllIlIIIlI, Unit> var2
   ) {
      short var10001 = 29420;
      short var10002 = 23549;
      Intrinsics.checkNotNullParameter(var0, "<this>");
      var10001 = 29391;
      var10002 = -4237;
      Intrinsics.checkNotNullParameter(var1, "pos");
      var10001 = 29397;
      var10002 = 4279;
      Intrinsics.checkNotNullParameter(var2, "draw");
      boolean var3 = false;
      PoseStack var4 = var0.b();
      boolean var5 = false;
      var4.pushPose();

      try {
         boolean var7 = false;
         var4.translate(var0.a(var1));
         var2.invoke(var0);
      } finally {
         InlineMarker.finallyStart(1);
         var4.popPose();
         InlineMarker.finallyEnd(1);
      }
   }

   public static final void b(
      @NotNull IIllIlllIlIIllIlIIIlllIIIIIIllllllIIlIIIIlllIIIllllIIIIIIIlIllIllIIIIllIIIlIllIlIIIlI param0,
      @NotNull Function1<? super IIllIlllIlIIllIlIIIlllIIIIIIllllllIIlIIIIlllIIIllllIIIIIIIlIllIllIIIIllIIIlIllIlIIIlI, Unit> param1
   ) {
      Intrinsics.checkNotNullParameter(param0, "<this>");
      Intrinsics.checkNotNullParameter(param1, "draw");
      boolean flag = a();
      if (flag) {
         if (a()) {
            org.lwjgl.opengl.GL11C.glDisable(2848);
         }
      }

      try {
         param1.invoke(param0);
      } finally {
         if (flag && a()) {
            org.lwjgl.opengl.GL11C.glEnable(2848);
         }
      }
   }

   public static final void a(
      @NotNull IIllIlllIlIIllIlIIIlllIIIIIIllllllIIlIIIIlllIIIllllIIIIIIIlIllIllIIIIllIIIlIllIlIIIlI var0,
      @NotNull AbstractTexture var1,
      @NotNull RenderPipeline var2,
      @NotNull Map<String, GpuBufferSlice> var3,
      @NotNull Function2<? super VertexConsumer, ? super Pose, Unit> var4
   ) {
      short var10001 = 29420;
      short var10002 = 23549;
      Intrinsics.checkNotNullParameter(var0, "<this>");
      var10001 = 29399;
      var10002 = 6239;
      Intrinsics.checkNotNullParameter(var1, "sampler0");
      var10001 = 29419;
      var10002 = 16580;
      Intrinsics.checkNotNullParameter(var2, "pipeline");
      var10001 = 29390;
      var10002 = -15961;
      Intrinsics.checkNotNullParameter(var3, "uniforms");
      var10001 = 29432;
      var10002 = -24705;
      Intrinsics.checkNotNullParameter(var4, "drawer");
      short var10000 = 29431;
      boolean var5 = false;
      var10001 = 23405;
      IIllIlllIlIIllIlIIIlllIIIIIIllllllIIlIIIIlllIIIllllIIIIIIIlIllIllIIIIllIIIlIllIlIIIlI var6 = var0;
      String var8 = "Sampler0";
      boolean var10 = false;
      Map var15 = MapsKt.mapOf(TuplesKt.to(var8, var1));
      var10 = false;
      VertexConsumer var11 = var0.a(var2, var15, var3);

      try {
         Pose var26 = var6.b().last();
         short var10004 = 29398;
         short var10005 = 26524;
         Intrinsics.checkNotNullExpressionValue(var26, "last(...)");
         var4.invoke(var11, var26);
      } finally {
         InlineMarker.finallyStart(1);
         IIllIlllIlIIllIlIIIlllIIIIIIllllllIIlIIIIlllIIIllllIIIIIIIlIllIllIIIIllIIIlIllIlIIIlI.a(var0, var11, false, 2, null);
         InlineMarker.finallyEnd(1);
      }
   }

   public static final void a(
      @NotNull IIllIlllIlIIllIlIIIlllIIIIIIllllllIIlIIIIlllIIIllllIIIIIIIlIllIllIIIIllIIIlIllIlIIIlI var0,
      @NotNull RenderPipeline var1,
      @NotNull Map<String, ? extends AbstractTexture> var2,
      @NotNull Map<String, GpuBufferSlice> var3,
      @NotNull Function2<? super VertexConsumer, ? super Pose, Unit> var4
   ) {
      short var10001 = 29420;
      short var10002 = 23549;
      Intrinsics.checkNotNullParameter(var0, "<this>");
      var10001 = 29414;
      var10002 = -17539;
      Intrinsics.checkNotNullParameter(var1, "pipeline");
      var10001 = 29376;
      var10002 = 11396;
      Intrinsics.checkNotNullParameter(var2, "textures");
      var10001 = 29430;
      var10002 = -26518;
      Intrinsics.checkNotNullParameter(var3, "uniforms");
      var10001 = 29388;
      var10002 = -30528;
      Intrinsics.checkNotNullParameter(var4, "drawer");
      boolean var5 = false;
      VertexConsumer var6 = var0.a(var1, var2, var3);

      try {
         Pose var18 = var0.b().last();
         short var10004 = 29410;
         short var10005 = -17792;
         Intrinsics.checkNotNullExpressionValue(var18, "last(...)");
         var4.invoke(var6, var18);
      } finally {
         InlineMarker.finallyStart(1);
         IIllIlllIlIIllIlIIIlllIIIIIIllllllIIlIIIIlllIIIllllIIIIIIIlIllIllIIIIllIIIlIllIlIIIlI.a(var0, var6, false, 2, null);
         InlineMarker.finallyEnd(1);
      }
   }

   public static final void a(
      @NotNull IIllIlllIlIIllIlIIIlllIIIIIIllllllIIlIIIIlllIIIllllIIIIIIIlIllIllIIIIllIIIlIllIlIIIlI var0,
      @NotNull lllIlIIIIlllIlIIIIIIIllIIllIllIlllIIlIllIllIllIIlIlIlIIlllIlIIIllIIIlIlIIIIIIllllIIII var1,
      @NotNull lllIlIIIIlllIlIIIIIIIllIIllIllIlllIIlIllIllIllIIlIlIlIIlllIlIIIllIIIlIlIIIIIIllllIIII var2,
      int var3
   ) {
      short var10001 = 29420;
      short var10002 = 23549;
      Intrinsics.checkNotNullParameter(var0, "<this>");
      var10001 = 29425;
      var10002 = -20059;
      Intrinsics.checkNotNullParameter(var1, "p1");
      var10001 = 29413;
      var10002 = 19067;
      Intrinsics.checkNotNullParameter(var2, "p2");
      IIllIlllIlIIllIlIIIlllIIIIIIllllllIIlIIIIlllIIIllllIIIIIIIlIllIllIIIIllIIIlIllIlIIIlI var4 = var0;
      RenderPipeline var5 = IIIlIIIIlIlllllllllIlIIllIIIIIIIIIIIIlllIIIlIllIIIlIllIllIIIllIIIIlllIlIlIIllIIIIlIIl.lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI;
      Map var6 = MapsKt.emptyMap();
      Map var7 = MapsKt.emptyMap();
      boolean var8 = false;
      VertexConsumer var9 = var0.a(var5, var6, var7);

      try {
         Pose var24 = var4.b().last();
         short var10003 = 29410;
         short var10004 = -17792;
         Intrinsics.checkNotNullExpressionValue(var24, "last(...)");
         Pose var10 = var24;
         boolean var12 = false;
         boolean var16 = false;
         VertexConsumer var10000 = var9.addVertex(var10, var1.i(), var1.j(), var1.k());
         var10002 = 29412;
         var10003 = -21263;
         Intrinsics.checkNotNullExpressionValue(var10000, "addVertex(...)");
         var10000.setColor(var3);
         var16 = false;
         var10000 = var9.addVertex(var10, var2.i(), var2.j(), var2.k());
         var10002 = 29412;
         var10003 = -21263;
         Intrinsics.checkNotNullExpressionValue(var10000, "addVertex(...)");
         var10000.setColor(var3);
      } finally {
         IIllIlllIlIIllIlIIIlllIIIIIIllllllIIlIIIIlllIIIllllIIIIIIIlIllIllIIIIllIIIlIllIlIIIlI.a(var0, var9, false, 2, null);
      }
   }

   public static final void a(
      @NotNull IIllIlllIlIIllIlIIIlllIIIIIIllllllIIlIIIIlllIIIllllIIIIIIIlIllIllIIIIllIIIlIllIlIIIlI param0,
      @NotNull Vec3 param1,
      @NotNull Vec3 param2,
      int param3,
      float param4,
      boolean param5
   ) {
      boolean guard = IIllIlllIlIIllIlIIIlllIIIIIIllllllIIlIIIIlllIIIllllIIIIIIIlIllIllIIIIllIIIlIllIlIIIlI.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll.b();
      Intrinsics.checkNotNullParameter(param0, "<this>");
      Intrinsics.checkNotNullParameter(param1, "p1World");
      if (guard) {
         Intrinsics.checkNotNullParameter(param2, "p2World");
         if (IIllIIIIIlIIIllIIllIIIlIIIIIllIIIIIIlllllIIllIIIlllIllIIlIIlIIlllIIIllIlIlllllIIIIlII.lIIlIlIlIllIlIIIlllIllllIllIIlllllIlIlIIlIIlIIlIIlllIlllIIllIIlllIIIIIlIIIIIlIlllllIl.aA()) {
            return;
         }
      }
      var start = IllllIllIllllIlllllIlIlIlllIIIIIllllllIIlllIlIIIlIlIIlIIIlIlllIIIllllllIIlIlllIIIlIIl.a(guard ? param1 : param2, null, 2, null);
      if (start == null || !guard) {
         return;
      }
      var end = IllllIllIllllIlllllIlIlIlllIIIIIllllllIIlllIlIIIlIlIIlIIIlIlllIIIllllllIIlIlllIIIlIIl.a(param2, null, 2, null);
      if (end == null) {
         return;
      }
      float dx = end.x - start.x;
      float dy = end.y - start.y;
      float length = (float)Math.sqrt(dx * dx + dy * dy);
      if (length < 1.0E-6F) {
         return;
      }
      var window = me.octo.client.utils.lIlIIIlIlIllllllIllllIIIIllIlllIIllIlllIlIIllIlllllllIllIIIIlIIIIIIIIllllIIIlllIlIlII.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII.getWindow();
      Intrinsics.checkNotNullExpressionValue(window, "getWindow(...)");
      float width = kotlin.ranges.RangesKt.coerceAtLeast((float)window.getWidth(), 1.0F);
      float height = kotlin.ranges.RangesKt.coerceAtLeast((float)window.getHeight(), 1.0F);
      float scaleX = param4 / width;
      float scaleY = param4 / height;
      float offsetX = -dy / length * scaleX;
      float offsetY = dx / length * scaleY;
      float u1 = param5 ? 0.5F : 0.0F;
      float u2 = param5 ? 0.5F : 1.0F;
      VertexConsumer vertices = param0.a(IIIlIIIIlIlllllllllIlIIllIIIIIIIIIIIIlllIIIlIllIIIlIllIllIIIllIIIIlllIlIlIIllIIIIlIIl.IlIIlllIllIIlIlllIlIIlIIlIIIlllIIIllIlIllllllIlllIIIIIIlIlIIIIllIIlllIIlIlIIIIlllllII, MapsKt.emptyMap(), MapsKt.emptyMap());
      try {
         Intrinsics.checkNotNullExpressionValue(param0.b().last(), "last(...)");
         vertices.addVertex(start.x + offsetX, start.y + offsetY, start.z).setUv(u1, -1.0F).setColor(param3);
         vertices.addVertex(start.x - offsetX, start.y - offsetY, start.z).setUv(u1, 1.0F).setColor(param3);
         vertices.addVertex(end.x - offsetX, end.y - offsetY, end.z).setUv(u2, 1.0F).setColor(param3);
         vertices.addVertex(end.x + offsetX, end.y + offsetY, end.z).setUv(u2, -1.0F).setColor(param3);
      } finally {
         IIllIlllIlIIllIlIIIlllIIIIIIllllllIIlIIIIlllIIIllllIIIIIIIlIllIllIIIIllIIIlIllIlIIIlI.a(param0, vertices, false, 2, null);
      }
   }

   public static final void b(
      @NotNull IIllIlllIlIIllIlIIIlllIIIIIIllllllIIlIIIIlllIIIllllIIIIIIIlIllIllIIIIllIIIlIllIlIIIlI param0,
      @NotNull Vec3 param1,
      @NotNull Vec3 param2,
      int param3,
      float param4,
      boolean param5
   ) {
      boolean guard = IIllIlllIlIIllIlIIIlllIIIIIIllllllIIlIIIIlllIIIllllIIIIIIIlIllIllIIIIllIIIlIllIlIIIlI.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll.c();
      Intrinsics.checkNotNullParameter(param0, "<this>");
      Intrinsics.checkNotNullParameter(param1, "p1World");
      if (!guard) {
         Intrinsics.checkNotNullParameter(param2, "p2World");
         if (IIllIIIIIlIIIllIIllIIIlIIIIIllIIIIIIlllllIIllIIIlllIllIIlIIlIIlllIIIllIlIlllllIIIIlII.lIIlIlIlIllIlIIIlllIllllIllIIlllllIlIlIIlIIlIIlIIlllIlllIIllIIlllIIIIIlIIIIIlIlllllIl.aA()) {
            return;
         }
      }
      var projected = IllllIllIllllIlllllIlIlIlllIIIIIllllllIIlllIlIIIlIlIIlIIIlIlllIIIllllllIIlIlllIIIlIIl.a(guard ? param2 : param1, param2, null, 4, null);
      if (projected == null) {
         return;
      }
      var start = projected.getFirst();
      var end = projected.getSecond();
      float dx = end.x - start.x;
      float dy = end.y - start.y;
      float length = (float)Math.sqrt(dx * dx + dy * dy);
      if (length < 1.0E-6F) {
         return;
      }
      var window = me.octo.client.utils.lIlIIIlIlIllllllIllllIIIIllIlllIIllIlllIlIIllIlllllllIllIIIIlIIIIIIIIllllIIIlllIlIlII.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII.getWindow();
      Intrinsics.checkNotNullExpressionValue(window, "getWindow(...)");
      float width = kotlin.ranges.RangesKt.coerceAtLeast((float)window.getWidth(), 1.0F);
      float height = kotlin.ranges.RangesKt.coerceAtLeast((float)window.getHeight(), 1.0F);
      float scaleX = param4 / width;
      float scaleY = param4 / height;
      float offsetX = -dy / length * scaleX;
      float offsetY = dx / length * scaleY;
      float u1 = param5 ? 0.5F : 0.0F;
      float u2 = param5 ? 0.5F : 1.0F;
      VertexConsumer vertices = param0.a(IIIlIIIIlIlllllllllIlIIllIIIIIIIIIIIIlllIIIlIllIIIlIllIllIIIllIIIIlllIlIlIIllIIIIlIIl.IlIIlllIllIIlIlllIlIIlIIlIIIlllIIIllIlIllllllIlllIIIIIIlIlIIIIllIIlllIIlIlIIIIlllllII, MapsKt.emptyMap(), MapsKt.emptyMap());
      try {
         Intrinsics.checkNotNullExpressionValue(param0.b().last(), "last(...)");
         vertices.addVertex(start.x + offsetX, start.y + offsetY, start.z).setUv(u1, -1.0F).setColor(param3);
         vertices.addVertex(start.x - offsetX, start.y - offsetY, start.z).setUv(u1, 1.0F).setColor(param3);
         vertices.addVertex(end.x - offsetX, end.y - offsetY, end.z).setUv(u2, 1.0F).setColor(param3);
         vertices.addVertex(end.x + offsetX, end.y + offsetY, end.z).setUv(u2, -1.0F).setColor(param3);
      } finally {
         IIllIlllIlIIllIlIIIlllIIIIIIllllllIIlIIIIlllIIIllllIIIIIIIlIllIllIIIIllIIIlIllIlIIIlI.a(param0, vertices, false, 2, null);
      }
   }

   public static final void a(
      @NotNull IIllIlllIlIIllIlIIIlllIIIIIIllllllIIlIIIIlllIIIllllIIIIIIIlIllIllIIIIllIIIlIllIlIIIlI param0,
      float param1,
      float param2,
      float param3,
      @NotNull Vec3 param4,
      int param5,
      float param6
   ) {
      boolean guard = IIllIlllIlIIllIlIIIlllIIIIIIllllllIIlIIIIlllIIIllllIIIIIIIlIllIllIIIIllIIIlIllIlIIIlI.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll.c();
      Intrinsics.checkNotNullParameter(param0, "<this>");
      Intrinsics.checkNotNullParameter(param4, "endWorld");
      if (guard) {
         return;
      }
      var end = IllllIllIllllIlllllIlIlIlllIIIIIllllllIIlllIlIIIlIlIIlIIIlIlllIIIllllllIIlIlllIIIlIIl.a(param4, null, 2, null);
      if (end == null) {
         return;
      }
      float dx = end.x - param1;
      float dy = end.y - param2;
      float length = (float)Math.sqrt(dx * dx + dy * dy);
      if (length < 1.0E-6F) {
         return;
      }
      var window = me.octo.client.utils.lIlIIIlIlIllllllIllllIIIIllIlllIIllIlllIlIIllIlllllllIllIIIIlIIIIIIIIllllIIIlllIlIlII.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII.getWindow();
      Intrinsics.checkNotNullExpressionValue(window, "getWindow(...)");
      float width = kotlin.ranges.RangesKt.coerceAtLeast((float)window.getWidth(), 1.0F);
      float height = kotlin.ranges.RangesKt.coerceAtLeast((float)window.getHeight(), 1.0F);
      float scaleX = param6 / width;
      float scaleY = param6 / height;
      float offsetX = -dy / length * scaleX;
      float offsetY = dx / length * scaleY;
      VertexConsumer vertices = param0.a(IIIlIIIIlIlllllllllIlIIllIIIIIIIIIIIIlllIIIlIllIIIlIllIllIIIllIIIIlllIlIlIIllIIIIlIIl.IlIIlllIllIIlIlllIlIIlIIlIIIlllIIIllIlIllllllIlllIIIIIIlIlIIIIllIIlllIIlIlIIIIlllllII, MapsKt.emptyMap(), MapsKt.emptyMap());
      try {
         Intrinsics.checkNotNullExpressionValue(param0.b().last(), "last(...)");
         vertices.addVertex(param1 + offsetX, param2 + offsetY, param3).setUv(0.0F, -1.0F).setColor(param5);
         vertices.addVertex(param1 - offsetX, param2 - offsetY, param3).setUv(0.0F, 1.0F).setColor(param5);
         vertices.addVertex(end.x - offsetX, end.y - offsetY, end.z).setUv(1.0F, 1.0F).setColor(param5);
         vertices.addVertex(end.x + offsetX, end.y + offsetY, end.z).setUv(1.0F, -1.0F).setColor(param5);
      } finally {
         IIllIlllIlIIllIlIIIlllIIIIIIllllllIIlIIIIlllIIIllllIIIIIIIlIllIllIIIIllIIIlIllIlIIIlI.a(param0, vertices, false, 2, null);
      }
   }

   public static final void a(
      @NotNull IIllIlllIlIIllIlIIIlllIIIIIIllllllIIlIIIIlllIIIllllIIIIIIIlIllIllIIIIllIIIlIllIlIIIlI param0,
      @NotNull Vec3 param1,
      @NotNull Vec3 param2,
      int param3,
      float param4
   ) {
      Intrinsics.checkNotNullParameter(param0, "<this>");
      boolean guard = IIllIlllIlIIllIlIIIlllIIIIIIllllllIIlIIIIlllIIIllllIIIIIIIlIllIllIIIIllIIIlIllIlIIIlI.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll.c();
      Intrinsics.checkNotNullParameter(param1, "p1World");
      Intrinsics.checkNotNullParameter(param2, "p2World");
      if (guard) {
         return;
      }
      var start = IllllIllIllllIlllllIlIlIlllIIIIIllllllIIlllIlIIIlIlIIlIIIlIlllIIIllllllIIlIlllIIIlIIl.a(param1, null, 2, null);
      if (start == null) {
         return;
      }
      var end = IllllIllIllllIlllllIlIlIlllIIIIIllllllIIlllIlIIIlIlIIlIIIlIlllIIIllllllIIlIlllIIIlIIl.a(param2, null, 2, null);
      if (end == null) {
         return;
      }
      float dx = end.x - start.x;
      float dy = end.y - start.y;
      float length = (float)Math.sqrt(dx * dx + dy * dy);
      if (length < 1.0E-6F) {
         return;
      }
      var window = me.octo.client.utils.lIlIIIlIlIllllllIllllIIIIllIlllIIllIlllIlIIllIlllllllIllIIIIlIIIIIIIIllllIIIlllIlIlII.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII.getWindow();
      Intrinsics.checkNotNullExpressionValue(window, "getWindow(...)");
      float width = kotlin.ranges.RangesKt.coerceAtLeast((float)window.getWidth(), 1.0F);
      float height = kotlin.ranges.RangesKt.coerceAtLeast((float)window.getHeight(), 1.0F);
      float scaleX = param4 / width;
      float scaleY = param4 / height;
      float offsetX = -dy / length * scaleX;
      float offsetY = dx / length * scaleY;
      VertexConsumer vertices = param0.a(IIIlIIIIlIlllllllllIlIIllIIIIIIIIIIIIlllIIIlIllIIIlIllIllIIIllIIIIlllIlIlIIllIIIIlIIl.lIlIIllIIIIIIIIlIllIllIllIIIlIlllIlIlIllIlIIlllIllIIIllllllIlIlIIlIIIllIIIlIIlIIIIlll, MapsKt.emptyMap(), MapsKt.emptyMap());
      try {
         Intrinsics.checkNotNullExpressionValue(param0.b().last(), "last(...)");
         vertices.addVertex(start.x + offsetX, start.y + offsetY, start.z).setColor(param3);
         vertices.addVertex(start.x - offsetX, start.y - offsetY, start.z).setColor(param3);
         vertices.addVertex(end.x - offsetX, end.y - offsetY, end.z).setColor(param3);
         vertices.addVertex(end.x + offsetX, end.y + offsetY, end.z).setColor(param3);
      } finally {
         IIllIlllIlIIllIlIIIlllIIIIIIllllllIIlIIIIlllIIIllllIIIIIIIlIllIllIIIIllIIIlIllIlIIIlI.a(param0, vertices, false, 2, null);
      }
   }

   public static final void a(
      @NotNull IIllIlllIlIIllIlIIIlllIIIIIIllllllIIlIIIIlllIIIllllIIIIIIIlIllIllIIIIllIIIlIllIlIIIlI param0,
      int param1,
      float param2,
      @NotNull lllIlIIIIlllIlIIIIIIIllIIllIllIlllIIlIllIllIllIIlIlIlIIlllIlIIIllIIIlIlIIIIIIllllIIII... param3
   ) {
      Intrinsics.checkNotNullParameter(param0, "<this>");
      boolean guard = IIllIlllIlIIllIlIIIlllIIIIIIllllllIIlIIIIlllIIIllllIIIIIIIlIllIllIIIIllIIIlIllIlIIIlI.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll.c();
      Intrinsics.checkNotNullParameter(param3, "positions");
      if (guard ? param3.length != 0 : param3.length == 0) {
         return;
      }
      if (guard ? (param3.length & 1) == 0 : (param3.length & 1) != 0) {
         throw new IllegalArgumentException("Failed requirement.");
      }
      VertexConsumer vertices = param0.a(IIIlIIIIlIlllllllllIlIIllIIIIIIIIIIIIlllIIIlIllIIIlIllIllIIIllIIIIlllIlIlIIllIIIIlIIl.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl, MapsKt.emptyMap(), MapsKt.emptyMap());
      try {
         Pose pose = param0.b().last();
         Intrinsics.checkNotNullExpressionValue(pose, "last(...)");
         for (int i = 0; i < param3.length; i += 2) {
            lllIlIIIIlllIlIIIIIIIllIIllIllIlllIIlIllIllIllIIlIlIlIIlllIlIIIllIIIlIlIIIIIIllllIIII first = param3[i];
            lllIlIIIIlllIlIIIIIIIllIIllIllIlllIIlIllIllIllIIlIlIlIIlllIlIIIllIIIlIlIIIIIIllllIIII second = param3[i + 1];
            lllIlIIIIlllIlIIIIIIIllIIllIllIlllIIlIllIllIllIIlIlIlIIlllIlIIIllIIIlIlIIIIIIllllIIII normal = first.d(second).n();

            VertexConsumer v = vertices.addVertex(pose, first.i(), first.j(), first.k());
            Intrinsics.checkNotNullExpressionValue(v, "addVertex(...)");
            v = v.setColor(param1);
            Intrinsics.checkNotNullExpressionValue(v, "setColor(...)");
            v = v.setNormal(pose, normal.i(), normal.j(), normal.k());
            Intrinsics.checkNotNullExpressionValue(v, "setNormal(...)");
            v.setLineWidth(param2);

            v = vertices.addVertex(pose, second.i(), second.j(), second.k());
            Intrinsics.checkNotNullExpressionValue(v, "addVertex(...)");
            v = v.setColor(param1);
            Intrinsics.checkNotNullExpressionValue(v, "setColor(...)");
            lllIlIIIIlllIlIIIIIIIllIIllIllIlllIIlIllIllIllIIlIlIlIIlllIlIIIllIIIlIlIIIIIIllllIIII reverse = normal.o();
            v = v.setNormal(pose, reverse.i(), reverse.j(), reverse.k());
            Intrinsics.checkNotNullExpressionValue(v, "setNormal(...)");
            v.setLineWidth(param2);
         }
      } finally {
         IIllIlllIlIIllIlIIIlllIIIIIIllllllIIlIIIIlllIIIllllIIIIIIIlIllIllIIIIllIIIlIllIlIIIlI.a(param0, vertices, false, 2, null);
      }
   }

   public static final void a(
      @NotNull IIllIlllIlIIllIlIIIlllIIIIIIllllllIIlIIIIlllIIIllllIIIIIIIlIllIllIIIIllIIIlIllIlIIIlI var0,
      int var1,
      @NotNull lllIlIIIIlllIlIIIIIIIllIIllIllIlllIIlIllIllIllIIlIlIlIIlllIlIIIllIIIlIlIIIIIIllllIIII... var2
   ) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      boolean var3 = IIllIlllIlIIllIlIIIlllIIIIIIllllllIIlIIIIlllIIIllllIIIIIIIlIllIllIIIIllIIIlIllIlIIIlI.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll.c();
      Intrinsics.checkNotNullParameter(var2, "positions");
      if (var3 ? var2.length != 0 : var2.length == 0) {
         return;
      }
      if (var3 ? (var2.length & 1) == 0 : (var2.length & 1) != 0) {
         Object var5 = "Failed requirement.";
         throw new IllegalArgumentException(var5.toString());
      }
      VertexConsumer var9 = var0.a(IIIlIIIIlIlllllllllIlIIllIIIIIIIIIIIIlllIIIlIllIIIlIllIllIIIllIIIIlllIlIlIIllIIIIlIIl.lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI, MapsKt.emptyMap(), MapsKt.emptyMap());
      try {
         Pose var10 = var0.b().last();
         Intrinsics.checkNotNullExpressionValue(var10, "last(...)");
         for (lllIlIIIIlllIlIIIIIIIllIIllIllIlllIIlIllIllIllIIlIlIlIIlllIlIIIllIIIlIlIIIIIIllllIIII var15 : var2) {
            VertexConsumer var16 = var9.addVertex(var10, var15.i(), var15.j(), var15.k());
            Intrinsics.checkNotNullExpressionValue(var16, "addVertex(...)");
            var16.setColor(var1);
         }
      } finally {
         IIllIlllIlIIllIlIIIlllIIIIIIllllllIIlIIIIlllIIIllllIIIIIIIlIllIllIIIIllIIIlIllIlIIIlI.a(var0, var9, false, 2, null);
      }
   }

   public static final void b(
      @NotNull IIllIlllIlIIllIlIIIlllIIIIIIllllllIIlIIIIlllIIIllllIIIIIIIlIllIllIIIIllIIIlIllIlIIIlI var0,
      int var1,
      @NotNull lllIlIIIIlllIlIIIIIIIllIIllIllIlllIIlIllIllIllIIlIlIlIIlllIlIIIllIIIlIlIIIIIIllllIIII... var2
   ) {
      boolean var3 = IIllIlllIlIIllIlIIIlllIIIIIIllllllIIlIIIIlllIIIllllIIIIIIIlIllIllIIIIllIIIlIllIlIIIlI.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll.b();
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var2, "positions");
      if (var3 ? var2.length == 0 : var2.length != 0) {
         return;
      }
      VertexConsumer var9 = var0.a(IIIlIIIIlIlllllllllIlIIllIIIIIIIIIIIIlllIIIlIllIIIlIllIllIIIllIIIIlllIlIlIIllIIIIlIIl.IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII, MapsKt.emptyMap(), MapsKt.emptyMap());
      try {
         Pose var10 = var0.b().last();
         Intrinsics.checkNotNullExpressionValue(var10, "last(...)");
         for (lllIlIIIIlllIlIIIIIIIllIIllIllIlllIIlIllIllIllIIlIlIlIIlllIlIIIllIIIlIlIIIIIIllllIIII var15 : var2) {
            VertexConsumer var16 = var9.addVertex(var10, var15.i(), var15.j(), var15.k());
            Intrinsics.checkNotNullExpressionValue(var16, "addVertex(...)");
            var16.setColor(var1);
         }
      } finally {
         IIllIlllIlIIllIlIIIlllIIIIIIllllllIIlIIIIlllIIIllllIIIIIIIlIllIllIIIIllIIIlIllIlIIIlI.a(var0, var9, false, 2, null);
      }
   }

   public static final void a(
      @NotNull IIllIlllIlIIllIlIIIlllIIIIIIllllllIIlIIIIlllIIIllllIIIIIIIlIllIllIIIIllIIIlIllIlIIIlI var0,
      @NotNull lllIlIIIIlllIlIIIIIIIllIIllIllIlllIIlIllIllIllIIlIlIlIIlllIlIIIllIIIlIlIIIIIIllllIIII var1,
      @NotNull lllIlIIIIlllIlIIIIIIIllIIllIllIlllIIlIllIllIllIIlIlIlIIlllIlIIIllIIIlIlIIIIIIllllIIII var2,
      @NotNull lllIlIIIIlllIlIIIIIIIllIIllIllIlllIIlIllIllIllIIlIlIlIIlllIlIIIllIIIlIlIIIIIIllllIIII var3,
      int var4
   ) {
      short var10001 = 29420;
      short var10002 = 23549;
      Intrinsics.checkNotNullParameter(var0, "<this>");
      var10001 = 29421;
      var10002 = 29843;
      Intrinsics.checkNotNullParameter(var1, "p1");
      var10001 = 29404;
      var10002 = 4225;
      Intrinsics.checkNotNullParameter(var2, "p2");
      var10001 = 29385;
      var10002 = -22756;
      Intrinsics.checkNotNullParameter(var3, "p3");
      IIllIlllIlIIllIlIIIlllIIIIIIllllllIIlIIIIlllIIIllllIIIIIIIlIllIllIIIIllIIIlIllIlIIIlI var5 = var0;
      RenderPipeline var6 = IIIlIIIIlIlllllllllIlIIllIIIIIIIIIIIIlllIIIlIllIIIlIllIllIIIllIIIIlllIlIlIIllIIIIlIIl.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI;
      Map var7 = MapsKt.emptyMap();
      Map var8 = MapsKt.emptyMap();
      boolean var9 = false;
      VertexConsumer var10 = var0.a(var6, var7, var8);

      try {
         Pose var28 = var5.b().last();
         short var10003 = 29410;
         short var10004 = -17792;
         Intrinsics.checkNotNullExpressionValue(var28, "last(...)");
         Pose var11 = var28;
         boolean var13 = false;
         boolean var17 = false;
         VertexConsumer var10000 = var10.addVertex(var11, var1.i(), var1.j(), var1.k());
         var10002 = 29412;
         var10003 = -21263;
         Intrinsics.checkNotNullExpressionValue(var10000, "addVertex(...)");
         var10000.setColor(var4);
         var17 = false;
         var10000 = var10.addVertex(var11, var2.i(), var2.j(), var2.k());
         var10002 = 29412;
         var10003 = -21263;
         Intrinsics.checkNotNullExpressionValue(var10000, "addVertex(...)");
         var10000.setColor(var4);
         var17 = false;
         var10000 = var10.addVertex(var11, var3.i(), var3.j(), var3.k());
         var10002 = 29412;
         var10003 = -21263;
         Intrinsics.checkNotNullExpressionValue(var10000, "addVertex(...)");
         var10000.setColor(var4);
      } finally {
         IIllIlllIlIIllIlIIIlllIIIIIIllllllIIlIIIIlllIIIllllIIIIIIIlIllIllIIIIllIIIlIllIlIIIlI.a(var0, var10, false, 2, null);
      }
   }

   public static final void a(
      @NotNull IIllIlllIlIIllIlIIIlllIIIIIIllllllIIlIIIIlllIIIllllIIIIIIIlIllIllIIIIllIIIlIllIlIIIlI param0,
      @NotNull AABB param1,
      @Nullable llllllIllIlllIllIllllIIllIlllIIIlIIIlllIIllIIIIllIIlllIIlIlIllIllIIIlIllIIIIllIIlIIll param2,
      @Nullable llllllIllIlllIllIllllIIllIlllIIIlIIIlllIIllIIIIllIIlllIIlIlIllIllIIIlIllIIIIllIIlIIll param3,
      int param4,
      int param5
   ) {
      boolean guard = IIllIlllIlIIllIlIIIlllIIIIIIllllllIIlIIIIlllIIIllllIIIIIIIlIllIllIIIIllIIIlIllIlIIIlI.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll.c();
      Intrinsics.checkNotNullParameter(param0, "<this>");
      Intrinsics.checkNotNullParameter(param1, "box");
      String var8 = llIIlIllIllllIIIIlllIlIllIlIIIlllIllIlllIIlIIllIlIllIlIIllIIlIIIIlIIlIlIllllIIIIIlIll.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl.a();
      GpuBufferSlice var9 = IIllIllIllIlIIlIIIIlllIIIlIIIIIlllIIIllIlIIIllllIIIllllIIlIlIlIIlIIIllIIllIIllIIIIIIl.d();
      Map<String, GpuBufferSlice> var7 = MapsKt.mapOf(TuplesKt.to(var8, var9));
      if (!guard && param2 != null && !param2.m()) {
         VertexConsumer var13 = param0.a(IIIlIIIIlIlllllllllIlIIllIIIIIIIIIIIIlllIIIlIllIIIlIllIllIIIllIIIIlllIlIlIIllIIIIlIIl.b(true), MapsKt.emptyMap(), var7);
         try {
            Pose var14 = param0.b().last();
            Intrinsics.checkNotNullExpressionValue(var14, "last(...)");
            Matrix4f matrix = var14.pose();
            Intrinsics.checkNotNullExpressionValue(matrix, "pose(...)");
            lIllIlIIIIIIIIlllIIIIlIIIlIlIlIlIlIIIlIIlIIlllIllIIIIlllIIlIIIIlIlllIIIlIIllllIlllllI.b(var13, (Matrix4fc)matrix, param1, param2, param4);
         } finally {
            IIllIlllIlIIllIlIIIlllIIIIIIllllllIIlIIIIlllIIIllllIIIIIIIlIllIllIIIIllIIIlIllIlIIIlI.a(param0, var13, false, 2, null);
         }
      }
      if (guard ? param2.m() : param3 == null || param3.m()) {
         return;
      }

      VertexConsumer var13 = param0.a(IIIlIIIIlIlllllllllIlIIllIIIIIIIIIIIIlllIIIlIllIIIlIllIllIIIllIIIIlllIlIlIIllIIIIlIIl.a(true), MapsKt.emptyMap(), var7);
      try {
         Pose var14 = param0.b().last();
         Intrinsics.checkNotNullExpressionValue(var14, "last(...)");
         Matrix4f matrix = var14.pose();
         Intrinsics.checkNotNullExpressionValue(matrix, "pose(...)");
         lIllIlIIIIIIIIlllIIIIlIIIlIlIlIlIlIIIlIIlIIlllIllIIIIlllIIlIIIIlIlllIIIlIIllllIlllllI.a(var13, (Matrix4fc)matrix, param1, param3, param5);
      } finally {
         IIllIlllIlIIllIlIIIlllIIIIIIllllllIIlIIIIlllIIIllllIIIIIIIlIllIllIIIIllIIIlIllIlIIIlI.a(param0, var13, false, 2, null);
      }
   }

   public static final void a(
      @NotNull IIllIlllIlIIllIlIIIlllIIIIIIllllllIIlIIIIlllIIIllllIIIIIIIlIllIllIIIIllIIIlIllIlIIIlI param0,
      @NotNull AABB param1,
      @Nullable llllllIllIlllIllIllllIIllIlllIIIlIIIlllIIllIIIIllIIlllIIlIlIllIllIIIlIllIIIIllIIlIIll param2,
      @Nullable llllllIllIlllIllIllllIIllIlllIIIlIIIlllIIllIIIIllIIlllIIlIlIllIllIIIlIllIIIIllIIlIIll param3,
      int param4,
      int param5,
      float param6
   ) {
      boolean guard = IIllIlllIlIIllIlIIIlllIIIIIIllllllIIlIIIIlllIIIllllIIIIIIIlIllIllIIIIllIIIlIllIlIIIlI.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll.b();
      Intrinsics.checkNotNullParameter(param0, "<this>");
      Intrinsics.checkNotNullParameter(param1, "box");
      if (guard && param2 != null && !param2.m()) {
         VertexConsumer vertices = param0.a(IIIlIIIIlIlllllllllIlIIllIIIIIIIIIIIIlllIIIlIllIIIlIllIllIIIllIIIIlllIlIlIIllIIIIlIIl.IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll, MapsKt.emptyMap(), MapsKt.emptyMap());
         try {
            Pose pose = param0.b().last();
            Intrinsics.checkNotNullExpressionValue(pose, "last(...)");
            Matrix4f matrix = pose.pose();
            Intrinsics.checkNotNullExpressionValue(matrix, "pose(...)");
            lIllIlIIIIIIIIlllIIIIlIIIlIlIlIlIlIIIlIIlIIlllIllIIIIlllIIlIIIIlIlllIIIlIIllllIlllllI.b(vertices, (Matrix4fc)matrix, param1, param2, param4);
         } finally {
            IIllIlllIlIIllIlIIIlllIIIIIIllllllIIlIIIIlllIIIllllIIIIIIIlIllIllIIIIllIIIlIllIlIIIlI.a(param0, vertices, false, 2, null);
         }
      }

      boolean wide;
      if (guard) {
         if (param3 == null || param3.m()) {
            return;
         }
         wide = param6 > 1.01F;
      } else {
         wide = param2.m();
      }
      if (wide) {
         VertexConsumer vertices = param0.a(IIIlIIIIlIlllllllllIlIIllIIIIIIIIIIIIlllIIIlIllIIIlIllIllIIIllIIIIlllIlIlIIllIIIIlIIl.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl, MapsKt.emptyMap(), MapsKt.emptyMap());
         try {
            Pose pose = param0.b().last();
            Intrinsics.checkNotNullExpressionValue(pose, "last(...)");
            lIllIlIIIIIIIIlllIIIIlIIIlIlIlIlIlIIIlIIlIIlllIllIIIIlllIIlIIIIlIlllIIIlIIllllIlllllI.a(vertices, pose, param1, param3, param6);
         } finally {
            IIllIlllIlIIllIlIIIlllIIIIIIllllllIIlIIIIlllIIIllllIIIIIIIlIllIllIIIIllIIIlIllIlIIIlI.a(param0, vertices, false, 2, null);
         }
         if (guard) {
            return;
         }
      }
      VertexConsumer vertices = param0.a(IIIlIIIIlIlllllllllIlIIllIIIIIIIIIIIIlllIIIlIllIIIlIllIllIIIllIIIIlllIlIlIIllIIIIlIIl.lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI, MapsKt.emptyMap(), MapsKt.emptyMap());
      try {
         Pose pose = param0.b().last();
         Intrinsics.checkNotNullExpressionValue(pose, "last(...)");
         Matrix4f matrix = pose.pose();
         Intrinsics.checkNotNullExpressionValue(matrix, "pose(...)");
         lIllIlIIIIIIIIlllIIIIlIIIlIlIlIlIlIIIlIIlIIlllIllIIIIlllIIlIIIIlIlllIIIlIIllllIlllllI.a(vertices, (Matrix4fc)matrix, param1, param3, param5);
      } finally {
         IIllIlllIlIIllIlIIIlllIIIIIIllllllIIlIIIIlllIIIllllIIIIIIIlIllIllIIIIllIIIlIllIlIIIlI.a(param0, vertices, false, 2, null);
      }
   }

   public static final void a(
      @NotNull IIllIlllIlIIllIlIIIlllIIIIIIllllllIIlIIIIlllIIIllllIIIIIIIlIllIllIIIIllIIIlIllIlIIIlI var0,
      @NotNull AABB var1,
      @NotNull Direction var2,
      @Nullable llllllIllIlllIllIllllIIllIlllIIIlIIIlllIIllIIIIllIIlllIIlIlIllIllIIIlIllIIIIllIIlIIll var3,
      @Nullable llllllIllIlllIllIllllIIllIlllIIIlIIIlllIIllIIIIllIIlllIIlIlIllIllIIIlIllIIIIllIIlIIll var4
   ) {
      short var10001 = 29420;
      short var10002 = 23549;
      Intrinsics.checkNotNullParameter(var0, "<this>");
      var10001 = 29389;
      var10002 = -25773;
      Intrinsics.checkNotNullParameter(var1, "box");
      var10001 = 29382;
      var10002 = 14188;
      Intrinsics.checkNotNullParameter(var2, "side");
      a(
         var0,
         var1,
         var3,
         var4,
         lIIlllIlIlllllIlIIlIllIlIllIIlllIlIllIllIIIllllllIIIlIlllIlIllIllIllllIllIlIlIlIlIIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl
            .a(var2),
         lIIlllIlIlllllIlIIlIllIlIllIIlllIlIllIllIIIllllllIIIlIlllIlIllIllIllllIllIlIlIlIlIIIl.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII
            .a(var2),
         0.0F);
   }

   public static final void a(
      @NotNull IIllIlllIlIIllIlIIIlllIIIIIIllllllIIlIIIIlllIIIllllIIIIIIIlIllIllIIIIllIIIlIllIlIIIlI var0,
      @NotNull AABB var1,
      @NotNull Iterable<? extends Direction> var2,
      @Nullable llllllIllIlllIllIllllIIllIlllIIIlIIIlllIIllIIIIllIIlllIIlIlIllIllIIIlIllIIIIllIIlIIll var3,
      @Nullable llllllIllIlllIllIllllIIllIlllIIIlIIIlllIIllIIIIllIIlllIIlIlIllIllIIIlIllIIIIllIIlIIll var4
   ) {
      short var10001 = 29420;
      short var10002 = 23549;
      Intrinsics.checkNotNullParameter(var0, "<this>");
      var10001 = 29389;
      var10002 = -25773;
      Intrinsics.checkNotNullParameter(var1, "box");
      var10001 = 29379;
      var10002 = -13065;
      Intrinsics.checkNotNullParameter(var2, "sides");
      a(
         var0,
         var1,
         var3,
         var4,
         lIIlllIlIlllllIlIIlIllIlIllIIlllIlIllIllIIIllllllIIIlIlllIlIllIllIllllIllIlIlIlIlIIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl
            .a(var2),
         lIIlllIlIlllllIlIIlIllIlIllIIlllIlIllIllIIIllllllIIIlIlllIlIllIllIllllIllIlIlIlIlIIIl.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII
            .a(var2),
         0.0F);
   }

   public static final void a(
      @NotNull IIllIlllIlIIllIlIIIlllIIIIIIllllllIIlIIIIlllIIIllllIIIIIIIlIllIllIIIIllIIIlIllIlIIIlI var0,
      double var1,
      @NotNull llllllIllIlllIllIllllIIllIlllIIIlIIIlllIIllIIIIllIIlllIIlIlIllIllIIIlIllIIIIllIIlIIll var3,
      @NotNull llllllIllIlllIllIllllIIllIlllIIIlIIIlllIIllIIIIllIIlllIIlIlIllIllIIIlIllIIIIllIIlIIll var4,
      @NotNull AABB var5
   ) {
      short var10001 = 29420;
      short var10002 = 23549;
      Intrinsics.checkNotNullParameter(var0, "<this>");
      int var10000 = ((IIllIlllIlIIllIlIIIlllIIIIIIllllllIIlIIIIlllIIIllllIIIIIIIlIllIllIIIIllIIIlIllIlIIIlI.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll.b()) ? 1 : 0);
      var10002 = 29436;
      short var10003 = 10336;
      Intrinsics.checkNotNullParameter(var3, "baseColor");
      var10002 = 29394;
      var10003 = 29598;
      Intrinsics.checkNotNullParameter(var4, "topColor");
      var10002 = 29393;
      var10003 = 9331;
      Intrinsics.checkNotNullParameter(var5, "box");
      boolean var6 = (var10000 != 0);

      label54: {
         label53: {
            try {
               double var304;
               var10000 = (var304 = var1 - 0.0) == 0.0 ? 0 : (var304 < 0.0 ? -1 : 1);
               if (!var6) {
                  break label54;
               }

               if ((var10000 == 0)) {
                  break label53;
               }
            } catch (NoWhenBranchMatchedException var39) {
               throw (RuntimeException)a(var39);
            }

            var10000 = 0;
            break label54;
         }

         var10000 = 1;
      }

      if ((var10000 == 0)) {
         IIllIlllIlIIllIlIIIlllIIIIIIllllllIIlIIIIlllIIIllllIIIIIIIlIllIllIIIIllIIIlIllIlIIIlI var7 = var0;
         RenderPipeline var8 = IIIlIIIIlIlllllllllIlIIllIIIIIIIIIIIIlllIIIlIllIIIlIllIllIIIllIIIIlllIlIlIIllIIIIlIIl.IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll;
         Map var9 = MapsKt.emptyMap();
         Map var10 = MapsKt.emptyMap();
         boolean var11 = false;
         VertexConsumer var12 = var0.a(var8, var9, var10);

         try {
            Pose var185 = var7.b().last();
            var10003 = 29410;
            short var10004 = -17792;
            Intrinsics.checkNotNullExpressionValue(var185, "last(...)");
            Pose var13 = var185;
            boolean var15 = false;
            double var18 = var5.minX;
            double var20 = 0.0;
            double var22 = var5.minZ;
            boolean var24 = false;
            Matrix4f var153 = var13.pose();
            var10002 = 29427;
            var10003 = -27279;
            Intrinsics.checkNotNullExpressionValue(var153, "pose(...)");
            Matrix4fc var26 = (Matrix4fc)var153;
            boolean var33 = false;
            VertexConsumer var154 = var12.addVertex(var26, (float)var18, (float)var20, (float)var22);
            var10002 = 29412;
            var10003 = -21263;
            Intrinsics.checkNotNullExpressionValue(var154, "addVertex(...)");
            VertexConsumer var16 = var154;
            boolean var34 = false;
            VertexConsumer var186 = var16.setColor(var3.h());
            var10002 = 29409;
            var10003 = -30893;
            Intrinsics.checkNotNullExpressionValue(var186, "setColor(...)");
            var18 = var5.minX;
            var22 = var5.minZ;
            var24 = false;
            Matrix4f var155 = var13.pose();
            var10002 = 29423;
            var10003 = 19461;
            Intrinsics.checkNotNullExpressionValue(var155, "pose(...)");
            var26 = (Matrix4fc)var155;
            var33 = false;
            VertexConsumer var156 = var12.addVertex(var26, (float)var18, (float)var1, (float)var22);
            var10002 = 29412;
            var10003 = -21263;
            Intrinsics.checkNotNullExpressionValue(var156, "addVertex(...)");
            var16 = var156;
            var34 = false;
            VertexConsumer var187 = var16.setColor(var4.h());
            var10002 = 29380;
            var10003 = 21120;
            Intrinsics.checkNotNullExpressionValue(var187, "setColor(...)");
            var18 = var5.maxX;
            var22 = var5.minZ;
            var24 = false;
            Matrix4f var157 = var13.pose();
            var10002 = 29423;
            var10003 = 19461;
            Intrinsics.checkNotNullExpressionValue(var157, "pose(...)");
            var26 = (Matrix4fc)var157;
            var33 = false;
            VertexConsumer var158 = var12.addVertex(var26, (float)var18, (float)var1, (float)var22);
            var10002 = 29412;
            var10003 = -21263;
            Intrinsics.checkNotNullExpressionValue(var158, "addVertex(...)");
            var16 = var158;
            var34 = false;
            VertexConsumer var188 = var16.setColor(var4.h());
            var10002 = 29380;
            var10003 = 21120;
            Intrinsics.checkNotNullExpressionValue(var188, "setColor(...)");
            var18 = var5.maxX;
            var20 = 0.0;
            var22 = var5.minZ;
            var24 = false;
            Matrix4f var159 = var13.pose();
            var10002 = 29423;
            var10003 = 19461;
            Intrinsics.checkNotNullExpressionValue(var159, "pose(...)");
            var26 = (Matrix4fc)var159;
            var33 = false;
            VertexConsumer var160 = var12.addVertex(var26, (float)var18, (float)var20, (float)var22);
            var10002 = 29412;
            var10003 = -21263;
            Intrinsics.checkNotNullExpressionValue(var160, "addVertex(...)");
            var16 = var160;
            var34 = false;
            VertexConsumer var189 = var16.setColor(var3.h());
            var10002 = 29380;
            var10003 = 21120;
            Intrinsics.checkNotNullExpressionValue(var189, "setColor(...)");
            var18 = var5.maxX;
            var20 = 0.0;
            var22 = var5.minZ;
            var24 = false;
            Matrix4f var161 = var13.pose();
            var10002 = 29423;
            var10003 = 19461;
            Intrinsics.checkNotNullExpressionValue(var161, "pose(...)");
            var26 = (Matrix4fc)var161;
            var33 = false;
            VertexConsumer var162 = var12.addVertex(var26, (float)var18, (float)var20, (float)var22);
            var10002 = 29412;
            var10003 = -21263;
            Intrinsics.checkNotNullExpressionValue(var162, "addVertex(...)");
            var16 = var162;
            var34 = false;
            VertexConsumer var190 = var16.setColor(var3.h());
            var10002 = 29380;
            var10003 = 21120;
            Intrinsics.checkNotNullExpressionValue(var190, "setColor(...)");
            var18 = var5.maxX;
            var22 = var5.minZ;
            var24 = false;
            Matrix4f var163 = var13.pose();
            var10002 = 29423;
            var10003 = 19461;
            Intrinsics.checkNotNullExpressionValue(var163, "pose(...)");
            var26 = (Matrix4fc)var163;
            var33 = false;
            VertexConsumer var164 = var12.addVertex(var26, (float)var18, (float)var1, (float)var22);
            var10002 = 29412;
            var10003 = -21263;
            Intrinsics.checkNotNullExpressionValue(var164, "addVertex(...)");
            var16 = var164;
            var34 = false;
            VertexConsumer var191 = var16.setColor(var4.h());
            var10002 = 29380;
            var10003 = 21120;
            Intrinsics.checkNotNullExpressionValue(var191, "setColor(...)");
            var18 = var5.maxX;
            var22 = var5.maxZ;
            var24 = false;
            Matrix4f var165 = var13.pose();
            var10002 = 29423;
            var10003 = 19461;
            Intrinsics.checkNotNullExpressionValue(var165, "pose(...)");
            var26 = (Matrix4fc)var165;
            var33 = false;
            VertexConsumer var166 = var12.addVertex(var26, (float)var18, (float)var1, (float)var22);
            var10002 = 29412;
            var10003 = -21263;
            Intrinsics.checkNotNullExpressionValue(var166, "addVertex(...)");
            var16 = var166;
            var34 = false;
            VertexConsumer var192 = var16.setColor(var4.h());
            var10002 = 29380;
            var10003 = 21120;
            Intrinsics.checkNotNullExpressionValue(var192, "setColor(...)");
            var18 = var5.maxX;
            var20 = 0.0;
            var22 = var5.maxZ;
            var24 = false;
            Matrix4f var167 = var13.pose();
            var10002 = 29423;
            var10003 = 19461;
            Intrinsics.checkNotNullExpressionValue(var167, "pose(...)");
            var26 = (Matrix4fc)var167;
            var33 = false;
            VertexConsumer var168 = var12.addVertex(var26, (float)var18, (float)var20, (float)var22);
            var10002 = 29412;
            var10003 = -21263;
            Intrinsics.checkNotNullExpressionValue(var168, "addVertex(...)");
            var16 = var168;
            var34 = false;
            VertexConsumer var193 = var16.setColor(var3.h());
            var10002 = 29380;
            var10003 = 21120;
            Intrinsics.checkNotNullExpressionValue(var193, "setColor(...)");
            var18 = var5.maxX;
            var20 = 0.0;
            var22 = var5.maxZ;
            var24 = false;
            Matrix4f var169 = var13.pose();
            var10002 = 29423;
            var10003 = 19461;
            Intrinsics.checkNotNullExpressionValue(var169, "pose(...)");
            var26 = (Matrix4fc)var169;
            var33 = false;
            VertexConsumer var170 = var12.addVertex(var26, (float)var18, (float)var20, (float)var22);
            var10002 = 29412;
            var10003 = -21263;
            Intrinsics.checkNotNullExpressionValue(var170, "addVertex(...)");
            var16 = var170;
            var34 = false;
            VertexConsumer var194 = var16.setColor(var3.h());
            var10002 = 29380;
            var10003 = 21120;
            Intrinsics.checkNotNullExpressionValue(var194, "setColor(...)");
            var18 = var5.maxX;
            var22 = var5.maxZ;
            var24 = false;
            Matrix4f var171 = var13.pose();
            var10002 = 29423;
            var10003 = 19461;
            Intrinsics.checkNotNullExpressionValue(var171, "pose(...)");
            var26 = (Matrix4fc)var171;
            var33 = false;
            VertexConsumer var172 = var12.addVertex(var26, (float)var18, (float)var1, (float)var22);
            var10002 = 29412;
            var10003 = -21263;
            Intrinsics.checkNotNullExpressionValue(var172, "addVertex(...)");
            var16 = var172;
            var34 = false;
            VertexConsumer var195 = var16.setColor(var4.h());
            var10002 = 29380;
            var10003 = 21120;
            Intrinsics.checkNotNullExpressionValue(var195, "setColor(...)");
            var18 = var5.minX;
            var22 = var5.maxZ;
            var24 = false;
            Matrix4f var173 = var13.pose();
            var10002 = 29423;
            var10003 = 19461;
            Intrinsics.checkNotNullExpressionValue(var173, "pose(...)");
            var26 = (Matrix4fc)var173;
            var33 = false;
            VertexConsumer var174 = var12.addVertex(var26, (float)var18, (float)var1, (float)var22);
            var10002 = 29412;
            var10003 = -21263;
            Intrinsics.checkNotNullExpressionValue(var174, "addVertex(...)");
            var16 = var174;
            var34 = false;
            VertexConsumer var196 = var16.setColor(var4.h());
            var10002 = 29380;
            var10003 = 21120;
            Intrinsics.checkNotNullExpressionValue(var196, "setColor(...)");
            var18 = var5.minX;
            var20 = 0.0;
            var22 = var5.maxZ;
            var24 = false;
            Matrix4f var175 = var13.pose();
            var10002 = 29423;
            var10003 = 19461;
            Intrinsics.checkNotNullExpressionValue(var175, "pose(...)");
            var26 = (Matrix4fc)var175;
            var33 = false;
            VertexConsumer var176 = var12.addVertex(var26, (float)var18, (float)var20, (float)var22);
            var10002 = 29412;
            var10003 = -21263;
            Intrinsics.checkNotNullExpressionValue(var176, "addVertex(...)");
            var16 = var176;
            var34 = false;
            VertexConsumer var197 = var16.setColor(var3.h());
            var10002 = 29380;
            var10003 = 21120;
            Intrinsics.checkNotNullExpressionValue(var197, "setColor(...)");
            var18 = var5.minX;
            var20 = 0.0;
            var22 = var5.maxZ;
            var24 = false;
            Matrix4f var177 = var13.pose();
            var10002 = 29423;
            var10003 = 19461;
            Intrinsics.checkNotNullExpressionValue(var177, "pose(...)");
            var26 = (Matrix4fc)var177;
            var33 = false;
            VertexConsumer var178 = var12.addVertex(var26, (float)var18, (float)var20, (float)var22);
            var10002 = 29412;
            var10003 = -21263;
            Intrinsics.checkNotNullExpressionValue(var178, "addVertex(...)");
            var16 = var178;
            var34 = false;
            VertexConsumer var198 = var16.setColor(var3.h());
            var10002 = 29380;
            var10003 = 21120;
            Intrinsics.checkNotNullExpressionValue(var198, "setColor(...)");
            var18 = var5.minX;
            var22 = var5.maxZ;
            var24 = false;
            Matrix4f var179 = var13.pose();
            var10002 = 29423;
            var10003 = 19461;
            Intrinsics.checkNotNullExpressionValue(var179, "pose(...)");
            var26 = (Matrix4fc)var179;
            var33 = false;
            VertexConsumer var180 = var12.addVertex(var26, (float)var18, (float)var1, (float)var22);
            var10002 = 29412;
            var10003 = -21263;
            Intrinsics.checkNotNullExpressionValue(var180, "addVertex(...)");
            var16 = var180;
            var34 = false;
            VertexConsumer var199 = var16.setColor(var4.h());
            var10002 = 29380;
            var10003 = 21120;
            Intrinsics.checkNotNullExpressionValue(var199, "setColor(...)");
            var18 = var5.minX;
            var22 = var5.minZ;
            var24 = false;
            Matrix4f var181 = var13.pose();
            var10002 = 29423;
            var10003 = 19461;
            Intrinsics.checkNotNullExpressionValue(var181, "pose(...)");
            var26 = (Matrix4fc)var181;
            var33 = false;
            VertexConsumer var182 = var12.addVertex(var26, (float)var18, (float)var1, (float)var22);
            var10002 = 29412;
            var10003 = -21263;
            Intrinsics.checkNotNullExpressionValue(var182, "addVertex(...)");
            var16 = var182;
            var34 = false;
            VertexConsumer var200 = var16.setColor(var4.h());
            var10002 = 29380;
            var10003 = 21120;
            Intrinsics.checkNotNullExpressionValue(var200, "setColor(...)");
            var18 = var5.minX;
            var20 = 0.0;
            var22 = var5.minZ;
            var24 = false;
            Matrix4f var183 = var13.pose();
            var10002 = 29423;
            var10003 = 19461;
            Intrinsics.checkNotNullExpressionValue(var183, "pose(...)");
            var26 = (Matrix4fc)var183;
            var33 = false;
            VertexConsumer var184 = var12.addVertex(var26, (float)var18, (float)var20, (float)var22);
            var10002 = 29412;
            var10003 = -21263;
            Intrinsics.checkNotNullExpressionValue(var184, "addVertex(...)");
            var16 = var184;
            var34 = false;
            VertexConsumer var201 = var16.setColor(var3.h());
            var10002 = 29380;
            var10003 = 21120;
            Intrinsics.checkNotNullExpressionValue(var201, "setColor(...)");
         } finally {
            IIllIlllIlIIllIlIIIlllIIIIIIllllllIIlIIIIlllIIIllllIIIIIIIlIllIllIIIIllIIIlIllIlIIIlI.a(var0, var12, false, 2, null);
         }
      }
   }

   private static final boolean b() {
      String var1 = me.octo.client.lIIIllIlllllIIIllIllIlllIIIlIIIIIIIIlllllIIIlIIlllIlIIlIllIlIlIlIIIIIIIIlIIIlllIlIIlI.a().getRenderer();
      return var1 != null
         && kotlin.text.StringsKt.startsWith(var1, "AMD Radeon(TM) RX Vega", false)
         && me.octo.client.lIIIllIlllllIIIllIllIlllIIIlIIIIIIIIlllllIIIlIIlllIlIIlIllIlIlIlIIIIIIIIlIIIlllIlIIlI.a().getVendor().equals("ATI Technologies Inc.");
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static {
      char[] var20 = null; // PX-FIX
   pxClinit: {
      String[] var5 = new String[63];
      int var3 = 0;
      String var2 = "#\u001c+·\u0098üñ\rõ\bNú\t=·\b?ö\u0005\u00adá\u008eÂÞ\u0012\"©ùn0gRS²n¡ë»\u001e¬ú\u0012B\u0007ÞÜ°<MN\u0086\rP½!â%<>¬WÅ6é#\u0007\b\u0098j´\u0016_í\u0004ÿÝÄE\u0002\u009aY\t\u008cÁÞ\f&\u008b&ã\u000f\bË`KîQáÎ}\u0007\u0095æÙ\u0018`Ê#\u0003i!9\u0006G¤#\u0000ØÌ\u0003ZÔ\u0004\b\u0084¸`\r³^î<\u0003ë:i\f\u009cB\u0083:\"ú®ºC?î\u008c\u000eh@&PÅØ þ\u0092øB\u0088ª¤\b\u0093èº\u0003Ò\u0000À+\u0004çU7>\tõkñUä0³'j\b¶àäþ¤ãp=\tN³\u0019\u0090\u0082á$A|\u0007]rÀ\u008aC\u0098G\f\u0083\b`s^Ó!\u009f²\u009bÐ\u0018\u0016<\u0098è\b\u0017céü\u0080ze,ë\u0005\u0001Ä\u001e\u007fR\u0089Æ!\b°n\u0000/8Ùãz\u0013]4\u000ext\u00ad\u0010\u0097yýL\u001d\u0007õ\t(Íg \u0002/ó\u0015Úæ9ý\u0087Ù:\"\u001c\f\u0093øÓ\u0083,}.$\u001b \u0099\bµõY\u00958Z\u009e«\r8÷,«\u0084\u0015\n\u0089Ñaæ}9\u0004÷=\u0018\u009f\u0018|È2BIâ}òSj\u0018\u001f¾\t2·.p®Èv¢1Ô\tL\u0006Y&\u008a7%\u009b\\\u0002«·\u000eÔ\u0017ñ\u0083'¹.Ö}y)¸Ç¢\bxËÏ\u001boÌ$n\b1ëj\u0083Ë÷\u0081g\u000e¹\u0089\u001ci\u0082ÿÈ\u001a\u008fdá\u001bÞÖ\u0006èÓ\u008c6\u0013\u009b\bµ%úZÙÌÃ\u0000\u000e»Þ\u001cº\u009a\u009e\u00992\u008bå÷+\u001cÐ\u0002^ý\u0006s\u0094ÿÞ}\u0086\t°\u001bY[\u008a«%\b\\\tÉXv3\u0014ü\u00ad¾©\u0002ï·\u0004\u001cÍH-\t×\u0099µ\u000b\u0017¡\u0096I*\u000e+\u0098ØR\u001c¾Ô£?\u009c\u008f\u0004\u00135\u0006\u0098\u00973\u0005@/\u000e¹î\u008a\u009cVg\u009d\u0098\u0016ûªè·¨\b³\u0092`°4*b\u0004\b_\u001b\u001byÜÐ\u0003í\r+Ï*Í¸³õä.S\u0019;Æ\u0006l\u0017Fvt\u0002\u0006¬\u0006µ7\u0090i\u0004AÏÎÁ\u0013k`Èò¬ü\u000b½\u001a¸ µ\u008aà¸\u008aû3f";
      int var4 = "#\u001c+·\u0098üñ\rõ\bNú\t=·\b?ö\u0005\u00adá\u008eÂÞ\u0012\"©ùn0gRS²n¡ë»\u001e¬ú\u0012B\u0007ÞÜ°<MN\u0086\rP½!â%<>¬WÅ6é#\u0007\b\u0098j´\u0016_í\u0004ÿÝÄE\u0002\u009aY\t\u008cÁÞ\f&\u008b&ã\u000f\bË`KîQáÎ}\u0007\u0095æÙ\u0018`Ê#\u0003i!9\u0006G¤#\u0000ØÌ\u0003ZÔ\u0004\b\u0084¸`\r³^î<\u0003ë:i\f\u009cB\u0083:\"ú®ºC?î\u008c\u000eh@&PÅØ þ\u0092øB\u0088ª¤\b\u0093èº\u0003Ò\u0000À+\u0004çU7>\tõkñUä0³'j\b¶àäþ¤ãp=\tN³\u0019\u0090\u0082á$A|\u0007]rÀ\u008aC\u0098G\f\u0083\b`s^Ó!\u009f²\u009bÐ\u0018\u0016<\u0098è\b\u0017céü\u0080ze,ë\u0005\u0001Ä\u001e\u007fR\u0089Æ!\b°n\u0000/8Ùãz\u0013]4\u000ext\u00ad\u0010\u0097yýL\u001d\u0007õ\t(Íg \u0002/ó\u0015Úæ9ý\u0087Ù:\"\u001c\f\u0093øÓ\u0083,}.$\u001b \u0099\bµõY\u00958Z\u009e«\r8÷,«\u0084\u0015\n\u0089Ñaæ}9\u0004÷=\u0018\u009f\u0018|È2BIâ}òSj\u0018\u001f¾\t2·.p®Èv¢1Ô\tL\u0006Y&\u008a7%\u009b\\\u0002«·\u000eÔ\u0017ñ\u0083'¹.Ö}y)¸Ç¢\bxËÏ\u001boÌ$n\b1ëj\u0083Ë÷\u0081g\u000e¹\u0089\u001ci\u0082ÿÈ\u001a\u008fdá\u001bÞÖ\u0006èÓ\u008c6\u0013\u009b\bµ%úZÙÌÃ\u0000\u000e»Þ\u001cº\u009a\u009e\u00992\u008bå÷+\u001cÐ\u0002^ý\u0006s\u0094ÿÞ}\u0086\t°\u001bY[\u008a«%\b\\\tÉXv3\u0014ü\u00ad¾©\u0002ï·\u0004\u001cÍH-\t×\u0099µ\u000b\u0017¡\u0096I*\u000e+\u0098ØR\u001c¾Ô£?\u009c\u008f\u0004\u00135\u0006\u0098\u00973\u0005@/\u000e¹î\u008a\u009cVg\u009d\u0098\u0016ûªè·¨\b³\u0092`°4*b\u0004\b_\u001b\u001byÜÐ\u0003í\r+Ï*Í¸³õä.S\u0019;Æ\u0006l\u0017Fvt\u0002\u0006¬\u0006µ7\u0090i\u0004AÏÎÁ\u0013k`Èò¬ü\u000b½\u001a¸ µ\u008aà¸\u008aû3f"
         .length();
      char var1 = '\t';
      int var8 = -1;

      label52:
      while (true) {
         byte var10000 = 4;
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
                     case 0 -> 61;
                     case 1 -> 48;
                     case 2 -> 97;
                     case 3 -> 93;
                     case 4 -> 60;
                     case 5 -> 8;
                     default -> 116;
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
                     b = new String[63];
                     IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl = LazyKt.lazy(
                        lllIIIlIIIlllllIllIIIllllIlIlIIIIllIIlIIIlIlIIlIllIlllIIllIlIlIIlllIIIlIlIIIIIlllllll::b
                     );
                     lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII = new AABB(0.0, 0.0, 0.0, 1.0, 1.0, 1.0);
                     IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl = new AABB(0.0, 0.0, 0.0, 0.0, 0.0, 0.0);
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

                  var2 = "\u0011Wµ\u0095ô»&ªå\u0003\f4F";
                  var4 = "\u0011Wµ\u0095ô»&ªå\u0003\f4F".length();
                  var1 = '\t';
                  var8 = -1;
            }

            var10000 = 41;
            var10001 = var2.substring(++var8, var8 + var1);
            var10002 = 0;
         }
      }
   }
}

   private static NoWhenBranchMatchedException a(NoWhenBranchMatchedException var0) {
      return var0;
   }

   private static String a(int var0, int var1) {
      int var2 = (var0 ^ 29377) & 65535;
      if (b[var2] == null) {
         char[] var3 = a[var2].toCharArray();

         short var4 = switch (var3[0] & 0xFF) {
            case 0 -> 228;
            case 1 -> 225;
            case 2 -> 22;
            case 3 -> 26;
            case 4 -> 145;
            case 5 -> 249;
            case 6 -> 25;
            case 7 -> 252;
            case 8 -> 5;
            case 9 -> 117;
            case 10 -> 202;
            case 11 -> 197;
            case 12 -> 151;
            case 13 -> 59;
            case 14 -> 94;
            case 15 -> 95;
            case 16 -> 190;
            case 17 -> 201;
            case 18 -> 72;
            case 19 -> 108;
            case 20 -> 121;
            case 21 -> 165;
            case 22 -> 27;
            case 23 -> 35;
            case 24 -> 76;
            case 25 -> 230;
            case 26 -> 0;
            case 27 -> 173;
            case 28 -> 58;
            case 29 -> 227;
            case 30 -> 210;
            case 31 -> 199;
            case 32 -> 79;
            case 33 -> 54;
            case 34 -> 10;
            case 35 -> 137;
            case 36 -> 157;
            case 37 -> 120;
            case 38 -> 193;
            case 39 -> 131;
            case 40 -> 224;
            case 41 -> 134;
            case 42 -> 191;
            case 43 -> 3;
            case 44 -> 41;
            case 45 -> 105;
            case 46 -> 123;
            case 47 -> 37;
            case 48 -> 180;
            case 49 -> 146;
            case 50 -> 91;
            case 51 -> 75;
            case 52 -> 42;
            case 53 -> 234;
            case 54 -> 114;
            case 55 -> 14;
            case 56 -> 213;
            case 57 -> 81;
            case 58 -> 194;
            case 59 -> 85;
            case 60 -> 240;
            case 61 -> 169;
            case 62 -> 51;
            case 63 -> 209;
            case 64 -> 13;
            case 65 -> 126;
            case 66 -> 63;
            case 67 -> 133;
            case 68 -> 229;
            case 69 -> 160;
            case 70 -> 4;
            case 71 -> 65;
            case 72 -> 150;
            case 73 -> 226;
            case 74 -> 135;
            case 75 -> 115;
            case 76 -> 127;
            case 77 -> 45;
            case 78 -> 6;
            case 79 -> 1;
            case 80 -> 33;
            case 81 -> 52;
            case 82 -> 248;
            case 83 -> 177;
            case 84 -> 9;
            case 85 -> 78;
            case 86 -> 109;
            case 87 -> 203;
            case 88 -> 49;
            case 89 -> 184;
            case 90 -> 162;
            case 91 -> 90;
            case 92 -> 187;
            case 93 -> 242;
            case 94 -> 161;
            case 95 -> 92;
            case 96 -> 220;
            case 97 -> 116;
            case 98 -> 163;
            case 99 -> 96;
            case 100 -> 40;
            case 101 -> 159;
            case 102 -> 87;
            case 103 -> 124;
            case 104 -> 149;
            case 105 -> 102;
            case 106 -> 250;
            case 107 -> 38;
            case 108 -> 24;
            case 109 -> 17;
            case 110 -> 175;
            case 111 -> 86;
            case 112 -> 238;
            case 113 -> 84;
            case 114 -> 128;
            case 115 -> 152;
            case 116 -> 60;
            case 117 -> 103;
            case 118 -> 125;
            case 119 -> 129;
            case 120 -> 2;
            case 121 -> 214;
            case 122 -> 171;
            case 123 -> 189;
            case 124 -> 56;
            case 125 -> 154;
            case 126 -> 166;
            case 127 -> 8;
            case 128 -> 188;
            case 129 -> 198;
            case 130 -> 28;
            case 131 -> 158;
            case 132 -> 61;
            case 133 -> 43;
            case 134 -> 32;
            case 135 -> 47;
            case 136 -> 143;
            case 137 -> 12;
            case 138 -> 148;
            case 139 -> 168;
            case 140 -> 200;
            case 141 -> 245;
            case 142 -> 216;
            case 143 -> 99;
            case 144 -> 112;
            case 145 -> 147;
            case 146 -> 153;
            case 147 -> 15;
            case 148 -> 16;
            case 149 -> 97;
            case 150 -> 140;
            case 151 -> 68;
            case 152 -> 155;
            case 153 -> 30;
            case 154 -> 222;
            case 155 -> 232;
            case 156 -> 231;
            case 157 -> 36;
            case 158 -> 136;
            case 159 -> 185;
            case 160 -> 118;
            case 161 -> 243;
            case 162 -> 172;
            case 163 -> 73;
            case 164 -> 55;
            case 165 -> 62;
            case 166 -> 217;
            case 167 -> 219;
            case 168 -> 74;
            case 169 -> 34;
            case 170 -> 192;
            case 171 -> 196;
            case 172 -> 57;
            case 173 -> 48;
            case 174 -> 113;
            case 175 -> 142;
            case 176 -> 46;
            case 177 -> 176;
            case 178 -> 11;
            case 179 -> 122;
            case 180 -> 204;
            case 181 -> 164;
            case 182 -> 182;
            case 183 -> 235;
            case 184 -> 179;
            case 185 -> 236;
            case 186 -> 98;
            case 187 -> 241;
            case 188 -> 130;
            case 189 -> 223;
            case 190 -> 31;
            case 191 -> 141;
            case 192 -> 93;
            case 193 -> 89;
            case 194 -> 100;
            case 195 -> 208;
            case 196 -> 156;
            case 197 -> 110;
            case 198 -> 183;
            case 199 -> 206;
            case 200 -> 29;
            case 201 -> 21;
            case 202 -> 239;
            case 203 -> 71;
            case 204 -> 80;
            case 205 -> 18;
            case 206 -> 53;
            case 207 -> 70;
            case 208 -> 88;
            case 209 -> 212;
            case 210 -> 195;
            case 211 -> 66;
            case 212 -> 221;
            case 213 -> 233;
            case 214 -> 255;
            case 215 -> 181;
            case 216 -> 244;
            case 217 -> 119;
            case 218 -> 39;
            case 219 -> 144;
            case 220 -> 44;
            case 221 -> 106;
            case 222 -> 253;
            case 223 -> 246;
            case 224 -> 7;
            case 225 -> 19;
            case 226 -> 186;
            case 227 -> 104;
            case 228 -> 132;
            case 229 -> 174;
            case 230 -> 83;
            case 231 -> 138;
            case 232 -> 170;
            case 233 -> 111;
            case 234 -> 205;
            case 235 -> 69;
            case 236 -> 215;
            case 237 -> 101;
            case 238 -> 211;
            case 239 -> 64;
            case 240 -> 23;
            case 241 -> 50;
            case 242 -> 254;
            case 243 -> 247;
            case 244 -> 82;
            case 245 -> 67;
            case 246 -> 139;
            case 247 -> 20;
            case 248 -> 178;
            case 249 -> 207;
            case 250 -> 107;
            case 251 -> 218;
            case 252 -> 77;
            case 253 -> 251;
            case 254 -> 237;
            default -> 167;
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

   // === W9-3 backfill: Kotlin default-argument mask bridges (javap-verified) ===

   public static void a(com.mojang.blaze3d.vertex.PoseStack p0, com.mojang.blaze3d.pipeline.RenderTarget p1, me.octo.client.IIllIlIllIllllIIllllllIIlIlIIIlllIlIIllIllIllIIlIIIlIlIIIllIIIllllIlIIIIllllIIlIlIlIl p2, net.minecraft.client.Camera p3, kotlin.jvm.functions.Function1 p4, int p5, java.lang.Object p6) {
      boolean guard = IIllIlllIlIIllIlIIIlllIIIIIIllllllIIlIIIIlllIIIllllIIIIIIIlIllIllIIIIllIIIlIllIlIIIlI.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll.b();
      int capability = p5 & 2;
      if (guard) {
         if (capability != 0) {
            p1 = me.octo.client.utils.lIlIIIlIlIllllllIllllIIIIllIlllIIllIlllIlIIllIlllllllIllIIIIlIIIIIIIIllllIIIlllIlIlII.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII.getMainRenderTarget();
            Intrinsics.checkNotNullExpressionValue(p1, "getMainRenderTarget(...)");
         }
         if ((p5 & 4) != 0) {
            p2 = IIllIlIllIllllIIllllllIIlIlIIIlllIlIIllIllIllIIlIIIlIlIIIllIIIllllIlIIIIllllIIlIlIlIl.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII;
         }
         if ((p5 & 8) != 0) {
            p3 = me.octo.client.utils.lIlIIIlIlIllllllIllllIIIIllIlllIIllIlllIlIIllIlllllllIllIIIIlIIIIIIIIllllIIIlllIlIlII.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII.gameRenderer.getMainCamera();
            Intrinsics.checkNotNullExpressionValue(p3, "getMainCamera(...)");
         }
         Intrinsics.checkNotNullParameter(p0, "poseStack");
         Intrinsics.checkNotNullParameter(p1, "renderTarget");
         Intrinsics.checkNotNullParameter(p2, "mode");
         Intrinsics.checkNotNullParameter(p3, "camera");
         Intrinsics.checkNotNullParameter(p4, "draw");
         capability = 2848;
      }
      org.lwjgl.opengl.GL11C.glEnable(capability);
      IIllIlllIlIIllIlIIIlllIIIIIIllllllIIlIIIIlllIIIllllIIIIIIIlIllIllIIIIllIIIlIllIlIIIlI env = IIllIlllIlIIllIlIIIlllIIIIIIllllllIIlIIIIlllIIIllllIIIIIIIlIllIllIIIIllIIIlIllIlIIIlI.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.b(p1, p0, p3);
      try {
         switch (lllIIIlIIIlllllIllIIIllllIlIlIIIIllIIlIIIlIlIIlIllIlllIIllIlIlIIlllIIIlIlIIIIIlllllll$llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl[p2.ordinal()]) {
            case 1: {
               IIllIlIllIllllIIllllllIIlIlIIIlllIlIIllIllIllIIlIIIlIlIIIllIIIllllIlIIIIllllIIlIlIlIl previous = env.d();
               env.a(IIllIlIllIllllIIllllllIIlIlIIIlllIlIIllIllIllIIlIIIlIlIIIllIIIllllIlIIIIllllIIlIlIlIl.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII);
               try {
                  p4.invoke(env);
               } finally {
                  InlineMarker.finallyStart(1);
                  env.a(previous);
                  InlineMarker.finallyEnd(1);
               }
               if (guard) {
                  break;
               }
            }
            case 2: {
               IIllIlIllIllllIIllllllIIlIlIIIlllIlIIllIllIllIIlIIIlIlIIIllIIIllllIlIIIIllllIIlIlIlIl previous = env.d();
               env.a(IIllIlIllIllllIIllllllIIlIlIIIlllIlIIllIllIllIIlIIIlIlIIIllIIIllllIlIIIIllllIIlIlIlIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl);
               try {
                  p4.invoke(env);
               } finally {
                  InlineMarker.finallyStart(1);
                  env.a(previous);
                  InlineMarker.finallyEnd(1);
               }
               if (guard) {
                  break;
               }
            }
            default:
               throw new NoWhenBranchMatchedException();
         }
      } finally {
         InlineMarker.finallyStart(1);
         env.f();
         org.lwjgl.opengl.GL11C.glDisable(2848);
         InlineMarker.finallyEnd(1);
      }
   }

   public static void a(me.octo.client.IIllIlllIlIIllIlIIIlllIIIIIIllllllIIlIIIIlllIIIllllIIIIIIIlIllIllIIIIllIIIlIllIlIIIlI p0, net.minecraft.client.renderer.texture.AbstractTexture p1, com.mojang.blaze3d.pipeline.RenderPipeline p2, java.util.Map p3, kotlin.jvm.functions.Function2 p4, int p5, java.lang.Object p6) {
      if ((p5 & 2) != 0) {
         p2 = me.octo.client.IIIlIIIIlIlllllllllIlIIllIIIIIIIIIIIIlllIIIlIllIIIlIllIllIIIllIIIIlllIlIlIIllIIIIlIIl.IllIlllIlIIlIlIllIlllIlIlIIIIIIIllllllIIIIIllIIIlIlIllllIlllIllIllllIllllIlllllIllIIl;
      }
      if ((p5 & 4) != 0) {
         p3 = kotlin.collections.MapsKt.emptyMap();
      }
      a(p0, p1, p2, p3, p4);
   }

   public static void a(me.octo.client.IIllIlllIlIIllIlIIIlllIIIIIIllllllIIlIIIIlllIIIllllIIIIIIIlIllIllIIIIllIIIlIllIlIIIlI p0, com.mojang.blaze3d.pipeline.RenderPipeline p1, java.util.Map p2, java.util.Map p3, kotlin.jvm.functions.Function2 p4, int p5, java.lang.Object p6) {
      if ((p5 & 2) != 0) {
         p2 = kotlin.collections.MapsKt.emptyMap();
      }
      if ((p5 & 4) != 0) {
         p3 = kotlin.collections.MapsKt.emptyMap();
      }
      a(p0, p1, p2, p3, p4);
   }

   public static void a(me.octo.client.IIllIlllIlIIllIlIIIlllIIIIIIllllllIIlIIIIlllIIIllllIIIIIIIlIllIllIIIIllIIIlIllIlIIIlI p0, net.minecraft.world.phys.Vec3 p1, net.minecraft.world.phys.Vec3 p2, int p3, float p4, boolean p5, int p6, java.lang.Object p7) {
      if (IIllIlllIlIIllIlIIIlllIIIIIIllllllIIlIIIIlllIIIllllIIIIIIIlIllIllIIIIllIIIlIllIlIIIlI.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll.c()) {
         p5 = (p6 & 8) != 0;
      } else {
         if ((p6 & 8) != 0) {
            p4 = 6.0F;
         }
         if ((p6 & 16) != 0) {
            p5 = false;
         }
      }
      a(p0, p1, p2, p3, p4, p5);
   }

   public static void b(me.octo.client.IIllIlllIlIIllIlIIIlllIIIIIIllllllIIlIIIIlllIIIllllIIIIIIIlIllIllIIIIllIIIlIllIlIIIlI p0, net.minecraft.world.phys.Vec3 p1, net.minecraft.world.phys.Vec3 p2, int p3, float p4, boolean p5, int p6, java.lang.Object p7) {
      if (!IIllIlllIlIIllIlIIIlllIIIIIIllllllIIlIIIIlllIIIllllIIIIIIIlIllIllIIIIllIIIlIllIlIIIlI.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll.b()) {
         p5 = (p6 & 8) != 0;
      } else {
         if ((p6 & 8) != 0) {
            p4 = 6.0F;
         }
         if ((p6 & 16) != 0) {
            p5 = false;
         }
      }
      b(p0, p1, p2, p3, p4, p5);
   }

   public static void a(me.octo.client.IIllIlllIlIIllIlIIIlllIIIIIIllllllIIlIIIIlllIIIllllIIIIIIIlIllIllIIIIllIIIlIllIlIIIlI p0, float p1, float p2, float p3, net.minecraft.world.phys.Vec3 p4, int p5, float p6, int p7, java.lang.Object p8) {
      if ((p7 & 32) != 0) {
         p6 = 6.0f;
      }
      a(p0, p1, p2, p3, p4, p5, p6);
   }

   public static void a(me.octo.client.IIllIlllIlIIllIlIIIlllIIIIIIllllllIIlIIIIlllIIIllllIIIIIIIlIllIllIIIIllIIIlIllIlIIIlI p0, net.minecraft.world.phys.AABB p1, me.octo.client.llllllIllIlllIllIllllIIllIlllIIIlIIIlllIIllIIIIllIIlllIIlIlIllIllIIIlIllIIIIllIIlIIll p2, me.octo.client.llllllIllIlllIllIllllIIllIlllIIIlIIIlllIIllIIIIllIIlllIIlIlIllIllIIIlIllIIIIllIIlIIll p3, int p4, int p5, int p6, java.lang.Object p7) {
      if ((p6 & 2) != 0) {
         p2 = me.octo.client.llllllIllIlllIllIllllIIllIlllIIIlIIIlllIIllIIIIllIIlllIIlIlIllIllIIIlIllIIIIllIIlIIll.llIIlIIIlIlIlIIIllIlIlllllllllIllIlIlIIIlIlIllIllIIIllIIlllllIIllIlIIlIllllIlIllIlllI;
      }
      if ((p6 & 4) != 0) {
         p3 = me.octo.client.llllllIllIlllIllIllllIIllIlllIIIlIIIlllIIllIIIIllIIlllIIlIlIllIllIIIlIllIIIIllIIlIIll.llIIlIIIlIlIlIIIllIlIlllllllllIllIlIlIIIlIlIllIllIIIllIIlllllIIllIlIIlIllllIlIllIlllI;
      }
      if ((p6 & 8) != 0) {
         p4 = -1;
      }
      if ((p6 & 16) != 0) {
         p5 = -1;
      }
      a(p0, p1, p2, p3, p4, p5);
   }

   public static void a(me.octo.client.IIllIlllIlIIllIlIIIlllIIIIIIllllllIIlIIIIlllIIIllllIIIIIIIlIllIllIIIIllIIIlIllIlIIIlI p0, net.minecraft.world.phys.AABB p1, me.octo.client.llllllIllIlllIllIllllIIllIlllIIIlIIIlllIIllIIIIllIIlllIIlIlIllIllIIIlIllIIIIllIIlIIll p2, me.octo.client.llllllIllIlllIllIllllIIllIlllIIIlIIIlllIIllIIIIllIIlllIIlIlIllIllIIIlIllIIIIllIIlIIll p3, int p4, int p5, float p6, int p7, java.lang.Object p8) {
      if (IIllIlllIlIIllIlIIIlllIIIIIIllllllIIlIIIIlllIIIllllIIIIIIIlIllIllIIIIllIIIlIllIlIIIlI.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll.c()) {
         if ((p7 & 2) != 0) {
            p6 = 1.0F;
         }
      } else {
         if ((p7 & 2) != 0) {
            p2 = llllllIllIlllIllIllllIIllIlllIIIlIIIlllIIllIIIIllIIlllIIlIlIllIllIIIlIllIIIIllIIlIIll.llIIlIIIlIlIlIIIllIlIlllllllllIllIlIlIIIlIlIllIllIIIllIIlllllIIllIlIIlIllllIlIllIlllI;
         }
         if ((p7 & 4) != 0) {
            p3 = llllllIllIlllIllIllllIIllIlllIIIlIIIlllIIllIIIIllIIlllIIlIlIllIllIIIlIllIIIIllIIlIIll.llIIlIIIlIlIlIIIllIlIlllllllllIllIlIlIIIlIlIllIllIIIllIIlllllIIllIlIIlIllllIlIllIlllI;
         }
         if ((p7 & 8) != 0) {
            p4 = -1;
         }
         if ((p7 & 16) != 0) {
            p5 = -1;
         }
         if ((p7 & 32) != 0) {
            p6 = 1.0F;
         }
      }
      a(p0, p1, p2, p3, p4, p5, p6);
   }

   public static void a(me.octo.client.IIllIlllIlIIllIlIIIlllIIIIIIllllllIIlIIIIlllIIIllllIIIIIIIlIllIllIIIIllIIIlIllIlIIIlI p0, net.minecraft.world.phys.AABB p1, net.minecraft.core.Direction p2, me.octo.client.llllllIllIlllIllIllllIIllIlllIIIlIIIlllIIllIIIIllIIlllIIlIlIllIllIIIlIllIIIIllIIlIIll p3, me.octo.client.llllllIllIlllIllIllllIIllIlllIIIlIIIlllIIllIIIIllIIlllIIlIlIllIllIIIlIllIIIIllIIlIIll p4, int p5, java.lang.Object p6) {
      if ((p5 & 4) != 0) {
         p3 = me.octo.client.llllllIllIlllIllIllllIIllIlllIIIlIIIlllIIllIIIIllIIlllIIlIlIllIllIIIlIllIIIIllIIlIIll.llIIlIIIlIlIlIIIllIlIlllllllllIllIlIlIIIlIlIllIllIIIllIIlllllIIllIlIIlIllllIlIllIlllI;
      }
      if ((p5 & 8) != 0) {
         p4 = me.octo.client.llllllIllIlllIllIllllIIllIlllIIIlIIIlllIIllIIIIllIIlllIIlIlIllIllIIIlIllIIIIllIIlIIll.llIIlIIIlIlIlIIIllIlIlllllllllIllIlIlIIIlIlIllIllIIIllIIlllllIIllIlIIlIllllIlIllIlllI;
      }
      a(p0, p1, p2, p3, p4);
   }

   public static void a(me.octo.client.IIllIlllIlIIllIlIIIlllIIIIIIllllllIIlIIIIlllIIIllllIIIIIIIlIllIllIIIIllIIIlIllIlIIIlI p0, net.minecraft.world.phys.AABB p1, java.lang.Iterable p2, me.octo.client.llllllIllIlllIllIllllIIllIlllIIIlIIIlllIIllIIIIllIIlllIIlIlIllIllIIIlIllIIIIllIIlIIll p3, me.octo.client.llllllIllIlllIllIllllIIllIlllIIIlIIIlllIIllIIIIllIIlllIIlIlIllIllIIIlIllIIIIllIIlIIll p4, int p5, java.lang.Object p6) {
      if ((p5 & 4) != 0) {
         p3 = me.octo.client.llllllIllIlllIllIllllIIllIlllIIIlIIIlllIIllIIIIllIIlllIIlIlIllIllIIIlIllIIIIllIIlIIll.llIIlIIIlIlIlIIIllIlIlllllllllIllIlIlIIIlIlIllIllIIIllIIlllllIIllIlIIlIllllIlIllIlllI;
      }
      if ((p5 & 8) != 0) {
         p4 = me.octo.client.llllllIllIlllIllIllllIIllIlllIIIlIIIlllIIllIIIIllIIlllIIlIlIllIllIIIlIllIIIIllIIlIIll.llIIlIIIlIlIlIIIllIlIlllllllllIllIlIlIIIlIlIllIllIIIllIIlllllIIllIlIIlIllllIlIllIlllI;
      }
      a(p0, p1, p2, p3, p4);
   }

}
