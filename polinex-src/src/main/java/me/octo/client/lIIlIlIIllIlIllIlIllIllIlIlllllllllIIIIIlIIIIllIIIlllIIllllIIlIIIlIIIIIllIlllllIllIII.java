package me.octo.client;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import me.octo.client.utils.llIIIIlIIIllIIllIllIIllIlIIlIlIlllIlllIlIlIlIIlIlIIIIllllllIllIIIIlIllIllIIIlIIlIllll;
import me.octo.client.utils.lIIIIlIIllIIlIlIIlIllIIllIIIlIllIIllIIIlIlIllIlIlIIlIlIIlIIlIIlIlIlIllllIIIllIIlIIIll;
import me.octo.client.utils.lllIIlIllIIIIIlIIIIlIllllllIIllIlIlIIlllllIIlIIlIIIIlIIllIIIlIlIIIllllIIIIlIlIIIIlIIl;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class lIIlIlIIllIlIllIlIllIllIlIlllllllllIIIIIlIIIIllIIIlllIIllllIIlIIIlIIIIIllIlllllIllIII {
   @NotNull
   private final String IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl;
   @NotNull
   private final String lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII;
   @NotNull
   private final String IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl;
   @Nullable
   private final String lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI;
   @NotNull
   private final Function1<String, Unit> IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII;
   @Nullable
   private final Function0<Unit> IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI;
   @NotNull
   private final Function0<Unit> IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll;
   @NotNull
   private final StringBuilder lIlIIllIIIIIIIIlIllIllIllIIIlIlllIlIlIllIlIIlllIllIIIllllllIlIlIIlIIIllIIIlIIlIIIIlll;
   @NotNull
   private final lIIIIlllIllIlIlIlllIlllIlIlllIlIIlIlIIllIlllIllllIIllllIIIlIIlIllllIIIlIIIlIlIlIlIlII IlIIlllIllIIlIlllIlIIlIIlIIIlllIIIllIlIllllllIlllIIIIIIlIlIIIIllIIlllIIlIlIIIIlllllII;
   private boolean llIllIllIllllllIllIlIIIlIllIIlIlIllIllIllIIIllIIlIlIIIllllllllIllIlllllIlIIlIlIlllllI;
   private boolean lIIIIIIlllIlllllIlllIllIIIlIlllIllIlIllIIIlllIlIllIlIllllllIIlIIlIlllIIIlIIIlIIlIlIIl;
   private boolean lllIlIIIIIllIIIIlllIlllIIIlllIllllIIIlIIlIlIIlllIIIIIlIllIlIlIlllIlIIlllIIlIlIIlllIlI;
   private boolean lIIlIlIlIllIlIIIlllIllllIllIIlllllIlIlIIlIIlIIlIIlllIlllIIllIIlllIIIIIlIIIIIlIlllllIl;
   @NotNull
   private final llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll lIlIIIlIlIllllIlIIllIIllIIIIllllIIlIIlllIlIIIlIIlIIIlllIlIllIIlIllllIIIlIlIllIIllIlll;
   private static String[] a;
   private static String[] b;

   public lIIlIlIIllIlIllIlIllIllIlIlllllllllIIIIIlIIIIllIIIlllIIllllIIlIIIlIIIIIllIlllllIllIII(
      @NotNull String var1,
      @NotNull String var2,
      @NotNull String var3,
      @NotNull String var4,
      @Nullable String var5,
      @NotNull Function1<? super String, Unit> var6,
      @Nullable Function0<Unit> var7,
      @NotNull Function0<Unit> var8
   ) {
      short var10001 = 31080;
      short var10002 = -32621;
      Intrinsics.checkNotNullParameter(var1, "title");
      var10001 = 31072;
      var10002 = -21631;
      Intrinsics.checkNotNullParameter(var2, "subtitle");
      var10001 = 31086;
      var10002 = -7640;
      Intrinsics.checkNotNullParameter(var3, "initial");
      var10001 = 31084;
      var10002 = -24793;
      Intrinsics.checkNotNullParameter(var4, "confirmLabel");
      var10001 = 31077;
      var10002 = 16247;
      Intrinsics.checkNotNullParameter(var6, "onConfirm");
      var10001 = 31076;
      var10002 = -598;
      Intrinsics.checkNotNullParameter(var8, "onClose");
      super();
      this.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl = var1;
      this.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII = var2;
      this.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl = var4;
      this.lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI = var5;
      this.IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII = ((Function1<String,Unit>)(Object)(var6));
      this.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI = var7;
      this.IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll = var8;
      this.lIlIIllIIIIIIIIlIllIllIllIIIlIlllIlIlIllIlIIlllIllIIIllllllIlIlIIlIIIllIIIlIIlIIIIlll = new StringBuilder(var3);
      this.IlIIlllIllIIlIlllIlIIlIIlIIIlllIIIllIlIllllllIlllIIIIIIlIlIIIIllIIlllIIlIlIIIIlllllII = new lIIIIlllIllIlIlIlllIlllIlIlllIlIIlIlIIllIlllIllllIIllllIIIlIIlIllllIIIlIIIlIlIlIlIlII();
      this.lIlIIIlIlIllllIlIIllIIllIIIIllllIIlIIlllIlIIIlIIlIIIlllIlIllIIlIllllIIIlIlIllIIllIlll = new llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll();
   }

   @NotNull
   public final String a() {
      return this.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl;
   }

   @NotNull
   public final String b() {
      return this.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII;
   }

   @NotNull
   public final String c() {
      return this.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl;
   }

   @Nullable
   public final String d() {
      return this.lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI;
   }

   @NotNull
   public final Function1<String, Unit> e() {
      return this.IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII;
   }

   @Nullable
   public final Function0<Unit> f() {
      return this.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI;
   }

   @NotNull
   public final Function0<Unit> g() {
      return this.IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll;
   }

   @Nullable
   public final IlIIlIIIlIIlIlIIlllIlllIIIlIlIllIllIIIlIlIllIIlIIIlIIllIlllIIllIIIIlIlIlllIllllllIIII a(float x, float y, float width, float height, int mouseX, int mouseY, float alpha) {
      var guard = IIIlIIIIlIlllIlIlIllIlIlIlIIIIIlIlIIlIIlllllIlIllIlIIllIIllIIIIllIIlIIIIllIlIIIIlIIll.i();
      lllIIlIllIIIIIlIIIIlIllllllIIllIlIlIIlllllIIlIIlIIIIlIIllIIIlIlIIIllllIIIIlIlIIIIlIIl.a(x, y, width, height, IllIIIlIIIIllIIlIlIIIlllIIllllIllllllIlIlIlIIlllIlIlIllllIIlIlIIlIIIlIIIIlIIlIIIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.e().a(0.75F * alpha), 0.0F);
      float w = 480.0F;
      float h = 196.0F;
      float left = x + (width - w) / 2.0F;
      float top = y + (height - h) / 2.0F - 20.0F;
      lllIIlIllIIIIIlIIIIlIllllllIIllIlIlIIlllllIIlIIlIIIIlIIllIIIlIlIIIllllIIIIlIlIIIIlIIl.a(left, top, w, h, IllIIIlIIIIllIIlIlIIIlllIIllllIllllllIlIlIlIIlllIlIlIllllIIlIlIIlIIIlIIIIlIIlIIIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.e(), 14.0F);
      lllIIlIllIIIIIlIIIIlIllllllIIllIlIlIIlllllIIlIIlIIIIlIIllIIIlIlIIIllllIIIIlIlIIIIlIIl.a(left, top, w, h, 1.0F, IllIIIlIIIIllIIlIlIIIlllIIllllIllllllIlIlIlIIlllIlIlIllllIIlIlIIlIIIlIIIIlIIlIIIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.y().a(0.6F), 14.0F);
      float padding = 22.0F;
      lIIIIlIIllIIlIlIIlIllIIllIIIlIllIIllIIIlIlIllIlIlIIlIlIIlIIlIIlIlIlIllllIIIllIIlIIIll.b(lIIIIlIIllIIlIlIIlIllIIllIIIlIllIIllIIIlIlIllIlIlIIlIlIIlIIlIIlIlIlIllllIIIllIIlIIIll.lIIIIIIlllIlllllIlllIllIIIlIlllIllIlIllIIIlllIlIllIlIllllllIIlIIlIlllIIIlIIIlIIlIlIIl, this.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl, left + padding, top + 18.0F, IllIIIlIIIIllIIlIlIIIlllIIllllIllllllIlIlIlIIlllIlIlIllllIIlIlIIlIIIlIIIIlIIlIIIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.a(), false, 16, null);
      lIIIIlIIllIIlIlIIlIllIIllIIIlIllIIllIIIlIlIllIlIlIIlIlIIlIIlIIlIlIlIllllIIIllIIlIIIll.b(lIIIIlIIllIIlIlIIlIllIIllIIIlIllIIllIIIlIlIllIlIlIIlIlIIlIIlIIlIlIlIllllIIIllIIlIIIll.IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll, this.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII, left + padding, top + 40.0F, IllIIIlIIIIllIIlIlIIIlllIIllllIllllllIlIlIlIIlllIlIlIllllIIlIlIIlIIIlIIIIlIIlIIIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.c(), false, 16, null);

      float closeSize = 24.0F;
      float closeX = left + w - padding - closeSize;
      float closeY = top + 16.0F;
      this.llIllIllIllllllIllIlIIIlIllIIlIlIllIllIllIIIllIIlIlIIIllllllllIllIlllllIlIIlIlIlllllI = guard == null ? mouseX != closeX
         : mouseX >= closeX && mouseX <= closeX + closeSize && mouseY >= closeY && mouseY <= closeY + closeSize;
      lllIIlIllIIIIIlIIIIlIllllllIIllIlIlIIlllllIIlIIlIIIIlIIllIIIlIlIIIllllIIIIlIlIIIIlIIl.a(closeX, closeY, closeSize, closeSize, this.llIllIllIllllllIllIlIIIlIllIIlIlIllIllIllIIIllIIlIlIIIllllllllIllIlllllIlIIlIlIlllllI ? IllIIIlIIIIllIIlIlIIIlllIIllllIllllllIlIlIlIIlllIlIlIllllIIlIlIIlIIIlIIIIlIIlIIIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.g() : IllIIIlIIIIllIIlIlIIIlllIIllllIllllllIlIlIlIIlllIlIlIllllIIlIlIIlIIIlIIIIlIIlIIIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.j(), 6.0F);
      lllIIlIllIIIIIlIIIIlIllllllIIllIlIlIIlllllIIlIIlIIIIlIIllIIIlIlIIIllllIIIIlIlIIIIlIIl.a(closeX, closeY, closeSize, closeSize, 1.0F, IllIIIlIIIIllIIlIlIIIlllIIllllIllllllIlIlIlIIlllIlIlIllllIIlIlIIlIIIlIIIIlIIlIIIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.y().a(0.5F), 6.0F);
      lllIIlIllIIIIIlIIIIlIllllllIIllIlIlIIlllllIIlIIlIIIIlIIllIIIlIlIIIllllIIIIlIlIIIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.b(
         "\n        <svg viewBox=\"0 0 24 24\" fill=\"none\" stroke=\"currentColor\" stroke-width=\"2\">\n            <line x1=\"18\" y1=\"6\" x2=\"6\" y2=\"18\"/>\n            <line x1=\"6\" y1=\"6\" x2=\"18\" y2=\"18\"/>\n        </svg>\n    ",
         closeX + 6.0F, closeY + 6.0F, 12.0F, IllIIIlIIIIllIIlIlIIIlllIIllllIllllllIlIlIlIIlllIlIlIllllIIlIlIIlIIIlIIIIlIIlIIIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.b(), 1.0F
      );
      lllIIlIllIIIIIlIIIIlIllllllIIllIlIlIIlllllIIlIIlIIIIlIIllIIIlIlIIIllllIIIIlIlIIIIlIIl.a(left + padding, top + 68.0F, w - padding * 2.0F, 1.0F, IllIIIlIIIIllIIlIlIIIlllIIllllIllllllIlIlIlIIlllIlIlIllllIIlIlIIlIIIlIIIIlIIlIIIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.y().a(0.4F), 0.5F);
      lIIIIlIIllIIlIlIIlIllIIllIIIlIllIIllIIIlIlIllIlIlIIlIlIIlIIlIIlIlIlIllllIIIllIIlIIIll.b(lIIIIlIIllIIlIlIIlIllIIllIIIlIllIIllIIIlIlIllIlIlIIlIlIIlIIlIIlIlIlIllllIIIllIIlIIIll.IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII, "NAME", left + padding, top + 80.0F, IllIIIlIIIIllIIlIlIIIlllIIllllIllllllIlIlIlIIlllIlIlIllllIIlIlIIlIIIlIIIIlIIlIIIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.c(), false, 16, null);
      float fieldX = left + padding;
      float fieldY = top + 91.0F;
      float fieldWidth = w - padding * 2.0F;
      float fieldHeight = 36.0F;
      lllIIlIllIIIIIlIIIIlIllllllIIllIlIlIIlllllIIlIIlIIIIlIIllIIIlIlIIIllllIIIIlIlIIIIlIIl.a(fieldX, fieldY, fieldWidth, fieldHeight, IllIIIlIIIIllIIlIlIIIlllIIllllIllllllIlIlIlIIlllIlIlIllllIIlIlIIlIIIlIIIIlIIlIIIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.j(), IllIIIlIIIIllIIlIlIIIlllIIllllIllllllIlIlIlIIlllIlIlIllllIIlIlIIlIIIlIIIIlIIlIIIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.aq());
      lllIIlIllIIIIIlIIIIlIllllllIIllIlIlIIlllllIIlIIlIIIIlIIllIIIlIlIIIllllIIIIlIlIIIIlIIl.a(fieldX, fieldY, fieldWidth, fieldHeight, 1.0F, IllIIIlIIIIllIIlIlIIIlllIIllllIllllllIlIlIlIIlllIlIlIllllIIlIlIIlIIIlIIIIlIIlIIIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.ah().a(0.6F), IllIIIlIIIIllIIlIlIIIlllIIllllIllllllIlIlIlIIlllIlIlIllllIIlIlIIlIIIlIIIIlIIlIIIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.aq());
      float textX = fieldX + 14.0F;
      boolean cursor = lIIlllIIIllllIllIlIIlIIIlIIIIlllIlIIlIIIIlllIIIIIlIIlllIIllIlllllllIllIlIlIIlIIlIIlII.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.a();
      boolean empty = this.lIlIIllIIIIIIIIlIllIllIllIIIlIlllIlIlIllIlIIlllIllIIIllllllIlIlIIlIIIllIIIlIIlIIIIlll.length() == 0;
      boolean placeholder = guard == null ? !empty : empty;
      if (placeholder) {
         lIIIIlIIllIIlIlIIlIllIIllIIIlIllIIllIIIlIlIllIlIlIIlIlIIlIIlIIlIlIlIllllIIIllIIlIIIll.d(lIIIIlIIllIIlIlIIlIllIIllIIIlIllIIllIIIlIlIllIlIlIIlIlIIlIIlIIlIlIlIllllIIIllIIlIIIll.IIllllIllllIIIIllIIlIllIIlIllIlIlllIlIlIlIIIllIllIllIllIlIIIlllIlllIlIllllIlIIlIIllll, "my_new_route", textX, fieldY + fieldHeight / 2.0F, IllIIIlIIIIllIIlIlIIIlllIIllllIllllllIlIlIlIIlllIlIlIllllIIlIlIIlIIIlIIIIlIIlIIIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.c().a(0.35F), false, 16, null);
         if (guard != null && cursor) {
            lllIIlIllIIIIIlIIIIlIllllllIIllIlIlIIlllllIIlIIlIIIIlIIllIIIlIlIIIllllIIIIlIlIIIIlIIl.a(textX - 2.0F, fieldY + 9.0F, 1.5F, fieldHeight - 18.0F, IllIIIlIIIIllIIlIlIIIlllIIllllIllllllIlIlIlIIlllIlIlIllllIIlIlIIlIIIlIIIIlIIlIIIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.a(), 0.5F);
            // Offsets 636–645 recheck the same local guard after the caret draw.
            if (guard == null) {
               me.octo.client.utils.lllIlIIllIlIIIIIllllIllIlllllIlIIIIIIlIlIllIIlIIlllIllIlllllIIIIIIlIIIIIlIllllIlllIll.b(new me.octo.client.utils.lllIlIIllIlIIIIIllllIllIlllllIlIIIIIIlIlIllIIlIIlllIllIlllllIIIIIIlIIIIIlIllllIlllIll[4]);
            }
         }
      } else {
         boolean selected = this.IlIIlllIllIIlIlllIlIIlIIlIIIlllIIIllIlIllllllIlllIIIIIIlIlIIIIllIIlllIIlIlIIIIlllllII.a();
         if (guard != null) {
            if (selected) {
               lIIIIlllIllIlIlIlllIlllIlIlllIlIIlIlIIllIlllIllllIIllllIIIlIIlIllllIIIlIIIlIlIlIlIlII.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll selection = lIIIIlllIllIlIlIlllIlllIlIlllIlIIlIlIIllIlllIllllIIllllIIIlIIlIllllIIIlIIIlIlIlIlIlII.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl;
               float selectionY = fieldY + 9.0F;
               lIIIIlIIllIIlIlIIlIllIIllIIIlIllIIllIIIlIlIllIlIlIIlIlIIlIIlIIlIlIlIllllIIIllIIlIIIll font = lIIIIlIIllIIlIlIIlIllIIllIIIlIllIIllIIIlIlIllIlIlIIlIlIIlIIlIIlIlIlIllllIIIllIIlIIIll.IIllllIllllIIIIllIIlIllIIlIllIlIlllIlIlIlIIIllIllIllIllIlIIIlllIlllIlIllllIlIIlIIllll;
               String text = this.lIlIIllIIIIIIIIlIllIllIllIIIlIlllIlIlIllIlIIlllIllIIIllllllIlIlIIlIIIllIIIlIIlIIIIlll.toString();
               Intrinsics.checkNotNullExpressionValue(text, "toString(...)");
               selection.a(textX, selectionY, (float)lIIIIlIIllIIlIlIIlIllIIllIIIlIllIIllIIIlIlIllIlIlIIlIlIIlIIlIIlIlIlIllllIIIllIIlIIIll.a(font, text, false, 2, null), fieldHeight - 18.0F);
            }
            lIIIIlIIllIIlIlIIlIllIIllIIIlIllIIllIIIlIlIllIlIlIIlIlIIlIIlIIlIlIlIllllIIIllIIlIIIll font = lIIIIlIIllIIlIlIIlIllIIllIIIlIllIIllIIIlIlIllIlIlIIlIlIIlIIlIIlIlIlIllllIIIllIIlIIIll.IIllllIllllIIIIllIIlIllIIlIllIlIlllIlIlIlIIIllIllIllIllIlIIIlllIlllIlIllllIlIIlIIllll;
            String text = this.lIlIIllIIIIIIIIlIllIllIllIIIlIlllIlIlIllIlIIlllIllIIIllllllIlIlIIlIIIllIIIlIIlIIIIlll.toString();
            Intrinsics.checkNotNullExpressionValue(text, "toString(...)");
            lIIIIlIIllIIlIlIIlIllIIllIIIlIllIIllIIIlIlIllIlIlIIlIlIIlIIlIIlIlIlIllllIIIllIIlIIIll.d(font, text, textX, fieldY + fieldHeight / 2.0F, IllIIIlIIIIllIIlIlIIIlllIIllllIllllllIlIlIlIIlllIlIlIllllIIlIlIIlIIIlIIIIlIIlIIIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.a(), false, 16, null);
         }
         if (guard == null ? selected : cursor) {
            lIIIIlIIllIIlIlIIlIllIIllIIIlIllIIllIIIlIlIllIlIlIIlIlIIlIIlIIlIlIlIllllIIIllIIlIIIll font = lIIIIlIIllIIlIlIIlIllIIllIIIlIllIIllIIIlIlIllIlIlIIlIlIIlIIlIIlIlIlIllllIIIllIIlIIIll.IIllllIllllIIIIllIIlIllIIlIllIlIlllIlIlIlIIIllIllIllIllIlIIIlllIlllIlIllllIlIIlIIllll;
            String text = this.lIlIIllIIIIIIIIlIllIllIllIIIlIlllIlIlIllIlIIlllIllIIIllllllIlIlIIlIIIllIIIlIIlIIIIlll.toString();
            Intrinsics.checkNotNullExpressionValue(text, "toString(...)");
            float cursorX = textX + (float)lIIIIlIIllIIlIlIIlIllIIllIIIlIllIIllIIIlIlIllIlIlIIlIlIIlIIlIIlIlIlIllllIIIllIIlIIIll.a(font, text, false, 2, null) + 1.0F;
            lllIIlIllIIIIIlIIIIlIllllllIIllIlIlIIlllllIIlIIlIIIIlIIllIIIlIlIIIllllIIIIlIlIIIIlIIl.a(cursorX, fieldY + 9.0F, 1.5F, fieldHeight - 18.0F, IllIIIlIIIIllIIlIlIIIlllIIllllIllllllIlIlIlIIlllIlIlIllllIIlIlIIlIIIlIIIIlIIlIIIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.a(), 0.5F);
         }
      }
      if (guard != null || !placeholder) {
         lIIIIlIIllIIlIlIIlIllIIllIIIlIllIIllIIIlIlIllIlIlIIlIlIIlIIlIIlIlIlIllllIIIllIIlIIIll.b(lIIIIlIIllIIlIlIIlIllIIllIIIlIllIIllIIIlIlIllIlIlIIlIlIIlIIlIIlIlIlIllllIIIllIIlIIIll.IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII, "letters, numbers, _ and - only", fieldX + 2.0F, fieldY + fieldHeight + 6.0F,
            IllIIIlIIIIllIIlIlIIIlllIIllllIllllllIlIlIlIIlllIlIlIllllIIlIlIIlIIIlIIIIlIIlIIIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.c().a(0.55F), false, 16, null);
      }

      float buttonH = 30.0F;
      float buttonY = top + h - 14.0F - buttonH;
      float confirmW = 120.0F;
      float cancelW = 84.0F;
      float otherW = 142.0F;
      float confirmX = left + w - padding - confirmW;
      this.lllIlIIIIIllIIIIlllIlllIIIlllIllllIIIlIIlIlIIlllIIIIIlIllIlIlIlllIlIIlllIIlIlIIlllIlI = guard == null ? mouseX != confirmX
         : mouseX >= confirmX && mouseX <= confirmX + confirmW && mouseY >= buttonY && mouseY <= buttonY + buttonH;
      this.a(confirmX, buttonY, confirmW, buttonH, this.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl, this.lllIlIIIIIllIIIIlllIlllIIIlllIllllIIIlIIlIlIIlllIIIIIlIllIlIlIlllIlIIlllIIlIlIIlllIlI, true);
      float cancelX = confirmX - cancelW - 8.0F;
      this.lIIIIIIlllIlllllIlllIllIIIlIlllIllIlIllIIIlllIlIllIlIllllllIIlIIlIlllIIIlIIIlIIlIlIIl = guard == null ? mouseX != cancelX
         : mouseX >= cancelX && mouseX <= cancelX + cancelW && mouseY >= buttonY && mouseY <= buttonY + buttonH;
      this.a(cancelX, buttonY, cancelW, buttonH, "Cancel", this.lIIIIIIlllIlllllIlllIllIIIlIlllIllIlIllIIIlllIlIllIlIllllllIIlIIlIlllIIIlIIIlIIlIlIIl, false);
      if (guard != null && this.lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI != null) {
         float otherX = left + padding;
         this.lIIlIlIlIllIlIIIlllIllllIllIIlllllIlIlIIlIIlIIlIIlllIlllIIllIIlllIIIIIlIIIIIlIlllllIl = mouseX >= otherX && mouseX <= otherX + otherW && mouseY >= buttonY && mouseY <= buttonY + buttonH;
         this.a(otherX, buttonY, otherW, buttonH, this.lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI, this.lIIlIlIlIllIlIIIlllIllllIllIIlllllIlIlIIlIIlIIlIIlllIlllIIllIIlllIIIIIlIIIIIlIlllllIl, false);
      }
      if (guard == null || this.llIllIllIllllllIllIlIIIlIllIIlIlIllIllIllIIIllIIlIlIIIllllllllIllIlllllIlIIlIlIlllllI || this.lIIIIIIlllIlllllIlllIllIIIlIlllIllIlIllIIIlllIlIllIlIllllllIIlIIlIlllIIIlIIIlIIlIlIIl) {
         return this.a(() -> a(this));
      }
      if (this.lllIlIIIIIllIIIIlllIlllIIIlllIllllIIIlIIlIlIIlllIIIIIlIllIlIlIlllIlIIlllIIlIlIIlllIlI) {
         return this.a(() -> b(this));
      }
      if (this.lIIlIlIlIllIlIIIlllIllllIllIIlllllIlIlIIlIIlIIlIIlllIlllIIllIIlllIIIIIlIIIIIlIlllllIl && this.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI != null) {
         return this.a(() -> c(this));
      }
      return this.lIlIIIlIlIllllIlIIllIIllIIIIllllIIlIIlllIlIIIlIIlIIIlllIlIllIIlIllllIIIlIlIllIIllIlll;
   }

   private final void a(float x, float y, float width, float height, String label, boolean hovered, boolean primary) {
      var guard = IIIlIIIIlIlllIlIlIllIlIlIlIIIIIlIlIIlIIlllllIlIllIlIIllIIllIIIIllIIlIIIIllIlIIIIlIIll.i();
      llIIIIlIIIllIIllIllIIllIlIIlIlIlllIlllIlIlIlIIlIlIIIIllllllIllIIIIlIllIllIIIlIIlIllll fill;
      if (guard != null && primary && hovered) {
         fill = IllIIIlIIIIllIIlIlIIIlllIIllllIllllllIlIlIlIIlllIlIlIllllIIlIlIIlIIIlIIIIlIIlIIIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.g().b(6.0F, 6.0F, 6.0F);
      } else if (guard != null && primary) {
         fill = IllIIIlIIIIllIIlIlIIIlllIIllllIllllllIlIlIlIIlllIlIlIllllIIlIlIIlIIIlIIIIlIIlIIIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.h();
      } else {
         fill = (guard == null ? primary : hovered) ? IllIIIlIIIIllIIlIlIIIlllIIllllIllllllIlIlIlIIlllIlIlIllllIIlIlIIlIIIlIIIIlIIlIIIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.g() : IllIIIlIIIIllIIlIlIIIlllIIllllIllllllIlIlIlIIlllIlIlIllllIIlIlIIlIIIlIIIIlIIlIIIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.j();
      }
      lllIIlIllIIIIIlIIIIlIllllllIIllIlIlIIlllllIIlIIlIIIIlIIllIIIlIlIIIllllIIIIlIlIIIIlIIl.a(x, y, width, height, fill, IllIIIlIIIIllIIlIlIIIlllIIllllIllllllIlIlIlIIlllIlIlIllllIIlIlIIlIIIlIIIIlIIlIIIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.aq());
      boolean highlighted = primary || guard != null && hovered;
      lllIIlIllIIIIIlIIIIlIllllllIIllIlIlIIlllllIIlIIlIIIIlIIllIIIlIlIIIllllIIIIlIlIIIIlIIl.a(x, y, width, height, 1.5F, highlighted ? IllIIIlIIIIllIIlIlIIIlllIIllllIllllllIlIlIlIIlllIlIlIllllIIlIlIIlIIIlIIIIlIIlIIIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.z().a(0.7F) : IllIIIlIIIIllIIlIlIIIlllIIllllIllllllIlIlIlIIlllIlIlIllllIIlIlIIlIIIlIIIIlIIlIIIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.y().a(0.45F), 7.0F);
      lIIIIlIIllIIlIlIIlIllIIllIIIlIllIIllIIIlIlIllIlIlIIlIlIIlIIlIIlIlIlIllllIIIllIIlIIIll.IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll.a(label, x + width / 2.0F, y + height / 2.0F, highlighted ? IllIIIlIIIIllIIlIlIIIlllIIllllIllllllIlIlIlIIlllIlIlIllllIIlIlIIlIIIlIIIIlIIlIIIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.a() : IllIIIlIIIIllIIlIlIIIlllIIllllIllllllIlIlIlIIlllIlIlIllllIIlIlIIlIIIlIIIIlIIlIIIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.b());
   }

   public final boolean a(char character, int key) {
      var guard = IIIlIIIIlIlllIlIlIllIlIlIlIIIIIlIlIIlIIlllllIlIllIlIIllIIllIIIIllIIlIIIIllIlIIIIlIIll.i();
      boolean handled = this.IlIIlllIllIIlIlllIlIIlIIlIIIlllIIIllIlIllllllIlllIIIIIIlIlIIIIllIIlllIIlIlIIIIlllllII.a(key, () -> d(this), () -> e(this));
      if (guard == null) {
         return handled;
      }
      if (handled) {
         return true;
      }
      switch (key) {
         case 256:
            this.IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll.invoke();
            return true;
         case 257:
         case 335:
            String raw = this.lIlIIllIIIIIIIIlIllIllIllIIIlIlllIlIlIllIlIIlllIllIIIllllllIlIlIIlIIIllIIIlIIlIIIIlll.toString();
            Intrinsics.checkNotNullExpressionValue(raw, "toString(...)");
            String text = StringsKt.trim((CharSequence)raw).toString();
            if (text.length() > 0) {
               this.IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII.invoke(text);
               this.IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll.invoke();
            }
            return true;
         case 259:
            if (!this.IlIIlllIllIIlIlllIlIIlIIlIIIlllIIIllIlIllllllIlllIIIIIIlIlIIIIllIIlllIIlIlIIIIlllllII.a(() -> f(this)) && this.lIlIIllIIIIIIIIlIllIllIllIIIlIlllIlIlIllIlIIlllIllIIIllllllIlIlIIlIIIllIIIlIIlIIIIlll.length() > 0) {
               this.lIlIIllIIIIIIIIlIllIllIllIIIlIlllIlIlIllIlIIlllIllIIIllllllIlIlIIlIIIllIIIlIIlIIIIlll.deleteCharAt(this.lIlIIllIIIIIIIIlIllIllIllIIIlIlllIlIlIllIlIIlllIllIIIllllllIlIlIIlIIIllIIIlIIlIIIIlll.length() - 1);
            }
            return true;
         default:
            if (key == 0 && (Character.isLetterOrDigit(character) || character == '_' || character == '-')) {
               this.IlIIlllIllIIlIlllIlIIlIIlIIIlllIIIllIlIllllllIlllIIIIIIlIlIIIIllIIlllIIlIlIIIIlllllII.b(() -> g(this));
               if (this.lIlIIllIIIIIIIIlIllIllIllIIIlIlllIlIlIllIlIIlllIllIIIllllllIlIlIIlIIIllIIIlIIlIIIIlll.length() < 48) {
                  this.lIlIIllIIIIIIIIlIllIllIllIIIlIlllIlIlIllIlIIlllIllIIIllllllIlIlIIlIIIllIIIlIIlIIIIlll.append(character);
               }
            }
            return true;
      }
   }

   private final IlIIlIIIlIIlIlIIlllIlllIIIlIlIllIllIIIlIlIllIIlIIIlIIllIlllIIllIIIIlIlIlllIllllllIIII a(Function0<Unit> action) {
      return new IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI(action);
   }

   private static final Unit a(lIIlIlIIllIlIllIlIllIllIlIlllllllllIIIIIlIIIIllIIIlllIIllllIIlIIIlIIIIIllIlllllIllIII var0) {
      var0.IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll.invoke();
      return Unit.INSTANCE;
   }

   private static final Unit b(lIIlIlIIllIlIllIlIllIllIlIlllllllllIIIIIlIIIIllIIIlllIIllllIIlIIIlIIIIIllIlllllIllIII var0) {
      me.octo.client.utils.lllIlIIllIlIIIIIllllIllIlllllIlIIIIIIlIlIllIIlIIlllIllIlllllIIIIIIlIIIIIlIllllIlllIll[] var10000 = IIIlIIIIlIlllIlIlIllIlIlIlIIIIIlIlIIlIIlllllIlIllIlIIllIIllIIIIllIIlIIIIllIlIIIIlIIll.i();
      String var10001 = var0.lIlIIllIIIIIIIIlIllIllIllIIIlIlllIlIlIllIlIIlllIllIIIllllllIlIlIIlIIIllIIIlIIlIIIIlll.toString();
      short var10003 = 31078;
      short var10004 = 5866;
      Intrinsics.checkNotNullExpressionValue(var10001, "toString(...)");
      String var2 = StringsKt.trim(var10001).toString();
      me.octo.client.utils.lllIlIIllIlIIIIIllllIllIlllllIlIIIIIIlIlIllIIlIIlllIllIlllllIIIIIIlIIIIIlIllllIlllIll[] var1 = var10000;
      int var3 = var2.length();
      if (var1 != null) {
         var3 = var3 > 0 ? 1 : 0;
      }

      if (var3 != 0) {
         var0.IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII.invoke(var2);
         var0.IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll.invoke();
      }

      return Unit.INSTANCE;
   }

   private static final Unit c(lIIlIlIIllIlIllIlIllIllIlIlllllllllIIIIIlIIIIllIIIlllIIllllIIlIIIlIIIIIllIlllllIllIII var0) {
      var0.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.invoke();
      var0.IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll.invoke();
      return Unit.INSTANCE;
   }

   private static final String d(lIIlIlIIllIlIllIlIllIllIlIlllllllllIIIIIlIIIIllIIIlllIIllllIIlIIIlIIIIIllIlllllIllIII var0) {
      String var10000 = var0.lIlIIllIIIIIIIIlIllIllIllIIIlIlllIlIlIllIlIIlllIllIIIllllllIlIlIIlIIIllIIIlIIlIIIIlll.toString();
      short var10002 = 31081;
      short var10003 = 18262;
      Intrinsics.checkNotNullExpressionValue(var10000, "toString(...)");
      return var10000;
   }

   private static final Unit e(lIIlIlIIllIlIllIlIllIllIlIlllllllllIIIIIlIIIIllIIIlllIIllllIIlIIIlIIIIIllIlllllIllIII var0) {
      var0.lIlIIllIIIIIIIIlIllIllIllIIIlIlllIlIlIllIlIIlllIllIIIllllllIlIlIIlIIIllIIIlIIlIIIIlll.setLength(0);
      return Unit.INSTANCE;
   }

   private static final Unit f(lIIlIlIIllIlIllIlIllIllIlIlllllllllIIIIIlIIIIllIIIlllIIllllIIlIIIlIIIIIllIlllllIllIII var0) {
      var0.lIlIIllIIIIIIIIlIllIllIllIIIlIlllIlIlIllIlIIlllIllIIIllllllIlIlIIlIIIllIIIlIIlIIIIlll.setLength(0);
      return Unit.INSTANCE;
   }

   private static final Unit g(lIIlIlIIllIlIllIlIllIllIlIlllllllllIIIIIlIIIIllIIIlllIIllllIIlIIIlIIIIIllIlllllIllIII var0) {
      var0.lIlIIllIIIIIIIIlIllIllIllIIIlIlllIlIlIllIlIIlllIllIIIllllllIlIlIIlIIIllIIIlIIlIIIIlll.setLength(0);
      return Unit.INSTANCE;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static {
      char[] var20 = null; // PX-FIX
      String[] var5 = new String[14];
      int var3 = 0;
      String var2 = "8\u0081Óï`©¸À¡\n'Ó\u0006vò>KÑ\u0086\u0007H\b\u0091íÏªL\f\u0080\u0015:¡FlÃã´\u0080[~\u0005Dq³=9\rßöç\u0013g}#\tø1'3ªÍ3¨¸*ÃÍá8/ª\u0089HÇ\f\u0080ÛxsT\u0014e¸î\b ×\u009cc\u0006/õÎ8Ç\u009a0\u0082\u009b·`\u008e\u0098\u0099ã\u0007®%\tV1\u008atQµ_8\u0013¹\u008e^¼§\u009f6\tàºÐÎ×3x\u0084ÓkH\u0011q\u0005\u001b\\ô¯G:\u0093+\"±Ì¯\u0018æ²ã\u0082ôÉ\u0003f\u0007x\u0011\u0000\u000e\u0090\u009c\u0092\u0003ÜÙ\u0019¡!ê*!\u008di*,ºè+Õ( \u0004Úí o¬xÚz¹ô¿\u0007vó\u007fA; þ\u0095ÐOó¶ÓÈN\u001b6mºe\u001a6A\u0018&\u007f\f¢\u001aU¼Çì*5ß®X\u0085\u008d\u0097rBI¥Ò½½.6Öwå:(ÑH\u0091Æ\u008f\u0089¤Ç\u0015ë\u0004;L\u0018\u009e\u0007\u0011\u009aV§^ê±\té\u009dID¼àÀA&\r\u008aðMÓ2e\u0089\n\u00adQ\u008d?ÿ\u00060QýLÒ-";
      int var4 = "8\u0081Óï`©¸À¡\n'Ó\u0006vò>KÑ\u0086\u0007H\b\u0091íÏªL\f\u0080\u0015:¡FlÃã´\u0080[~\u0005Dq³=9\rßöç\u0013g}#\tø1'3ªÍ3¨¸*ÃÍá8/ª\u0089HÇ\f\u0080ÛxsT\u0014e¸î\b ×\u009cc\u0006/õÎ8Ç\u009a0\u0082\u009b·`\u008e\u0098\u0099ã\u0007®%\tV1\u008atQµ_8\u0013¹\u008e^¼§\u009f6\tàºÐÎ×3x\u0084ÓkH\u0011q\u0005\u001b\\ô¯G:\u0093+\"±Ì¯\u0018æ²ã\u0082ôÉ\u0003f\u0007x\u0011\u0000\u000e\u0090\u009c\u0092\u0003ÜÙ\u0019¡!ê*!\u008di*,ºè+Õ( \u0004Úí o¬xÚz¹ô¿\u0007vó\u007fA; þ\u0095ÐOó¶ÓÈN\u001b6mºe\u001a6A\u0018&\u007f\f¢\u001aU¼Çì*5ß®X\u0085\u008d\u0097rBI¥Ò½½.6Öwå:(ÑH\u0091Æ\u008f\u0089¤Ç\u0015ë\u0004;L\u0018\u009e\u0007\u0011\u009aV§^ê±\té\u009dID¼àÀA&\r\u008aðMÓ2e\u0089\n\u00adQ\u008d?ÿ\u00060QýLÒ-"
         .length();
      char var1 = '\f';
      int var8 = -1;

      label52:
while (true) {
         byte var10000 = 110;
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
                     case 0 -> 42;
                     case 1 -> 23;
                     case 2 -> 83;
                     case 3 -> 122;
                     case 4 -> 25;
                     case 5 -> 96;
                     default -> 29;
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

                  var2 = "A e\u0017¼g¥q\u001e´Â1Yî¨}\u0007\u0002\u0015\u00ad;\u0007Ø¾1õ§\u001fû,7<Wþ¹3g\u008a¦";
                  var4 = "A e\u0017¼g¥q\u001e´Â1Yî¨}\u0007\u0002\u0015\u00ad;\u0007Ø¾1õ§\u001fû,7<Wþ¹3g\u008a¦".length();
                  var1 = '\b';
                  var8 = -1;
            }

            var10000 = 32;
            var10001 = var2.substring(++var8, var8 + var1);
            var10002 = 0;
         }
      }
   }

   private static String a(int var0, int var1) {
      int var2 = (var0 ^ 31084) & 65535;
      if (b[var2] == null) {
         char[] var3 = a[var2].toCharArray();

         short var4 = switch (var3[0] & 0xFF) {
            case 0 -> 31;
            case 1 -> 65;
            case 2 -> 133;
            case 3 -> 168;
            case 4 -> 225;
            case 5 -> 203;
            case 6 -> 43;
            case 7 -> 199;
            case 8 -> 245;
            case 9 -> 144;
            case 10 -> 19;
            case 11 -> 136;
            case 12 -> 195;
            case 13 -> 134;
            case 14 -> 142;
            case 15 -> 227;
            case 16 -> 4;
            case 17 -> 174;
            case 18 -> 162;
            case 19 -> 130;
            case 20 -> 250;
            case 21 -> 213;
            case 22 -> 254;
            case 23 -> 249;
            case 24 -> 97;
            case 25 -> 145;
            case 26 -> 113;
            case 27 -> 204;
            case 28 -> 70;
            case 29 -> 215;
            case 30 -> 173;
            case 31 -> 72;
            case 32 -> 58;
            case 33 -> 63;
            case 34 -> 170;
            case 35 -> 67;
            case 36 -> 1;
            case 37 -> 59;
            case 38 -> 187;
            case 39 -> 68;
            case 40 -> 202;
            case 41 -> 242;
            case 42 -> 129;
            case 43 -> 151;
            case 44 -> 36;
            case 45 -> 193;
            case 46 -> 21;
            case 47 -> 16;
            case 48 -> 28;
            case 49 -> 198;
            case 50 -> 123;
            case 51 -> 158;
            case 52 -> 96;
            case 53 -> 32;
            case 54 -> 210;
            case 55 -> 116;
            case 56 -> 218;
            case 57 -> 17;
            case 58 -> 50;
            case 59 -> 163;
            case 60 -> 11;
            case 61 -> 7;
            case 62 -> 178;
            case 63 -> 205;
            case 64 -> 85;
            case 65 -> 111;
            case 66 -> 91;
            case 67 -> 155;
            case 68 -> 53;
            case 69 -> 86;
            case 70 -> 146;
            case 71 -> 37;
            case 72 -> 209;
            case 73 -> 109;
            case 74 -> 243;
            case 75 -> 73;
            case 76 -> 221;
            case 77 -> 175;
            case 78 -> 41;
            case 79 -> 6;
            case 80 -> 101;
            case 81 -> 22;
            case 82 -> 77;
            case 83 -> 49;
            case 84 -> 161;
            case 85 -> 112;
            case 86 -> 255;
            case 87 -> 230;
            case 88 -> 156;
            case 89 -> 5;
            case 90 -> 166;
            case 91 -> 165;
            case 92 -> 89;
            case 93 -> 247;
            case 94 -> 80;
            case 95 -> 93;
            case 96 -> 100;
            case 97 -> 128;
            case 98 -> 219;
            case 99 -> 214;
            case 100 -> 57;
            case 101 -> 54;
            case 102 -> 189;
            case 103 -> 29;
            case 104 -> 62;
            case 105 -> 190;
            case 106 -> 69;
            case 107 -> 90;
            case 108 -> 232;
            case 109 -> 61;
            case 110 -> 42;
            case 111 -> 182;
            case 112 -> 46;
            case 113 -> 167;
            case 114 -> 229;
            case 115 -> 110;
            case 116 -> 159;
            case 117 -> 81;
            case 118 -> 139;
            case 119 -> 124;
            case 120 -> 34;
            case 121 -> 12;
            case 122 -> 208;
            case 123 -> 84;
            case 124 -> 8;
            case 125 -> 131;
            case 126 -> 115;
            case 127 -> 18;
            case 128 -> 150;
            case 129 -> 140;
            case 130 -> 154;
            case 131 -> 114;
            case 132 -> 171;
            case 133 -> 149;
            case 134 -> 94;
            case 135 -> 135;
            case 136 -> 160;
            case 137 -> 44;
            case 138 -> 183;
            case 139 -> 118;
            case 140 -> 201;
            case 141 -> 192;
            case 142 -> 108;
            case 143 -> 143;
            case 144 -> 95;
            case 145 -> 27;
            case 146 -> 238;
            case 147 -> 39;
            case 148 -> 13;
            case 149 -> 185;
            case 150 -> 3;
            case 151 -> 79;
            case 152 -> 14;
            case 153 -> 157;
            case 154 -> 75;
            case 155 -> 103;
            case 156 -> 220;
            case 157 -> 117;
            case 158 -> 119;
            case 159 -> 127;
            case 160 -> 120;
            case 161 -> 105;
            case 162 -> 87;
            case 163 -> 10;
            case 164 -> 248;
            case 165 -> 92;
            case 166 -> 51;
            case 167 -> 40;
            case 168 -> 152;
            case 169 -> 2;
            case 170 -> 169;
            case 171 -> 0;
            case 172 -> 251;
            case 173 -> 181;
            case 174 -> 235;
            case 175 -> 184;
            case 176 -> 216;
            case 177 -> 23;
            case 178 -> 186;
            case 179 -> 177;
            case 180 -> 188;
            case 181 -> 102;
            case 182 -> 246;
            case 183 -> 231;
            case 184 -> 217;
            case 185 -> 164;
            case 186 -> 35;
            case 187 -> 55;
            case 188 -> 26;
            case 189 -> 224;
            case 190 -> 253;
            case 191 -> 82;
            case 192 -> 206;
            case 193 -> 74;
            case 194 -> 78;
            case 195 -> 60;
            case 196 -> 106;
            case 197 -> 99;
            case 198 -> 121;
            case 199 -> 212;
            case 200 -> 236;
            case 201 -> 47;
            case 202 -> 15;
            case 203 -> 126;
            case 204 -> 239;
            case 205 -> 137;
            case 206 -> 48;
            case 207 -> 66;
            case 208 -> 176;
            case 209 -> 223;
            case 210 -> 64;
            case 211 -> 197;
            case 212 -> 30;
            case 213 -> 138;
            case 214 -> 241;
            case 215 -> 194;
            case 216 -> 179;
            case 217 -> 88;
            case 218 -> 228;
            case 219 -> 33;
            case 220 -> 244;
            case 221 -> 207;
            case 222 -> 211;
            case 223 -> 107;
            case 224 -> 240;
            case 225 -> 147;
            case 226 -> 172;
            case 227 -> 191;
            case 228 -> 76;
            case 229 -> 153;
            case 230 -> 38;
            case 231 -> 104;
            case 232 -> 24;
            case 233 -> 25;
            case 234 -> 222;
            case 235 -> 122;
            case 236 -> 226;
            case 237 -> 148;
            case 238 -> 200;
            case 239 -> 98;
            case 240 -> 252;
            case 241 -> 56;
            case 242 -> 234;
            case 243 -> 9;
            case 244 -> 233;
            case 245 -> 196;
            case 246 -> 52;
            case 247 -> 141;
            case 248 -> 237;
            case 249 -> 20;
            case 250 -> 180;
            case 251 -> 125;
            case 252 -> 83;
            case 253 -> 132;
            case 254 -> 45;
            default -> 71;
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

   public static final class llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll implements IlIIlIIIlIIlIlIIlllIlllIIIlIlIllIllIIIlIlIllIIlIIIlIIllIlllIIllIIIIlIlIlllIllllllIIII {
      llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll() {
         super();
      }

      @Override
      public void e() {
      }

      @Override
      public void a(char var1, int var2) {
      }

      @Override
      public void d() {
         IlIIlIIIlIIlIlIIlllIlllIIIlIlIllIllIIIlIlIllIIlIIIlIIllIlllIIllIIIIlIlIlllIllllllIIII.super.d();
      }

      @Override
      public boolean a(int var1, int var2, int var3, int var4, int var5, int var6) {
         return IlIIlIIIlIIlIlIIlllIlllIIIlIlIllIllIIIlIlIllIIlIIIlIIllIlllIIllIIIIlIlIlllIllllllIIII.super.a(var1, var2, var3, var4, var5, var6);
      }
   }

   public static final class IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI implements IlIIlIIIlIIlIlIIlllIlllIIIlIlIllIllIIIlIlIllIIlIIIlIIllIlllIIllIIIIlIlIlllIllllllIIII {
      final Function0<Unit> IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl;

      IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI(Function0<Unit> action) {
         this.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl = action;
         super();
      }

      @Override
      public void e() {
         this.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.invoke();
      }

      @Override
      public void a(char key, int modifiers) {
         // Original listener returns at offset 0.
      }

      @Override
      public void d() {
         IlIIlIIIlIIlIlIIlllIlllIIIlIlIllIllIIIlIlIllIIlIIIlIIllIlllIIllIIIIlIlIlllIllllllIIII.super.d();
      }

      @Override
      public boolean a(int x, int y, int left, int top, int right, int bottom) {
         return IlIIlIIIlIIlIlIIlllIlllIIIlIlIllIllIIIlIlIllIIlIIIlIIllIlllIIllIIIIlIlIlllIllllllIIII.super.a(x, y, left, top, right, bottom);
      }
   }

   public lIIlIlIIllIlIllIlIllIllIlIlllllllllIIIIIlIIIIllIIIlllIIllllIIlIIIlIIIIIllIlllllIllIII(
      String title, String subtitle, String initial, String confirmLabel, String otherLabel,
      Function1 onConfirm, Function0 onOther, Function0 onClose, int mask, kotlin.jvm.internal.DefaultConstructorMarker marker
   ) {
      this(title, subtitle, (mask & 4) != 0 ? "" : initial, (mask & 8) != 0 ? "Create" : confirmLabel,
         (mask & 16) != 0 ? null : otherLabel, onConfirm, (mask & 64) != 0 ? null : onOther, onClose);
   }
}
