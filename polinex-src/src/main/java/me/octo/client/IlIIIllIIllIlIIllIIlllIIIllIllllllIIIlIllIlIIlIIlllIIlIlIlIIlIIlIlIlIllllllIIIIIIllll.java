package me.octo.client;

import java.util.ArrayList;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import me.octo.client.utils.lIIllIIIlllIIIlIIIIllllllIIlllIIllllIIIllllllllIIlIIIlllIllllIlllIllIIIIIIllIIIlllIlI;
import me.octo.client.utils.lllIlIIllIlIIIIIllllIllIlllllIlIIIIIIlIlIllIIlIIlllIllIlllllIIIIIIlIIIIIlIllllIlllIll;
import me.octo.client.utils.player.llllIllIIlllIllIIlllIllIIIIlIlIIIIIllIIIlIlllIIllIIllllllIlIlllIIIllIlIIlIlIIllIIIIll;
import net.minecraft.core.BlockPos;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import java.util.Collection;
import me.octo.client.utils.player.IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll;
import me.octo.client.utils.IlIIIllIllIIIIIIIIllIIIIIlIlIIIlIllIlllIlIlIlIIIllIlIIIlIIlIlIllIllIIlllIlllIllllIlIl;
import me.octo.client.utils.player.IllIIlIIIIlIIIlIlIlllllIIIIlllllIlIllIllIIllIIlllIllllIIIlIIIllIIlIIIIllIlIlIIIlllIll;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.client.player.LocalPlayer;
import me.octo.client.utils.lIllIIlIlIlIlllllIlIIIIlIIlllllllIlllIllIIIlllIIlIIlIllllllllIlIlIlllIlIIIIllIlIIIllI;
import me.octo.client.utils.llIIlIllllIllllIlIIIlllIllllIlllIlIllIIIIlIlIlllIIIllIIlllIIllllIlllIIIllIlIIIIIIIlll;
import me.octo.client.utils.player.llIIlllIIllIlllllllIllIlIIIIllllllIlIlIIllllllIllllIIIIlIIIlllllIlllIlIIlIlIllIIIlIIl;

public final class IlIIIllIIllIlIIllIIlllIIIllIllllllIIIlIllIlIIlIIlllIIlIlIlIIlIIlIlIlIllllllIIIIIIllll
   extends lllIlIIllIlIIIIIllllIllIlllllIlIIIIIIlIlIllIIlIIlllIllIlllllIIIIIIlIIIIIlIllllIlllIll {
   @NotNull
   private final List<Vec3> IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI;
   @Nullable
   private Vec3 IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll;
   @Nullable
   private Vec3 lIlIIllIIIIIIIIlIllIllIllIIIlIlllIlIlIllIlIIlllIllIIIllllllIlIlIIlIIIllIIIlIIlIIIIlll;
   private boolean IlIIlllIllIIlIlllIlIIlIIlIIIlllIIIllIlIllllllIlllIIIIIIlIlIIIIllIIlllIIlIlIIIIlllllII;
   @NotNull
   private final lIIllIIIlllIIIlIIIIllllllIIlllIIllllIIIllllllllIIlIIIlllIllllIlllIllIIIIIIllIIIlllIlI llIllIllIllllllIllIlIIIlIllIIlIlIllIllIllIIIllIIlIlIIIllllllllIllIlllllIlIIlIlIlllllI;
   @NotNull
   private final lIIllIIIlllIIIlIIIIllllllIIlllIIllllIIIllllllllIIlIIIlllIllllIlllIllIIIIIIllIIIlllIlI lIIIIIIlllIlllllIlllIllIIIlIlllIllIlIllIIIlllIlIllIlIllllllIIlIIlIlllIIIlIIIlIIlIlIIl;
   @NotNull
   private final lIIllIIIlllIIIlIIIIllllllIIlllIIllllIIIllllllllIIlIIIlllIllllIlllIllIIIIIIllIIIlllIlI lllIlIIIIIllIIIIlllIlllIIIlllIllllIIIlIIlIlIIlllIIIIIlIllIlIlIlllIlIIlllIIlIlIIlllIlI;
   @NotNull
   private final lIIllIIIlllIIIlIIIIllllllIIlllIIllllIIIllllllllIIlIIIlllIllllIlllIllIIIIIIllIIIlllIlI lIIlIlIlIllIlIIIlllIllllIllIIlllllIlIlIIlIIlIIlIIlllIlllIIllIIlllIIIIIlIIIIIlIlllllIl;
   @NotNull
   private final lIIllIIIlllIIIlIIIIllllllIIlllIIllllIIIllllllllIIlIIIlllIllllIlllIllIIIIIIllIIIlllIlI lIlIIIlIlIllllIlIIllIIllIIIIllllIIlIIlllIlIIIlIIlIIIlllIlIllIIlIllllIIIlIlIllIIllIlll;
   @NotNull
   private List<? extends BlockPos> IIllIlIIIIlIllllllllllIlIIllIIIIllIlIllIlllIIlIIlIIIIIlIlIIlIlIIlIllIllIIIIIllllIlIIl;
   @Nullable
   private ArrayList<Vec3> llIIlIIIlIlIlIIIllIlIlllllllllIllIlIlIIIlIlIllIllIIIllIIlllllIIllIlIIlIllllIlIllIlllI;
   private int IllIlllIlIIlIlIllIlllIlIlIIIIIIIllllllIIIIIllIIIlIlIllllIlllIllIllllIllllIlllllIllIIl;
   @Nullable
   private Vec3 IlIlIlIIIIIlIllllllIllIIIIllIlIIlIIIlllllIllIIlIIlIIIllIlIlIIllIlIIllIIllllIlIIllIlIl;
   private double IIllllIllllIIIIllIIlIllIIlIllIlIlllIlIlIlIIIllIllIllIllIlIIIlllIlllIlIllllIlIIlIIllll;
   private final double IIllIlIlIlIIlIIIlIIIIlIlIllllIlIlIIIIlIIlIIlIIlllIllllllIlIIIlIllIllIlllIlIllIllIllIl;
   private final int llIIllIIllIlIIlIIllllIlIlIIllIlIIIlIIlIIIIlIIIIllIllllIIlIIlllIllIllIlIllIIlllIlIlIlI;
   private final int IllIIlllIIIlllllIlIIIllllIllIIlIIIIIlIIIIIIlIlllllllIIIlllIIllllIlIlIlIIlIlIIlllIllll;
   private static String[] c;
   private static String[] d;

   public IlIIIllIIllIlIIllIIlllIIIllIllllllIIIlIllIlIIlIIlllIIlIlIlIIlIIlIlIlIllllllIIIIIIllll() {
      me.octo.client.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl
         .lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII
         .a(this);
      Vec3[] var1 = new Vec3[]{Vec3.ZERO, new Vec3(0.35, 0.0, 0.0), new Vec3(-0.35, 0.0, 0.0), new Vec3(0.0, 0.0, 0.35), new Vec3(0.0, 0.0, -0.35)};
      this.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI = CollectionsKt.listOf(var1);
      this.llIllIllIllllllIllIlIIIlIllIIlIlIllIllIllIIIllIIlIlIIIllllllllIllIlllllIlIIlIlIlllllI = new lIIllIIIlllIIIlIIIIllllllIIlllIIllllIIIllllllllIIlIIIlllIllllIlllIllIIIIIIllIIIlllIlI();
      this.lIIIIIIlllIlllllIlllIllIIIlIlllIllIlIllIIIlllIlIllIlIllllllIIlIIlIlllIIIlIIIlIIlIlIIl = new lIIllIIIlllIIIlIIIIllllllIIlllIIllllIIIllllllllIIlIIIlllIllllIlllIllIIIIIIllIIIlllIlI();
      this.lllIlIIIIIllIIIIlllIlllIIIlllIllllIIIlIIlIlIIlllIIIIIlIllIlIlIlllIlIIlllIIlIlIIlllIlI = new lIIllIIIlllIIIlIIIIllllllIIlllIIllllIIIllllllllIIlIIIlllIllllIlllIllIIIIIIllIIIlllIlI();
      this.lIIlIlIlIllIlIIIlllIllllIllIIlllllIlIlIIlIIlIIlIIlllIlllIIllIIlllIIIIIlIIIIIlIlllllIl = new lIIllIIIlllIIIlIIIIllllllIIlllIIllllIIIllllllllIIlIIIlllIllllIlllIllIIIIIIllIIIlllIlI();
      this.lIlIIIlIlIllllIlIIllIIllIIIIllllIIlIIlllIlIIIlIIlIIIlllIlIllIIlIllllIIIlIlIllIIllIlll = new lIIllIIIlllIIIlIIIIllllllIIlllIIllllIIIllllllllIIlIIIlllIllllIlllIllIIIIIIllIIIlllIlI();
      this.IIllIlIIIIlIllllllllllIlIIllIIIIllIlIllIlllIIlIIlIIIIIlIlIIlIlIIlIllIllIIIIIllllIlIIl = CollectionsKt.emptyList();
      this.IIllllIllllIIIIllIIlIllIIlIllIlIlllIlIlIlIIIllIllIllIllIlIIIlllIlllIlIllllIlIIlIIllll = Double.MAX_VALUE;
      this.IIllIlIlIlIIlIIIlIIIIlIlIllllIlIlIIIIlIIlIIlIIlllIllllllIlIIIlIllIllIlllIlIllIllIllIl = 0.25;
      this.llIIllIIllIlIIlIIllllIlIlIIllIlIIIlIIlIIIIlIIIIllIllllIIlIIlllIllIllIlIllIIlllIlIlIlI = 100;
      this.IllIIlllIIIlllllIlIIIllllIllIIlIIIIIlIIIIIIlIlllllllIIIlllIIllllIlIlIlIIlIlIIlllIllll = 250;
   }

   public final boolean a(@NotNull BlockPos param1, @Nullable Integer param2) {
      Intrinsics.checkNotNullParameter(param1, "pos");
      var var1 = me.octo.client.IllIllllIlIllIIIlIlIlIllllllllIlIlIIllIIIIIllllIIlllIllIlIlIIIIIlIlllIlllIllIIlllllll.l();
      var var2 = me.octo.client.utils.player.IllIIlIIIIlIIIlIlIlllllIIIIlllllIlIllIllIIllIIlllIllllIIIlIIIllIIlIIIIllIlIlIIIlllIll.w();
      var var3 = this.lIlIIllIIIIIIIIlIllIllIllIIIlIlllIlIlIllIlIIlllIllIIIllllllIlIlIIlIIIllIIIlIIlIIIIlll;
      if (var1 == null) {
         this.j();
      } else {
         if (var3 != null && me.octo.client.utils.IlIIIllIllIIIIIIIIllIIIIIlIlIIIlIllIlllIlIlIlIIIllIlIIIlIIlIlIllIllIIlllIlllIllllIlIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.a(var2, var3) > 0.5) {
            this.IlIIlllIllIIlIlllIlIIlIIlIIIlllIIIllIlIllllllIlllIIIIIIlIlIIIIllIIlllIIlIlIIIIlllllII = true;
         }
         this.lIlIIllIIIIIIIIlIllIllIllIIIlIlllIlIlIllIlIIlllIllIIIllllllIlIlIIlIIIllIIIlIIlIIIIlll = var2;
         if (!Intrinsics.areEqual(param1, me.octo.client.utils.player.llllIllIIlllIllIIlllIllIIIIlIlIIIIIllIIIlIlllIIllIIllllllIlIlllIIIllIlIIlIlIIllIIIIll.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.h()) || me.octo.client.utils.player.llllIllIIlllIllIIlllIllIIIIlIlIIIIIllIIIlIlllIIllIIllllllIlIlllIIIllIlIIlIlIIllIIIIll.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.g().a(Integer.valueOf(100))) {
            me.octo.client.utils.player.llllIllIIlllIllIIlllIllIIIIlIlIIIIIllIIIlIlllIIllIIllllllIlIlllIIIllIlIIlIlIIllIIIIll.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.a(param1);
            this.j();
         }
      }
      me.octo.client.utils.player.llllIllIIlllIllIIlllIllIIIIlIlIIIIIllIIIlIlllIIllIIllllllIlIlllIIIllIlIIlIlIIllIIIIll.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.g().f();
      Integer var4 = param2;
      if (var1 != null && var4 == null) {
         var var20 = me.octo.client.utils.player.IlIllIIllIIIlllIlIIlIlIIIIIIlIIlIIlllIIIlIllIllllIlIIlIIlllIIIllIllIllIIlIIIlllllIllI.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.n();
         var4 = var20 == null ? null : var20.b();
      }
      if (var4 != null) {
         me.octo.client.utils.player.IllIIlIIIIlIIIlIlIlllllIIIIlllllIlIllIllIIllIIlllIllllIIIlIIIllIIlIIIIllIlIlIIIlllIll.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.b(var4.intValue());
      }
      LocalPlayer var21 = this.a().player;
      if (var21 != null && var21.isVisuallySwimming()) {
         this.lllIlIIIIIllIIIIlllIlllIIIlllIllllIIIlIIlIlIIlllIIIIIlIllIlIlIlllIlIIlllIIlIlIIlllIlI.f();
      }
      boolean var5 = this.lllIlIIIIIllIIIIlllIlllIIIlllIllllIIIlIIlIlIIlllIIIIIlIllIlIlIlllIlIIlllIIlIlIIlllIlI.a((Number)400);
      if (var1 != null) {
         var5 = !var5;
      }
      me.octo.client.utils.player.llIIlllIIllIlllllllIllIlIIIIllllllIlIlIIllllllIllllIIIIlIIIlllllIlllIlIIlIlIllIIIlIIl.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.a("jump", var5);
      me.octo.client.utils.player.llIIlllIIllIlllllllIllIlIIIIllllllIlIlIIllllllIllllIIIIlIIIlllllIlllIlIIlIlIllIIIlIIl.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.a("sneak", var1 == null ? var5 : !var5);
      if (var1 == null) {
         this.IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll = null;
         if (this.IIllIlIIIIlIllllllllllIlIIllIIIIllIlIllIlllIIlIIlIIIIIlIlIIlIlIIlIllIllIIIIIllllIlIIl.isEmpty()) {
            return false;
         }
      } else {
         var var22 = me.octo.client.utils.player.llllIllIIlllIllIIlllIllIIIIlIlIIIIIllIIIlIlllIIllIIllllllIlIlllIIIllIlIIlIlIIllIIIIll.a(me.octo.client.utils.player.llllIllIIlllIllIIlllIllIIIIlIlIIIIIllIIIlIlllIIllIIllllllIlIlllIIIllIlIIlIlIIllIIIIll.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI, param1, (Vec3)null, 2, null);
         this.IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll = var22 == null ? null : var22.d();
         if (this.IIllIlIIIIlIllllllllllIlIIllIIIIllIlIllIlllIIlIIlIIIIIlIlIIlIlIIlIllIllIIIIIllllIlIIl.isEmpty()) {
            LocalPlayer var23 = this.a().player;
            if (var23 != null && var23.onGround()) {
               this.IIllIlIIIIlIllllllllllIlIIllIIIIllIlIllIlllIIlIIlIIIIIlIlIIlIlIIlIllIllIIIIIllllIlIIl = me.octo.client.utils.lIllIIlIlIlIlllllIlIIIIlIIlllllllIlllIllIIIlllIIlIIlIllllllllIlIlIlllIlIIIIllIlIIIllI.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.a(1.0, 20.0);
            }
         }
      }
      if (var1 != null && this.a(param1, var2)) {
         me.octo.client.IIlIlIlllIllIllIlIIllIlIIIlIIllIIllIIIlIlIIIllIlIIllIIllIIIllIIllIIIlllllIlIlIIlIIIIl.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.h();
         me.octo.client.utils.player.llIIlllIIllIlllllllIllIlIIIIllllllIlIlIIllllllIllllIIIIlIIIlllllIlllIlIIlIlIllIIIlIIl.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.p();
         return true;
      }
      if (var1 != null && this.lIIIIIIlllIlllllIlllIllIIIlIlllIllIlIllIIIlllIlIllIlIllllllIIlIIlIlllIIIlIIIlIIlIlIIl.a((Number)350)) {
         this.IlIIlllIllIIlIlllIlIIlIIlIIIlllIIIllIlIllllllIlllIIIIIIlIlIIIIllIIlllIIlIlIIIIlllllII = true;
      }
      boolean var6 = var1 != null && this.a(param1);
      if (var1 != null && !var6) {
         this.llIllIllIllllllIllIlIIIlIllIIlIlIllIllIllIIIllIIlIlIIIllllllllIllIlllllIlIIlIlIlllllI.f();
      }
      if (var6 && this.llIllIllIllllllIllIlIIIlIllIIlIlIllIllIllIIIllIIlIlIIIllllllllIllIlllllIlIIlIlIlllllI.a(Integer.valueOf(this.llIIllIIllIlIIlIIllllIlIlIIllIlIIIlIIlIIIIlIIIIllIllllIIlIIlllIllIllIlIllIIlllIlIlIlI)) && this.g()) {
         return false;
      }
      var var7 = this.IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll;
      if (var7 == null) {
         if (var1 != null && this.llIIlIIIlIlIlIIIllIlIlllllllllIllIlIlIIIlIlIllIllIIIllIIlllllIIllIlIIlIllllIlIllIlllI == null && !this.IIllIlIIIIlIllllllllllIlIIllIIIIllIlIllIlllIIlIIlIIIIIlIlIIlIlIIlIllIllIIIIIllllIlIIl.isEmpty() && this.lIlIIIlIlIllllIlIIllIIllIIIIllllIIlIIlllIlIIIlIIlIIIlllIlIllIIlIllllIIIlIlIllIIllIlll.a(Integer.valueOf(this.IllIIlllIIIlllllIlIIIllllIllIIlIIIIIlIIIIIIlIlllllllIIIlllIIllllIlIlIlIIlIlIIlllIllll))) {
            var var8 = this.b(param1, var2);
            if (var8 != null) {
               var var9 = me.octo.client.utils.player.pathfinder.IIIIIIIIlIIIIIlIlllIllllIllllIlIlllIIllIIlllIIIlIIIlllIlIlIlIIlllIIlllIIIIIlIIIlIIllI.a(me.octo.client.utils.player.pathfinder.IIIIIIIIlIIIIIlIlllIllllIllllIlIlllIIllIIlllIIIlIIIlllIlIlIlIIlllIIlllIIIIIlIIIlIIllI.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI, var8.getFirst(), (BlockPos)null, 2, (Object)null);
               if (var9 != null && !var9.isEmpty()) {
                  var9.set(CollectionsKt.getLastIndex(var9), var8.getSecond());
                  this.llIIlIIIlIlIlIIIllIlIlllllllllIllIlIlIIIlIlIllIllIIIllIIlllllIIllIlIIlIllllIlIllIlllI = var9;
                  this.IllIlllIlIIlIlIllIlllIlIlIIIIIIIllllllIIIIIllIIIlIlIllllIlllIllIllllIllllIlllllIllIIl = 0;
                  this.i();
               }
            }
            if (this.llIIlIIIlIlIlIIIllIlIlllllllllIllIlIlIIIlIlIllIllIIIllIIlllllIIllIlIIlIllllIlIllIlllI == null) {
               this.lIlIIIlIlIllllIlIIllIIllIIIIllllIIlIIlllIlIIIlIIlIIIlllIlIllIIlIllllIIIlIlIllIIllIlll.f();
            }
         }
         var var10 = this.llIIlIIIlIlIlIIIllIlIlllllllllIllIlIlIIIlIlIllIllIIIllIIlllllIIllIlIIlIllllIlIllIlllI;
         if (var10 != null && this.IllIlllIlIIlIlIllIlllIlIlIIIIIIIllllllIIIIIllIIIlIlIllllIlllIllIllllIllllIlllllIllIIl < var10.size()) {
            double var11 = me.octo.client.utils.IlIIIllIllIIIIIIIIllIIIIIlIlIIIlIllIlllIlIlIlIIIllIlIIIlIIlIlIllIllIIlllIlllIllllIlIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.c(var2, CollectionsKt.last(var10));
            me.octo.client.utils.player.llIIlllIIllIlllllllIllIlIIIIllllllIlIlIIllllllIllllIIIIlIIIlllllIlllIlIIlIlIllIIIlIIl.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.a("sneak", !var5 && var11 < 3.0);
            Object var24 = var10.get(this.IllIlllIlIIlIlIllIlllIlIlIIIIIIIllllllIIIIIllIIIlIlIllllIlllIllIllllIllllIlllllIllIIl);
            Intrinsics.checkNotNullExpressionValue(var24, "get(...)");
            Vec3 var12 = (Vec3)var24;
            switch (this.a(var12, var2).ordinal()) {
            case 1:
               this.IllIlllIlIIlIlIllIlllIlIlIIIIIIIllllllIIIIIllIIIlIlIllllIlllIllIllllIllllIlllllIllIIl = this.IllIlllIlIIlIlIllIlllIlIlIIIIIIIllllllIIIIIllIIIlIlIllllIlllIllIllllIllllIlllllIllIIl + 1;
               me.octo.client.utils.player.llIIlllIIllIlllllllIllIlIIIIllllllIlIlIIllllllIllllIIIIlIIIlllllIlllIlIIlIlIllIIIlIIl.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.p();
               this.i();
               break;
            case 2:
               this.llIIlIIIlIlIlIIIllIlIlllllllllIllIlIlIIIlIlIllIllIIIllIIlllllIIllIlIIlIllllIlIllIlllI = null;
               this.IllIlllIlIIlIlIllIlllIlIlIIIIIIIllllllIIIIIllIIIlIlIllllIlllIllIllllIllllIlllllIllIIl = 0;
               me.octo.client.utils.player.llIIlllIIllIlllllllIllIlIIIIllllllIlIlIIllllllIllllIIIIlIIIlllllIlllIlIIlIlIllIIIlIIl.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.p();
               this.i();
               break;
            case 0:
               me.octo.client.utils.player.llIIlllIIllIlllllllIllIlIIIIllllllIlIlIIllllllIllllIIIIlIIIlllllIlllIlIIlIlIllIIIlIIl.a(me.octo.client.utils.player.llIIlllIIllIlllllllIllIlIIIIllllllIlIlIIllllllIllllIIIIlIIIlllllIlllIlIIlIlIllIIIlIIl.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI, var2, var12, false, 0.0, 12, null);
               break;
            default:
               throw new kotlin.NoWhenBranchMatchedException();
            }
         } else {
            me.octo.client.utils.player.llIIlllIIllIlllllllIllIlIIIIllllllIlIlIIllllllIllllIIIIlIIIlllllIlllIlIIlIlIllIIIlIIl.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.a("sneak", var1 == null ? var5 : !var5);
            this.i();
         }
         if (var10 == null) {
            me.octo.client.utils.player.llIIlllIIllIlllllllIllIlIIIIllllllIlIlIIllllllIllllIIIIlIIIlllllIlllIlIIlIlIllIIIlIIl.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.p();
         }
         me.octo.client.IIlIlIlllIllIllIlIIllIlIIIlIIllIIllIIIlIlIIIllIlIIllIIllIIIllIIllIIIlllllIlIlIIlIIIIl.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.a(me.octo.client.utils.lIllIIlIlIlIlllllIlIIIIlIIlllllllIlllIllIIIlllIIlIIlIllllllllIlIlIlllIlIIIIllIlIIIllI.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.d(param1));
         if (var1 != null) {
            return false;
         }
      }
      me.octo.client.utils.player.llIIlllIIllIlllllllIllIlIIIIllllllIlIlIIllllllIllllIIIIlIIIlllllIlllIlIIlIlIllIIIlIIl.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.a("sneak", var1 == null ? var5 : !var5);
      me.octo.client.utils.player.llIIlllIIllIlllllllIllIlIIIIllllllIlIlIIllllllIllllIIIIlIIIlllllIlllIlIIlIlIllIIIlIIl.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.p();
      me.octo.client.IIlIlIlllIllIllIlIIllIlIIIlIIllIIllIIIlIlIIIllIlIIllIIllIIIllIIllIIIlllllIlIlIIlIIIIl.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.a(var7);
      double var13 = me.octo.client.IIlIlIlllIllIllIlIIllIlIIIlIIllIIllIIIlIlIIIllIlIIllIIllIIIllIIllIIIlllllIlIlIIlIIIIl.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.b(var7);
      if (var6 && var13 < this.IIllIlIlIlIIlIIIlIIIIlIlIllllIlIlIIIIlIIlIIlIIlllIllllllIlIIIlIllIllIlllIlIllIllIllIl) {
         this.g();
      }
      return false;
   }

   private final boolean a(BlockPos param1) {
      int[] var2 = me.octo.client.IllIllllIlIllIIIlIlIlIllllllllIlIlIIllIIIIIllllIIlllIllIlIlIIIIIlIlllIlllIllIIlllllll.l();
      var var3 = me.octo.client.utils.player.llllIllIIlllIllIIlllIllIIIIlIlIIIIIllIIIlIlllIIllIIllllllIlIlllIIIllIlIIlIlIIllIIIIll.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.a(me.octo.client.utils.player.llllIllIIlllIllIIlllIllIIIIlIlIIIIIllIIIlIlllIIllIIllllllIlIlllIIIllIlIIlIlIIllIIIIll.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.i());
      boolean var4 = var3.a();
      return var2 == null ? var4 : var4 && Intrinsics.areEqual(var3.b(), param1);
   }

   private final boolean g() {
        boolean bl;
        block14: {
            block15: {
                int[] nArray;
                block12: {
                    block13: {
                        boolean bl2;
                        block10: {
                            block11: {
                                nArray = IllIllllIlIllIIIlIlIlIllllllllIlIlIIllIIIIIllllIIlllIllIlIlIIIIIlIlllIlllIllIIlllllll.l();
                                try {
                                    try {
                                        try {
                                            bl2 = this.IlIIlllIllIIlIlllIlIIlIIlIIIlllIIIllIlIllllllIlllIIIIIIlIlIIIIllIIlllIIlIlIIIIlllllII;
                                            if (nArray == null) break block10;
                                            if (!bl2) break block11;
                                        }
                                        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                            throw IlIIIllIIllIlIIllIIlllIIIllIllllllIIIlIllIlIIlIIlllIIlIlIlIIlIIlIlIlIllllllIIIIIIllll.a(noWhenBranchMatchedException);
                                        }
                                        bl = this.h();
                                        if (nArray == null) break block12;
                                    }
                                    catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                        throw IlIIIllIIllIlIIllIIlllIIIllIllllllIIIlIllIlIIlIIlllIIlIlIlIIlIIlIlIlIllllllIIIIIIllll.a(noWhenBranchMatchedException);
                                    }
                                    if (bl) break block13;
                                }
                                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                    throw IlIIIllIIllIlIIllIIlllIIIllIllllllIIIlIllIlIIlIIlllIIlIlIlIIlIIlIlIlIllllllIIIIIIllll.a(noWhenBranchMatchedException);
                                }
                            }
                            bl2 = false;
                        }
                        return bl2;
                    }
                    bl = IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.j();
                }
                try {
                    try {
                        if (nArray == null) break block14;
                        if (bl) break block15;
                    }
                    catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                        throw IlIIIllIIllIlIIllIIlllIIIllIllllllIIIlIllIlIIlIIlllIIlIlIlIIlIIlIlIlIllllllIIIIIIllll.a(noWhenBranchMatchedException);
                    }
                    return false;
                }
                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                    throw IlIIIllIIllIlIIllIIlllIIIllIllllllIIIlIllIlIIlIIlllIIlIlIlIIlIIlIlIlIllllllIIIIIIllll.a(noWhenBranchMatchedException);
                }
            }
            this.IlIIlllIllIIlIlllIlIIlIIlIIIlllIIIllIlIllllllIlllIIIIIIlIlIIIIllIIlllIIlIlIIIIlllllII = false;
            this.lIIIIIIlllIlllllIlllIllIIIlIlllIllIlIllIIIlllIlIllIlIllllllIIlIIlIlllIIIlIIIlIIlIlIIl.f();
            bl = true;
        }
        return bl;
   }

   private final boolean h() {
        boolean bl;
        block16: {
            block17: {
                block15: {
                    boolean bl2;
                    int[] nArray;
                    block13: {
                        block12: {
                            block14: {
                                nArray = IllIllllIlIllIIIlIlIlIllllllllIlIlIIllIIIIIllllIIlllIllIlIlIIIIIlIlllIlllIllIIlllllll.l();
                                try {
                                    try {
                                        try {
                                            LocalPlayer localPlayer;
                                            try {
                                                if (nArray == null || (localPlayer = this.a().player) == null) break block12;
                                            }
                                            catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                                throw IlIIIllIIllIlIIllIIlllIIIllIllllllIIIlIllIlIIlIIlllIIlIlIlIIlIIlIlIlIllllllIIIIIIllll.a(noWhenBranchMatchedException);
                                            }
                                            bl2 = localPlayer.isShiftKeyDown();
                                            if (nArray == null) break block13;
                                        }
                                        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                            throw IlIIIllIIllIlIIllIIlllIIIllIllllllIIIlIllIlIIlIIlllIIlIlIlIIlIIlIlIlIllllllIIIIIIllll.a(noWhenBranchMatchedException);
                                        }
                                        if (!bl2) break block14;
                                    }
                                    catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                        throw IlIIIllIIllIlIIllIIlllIIIllIllllllIIIlIllIlIIlIIlllIIlIlIlIIlIIlIlIlIllllllIIIIIIllll.a(noWhenBranchMatchedException);
                                    }
                                    bl2 = true;
                                    break block13;
                                }
                                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                    throw IlIIIllIIllIlIIllIIlllIIIllIllllllIIIlIllIlIIlIIlllIIlIlIlIIlIIlIlIlIllllllIIIIIIllll.a(noWhenBranchMatchedException);
                                }
                            }
                            bl2 = false;
                            break block13;
                        }
                        bl2 = false;
                    }
                    try {
                        try {
                            if (bl2) break block15;
                            bl = llIIlllIIllIlllllllIllIlIIIIllllllIlIlIIllllllIllllIIIIlIIIlllllIlllIlIIlIlIllIIIlIIl.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.a("sneak");
                            if (nArray == null) break block16;
                        }
                        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                            throw IlIIIllIIllIlIIllIIlllIIIllIllllllIIIlIllIlIIlIIlllIIlIlIlIIlIIlIlIlIllllllIIIIIIllll.a(noWhenBranchMatchedException);
                        }
                        if (!bl) break block17;
                    }
                    catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                        throw IlIIIllIIllIlIIllIIlllIIIllIllllllIIIlIllIlIIlIIlllIIlIlIlIIlIIlIlIlIllllllIIIIIIllll.a(noWhenBranchMatchedException);
                    }
                }
                bl = true;
                break block16;
            }
            bl = false;
        }
        return bl;
   }

   private final boolean a(BlockPos var1, Vec3 var2) {
      return llllIllIIlllIllIIlllIllIIIIlIlIIIIIllIIIlIlllIIllIIllllllIlIlllIIIllIlIIlIlIIllIIIIll.b(
         llllIllIIlllIllIIlllIllIIIIlIlIIIIIllIIIlIlllIIllIIllllllIlIlllIIIllIlIIlIlIIllIIIIll.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI,
         var1,
         var2,
         0.0, 4, null);
   }

   private final Pair<BlockPos, Vec3> b(BlockPos param1, Vec3 param2) {
      ArrayList<Pair<BlockPos, Vec3>> var4 = new ArrayList<>();
      int[] var3 = me.octo.client.IllIllllIlIllIIIlIlIlIllllllllIlIlIIllIIIIIllllIIlllIllIlIlIIIIIlIlllIlllIllIIlllllll.l();
      double var5 = me.octo.client.utils.player.IllIIlIIIIlIIIlIlIlllllIIIIlllllIlIllIllIIllIIlllIllllIIIlIIIllIIlIIIIllIlIlIIIlllIll.B();
      for (BlockPos var8 : this.IIllIlIIIIlIllllllllllIlIIllIIIIllIlIllIlllIIlIIlIIIIIlIlIIlIlIIlIllIllIIIIIllllIlIIl) {
         Vec3 var9 = me.octo.client.utils.lIllIIlIlIlIlllllIlIIIIlIIlllllllIlllIllIIIlllIIlIIlIllllllllIlIlIlllIlIIIIllIlIIIllI.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.g(var8);
         var offsets = this.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.iterator();
         boolean hasOffset = offsets.hasNext();
         while (hasOffset) {
            Object next = offsets.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            Vec3 var11 = (Vec3)next;
            Vec3 var13 = var9.add(var11);
            Intrinsics.checkNotNullExpressionValue(var13, "add(...)");
            Vec3 var14 = var13.add(0.0, var5, 0.0);
            Intrinsics.checkNotNullExpressionValue(var14, "add(...)");
            Collection<?> var16 = me.octo.client.utils.llIIlIllllIllllIlIIIlllIllllIlllIlIllIIIIlIlIlllIIIllIIlllIIllllIlllIIIllIlIIIIIIIlll.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.b(param1, var14);
            boolean empty = var16.isEmpty();
            if (var3 == null) {
               // At 178 the original reuses isEmpty() at 79, skipping hasNext().
               hasOffset = empty;
               continue;
            }
            if (!empty) {
               var4.add(new Pair<>(var8, var13));
            }
            hasOffset = offsets.hasNext();
         }
      }
      var var7 = var4.iterator();
      // The null branch at 250 keeps the iterator itself on the stack up to checkcast at 317.
      Object first = var7;
      if (var3 != null) {
         if (!var7.hasNext()) {
            return null;
         }
         first = var7.next();
         if (!var7.hasNext()) {
            return (Pair<BlockPos, Vec3>)first;
         }
      }
      Pair<BlockPos, Vec3> var10 = (Pair<BlockPos, Vec3>)first;
      double var12 = me.octo.client.utils.IlIIIllIllIIIIIIIIllIIIIIlIlIIIlIllIlllIlIlIlIIIllIlIIIlIIlIlIllIllIIlllIlllIllllIlIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.d(param2, var10.getSecond());
      do {
         Pair<BlockPos, Vec3> var17 = var7.next();
         double var18 = me.octo.client.utils.IlIIIllIllIIIIIIIIllIIIIIlIlIIIlIllIlllIlIlIlIIIllIlIIIlIIlIlIllIllIIlllIlllIllllIlIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.d(param2, var17.getSecond());
         if (Double.compare(var12, var18) > 0) {
            var10 = var17;
            var12 = var18;
         }
      } while (var7.hasNext());
      return var10;
   }

   private final IlIIIllIIllIlIIllIIlllIIIllIllllllIIIlIllIlIIlIIlllIIlIlIlIIlIIlIlIlIllllllIIIIIIllll.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll a(
      Vec3 param1, Vec3 param2
   ) {
      int[] var3 = me.octo.client.IllIllllIlIllIIIlIlIlIllllllllIlIlIIllIIIIIllllIIlllIllIlIlIIIIIlIlllIlllIllIIlllllll.l();
      double var4 = me.octo.client.utils.IlIIIllIllIIIIIIIIllIIIIIlIlIIIlIllIlllIlIlIlIIIllIlIIIlIIlIlIllIllIIlllIlllIllllIlIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.c(param2, param1);
      Vec3 var6 = this.IlIlIlIIIIIlIllllllIllIIIIllIlIIlIIIlllllIllIIlIIlIIIllIlIlIIllIlIIllIIllllIlIIllIlIl;
      if (var3 == null) {
         // dcmpg at 109 flows directly into ifeq at 200.
         return var4 == this.IIllllIllllIIIIllIIlIllIIlIllIlIlllIlIlIlIIIllIllIllIllIlIIIlllIlllIlIllllIlIIlIIllll - 0.05
            ? me.octo.client.IlIIIllIIllIlIIllIIlllIIIllIllllllIIIlIllIlIIlIIlllIIlIlIlIIlIIlIlIlIllllllIIIIIIllll.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl
            : me.octo.client.IlIIIllIIllIlIIllIIlllIIIllIllllllIIIlIllIlIIlIIlllIIlIlIlIIlIIlIlIlIllllllIIIIIIllll.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl;
      }
      if (var6 == null || me.octo.client.utils.IlIIIllIllIIIIIIIIllIIIIIlIlIIIlIllIlllIlIlIlIIIllIlIIIlIIlIlIllIllIIlllIlllIllllIlIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.b(var6, param1) > 0.01) {
         this.IlIlIlIIIIIlIllllllIllIIIIllIlIIlIIIlllllIllIIlIIlIIIllIlIlIIllIlIIllIIllllIlIIllIlIl = param1;
         this.IIllllIllllIIIIllIIlIllIIlIllIlIlllIlIlIlIIIllIllIllIllIlIIIlllIlllIlIllllIlIIlIIllll = var4;
         this.lIIlIlIlIllIlIIIlllIllllIllIIlllllIlIlIIlIIlIIlIIlllIlllIIllIIlllIIIIIlIIIIIlIlllllIl.f();
      } else if (var4 < this.IIllllIllllIIIIllIIlIllIIlIllIlIlllIlIlIlIIIllIllIllIllIlIIIlllIlllIlIllllIlIIlIIllll - 0.05) {
         this.IIllllIllllIIIIllIIlIllIIlIllIlIlllIlIlIlIIIllIllIllIllIlIIIlllIlllIlIllllIlIIlIIllll = var4;
         this.lIIlIlIlIllIlIIIlllIllllIllIIlllllIlIlIIlIIlIIlIIlllIlllIIllIIlllIIIIIlIIIIIlIlllllIl.f();
      }
      if (me.octo.client.utils.lIllIIlIlIlIlllllIlIIIIlIIlllllllIlllIllIIIlllIIlIIlIllllllllIlIlIlllIlIIIIllIlIIIllI.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.a(param1, param2, 0.35)) {
         return me.octo.client.IlIIIllIIllIlIIllIIlllIIIllIllllllIIIlIllIlIIlIIlllIIlIlIlIIlIIlIlIlIllllllIIIIIIllll.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII;
      }
      return this.lIIlIlIlIllIlIIIlllIllllIllIIlllllIlIlIIlIIlIIlIIlllIlllIIllIIlllIIIIIlIIIIIlIlllllIl.a((Number)900)
         ? me.octo.client.IlIIIllIIllIlIIllIIlllIIIllIllllllIIIlIllIlIIlIIlllIIlIlIlIIlIIlIlIlIllllllIIIIIIllll.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl
         : me.octo.client.IlIIIllIIllIlIIllIIlllIIIllIllllllIIIlIllIlIIlIIlllIIlIlIlIIlIIlIlIlIllllllIIIIIIllll.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl;
   }

   private final void i() {
      this.IlIlIlIIIIIlIllllllIllIIIIllIlIIlIIIlllllIllIIlIIlIIIllIlIlIIllIlIIllIIllllIlIIllIlIl = null;
      this.IIllllIllllIIIIllIIlIllIIlIllIlIlllIlIlIlIIIllIllIllIllIlIIIlllIlllIlIllllIlIIlIIllll = Double.MAX_VALUE;
      this.lIIlIlIlIllIlIIIlllIllllIllIIlllllIlIlIIlIIlIIlIIlllIlllIIllIIlllIIIIIlIIIIIlIlllllIl.f();
   }

   private final void j() {
      this.IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll = null;
      this.llIllIllIllllllIllIlIIIlIllIIlIlIllIllIllIIIllIIlIlIIIllllllllIllIlllllIlIIlIlIlllllI.f();
      this.IIllIlIIIIlIllllllllllIlIIllIIIIllIlIllIlllIIlIIlIIIIIlIlIIlIlIIlIllIllIIIIIllllIlIIl = CollectionsKt.emptyList();
      this.llIIlIIIlIlIlIIIllIlIlllllllllIllIlIlIIIlIlIllIllIIIllIIlllllIIllIlIIlIllllIlIllIlllI = null;
      this.IllIlllIlIIlIlIllIlllIlIlIIIIIIIllllllIIIIIllIIIlIlIllllIlllIllIllllIllllIlllllIllIIl = 0;
      this.i();
   }

   private static NoWhenBranchMatchedException a(NoWhenBranchMatchedException var0) {
      return var0;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static {
      char[] var20 = null; // PX-FIX
   pxClinit: {
      String[] var5 = new String[8];
      int var3 = 0;
      String var2 = "\u0012Ïãq#Ñö\u0084\t:\u007fÂ;\u008cOÅP\f\u0003ô¡Í\u0004áí(\u007f\bô\u0007éIpÖ\u009cd\u0005Þuý\u0005\u0096";
      int var4 = "\u0012Ïãq#Ñö\u0084\t:\u007fÂ;\u008cOÅP\f\u0003ô¡Í\u0004áí(\u007f\bô\u0007éIpÖ\u009cd\u0005Þuý\u0005\u0096".length();
      char var1 = '\b';
      int var8 = -1;

      label52:
      while (true) {
         byte var10000 = 2;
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
                     case 0 -> 88;
                     case 1 -> 58;
                     case 2 -> 23;
                     case 3 -> 108;
                     case 4 -> 43;
                     case 5 -> 51;
                     default -> 112;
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
                     c = var5;
                     d = new String[8];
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

                  var2 = "2÷ê\u008cËµ0Ó\u0005ºQªZ§";
                  var4 = "2÷ê\u008cËµ0Ó\u0005ºQªZ§".length();
                  var1 = '\b';
                  var8 = -1;
            }

            var10000 = 119;
            var10001 = var2.substring(++var8, var8 + var1);
            var10002 = 0;
         }
      }
   }
}

   private static String a(int var0, int var1) {
      int var2 = (var0 ^ -25044) & 65535;
      if (d[var2] == null) {
         char[] var3 = c[var2].toCharArray();

         short var4 = switch (var3[0] & 0xFF) {
            case 0 -> 0;
            case 1 -> 246;
            case 2 -> 188;
            case 3 -> 197;
            case 4 -> 182;
            case 5 -> 46;
            case 6 -> 119;
            case 7 -> 171;
            case 8 -> 59;
            case 9 -> 245;
            case 10 -> 202;
            case 11 -> 102;
            case 12 -> 81;
            case 13 -> 193;
            case 14 -> 216;
            case 15 -> 68;
            case 16 -> 153;
            case 17 -> 235;
            case 18 -> 63;
            case 19 -> 100;
            case 20 -> 127;
            case 21 -> 64;
            case 22 -> 118;
            case 23 -> 149;
            case 24 -> 191;
            case 25 -> 24;
            case 26 -> 73;
            case 27 -> 130;
            case 28 -> 189;
            case 29 -> 34;
            case 30 -> 84;
            case 31 -> 26;
            case 32 -> 252;
            case 33 -> 199;
            case 34 -> 253;
            case 35 -> 215;
            case 36 -> 39;
            case 37 -> 91;
            case 38 -> 82;
            case 39 -> 227;
            case 40 -> 38;
            case 41 -> 228;
            case 42 -> 238;
            case 43 -> 60;
            case 44 -> 128;
            case 45 -> 126;
            case 46 -> 129;
            case 47 -> 186;
            case 48 -> 250;
            case 49 -> 220;
            case 50 -> 157;
            case 51 -> 254;
            case 52 -> 190;
            case 53 -> 40;
            case 54 -> 170;
            case 55 -> 25;
            case 56 -> 205;
            case 57 -> 44;
            case 58 -> 158;
            case 59 -> 156;
            case 60 -> 56;
            case 61 -> 114;
            case 62 -> 30;
            case 63 -> 113;
            case 64 -> 31;
            case 65 -> 16;
            case 66 -> 200;
            case 67 -> 134;
            case 68 -> 74;
            case 69 -> 222;
            case 70 -> 115;
            case 71 -> 35;
            case 72 -> 243;
            case 73 -> 86;
            case 74 -> 151;
            case 75 -> 3;
            case 76 -> 23;
            case 77 -> 154;
            case 78 -> 174;
            case 79 -> 89;
            case 80 -> 196;
            case 81 -> 66;
            case 82 -> 140;
            case 83 -> 101;
            case 84 -> 6;
            case 85 -> 99;
            case 86 -> 32;
            case 87 -> 218;
            case 88 -> 177;
            case 89 -> 166;
            case 90 -> 20;
            case 91 -> 209;
            case 92 -> 97;
            case 93 -> 167;
            case 94 -> 184;
            case 95 -> 229;
            case 96 -> 226;
            case 97 -> 77;
            case 98 -> 122;
            case 99 -> 249;
            case 100 -> 255;
            case 101 -> 58;
            case 102 -> 232;
            case 103 -> 173;
            case 104 -> 18;
            case 105 -> 104;
            case 106 -> 212;
            case 107 -> 214;
            case 108 -> 247;
            case 109 -> 37;
            case 110 -> 54;
            case 111 -> 176;
            case 112 -> 203;
            case 113 -> 57;
            case 114 -> 95;
            case 115 -> 234;
            case 116 -> 45;
            case 117 -> 236;
            case 118 -> 67;
            case 119 -> 87;
            case 120 -> 70;
            case 121 -> 1;
            case 122 -> 172;
            case 123 -> 145;
            case 124 -> 146;
            case 125 -> 208;
            case 126 -> 165;
            case 127 -> 204;
            case 128 -> 136;
            case 129 -> 195;
            case 130 -> 210;
            case 131 -> 51;
            case 132 -> 79;
            case 133 -> 201;
            case 134 -> 83;
            case 135 -> 10;
            case 136 -> 121;
            case 137 -> 161;
            case 138 -> 180;
            case 139 -> 17;
            case 140 -> 251;
            case 141 -> 85;
            case 142 -> 219;
            case 143 -> 108;
            case 144 -> 224;
            case 145 -> 75;
            case 146 -> 150;
            case 147 -> 242;
            case 148 -> 76;
            case 149 -> 2;
            case 150 -> 163;
            case 151 -> 142;
            case 152 -> 141;
            case 153 -> 120;
            case 154 -> 13;
            case 155 -> 106;
            case 156 -> 111;
            case 157 -> 225;
            case 158 -> 9;
            case 159 -> 164;
            case 160 -> 109;
            case 161 -> 41;
            case 162 -> 194;
            case 163 -> 162;
            case 164 -> 198;
            case 165 -> 61;
            case 166 -> 4;
            case 167 -> 192;
            case 168 -> 98;
            case 169 -> 133;
            case 170 -> 211;
            case 171 -> 169;
            case 172 -> 137;
            case 173 -> 152;
            case 174 -> 143;
            case 175 -> 181;
            case 176 -> 206;
            case 177 -> 71;
            case 178 -> 123;
            case 179 -> 231;
            case 180 -> 178;
            case 181 -> 93;
            case 182 -> 52;
            case 183 -> 28;
            case 184 -> 11;
            case 185 -> 185;
            case 186 -> 179;
            case 187 -> 42;
            case 188 -> 207;
            case 189 -> 43;
            case 190 -> 103;
            case 191 -> 144;
            case 192 -> 107;
            case 193 -> 132;
            case 194 -> 159;
            case 195 -> 5;
            case 196 -> 12;
            case 197 -> 230;
            case 198 -> 160;
            case 199 -> 105;
            case 200 -> 110;
            case 201 -> 138;
            case 202 -> 33;
            case 203 -> 241;
            case 204 -> 175;
            case 205 -> 48;
            case 206 -> 221;
            case 207 -> 131;
            case 208 -> 55;
            case 209 -> 53;
            case 210 -> 14;
            case 211 -> 117;
            case 212 -> 78;
            case 213 -> 217;
            case 214 -> 139;
            case 215 -> 36;
            case 216 -> 94;
            case 217 -> 88;
            case 218 -> 69;
            case 219 -> 65;
            case 220 -> 49;
            case 221 -> 187;
            case 222 -> 148;
            case 223 -> 8;
            case 224 -> 239;
            case 225 -> 125;
            case 226 -> 96;
            case 227 -> 223;
            case 228 -> 62;
            case 229 -> 47;
            case 230 -> 233;
            case 231 -> 7;
            case 232 -> 15;
            case 233 -> 50;
            case 234 -> 80;
            case 235 -> 183;
            case 236 -> 90;
            case 237 -> 248;
            case 238 -> 19;
            case 239 -> 72;
            case 240 -> 168;
            case 241 -> 29;
            case 242 -> 135;
            case 243 -> 21;
            case 244 -> 92;
            case 245 -> 240;
            case 246 -> 112;
            case 247 -> 155;
            case 248 -> 27;
            case 249 -> 124;
            case 250 -> 22;
            case 251 -> 244;
            case 252 -> 147;
            case 253 -> 237;
            case 254 -> 116;
            default -> 213;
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

         d[var2] = new String(var3).intern();
      }

      return d[var2];
   }

   private static enum llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll {
      IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl,
      lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII,
      IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl;

      public static IlIIIllIIllIlIIllIIlllIIIllIllllllIIIlIllIlIIlIIlllIIlIlIlIIlIIlIlIlIllllllIIIIIIllll.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll[] a() {
         return (IlIIIllIIllIlIIllIIlllIIIllIllllllIIIlIllIlIIlIIlllIIlIlIlIIlIIlIlIlIllllllIIIIIIllll.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll[])lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI.clone();
      }

      public static IlIIIllIIllIlIIllIIlllIIIllIllllllIIIlIllIlIIlIIlllIIlIlIlIIlIIlIlIlIllllllIIIIIIllll.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll a(
         String var0
      ) {
         return Enum.valueOf(
            IlIIIllIIllIlIIllIIlllIIIllIllllllIIIlIllIlIIlIIlllIIlIlIlIIlIIlIlIlIllllllIIIIIIllll.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll.class,
            var0
         );
      }

      @NotNull
      public static EnumEntries<IlIIIllIIllIlIIllIIlllIIIllIllllllIIIlIllIlIIlIIlllIIlIlIlIIlIIlIlIlIllllllIIIIIIllll.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll> b() {
         return IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII;
      }

      // $VF: Irreducible bytecode was duplicated to produce valid code
      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      private static final llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll[] lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI = new llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll[]{IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl, lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII, IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl};
      private static final EnumEntries<llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll> IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII = kotlin.enums.EnumEntriesKt.enumEntries(lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI);
      // PX-FIX synth restored from jar bytecode
      // PX-FIX synth restored from jar bytecode: anewarray + getstatic*/aastore
      private static me.octo.client.IlIIIllIIllIlIIllIIlllIIIllIllllllIIIlIllIlIIlIIlllIIlIlIlIIlIIlIlIlIllllllIIIIIIllll.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll[] c() {
         me.octo.client.IlIIIllIIllIlIIllIIlllIIIllIllllllIIIlIllIlIIlIIlllIIlIlIlIIlIIlIlIlIllllllIIIIIIllll.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll[] var0 = new me.octo.client.IlIIIllIIllIlIIllIIlllIIIllIllllllIIIlIllIlIIlIIlllIIlIlIlIIlIIlIlIlIllllllIIIIIIllll.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll[3];
         var0[0] = IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl;
         var0[1] = lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII;
         var0[2] = IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl;
         return var0;
      }
   }


  // PX-FIX synth restored from jar bytecode

  // PX-FIX synth restored from jar bytecode: Kotlin default-argument bridge
  public static boolean a(me.octo.client.IlIIIllIIllIlIIllIIlllIIIllIllllllIIIlIllIlIIlIIlllIIlIlIlIIlIIlIlIlIllllllIIIIIIllll p0, net.minecraft.core.BlockPos p1, java.lang.Integer p2, int p3, java.lang.Object p4) {
    if (me.octo.client.IllIllllIlIllIIIlIlIlIllllllllIlIlIIllIIIIIllllIIlllIllIlIlIIIIIlIlllIlllIllIIlllllll.l() == null) {
      // The original ireturn narrows (p3 & 2) to a boolean by preserving bit zero.
      return ((p3 & 2) & 1) != 0;
    }
    if ((p3 & 2) != 0) {
      p2 = null;
    }
    return p0.a(p1, p2);
  }
}
