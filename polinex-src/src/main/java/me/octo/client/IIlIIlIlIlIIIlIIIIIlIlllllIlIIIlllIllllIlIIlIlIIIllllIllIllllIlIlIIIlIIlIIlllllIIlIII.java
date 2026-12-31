package me.octo.client;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import kotlin.ranges.RangesKt;
import me.octo.client.utils.player.lllllIllIlIIllIIlIllllIlIIlIlllllIlIllllIIIlIllIlllllllllIllIIlllIIIIIlIllIIllllIlllI;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.player.RemotePlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Position;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class IIlIIlIlIlIIIlIIIIIlIlllllIlIIIlllIllllIlIIlIlIIIllllIllIllllIlIlIIIlIIlIIlllllIIlIII
   extends IIIlIIlIIlIIlllllIIIIlllIllllllllIIIIlllIIlIIIllIlIIIIIlllIllIIllIlIlIlIIlIIIlIllIlll {
   @NotNull
   public static IIlIIlIlIlIIIlIIIIIlIlllllIlIIIlllIllllIlIIlIlIIIllllIllIllllIlIlIIIlIIlIIlllllIIlIII.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll IIlIIIIlllIlIIIlllllllIIIIllIllIIlIIllIlIlllIlIlllIIlllIlIllIllIIIIIIIlllIlIlllllIIII;
   @NotNull
   private IIlIIlIlIlIIIlIIIIIlIlllllIlIIIlllIllllIlIIlIlIIIllllIllIllllIlIlIIIlIIlIIlllllIIlIII.IIIIIIIIlIIIIIlIlllIllllIllllIlIlllIIllIIlllIIIlIIIlllIlIlIlIIlllIIlllIIIIIlIIIlIIllI lIllIIllIIllIIIlIlIlIIlllllllIllIIllIlIlIIlIlIIlIIlllIIlIlIIlIllIlIllIllIIllIlllIIlII = IIlIIlIlIlIIIlIIIIIlIlllllIlIIIlllIllllIlIIlIlIIIllllIllIllllIlIlIIIlIIlIIlllllIIlIII.IIIIIIIIlIIIIIlIlllIllllIllllIlIlllIIllIIlllIIIlIIIlllIlIlIlIIlllIIlllIIIIIlIIIlIIllI.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl;
   private boolean lIlIllIIlIlIIIIlIIIllIIIIIIlIIlIIlIlIIllIIllllllIlIIIIIlllllIlIlIIIllIlIlIIlllllIllII;
   private int lIIIlIlIlIllllIllIIIIIlIlIllIIIIlIlIllllIIllllIIIlIllllIllIlIlIlllIllIlIIlIIIlIIIIlIl = 6;
   private boolean IIIIlllIIlIIIIIlIIlIlIllIlIIIIlIllIllIlIlIIIlIIIIIIllIIIIllIllllllllIlllllIIllllIlIll;
   @NotNull
   private List<? extends Vec3> lIlllIllllllIlIIlIllIlIllIlIIlIIlIlllIlIIllIlIIIIIlIlIIIIllllIIIIllIllIllIllIlIIIIIII = CollectionsKt.emptyList();
   @NotNull
   private List<? extends BlockPos> llIIIllllIIIIIIIllIIIlIIlIIIIllIllIlIIllIIIIllllIlIlIllIlIlIllIlIlIIIlllllIIlIIIIIIIl = CollectionsKt.emptyList();
   @NotNull
   private final ArrayList<BlockPos> llIlIIlIIIlIllIIlIIIIIllIIlllIIlIllIlllIIIllIlIlIlllIIlllIlIIIIIIIIIIIIlIlllllIlllIlI = new ArrayList<>();
   @NotNull
   private Vec3 IIIllIlIlIlIlIIIlIIIllllIlIlIIIIIIllIIIlllllIIlIlIIIlIlIlIlIlIlllllIllllllIlIlIIlIIll = new Vec3(0.0, 0.0, 0.0);
   private boolean IllIlIlIllIlllllIIIIIIIlIllIIllllIIIlIlllllIlIlIIIIlllIIllIIlIllllIlllIIIlIIIIIIlIIIl;
   @NotNull
   private Vec3 lllllIIIlIIllIIlIllIIIIlIIlIIllIlIlIIlIlIIlIllIIlIIlIIlIIlIlIllIllIIIlllIIlIlllIlIIlI;
   @Nullable
   private IIIlIIlIIlIIlllllIIIIlllIllllllllIIIIlllIIlIIIllIlIIIIIlllIllIIllIlIlIlIIlIIIlIllIlll.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI IIlllIllIIIIIIlIlIIIllIIlIlIllIIIIIIIIIIIIllIIIlIlllIIllIIllIIIllllIlIIllIlIIlIIIlIll;
   private double lIIIlIIllllIIIlIlIIllIlIIIllllIllllIlllIIIlIIIIIlIllllllllIIlIIIIllIIIIlIIIIllllllIlI;
   @NotNull
   private final HashMap<BlockPos, Long> IIIIIlIllIIIlIllIIIIIIlIlIlllIllIlIlIllIlIlIIlIlIIlIlIIllIIIlIlIlIIIlllIIIIllIlIIlIll;
   @Nullable
   private BlockPos llllIllIllllIIIlIIIlIIIIIIlIIIIIIlllIIllIllIIlIlIIllIlIIlIIlIlllllIllIIlIIllIlIllllII;
   @Nullable
   private Vec3 IlllIllllllIIIlIlIlllIlIIlIIIIlIlIIIllllIlllIlIlllIlllIllIIIIlIIllIIIIlIllIIlllllllII;
   private boolean IlIIlIlIllIlIlIIlIIIlllIlIIIlIlIllllIllIIlIIIlIIlllIIIIlllIIlllIllIIlIIlIlIIllIlIllII;
   private long IIllllIIIlllIIIIIIIIIIlllIlIIlllIllIlIIlIlIlIIllllIlIlllIlIlIllIlIlllIlIIlIIIlIllIlIl;
   @NotNull
   private final me.octo.client.utils.lIIllIIIlllIIIlIIIIllllllIIlllIIllllIIIllllllllIIlIIIlllIllllIlllIllIIIIIIllIIIlllIlI IllllIllIlIIIllIlIIlIIllllIllIIllllIIIllIllIIllllIIllIlIlllllIlIlIIIIIllllIIlIlIIllIl;
   @Nullable
   private ArrayList<Vec3> IIllIIIIIIllIlIlIIllIlIlIllIIIIlllIllllllIlllllIIlIIIlllIlIIIllIIIlIIIlllIllIIlIllllI;
   private int lIIlIIIIlIlIIIIlllIlllllllIIllllllIIlIlIlIIlIIllllIIlIllIIlIlIlIIIlIIIlllIIIlIIlIIIll;
   @Nullable
   private List<? extends Vec3> IIIlIIIlIllIIIllIllIIlIlIlIIllIIllIIIlIIIlIIlllIIIlllIIIIIIIlIlIlIlIIlIlIIlllIIIllIll;
   @NotNull
   private Vec3 IlIllllIlIIIIlIIIIIIllIlIllIlIlIIllIlIIlllIIllllllIIIIlIlIlIIlIIlIlIlIlIlIIIIIlllIIlI;
   @Nullable
   private volatile HashMap<BlockPos, ArrayList<Vec3>> IIIlIIIlIlllIIllIlIllllIIlIllIllIIIIIIllIlllIlIllllIIllllIIIIlIllIlIlllIIlIlIIllIIIlI;
   @NotNull
   private final AtomicBoolean lIllIIIllllllIIIIllIIlIllIlllllIIIIlIIlIIIlllIIIIlIIllIlIllllIlIIIlIIlllllllllllIIllI;
   private boolean IllllllIlIIlIIIlIIlIllIllllIIlIlllllIlIIIllIIIIIIllIllIIllllllllIllIllIIlIIIIIIIlIlIl;
   private long lIIIllIIIIlllllllllllllllllllIIlIIIIIlIIllIIlIIlIllIIllllIIIIlllIlIlIlllllIIIIlIlIIIl;
   @NotNull
   private static List<Class<RemotePlayer>> lIIIIIIIlllIlllIlIIlIIlIlIllIIIIIIllllIlIlllIIIlIlIIIlIlllllllllIIIlIlllIIIIIllllllIl;
   private static String[] c;
   private static String[] d;

   public IIlIIlIlIlIIIlIIIIIlIlllllIlIIIlllIllllIlIIlIlIIIllllIllIllllIlIlIIIlIIlIIlllllIIlIII() {
      super(false, 1, null);
      Vec3 var10001 = Vec3.ZERO;
      short var10003 = 23048;
      short var10004 = 27394;
      Intrinsics.checkNotNullExpressionValue(Vec3.ZERO, "ZERO");
      this.lllllIIIlIIllIIlIllIIIIlIIlIIllIlIlIIlIlIIlIllIIlIIlIIlIIlIlIllIllIIIlllIIlIlllIlIIlI = var10001;
      this.lIIIlIIllllIIIlIlIIllIlIIIllllIllllIlllIIIlIIIIIlIllllllllIIlIIIIllIIIIlIIIIllllllIlI = 4.3;
      this.IIIIIlIllIIIlIllIIIIIIlIlIlllIllIlIlIllIlIlIIlIlIIlIlIIllIIIlIlIlIIIlllIIIIllIlIIlIll = new HashMap<>();
      this.IllllIllIlIIIllIlIIlIIllllIllIIllllIIIllIllIIllllIIllIlIlllllIlIlIIIIIllllIIlIlIIllIl = new me.octo.client.utils.lIIllIIIlllIIIlIIIIllllllIIlllIIllllIIIllllllllIIlIIIlllIllllIlllIllIIIIIIllIIIlllIlI();
      var10001 = Vec3.ZERO;
      var10003 = 23051;
      var10004 = 12122;
      Intrinsics.checkNotNullExpressionValue(Vec3.ZERO, "ZERO");
      this.IlIllllIlIIIIlIIIIIIllIlIllIlIlIIllIlIIlllIIllllllIIIIlIlIlIIlIIlIlIlIlIlIIIIIlllIIlI = var10001;
      this.lIllIIIllllllIIIIllIIlIllIlllllIIIIlIIlIIIlllIIIIlIIllIlIllllIlIIIlIIlllllllllllIIllI = new AtomicBoolean(false);
      this.IllllllIlIIlIIIlIIlIllIllllIIlIlllllIlIIIllIIIIIIllIllIIllllllllIllIllIIlIIIIIIIlIlIl = true;
   }

   @NotNull
   public final IIlIIlIlIlIIIlIIIIIlIlllllIlIIIlllIllllIlIIlIlIIIllllIllIllllIlIlIIIlIIlIIlllllIIlIII.IIIIIIIIlIIIIIlIlllIllllIllllIlIlllIIllIIlllIIIlIIIlllIlIlIlIIlllIIlllIIIIIlIIIlIIllI V() {
      return this.lIllIIllIIllIIIlIlIlIIlllllllIllIIllIlIlIIlIlIIlIIlllIIlIlIIlIllIlIllIllIIllIlllIIlII;
   }

   public final void a(
      @NotNull IIlIIlIlIlIIIlIIIIIlIlllllIlIIIlllIllllIlIIlIlIIIllllIllIllllIlIlIIIlIIlIIlllllIIlIII.IIIIIIIIlIIIIIlIlllIllllIllllIlIlllIIllIIlllIIIlIIIlllIlIlIlIIlllIIlllIIIIIlIIIlIIllI var1
   ) {
      short var10001 = 23053;
      short var10002 = 28551;
      Intrinsics.checkNotNullParameter(var1, "<set-?>");
      this.lIllIIllIIllIIIlIlIlIIlllllllIllIIllIlIlIIlIlIIlIIlllIIlIlIIlIllIlIllIllIIllIlllIIlII = var1;
   }

   public final boolean W() {
      return this.lIlIllIIlIlIIIIlIIIllIIIIIIlIIlIIlIlIIllIIllllllIlIIIIIlllllIlIlIIIllIlIlIIlllllIllII;
   }

   public final void k(boolean var1) {
      this.lIlIllIIlIlIIIIlIIIllIIIIIIlIIlIIlIlIIllIIllllllIlIIIIIlllllIlIlIIIllIlIlIIlllllIllII = var1;
   }

   public final int X() {
      return this.lIIIlIlIlIllllIllIIIIIlIlIllIIIIlIlIllllIIllllIIIlIllllIllIlIlIlllIllIlIIlIIIlIIIIlIl;
   }

   public final void a(int var1) {
      this.lIIIlIlIlIllllIllIIIIIlIlIllIIIIlIlIllllIIllllIIIlIllllIllIlIlIlllIllIlIIlIIIlIIIIlIl = var1;
   }

   public final boolean Y() {
      return this.IIIIlllIIlIIIIIlIIlIlIllIlIIIIlIllIllIlIlIIIlIIIIIIllIIIIllIllllllllIlllllIIllllIlIll;
   }

   public final void l(boolean var1) {
      this.IIIIlllIIlIIIIIlIIlIlIllIlIIIIlIllIllIlIlIIIlIIIIIIllIIIIllIllllllllIlllllIIllllIlIll = var1;
   }

   @NotNull
   @Override
   protected List<Vec3> v() {
      return ((List<Vec3>)(Object)(this.lIlllIllllllIlIIlIllIlIllIlIIlIIlIlllIlIIllIlIIIIIlIlIIIIllllIIIIllIllIllIllIlIIIIIII));
   }

   @Override
   protected boolean w() {
      String var1 = IlIIllIlIllIlIlllIIIIIllIIlIlllIlIIlllllIlIlIIlIIllIIIIIIlIlllIlIlIllIIlIlIlIlIlIIlII.llllIllIIlllIllIIlllIllIIIIlIlIIIIIllIIIlIlllIIllIIllllllIlIlllIIIllIlIIlIlIIllIIIIll.d();
      boolean var10000 = this.b();
      if (var1 != null) {
         if (!var10000) {
            return false;
         }

         var10000 = this.IIIIlllIIlIIIIIlIIlIlIllIlIIIIlIllIllIlIlIIIlIIIIIIllIIIIllIllllllllIlllllIIllllIlIll;
      }

      return var1 == null ? var10000 : !var10000;
   }

   @Nullable
   @Override
   public IIIlIIlIIlIIlllllIIIIlllIllllllllIIIIlllIIlIIIllIlIIIIIlllIllIIllIlIlIlIIlIIIlIllIlll.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI g(
      @NotNull Vec3 var1
   ) {
      Intrinsics.checkNotNullParameter(var1, "destination");
      Vec3 eye = var1.add(0.0, 0.3500000000000001, 0.0);
      Intrinsics.checkNotNullExpressionValue(eye, "add(...)");
      List<IIIlIIlIIlIIlllllIIIIlllIllllllllIIIIlllIIlIIIllIlIIIIIlllIllIIllIlIlIlIIlIIIlIllIlll.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI> source = this.Z();
      String guard = IlIIllIlIllIlIlllIIIIIllIIlIlllIlIIlllllIlIlIIlIIllIIIIIIlIlllIlIlIllIIlIlIlIlIlIIlII.llllIllIIlllIllIIlllIllIIIIlIlIIIIIllIIIlIlllIIllIIllllllIlIlllIIIllIlIIlIlIIllIIIIll.d();
      ArrayList<IIIlIIlIIlIIlllllIIIIlllIllllllllIIIIlllIIlIIIllIlIIIIIlllIllIIllIlIlIlIIlIIIlIllIlll.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI> visible = new ArrayList<>();
      for (IIIlIIlIIlIIlllllIIIIlllIllllllllIIIIlllIIlIIIllIlIIIIIlllIllIIllIlIlIlIIlIIIlIllIlll.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI target : source) {
         var hit = me.octo.client.utils.llIIlIllllIllllIlIIIlllIllllIlllIlIllIIIIlIlIlllIIIllIIlllIIllllIlllIIIllIlIIIIIIIlll.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.a(target.c(), 4.5, lIIIIIIIlllIlllIlIIlIIlIlIllIIIIIIllllIlIlllIIIlIlIIIlIlllllllllIIIlIlllIIIIIllllllIl, eye);
         if ((guard == null || hit.b() == me.octo.client.utils.llIIlIllllIllllIlIIIlllIllllIlllIlIllIIIIlIlIlllIIIllIIlllIIllllIlllIIIllIlIIIIIIIlll.IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII)
            && Intrinsics.areEqual(hit.c(), target.a())) {
            visible.add(target);
            if (guard == null) {
               break;
            }
         }
      }

      ArrayList<IIIlIIlIIlIIlllllIIIIlllIllllllllIIIIlllIIlIIIllIlIIIIIlllIllIIllIlIlIlIIlIIIlIllIlll.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI> filtered = new ArrayList<>();
      List<IIIlIIlIIlIIlllllIIIIlllIllllllllIIIIlllIIlIIIllIlIIIIIlllIllIIllIlIlIlIIlIIIlIllIlll.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI> candidates = filtered;
      for (IIIlIIlIIlIIlllllIIIIlllIllllllllIIIIlllIIlIIIllIlIIIIIlllIllIIllIlIlIlIIlIIIlIllIlll.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI target : visible) {
         boolean valid = this.c(target.a(), eye);
         if (guard == null) {
            candidates = visible;
            break;
         }
         if (valid) {
            filtered.add(target);
         }
      }

      // At offsets 311-370 a null guard leaves the collection in slot 7.
      Object first = filtered;
      Iterator<IIIlIIlIIlIIlllllIIIIlllIllllllllIIIIlllIIlIIIllIlIIIIIlllIllIIllIlIlIlIIlIIIlIllIlll.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI> it = candidates.iterator();
      boolean more = it.hasNext();
      if (guard != null) {
         if (!more) {
            return null;
         }
         first = it.next();
         more = it.hasNext();
      }
      IIIlIIlIIlIIlllllIIIIlllIllllllllIIIIlllIIlIIIllIlIIIIIlllIllIIllIlIlIlIIlIIIlIllIlll.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI best = (IIIlIIlIIlIIlllllIIIIlllIllllllllIIIIlllIIlIIIllIlIIIIIlllIllIIllIlIlIlIIlIIIlIllIlll.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI)first;
      if (!more) {
         return best;
      }
      double bestScore = this.b(best);
      do {
         IIIlIIlIIlIIlllllIIIIlllIllllllllIIIIlllIIlIIIllIlIIIIIlllIllIIllIlIlIlIIlIIIlIllIlll.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI target = it.next();
         double score = this.b(target);
         if (Double.compare(bestScore, score) > 0) {
            best = target;
            bestScore = score;
         }
      } while (it.hasNext());
      return best;
   }

   @Override
   public int h(@NotNull Vec3 var1) {
      Object var14 = null; // PX-FIX
      String var2;
      Iterable var3;
      byte var11;
      String var10000 = IlIIllIlIllIlIlllIIIIIllIIlIlllIlIIlllllIlIlIIlIIllIIIIIIlIlllIlIlIllIIlIlIlIlIlIIlII.llllIllIIlllIllIIlllIllIIIIlIlIIIIIllIIIlIlllIIllIIllllllIlIlllIIIllIlIIlIlIIllIIIIll.d();
      short var10002 = 23061;
      short var10003 = 18776;
      Intrinsics.checkNotNullParameter(var1, "eyePos");
      var3 = this.Z();
      boolean var4 = false;
      var2 = var10000;
      var11 = ((byte)((var3 instanceof Collection) ? 1 : 0));
      label62:
      if (var2 != null) {
         if (var11 != 0) {
            var11 = (byte)(((Collection)var3).isEmpty() ? 1 : 0);
            if (var2 == null) {
               break label62;
            }

            if (var11 != 0) {
               return 0;
            }
         }

         var11 = 0;
      }

      int var5 = var11;

      for (Object var7 : var3) {
         IIIlIIlIIlIIlllllIIIIlllIllllllllIIIIlllIIlIIIllIlIIIIIlllIllIIllIlIlIlIIlIIIlIllIlll.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI var8 = (IIIlIIlIIlIIlllllIIIIlllIllllllllIIIIlllIIlIIIllIlIIIIIlllIllIIllIlIlIlIIlIIIlIllIlll.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI)var7;
         if (var2 == null) {
            return 0;
         }

         label49: {
            label67: {
               boolean var9 = false;
               me.octo.client.utils.llIIlIllllIllllIlIIIlllIllllIlllIlIllIIIIlIlIlllIIIllIIlllIIllllIlllIIIllIlIIIIIIIlll.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI var10 = me.octo.client.utils.llIIlIllllIllllIlIIIlllIllllIlllIlIllIIIIlIlIlllIIIllIIlllIIllllIlllIIIllIlIIIIIIIlll.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl
                  .a(var8.c(), 4.4, lIIIIIIIlllIlllIlIIlIIlIlIllIIIIIIllllIlIlllIIIlIlIIIlIlllllllllIIIlIlllIIIIIllllllIl, var1);
               me.octo.client.utils.llIIlIllllIllllIlIIIlllIllllIlllIlIllIIIIlIlIlllIIIllIIlllIIllllIlllIIIllIlIIIIIIIlll.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI var13 = var10;
               if (var2 != null) {
                  if (var10.b()
                     != me.octo.client.utils.llIIlIllllIllllIlIIIlllIllllIlllIlIllIIIIlIlIlllIIIllIIlllIIllllIlllIIIllIlIIIIIIIlll.IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII
                     )
                   {
                     break label67;
                  }

                  var13 = var10;
               }

               var14 = Intrinsics.areEqual(var13.c(), var8.a());
               if (var2 == null) {
                  break label49;
               }

               if (((Boolean)(var14))) {
                  var14 = true;
                  break label49;
               }
            }

            var14 = false;
         }

         if (((Boolean)(var14))) {
            var5++;
            if (var2 != null) {
               if (var5 >= 0) {
                  continue;
               }

               CollectionsKt.throwCountOverflow();
            }

            if (var2 == null) {
               break;
            }
         }
      }

      return var5;
   }

   private final double b(
      IIIlIIlIIlIIlllllIIIIlllIllllllllIIIIlllIIlIIIllIlIIIIIlllIllIIllIlIlIlIIlIIIlIllIlll.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI var1
   ) {
      String var10000 = IlIIllIlIllIlIlllIIIIIllIIlIlllIlIIlllllIlIlIIlIIllIIIIIIlIlllIlIlIllIIlIlIlIlIlIIlII.llllIllIIlllIllIIlllIllIIIIlIlIIIIIllIIIlIlllIIllIIllllllIlIlllIIIllIlIIlIlIIllIIIIll.d();
      double var3 = me.octo.client.utils.IlIIIllIllIIIIIIIIllIIIIIlIlIIIlIllIlllIlIlIlIIIllIlIIIlIIlIlIllIllIIlllIlllIllllIlIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl
         .b(var1.c(), true);
      var3 += me.octo.client.utils.player.lIlIIIlIlIllllllIllllIIIIllIlllIIllIlllIlIIllIlllllllIllIIIIlIIIIIIIIllllIIIlllIlIlII.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI
            .d(var1.c())
         * 0.2;
      String var2 = var10000;
      double var7 = var3 + this.l(var1.c());
      if (var2 != null) {
         var3 = var7;
         if (me.octo.client.utils.IIlIIIIlIIIIlllllIlIIlIIllIIlIIllllIlllIlIIlIIlIllIIIIlIlIllIlIIlIlIlIIlIIIIlllIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl
               .k(var1.b())
            && this.lIlIllIIlIlIIIIlIIIllIIIIIIlIIlIIlIlIIllIIllllllIlIIIIIlllllIlIlIIIllIlIlIIlllllIllII) {
            var3 -= 100.0;
         }

         var7 = var3;
      }

      return var7;
   }

   @Override
   public void u() {
      String guard = IlIIllIlIllIlIlllIIIIIllIIlIlllIlIIlllllIlIlIIlIIllIIIIIIlIlllIlIlIllIIlIlIlIlIlIIlII.llllIllIIlllIllIIlllIllIIIIlIlIIIIIllIIIlIlllIIllIIllllllIlIlllIIIllIlIIlIlIIllIIIIll.d();
      if (me.octo.client.utils.lIIllIlIIllIIIlIIlIIlIIllIIllIIIllIIIlIlIIlIlIlIlIlIllIllIlIIlIIIllIlIIIlIIlIIlIIIlII.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.j()) {
         if (guard != null) {
            this.i(false);
         }
         return;
      }
      if (guard != null && this.m()) {
         return;
      }
      Vec3 feet = me.octo.client.utils.player.IllIIlIIIIlIIIlIlIlllllIIIIlllllIlIllIllIIllIIlllIllllIIIlIIIllIIlIIIIllIlIlIIIlllIll.w();
      var target = this.k();
      if (guard != null && target == null) {
         Vec3 home = me.octo.client.utils.lIllIIlIlIlIlllllIlIIIIlIIlllllllIlllIllIIIlllIIlIIlIllllllllIlIlIlllIlIIIIllIlIIIllI.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.d(this.h());
         if (me.octo.client.utils.IlIIIllIllIIIIIIIIllIIIIIlIlIIIlIllIlllIlIlIlIIIllIlIIIlIIlIlIllIllIIlllIlllIllllIlIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.a(home, false) > 1.0 &&
            me.octo.client.utils.lIllIIlIlIlIlllllIlIIIIlIIlllllllIlllIllIIIlllIIlIIlIllllllllIlIlIlllIlIIIIllIlIIIllI.a(me.octo.client.utils.lIllIIlIlIlIlllllIlIIIIlIIlllllllIlllIllIIIlllIIlIIlIllllllllIlIlIlllIlIIIIllIlIIIllI.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI, me.octo.client.utils.player.IllIIlIIIIlIIIlIlIlllllIIIIlllllIlIllIllIIllIIlllIllllIIIlIIIllIIlIIIIllIlIlIIIlllIll.w(), home, null, 0, false, 0.0, true, false, 0.0, 444, null)) {
            me.octo.client.utils.player.llIIlllIIllIlllllllIllIlIIIIllllllIlIlIIllllllIllllIIIIlIIIlllllIlllIlIIlIlIllIIIlIIl.a(me.octo.client.utils.player.llIIlllIIllIlllllllIllIlIIIIllllllIlIlIIllllllIllllIIIIlIIIlllllIlllIlIIlIlIllIIIlIIl.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI, feet, home, false, 0.0, 12, null);
         } else {
            this.i(false);
         }
         me.octo.client.utils.player.llIIlllIIllIlllllllIllIlIIIIllllllIlIlIIllllllIllllIIIIlIIIlllllIlllIlIIlIlIllIIIlIIl.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.a("sneak", me.octo.client.utils.player.IllIIlIIIIlIIIlIlIlllllIIIIlllllIlIllIllIIllIIlllIllllIIIlIIIllIIlIIIIllIlIlIIIlllIll.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.P() && Math.abs(feet.y - (this.h().getY() + 0.5)) < 1.0);
         this.llllIllIllllIIIlIIIlIIIIIIlIIIIIIlllIIllIllIIlIlIIllIlIIlIIlIlllllIllIIlIIllIlIllllII = null;
         this.IlllIllllllIIIlIlIlllIlIIlIIIIlIlIIIllllIlllIlIlllIlllIllIIIIlIIllIIIIlIllIIlllllllII = null;
         return;
      }

      BlockPos pos = target.a();
      if (guard == null) {
         this.IlllIllllllIIIlIlIlllIlIIlIIIIlIlIIIllllIlllIlIlllIlllIllIIIIlIIllIIIIlIllIIlllllllII = null;
         return;
      }
      if (this.d(pos)) {
         this.a((IIIlIIlIIlIIlllllIIIIlllIllllllllIIIIlllIIlIIIllIlIIIIIlllIllIIllIlIlIlIIlIIIlIllIlll.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI)null);
         this.llllIllIllllIIIlIIIlIIIIIIlIIIIIIlllIIllIllIIlIlIIllIlIIlIIlIlllllIllIIlIIllIlIllllII = null;
         this.IlllIllllllIIIlIlIlllIlIIlIIIIlIlIIIllllIlllIlIlllIlllIllIIIIlIIllIIIIlIllIIlllllllII = null;
         return;
      }

      long now = System.currentTimeMillis();
      if (!Intrinsics.areEqual(this.llllIllIllllIIIlIIIlIIIIIIlIIIIIIlllIIllIllIIlIlIIllIlIIlIIlIlllllIllIIlIIllIlIllllII, pos)) {
         this.llllIllIllllIIIlIIIlIIIIIIlIIIIIIlllIIllIllIIlIlIIllIlIIlIIlIlllllIllIIlIIllIlIllllII = pos;
         this.IIllllIIIlllIIIIIIIIIIlllIlIIlllIllIlIIlIlIlIIllllIlIlllIlIlIllIlIlllIlIIlIIIlIllIlIl = now;
         this.IlllIllllllIIIlIlIlllIlIIlIIIIlIlIIIllllIlllIlIlllIlllIllIIIIlIIllIIIIlIllIIlllllllII = null;
         this.IlIIlIlIllIlIlIIlIIIlllIlIIIlIlIllllIllIIlIIIlIIlllIIIIlllIIlllIllIIlIIlIlIIllIlIllII = false;
         this.IllllIllIlIIIllIlIIlIIllllIllIIllllIIIllIllIIllllIIllIlIlllllIlIlIIIIIllllIIlIlIIllIl.f();
      } else if (now - this.IIllllIIIlllIIIIIIIIIIlllIlIIlllIllIlIIlIlIlIIllllIlIlllIlIlIllIlIlllIlIIlIIIlIllIlIl > 7500L) {
         this.IIIIIlIllIIIlIllIIIIIIlIlIlllIllIlIlIllIlIlIIlIlIIlIlIIllIIIlIlIlIIIlllIIIIllIlIIlIll.put(pos, now + 30000L);
         me.octo.client.utils.player.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.c("§cBlacklisted block at " + pos + " (timeout)");
         this.a((IIIlIIlIIlIIlllllIIIIlllIllllllllIIIIlllIIlIIIllIlIIIIIlllIllIIllIlIlIlIIlIIIlIllIlll.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI)null);
         this.llllIllIllllIIIlIIIlIIIIIIlIIIIIIlllIIllIllIIlIlIIllIlIIlIIlIlllllIllIIlIIllIlIllllII = null;
         this.IlllIllllllIIIlIlIlllIlIIlIIIIlIlIIIllllIlllIlIlllIlllIllIIIIlIIllIIIIlIllIIlllllllII = null;
         return;
      }

      Vec3 eye = me.octo.client.utils.player.IllIIlIIIIlIIIlIlIlllllIIIIlllllIlIllIllIIllIIlllIllllIIIlIIIllIIlIIIIllIlIlIIIlllIll.u();
      Vec3 prior = this.l();
      if (prior != null && !a(eye, pos, prior)) {
         prior = null;
      }
      if (this.l() != null && prior == null) {
         this.a((Vec3)null);
      }
      Vec3 point = this.IlllIllllllIIIlIlIlllIlIIlIIIIlIlIIIllllIlllIlIlllIlllIllIIIIlIIllIIIIlIllIIlllllllII;
      if (point == null || !a(eye, pos, point)) {
         point = target.d();
         if (point == null || !a(eye, pos, point)) {
            point = IIIlIIlIIlIIlllllIIIIlllIllllllllIIIIlllIIlIIIllIlIIIIIlllIllIIllIlIlIlIIlIIIlIllIlll.a(this, pos, null, null, false, 14, null);
         }
         var current = this.k();
         if (current != null) {
            current.a(point);
         }
      }
      this.IlllIllllllIIIlIlIlllIlIIlIIIIlIlIIIllllIlllIlIlllIlllIllIIIIlIIllIIIIlIllIIlllllllII = point;
      if (prior != null) {
         IIIlIIlIIlIIlllllIIIIlllIllllllllIIIIlllIIlIIIllIlIIIIIlllIllIIllIlIlIlIIlIIIlIllIlll.a(this, null, prior, 1, null);
      } else {
         IIIlIIlIIlIIlllllIIIIlllIllllllllIIIIlllIIlIIIllIlIIIIIlllIllIIllIlIlIlIIlIIIlIllIlll.a(this, point == null ? target.c() : point, null, 2, null);
      }

      Vec3 aim = point == null ? target.c() : point;
      boolean aligned = me.octo.client.utils.player.lIlIIIlIlIllllllIllllIIIIllIlllIIllIlllIlIIllIlllllllIllIIIIlIIIIIIIIllllIIIlllIlIlII.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.d(aim) <= 0.1;
      BlockHitResult hit = me.octo.client.utils.player.IllIIlIIIIlIIIlIlIlllllIIIIlllllIlIllIllIIllIIlllIllllIIIlIIIllIIlIIIIllIlIlIIIlllIll.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.I();
      BlockPos hitPos = hit == null ? null : hit.getBlockPos();
      if (point != null && aligned && hitPos != null && !Intrinsics.areEqual(hitPos, pos)) {
         var current = this.k();
         if (current != null) {
            current.a(IIIlIIlIIlIIlllllIIIIlllIllllllllIIIIlllIIlIIIllIlIIIIIlllIllIIllIlIlIlIIlIIIlIllIlll.a(this, pos, point, null, false, 12, null));
         }
         this.IlllIllllllIIIlIlIlllIlIIlIIIIlIlIIIllllIlllIlIlllIlllIllIIIIlIIllIIIIlIllIIlllllllII = null;
      }

      double distance = point == null ? Double.MAX_VALUE : eye.distanceTo(point);
      if (Intrinsics.areEqual(hitPos, pos) || distance <= this.lIIIlIIllllIIIlIlIIllIlIIIllllIllllIlllIIIlIIIIIlIllllllllIIlIIIIllIIIIlIIIIllllllIlI) {
         this.IlIIlIlIllIlIlIIlIIIlllIlIIIlIlIllllIllIIlIIIlIIlllIIIIlllIIlllIllIIlIIlIlIIllIlIllII = true;
      }
      boolean arrived = me.octo.client.utils.IlIIIllIllIIIIIIIIllIIIIIlIlIIIlIllIlllIlIlIlIIIllIlIIIlIIlIlIllIllIIlllIlllIllllIlIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.a(this.lllllIIIlIIllIIlIllIIIIlIIlIIllIlIlIIlIlIIlIllIIlIIlIIlIIlIlIllIllIIIlllIIlIlllIlIIlI, false) < 0.3;
      if (prior == null && (this.IIIIlllIIlIIIIIlIIlIlIllIlIIIIlIllIllIlIlIIIlIIIIIIllIIIIllIllllllllIlllllIIllllIlIll || this.IlIIlIlIllIlIlIIlIIIlllIlIIIlIlIllllIllIIlIIIlIIlllIIIIlllIIlllIllIIlIIlIlIIllIlIllII || arrived) && !Intrinsics.areEqual(hitPos, pos)) {
         if (this.IllllIllIlIIIllIlIIlIIllllIllIIllllIIIllIllIIllllIIllIlIlllllIlIlIIIIIllllIIlIlIIllIl.a((Number)Integer.valueOf(750))) {
            this.IIIIIlIllIIIlIllIIIIIIlIlIlllIllIlIlIllIlIlIIlIlIIlIlIIllIIIlIlIlIIIlllIIIIllIlIIlIll.put(pos, now + 30000L);
            me.octo.client.utils.player.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.c("§cBlacklisted block at " + pos + " (no line of sight)");
            this.a((IIIlIIlIIlIIlllllIIIIlllIllllllllIIIIlllIIlIIIllIlIIIIIlllIllIIllIlIlIlIIlIIIlIllIlll.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI)null);
            this.llllIllIllllIIIlIIIlIIIIIIlIIIIIIlllIIllIllIIlIlIIllIlIIlIIlIlllllIllIIlIIllIlIllllII = null;
            this.IlllIllllllIIIlIlIlllIlIIlIIIIlIlIIIllllIlllIlIlllIlllIllIIIIlIIllIIIIlIllIIlllllllII = null;
            return;
         }
      } else {
         this.IllllIllIlIIIllIlIIlIIllllIllIIllllIIIllIllIIllllIIllIlIlllllIlIlIIIIIllllIIlIlIIllIl.f();
      }

      if (!this.IIIIlllIIlIIIIIlIIlIlIllIlIIIIlIllIllIlIlIIIlIIIIIIllIIIIllIllllllllIlllllIIllllIlIll && !this.IlIIlIlIllIlIlIIlIIIlllIlIIIlIlIllllIllIIlIIIlIIlllIIIIlllIIlllIllIIlIIlIlIIllIlIllII && !arrived) {
         ArrayList<Vec3> path = this.IIllIIIIIIllIlIlIIllIlIlIllIIIIlllIllllllIlllllIIlIIIlllIlIIIllIIIlIIIlllIllIIlIllllI;
         if (path != null && this.lIIlIIIIlIlIIIIlllIlllllllIIllllllIIlIlIlIIlIIllllIIlIllIIlIlIlIIIlIIIlllIIIlIIlIIIll <= CollectionsKt.getLastIndex(path)) {
            Vec3 next = path.get(this.lIIlIIIIlIlIIIIlllIlllllllIIllllllIIlIlIlIIlIIllllIIlIllIIlIlIlIIIlIIIlllIIIlIIlIIIll);
            Intrinsics.checkNotNullExpressionValue(next, "get(...)");
            if (me.octo.client.utils.lIllIIlIlIlIlllllIlIIIIlIIlllllllIlllIllIIIlllIIlIIlIllllllllIlIlIlllIlIIIIllIlIIIllI.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.a(next, me.octo.client.utils.player.IllIIlIIIIlIIIlIlIlllllIIIIlllllIlIllIllIIllIIlllIllllIIIlIIIllIIlIIIIllIlIlIIIlllIll.w(), 0.15)) {
               this.lIIlIIIIlIlIIIIlllIlllllllIIllllllIIlIlIlIIlIIllllIIlIllIIlIlIlIIIlIIIlllIIIlIIlIIIll++;
               me.octo.client.utils.player.llIIlllIIllIlllllllIllIlIIIIllllllIlIlIIllllllIllllIIIIlIIIlllllIlllIlIIlIlIllIIIlIIl.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.g(true);
            }
            var actions = me.octo.client.utils.player.llIIlllIIllIlllllllIllIlIIIIllllllIlIlIIllllllIllllIIIIlIIIlllllIlllIlIIlIlIllIIIlIIl.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI;
            Vec3 previous = path.get(this.lIIlIIIIlIlIIIIlllIlllllllIIllllllIIlIlIlIIlIIllllIIlIllIIlIlIlIIIlIIIlllIIIlIIlIIIll - 1);
            Intrinsics.checkNotNullExpressionValue(previous, "get(...)");
            me.octo.client.utils.player.llIIlllIIllIlllllllIllIlIIIIllllllIlIlIIllllllIllllIIIIlIIIlllllIlllIlIIlIlIllIIIlIIl.a(actions, previous, next, true, 0.0, 8, null);
         } else if (path != null) {
            if (this.lIIlIIIIlIlIIIIlllIlllllllIIllllllIIlIlIlIIlIIllllIIlIllIIlIlIlIIIlIIIlllIIIlIIlIIIll == path.size()) {
               me.octo.client.utils.player.llIIlllIIllIlllllllIllIlIIIIllllllIlIlIIllllllIllllIIIIlIIIlllllIlllIlIIlIlIllIIIlIIl.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.g(true);
               this.lIIlIIIIlIlIIIIlllIlllllllIIllllllIIlIlIlIIlIIllllIIlIllIIlIlIlIIIlIIIlllIIIlIIlIIIll++;
            }
            me.octo.client.utils.player.llIIlllIIllIlllllllIllIlIIIIllllllIlIlIIllllllIllllIIIIlIIIlllllIlllIlIIlIlIllIIIlIIl.a(me.octo.client.utils.player.llIIlllIIllIlllllllIllIlIIIIllllllIlIlIIllllllIllllIIIIlIIIlllllIlllIlIIlIlIllIIIlIIl.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI, me.octo.client.utils.player.IllIIlIIIIlIIIlIlIlllllIIIIlllllIlIllIllIIllIIlllIllllIIIlIIIllIIlIIIIllIlIlIIIlllIll.w(), this.lllllIIIlIIllIIlIllIIIIlIIlIIllIlIlIIlIlIIlIllIIlIIlIIlIIlIlIllIllIIIlllIIlIlllIlIIlI, true, 0.0, 8, null);
         } else if (me.octo.client.utils.lIllIIlIlIlIlllllIlIIIIlIIlllllllIlllIllIIIlllIIlIIlIllllllllIlIlIlllIlIIIIllIlIIIllI.a(me.octo.client.utils.lIllIIlIlIlIlllllIlIIIIlIIlllllllIlllIllIIIlllIIlIIlIllllllllIlIlIlllIlIIIIllIlIIIllI.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI, me.octo.client.utils.player.IllIIlIIIIlIIIlIlIlllllIIIIlllllIlIllIllIIllIIlllIllllIIIlIIIllIIlIIIIllIlIlIIIlllIll.w(), this.lllllIIIlIIllIIlIllIIIIlIIlIIllIlIlIIlIlIIlIllIIlIIlIIlIIlIlIllIllIIIlllIIlIlllIlIIlI, null, 0, false, 0.0, true, false, 0.0, 444, null)) {
            me.octo.client.utils.player.llIIlllIIllIlllllllIllIlIIIIllllllIlIlIIllllllIllllIIIIlIIIlllllIlllIlIIlIlIllIIIlIIl.a(me.octo.client.utils.player.llIIlllIIllIlllllllIllIlIIIIllllllIlIlIIllllllIllllIIIIlIIIlllllIlllIlIIlIlIllIIIlIIl.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI, me.octo.client.utils.player.IllIIlIIIIlIIIlIlIlllllIIIIlllllIlIllIllIIllIIlllIllllIIIlIIIllIIlIIIIllIlIlIIIlllIll.w(), this.lllllIIIlIIllIIlIllIIIIlIIlIIllIlIlIIlIlIIlIllIIlIIlIIlIIlIlIllIllIIIlllIIlIlllIlIIlI, true, 0.0, 8, null);
         } else {
            this.IIIIIlIllIIIlIllIIIIIIlIlIlllIllIlIlIllIlIlIIlIlIIlIlIIllIIIlIlIlIIIlllIIIIllIlIIlIll.put(pos, now + 30000L);
            this.a((IIIlIIlIIlIIlllllIIIIlllIllllllllIIIIlllIIlIIIllIlIIIIIlllIllIIllIlIlIlIIlIIIlIllIlll.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI)null);
            this.llllIllIllllIIIlIIIlIIIIIIlIIIIIIlllIIllIllIIlIlIIllIlIIlIIlIlllllIllIIlIIllIlIllllII = null;
            this.IlllIllllllIIIlIlIlllIlIIlIIIIlIlIIIllllIlllIlIlllIlllIllIIIIlIIllIIIIlIllIIlllllllII = null;
            return;
         }
         this.p().f();
      } else {
         me.octo.client.utils.player.llIIlllIIllIlllllllIllIlIIIIllllllIlIlIIllllllIllllIIIIlIIIlllllIlllIlIIlIlIllIIIlIIl.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.p();
      }

      boolean sneak = !this.p().a((Number)Integer.valueOf(5000)) ||
         me.octo.client.utils.player.llIIlllIIllIlllllllIllIlIIIIllllllIlIlIIllllllIllllIIIIlIIIlllllIlllIlIIlIlIllIIIlIIl.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.a("sneak") && me.octo.client.utils.player.IllIIlIIIIlIIIlIlIlllllIIIIlllllIlIllIllIIllIIlllIllllIIIlIIIllIIlIIIIllIlIlIIIlllIll.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.a(target.a());
      if (!sneak) {
         this.q().f();
      } else if (!this.q().a((Number)Integer.valueOf(200))) {
         sneak = false;
      }
      me.octo.client.utils.player.llIIlllIIllIlllllllIllIlIIIIllllllIlIlIIllllllIllllIIIIlIIIlllllIlllIlIIlIlIllIIIlIIl.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.a("sneak", sneak || me.octo.client.utils.player.IllIIlIIIIlIIIlIlIlllllIIIIlllllIlIllIllIIllIIlllIllllIIIlIIIllIIlIIIIllIlIlIIIlllIll.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.P() && Math.abs(feet.y - (this.h().getY() + 0.5)) < 1.0);
   }

   private final boolean e(BlockPos var1) {
      if (IlIIllIlIllIlIlllIIIIIllIIlIlllIlIIlllllIlIlIIlIIllIIIIIIlIlllIlIlIllIIlIlIlIlIlIIlII.llllIllIIlllIllIIlllIllIIIIlIlIIIIIllIIIlIlllIIllIIllllllIlIlllIIIllIlIIlIlIIllIIIIll.d() == null) {
         return false;
      }
      Long expiry = this.IIIIIlIllIIIlIllIIIIIIlIlIlllIllIlIlIllIlIlIIlIlIIlIlIIllIIIlIlIlIIIlllIIIIllIlIIlIll.get(var1);
      if (expiry == null) {
         return false;
      }
      if (System.currentTimeMillis() < expiry) {
         return true;
      }
      this.IIIIIlIllIIIlIllIIIIIIlIlIlllIllIlIlIllIlIlIIlIlIIlIlIIllIIIlIlIlIIIlllIIIIllIlIIlIll.remove(var1);
      return false;
   }

   private final List<IIIlIIlIIlIIlllllIIIIlllIllllllllIIIIlllIIlIIIllIlIIIIIlllIllIIllIlIlIlIIlIIIlIllIlll.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI> Z() {
      Object var21 = null; // PX-FIX
      Object var20 = null; // PX-FIX
      String var1 = IlIIllIlIllIlIlllIIIIIllIIlIlllIlIIlllllIlIlIIlIIllIIIIIIlIlllIlIlIllIIlIlIlIlIlIIlII.llllIllIIlllIllIIlllIllIIIIlIlIIIIIllIIIlIlllIIllIIllllllIlIlllIIIllIlIIlIlIIllIIIIll.d();
      if (var1 != null) {
         ClientLevel var10000 = this.a().level;
         if (var10000 != null) {
            ClientLevel var2 = var10000;
            Iterable var3 = this.llIIIllllIIIIIIIllIIIlIIlIIIIllIllIlIIllIIIIllllIlIlIllIlIlIllIlIlIIIlllllIIlIIIIIIIl;
            boolean var4 = false;
            Iterable var5 = var3;
            var var6 = new ArrayList(CollectionsKt.collectionSizeOrDefault(var3, 10));
            boolean var7 = false;
            Iterator var8 = var3.iterator();

            while (true) {
               if (var8.hasNext()) {
                  Object var9 = var8.next();
                  BlockPos var10 = (BlockPos)var9;
                  boolean var11 = false;
                  BlockState var10003 = var2.getBlockState(var10);
                  short var10005 = 23064;
                  short var10006 = -29021;
                  Intrinsics.checkNotNullExpressionValue(var10003, "getBlockState(...)");
                  var6.add(
                     new IIIlIIlIIlIIlllllIIIIlllIllllllllIIIIlllIIlIIIllIlIIIIIlllIllIIllIlIlIlIIlIIIlIllIlll.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI(
                        var10, var10003
                     )
                  );
                  if (var1 == null) {
                     break;
                  }

                  if (var1 != null) {
                     continue;
                  }
               }

               var3 = var6;
               var4 = false;
               var5 = var3;
               var6 = new ArrayList();
               var7 = false;
               break;
            }

            var8 = var5.iterator();

            while (true) {
               if (var8.hasNext()) {
                  Object var17 = var8.next();
                  IIIlIIlIIlIIlllllIIIIlllIllllllllIIIIlllIIlIIIllIlIIIIIlllIllIIllIlIlIlIIlIIIlIllIlll.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI var18 = (IIIlIIlIIlIIlllllIIIIlllIllllllllIIIIlllIIlIIIllIlIIIIIlllIllIIllIlIlIlIIlIIIlIllIlll.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI)var17;
                  boolean var19 = false;
                  var20 = this.i();
                  if (var1 == null) {
                     break;
                  }

                  label57: {
                     label56: {
                        label80: {
                           var21 = ((java.util.ArrayList)(var20)).contains(var18.a());
                           if (var1 != null) {
                              if (((Boolean)(var21))) {
                                 break label80;
                              }

                              var21 = this.e(var18.a());
                           }

                           if (var1 != null) {
                              if (((Boolean)(var21))) {
                                 break label80;
                              }

                              var21 = me.octo.client.utils.IIlIIIIlIIIIlllllIlIIlIIllIIlIIllllIlllIlIIlIIlIllIIIIlIlIllIlIIlIlIlIIlIIIIlllIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl
                                 .p(var18.b());
                           }

                           if (var1 == null) {
                              break label57;
                           }

                           if (((Boolean)(var21))) {
                              break label56;
                           }

                           var21 = me.octo.client.utils.IIlIIIIlIIIIlllllIlIIlIIllIIlIIllllIlllIlIIlIIlIllIIIIlIlIllIlIIlIlIlIIlIIIIlllIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl
                              .k(var18.b());
                           if (var1 == null) {
                              break label57;
                           }

                           if (((Boolean)(var21))) {
                              break label56;
                           }
                        }

                        var21 = false;
                        break label57;
                     }

                     var21 = true;
                  }

                  if (!((Boolean)var21)) {
                     continue;
                  }

                  var6.add(var17);
                  if (var1 != null) {
                     continue;
                  }
               }

               var20 = var6;
               break;
            }

            return (List<IIIlIIlIIlIIlllllIIIIlllIllllllllIIIIlllIIlIIIllIlIIIIIlllIllIIllIlIlIlIIlIIIlIllIlll.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI>)var20;
         }
      }

      return CollectionsKt.emptyList();
   }

   public final boolean aa() {
      String var1 = IlIIllIlIllIlIlllIIIIIllIIlIlllIlIIlllllIlIlIIlIIllIIIIIIlIlllIlIlIllIIlIlIlIlIlIIlII.llllIllIIlllIllIIlllIllIIIIlIlIIIIIllIIIlIlllIIllIIllllllIlIlllIIIllIlIIlIlIIllIIIIll.d();
      IIlIIlIlIlIIIlIIIIIlIlllllIlIIIlllIllllIlIIlIlIIIllllIllIllllIlIlIIIlIIlIIlllllIIlIII var10000 = this;
      if (var1 != null) {
         if (this.k() != null) {
            return false;
         }

         var10000 = this;
      }

      boolean var2 = var10000.n();
      if (var1 != null) {
         if (var2) {
            return false;
         }

         var2 = this.m();
      }

      return var1 == null ? var2 : !var2;
   }

   private final List<Vec3> j(Vec3 origin) {
      String guard = IlIIllIlIllIlIlllIIIIIllIIlIlllIlIIlllllIlIlIIlIIllIIIIIIlIlllIlIlIllIIlIlIlIlIlIIlII.llllIllIIlllIllIIlllIllIIIIlIlIIIIIllIIIlIlllIIllIIllllllIlIlllIIIllIlIIlIlIIllIIIIll.d();
      List<? extends Vec3> source = this.IIIlIIIlIllIIIllIllIIlIlIlIIllIIllIIIlIIIlIIlllIIIlllIIIIIIIlIlIlIlIIlIlIIlllIIIllIll;
      if (guard != null) {
         if (source != null && me.octo.client.utils.IlIIIllIllIIIIIIIIllIIIIIlIlIIIlIllIlllIlIlIlIIIllIlIIIlIIlIlIllIllIIlllIlllIllllIlIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.a(origin, this.IlIllllIlIIIIlIIIIIIllIlIllIlIlIIllIlIIlllIIllllllIIIIlIlIlIIlIIlIlIlIlIlIIIIIlllIIlI) < 0.3) {
            List<? extends Vec3> cached = this.IIIlIIIlIllIIIllIllIIlIlIlIIllIIllIIIlIIIlIIlllIIIlllIIIIIIIlIlIlIlIIlIlIIlllIIIllIll;
            Intrinsics.checkNotNull(cached);
            return (List<Vec3>)cached;
         }
         this.IlIllllIlIIIIlIIIIIIllIlIllIlIlIIllIlIIlllIIllllllIIIIlIlIlIIlIIlIlIlIlIlIIIIIlllIIlI = origin;
         source = this.lIlllIllllllIlIIlIllIlIllIlIIlIIlIlllIlIIllIlIIIIIlIlIIIIllllIIIIllIllIllIllIlIIIIIII;
      }
      List<Vec3> visible = new ArrayList<>();
      for (Vec3 candidate : source) {
         boolean reachable = me.octo.client.utils.lIllIIlIlIlIlllllIlIIIIlIIlllllllIlllIllIIIlllIIlIIlIllllllllIlIlIlllIlIIIIllIlIIIllI.a(me.octo.client.utils.lIllIIlIlIlIlllllIlIIIIlIIlllllllIlllIllIIIlllIIlIIlIllllllllIlIlIlllIlIIIIllIlIIIllI.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI, origin, candidate, null, 10, true, 0.0, true, false, 0.0, 420, null);
         if (guard == null) {
            break;
         }
         if (reachable) {
            visible.add(candidate);
         }
      }
      List<Vec3> result = visible.isEmpty() || guard == null ? (List<Vec3>)this.lIlllIllllllIlIIlIllIlIllIlIIlIIlIlllIlIIllIlIIIIIlIlIIIIllllIIIIllIllIllIllIlIIIIIII : visible;
      this.IIIlIIIlIllIIIllIllIIlIlIlIIllIIllIIIlIIIlIIlllIIIlllIIIIIIIlIlIlIlIIlIlIIlllIIIllIll = result;
      return result;
   }

   private final boolean a(
      IIIlIIlIIlIIlllllIIIIlllIllllllllIIIIlllIIlIIIllIlIIIIIlllIllIIllIlIlIlIIlIIIlIllIlll.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI var1,
      Vec3 var2,
      Set<? extends BlockPos> var3
   ) {
      String guard = IlIIllIlIllIlIlllIIIIIllIIlIlllIlIIlllllIlIlIIlIIllIIIIIIlIlllIlIlIllIIlIlIlIlIlIIlII.llllIllIIlllIllIIlllIllIIIIlIlIIIIIllIIIlIlllIIllIIllllllIlIlllIIIllIlIIlIlIIllIIIIll.d();
      double distance = var2.distanceToSqr(var1.c());
      if (guard == null) {
         return distance != 16.81;
      }
      if (distance > 16.81) {
         return false;
      }
      me.octo.client.utils.llIIlIllllIllllIlIIIlllIllllIlllIlIllIIIIlIlIlllIIIllIIlllIIllllIlllIIIllIlIIIIIIIlll.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI center = me.octo.client.utils.llIIlIllllIllllIlIIIlllIllllIlllIlIllIIIIlIlIlllIIIllIIlllIIllllIlllIIIllIlIIIIIIIlll.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.a(var1.c(), 4.1, lIIIIIIIlllIlllIlIIlIIlIlIllIIIIIIllllIlIlllIIIlIlIIIlIlllllllllIIIlIlllIIIIIllllllIl, var2);
      if (center.c() != null && Intrinsics.areEqual(center.c(), var1.a()) && !this.a(var2, var1.c(), var1.a(), var3)) {
         return true;
      }
      AABB box = me.octo.client.utils.lIllIIlIlIlIlllllIlIIIIlIIlllllllIlllIllIIIlllIIlIIlIllllllllIlIlIlllIlIIIIllIlIIIllI.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.a(var1.a(), var1.b());
      List<Vec3> samples = me.octo.client.utils.llIIlIllllIllllIlIIIlllIllllIlllIlIllIIIIlIlIlllIIIllIIlllIIllllIlllIIIllIlIIIIIIIlll.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.a(box, var2);
      if (!samples.isEmpty()) {
         for (Vec3 point : samples) {
            me.octo.client.utils.llIIlIllllIllllIlIIIlllIllllIlllIlIllIIIIlIlIlllIIIllIIlllIIllllIlllIIIllIlIIIIIIIlll.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI hit = me.octo.client.utils.llIIlIllllIllllIlIIIlllIllllIlllIlIllIIIIlIlIlllIIIllIIlllIIllllIlllIIIllIlIIIIIIIlll.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.a(point, 4.1, lIIIIIIIlllIlllIlIIlIIlIlIllIIIIIIllllIlIlllIIIlIlIIIlIlllllllllIIIlIlllIIIIIllllllIl, var2);
            if (hit.c() != null && Intrinsics.areEqual(hit.c(), var1.a()) && !this.a(var2, point, var1.a(), var3)) {
               return true;
            }
         }
      }
      return false;
   }

   private final boolean a(Vec3 var1, Vec3 var2, BlockPos var3, Set<? extends BlockPos> var4) {
      String var5 = IlIIllIlIllIlIlllIIIIIllIIlIlllIlIIlllllIlIlIIlIIllIIIIIIlIlllIlIlIllIIlIlIlIlIlIIlII.llllIllIIlllIllIIlllIllIIIIlIlIIIIIllIIIlIlllIIllIIllllllIlIlllIIIllIlIIlIlIIllIIIIll.d();
      Object var10000 = var4;
      if (var5 != null) {
         if (var4.isEmpty()) {
            return false;
         }

         var10000 = me.octo.client.utils.llIIlIllllIllllIlIIIlllIllllIlllIlIllIIIIlIlIlllIIIllIIlllIIllllIlllIIIllIlIIIIIIIlll.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl
            .b(var1, var2);
      }

      Object var6 = var10000;
      boolean var7 = false;
      var10000 = var6;
      label62:
      if (var5 != null) {
         if (var6 instanceof Collection) {
            var10000 = (Collection)var6;
            if (var5 == null) {
               break label62;
            }

            if (((java.util.Collection)(var10000)).isEmpty()) {
               return false;
            }
         }

         var10000 = var6;
      }

      label53:
      for (Object var9 : (Iterable<?>)(var10000)) {
         BlockPos var10 = (BlockPos)var9;
         boolean var11 = false;
         boolean var13 = Intrinsics.areEqual(var10, var3);

         do {
            label49: {
               label70: {
                  if (var5 != null) {
                     if (var13) {
                        break label70;
                     }

                     var13 = var4.contains(var10);
                  }

                  if (var5 == null) {
                     break label49;
                  }

                  if (var13) {
                     var13 = true;
                     break label49;
                  }
               }

               var13 = false;
            }

            if (!var13) {
               continue label53;
            }

            var13 = true;
         } while (var5 == null);

         return true;
      }

      return false;
   }

   private final HashMap<BlockPos, ArrayList<Vec3>> a(
      List<IIIlIIlIIlIIlllllIIIIlllIllllllllIIIIlllIIlIIIllIlIIIIIlllIllIIllIlIlIlIIlIIIlIllIlll.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI> var1,
      List<? extends Vec3> var2,
      Set<? extends BlockPos> var3
   ) {
      Object var11 = null; // PX-FIX
      String var10000 = IlIIllIlIllIlIlllIIIIIllIIlIlllIlIIlllllIlIlIIlIIllIIIIIIlIlllIlIlIllIIlIlIlIlIlIIlII.llllIllIIlllIllIIlllIllIIIIlIlIIIIIllIIIlIlllIIllIIllllllIlIlllIIIllIlIIlIlIIllIIIIll.d();
      HashMap var5 = new HashMap();
      String var4 = var10000;

      for (IIIlIIlIIlIIlllllIIIIlllIllllllllIIIIlllIIlIIIllIlIIIIIlllIllIIllIlIlIlIIlIIIlIllIlll.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI var7 : var1) {
         ArrayList var8 = new ArrayList();
         Iterator var9 = var2.iterator();

         while (true) {
            if (var9.hasNext()) {
               Vec3 var10 = (Vec3)var9.next();
               var11 = this.a(var7, var10, var3);
               if (var4 == null) {
                  break;
               }

               if (var4 != null) {
                  if (!((Boolean)var11)) {
                     continue;
                  }

                  var8.add(var10);
               }

               if (var4 != null) {
                  continue;
               }
            }

            var11 = var8.isEmpty();
            break;
         }

         if (var4 != null) {
            var11 = !((Boolean)var11);
         }

         if (((Boolean)(var11))) {
            var5.put(var7.a(), var8);
            if (var4 == null) {
               break;
            }
         }
      }

      return var5;
   }

   public final void ab() {
      this.IllllllIlIIlIIIlIIlIllIllllIIlIlllllIlIIIllIIIIIIllIllIIllllllllIllIllIIlIIIIIIIlIlIl = true;
   }

   @Nullable
   @Override
   public IIIlIIlIIlIIlllllIIIIlllIllllllllIIIIlllIIlIIIllIlIIIIIlllIllIIllIlIlIlIIlIIIlIllIlll.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI E() {
      if (IlIIllIlIllIlIlllIIIIIllIIlIlllIlIIlllllIlIlIIlIIllIIIIIIlIlllIlIlIllIIlIlIlIlIlIIlII.llllIllIIlllIllIIlllIllIIIIlIlIIIIIllIIIlIlllIIllIIllllllIlIlllIIIllIlIIlIlIIllIIIIll.d() == null) {
         return null;
      }
      ClientLevel level = this.a().level;
      if (level == null) {
         return null;
      }
      LocalPlayer player = this.a().player;
      if (player == null) {
         return null;
      }
      Vec3 position = me.octo.client.utils.player.IIlllIlIIIlllllllIIlllllIIIlIIllIIlllIlllllIIlIllllIIlllIIllllIIlIlIllllIllIlllllIlll.a((Entity)player);
      List<IIIlIIlIIlIIlllllIIIIlllIllllllllIIIIlllIIlIIIllIlIIIIIlllIllIIllIlIlIlIIlIIIlIllIlll.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI> targets = this.Z();
      List<Vec3> points = this.j(position);
      HashSet<BlockPos> excluded = new HashSet<>(this.i());
      long now = System.currentTimeMillis();
      if (this.IIIlIIIlIlllIIllIlIllllIIlIllIllIIIIIIllIlllIlIllllIIllllIIIIlIllIlIlllIIlIlIIllIIIlI == null) {
         this.IIIlIIIlIlllIIllIlIllllIIlIllIllIIIIIIllIlllIlIllllIIllllIIIIlIllIlIlllIIlIlIIllIIIlI = this.a(targets, points, excluded);
         this.IllllllIlIIlIIIlIIlIllIllllIIlIlllllIlIIIllIIIIIIllIllIIllllllllIllIllIIlIIIIIIIlIlIl = false;
         this.lIIIllIIIIlllllllllllllllllllIIlIIIIIlIIllIIlIIlIllIIllllIIIIlllIlIlIlllllIIIIlIlIIIl = now;
      } else if (!this.lIllIIIllllllIIIIllIIlIllIlllllIIIIlIIlIIIlllIIIIlIIllIlIllllIlIIIlIIlllllllllllIIllI.get() && (this.IllllllIlIIlIIIlIIlIllIllllIIlIlllllIlIIIllIIIIIIllIllIIllllllllIllIllIIlIIIIIIIlIlIl || now - this.lIIIllIIIIlllllllllllllllllllIIlIIIIIlIIllIIlIIlIllIIllllIIIIlllIlIlIlllllIIIIlIlIIIl > 750L)) {
         this.IllllllIlIIlIIIlIIlIllIllllIIlIlllllIlIIIllIIIIIIllIllIIllllllllIllIllIIlIIIIIIIlIlIl = false;
         this.lIIIllIIIIlllllllllllllllllllIIlIIIIIlIIllIIlIIlIllIIllllIIIIlllIlIlIlllllIIIIlIlIIIl = now;
         this.lIllIIIllllllIIIIllIIlIllIlllllIIIIlIIlIIIlllIIIIlIIllIlIllllIlIIIlIIlllllllllllIIllI.set(true);
         me.octo.client.utils.IIIlIIIIlIlIIllIIIIIlIlllIIIIlllIllllIllllIllllIIllllIlIIIlIlIIIIIIlllIIIlllIllIIIlII.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.a(() -> a(this, targets, points, excluded));
      }

      HashMap<BlockPos, ArrayList<Vec3>> cache = this.IIIlIIIlIlllIIllIlIllllIIlIllIllIIIIIIllIlllIlIllllIIllllIIIIlIllIlIlllIIlIlIIllIIIlI;
      Intrinsics.checkNotNull(cache);
      Set<BlockPos> keys = cache.keySet();
      Intrinsics.checkNotNullExpressionValue(keys, "<get-keys>(...)");
      ArrayList<BlockPos> stale = new ArrayList<>();
      for (BlockPos pos : keys) {
         BlockState state = level.getBlockState(pos);
         Intrinsics.checkNotNullExpressionValue(state, "getBlockState(...)");
         if (state.isAir() || state.is(Blocks.BEDROCK)) {
            stale.add(pos);
         }
      }
      for (BlockPos pos : stale) {
         cache.remove(pos);
      }

      List<RemotePlayer> others = this.K();
      ArrayList<IIIlIIlIIlIIlllllIIIIlllIllllllllIIIIlllIIlIIIllIlIIIIIlllIllIIllIlIlIlIIlIIIlIllIlll.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI> candidates = new ArrayList<>();
      nextTarget:
      for (IIIlIIlIIlIIlllllIIIIlllIllllllllIIIIlllIIlIIIllIlIIIIIlllIllIIllIlIlIlIIlIIIlIllIlll.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI target : targets) {
         if (!cache.containsKey(target.a())) {
            continue;
         }
         Object cached = cache.get(target.a());
         Intrinsics.checkNotNull(cached);
         if (((Collection<?>)cached).isEmpty() || this.d(target.a())) {
            continue;
         }
         if (!others.isEmpty()) {
            for (RemotePlayer other : others) {
               if (me.octo.client.utils.IlIIIllIllIIIIIIIIllIIIIIlIlIIIlIllIlllIlIlIlIIIllIlIIIlIIlIlIllIllIIlllIlllIllllIlIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.c(target.c(), me.octo.client.utils.player.IIlllIlIIIlllllllIIlllllIIIlIIllIIlllIlllllIIlIllllIIlllIIllllIIlIlIllllIllIlllllIlll.a((Entity)other)) < 2.0) {
                  continue nextTarget;
               }
            }
         }
         candidates.add(target);
      }
      this.b(points);
      if (candidates.isEmpty()) {
         this.IllllllIlIIlIIIlIIlIllIllllIIlIlllllIlIIIllIIIIIIllIllIIllllllllIllIllIIlIIIIIIIlIlIl = true;
         return null;
      }

      int count = 0;
      if (!targets.isEmpty()) {
         for (IIIlIIlIIlIIlllllIIIIlllIllllllllIIIIlllIIlIIIllIlIIIIIlllIllIIllIlIlIlIIlIIIlIllIlll.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI target : targets) {
            if (me.octo.client.utils.IIlIIIIlIIIIlllllIlIIlIIllIIlIIllllIlllIlIIlIIlIllIIIIlIlIllIlIIlIlIlIIlIIIIlllIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.k(target.b()) && ++count < 0) {
               CollectionsKt.throwCountOverflow();
            }
         }
      }
      List<IIIlIIlIIlIIlllllIIIIlllIllllllllIIIIlllIIlIIIllIlIIIIIlllIllIIllIlIlIlIIlIIIlIllIlll.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI> ordered;
      if (this.lIlIllIIlIlIIIIlIIIllIIIIIIlIIlIIlIlIIllIIllllllIlIIIIIlllllIlIlIIIllIlIlIIlllllIllII) {
         ArrayList<IIIlIIlIIlIIlllllIIIIlllIllllllllIIIIlllIIlIIIllIlIIIIIlllIllIIllIlIlIlIIlIIIlIllIlll.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI> preferred = new ArrayList<>();
         for (IIIlIIlIIlIIlllllIIIIlllIllllllllIIIIlllIIlIIIllIlIIIIIlllIllIIllIlIlIlIIlIIIlIllIlll.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI target : candidates) {
            if (me.octo.client.utils.IIlIIIIlIIIIlllllIlIIlIIllIIlIIllllIlllIlIIlIIlIllIIIIlIlIllIlIIlIlIlIIlIIIIlllIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.k(target.b())) {
               preferred.add(target);
            }
         }
         ordered = !preferred.isEmpty()
            ? CollectionsKt.sortedWith(preferred, new IIlIIlIlIlIIIlIIIIIlIlllllIlIIIlllIllllIlIIlIlIIIllllIllIllllIlIlIIIlIIlIIlllllIIlIII.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI<>(this))
            : CollectionsKt.sortedWith(candidates, new IIlIIlIlIlIIIlIIIIIlIlllllIlIIIlllIllllIlIIlIlIIIllllIllIllllIlIlIIIlIIlIIlllllIIlIII.IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll<>(this, count));
      } else {
         ordered = CollectionsKt.sortedWith(candidates, new IIlIIlIlIlIIIlIIIIIlIlllllIlIIIlllIllllIlIIlIlIIIllllIllIllllIlIlIIIlIIlIIlllllIIlIII.IIlllIlIIIlllllllIIlllllIIIlIIllIIlllIlllllIIlIllllIIlllIIllllIIlIlIllllIllIlllllIlll<>(this, count));
      }

      HashMap first = new HashMap();
      HashMap second = new HashMap();
      List<RemotePlayer> nearby = this.K();
      for (IIIlIIlIIlIIlllllIIIIlllIllllllllIIIIlllIIlIIIllIlIIIIIlllIllIIllIlIlIlIIlIIIlIllIlll.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI target : ordered) {
         ArrayList<Vec3> cached = cache.get(target.a());
         if (cached == null) {
            continue;
         }
         ArrayList<Vec3> validated = new ArrayList<>();
         for (Vec3 point : cached) {
            if (this.a(target, point, excluded)) {
               validated.add(point);
            }
         }
         if (validated.isEmpty()) {
            cache.remove(target.a());
            this.IllllllIlIIlIIIlIIlIllIllllIIlIlllllIlIIIllIIIIIIllIllIIllllllllIllIllIIlIIIIIIIlIlIl = true;
            continue;
         }
         cache.put(target.a(), new ArrayList<>(validated));
         ArrayList<Vec3> available = new ArrayList<>();
         for (Vec3 point : validated) {
            if (!this.b(target.c(), point)) {
               available.add(point);
            }
         }
         if (available.isEmpty()) {
            continue;
         }
         Vec3 eye = me.octo.client.utils.llIIlIllllIllllIlIIIlllIllllIlllIlIllIIIIlIlIlllIIIllIIlllIIllllIlllIIIllIlIIIIIIIlll.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.a();
         Vec3 aim = IIIlIIlIIlIIlllllIIIIlllIllllllllIIIIlllIIlIIIllIlIIIIIlllIllIIllIlIlIlIIlIIIlIllIlll.a(this, target.a(), null, null, false, 14, null);
         double reach = 4.15 + Random.Default.nextDouble() * 0.3;
         if (aim != null && eye.distanceToSqr(aim) <= reach * reach) {
            target.a(aim);
            this.lllllIIIlIIllIIlIllIIIIlIIlIIllIlIlIIlIlIIlIllIIlIIlIIlIIlIlIllIllIIIlllIIlIlllIlIIlI = position;
            this.IIllIIIIIIllIlIlIIllIlIlIllIIIIlllIllllllIlllllIIlIIIlllIlIIIllIIIlIIIlllIllIIlIllllI = null;
            this.lIIlIIIIlIlIIIIlllIlllllllIIllllllIIlIlIlIIlIIllllIIlIllIIlIlIlIIIlIIIlllIIIlIIlIIIll = 1;
            this.lIIIlIIllllIIIlIlIIllIlIIIllllIllllIlllIIIlIIIIIlIllllllllIIlIIIIllIIIIlIIIIllllllIlI = reach;
            this.IllIlIlIllIlllllIIIIIIIlIllIIllllIIIlIlllllIlIlIIIIlllIIllIIlIllllIlllIIIlIIIIIIlIIIl = true;
            return target;
         }

         ArrayList<Vec3> safe = new ArrayList<>();
         nextPoint:
         for (Vec3 point : available) {
            if (!nearby.isEmpty()) {
               for (RemotePlayer other : nearby) {
                  if (me.octo.client.utils.IlIIIllIllIIIIIIIIllIIIIIlIlIIIlIllIlllIlIlIlIIIllIlIIIlIIlIlIllIllIIlllIlllIllllIlIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.c(point, me.octo.client.utils.player.IIlllIlIIIlllllllIIlllllIIIlIIllIIlllIlllllIIlIllllIIlllIIllllIIlIlIllllIllIlllllIlll.a((Entity)other)) < 1.0) {
                     continue nextPoint;
                  }
               }
            }
            safe.add(point);
         }
         List<Vec3> ranked = CollectionsKt.sortedWith(
            safe.isEmpty() ? available : safe,
            new IIlIIlIlIlIIIlIIIIIlIlllllIlIIIlllIllllIlIIlIlIIIllllIllIllllIlIlIIIlIIlIIlllllIIlIII.llllIllIIlllIllIIlllIllIIIIlIlIIIIIllIIIlIlllIIllIIllllllIlIlllIIIllIlIIlIlIIllIIIIll<>(target, nearby, this, position, second, first, level)
         );
         for (Vec3 point : CollectionsKt.take(ranked, 6)) {
            ArrayList<Vec3> route = me.octo.client.utils.player.pathfinder.IIIIIIIIlIIIIIlIlllIllllIllllIlIlllIIllIIlllIIIlIIIlllIlIlIlIIlllIIlllIIIIIlIIIlIIllI.a(
               me.octo.client.utils.player.pathfinder.IIIIIIIIlIIIIIlIlllIllllIllllIlIlllIIllIIlllIIIlIIIlllIlIlIlIIlllIIlllIIIIIlIIIlIIllI.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI, this.k(point), null, 2, null
            );
            if (route != null) {
               this.lllllIIIlIIllIIlIllIIIIlIIlIIllIlIlIIlIlIIlIllIIlIIlIIlIIlIlIllIllIIIlllIIlIlllIlIIlI = point;
               this.IIllIIIIIIllIlIlIIllIlIlIllIIIIlllIllllllIlllllIIlIIIlllIlIIIllIIIlIIIlllIllIIlIllllI = route;
               this.lIIlIIIIlIlIIIIlllIlllllllIIllllllIIlIlIlIIlIIllllIIlIllIIlIlIlIIIlIIIlllIIIlIIlIIIll = 1;
               this.lIIIlIIllllIIIlIlIIllIlIIIllllIllllIlllIIIlIIIIIlIllllllllIIlIIIIllIIIIlIIIIllllllIlI = 4.15 + Random.Default.nextDouble() * 0.2;
               this.IllIlIlIllIlllllIIIIIIIlIllIIllllIIIlIlllllIlIlIIIIlllIIllIIlIllllIlllIIIlIIIIIIlIIIl = true;
               return target;
            }
         }
      }
      this.IllllllIlIIlIIIlIIlIllIllllIIlIlllllIlIIIllIIIIIIllIllIIllllllllIllIllIIlIIIIIIIlIlIl = true;
      return null;
   }

   private final BlockPos k(Vec3 var1) {
      String var10000 = IlIIllIlIllIlIlllIIIIIllIIlIlllIlIIlllllIlIlIIlIIllIIIIIIlIlllIlIlIllIIlIlIlIlIlIIlII.llllIllIIlllIllIIlllIllIIIIlIlIIIIIllIIIlIlllIIllIIllllllIlIlllIIIllIlIIlIlIIllIIIIll.d();
      BlockPos var10001 = BlockPos.containing(var1);
      short var10003 = 23042;
      short var10004 = 25299;
      Intrinsics.checkNotNullExpressionValue(var10001, "containing(...)");
      BlockPos var3 = var10001;
      String var2 = var10000;
      int var4 = 0;

      while (var4 < 4) {
         ClientLevel var5 = this.a().level;
         Intrinsics.checkNotNull(var5);
         if (!var5.getBlockState(var3).isAir() && var2 != null) {
            break;
         }

         BlockPos var6 = var3.below();
         short var10002 = 23041;
         var10003 = -1015;
         Intrinsics.checkNotNullExpressionValue(var6, "below(...)");
         var3 = var6;
         var4++;
         if (var2 == null) {
            break;
         }
      }

      return var3;
   }

   private final double a(Vec3 var1, Vec3 var2, Vec3 var3) {
      double var5;
      double var7;
      double var22;
      label14: {
         var5 = var2.x - var1.x;
         String var10000 = IlIIllIlIllIlIlllIIIIIllIIlIlllIlIIlllllIlIlIIlIIllIIIIIIlIlllIlIlIllIIlIlIlIlIlIIlII.llllIllIIlllIllIIlllIllIIIIlIlIIIIIllIIIlIlllIIllIIllllllIlIlllIIIllIlIIlIlIIllIIIIll.d();
         var7 = var2.z - var1.z;
         String var4 = var10000;
         double var9 = var5 * var5 + var7 * var7;
         var22 = var9;
         double var10001 = 1.0E-9;
         if (var4 != null) {
            if (var9 < 1.0E-9) {
               var22 = 0.0;
               break label14;
            }

            var22 = ((var3.x - var1.x) * var5 + (var3.z - var1.z) * var7) / var9;
            var10001 = 0.0;
         }

         var22 = RangesKt.coerceIn(var22, var10001, 1.0);
      }

      double var11 = var22;
      double var13 = var1.x + var11 * var5;
      double var15 = var1.z + var11 * var7;
      double var17 = var3.x - var13;
      double var19 = var3.z - var15;
      return Math.sqrt(var17 * var17 + var19 * var19);
   }

   private final double c(
      IIIlIIlIIlIIlllllIIIIlllIllllllllIIIIlllIIlIIIllIlIIIIIlllIllIIllIlIlIlIIlIIIlIllIlll.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI var1
   ) {
      String var2 = IlIIllIlIllIlIlllIIIIIllIIlIlllIlIIlllllIlIlIIlIIllIIIIIIlIlllIlIlIllIIlIlIlIlIlIIlII.llllIllIIlllIllIIlllIllIIIIlIlIIIIIllIIIlIlllIIllIIllllllIlIlllIIIllIlIIlIlIIllIIIIll.d();
      if (var2 != null) {
         ClientLevel var10000 = this.a().level;
         if (var10000 != null) {
            ClientLevel var3 = var10000;
            Vec3 var4 = me.octo.client.utils.player.IllIIlIIIIlIIIlIlIlllllIIIIlllllIlIllIllIIllIIlllIllllIIIlIIIllIIlIIIIllIlIlIIIlllIll.u();
            AABB var5 = me.octo.client.utils.lIllIIlIlIlIlllllIlIIIIlIIlllllllIlllIllIIIlllIIlIIlIllllllllIlIlIlllIlIIIIllIlIIIllI.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI
               .a(var1.a(), var1.b());
            double var6 = (var5.minX + var5.maxX) / 2.0;
            double var8 = (var5.minY + var5.maxY) / 2.0;
            double var10 = (var5.minZ + var5.maxZ) / 2.0;
            BlockPos var12 = var1.a();
            Triple[] var14 = new Triple[]{
               new Triple(new Vec3(0.0, 1.0, 0.0), new Vec3(var6, var5.maxY, var10), var12.above()),
               new Triple(new Vec3(0.0, -1.0, 0.0), new Vec3(var6, var5.minY, var10), var12.below()),
               new Triple(new Vec3(0.0, 0.0, -1.0), new Vec3(var6, var8, var5.minZ), var12.offset(0, 0, -1)),
               new Triple(new Vec3(0.0, 0.0, 1.0), new Vec3(var6, var8, var5.maxZ), var12.offset(0, 0, 1)),
               new Triple(new Vec3(-1.0, 0.0, 0.0), new Vec3(var5.minX, var8, var10), var12.offset(-1, 0, 0)),
               new Triple(new Vec3(1.0, 0.0, 0.0), new Vec3(var5.maxX, var8, var10), var12.offset(1, 0, 0))
            };
            List var13 = CollectionsKt.listOf(var14);
            double var26 = 0.0;
            Iterator var16 = var13.iterator();

            while (true) {
               boolean var27 = var16.hasNext();

               Vec3 var18;
               Vec3 var19;
               do {
                  if (!var27) {
                     return var26;
                  }

                  Triple var17 = (Triple)var16.next();
                  var18 = (Vec3)var17.component1();
                  var19 = (Vec3)var17.component2();
                  Object adjacent = var17.component3();
                  Intrinsics.checkNotNullExpressionValue(adjacent, "component3(...)");
                  BlockPos var20 = (BlockPos)adjacent;
                  var27 = var3.getBlockState(var20).isAir();
               } while (var2 == null);

               if (var27) {
                  Vec3 var29 = var19.subtract(var4);
                  short var32 = 23065;
                  short var33 = 25114;
                  Intrinsics.checkNotNullExpressionValue(var29, "subtract(...)");
                  Vec3 var21 = var29;
                  double var22 = var21.lengthSqr();
                  double var30 = var22;
                  double var10001 = 1.0E-6;
                  if (var2 != null) {
                     if (var22 < 1.0E-6) {
                        continue;
                     }

                     var30 = Math.abs(var21.normalize().dot(var18));
                     var10001 = var22;
                  }

                  double var24 = var30 / var10001;
                  double var31 = var24;
                  if (var2 != null) {
                     if (!(var24 > var26)) {
                        continue;
                     }

                     var31 = var24;
                  }

                  var26 = var31;
                  if (var2 == null) {
                     return var26;
                  }
               }
            }
         }
      }

      return 0.0;
   }

   private final double a(double var1) {
      String var10000 = IlIIllIlIllIlIlllIIIIIllIIlIlllIlIIlllllIlIlIIlIIllIIIIIIlIlllIlIlIllIIlIlIlIlIlIIlII.llllIllIIlllIllIIlllIllIIIIlIlIIIIIllIIIlIlllIIllIIllllllIlIlllIIIllIlIIlIlIIllIIIIll.d();
      double var4 = RangesKt.coerceIn(var1 / 0.05, 0.0, 1.0);
      String var3 = var10000;
      double var6 = var4;
      double var10001 = 0.75;
      if (var3 != null) {
         if (var4 >= 0.75) {
            return 0.0;
         }

         var6 = 75.0;
         var10001 = (0.75 - var4) / 0.75;
      }

      return var6 * var10001;
   }

   private final double d(
      IIIlIIlIIlIIlllllIIIIlllIllllllllIIIIlllIIlIIIllIlIIIIIlllIllIIllIlIlIlIIlIIIlIllIlll.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI var1
   ) {
      return this.a(this.c(var1));
   }

   private final double l(Vec3 var1) {
      double var2 = Math.abs(
            me.octo.client.utils.player.lIlIIIlIlIllllllIllllIIIIllIlllIIllIlllIlIIllIlllllllIllIIIIlIIIIIIIIllllIIIlllIlIlII.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI
               .c(var1)
               .a()
         )
         / 90.0;
      return var2 * var2 * 4.5;
   }

   private final double a(
      IIIlIIlIIlIIlllllIIIIlllIllllllllIIIIlllIIlIIIllIlIIIIIlllIllIIllIlIlIlIIlIIIlIllIlll.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI var1,
      int var2
   ) {
      if (IlIIllIlIllIlIlllIIIIIllIIlIlllIlIIlllllIlIlIIlIIllIIIIIIlIlllIlIlIllIIlIlIlIlIlIIlII.llllIllIIlllIllIIlllIllIIIIlIlIIIIIllIIIlIlllIIllIIllllllIlIlllIIIllIlIIlIlIIllIIIIll.d() == null) {
         return Double.POSITIVE_INFINITY;
      }
      LocalPlayer player = this.a().player;
      if (player == null) {
         return Double.POSITIVE_INFINITY;
      }
      Vec3 origin = me.octo.client.utils.player.IIlllIlIIIlllllllIIlllllIIIlIIllIIlllIlllllIIlIllllIIlllIIllllIIlIlIllllIllIlllllIlll.a((Entity)player);
      if (origin == null) {
         return Double.POSITIVE_INFINITY;
      }
      ClientLevel level = this.a().level;
      if (level == null) {
         return Double.POSITIVE_INFINITY;
      }
      me.octo.client.utils.llIlllllllllllIlIIlIIIIlllIlllIIlIlllllIllIIIllIIlllIlIIlIlIlIlIIllllllIlllIIIlIlIllI.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll status = me.octo.client.utils.lIIllIlIIllIIIlIIlIIlIIllIIllIIIllIIIlIlIIlIlIlIlIlIllIllIlIIlIIIllIlIIIlIIlIIlIIIlII.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.g();
      if (status == null) {
         return Double.MAX_VALUE;
      }

      BlockState state = var1.b();
      Vec3 point = var1.c();
      boolean h = me.octo.client.utils.IIlIIIIlIIIIlllllIlIIlIIllIIlIIllllIlllIlIIlIIlIllIIIIlIlIllIlIIlIlIlIIlIIIIlllIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.h(state);
      boolean k = me.octo.client.utils.IIlIIIIlIIIIlllllIlIIlIIllIIlIIllllIlllIlIIlIIlIllIIIIlIlIllIlIIlIlIlIIlIIIIlllIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.k(state);
      double base = 20.0;
      double score;
      if (k && !this.lIlIllIIlIlIIIIlIIIllIIIIIIlIIlIIlIlIIllIIllllllIlIIIIIlllllIlIlIIIllIlIlIIlllllIllII && var2 < 10) {
         score = this.lIllIIllIIllIIIlIlIlIIlllllllIllIIllIlIlIIlIlIIlIIlllIIlIlIIlIllIlIllIllIIllIlllIIlII == IIlIIlIlIlIIIlIIIIIlIlllllIlIIIlllIllllIlIIlIlIIIllllIllIllllIlIlIIIlIIlIIlllllIIlIII.IIIIIIIIlIIIIIlIlllIllllIllllIlIlllIIllIIlllIIIlIIIlllIlIlIlIIlllIIlllIIIIIlIIIlIIllI.lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI ? base * 5.0 : base;
      } else if (me.octo.client.utils.IIlIIIIlIIIIlllllIlIIlIIllIIlIIllllIlllIlIIlIIlIllIIIIlIlIllIlIIlIlIlIIlIIIIlllIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.j(state)
         && this.lIllIIllIIllIIIlIlIlIIlllllllIllIIllIlIlIIlIlIIlIIlllIIlIlIIlIllIlIllIllIIllIlllIIlII != IIlIIlIlIlIIIlIIIIIlIlllllIlIIIlllIllllIlIIlIlIIIllllIllIllllIlIlIIIlIIlIIlllllIIlIII.IIIIIIIIlIIIIIlIlllIllllIllllIlIlllIIllIIlllIIIlIIIlllIlIlIlIIlllIIlllIIIIIlIIIlIIllI.lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI
         && this.lIllIIllIIllIIIlIlIlIIlllllllIllIIllIlIlIIlIlIIlIIlllIIlIlIIlIllIlIllIllIIllIlllIIlII != IIlIIlIlIlIIIlIIIIIlIlllllIlIIIlllIllllIlIIlIlIIIllllIllIllllIlIlIIIlIIlIIlllllIIlIII.IIIIIIIIlIIIIIlIlllIllllIllllIlIlllIIllIIlllIIIlIIIlllIlIlIlIIlllIIlllIIIIIlIIIlIIllI.IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll) {
         score = base;
      } else if (me.octo.client.utils.IIlIIIIlIIIIlllllIlIIlIIllIIlIIllllIlllIlIIlIIlIllIIIIlIlIllIlIIlIlIlIIlIIIIlllIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.i(state)
         && this.lIllIIllIIllIIIlIlIlIIlllllllIllIIllIlIlIIlIlIIlIIlllIIlIlIIlIllIlIllIllIIllIlllIIlII != IIlIIlIlIlIIIlIIIIIlIlllllIlIIIlllIllllIlIIlIlIIIllllIllIllllIlIlIIIlIIlIIlllllIIlIII.IIIIIIIIlIIIIIlIlllIllllIllllIlIlllIIllIIlllIIIlIIIlllIlIlIlIIlllIIlllIIIIIlIIIlIIllI.IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII
         && this.lIllIIllIIllIIIlIlIlIIlllllllIllIIllIlIlIIlIlIIlIIlllIIlIlIIlIllIlIllIllIIllIlllIIlII != IIlIIlIlIlIIIlIIIIIlIlllllIlIIIlllIllllIlIIlIlIIIllllIllIllllIlIlIIIlIIlIIlllllIIlIII.IIIIIIIIlIIIIIlIlllIllllIllllIlIlllIIllIIlllIIIlIIIlllIlIlIlIIlllIIlllIIIIIlIIIlIIllI.IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll) {
         score = base;
      } else if (h && this.lIllIIllIIllIIIlIlIlIIlllllllIllIIllIlIlIIlIlIIlIIlllIIlIlIIlIllIlIllIllIIllIlllIIlII != IIlIIlIlIlIIIlIIIIIlIlllllIlIIIlllIllllIlIIlIlIIIllllIllIllllIlIlIIIlIIlIIlllllIIlIII.IIIIIIIIlIIIIIlIlllIllllIllllIlIlllIIllIIlllIIIlIIIlllIlIlIlIIlllIIlllIIIIIlIIIlIIllI.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI) {
         score = base;
      } else {
         BlockPos pos = var1.a();
         if (!k && !this.llIlIIlIIIlIllIIlIIIIIllIIlllIIlIllIlllIIIllIlIlIlllIIlllIlIIIIIIIIIIIIlIlllllIlllIlI.contains(pos)) {
            if (this.llIlIIlIIIlIllIIlIIIIIllIIlllIIlIllIlllIIIllIlIlIlllIIlllIlIIIIIIIIIIIIlIlllllIlllIlI.isEmpty()) {
               this.IIIllIlIlIlIlIIIlIIIllllIlIlIIIIIIllIIIlllllIIlIlIIIlIlIlIlIlIlllllIllllllIlIlIIlIIll = point;
            } else {
               double weight = 1.0 / (this.llIlIIlIIIlIllIIlIIIIIllIIlllIIlIllIlllIIIllIlIlIlllIIlllIlIIIIIIIIIIIIlIlllllIlllIlI.size() + 1);
               Vec3 center = this.IIIllIlIlIlIlIIIlIIIllllIlIlIIIIIIllIIIlllllIIlIlIIIlIlIlIlIlIlllllIllllllIlIlIIlIIll.add(
                  weight * (point.x - this.IIIllIlIlIlIlIIIlIIIllllIlIlIIIIIIllIIIlllllIIlIlIIIlIlIlIlIlIlllllIllllllIlIlIIlIIll.x),
                  weight * (point.y - this.IIIllIlIlIlIlIIIlIIIllllIlIlIIIIIIllIIIlllllIIlIlIIIlIlIlIlIlIlllllIllllllIlIlIIlIIll.y),
                  weight * (point.z - this.IIIllIlIlIlIlIIIlIIIllllIlIlIIIIIIllIIIlllllIIlIlIIIlIlIlIlIlIlllllIllllllIlIlIIlIIll.z)
               );
               Intrinsics.checkNotNullExpressionValue(center, "add(...)");
               this.IIIllIlIlIlIlIIIlIIIllllIlIlIIIIIIllIIIlllllIIlIlIIIlIlIlIlIlIlllllIllllllIlIlIIlIIll = center;
            }
            this.llIlIIlIIIlIllIIlIIIIIllIIlllIIlIllIlllIIIllIlIlIlllIIlllIlIIIIIIIIIIIIlIlllllIlllIlI.add(pos);
         }
         score = k ? -100.0 : (me.octo.client.utils.IIlIIIIlIIIIlllllIlIIlIIllIIlIIllllIlllIlIIlIIlIllIIIIlIlIllIlIIlIlIlIIlIIIIlllIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.j(state) ? -5.0 : 0.0);
      }

      if (this.lIllIIllIIllIIIlIlIlIIlllllllIllIIllIlIlIIlIlIIlIIlllIIlIlIIlIllIlIllIllIIllIlllIIlII == IIlIIlIlIlIIIlIIIIIlIlllllIlIIIlllIllllIlIIlIlIIIllllIllIllllIlIlIIIlIIlIIlllllIIlIII.IIIIIIIIlIIIIIlIlllIllllIllllIlIlllIIllIIlllIIIlIIIlllIlIlIlIIlllIIlllIIIIIlIIIlIIllI.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI && me.octo.client.utils.IIlIIIIlIIIIlllllIlIIlIIllIIlIIllllIlllIlIIlIIlIllIIIIlIlIllIlIIlIlIlIIlIIIIlllIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.j(state)) {
         score += 16.0;
      }
      if (this.lIllIIllIIllIIIlIlIlIIlllllllIllIIllIlIlIIlIlIIlIIlllIIlIlIIlIllIlIllIllIIllIlllIIlII == IIlIIlIlIlIIIlIIIIIlIlllllIlIIIlllIllllIlIIlIlIIIllllIllIllllIlIlIIIlIIlIIlllllIIlIII.IIIIIIIIlIIIIIlIlllIllllIllllIlIlllIIllIIlllIIIlIIIlllIlIlIlIIlllIIlllIIIIIlIIIlIIllI.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI && me.octo.client.utils.IIlIIIIlIIIIlllllIlIIlIIllIIlIIllllIlllIlIIlIIlIllIIIIlIlIllIlIIlIlIlIIlIIIIlllIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.i(state)) {
         score += 10.0;
      }
      if (this.lIlIllIIlIlIIIIlIIIllIIIIIIlIIlIIlIlIIllIIllllllIlIIIIIlllllIlIlIIIllIlIlIIlllllIllII && k) {
         score -= 1000;
      }
      if (var1.a().getY() - origin.y >= 5.0 && me.octo.client.utils.lIllIIlIlIlIlllllIlIIIIlIIlllllllIlllIllIIIlllIIlIIlIllllllllIlIlIlllIlIIIIllIlIIIllI.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.a(point, origin, 0.5)) {
         score += base * 0.8;
      }
      IIIlIIlIIlIIlllllIIIIlllIllllllllIIIIlllIIlIIIllIlIIIIIlllIllIIllIlIlIlIIlIIIlIllIlll.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI previous = this.IIlllIllIIIIIIlIlIIIllIIlIlIllIIIIIIIIIIIIllIIIlIlllIIllIIllIIIllllIlIIllIlIIlIIIlIll;
      if (status.k() > 100 && previous != null) {
         if (me.octo.client.utils.IlIIIllIllIIIIIIIIllIIIIIlIlIIIlIllIlllIlIlIlIIIllIlIIIlIIlIlIllIllIIlllIlllIllllIlIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.b(previous.c(), point) < 3.0) {
            score += 1.5;
         }
         Iterable<BlockPos> nearby = me.octo.client.utils.lIllIIlIlIlIlllllIlIIIIlIIlllllllIlllIllIIIlllIIlIIlIllllllllIlIlIlllIlIIIIllIlIIIllI.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.a(var1.a(), 1, 1, 1);
         int count = 0;
         if (!(nearby instanceof Collection<?> collection && collection.isEmpty())) {
            for (BlockPos pos : nearby) {
               if (level.getBlockState(pos).is(Blocks.BEDROCK) && ++count < 0) {
                  CollectionsKt.throwCountOverflow();
               }
            }
         }
         score += count * 0.5;
      }
      if (this.IllIlIlIllIlllllIIIIIIIlIllIIllllIIIlIlllllIlIlIIIIlllIIllIIlIllllIlllIIIlIIIIIIlIIIl && !this.llIlIIlIIIlIllIIlIIIIIllIIlllIIlIllIlllIIIllIlIlIlllIIlllIlIIIIIIIIIIIIlIlllllIlllIlI.isEmpty()) {
         lllllIllIlIIllIIlIllllIlIIlIlllllIlIllllIIIlIllIlllllllllIllIIlllIIIIIlIllIIllllIlllI center = me.octo.client.utils.player.lIlIIIlIlIllllllIllllIIIIllIlllIIllIlllIlIIllIlllllllIllIIIIlIIIIIIIIllllIIIlllIlIlII.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.a(this.IIIllIlIlIlIlIIIlIIIllllIlIlIIIIIIllIIIlllllIIlIlIIIlIlIlIlIlIlllllIllllllIlIlIIlIIll);
         lllllIllIlIIllIIlIllllIlIIlIlllllIlIllllIIIlIllIlllllllllIllIIlllIIIIIlIllIIllllIlllI target = me.octo.client.utils.player.lIlIIIlIlIllllllIllllIIIIllIlllIIllIlllIlIIllIlllllllIllIIIIlIIIIIIIIllllIIIlllIlIlII.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.a(point);
         lllllIllIlIIllIIlIllllIlIIlIlllllIlIllllIIIlIllIlllllllllIllIIlllIIIIIlIllIIllllIlllI delta = me.octo.client.utils.player.lIlIIIlIlIllllllIllllIIIIllIlllIIllIlllIlIIllIlllllllIllIIIIlIIIIIIIIllllIIIlllIlIlII.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.b(target);
         lllllIllIlIIllIIlIllllIlIIlIlllllIlIllllIIIlIllIlllllllllIllIIlllIIIIIlIllIIllllIlllI left = new lllllIllIlIIllIIlIllllIlIIlIlllllIlIllllIIIlIllIlllllllllIllIIlllIIIIIlIllIIllllIlllI(me.octo.client.utils.player.lIlIIIlIlIllllllIllllIIIIllIlllIIllIlllIlIIllIlllllllIllIIIIlIIIIIIIIllllIIIlllIlIlII.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.c(center.a() - 67.5F), 0.0F);
         lllllIllIlIIllIIlIllllIlIIlIlllllIlIllllIIIlIllIlllllllllIllIIlllIIIIIlIllIIllllIlllI right = new lllllIllIlIIllIIlIllllIlIIlIlllllIlIllllIIIlIllIlllllllllIllIIlllIIIIIlIllIIllllIlllI(me.octo.client.utils.player.lIlIIIlIlIllllllIllllIIIIllIlllIIllIlllIlIIllIlllllllIllIIIIlIIIIIIIIllllIIIlllIlIlII.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.c(center.a() + 67.5F), 0.0F);
         boolean negative = delta.a() < 0.0F;
         float end = delta.a();
         float offset = 0.0F;
         while ((offset < end && !negative) || (offset > end && negative)) {
            me.octo.client.utils.player.lIlIIIlIlIllllllIllllIIIIllIlllIIllIlllIlIIllIlllllllIllIIIIlIIIIIIIIllllIIIlllIlIlII rotation = me.octo.client.utils.player.lIlIIIlIlIllllllIllllIIIIllIlllIIllIlllIlIIllIlllllllIllIIIIlIIIIIIIIllllIIIlllIlIlII.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI;
            LocalPlayer current = this.a().player;
            Intrinsics.checkNotNull(current);
            lllllIllIlIIllIIlIllllIlIIlIlllllIlIllllIIIlIllIlllllllllIllIIlllIIIIIlIllIIllllIlllI angle = new lllllIllIlIIllIIlIllllIlIIlIlllllIlIllllIIIlIllIlllllllllIllIIlllIIIIIlIllIIllllIlllI(rotation.c(current.getYRot() + offset), 0.0F);
            lllllIllIlIIllIIlIllllIlIIlIlllllIlIllllIIIlIllIlllllllllIllIIlllIIIIIlIllIIllllIlllI lower = me.octo.client.utils.player.lIlIIIlIlIllllllIllllIIIIllIlllIIllIlllIlIIllIlllllllIllIIIIlIIIIIIIIllllIIIlllIlIlII.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.a(angle, left);
            lllllIllIlIIllIIlIllllIlIIlIlllllIlIllllIIIlIllIlllllllllIllIIlllIIIIIlIllIIllllIlllI upper = me.octo.client.utils.player.lIlIIIlIlIllllllIllllIIIIllIlllIIllIlllIlIIllIlllllllIllIIIIlIIIIIIIIllllIIIlllIlIlII.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.a(angle, right);
            if (lower.a() > 0.0F && upper.a() < 0.0F) {
               score += 50.0;
               break;
            }
            if (negative) {
               offset -= 3.0F;
            } else {
               offset += 3.0F;
            }
         }
      }
      score += me.octo.client.utils.IlIIIllIllIIIIIIIIllIIIIIlIlIIIlIllIlllIlIlIlIIIllIlIIIlIIlIlIllIllIIlllIlllIllllIlIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.b(point, true);
      score += me.octo.client.utils.player.lIlIIIlIlIllllllIllllIIIIllIlllIIllIlllIlIIllIlllllllIllIIIIlIIIIIIIIllllIIIlllIlIlII.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.d(point) * 0.2;
      score += this.l(point);
      score += this.d(var1);
      return score;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   private final List<BlockPos> e(List<? extends BlockPos> var1) {
      int var15 = 0; // PX-FIX
      String var10000 = IlIIllIlIllIlIlllIIIIIllIIlIlllIlIIlllllIlIlIIlIIllIIIIIIlIlllIlIlIllIIlIlIlIlIlIIlII.llllIllIIlllIllIIlllIllIIIIlIlIIIIIllIIIlIlllIIllIIllllllIlIlllIIIllIlIIlIlIIllIIIIll.d();
      HashSet var3 = new HashSet();
      String var2 = var10000;

      label105:
      for (BlockPos var5 : var1) {
         int var6 = -this.lIIIlIlIlIllllIllIIIIIlIlIllIIIIlIlIllllIIllllIIIlIllllIllIlIlIlllIllIlIIlIIIlIIIIlIl;
         int var7 = this.lIIIlIlIlIllllIllIIIIIlIlIllIIIIlIlIllllIIllllIIIlIllllIllIlIlIlllIllIlIIlIIIlIIIIlIl;

         while (true) {
            int var14 = var6;
            if (var2 != null) {
               if (var6 > var7) {
                  break;
               }

               var14 = -this.lIIIlIlIlIllllIllIIIIIlIlIllIIIIlIlIllllIIllllIIIlIllllIllIlIlIlllIllIlIIlIIIlIIIIlIl;
            }

            while (true) {
               int var10001;
               label115: {
                  int var8 = var14;
                  int var9 = this.lIIIlIlIlIllllIllIIIIIlIlIllIIIIlIlIllllIIllllIIIlIllllIllIlIlIlllIllIlIIlIIIlIIIIlIl;
                  if (var8 <= var9) {
                     do {
                        int var10 = -this.lIIIlIlIlIllllIllIIIIIlIlIllIIIIlIlIllllIIllllIIIlIllllIllIlIlIlllIllIlIIlIIIlIIIIlIl;
                        int var11 = this.lIIIlIlIlIllllIllIIIIIlIlIllIIIIlIlIllllIIllllIIIlIllllIllIlIlIlllIllIlIIlIIIlIIIIlIl;
                        var15 = var10;
                        var10001 = var11;
                        if (var2 == null) {
                           break label115;
                        }

                        label116: {
                           if (var10 <= (((var11 != 0) ? 1 : 0))) {
                              do {
                                 BlockPos var16 = var5.offset(var8, var6, var10);
                                 short var10002 = 23067;
                                 short var10003 = 1309;
                                 Intrinsics.checkNotNullExpressionValue(var16, "offset(...)");
                                 BlockPos var12 = var16;
                                 var15 = ((var3.contains(var12)) ? 1 : 0);
                                 if (var2 == null) {
                                    var10001 = var9;
                                    break label116;
                                 }

                                 if ((var15 != 0)) {
                                    ClientLevel var17 = this.a().level;
                                    Intrinsics.checkNotNull(var17);
                                    BlockState var18 = var17.getBlockState(var12);
                                    var10002 = 23068;
                                    var10003 = 31569;
                                    Intrinsics.checkNotNullExpressionValue(var18, "getBlockState(...)");
                                    BlockState var13 = var18;
                                    var15 = ((me.octo.client.utils.IIlIIIIlIIIIlllllIlIIlIIllIIlIIllllIlllIlIIlIIlIllIIIIlIlIllIlIIlIlIlIIlIIIIlllIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl
                                       .p(var13)) ? 1 : 0);
                                    label88:
                                    if (var2 != null) {
                                       label86:
                                       if (var2 != null) {
                                          if ((var15 != 0)) {
                                             boolean var19 = me.octo.client.utils.IIlIIIIlIIIIlllllIlIIlIIllIIlIIllllIlllIlIIlIIlIllIIIIlIlIllIlIIlIlIlIIlIIIIlllIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl
                                                .k(var13);
                                             if (var2 == null) {
                                                break label86;
                                             }

                                             if (!var19) {
                                                var15 = ((var13.is(Blocks.BEDROCK)) ? 1 : 0);
                                                if (var2 == null) {
                                                   break label88;
                                                }

                                                if ((var15 != 0)) {
                                                   var15 = var10;
                                                   break label88;
                                                }
                                             }
                                          }

                                          var3.add(var12);
                                       }

                                       var15 = var10;
                                    }
                                 } else {
                                    var15 = var10;
                                 }

                                 var10001 =((Integer)( var11));
                                 if (var2 == null) {
                                    break label116;
                                 }

                                 if (var15 == var11) {
                                    break;
                                 }

                                 var10++;
                              } while (var2 != null);
                           }

                           var15 = var8;
                           var10001 = var9;
                        }

                        if (var2 == null) {
                           break label115;
                        }

                        if (var15 == var10001) {
                           break;
                        }

                        var8++;
                     } while (var2 != null);
                  }

                  var15 = var6;
                  var10001 = var7;
               }

               if (var15 == var10001) {
                  continue label105;
               }

               var6++;
               if (var2 == null) {
                  break;
               }

               if (var2 == null) {
                  return CollectionsKt.toList(var3);
               }

               var14 = -this.lIIIlIlIlIllllIllIIIIIlIlIllIIIIlIlIllllIIllllIIIlIllllIllIlIlIlllIllIlIIlIIIlIIIIlIl;
            }
         }
      }

      return CollectionsKt.toList(var3);
   }

   @Override
   public void c(@NotNull BlockPos var1) {
      String var10000 = IlIIllIlIllIlIlllIIIIIllIIlIlllIlIIlllllIlIlIIlIIllIIIIIIlIlllIlIlIllIIlIlIlIlIlIIlII.llllIllIIlllIllIIlllIllIIIIlIlIIIIIllIIIlIlllIIllIIllllllIlIlllIIIllIlIIlIlIIllIIIIll.d();
      short var10002 = 23054;
      short var10003 = 22164;
      Intrinsics.checkNotNullParameter(var1, "pos");
      List var3 = me.octo.client.utils.lIllIIlIlIlIlllllIlIIIIlIIlllllllIlllIllIIIlllIIlIIlIllllllllIlIlIlllIlIIIIllIlIIIllI.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI
         .a(
            0.5,
            3.0,
            me.octo.client.utils.lIllIIlIlIlIlllllIlIIIIlIIlllllllIlllIllIIIlllIIlIIlIllllllllIlIlIlllIlIIIIllIlIIIllI.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI
               .g(var1),
            var1
         );
      String var2 = var10000;
      IIlIIlIlIlIIIlIIIIIlIlllllIlIIIlllIllllIlIIlIlIIIllllIllIllllIlIlIIIlIIlIIlllllIIlIII var15 = this;
      List var10001;
      if (!this.IIIIlllIIlIIIIIlIIlIlIllIlIIIIlIllIllIlIlIIIlIIIIIIllIIIIllIllllllllIlllllIIllllIlIll) {
         Iterable var4 = var3;
         boolean var5 = false;
         var var7 = new ArrayList(CollectionsKt.collectionSizeOrDefault(var4, 10));
         boolean var8 = false;

         for (Object var10 : var4) {
            BlockPos var11 = (BlockPos)var10;
            boolean var12 = false;
            var7.add(new Vec3(var11).add(0.5, 1.0, 0.5).add(this.g()));
            if (var2 == null) {
               return;
            }

            if (var2 == null) {
               break;
            }
         }

         var10001 = var7;
         var15 = this;
      } else {
         var10001 = CollectionsKt.listOf(
            me.octo.client.utils.player.IllIIlIIIIlIIIlIlIlllllIIIIlllllIlIllIllIIllIIlllIllllIIIlIIIllIIlIIIIllIlIlIIIlllIll.w().add(this.g())
         );
      }

      var15.lIlllIllllllIlIIlIllIlIllIlIIlIIlIlllIlIIllIlIIIIIlIlIIIIllllIIIIllIllIllIllIlIIIIIII = var10001;
      this.llIIIllllIIIIIIIllIIIlIIlIIIIllIllIlIIllIIIIllllIlIlIllIlIlIllIlIlIIIlllllIIlIIIIIIIl = this.e(var3);
      this.IIlllIllIIIIIIlIlIIIllIIlIlIllIIIIIIIIIIIIllIIIlIlllIIllIIllIIIllllIlIIllIlIIlIIIlIll = null;
      Vec3 var16 = Vec3.ZERO;
      var10003 = 23051;
      short var10004 = 12122;
      Intrinsics.checkNotNullExpressionValue(Vec3.ZERO, "ZERO");
      this.IIIllIlIlIlIlIIIlIIIllllIlIlIIIIIIllIIIlllllIIlIlIIIlIlIlIlIlIlllllIllllllIlIlIIlIIll = var16;
      this.llIlIIlIIIlIllIIlIIIIIllIIlllIIlIllIlllIIIllIlIlIlllIIlllIlIIIIIIIIIIIIlIlllllIlllIlI.clear();
      this.IllIlIlIllIlllllIIIIIIIlIllIIllllIIIlIlllllIlIlIIIIlllIIllIIlIllllIlllIIIlIIIIIIlIIIl = false;
      this.IIIIIlIllIIIlIllIIIIIIlIlIlllIllIlIlIllIlIlIIlIlIIlIlIIllIIIlIlIlIIIlllIIIIllIlIIlIll.clear();
      this.llllIllIllllIIIlIIIlIIIIIIlIIIIIIlllIIllIllIIlIlIIllIlIIlIIlIlllllIllIIlIIllIlIllllII = null;
      this.IlllIllllllIIIlIlIlllIlIIlIIIIlIlIIIllllIlllIlIlllIlllIllIIIIlIIllIIIIlIllIIlllllllII = null;
      this.IlIIlIlIllIlIlIIlIIIlllIlIIIlIlIllllIllIIlIIIlIIlllIIIIlllIIlllIllIIlIIlIlIIllIlIllII = false;
      this.IIllllIIIlllIIIIIIIIIIlllIlIIlllIllIlIIlIlIlIIllllIlIlllIlIlIllIlIlllIlIIlIIIlIllIlIl = 0L;
      this.IIIlIIIlIllIIIllIllIIlIlIlIIllIIllIIIlIIIlIIlllIIIlllIIIIIIIlIlIlIlIIlIlIIlllIIIllIll = null;
      Vec3 var17 = Vec3.ZERO;
      var10003 = 23051;
      var10004 = 12122;
      Intrinsics.checkNotNullExpressionValue(Vec3.ZERO, "ZERO");
      this.IlIllllIlIIIIlIIIIIIllIlIllIlIlIIllIlIIlllIIllllllIIIIlIlIlIIlIIlIlIlIlIlIIIIIlllIIlI = var17;
      this.IIIlIIIlIlllIIllIlIllllIIlIllIllIIIIIIllIlllIlIllllIIllllIIIIlIllIlIlllIIlIlIIllIIIlI = null;
      this.IllllllIlIIlIIIlIIlIllIllllIIlIlllllIlIIIllIIIIIIllIllIIllllllllIllIllIIlIIIIIIIlIlIl = true;
      this.lIIIllIIIIlllllllllllllllllllIIlIIIIIlIIllIIlIIlIllIIllllIIIIlllIlIlIlllllIIIIlIlIIIl = 0L;
      this.IllllIllIlIIIllIlIIlIIllllIllIIllllIIIllIllIIllllIIllIlIlllllIlIlIIIIIllllIIlIlIIllIl.f();
      super.c(var1);
   }

   private static final boolean a(Vec3 eye, BlockPos target, Vec3 point) {
      String guard = IlIIllIlIllIlIlllIIIIIllIIlIlllIlIIlllllIlIlIIlIIllIIIIIIlIlllIlIlIllIIlIlIlIlIlIIlII.llllIllIIlllIllIIlllIllIIIIlIlIIIIIllIIIlIlllIIllIIllllllIlIlllIIIllIlIIlIlIIllIIIIll.d();
      var hit = me.octo.client.utils.llIIlIllllIllllIlIIIlllIllllIlllIlIllIIIIlIlIlllIIIllIIlllIIllllIlllIIIllIlIIIIIIIlll.a(me.octo.client.utils.llIIlIllllIllllIlIIIlllIllllIlllIlIllIIIIlIlIlllIIIllIIlllIIllllIlllIIIllIlIIIIIIIlll.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl, point, eye.distanceTo(point) + 0.5, null, null, 12, null);
      return (guard == null || hit.b() == me.octo.client.utils.llIIlIllllIllllIlIIIlllIllllIlllIlIllIIIIlIlIlllIIIllIIlllIIllllIlllIIIllIlIIIIIIIlll.IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII) && Intrinsics.areEqual(hit.c(), target);
   }

   private static final Boolean a(ClientLevel var0, BlockPos var1, BlockPos var2) {
      short var10001 = 23066;
      short var10002 = 22438;
      Intrinsics.checkNotNullParameter(var2, "it");
      return var0.getBlockState(var1).isAir();
   }

   private static final Boolean a(Function1 var0, Object var1) {
      return (Boolean)var0.invoke(var1);
   }

   private static final Integer a(BlockPos var0, HashMap var1, ClientLevel var2, BlockPos var3) {
      Intrinsics.checkNotNullParameter(var3, "it");
      int count = 0;
      if (IlIIllIlIllIlIlllIIIIIllIIlIlllIlIIlllllIlIlIIlIIllIIIIIIlIlllIlIlIllIIlIlIlIlIlIIlII.llllIllIIlllIllIIlllIllIIIIlIlIIIIIllIIIlIlllIIllIIllllllIlIlllIIIllIlIIlIlIIllIIIIll.d() == null) {
         return -1;
      }
      for (int dx = -1; dx < 2; dx++) {
         for (int dz = -1; dz < 2; dz++) {
            BlockPos pos = var0.offset(dx, 0, dz);
            Intrinsics.checkNotNullExpressionValue(pos, "offset(...)");
            Function1<BlockPos, Boolean> air = key -> a(var2, pos, key);
            java.util.function.Function<Object, Boolean> lookup = key -> a(air, key);
            if (!(Boolean)var1.computeIfAbsent(pos, lookup)) {
               count++;
            }
         }
      }
      return count;
   }

   private static final Integer b(Function1 var0, Object var1) {
      return (Integer)var0.invoke(var1);
   }

   private static final Unit a(IIlIIlIlIlIIIlIIIIIlIlllllIlIIIlllIllllIlIIlIlIIIllllIllIllllIlIlIIIlIIlIIlllllIIlIII var0, List var1, List var2, HashSet var3) {
      try {
         var0.IIIlIIIlIlllIIllIlIllllIIlIllIllIIIIIIllIlllIlIllllIIllllIIIIlIllIlIlllIIlIlIIllIIIlI = var0.a(var1, var2, var3);
      } catch (Throwable var7) {
      } finally {
         var0.lIllIIIllllllIIIIllIIlIllIlllllIIIIlIIlIIIlllIIIIlIIllIlIllllIlIIIlIIlllllllllllIIllI.set(false);
      }

      return Unit.INSTANCE;
   }

   public static final double a(IIlIIlIlIlIIIlIIIIIlIlllllIlIIIlllIllllIlIIlIlIIIllllIllIllllIlIlIIIlIIlIIlllllIIlIII var0, IIIlIIlIIlIIlllllIIIIlllIllllllllIIIIlllIIlIIIllIlIIIIIlllIllIIllIlIlIlIIlIIIlIllIlll.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI var1) {
      return var0.d(var1);
   }

   public static final double a(IIlIIlIlIlIIIlIIIIIlIlllllIlIIIlllIllllIlIIlIlIIIllllIllIllllIlIlIIIlIIlIIlllllIIlIII var0, IIIlIIlIIlIIlllllIIIIlllIllllllllIIIIlllIIlIIIllIlIIIIIlllIllIIllIlIlIlIIlIIIlIllIlll.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI var1, int var2) {
      return var0.a(var1, var2);
   }

   public static final double a(IIlIIlIlIlIIIlIIIIIlIlllllIlIIIlllIllllIlIIlIlIIIllllIllIllllIlIlIIIlIIlIIlllllIIlIII var0, Vec3 var1) {
      return var0.l(var1);
   }

   public static final double a(IIlIIlIlIlIIIlIIIIIlIlllllIlIIIlllIllllIlIIlIlIIIllllIllIllllIlIlIIIlIIlIIlllllIIlIII var0, Vec3 var1, Vec3 var2, Vec3 var3) {
      return var0.a(var1, var2, var3);
   }

   public static final int b(HashMap var0, HashMap var1, ClientLevel var2, BlockPos var3) {
      return a(var0, var1, var2, var3);
   }

   private static final int a(HashMap<BlockPos, Integer> var0, HashMap<BlockPos, Boolean> var1, ClientLevel var2, BlockPos var3) {
      Function1<BlockPos, Integer> count = key -> a(var3, var1, var2, key);
      java.util.function.Function<Object, Integer> lookup = key -> b(count, key);
      Object var10000 = var0.computeIfAbsent(var3, lookup);
      Intrinsics.checkNotNullExpressionValue(var10000, "computeIfAbsent(...)");
      return ((Number)var10000).intValue();
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static {
      char[] var20 = null; // PX-FIX
   pxClinit: {
      String[] var5 = new String[28];
      int var3 = 0;
      String var2 = "IXb\bðxq6\u0094s\r~\u0002ÚY\u0007 \u000b\u009cñ\u000bM\u008d\u0005ìU£\u0091ª\u0004EK\u00ad2\u0004\u0019Ó&!\b\u0096×½Ã\rÍ>©\u0014\"^`ÀÅ¤\\õ\u001fÙÒ]§\u0082\u009bàáæ\u0085¨\u0017ì)Ê¿NÃµÉâí\u0095¹\u009a\u0084\u000bãf\u0007Yy\u0016\u00ad\u0094\u000f>~ãÄ¯>HØ\u008fÍÚ¾îHÍ\u000b\u0086,r¥ýk\u0004k¸î,\u000fl_ªäë¹\u0004Èv|¼V\"UT\u0005\u001b']ßu\u0017Z{\u001cõ\u0094\u008aîà\u0089Èø\u001d7\u0010¾qÐU\u008f3ÌäÏ\nx\u0006\u000b\u009f\u008bï\u009c,m\u0001\nð\u001a\bþêH¨gØX\u0013ÿ2óý\u0081ç'¡þñ\u0080\u0000\u0004\u0083\u001f1\u0089 \u0001\u0012ü\\&ù.ì\u001d¦Äà9î¹U\u0002\u0092Ãi\b\u00adÒ\fB)ýº¯\u0002Ö6\u000b_bIl\u009aRèL%\n\u009f\u0012ì\u008d$Ãn«\u0015NÅý\u0019M½!\u0082\u001cÓ¸\r;9^që\u0003x\u008b\u0013ã\u0098Åg\b\u0097#K|Á:§W\u000f6\u0085^¶SñÝ\u0093:\\\u008b Ä\u009b\u0088";
      int var4 = "IXb\bðxq6\u0094s\r~\u0002ÚY\u0007 \u000b\u009cñ\u000bM\u008d\u0005ìU£\u0091ª\u0004EK\u00ad2\u0004\u0019Ó&!\b\u0096×½Ã\rÍ>©\u0014\"^`ÀÅ¤\\õ\u001fÙÒ]§\u0082\u009bàáæ\u0085¨\u0017ì)Ê¿NÃµÉâí\u0095¹\u009a\u0084\u000bãf\u0007Yy\u0016\u00ad\u0094\u000f>~ãÄ¯>HØ\u008fÍÚ¾îHÍ\u000b\u0086,r¥ýk\u0004k¸î,\u000fl_ªäë¹\u0004Èv|¼V\"UT\u0005\u001b']ßu\u0017Z{\u001cõ\u0094\u008aîà\u0089Èø\u001d7\u0010¾qÐU\u008f3ÌäÏ\nx\u0006\u000b\u009f\u008bï\u009c,m\u0001\nð\u001a\bþêH¨gØX\u0013ÿ2óý\u0081ç'¡þñ\u0080\u0000\u0004\u0083\u001f1\u0089 \u0001\u0012ü\\&ù.ì\u001d¦Äà9î¹U\u0002\u0092Ãi\b\u00adÒ\fB)ýº¯\u0002Ö6\u000b_bIl\u009aRèL%\n\u009f\u0012ì\u008d$Ãn«\u0015NÅý\u0019M½!\u0082\u001cÓ¸\r;9^që\u0003x\u008b\u0013ã\u0098Åg\b\u0097#K|Á:§W\u000f6\u0085^¶SñÝ\u0093:\\\u008b Ä\u009b\u0088"
         .length();
      char var1 = 3;
      int var8 = -1;

      label52:
      while (true) {
         byte var10000 = 37;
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
                     case 0 -> 92;
                     case 1 -> 16;
                     case 2 -> 76;
                     case 3 -> 122;
                     case 4 -> 116;
                     case 5 -> 120;
                     default -> 85;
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
                     d = new String[28];
                     IIlIIIIlllIlIIIlllllllIIIIllIllIIlIIllIlIlllIlIlllIIlllIlIllIllIIIIIIIlllIlIlllllIIII = new IIlIIlIlIlIIIlIIIIIlIlllllIlIIIlllIllllIlIIlIlIIIllllIllIllllIlIlIIIlIIlIIlllllIIlIII.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll((kotlin.jvm.internal.DefaultConstructorMarker) null);
                     lIIIIIIIlllIlllIlIIlIIlIlIllIIIIIIllllIlIlllIIIlIlIIIlIlllllllllIIIlIlllIIIIIllllllIl = CollectionsKt.listOf(RemotePlayer.class);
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

                  var2 = "\u000b\u009aÈce:§6\u009faT\u0006H)\u0097®\\>";
                  var4 = "\u000b\u009aÈce:§6\u009faT\u0006H)\u0097®\\>".length();
                  var1 = 11;
                  var8 = -1;
            }

            var10000 = 23;
            var10001 = var2.substring(++var8, var8 + var1);
            var10002 = 0;
         }
      }
   }
}

   private static String b(int var0, int var1) {
      int var2 = (var0 ^ 23054) & 65535;
      if (d[var2] == null) {
         char[] var3 = c[var2].toCharArray();

         short var4 = switch (var3[0] & 0xFF) {
            case 0 -> 155;
            case 1 -> 166;
            case 2 -> 2;
            case 3 -> 242;
            case 4 -> 219;
            case 5 -> 45;
            case 6 -> 76;
            case 7 -> 57;
            case 8 -> 235;
            case 9 -> 167;
            case 10 -> 250;
            case 11 -> 32;
            case 12 -> 134;
            case 13 -> 105;
            case 14 -> 64;
            case 15 -> 107;
            case 16 -> 172;
            case 17 -> 226;
            case 18 -> 207;
            case 19 -> 231;
            case 20 -> 102;
            case 21 -> 93;
            case 22 -> 106;
            case 23 -> 190;
            case 24 -> 10;
            case 25 -> 73;
            case 26 -> 49;
            case 27 -> 58;
            case 28 -> 68;
            case 29 -> 198;
            case 30 -> 147;
            case 31 -> 176;
            case 32 -> 159;
            case 33 -> 29;
            case 34 -> 96;
            case 35 -> 236;
            case 36 -> 238;
            case 37 -> 9;
            case 38 -> 212;
            case 39 -> 56;
            case 40 -> 118;
            case 41 -> 152;
            case 42 -> 16;
            case 43 -> 0;
            case 44 -> 251;
            case 45 -> 195;
            case 46 -> 41;
            case 47 -> 120;
            case 48 -> 84;
            case 49 -> 25;
            case 50 -> 132;
            case 51 -> 103;
            case 52 -> 187;
            case 53 -> 38;
            case 54 -> 123;
            case 55 -> 47;
            case 56 -> 18;
            case 57 -> 75;
            case 58 -> 23;
            case 59 -> 104;
            case 60 -> 244;
            case 61 -> 252;
            case 62 -> 156;
            case 63 -> 121;
            case 64 -> 199;
            case 65 -> 183;
            case 66 -> 233;
            case 67 -> 7;
            case 68 -> 192;
            case 69 -> 130;
            case 70 -> 157;
            case 71 -> 223;
            case 72 -> 158;
            case 73 -> 142;
            case 74 -> 116;
            case 75 -> 80;
            case 76 -> 33;
            case 77 -> 28;
            case 78 -> 161;
            case 79 -> 90;
            case 80 -> 171;
            case 81 -> 148;
            case 82 -> 71;
            case 83 -> 83;
            case 84 -> 237;
            case 85 -> 112;
            case 86 -> 247;
            case 87 -> 144;
            case 88 -> 217;
            case 89 -> 34;
            case 90 -> 129;
            case 91 -> 72;
            case 92 -> 229;
            case 93 -> 135;
            case 94 -> 240;
            case 95 -> 5;
            case 96 -> 200;
            case 97 -> 202;
            case 98 -> 196;
            case 99 -> 21;
            case 100 -> 79;
            case 101 -> 86;
            case 102 -> 88;
            case 103 -> 191;
            case 104 -> 234;
            case 105 -> 184;
            case 106 -> 114;
            case 107 -> 253;
            case 108 -> 70;
            case 109 -> 4;
            case 110 -> 30;
            case 111 -> 82;
            case 112 -> 239;
            case 113 -> 69;
            case 114 -> 145;
            case 115 -> 169;
            case 116 -> 113;
            case 117 -> 182;
            case 118 -> 205;
            case 119 -> 208;
            case 120 -> 189;
            case 121 -> 43;
            case 122 -> 13;
            case 123 -> 35;
            case 124 -> 50;
            case 125 -> 216;
            case 126 -> 12;
            case 127 -> 66;
            case 128 -> 213;
            case 129 -> 48;
            case 130 -> 153;
            case 131 -> 188;
            case 132 -> 61;
            case 133 -> 111;
            case 134 -> 97;
            case 135 -> 245;
            case 136 -> 40;
            case 137 -> 17;
            case 138 -> 109;
            case 139 -> 218;
            case 140 -> 81;
            case 141 -> 220;
            case 142 -> 24;
            case 143 -> 178;
            case 144 -> 94;
            case 145 -> 31;
            case 146 -> 141;
            case 147 -> 255;
            case 148 -> 36;
            case 149 -> 177;
            case 150 -> 186;
            case 151 -> 20;
            case 152 -> 180;
            case 153 -> 181;
            case 154 -> 254;
            case 155 -> 162;
            case 156 -> 52;
            case 157 -> 126;
            case 158 -> 139;
            case 159 -> 8;
            case 160 -> 78;
            case 161 -> 173;
            case 162 -> 201;
            case 163 -> 27;
            case 164 -> 197;
            case 165 -> 154;
            case 166 -> 128;
            case 167 -> 99;
            case 168 -> 91;
            case 169 -> 46;
            case 170 -> 133;
            case 171 -> 149;
            case 172 -> 55;
            case 173 -> 110;
            case 174 -> 136;
            case 175 -> 224;
            case 176 -> 6;
            case 177 -> 204;
            case 178 -> 246;
            case 179 -> 211;
            case 180 -> 85;
            case 181 -> 215;
            case 182 -> 53;
            case 183 -> 232;
            case 184 -> 164;
            case 185 -> 174;
            case 186 -> 39;
            case 187 -> 15;
            case 188 -> 165;
            case 189 -> 115;
            case 190 -> 122;
            case 191 -> 230;
            case 192 -> 22;
            case 193 -> 146;
            case 194 -> 137;
            case 195 -> 227;
            case 196 -> 203;
            case 197 -> 193;
            case 198 -> 95;
            case 199 -> 98;
            case 200 -> 108;
            case 201 -> 125;
            case 202 -> 168;
            case 203 -> 26;
            case 204 -> 77;
            case 205 -> 44;
            case 206 -> 124;
            case 207 -> 210;
            case 208 -> 117;
            case 209 -> 160;
            case 210 -> 143;
            case 211 -> 100;
            case 212 -> 101;
            case 213 -> 151;
            case 214 -> 225;
            case 215 -> 127;
            case 216 -> 170;
            case 217 -> 228;
            case 218 -> 194;
            case 219 -> 163;
            case 220 -> 11;
            case 221 -> 214;
            case 222 -> 1;
            case 223 -> 65;
            case 224 -> 241;
            case 225 -> 138;
            case 226 -> 14;
            case 227 -> 42;
            case 228 -> 222;
            case 229 -> 119;
            case 230 -> 54;
            case 231 -> 185;
            case 232 -> 51;
            case 233 -> 209;
            case 234 -> 89;
            case 235 -> 19;
            case 236 -> 60;
            case 237 -> 63;
            case 238 -> 221;
            case 239 -> 3;
            case 240 -> 67;
            case 241 -> 74;
            case 242 -> 62;
            case 243 -> 249;
            case 244 -> 179;
            case 245 -> 206;
            case 246 -> 37;
            case 247 -> 59;
            case 248 -> 92;
            case 249 -> 87;
            case 250 -> 248;
            case 251 -> 131;
            case 252 -> 150;
            case 253 -> 140;
            case 254 -> 243;
            default -> 175;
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

   public static enum IIIIIIIIlIIIIIlIlllIllllIllllIlIlllIIllIIlllIIIlIIIlllIlIlIlIIlllIIlllIIIIIlIIIlIIllI {
      IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl("NONE"),
      lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI("GRAY"),
      IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII("GREEN"),
      IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI("BLUE"),
      IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll("GRAY_GREEN");
      private static IIlIIlIlIlIIIlIIIIIlIlllllIlIIIlllIllllIlIIlIlIIIllllIllIllllIlIlIIIlIIlIIlllllIIlIII.IIIIIIIIlIIIIIlIlllIllllIllllIlIlllIIllIIlllIIIlIIIlllIlIlIlIIlllIIlllIIIIIlIIIlIIllI[] lIlIIllIIIIIIIIlIllIllIllIIIlIlllIlIlIllIlIIlllIllIIIllllllIlIlIIlIIIllIIIlIIlIIIIlll = { IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl, lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI, IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII, IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI, IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll };

      @NotNull
      public static IIlIIlIlIlIIIlIIIIIlIlllllIlIIIlllIllllIlIIlIlIIIllllIllIllllIlIlIIIlIIlIIlllllIIlIII.IIIIIIIIlIIIIIlIlllIllllIllllIlIlllIIllIIlllIIIlIIIlllIlIlIlIIlllIIlllIIIIIlIIIlIIllI.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl;
      @NotNull
      private final String lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII;

      private IIIIIIIIlIIIIIlIlllIllllIllllIlIlllIIllIIlllIIIlIIIlllIlIlIlIIlllIIlllIIIIIlIIIlIIllI(String var3) {
         this.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII = var3;
      }

      @NotNull
      public final String a() {
         return this.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII;
      }

      public static IIlIIlIlIlIIIlIIIIIlIlllllIlIIIlllIllllIlIIlIlIIIllllIllIllllIlIlIIIlIIlIIlllllIIlIII.IIIIIIIIlIIIIIlIlllIllllIllllIlIlllIIllIIlllIIIlIIIlllIlIlIlIIlllIIlllIIIIIlIIIlIIllI[] b() {
         return (IIlIIlIlIlIIIlIIIIIlIlllllIlIIIlllIllllIlIIlIlIIIllllIllIllllIlIlIIIlIIlIIlllllIIlIII.IIIIIIIIlIIIIIlIlllIllllIllllIlIlllIIllIIlllIIIlIIIlllIlIlIlIIlllIIlllIIIIIlIIIlIIllI[])lIlIIllIIIIIIIIlIllIllIllIIIlIlllIlIlIllIlIIlllIllIIIllllllIlIlIIlIIIllIIIlIIlIIIIlll.clone();
      }

      public static IIlIIlIlIlIIIlIIIIIlIlllllIlIIIlllIllllIlIIlIlIIIllllIllIllllIlIlIIIlIIlIIlllllIIlIII.IIIIIIIIlIIIIIlIlllIllllIllllIlIlllIIllIIlllIIIlIIIlllIlIlIlIIlllIIlllIIIIIlIIIlIIllI[] d() {
         return new IIlIIlIlIlIIIlIIIIIlIlllllIlIIIlllIllllIlIIlIlIIIllllIllIllllIlIlIIIlIIlIIlllllIIlIII.IIIIIIIIlIIIIIlIlllIllllIllllIlIlllIIllIIlllIIIlIIIlllIlIlIlIIlllIIlllIIIIIlIIIlIIllI[]{
            IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl,
            lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI,
            IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII,
            IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI,
            IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll
         };
      }

      public static IIlIIlIlIlIIIlIIIIIlIlllllIlIIIlllIllllIlIIlIlIIIllllIllIllllIlIlIIIlIIlIIlllllIIlIII.IIIIIIIIlIIIIIlIlllIllllIllllIlIlllIIllIIlllIIIlIIIlllIlIlIlIIlllIIlllIIIIIlIIIlIIllI a(
         String var0
      ) {
         return Enum.valueOf(
            IIlIIlIlIlIIIlIIIIIlIlllllIlIIIlllIllllIlIIlIlIIIllllIllIllllIlIlIIIlIIlIIlllllIIlIII.IIIIIIIIlIIIIIlIlllIllllIllllIlIlllIIllIIlllIIIlIIIlllIlIlIlIIlllIIlllIIIIIlIIIlIIllI.class,
            var0
         );
      }

      @NotNull
      public static EnumEntries<IIlIIlIlIlIIIlIIIIIlIlllllIlIIIlllIllllIlIIlIlIIIllllIllIllllIlIlIIIlIIlIIlllllIIlIII.IIIIIIIIlIIIIIlIlllIllllIllllIlIlllIIllIIlllIIIlIIIlllIlIlIlIIlllIIlllIIIIIlIIIlIIllI> c() {
         return IlIIlllIllIIlIlllIlIIlIIlIIIlllIIIllIlIllllllIlllIIIIIIlIlIIIIllIIlllIIlIlIIIIlllllII;
      }

      // $VF: Irreducible bytecode was duplicated to produce valid code
      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      private static final EnumEntries<IIIIIIIIlIIIIIlIlllIllllIllllIlIlllIIllIIlllIIIlIIIlllIlIlIlIIlllIIlllIIIIIlIIIlIIllI> IlIIlllIllIIlIlllIlIIlIIlIIIlllIIIllIlIllllllIlllIIIIIIlIlIIIIllIIlllIIlIlIIIIlllllII = kotlin.enums.EnumEntriesKt.enumEntries(lIlIIllIIIIIIIIlIllIllIllIIIlIlllIlIlIllIlIIlllIllIIIllllllIlIlIIlIIIllIIIlIIlIIIIlll);

      public static final class llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll {
         private static String[] a;
         private static String[] b;

         public llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll(kotlin.jvm.internal.DefaultConstructorMarker var0) {
            this();
         }

         private llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll() {
         }

         @NotNull
         public final IIlIIlIlIlIIIlIIIIIlIlllllIlIIIlllIllllIlIIlIlIIIllllIllIllllIlIlIIIlIIlIIlllllIIlIII.IIIIIIIIlIIIIIlIlllIllllIllllIlIlllIIllIIlllIIIlIIIlllIlIlIlIIlllIIlllIIIIIlIIIlIIllI a(
            @NotNull String var1
         ) {
            String var10000 = IlIIllIlIllIlIlllIIIIIllIIlIlllIlIIlllllIlIlIIlIIllIIIIIIlIlllIlIlIllIIlIlIlIlIlIIlII.llllIllIIlllIllIIlllIllIIIIlIlIIIIIllIIIlIlllIIllIIllllllIlIlllIIIllIlIIlIlIIllIIIIll.d();
            short var10002 = 12077;
            short var10003 = 18853;
            Intrinsics.checkNotNullParameter(var1, "value");
            String var2 = var10000;
            int var4 = var1.hashCode();
            if (var2 != null) {
               switch (var4) {
                  case -1465113081:
                     short var9 = 12079;
                     var10002 = -3440;
                     if (var1.equals("GRAY_GREEN")) {
                        return IIlIIlIlIlIIIlIIIIIlIlllllIlIIIlllIllllIlIIlIlIIIllllIllIllllIlIlIIIlIIlIIlllllIIlIII.IIIIIIIIlIIIIIlIlllIllllIllllIlIlllIIllIIlllIIIlIIIlllIlIlIlIIlllIIlllIIIIIlIIIlIIllI.IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll;
                     }

                     return IIlIIlIlIlIIIlIIIIIlIlllllIlIIIlllIllllIlIIlIlIIIllllIllIllllIlIlIIIlIIlIIlllllIIlIII.IIIIIIIIlIIIIIlIlllIllllIllllIlIlllIIllIIlllIIIlIIIlllIlIlIlIIlllIIlllIIIIIlIIIlIIllI.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl;
                  case 2041946:
                     short var8 = 12073;
                     var10002 = 4753;
                     if (var1.equals("BLUE")) {
                        return IIlIIlIlIlIIIlIIIIIlIlllllIlIIIlllIllllIlIIlIlIIIllllIllIllllIlIlIIIlIIlIIlllllIIlIII.IIIIIIIIlIIIIIlIlllIllllIllllIlIlllIIllIIlllIIIlIIIlllIlIlIlIIlllIIlllIIIIIlIIIlIIllI.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI;
                     }

                     return IIlIIlIlIlIIIlIIIIIlIlllllIlIIIlllIllllIlIIlIlIIIllllIllIllllIlIlIIIlIIlIIlllllIIlIII.IIIIIIIIlIIIIIlIlllIllllIllllIlIlllIIllIIlllIIIlIIIlllIlIlIlIIlllIIlllIIIIIlIIIlIIllI.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl;
                  case 2196067:
                     short var7 = 12078;
                     var10002 = 29174;
                     var4 = ((var1.equals("GRAY")) ? 1 : 0);
                     break;
                  case 2402104:
                     short var6 = 12072;
                     var10002 = -1447;
                     if (var1.equals("NONE")) {
                        return IIlIIlIlIlIIIlIIIIIlIlllllIlIIIlllIllllIlIIlIlIIIllllIllIllllIlIlIIIlIIlIIlllllIIlIII.IIIIIIIIlIIIIIlIlllIllllIllllIlIlllIIllIIlllIIIlIIIlllIlIlIlIIlllIIlllIIIIIlIIIlIIllI.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl;
                     }

                     return IIlIIlIlIlIIIlIIIIIlIlllllIlIIIlllIllllIlIIlIlIIIllllIllIllllIlIlIIIlIIlIIlllllIIlIII.IIIIIIIIlIIIIIlIlllIllllIllllIlIlllIIllIIlllIIIlIIIlllIlIlIlIIlllIIlllIIIIIlIIIlIIllI.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl;
                  case 68081379:
                     short var10001 = 12076;
                     var10002 = 28272;
                     if (var1.equals("GREEN")) {
                        return IIlIIlIlIlIIIlIIIIIlIlllllIlIIIlllIllllIlIIlIlIIIllllIllIllllIlIlIIIlIIlIIlllllIIlIII.IIIIIIIIlIIIIIlIlllIllllIllllIlIlllIIllIIlllIIIlIIIlllIlIlIlIIlllIIlllIIIIIlIIIlIIllI.IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII;
                     }

                     return IIlIIlIlIlIIIlIIIIIlIlllllIlIIIlllIllllIlIIlIlIIIllllIllIllllIlIlIIIlIIlIIlllllIIlIII.IIIIIIIIlIIIIIlIlllIllllIllllIlIlllIIllIIlllIIIlIIIlllIlIlIlIIlllIIlllIIIIIlIIIlIIllI.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl;
                  default:
                     return IIlIIlIlIlIIIlIIIIIlIlllllIlIIIlllIllllIlIIlIlIIIllllIllIllllIlIlIIIlIIlIIlllllIIlIII.IIIIIIIIlIIIIIlIlllIllllIllllIlIlllIIllIIlllIIIlIIIlllIlIlIlIIlllIIlllIIIIIlIIIlIIllI.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl;
               }
            }

            return var4 != 0
               ? IIlIIlIlIlIIIlIIIIIlIlllllIlIIIlllIllllIlIIlIlIIIllllIllIllllIlIlIIIlIIlIIlllllIIlIII.IIIIIIIIlIIIIIlIlllIllllIllllIlIlllIIllIIlllIIIlIIIlllIlIlIlIIlllIIlllIIIIIlIIIlIIllI.lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI
               : IIlIIlIlIlIIIlIIIIIlIlllllIlIIIlllIllllIlIIlIlIIIllllIllIllllIlIlIIIlIIlIIlllllIIlIII.IIIIIIIIlIIIIIlIlllIllllIllllIlIlllIIllIIlllIIIlIIIlllIlIlIlIIlllIIlllIIIIIlIIIlIIllI.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl;
         }

         // $VF: Irreducible bytecode was duplicated to produce valid code
         static {
      char[] var20 = null; // PX-FIX
            String[] var5 = new String[6];
            int var3 = 0;
            String var2 = "\u0085´\u0095ð[\u0005ø\u00ad\u0004¶N\u0004Íy\u0098U\nÏ^Ø±gZ4#Ö\b";
            int var4 = "\u0085´\u0095ð[\u0005ø\u00ad\u0004¶N\u0004Íy\u0098U\nÏ^Ø±gZ4#Ö\b".length();
            char var1 = 5;
            int var8 = -1;

            label52:
            while (true) {
               byte var10000 = 27;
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
                           case 0 -> 127;
                           case 1 -> 89;
                           case 2 -> 88;
                           case 3 -> 104;
                           case 4 -> 57;
                           case 5 -> 44;
                           default -> 97;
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

                        var2 = "è`ä+\u0004\u0087.\u009f\u0081";
                        var4 = "è`ä+\u0004\u0087.\u009f\u0081".length();
                        var1 = 4;
                        var8 = -1;
                  }

                  var10000 = 78;
                  var10001 = var2.substring(++var8, var8 + var1);
                  var10002 = 0;
               }
            }
         }

         private static String a(int var0, int var1) {
            int var2 = (var0 ^ 12076) & 65535;
            if (b[var2] == null) {
               char[] var3 = a[var2].toCharArray();

               short var4 = switch (var3[0] & 0xFF) {
                  case 0 -> 36;
                  case 1 -> 129;
                  case 2 -> 188;
                  case 3 -> 250;
                  case 4 -> 139;
                  case 5 -> 106;
                  case 6 -> 171;
                  case 7 -> 238;
                  case 8 -> 253;
                  case 9 -> 81;
                  case 10 -> 144;
                  case 11 -> 160;
                  case 12 -> 91;
                  case 13 -> 166;
                  case 14 -> 103;
                  case 15 -> 146;
                  case 16 -> 90;
                  case 17 -> 196;
                  case 18 -> 12;
                  case 19 -> 142;
                  case 20 -> 132;
                  case 21 -> 114;
                  case 22 -> 122;
                  case 23 -> 92;
                  case 24 -> 59;
                  case 25 -> 149;
                  case 26 -> 23;
                  case 27 -> 152;
                  case 28 -> 199;
                  case 29 -> 209;
                  case 30 -> 67;
                  case 31 -> 4;
                  case 32 -> 6;
                  case 33 -> 112;
                  case 34 -> 19;
                  case 35 -> 184;
                  case 36 -> 109;
                  case 37 -> 148;
                  case 38 -> 62;
                  case 39 -> 140;
                  case 40 -> 151;
                  case 41 -> 75;
                  case 42 -> 15;
                  case 43 -> 179;
                  case 44 -> 64;
                  case 45 -> 93;
                  case 46 -> 100;
                  case 47 -> 206;
                  case 48 -> 30;
                  case 49 -> 213;
                  case 50 -> 39;
                  case 51 -> 124;
                  case 52 -> 99;
                  case 53 -> 218;
                  case 54 -> 255;
                  case 55 -> 47;
                  case 56 -> 16;
                  case 57 -> 227;
                  case 58 -> 176;
                  case 59 -> 65;
                  case 60 -> 246;
                  case 61 -> 60;
                  case 62 -> 145;
                  case 63 -> 159;
                  case 64 -> 34;
                  case 65 -> 126;
                  case 66 -> 230;
                  case 67 -> 215;
                  case 68 -> 3;
                  case 69 -> 235;
                  case 70 -> 178;
                  case 71 -> 155;
                  case 72 -> 170;
                  case 73 -> 241;
                  case 74 -> 200;
                  case 75 -> 83;
                  case 76 -> 13;
                  case 77 -> 128;
                  case 78 -> 228;
                  case 79 -> 33;
                  case 80 -> 77;
                  case 81 -> 63;
                  case 82 -> 97;
                  case 83 -> 9;
                  case 84 -> 82;
                  case 85 -> 207;
                  case 86 -> 167;
                  case 87 -> 135;
                  case 88 -> 226;
                  case 89 -> 7;
                  case 90 -> 95;
                  case 91 -> 221;
                  case 92 -> 18;
                  case 93 -> 117;
                  case 94 -> 169;
                  case 95 -> 130;
                  case 96 -> 214;
                  case 97 -> 42;
                  case 98 -> 141;
                  case 99 -> 55;
                  case 100 -> 138;
                  case 101 -> 52;
                  case 102 -> 87;
                  case 103 -> 125;
                  case 104 -> 45;
                  case 105 -> 231;
                  case 106 -> 210;
                  case 107 -> 79;
                  case 108 -> 37;
                  case 109 -> 243;
                  case 110 -> 80;
                  case 111 -> 181;
                  case 112 -> 225;
                  case 113 -> 119;
                  case 114 -> 70;
                  case 115 -> 118;
                  case 116 -> 239;
                  case 117 -> 156;
                  case 118 -> 121;
                  case 119 -> 69;
                  case 120 -> 224;
                  case 121 -> 58;
                  case 122 -> 110;
                  case 123 -> 177;
                  case 124 -> 185;
                  case 125 -> 217;
                  case 126 -> 205;
                  case 127 -> 53;
                  case 128 -> 203;
                  case 129 -> 89;
                  case 130 -> 10;
                  case 131 -> 116;
                  case 132 -> 85;
                  case 133 -> 49;
                  case 134 -> 249;
                  case 135 -> 173;
                  case 136 -> 198;
                  case 137 -> 201;
                  case 138 -> 25;
                  case 139 -> 38;
                  case 140 -> 40;
                  case 141 -> 31;
                  case 142 -> 104;
                  case 143 -> 94;
                  case 144 -> 237;
                  case 145 -> 113;
                  case 146 -> 193;
                  case 147 -> 72;
                  case 148 -> 211;
                  case 149 -> 240;
                  case 150 -> 115;
                  case 151 -> 147;
                  case 152 -> 222;
                  case 153 -> 28;
                  case 154 -> 35;
                  case 155 -> 182;
                  case 156 -> 187;
                  case 157 -> 43;
                  case 158 -> 233;
                  case 159 -> 251;
                  case 160 -> 189;
                  case 161 -> 32;
                  case 162 -> 111;
                  case 163 -> 20;
                  case 164 -> 216;
                  case 165 -> 102;
                  case 166 -> 5;
                  case 167 -> 54;
                  case 168 -> 161;
                  case 169 -> 8;
                  case 170 -> 27;
                  case 171 -> 164;
                  case 172 -> 186;
                  case 173 -> 11;
                  case 174 -> 41;
                  case 175 -> 120;
                  case 176 -> 108;
                  case 177 -> 73;
                  case 178 -> 88;
                  case 179 -> 76;
                  case 180 -> 86;
                  case 181 -> 24;
                  case 182 -> 157;
                  case 183 -> 223;
                  case 184 -> 98;
                  case 185 -> 22;
                  case 186 -> 2;
                  case 187 -> 254;
                  case 188 -> 131;
                  case 189 -> 105;
                  case 190 -> 14;
                  case 191 -> 208;
                  case 192 -> 137;
                  case 193 -> 123;
                  case 194 -> 134;
                  case 195 -> 180;
                  case 196 -> 190;
                  case 197 -> 127;
                  case 198 -> 26;
                  case 199 -> 232;
                  case 200 -> 66;
                  case 201 -> 153;
                  case 202 -> 1;
                  case 203 -> 195;
                  case 204 -> 107;
                  case 205 -> 71;
                  case 206 -> 174;
                  case 207 -> 101;
                  case 208 -> 183;
                  case 209 -> 234;
                  case 210 -> 74;
                  case 211 -> 163;
                  case 212 -> 68;
                  case 213 -> 96;
                  case 214 -> 44;
                  case 215 -> 51;
                  case 216 -> 191;
                  case 217 -> 194;
                  case 218 -> 136;
                  case 219 -> 212;
                  case 220 -> 48;
                  case 221 -> 165;
                  case 222 -> 204;
                  case 223 -> 57;
                  case 224 -> 192;
                  case 225 -> 202;
                  case 226 -> 247;
                  case 227 -> 252;
                  case 228 -> 158;
                  case 229 -> 46;
                  case 230 -> 0;
                  case 231 -> 245;
                  case 232 -> 154;
                  case 233 -> 61;
                  case 234 -> 50;
                  case 235 -> 229;
                  case 236 -> 143;
                  case 237 -> 29;
                  case 238 -> 172;
                  case 239 -> 248;
                  case 240 -> 168;
                  case 241 -> 56;
                  case 242 -> 219;
                  case 243 -> 21;
                  case 244 -> 236;
                  case 245 -> 78;
                  case 246 -> 17;
                  case 247 -> 133;
                  case 248 -> 175;
                  case 249 -> 197;
                  case 250 -> 162;
                  case 251 -> 84;
                  case 252 -> 242;
                  case 253 -> 244;
                  case 254 -> 150;
                  default -> 220;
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

      static {
         IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl = new llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll(null);
      }
}

   public static final class llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll {
        // PX-FIX varargs-ctor: entry args lost by obfuscator
        public llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll(Object... px) {
        }

      private llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll() {
      }
   
      // PX-FIX-ok: Kotlin synthetic default-ctor bridge (jar: <init>(DefaultConstructorMarker)V)
      public llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll(kotlin.jvm.internal.DefaultConstructorMarker var1) {
      }
}

   public static final class IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll<T> implements Comparator<T> {
      final IIlIIlIlIlIIIlIIIIIlIlllllIlIIIlllIllllIlIIlIlIIIllllIllIllllIlIlIIIlIIlIIlllllIIlIII this$0;
      final int IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl;

      public IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll(IIlIIlIlIlIIIlIIIIIlIlllllIlIIIlllIllllIlIIlIlIIIllllIllIllllIlIlIIIlIIlIIlllllIIlIII var1, int var2) {
         this.this$0 = var1;
         this.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl = var2;
      }

      @Override
      public final int compare(T var1, T var2) {
         IIIlIIlIIlIIlllllIIIIlllIllllllllIIIIlllIIlIIIllIlIIIIIlllIllIIllIlIlIlIIlIIIlIllIlll.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI var3 = (IIIlIIlIIlIIlllllIIIIlllIllllllllIIIIlllIIlIIIllIlIIIIIlllIllIIllIlIlIlIIlIIIlIllIlll.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI)var1;
         Comparable var10000 = this.this$0.a(var3, this.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl);
         var3 = (IIIlIIlIIlIIlllllIIIIlllIllllllllIIIIlllIIlIIIllIlIIIIIlllIllIIllIlIlIlIIlIIIlIllIlll.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI)var2;
         Comparable var5 = var10000;
         return ComparisonsKt.compareValues(var5, this.this$0.a(var3, this.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl));
      }
   }

   public static final class IIlllIlIIIlllllllIIlllllIIIlIIllIIlllIlllllIIlIllllIIlllIIllllIIlIlIllllIllIlllllIlll<T> implements Comparator<T> {
      final IIlIIlIlIlIIIlIIIIIlIlllllIlIIIlllIllllIlIIlIlIIIllllIllIllllIlIlIIIlIIlIIlllllIIlIII this$0;
      final int IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl;

      public IIlllIlIIIlllllllIIlllllIIIlIIllIIlllIlllllIIlIllllIIlllIIllllIIlIlIllllIllIlllllIlll(IIlIIlIlIlIIIlIIIIIlIlllllIlIIIlllIllllIlIIlIlIIIllllIllIllllIlIlIIIlIIlIIlllllIIlIII var1, int var2) {
         this.this$0 = var1;
         this.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl = var2;
      }

      @Override
      public final int compare(T var1, T var2) {
         IIIlIIlIIlIIlllllIIIIlllIllllllllIIIIlllIIlIIIllIlIIIIIlllIllIIllIlIlIlIIlIIIlIllIlll.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI var3 = (IIIlIIlIIlIIlllllIIIIlllIllllllllIIIIlllIIlIIIllIlIIIIIlllIllIIllIlIlIlIIlIIIlIllIlll.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI)var1;
         Comparable var10000 = this.this$0.a(var3, this.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl);
         var3 = (IIIlIIlIIlIIlllllIIIIlllIllllllllIIIIlllIIlIIIllIlIIIIIlllIllIIllIlIlIlIIlIIIlIllIlll.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI)var2;
         Comparable var5 = var10000;
         return ComparisonsKt.compareValues(var5, this.this$0.a(var3, this.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl));
      }
   }

   public static final class IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI<T> implements Comparator<T> {
      final IIlIIlIlIlIIIlIIIIIlIlllllIlIIIlllIllllIlIIlIlIIIllllIllIllllIlIlIIIlIIlIIlllllIIlIII this$0;

      public IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI(IIlIIlIlIlIIIlIIIIIlIlllllIlIIIlllIllllIlIIlIlIIIllllIllIllllIlIlIIIlIIlIIlllllIIlIII var1) {
         this.this$0 = var1;
      }

      @Override
      public final int compare(T var1, T var2) {
         IIIlIIlIIlIIlllllIIIIlllIllllllllIIIIlllIIlIIIllIlIIIIIlllIllIIllIlIlIlIIlIIIlIllIlll.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI var3 = (IIIlIIlIIlIIlllllIIIIlllIllllllllIIIIlllIIlIIIllIlIIIIIlllIllIIllIlIlIlIIlIIIlIllIlll.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI)var1;
         Comparable var10000 = me.octo.client.utils.IlIIIllIllIIIIIIIIllIIIIIlIlIIIlIllIlllIlIlIlIIIllIlIIIlIIlIlIllIllIIlllIlllIllllIlIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.b(var3.c(), true)
            + me.octo.client.utils.player.lIlIIIlIlIllllllIllllIIIIllIlllIIllIlllIlIIllIlllllllIllIIIIlIIIIIIIIllllIIIlllIlIlII.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.d(var3.c()) * 0.2
            + this.this$0.d(var3)
            + this.this$0.l(var3.c());
         var3 = (IIIlIIlIIlIIlllllIIIIlllIllllllllIIIIlllIIlIIIllIlIIIIIlllIllIIllIlIlIlIIlIIIlIllIlll.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI)var2;
         Comparable var5 = var10000;
         return ComparisonsKt.compareValues(
            var5,
            me.octo.client.utils.IlIIIllIllIIIIIIIIllIIIIIlIlIIIlIllIlllIlIlIlIIIllIlIIIlIIlIlIllIllIIlllIlllIllllIlIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.b(var3.c(), true)
               + me.octo.client.utils.player.lIlIIIlIlIllllllIllllIIIIllIlllIIllIlllIlIIllIlllllllIllIIIIlIIIIIIIIllllIIIlllIlIlII.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.d(var3.c()) * 0.2
               + this.this$0.d(var3)
               + this.this$0.l(var3.c())
         );
      }
   }

   public static final class llllIllIIlllIllIIlllIllIIIIlIlIIIIIllIIIlIlllIIllIIllllllIlIlllIIIllIlIIlIlIIllIIIIll<T> implements Comparator<T> {
      final IIIlIIlIIlIIlllllIIIIlllIllllllllIIIIlllIIlIIIllIlIIIIIlllIllIIllIlIlIlIIlIIIlIllIlll.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl;
      final List lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII;
      final IIlIIlIlIlIIIlIIIIIlIlllllIlIIIlllIllllIlIIlIlIIIllllIllIllllIlIlIIIlIIlIIlllllIIlIII this$0;
      final Vec3 IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl;
      final HashMap lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI;
      final HashMap IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII;
      final ClientLevel IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI;
      private static String[] a;
      private static String[] b;

      public llllIllIIlllIllIIlllIllIIIIlIlIIIIIllIIIlIlllIIllIIllllllIlIlllIIIllIlIIlIlIIllIIIIll(
         IIIlIIlIIlIIlllllIIIIlllIllllllllIIIIlllIIlIIIllIlIIIIIlllIllIIllIlIlIlIIlIIIlIllIlll.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI var1,
         List var2,
         IIlIIlIlIlIIIlIIIIIlIlllllIlIIIlllIllllIlIIlIlIIIllllIllIllllIlIlIIIlIIlIIlllllIIlIII var3,
         Vec3 var4,
         HashMap var5,
         HashMap var6,
         ClientLevel var7
      ) {
         this.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl = var1;
         this.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII = var2;
         this.this$0 = var3;
         this.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl = var4;
         this.lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI = var5;
         this.IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII = var6;
         this.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI = var7;
      }

      @Override
      public final int compare(T var1, T var2) {
         String var10000 = IlIIllIlIllIlIlllIIIIIllIIlIlllIlIIlllllIlIlIIlIIllIIIIIIlIlllIlIlIllIIlIlIlIlIlIIlII.llllIllIIlllIllIIlllIllIIIIlIlIIIIIllIIIlIlllIIllIIllllllIlIlllIIIllIlIIlIlIIllIIIIll.d();
         Vec3 var4 = (Vec3)var1;
         String var3 = var10000;
         double var24 = me.octo.client.utils.IlIIIllIllIIIIIIIIllIIIIIlIlIIIlIllIlllIlIlIlIIIllIlIIIlIIlIlIllIllIIlllIlllIllllIlIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.b(var4, this.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.c());
         HashMap var10001 = this.lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI;
         HashMap var10002 = this.IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII;
         ClientLevel var10003 = this.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI;
         BlockPos var10004 = BlockPos.containing((Position)var4);
         Intrinsics.checkNotNullExpressionValue(var10004, "containing(...)");
         double var6 = var24 + IIlIIlIlIlIIIlIIIIIlIlllllIlIIIlllIllllIlIIlIlIIIllllIllIllllIlIlIIIlIIlIIlllllIIlIII.a(var10001, var10002, var10003, var10004) * 2.0;
         Iterator var8 = this.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII.iterator();
         double var25 = 0.0;

         while (true) {
            if (var8.hasNext()) {
               RemotePlayer var9 = (RemotePlayer)var8.next();
               Vec3 var10 = me.octo.client.utils.player.IIlllIlIIIlllllllIIlllllIIIlIIllIIlllIlllllIIlIllllIIlllIIllllIIlIlIllllIllIlllllIlll.a((Entity)var9);
               double var11 = me.octo.client.utils.IlIIIllIllIIIIIIIIllIIIIIlIlIIIlIllIlllIlIlIlIIIllIlIIIlIIlIlIllIllIIlllIlllIllllIlIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.c(var4, var10);
               var25 = var11;
               if (var3 == null) {
                  break;
               }

               if (var3 != null) {
                  if (var11 < 2.5) {
                     var6 += (2.5 - var11) * 50.0;
                  }

                  var25 = this.this$0.a(this.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl, var4, var10);
               }

               double var13 = var25;
               double var26 = var13;
               double var32 = 1.25;
               if (var3 != null) {
                  if (!(var13 < 1.25)) {
                     continue;
                  }

                  var26 = var6;
                  var32 = (1.25 - var13) * 200.0;
               }

               var6 = var26 + var32;
               if (var3 != null) {
                  continue;
               }
            }

            var25 = var6;
            break;
         }

         Comparable var27 = var25;
         var4 = (Vec3)var2;
         Comparable var15 = var27;
         double var28 = me.octo.client.utils.IlIIIllIllIIIIIIIIllIIIIIlIlIIIlIllIlllIlIlIlIIIllIlIIIlIIlIlIllIllIIlllIlllIllllIlIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.b(var4, this.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.c());
         var10001 = this.lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI;
         var10002 = this.IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII;
         var10003 = this.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI;
         var10004 = BlockPos.containing((Position)var4);
         Intrinsics.checkNotNullExpressionValue(var10004, "containing(...)");
         var6 = var28 + IIlIIlIlIlIIIlIIIIIlIlllllIlIIIlllIllllIlIIlIlIIIllllIllIllllIlIlIIIlIIlIIlllllIIlIII.a(var10001, var10002, var10003, var10004) * 2.0;
         var8 = this.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII.iterator();
         int var30 = 0;

         while (true) {
            if (var8.hasNext()) {
               RemotePlayer var20 = (RemotePlayer)var8.next();
               Vec3 var21 = me.octo.client.utils.player.IIlllIlIIIlllllllIIlllllIIIlIIllIIlllIlllllIIlIllllIIlllIIllllIIlIlIllllIllIlllllIlll.a((Entity)var20);
               double var22 = me.octo.client.utils.IlIIIllIllIIIIIIIIllIIIIIlIlIIIlIllIlllIlIlIlIIIllIlIIIlIIlIlIllIllIIlllIlllIllllIlIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.c(var4, var21);
               double var29 = var22;
               if (var3 != null) {
                  double var40;
                  var30 = (var40 = var22 - 2.5) == 0.0 ? 0 : (var40 < 0.0 ? -1 : 1);
                  if (var3 == null) {
                     break;
                  }

                  if (var30 < 0) {
                     var6 += (2.5 - var22) * 50.0;
                  }

                  var29 = this.this$0.a(this.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl, var4, var21);
               }

               double var23 = var29;
               double var31 = var23;
               double var34 = 1.25;
               if (var3 != null) {
                  if (!(var23 < 1.25)) {
                     continue;
                  }

                  var31 = var6;
                  var34 = (1.25 - var23) * 200.0;
               }

               var6 = var31 + var34;
               if (var3 != null) {
                  continue;
               }
            }

            var30 = ComparisonsKt.compareValues(var15, var6);
            break;
         }

         return var30;
      }
     static {
        pxClinit: {
        String[] var5 = new String[2];
        int var3 = 0;
        String var2 = "\032\u00bb\u00c6\004<T=\u00d3\017\u00bd\u00ef4\u00b9\u00da\u0081\017\012\u00b2\u00c4%|p5W\016-\u00cf&\u00bd\u0098\001";
        int var4 = "\032\u00bb\u00c6\004<T=\u00d3\017\u00bd\u00ef4\u00b9\u00da\u0081\017\012\u00b2\u00c4%|p5W\016-\u00cf&\u00bd\u0098\001".length();
        char var1 = 15;
        int var0 = -1;

        while (true) {
           char[] var10002;
           label38: {
              char[] var10003 = var2.substring(++var0, var0 + var1).toCharArray();
              int var10004 = var10003.length;
              int var6 = 0;
              byte var13 = 9;
              var10002 = var10003;
              int var8 = var10004;
              byte var16;
              char[] var10005;
              int var10006;
              if (var10004 <= 1) {
                 var10005 = var10003;
                 var16 = 9;
                 var10006 = var6;
              } else {
                 var13 = 9;
                 var8 = var10004;
                 if (var10004 <= var6) {
                    break label38;
                 }

                 var10005 = var10003;
                 var16 = 9;
                 var10006 = var6;
              }

              while (true) {
                 var10005[var10006] = (char)(var10005[var10006] ^ var16 ^ switch (var6 % 7) {
                    case 0 -> 52;
                    case 1 -> 102;
                    case 2 -> 74;
                    case 3 -> 97;
                    case 4 -> 71;
                    case 5 -> 67;
                    default -> 89;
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
              break pxClinit;
           }

           var1 = var2.charAt(var0);
        }
        }
     }

     private static String a(int var0, int var1) {
        int var2 = (var0 ^ -21318) & 65535;
        if (b[var2] == null) {
           char[] var3 = a[var2].toCharArray();

           short var4 = switch (var3[0] & 0xFF) {
              case 0 -> 105;
              case 1 -> 192;
              case 2 -> 254;
              case 3 -> 80;
              case 4 -> 125;
              case 5 -> 197;
              case 6 -> 188;
              case 7 -> 70;
              case 8 -> 111;
              case 9 -> 48;
              case 10 -> 81;
              case 11 -> 22;
              case 12 -> 9;
              case 13 -> 215;
              case 14 -> 35;
              case 15 -> 226;
              case 16 -> 66;
              case 17 -> 27;
              case 18 -> 172;
              case 19 -> 178;
              case 20 -> 234;
              case 21 -> 251;
              case 22 -> 174;
              case 23 -> 248;
              case 24 -> 77;
              case 25 -> 173;
              case 26 -> 196;
              case 27 -> 101;
              case 28 -> 206;
              case 29 -> 194;
              case 30 -> 203;
              case 31 -> 209;
              case 32 -> 224;
              case 33 -> 32;
              case 34 -> 117;
              case 35 -> 156;
              case 36 -> 189;
              case 37 -> 20;
              case 38 -> 115;
              case 39 -> 75;
              case 40 -> 42;
              case 41 -> 116;
              case 42 -> 142;
              case 43 -> 157;
              case 44 -> 3;
              case 45 -> 71;
              case 46 -> 36;
              case 47 -> 149;
              case 48 -> 52;
              case 49 -> 122;
              case 50 -> 130;
              case 51 -> 121;
              case 52 -> 97;
              case 53 -> 6;
              case 54 -> 158;
              case 55 -> 243;
              case 56 -> 94;
              case 57 -> 113;
              case 58 -> 87;
              case 59 -> 112;
              case 60 -> 109;
              case 61 -> 19;
              case 62 -> 200;
              case 63 -> 47;
              case 64 -> 193;
              case 65 -> 54;
              case 66 -> 134;
              case 67 -> 90;
              case 68 -> 219;
              case 69 -> 150;
              case 70 -> 175;
              case 71 -> 15;
              case 72 -> 239;
              case 73 -> 147;
              case 74 -> 91;
              case 75 -> 180;
              case 76 -> 250;
              case 77 -> 14;
              case 78 -> 76;
              case 79 -> 46;
              case 80 -> 217;
              case 81 -> 95;
              case 82 -> 72;
              case 83 -> 84;
              case 84 -> 168;
              case 85 -> 231;
              case 86 -> 88;
              case 87 -> 69;
              case 88 -> 179;
              case 89 -> 11;
              case 90 -> 1;
              case 91 -> 246;
              case 92 -> 18;
              case 93 -> 5;
              case 94 -> 61;
              case 95 -> 79;
              case 96 -> 124;
              case 97 -> 214;
              case 98 -> 40;
              case 99 -> 62;
              case 100 -> 137;
              case 101 -> 68;
              case 102 -> 136;
              case 103 -> 228;
              case 104 -> 143;
              case 105 -> 16;
              case 106 -> 39;
              case 107 -> 85;
              case 108 -> 99;
              case 109 -> 37;
              case 110 -> 65;
              case 111 -> 218;
              case 112 -> 138;
              case 113 -> 73;
              case 114 -> 182;
              case 115 -> 148;
              case 116 -> 183;
              case 117 -> 128;
              case 118 -> 102;
              case 119 -> 152;
              case 120 -> 21;
              case 121 -> 169;
              case 122 -> 96;
              case 123 -> 160;
              case 124 -> 155;
              case 125 -> 133;
              case 126 -> 0;
              case 127 -> 151;
              case 128 -> 2;
              case 129 -> 201;
              case 130 -> 222;
              case 131 -> 232;
              case 132 -> 235;
              case 133 -> 186;
              case 134 -> 103;
              case 135 -> 255;
              case 136 -> 198;
              case 137 -> 25;
              case 138 -> 24;
              case 139 -> 163;
              case 140 -> 127;
              case 141 -> 28;
              case 142 -> 92;
              case 143 -> 43;
              case 144 -> 162;
              case 145 -> 59;
              case 146 -> 204;
              case 147 -> 213;
              case 148 -> 220;
              case 149 -> 144;
              case 150 -> 56;
              case 151 -> 45;
              case 152 -> 51;
              case 153 -> 98;
              case 154 -> 132;
              case 155 -> 202;
              case 156 -> 170;
              case 157 -> 49;
              case 158 -> 167;
              case 159 -> 64;
              case 160 -> 104;
              case 161 -> 244;
              case 162 -> 199;
              case 163 -> 50;
              case 164 -> 181;
              case 165 -> 210;
              case 166 -> 30;
              case 167 -> 177;
              case 168 -> 190;
              case 169 -> 195;
              case 170 -> 145;
              case 171 -> 60;
              case 172 -> 229;
              case 173 -> 114;
              case 174 -> 53;
              case 175 -> 23;
              case 176 -> 140;
              case 177 -> 12;
              case 178 -> 165;
              case 179 -> 238;
              case 180 -> 129;
              case 181 -> 63;
              case 182 -> 249;
              case 183 -> 13;
              case 184 -> 212;
              case 185 -> 17;
              case 186 -> 223;
              case 187 -> 252;
              case 188 -> 106;
              case 189 -> 245;
              case 190 -> 184;
              case 191 -> 82;
              case 192 -> 191;
              case 193 -> 146;
              case 194 -> 166;
              case 195 -> 236;
              case 196 -> 86;
              case 197 -> 83;
              case 198 -> 8;
              case 199 -> 176;
              case 200 -> 221;
              case 201 -> 159;
              case 202 -> 131;
              case 203 -> 33;
              case 204 -> 74;
              case 205 -> 110;
              case 206 -> 230;
              case 207 -> 211;
              case 208 -> 154;
              case 209 -> 93;
              case 210 -> 208;
              case 211 -> 241;
              case 212 -> 225;
              case 213 -> 233;
              case 214 -> 55;
              case 215 -> 237;
              case 216 -> 44;
              case 217 -> 205;
              case 218 -> 38;
              case 219 -> 240;
              case 220 -> 78;
              case 221 -> 41;
              case 222 -> 67;
              case 223 -> 123;
              case 224 -> 118;
              case 225 -> 135;
              case 226 -> 153;
              case 227 -> 7;
              case 228 -> 26;
              case 229 -> 4;
              case 230 -> 34;
              case 231 -> 242;
              case 232 -> 120;
              case 233 -> 31;
              case 234 -> 126;
              case 235 -> 100;
              case 236 -> 89;
              case 237 -> 187;
              case 238 -> 57;
              case 239 -> 247;
              case 240 -> 139;
              case 241 -> 119;
              case 242 -> 227;
              case 243 -> 58;
              case 244 -> 29;
              case 245 -> 10;
              case 246 -> 185;
              case 247 -> 171;
              case 248 -> 108;
              case 249 -> 141;
              case 250 -> 253;
              case 251 -> 161;
              case 252 -> 107;
              case 253 -> 216;
              case 254 -> 164;
              default -> 207;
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
