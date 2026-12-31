package me.octo.client;

import it.unimi.dsi.fastutil.ints.Int2IntOpenHashMap;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import me.octo.client.events.impl.IIIIlllIlllIllIlllIIlIlIlIIIlIlIlllIlIlIlIIIlIlIllIlllIlIllllIlIlIIllllIllIllIlIIlIIl;
import me.octo.client.events.impl.IlIlIlllIIIIIllIllIllIlIlIlIIlIIIIlllIIIllllIIllIllIIIlllIIlIlIllllIlIllIIlIIIllIlIll;
import me.octo.client.events.impl.base.annotations.SubscribeEvent;
import me.octo.client.utils.llIIIIlIIIllIIllIllIIllIlIIlIlIlllIlllIlIlIlIIlIlIIIIllllllIllIIIIlIllIllIIIlIIlIllll;
import net.minecraft.world.entity.Entity;
import org.jetbrains.annotations.NotNull;

public final class IIllIlIllIlIllllllIIIIlIlIIIllIllllIlIIlIllIIIllllllIlIIlIllIIlIIlllIllllIIlllIIlIllI {
   @NotNull
   public static IIllIlIllIlIllllllIIIIlIlIIIllIllllIlIIlIllIIIllllllIlIIlIllIIlIIlllIllllIIlllIIlIllI IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl;
   @NotNull
   private static Int2IntOpenHashMap lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII;
   @NotNull
   private static Object IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl;
   private static String[] a;
   private static String[] b;

   private IIllIlIllIlIllllllIIIIlIlIIIllIllllIlIIlIllIIIllllllIlIIlIllIIlIIlllIllllIIlllIIlIllI() {
   }

   // $VF: Extended synchronized range to monitorexit
   @JvmStatic
   public static final void a(@NotNull Entity var0, int var1) {
      short var10001 = -31931;
      short var10002 = -25649;
      Intrinsics.checkNotNullParameter(var0, "entity");
      Object var2 = IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl;
      synchronized (var2) {
         int var3 = 0;
         var3 = lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII.put(var0.getId(), var1);
      }
   }

   @JvmStatic
   public static final void a(@NotNull Entity var0, @NotNull llIIIIlIIIllIIllIllIIllIlIIlIlIlllIlllIlIlIlIIlIlIIIIllllllIllIIIIlIllIllIIIlIIlIllll var1) {
      short var10001 = -31931;
      short var10002 = -25649;
      Intrinsics.checkNotNullParameter(var0, "entity");
      var10001 = -31926;
      var10002 = -18035;
      Intrinsics.checkNotNullParameter(var1, "color");
      a(var0, var1.o());
   }

   @JvmStatic
   public static final void a(@NotNull Entity var0, @NotNull llllllIllIlllIllIllllIIllIlllIIIlIIIlllIIllIIIIllIIlllIIlIlIllIllIIIlIllIIIIllIIlIIll var1) {
      short var10001 = -31935;
      short var10002 = 21384;
      Intrinsics.checkNotNullParameter(var0, "entity");
      var10001 = -31936;
      var10002 = 22346;
      Intrinsics.checkNotNullParameter(var1, "color");
      a(var0, var1.h());
   }

   // $VF: Extended synchronized range to monitorexit
   @JvmStatic
   public static final void a(@NotNull Entity var0) {
      short var10001 = -31931;
      short var10002 = -25649;
      Intrinsics.checkNotNullParameter(var0, "entity");
      Object var1 = IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl;
      synchronized (var1) {
         int var2 = 0;
         var2 = lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII.remove(var0.getId());
      }
   }

   // $VF: Extended synchronized range to monitorexit
   @JvmStatic
   public static final void a() {
      Object var0 = IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl;
      synchronized (var0) {
         boolean var1 = false;
         lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII.clear();
         Unit var4 = Unit.INSTANCE;
      }
   }

   @SubscribeEvent
   public final void a(@NotNull IIIIlllIlllIllIlllIIlIlIlIIIlIlIlllIlIlIlIIIlIlIllIlllIlIllllIlIlIIllllIllIllIlIIlIIl var1) {
      short var10001 = -31927;
      short var10002 = 29116;
      Intrinsics.checkNotNullParameter(var1, "event");
      a();
   }

   @SubscribeEvent
   public final void a(@NotNull IlIlIlllIIIIIllIllIllIlIlIlIIlIIIIlllIIIllllIIllIllIIIlllIIlIlIllllIlIllIIlIIIllIlIll param1) {
      boolean var2 = IIllIlllIlIIllIlIIIlllIIIIIIllllllIIlIIIIlllIIIllllIIIIIIIlIllIllIIIIllIIIlIllIlIIIlI.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll.c();
      Intrinsics.checkNotNullParameter(param1, "event");
      if (param1.o() != IlIlIlllIIIIIllIllIllIlIlIlIIlIIIIlllIIIllllIIllIllIIIlllIIlIlIllllIlIllIIlIIIllIlIll.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl) {
         return;
      }
      var var3 = me.octo.client.utils.lIlIIIlIlIllllllIllllIIIIllIlllIIllIlllIlIIllIlllllllIllIIIIlIIIIIIIIllllIIIlllIlIlII.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII.level;
      if (var3 == null) {
         return;
      }

      java.util.List<kotlin.Pair<Entity, llllllIllIlllIllIllllIIllIlllIIIlIIIlllIIllIIIIllIIlllIIlIlIllIllIIIlIllIIIIllIIlIIll>> var4;
      synchronized (IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl) {
         if (var2) {
            // At offsets 70-93 monitorexit receives the unlocked map.
            throw new IllegalMonitorStateException();
         }
         if (lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII.isEmpty()) {
            return;
         }
         var var8 = lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII.int2IntEntrySet();
         Intrinsics.checkNotNullExpressionValue(var8, "int2IntEntrySet(...)");
         var4 = new java.util.ArrayList<>();
         for (it.unimi.dsi.fastutil.ints.Int2IntMap.Entry var20 : var8) {
            Entity var22 = var3.getEntity(var20.getIntKey());
            if (var22 != null) {
               var4.add(kotlin.TuplesKt.to(var22, new llllllIllIlllIllIllllIIllIlllIIIlIIIlllIIllIIIIllIIlllIIlIlIllIllIIIlIllIIIIllIIlIIll(var20.getIntValue())));
            }
         }
      }
      if (var4.isEmpty()) {
         return;
      }

      float var5 = me.octo.client.utils.lIlIIIlIlIllllllIllllIIIIllIlllIIllIlllIlIIllIlllllllIllIIIIlIIIIIIIIllllIIIlllIlIlII.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII.getDeltaTracker().getGameTimeDeltaPartialTick(true);
      var var6 = param1.l();
      var var7 = param1.k();
      IIllIlIllIllllIIllllllIIlIlIIIlllIlIIllIllIllIIlIIIlIlIIIllIIIllllIlIIIIllllIIlIlIlIl var8 = IIllIlIllIllllIIllllllIIlIlIIIlllIlIIllIllIllIIlIIIlIlIIIllIIIllllIlIIIIllllIIlIlIlIl.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII;
      var var9 = me.octo.client.utils.lIlIIIlIlIllllllIllllIIIIllIlllIIllIlllIlIIllIlllllllIllIIIIlIIIIIIIIllllIIIlllIlIlII.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII.gameRenderer.getMainCamera();
      Intrinsics.checkNotNullExpressionValue(var9, "getMainCamera(...)");
      org.lwjgl.opengl.GL11C.glEnable(2848);
      IIllIlllIlIIllIlIIIlllIIIIIIllllllIIlIIIIlllIIIllllIIIIIIIlIllIllIIIIllIIIlIllIlIIIlI var11 = IIllIlllIlIIllIlIIIlllIIIIIIllllllIIlIIIIlllIIIllllIIIIIIIlIllIllIIIIllIIIlIllIlIIIlI.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.b(var7, var6, var9);
      try {
         IIllIlIllIllllIIllllllIIlIlIIIlllIlIIllIllIllIIlIIIlIlIIIllIIIllllIlIIIIllllIIlIlIlIl var15 = switch (lllIIIlIIIlllllIllIIIllllIlIlIIIIllIIlIIIlIlIIlIllIlllIIllIlIlIIlllIIIlIlIIIIIlllllll$llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl[var8.ordinal()]) {
            case 1 -> IIllIlIllIllllIIllllllIIlIlIIIlllIlIIllIllIllIIlIIIlIlIIIllIIIllllIlIIIIllllIIlIlIlIl.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII;
            case 2 -> IIllIlIllIllllIIllllllIIlIlIIIlllIlIIllIllIllIIlIIIlIlIIIllIIIllllIlIIIIllllIIlIlIlIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl;
            default -> throw new NoWhenBranchMatchedException();
         };
         IIllIlIllIllllIIllllllIIlIlIIIlllIlIIllIllIllIIlIIIlIlIIIllIIIllllIlIIIIllllIIlIlIlIl var17 = var11.d();
         var11.a(var15);
         try {
            var var22 = var11.b();
            var22.pushPose();
            try {
               var var26 = var11.c().position();
               Intrinsics.checkNotNullExpressionValue(var26, "position(...)");
               var22.translate(-var26.x, -var26.y, -var26.z);
               for (kotlin.Pair<Entity, llllllIllIlllIllIllllIIllIlllIIIlIIIlllIIllIIIIllIIlllIIlIlIllIllIIIlIllIIIIllIIlIIll> var30 : var4) {
                  Entity var31 = var30.component1();
                  llllllIllIlllIllIllllIIllIlllIIIlIIIlllIIllIIIIllIIlllIIlIlIllIllIIIlIllIIIIllIIlIIll var32 = var30.component2();
                  var var33 = var31.getPosition(var5);
                  Intrinsics.checkNotNullExpressionValue(var33, "getPosition(...)");
                  var var34 = var31.getBoundingBox().move(var33.subtract(var31.position()));
                  Intrinsics.checkNotNullExpressionValue(var34, "move(...)");
                  lllIIIlIIIlllllIllIIIllllIlIlIIIIllIIlIIIlIlIIlIllIlllIIllIlIlIIlllIIIlIlIIIIIlllllll.a(var11, var34, var32, null, 0, 0, 0.0F, 56, null);
               }
            } finally {
               var22.popPose();
            }
         } finally {
            var11.a(var17);
         }
      } finally {
         var11.f();
         org.lwjgl.opengl.GL11C.glDisable(2848);
      }
      param1.q();
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static {
      char[] var23 = null; // PX-FIX
   pxClinit: {
      String[] var5 = new String[14];
      int var3 = 0;
      String var2 = "G.\u001f -\u0006xF&\u008a\u0017k\u0010X3`wÄÀ\u0099Ö\u008cÛ3\u008cìxÿ_\tRZh$Àdñîn\t\u00854\u0092é\u009fÝ\u001aÙ\u0013\u0006æÁõzmu\u0005Éé\u0001cÀ\u0014Û1ß?\u0015ú\\\u001e\u008dÎè\u0007u9DTÈ\u0001\u0081å\u0010¼\u001bürW`ëÂÂYúÜÕrØ\u001e\u0005×ñÂ`¸\u0005ãc\u008b\t¿\u0012µüÝ\u0093}øf¿\u009c%3KÉ\u0097ýcî&";
      int var4 = "G.\u001f -\u0006xF&\u008a\u0017k\u0010X3`wÄÀ\u0099Ö\u008cÛ3\u008cìxÿ_\tRZh$Àdñîn\t\u00854\u0092é\u009fÝ\u001aÙ\u0013\u0006æÁõzmu\u0005Éé\u0001cÀ\u0014Û1ß?\u0015ú\\\u001e\u008dÎè\u0007u9DTÈ\u0001\u0081å\u0010¼\u001bürW`ëÂÂYúÜÕrØ\u001e\u0005×ñÂ`¸\u0005ãc\u008b\t¿\u0012µüÝ\u0093}øf¿\u009c%3KÉ\u0097ýcî&"
         .length();
      char var1 = 5;
      int var11 = -1;

      label52:
      while (true) {
         byte var10000 = 123;
         String var10001 = var2.substring(++var11, var11 + var1);
         byte var10002 = -1;

         while (true) {
            label47: {
               char[] var27 = var10001.toCharArray();
               int var10004 = var27.length;
               int var6 = 0;
               byte var30 = var10000;
               var23 = var27;
               int var17 = var10004;
               byte var35;
               char[] var39;
               int var10006;
               if (var10004 <= 1) {
                  var39 = var27;
                  var35 = var10000;
                  var10006 = var6;
               } else {
                  var30 = var10000;
                  var17 = var10004;
                  if (var10004 <= var6) {
                     break label47;
                  }

                  var39 = var27;
                  var35 = var10000;
                  var10006 = var6;
               }

               while (true) {
                  var39[var10006] = (char)(var39[var10006] ^ var35 ^ switch (var6 % 7) {
                     case 0 -> 21;
                     case 1 -> 109;
                     case 2 -> 34;
                     case 3 -> 49;
                     case 4 -> 13;
                     case 5 -> 53;
                     default -> 95;
                  });
                  var6++;
                  if (var30 == 0) {
                     var10006 = var30;
                     var39 = var23;
                     var35 = var30;
                  } else {
                     if (var17 <= var6) {
                        break;
                     }

                     var39 = var23;
                     var35 = var30;
                     var10006 = var6;
                  }
               }
            }

            String var32 = new String(var23).intern();
            switch (var10002) {
               case 0:
                  var5[var3++] = var32;
                  if ((var11 += var1) >= var4) {
                     a = var5;
                     b = new String[14];
                     IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl = new IIllIlIllIlIllllllIIIIlIlIIIllIllllIlIIlIllIIIllllllIlIIlIllIIlIIlllIllllIIlllIIlIllI();
                     Int2IntOpenHashMap var7 = new Int2IntOpenHashMap();
                     boolean var9 = false;
                     var7.defaultReturnValue(0);
                     lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII = var7;
                     IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl = new Object();
                     llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl
                        .lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII
                        .a(IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl);
                     break pxClinit;
                  }

                  var1 = var2.charAt(var11);
                  break;
               default:
                  var5[var3++] = var32;
                  if ((var11 += var1) < var4) {
                     var1 = var2.charAt(var11);
                     continue label52;
                  }

                  var2 = "zWF\u0019l\u0099b.äL\u0087\u0081¥\r\u0007ÅéK\u0099ÓÜg3e}¤ú";
                  var4 = "zWF\u0019l\u0099b.äL\u0087\u0081¥\r\u0007ÅéK\u0099ÓÜg3e}¤ú".length();
                  var1 = '\r';
                  var11 = -1;
            }

            var10000 = 4;
            var10001 = var2.substring(++var11, var11 + var1);
            var10002 = 0;
         }
      }
   }
}

   private static NoWhenBranchMatchedException a(NoWhenBranchMatchedException var0) {
      return var0;
   }

   private static String a(int var0, int var1) {
      int var2 = (var0 ^ -31936) & 65535;
      if (b[var2] == null) {
         char[] var3 = a[var2].toCharArray();

         short var4 = switch (var3[0] & 0xFF) {
            case 0 -> 151;
            case 1 -> 93;
            case 2 -> 170;
            case 3 -> 208;
            case 4 -> 118;
            case 5 -> 156;
            case 6 -> 54;
            case 7 -> 18;
            case 8 -> 133;
            case 9 -> 148;
            case 10 -> 89;
            case 11 -> 190;
            case 12 -> 25;
            case 13 -> 52;
            case 14 -> 223;
            case 15 -> 237;
            case 16 -> 206;
            case 17 -> 104;
            case 18 -> 86;
            case 19 -> 220;
            case 20 -> 236;
            case 21 -> 32;
            case 22 -> 21;
            case 23 -> 14;
            case 24 -> 75;
            case 25 -> 130;
            case 26 -> 179;
            case 27 -> 101;
            case 28 -> 137;
            case 29 -> 183;
            case 30 -> 55;
            case 31 -> 74;
            case 32 -> 149;
            case 33 -> 215;
            case 34 -> 35;
            case 35 -> 115;
            case 36 -> 24;
            case 37 -> 65;
            case 38 -> 114;
            case 39 -> 212;
            case 40 -> 10;
            case 41 -> 0;
            case 42 -> 249;
            case 43 -> 9;
            case 44 -> 73;
            case 45 -> 164;
            case 46 -> 185;
            case 47 -> 127;
            case 48 -> 39;
            case 49 -> 56;
            case 50 -> 110;
            case 51 -> 85;
            case 52 -> 139;
            case 53 -> 70;
            case 54 -> 168;
            case 55 -> 175;
            case 56 -> 246;
            case 57 -> 204;
            case 58 -> 61;
            case 59 -> 82;
            case 60 -> 227;
            case 61 -> 209;
            case 62 -> 199;
            case 63 -> 113;
            case 64 -> 253;
            case 65 -> 19;
            case 66 -> 84;
            case 67 -> 145;
            case 68 -> 99;
            case 69 -> 229;
            case 70 -> 123;
            case 71 -> 17;
            case 72 -> 27;
            case 73 -> 111;
            case 74 -> 146;
            case 75 -> 162;
            case 76 -> 36;
            case 77 -> 230;
            case 78 -> 169;
            case 79 -> 218;
            case 80 -> 232;
            case 81 -> 7;
            case 82 -> 251;
            case 83 -> 107;
            case 84 -> 228;
            case 85 -> 142;
            case 86 -> 100;
            case 87 -> 64;
            case 88 -> 219;
            case 89 -> 78;
            case 90 -> 126;
            case 91 -> 157;
            case 92 -> 213;
            case 93 -> 174;
            case 94 -> 112;
            case 95 -> 106;
            case 96 -> 4;
            case 97 -> 94;
            case 98 -> 2;
            case 99 -> 195;
            case 100 -> 8;
            case 101 -> 69;
            case 102 -> 66;
            case 103 -> 161;
            case 104 -> 187;
            case 105 -> 31;
            case 106 -> 202;
            case 107 -> 43;
            case 108 -> 6;
            case 109 -> 45;
            case 110 -> 29;
            case 111 -> 243;
            case 112 -> 250;
            case 113 -> 166;
            case 114 -> 80;
            case 115 -> 136;
            case 116 -> 158;
            case 117 -> 33;
            case 118 -> 131;
            case 119 -> 155;
            case 120 -> 167;
            case 121 -> 210;
            case 122 -> 58;
            case 123 -> 37;
            case 124 -> 248;
            case 125 -> 116;
            case 126 -> 83;
            case 127 -> 79;
            case 128 -> 20;
            case 129 -> 53;
            case 130 -> 15;
            case 131 -> 222;
            case 132 -> 255;
            case 133 -> 62;
            case 134 -> 239;
            case 135 -> 147;
            case 136 -> 226;
            case 137 -> 67;
            case 138 -> 90;
            case 139 -> 40;
            case 140 -> 201;
            case 141 -> 159;
            case 142 -> 207;
            case 143 -> 41;
            case 144 -> 95;
            case 145 -> 44;
            case 146 -> 119;
            case 147 -> 154;
            case 148 -> 77;
            case 149 -> 49;
            case 150 -> 23;
            case 151 -> 235;
            case 152 -> 128;
            case 153 -> 186;
            case 154 -> 92;
            case 155 -> 71;
            case 156 -> 28;
            case 157 -> 141;
            case 158 -> 134;
            case 159 -> 98;
            case 160 -> 252;
            case 161 -> 231;
            case 162 -> 221;
            case 163 -> 12;
            case 164 -> 117;
            case 165 -> 211;
            case 166 -> 247;
            case 167 -> 165;
            case 168 -> 176;
            case 169 -> 121;
            case 170 -> 42;
            case 171 -> 152;
            case 172 -> 234;
            case 173 -> 238;
            case 174 -> 124;
            case 175 -> 140;
            case 176 -> 129;
            case 177 -> 144;
            case 178 -> 191;
            case 179 -> 60;
            case 180 -> 50;
            case 181 -> 178;
            case 182 -> 177;
            case 183 -> 13;
            case 184 -> 87;
            case 185 -> 224;
            case 186 -> 122;
            case 187 -> 193;
            case 188 -> 26;
            case 189 -> 51;
            case 190 -> 233;
            case 191 -> 48;
            case 192 -> 76;
            case 193 -> 105;
            case 194 -> 11;
            case 195 -> 120;
            case 196 -> 3;
            case 197 -> 63;
            case 198 -> 102;
            case 199 -> 172;
            case 200 -> 125;
            case 201 -> 184;
            case 202 -> 88;
            case 203 -> 38;
            case 204 -> 57;
            case 205 -> 97;
            case 206 -> 214;
            case 207 -> 181;
            case 208 -> 189;
            case 209 -> 109;
            case 210 -> 132;
            case 211 -> 171;
            case 212 -> 180;
            case 213 -> 188;
            case 214 -> 47;
            case 215 -> 194;
            case 216 -> 241;
            case 217 -> 153;
            case 218 -> 216;
            case 219 -> 197;
            case 220 -> 205;
            case 221 -> 192;
            case 222 -> 30;
            case 223 -> 242;
            case 224 -> 203;
            case 225 -> 160;
            case 226 -> 103;
            case 227 -> 182;
            case 228 -> 254;
            case 229 -> 225;
            case 230 -> 46;
            case 231 -> 59;
            case 232 -> 1;
            case 233 -> 22;
            case 234 -> 245;
            case 235 -> 240;
            case 236 -> 81;
            case 237 -> 138;
            case 238 -> 34;
            case 239 -> 96;
            case 240 -> 72;
            case 241 -> 135;
            case 242 -> 196;
            case 243 -> 5;
            case 244 -> 91;
            case 245 -> 108;
            case 246 -> 173;
            case 247 -> 200;
            case 248 -> 198;
            case 249 -> 244;
            case 250 -> 143;
            case 251 -> 68;
            case 252 -> 16;
            case 253 -> 217;
            case 254 -> 150;
            default -> 163;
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
