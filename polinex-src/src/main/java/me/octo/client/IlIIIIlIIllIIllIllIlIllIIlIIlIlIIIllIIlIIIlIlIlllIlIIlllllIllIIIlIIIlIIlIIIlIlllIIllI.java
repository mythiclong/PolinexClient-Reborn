package me.octo.client;

import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import org.jetbrains.annotations.NotNull;
import org.lwjgl.glfw.GLFW;

public final class IlIIIIlIIllIIllIllIlIllIIlIIlIlIIIllIIlIIIlIlIlllIlIIlllllIllIIIlIIIlIIlIIIlIlllIIllI
   implements IlIIIIIlIIlIIIIlIlIIllIlllIlllIllIlIlIllllIIllIIIIllIllIlIlIIIIIIIIIlIlIIlIlIlIlIllIl {
   @NotNull
   private final lIIIllIIIllllIIllIlIlIlIllIIlIlllIIlIllIllIIlIlIIlIIIIlIIlIlIIlllIIlIIlIIlllIIlIllllI IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl;
   private int lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII;
   private int IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl;
   private boolean lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI;
   private boolean IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII;
   private long IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI;
   private long IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll;
   private final float lIlIIllIIIIIIIIlIllIllIllIIIlIlllIlIlIllIlIIlllIllIIIllllllIlIlIIlIIIllIIIlIIlIIIIlll;
   private final float IlIIlllIllIIlIlllIlIIlIIlIIIlllIIIllIlIllllllIlllIIIIIIlIlIIIIllIIlllIIlIlIIIIlllllII;
   private static String[] d;
   private static String[] e;

   public IlIIIIlIIllIIllIllIlIllIIlIIlIlIIIllIIlIIIlIlIlllIlIIlllllIllIIIlIIIlIIlIIIlIlllIIllI(
      @NotNull lIIIllIIIllllIIllIlIlIlIllIIlIlllIIlIllIllIIlIlIIlIIIIlIIlIlIIlllIIlIIlIIlllIIlIllllI var1
   ) {
      short var10001 = -1531;
      short var10002 = 22885;
      Intrinsics.checkNotNullParameter(var1, "setting");
      super();
      this.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl = var1;
      this.lIlIIllIIIIIIIIlIllIllIllIIIlIlllIlIlIllIlIIlllIllIIIllllllIlIlIIlIIIllIIIlIIlIIIIlll = 180.0F;
      this.IlIIlllIllIIlIlllIlIIlIIlIIIlllIIIllIlIllllllIlllIIIIIIlIlIIIIllIIlllIIlIlIIIIlllllII = 90.0F;
      this.f();
   }

   private final void f() {
      this.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII = (int)me.octo.client.utils.IlIIIllIllIIIIIIIIllIIIIIlIlIIIlIllIlllIlIlIlIIIllIlIIIlIIlIlIllIllIIlllIlllIllllIlIl.b(
         this.lIlIIllIIIIIIIIlIllIllIllIIIlIlllIlIlIllIlIIlllIllIIIllllllIlIlIIlIIIllIIIlIIlIIIIlll
            * me.octo.client.utils.IlIIIllIllIIIIIIIIllIIIIIlIlIIIlIllIlllIlIlIlIIIllIlIIIlIIlIlIllIllIIlllIlllIllllIlIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl
               .d(
                  this.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.q(),
                  this.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.r(),
                  this.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.s()
               )
      );
      this.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl = (int)me.octo.client.utils.IlIIIllIllIIIIIIIIllIIIIIlIlIIIlIllIlllIlIlIlIIIllIlIIIlIIlIlIllIllIIlllIlllIllllIlIl.b(
         this.lIlIIllIIIIIIIIlIllIllIllIIIlIlllIlIlIllIlIIlllIllIIIllllllIlIlIIlIIIllIIIlIIlIIIIlll
            * me.octo.client.utils.IlIIIllIllIIIIIIIIllIIIIIlIlIIIlIllIlllIlIlIlIIIllIlIIIlIIlIlIllIllIIlllIlllIllllIlIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl
               .d(
                  this.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.q(),
                  this.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.r(),
                  this.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.t()
               )
      );
   }

   @NotNull
   @Override
   public lIIlllIIlIIIIIllIlIlllIllIIIIlIIlIlIIIlIIIlllllIIllllIIIIIllIIIlIIllllIIIIlIIlIllllll a(
      @NotNull GuiGraphicsExtractor var1,
      @NotNull llIlllIIIIIlllIIlIllllIIlIllIllIIllllIIllllllIIIllIIlIIllIllIIlIlllllllIIIlIlIIIlIlll var2,
      int var3,
      final int var4,
      int var5
   ) {
      Intrinsics.checkNotNullParameter(var1, "drawContext");
      Intrinsics.checkNotNullParameter(var2, "resolution");
      IlIIlIIIlIIlIlIIlllIlllIIIlIlIllIllIIIlIlIllIIlIIIlIIllIlllIIllIIIIlIlIlllIllllllIIII var7 = null;
      int var8 = var3 + 5;
      String[] var6 = IllllIIIlllllIlIIIIlIIlIIllIIllIIIIllllIlIIllIlIlllIlllllllIIIIllllIIIlllllllllIIlIll.x();
      String var9 = String.valueOf(this.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.r());
      float var10 = (float)me.octo.client.utils.lIIIIlIIllIIlIlIIlIllIIllIIIlIllIIllIIIlIlIllIlIlIIlIlIIlIIlIIlIlIlIllllIIIllIIlIIIll.a(me.octo.client.utils.lIIIIlIIllIIlIlIIlIllIIllIIIlIllIIllIIIlIlIllIlIlIIlIlIIlIIlIIlIlIlIllllIIIllIIlIIIll.IIllIlIlIlIIlIIIlIIIIlIlIllllIlIlIIIIlIIlIIlIIlllIllllllIlIIIlIllIllIlllIlIllIllIllIl, var9, false, 2, null);
      float var11 = var2.e() - 17.0F - var10 - 6.0F - this.IlIIlllIllIIlIlllIlIIlIIlIIIlllIIIllIlIllllllIlllIIIIIIlIlIIIIllIIlllIIlIlIIIIlllllII;
      String var12 = String.valueOf(this.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.q());
      double var13 = var11 - this.IlIIlllIllIIlIlllIlIIlIIlIIIlllIIIllIlIllllllIlllIIIIIIlIlIIIIllIIlllIIlIlIIIIlllllII - 8
         - me.octo.client.utils.lIIIIlIIllIIlIlIIlIllIIllIIIlIllIIllIIIlIlIllIlIlIIlIlIIlIIlIIlIlIlIllllIIIllIIlIIIll.a(me.octo.client.utils.lIIIIlIIllIIlIlIIlIllIIllIIIlIllIIllIIIlIlIllIlIlIIlIlIIlIIlIIlIlIlIllllIIIllIIlIIIll.IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII, var12, false, 2, null);
      int var15 = this.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.a(var1, (int)var2.c(), var3, (int)var13 - 10);
      if (var6 == null || !this.lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI && !this.IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII) {
         int var16 = var6 == null ? (this.lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI ? 1 : 0)
            : (int)me.octo.client.utils.IlIIIllIllIIIIIIIIllIIIIIlIlIIIlIllIlllIlIlIlIIIllIlIIIlIIlIlIllIllIIlllIlllIllllIlIl.b(this.lIlIIllIIIIIIIIlIllIllIllIIIlIlllIlIlIllIlIIlllIllIIIllllllIlIlIIlIIIllIIIlIIlIIIIlll * me.octo.client.utils.IlIIIllIllIIIIIIIIllIIIIIlIlIIIlIllIlllIlIlIlIIIllIlIIIlIIlIlIllIllIIlllIlllIllllIlIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.d(this.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.q(), this.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.r(), this.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.s()));
         int var17 = (int)me.octo.client.utils.IlIIIllIllIIIIIIIIllIIIIIlIlIIIlIllIlllIlIlIlIIIllIlIIIlIIlIlIllIllIIlllIlllIllllIlIl.b(this.lIlIIllIIIIIIIIlIllIllIllIIIlIlllIlIlIllIlIIlllIllIIIllllllIlIlIIlIIIllIIIlIIlIIIIlll * me.octo.client.utils.IlIIIllIllIIIIIIIIllIIIIIlIlIIIlIllIlllIlIlIlIIIllIlIIIlIIlIlIllIllIIlllIlllIllllIlIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.d(this.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.q(), this.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.r(), this.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.t()));
         if (var6 == null) {
            this.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl = var17;
         } else if (this.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII != var16 || this.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl != var17) {
            this.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII = var16;
            this.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl = var17;
         }
      }

      float var16 = var11 - this.IlIIlllIllIIlIlllIlIIlIIlIIIlllIIIllIlIllllllIlllIIIIIIlIlIIIIllIIlllIIlIlIIIIlllllII + this.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII;
      float var17 = var11 - this.IlIIlllIllIIlIlllIlIIlIIlIIIlllIIIllIlIllllllIlllIIIIIIlIlIIIIllIIlllIIlIlIIIIlllllII + this.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl;
      int var18 = var15 + var8 >> 1;
      boolean var19 = this.b(var1, var4, var5, var11, var18 - 7.0F, var16, var17);
      if (var6 == null) {
         if (!var19) {
            var7 = new IlIIIIlIIllIIllIllIlIllIIlIIlIlIIIllIIlIIIlIlIlllIlIIlllllIllIIIlIIIlIIlIIIlIlllIIllI.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI(this, var4, var18);
         }
      } else if (var19 && var5 > var2.d() + 5) {
         llIIlIlllllIllIllllIlllIllIIlllllIllllllIlIIllIIIIlllIIIlllllIIIlIllllIllIIlllIlIlIlI.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.a(true);
         if (this.a(var4, (int)var16, (int)var17) && !this.IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII) {
            var7 = new IlIIIIlIIllIIllIllIlIllIIlIIlIlIIIllIIlIIIlIlIlllIlIIlllllIllIIIlIIIlIIlIIIlIlllIIllI.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll(this, var4, var18);
         } else if (!this.lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI) {
            var7 = new IlIIIIlIIllIIllIllIlIllIIlIIlIlIIIllIIlIIIlIlIlllIlIIlllllIllIIIlIIIlIIlIIIlIlllIIllI.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI(this, var4, var18);
         }
      }

      me.octo.client.utils.lIIIIlIIllIIlIlIIlIllIIllIIIlIllIIllIIIlIlIllIlIlIIlIlIIlIIlIIlIlIlIllllIIIllIIlIIIll.a(me.octo.client.utils.lIIIIlIIllIIlIlIIlIllIIllIIIlIllIIllIIIlIlIllIlIlIIlIlIIlIIlIIlIlIlIllllIIIllIIlIIIll.IIllIlIlIlIIlIIIlIIIIlIlIllllIlIlIIIIlIIlIIlIIlllIllllllIlIIIlIllIllIlllIlIllIllIllIl, var12, (int)var13, var18 - 7, IllIIIlIIIIllIIlIlIIIlllIIllllIllllllIlIlIlIIlllIlIlIllllIIlIlIIlIIIlIIIIlIIlIIIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.a(), false, 16, null);
      me.octo.client.utils.lIIIIlIIllIIlIlIIlIllIIllIIIlIllIIllIIIlIlIllIlIlIIlIlIIlIIlIIlIlIlIllllIIIllIIlIIIll.a(me.octo.client.utils.lIIIIlIIllIIlIlIIlIllIIllIIIlIllIIllIIIlIlIllIlIlIIlIlIIlIIlIIlIlIlIllllIIIllIIlIIIll.IIllIlIlIlIIlIIIlIIIIlIlIllllIlIlIIIIlIIlIIlIIlllIllllllIlIIIlIllIllIlllIlIllIllIllIl, String.valueOf(this.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.r()), (int)(var11 + this.IlIIlllIllIIlIlllIlIIlIIlIIIlllIIIllIlIllllllIlllIIIIIIlIlIIIIllIIlllIIlIlIIIIlllllII + 6), var18 - 7, IllIIIlIIIIllIIlIlIIIlllIIllllIllllllIlIlIlIIlllIlIlIllllIIlIlIIlIIIlIIIIlIIlIIIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.a(), false, 16, null);
      me.octo.client.utils.lIIIIlIIllIIlIlIIlIllIIllIIIlIllIIllIIIlIlIllIlIlIIlIlIIlIIlIIlIlIlIllllIIIllIIlIIIll.IIllIlIlIlIIlIIIlIIIIlIlIllllIlIlIIIIlIIlIIlIIlllIllllllIlIIIlIllIllIlllIlIllIllIllIl.a(String.valueOf(this.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.s()), (int)var16, var18 + 8, IllIIIlIIIIllIIlIlIIIlllIIllllIllllllIlIlIlIIlllIlIlIllllIIlIlIIlIIIlIIIIlIIlIIIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.a());
      me.octo.client.utils.lIIIIlIIllIIlIlIIlIllIIllIIIlIllIIllIIIlIlIllIlIlIIlIlIIlIIlIIlIlIlIllllIIIllIIlIIIll.IIllIlIlIlIIlIIIlIIIIlIlIllllIlIlIIIIlIIlIIlIIlllIllllllIlIIIlIllIllIlllIlIllIllIllIl.a(String.valueOf(this.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.t()), (int)var17, var18 - 26, IllIIIlIIIIllIIlIlIIIlllIIllllIllllllIlIlIlIIlllIlIlIllllIIlIlIIlIIIlIIIIlIIlIIIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.a());
      int var20 = (int)(this.lIlIIllIIIIIIIIlIllIllIllIIIlIlllIlIlIllIlIIlllIllIIIllllllIlIlIIlIIIllIIIlIIlIIIIlll * this.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.u() / (this.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.r() - this.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.q()));
      if (var6 != null && this.lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI) {
         if (GLFW.glfwGetMouseButton(me.octo.client.utils.lIlIIIlIlIllllllIllllIIIIllIlllIIllIlllIlIIllIlllllllIllIIIIlIIIIIIIIllllIIIlllIlIlII.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII.getWindow().handle(), 0) == 1 && var5 > var2.d() + 5) {
            float var21 = var11 - this.IlIIlllIllIIlIlllIlIIlIIlIIIlllIIIllIlIllllllIlllIIIIIIlIlIIIIllIIlllIIlIlIIIIlllllII;
            float var22 = var11 + this.IlIIlllIllIIlIlllIlIIlIIlIIIlllIIIllIlIllllllIlllIIIIIIlIlIIIIllIIlllIIlIlIIIIlllllII;
            int var23 = var4;
            if (var23 < var21) {
               var23 = (int)var21;
            }
            if (var23 > var22) {
               var23 = (int)var22;
            }
            if (var23 > var17 - var20) {
               var23 = (int)(var17 - var20);
            }
            this.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII = (int)(var23 - var11 + this.IlIIlllIllIIlIlllIlIIlIIlIIIlllIIIllIlIllllllIlllIIIIIIlIlIIIIllIIlllIIlIlIIIIlllllII);
            this.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.a((int)var21, (int)var22, var23);
         } else {
            this.lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI = false;
         }
      }

      if (var6 == null || this.IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII) {
         if (var6 == null ? this.lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI : GLFW.glfwGetMouseButton(me.octo.client.utils.lIlIIIlIlIllllllIllllIIIIllIlllIIllIlllIlIIllIlllllllIllIIIIlIIIIIIIIllllIIIlllIlIlII.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII.getWindow().handle(), 0) == 1 && var5 > var2.d() + 5) {
            float var21 = var11 - this.IlIIlllIllIIlIlllIlIIlIIlIIIlllIIIllIlIllllllIlllIIIIIIlIlIIIIllIIlllIIlIlIIIIlllllII;
            float var22 = var11 + this.IlIIlllIllIIlIlllIlIIlIIlIIIlllIIIllIlIllllllIlllIIIIIIlIlIIIIllIIlllIIlIlIIIIlllllII;
            int var23 = var4;
            if (var6 == null) {
               var23 = var4 < var21 ? -1 : var4 == var21 ? 0 : 1;
            } else {
               if (var23 < var21) {
                  var23 = (int)var21;
               }
               if (var23 > var22) {
                  var23 = (int)var22;
               }
               if (var23 < var16 + var20) {
                  var23 = (int)(var16 + var20);
               }
            }
            this.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl = (int)(var23 - var11 + this.IlIIlllIllIIlIlllIlIIlIIlIIIlllIIIllIlIllllllIlllIIIIIIlIlIIIIllIIlllIIlIlIIIIlllllII);
            this.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.b((int)var21, (int)var22, var23);
            if (var6 == null) {
               this.IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII = false;
            }
         } else {
            this.IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII = false;
         }
      }
      return new lIIlllIIlIIIIIllIlIlllIllIIIIlIIlIlIIIlIIIlllllIIllllIIIIIllIIIlIIllllIIIIlIIlIllllll(var15 + 5, var7);
   }

   private final boolean b(GuiGraphicsExtractor var1, int var2, int var3, float var4, float var5, float var6, float var7) {
      float var9 = var4 - this.IlIIlllIllIIlIlllIlIIlIIlIIIlllIIIllIlIllllllIlllIIIIIIlIlIIIIllIIlllIIlIlIIIIlllllII;
      String[] var8 = IllllIIIlllllIlIIIIlIIlIIllIIllIIIIllllIlIIllIlIlllIlllllllIIIIllllIIIlllllllllIIlIll.x();
      float var10 = var4 + this.IlIIlllIllIIlIlllIlIIlIIlIIIlllIIIllIlIllllllIlllIIIIIIlIlIIIIllIIlllIIlIlIIIIlllllII;
      float var11 = RangesKt.coerceAtLeast(var9, RangesKt.coerceAtMost(var6, var10));
      float var12 = RangesKt.coerceAtLeast(var9, RangesKt.coerceAtMost(var7, var10));
      float var13 = 8.0F;
      float var14 = 8.0F;
      float var15 = RangesKt.coerceAtMost(IllIIIlIIIIllIIlIlIIIlllIIllllIllllllIlIlIlIIlllIlIlIllllIIlIlIIlIIIlIIIIlIIlIIIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.aq(), var13 / 2.0F);
      boolean var16 = var8 == null ? var2 != var4 - this.IlIIlllIllIIlIlllIlIIlIIlIIIlllIIIllIlIllllllIlllIIIIIIlIlIIIIllIIlllIIlIlIIIIlllllII - 5
         : var2 >= var4 - this.IlIIlllIllIIlIlllIlIIlIIlIIIlllIIIllIlIllllllIlllIIIIIIlIlIIIIllIIlllIIlIlIIIIlllllII - 5 && var3 >= var5 - 6 && var2 < var4 + this.IlIIlllIllIIlIlllIlIIlIIlIIIlllIIIllIlIllllllIlllIIIIIIlIlIIIIllIIlllIIlIlIIIIlllllII + 5 && var3 < var5 + var13 + 12;
      boolean var17 = var16 && (var8 == null || this.a(var2, (int)var6, (int)var7));
      boolean var18 = var16 && (var8 == null || !var17);
      float var19;
      if (var8 != null && this.lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI) {
         float var22 = RangesKt.coerceIn((float)(System.currentTimeMillis() - this.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI) / 150.0F, 0.0F, 1.0F);
         float var23 = var22 * var22 * (3.0F - 2.0F * var22);
         var19 = var14 * (1.0F + var23 * 0.3F);
      } else {
         var19 = (var8 == null ? this.lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI : var17) ? var14 * 1.15F : var14;
      }
      float var20;
      if (var8 != null && this.IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII) {
         float var23 = RangesKt.coerceIn((float)(System.currentTimeMillis() - this.IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll) / 150.0F, 0.0F, 1.0F);
         float var24 = var23 * var23 * (3.0F - 2.0F * var23);
         var20 = var14 * (1.0F + var24 * 0.3F);
      } else {
         var20 = (var8 == null ? this.IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII : var18) ? var14 * 1.15F : var14;
      }

      me.octo.client.utils.lllIIlIllIIIIIlIIIIlIllllllIIllIlIlIIlllllIIlIIlIIIIlIIllIIIlIlIIIllllIIIIlIlIIIIlIIl.a(var9, var5 + 1.0F, this.lIlIIllIIIIIIIIlIllIllIllIIIlIlllIlIlIllIlIIlllIllIIIllllllIlIlIIlIIIllIIIlIIlIIIIlll, var13, new me.octo.client.utils.llIIIIlIIIllIIllIllIIllIlIIlIlIlllIlllIlIlIlIIlIlIIIIllllllIllIIIIlIllIllIIIlIIlIllll(0, 0, 0, 30), var15);
      me.octo.client.utils.lllIIlIllIIIIIlIIIIlIllllllIIllIlIlIIlllllIIlIIlIIIIlIIllIIIlIlIIIllllIIIIlIlIIIIlIIl.a(var9, var5, this.lIlIIllIIIIIIIIlIllIllIllIIIlIlllIlIlIllIlIIlllIllIIIllllllIlIlIIlIIIllIIIlIIlIIIIlll, var13, IllIIIlIIIIllIIlIlIIIlllIIllllIllllllIlIlIlIIlllIlIlIllllIIlIlIIlIIIlIIIIlIIlIIIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.l(), var15);
      me.octo.client.utils.lllIIlIllIIIIIlIIIIlIllllllIIllIlIlIIlllllIIlIIlIIIIlIIllIIIlIlIIIllllIIIIlIlIIIIlIIl.a(var9, var5, this.lIlIIllIIIIIIIIlIllIllIllIIIlIlllIlIlIllIlIIlllIllIIIllllllIlIlIIlIIIllIIIlIIlIIIIlll, var13, 1.0F, IllIIIlIIIIllIIlIlIIIlllIIllllIllllllIlIlIlIIlllIlIlIllllIIlIlIIlIIIlIIIIlIIlIIIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.m(), var15);
      boolean var21 = this.lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI || var8 != null && (this.IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII || var17 || var18);
      if (var8 != null && var12 > var11) {
         float var22 = var12 - var11;
         me.octo.client.utils.lllIIlIllIIIIIlIIIIlIllllllIIllIlIlIIlllllIIlIIlIIIIlIIllIIIlIlIIIllllIIIIlIlIIIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.a(var11, var5, var22, var13, IllIIIlIIIIllIIlIlIIIlllIIllllIllllllIlIlIlIIlllIlIlIllllIIlIlIIlIIIlIIIIlIIlIIIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.n(), IllIIIlIIIIllIIlIlIIIlllIIllllIllllllIlIlIlIIlllIlIlIllllIIlIlIIlIIIlIIIIlIIlIIIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.o(), me.octo.client.utils.IIlllIlIIIlllllllIIlllllIIIlIIllIIlllIlllllIIlIllllIIlllIIllllIIlIlIllllIllIlllllIlll.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl, var15);
         me.octo.client.utils.lllIIlIllIIIIIlIIIIlIllllllIIllIlIlIIlllllIIlIIlIIIIlIIllIIIlIlIIIllllIIIIlIlIIIIlIIl.a(var11 + 1.0F, var5 + 1.0F, var22 - 2.0F, var13 - 2.0F, 1.0F,
            new me.octo.client.utils.llIIIIlIIIllIIllIllIIllIlIIlIlIlllIlllIlIlIlIIlIlIIIIllllllIllIIIIlIllIllIIIlIIlIllll(255, 255, 255, 40), var15 - 1.0F);
      }
      if (var8 == null || this.lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI || var17) {
         int var22 = RangesKt.coerceIn((int)((var8 == null ? var12 != var11 : this.lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI) ? 95.0F : 70.0F), 0, 255);
         me.octo.client.utils.lllIIlIllIIIIIlIIIIlIllllllIIllIlIlIIlllllIIlIIlIIIIlIIllIIIlIlIIIllllIIIIlIlIIIIlIIl.a(var11, var5 + var13 / 2.0F, var19 * 1.45F, IllIIIlIIIIllIIlIlIIIlllIIllllIllllllIlIlIlIIlllIlIlIllllIIlIlIIlIIIlIIIIlIIlIIIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.ah().a(var22));
      }
      if (var8 == null || this.IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII || var18) {
         int var22 = RangesKt.coerceIn((int)(this.IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII ? 95.0F : 70.0F), 0, 255);
         me.octo.client.utils.lllIIlIllIIIIIlIIIIlIllllllIIllIlIlIIlllllIIlIIlIIIIlIIllIIIlIlIIIllllIIIIlIlIIIIlIIl.a(var12, var5 + var13 / 2.0F, var20 * 1.45F, IllIIIlIIIIllIIlIlIIIlllIIllllIllllllIlIlIlIIlllIlIlIllllIIlIlIIlIIIlIIIIlIIlIIIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.ah().a(var22));
      }
      IllIIIlIIIIllIIlIlIIIlllIIllllIllllllIlIlIlIIlllIlIlIllllIIlIlIIlIIIlIIIIlIIlIIIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.a(var11, var5 + var13 / 2.0F, var19, IllIIIlIIIIllIIlIlIIIlllIIllllIllllllIlIlIlIIlllIlIlIllllIIlIlIIlIIIlIIIIlIIlIIIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.k());
      IllIIIlIIIIllIIlIlIIIlllIIllllIllllllIlIlIlIIlllIlIlIllllIIlIlIIlIIIlIIIIlIIlIIIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.a(var12, var5 + var13 / 2.0F, var20, IllIIIlIIIIllIIlIlIIIlllIIllllIllllllIlIlIlIIlllIlIlIllllIIlIlIIlIIIlIIIIlIIlIIIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.k());
      me.octo.client.utils.lIIIIIllIIIlIIlIllIlIllllIlIlIIIllIlllllIlIllIIllllIIlIllIIIlllIIIllIIlIlIlIlIIIIIlIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.a("drmminrip:" + this.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.Z(), var11, var5 + var13 / 2.0F, var19 * 2.4F);
      me.octo.client.utils.lIIIIIllIIIlIIlIllIlIllllIlIlIIIllIlllllIlIllIIllllIIlIllIIIlllIIIllIIlIlIlIlIIIIIlIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.a("drmmaxrip:" + this.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.Z(), var12, var5 + var13 / 2.0F, var20 * 2.4F);
      return var16;
   }

   private final boolean a(int var1, int var2, int var3) {
      String[] var4 = IllllIIIlllllIlIIIIlIIlIIllIIllIIIIllllIlIIllIlIlllIlllllllIIIIllllIIIlllllllllIIlIll.x();
      int var5 = Math.abs(var1 - var2);
      return var4 == null ? (var5 & 1) != 0 : var5 < Math.abs(var1 - var3);
   }

   @NotNull
   @Override
   public IlllllIIllIlIIIlIlIIIIllIIlllIIIlIllIlIIIlIIIlIIIIlllIlllIlIlIllIIlIIlIlIIIlIIIllIlll c() {
      return this.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl;
   }

   @Override
   public void e() {
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static {
      char[] var20 = null; // PX-FIX
      String[] var5 = new String[5];
      int var3 = 0;
      String var2 = "2æ\u0095\u000eæo\u000e\u0018ûÛ[\n\u0014\u0015\u0097\u009dÙ\u001c92N6\nT UÌYo\u008a$á ";
      int var4 = "2æ\u0095\u000eæo\u000e\u0018ûÛ[\n\u0014\u0015\u0097\u009dÙ\u001c92N6\nT UÌYo\u008a$á ".length();
      char var1 = 11;
      int var8 = -1;

      label52:
while (true) {
         byte var10000 = 13;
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
                     case 0 -> 76;
                     case 1 -> 83;
                     case 2 -> 127;
                     case 3 -> 95;
                     case 4 -> 25;
                     case 5 -> 31;
                     default -> 24;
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
                     e = new String[5];
                     break label52;
                  }

                  var1 = var2.charAt(var8);
                  break;
               default:
                  var5[var3++] = var29;
                  if ((var8 += var1) < var4) {
                     var1 = var2.charAt(var8);
                     continue label52;
                  }

                  var2 = "£v^óÅkå\u0085ùa\u0007ilë\\A²i";
                  var4 = "£v^óÅkå\u0085ùa\u0007ilë\\A²i".length();
                  var1 = '\n';
                  var8 = -1;
            }

            var10000 = 26;
            var10001 = var2.substring(++var8, var8 + var1);
            var10002 = 0;
         }
      }
   }

   private static String a(int var0, int var1) {
      int var2 = (var0 ^ -1535) & 65535;
      if (e[var2] == null) {
         char[] var3 = d[var2].toCharArray();

         short var4 = switch (var3[0] & 0xFF) {
            case 0 -> 59;
            case 1 -> 90;
            case 2 -> 33;
            case 3 -> 245;
            case 4 -> 184;
            case 5 -> 196;
            case 6 -> 43;
            case 7 -> 242;
            case 8 -> 85;
            case 9 -> 214;
            case 10 -> 197;
            case 11 -> 154;
            case 12 -> 255;
            case 13 -> 188;
            case 14 -> 178;
            case 15 -> 46;
            case 16 -> 198;
            case 17 -> 15;
            case 18 -> 150;
            case 19 -> 157;
            case 20 -> 221;
            case 21 -> 235;
            case 22 -> 181;
            case 23 -> 176;
            case 24 -> 96;
            case 25 -> 29;
            case 26 -> 161;
            case 27 -> 210;
            case 28 -> 44;
            case 29 -> 77;
            case 30 -> 27;
            case 31 -> 47;
            case 32 -> 236;
            case 33 -> 130;
            case 34 -> 143;
            case 35 -> 190;
            case 36 -> 99;
            case 37 -> 105;
            case 38 -> 205;
            case 39 -> 103;
            case 40 -> 34;
            case 41 -> 23;
            case 42 -> 201;
            case 43 -> 251;
            case 44 -> 10;
            case 45 -> 204;
            case 46 -> 64;
            case 47 -> 162;
            case 48 -> 70;
            case 49 -> 170;
            case 50 -> 174;
            case 51 -> 207;
            case 52 -> 232;
            case 53 -> 32;
            case 54 -> 36;
            case 55 -> 53;
            case 56 -> 81;
            case 57 -> 125;
            case 58 -> 158;
            case 59 -> 239;
            case 60 -> 38;
            case 61 -> 76;
            case 62 -> 177;
            case 63 -> 25;
            case 64 -> 92;
            case 65 -> 156;
            case 66 -> 67;
            case 67 -> 50;
            case 68 -> 69;
            case 69 -> 179;
            case 70 -> 6;
            case 71 -> 117;
            case 72 -> 60;
            case 73 -> 238;
            case 74 -> 135;
            case 75 -> 58;
            case 76 -> 22;
            case 77 -> 19;
            case 78 -> 240;
            case 79 -> 26;
            case 80 -> 219;
            case 81 -> 217;
            case 82 -> 75;
            case 83 -> 79;
            case 84 -> 51;
            case 85 -> 129;
            case 86 -> 165;
            case 87 -> 173;
            case 88 -> 192;
            case 89 -> 139;
            case 90 -> 121;
            case 91 -> 233;
            case 92 -> 141;
            case 93 -> 183;
            case 94 -> 18;
            case 95 -> 108;
            case 96 -> 252;
            case 97 -> 194;
            case 98 -> 123;
            case 99 -> 62;
            case 100 -> 21;
            case 101 -> 199;
            case 102 -> 247;
            case 103 -> 163;
            case 104 -> 5;
            case 105 -> 180;
            case 106 -> 195;
            case 107 -> 151;
            case 108 -> 30;
            case 109 -> 160;
            case 110 -> 83;
            case 111 -> 13;
            case 112 -> 1;
            case 113 -> 54;
            case 114 -> 246;
            case 115 -> 39;
            case 116 -> 11;
            case 117 -> 254;
            case 118 -> 220;
            case 119 -> 185;
            case 120 -> 102;
            case 121 -> 146;
            case 122 -> 107;
            case 123 -> 110;
            case 124 -> 134;
            case 125 -> 124;
            case 126 -> 112;
            case 127 -> 4;
            case 128 -> 114;
            case 129 -> 230;
            case 130 -> 71;
            case 131 -> 8;
            case 132 -> 3;
            case 133 -> 228;
            case 134 -> 73;
            case 135 -> 74;
            case 136 -> 140;
            case 137 -> 171;
            case 138 -> 152;
            case 139 -> 72;
            case 140 -> 35;
            case 141 -> 187;
            case 142 -> 100;
            case 143 -> 224;
            case 144 -> 212;
            case 145 -> 17;
            case 146 -> 229;
            case 147 -> 42;
            case 148 -> 159;
            case 149 -> 227;
            case 150 -> 169;
            case 151 -> 144;
            case 152 -> 16;
            case 153 -> 95;
            case 154 -> 88;
            case 155 -> 109;
            case 156 -> 202;
            case 157 -> 249;
            case 158 -> 31;
            case 159 -> 231;
            case 160 -> 120;
            case 161 -> 241;
            case 162 -> 7;
            case 163 -> 206;
            case 164 -> 94;
            case 165 -> 40;
            case 166 -> 111;
            case 167 -> 2;
            case 168 -> 145;
            case 169 -> 45;
            case 170 -> 106;
            case 171 -> 55;
            case 172 -> 218;
            case 173 -> 182;
            case 174 -> 122;
            case 175 -> 93;
            case 176 -> 126;
            case 177 -> 136;
            case 178 -> 149;
            case 179 -> 193;
            case 180 -> 98;
            case 181 -> 65;
            case 182 -> 142;
            case 183 -> 82;
            case 184 -> 127;
            case 185 -> 63;
            case 186 -> 9;
            case 187 -> 61;
            case 188 -> 213;
            case 189 -> 97;
            case 190 -> 84;
            case 191 -> 225;
            case 192 -> 250;
            case 193 -> 186;
            case 194 -> 66;
            case 195 -> 24;
            case 196 -> 147;
            case 197 -> 200;
            case 198 -> 89;
            case 199 -> 113;
            case 200 -> 191;
            case 201 -> 148;
            case 202 -> 243;
            case 203 -> 101;
            case 204 -> 119;
            case 205 -> 166;
            case 206 -> 211;
            case 207 -> 137;
            case 208 -> 215;
            case 209 -> 208;
            case 210 -> 138;
            case 211 -> 164;
            case 212 -> 91;
            case 213 -> 87;
            case 214 -> 52;
            case 215 -> 209;
            case 216 -> 253;
            case 217 -> 133;
            case 218 -> 0;
            case 219 -> 216;
            case 220 -> 128;
            case 221 -> 153;
            case 222 -> 131;
            case 223 -> 248;
            case 224 -> 48;
            case 225 -> 226;
            case 226 -> 203;
            case 227 -> 168;
            case 228 -> 167;
            case 229 -> 189;
            case 230 -> 78;
            case 231 -> 172;
            case 232 -> 57;
            case 233 -> 116;
            case 234 -> 49;
            case 235 -> 175;
            case 236 -> 12;
            case 237 -> 104;
            case 238 -> 56;
            case 239 -> 80;
            case 240 -> 132;
            case 241 -> 234;
            case 242 -> 155;
            case 243 -> 222;
            case 244 -> 223;
            case 245 -> 68;
            case 246 -> 86;
            case 247 -> 20;
            case 248 -> 237;
            case 249 -> 28;
            case 250 -> 118;
            case 251 -> 37;
            case 252 -> 244;
            case 253 -> 41;
            case 254 -> 14;
            default -> 115;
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
   // --- Phase A SYN2: descriptor-exact synthetics restored from .analysis/me-octo-only.jar bytecode (javap -c -p -s); generator .analysis/agents/SYN2/syn2_gen.py ---
   public float a() {
      return me.octo.client.IlIIIIIlIIlIIIIlIlIIllIlllIlllIllIlIlIllllIIllIIIIllIllIlIlIIIIIIIIIlIlIIlIlIlIlIllIl.super.a();
   }
   public int b() {
      return me.octo.client.IlIIIIIlIIlIIIIlIlIIllIlllIlllIllIlIlIllllIIllIIIIllIllIlIlIIIIIIIIIlIlIIlIlIlIlIllIl.super.b();
   }
   public int a(me.octo.client.llIlllIIIIIlllIIlIllllIIlIllIllIIllllIIllllllIIIllIIlIIllIllIIlIlllllllIIIlIlIIIlIlll var0) {
      return me.octo.client.IlIIIIIlIIlIIIIlIlIIllIlllIlllIllIlIlIllllIIllIIIIllIllIlIlIIIIIIIIIlIlIIlIlIlIlIllIl.super.a(var0);
   }
   public boolean a(net.minecraft.client.gui.GuiGraphicsExtractor var0, int var1, int var2, int var3, int var4, float var5) {
      return me.octo.client.IlIIIIIlIIlIIIIlIlIIllIlllIlllIllIlIlIllllIIllIIIIllIllIlIlIIIIIIIIIlIlIIlIlIlIlIllIl.super.a(var0, var1, var2, var3, var4, var5);
   }
   public boolean b(net.minecraft.client.gui.GuiGraphicsExtractor var0, int var1, int var2, int var3, int var4, float var5) {
      return me.octo.client.IlIIIIIlIIlIIIIlIlIIllIlllIlllIllIlIlIllllIIllIIIIllIllIlIlIIIIIIIIIlIlIIlIlIlIlIllIl.super.b(var0, var1, var2, var3, var4, var5);
   }
   public boolean a(net.minecraft.client.gui.GuiGraphicsExtractor var0, int var1, int var2, float var3, float var4, float var5, float var6) {
      return me.octo.client.IlIIIIIlIIlIIIIlIlIIllIlllIlllIllIlIlIllllIIllIIIIllIllIlIlIIIIIIIIIlIlIIlIlIlIlIllIl.super.a(var0, var1, var2, var3, var4, var5, var6);
   }
   public void a(char var0, int var1) {
      me.octo.client.IlIIIIIlIIlIIIIlIlIIllIlllIlllIllIlIlIllllIIllIIIIllIllIlIlIIIIIIIIIlIlIIlIlIlIlIllIl.super.a(var0, var1);
   }
   public void d() {
      me.octo.client.IlIIIIIlIIlIIIIlIlIIllIlllIlllIllIlIlIllllIIllIIIIllIllIlIlIIIIIIIIIlIlIIlIlIlIlIllIl.super.d();
   }
   public boolean a(int var0, int var1, int var2, int var3, int var4, int var5) {
      return me.octo.client.IlIIIIIlIIlIIIIlIlIIllIlllIlllIllIlIlIllllIIllIIIIllIllIlIlIIIIIIIIIlIlIIlIlIlIlIllIl.super.a(var0, var1, var2, var3, var4, var5);
   }
   public static void a(me.octo.client.IlIIIIlIIllIIllIllIlIllIIlIIlIlIIIllIIlIIIlIlIlllIlIIlllllIllIIIlIIIlIIlIIIlIlllIIllI var0, boolean var1) {
      var0.lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI = var1;
   }
   public static void a(me.octo.client.IlIIIIlIIllIIllIllIlIllIIlIIlIlIIIllIIlIIIlIlIlllIlIIlllllIllIIIlIIIlIIlIIIlIlllIIllI var0, long var1) {
      var0.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI = var1;
   }
   public static me.octo.client.lIIIllIIIllllIIllIlIlIlIllIIlIlllIIlIllIllIIlIlIIlIIIIlIIlIlIIlllIIlIIlIIlllIIlIllllI a(me.octo.client.IlIIIIlIIllIIllIllIlIllIIlIIlIlIIIllIIlIIIlIlIlllIlIIlllllIllIIIlIIIlIIlIIIlIlllIIllI var0) {
      return var0.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl;
   }
   public static void b(me.octo.client.IlIIIIlIIllIIllIllIlIllIIlIIlIlIIIllIIlIIIlIlIlllIlIIlllllIllIIIlIIIlIIlIIIlIlllIIllI var0, boolean var1) {
      var0.IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII = var1;
   }
   public static void b(me.octo.client.IlIIIIlIIllIIllIllIlIllIIlIIlIlIIIllIIlIIIlIlIlllIlIIlllllIllIIIlIIIlIIlIIIlIlllIIllI var0, long var1) {
      var0.IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll = var1;
   }

   public static final class llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll implements me.octo.client.IlIIlIIIlIIlIlIIlllIlllIIIlIlIllIllIIIlIlIllIIlIIIlIIllIlllIIllIIIIlIlIlllIllllllIIII {
       final me.octo.client.IlIIIIlIIllIIllIllIlIllIIlIIlIlIIIllIIlIIIlIlIlllIlIIlllllIllIIIlIIIlIIlIIIlIlllIIllI this$0;
       final int IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl;
       final int lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII;
       private static java.lang.String b;
       llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll(me.octo.client.IlIIIIlIIllIIllIllIlIllIIlIIlIlIIIllIIlIIIlIlIlllIlIIlllllIllIIIlIIIlIIlIIIlIlllIIllI p0, int p1, int p2) {
           this.this$0 = p0;
           this.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl = p1;
           this.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII = p2;
           super();
       }
       public void e() {
           IlIIIIlIIllIIllIllIlIllIIlIIlIlIIIllIIlIIIlIlIlllIlIIlllllIllIIIlIIIlIIlIIIlIlllIIllI.a(this.this$0, true);
           IlIIIIlIIllIIllIllIlIllIIlIIlIlIIIllIIlIIIlIlIlllIlIIlllllIllIIIlIIIlIIlIIIlIlllIIllI.a(this.this$0, System.currentTimeMillis());
           me.octo.client.utils.lIIIIIllIIIlIIlIllIlIllllIlIlIIIllIlllllIlIllIIllllIIlIllIIIlllIIIllIIlIlIlIlIIIIIlIl var1 = me.octo.client.utils.lIIIIIllIIIlIIlIllIlIllllIlIlIIIllIlllllIlIllIIllllIIlIllIIIlllIIIllIIlIlIlIlIIIIIlIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl;
           String var2 = IlIIIIlIIllIIllIllIlIllIIlIIlIlIIIllIIlIIIlIlIlllIlIIlllllIllIIIlIIIlIIlIIIlIlllIIllI.a(this.this$0).Z();
           me.octo.client.utils.lIIIIIllIIIlIIlIllIlIllllIlIlIIIllIlllllIlIllIIllllIIlIllIIIlllIIIllIIlIlIlIlIIIIIlIl.a(var1, b + var2, (float)this.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl, (float)this.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII - 7.0F,
               IllIIIlIIIIllIIlIlIIIlllIIllllIllllllIlIlIlIIlllIlIlIllllIIlIlIIlIIIlIIIIlIIlIIIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.ah().a(160), 28.0F, 0L, 32, null);
       }
       public void a(char p0, int p1) {
       }
       public void d() {
           IlIIlIIIlIIlIlIIlllIlllIIIlIlIllIllIIIlIlIllIIlIIIlIIllIlllIIllIIIIlIlIlllIllllllIIII.super.d();
       }
       public boolean a(int p0, int p1, int p2, int p3, int p4, int p5) {
           return IlIIlIIIlIIlIlIIlllIlllIIIlIlIllIllIIIlIlIllIIlIIIlIIllIlllIIllIIIIlIlIlllIllllllIIII.super.a(p0, p1, p2, p3, p4, p5);
       }
                        static {
                           pxClinit: {
                           char[] var10003 = "\"#\r_Ez2/!Z".toCharArray();
                           int var10004 = var10003.length;
                           int var0 = 0;
                           byte var6x = 115;
                           char[] var10002x = var10003;
                           int var1x = var10004;
                           byte var10x;
                           char[] var10005;
                           int var10006;
                           if (var10004 <= 1) {
                              var10005 = var10003;
                              var10x = 115;
                              var10006 = var0;
                           } else {
                              var6x = 115;
                              var1x = var10004;
                              if (var10004 <= var0) {
                                 String var9x = new String(var10003).intern();
                                 byte var4x = -1;
                                 b = var9x;
                                 break pxClinit;
                              }

                              var10005 = var10003;
                              var10x = 115;
                              var10006 = var0;
                           }

                           while (true) {
                              var10005[var10006] = (char)(var10005[var10006] ^ var10x ^ switch (var0 % 7) {
                                 case 0 -> 53;
                                 case 1 -> 34;
                                 case 2 -> 19;
                                 case 3 -> 65;
                                 case 4 -> 95;
                                 case 5 -> 103;
                                 default -> 51;
                              });
                              var0++;
                              if (var6x == 0) {
                                 var10006 = var6x;
                                 var10005 = var10002x;
                                 var10x = var6x;
                              } else {
                                 if (var1x <= var0) {
                                    String var8x = new String(var10002x).intern();
                                    byte var3x = -1;
                                    b = var8x;
                                    break pxClinit;
                                 }

                                 var10005 = var10002x;
                                 var10x = var6x;
                                 var10006 = var0;
                              }
                           }
                           }
                        }
   }

   public static final class IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI implements me.octo.client.IlIIlIIIlIIlIlIIlllIlllIIIlIlIllIllIIIlIlIllIIlIIIlIIllIlllIIllIIIIlIlIlllIllllllIIII {
       final me.octo.client.IlIIIIlIIllIIllIllIlIllIIlIIlIlIIIllIIlIIIlIlIlllIlIIlllllIllIIIlIIIlIIlIIIlIlllIIllI this$0;
       final int IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl;
       final int lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII;
       private static java.lang.String b;
       IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI(me.octo.client.IlIIIIlIIllIIllIllIlIllIIlIIlIlIIIllIIlIIIlIlIlllIlIIlllllIllIIIlIIIlIIlIIIlIlllIIllI p0, int p1, int p2) {
           this.this$0 = p0;
           this.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl = p1;
           this.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII = p2;
           super();
       }
       public void e() {
           IlIIIIlIIllIIllIllIlIllIIlIIlIlIIIllIIlIIIlIlIlllIlIIlllllIllIIIlIIIlIIlIIIlIlllIIllI.b(this.this$0, true);
           IlIIIIlIIllIIllIllIlIllIIlIIlIlIIIllIIlIIIlIlIlllIlIIlllllIllIIIlIIIlIIlIIIlIlllIIllI.b(this.this$0, System.currentTimeMillis());
           me.octo.client.utils.lIIIIIllIIIlIIlIllIlIllllIlIlIIIllIlllllIlIllIIllllIIlIllIIIlllIIIllIIlIlIlIlIIIIIlIl var1 = me.octo.client.utils.lIIIIIllIIIlIIlIllIlIllllIlIlIIIllIlllllIlIllIIllllIIlIllIIIlllIIIllIIlIlIlIlIIIIIlIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl;
           String var2 = IlIIIIlIIllIIllIllIlIllIIlIIlIlIIIllIIlIIIlIlIlllIlIIlllllIllIIIlIIIlIIlIIIlIlllIIllI.a(this.this$0).Z();
           me.octo.client.utils.lIIIIIllIIIlIIlIllIlIllllIlIlIIIllIlllllIlIllIIllllIIlIllIIIlllIIIllIIlIlIlIlIIIIIlIl.a(var1, b + var2, (float)this.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl, (float)this.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII - 7.0F,
               IllIIIlIIIIllIIlIlIIIlllIIllllIllllllIlIlIlIIlllIlIlIllllIIlIlIIlIIIlIIIIlIIlIIIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.ah().a(160), 28.0F, 0L, 32, null);
       }
       public void a(char p0, int p1) {
       }
       public void d() {
           IlIIlIIIlIIlIlIIlllIlllIIIlIlIllIllIIIlIlIllIIlIIIlIIllIlllIIllIIIIlIlIlllIllllllIIII.super.d();
       }
       public boolean a(int p0, int p1, int p2, int p3, int p4, int p5) {
           return IlIIlIIIlIIlIlIIlllIlllIIIlIlIllIllIIIlIlIllIIlIIIlIIllIlllIIllIIIIlIlIlllIllllllIIII.super.a(p0, p1, p2, p3, p4, p5);
       }
               static {
                  pxClinit: {
                  char[] var10003 = "ApPG\t=lLr\u0007".toCharArray();
                  int var10004 = var10003.length;
                  int var0 = 0;
                  byte var6 = 15;
                  char[] var10002 = var10003;
                  int var1 = var10004;
                  byte var10;
                  char[] var10005;
                  int var10006;
                  if (var10004 <= 1) {
                     var10005 = var10003;
                     var10 = 15;
                     var10006 = var0;
                  } else {
                     var6 = 15;
                     var1 = var10004;
                     if (var10004 <= var0) {
                        String var9 = new String(var10003).intern();
                        byte var4x = -1;
                        b = var9;
                        break pxClinit;
                     }

                     var10005 = var10003;
                     var10 = 15;
                     var10006 = var0;
                  }

                  while (true) {
                     var10005[var10006] = (char)(var10005[var10006] ^ var10 ^ switch (var0 % 7) {
                        case 0 -> 42;
                        case 1 -> 13;
                        case 2 -> 50;
                        case 3 -> 37;
                        case 4 -> 103;
                        case 5 -> 74;
                        default -> 17;
                     });
                     var0++;
                     if (var6 == 0) {
                        var10006 = var6;
                        var10005 = var10002;
                        var10 = var6;
                     } else {
                        if (var1 <= var0) {
                           String var8 = new String(var10002).intern();
                           byte var3 = -1;
                           b = var8;
                           break pxClinit;
                        }

                        var10005 = var10002;
                        var10 = var6;
                        var10006 = var0;
                     }
                  }
                  }
               }
   }
}
