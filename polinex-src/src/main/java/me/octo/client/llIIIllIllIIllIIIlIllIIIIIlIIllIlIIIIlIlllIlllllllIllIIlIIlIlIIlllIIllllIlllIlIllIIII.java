package me.octo.client;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref.BooleanRef;
import kotlin.jvm.internal.Ref.ObjectRef;
import me.octo.client.utils.lIIlIIlllIllIlIIIlIlIIlIlIIllllIIIIlIlIllIlllllllIIllIlllIIllIllIlIlIIllIllIlIIllIlII;
import me.octo.client.utils.lIIllIIIlllIIIlIIIIllllllIIlllIIllllIIIllllllllIIlIIIlllIllllIlllIllIIIIIIllIIIlllIlI;
import me.octo.client.utils.lIllIIlIlIlIlllllIlIIIIlIIlllllllIlllIllIIIlllIIlIIlIllllllllIlIlIlllIlIIIIllIlIIIllI;
import me.octo.client.utils.player.IllIIlIIIIlIIIlIlIlllllIIIIlllllIlIllIllIIllIIlllIllllIIIlIIIllIIlIIIIllIlIlIIIlllIll;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class llIIIllIllIIllIIIlIllIIIIIlIIllIlIIIIlIlllIlllllllIllIIlIIlIlIIlllIIllllIlllIlIllIIII {
   public static me.octo.client.PXDyn Object = null; // PX-FIX missing field

   @NotNull
   private BlockPos IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl;
   @NotNull
   private lIIIIllIIIlIIIlllIlllIIlIIIlIlIIllIIllIllIlIIIIlIllIIlIIllllllIllIIlIIIlIlIllIllllllI lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII;
   private final int IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl;
   private final int lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI;
   @NotNull
   private final Minecraft IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII;
   @NotNull
   private final IIIIIIIIlIlIIIllIlllIIIIlIIIIllIIllIlIIlIIllIlIlIllIIIllIlllIllIlIIlllIIIlIIIIIlllIIl IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI;
   private final int IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll;
   @NotNull
   private final HashSet<BlockPos> lIlIIllIIIIIIIIlIllIllIllIIIlIlllIlIlIllIlIIlllIllIIIllllllIlIlIIlIIIllIIIlIIlIIIIlll;
   @NotNull
   private BlockPos IlIIlllIllIIlIlllIlIIlIIlIIIlllIIIllIlIllllllIlllIIIIIIlIlIIIIllIIlllIIlIlIIIIlllllII;
   @NotNull
   private BlockPos llIllIllIllllllIllIlIIIlIllIIlIlIllIllIllIIIllIIlIlIIIllllllllIllIlllllIlIIlIlIlllllI;
   @NotNull
   private final lIIllIIIlllIIIlIIIIllllllIIlllIIllllIIIllllllllIIlIIIlllIllllIlllIllIIIIIIllIIIlllIlI lIIIIIIlllIlllllIlllIllIIIlIlllIllIlIllIIIlllIlIllIlIllllllIIlIIlIlllIIIlIIIlIIlIlIIl;
   @Nullable
   private lIlIIllllIIIIIIIIlllIIllllIIIllllllIlIIIIIlIlIIIlIlIIllIIIIIIlllllIlIlllIllIIllIIlIII lllIlIIIIIllIIIIlllIlllIIIlllIllllIIIlIIlIlIIlllIIIIIlIllIlIlIlllIlIIlllIIlIlIIlllIlI;
   @Nullable
   private llIIlIllIIlIlllllIIlIIIIIIllIIIlIIIlIlllIIIIlIlllllllIlIIlIlIlIIlIlIlllIlIIlllIIIlllI lIIlIlIlIllIlIIIlllIllllIllIIlllllIlIlIIlIIlIIlIIlllIlllIIllIIlllIIIIIlIIIIIlIlllllIl;
   @NotNull
   private ArrayList<AABB> lIlIIIlIlIllllIlIIllIIllIIIIllllIIlIIlllIlIIIlIIlIIIlllIlIllIIlIllllIIIlIlIllIIllIlll;
   @NotNull
   private final HashSet<BlockPos> IIllIlIIIIlIllllllllllIlIIllIIIIllIlIllIlllIIlIIlIIIIIlIlIIlIlIIlIllIllIIIIIllllIlIIl;
   @NotNull
   private final lIIllIIIlllIIIlIIIIllllllIIlllIIllllIIIllllllllIIlIIIlllIllllIlllIllIIIIIIllIIIlllIlI llIIlIIIlIlIlIIIllIlIlllllllllIllIlIlIIIlIlIllIllIIIllIIlllllIIllIlIIlIllllIlIllIlllI;
   @NotNull
   private Vec3 IllIlllIlIIlIlIllIlllIlIlIIIIIIIllllllIIIIIllIIIlIlIllllIlllIllIllllIllllIlllllIllIIl;
   @NotNull
   private lIIllIIIlllIIIlIIIIllllllIIlllIIllllIIIllllllllIIlIIIlllIllllIlllIllIIIIIIllIIIlllIlI IlIlIlIIIIIlIllllllIllIIIIllIlIIlIIIlllllIllIIlIIlIIIllIlIlIIllIlIIllIIllllIlIIllIlIl;
   @NotNull
   private final lIIllIIIlllIIIlIIIIllllllIIlllIIllllIIIllllllllIIlIIIlllIllllIlllIllIIIIIIllIIIlllIlI IIllllIllllIIIIllIIlIllIIlIllIlIlllIlIlIlIIIllIllIllIllIlIIIlllIlllIlIllllIlIIlIIllll;
   @NotNull
   private final lIIllIIIlllIIIlIIIIllllllIIlllIIllllIIIllllllllIIlIIIlllIllllIlllIllIIIIIIllIIIlllIlI IIllIlIlIlIIlIIIlIIIIlIlIllllIlIlIIIIlIIlIIlIIlllIllllllIlIIIlIllIllIlllIlIllIllIllIl;
   private final double llIIllIIllIlIIlIIllllIlIlIIllIlIIIlIIlIIIIlIIIIllIllllIIlIIlllIllIllIlIllIIlllIlIlIlI;
   @NotNull
   private final lIIllIIIlllIIIlIIIIllllllIIlllIIllllIIIllllllllIIlIIIlllIllllIlllIllIIIIIIllIIIlllIlI IllIIlllIIIlllllIlIIIllllIllIIlIIIIIlIIIIIIlIlllllllIIIlllIIllllIlIlIlIIlIlIIlllIllll;
   private boolean lllllIllllIlIIIIIIlllIIllllllIlIlIIlIIllIIlllllIIlIIIIIIlllllIIllllllllIIIlllIlllllll;
   @NotNull
   private final lIIllIIIlllIIIlIIIIllllllIIlllIIllllIIIllllllllIIlIIIlllIllllIlllIllIIIIIIllIIIlllIlI llllllIIIlIlIIIllllIIIIllIIlIlIlIIIlIIlIlIIIlllIlIllIlllIIllIlIIIIIllIlIlIlIlllllllIl;
   private boolean lIIIIIllIllIllIllllIIlllIlIlllIIIlIllIlIlIIIIIIIIlIIllllIIIIIIIllIlIlIIIlIlIllIllIlll;
   private static String[] a;
   private static String[] b;

   public llIIIllIllIIllIIIlIllIIIIIlIIllIlIIIIlIlllIlllllllIllIIlIIlIlIIlllIIllllIlllIlIllIIII(
      @NotNull BlockPos var1, @NotNull lIIIIllIIIlIIIlllIlllIIlIIIlIlIIllIIllIllIlIIIIlIllIIlIIllllllIllIIlIIIlIlIllIllllllI var2
   ) {
      short var10001 = 26610;
      short var10002 = 2963;
      Intrinsics.checkNotNullParameter(var1, "startPos");
      var10001 = 26586;
      var10002 = 8228;
      Intrinsics.checkNotNullParameter(var2, "directionData");
      super();
      this.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl = var1;
      this.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII = var2;
      this.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl = 5;
      this.lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI = 9;
      Minecraft var4 = Minecraft.getInstance();
      short var10003 = 26592;
      short var10004 = 19486;
      Intrinsics.checkNotNullExpressionValue(var4, "getInstance(...)");
      this.IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII = var4;
      this.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI = new IIIIIIIIlIlIIIllIlllIIIIlIIIIllIIllIlIIlIIllIlIlIllIIIllIlllIllIlIIlllIIIlIIIIIlllIIl();
      this.IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll = this.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl
         .getY();
      this.lIlIIllIIIIIIIIlIllIllIllIIIlIlllIlIlIllIlIIlllIllIIIllllllIlIlIIlIIIllIIIlIIlIIIIlll = new HashSet<>();
      this.IlIIlllIllIIlIlllIlIIlIIlIIIlllIIIllIlIllllllIlllIIIIIIlIlIIIIllIIlllIIlIlIIIIlllllII = this.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl;
      this.llIllIllIllllllIllIlIIIlIllIIlIlIllIllIllIIIllIIlIlIIIllllllllIllIlllllIlIIlIlIlllllI = this.a(0.0F);
      this.lIIIIIIlllIlllllIlllIllIIIlIlllIllIlIllIIIlllIlIllIlIllllllIIlIIlIlllIIIlIIIlIIlIlIIl = new lIIllIIIlllIIIlIIIIllllllIIlllIIllllIIIllllllllIIlIIIlllIllllIlllIllIIIIIIllIIIlllIlI();
      this.lIlIIIlIlIllllIlIIllIIllIIIIllllIIlIIlllIlIIIlIIlIIIlllIlIllIIlIllllIIIlIlIllIIllIlll = new ArrayList<>();
      this.IIllIlIIIIlIllllllllllIlIIllIIIIllIlIllIlllIIlIIlIIIIIlIlIIlIlIIlIllIllIIIIIllllIlIIl = new HashSet<>();
      this.llIIlIIIlIlIlIIIllIlIlllllllllIllIlIlIIIlIlIllIllIIIllIIlllllIIllIlIIlIllllIlIllIlllI = new lIIllIIIlllIIIlIIIIllllllIIlllIIllllIIIllllllllIIlIIIlllIllllIlllIllIIIIIIllIIIlllIlI();
      this.IllIlllIlIIlIlIllIlllIlIlIIIIIIIllllllIIIIIllIIIlIlIllllIlllIllIllllIllllIlllllIllIIl = new Vec3(0.0, 0.0, 0.0);
      this.IlIlIlIIIIIlIllllllIllIIIIllIlIIlIIIlllllIllIIlIIlIIIllIlIlIIllIlIIllIIllllIlIIllIlIl = new lIIllIIIlllIIIlIIIIllllllIIlllIIllllIIIllllllllIIlIIIlllIllllIlllIllIIIIIIllIIIlllIlI();
      this.IIllllIllllIIIIllIIlIllIIlIllIlIlllIlIlIlIIIllIllIllIllIlIIIlllIlllIlIllllIlIIlIIllll = new lIIllIIIlllIIIlIIIIllllllIIlllIIllllIIIllllllllIIlIIIlllIllllIlllIllIIIIIIllIIIlllIlI();
      this.IIllIlIlIlIIlIIIlIIIIlIlIllllIlIlIIIIlIIlIIlIIlllIllllllIlIIIlIllIllIlllIlIllIllIllIl = new lIIllIIIlllIIIlIIIIllllllIIlllIIllllIIIllllllllIIlIIIlllIllllIlllIllIIIIIIllIIIlllIlI();
      this.llIIllIIllIlIIlIIllllIlIlIIllIlIIIlIIlIIIIlIIIIllIllllIIlIIlllIllIllIlIllIIlllIlIlIlI = 0.25;
      this.IllIIlllIIIlllllIlIIIllllIllIIlIIIIIlIIIIIIlIlllllllIIIlllIIllllIlIlIlIIlIlIIlllIllll = new lIIllIIIlllIIIlIIIIllllllIIlllIIllllIIIllllllllIIlIIIlllIllllIlllIllIIIIIIllIIIlllIlI();
      this.llllllIIIlIlIIIllllIIIIllIIlIlIlIIIlIIlIlIIIlllIlIllIlllIIllIlIIIIIllIlIlIlIlllllllIl = new lIIllIIIlllIIIlIIIIllllllIIlllIIllllIIIllllllllIIlIIIlllIllllIlllIllIIIIIIllIIIlllIlI();
   }

   @NotNull
   public final lIIIIllIIIlIIIlllIlllIIlIIIlIlIIllIIllIllIlIIIIlIllIIlIIllllllIllIIlIIIlIlIllIllllllI a() {
      return this.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII;
   }

   public final void a(@NotNull lIIIIllIIIlIIIlllIlllIIlIIIlIlIIllIIllIllIlIIIIlIllIIlIIllllllIllIIlIIIlIlIllIllllllI var1) {
      short var10001 = 26612;
      short var10002 = 15464;
      Intrinsics.checkNotNullParameter(var1, "<set-?>");
      this.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII = var1;
   }

   public final int b() {
      return this.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl;
   }

   public final int c() {
      return this.IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll;
   }

   @NotNull
   public final BlockPos d() {
      return this.IlIIlllIllIIlIlllIlIIlIIlIIIlllIIIllIlIllllllIlllIIIIIIlIlIIIIllIIlllIIlIlIIIIlllllII;
   }

   public final void a(@NotNull BlockPos var1) {
      short var10001 = 26619;
      short var10002 = 6500;
      Intrinsics.checkNotNullParameter(var1, "<set-?>");
      this.IlIIlllIllIIlIlllIlIIlIIlIIIlllIIIllIlIllllllIlllIIIIIIlIlIIIIllIIlllIIlIlIIIIlllllII = var1;
   }

   @Nullable
   public final lIlIIllllIIIIIIIIlllIIllllIIIllllllIlIIIIIlIlIIIlIlIIllIIIIIIlllllIlIlllIllIIllIIlIII e() {
      return this.lllIlIIIIIllIIIIlllIlllIIIlllIllllIIIlIIlIlIIlllIIIIIlIllIlIlIlllIlIIlllIIlIlIIlllIlI;
   }

   public final void a(@Nullable lIlIIllllIIIIIIIIlllIIllllIIIllllllIlIIIIIlIlIIIlIlIIllIIIIIIlllllIlIlllIllIIllIIlIII var1) {
      this.lllIlIIIIIllIIIIlllIlllIIIlllIllllIIIlIIlIlIIlllIIIIIlIllIlIlIlllIlIIlllIIlIlIIlllIlI = var1;
   }

   @Nullable
   public final llIIlIllIIlIlllllIIlIIIIIIllIIIlIIIlIlllIIIIlIlllllllIlIIlIlIlIIlIlIlllIlIIlllIIIlllI f() {
      return this.lIIlIlIlIllIlIIIlllIllllIllIIlllllIlIlIIlIIlIIlIIlllIlllIIllIIlllIIIIIlIIIIIlIlllllIl;
   }

   public final void a(@Nullable llIIlIllIIlIlllllIIlIIIIIIllIIIlIIIlIlllIIIIlIlllllllIlIIlIlIlIIlIlIlllIlIIlllIIIlllI var1) {
      this.lIIlIlIlIllIlIIIlllIllllIllIIlllllIlIlIIlIIlIIlIIlllIlllIIllIIlllIIIIIlIIIIIlIlllllIl = var1;
   }

   @NotNull
   public final ArrayList<AABB> g() {
      return this.lIlIIIlIlIllllIlIIllIIllIIIIllllIIlIIlllIlIIIlIIlIIIlllIlIllIIlIllllIIIlIlIllIIllIlll;
   }

   public final void a(@NotNull ArrayList<AABB> var1) {
      short var10001 = 26612;
      short var10002 = 15464;
      Intrinsics.checkNotNullParameter(var1, "<set-?>");
      this.lIlIIIlIlIllllIlIIllIIllIIIIllllIIlIIlllIlIIIlIIlIIIlllIlIllIIlIllllIIIlIlIllIIllIlll = var1;
   }

   @NotNull
   public final lIIllIIIlllIIIlIIIIllllllIIlllIIllllIIIllllllllIIlIIIlllIllllIlllIllIIIIIIllIIIlllIlI h() {
      return this.llIIlIIIlIlIlIIIllIlIlllllllllIllIlIlIIIlIlIllIllIIIllIIlllllIIllIlIIlIllllIlIllIlllI;
   }

   public final void a(
      @NotNull Vec3 param1,
      @NotNull Vec3 param2,
      @NotNull lIIIIllIIIlIIIlllIlllIIlIIIlIlIIllIIllIllIlIIIIlIllIIlIIllllllIllIIlIIIlIlIllIllllllI param3,
      boolean param4
   ) {
      Intrinsics.checkNotNullParameter(param1, "currentPosition");
      int[] guard = IIIIIIIIlIlIIIllIlllIIIIlIIIIllIIllIlIIlIIllIlIlIllIIIllIlllIllIlIIlllIIIlIIIIIlllIIl.d();
      Intrinsics.checkNotNullParameter(param2, "forwardPosition");
      Intrinsics.checkNotNullParameter(param3, "moveDirectionData");

      Vec3 target = lIllIIlIlIlIlllllIlIIIIlIIlllllllIlllIllIIIlllIIlIIlIllllllllIlIlIlllIlIIIIllIlIIIllI.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.g(this.IlIIlllIllIIlIlllIlIIlIIlIIIlllIIIllIlIllllllIlllIIIIIIlIlIIIIllIIlllIIlIlIIIIlllllII);
      Vec3 current = lIllIIlIlIlIlllllIlIIIIlIIlllllllIlllIllIIIlllIIlIIlIllllllllIlIlIlllIlIIIIllIlIIIllI.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.g(IllIIlIIIIlIIIlIlIlllllIIIIlllllIlIllIllIIllIIlllIllllIIIlIIIllIIlIIIIllIlIlIIIlllIll.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.s());
      boolean advanced = false;
      while (me.octo.client.utils.IlIIIllIllIIIIIIIIllIIIIIlIlIIIlIllIlllIlIlIlIIIllIlIIIlIIlIlIllIllIIlllIlllIllllIlIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.d(target, current) < 2.25) {
         this.lIlIIllIIIIIIIIlIllIllIllIIIlIlllIlIlIllIlIIlllIllIIIllllllIlIlIIlIIIllIIIlIIlIIIIlll.add(this.IlIIlllIllIIlIlllIlIIlIIlIIIlllIIIllIlIllllllIlllIIIIIIlIlIIIIllIIlllIIlIlIIIIlllllII);
         BlockPos next = this.IlIIlllIllIIlIlllIlIIlIIlIIIlllIIIllIlIllllllIlllIIIIIIlIlIIIIllIIlllIIlIlIIIIlllllII.offset(this.llIllIllIllllllIllIlIIIlIllIIlIlIllIllIllIIIllIIlIlIIIllllllllIllIlllllIlIIlIlIlllllI);
         Intrinsics.checkNotNullExpressionValue(next, "offset(...)");
         this.IlIIlllIllIIlIlllIlIIlIIlIIIlllIIIllIlIllllllIlllIIIIIIlIlIIIIllIIlllIIlIlIIIIlllllII = next;
         target = lIllIIlIlIlIlllllIlIIIIlIIlllllllIlllIllIIIlllIIlIIlIllllllllIlIlIlllIlIIIIllIlIIIllI.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.g(this.IlIIlllIllIIlIlllIlIIlIIlIIIlllIIIllIlIllllllIlllIIIIIIlIlIIIIllIIlllIIlIlIIIIlllllII);
         advanced = true;
         if (guard == null) {
            break;
         }
      }

      if (guard != null) {
         if (!advanced) {
            var player = this.IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII.player;
            Intrinsics.checkNotNull(player);
            if (player.onGround()) {
               BlockPos probe = this.IlIIlllIllIIlIlllIlIIlIIlIIIlllIIIllIlIllllllIlllIIIIIIlIlIIIIllIIlllIIlIlIIIIlllllII;
               for (int i = 0; i < 6; i++) {
                  probe = probe.offset(this.llIllIllIllllllIllIlIIIlIllIIlIlIllIllIllIIIllIIlIlIIIllllllllIllIlllllIlIIlIlIlllllI);
                  Intrinsics.checkNotNullExpressionValue(probe, "offset(...)");
                  if (me.octo.client.utils.IlIIIllIllIIIIIIIIllIIIIIlIlIIIlIllIlllIlIlIlIIIllIlIIIlIIlIlIllIllIIlllIlllIllllIlIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.a(lIllIIlIlIlIlllllIlIIIIlIIlllllllIlllIllIIIlllIIlIIlIllllllllIlIlIlllIlIIIIllIlIIIllI.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.g(probe), false) < 2.25) {
                     this.lIlIIllIIIIIIIIlIllIllIllIIIlIlllIlIlIllIlIIlllIllIIIllllllIlIlIIlIIIllIIIlIIlIIIIlll.add(this.IlIIlllIllIIlIlllIlIIlIIlIIIlllIIIllIlIllllllIlllIIIIIIlIlIIIIllIIlllIIlIlIIIIlllllII);
                     BlockPos next = probe.offset(this.llIllIllIllllllIllIlIIIlIllIIlIlIllIllIllIIIllIIlIlIIIllllllllIllIlllllIlIIlIlIlllllI);
                     Intrinsics.checkNotNullExpressionValue(next, "offset(...)");
                     this.IlIIlllIllIIlIlllIlIIlIIlIIIlllIIIllIlIllllllIlllIIIIIIlIlIIIIllIIlllIIlIlIIIIlllllII = next;
                     break;
                  }
               }
            }
         }
         this.lIIlIlIlIllIlIIIlllIllllIllIIlllllIlIlIIlIIlIIlIIlllIlllIIllIIlllIIIIIlIIIIIlIlllllIl = null;
      }

      if (param4 && (guard != null || advanced)) {
         this.lllIlIIIIIllIIIIlllIlllIIIlllIllllIIIlIIlIlIIlllIIIIIlIllIlIlIlllIlIIlllIIlIlIIlllIlI = null;
         if (guard != null && this.lIIIIIIlllIlllllIlllIllIIIlIlllIllIlIllIIIlllIlIllIlIllllllIIlIIlIlllIIIlIIIlIIlIlIIl.a(Integer.valueOf(240))) {
            Pair<IllIIlIllIIIllIlIIlIIIlllllllllIIIIIIIIIlIlllIIIlIlIIIlIlIIlllIIIlIllllIIlIlIIlIlllIl, BlockPos> hit = this.i();
            if (hit != null) {
               IllIIlIllIIIllIlIIlIIIlllllllllIIIIIIIIIlIlllIIIlIlIIIlIlIIlllIIIlIllllIIlIlIIlIlllIl obstruction = hit.component1();
               BlockPos pos = hit.component2();
               String title = "Powder Macro";
               String message = switch (obstruction.ordinal()) {
                  case 1 -> "Detected: Open air area";
                  case 0 -> "Detected: Big air gap infront";
                  case 5 -> "Detected: Border of the selected area";
                  case 3 -> "Detected: Bedrock wall";
                  case 4 -> "Detected: Structure in the way";
                  case 2 -> "Detected: Vein in the way";
                  default -> throw new NoWhenBranchMatchedException();
               };
               me.octo.client.utils.IllIIlIllIIlIIlIIllIllllIlllIIIIlIllllIlIllllIIIllllIllIIlIllIIlllllllIIIlllIIIlIllII.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.b(5000L, title, message, me.octo.client.utils.IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII);
               this.a(obstruction, pos);
            }
            this.lIIIIIIlllIlllllIlllIllIIIlIlllIllIlIllIIIlllIlIllIlIllllllIIlIIlIlllIIIlIIIlIIlIlIIl.f();
         }
      }
      llIIlIllIIlIlllllIIlIIIIIIllIIIlIIIlIlllIIIIlIlllllllIlIIlIlIlIIlIlIlllIlIIlllIIIlllI result = this.a(param1, param2, param3);
      if (guard != null && result.f() == lllIlIIllIlIIIIIllllIllIlllllIlIIIIIIlIlIllIIlIIlllIllIlllllIIIIIIlIIIIIlIllllIlllIll.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl) {
         this.lIIlIlIlIllIlIIIlllIllllIllIIlllllIlIlIIlIIlIIlIIlllIlllIIllIIlllIIIIIlIIIIIlIlllllIl = result;
      }
   }

   private final llIIlIllIIlIlllllIIlIIIIIIllIIIlIIIlIlllIIIIlIlllllllIlIIlIlIlIIlIlIlllIlIIlllIIIlllI a(
      Vec3 param1, Vec3 param2, lIIIIllIIIlIIIlllIlllIIlIIIlIlIIllIIllIllIlIIIIlIllIIlIIllllllIllIIlIIIlIlIllIllllllI param3
   ) {
      int[] guard = IIIIIIIIlIlIIIllIlllIIIIlIIIIllIIllIlIIlIIllIlIlIllIIIllIlllIllIlIIlllIIIlIIIIIlllIIl.d();
      ArrayList<String> directions = new ArrayList<>();
      var rotation = me.octo.client.utils.player.lIlIIIlIlIllllllIllllIIIIllIlllIIllIlllIlIIllIlllllllIllIIIIlIIIIIIIIllllIIIlllIlIlII.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.a(param2);
      lIIIIllIIIlIIIlllIlllIIlIIIlIlIIllIIllIllIlIIIIlIllIIlIIllllllIllIIlIIIlIlIllIllllllI facing = new lIIIIllIIIlIIIlllIlllIIlIIIlIlIIllIIllIllIlIIIIlIllIIlIIllllllIllIIlIIIlIlIllIllllllI(rotation.a());
      var player = this.IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII.player;
      Intrinsics.checkNotNull(player);
      Vec3 start = me.octo.client.utils.player.IIlllIlIIIlllllllIIlllllIIIlIIllIIlllIlllllIIlIllllIIlllIIllllIIlIlIllllIllIlllllIlll.a((Entity)player).add(0.0, 0.01, 0.0);
      Intrinsics.checkNotNullExpressionValue(start, "add(...)");
      double delta = me.octo.client.utils.IlIIIllIllIIIIIIIIllIIIIIlIlIIIlIllIlllIlIlIlIIIllIlIIIlIIlIlIllIllIIlllIlllIllllIlIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.a(this.IllIlllIlIIlIlIllIlllIlIlIIIIIIIllllllIIIIIllIIIlIlIllllIlllIllIllllIllllIlllllIllIIl, start);
      boolean nearby;
      if (guard != null) {
         if (delta > 1.0) {
            this.IlIlIlIIIIIlIllllllIllIIIIllIlIIlIIIlllllIllIIlIIlIIIllIlIlIIllIlIIllIIllllIlIIllIlIl.f();
            this.IllIlllIlIIlIlIllIlllIlIlIIIIIIIllllllIIIIIllIIIlIlIllllIlllIllIllllIllllIlllllIllIIl = start;
         }
         nearby = this.a(start, facing, 3);
      } else {
         nearby = delta != 1.0;
      }
      boolean next = this.a(start, facing);
      boolean follow = !nearby;
      if (guard != null) {
         if (nearby && !next && this.IllIIlllIIIlllllIlIIIllllIllIIlIIIIIlIIIIIIlIlllllllIIIlllIIllllIlIlIlIIlIlIIlllIllll.a(Integer.valueOf(2000)) || this.IIllllIllllIIIIllIIlIllIIlIllIlIlllIlIlIlIIIllIllIllIllIlIIIlllIlllIlIllllIlIIlIIllll.a(Integer.valueOf(2000))) {
            player = this.IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII.player;
            Intrinsics.checkNotNull(player);
            if (player.horizontalCollision) {
               this.IllIIlllIIIlllllIlIIIllllIllIIlIIIIIlIIIIIIlIlllllllIIIlllIIllllIlIlIlIIlIlIIlllIllll.f();
               this.lllllIllllIlIIIIIIlllIIllllllIlIlIIlIIllIIlllllIIlIIIIIIlllllIIllllllllIIIlllIlllllll = true;
               this.lIIIIIllIllIllIllllIIlllIlIlllIIIlIllIlIlIIIIIIIIlIIllllIIIIIIIllIlIlIIIlIlIllIllIlll = false;
            }
         }
         if (this.IlIlIlIIIIIlIllllllIllIIIIllIlIIlIIIlllllIllIIlIIlIIIllIlIlIIllIlIIllIIllllIlIIllIlIl.a(Integer.valueOf(5000))) {
            this.llllllIIIlIlIIIllllIIIIllIIlIlIlIIIlIIlIlIIIlllIlIllIlllIIllIlIIIIIllIlIlIlIlllllllIl.f();
            this.lIIIIIllIllIllIllllIIlllIlIlllIIIlIllIlIlIIIIIIIIlIIllllIIIIIIIllIlIlIIIlIlIllIllIlll = true;
         }
         if (this.lllllIllllIlIIIIIIlllIIllllllIlIlIIlIIllIIlllllIIlIIIIIIlllllIIllllllllIIIlllIlllllll && !this.IllIIlllIIIlllllIlIIIllllIllIIlIIIIIlIIIIIIlIlllllllIIIlllIIllllIlIlIlIIlIlIIlllIllll.a(Integer.valueOf(400))) {
            directions.add("backward");
            follow = false;
         } else if (this.lIIIIIllIllIllIllllIIlllIlIlllIIIlIllIlIlIIIIIIIIlIIllllIIIIIIIllIlIlIIIlIlIllIllIlll && !this.llllllIIIlIlIIIllllIIIIllIIlIlIlIIIlIIlIlIIIlllIlIllIlllIIllIlIIIIIllIlIlIlIlllllllIl.a(Integer.valueOf(350))) {
            directions.add("forward");
            follow = false;
         }
      }
      if (follow) {
         for (String direction : me.octo.client.utils.player.pathfinder.IIlllIlIIIlllllllIIlllllIIIlIIllIIlllIlllllIIlIllllIIlllIIllllIIlIlIllllIllIlllllIlll.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.a(CollectionsKt.listOf(param2), 1)) {
            directions.add(direction);
            if (guard == null) {
               break;
            }
         }
      }

      ObjectRef<BlockPos> target = new ObjectRef<>();
      BooleanRef close = new BooleanRef();
      Vec3 step = facing.b().scale(0.2);
      step = new Vec3(step.x, 0.0, step.z);
      Vec3 right = facing.d().scale(0.3);
      right = new Vec3(right.x, 0.0, right.z);
      Vec3 left = facing.c().scale(0.3);
      left = new Vec3(left.x, 0.0, left.z);
      if (guard != null) {
         BlockPos hit = this.a(start, step);
         if (hit != null) {
            a(this, target, close, hit);
         }
         if (target.element == null) {
            Vec3 side = start.add(right);
            Intrinsics.checkNotNullExpressionValue(side, "add(...)");
            hit = this.a(side, step);
            if (hit != null) {
               a(this, target, close, hit);
            }
         }
      }
      if (target.element == null) {
         Vec3 side = start.add(left);
         Intrinsics.checkNotNullExpressionValue(side, "add(...)");
         BlockPos hit = this.a(side, step);
         if (hit != null) {
            a(this, target, close, hit);
         }
      }
      if (guard != null && !close.element) {
         this.llIIlIIIlIlIlIIIllIlIlllllllllIllIlIlIIIlIlIllIllIIIllIIlllllIIllIlIIlIllllIlIllIlllI.f();
      }

      player = this.IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII.player;
      Intrinsics.checkNotNull(player);
      boolean water = player.isUnderWater();
      boolean hold = true;
      if (guard != null) {
         if (water) {
            hold = false;
         } else {
            player = this.IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII.player;
            Intrinsics.checkNotNull(player);
            if (player.isInLava()) {
               hold = false;
            }
         }
      }
      boolean first = me.octo.client.utils.player.llIIlllIIllIlllllllIllIlIIIIllllllIlIlIIllllllIllllIIIIlIIIlllllIlllIlIIlIlIllIIIlIIl.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.x();
      if (guard != null && (first || me.octo.client.utils.player.llIIlllIIllIlllllllIllIlIIIIllllllIlIlIIllllllIllllIIIIlIIIlllllIlllIlIIlIlIllIIIlIIl.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.y())) {
         hold = false;
      }
      boolean ahead = this.a(start, facing, 7);
      if (guard == null) {
         hold = ahead;
      } else {
         if (!ahead) {
            hold = false;
         }
         player = this.IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII.player;
         Intrinsics.checkNotNull(player);
         if ((double)player.getSpeed() < 0.2) {
            hold = false;
         }
         if (!hold || !this.IIllIlIlIlIIlIIIlIIIIlIlIllllIlIlIIIIlIIlIIlIIlllIllllllIlIIIlIllIllIlllIlIllIllIllIl.a(Integer.valueOf(200))) {
            directions.add("forward");
            directions.add("sprint");
            if (!hold) {
               this.IIllIlIlIlIIlIIIlIIIIlIlIllllIlIlIIIIlIIlIIlIIlllIllllllIlIIIlIllIllIlllIlIllIllIllIl.f();
            }
            hold = false;
         }
      }

      var hit = this.IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII.hitResult;
      net.minecraft.world.phys.BlockHitResult blockHit = guard == null || hit instanceof net.minecraft.world.phys.BlockHitResult
         ? (net.minecraft.world.phys.BlockHitResult)hit : null;
      BlockPos pos = blockHit == null ? null : blockHit.getBlockPos();
      boolean differentHeight;
      if (guard == null) {
         differentHeight = (pos.getY() & 1) != 0;
      } else {
         differentHeight = pos == null || pos.getY() != IllIIlIIIIlIIIlIlIlllllIIIIlllllIlIllIllIIllIIlllIllllIIIlIIIllIIlIIIIllIlIlIIIlllIll.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.s().getY();
      }
      boolean forward = directions.contains("forward");
      if (guard != null && forward && directions.contains("backward")) {
         ArrayList<String> filtered = new ArrayList<>();
         for (String direction : directions) {
            if (!Intrinsics.areEqual(direction, "forward")) {
               filtered.add(direction);
            }
         }
         directions = CollectionsKt.toCollection(filtered, new ArrayList<>());
      }
      if (guard == null ? forward : !directions.isEmpty()) {
         this.IIllllIllllIIIIllIIlIllIIlIllIlIlllIlIlIlIIIllIllIllIllIlIIIlllIlllIlIllllIlIIlIIllll.f();
      }
      return new llIIlIllIIlIlllllIIlIIIIIIllIIIlIIIlIlllIIIIlIlllllllIlIIlIlIlIIlIlIlllIlIIlllIIIlllI(new ArrayList<>(), directions, hold, differentHeight, target.element, lllIlIIllIlIIIIIllllIllIlllllIlIIIIIIlIlIllIIlIIlllIllIlllllIIIIIIlIIIIIlIllllIlllIll.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl);
   }
   private final boolean a(Vec3 var1, lIIIIllIIIlIIIlllIlllIIlIIIlIlIIllIIllIllIlIIIIlIllIIlIIllllllIllIIlIIIlIlIllIllllllI var2, int var3) {
      int[] var10000 = IIIIIIIIlIlIIIllIlllIIIIlIIIIllIIllIlIIlIIllIlIlIllIIIllIlllIllIlIIlllIIIlIIIIIlllIIl.d();
      Vec3[] var6 = new Vec3[]{var1, null, null};
      int[] var4 = var10000;
      Vec3 var10002 = var1.add(var2.c().scale(0.2));
      short var10004 = 26595;
      short var10005 = 22034;
      Intrinsics.checkNotNullExpressionValue(var10002, "add(...)");
      var6[1] = var10002;
      var10002 = var1.add(var2.d().scale(0.2));
      var10004 = 26595;
      var10005 = 22034;
      Intrinsics.checkNotNullExpressionValue(var10002, "add(...)");
      var6[2] = var10002;
      Iterator var5 = CollectionsKt.listOf(var6).iterator();

      label44:
      while (true) {
         int var12 = ((var5.hasNext()) ? 1 : 0);

         while (var12 != 0) {
            Vec3 var11 = (Vec3)var5.next();
            Vec3 var7 = var11;
            int var8 = 0;

            label40:
            while (true) {
               var12 = var8;
               if (var4 == null) {
                  break;
               }

               if (var8 > var3) {
                  continue label44;
               }

               do {
                  ClientLevel var13 = this.IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII.level;
                  Intrinsics.checkNotNull(this.IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII.level);
                  Block var14 = var13.getBlockState(BlockPos.containing(var7)).getBlock();
                  short var18 = 26579;
                  short var10003 = -2244;
                  Intrinsics.checkNotNullExpressionValue(var14, "getBlock(...)");
                  Block var9 = var14;
                  int var15;
                  if (lIIllIIIIIlIIlIIIIlIllllllIlllIlIlIllIIllIIIllIIIIlIlIlllIIllIIIlllIIIlIlIIIIllIIlllI.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl
                     .a()
                     .contains(var9)) {
                     try {
                        var15 = 1;
                        if (var4 != null) {
                           return true;
                        }
                     } catch (NoWhenBranchMatchedException var10) {
                        throw (RuntimeException)a(var10);
                     }
                  } else {
                     Vec3 var16 = var7.add(var2.b());
                     short var19 = 26595;
                     var10003 = 22034;
                     Intrinsics.checkNotNullExpressionValue(var16, "add(...)");
                     var7 = var16;
                     var15 = var8;
                  }

                  if (var15 == var3) {
                     continue label44;
                  }

                  var8++;
                  if (var4 == null) {
                     continue label40;
                  }
               } while (var4 != null);

               return false;
            }
         }

         return false;
      }
   }

   private final boolean a(Vec3 var1, lIIIIllIIIlIIIlllIlllIIlIIIlIlIIllIIllIllIlIIIIlIllIIlIIllllllIllIIlIIIlIlIllIllllllI var2) {
      ClientLevel var10000 = this.IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII.level;
      Intrinsics.checkNotNull(this.IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII.level);
      Block var4 = var10000.getBlockState(BlockPos.containing(var1.add(var2.b()))).getBlock();
      short var10002 = 26588;
      short var10003 = -15556;
      Intrinsics.checkNotNullExpressionValue(var4, "getBlock(...)");
      Block var3 = var4;
      return lIIllIIIIIlIIlIIIIlIllllllIlllIlIlIllIIllIIIllIIIIlIlIlllIIllIIIlllIIIlIlIIIIllIIlllI.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl
         .a()
         .contains(var3);
   }

   private final Pair<IllIIlIllIIIllIlIIlIIIlllllllllIIIIIIIIIlIlllIIIlIlIIIlIlIIlllIIIlIllllIIlIlIIlIlllIl, BlockPos> i() {
      BlockPos var2 = me.octo.client.utils.player.IllIIlIIIIlIIIlIlIlllllIIIIlllllIlIllIllIIllIIlllIllllIIIlIIIllIIlIIIIllIlIlIIIlllIll.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.q();
      int[] var1 = me.octo.client.IIIIIIIIlIlIIIllIlllIIIIlIIIIllIIllIlIIlIIllIlIlIllIIIllIlllIllIlIIlllIIIlIIIIIlllIIl.d();
      Vec3 var3 = me.octo.client.utils.lIllIIlIlIlIlllllIlIIIIlIIlllllllIlllIllIIIlllIIlIIlIllllllllIlIlIlllIlIIIIllIlIIIllI.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.d(var2);
      BlockPos var4 = me.octo.client.utils.lIllIIlIlIlIlllllIlIIIIlIIlllllllIlllIllIIIlllIIlIIlIllllllllIlIlIlllIlIIIIllIlIIIllI.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.a(this.IlIIlllIllIIlIlllIlIIlIIlIIIlllIIIllIlIllllllIlllIIIIIIlIlIIIIllIIlllIIlIlIIIIlllllII, this.llIllIllIllllllIllIlIIIlIllIIlIlIllIllIllIIIllIIlIlIIIllllllllIllIlllllIlIIlIlIlllllI, 10);
      Vec3 var5 = me.octo.client.utils.lIllIIlIlIlIlllllIlIIIIlIIlllllllIlllIllIIIlllIIlIIlIllllllllIlIlIlllIlIIIIllIlIIIllI.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.d(var4);
      if (this.d(var2)) {
         me.octo.client.utils.player.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.g("\u00a7c[BLACKLIST] Current position is blacklisted, avoiding");
         return new Pair<>(me.octo.client.IllIIlIllIIIllIlIIlIIIlllllllllIIIIIIIIIlIlllIIIlIlIIIlIlIIlllIIIlIllllIIlIlIIlIlllIl.IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII, var2);
      }
      net.minecraft.client.player.LocalPlayer var10000 = this.IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII.player;
      Intrinsics.checkNotNull(var10000);
      if (var10000.getY() - (double)this.IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll < -2.0) {
         return new Pair<>(me.octo.client.IllIIlIllIIIllIlIIlIIIlllllllllIIIIIIIIIlIlllIIIlIlIIIlIlIIlllIIIlIllllIIlIlIIlIlllIl.IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII, null);
      }
      if (!this.k()) {
         return new Pair<>(me.octo.client.IllIIlIllIIIllIlIIlIIIlllllllllIIIIIIIIIlIlllIIIlIlIIIlIlIIlllIIIlIllllIIlIlIIlIlllIl.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI, null);
      }
      ClientLevel var10001 = this.IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII.level;
      Intrinsics.checkNotNull(var10001);
      Block var6 = var10001.getBlockState(me.octo.client.utils.player.IllIIlIIIIlIIIlIlIlllllIIIIlllllIlIllIllIIllIIlllIllllIIIlIIIllIIlIIIIllIlIlIIIlllIll.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.q().offset(0, 2, 0)).getBlock();
      Intrinsics.checkNotNullExpressionValue(var6, "getBlock(...)");
      if (me.octo.client.lIIllIIIIIlIIlIIIIlIllllllIlllIlIlIllIIllIIIllIIIIlIlIlllIIllIIIlllIIIlIlIIIIllIIlllI.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.e().contains(var6)) {
         return new Pair<>(me.octo.client.IllIIlIllIIIllIlIIlIIIlllllllllIIIIIIIIIlIlllIIIlIlIIIlIlIIlllIIIlIllllIIlIlIIlIlllIl.IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII, null);
      }
      BlockPos var7 = me.octo.client.utils.lIllIIlIlIlIlllllIlIIIIlIIlllllllIlllIllIIIlllIIlIIlIllllllllIlIlIlllIlIIIIllIlIIIllI.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.a(this.IlIIlllIllIIlIlllIlIIlIIlIIIlllIIIllIlIllllllIlllIIIIIIlIlIIIIllIIlllIIlIlIIIIlllllII, this.llIllIllIllllllIllIlIIIlIllIIlIlIllIllIllIIIllIIlIlIIIllllllllIllIlllllIlIIlIlIlllllI, 4).offset(0, 1, 0);
      Intrinsics.checkNotNullExpressionValue(var7, "offset(...)");
      Vec3 var8 = me.octo.client.utils.lIllIIlIlIlIlllllIlIIIIlIIlllllllIlllIllIIIlllIIlIIlIllllllllIlIlIlllIlIIIIllIlIIIllI.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.d(var7);
      ArrayList var9a = this.lIlIIIlIlIllllIlIIllIIllIIIIllllIIlIIlllIlIIIlIIlIIIlllIlIllIIlIllllIIIlIlIllIIllIlll;
      boolean var9;
      if (var9a instanceof Collection && ((Collection)var9a).isEmpty()) {
         var9 = false;
      } else {
         var9 = false;
         Iterator var11 = ((Iterable)var9a).iterator();
         while (var11.hasNext()) {
            AABB var12 = (AABB)var11.next();
            if (var12.contains(var8)) {
               var9 = true;
               break;
            }
         }
      }
      if (var9) {
         return new Pair<>(me.octo.client.IllIIlIllIIIllIlIIlIIIlllllllllIIIIIIIIIlIlllIIIlIlIIIlIlIIlllIIIlIllllIIlIlIIlIlllIl.IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII, var7);
      }
      Vec3 var9b = new Vec3(0.0, 1.0, 0.0);
      ArrayList var10 = me.octo.client.utils.lIllIIlIlIlIlllllIlIIIIlIIlllllllIlllIllIIIlllIIlIIlIllllllllIlIlIlllIlIIIIllIlIIIllI.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.a(var3, var5);
      int var11b = 0;
      int var12b = 8;
      Iterator var13 = CollectionsKt.listOf(new Float[]{-25.0f, -15.0f, 0.0f, 15.0f, 25.0f}).iterator();
      while (var13.hasNext()) {
         float var14 = ((Number)var13.next()).floatValue();
         me.octo.client.lIIIIllIIIlIIIlllIlllIIlIIIlIlIIllIIllIllIlIIIIlIllIIlIIllllllIllIIlIIIlIlIllIllllllI var15 = new me.octo.client.lIIIIllIIIlIIIlllIlllIIlIIIlIlIIllIIllIllIlIIIIlIllIIlIIllllllIllIIlIIIlIlIllIllllllI(this.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII.a() + var14);
         Vec3 var16 = var3;
         int var17 = 1;
         while (true) {
            Vec3 var10002 = var16.add(var15.b());
            Intrinsics.checkNotNullExpressionValue(var10002, "add(...)");
            var16 = var10002;
            ClientLevel var10003 = this.IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII.level;
            Intrinsics.checkNotNull(var10003);
            Block var18 = var10003.getBlockState(BlockPos.containing(var16)).getBlock();
            Intrinsics.checkNotNullExpressionValue(var18, "getBlock(...)");
            ClientLevel var10004 = this.IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII.level;
            Intrinsics.checkNotNull(var10004);
            Block var19 = var10004.getBlockState(BlockPos.containing(var16.add(0.0, 1.0, 0.0))).getBlock();
            Intrinsics.checkNotNullExpressionValue(var19, "getBlock(...)");
            if (me.octo.client.lIIllIIIIIlIIlIIIIlIllllllIlllIlIlIllIIllIIIllIIIIlIlIlllIIllIIIlllIIIlIlIIIIllIIlllI.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.a().contains(var18) || me.octo.client.lIIllIIIIIlIIlIIIIlIllllllIlllIlIlIllIIllIIIllIIIIlIlIlllIIllIIIlllIIIlIlIIIIllIIlllI.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.a().contains(var19)) {
               var11b++;
            }
            if (var17 == var12b) {
               break;
            }
            var17++;
         }
      }
      if (var11b < 8) {
         me.octo.client.utils.player.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.g("\u00a7c[NO BLOCKS] Only " + var11b + " mineable blocks in cone - avoiding");
         me.octo.client.utils.IllIIlIllIIlIIlIIllIllllIlllIIIIlIllllIlIllllIIIllllIllIIlIllIIlllllllIIIlllIIIlIllII.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.b(3000L, "NO BLOCKS", "No mineable blocks ahead!", me.octo.client.utils.IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll.lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI);
         return new Pair<>(me.octo.client.IllIIlIllIIIllIlIIlIIIlllllllllIIIIIIIIIlIlllIIIlIlIIIlIlIIlllIIIlIllllIIlIlIIlIlllIl.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII, null);
      }
      int var13b = 0;
      int var14b = 0;
      Iterator var15b = CollectionsKt.take(CollectionsKt.sortedWith((Iterable)var10, (java.util.Comparator)new me.octo.client.llIIIllIllIIllIIIlIllIIIIIlIIllIlIIIIlIlllIlllllllIllIIlIIlIlIIlllIIllllIlllIlIllIIII$IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI()), 5).iterator();
      while (var15b.hasNext()) {
         Pair var16b = (Pair)var15b.next();
         BlockPos var17b = (BlockPos)var16b.component1();
         Block var18b = (Block)var16b.component2();
         if (var18b != null && me.octo.client.lIIllIIIIIlIIlIIIIlIllllllIlllIlIlIllIIllIIIllIIIIlIlIlllIIllIIIlllIIIlIlIIIIllIIlllI.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.a().contains(var18b)) {
            var14b++;
         }
         BlockPos var17b0 = var17b.offset(0, -1, 0);
         Intrinsics.checkNotNullExpressionValue(var17b0, "offset(...)");
         BlockPos var19b = BlockPos.containing(me.octo.client.utils.lIllIIlIlIlIlllllIlIIIIlIIlllllllIlllIllIIIlllIIlIIlIllllllllIlIlIlllIlIIIIllIlIIIllI.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.d(var17b0));
         Intrinsics.checkNotNullExpressionValue(var19b, "containing(...)");
         ClientLevel var10005 = this.IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII.level;
         Intrinsics.checkNotNull(var10005);
         if (var10005.getBlockState(var19b).isAir()) {
            var13b++;
         }
      }
      if (var14b > 0 && var13b >= 2) {
         me.octo.client.utils.player.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.g("\u00a7e[THIN LAYER] Mining through gap - " + var14b + " blocks ahead");
         me.octo.client.utils.IllIIlIllIIlIIlIIllIllllIlllIIIIlIllllIlIllllIIIllllIllIIlIllIIlllllllIIIlllIIIlIllII.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.b(3000L, "THIN LAYER", "Avoiding Thin Layer!", me.octo.client.utils.IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll.lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI);
      }
      if (var13b >= 2 && var14b == 0) {
         me.octo.client.utils.player.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.g("\u00a7c[AIR GAP] Detected - avoiding");
         me.octo.client.utils.IllIIlIllIIlIIlIIllIllllIlllIIIIlIllllIlIllllIIIllllIllIIlIllIIlllllllIIIlllIIIlIllII.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.b(3000L, "AIR GAP", "Avoiding Air Gap!", me.octo.client.utils.IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll.lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI);
         return new Pair<>(me.octo.client.IllIIlIllIIIllIlIIlIIIlllllllllIIIIIIIIIlIlllIIIlIlIIIlIlIIlllIIIlIllllIIlIlIIlIlllIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl, null);
      }
      Vec3 var9c = var3.add(var9b);
      Intrinsics.checkNotNullExpressionValue(var9c, "add(...)");
      Vec3 var9d = var5.add(var9b);
      Intrinsics.checkNotNullExpressionValue(var9d, "add(...)");
      List var15c = CollectionsKt.plus(var10, (Iterable)me.octo.client.utils.lIllIIlIlIlIlllllIlIIIIlIIlllllllIlllIllIIIlllIIlIIlIllllllllIlIlIlllIlIIIIllIlIIIllI.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.a(var9c, var9d));
      Iterator var16c = CollectionsKt.take(CollectionsKt.sortedWith((Iterable)var15c, (java.util.Comparator)new me.octo.client.llIIIllIllIIllIIIlIllIIIIIlIIllIlIIIIlIlllIlllllllIllIIlIIlIlIIlllIIllllIlllIlIllIIII$IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll()), 10).iterator();
      while (var16c.hasNext()) {
         Pair var17c = (Pair)var16c.next();
         BlockPos var18c = (BlockPos)var17c.component1();
         Block var19c = (Block)var17c.component2();
         if (var19c == null) {
            continue;
         }
         Block var20 = var19c;
         if (me.octo.client.lIIllIIIIIlIIlIIIIlIllllllIlllIlIlIllIIllIIIllIIIIlIlIlllIIllIIIlllIIIlIlIIIIllIIlllI.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.b().contains(var20)) {
            return new Pair<>(me.octo.client.IllIIlIllIIIllIlIIlIIIlllllllllIIIIIIIIIlIlllIIIlIlIIIlIlIIlllIIIlIllllIIlIlIIlIlllIl.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl, var18c);
         }
         if (var20.defaultBlockState().isAir()) {
            continue;
         }
         if (me.octo.client.lIIllIIIIIlIIlIIIIlIllllllIlllIlIlIllIIllIIIllIIIIlIlIlllIIllIIIlllIIIlIlIIIIllIIlllI.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.a().contains(var20)) {
            continue;
         }
         if (me.octo.client.lIIllIIIIIlIIlIIIIlIllllllIlllIlIlIllIIllIIIllIIIIlIlIlllIIllIIIlllIIIlIlIIIIllIIlllI.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.c().contains(var20)) {
            continue;
         }
         return new Pair<>(me.octo.client.IllIIlIllIIIllIlIIlIIIlllllllllIIIIIIIIIlIlllIIIlIlIIIlIlIIlllIIIlIllllIIlIlIIlIlllIl.IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII, null);
      }
      boolean var17d;
      if (var15c instanceof Collection && ((Collection)var15c).isEmpty()) {
         var17d = false;
      } else {
         var17d = false;
         Iterator var18d = ((Iterable)var15c).iterator();
         while (var18d.hasNext()) {
            Pair var20d = (Pair)var18d.next();
            Block var22 = (Block)var20d.component2();
            if (Intrinsics.areEqual(var22, net.minecraft.world.level.block.Blocks.BEDROCK)) {
               var17d = true;
               break;
            }
         }
      }
      if (var17d) {
         return new Pair<>(me.octo.client.IllIIlIllIIIllIlIIlIIIlllllllllIIIIIIIIIlIlllIIIlIlIIIlIlIIlllIIIlIllllIIlIlIIlIlllIl.lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI, null);
      }
      me.octo.client.utils.player.lllllIllIlIIllIIlIllllIlIIlIlllllIlIllllIIIlIllIlllllllllIllIIlllIIIIIlIllIIllllIlllI var16e = me.octo.client.utils.player.lIlIIIlIlIllllllIllllIIIIllIlllIIllIlllIlIIllIlllllllIllIIIIlIIIIIIIIllllIIIlllIlIlII.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.a(var3, var5);
      me.octo.client.lIIIIllIIIlIIIlllIlllIIlIIIlIlIIllIIllIllIlIIIIlIllIIlIIllllllIllIIlIIIlIlIllIllllllI var17e = new me.octo.client.lIIIIllIIIlIIIlllIlllIIlIIIlIlIIllIIllIllIlIIIIlIllIIlIIllllllIllIIlIIIlIlIllIllllllI(var16e.a());
      int var18e = 0;
      int var19e = 55;
      Iterator var20e = var15c.iterator();
      scan: {
         while (var20e.hasNext()) {
            Pair var21 = (Pair)var20e.next();
            BlockPos var22b = (BlockPos)var21.component1();
            Block var23 = (Block)var21.component2();
            Vec3 var24 = me.octo.client.utils.lIllIIlIlIlIlllllIlIIIIlIIlllllllIlllIllIIIlllIIlIIlIllllllllIlIlIlllIlIIIIllIlIIIllI.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.d(var22b);
            net.minecraft.world.level.block.state.BlockState var10006 = var23 != null ? var23.defaultBlockState() : null;
            if (var10006 != null && var10006.isAir()) {
               var18e++;
            }
            if (var18e >= var19e) {
               break scan;
            }
            ClientLevel var10007 = this.IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII.level;
            Intrinsics.checkNotNull(var10007);
            if (var10007.getBlockState(BlockPos.containing(var24.add(var17e.c()))).isAir()) {
               var18e++;
            }
            if (var18e >= var19e) {
               break scan;
            }
            ClientLevel var10008 = this.IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII.level;
            Intrinsics.checkNotNull(var10008);
            if (var10008.getBlockState(BlockPos.containing(var24.add(var17e.d()))).isAir()) {
               var18e++;
            }
            if (var18e >= var19e) {
               break scan;
            }
         }
         return null;
      }
      return new Pair<>(me.octo.client.IllIIlIllIIIllIlIIlIIIlllllllllIIIIIIIIIlIlllIIIlIlIIIlIlIIlllIIIlIllllIIlIlIIlIlllIl.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII, null);
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic me/octo/client/utils/player/IllIIlIIIIlIIIlIlIlllllIIIIlllllIlIllIllIIllIIlllIllllIIIlIIIllIIlIIIIllIlIlIIIlllIll.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI Lme/octo/client/utils/player/IllIIlIIIIlIIIlIlIlllllIIIIlllllIlIllIllIIllIIlllIllllIIIlIIIllIIlIIIIllIlIlIIIlllIll;
      // 003: invokevirtual me/octo/client/utils/player/IllIIlIIIIlIIIlIlIlllllIIIIlllllIlIllIllIIllIIlllIllllIIIlIIIllIIlIIIIllIlIlIIIlllIll.q ()Lnet/minecraft/core/BlockPos;
      // 006: astore 2
      // 007: invokestatic me/octo/client/IIIIIIIIlIlIIIllIlllIIIIlIIIIllIIllIlIIlIIllIlIlIllIIIllIlllIllIlIIlllIIIlIIIIIlllIIl.d ()[I
      // 00a: getstatic me/octo/client/utils/lIllIIlIlIlIlllllIlIIIIlIIlllllllIlllIllIIIlllIIlIIlIllllllllIlIlIlllIlIIIIllIlIIIllI.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI Lme/octo/client/utils/lIllIIlIlIlIlllllIlIIIIlIIlllllllIlllIllIIIlllIIlIIlIllllllllIlIlIlllIlIIIIllIlIIIllI;
      // 00d: aload 2
      // 00e: invokevirtual me/octo/client/utils/lIllIIlIlIlIlllllIlIIIIlIIlllllllIlllIllIIIlllIIlIIlIllllllllIlIlIlllIlIIIIllIlIIIllI.d (Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/phys/Vec3;
      // 011: astore 3
      // 012: getstatic me/octo/client/utils/lIllIIlIlIlIlllllIlIIIIlIIlllllllIlllIllIIIlllIIlIIlIllllllllIlIlIlllIlIIIIllIlIIIllI.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI Lme/octo/client/utils/lIllIIlIlIlIlllllIlIIIIlIIlllllllIlllIllIIIlllIIlIIlIllllllllIlIlIlllIlIIIIllIlIIIllI;
      // 015: aload 0
      // 016: getfield me/octo/client/llIIIllIllIIllIIIlIllIIIIIlIIllIlIIIIlIlllIlllllllIllIIlIIlIlIIlllIIllllIlllIlIllIIII.IlIIlllIllIIlIlllIlIIlIIlIIIlllIIIllIlIllllllIlllIIIIIIlIlIIIIllIIlllIIlIlIIIIlllllII Lnet/minecraft/core/BlockPos;
      // 019: aload 0
      // 01a: getfield me/octo/client/llIIIllIllIIllIIIlIllIIIIIlIIllIlIIIIlIlllIlllllllIllIIlIIlIlIIlllIIllllIlllIlIllIIII.llIllIllIllllllIllIlIIIlIllIIlIlIllIllIllIIIllIIlIlIIIllllllllIllIlllllIlIIlIlIlllllI Lnet/minecraft/core/BlockPos;
      // 01d: bipush 10
      // 01f: invokevirtual me/octo/client/utils/lIllIIlIlIlIlllllIlIIIIlIIlllllllIlllIllIIIlllIIlIIlIllllllllIlIlIlllIlIIIIllIlIIIllI.a (Lnet/minecraft/core/BlockPos;Lnet/minecraft/core/BlockPos;I)Lnet/minecraft/core/BlockPos;
      // 022: astore 4
      // 024: getstatic me/octo/client/utils/lIllIIlIlIlIlllllIlIIIIlIIlllllllIlllIllIIIlllIIlIIlIllllllllIlIlIlllIlIIIIllIlIIIllI.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI Lme/octo/client/utils/lIllIIlIlIlIlllllIlIIIIlIIlllllllIlllIllIIIlllIIlIIlIllllllllIlIlIlllIlIIIIllIlIIIllI;
      // 027: aload 4
      // 029: invokevirtual me/octo/client/utils/lIllIIlIlIlIlllllIlIIIIlIIlllllllIlllIllIIIlllIIlIIlIllllllllIlIlIlllIlIIIIllIlIIIllI.d (Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/phys/Vec3;
      // 02c: astore 5
      // 02e: astore 1
      // 02f: aload 0
      // 030: aload 2
      // 031: invokespecial me/octo/client/llIIIllIllIIllIIIlIllIIIIIlIIllIlIIIIlIlllIlllllllIllIIlIIlIlIIlllIIllllIlllIlIllIIII.d (Lnet/minecraft/core/BlockPos;)Z
      // 034: aload 1
      // 035: ifnull 077
      // 038: ifeq 05f
      // 03b: goto 042
      // 03e: invokestatic me/octo/client/llIIIllIllIIllIIIlIllIIIIIlIIllIlIIIIlIlllIlllllllIllIIlIIlIlIIlllIIllllIlllIlIllIIII.a (Lkotlin/NoWhenBranchMatchedException;)Lkotlin/NoWhenBranchMatchedException;
      // 041: athrow
      // 042: sipush 26582
      // 045: sipush 13801
      // 048: pop2
      // 049: ldc_w "§c[BLACKLIST] Current position is blacklisted, avoiding"
      // 04c: invokestatic me/octo/client/utils/player/IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.g (Ljava/lang/String;)V
      // 04f: new kotlin/Pair
      // 052: dup
      // 053: getstatic me/octo/client/IllIIlIllIIIllIlIIlIIIlllllllllIIIIIIIIIlIlllIIIlIlIIIlIlIIlllIIIlIllllIIlIlIIlIlllIl.IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII Lme/octo/client/IllIIlIllIIIllIlIIlIIIlllllllllIIIIIIIIIlIlllIIIlIlIIIlIlIIlllIIIlIllllIIlIlIIlIlllIl;
      // 056: aload 2
      // 057: invokespecial kotlin/Pair.<init> (Ljava/lang/Object;Ljava/lang/Object;)V
      // 05a: areturn
      // 05b: invokestatic me/octo/client/llIIIllIllIIllIIIlIllIIIIIlIIllIlIIIIlIlllIlllllllIllIIlIIlIlIIlllIIllllIlllIlIllIIII.a (Lkotlin/NoWhenBranchMatchedException;)Lkotlin/NoWhenBranchMatchedException;
      // 05e: athrow
      // 05f: aload 0
      // 060: getfield me/octo/client/llIIIllIllIIllIIIlIllIIIIIlIIllIlIIIIlIlllIlllllllIllIIlIIlIlIIlllIIllllIlllIlIllIIII.IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII Lnet/minecraft/client/Minecraft;
      // 063: getfield net/minecraft/client/Minecraft.player Lnet/minecraft/client/player/LocalPlayer;
      // 066: dup
      // 067: invokestatic kotlin/jvm/internal/Intrinsics.checkNotNull (Ljava/lang/Object;)V
      // 06a: invokevirtual net/minecraft/client/player/LocalPlayer.getY ()D
      // 06d: aload 0
      // 06e: getfield me/octo/client/llIIIllIllIIllIIIlIllIIIIIlIIllIlIIIIlIlllIlllllllIllIIlIIlIlIIlllIIllllIlllIlIllIIII.IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll I
      // 071: i2d
      // 072: dsub
      // 073: ldc2_w -2.0
      // 076: dcmpg
      // 077: aload 1
      // 078: ifnull 0a4
      // 07b: ifge 095
      // 07e: goto 085
      // 081: invokestatic me/octo/client/llIIIllIllIIllIIIlIllIIIIIlIIllIlIIIIlIlllIlllllllIllIIlIIlIlIIlllIIllllIlllIlIllIIII.a (Lkotlin/NoWhenBranchMatchedException;)Lkotlin/NoWhenBranchMatchedException;
      // 084: athrow
      // 085: new kotlin/Pair
      // 088: dup
      // 089: getstatic me/octo/client/IllIIlIllIIIllIlIIlIIIlllllllllIIIIIIIIIlIlllIIIlIlIIIlIlIIlllIIIlIllllIIlIlIIlIlllIl.IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII Lme/octo/client/IllIIlIllIIIllIlIIlIIIlllllllllIIIIIIIIIlIlllIIIlIlIIIlIlIIlllIIIlIllllIIlIlIIlIlllIl;
      // 08c: aconst_null
      // 08d: invokespecial kotlin/Pair.<init> (Ljava/lang/Object;Ljava/lang/Object;)V
      // 090: areturn
      // 091: invokestatic me/octo/client/llIIIllIllIIllIIIlIllIIIIIlIIllIlIIIIlIlllIlllllllIllIIlIIlIlIIlllIIllllIlllIlIllIIII.a (Lkotlin/NoWhenBranchMatchedException;)Lkotlin/NoWhenBranchMatchedException;
      // 094: athrow
      // 095: aload 0
      // 096: aload 1
      // 097: ifnull 0b8
      // 09a: invokevirtual me/octo/client/llIIIllIllIIllIIIlIllIIIIIlIIllIlIIIIlIlllIlllllllIllIIlIIlIlIIlllIIllllIlllIlIllIIII.k ()Z
      // 09d: goto 0a4
      // 0a0: invokestatic me/octo/client/llIIIllIllIIllIIIlIllIIIIIlIIllIlIIIIlIlllIlllllllIllIIlIIlIlIIlllIIllllIlllIlIllIIII.a (Lkotlin/NoWhenBranchMatchedException;)Lkotlin/NoWhenBranchMatchedException;
      // 0a3: athrow
      // 0a4: ifne 0b7
      // 0a7: new kotlin/Pair
      // 0aa: dup
      // 0ab: getstatic me/octo/client/IllIIlIllIIIllIlIIlIIIlllllllllIIIIIIIIIlIlllIIIlIlIIIlIlIIlllIIIlIllllIIlIlIIlIlllIl.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI Lme/octo/client/IllIIlIllIIIllIlIIlIIIlllllllllIIIIIIIIIlIlllIIIlIlIIIlIlIIlllIIIlIllllIIlIlIIlIlllIl;
      // 0ae: aconst_null
      // 0af: invokespecial kotlin/Pair.<init> (Ljava/lang/Object;Ljava/lang/Object;)V
      // 0b2: areturn
      // 0b3: invokestatic me/octo/client/llIIIllIllIIllIIIlIllIIIIIlIIllIlIIIIlIlllIlllllllIllIIlIIlIlIIlllIIllllIlllIlIllIIII.a (Lkotlin/NoWhenBranchMatchedException;)Lkotlin/NoWhenBranchMatchedException;
      // 0b6: athrow
      // 0b7: aload 0
      // 0b8: getfield me/octo/client/llIIIllIllIIllIIIlIllIIIIIlIIllIlIIIIlIlllIlllllllIllIIlIIlIlIIlllIIllllIlllIlIllIIII.IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII Lnet/minecraft/client/Minecraft;
      // 0bb: getfield net/minecraft/client/Minecraft.level Lnet/minecraft/client/multiplayer/ClientLevel;
      // 0be: dup
      // 0bf: invokestatic kotlin/jvm/internal/Intrinsics.checkNotNull (Ljava/lang/Object;)V
      // 0c2: getstatic me/octo/client/utils/player/IllIIlIIIIlIIIlIlIlllllIIIIlllllIlIllIllIIllIIlllIllllIIIlIIIllIIlIIIIllIlIlIIIlllIll.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI Lme/octo/client/utils/player/IllIIlIIIIlIIIlIlIlllllIIIIlllllIlIllIllIIllIIlllIllllIIIlIIIllIIlIIIIllIlIlIIIlllIll;
      // 0c5: invokevirtual me/octo/client/utils/player/IllIIlIIIIlIIIlIlIlllllIIIIlllllIlIllIllIIllIIlllIllllIIIlIIIllIIlIIIIllIlIlIIIlllIll.q ()Lnet/minecraft/core/BlockPos;
      // 0c8: bipush 0
      // 0c9: bipush 2
      // 0ca: bipush 0
      // 0cb: invokevirtual net/minecraft/core/BlockPos.offset (III)Lnet/minecraft/core/BlockPos;
      // 0ce: invokevirtual net/minecraft/client/multiplayer/ClientLevel.getBlockState (Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/level/block/state/BlockState;
      // 0d1: invokevirtual net/minecraft/world/level/block/state/BlockState.getBlock ()Lnet/minecraft/world/level/block/Block;
      // 0d4: dup
      // 0d5: sipush 26579
      // 0d8: sipush -2244
      // 0db: pop2
      // 0dc: ldc_w "getBlock(...)"
      // 0df: invokestatic kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue (Ljava/lang/Object;Ljava/lang/String;)V
      // 0e2: astore 6
      // 0e4: getstatic me/octo/client/lIIllIIIIIlIIlIIIIlIllllllIlllIlIlIllIIllIIIllIIIIlIlIlllIIllIIIlllIIIlIlIIIIllIIlllI.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl Lme/octo/client/lIIllIIIIIlIIlIIIIlIllllllIlllIlIlIllIIllIIIllIIIIlIlIlllIIllIIIlllIIIlIlIIIIllIIlllI;
      // 0e7: invokevirtual me/octo/client/lIIllIIIIIlIIlIIIIlIllllllIlllIlIlIllIIllIIIllIIIIlIlIlllIIllIIIlllIIIlIlIIIIllIIlllI.e ()Ljava/util/Set;
      // 0ea: aload 6
      // 0ec: invokeinterface java/util/Set.contains (Ljava/lang/Object;)Z 2
      // 0f1: ifeq 104
      // 0f4: new kotlin/Pair
      // 0f7: dup
      // 0f8: getstatic me/octo/client/IllIIlIllIIIllIlIIlIIIlllllllllIIIIIIIIIlIlllIIIlIlIIIlIlIIlllIIIlIllllIIlIlIIlIlllIl.IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII Lme/octo/client/IllIIlIllIIIllIlIIlIIIlllllllllIIIIIIIIIlIlllIIIlIlIIIlIlIIlllIIIlIllllIIlIlIIlIlllIl;
      // 0fb: aconst_null
      // 0fc: invokespecial kotlin/Pair.<init> (Ljava/lang/Object;Ljava/lang/Object;)V
      // 0ff: areturn
      // 100: invokestatic me/octo/client/llIIIllIllIIllIIIlIllIIIIIlIIllIlIIIIlIlllIlllllllIllIIlIIlIlIIlllIIllllIlllIlIllIIII.a (Lkotlin/NoWhenBranchMatchedException;)Lkotlin/NoWhenBranchMatchedException;
      // 103: athrow
      // 104: getstatic me/octo/client/utils/lIllIIlIlIlIlllllIlIIIIlIIlllllllIlllIllIIIlllIIlIIlIllllllllIlIlIlllIlIIIIllIlIIIllI.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI Lme/octo/client/utils/lIllIIlIlIlIlllllIlIIIIlIIlllllllIlllIllIIIlllIIlIIlIllllllllIlIlIlllIlIIIIllIlIIIllI;
      // 107: aload 0
      // 108: getfield me/octo/client/llIIIllIllIIllIIIlIllIIIIIlIIllIlIIIIlIlllIlllllllIllIIlIIlIlIIlllIIllllIlllIlIllIIII.IlIIlllIllIIlIlllIlIIlIIlIIIlllIIIllIlIllllllIlllIIIIIIlIlIIIIllIIlllIIlIlIIIIlllllII Lnet/minecraft/core/BlockPos;
      // 10b: aload 0
      // 10c: getfield me/octo/client/llIIIllIllIIllIIIlIllIIIIIlIIllIlIIIIlIlllIlllllllIllIIlIIlIlIIlllIIllllIlllIlIllIIII.llIllIllIllllllIllIlIIIlIllIIlIlIllIllIllIIIllIIlIlIIIllllllllIllIlllllIlIIlIlIlllllI Lnet/minecraft/core/BlockPos;
      // 10f: bipush 4
      // 110: invokevirtual me/octo/client/utils/lIllIIlIlIlIlllllIlIIIIlIIlllllllIlllIllIIIlllIIlIIlIllllllllIlIlIlllIlIIIIllIlIIIllI.a (Lnet/minecraft/core/BlockPos;Lnet/minecraft/core/BlockPos;I)Lnet/minecraft/core/BlockPos;
      // 113: bipush 0
      // 114: bipush 1
      // 115: bipush 0
      // 116: invokevirtual net/minecraft/core/BlockPos.offset (III)Lnet/minecraft/core/BlockPos;
      // 119: dup
      // 11a: sipush 26598
      // 11d: sipush -21838
      // 120: pop2
      // 121: ldc "offset(...)"
      // 123: invokestatic kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue (Ljava/lang/Object;Ljava/lang/String;)V
      // 126: astore 7
      // 128: getstatic me/octo/client/utils/lIllIIlIlIlIlllllIlIIIIlIIlllllllIlllIllIIIlllIIlIIlIllllllllIlIlIlllIlIIIIllIlIIIllI.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI Lme/octo/client/utils/lIllIIlIlIlIlllllIlIIIIlIIlllllllIlllIllIIIlllIIlIIlIllllllllIlIlIlllIlIIIIllIlIIIllI;
      // 12b: aload 7
      // 12d: invokevirtual me/octo/client/utils/lIllIIlIlIlIlllllIlIIIIlIIlllllllIlllIllIIIlllIIlIIlIllllllllIlIlIlllIlIIIIllIlIIIllI.d (Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/phys/Vec3;
      // 130: astore 8
      // 132: aload 0
      // 133: getfield me/octo/client/llIIIllIllIIllIIIlIllIIIIIlIIllIlIIIIlIlllIlllllllIllIIlIIlIlIIlllIIllllIlllIlIllIIII.lIlIIIlIlIllllIlIIllIIllIIIIllllIIlIIlllIlIIIlIIlIIIlllIlIllIIlIllllIIIlIlIllIIllIlll Ljava/util/ArrayList;
      // 136: checkcast java/lang/Iterable
      // 139: astore 9
      // 13b: bipush 0
      // 13c: istore 10
      // 13e: aload 9
      // 140: aload 1
      // 141: ifnull 17a
      // 144: instanceof java/util/Collection
      // 147: ifeq 178
      // 14a: goto 151
      // 14d: invokestatic me/octo/client/llIIIllIllIIllIIIlIllIIIIIlIIllIlIIIIlIlllIlllllllIllIIlIIlIlIIlllIIllllIlllIlIllIIII.a (Lkotlin/NoWhenBranchMatchedException;)Lkotlin/NoWhenBranchMatchedException;
      // 150: athrow
      // 151: aload 9
      // 153: checkcast java/util/Collection
      // 156: aload 1
      // 157: ifnull 17a
      // 15a: goto 161
      // 15d: invokestatic me/octo/client/llIIIllIllIIllIIIlIllIIIIIlIIllIlIIIIlIlllIlllllllIllIIlIIlIlIIlllIIllllIlllIlIllIIII.a (Lkotlin/NoWhenBranchMatchedException;)Lkotlin/NoWhenBranchMatchedException;
      // 160: athrow
      // 161: invokeinterface java/util/Collection.isEmpty ()Z 1
      // 166: ifeq 178
      // 169: goto 170
      // 16c: invokestatic me/octo/client/llIIIllIllIIllIIIlIllIIIIIlIIllIlIIIIlIlllIlllllllIllIIlIIlIlIIlllIIllllIlllIlIllIIII.a (Lkotlin/NoWhenBranchMatchedException;)Lkotlin/NoWhenBranchMatchedException;
      // 16f: athrow
      // 170: bipush 0
      // 171: goto 1b1
      // 174: invokestatic me/octo/client/llIIIllIllIIllIIIlIllIIIIIlIIllIlIIIIlIlllIlllllllIllIIlIIlIlIIlllIIllllIlllIlIllIIII.a (Lkotlin/NoWhenBranchMatchedException;)Lkotlin/NoWhenBranchMatchedException;
      // 177: athrow
      // 178: aload 9
      // 17a: invokeinterface java/lang/Iterable.iterator ()Ljava/util/Iterator; 1
      // 17f: astore 11
      // 181: aload 11
      // 183: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 188: ifeq 1b0
      // 18b: aload 11
      // 18d: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 192: astore 12
      // 194: aload 12
      // 196: checkcast net/minecraft/world/phys/AABB
      // 199: astore 13
      // 19b: bipush 0
      // 19c: istore 14
      // 19e: aload 13
      // 1a0: aload 8
      // 1a2: invokevirtual net/minecraft/world/phys/AABB.contains (Lnet/minecraft/world/phys/Vec3;)Z
      // 1a5: ifeq 181
      // 1a8: bipush 1
      // 1a9: aload 1
      // 1aa: ifnull 1a5
      // 1ad: goto 1b1
      // 1b0: bipush 0
      // 1b1: ifeq 1c5
      // 1b4: new kotlin/Pair
      // 1b7: dup
      // 1b8: getstatic me/octo/client/IllIIlIllIIIllIlIIlIIIlllllllllIIIIIIIIIlIlllIIIlIlIIIlIlIIlllIIIlIllllIIlIlIIlIlllIl.IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII Lme/octo/client/IllIIlIllIIIllIlIIlIIIlllllllllIIIIIIIIIlIlllIIIlIlIIIlIlIIlllIIIlIllllIIlIlIIlIlllIl;
      // 1bb: aload 7
      // 1bd: invokespecial kotlin/Pair.<init> (Ljava/lang/Object;Ljava/lang/Object;)V
      // 1c0: areturn
      // 1c1: invokestatic me/octo/client/llIIIllIllIIllIIIlIllIIIIIlIIllIlIIIIlIlllIlllllllIllIIlIIlIlIIlllIIllllIlllIlIllIIII.a (Lkotlin/NoWhenBranchMatchedException;)Lkotlin/NoWhenBranchMatchedException;
      // 1c4: athrow
      // 1c5: new net/minecraft/world/phys/Vec3
      // 1c8: dup
      // 1c9: dconst_0
      // 1ca: dconst_1
      // 1cb: dconst_0
      // 1cc: invokespecial net/minecraft/world/phys/Vec3.<init> (DDD)V
      // 1cf: astore 9
      // 1d1: getstatic me/octo/client/utils/lIllIIlIlIlIlllllIlIIIIlIIlllllllIlllIllIIIlllIIlIIlIllllllllIlIlIlllIlIIIIllIlIIIllI.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI Lme/octo/client/utils/lIllIIlIlIlIlllllIlIIIIlIIlllllllIlllIllIIIlllIIlIIlIllllllllIlIlIlllIlIIIIllIlIIIllI;
      // 1d4: aload 3
      // 1d5: aload 5
      // 1d7: invokevirtual me/octo/client/utils/lIllIIlIlIlIlllllIlIIIIlIIlllllllIlllIllIIIlllIIlIIlIllllllllIlIlIlllIlIIIIllIlIIIllI.a (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;)Ljava/util/ArrayList;
      // 1da: astore 10
      // 1dc: bipush 0
      // 1dd: istore 11
      // 1df: bipush 8
      // 1e1: istore 12
      // 1e3: bipush 5
      // 1e4: anewarray 598
      // 1e7: astore 14
      // 1e9: aload 14
      // 1eb: bipush 0
      // 1ec: ldc_w -25.0
      // 1ef: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 1f2: aastore
      // 1f3: aload 14
      // 1f5: bipush 1
      // 1f6: ldc_w -15.0
      // 1f9: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 1fc: aastore
      // 1fd: aload 14
      // 1ff: bipush 2
      // 200: fconst_0
      // 201: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 204: aastore
      // 205: aload 14
      // 207: bipush 3
      // 208: ldc_w 15.0
      // 20b: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 20e: aastore
      // 20f: aload 14
      // 211: bipush 4
      // 212: ldc_w 25.0
      // 215: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 218: aastore
      // 219: aload 14
      // 21b: invokestatic kotlin/collections/CollectionsKt.listOf ([Ljava/lang/Object;)Ljava/util/List;
      // 21e: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 223: astore 13
      // 225: aload 13
      // 227: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 22c: ifeq 314
      // 22f: aload 13
      // 231: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 236: checkcast java/lang/Number
      // 239: invokevirtual java/lang/Number.floatValue ()F
      // 23c: fstore 14
      // 23e: new me/octo/client/lIIIIllIIIlIIIlllIlllIIlIIIlIlIIllIIllIllIlIIIIlIllIIlIIllllllIllIIlIIIlIlIllIllllllI
      // 241: dup
      // 242: aload 0
      // 243: getfield me/octo/client/llIIIllIllIIllIIIlIllIIIIIlIIllIlIIIIlIlllIlllllllIllIIlIIlIlIIlllIIllllIlllIlIllIIII.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII Lme/octo/client/lIIIIllIIIlIIIlllIlllIIlIIIlIlIIllIIllIllIlIIIIlIllIIlIIllllllIllIIlIIIlIlIllIllllllI;
      // 246: invokevirtual me/octo/client/lIIIIllIIIlIIIlllIlllIIlIIIlIlIIllIIllIllIlIIIIlIllIIlIIllllllIllIIlIIIlIlIllIllllllI.a ()F
      // 249: fload 14
      // 24b: fadd
      // 24c: invokespecial me/octo/client/lIIIIllIIIlIIIlllIlllIIlIIIlIlIIllIIllIllIlIIIIlIllIIlIIllllllIllIIlIIIlIlIllIllllllI.<init> (F)V
      // 24f: astore 15
      // 251: aload 3
      // 252: astore 16
      // 254: bipush 1
      // 255: istore 17
      // 257: aload 16
      // 259: aload 15
      // 25b: invokevirtual me/octo/client/lIIIIllIIIlIIIlllIlllIIlIIIlIlIIllIIllIllIlIIIIlIllIIlIIllllllIllIIlIIIlIlIllIllllllI.b ()Lnet/minecraft/world/phys/Vec3;
      // 25e: invokevirtual net/minecraft/world/phys/Vec3.add (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
      // 261: dup
      // 262: sipush 26595
      // 265: sipush 22034
      // 268: pop2
      // 269: ldc_w "add(...)"
      // 26c: invokestatic kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue (Ljava/lang/Object;Ljava/lang/String;)V
      // 26f: astore 16
      // 271: aload 0
      // 272: getfield me/octo/client/llIIIllIllIIllIIIlIllIIIIIlIIllIlIIIIlIlllIlllllllIllIIlIIlIlIIlllIIllllIlllIlIllIIII.IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII Lnet/minecraft/client/Minecraft;
      // 275: getfield net/minecraft/client/Minecraft.level Lnet/minecraft/client/multiplayer/ClientLevel;
      // 278: dup
      // 279: invokestatic kotlin/jvm/internal/Intrinsics.checkNotNull (Ljava/lang/Object;)V
      // 27c: aload 16
      // 27e: checkcast net/minecraft/core/Position
      // 281: invokestatic net/minecraft/core/BlockPos.containing (Lnet/minecraft/core/Position;)Lnet/minecraft/core/BlockPos;
      // 284: invokevirtual net/minecraft/client/multiplayer/ClientLevel.getBlockState (Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/level/block/state/BlockState;
      // 287: invokevirtual net/minecraft/world/level/block/state/BlockState.getBlock ()Lnet/minecraft/world/level/block/Block;
      // 28a: dup
      // 28b: sipush 26579
      // 28e: sipush -2244
      // 291: pop2
      // 292: ldc_w "getBlock(...)"
      // 295: invokestatic kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue (Ljava/lang/Object;Ljava/lang/String;)V
      // 298: astore 18
      // 29a: aload 0
      // 29b: getfield me/octo/client/llIIIllIllIIllIIIlIllIIIIIlIIllIlIIIIlIlllIlllllllIllIIlIIlIlIIlllIIllllIlllIlIllIIII.IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII Lnet/minecraft/client/Minecraft;
      // 29e: getfield net/minecraft/client/Minecraft.level Lnet/minecraft/client/multiplayer/ClientLevel;
      // 2a1: dup
      // 2a2: invokestatic kotlin/jvm/internal/Intrinsics.checkNotNull (Ljava/lang/Object;)V
      // 2a5: aload 16
      // 2a7: dconst_0
      // 2a8: dconst_1
      // 2a9: dconst_0
      // 2aa: invokevirtual net/minecraft/world/phys/Vec3.add (DDD)Lnet/minecraft/world/phys/Vec3;
      // 2ad: checkcast net/minecraft/core/Position
      // 2b0: invokestatic net/minecraft/core/BlockPos.containing (Lnet/minecraft/core/Position;)Lnet/minecraft/core/BlockPos;
      // 2b3: invokevirtual net/minecraft/client/multiplayer/ClientLevel.getBlockState (Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/level/block/state/BlockState;
      // 2b6: invokevirtual net/minecraft/world/level/block/state/BlockState.getBlock ()Lnet/minecraft/world/level/block/Block;
      // 2b9: dup
      // 2ba: sipush 26579
      // 2bd: sipush -2244
      // 2c0: pop2
      // 2c1: ldc_w "getBlock(...)"
      // 2c4: invokestatic kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue (Ljava/lang/Object;Ljava/lang/String;)V
      // 2c7: astore 19
      // 2c9: getstatic me/octo/client/lIIllIIIIIlIIlIIIIlIllllllIlllIlIlIllIIllIIIllIIIIlIlIlllIIllIIIlllIIIlIlIIIIllIIlllI.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl Lme/octo/client/lIIllIIIIIlIIlIIIIlIllllllIlllIlIlIllIIllIIIllIIIIlIlIlllIIllIIIlllIIIlIlIIIIllIIlllI;
      // 2cc: invokevirtual me/octo/client/lIIllIIIIIlIIlIIIIlIllllllIlllIlIlIllIIllIIIllIIIIlIlIlllIIllIIIlllIIIlIlIIIIllIIlllI.a ()Ljava/util/Set;
      // 2cf: aload 18
      // 2d1: invokeinterface java/util/Set.contains (Ljava/lang/Object;)Z 2
      // 2d6: ifne 2ff
      // 2d9: getstatic me/octo/client/lIIllIIIIIlIIlIIIIlIllllllIlllIlIlIllIIllIIIllIIIIlIlIlllIIllIIIlllIIIlIlIIIIllIIlllI.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl Lme/octo/client/lIIllIIIIIlIIlIIIIlIllllllIlllIlIlIllIIllIIIllIIIIlIlIlllIIllIIIlllIIIlIlIIIIllIIlllI;
      // 2dc: invokevirtual me/octo/client/lIIllIIIIIlIIlIIIIlIllllllIlllIlIlIllIIllIIIllIIIIlIlIlllIIllIIIlllIIIlIlIIIIllIIlllI.a ()Ljava/util/Set;
      // 2df: aload 19
      // 2e1: invokeinterface java/util/Set.contains (Ljava/lang/Object;)Z 2
      // 2e6: aload 1
      // 2e7: ifnull 304
      // 2ea: aload 1
      // 2eb: ifnull 304
      // 2ee: goto 2f5
      // 2f1: invokestatic me/octo/client/llIIIllIllIIllIIIlIllIIIIIlIIllIlIIIIlIlllIlllllllIllIIlIIlIlIIlllIIllllIlllIlIllIIII.a (Lkotlin/NoWhenBranchMatchedException;)Lkotlin/NoWhenBranchMatchedException;
      // 2f4: athrow
      // 2f5: ifeq 302
      // 2f8: goto 2ff
      // 2fb: invokestatic me/octo/client/llIIIllIllIIllIIIlIllIIIIIlIIllIlIIIIlIlllIlllllllIllIIlIIlIlIIlllIIllllIlllIlIllIIII.a (Lkotlin/NoWhenBranchMatchedException;)Lkotlin/NoWhenBranchMatchedException;
      // 2fe: athrow
      // 2ff: iinc 11 1
      // 302: iload 17
      // 304: iload 12
      // 306: if_icmpeq 225
      // 309: iinc 17 1
      // 30c: aload 1
      // 30d: ifnull 254
      // 310: aload 1
      // 311: ifnonnull 257
      // 314: iload 11
      // 316: aload 1
      // 317: ifnull 376
      // 31a: bipush 8
      // 31c: if_icmpge 375
      // 31f: goto 326
      // 322: invokestatic me/octo/client/llIIIllIllIIllIIIlIllIIIIIlIIllIlIIIIlIlllIlllllllIllIIlIIlIlIIlllIIllllIlllIlIllIIII.a (Lkotlin/NoWhenBranchMatchedException;)Lkotlin/NoWhenBranchMatchedException;
      // 325: athrow
      // 326: iload 11
      // 328: sipush 26601
      // 32b: sipush -16264
      // 32e: pop2
      // 32f: ldc_w "§c[NO BLOCKS] Only "
      // 332: swap
      // 333: sipush 26605
      // 336: sipush 19524
      // 339: pop2
      // 33a: ldc_w " mineable blocks in cone - avoiding"
      // 33d: invokedynamic makeConcatWithConstants (Ljava/lang/String;ILjava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001\u0001" ]
      // 342: invokestatic me/octo/client/utils/player/IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.g (Ljava/lang/String;)V
      // 345: getstatic me/octo/client/utils/IllIIlIllIIlIIlIIllIllllIlllIIIIlIllllIlIllllIIIllllIllIIlIllIIlllllllIIIlllIIIlIllII.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl Lme/octo/client/utils/IllIIlIllIIlIIlIIllIllllIlllIIIIlIllllIlIllllIIIllllIllIIlIllIIlllllllIIIlllIIIlIllII;
      // 348: ldc2_w 3000
      // 34b: sipush 26600
      // 34e: sipush 1931
      // 351: pop2
      // 352: ldc_w "NO BLOCKS"
      // 355: sipush 26618
      // 358: sipush -32188
      // 35b: pop2
      // 35c: ldc_w "No mineable blocks ahead!"
      // 35f: getstatic me/octo/client/utils/IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll.lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI Lme/octo/client/utils/IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll;
      // 362: invokevirtual me/octo/client/utils/IllIIlIllIIlIIlIIllIllllIlllIIIIlIllllIlIllllIIIllllIllIIlIllIIlllllllIIIlllIIIlIllII.b (JLjava/lang/String;Ljava/lang/String;Lme/octo/client/utils/IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll;)V
      // 365: new kotlin/Pair
      // 368: dup
      // 369: getstatic me/octo/client/IllIIlIllIIIllIlIIlIIIlllllllllIIIIIIIIIlIlllIIIlIlIIIlIlIIlllIIIlIllllIIlIlIIlIlllIl.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII Lme/octo/client/IllIIlIllIIIllIlIIlIIIlllllllllIIIIIIIIIlIlllIIIlIlIIIlIlIIlllIIIlIllllIIlIlIIlIlllIl;
      // 36c: aconst_null
      // 36d: invokespecial kotlin/Pair.<init> (Ljava/lang/Object;Ljava/lang/Object;)V
      // 370: areturn
      // 371: invokestatic me/octo/client/llIIIllIllIIllIIIlIllIIIIIlIIllIlIIIIlIlllIlllllllIllIIlIIlIlIIlllIIllllIlllIlIllIIII.a (Lkotlin/NoWhenBranchMatchedException;)Lkotlin/NoWhenBranchMatchedException;
      // 374: athrow
      // 375: bipush 0
      // 376: istore 13
      // 378: bipush 0
      // 379: istore 14
      // 37b: aload 10
      // 37d: checkcast java/lang/Iterable
      // 380: astore 16
      // 382: bipush 0
      // 383: istore 17
      // 385: aload 16
      // 387: new me/octo/client/llIIIllIllIIllIIIlIllIIIIIlIIllIlIIIIlIlllIlllllllIllIIlIIlIlIIlllIIllllIlllIlIllIIII$IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI
      // 38a: dup
      // 38b: invokespecial me/octo/client/llIIIllIllIIllIIIlIllIIIIIlIIllIlIIIIlIlllIlllllllIllIIlIIlIlIIlllIIllllIlllIlIllIIII$IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.<init> ()V
      // 38e: checkcast java/util/Comparator
      // 391: invokestatic kotlin/collections/CollectionsKt.sortedWith (Ljava/lang/Iterable;Ljava/util/Comparator;)Ljava/util/List;
      // 394: checkcast java/lang/Iterable
      // 397: bipush 5
      // 398: invokestatic kotlin/collections/CollectionsKt.take (Ljava/lang/Iterable;I)Ljava/util/List;
      // 39b: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 3a0: astore 15
      // 3a2: aload 15
      // 3a4: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 3a9: ifeq 456
      // 3ac: aload 15
      // 3ae: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 3b3: checkcast kotlin/Pair
      // 3b6: astore 16
      // 3b8: aload 16
      // 3ba: invokevirtual kotlin/Pair.component1 ()Ljava/lang/Object;
      // 3bd: checkcast net/minecraft/core/BlockPos
      // 3c0: astore 17
      // 3c2: aload 16
      // 3c4: invokevirtual kotlin/Pair.component2 ()Ljava/lang/Object;
      // 3c7: checkcast net/minecraft/world/level/block/Block
      // 3ca: astore 18
      // 3cc: aload 1
      // 3cd: ifnull 4c4
      // 3d0: aload 18
      // 3d2: ifnull 3fd
      // 3d5: goto 3dc
      // 3d8: invokestatic me/octo/client/llIIIllIllIIllIIIlIllIIIIIlIIllIlIIIIlIlllIlllllllIllIIlIIlIlIIlllIIllllIlllIlIllIIII.a (Lkotlin/NoWhenBranchMatchedException;)Lkotlin/NoWhenBranchMatchedException;
      // 3db: athrow
      // 3dc: getstatic me/octo/client/lIIllIIIIIlIIlIIIIlIllllllIlllIlIlIllIIllIIIllIIIIlIlIlllIIllIIIlllIIIlIlIIIIllIIlllI.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl Lme/octo/client/lIIllIIIIIlIIlIIIIlIllllllIlllIlIlIllIIllIIIllIIIIlIlIlllIIllIIIlllIIIlIlIIIIllIIlllI;
      // 3df: invokevirtual me/octo/client/lIIllIIIIIlIIlIIIIlIllllllIlllIlIlIllIIllIIIllIIIIlIlIlllIIllIIIlllIIIlIlIIIIllIIlllI.a ()Ljava/util/Set;
      // 3e2: aload 18
      // 3e4: invokeinterface java/util/Set.contains (Ljava/lang/Object;)Z 2
      // 3e9: ifeq 3fd
      // 3ec: goto 3f3
      // 3ef: invokestatic me/octo/client/llIIIllIllIIllIIIlIllIIIIIlIIllIlIIIIlIlllIlllllllIllIIlIIlIlIIlllIIllllIlllIlIllIIII.a (Lkotlin/NoWhenBranchMatchedException;)Lkotlin/NoWhenBranchMatchedException;
      // 3f2: athrow
      // 3f3: iinc 14 1
      // 3f6: goto 3fd
      // 3f9: invokestatic me/octo/client/llIIIllIllIIllIIIlIllIIIIIlIIllIlIIIIlIlllIlllllllIllIIlIIlIlIIlllIIllllIlllIlIllIIII.a (Lkotlin/NoWhenBranchMatchedException;)Lkotlin/NoWhenBranchMatchedException;
      // 3fc: athrow
      // 3fd: getstatic me/octo/client/utils/lIllIIlIlIlIlllllIlIIIIlIIlllllllIlllIllIIIlllIIlIIlIllllllllIlIlIlllIlIIIIllIlIIIllI.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI Lme/octo/client/utils/lIllIIlIlIlIlllllIlIIIIlIIlllllllIlllIllIIIlllIIlIIlIllllllllIlIlIlllIlIIIIllIlIIIllI;
      // 400: aload 17
      // 402: bipush 0
      // 403: bipush -1
      // 404: bipush 0
      // 405: invokevirtual net/minecraft/core/BlockPos.offset (III)Lnet/minecraft/core/BlockPos;
      // 408: dup
      // 409: sipush 26598
      // 40c: sipush -21838
      // 40f: pop2
      // 410: ldc "offset(...)"
      // 412: invokestatic kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue (Ljava/lang/Object;Ljava/lang/String;)V
      // 415: invokevirtual me/octo/client/utils/lIllIIlIlIlIlllllIlIIIIlIIlllllllIlllIllIIIlllIIlIIlIllllllllIlIlIlllIlIIIIllIlIIIllI.d (Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/phys/Vec3;
      // 418: checkcast net/minecraft/core/Position
      // 41b: invokestatic net/minecraft/core/BlockPos.containing (Lnet/minecraft/core/Position;)Lnet/minecraft/core/BlockPos;
      // 41e: dup
      // 41f: sipush 26584
      // 422: sipush -15200
      // 425: pop2
      // 426: ldc_w "containing(...)"
      // 429: invokestatic kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue (Ljava/lang/Object;Ljava/lang/String;)V
      // 42c: astore 19
      // 42e: aload 1
      // 42f: ifnull 452
      // 432: aload 0
      // 433: getfield me/octo/client/llIIIllIllIIllIIIlIllIIIIIlIIllIlIIIIlIlllIlllllllIllIIlIIlIlIIlllIIllllIlllIlIllIIII.IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII Lnet/minecraft/client/Minecraft;
      // 436: getfield net/minecraft/client/Minecraft.level Lnet/minecraft/client/multiplayer/ClientLevel;
      // 439: dup
      // 43a: invokestatic kotlin/jvm/internal/Intrinsics.checkNotNull (Ljava/lang/Object;)V
      // 43d: aload 19
      // 43f: invokevirtual net/minecraft/client/multiplayer/ClientLevel.getBlockState (Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/level/block/state/BlockState;
      // 442: invokevirtual net/minecraft/world/level/block/state/BlockState.isAir ()Z
      // 445: ifeq 3a2
      // 448: goto 44f
      // 44b: invokestatic me/octo/client/llIIIllIllIIllIIIlIllIIIIIlIIllIlIIIIlIlllIlllllllIllIIlIIlIlIIlllIIllllIlllIlIllIIII.a (Lkotlin/NoWhenBranchMatchedException;)Lkotlin/NoWhenBranchMatchedException;
      // 44e: athrow
      // 44f: iinc 13 1
      // 452: aload 1
      // 453: ifnonnull 3a2
      // 456: iload 14
      // 458: aload 1
      // 459: ifnull 4c6
      // 45c: ifle 4c4
      // 45f: goto 466
      // 462: invokestatic me/octo/client/llIIIllIllIIllIIIlIllIIIIIlIIllIlIIIIlIlllIlllllllIllIIlIIlIlIIlllIIllllIlllIlIllIIII.a (Lkotlin/NoWhenBranchMatchedException;)Lkotlin/NoWhenBranchMatchedException;
      // 465: athrow
      // 466: iload 13
      // 468: bipush 2
      // 469: aload 1
      // 46a: ifnull 4d2
      // 46d: goto 474
      // 470: invokestatic me/octo/client/llIIIllIllIIllIIIlIllIIIIIlIIllIlIIIIlIlllIlllllllIllIIlIIlIlIIlllIIllllIlllIlIllIIII.a (Lkotlin/NoWhenBranchMatchedException;)Lkotlin/NoWhenBranchMatchedException;
      // 473: athrow
      // 474: if_icmplt 4c4
      // 477: goto 47e
      // 47a: invokestatic me/octo/client/llIIIllIllIIllIIIlIllIIIIIlIIllIlIIIIlIlllIlllllllIllIIlIIlIlIIlllIIllllIlllIlIllIIII.a (Lkotlin/NoWhenBranchMatchedException;)Lkotlin/NoWhenBranchMatchedException;
      // 47d: athrow
      // 47e: iload 14
      // 480: sipush 26611
      // 483: sipush -4597
      // 486: pop2
      // 487: ldc_w "§e[THIN LAYER] Mining through gap - "
      // 48a: swap
      // 48b: sipush 26593
      // 48e: sipush -22767
      // 491: pop2
      // 492: ldc_w " blocks ahead"
      // 495: invokedynamic makeConcatWithConstants (Ljava/lang/String;ILjava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001\u0001" ]
      // 49a: invokestatic me/octo/client/utils/player/IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.g (Ljava/lang/String;)V
      // 49d: getstatic me/octo/client/utils/IllIIlIllIIlIIlIIllIllllIlllIIIIlIllllIlIllllIIIllllIllIIlIllIIlllllllIIIlllIIIlIllII.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl Lme/octo/client/utils/IllIIlIllIIlIIlIIllIllllIlllIIIIlIllllIlIllllIIIllllIllIIlIllIIlllllllIIIlllIIIlIllII;
      // 4a0: ldc2_w 3000
      // 4a3: sipush 26623
      // 4a6: sipush -14182
      // 4a9: pop2
      // 4aa: ldc_w "THIN LAYER"
      // 4ad: sipush 26583
      // 4b0: sipush 3633
      // 4b3: pop2
      // 4b4: ldc_w "Avoiding Thin Layer!"
      // 4b7: getstatic me/octo/client/utils/IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll.lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI Lme/octo/client/utils/IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll;
      // 4ba: invokevirtual me/octo/client/utils/IllIIlIllIIlIIlIIllIllllIlllIIIIlIllllIlIllllIIIllllIllIIlIllIIlllllllIIIlllIIIlIllII.b (JLjava/lang/String;Ljava/lang/String;Lme/octo/client/utils/IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll;)V
      // 4bd: goto 4c4
      // 4c0: invokestatic me/octo/client/llIIIllIllIIllIIIlIllIIIIIlIIllIlIIIIlIlllIlllllllIllIIlIIlIlIIlllIIllllIlllIlIllIIII.a (Lkotlin/NoWhenBranchMatchedException;)Lkotlin/NoWhenBranchMatchedException;
      // 4c3: athrow
      // 4c4: iload 13
      // 4c6: aload 1
      // 4c7: ifnull 4d7
      // 4ca: bipush 2
      // 4cb: goto 4d2
      // 4ce: invokestatic me/octo/client/llIIIllIllIIllIIIlIllIIIIIlIIllIlIIIIlIlllIlllllllIllIIlIIlIlIIlllIIllllIlllIlIllIIII.a (Lkotlin/NoWhenBranchMatchedException;)Lkotlin/NoWhenBranchMatchedException;
      // 4d1: athrow
      // 4d2: if_icmplt 517
      // 4d5: iload 14
      // 4d7: ifne 517
      // 4da: sipush 26615
      // 4dd: sipush -10561
      // 4e0: pop2
      // 4e1: ldc_w "§c[AIR GAP] Detected - avoiding"
      // 4e4: invokestatic me/octo/client/utils/player/IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.g (Ljava/lang/String;)V
      // 4e7: getstatic me/octo/client/utils/IllIIlIllIIlIIlIIllIllllIlllIIIIlIllllIlIllllIIIllllIllIIlIllIIlllllllIIIlllIIIlIllII.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl Lme/octo/client/utils/IllIIlIllIIlIIlIIllIllllIlllIIIIlIllllIlIllllIIIllllIllIIlIllIIlllllllIIIlllIIIlIllII;
      // 4ea: ldc2_w 3000
      // 4ed: sipush 26622
      // 4f0: sipush -32725
      // 4f3: pop2
      // 4f4: ldc_w "AIR GAP"
      // 4f7: sipush 26581
      // 4fa: sipush -26570
      // 4fd: pop2
      // 4fe: ldc_w "Avoiding Air Gap!"
      // 501: getstatic me/octo/client/utils/IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll.lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI Lme/octo/client/utils/IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll;
      // 504: invokevirtual me/octo/client/utils/IllIIlIllIIlIIlIIllIllllIlllIIIIlIllllIlIllllIIIllllIllIIlIllIIlllllllIIIlllIIIlIllII.b (JLjava/lang/String;Ljava/lang/String;Lme/octo/client/utils/IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll;)V
      // 507: new kotlin/Pair
      // 50a: dup
      // 50b: getstatic me/octo/client/IllIIlIllIIIllIlIIlIIIlllllllllIIIIIIIIIlIlllIIIlIlIIIlIlIIlllIIIlIllllIIlIlIIlIlllIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl Lme/octo/client/IllIIlIllIIIllIlIIlIIIlllllllllIIIIIIIIIlIlllIIIlIlIIIlIlIIlllIIIlIllllIIlIlIIlIlllIl;
      // 50e: aconst_null
      // 50f: invokespecial kotlin/Pair.<init> (Ljava/lang/Object;Ljava/lang/Object;)V
      // 512: areturn
      // 513: invokestatic me/octo/client/llIIIllIllIIllIIIlIllIIIIIlIIllIlIIIIlIlllIlllllllIllIIlIIlIlIIlllIIllllIlllIlIllIIII.a (Lkotlin/NoWhenBranchMatchedException;)Lkotlin/NoWhenBranchMatchedException;
      // 516: athrow
      // 517: aload 10
      // 519: checkcast java/util/Collection
      // 51c: getstatic me/octo/client/utils/lIllIIlIlIlIlllllIlIIIIlIIlllllllIlllIllIIIlllIIlIIlIllllllllIlIlIlllIlIIIIllIlIIIllI.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI Lme/octo/client/utils/lIllIIlIlIlIlllllIlIIIIlIIlllllllIlllIllIIIlllIIlIIlIllllllllIlIlIlllIlIIIIllIlIIIllI;
      // 51f: aload 3
      // 520: aload 9
      // 522: invokevirtual net/minecraft/world/phys/Vec3.add (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
      // 525: dup
      // 526: sipush 26595
      // 529: sipush 22034
      // 52c: pop2
      // 52d: ldc_w "add(...)"
      // 530: invokestatic kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue (Ljava/lang/Object;Ljava/lang/String;)V
      // 533: aload 5
      // 535: aload 9
      // 537: invokevirtual net/minecraft/world/phys/Vec3.add (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
      // 53a: dup
      // 53b: sipush 26595
      // 53e: sipush 22034
      // 541: pop2
      // 542: ldc_w "add(...)"
      // 545: invokestatic kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue (Ljava/lang/Object;Ljava/lang/String;)V
      // 548: invokevirtual me/octo/client/utils/lIllIIlIlIlIlllllIlIIIIlIIlllllllIlllIllIIIlllIIlIIlIllllllllIlIlIlllIlIIIIllIlIIIllI.a (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;)Ljava/util/ArrayList;
      // 54b: checkcast java/lang/Iterable
      // 54e: invokestatic kotlin/collections/CollectionsKt.plus (Ljava/util/Collection;Ljava/lang/Iterable;)Ljava/util/List;
      // 551: astore 15
      // 553: aload 15
      // 555: checkcast java/lang/Iterable
      // 558: astore 17
      // 55a: bipush 0
      // 55b: istore 18
      // 55d: aload 17
      // 55f: new me/octo/client/llIIIllIllIIllIIIlIllIIIIIlIIllIlIIIIlIlllIlllllllIllIIlIIlIlIIlllIIllllIlllIlIllIIII$IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll
      // 562: dup
      // 563: invokespecial me/octo/client/llIIIllIllIIllIIIlIllIIIIIlIIllIlIIIIlIlllIlllllllIllIIlIIlIlIIlllIIllllIlllIlIllIIII$IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll.<init> ()V
      // 566: checkcast java/util/Comparator
      // 569: invokestatic kotlin/collections/CollectionsKt.sortedWith (Ljava/lang/Iterable;Ljava/util/Comparator;)Ljava/util/List;
      // 56c: checkcast java/lang/Iterable
      // 56f: bipush 10
      // 571: invokestatic kotlin/collections/CollectionsKt.take (Ljava/lang/Iterable;I)Ljava/util/List;
      // 574: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 579: astore 16
      // 57b: aload 16
      // 57d: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 582: ifeq 640
      // 585: aload 16
      // 587: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 58c: checkcast kotlin/Pair
      // 58f: astore 17
      // 591: aload 17
      // 593: invokevirtual kotlin/Pair.component1 ()Ljava/lang/Object;
      // 596: checkcast net/minecraft/core/BlockPos
      // 599: astore 18
      // 59b: aload 17
      // 59d: invokevirtual kotlin/Pair.component2 ()Ljava/lang/Object;
      // 5a0: checkcast net/minecraft/world/level/block/Block
      // 5a3: astore 19
      // 5a5: aload 1
      // 5a6: ifnull 5be
      // 5a9: aload 19
      // 5ab: dup
      // 5ac: ifnonnull 5c1
      // 5af: goto 5b6
      // 5b2: invokestatic me/octo/client/llIIIllIllIIllIIIlIllIIIIIlIIllIlIIIIlIlllIlllllllIllIIlIIlIlIIlllIIllllIlllIlIllIIII.a (Lkotlin/NoWhenBranchMatchedException;)Lkotlin/NoWhenBranchMatchedException;
      // 5b5: athrow
      // 5b6: pop
      // 5b7: goto 5be
      // 5ba: invokestatic me/octo/client/llIIIllIllIIllIIIlIllIIIIIlIIllIlIIIIlIlllIlllllllIllIIlIIlIlIIlllIIllllIlllIlIllIIII.a (Lkotlin/NoWhenBranchMatchedException;)Lkotlin/NoWhenBranchMatchedException;
      // 5bd: athrow
      // 5be: goto 57b
      // 5c1: astore 20
      // 5c3: getstatic me/octo/client/lIIllIIIIIlIIlIIIIlIllllllIlllIlIlIllIIllIIIllIIIIlIlIlllIIllIIIlllIIIlIlIIIIllIIlllI.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl Lme/octo/client/lIIllIIIIIlIIlIIIIlIllllllIlllIlIlIllIIllIIIllIIIIlIlIlllIIllIIIlllIIIlIlIIIIllIIlllI;
      // 5c6: invokevirtual me/octo/client/lIIllIIIIIlIIlIIIIlIllllllIlllIlIlIllIIllIIIllIIIIlIlIlllIIllIIIlllIIIlIlIIIIllIIlllI.b ()Ljava/util/Set;
      // 5c9: aload 20
      // 5cb: invokeinterface java/util/Set.contains (Ljava/lang/Object;)Z 2
      // 5d0: aload 1
      // 5d1: ifnull 5f7
      // 5d4: ifeq 5ef
      // 5d7: goto 5de
      // 5da: invokestatic me/octo/client/llIIIllIllIIllIIIlIllIIIIIlIIllIlIIIIlIlllIlllllllIllIIlIIlIlIIlllIIllllIlllIlIllIIII.a (Lkotlin/NoWhenBranchMatchedException;)Lkotlin/NoWhenBranchMatchedException;
      // 5dd: athrow
      // 5de: new kotlin/Pair
      // 5e1: dup
      // 5e2: getstatic me/octo/client/IllIIlIllIIIllIlIIlIIIlllllllllIIIIIIIIIlIlllIIIlIlIIIlIlIIlllIIIlIllllIIlIlIIlIlllIl.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl Lme/octo/client/IllIIlIllIIIllIlIIlIIIlllllllllIIIIIIIIIlIlllIIIlIlIIIlIlIIlllIIIlIllllIIlIlIIlIlllIl;
      // 5e5: aload 18
      // 5e7: invokespecial kotlin/Pair.<init> (Ljava/lang/Object;Ljava/lang/Object;)V
      // 5ea: areturn
      // 5eb: invokestatic me/octo/client/llIIIllIllIIllIIIlIllIIIIIlIIllIlIIIIlIlllIlllllllIllIIlIIlIlIIlllIIllllIlllIlIllIIII.a (Lkotlin/NoWhenBranchMatchedException;)Lkotlin/NoWhenBranchMatchedException;
      // 5ee: athrow
      // 5ef: aload 20
      // 5f1: invokevirtual net/minecraft/world/level/block/Block.defaultBlockState ()Lnet/minecraft/world/level/block/state/BlockState;
      // 5f4: invokevirtual net/minecraft/world/level/block/state/BlockState.isAir ()Z
      // 5f7: aload 1
      // 5f8: ifnull 612
      // 5fb: ifne 57b
      // 5fe: goto 605
      // 601: invokestatic me/octo/client/llIIIllIllIIllIIIlIllIIIIIlIIllIlIIIIlIlllIlllllllIllIIlIIlIlIIlllIIllllIlllIlIllIIII.a (Lkotlin/NoWhenBranchMatchedException;)Lkotlin/NoWhenBranchMatchedException;
      // 604: athrow
      // 605: getstatic me/octo/client/lIIllIIIIIlIIlIIIIlIllllllIlllIlIlIllIIllIIIllIIIIlIlIlllIIllIIIlllIIIlIlIIIIllIIlllI.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl Lme/octo/client/lIIllIIIIIlIIlIIIIlIllllllIlllIlIlIllIIllIIIllIIIIlIlIlllIIllIIIlllIIIlIlIIIIllIIlllI;
      // 608: invokevirtual me/octo/client/lIIllIIIIIlIIlIIIIlIllllllIlllIlIlIllIIllIIIllIIIIlIlIlllIIllIIIlllIIIlIlIIIIllIIlllI.a ()Ljava/util/Set;
      // 60b: aload 20
      // 60d: invokeinterface java/util/Set.contains (Ljava/lang/Object;)Z 2
      // 612: aload 1
      // 613: ifnull 62d
      // 616: ifne 57b
      // 619: goto 620
      // 61c: invokestatic me/octo/client/llIIIllIllIIllIIIlIllIIIIIlIIllIlIIIIlIlllIlllllllIllIIlIIlIlIIlllIIllllIlllIlIllIIII.a (Lkotlin/NoWhenBranchMatchedException;)Lkotlin/NoWhenBranchMatchedException;
      // 61f: athrow
      // 620: getstatic me/octo/client/lIIllIIIIIlIIlIIIIlIllllllIlllIlIlIllIIllIIIllIIIIlIlIlllIIllIIIlllIIIlIlIIIIllIIlllI.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl Lme/octo/client/lIIllIIIIIlIIlIIIIlIllllllIlllIlIlIllIIllIIIllIIIIlIlIlllIIllIIIlllIIIlIlIIIIllIIlllI;
      // 623: invokevirtual me/octo/client/lIIllIIIIIlIIlIIIIlIllllllIlllIlIlIllIIllIIIllIIIIlIlIlllIIllIIIlllIIIlIlIIIIllIIlllI.c ()Ljava/util/Set;
      // 626: aload 20
      // 628: invokeinterface java/util/Set.contains (Ljava/lang/Object;)Z 2
      // 62d: aload 1
      // 62e: ifnull 582
      // 631: ifne 57b
      // 634: new kotlin/Pair
      // 637: dup
      // 638: getstatic me/octo/client/IllIIlIllIIIllIlIIlIIIlllllllllIIIIIIIIIlIlllIIIlIlIIIlIlIIlllIIIlIllllIIlIlIIlIlllIl.IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII Lme/octo/client/IllIIlIllIIIllIlIIlIIIlllllllllIIIIIIIIIlIlllIIIlIlIIIlIlIIlllIIIlIllllIIlIlIIlIlllIl;
      // 63b: aconst_null
      // 63c: invokespecial kotlin/Pair.<init> (Ljava/lang/Object;Ljava/lang/Object;)V
      // 63f: areturn
      // 640: aload 15
      // 642: checkcast java/lang/Iterable
      // 645: astore 16
      // 647: bipush 0
      // 648: istore 17
      // 64a: aload 16
      // 64c: aload 1
      // 64d: ifnull 686
      // 650: instanceof java/util/Collection
      // 653: ifeq 684
      // 656: goto 65d
      // 659: invokestatic me/octo/client/llIIIllIllIIllIIIlIllIIIIIlIIllIlIIIIlIlllIlllllllIllIIlIIlIlIIlllIIllllIlllIlIllIIII.a (Lkotlin/NoWhenBranchMatchedException;)Lkotlin/NoWhenBranchMatchedException;
      // 65c: athrow
      // 65d: aload 16
      // 65f: checkcast java/util/Collection
      // 662: aload 1
      // 663: ifnull 686
      // 666: goto 66d
      // 669: invokestatic me/octo/client/llIIIllIllIIllIIIlIllIIIIIlIIllIlIIIIlIlllIlllllllIllIIlIIlIlIIlllIIllllIlllIlIllIIII.a (Lkotlin/NoWhenBranchMatchedException;)Lkotlin/NoWhenBranchMatchedException;
      // 66c: athrow
      // 66d: invokeinterface java/util/Collection.isEmpty ()Z 1
      // 672: ifeq 684
      // 675: goto 67c
      // 678: invokestatic me/octo/client/llIIIllIllIIllIIIlIllIIIIIlIIllIlIIIIlIlllIlllllllIllIIlIIlIlIIlllIIllllIlllIlIllIIII.a (Lkotlin/NoWhenBranchMatchedException;)Lkotlin/NoWhenBranchMatchedException;
      // 67b: athrow
      // 67c: bipush 0
      // 67d: goto 6c8
      // 680: invokestatic me/octo/client/llIIIllIllIIllIIIlIllIIIIIlIIllIlIIIIlIlllIlllllllIllIIlIIlIlIIlllIIllllIlllIlIllIIII.a (Lkotlin/NoWhenBranchMatchedException;)Lkotlin/NoWhenBranchMatchedException;
      // 683: athrow
      // 684: aload 16
      // 686: invokeinterface java/lang/Iterable.iterator ()Ljava/util/Iterator; 1
      // 68b: astore 18
      // 68d: aload 18
      // 68f: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 694: ifeq 6c7
      // 697: aload 18
      // 699: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 69e: astore 19
      // 6a0: aload 19
      // 6a2: checkcast kotlin/Pair
      // 6a5: astore 20
      // 6a7: bipush 0
      // 6a8: istore 21
      // 6aa: aload 20
      // 6ac: invokevirtual kotlin/Pair.component2 ()Ljava/lang/Object;
      // 6af: checkcast net/minecraft/world/level/block/Block
      // 6b2: astore 22
      // 6b4: aload 22
      // 6b6: getstatic net/minecraft/world/level/block/Blocks.BEDROCK Lnet/minecraft/world/level/block/Block;
      // 6b9: invokestatic kotlin/jvm/internal/Intrinsics.areEqual (Ljava/lang/Object;Ljava/lang/Object;)Z
      // 6bc: ifeq 68d
      // 6bf: bipush 1
      // 6c0: aload 1
      // 6c1: ifnull 6bc
      // 6c4: goto 6c8
      // 6c7: bipush 0
      // 6c8: ifeq 6db
      // 6cb: new kotlin/Pair
      // 6ce: dup
      // 6cf: getstatic me/octo/client/IllIIlIllIIIllIlIIlIIIlllllllllIIIIIIIIIlIlllIIIlIlIIIlIlIIlllIIIlIllllIIlIlIIlIlllIl.lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI Lme/octo/client/IllIIlIllIIIllIlIIlIIIlllllllllIIIIIIIIIlIlllIIIlIlIIIlIlIIlllIIIlIllllIIlIlIIlIlllIl;
      // 6d2: aconst_null
      // 6d3: invokespecial kotlin/Pair.<init> (Ljava/lang/Object;Ljava/lang/Object;)V
      // 6d6: areturn
      // 6d7: invokestatic me/octo/client/llIIIllIllIIllIIIlIllIIIIIlIIllIlIIIIlIlllIlllllllIllIIlIIlIlIIlllIIllllIlllIlIllIIII.a (Lkotlin/NoWhenBranchMatchedException;)Lkotlin/NoWhenBranchMatchedException;
      // 6da: athrow
      // 6db: getstatic me/octo/client/utils/player/lIlIIIlIlIllllllIllllIIIIllIlllIIllIlllIlIIllIlllllllIllIIIIlIIIIIIIIllllIIIlllIlIlII.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI Lme/octo/client/utils/player/lIlIIIlIlIllllllIllllIIIIllIlllIIllIlllIlIIllIlllllllIllIIIIlIIIIIIIIllllIIIlllIlIlII;
      // 6de: aload 3
      // 6df: aload 5
      // 6e1: invokevirtual me/octo/client/utils/player/lIlIIIlIlIllllllIllllIIIIllIlllIIllIlllIlIIllIlllllllIllIIIIlIIIIIIIIllllIIIlllIlIlII.a (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;)Lme/octo/client/utils/player/lllllIllIlIIllIIlIllllIlIIlIlllllIlIllllIIIlIllIlllllllllIllIIlllIIIIIlIllIIllllIlllI;
      // 6e4: astore 16
      // 6e6: new me/octo/client/lIIIIllIIIlIIIlllIlllIIlIIIlIlIIllIIllIllIlIIIIlIllIIlIIllllllIllIIlIIIlIlIllIllllllI
      // 6e9: dup
      // 6ea: aload 16
      // 6ec: invokevirtual me/octo/client/utils/player/lllllIllIlIIllIIlIllllIlIIlIlllllIlIllllIIIlIllIlllllllllIllIIlllIIIIIlIllIIllllIlllI.a ()F
      // 6ef: invokespecial me/octo/client/lIIIIllIIIlIIIlllIlllIIlIIIlIlIIllIIllIllIlIIIIlIllIIlIIllllllIllIIlIIIlIlIllIllllllI.<init> (F)V
      // 6f2: astore 17
      // 6f4: bipush 0
      // 6f5: istore 18
      // 6f7: bipush 55
      // 6f9: istore 19
      // 6fb: aload 15
      // 6fd: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 702: astore 20
      // 704: aload 20
      // 706: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 70b: ifeq 82a
      // 70e: aload 20
      // 710: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 715: checkcast kotlin/Pair
      // 718: astore 21
      // 71a: aload 21
      // 71c: invokevirtual kotlin/Pair.component1 ()Ljava/lang/Object;
      // 71f: checkcast net/minecraft/core/BlockPos
      // 722: astore 22
      // 724: aload 21
      // 726: invokevirtual kotlin/Pair.component2 ()Ljava/lang/Object;
      // 729: checkcast net/minecraft/world/level/block/Block
      // 72c: astore 23
      // 72e: getstatic me/octo/client/utils/lIllIIlIlIlIlllllIlIIIIlIIlllllllIlllIllIIIlllIIlIIlIllllllllIlIlIlllIlIIIIllIlIIIllI.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI Lme/octo/client/utils/lIllIIlIlIlIlllllIlIIIIlIIlllllllIlllIllIIIlllIIlIIlIllllllllIlIlIlllIlIIIIllIlIIIllI;
      // 731: aload 22
      // 733: invokevirtual me/octo/client/utils/lIllIIlIlIlIlllllIlIIIIlIIlllllllIlllIllIIIlllIIlIIlIllllllllIlIlIlllIlIIIIllIlIIIllI.d (Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/phys/Vec3;
      // 736: astore 24
      // 738: aload 1
      // 739: ifnull 776
      // 73c: aload 23
      // 73e: dup
      // 73f: ifnull 775
      // 742: invokevirtual net/minecraft/world/level/block/Block.defaultBlockState ()Lnet/minecraft/world/level/block/state/BlockState;
      // 745: dup
      // 746: ifnull 775
      // 749: goto 750
      // 74c: invokestatic me/octo/client/llIIIllIllIIllIIIlIllIIIIIlIIllIlIIIIlIlllIlllllllIllIIlIIlIlIIlllIIllllIlllIlIllIIII.a (Lkotlin/NoWhenBranchMatchedException;)Lkotlin/NoWhenBranchMatchedException;
      // 74f: athrow
      // 750: invokevirtual net/minecraft/world/level/block/state/BlockState.isAir ()Z
      // 753: aload 1
      // 754: ifnull 772
      // 757: goto 75e
      // 75a: invokestatic me/octo/client/llIIIllIllIIllIIIlIllIIIIIlIIllIlIIIIlIlllIlllllllIllIIlIIlIlIIlllIIllllIlllIlIllIIII.a (Lkotlin/NoWhenBranchMatchedException;)Lkotlin/NoWhenBranchMatchedException;
      // 75d: athrow
      // 75e: bipush 1
      // 75f: if_icmpne 771
      // 762: goto 769
      // 765: invokestatic me/octo/client/llIIIllIllIIllIIIlIllIIIIIlIIllIlIIIIlIlllIlllllllIllIIlIIlIlIIlllIIllllIlllIlIllIIII.a (Lkotlin/NoWhenBranchMatchedException;)Lkotlin/NoWhenBranchMatchedException;
      // 768: athrow
      // 769: bipush 1
      // 76a: goto 777
      // 76d: invokestatic me/octo/client/llIIIllIllIIllIIIlIllIIIIIlIIllIlIIIIlIlllIlllllllIllIIlIIlIlIIlllIIllllIlllIlIllIIII.a (Lkotlin/NoWhenBranchMatchedException;)Lkotlin/NoWhenBranchMatchedException;
      // 770: athrow
      // 771: bipush 0
      // 772: goto 777
      // 775: pop
      // 776: bipush 0
      // 777: ifeq 77d
      // 77a: iinc 18 1
      // 77d: iload 18
      // 77f: iload 19
      // 781: aload 1
      // 782: ifnull 817
      // 785: if_icmpge 813
      // 788: goto 78f
      // 78b: invokestatic me/octo/client/llIIIllIllIIllIIIlIllIIIIIlIIllIlIIIIlIlllIlllllllIllIIlIIlIlIIlllIIllllIlllIlIllIIII.a (Lkotlin/NoWhenBranchMatchedException;)Lkotlin/NoWhenBranchMatchedException;
      // 78e: athrow
      // 78f: aload 0
      // 790: getfield me/octo/client/llIIIllIllIIllIIIlIllIIIIIlIIllIlIIIIlIlllIlllllllIllIIlIIlIlIIlllIIllllIlllIlIllIIII.IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII Lnet/minecraft/client/Minecraft;
      // 793: getfield net/minecraft/client/Minecraft.level Lnet/minecraft/client/multiplayer/ClientLevel;
      // 796: dup
      // 797: invokestatic kotlin/jvm/internal/Intrinsics.checkNotNull (Ljava/lang/Object;)V
      // 79a: aload 24
      // 79c: aload 17
      // 79e: invokevirtual me/octo/client/lIIIIllIIIlIIIlllIlllIIlIIIlIlIIllIIllIllIlIIIIlIllIIlIIllllllIllIIlIIIlIlIllIllllllI.c ()Lnet/minecraft/world/phys/Vec3;
      // 7a1: invokevirtual net/minecraft/world/phys/Vec3.add (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
      // 7a4: checkcast net/minecraft/core/Position
      // 7a7: invokestatic net/minecraft/core/BlockPos.containing (Lnet/minecraft/core/Position;)Lnet/minecraft/core/BlockPos;
      // 7aa: invokevirtual net/minecraft/client/multiplayer/ClientLevel.getBlockState (Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/level/block/state/BlockState;
      // 7ad: invokevirtual net/minecraft/world/level/block/state/BlockState.isAir ()Z
      // 7b0: aload 1
      // 7b1: ifnull 7ca
      // 7b4: goto 7bb
      // 7b7: invokestatic me/octo/client/llIIIllIllIIllIIIlIllIIIIIlIIllIlIIIIlIlllIlllllllIllIIlIIlIlIIlllIIllllIlllIlIllIIII.a (Lkotlin/NoWhenBranchMatchedException;)Lkotlin/NoWhenBranchMatchedException;
      // 7ba: athrow
      // 7bb: ifeq 7c8
      // 7be: goto 7c5
      // 7c1: invokestatic me/octo/client/llIIIllIllIIllIIIlIllIIIIIlIIllIlIIIIlIlllIlllllllIllIIlIIlIlIIlllIIllllIlllIlIllIIII.a (Lkotlin/NoWhenBranchMatchedException;)Lkotlin/NoWhenBranchMatchedException;
      // 7c4: athrow
      // 7c5: iinc 18 1
      // 7c8: iload 18
      // 7ca: iload 19
      // 7cc: aload 1
      // 7cd: ifnull 817
      // 7d0: if_icmpge 813
      // 7d3: goto 7da
      // 7d6: invokestatic me/octo/client/llIIIllIllIIllIIIlIllIIIIIlIIllIlIIIIlIlllIlllllllIllIIlIIlIlIIlllIIllllIlllIlIllIIII.a (Lkotlin/NoWhenBranchMatchedException;)Lkotlin/NoWhenBranchMatchedException;
      // 7d9: athrow
      // 7da: aload 0
      // 7db: getfield me/octo/client/llIIIllIllIIllIIIlIllIIIIIlIIllIlIIIIlIlllIlllllllIllIIlIIlIlIIlllIIllllIlllIlIllIIII.IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII Lnet/minecraft/client/Minecraft;
      // 7de: getfield net/minecraft/client/Minecraft.level Lnet/minecraft/client/multiplayer/ClientLevel;
      // 7e1: dup
      // 7e2: invokestatic kotlin/jvm/internal/Intrinsics.checkNotNull (Ljava/lang/Object;)V
      // 7e5: aload 24
      // 7e7: aload 17
      // 7e9: invokevirtual me/octo/client/lIIIIllIIIlIIIlllIlllIIlIIIlIlIIllIIllIllIlIIIIlIllIIlIIllllllIllIIlIIIlIlIllIllllllI.d ()Lnet/minecraft/world/phys/Vec3;
      // 7ec: invokevirtual net/minecraft/world/phys/Vec3.add (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
      // 7ef: checkcast net/minecraft/core/Position
      // 7f2: invokestatic net/minecraft/core/BlockPos.containing (Lnet/minecraft/core/Position;)Lnet/minecraft/core/BlockPos;
      // 7f5: invokevirtual net/minecraft/client/multiplayer/ClientLevel.getBlockState (Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/level/block/state/BlockState;
      // 7f8: invokevirtual net/minecraft/world/level/block/state/BlockState.isAir ()Z
      // 7fb: aload 1
      // 7fc: ifnull 815
      // 7ff: goto 806
      // 802: invokestatic me/octo/client/llIIIllIllIIllIIIlIllIIIIIlIIllIlIIIIlIlllIlllllllIllIIlIIlIlIIlllIIllllIlllIlIllIIII.a (Lkotlin/NoWhenBranchMatchedException;)Lkotlin/NoWhenBranchMatchedException;
      // 805: athrow
      // 806: ifeq 813
      // 809: goto 810
      // 80c: invokestatic me/octo/client/llIIIllIllIIllIIIlIllIIIIIlIIllIlIIIIlIlllIlllllllIllIIlIIlIlIIlllIIllllIlllIlIllIIII.a (Lkotlin/NoWhenBranchMatchedException;)Lkotlin/NoWhenBranchMatchedException;
      // 80f: athrow
      // 810: iinc 18 1
      // 813: iload 18
      // 815: iload 19
      // 817: if_icmplt 704
      // 81a: new kotlin/Pair
      // 81d: dup
      // 81e: getstatic me/octo/client/IllIIlIllIIIllIlIIlIIIlllllllllIIIIIIIIIlIlllIIIlIlIIIlIlIIlllIIIlIllllIIlIlIIlIlllIl.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII Lme/octo/client/IllIIlIllIIIllIlIIlIIIlllllllllIIIIIIIIIlIlllIIIlIlIIIlIlIIlllIIIlIllllIIlIlIIlIlllIl;
      // 821: aconst_null
      // 822: invokespecial kotlin/Pair.<init> (Ljava/lang/Object;Ljava/lang/Object;)V
      // 825: aload 1
      // 826: ifnull 729
      // 829: areturn
      // 82a: aconst_null
      // 82b: areturn
   }

   public final void a(@NotNull IllIIlIllIIIllIlIIlIIIlllllllllIIIIIIIIIlIlllIIIlIlIIIlIlIIlllIIIlIllllIIlIlIIlIlllIl param1, @Nullable BlockPos param2) {
      int[] guard = IIIIIIIIlIlIIIllIlllIIIIlIIIIllIIllIlIIlIIllIlIlIllIIIllIlllIllIlIIlllIIIlIIIIIlllIIl.d();
      Intrinsics.checkNotNullParameter(param1, "obstruction");
      int branch = guard == null ? 1 : param1.ordinal();
      if (branch == 0 || branch == 3 || branch == 5) {
         this.a(IllIIlIllIIIllIlIIlIIIlllllllllIIIIIIIIIlIlllIIIlIlIIIlIlIIlllIIIlIllllIIlIlIIlIlllIl.IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII, param2);
         return;
      }

      if (branch == 1) {
         BlockPos pos = IllIIlIIIIlIIIlIlIlllllIIIIlllllIlIllIllIIllIIlllIllllIIIlIIIllIIlIIIIllIlIlIIIlllIll.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.s();
         ArrayList<Vec3> points = new ArrayList<>();
         if (guard != null) {
            Vec3 start = f(pos);
            if (start != null) {
               points.add(start);
            }
         }
         for (int i = 0; i < 1000; i++) {
            pos = pos.offset(this.llIllIllIllllllIllIlIIIlIllIIlIlIllIllIllIIIllIIlIlIIIllllllllIllIlllllIlIIlIlIlllllI);
            Intrinsics.checkNotNullExpressionValue(pos, "offset(...)");
            if (guard == null) {
               break;
            }
            if (!this.b(pos)) {
               Vec3 point = f(pos);
               if (point != null) {
                  if (this.b(point, this.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII)) {
                     points.add(point);
                     this.lllIlIIIIIllIIIIlllIlllIIIlllIllllIIIlIIlIlIIlllIIIIIlIllIlIlIlllIlIIlllIIlIlIIlllIlI = new lIlIIllllIIIIIIIIlllIIllllIIIllllllIlIIIIIlIlIIIlIlIIllIIIIIIlllllIlIlllIllIIllIIlIII(points, llIlIllIllIllIlIllllIIlIlllIIIlllIlIllIllIIlIIIlIIlIIllllllIIlIlIIllIIIlIlIllIIllIllI.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl, IllIIlIllIIIllIlIIlIIIlllllllllIIIIIIIIIlIlllIIIlIlIIIlIlIIlllIIIlIllllIIlIlIIlIlllIl.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII);
                     return;
                  }
                  break;
               }
            }
         }
         this.a(IllIIlIllIIIllIlIIlIIIlllllllllIIIIIIIIIlIlllIIIlIlIIIlIlIIlllIIIlIllllIIlIlIIlIlllIl.IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII, param2);
         if (guard != null) {
            return;
         }
         branch = 2;
      }

      if (branch == 2) {
         if (param2 == null) {
            return;
         }
         Vec3 origin = lIllIIlIlIlIlllllIlIIIIlIIlllllllIlllIllIIIlllIIlIIlIllllllllIlIlIlllIlIIIIllIlIIIllI.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.d(IllIIlIIIIlIIIlIlIlllllIIIIlllllIlIllIllIIllIIlllIllllIIIlIIIllIIlIIIIllIlIlIIIlllIll.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.t());
         Vec3 forward = this.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII.b();
         for (int distance = 12; distance < 17; distance++) {
            BlockPos pos = BlockPos.containing(lIIlIIlllIllIlIIIlIlIIlIlIIllllIIIIlIlIllIlllllllIIllIlllIIllIllIlIlIIllIllIlIIllIlII.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.a(origin, forward, distance));
            Intrinsics.checkNotNullExpressionValue(pos, "containing(...)");
            if (guard == null) {
               break;
            }
            ArrayList<BlockPos> route = this.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.a(pos, this.lIlIIIlIlIllllIlIIllIIllIIIIllllIIlIIlllIlIIIlIIlIIIlllIlIllIIlIllllIIIlIlIllIIllIlll, false);
            if (route != null) {
               ArrayList<Vec3> points = new ArrayList<>();
               for (BlockPos node : route) {
                  Vec3 point = lIllIIlIlIlIlllllIlIIIIlIIlllllllIlllIllIIIlllIIlIIlIllllllllIlIlIlllIlIIIIllIlIIIllI.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.g(node);
                  if (point != null) {
                     points.add(point);
                  }
               }
               this.lllIlIIIIIllIIIIlllIlllIIIlllIllllIIIlIIlIlIIlllIIIIIlIllIlIlIlllIlIIlllIIlIlIIlllIlI = new lIlIIllllIIIIIIIIlllIIllllIIIllllllIlIIIIIlIlIIIlIlIIllIIIIIIlllllIlIlllIllIIllIIlIII(
                  CollectionsKt.toCollection(points, new ArrayList<>()), llIlIllIllIllIlIllllIIlIlllIIIlllIlIllIllIIlIIIlIIlIIllllllIIlIlIIllIIIlIlIllIIllIllI.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII, param1
               );
               return;
            }
         }
         this.a(IllIIlIllIIIllIlIIlIIIlllllllllIIIIIIIIIlIlllIIIlIlIIIlIlIIlllIIIlIllllIIlIlIIlIlllIl.IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII, null);
         if (guard != null) {
            return;
         }
         branch = 4;
      }

      if (branch == 4) {
         Vec3 origin = lIllIIlIlIlIlllllIlIIIIlIIlllllllIlllIllIIIlllIIlIIlIllllllllIlIlIlllIlIIIIllIlIIIllI.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.d(IllIIlIIIIlIIIlIlIlllllIIIIlllllIlIllIllIIllIIlllIllllIIIlIIIllIIlIIIIllIlIlIIIlllIll.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.t());
         this.e(IllIIlIIIIlIIIlIlIlllllIIIIlllllIlIllIllIIllIIlllIllllIIIlIIIllIIlIIIIllIlIlIIIlllIll.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.s());
         Vec3 reverse = this.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII.e();
         Vec3 lift = new Vec3(0.0, 0.51, 0.0);
         kotlin.ranges.IntRange range = new kotlin.ranges.IntRange(6, 15);
         for (int band = 1; band < 3; band++) {
            int first = range.getFirst();
            int last = range.getLast();
            if (guard == null) {
               this.a(IllIIlIllIIIllIlIIlIIIlllllllllIIIIIIIIIlIlllIIIlIlIIIlIlIIlllIIIlIllllIIlIlIIlIlllIl.IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII, param2);
               this.a(IllIIlIllIIIllIlIIlIIIlllllllllIIIIIIIIIlIlllIIIlIlIIIlIlIIlllIIIlIllllIIlIlIIlIlllIl.IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII, param2);
               throw new NoWhenBranchMatchedException();
            }
            for (int distance = first; distance <= last; distance++) {
               Vec3 center = lIIlIIlllIllIlIIIlIlIIlIlIIllllIIIIlIlIllIlllllllIIllIlllIIllIllIlIlIIllIllIlIIllIlII.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.a(origin, reverse, Math.abs(distance));
               Vec3 left = lIIlIIlllIllIlIIIlIlIIlIlIIllllIIIIlIlIllIlllllllIIllIlllIIllIllIlIlIIllIllIlIIllIlII.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.a(center, this.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII.c(), band * this.lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI);
               Vec3 right = lIIlIIlllIllIlIIIlIlIIlIlIIllllIIIIlIlIllIlllllllIIllIlllIIllIllIlIlIIllIllIlIIllIlII.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.a(center, this.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII.d(), band * this.lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI);
               BlockPos leftPos = BlockPos.containing(left);
               Intrinsics.checkNotNullExpressionValue(leftPos, "containing(...)");
               BlockPos rightPos = BlockPos.containing(right);
               Intrinsics.checkNotNullExpressionValue(rightPos, "containing(...)");
               ArrayList<BlockPos> leftRoute = this.d(leftPos) ? null : this.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.a(leftPos, this.lIlIIIlIlIllllIlIIllIIllIIIIllllIIlIIlllIlIIIlIIlIIIlllIlIllIIlIllllIIIlIlIllIIllIlll, false);
               ArrayList<BlockPos> rightRoute = this.d(rightPos) ? null : this.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.a(rightPos, this.lIlIIIlIlIllllIlIIllIIllIIIIllllIIlIIlllIlIIIlIIlIIIlllIlIllIIlIllllIIIlIlIllIIllIlll, false);
               if (leftRoute != null) {
                  Vec3 check = left.add(lift);
                  Intrinsics.checkNotNullExpressionValue(check, "add(...)");
                  if (!this.a(check)) {
                     leftRoute = null;
                  }
               }
               if (rightRoute != null) {
                  Vec3 check = right.add(lift);
                  Intrinsics.checkNotNullExpressionValue(check, "add(...)");
                  if (!this.a(check)) {
                     rightRoute = null;
                  }
               }

               ArrayList<Vec3> leftPoints = null;
               if (leftRoute != null) {
                  ArrayList<Vec3> points = new ArrayList<>();
                  for (BlockPos node : leftRoute) {
                     Vec3 point = lIllIIlIlIlIlllllIlIIIIlIIlllllllIlllIllIIIlllIIlIIlIllllllllIlIlIlllIlIIIIllIlIIIllI.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.g(node);
                     if (point != null) {
                        points.add(point);
                     }
                  }
                  leftPoints = CollectionsKt.toCollection(points, new ArrayList<>());
               }
               ArrayList<Vec3> rightPoints = null;
               if (rightRoute != null) {
                  ArrayList<Vec3> points = new ArrayList<>();
                  for (BlockPos node : rightRoute) {
                     Vec3 point = lIllIIlIlIlIlllllIlIIIIlIIlllllllIlllIllIIIlllIIlIIlIllllllllIlIlIlllIlIIIIllIlIIIllI.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.g(node);
                     if (point != null) {
                        points.add(point);
                     }
                  }
                  rightPoints = CollectionsKt.toCollection(points, new ArrayList<>());
               }
               llIlIllIllIllIlIllllIIlIlllIIIlllIlIllIllIIlIIIlIIlIIllllllIIlIlIIllIIIlIlIllIIllIllI procedure = distance < 0 ? llIlIllIllIllIlIllllIIlIlllIIIlllIlIllIllIIlIIIlIIlIIllllllIIlIlIIllIIIlIlIllIIllIllI.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII : llIlIllIllIllIlIllllIIlIlllIIIlllIlIllIllIIlIIIlIIlIIllllllIIlIlIIllIIIlIlIllIIllIllI.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl;
               if (leftPoints != null && rightPoints != null) {
                  ArrayList<Vec3> shorter = leftPoints.size() < rightPoints.size() ? leftPoints : rightPoints;
                  this.lllIlIIIIIllIIIIlllIlllIIIlllIllllIIIlIIlIlIIlllIIIIIlIllIlIlIlllIlIIlllIIlIlIIlllIlI = new lIlIIllllIIIIIIIIlllIIllllIIIllllllIlIIIIIlIlIIIlIlIIllIIIIIIlllllIlIlllIllIIllIIlIII(shorter, procedure, IllIIlIllIIIllIlIIlIIIlllllllllIIIIIIIIIlIlllIIIlIlIIIlIlIIlllIIIlIllllIIlIlIIlIlllIl.IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII);
               } else if (leftPoints != null) {
                  this.lllIlIIIIIllIIIIlllIlllIIIlllIllllIIIlIIlIlIIlllIIIIIlIllIlIlIlllIlIIlllIIlIlIIlllIlI = new lIlIIllllIIIIIIIIlllIIllllIIIllllllIlIIIIIlIlIIIlIlIIllIIIIIIlllllIlIlllIllIIllIIlIII(leftPoints, procedure, IllIIlIllIIIllIlIIlIIIlllllllllIIIIIIIIIlIlllIIIlIlIIIlIlIIlllIIIlIllllIIlIlIIlIlllIl.IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII);
               } else if (rightPoints != null) {
                  this.lllIlIIIIIllIIIIlllIlllIIIlllIllllIIIlIIlIlIIlllIIIIIlIllIlIlIlllIlIIlllIIlIlIIlllIlI = new lIlIIllllIIIIIIIIlllIIllllIIIllllllIlIIIIIlIlIIIlIlIIllIIIIIIlllllIlIlllIllIIllIIlIII(rightPoints, procedure, IllIIlIllIIIllIlIIlIIIlllllllllIIIIIIIIIlIlllIIIlIlIIIlIlIIlllIIIlIllllIIlIlIIlIlllIl.IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII);
               }
               if (leftRoute != null || rightRoute != null) {
                  return;
               }
            }
         }
         this.lllIlIIIIIllIIIIlllIlllIIIlllIllllIIIlIIlIlIIlllIIIIIlIllIlIlIlllIlIIlllIIlIlIIlllIlI = new lIlIIllllIIIIIIIIlllIIllllIIIllllllIlIIIIIlIlIIIlIlIIllIIIIIIlllllIlIlllIllIIllIIlIII(new ArrayList<>(), llIlIllIllIllIlIllllIIlIlllIIIlllIlIllIllIIlIIIlIIlIIllllllIIlIlIIllIIIlIlIllIIllIllI.lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI, IllIIlIllIIIllIlIIlIIIlllllllllIIIIIIIIIlIlllIIIlIlIIIlIlIIlllIIIlIllllIIlIlIIlIlllIl.IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII);
         return;
      }
      throw new NoWhenBranchMatchedException();
   }

   public final boolean b(@NotNull BlockPos param1) {
      Intrinsics.checkNotNullParameter(param1, "pos");
      ClientLevel level = this.IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII.level;
      Intrinsics.checkNotNull(level);
      Block floor = level.getBlockState(param1).getBlock();
      Intrinsics.checkNotNullExpressionValue(floor, "getBlock(...)");
      int[] guard = IIIIIIIIlIlIIIllIlllIIIIlIIIIllIIllIlIIlIIllIlIlIllIIIllIlllIllIlIIlllIIIlIIIIIlllIIl.d();
      level = this.IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII.level;
      Intrinsics.checkNotNull(level);
      Block feet = level.getBlockState(param1.offset(0, 1, 0)).getBlock();
      Intrinsics.checkNotNullExpressionValue(feet, "getBlock(...)");
      level = this.IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII.level;
      Intrinsics.checkNotNull(level);
      Block head = level.getBlockState(param1.offset(0, 2, 0)).getBlock();
      Intrinsics.checkNotNullExpressionValue(head, "getBlock(...)");
      boolean floorAir = floor.defaultBlockState().isAir();
      return guard == null ? floorAir : !floorAir && feet.defaultBlockState().isAir() && head.defaultBlockState().isAir();
   }

   private final boolean a(Vec3 param1) {
      var var1 = this.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII.b();
      var var2 = this.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII.c();
      var var3 = this.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII.d();
      var var4 = new Vec3(0.0, 1.0, 0.0);
      var var5 = new Vec3[]{param1.subtract(var4), param1.add(var2).subtract(var4), param1.add(var3).subtract(var4)};
      var var6 = me.octo.client.IIIIIIIIlIlIIIllIlllIIIIlIIIIllIIllIlIIlIIllIlIlIllIIIllIlllIllIlIIlllIIIlIIIIIlllIIl.d();
      var var7 = CollectionsKt.arrayListOf(var5);
      for (int var8 = 0; var8 < 6; var8++) {
         for (int var9 = 0; var9 <= CollectionsKt.getLastIndex(var7); var9++) {
            if (this.IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII.level.getBlockState(BlockPos.containing(var7.get(var9))).isAir()) {
               return false;
            }
            var7.set(var9, var7.get(var9).add(var1));
         }
      }
      var var19 = new Vec3[]{param1, param1.add(var2), param1.add(var3), param1.add(var2).add(var2), param1.add(var3).add(var3), param1.add(var4), param1.add(var2).add(var4), param1.add(var3).add(var4), param1.add(var2).add(var2).add(var4), param1.add(var3).add(var3).add(var4)};
      var var20 = CollectionsKt.arrayListOf(var19);
      int var21 = 15;
      double var22 = 0.0;
      int var23 = 1;
      while (true) {
         for (int var24 = 0; var24 <= CollectionsKt.getLastIndex(var20); var24++) {
            var var25 = this.IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII.level.getBlockState(BlockPos.containing(var20.get(var24))).getBlock();
            if (me.octo.client.lIIllIIIIIlIIlIIIIlIllllllIlllIlIlIllIIllIIIllIIIIlIlIlllIIllIIIlllIIIlIlIIIIllIIlllI.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.a().contains(var25)) {
               var22 += 1.0;
            }
            var20.set(var24, var20.get(var24).add(var1));
         }
         if (var23 == var21) {
            break;
         }
         var23++;
      }
      double var26 = (double)(var21 * var20.size());
      return var22 / var26 > 0.5;
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: aload 0
      // 001: getfield me/octo/client/llIIIllIllIIllIIIlIllIIIIIlIIllIlIIIIlIlllIlllllllIllIIlIIlIlIIlllIIllllIlllIlIllIIII.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII Lme/octo/client/lIIIIllIIIlIIIlllIlllIIlIIIlIlIIllIIllIllIlIIIIlIllIIlIIllllllIllIIlIIIlIlIllIllllllI;
      // 004: invokevirtual me/octo/client/lIIIIllIIIlIIIlllIlllIIlIIIlIlIIllIIllIllIlIIIIlIllIIlIIllllllIllIIlIIIlIlIllIllllllI.b ()Lnet/minecraft/world/phys/Vec3;
      // 007: astore 3
      // 008: aload 0
      // 009: getfield me/octo/client/llIIIllIllIIllIIIlIllIIIIIlIIllIlIIIIlIlllIlllllllIllIIlIIlIlIIlllIIllllIlllIlIllIIII.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII Lme/octo/client/lIIIIllIIIlIIIlllIlllIIlIIIlIlIIllIIllIllIlIIIIlIllIIlIIllllllIllIIlIIIlIlIllIllllllI;
      // 00c: invokevirtual me/octo/client/lIIIIllIIIlIIIlllIlllIIlIIIlIlIIllIIllIllIlIIIIlIllIIlIIllllllIllIIlIIIlIlIllIllllllI.c ()Lnet/minecraft/world/phys/Vec3;
      // 00f: astore 4
      // 011: aload 0
      // 012: getfield me/octo/client/llIIIllIllIIllIIIlIllIIIIIlIIllIlIIIIlIlllIlllllllIllIIlIIlIlIIlllIIllllIlllIlIllIIII.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII Lme/octo/client/lIIIIllIIIlIIIlllIlllIIlIIIlIlIIllIIllIllIlIIIIlIllIIlIIllllllIllIIlIIIlIlIllIllllllI;
      // 015: invokevirtual me/octo/client/lIIIIllIIIlIIIlllIlllIIlIIIlIlIIllIIllIllIlIIIIlIllIIlIIllllllIllIIlIIIlIlIllIllllllI.d ()Lnet/minecraft/world/phys/Vec3;
      // 018: astore 5
      // 01a: new net/minecraft/world/phys/Vec3
      // 01d: dup
      // 01e: dconst_0
      // 01f: dconst_1
      // 020: dconst_0
      // 021: invokespecial net/minecraft/world/phys/Vec3.<init> (DDD)V
      // 024: astore 6
      // 026: bipush 3
      // 027: anewarray 138
      // 02a: astore 8
      // 02c: aload 8
      // 02e: bipush 0
      // 02f: aload 1
      // 030: aload 6
      // 032: invokevirtual net/minecraft/world/phys/Vec3.subtract (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
      // 035: aastore
      // 036: aload 8
      // 038: bipush 1
      // 039: aload 1
      // 03a: aload 4
      // 03c: invokevirtual net/minecraft/world/phys/Vec3.add (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
      // 03f: aload 6
      // 041: invokevirtual net/minecraft/world/phys/Vec3.subtract (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
      // 044: aastore
      // 045: aload 8
      // 047: bipush 2
      // 048: aload 1
      // 049: aload 5
      // 04b: invokevirtual net/minecraft/world/phys/Vec3.add (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
      // 04e: aload 6
      // 050: invokevirtual net/minecraft/world/phys/Vec3.subtract (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
      // 053: aastore
      // 054: invokestatic me/octo/client/IIIIIIIIlIlIIIllIlllIIIIlIIIIllIIllIlIIlIIllIlIlIllIIIllIlllIllIlIIlllIIIlIIIIIlllIIl.d ()[I
      // 057: aload 8
      // 059: invokestatic kotlin/collections/CollectionsKt.arrayListOf ([Ljava/lang/Object;)Ljava/util/ArrayList;
      // 05c: astore 7
      // 05e: bipush 0
      // 05f: istore 8
      // 061: astore 2
      // 062: iload 8
      // 064: bipush 6
      // 066: if_icmpge 102
      // 069: bipush 0
      // 06a: istore 9
      // 06c: aload 7
      // 06e: checkcast java/util/List
      // 071: invokestatic kotlin/collections/CollectionsKt.getLastIndex (Ljava/util/List;)I
      // 074: istore 10
      // 076: aload 2
      // 077: ifnull 0fe
      // 07a: iload 9
      // 07c: aload 2
      // 07d: ifnull 104
      // 080: goto 087
      // 083: invokestatic me/octo/client/llIIIllIllIIllIIIlIllIIIIIlIIllIlIIIIlIlllIlllllllIllIIlIIlIlIIlllIIllllIlllIlIllIIII.a (Lkotlin/NoWhenBranchMatchedException;)Lkotlin/NoWhenBranchMatchedException;
      // 086: athrow
      // 087: iload 10
      // 089: if_icmpgt 0fb
      // 08c: goto 093
      // 08f: invokestatic me/octo/client/llIIIllIllIIllIIIlIllIIIIIlIIllIlIIIIlIlllIlllllllIllIIlIIlIlIIlllIIllllIlllIlIllIIII.a (Lkotlin/NoWhenBranchMatchedException;)Lkotlin/NoWhenBranchMatchedException;
      // 092: athrow
      // 093: aload 0
      // 094: getfield me/octo/client/llIIIllIllIIllIIIlIllIIIIIlIIllIlIIIIlIlllIlllllllIllIIlIIlIlIIlllIIllllIlllIlIllIIII.IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII Lnet/minecraft/client/Minecraft;
      // 097: getfield net/minecraft/client/Minecraft.level Lnet/minecraft/client/multiplayer/ClientLevel;
      // 09a: dup
      // 09b: invokestatic kotlin/jvm/internal/Intrinsics.checkNotNull (Ljava/lang/Object;)V
      // 09e: aload 7
      // 0a0: iload 9
      // 0a2: invokevirtual java/util/ArrayList.get (I)Ljava/lang/Object;
      // 0a5: checkcast net/minecraft/core/Position
      // 0a8: invokestatic net/minecraft/core/BlockPos.containing (Lnet/minecraft/core/Position;)Lnet/minecraft/core/BlockPos;
      // 0ab: invokevirtual net/minecraft/client/multiplayer/ClientLevel.getBlockState (Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/level/block/state/BlockState;
      // 0ae: invokevirtual net/minecraft/world/level/block/state/BlockState.isAir ()Z
      // 0b1: ifeq 0c5
      // 0b4: goto 0bb
      // 0b7: invokestatic me/octo/client/llIIIllIllIIllIIIlIllIIIIIlIIllIlIIIIlIlllIlllllllIllIIlIIlIlIIlllIIllllIlllIlIllIIII.a (Lkotlin/NoWhenBranchMatchedException;)Lkotlin/NoWhenBranchMatchedException;
      // 0ba: athrow
      // 0bb: bipush 0
      // 0bc: aload 2
      // 0bd: ifnull 0e8
      // 0c0: ireturn
      // 0c1: invokestatic me/octo/client/llIIIllIllIIllIIIlIllIIIIIlIIllIlIIIIlIlllIlllllllIllIIlIIlIlIIlllIIllllIlllIlIllIIII.a (Lkotlin/NoWhenBranchMatchedException;)Lkotlin/NoWhenBranchMatchedException;
      // 0c4: athrow
      // 0c5: aload 7
      // 0c7: iload 9
      // 0c9: aload 7
      // 0cb: iload 9
      // 0cd: invokevirtual java/util/ArrayList.get (I)Ljava/lang/Object;
      // 0d0: checkcast net/minecraft/world/phys/Vec3
      // 0d3: aload 3
      // 0d4: invokevirtual net/minecraft/world/phys/Vec3.add (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
      // 0d7: invokevirtual java/util/ArrayList.set (ILjava/lang/Object;)Ljava/lang/Object;
      // 0da: pop
      // 0db: aload 2
      // 0dc: ifnull 0fe
      // 0df: iload 9
      // 0e1: goto 0e8
      // 0e4: invokestatic me/octo/client/llIIIllIllIIllIIIlIllIIIIIlIIllIlIIIIlIlllIlllllllIllIIlIIlIlIIlllIIllllIlllIlIllIIII.a (Lkotlin/NoWhenBranchMatchedException;)Lkotlin/NoWhenBranchMatchedException;
      // 0e7: athrow
      // 0e8: iload 10
      // 0ea: if_icmpeq 0fb
      // 0ed: iinc 9 1
      // 0f0: aload 2
      // 0f1: ifnonnull 093
      // 0f4: goto 0fb
      // 0f7: invokestatic me/octo/client/llIIIllIllIIllIIIlIllIIIIIlIIllIlIIIIlIlllIlllllllIllIIlIIlIlIIlllIIllllIlllIlIllIIII.a (Lkotlin/NoWhenBranchMatchedException;)Lkotlin/NoWhenBranchMatchedException;
      // 0fa: athrow
      // 0fb: iinc 8 1
      // 0fe: aload 2
      // 0ff: ifnonnull 062
      // 102: bipush 10
      // 104: anewarray 138
      // 107: astore 9
      // 109: aload 9
      // 10b: bipush 0
      // 10c: aload 1
      // 10d: aastore
      // 10e: aload 9
      // 110: bipush 1
      // 111: aload 1
      // 112: aload 4
      // 114: invokevirtual net/minecraft/world/phys/Vec3.add (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
      // 117: dup
      // 118: sipush 26595
      // 11b: sipush 22034
      // 11e: pop2
      // 11f: ldc_w "add(...)"
      // 122: invokestatic kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue (Ljava/lang/Object;Ljava/lang/String;)V
      // 125: aastore
      // 126: aload 9
      // 128: bipush 2
      // 129: aload 1
      // 12a: aload 5
      // 12c: invokevirtual net/minecraft/world/phys/Vec3.add (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
      // 12f: dup
      // 130: sipush 26595
      // 133: sipush 22034
      // 136: pop2
      // 137: ldc_w "add(...)"
      // 13a: invokestatic kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue (Ljava/lang/Object;Ljava/lang/String;)V
      // 13d: aastore
      // 13e: aload 9
      // 140: bipush 3
      // 141: aload 1
      // 142: aload 4
      // 144: invokevirtual net/minecraft/world/phys/Vec3.add (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
      // 147: aload 4
      // 149: invokevirtual net/minecraft/world/phys/Vec3.add (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
      // 14c: dup
      // 14d: sipush 26595
      // 150: sipush 22034
      // 153: pop2
      // 154: ldc_w "add(...)"
      // 157: invokestatic kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue (Ljava/lang/Object;Ljava/lang/String;)V
      // 15a: aastore
      // 15b: aload 9
      // 15d: bipush 4
      // 15e: aload 1
      // 15f: aload 5
      // 161: invokevirtual net/minecraft/world/phys/Vec3.add (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
      // 164: aload 5
      // 166: invokevirtual net/minecraft/world/phys/Vec3.add (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
      // 169: dup
      // 16a: sipush 26595
      // 16d: sipush 22034
      // 170: pop2
      // 171: ldc_w "add(...)"
      // 174: invokestatic kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue (Ljava/lang/Object;Ljava/lang/String;)V
      // 177: aastore
      // 178: aload 9
      // 17a: bipush 5
      // 17b: aload 1
      // 17c: aload 6
      // 17e: invokevirtual net/minecraft/world/phys/Vec3.add (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
      // 181: dup
      // 182: sipush 26595
      // 185: sipush 22034
      // 188: pop2
      // 189: ldc_w "add(...)"
      // 18c: invokestatic kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue (Ljava/lang/Object;Ljava/lang/String;)V
      // 18f: aastore
      // 190: aload 9
      // 192: bipush 6
      // 194: aload 1
      // 195: aload 4
      // 197: invokevirtual net/minecraft/world/phys/Vec3.add (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
      // 19a: aload 6
      // 19c: invokevirtual net/minecraft/world/phys/Vec3.add (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
      // 19f: dup
      // 1a0: sipush 26595
      // 1a3: sipush 22034
      // 1a6: pop2
      // 1a7: ldc_w "add(...)"
      // 1aa: invokestatic kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue (Ljava/lang/Object;Ljava/lang/String;)V
      // 1ad: aastore
      // 1ae: aload 9
      // 1b0: bipush 7
      // 1b2: aload 1
      // 1b3: aload 5
      // 1b5: invokevirtual net/minecraft/world/phys/Vec3.add (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
      // 1b8: aload 6
      // 1ba: invokevirtual net/minecraft/world/phys/Vec3.add (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
      // 1bd: dup
      // 1be: sipush 26595
      // 1c1: sipush 22034
      // 1c4: pop2
      // 1c5: ldc_w "add(...)"
      // 1c8: invokestatic kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue (Ljava/lang/Object;Ljava/lang/String;)V
      // 1cb: aastore
      // 1cc: aload 9
      // 1ce: bipush 8
      // 1d0: aload 1
      // 1d1: aload 4
      // 1d3: invokevirtual net/minecraft/world/phys/Vec3.add (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
      // 1d6: aload 4
      // 1d8: invokevirtual net/minecraft/world/phys/Vec3.add (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
      // 1db: aload 6
      // 1dd: invokevirtual net/minecraft/world/phys/Vec3.add (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
      // 1e0: dup
      // 1e1: sipush 26595
      // 1e4: sipush 22034
      // 1e7: pop2
      // 1e8: ldc_w "add(...)"
      // 1eb: invokestatic kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue (Ljava/lang/Object;Ljava/lang/String;)V
      // 1ee: aastore
      // 1ef: aload 9
      // 1f1: bipush 9
      // 1f3: aload 1
      // 1f4: aload 5
      // 1f6: invokevirtual net/minecraft/world/phys/Vec3.add (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
      // 1f9: aload 5
      // 1fb: invokevirtual net/minecraft/world/phys/Vec3.add (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
      // 1fe: aload 6
      // 200: invokevirtual net/minecraft/world/phys/Vec3.add (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
      // 203: dup
      // 204: sipush 26595
      // 207: sipush 22034
      // 20a: pop2
      // 20b: ldc_w "add(...)"
      // 20e: invokestatic kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue (Ljava/lang/Object;Ljava/lang/String;)V
      // 211: aastore
      // 212: aload 9
      // 214: invokestatic kotlin/collections/CollectionsKt.arrayListOf ([Ljava/lang/Object;)Ljava/util/ArrayList;
      // 217: astore 8
      // 219: bipush 15
      // 21b: istore 9
      // 21d: dconst_0
      // 21e: dstore 10
      // 220: bipush 1
      // 221: istore 12
      // 223: bipush 0
      // 224: istore 13
      // 226: aload 8
      // 228: checkcast java/util/List
      // 22b: invokestatic kotlin/collections/CollectionsKt.getLastIndex (Ljava/util/List;)I
      // 22e: istore 14
      // 230: iload 13
      // 232: iload 14
      // 234: if_icmpgt 2bd
      // 237: aload 0
      // 238: getfield me/octo/client/llIIIllIllIIllIIIlIllIIIIIlIIllIlIIIIlIlllIlllllllIllIIlIIlIlIIlllIIllllIlllIlIllIIII.IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII Lnet/minecraft/client/Minecraft;
      // 23b: getfield net/minecraft/client/Minecraft.level Lnet/minecraft/client/multiplayer/ClientLevel;
      // 23e: dup
      // 23f: invokestatic kotlin/jvm/internal/Intrinsics.checkNotNull (Ljava/lang/Object;)V
      // 242: aload 8
      // 244: iload 13
      // 246: invokevirtual java/util/ArrayList.get (I)Ljava/lang/Object;
      // 249: checkcast net/minecraft/core/Position
      // 24c: invokestatic net/minecraft/core/BlockPos.containing (Lnet/minecraft/core/Position;)Lnet/minecraft/core/BlockPos;
      // 24f: invokevirtual net/minecraft/client/multiplayer/ClientLevel.getBlockState (Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/level/block/state/BlockState;
      // 252: invokevirtual net/minecraft/world/level/block/state/BlockState.getBlock ()Lnet/minecraft/world/level/block/Block;
      // 255: dup
      // 256: sipush 26579
      // 259: sipush -2244
      // 25c: pop2
      // 25d: ldc_w "getBlock(...)"
      // 260: invokestatic kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue (Ljava/lang/Object;Ljava/lang/String;)V
      // 263: astore 15
      // 265: getstatic me/octo/client/lIIllIIIIIlIIlIIIIlIllllllIlllIlIlIllIIllIIIllIIIIlIlIlllIIllIIIlllIIIlIlIIIIllIIlllI.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl Lme/octo/client/lIIllIIIIIlIIlIIIIlIllllllIlllIlIlIllIIllIIIllIIIIlIlIlllIIllIIIlllIIIlIlIIIIllIIlllI;
      // 268: invokevirtual me/octo/client/lIIllIIIIIlIIlIIIIlIllllllIlllIlIlIllIIllIIIllIIIIlIlIlllIIllIIIlllIIIlIlIIIIllIIlllI.a ()Ljava/util/Set;
      // 26b: aload 15
      // 26d: invokeinterface java/util/Set.contains (Ljava/lang/Object;)Z 2
      // 272: aload 2
      // 273: ifnull 2bf
      // 276: ifeq 287
      // 279: dload 10
      // 27b: dstore 16
      // 27d: dload 16
      // 27f: dconst_1
      // 280: dadd
      // 281: aload 2
      // 282: ifnull 2e6
      // 285: dstore 10
      // 287: aload 8
      // 289: iload 13
      // 28b: aload 8
      // 28d: iload 13
      // 28f: invokevirtual java/util/ArrayList.get (I)Ljava/lang/Object;
      // 292: checkcast net/minecraft/world/phys/Vec3
      // 295: aload 3
      // 296: invokevirtual net/minecraft/world/phys/Vec3.add (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
      // 299: invokevirtual java/util/ArrayList.set (ILjava/lang/Object;)Ljava/lang/Object;
      // 29c: pop
      // 29d: iload 13
      // 29f: iload 14
      // 2a1: aload 2
      // 2a2: ifnull 2c1
      // 2a5: if_icmpeq 2bd
      // 2a8: goto 2af
      // 2ab: invokestatic me/octo/client/llIIIllIllIIllIIIlIllIIIIIlIIllIlIIIIlIlllIlllllllIllIIlIIlIlIIlllIIllllIlllIlIllIIII.a (Lkotlin/NoWhenBranchMatchedException;)Lkotlin/NoWhenBranchMatchedException;
      // 2ae: athrow
      // 2af: iinc 13 1
      // 2b2: aload 2
      // 2b3: ifnonnull 237
      // 2b6: goto 2bd
      // 2b9: invokestatic me/octo/client/llIIIllIllIIllIIIlIllIIIIIlIIllIlIIIIlIlllIlllllllIllIIlIIlIlIIlllIIllllIlllIlIllIIII.a (Lkotlin/NoWhenBranchMatchedException;)Lkotlin/NoWhenBranchMatchedException;
      // 2bc: athrow
      // 2bd: iload 12
      // 2bf: iload 9
      // 2c1: aload 2
      // 2c2: ifnull 2e4
      // 2c5: if_icmpeq 2dd
      // 2c8: goto 2cf
      // 2cb: invokestatic me/octo/client/llIIIllIllIIllIIIlIllIIIIIlIIllIlIIIIlIlllIlllllllIllIIlIIlIlIIlllIIllllIlllIlIllIIII.a (Lkotlin/NoWhenBranchMatchedException;)Lkotlin/NoWhenBranchMatchedException;
      // 2ce: athrow
      // 2cf: iinc 12 1
      // 2d2: aload 2
      // 2d3: ifnonnull 223
      // 2d6: goto 2dd
      // 2d9: invokestatic me/octo/client/llIIIllIllIIllIIIlIllIIIIIlIIllIlIIIIlIlllIlllllllIllIIlIIlIlIIlllIIllllIlllIlIllIIII.a (Lkotlin/NoWhenBranchMatchedException;)Lkotlin/NoWhenBranchMatchedException;
      // 2dc: athrow
      // 2dd: iload 9
      // 2df: aload 8
      // 2e1: invokevirtual java/util/ArrayList.size ()I
      // 2e4: imul
      // 2e5: i2d
      // 2e6: dstore 12
      // 2e8: dload 10
      // 2ea: dload 12
      // 2ec: ddiv
      // 2ed: ldc2_w 0.5
      // 2f0: dcmpl
      // 2f1: aload 2
      // 2f2: ifnull 300
      // 2f5: ifle 303
      // 2f8: goto 2ff
      // 2fb: invokestatic me/octo/client/llIIIllIllIIllIIIlIllIIIIIlIIllIlIIIIlIlllIlllllllIllIIlIIlIlIIlllIIllllIlllIlIllIIII.a (Lkotlin/NoWhenBranchMatchedException;)Lkotlin/NoWhenBranchMatchedException;
      // 2fe: athrow
      // 2ff: bipush 1
      // 300: goto 304
      // 303: bipush 0
      // 304: ireturn
   }

   private final boolean b(Vec3 param1, lIIIIllIIIlIIIlllIlllIIlIIIlIlIIllIIllIllIlIIIIlIllIIlIIllllllIllIIlIIIlIlIllIllllllI param2) {
      int var4 = 10;
      Vec3 var5 = param2.b();
      Vec3 var6 = param2.c();
      Vec3 var7 = param2.d();
      var var8 = kotlin.collections.CollectionsKt.plus(
         kotlin.collections.CollectionsKt.plus(
            kotlin.collections.CollectionsKt.plus(
               kotlin.collections.CollectionsKt.plus(
                  this.a(param1, var5, var4),
                  this.a(param1, var6.add(param1), var4)
               ),
               this.a(param1, var7.add(param1), var4)
            ),
            this.a(param1, var6.add(var6.add(param1)), var4)
         ),
         this.a(param1, var7.add(var7.add(param1)), var4)
      );
      var var9 = kotlin.collections.CollectionsKt.plus(
         kotlin.collections.CollectionsKt.plus(
            kotlin.collections.CollectionsKt.plus(
               kotlin.collections.CollectionsKt.plus(
                  this.b(param1, var5, var4),
                  this.b(param1, var6.add(param1), var4)
               ),
               this.b(param1, var7.add(param1), var4)
            ),
            this.b(param1, var6.add(var6.add(param1)), var4)
         ),
         this.b(param1, var7.add(var7.add(param1)), var4)
      );
      double var10 = (double)var8.size();
      double var12 = (double)var9.size();
      int var16 = 0;
      for (Block var19 : var8) {
         if (me.octo.client.lIIllIIIIIlIIlIIIIlIllllllIlllIlIlIllIIllIIIllIIIIlIlIlllIIllIIIlllIIIlIlIIIIllIIlllI.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.a().contains(var19)) {
            var16++;
         }
      }
      if ((double)var16 / var10 < 0.9) {
         return false;
      }
      int var17 = 0;
      for (Block var21 : var9) {
         if (var21.defaultBlockState().isAir()) {
            var17++;
         }
      }
      if ((double)var17 / var12 > 0.1) {
         return false;
      }
      return true;
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: bipush 10
      // 002: istore 4
      // 004: aload 2
      // 005: invokevirtual me/octo/client/lIIIIllIIIlIIIlllIlllIIlIIIlIlIIllIIllIllIlIIIIlIllIIlIIllllllIllIIlIIIlIlIllIllllllI.b ()Lnet/minecraft/world/phys/Vec3;
      // 008: astore 5
      // 00a: aload 2
      // 00b: invokevirtual me/octo/client/lIIIIllIIIlIIIlllIlllIIlIIIlIlIIllIIllIllIlIIIIlIllIIlIIllllllIllIIlIIIlIlIllIllllllI.c ()Lnet/minecraft/world/phys/Vec3;
      // 00e: astore 6
      // 010: aload 2
      // 011: invokevirtual me/octo/client/lIIIIllIIIlIIIlllIlllIIlIIIlIlIIllIIllIllIlIIIIlIllIIlIIllllllIllIIlIIIlIlIllIllllllI.d ()Lnet/minecraft/world/phys/Vec3;
      // 014: astore 7
      // 016: invokestatic me/octo/client/IIIIIIIIlIlIIIllIlllIIIIlIIIIllIIllIlIIlIIllIlIlIllIIIllIlllIllIlIIlllIIIlIIIIIlllIIl.d ()[I
      // 019: aload 0
      // 01a: aload 1
      // 01b: aload 5
      // 01d: iload 4
      // 01f: invokespecial me/octo/client/llIIIllIllIIllIIIlIllIIIIIlIIllIlIIIIlIlllIlllllllIllIIlIIlIlIIlllIIllllIlllIlIllIIII.a (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;I)Ljava/util/List;
      // 022: checkcast java/util/Collection
      // 025: aload 0
      // 026: aload 1
      // 027: aload 6
      // 029: invokevirtual net/minecraft/world/phys/Vec3.add (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
      // 02c: dup
      // 02d: sipush 26595
      // 030: sipush 22034
      // 033: pop2
      // 034: ldc_w "add(...)"
      // 037: invokestatic kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue (Ljava/lang/Object;Ljava/lang/String;)V
      // 03a: aload 5
      // 03c: iload 4
      // 03e: invokespecial me/octo/client/llIIIllIllIIllIIIlIllIIIIIlIIllIlIIIIlIlllIlllllllIllIIlIIlIlIIlllIIllllIlllIlIllIIII.a (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;I)Ljava/util/List;
      // 041: checkcast java/lang/Iterable
      // 044: invokestatic kotlin/collections/CollectionsKt.plus (Ljava/util/Collection;Ljava/lang/Iterable;)Ljava/util/List;
      // 047: checkcast java/util/Collection
      // 04a: aload 0
      // 04b: aload 1
      // 04c: aload 7
      // 04e: invokevirtual net/minecraft/world/phys/Vec3.add (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
      // 051: dup
      // 052: sipush 26595
      // 055: sipush 22034
      // 058: pop2
      // 059: ldc_w "add(...)"
      // 05c: invokestatic kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue (Ljava/lang/Object;Ljava/lang/String;)V
      // 05f: aload 5
      // 061: iload 4
      // 063: invokespecial me/octo/client/llIIIllIllIIllIIIlIllIIIIIlIIllIlIIIIlIlllIlllllllIllIIlIIlIlIIlllIIllllIlllIlIllIIII.a (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;I)Ljava/util/List;
      // 066: checkcast java/lang/Iterable
      // 069: invokestatic kotlin/collections/CollectionsKt.plus (Ljava/util/Collection;Ljava/lang/Iterable;)Ljava/util/List;
      // 06c: checkcast java/util/Collection
      // 06f: aload 0
      // 070: aload 1
      // 071: aload 6
      // 073: invokevirtual net/minecraft/world/phys/Vec3.add (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
      // 076: aload 6
      // 078: invokevirtual net/minecraft/world/phys/Vec3.add (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
      // 07b: dup
      // 07c: sipush 26595
      // 07f: sipush 22034
      // 082: pop2
      // 083: ldc_w "add(...)"
      // 086: invokestatic kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue (Ljava/lang/Object;Ljava/lang/String;)V
      // 089: aload 5
      // 08b: iload 4
      // 08d: invokespecial me/octo/client/llIIIllIllIIllIIIlIllIIIIIlIIllIlIIIIlIlllIlllllllIllIIlIIlIlIIlllIIllllIlllIlIllIIII.a (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;I)Ljava/util/List;
      // 090: checkcast java/lang/Iterable
      // 093: invokestatic kotlin/collections/CollectionsKt.plus (Ljava/util/Collection;Ljava/lang/Iterable;)Ljava/util/List;
      // 096: checkcast java/util/Collection
      // 099: aload 0
      // 09a: aload 1
      // 09b: aload 7
      // 09d: invokevirtual net/minecraft/world/phys/Vec3.add (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
      // 0a0: aload 7
      // 0a2: invokevirtual net/minecraft/world/phys/Vec3.add (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
      // 0a5: dup
      // 0a6: sipush 26595
      // 0a9: sipush 22034
      // 0ac: pop2
      // 0ad: ldc_w "add(...)"
      // 0b0: invokestatic kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue (Ljava/lang/Object;Ljava/lang/String;)V
      // 0b3: aload 5
      // 0b5: iload 4
      // 0b7: invokespecial me/octo/client/llIIIllIllIIllIIIlIllIIIIIlIIllIlIIIIlIlllIlllllllIllIIlIIlIlIIlllIIllllIlllIlIllIIII.a (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;I)Ljava/util/List;
      // 0ba: checkcast java/lang/Iterable
      // 0bd: invokestatic kotlin/collections/CollectionsKt.plus (Ljava/util/Collection;Ljava/lang/Iterable;)Ljava/util/List;
      // 0c0: astore 8
      // 0c2: aload 0
      // 0c3: aload 1
      // 0c4: aload 5
      // 0c6: iload 4
      // 0c8: invokespecial me/octo/client/llIIIllIllIIllIIIlIllIIIIIlIIllIlIIIIlIlllIlllllllIllIIlIIlIlIIlllIIllllIlllIlIllIIII.b (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;I)Ljava/util/List;
      // 0cb: checkcast java/util/Collection
      // 0ce: aload 0
      // 0cf: aload 1
      // 0d0: aload 6
      // 0d2: invokevirtual net/minecraft/world/phys/Vec3.add (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
      // 0d5: dup
      // 0d6: sipush 26595
      // 0d9: sipush 22034
      // 0dc: pop2
      // 0dd: ldc_w "add(...)"
      // 0e0: invokestatic kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue (Ljava/lang/Object;Ljava/lang/String;)V
      // 0e3: aload 5
      // 0e5: iload 4
      // 0e7: invokespecial me/octo/client/llIIIllIllIIllIIIlIllIIIIIlIIllIlIIIIlIlllIlllllllIllIIlIIlIlIIlllIIllllIlllIlIllIIII.b (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;I)Ljava/util/List;
      // 0ea: checkcast java/lang/Iterable
      // 0ed: invokestatic kotlin/collections/CollectionsKt.plus (Ljava/util/Collection;Ljava/lang/Iterable;)Ljava/util/List;
      // 0f0: checkcast java/util/Collection
      // 0f3: aload 0
      // 0f4: aload 1
      // 0f5: aload 7
      // 0f7: invokevirtual net/minecraft/world/phys/Vec3.add (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
      // 0fa: dup
      // 0fb: sipush 26595
      // 0fe: sipush 22034
      // 101: pop2
      // 102: ldc_w "add(...)"
      // 105: invokestatic kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue (Ljava/lang/Object;Ljava/lang/String;)V
      // 108: aload 5
      // 10a: iload 4
      // 10c: invokespecial me/octo/client/llIIIllIllIIllIIIlIllIIIIIlIIllIlIIIIlIlllIlllllllIllIIlIIlIlIIlllIIllllIlllIlIllIIII.b (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;I)Ljava/util/List;
      // 10f: checkcast java/lang/Iterable
      // 112: invokestatic kotlin/collections/CollectionsKt.plus (Ljava/util/Collection;Ljava/lang/Iterable;)Ljava/util/List;
      // 115: checkcast java/util/Collection
      // 118: aload 0
      // 119: aload 1
      // 11a: aload 6
      // 11c: invokevirtual net/minecraft/world/phys/Vec3.add (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
      // 11f: aload 6
      // 121: invokevirtual net/minecraft/world/phys/Vec3.add (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
      // 124: dup
      // 125: sipush 26595
      // 128: sipush 22034
      // 12b: pop2
      // 12c: ldc_w "add(...)"
      // 12f: invokestatic kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue (Ljava/lang/Object;Ljava/lang/String;)V
      // 132: aload 5
      // 134: iload 4
      // 136: invokespecial me/octo/client/llIIIllIllIIllIIIlIllIIIIIlIIllIlIIIIlIlllIlllllllIllIIlIIlIlIIlllIIllllIlllIlIllIIII.b (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;I)Ljava/util/List;
      // 139: checkcast java/lang/Iterable
      // 13c: invokestatic kotlin/collections/CollectionsKt.plus (Ljava/util/Collection;Ljava/lang/Iterable;)Ljava/util/List;
      // 13f: checkcast java/util/Collection
      // 142: aload 0
      // 143: aload 1
      // 144: aload 7
      // 146: invokevirtual net/minecraft/world/phys/Vec3.add (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
      // 149: aload 7
      // 14b: invokevirtual net/minecraft/world/phys/Vec3.add (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
      // 14e: dup
      // 14f: sipush 26595
      // 152: sipush 22034
      // 155: pop2
      // 156: ldc_w "add(...)"
      // 159: invokestatic kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue (Ljava/lang/Object;Ljava/lang/String;)V
      // 15c: aload 5
      // 15e: iload 4
      // 160: invokespecial me/octo/client/llIIIllIllIIllIIIlIllIIIIIlIIllIlIIIIlIlllIlllllllIllIIlIIlIlIIlllIIllllIlllIlIllIIII.b (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;I)Ljava/util/List;
      // 163: checkcast java/lang/Iterable
      // 166: invokestatic kotlin/collections/CollectionsKt.plus (Ljava/util/Collection;Ljava/lang/Iterable;)Ljava/util/List;
      // 169: astore 9
      // 16b: astore 3
      // 16c: aload 8
      // 16e: invokeinterface java/util/List.size ()I 1
      // 173: i2d
      // 174: dstore 10
      // 176: aload 9
      // 178: invokeinterface java/util/List.size ()I 1
      // 17d: i2d
      // 17e: dstore 12
      // 180: aload 8
      // 182: checkcast java/lang/Iterable
      // 185: astore 14
      // 187: bipush 0
      // 188: istore 15
      // 18a: aload 14
      // 18c: instanceof java/util/Collection
      // 18f: aload 3
      // 190: ifnull 1c5
      // 193: ifeq 1c4
      // 196: goto 19d
      // 199: invokestatic me/octo/client/llIIIllIllIIllIIIlIllIIIIIlIIllIlIIIIlIlllIlllllllIllIIlIIlIlIIlllIIllllIlllIlIllIIII.a (Lkotlin/NoWhenBranchMatchedException;)Lkotlin/NoWhenBranchMatchedException;
      // 19c: athrow
      // 19d: aload 14
      // 19f: checkcast java/util/Collection
      // 1a2: invokeinterface java/util/Collection.isEmpty ()Z 1
      // 1a7: aload 3
      // 1a8: ifnull 1c5
      // 1ab: goto 1b2
      // 1ae: invokestatic me/octo/client/llIIIllIllIIllIIIlIllIIIIIlIIllIlIIIIlIlllIlllllllIllIIlIIlIlIIlllIIllllIlllIlIllIIII.a (Lkotlin/NoWhenBranchMatchedException;)Lkotlin/NoWhenBranchMatchedException;
      // 1b1: athrow
      // 1b2: ifeq 1c4
      // 1b5: goto 1bc
      // 1b8: invokestatic me/octo/client/llIIIllIllIIllIIIlIllIIIIIlIIllIlIIIIlIlllIlllllllIllIIlIIlIlIIlllIIllllIlllIlIllIIII.a (Lkotlin/NoWhenBranchMatchedException;)Lkotlin/NoWhenBranchMatchedException;
      // 1bb: athrow
      // 1bc: bipush 0
      // 1bd: goto 22f
      // 1c0: invokestatic me/octo/client/llIIIllIllIIllIIIlIllIIIIIlIIllIlIIIIlIlllIlllllllIllIIlIIlIlIIlllIIllllIlllIlIllIIII.a (Lkotlin/NoWhenBranchMatchedException;)Lkotlin/NoWhenBranchMatchedException;
      // 1c3: athrow
      // 1c4: bipush 0
      // 1c5: istore 16
      // 1c7: aload 14
      // 1c9: invokeinterface java/lang/Iterable.iterator ()Ljava/util/Iterator; 1
      // 1ce: astore 17
      // 1d0: aload 17
      // 1d2: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 1d7: ifeq 22d
      // 1da: aload 17
      // 1dc: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 1e1: astore 18
      // 1e3: aload 18
      // 1e5: checkcast net/minecraft/world/level/block/Block
      // 1e8: astore 19
      // 1ea: bipush 0
      // 1eb: istore 20
      // 1ed: getstatic me/octo/client/lIIllIIIIIlIIlIIIIlIllllllIlllIlIlIllIIllIIIllIIIIlIlIlllIIllIIIlllIIIlIlIIIIllIIlllI.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl Lme/octo/client/lIIllIIIIIlIIlIIIIlIllllllIlllIlIlIllIIllIIIllIIIIlIlIlllIIllIIIlllIIIlIlIIIIllIIlllI;
      // 1f0: invokevirtual me/octo/client/lIIllIIIIIlIIlIIIIlIllllllIlllIlIlIllIIllIIIllIIIIlIlIlllIIllIIIlllIIIlIlIIIIllIIlllI.a ()Ljava/util/Set;
      // 1f3: aload 19
      // 1f5: invokeinterface java/util/Set.contains (Ljava/lang/Object;)Z 2
      // 1fa: aload 3
      // 1fb: ifnull 237
      // 1fe: aload 3
      // 1ff: ifnull 223
      // 202: goto 209
      // 205: invokestatic me/octo/client/llIIIllIllIIllIIIlIllIIIIIlIIllIlIIIIlIlllIlllllllIllIIlIIlIlIIlllIIllllIlllIlIllIIII.a (Lkotlin/NoWhenBranchMatchedException;)Lkotlin/NoWhenBranchMatchedException;
      // 208: athrow
      // 209: ifeq 1d0
      // 20c: goto 213
      // 20f: invokestatic me/octo/client/llIIIllIllIIllIIIlIllIIIIIlIIllIlIIIIlIlllIlllllllIllIIlIIlIlIIlllIIllllIlllIlIllIIII.a (Lkotlin/NoWhenBranchMatchedException;)Lkotlin/NoWhenBranchMatchedException;
      // 212: athrow
      // 213: iinc 16 1
      // 216: aload 3
      // 217: ifnull 229
      // 21a: iload 16
      // 21c: goto 223
      // 21f: invokestatic me/octo/client/llIIIllIllIIllIIIlIllIIIIIlIIllIlIIIIlIlllIlllllllIllIIlIIlIlIIlllIIllllIlllIlIllIIII.a (Lkotlin/NoWhenBranchMatchedException;)Lkotlin/NoWhenBranchMatchedException;
      // 222: athrow
      // 223: ifge 1d0
      // 226: invokestatic kotlin/collections/CollectionsKt.throwCountOverflow ()V
      // 229: aload 3
      // 22a: ifnonnull 1d0
      // 22d: iload 16
      // 22f: i2d
      // 230: dload 10
      // 232: ddiv
      // 233: ldc2_w 0.9
      // 236: dcmpg
      // 237: aload 3
      // 238: ifnull 254
      // 23b: iflt 309
      // 23e: goto 245
      // 241: invokestatic me/octo/client/llIIIllIllIIllIIIlIllIIIIIlIIllIlIIIIlIlllIlllllllIllIIlIIlIlIIlllIIllllIlllIlIllIIII.a (Lkotlin/NoWhenBranchMatchedException;)Lkotlin/NoWhenBranchMatchedException;
      // 244: athrow
      // 245: aload 9
      // 247: checkcast java/lang/Iterable
      // 24a: astore 14
      // 24c: bipush 0
      // 24d: istore 15
      // 24f: aload 14
      // 251: instanceof java/util/Collection
      // 254: aload 3
      // 255: ifnull 28a
      // 258: ifeq 289
      // 25b: goto 262
      // 25e: invokestatic me/octo/client/llIIIllIllIIllIIIlIllIIIIIlIIllIlIIIIlIlllIlllllllIllIIlIIlIlIIlllIIllllIlllIlIllIIII.a (Lkotlin/NoWhenBranchMatchedException;)Lkotlin/NoWhenBranchMatchedException;
      // 261: athrow
      // 262: aload 14
      // 264: checkcast java/util/Collection
      // 267: invokeinterface java/util/Collection.isEmpty ()Z 1
      // 26c: aload 3
      // 26d: ifnull 28a
      // 270: goto 277
      // 273: invokestatic me/octo/client/llIIIllIllIIllIIIlIllIIIIIlIIllIlIIIIlIlllIlllllllIllIIlIIlIlIIlllIIllllIlllIlIllIIII.a (Lkotlin/NoWhenBranchMatchedException;)Lkotlin/NoWhenBranchMatchedException;
      // 276: athrow
      // 277: ifeq 289
      // 27a: goto 281
      // 27d: invokestatic me/octo/client/llIIIllIllIIllIIIlIllIIIIIlIIllIlIIIIlIlllIlllllllIllIIlIIlIlIIlllIIllllIlllIlIllIIII.a (Lkotlin/NoWhenBranchMatchedException;)Lkotlin/NoWhenBranchMatchedException;
      // 280: athrow
      // 281: bipush 0
      // 282: goto 2ef
      // 285: invokestatic me/octo/client/llIIIllIllIIllIIIlIllIIIIIlIIllIlIIIIlIlllIlllllllIllIIlIIlIlIIlllIIllllIlllIlIllIIII.a (Lkotlin/NoWhenBranchMatchedException;)Lkotlin/NoWhenBranchMatchedException;
      // 288: athrow
      // 289: bipush 0
      // 28a: istore 16
      // 28c: aload 14
      // 28e: invokeinterface java/lang/Iterable.iterator ()Ljava/util/Iterator; 1
      // 293: astore 17
      // 295: aload 17
      // 297: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 29c: ifeq 2ed
      // 29f: aload 17
      // 2a1: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 2a6: astore 18
      // 2a8: aload 18
      // 2aa: checkcast net/minecraft/world/level/block/Block
      // 2ad: astore 19
      // 2af: bipush 0
      // 2b0: istore 20
      // 2b2: aload 19
      // 2b4: invokevirtual net/minecraft/world/level/block/Block.defaultBlockState ()Lnet/minecraft/world/level/block/state/BlockState;
      // 2b7: invokevirtual net/minecraft/world/level/block/state/BlockState.isAir ()Z
      // 2ba: aload 3
      // 2bb: ifnull 2f7
      // 2be: aload 3
      // 2bf: ifnull 2e3
      // 2c2: goto 2c9
      // 2c5: invokestatic me/octo/client/llIIIllIllIIllIIIlIllIIIIIlIIllIlIIIIlIlllIlllllllIllIIlIIlIlIIlllIIllllIlllIlIllIIII.a (Lkotlin/NoWhenBranchMatchedException;)Lkotlin/NoWhenBranchMatchedException;
      // 2c8: athrow
      // 2c9: ifeq 295
      // 2cc: goto 2d3
      // 2cf: invokestatic me/octo/client/llIIIllIllIIllIIIlIllIIIIIlIIllIlIIIIlIlllIlllllllIllIIlIIlIlIIlllIIllllIlllIlIllIIII.a (Lkotlin/NoWhenBranchMatchedException;)Lkotlin/NoWhenBranchMatchedException;
      // 2d2: athrow
      // 2d3: iinc 16 1
      // 2d6: aload 3
      // 2d7: ifnull 2e9
      // 2da: iload 16
      // 2dc: goto 2e3
      // 2df: invokestatic me/octo/client/llIIIllIllIIllIIIlIllIIIIIlIIllIlIIIIlIlllIlllllllIllIIlIIlIlIIlllIIllllIlllIlIllIIII.a (Lkotlin/NoWhenBranchMatchedException;)Lkotlin/NoWhenBranchMatchedException;
      // 2e2: athrow
      // 2e3: ifge 295
      // 2e6: invokestatic kotlin/collections/CollectionsKt.throwCountOverflow ()V
      // 2e9: aload 3
      // 2ea: ifnonnull 295
      // 2ed: iload 16
      // 2ef: i2d
      // 2f0: dload 12
      // 2f2: ddiv
      // 2f3: ldc2_w 0.1
      // 2f6: dcmpl
      // 2f7: aload 3
      // 2f8: ifnull 306
      // 2fb: ifgt 309
      // 2fe: goto 305
      // 301: invokestatic me/octo/client/llIIIllIllIIllIIIlIllIIIIIlIIllIlIIIIlIlllIlllllllIllIIlIIlIlIIlllIIllllIlllIlIllIIII.a (Lkotlin/NoWhenBranchMatchedException;)Lkotlin/NoWhenBranchMatchedException;
      // 304: athrow
      // 305: bipush 1
      // 306: goto 30a
      // 309: bipush 0
      // 30a: ireturn
   }

   public final boolean b(@NotNull Vec3 param1) {
      int[] guard = IIIIIIIIlIlIIIllIlllIIIIlIIIIllIIllIlIIlIIllIlIlIllIIIllIlllIllIlIIlllIIIlIIIIIlllIIl.d();
      Intrinsics.checkNotNullParameter(param1, "forwardPosition");
      Vec3 var2;
      try {
         if (guard == null) {
            return false;
         }
         var2 = lIllIIlIlIlIlllllIlIIIIlIIlllllllIlllIllIIIlllIIlIIlIllllllllIlIlIlllIlIIIIllIlIIIllI.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.g(IllIIlIIIIlIIIlIlIlllllIIIIlllllIlIllIllIIllIIlllIllllIIIlIIIllIIlIIIIllIlIlIIIlllIll.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.s());
         if (var2 == null) {
            return false;
         }
      } catch (NoWhenBranchMatchedException error) {
         throw a(error);
      }

      Vec3 var3 = var2.add(0.0, 0.01, 0.0);
      Intrinsics.checkNotNullExpressionValue(var3, "add(...)");
      Iterable<Pair<BlockPos, Block>> var4 = lIllIIlIlIlIlllllIlIIIIlIIlllllllIlllIllIIIlllIIlIIlIllllllllIlIlIlllIlIIIIllIlIIIllI.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.a(var3, param1);
      try {
         if (var4 instanceof Collection<?> collection && collection.isEmpty()) {
            return false;
         }
      } catch (NoWhenBranchMatchedException error) {
         throw a(error);
      }
      for (Pair<BlockPos, Block> var5 : var4) {
         Block var6 = var5.component2();
         if (var6 != null) {
            try {
               if (lIIllIIIIIlIIlIIIIlIllllllIlllIlIlIllIIllIIIllIIIIlIlIlllIIllIIIlllIIIlIlIIIIllIIlllI.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.d().contains(var6)) {
                  return true;
               }
            } catch (NoWhenBranchMatchedException error) {
               throw a(error);
            }
         }
      }
      return false;
   }

   private final BlockPos a(Vec3 param1, Vec3 param2) {
      int[] guard = IIIIIIIIlIlIIIllIlllIIIIlIIIIllIIllIlIIlIIllIlIlIllIIIllIlllIllIlIIlllIIIlIIIIIlllIIl.d();
      Vec3 point = param1;
      for (int index = 0; index < 1000; index++) {
         BlockPos pos = BlockPos.containing(point);
         Intrinsics.checkNotNullExpressionValue(pos, "containing(...)");
         ClientLevel level = this.IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII.level;
         Intrinsics.checkNotNull(level);
         Block block = level.getBlockState(pos).getBlock();
         Intrinsics.checkNotNullExpressionValue(block, "getBlock(...)");
         if (guard == null) {
            break;
         }
         if (lIIllIIIIIlIIlIIIIlIllllllIlllIlIlIllIIllIIIllIIIIlIlIlllIIllIIIlllIIIlIlIIIIllIIlllI.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.a().contains(block)) {
            return pos;
         }
         point = point.add(param2);
         Intrinsics.checkNotNullExpressionValue(point, "add(...)");
      }
      return null;
   }

   private final List<Block> a(Vec3 var1, Vec3 var2, int var3) {
      Object var38 = null; // PX-FIX
      Object var36 = null; // PX-FIX
      int[] var10000 = IIIIIIIIlIlIIIllIlllIIIIlIIIIllIIllIlIIlIIllIlIlIllIIIllIlllIllIlIIlllIIIlIIIIIlllIIl.d();
      Iterable var6 = lIllIIlIlIlIlllllIlIIIIlIIlllllllIlllIllIIIlllIIlIIlIllllllllIlIlIlllIlIIIIllIlIIIllI.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI
         .a(
            var1,
            lIIlIIlllIllIlIIIlIlIIlIlIIllllIIIIlIlIllIlllllllIIllIlllIIllIllIlIlIIllIllIlIIllIlII.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI
               .a(var1, var2, var3)
         );
      int[] var4 = var10000;
      boolean var7 = false;
      var var9 = new ArrayList();
      boolean var10 = false;
      boolean var12 = false;

      for (Object var14 : var6) {
         boolean var16 = false;
         Pair var17 = (Pair)var14;
         boolean var18 = false;

         label67: {
            try {
               if (var4 == null) {
                  break;
               }

               var36 = (Block)var17.getSecond();
               if (var36 == null) {
                  break label67;
               }
            } catch (NoWhenBranchMatchedException var23) {
               throw (RuntimeException)a(var23);
            }

            Block var19 =((Block)( var36));
            boolean var20 = false;
            var9.add(var19);
         }

         if (var4 == null) {
            break;
         }
      }

      var var37 = var9;
      lIllIIlIlIlIlllllIlIIIIlIIlllllllIlllIllIIIlllIIlIIlIllllllllIlIlIlllIlIIIIllIlIIIllI var10001 = lIllIIlIlIlIlllllIlIIIIlIIlllllllIlllIllIIIlllIIlIIlIllllllllIlIlIlllIlIIIIllIlIIIllI.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI;
      Vec3 var10002 = var1.add(0.0, 1.0, 0.0);
      short var10004 = 26595;
      short var10005 = 22034;
      Intrinsics.checkNotNullExpressionValue(var10002, "add(...)");
      lIIlIIlllIllIlIIIlIlIIlIlIIllllIIIIlIlIllIlllllllIIllIlllIIllIllIlIlIIllIllIlIIllIlII var10003 = lIIlIIlllIllIlIIIlIlIIlIlIIllllIIIIlIlIllIlllllllIIllIlllIIllIllIlIlIIllIllIlIIllIlII.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI;
      Vec3 var39 = var1.add(0.0, 1.0, 0.0);
      short var10006 = 26595;
      short var10007 = 22034;
      Intrinsics.checkNotNullExpressionValue(var39, "add(...)");
      var6 = var10001.a(var10002, var10003.a(var39, var2, var3));
      Collection var21 = var37;
      var7 = false;
      var9 = new ArrayList();
      var10 = false;
      var12 = false;

      for (Object var30 : var6) {
         boolean var31 = false;
         Pair var32 = (Pair)var30;
         boolean var33 = false;

         label68: {
            try {
               if (var4 == null) {
                  break;
               }

               var38 = (Block)var32.getSecond();
               if (var38 == null) {
                  break label68;
               }
            } catch (NoWhenBranchMatchedException var22) {
               throw (RuntimeException)a(var22);
            }

            Block var34 =((Block)( var38));
            boolean var35 = false;
            var9.add(var34);
         }

         if (var4 == null) {
            break;
         }
      }

      return CollectionsKt.plus(var21, var9);
   }

   private final List<Block> b(Vec3 var1, Vec3 var2, int var3) {
      Object var22 = null; // PX-FIX
      lIllIIlIlIlIlllllIlIIIIlIIlllllllIlllIllIIIlllIIlIIlIllllllllIlIlIlllIlIIIIllIlIIIllI var10000 = lIllIIlIlIlIlllllIlIIIIlIIlllllllIlllIllIIIlllIIlIIlIllllllllIlIlIlllIlIIIIllIlIIIllI.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI;
      Vec3 var10001 = var1.subtract(0.0, 1.0, 0.0);
      short var10003 = 26590;
      short var10004 = 5318;
      Intrinsics.checkNotNullExpressionValue(var10001, "subtract(...)");
      lIIlIIlllIllIlIIIlIlIIlIlIIllllIIIIlIlIllIlllllllIIllIlllIIllIllIlIlIIllIllIlIIllIlII var10002 = lIIlIIlllIllIlIIIlIlIIlIlIIllllIIIIlIlIllIlllllllIIllIlllIIllIllIlIlIIllIllIlIIllIlII.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI;
      Vec3 var23 = var1.subtract(0.0, 1.0, 0.0);
      short var10005 = 26591;
      short var10006 = 13727;
      Intrinsics.checkNotNullExpressionValue(var23, "subtract(...)");
      Iterable var5 = var10000.a(var10001, var10002.a(var23, var2, var3));
      boolean var6 = false;
      var var8 = new ArrayList();
      int[] var21 = IIIIIIIIlIlIIIllIlllIIIIlIIIIllIIllIlIIlIIllIlIlIllIIIllIlllIllIlIIlllIIIlIIIIIlllIIl.d();
      boolean var9 = false;
      int[] var4 = var21;
      boolean var11 = false;

      for (Object var13 : var5) {
         boolean var15 = false;
         Pair var16 = (Pair)var13;
         boolean var17 = false;

         label37: {
            try {
               if (var4 == null) {
                  break;
               }

               var22 = (Block)var16.getSecond();
               if (var22 == null) {
                  break label37;
               }
            } catch (NoWhenBranchMatchedException var20) {
               throw (RuntimeException)a(var20);
            }

            Block var18 =((Block)( var22));
            boolean var19 = false;
            var8.add(var18);
         }

         if (var4 == null) {
            break;
         }
      }

      return var8;
   }

   private final BlockPos a(float var1) {
      Vec3 var2 = new lIIIIllIIIlIIIlllIlllIIlIIIlIlIIllIIllIllIlIIIIlIllIIlIIllllllIllIIlIIIlIlIllIllllllI(
            this.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII.a() + var1
         )
         .b();
      return new BlockPos((int)Math.rint(var2.x), 0, (int)Math.rint(var2.z));
   }

   @Nullable
   public final BlockPos j() {
      BlockPos var2 = me.octo.client.utils.player.IllIIlIIIIlIIIlIlIlllllIIIIlllllIlIllIllIIllIIlllIllllIIIlIIIllIIlIIIIllIlIlIIIlllIll.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.s();
      ArrayList<BlockPos> var3 = new ArrayList<>();
      int[] guard = IIIIIIIIlIlIIIllIlllIIIIlIIIIllIIllIlIIlIIllIlIlIllIIIllIlllIllIlIIlllIIIlIIIIIlllIIl.d();
      scan:
      for (int var4 = -2; var4 < 3; var4++) {
         for (int var5 = -2; var5 < 3; var5++) {
            BlockPos var6 = var2.offset(var4, 0, var5);
            Intrinsics.checkNotNullExpressionValue(var6, "offset(...)");
            ClientLevel var9 = this.IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII.level;
            Intrinsics.checkNotNull(var9);
            Block var7 = var9.getBlockState(var6).getBlock();
            Intrinsics.checkNotNullExpressionValue(var7, "getBlock(...)");
            ClientLevel var12 = this.IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII.level;
            Intrinsics.checkNotNull(var12);
            Block var8 = var12.getBlockState(var6.offset(0, 1, 0)).getBlock();
            Intrinsics.checkNotNullExpressionValue(var8, "getBlock(...)");
            ClientLevel var13 = this.IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII.level;
            Intrinsics.checkNotNull(var13);
            Block var10 = var13.getBlockState(var6.offset(0, 2, 0)).getBlock();
            Intrinsics.checkNotNullExpressionValue(var10, "getBlock(...)");
            if (guard == null) {
               break scan;
            }
            try {
               if (!var7.defaultBlockState().isAir() && var8.defaultBlockState().isAir() && var10.defaultBlockState().isAir() && this.c(var6)) {
                  var3.add(var6);
               }
            } catch (NoWhenBranchMatchedException error) {
               throw a(error);
            }
         }
      }

      Iterator<BlockPos> var14 = ((Iterable<BlockPos>)var3).iterator();
      try {
         if (guard != null && !var14.hasNext()) {
            return null;
         }
      } catch (NoWhenBranchMatchedException error) {
         throw a(error);
      }
      // At 337-407 a null guard leaves the iterator itself on the stack for the BlockPos cast.
      Object first = guard == null ? var14 : var14.next();
      try {
         if (guard != null && !var14.hasNext()) {
            return (BlockPos)first;
         }
      } catch (NoWhenBranchMatchedException error) {
         throw a(error);
      }

      BlockPos var7x = (BlockPos)first;
      double var8x = me.octo.client.utils.IlIIIllIllIIIIIIIIllIIIIIlIlIIIlIllIlllIlIlIlIIIllIlIIIlIIlIlIllIllIIlllIlllIllllIlIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.a(me.octo.client.utils.lIllIIlIlIlIlllllIlIIIIlIIlllllllIlllIllIIIlllIIlIIlIllllllllIlIlIlllIlIIIIllIlIIIllI.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.d(var7x), false);
      do {
         BlockPos var10x = var14.next();
         double var11 = me.octo.client.utils.IlIIIllIllIIIIIIIIllIIIIIlIlIIIlIllIlllIlIlIlIIIllIlIIIlIIlIlIllIllIIlllIlllIllllIlIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.a(me.octo.client.utils.lIllIIlIlIlIlllllIlIIIIlIIlllllllIlllIllIIIlllIIlIIlIllllllllIlIlIlllIlIIIIllIlIIIllI.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.d(var10x), false);
         if (Double.compare(var8x, var11) > 0) {
            var7x = var10x;
            var8x = var11;
         }
      } while (var14.hasNext());
      return var7x;
   }

   public final boolean c(@NotNull BlockPos param1) {
      Intrinsics.checkNotNullParameter(param1, "pos");
      for (int n2 = -this.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl; n2 < 1; ++n2) {
         for (int n4 = -1; n4 < 2; ++n4) {
            for (int n5 = 0; n5 < 2; ++n5) {
               Block block = this.IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII.level.getBlockState(param1.offset(n4, n2, n5)).getBlock();
               if (lIIllIIIIIlIIlIIIIlIllllllIlllIlIlIllIIllIIIllIIIIlIlIlllIIllIIIlllIIIlIlIIIIllIIlllI.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.b().contains(block) && !block.defaultBlockState().isAir()) {
                  return false;
               }
            }
         }
      }
      return true;}

   public final boolean k() {
      return true;
   }

   public final void l() {
      this.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII = new lIIIIllIIIlIIIlllIlllIIlIIIlIlIIllIIllIllIlIIIIlIllIIlIIllllllIllIIlIIIlIlIllIllllllI(
         this.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII.a() + 180.0F
      );
      this.llIllIllIllllllIllIlIIIlIllIIlIlIllIllIllIIIllIIlIlIIIllllllllIllIlllllIlIIlIlIlllllI = this.a(0.0F);
      this.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl = IllIIlIIIIlIIIlIlIlllllIIIIlllllIlIllIllIIllIIlllIllllIIIlIIIllIIlIIIIllIlIlIIIlllIll.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI
         .s();
      this.IlIIlllIllIIlIlllIlIIlIIlIIIlllIIIllIlIllllllIlllIIIIIIlIlIIIIllIIlllIIlIlIIIIlllllII = this.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl;
   }

   private final boolean d(BlockPos var1) {
      int[] guard = IIIIIIIIlIlIIIllIlllIIIIlIIIIllIIllIlIIlIIllIlIlIllIIIllIlllIllIlIIlllIIIlIIIIIlllIIl.d();
      if (guard == null) {
         return (-3 & 1) != 0;
      }
      for (int dx = -3; dx < 4; dx++) {
         for (int dz = -3; dz < 4; dz++) {
            if (this.IIllIlIIIIlIllllllllllIlIIllIIIIllIlIllIlllIIlIIlIIIIIlIlIIlIlIIlIllIllIIIIIllllIlIIl.contains(var1.offset(dx, 0, dz))) {
               return true;
            }
         }
      }
      return false;
   }

   public final void e(@NotNull BlockPos var1) {
      int var6 = 0; // PX-FIX
      int[] var10000 = IIIIIIIIlIlIIIllIlllIIIIlIIIIllIIllIlIIlIIllIlIlIllIIIllIlllIllIlIIlllIIIlIIIIIlllIIl.d();
      short var10002 = 26620;
      short var10003 = -5270;
      Intrinsics.checkNotNullParameter(var1, "pos");
      int[] var2 = var10000;
      int var3 = -1;

      while (true) {
         if (var3 < 2) {
            var6 = -1;
            if (var2 == null) {
               break;
            }

            int var4 = -1;

            label32: {
               while (var4 < 2) {
                  try {
                     this.IIllIlIIIIlIllllllllllIlIIllIIIIllIlIllIlllIIlIIlIIIIIlIlIIlIlIIlIllIllIIIIIllllIlIIl.add(var1.offset(var3, 0, var4));
                     var4++;
                     if (var2 == null) {
                        break label32;
                     }

                     if (var2 == null) {
                        break;
                     }
                  } catch (NoWhenBranchMatchedException var5) {
                     throw (RuntimeException)a(var5);
                  }
               }

               var3++;
            }

            if (var2 != null) {
               continue;
            }
         }

         var6 = var1.getX();
         break;
      }

      int var10001 = var1.getZ();
      var10002 = 26587;
      var10003 = 32236;
      var10003 = 26617;
      short var10004 = -18646;
      me.octo.client.utils.player.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.g(
         "§c[BLACKLIST] Added 3x3 area around " + var6 + ", " + var10001
      );
   }

   public final void m() {
      this.IIllIlIIIIlIllllllllllIlIIllIIIIllIlIllIlllIIlIIlIIIIIlIlIIlIlIIlIllIllIIIIIllllIlIIl.clear();
   }

    private static final void a(
       llIIIllIllIIllIIIlIllIIIIIlIIllIlIIIIlIlllIlllllllIllIIlIIlIlIIlllIIllllIlllIlIllIIII param0,
       ObjectRef<BlockPos> param1,
       BooleanRef param2,
       BlockPos param3
    ) {
       int[] guard = IIIIIIIIlIlIIIllIlllIIIIlIIIIllIIllIlIIlIIllIlIlIllIIIllIlllIllIlIIlllIIIlIIIIIlllIIl.d();
       double distance = me.octo.client.utils.IlIIIllIllIIIIIIIIllIIIIIlIlIIIlIllIlllIlIlIlIIIllIlIIIlIIlIlIllIllIIlllIlllIllllIlIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.a(lIllIIlIlIlIlllllIlIIIIlIIlllllllIlllIllIIIlllIIlIIlIllllllllIlIlIlllIlIIIIllIlIIIllI.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.d(param3), false);
       if (guard != null && !(distance < 4.0)) {
          return;
       }
       if (guard == null ? distance != 4.0 : param0.IlIlIlIIIIIlIllllllIllIIIIllIlIIlIIIlllllIllIIlIIlIIIllIlIlIIllIlIIllIIllllIlIIllIlIl.a(Integer.valueOf(1500))) {
          param1.element = param3;
       }
       param2.element = true;
    }

   private static final Vec3 f(BlockPos var0) {
      Vec3 var10000 = lIllIIlIlIlIlllllIlIIIIlIIlllllllIlllIllIIIlllIIlIIlIllllllllIlIlIlllIlIIIIllIlIIIllI.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI
         .g(var0)
         .add(0.0, 0.01, 0.0);
      short var10002 = 26595;
      short var10003 = 22034;
      Intrinsics.checkNotNullExpressionValue(var10000, "add(...)");
      return var10000;
   }

   private static NoWhenBranchMatchedException a(NoWhenBranchMatchedException var0) {
      return var0;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static {
      char[] var20 = null; // PX-FIX
   pxClinit: {
      String[] var5 = new String[48];
      int var3 = 0;
      String var2 = "ºx\u0001V§JxT$þTýÆy£9\u0000\u001aO\u000e{\rÆ\u00ad\u0095ÒéÉ\u001c\u00034iàt¨+éâ`t\u0098Ë\u00923b\u001dª\u009eÇ®ß\u0084\u0088:\u0014¥lG\f\u0095_\tþ\u0094:;¥>U§Y\u009b\u00028\u0082\u0017Ç»j\nj\u0010>¨Â÷»\u0014X\u008bÖE½Fmyâ3÷\u000f\u009aÞ\u0004£gÊH\u009ejÐwÍ/5û\u001f;]E4oQ´A\u0005ýE{ö7R¼ùûë\r\u008dPCÉë¥@K\u0011\u0019+\u0007xFûp%'\u000b\u000fc#\u009e@0\u000f6¹·4ÌQX¦\u0015\u0019ÆdU²Y\u0014\u0013t?\u0085}Ïè¨haÎ\u0081A }\b]\u0086\u0016\u0007X\u0087ÿH¥ \u001b\u0007\u000eà38\u0085\u0000\u0080\u0002\u0004ø\u0007|Ö\u009eK2à \nvõs`\u0090+nÍ\u0017³\u0003\u000fÂÆ\u0007\u008a\u0007£Ä\u0097\u009fÂ\u000fX=ù\u0083Üw«¶\u0004Õºm\u0096!Ì\bÀL\u001b\u0098\u001bü¿i\u0010\u0003\u001aµ\u0012\u009c½]ÿÉû.æÎÆ(ì\r\t°C\u0086TÕï¨ws\u0017Ô£\u000béµó¾\u000fR\u0019ªÖºÉ\u001eU\f8ü Îwsë\u008c\u0082\u007f÷y\u0095vâ\u0097\\\u00022>Ô:\u0007fIkX{\bÅ\f»\u0090\u000fý=I\u000b\u0010^Ù@êk\u001böóa\u0085\u000b#èª\u0015$'|\u0004zo\\\fÆñß\t¹WÇ¯KX\u0087Õ\tå%1\u0091ð\u009b\u0081ª¾\u0013T\u0095¨\"Ô\u000fg½_\u001b×¥i´ *ôNá\u0011d\u0003\u0010V@\u0086¯Å\\/<ÎA\u0006Þ\u008eÝ\u0006½³ò°²Ê\b·\u0097\u0091\u0005ô+lx#«S\u0012\u0015Ý\u008c\t\u0084\u009c{é\u0099\u0090¨Ï\u009fõVJB\u00907\u0085+â?´\u0017ð6åñ/Tß\u0003d «\r¹1â|t\u0006\u0015\u001ds¡¼O¹\u0016\u0082¥ÂÉ\u007fh\u009c§\u0096\u0016<=\u0005\u0005\u0013\t¡ßûR\u0093_\u0019Ä¾\nªf\u0004¿*ò§¤\u000b\u008dßáÇ\\Mâ\tÚP\u0013eS7ä!¾¸\u0015°=\u00006A\u0081¢¸³\u0096Ñ¡BÓöÞi§L(Ü\u0080¯±)¾>>O¡\u0095\u008d\u001aF\u009eKXm\u0085\u0019\u0084U´á\u0080\u001bÜ\u009f£<\u0014M\u0012\u0085Bè\u0089\u0082&%19/À\u0098Ã îíG¹%{Vý·\u0098§`^\t)ÏÐmåÀÐÛ\u0098\u0087]7Ó\u008f\u0015\u009a]Î\u001eo\u0088\u00ad^â®\u0013ÉÉ\u0011©±\u00196{\u0007ð÷k\u001eñf¶®§ü²\rh,½uVÿµ^j'^â\u000b$\u00006\"Z\u0086ìO\u008bx0H\u008c\u0081v³xQS\u0018oÁ\u0085¨ÍðQÚn\u0086\u0017¬\u0011b\"êó\u000f¾\u0083\u009cWï\u0095Ç«Ã|\"\u0094«N\u0083\bÍ\u0013Þ\u0095\u001d9Q:\rø\u0001J^«¼3\u009a·\u00ad$Îª\rc¾9©ÅBþE\u000eV\u0013±L";
      int var4 = "ºx\u0001V§JxT$þTýÆy£9\u0000\u001aO\u000e{\rÆ\u00ad\u0095ÒéÉ\u001c\u00034iàt¨+éâ`t\u0098Ë\u00923b\u001dª\u009eÇ®ß\u0084\u0088:\u0014¥lG\f\u0095_\tþ\u0094:;¥>U§Y\u009b\u00028\u0082\u0017Ç»j\nj\u0010>¨Â÷»\u0014X\u008bÖE½Fmyâ3÷\u000f\u009aÞ\u0004£gÊH\u009ejÐwÍ/5û\u001f;]E4oQ´A\u0005ýE{ö7R¼ùûë\r\u008dPCÉë¥@K\u0011\u0019+\u0007xFûp%'\u000b\u000fc#\u009e@0\u000f6¹·4ÌQX¦\u0015\u0019ÆdU²Y\u0014\u0013t?\u0085}Ïè¨haÎ\u0081A }\b]\u0086\u0016\u0007X\u0087ÿH¥ \u001b\u0007\u000eà38\u0085\u0000\u0080\u0002\u0004ø\u0007|Ö\u009eK2à \nvõs`\u0090+nÍ\u0017³\u0003\u000fÂÆ\u0007\u008a\u0007£Ä\u0097\u009fÂ\u000fX=ù\u0083Üw«¶\u0004Õºm\u0096!Ì\bÀL\u001b\u0098\u001bü¿i\u0010\u0003\u001aµ\u0012\u009c½]ÿÉû.æÎÆ(ì\r\t°C\u0086TÕï¨ws\u0017Ô£\u000béµó¾\u000fR\u0019ªÖºÉ\u001eU\f8ü Îwsë\u008c\u0082\u007f÷y\u0095vâ\u0097\\\u00022>Ô:\u0007fIkX{\bÅ\f»\u0090\u000fý=I\u000b\u0010^Ù@êk\u001böóa\u0085\u000b#èª\u0015$'|\u0004zo\\\fÆñß\t¹WÇ¯KX\u0087Õ\tå%1\u0091ð\u009b\u0081ª¾\u0013T\u0095¨\"Ô\u000fg½_\u001b×¥i´ *ôNá\u0011d\u0003\u0010V@\u0086¯Å\\/<ÎA\u0006Þ\u008eÝ\u0006½³ò°²Ê\b·\u0097\u0091\u0005ô+lx#«S\u0012\u0015Ý\u008c\t\u0084\u009c{é\u0099\u0090¨Ï\u009fõVJB\u00907\u0085+â?´\u0017ð6åñ/Tß\u0003d «\r¹1â|t\u0006\u0015\u001ds¡¼O¹\u0016\u0082¥ÂÉ\u007fh\u009c§\u0096\u0016<=\u0005\u0005\u0013\t¡ßûR\u0093_\u0019Ä¾\nªf\u0004¿*ò§¤\u000b\u008dßáÇ\\Mâ\tÚP\u0013eS7ä!¾¸\u0015°=\u00006A\u0081¢¸³\u0096Ñ¡BÓöÞi§L(Ü\u0080¯±)¾>>O¡\u0095\u008d\u001aF\u009eKXm\u0085\u0019\u0084U´á\u0080\u001bÜ\u009f£<\u0014M\u0012\u0085Bè\u0089\u0082&%19/À\u0098Ã îíG¹%{Vý·\u0098§`^\t)ÏÐmåÀÐÛ\u0098\u0087]7Ó\u008f\u0015\u009a]Î\u001eo\u0088\u00ad^â®\u0013ÉÉ\u0011©±\u00196{\u0007ð÷k\u001eñf¶®§ü²\rh,½uVÿµ^j'^â\u000b$\u00006\"Z\u0086ìO\u008bx0H\u008c\u0081v³xQS\u0018oÁ\u0085¨ÍðQÚn\u0086\u0017¬\u0011b\"êó\u000f¾\u0083\u009cWï\u0095Ç«Ã|\"\u0094«N\u0083\bÍ\u0013Þ\u0095\u001d9Q:\rø\u0001J^«¼3\u009a·\u00ad$Îª\rc¾9©ÅBþE\u000eV\u0013±L"
         .length();
      char var1 = '\b';
      int var8 = -1;

      label52:
      while (true) {
         byte var10000 = 103;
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
                     case 0 -> 23;
                     case 1 -> 90;
                     case 2 -> 67;
                     case 3 -> 17;
                     case 4 -> 93;
                     case 5 -> 69;
                     default -> 57;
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
                     b = new String[48];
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

                  var2 = "Ø\f\u0083\u0096\u0015\u0016tR\u0012\u0005Ý\u0096Ø\u000fªdSæ[î\u001c\u0089õu©ø\u0097\u008eI";
                  var4 = "Ø\f\u0083\u0096\u0015\u0016tR\u0012\u0005Ý\u0096Ø\u000fªdSæ[î\u001c\u0089õu©ø\u0097\u008eI".length();
                  var1 = '\r';
                  var8 = -1;
            }

            var10000 = 6;
            var10001 = var2.substring(++var8, var8 + var1);
            var10002 = 0;
         }
      }
   }
}

   private static String a(int var0, int var1) {
      int var2 = (var0 ^ 26610) & 65535;
      if (b[var2] == null) {
         char[] var3 = a[var2].toCharArray();

         short var4 = switch (var3[0] & 0xFF) {
            case 0 -> 84;
            case 1 -> 13;
            case 2 -> 32;
            case 3 -> 6;
            case 4 -> 71;
            case 5 -> 106;
            case 6 -> 72;
            case 7 -> 179;
            case 8 -> 52;
            case 9 -> 165;
            case 10 -> 163;
            case 11 -> 153;
            case 12 -> 222;
            case 13 -> 192;
            case 14 -> 131;
            case 15 -> 216;
            case 16 -> 25;
            case 17 -> 14;
            case 18 -> 114;
            case 19 -> 63;
            case 20 -> 134;
            case 21 -> 46;
            case 22 -> 56;
            case 23 -> 83;
            case 24 -> 168;
            case 25 -> 89;
            case 26 -> 40;
            case 27 -> 238;
            case 28 -> 144;
            case 29 -> 200;
            case 30 -> 172;
            case 31 -> 12;
            case 32 -> 20;
            case 33 -> 196;
            case 34 -> 129;
            case 35 -> 75;
            case 36 -> 245;
            case 37 -> 3;
            case 38 -> 62;
            case 39 -> 132;
            case 40 -> 80;
            case 41 -> 155;
            case 42 -> 213;
            case 43 -> 43;
            case 44 -> 59;
            case 45 -> 101;
            case 46 -> 154;
            case 47 -> 234;
            case 48 -> 70;
            case 49 -> 99;
            case 50 -> 233;
            case 51 -> 31;
            case 52 -> 81;
            case 53 -> 185;
            case 54 -> 23;
            case 55 -> 166;
            case 56 -> 231;
            case 57 -> 127;
            case 58 -> 223;
            case 59 -> 1;
            case 60 -> 50;
            case 61 -> 181;
            case 62 -> 22;
            case 63 -> 48;
            case 64 -> 206;
            case 65 -> 255;
            case 66 -> 175;
            case 67 -> 69;
            case 68 -> 60;
            case 69 -> 143;
            case 70 -> 187;
            case 71 -> 94;
            case 72 -> 150;
            case 73 -> 221;
            case 74 -> 133;
            case 75 -> 211;
            case 76 -> 110;
            case 77 -> 4;
            case 78 -> 79;
            case 79 -> 209;
            case 80 -> 93;
            case 81 -> 100;
            case 82 -> 119;
            case 83 -> 9;
            case 84 -> 202;
            case 85 -> 232;
            case 86 -> 199;
            case 87 -> 170;
            case 88 -> 36;
            case 89 -> 122;
            case 90 -> 18;
            case 91 -> 235;
            case 92 -> 160;
            case 93 -> 214;
            case 94 -> 37;
            case 95 -> 215;
            case 96 -> 35;
            case 97 -> 95;
            case 98 -> 118;
            case 99 -> 19;
            case 100 -> 152;
            case 101 -> 240;
            case 102 -> 229;
            case 103 -> 146;
            case 104 -> 138;
            case 105 -> 7;
            case 106 -> 41;
            case 107 -> 88;
            case 108 -> 113;
            case 109 -> 254;
            case 110 -> 248;
            case 111 -> 39;
            case 112 -> 21;
            case 113 -> 198;
            case 114 -> 107;
            case 115 -> 10;
            case 116 -> 210;
            case 117 -> 82;
            case 118 -> 54;
            case 119 -> 237;
            case 120 -> 8;
            case 121 -> 184;
            case 122 -> 16;
            case 123 -> 141;
            case 124 -> 189;
            case 125 -> 169;
            case 126 -> 225;
            case 127 -> 91;
            case 128 -> 45;
            case 129 -> 51;
            case 130 -> 102;
            case 131 -> 29;
            case 132 -> 191;
            case 133 -> 220;
            case 134 -> 28;
            case 135 -> 44;
            case 136 -> 203;
            case 137 -> 156;
            case 138 -> 61;
            case 139 -> 241;
            case 140 -> 123;
            case 141 -> 33;
            case 142 -> 226;
            case 143 -> 148;
            case 144 -> 186;
            case 145 -> 212;
            case 146 -> 0;
            case 147 -> 145;
            case 148 -> 182;
            case 149 -> 176;
            case 150 -> 109;
            case 151 -> 74;
            case 152 -> 5;
            case 153 -> 188;
            case 154 -> 87;
            case 155 -> 86;
            case 156 -> 96;
            case 157 -> 140;
            case 158 -> 137;
            case 159 -> 17;
            case 160 -> 77;
            case 161 -> 201;
            case 162 -> 151;
            case 163 -> 147;
            case 164 -> 112;
            case 165 -> 97;
            case 166 -> 85;
            case 167 -> 2;
            case 168 -> 224;
            case 169 -> 205;
            case 170 -> 34;
            case 171 -> 208;
            case 172 -> 111;
            case 173 -> 180;
            case 174 -> 104;
            case 175 -> 58;
            case 176 -> 65;
            case 177 -> 26;
            case 178 -> 247;
            case 179 -> 250;
            case 180 -> 217;
            case 181 -> 130;
            case 182 -> 76;
            case 183 -> 178;
            case 184 -> 47;
            case 185 -> 239;
            case 186 -> 27;
            case 187 -> 78;
            case 188 -> 30;
            case 189 -> 204;
            case 190 -> 120;
            case 191 -> 105;
            case 192 -> 98;
            case 193 -> 53;
            case 194 -> 116;
            case 195 -> 157;
            case 196 -> 251;
            case 197 -> 115;
            case 198 -> 49;
            case 199 -> 173;
            case 200 -> 57;
            case 201 -> 142;
            case 202 -> 218;
            case 203 -> 15;
            case 204 -> 177;
            case 205 -> 246;
            case 206 -> 243;
            case 207 -> 193;
            case 208 -> 103;
            case 209 -> 197;
            case 210 -> 139;
            case 211 -> 126;
            case 212 -> 66;
            case 213 -> 190;
            case 214 -> 68;
            case 215 -> 162;
            case 216 -> 42;
            case 217 -> 158;
            case 218 -> 195;
            case 219 -> 73;
            case 220 -> 125;
            case 221 -> 230;
            case 222 -> 249;
            case 223 -> 242;
            case 224 -> 124;
            case 225 -> 92;
            case 226 -> 164;
            case 227 -> 136;
            case 228 -> 253;
            case 229 -> 121;
            case 230 -> 24;
            case 231 -> 117;
            case 232 -> 174;
            case 233 -> 11;
            case 234 -> 252;
            case 235 -> 236;
            case 236 -> 55;
            case 237 -> 135;
            case 238 -> 244;
            case 239 -> 38;
            case 240 -> 207;
            case 241 -> 194;
            case 242 -> 228;
            case 243 -> 227;
            case 244 -> 67;
            case 245 -> 183;
            case 246 -> 64;
            case 247 -> 161;
            case 248 -> 159;
            case 249 -> 90;
            case 250 -> 219;
            case 251 -> 108;
            case 252 -> 167;
            case 253 -> 128;
            case 254 -> 171;
            default -> 149;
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
