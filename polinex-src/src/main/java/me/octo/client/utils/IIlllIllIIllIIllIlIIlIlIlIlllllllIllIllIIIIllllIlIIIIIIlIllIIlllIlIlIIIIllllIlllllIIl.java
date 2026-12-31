package me.octo.client.utils;

import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import me.octo.client.lIllllIllllIIllIlIllIlIlIIIIlIIlllllllIlIIIIIIlIlIlIIIlIIIIllIllllIllllIIIlllIIIIlIlI;
import me.octo.client.events.impl.base.annotations.SubscribeEvent;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientboundSystemChatPacket;
import org.jetbrains.annotations.NotNull;
import java.util.Collection;
import me.octo.client.IIIIIIIIlIIIIIlIlllIllllIllllIlIlllIIllIIlllIIIlIIIlllIlIlIlIIlllIIlllIIIIIlIIIlIIllI;
import me.octo.client.utils.player.IllIIlIIIIlIIIlIlIlllllIIIIlllllIlIllIllIIllIIlllIllllIIIlIIIllIIlIIIIllIlIlIIIlllIll;
import kotlin.collections.MapsKt;
import kotlin.text.StringsKt;
import kotlin.TuplesKt;
import me.octo.client.lIlIllIlIlIllIlllllIlIlIIIlIllIIIllIIlllIIIIIIlIlIIllIIlIlllllIIIlllIlIllIIIlllIllIII;
import me.octo.client.events.impl.llIlIIIIlIlllIIllllIIllIllIIIlIIIIIIIlIIIllIIllIllllllllllIllIIIllIlIlIlIlIIlIIIllIII;

public final class IIlllIllIIllIIllIlIIlIlIlIlllllllIllIllIIIIllllIlIIIIIIlIllIIlllIlIlIIIIllllIlllllIIl
   extends lllIlIIllIlIIIIIllllIllIlllllIlIIIIIIlIlIllIIlIIlllIllIlllllIIIIIIlIIIIIlIllllIlllIll {
   public static me.octo.client.lIllllIllllIIllIlIllIlIlIIIIlIIlllllllIlIIIIIIlIlIlIIIlIIIIllIllllIllllIIIlllIIIIlIlI a(me.octo.client.utils.IIlllIllIIllIIllIlIIlIlIlIlllllllIllIllIIIIllllIlIIIIIIlIllIIlllIlIlIIIIllllIlllllIIl var0, me.octo.client.IIIIIIIIlIIIIIlIlllIllllIllllIlIlllIIllIIlllIIIlIIIlllIlIlIlIIlllIIlllIIIIIlIIIlIIllI var1, int var2, int var3, java.lang.Object var4) {
      String guard = lIIIllIIIllllIIllIlIlIlIllIIlIlllIIlIllIllIIlIlIIlIIIIlIIlIlIIlllIIlIIlIIlllIIlIllllI.c();
      int bit = var3 & 2;
      if (guard == null) {
         var2 = bit;
      } else if (bit != 0) {
         var2 = 1000;
      }

      return var0.a(var1, var2);
   }
   // PX-FIX ovld (replaced in place by phaseA TOPd: real Kotlin default-args bridge; jar descriptor (Lme/octo/client/utils/IIlllIllIIllIIllIlIIlIlIlIlllllllIllIllIIIIllllIlIIIIIIlIllIIlllIlIlIIIIllllIlllllIIl;Lme/octo/client/IIIIIIIIlIIIIIlIlllIllllIllllIlIlllIIllIIlllIIIlIIIlllIlIlIlIIlllIIlllIIIIIlIIIlIIllI;IILjava/lang/Object;)Lme/octo/client/lIllllIllllIIllIlIllIlIlIIIIlIIlllllllIlIIIIIIlIlIlIIIlIIIIllIllllIllllIIIlllIIIIlIlI;)
   public final me.octo.client.lIllllIllllIIllIlIllIlIlIIIIlIIlllllllIlIIIIIIlIlIlIIIlIIIIllIllllIllllIIIlllIIIIlIlI a(@NotNull IIIIIIIIlIIIIIlIlllIllllIllllIlIlllIIllIIlllIIIlIIIlllIlIlIlIIlllIIlllIIIIIlIIIlIIllI var1, int var2) {
      String gate = lIIIllIIIllllIIllIlIlIlIllIIlIlllIIlIllIllIIlIlIIlIIIIlIIlIlIIlllIIlIIlIIlllIIlIllllI.c();
      Intrinsics.checkNotNullParameter(var1, "location");
      if (gate != null) {
         switch (var1) {
            case lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI -> {
               return new me.octo.client.lIllllIllllIIllIlIllIlIlIIIIlIIlllllllIlIIIIIIlIlIlIIIlIIIIllIllllIllllIIIlllIIIIlIlI(var1, var2, new net.minecraft.world.phys.Vec3(0.5d, 77.0d, -0.5d), "/warp hub");
            }
            case IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI -> {
               return new me.octo.client.lIllllIllllIIllIlIllIlIlIIIIlIIlllllllIlIIIIIIlIlIlIIIlIIIIllIllllIllllIIIlllIIIIlIlI(var1, var2, new net.minecraft.world.phys.Vec3(29.5d, 72.0d, 1.5d), "/warp museum");
            }
            case IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll -> {
               return new me.octo.client.lIllllIllllIIllIlIllIlIlIIIIlIIlllllllIlIIIIIIlIlIlIIIlIIIIllIllllIllllIIIlllIIIIlIlI(var1, var2, new net.minecraft.world.phys.Vec3(-547.0d, 109.0d, -22.5d), "/warp galatea");
            }
            case IIllIlIIIIlIllllllllllIlIIllIIIIllIlIllIlllIIlIIlIIIIIlIlIIlIlIIlIllIllIIIIIllllIlIIl, llIIlIIIlIlIlIIIllIlIlllllllllIllIlIlIIIlIlIllIllIIIllIIlllllIIllIlIIlIllllIlIllIlllI -> {
               return new me.octo.client.lIllllIllllIIllIlIllIlIlIIIIlIIlllllllIlIIIIIIlIlIlIIIlIIIIllIllllIllllIIIlllIIIIlIlI(IIIIIIIIlIIIIIlIlllIllllIllllIlIlllIIllIIlllIIIlIIIlllIlIlIlIIlllIIlllIIIIIlIIIlIIllI.llIIlIIIlIlIlIIIllIlIlllllllllIllIlIlIIIlIlIllIllIIIllIIlllllIIllIlIIlIllllIlIllIlllI, var2, new net.minecraft.world.phys.Vec3(0.5d, 149.0d, -68.5d), "/warp forge");
            }
            case IllIIlllIIIlllllIlIIIllllIllIIlIIIIIlIIIIIIlIlllllllIIIlllIIllllIlIlIlIIlIlIIlllIllll -> {
               return new me.octo.client.lIllllIllllIIllIlIllIlIlIIIIlIIlllllllIlIIIIIIlIlIlIIIlIIIIllIllllIllllIIIlllIIIIlIlI(var1, var2, new net.minecraft.world.phys.Vec3(-503.0d, 101.0d, -275.0d), "/warp end");
            }
            case lllllIllllIlIIIIIIlllIIllllllIlIlIIlIIllIIlllllIIlIIIIIIlllllIIllllllllIIIlllIlllllll -> {
               return new me.octo.client.lIllllIllllIIllIlIllIlIlIIIIlIIlllllllIlIIIIIIlIlIlIIIlIIIIllIllllIllllIIIlllIIIIlIlI(var1, var2, new net.minecraft.world.phys.Vec3(-569.9d, 7.0d, -318.0d), "/warp void");
            }
            case IllIlllIlIIlIlIllIlllIlIlIIIIIIIllllllIIIIIllIIIlIlIllllIlllIllIllllIllllIlllllIllIIl -> {
               return new me.octo.client.lIllllIllllIIllIlIllIlIlIIIIlIIlllllllIlIIIIIIlIlIlIIIlIIIIllIllllIllllIIIlllIIIIlIlI(var1, var2, new net.minecraft.world.phys.Vec3(0.5d, 128.0d, 200.5d), "/warp camp");
            }
            case llIIllIIllIlIIlIIllllIlIlIIllIlIIIlIIlIIIIlIIIIllIllllIIlIIlllIllIllIlIllIIlllIlIlIlI -> {
               return new me.octo.client.lIllllIllllIIllIlIllIlIlIIIIlIIlllllllIlIIIIIIlIlIlIIIlIIIIllIllllIllllIIIlllIIIIlIlI(var1, var2, new net.minecraft.world.phys.Vec3(-360.0d, 80.0d, -430.5d), "/warp isle");
            }
            case lIIlIlIlIllIlIIIlllIllllIllIIlllllIlIlIIlIIlIIlIIlllIlllIIllIIlllIIIIIlIIIIIlIlllllIl -> {
               net.minecraft.world.phys.Vec3 zero = net.minecraft.world.phys.Vec3.ZERO;
               Intrinsics.checkNotNullExpressionValue(zero, "ZERO");
               return new me.octo.client.lIllllIllllIIllIlIllIlIlIIIIlIIlllllllIlIIIIIIlIlIlIIIlIIIIllIllllIllllIIIlllIIIIlIlI(var1, var2, zero, "/warp ch");
            }
            case IIlllllIlIIlIllIllllIlIIlIIIlllllIIllIlIlIlIIIIlllIIlllIllIllIIIIIllllIIIIllllIIlIlII -> {
               return new me.octo.client.lIllllIllllIIllIlIllIlIlIIIIlIIlllllllIlIIIIIIlIlIlIIIlIIIIllIllllIllllIIIlllIIIIlIlI(var1, var2, new net.minecraft.world.phys.Vec3(-50.0d, 78.0d, 0), "/warp jerry");
            }
            case IIllIlIlIlIIlIIIlIIIIlIlIllllIlIlIIIIlIIlIIlIIlllIllllllIlIIIlIllIllIlllIlIllIllIllIl -> {
               return new me.octo.client.lIllllIllllIIllIlIllIlIlIIIIlIIlllllllIlIIIIIIlIlIlIIIlIIIIllIllllIllllIIIlllIIIIlIlI(var1, var2, new net.minecraft.world.phys.Vec3(-200.0d, 84.0d, -200.0d), "/warp spider");
            }
            case lIlIIllIIIIIIIIlIllIllIllIIIlIlllIlIlIllIlIIlllIllIIIllllllIlIlIIlIIIllIIIlIIlIIIIlll -> {
               return new me.octo.client.lIllllIllllIIllIlIllIlIlIIIIlIIlllllllIlIIIIIIlIlIlIIIlIIIIllIllllIllllIIIlllIIIIlIlI(var1, var2, new net.minecraft.world.phys.Vec3(-266.0d, 78.0d, -18.0d), "/warp park");
            }
            case IIlllllIlIlIIIIIlIIlllllIIIIllIlIIIIllIIllIIIIllIIIIIIIIlllIllIllIlIllIIlllIlllIlIlll -> {
               return new me.octo.client.lIllllIllllIIllIlIllIlIlIIIIlIIlllllllIlIIIIIIlIlIlIIIlIIIIllIllllIllllIIIlllIIIIlIlI(var1, var2, new net.minecraft.world.phys.Vec3(-49.0d, 122.0d, 69.0d), "/warp rift");
            }
            case IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII -> {
               net.minecraft.world.phys.Vec3 zero = net.minecraft.world.phys.Vec3.ZERO;
               Intrinsics.checkNotNullExpressionValue(zero, "ZERO");
               return new me.octo.client.lIllllIllllIIllIlIllIlIlIIIIlIIlllllllIlIIIIIIlIlIlIIIlIIIIllIllllIllllIIIlllIIIIlIlI(var1, var2, zero, "/skyblock");
            }
            case IIllIllIlllIlllIIllIlIIlllIlIIlIIIIIIIlIllIlIlIlIIIlIIIlllIIIIlIllIlIlIlllIIIllIllIll -> {
               return new me.octo.client.lIllllIllllIIllIlIllIlIlIIIIlIIlllllllIlIIIIIIlIlIlIIIlIIIIllIllllIllllIIIlllIIIIlIlI(var1, var2, new net.minecraft.world.phys.Vec3(-12.5d, 74.0d, -10.5d), "/warp bayou");
            }
            case lIIIIIllIllIllIllllIIlllIlIlllIIIlIllIlIlIIIIIIIIlIIllllIIIIIIIllIlIlIIIlIlIllIllIlll -> {
               return new me.octo.client.lIllllIllllIIllIlIllIlIlIIIIlIIlllllllIlIIIIIIlIlIlIIIlIIIIllIllllIllllIIIlllIIIIlIlI(var1, var2, new net.minecraft.world.phys.Vec3(113.5d, 71.0d, -207.5d), "/warp barn");
            }
            case lIlIIIlIlIllllIlIIllIIllIIIIllllIIlIIlllIlIIIlIIlIIIlllIlIllIIlIllllIIIlIlIllIIllIlll -> {
               return new me.octo.client.lIllllIllllIIllIlIllIlIlIIIIlIIlllllllIlIIIIIIlIlIlIIIlIIIIllIllllIllllIIIlllIIIIlIlI(var1, var2, new net.minecraft.world.phys.Vec3(513.5d, 106.0d, 526.5d), "/warp cn");
            }
            case llllllIIIlIlIIIllllIIIIllIIlIlIlIIIlIIlIlIIIlllIlIllIlllIIllIlIIIIIllIlIlIlIlllllllIl -> {
               return new me.octo.client.lIllllIllllIIllIlIllIlIlIIIIlIIlllllllIlIIIIIIlIlIlIIIlIIIIllIllllIllllIIIlllIIIIlIlI(var1, var2, new net.minecraft.world.phys.Vec3(160.5d, 77.0d, -370.0d), "/warp desert");
            }
            case llIlIIlIlIIllIlIIIlIIlIlIIIlIlIIIIIIIIIllllIlIllIIlIIlIllIIIIIIlIlIllIIIllIlllllIlllI -> {
               return new me.octo.client.lIllllIllllIIllIlIllIlIlIIIIlIIlllllllIlIIIIIIlIlIlIIIlIIIIllIllllIllllIIIlllIIIIlIlI(var1, var2, new net.minecraft.world.phys.Vec3(281.5d, 104.0d, -547.5d), "/warp trapper");
            }
            case lIllIIllIlllIlIlllIllIlIlIIIllllllllllIlllIllIlIIlIIlllIlIIlllIlIIIlllIIllIIllIllIlII -> {
               return new me.octo.client.lIllllIllllIIllIlIllIlIlIIIIlIIlllllllIlIIIIIIlIlIlIIIlIIIIllIllllIllllIIIlllIIIIlIlI(var1, var2, new net.minecraft.world.phys.Vec3(-15.5d, 71.0d, 1.5d), "/warp atoll");
            }
         }
      }
      me.octo.client.utils.player.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.g("The location: " + var1.name() + " isn't registered!");
      net.minecraft.world.phys.Vec3 zero = net.minecraft.world.phys.Vec3.ZERO;
      Intrinsics.checkNotNullExpressionValue(zero, "ZERO");
      return new me.octo.client.lIllllIllllIIllIlIllIlIlIIIIlIIlllllllIlIIIIIIlIlIlIIIlIIIIllIllllIllllIIIlllIIIIlIlI(var1, Integer.MAX_VALUE, zero, "/warp hub");
   }

   @NotNull
   public final String b(@NotNull IIIIIIIIlIIIIIlIlllIllllIllllIlIlllIIllIIlllIIIlIIIlllIlIlIlIIlllIIlllIIIIIlIIIlIIllI location) {
      Intrinsics.checkNotNullParameter(location, "location");
      return switch (location.ordinal()) {
         case 3 -> "Hub";
         case 14 -> "Dwarven Mines";
         case 16 -> "Dwarven Camp";
         case 6 -> "Galatea";
         case 7 -> "Park";
         case 21 -> "The End";
         case 12 -> "Crystal Hollows";
         case 18 -> "Garden";
         case 17 -> "Mineshaft";
         case 20 -> "Crimson Isle";
         case 27 -> "The Rift";
         case 23 -> "Mushroom Desert";
         case 28 -> "Trapper Den";
         case 29 -> "Lotus Atoll";
         default -> "Limbo";
      };
   }

   public final String c(IIIIIIIIlIIIIIlIlllIllllIllllIlIlllIIllIIlllIIIlIIIlllIlIlIlIIlllIIlllIIIIIlIIIlIIllI location) {
      // PX-RESTORE R2028: original c(location) and its 31-entry enum switch table.
      Intrinsics.checkNotNullParameter(location, "location");
      return switch (location) {
         case lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI -> "Hub";
         case IIllIlIIIIlIllllllllllIlIIllIIIIllIlIllIlllIIlIIlIIIIIlIlIIlIlIIlIllIllIIIIIllllIlIIl -> "Dwarven Mines";
         case IllIlllIlIIlIlIllIlllIlIlIIIIIIIllllllIIIIIllIIIlIlIllllIlllIllIllllIllllIlllllIllIIl -> "Dwarven Camp";
         case IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll -> "Galatea";
         case lIlIIllIIIIIIIIlIllIllIllIIIlIlllIlIlIllIlIIlllIllIIIllllllIlIlIIlIIIllIIIlIIlIIIIlll -> "The Park";
         case IllIIlllIIIlllllIlIIIllllIllIIlIIIIIlIIIIIIlIlllllllIIIlllIIllllIlIlIlIIlIlIIlllIllll -> "The End";
         case lIIlIlIlIllIlIIIlllIllllIllIIlllllIlIlIIlIIlIIlIIlllIlllIIllIIlllIIIIIlIIIIIlIlllllIl -> "Crystal Hollows";
         case IIllllIllllIIIIllIIlIllIIlIllIlIlllIlIlIlIIIllIllIllIllIlIIIlllIlllIlIllllIlIIlIIllll -> "Garden";
         case IlIlIlIIIIIlIllllllIllIIIIllIlIIlIIIlllllIllIIlIIlIIIllIlIlIIllIlIIllIIllllIlIIllIlIl -> "Mineshaft";
         case llIIllIIllIlIIlIIllllIlIlIIllIlIIIlIIlIIIIlIIIIllIllllIIlIIlllIllIllIlIllIIlllIlIlIlI -> "Crimson Isle";
         case IIlllllIlIlIIIIIlIIlllllIIIIllIlIIIIllIIllIIIIllIIIIIIIIlllIllIllIlIllIIlllIlllIlIlll -> "The Rift";
         case llllllIIIlIlIIIllllIIIIllIIlIlIlIIIlIIlIlIIIlllIlIllIlllIIllIlIIIIIllIlIlIlIlllllllIl -> "Mushroom Desert";
         case llIlIIlIlIIllIlIIIlIIlIlIIIlIlIIIIIIIIIllllIlIllIIlIIlIllIIIIIIlIlIllIIIllIlllllIlllI -> "Trapper Den";
         case lIllIIllIlllIlIlllIllIlIlIIIllllllllllIlllIllIlIIlIIlllIlIIlllIlIIIlllIIllIIllIllIlII -> "Lotus Atoll";
         case IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl -> "Unknown";
         case lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII -> "Limbo";
         case IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl -> "Lobby";
         case IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII -> "Skyblock";
         case IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI -> "Museum";
         case IlIIlllIllIIlIlllIlIIlIIlIIIlllIIIllIlIllllllIlllIIIIIIlIlIIIIllIIlllIIlIlIIIIlllllII -> "Private Island";
         case llIllIllIllllllIllIlIIIlIllIIlIlIllIllIllIIIllIIlIlIIIllllllllIllIlllllIlIIlIlIlllllI -> "Mines";
         case lIIIIIIlllIlllllIlllIllIIIlIlllIllIlIllIIIlllIlIllIlIllllllIIlIIlIlllIIIlIIIlIIlIlIIl -> "Deep Caverns";
         case lllIlIIIIIllIIIIlllIlllIIIlllIllllIIIlIIlIlIIlllIIIIIlIllIlIlIlllIlIIlllIIlIlIIlllIlI -> "Gold Mine";
         case lIlIIIlIlIllllIlIIllIIllIIIIllllIIlIIlllIlIIIlIIlIIIlllIlIllIIlIllllIIIlIlIllIIllIlll -> "Crystal Nucleus";
         case llIIlIIIlIlIlIIIllIlIlllllllllIllIlIlIIIlIlIllIllIIIllIIlllllIIllIlIIlIllllIlIllIlllI -> "Dwarven Forge";
         case IIllIlIlIlIIlIIIlIIIIlIlIllllIlIlIIIIlIIlIIlIIlllIllllllIlIIIlIllIllIlllIlIllIllIllIl -> "Spider's Den";
         case lllllIllllIlIIIIIIlllIIllllllIlIlIIlIIllIIlllllIIlIIIIIIlllllIIllllllllIIIlllIlllllll -> "Void";
         case lIIIIIllIllIllIllllIIlllIlIlllIIIlIllIlIlIIIIIIIIlIIllllIIIIIIIllIlIlIIIlIlIllIllIlll -> "Barn";
         case IIllIllIlllIlllIIllIlIIlllIlIIlIIIIIIIlIllIlIlIlIIIlIIIlllIIIIlIllIlIlIlllIIIllIllIll -> "Backwater Bayou";
         case IIlllllIlIIlIllIllllIlIIlIIIlllllIIllIlIlIlIIIIlllIIlllIllIllIIIIIllllIIIIllllIIlIlII -> "Jerry's Workshop";
         case IIIlIIIIIlIllIIllIlIIllIIllIlllIllIIIllIlIlIlIIIIIllIIIIlIlllIIIIIllIIlIIlIllIllIIIll -> "Hub Crypt";
         default -> throw new NoWhenBranchMatchedException();
      };
   }

   @NotNull
   public final String d(@NotNull IIIIIIIIlIIIIIlIlllIllllIllllIlIlllIIllIIlllIIIlIIIlllIlIlIlIIlllIIlllIIIIIlIIIlIIllI location) {
      Intrinsics.checkNotNullParameter(location, "location");
      return switch (location.ordinal()) {
         case 3 -> "The Hub";
         case 14 -> "The Dwarven Mines";
         case 16 -> "The Dwarven Camp";
         case 6 -> "The Galatea";
         case 7 -> "The Park";
         case 21 -> "The End";
         case 12 -> "Crystal Hollows";
         case 13 -> "Crystal Nucleus";
         case 18 -> "The Garden";
         case 25 -> "Backwater Bayou";
         case 17 -> "Mineshaft";
         case 20 -> "The Crimson Isle";
         case 27 -> "The Rift";
         case 29 -> "Lotus Atoll";
         default -> "Limbo";
      };
   }

   @NotNull
   public static IIlllIllIIllIIllIlIIlIlIlIlllllllIllIllIIIIllllIlIIIIIIlIllIIlllIlIlIIIIllllIlllllIIl IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI;
   @NotNull
   private static me.octo.client.IIIIIIIIlIIIIIlIlllIllllIllllIlIlllIIllIIlllIIIlIIIlllIlIlIlIIlllIIlllIIIIIlIIIlIIllI IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll;
   @NotNull
   private static me.octo.client.IIIIIIIIlIIIIIlIlllIllllIllllIlIlllIIllIIlllIIIlIIIlllIlIlIlIIlllIIlllIIIIIlIIIlIIllI lIlIIllIIIIIIIIlIllIllIllIIIlIlllIlIlIllIlIIlllIllIIIllllllIlIlIIlIIIllIIIlIIlIIIIlll;
   private static boolean IlIIlllIllIIlIlllIlIIlIIlIIIlllIIIllIlIllllllIlllIIIIIIlIlIIIIllIIlllIIlIlIIIIlllllII;
   @NotNull
   private static lIIllIIIlllIIIlIIIIllllllIIlllIIllllIIIllllllllIIlIIIlllIllllIlllIllIIIIIIllIIIlllIlI llIllIllIllllllIllIlIIIlIllIIlIlIllIllIllIIIllIIlIlIIIllllllllIllIlllllIlIIlIlIlllllI;
   @NotNull
   private static lIIllIIIlllIIIlIIIIllllllIIlllIIllllIIIllllllllIIlIIIlllIllllIlllIllIIIIIIllIIIlllIlI lIIIIIIlllIlllllIlllIllIIIlIlllIllIlIllIIIlllIlIllIlIllllllIIlIIlIlllIIIlIIIlIIlIlIIl;
   private static String lllIlIIIIIllIIIIlllIlllIIIlllIllllIIIlIIlIlIIlllIIIIIlIllIlIlIlllIlIIlllIIlIlIIlllIlI;
   private static String[] c;
   private static String[] d;

   private IIlllIllIIllIIllIlIIlIlIlIlllllllIllIllIIIIllllIlIIIIIIlIllIIlllIlIlIIIIllllIlllllIIl() {
   }

   @NotNull
   public final me.octo.client.IIIIIIIIlIIIIIlIlllIllllIllllIlIlllIIllIIlllIIIlIIIlllIlIlIlIIlllIIlllIIIIIlIIIlIIllI g() {
      return IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll;
   }

   public final void a(@NotNull me.octo.client.IIIIIIIIlIIIIIlIlllIllllIllllIlIlllIIllIIlllIIIlIIIlllIlIlIlIIlllIIlllIIIIIlIIIlIIllI var1) {
      short var10001 = 21690;
      short var10002 = -16648;
      Intrinsics.checkNotNullParameter(var1, "<set-?>");
      IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll = var1;
   }

   @SubscribeEvent
   public final void a(@NotNull llIlIIIIlIlllIIllllIIllIllIIIlIIIIIIIlIIIllIIllIllllllllllIllIIIllIlIlIlIlIIlIIIllIII event) {
      // PX-RESTORE R2028: original tick region discovery and publication, offsets 0–430.
      String gate = lIIIllIIIllllIIllIlIlIlIllIIlIlllIIlIllIllIIlIlIIlIIIIlIIlIlIIlllIIlIIlIIlllIIlIllllI.c();
      Intrinsics.checkNotNullParameter(event, "event");
      boolean inWorld = IllIIlIIIIlIIIlIlIlllllIIIIlllllIlIllIllIIllIIlllIllllIIIlIIIllIIlIIIIllIlIlIIIlllIll.m();
      if (gate != null) {
         if (!inWorld || IlIIlllIllIIlIlllIlIIlIIlIIIlllIIIllIlIllllllIlllIIIIIIlIlIIIIllIIlllIIlIlIIIIlllllII || !lIIIIIIlllIlllllIlllIllIIIlIlllIllIlIllIIIlllIlIllIlIllllllIIlIIlIlllIIIlIIIlIIlIlIIl.a(Integer.valueOf(500))) {
            return;
         }
         if (this.h()) {
            IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll = IIIIIIIIlIIIIIlIlllIllllIllllIlIlllIIllIIlllIIIlIIIlllIlIlIlIIlllIIlllIIIIIlIIIlIIllI.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl;
            for (String line : lIIllIIIlIlIIIlIIIIIlIlIIlIIIIIIIIlIIllIIIIlIlllIIllIIllIIlllllllIIllIllIlllllIlIlIII.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.h()) {
               if (StringsKt.startsWith(line, "Area: ", false)) {
                  IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll = this.a(StringsKt.removePrefix(line, "Area: "));
                  break;
               }
            }
         } else if (this.i()) {
            IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll = IIIIIIIIlIIIIIlIlllIllllIllllIlIlllIIllIIlllIIIlIIIlllIlIlIlIIlllIIlllIIIIIlIIIlIIllI.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl;
         } else {
            IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll = IIIIIIIIlIIIIIlIlllIllllIllllIlIlllIIllIIlllIIIlIIIlllIlIlIlIIlllIIlllIIIIIlIIIlIIllI.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl;
         }
      } else {
         // The null gate carries m() to offset 208 rather than invoking h() or i().
         if (inWorld) {
            IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll = IIIIIIIIlIIIIIlIlllIllllIllllIlIlllIIllIIlllIIIlIIIlllIlIlIlIIlllIIlllIIIIIlIIIlIIllI.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl;
         }
         IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll = IIIIIIIIlIIIIIlIlllIllllIllllIlIlllIIllIIlllIIIlIIIlllIlIlIlIIlllIIlllIIIIIlIIIlIIllI.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl;
      }

      IIIIIIIIlIIIIIlIlllIllllIllllIlIlllIIllIIlllIIIlIIIlllIlIlIlIIlllIIlllIIIIIlIIIlIIllI current = IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll;
      IIIIIIIIlIIIIIlIlllIllllIllllIlIlllIIllIIlllIIIlIIIlllIlIlIlIIlllIIlllIIIIIlIIIlIIllI previous = lIlIIllIIIIIIIIlIllIllIllIIIlIlllIlIlIllIlIIlllIllIIIllllllIlIlIIlIIIllIIIlIIlIIIIlll;
      if (gate != null && current == previous) {
         lIIIIIIlllIlllllIlllIllIIIlIlllIllIlIllIIIlllIlIllIlIllllllIIlIIlIlllIIIlIIIlIIlIlIIl.f();
         return;
      }
      if (gate != null) {
         current = IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll;
         previous = IIIIIIIIlIIIIIlIlllIllllIllllIlIlllIIllIIlllIIIlIIIlllIlIlIlIIlllIIlllIIIIIlIIIlIIllI.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl;
      }
      if (current != previous) {
         if (IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll == IIIIIIIIlIIIIIlIlllIllllIllllIlIlllIIllIIlllIIIlIIIlllIlIlIlIIlllIIlllIIIIIlIIIlIIllI.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII) {
            var macro = lIlIllIlIlIllIlllllIlIlIIIlIllIIIllIIlllIIIIIIlIlIIllIIlIlllllIIIlllIlIllIIIlllIllIII.llIIlIIIlIlIlIIIllIlIlllllllllIllIlIlIIIlIlIllIllIIIllIIlllllIIllIlIIlIllllIlIllIlllI;
            String active = macro == null ? null : macro.aj();
            lIlIIlIlIlIlllIlllIIlllIlIllIIIIIlllIIIIllIIlllIlllllllIllIllIIIIlllIIlIIllIlllIIIlll.a("limbo_detected", MapsKt.mapOf(TuplesKt.to("active_macro", active == null ? "None" : active)), true, true);
         }
         lIlIIlIlIlIlllIlllIIlllIlIllIIIIIlllIIIIllIIlllIlllllllIllIllIIIIlllIIlIIllIlllIIIlll.a("world_change", MapsKt.mapOf(TuplesKt.to("location", this.c(IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll))), false, false);
      }
      lIlIIllIIIIIIIIlIllIllIllIIIlIlllIlIlIllIlIIlllIllIIIllllllIlIlIIlIIIllIIIlIIlIIIIlll = IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll;
      lIIIIIIlllIlllllIlllIllIIIlIlllIllIlIllIIIlllIlIllIlIllllllIIlIIlIlllIIIlIIIlIIlIlIIl.f();
   }

   @SubscribeEvent
   public final void a(@NotNull me.octo.client.events.impl.IIIIlllIlllIllIlllIIlIlIlIIIlIlIlllIlIlIlIIIlIlIllIlllIlIllllIlIlIIllllIllIllIlIIlIIl param1) {
      String var2 = me.octo.client.utils.lIIIllIIIllllIIllIlIlIlIllIIlIlllIIlIllIllIIlIlIIlIIIIlIIlIlIIlllIIlIIlIIlllIIlIllllI.c();
      Intrinsics.checkNotNullParameter(param1, "event");
      if (this.IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll == me.octo.client.IIIIIIIIlIIIIIlIlllIllllIllllIlIlllIIllIIlllIIIlIIIlllIlIlIlIIlllIIlllIIIIIlIIIlIIllI.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII) {
        boolean var3 = llIllIllIllllllIllIlIIIlIllIIlIlIllIllIllIIIllIIlIlIIIllllllllIllIlllllIlIIlIlIlllllI.a(java.lang.Integer.valueOf(1000));
        if (var2 == null) {
          IlIIlllIllIIlIlllIlIIlIIlIIIlllIIIllIlIllllllIlllIIIIIIlIlIIIIllIIlllIIlIlIIIIlllllII = var3;
          lIIIIIIlllIlllllIlllIllIIIlIlllIllIlIllIIIlllIlIllIlIllllllIIlIIlIlllIIIlIIIlIIlIlIIl.f();
        } else if (var3) {
          IlIIlllIllIIlIlllIlIIlIIlIIIlllIIIllIlIllllllIlllIIIIIIlIlIIIIllIIlllIIlIlIIIIlllllII = false;
          lIIIIIIlllIlllllIlllIllIIIlIlllIllIlIllIIIlllIlIllIlIllllllIIlIIlIlllIIIlIIIlIIlIlIIl.f();
        }
      }
   }

   @SubscribeEvent
   public final void a(@NotNull me.octo.client.events.impl.IlIIIlIlIIlIlllIlIIlIIllIllIlllllIIIlIllllIlIIIlIlIlllllIIIIIllIlllIlIlllllIlllIlIIll var1) {
      Object var9 = null; // PX-FIX
      Object var7 = null; // PX-FIX
      String var10000 = lIIIllIIIllllIIllIlIlIlIllIIlIlllIIlIllIllIIlIlIIlIIIIlIIlIlIIlllIIlIIlIIlllIIlIllllI.c();
      short var10002 = 21712;
      short var10003 = -30155;
      Intrinsics.checkNotNullParameter(var1, "event");
      String var2 = var10000;
      Packet var3 = var1.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI;

      label44: {
         try {
            var7 = var3 instanceof ClientboundSystemChatPacket;
            if (var2 == null) {
               break label44;
            }

            if (!((Boolean)var7)) {
               return;
            }
         } catch (NoWhenBranchMatchedException var6) {
            throw (RuntimeException)a(var6);
         }

         var7 = ((ClientboundSystemChatPacket)var3).overlay();
      }

      if (!((Boolean)var7)) {
         IIllIIIlIllllIlIlIIIlIIIlIIIlIIllIIllIIlIllIIIIlIlIIllIIllIIllllIlIIllIIIIIIllIllIlll var8 = IIllIIIlIllllIlIlIIIlIIIlIIIlIIllIIllIIlIllIIIIlIlIIllIIllIIllllIlIIllIIIIIIllIllIlll.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI;
         String var10001 = ((ClientboundSystemChatPacket)var3).content().getString();
         var10003 = 21705;
         short var10004 = 2139;
         Intrinsics.checkNotNullExpressionValue(var10001, "getString(...)");
         String var4 = var8.a(var10001);

         label30: {
            try {
               short var10 = 21659;
               var10002 = 30448;
               var9 = Intrinsics.areEqual(var4, "You were spawned in Limbo.");
               if (var2 == null) {
                  break label30;
               }

               if (!((Boolean)var9)) {
                  return;
               }
            } catch (NoWhenBranchMatchedException var5) {
               throw (RuntimeException)a(var5);
            }

            var9 = true;
         }

         IlIIlllIllIIlIlllIlIIlIIlIIIlllIIIllIlIllllllIlllIIIIIIlIlIIIIllIIlllIIlIlIIIIlllllII =((Boolean)( var9));
         llIllIllIllllllIllIlIIIlIllIIlIlIllIllIllIIIllIIlIlIIIllllllllIllIlllllIlIIlIlIlllllI.f();
         IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll = me.octo.client.IIIIIIIIlIIIIIlIlllIllllIllllIlIlllIIllIIlllIIIlIIIlllIlIlIlIIlllIIlllIIIIIlIIIlIIllI.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII;
      }
   }

   @NotNull
   public final me.octo.client.IIIIIIIIlIIIIIlIlllIllllIllllIlIlllIIllIIlllIIIlIIIlllIlIlIlIIlllIIlllIIIIIlIIIlIIllI a(@NotNull String param1) {
      String gate = lIIIllIIIllllIIllIlIlIlIllIIlIlllIIlIllIllIIlIlIIlIIIIlIIlIlIIlllIIlIIlIIlllIIlIllllI.c();
      Intrinsics.checkNotNullParameter(param1, "name");
      if (gate == null) {
         return IIIIIIIIlIIIIIlIlllIllllIllllIlIlllIIllIIlllIIIlIIIlllIlIlIlIIlllIIlllIIIIIlIIIlIIllI.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl;
      }
      var var3 = this.a().player;
      if (var3 == null) {
         return me.octo.client.IIIIIIIIlIIIIIlIlllIllllIllllIlIlllIIllIIlllIIIlIIIlllIlIlIlIIlllIIlllIIIIIlIIIlIIllI.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl;
      }
      switch (param1) {
         case "Hub":
            return me.octo.client.IIIIIIIIlIIIIIlIlllIllllIllllIlIlllIIllIIlllIIIlIIIlllIlIlIlIIlllIIlllIIIIIlIIIlIIllI.lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI;
         case "Galatea":
            return me.octo.client.IIIIIIIIlIIIIIlIlllIllllIllllIlIlllIIllIIlllIIIlIIIlllIlIlIlIIlllIIlllIIIIIlIIIlIIllI.IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll;
         case "The Park":
            return me.octo.client.IIIIIIIIlIIIIIlIlllIllllIllllIlIlllIIllIIlllIIIlIIIlllIlIlIlIIlllIIlllIIIIIlIIIlIIllI.lIlIIllIIIIIIIIlIllIllIllIIIlIlllIlIlIllIlIIlllIllIIIllllllIlIlIIlIIIllIIIlIIlIIIIlll;
         case "The End":
            return me.octo.client.IIIIIIIIlIIIIIlIlllIllllIllllIlIlllIIllIIlllIIIlIIIlllIlIlIlIIlllIIlllIIIIIlIIIlIIllI.IllIIlllIIIlllllIlIIIllllIllIIlIIIIIlIIIIIIlIlllllllIIIlllIIllllIlIlIlIIlIlIIlllIllll;
         case "Crystal Hollows":
            return me.octo.client.IIIIIIIIlIIIIIlIlllIllllIllllIlIlllIIllIIlllIIIlIIIlllIlIlIlIIlllIIlllIIIIIlIIIlIIllI.lIIlIlIlIllIlIIIlllIllllIllIIlllllIlIlIIlIIlIIlIIlllIlllIIllIIlllIIIIIlIIIIIlIlllllIl;
         case "Crystal Nucleus":
            return me.octo.client.IIIIIIIIlIIIIIlIlllIllllIllllIlIlllIIllIIlllIIIlIIIlllIlIlIlIIlllIIlllIIIIIlIIIlIIllI.lIlIIIlIlIllllIlIIllIIllIIIIllllIIlIIlllIlIIIlIIlIIIlllIlIllIIlIllllIIIlIlIllIIllIlll;
         case "Crimson Isle":
            return me.octo.client.IIIIIIIIlIIIIIlIlllIllllIllllIlIlllIIllIIlllIIIlIIIlllIlIlIlIIlllIIlllIIIIIlIIIlIIllI.llIIllIIllIlIIlIIllllIlIlIIllIlIIIlIIlIIIIlIIIIllIllllIIlIIlllIllIllIlIllIIlllIlIlIlI;
         case "Backwater Bayou":
            return me.octo.client.IIIIIIIIlIIIIIlIlllIllllIllllIlIlllIIllIIlllIIIlIIIlllIlIlIlIIlllIIlllIIIIIlIIIlIIllI.IIllIllIlllIlllIIllIlIIlllIlIIlIIIIIIIlIllIlIlIlIIIlIIIlllIIIIlIllIlIlIlllIIIllIllIll;
         case "Jerry's Workshop":
            return me.octo.client.IIIIIIIIlIIIIIlIlllIllllIllllIlIlllIIllIIlllIIIlIIIlllIlIlIlIIlllIIlllIIIIIlIIIlIIllI.IIlllllIlIIlIllIllllIlIIlIIIlllllIIllIlIlIlIIIIlllIIlllIllIllIIIIIllllIIIIllllIIlIlII;
         case "Spider's Den":
            return me.octo.client.IIIIIIIIlIIIIIlIlllIllllIllllIlIlllIIllIIlllIIIlIIIlllIlIlIlIIlllIIlllIIIIIlIIIlIIllI.IIllIlIlIlIIlIIIlIIIIlIlIllllIlIlIIIIlIIlIIlIIlllIllllllIlIIIlIllIllIlllIlIllIllIllIl;
         case "Lotus Atoll":
            return me.octo.client.IIIIIIIIlIIIIIlIlllIllllIllllIlIlllIIllIIlllIIIlIIIlllIlIlIlIIlllIIlllIIIIIlIIIlIIllI.lIllIIllIlllIlIlllIllIlIlIIIllllllllllIlllIllIlIIlIIlllIlIIlllIlIIIlllIIllIIllIllIlII;
         case "The Farming Islands": {
            double var5 = me.octo.client.utils.player.llIlIIIIlIlllIIllllIIllIllIIIlIIIIIIIlIIIllIIllIllllllllllIllIIIllIlIlIlIlIIlIIIllIII.a(var3).x;
            if (var5 >= 273.0 && var5 <= 286.0) {
               var5 = me.octo.client.utils.player.llIlIIIIlIlllIIllllIIllIllIIIlIIIIIIIlIIIllIIllIllllllllllIllIIIllIlIlIlIlIIlIIIllIII.a(var3).y;
               if (var5 >= 103.0 && var5 <= 116.0) {
                  var5 = me.octo.client.utils.player.llIlIIIIlIlllIIllllIIllIllIIIlIIIIIIIlIIIllIIllIllllllllllIllIIIllIlIlIlIlIIlIIIllIII.a(var3).z;
                  if (var5 >= -553.0 && var5 <= -538.0) {
                     return me.octo.client.IIIIIIIIlIIIIIlIlllIllllIllllIlIlllIIllIIlllIIIlIIIlllIlIlIlIIlllIIlllIIIIIlIIIlIIllI.llIlIIlIlIIllIlIIIlIIlIlIIIlIlIIIIIIIIIllllIlIllIIlIIlIllIIIIIIlIlIllIIIllIlllllIlllI;
                  }
               }
            }
            return me.octo.client.utils.player.IllIIlIIIIlIIIlIlIlllllIIIIlllllIlIllIllIIllIIlllIllllIIIlIIIllIIlIIIIllIlIlIIIlllIll.w().z > -320.0 ? me.octo.client.IIIIIIIIlIIIIIlIlllIllllIllllIlIlllIIllIIlllIIIlIIIlllIlIlIlIIlllIIlllIIIIIlIIIlIIllI.lIIIIIllIllIllIllllIIlllIlIlllIIIlIllIlIlIIIIIIIIlIIllllIIIIIIIllIlIlIIIlIlIllIllIlll : me.octo.client.IIIIIIIIlIIIIIlIlllIllllIllllIlIlllIIllIIlllIIIlIIIlllIlIlIlIIlllIIlllIIIIIlIIIlIIllI.llllllIIIlIlIIIllllIIIIllIIlIlIlIIIlIIlIlIIIlllIlIllIlllIIllIlIIIIIllIlIlIlIlllllllIl;
         }
         case "Dwarven Mines":
            if (IllIIlIIIIlIIIlIlIlllllIIIIlllllIlIllIllIIllIIlllIllllIIIlIIIllIIlIIIIllIlIlIIIlllIll.w().z > 191.0 && IllIIlIIIIlIIIlIlIlllllIIIIlllllIlIllIllIIllIIlllIllllIIIlIIIllIIlIIIIllIlIlIIIlllIll.w().y < 180.0) {
               return IIIIIIIIlIIIIIlIlllIllllIllllIlIlllIIllIIlllIIIlIIIlllIlIlIlIIlllIIlllIIIIIlIIIlIIllI.IllIlllIlIIlIlIllIlllIlIlIIIIIIIllllllIIIIIllIIIlIlIllllIlllIllIllllIllllIlllllIllIIl;
            }
            return IIIIIIIIlIIIIIlIlllIllllIllllIlIlllIIllIIlllIIIlIIIlllIlIlIlIIlllIIlllIIIIIlIIIlIIllI.IIllIlIIIIlIllllllllllIlIIllIIIIllIlIllIlllIIlIIlIIIIIlIlIIlIlIIlIllIllIIIIIllllIlIIl;
         case "Mineshaft":
            return me.octo.client.IIIIIIIIlIIIIIlIlllIllllIllllIlIlllIIllIIlllIIIlIIIlllIlIlIlIIlllIIlllIIIIIlIIIlIIllI.IlIlIlIIIIIlIllllllIllIIIIllIlIIlIIIlllllIllIIlIIlIIIllIlIlIIllIlIIllIIllllIlIIllIlIl;
         case "The Rift":
            return me.octo.client.IIIIIIIIlIIIIIlIlllIllllIllllIlIlllIIllIIlllIIIlIIIlllIlIlIlIIlllIIlllIIIIIlIIIlIIllI.IIlllllIlIlIIIIIlIIlllllIIIIllIlIIIIllIIllIIIIllIIIIIIIIlllIllIllIlIllIIlllIlllIlIlll;
         case "Private Island":
            return me.octo.client.IIIIIIIIlIIIIIlIlllIllllIllllIlIlllIIllIIlllIIIlIIIlllIlIlIlIIlllIIlllIIIIIlIIIlIIllI.IlIIlllIllIIlIlllIlIIlIIlIIIlllIIIllIlIllllllIlllIIIIIIlIlIIIIllIIlllIIlIlIIIIlllllII;
         default:
            return me.octo.client.IIIIIIIIlIIIIIlIlllIllllIllllIlIlllIIllIIlllIIIlIIIlllIlIlIlIIlllIIlllIIIIIlIIIlIIllI.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl;
      }
}

   public static void b(String var0) {
      lllIlIIIIIllIIIIlllIlllIIIlllIllllIIIlIIlIlIIlllIIIIIlIllIlIlIlllIlIIlllIIlIlIIlllIlI = var0;
   }

   public static String s() {
      return lllIlIIIIIllIIIIlllIlllIIIlllIllllIIIlIIlIlIIlllIIIIIlIllIlIlIlllIlIIlllIIlIlIIlllIlI;
   }

   public final boolean h() {
      String var1 = lIIIllIIIllllIIllIlIlIlIllIIlIlllIIlIllIllIIlIlIIlIIIIlIIlIlIIlllIIlIIlIIlllIIlIllllI.c();
      if (var1 == null) {
         return false;
      }
      // PX-RESTORE R2029: h()/i() take the original early return when the sidebar is absent or empty.
      var lines = IlIlIlllIIIIIllIllIllIlIlIlIIlIIIIlllIIIllllIIllIllIIIlllIIlIlIllllIlIllIIlIIIllIlIll.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.d();
      if (lines == null || lines.isEmpty()) {
         return false;
      }
      for (String var5 : lines) {
         if (StringsKt.contains((CharSequence)var5, (CharSequence)"SKYBLOCK", true) || StringsKt.contains((CharSequence)var5, (CharSequence)"SKIBLOCK", true)) {
            return true;
         }
      }
      return false;
   }

   public final boolean i() {
      String var1 = lIIIllIIIllllIIllIlIlIlIllIIlIlllIIlIllIllIIlIlIIlIIIIlIIlIlIIlllIIlIIlIIlllIIlIllllI.c();
      if (var1 == null) {
         return false;
      }
      // PX-RESTORE R2029: h()/i() take the original early return when the sidebar is absent or empty.
      var lines = IlIlIlllIIIIIllIllIllIlIlIlIIlIIIIlllIIIllllIIllIllIIIlllIIlIlIllllIlIllIIlIIIllIlIll.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.d();
      if (lines == null || lines.isEmpty()) {
         return false;
      }
      for (String var5 : lines) {
         if (StringsKt.contains((CharSequence)var5, (CharSequence)"HYPIXEL", true) || StringsKt.contains((CharSequence)var5, (CharSequence)"PROTOTYPE", true)) {
            return true;
         }
      }
      return false;
   }

   public final boolean j() {
      return IlIlIlllIIIIIllIllIllIlIlIlIIlIIIIlllIIIllllIIllIllIIIlllIIlIlIllllIlIllIIlIIIllIlIll.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.b("Lava Springs");
   }

   public final boolean k() {
      return IlIlIlllIIIIIllIllIllIlIlIlIIlIIIIlllIIIllllIIllIllIIIlllIIlIlIllllIlIllIIlIIIllIlIll.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.b("Upper Mines");
   }

   public final boolean l() {
      return IlIlIlllIIIIIllIllIllIlIlIlIIlIIIIlllIIIllllIIllIllIIIlllIIlIlIllllIlIllIIlIIIllIlIll.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.b("Royal Mines");
   }

   public final boolean m() {
      return IlIlIlllIIIIIllIllIllIlIlIlIIlIIIIlllIIIllllIIllIllIIIlllIIlIlIllllIlIllIIlIIIllIlIll.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.b("Cliffside Veins");
   }

   public final boolean n() {
      return IlIlIlllIIIIIllIllIllIlIlIlIIlIIIIlllIIIllllIIllIllIIIlllIIlIlIllllIlIllIIlIIIllIlIll.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.b("Rampart's Quarry");
   }

   public final boolean o() {
      return IlIlIlllIIIIIllIllIllIlIlIlIIlIIIIlllIIIllllIIllIllIIIlllIIlIlIllllIlIllIIlIIIllIlIll.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.b("Great Ice Wall");
   }

   public final boolean p() {
      return IlIlIlllIIIIIllIllIllIlIlIlIIlIIIIlllIIIllllIIllIllIIIlllIIlIlIllllIlIllIIlIIIllIlIll.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.b("Goblin Burrows");
   }

   public final boolean q() {
      for (String var4 : lIIllIIIlIlIIIlIIIIIlIlIIlIIIIIIIIlIIllIIIIlIlllIIllIIllIIlllllllIIllIllIlllllIlIlIII.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.g().values()) {
         Intrinsics.checkNotNull(var4);
         if (var4.contains("Galatea")) {
            return true;
         }
      }
      return false;
   }

   public final boolean r() {
      for (String var4 : lIIllIIIlIlIIIlIIIIIlIlIIlIIIIIIIIlIIllIIIIlIlllIIllIIllIIlllllllIIllIllIlllllIlIlIII.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.g().values()) {
         Intrinsics.checkNotNull(var4);
         if (var4.contains("Museum")) {
            return true;
         }
      }
      return false;
   }

   private static NoWhenBranchMatchedException a(NoWhenBranchMatchedException var0) {
      return var0;
   }

   private static String a(int var0, int var1) {
      int var2 = (var0 ^ 21640) & 65535;
      if (d[var2] == null) {
         char[] var3 = c[var2].toCharArray();

         short var4 = switch (var3[0] & 0xFF) {
            case 0 -> 5;
            case 1 -> 102;
            case 2 -> 247;
            case 3 -> 204;
            case 4 -> 134;
            case 5 -> 84;
            case 6 -> 101;
            case 7 -> 133;
            case 8 -> 146;
            case 9 -> 248;
            case 10 -> 82;
            case 11 -> 59;
            case 12 -> 38;
            case 13 -> 48;
            case 14 -> 158;
            case 15 -> 194;
            case 16 -> 83;
            case 17 -> 4;
            case 18 -> 165;
            case 19 -> 19;
            case 20 -> 3;
            case 21 -> 13;
            case 22 -> 86;
            case 23 -> 42;
            case 24 -> 231;
            case 25 -> 112;
            case 26 -> 203;
            case 27 -> 249;
            case 28 -> 200;
            case 29 -> 115;
            case 30 -> 135;
            case 31 -> 21;
            case 32 -> 153;
            case 33 -> 77;
            case 34 -> 80;
            case 35 -> 26;
            case 36 -> 85;
            case 37 -> 192;
            case 38 -> 208;
            case 39 -> 175;
            case 40 -> 154;
            case 41 -> 90;
            case 42 -> 236;
            case 43 -> 41;
            case 44 -> 232;
            case 45 -> 156;
            case 46 -> 207;
            case 47 -> 95;
            case 48 -> 240;
            case 49 -> 179;
            case 50 -> 30;
            case 51 -> 55;
            case 52 -> 132;
            case 53 -> 104;
            case 54 -> 31;
            case 55 -> 159;
            case 56 -> 32;
            case 57 -> 68;
            case 58 -> 12;
            case 59 -> 234;
            case 60 -> 178;
            case 61 -> 98;
            case 62 -> 224;
            case 63 -> 202;
            case 64 -> 46;
            case 65 -> 206;
            case 66 -> 63;
            case 67 -> 66;
            case 68 -> 45;
            case 69 -> 218;
            case 70 -> 67;
            case 71 -> 44;
            case 72 -> 119;
            case 73 -> 191;
            case 74 -> 78;
            case 75 -> 176;
            case 76 -> 213;
            case 77 -> 169;
            case 78 -> 28;
            case 79 -> 1;
            case 80 -> 143;
            case 81 -> 230;
            case 82 -> 223;
            case 83 -> 198;
            case 84 -> 56;
            case 85 -> 65;
            case 86 -> 87;
            case 87 -> 164;
            case 88 -> 161;
            case 89 -> 252;
            case 90 -> 36;
            case 91 -> 188;
            case 92 -> 183;
            case 93 -> 162;
            case 94 -> 34;
            case 95 -> 217;
            case 96 -> 108;
            case 97 -> 187;
            case 98 -> 74;
            case 99 -> 9;
            case 100 -> 145;
            case 101 -> 53;
            case 102 -> 76;
            case 103 -> 27;
            case 104 -> 182;
            case 105 -> 35;
            case 106 -> 111;
            case 107 -> 177;
            case 108 -> 225;
            case 109 -> 37;
            case 110 -> 18;
            case 111 -> 140;
            case 112 -> 52;
            case 113 -> 209;
            case 114 -> 129;
            case 115 -> 99;
            case 116 -> 250;
            case 117 -> 29;
            case 118 -> 113;
            case 119 -> 219;
            case 120 -> 109;
            case 121 -> 141;
            case 122 -> 17;
            case 123 -> 122;
            case 124 -> 107;
            case 125 -> 201;
            case 126 -> 114;
            case 127 -> 226;
            case 128 -> 126;
            case 129 -> 79;
            case 130 -> 47;
            case 131 -> 89;
            case 132 -> 39;
            case 133 -> 197;
            case 134 -> 150;
            case 135 -> 127;
            case 136 -> 128;
            case 137 -> 103;
            case 138 -> 235;
            case 139 -> 8;
            case 140 -> 106;
            case 141 -> 14;
            case 142 -> 11;
            case 143 -> 233;
            case 144 -> 163;
            case 145 -> 50;
            case 146 -> 110;
            case 147 -> 62;
            case 148 -> 57;
            case 149 -> 167;
            case 150 -> 6;
            case 151 -> 173;
            case 152 -> 184;
            case 153 -> 121;
            case 154 -> 137;
            case 155 -> 0;
            case 156 -> 93;
            case 157 -> 97;
            case 158 -> 20;
            case 159 -> 180;
            case 160 -> 118;
            case 161 -> 246;
            case 162 -> 92;
            case 163 -> 211;
            case 164 -> 123;
            case 165 -> 244;
            case 166 -> 181;
            case 167 -> 10;
            case 168 -> 186;
            case 169 -> 2;
            case 170 -> 81;
            case 171 -> 193;
            case 172 -> 205;
            case 173 -> 105;
            case 174 -> 168;
            case 175 -> 254;
            case 176 -> 171;
            case 177 -> 100;
            case 178 -> 72;
            case 179 -> 94;
            case 180 -> 91;
            case 181 -> 22;
            case 182 -> 16;
            case 183 -> 120;
            case 184 -> 88;
            case 185 -> 25;
            case 186 -> 40;
            case 187 -> 15;
            case 188 -> 214;
            case 189 -> 212;
            case 190 -> 144;
            case 191 -> 125;
            case 192 -> 148;
            case 193 -> 237;
            case 194 -> 229;
            case 195 -> 199;
            case 196 -> 73;
            case 197 -> 155;
            case 198 -> 147;
            case 199 -> 117;
            case 200 -> 242;
            case 201 -> 51;
            case 202 -> 149;
            case 203 -> 71;
            case 204 -> 33;
            case 205 -> 64;
            case 206 -> 243;
            case 207 -> 172;
            case 208 -> 253;
            case 209 -> 131;
            case 210 -> 216;
            case 211 -> 228;
            case 212 -> 196;
            case 213 -> 151;
            case 214 -> 241;
            case 215 -> 69;
            case 216 -> 61;
            case 217 -> 255;
            case 218 -> 222;
            case 219 -> 210;
            case 220 -> 24;
            case 221 -> 152;
            case 222 -> 157;
            case 223 -> 136;
            case 224 -> 54;
            case 225 -> 220;
            case 226 -> 245;
            case 227 -> 96;
            case 228 -> 189;
            case 229 -> 139;
            case 230 -> 43;
            case 231 -> 138;
            case 232 -> 174;
            case 233 -> 166;
            case 234 -> 190;
            case 235 -> 238;
            case 236 -> 195;
            case 237 -> 185;
            case 238 -> 170;
            case 239 -> 75;
            case 240 -> 124;
            case 241 -> 58;
            case 242 -> 221;
            case 243 -> 116;
            case 244 -> 60;
            case 245 -> 130;
            case 246 -> 251;
            case 247 -> 142;
            case 248 -> 23;
            case 249 -> 7;
            case 250 -> 160;
            case 251 -> 227;
            case 252 -> 215;
            case 253 -> 49;
            case 254 -> 70;
            default -> 239;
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
   static {
      // PX-RESTORE R2029: original <clinit>()V, offsets 0-346.
      String[] strings = new String[112];
      String encoded = "\367\364\161\264\337\073\011\217\270\002\160\214\037\151\134\265\016\114\243\127\121\355\160\342" +
               "\342\261\242\254\101\324\017\007\360\012\217\156\314\316\273\013\240\264\355\176\050\370\244\151" +
               "\075\232\375\014\170\236\364\151\337\073\007\007\271\170\223\350\011\070\350\166\345\013\301\212" +
               "\111\002\004\126\067\333\107\006\243\067\261\133\366\344\014\054\322\225\010\055\205\157\057\166" +
               "\340\301\314\017\333\042\100\141\330\140\117\031\020\230\177\376\267\104\350\015\361\310\301\361" +
               "\253\114\032\135\334\264\022\037\271\021\227\127\176\026\203\145\040\105\115\176\002\220\136\174" +
               "\365\073\056\013\105\165\121\106\277\377\122\207\154\200\255\007\165\135\150\145\314\123\314\020" +
               "\025\035\201\033\335\123\047\264\337\217\067\260\202\301\037\134\012\227\006\013\050\364\062\073" +
               "\076\112\266\016\150\047\154\255\000\122\221\255\303\260\167\302\112\310\016\253\177\234\251\236" +
               "\125\350\164\027\370\164\235\035\211\032\153\344\070\075\003\315\062\050\053\355\062\151\144\267" +
               "\115\100\022\212\240\036\102\263\221\002\236\350\013\344\137\145\003\071\127\212\226\165\073\350" +
               "\015\372\312\240\261\207\104\237\134\147\222\023\037\020\014\225\345\242\356\313\131\263\264\355" +
               "\223\262\242\010\214\333\243\030\342\155\143\175\010\347\044\356\343\117\026\322\026\007\043\071" +
               "\047\037\116\355\157\010\366\365\067\370\327\161\153\065\005\160\012\360\224\013\014\022\063\273" +
               "\216\342\346\366\260\034\372\350\123\017\130\231\316\203\036\121\051\370\366\311\234\056\024\023" +
               "\002\010\127\017\072\001\224\057\276\362\017\143\173\154\043\007\063\317\066\047\305\003\247\041" +
               "\331\243\022\263\052\163\154\374\161\305\233\210\172\262\037\115\042\034\231\211\330\011\343\130" +
               "\205\343\045\113\006\036\034\011\102\270\331\362\122\320\276\255\207\020\266\315\077\377\302\207" +
               "\114\046\303\317\255\270\176\353\264\061\014\040\356\006\304\111\051\176\127\135\341\351\066\011" +
               "\331\245\174\373\316\336\237\150\265\005\046\014\076\244\300\003\054\211\364\004\222\136\351\057" +
               "\020\127\014\003\307\102\205\263\334\060\146\166\306\017\066\320\317\010\066\110\057\117\324\207" +
               "\013\353\005\335\044\143\246\024\007\315\220\120\124\043\360\376\005\251\017\317\304\376\017\244" +
               "\144\224\300\030\117\054\271\133\064\214\231\320\036\235\006\037\215\046\014\004\016\006\160\173" +
               "\201\105\301\005\010\302\254\261\323\005\034\147\216\007\125\377\046\225\210\134\036\013\076\125" +
               "\076\102\122\177\354\202\316\224\064\007\107\277\171\330\022\030\140\004\347\210\355\260\013\113" +
               "\162\212\272\160\207\353\235\012\167\254\011\247\074\015\157\064\332\051\067\123\017\004\370\220" +
               "\233\230\201\151\164\175\024\063\153\270\163\035\010\112\311\260\321\203\015\324\326\020\103\341" +
               "\117\002\340\147\234\312\153\350\042\344\165\214\254\245\014\305\212\323\064\136\214\225\010\026" +
               "\360\376\326\011\330\125\303\210\000\233\305\115\360\012\236\177\072\251\141\133\110\177\041\073" +
               "\011\347\036\005\053\065\122\011\046\127\023\014\205\150\366\052\260\000\013\044\235\244\230\175" +
               "\375\236\262\016\174\271\012\062\202\277\270\142\040\373\174\002\373\016\047\331\111\242\017\064" +
               "\313\351\053\344\303\067\226\235\005\156\123\070\211\370\012\213\223\210\232\204\144\076\346\236" +
               "\366\006\042\212\032\017\030\247\013\333\147\246\364\160\134\306\373\043\014\267\007\217\233\030" +
               "\065\047\307\324\007\164\265\147\360\310\177\051\013\017\045\014\353\024\115\067\175\357\274\134" +
               "\013\044\031\151\154\270\275\242\143\135\177\012\014\054\040\172\354\334\357\364\051\017\062\244" +
               "\323\014\143\021\156\073\104\326\337\250\151\036\157\311\012\253\175\214\107\004\337\044\203\227" +
               "\037\017\207\136\360\207\224\247\275\244\157\215\303\367\335\321\167\004\112\371\356\332\021\220" +
               "\352\236\241\237\223\243\233\075\245\014\353\237\023\315\326\051\004\352\155\047\210\017\120\150" +
               "\061\050\366\111\212\074\250\074\150\152\125\326\264\011\252\076\215\345\311\066\374\370\327\021" +
               "\134\033\142\045\151\334\071\115\155\242\170\025\312\126\356\232\137\013\370\313\366\077\370\211" +
               "\145\040\110\176\221\015\113\357\220\025\207\225\103\331\202\045\156\027\352\016\056\253\132\230" +
               "\244\267\111\052\011\157\213\026\021\212\013\147\277\017\003\300\260\375\173\310\253\364\005\227" +
               "\314\014\114\224\006\014\351\337\143\240\052\015\014\135\170\103\232\137\363\223\350\014\213\001" +
               "\301\014\375\366\136\361\373\013\222\027\064\342\246\044\014\153\122\222\242\301\046\127\020\173" +
               "\025\052\067\016\163\210\017\130\154\354\034\172\162\112\101\235\214\043\010\125\120\103\114\133" +
               "\357\254\360\010\132\373\151\034\251\355\012\155\017\025\032\242\017\336\266\364\206\106\311\346" +
               "\177\171\300\343\014\202\125\251\102\240\177\240\206\021\230\000\041\010\213\004\241\140\347\003" +
               "\320\167\012\137\000\022\350\327\052\117\065\302\304\014\264\206\157\070\170\060\254\172\177\261" +
               "\203\043\020\105\227\213\112\234\171\017\361\332\047\227\245\226\143\235\010\012\036\016\072\051" +
               "\322\022\353\064\335\062\010\263\146\217\044\144\263\050\007\013\340\327\057\032\167\005\373\320" +
               "\204\151\103\014\365\101\007\305\020\055\060\104\031\321\012\124\004\047\010\170\052\004\042\131" +
               "\156\013\017\322\353\237\315\064\230\154\301\136\356\211\312\266\217\126\016\147\006\164\236\233" +
               "\225\171\310\133\144\366\141\044\264";
      b((String)null);
      int[] keys = {114, 81, 118, 67, 12, 41, 82};
      int slot = 0;
      for (int phase = 0; phase < 2; phase++) {
         if (phase == 1) {
            encoded = "\030\307\353\015\343\221\032\103\111\203\337\075\375\041\257\064\227";
         }
         int length = phase == 0 ? 6 : 3;
         int xor = phase == 0 ? 11 : 124;
         for (int start = 0; ; ) {
            int end = start + length;
            char[] chars = encoded.substring(start, end).toCharArray();
            for (int i = 0; i < chars.length; i++) {
               chars[i] = (char)(chars[i] ^ keys[i % keys.length] ^ xor);
            }
            strings[slot++] = new String(chars).intern();
            if (end >= encoded.length()) {
               break;
            }
            length = encoded.charAt(end);
            start = end + 1;
         }
      }
      c = strings;
      d = new String[112];
      IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI = new IIlllIllIIllIIllIlIIlIlIlIlllllllIllIllIIIIllllIlIIIIIIlIllIIlllIlIlIIIIllllIlllllIIl();
      IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll = me.octo.client.IIIIIIIIlIIIIIlIlllIllllIllllIlIlllIIllIIlllIIIlIIIlllIlIlIlIIlllIIlllIIIIIlIIIlIIllI.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl;
      lIlIIllIIIIIIIIlIllIllIllIIIlIlllIlIlIllIlIIlllIllIIIllllllIlIlIIlIIIllIIIlIIlIIIIlll = me.octo.client.IIIIIIIIlIIIIIlIlllIllllIllllIlIlllIIllIIlllIIIlIIIlllIlIlIlIIlllIIlllIIIIIlIIIlIIllI.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl;
      llIllIllIllllllIllIlIIIlIllIIlIlIllIllIllIIIllIIlIlIIIllllllllIllIlllllIlIIlIlIlllllI = new lIIllIIIlllIIIlIIIIllllllIIlllIIllllIIIllllllllIIlIIIlllIllllIlllIllIIIIIIllIIIlllIlI();
      lIIIIIIlllIlllllIlllIllIIIlIlllIllIlIllIIIlllIlIllIlIllllllIIlIIlIlllIIIlIIIlIIlIlIIl = new lIIllIIIlllIIIlIIIIllllllIIlllIIllllIIIllllllllIIlIIIlllIllllIlllIllIIIIIIllIIIlllIlI();
   }

}