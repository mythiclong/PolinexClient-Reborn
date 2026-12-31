package me.octo.client;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.NotNull;

public final class llIIlIIIIIIIIlIIlllIlllIIllIIIlIIlllIllllllIIlllllIIIIllIIIIllIlllIIIllIIIIIIlIIIIlII {
   @NotNull
   public static llIIlIIIIIIIIlIIlllIlllIIllIIIlIIlllIllllllIIlllllIIIIllIIIIllIlllIIIllIIIIIIlIIIIlII IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl;
   private static long lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII;
   @NotNull
   private static List<IllIIlIIIIllIlIIlIIlllIIlIlIIIlllllIIIlIlIIllllllIlIIIIIIIIIIIlIIIIllIllllIIIlIlIIIII> IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl;
   private static long lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI;
   private static String[] a;
   private static String[] b;

   private llIIlIIIIIIIIlIIlllIlllIIllIIIlIIlllIllllllIIlllllIIIIllIIIIllIlllIIIllIIIIIIlIIIIlII() {
   }

   @NotNull
   public final List<IllIIlIIIIllIlIIlIIlllIIlIlIIIlllllIIIlIlIIllllllIlIIIIIIIIIIIlIIIIllIllllIIIlIlIIIII> a() {
      String var1 = lllIlIIlIIIIlIlIlIllllllIIIllllIIlIllIIllllllIIlIllIllIllllllllIIlIIIIIlIIllllIlllIlI.r();
      long var2 = System.currentTimeMillis();
      long var4 = var2 - lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII;
      if (var1 == null) {
         lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII = var4;
      } else if (var4 > 3000L || IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl.isEmpty()) {
         IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl = this.e();
         lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII = var2;
      }
      return IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl;
   }

   @NotNull
   public final List<Float> a(int var1) {
      Iterable<IllIIlIIIIllIlIIlIIlllIIlIlIIIlllllIIIlIlIIllllllIlIIIIIIIIIIIlIIIIllIllllIIIlIlIIIII> var3 = this.a();
      String var2 = lllIlIIlIIIIlIlIlIllllllIIIllllIIlIllIIllllllIIlIllIllIllllllllIIlIIIIIlIIllllIlllIlI.r();
      var3 = CollectionsKt.take(CollectionsKt.sortedWith(var3, new llIIlIIIIIIIIlIIlllIlllIIllIIIlIIlllIllllllIIlllllIIIIllIIIIllIlllIIIllIIIIIIlIIIIlII$llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll<>()), var1);
      List<Float> var6 = new ArrayList<>(CollectionsKt.collectionSizeOrDefault(var3, 10));
      for (IllIIlIIIIllIlIIlIIlllIIlIlIIIlllllIIIlIlIIllllllIlIIIIIIIIIIIlIIIIllIllllIIIlIlIIIII var10 : var3) {
         if (var2 == null) {
            break;
         }
         var6.add(var10.a());
      }
      return var6;
   }

   @NotNull
   public final Pair<Float, Float> a(float var1) {
      String var2 = lllIlIIlIIIIlIlIlIllllllIIIllllIIlIllIIllllllIIlIllIllIllllllllIIlIIIIIlIIllllIlllIlI.r();
      Iterable<IllIIlIIIIllIlIIlIIlllIIlIlIIIlllllIIIlIlIIllllllIlIIIIIIIIIIIlIIIIllIllllIIIlIlIIIII> var5 = this.a();
      Iterator<IllIIlIIIIllIlIIlIIlllIIlIlIIIlllllIIIlIlIIllllllIlIIIIIIIIIIIlIIIIllIllllIIIlIlIIIII> var7 = var5.iterator();
      IllIIlIIIIllIlIIlIIlllIIlIlIIIlllllIIIlIlIIllllllIlIIIIIIIIIIIlIIIIllIllllIIIlIlIIIII var3 = null;
      if (var2 == null) {
         // Offsets 28 -> 50, 55 -> 73 leave the iterator as the checkcast operand.
         var3 = (IllIIlIIIIllIlIIlIIlllIIlIlIIIlllllIIIlIlIIllllllIlIIIIIIIIIIIlIIIIllIllllIIIlIlIIIII)(Object)var7;
      } else if (var7.hasNext()) {
         var3 = var7.next();
         if (var7.hasNext()) {
            float var11 = IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.b(var3.a() - var1);
            float var9 = var11 * var11;
            do {
               IllIIlIIIIllIlIIlIIlllIIlIlIIIlllllIIIlIlIIllllllIlIIIIIIIIIIIlIIIIllIllllIIIlIlIIIII var10 = var7.next();
               float var13 = IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.b(var10.a() - var1);
               var11 = var13 * var13;
               if (Float.compare(var9, var11) > 0) {
                  var3 = var10;
                  var9 = var11;
               }
            } while (var7.hasNext());
         }
      }

      if (var3 == null) {
         return new Pair<>(-30.0F, 30.0F);
      }
      double var4 = var3.d();
      int var6 = var3.b();
      int var12 = var3.c();
      float var8;
      if (var12 >= 3) {
         var8 = -25.0F;
      } else if (var6 <= 2) {
         var8 = -15.0F;
      } else if (var4 >= 7.0 && var6 >= 6) {
         var8 = 5.0F;
      } else if (var4 >= 5.0 && var6 >= 4) {
         var8 = 0.0F;
      } else if (var6 >= 8) {
         var8 = 10.0F;
      } else {
         var8 = var12 == 0 ? 5.0F : -5.0F;
      }

      float var14;
      if (var4 >= 7.0 && var6 >= 6) {
         var14 = 35.0F;
      } else if (var4 >= 5.0) {
         var14 = 25.0F;
      } else {
         var14 = var3.e() ? 12.0F : 20.0F;
      }
      return new Pair<>(RangesKt.coerceIn(var8 - var14, -90.0F, 90.0F), RangesKt.coerceIn(var8 + var14, -90.0F, 90.0F));
   }

   public final double b() {
      String var1 = lllIlIIlIIIIlIlIlIllllllIIIllllIIlIllIIllllllIIlIllIllIllllllllIIlIIIIIlIIllllIlllIlI.r();
      Iterable<IllIIlIIIIllIlIIlIIlllIIlIlIIIlllllIIIlIlIIllllllIlIIIIIIIIIIIlIIIIllIllllIIIlIlIIIII> var2 = this.a();
      List<Double> var5 = new ArrayList<>(CollectionsKt.collectionSizeOrDefault(var2, 10));
      for (IllIIlIIIIllIlIIlIIlllIIlIlIIIlllllIIIlIlIIllllllIlIIIIIIIIIIIlIIIIllIllllIIIlIlIIIII var9 : var2) {
         double var10 = var9.d();
         if (var1 == null) {
            return var10;
         }
         var5.add(var10);
      }
      return CollectionsKt.averageOfDouble(var5);
   }

   public final double c() {
      Iterable<IllIIlIIIIllIlIIlIIlllIIlIlIIIlllllIIIlIlIIllllllIlIIIIIIIIIIIlIIIIllIllllIIIlIlIIIII> var2 = this.a();
      String var1 = lllIlIIlIIIIlIlIlIllllllIIIllllIIlIllIIllllllIIlIllIllIllllllllIIlIIIIIlIIllllIlllIlI.r();
      List<Double> var5 = new ArrayList<>(CollectionsKt.collectionSizeOrDefault(var2, 10));
      for (IllIIlIIIIllIlIIlIIlllIIlIlIIIlllllIIIlIlIIllllllIlIIIIIIIIIIIlIIIIllIllllIIIlIlIIIII var9 : var2) {
         double var10 = var9.b();
         if (var1 == null) {
            return var10;
         }
         var5.add(var10);
      }
      return CollectionsKt.averageOfDouble(var5);
   }

   public final boolean d() {
      Iterable<IllIIlIIIIllIlIIlIIlllIIlIlIIIlllllIIIlIlIIllllllIlIIIIIIIIIIIlIIIIllIllllIIIlIlIIIII> var4 = this.a();
      String var1 = lllIlIIlIIIIlIlIlIllllllIIIllllIIlIllIIllllllIIlIllIllIllllllllIIlIIIIIlIIllllIlllIlI.r();
      List<Double> var7 = new ArrayList<>(CollectionsKt.collectionSizeOrDefault(var4, 10));
      Iterator<IllIIlIIIIllIlIIlIIlllIIlIlIIIlllllIIIlIlIIllllllIlIIIIIIIIIIIlIIIIllIllllIIIlIlIIIII> var9 = var4.iterator();
      double var2;
      if (var1 == null && var9.hasNext()) {
         var2 = var9.next().d();
      } else {
         while (var9.hasNext()) {
            var7.add(var9.next().d());
         }
         var2 = CollectionsKt.averageOfDouble(var7);
      }

      Iterable<IllIIlIIIIllIlIIlIIlllIIlIlIIIlllllIIIlIlIIllllllIlIIIIIIIIIIIlIIIIllIllllIIIlIlIIIII> var6 = this.a();
      List<Integer> var10 = new ArrayList<>(CollectionsKt.collectionSizeOrDefault(var6, 10));
      for (IllIIlIIIIllIlIIlIIlllIIlIlIIIlllllIIIlIlIIllllllIlIIIIIIIIIIIlIIIIllIllllIIIlIlIIIII var13 : var6) {
         if (var1 == null) {
            break;
         }
         var10.add(var13.b());
      }
      double var14 = CollectionsKt.averageOfInt(var10);
      return var1 == null ? var2 != 4.0 : var2 < 4.0 || var14 < 3.0;
   }

   private final List<IllIIlIIIIllIlIIlIIlllIIlIlIIIlllllIIIlIlIIllllllIlIIIIIIIIIIIlIIIIllIllllIIIlIlIIIII> e() {
      String var1 = lllIlIIlIIIIlIlIlIllllllIIIllllIIlIllIIllllllIIlIllIllIllllllllIIlIIIIIlIIllllIlllIlI.r();
      if (var1 == null) {
         return CollectionsKt.emptyList();
      }
      LocalPlayer var2 = me.octo.client.utils.lIlIIIlIlIllllllIllllIIIIllIlllIIllIlllIlIIllIlllllllIllIIIIlIIIIIIIIllllIIIlllIlIlII.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII.player;
      if (var2 == null) {
         return CollectionsKt.emptyList();
      }
      ClientLevel var3 = me.octo.client.utils.lIlIIIlIlIllllllIllllIIIIllIlllIIllIlllIlIIllIlllllllIllIIIIlIIIIIIIIllllIIIlllIlIlII.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII.level;
      if (var3 == null) {
         return CollectionsKt.emptyList();
      }
      Vec3 var4 = me.octo.client.utils.player.IIlllIlIIIlllllllIIlllllIIIlIIllIIlllIlllllIIlIllllIIlllIIllllIIlIlIllllIllIlllllIlll.a((net.minecraft.world.entity.Entity)var2);
      List<IllIIlIIIIllIlIIlIIlllIIlIlIIIlllllIIIlIlIIllllllIlIIIIIIIIIIIlIIIIllIllllIIIlIlIIIII> var5 = new ArrayList<>();
      float var6 = 22.5F;
      for (int var7 = 0; var7 < 16; ++var7) {
         float var8 = var7 * var6;
         double var9 = Math.toRadians(var8);
         double var11 = -Math.sin(var9);
         double var13 = Math.cos(var9);
         int var15 = 10;
         for (int var16 = 1; var16 < 11; ++var16) {
            BlockPos var17 = BlockPos.containing(var4.x + var11 * 2.0, var4.y + var16, var4.z + var13 * 2.0);
            Intrinsics.checkNotNullExpressionValue(var17, "containing(...)");
            if (!var3.getBlockState(var17).isAir()) {
               var15 = var16 - 1;
               break;
            }
         }

         int var16 = 0;
         for (int var17 = 1; var17 < 6; ++var17) {
            BlockPos var18 = BlockPos.containing(var4.x + var11 * 2.0, var4.y - var17, var4.z + var13 * 2.0);
            Intrinsics.checkNotNullExpressionValue(var18, "containing(...)");
            if (!var3.getBlockState(var18).isAir()) {
               var16 = var17 - 1;
               break;
            }
         }

         if (var16 == 0 && var3.getBlockState(BlockPos.containing(var4.x + var11 * 2.0, var4.y - 1.0, var4.z + var13 * 2.0)).isAir()) {
            var16 = 5;
         }

         double var17 = 0.0;
         boolean var19 = false;
         boolean var20 = false;
         boolean var21 = false;
         for (int var22 = 1; var22 < 11; ++var22) {
            BlockPos var23 = BlockPos.containing(var4.x + var11 * var22, var4.y, var4.z + var13 * var22);
            Intrinsics.checkNotNullExpressionValue(var23, "containing(...)");
            BlockState var24 = var3.getBlockState(var23);
            Intrinsics.checkNotNullExpressionValue(var24, "getBlockState(...)");
            if (!var24.isAir()) {
               var19 = true;
               var17 = var22 - 1.0;
               Block var25 = var24.getBlock();
               Intrinsics.checkNotNullExpressionValue(var25, "getBlock(...)");
               var20 = Intrinsics.areEqual(var25, Blocks.PRISMARINE)
                  || Intrinsics.areEqual(var25, Blocks.PRISMARINE_BRICKS)
                  || Intrinsics.areEqual(var25, Blocks.DARK_PRISMARINE);
               String var26 = var25.toString();
               Intrinsics.checkNotNullExpressionValue(var26, "toString(...)");
               var21 = StringsKt.contains(var26, "wool", true);
               break;
            }
         }

         if (!var19) {
            var17 = 10.0;
         }
         double var22 = this.a(var15, var16, var17, var19, var20, var21);
         var5.add(new IllIIlIIIIllIlIIlIIlllIIlIlIIIlllllIIIlIlIIllllllIlIIIIIIIIIIIlIIIIllIllllIIIlIlIIIII(var8, var15, var16, var17, var19, var20, var21, var22));
      }
      return var5;
   }

   private final double a(int var1, int var2, double var3, boolean var5, boolean var6, boolean var7) {
      double var9 = 0.0;
      String var8 = lllIlIIlIIIIlIlIlIllllllIIIllllIIlIllIIllllllIIlIllIllIllllllllIIlIIIIIlIIllllIlllIlI.r();
      var9 += var3 * 10.0;
      if (var8 == null) {
         var9 += var1 <= 6 ? -15.0 : 0.0;
         var9 += var2 >= 1 ? -20.0 : 0.0;
         if (var5) {
            var9 -= 5.0;
         }
         return var9;
      }
      var9 += var1 >= 6 ? 20.0 : var1 >= 4 ? 10.0 : var1 <= 2 ? -15.0 : 0.0;
      var9 += var2 == 0 ? 15.0 : var2 == 1 ? 5.0 : var2 >= 3 ? -20.0 : 0.0;
      if (!var5) {
         var9 += 25.0;
      }
      if (var6) {
         var9 -= 10.0;
      }
      if (var7) {
         var9 -= 5.0;
      }
      return var9;
   }

   private final float b(float var1) {
      String var2 = lllIlIIlIIIIlIlIlIllllllIIIllllIIlIllIIllllllIIlIllIllIllllllllIIlIIIIIlIIllllIlllIlI.r();
      float var3 = var1 % 360.0F;
      if (var2 == null) {
         if (!(var3 >= 180.0F)) {
            var3 += 360.0F;
         }
      } else {
         if (var3 > 180.0F) {
            var3 -= 360.0F;
         }
         if (var3 < -180.0F) {
            var3 += 360.0F;
         }
      }
      return var3;
   }

   public final void f() {
      lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII = 0L;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static {
   pxClinit: { // PX-FIX
      char[] var20 = null; // PX-FIX
      String[] var5 = new String[6];
      int var3 = 0;
      String var2 = "\u0096\u0087p±vµN\u008cÙ?\u008f\u0011#\u000fg©\u0086t!\rÕ\u0095ì\u009a¡Å'¯?\u0012\u007fn\u001bñÆK\u0088\u0099ÖJ5ô\u009e\u009e-Kk\u001c\r`\u008aømºØ\u0007ë\\^?=5";
      int var4 = "\u0096\u0087p±vµN\u008cÙ?\u008f\u0011#\u000fg©\u0086t!\rÕ\u0095ì\u009a¡Å'¯?\u0012\u007fn\u001bñÆK\u0088\u0099ÖJ5ô\u009e\u009e-Kk\u001c\r`\u008aømºØ\u0007ë\\^?=5"
         .length();
      char var1 = '\r';
      int var8 = -1;

      label52:
      while (true) {
         byte var10000 = 28;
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
                     case 0 -> 71;
                     case 1 -> 33;
                     case 2 -> 124;
                     case 3 -> 12;
                     case 4 -> 35;
                     case 5 -> 14;
                     default -> 41;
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
                     IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl = new llIIlIIIIIIIIlIIlllIlllIIllIIIlIIlllIllllllIIlllllIIIIllIIIIllIlllIIIllIIIIIIlIIIIlII();
                     IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl = CollectionsKt.emptyList();
                     break pxClinit; // PX-FIX
                  }

                  var1 = var2.charAt(var8);
                  break;
               default:
                  var5[var3++] = var29;
                  if ((var8 += var1) < var4) {
                     var1 = var2.charAt(var8);
                     continue label52;
                  }

                  var2 = "N\u001fôz\u000f?ÙMº\u0098\u0014\"vÒ&¦\u0092\u0007\u0085û";
                  var4 = "N\u001fôz\u000f?ÙMº\u0098\u0014\"vÒ&¦\u0092\u0007\u0085û".length();
                  var1 = 4;
                  var8 = -1;
            }

            var10000 = 113;
            var10001 = var2.substring(++var8, var8 + var1);
            var10002 = 0;
         }
      }
   } // PX-FIX end pxClinit
   }

   private static String a(int var0, int var1) {
      int var2 = (var0 ^ -24091) & 65535;
      if (b[var2] == null) {
         char[] var3 = a[var2].toCharArray();

         short var4 = switch (var3[0] & 0xFF) {
            case 0 -> 100;
            case 1 -> 61;
            case 2 -> 38;
            case 3 -> 222;
            case 4 -> 78;
            case 5 -> 145;
            case 6 -> 104;
            case 7 -> 202;
            case 8 -> 214;
            case 9 -> 172;
            case 10 -> 2;
            case 11 -> 174;
            case 12 -> 63;
            case 13 -> 109;
            case 14 -> 188;
            case 15 -> 30;
            case 16 -> 3;
            case 17 -> 245;
            case 18 -> 231;
            case 19 -> 207;
            case 20 -> 162;
            case 21 -> 5;
            case 22 -> 226;
            case 23 -> 54;
            case 24 -> 56;
            case 25 -> 221;
            case 26 -> 111;
            case 27 -> 220;
            case 28 -> 120;
            case 29 -> 163;
            case 30 -> 184;
            case 31 -> 241;
            case 32 -> 198;
            case 33 -> 154;
            case 34 -> 243;
            case 35 -> 125;
            case 36 -> 140;
            case 37 -> 51;
            case 38 -> 253;
            case 39 -> 66;
            case 40 -> 13;
            case 41 -> 185;
            case 42 -> 93;
            case 43 -> 52;
            case 44 -> 181;
            case 45 -> 225;
            case 46 -> 24;
            case 47 -> 135;
            case 48 -> 83;
            case 49 -> 160;
            case 50 -> 129;
            case 51 -> 189;
            case 52 -> 33;
            case 53 -> 86;
            case 54 -> 144;
            case 55 -> 254;
            case 56 -> 4;
            case 57 -> 223;
            case 58 -> 60;
            case 59 -> 227;
            case 60 -> 180;
            case 61 -> 177;
            case 62 -> 112;
            case 63 -> 164;
            case 64 -> 149;
            case 65 -> 242;
            case 66 -> 23;
            case 67 -> 89;
            case 68 -> 81;
            case 69 -> 96;
            case 70 -> 1;
            case 71 -> 127;
            case 72 -> 101;
            case 73 -> 80;
            case 74 -> 62;
            case 75 -> 200;
            case 76 -> 75;
            case 77 -> 203;
            case 78 -> 14;
            case 79 -> 48;
            case 80 -> 39;
            case 81 -> 0;
            case 82 -> 234;
            case 83 -> 233;
            case 84 -> 16;
            case 85 -> 165;
            case 86 -> 95;
            case 87 -> 137;
            case 88 -> 139;
            case 89 -> 224;
            case 90 -> 130;
            case 91 -> 182;
            case 92 -> 201;
            case 93 -> 99;
            case 94 -> 40;
            case 95 -> 235;
            case 96 -> 79;
            case 97 -> 114;
            case 98 -> 211;
            case 99 -> 27;
            case 100 -> 215;
            case 101 -> 90;
            case 102 -> 217;
            case 103 -> 190;
            case 104 -> 18;
            case 105 -> 141;
            case 106 -> 159;
            case 107 -> 244;
            case 108 -> 20;
            case 109 -> 47;
            case 110 -> 41;
            case 111 -> 26;
            case 112 -> 67;
            case 113 -> 31;
            case 114 -> 22;
            case 115 -> 15;
            case 116 -> 183;
            case 117 -> 87;
            case 118 -> 216;
            case 119 -> 134;
            case 120 -> 94;
            case 121 -> 204;
            case 122 -> 19;
            case 123 -> 232;
            case 124 -> 197;
            case 125 -> 178;
            case 126 -> 128;
            case 127 -> 9;
            case 128 -> 238;
            case 129 -> 8;
            case 130 -> 192;
            case 131 -> 71;
            case 132 -> 46;
            case 133 -> 77;
            case 134 -> 37;
            case 135 -> 7;
            case 136 -> 88;
            case 137 -> 228;
            case 138 -> 210;
            case 139 -> 12;
            case 140 -> 157;
            case 141 -> 64;
            case 142 -> 116;
            case 143 -> 121;
            case 144 -> 36;
            case 145 -> 250;
            case 146 -> 179;
            case 147 -> 6;
            case 148 -> 124;
            case 149 -> 113;
            case 150 -> 85;
            case 151 -> 251;
            case 152 -> 187;
            case 153 -> 171;
            case 154 -> 10;
            case 155 -> 43;
            case 156 -> 72;
            case 157 -> 147;
            case 158 -> 110;
            case 159 -> 246;
            case 160 -> 68;
            case 161 -> 136;
            case 162 -> 44;
            case 163 -> 17;
            case 164 -> 69;
            case 165 -> 73;
            case 166 -> 28;
            case 167 -> 236;
            case 168 -> 106;
            case 169 -> 150;
            case 170 -> 153;
            case 171 -> 55;
            case 172 -> 108;
            case 173 -> 58;
            case 174 -> 156;
            case 175 -> 50;
            case 176 -> 97;
            case 177 -> 142;
            case 178 -> 146;
            case 179 -> 84;
            case 180 -> 247;
            case 181 -> 138;
            case 182 -> 170;
            case 183 -> 240;
            case 184 -> 148;
            case 185 -> 70;
            case 186 -> 107;
            case 187 -> 59;
            case 188 -> 25;
            case 189 -> 166;
            case 190 -> 196;
            case 191 -> 117;
            case 192 -> 173;
            case 193 -> 49;
            case 194 -> 155;
            case 195 -> 105;
            case 196 -> 103;
            case 197 -> 229;
            case 198 -> 102;
            case 199 -> 167;
            case 200 -> 29;
            case 201 -> 252;
            case 202 -> 74;
            case 203 -> 195;
            case 204 -> 32;
            case 205 -> 239;
            case 206 -> 65;
            case 207 -> 193;
            case 208 -> 249;
            case 209 -> 186;
            case 210 -> 122;
            case 211 -> 131;
            case 212 -> 82;
            case 213 -> 123;
            case 214 -> 209;
            case 215 -> 219;
            case 216 -> 169;
            case 217 -> 42;
            case 218 -> 132;
            case 219 -> 118;
            case 220 -> 213;
            case 221 -> 175;
            case 222 -> 168;
            case 223 -> 11;
            case 224 -> 248;
            case 225 -> 119;
            case 226 -> 92;
            case 227 -> 126;
            case 228 -> 45;
            case 229 -> 115;
            case 230 -> 194;
            case 231 -> 208;
            case 232 -> 218;
            case 233 -> 176;
            case 234 -> 76;
            case 235 -> 21;
            case 236 -> 152;
            case 237 -> 34;
            case 238 -> 53;
            case 239 -> 91;
            case 240 -> 57;
            case 241 -> 255;
            case 242 -> 151;
            case 243 -> 161;
            case 244 -> 212;
            case 245 -> 191;
            case 246 -> 206;
            case 247 -> 98;
            case 248 -> 35;
            case 249 -> 158;
            case 250 -> 205;
            case 251 -> 230;
            case 252 -> 237;
            case 253 -> 199;
            case 254 -> 133;
            default -> 143;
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
