package me.octo.client;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.Map.Entry;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class IlIIlIllIlIlllIlIllIIlIIlIlIlIlIlllIIlIIIIIIlIIIIIIIIIlllIIlIIlIIIIIIllIllllIIlllIIIl
   extends IIIlIIlIIlIIlllllIIIIlllIllllllllIIIIlllIIlIIIllIlIIIIIlllIllIIllIlIlIlIIlIIIlIllIlll {
   @NotNull
   public static IlIIlIllIlIlllIlIllIIlIIlIlIlIlIlllIIlIIIIIIlIIIIIIIIIlllIIlIIlIIIIIIllIllllIIlllIIIl.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll IIlIIIIlllIlIIIlllllllIIIIllIllIIlIIllIlIlllIlIlllIIlllIlIllIllIIIIIIIlllIlIlllllIIII;
   @NotNull
   private BlockPos lIllIIllIIllIIIlIlIlIIlllllllIllIIllIlIlIIlIlIIlIIlllIIlIlIIlIllIlIllIllIIllIlllIIlII;
   @NotNull
   private List<? extends BlockPos> lIlIllIIlIlIIIIlIIIllIIIIIIlIIlIIlIlIIllIIllllllIlIIIIIlllllIlIlIIIllIlIlIIlllllIllII;
   @NotNull
   private List<? extends BlockPos> lIIIlIlIlIllllIllIIIIIlIlIllIIIIlIlIllllIIllllIIIlIllllIllIlIlIlllIllIlIIlIIIlIIIIlIl;
   @Nullable
   private IIIlIIlIIlIIlllllIIIIlllIllllllllIIIIlllIIlIIIllIlIIIIIlllIllIIllIlIlIlIIlIIIlIllIlll.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI IIIIlllIIlIIIIIlIIlIlIllIlIIIIlIllIllIlIlIIIlIIIIIIllIIIIllIllllllllIlllllIIllllIlIll;
   @Nullable
   private BlockPos lIlllIllllllIlIIlIllIlIllIlIIlIIlIlllIlIIllIlIIIIIlIlIIIIllllIIIIllIllIllIllIlIIIIIII;
   private boolean llIIIllllIIIIIIIllIIIlIIlIIIIllIllIlIIllIIIIllllIlIlIllIlIlIllIlIlIIIlllllIIlIIIIIIIl;
   @Nullable
   private BlockPos llIlIIlIIIlIllIIlIIIIIllIIlllIIlIllIlllIIIllIlIlIlllIIlllIlIIIIIIIIIIIIlIlllllIlllIlI;
   @NotNull
   private final HashMap<BlockPos, Long> IIIllIlIlIlIlIIIlIIIllllIlIlIIIIIIllIIIlllllIIlIlIIIlIlIlIlIlIlllllIllllllIlIlIIlIIll;
   @NotNull
   private final me.octo.client.utils.lIIllIIIlllIIIlIIIIllllllIIlllIIllllIIIllllllllIIlIIIlllIllllIlllIllIIIIIIllIIIlllIlI IllIlIlIllIlllllIIIIIIIlIllIIllllIIIlIlllllIlIlIIIIlllIIllIIlIllllIlllIIIlIIIIIIlIIIl;
   @NotNull
   private final me.octo.client.utils.lIIllIIIlllIIIlIIIIllllllIIlllIIllllIIIllllllllIIlIIIlllIllllIlllIllIIIIIIllIIIlllIlI lllllIIIlIIllIIlIllIIIIlIIlIIllIlIlIIlIlIIlIllIIlIIlIIlIIlIlIllIllIIIlllIIlIlllIlIIlI;
   private boolean IIlllIllIIIIIIlIlIIIllIIlIlIllIIIIIIIIIIIIllIIIlIlllIIllIIllIIIllllIlIIllIlIIlIIIlIll;
   @NotNull
   private final me.octo.client.utils.lIIllIIIlllIIIlIIIIllllllIIlllIIllllIIIllllllllIIlIIIlllIllllIlllIllIIIIIIllIIIlllIlI lIIIlIIllllIIIlIlIIllIlIIIllllIllllIlllIIIlIIIIIlIllllllllIIlIIIIllIIIIlIIIIllllllIlI;
   @NotNull
   private final List<Vec3> IIIIIlIllIIIlIllIIIIIIlIlIlllIllIlIlIllIlIlIIlIlIIlIlIIllIIIlIlIlIIIlllIIIIllIlIIlIll;
   private static double llllIllIllllIIIlIIIlIIIIIIlIIIIIIlllIIllIllIIlIlIIllIlIIlIIlIlllllIllIIlIIllIlIllllII;
   private static double IlllIllllllIIIlIlIlllIlIIlIIIIlIlIIIllllIlllIlIlllIlllIllIIIIlIIllIIIIlIllIIlllllllII;
   private static double IlIIlIlIllIlIlIIlIIIlllIlIIIlIlIllllIllIIlIIIlIIlllIIIIlllIIlllIllIIlIIlIlIIllIlIllII;
   private static double IIllllIIIlllIIIIIIIIIIlllIlIIlllIllIlIIlIlIlIIllllIlIlllIlIlIllIlIlllIlIIlIIIlIllIlIl;
   @NotNull
   private static Set<Block> IllllIllIlIIIllIlIIlIIllllIllIIllllIIIllIllIIllllIIllIlIlllllIlIlIIIIIllllIIlIlIIllIl;
   private static String[] c;
   private static String[] d;

   public IlIIlIllIlIlllIlIllIIlIIlIlIlIlIlllIIlIIIIIIlIIIIIIIIIlllIIlIIlIIIIIIllIllllIIlllIIIl() {
      super(false);
      BlockPos var10001 = BlockPos.ZERO;
      short var10003 = -1150;
      short var10004 = 1338;
      Intrinsics.checkNotNullExpressionValue(BlockPos.ZERO, "ZERO");
      this.lIllIIllIIllIIIlIlIlIIlllllllIllIIllIlIlIIlIlIIlIIlllIIlIlIIlIllIlIllIllIIllIlllIIlII = var10001;
      this.lIlIllIIlIlIIIIlIIIllIIIIIIlIIlIIlIlIIllIIllllllIlIIIIIlllllIlIlIIIllIlIlIIlllllIllII = CollectionsKt.emptyList();
      this.lIIIlIlIlIllllIllIIIIIlIlIllIIIIlIlIllllIIllllIIIlIllllIllIlIlIlllIllIlIIlIIIlIIIIlIl = CollectionsKt.emptyList();
      this.IIIllIlIlIlIlIIIlIIIllllIlIlIIIIIIllIIIlllllIIlIlIIIlIlIlIlIlIlllllIllllllIlIlIIlIIll = new HashMap<>();
      this.IllIlIlIllIlllllIIIIIIIlIllIIllllIIIlIlllllIlIlIIIIlllIIllIIlIllllIlllIIIlIIIIIIlIIIl = new me.octo.client.utils.lIIllIIIlllIIIlIIIIllllllIIlllIIllllIIIllllllllIIlIIIlllIllllIlllIllIIIIIIllIIIlllIlI();
      this.lllllIIIlIIllIIlIllIIIIlIIlIIllIlIlIIlIlIIlIllIIlIIlIIlIIlIlIllIllIIIlllIIlIlllIlIIlI = new me.octo.client.utils.lIIllIIIlllIIIlIIIIllllllIIlllIIllllIIIllllllllIIlIIIlllIllllIlllIllIIIIIIllIIIlllIlI();
      this.lIIIlIIllllIIIlIlIIllIlIIIllllIllllIlllIIIlIIIIIlIllllllllIIlIIIIllIIIIlIIIIllllllIlI = new me.octo.client.utils.lIIllIIIlllIIIlIIIIllllllIIlllIIllllIIIllllllllIIlIIIlllIllllIlllIllIIIIIIllIIIlllIlI();
      Vec3[] var1 = new Vec3[]{
         new Vec3(0.3, 0.0, 0.3),
         new Vec3(0.3, 0.0, -0.3),
         new Vec3(-0.3, 0.0, 0.3),
         new Vec3(-0.3, 0.0, -0.3),
         new Vec3(0.3, 0.0, 0.0),
         new Vec3(-0.3, 0.0, 0.0),
         new Vec3(0.0, 0.0, 0.3),
         new Vec3(0.0, 0.0, -0.3)
      };
      this.IIIIIlIllIIIlIllIIIIIIlIlIlllIllIlIlIllIlIlIIlIlIIlIlIIllIIIlIlIlIIIlllIIIIllIlIIlIll = CollectionsKt.listOf(var1);
   }

   @NotNull
   public final BlockPos V() {
      return this.lIllIIllIIllIIIlIlIlIIlllllllIllIIllIlIlIIlIlIIlIIlllIIlIlIIlIllIlIllIllIIllIlllIIlII;
   }

   public final void e(@NotNull BlockPos var1) {
      short var10001 = -1129;
      short var10002 = 620;
      Intrinsics.checkNotNullParameter(var1, "<set-?>");
      this.lIllIIllIIllIIIlIlIlIIlllllllIllIIllIlIlIIlIlIIlIIlllIIlIlIIlIllIlIllIllIIllIlllIIlII = var1;
   }

   @NotNull
   public final List<BlockPos> W() {
      return ((List<BlockPos>)(Object)(this.lIlIllIIlIlIIIIlIIIllIIIIIIlIIlIIlIlIIllIIllllllIlIIIIIlllllIlIlIIIllIlIlIIlllllIllII));
   }

   public final void e(@NotNull List<? extends BlockPos> var1) {
      short var10001 = -1151;
      short var10002 = 25204;
      Intrinsics.checkNotNullParameter(var1, "<set-?>");
      this.lIlIllIIlIlIIIIlIIIllIIIIIIlIIlIIlIlIIllIIllllllIlIIIIIlllllIlIlIIIllIlIlIIlllllIllII = var1;
   }

   @NotNull
   @Override
   protected List<Vec3> v() { String var10000 = null; // PX-FIX hoist
        
      Collection var13 = null; // PX-FIX
       var10000 = IlIIllIlIllIlIlllIIIIIllIIlIlllIlIIlllllIlIlIIlIIllIIIIIIlIlllIlIlIllIIlIlIlIlIlIIlII.llllIllIIlllIllIIlllIllIIIIlIlIIIIIllIIIlIlllIIllIIllllllIlIlllIIIllIlIIlIlIIllIIIIll.d();
      List var2 = me.octo.client.utils.lIllIIlIlIlIlllllIlIIIIlIIlllllllIlllIllIIIlllIIlIIlIllllllllIlIlIlllIlIIIIllIlIIIllI.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI
         .a(0.5, 5.0);
      Iterable var3 = var2;
      boolean var4 = false;
      String var1 = var10000;
      Collection var6 = new ArrayList(CollectionsKt.collectionSizeOrDefault(var3, 10));
      boolean var7 = false;
      Iterator var8 = var3.iterator();

      while (true) {
         if (var8.hasNext()) {
            Object var9 = var8.next();
            var13 = var6;
            BlockPos var10 = (BlockPos)var9;
            if (var1 == null) {
               break;
            }

            boolean var11 = false;
            var6.add(new Vec3(var10).add(0.5, 1.0, 0.5).add(this.g()));
            if (var1 != null) {
               continue;
            }
         }

         var13 = var6;
         break;
      }

      return (List<Vec3>)var13;
   }

   @Nullable
   @Override
   public IIIlIIlIIlIIlllllIIIIlllIllllllllIIIIlllIIlIIIllIlIIIIIlllIllIIllIlIlIlIIlIIIlIllIlll.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI g(
      @NotNull Vec3 destination
   ) {
      String guard = IlIIllIlIllIlIlllIIIIIllIIlIlllIlIIlllllIlIlIIlIIllIIIIIIlIlllIlIlIllIIlIlIlIlIlIIlII.llllIllIIlllIllIIlllIllIIIIlIlIIIIIllIIIlIlllIIllIIllllllIlIlllIIIllIlIIlIlIIllIIIIll.d();
      Intrinsics.checkNotNullParameter(destination, "destination");
      if (guard == null) {
         return null;
      }
      ClientLevel level = this.a().level;
      if (level == null) {
         return null;
      }

      Vec3 eye = destination.add(0.0, 0.3500000000000001, 0.0);
      Intrinsics.checkNotNullExpressionValue(eye, "add(...)");
      BlockPos center = BlockPos.containing(destination);
      Intrinsics.checkNotNullExpressionValue(center, "containing(...)");
      ArrayList<IIIlIIlIIlIIlllllIIIIlllIllllllllIIIIlllIIlIIIllIlIIIIIlllIllIIllIlIlIlIIlIIIlIllIlll.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI> hits = new ArrayList<>();
      for (int x = -5; x <= 5; x++) {
         for (int y = -5; y <= 5; y++) {
            for (int z = -5; z <= 5; z++) {
               BlockPos pos = center.offset(x, y, z);
               Intrinsics.checkNotNullExpressionValue(pos, "offset(...)");
               BlockState state = level.getBlockState(pos);
               Intrinsics.checkNotNullExpressionValue(state, "getBlockState(...)");
               if (this.b(state)) {
                  var sampler = me.octo.client.utils.llIIlIllllIllllIlIIIlllIllllIlllIlIllIIIIlIlIlllIIIllIIlllIIllllIlllIIIllIlIIIIIIIlll.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl;
                  Vec3 point = pos.getCenter();
                  Intrinsics.checkNotNullExpressionValue(point, "getCenter(...)");
                  var hit = me.octo.client.utils.llIIlIllllIllllIlIIIlllIllllIlllIlIllIIIIlIlIlllIIIllIIlllIIllllIlllIIIllIlIIIIIIIlll.a(sampler, point, 4.5, null, eye, 4, null);
                  if (hit.b() == me.octo.client.utils.llIIlIllllIllllIlIIIlllIllllIlllIlIllIIIIlIlIlllIIIllIIlllIIllllIlllIIIllIlIIIIIIIlll.IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII && Intrinsics.areEqual(hit.c(), pos)) {
                     hits.add(new IIIlIIlIIlIIlllllIIIIlllIllllllllIIIIlllIIlIIIllIlIIIIIlllIllIIllIlIlIlIIlIIIlIllIlll.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI(pos, state));
                  }
               }
            }
         }
      }

      List<IIIlIIlIIlIIlllllIIIIlllIllllllllIIIIlllIIlIIIllIlIIIIIlllIllIIllIlIlIlIIlIIIlIllIlll.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI> candidates = new ArrayList<>();
      for (var hit : hits) {
         if (this.c(hit.a(), eye)) {
            candidates.add(hit);
         }
      }
      var it = candidates.iterator();
      if (!it.hasNext()) {
         return null;
      }
      var best = it.next();
      if (it.hasNext()) {
         double distance = me.octo.client.utils.IlIIIllIllIIIIIIIIllIIIIIlIlIIIlIllIlllIlIlIlIIIllIlIIIlIIlIlIllIllIIlllIlllIllllIlIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.b(destination, best.c());
         do {
            var next = it.next();
            double candidate = me.octo.client.utils.IlIIIllIllIIIIIIIIllIIIIIlIlIIIlIllIlllIlIlIlIIIllIlIIIlIIlIlIllIllIIlllIlllIllllIlIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.b(destination, next.c());
            if (Double.compare(distance, candidate) > 0) {
               best = next;
               distance = candidate;
            }
         } while (it.hasNext());
      }
      return best;
   }

   @Override
   public int h(@NotNull Vec3 eyePos) {
      String guard = IlIIllIlIllIlIlllIIIIIllIIlIlllIlIIlllllIlIlIIlIIllIIIIIIlIlllIlIlIllIIlIlIlIlIlIIlII.llllIllIIlllIllIIlllIllIIIIlIlIIIIIllIIIlIlllIIllIIllllllIlIlllIIIllIlIIlIlIIllIIIIll.d();
      Intrinsics.checkNotNullParameter(eyePos, "eyePos");
      if (guard == null) {
         return 0;
      }
      ClientLevel level = this.a().level;
      if (level == null) {
         return 0;
      }
      BlockPos center = BlockPos.containing(eyePos);
      Intrinsics.checkNotNullExpressionValue(center, "containing(...)");
      int count = 0;
      for (int x = -5; x < 6; x++) {
         for (int y = -5; y < 6; y++) {
            for (int z = -5; z < 6; z++) {
               BlockPos pos = center.offset(x, y, z);
               Intrinsics.checkNotNullExpressionValue(pos, "offset(...)");
               BlockState state = level.getBlockState(pos);
               Intrinsics.checkNotNullExpressionValue(state, "getBlockState(...)");
               if (this.b(state)) {
                  var sampler = me.octo.client.utils.llIIlIllllIllllIlIIIlllIllllIlllIlIllIIIIlIlIlllIIIllIIlllIIllllIlllIIIllIlIIIIIIIlll.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl;
                  Vec3 point = pos.getCenter();
                  Intrinsics.checkNotNullExpressionValue(point, "getCenter(...)");
                  var hit = me.octo.client.utils.llIIlIllllIllllIlIIIlllIllllIlllIlIllIIIIlIlIlllIIIllIIlllIIllllIlllIIIllIlIIIIIIIlll.a(sampler, point, 4.5, null, eyePos, 4, null);
                  if (hit.b() == me.octo.client.utils.llIIlIllllIllllIlIIIlllIllllIlllIlIllIIIIlIlIlllIIIllIIlllIIllllIlllIIIllIlIIIIIIIlll.IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII && Intrinsics.areEqual(hit.c(), pos)) {
                     count++;
                  }
               }
            }
         }
      }
      return count;
   }

   @Override
   public void A() {
      String guard = IlIIllIlIllIlIlllIIIIIllIIlIlllIlIIlllllIlIlIIlIIllIIIIIIlIlllIlIlIllIIlIlIlIlIlIIlII.llllIllIIlllIllIIlllIllIIIIlIlIIIIIllIIIlIlllIIllIIllllllIlIlllIIIllIlIIlIlIIllIIIIll.d();
      boolean active = lllIlIlIIlIIIIIlllllIlIlIIlIIIIllIlIlllIIllIIlIIlIIllIIllllIIIIIlIIlIlllllllIIlIIlllI.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.g().al();
      if (guard != null) {
         if (active && (this.IIlllIllIIIIIIlIlIIIllIIlIlIllIIIIIIIIIIIIllIIIlIlllIIllIIllIIIllllIlIIllIlIIlIIIlIll || this.lIIIlIIllllIIIlIlIIllIlIIIllllIllllIlllIIIlIIIIIlIllllllllIIlIIIIllIIIIlIIIIllllllIlI.a((Number)Integer.valueOf(500)))) {
            return;
         }

         super.A();
         active = me.octo.client.utils.lIIllIlIIllIIIlIIlIIlIIllIIllIIIllIIIlIlIIlIlIlIlIlIllIllIlIIlIIIllIlIIIlIIlIIlIIIlII.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.j();
      }

      if (active) {
         this.IIlllIllIIIIIIlIlIIIllIIlIlIllIIIIIIIIIIIIllIIIlIlllIIllIIllIIIllllIlIIllIlIIlIIIlIll = true;
      }
   }

   @Override
   public void u() {
      String guard = IlIIllIlIllIlIlllIIIIIllIIlIlllIlIIlllllIlIlIIlIIllIIIIIIlIlllIlIlIllIIlIlIlIlIlIIlII.llllIllIIlllIllIIlllIllIIIIlIlIIIIIllIIIlIlllIIllIIllllllIlIlllIIIllIlIIlIlIIllIIIIll.d();
      boolean paused = me.octo.client.utils.lIIllIlIIllIIIlIIlIIlIIllIIllIIIllIIIlIlIIlIlIlIlIlIllIllIlIIlIIIllIlIIIlIIlIIlIIIlII.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.j();
      if (guard != null && paused) {
         this.i(false);
         this.IllIlIlIllIlllllIIIIIIIlIllIIllllIIIlIlllllIlIlIIIIlllIIllIIlIllllIlllIIIlIIIIIIlIIIl.f();
         return;
      }

      boolean fromPlayer = guard == null ? paused : lllIlIlIIlIIIIIlllllIlIlIIlIIIIllIlIlllIIllIIlIIlIIllIIllllIIIIIlIIlIlllllllIIlIIlllI.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.d().al();
      boolean noSneak = fromPlayer && (guard == null || lllIlIlIIlIIIIIlllllIlIlIIlIIIIllIlIlllIIllIIlIIlIIllIIllllIIIIIlIIlIlllllllIIlIIlllI.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.e().c("No Sneak"));
      boolean sneakOnly = fromPlayer && (guard == null || lllIlIlIIlIIIIIlllllIlIlIIlIIIIllIlIlllIIllIIlIIlIIllIIllllIIIIIlIIlIlllllllIIlIIlllI.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.e().c("Sneak Only"));
      var target = this.k();
      if (guard != null && target == null) {
         me.octo.client.utils.player.llIIlllIIllIlllllllIllIlIIIIllllllIlIlIIllllllIllllIIIIlIIIlllllIlllIlIIlIlIllIIIlIIl.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.p();
         me.octo.client.utils.player.llIIlllIIllIlllllllIllIlIIIIllllllIlIlIIllllllIllllIIIIlIIIlllllIlllIlIIlIlIllIIIlIIl.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.a("sneak", !noSneak && (sneakOnly || !this.p().a((Number)Integer.valueOf(5000))));
         this.lIlllIllllllIlIIlIllIlIllIlIIlIIlIlllIlIIllIlIIIIIlIlIIIIllllIIIIllIllIllIllIlIIIIIII = null;
         this.llIIIllllIIIIIIIllIIIlIIlIIIIllIllIlIIllIIIIllllIlIlIllIlIlIllIlIlIIIlllllIIlIIIIIIIl = false;
         this.IllIlIlIllIlllllIIIIIIIlIllIIllllIIIlIlllllIlIlIIIIlllIIllIIlIllllIlllIIIlIIIIIIlIIIl.f();
         return;
      }

      Vec3 center = target.c();
      Vec3 eye = me.octo.client.utils.player.IllIIlIIIIlIIIlIlIlllllIIIIlllllIlIllIllIIllIIlllIllllIIIlIIIllIIlIIIIllIlIlIIIlllIll.u();
      Vec3 previous = target.d();
      boolean valid = guard == null
         ? previous.distanceToSqr(previous) != 19.802500000000002
         : previous != null && eye.distanceToSqr(previous) <= 19.802500000000002 && this.a(eye, previous, target.a());
      if (!valid) {
         target.a(this.a(eye, target));
      }
      Vec3 aim = guard == null ? null : target.d();
      IIIlIIlIIlIIlllllIIIIlllIllllllllIIIIlllIIlIIIllIlIIIIIlllIllIIllIlIlIlIIlIIIlIllIlll.a(this, aim == null ? center : aim, null, 2, null);

      Vec3 position = me.octo.client.utils.player.IllIIlIIIIlIIIlIlIlllllIIIIlllllIlIllIllIIllIIlllIllllIIIlIIIllIIlIIIIllIlIlIIIlllIll.w();
      Vec3 low = position.add(0.0, 1.27, 0.0);
      Intrinsics.checkNotNullExpressionValue(low, "add(...)");
      boolean crouchReach = this.a(target, low);
      Vec3 high = position.add(0.0, 1.62, 0.0);
      Intrinsics.checkNotNullExpressionValue(high, "add(...)");
      boolean standReach = this.a(target, high);
      boolean reachable = guard == null ? noSneak
         : noSneak ? standReach : sneakOnly || !fromPlayer ? crouchReach : crouchReach || standReach;
      double distance = me.octo.client.utils.IlIIIllIllIIIIIIIIllIIIIIlIlIIIlIllIlllIlIlIlIIIllIlIIIlIIlIlIllIllIIlllIlllIllllIlIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.b(center, true);

      BlockHitResult hit = guard == null ? null : me.octo.client.utils.player.IllIIlIIIIlIIIlIlIlllllIIIIlllllIlIllIllIIllIIlllIllllIIIlIIIllIIlIIIIllIlIlIIIlllIll.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.I();
      BlockPos hitPos = hit == null ? null : hit.getBlockPos();
      ClientLevel level = this.a().level;
      boolean onTarget = (guard == null || hitPos != null) && Intrinsics.areEqual(hitPos, target.a());
      if (guard != null && !onTarget && hitPos != null && level != null) {
         BlockState state = level.getBlockState(hitPos);
         Intrinsics.checkNotNullExpressionValue(state, "getBlockState(...)");
         onTarget = this.a(state) && reachable;
      }

      boolean approach = !fromPlayer && !onTarget && !crouchReach;
      boolean same = Intrinsics.areEqual(this.llIlIIlIIIlIllIIlIIIIIllIIlllIIlIllIlllIIIllIlIlIlllIIlllIlIIIIIIIIIIIIlIlllllIlllIlI, target.a());
      if (guard != null && !same) {
         this.llIlIIlIIIlIllIIlIIIIIllIIlllIIlIllIlllIIIllIlIlIlllIIlllIlIIIIIIIIIIIIlIlllllIlllIlI = target.a();
         this.IllIlIlIllIlllllIIIIIIIlIllIIllllIIIlIlllllIlIlIIIIlllIIllIIlIllllIlllIIIlIIIIIIlIIIl.f();
      }
      if (guard != null && onTarget) {
         this.IllIlIlIllIlllllIIIIIIIlIllIIllllIIIlIlllllIlIlIIIIlllIIllIIlIllllIlllIIIlIIIIIIlIIIl.f();
      } else if (guard == null ? same : this.IllIlIlIllIlllllIIIIIIIlIllIIllllIIIlIlllllIlIlIIIIlllIIllIIlIllllIlllIIIlIIIIIIlIIIl.a((Number)Integer.valueOf(800)) || fromPlayer && !reachable) {
         this.IIIllIlIlIlIlIIIlIIIllllIlIlIIIIIIllIIIlllllIIlIlIIIlIlIlIlIlIlllllIllllllIlIlIIlIIll.put(target.a(), System.currentTimeMillis() + 250L);
         this.a((IIIlIIlIIlIIlllllIIIIlllIllllllllIIIIlllIIlIIIllIlIIIIIlllIllIIllIlIlIlIIlIIIlIllIlll.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI)null);
         this.lIlllIllllllIlIIlIllIlIllIlIIlIIlIlllIlIIllIlIIIIIlIlIIIIllllIIIIllIllIllIllIlIIIIIII = null;
         this.llIIIllllIIIIIIIllIIIlIIlIIIIllIllIlIIllIIIIllllIlIlIllIlIlIllIlIlIIIlllllIIlIIIIIIIl = false;
         this.IllIlIlIllIlllllIIIIIIIlIllIIllllIIIlIlllllIlIlIIIIlllIIllIIlIllllIlllIIIlIIIIIIlIIIl.f();
         return;
      }

      if (guard != null && approach) {
         me.octo.client.utils.player.llIIlllIIllIlllllllIllIlIIIIllllllIlIlIIllllllIllllIIIIlIIIlllllIlllIlIIlIlIllIIIlIIl.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.a("sneak", true);
         this.p().f();
         LocalPlayer player = this.a().player;
         if (player != null && player.isCrouching()) {
            me.octo.client.utils.player.llIIlllIIllIlllllllIllIlIIIIllllllIlIlIIllllllIllllIIIIlIIIlllllIlllIlIIlIlIllIIIlIIl.a(me.octo.client.utils.player.llIIlllIIllIlllllllIllIlIIIIllllllIlIlIIllllllIllllIIIIlIIIlllllIlllIlIIlIlIllIIIlIIl.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI, center, false, 2, null);
         } else {
            me.octo.client.utils.player.llIIlllIIllIlllllllIllIlIIIIllllllIlIlIIllllllIllllIIIIlIIIlllllIlllIlIIlIlIllIIIlIIl.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.p();
         }
         return;
      }
      if (guard != null && noSneak) {
         me.octo.client.utils.player.llIIlllIIllIlllllllIllIlIIIIllllllIlIlIIllllllIllllIIIIlIIIlllllIlllIlIIlIlIllIIIlIIl.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.p();
         me.octo.client.utils.player.llIIlllIIllIlllllllIllIlIIIIllllllIlIlIIllllllIllllIIIIlIIIlllllIlllIlIIlIlIllIIIlIIl.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.a("sneak", false);
         return;
      }
      if (guard != null && (sneakOnly || !fromPlayer)) {
         me.octo.client.utils.player.llIIlllIIllIlllllllIllIlIIIIllllllIlIlIIllllllIllllIIIIlIIIlllllIlllIlIIlIlIllIIIlIIl.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.p();
         me.octo.client.utils.player.llIIlllIIllIlllllllIllIlIIIIllllllIlIlIIllllllIllllIIIIlIIIlllllIlllIlIIlIlIllIIIlIIl.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.a("sneak", true);
         return;
      }

      if (guard != null && !Intrinsics.areEqual(this.lIlllIllllllIlIIlIllIlIllIlIIlIIlIlllIlIIllIlIIIIIlIlIIIIllllIIIIllIllIllIllIlIIIIIII, target.a())) {
         this.lIlllIllllllIlIIlIllIlIllIlIIlIIlIlllIlIIllIlIIIIIlIlIIIIllllIIIIllIllIllIllIlIIIIIII = target.a();
         this.llIIIllllIIIIIIIllIIIlIIlIIIIllIllIlIIllIIIIllllIlIlIllIlIlIllIlIlIIIlllllIIlIIIIIIIl = false;
      }
      if (guard == null ? fromPlayer : !crouchReach && standReach) {
         this.llIIIllllIIIIIIIllIIIlIIlIIIIllIllIlIIllIIIIllllIlIlIllIlIlIllIlIlIIIlllllIIlIIIIIIIl = true;
      }
      Vec3 point = target.d();
      if (point == null) {
         point = center;
      }
      if (lllIlIlIIlIIIIIlllllIlIlIIlIIIIllIlIlllIIllIIlIIlIIllIIllllIIIIIlIIlIlllllllIIlIIlllI.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.d().al() && guard != null && standReach && distance > 4.0
         && position.add(0.0, 1.62, 0.0).distanceToSqr(point) < position.add(0.0, 1.27, 0.0).distanceToSqr(point)) {
         this.llIIIllllIIIIIIIllIIIlIIlIIIIllIllIlIIllIIIIllllIlIlIllIlIlIllIlIlIIIlllllIIlIIIIIIIl = true;
      }

      Vec3 middle = new Vec3(Math.floor(position.x) + 0.5, position.y, Math.floor(position.z) + 0.5);
      boolean centered = lllIlIlIIlIIIIIlllllIlIlIIlIIIIllIlIlllIIllIIlIIlIIllIIllllIIIIIlIIlIlllllllIIlIIlllI.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.d().al() || guard != null && me.octo.client.utils.IlIIIllIllIIIIIIIIllIIIIIlIlIIIlIllIlllIlIlIlIIIllIlIIIlIIlIlIllIllIIlllIlllIllllIlIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.c(position, middle) < 0.2;
      if (guard != null && this.llIIIllllIIIIIIIllIIIlIIlIIIIllIllIlIIllIIIIllllIlIlIllIlIlIllIlIlIIIlllllIIlIIIIIIIl && standReach && !centered) {
         me.octo.client.utils.player.llIIlllIIllIlllllllIllIlIIIIllllllIlIlIIllllllIllllIIIIlIIIlllllIlllIlIIlIlIllIIIlIIl.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.a("sneak", true);
         LocalPlayer player = this.a().player;
         if (player != null && player.isCrouching()) {
            me.octo.client.utils.player.llIIlllIIllIlllllllIllIlIIIIllllllIlIlIIllllllIllllIIIIlIIIlllllIlllIlIIlIlIllIIIlIIl.a(me.octo.client.utils.player.llIIlllIIllIlllllllIllIlIIIIllllllIlIlIIllllllIllllIIIIlIIIlllllIlllIlIIlIlIllIIIlIIl.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI, position, middle, false, 0.0, 8, null);
         } else {
            me.octo.client.utils.player.llIIlllIIllIlllllllIllIlIIIIllllllIlIlIIllllllIllllIIIIlIIIlllllIlllIlIIlIlIllIIIlIIl.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.p();
         }
         return;
      }

      if (guard != null) {
         me.octo.client.utils.player.llIIlllIIllIlllllllIllIlIIIIllllllIlIlIIllllllIllllIIIIlIIIlllllIlllIlIIlIlIllIIIlIIl.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.p();
      }
      LocalPlayer player = this.a().player;
      Vec3 velocity = player == null ? null : player.getDeltaMovement();
      boolean sneak;
      if (guard == null) {
         sneak = velocity.x * velocity.x + velocity.z * velocity.z != 1.0E-4;
      } else {
         if (velocity == null || velocity.x * velocity.x + velocity.z * velocity.z >= 1.0E-4) {
            this.lllllIIIlIIllIIlIllIIIIlIIlIIllIlIlIIlIlIIlIllIIlIIlIIlIIlIlIllIllIIIlllIIlIlllIlIIlI.f();
         }
         sneak = !(this.llIIIllllIIIIIIIllIIIlIIlIIIIllIllIlIIllIIIIllllIlIlIllIlIlIllIlIlIIIlllllIIlIIIIIIIl && standReach && this.lllllIIIlIIllIIlIllIIIIlIIlIIllIlIlIIlIlIIlIllIIlIIlIIlIIlIlIllIllIIIlllIIlIlllIlIIlI.a((Number)Integer.valueOf(50)));
      }
      me.octo.client.utils.player.llIIlllIIllIlllllllIllIlIIIIllllllIlIlIIllllllIllllIIIIlIIIlllllIlllIlIIlIlIllIIIlIIl.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.a("sneak", sneak);
   }

   private final boolean a(
      IIIlIIlIIlIIlllllIIIIlllIllllllllIIIIlllIIlIIIllIlIIIIIlllIllIIllIlIlIlIIlIIIlIllIlll.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI target,
      Vec3 eye
   ) {
      if (IlIIllIlIllIlIlllIIIIIllIIlIlllIlIIlllllIlIlIIlIIllIIIIIIlIlllIlIlIllIIlIlIlIlIlIIlII.llllIllIIlllIllIIlllIllIIIIlIlIIIIIllIIIlIlllIIllIIllllllIlIlllIIIllIlIIlIlIIllIIIIll.d() == null) {
         return false;
      }
      ClientLevel level = this.a().level;
      if (level == null) {
         return false;
      }

      double x = target.a().getX();
      double y = target.a().getY();
      double z = target.a().getZ();
      BlockState state = level.getBlockState(target.a());
      Intrinsics.checkNotNullExpressionValue(state, "getBlockState(...)");
      List<AABB> shapes = state.getShape(level, target.a()).toAabbs();
      Intrinsics.checkNotNullExpressionValue(shapes, "toAabbs(...)");
      List<AABB> boxes = new ArrayList<>(CollectionsKt.collectionSizeOrDefault(shapes, 10));
      for (AABB shape : shapes) {
         boxes.add(shape.move(x, y, z));
      }

      if (boxes.isEmpty()) {
         boxes = CollectionsKt.listOf(me.octo.client.utils.lIllIIlIlIlIlllllIlIIIIlIIlllllllIlllIllIIIlllIIlIIlIllllllllIlIlIlllIlIIIIllIlIIIllI.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.a(target.a(), state));
      }
      for (AABB box : boxes) {
         Intrinsics.checkNotNullExpressionValue(box, "next(...)");
         Vec3 nearest = me.octo.client.utils.lIllIIlIlIlIlllllIlIIIIlIIlllllllIlllIllIIIlllIIlIIlIllllllllIlIlIlllIlIIIIllIlIIIllI.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.a(eye, box);
         if (eye.distanceToSqr(nearest) > 19.802500000000002) {
            continue;
         }
         if (this.a(eye, nearest, target.a())) {
            return true;
         }
         List<Vec3> samples = this.a(box, eye);
         if (!samples.isEmpty()) {
            for (Vec3 sample : samples) {
               if (eye.distanceToSqr(sample) <= 19.802500000000002 && this.a(eye, sample, target.a())) {
                  return true;
               }
            }
         }
      }
      return false;
   }

   private final Vec3 a(
      Vec3 eye,
      IIIlIIlIIlIIlllllIIIIlllIllllllllIIIIlllIIlIIIllIlIIIIIlllIllIIllIlIlIlIIlIIIlIllIlll.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI target
   ) {
      if (IlIIllIlIllIlIlllIIIIIllIIlIlllIlIIlllllIlIlIIlIIllIIIIIIlIlllIlIlIllIIlIlIlIlIlIIlII.llllIllIIlllIllIIlllIllIIIIlIlIIIIIllIIIlIlllIIllIIllllllIlIlllIIIllIlIIlIlIIllIIIIll.d() == null) {
         return target.c();
      }
      ClientLevel level = this.a().level;
      if (level == null) {
         return target.c();
      }

      double x = target.a().getX();
      double y = target.a().getY();
      double z = target.a().getZ();
      List<AABB> shapes = level.getBlockState(target.a()).getShape(level, target.a()).toAabbs();
      Intrinsics.checkNotNullExpressionValue(shapes, "toAabbs(...)");
      List<AABB> boxes = new ArrayList<>(CollectionsKt.collectionSizeOrDefault(shapes, 10));
      for (AABB shape : shapes) {
         boxes.add(shape.move(x, y, z));
      }
      if (boxes.isEmpty()) {
         return target.c();
      }

      List<Vec3> points = new ArrayList<>();
      for (AABB box : boxes) {
         var sampler = me.octo.client.utils.llIIlIllllIllllIlIIIlllIllllIlllIlIllIIIIlIlIlllIIIllIIlllIIllllIlllIIIllIlIIIIIIIlll.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl;
         Intrinsics.checkNotNull(box);
         List<Vec3> samples = me.octo.client.utils.llIIlIllllIllllIlIIIlllIllllIlllIlIllIIIIlIlIlllIIIllIIlllIIllllIlllIIIllIlIIIIIIIlll.a(sampler, box, 0.25, 0.0, eye, 0.0, 20, null);
         CollectionsKt.addAll(points, CollectionsKt.plus(samples, me.octo.client.utils.lIllIIlIlIlIlllllIlIIIIlIIlllllllIlllIllIIIlllIIlIIlIllllllllIlIlIlllIlIIIIllIlIIIllI.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.a(eye, box)));
      }
      List<Vec3> visible = new ArrayList<>();
      for (Vec3 point : points) {
         if (eye.distanceToSqr(point) <= 19.802500000000002 && this.a(eye, point, target.a())) {
            visible.add(point);
         }
      }
      List<Vec3> solid = new ArrayList<>();
      for (Vec3 point : visible) {
         if (IIIlIIlIIlIIlllllIIIIlllIllllllllIIIIlllIIlIIIllIlIIIIIlllIllIIllIlIlIlIIlIIIlIllIlll.a(this, point, target.a(), eye, 0.0, 8, null)) {
            solid.add(point);
         }
      }

      for (int pass = 0; pass < 3; pass++) {
         Iterator<Vec3> it = (pass == 0 ? solid : pass == 1 ? visible : points).iterator();
         if (!it.hasNext()) {
            continue;
         }
         Vec3 nearest = it.next();
         if (it.hasNext()) {
            double best = eye.distanceToSqr(nearest);
            do {
               Vec3 next = it.next();
               double distance = eye.distanceToSqr(next);
               if (Double.compare(best, distance) > 0) {
                  nearest = next;
                  best = distance;
               }
            } while (it.hasNext());
         }
         if (nearest != null) {
            return nearest;
         }
      }
      return target.c();
   }

   private final boolean a(BlockState var1) {
      String var2;
      Object var9;
      var var3 = IllllIllIlIIIllIlIIlIIllllIllIIllllIIIllIllIIllllIIllIlIlllllIlIlIIIIIllllIIlIlIIllIl;
      var9 = IlIIllIlIllIlIlllIIIIIllIIlIlllIlIIlllllIlIlIIlIIllIIIIIIlIlllIlIlIllIIlIlIlIlIlIIlII.llllIllIIlllIllIIlllIllIIIIlIlIIIIIllIIIlIlllIIllIIllllllIlIlllIIIllIlIIlIlIIllIIIIll.d();
      boolean var4 = false;
      var2 = (String)var9;
      var9 = var3;
      label36:
      if (var2 != null) {
         if (var3 instanceof Collection) {
            var9 = (Collection)var3;
            if (var2 == null) {
               break label36;
            }

            if (((Collection<?>)var9).isEmpty()) {
               return false;
            }
         }

         var9 = var3;
      }

      for (Object var6 : (Iterable<?>)(var9)) {
         Block var7 = (Block)var6;
         boolean var8 = false;
         boolean var10 = var1.is(var7);

         while (var10) {
            var10 = true;
            if (var2 != null) {
               return true;
            }
         }
      }

      return false;
   }

   private final boolean a(Vec3 eye, Vec3 point, BlockPos target) {
      if (IlIIllIlIllIlIlllIIIIIllIIlIlllIlIIlllllIlIlIIlIIllIIIIIIlIlllIlIlIllIIlIlIlIlIlIIlII.llllIllIIlllIllIIlllIllIIIIlIlIIIIIllIIIlIlllIIllIIllllllIlIlllIIIllIlIIlIlIIllIIIIll.d() == null) {
         return false;
      }
      ClientLevel level = this.a().level;
      if (level == null) {
         return false;
      }

      BlockPos player = lllIlIlIIlIIIIIlllllIlIlIIlIIIIllIlIlllIIllIIlIIlIIllIIllllIIIIIlIIlIlllllllIIlIIlllI.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.d().al() ? me.octo.client.utils.player.IllIIlIIIIlIIIlIlIlllllIIIIlllllIlIllIllIIllIIlllIllllIIIlIIIllIIlIIIIllIlIlIIIlllIll.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.s() : null;
      Iterator<?> it = me.octo.client.utils.llIIlIllllIllllIlIIIlllIllllIlllIlIllIIIIlIlIlllIIIllIIlllIIllllIlllIIIllIlIIIIIIIlll.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.b(eye, point).iterator();
      Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
      while (it.hasNext()) {
         Object next = it.next();
         Intrinsics.checkNotNullExpressionValue(next, "next(...)");
         BlockPos pos = (BlockPos)next;
         if (Intrinsics.areEqual(pos, target)) {
            return true;
         }
         if (Intrinsics.areEqual(pos, player)) {
            return false;
         }
         BlockState state = level.getBlockState(pos);
         Intrinsics.checkNotNullExpressionValue(state, "getBlockState(...)");
         if (!state.isAir() && !this.a(state)) {
            return false;
         }
      }
      return false;
   }

   private final List<Vec3> a(AABB var1, Vec3 var2) { String var10000 = null; // PX-FIX hoist
        
      String var3;
      double var4;
      double var6;
      double var8;
      double var10;
      double var20;
      label36: {
         var4 = (var1.minX + var1.maxX) / 2.0;
         var6 = (var1.minY + var1.maxY) / 2.0;
         var8 = (var1.minZ + var1.maxZ) / 2.0;
          var10000 = IlIIllIlIllIlIlllIIIIIllIIlIlllIlIIlllllIlIlIIlIIllIIIIIIlIlllIlIlIllIIlIlIlIlIlIIlII.llllIllIIlllIllIIlllIllIIIIlIlIIIIIllIIIlIlllIIllIIllllllIlIlllIIIllIlIIlIlIIllIIIIll.d();
         var10 = 0.001;
         var3 = var10000;
         var20 = var2.x;
         double var10001 = var4;
         if (var3 != null) {
            if (var2.x < var4) {
               var20 = var1.minX + var10;
               break label36;
            }

            var20 = var1.maxX;
            var10001 = var10;
         }

         var20 -= var10001;
      }

      double var12;
      label30: {
         var12 = var20;
         var20 = var2.y;
         double var25 = var6;
         if (var3 != null) {
            if (var2.y < var6) {
               var20 = var1.minY + var10;
               break label30;
            }

            var20 = var1.maxY;
            var25 = var10;
         }

         var20 -= var25;
      }

      double var14;
      label24: {
         var14 = var20;
         var20 = var2.z;
         double var26 = var8;
         if (var3 != null) {
            if (var2.z < var8) {
               var20 = var1.minZ + var10;
               break label24;
            }

            var20 = var1.maxZ;
            var26 = var10;
         }

         var20 -= var26;
      }

      double var16 = var20;
      Vec3[] var18 = new Vec3[]{new Vec3(var12, var6, var8), new Vec3(var4, var14, var8), new Vec3(var4, var6, var16)};
      return CollectionsKt.listOf(var18);
   }

   @Nullable
   @Override
   public IIIlIIlIIlIIlllllIIIIlllIllllllllIIIIlllIIlIIIllIlIIIIIlllIllIIllIlIlIlIIlIIIlIllIlll.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI E() {
      List<IIIlIIlIIlIIlllllIIIIlllIllllllllIIIIlllIIlIIIllIlIIIIIlllIllIIllIlIlIlIIlIIIlIllIlll.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI> all = this.X();
      String guard = IlIIllIlIllIlIlllIIIIIllIIlIlllIlIIlllllIlIlIIlIIllIIIIIIlIlllIlIlIllIIlIlIlIlIlIIlII.llllIllIIlllIllIIlllIllIIIIlIlIIIIIllIIIlIlllIIllIIllllllIlIlllIIIllIlIIlIlIIllIIIIll.d();
      List<IIIlIIlIIlIIlllllIIIIlllIllllllllIIIIlllIIlIIIllIlIIIIIlllIllIIllIlIlIlIIlIIIlIllIlll.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI> candidates = new ArrayList<>();
      for (var target : all) {
         ArrayList<BlockPos> excluded = this.i();
         if (guard == null) {
            excluded.isEmpty();
            break;
         }
         if (!excluded.contains(target.a()) && !this.lIlIllIIlIlIIIIlIIIllIIIIIIlIIlIIlIlIIllIIllllllIlIIIIIlllllIlIlIIIllIlIlIIlllllIllII.contains(target.a())) {
            candidates.add(target);
         }
      }
      if (candidates.isEmpty()) {
         candidates = new ArrayList<>();
         for (var target : all) {
            boolean include = this.lIIIlIlIlIllllIllIIIIIlIlIllIIIIlIlIllllIIllllIIIlIllllIllIlIlIlllIllIlIIlIIIlIIIIlIl.contains(target.a());
            if (guard == null) {
               break;
            }
            if (include) {
               candidates.add(target);
            }
         }
      }
      if (candidates.isEmpty()) {
         candidates = new ArrayList<>();
         for (var target : all) {
            if (guard == null) {
               this.lIlIllIIlIlIIIIlIIIllIIIIIIlIIlIIlIlIIllIIllllllIlIIIIIlllllIlIlIIIllIlIlIIlllllIllII.isEmpty();
               break;
            }
            if (this.lIlIllIIlIlIIIIlIIIllIIIIIIlIIlIIlIlIIllIIllllllIlIIIIIlllllIlIlIIIllIlIlIIlllllIllII.contains(target.a())) {
               candidates.add(target);
            }
         }
      }
      if (guard != null && candidates.isEmpty()) {
         return null;
      }
      var it = (guard == null ? all : candidates).iterator();
      if (!it.hasNext()) {
         // With a late null guard, offset 504 still reads the empty collection in slot 9.
         Object previous = guard == null ? candidates : null;
         return (IIIlIIlIIlIIlllllIIIIlllIllllllllIIIIlllIIlIIIllIlIIIIIlllIllIIllIlIlIlIIlIIIlIllIlll.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI)previous;
      }
      var best = it.next();
      if (guard == null || it.hasNext()) {
         // E:490-511 sends the iterator itself to checkcast only when the guard becomes null after X().
         Object first = guard == null ? it : best;
         double score = this.b((IIIlIIlIIlIIlllllIIIIlllIllllllllIIIIlllIIlIIIllIlIIIIIlllIllIIllIlIlIlIIlIIIlIllIlll.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI)first);
         do {
            var next = it.next();
            double nextScore = this.b(next);
            if (Double.compare(score, nextScore) > 0) {
               best = next;
               score = nextScore;
            }
         } while (it.hasNext());
      }
      if (best != null) {
         this.IIIIlllIIlIIIIIlIIlIlIllIlIIIIlIllIllIlIlIIIlIIIIIIllIIIIllIllllllllIlllllIIllllIlIll = best;
      }
      return best;
   }

   private final double b(
      IIIlIIlIIlIIlllllIIIIlllIllllllllIIIIlllIIlIIIllIlIIIIIlllIllIIllIlIlIlIIlIIIlIllIlll.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI var1
   ) { String var10000 = null; // PX-FIX hoist
        
      Vec3 var3 = me.octo.client.utils.lIllIIlIlIlIlllllIlIIIIlIIlllllllIlllIllIIIlllIIlIIlIllllllllIlIlIlllIlIIIIllIlIIIllI.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI
         .d(var1.a());
      double var6 = 0.0;
      var6 += me.octo.client.utils.IlIIIllIllIIIIIIIIllIIIIIlIlIIIlIllIlllIlIlIlIIIllIlIIIlIIlIlIllIllIIlllIlllIllllIlIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl
            .b(var3, true)
         * 0.5;
       var10000 = IlIIllIlIllIlIlllIIIIIllIIlIlllIlIIlllllIlIlIIlIIllIIIIIIlIlllIlIlIllIIlIlIlIlIlIIlII.llllIllIIlllIllIIlllIllIIIIlIlIIIIIllIIIlIlllIIllIIllllllIlIlllIIIllIlIIlIlIIllIIIIll.d();
      var6 += me.octo.client.utils.player.lIlIIIlIlIllllllIllllIIIIllIlllIIllIlllIlIIllIlllllllIllIIIIlIIIIIIIIllllIIIlllIlIlII.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI
            .d(var3)
         * 0.1;
      String var2 = var10000;
      if (var2 != null && this.IIIIlllIIlIIIIIlIIlIlIllIlIIIIlIllIllIlIlIIIlIIIIIIllIIIIllIllllllllIlllllIIllllIlIll != null) {
         IIIlIIlIIlIIlllllIIIIlllIllllllllIIIIlllIIlIIIllIlIIIIIlllIllIIllIlIlIlIIlIIIlIllIlll.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI var4 = this.IIIIlllIIlIIIIIlIIlIlIllIlIIIIlIllIllIlIlIIIlIIIIIIllIIIIllIllllllllIlllllIIllllIlIll;
         boolean var5 = false;
         if (var2 != null
            && me.octo.client.utils.IlIIIllIllIIIIIIIIllIIIIIlIlIIIlIllIlllIlIlIlIIIllIlIIIlIIlIlIllIllIIlllIlllIllllIlIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl
                  .a(
                     var3,
                     me.octo.client.utils.lIllIIlIlIlIlllllIlIIIIlIIlllllllIlllIllIIIlllIIlIIlIllllllllIlIlIlllIlIIIIllIlIIIllI.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI
                        .d(var4.a())
                  )
               > 1.5) {
            var6 += 2.0;
         }
      }

      return this.a(var3, var6, 50.0);
   }

   private final List<IIIlIIlIIlIIlllllIIIIlllIllllllllIIIIlllIIlIIIllIlIIIIIlllIllIIllIlIlIlIIlIIIlIllIlll.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI> X() {
      if (IlIIllIlIllIlIlllIIIIIllIIlIlllIlIIlllllIlIlIIlIIllIIIIIIlIlllIlIlIllIIlIlIlIlIlIIlII.llllIllIIlllIllIIlllIllIIIIlIlIIIIIllIIIlIlllIIllIIllllllIlIlllIIIllIlIIlIlIIllIIIIll.d() == null) {
         return CollectionsKt.emptyList();
      }
      ClientLevel level = this.a().level;
      if (level == null) {
         return CollectionsKt.emptyList();
      }

      boolean fromPlayer = lllIlIlIIlIIIIIlllllIlIlIIlIIIIllIlIlllIIllIIlIIlIIllIIllllIIIIIlIIlIlllllllIIlIIlllI.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.d().al();
      Vec3 origin = fromPlayer ? me.octo.client.utils.player.IllIIlIIIIlIIIlIlIlllllIIIIlllllIlIllIllIIllIIlllIllllIIIlIIIllIIlIIIIllIlIlIIIlllIll.w() : me.octo.client.utils.lIllIIlIlIlIlllllIlIIIIlIIlllllllIlllIllIIIlllIIlIIlIllllllllIlIlIlllIlIIIIllIlIIIllI.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.g(this.h());
      ArrayList<Vec3> eyes = new ArrayList<>();
      if (fromPlayer) {
         if (!lllIlIlIIlIIIIIlllllIlIlIIlIIIIllIlIlllIIllIIlIIlIIllIIllllIIIIIlIIlIlllllllIIlIIlllI.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.e().c("Sneak Only")) {
            eyes.add(origin.add(0.0, 1.62, 0.0));
         }
         if (!lllIlIlIIlIIIIIlllllIlIlIIlIIIIllIlIlllIIllIIlIIlIIllIIllllIIIIIlIIlIlllllllIIlIIlllI.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.e().c("No Sneak")) {
            eyes.add(origin.add(0.0, 1.27, 0.0));
         }
      } else {
         for (Vec3 offset : this.IIIIIlIllIIIlIllIIIIIIlIlIlllIllIlIlIllIlIlIIlIlIIlIlIIllIIIlIlIlIIIlllIIIIllIlIIlIll) {
            eyes.add(origin.add(offset.x, 1.27, offset.z));
         }
         eyes.add(origin.add(0.0, 1.27, 0.0));
      }

      long now = System.currentTimeMillis();
      Function1<Entry<BlockPos, Long>, Boolean> expired = entry -> a(now, entry);
      this.IIIllIlIlIlIlIIIlIIIllllIlIlIIIIIIllIIIlllllIIlIlIIIlIlIlIlIlIlllllIllllllIlIlIIlIIll.entrySet().removeIf(entry -> a(expired, entry));
      BlockPos center = fromPlayer ? BlockPos.containing(origin) : this.h();
      Intrinsics.checkNotNull(center);

      ArrayList<IIIlIIlIIlIIlllllIIIIlllIllllllllIIIIlllIIlIIIllIlIIIIIlllIllIIllIlIlIlIIlIIIlIllIlll.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI> targets = new ArrayList<>();
      for (int dy = -6; dy <= 6; dy++) {
         for (int dx = -6; dx <= 6; dx++) {
            for (int dz = -6; dz <= 6; dz++) {
               if (dx == 0 && dz == 0 && dy <= 0) {
                  continue;
               }
               BlockPos pos = center.offset(dx, dy, dz);
               Intrinsics.checkNotNullExpressionValue(pos, "offset(...)");
               if (this.IIIllIlIlIlIlIIIlIIIllllIlIlIIIIIIllIIIlllllIIlIlIIIlIlIlIlIlIlllllIllllllIlIlIIlIIll.containsKey(pos)) {
                  continue;
               }
               BlockState state = level.getBlockState(pos);
               Intrinsics.checkNotNullExpressionValue(state, "getBlockState(...)");
               if (!this.b(state)) {
                  continue;
               }
               var target = new IIIlIIlIIlIIlllllIIIIlllIllllllllIIIIlllIIlIIIllIlIIIIIlllIllIIllIlIlIlIIlIIIlIllIlll.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI(pos, state);
               if (!eyes.isEmpty()) {
                  for (Vec3 eye : eyes) {
                     if (this.a(target, eye)) {
                        targets.add(target);
                        break;
                     }
                  }
               }
            }
         }
      }
      return CollectionsKt.toList(targets);
   }

   private final boolean b(BlockState var1) {
      String var2;
      boolean var10000;
      var2 = IlIIllIlIllIlIlllIIIIIllIIlIlllIlIIlllllIlIlIIlIIllIIIIIIlIlllIlIlIllIIlIlIlIlIlIIlII.llllIllIIlllIllIIlllIllIIIIlIlIIIIIllIIIlIlllIIllIIllllllIlIlllIIIllIlIIlIlIIllIIIIll.d();
      var10000 = lllIlIlIIlIIIIIlllllIlIlIIlIIIIllIlIlllIIllIIlIIlIIllIIllllIIIIIlIIlIlllllllIIlIIlllI.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl
         .b()
         .al();
      label115:
      if (var2 != null) {
         if (var10000) {
            var10000 = me.octo.client.utils.lIIllIlIIllIIIlIIlIIlIIllIIllIIIllIIIlIlIIlIlIlIlIlIllIllIlIIlIIIllIlIIIlIIlIIlIIIlII.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI
               .m();
            if (var2 == null) {
               break label115;
            }

            if (var10000) {
               var10000 = me.octo.client.utils.IIlIIIIlIIIIlllllIlIIlIIllIIlIIllllIlllIlIIlIIlIllIIIIlIlIllIlIIlIlIlIIlIIIIlllIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl
                  .r(var1);
               if (var2 == null) {
                  break label115;
               }

               if (var10000) {
                  return true;
               }
            }
         }

         var10000 = me.octo.client.utils.IIlIIIIlIIIIlllllIlIIlIIllIIlIIllllIlllIlIIlIIlIllIIIIlIlIllIlIIlIlIlIIlIIIIlllIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl
            .s(var1);
      }

      if (var2 != null) {
         if (var10000) {
            lIlIlIlIlllIlIlIllIIIllIIIllIIlIlIlIllllIIlIlIIIIIIIIlIIlIlIlIllllllIllllIIIlIIIIIlII var3 = lllIlIlIIlIIIIIlllllIlIlIIlIIIIllIlIlllIIllIIlIIlIIllIIllllIIIIIlIIlIlllllllIIlIIlllI.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl
               .a();
            short var10001 = -1134;
            short var10002 = -19416;
            var10000 = var3.b("Amber");
            if (var2 == null) {
               return var10000;
            }

            if (var10000) {
               return true;
            }
         }

         var10000 = me.octo.client.utils.IIlIIIIlIIIIlllllIlIIlIIllIIlIIllllIlllIlIIlIIlIllIIIIlIlIllIlIIlIlIlIIlIIIIlllIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl
            .u(var1);
      }

      if (var2 != null) {
         if (var10000) {
            lIlIlIlIlllIlIlIllIIIllIIIllIIlIlIlIllllIIlIlIIIIIIIIlIIlIlIlIllllllIllllIIIlIIIIIlII var4 = lllIlIlIIlIIIIIlllllIlIlIIlIIIIllIlIlllIIllIIlIIlIIllIIllllIIIIIlIIlIlllllllIIlIIlllI.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl
               .a();
            short var10 = -1141;
            short var16 = -16796;
            var10000 = var4.b("Jade");
            if (var2 == null) {
               return var10000;
            }

            if (var10000) {
               return true;
            }
         }

         var10000 = me.octo.client.utils.IIlIIIIlIIIIlllllIlIIlIIllIIlIIllllIlllIlIIlIIlIllIIIIlIlIllIlIIlIlIlIIlIIIIlllIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl
            .v(var1);
      }

      if (var2 != null) {
         if (var10000) {
            lIlIlIlIlllIlIlIllIIIllIIIllIIlIlIlIllllIIlIlIIIIIIIIlIIlIlIlIllllllIllllIIIlIIIIIlII var5 = lllIlIlIIlIIIIIlllllIlIlIIlIIIIllIlIlllIIllIIlIIlIIllIIllllIIIIIlIIlIlllllllIIlIIlllI.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl
               .a();
            short var11 = -1123;
            short var17 = 29378;
            var10000 = var5.b("Amethyst");
            if (var2 == null) {
               return var10000;
            }

            if (var10000) {
               return true;
            }
         }

         var10000 = me.octo.client.utils.IIlIIIIlIIIIlllllIlIIlIIllIIlIIllllIlllIlIIlIIlIllIIIIlIlIllIlIIlIlIlIIlIIIIlllIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl
            .t(var1);
      }

      if (var2 != null) {
         if (var10000) {
            lIlIlIlIlllIlIlIllIIIllIIIllIIlIlIlIllllIIlIlIIIIIIIIlIIlIlIlIllllllIllllIIIlIIIIIlII var6 = lllIlIlIIlIIIIIlllllIlIlIIlIIIIllIlIlllIIllIIlIIlIIllIIllllIIIIIlIIlIlllllllIIlIIlllI.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl
               .a();
            short var12 = -1142;
            short var18 = 10700;
            var10000 = var6.b("Sapphire");
            if (var2 == null) {
               return var10000;
            }

            if (var10000) {
               return true;
            }
         }

         var10000 = me.octo.client.utils.IIlIIIIlIIIIlllllIlIIlIIllIIlIIllllIlllIlIIlIIlIllIIIIlIlIllIlIIlIlIlIIlIIIIlllIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl
            .B(var1);
      }

      if (var2 != null) {
         if (var10000) {
            lIlIlIlIlllIlIlIllIIIllIIIllIIlIlIlIllllIIlIlIIIIIIIIlIIlIlIlIllllllIllllIIIlIIIIIlII var7 = lllIlIlIIlIIIIIlllllIlIlIIlIIIIllIlIlllIIllIIlIIlIIllIIllllIIIIIlIIlIlllllllIIlIIlllI.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl
               .a();
            short var13 = -1138;
            short var19 = 29722;
            var10000 = var7.b("Ruby");
            if (var2 == null) {
               return var10000;
            }

            if (var10000) {
               return true;
            }
         }

         var10000 = me.octo.client.utils.IIlIIIIlIIIIlllllIlIIlIIllIIlIIllllIlllIlIIlIIlIllIIIIlIlIllIlIIlIlIlIIlIIIIlllIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl
            .r(var1);
      }

      if (var2 != null) {
         if (var10000) {
            lIlIlIlIlllIlIlIllIIIllIIIllIIlIlIlIllllIIlIlIIIIIIIIlIIlIlIlIllllllIllllIIIlIIIIIlII var8 = lllIlIlIIlIIIIIlllllIlIlIIlIIIIllIlIlllIIllIIlIIlIIllIIllllIIIIIlIIlIlllllllIIlIIlllI.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl
               .a();
            short var14 = -1144;
            short var20 = 1831;
            var10000 = var8.b("Topaz");
            if (var2 == null) {
               return var10000;
            }

            if (var10000) {
               return true;
            }
         }

         var10000 = me.octo.client.utils.IIlIIIIlIIIIlllllIlIIlIIllIIlIIllllIlllIlIIlIIlIllIIIIlIlIllIlIIlIlIlIIlIIIIlllIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl
            .w(var1);
      }

      if (var2 != null) {
         if (!var10000) {
            return false;
         }

         lIlIlIlIlllIlIlIllIIIllIIIllIIlIlIlIllllIIlIlIIIIIIIIlIIlIlIlIllllllIllllIIIlIIIIIlII var9 = lllIlIlIIlIIIIIlllllIlIlIIlIIIIllIlIlllIIllIIlIIlIIllIIllllIIIIIlIIlIlllllllIIlIIlllI.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl
            .a();
         short var15 = -1131;
         short var21 = 1564;
         var10000 = var9.b("Jasper");
      }

      return var2 == null ? var10000 : var10000;
   }

   @Override
   public void c(@NotNull BlockPos var1) {
      short var10001 = -1127;
      short var10002 = 11485;
      Intrinsics.checkNotNullParameter(var1, "pos");
      me.octo.client.utils.llIIlIllllIllllIlIIIlllIllllIlllIlIllIIIIlIlIlllIIIllIIlllIIllllIlllIIIllIlIIIIIIIlll var2 = me.octo.client.utils.llIIlIllllIllllIlIIIlllIllllIlllIlIllIIIIlIlIlllIIIllIIlllIIllllIlllIIIllIlIIIIIIIlll.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl;
      Vec3 var3 = me.octo.client.utils.lIllIIlIlIlIlllllIlIIIIlIIlllllllIlllIllIIIlllIIlIIlIllllllllIlIlIlllIlIIIIllIlIIIllI.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI
         .g(var1)
         .add(this.g());
      short var10004 = -1147;
      short var10005 = -5534;
      Intrinsics.checkNotNullExpressionValue(var3, "add(...)");
      Vec3 var10003 = me.octo.client.utils.lIllIIlIlIlIlllllIlIIIIlIIlllllllIlllIllIIIlllIIlIIlIllllllllIlIlIlllIlIIIIllIlIIIllI.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI
         .g(this.lIllIIllIIllIIIlIlIlIIlllllllIllIIllIlIlIIlIlIIlIIlllIIlIlIIlIllIlIllIllIIllIlllIIlII)
         .add(this.g());
      var10005 = -1152;
      short var10006 = -3761;
      Intrinsics.checkNotNullExpressionValue(var10003, "add(...)");
      this.lIIIlIlIlIllllIllIIIIIlIlIllIIIIlIlIllllIIllllIIIlIllllIllIlIlIlllIllIlIIlIIIlIIIIlIl = CollectionsKt.toList(var2.b(var3, var10003));
      this.IIIIlllIIlIIIIIlIIlIlIllIlIIIIlIllIllIlIlIIIlIIIIIIllIIIIllIllllllllIlllllIIllllIlIll = null;
      this.lIlllIllllllIlIIlIllIlIllIlIIlIIlIlllIlIIllIlIIIIIlIlIIIIllllIIIIllIllIllIllIlIIIIIII = null;
      this.llIIIllllIIIIIIIllIIIlIIlIIIIllIllIlIIllIIIIllllIlIlIllIlIlIllIlIlIIIlllllIIlIIIIIIIl = false;
      this.llIlIIlIIIlIllIIlIIIIIllIIlllIIlIllIlllIIIllIlIlIlllIIlllIlIIIIIIIIIIIIlIlllllIlllIlI = null;
      this.IIIllIlIlIlIlIIIlIIIllllIlIlIIIIIIllIIIlllllIIlIlIIIlIlIlIlIlIlllllIllllllIlIlIIlIIll.clear();
      this.IllIlIlIllIlllllIIIIIIIlIllIIllllIIIlIlllllIlIlIIIIlllIIllIIlIllllIlllIIIlIIIIIIlIIIl.f();
      this.IIlllIllIIIIIIlIlIIIllIIlIlIllIIIIIIIIIIIIllIIIlIlllIIllIIllIIIllllIlIIllIlIIlIIIlIll = false;
      this.lIIIlIIllllIIIlIlIIllIlIIIllllIllllIlllIIIlIIIIIlIllllllllIIlIIIIllIIIIlIIIIllllllIlI.f();
      super.c(var1);
   }

   private static final boolean a(long now, Entry entry) {
      String guard = IlIIllIlIllIlIlllIIIIIllIIlIlllIlIIlllllIlIlIIlIIllIIIIIIlIlllIlIlIllIIlIlIlIlIlIIlII.llllIllIIlllIllIIlllIllIIIIlIlIIIIIllIIIlIlllIIllIIllllllIlIlllIIIllIlIIlIlIIllIIIIll.d();
      Intrinsics.checkNotNullParameter(entry, "it");
      long expiry = ((Number)entry.getValue()).longValue();
      return guard == null ? expiry != now : expiry < now;
   }

   private static final boolean a(Function1 var0, Object var1) {
      return (Boolean)var0.invoke(var1);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { byte var10000 = (byte)0; // PX-FIX hoist
        
      char[] var21 = null; // PX-FIX
      String[] var5 = new String[35];
      int var3 = 0;
      String var2 = "ÑÙZ\u0091\u0090\u000eI\u008a½Ô¯Ø\u0096ó¯ôè\u001aß_\u0012v¤Z\u0010Z`\u0017ËK`>\u0005è¬Ôc4¡\u000e*hÑ\u0088\"S'\u0082\u0099Ú.ß\u0007ç\u000b\u0013\ní\u0097õ\u009c\u0081iÆ\u0083\u0015\u0007Eè\u001d{À\u00adp\u0006{Ë¨p4 \u0006óîeïSö\r°\u0085\\7¤©h\u0093R\u000bF#\r\bÀdÔRW\u0011ö®\tÂNè{Å¼e|\u009b\u0003và¨\tödn>\u0015\u0014\u007fiØ\u0005ëñnóè\f\u008e¬\u0001y¬\u0007\u0016È\u0004qJk\b£g\u0013WDn@Á\u0004\br)ã\b\u0012%\u008ez\u001c\u0014\u009f\u000e\b\u0089rs\u0081/4þj\u0007ôÑ+\\\u0006I¨\u000b\u0081\n¿\u0097¿\u009cÈiï\u00830\nÍx\u008eÂô2\t\"\u001eõ\u0005+\fvLë\b&ã\u0086³\u0091r)¢\b\u0010× È\u0095\t{.\u0004R\u009fFÔ\u0005öõ\u001bRà\u0002\u0019\u0010\u0004yÜ>6\n\u0018\u00874=£ÍãÝC\n\u000bB2¸ôä\rgX=õ\u0082\u0012q1º¢F6\u0094\u0001;90.)ÉìÏ34\u000f;Gm\u0011è¶àÕ$ò\u0000|\u0004\u0094l";
      int var4 = "ÑÙZ\u0091\u0090\u000eI\u008a½Ô¯Ø\u0096ó¯ôè\u001aß_\u0012v¤Z\u0010Z`\u0017ËK`>\u0005è¬Ôc4¡\u000e*hÑ\u0088\"S'\u0082\u0099Ú.ß\u0007ç\u000b\u0013\ní\u0097õ\u009c\u0081iÆ\u0083\u0015\u0007Eè\u001d{À\u00adp\u0006{Ë¨p4 \u0006óîeïSö\r°\u0085\\7¤©h\u0093R\u000bF#\r\bÀdÔRW\u0011ö®\tÂNè{Å¼e|\u009b\u0003và¨\tödn>\u0015\u0014\u007fiØ\u0005ëñnóè\f\u008e¬\u0001y¬\u0007\u0016È\u0004qJk\b£g\u0013WDn@Á\u0004\br)ã\b\u0012%\u008ez\u001c\u0014\u009f\u000e\b\u0089rs\u0081/4þj\u0007ôÑ+\\\u0006I¨\u000b\u0081\n¿\u0097¿\u009cÈiï\u00830\nÍx\u008eÂô2\t\"\u001eõ\u0005+\fvLë\b&ã\u0086³\u0091r)¢\b\u0010× È\u0095\t{.\u0004R\u009fFÔ\u0005öõ\u001bRà\u0002\u0019\u0010\u0004yÜ>6\n\u0018\u00874=£ÍãÝC\n\u000bB2¸ôä\rgX=õ\u0082\u0012q1º¢F6\u0094\u0001;90.)ÉìÏ34\u000f;Gm\u0011è¶àÕ$ò\u0000|\u0004\u0094l"
         .length();
      char var1 = 5;
      int var9 = -1;

      label52:
while (true) {
          var10000 = 23;
         String var10001 = var2.substring(++var9, var9 + var1);
         byte var10002 = -1;

         while (true) {
            label47: {
               char[] var25 = var10001.toCharArray();
               int var10004 = var25.length;
               int var6 = 0;
               byte var28 = var10000;
               var21 = var25;
               int var15 = var10004;
               byte var33;
               char[] var37;
               int var10006;
               if (var10004 <= 1) {
                  var37 = var25;
                  var33 = var10000;
                  var10006 = var6;
               } else {
                  var28 = var10000;
                  var15 = var10004;
                  if (var10004 <= var6) {
                     break label47;
                  }

                  var37 = var25;
                  var33 = var10000;
                  var10006 = var6;
               }

               while (true) {
                  var37[var10006] = (char)(var37[var10006] ^ var33 ^ switch (var6 % 7) {
                     case 0 -> 124;
                     case 1 -> 36;
                     case 2 -> 17;
                     case 3 -> 126;
                     case 4 -> 80;
                     case 5 -> 61;
                     default -> 33;
                  });
                  var6++;
                  if (var28 == 0) {
                     var10006 = var28;
                     var37 = var21;
                     var33 = var28;
                  } else {
                     if (var15 <= var6) {
                        break;
                     }

                     var37 = var21;
                     var33 = var28;
                     var10006 = var6;
                  }
               }
            }

            String var30 = new String(var21).intern();
            switch (var10002) {
               case 0:
                  var5[var3++] = var30;
                  if ((var9 += var1) >= var4) {
                     c = var5;
                     d = new String[35];
                     IIlIIIIlllIlIIIlllllllIIIIllIllIIlIIllIlIlllIlIlllIIlllIlIllIllIIIIIIIlllIlIlllllIIII = new IlIIlIllIlIlllIlIllIIlIIlIlIlIlIlllIIlIIIIIIlIIIIIIIIIlllIIlIIlIIIIIIllIllllIIlllIIIl.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll(
                        (kotlin.jvm.internal.DefaultConstructorMarker) null
                     );
                     Block[] var7 = new Block[]{
                        Blocks.STONE,
                        Blocks.INFESTED_STONE,
                        Blocks.GOLD_ORE,
                        Blocks.IRON_ORE,
                        Blocks.COAL_ORE,
                        Blocks.LAPIS_ORE,
                        Blocks.DIAMOND_ORE,
                        Blocks.REDSTONE_ORE,
                        Blocks.EMERALD_ORE
                     };
                     IllllIllIlIIIllIlIIlIIllllIllIIllllIIIllIllIIllllIIllIlIlllllIlIlIIIIIllllIIlIlIIllIl = SetsKt.setOf(var7);
                     break label52;
                  }

                  var1 = var2.charAt(var9);
                  break;
               default:
                  var5[var3++] = var30;
                  if ((var9 += var1) < var4) {
                     var1 = var2.charAt(var9);
                     continue label52;
                  }

                  var2 = "ëöÑ\u0081Ù\u0002`å\u0092RpÎ¬dß\fò\u0093(8/\u0089À¿x9cÄ";
                  var4 = "ëöÑ\u0081Ù\u0002`å\u0092RpÎ¬dß\fò\u0093(8/\u0089À¿x9cÄ".length();
                  var1 = 15;
                  var9 = -1;
            }

            var10000 = 88;
            var10001 = var2.substring(++var9, var9 + var1);
            var10002 = 0;
         }
      }
   }

   private static String b(int var0, int var1) {
      int var2 = (var0 ^ -1134) & 65535;
      if (d[var2] == null) {
         char[] var3 = c[var2].toCharArray();

         short var4 = switch (var3[0] & 0xFF) {
            case 0 -> 210;
            case 1 -> 222;
            case 2 -> 165;
            case 3 -> 245;
            case 4 -> 231;
            case 5 -> 137;
            case 6 -> 9;
            case 7 -> 179;
            case 8 -> 131;
            case 9 -> 145;
            case 10 -> 198;
            case 11 -> 146;
            case 12 -> 2;
            case 13 -> 239;
            case 14 -> 126;
            case 15 -> 132;
            case 16 -> 127;
            case 17 -> 167;
            case 18 -> 218;
            case 19 -> 65;
            case 20 -> 211;
            case 21 -> 201;
            case 22 -> 151;
            case 23 -> 177;
            case 24 -> 159;
            case 25 -> 223;
            case 26 -> 76;
            case 27 -> 103;
            case 28 -> 118;
            case 29 -> 112;
            case 30 -> 3;
            case 31 -> 26;
            case 32 -> 4;
            case 33 -> 215;
            case 34 -> 119;
            case 35 -> 108;
            case 36 -> 228;
            case 37 -> 252;
            case 38 -> 153;
            case 39 -> 196;
            case 40 -> 246;
            case 41 -> 55;
            case 42 -> 156;
            case 43 -> 238;
            case 44 -> 166;
            case 45 -> 251;
            case 46 -> 90;
            case 47 -> 58;
            case 48 -> 143;
            case 49 -> 109;
            case 50 -> 154;
            case 51 -> 197;
            case 52 -> 221;
            case 53 -> 31;
            case 54 -> 63;
            case 55 -> 56;
            case 56 -> 69;
            case 57 -> 241;
            case 58 -> 150;
            case 59 -> 60;
            case 60 -> 13;
            case 61 -> 10;
            case 62 -> 21;
            case 63 -> 174;
            case 64 -> 25;
            case 65 -> 213;
            case 66 -> 147;
            case 67 -> 20;
            case 68 -> 240;
            case 69 -> 135;
            case 70 -> 224;
            case 71 -> 52;
            case 72 -> 102;
            case 73 -> 244;
            case 74 -> 234;
            case 75 -> 61;
            case 76 -> 84;
            case 77 -> 54;
            case 78 -> 121;
            case 79 -> 232;
            case 80 -> 212;
            case 81 -> 15;
            case 82 -> 130;
            case 83 -> 117;
            case 84 -> 115;
            case 85 -> 95;
            case 86 -> 176;
            case 87 -> 229;
            case 88 -> 101;
            case 89 -> 249;
            case 90 -> 200;
            case 91 -> 169;
            case 92 -> 87;
            case 93 -> 79;
            case 94 -> 254;
            case 95 -> 175;
            case 96 -> 152;
            case 97 -> 38;
            case 98 -> 188;
            case 99 -> 1;
            case 100 -> 172;
            case 101 -> 93;
            case 102 -> 133;
            case 103 -> 136;
            case 104 -> 107;
            case 105 -> 149;
            case 106 -> 49;
            case 107 -> 124;
            case 108 -> 157;
            case 109 -> 183;
            case 110 -> 43;
            case 111 -> 237;
            case 112 -> 230;
            case 113 -> 217;
            case 114 -> 67;
            case 115 -> 214;
            case 116 -> 28;
            case 117 -> 158;
            case 118 -> 32;
            case 119 -> 89;
            case 120 -> 113;
            case 121 -> 110;
            case 122 -> 19;
            case 123 -> 164;
            case 124 -> 100;
            case 125 -> 141;
            case 126 -> 250;
            case 127 -> 27;
            case 128 -> 88;
            case 129 -> 114;
            case 130 -> 138;
            case 131 -> 247;
            case 132 -> 83;
            case 133 -> 205;
            case 134 -> 0;
            case 135 -> 226;
            case 136 -> 185;
            case 137 -> 111;
            case 138 -> 180;
            case 139 -> 24;
            case 140 -> 80;
            case 141 -> 33;
            case 142 -> 248;
            case 143 -> 77;
            case 144 -> 190;
            case 145 -> 6;
            case 146 -> 14;
            case 147 -> 18;
            case 148 -> 142;
            case 149 -> 144;
            case 150 -> 191;
            case 151 -> 219;
            case 152 -> 74;
            case 153 -> 170;
            case 154 -> 155;
            case 155 -> 46;
            case 156 -> 29;
            case 157 -> 94;
            case 158 -> 12;
            case 159 -> 209;
            case 160 -> 140;
            case 161 -> 192;
            case 162 -> 195;
            case 163 -> 168;
            case 164 -> 189;
            case 165 -> 134;
            case 166 -> 7;
            case 167 -> 123;
            case 168 -> 99;
            case 169 -> 139;
            case 170 -> 173;
            case 171 -> 30;
            case 172 -> 233;
            case 173 -> 194;
            case 174 -> 71;
            case 175 -> 85;
            case 176 -> 181;
            case 177 -> 34;
            case 178 -> 37;
            case 179 -> 5;
            case 180 -> 86;
            case 181 -> 72;
            case 182 -> 98;
            case 183 -> 16;
            case 184 -> 199;
            case 185 -> 116;
            case 186 -> 45;
            case 187 -> 42;
            case 188 -> 182;
            case 189 -> 220;
            case 190 -> 122;
            case 191 -> 106;
            case 192 -> 44;
            case 193 -> 50;
            case 194 -> 216;
            case 195 -> 92;
            case 196 -> 208;
            case 197 -> 97;
            case 198 -> 11;
            case 199 -> 184;
            case 200 -> 57;
            case 201 -> 105;
            case 202 -> 81;
            case 203 -> 203;
            case 204 -> 206;
            case 205 -> 36;
            case 206 -> 104;
            case 207 -> 66;
            case 208 -> 160;
            case 209 -> 129;
            case 210 -> 64;
            case 211 -> 59;
            case 212 -> 8;
            case 213 -> 148;
            case 214 -> 51;
            case 215 -> 70;
            case 216 -> 187;
            case 217 -> 53;
            case 218 -> 225;
            case 219 -> 202;
            case 220 -> 82;
            case 221 -> 47;
            case 222 -> 255;
            case 223 -> 243;
            case 224 -> 120;
            case 225 -> 125;
            case 226 -> 204;
            case 227 -> 62;
            case 228 -> 73;
            case 229 -> 40;
            case 230 -> 68;
            case 231 -> 178;
            case 232 -> 193;
            case 233 -> 227;
            case 234 -> 253;
            case 235 -> 171;
            case 236 -> 23;
            case 237 -> 17;
            case 238 -> 128;
            case 239 -> 236;
            case 240 -> 35;
            case 241 -> 207;
            case 242 -> 96;
            case 243 -> 242;
            case 244 -> 39;
            case 245 -> 41;
            case 246 -> 186;
            case 247 -> 163;
            case 248 -> 161;
            case 249 -> 235;
            case 250 -> 78;
            case 251 -> 75;
            case 252 -> 162;
            case 253 -> 91;
            case 254 -> 22;
            default -> 48;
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

   public static final class llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll {
        // PX-FIX varargs-ctor: entry args lost by obfuscator
        public llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll(Object... px) {
        }
      public llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll(kotlin.jvm.internal.DefaultConstructorMarker px) {
         this();
      }

      private llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll() {
      }
   }
}
