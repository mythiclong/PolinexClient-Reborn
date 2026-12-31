package me.octo.client;

import com.mojang.blaze3d.buffers.GpuBufferSlice;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.systems.ScissorState;
import com.mojang.blaze3d.vertex.BufferBuilder;
import com.mojang.blaze3d.vertex.MeshData;
import com.mojang.blaze3d.vertex.ByteBufferBuilder;
import com.mojang.blaze3d.vertex.VertexConsumer;
import it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Map;
import java.util.function.Function;
import kotlin.Pair;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty1;
import me.octo.client.utils.lIIIlllIIlIlIllllIllIIIllIIlIllIlllIIllllIIlIlIIIIIIlllllllIlIlllllIlIIlIIlIIIIlIIlII;
import net.minecraft.client.renderer.texture.AbstractTexture;
import org.jetbrains.annotations.NotNull;

public final class IIlIIlIlIlllIIIlIIllllIlllIlIIlIlIIIlIllIIlIlIllIlIlllIllIlIlIIlIIllIIIllIlIIlIIlIllI {
   @NotNull
   public static IIlIIlIlIlllIIIlIIllllIlllIlIIlIlIIIlIllIIlIlIllIlIlllIllIlIlIIlIIllIIIllIlIIlIIlIllI.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl;
   @NotNull
   private final ObjectArrayList<ByteBufferBuilder> lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII = new ObjectArrayList();
   @NotNull
   private final Object2ObjectOpenHashMap<IIIIIlIllIlIllIIIlllIlIlllIllIlIIllllllIlIIIlllllllIIllIlIlllllIlIlIIIIlIllIllIIlIlIl, BufferBuilder> IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl = new Object2ObjectOpenHashMap();
   @NotNull
   private final ObjectArrayList<Pair<IIIIIlIllIlIllIIIlllIlIlllIllIlIIllllllIlIIIlllllllIIllIlIlllllIlIlIIIIlIllIllIIlIlIl, lllIIlIlIIllIIIllIlIIIIIIlIIIIlllIllIlIlIIIlIIIIlIIIIIIIIIllIllIllIlIlllIIllIIllIlIII>> lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI = new ObjectArrayList();
   @NotNull
   private final Function<RenderPipeline, IIIIIlIllIlIllIIIlllIlIlllIllIlIIllllllIlIIIlllllllIIllIlIlllllIlIlIIIIlIllIllIIlIlIl> IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII = lIIIlllIIlIlIllllIllIIIllIIlIllIlllIIllllIIlIlIIIIIIlllllllIlIlllllIlIIlIIlIIIIlIIlII.<RenderPipeline, IIIIIlIllIlIllIIIlllIlIlllIllIlIIllllllIlIIIlllllllIIllIlIlllllIlIlIIIIlIllIllIIlIlIl>a(
      (Map)(new Object2ObjectOpenHashMap()), IIlIIlIlIlllIIIlIIllllIlllIlIIlIlIIIlIllIIlIlIllIlIlllIllIlIlIIlIIllIIIllIlIIlIIlIllI::a
   );
   private static Comparator<IIIIIlIllIlIllIIIlllIlIlllIllIlIIllllllIlIIIlllllllIIllIlIlllllIlIlIIIIlIllIllIIlIlIl> IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI;
   private static Comparator<Pair<IIIIIlIllIlIllIIIlllIlIlllIllIlIIllllllIlIIIlllllllIIllIlIlllllIlIlIIIIlIllIllIIlIlIl, ?>> IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll;
   private static String[] a;
   private static String[] b;

   @NotNull
   public final IIIIIlIllIlIllIIIlllIlIlllIllIlIIllllllIlIIIlllllllIIllIlIlllllIlIlIIIIlIllIllIIlIlIl a(
      @NotNull RenderPipeline var1, @NotNull Map<String, ? extends AbstractTexture> var2, @NotNull Map<String, GpuBufferSlice> var3
   ) {
      boolean var4 = IIllIlllIlIIllIlIIIlllIIIIIIllllllIIlIIIIlllIIIllllIIIIIIIlIllIllIIIIllIIIlIllIlIIIlI.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll.c();
      Intrinsics.checkNotNullParameter(var1, "pipeline");
      Intrinsics.checkNotNullParameter(var2, "textures");
      Intrinsics.checkNotNullParameter(var3, "uniforms");
      if (var2.isEmpty() && (var4 || var3.isEmpty())) {
         Object var5 = this.IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII.apply(var1);
         Intrinsics.checkNotNullExpressionValue(var5, "apply(...)");
         return (IIIIIlIllIlIllIIIlllIlIlllIllIlIIllllllIlIIIlllllllIIllIlIlllllIlIlIIIIlIllIllIIlIlIl)var5;
      }

      return new IIIIIlIllIlIllIIIlllIlIlllIllIlIIllllllIlIIIlllllllIIllIlIlllllIlIlIIIIlIllIllIIlIlIl(var1, lIIIlllIIlIlIllllIllIIIllIIlIllIlllIIllllIIlIlIIIIIIlllllllIlIlllllIlIIlIIlIIIIlIIlII.a(var2), lIIIlllIIlIlIllllIllIIIllIIlIllIlllIIllllIIlIlIIIIIIlllllllIlIlllllIlIIlIIlIIIIlIIlII.a(var3));
   }

   @NotNull
   public final VertexConsumer a(@NotNull IIIIIlIllIlIllIIIlllIlIlllIllIlIIllllllIlIIIlllllllIIllIlIlllllIlIlIIIIlIllIllIIlIlIl var1) {
      short var10001 = -31858;
      short var10002 = 27060;
      Intrinsics.checkNotNullParameter(var1, "key");
      Object var10000 = this.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl
         .computeIfAbsent(var1, (Function<IIIIIlIllIlIllIIIlllIlIlllIllIlIIllllllIlIIIlllllllIIllIlIlllllIlIlIIIIlIllIllIIlIlIl, BufferBuilder>)(var2 -> a(this, var2)));
      var10002 = -31862;
      short var10003 = 22596;
      Intrinsics.checkNotNullExpressionValue(var10000, "computeIfAbsent(...)");
      return (VertexConsumer)var10000;
   }

   @JvmOverloads
   public final void a(@NotNull RenderTarget var1, @NotNull GpuBufferSlice var2) {
      Intrinsics.checkNotNullParameter(var1, "renderTarget");
      boolean var3 = IIllIlllIlIIllIlIIIlllIIIIIIllllllIIlIIIIlllIIIllllIIIIIIIlIllIllIIIIllIIIlIllIlIIIlI.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll.b();
      Intrinsics.checkNotNullParameter(var2, "dynamicTransforms");
      try {
         if (var3 && this.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl.isEmpty()) {
            return;
         }

         java.util.Iterator<?> var4 = this.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl.object2ObjectEntrySet().fastIterator();
         Intrinsics.checkNotNullExpressionValue(var4, "fastIterator(...)");
         while (var4.hasNext()) {
            Map.Entry<?, ?> var8 = (Map.Entry<?, ?>)var4.next();
            IIIIIlIllIlIllIIIlllIlIlllIllIlIIllllllIlIIIlllllllIIllIlIlllllIlIlIIIIlIllIllIIlIlIl var10 = (IIIIIlIllIlIllIIIlllIlIlllIllIlIIllllllIlIIIlllllllIIllIlIlllllIlIlIIIIlIllIllIIlIlIl)var8.getKey();
            BufferBuilder var11 = (BufferBuilder)var8.getValue();
            if (!var3) {
               break;
            }

            MeshData var12 = var11.build();
            if (var12 != null) {
               Throwable var13 = null;
               try {
                  this.lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI.add(kotlin.TuplesKt.to(var10,
                     lllIIlIlIIllIIIllIlIIIIIIlIIIIlllIllIlIlIIIlIIIIlIIIIIIIIIllIllIllIlIlllIIllIIllIlIII.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll.a(lllIIlIlIIllIIIllIlIIIIIIlIIIIlllIllIlIlIIIlIIIIlIIIIIIIIIllIllIllIlIlllIIllIIllIlIII.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl, var12, var10.a(), null, null, 6, null)));
               } catch (Throwable var15) {
                  var13 = var15;
                  throw var15;
               } finally {
                  kotlin.jdk7.AutoCloseableKt.closeFinally(var12, var13);
               }
            }
         }

         this.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl.clear();
         if (var3 && this.lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI.isEmpty()) {
            return;
         }

         Comparator<Pair<IIIIIlIllIlIllIIIlllIlIlllIllIlIIllllllIlIIIlllllllIIllIlIlllllIlIlIIIIlIllIllIIlIlIl, ?>> var5 = IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll;
         Intrinsics.checkNotNullExpressionValue(var5, "PAIR_COMPARATOR");
         kotlin.collections.CollectionsKt.sortWith(this.lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI, var5);

         RenderPass var6 = lIIIIIlllIlllllIlIllIlIlIIIlIlIlllIllllllIIlIlIIlIIlllIlIllIllllllIllIIIIIllllIIIlIIl.a(var1, IIlIIlIlIlllIIIlIIllllIlllIlIIlIlIIIlIllIIlIlIllIlIlllIllIlIlIIlIIllIIIllIlIIlIIlIllI::a, null, null, false, true, 14, null);
         Throwable var7 = null;
         try {
            ScissorState var8 = RenderSystem.getScissorStateForRenderTypeDraws();
            Intrinsics.checkNotNullExpressionValue(var8, "getScissorStateForRenderTypeDraws(...)");
            if (var8.enabled() && var3) {
               var6.enableScissor(var8.x(), var8.y(), var8.width(), var8.height());
            }

            RenderSystem.bindDefaultUniforms(var6);
            var6.setUniform("DynamicTransforms", var2);
            for (Pair<IIIIIlIllIlIllIIIlllIlIlllIllIlIIllllllIlIIIlllllllIIllIlIlllllIlIlIIIIlIllIllIIlIlIl, lllIIlIlIIllIIIllIlIIIIIIlIIIIlllIllIlIlIIIlIIIIlIIIIIIIIIllIllIllIlIlllIIllIIllIlIII> var12 : this.lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI) {
               IIIIIlIllIlIllIIIlllIlIlllIllIlIIllllllIlIIIlllllllIIllIlIlllllIlIlIIIIlIllIllIIlIlIl var14 = var12.component1();
               lllIIlIlIIllIIIllIlIIIIIIlIIIIlllIllIlIlIIIlIIIIlIIIIIIIIIllIllIllIlIlllIIllIIllIlIII var15 = var12.component2();
               var6.setPipeline(var14.a());
               Map<String, GpuBufferSlice> var17 = var14.c();
               if (!var3) {
                  break;
               }

               for (Map.Entry<String, GpuBufferSlice> var22 : var17.entrySet()) {
                  var6.setUniform(var22.getKey(), var22.getValue());
               }
               for (Map.Entry<String, ? extends AbstractTexture> var23 : var14.b().entrySet()) {
                  String var26 = var23.getKey();
                  AbstractTexture var27 = var23.getValue();
                  var6.bindTexture(var26, var27 == null ? null : var27.getTextureView(), var27 == null ? null : var27.getSampler());
               }

               lllIIlIlIIllIIIllIlIIIIIIlIIIIlllIllIlIlIIIlIIIIlIIIIIIIIIllIllIllIlIlllIIllIIllIlIII.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.a(var6, var15);
            }
         } catch (Throwable var9) {
            var7 = var9;
            throw var9;
         } finally {
            kotlin.jdk7.AutoCloseableKt.closeFinally(var6, var7);
         }
      } finally {
         this.lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI.clear();
         this.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl.clear();
         lIIllllIIIIIIIIlIllIllIIlIIIlIlIlIIIllIIlIlIIIIIIllllIIIllIllIIIlllIllIIllllllllIllll.a(this.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII);
         this.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII.clear();
      }
   }

   @JvmOverloads
   public final void a(@NotNull RenderTarget var1) {
      short var10001 = -31857;
      short var10002 = 14106;
      Intrinsics.checkNotNullParameter(var1, "renderTarget");
      a(this, var1, null, 2, null);
   }

   private static final IIIIIlIllIlIllIIIlllIlIlllIllIlIIllllllIlIIIlllllllIIllIlIlllllIlIlIIIIlIllIllIIlIlIl a(RenderPipeline var0) {
      Intrinsics.checkNotNull(var0);
      return new IIIIIlIllIlIllIIIlllIlIlllIllIlIIllllllIlIIIlllllllIIllIlIlllllIlIlIIIIlIllIllIIlIlIl(var0, null, null, 6, null);
   }

   private static final BufferBuilder a(
      IIlIIlIlIlllIIIlIIllllIlllIlIIlIlIIIlIllIIlIlIllIlIlllIllIlIlIIlIIllIIIllIlIIlIIlIllI var0,
      IIIIIlIllIlIllIIIlllIlIlllIllIlIIllllllIlIIIlllllllIIllIlIlllllIlIlIIIIlIllIllIIlIlIl var1
   ) {
      return lIIllllIIIIIIIIlIllIllIIlIIIlIlIlIIIllIIlIlIIIIIIllllIIIllIllIIIlllIllIIllllllllIllll.a(
         var1.a(), (Collection)var0.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII
      );
   }

   private static final String a() {
      short var10000 = -31864;
      short var10001 = -21892;
      return "WorldRenderEnvironment Batch draw";
   }

   private static final int b(IIIIIlIllIlIllIIIlllIlIlllIllIlIIllllllIlIIIlllllllIIllIlIlllllIlIlIIIIlIllIllIIlIlIl var0) {
      return var0.a().getSortKey();
   }

   private static final int a(Function1 var0, Object var1) {
      return ((Number)var0.invoke(var1)).intValue();
   }

   private static final int c(IIIIIlIllIlIllIIIlllIlIlllIllIlIIllllllIlIIIlllllllIIllIlIlllllIlIlIIIIlIllIllIIlIlIl var0) {
      return var0.b().size();
   }

   private static final int b(Function1 var0, Object var1) {
      return ((Number)var0.invoke(var1)).intValue();
   }

   private static final int d(IIIIIlIllIlIllIIIlllIlIlllIllIlIIllllllIlIIIlllllllIIllIlIlllllIlIlIIIIlIllIllIIlIlIl var0) {
      return var0.c().size();
   }

   private static final int c(Function1 var0, Object var1) {
      return ((Number)var0.invoke(var1)).intValue();
   }

   private static final int e(IIIIIlIllIlIllIIIlllIlIlllIllIlIIllllllIlIIIlllllllIIllIlIlllllIlIlIIIIlIllIllIIlIlIl var0) {
      return var0.hashCode();
   }

   private static final int d(Function1 var0, Object var1) {
      return ((Number)var0.invoke(var1)).intValue();
   }

   private static final IIIIIlIllIlIllIIIlllIlIlllIllIlIIllllllIlIIIlllllllIIllIlIlllllIlIlIIIIlIllIllIIlIlIl a(KProperty1 var0, Pair var1) {
      return (IIIIIlIllIlIllIIIlllIlIlllIllIlIIllllllIlIIIlllllllIIllIlIlllllIlIlIIIIlIllIllIIlIlIl)((Function1)var0).invoke(var1);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static {
      char[] var20 = null; // PX-FIX
   pxClinit: {
      String[] var5 = new String[14];
      int var3 = 0;
      String var2 = "R ï\u0099ð©¦÷âÊÚ\u0088å¾õ\u008c\u0000&àæ\u009fâ3\u0018§~\u0018Üv\u008a\u0082b2n\u009c\u0095\u001aÿ\u0088\u0018Iå\u0010 ¸\u009agv=!À\u0081\u0096y\u0089\u0091\f%E\u008a¡Îºù@\r^\\m\u0003Íjº\b·|8îu\u0011ü'!siÝgºKgUß\u0010Å×þÜ_Ï¼\u000f!37\u0091ûö\u009eùé\u0010X\u009d!\u009e6\u000f\u0092Ë=æÁ\u0093~^§\u0012X3Sý¬\u0014\u0090¼\fÁm&®=äúð\u001cAMß¼S0öÐ\f\u0010\u0019,*\u001aËcn^\u009b6Õ\nçc½Úé\u0086ø\u0099D\u008d\u0011\u0091µì%\n\u0094_È\bÚ÷</HwxÝ\u0011¶\u0090,\u0081\u0012\u0000\\Zh\u0088ûv®\u0001GQÛ";
      int var4 = "R ï\u0099ð©¦÷âÊÚ\u0088å¾õ\u008c\u0000&àæ\u009fâ3\u0018§~\u0018Üv\u008a\u0082b2n\u009c\u0095\u001aÿ\u0088\u0018Iå\u0010 ¸\u009agv=!À\u0081\u0096y\u0089\u0091\f%E\u008a¡Îºù@\r^\\m\u0003Íjº\b·|8îu\u0011ü'!siÝgºKgUß\u0010Å×þÜ_Ï¼\u000f!37\u0091ûö\u009eùé\u0010X\u009d!\u009e6\u000f\u0092Ë=æÁ\u0093~^§\u0012X3Sý¬\u0014\u0090¼\fÁm&®=äúð\u001cAMß¼S0öÐ\f\u0010\u0019,*\u001aËcn^\u009b6Õ\nçc½Úé\u0086ø\u0099D\u008d\u0011\u0091µì%\n\u0094_È\bÚ÷</HwxÝ\u0011¶\u0090,\u0081\u0012\u0000\\Zh\u0088ûv®\u0001GQÛ"
         .length();
      char var1 = 17;
      int var8 = -1;

      label52:
      while (true) {
         byte var10000 = 6;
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
                     case 0 -> 102;
                     case 1 -> 114;
                     case 2 -> 118;
                     case 3 -> 44;
                     case 4 -> 81;
                     case 5 -> 87;
                     default -> 81;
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
                     b = new String[14];
                     IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl = new IIlIIlIlIlllIIIlIIllllIlllIlIIlIlIIIlIllIIlIlIllIlIlllIllIlIlIIlIIllIIIllIlIIlIIlIllI.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll(
                        (kotlin.jvm.internal.DefaultConstructorMarker) null
                     );
                     Function1<IIIIIlIllIlIllIIIlllIlIlllIllIlIIllllllIlIIIlllllllIIllIlIlllllIlIlIIIIlIllIllIIlIlIl, Integer> var7 = IIlIIlIlIlllIIIlIIllllIlllIlIIlIlIIIlIllIIlIlIllIlIlllIllIlIlIIlIIllIIIllIlIIlIIlIllI::b;
                     Function1<IIIIIlIllIlIllIIIlllIlIlllIllIlIIllllllIlIIIlllllllIIllIlIlllllIlIlIIIIlIllIllIIlIlIl, Integer> var8x = IIlIIlIlIlllIIIlIIllllIlllIlIIlIlIIIlIllIIlIlIllIlIlllIllIlIlIIlIIllIIIllIlIIlIIlIllI::c;
                     Function1<IIIIIlIllIlIllIIIlllIlIlllIllIlIIllllllIlIIIlllllllIIllIlIlllllIlIlIIIIlIllIllIIlIlIl, Integer> var9 = IIlIIlIlIlllIIIlIIllllIlllIlIIlIlIIIlIllIIlIlIllIlIlllIllIlIlIIlIIllIIIllIlIIlIIlIllI::d;
                     Function1<IIIIIlIllIlIllIIIlllIlIlllIllIlIIllllllIlIIIlllllllIIllIlIlllllIlIlIIIIlIllIllIIlIlIl, Integer> var10x = IIlIIlIlIlllIIIlIIllllIlllIlIIlIlIIIlIllIIlIlIllIlIlllIllIlIlIIlIIllIIIllIlIIlIIlIllI::e;
                     IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI = Comparator.<IIIIIlIllIlIllIIIlllIlIlllIllIlIIllllllIlIIIlllllllIIllIlIlllllIlIlIIIIlIllIllIIlIlIl>comparingInt(var0x -> a(var7, var0x))
                        .thenComparingInt(var0x -> b(var8x, var0x))
                        .thenComparingInt(var0x -> c(var9, var0x))
                        .thenComparingInt(var0x -> d(var10x, var0x));
                     KProperty1 var11x = IIlIIlIlIlllIIIlIIllllIlllIlIIlIlIIIlIllIIlIlIllIlIlllIllIlIlIIlIIllIIIllIlIIlIIlIllI.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl;
                     IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll = Comparator.comparing(var0x -> a(var11x, var0x), IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI);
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

                  var2 = "\u001c\u008a\u008fªÄ\u009fÔæ\b×Êz>j%0ß";
                  var4 = "\u001c\u008a\u008fªÄ\u009fÔæ\b×Êz>j%0ß".length();
                  var1 = '\b';
                  var8 = -1;
            }

            var10000 = 118;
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
      int var2 = (var0 ^ -31859) & 65535;
      if (b[var2] == null) {
         char[] var3 = a[var2].toCharArray();

         short var4 = switch (var3[0] & 0xFF) {
            case 0 -> 113;
            case 1 -> 209;
            case 2 -> 82;
            case 3 -> 22;
            case 4 -> 28;
            case 5 -> 247;
            case 6 -> 124;
            case 7 -> 0;
            case 8 -> 137;
            case 9 -> 161;
            case 10 -> 65;
            case 11 -> 123;
            case 12 -> 254;
            case 13 -> 178;
            case 14 -> 31;
            case 15 -> 57;
            case 16 -> 58;
            case 17 -> 205;
            case 18 -> 71;
            case 19 -> 56;
            case 20 -> 190;
            case 21 -> 69;
            case 22 -> 54;
            case 23 -> 222;
            case 24 -> 73;
            case 25 -> 14;
            case 26 -> 206;
            case 27 -> 85;
            case 28 -> 106;
            case 29 -> 120;
            case 30 -> 237;
            case 31 -> 230;
            case 32 -> 12;
            case 33 -> 211;
            case 34 -> 193;
            case 35 -> 217;
            case 36 -> 87;
            case 37 -> 228;
            case 38 -> 61;
            case 39 -> 188;
            case 40 -> 39;
            case 41 -> 150;
            case 42 -> 37;
            case 43 -> 184;
            case 44 -> 250;
            case 45 -> 96;
            case 46 -> 110;
            case 47 -> 84;
            case 48 -> 40;
            case 49 -> 240;
            case 50 -> 126;
            case 51 -> 79;
            case 52 -> 139;
            case 53 -> 86;
            case 54 -> 176;
            case 55 -> 13;
            case 56 -> 203;
            case 57 -> 200;
            case 58 -> 47;
            case 59 -> 163;
            case 60 -> 129;
            case 61 -> 173;
            case 62 -> 142;
            case 63 -> 180;
            case 64 -> 195;
            case 65 -> 233;
            case 66 -> 78;
            case 67 -> 147;
            case 68 -> 174;
            case 69 -> 227;
            case 70 -> 119;
            case 71 -> 99;
            case 72 -> 133;
            case 73 -> 7;
            case 74 -> 80;
            case 75 -> 109;
            case 76 -> 152;
            case 77 -> 153;
            case 78 -> 102;
            case 79 -> 115;
            case 80 -> 224;
            case 81 -> 25;
            case 82 -> 24;
            case 83 -> 172;
            case 84 -> 46;
            case 85 -> 43;
            case 86 -> 226;
            case 87 -> 154;
            case 88 -> 101;
            case 89 -> 249;
            case 90 -> 53;
            case 91 -> 118;
            case 92 -> 131;
            case 93 -> 234;
            case 94 -> 41;
            case 95 -> 242;
            case 96 -> 89;
            case 97 -> 98;
            case 98 -> 157;
            case 99 -> 104;
            case 100 -> 33;
            case 101 -> 42;
            case 102 -> 187;
            case 103 -> 91;
            case 104 -> 244;
            case 105 -> 221;
            case 106 -> 134;
            case 107 -> 36;
            case 108 -> 208;
            case 109 -> 225;
            case 110 -> 8;
            case 111 -> 121;
            case 112 -> 210;
            case 113 -> 29;
            case 114 -> 92;
            case 115 -> 146;
            case 116 -> 241;
            case 117 -> 17;
            case 118 -> 130;
            case 119 -> 83;
            case 120 -> 116;
            case 121 -> 10;
            case 122 -> 93;
            case 123 -> 38;
            case 124 -> 202;
            case 125 -> 245;
            case 126 -> 143;
            case 127 -> 136;
            case 128 -> 246;
            case 129 -> 18;
            case 130 -> 9;
            case 131 -> 26;
            case 132 -> 64;
            case 133 -> 212;
            case 134 -> 32;
            case 135 -> 236;
            case 136 -> 175;
            case 137 -> 50;
            case 138 -> 100;
            case 139 -> 3;
            case 140 -> 219;
            case 141 -> 181;
            case 142 -> 204;
            case 143 -> 192;
            case 144 -> 162;
            case 145 -> 60;
            case 146 -> 125;
            case 147 -> 201;
            case 148 -> 62;
            case 149 -> 215;
            case 150 -> 158;
            case 151 -> 207;
            case 152 -> 159;
            case 153 -> 107;
            case 154 -> 141;
            case 155 -> 145;
            case 156 -> 21;
            case 157 -> 11;
            case 158 -> 183;
            case 159 -> 75;
            case 160 -> 194;
            case 161 -> 30;
            case 162 -> 76;
            case 163 -> 155;
            case 164 -> 214;
            case 165 -> 95;
            case 166 -> 55;
            case 167 -> 45;
            case 168 -> 6;
            case 169 -> 1;
            case 170 -> 68;
            case 171 -> 253;
            case 172 -> 114;
            case 173 -> 238;
            case 174 -> 122;
            case 175 -> 20;
            case 176 -> 2;
            case 177 -> 111;
            case 178 -> 23;
            case 179 -> 51;
            case 180 -> 140;
            case 181 -> 218;
            case 182 -> 52;
            case 183 -> 138;
            case 184 -> 34;
            case 185 -> 144;
            case 186 -> 243;
            case 187 -> 166;
            case 188 -> 171;
            case 189 -> 232;
            case 190 -> 229;
            case 191 -> 165;
            case 192 -> 103;
            case 193 -> 15;
            case 194 -> 135;
            case 195 -> 74;
            case 196 -> 167;
            case 197 -> 97;
            case 198 -> 199;
            case 199 -> 198;
            case 200 -> 182;
            case 201 -> 112;
            case 202 -> 117;
            case 203 -> 77;
            case 204 -> 149;
            case 205 -> 185;
            case 206 -> 216;
            case 207 -> 4;
            case 208 -> 70;
            case 209 -> 231;
            case 210 -> 169;
            case 211 -> 127;
            case 212 -> 148;
            case 213 -> 27;
            case 214 -> 132;
            case 215 -> 16;
            case 216 -> 191;
            case 217 -> 220;
            case 218 -> 189;
            case 219 -> 66;
            case 220 -> 255;
            case 221 -> 44;
            case 222 -> 63;
            case 223 -> 151;
            case 224 -> 88;
            case 225 -> 48;
            case 226 -> 94;
            case 227 -> 179;
            case 228 -> 223;
            case 229 -> 19;
            case 230 -> 170;
            case 231 -> 35;
            case 232 -> 72;
            case 233 -> 160;
            case 234 -> 235;
            case 235 -> 251;
            case 236 -> 108;
            case 237 -> 128;
            case 238 -> 59;
            case 239 -> 239;
            case 240 -> 177;
            case 241 -> 164;
            case 242 -> 248;
            case 243 -> 105;
            case 244 -> 156;
            case 245 -> 252;
            case 246 -> 186;
            case 247 -> 213;
            case 248 -> 49;
            case 249 -> 67;
            case 250 -> 197;
            case 251 -> 168;
            case 252 -> 90;
            case 253 -> 81;
            case 254 -> 196;
            default -> 5;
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
      public llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll(kotlin.jvm.internal.DefaultConstructorMarker px) {
         this();
      }

      private llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll() {
      }
   }
   // PX-FIX synth restored from jar bytecode
   public static void a(me.octo.client.IIlIIlIlIlllIIIlIIllllIlllIlIIlIlIIIlIllIIlIlIllIlIlllIllIlIlIIlIIllIIIllIlIIlIIlIllI p0, com.mojang.blaze3d.pipeline.RenderTarget p1, com.mojang.blaze3d.buffers.GpuBufferSlice p2, int p3, java.lang.Object p4) {
      if ((p3 & 2) != 0) {
         p2 = me.octo.client.lIIIIIlllIlllllIlIllIlIlIIIlIlIlllIllllllIIlIlIIlIIlllIlIllIllllllIllIIIIIllllIIIlIIl.a((org.joml.Matrix4fc) null, (me.octo.client.llllllIllIlllIllIllllIIllIlllIIIlIIIlllIIllIIIIllIIlllIIlIlIllIllIIIlIllIIIIllIIlIIll) null, 3, (java.lang.Object) null);
      }
      p0.a(p1, p2);
   }

   static final class IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI
      extends kotlin.jvm.internal.PropertyReference1Impl {
      public static IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl;
      private static String[] a;
      private static String[] b;

      IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI() {
         short var10002 = 17344;
         short var10003 = 19887;
         var10003 = 17345;
         short var10004 = -5362;
         super(Pair.class, "first", "getFirst()Ljava/lang/Object;", 0);
      }

      @Override
      public Object get(Object var1) {
         return ((Pair)var1).getFirst();
      }

      // $VF: Irreducible bytecode was duplicated to produce valid code
      static {
         String[] var5 = new String[2];
         int var3 = 0;
         String var2 = "\u00b3^\u00e5c\u008e\u001c\u0005\u001e\u0014\u00d3kg`\u00c4v\u00000\u001cC\u00e8$\u00c5\u00ee\u008c(Z\u00b3\u00ef\u0091z\u00e6q\u0080 ";
         int var4 = "\u00b3^\u00e5c\u008e\u001c\u0005\u001e\u0014\u00d3kg`\u00c4v\u00000\u001cC\u00e8$\u00c5\u00ee\u008c(Z\u00b3\u00ef\u0091z\u00e6q\u0080 "
            .length();
         char var1 = 5;
         int var0 = -1;

         while (true) {
            char[] var10002;
            label38: {
               char[] var10003 = var2.substring(++var0, var0 + var1).toCharArray();
               int var10004 = var10003.length;
               int var6 = 0;
               byte var13 = 89;
               var10002 = var10003;
               int var8 = var10004;
               byte var16;
               char[] var10005;
               int var10006;
               if (var10004 <= 1) {
                  var10005 = var10003;
                  var16 = 89;
                  var10006 = var6;
               } else {
                  var13 = 89;
                  var8 = var10004;
                  if (var10004 <= var6) {
                     break label38;
                  }

                  var10005 = var10003;
                  var16 = 89;
                  var10006 = var6;
               }

               while (true) {
                  var10005[var10006] = (char)(var10005[var10006] ^ var16 ^ switch (var6 % 7) {
                     case 0 -> 89;
                     case 1 -> 29;
                     case 2 -> 18;
                     case 3 -> 78;
                     case 4 -> 74;
                     case 5 -> 90;
                     default -> 1;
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
         int var2 = (var0 ^ 17344) & 65535;
         if (b[var2] == null) {
            char[] var3 = a[var2].toCharArray();

            short var4 = switch (var3[0] & 0xFF) {
               case 0 -> 200;
               case 1 -> 44;
               case 2 -> 162;
               case 3 -> 56;
               case 4 -> 64;
               case 5 -> 172;
               case 6 -> 53;
               case 7 -> 3;
               case 8 -> 209;
               case 9 -> 20;
               case 10 -> 57;
               case 11 -> 230;
               case 12 -> 47;
               case 13 -> 92;
               case 14 -> 217;
               case 15 -> 178;
               case 16 -> 110;
               case 17 -> 121;
               case 18 -> 129;
               case 19 -> 18;
               case 20 -> 245;
               case 21 -> 195;
               case 22 -> 145;
               case 23 -> 100;
               case 24 -> 171;
               case 25 -> 252;
               case 26 -> 9;
               case 27 -> 163;
               case 28 -> 87;
               case 29 -> 24;
               case 30 -> 247;
               case 31 -> 31;
               case 32 -> 137;
               case 33 -> 95;
               case 34 -> 127;
               case 35 -> 63;
               case 36 -> 41;
               case 37 -> 65;
               case 38 -> 179;
               case 39 -> 80;
               case 40 -> 156;
               case 41 -> 8;
               case 42 -> 124;
               case 43 -> 173;
               case 44 -> 43;
               case 45 -> 205;
               case 46 -> 1;
               case 47 -> 187;
               case 48 -> 48;
               case 49 -> 14;
               case 50 -> 146;
               case 51 -> 211;
               case 52 -> 67;
               case 53 -> 212;
               case 54 -> 115;
               case 55 -> 30;
               case 56 -> 102;
               case 57 -> 192;
               case 58 -> 242;
               case 59 -> 49;
               case 60 -> 97;
               case 61 -> 176;
               case 62 -> 107;
               case 63 -> 77;
               case 64 -> 36;
               case 65 -> 123;
               case 66 -> 68;
               case 67 -> 223;
               case 68 -> 5;
               case 69 -> 93;
               case 70 -> 133;
               case 71 -> 55;
               case 72 -> 188;
               case 73 -> 21;
               case 74 -> 114;
               case 75 -> 10;
               case 76 -> 246;
               case 77 -> 73;
               case 78 -> 117;
               case 79 -> 4;
               case 80 -> 29;
               case 81 -> 193;
               case 82 -> 128;
               case 83 -> 60;
               case 84 -> 122;
               case 85 -> 214;
               case 86 -> 70;
               case 87 -> 61;
               case 88 -> 51;
               case 89 -> 222;
               case 90 -> 139;
               case 91 -> 54;
               case 92 -> 147;
               case 93 -> 88;
               case 94 -> 184;
               case 95 -> 135;
               case 96 -> 72;
               case 97 -> 91;
               case 98 -> 153;
               case 99 -> 0;
               case 100 -> 59;
               case 101 -> 231;
               case 102 -> 141;
               case 103 -> 234;
               case 104 -> 226;
               case 105 -> 134;
               case 106 -> 79;
               case 107 -> 238;
               case 108 -> 78;
               case 109 -> 185;
               case 110 -> 237;
               case 111 -> 208;
               case 112 -> 248;
               case 113 -> 106;
               case 114 -> 175;
               case 115 -> 157;
               case 116 -> 170;
               case 117 -> 151;
               case 118 -> 143;
               case 119 -> 196;
               case 120 -> 37;
               case 121 -> 98;
               case 122 -> 206;
               case 123 -> 251;
               case 124 -> 101;
               case 125 -> 2;
               case 126 -> 186;
               case 127 -> 213;
               case 128 -> 215;
               case 129 -> 111;
               case 130 -> 15;
               case 131 -> 113;
               case 132 -> 83;
               case 133 -> 169;
               case 134 -> 207;
               case 135 -> 250;
               case 136 -> 25;
               case 137 -> 35;
               case 138 -> 161;
               case 139 -> 86;
               case 140 -> 34;
               case 141 -> 225;
               case 142 -> 17;
               case 143 -> 159;
               case 144 -> 42;
               case 145 -> 168;
               case 146 -> 155;
               case 147 -> 204;
               case 148 -> 183;
               case 149 -> 152;
               case 150 -> 84;
               case 151 -> 69;
               case 152 -> 210;
               case 153 -> 229;
               case 154 -> 219;
               case 155 -> 255;
               case 156 -> 28;
               case 157 -> 45;
               case 158 -> 221;
               case 159 -> 131;
               case 160 -> 144;
               case 161 -> 177;
               case 162 -> 62;
               case 163 -> 89;
               case 164 -> 46;
               case 165 -> 233;
               case 166 -> 244;
               case 167 -> 112;
               case 168 -> 241;
               case 169 -> 201;
               case 170 -> 138;
               case 171 -> 154;
               case 172 -> 99;
               case 173 -> 81;
               case 174 -> 94;
               case 175 -> 109;
               case 176 -> 119;
               case 177 -> 240;
               case 178 -> 189;
               case 179 -> 218;
               case 180 -> 50;
               case 181 -> 182;
               case 182 -> 33;
               case 183 -> 7;
               case 184 -> 27;
               case 185 -> 116;
               case 186 -> 224;
               case 187 -> 194;
               case 188 -> 108;
               case 189 -> 103;
               case 190 -> 82;
               case 191 -> 160;
               case 192 -> 71;
               case 193 -> 249;
               case 194 -> 120;
               case 195 -> 165;
               case 196 -> 254;
               case 197 -> 136;
               case 198 -> 253;
               case 199 -> 228;
               case 200 -> 85;
               case 201 -> 22;
               case 202 -> 11;
               case 203 -> 142;
               case 204 -> 235;
               case 205 -> 243;
               case 206 -> 105;
               case 207 -> 23;
               case 208 -> 198;
               case 209 -> 191;
               case 210 -> 40;
               case 211 -> 104;
               case 212 -> 236;
               case 213 -> 202;
               case 214 -> 26;
               case 215 -> 75;
               case 216 -> 166;
               case 217 -> 125;
               case 218 -> 149;
               case 219 -> 190;
               case 220 -> 150;
               case 221 -> 96;
               case 222 -> 197;
               case 223 -> 216;
               case 224 -> 16;
               case 225 -> 32;
               case 226 -> 203;
               case 227 -> 6;
               case 228 -> 39;
               case 229 -> 164;
               case 230 -> 148;
               case 231 -> 19;
               case 232 -> 66;
               case 233 -> 227;
               case 234 -> 199;
               case 235 -> 180;
               case 236 -> 76;
               case 237 -> 12;
               case 238 -> 58;
               case 239 -> 232;
               case 240 -> 181;
               case 241 -> 74;
               case 242 -> 13;
               case 243 -> 38;
               case 244 -> 174;
               case 245 -> 132;
               case 246 -> 140;
               case 247 -> 158;
               case 248 -> 220;
               case 249 -> 118;
               case 250 -> 130;
               case 251 -> 239;
               case 252 -> 90;
               case 253 -> 126;
               case 254 -> 167;
               default -> 52;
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
