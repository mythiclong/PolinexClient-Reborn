package me.octo.client;

import com.mojang.blaze3d.buffers.GpuBufferSlice;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.systems.ScissorState;
import com.mojang.blaze3d.vertex.BufferBuilder;
import com.mojang.blaze3d.vertex.MeshData;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.Tesselator;
import com.mojang.blaze3d.vertex.VertexConsumer;
import java.util.IdentityHashMap;
import java.util.Map;
import kotlin.PublishedApi;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.InlineMarker;
import kotlin.jvm.internal.Intrinsics;
import me.octo.client.utils.lIlIlIlIlIlIlIIIIlIllIllIlIlIllIllllIlIIIIlIllIllllIllIIIIIIllIlIlllIIIlIllllIlIllIII;
import net.minecraft.client.Camera;
import net.minecraft.client.renderer.texture.AbstractTexture;
import net.minecraft.core.Position;
import net.minecraft.core.Vec3i;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class IIllIlllIlIIllIlIIIlllIIIIIIllllllIIlIIIIlllIIIllllIIIIIIIlIllIllIIIIllIIIlIllIlIIIlI {
   @NotNull
   public static IIllIlllIlIIllIlIIIlllIIIIIIllllllIIlIIIIlllIIIllllIIIIIIIlIllIllIIIIllIIIlIllIlIIIlI.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl;
   @NotNull
   private final RenderTarget lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII;
   @NotNull
   private final PoseStack IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl;
   @NotNull
   private final Camera lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI;
   @NotNull
   private final IIlIIlIlIlllIIIlIIllllIlllIlIIlIlIIIlIllIIlIlIllIlIlllIllIlIlIIlIIllIIIllIlIIlIIlIllI IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII;
   private final boolean IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI;
   @NotNull
   private IIllIlIllIllllIIllllllIIlIlIIIlllIlIIllIllIllIIlIIIlIlIIIllIIIllllIlIIIIllllIIlIlIlIl IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll;
   @Nullable
   private IdentityHashMap<BufferBuilder, IIIIIlIllIlIllIIIlllIlIlllIllIlIIllllllIlIIIlllllllIIllIlIlllllIlIlIIIIlIllIllIIlIlIl> lIlIIllIIIIIIIIlIllIllIllIIIlIlllIlIlIllIlIIlllIllIIIllllllIlIlIIlIIIllIIIlIIlIIIIlll;
   @NotNull
   private static PoseStack IlIIlllIllIIlIlllIlIIlIIlIIIlllIIIllIlIllllllIlllIIIIIIlIlIIIIllIIlllIIlIlIIIIlllllII;
   @NotNull
   private static IIlIIlIlIlllIIIlIIllllIlllIlIIlIlIIIlIllIIlIlIllIlIlllIllIlIlIIlIIllIIIllIlIIlIIlIllI llIllIllIllllllIllIlIIIlIllIIlIlIllIllIllIIIllIIlIlIIIllllllllIllIlllllIlIIlIlIlllllI;
   @NotNull
   private static lIlIlIlIlIlIlIIIIlIllIllIlIlIllIllllIlIIIIlIllIllllIllIIIIIIllIlIlllIIIlIllllIlIllIII<IdentityHashMap<BufferBuilder, IIIIIlIllIlIllIIIlllIlIlllIllIlIIllllllIlIIIlllllllIIllIlIlllllIlIlIIIIlIllIllIIlIlIl>> lIIIIIIlllIlllllIlllIllIIIlIlllIllIlIllIIIlllIlIllIlIllllllIIlIIlIlllIIIlIIIlIIlIlIIl;
   @Nullable
   private static IIllIlllIlIIllIlIIIlllIIIIIIllllllIIlIIIIlllIIIllllIIIIIIIlIllIllIIIIllIIIlIllIlIIIlI.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI lllIlIIIIIllIIIIlllIlllIIIlllIllllIIIlIIlIlIIlllIIIIIlIllIlIlIlllIlIIlllIIlIlIIlllIlI;
   private static String[] a;
   private static String[] b;

   // PX-FIX R2 class-level backfill: jar members missing from source (descriptors verified against jar)
   public static void e() {
   }

   @NotNull
   public static final PoseStack i() {
      return IlIIlllIllIIlIlllIlIIlIIlIIIlllIIIllIlIllllllIlllIIIIIIlIlIIIIllIIlllIIlIlIIIIlllllII;
   }

   @NotNull
   public static final IIlIIlIlIlllIIIlIIllllIlllIlIIlIlIIIlIllIIlIlIllIlIlllIllIlIlIIlIIllIIIllIlIIlIIlIllI j() {
      return llIllIllIllllllIllIlIIIlIllIIlIlIllIllIllIIIllIIlIlIIIllllllllIllIlllllIlIIlIlIlllllI;
   }

   @Nullable
   public static final IIllIlllIlIIllIlIIIlllIIIIIIllllllIIlIIIIlllIIIllllIIIIIIIlIllIllIIIIllIIIlIllIlIIIlI.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI k() {
      return lllIlIIIIIllIIIIlllIlllIIIlllIllllIIIlIIlIlIIlllIIIIIlIllIlIlIlllIlIIlllIIlIlIIlllIlI;
   }

   public static final void a(@Nullable IIllIlllIlIIllIlIIIlllIIIIIIllllllIIlIIIIlllIIIllllIIIIIIIlIllIllIIIIllIIIlIllIlIIIlI.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI var0) {
      lllIlIIIIIllIIIIlllIlllIIIlllIllllIIIlIIlIlIIlllIIIIIlIllIlIlIlllIlIIlllIIlIlIIlllIlI = var0;
   }

   public static VertexConsumer a(IIllIlllIlIIllIlIIIlllIIIIIIllllllIIlIIIIlllIIIllllIIIIIIIlIllIllIIIIllIIIlIllIlIIIlI var0, RenderPipeline var1, Map var2, Map var3, int var4, Object var5) {
      boolean var6 = llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll.c();
      if (!var6 && (var4 & 2) != 0) {
         var2 = kotlin.collections.MapsKt.emptyMap();
      }

      if ((var4 & (var6 ? 2 : 4)) != 0) {
         var3 = kotlin.collections.MapsKt.emptyMap();
      }

      return var0.a(var1, var2, var3);
   }

   public static void a(IIllIlllIlIIllIlIIIlllIIIIIIllllllIIlIIIIlllIIIllllIIIIIIIlIllIllIIIIllIIIlIllIlIIIlI var0, VertexConsumer var1, boolean var2, int var3, Object var4) {
      if (llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll.c()) {
         var2 = (var3 & 2) != 0;
      } else if ((var3 & 2) != 0) {
         var2 = true;
      }

      var0.a(var1, var2);
   }

   public IIllIlllIlIIllIlIIIlllIIIIIIllllllIIlIIIIlllIIIllllIIIIIIIlIllIllIIIIllIIIlIllIlIIIlI(
      @NotNull RenderTarget var1,
      @NotNull PoseStack var2,
      @NotNull Camera var3,
      @NotNull IIlIIlIlIlllIIIlIIllllIlllIlIIlIlIIIlIllIIlIlIllIlIlllIllIlIlIIlIIllIIIllIlIIlIIlIllI var4,
      boolean var5
   ) {
      short var10001 = -6282;
      short var10002 = 4816;
      Intrinsics.checkNotNullParameter(var1, "renderTarget");
      var10001 = -6278;
      var10002 = -22297;
      Intrinsics.checkNotNullParameter(var2, "poseStack");
      var10001 = -6287;
      var10002 = -7333;
      Intrinsics.checkNotNullParameter(var3, "camera");
      var10001 = -6298;
      var10002 = 9678;
      Intrinsics.checkNotNullParameter(var4, "batchCollector");
      super();
      this.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII = var1;
      this.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl = var2;
      this.lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI = var3;
      this.IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII = var4;
      this.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI = var5;
      this.IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll = IIllIlIllIllllIIllllllIIlIlIIIlllIlIIllIllIllIIlIIIlIlIIIllIIIllllIlIIIIllllIIlIlIlIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl;
   }

   @NotNull
   public final RenderTarget a() {
      return this.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII;
   }

   @NotNull
   public final PoseStack b() {
      return this.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl;
   }

   @NotNull
   public final Camera c() {
      return this.lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI;
   }

   @NotNull
   public final IIllIlIllIllllIIllllllIIlIlIIIlllIlIIllIllIllIIlIIIlIlIIIllIIIllllIlIIIIllllIIlIlIlIl d() {
      return this.IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll;
   }

   public final void a(@NotNull IIllIlIllIllllIIllllllIIlIlIIIlllIlIIllIllIllIIlIIIlIlIIIllIIIllllIlIIIIllllIIlIlIlIl var1) {
      short var10001 = -6280;
      short var10002 = 10572;
      Intrinsics.checkNotNullParameter(var1, "<set-?>");
      this.IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll = var1;
   }

   @NotNull
   public final Vec3 a(@NotNull lllIlIIIIlllIlIIIIIIIllIIllIllIlllIIlIllIllIllIIlIlIlIIlllIlIIIllIIIlIlIIIIIIllllIIII var1) {
      short var10001 = -6277;
      short var10002 = 27122;
      Intrinsics.checkNotNullParameter(var1, "pos");
      return lIllIIlIIIIIlllIllIlIIIlIIIlIIlIIlIIIIlIllIIIlIIlllIllIIlIlIlllIlIlllIlllIIIIlIIIIlII.b(
         var1, this.lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI
      );
   }

   @NotNull
   public final Vec3 a(@NotNull Position var1) {
      short var10001 = -6274;
      short var10002 = 28771;
      Intrinsics.checkNotNullParameter(var1, "pos");
      return lIllIIlIIIIIlllIllIlIIIlIIIlIIlIIlIIIIlIllIIIlIIlllIllIIlIlIlllIlIlllIlllIIIIlIIIIlII.b(
         var1, this.lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI
      );
   }

   @NotNull
   public final Vec3 a(@NotNull Vec3i var1) {
      short var10001 = -6274;
      short var10002 = 28771;
      Intrinsics.checkNotNullParameter(var1, "pos");
      return lIllIIlIIIIIlllIllIlIIIlIIIlIIlIIlIIIIlIllIIIlIIlllIllIIlIlIlllIlIlllIlllIIIIlIIIIlII.b(
         var1, this.lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI
      );
   }

   public final void a(@NotNull Function1<? super IIllIlllIlIIllIlIIIlllIIIIIIllllllIIlIIIIlllIIIllllIIIIIIIlIllIllIIIIllIIIlIllIlIIIlI, Unit> var1) {
      short var10001 = -6284;
      short var10002 = 4523;
      Intrinsics.checkNotNullParameter(var1, "block");
      boolean var2 = false;
      IIllIlllIlIIllIlIIIlllIIIIIIllllllIIlIIIIlllIIIllllIIIIIIIlIllIllIIIIllIIIlIllIlIIIlI var3 = this;
      IIllIlIllIllllIIllllllIIlIlIIIlllIlIIllIllIllIIlIIIlIlIIIllIIIllllIlIIIIllllIIlIlIlIl var4 = IIllIlIllIllllIIllllllIIlIlIIIlllIlIIllIllIllIIlIIIlIlIIIllIIIllllIlIIIIllllIIlIlIlIl.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII;
      boolean var5 = false;
      IIllIlIllIllllIIllllllIIlIlIIIlllIlIIllIllIllIIlIIIlIlIIIllIIIllllIlIIIIllllIIlIlIlIl var6 = this.d();
      this.a(var4);

      try {
         var1.invoke(var3);
      } finally {
         InlineMarker.finallyStart(1);
         this.a(var6);
         InlineMarker.finallyEnd(1);
      }
   }

   public final void b(@NotNull Function1<? super IIllIlllIlIIllIlIIIlllIIIIIIllllllIIlIIIIlllIIIllllIIIIIIIlIllIllIIIIllIIIlIllIlIIIlI, Unit> var1) {
      short var10001 = -6288;
      short var10002 = 25445;
      Intrinsics.checkNotNullParameter(var1, "block");
      boolean var2 = false;
      IIllIlllIlIIllIlIIIlllIIIIIIllllllIIlIIIIlllIIIllllIIIIIIIlIllIllIIIIllIIIlIllIlIIIlI var3 = this;
      IIllIlIllIllllIIllllllIIlIlIIIlllIlIIllIllIllIIlIIIlIlIIIllIIIllllIlIIIIllllIIlIlIlIl var4 = IIllIlIllIllllIIllllllIIlIlIIIlllIlIIllIllIllIIlIIIlIlIIIllIIIllllIlIIIIllllIIlIlIlIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl;
      boolean var5 = false;
      IIllIlIllIllllIIllllllIIlIlIIIlllIlIIllIllIllIIlIIIlIlIIIllIIIllllIlIIIIllllIIlIlIlIl var6 = this.d();
      this.a(var4);

      try {
         var1.invoke(var3);
      } finally {
         InlineMarker.finallyStart(1);
         this.a(var6);
         InlineMarker.finallyEnd(1);
      }
   }

   @NotNull
   public final VertexConsumer a(@NotNull RenderPipeline var1, @NotNull Map<String, ? extends AbstractTexture> var2, @NotNull Map<String, GpuBufferSlice> var3) {
      boolean var4 = llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll.c();
      Intrinsics.checkNotNullParameter(var1, "pipeline");
      Intrinsics.checkNotNullParameter(var2, "textures");
      Intrinsics.checkNotNullParameter(var3, "uniforms");
      IIIIIlIllIlIllIIIlllIlIlllIllIlIIllllllIlIIIlllllllIIllIlIlllllIlIlIIIIlIllIllIIlIlIl var5 = this.IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII.a(var1, var2, var3);
      if (this.IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll == IIllIlIllIllllIIllllllIIlIlIIIlllIlIIllIllIllIIlIIIlIlIIIllIIIllllIlIIIIllllIIlIlIlIl.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII && lIllIIlIIIIIlllIllIlIIIlIIIlIIlIIlIIIIlIllIIIlIIlllIllIIlIlIlllIlIlllIlllIIIIlIIIIlII.b(var1) == var4) {
         return this.IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII.a(var5);
      }

      Tesselator var8 = Tesselator.getInstance();
      Intrinsics.checkNotNullExpressionValue(var8, "getInstance(...)");
      BufferBuilder var7 = var8.begin(var1.getVertexFormatMode(), var1.getVertexFormat());
      Intrinsics.checkNotNullExpressionValue(var7, "begin(...)");
      IdentityHashMap<BufferBuilder, IIIIIlIllIlIllIIIlllIlIlllIllIlIIllllllIlIIIlllllllIIllIlIlllllIlIlIIIIlIllIllIIlIlIl> var11 = this.lIlIIllIIIIIIIIlIllIllIllIIIlIlllIlIlIllIlIIlllIllIIIllllllIlIlIIlIIIllIIIlIIlIIIIlll;
      if (var4 || var11 == null) {
         if (!var4) {
            var11 = lIIIIIIlllIlllllIlllIllIIIlIlllIllIlIllIIIlllIlIllIlIllllllIIlIIlIlllIIIlIIIlIIlIlIIl.a();
         }
         this.lIlIIllIIIIIIIIlIllIllIllIIIlIlllIlIlIllIlIIlllIllIIIllllllIlIlIIlIIIllIIIlIIlIIIIlll = var11;
      }
      ((Map<BufferBuilder, IIIIIlIllIlIllIIIlllIlIlllIllIlIIllllllIlIIIlllllllIIllIlIlllllIlIlIIIIlIllIllIIlIlIl>)var11).put(var7, var5);
      return var7;
   }

   public final void a(@NotNull VertexConsumer var1, boolean var2) {
      boolean var3 = llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll.b();
      Intrinsics.checkNotNullParameter(var1, "consumer");
      if (var3 && !(var1 instanceof BufferBuilder)) {
         return;
      }
      BufferBuilder var4 = (BufferBuilder)var1;
      if (!var3) {
         return;
      }
      IdentityHashMap<BufferBuilder, IIIIIlIllIlIllIIIlllIlIlllIllIlIIllllllIlIIIlllllllIIllIlIlllllIlIlIIIIlIllIllIIlIlIl> var5 = this.lIlIIllIIIIIIIIlIllIllIllIIIlIlllIlIlIllIlIIlllIllIIIllllllIlIlIIlIIIllIIIlIIlIIIIlll;
      if (var5 == null) {
         return;
      }
      IIIIIlIllIlIllIIIlllIlIlllIllIlIIllllllIlIIIlllllllIIllIlIlllllIlIlIIIIlIllIllIIlIlIl var6 = var5.remove(var4);
      if (var6 == null) {
         return;
      }
      if (var5.isEmpty()) {
         this.lIlIIllIIIIIIIIlIllIllIllIIIlIlllIlIlIllIlIIlllIllIIIllllllIlIlIIlIIIllIIIlIIlIIIIlll = null;
         lIIIIIIlllIlllllIlllIllIIIlIlllIllIlIllIIIlllIlIllIlIllllllIIlIIlIlllIIIlIIIlIIlIlIIl.a(var5);
      }
      if (var2) {
         MeshData var7 = var4.build();
         if (var7 != null) {
            Throwable var8 = null;
            try {
               this.a(var6, var7);
               Unit var9 = Unit.INSTANCE;
            } catch (Throwable var10) {
               var8 = var10;
               throw var10;
            } finally {
               kotlin.jdk7.AutoCloseableKt.closeFinally(var7, var8);
            }
         }
      }
   }

   @PublishedApi
   public final void f() {
      boolean var1 = IIllIlllIlIIllIlIIIlllIIIIIIllllllIIlIIIIlllIIIllllIIIIIIIlIllIllIIIIllIIIlIllIlIIIlI.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll.b();
      IIllIlllIlIIllIlIIIlllIIIIIIllllllIIlIIIIlllIIIllllIIIIIIIlIllIllIIIIllIIIlIllIlIIIlI var10000 = this;
      if (var1) {
         if (this.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI) {
            return;
         }

         var10000 = this;
      }

      IIlIIlIlIlllIIIlIIllllIlllIlIIlIlIIIlIllIIlIlIllIlIlllIllIlIlIIlIIllIIIllIlIIlIIlIllI.a(
         var10000.IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII,
         this.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII,
         null, 2, null);
   }

   @PublishedApi
   public final void a(
      @NotNull IIllIlIllIllllIIllllllIIlIlIIIlllIlIIllIllIllIIlIIIlIlIIIllIIIllllIlIIIIllllIIlIlIlIl var1,
      @NotNull Function1<? super IIllIlllIlIIllIlIIIlllIIIIIIllllllIIlIIIIlllIIIllllIIIIIIIlIllIllIIIIllIIIlIllIlIIIlI, Unit> var2
   ) {
      short var10001 = -6275;
      short var10002 = 6173;
      Intrinsics.checkNotNullParameter(var1, "mode");
      var10001 = -6284;
      var10002 = 4523;
      Intrinsics.checkNotNullParameter(var2, "block");
      boolean var3 = false;
      IIllIlIllIllllIIllllllIIlIlIIIlllIlIIllIllIllIIlIIIlIlIIIllIIIllllIlIIIIllllIIlIlIlIl var4 = this.d();
      this.a(var1);

      try {
         var2.invoke(this);
      } finally {
         InlineMarker.finallyStart(1);
         this.a(var4);
         InlineMarker.finallyEnd(1);
      }
   }

   private final void a(IIIIIlIllIlIllIIIlllIlIlllIllIlIIllllllIlIIIlllllllIIllIlIlllllIlIlIIIIlIllIllIIlIlIl var1, MeshData var2) {
      boolean var3 = llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll.c();
      GpuBufferSlice var4 = lIIIIIlllIlllllIlIllIlIlIIIlIlIlllIllllllIIlIlIIlIIlllIlIllIllllllIllIIIIIllllIIIlIIl.a((org.joml.Matrix4fc)null, null, 3, null);
      lllIIlIlIIllIIIllIlIIIIIIlIIIIlllIllIlIlIIIlIIIIlIIIIIIIIIllIllIllIlIlllIIllIIllIlIII var5 = lllIIlIlIIllIIIllIlIIIIIIlIIIIlllIllIlIlIIIlIIIIlIIIIIIIIIllIllIllIlIlllIIllIIllIlIII.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll.a(lllIIlIlIIllIIIllIlIIIIIIlIIIIlllIllIlIlIIIlIIIIlIIIIIIIIIllIllIllIlIlllIIllIIllIlIII.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl, var2, var1.a(), null, null, 6, null);
      RenderPass var6 = lIIIIIlllIlllllIlIllIlIlIIIlIlIlllIllllllIIlIlIIlIIlllIlIllIllllllIllIIIIIllllIIIlIIl.a(this.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII, IIllIlllIlIIllIlIIIlllIIIIIIllllllIIlIIIIlllIIIllllIIIIIIIlIllIllIIIIllIIIlIllIlIIIlI::g, null, null, false, true, 14, null);
      Throwable var7 = null;
      try {
         ScissorState var12 = RenderSystem.getScissorStateForRenderTypeDraws();
         Intrinsics.checkNotNullExpressionValue(var12, "getScissorStateForRenderTypeDraws(...)");
         if (var12.enabled() && !var3) {
            var6.enableScissor(var12.x(), var12.y(), var12.width(), var12.height());
         }
         RenderSystem.bindDefaultUniforms(var6);
         var6.setUniform("DynamicTransforms", var4);
         Map<?, ?> var13 = var1.c();
         boolean var14 = false;
         for (Map.Entry<?, ?> var17 : var13.entrySet()) {
            var6.setUniform((String)var17.getKey(), (GpuBufferSlice)var17.getValue());
            if (var3) {
               var14 = true;
               break;
            }
         }
         if (!var14) {
            var6.setPipeline(var1.a());
            var13 = var1.b();
         }
         boolean var18 = true;
         for (Map.Entry<?, ?> var19 : var13.entrySet()) {
            String var20 = (String)var19.getKey();
            AbstractTexture var21 = (AbstractTexture)var19.getValue();
            if (var3) {
               var18 = false;
               break;
            }
            var6.bindTexture(var20, var21 == null ? null : var21.getTextureView(), var21 == null ? null : var21.getSampler());
         }
         if (var18) {
            lllIIlIlIIllIIIllIlIIIIIIlIIIIlllIllIlIlIIIlIIIIlIIIIIIIIIllIllIllIlIlllIIllIIllIlIII.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.a(var6, var5);
         }
         Unit var8 = Unit.INSTANCE;
      } catch (Throwable var9) {
         var7 = var9;
         throw var9;
      } finally {
         kotlin.jdk7.AutoCloseableKt.closeFinally(var6, var7);
      }
   }

   private static final String g() {
      short var10000 = -6281;
      short var10001 = 16866;
      return "WorldRenderEnvironment Immediate draw";
   }

   @JvmStatic
   public static final void a(@NotNull RenderTarget var0, @NotNull PoseStack var1, @NotNull Camera var2) {
      IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.a(var0, var1, var2);
   }

   @JvmStatic
   public static final void h() {
      IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.a();
   }

   @JvmStatic
   @PublishedApi
   @NotNull
   public static final IIllIlllIlIIllIlIIIlllIIIIIIllllllIIlIIIIlllIIIllllIIIIIIIlIllIllIIIIllIIIlIllIlIIIlI b(
      @NotNull RenderTarget var0, @NotNull PoseStack var1, @NotNull Camera var2
   ) {
      return IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.b(var0, var1, var2);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static {
      char[] var20 = null; // PX-FIX
   pxClinit: {
      String[] var5 = new String[19];
      int var3 = 0;
      String var2 = ">¬Sy½?ñ`\u0001\u0091¸1ævç\u0096\u008c\u0082ñ5[êzµ\u00044\u0086é\u0081&[î>ÓZ\u0002\u0092\fjtD!Á\u001dn\u000fó\u0090%b\bùo\u0005\u001eù\u0010JA\u0005\u00921H¦o\bèåH\u009f\u0094ðÖÎ\u0011§Î\rìà\u001at¢a°|§éM\u0014Ô\u0096\u0006\u001eÏúÓbq\u0005Ù\u009e!SB&}þ\u000bGw\u001bY¥Ë\u0080ª×®¿\fÙ|ÅÐB§\u0014 C\u008b¢|¬D¼~Þ~É7Ë±à\u0003sT8\u0004ßi\u0004È\bßj\"òÉuL\u0010\u0003a\u008cz\t»¨!ðå\u0000/hQ\bÈ\u009eð\u0014ºùs\u0081\u0007¯\u0088pze)Ñ\n\u0083\u0011b\u0080&ß\u0082\t\u0007¸";
      int var4 = ">¬Sy½?ñ`\u0001\u0091¸1ævç\u0096\u008c\u0082ñ5[êzµ\u00044\u0086é\u0081&[î>ÓZ\u0002\u0092\fjtD!Á\u001dn\u000fó\u0090%b\bùo\u0005\u001eù\u0010JA\u0005\u00921H¦o\bèåH\u009f\u0094ðÖÎ\u0011§Î\rìà\u001at¢a°|§éM\u0014Ô\u0096\u0006\u001eÏúÓbq\u0005Ù\u009e!SB&}þ\u000bGw\u001bY¥Ë\u0080ª×®¿\fÙ|ÅÐB§\u0014 C\u008b¢|¬D¼~Þ~É7Ë±à\u0003sT8\u0004ßi\u0004È\bßj\"òÉuL\u0010\u0003a\u008cz\t»¨!ðå\u0000/hQ\bÈ\u009eð\u0014ºùs\u0081\u0007¯\u0088pze)Ñ\n\u0083\u0011b\u0080&ß\u0082\t\u0007¸"
         .length();
      char var1 = '%';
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
                     case 0 -> 53;
                     case 1 -> 126;
                     case 2 -> 88;
                     case 3 -> 104;
                     case 4 -> 33;
                     case 5 -> 11;
                     default -> 74;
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
                     b = new String[19];
                     IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl = new IIllIlllIlIIllIlIIIlllIIIIIIllllllIIlIIIIlllIIIllllIIIIIIIlIllIllIIIIllIIIlIllIlIIIlI.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll(
                        (kotlin.jvm.internal.DefaultConstructorMarker)null
                     );
                     IlIIlllIllIIlIlllIlIIlIIlIIIlllIIIllIlIllllllIlllIIIIIIlIlIIIIllIIlllIIlIlIIIIlllllII = new PoseStack();
                     llIllIllIllllllIllIlIIIlIllIIlIlIllIllIllIIIllIIlIlIIIllllllllIllIlllllIlIIlIlIlllllI = new IIlIIlIlIlllIIIlIIllllIlllIlIIlIlIIIlIllIIlIlIllIlIlllIllIlIlIIlIIllIIIllIlIIlIIlIllI();
                     lIIIIIIlllIlllllIlllIllIIIlIlllIllIlIllIIIlllIlIllIlIllllllIIlIIlIlllIIIlIIIlIIlIlIIl = new lIlIlIlIlIlIlIIIIlIllIllIlIlIllIllllIlIIIIlIllIllllIllIIIIIIllIlIlllIIIlIllllIlIllIII(
                        IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl,
                        IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl
                     );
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

                  var2 = "¼\u008dÀËSÀýø\u0095\u0096d¶\u0019Ã\u0010\u0097®\u0000\u0001MÆã\u0003,C\u0017\u0096ðL|\u008f";
                  var4 = "¼\u008dÀËSÀýø\u0095\u0096d¶\u0019Ã\u0010\u0097®\u0000\u0001MÆã\u0003,C\u0017\u0096ðL|\u008f".length();
                  var1 = 14;
                  var8 = -1;
            }

            var10000 = 124;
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
      int var2 = (var0 ^ -6281) & 65535;
      if (b[var2] == null) {
         char[] var3 = a[var2].toCharArray();

         short var4 = switch (var3[0] & 0xFF) {
            case 0 -> 90;
            case 1 -> 159;
            case 2 -> 67;
            case 3 -> 66;
            case 4 -> 34;
            case 5 -> 82;
            case 6 -> 112;
            case 7 -> 131;
            case 8 -> 222;
            case 9 -> 152;
            case 10 -> 104;
            case 11 -> 78;
            case 12 -> 46;
            case 13 -> 58;
            case 14 -> 137;
            case 15 -> 185;
            case 16 -> 170;
            case 17 -> 212;
            case 18 -> 15;
            case 19 -> 191;
            case 20 -> 142;
            case 21 -> 127;
            case 22 -> 217;
            case 23 -> 174;
            case 24 -> 202;
            case 25 -> 199;
            case 26 -> 146;
            case 27 -> 124;
            case 28 -> 98;
            case 29 -> 12;
            case 30 -> 164;
            case 31 -> 73;
            case 32 -> 96;
            case 33 -> 26;
            case 34 -> 215;
            case 35 -> 54;
            case 36 -> 125;
            case 37 -> 140;
            case 38 -> 113;
            case 39 -> 161;
            case 40 -> 25;
            case 41 -> 245;
            case 42 -> 91;
            case 43 -> 75;
            case 44 -> 255;
            case 45 -> 190;
            case 46 -> 14;
            case 47 -> 254;
            case 48 -> 221;
            case 49 -> 4;
            case 50 -> 219;
            case 51 -> 110;
            case 52 -> 97;
            case 53 -> 136;
            case 54 -> 68;
            case 55 -> 49;
            case 56 -> 7;
            case 57 -> 83;
            case 58 -> 129;
            case 59 -> 194;
            case 60 -> 232;
            case 61 -> 87;
            case 62 -> 108;
            case 63 -> 29;
            case 64 -> 0;
            case 65 -> 145;
            case 66 -> 220;
            case 67 -> 48;
            case 68 -> 10;
            case 69 -> 167;
            case 70 -> 242;
            case 71 -> 28;
            case 72 -> 214;
            case 73 -> 71;
            case 74 -> 248;
            case 75 -> 36;
            case 76 -> 53;
            case 77 -> 243;
            case 78 -> 239;
            case 79 -> 148;
            case 80 -> 123;
            case 81 -> 209;
            case 82 -> 121;
            case 83 -> 225;
            case 84 -> 111;
            case 85 -> 13;
            case 86 -> 238;
            case 87 -> 94;
            case 88 -> 102;
            case 89 -> 154;
            case 90 -> 168;
            case 91 -> 99;
            case 92 -> 118;
            case 93 -> 160;
            case 94 -> 95;
            case 95 -> 47;
            case 96 -> 30;
            case 97 -> 195;
            case 98 -> 32;
            case 99 -> 128;
            case 100 -> 107;
            case 101 -> 9;
            case 102 -> 206;
            case 103 -> 178;
            case 104 -> 50;
            case 105 -> 229;
            case 106 -> 89;
            case 107 -> 132;
            case 108 -> 196;
            case 109 -> 144;
            case 110 -> 227;
            case 111 -> 119;
            case 112 -> 86;
            case 113 -> 43;
            case 114 -> 247;
            case 115 -> 64;
            case 116 -> 17;
            case 117 -> 133;
            case 118 -> 114;
            case 119 -> 79;
            case 120 -> 141;
            case 121 -> 184;
            case 122 -> 182;
            case 123 -> 72;
            case 124 -> 233;
            case 125 -> 51;
            case 126 -> 63;
            case 127 -> 22;
            case 128 -> 157;
            case 129 -> 241;
            case 130 -> 5;
            case 131 -> 126;
            case 132 -> 192;
            case 133 -> 6;
            case 134 -> 166;
            case 135 -> 20;
            case 136 -> 74;
            case 137 -> 147;
            case 138 -> 38;
            case 139 -> 236;
            case 140 -> 24;
            case 141 -> 226;
            case 142 -> 234;
            case 143 -> 158;
            case 144 -> 198;
            case 145 -> 177;
            case 146 -> 88;
            case 147 -> 81;
            case 148 -> 27;
            case 149 -> 210;
            case 150 -> 2;
            case 151 -> 101;
            case 152 -> 65;
            case 153 -> 45;
            case 154 -> 246;
            case 155 -> 16;
            case 156 -> 33;
            case 157 -> 76;
            case 158 -> 56;
            case 159 -> 169;
            case 160 -> 188;
            case 161 -> 163;
            case 162 -> 235;
            case 163 -> 19;
            case 164 -> 252;
            case 165 -> 103;
            case 166 -> 139;
            case 167 -> 42;
            case 168 -> 156;
            case 169 -> 52;
            case 170 -> 240;
            case 171 -> 11;
            case 172 -> 135;
            case 173 -> 35;
            case 174 -> 228;
            case 175 -> 116;
            case 176 -> 143;
            case 177 -> 84;
            case 178 -> 18;
            case 179 -> 106;
            case 180 -> 115;
            case 181 -> 197;
            case 182 -> 8;
            case 183 -> 187;
            case 184 -> 244;
            case 185 -> 207;
            case 186 -> 77;
            case 187 -> 44;
            case 188 -> 175;
            case 189 -> 138;
            case 190 -> 231;
            case 191 -> 120;
            case 192 -> 251;
            case 193 -> 122;
            case 194 -> 201;
            case 195 -> 39;
            case 196 -> 250;
            case 197 -> 204;
            case 198 -> 183;
            case 199 -> 203;
            case 200 -> 130;
            case 201 -> 249;
            case 202 -> 179;
            case 203 -> 57;
            case 204 -> 165;
            case 205 -> 224;
            case 206 -> 186;
            case 207 -> 59;
            case 208 -> 37;
            case 209 -> 21;
            case 210 -> 253;
            case 211 -> 1;
            case 212 -> 134;
            case 213 -> 41;
            case 214 -> 208;
            case 215 -> 200;
            case 216 -> 100;
            case 217 -> 176;
            case 218 -> 181;
            case 219 -> 105;
            case 220 -> 85;
            case 221 -> 60;
            case 222 -> 151;
            case 223 -> 40;
            case 224 -> 31;
            case 225 -> 92;
            case 226 -> 211;
            case 227 -> 109;
            case 228 -> 70;
            case 229 -> 117;
            case 230 -> 69;
            case 231 -> 153;
            case 232 -> 150;
            case 233 -> 218;
            case 234 -> 171;
            case 235 -> 80;
            case 236 -> 62;
            case 237 -> 23;
            case 238 -> 189;
            case 239 -> 155;
            case 240 -> 172;
            case 241 -> 149;
            case 242 -> 230;
            case 243 -> 61;
            case 244 -> 223;
            case 245 -> 55;
            case 246 -> 93;
            case 247 -> 173;
            case 248 -> 3;
            case 249 -> 213;
            case 250 -> 205;
            case 251 -> 193;
            case 252 -> 180;
            case 253 -> 162;
            case 254 -> 216;
            default -> 237;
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
      private static boolean IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl;
      private static String[] a;
      private static String[] b;

      // PX-FIX jar member (row1): Kotlin synthetic ctor <init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V
      public llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll(kotlin.jvm.internal.DefaultConstructorMarker var1) {
         this();
      }

      private llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll() {
      }

      @JvmStatic
      public final void a(@NotNull RenderTarget var1, @NotNull PoseStack var2, @NotNull Camera var3) {
         short var10001 = -7961;
         short var10002 = 19419;
         Intrinsics.checkNotNullParameter(var1, "renderTarget");
         var10001 = -7962;
         var10002 = 9916;
         Intrinsics.checkNotNullParameter(var2, "eventPoseStack");
         var10001 = -7968;
         var10002 = 4287;
         Intrinsics.checkNotNullParameter(var3, "camera");
         this.a();
         lIllIIlIIIIIlllIllIlIIIlIIIlIIlIIlIIIIlIllIIIlIIlllIllIIlIlIlllIlIlllIlllIIIIlIIIIlII.b(
            IIllIlllIlIIllIlIIIlllIIIIIIllllllIIlIIIIlllIIIllllIIIIIIIlIllIllIIIIllIIIlIllIlIIIlI.i(),
            var2
         );
         IIllIlllIlIIllIlIIIlllIIIIIIllllllIIlIIIIlllIIIllllIIIIIIIlIllIllIIIIllIIIlIllIlIIIlI.a(new IIllIlllIlIIllIlIIIlllIIIIIIllllllIIlIIIIlllIIIllllIIIIIIIlIllIllIIIIllIIIlIllIlIIIlI.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI(
            var1,
            IIllIlllIlIIllIlIIIlllIIIIIIllllllIIlIIIIlllIIIllllIIIIIIIlIllIllIIIIllIIIlIllIlIIIlI.i(),
            var3,
            IIllIlllIlIIllIlIIIlllIIIIIIllllllIIlIIIIlllIIIllllIIIIIIIlIllIllIIIIllIIIlIllIlIIIlI.j()
         ));
      }

      @JvmStatic
      public final void a() {
         boolean var1 = c();
         if (!var1) {
            IIllIlllIlIIllIlIIIlllIIIIIIllllllIIlIIIIlllIIIllllIIIIIIIlIllIllIIIIllIIIlIllIlIIIlI.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI var10000 = IIllIlllIlIIllIlIIIlllIIIIIIllllllIIlIIIIlllIIIllllIIIIIIIlIllIllIIIIllIIIlIllIlIIIlI.k();
            if (var10000 != null) {
               IIllIlllIlIIllIlIIIlllIIIIIIllllllIIlIIIIlllIIIllllIIIIIIIlIllIllIIIIllIIIlIllIlIIIlI.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI var2 = var10000;
               IIlIIlIlIlllIIIlIIllllIlllIlIIlIlIIIlIllIIlIlIllIlIlllIllIlIlIIlIIllIIIllIlIIlIIlIllI.a(var2.g(), var2.d(), null, 2, null);
               IIllIlllIlIIllIlIIIlllIIIIIIllllllIIlIIIIlllIIIllllIIIIIIIlIllIllIIIIllIIIlIllIlIIIlI.a((IIllIlllIlIIllIlIIIlllIIIIIIllllllIIlIIIIlllIIIllllIIIIIIIlIllIllIIIIllIIIlIllIlIIIlI.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI)null);
               return;
            }
         }
      }

      @JvmStatic
      @PublishedApi
      @NotNull
      public final IIllIlllIlIIllIlIIIlllIIIIIIllllllIIlIIIIlllIIIllllIIIIIIIlIllIllIIIIllIIIlIllIlIIIlI b(
         @NotNull RenderTarget var1, @NotNull PoseStack var2, @NotNull Camera var3
      ) {
         boolean var10000 = c();
         short var10002 = -7966;
         short var10003 = -29954;
         Intrinsics.checkNotNullParameter(var1, "renderTarget");
         var10002 = -7965;
         var10003 = 3553;
         Intrinsics.checkNotNullParameter(var2, "poseStack");
         var10002 = -7967;
         var10003 = 19668;
         Intrinsics.checkNotNullParameter(var3, "camera");
         IIllIlllIlIIllIlIIIlllIIIIIIllllllIIlIIIIlllIIIllllIIIIIIIlIllIllIIIIllIIIlIllIlIIIlI.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI var5 = IIllIlllIlIIllIlIIIlllIIIIIIllllllIIlIIIIlllIIIllllIIIIIIIlIllIllIIIIllIIIlIllIlIIIlI.k();
         boolean var4 = var10000;
         if ((var4 || var5 != null) && var5.d() == var1) {
            return new IIllIlllIlIIllIlIIIlllIIIIIIllllllIIlIIIIlllIIIllllIIIIIIIlIllIllIIIIllIIIlIllIlIIIlI(var1, var5.e(), var5.f(), var5.g(), true);
         }
         return new IIllIlllIlIIllIlIIIlllIIIIIIllllllIIlIIIIlllIIIllllIIIIIIIlIllIllIIIIllIIIlIllIlIIIlI(var1, var2, var3, new IIlIIlIlIlllIIIlIIllllIlllIlIIlIlIIIlIllIIlIlIllIlIlllIllIlIlIIlIIllIIIllIlIIlIIlIllI(), false);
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

      // $VF: Irreducible bytecode was duplicated to produce valid code
      static {
      char[] var20 = null; // PX-FIX
   pxClinit: {
         String[] var5 = new String[6];
         int var3 = 0;
         String var2 = "6¤0½«îªan\f\fæ(¿ \u0089\u001eIrøÙ\u0003\u0006£Xííìñ\u0006fFU.û\u0089";
         int var4 = "6¤0½«îªan\f\fæ(¿ \u0089\u001eIrøÙ\u0003\u0006£Xííìñ\u0006fFU.û\u0089".length();
         char var1 = '\t';
         b(true);
         int var8 = -1;

         label52:
         while (true) {
            byte var10000 = 20;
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
                        case 0 -> 56;
                        case 1 -> 73;
                        case 2 -> 106;
                        case 3 -> 113;
                        case 4 -> 56;
                        case 5 -> 92;
                        default -> 22;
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
                        b = new String[6];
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

                     var2 = "ÛÍÛÓW\rùÐ\u0087ÂnM\u000e\u0086\u0012\u008eS\u0086tË\u008b\u008aÍ+\u000b\u0011É";
                     var4 = "ÛÍÛÓW\rùÐ\u0087ÂnM\u000e\u0086\u0012\u008eS\u0086tË\u008b\u008aÍ+\u000b\u0011É".length();
                     var1 = '\f';
                     var8 = -1;
               }

               var10000 = 28;
               var10001 = var2.substring(++var8, var8 + var1);
               var10002 = 0;
            }
         }
      }
}

      private static String a(int var0, int var1) {
         int var2 = (var0 ^ -7965) & 65535;
         if (b[var2] == null) {
            char[] var3 = a[var2].toCharArray();

            short var4 = switch (var3[0] & 0xFF) {
               case 0 -> 58;
               case 1 -> 146;
               case 2 -> 206;
               case 3 -> 186;
               case 4 -> 105;
               case 5 -> 218;
               case 6 -> 91;
               case 7 -> 122;
               case 8 -> 152;
               case 9 -> 219;
               case 10 -> 240;
               case 11 -> 144;
               case 12 -> 121;
               case 13 -> 99;
               case 14 -> 48;
               case 15 -> 104;
               case 16 -> 28;
               case 17 -> 88;
               case 18 -> 180;
               case 19 -> 249;
               case 20 -> 212;
               case 21 -> 211;
               case 22 -> 57;
               case 23 -> 39;
               case 24 -> 11;
               case 25 -> 164;
               case 26 -> 119;
               case 27 -> 110;
               case 28 -> 15;
               case 29 -> 62;
               case 30 -> 83;
               case 31 -> 138;
               case 32 -> 172;
               case 33 -> 10;
               case 34 -> 3;
               case 35 -> 32;
               case 36 -> 217;
               case 37 -> 33;
               case 38 -> 224;
               case 39 -> 21;
               case 40 -> 82;
               case 41 -> 90;
               case 42 -> 135;
               case 43 -> 49;
               case 44 -> 24;
               case 45 -> 250;
               case 46 -> 0;
               case 47 -> 71;
               case 48 -> 234;
               case 49 -> 247;
               case 50 -> 184;
               case 51 -> 154;
               case 52 -> 26;
               case 53 -> 198;
               case 54 -> 6;
               case 55 -> 155;
               case 56 -> 22;
               case 57 -> 238;
               case 58 -> 188;
               case 59 -> 199;
               case 60 -> 100;
               case 61 -> 216;
               case 62 -> 125;
               case 63 -> 16;
               case 64 -> 9;
               case 65 -> 162;
               case 66 -> 61;
               case 67 -> 102;
               case 68 -> 103;
               case 69 -> 89;
               case 70 -> 177;
               case 71 -> 230;
               case 72 -> 160;
               case 73 -> 108;
               case 74 -> 150;
               case 75 -> 133;
               case 76 -> 107;
               case 77 -> 229;
               case 78 -> 87;
               case 79 -> 56;
               case 80 -> 209;
               case 81 -> 77;
               case 82 -> 127;
               case 83 -> 169;
               case 84 -> 128;
               case 85 -> 176;
               case 86 -> 92;
               case 87 -> 149;
               case 88 -> 136;
               case 89 -> 95;
               case 90 -> 210;
               case 91 -> 239;
               case 92 -> 235;
               case 93 -> 93;
               case 94 -> 190;
               case 95 -> 41;
               case 96 -> 63;
               case 97 -> 196;
               case 98 -> 168;
               case 99 -> 97;
               case 100 -> 70;
               case 101 -> 173;
               case 102 -> 36;
               case 103 -> 53;
               case 104 -> 117;
               case 105 -> 243;
               case 106 -> 182;
               case 107 -> 132;
               case 108 -> 148;
               case 109 -> 202;
               case 110 -> 98;
               case 111 -> 201;
               case 112 -> 72;
               case 113 -> 174;
               case 114 -> 115;
               case 115 -> 178;
               case 116 -> 163;
               case 117 -> 23;
               case 118 -> 204;
               case 119 -> 252;
               case 120 -> 215;
               case 121 -> 153;
               case 122 -> 220;
               case 123 -> 139;
               case 124 -> 118;
               case 125 -> 42;
               case 126 -> 185;
               case 127 -> 84;
               case 128 -> 157;
               case 129 -> 242;
               case 130 -> 143;
               case 131 -> 244;
               case 132 -> 60;
               case 133 -> 34;
               case 134 -> 14;
               case 135 -> 255;
               case 136 -> 19;
               case 137 -> 228;
               case 138 -> 113;
               case 139 -> 129;
               case 140 -> 59;
               case 141 -> 45;
               case 142 -> 65;
               case 143 -> 232;
               case 144 -> 1;
               case 145 -> 130;
               case 146 -> 12;
               case 147 -> 80;
               case 148 -> 158;
               case 149 -> 175;
               case 150 -> 181;
               case 151 -> 116;
               case 152 -> 31;
               case 153 -> 213;
               case 154 -> 236;
               case 155 -> 166;
               case 156 -> 30;
               case 157 -> 2;
               case 158 -> 225;
               case 159 -> 68;
               case 160 -> 106;
               case 161 -> 248;
               case 162 -> 245;
               case 163 -> 69;
               case 164 -> 67;
               case 165 -> 18;
               case 166 -> 35;
               case 167 -> 25;
               case 168 -> 227;
               case 169 -> 159;
               case 170 -> 193;
               case 171 -> 27;
               case 172 -> 183;
               case 173 -> 147;
               case 174 -> 120;
               case 175 -> 207;
               case 176 -> 165;
               case 177 -> 66;
               case 178 -> 13;
               case 179 -> 46;
               case 180 -> 223;
               case 181 -> 161;
               case 182 -> 52;
               case 183 -> 44;
               case 184 -> 208;
               case 185 -> 101;
               case 186 -> 222;
               case 187 -> 74;
               case 188 -> 203;
               case 189 -> 131;
               case 190 -> 51;
               case 191 -> 55;
               case 192 -> 156;
               case 193 -> 124;
               case 194 -> 145;
               case 195 -> 141;
               case 196 -> 200;
               case 197 -> 151;
               case 198 -> 37;
               case 199 -> 5;
               case 200 -> 85;
               case 201 -> 109;
               case 202 -> 126;
               case 203 -> 170;
               case 204 -> 241;
               case 205 -> 233;
               case 206 -> 237;
               case 207 -> 123;
               case 208 -> 64;
               case 209 -> 187;
               case 210 -> 189;
               case 211 -> 253;
               case 212 -> 214;
               case 213 -> 81;
               case 214 -> 167;
               case 215 -> 96;
               case 216 -> 47;
               case 217 -> 86;
               case 218 -> 194;
               case 219 -> 254;
               case 220 -> 231;
               case 221 -> 54;
               case 222 -> 246;
               case 223 -> 17;
               case 224 -> 4;
               case 225 -> 111;
               case 226 -> 134;
               case 227 -> 7;
               case 228 -> 226;
               case 229 -> 171;
               case 230 -> 40;
               case 231 -> 8;
               case 232 -> 38;
               case 233 -> 191;
               case 234 -> 197;
               case 235 -> 20;
               case 236 -> 73;
               case 237 -> 221;
               case 238 -> 75;
               case 239 -> 192;
               case 240 -> 94;
               case 241 -> 112;
               case 242 -> 195;
               case 243 -> 179;
               case 244 -> 79;
               case 245 -> 114;
               case 246 -> 205;
               case 247 -> 50;
               case 248 -> 140;
               case 249 -> 137;
               case 250 -> 251;
               case 251 -> 142;
               case 252 -> 29;
               case 253 -> 43;
               case 254 -> 76;
               default -> 78;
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

      record IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI(
         @NotNull RenderTarget d,
         @NotNull PoseStack e,
         @NotNull Camera f,
         @NotNull IIlIIlIlIlllIIIlIIllllIlllIlIIlIlIIIlIllIIlIlIllIlIlllIllIlIlIIlIIllIIIllIlIIlIIlIllI g
      ) {
         private static String[] a;
         private static String[] b;

         public IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI(
            @NotNull RenderTarget d,
            @NotNull PoseStack e,
            @NotNull Camera f,
            @NotNull IIlIIlIlIlllIIIlIIllllIlllIlIIlIlIIIlIllIIlIlIllIlIlllIllIlIlIIlIIllIIIllIlIIlIIlIllI g
         ) {
            short var10001 = 12653;
            short var10002 = -19083;
            Intrinsics.checkNotNullParameter(d, "renderTarget");
            var10001 = 12655;
            var10002 = 12075;
            Intrinsics.checkNotNullParameter(e, "poseStack");
            var10001 = 12642;
            var10002 = 11297;
            Intrinsics.checkNotNullParameter(f, "camera");
            var10001 = 12640;
            var10002 = -14623;
            Intrinsics.checkNotNullParameter(g, "collector");
                        this.d = d;
            this.e = e;
            this.f = f;
            this.g = g;
         }

         @NotNull
         public final RenderTarget h() {
            return this.d;
         }

         @NotNull
         public final PoseStack i() {
            return this.e;
         }

         @NotNull
         public final Camera j() {
            return this.f;
         }

         @NotNull
         public final IIlIIlIlIlllIIIlIIllllIlllIlIIlIlIIIlIllIIlIlIllIlIlllIllIlIlIIlIIllIIIllIlIIlIIlIllI k() {
            return this.g;
         }

         @NotNull
         public final IIllIlllIlIIllIlIIIlllIIIIIIllllllIIlIIIIlllIIIllllIIIIIIIlIllIllIIIIllIIIlIllIlIIIlI.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI a(
            @NotNull RenderTarget var1,
            @NotNull PoseStack var2,
            @NotNull Camera var3,
            @NotNull IIlIIlIlIlllIIIlIIllllIlllIlIIlIlIIIlIllIIlIlIllIlIlllIllIlIlIIlIIllIIIllIlIIlIIlIllI var4
         ) {
            short var10001 = 12652;
            short var10002 = 10710;
            Intrinsics.checkNotNullParameter(var1, "renderTarget");
            var10001 = 12643;
            var10002 = 21135;
            Intrinsics.checkNotNullParameter(var2, "poseStack");
            var10001 = 12654;
            var10002 = 23971;
            Intrinsics.checkNotNullParameter(var3, "camera");
            var10001 = 12648;
            var10002 = -11145;
            Intrinsics.checkNotNullParameter(var4, "collector");
            return new IIllIlllIlIIllIlIIIlllIIIIIIllllllIIlIIIIlllIIIllllIIIIIIIlIllIllIIIIllIIIlIllIlIIIlI.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI(
               var1, var2, var3, var4
            );
         }

         @NotNull
         @Override
         public String toString() {
            short var10000 = 12650;
            IIlIIlIlIlllIIIlIIllllIlllIlIIlIlIIIlIllIIlIlIllIlIlllIllIlIlIIlIIllIIIllIlIIlIIlIllI var1 = this.g;
            Camera var2 = this.f;
            PoseStack var3 = this.e;
            RenderTarget var4 = this.d;
            short var10001 = 2673;
            short var10002 = 12649;
            short var10003 = 16262;
            short var10004 = 12651;
            short var10005 = -15225;
            short var10006 = 12641;
            short var10007 = 18221;
            return "ActiveWorldFrame(renderTarget=" + var4 + ", poseStack=" + var3 + ", camera=" + var2 + ", collector=" + var1 + ")";
         }

         @Override
         public int hashCode() {
            int var1 = this.d.hashCode();
            var1 = var1 * 31 + this.e.hashCode();
            var1 = var1 * 31 + this.f.hashCode();
            return var1 * 31 + this.g.hashCode();
         }

         @Override
         public boolean equals(@Nullable Object var1) {
            boolean var2 = IIllIlllIlIIllIlIIIlllIIIIIIllllllIIlIIIIlllIIIllllIIIIIIIlIllIllIIIIllIIIlIllIlIIIlI.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll.c();
            Object var10000 = this;
            if (!var2) {
               if (this == var1) {
                  return true;
               }

               var10000 = var1;
            }

            if (!var2) {
               if (!(
                  var10000 instanceof IIllIlllIlIIllIlIIIlllIIIIIIllllllIIlIIIIlllIIIllllIIIIIIIlIllIllIIIIllIIIlIllIlIIIlI.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI
               )) {
                  return false;
               }

               var10000 = var1;
            }

            IIllIlllIlIIllIlIIIlllIIIIIIllllllIIlIIIIlllIIIllllIIIIIIIlIllIllIIIIllIIIlIllIlIIIlI.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI var3 = (IIllIlllIlIIllIlIIIlllIIIIIIllllllIIlIIIIlllIIIllllIIIIIIIlIllIllIIIIllIIIlIllIlIIIlI.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI)var10000;
            boolean var4 = Intrinsics.areEqual(this.d, var3.d);
            if (!var2) {
               if (!var4) {
                  return false;
               }

               var4 = Intrinsics.areEqual(this.e, var3.e);
            }

            if (!var2) {
               if (!var4) {
                  return false;
               }

               var4 = Intrinsics.areEqual(this.f, var3.f);
            }

            if (!var2) {
               if (!var4) {
                  return false;
               }

               var4 = Intrinsics.areEqual(this.g, var3.g);
            }

            if (!var2) {
               if (!var4) {
                  return false;
               }

               var4 = true;
            }

            return var4;
         }

         // PX-FIX jar member (row2): Kotlin synthetic default-args bridge; jar descriptor (LIllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI;LRenderTarget;LPoseStack;LCamera;LIIlIIlIlIlllIIIlIIllllIlllIlIIlIlIIIlIllIIlIlIllIlIlllIllIlIlIIlIIllIIIllIlIIlIIlIllI;ILjava/lang/Object;)LIllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI;
         public static IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI a(
            IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI var0,
            RenderTarget var1,
            PoseStack var2,
            Camera var3,
            IIlIIlIlIlllIIIlIIllllIlllIlIIlIlIIIlIllIIlIlIllIlIlllIllIlIlIIlIIllIIIllIlIIlIIlIllI var4,
            int var5,
            Object var6
         ) {
            boolean var7 = b();
            if ((var5 & 1) != 0 && var7) {
               var1 = var0.d;
            }

            if ((var5 & 2) != 0 && var7) {
               var2 = var0.e;
            }

            if ((var5 & 4) != 0 && var7) {
               var3 = var0.f;
            }

            if ((var5 & (var7 ? 8 : 1)) != 0) {
               var4 = var0.g;
            }

            return var0.a(var1, var2, var3, var4);
         }

         // $VF: Irreducible bytecode was duplicated to produce valid code
         static {
      char[] var20 = null; // PX-FIX
   pxClinit: {
            String[] var5 = new String[12];
            int var3 = 0;
            String var2 = "Í¢ê\u0000\u0084\u001e\u0007¹ø\u001e\u0094y\u0016Xõ\u001ct÷X\u0089B-äo\u001fÜ\u00921¡B¼\\\u0014\u008fÎæÅ \u0095ù\fo\u0080\u00adJ\u0003\u0098\u000b| \u008f3x\t\u008dØKäV(R·Û\t.\u0011QÔß\u0011\u0086iï\u0006ù\u0099Ä\n\u0091ß\fÌ?R[7Ç^w~]\u0087ï\f\u0090ÌÙ%F\bp\u008e»b?\b\tm\u00139\u0094Ò\u0019'hÛ\u0006\u0016-9\u009c.\r";
            int var4 = "Í¢ê\u0000\u0084\u001e\u0007¹ø\u001e\u0094y\u0016Xõ\u001ct÷X\u0089B-äo\u001fÜ\u00921¡B¼\\\u0014\u008fÎæÅ \u0095ù\fo\u0080\u00adJ\u0003\u0098\u000b| \u008f3x\t\u008dØKäV(R·Û\t.\u0011QÔß\u0011\u0086iï\u0006ù\u0099Ä\n\u0091ß\fÌ?R[7Ç^w~]\u0087ï\f\u0090ÌÙ%F\bp\u008e»b?\b\tm\u00139\u0094Ò\u0019'hÛ\u0006\u0016-9\u009c.\r"
               .length();
            char var1 = '\t';
            int var8 = -1;

            label52:
            while (true) {
               byte var10000 = 58;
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
                           case 0 -> 70;
                           case 1 -> 98;
                           case 2 -> 44;
                           case 3 -> 32;
                           case 4 -> 67;
                           case 5 -> 79;
                           default -> 48;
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
                           b = new String[12];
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

                        var2 = "%#F\u008f¡\u0098$ò\u0091\u0016\u001aw\tÏÚ²\u0015Ø§2÷f";
                        var4 = "%#F\u008f¡\u0098$ò\u0091\u0016\u001aw\tÏÚ²\u0015Ø§2÷f".length();
                        var1 = '\f';
                        var8 = -1;
                  }

                  var10000 = 68;
                  var10001 = var2.substring(++var8, var8 + var1);
                  var10002 = 0;
               }
            }
         }
}

         private static String a(int var0, int var1) {
            int var2 = (var0 ^ 12651) & 65535;
            if (b[var2] == null) {
               char[] var3 = a[var2].toCharArray();

               short var4 = switch (var3[0] & 0xFF) {
                  case 0 -> 109;
                  case 1 -> 173;
                  case 2 -> 251;
                  case 3 -> 227;
                  case 4 -> 68;
                  case 5 -> 202;
                  case 6 -> 3;
                  case 7 -> 191;
                  case 8 -> 57;
                  case 9 -> 212;
                  case 10 -> 163;
                  case 11 -> 80;
                  case 12 -> 1;
                  case 13 -> 115;
                  case 14 -> 160;
                  case 15 -> 118;
                  case 16 -> 77;
                  case 17 -> 46;
                  case 18 -> 255;
                  case 19 -> 71;
                  case 20 -> 162;
                  case 21 -> 99;
                  case 22 -> 59;
                  case 23 -> 7;
                  case 24 -> 248;
                  case 25 -> 129;
                  case 26 -> 245;
                  case 27 -> 23;
                  case 28 -> 247;
                  case 29 -> 48;
                  case 30 -> 225;
                  case 31 -> 44;
                  case 32 -> 6;
                  case 33 -> 241;
                  case 34 -> 156;
                  case 35 -> 112;
                  case 36 -> 122;
                  case 37 -> 231;
                  case 38 -> 73;
                  case 39 -> 34;
                  case 40 -> 45;
                  case 41 -> 11;
                  case 42 -> 96;
                  case 43 -> 83;
                  case 44 -> 208;
                  case 45 -> 49;
                  case 46 -> 250;
                  case 47 -> 183;
                  case 48 -> 79;
                  case 49 -> 215;
                  case 50 -> 75;
                  case 51 -> 216;
                  case 52 -> 2;
                  case 53 -> 12;
                  case 54 -> 146;
                  case 55 -> 124;
                  case 56 -> 4;
                  case 57 -> 28;
                  case 58 -> 154;
                  case 59 -> 167;
                  case 60 -> 203;
                  case 61 -> 70;
                  case 62 -> 106;
                  case 63 -> 55;
                  case 64 -> 148;
                  case 65 -> 184;
                  case 66 -> 224;
                  case 67 -> 144;
                  case 68 -> 213;
                  case 69 -> 62;
                  case 70 -> 93;
                  case 71 -> 244;
                  case 72 -> 130;
                  case 73 -> 39;
                  case 74 -> 40;
                  case 75 -> 102;
                  case 76 -> 209;
                  case 77 -> 110;
                  case 78 -> 89;
                  case 79 -> 117;
                  case 80 -> 232;
                  case 81 -> 178;
                  case 82 -> 9;
                  case 83 -> 199;
                  case 84 -> 249;
                  case 85 -> 187;
                  case 86 -> 30;
                  case 87 -> 205;
                  case 88 -> 150;
                  case 89 -> 14;
                  case 90 -> 119;
                  case 91 -> 139;
                  case 92 -> 230;
                  case 93 -> 82;
                  case 94 -> 43;
                  case 95 -> 237;
                  case 96 -> 32;
                  case 97 -> 67;
                  case 98 -> 221;
                  case 99 -> 105;
                  case 100 -> 228;
                  case 101 -> 177;
                  case 102 -> 29;
                  case 103 -> 206;
                  case 104 -> 26;
                  case 105 -> 132;
                  case 106 -> 24;
                  case 107 -> 220;
                  case 108 -> 121;
                  case 109 -> 180;
                  case 110 -> 116;
                  case 111 -> 253;
                  case 112 -> 111;
                  case 113 -> 235;
                  case 114 -> 197;
                  case 115 -> 181;
                  case 116 -> 120;
                  case 117 -> 0;
                  case 118 -> 172;
                  case 119 -> 164;
                  case 120 -> 201;
                  case 121 -> 138;
                  case 122 -> 174;
                  case 123 -> 35;
                  case 124 -> 86;
                  case 125 -> 94;
                  case 126 -> 133;
                  case 127 -> 141;
                  case 128 -> 246;
                  case 129 -> 204;
                  case 130 -> 47;
                  case 131 -> 134;
                  case 132 -> 137;
                  case 133 -> 189;
                  case 134 -> 192;
                  case 135 -> 239;
                  case 136 -> 107;
                  case 137 -> 126;
                  case 138 -> 22;
                  case 139 -> 65;
                  case 140 -> 52;
                  case 141 -> 211;
                  case 142 -> 182;
                  case 143 -> 69;
                  case 144 -> 158;
                  case 145 -> 60;
                  case 146 -> 8;
                  case 147 -> 53;
                  case 148 -> 161;
                  case 149 -> 210;
                  case 150 -> 85;
                  case 151 -> 171;
                  case 152 -> 219;
                  case 153 -> 128;
                  case 154 -> 72;
                  case 155 -> 207;
                  case 156 -> 95;
                  case 157 -> 103;
                  case 158 -> 16;
                  case 159 -> 84;
                  case 160 -> 218;
                  case 161 -> 151;
                  case 162 -> 61;
                  case 163 -> 155;
                  case 164 -> 33;
                  case 165 -> 17;
                  case 166 -> 140;
                  case 167 -> 168;
                  case 168 -> 78;
                  case 169 -> 54;
                  case 170 -> 114;
                  case 171 -> 145;
                  case 172 -> 195;
                  case 173 -> 193;
                  case 174 -> 152;
                  case 175 -> 81;
                  case 176 -> 179;
                  case 177 -> 234;
                  case 178 -> 27;
                  case 179 -> 254;
                  case 180 -> 186;
                  case 181 -> 113;
                  case 182 -> 233;
                  case 183 -> 185;
                  case 184 -> 25;
                  case 185 -> 58;
                  case 186 -> 131;
                  case 187 -> 198;
                  case 188 -> 88;
                  case 189 -> 236;
                  case 190 -> 98;
                  case 191 -> 223;
                  case 192 -> 169;
                  case 193 -> 147;
                  case 194 -> 214;
                  case 195 -> 125;
                  case 196 -> 149;
                  case 197 -> 176;
                  case 198 -> 136;
                  case 199 -> 50;
                  case 200 -> 100;
                  case 201 -> 21;
                  case 202 -> 108;
                  case 203 -> 37;
                  case 204 -> 190;
                  case 205 -> 51;
                  case 206 -> 217;
                  case 207 -> 42;
                  case 208 -> 20;
                  case 209 -> 41;
                  case 210 -> 238;
                  case 211 -> 175;
                  case 212 -> 5;
                  case 213 -> 243;
                  case 214 -> 165;
                  case 215 -> 31;
                  case 216 -> 13;
                  case 217 -> 196;
                  case 218 -> 135;
                  case 219 -> 252;
                  case 220 -> 101;
                  case 221 -> 15;
                  case 222 -> 240;
                  case 223 -> 188;
                  case 224 -> 226;
                  case 225 -> 87;
                  case 226 -> 127;
                  case 227 -> 242;
                  case 228 -> 36;
                  case 229 -> 19;
                  case 230 -> 10;
                  case 231 -> 63;
                  case 232 -> 200;
                  case 233 -> 76;
                  case 234 -> 38;
                  case 235 -> 153;
                  case 236 -> 56;
                  case 237 -> 90;
                  case 238 -> 74;
                  case 239 -> 91;
                  case 240 -> 18;
                  case 241 -> 229;
                  case 242 -> 170;
                  case 243 -> 64;
                  case 244 -> 104;
                  case 245 -> 159;
                  case 246 -> 66;
                  case 247 -> 92;
                  case 248 -> 222;
                  case 249 -> 143;
                  case 250 -> 97;
                  case 251 -> 166;
                  case 252 -> 194;
                  case 253 -> 123;
                  case 254 -> 157;
                  default -> 142;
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
   }

   static final class IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI
      extends kotlin.jvm.internal.FunctionReferenceImpl
      implements kotlin.jvm.functions.Function0 {
      public static IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl;
      private static String[] a;
      private static String[] b;

      IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI() {
         short var10003 = 6536;
         short var10004 = 23554;
         var10004 = 6537;
         short var10005 = 16680;
         super(0, IdentityHashMap.class, "<init>", "<init>()V", 0);
      }

      public final IdentityHashMap<BufferBuilder, IIIIIlIllIlIllIIIlllIlIlllIllIlIIllllllIlIIIlllllllIIllIlIlllllIlIlIIIIlIllIllIIlIlIl> a() {
         return new IdentityHashMap<>();
      }

      @Override
      public Object invoke() {
         return this.a();
      }

      // $VF: Irreducible bytecode was duplicated to produce valid code
      static {
         String[] var5 = new String[2];
         int var3 = 0;
         String var2 = "3\u00ad>~\u00bc\u00fe\t\u00db\u00d6#\u0011\u001f\u0013\u0016(\u00b2";
         int var4 = "3\u00ad>~\u00bc\u00fe\t\u00db\u00d6#\u0011\u001f\u0013\u0016(\u00b2".length();
         char var1 = 6;
         int var0 = -1;

         while (true) {
            char[] var10002;
            label38: {
               char[] var10003 = var2.substring(++var0, var0 + var1).toCharArray();
               int var10004 = var10003.length;
               int var6 = 0;
               byte var13 = 99;
               var10002 = var10003;
               int var8 = var10004;
               byte var16;
               char[] var10005;
               int var10006;
               if (var10004 <= 1) {
                  var10005 = var10003;
                  var16 = 99;
                  var10006 = var6;
               } else {
                  var13 = 99;
                  var8 = var10004;
                  if (var10004 <= var6) {
                     break label38;
                  }

                  var10005 = var10003;
                  var16 = 99;
                  var10006 = var6;
               }

               while (true) {
                  var10005[var10006] = (char)(var10005[var10006] ^ var16 ^ switch (var6 % 7) {
                     case 0 -> 60;
                     case 1 -> 13;
                     case 2 -> 5;
                     case 3 -> 72;
                     case 4 -> 3;
                     case 5 -> 77;
                     default -> 72;
                  });
                  var6++;
                  if (var13 == 0) {
                     var10006 = var13;
                     var10005 = var10002;
                     var16 = var13;
                  } else {
                     if (var8 <= var6) {
                        break;
                     }

                     var10005 = var10002;
                     var16 = var13;
                     var10006 = var6;
                  }
               }
            }

            String var15 = new String(var10002).intern();
            byte var10 = -1;
            var5[var3++] = var15;
            if ((var0 += var1) >= var4) {
               a = var5;
               b = new String[2];
               IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl = new IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI();
               break;
            }

            var1 = var2.charAt(var0);
         }
      }

      private static String a(int var0, int var1) {
         int var2 = (var0 ^ 6536) & 65535;
         if (b[var2] == null) {
            char[] var3 = a[var2].toCharArray();

            short var4 = switch (var3[0] & 0xFF) {
               case 0 -> 159;
               case 1 -> 138;
               case 2 -> 170;
               case 3 -> 132;
               case 4 -> 110;
               case 5 -> 109;
               case 6 -> 187;
               case 7 -> 156;
               case 8 -> 43;
               case 9 -> 69;
               case 10 -> 252;
               case 11 -> 216;
               case 12 -> 197;
               case 13 -> 124;
               case 14 -> 6;
               case 15 -> 241;
               case 16 -> 100;
               case 17 -> 149;
               case 18 -> 29;
               case 19 -> 251;
               case 20 -> 191;
               case 21 -> 212;
               case 22 -> 226;
               case 23 -> 3;
               case 24 -> 13;
               case 25 -> 240;
               case 26 -> 7;
               case 27 -> 113;
               case 28 -> 228;
               case 29 -> 166;
               case 30 -> 247;
               case 31 -> 99;
               case 32 -> 49;
               case 33 -> 87;
               case 34 -> 165;
               case 35 -> 52;
               case 36 -> 213;
               case 37 -> 72;
               case 38 -> 146;
               case 39 -> 63;
               case 40 -> 183;
               case 41 -> 60;
               case 42 -> 0;
               case 43 -> 195;
               case 44 -> 234;
               case 45 -> 75;
               case 46 -> 120;
               case 47 -> 128;
               case 48 -> 232;
               case 49 -> 242;
               case 50 -> 115;
               case 51 -> 22;
               case 52 -> 172;
               case 53 -> 116;
               case 54 -> 167;
               case 55 -> 204;
               case 56 -> 2;
               case 57 -> 36;
               case 58 -> 121;
               case 59 -> 68;
               case 60 -> 221;
               case 61 -> 148;
               case 62 -> 23;
               case 63 -> 42;
               case 64 -> 11;
               case 65 -> 67;
               case 66 -> 225;
               case 67 -> 108;
               case 68 -> 215;
               case 69 -> 188;
               case 70 -> 171;
               case 71 -> 181;
               case 72 -> 58;
               case 73 -> 103;
               case 74 -> 96;
               case 75 -> 139;
               case 76 -> 162;
               case 77 -> 15;
               case 78 -> 246;
               case 79 -> 160;
               case 80 -> 143;
               case 81 -> 37;
               case 82 -> 192;
               case 83 -> 176;
               case 84 -> 122;
               case 85 -> 51;
               case 86 -> 123;
               case 87 -> 219;
               case 88 -> 53;
               case 89 -> 150;
               case 90 -> 231;
               case 91 -> 142;
               case 92 -> 73;
               case 93 -> 54;
               case 94 -> 144;
               case 95 -> 179;
               case 96 -> 125;
               case 97 -> 130;
               case 98 -> 236;
               case 99 -> 133;
               case 100 -> 164;
               case 101 -> 111;
               case 102 -> 218;
               case 103 -> 55;
               case 104 -> 135;
               case 105 -> 153;
               case 106 -> 201;
               case 107 -> 101;
               case 108 -> 178;
               case 109 -> 14;
               case 110 -> 57;
               case 111 -> 85;
               case 112 -> 185;
               case 113 -> 61;
               case 114 -> 4;
               case 115 -> 18;
               case 116 -> 71;
               case 117 -> 119;
               case 118 -> 117;
               case 119 -> 86;
               case 120 -> 227;
               case 121 -> 250;
               case 122 -> 182;
               case 123 -> 47;
               case 124 -> 12;
               case 125 -> 76;
               case 126 -> 34;
               case 127 -> 16;
               case 128 -> 78;
               case 129 -> 10;
               case 130 -> 93;
               case 131 -> 89;
               case 132 -> 112;
               case 133 -> 48;
               case 134 -> 190;
               case 135 -> 141;
               case 136 -> 32;
               case 137 -> 118;
               case 138 -> 193;
               case 139 -> 198;
               case 140 -> 238;
               case 141 -> 237;
               case 142 -> 210;
               case 143 -> 104;
               case 144 -> 152;
               case 145 -> 66;
               case 146 -> 70;
               case 147 -> 235;
               case 148 -> 145;
               case 149 -> 161;
               case 150 -> 9;
               case 151 -> 82;
               case 152 -> 81;
               case 153 -> 211;
               case 154 -> 77;
               case 155 -> 8;
               case 156 -> 208;
               case 157 -> 24;
               case 158 -> 174;
               case 159 -> 20;
               case 160 -> 209;
               case 161 -> 200;
               case 162 -> 137;
               case 163 -> 62;
               case 164 -> 30;
               case 165 -> 175;
               case 166 -> 40;
               case 167 -> 202;
               case 168 -> 158;
               case 169 -> 151;
               case 170 -> 91;
               case 171 -> 180;
               case 172 -> 92;
               case 173 -> 17;
               case 174 -> 147;
               case 175 -> 46;
               case 176 -> 177;
               case 177 -> 243;
               case 178 -> 214;
               case 179 -> 21;
               case 180 -> 194;
               case 181 -> 229;
               case 182 -> 102;
               case 183 -> 50;
               case 184 -> 140;
               case 185 -> 205;
               case 186 -> 155;
               case 187 -> 59;
               case 188 -> 222;
               case 189 -> 126;
               case 190 -> 25;
               case 191 -> 196;
               case 192 -> 97;
               case 193 -> 105;
               case 194 -> 169;
               case 195 -> 220;
               case 196 -> 80;
               case 197 -> 184;
               case 198 -> 245;
               case 199 -> 35;
               case 200 -> 79;
               case 201 -> 154;
               case 202 -> 244;
               case 203 -> 65;
               case 204 -> 134;
               case 205 -> 56;
               case 206 -> 5;
               case 207 -> 249;
               case 208 -> 19;
               case 209 -> 186;
               case 210 -> 224;
               case 211 -> 74;
               case 212 -> 84;
               case 213 -> 230;
               case 214 -> 114;
               case 215 -> 163;
               case 216 -> 64;
               case 217 -> 254;
               case 218 -> 44;
               case 219 -> 239;
               case 220 -> 98;
               case 221 -> 95;
               case 222 -> 45;
               case 223 -> 94;
               case 224 -> 39;
               case 225 -> 131;
               case 226 -> 27;
               case 227 -> 88;
               case 228 -> 199;
               case 229 -> 107;
               case 230 -> 26;
               case 231 -> 189;
               case 232 -> 83;
               case 233 -> 217;
               case 234 -> 28;
               case 235 -> 207;
               case 236 -> 31;
               case 237 -> 129;
               case 238 -> 33;
               case 239 -> 106;
               case 240 -> 253;
               case 241 -> 203;
               case 242 -> 233;
               case 243 -> 136;
               case 244 -> 168;
               case 245 -> 1;
               case 246 -> 206;
               case 247 -> 157;
               case 248 -> 248;
               case 249 -> 41;
               case 250 -> 90;
               case 251 -> 127;
               case 252 -> 173;
               case 253 -> 223;
               case 254 -> 38;
               default -> 255;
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

   static final class IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll
      extends kotlin.jvm.internal.FunctionReferenceImpl
      implements kotlin.jvm.functions.Function1 {
      public static IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl;
      private static String[] a;
      private static String[] b;

      IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll() {
         short var10003 = -30346;
         short var10004 = -23925;
         var10004 = -30348;
         short var10005 = -28697;
         super(1, IdentityHashMap.class, "clear", "clear()V", 0);
      }

      public final void a(IdentityHashMap<BufferBuilder, IIIIIlIllIlIllIIIlllIlIlllIllIlIIllllllIlIIIlllllllIIllIlIlllllIlIlIIIIlIllIllIIlIlIl> var1) {
         short var10001 = -30345;
         short var10002 = -24243;
         Intrinsics.checkNotNullParameter(var1, "p0");
         var1.clear();
      }

      @Override
      public Object invoke(Object var1) {
         this.a((IdentityHashMap<BufferBuilder, IIIIIlIllIlIllIIIlllIlIlllIllIlIIllllllIlIIIlllllllIIllIlIlllllIlIlIIIIlIllIllIIlIlIl>)var1);
         return Unit.INSTANCE;
      }

      // $VF: Irreducible bytecode was duplicated to produce valid code
      static {
         String[] var5 = new String[3];
         int var3 = 0;
         String var2 = "[\u0082\u009e\u00af\u00f7\u0002w\u00fe\b\u00da\u0090\u00ae\u00ed\u00f1\u00fb\u00f2~";
         int var4 = "[\u0082\u009e\u00af\u00f7\u0002w\u00fe\b\u00da\u0090\u00ae\u00ed\u00f1\u00fb\u00f2~".length();
         char var1 = 5;
         int var0 = -1;

         while (true) {
            char[] var10002;
            label38: {
               char[] var10003 = var2.substring(++var0, var0 + var1).toCharArray();
               int var10004 = var10003.length;
               int var6 = 0;
               byte var13 = 80;
               var10002 = var10003;
               int var8 = var10004;
               byte var16;
               char[] var10005;
               int var10006;
               if (var10004 <= 1) {
                  var10005 = var10003;
                  var16 = 80;
                  var10006 = var6;
               } else {
                  var13 = 80;
                  var8 = var10004;
                  if (var10004 <= var6) {
                     break label38;
                  }

                  var10005 = var10003;
                  var16 = 80;
                  var10006 = var6;
               }

               while (true) {
                  var10005[var10006] = (char)(var10005[var10006] ^ var16 ^ switch (var6 % 7) {
                     case 0 -> 6;
                     case 1 -> 59;
                     case 2 -> 5;
                     case 3 -> 66;
                     case 4 -> 101;
                     case 5 -> 49;
                     default -> 47;
                  });
                  var6++;
                  if (var13 == 0) {
                     var10006 = var13;
                     var10005 = var10002;
                     var16 = var13;
                  } else {
                     if (var8 <= var6) {
                        break;
                     }

                     var10005 = var10002;
                     var16 = var13;
                     var10006 = var6;
                  }
               }
            }

            String var15 = new String(var10002).intern();
            byte var10 = -1;
            var5[var3++] = var15;
            if ((var0 += var1) >= var4) {
               a = var5;
               b = new String[3];
               IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl = new IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll();
               break;
            }

            var1 = var2.charAt(var0);
         }
      }

      private static String a(int var0, int var1) {
         int var2 = (var0 ^ -30346) & 65535;
         if (b[var2] == null) {
            char[] var3 = a[var2].toCharArray();

            short var4 = switch (var3[0] & 0xFF) {
               case 0 -> 125;
               case 1 -> 114;
               case 2 -> 16;
               case 3 -> 198;
               case 4 -> 18;
               case 5 -> 102;
               case 6 -> 214;
               case 7 -> 226;
               case 8 -> 229;
               case 9 -> 180;
               case 10 -> 211;
               case 11 -> 92;
               case 12 -> 146;
               case 13 -> 29;
               case 14 -> 70;
               case 15 -> 65;
               case 16 -> 154;
               case 17 -> 107;
               case 18 -> 62;
               case 19 -> 217;
               case 20 -> 201;
               case 21 -> 172;
               case 22 -> 99;
               case 23 -> 117;
               case 24 -> 21;
               case 25 -> 137;
               case 26 -> 44;
               case 27 -> 46;
               case 28 -> 20;
               case 29 -> 237;
               case 30 -> 96;
               case 31 -> 235;
               case 32 -> 31;
               case 33 -> 252;
               case 34 -> 238;
               case 35 -> 36;
               case 36 -> 157;
               case 37 -> 205;
               case 38 -> 152;
               case 39 -> 118;
               case 40 -> 155;
               case 41 -> 218;
               case 42 -> 168;
               case 43 -> 221;
               case 44 -> 95;
               case 45 -> 171;
               case 46 -> 216;
               case 47 -> 224;
               case 48 -> 13;
               case 49 -> 120;
               case 50 -> 5;
               case 51 -> 63;
               case 52 -> 81;
               case 53 -> 60;
               case 54 -> 88;
               case 55 -> 59;
               case 56 -> 113;
               case 57 -> 40;
               case 58 -> 34;
               case 59 -> 208;
               case 60 -> 122;
               case 61 -> 178;
               case 62 -> 144;
               case 63 -> 242;
               case 64 -> 50;
               case 65 -> 98;
               case 66 -> 182;
               case 67 -> 116;
               case 68 -> 35;
               case 69 -> 136;
               case 70 -> 156;
               case 71 -> 53;
               case 72 -> 87;
               case 73 -> 110;
               case 74 -> 17;
               case 75 -> 68;
               case 76 -> 90;
               case 77 -> 207;
               case 78 -> 80;
               case 79 -> 22;
               case 80 -> 158;
               case 81 -> 147;
               case 82 -> 135;
               case 83 -> 212;
               case 84 -> 131;
               case 85 -> 104;
               case 86 -> 27;
               case 87 -> 210;
               case 88 -> 153;
               case 89 -> 108;
               case 90 -> 181;
               case 91 -> 160;
               case 92 -> 130;
               case 93 -> 166;
               case 94 -> 25;
               case 95 -> 91;
               case 96 -> 15;
               case 97 -> 161;
               case 98 -> 19;
               case 99 -> 133;
               case 100 -> 121;
               case 101 -> 209;
               case 102 -> 75;
               case 103 -> 145;
               case 104 -> 115;
               case 105 -> 109;
               case 106 -> 255;
               case 107 -> 37;
               case 108 -> 57;
               case 109 -> 134;
               case 110 -> 219;
               case 111 -> 112;
               case 112 -> 86;
               case 113 -> 73;
               case 114 -> 42;
               case 115 -> 177;
               case 116 -> 194;
               case 117 -> 149;
               case 118 -> 230;
               case 119 -> 77;
               case 120 -> 54;
               case 121 -> 1;
               case 122 -> 164;
               case 123 -> 239;
               case 124 -> 173;
               case 125 -> 203;
               case 126 -> 175;
               case 127 -> 138;
               case 128 -> 8;
               case 129 -> 123;
               case 130 -> 222;
               case 131 -> 32;
               case 132 -> 245;
               case 133 -> 140;
               case 134 -> 14;
               case 135 -> 124;
               case 136 -> 183;
               case 137 -> 250;
               case 138 -> 251;
               case 139 -> 6;
               case 140 -> 248;
               case 141 -> 215;
               case 142 -> 33;
               case 143 -> 72;
               case 144 -> 163;
               case 145 -> 7;
               case 146 -> 128;
               case 147 -> 240;
               case 148 -> 2;
               case 149 -> 197;
               case 150 -> 159;
               case 151 -> 199;
               case 152 -> 74;
               case 153 -> 151;
               case 154 -> 249;
               case 155 -> 103;
               case 156 -> 78;
               case 157 -> 231;
               case 158 -> 94;
               case 159 -> 243;
               case 160 -> 85;
               case 161 -> 228;
               case 162 -> 162;
               case 163 -> 43;
               case 164 -> 141;
               case 165 -> 232;
               case 166 -> 143;
               case 167 -> 105;
               case 168 -> 93;
               case 169 -> 64;
               case 170 -> 67;
               case 171 -> 150;
               case 172 -> 38;
               case 173 -> 148;
               case 174 -> 89;
               case 175 -> 24;
               case 176 -> 193;
               case 177 -> 253;
               case 178 -> 79;
               case 179 -> 204;
               case 180 -> 58;
               case 181 -> 119;
               case 182 -> 142;
               case 183 -> 61;
               case 184 -> 188;
               case 185 -> 84;
               case 186 -> 185;
               case 187 -> 246;
               case 188 -> 213;
               case 189 -> 111;
               case 190 -> 223;
               case 191 -> 39;
               case 192 -> 129;
               case 193 -> 234;
               case 194 -> 200;
               case 195 -> 174;
               case 196 -> 11;
               case 197 -> 4;
               case 198 -> 225;
               case 199 -> 127;
               case 200 -> 51;
               case 201 -> 82;
               case 202 -> 47;
               case 203 -> 132;
               case 204 -> 106;
               case 205 -> 190;
               case 206 -> 52;
               case 207 -> 26;
               case 208 -> 167;
               case 209 -> 69;
               case 210 -> 192;
               case 211 -> 48;
               case 212 -> 169;
               case 213 -> 254;
               case 214 -> 83;
               case 215 -> 233;
               case 216 -> 165;
               case 217 -> 247;
               case 218 -> 56;
               case 219 -> 202;
               case 220 -> 10;
               case 221 -> 41;
               case 222 -> 241;
               case 223 -> 49;
               case 224 -> 30;
               case 225 -> 236;
               case 226 -> 170;
               case 227 -> 66;
               case 228 -> 97;
               case 229 -> 45;
               case 230 -> 28;
               case 231 -> 100;
               case 232 -> 179;
               case 233 -> 189;
               case 234 -> 196;
               case 235 -> 186;
               case 236 -> 9;
               case 237 -> 12;
               case 238 -> 126;
               case 239 -> 23;
               case 240 -> 3;
               case 241 -> 101;
               case 242 -> 0;
               case 243 -> 139;
               case 244 -> 220;
               case 245 -> 176;
               case 246 -> 187;
               case 247 -> 206;
               case 248 -> 55;
               case 249 -> 227;
               case 250 -> 244;
               case 251 -> 184;
               case 252 -> 191;
               case 253 -> 71;
               case 254 -> 195;
               default -> 76;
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
}
