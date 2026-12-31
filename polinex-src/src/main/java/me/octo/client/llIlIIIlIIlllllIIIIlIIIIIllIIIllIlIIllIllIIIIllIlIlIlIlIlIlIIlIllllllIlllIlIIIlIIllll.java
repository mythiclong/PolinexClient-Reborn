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
import org.jetbrains.annotations.NotNull;

public final class llIlIIIlIIlllllIIIIlIIIIIllIIIllIlIIllIllIIIIllIlIlIlIlIlIlIIlIllllllIlllIlIIIlIIllll
   extends llIllIlIlIlIllIlIlIIIllIIlllIlIllIIlIIllllIIIlIlIIlllIIIlIllllIlIIIllIIIIIIIIIIIlIlIl {
   @NotNull
   public static llIlIIIlIIlllllIIIIlIIIIIllIIIllIlIIllIllIIIIllIlIlIlIlIlIlIIlIllllllIlllIlIIIlIIllll.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll lllIlIIIIIllIIIIlllIlllIIIlllIllllIIIlIIlIlIIlllIIIIIlIllIlIlIlllIlIIlllIIlIlIIlllIlI;
   @NotNull
   private final lIlIlIllIIlIIlIIIIlIIlIIlIIIllIIIIllIllIIllIlllIIIlllIIIIIllIlllIIIIIIIlIIIIllIlIIlIl lIIlIlIlIllIlIIIlllIllllIllIIlllllIlIlIIlIIlIIlIIlllIlllIIllIIlllIIIIIlIIIIIlIlllllIl;
   @NotNull
   private final Lazy lIlIIIlIlIllllIlIIllIIllIIIIllllIIlIIlllIlIIIlIIlIIIlllIlIllIIlIllllIIIlIlIllIIllIlll;
   @NotNull
   private final Lazy IIllIlIIIIlIllllllllllIlIIllIIIIllIlIllIlllIIlIIlIIIIIlIlIIlIlIIlIllIllIIIIIllllIlIIl;
   @JvmField
   @NotNull
   public static llIlIIIlIIlllllIIIIlIIIIIllIIIllIlIIllIllIIIIllIlIlIlIlIlIlIIlIllllllIlllIlIIIlIIllll llIIlIIIlIlIlIIIllIlIlllllllllIllIlIlIIIlIlIllIllIIIllIIlllllIIllIlIIlIllllIlIllIlllI;
   private static String[] f;
   private static String[] g;

   private llIlIIIlIIlllllIIIIlIIIIIllIIIllIlIIllIllIIIIllIlIlIlIlIlIlIIlIllllllIlllIlIIIlIIllll() {
      short var10001 = -27260;
      short var10002 = 8129;
      var10002 = -27264;
      short var10003 = 13729;
      IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll var3 = IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll.llIllIllIllllllIllIlIIIlIllIIlIlIllIllIllIIIllIIlIlIIIllllllllIllIlllllIlIIlIlIlllllI;
      short var10004 = -27261;
      short var10005 = 5274;
      IIlIIIIlllIIlIlIIlllllIllllllIIllllIllllIlIlIIllIlIIIIIIIllllIllIIlllIIIIlllIIlllIlll[] var1 = new IIlIIIIlllIIlIlIIlllllIllllllIIllllIllllIlIlIIllIlIIIIIIIllllIllIIlllIIIIlllIIlllIlll[]{
         IlIIIIIIlIlIllIIIIlIlIIIllIllIIIlllIlllIlIIIlIIllIlIlIlIllIIIllIIIlIlIlllIIIIIIIIIIIl.a(),
         IlIIIIIIlIlIllIIIIlIlIIIllIllIIIlllIlllIlIIIlIIllIlIlIlIllIIIllIIIlIlIlllIIIIIIIIIIIl.b(),
         IlIIIIIIlIlIllIIIIlIlIIIllIllIIIlllIlllIlIIIlIIllIlIlIlIllIIIllIIIlIlIlllIIIIIIIIIIIl.c()
      };
      super("Antialiasing", "FXAA edge smoothing post-process.", var3, "Post", var1);
      var10003 = -27253;
      var10004 = -13926;
      this.lIIlIlIlIllIlIIIlllIllllIllIIlllllIlIlIIlIIlIIlIIlllIlllIIllIIlllIIIIIlIIIIIlIlllllIl = new lIlIlIllIIlIIlIIIIlIIlIIlIIIllIIIIllIllIIllIlllIIIlllIIIIIllIlllIIIIIIIlIIIIllIlIIlIl(
         "Polinex FXAA Temp", false, 0, 4, null
      );
      this.lIlIIIlIlIllllIlIIllIIllIIIIllllIIlIIlllIlIIIlIIlIIIlllIlIllIIlIllllIIIlIlIllIIllIlll = LazyKt.lazy(
         llIlIIIlIIlllllIIIIlIIIIIllIIIllIlIIllIllIIIIllIlIlIlIlIlIlIIlIllllllIlllIlIIIlIIllll::aG
      );
      this.IIllIlIIIIlIllllllllllIlIIllIIIIllIlIllIlllIIlIIlIIIIIlIlIIlIlIIlIllIllIIIIIllllIlIIl = LazyKt.lazy(
         llIlIIIlIIlllllIIIIlIIIIIllIIIllIlIIllIllIIIIllIlIlIlIlIlIlIIlIllllllIlllIlIIIlIIllll::aH
      );
   }

   private final GpuBufferSlice ag() {
      Lazy var1 = this.lIlIIIlIlIllllIlIIllIIllIIIIllllIIlIIlllIlIIIlIIlIIIlllIlIllIIlIllllIIIlIlIllIIllIlll;
      return (GpuBufferSlice)var1.getValue();
   }

   private final GpuSampler ah() {
      Lazy var1 = this.IIllIlIIIIlIllllllllllIlIIllIIIIllIlIllIlllIIlIIlIIIIIlIlIIlIlIIlIllIllIIIIIllllIlIIl;
      Object var10000 = var1.getValue();
      short var10002 = -27250;
      short var10003 = -23498;
      Intrinsics.checkNotNullExpressionValue(var10000, "getValue(...)");
      return (GpuSampler)var10000;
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
      net.minecraft.client.Minecraft var21 = this.ap();
      if (var2 == null) {
         if (var21.level == null) {
            return;
         }
         var21 = this.ap();
      }
      RenderTarget var3 = var21.getMainRenderTarget();
      if (var3 == null || var2 != null) {
         return;
      }
      GpuTexture var4 = var3.getColorTexture();
      if (var4 == null) {
         return;
      }

      try {
         RenderTarget var5 = this.lIIlIlIlIllIlIIIlllIllllIllIIlllllIlIlIIlIIlIIlIIlllIlllIIllIIlllIIIIIlIIIIIlIlllllIl.d();
         GpuTextureView var6 = var5.getColorTextureView();
         if (var6 == null) {
            return;
         }
         float var7;
         {
            String var8 = IlIIIIIIlIlIllIIIIlIlIIIllIllIIIlllIlllIlIIIlIIllIlIlIlIllIIIllIIIlIlIlllIIIIIIIIIIIl.a().B();
            var7 = Intrinsics.areEqual(var8, "Fast") ? 0.0F : (Intrinsics.areEqual(var8, "Quality") ? 2.0F : 1.0F);
         }
         {
            GpuBufferSlice var8 = this.ag();
            GpuBuffer.MappedView var10 = lIIIllIlllllIIIllIllIlllIIIlIIIIIIIIlllllIIIlIIlllIlIIlIllIlIlIlIIIIIIIIlIIIlllIlIIlI.a().createCommandEncoder().mapBuffer(var8, false, true);
            Intrinsics.checkNotNullExpressionValue(var10, "mapBuffer(...)");
            Throwable var11 = null;
            try {
               Std140Builder var14 = Std140Builder.intoBuffer(var10.data());
               Intrinsics.checkNotNullExpressionValue(var14, "intoBuffer(...)");
               var14.putVec4(IlIIIIIIlIlIllIIIIlIlIIIllIllIIIlllIlllIlIIIlIIllIlIlIlIllIIIllIIIlIlIlllIIIIIIIIIIIl.b().n(), 0.0F, var7, 0.0F);
               Unit var12 = Unit.INSTANCE;
            } catch (Throwable var13) {
               var11 = var13;
               throw var13;
            } finally {
               AutoCloseableKt.closeFinally(var10, var11);
            }
         }
         int var8 = RangesKt.coerceAtLeast(IlIIIIIIlIlIllIIIIlIlIIIllIllIIIlllIlllIlIIIlIIllIlIlIlIllIIIllIIIlIlIlllIIIIIIIIIIIl.c().M(), 1);
         for (int var9 = 0; var9 < var8; var9++) {
            GpuTexture var22 = var5.getColorTexture();
            if (var22 != null) {
               int var18 = var4.getWidth(0);
               int var19 = var4.getHeight(0);
               lIIIllIlllllIIIllIllIlllIIIlIIIIIIIIlllllIIIlIIlllIlIIlIllIlIlIlIIIIIIIIlIIIlllIlIIlI.a().createCommandEncoder().copyTextureToTexture(var4, var22, 0, 0, 0, 0, 0, var18, var19);
            }
            int var20 = var9;
            RenderPass var10 = lIIIIIlllIlllllIlIllIlIlIIIlIlIlllIllllllIIlIlIIlIIlllIlIllIllllllIllIIIIIllllIIIlIIl.a(var3, () -> a(var20), null, null, false, false, 30, null);
            Throwable var11 = null;
            try {
               var10.setPipeline(IIIlIIIIlIlllllllllIlIIllIIIIIIIIIIIIlllIIIlIllIIIlIllIllIIIllIIIIlllIlIlIIllIIIIlIIl.lIllIIllIlllIlIlllIllIlIlIIIllllllllllIlllIllIlIIlIIlllIlIIlllIlIIIlllIIllIIllIllIlII);
               var10.bindTexture("InSampler", var6, this.ah());
               var10.setUniform(llIIlIllIllllIIIIlllIlIllIlIIIlllIllIlllIIlIIllIlIllIlIIllIIlIIIIlIIlIlIllllIIIIIlIll.IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII.a(), this.ag());
               var10.draw(0, 3);
               Unit var12 = Unit.INSTANCE;
            } catch (Throwable var13) {
               var11 = var13;
               throw var13;
            } finally {
               AutoCloseableKt.closeFinally(var10, var11);
            }
         }
      } catch (Throwable var5) {
         String var6 = var5.getMessage();
         String var7 = "[FXAA] post failed: ";
         lllIlIIIIllIIIlIllIllIlIIlIllIIlIlllIIlllIlIllIllIllIIIlllIIlIIIlIIIlIllIlllIIllIIIlI.c(var7 + var6);
      }
   }

   @SubscribeEvent
   public final void a(@NotNull IIIIlllIlllIllIlllIIlIlIlIIIlIlIlllIlIlIlIIIlIlIllIlllIlIllllIlIlIIllllIllIllIlIIlIIl var1) {
      short var10001 = -27255;
      short var10002 = 9534;
      Intrinsics.checkNotNullParameter(var1, "event");

      try {
         this.lIIlIlIlIllIlIIIlllIllllIllIIlllllIlIlIIlIIlIIlIIlllIlllIIllIIlllIIIIIlIIIIIlIlllllIl.close();
      } catch (Throwable var3) {
      }
   }

   private static final String ai() {
      short var10000 = -27259;
      short var10001 = -4016;
      return "Polinex FXAA UBO";
   }

   private static final GpuBufferSlice aG() {
      return llIIlIllIllllIIIIlllIlIllIlIIIlllIllIlllIIlIIllIlIllIlIIllIIlIIIIlIIlIlIllllIIIIIlIll.IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII
         .a(llIlIIIlIIlllllIIIIlIIIIIllIIIllIlIIllIllIIIIllIlIlIlIlIlIlIIlIllllllIlllIlIIIlIIllll::ai);
   }

   private static final GpuSampler aH() {
      return RenderSystem.getSamplerCache().getClampToEdge(FilterMode.LINEAR);
   }

   private static final String a(int var0) {
      String var1 = "Polinex FXAA pass ";
      return var1 + var0;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static {
      char[] var20 = null; // PX-FIX
   pxClinit: {
      String[] var5 = new String[15];
      int var3 = 0;
      String var2 = "f~\u00ad\u0099\u00ad)\u008fT±\u0005ër\u0083\f\u0081\u0012\u000bs\u0005\u0011c$!\u0007ÆÎ\u0083\u0087\u001e\u007fì1ñ\u008f\r3ÜË\u0090®Å{VO\u007f~f*\u0005\u0000Eþê.\u000e±RÔÑÝq\u0090\u008b\u0019Â¥\u0017V¶\u0011\r\u001cÅü{\u0099\"°¦8\u008fY\u009f\u0080Øpð\u000fE3Ê>\u00ad\u0017O5õ,ËÛ](\u0003\u0010¹\u0019S\\©\u008dx2íhæS²ÀZ{\f²\\\u0019Õôµ,\\aýËÐ\u0007r\u001d\u0006\u0080¨¢¾\u0014\u000e\u0083û+!vû\"ç\u001b\u009e\u0012h\u0091¤Àç\tCÎ\u0004^\u0098d¾";
      int var4 = "f~\u00ad\u0099\u00ad)\u008fT±\u0005ër\u0083\f\u0081\u0012\u000bs\u0005\u0011c$!\u0007ÆÎ\u0083\u0087\u001e\u007fì1ñ\u008f\r3ÜË\u0090®Å{VO\u007f~f*\u0005\u0000Eþê.\u000e±RÔÑÝq\u0090\u008b\u0019Â¥\u0017V¶\u0011\r\u001cÅü{\u0099\"°¦8\u008fY\u009f\u0080Øpð\u000fE3Ê>\u00ad\u0017O5õ,ËÛ](\u0003\u0010¹\u0019S\\©\u008dx2íhæS²ÀZ{\f²\\\u0019Õôµ,\\aýËÐ\u0007r\u001d\u0006\u0080¨¢¾\u0014\u000e\u0083û+!vû\"ç\u001b\u009e\u0012h\u0091¤Àç\tCÎ\u0004^\u0098d¾"
         .length();
      char var1 = '\t';
      int var8 = -1;

      label52:
      while (true) {
         byte var10000 = 122;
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
                     case 1 -> 71;
                     case 2 -> 96;
                     case 3 -> 73;
                     case 4 -> 117;
                     case 5 -> 59;
                     default -> 13;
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
                     g = new String[15];
                     lllIlIIIIIllIIIIlllIlllIIIlllIllllIIIlIIlIlIIlllIIIIIlIllIlIlIlllIlIIlllIIlIlIIlllIlI = new llIlIIIlIIlllllIIIIlIIIIIllIIIllIlIIllIllIIIIllIlIlIlIlIlIlIIlIllllllIlllIlIIIlIIllll.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll((kotlin.jvm.internal.DefaultConstructorMarker) null);
                     llIIlIIIlIlIlIIIllIlIlllllllllIllIlIlIIIlIlIllIllIIIllIIlllllIIllIlIIlIllllIlIllIlllI = new llIlIIIlIIlllllIIIIlIIIIIllIIIllIlIIllIllIIIIllIlIlIlIlIlIlIIlIllllllIlllIlIIIlIIllll();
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

                  var2 = "ÿ2«\t¹Ã(u\u0092\u009eµ\u001f*\u0013\u0010\u0092\n\u0004çíXU\u001cÇî÷É°Åë_\u009a]\u0004ß\u0015I\t";
                  var4 = "ÿ2«\t¹Ã(u\u0092\u009eµ\u001f*\u0013\u0010\u0092\n\u0004çíXU\u001cÇî÷É°Åë_\u009a]\u0004ß\u0015I\t".length();
                  var1 = '!';
                  var8 = -1;
            }

            var10000 = 31;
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
      int var2 = (var0 ^ -27251) & 65535;
      if (g[var2] == null) {
         char[] var3 = f[var2].toCharArray();

         short var4 = switch (var3[0] & 0xFF) {
            case 0 -> 153;
            case 1 -> 200;
            case 2 -> 147;
            case 3 -> 161;
            case 4 -> 239;
            case 5 -> 25;
            case 6 -> 127;
            case 7 -> 199;
            case 8 -> 86;
            case 9 -> 80;
            case 10 -> 44;
            case 11 -> 7;
            case 12 -> 250;
            case 13 -> 203;
            case 14 -> 190;
            case 15 -> 117;
            case 16 -> 4;
            case 17 -> 215;
            case 18 -> 144;
            case 19 -> 252;
            case 20 -> 148;
            case 21 -> 58;
            case 22 -> 98;
            case 23 -> 172;
            case 24 -> 119;
            case 25 -> 249;
            case 26 -> 110;
            case 27 -> 63;
            case 28 -> 91;
            case 29 -> 237;
            case 30 -> 116;
            case 31 -> 142;
            case 32 -> 13;
            case 33 -> 221;
            case 34 -> 225;
            case 35 -> 223;
            case 36 -> 31;
            case 37 -> 151;
            case 38 -> 102;
            case 39 -> 218;
            case 40 -> 183;
            case 41 -> 35;
            case 42 -> 52;
            case 43 -> 247;
            case 44 -> 193;
            case 45 -> 194;
            case 46 -> 30;
            case 47 -> 95;
            case 48 -> 56;
            case 49 -> 93;
            case 50 -> 65;
            case 51 -> 60;
            case 52 -> 186;
            case 53 -> 133;
            case 54 -> 137;
            case 55 -> 222;
            case 56 -> 129;
            case 57 -> 217;
            case 58 -> 231;
            case 59 -> 67;
            case 60 -> 184;
            case 61 -> 188;
            case 62 -> 152;
            case 63 -> 220;
            case 64 -> 181;
            case 65 -> 245;
            case 66 -> 23;
            case 67 -> 212;
            case 68 -> 187;
            case 69 -> 48;
            case 70 -> 120;
            case 71 -> 76;
            case 72 -> 180;
            case 73 -> 90;
            case 74 -> 59;
            case 75 -> 167;
            case 76 -> 132;
            case 77 -> 143;
            case 78 -> 173;
            case 79 -> 123;
            case 80 -> 150;
            case 81 -> 41;
            case 82 -> 11;
            case 83 -> 57;
            case 84 -> 198;
            case 85 -> 210;
            case 86 -> 204;
            case 87 -> 154;
            case 88 -> 246;
            case 89 -> 73;
            case 90 -> 50;
            case 91 -> 29;
            case 92 -> 182;
            case 93 -> 134;
            case 94 -> 83;
            case 95 -> 105;
            case 96 -> 159;
            case 97 -> 236;
            case 98 -> 20;
            case 99 -> 85;
            case 100 -> 103;
            case 101 -> 84;
            case 102 -> 174;
            case 103 -> 64;
            case 104 -> 36;
            case 105 -> 75;
            case 106 -> 160;
            case 107 -> 156;
            case 108 -> 27;
            case 109 -> 12;
            case 110 -> 74;
            case 111 -> 72;
            case 112 -> 170;
            case 113 -> 32;
            case 114 -> 96;
            case 115 -> 88;
            case 116 -> 47;
            case 117 -> 19;
            case 118 -> 226;
            case 119 -> 168;
            case 120 -> 10;
            case 121 -> 89;
            case 122 -> 244;
            case 123 -> 248;
            case 124 -> 205;
            case 125 -> 8;
            case 126 -> 185;
            case 127 -> 136;
            case 128 -> 202;
            case 129 -> 109;
            case 130 -> 169;
            case 131 -> 66;
            case 132 -> 78;
            case 133 -> 15;
            case 134 -> 108;
            case 135 -> 38;
            case 136 -> 209;
            case 137 -> 21;
            case 138 -> 139;
            case 139 -> 195;
            case 140 -> 111;
            case 141 -> 234;
            case 142 -> 18;
            case 143 -> 14;
            case 144 -> 49;
            case 145 -> 227;
            case 146 -> 70;
            case 147 -> 224;
            case 148 -> 107;
            case 149 -> 207;
            case 150 -> 135;
            case 151 -> 131;
            case 152 -> 140;
            case 153 -> 17;
            case 154 -> 145;
            case 155 -> 112;
            case 156 -> 6;
            case 157 -> 33;
            case 158 -> 39;
            case 159 -> 189;
            case 160 -> 253;
            case 161 -> 54;
            case 162 -> 235;
            case 163 -> 214;
            case 164 -> 46;
            case 165 -> 100;
            case 166 -> 71;
            case 167 -> 179;
            case 168 -> 37;
            case 169 -> 206;
            case 170 -> 149;
            case 171 -> 106;
            case 172 -> 5;
            case 173 -> 241;
            case 174 -> 192;
            case 175 -> 40;
            case 176 -> 104;
            case 177 -> 114;
            case 178 -> 164;
            case 179 -> 22;
            case 180 -> 118;
            case 181 -> 178;
            case 182 -> 219;
            case 183 -> 81;
            case 184 -> 230;
            case 185 -> 254;
            case 186 -> 201;
            case 187 -> 175;
            case 188 -> 238;
            case 189 -> 197;
            case 190 -> 228;
            case 191 -> 121;
            case 192 -> 1;
            case 193 -> 62;
            case 194 -> 240;
            case 195 -> 26;
            case 196 -> 51;
            case 197 -> 208;
            case 198 -> 34;
            case 199 -> 113;
            case 200 -> 176;
            case 201 -> 196;
            case 202 -> 126;
            case 203 -> 157;
            case 204 -> 162;
            case 205 -> 42;
            case 206 -> 141;
            case 207 -> 68;
            case 208 -> 82;
            case 209 -> 69;
            case 210 -> 28;
            case 211 -> 43;
            case 212 -> 191;
            case 213 -> 101;
            case 214 -> 158;
            case 215 -> 92;
            case 216 -> 3;
            case 217 -> 97;
            case 218 -> 163;
            case 219 -> 229;
            case 220 -> 2;
            case 221 -> 213;
            case 222 -> 87;
            case 223 -> 130;
            case 224 -> 45;
            case 225 -> 243;
            case 226 -> 99;
            case 227 -> 61;
            case 228 -> 216;
            case 229 -> 255;
            case 230 -> 53;
            case 231 -> 94;
            case 232 -> 233;
            case 233 -> 125;
            case 234 -> 128;
            case 235 -> 155;
            case 236 -> 211;
            case 237 -> 232;
            case 238 -> 55;
            case 239 -> 0;
            case 240 -> 16;
            case 241 -> 24;
            case 242 -> 115;
            case 243 -> 177;
            case 244 -> 79;
            case 245 -> 124;
            case 246 -> 251;
            case 247 -> 138;
            case 248 -> 242;
            case 249 -> 166;
            case 250 -> 146;
            case 251 -> 165;
            case 252 -> 171;
            case 253 -> 9;
            case 254 -> 122;
            default -> 77;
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

      private llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll() {
      }
       public llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll(kotlin.jvm.internal.DefaultConstructorMarker var1) { this(); }
   }
}
