package me.octo.client;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import kotlin.ranges.RangesKt;
import me.octo.client.utils.player.lllllIllIlIIllIIlIllllIlIIlIlllllIlIllllIIIlIllIlllllllllIllIIlllIIIIIlIllIIllllIlllI;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class IlIIlIIIIllIlIIIllllIIlIIIIIIlIlIIlIllIIIIIIllllllllIlIlIllIIIIIIIIIlIIIlIIlIIlIlIIII {
   @NotNull
   private final Minecraft IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl;
   private boolean lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII;
   @NotNull
   private ArrayList<IlIlllIIIllllIIIIIlIIIIIIIlIllIlIIIlllIllllIlIlIIIlIlIIllIIllIlIIIlllIIIllllllIIlIlll> IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl;
   @NotNull
   private ArrayList<IlIIlIIIIllIlIIIllllIIlIIIIIIlIlIIlIllIIIIIIllllllllIlIlIllIIIIIIIIIlIIIlIIlIIlIlIIII.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll> lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI;
   private int IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII;
   private final float IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI;
   @NotNull
   private final me.octo.client.utils.lIIllIIIlllIIIlIIIIllllllIIlllIIllllIIIllllllllIIlIIIlllIllllIlllIllIIIIIIllIIIlllIlI IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll;
   @NotNull
   private final me.octo.client.utils.lIIllIIIlllIIIlIIIIllllllIIlllIIllllIIIllllllllIIlIIIlllIllllIlllIllIIIIIIllIIIlllIlI lIlIIllIIIIIIIIlIllIllIllIIIlIlllIlIlIllIlIIlllIllIIIllllllIlIlIIlIIIllIIIlIIlIIIIlll;
   @NotNull
   private final me.octo.client.utils.lIIllIIIlllIIIlIIIIllllllIIlllIIllllIIIllllllllIIlIIIlllIllllIlllIllIIIIIIllIIIlllIlI IlIIlllIllIIlIlllIlIIlIIlIIIlllIIIllIlIllllllIlllIIIIIIlIlIIIIllIIlllIIlIlIIIIlllllII;
   @NotNull
   private final me.octo.client.utils.lIIllIIIlllIIIlIIIIllllllIIlllIIllllIIIllllllllIIlIIIlllIllllIlllIllIIIIIIllIIIlllIlI llIllIllIllllllIllIlIIIlIllIIlIlIllIllIllIIIllIIlIlIIIllllllllIllIlllllIlIIlIlIlllllI;
   @NotNull
   private final me.octo.client.utils.lIIllIIIlllIIIlIIIIllllllIIlllIIllllIIIllllllllIIlIIIlllIllllIlllIllIIIIIIllIIIlllIlI lIIIIIIlllIlllllIlllIllIIIlIlllIllIlIllIIIlllIlIllIlIllllllIIlIIlIlllIIIlIIIlIIlIlIIl;
   @NotNull
   private Vec3 lllIlIIIIIllIIIIlllIlllIIIlllIllllIIIlIIlIlIIlllIIIIIlIllIlIlIlllIlIIlllIIlIlIIlllIlI;
   private double lIIlIlIlIllIlIIIlllIllllIllIIlllllIlIlIIlIIlIIlIIlllIlllIIllIIlllIIIIIlIIIIIlIlllllIl;
   private int lIlIIIlIlIllllIlIIllIIllIIIIllllIIlIIlllIlIIIlIIlIIIlllIlIllIIlIllllIIIlIlIllIIllIlll;
   private boolean IIllIlIIIIlIllllllllllIlIIllIIIIllIlIllIlllIIlIIlIIIIIlIlIIlIlIIlIllIllIIIIIllllIlIIl;
   private boolean llIIlIIIlIlIlIIIllIlIlllllllllIllIlIlIIIlIlIllIllIIIllIIlllllIIllIlIIlIllllIlIllIlllI;
   private boolean IllIlllIlIIlIlIllIlllIlIlIIIIIIIllllllIIIIIllIIIlIlIllllIlllIllIllllIllllIlllllIllIIl;
   private boolean IlIlIlIIIIIlIllllllIllIIIIllIlIIlIIIlllllIllIIlIIlIIIllIlIlIIllIlIIllIIllllIlIIllIlIl;
   @Nullable
   private me.octo.client.utils.player.IlIllIIllIIIlllIlIIlIlIIIIIIlIIlIIlllIIIlIllIllllIlIIlIIlllIIIllIllIllIIlIIIlllllIllI.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll IIllllIllllIIIIllIIlIllIIlIllIlIlllIlIlIlIIIllIllIllIllIlIIIlllIlllIlIllllIlIIlIIllll;
   @Nullable
   private me.octo.client.utils.player.IlIllIIllIIIlllIlIIlIlIIIIIIlIIlIIlllIIIlIllIllllIlIIlIIlllIIIllIllIllIIlIIIlllllIllI.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll IIllIlIlIlIIlIIIlIIIIlIlIllllIlIlIIIIlIIlIIlIIlllIllllllIlIIIlIllIllIlllIlIllIllIllIl;
   @Nullable
   private me.octo.client.utils.player.IlIllIIllIIIlllIlIIlIlIIIIIIlIIlIIlllIIIlIllIllllIlIIlIIlllIIIllIllIllIIlIIIlllllIllI.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll llIIllIIllIlIIlIIllllIlIlIIllIlIIIlIIlIIIIlIIIIllIllllIIlIIlllIllIllIlIllIIlllIlIlIlI;
   @Nullable
   private me.octo.client.utils.player.IlIllIIllIIIlllIlIIlIlIIIIIIlIIlIIlllIIIlIllIllllIlIIlIIlllIIIllIllIllIIlIIIlllllIllI.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll IllIIlllIIIlllllIlIIIllllIllIIlIIIIIlIIIIIIlIlllllllIIIlllIIllllIlIlIlIIlIlIIlllIllll;
   @Nullable
   private me.octo.client.utils.player.IlIllIIllIIIlllIlIIlIlIIIIIIlIIlIIlllIIIlIllIllllIlIIlIIlllIIIllIllIllIIlIIIlllllIllI.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll lllllIllllIlIIIIIIlllIIllllllIlIlIIlIIllIIlllllIIlIIIIIIlllllIIllllllllIIIlllIlllllll;
   @Nullable
   private me.octo.client.utils.player.IlIllIIllIIIlllIlIIlIlIIIIIIlIIlIIlllIIIlIllIllllIlIIlIIlllIIIllIllIllIIlIIIlllllIllI.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll llllllIIIlIlIIIllllIIIIllIIlIlIlIIIlIIlIlIIIlllIlIllIlllIIllIlIIIIIllIlIlIlIlllllllIl;
   private boolean lIIIIIllIllIllIllllIIlllIlIlllIIIlIllIlIlIIIIIIIIlIIllllIIIIIIIllIlIlIIIlIlIllIllIlll;
   @NotNull
   private final me.octo.client.utils.lIIllIIIlllIIIlIIIIllllllIIlllIIllllIIIllllllllIIlIIIlllIllllIlllIllIIIIIIllIIIlllIlI IIllIllIlllIlllIIllIlIIlllIlIIlIIIIIIIlIllIlIlIlIIIlIIIlllIIIIlIllIlIlIlllIIIllIllIll;
   @NotNull
   private final me.octo.client.utils.lIIllIIIlllIIIlIIIIllllllIIlllIIllllIIIllllllllIIlIIIlllIllllIlllIllIIIIIIllIIIlllIlI IIlllllIlIIlIllIllllIlIIlIIIlllllIIllIlIlIlIIIIlllIIlllIllIllIIIIIllllIIIIllllIIlIlII;
   private boolean IIlllllIlIlIIIIIlIIlllllIIIIllIlIIIIllIIllIIIIllIIIIIIIIlllIllIllIlIllIIlllIlllIlIlll;
   private static String[] a;
   private static String[] b;

   public IlIIlIIIIllIlIIIllllIIlIIIIIIlIlIIlIllIIIIIIllllllllIlIlIllIIIIIIIIIlIIIlIIlIIlIlIIII() {
      Minecraft var10001 = Minecraft.getInstance();
      short var10003 = -2954;
      short var10004 = -10139;
      Intrinsics.checkNotNullExpressionValue(var10001, "getInstance(...)");
      this.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl = var10001;
      this.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl = new ArrayList<>();
      this.lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI = new ArrayList<>();
      this.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI = 35.0F;
      this.IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll = new me.octo.client.utils.lIIllIIIlllIIIlIIIIllllllIIlllIIllllIIIllllllllIIlIIIlllIllllIlllIllIIIIIIllIIIlllIlI();
      this.lIlIIllIIIIIIIIlIllIllIllIIIlIlllIlIlIllIlIIlllIllIIIllllllIlIlIIlIIIllIIIlIIlIIIIlll = new me.octo.client.utils.lIIllIIIlllIIIlIIIIllllllIIlllIIllllIIIllllllllIIlIIIlllIllllIlllIllIIIIIIllIIIlllIlI();
      this.IlIIlllIllIIlIlllIlIIlIIlIIIlllIIIllIlIllllllIlllIIIIIIlIlIIIIllIIlllIIlIlIIIIlllllII = new me.octo.client.utils.lIIllIIIlllIIIlIIIIllllllIIlllIIllllIIIllllllllIIlIIIlllIllllIlllIllIIIIIIllIIIlllIlI();
      this.llIllIllIllllllIllIlIIIlIllIIlIlIllIllIllIIIllIIlIlIIIllllllllIllIlllllIlIIlIlIlllllI = new me.octo.client.utils.lIIllIIIlllIIIlIIIIllllllIIlllIIllllIIIllllllllIIlIIIlllIllllIlllIllIIIIIIllIIIlllIlI();
      this.lIIIIIIlllIlllllIlllIllIIIlIlllIllIlIllIIIlllIlIllIlIllllllIIlIIlIlllIIIlIIIlIIlIlIIl = new me.octo.client.utils.lIIllIIIlllIIIlIIIIllllllIIlllIIllllIIIllllllllIIlIIIlllIllllIlllIllIIIIIIllIIIlllIlI();
      Vec3 var1 = Vec3.ZERO;
      var10003 = -2961;
      var10004 = -25541;
      Intrinsics.checkNotNullExpressionValue(Vec3.ZERO, "ZERO");
      this.lllIlIIIIIllIIIIlllIlllIIIlllIllllIIIlIIlIlIIlllIIIIIlIllIlIlIlllIlIIlllIIlIlIIlllIlI = var1;
      this.IIllIllIlllIlllIIllIlIIlllIlIIlIIIIIIIlIllIlIlIlIIIlIIIlllIIIIlIllIlIlIlllIIIllIllIll = new me.octo.client.utils.lIIllIIIlllIIIlIIIIllllllIIlllIIllllIIIllllllllIIlIIIlllIllllIlllIllIIIIIIllIIIlllIlI();
      this.IIlllllIlIIlIllIllllIlIIlIIIlllllIIllIlIlIlIIIIlllIIlllIllIllIIIIIllllIIIIllllIIlIlII = new me.octo.client.utils.lIIllIIIlllIIIlIIIIllllllIIlllIIllllIIIllllllllIIlIIIlllIllllIlllIllIIIIIIllIIIlllIlI();
   }

   public final boolean a() {
      return this.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII;
   }

   public final void a(boolean var1) {
      this.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII = var1;
   }

   @NotNull
   public final ArrayList<IlIlllIIIllllIIIIIlIIIIIIIlIllIlIIIlllIllllIlIlIIIlIlIIllIIllIlIIIlllIIIllllllIIlIlll> b() {
      return this.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl;
   }

   public final void a(@NotNull ArrayList<IlIlllIIIllllIIIIIlIIIIIIIlIllIlIIIlllIllllIlIlIIIlIlIIllIIllIlIIIlllIIIllllllIIlIlll> var1) {
      short var10001 = -2959;
      short var10002 = 6984;
      Intrinsics.checkNotNullParameter(var1, "<set-?>");
      this.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl = var1;
   }

   public final boolean c() {
      return this.llIIlIIIlIlIlIIIllIlIlllllllllIllIlIlIIIlIlIllIllIIIllIIlllllIIllIlIIlIllllIlIllIlllI;
   }

   public final void b(boolean var1) {
      this.llIIlIIIlIlIlIIIllIlIlllllllllIllIlIlIIIlIlIllIllIIIllIIlllllIIllIlIIlIllllIlIllIlllI = var1;
   }

   public final boolean d() {
      return this.IllIlllIlIIlIlIllIlllIlIlIIIIIIIllllllIIIIIllIIIlIlIllllIlllIllIllllIllllIlllllIllIIl;
   }

   public final void c(boolean var1) {
      this.IllIlllIlIIlIlIllIlllIlIlIIIIIIIllllllIIIIIllIIIlIlIllllIlllIllIllllIllllIlllllIllIIl = var1;
   }

   public final boolean e() {
      return this.IlIlIlIIIIIlIllllllIllIIIIllIlIIlIIIlllllIllIIlIIlIIIllIlIlIIllIlIIllIIllllIlIIllIlIl;
   }

   public final void d(boolean var1) {
      this.IlIlIlIIIIIlIllllllIllIIIIllIlIIlIIIlllllIllIIlIIlIIIllIlIlIIllIlIIllIIllllIlIIllIlIl = var1;
   }

   private final void f() {
      String guard = IlIIllIlIllIlIlllIIIIIllIIlIlllIlIIlllllIlIlIIlIIllIIIIIIlIlllIlIlIllIIlIlIlIlIlIIlII.llllIllIIlllIllIIlllIllIIIIlIlIIIIIllIIIlIlllIIllIIllllllIlIlllIIIllIlIIlIlIIllIIIIll.d();
      this.lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI.clear();
      if (guard != null && this.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl.isEmpty()) {
         return;
      }

      Iterable<IlIlllIIIllllIIIIIlIIIIIIIlIllIlIIIlllIllllIlIlIIIlIlIIllIIllIlIIIlllIIIllllllIIlIlll> waypoints = this.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl;
      List<Vec3> positions = new ArrayList<>(CollectionsKt.collectionSizeOrDefault(waypoints, 10));
      for (IlIlllIIIllllIIIIIlIIIIIIIlIllIlIIIlllIllllIlIlIIIlIlIIllIIllIlIIIlllIIIllllllIIlIlll waypoint : waypoints) {
         if (guard == null) {
            break;
         }
         positions.add(me.octo.client.utils.lIllIIlIlIlIlllllIlIIIIlIIlllllllIlllIllIIIlllIIlIIlIllllllllIlIlIlllIlIIIIllIlIIIllI.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.g(waypoint.a()));
      }

      List<Vec3> smooth = me.octo.client.utils.IlIIIllIllIIIIIIIIllIIIIIlIlIIIlIllIlllIlIlIlIIIllIlIIIlIIlIlIllIllIIlllIlllIllllIlIl.a(positions, 0.0, 0, new IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI(this), 6, null);
      int count = smooth.size();
      for (int i = 0; i < count; i++) {
         Vec3 pos = smooth.get(i);
         Vec3 next = smooth.get((i + 1) % smooth.size());
         boolean jump = this.a(pos, next);
         this.lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI.add(new llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll(pos, jump));
         if (guard == null) {
            return;
         }
      }
      me.octo.client.utils.player.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.g("\u00a7aGenerated smooth path with " + this.lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI.size() + " points");
   }

   private final boolean a(Vec3 var1, Vec3 var2) {
      String guard = IlIIllIlIllIlIlllIIIIIllIIlIlllIlIIlllllIlIlIIlIIllIIIIIIlIlllIlIlIllIIlIlIlIlIlIIlII.llllIllIIlllIllIIlllIllIIIIlIlIIIIIllIIIlIlllIIllIIllllllIlIlllIIIllIlIIlIlIIllIIIIll.d();
      ClientLevel level;
      if (guard == null || (level = this.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.level) == null) {
         return false;
      }
      if (var2.y - var1.y > 0.3) {
         return true;
      }

      BlockPos from = BlockPos.containing(var1);
      Intrinsics.checkNotNullExpressionValue(from, "containing(...)");
      BlockPos to = BlockPos.containing(var2);
      Intrinsics.checkNotNullExpressionValue(to, "containing(...)");
      int dx = to.getX() - from.getX();
      int dz = to.getZ() - from.getZ();
      if (dx == 0 && dz == 0) {
         return false;
      }
      BlockPos step = from.offset(RangesKt.coerceIn(dx, -1, 1), 0, RangesKt.coerceIn(dz, -1, 1));
      Intrinsics.checkNotNullExpressionValue(step, "offset(...)");
      BlockState state = level.getBlockState(step);
      Intrinsics.checkNotNullExpressionValue(state, "getBlockState(...)");
      return !state.isAir() && !state.getBlock().defaultBlockState().canBeReplaced();
   }

   private final boolean a(Vec3 var1) {
      String guard = IlIIllIlIllIlIlllIIIIIllIIlIlllIlIIlllllIlIlIIlIIllIIIIIIlIlllIlIlIllIIlIlIlIlIlIIlII.llllIllIIlllIllIIlllIllIIIIlIlIIIIIllIIIlIlllIIllIIllllllIlIlllIIIllIlIIlIlIIllIIIIll.d();
      ClientLevel level;
      if (guard == null || (level = this.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.level) == null) {
         return false;
      }

      BlockPos pos = BlockPos.containing(var1);
      Intrinsics.checkNotNullExpressionValue(pos, "containing(...)");
      BlockState below = level.getBlockState(pos.below());
      Intrinsics.checkNotNullExpressionValue(below, "getBlockState(...)");
      BlockState current = level.getBlockState(pos);
      Intrinsics.checkNotNullExpressionValue(current, "getBlockState(...)");
      BlockState above = level.getBlockState(pos.above());
      Intrinsics.checkNotNullExpressionValue(above, "getBlockState(...)");
      return !below.isAir()
         && (current.isAir() || current.getBlock().defaultBlockState().canBeReplaced())
         && (above.isAir() || above.getBlock().defaultBlockState().canBeReplaced());
   }

   public final void g() {
      String guard = IlIIllIlIllIlIlllIIIIIllIIlIlllIlIIlllllIlIlIIlIIllIIIIIIlIlllIlIlIllIIlIlIlIlIlIIlII.llllIllIIlllIllIIlllIllIIIIlIlIIIIIllIIIlIlllIIllIIllllllIlIlllIIIllIlIIlIlIIllIIIIll.d();
      if (guard == null) {
         return;
      }
      if (!this.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII || this.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl.isEmpty()) {
         me.octo.client.utils.player.llIIlllIIllIlllllllIllIlIIIIllllllIlIlIIllllllIllllIIIIlIIIlllllIlllIlIIlIlIllIIIlIIl.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.p();
         return;
      }
      if (me.octo.client.utils.player.IllIIlIIIIlIIIlIlIlllllIIIIlllllIlIllIllIIllIIlllIllllIIIlIIIllIIlIIIIllIlIlIIIlllIll.n()) {
         me.octo.client.utils.player.llIIlllIIllIlllllllIllIlIIIIllllllIlIlIIllllllIllllIIIIlIIIlllllIlllIlIIlIlIllIIIlIIl.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.p();
         return;
      }
      if (this.IIllIlIlIlIIlIIIlIIIIlIlIllllIlIlIIIIlIIlIIlIIlllIllllllIlIIIlIllIllIlllIlIllIllIllIl != null) {
         this.j();
      }
      this.i();
      if (!me.octo.client.utils.lIIllIlIIllIIIlIIlIIlIIllIIllIIIllIIIlIlIIlIlIlIlIlIllIllIlIIlIIIllIlIIIlIIlIIlIIIlII.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.j() && !this.IIlllllIlIlIIIIIlIIlllllIIIIllIlIIIIllIIllIIIIllIIIIIIIIlllIllIllIlIllIIlllIlllIlIlll
            && me.octo.client.utils.player.IllIIlIIIIlIIIlIlIlllllIIIIlllllIlIllIllIIllIIlllIllllIIIlIIIllIIlIIIIllIlIlIIIlllIll.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.k().a((Number)Integer.valueOf(100))) {
         me.octo.client.utils.player.IlIllIIllIIIlllIlIIlIlIIIIIIlIIlIIlllIIIlIllIllllIlIIlIIlllIIIllIllIllIIlIIIlllllIllI.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll slot = this.IIllllIllllIIIIllIIlIllIIlIllIlIlllIlIlIlIIIllIllIllIllIlIIIlllIlllIlIllllIlIIlIIllll;
         if (slot != null && me.octo.client.utils.player.IllIIlIIIIlIIIlIlIlllllIIIIlllllIlIllIllIIllIIlllIllllIIIlIIIllIIlIIIIllIlIlIIIlllIll.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.K() != slot.b()) {
            me.octo.client.utils.player.IllIIlIIIIlIIIlIlIlllllIIIIlllllIlIllIllIIllIIlllIllllIIIlIIIllIIlIIIIllIlIlIIIlllIll.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.b(slot.b());
         }
      }

      if (this.lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI.isEmpty()) {
         this.f();
         this.IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII = this.h();
         this.IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll.f();
      }
      if (this.lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI.isEmpty()) {
         me.octo.client.utils.player.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.g("\u00a7c[CrimsonBot] No valid path generated, fix waypoints or contact support.");
         me.octo.client.utils.player.llIIlllIIllIlllllllIllIlIIIIllllllIlIlIIllllllIllllIIIIlIIIlllllIlllIlIIlIlIllIIIlIIl.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.p();
         return;
      }

      if (this.lIlIIllIIIIIIIIlIllIllIllIIIlIlllIlIlIllIlIIlllIllIIIllllllIlIlIIlIIIllIIIlIIlIIIIlll.a((Number)Integer.valueOf(2000))) {
         int nearest = this.h();
         Vec3 position = this.lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI.get(nearest).a();
         double distance = me.octo.client.utils.IlIIIllIllIIIIIIIIllIIIIIlIlIIIlIllIlllIlIlIlIIIllIlIIIlIIlIlIllIllIIlllIlllIllllIlIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.a(position, false);
         if (distance > 4.0) {
            kotlin.jvm.internal.StringCompanionObject companion = kotlin.jvm.internal.StringCompanionObject.INSTANCE;
            Object[] values = {Double.valueOf(distance)};
            String formatted = String.format("%.1f", Arrays.copyOf(values, values.length));
            Intrinsics.checkNotNullExpressionValue(formatted, "format(...)");
            me.octo.client.utils.player.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.c("\u00a7e[CrimsonBot] Off-route detected! Resyncing... (" + formatted + "m from path)");
            this.IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII = nearest;
            this.lIlIIIlIlIllllIlIIllIIllIIIIllllIIlIIlllIlIIIlIIlIIIlllIlIllIIlIllllIIIlIlIllIIllIlll = 0;
            me.octo.client.utils.player.IllIIlIllIIIllIlIIlIIIlllllllllIIIIIIIIIlIlllIIIlIlIIIlIlIIlllIIIlIllllIIlIlIIlIlllIl.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.g();
            me.octo.client.utils.player.llIIlllIIllIlllllllIllIlIIIIllllllIlIlIIllllllIllllIIIIlIIIlllllIlllIlIIlIlIllIIIlIIl.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.p();
         }
         this.lIlIIllIIIIIIIIlIllIllIllIIIlIlllIlIlIllIlIIlllIllIIIllllllIlIlIIlIIIllIIIlIIlIIIIlll.f();
      }

      Vec3 current = me.octo.client.utils.player.IllIIlIIIIlIIIlIlIlllllIIIIlllllIlIllIllIIllIIlllIllllIIIlIIIllIIlIIIIllIlIlIIIlllIll.w();
      if (this.IlIIlllIllIIlIlllIlIIlIIlIIIlllIIIllIlIllllllIlllIIIIIIlIlIIIIllIIlllIIlIlIIIIlllllII.a((Number)Integer.valueOf(1000))) {
         if (current.distanceTo(this.lllIlIIIIIllIIIIlllIlllIIIlllIllllIIIlIIlIlIIlllIIIIIlIllIlIlIlllIlIIlllIIlIlIIlllIlI) < 0.2) {
            this.lIlIIIlIlIllllIlIIllIIllIIIIllllIIlIIlllIlIIIlIIlIIIlllIlIllIIlIllllIIIlIlIllIIllIlll++;
            if (this.lIlIIIlIlIllllIlIIllIIllIIIIllllIIlIIlllIlIIIlIIlIIIlllIlIllIIlIllllIIIlIlIllIIllIlll >= 3) {
               me.octo.client.utils.player.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.c("\u00a7c[CrimsonBot] Stuck detected! Finding nearest path point...");
               this.IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII = this.h();
               this.lIlIIIlIlIllllIlIIllIIllIIIIllllIIlIIlllIlIIIlIIlIIIlllIlIllIIlIllllIIIlIlIllIIllIlll = 0;
               me.octo.client.utils.player.IllIIlIllIIIllIlIIlIIIlllllllllIIIIIIIIIlIlllIIIlIlIIIlIlIIlllIIIlIllllIIlIlIIlIlllIl.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.g();
               me.octo.client.utils.player.llIIlllIIllIlllllllIllIlIIIIllllllIlIlIIllllllIllllIIIIlIIIlllllIlllIlIIlIlIllIIIlIIl.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.p();
            }
         } else {
            this.lIlIIIlIlIllllIlIIllIIllIIIIllllIIlIIlllIlIIIlIIlIIIlllIlIllIIlIllllIIIlIlIllIIllIlll = 0;
         }
         this.lllIlIIIIIllIIIIlllIlllIIIlllIllllIIIlIIlIlIIlllIIIIIlIllIlIlIlllIlIIlllIIlIlIIlllIlI = current;
      }

      int ahead = (this.IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII + 4) % this.lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI.size();
      double distance = me.octo.client.utils.IlIIIllIllIIIIIIIIllIIIIIlIlIIIlIllIlllIlIlIlIIIllIlIIIlIIlIlIllIllIIlllIlllIllllIlIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.a(this.lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI.get(ahead).a(), false);
      if (distance < 1.75) {
         this.IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII = (this.IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII + 4) % this.lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI.size();
         this.lIlIIIlIlIllllIlIIllIIllIIIIllllIIlIIlllIlIIIlIIlIIIlllIlIllIIlIllllIIIlIlIllIIllIlll = 0;
      }
      if (!me.octo.client.utils.player.IllIIlIllIIIllIlIIlIIIlllllllllIIIIIIIIIlIlllIIIlIlIIIlIlIIlllIIIlIllllIIlIlIIlIlllIl.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.i()) {
         int offset = this.llIIlIIIlIlIlIIIllIlIlllllllllIllIlIlIIIlIlIllIllIIIllIIlllllIIllIlIIlIllllIlIllIlllI ? 10 : 8 + Random.Default.nextInt(4);
         int index = (this.IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII + offset) % this.lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI.size();
         Vec3 next = this.lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI.get(index).a();
         float yaw = me.octo.client.utils.player.lIlIIIlIlIllllllIllllIIIIllIlllIIllIlllIlIIllIlllllllIllIIIIlIIIIIIIIllllIIIlllIlIlII.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.a(next).a();
         me.octo.client.utils.player.IllIIlIllIIIllIlIIlIIIlllllllllIIIIIIIIIlIlllIIIlIlIIIlIlIIlllIIIlIllllIIlIlIIlIlllIl.a(new lllllIllIlIIllIIlIllllIlIIlIlllllIlIllllIIIlIllIlllllllllIllIIlllIIIIIlIllIIllllIlllI(yaw, this.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI + (float)Random.Default.nextLong(-2L, 2L)));
      }

      Vec3 target = this.lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI.get(ahead).a();
      LocalPlayer player = this.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.player;
      Intrinsics.checkNotNull(player);
      boolean collided = player.horizontalCollision;
      if (collided && !this.IIllIlIIIIlIllllllllllIlIIllIIIIllIlIllIlllIIlIIlIIIIIlIlIIlIlIIlIllIllIIIIIllllIlIIl) {
         this.llIllIllIllllllIllIlIIIlIllIIlIlIllIllIllIIIllIIlIlIIIllllllllIllIlllllIlIIlIlIlllllI.f();
      }
      this.IIllIlIIIIlIllllllllllIlIIllIIIIllIlIllIlllIIlIIlIIIIIlIlIIlIlIIlIllIllIIIIIllllIlIIl = collided;
      if (collided && this.llIllIllIllllllIllIlIIIlIllIIlIlIllIllIllIIIllIIlIlIIIllllllllIllIlllllIlIIlIlIlllllI.a((Number)Integer.valueOf(500))) {
         int nearest = this.h();
         Vec3 position = this.lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI.get(nearest).a();
         if (me.octo.client.utils.IlIIIllIllIIIIIIIIllIIIIIlIlIIIlIllIlllIlIlIlIIIllIlIIIlIIlIlIllIllIIlllIlllIllllIlIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.a(position, false) < 3.0) {
            this.IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII = nearest;
            target = position;
         }
      }
      me.octo.client.utils.player.llIIlllIIllIlllllllIllIlIIIIllllllIlIlIIllllllIllllIIIIlIIIlllllIlllIlIIlIlIllIIIlIIl.a(me.octo.client.utils.player.llIIlllIIllIlllllllIllIlIIIIllllllIlIlIIllllllIllllIIIIlIIIlllllIlllIlIIlIlIllIIIlIIl.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI, target, false, 2, null);

      LocalPlayer after = this.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.player;
      Intrinsics.checkNotNull(after);
      double height = after.getY();
      if (height > this.lIIlIlIlIllIlIIIlllIllllIllIIlllllIlIlIIlIIlIIlIIlllIlllIIllIIlllIIIIIlIIIIIlIlllllIl + 0.2) {
         this.lIIIIIIlllIlllllIlllIllIIIlIlllIllIlIllIIIlllIlIllIlIllllllIIlIIlIlllIIIlIIIlIIlIlIIl.f();
      }
      this.lIIlIlIlIllIlIIIlllIllllIllIIlllllIlIlIIlIIlIIlIIlllIlllIIllIIlllIIIIIlIIIIIlIlllllIl = height;

      Iterable<llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll> points = this.a(5);
      boolean jumpAhead = false;
      if (!(points instanceof Collection<?> collection) || !collection.isEmpty()) {
         for (llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll point : points) {
            if (point.b() && me.octo.client.utils.IlIIIllIllIIIIIIIIllIIIIIlIlIIIlIllIlllIlIlIlIIIllIlIIIlIIlIlIllIllIIlllIlllIllllIlIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.a(point.a(), false) < 2.5 && point.a().y > height + 0.1) {
               jumpAhead = true;
               break;
            }
         }
      }
      boolean blocked = collided && this.llIllIllIllllllIllIlIIIlIllIIlIlIllIllIllIIIllIIlIlIIIllllllllIllIlllllIlIIlIlIlllllI.a((Number)Integer.valueOf(200));
      boolean jump = (jumpAhead || blocked) && this.lIIIIIIlllIlllllIlllIllIIIlIlllIllIlIllIIIlllIlIllIlIllllllIIlIIlIlllIIIlIIIlIIlIlIIl.a((Number)Integer.valueOf(400));
      me.octo.client.utils.player.llIIlllIIllIlllllllIllIlIIIIllllllIlIlIIllllllIllllIIIIlIIIlllllIlllIlIIlIlIllIIIlIIl.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.a("jump", jump);
      me.octo.client.utils.player.llIIlllIIllIlllllllIllIlIIIIllllllIlIlIIllllllIllllIIIIlIIIlllllIlllIlIIlIlIllIIIlIIl.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.a("sprint", true);
      me.octo.client.utils.player.llIIlllIIllIlllllllIllIlIIIIllllllIlIlIIllllllIllllIIIIlIIIlllllIlllIlIIlIlIllIIIlIIl.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.a("sneak", false);
      me.octo.client.utils.player.llIIlllIIllIlllllllIllIlIIIIllllllIlIlIIllllllIllllIIIIlIIIlllllIlllIlIIlIlIllIIIlIIl.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.a("attack", !me.octo.client.utils.lIIllIlIIllIIIlIIlIIlIIllIIllIIIllIIIlIlIIlIlIlIlIlIllIllIlIIlIIIllIlIIIlIIlIIlIIIlII.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.j() && !this.IIlllllIlIlIIIIIlIIlllllIIIIllIlIIIIllIIllIIIIllIIIIIIIIlllIllIllIlIllIIlllIlllIlIlll);
   }
   private final List<IlIIlIIIIllIlIIIllllIIlIIIIIIlIlIIlIllIIIIIIllllllllIlIlIllIIIIIIIIIlIIIlIIlIIlIlIIII.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll> a(int var1) {
      ArrayList<IlIIlIIIIllIlIIIllllIIlIIIIIIlIlIIlIllIIIIIIllllllllIlIlIllIIIIIIIIIlIIIlIIlIIlIlIIII.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll> points = new ArrayList<>();
      String guard = IlIIllIlIllIlIlllIIIIIllIIlIlllIlIIlllllIlIlIIlIIllIIIIIIlIlllIlIlIllIIlIlIlIlIlIIlII.llllIllIIlllIllIIlllIllIIIIlIlIIIIIllIIIlIlllIIllIIllllllIlIlllIIIllIlIIlIlIIllIIIIll.d();
      int count = RangesKt.coerceAtMost(var1, this.lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI.size());
      for (int i = 0; i < count; i++) {
         int index = (this.IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII + i) % this.lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI.size();
         if (guard == null) {
            break;
         }
         points.add(this.lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI.get(index));
      }
      return points;
   }

   private final int h() {
      int nearest = 0;
      String guard = IlIIllIlIllIlIlllIIIIIllIIlIlllIlIIlllllIlIlIIlIIllIIIIIIlIlllIlIlIllIIlIlIlIlIlIIlII.llllIllIIlllIllIIlllIllIIIIlIlIIIIIllIIIlIlllIIllIIllllllIlIlllIIIllIlIIlIlIIllIIIIll.d();
      double best = Double.MAX_VALUE;
      int count = this.lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI.size();
      for (int i = 0; i < count; i++) {
         double distance = me.octo.client.utils.IlIIIllIllIIIIIIIIllIIIIIlIlIIIlIllIlllIlIlIlIIIllIlIIIlIIlIlIllIllIIlllIlllIllllIlIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.a(this.lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI.get(i).a(), false);
         if (guard == null) {
            break;
         }
         if (distance < best) {
            best = distance;
            nearest = i;
         }
      }
      return nearest;
   }

   private final int b(Vec3 var1) {
      String guard = IlIIllIlIllIlIlllIIIIIllIIlIlllIlIIlllllIlIlIIlIIllIIIIIIlIlllIlIlIllIIlIlIlIlIlIIlII.llllIllIIlllIllIIlllIllIIIIlIlIIIIIllIIIlIlllIIllIIllllllIlIlllIIIllIlIIlIlIIllIIIIll.d();
      int nearest = 0;
      double best = Double.MAX_VALUE;
      int count = this.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl.size();
      for (int i = 0; i < count; i++) {
         Vec3 pos = me.octo.client.utils.lIllIIlIlIlIlllllIlIIIIlIIlllllllIlllIllIIIlllIIlIIlIllllllllIlIlIlllIlIIIIllIlIIIllI.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.g(this.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl.get(i).a());
         double distance = var1.distanceTo(pos);
         if (guard == null) {
            break;
         }
         if (distance < best) {
            best = distance;
            nearest = i;
         }
      }
      return nearest;
   }

   private final void i() {
      String guard = IlIIllIlIllIlIlllIIIIIllIIlIlllIlIIlllllIlIlIIlIIllIIIIIIlIlllIlIlIllIIlIlIlIlIlIIlII.llllIllIIlllIllIIlllIllIIIIlIlIIIIIllIIIlIlllIIllIIllllllIlIlllIIIllIlIIlIlIIllIIIIll.d();
      if (guard != null ? this.IIlllllIlIlIIIIIlIIlllllIIIIllIlIIIIllIIllIIIIllIIIIIIIIlllIllIllIlIllIIlllIlllIlIlll || me.octo.client.utils.lIIllIlIIllIIIlIIlIIlIIllIIllIIIllIIIlIlIIlIlIlIlIlIllIllIlIIlIIIllIlIIIlIIlIIlIIIlII.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.j() || !me.octo.client.utils.player.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.g() : !this.IIlllllIlIlIIIIIlIIlllllIIIIllIlIIIIllIIllIIIIllIIIIIIIIlllIllIllIlIllIIlllIlllIlIlll) {
         return;
      }
      me.octo.client.utils.player.IlIllIIllIIIlllIlIIlIlIIIIIIlIIlIIlllIIIlIllIllllIlIIlIIlllIIIllIllIllIIlIIIlllllIllI.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll slot = this.IIllllIllllIIIIllIIlIllIIlIllIlIlllIlIlIlIIIllIllIllIllIlIIIlllIlllIlIllllIlIIlIIllll;
      if (slot == null && guard != null) {
         slot = this.IIllIlIlIlIIlIIIlIIIIlIlIllllIlIlIIIIlIIlIIlIIlllIllllllIlIIIlIllIllIlllIlIllIllIllIl;
      }
      if (slot == null) {
         return;
      }
      int target = slot.b();
      if (guard != null && this.IllIlllIlIIlIlIllIlllIlIlIIIIIIIllllllIIIIIllIIIlIlIllllIlllIllIllllIllllIlllllIllIIl && this.lllllIllllIlIIIIIIlllIIllllllIlIlIIlIIllIIlllllIIlIIIIIIlllllIIllllllllIIIlllIlllllll != null && this.IIllIllIlllIlllIIllIlIIlllIlIIlIIIIIIIlIllIlIlIlIIIlIIIlllIIIIlIllIlIlIlllIIIllIllIll.a((Number)Integer.valueOf(30500))) {
         this.IIlllllIlIlIIIIIlIIlllllIIIIllIlIIIIllIIllIIIIllIIIIIIIIlllIllIllIlIllIIlllIlllIlIlll = true;
         me.octo.client.utils.player.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll queue = me.octo.client.utils.player.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI;
         Function0<Unit> done = () -> IlIIlIIIIllIlIIIllllIIlIIIIIIlIlIIlIllIIIIIIllllllllIlIlIllIIIIIIIIIlIIIlIIlIIlIlIIII.a(this);
         me.octo.client.utils.player.IlIllIIllIIIlllIlIIlIlIIIIIIlIIlIIlllIIIlIllIllllIlIIlIIlllIIIllIllIllIIlIIIlllllIllI.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll item = this.lllllIllllIlIIIIIIlllIIllllllIlIlIIlIIllIIlllllIIlIIIIIIlllllIIllllllllIIIlllIlllllll;
         Intrinsics.checkNotNull(item);
         queue.a(2, done, CollectionsKt.listOf(item.b()), target);
         return;
      }
      if (guard != null ? !this.IlIlIlIIIIIlIllllllIllIIIIllIlIIlIIIlllllIllIIlIIlIIIllIlIlIIllIlIIllIIllllIlIIllIlIl || this.llllllIIIlIlIIIllllIIIIllIIlIlIlIIIlIIlIlIIIlllIlIllIlllIIllIlIIIIIllIlIlIlIlllllllIl == null : !this.IllIlllIlIIlIlIllIlllIlIlIIIIIIIllllllIIIIIllIIIlIlIllllIlllIllIllllIllllIlllllIllIIl) {
         return;
      }
      long interval = this.lIIIIIllIllIllIllllIIlllIlIlllIIIlIllIlIlIIIIIIIIlIIllllIIIIIIIllIlIlIIIlIlIllIllIlll ? 30500L : 20500L;
      if (guard == null || this.IIlllllIlIIlIllIllllIlIIlIIIlllllIIllIlIlIlIIIIlllIIlllIllIllIIIIIllllIIIIllllIIlIlII.a((Number)Long.valueOf(interval))) {
         this.IIlllllIlIlIIIIIlIIlllllIIIIllIlIIIIllIIllIIIIllIIIIIIIIlllIllIllIlIllIIlllIlllIlIlll = true;
         me.octo.client.utils.player.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll queue = me.octo.client.utils.player.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI;
         Function0<Unit> done = () -> IlIIlIIIIllIlIIIllllIIlIIIIIIlIlIIlIllIIIIIIllllllllIlIlIllIIIIIIIIIlIIIlIIlIIlIlIIII.b(this);
         me.octo.client.utils.player.IlIllIIllIIIlllIlIIlIlIIIIIIlIIlIIlllIIIlIllIllllIlIIlIIlllIIIllIllIllIIlIIIlllllIllI.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll item = this.llllllIIIlIlIIIllllIIIIllIIlIlIlIIIlIIlIlIIIlllIlIllIlllIIllIlIIIIIllIlIlIlIlllllllIl;
         Intrinsics.checkNotNull(item);
         queue.a(2, done, CollectionsKt.listOf(item.b()), target);
      }
   }

   private final void j() {
      String guard = IlIIllIlIllIlIlllIIIIIllIIlIlllIlIIlllllIlIlIIlIIllIIIIIIlIlllIlIlIllIIlIlIlIlIlIIlII.llllIllIIlllIllIIlllIllIIIIlIlIIIIIllIIIlIlllIIllIIllllllIlIlllIIIllIlIIlIlIIllIIIIll.d();
      if (!me.octo.client.utils.lIIllIlIIllIIIlIIlIIlIIllIIllIIIllIIIlIlIIlIlIlIlIlIllIllIlIIlIIIllIlIIIlIIlIIlIIIlII.a(me.octo.client.utils.lIIllIlIIllIIIlIIlIIlIIllIIllIIIllIIIlIlIIlIlIlIlIlIllIllIlIIlIIIllIlIIIlIIlIIlIIIlII.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI, false, 1, null)) {
         return;
      }
      me.octo.client.utils.player.IlIllIIllIIIlllIlIIlIlIIIIIIlIIlIIlllIIIlIllIllllIlIIlIIlllIIIllIllIllIIlIIIlllllIllI.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll initial = this.IIllIlIlIlIIlIIIlIIIIlIlIllllIlIlIIIIlIIlIIlIIlllIllllllIlIIIlIllIllIlllIlIllIllIllIl;
      if (initial == null || guard == null) {
         return;
      }
      me.octo.client.utils.player.IlIllIIllIIIlllIlIIlIlIIIIIIlIIlIIlllIIIlIllIllllIlIIlIIlllIIIllIllIllIIlIIIlllllIllI.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll current = me.octo.client.utils.lIIllIlIIllIIIlIIlIIlIIllIIllIIIllIIIlIlIIlIlIlIlIlIllIllIlIIlIIIllIlIIIlIIlIIlIIIlII.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.q();
      if (current == null) {
         return;
      }
      ArrayList<Integer> slots = new ArrayList<>();
      me.octo.client.utils.player.IlIllIIllIIIlllIlIIlIlIIIIIIlIIlIIlllIIIlIllIllllIlIIlIIlllIIIllIllIllIIlIIIlllllIllI.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll third = this.IllIIlllIIIlllllIlIIIllllIllIIlIIIIIlIIIIIIlIlllllllIIIlllIIllllIlIlIlIIlIlIIlllIllll;
      if (third != null) {
         slots.add(third.b());
      }
      me.octo.client.utils.player.IlIllIIllIIIlllIlIIlIlIIIIIIlIIlIIlllIIIlIllIllllIlIIlIIlllIIIllIllIllIIlIIIlllllIllI.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll second = this.llIIllIIllIlIIlIIllllIlIlIIllIlIIIlIIlIIIIlIIIIllIllllIIlIIlllIllIllIlIllIIlllIlIlIlI;
      if (second != null) {
         slots.add(second.b());
      }
      me.octo.client.utils.player.IlIllIIllIIIlllIlIIlIlIIIIIIlIIlIIlllIIIlIllIllllIlIIlIIlllIIIllIllIllIIlIIIlllllIllI.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll other = me.octo.client.utils.lIIllIlIIllIIIlIIlIIlIIllIIllIIIllIIIlIlIIlIlIlIlIlIllIllIlIIlIIIllIlIIIlIIlIIlIIIlII.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.o();
      if (other != null && current.b() != other.b()) {
         slots.add(other.b());
      }
      slots.add(current.b());
      me.octo.client.utils.lIIllIlIIllIIIlIIlIIlIIllIIllIIIllIIIlIlIIlIlIlIlIlIllIllIlIIlIIIllIlIIIlIIlIIlIIIlII.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.w();
      me.octo.client.utils.player.IlIllIIllIIIlllIlIIlIlIIIIIIlIIlIIlllIIIlIllIllllIlIIlIIlllIIIllIllIllIIlIIIlllllIllI.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll destination = this.IIllllIllllIIIIllIIlIllIIlIllIlIlllIlIlIlIIIllIllIllIllIlIIIlllIlllIlIllllIlIIlIIllll;
      int target = (destination == null ? initial : destination).b();
      me.octo.client.utils.player.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.a(2, IlIIlIIIIllIlIIIllllIIlIIIIIIlIlIIlIllIIIIIIllllllllIlIlIllIIIIIIIIIlIIIlIIlIIlIlIIII::o, CollectionsKt.toList(slots), target);
   }

   public final void a(
      @NotNull List<IlIlllIIIllllIIIIIlIIIIIIIlIllIlIIIlllIllllIlIlIIIlIlIIllIIllIlIIIlllIIIllllllIIlIlll> var1,
      @Nullable me.octo.client.utils.player.IlIllIIllIIIlllIlIIlIlIIIIIIlIIlIIlllIIIlIllIllllIlIIlIIlllIIIllIllIllIIlIIIlllllIllI.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll var2
   ) {
      String var10000 = IlIIllIlIllIlIlllIIIIIllIIlIlllIlIIlllllIlIlIIlIIllIIIIIIlIlllIlIlIllIIlIlIlIlIlIIlII.llllIllIIlllIllIIlllIllIIIIlIlIIIIIllIIIlIlllIIllIIllllllIlIlllIIIllIlIIlIlIIllIIIIll.d();
      short var10002 = -2952;
      short var10003 = -14134;
      Intrinsics.checkNotNullParameter(var1, "startWaypoints");
      this.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII = true;
      this.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl.clear();
      this.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl.addAll(var1);
      String var3 = var10000;
      this.lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI.clear();
      this.IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII = 0;
      this.IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll.f();
      this.lIlIIllIIIIIIIIlIllIllIllIIIlIlllIlIlIllIlIIlllIllIIIllllllIlIlIIlIIIllIIIlIIlIIIIlll.f();
      this.llIllIllIllllllIllIlIIIlIllIIlIlIllIllIllIIIllIIlIlIIIllllllllIllIlllllIlIIlIlIlllllI.f();
      this.lIIIIIIlllIlllllIlllIllIIIlIlllIllIlIllIIIlllIlIllIlIllllllIIlIIlIlllIIIlIIIlIIlIlIIl.f();
      this.lllIlIIIIIllIIIIlllIlllIIIlllIllllIIIlIIlIlIIlllIIIIIlIllIlIlIlllIlIIlllIIlIlIIlllIlI = me.octo.client.utils.player.IllIIlIIIIlIIIlIlIlllllIIIIlllllIlIllIllIIllIIlllIllllIIIlIIIllIIlIIIIllIlIlIIIlllIll.w();
      this.lIIlIlIlIllIlIIIlllIllllIllIIlllllIlIlIIlIIlIIlIIlllIlllIIllIIlllIIIIIlIIIIIlIlllllIl = me.octo.client.utils.player.IllIIlIIIIlIIIlIlIlllllIIIIlllllIlIllIllIIllIIlllIllllIIIlIIIllIIlIIIIllIlIlIIIlllIll.w()
         .y;
      this.lIlIIIlIlIllllIlIIllIIllIIIIllllIIlIIlllIlIIIlIIlIIIlllIlIllIIlIllllIIIlIlIllIIllIlll = 0;
      this.IIllIlIIIIlIllllllllllIlIIllIIIIllIlIllIlllIIlIIlIIIIIlIlIIlIlIIlIllIllIIIIIllllIlIIl = false;
      this.IIllllIllllIIIIllIIlIllIIlIllIlIlllIlIlIlIIIllIllIllIllIlIIIlllIlllIlIllllIlIIlIIllll = var2;
      this.IIllIlIlIlIIlIIIlIIIIlIlIllllIlIlIIIIlIIlIIlIIlllIllllllIlIIIlIllIllIlllIlIllIllIllIl = me.octo.client.utils.lIIllIlIIllIIIlIIlIIlIIllIIllIIIllIIIlIlIIlIlIlIlIlIllIllIlIIlIIIllIlIIIlIIlIIlIIIlII.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI
         .q();
      this.llIIllIIllIlIIlIIllllIlIlIIllIlIIIlIIlIIIIlIIIIllIllllIIlIIlllIllIllIlIllIIlllIlIlIlI = me.octo.client.utils.player.IlIllIIllIIIlllIlIIlIlIIIIIIlIIlIIlllIIIlIllIllllIlIIlIIlllIIIllIllIllIIlIIIlllllIllI.a(
         me.octo.client.utils.player.IlIllIIllIIIlllIlIIlIlIIIIIIlIIlIIlllIIIlIllIllllIlIIlIIlllIIIllIllIllIIlIIIlllllIllI.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI,
         false, 1, null);
      this.IllIIlllIIIlllllIlIIIllllIllIIlIIIIIlIIIIIIlIlllllllIIIlllIIllllIlIlIlIIlIlIIlllIllll = me.octo.client.utils.player.IlIllIIllIIIlllIlIIlIlIIIIIIlIIlIIlllIIIlIllIllllIlIIlIIlllIIIllIllIllIIlIIIlllllIllI.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI
         .t();
      this.IIlllllIlIlIIIIIlIIlllllIIIIllIlIIIIllIIllIIIIllIIIIIIIIlllIllIllIlIllIIlllIlllIlIlll = false;
      boolean var5 = this.IllIlllIlIIlIlIllIlllIlIlIIIIIIIllllllIIIIIllIIIlIlIllllIlllIllIllllIllllIlllllIllIIl;
      if (var3 != null) {
         if (this.IllIlllIlIIlIlIllIlllIlIlIIIIIIIllllllIIIIIllIIIlIlIllllIlllIllIllllIllllIlllllIllIIl) {
            var10002 = -2960;
            var10003 = 29202;
            this.lllllIllllIlIIIIIIlllIIllllllIlIlIIlIIllIIlllllIIlIIIIIIlllllIIllllllllIIIlllIlllllll = me.octo.client.utils.player.IlIllIIllIIIlllIlIIlIlIIIIIIlIIlIIlllIIIlIllIllllIlIIlIIlllIIIllIllIllIIlIIIlllllIllI.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI
               .a("Rogue Sword");
         }

         var5 = this.IlIlIlIIIIIlIllllllIllIIIIllIlIIlIIIlllllIllIIlIIlIIIllIlIlIIllIlIIllIIllllIlIIllIlIl;
      }

      if (var5) {
         short var10001 = -2945;
         var10002 = -18412;
         me.octo.client.utils.player.IlIllIIllIIIlllIlIIlIlIIIIIIlIIlIIlllIIIlIllIllllIlIIlIIlllIIIllIllIllIIlIIIlllllIllI.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll var4 = me.octo.client.utils.player.IlIllIIllIIIlllIlIIlIlIIIIIIlIIlIIlllIIIlIllIllllIlIIlIIlllIIIllIllIllIIlIIIlllllIllI.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI
            .a("Weirder Tuba");
         if (var3 != null) {
            if (var4 != null) {
               this.llllllIIIlIlIIIllllIIIIllIIlIlIlIIIlIIlIlIIIlllIlIllIlllIIllIlIIIIIllIlIlIlIlllllllIl = var4;
               this.lIIIIIllIllIllIllllIIlllIlIlllIIIlIllIlIlIIIIIIIIlIIllllIIIIIIIllIlIlIIIlIlIllIllIlll = true;
               if (var3 != null) {
                  return;
               }
            }

            var10002 = -2946;
            var10003 = -10260;
            this.llllllIIIlIlIIIllllIIIIllIIlIlIlIIIlIIlIlIIIlllIlIllIlllIIllIlIIIIIllIlIlIlIlllllllIl = me.octo.client.utils.player.IlIllIIllIIIlllIlIIlIlIIIIIIlIIlIIlllIIIlIllIllllIlIIlIIlllIIIllIllIllIIlIIIlllllIllI.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI
               .a("Weird Tuba");
         }

         this.lIIIIIllIllIllIllllIIlllIlIlllIIIlIllIlIlIIIIIIIIlIIllllIIIIIIIllIlIlIIIlIlIllIllIlll = false;
      }
   }

   public final void k() {
      this.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII = false;
      me.octo.client.utils.player.llIIlllIIllIlllllllIllIlIIIIllllllIlIlIIllllllIllllIIIIlIIIlllllIlllIlIIlIlIllIIIlIIl.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI
         .p();
      short var10001 = -2953;
      short var10002 = 5970;
      me.octo.client.utils.player.llIIlllIIllIlllllllIllIlIIIIllllllIlIlIIllllllIllllIIIIlIIIlllllIlllIlIIlIlIllIIIlIIl.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI
         .a("attack", false);
      var10001 = -2976;
      var10002 = 17712;
      me.octo.client.utils.player.llIIlllIIllIlllllllIllIlIIIIllllllIlIlIIllllllIllllIIIIlIIIlllllIlllIlIIlIlIllIIIlIIl.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI
         .a("sprint", false);
      var10001 = -2955;
      var10002 = 32496;
      me.octo.client.utils.player.llIIlllIIllIlllllllIllIlIIIIllllllIlIlIIllllllIllllIIIIlIIIlllllIlllIlIIlIlIllIIIlIIl.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI
         .a("jump", false);
      this.lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI.clear();
      this.lIlIIIlIlIllllIlIIllIIllIIIIllllIIlIIlllIlIIIlIIlIIIlllIlIllIIlIllllIIIlIlIllIIllIlll = 0;
      this.IIllIlIIIIlIllllllllllIlIIllIIIIllIlIllIlllIIlIIlIIIIIlIlIIlIlIIlIllIllIIIIIllllIlIIl = false;
   }

   @NotNull
   public final List<Vec3> l() {
      Iterable<llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll> points = this.lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI;
      String guard = IlIIllIlIllIlIlllIIIIIllIIlIlllIlIIlllllIlIlIIlIIllIIIIIIlIlllIlIlIllIIlIlIlIlIlIIlII.llllIllIIlllIllIIlllIllIIIIlIlIIIIIllIIIlIlllIIllIIllllllIlIlllIIIllIlIIlIlIIllIIIIll.d();
      ArrayList<Vec3> result = new ArrayList<>(CollectionsKt.collectionSizeOrDefault(points, 10));
      for (llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll point : points) {
         if (guard == null) {
            break;
         }
         result.add(point.a());
      }
      return result;
   }

   public final int m() {
      String guard = IlIIllIlIllIlIlllIIIIIllIIlIlllIlIIlllllIlIlIIlIIllIIIIIIlIlllIlIlIllIIlIlIlIlIlIIlII.llllIllIIlllIllIIlllIllIIIIlIlIIIIIllIIIlIlllIIllIIllllllIlIlllIIIllIlIIlIlIIllIIIIll.d();
      boolean empty = this.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl.isEmpty();
      if (guard != null && empty) {
         return 0;
      }
      int nearest = empty ? 1 : 0;
      double best = Double.MAX_VALUE;
      Vec3 current = me.octo.client.utils.player.IllIIlIIIIlIIIlIlIlllllIIIIlllllIlIllIllIIllIIlllIllllIIIlIIIllIIlIIIIllIlIlIIIlllIll.w();
      int count = this.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl.size();
      for (int i = 0; i < count; i++) {
         Vec3 pos = me.octo.client.utils.lIllIIlIlIlIlllllIlIIIIlIIlllllllIlllIllIIIlllIIlIIlIllllllllIlIlIlllIlIIIIllIlIIIllI.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.g(this.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl.get(i).a());
         double distance = me.octo.client.utils.IlIIIllIllIIIIIIIIllIIIIIlIlIIIlIllIlllIlIlIlIIIllIlIIIlIIlIlIllIllIIlllIlllIllllIlIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.c(current, pos);
         if (guard == null) {
            break;
         }
         if (distance < best) {
            best = distance;
            nearest = i;
         }
      }
      return nearest;
   }

   public final int n() {
      return this.IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII;
   }

   private static final Unit a(IlIIlIIIIllIlIIIllllIIlIIIIIIlIlIIlIllIIIIIIllllllllIlIlIllIIIIIIIIIlIIIlIIlIIlIlIIII var0) {
      var0.IIlllllIlIlIIIIIlIIlllllIIIIllIlIIIIllIIllIIIIllIIIIIIIIlllIllIllIlIllIIlllIlllIlIlll = false;
      var0.IIllIllIlllIlllIIllIlIIlllIlIIlIIIIIIIlIllIlIlIlIIIlIIIlllIIIIlIllIlIlIlllIIIllIllIll.f();
      return Unit.INSTANCE;
   }

   private static final Unit b(IlIIlIIIIllIlIIIllllIIlIIIIIIlIlIIlIllIIIIIIllllllllIlIlIllIIIIIIIIIlIIIlIIlIIlIlIIII var0) {
      var0.IIlllllIlIlIIIIIlIIlllllIIIIllIlIIIIllIIllIIIIllIIIIIIIIlllIllIllIlIllIIlllIlllIlIlll = false;
      var0.IIlllllIlIIlIllIllllIlIIlIIIlllllIIllIlIlIlIIIIlllIIlllIllIllIIIIIllllIIIIllllIIlIlII.f();
      return Unit.INSTANCE;
   }

   private static final Unit o() {
      me.octo.client.utils.lIIllIlIIllIIIlIIlIIlIIllIIllIIIllIIIlIlIIlIlIlIlIlIllIllIlIIlIIIllIlIIIlIIlIIlIIIlII.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI
         .x();
      return Unit.INSTANCE;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static {
      char[] var20 = null; // PX-FIX
      String[] var5 = new String[27];
      int var3 = 0;
      String var2 = "\u0000½Lp\u000b\u0092û\u008cüÝP¼ ¼Ç9\u0006\u0004N¿>\u007f\u009a\u0010ùdÆ`]d\u001e\u000e\u007féE\u000b4\u0000½ê\u0007, ]\u0011^\u009c\u001f\u000bd)õ¾AWÐGd\u0005\u0006\u0006\u009aQ:Q\u0004a\u000f'£\u0083î£55uC\u008b\u008fÅ\u0089\u001f\r\u0004DJ>¨\u000fº\u00050:Õ¯û&\u009aá´\u0088î¶á\fæ`\u000eÛðYæ<\u009cÐC±\nÏÖ+\rTÆTw\u001eR\u0006\u0087\u001eÏ4qÛ\u000eÇÖ\u0082>x×öÀË'\u0002\u0019\u000b\u0091\u0012I\u008fÐ\u0016\u009dÜS\u008c\u001eå÷#\u00adÔ¬±V\u0098\u00123\u0012\u009f¥tªnB¹<\u0003\u00183³\u007f],\u0005\u001d`à\u001eX\u0013ÜÑÍZ\u0097¹\n×jvÊ>ß\f\u0095¦FÙ\u0014EÞ>\u0095ãIoúã\u007f/ÖÖ\u0013]\u0017\u0007?åZ\u0098Û^°.(sßÃ\u0099\u008cgà«8_@bµæ|j\u008fÕxc»C[$m\u00ad\\óÐ\u0097ÞÄgSå^à¼Q\u009aÍêB\u009aOÜÔçJ\u008f»/c\u0004\u0013O..\u0005\u0093ã\fÒ21®ðÛø(&6\rAÔ\u0084G\u0095U\u0096;\u0096ËDÚ\rì\u007f%Y\u0018\u0011ýp\u000eµÇ9k\u008dÄØõÇÜ¶3Im¢d\u0080<±\u0006\u001a>*¼\u0006Ü\u0007×\u0005·Û\u000b0Ó\fªÿõÅj\u0092\u008d\u001cÜ\u008fÒ3<°\u0097\u0018ÒPc9¥ Á¸å\u0012\u0001f\u00ad\u009a\u0095Ûy6³¯ì5\u0015`ªl\u0095C\u009d4(Ä16\u0003)\u0094\u001f2¦F\u009d\u0019\u009fÒÔ®\u0097\t\u008b{\u001dám\u0099\u007f\u009a";
      int var4 = "\u0000½Lp\u000b\u0092û\u008cüÝP¼ ¼Ç9\u0006\u0004N¿>\u007f\u009a\u0010ùdÆ`]d\u001e\u000e\u007féE\u000b4\u0000½ê\u0007, ]\u0011^\u009c\u001f\u000bd)õ¾AWÐGd\u0005\u0006\u0006\u009aQ:Q\u0004a\u000f'£\u0083î£55uC\u008b\u008fÅ\u0089\u001f\r\u0004DJ>¨\u000fº\u00050:Õ¯û&\u009aá´\u0088î¶á\fæ`\u000eÛðYæ<\u009cÐC±\nÏÖ+\rTÆTw\u001eR\u0006\u0087\u001eÏ4qÛ\u000eÇÖ\u0082>x×öÀË'\u0002\u0019\u000b\u0091\u0012I\u008fÐ\u0016\u009dÜS\u008c\u001eå÷#\u00adÔ¬±V\u0098\u00123\u0012\u009f¥tªnB¹<\u0003\u00183³\u007f],\u0005\u001d`à\u001eX\u0013ÜÑÍZ\u0097¹\n×jvÊ>ß\f\u0095¦FÙ\u0014EÞ>\u0095ãIoúã\u007f/ÖÖ\u0013]\u0017\u0007?åZ\u0098Û^°.(sßÃ\u0099\u008cgà«8_@bµæ|j\u008fÕxc»C[$m\u00ad\\óÐ\u0097ÞÄgSå^à¼Q\u009aÍêB\u009aOÜÔçJ\u008f»/c\u0004\u0013O..\u0005\u0093ã\fÒ21®ðÛø(&6\rAÔ\u0084G\u0095U\u0096;\u0096ËDÚ\rì\u007f%Y\u0018\u0011ýp\u000eµÇ9k\u008dÄØõÇÜ¶3Im¢d\u0080<±\u0006\u001a>*¼\u0006Ü\u0007×\u0005·Û\u000b0Ó\fªÿõÅj\u0092\u008d\u001cÜ\u008fÒ3<°\u0097\u0018ÒPc9¥ Á¸å\u0012\u0001f\u00ad\u009a\u0095Ûy6³¯ì5\u0015`ªl\u0095C\u009d4(Ä16\u0003)\u0094\u001f2¦F\u009d\u0019\u009fÒÔ®\u0097\t\u008b{\u001dám\u0099\u007f\u009a"
         .length();
      char var1 = 4;
      int var8 = -1;

      label52:
while (true) {
         byte var10000 = 121;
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
                     case 0 -> 73;
                     case 1 -> 89;
                     case 2 -> 121;
                     case 3 -> 17;
                     case 4 -> 104;
                     case 5 -> 15;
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
                     b = new String[27];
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

                  var2 = ";\u0015\u0004\u0096ßAù\u0083\u00952\u009d\u0004~Ò\u000b\u0015";
                  var4 = ";\u0015\u0004\u0096ßAù\u0083\u00952\u009d\u0004~Ò\u000b\u0015".length();
                  var1 = 11;
                  var8 = -1;
            }

            var10000 = 92;
            var10001 = var2.substring(++var8, var8 + var1);
            var10002 = 0;
         }
      }
   }

   private static String a(int var0, int var1) {
      int var2 = (var0 ^ -2955) & 65535;
      if (b[var2] == null) {
         char[] var3 = a[var2].toCharArray();

         short var4 = switch (var3[0] & 0xFF) {
            case 0 -> 219;
            case 1 -> 218;
            case 2 -> 149;
            case 3 -> 227;
            case 4 -> 151;
            case 5 -> 196;
            case 6 -> 58;
            case 7 -> 159;
            case 8 -> 135;
            case 9 -> 214;
            case 10 -> 141;
            case 11 -> 21;
            case 12 -> 199;
            case 13 -> 23;
            case 14 -> 1;
            case 15 -> 94;
            case 16 -> 155;
            case 17 -> 57;
            case 18 -> 97;
            case 19 -> 120;
            case 20 -> 254;
            case 21 -> 195;
            case 22 -> 194;
            case 23 -> 48;
            case 24 -> 249;
            case 25 -> 186;
            case 26 -> 67;
            case 27 -> 247;
            case 28 -> 40;
            case 29 -> 52;
            case 30 -> 127;
            case 31 -> 123;
            case 32 -> 152;
            case 33 -> 228;
            case 34 -> 119;
            case 35 -> 160;
            case 36 -> 205;
            case 37 -> 25;
            case 38 -> 224;
            case 39 -> 81;
            case 40 -> 126;
            case 41 -> 154;
            case 42 -> 215;
            case 43 -> 243;
            case 44 -> 80;
            case 45 -> 13;
            case 46 -> 88;
            case 47 -> 193;
            case 48 -> 150;
            case 49 -> 161;
            case 50 -> 47;
            case 51 -> 138;
            case 52 -> 253;
            case 53 -> 252;
            case 54 -> 102;
            case 55 -> 115;
            case 56 -> 244;
            case 57 -> 114;
            case 58 -> 108;
            case 59 -> 19;
            case 60 -> 176;
            case 61 -> 0;
            case 62 -> 212;
            case 63 -> 112;
            case 64 -> 98;
            case 65 -> 125;
            case 66 -> 79;
            case 67 -> 24;
            case 68 -> 76;
            case 69 -> 109;
            case 70 -> 4;
            case 71 -> 248;
            case 72 -> 220;
            case 73 -> 167;
            case 74 -> 153;
            case 75 -> 171;
            case 76 -> 175;
            case 77 -> 99;
            case 78 -> 166;
            case 79 -> 172;
            case 80 -> 168;
            case 81 -> 83;
            case 82 -> 111;
            case 83 -> 240;
            case 84 -> 12;
            case 85 -> 177;
            case 86 -> 130;
            case 87 -> 216;
            case 88 -> 62;
            case 89 -> 255;
            case 90 -> 158;
            case 91 -> 137;
            case 92 -> 106;
            case 93 -> 237;
            case 94 -> 107;
            case 95 -> 184;
            case 96 -> 197;
            case 97 -> 101;
            case 98 -> 145;
            case 99 -> 250;
            case 100 -> 213;
            case 101 -> 51;
            case 102 -> 85;
            case 103 -> 148;
            case 104 -> 53;
            case 105 -> 61;
            case 106 -> 181;
            case 107 -> 10;
            case 108 -> 211;
            case 109 -> 28;
            case 110 -> 192;
            case 111 -> 35;
            case 112 -> 204;
            case 113 -> 90;
            case 114 -> 11;
            case 115 -> 128;
            case 116 -> 46;
            case 117 -> 217;
            case 118 -> 162;
            case 119 -> 208;
            case 120 -> 134;
            case 121 -> 170;
            case 122 -> 63;
            case 123 -> 71;
            case 124 -> 122;
            case 125 -> 78;
            case 126 -> 140;
            case 127 -> 34;
            case 128 -> 92;
            case 129 -> 209;
            case 130 -> 33;
            case 131 -> 36;
            case 132 -> 84;
            case 133 -> 144;
            case 134 -> 27;
            case 135 -> 180;
            case 136 -> 17;
            case 137 -> 3;
            case 138 -> 20;
            case 139 -> 232;
            case 140 -> 200;
            case 141 -> 31;
            case 142 -> 41;
            case 143 -> 7;
            case 144 -> 54;
            case 145 -> 6;
            case 146 -> 104;
            case 147 -> 133;
            case 148 -> 100;
            case 149 -> 245;
            case 150 -> 32;
            case 151 -> 203;
            case 152 -> 89;
            case 153 -> 95;
            case 154 -> 174;
            case 155 -> 157;
            case 156 -> 72;
            case 157 -> 139;
            case 158 -> 37;
            case 159 -> 87;
            case 160 -> 164;
            case 161 -> 210;
            case 162 -> 230;
            case 163 -> 225;
            case 164 -> 91;
            case 165 -> 132;
            case 166 -> 223;
            case 167 -> 156;
            case 168 -> 16;
            case 169 -> 124;
            case 170 -> 116;
            case 171 -> 5;
            case 172 -> 185;
            case 173 -> 14;
            case 174 -> 222;
            case 175 -> 43;
            case 176 -> 74;
            case 177 -> 163;
            case 178 -> 103;
            case 179 -> 66;
            case 180 -> 143;
            case 181 -> 165;
            case 182 -> 207;
            case 183 -> 241;
            case 184 -> 136;
            case 185 -> 235;
            case 186 -> 121;
            case 187 -> 42;
            case 188 -> 86;
            case 189 -> 142;
            case 190 -> 59;
            case 191 -> 18;
            case 192 -> 242;
            case 193 -> 229;
            case 194 -> 93;
            case 195 -> 45;
            case 196 -> 22;
            case 197 -> 236;
            case 198 -> 173;
            case 199 -> 77;
            case 200 -> 50;
            case 201 -> 183;
            case 202 -> 9;
            case 203 -> 234;
            case 204 -> 117;
            case 205 -> 131;
            case 206 -> 69;
            case 207 -> 231;
            case 208 -> 29;
            case 209 -> 118;
            case 210 -> 49;
            case 211 -> 201;
            case 212 -> 113;
            case 213 -> 129;
            case 214 -> 147;
            case 215 -> 105;
            case 216 -> 251;
            case 217 -> 146;
            case 218 -> 75;
            case 219 -> 82;
            case 220 -> 191;
            case 221 -> 8;
            case 222 -> 55;
            case 223 -> 238;
            case 224 -> 64;
            case 225 -> 56;
            case 226 -> 182;
            case 227 -> 233;
            case 228 -> 246;
            case 229 -> 15;
            case 230 -> 26;
            case 231 -> 60;
            case 232 -> 239;
            case 233 -> 189;
            case 234 -> 198;
            case 235 -> 38;
            case 236 -> 2;
            case 237 -> 73;
            case 238 -> 202;
            case 239 -> 169;
            case 240 -> 187;
            case 241 -> 190;
            case 242 -> 221;
            case 243 -> 226;
            case 244 -> 30;
            case 245 -> 39;
            case 246 -> 206;
            case 247 -> 70;
            case 248 -> 96;
            case 249 -> 110;
            case 250 -> 188;
            case 251 -> 179;
            case 252 -> 44;
            case 253 -> 178;
            case 254 -> 65;
            default -> 68;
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
      @NotNull
      private final Vec3 IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl;
      private final boolean lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII;
      private static String[] a;
      private static String[] b;

      public llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll(@NotNull Vec3 var1, boolean var2) {
         short var10001 = -10796;
         short var10002 = -7949;
         Intrinsics.checkNotNullParameter(var1, "pos");
         super();
         this.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl = var1;
         this.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII = var2;
      }

      @NotNull
      public final Vec3 a() {
         return this.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl;
      }

      public final boolean b() {
         return this.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII;
      }

      @NotNull
      public final Vec3 c() {
         return this.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl;
      }

      public final boolean d() {
         return this.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII;
      }

      @NotNull
      public final IlIIlIIIIllIlIIIllllIIlIIIIIIlIlIIlIllIIIIIIllllllllIlIlIllIIIIIIIIIlIIIlIIlIIlIlIIII.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll a(
         @NotNull Vec3 var1, boolean var2
      ) {
         short var10001 = -10794;
         short var10002 = -4522;
         Intrinsics.checkNotNullParameter(var1, "pos");
         return new IlIIlIIIIllIlIIIllllIIlIIIIIIlIlIIlIllIIIIIIllllllllIlIlIllIIIIIIIIIlIIIlIIlIIlIlIIII.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll(
            var1, var2
         );
      }

      @NotNull
      @Override
      public String toString() {
         short var10002 = -10793;
         short var10003 = -30736;
         var10003 = -10795;
         short var10004 = 27888;
         return "PathPoint(pos="
            + this.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl
            + ", jump="
            + this.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII
            + ")";
      }

      @Override
      public int hashCode() {
         int var1 = this.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.hashCode();
         return var1 * 31 + Boolean.hashCode(this.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII);
      }

      @Override
      public boolean equals(@Nullable Object var1) {
         String var2 = IlIIllIlIllIlIlllIIIIIllIIlIlllIlIIlllllIlIlIIlIIllIIIIIIlIlllIlIlIllIIlIlIlIlIlIIlII.llllIllIIlllIllIIlllIllIIIIlIlIIIIIllIIIlIlllIIllIIllllllIlIlllIIIllIlIIlIlIIllIIIIll.d();
         Object var10000 = this;
         if (var2 != null) {
            if (this == var1) {
               return true;
            }

            var10000 = var1;
         }

         if (var2 != null) {
            if (!(
               var10000 instanceof IlIIlIIIIllIlIIIllllIIlIIIIIIlIlIIlIllIIIIIIllllllllIlIlIllIIIIIIIIIlIIIlIIlIIlIlIIII.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll
            )) {
               return false;
            }

            var10000 = var1;
         }

         IlIIlIIIIllIlIIIllllIIlIIIIIIlIlIIlIllIIIIIIllllllllIlIlIllIIIIIIIIIlIIIlIIlIIlIlIIII.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll var3 = (IlIIlIIIIllIlIIIllllIIlIIIIIIlIlIIlIllIIIIIIllllllllIlIlIllIIIIIIIIIlIIIlIIlIIlIlIIII.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll)var10000;
         boolean var4 = Intrinsics.areEqual(
            this.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl,
            var3.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl
         );
         if (var2 != null) {
            if (!var4) {
               return false;
            }

            var4 = this.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII;
         }

         if (var2 != null) {
            if (var4 != var3.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII) {
               return false;
            }

            var4 = true;
         }

         return var4;
      }

      // $VF: Irreducible bytecode was duplicated to produce valid code
      static {
      char[] var20 = null; // PX-FIX
         String[] var5 = new String[4];
         int var3 = 0;
         String var2 = "Å\u008d·\u0007\u008ej\u0010î%¦È";
         int var4 = "Å\u008d·\u0007\u008ej\u0010î%¦È".length();
         char var1 = 3;
         int var8 = -1;

         label52:
         while (true) {
            byte var10000 = 90;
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
                        case 0 -> 64;
                        case 1 -> 36;
                        case 2 -> 27;
                        case 3 -> 103;
                        case 4 -> 31;
                        case 5 -> 45;
                        default -> 99;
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
                        b = new String[4];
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

                     var2 = "¬o£\u000eVªß»\u0005\u0094;³7Æ§Î\u0010Î";
                     var4 = "¬o£\u000eVªß»\u0005\u0094;³7Æ§Î\u0010Î".length();
                     var1 = 3;
                     var8 = -1;
               }

               var10000 = 9;
               var10001 = var2.substring(++var8, var8 + var1);
               var10002 = 0;
            }
         }
      }

      private static String a(int var0, int var1) {
         int var2 = (var0 ^ -10796) & 65535;
         if (b[var2] == null) {
            char[] var3 = a[var2].toCharArray();

            short var4 = switch (var3[0] & 0xFF) {
               case 0 -> 91;
               case 1 -> 170;
               case 2 -> 209;
               case 3 -> 137;
               case 4 -> 225;
               case 5 -> 230;
               case 6 -> 176;
               case 7 -> 55;
               case 8 -> 221;
               case 9 -> 40;
               case 10 -> 105;
               case 11 -> 149;
               case 12 -> 211;
               case 13 -> 13;
               case 14 -> 45;
               case 15 -> 148;
               case 16 -> 139;
               case 17 -> 60;
               case 18 -> 18;
               case 19 -> 93;
               case 20 -> 153;
               case 21 -> 41;
               case 22 -> 47;
               case 23 -> 164;
               case 24 -> 150;
               case 25 -> 112;
               case 26 -> 253;
               case 27 -> 194;
               case 28 -> 119;
               case 29 -> 158;
               case 30 -> 235;
               case 31 -> 161;
               case 32 -> 181;
               case 33 -> 101;
               case 34 -> 58;
               case 35 -> 165;
               case 36 -> 3;
               case 37 -> 64;
               case 38 -> 124;
               case 39 -> 122;
               case 40 -> 218;
               case 41 -> 177;
               case 42 -> 130;
               case 43 -> 92;
               case 44 -> 59;
               case 45 -> 107;
               case 46 -> 98;
               case 47 -> 24;
               case 48 -> 43;
               case 49 -> 110;
               case 50 -> 251;
               case 51 -> 131;
               case 52 -> 77;
               case 53 -> 121;
               case 54 -> 159;
               case 55 -> 20;
               case 56 -> 33;
               case 57 -> 74;
               case 58 -> 115;
               case 59 -> 255;
               case 60 -> 254;
               case 61 -> 200;
               case 62 -> 172;
               case 63 -> 210;
               case 64 -> 66;
               case 65 -> 17;
               case 66 -> 129;
               case 67 -> 171;
               case 68 -> 166;
               case 69 -> 125;
               case 70 -> 162;
               case 71 -> 248;
               case 72 -> 228;
               case 73 -> 44;
               case 74 -> 118;
               case 75 -> 138;
               case 76 -> 106;
               case 77 -> 226;
               case 78 -> 127;
               case 79 -> 75;
               case 80 -> 36;
               case 81 -> 140;
               case 82 -> 32;
               case 83 -> 196;
               case 84 -> 231;
               case 85 -> 99;
               case 86 -> 4;
               case 87 -> 250;
               case 88 -> 116;
               case 89 -> 180;
               case 90 -> 21;
               case 91 -> 237;
               case 92 -> 120;
               case 93 -> 84;
               case 94 -> 227;
               case 95 -> 136;
               case 96 -> 133;
               case 97 -> 23;
               case 98 -> 191;
               case 99 -> 154;
               case 100 -> 9;
               case 101 -> 239;
               case 102 -> 207;
               case 103 -> 80;
               case 104 -> 26;
               case 105 -> 69;
               case 106 -> 83;
               case 107 -> 95;
               case 108 -> 6;
               case 109 -> 167;
               case 110 -> 168;
               case 111 -> 2;
               case 112 -> 183;
               case 113 -> 65;
               case 114 -> 8;
               case 115 -> 35;
               case 116 -> 245;
               case 117 -> 188;
               case 118 -> 14;
               case 119 -> 233;
               case 120 -> 0;
               case 121 -> 79;
               case 122 -> 30;
               case 123 -> 51;
               case 124 -> 111;
               case 125 -> 52;
               case 126 -> 113;
               case 127 -> 103;
               case 128 -> 246;
               case 129 -> 49;
               case 130 -> 204;
               case 131 -> 195;
               case 132 -> 87;
               case 133 -> 169;
               case 134 -> 15;
               case 135 -> 117;
               case 136 -> 192;
               case 137 -> 27;
               case 138 -> 48;
               case 139 -> 22;
               case 140 -> 114;
               case 141 -> 224;
               case 142 -> 72;
               case 143 -> 184;
               case 144 -> 160;
               case 145 -> 234;
               case 146 -> 217;
               case 147 -> 198;
               case 148 -> 56;
               case 149 -> 7;
               case 150 -> 89;
               case 151 -> 63;
               case 152 -> 220;
               case 153 -> 34;
               case 154 -> 214;
               case 155 -> 90;
               case 156 -> 156;
               case 157 -> 128;
               case 158 -> 11;
               case 159 -> 132;
               case 160 -> 201;
               case 161 -> 104;
               case 162 -> 88;
               case 163 -> 141;
               case 164 -> 144;
               case 165 -> 86;
               case 166 -> 46;
               case 167 -> 222;
               case 168 -> 61;
               case 169 -> 53;
               case 170 -> 243;
               case 171 -> 25;
               case 172 -> 76;
               case 173 -> 50;
               case 174 -> 203;
               case 175 -> 31;
               case 176 -> 206;
               case 177 -> 242;
               case 178 -> 82;
               case 179 -> 57;
               case 180 -> 54;
               case 181 -> 252;
               case 182 -> 28;
               case 183 -> 249;
               case 184 -> 232;
               case 185 -> 94;
               case 186 -> 219;
               case 187 -> 71;
               case 188 -> 85;
               case 189 -> 134;
               case 190 -> 38;
               case 191 -> 186;
               case 192 -> 163;
               case 193 -> 96;
               case 194 -> 70;
               case 195 -> 175;
               case 196 -> 5;
               case 197 -> 135;
               case 198 -> 213;
               case 199 -> 16;
               case 200 -> 208;
               case 201 -> 37;
               case 202 -> 155;
               case 203 -> 1;
               case 204 -> 236;
               case 205 -> 247;
               case 206 -> 229;
               case 207 -> 197;
               case 208 -> 202;
               case 209 -> 212;
               case 210 -> 39;
               case 211 -> 97;
               case 212 -> 12;
               case 213 -> 42;
               case 214 -> 147;
               case 215 -> 215;
               case 216 -> 123;
               case 217 -> 199;
               case 218 -> 108;
               case 219 -> 173;
               case 220 -> 190;
               case 221 -> 78;
               case 222 -> 142;
               case 223 -> 68;
               case 224 -> 182;
               case 225 -> 174;
               case 226 -> 238;
               case 227 -> 10;
               case 228 -> 216;
               case 229 -> 193;
               case 230 -> 157;
               case 231 -> 241;
               case 232 -> 126;
               case 233 -> 178;
               case 234 -> 102;
               case 235 -> 100;
               case 236 -> 185;
               case 237 -> 223;
               case 238 -> 143;
               case 239 -> 205;
               case 240 -> 152;
               case 241 -> 146;
               case 242 -> 62;
               case 243 -> 109;
               case 244 -> 187;
               case 245 -> 73;
               case 246 -> 19;
               case 247 -> 29;
               case 248 -> 189;
               case 249 -> 240;
               case 250 -> 179;
               case 251 -> 151;
               case 252 -> 145;
               case 253 -> 81;
               case 254 -> 67;
               default -> 244;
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
         public llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll(net.minecraft.world.phys.Vec3 p0, boolean p1, int mask, kotlin.jvm.internal.DefaultConstructorMarker marker) {
         this(p0, (mask & 2) != 0 ? false : p1);
      }
      public static me.octo.client.IlIIlIIIIllIlIIIllllIIlIIIIIIlIlIIlIllIIIIIIllllllllIlIlIllIIIIIIIIIlIIIlIIlIIlIlIIII.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll a(me.octo.client.IlIIlIIIIllIlIIIllllIIlIIIIIIlIlIIlIllIIIIIIllllllllIlIlIllIIIIIIIIIlIIIlIIlIIlIlIIII.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll p0, net.minecraft.world.phys.Vec3 p1, boolean p2, int mask, java.lang.Object marker) {
         String guard = IlIIllIlIllIlIlllIIIIIllIIlIlllIlIIlllllIlIlIIlIIllIIIIIIlIlllIlIlIllIIlIlIlIlIlIIlII.llllIllIIlllIllIIlllIllIIIIlIlIIIIIllIIIlIlllIIllIIllllllIlIlllIIIllIlIIlIlIIllIIIIll.d();
         if (guard == null) {
            p2 = (mask & 1) != 0;
         } else {
            if ((mask & 1) != 0) {
               p1 = p0.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl;
            }
            if ((mask & 2) != 0) {
               p2 = p0.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII;
            }
         }
         return p0.a(p1, p2);
      }
}

   public static void a(
      me.octo.client.IlIIlIIIIllIlIIIllllIIlIIIIIIlIlIIlIllIIIIIIllllllllIlIlIllIIIIIIIIIlIIIlIIlIIlIlIIII var0,
      java.util.List var1,
      me.octo.client.utils.player.IlIllIIllIIIlllIlIIlIlIIIIIIlIIlIIlllIIIlIllIllllIlIIlIIlllIIIllIllIllIIlIIIlllllIllI.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll var2,
      int var3,
      java.lang.Object var4
   ) {
      if ((var3 & 2) != 0) {
         var2 = null;
      }
      
      var0.a(var1, var2);
   }

   public static final boolean a(
      me.octo.client.IlIIlIIIIllIlIIIllllIIlIIIIIIlIlIIlIllIIIIIIllllllllIlIlIllIIIIIIIIIlIIIlIIlIIlIlIIII var0,
      net.minecraft.world.phys.Vec3 var1
   ) {
      return var0.a(var1);
   }

   static final class IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI extends kotlin.jvm.internal.FunctionReferenceImpl implements kotlin.jvm.functions.Function1 {
      private static String[] a;
      private static String[] b;

      IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI(Object var1) {
         super(1, var1, me.octo.client.IlIIlIIIIllIlIIIllllIIlIIIIIIlIlIIlIllIIIIIIllllllllIlIlIllIIIIIIIIIlIIIlIIlIIlIlIIII.class, "isPathPointValid", "isPathPointValid(Lnet/minecraft/world/phys/Vec3;)Z", 0);
      }

      public final Boolean a(net.minecraft.world.phys.Vec3 var1) {
         kotlin.jvm.internal.Intrinsics.checkNotNullParameter(var1, "p0");
         return me.octo.client.IlIIlIIIIllIlIIIllllIIlIIIIIIlIlIIlIllIIIIIIllllllllIlIlIllIIIIIIIIIlIIIlIIlIIlIlIIII.a((me.octo.client.IlIIlIIIIllIlIIIllllIIlIIIIIIlIlIIlIllIIIIIIllllllllIlIlIllIIIIIIIIIlIIIlIIlIIlIlIIII)this.receiver, var1);
      }

      @Override
      public Object invoke(Object var1) {
         return this.a((net.minecraft.world.phys.Vec3)var1);
      }

      static {
         pxClinit: {
         String[] var5 = new String[3];
         int var3x = 0;
         String var2x = "\u001cFl.é\u0005zpÐ\u0019°\u009ch\u008eóø\u0002W¤2\u009e0<àãÜ;Kø~µpÈ\u0013çKkWd¯¶Éía\u0089G\u0014¾6!\u0004;G'îÐ)/'\r\u0006Zc¬8ð·Ïg%";
         int var4x = "\u001cFl.é\u0005zpÐ\u0019°\u009ch\u008eóø\u0002W¤2\u009e0<àãÜ;Kø~µpÈ\u0013çKkWd¯¶Éía\u0089G\u0014¾6!\u0004;G'îÐ)/'\r\u0006Zc¬8ð·Ïg%"
            .length();
         char var1x = 16;
         int var0 = -1;

         while (true) {
            char[] var10002;
            label38: {
               char[] var10003 = var2x.substring(++var0, var0 + var1x).toCharArray();
               int var10004 = var10003.length;
               int var6x = 0;
               byte var13 = 70;
               var10002 = var10003;
               int var8x = var10004;
               byte var16;
               char[] var10005;
               int var10006;
               if (var10004 <= 1) {
                  var10005 = var10003;
                  var16 = 70;
                  var10006 = var6x;
               } else {
                  var13 = 70;
                  var8x = var10004;
                  if (var10004 <= var6x) {
                     break label38;
                  }

                  var10005 = var10003;
                  var16 = 70;
                  var10006 = var6x;
               }

               while (true) {
                  var10005[var10006] = (char)(var10005[var10006] ^ var16 ^ switch (var6x % 7) {
                     case 0 -> 88;
                     case 1 -> 98;
                     case 2 -> 126;
                     case 3 -> 88;
                     case 4 -> 11;
                     case 5 -> 96;
                     default -> 2;
                  });
                  var6x++;
                  if (var13 == 0) {
                     var10006 = var13;
                     var10005 = var10002;
                     var16 = var13;
                  } else {
                     if (var8x <= var6x) {
                        break;
                     }

                     var10005 = var10002;
                     var16 = var13;
                     var10006 = var6x;
                  }
               }
            }

            String var15 = new String(var10002).intern();
            byte var10x = -1;
            var5[var3x++] = var15;
            if ((var0 += var1x) >= var4x) {
               a = var5;
               b = new String[3];
               break pxClinit;
            }

            var1x = var2x.charAt(var0);
         }
         }
      }

      private static String a(int var0, int var1x) {
         int var2x = (var0 ^ 24741) & 65535;
         if (b[var2x] == null) {
            char[] var3 = a[var2x].toCharArray();

            short var4x = switch (var3[0] & 0xFF) {
               case 0 -> 161;
               case 1 -> 73;
               case 2 -> 50;
               case 3 -> 149;
               case 4 -> 78;
               case 5 -> 181;
               case 6 -> 152;
               case 7 -> 20;
               case 8 -> 192;
               case 9 -> 139;
               case 10 -> 92;
               case 11 -> 127;
               case 12 -> 35;
               case 13 -> 67;
               case 14 -> 197;
               case 15 -> 208;
               case 16 -> 185;
               case 17 -> 251;
               case 18 -> 138;
               case 19 -> 214;
               case 20 -> 90;
               case 21 -> 3;
               case 22 -> 33;
               case 23 -> 17;
               case 24 -> 59;
               case 25 -> 18;
               case 26 -> 169;
               case 27 -> 159;
               case 28 -> 108;
               case 29 -> 249;
               case 30 -> 203;
               case 31 -> 200;
               case 32 -> 135;
               case 33 -> 15;
               case 34 -> 48;
               case 35 -> 25;
               case 36 -> 248;
               case 37 -> 116;
               case 38 -> 23;
               case 39 -> 58;
               case 40 -> 7;
               case 41 -> 66;
               case 42 -> 244;
               case 43 -> 10;
               case 44 -> 89;
               case 45 -> 6;
               case 46 -> 98;
               case 47 -> 103;
               case 48 -> 209;
               case 49 -> 53;
               case 50 -> 114;
               case 51 -> 51;
               case 52 -> 211;
               case 53 -> 105;
               case 54 -> 239;
               case 55 -> 61;
               case 56 -> 119;
               case 57 -> 178;
               case 58 -> 143;
               case 59 -> 28;
               case 60 -> 115;
               case 61 -> 223;
               case 62 -> 111;
               case 63 -> 167;
               case 64 -> 70;
               case 65 -> 82;
               case 66 -> 55;
               case 67 -> 86;
               case 68 -> 2;
               case 69 -> 132;
               case 70 -> 227;
               case 71 -> 155;
               case 72 -> 184;
               case 73 -> 74;
               case 74 -> 11;
               case 75 -> 63;
               case 76 -> 87;
               case 77 -> 233;
               case 78 -> 157;
               case 79 -> 38;
               case 80 -> 162;
               case 81 -> 137;
               case 82 -> 198;
               case 83 -> 177;
               case 84 -> 196;
               case 85 -> 102;
               case 86 -> 106;
               case 87 -> 72;
               case 88 -> 142;
               case 89 -> 230;
               case 90 -> 54;
               case 91 -> 182;
               case 92 -> 153;
               case 93 -> 109;
               case 94 -> 160;
               case 95 -> 146;
               case 96 -> 189;
               case 97 -> 97;
               case 98 -> 175;
               case 99 -> 99;
               case 100 -> 193;
               case 101 -> 171;
               case 102 -> 40;
               case 103 -> 176;
               case 104 -> 8;
               case 105 -> 215;
               case 106 -> 41;
               case 107 -> 37;
               case 108 -> 12;
               case 109 -> 234;
               case 110 -> 243;
               case 111 -> 13;
               case 112 -> 43;
               case 113 -> 129;
               case 114 -> 93;
               case 115 -> 47;
               case 116 -> 57;
               case 117 -> 122;
               case 118 -> 236;
               case 119 -> 170;
               case 120 -> 144;
               case 121 -> 231;
               case 122 -> 64;
               case 123 -> 107;
               case 124 -> 88;
               case 125 -> 205;
               case 126 -> 4;
               case 127 -> 21;
               case 128 -> 252;
               case 129 -> 190;
               case 130 -> 247;
               case 131 -> 240;
               case 132 -> 151;
               case 133 -> 225;
               case 134 -> 36;
               case 135 -> 134;
               case 136 -> 173;
               case 137 -> 5;
               case 138 -> 133;
               case 139 -> 22;
               case 140 -> 77;
               case 141 -> 84;
               case 142 -> 76;
               case 143 -> 221;
               case 144 -> 145;
               case 145 -> 1;
               case 146 -> 16;
               case 147 -> 26;
               case 148 -> 31;
               case 149 -> 131;
               case 150 -> 241;
               case 151 -> 242;
               case 152 -> 180;
               case 153 -> 168;
               case 154 -> 191;
               case 155 -> 45;
               case 156 -> 136;
               case 157 -> 216;
               case 158 -> 204;
               case 159 -> 218;
               case 160 -> 83;
               case 161 -> 75;
               case 162 -> 130;
               case 163 -> 237;
               case 164 -> 110;
               case 165 -> 140;
               case 166 -> 245;
               case 167 -> 117;
               case 168 -> 56;
               case 169 -> 100;
               case 170 -> 42;
               case 171 -> 79;
               case 172 -> 19;
               case 173 -> 158;
               case 174 -> 95;
               case 175 -> 224;
               case 176 -> 165;
               case 177 -> 104;
               case 178 -> 238;
               case 179 -> 81;
               case 180 -> 34;
               case 181 -> 141;
               case 182 -> 52;
               case 183 -> 49;
               case 184 -> 29;
               case 185 -> 46;
               case 186 -> 217;
               case 187 -> 186;
               case 188 -> 94;
               case 189 -> 39;
               case 190 -> 60;
               case 191 -> 163;
               case 192 -> 126;
               case 193 -> 235;
               case 194 -> 202;
               case 195 -> 156;
               case 196 -> 62;
               case 197 -> 125;
               case 198 -> 226;
               case 199 -> 219;
               case 200 -> 96;
               case 201 -> 118;
               case 202 -> 255;
               case 203 -> 166;
               case 204 -> 80;
               case 205 -> 220;
               case 206 -> 113;
               case 207 -> 69;
               case 208 -> 44;
               case 209 -> 27;
               case 210 -> 91;
               case 211 -> 250;
               case 212 -> 123;
               case 213 -> 148;
               case 214 -> 201;
               case 215 -> 183;
               case 216 -> 154;
               case 217 -> 229;
               case 218 -> 179;
               case 219 -> 71;
               case 220 -> 101;
               case 221 -> 195;
               case 222 -> 194;
               case 223 -> 207;
               case 224 -> 120;
               case 225 -> 232;
               case 226 -> 68;
               case 227 -> 253;
               case 228 -> 9;
               case 229 -> 147;
               case 230 -> 14;
               case 231 -> 206;
               case 232 -> 85;
               case 233 -> 210;
               case 234 -> 212;
               case 235 -> 121;
               case 236 -> 199;
               case 237 -> 222;
               case 238 -> 228;
               case 239 -> 188;
               case 240 -> 164;
               case 241 -> 124;
               case 242 -> 112;
               case 243 -> 0;
               case 244 -> 254;
               case 245 -> 24;
               case 246 -> 187;
               case 247 -> 32;
               case 248 -> 174;
               case 249 -> 65;
               case 250 -> 213;
               case 251 -> 128;
               case 252 -> 150;
               case 253 -> 30;
               case 254 -> 246;
               default -> 172;
            };
            int var5 = (var1x & 0xFF) - var4x;
            if (var5 < 0) {
               var5 += 256;
            }

            int var6x = ((var1x & 65535) >>> 8) - var4x;
            if (var6x < 0) {
               var6x += 256;
            }

            for (int var7x = 0; var7x < var3.length; var7x++) {
               int var8x = var7x % 2;
               char var10002 = var3[var7x];
               if (var8x == 0) {
                  var3[var7x] = (char)(var10002 ^ var5);
                  var5 = ((var5 >>> 3 | var5 << 5) ^ var3[var7x]) & 0xFF;
               } else {
                  var3[var7x] = (char)(var10002 ^ var6x);
                  var6x = ((var6x >>> 3 | var6x << 5) ^ var3[var7x]) & 0xFF;
               }
            }

            b[var2x] = new String(var3).intern();
         }

         return b[var2x];
      }
   }
}
