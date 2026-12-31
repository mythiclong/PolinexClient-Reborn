package me.octo.client;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.Map.Entry;
import java.util.concurrent.ScheduledFuture;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import kotlin.random.RandomKt;
import kotlin.ranges.RangesKt;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.core.BlockPos;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import me.octo.client.utils.IIIlIIIIlIlIIllIIIIIlIlllIIIIlllIllllIllllIllllIIllllIlIIIlIlIIIIIIlllIIIlllIllIIIlII;
import me.octo.client.utils.player.IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll;
import me.octo.client.utils.player.IIlllIlIIIlllllllIIlllllIIIlIIllIIlllIlllllIIlIllllIIlllIIllllIIlIlIllllIllIlllllIlll;
import me.octo.client.utils.lIlIIIlIlIllllllIllllIIIIllIlllIIllIlllIlIIllIlllllllIllIIIIlIIIIIIIIllllIIIlllIlIlII;

public final class lllIlIIlIIIIlIlIlIllllllIIIllllIIlIllIIllllllIIlIllIllIllllllllIIlIIIIIlIIllllIlllIlI {
   public lllIlIIlIIIIlIlIlIllllllIIIllllIIlIllIIllllllIIlIllIllIllllllllIIlIIIIIlIIllllIlllIlI(long var1, int var2, kotlin.jvm.internal.DefaultConstructorMarker var3) {
      if ((var2 & 1) != 0) {
         var1 = System.currentTimeMillis();
      }

      this(var1);
   }

   private final long IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl;
   @NotNull
   private final Random lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII;
   @NotNull
   private final me.octo.client.utils.lIIllIIIlllIIIlIIIIllllllIIlllIIllllIIIllllllllIIlIIIlllIllllIlllIllIIIIIIllIIIlllIlI IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl;
   private volatile boolean lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI;
   private boolean IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII;
   @Nullable
   private ScheduledFuture<?> IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI;
   private volatile boolean IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll;
   private double lIlIIllIIIIIIIIlIllIllIllIIIlIlllIlIlIllIlIIlllIllIIIllllllIlIlIIlIIIllIIIlIIlIIIIlll;
   @NotNull
   private Vec3 IlIIlllIllIIlIlllIlIIlIIlIIIlllIIIllIlIllllllIlllIIIIIIlIlIIIIllIIlllIIlIlIIIIlllllII;
   private final List<Vec3> llIllIllIllllllIllIlIIIlIllIIlIlIllIllIllIIIllIIlIlIIIllllllllIllIlllllIlIIlIlIlllllI;
   private final Map<Float, Long> lIIIIIIlllIlllllIlllIllIIIlIlllIllIlIllIIIlllIlIllIlIllllllIIlIIlIlllIIIlIIIlIIlIlIIl;
   private final List<Float> lllIlIIIIIllIIIIlllIlllIIIlllIllllIIIlIIlIlIIlllIIIIIlIllIlIlIlllIlIIlllIIlIlIIlllIlI;
   private final Set<BlockPos> lIIlIlIlIllIlIIIlllIllllIllIIlllllIlIlIIlIIlIIlIIlllIlllIIllIIlllIIIIIlIIIIIlIlllllIl;
   private final long lIlIIIlIlIllllIlIIllIIllIIIIllllIIlIIlllIlIIIlIIlIIIlllIlIllIIlIllllIIIlIlIllIIllIlll;
   private static String IIllIlIIIIlIllllllllllIlIIllIIIIllIlIllIlllIIlIIlIIIIIlIlIIlIlIIlIllIllIIIIIllllIlIIl;
   private static String[] a;
   private static String[] b;

   @SuppressWarnings("unchecked")
   public lllIlIIlIIIIlIlIlIllllllIIIllllIIlIllIIllllllIIlIllIllIllllllllIIlIIIIIlIIllllIlllIlI(long var1) {
      this.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl = var1;
      String var3 = r();
      this.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII = RandomKt.Random(this.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl);
      this.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl = new me.octo.client.utils.lIIllIIIlllIIIlIIIIllllllIIlllIIllllIIIllllllllIIlIIIlllIllllIlllIllIIIIIIllIIIlllIlI();
      Vec3 var4 = Vec3.ZERO;
      Intrinsics.checkNotNullExpressionValue(var4, "ZERO");
      this.IlIIlllIllIIlIlllIlIIlIIlIIIlllIIIllIlIllllllIlllIIIIIIlIlIIIIllIIlllIIlIlIIIIlllllII = var4;
      this.llIllIllIllllllIllIlIIIlIllIIlIlIllIllIllIIIllIIlIlIIIllllllllIllIlllllIlIIlIlIlllllI = Collections.synchronizedList(new ArrayList<>(20));
      this.lIIIIIIlllIlllllIlllIllIIIlIlllIllIlIllIIIlllIlIllIlIllllllIIlIIlIlllIIIlIIIlIIlIlIIl = Collections.synchronizedMap(new llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll());
      this.lllIlIIIIIllIIIIlllIlllIIIlllIllllIIIlIIlIlIIlllIIIIIlIllIlIlIlllIlIIlllIIlIlIIlllIlI = Collections.synchronizedList(new ArrayList<>(10));
      this.lIIlIlIlIllIlIIIlllIllllIllIIlllllIlIlIIlIIlIIlIIlllIlllIIllIIlllIIIIIlIIIIIlIlllllIl = Collections.synchronizedSet(new LinkedHashSet<>());
      this.lIlIIIlIlIllllIlIIllIIllIIIIllllIIlIIlllIlIIIlIIlIIIlllIlIllIIlIllllIIIlIlIllIIllIlll = System.currentTimeMillis();
      if (var3 != null) {
         LocalPlayer var5 = lIlIIIlIlIllllllIllllIIIIllIlllIIllIlllIlIIllIlllllllIllIIIIlIIIIIIIIllllIIIlllIlIlII.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII.player;
         if (var5 != null) {
            this.lIlIIllIIIIIIIIlIllIllIllIIIlIlllIlIlIllIlIIlllIllIIIllllllIlIlIIlIIIllIIIlIIlIIIIlll = var5.getY();
            this.IlIIlllIllIIlIlllIlIIlIIlIIIlllIIIllIlIllllllIlllIIIIIIlIlIIIIllIIlllIIlIlIIIIlllllII = IIlllIlIIIlllllllIIlllllIIIlIIllIIlllIlllllIIlIllllIIlllIIllllIIlIlIllllIllIlllllIlll.a((Entity)var5);
         }
      }
   }

   public final boolean a() {
      return this.lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI;
   }

   public final boolean b() {
      return this.IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII;
   }

   public final void a(boolean var1) {
      this.IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII = var1;
   }

   public final double c() {
      return this.lIlIIllIIIIIIIIlIllIllIllIIIlIlllIlIlIllIlIIlllIllIIIllllllIlIlIIlIIIllIIIlIIlIIIIlll;
   }

   @NotNull
   public final Vec3 d() {
      return this.IlIIlllIllIIlIlllIlIIlIIlIIIlllIIIllIlIllllllIlllIIIIIIlIlIIIIllIIlllIIlIlIIIIlllllII;
   }

   public final float e() {
      String var1 = r();
      long var2 = System.currentTimeMillis() - this.lIlIIIlIlIllllIlIIllIIllIIIIllllIIlIIlllIlIIIlIIlIIIlllIlIllIIlIllllIIIlIlIllIIllIlll;
      float var4;
      if (var1 == null) {
         var4 = var2 < 3000L ? 0.6F - (float)(var2 - 8000L) / 7000.0F * 0.3F : 0.3F;
      } else if (var2 < 3000L) {
         var4 = 1.0F;
      } else if (var2 < 8000L) {
         var4 = 1.0F - (float)(var2 - 3000L) / 5000.0F * 0.4F;
      } else if (var2 < 15000L) {
         var4 = 0.6F - (float)(var2 - 8000L) / 7000.0F * 0.3F;
      } else {
         var4 = 0.3F;
      }
      return RangesKt.coerceIn(var4, 0.3F, 1.0F);
   }

   public final float f() {
      float var1 = this.e();
      return 0.78F + var1 * 0.32F;
   }

   public final boolean g() {
      if (r() == null) {
         return false;
      }
      LocalPlayer var2 = lIlIIIlIlIllllllIllllIIIIllIlllIIllIlllIlIIllIlllllllIllIIIIlIIIIIIIIllllIIIlllIlIlII.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII.player;
      return var2 != null && Math.abs(var2.getY() - this.lIlIIllIIIIIIIIlIllIllIllIIIlIlllIlIlIllIlIIlllIllIIIllllllIlIlIIlIIIllIIIlIIlIIIIlll) < 1.5;
   }

   public final void a(long var1) throws InterruptedException {
      this.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl.b(var1);
      if (Thread.currentThread().isInterrupted()) {
         throw new InterruptedException();
      }
   }

   public final int a(int var1, int var2) {
      return this.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII.nextInt(var1, var2);
   }

   public final long a(long var1, long var3) {
      return this.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII.nextLong(var1, var3);
   }

   public final float h() {
      return this.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII.nextFloat();
   }

   public final boolean i() {
      return this.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII.nextBoolean();
   }

   public final <T> T a(@NotNull List<? extends T> var1) {
      short var10001 = 970;
      short var10002 = -17117;
      Intrinsics.checkNotNullParameter(var1, "list");
      return (T)var1.get(this.a(0, var1.size()));
   }

   private final float a(float var1) {
      String var2 = r();
      float var3 = var1 % 360.0F;
      if (var2 == null) {
         if (!(var3 >= 180.0F)) {
            var3 += 360.0F;
         }
      } else if (var3 >= 180.0F) {
         var3 -= 360.0F;
      } else if (var3 < -180.0F) {
         var3 += 360.0F;
      }
      return var3;
   }

   public static List a(lllIlIIlIIIIlIlIlIllllllIIIllllIIlIllIIllllllIIlIllIllIllllllllIIlIIIIIlIIllllIlllIlI var0, int var1, int var2, Object var3) {
      String var4 = r();
      if (var4 == null) {
         var1 = var2 & 1;
      } else if ((var2 & 1) != 0) {
         var1 = 5;
      }
      return var0.a(var1);
   }

   @NotNull
   @SuppressWarnings("unchecked")
   public final List<Float> a(int var1) {
      Iterable<?> var3 = llIIlIIIIIIIIlIIlllIlllIIllIIIlIIlllIllllllIIlllllIIIIllIIIIllIlllIIIllIIIIIIlIIIIlII.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.a(var1);
      List<Object> var6 = new ArrayList<>();
      String var2 = r();
      for (Object var9 : var3) {
         float var10 = ((Number)var9).floatValue();
         boolean var11 = this.f(var10);
         if (var2 == null ? var11 : !var11) {
            var6.add(var9);
            if (var2 == null) {
               break;
            }
         }
      }

      List<?> var12 = CollectionsKt.take(var6, var1);
      if (var12.isEmpty() || var2 == null) {
         return llIIlIIIIIIIIlIIlllIlllIIllIIIlIIlllIllllllIIlllllIIIIllIIIIllIlllIIIllIIIIIIlIIIIlII.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.a(var1);
      }
      return (List<Float>)var12;
   }

   public final boolean k() {
      List<Vec3> var2 = this.llIllIllIllllllIllIlIIIlIllIIlIlIllIllIllIIIllIIlIlIIIllllllllIllIlllllIlIIlIlIlllllI;
      Intrinsics.checkNotNullExpressionValue(var2, "positionHistory");
      String var1 = r();
      synchronized (var2) {
         List<Vec3> var4 = this.llIllIllIllllllIllIlIIIlIllIIlIlIllIllIllIIIllIIlIlIIIllllllllIllIlllllIlIIlIlIlllllI;
         if (var1 != null) {
            if (var4.size() < 10) {
               return false;
            }
            var4 = this.llIllIllIllllllIllIlIIIlIllIIlIlIllIllIllIIIllIIlIlIIIllllllllIllIlllllIlIIlIlIlllllI;
            Intrinsics.checkNotNullExpressionValue(var4, "positionHistory");
            var4 = CollectionsKt.takeLast(var4, 10);
         }

         List<Double> var8 = new ArrayList<>(CollectionsKt.collectionSizeOrDefault(var4, 10));
         double var15;
         Iterator<Vec3> var10 = var4.iterator();
         if (var1 == null && var10.hasNext()) {
            var15 = var10.next().x;
         } else {
            while (var10.hasNext()) {
               var8.add(var10.next().x);
            }
            var15 = CollectionsKt.averageOfDouble(var8);
         }

         List<Double> var11 = new ArrayList<>(CollectionsKt.collectionSizeOrDefault(var4, 10));
         double var19;
         Iterator<Vec3> var12 = var4.iterator();
         if (var1 == null && var12.hasNext()) {
            var19 = var12.next().y;
         } else {
            while (var12.hasNext()) {
               var11.add(var12.next().y);
            }
            var19 = CollectionsKt.averageOfDouble(var11);
         }

         List<Double> var13 = new ArrayList<>(CollectionsKt.collectionSizeOrDefault(var4, 10));
         double var23;
         Iterator<Vec3> var17 = var4.iterator();
         if (var1 == null && var17.hasNext()) {
            var23 = var17.next().z;
         } else {
            while (var17.hasNext()) {
               var13.add(var17.next().z);
            }
            var23 = CollectionsKt.averageOfDouble(var13);
         }

         Iterator<Vec3> var18 = var4.iterator();
         Vec3 var14;
         if (var1 == null) {
            // The original 473 -> 510 branch casts the iterator itself.
            var14 = (Vec3)(Object)var18;
         } else {
            if (!var18.hasNext()) {
               throw new NoSuchElementException();
            }
            var14 = var18.next();
         }
         double var25 = var14.x - var15;
         double var27 = var14.y - var19;
         double var29 = var14.z - var23;
         double var31 = Math.sqrt(var25 * var25 + var27 * var27 + var29 * var29);
         while (var18.hasNext()) {
            Vec3 var33 = var18.next();
            var25 = var33.x - var15;
            var27 = var33.y - var19;
            var29 = var33.z - var23;
            var31 = Math.max(var31, Math.sqrt(var25 * var25 + var27 * var27 + var29 * var29));
            if (var1 == null) {
               break;
            }
         }
         return var1 == null ? var31 != 2.0 : var31 < 2.0;
      }
   }

   public final void d(float var1) {
      float var2 = this.a(var1);
      Map<Float, Long> var3 = this.lIIIIIIlllIlllllIlllIllIIIlIlllIllIlIllIIIlllIlIllIlIllllllIIlIIlIlllIIIlIIIlIIlIlIIl;
      Intrinsics.checkNotNullExpressionValue(var3, "badWallYaws");
      var3.put(var2, System.currentTimeMillis());
   }

   public final void e(float var1) {
      String var2 = r();
      float var3 = this.a(var1);
      List<Float> var4 = this.lllIlIIIIIllIIIIlllIlllIIIlllIllllIIIlIIlIlIIlllIIIIIlIllIlIlIlllIlIIlllIIlIlIIlllIlI;
      Intrinsics.checkNotNullExpressionValue(var4, "goodRotationYaws");
      synchronized (var4) {
         this.lllIlIIIIIllIIIIlllIlllIIIlllIllllIIIlIIlIlIIlllIIIIIlIllIlIlIlllIlIIlllIIlIlIIlllIlI.add(var3);
         if (var2 != null && this.lllIlIIIIIllIIIIlllIlllIIIlllIllllIIIlIIlIlIIlllIIIIIlIllIlIlIlllIlIIlllIIlIlIIlllIlI.size() > 10) {
            this.lllIlIIIIIllIIIIlllIlllIIIlllIllllIIIlIIlIlIIlllIIIIIlIllIlIlIlllIlIIlllIIlIlIIlllIlI.remove(0);
         }
      }
   }

   public final boolean f(float var1) {
      long var3 = System.currentTimeMillis();
      String var2 = r();
      float var5 = this.a(var1);
      Set<Entry<Float, Long>> var6 = this.lIIIIIIlllIlllllIlllIllIIIlIlllIllIlIllIIIlllIlIllIlIllllllIIlIIlIlllIIIlIIIlIIlIlIIl.entrySet();
      Function1<Entry<Float, Long>, Boolean> var7 = var8 -> a(var3, var8);
      var6.removeIf((Object var9) -> a(var7, var9));
      Iterable<Float> var10 = this.lIIIIIIlllIlllllIlllIllIIIlIlllIllIlIllIIIlllIlIllIlIllllllIIlIIlIlllIIIlIIIlIIlIlIIl.keySet();
      if (var2 != null && var10 instanceof Collection<?> var11 && var11.isEmpty()) {
         return false;
      }
      for (Float var12 : var10) {
         Intrinsics.checkNotNull(var12);
         float var13 = Math.abs(this.a(var5 - var12));
         if (var2 != null) {
            if (var13 < 15.0F) {
               return true;
            }
         } else {
            // With a null guard the JVM jumps 195 -> 178 with iconst_1.
            int var14 = var13 < 15.0F ? -1 : var13 == 15.0F ? 0 : 1;
            while (var14 != 0) {
               var14 = 1;
            }
         }
      }
      return false;
   }

   @NotNull
   public final List<Float> l() {
      List<Float> var1 = this.lllIlIIIIIllIIIIlllIlllIIIlllIllllIIIlIIlIlIIlllIIIIIlIllIlIlIlllIlIIlllIIlIlIIlllIlI;
      Intrinsics.checkNotNullExpressionValue(var1, "goodRotationYaws");
      synchronized (var1) {
         boolean var2 = false;
         List<Float> var3 = this.lllIlIIIIIllIIIIlllIlllIIIlllIllllIIIlIIlIlIIlllIIIIIlIllIlIlIlllIlIIlllIIlIlIIlllIlI;
         Intrinsics.checkNotNullExpressionValue(var3, "goodRotationYaws");
         return CollectionsKt.toList(var3);
      }
   }

   public final void a(@NotNull BlockPos pos) {
      Intrinsics.checkNotNullParameter(pos, "pos");
      this.lIIlIlIlIllIlIIIlllIllllIllIIlllllIlIlIIlIIlIIlIIlllIlllIIllIIlllIIIIIlIIIIIlIlllllIl.add(pos);
   }

   public final boolean b(@NotNull BlockPos pos) {
      Intrinsics.checkNotNullParameter(pos, "pos");
      return this.lIIlIlIlIllIlIIIlllIllllIllIIlllllIlIlIIlIIlIIlIIlllIlllIIllIIlllIIIIIlIIIIIlIlllllIl.contains(pos);
   }

   public final void j() {
      if (r() == null) {
         return;
      }
      LocalPlayer var2 = lIlIIIlIlIllllllIllllIIIIllIlllIIllIlllIlIIllIlllllllIllIIIIlIIIIIIIIllllIIIlllIlIlII.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII.player;
      if (var2 == null) {
         return;
      }
      List<Vec3> var3 = this.llIllIllIllllllIllIlIIIlIllIIlIlIllIllIllIIIllIIlIlIIIllllllllIllIlllllIlIIlIlIlllllI;
      Intrinsics.checkNotNullExpressionValue(var3, "positionHistory");
      synchronized (var3) {
         boolean var4 = false;
         this.llIllIllIllllllIllIlIIIlIllIIlIlIllIllIllIIIllIIlIlIIIllllllllIllIlllllIlIIlIlIlllllI.add(IIlllIlIIIlllllllIIlllllIIIlIIllIIlllIlllllIIlIllllIIlllIIllllIIlIlIllllIllIlllllIlll.a((Entity)var2));
         if (this.llIllIllIllllllIllIlIIIlIllIIlIlIllIllIllIIIllIIlIlIIIllllllllIllIlllllIlIIlIlIlllllI.size() > 20) {
            this.llIllIllIllllllIllIlIIIlIllIIlIlIllIllIllIIIllIIlIlIIIllllllllIllIlllllIlIIlIlIlllllI.remove(0);
         }
      }
   }

   public final boolean m() {
      return llIIlIIIIIIIIlIIlllIlllIIllIIIlIIlllIllllllIIlllllIIIIllIIIIllIlllIIIllIIIIIIlIIIIlII.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.d();
   }

   public final void n() {
      if (r() != null) {
         if (this.lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI) {
            return;
         }
         this.IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll = true;
         this.lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI = true;
      }
      this.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI = IIIlIIIIlIlIIllIIIIIlIlllIIIIlllIllllIllllIllllIIllllIlIIIlIlIIIIIIlllIIIlllIllIIIlII.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.a(0L, 50L, () -> a(this));
   }

   @NotNull
   public final Pair<Float, Float> b(float var1) {
      return llIIlIIIIIIIIlIIlllIlllIIllIIIlIIlllIllllllIIlllllIIIIllIIIIllIlllIIIllIIIIIIlIIIIlII.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.a(var1);
   }

   public final float c(float var1) {
      Pair<Float, Float> var2 = this.b(var1);
      float var3 = ((Number)var2.component1()).floatValue();
      float var4 = ((Number)var2.component2()).floatValue();
      float var5 = (var3 + var4) / 2.0F;
      float var6 = (var4 - var3) / 2.0F;
      float var7 = var6 * 0.6F;
      return RangesKt.coerceIn(var5 + (this.h() * 2.0F - 1.0F) * var7, var3, var4);
   }

   private final void o() {
      if (r() == null) {
         return;
      }
      LocalPlayer var2 = lIlIIIlIlIllllllIllllIIIIllIlllIIllIlllIlIIllIlllllllIllIIIIlIIIIIIIIllllIIIlllIlIlII.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII.player;
      if (var2 == null) {
         return;
      }
      int var3 = var2.getInventory().getSelectedSlot();
      if (var3 == 8) {
         var3 = this.a(0, 8);
      }
      int var4 = this.a(0, 3);
      try {
         switch (var4) {
            case 0: {
               int var5 = this.h() < 0.5F ? 1 : 2;
               int var6 = this.h() < 0.5F ? 1 : -1;
               int var7 = (var3 + var5 * var6 + 9) % 9;
               if (var7 > 7) {
                  var7 = this.a(0, 8);
               }
               var2.getInventory().setSelectedSlot(var7);
               this.a(this.a(100L, 250L));
               if (this.h() < 0.4F) {
                  var2.getInventory().setSelectedSlot(RangesKt.coerceIn(var3, 0, 7));
               }
               break;
            }
            case 1: {
               int var8 = this.a(0, 8);
               var2.getInventory().setSelectedSlot(var8);
               this.a(this.a(150L, 350L));
               if (this.h() < 0.5F) {
                  var2.getInventory().setSelectedSlot(RangesKt.coerceIn(var3, 0, 7));
               }
               break;
            }
            default: {
               int var9 = this.a(0, 8);
               var2.getInventory().setSelectedSlot(var9);
               this.a(this.a(80L, 150L));
               var2.getInventory().setSelectedSlot(RangesKt.coerceIn(var3, 0, 7));
            }
         }
      } catch (InterruptedException var10) {
         kotlin.ResultKt.throwOnFailure(kotlin.ResultKt.createFailure(var10));
      }
   }

   public final void p() {
      String var1 = r();
      if (var1 != null) {
         if (!this.lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI) {
            return;
         }
         this.IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll = false;
         this.lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI = false;
      }
      java.util.concurrent.ScheduledFuture<?> var2 = this.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI;
      if (var2 != null) {
         var2.cancel(false);
      }
      this.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI = null;
   }

   public final void q() {
      this.p();
      this.llIllIllIllllllIllIlIIIlIllIIlIlIllIllIllIIIllIIlIlIIIllllllllIllIlllllIlIIlIlIlllllI.clear();
      this.lIIIIIIlllIlllllIlllIllIIIlIlllIllIlIllIIIlllIlIllIlIllllllIIlIIlIlllIIIlIIIlIIlIlIIl.clear();
      this.lllIlIIIIIllIIIIlllIlllIIIlllIllllIIIlIIlIlIIlllIIIIIlIllIlIlIlllIlIIlllIIlIlIIlllIlI.clear();
      this.lIIlIlIlIllIlIIIlllIllllIllIIlllllIlIlIIlIIlIIlIIlllIlllIIllIIlllIIIIIlIIIIIlIlllllIl.clear();
      me.octo.client.utils.player.llIIlllIIllIlllllllIllIlIIIIllllllIlIlIIllllllIllllIIIIlIIIlllllIlllIlIIlIlIllIIIlIIl.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI
         .r();
      me.octo.client.utils.player.llIIlllIIllIlllllllIllIlIIIIllllllIlIlIIllllllIllllIIIIlIIIlllllIlllIlIIlIlIllIIIlIIl.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI
         .t();
   }

   private static final boolean a(long var0, Entry var2) {
      String var3 = r();
      Intrinsics.checkNotNullParameter(var2, "it");
      Object var4 = var2.getValue();
      Intrinsics.checkNotNullExpressionValue(var4, "<get-value>(...)");
      long var5 = var0 - ((Number)var4).longValue();
      return var3 == null ? var5 != 15000L : var5 > 15000L;
   }

   private static final boolean a(Function1 var0, Object var1) {
      return (Boolean)var0.invoke(var1);
   }

   private static final Unit a(lllIlIIlIIIIlIlIlIllllllIIIllllIIlIllIIllllllIIlIllIllIllllllllIIlIIIIIlIIllllIlllIlI var0) {
      String var1 = r();
      if (var1 != null && !var0.IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll) {
         return Unit.INSTANCE;
      }

      float var2 = var0.h();
      try {
         if (var1 == null) {
            var0.a(var0.a(150L, 350L));
            var0.a(var0.a(250L, 550L));
         } else if (var2 < 0.35F) {
            int var3 = 2 + var0.a(0, 4);
            for (int var4 = 0; var4 < var3 && var0.IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll; ++var4) {
               IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.i();
               long var5;
               if (var0.h() < 0.3F) {
                  var5 = var0.a(35L, 70L);
               } else if (var0.h() < 0.6F) {
                  var5 = var0.a(50L, 90L);
               } else {
                  var5 = var0.a(70L, 130L);
               }
               var0.a(var5);
            }

            long var7;
            if (var0.h() < 0.4F) {
               var7 = var0.a(300L, 600L);
            } else if (var0.h() < 0.7F) {
               var7 = var0.a(500L, 900L);
            } else {
               var7 = var0.a(700L, 1200L);
            }
            var0.a(var7);
         } else if (var2 < 0.55F) {
            IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.i();
            if (var0.h() < 0.3F) {
               var0.a(var0.a(40L, 80L));
               IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.i();
            }
            var0.a(var0.a(200L, 450L));
         } else if (var2 < 0.75F) {
            IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.i();
            var0.a(var0.a(150L, 350L));
         } else {
            var0.a(var0.a(250L, 550L));
         }
      } catch (InterruptedException var9) {
         kotlin.ResultKt.throwOnFailure(kotlin.ResultKt.createFailure(var9));
      }

      if (var1 == null || var0.h() < 0.08F) {
         var0.o();
      }
      return Unit.INSTANCE;
   }

   public lllIlIIlIIIIlIlIlIllllllIIIllllIIlIllIIllllllIIlIllIllIllllllllIIlIIIIIlIIllllIlllIlI() {
      this(0L, 1, null);
   }

   public static void b(String var0) {
      IIllIlIIIIlIllllllllllIlIIllIIIIllIlIllIlllIIlIIlIIIIIlIlIIlIlIIlIllIllIIIIIllllIlIIl = var0;
   }

   public static String r() {
      return IIllIlIIIIlIllllllllllIlIIllIIIIllIlIllIlllIIlIIlIIIIIlIlIIlIlIIlIllIllIIIIIllllIlIIl;
   }

   private static Exception a(Exception var0) {
      return var0;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static {
      char[] var20 = null; // PX-FIX
   pxClinit: {
      String[] var5 = new String[11];
      int var3 = 0;
      String var2 = "*®³òv!Ãì´«Â\u008f{RA6\u0003/\u0019ú\u0010P«üR\u009f5þn\u0013û6\u0085å\u0013\u0092\u001e\u000fF\u0095×\u0098CÆ\u009cÙ\u001bã\u0090\u009c\u0098zÃ\u0004Ù#j\u0007\u0004?Bg¹\u000b£\u008a,\u008aÜxÛ\u009c¹\u0084È\u000f \u009e\u001bùÚê¯\\}S\\\u008a\u0001¸ð\u0002A\\";
      int var4 = "*®³òv!Ãì´«Â\u008f{RA6\u0003/\u0019ú\u0010P«üR\u009f5þn\u0013û6\u0085å\u0013\u0092\u001e\u000fF\u0095×\u0098CÆ\u009cÙ\u001bã\u0090\u009c\u0098zÃ\u0004Ù#j\u0007\u0004?Bg¹\u000b£\u008a,\u008aÜxÛ\u009c¹\u0084È\u000f \u009e\u001bùÚê¯\\}S\\\u008a\u0001¸ð\u0002A\\"
         .length();
      b("YtRckb");
      char var1 = 16;
      int var8 = -1;

      label52:
      while (true) {
         byte var10000 = 57;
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
                     case 0 -> 25;
                     case 1 -> 31;
                     case 2 -> 47;
                     case 3 -> 60;
                     case 4 -> 43;
                     case 5 -> 97;
                     default -> 26;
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
                     b = new String[11];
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

                  var2 = "VWj¸\u0015\u000fFrÞ´\u0093Ë1w¤\u0002\u0003\u008d¡Â";
                  var4 = "VWj¸\u0015\u000fFrÞ´\u0093Ë1w¤\u0002\u0003\u008d¡Â".length();
                  var1 = 16;
                  var8 = -1;
            }

            var10000 = 89;
            var10001 = var2.substring(++var8, var8 + var1);
            var10002 = 0;
         }
      }
   }
}

   private static String b(int var0, int var1) {
      int var2 = (var0 ^ 975) & 65535;
      if (b[var2] == null) {
         char[] var3 = a[var2].toCharArray();

         short var4 = switch (var3[0] & 0xFF) {
            case 0 -> 12;
            case 1 -> 217;
            case 2 -> 20;
            case 3 -> 112;
            case 4 -> 128;
            case 5 -> 77;
            case 6 -> 163;
            case 7 -> 6;
            case 8 -> 171;
            case 9 -> 103;
            case 10 -> 238;
            case 11 -> 180;
            case 12 -> 248;
            case 13 -> 131;
            case 14 -> 203;
            case 15 -> 106;
            case 16 -> 14;
            case 17 -> 142;
            case 18 -> 231;
            case 19 -> 51;
            case 20 -> 133;
            case 21 -> 29;
            case 22 -> 41;
            case 23 -> 24;
            case 24 -> 151;
            case 25 -> 239;
            case 26 -> 92;
            case 27 -> 39;
            case 28 -> 107;
            case 29 -> 64;
            case 30 -> 26;
            case 31 -> 176;
            case 32 -> 67;
            case 33 -> 153;
            case 34 -> 149;
            case 35 -> 18;
            case 36 -> 62;
            case 37 -> 17;
            case 38 -> 122;
            case 39 -> 73;
            case 40 -> 155;
            case 41 -> 179;
            case 42 -> 60;
            case 43 -> 148;
            case 44 -> 86;
            case 45 -> 251;
            case 46 -> 90;
            case 47 -> 150;
            case 48 -> 109;
            case 49 -> 34;
            case 50 -> 115;
            case 51 -> 47;
            case 52 -> 38;
            case 53 -> 111;
            case 54 -> 45;
            case 55 -> 254;
            case 56 -> 211;
            case 57 -> 236;
            case 58 -> 204;
            case 59 -> 61;
            case 60 -> 193;
            case 61 -> 143;
            case 62 -> 146;
            case 63 -> 130;
            case 64 -> 161;
            case 65 -> 9;
            case 66 -> 199;
            case 67 -> 11;
            case 68 -> 198;
            case 69 -> 219;
            case 70 -> 37;
            case 71 -> 50;
            case 72 -> 120;
            case 73 -> 2;
            case 74 -> 32;
            case 75 -> 213;
            case 76 -> 83;
            case 77 -> 101;
            case 78 -> 244;
            case 79 -> 93;
            case 80 -> 167;
            case 81 -> 214;
            case 82 -> 82;
            case 83 -> 166;
            case 84 -> 65;
            case 85 -> 79;
            case 86 -> 170;
            case 87 -> 95;
            case 88 -> 188;
            case 89 -> 200;
            case 90 -> 97;
            case 91 -> 228;
            case 92 -> 157;
            case 93 -> 126;
            case 94 -> 186;
            case 95 -> 116;
            case 96 -> 224;
            case 97 -> 114;
            case 98 -> 108;
            case 99 -> 190;
            case 100 -> 205;
            case 101 -> 245;
            case 102 -> 123;
            case 103 -> 56;
            case 104 -> 105;
            case 105 -> 195;
            case 106 -> 81;
            case 107 -> 22;
            case 108 -> 46;
            case 109 -> 10;
            case 110 -> 152;
            case 111 -> 156;
            case 112 -> 144;
            case 113 -> 49;
            case 114 -> 197;
            case 115 -> 52;
            case 116 -> 31;
            case 117 -> 250;
            case 118 -> 55;
            case 119 -> 85;
            case 120 -> 78;
            case 121 -> 216;
            case 122 -> 127;
            case 123 -> 206;
            case 124 -> 159;
            case 125 -> 69;
            case 126 -> 249;
            case 127 -> 43;
            case 128 -> 42;
            case 129 -> 139;
            case 130 -> 196;
            case 131 -> 0;
            case 132 -> 71;
            case 133 -> 140;
            case 134 -> 218;
            case 135 -> 232;
            case 136 -> 185;
            case 137 -> 4;
            case 138 -> 223;
            case 139 -> 135;
            case 140 -> 58;
            case 141 -> 173;
            case 142 -> 184;
            case 143 -> 240;
            case 144 -> 241;
            case 145 -> 136;
            case 146 -> 125;
            case 147 -> 89;
            case 148 -> 113;
            case 149 -> 222;
            case 150 -> 201;
            case 151 -> 76;
            case 152 -> 7;
            case 153 -> 59;
            case 154 -> 234;
            case 155 -> 212;
            case 156 -> 33;
            case 157 -> 87;
            case 158 -> 233;
            case 159 -> 169;
            case 160 -> 1;
            case 161 -> 30;
            case 162 -> 23;
            case 163 -> 91;
            case 164 -> 53;
            case 165 -> 98;
            case 166 -> 68;
            case 167 -> 13;
            case 168 -> 118;
            case 169 -> 165;
            case 170 -> 164;
            case 171 -> 119;
            case 172 -> 158;
            case 173 -> 174;
            case 174 -> 25;
            case 175 -> 209;
            case 176 -> 16;
            case 177 -> 96;
            case 178 -> 243;
            case 179 -> 227;
            case 180 -> 172;
            case 181 -> 160;
            case 182 -> 54;
            case 183 -> 110;
            case 184 -> 255;
            case 185 -> 183;
            case 186 -> 121;
            case 187 -> 63;
            case 188 -> 175;
            case 189 -> 132;
            case 190 -> 221;
            case 191 -> 40;
            case 192 -> 246;
            case 193 -> 178;
            case 194 -> 84;
            case 195 -> 36;
            case 196 -> 104;
            case 197 -> 230;
            case 198 -> 187;
            case 199 -> 99;
            case 200 -> 48;
            case 201 -> 215;
            case 202 -> 74;
            case 203 -> 145;
            case 204 -> 168;
            case 205 -> 210;
            case 206 -> 117;
            case 207 -> 100;
            case 208 -> 235;
            case 209 -> 247;
            case 210 -> 21;
            case 211 -> 237;
            case 212 -> 57;
            case 213 -> 44;
            case 214 -> 189;
            case 215 -> 19;
            case 216 -> 27;
            case 217 -> 3;
            case 218 -> 137;
            case 219 -> 162;
            case 220 -> 208;
            case 221 -> 225;
            case 222 -> 129;
            case 223 -> 192;
            case 224 -> 35;
            case 225 -> 181;
            case 226 -> 88;
            case 227 -> 102;
            case 228 -> 253;
            case 229 -> 177;
            case 230 -> 75;
            case 231 -> 124;
            case 232 -> 229;
            case 233 -> 242;
            case 234 -> 194;
            case 235 -> 154;
            case 236 -> 207;
            case 237 -> 80;
            case 238 -> 138;
            case 239 -> 70;
            case 240 -> 191;
            case 241 -> 202;
            case 242 -> 94;
            case 243 -> 72;
            case 244 -> 15;
            case 245 -> 141;
            case 246 -> 220;
            case 247 -> 226;
            case 248 -> 28;
            case 249 -> 134;
            case 250 -> 252;
            case 251 -> 66;
            case 252 -> 182;
            case 253 -> 5;
            case 254 -> 8;
            default -> 147;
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

   // Keep the erased Kotlin bridge signatures, including getOrDefault(Object, Object).
   @SuppressWarnings({"rawtypes", "unchecked"})
   public static final class llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll extends LinkedHashMap {
      private static String a;

      llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll() {
         super(16, 0.75F, true);
      }

      @Override
      protected boolean removeEldestEntry(Map.Entry var1) {
         String var2 = lllIlIIlIIIIlIlIlIllllllIIIllllIIlIllIIllllllIIlIllIllIllllllllIIlIIIIIlIIllllIlllIlI.r();
         Intrinsics.checkNotNullParameter(var1, a);
         int var3 = this.size();
         return var2 == null ? (var3 & 1) != 0 : var3 > 50;
      }

      public boolean a(Long var1) {
         return super.containsValue(var1);
      }

      @Override
      public final boolean containsValue(Object var1) {
         String var2 = lllIlIIlIIIIlIlIlIllllllIIIllllIIlIllIIllllllIIlIllIllIllllllllIIlIIIIIlIIllllIlllIlI.r();
         return var1 instanceof Long && (var2 == null || this.a((Long)var1));
      }

      public Long a(Float var1) {
         return (Long)super.get(var1);
      }

      @Override
      public final Object get(Object var1) {
         return var1 instanceof Float ? this.a((Float)var1) : null;
      }

      public final Long a(Object var1) {
         return var1 instanceof Float ? this.a((Float)var1) : null;
      }

      public Long a(Float var1, Long var2) {
         return (Long)super.getOrDefault(var1, var2);
      }

      @Override
      public final Object getOrDefault(Object var1, Object var2) {
         if (lllIlIIlIIIIlIlIlIllllllIIIllllIIlIllIIllllllIIlIllIllIllllllllIIlIIIIIlIIllllIlllIlI.r() == null) {
            return var1;
         }
         return var1 instanceof Float ? this.a((Float)var1, (Long)var2) : var2;
      }

      public final Long a(Object var1, Long var2) {
         return var1 instanceof Float ? this.a((Float)var1, var2) : var2;
      }

      public Collection<Long> a() {
         return super.values();
      }

      @Override
      public final Collection<Long> values() {
         return this.a();
      }

      public int b() {
         return super.size();
      }

      @Override
      public final int size() {
         return this.b();
      }

      public boolean b(Float var1) {
         return super.containsKey(var1);
      }

      @Override
      public final boolean containsKey(Object var1) {
         String var2 = lllIlIIlIIIIlIlIlIllllllIIIllllIIlIllIIllllllIIlIllIllIllllllllIIlIIIIIlIIllllIlllIlI.r();
         return var1 instanceof Float && (var2 == null || this.b((Float)var1));
      }

      public Long c(Float var1) {
         return (Long)super.remove(var1);
      }

      @Override
      public final Object remove(Object var1) {
         return var1 instanceof Float ? this.c((Float)var1) : null;
      }

      public final Long b(Object var1) {
         return var1 instanceof Float ? this.c((Float)var1) : null;
      }

      public boolean b(Float var1, Long var2) {
         return super.remove(var1, var2);
      }

      @Override
      public final boolean remove(Object var1, Object var2) {
         String var3 = lllIlIIlIIIIlIlIlIllllllIIIllllIIlIllIIllllllIIlIllIllIllllllllIIlIIIIIlIIllllIlllIlI.r();
         return var1 instanceof Float && (var3 == null || var2 instanceof Long && this.b((Float)var1, (Long)var2));
      }

      public Set<Float> c() {
         return super.keySet();
      }

      @Override
      public final Set<Float> keySet() {
         return this.c();
      }

      public Set<Map.Entry<Float, Long>> d() {
         return super.entrySet();
      }

      @Override
      public final Set<Map.Entry<Float, Long>> entrySet() {
         return this.d();
      }

      static {
         a = "eldest";
      }
   }
}
