package me.octo.client;

import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import kotlin.ranges.RangesKt;
import me.octo.client.utils.lIIIIIllIIIlIIlIllIlIllllIlIlIIIllIlllllIlIllIIllllIIlIllIIIlllIIIllIIlIlIlIlIIIIIlIl;
import me.octo.client.utils.lIIIIlIIllIIlIlIIlIllIIllIIIlIllIIllIIIlIlIllIlIlIIlIlIIlIIlIIlIlIlIllllIIIllIIlIIIll;
import me.octo.client.utils.llIIIIlIIIllIIllIllIIllIlIIlIlIlllIlllIlIlIlIIlIlIIIIllllllIllIIIIlIllIllIIIlIIlIllll;
import me.octo.client.utils.lllIIlIllIIIIIlIIIIlIllllllIIllIlIlIIlllllIIlIIlIIIIlIIllIIIlIlIIIllllIIIIlIlIIIIlIIl;

public final class IlllllIIIllllIIlIIlIIIIIIIIIlIllllIIlIllIllIllllIIlIlIlIIlllIlIIIIIIllIIllllIIlllIllI
   implements IlIIIIIlIIlIIIIlIlIIllIlllIlllIllIlIlIllllIIllIIIIllIllIlIlIIIIIIIIIlIlIIlIlIlIlIllIl,
   IlIIlIIIlIIlIlIIlllIlllIIIlIlIllIllIIIlIlIllIIlIIIlIIllIlllIIllIIIIlIlIlllIllllllIIII {
   @NotNull
   private final lIIlllIlIIIlIlIIllIlllIllllIlIIIIlllIIlIlIIllIlIIlIlIllIIlIIlllIlIlIllIllIlIIlIIlllll IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl;
   private final float lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII;
   @Nullable
   private IlllllIIIllllIIlIIlIIIIIIIIIlIllllIIlIllIllIllllIIlIlIlIIlllIlIIIIIIllIIllllIIlllIllI.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl;
   private long lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI;
   private long IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII;
   private int IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI;
   private static String[] d;
   private static String[] e;

   public IlllllIIIllllIIlIIlIIIIIIIIIlIllllIIlIllIllIllllIIlIlIlIIlllIlIIIIIIllIIllllIIlllIllI(
      @NotNull lIIlllIlIIIlIlIIllIlllIllllIlIIIIlllIIlIlIIllIlIIlIlIllIIlIIlllIlIlIllIllIlIIlIIlllll var1
   ) {
      short var10001 = 31866;
      short var10002 = -13712;
      Intrinsics.checkNotNullParameter(var1, "setting");
      super();
      this.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl = var1;
      this.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII = 11.0F;
      this.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI = Integer.MIN_VALUE;
   }

   private final String f() {
      String var10000 = this.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.Z();
      short var10001 = 31867;
      short var10002 = 8618;
      return "pmpulse:" + var10000;
   }

   @NotNull
   public lIIlllIIlIIIIIllIlIlllIllIIIIlIIlIlIIIlIIIlllllIIllllIIIIIllIIIlIIllllIIIIlIIlIllllll a(
      @NotNull GuiGraphicsExtractor param1,
      @NotNull llIlllIIIIIlllIIlIllllIIlIllIllIIllllIIllllllIIIllIIlIIllIllIIlIlllllllIIIlIlIIIlIlll param2,
      int param3,
      int param4,
      int param5
   ) {
      Intrinsics.checkNotNullParameter(param1, "drawContext");
      String[] var6 = lllIIllIlllIIlllllllIIlIllllllIIlIlIIlIIIlIlllIllIlIlIlIllllIlIlIIllIlIIIlIllllIlIllI.IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll.e();
      Intrinsics.checkNotNullParameter(param2, "resolution");
      int var8 = this.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.a(
         param1, (int)param2.c(), param3, (int)param2.e()
      );
      float var9 = param2.e() - 14.0F;
      float var10 = 12.0F;
      float var11 = var9 - this.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII;
      float var12 = 44.0F;
      float var13 = 20.0F;
      float var14 = var11
         - this.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII
         - var10
         - var12;
      float var15 = var14 - var10 - this.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII;
      float var16 = param3 + 13.0F;
      float var21 = this.a(param4, param5, var15, var16);
      float var22 = this.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII * this.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII;
      boolean var17 = var6 == null ? var21 != var22 : var21 <= var22;
      float var23 = this.a(param4, param5, var11, var16);
      float var24 = this.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII * this.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII;
      boolean var18 = var6 == null ? var23 != var24 : var23 <= var24;

      this.a(
         var15,
         var16,
         "\u2212",
         var17,
         this.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl
            == IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII,
         this.lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI,
         "pmminus:" + this.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.Z()
      );

      int var19 = this.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.M();
      if (var6 != null && this.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI == Integer.MIN_VALUE) {
         this.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI = var19;
      }

      if (var6 == null ? this.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI != Integer.MIN_VALUE : var19 != this.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI) {
         this.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI = var19;
         lIIIIIllIIIlIIlIllIlIllllIlIlIIIllIlllllIlIllIIllllIIlIllIIIlllIIIllIIlIlIlIlIIIIIlIl.a(
            lIIIIIllIIIlIIlIllIlIllllIlIlIIIllIlllllIlIllIIllllIIlIllIIIlllIIIllIIlIlIlIlIIIIIlIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl,
            this.f(),
            IllIIIlIIIIllIIlIlIIIlllIIllllIllllllIlIlIlIIlllIlIlIllllIIlIlIIlIIIlIIIIlIIlIIIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl
               .ah()
               .a(150),
            4.0F,
            0L,
            8,
            null
         );
      }

      lllIIlIllIIIIIlIIIIlIllllllIIllIlIlIIlllllIIlIIlIIIIlIIllIIIlIlIIIllllIIIIlIlIIIIlIIl.a(
         var14,
         var16 - var13 / 2.0F,
         var12,
         var13,
         IllIIIlIIIIllIIlIlIIIlllIIllllIllllllIlIlIlIIlllIlIlIllllIIlIlIIlIIIlIIIIlIIlIIIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl
            .j(),
         5.0F
      );
      lllIIlIllIIIIIlIIIIlIllllllIIllIlIlIIlllllIIlIIlIIIIlIIllIIIlIlIIIllllIIIIlIlIIIIlIIl.a(
         var14,
         var16 - var13 / 2.0F,
         var12,
         var13,
         1.0F,
         IllIIIlIIIIllIIlIlIIIlllIIllllIllllllIlIlIlIIlllIlIlIllllIIlIlIIlIIIlIIIIlIIlIIIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl
            .y()
            .a(0.5F),
         5.0F
      );
      lIIIIIllIIIlIIlIllIlIllllIlIlIIIllIlllllIlIllIIllllIIlIllIIIlllIIIllIIlIlIlIlIIIIIlIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl
         .b(this.f(), var14, var16 - var13 / 2.0F, var12, var13, 5.0F);
      lIIIIlIIllIIlIlIIlIllIIllIIIlIllIIllIIIlIlIllIlIlIIlIlIIlIIlIIlIlIlIllllIIIllIIlIIIll.IIllIlIlIlIIlIIIlIIIIlIlIllllIlIlIIIIlIIlIIlIIlllIllllllIlIIIlIllIllIlllIlIllIllIllIl
         .b(
            String.valueOf(this.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.M()),
            (int)(var14 + var12 / 2.0F),
            (int)var16,
            IllIIIlIIIIllIIlIlIIIlllIIllllIllllllIlIlIlIIlllIlIlIllllIIlIlIIlIIIlIIIIlIIlIIIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl
               .a()
         );

      this.a(
         var11,
         var16,
         "+",
         var18,
         this.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl
            == IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl,
         this.IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII,
         "pmplus:" + this.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.Z()
      );

      IlIIlIIIlIIlIlIIlllIlllIIIlIlIllIllIIIlIlIllIIlIIIlIIllIlllIIllIIIIlIlIlllIllllllIIII var20 = null;
      if (var6 == null ? !(var21 <= var22) : (var17 || var18) && param5 > param2.d() + 5) {
         llIIlIlllllIllIllllIlllIllIIlllllIllllllIlIIllIIIIlllIIIlllllIIIlIllllIllIIlllIlIlIlI.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl
            .a(true);
         this.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl = var17
            ? IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII
            : IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl;
         var20 = this;
      }

      return new lIIlllIIlIIIIIllIlIlllIllIIIIlIIlIlIIIlIIIlllllIIllllIIIIIllIIIlIIllllIIIIlIIlIllllll(
         var8, var20
      );
   }

   private final float a(float var1, float var2, float var3, float var4) {
      float var5 = var1 - var3;
      float var6 = var2 - var4;
      return var5 * var5 + var6 * var6;
   }

   private final void a(float param1, float param2, String param3, boolean param4, boolean param5, long param6, String param8) {
      String[] var9 = lllIIllIlllIIlllllllIIlIllllllIIlIlIIlIIIlIlllIllIlIlIlIllllIlIlIIllIlIIIlIllllIlIllI.IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll.e();
      float var10 = lIIIIIllIIIlIIlIllIlIllllIlIlIIIllIlllllIlIllIIllllIIlIllIIIlllIIIllIIlIlIlIlIIIIIlIl.a(lIIIIIllIIIlIIlIllIlIllllIlIlIIIllIlllllIlIllIIllllIIlIllIIIlllIIIllIIlIlIlIlIIIIIlIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl, param8, param4, 0.0F, 4, null);
      if (var9 != null && var10 > 0.01F) {
         lllIIlIllIIIIIlIIIIlIllllllIIllIlIlIIlllllIIlIIlIIIIlIIllIIIlIlIIIllllIIIIlIlIIIIlIIl.a(param1, param2, this.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII * (1.0F + var10 * 0.18F),
            IllIIIlIIIIllIIlIlIIIlllIIllllIllllllIlIlIlIIlllIlIlIllllIIlIlIIlIIIlIIIIlIIlIIIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.ah().a(RangesKt.coerceIn((int)(var10 * 60.0F), 0, 255)));
      }
      llIIIIlIIIllIIllIllIIllIlIIlIlIlllIlllIlIlIlIIlIlIIIIllllllIllIIIIlIllIllIIIlIIlIllll var11 = (var9 == null ? var10 != 0.01F : param5 || param4)
         ? IllIIIlIIIIllIIlIlIIIlllIIllllIllllllIlIlIlIIlllIlIlIllllIIlIlIIlIIIlIIIIlIIlIIIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.H() : IllIIIlIIIIllIIlIlIIIlllIIllllIllllllIlIlIlIIlllIlIlIllllIIlIlIIlIIIlIIIIlIIlIIIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.G();
      lllIIlIllIIIIIlIIIIlIllllllIIllIlIlIIlllllIIlIIlIIIIlIIllIIIlIlIIIllllIIIIlIlIIIIlIIl.a(param1, param2, this.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII, var11);
      lllIIlIllIIIIIlIIIIlIllllllIIllIlIlIIlllllIIlIIlIIIIlIIllIIIlIlIIIllllIIIIlIlIIIIlIIl.b(param1, param2, this.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII, 1.0F, IllIIIlIIIIllIIlIlIIIlllIIllllIllllllIlIlIlIIlllIlIlIllllIIlIlIIlIIIlIIIIlIIlIIIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.y().a(0.5F));
      if (param5) {
         long var12 = System.currentTimeMillis() - param6;
         if (var9 == null || var12 < 150L) {
            float var14 = RangesKt.coerceIn((float)var12 / 150.0F, 0.0F, 1.0F);
            lllIIlIllIIIIIlIIIIlIllllllIIllIlIlIIlllllIIlIIlIIIIlIIllIIIlIlIIIllllIIIIlIlIIIIlIIl.a(param1, param2, this.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII * (1.0F + var14 * 0.6F),
               new llIIIIlIIIllIIllIllIIllIlIIlIlIlllIlllIlIlIlIIlIlIIIIllllllIllIIIIlIllIllIIIlIIlIllll(255, 255, 255, (int)(50.0F * (1.0F - var14))));
         }
      }
      lIIIIlIIllIIlIlIIlIllIIllIIIlIllIIllIIIlIlIllIlIlIIlIlIIlIIlIIlIlIlIllllIIIllIIlIIIll.IIllIlIlIlIIlIIIlIIIIlIlIllllIlIlIIIIlIIlIIlIIlllIllllllIlIIIlIllIllIlllIlIllIllIllIl.b(param3, (int)param1, (int)param2,
         param4 || var9 != null && param5 ? IllIIIlIIIIllIIlIlIIIlllIIllllIllllllIlIlIlIIlllIlIlIllllIIlIlIIlIIIlIIIIlIIlIIIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.a() : IllIIIlIIIIllIIlIlIIIlllIIllllIllllllIlIlIlIIlllIlIlIllllIIlIlIIlIIIlIIIIlIIlIIIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.b());
   }

   public int a(@NotNull llIlllIIIIIlllIIlIllllIIlIllIllIIllllIIllllllIIIllIIlIIllIllIIlIlllllllIIIlIlIIIlIlll param1) {
      String[] var2 = lllIIllIlllIIlllllllIIlIllllllIIlIlIIlIIIlIlllIllIlIlIlIllllIlIlIIllIlIIIlIllllIlIllI.IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll.e();
      Intrinsics.checkNotNullParameter(param1, "resolution");
      Object var4 = this.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl;
      IIlIIIIlllIIlIlIIlllllIllllllIIllllIllllIlIlIIllIlIIIIIIIllllIllIIlllIIIIlllIIlllIlll var3 = var2 == null || var4 instanceof IIlIIIIlllIIlIlIIlllllIllllllIIllllIllllIlIlIIllIlIIIIIIIllllIllIIlllIIIIlllIIlllIlll ? (IIlIIIIlllIIlIlIIlllllIllllllIIllllIllllIlIlIIllIlIIIIIIIllllIllIIlllIIIIlllIIlllIlll)var4 : null;
      return (var2 == null || var3 != null) && var3.ab().length() > 0 ? 42 : 32;
   }

   @NotNull
   public IlllllIIllIlIIIlIlIIIIllIIlllIIIlIllIlIIIlIIIlIIIIlllIlllIlIlIllIIlIIlIlIIIlIIIllIlll c() {
      return (IlllllIIllIlIIIlIlIIIIllIIlllIIIlIllIlIIIlIIIlIIIIlllIlllIlIlIllIIlIIlIlIIIlIIIllIlll)this.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl;
   }

   public void a(char var1, int var2) {
   }

   public void e() {
      String[] var1 = lllIIllIlllIIlllllllIIlIllllllIIlIlIIlIIIlIlllIllIlIlIlIllllIlIlIIllIlIIIlIllllIlIllI.IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll.e();
      if (var1 == null) {
         throw new NoWhenBranchMatchedException();
      }
      if (this.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl == null) {
         return;
      }
      switch (this.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl.ordinal()) {
         case 0:
            this.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.P();
            this.IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII = System.currentTimeMillis();
            break;
         case 1:
            this.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.Q();
            this.lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI = System.currentTimeMillis();
            break;
         default:
            throw new NoWhenBranchMatchedException();
      }
   }

   private static NoWhenBranchMatchedException a(NoWhenBranchMatchedException var0) {
      return var0;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static {
      char[] var20 = null; // PX-FIX
   pxClinit: {
      String[] var5 = new String[7];
      int var3 = 0;
      String var2 = "dÜ}\\Ú\u009e\u0003\u000bÀón^½ºK\u009bY\u000eý\b8óö ²;kz\u0007ÊuÏx\u0014\u001c\u0018\n\u008b|ÁB78Ê\u008f:$";
      int var4 = "dÜ}\\Ú\u009e\u0003\u000bÀón^½ºK\u009bY\u000eý\b8óö ²;kz\u0007ÊuÏx\u0014\u001c\u0018\n\u008b|ÁB78Ê\u008f:$".length();
      char var1 = 7;
      int var8 = -1;

      label52:
      while (true) {
         byte var10000 = 105;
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
                     case 0 -> 22;
                     case 1 -> 89;
                     case 2 -> 121;
                     case 3 -> 4;
                     case 4 -> 21;
                     case 5 -> 67;
                     default -> 95;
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
                     e = new String[7];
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

                  var2 = "Ü{\u0003\u008aG\tì\u0081ÖÍ\bfª\b¿ùi~Þ";
                  var4 = "Ü{\u0003\u008aG\tì\u0081ÖÍ\bfª\b¿ùi~Þ".length();
                  var1 = '\n';
                  var8 = -1;
            }

            var10000 = 96;
            var10001 = var2.substring(++var8, var8 + var1);
            var10002 = 0;
         }
      }
   }
}

   private static String a(int var0, int var1) {
      int var2 = (var0 ^ 31865) & 65535;
      if (e[var2] == null) {
         char[] var3 = d[var2].toCharArray();

         short var4 = switch (var3[0] & 0xFF) {
            case 0 -> 235;
            case 1 -> 188;
            case 2 -> 94;
            case 3 -> 215;
            case 4 -> 97;
            case 5 -> 248;
            case 6 -> 180;
            case 7 -> 179;
            case 8 -> 191;
            case 9 -> 202;
            case 10 -> 86;
            case 11 -> 10;
            case 12 -> 75;
            case 13 -> 178;
            case 14 -> 133;
            case 15 -> 151;
            case 16 -> 38;
            case 17 -> 0;
            case 18 -> 103;
            case 19 -> 249;
            case 20 -> 43;
            case 21 -> 101;
            case 22 -> 118;
            case 23 -> 35;
            case 24 -> 169;
            case 25 -> 72;
            case 26 -> 67;
            case 27 -> 21;
            case 28 -> 70;
            case 29 -> 5;
            case 30 -> 183;
            case 31 -> 205;
            case 32 -> 241;
            case 33 -> 194;
            case 34 -> 18;
            case 35 -> 140;
            case 36 -> 159;
            case 37 -> 114;
            case 38 -> 37;
            case 39 -> 16;
            case 40 -> 112;
            case 41 -> 29;
            case 42 -> 9;
            case 43 -> 153;
            case 44 -> 54;
            case 45 -> 172;
            case 46 -> 230;
            case 47 -> 214;
            case 48 -> 216;
            case 49 -> 211;
            case 50 -> 79;
            case 51 -> 11;
            case 52 -> 176;
            case 53 -> 3;
            case 54 -> 91;
            case 55 -> 231;
            case 56 -> 252;
            case 57 -> 197;
            case 58 -> 229;
            case 59 -> 141;
            case 60 -> 201;
            case 61 -> 39;
            case 62 -> 81;
            case 63 -> 138;
            case 64 -> 63;
            case 65 -> 221;
            case 66 -> 223;
            case 67 -> 171;
            case 68 -> 142;
            case 69 -> 15;
            case 70 -> 32;
            case 71 -> 115;
            case 72 -> 122;
            case 73 -> 40;
            case 74 -> 129;
            case 75 -> 92;
            case 76 -> 68;
            case 77 -> 4;
            case 78 -> 219;
            case 79 -> 247;
            case 80 -> 66;
            case 81 -> 2;
            case 82 -> 61;
            case 83 -> 145;
            case 84 -> 134;
            case 85 -> 106;
            case 86 -> 209;
            case 87 -> 116;
            case 88 -> 51;
            case 89 -> 182;
            case 90 -> 58;
            case 91 -> 25;
            case 92 -> 7;
            case 93 -> 95;
            case 94 -> 228;
            case 95 -> 154;
            case 96 -> 147;
            case 97 -> 139;
            case 98 -> 189;
            case 99 -> 120;
            case 100 -> 83;
            case 101 -> 244;
            case 102 -> 71;
            case 103 -> 192;
            case 104 -> 1;
            case 105 -> 87;
            case 106 -> 132;
            case 107 -> 105;
            case 108 -> 136;
            case 109 -> 48;
            case 110 -> 222;
            case 111 -> 137;
            case 112 -> 135;
            case 113 -> 107;
            case 114 -> 234;
            case 115 -> 65;
            case 116 -> 236;
            case 117 -> 50;
            case 118 -> 218;
            case 119 -> 69;
            case 120 -> 148;
            case 121 -> 226;
            case 122 -> 44;
            case 123 -> 102;
            case 124 -> 98;
            case 125 -> 24;
            case 126 -> 104;
            case 127 -> 123;
            case 128 -> 204;
            case 129 -> 186;
            case 130 -> 174;
            case 131 -> 225;
            case 132 -> 196;
            case 133 -> 181;
            case 134 -> 187;
            case 135 -> 42;
            case 136 -> 46;
            case 137 -> 55;
            case 138 -> 33;
            case 139 -> 245;
            case 140 -> 220;
            case 141 -> 130;
            case 142 -> 240;
            case 143 -> 143;
            case 144 -> 14;
            case 145 -> 12;
            case 146 -> 111;
            case 147 -> 26;
            case 148 -> 23;
            case 149 -> 28;
            case 150 -> 246;
            case 151 -> 161;
            case 152 -> 89;
            case 153 -> 232;
            case 154 -> 152;
            case 155 -> 73;
            case 156 -> 85;
            case 157 -> 200;
            case 158 -> 224;
            case 159 -> 74;
            case 160 -> 206;
            case 161 -> 207;
            case 162 -> 80;
            case 163 -> 93;
            case 164 -> 165;
            case 165 -> 64;
            case 166 -> 6;
            case 167 -> 82;
            case 168 -> 30;
            case 169 -> 121;
            case 170 -> 31;
            case 171 -> 190;
            case 172 -> 128;
            case 173 -> 150;
            case 174 -> 41;
            case 175 -> 251;
            case 176 -> 62;
            case 177 -> 168;
            case 178 -> 109;
            case 179 -> 84;
            case 180 -> 253;
            case 181 -> 170;
            case 182 -> 213;
            case 183 -> 250;
            case 184 -> 164;
            case 185 -> 208;
            case 186 -> 53;
            case 187 -> 198;
            case 188 -> 56;
            case 189 -> 195;
            case 190 -> 227;
            case 191 -> 34;
            case 192 -> 233;
            case 193 -> 47;
            case 194 -> 166;
            case 195 -> 119;
            case 196 -> 90;
            case 197 -> 210;
            case 198 -> 131;
            case 199 -> 45;
            case 200 -> 254;
            case 201 -> 76;
            case 202 -> 242;
            case 203 -> 212;
            case 204 -> 155;
            case 205 -> 13;
            case 206 -> 156;
            case 207 -> 255;
            case 208 -> 167;
            case 209 -> 88;
            case 210 -> 100;
            case 211 -> 185;
            case 212 -> 117;
            case 213 -> 78;
            case 214 -> 22;
            case 215 -> 203;
            case 216 -> 199;
            case 217 -> 36;
            case 218 -> 193;
            case 219 -> 57;
            case 220 -> 177;
            case 221 -> 113;
            case 222 -> 19;
            case 223 -> 110;
            case 224 -> 27;
            case 225 -> 243;
            case 226 -> 125;
            case 227 -> 126;
            case 228 -> 124;
            case 229 -> 162;
            case 230 -> 127;
            case 231 -> 184;
            case 232 -> 77;
            case 233 -> 146;
            case 234 -> 52;
            case 235 -> 217;
            case 236 -> 108;
            case 237 -> 239;
            case 238 -> 173;
            case 239 -> 175;
            case 240 -> 163;
            case 241 -> 157;
            case 242 -> 238;
            case 243 -> 96;
            case 244 -> 237;
            case 245 -> 20;
            case 246 -> 8;
            case 247 -> 49;
            case 248 -> 144;
            case 249 -> 158;
            case 250 -> 160;
            case 251 -> 149;
            case 252 -> 59;
            case 253 -> 99;
            case 254 -> 17;
            default -> 60;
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

   // PX-FIX SYN5: synthetic members recovered from class bytes (name,descriptor) exact.

   // Interface default delegates (jar ACC_BRIDGE/ACC_SYNTHETIC): javac reproduces the body and the
   // exact (name,descriptor) but records only ACC_PUBLIC, so the flag deviation is expected.

   public float a() {
      return IlIIIIIlIIlIIIIlIlIIllIlllIlllIllIlIlIllllIIllIIIIllIllIlIlIIIIIIIIIlIlIIlIlIlIlIllIl.super.a();
   }

   public int b() {
      return IlIIIIIlIIlIIIIlIlIIllIlllIlllIllIlIlIllllIIllIIIIllIllIlIlIIIIIIIIIlIlIIlIlIlIlIllIl.super.b();
   }

   public boolean a(@NotNull GuiGraphicsExtractor var1, int var2, int var3, int var4, int var5, float var6) {
      return IlIIIIIlIIlIIIIlIlIIllIlllIlllIllIlIlIllllIIllIIIIllIllIlIlIIIIIIIIIlIlIIlIlIlIlIllIl.super.a(var1, var2, var3, var4, var5, var6);
   }

   public boolean b(@NotNull GuiGraphicsExtractor var1, int var2, int var3, int var4, int var5, float var6) {
      return IlIIIIIlIIlIIIIlIlIIllIlllIlllIllIlIlIllllIIllIIIIllIllIlIlIIIIIIIIIlIlIIlIlIlIlIllIl.super.b(var1, var2, var3, var4, var5, var6);
   }

   public boolean a(@NotNull GuiGraphicsExtractor var1, int var2, int var3, float var4, float var5, float var6, float var7) {
      return IlIIIIIlIIlIIIIlIlIIllIlllIlllIllIlIlIllllIIllIIIIllIllIlIlIIIIIIIIIlIlIIlIlIlIlIllIl.super.a(var1, var2, var3, var4, var5, var6, var7);
   }

   public void d() {
      IlIIIIIlIIlIIIIlIlIIllIlllIlllIllIlIlIllllIIllIIIIllIllIlIlIIIIIIIIIlIlIIlIlIlIlIllIl.super.d();
   }

   public boolean a(int var1, int var2, int var3, int var4, int var5, int var6) {
      return IlIIIIIlIIlIIIIlIlIIllIlllIlllIllIlIlIllllIIllIIIIllIllIlIlIIIIIIIIIlIlIIlIlIlIlIllIl.super.a(var1, var2, var3, var4, var5, var6);
   }

   public static enum IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI {
      IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl,
      lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII;
      private static final IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI[] c() {
         return new IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI[]{ IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl, lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII };
      }


      public static IlllllIIIllllIIlIIlIIIIIIIIIlIllllIIlIllIllIllllIIlIlIlIIlllIlIIIIIIllIIllllIIlllIllI.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI[] a() {
         return (IlllllIIIllllIIlIIlIIIIIIIIIlIllllIIlIllIllIllllIIlIlIlIIlllIlIIIIIIllIIllllIIlllIllI.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI[])IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl.clone();
      }

      public static IlllllIIIllllIIlIIlIIIIIIIIIlIllllIIlIllIllIllllIIlIlIlIIlllIlIIIIIIllIIllllIIlllIllI.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI a(
         String var0
      ) {
         return Enum.valueOf(
            IlllllIIIllllIIlIIlIIIIIIIIIlIllllIIlIllIllIllllIIlIlIlIIlllIlIIIIIIllIIllllIIlllIllI.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.class,
            var0
         );
      }

      @NotNull
      public static EnumEntries<IlllllIIIllllIIlIIlIIIIIIIIIlIllllIIlIllIllIllllIIlIlIlIIlllIlIIIIIIllIIllllIIlllIllI.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI> b() {
         return lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI;
      }

      // $VF: Irreducible bytecode was duplicated to produce valid code
      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      private static final IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI[] IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl = new IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI[]{IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl, lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII};
      private static final EnumEntries<IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI> lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI = kotlin.enums.EnumEntriesKt.enumEntries(IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl);
   }
}
