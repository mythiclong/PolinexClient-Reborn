package me.octo.client;

import it.unimi.dsi.fastutil.booleans.BooleanArrayList;
import it.unimi.dsi.fastutil.floats.FloatArrayList;
import it.unimi.dsi.fastutil.ints.IntArrayList;
import it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref.IntRef;
import kotlin.jvm.internal.Ref.ObjectRef;
import me.octo.client.events.impl.IIIIlllIlllIllIlllIIlIlIlIIIlIlIlllIlIlIlIIIlIlIllIlllIlIllllIlIlIIllllIllIllIlIIlIIl;
import me.octo.client.events.impl.IlIIIllIllIIIIIIIIllIIIIIlIlIIIlIllIlllIlIlIlIIIllIlIIIlIIlIlIllIllIIlllIlllIllllIlIl;
import me.octo.client.events.impl.base.EventPriority;
import me.octo.client.events.impl.base.annotations.SubscribeEvent;
import net.minecraft.core.BlockPos;
import net.minecraft.world.phys.AABB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class IIIIIlIllIlllIlllIIIIlIIIIlIllllIIllIIIIIlllIllIllllIIllllIllllllIIIIIlIlIlIIlIlIIIll {
   @NotNull
   public static IIIIIlIllIlllIlllIIIIlIIIIlIllllIIllIIIIIlllIllIllllIIllllIllllllIIIIIlIlIlIIlIlIIIll IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl;
   @NotNull
   private static ObjectArrayList<AABB> lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII;
   @NotNull
   private static IntArrayList IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl;
   @NotNull
   private static IntArrayList lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI;
   @NotNull
   private static FloatArrayList IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII;
   @NotNull
   private static IntArrayList IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI;
   @NotNull
   private static FloatArrayList IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll;
   @NotNull
   private static BooleanArrayList lIlIIllIIIIIIIIlIllIllIllIIIlIlllIlIlIllIlIIlllIllIIIllllllIlIlIIlIIIllIIIlIIlIIIIlll;
   @NotNull
   private static FloatArrayList IlIIlllIllIIlIlllIlIIlIIlIIIlllIIIllIlIllllllIlllIIIIIIlIlIIIIllIIlllIIlIlIIIIlllllII;
   @NotNull
   private static IntArrayList llIllIllIllllllIllIlIIIlIllIIlIlIllIllIllIIIllIIlIlIIIllllllllIllIlllllIlIIlIlIlllllI;
   @NotNull
   private static Object2ObjectOpenHashMap<Object, IIIIIlIllIlllIlllIIIIlIIIIlIllllIIllIIIIIlllIllIllllIIllllIllllllIIIIIlIlIlIIlIlIIIll.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll> lIIIIIIlllIlllllIlllIllIIIlIlllIllIlIllIIIlllIlIllIlIllllllIIlIIlIlllIIIlIIIlIIlIlIIl;
   @NotNull
   private static Object lllIlIIIIIllIIIIlllIlllIIIlllIllllIIIlIIlIlIIlllIIIIIlIllIlIlIlllIlIIlllIIlIlIIlllIlI;
   private static String[] a;
   private static String[] b;

   private IIIIIlIllIlllIlllIIIIlIIIIlIllllIIllIIIIIlllIllIllllIIllllIllllllIIIIIlIlIlIIlIlIIIll() {
   }

   @JvmStatic
   @JvmOverloads
   public static final void a(
      @NotNull AABB param0,
      @Nullable llllllIllIlllIllIllllIIllIlllIIIlIIIlllIIllIIIIllIIlllIIlIlIllIllIIIlIllIIIIllIIlIIll param1,
      @Nullable llllllIllIlllIllIllllIIllIlllIIIlIIIlllIIllIIIIllIIlllIIlIlIllIllIIIlIllIIIIllIIlIIll param2,
      float param3,
      @Nullable llllllIllIlllIllIllllIIllIlllIIIlIIIlllIIllIIIIllIIlllIIlIlIllIllIIIlIllIIIIllIIlIIll param4,
      @Nullable llllllIllIlllIllIllllIIllIlllIIIlIIIlllIIllIIIIllIIlllIIlIlIllIllIIIlIllIIIIllIIlIIll param5,
      float param6,
      boolean param7,
      float param8
   ) {
      boolean var9 = IIllIlllIlIIllIlIIIlllIIIIIIllllllIIlIIIIlllIIIllllIIIIIIIlIllIllIIIIllIIIlIllIlIIIlI.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll.b();
      Intrinsics.checkNotNullParameter(param0, "box");
      synchronized (lllIlIIIIIllIIIIlllIlllIIIlllIllllIIIlIIlIlIIlllIIIIIlIllIlIlIlllIlIIlllIIlIlIIlllIlI) {
         lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII.add(param0);
         IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl.add(var9 && param1 != null ? param1.h() : 0);
         lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI.add(var9 && param2 != null ? param2.h() : 0);
         IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII.add(param3);
         llIllIllIllllllIllIlIIIlIllIIlIlIllIllIllIIIllIIlIlIIIllllllllIllIlllllIlIIlIlIlllllI.add(var9 && param4 != null ? param4.h() : 0);
         IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.add(var9 && param5 != null ? param5.h() : 0);
         IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll.add(param6);
         lIlIIllIIIIIIIIlIllIllIllIIIlIlllIlIlIllIlIIlllIllIIIllllllIlIlIIlIIIllIIIlIIlIIIIlll.add(param7);
         IlIIlllIllIIlIlllIlIIlIIlIIIlllIIIllIlIllllllIlllIIIIIIlIlIIIIllIIlllIIlIlIIIIlllllII.add(param8);
      }
   }

   @JvmStatic
   @JvmOverloads
   public static final void a(
      @NotNull BlockPos var0,
      @Nullable llllllIllIlllIllIllllIIllIlllIIIlIIIlllIIllIIIIllIIlllIIlIlIllIllIIIlIllIIIIllIIlIIll var1,
      @Nullable llllllIllIlllIllIllllIIllIlllIIIlIIIlllIIllIIIIllIIlllIIlIlIllIllIIIlIllIIIIllIIlIIll var2,
      float var3,
      @Nullable llllllIllIlllIllIllllIIllIlllIIIlIIIlllIIllIIIIllIIlllIIlIlIllIllIIIlIllIIIIllIIlIIll var4,
      @Nullable llllllIllIlllIllIllllIIllIlllIIIlIIIlllIIllIIIIllIIlllIIlIlIllIllIIIlIllIIIIllIIlIIll var5,
      float var6,
      boolean var7,
      float var8
   ) {
      short var10001 = 27242;
      short var10002 = 5919;
      Intrinsics.checkNotNullParameter(var0, "pos");
      a(
         new AABB(var0.getX(), var0.getY(), var0.getZ(), var0.getX() + 1.0, var0.getY() + 1.0, var0.getZ() + 1.0),
         var1,
         var2,
         var3,
         var4,
         var5,
         var6,
         var7,
         var8
      );
   }

   @JvmStatic
   @JvmOverloads
   public static final void a(
      @NotNull Object var0,
      @NotNull AABB var1,
      @Nullable llllllIllIlllIllIllllIIllIlllIIIlIIIlllIIllIIIIllIIlllIIlIlIllIllIIIlIllIIIIllIIlIIll var2,
      @Nullable llllllIllIlllIllIllllIIllIlllIIIlIIIlllIIllIIIIllIIlllIIlIlIllIllIIIlIllIIIIllIIlIIll var3,
      float var4,
      @Nullable llllllIllIlllIllIllllIIllIlllIIIlIIIlllIIllIIIIllIIlllIIlIlIllIllIIIlIllIIIIllIIlIIll var5,
      @Nullable llllllIllIlllIllIllllIIllIlllIIIlIIIlllIIllIIIIllIIlllIIlIlIllIllIIIlIllIIIIllIIlIIll var6,
      float var7,
      boolean var8,
      float var9
   ) {
      Intrinsics.checkNotNullParameter(var0, "key");
      Intrinsics.checkNotNullParameter(var1, "box");
      synchronized (lllIlIIIIIllIIIIlllIlllIIIlllIllllIIIlIIlIlIIlllIIIIIlIllIlIlIlllIlIIlllIIlIlIIlllIlI) {
         Map<Object, IIIIIlIllIlllIlllIIIIlIIIIlIllllIIllIIIIIlllIllIllllIIllllIllllllIIIIIlIlIlIIlIlIIIll.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll> var12 = lIIIIIIlllIlllllIlllIllIIIlIlllIllIlIllIIIlllIlIllIlIllllllIIlIIlIlllIIIlIIIlIIlIlIIl;
         IIIIIlIllIlllIlllIIIIlIIIIlIllllIIllIIIIIlllIllIllllIIllllIllllllIIIIIlIlIlIIlIlIIIll.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll var13 = new IIIIIlIllIlllIlllIIIIlIIIIlIllllIIllIIIIIlllIllIllllIIllllIllllllIIIIIlIlIlIIlIlIIIll.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll(
            var1, var2 != null ? var2.h() : 0, var3 != null ? var3.h() : 0, var4,
            var5 != null ? var5.h() : 0, var6 != null ? var6.h() : 0, var7, var8, var9
         );
         var12.put(var0, var13);
      }
   }

   @JvmStatic
   @JvmOverloads
   public static final void a(
      @NotNull Object var0,
      @NotNull BlockPos var1,
      @Nullable llllllIllIlllIllIllllIIllIlllIIIlIIIlllIIllIIIIllIIlllIIlIlIllIllIIIlIllIIIIllIIlIIll var2,
      @Nullable llllllIllIlllIllIllllIIllIlllIIIlIIIlllIIllIIIIllIIlllIIlIlIllIllIIIlIllIIIIllIIlIIll var3,
      float var4,
      @Nullable llllllIllIlllIllIllllIIllIlllIIIlIIIlllIIllIIIIllIIlllIIlIlIllIllIIIlIllIIIIllIIlIIll var5,
      @Nullable llllllIllIlllIllIllllIIllIlllIIIlIIIlllIIllIIIIllIIlllIIlIlIllIllIIIlIllIIIIllIIlIIll var6,
      float var7,
      boolean var8,
      float var9
   ) {
      short var10001 = 27240;
      short var10002 = -14219;
      Intrinsics.checkNotNullParameter(var0, "key");
      var10001 = 27242;
      var10002 = 5919;
      Intrinsics.checkNotNullParameter(var1, "pos");
      a(
         var0,
         new AABB(var1.getX(), var1.getY(), var1.getZ(), var1.getX() + 1.0, var1.getY() + 1.0, var1.getZ() + 1.0),
         var2,
         var3,
         var4,
         var5,
         var6,
         var7,
         var8,
         var9
      );
   }

   public static void a(
      @NotNull AABB var0,
      @Nullable llllllIllIlllIllIllllIIllIlllIIIlIIIlllIIllIIIIllIIlllIIlIlIllIllIIIlIllIIIIllIIlIIll var1,
      @Nullable llllllIllIlllIllIllllIIllIlllIIIlIIIlllIIllIIIIllIIlllIIlIlIllIllIIIlIllIIIIllIIlIIll var2,
      float var3,
      @Nullable llllllIllIlllIllIllllIIllIlllIIIlIIIlllIIllIIIIllIIlllIIlIlIllIllIIIlIllIIIIllIIlIIll var4,
      @Nullable llllllIllIlllIllIllllIIllIlllIIIlIIIlllIIllIIIIllIIlllIIlIlIllIllIIIlIllIIIIllIIlIIll var5,
      float var6,
      boolean var7,
      float var8,
      int var9,
      Object varX
   ) { // SYNB1-defaultarg
      if (IIllIlllIlIIllIlIIIlllIIIIIIllllllIIlIIIIlllIIIllllIIIIIIIlIllIllIIIIllIIIlIllIlIIIlI.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll.b()) {
         if ((var9 & 2) != 0) { var1 = null; }
         if ((var9 & 4) != 0) { var2 = null; }
         if ((var9 & 8) != 0) { var3 = 1.5F; }
         if ((var9 & 16) != 0) { var4 = null; }
         if ((var9 & 32) != 0) { var5 = null; }
         if ((var9 & 64) != 0) { var6 = 18.0F; }
         if ((var9 & 128) != 0) { var7 = true; }
         if ((var9 & 256) != 0) { var8 = 1.5F; }
      } else if ((var9 & 2) != 0) {
         var8 = 1.5F;
      }
      a(var0, var1, var2, var3, var4, var5, var6, var7, var8);
   }

   public static void a(
      @NotNull BlockPos var0,
      @Nullable llllllIllIlllIllIllllIIllIlllIIIlIIIlllIIllIIIIllIIlllIIlIlIllIllIIIlIllIIIIllIIlIIll var1,
      @Nullable llllllIllIlllIllIllllIIllIlllIIIlIIIlllIIllIIIIllIIlllIIlIlIllIllIIIlIllIIIIllIIlIIll var2,
      float var3,
      @Nullable llllllIllIlllIllIllllIIllIlllIIIlIIIlllIIllIIIIllIIlllIIlIlIllIllIIIlIllIIIIllIIlIIll var4,
      @Nullable llllllIllIlllIllIllllIIllIlllIIIlIIIlllIIllIIIIllIIlllIIlIlIllIllIIIlIllIIIIllIIlIIll var5,
      float var6,
      boolean var7,
      float var8,
      int var9,
      Object varX
   ) { // SYNB1-defaultarg
      if (IIllIlllIlIIllIlIIIlllIIIIIIllllllIIlIIIIlllIIIllllIIIIIIIlIllIllIIIIllIIIlIllIlIIIlI.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll.b()) {
         if ((var9 & 2) != 0) { var1 = null; }
         if ((var9 & 4) != 0) { var2 = null; }
         if ((var9 & 8) != 0) { var3 = 1.5F; }
         if ((var9 & 16) != 0) { var4 = null; }
         if ((var9 & 32) != 0) { var5 = null; }
         if ((var9 & 64) != 0) { var6 = 18.0F; }
         if ((var9 & 128) != 0) { var7 = true; }
         if ((var9 & 256) != 0) { var8 = 1.5F; }
      } else if ((var9 & 2) != 0) {
         var8 = 1.5F;
      }
      a(var0, var1, var2, var3, var4, var5, var6, var7, var8);
   }

   public static void a(
      @NotNull Object var0,
      @NotNull AABB var1,
      @Nullable llllllIllIlllIllIllllIIllIlllIIIlIIIlllIIllIIIIllIIlllIIlIlIllIllIIIlIllIIIIllIIlIIll var2,
      @Nullable llllllIllIlllIllIllllIIllIlllIIIlIIIlllIIllIIIIllIIlllIIlIlIllIllIIIlIllIIIIllIIlIIll var3,
      float var4,
      @Nullable llllllIllIlllIllIllllIIllIlllIIIlIIIlllIIllIIIIllIIlllIIlIlIllIllIIIlIllIIIIllIIlIIll var5,
      @Nullable llllllIllIlllIllIllllIIllIlllIIIlIIIlllIIllIIIIllIIlllIIlIlIllIllIIIlIllIIIIllIIlIIll var6,
      float var7,
      boolean var8,
      float var9,
      int var10,
      Object varX
   ) { // SYNB1-defaultarg
      if (!IIllIlllIlIIllIlIIIlllIIIIIIllllllIIlIIIIlllIIIllllIIIIIIIlIllIllIIIIllIIIlIllIlIIIlI.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll.c()) {
         if ((var10 & 4) != 0) { var2 = null; }
         if ((var10 & 8) != 0) { var3 = null; }
         if ((var10 & 16) != 0) { var4 = 1.5F; }
         if ((var10 & 32) != 0) { var5 = null; }
         if ((var10 & 64) != 0) { var6 = null; }
         if ((var10 & 128) != 0) { var7 = 18.0F; }
         if ((var10 & 256) != 0) { var8 = true; }
         if ((var10 & 512) != 0) { var9 = 1.5F; }
      } else if ((var10 & 4) != 0) {
         var9 = 1.5F;
      }
      a(var0, var1, var2, var3, var4, var5, var6, var7, var8, var9);
   }

   public static void a(
      @NotNull Object var0,
      @NotNull BlockPos var1,
      @Nullable llllllIllIlllIllIllllIIllIlllIIIlIIIlllIIllIIIIllIIlllIIlIlIllIllIIIlIllIIIIllIIlIIll var2,
      @Nullable llllllIllIlllIllIllllIIllIlllIIIlIIIlllIIllIIIIllIIlllIIlIlIllIllIIIlIllIIIIllIIlIIll var3,
      float var4,
      @Nullable llllllIllIlllIllIllllIIllIlllIIIlIIIlllIIllIIIIllIIlllIIlIlIllIllIIIlIllIIIIllIIlIIll var5,
      @Nullable llllllIllIlllIllIllllIIllIlllIIIlIIIlllIIllIIIIllIIlllIIlIlIllIllIIIlIllIIIIllIIlIIll var6,
      float var7,
      boolean var8,
      float var9,
      int var10,
      Object varX
   ) { // SYNB1-defaultarg
      if (IIllIlllIlIIllIlIIIlllIIIIIIllllllIIlIIIIlllIIIllllIIIIIIIlIllIllIIIIllIIIlIllIlIIIlI.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll.b()) {
         if ((var10 & 4) != 0) { var2 = null; }
         if ((var10 & 8) != 0) { var3 = null; }
         if ((var10 & 16) != 0) { var4 = 1.5F; }
         if ((var10 & 32) != 0) { var5 = null; }
         if ((var10 & 64) != 0) { var6 = null; }
         if ((var10 & 128) != 0) { var7 = 18.0F; }
         if ((var10 & 256) != 0) { var8 = true; }
         if ((var10 & 512) != 0) { var9 = 1.5F; }
      } else if ((var10 & 4) != 0) {
         var9 = 1.5F;
      }
      a(var0, var1, var2, var3, var4, var5, var6, var7, var8, var9);
   }

   @JvmStatic
   public static final void a(@NotNull Object var0) {
      short var10001 = 27240;
      short var10002 = -14219;
      Intrinsics.checkNotNullParameter(var0, "key");
      Object var1 = lllIlIIIIIllIIIIlllIlllIIIlllIllllIIIlIIlIlIIlllIIIIIlIllIlIlIlllIlIIlllIIlIlIIlllIlI;
      synchronized (var1) {
         boolean var2 = false;
         IIIIIlIllIlllIlllIIIIlIIIIlIllllIIllIIIIIlllIllIllllIIllllIllllllIIIIIlIlIlIIlIlIIIll.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll var5 = (IIIIIlIllIlllIlllIIIIlIIIIlIllllIIllIIIIIlllIllIllllIIllllIllllllIIIIIlIlIlIIlIlIIIll.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll)lIIIIIIlllIlllllIlllIllIIIlIlllIllIlIllIIIlllIlIllIlIllllllIIlIIlIlllIIIlIIIlIIlIlIIl.remove(
            var0
         );
      }
   }

   // $VF: Extended synchronized range to monitorexit
   @JvmStatic
   public static final void a() {
      Object var0 = lllIlIIIIIllIIIIlllIlllIIIlllIllllIIIlIIlIlIIlllIIIIIlIllIlIlIlllIlIIlllIIlIlIIlllIlI;
      synchronized (var0) {
         boolean var1 = false;
         lIIIIIIlllIlllllIlllIllIIIlIlllIllIlIllIIIlllIlIllIlIllllllIIlIIlIlllIIIlIIIlIIlIlIIl.clear();
         Unit var4 = Unit.INSTANCE;
      }
   }

   // $VF: Extended synchronized range to monitorexit
   @JvmStatic
   public static final void b() {
      Object var0 = lllIlIIIIIllIIIIlllIlllIIIlllIllllIIIlIIlIlIIlllIIIIIlIllIlIlIlllIlIIlllIIlIlIIlllIlI;
      synchronized (var0) {
         boolean var1 = false;
         lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII.clear();
         IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl.clear();
         lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI.clear();
         IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII.clear();
         llIllIllIllllllIllIlIIIlIllIIlIlIllIllIllIIIllIIlIlIIIllllllllIllIlllllIlIIlIlIlllllI.clear();
         IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.clear();
         IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll.clear();
         lIlIIllIIIIIIIIlIllIllIllIIIlIlllIlIlIllIlIIlllIllIIIllllllIlIlIIlIIIllIIIlIIlIIIIlll.clear();
         IlIIlllIllIIlIlllIlIIlIIlIIIlllIIIllIlIllllllIlllIIIIIIlIlIIIIllIIlllIIlIlIIIIlllllII.clear();
         lIIIIIIlllIlllllIlllIllIIIlIlllIllIlIllIIIlllIlIllIlIllllllIIlIIlIlllIIIlIIIlIIlIlIIl.clear();
         Unit var4 = Unit.INSTANCE;
      }
   }

   @SubscribeEvent
   public final void a(@NotNull IIIIlllIlllIllIlllIIlIlIlIIIlIlIlllIlIlIlIIIlIlIllIlllIlIllllIlIlIIllllIllIllIlIIlIIl var1) {
      short var10001 = 27237;
      short var10002 = -16927;
      Intrinsics.checkNotNullParameter(var1, "event");
      b();
   }

   @SubscribeEvent(
      priority = EventPriority.NORMAL
   )
   public final void a(@NotNull IlIIIllIllIIIIIIIIllIIIIIlIlIIIlIllIlllIlIlIlIIIllIlIIIlIIlIlIllIllIIlllIlllIllllIlIl param1) {
      boolean var2 = IIllIlllIlIIllIlIIIlllIIIIIIllllllIIlIIIIlllIIIllllIIIIIIIlIllIllIIIIllIIIlIllIlIIIlI.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll.c();
      Intrinsics.checkNotNullParameter(param1, "event");
      if (me.octo.client.utils.lIlIIIlIlIllllllIllllIIIIllIlllIIllIlllIlIIllIlllllllIllIIIIlIIIIIIIIllllIIIlllIlIlII.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII.level == null || IIllIIIIIlIIIllIIllIIIlIIIIIllIIIIIIlllllIIllIIIlllIllIIlIIlIIlllIIIllIlIlllllIIIIlII.lIIlIlIlIllIlIIIlllIllllIllIIlllllIlIlIIlIIlIIlIIlllIlllIIllIIlllIIIIIlIIIIIlIlllllIl.aA()) {
         return;
      }

      ObjectRef<AABB[]> var3 = new ObjectRef<>();
      int[] var4;
      ObjectRef<int[]> var5 = new ObjectRef<>();
      float[] var6;
      int[] var7;
      ObjectRef<int[]> var8 = new ObjectRef<>();
      float[] var9;
      boolean[] var10;
      float[] var11;
      int var12;
      synchronized (lllIlIIIIIllIIIIlllIlllIIIlllIllllIIIlIIlIlIIlllIIIIIlIllIlIlIlllIlIIlllIIlIlIIlllIlI) {
         int var16 = lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII.size();
         int var17 = lIIIIIIlllIlllllIlllIllIIIlIlllIllIlIllIIIlllIlIllIlIllllllIIlIIlIlllIIIlIIIlIIlIlIIl.size();
         var12 = var16 + var17;
         if (!var2) {
            if (var12 == 0) {
               return;
            }
            var3.element = new AABB[var12];
         }
         var4 = new int[var12];
         var5.element = new int[var12];
         var6 = new float[var12];
         var7 = new int[var12];
         var8.element = new int[var12];
         var9 = new float[var12];
         var10 = new boolean[var12];
         var11 = new float[var12];
         int var18 = 0;
         while (var18 < var16) {
            var3.element[var18] = lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII.get(var18);
            var4[var18] = IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl.getInt(var18);
            var5.element[var18] = lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI.getInt(var18);
            var6[var18] = IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII.getFloat(var18);
            var7[var18] = llIllIllIllllllIllIlIIIlIllIIlIlIllIllIllIIIllIIlIlIIIllllllllIllIlllllIlIIlIlIlllllI.getInt(var18);
            var8.element[var18] = IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.getInt(var18);
            var9[var18] = IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll.getFloat(var18);
            var10[var18] = lIlIIllIIIIIIIIlIllIllIllIIIlIlllIlIlIllIlIIlllIllIIIllllllIlIlIIlIIIllIIIlIIlIIIIlll.getBoolean(var18);
            var11[var18] = IlIIlllIllIIlIlllIlIIlIIlIIIlllIIIllIlIllllllIlllIIIIIIlIlIIIIllIIlllIIlIlIIIIlllllII.getFloat(var18);
            var18++;
         }
         var var19 = lIIIIIIlllIlllllIlllIllIIIlIlllIllIlIllIIIlllIlIllIlIllllllIIlIIlIlllIIIlIIIlIIlIlIIl.values().iterator();
         Intrinsics.checkNotNullExpressionValue(var19, "iterator(...)");
         while (var19.hasNext()) {
            IIIIIlIllIlllIlllIIIIlIIIIlIllllIIllIIIIIlllIllIllllIIllllIllllllIIIIIlIlIlIIlIlIIIll.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll var20 = var19.next();
            var3.element[var18] = var20.a();
            var4[var18] = var20.b();
            var5.element[var18] = var20.c();
            var6[var18] = var20.d();
            var7[var18] = var20.e();
            var8.element[var18] = var20.f();
            var9[var18] = var20.g();
            var10[var18] = var20.h();
            var11[var18] = var20.i();
            var18++;
         }
         IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.c();
      }

      var var13 = me.octo.client.utils.lIlIIIlIlIllllllIllllIIIIllIlllIIllIlllIlIIllIlllllllIllIIIIlIIIIIIIIllllIIIlllIlIlII.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII.gameRenderer.getMainCamera().position();
      Intrinsics.checkNotNullExpressionValue(var13, "position(...)");
      int[] var16 = new int[var12];
      IntRef var17 = new IntRef();
      for (int var18 = 0; var18 < var12; var18++) {
         AABB var19 = var3.element[var18];
         if (var19 != null) {
            double var26 = (var19.minX + var19.maxX) * 0.5 - var13.x;
            double var28 = (var19.minY + var19.maxY) * 0.5 - var13.y;
            double var30 = (var19.minZ + var19.maxZ) * 0.5 - var13.z;
            if (!(var26 * var26 + var28 * var28 + var30 * var30 > 16384.0) && me.octo.client.utils.llllIllllllIllllIlIlllllllIllIIlIlllIIIlllllllIlIIIlIIIlIIIIllIIllllIlIlIIIllIIlIIIlI.a(var19)) {
               var16[var17.element++] = var18;
            }
         }
      }
      if (var17.element == 0) {
         return;
      }
      for (int var18 = 0, var19 = var17.element; var18 < var19; var18++) {
         int var20 = var16[var18];
         int var21 = var4[var20];
         if ((var21 >>> 24) != 0) {
            AABB var22 = var3.element[var20];
            Intrinsics.checkNotNull(var22);
            IlIIIIIlllIIIIIIIlIlIIIIIIIIIlIllIllllllIlIlIlIllllllIlIIlIIIIlIllIIllIllIIIIlIIIlIII.a(var22, var21);
         }
      }
      float var18 = 0.0F;
      boolean var19 = false;
      for (int var20 = 0, var21 = var17.element; var20 < var21; var20++) {
         int var22 = var16[var20];
         if ((var5.element[var22] >>> 24) != 0) {
            var19 = true;
            if (var6[var22] > var18) {
               var18 = var6[var22];
            }
         }
      }
      if (var19) {
         lIlIIIllllIllllllllIlIIIllIIIIIIIIlIllllllIIllIlllIIIIIlIllIIIIIIlllIlIllIIIIlIIlllIl.a(var18);
         lIlIIIllllIllllllllIlIIIllIIIIIIIIlIllllllIIllIlllIIIIIlIllIIIIIIlllIlIllIIIIlIIlllIl.a(param1.k(), var4x -> a(var17, var16, var5, var3, var4x));
      }
      float var20 = 0.0F;
      float var21 = 0.0F;
      boolean var22 = false;
      boolean var23 = true;
      for (int var24 = 0, var25 = var17.element; var24 < var25; var24++) {
         int var26 = var16[var24];
         if ((var8.element[var26] >>> 24) != 0) {
            var22 = true;
            if (var9[var26] > var20) {
               var20 = var9[var26];
            }
            if (var11[var26] > var21) {
               var21 = var11[var26];
            }
            if (!var10[var26]) {
               var23 = false;
            }
         }
      }
      if (var22) {
         lIlIIIllllIllllllllIlIIIllIIIIIIIIlIllllllIIllIlllIIIIIlIllIIIIIIlllIlIllIIIIlIIlllIl.c(var21 > 0.0F ? var21 : 1.5F);
         lIlIIIllllIllllllllIlIIIllIIIIIIIIlIllllllIIllIlllIIIIIlIllIIIIIIlllIlIllIIIIlIIlllIl.b(var20);
         lIlIIIllllIllllllllIlIIIllIIIIIIIIlIllllllIIllIlllIIIIIlIllIIIIIIlllIlIllIIIIlIIlllIl.a(var23);
         lIlIIIllllIllllllllIlIIIllIIIIIIIIlIllllllIIllIlllIIIIIlIllIIIIIIlllIlIllIIIIlIIlllIl.b(param1.k(), var4x -> b(var17, var16, var8, var3, var4x));
      }

      boolean var24 = false;
      for (int var25 = 0, var26 = var17.element; var25 < var26; var25++) {
         if ((var7[var16[var25]] >>> 24) != 0) {
            var24 = true;
            break;
         }
      }
      if (var24) {
         var var25 = param1.k();
         var var26 = me.octo.client.utils.lIlIIIlIlIllllllIllllIIIIllIlllIIllIlllIlIIllIlllllllIllIIIIlIIIIIIIIllllIIIlllIlIlII.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII.getMainRenderTarget();
         Intrinsics.checkNotNullExpressionValue(var26, "getMainRenderTarget(...)");
         IIllIlIllIllllIIllllllIIlIlIIIlllIlIIllIllIllIIlIIIlIlIIIllIIIllllIlIIIIllllIIlIlIlIl var27 = IIllIlIllIllllIIllllllIIlIlIIIlllIlIIllIllIllIIlIIIlIlIIIllIIIllllIlIIIIllllIIlIlIlIl.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII;
         var var28 = me.octo.client.utils.lIlIIIlIlIllllllIllllIIIIllIlllIIllIlllIlIIllIlllllllIllIIIIlIIIIIIIIllllIIIlllIlIlII.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII.gameRenderer.getMainCamera();
         Intrinsics.checkNotNullExpressionValue(var28, "getMainCamera(...)");
         org.lwjgl.opengl.GL11C.glEnable(2848);
         IIllIlllIlIIllIlIIIlllIIIIIIllllllIIlIIIIlllIIIllllIIIIIIIlIllIllIIIIllIIIlIllIlIIIlI var30 = IIllIlllIlIIllIlIIIlllIIIIIIllllllIIlIIIIlllIIIllllIIIIIIIlIllIllIIIIllIIIlIllIlIIIlI.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.b(var26, var25, var28);
         try {
            IIllIlIllIllllIIllllllIIlIlIIIlllIlIIllIllIllIIlIIIlIlIIIllIIIllllIlIIIIllllIIlIlIlIl var34 = switch (lllIIIlIIIlllllIllIIIllllIlIlIIIIllIIlIIIlIlIIlIllIlllIIllIlIlIIlllIIIlIlIIIIIlllllll$llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl[var27.ordinal()]) {
               case 1 -> IIllIlIllIllllIIllllllIIlIlIIIlllIlIIllIllIllIIlIIIlIlIIIllIIIllllIlIIIIllllIIlIlIlIl.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII;
               case 2 -> IIllIlIllIllllIIllllllIIlIlIIIlllIlIIllIllIllIIlIIIlIlIIIllIIIllllIlIIIIllllIIlIlIlIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl;
               default -> throw new NoWhenBranchMatchedException();
            };
            IIllIlIllIllllIIllllllIIlIlIIIlllIlIIllIllIllIIlIIIlIlIIIllIIIllllIlIIIIllllIIlIlIlIl var36 = var30.d();
            var30.a(var34);
            try {
               var var41 = var30.b();
               var41.pushPose();
               try {
                  var var45 = var30.c().position();
                  Intrinsics.checkNotNullExpressionValue(var45, "position(...)");
                  var41.translate(-var45.x, -var45.y, -var45.z);
                  var var53 = var30.a(IIIlIIIIlIlllllllllIlIIllIIIIIIIIIIIIlllIIIlIllIIIlIllIllIIIllIIIIlllIlIlIIllIIIIlIIl.llIllIllIllllllIllIlIIIlIllIIlIlIllIllIllIIIllIIlIlIIIllllllllIllIlllllIlIIlIlIlllllI, kotlin.collections.MapsKt.emptyMap(), kotlin.collections.MapsKt.emptyMap());
                  try {
                     var var54 = var30.b().last();
                     Intrinsics.checkNotNullExpressionValue(var54, "last(...)");
                     var var57 = var54.pose();
                     Intrinsics.checkNotNullExpressionValue(var57, "pose(...)");
                     for (int var58 = 0, var59 = var17.element; var58 < var59; var58++) {
                        int var60 = var16[var58];
                        int var61 = var7[var60];
                        if ((var61 >>> 24) != 0) {
                           AABB var62 = var3.element[var60];
                           Intrinsics.checkNotNull(var62);
                           lIllIlIIIIIIIIlllIIIIlIIIlIlIlIlIlIIIlIIlIIlllIllIIIIlllIIlIIIIlIlllIIIlIIllllIlllllI.b(var53, var57, var62, new llllllIllIlllIllIllllIIllIlllIIIlIIIlllIIllIIIIllIIlllIIlIlIllIllIIIlIllIIIIllIIlIIll(var61), 0, 8, null);
                        }
                     }
                  } finally {
                     IIllIlllIlIIllIlIIIlllIIIIIIllllllIIlIIIIlllIIIllllIIIIIIIlIllIllIIIIllIIIlIllIlIIIlI.a(var30, var53, false, 2, null);
                  }
               } finally {
                  var41.popPose();
               }
            } finally {
               var30.a(var36);
            }
         } finally {
            var30.f();
            org.lwjgl.opengl.GL11C.glDisable(2848);
         }
      }
   }

   private final void c() {
      lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII.clear();
      IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl.clear();
      lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI.clear();
      IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII.clear();
      llIllIllIllllllIllIlIIIlIllIIlIlIllIllIllIIIllIIlIlIIIllllllllIllIlllllIlIIlIlIlllllI.clear();
      IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.clear();
      IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll.clear();
      lIlIIllIIIIIIIIlIllIllIllIIIlIlllIlIlIllIlIIlllIllIIIllllllIlIlIIlIIIllIIIlIIlIIIIlll.clear();
   }

   @JvmStatic
   @JvmOverloads
   public static final void a(
      @NotNull AABB var0,
      @Nullable llllllIllIlllIllIllllIIllIlllIIIlIIIlllIIllIIIIllIIlllIIlIlIllIllIIIlIllIIIIllIIlIIll var1,
      @Nullable llllllIllIlllIllIllllIIllIlllIIIlIIIlllIIllIIIIllIIlllIIlIlIllIllIIIlIllIIIIllIIlIIll var2,
      float var3,
      @Nullable llllllIllIlllIllIllllIIllIlllIIIlIIIlllIIllIIIIllIIlllIIlIlIllIllIIIlIllIIIIllIIlIIll var4,
      @Nullable llllllIllIlllIllIllllIIllIlllIIIlIIIlllIIllIIIIllIIlllIIlIlIllIllIIIlIllIIIIllIIlIIll var5,
      float var6,
      boolean var7
   ) {
      short var10001 = 27248;
      short var10002 = 2956;
      Intrinsics.checkNotNullParameter(var0, "box");
      a(var0, var1, var2, var3, var4, var5, var6, var7, 0.0F, 256, null);
   }

   @JvmStatic
   @JvmOverloads
   public static final void a(
      @NotNull AABB var0,
      @Nullable llllllIllIlllIllIllllIIllIlllIIIlIIIlllIIllIIIIllIIlllIIlIlIllIllIIIlIllIIIIllIIlIIll var1,
      @Nullable llllllIllIlllIllIllllIIllIlllIIIlIIIlllIIllIIIIllIIlllIIlIlIllIllIIIlIllIIIIllIIlIIll var2,
      float var3,
      @Nullable llllllIllIlllIllIllllIIllIlllIIIlIIIlllIIllIIIIllIIlllIIlIlIllIllIIIlIllIIIIllIIlIIll var4,
      @Nullable llllllIllIlllIllIllllIIllIlllIIIlIIIlllIIllIIIIllIIlllIIlIlIllIllIIIlIllIIIIllIIlIIll var5,
      float var6
   ) {
      short var10001 = 27248;
      short var10002 = 2956;
      Intrinsics.checkNotNullParameter(var0, "box");
      a(var0, var1, var2, var3, var4, var5, var6, false, 0.0F, 384, null);
   }

   @JvmStatic
   @JvmOverloads
   public static final void a(
      @NotNull AABB var0,
      @Nullable llllllIllIlllIllIllllIIllIlllIIIlIIIlllIIllIIIIllIIlllIIlIlIllIllIIIlIllIIIIllIIlIIll var1,
      @Nullable llllllIllIlllIllIllllIIllIlllIIIlIIIlllIIllIIIIllIIlllIIlIlIllIllIIIlIllIIIIllIIlIIll var2,
      float var3,
      @Nullable llllllIllIlllIllIllllIIllIlllIIIlIIIlllIIllIIIIllIIlllIIlIlIllIllIIIlIllIIIIllIIlIIll var4,
      @Nullable llllllIllIlllIllIllllIIllIlllIIIlIIIlllIIllIIIIllIIlllIIlIlIllIllIIIlIllIIIIllIIlIIll var5
   ) {
      short var10001 = 27248;
      short var10002 = 2956;
      Intrinsics.checkNotNullParameter(var0, "box");
      a(var0, var1, var2, var3, var4, var5, 0.0F, false, 0.0F, 448, null);
   }

   @JvmStatic
   @JvmOverloads
   public static final void a(
      @NotNull AABB var0,
      @Nullable llllllIllIlllIllIllllIIllIlllIIIlIIIlllIIllIIIIllIIlllIIlIlIllIllIIIlIllIIIIllIIlIIll var1,
      @Nullable llllllIllIlllIllIllllIIllIlllIIIlIIIlllIIllIIIIllIIlllIIlIlIllIllIIIlIllIIIIllIIlIIll var2,
      float var3,
      @Nullable llllllIllIlllIllIllllIIllIlllIIIlIIIlllIIllIIIIllIIlllIIlIlIllIllIIIlIllIIIIllIIlIIll var4
   ) {
      short var10001 = 27248;
      short var10002 = 2956;
      Intrinsics.checkNotNullParameter(var0, "box");
      a(var0, var1, var2, var3, var4, null, 0.0F, false, 0.0F, 480, null);
   }

   @JvmStatic
   @JvmOverloads
   public static final void a(
      @NotNull AABB var0,
      @Nullable llllllIllIlllIllIllllIIllIlllIIIlIIIlllIIllIIIIllIIlllIIlIlIllIllIIIlIllIIIIllIIlIIll var1,
      @Nullable llllllIllIlllIllIllllIIllIlllIIIlIIIlllIIllIIIIllIIlllIIlIlIllIllIIIlIllIIIIllIIlIIll var2,
      float var3
   ) {
      short var10001 = 27248;
      short var10002 = 2956;
      Intrinsics.checkNotNullParameter(var0, "box");
      a(var0, var1, var2, var3, null, null, 0.0F, false, 0.0F, 496, null);
   }

   @JvmStatic
   @JvmOverloads
   public static final void a(
      @NotNull AABB var0,
      @Nullable llllllIllIlllIllIllllIIllIlllIIIlIIIlllIIllIIIIllIIlllIIlIlIllIllIIIlIllIIIIllIIlIIll var1,
      @Nullable llllllIllIlllIllIllllIIllIlllIIIlIIIlllIIllIIIIllIIlllIIlIlIllIllIIIlIllIIIIllIIlIIll var2
   ) {
      short var10001 = 27248;
      short var10002 = 2956;
      Intrinsics.checkNotNullParameter(var0, "box");
      a(var0, var1, var2, 0.0F, null, null, 0.0F, false, 0.0F, 504, null);
   }

   @JvmStatic
   @JvmOverloads
   public static final void a(@NotNull AABB var0, @Nullable llllllIllIlllIllIllllIIllIlllIIIlIIIlllIIllIIIIllIIlllIIlIlIllIllIIIlIllIIIIllIIlIIll var1) {
      short var10001 = 27241;
      short var10002 = 851;
      Intrinsics.checkNotNullParameter(var0, "box");
      a(var0, var1, null, 0.0F, null, null, 0.0F, false, 0.0F, 508, null);
   }

   @JvmStatic
   @JvmOverloads
   public static final void a(@NotNull AABB var0) {
      short var10001 = 27248;
      short var10002 = 2956;
      Intrinsics.checkNotNullParameter(var0, "box");
      a(var0, null, null, 0.0F, null, null, 0.0F, false, 0.0F, 510, null);
   }

   @JvmStatic
   @JvmOverloads
   public static final void a(
      @NotNull BlockPos var0,
      @Nullable llllllIllIlllIllIllllIIllIlllIIIlIIIlllIIllIIIIllIIlllIIlIlIllIllIIIlIllIIIIllIIlIIll var1,
      @Nullable llllllIllIlllIllIllllIIllIlllIIIlIIIlllIIllIIIIllIIlllIIlIlIllIllIIIlIllIIIIllIIlIIll var2,
      float var3,
      @Nullable llllllIllIlllIllIllllIIllIlllIIIlIIIlllIIllIIIIllIIlllIIlIlIllIllIIIlIllIIIIllIIlIIll var4,
      @Nullable llllllIllIlllIllIllllIIllIlllIIIlIIIlllIIllIIIIllIIlllIIlIlIllIllIIIlIllIIIIllIIlIIll var5,
      float var6,
      boolean var7
   ) {
      short var10001 = 27242;
      short var10002 = 5919;
      Intrinsics.checkNotNullParameter(var0, "pos");
      a(var0, var1, var2, var3, var4, var5, var6, var7, 0.0F, 256, null);
   }

   @JvmStatic
   @JvmOverloads
   public static final void a(
      @NotNull BlockPos var0,
      @Nullable llllllIllIlllIllIllllIIllIlllIIIlIIIlllIIllIIIIllIIlllIIlIlIllIllIIIlIllIIIIllIIlIIll var1,
      @Nullable llllllIllIlllIllIllllIIllIlllIIIlIIIlllIIllIIIIllIIlllIIlIlIllIllIIIlIllIIIIllIIlIIll var2,
      float var3,
      @Nullable llllllIllIlllIllIllllIIllIlllIIIlIIIlllIIllIIIIllIIlllIIlIlIllIllIIIlIllIIIIllIIlIIll var4,
      @Nullable llllllIllIlllIllIllllIIllIlllIIIlIIIlllIIllIIIIllIIlllIIlIlIllIllIIIlIllIIIIllIIlIIll var5,
      float var6
   ) {
      short var10001 = 27242;
      short var10002 = 5919;
      Intrinsics.checkNotNullParameter(var0, "pos");
      a(var0, var1, var2, var3, var4, var5, var6, false, 0.0F, 384, null);
   }

   @JvmStatic
   @JvmOverloads
   public static final void a(
      @NotNull BlockPos var0,
      @Nullable llllllIllIlllIllIllllIIllIlllIIIlIIIlllIIllIIIIllIIlllIIlIlIllIllIIIlIllIIIIllIIlIIll var1,
      @Nullable llllllIllIlllIllIllllIIllIlllIIIlIIIlllIIllIIIIllIIlllIIlIlIllIllIIIlIllIIIIllIIlIIll var2,
      float var3,
      @Nullable llllllIllIlllIllIllllIIllIlllIIIlIIIlllIIllIIIIllIIlllIIlIlIllIllIIIlIllIIIIllIIlIIll var4,
      @Nullable llllllIllIlllIllIllllIIllIlllIIIlIIIlllIIllIIIIllIIlllIIlIlIllIllIIIlIllIIIIllIIlIIll var5
   ) {
      short var10001 = 27242;
      short var10002 = 5919;
      Intrinsics.checkNotNullParameter(var0, "pos");
      a(var0, var1, var2, var3, var4, var5, 0.0F, false, 0.0F, 448, null);
   }

   @JvmStatic
   @JvmOverloads
   public static final void a(
      @NotNull BlockPos var0,
      @Nullable llllllIllIlllIllIllllIIllIlllIIIlIIIlllIIllIIIIllIIlllIIlIlIllIllIIIlIllIIIIllIIlIIll var1,
      @Nullable llllllIllIlllIllIllllIIllIlllIIIlIIIlllIIllIIIIllIIlllIIlIlIllIllIIIlIllIIIIllIIlIIll var2,
      float var3,
      @Nullable llllllIllIlllIllIllllIIllIlllIIIlIIIlllIIllIIIIllIIlllIIlIlIllIllIIIlIllIIIIllIIlIIll var4
   ) {
      short var10001 = 27244;
      short var10002 = -18756;
      Intrinsics.checkNotNullParameter(var0, "pos");
      a(var0, var1, var2, var3, var4, null, 0.0F, false, 0.0F, 480, null);
   }

   @JvmStatic
   @JvmOverloads
   public static final void a(
      @NotNull BlockPos var0,
      @Nullable llllllIllIlllIllIllllIIllIlllIIIlIIIlllIIllIIIIllIIlllIIlIlIllIllIIIlIllIIIIllIIlIIll var1,
      @Nullable llllllIllIlllIllIllllIIllIlllIIIlIIIlllIIllIIIIllIIlllIIlIlIllIllIIIlIllIIIIllIIlIIll var2,
      float var3
   ) {
      short var10001 = 27242;
      short var10002 = 5919;
      Intrinsics.checkNotNullParameter(var0, "pos");
      a(var0, var1, var2, var3, null, null, 0.0F, false, 0.0F, 496, null);
   }

   @JvmStatic
   @JvmOverloads
   public static final void a(
      @NotNull BlockPos var0,
      @Nullable llllllIllIlllIllIllllIIllIlllIIIlIIIlllIIllIIIIllIIlllIIlIlIllIllIIIlIllIIIIllIIlIIll var1,
      @Nullable llllllIllIlllIllIllllIIllIlllIIIlIIIlllIIllIIIIllIIlllIIlIlIllIllIIIlIllIIIIllIIlIIll var2
   ) {
      short var10001 = 27242;
      short var10002 = 5919;
      Intrinsics.checkNotNullParameter(var0, "pos");
      a(var0, var1, var2, 0.0F, null, null, 0.0F, false, 0.0F, 504, null);
   }

   @JvmStatic
   @JvmOverloads
   public static final void a(@NotNull BlockPos var0, @Nullable llllllIllIlllIllIllllIIllIlllIIIlIIIlllIIllIIIIllIIlllIIlIlIllIllIIIlIllIIIIllIIlIIll var1) {
      short var10001 = 27242;
      short var10002 = 5919;
      Intrinsics.checkNotNullParameter(var0, "pos");
      a(var0, var1, null, 0.0F, null, null, 0.0F, false, 0.0F, 508, null);
   }

   @JvmStatic
   @JvmOverloads
   public static final void a(@NotNull BlockPos var0) {
      short var10001 = 27242;
      short var10002 = 5919;
      Intrinsics.checkNotNullParameter(var0, "pos");
      a(var0, null, null, 0.0F, null, null, 0.0F, false, 0.0F, 510, null);
   }

   @JvmStatic
   @JvmOverloads
   public static final void a(
      @NotNull Object var0,
      @NotNull AABB var1,
      @Nullable llllllIllIlllIllIllllIIllIlllIIIlIIIlllIIllIIIIllIIlllIIlIlIllIllIIIlIllIIIIllIIlIIll var2,
      @Nullable llllllIllIlllIllIllllIIllIlllIIIlIIIlllIIllIIIIllIIlllIIlIlIllIllIIIlIllIIIIllIIlIIll var3,
      float var4,
      @Nullable llllllIllIlllIllIllllIIllIlllIIIlIIIlllIIllIIIIllIIlllIIlIlIllIllIIIlIllIIIIllIIlIIll var5,
      @Nullable llllllIllIlllIllIllllIIllIlllIIIlIIIlllIIllIIIIllIIlllIIlIlIllIllIIIlIllIIIIllIIlIIll var6,
      float var7,
      boolean var8
   ) {
      short var10001 = 27240;
      short var10002 = -14219;
      Intrinsics.checkNotNullParameter(var0, "key");
      var10001 = 27248;
      var10002 = 2956;
      Intrinsics.checkNotNullParameter(var1, "box");
      a(var0, var1, var2, var3, var4, var5, var6, var7, var8, 0.0F, 512, null);
   }

   @JvmStatic
   @JvmOverloads
   public static final void a(
      @NotNull Object var0,
      @NotNull AABB var1,
      @Nullable llllllIllIlllIllIllllIIllIlllIIIlIIIlllIIllIIIIllIIlllIIlIlIllIllIIIlIllIIIIllIIlIIll var2,
      @Nullable llllllIllIlllIllIllllIIllIlllIIIlIIIlllIIllIIIIllIIlllIIlIlIllIllIIIlIllIIIIllIIlIIll var3,
      float var4,
      @Nullable llllllIllIlllIllIllllIIllIlllIIIlIIIlllIIllIIIIllIIlllIIlIlIllIllIIIlIllIIIIllIIlIIll var5,
      @Nullable llllllIllIlllIllIllllIIllIlllIIIlIIIlllIIllIIIIllIIlllIIlIlIllIllIIIlIllIIIIllIIlIIll var6,
      float var7
   ) {
      short var10001 = 27240;
      short var10002 = -14219;
      Intrinsics.checkNotNullParameter(var0, "key");
      var10001 = 27248;
      var10002 = 2956;
      Intrinsics.checkNotNullParameter(var1, "box");
      a(var0, var1, var2, var3, var4, var5, var6, var7, false, 0.0F, 768, null);
   }

   @JvmStatic
   @JvmOverloads
   public static final void a(
      @NotNull Object var0,
      @NotNull AABB var1,
      @Nullable llllllIllIlllIllIllllIIllIlllIIIlIIIlllIIllIIIIllIIlllIIlIlIllIllIIIlIllIIIIllIIlIIll var2,
      @Nullable llllllIllIlllIllIllllIIllIlllIIIlIIIlllIIllIIIIllIIlllIIlIlIllIllIIIlIllIIIIllIIlIIll var3,
      float var4,
      @Nullable llllllIllIlllIllIllllIIllIlllIIIlIIIlllIIllIIIIllIIlllIIlIlIllIllIIIlIllIIIIllIIlIIll var5,
      @Nullable llllllIllIlllIllIllllIIllIlllIIIlIIIlllIIllIIIIllIIlllIIlIlIllIllIIIlIllIIIIllIIlIIll var6
   ) {
      short var10001 = 27240;
      short var10002 = -14219;
      Intrinsics.checkNotNullParameter(var0, "key");
      var10001 = 27248;
      var10002 = 2956;
      Intrinsics.checkNotNullParameter(var1, "box");
      a(var0, var1, var2, var3, var4, var5, var6, 0.0F, false, 0.0F, 896, null);
   }

   @JvmStatic
   @JvmOverloads
   public static final void a(
      @NotNull Object var0,
      @NotNull AABB var1,
      @Nullable llllllIllIlllIllIllllIIllIlllIIIlIIIlllIIllIIIIllIIlllIIlIlIllIllIIIlIllIIIIllIIlIIll var2,
      @Nullable llllllIllIlllIllIllllIIllIlllIIIlIIIlllIIllIIIIllIIlllIIlIlIllIllIIIlIllIIIIllIIlIIll var3,
      float var4,
      @Nullable llllllIllIlllIllIllllIIllIlllIIIlIIIlllIIllIIIIllIIlllIIlIlIllIllIIIlIllIIIIllIIlIIll var5
   ) {
      short var10001 = 27240;
      short var10002 = -14219;
      Intrinsics.checkNotNullParameter(var0, "key");
      var10001 = 27248;
      var10002 = 2956;
      Intrinsics.checkNotNullParameter(var1, "box");
      a(var0, var1, var2, var3, var4, var5, null, 0.0F, false, 0.0F, 960, null);
   }

   @JvmStatic
   @JvmOverloads
   public static final void a(
      @NotNull Object var0,
      @NotNull AABB var1,
      @Nullable llllllIllIlllIllIllllIIllIlllIIIlIIIlllIIllIIIIllIIlllIIlIlIllIllIIIlIllIIIIllIIlIIll var2,
      @Nullable llllllIllIlllIllIllllIIllIlllIIIlIIIlllIIllIIIIllIIlllIIlIlIllIllIIIlIllIIIIllIIlIIll var3,
      float var4
   ) {
      short var10001 = 27240;
      short var10002 = -14219;
      Intrinsics.checkNotNullParameter(var0, "key");
      var10001 = 27248;
      var10002 = 2956;
      Intrinsics.checkNotNullParameter(var1, "box");
      a(var0, var1, var2, var3, var4, null, null, 0.0F, false, 0.0F, 992, null);
   }

   @JvmStatic
   @JvmOverloads
   public static final void a(
      @NotNull Object var0,
      @NotNull AABB var1,
      @Nullable llllllIllIlllIllIllllIIllIlllIIIlIIIlllIIllIIIIllIIlllIIlIlIllIllIIIlIllIIIIllIIlIIll var2,
      @Nullable llllllIllIlllIllIllllIIllIlllIIIlIIIlllIIllIIIIllIIlllIIlIlIllIllIIIlIllIIIIllIIlIIll var3
   ) {
      short var10001 = 27240;
      short var10002 = -14219;
      Intrinsics.checkNotNullParameter(var0, "key");
      var10001 = 27248;
      var10002 = 2956;
      Intrinsics.checkNotNullParameter(var1, "box");
      a(var0, var1, var2, var3, 0.0F, null, null, 0.0F, false, 0.0F, 1008, null);
   }

   @JvmStatic
   @JvmOverloads
   public static final void a(
      @NotNull Object var0, @NotNull AABB var1, @Nullable llllllIllIlllIllIllllIIllIlllIIIlIIIlllIIllIIIIllIIlllIIlIlIllIllIIIlIllIIIIllIIlIIll var2
   ) {
      short var10001 = 27233;
      short var10002 = -28998;
      Intrinsics.checkNotNullParameter(var0, "key");
      var10001 = 27248;
      var10002 = 2956;
      Intrinsics.checkNotNullParameter(var1, "box");
      a(var0, var1, var2, null, 0.0F, null, null, 0.0F, false, 0.0F, 1016, null);
   }

   @JvmStatic
   @JvmOverloads
   public static final void a(@NotNull Object var0, @NotNull AABB var1) {
      short var10001 = 27240;
      short var10002 = -14219;
      Intrinsics.checkNotNullParameter(var0, "key");
      var10001 = 27248;
      var10002 = 2956;
      Intrinsics.checkNotNullParameter(var1, "box");
      a(var0, var1, null, null, 0.0F, null, null, 0.0F, false, 0.0F, 1020, null);
   }

   @JvmStatic
   @JvmOverloads
   public static final void a(
      @NotNull Object var0,
      @NotNull BlockPos var1,
      @Nullable llllllIllIlllIllIllllIIllIlllIIIlIIIlllIIllIIIIllIIlllIIlIlIllIllIIIlIllIIIIllIIlIIll var2,
      @Nullable llllllIllIlllIllIllllIIllIlllIIIlIIIlllIIllIIIIllIIlllIIlIlIllIllIIIlIllIIIIllIIlIIll var3,
      float var4,
      @Nullable llllllIllIlllIllIllllIIllIlllIIIlIIIlllIIllIIIIllIIlllIIlIlIllIllIIIlIllIIIIllIIlIIll var5,
      @Nullable llllllIllIlllIllIllllIIllIlllIIIlIIIlllIIllIIIIllIIlllIIlIlIllIllIIIlIllIIIIllIIlIIll var6,
      float var7,
      boolean var8
   ) {
      short var10001 = 27240;
      short var10002 = -14219;
      Intrinsics.checkNotNullParameter(var0, "key");
      var10001 = 27242;
      var10002 = 5919;
      Intrinsics.checkNotNullParameter(var1, "pos");
      a(var0, var1, var2, var3, var4, var5, var6, var7, var8, 0.0F, 512, null);
   }

   @JvmStatic
   @JvmOverloads
   public static final void a(
      @NotNull Object var0,
      @NotNull BlockPos var1,
      @Nullable llllllIllIlllIllIllllIIllIlllIIIlIIIlllIIllIIIIllIIlllIIlIlIllIllIIIlIllIIIIllIIlIIll var2,
      @Nullable llllllIllIlllIllIllllIIllIlllIIIlIIIlllIIllIIIIllIIlllIIlIlIllIllIIIlIllIIIIllIIlIIll var3,
      float var4,
      @Nullable llllllIllIlllIllIllllIIllIlllIIIlIIIlllIIllIIIIllIIlllIIlIlIllIllIIIlIllIIIIllIIlIIll var5,
      @Nullable llllllIllIlllIllIllllIIllIlllIIIlIIIlllIIllIIIIllIIlllIIlIlIllIllIIIlIllIIIIllIIlIIll var6,
      float var7
   ) {
      short var10001 = 27240;
      short var10002 = -14219;
      Intrinsics.checkNotNullParameter(var0, "key");
      var10001 = 27242;
      var10002 = 5919;
      Intrinsics.checkNotNullParameter(var1, "pos");
      a(var0, var1, var2, var3, var4, var5, var6, var7, false, 0.0F, 768, null);
   }

   @JvmStatic
   @JvmOverloads
   public static final void a(
      @NotNull Object var0,
      @NotNull BlockPos var1,
      @Nullable llllllIllIlllIllIllllIIllIlllIIIlIIIlllIIllIIIIllIIlllIIlIlIllIllIIIlIllIIIIllIIlIIll var2,
      @Nullable llllllIllIlllIllIllllIIllIlllIIIlIIIlllIIllIIIIllIIlllIIlIlIllIllIIIlIllIIIIllIIlIIll var3,
      float var4,
      @Nullable llllllIllIlllIllIllllIIllIlllIIIlIIIlllIIllIIIIllIIlllIIlIlIllIllIIIlIllIIIIllIIlIIll var5,
      @Nullable llllllIllIlllIllIllllIIllIlllIIIlIIIlllIIllIIIIllIIlllIIlIlIllIllIIIlIllIIIIllIIlIIll var6
   ) {
      short var10001 = 27240;
      short var10002 = -14219;
      Intrinsics.checkNotNullParameter(var0, "key");
      var10001 = 27242;
      var10002 = 5919;
      Intrinsics.checkNotNullParameter(var1, "pos");
      a(var0, var1, var2, var3, var4, var5, var6, 0.0F, false, 0.0F, 896, null);
   }

   @JvmStatic
   @JvmOverloads
   public static final void a(
      @NotNull Object var0,
      @NotNull BlockPos var1,
      @Nullable llllllIllIlllIllIllllIIllIlllIIIlIIIlllIIllIIIIllIIlllIIlIlIllIllIIIlIllIIIIllIIlIIll var2,
      @Nullable llllllIllIlllIllIllllIIllIlllIIIlIIIlllIIllIIIIllIIlllIIlIlIllIllIIIlIllIIIIllIIlIIll var3,
      float var4,
      @Nullable llllllIllIlllIllIllllIIllIlllIIIlIIIlllIIllIIIIllIIlllIIlIlIllIllIIIlIllIIIIllIIlIIll var5
   ) {
      short var10001 = 27240;
      short var10002 = -14219;
      Intrinsics.checkNotNullParameter(var0, "key");
      var10001 = 27242;
      var10002 = 5919;
      Intrinsics.checkNotNullParameter(var1, "pos");
      a(var0, var1, var2, var3, var4, var5, null, 0.0F, false, 0.0F, 960, null);
   }

   @JvmStatic
   @JvmOverloads
   public static final void a(
      @NotNull Object var0,
      @NotNull BlockPos var1,
      @Nullable llllllIllIlllIllIllllIIllIlllIIIlIIIlllIIllIIIIllIIlllIIlIlIllIllIIIlIllIIIIllIIlIIll var2,
      @Nullable llllllIllIlllIllIllllIIllIlllIIIlIIIlllIIllIIIIllIIlllIIlIlIllIllIIIlIllIIIIllIIlIIll var3,
      float var4
   ) {
      short var10001 = 27240;
      short var10002 = -14219;
      Intrinsics.checkNotNullParameter(var0, "key");
      var10001 = 27242;
      var10002 = 5919;
      Intrinsics.checkNotNullParameter(var1, "pos");
      a(var0, var1, var2, var3, var4, null, null, 0.0F, false, 0.0F, 992, null);
   }

   @JvmStatic
   @JvmOverloads
   public static final void a(
      @NotNull Object var0,
      @NotNull BlockPos var1,
      @Nullable llllllIllIlllIllIllllIIllIlllIIIlIIIlllIIllIIIIllIIlllIIlIlIllIllIIIlIllIIIIllIIlIIll var2,
      @Nullable llllllIllIlllIllIllllIIllIlllIIIlIIIlllIIllIIIIllIIlllIIlIlIllIllIIIlIllIIIIllIIlIIll var3
   ) {
      short var10001 = 27240;
      short var10002 = -14219;
      Intrinsics.checkNotNullParameter(var0, "key");
      var10001 = 27242;
      var10002 = 5919;
      Intrinsics.checkNotNullParameter(var1, "pos");
      a(var0, var1, var2, var3, 0.0F, null, null, 0.0F, false, 0.0F, 1008, null);
   }

   @JvmStatic
   @JvmOverloads
   public static final void a(
      @NotNull Object var0, @NotNull BlockPos var1, @Nullable llllllIllIlllIllIllllIIllIlllIIIlIIIlllIIllIIIIllIIlllIIlIlIllIllIIIlIllIIIIllIIlIIll var2
   ) {
      short var10001 = 27240;
      short var10002 = -14219;
      Intrinsics.checkNotNullParameter(var0, "key");
      var10001 = 27242;
      var10002 = 5919;
      Intrinsics.checkNotNullParameter(var1, "pos");
      a(var0, var1, var2, null, 0.0F, null, null, 0.0F, false, 0.0F, 1016, null);
   }

   @JvmStatic
   @JvmOverloads
   public static final void a(@NotNull Object var0, @NotNull BlockPos var1) {
      short var10001 = 27240;
      short var10002 = -14219;
      Intrinsics.checkNotNullParameter(var0, "key");
      var10001 = 27242;
      var10002 = 5919;
      Intrinsics.checkNotNullParameter(var1, "pos");
      a(var0, var1, null, null, 0.0F, null, null, 0.0F, false, 0.0F, 1020, null);
   }

   private static final Unit a(
      IntRef param0,
      int[] param1,
      ObjectRef param2,
      ObjectRef param3,
      IIllIlllIlIIllIlIIIlllIIIIIIllllllIIlIIIIlllIIIllllIIIIIIIlIllIllIIIIllIIIlIllIlIIIlI param4
   ) {
      boolean var5 = me.octo.client.IIllIlllIlIIllIlIIIlllIIIIIIllllllIIlIIIIlllIIIllllIIIIIIIlIllIllIIIIllIIIlIllIlIIIlI.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll.c();
      Intrinsics.checkNotNullParameter(param4, "$this$paintOutlineMask");
      int var6 = 0;
      int var7 = param0.element;
      while (var6 < var7) {
         int var8 = param1[var6];
         int var9 = ((int[])param2.element)[var8];
         if (var5) {
            break;
         }
         if ((var9 >>> 24) != 0) {
            AABB var10 = ((AABB[])param3.element)[var8];
            Intrinsics.checkNotNull(var10);
            me.octo.client.lllIIIlIIIlllllIllIIIllllIlIlIIIIllIIlIIIlIlIIlIllIlllIIllIlIlIIlllIIIlIlIIIIIlllllll.a(param4, var10, new me.octo.client.llllllIllIlllIllIllllIIllIlllIIIlIIIlllIIllIIIIllIIlllIIlIlIllIllIIIlIllIIIIllIIlIIll(var9), null, 0, 0, 0.0F, 56, null);
         }
         var6++;
      }
      return Unit.INSTANCE;
   }

   private static final Unit b(
      IntRef param0,
      int[] param1,
      ObjectRef param2,
      ObjectRef param3,
      IIllIlllIlIIllIlIIIlllIIIIIIllllllIIlIIIIlllIIIllllIIIIIIIlIllIllIIIIllIIIlIllIlIIIlI param4
   ) {
      boolean var5 = IIllIlllIlIIllIlIIIlllIIIIIIllllllIIlIIIIlllIIIllllIIIIIIIlIllIllIIIIllIIIlIllIlIIIlI.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll.c();
      Intrinsics.checkNotNullParameter(param4, "$this$paintGlowMask");
      int var6 = 0;
      int var7 = param0.element;
      while (var6 < var7) {
         int var8 = param1[var6];
         int var9 = ((int[])param2.element)[var8];
         if (var5) {
            break;
         }
         if ((var9 >>> 24) != 0) {
            AABB var10 = ((AABB[])param3.element)[var8];
            Intrinsics.checkNotNull(var10);
            lllIIIlIIIlllllIllIIIllllIlIlIIIIllIIlIIIlIlIIlIllIlllIIllIlIlIIlllIIIlIlIIIIIlllllll.a(param4, var10, new llllllIllIlllIllIllllIIllIlllIIIlIIIlllIIllIIIIllIIlllIIlIlIllIllIIIlIllIIIIllIIlIIll(var9), null, 0, 0, 0.0f, 56, null);
         }
         var6++;
         if (!var5) {
            continue;
         }
         break;
      }
      return Unit.INSTANCE;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static {
      char[] var20 = null; // PX-FIX
   pxClinit: {
      String[] var5 = new String[19];
      int var3 = 0;
      String var2 = "í\u0013ÕiÖ\u0087\u000bQ¢qÔ/º\u0003\u0095)\u0084\r+Ö!²\u0089\u0099W0)Â¥Y\u0094\t\u0013±&R5OV\u0005a\riji%\u0080kvn\r\t! \u0004\u0005Çö\u001d\u008bÚ\u0013f©M%{&ñ,@ï»Ý\u0003\u0088ß·Jâ«\u0018I'\u009fã¬\u0013E]\u0007\u0094Î\u0090¡|@Jk\u0093Vqí\u0004\u0011\u000b\u0003\u0094©¤\u0003^MÔ\u0003÷®º\u0016Mª(E×*d\u00adòßíÓÐ[\u0084\u0091V\u0090àXx\u0004\u0003\u009c7×\u0012¡Û\u0082|\u000fà12\u008dI\u001a_\t\fkëá<\t{Ö+¾\u0094Òb¶ç\tcî·g\u0007Ú\u0010·©\u0003\fÌ\u009e";
      int var4 = "í\u0013ÕiÖ\u0087\u000bQ¢qÔ/º\u0003\u0095)\u0084\r+Ö!²\u0089\u0099W0)Â¥Y\u0094\t\u0013±&R5OV\u0005a\riji%\u0080kvn\r\t! \u0004\u0005Çö\u001d\u008bÚ\u0013f©M%{&ñ,@ï»Ý\u0003\u0088ß·Jâ«\u0018I'\u009fã¬\u0013E]\u0007\u0094Î\u0090¡|@Jk\u0093Vqí\u0004\u0011\u000b\u0003\u0094©¤\u0003^MÔ\u0003÷®º\u0016Mª(E×*d\u00adòßíÓÐ[\u0084\u0091V\u0090àXx\u0004\u0003\u009c7×\u0012¡Û\u0082|\u000fà12\u008dI\u001a_\t\fkëá<\t{Ö+¾\u0094Òb¶ç\tcî·g\u0007Ú\u0010·©\u0003\fÌ\u009e"
         .length();
      char var1 = '\r';
      int var8 = -1;

      label52:
      while (true) {
         byte var10000 = 102;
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
                     case 0 -> 14;
                     case 1 -> 64;
                     case 2 -> 34;
                     case 3 -> 33;
                     case 4 -> 42;
                     case 5 -> 108;
                     default -> 28;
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
                     b = new String[19];
                     IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl = new IIIIIlIllIlllIlllIIIIlIIIIlIllllIIllIIIIIlllIllIllllIIllllIllllllIIIIIlIlIlIIlIlIIIll();
                     lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII = new ObjectArrayList();
                     IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl = new IntArrayList();
                     lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI = new IntArrayList();
                     IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII = new FloatArrayList();
                     IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI = new IntArrayList();
                     IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll = new FloatArrayList();
                     lIlIIllIIIIIIIIlIllIllIllIIIlIlllIlIlIllIlIIlllIllIIIllllllIlIlIIlIIIllIIIlIIlIIIIlll = new BooleanArrayList();
                     IlIIlllIllIIlIlllIlIIlIIlIIIlllIIIllIlIllllllIlllIIIIIIlIlIIIIllIIlllIIlIlIIIIlllllII = new FloatArrayList();
                     llIllIllIllllllIllIlIIIlIllIIlIlIllIllIllIIIllIIlIlIIIllllllllIllIlllllIlIIlIlIlllllI = new IntArrayList();
                     lIIIIIIlllIlllllIlllIllIIIlIlllIllIlIllIIIlllIlIllIlIllllllIIlIIlIlllIIIlIIIlIIlIlIIl = new Object2ObjectOpenHashMap();
                     lllIlIIIIIllIIIIlllIlllIIIlllIllllIIIlIIlIlIIlllIIIIIlIllIlIlIlllIlIIlllIIlIlIIlllIlI = new Object();
                     me.octo.client.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl
                        .lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII
                        .a(IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl);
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

                  var2 = "*Ùhw\n.Gßµ\u0005Í\u0084ª3Ú";
                  var4 = "*Ùhw\n.Gßµ\u0005Í\u0084ª3Ú".length();
                  var1 = '\t';
                  var8 = -1;
            }

            var10000 = 59;
            var10001 = var2.substring(++var8, var8 + var1);
            var10002 = 0;
         }
      }
   }
}

   private static NoWhenBranchMatchedException a(NoWhenBranchMatchedException var0) {
      return var0;
   }

   private static String a(int var0, int var1) {
      int var2 = (var0 ^ 27232) & 65535;
      if (b[var2] == null) {
         char[] var3 = a[var2].toCharArray();

         short var4 = switch (var3[0] & 0xFF) {
            case 0 -> 70;
            case 1 -> 86;
            case 2 -> 40;
            case 3 -> 101;
            case 4 -> 114;
            case 5 -> 200;
            case 6 -> 183;
            case 7 -> 145;
            case 8 -> 137;
            case 9 -> 220;
            case 10 -> 142;
            case 11 -> 87;
            case 12 -> 144;
            case 13 -> 75;
            case 14 -> 95;
            case 15 -> 51;
            case 16 -> 162;
            case 17 -> 10;
            case 18 -> 129;
            case 19 -> 27;
            case 20 -> 148;
            case 21 -> 217;
            case 22 -> 227;
            case 23 -> 81;
            case 24 -> 244;
            case 25 -> 24;
            case 26 -> 143;
            case 27 -> 14;
            case 28 -> 251;
            case 29 -> 82;
            case 30 -> 46;
            case 31 -> 12;
            case 32 -> 31;
            case 33 -> 117;
            case 34 -> 161;
            case 35 -> 254;
            case 36 -> 211;
            case 37 -> 128;
            case 38 -> 130;
            case 39 -> 176;
            case 40 -> 53;
            case 41 -> 185;
            case 42 -> 55;
            case 43 -> 155;
            case 44 -> 44;
            case 45 -> 238;
            case 46 -> 79;
            case 47 -> 228;
            case 48 -> 99;
            case 49 -> 97;
            case 50 -> 58;
            case 51 -> 60;
            case 52 -> 103;
            case 53 -> 11;
            case 54 -> 255;
            case 55 -> 186;
            case 56 -> 123;
            case 57 -> 242;
            case 58 -> 17;
            case 59 -> 106;
            case 60 -> 194;
            case 61 -> 188;
            case 62 -> 96;
            case 63 -> 15;
            case 64 -> 174;
            case 65 -> 150;
            case 66 -> 139;
            case 67 -> 152;
            case 68 -> 109;
            case 69 -> 164;
            case 70 -> 112;
            case 71 -> 80;
            case 72 -> 52;
            case 73 -> 236;
            case 74 -> 4;
            case 75 -> 178;
            case 76 -> 147;
            case 77 -> 169;
            case 78 -> 19;
            case 79 -> 67;
            case 80 -> 199;
            case 81 -> 9;
            case 82 -> 193;
            case 83 -> 141;
            case 84 -> 223;
            case 85 -> 39;
            case 86 -> 168;
            case 87 -> 63;
            case 88 -> 64;
            case 89 -> 234;
            case 90 -> 50;
            case 91 -> 115;
            case 92 -> 42;
            case 93 -> 205;
            case 94 -> 124;
            case 95 -> 151;
            case 96 -> 239;
            case 97 -> 213;
            case 98 -> 57;
            case 99 -> 206;
            case 100 -> 134;
            case 101 -> 62;
            case 102 -> 189;
            case 103 -> 175;
            case 104 -> 118;
            case 105 -> 21;
            case 106 -> 121;
            case 107 -> 126;
            case 108 -> 248;
            case 109 -> 66;
            case 110 -> 214;
            case 111 -> 69;
            case 112 -> 125;
            case 113 -> 171;
            case 114 -> 226;
            case 115 -> 5;
            case 116 -> 173;
            case 117 -> 243;
            case 118 -> 132;
            case 119 -> 203;
            case 120 -> 233;
            case 121 -> 216;
            case 122 -> 98;
            case 123 -> 133;
            case 124 -> 111;
            case 125 -> 224;
            case 126 -> 93;
            case 127 -> 105;
            case 128 -> 131;
            case 129 -> 157;
            case 130 -> 180;
            case 131 -> 88;
            case 132 -> 225;
            case 133 -> 136;
            case 134 -> 215;
            case 135 -> 198;
            case 136 -> 43;
            case 137 -> 110;
            case 138 -> 0;
            case 139 -> 219;
            case 140 -> 74;
            case 141 -> 204;
            case 142 -> 154;
            case 143 -> 113;
            case 144 -> 159;
            case 145 -> 18;
            case 146 -> 201;
            case 147 -> 235;
            case 148 -> 29;
            case 149 -> 65;
            case 150 -> 241;
            case 151 -> 249;
            case 152 -> 196;
            case 153 -> 153;
            case 154 -> 34;
            case 155 -> 207;
            case 156 -> 6;
            case 157 -> 77;
            case 158 -> 156;
            case 159 -> 48;
            case 160 -> 179;
            case 161 -> 202;
            case 162 -> 127;
            case 163 -> 108;
            case 164 -> 232;
            case 165 -> 104;
            case 166 -> 120;
            case 167 -> 38;
            case 168 -> 122;
            case 169 -> 177;
            case 170 -> 30;
            case 171 -> 149;
            case 172 -> 138;
            case 173 -> 253;
            case 174 -> 41;
            case 175 -> 23;
            case 176 -> 100;
            case 177 -> 20;
            case 178 -> 221;
            case 179 -> 7;
            case 180 -> 16;
            case 181 -> 187;
            case 182 -> 84;
            case 183 -> 1;
            case 184 -> 167;
            case 185 -> 76;
            case 186 -> 252;
            case 187 -> 119;
            case 188 -> 192;
            case 189 -> 208;
            case 190 -> 13;
            case 191 -> 237;
            case 192 -> 231;
            case 193 -> 245;
            case 194 -> 163;
            case 195 -> 3;
            case 196 -> 54;
            case 197 -> 91;
            case 198 -> 212;
            case 199 -> 116;
            case 200 -> 250;
            case 201 -> 94;
            case 202 -> 197;
            case 203 -> 165;
            case 204 -> 210;
            case 205 -> 218;
            case 206 -> 182;
            case 207 -> 85;
            case 208 -> 71;
            case 209 -> 35;
            case 210 -> 32;
            case 211 -> 72;
            case 212 -> 209;
            case 213 -> 28;
            case 214 -> 8;
            case 215 -> 25;
            case 216 -> 190;
            case 217 -> 45;
            case 218 -> 59;
            case 219 -> 166;
            case 220 -> 22;
            case 221 -> 240;
            case 222 -> 170;
            case 223 -> 191;
            case 224 -> 90;
            case 225 -> 68;
            case 226 -> 26;
            case 227 -> 33;
            case 228 -> 247;
            case 229 -> 246;
            case 230 -> 172;
            case 231 -> 89;
            case 232 -> 195;
            case 233 -> 230;
            case 234 -> 146;
            case 235 -> 181;
            case 236 -> 102;
            case 237 -> 160;
            case 238 -> 61;
            case 239 -> 37;
            case 240 -> 2;
            case 241 -> 78;
            case 242 -> 229;
            case 243 -> 140;
            case 244 -> 56;
            case 245 -> 158;
            case 246 -> 83;
            case 247 -> 184;
            case 248 -> 135;
            case 249 -> 107;
            case 250 -> 49;
            case 251 -> 47;
            case 252 -> 222;
            case 253 -> 36;
            case 254 -> 92;
            default -> 73;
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

   private static final class llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll {
      @NotNull
      private final AABB IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl;
      private final int lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII;
      private final int IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl;
      private final float lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI;
      private int IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII;
      private final int IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI;
      private final float IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll;
      private boolean lIlIIllIIIIIIIIlIllIllIllIIIlIlllIlIlIllIlIIlllIllIIIllllllIlIlIIlIIIllIIIlIIlIIIIlll;
      private float IlIIlllIllIIlIlllIlIIlIIlIIIlllIIIllIlIllllllIlllIIIIIIlIlIIIIllIIlllIIlIlIIIIlllllII;
      private static String a;

      public llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll(
         @NotNull AABB var1, int var2, int var3, float var4, int var5, int var6, float var7, boolean var8, float var9
      ) {
         Intrinsics.checkNotNullParameter(var1, a);
         super();
         this.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl = var1;
         this.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII = var2;
         this.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl = var3;
         this.lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI = var4;
         this.IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII = var5;
         this.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI = var6;
         this.IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll = var7;
         this.lIlIIllIIIIIIIIlIllIllIllIIIlIlllIlIlIllIlIIlllIllIIIllllllIlIlIIlIIIllIIIlIIlIIIIlll = var8;
         this.IlIIlllIllIIlIlllIlIIlIIlIIIlllIIIllIlIllllllIlllIIIIIIlIlIIIIllIIlllIIlIlIIIIlllllII = var9;
      }

      @NotNull
      public final AABB a() {
         return this.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl;
      }

      public final int b() {
         return this.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII;
      }

      public final int c() {
         return this.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl;
      }

      public final float d() {
         return this.lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI;
      }

      public final int e() {
         return this.IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII;
      }

      public final int f() {
         return this.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI;
      }

      public final float g() {
         return this.IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll;
      }

      public final boolean h() {
         return this.lIlIIllIIIIIIIIlIllIllIllIIIlIlllIlIlIllIlIIlllIllIIIllllllIlIlIIlIIIllIIIlIIlIIIIlll;
      }

      public final float i() {
         return this.IlIIlllIllIIlIlllIlIIlIIlIIIlllIIIllIlIllllllIlllIIIIIIlIlIIIIllIIlllIIlIlIIIIlllllII;
      }

      // $VF: Irreducible bytecode was duplicated to produce valid code
      static {
   pxClinit: {
         char[] var10003 = "8u?".toCharArray();
         int var10004 = var10003.length;
         int var0 = 0;
         byte var6 = 11;
         char[] var10002 = var10003;
         int var1 = var10004;
         byte var10;
         char[] var10005;
         int var10006;
         if (var10004 <= 1) {
            var10005 = var10003;
            var10 = 11;
            var10006 = var0;
         } else {
            var6 = 11;
            var1 = var10004;
            if (var10004 <= var0) {
               String var9 = new String(var10003).intern();
               byte var4 = -1;
               a = var9;
               break pxClinit;
            }

            var10005 = var10003;
            var10 = 11;
            var10006 = var0;
         }

         while (true) {
            var10005[var10006] = (char)(var10005[var10006] ^ var10 ^ switch (var0 % 7) {
               case 0 -> 81;
               case 1 -> 17;
               case 2 -> 76;
               case 3 -> 35;
               case 4 -> 112;
               case 5 -> 89;
               default -> 106;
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
                  a = var8;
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
