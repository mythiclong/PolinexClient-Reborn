package me.octo.client.utils;

import java.util.ArrayList;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.JsonBuilder;
import me.octo.client.IIlIIIllllIIlIlIlIllIIlIIlIllIllllIIllIlIIIllllIIllIlIIllllIlllIIIlllIIIIIIIIIIIlIIll;
import me.octo.client.IlllllllIlIIIlIlIIIlIIllIllIIIlllIlllIIIlIlIlIIIlIlIlIIlIlllIIlIllIlIlIlIlIllIllIllII;
import me.octo.client.llIlllllIIlllIllllIllIIIlllIIIIlllIIlIlIlIllIlIllIIIlIlllIlIIllllIlIIlIlIIlllIllIIIII;
import me.octo.client.events.impl.base.annotations.SubscribeEvent;
import me.octo.client.utils.commission.PolinexRoyalPigeonRecovery;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.monster.Creeper;
import net.minecraft.world.entity.monster.MagmaCube;
import net.minecraft.world.entity.monster.Silverfish;
import net.minecraft.world.entity.monster.Slime;
import net.minecraft.world.entity.monster.skeleton.Skeleton;
import net.minecraft.world.entity.monster.spider.Spider;
import net.minecraft.world.entity.monster.zombie.Zombie;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.network.protocol.game.ClientboundSystemChatPacket;
import java.util.Collection;
import java.io.File;
import kotlin.io.FilesKt;
import me.octo.client.events.impl.IlIIIlIlIIlIlllIlIIlIIllIllIlllllIIIlIllllIlIIIlIlIlllllIIIIIllIlllIlIlllllIlllIlIIll;
import me.octo.client.utils.player.IlIllIIllIIIlllIlIIlIlIIIIIIlIIlIIlllIIIlIllIllllIlIIlIIlllIIIllIllIllIIlIIIlllllIllI;
import me.octo.client.utils.player.IllIIlIIIIlIIIlIlIlllllIIIIlllllIlIllIllIIllIIlllIllllIIIlIIIllIIlIIIIllIlIlIIIlllIll;
import net.minecraft.world.item.ItemStack;
import kotlinx.serialization.json.JsonKt;
import java.lang.invoke.LambdaMetafactory;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.player.RemotePlayer;

public final class lIIllIlIIllIIIlIIlIIlIIllIIllIIIllIIIlIlIIlIlIlIlIlIllIllIlIIlIIIllIlIIIlIIlIIlIIIlII
   extends lllIlIIllIlIIIIIllllIllIlllllIlIIIIIIlIlIllIIlIIlllIllIlllllIIIIIIlIIIIIlIllllIlllIll {
   public static <T> T a(Object p0, Object p1) { return null; } // PX-FIX ovld

   public static <T> T b(Object p0, Object p1, Object p2) { return null; } // PX-FIX ovld

   public static <T> T c(Object p0, Object p1, Object p2) { return null; } // PX-FIX ovld

   @NotNull
   public static lIIllIlIIllIIIlIIlIIlIIllIIllIIIllIIIlIlIIlIlIlIlIlIllIllIlIIlIIIllIlIIIlIIlIIlIIIlII IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI;
   @NotNull
   private static Regex IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll;
   @NotNull
   private static Regex lIlIIllIIIIIIIIlIllIllIllIIIlIlllIlIlIllIlIIlllIllIIIllllllIlIlIIlIIIllIIIlIIlIIIIlll;
   @NotNull
   private static Regex IlIIlllIllIIlIlllIlIIlIIlIIIlllIIIllIlIllllllIlllIIIIIIlIlIIIIllIIlllIIlIlIIIIlllllII;
   @NotNull
   private static Regex llIllIllIllllllIllIlIIIlIllIIlIlIllIllIllIIIllIIlIlIIIllllllllIllIlllllIlIIlIlIlllllI;
   @NotNull
   private static lIIllIIIlllIIIlIIIIllllllIIlllIIllllIIIllllllllIIlIIIlllIllllIlllIllIIIIIIllIIIlllIlI lIIIIIIlllIlllllIlllIllIIIlIlllIllIlIllIIIlllIlIllIlIllllllIIlIIlIlllIIIlIIIlIIlIlIIl;
   private static double lllIlIIIIIllIIIIlllIlllIIIlllIllllIIIlIIlIlIIlllIIIIIlIllIlIlIlllIlIIlllIIlIlIIlllIlI;
   private static boolean lIIlIlIlIllIlIIIlllIllllIllIIlllllIlIlIIlIIlIIlIIlllIlllIIllIIlllIIIIIlIIIIIlIlllllIl;
   private static double lIlIIIlIlIllllIlIIllIIllIIIIllllIIlIIlllIlIIIlIIlIIIlllIlIllIIlIllllIIIlIlIllIIllIlll;
   private static double IIllIlIIIIlIllllllllllIlIIllIIIIllIlIllIlllIIlIIlIIIIIlIlIIlIlIIlIllIllIIIIIllllIlIIl;
   private static double llIIlIIIlIlIlIIIllIlIlllllllllIllIlIlIIIlIlIllIllIIIllIIlllllIIllIlIIlIllllIlIllIlllI;
   @NotNull
   private static Function0<Double> IllIlllIlIIlIlIllIlllIlIlIIIIIIIllllllIIIIIllIIIlIlIllllIlllIllIllllIllllIlllllIllIIl;
   @Nullable
   private static llIlllllllllllIlIIlIIIIlllIlllIIlIlllllIllIIIllIIlllIlIIlIlIlIlIIllllllIlllIIIlIlIllI.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll IlIlIlIIIIIlIllllllIllIIIIllIlIIlIIIlllllIllIIlIIlIIIllIlIlIIllIlIIllIIllllIlIIllIlIl;
   private static boolean IIllllIllllIIIIllIIlIllIIlIllIlIlllIlIlIlIIIllIllIllIllIlIIIlllIlllIlIllllIlIIlIIllll;
   private static boolean IIllIlIlIlIIlIIIlIIIIlIlIllllIlIlIIIIlIIlIIlIIlllIllllllIlIIIlIllIllIlllIlIllIllIllIl;
   private static boolean llIIllIIllIlIIlIIllllIlIlIIllIlIIIlIIlIIIIlIIIIllIllllIIlIIlllIllIllIlIllIIlllIlIlIlI;
   @NotNull
   private static lIIllIIIlllIIIlIIIIllllllIIlllIIllllIIIllllllllIIlIIIlllIllllIlllIllIIIIIIllIIIlllIlI IllIIlllIIIlllllIlIIIllllIllIIlIIIIIlIIIIIIlIlllllllIIIlllIIllllIlIlIlIIlIlIIlllIllll;
   private static boolean lllllIllllIlIIIIIIlllIIllllllIlIlIIlIIllIIlllllIIlIIIIIIlllllIIllllllllIIIlllIlllllll;
   private static int llllllIIIlIlIIIllllIIIIllIIlIlIlIIIlIIlIlIIIlllIlIllIlllIIllIlIIIIIllIlIlIlIlllllllIl;
   @NotNull
   private static lIIllIIIlllIIIlIIIIllllllIIlllIIllllIIIllllllllIIlIIIlllIllllIlllIllIIIIIIllIIIlllIlI lIIIIIllIllIllIllllIIlllIlIlllIIIlIllIlIlIIIIIIIIlIIllllIIIIIIIllIlIlIIIlIlIllIllIlll;
   @NotNull
   private static lIIllIIIlllIIIlIIIIllllllIIlllIIllllIIIllllllllIIlIIIlllIllllIlllIllIIIIIIllIIIlllIlI IIllIllIlllIlllIIllIlIIlllIlIIlIIIIIIIlIllIlIlIlIIIlIIIlllIIIIlIllIlIlIlllIIIllIllIll;
   @NotNull
   private static lIIllIIIlllIIIlIIIIllllllIIlllIIllllIIIllllllllIIlIIIlllIllllIlllIllIIIIIIllIIIlllIlI IIlllllIlIIlIllIllllIlIIlIIIlllllIIllIlIlIlIIIIlllIIlllIllIllIIIIIllllIIIIllllIIlIlII;
   private static long IIlllllIlIlIIIIIlIIlllllIIIIllIlIIIIllIIllIIIIllIIIIIIIIlllIllIllIlIllIIlllIlllIlIlll;
   private static long llIlIIlIlIIllIlIIIlIIlIlIIIlIlIIIIIIIIIllllIlIllIIlIIlIllIIIIIIlIlIllIIIllIlllllIlllI;
   private static long lIllIIllIlllIlIlllIllIlIlIIIllllllllllIlllIllIlIIlIIlllIlIIlllIlIIIlllIIllIIllIllIlII;
   private static long IIIlIIIIIlIllIIllIlIIllIIllIlllIllIIIllIlIlIlIIIIIllIIIIlIlllIIIIIllIIlIIlIllIllIIIll;
   private static long IIIlllIIIIlIIllIlIIIllIIIllllllIIIIIIlIIIlllllIIIlllllIIIIIlIIlIIlIIIIIIIIlIlllIIlIlI;
   @Nullable
   private static me.octo.client.utils.player.IlIllIIllIIIlllIlIIlIlIIIIIIlIIlIIlllIIIlIllIllllIlIIlIIlllIIIllIllIllIIlIIIlllllIllI.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll lIIlllIlIIlIIIllIllllllIIIIIIllIIllIIIIIllIllIllllllIIlIIlIIIlllIIIIIlIIllIlIIIIIIIlI;
   @Nullable
   private static me.octo.client.utils.player.IlIllIIllIIIlllIlIIlIlIIIIIIlIIlIIlllIIIlIllIllllIlIIlIIlllIIIllIllIllIIlIIIlllllIllI.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll lIlllllIIIIlllllIlIIIIIIIllllIlIllIllIIlIIIIIIIIIlIlIIIlIIlIlIIIlIlllIllIIllIllIllllI;
   @Nullable
   private static me.octo.client.utils.player.IlIllIIllIIIlllIlIIlIlIIIIIIlIIlIIlllIIIlIllIllllIlIIlIIlllIIIllIllIllIIlIIIlllllIllI.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll IlllllIllIlIIlIllllIlIlIIlIIllIlIIlIIllIlllllllllIlIIlIIlIlIlIIIllIlIllllIIIlIIlllIIl;
   @Nullable
   private static me.octo.client.utils.player.IlIllIIllIIIlllIlIIlIlIIIIIIlIIlIIlllIIIlIllIllllIlIIlIIlllIIIllIllIllIIlIIIlllllIllI.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll IlllIIllIlIllIIllIIIIlIlIllIlIIlllIIIIlIIIIIIIIIIlIlIIlllIllIlIlIlIllIIllIIlIIlIllllI;
   @Nullable
   private static me.octo.client.utils.player.IlIllIIllIIIlllIlIIlIlIIIIIIlIIlIIlllIIIlIllIllllIlIIlIIlllIIIllIllIllIIlIIIlllllIllI.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll IIllIlIlIIIIIIIIIlIlIlIIllllIIlllIlllIlIIIlIllIIIIIlllIIIlllIIIIllIlIlllIlIIllIIIlIlI;
   @Nullable
   private static me.octo.client.utils.player.IlIllIIllIIIlllIlIIlIlIIIIIIlIIlIIlllIIIlIllIllllIlIIlIIlllIIIllIllIllIIlIIIlllllIllI.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll IIIllIllIllllIIlIIIIIIIlIlIIllIIlIlIIlIIlIllIllIIIlIIllIIlllIlIlllIlllIlIlIlIllIIIIII;
   @Nullable
   private static me.octo.client.utils.player.IlIllIIllIIIlllIlIIlIlIIIIIIlIIlIIlllIIIlIllIllllIlIIlIIlllIIIllIllIllIIlIIIlllllIllI.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll IIllllIllIlIIIIIllIIllIlllIIlIIIIlIllIIlllllIIlllIIIllIlllIIlIlIIlIIlIIIlIIlllIlIIIII;
   @Nullable
   private static me.octo.client.utils.player.IlIllIIllIIIlllIlIIlIlIIIIIIlIIlIIlllIIIlIllIllllIlIIlIIlllIIIllIllIllIIlIIIlllllIllI.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll lIIIIlllllIlIllIllllllllllllIIllIllIIlllllIlIIIlIlIIIIIIlIIllIIIIIlIIIllIIIIlIIlIIlII;
   @NotNull
   private static Set<String> lIllllIlllIIllIllllllIIIIIIIIIIllIIlllIIIlllIIlIIIIllIIllIIllIIllIIIIlllIIIlIlllIlIlI;
   @NotNull
   private static Set<String> lIlIllIlIlIIlIllIlllllIlIllIlIIllIlIIIIlllIIIIlIIIIIlllIIIlIIIIlIIIIllllllIIIIllIIllI;
   @NotNull
   private static Set<String> IIlIllIIlllllIlIlllllllIllllIIlIIIllIIllIIllIlIIIllllIIIlllIllIIIIlIlIIIllIllllIlIlll;
   @NotNull
   private static Set<KClass<? extends Object>> llllIIlIIIIlIIllIIIIIllIlIlIllIlIllllIlllIIlIllIIlIIIIllllllIllllIIllIIlIIlIlllIlllll;
   @NotNull
   private static List<String> llIlIIllIIllIIlIIlIlIlIIlIlllIlIlIIIIllIlllIlIllIIlIIIIIIIlIIllllIIIIlIIllIlIIIIIllll;
   private static String[] c;
   private static String[] d;

   private lIIllIlIIllIIIlIIlIIlIIllIIllIIIllIIIlIlIIlIlIlIlIlIllIllIlIIlIIIllIlIIIlIIlIIlIIIlII() {
   }

   @Nullable
   public final llIlllllllllllIlIIlIIIIlllIlllIIlIlllllIllIIIllIIlllIlIIlIlIlIlIIllllllIlllIIIlIlIllI.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll g() {
      return IlIlIlIIIIIlIllllllIllIIIIllIlIIlIIIlllllIllIIlIIlIIIllIlIlIIllIlIIllIIllllIlIIllIlIl;
   }

   public final void a(
      @Nullable llIlllllllllllIlIIlIIIIlllIlllIIlIlllllIllIIIllIIlllIlIIlIlIlIlIIllllllIlllIIIlIlIllI.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll var1
   ) {
      IlIlIlIIIIIlIllllllIllIIIIllIlIIlIIIlllllIllIIlIIlIIIllIlIlIIllIlIIllIIllllIlIIllIlIl = var1;
   }

   public final boolean h() {
      return IIllllIllllIIIIllIIlIllIIlIllIlIlllIlIlIlIIIllIllIllIllIlIIIlllIlllIlIllllIlIIlIIllll;
   }

   public static final void a(boolean var1) {
      IIllllIllllIIIIllIIlIllIIlIllIlIlllIlIlIlIIIllIllIllIllIlIIIlllIlllIlIllllIlIIlIIllll = var1;
   }

   public final boolean i() {
      return IIllIlIlIlIIlIIIlIIIIlIlIllllIlIlIIIIlIIlIIlIIlllIllllllIlIIIlIllIllIlllIlIllIllIllIl;
   }

   public final void b(boolean var1) {
      IIllIlIlIlIIlIIIlIIIIlIlIllllIlIlIIIIlIIlIIlIIlllIllllllIlIIIlIllIllIlllIlIllIllIllIl = var1;
   }

   public final boolean j() {
      return llIIllIIllIlIIlIIllllIlIlIIllIlIIIlIIlIIIIlIIIIllIllllIIlIIlllIllIllIlIllIIlllIlIlIlI;
   }

   public final void c(boolean var1) {
      llIIllIIllIlIIlIIllllIlIlIIllIlIIIlIIlIIIIlIIIIllIllllIIlIIlllIllIllIlIllIIlllIlIlIlI = var1;
   }

   @NotNull
   public final lIIllIIIlllIIIlIIIIllllllIIlllIIllllIIIllllllllIIlIIIlllIllllIlllIllIIIIIIllIIIlllIlI k() {
      return IllIIlllIIIlllllIlIIIllllIllIIlIIIIIlIIIIIIlIlllllllIIIlllIIllllIlIlIlIIlIlIIlllIllll;
   }

   public static final void a(@NotNull lIIllIIIlllIIIlIIIIllllllIIlllIIllllIIIllllllllIIlIIIlllIllllIlllIllIIIIIIllIIIlllIlI var1) {
      short var10001 = 31573;
      short var10002 = 362;
      Intrinsics.checkNotNullParameter(var1, "<set-?>");
      IllIIlllIIIlllllIlIIIllllIllIIlIIIIIlIIIIIIlIlllllllIIIlllIIllllIlIlIlIIlIlIIlllIllll = var1;
   }

   public final boolean l() {
      return lllllIllllIlIIIIIIlllIIllllllIlIlIIlIIllIIlllllIIlIIIIIIlllllIIllllllllIIIlllIlllllll;
   }

   public final void d(boolean var1) {
      lllllIllllIlIIIIIIlllIIllllllIlIlIIlIIllIIlllllIIlIIIIIIlllllIIllllllllIIIlllIlllllll = var1;
   }

   public final boolean m() {
      if (!IIllIlIlIlIIlIIIlIIIIlIlIllllIlIlIIIIlIIlIIlIIlllIllllllIlIIIlIllIllIlllIlIllIllIllIl) {
         return false;
      }
      var var1 = IlIlIlIIIIIlIllllllIllIIIIllIlIIlIIIlllllIllIIlIIlIIIllIlIlIIllIlIIllIIllllIlIIllIlIl;
      return (var1 == null ? null : var1.f()) == lIIllIlIIllIIIlIIlIIlIIllIIllIIIllIIIlIlIIlIlIlIlIlIllIllIlIIlIIIllIlIIIlIIlIIlIIIlII.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl;
   }

   @NotNull
   public final lIIllIIIlllIIIlIIIIllllllIIlllIIllllIIIllllllllIIlIIIlllIllllIlllIllIIIIIIllIIIlllIlI n() {
      return IIllIllIlllIlllIIllIlIIlllIlIIlIIIIIIIlIllIlIlIlIIIlIIIlllIIIIlIllIlIlIlllIIIllIllIll;
   }

   @Nullable
   public final me.octo.client.utils.player.IlIllIIllIIIlllIlIIlIlIIIIIIlIIlIIlllIIIlIllIllllIlIIlIIlllIIIllIllIllIIlIIIlllllIllI.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll o() {
      return lIIlllIlIIlIIIllIllllllIIIIIIllIIllIIIIIllIllIllllllIIlIIlIIIlllIIIIIlIIllIlIIIIIIIlI;
   }

   public final void a(
      @Nullable me.octo.client.utils.player.IlIllIIllIIIlllIlIIlIlIIIIIIlIIlIIlllIIIlIllIllllIlIIlIIlllIIIllIllIllIIlIIIlllllIllI.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll var1
   ) {
      lIIlllIlIIlIIIllIllllllIIIIIIllIIllIIIIIllIllIllllllIIlIIlIIIlllIIIIIlIIllIlIIIIIIIlI = var1;
   }

   @Nullable
   public final me.octo.client.utils.player.IlIllIIllIIIlllIlIIlIlIIIIIIlIIlIIlllIIIlIllIllllIlIIlIIlllIIIllIllIllIIlIIIlllllIllI.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll p() {
      return lIlllllIIIIlllllIlIIIIIIIllllIlIllIllIIlIIIIIIIIIlIlIIIlIIlIlIIIlIlllIllIIllIllIllllI;
   }

   public final void b(
      @Nullable me.octo.client.utils.player.IlIllIIllIIIlllIlIIlIlIIIIIIlIIlIIlllIIIlIllIllllIlIIlIIlllIIIllIllIllIIlIIIlllllIllI.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll var1
   ) {
      lIlllllIIIIlllllIlIIIIIIIllllIlIllIllIIlIIIIIIIIIlIlIIIlIIlIlIIIlIlllIllIIllIllIllllI = var1;
   }

   @Nullable
   public final me.octo.client.utils.player.IlIllIIllIIIlllIlIIlIlIIIIIIlIIlIIlllIIIlIllIllllIlIIlIIlllIIIllIllIllIIlIIIlllllIllI.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll q() {
      return IlllllIllIlIIlIllllIlIlIIlIIllIlIIlIIllIlllllllllIlIIlIIlIlIlIIIllIlIllllIIIlIIlllIIl;
   }

   public final void c(
      @Nullable me.octo.client.utils.player.IlIllIIllIIIlllIlIIlIlIIIIIIlIIlIIlllIIIlIllIllllIlIIlIIlllIIIllIllIllIIlIIIlllllIllI.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll var1
   ) {
      IlllllIllIlIIlIllllIlIlIIlIIllIlIIlIIllIlllllllllIlIIlIIlIlIlIIIllIlIllllIIIlIIlllIIl = var1;
   }

   @Nullable
   public final me.octo.client.utils.player.IlIllIIllIIIlllIlIIlIlIIIIIIlIIlIIlllIIIlIllIllllIlIIlIIlllIIIllIllIllIIlIIIlllllIllI.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll r() {
      return IlllIIllIlIllIIllIIIIlIlIllIlIIlllIIIIlIIIIIIIIIIlIlIIlllIllIlIlIlIllIIllIIlIIlIllllI;
   }

   public final void d(
      @Nullable me.octo.client.utils.player.IlIllIIllIIIlllIlIIlIlIIIIIIlIIlIIlllIIIlIllIllllIlIIlIIlllIIIllIllIllIIlIIIlllllIllI.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll var1
   ) {
      IlllIIllIlIllIIllIIIIlIlIllIlIIlllIIIIlIIIIIIIIIIlIlIIlllIllIlIlIlIllIIllIIlIIlIllllI = var1;
   }

   @Nullable
   public final me.octo.client.utils.player.IlIllIIllIIIlllIlIIlIlIIIIIIlIIlIIlllIIIlIllIllllIlIIlIIlllIIIllIllIllIIlIIIlllllIllI.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll s() {
      return IIllIlIlIIIIIIIIIlIlIlIIllllIIlllIlllIlIIIlIllIIIIIlllIIIlllIIIIllIlIlllIlIIllIIIlIlI;
   }

   public final void e(
      @Nullable me.octo.client.utils.player.IlIllIIllIIIlllIlIIlIlIIIIIIlIIlIIlllIIIlIllIllllIlIIlIIlllIIIllIllIllIIlIIIlllllIllI.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll var1
   ) {
      IIllIlIlIIIIIIIIIlIlIlIIllllIIlllIlllIlIIIlIllIIIIIlllIIIlllIIIIllIlIlllIlIIllIIIlIlI = var1;
   }

   @Nullable
   public final me.octo.client.utils.player.IlIllIIllIIIlllIlIIlIlIIIIIIlIIlIIlllIIIlIllIllllIlIIlIIlllIIIllIllIllIIlIIIlllllIllI.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll t() {
      var cached = IIIllIllIllllIIlIIIIIIIlIlIIllIIlIlIIlIIlIllIllIIIlIIllIIlllIlIlllIlllIlIlIlIllIIIIII;
      if (cached != null) {
         return cached;
      }
      PolinexRoyalPigeonRecovery.ensureRoyalPigeonHotbar();
      this.D();
      return IIIllIllIllllIIlIIIIIIIlIlIIllIIlIlIIlIIlIllIllIIIlIIllIIlllIlIlllIlllIlIlIlIllIIIIII;
   }

   public final void f(
      @Nullable me.octo.client.utils.player.IlIllIIllIIIlllIlIIlIlIIIIIIlIIlIIlllIIIlIllIllllIlIIlIIlllIIIllIllIllIIlIIIlllllIllI.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll var1
   ) {
      IIIllIllIllllIIlIIIIIIIlIlIIllIIlIlIIlIIlIllIllIIIlIIllIIlllIlIlllIlllIlIlIlIllIIIIII = var1;
   }

   @Nullable
   public final me.octo.client.utils.player.IlIllIIllIIIlllIlIIlIlIIIIIIlIIlIIlllIIIlIllIllllIlIIlIIlllIIIllIllIllIIlIIIlllllIllI.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll u() {
      return IIllllIllIlIIIIIllIIllIlllIIlIIIIlIllIIlllllIIlllIIIllIlllIIlIlIIlIIlIIIlIIlllIlIIIII;
   }

   public final void g(
      @Nullable me.octo.client.utils.player.IlIllIIllIIIlllIlIIlIlIIIIIIlIIlIIlllIIIlIllIllllIlIIlIIlllIIIllIllIllIIlIIIlllllIllI.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll var1
   ) {
      IIllllIllIlIIIIIllIIllIlllIIlIIIIlIllIIlllllIIlllIIIllIlllIIlIlIIlIIlIIIlIIlllIlIIIII = var1;
   }

   @Nullable
   public final me.octo.client.utils.player.IlIllIIllIIIlllIlIIlIlIIIIIIlIIlIIlllIIIlIllIllllIlIIlIIlllIIIllIllIllIIlIIIlllllIllI.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll v() {
      return lIIIIlllllIlIllIllllllllllllIIllIllIIlllllIlIIIlIlIIIIIIlIIllIIIIIlIIIllIIIIlIIlIIlII;
   }

   public final void h(
      @Nullable me.octo.client.utils.player.IlIllIIllIIIlllIlIIlIlIIIIIIlIIlIIlllIIIlIllIllllIlIIlIIlllIIIllIllIllIIlIIIlllllIllI.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll var1
   ) {
      lIIIIlllllIlIllIllllllllllllIIllIllIIlllllIlIIIlIlIIIIIIlIIllIIIIIlIIIllIIIIlIIlIIlII = var1;
   }

   @SubscribeEvent
   public final void a(@NotNull me.octo.client.events.impl.llIlIIIIlIlllIIllllIIllIllIIIlIIIIIIIlIIIllIIllIllllllllllIllIIIllIlIlIlIlIIlIIIllIII param1) {
      int[] guard = IIlIIIIlIIIIlllllIlIIlIIllIIlIIllllIlllIlIIlIIlIllIIIIlIlIllIlIIlIlIlIIlIIIIlllIIlIIl.c();
      Intrinsics.checkNotNullParameter(param1, "event");
      LocalPlayer player = this.a().player;
      ClientLevel level = this.a().level;
      if (player == null || level == null) {
         return;
      }

      boolean elapsed = lIIIIIIlllIlllllIlllIllIIIlIlllIllIlIllIIIlllIlIllIlIllllllIIlIIlIlllIIIlIIIlIIlIlIIl.a((Number)Integer.valueOf(1000));
      if (guard != null) {
         if (elapsed) {
            if (IIlllllIlIIlIllIllllIlIIlIIIlllllIIllIlIlIlIIIIlllIIlllIllIllIIIIIllllIIIIllllIIlIlII.a((Number)Integer.valueOf(1500))) {
               double reduction;
               try {
                  Collection<String> values = lIIllIIIlIlIIIlIIIIIlIlIIlIIIIIIIIlIIllIIIIlIlllIIllIIllIIlllllllIIllIllIlllllIlIlIII.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.g().values();
                  Intrinsics.checkNotNullExpressionValue(values, "<get-values>(...)");
                  String bal = null;
                  for (String text : (Iterable<String>)values) {
                     Intrinsics.checkNotNull(text);
                     if (StringsKt.contains(text, "§6Bal", false) && StringsKt.contains(text, "Lvl", false)) {
                        bal = text;
                        break;
                     }
                  }
                  if (bal == null) {
                     reduction = 0.0;
                  } else {
                     MatchResult match = IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll.find(bal, 0);
                     List<String> groups = match == null ? null : match.getGroupValues();
                     String number = groups == null ? null : groups.get(1);
                     reduction = (number == null ? 0 : Integer.parseInt(number)) * 0.001;
                  }
               } catch (ConcurrentModificationException ignored) {
                  reduction = 0.0;
               }
               lllIlIIIIIllIIIIlllIlllIIIlllIllllIIIlIIlIlIIlllIIIIIlIllIlIlIlllIlIIlllIIlIlIIlllIlI = reduction;
            }
            boolean snail;
            try {
               Collection<String> values = lIIllIIIlIlIIIlIIIIIlIlIIlIIIIIIIIlIIllIIIIlIlllIIllIIllIIlllllllIIllIllIlllllIlIlIII.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.g().values();
               Intrinsics.checkNotNullExpressionValue(values, "<get-values>(...)");
               snail = false;
               if (!values.isEmpty()) {
                  for (String text : (Iterable<String>)values) {
                     Intrinsics.checkNotNull(text);
                     if (StringsKt.contains(text, "] Snail", false)) {
                        snail = true;
                        break;
                     }
                  }
               }
            } catch (ConcurrentModificationException ignored) {
               snail = false;
            }
            lIIlIlIlIllIlIIIlllIllllIllIIlllllIlIlIIlIIlIIlIIlllIlllIIllIIlllIIIIIlIIIIIlIlllllIl = snail;
            lIIIIIIlllIlllllIlllIllIIIlIlllIllIlIllIIIlllIlIllIlIllllllIIlIIlIlllIIIlIIIlIIlIlIIl.f();
         }
         elapsed = IIlllllIlIIlIllIllllIlIIlIIIlllllIIllIlIlIlIIIIlllIIlllIllIllIIIIIllllIIIIllllIIlIlII.a((Number)Integer.valueOf(1500));
      }
      if (!elapsed) {
         double fuel = this.z();
         lIlIIIlIlIllllIlIIllIIllIIIIllllIIlIIlllIlIIIlIIlIIIlllIlIllIIlIllllIIIlIlIllIIllIlll = guard == null || lllIlIIIIIllIIIIlllIlllIIIlllIllllIIIlIIlIlIIlllIIIIIlIllIlIlIlllIlIIlllIIlIlIIlllIlI > lIlIIIlIlIllllIlIIllIIllIIIIllllIIlIIlllIlIIIlIIlIIIlllIlIllIIlIllllIIIlIlIllIIllIlll ? lllIlIIIIIllIIIIlllIlllIIIlllIllllIIIlIIlIlIIlllIIIIIlIllIlIlIlllIlIIlllIIlIlIIlllIlI : lIlIIIlIlIllllIlIIllIIllIIIIllllIIlIIlllIlIIIlIIlIIIlllIlIllIIlIllllIIIlIlIllIIllIlll;
         IIllIlIIIIlIllllllllllIlIIllIIIIllIlIllIlllIIlIIlIIIIIlIlIIlIlIIlIllIllIIIIIllllIlIIl = guard == null || fuel > IIllIlIIIIlIllllllllllIlIIllIIIIllIlIllIlllIIlIIlIIIIIlIlIIlIlIIlIllIllIIIIIllllIlIIl ? fuel : IIllIlIIIIlIllllllllllIlIIllIIIIllIlIllIlllIIlIIlIIIIIlIlIIlIlIIlIllIllIIIIIllllIlIIl;
      }
      var pickaxe = IlIlIlIIIIIlIllllllIllIIIIllIlIIlIIIlllllIllIIlIIlIIIllIlIlIIllIlIIllIIllllIlIIllIlIl;
      if (pickaxe == null || pickaxe.f() == IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.IlIIlllIllIIlIlllIlIIlIIlIIIlllIIIllIlIllllllIlllIIIIIIlIlIIIIllIIlllIIlIlIIIIlllllII) {
         return;
      }
      if (guard == null) {
         IIllIlIlIlIIlIIIlIIIIlIlIllllIlIlIIIIlIIlIIlIIlllIllllllIlIIIlIllIllIlllIlIllIllIllIl = llIIllIIllIlIIlIIllllIlIlIIllIlIIIlIIlIIIIlIIIIllIllllIIlIIlllIllIllIlIllIIlllIlIlIlI;
         return;
      }
      if (llIIllIIllIlIIlIIllllIlIlIIllIlIIIlIIlIIIIlIIIIllIllllIIlIIlllIllIllIlIllIIlllIlIlIlI && IllIIlllIIIlllllIlIIIllllIllIIlIIIIIlIIIIIIlIlllllllIIIlllIIllllIlIlIlIIlIlIIlllIllll.a((Number)Long.valueOf(3000L))) {
         llIIllIIllIlIIlIIllllIlIlIIllIlIIIlIIlIIIIlIIIIllIllllIIlIIlllIllIllIlIllIIlllIlIlIlI = false;
      }
      if (!llIIllIIllIlIIlIIllllIlIlIIllIlIIIlIIlIIIIlIIIIllIllllIIlIIlllIllIllIlIllIIlllIlIlIlI && !IIllllIllllIIIIllIIlIllIIlIllIlIlllIlIlIlIIIllIllIllIllIlIIIlllIlllIlIllllIlIIlIIllll) {
         IIllllIllllIIIIllIIlIllIIlIllIlIlllIlIlIlIIIllIllIllIllIlIIIlllIlllIlIllllIlIIlIIllll = lIIIIIllIllIllIllllIIlllIlIlllIIIlIllIlIlIIIIIIIIlIIllllIIIIIIIllIlIlIIIlIlIllIllIlll.a((Number)Long.valueOf((long)this.C() * 1000L + 5000L));
      }
      if (IIllIlIlIlIIlIIIlIIIIlIlIllllIlIlIIIIlIIlIIlIIlllIllllllIlIIIlIllIllIlllIlIllIllIllIl && IIllIllIlllIlllIIllIlIIlllIlIIlIIIIIIIlIllIlIlIlIIIlIIIlllIIIIlIllIlIlIlllIIIllIllIll.a((Number)Long.valueOf((long)this.B() * 1000L + 10000L))) {
         IIllIlIlIlIIlIIIlIIIIlIlIllllIlIlIIIIlIIlIIlIIlllIllllllIlIIIlIllIllIlllIlIllIllIllIl = false;
      }
   }

   @SubscribeEvent
   public final void a(@NotNull me.octo.client.events.impl.IlIIIlIlIIlIlllIlIIlIIllIllIlllllIIIlIllllIlIIIlIlIlllllIIIIIllIlllIlIlllllIlllIlIIll param1) {
      int[] guard = IIlIIIIlIIIIlllllIlIIlIIllIIlIIllllIlllIlIIlIIlIllIIIIlIlIllIlIIlIlIlIIlIIIIlllIIlIIl.c();
      Intrinsics.checkNotNullParameter(param1, "event");
      net.minecraft.network.protocol.Packet packet = param1.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI;
      if (guard == null) {
         if (packet instanceof ClientboundSystemChatPacket) {
            return;
         }
      } else if (!(packet instanceof ClientboundSystemChatPacket) || ((ClientboundSystemChatPacket)packet).overlay()) {
         return;
      }

      IIllIIIlIllllIlIlIIIlIIIlIIIlIIllIIllIIlIllIIIIlIlIIllIIllIIllllIlIIllIIIIIIllIllIlll formatter = IIllIIIlIllllIlIlIIIlIIIlIIIlIIllIIllIIlIllIIIIlIlIIllIIllIIllllIlIIllIIIIIIllIllIlll.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI;
      String first = ((ClientboundSystemChatPacket)packet).content().getString();
      Intrinsics.checkNotNullExpressionValue(first, "getString(...)");
      String message = StringsKt.trim((CharSequence)formatter.a(first)).toString();
      String raw = ((ClientboundSystemChatPacket)packet).content().getString();
      Intrinsics.checkNotNullExpressionValue(raw, "getString(...)");
      if (StringsKt.startsWith(message, "Autopet", false)
         && new Regex("§6Bal").containsMatchIn(raw)
         && !IIlllllIlIIlIllIllllIlIIlIIIlllllIIllIlIlIlIIIIlllIIlllIllIllIIIIIllllIIIIllllIIlIlII.a((Number)Integer.valueOf(1000))) {
         MatchResult match = IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll.find(message, 0);
         List<String> groups = match == null ? null : match.getGroupValues();
         String level = groups == null ? null : groups.get(1);
         lllIlIIIIIllIIIIlllIlllIIIlllIllllIIIlIIlIlIIlllIIIIIlIllIlIlIlllIlIIlllIIlIlIIlllIlI = level == null ? 0.0 : Double.parseDouble(level) * 0.001;
      }
      this.a(message);
   }

   private final void a(String param1) {
      int[] guard = IIlIIIIlIIIIlllllIlIIlIIllIIlIIllllIlllIlIIlIIlIllIIIIlIlIllIlIIlIlIlIIlIIIIlllIIlIIl.c();
      boolean cooldown = StringsKt.startsWith(param1, "Your Pickaxe ability is on cooldown", false);
      if (guard != null) {
         if (cooldown) {
            lllllIllllIlIIIIIIlllIIllllllIlIlIIlIIllIIlllllIIlIIIIIIlllllIIllllllllIIIlllIlllllll = true;
            return;
         }
         if (StringsKt.startsWith(param1, "This ability is on cooldown for", false)) {
            IIllIlIlIlIIlIIIlIIIIlIlIllllIlIlIIIIlIIlIIlIIlllIllllllIlIIIlIllIllIlllIlIllIllIllIl = false;
            return;
         }
         if (lIllllIlllIIllIllllllIIIIIIIIIIllIIlllIIIlllIIlIIIIllIIllIIllIIllIIIIlllIIIlIlllIlIlI.contains(param1)) {
            IIllIlIlIlIIlIIIlIIIIlIlIllllIlIlIIIIlIIlIIlIIlllIllllllIlIIIlIllIllIlllIlIllIllIllIl = false;
            return;
         }
         if (lIlIllIlIlIIlIllIlllllIlIllIlIIllIlIIIIlllIIIIlIIIIIlllIIIlIIIIlIIIIllllllIIIIllIIllI.contains(param1)) {
            IIllllIllllIIIIllIIlIllIIlIllIlIlllIlIlIlIIIllIllIllIllIlIIIlllIlllIlIllllIlIIlIIllll = true;
            return;
         }
         if (!IIlIllIIlllllIlIlllllllIllllIIlIIIllIIllIIllIlIIIllllIIIlllIllIIIIlIlIIIllIllllIlIlll.contains(param1)) {
            return;
         }
         IIllIlIlIlIIlIIIlIIIIlIlIllllIlIlIIIIlIIlIIlIIlllIllllllIlIIIlIllIllIlllIlIllIllIllIl = true;
         cooldown = true;
      }
      lllllIllllIlIIIIIIlllIIllllllIlIlIIlIIllIIlllllIIlIIIIIIlllllIIllllllllIIIlllIlllllll = cooldown;
      lIIIIIllIllIllIllllIIlllIlIlllIIIlIllIlIlIIIIIIIIlIIllllIIIIIIIllIlIlIIIlIlIllIllIlll.f();
      IIllIllIlllIlllIIllIlIIlllIlIIlIIIIIIIlIllIlIlIlIIIlIIIlllIIIIlIllIlIlIlllIIIllIllIll.f();
   }

   public final void w() {
      lIlIIIlIlIllllIlIIllIIllIIIIllllIIlIIlllIlIIIlIIlIIIlllIlIllIIlIllllIIIlIlIllIIllIlll = 0.0;
      IIllIlIIIIlIllllllllllIlIIllIIIIllIlIllIlllIIlIIlIIIIIlIlIIlIlIIlIllIllIIIIIllllIlIIl = 0.0;
      IIlllllIlIIlIllIllllIlIIlIIIlllllIIllIlIlIlIIIIlllIIlllIllIllIIIIIllllIIIIllllIIlIlII.f();
      IIllllIllllIIIIllIIlIllIIlIllIlIlllIlIlIlIIIllIllIllIllIlIIIlllIlllIlIllllIlIIlIIllll = false;
      llIIllIIllIlIIlIIllllIlIlIIllIlIIIlIIlIIIIlIIIIllIllllIIlIIlllIllIllIlIllIIlllIlIlIlI = true;
      lllllIllllIlIIIIIIlllIIllllllIlIlIIlIIllIIlllllIIlIIIIIIlllllIIllllllllIIIlllIlllllll = false;
      IllIIlllIIIlllllIlIIIllllIllIIlIIIIIlIIIIIIlIlllllllIIIlllIIllllIlIlIlIIlIlIIlllIllll.f();
   }

   public final void x() {
      lIIIIIllIllIllIllllIIlllIlIlllIIIlIllIlIlIIIIIIIIlIIllllIIIIIIIllIlIlIIIlIlIllIllIlll.f();
      IIllIllIlllIlllIIllIlIIlllIlIIlIIIIIIIlIllIlIlIlIIIlIIIlllIIIIlIllIlIlIlllIIIllIllIll.f();
      llIIllIIllIlIIlIIllllIlIlIIllIlIIIlIIlIIIIlIIIIllIllllIIlIIlllIllIllIlIllIIlllIlIlIlI = false;
   }

   public final boolean e(boolean param1) {
      int[] guard = IIlIIIIlIIIIlllllIlIIlIIllIIlIIllllIlllIlIIlIIlIllIIIIlIlIllIlIIlIlIlIIlIIIIlllIIlIIl.c();
      boolean active = IIllIlIlIlIIlIIIlIIIIlIlIllllIlIlIIIIlIIlIIlIIlllIllllllIlIIIlIllIllIlllIlIllIllIllIl;
      if (guard == null) {
         return active;
      }
      if (active || llIIllIIllIlIIlIIllllIlIlIIllIlIIIlIIlIIIIlIIIIllIllllIIlIIlllIllIllIlIllIIlllIlIlIlI) {
         return false;
      }
      if (!IllIIlllIIIlllllIlIIIllllIllIIlIIIIIlIIIIIIlIlllllllIIIlllIIllllIlIlIlIIlIlIIlllIllll.a((Number)Long.valueOf(1000L)) || !me.octo.client.utils.player.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.g()) {
         return false;
      }
      return IIllllIllllIIIIllIIlIllIIlIllIlIlllIlIlIlIIIllIllIllIllIlIIIlllIlllIlIllllIlIIlIIllll || param1 && !lllllIllllIlIIIIIIlllIIllllllIlIlIIlIIllIIlllllIIlIIIIIIlllllIIllllllllIIIlllIlllllll && IllIIlllIIIlllllIlIIIllllIllIIlIIIIIlIIIIIIlIlllllllIIIlllIIllllIlIlIlIIlIlIIlllIllll.a((Number)Long.valueOf(1500L));
   }

   public final void y() {
      int[] guard = IIlIIIIlIIIIlllllIlIIlIIllIIlIIllllIlllIlIIlIIlIllIIIIlIlIllIlIIlIlIlIIlIIIIlllIIlIIl.c();
      if (guard == null) {
         return;
      }
      var player = this.a().player;
      if (player == null) {
         return;
      }
      llllllIIIlIlIIIllllIIIIllIIlIlIlIIIlIIlIlIIIlllIlIllIlllIIllIlIIIIIllIlIlIlIlllllllIl = 1;
      if (IlllllIllIlIIlIllllIlIlIIlIIllIlIIlIIllIlllllllllIlIIlIIlIlIlIIIllIlIllllIIIlIIlllIIl != null && lIIlllIlIIlIIIllIllllllIIIIIIllIIllIIIIIllIllIllllllIIlIIlIIIlllIIIIIlIIllIlIIIIIIIlI != null) {
         var main = IlllllIllIlIIlIllllIlIlIIlIIllIlIIlIIllIlllllllllIlIIlIIlIlIlIIIllIlIllllIIIlIIlllIIl;
         Integer first = main == null ? null : main.b();
         var other = lIIlllIlIIlIIIllIllllllIIIIIIllIIllIIIIIllIllIllllllIIlIIlIIIlllIIIIIlIIllIlIIIIIIIlI;
         Integer second = other == null ? null : other.b();
         if (!Intrinsics.areEqual(first, second)) {
            ++llllllIIIlIlIIIllllIIIIllIIlIlIlIIIlIIlIlIIIlllIlIllIlllIIllIlIIIIIllIlIlIlIlllllllIl;
         }
      }
      File file = new File(llIlllllllllllIlIIlIIIIlllIlllIIlIlllllIllIIIllIIlllIlIIlIlIlIlIIllllllIlllIIIlIlIllI.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.g(), player.getStringUUID() + ".json");
      if (!file.exists()) {
         return;
      }
      try {
         var json = JsonKt.Json(kotlinx.serialization.json.Json.Default, lIIllIlIIllIIIlIIlIIlIIllIIllIIIllIIIlIlIIlIlIlIlIlIllIllIlIIlIIIllIlIIIlIIlIIlIIIlII::a);
         var text = FilesKt.readText(file, kotlin.text.Charsets.UTF_8);
         json.getSerializersModule();
         var data = json.decodeFromString(llIlllllllllllIlIIlIIIIlllIlllIIlIlllllIllIIIllIIlllIlIIlIlIlIlIIllllllIlllIIIlIlIllI.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.a(), text);
         IlIlIlIIIIIlIllllllIllIIIIllIlIIlIIIlllllIllIIlIIlIIIllIlIlIIllIlIIllIIllllIlIIllIlIl = new llIlllllllllllIlIIlIIIIlllIlllIIlIlllllIllIIIllIIlllIlIIlIlIlIlIIllllllIlllIIIlIlIllI.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll(
            data.a(), data.b(), data.c(), data.d(), data.e(), lIIllIlIIllIIIlIIlIIlIIllIIllIIIllIIIlIlIIlIlIlIlIlIllIllIlIIlIIIllIlIIIlIIlIIlIIIlII.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.a(data.f()),
            data.g(), data.h(), data.i(), data.j(), data.k()
         );
      } catch (Exception ex) {
         ex.printStackTrace();
      }
      var loaded = IlIlIlIIIIIlIllllllIllIIIIllIlIIlIIIlllllIllIIlIIlIIIllIlIlIIllIlIIllIIllllIlIIllIlIl;
      if (loaded != null && loaded.h()) {
         ++llllllIIIlIlIIIllllIIIIllIIlIlIlIIIlIIlIlIIIlllIlIllIlllIIllIlIIIIIllIlIlIlIlllllllIl;
      }
   }

   private final double z() {
      int[] guard = IIlIIIIlIIIIlllllIlIIlIIllIIlIIllllIlllIlIIlIIlIllIIIIlIlIllIlIIlIlIlIIlIIIIlllIIlIIl.c();
      if (guard == null) {
         return 0.0;
      }
      ItemStack held = IllIIlIIIIlIIIlIlIlllllIIIIlllllIlIllIllIIllIIlllIllllIIIlIIIllIIlIIIIllIlIlIIIlllIll.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.L();
      if (held == null) {
         return 0.0;
      }
      IIllIIIlIllllIlIlIIIlIIIlIIIlIIllIIllIIlIllIIIIlIlIIllIIllIIllllIlIIllIIIIIIllIllIlll formatter = IIllIIIlIllllIlIlIIIlIIIlIIIlIIllIIllIIlIllIIIIlIlIIllIIllIIllllIlIIllIIIIIIllIllIlll.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI;
      String hover = held.getHoverName().getString();
      Intrinsics.checkNotNullExpressionValue(hover, "getString(...)");
      if (!StringsKt.contains(formatter.a(hover), "Drill", false)) {
         return 0.0;
      }
      Iterable<Component> lines = IlIllIIllIIIlllIlIIlIlIIIIIIlIIlIIlllIIIlIllIllllIlIIlIIlllIIIllIllIllIIlIIIlllllIllI.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.d(held);
      for (Component line : lines) {
         IIllIIIlIllllIlIlIIIlIIIlIIIlIIllIIllIIlIllIIIIlIlIIllIIllIIllllIlIIllIIIIIIllIllIlll lineFormatter = IIllIIIlIllllIlIlIIIlIIIlIIIlIIllIIllIIlIllIIIIlIlIIllIIllIIllllIlIIllIIIIIIllIllIlll.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI;
         String raw = line.getString();
         Intrinsics.checkNotNullExpressionValue(raw, "getString(...)");
         String text = lineFormatter.a(raw);
         if (StringsKt.contains(text, "Mithril-Infused Fuel Tank", false)) {
            return 0.02;
         }
         if (StringsKt.contains(text, "Titanium-Infused Fuel Tank", false)) {
            return 0.04;
         }
         if (StringsKt.contains(text, "Gemstone Fuel Tank", false)) {
            return 0.06;
         }
         if (StringsKt.contains(text, "Perfectly-Cut Fuel Tank", false)) {
            return 0.1;
         }
      }
      return 0.0;
   }

   public final double A() {
      int[] guard = IIlIIIIlIIIIlllllIlIIlIIllIIlIIllllIlllIlIIlIIlIllIIIIlIlIllIlIIlIlIlIIlIIIIlllIIlIIl.c();
      String line;
      ArrayList<String> tab = IlIlIlllIIIIIllIllIllIlIlIlIIlIIIIlllIIIllllIIllIllIIIlllIIlIlIllllIlIllIIlIIIllIlIll.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.d();
      if (guard != null && tab == null) {
         return 0.0;
      }
      String found = null;
      Iterable<String> lines = tab;
      search:
      for (String text : lines) {
         // Offset 117 repeats the formatter on this entry if the guard is null.
         while (StringsKt.contains(IIllIIIlIllllIlIlIIIlIIIlIIIlIIllIIllIIlIllIIIIlIlIIllIIllIIllllIlIIllIIIIIIllIllIlll.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.a(text), "Nearby Players", false)) {
            if (guard != null) {
               found = text;
               break search;
            }
         }
      }
      if (guard != null && found == null) {
         return 0.0;
      }
      line = found;
      if (guard == null) {
         return 0.0;
      }
      MatchResult match = lIlIIllIIIIIIIIlIllIllIllIIIlIlllIlIlIllIlIIlllIllIIIllllllIlIlIIlIIIllIIIlIIlIIIIlll.find(IIllIIIlIllllIlIlIIIlIIIlIIIlIIllIIllIIlIllIIIIlIlIIllIIllIIllllIlIIllIIIIIIllIllIlll.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.a(line), 0);
      if (match == null) {
         return 0.0;
      }
      String value = match.getValue();
      if (value == null) {
         return 0.0;
      }
      Integer number = StringsKt.toIntOrNull(value);
      if (number == null) {
         return 0.0;
      }
      return number.intValue() >= 1 ? 250.0 : 0.0;
   }

   private final int B() {
      int[] guard = IIlIIIIlIIIIlllllIlIIlIIllIIlIIllllIlllIlIIlIIlIllIIIIlIlIllIlIIlIlIlIIlIIIIlllIIlIIl.c();
      llIlllllllllllIlIIlIIIIlllIlllIIlIlllllIllIIIllIIlllIlIIlIlIlIlIIllllllIlllIIIlIlIllI.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll pickaxe = IlIlIlIIIIIlIllllllIllIIIIllIlIIlIIIlllllIllIIlIIlIIIllIlIlIIllIlIIllIIllllIlIIllIlIl;
      llIlllllllllllIlIIlIIIIlllIlllIIlIlllllIllIIIllIIlllIlIIlIlIlIlIIllllllIlllIIIlIlIllI.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll checked = null;
      if (guard != null) {
         checked = pickaxe;
         if (checked == null) {
            return 0;
         }
      }
      IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI first = (guard == null ? pickaxe : checked).f();
      IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI second = null;
      if (guard != null) {
         if (first == IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.IlIIlllIllIIlIlllIlIIlIIlIIIlllIIIllIlIllllllIlllIIIIIIlIlIIIIllIIlllIIlIlIIIIlllllII) {
            return 0;
         }
         second = pickaxe.f();
      }
      int mapped = lIIllIlIIllIIIlIIlIIlIIllIIllIIIllIIIlIlIIlIlIlIlIlIllIllIlIIlIIIllIlIIIlIIlIIlIIIlII$llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl[(guard == null ? first : second).ordinal()];
      if (guard == null) {
         return mapped == 1 ? 15 : 20;
      }
      return switch (mapped) {
         case 1 -> llllllIIIlIlIIIllllIIIIllIIlIlIlIIIlIIlIlIIIlllIlIllIlllIIllIlIIIIIllIlIlIlIlllllllIl == 1 ? 10 : llllllIIIlIlIIIllllIIIIllIIlIlIlIIIlIIlIlIIIlllIlIllIlllIIllIlIIIIIllIlIlIlIlllllllIl == 2 ? 15 : 20;
         case 2 -> llllllIIIlIlIIIllllIIIIllIIlIlIlIIIlIIlIlIIIlllIlIllIlllIIllIlIIIIIllIlIlIlIlllllllIl == 1 ? 25 : llllllIIIlIlIIIllllIIIIllIIlIlIlIIIlIIlIlIIIlllIlIllIlllIIllIlIIIIIllIlIlIlIlllllllIl == 2 ? 30 : 35;
         case 3, 4 -> llllllIIIlIlIIIllllIIIIllIIlIlIlIIIlIIlIlIIIlllIlIllIlllIIllIlIIIIIllIlIlIlIlllllllIl == 1 ? 20 : llllllIIIlIlIIIllllIIIIllIIlIlIlIIIlIIlIlIIIlllIlIllIlllIIllIlIIIIIllIlIlIlIlllllllIl == 2 ? 25 : 30;
         default -> 0;
      };
   }

   private final int C() {
      int[] guard = IIlIIIIlIIIIlllllIlIIlIIllIIlIIllllIlllIlIIlIIlIllIIIIlIlIllIlIIlIlIlIIlIIIIlllIIlIIl.c();
      llIlllllllllllIlIIlIIIIlllIlllIIlIlllllIllIIIllIIlllIlIIlIlIlIlIIllllllIlllIIIlIlIllI.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll pickaxe = IlIlIlIIIIIlIllllllIllIIIIllIlIIlIIIlllllIllIIlIIlIIIllIlIlIIllIlIIllIIllllIlIIllIlIl;
      // Offsets 24 and 56 merge the unchecked and checked paths before each dereference.
      llIlllllllllllIlIIlIIIIlllIlllIIlIlllllIllIIIllIIlllIlIIlIlIlIlIIllllllIlllIIIlIlIllI.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll checked = null;
      if (guard != null) {
         checked = pickaxe;
         if (checked == null) {
            return Integer.MAX_VALUE;
         }
      }
      IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI first = (guard == null ? pickaxe : checked).f();
      IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI second = null;
      if (guard != null) {
         if (first == IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.IlIIlllIllIIlIlllIlIIlIIlIIIlllIIIllIlIllllllIlllIIIIIIlIlIIIIllIIlllIIlIlIIIIlllllII) {
            return Integer.MAX_VALUE;
         }
         second = pickaxe.f();
      }

      int mapped = lIIllIlIIllIIIlIIlIIlIIllIIllIIIllIIIlIlIIlIlIlIlIlIllIllIlIIlIIIllIlIIIlIIlIIlIIIlII$llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl[(guard == null ? first : second).ordinal()];
      int cooldown = guard == null ? mapped : switch (mapped) {
         case 1, 2, 3, 4 -> 120;
         case 5 -> switch (llllllIIIlIlIIIllllIIIIllIIlIlIlIIIlIIlIlIIIlllIlIllIlllIIllIlIIIIIllIlIlIlIlllllllIl) {
            case 1 -> 60;
            case 2 -> 50;
            default -> 40;
         };
         case 6 -> switch (llllllIIIlIlIIIllllIIIIllIIlIlIlIIIlIIlIlIIIlllIlIllIlllIIllIlIIIIIllIlIlIlIlllllllIl) {
            case 1 -> 120;
            case 2 -> 110;
            default -> 100;
         };
         default -> Integer.MAX_VALUE;
      };
      return cooldown - (int)IlIIIllIllIIIIIIIIllIIIIIlIlIIIlIllIlllIlIlIlIIIllIlIIIlIIlIlIllIllIIlllIlllIllllIlIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.a(cooldown * lIlIIIlIlIllllIlIIllIIllIIIIllllIIlIIlllIlIIIlIIlIIIlllIlIllIIlIllllIIIlIlIllIIllIlll) - (int)IlIIIllIllIIIIIIIIllIIIIIlIlIIIlIllIlllIlIlIlIIIllIlIIIlIIlIlIllIllIIlllIlllIllllIlIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.a(cooldown * IIllIlIIIIlIllllllllllIlIIllIIIIllIlIllIlllIIlIIlIIIIIlIlIIlIlIIlIllIllIIIIIllllIlIIl);
   }

   public final double a(@NotNull BlockPos pos, double progress, boolean boosted) {
      int[] guard = IIlIIIIlIIIIlllllIlIIlIIllIIlIIllllIlllIlIIlIIlIllIIIIlIlIllIlIIlIlIlIIlIIIIlllIIlIIl.c();
      Intrinsics.checkNotNullParameter(pos, "pos");
      llIlllllllllllIlIIlIIIIlllIlllIIlIlllllIllIIIllIIlllIlIIlIlIlIlIIllllllIlllIIIlIlIllI.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll pickaxe = IlIlIlIIIIIlIllllllIllIIIIllIlIIlIIIlllllIllIIlIIlIIIllIlIlIIllIlIIllIIllllIlIIllIlIl;
      ClientLevel level = guard == null ? null : this.a().level;
      var state = level == null ? null : level.getBlockState(pos);
      LocalPlayer player = this.a().player;
      if (pickaxe == null || state == null || player == null) {
         return 0.0;
      }

      int hardness;
      if (IIlIIIIlIIIIlllllIlIIlIIllIIlIIllllIlllIlIIlIIlIllIIIIlIlIllIlIIlIlIlIIlIIIIlllIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.o(state)) {
         hardness = 600;
      } else if (IIlIIIIlIIIIlllllIlIIlIIllIIlIIllllIlllIlIIlIIlIllIIIIlIlIllIlIIlIlIlIIlIIIIlllIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.i(state)) {
         hardness = 800;
      } else if (IIlIIIIlIIIIlllllIlIIlIIllIIlIIllllIlllIlIIlIIlIllIIIIlIlIllIlIIlIlIlIIlIIIIlllIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.h(state)) {
         hardness = 1500;
      } else if (IIlIIIIlIIIIlllllIlIIlIIllIIlIIllllIlllIlIIlIIlIllIIIIlIlIllIlIIlIlIlIIlIIIIlllIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.j(state)) {
         hardness = 500;
      } else if (IIlIIIIlIIIIlllllIlIIlIIllIIlIIllllIlllIlIIlIIlIllIIIIlIlIllIlIIlIlIlIIlIIIIlllIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.k(state)) {
         hardness = 2300;
      } else if (IIlIIIIlIIIIlllllIlIIlIIllIIlIIllllIlllIlIIlIIlIllIIIIlIlIllIlIIlIlIlIIlIIIIlllIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.q(state) || IIlIIIIlIIIIlllllIlIIlIIllIIlIIllllIlllIlIIlIIlIllIIIIlIlIllIlIIlIlIlIIlIIIIlllIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.r(state)) {
         hardness = 3800;
      } else if (IIlIIIIlIIIIlllllIlIIlIIllIIlIIllllIlllIlIIlIIlIllIIIIlIlIllIlIIlIlIlIIlIIIIlllIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.s(state) || IIlIIIIlIIIIlllllIlIIlIIllIIlIIllllIlllIlIIlIIlIllIIIIlIlIllIlIIlIlIlIIlIIIIlllIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.t(state) || IIlIIIIlIIIIlllllIlIIlIIllIIlIIllllIlllIlIIlIIlIllIIIIlIlIllIlIIlIlIlIIlIIIIlllIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.u(state) || IIlIIIIlIIIIlllllIlIIlIIllIIlIIllllIlllIlIIlIIlIllIIIIlIlIllIlIIlIlIlIIlIIIIlllIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.v(state)) {
         hardness = 3000;
      } else if (IIlIIIIlIIIIlllllIlIIlIIllIIlIIllllIlllIlIIlIIlIllIIIIlIlIllIlIIlIlIlIIlIIIIlllIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.w(state)) {
         hardness = 4800;
      } else if (IIlIIIIlIIIIlllllIlIIlIIllIIlIIllllIlllIlIIlIIlIllIIIIlIlIllIlIIlIlIlIIlIIIIlllIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.x(state) || IIlIIIIlIIIIlllllIlIIlIIllIIlIIllllIlllIlIIlIIlIllIIIIlIlIllIlIIlIlIlIIlIIIIlllIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.y(state) || IIlIIIIlIIIIlllllIlIIlIIllIIlIIllllIlllIlIIlIIlIllIIIIlIlIllIlIIlIlIlIIlIIIIlllIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.z(state) || IIlIIIIlIIIIlllllIlIIlIIllIIlIIllllIlllIlIIlIIlIllIIIIlIlIllIlIIlIlIlIIlIIIIlllIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.A(state)) {
         hardness = 5200;
      } else if (IIlIIIIlIIIIlllllIlIIlIIllIIlIIllllIlllIlIIlIIlIllIIIIlIlIllIlIIlIlIlIIlIIIIlllIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.B(state)) {
         hardness = 2300;
      } else if (IIlIIIIlIIIIlllllIlIIlIIllIIlIIllllIlllIlIIlIIlIllIIIIlIlIllIlIIlIlIlIIlIIIIlllIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.n(state)) {
         hardness = 6000;
      } else if (IIlIIIIlIIIIlllllIlIIlIIllIIlIIllllIlllIlIIlIIlIllIIIIlIlIllIlIIlIlIlIIlIIIIlllIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.l(state) || IIlIIIIlIIIIlllllIlIIlIIllIIlIIllllIlllIlIIlIIlIllIIIIlIlIllIlIIlIlIlIIlIIIIlllIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.m(state)) {
         hardness = 5600;
      } else {
         hardness = 0;
      }

      double speed = pickaxe.b() + this.A();
      if (IIlIIIIlIIIIlllllIlIIlIIllIIlIIllllIlllIlIIlIIlIllIIIIlIlIllIlIIlIlIlIIlIIIIlllIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.D(state)) {
         speed += pickaxe.c() + llIIlIIIlIlIlIIIllIlIlllllllllIllIlIlIIIlIlIllIllIIIllIIlllllIIllIlIIlIllllIlIllIlllI + ((Number)IllIlllIlIIlIlIllIlllIlIlIIIIIIIllllllIIIIIllIIIlIlIllllIlllIllIllllIllllIlllllIllIIl.invoke()).doubleValue();
      } else if (IIlIIIIlIIIIlllllIlIIlIIllIIlIIllllIlllIlIIlIIlIllIIIIlIlIllIlIIlIlIlIIlIIIIlllIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.F(state)) {
         speed += pickaxe.d();
      }
      speed += IllllIIIIIlllIIllIIIIIllIlIllllIIIIllIlIlIIllIIIlllllIIIIIIIIlIIlIlIIIIIlIllIIIlIlIlI.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.A() * Math.min(200, IllllIIIIIlllIIllIIIIIllIlIllllIIIIllIlIlIIllIIIlllllIIIIIIIIlIIlIlIIIIIlIllIIIlIlIlI.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.j());
      if (IIllIlIlIlIIlIIIlIIIIlIlIllllIlIlIIIIlIIlIIlIIlllIllllllIlIIIlIllIllIlllIlIllIllIllIl && pickaxe.f() == IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl) {
         speed *= switch (llllllIIIlIlIIIllllIIIIllIIlIlIlIIIlIIlIlIIIlllIlIllIlllIIllIlIIIIIllIlIlIlIlllllllIl) {
            case 2 -> 3.5;
            case 3 -> 4.0;
            default -> 3.0;
         };
      }
      if (boosted) {
         speed *= 1.3;
      }
      if (player.isInLiquid() || !player.onGround()) {
         speed *= 0.2;
      }
      double factor = 1.0 - Math.max(IllllIIIIIlllIIllIIIIIllIlIllllIIIIllIlIlIIllIIIlllllIIIIIIIIlIIlIlIIIIIlIllIIIlIlIlI.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.g() - pickaxe.i(), 0.0) / 200.0;
      if (IIlllIllIIllIIllIlIIlIlIlIlllllllIllIllIIIIllllIlIIIIIIlIllIIlllIlIlIIIIllllIlllllIIl.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.g() == me.octo.client.IIIIIIIIlIIIIIlIlllIllllIllllIlIlllIIllIIlllIIIlIIIlllIlIlIlIIlllIIlllIIIIIlIIIlIIllI.IllIlllIlIIlIlIllIlllIlIlIIIIIIIllllllIIIIIllIIIlIlIllllIlllIllIllllIllllIlllllIllIIl) {
         speed *= factor;
      }

      double capped = Math.min(speed, hardness * 30.0 / 4.0);
      double increment = capped / 30.0;
      if (progress == -1.0) {
         int ticks;
         if (!me.octo.client.llIllIIIlIlIllllllIllllIIIIIIlIlIlIllIIIIIIlIIlIIlIllIlIlIllIlIlIlIllIIIIIllIllIllllI.lIIlIlIlIllIlIIIlllIllllIllIIlllllIlIlIIlIIlIIlIIlllIlllIIllIIlllIIIIIlIIIIIlIlllllIl.aA()) {
            ticks = 40;
         } else if (this.m()) {
            ticks = me.octo.client.IIlllIIIIIlIlIlllIlIIIIIllIlIlIlIlIlIIIIllIlIIIIIIlIllllIlIIlIlllllIIllIIllIlIllIlllI.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.d().O();
         } else {
            ticks = me.octo.client.IIlllIIIIIlIlIlllIlIIIIIllIlIlIlIlIlIIIIllIlIIIIIIlIllllIlIIlIlllllIIllIIllIlIllIlllI.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.c().O();
         }
         return hardness + increment * ticks;
      }
      return lIlIIIlIlIllllllIllllIIIIllIlllIIllIlllIlIIllIlllllllIllIIIIlIIIIIIIIllllIIIlllIlIlII.lllIlIIIIIllIIIIlllIlllIIIlllIllllIIIlIIlIlIIlllIIIIIlIllIlIlIlllIlIIlllIIlIlIIlllIlI < me.octo.client.IIlllIIIIIlIlIlllIlIIIIIllIlIlIlIlIlIIIIllIlIIIIIIlIllllIlIIlIlllllIIllIIllIlIllIlllI.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.b().O() ? progress : progress - increment;
   }

   public final int a(@NotNull BlockPos param1, int param2) {
      // decoy `aload_3; ifnull/ifnonnull` folds and the `a(Exception)` rethrow shims dropped (COMMON decoy family).
      Intrinsics.checkNotNullParameter(param1, "pos");
      int[] var3 = me.octo.client.utils.IIlIIIIlIIIIlllllIlIIlIIllIIlIIllllIlllIlIIlIIlIllIIIIlIlIllIlIIlIlIlIIlIIIIlllIIlIIl.c();
      var var4 = IlIlIlIIIIIlIllllllIllIIIIllIlIIlIIIlllllIllIIlIIlIIIllIlIlIIllIlIIllIIllllIlIIllIlIl;
      if (var3 == null) {
         return 0;
      }
      var var10000 = this.a().level;
      var var5 = var10000 == null ? null : var10000.getBlockState(param1);
      if (var4 == null || var5 == null) {
         return 0;
      }
      int var6 = 0;
      if (me.octo.client.utils.IIlIIIIlIIIIlllllIlIIlIIllIIlIIllllIlllIlIIlIIlIllIIIIlIlIllIlIIlIlIlIIlIIIIlllIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.o(var5)) {
         var6 = 600;
      } else if (me.octo.client.utils.IIlIIIIlIIIIlllllIlIIlIIllIIlIIllllIlllIlIIlIIlIllIIIIlIlIllIlIIlIlIlIIlIIIIlllIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.i(var5)) {
         var6 = 800;
      } else if (me.octo.client.utils.IIlIIIIlIIIIlllllIlIIlIIllIIlIIllllIlllIlIIlIIlIllIIIIlIlIllIlIIlIlIlIIlIIIIlllIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.h(var5)) {
         var6 = 1500;
      } else if (me.octo.client.utils.IIlIIIIlIIIIlllllIlIIlIIllIIlIIllllIlllIlIIlIIlIllIIIIlIlIllIlIIlIlIlIIlIIIIlllIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.j(var5)) {
         var6 = 500;
      } else if (me.octo.client.utils.IIlIIIIlIIIIlllllIlIIlIIllIIlIIllllIlllIlIIlIIlIllIIIIlIlIllIlIIlIlIlIIlIIIIlllIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.k(var5)) {
         var6 = 2300;
      } else if (me.octo.client.utils.IIlIIIIlIIIIlllllIlIIlIIllIIlIIllllIlllIlIIlIIlIllIIIIlIlIllIlIIlIlIlIIlIIIIlllIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.q(var5) || me.octo.client.utils.IIlIIIIlIIIIlllllIlIIlIIllIIlIIllllIlllIlIIlIIlIllIIIIlIlIllIlIIlIlIlIIlIIIIlllIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.r(var5)) {
         var6 = 3800;
      } else if (me.octo.client.utils.IIlIIIIlIIIIlllllIlIIlIIllIIlIIllllIlllIlIIlIIlIllIIIIlIlIllIlIIlIlIlIIlIIIIlllIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.s(var5) || me.octo.client.utils.IIlIIIIlIIIIlllllIlIIlIIllIIlIIllllIlllIlIIlIIlIllIIIIlIlIllIlIIlIlIlIIlIIIIlllIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.t(var5) || me.octo.client.utils.IIlIIIIlIIIIlllllIlIIlIIllIIlIIllllIlllIlIIlIIlIllIIIIlIlIllIlIIlIlIlIIlIIIIlllIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.u(var5) || me.octo.client.utils.IIlIIIIlIIIIlllllIlIIlIIllIIlIIllllIlllIlIIlIIlIllIIIIlIlIllIlIIlIlIlIIlIIIIlllIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.v(var5)) {
         var6 = 3000;
      } else if (me.octo.client.utils.IIlIIIIlIIIIlllllIlIIlIIllIIlIIllllIlllIlIIlIIlIllIIIIlIlIllIlIIlIlIlIIlIIIIlllIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.w(var5)) {
         var6 = 4800;
      } else if (me.octo.client.utils.IIlIIIIlIIIIlllllIlIIlIIllIIlIIllllIlllIlIIlIIlIllIIIIlIlIllIlIIlIlIlIIlIIIIlllIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.x(var5) || me.octo.client.utils.IIlIIIIlIIIIlllllIlIIlIIllIIlIIllllIlllIlIIlIIlIllIIIIlIlIllIlIIlIlIlIIlIIIIlllIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.y(var5) || me.octo.client.utils.IIlIIIIlIIIIlllllIlIIlIIllIIlIIllllIlllIlIIlIIlIllIIIIlIlIllIlIIlIlIlIIlIIIIlllIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.z(var5) || me.octo.client.utils.IIlIIIIlIIIIlllllIlIIlIIllIIlIIllllIlllIlIIlIIlIllIIIIlIlIllIlIIlIlIlIIlIIIIlllIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.A(var5)) {
         var6 = 5200;
      } else if (me.octo.client.utils.IIlIIIIlIIIIlllllIlIIlIIllIIlIIllllIlllIlIIlIIlIllIIIIlIlIllIlIIlIlIlIIlIIIIlllIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.B(var5)) {
         var6 = 2300;
      } else if (me.octo.client.utils.IIlIIIIlIIIIlllllIlIIlIIllIIlIIllllIlllIlIIlIIlIllIIIIlIlIllIlIIlIlIlIIlIIIIlllIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.n(var5)) {
         var6 = 6000;
      } else if (me.octo.client.utils.IIlIIIIlIIIIlllllIlIIlIIllIIlIIllllIlllIlIIlIIlIllIIIIlIlIllIlIIlIlIlIIlIIIIlllIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.l(var5) || me.octo.client.utils.IIlIIIIlIIIIlllllIlIIlIIllIIlIIllllIlllIlIIlIIlIllIIIIlIlIllIlIIlIlIlIIlIIIIlllIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.m(var5)) {
         var6 = 5600;
      }
      double var7 = var4.b();
      var7 += this.A();
      if (me.octo.client.utils.IIlIIIIlIIIIlllllIlIIlIIllIIlIIllllIlllIlIIlIIlIllIIIIlIlIllIlIIlIlIlIIlIIIIlllIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.D(var5)) {
         var7 += var4.c() + llIIlIIIlIlIlIIIllIlIlllllllllIllIlIlIIIlIlIllIllIIIllIIlllllIIllIlIIlIllllIlIllIlllI + ((Number)IllIlllIlIIlIlIllIlllIlIlIIIIIIIllllllIIIIIllIIIlIlIllllIlllIllIllllIllllIlllllIllIIl.invoke()).doubleValue();
      } else if (me.octo.client.utils.IIlIIIIlIIIIlllllIlIIlIIllIIlIIllllIlllIlIIlIIlIllIIIIlIlIllIlIIlIlIlIIlIIIIlllIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.F(var5)) {
         var7 += var4.d();
      }
      var7 += (double)(me.octo.client.utils.IllllIIIIIlllIIllIIIIIllIlIllllIIIIllIlIlIIllIIIlllllIIIIIIIIlIIlIlIIIIIlIllIIIlIlIlI.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.A() * Math.min(200, me.octo.client.utils.IllllIIIIIlllIIllIIIIIllIlIllllIIIIllIlIlIIllIIIlllllIIIIIIIIlIIlIlIIIIIlIllIIIlIlIlI.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.j()));
      if (IIllIlIlIlIIlIIIlIIIIlIlIllllIlIlIIIIlIIlIIlIIlllIllllllIlIIIlIllIllIlllIlIllIllIllIl && var4.f() == IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl) {
         var7 *= switch (llllllIIIlIlIIIllllIIIIllIIlIlIlIIIlIIlIlIIIlllIlIllIlllIIllIlIIIIIllIlIlIlIlllllllIl) {
            case 2 -> 3.5;
            case 3 -> 4.0;
            default -> 3.0;
         };
      }
      double var9 = 1.0 - Math.max((double)me.octo.client.utils.IllllIIIIIlllIIllIIIIIllIlIllllIIIIllIlIlIIllIIIlllllIIIIIIIIlIIlIlIIIIIlIllIIIlIlIlI.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.g() - var4.i(), 0.0) / 200.0;
      if (me.octo.client.utils.IIlllIllIIllIIllIlIIlIlIlIlllllllIllIllIIIIllllIlIIIIIIlIllIIlllIlIlIIIIllllIlllllIIl.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.g() == me.octo.client.IIIIIIIIlIIIIIlIlllIllllIllllIlIlllIIllIIlllIIIlIIIlllIlIlIlIIlllIIlllIIIIIlIIIlIIllI.IllIlllIlIIlIlIllIlllIlIlIIIIIIIllllllIIIIIllIIIlIlIllllIlllIllIllllIllllIlllllIllIIl) {
         var7 *= var9;
      }
      int var11 = Math.max(4, (int)Math.rint(30.0 * (double)var6 / var7));
      if (param2 == -1) {
         int var12;
         if (me.octo.client.llIllIIIlIlIllllllIllllIIIIIIlIlIlIllIIIIIIlIIlIIlIllIlIlIllIlIlIlIllIIIIIllIllIllllI.lIIlIlIlIllIlIIIlllIllllIllIIlllllIlIlIIlIIlIIlIIlllIlllIIllIIlllIIIIIlIIIIIlIlllllIl.aA()) {
            var12 = this.m() ? me.octo.client.IIlllIIIIIlIlIlllIlIIIIIllIlIlIlIlIlIIIIllIlIIIIIIlIllllIlIIlIlllllIIllIIllIlIllIlllI.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.d().O() : me.octo.client.IIlllIIIIIlIlIlllIlIIIIIllIlIlIlIlIlIIIIllIlIIIIIIlIllllIlIIlIlllllIIllIIllIlIllIlllI.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.c().O();
         } else {
            var12 = 40;
         }
         return var11 + var12;
      }
      return me.octo.client.utils.lIlIIIlIlIllllllIllllIIIIllIlllIIllIlllIlIIllIlllllllIllIIIIlIIIIIIIIllllIIIlllIlIlII.lllIlIIIIIllIIIIlllIlllIIIlllIllllIIIlIIlIlIIlllIIIIIlIllIlIlIlllIlIIlllIIlIlIIlllIlI < (double)me.octo.client.IIlllIIIIIlIlIlllIlIIIIIllIlIlIlIlIlIIIIllIlIIIIIIlIllllIlIIlIlllllIIllIIllIlIllIlllI.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.b().O() ? param2 : param2 - 1;
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: aload 1
      // 001: sipush 31495
      // 004: sipush 6121
      // 007: pop2
      // 008: ldc_w "pos"
      // 00b: invokestatic kotlin/jvm/internal/Intrinsics.checkNotNullParameter (Ljava/lang/Object;Ljava/lang/String;)V
      // 00e: invokestatic me/octo/client/utils/IIlIIIIlIIIIlllllIlIIlIIllIIlIIllllIlllIlIIlIIlIllIIIIlIlIllIlIIlIlIlIIlIIIIlllIIlIIl.c ()[I
      // 011: getstatic me/octo/client/utils/lIIllIlIIllIIIlIIlIIlIIllIIllIIIllIIIlIlIIlIlIlIlIlIllIllIlIIlIIIllIlIIIlIIlIIlIIIlII.IlIlIlIIIIIlIllllllIllIIIIllIlIIlIIIlllllIllIIlIIlIIIllIlIlIIllIlIIllIIllllIlIIllIlIl Lme/octo/client/utils/llIlllllllllllIlIIlIIIIlllIlllIIlIlllllIllIIIllIIlllIlIIlIlIlIlIIllllllIlllIIIlIlIllI$llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll;
      // 014: astore 4
      // 016: astore 3
      // 017: aload 3
      // 018: ifnull 039
      // 01b: aload 0
      // 01c: invokevirtual me/octo/client/utils/lIIllIlIIllIIIlIIlIIlIIllIIllIIIllIIIlIlIIlIlIlIlIlIllIllIlIIlIIIllIlIIIlIIlIIlIIIlII.a ()Lnet/minecraft/client/Minecraft;
      // 01f: getfield net/minecraft/client/Minecraft.level Lnet/minecraft/client/multiplayer/ClientLevel;
      // 022: dup
      // 023: ifnull 038
      // 026: goto 02d
      // 029: invokestatic me/octo/client/utils/lIIllIlIIllIIIlIIlIIlIIllIIllIIIllIIIlIlIIlIlIlIlIlIllIllIlIIlIIIllIlIIIlIIlIIlIIIlII.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 02c: athrow
      // 02d: aload 1
      // 02e: invokevirtual net/minecraft/client/multiplayer/ClientLevel.getBlockState (Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/level/block/state/BlockState;
      // 031: goto 03a
      // 034: invokestatic me/octo/client/utils/lIIllIlIIllIIIlIIlIIlIIllIIllIIIllIIIlIlIIlIlIlIlIlIllIllIlIIlIIIllIlIIIlIIlIIlIIIlII.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 037: athrow
      // 038: pop
      // 039: aconst_null
      // 03a: astore 5
      // 03c: aload 4
      // 03e: ifnull 04d
      // 041: aload 5
      // 043: ifnonnull 053
      // 046: goto 04d
      // 049: invokestatic me/octo/client/utils/lIIllIlIIllIIIlIIlIIlIIllIIllIIIllIIIlIlIIlIlIlIlIlIllIllIlIIlIIIllIlIIIlIIlIIlIIIlII.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 04c: athrow
      // 04d: bipush 0
      // 04e: ireturn
      // 04f: invokestatic me/octo/client/utils/lIIllIlIIllIIIlIIlIIlIIllIIllIIIllIIIlIlIIlIlIlIlIlIllIllIlIIlIIIllIlIIIlIIlIIlIIIlII.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 052: athrow
      // 053: nop
      // 054: getstatic me/octo/client/utils/IIlIIIIlIIIIlllllIlIIlIIllIIlIIllllIlllIlIIlIIlIllIIIIlIlIllIlIIlIlIlIIlIIIIlllIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl Lme/octo/client/utils/IIlIIIIlIIIIlllllIlIIlIIllIIlIIllllIlllIlIIlIIlIllIIIIlIlIllIlIIlIlIlIIlIIIIlllIIlIIl;
      // 057: aload 5
      // 059: invokevirtual me/octo/client/utils/IIlIIIIlIIIIlllllIlIIlIIllIIlIIllllIlllIlIIlIIlIllIIIIlIlIllIlIIlIlIlIIlIIIIlllIIlIIl.o (Lnet/minecraft/world/level/block/state/BlockState;)Z
      // 05c: aload 3
      // 05d: ifnull 07c
      // 060: ifeq 074
      // 063: goto 06a
      // 066: invokestatic me/octo/client/utils/lIIllIlIIllIIIlIIlIIlIIllIIllIIIllIIIlIlIIlIlIlIlIlIllIllIlIIlIIIllIlIIIlIIlIIlIIIlII.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 069: athrow
      // 06a: sipush 600
      // 06d: goto 2ad
      // 070: invokestatic me/octo/client/utils/lIIllIlIIllIIIlIIlIIlIIllIIllIIIllIIIlIlIIlIlIlIlIlIllIllIlIIlIIIllIlIIIlIIlIIlIIIlII.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 073: athrow
      // 074: getstatic me/octo/client/utils/IIlIIIIlIIIIlllllIlIIlIIllIIlIIllllIlllIlIIlIIlIllIIIIlIlIllIlIIlIlIlIIlIIIIlllIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl Lme/octo/client/utils/IIlIIIIlIIIIlllllIlIIlIIllIIlIIllllIlllIlIIlIIlIllIIIIlIlIllIlIIlIlIlIIlIIIIlllIIlIIl;
      // 077: aload 5
      // 079: invokevirtual me/octo/client/utils/IIlIIIIlIIIIlllllIlIIlIIllIIlIIllllIlllIlIIlIIlIllIIIIlIlIllIlIIlIlIlIIlIIIIlllIIlIIl.i (Lnet/minecraft/world/level/block/state/BlockState;)Z
      // 07c: aload 3
      // 07d: ifnull 09c
      // 080: ifeq 094
      // 083: goto 08a
      // 086: invokestatic me/octo/client/utils/lIIllIlIIllIIIlIIlIIlIIllIIllIIIllIIIlIlIIlIlIlIlIlIllIllIlIIlIIIllIlIIIlIIlIIlIIIlII.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 089: athrow
      // 08a: sipush 800
      // 08d: goto 2ad
      // 090: invokestatic me/octo/client/utils/lIIllIlIIllIIIlIIlIIlIIllIIllIIIllIIIlIlIIlIlIlIlIlIllIllIlIIlIIIllIlIIIlIIlIIlIIIlII.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 093: athrow
      // 094: getstatic me/octo/client/utils/IIlIIIIlIIIIlllllIlIIlIIllIIlIIllllIlllIlIIlIIlIllIIIIlIlIllIlIIlIlIlIIlIIIIlllIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl Lme/octo/client/utils/IIlIIIIlIIIIlllllIlIIlIIllIIlIIllllIlllIlIIlIIlIllIIIIlIlIllIlIIlIlIlIIlIIIIlllIIlIIl;
      // 097: aload 5
      // 099: invokevirtual me/octo/client/utils/IIlIIIIlIIIIlllllIlIIlIIllIIlIIllllIlllIlIIlIIlIllIIIIlIlIllIlIIlIlIlIIlIIIIlllIIlIIl.h (Lnet/minecraft/world/level/block/state/BlockState;)Z
      // 09c: aload 3
      // 09d: ifnull 0bc
      // 0a0: ifeq 0b4
      // 0a3: goto 0aa
      // 0a6: invokestatic me/octo/client/utils/lIIllIlIIllIIIlIIlIIlIIllIIllIIIllIIIlIlIIlIlIlIlIlIllIllIlIIlIIIllIlIIIlIIlIIlIIIlII.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 0a9: athrow
      // 0aa: sipush 1500
      // 0ad: goto 2ad
      // 0b0: invokestatic me/octo/client/utils/lIIllIlIIllIIIlIIlIIlIIllIIllIIIllIIIlIlIIlIlIlIlIlIllIllIlIIlIIIllIlIIIlIIlIIlIIIlII.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 0b3: athrow
      // 0b4: getstatic me/octo/client/utils/IIlIIIIlIIIIlllllIlIIlIIllIIlIIllllIlllIlIIlIIlIllIIIIlIlIllIlIIlIlIlIIlIIIIlllIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl Lme/octo/client/utils/IIlIIIIlIIIIlllllIlIIlIIllIIlIIllllIlllIlIIlIIlIllIIIIlIlIllIlIIlIlIlIIlIIIIlllIIlIIl;
      // 0b7: aload 5
      // 0b9: invokevirtual me/octo/client/utils/IIlIIIIlIIIIlllllIlIIlIIllIIlIIllllIlllIlIIlIIlIllIIIIlIlIllIlIIlIlIlIIlIIIIlllIIlIIl.j (Lnet/minecraft/world/level/block/state/BlockState;)Z
      // 0bc: aload 3
      // 0bd: ifnull 0dc
      // 0c0: ifeq 0d4
      // 0c3: goto 0ca
      // 0c6: invokestatic me/octo/client/utils/lIIllIlIIllIIIlIIlIIlIIllIIllIIIllIIIlIlIIlIlIlIlIlIllIllIlIIlIIIllIlIIIlIIlIIlIIIlII.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 0c9: athrow
      // 0ca: sipush 500
      // 0cd: goto 2ad
      // 0d0: invokestatic me/octo/client/utils/lIIllIlIIllIIIlIIlIIlIIllIIllIIIllIIIlIlIIlIlIlIlIlIllIllIlIIlIIIllIlIIIlIIlIIlIIIlII.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 0d3: athrow
      // 0d4: getstatic me/octo/client/utils/IIlIIIIlIIIIlllllIlIIlIIllIIlIIllllIlllIlIIlIIlIllIIIIlIlIllIlIIlIlIlIIlIIIIlllIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl Lme/octo/client/utils/IIlIIIIlIIIIlllllIlIIlIIllIIlIIllllIlllIlIIlIIlIllIIIIlIlIllIlIIlIlIlIIlIIIIlllIIlIIl;
      // 0d7: aload 5
      // 0d9: invokevirtual me/octo/client/utils/IIlIIIIlIIIIlllllIlIIlIIllIIlIIllllIlllIlIIlIIlIllIIIIlIlIllIlIIlIlIlIIlIIIIlllIIlIIl.k (Lnet/minecraft/world/level/block/state/BlockState;)Z
      // 0dc: aload 3
      // 0dd: ifnull 0fc
      // 0e0: ifeq 0f4
      // 0e3: goto 0ea
      // 0e6: invokestatic me/octo/client/utils/lIIllIlIIllIIIlIIlIIlIIllIIllIIIllIIIlIlIIlIlIlIlIlIllIllIlIIlIIIllIlIIIlIIlIIlIIIlII.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 0e9: athrow
      // 0ea: sipush 2300
      // 0ed: goto 2ad
      // 0f0: invokestatic me/octo/client/utils/lIIllIlIIllIIIlIIlIIlIIllIIllIIIllIIIlIlIIlIlIlIlIlIllIllIlIIlIIIllIlIIIlIIlIIlIIIlII.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 0f3: athrow
      // 0f4: getstatic me/octo/client/utils/IIlIIIIlIIIIlllllIlIIlIIllIIlIIllllIlllIlIIlIIlIllIIIIlIlIllIlIIlIlIlIIlIIIIlllIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl Lme/octo/client/utils/IIlIIIIlIIIIlllllIlIIlIIllIIlIIllllIlllIlIIlIIlIllIIIIlIlIllIlIIlIlIlIIlIIIIlllIIlIIl;
      // 0f7: aload 5
      // 0f9: invokevirtual me/octo/client/utils/IIlIIIIlIIIIlllllIlIIlIIllIIlIIllllIlllIlIIlIIlIllIIIIlIlIllIlIIlIlIlIIlIIIIlllIIlIIl.q (Lnet/minecraft/world/level/block/state/BlockState;)Z
      // 0fc: aload 3
      // 0fd: ifnull 12a
      // 100: ifne 127
      // 103: goto 10a
      // 106: invokestatic me/octo/client/utils/lIIllIlIIllIIIlIIlIIlIIllIIllIIIllIIIlIlIIlIlIlIlIlIllIllIlIIlIIIllIlIIIlIIlIIlIIIlII.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 109: athrow
      // 10a: getstatic me/octo/client/utils/IIlIIIIlIIIIlllllIlIIlIIllIIlIIllllIlllIlIIlIIlIllIIIIlIlIllIlIIlIlIlIIlIIIIlllIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl Lme/octo/client/utils/IIlIIIIlIIIIlllllIlIIlIIllIIlIIllllIlllIlIIlIIlIllIIIIlIlIllIlIIlIlIlIIlIIIIlllIIlIIl;
      // 10d: aload 5
      // 10f: invokevirtual me/octo/client/utils/IIlIIIIlIIIIlllllIlIIlIIllIIlIIllllIlllIlIIlIIlIllIIIIlIlIllIlIIlIlIlIIlIIIIlllIIlIIl.r (Lnet/minecraft/world/level/block/state/BlockState;)Z
      // 112: aload 3
      // 113: ifnull 135
      // 116: goto 11d
      // 119: invokestatic me/octo/client/utils/lIIllIlIIllIIIlIIlIIlIIllIIllIIIllIIIlIlIIlIlIlIlIlIllIllIlIIlIIIllIlIIIlIIlIIlIIIlII.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 11c: athrow
      // 11d: ifeq 12d
      // 120: goto 127
      // 123: invokestatic me/octo/client/utils/lIIllIlIIllIIIlIIlIIlIIllIIllIIIllIIIlIlIIlIlIlIlIlIllIllIlIIlIIIllIlIIIlIIlIIlIIIlII.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 126: athrow
      // 127: sipush 3800
      // 12a: goto 2ad
      // 12d: getstatic me/octo/client/utils/IIlIIIIlIIIIlllllIlIIlIIllIIlIIllllIlllIlIIlIIlIllIIIIlIlIllIlIIlIlIlIIlIIIIlllIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl Lme/octo/client/utils/IIlIIIIlIIIIlllllIlIIlIIllIIlIIllllIlllIlIIlIIlIllIIIIlIlIllIlIIlIlIlIIlIIIIlllIIlIIl;
      // 130: aload 5
      // 132: invokevirtual me/octo/client/utils/IIlIIIIlIIIIlllllIlIIlIIllIIlIIllllIlllIlIIlIIlIllIIIIlIlIllIlIIlIlIlIIlIIIIlllIIlIIl.s (Lnet/minecraft/world/level/block/state/BlockState;)Z
      // 135: aload 3
      // 136: ifnull 19d
      // 139: ifne 19a
      // 13c: goto 143
      // 13f: invokestatic me/octo/client/utils/lIIllIlIIllIIIlIIlIIlIIllIIllIIIllIIIlIlIIlIlIlIlIlIllIllIlIIlIIIllIlIIIlIIlIIlIIIlII.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 142: athrow
      // 143: getstatic me/octo/client/utils/IIlIIIIlIIIIlllllIlIIlIIllIIlIIllllIlllIlIIlIIlIllIIIIlIlIllIlIIlIlIlIIlIIIIlllIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl Lme/octo/client/utils/IIlIIIIlIIIIlllllIlIIlIIllIIlIIllllIlllIlIIlIIlIllIIIIlIlIllIlIIlIlIlIIlIIIIlllIIlIIl;
      // 146: aload 5
      // 148: invokevirtual me/octo/client/utils/IIlIIIIlIIIIlllllIlIIlIIllIIlIIllllIlllIlIIlIIlIllIIIIlIlIllIlIIlIlIlIIlIIIIlllIIlIIl.t (Lnet/minecraft/world/level/block/state/BlockState;)Z
      // 14b: aload 3
      // 14c: ifnull 19d
      // 14f: goto 156
      // 152: invokestatic me/octo/client/utils/lIIllIlIIllIIIlIIlIIlIIllIIllIIIllIIIlIlIIlIlIlIlIlIllIllIlIIlIIIllIlIIIlIIlIIlIIIlII.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 155: athrow
      // 156: ifne 19a
      // 159: goto 160
      // 15c: invokestatic me/octo/client/utils/lIIllIlIIllIIIlIIlIIlIIllIIllIIIllIIIlIlIIlIlIlIlIlIllIllIlIIlIIIllIlIIIlIIlIIlIIIlII.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 15f: athrow
      // 160: getstatic me/octo/client/utils/IIlIIIIlIIIIlllllIlIIlIIllIIlIIllllIlllIlIIlIIlIllIIIIlIlIllIlIIlIlIlIIlIIIIlllIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl Lme/octo/client/utils/IIlIIIIlIIIIlllllIlIIlIIllIIlIIllllIlllIlIIlIIlIllIIIIlIlIllIlIIlIlIlIIlIIIIlllIIlIIl;
      // 163: aload 5
      // 165: invokevirtual me/octo/client/utils/IIlIIIIlIIIIlllllIlIIlIIllIIlIIllllIlllIlIIlIIlIllIIIIlIlIllIlIIlIlIlIIlIIIIlllIIlIIl.u (Lnet/minecraft/world/level/block/state/BlockState;)Z
      // 168: aload 3
      // 169: ifnull 19d
      // 16c: goto 173
      // 16f: invokestatic me/octo/client/utils/lIIllIlIIllIIIlIIlIIlIIllIIllIIIllIIIlIlIIlIlIlIlIlIllIllIlIIlIIIllIlIIIlIIlIIlIIIlII.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 172: athrow
      // 173: ifne 19a
      // 176: goto 17d
      // 179: invokestatic me/octo/client/utils/lIIllIlIIllIIIlIIlIIlIIllIIllIIIllIIIlIlIIlIlIlIlIlIllIllIlIIlIIIllIlIIIlIIlIIlIIIlII.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 17c: athrow
      // 17d: getstatic me/octo/client/utils/IIlIIIIlIIIIlllllIlIIlIIllIIlIIllllIlllIlIIlIIlIllIIIIlIlIllIlIIlIlIlIIlIIIIlllIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl Lme/octo/client/utils/IIlIIIIlIIIIlllllIlIIlIIllIIlIIllllIlllIlIIlIIlIllIIIIlIlIllIlIIlIlIlIIlIIIIlllIIlIIl;
      // 180: aload 5
      // 182: invokevirtual me/octo/client/utils/IIlIIIIlIIIIlllllIlIIlIIllIIlIIllllIlllIlIIlIIlIllIIIIlIlIllIlIIlIlIlIIlIIIIlllIIlIIl.v (Lnet/minecraft/world/level/block/state/BlockState;)Z
      // 185: aload 3
      // 186: ifnull 1a8
      // 189: goto 190
      // 18c: invokestatic me/octo/client/utils/lIIllIlIIllIIIlIIlIIlIIllIIllIIIllIIIlIlIIlIlIlIlIlIllIllIlIIlIIIllIlIIIlIIlIIlIIIlII.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 18f: athrow
      // 190: ifeq 1a0
      // 193: goto 19a
      // 196: invokestatic me/octo/client/utils/lIIllIlIIllIIIlIIlIIlIIllIIllIIIllIIIlIlIIlIlIlIlIlIllIllIlIIlIIIllIlIIIlIIlIIlIIIlII.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 199: athrow
      // 19a: sipush 3000
      // 19d: goto 2ad
      // 1a0: getstatic me/octo/client/utils/IIlIIIIlIIIIlllllIlIIlIIllIIlIIllllIlllIlIIlIIlIllIIIIlIlIllIlIIlIlIlIIlIIIIlllIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl Lme/octo/client/utils/IIlIIIIlIIIIlllllIlIIlIIllIIlIIllllIlllIlIIlIIlIllIIIIlIlIllIlIIlIlIlIIlIIIIlllIIlIIl;
      // 1a3: aload 5
      // 1a5: invokevirtual me/octo/client/utils/IIlIIIIlIIIIlllllIlIIlIIllIIlIIllllIlllIlIIlIIlIllIIIIlIlIllIlIIlIlIlIIlIIIIlllIIlIIl.w (Lnet/minecraft/world/level/block/state/BlockState;)Z
      // 1a8: aload 3
      // 1a9: ifnull 1c8
      // 1ac: ifeq 1c0
      // 1af: goto 1b6
      // 1b2: invokestatic me/octo/client/utils/lIIllIlIIllIIIlIIlIIlIIllIIllIIIllIIIlIlIIlIlIlIlIlIllIllIlIIlIIIllIlIIIlIIlIIlIIIlII.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 1b5: athrow
      // 1b6: sipush 4800
      // 1b9: goto 2ad
      // 1bc: invokestatic me/octo/client/utils/lIIllIlIIllIIIlIIlIIlIIllIIllIIIllIIIlIlIIlIlIlIlIlIllIllIlIIlIIIllIlIIIlIIlIIlIIIlII.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 1bf: athrow
      // 1c0: getstatic me/octo/client/utils/IIlIIIIlIIIIlllllIlIIlIIllIIlIIllllIlllIlIIlIIlIllIIIIlIlIllIlIIlIlIlIIlIIIIlllIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl Lme/octo/client/utils/IIlIIIIlIIIIlllllIlIIlIIllIIlIIllllIlllIlIIlIIlIllIIIIlIlIllIlIIlIlIlIIlIIIIlllIIlIIl;
      // 1c3: aload 5
      // 1c5: invokevirtual me/octo/client/utils/IIlIIIIlIIIIlllllIlIIlIIllIIlIIllllIlllIlIIlIIlIllIIIIlIlIllIlIIlIlIlIIlIIIIlllIIlIIl.x (Lnet/minecraft/world/level/block/state/BlockState;)Z
      // 1c8: aload 3
      // 1c9: ifnull 230
      // 1cc: ifne 22d
      // 1cf: goto 1d6
      // 1d2: invokestatic me/octo/client/utils/lIIllIlIIllIIIlIIlIIlIIllIIllIIIllIIIlIlIIlIlIlIlIlIllIllIlIIlIIIllIlIIIlIIlIIlIIIlII.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 1d5: athrow
      // 1d6: getstatic me/octo/client/utils/IIlIIIIlIIIIlllllIlIIlIIllIIlIIllllIlllIlIIlIIlIllIIIIlIlIllIlIIlIlIlIIlIIIIlllIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl Lme/octo/client/utils/IIlIIIIlIIIIlllllIlIIlIIllIIlIIllllIlllIlIIlIIlIllIIIIlIlIllIlIIlIlIlIIlIIIIlllIIlIIl;
      // 1d9: aload 5
      // 1db: invokevirtual me/octo/client/utils/IIlIIIIlIIIIlllllIlIIlIIllIIlIIllllIlllIlIIlIIlIllIIIIlIlIllIlIIlIlIlIIlIIIIlllIIlIIl.y (Lnet/minecraft/world/level/block/state/BlockState;)Z
      // 1de: aload 3
      // 1df: ifnull 230
      // 1e2: goto 1e9
      // 1e5: invokestatic me/octo/client/utils/lIIllIlIIllIIIlIIlIIlIIllIIllIIIllIIIlIlIIlIlIlIlIlIllIllIlIIlIIIllIlIIIlIIlIIlIIIlII.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 1e8: athrow
      // 1e9: ifne 22d
      // 1ec: goto 1f3
      // 1ef: invokestatic me/octo/client/utils/lIIllIlIIllIIIlIIlIIlIIllIIllIIIllIIIlIlIIlIlIlIlIlIllIllIlIIlIIIllIlIIIlIIlIIlIIIlII.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 1f2: athrow
      // 1f3: getstatic me/octo/client/utils/IIlIIIIlIIIIlllllIlIIlIIllIIlIIllllIlllIlIIlIIlIllIIIIlIlIllIlIIlIlIlIIlIIIIlllIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl Lme/octo/client/utils/IIlIIIIlIIIIlllllIlIIlIIllIIlIIllllIlllIlIIlIIlIllIIIIlIlIllIlIIlIlIlIIlIIIIlllIIlIIl;
      // 1f6: aload 5
      // 1f8: invokevirtual me/octo/client/utils/IIlIIIIlIIIIlllllIlIIlIIllIIlIIllllIlllIlIIlIIlIllIIIIlIlIllIlIIlIlIlIIlIIIIlllIIlIIl.z (Lnet/minecraft/world/level/block/state/BlockState;)Z
      // 1fb: aload 3
      // 1fc: ifnull 230
      // 1ff: goto 206
      // 202: invokestatic me/octo/client/utils/lIIllIlIIllIIIlIIlIIlIIllIIllIIIllIIIlIlIIlIlIlIlIlIllIllIlIIlIIIllIlIIIlIIlIIlIIIlII.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 205: athrow
      // 206: ifne 22d
      // 209: goto 210
      // 20c: invokestatic me/octo/client/utils/lIIllIlIIllIIIlIIlIIlIIllIIllIIIllIIIlIlIIlIlIlIlIlIllIllIlIIlIIIllIlIIIlIIlIIlIIIlII.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 20f: athrow
      // 210: getstatic me/octo/client/utils/IIlIIIIlIIIIlllllIlIIlIIllIIlIIllllIlllIlIIlIIlIllIIIIlIlIllIlIIlIlIlIIlIIIIlllIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl Lme/octo/client/utils/IIlIIIIlIIIIlllllIlIIlIIllIIlIIllllIlllIlIIlIIlIllIIIIlIlIllIlIIlIlIlIIlIIIIlllIIlIIl;
      // 213: aload 5
      // 215: invokevirtual me/octo/client/utils/IIlIIIIlIIIIlllllIlIIlIIllIIlIIllllIlllIlIIlIIlIllIIIIlIlIllIlIIlIlIlIIlIIIIlllIIlIIl.A (Lnet/minecraft/world/level/block/state/BlockState;)Z
      // 218: aload 3
      // 219: ifnull 23b
      // 21c: goto 223
      // 21f: invokestatic me/octo/client/utils/lIIllIlIIllIIIlIIlIIlIIllIIllIIIllIIIlIlIIlIlIlIlIlIllIllIlIIlIIIllIlIIIlIIlIIlIIIlII.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 222: athrow
      // 223: ifeq 233
      // 226: goto 22d
      // 229: invokestatic me/octo/client/utils/lIIllIlIIllIIIlIIlIIlIIllIIllIIIllIIIlIlIIlIlIlIlIlIllIllIlIIlIIIllIlIIIlIIlIIlIIIlII.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 22c: athrow
      // 22d: sipush 5200
      // 230: goto 2ad
      // 233: getstatic me/octo/client/utils/IIlIIIIlIIIIlllllIlIIlIIllIIlIIllllIlllIlIIlIIlIllIIIIlIlIllIlIIlIlIlIIlIIIIlllIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl Lme/octo/client/utils/IIlIIIIlIIIIlllllIlIIlIIllIIlIIllllIlllIlIIlIIlIllIIIIlIlIllIlIIlIlIlIIlIIIIlllIIlIIl;
      // 236: aload 5
      // 238: invokevirtual me/octo/client/utils/IIlIIIIlIIIIlllllIlIIlIIllIIlIIllllIlllIlIIlIIlIllIIIIlIlIllIlIIlIlIlIIlIIIIlllIIlIIl.B (Lnet/minecraft/world/level/block/state/BlockState;)Z
      // 23b: aload 3
      // 23c: ifnull 25b
      // 23f: ifeq 253
      // 242: goto 249
      // 245: invokestatic me/octo/client/utils/lIIllIlIIllIIIlIIlIIlIIllIIllIIIllIIIlIlIIlIlIlIlIlIllIllIlIIlIIIllIlIIIlIIlIIlIIIlII.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 248: athrow
      // 249: sipush 2300
      // 24c: goto 2ad
      // 24f: invokestatic me/octo/client/utils/lIIllIlIIllIIIlIIlIIlIIllIIllIIIllIIIlIlIIlIlIlIlIlIllIllIlIIlIIIllIlIIIlIIlIIlIIIlII.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 252: athrow
      // 253: getstatic me/octo/client/utils/IIlIIIIlIIIIlllllIlIIlIIllIIlIIllllIlllIlIIlIIlIllIIIIlIlIllIlIIlIlIlIIlIIIIlllIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl Lme/octo/client/utils/IIlIIIIlIIIIlllllIlIIlIIllIIlIIllllIlllIlIIlIIlIllIIIIlIlIllIlIIlIlIlIIlIIIIlllIIlIIl;
      // 256: aload 5
      // 258: invokevirtual me/octo/client/utils/IIlIIIIlIIIIlllllIlIIlIIllIIlIIllllIlllIlIIlIIlIllIIIIlIlIllIlIIlIlIlIIlIIIIlllIIlIIl.n (Lnet/minecraft/world/level/block/state/BlockState;)Z
      // 25b: aload 3
      // 25c: ifnull 27b
      // 25f: ifeq 273
      // 262: goto 269
      // 265: invokestatic me/octo/client/utils/lIIllIlIIllIIIlIIlIIlIIllIIllIIIllIIIlIlIIlIlIlIlIlIllIllIlIIlIIIllIlIIIlIIlIIlIIIlII.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 268: athrow
      // 269: sipush 6000
      // 26c: goto 2ad
      // 26f: invokestatic me/octo/client/utils/lIIllIlIIllIIIlIIlIIlIIllIIllIIIllIIIlIlIIlIlIlIlIlIllIllIlIIlIIIllIlIIIlIIlIIlIIIlII.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 272: athrow
      // 273: getstatic me/octo/client/utils/IIlIIIIlIIIIlllllIlIIlIIllIIlIIllllIlllIlIIlIIlIllIIIIlIlIllIlIIlIlIlIIlIIIIlllIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl Lme/octo/client/utils/IIlIIIIlIIIIlllllIlIIlIIllIIlIIllllIlllIlIIlIIlIllIIIIlIlIllIlIIlIlIlIIlIIIIlllIIlIIl;
      // 276: aload 5
      // 278: invokevirtual me/octo/client/utils/IIlIIIIlIIIIlllllIlIIlIIllIIlIIllllIlllIlIIlIIlIllIIIIlIlIllIlIIlIlIlIIlIIIIlllIIlIIl.l (Lnet/minecraft/world/level/block/state/BlockState;)Z
      // 27b: aload 3
      // 27c: ifnull 2a9
      // 27f: ifne 2a6
      // 282: goto 289
      // 285: invokestatic me/octo/client/utils/lIIllIlIIllIIIlIIlIIlIIllIIllIIIllIIIlIlIIlIlIlIlIlIllIllIlIIlIIIllIlIIIlIIlIIlIIIlII.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 288: athrow
      // 289: getstatic me/octo/client/utils/IIlIIIIlIIIIlllllIlIIlIIllIIlIIllllIlllIlIIlIIlIllIIIIlIlIllIlIIlIlIlIIlIIIIlllIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl Lme/octo/client/utils/IIlIIIIlIIIIlllllIlIIlIIllIIlIIllllIlllIlIIlIIlIllIIIIlIlIllIlIIlIlIlIIlIIIIlllIIlIIl;
      // 28c: aload 5
      // 28e: invokevirtual me/octo/client/utils/IIlIIIIlIIIIlllllIlIIlIIllIIlIIllllIlllIlIIlIIlIllIIIIlIlIllIlIIlIlIlIIlIIIIlllIIlIIl.m (Lnet/minecraft/world/level/block/state/BlockState;)Z
      // 291: aload 3
      // 292: ifnull 2a9
      // 295: goto 29c
      // 298: invokestatic me/octo/client/utils/lIIllIlIIllIIIlIIlIIlIIllIIllIIIllIIIlIlIIlIlIlIlIlIllIllIlIIlIIIllIlIIIlIIlIIlIIIlII.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 29b: athrow
      // 29c: ifeq 2ac
      // 29f: goto 2a6
      // 2a2: invokestatic me/octo/client/utils/lIIllIlIIllIIIlIIlIIlIIllIIllIIIllIIIlIlIIlIlIlIlIlIllIllIlIIlIIIllIlIIIlIIlIIlIIIlII.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 2a5: athrow
      // 2a6: sipush 5600
      // 2a9: goto 2ad
      // 2ac: bipush 0
      // 2ad: istore 6
      // 2af: aload 4
      // 2b1: invokevirtual me/octo/client/utils/llIlllllllllllIlIIlIIIIlllIlllIIlIlllllIllIIIllIIlllIlIIlIlIlIlIIllllllIlllIIIlIlIllI$llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll.b ()D
      // 2b4: dstore 7
      // 2b6: dload 7
      // 2b8: aload 0
      // 2b9: invokevirtual me/octo/client/utils/lIIllIlIIllIIIlIIlIIlIIllIIllIIIllIIIlIlIIlIlIlIlIlIllIllIlIIlIIIllIlIIIlIIlIIlIIIlII.A ()D
      // 2bc: dadd
      // 2bd: dstore 7
      // 2bf: nop
      // 2c0: getstatic me/octo/client/utils/IIlIIIIlIIIIlllllIlIIlIIllIIlIIllllIlllIlIIlIIlIllIIIIlIlIllIlIIlIlIlIIlIIIIlllIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl Lme/octo/client/utils/IIlIIIIlIIIIlllllIlIIlIIllIIlIIllllIlllIlIIlIIlIllIIIIlIlIllIlIIlIlIlIIlIIIIlllIIlIIl;
      // 2c3: aload 5
      // 2c5: invokevirtual me/octo/client/utils/IIlIIIIlIIIIlllllIlIIlIIllIIlIIllllIlllIlIIlIIlIllIIIIlIlIllIlIIlIlIlIIlIIIIlllIIlIIl.D (Lnet/minecraft/world/level/block/state/BlockState;)Z
      // 2c8: aload 3
      // 2c9: ifnull 306
      // 2cc: ifeq 2f7
      // 2cf: goto 2d6
      // 2d2: invokestatic me/octo/client/utils/lIIllIlIIllIIIlIIlIIlIIllIIllIIIllIIIlIlIIlIlIlIlIlIllIllIlIIlIIIllIlIIIlIIlIIlIIIlII.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 2d5: athrow
      // 2d6: dload 7
      // 2d8: aload 4
      // 2da: invokevirtual me/octo/client/utils/llIlllllllllllIlIIlIIIIlllIlllIIlIlllllIllIIIllIIlllIlIIlIlIlIlIIllllllIlllIIIlIlIllI$llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll.c ()D
      // 2dd: getstatic me/octo/client/utils/lIIllIlIIllIIIlIIlIIlIIllIIllIIIllIIIlIlIIlIlIlIlIlIllIllIlIIlIIIllIlIIIlIIlIIlIIIlII.llIIlIIIlIlIlIIIllIlIlllllllllIllIlIlIIIlIlIllIllIIIllIIlllllIIllIlIIlIllllIlIllIlllI D
      // 2e0: dadd
      // 2e1: getstatic me/octo/client/utils/lIIllIlIIllIIIlIIlIIlIIllIIllIIIllIIIlIlIIlIlIlIlIlIllIllIlIIlIIIllIlIIIlIIlIIlIIIlII.IllIlllIlIIlIlIllIlllIlIlIIIIIIIllllllIIIIIllIIIlIlIllllIlllIllIllllIllllIlllllIllIIl Lkotlin/jvm/functions/Function0;
      // 2e4: invokeinterface kotlin/jvm/functions/Function0.invoke ()Ljava/lang/Object; 1
      // 2e9: checkcast java/lang/Number
      // 2ec: invokevirtual java/lang/Number.doubleValue ()D
      // 2ef: dadd
      // 2f0: dadd
      // 2f1: dstore 7
      // 2f3: aload 3
      // 2f4: ifnonnull 31e
      // 2f7: getstatic me/octo/client/utils/IIlIIIIlIIIIlllllIlIIlIIllIIlIIllllIlllIlIIlIIlIllIIIIlIlIllIlIIlIlIlIIlIIIIlllIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl Lme/octo/client/utils/IIlIIIIlIIIIlllllIlIIlIIllIIlIIllllIlllIlIIlIIlIllIIIIlIlIllIlIIlIlIlIIlIIIIlllIIlIIl;
      // 2fa: aload 5
      // 2fc: invokevirtual me/octo/client/utils/IIlIIIIlIIIIlllllIlIIlIIllIIlIIllllIlllIlIIlIIlIllIIIIlIlIllIlIIlIlIlIIlIIIIlllIIlIIl.F (Lnet/minecraft/world/level/block/state/BlockState;)Z
      // 2ff: goto 306
      // 302: invokestatic me/octo/client/utils/lIIllIlIIllIIIlIIlIIlIIllIIllIIIllIIIlIlIIlIlIlIlIlIllIllIlIIlIIIllIlIIIlIIlIIlIIIlII.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 305: athrow
      // 306: aload 3
      // 307: ifnull 33e
      // 30a: ifeq 31e
      // 30d: goto 314
      // 310: invokestatic me/octo/client/utils/lIIllIlIIllIIIlIIlIIlIIllIIllIIIllIIIlIlIIlIlIlIlIlIllIllIlIIlIIIllIlIIIlIIlIIlIIIlII.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 313: athrow
      // 314: dload 7
      // 316: aload 4
      // 318: invokevirtual me/octo/client/utils/llIlllllllllllIlIIlIIIIlllIlllIIlIlllllIllIIIllIIlllIlIIlIlIlIlIIllllllIlllIIIlIlIllI$llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll.d ()D
      // 31b: dadd
      // 31c: dstore 7
      // 31e: dload 7
      // 320: getstatic me/octo/client/utils/IllllIIIIIlllIIllIIIIIllIlIllllIIIIllIlIlIIllIIIlllllIIIIIIIIlIIlIlIIIIIlIllIIIlIlIlI.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI Lme/octo/client/utils/IllllIIIIIlllIIllIIIIIllIlIllllIIIIllIlIlIIllIIIlllllIIIIIIIIlIIlIlIIIIIlIllIIIlIlIlI;
      // 323: invokevirtual me/octo/client/utils/IllllIIIIIlllIIllIIIIIllIlIllllIIIIllIlIlIIllIIIlllllIIIIIIIIlIIlIlIIIIIlIllIIIlIlIlI.A ()I
      // 326: sipush 200
      // 329: getstatic me/octo/client/utils/IllllIIIIIlllIIllIIIIIllIlIllllIIIIllIlIlIIllIIIlllllIIIIIIIIlIIlIlIIIIIlIllIIIlIlIlI.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI Lme/octo/client/utils/IllllIIIIIlllIIllIIIIIllIlIllllIIIIllIlIlIIllIIIlllllIIIIIIIIlIIlIlIIIIIlIllIIIlIlIlI;
      // 32c: invokevirtual me/octo/client/utils/IllllIIIIIlllIIllIIIIIllIlIllllIIIIllIlIlIIllIIIlllllIIIIIIIIlIIlIlIIIIIlIllIIIlIlIlI.j ()I
      // 32f: invokestatic java/lang/Math.min (II)I
      // 332: imul
      // 333: i2d
      // 334: dadd
      // 335: aload 3
      // 336: ifnull 3a1
      // 339: dstore 7
      // 33b: getstatic me/octo/client/utils/lIIllIlIIllIIIlIIlIIlIIllIIllIIIllIIIlIlIIlIlIlIlIlIllIllIlIIlIIIllIlIIIlIIlIIlIIIlII.IIllIlIlIlIIlIIIlIIIIlIlIllllIlIlIIIIlIIlIIlIIlllIllllllIlIIIlIllIllIlllIlIllIllIllIl Z
      // 33e: ifeq 38a
      // 341: aload 4
      // 343: invokevirtual me/octo/client/utils/llIlllllllllllIlIIlIIIIlllIlllIIlIlllllIllIIIllIIlllIlIIlIlIlIlIIllllllIlllIIIlIlIllI$llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll.f ()Lme/octo/client/utils/lIIllIlIIllIIIlIIlIIlIIllIIllIIIllIIIlIlIIlIlIlIlIlIllIllIlIIlIIIllIlIIIlIIlIIlIIIlII$IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI;
      // 346: getstatic me/octo/client/utils/lIIllIlIIllIIIlIIlIIlIIllIIllIIIllIIIlIlIIlIlIlIlIlIllIllIlIIlIIIllIlIIIlIIlIIlIIIlII$IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl Lme/octo/client/utils/lIIllIlIIllIIIlIIlIIlIIllIIllIIIllIIIlIlIIlIlIlIlIlIllIllIlIIlIIIllIlIIIlIIlIIlIIIlII$IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI;
      // 349: if_acmpne 38a
      // 34c: goto 353
      // 34f: invokestatic me/octo/client/utils/lIIllIlIIllIIIlIIlIIlIIllIIllIIIllIIIlIlIIlIlIlIlIlIllIllIlIIlIIIllIlIIIlIIlIIlIIIlII.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 352: athrow
      // 353: dload 7
      // 355: getstatic me/octo/client/utils/lIIllIlIIllIIIlIIlIIlIIllIIllIIIllIIIlIlIIlIlIlIlIlIllIllIlIIlIIIllIlIIIlIIlIIlIIIlII.llllllIIIlIlIIIllllIIIIllIIlIlIlIIIlIIlIlIIIlllIlIllIlllIIllIlIIIIIllIlIlIlIlllllllIl I
      // 358: tableswitch 44 2 3 28 38
      // 370: invokestatic me/octo/client/utils/lIIllIlIIllIIIlIIlIIlIIllIIllIIIllIIIlIlIIlIlIlIlIlIllIllIlIIlIIIllIlIIIlIIlIIlIIIlII.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 373: athrow
      // 374: ldc2_w 3.5
      // 377: goto 387
      // 37a: invokestatic me/octo/client/utils/lIIllIlIIllIIIlIIlIIlIIllIIllIIIllIIIlIlIIlIlIlIlIlIllIllIlIIlIIIllIlIIIlIIlIIlIIIlII.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 37d: athrow
      // 37e: ldc2_w 4.0
      // 381: goto 387
      // 384: ldc2_w 3.0
      // 387: dmul
      // 388: dstore 7
      // 38a: dconst_1
      // 38b: getstatic me/octo/client/utils/IllllIIIIIlllIIllIIIIIllIlIllllIIIIllIlIlIIllIIIlllllIIIIIIIIlIIlIlIIIIIlIllIIIlIlIlI.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI Lme/octo/client/utils/IllllIIIIIlllIIllIIIIIllIlIllllIIIIllIlIlIIllIIIlllllIIIIIIIIlIIlIlIIIIIlIllIIIlIlIlI;
      // 38e: invokevirtual me/octo/client/utils/IllllIIIIIlllIIllIIIIIllIlIllllIIIIllIlIlIIllIIIlllllIIIIIIIIlIIlIlIIIIIlIllIIIlIlIlI.g ()I
      // 391: i2d
      // 392: aload 4
      // 394: invokevirtual me/octo/client/utils/llIlllllllllllIlIIlIIIIlllIlllIIlIlllllIllIIIllIIlllIlIIlIlIlIlIIllllllIlllIIIlIlIllI$llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll.i ()D
      // 397: dsub
      // 398: dconst_0
      // 399: invokestatic java/lang/Math.max (DD)D
      // 39c: ldc2_w 200.0
      // 39f: ddiv
      // 3a0: dsub
      // 3a1: dstore 9
      // 3a3: getstatic me/octo/client/utils/IIlllIllIIllIIllIlIIlIlIlIlllllllIllIllIIIIllllIlIIIIIIlIllIIlllIlIlIIIIllllIlllllIIl.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI Lme/octo/client/utils/IIlllIllIIllIIllIlIIlIlIlIlllllllIllIllIIIIllllIlIIIIIIlIllIIlllIlIlIIIIllllIlllllIIl;
      // 3a6: invokevirtual me/octo/client/utils/IIlllIllIIllIIllIlIIlIlIlIlllllllIllIllIIIIllllIlIIIIIIlIllIIlllIlIlIIIIllllIlllllIIl.g ()Lme/octo/client/IIIIIIIIlIIIIIlIlllIllllIllllIlIlllIIllIIlllIIIlIIIlllIlIlIlIIlllIIlllIIIIIlIIIlIIllI;
      // 3a9: getstatic me/octo/client/IIIIIIIIlIIIIIlIlllIllllIllllIlIlllIIllIIlllIIIlIIIlllIlIlIlIIlllIIlllIIIIIlIIIlIIllI.IllIlllIlIIlIlIllIlllIlIlIIIIIIIllllllIIIIIllIIIlIlIllllIlllIllIllllIllllIlllllIllIIl Lme/octo/client/IIIIIIIIlIIIIIlIlllIllllIllllIlIlllIIllIIlllIIIlIIIlllIlIlIlIIlllIIlllIIIIIlIIIlIIllI;
      // 3ac: if_acmpne 3b6
      // 3af: dload 7
      // 3b1: dload 9
      // 3b3: dmul
      // 3b4: dstore 7
      // 3b6: bipush 4
      // 3b7: ldc2_w 30.0
      // 3ba: iload 6
      // 3bc: i2d
      // 3bd: dmul
      // 3be: dload 7
      // 3c0: ddiv
      // 3c1: invokestatic java/lang/Math.rint (D)D
      // 3c4: d2i
      // 3c5: invokestatic java/lang/Math.max (II)I
      // 3c8: istore 11
      // 3ca: iload 2
      // 3cb: aload 3
      // 3cc: ifnull 444
      // 3cf: bipush -1
      // 3d0: if_icmpne 436
      // 3d3: goto 3da
      // 3d6: invokestatic me/octo/client/utils/lIIllIlIIllIIIlIIlIIlIIllIIllIIIllIIIlIlIIlIlIlIlIlIllIllIlIIlIIIllIlIIIlIIlIIlIIIlII.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 3d9: athrow
      // 3da: getstatic me/octo/client/llIllIIIlIlIllllllIllllIIIIIIlIlIlIllIIIIIIlIIlIIlIllIlIlIllIlIlIlIllIIIIIllIllIllllI.lIIlIlIlIllIlIIIlllIllllIllIIlllllIlIlIIlIIlIIlIIlllIlllIIllIIlllIIIIIlIIIIIlIlllllIl Lme/octo/client/llIllIIIlIlIllllllIllllIIIIIIlIlIlIllIIIIIIlIIlIIlIllIlIlIllIlIlIlIllIIIIIllIllIllllI;
      // 3dd: invokevirtual me/octo/client/llIllIIIlIlIllllllIllllIIIIIIlIlIlIllIIIIIIlIIlIIlIllIlIlIllIlIlIlIllIIIIIllIllIllllI.aA ()Z
      // 3e0: aload 3
      // 3e1: ifnull 402
      // 3e4: goto 3eb
      // 3e7: invokestatic me/octo/client/utils/lIIllIlIIllIIIlIIlIIlIIllIIllIIIllIIIlIlIIlIlIlIlIlIllIllIlIIlIIIllIlIIIlIIlIIlIIIlII.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 3ea: athrow
      // 3eb: ifne 3fe
      // 3ee: goto 3f5
      // 3f1: invokestatic me/octo/client/utils/lIIllIlIIllIIIlIIlIIlIIllIIllIIIllIIIlIlIIlIlIlIlIlIllIllIlIIlIIIllIlIIIlIIlIIlIIIlII.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 3f4: athrow
      // 3f5: bipush 40
      // 3f7: goto 42c
      // 3fa: invokestatic me/octo/client/utils/lIIllIlIIllIIIlIIlIIlIIllIIllIIIllIIIlIlIIlIlIlIlIlIllIllIlIIlIIIllIlIIIlIIlIIlIIIlII.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 3fd: athrow
      // 3fe: aload 0
      // 3ff: invokevirtual me/octo/client/utils/lIIllIlIIllIIIlIIlIIlIIllIIllIIIllIIIlIlIIlIlIlIlIlIllIllIlIIlIIIllIlIIIlIIlIIlIIIlII.m ()Z
      // 402: aload 3
      // 403: ifnull 420
      // 406: ifeq 423
      // 409: goto 410
      // 40c: invokestatic me/octo/client/utils/lIIllIlIIllIIIlIIlIIlIIllIIllIIIllIIIlIlIIlIlIlIlIlIllIllIlIIlIIIllIlIIIlIIlIIlIIIlII.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 40f: athrow
      // 410: getstatic me/octo/client/IIlllIIIIIlIlIlllIlIIIIIllIlIlIlIlIlIIIIllIlIIIIIIlIllllIlIIlIlllllIIllIIllIlIllIlllI.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl Lme/octo/client/IIlllIIIIIlIlIlllIlIIIIIllIlIlIlIlIlIIIIllIlIIIIIIlIllllIlIIlIlllllIIllIIllIlIllIlllI;
      // 413: invokevirtual me/octo/client/IIlllIIIIIlIlIlllIlIIIIIllIlIlIlIlIlIIIIllIlIIIIIIlIllllIlIIlIlllllIIllIIllIlIllIlllI.d ()Lme/octo/client/IllIIlIllIIIllIlllllIIlIIIllllIlIllllllIIIllIllIIIIIIIIIIllIIIllIllIlIIllIIlIllIIIIIl;
      // 416: invokevirtual me/octo/client/IllIIlIllIIIllIlllllIIlIIIllllIlIllllllIIIllIllIIIIIIIIIIllIIIllIllIlIIllIIlIllIIIIIl.O ()I
      // 419: goto 420
      // 41c: invokestatic me/octo/client/utils/lIIllIlIIllIIIlIIlIIlIIllIIllIIIllIIIlIlIIlIlIlIlIlIllIllIlIIlIIIllIlIIIlIIlIIlIIIlII.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 41f: athrow
      // 420: goto 42c
      // 423: getstatic me/octo/client/IIlllIIIIIlIlIlllIlIIIIIllIlIlIlIlIlIIIIllIlIIIIIIlIllllIlIIlIlllllIIllIIllIlIllIlllI.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl Lme/octo/client/IIlllIIIIIlIlIlllIlIIIIIllIlIlIlIlIlIIIIllIlIIIIIIlIllllIlIIlIlllllIIllIIllIlIllIlllI;
      // 426: invokevirtual me/octo/client/IIlllIIIIIlIlIlllIlIIIIIllIlIlIlIlIlIIIIllIlIIIIIIlIllllIlIIlIlllllIIllIIllIlIllIlllI.c ()Lme/octo/client/IllIIlIllIIIllIlllllIIlIIIllllIlIllllllIIIllIllIIIIIIIIIIllIIIllIllIlIIllIIlIllIIIIIl;
      // 429: invokevirtual me/octo/client/IllIIlIllIIIllIlllllIIlIIIllllIlIllllllIIIllIllIIIIIIIIIIllIIIllIllIlIIllIIlIllIIIIIl.O ()I
      // 42c: istore 12
      // 42e: iload 11
      // 430: iload 12
      // 432: iadd
      // 433: goto 45d
      // 436: getstatic me/octo/client/utils/lIlIIIlIlIllllllIllllIIIIllIlllIIllIlllIlIIllIlllllllIllIIIIlIIIIIIIIllllIIIlllIlIlII.lllIlIIIIIllIIIIlllIlllIIIlllIllllIIIlIIlIlIIlllIIIIIlIllIlIlIlllIlIIlllIIlIlIIlllIlI D
      // 439: getstatic me/octo/client/IIlllIIIIIlIlIlllIlIIIIIllIlIlIlIlIlIIIIllIlIIIIIIlIllllIlIIlIlllllIIllIIllIlIllIlllI.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl Lme/octo/client/IIlllIIIIIlIlIlllIlIIIIIllIlIlIlIlIlIIIIllIlIIIIIIlIllllIlIIlIlllllIIllIIllIlIllIlllI;
      // 43c: invokevirtual me/octo/client/IIlllIIIIIlIlIlllIlIIIIIllIlIlIlIlIlIIIIllIlIIIIIIlIllllIlIIlIlllllIIllIIllIlIllIlllI.b ()Lme/octo/client/IllIIlIllIIIllIlllllIIlIIIllllIlIllllllIIIllIllIIIIIIIIIIllIIIllIllIlIIllIIlIllIIIIIl;
      // 43f: invokevirtual me/octo/client/IllIIlIllIIIllIlllllIIlIIIllllIlIllllllIIIllIllIIIIIIIIIIllIIIllIllIlIIllIIlIllIIIIIl.O ()I
      // 442: i2d
      // 443: dcmpg
      // 444: aload 3
      // 445: ifnull 45b
      // 448: ifge 45a
      // 44b: goto 452
      // 44e: invokestatic me/octo/client/utils/lIIllIlIIllIIIlIIlIIlIIllIIllIIIllIIIlIlIIlIlIlIlIlIllIllIlIIlIIIllIlIIIlIIlIIlIIIlII.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 451: athrow
      // 452: iload 2
      // 453: goto 45d
      // 456: invokestatic me/octo/client/utils/lIIllIlIIllIIIlIIlIIlIIllIIllIIIllIIIlIlIIlIlIlIlIlIllIllIlIIlIIIllIlIIIlIIlIIlIIIlII.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 459: athrow
      // 45a: iload 2
      // 45b: bipush 1
      // 45c: isub
      // 45d: ireturn
   }

   public final void D() {
      List<String> jungleNames = CollectionsKt.listOf("Jungle Pickaxe");
      List<String> miningNames = CollectionsKt.listOf("Pickonimbus", "Drill", "Gauntlet", "Titanium Pickaxe", "Mithril Pickaxe");
      String[] special = new String[7];
      special[0] = "Mithril Drill SX-R226";
      special[1] = "Mithril Drill SX-R326";
      special[2] = "Ruby Drill TX-15";
      int[] guard = IIlIIIIlIIIIlllllIlIIlIIllIIlIIllllIlllIlIIlIIlIllIIIIlIlIllIlIIlIlIlIIlIIIIlllIIlIIl.c();
      special[3] = "Gemstone Drill LT-522";
      special[4] = "Topaz Drill KGR-12";
      special[5] = "Jasper Drill X";
      special[6] = "2000";
      List<String> specialNames = CollectionsKt.listOf(special);
      List<String> drillNames = CollectionsKt.listOf("Pickonimbus", "Drill", "Gauntlet");

      lIIlllIlIIlIIIllIllllllIIIIIIllIIllIIIIIllIllIllllllIIlIIlIIIlllIIIIIlIIllIlIIIIIIIlI = null;
      lIlllllIIIIlllllIlIIIIIIIllllIlIllIllIIlIIIIIIIIIlIlIIIlIIlIlIIIlIlllIllIIllIllIllllI = null;
      IlllllIllIlIIlIllllIlIlIIlIIllIlIIlIIllIlllllllllIlIIlIIlIlIlIIIllIlIllllIIIlIIlllIIl = null;
      IlllIIllIlIllIIllIIIIlIlIllIlIIlllIIIIlIIIIIIIIIIlIlIIlllIllIlIlIlIllIIllIIlIIlIllllI = null;
      IIllIlIlIIIIIIIIIlIlIlIIllllIIlllIlllIlIIIlIllIIIIIlllIIIlllIIIIllIlIlllIlIIllIIIlIlI = null;
      IIIllIllIllllIIlIIIIIIIlIlIIllIIlIlIIlIIlIllIllIIIlIIllIIlllIlIlllIlllIlIlIlIllIIIIII = null;
      IIllllIllIlIIIIIllIIllIlllIIlIIIIlIllIIlllllIIlllIIIllIlllIIlIlIIlIIlIIIlIIlllIlIIIII = null;
      lIIIIlllllIlIllIllllllllllllIIllIllIIlllllIlIIIlIlIIIIIIlIIllIIIIIlIIIllIIIIlIIlIIlII = null;
      List<kotlin.Pair<IlIllIIllIIIlllIlIIlIlIIIIIIlIIlIIlllIIIlIllIllllIlIIlIIlllIIIllIllIllIIlIIIlllllIllI.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll, Integer>> candidates = new ArrayList<>();
      List<IlIllIIllIIIlllIlIIlIlIIIIIIlIIlIIlllIIIlIllIllllIlIIlIIlllIIIllIllIllIIlIIIlllllIllI.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll> blueCheese = new ArrayList<>();
      if (guard == null) {
         return;
      }
      LocalPlayer player = this.a().player;
      if (player == null) {
         return;
      }
      var inventory = player.getInventory();
      if (inventory == null) {
         return;
      }

      for (int slot = 0; slot < 9; slot++) {
         ItemStack item = inventory.getItem(slot);
         Intrinsics.checkNotNullExpressionValue(item, "getItem(...)");
         if (item.isEmpty()) {
            continue;
         }
         IIllIIIlIllllIlIlIIIlIIIlIIIlIIllIIllIIlIllIIIIlIlIIllIIllIIllllIlIIllIIIIIIllIllIlll formatter = IIllIIIlIllllIlIlIIIlIIIlIIIlIIllIIllIIlIllIIIIlIlIIllIIllIIllllIlIIllIIIIIIllIllIlll.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI;
         String hover = item.getHoverName().getString();
         Intrinsics.checkNotNullExpressionValue(hover, "getString(...)");
         String name = formatter.a(hover);
         List<Component> lore = IlIllIIllIIIlllIlIIlIlIIIIIIlIIlIIlllIIIlIllIllllIlIIlIIlllIIIllIllIllIIlIIIlllllIllI.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.d(item);
         var tool = new IlIllIIllIIIlllIlIIlIlIIIIIIlIIlIIlllIIIlIllIllllIlIIlIIlllIIIllIllIllIIlIIIlllllIllI.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll(item, slot, IlIllIIllIIIlllIlIIlIlIIIIIIlIIlIIlllIIIlIllIllllIlIIlIIlllIIIllIllIllIIlIIIlllllIllI.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI);
         if (Intrinsics.areEqual(name, "Royal Pigeon")) {
            IIIllIllIllllIIlIIIIIIIlIlIIllIIlIlIIlIIlIllIllIIIlIIllIIlllIlIlllIlllIlIlIlIllIIIIII = tool;
         } else if (StringsKt.contains(name, "Abiphone", false)) {
            IIllllIllIlIIIIIllIIllIlllIIlIIIIlIllIIlllllIIlllIIIllIlllIIlIlIIlIIlIIIlIIlllIlIIIII = tool;
         } else {
            boolean jungle = false;
            for (String part : jungleNames) {
               if (StringsKt.contains(name, part, false)) {
                  jungle = true;
                  break;
               }
            }
            if (jungle) {
               lIlllllIIIIlllllIlIIIIIIIllllIlIllIllIIlIIIIIIIIIlIlIIIlIIlIlIIIlIlllIllIIllIllIllllI = tool;
            } else {
               boolean matched = false;
               for (String part : specialNames) {
                  if (StringsKt.contains(name, part, false)) {
                     matched = true;
                     break;
                  }
               }
               if (matched) {
                  IlllIIllIlIllIIllIIIIlIlIllIlIIlllIIIIlIIIIIIIIIIlIlIIlllIllIlIlIlIllIIllIIlIIlIllllI = tool;
               } else if (StringsKt.contains(name, "Chisel", false)) {
                  lIIIIlllllIlIllIllllllllllllIIllIllIIlllllIlIIIlIlIIIIIIlIIllIIIIIlIIIllIIIIlIIlIIlII = tool;
               }
            }
         }

         for (String part : miningNames) {
            if (StringsKt.contains(name, part, false)) {
               int speed = b(lore);
               boolean hasBlueCheese = a(lore);
               candidates.add(new kotlin.Pair<>(tool, speed));
               if (hasBlueCheese) {
                  blueCheese.add(tool);
               }
               for (String drill : drillNames) {
                  if (StringsKt.contains(name, drill, false)) {
                     IIllIlIlIIIIIIIIIlIlIlIIllllIIlllIlllIlIIIlIllIIIIIlllIIIlllIIIIllIlIlllIlIIllIIIlIlI = tool;
                     break;
                  }
               }
               break;
            }
         }
      }

      if (!candidates.isEmpty()) {
         var it = candidates.iterator();
         var best = it.hasNext() ? it.next() : null;
         if (it.hasNext()) {
            int max = best.getSecond();
            do {
               var candidate = it.next();
               int speed = candidate.getSecond();
               if (max < speed) {
                  best = candidate;
                  max = speed;
               }
            } while (it.hasNext());
         }
         IlllllIllIlIIlIllllIlIlIIlIIllIlIIlIIllIlllllllllIlIIlIIlIlIlIIIllIlIllllIIIlIIlllIIl = best == null ? null : best.getFirst();
      }
      if (!blueCheese.isEmpty()) {
         IlIllIIllIIIlllIlIIlIlIIIIIIlIIlIIlllIIIlIllIllllIlIIlIIlllIIIllIllIllIIlIIIlllllIllI.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll alternative = null;
         for (var tool : blueCheese) {
            var best = IlllllIllIlIIlIllllIlIlIIlIIllIlIIlIIllIlllllllllIlIIlIIlIlIlIIIllIlIllllIIIlIIlllIIl;
            if (best == null || tool.b() != best.b()) {
               alternative = tool;
               break;
            }
         }
         lIIlllIlIIlIIIllIllllllIIIIIIllIIllIIIIIllIllIllllllIIlIIlIIIlllIIIIIlIIllIlIIIIIIIlI = alternative != null ? alternative : CollectionsKt.first(blueCheese);
      }
      if (IlllllIllIlIIlIllllIlIlIIlIIllIlIIlIIllIlllllllllIlIIlIIlIlIlIIIllIlIllllIIIlIIlllIIl == null) {
         if (lIIlllIlIIlIIIllIllllllIIIIIIllIIllIIIIIllIllIllllllIIlIIlIIIlllIIIIIlIIllIlIIIIIIIlI != null) {
            IlllllIllIlIIlIllllIlIlIIlIIllIlIIlIIllIlllllllllIlIIlIIlIlIlIIIllIlIllllIIIlIIlllIIl = lIIlllIlIIlIIIllIllllllIIIIIIllIIllIIIIIllIllIllllllIIlIIlIIIlllIIIIIlIIllIlIIIIIIIlI;
         } else if (IIllIlIlIIIIIIIIIlIlIlIIllllIIlllIlllIlIIIlIllIIIIIlllIIIlllIIIIllIlIlllIlIIllIIIlIlI != null) {
            IlllllIllIlIIlIllllIlIlIIlIIllIlIIlIIllIlllllllllIlIIlIIlIlIlIIIllIlIllllIIIlIIlllIIl = IIllIlIlIIIIIIIIIlIlIlIIllllIIlllIlllIlIIIlIllIIIIIlllIIIlllIIIIllIlIlllIlIIllIIIlIlI;
         } else if (IlllIIllIlIllIIllIIIIlIlIllIlIIlllIIIIlIIIIIIIIIIlIlIIlllIllIlIlIlIllIIllIIlIIlIllllI != null) {
            IlllllIllIlIIlIllllIlIlIIlIIllIlIIlIIllIlllllllllIlIIlIIlIlIlIIIllIlIllllIIIlIIlllIIl = IlllIIllIlIllIIllIIIIlIlIllIlIIlllIIIIlIIIIIIIIIIlIlIIlllIllIlIlIlIllIIllIIlIIlIllllI;
         }
      }
      if (lIIlllIlIIlIIIllIllllllIIIIIIllIIllIIIIIllIllIllllllIIlIIlIIIlllIIIIIlIIllIlIIIIIIIlI == null) {
         boolean hasBlueCheese = false;
         if (IlllIIllIlIllIIllIIIIlIlIllIlIIlllIIIIlIIIIIIIIIIlIlIIlllIllIlIlIlIllIIllIIlIIlIllllI != null) {
            var inventoryTools = IlIllIIllIIIlllIlIIlIlIIIIIIlIIlIIlllIIIlIllIllllIlIIlIIlllIIIllIllIllIIlIIIlllllIllI.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI;
            var tool = IlllIIllIlIllIIllIIIIlIlIllIlIIlllIIIIlIIIIIIIIIIlIlIIlllIllIlIlIlIllIIllIIlIIlIllllI;
            Intrinsics.checkNotNull(tool);
            hasBlueCheese = a(inventoryTools.d(tool.a()));
         }
         if (hasBlueCheese) {
            lIIlllIlIIlIIIllIllllllIIIIIIllIIllIIIIIllIllIllllllIIlIIlIIIlllIIIIIlIIllIlIIIIIIIlI = IlllIIllIlIllIIllIIIIlIlIllIlIIlllIIIIlIIIIIIIIIIlIlIIlllIllIlIlIlIllIIllIIlIIlIllllI;
         } else if (IIllIlIlIIIIIIIIIlIlIlIIllllIIlllIlllIlIIIlIllIIIIIlllIIIlllIIIIllIlIlllIlIIllIIIlIlI != null) {
            lIIlllIlIIlIIIllIllllllIIIIIIllIIllIIIIIllIllIllllllIIlIIlIIIlllIIIIIlIIllIlIIIIIIIlI = IIllIlIlIIIIIIIIIlIlIlIIllllIIlllIlllIlIIIlIllIIIIIlllIIIlllIIIIllIlIlllIlIIllIIIlIlI;
         } else if (IlllllIllIlIIlIllllIlIlIIlIIllIlIIlIIllIlllllllllIlIIlIIlIlIlIIIllIlIllllIIIlIIlllIIl != null) {
            lIIlllIlIIlIIIllIllllllIIIIIIllIIllIIIIIllIllIllllllIIlIIlIIIlllIIIIIlIIllIlIIIIIIIlI = IlllllIllIlIIlIllllIlIlIIlIIllIlIIlIIllIlllllllllIlIIlIIlIlIlIIIllIlIllllIIIlIIlllIIl;
         }
      }
      if (lIlllllIIIIlllllIlIIIIIIIllllIlIllIllIIlIIIIIIIIIlIlIIIlIIlIlIIIlIlllIllIIllIllIllllI == null) {
         if (IlllllIllIlIIlIllllIlIlIIlIIllIlIIlIIllIlllllllllIlIIlIIlIlIlIIIllIlIllllIIIlIIlllIIl != null) {
            lIlllllIIIIlllllIlIIIIIIIllllIlIllIllIIlIIIIIIIIIlIlIIIlIIlIlIIIlIlllIllIIllIllIllllI = IlllllIllIlIIlIllllIlIlIIlIIllIlIIlIIllIlllllllllIlIIlIIlIlIlIIIllIlIllllIIIlIIlllIIl;
         }
         if (IIllIlIlIIIIIIIIIlIlIlIIllllIIlllIlllIlIIIlIllIIIIIlllIIIlllIIIIllIlIlllIlIIllIIIlIlI != null) {
            lIlllllIIIIlllllIlIIIIIIIllllIlIllIllIIlIIIIIIIIIlIlIIIlIIlIlIIIlIlllIllIIllIllIllllI = IIllIlIlIIIIIIIIIlIlIlIIllllIIlllIlllIlIIIlIllIIIIIlllIIIlllIIIIllIlIlllIlIIllIIIlIlI;
         }
      }
      if (IlllIIllIlIllIIllIIIIlIlIllIlIIlllIIIIlIIIIIIIIIIlIlIIlllIllIlIlIlIllIIllIIlIIlIllllI == null) {
         IlllIIllIlIllIIllIIIIlIlIllIlIIlllIIIIlIIIIIIIIIIlIlIIlllIllIlIlIlIllIIllIIlIIlIllllI = lIlllllIIIIlllllIlIIIIIIIllllIlIllIllIIlIIIIIIIIIlIlIIIlIIlIlIIIlIlllIllIIllIllIllllI;
      }

      var selected = IlllllIllIlIIlIllllIlIlIIlIIllIlIIlIIllIlllllllllIlIIlIIlIlIlIIIllIlIllllIIIlIIlllIIl;
      Double bonus = null;
      if (selected != null) {
         List<Component> lore = IlIllIIllIIIlllIlIIlIlIIIIIIlIIlIIlllIIIlIllIllllIlIIlIIlllIIIllIllIllIIlIIIlllllIllI.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.d(selected.a());
         int index = 0;
         for (Component component : (Iterable<Component>)lore) {
            int line = index++;
            IIllIIIlIllllIlIlIIIlIIIlIIIlIIllIIllIIlIllIIIIlIlIIllIIllIIllllIlIIllIIIIIIllIllIlll formatter = IIllIIIlIllllIlIlIIIlIIIlIIIlIIllIIllIIlIllIIIIlIlIIllIIllIIllllIlIIllIIIIIIllIllIlll.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI;
            String raw = component.getString();
            Intrinsics.checkNotNullExpressionValue(raw, "getString(...)");
            String text = formatter.a(raw);
            if (!StringsKt.contains(text, "when mining", false)) {
               continue;
            }
            MatchResult match = llIllIllIllllllIllIlIIIlIllIIlIlIllIllIllIIIllIIlIlIIIllllllllIllIlllllIlIIlIlIlllllI.find(text, 0);
            List<String> groups = match == null ? null : match.getGroupValues();
            String number = groups == null ? null : groups.get(1);
            if (number == null) {
               continue;
            }
            double amount = Double.parseDouble(number);
            if (line != CollectionsKt.getLastIndex(lore)) {
               IIllIIIlIllllIlIlIIIlIIIlIIIlIIllIIllIIlIllIIIIlIlIIllIIllIIllllIlIIllIIIIIIllIllIlll nextFormatter = IIllIIIlIllllIlIlIIIlIIIlIIIlIIllIIllIIlIllIIIIlIlIIllIIllIIllllIlIIllIIIIIIllIllIlll.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI;
               String next = lore.get(line + 1).getString();
               Intrinsics.checkNotNullExpressionValue(next, "getString(...)");
               if (StringsKt.contains(nextFormatter.a(next), "Gemstones", false)) {
                  bonus = amount;
                  break;
               }
            }
         }
      }
      llIIlIIIlIlIlIIIllIlIlllllllllIllIlIlIIIlIlIllIllIIIllIIlllllIIllIlIIlIllllIlIllIlllI = bonus == null ? 0.0 : bonus.doubleValue();

      var current = IlllllIllIlIIlIllllIlIlIIlIIllIlIIlIIllIlllllllllIlIIlIIlIlIlIIIllIlIllllIIIlIIlllIIl;
      Function0<Double> supplier = null;
      if (current != null) {
         IIllIIIlIllllIlIlIIIlIIIlIIIlIIllIIllIIlIllIIIIlIlIIllIIllIIllllIlIIllIIIIIIllIllIlll formatter = IIllIIIlIllllIlIlIIIlIIIlIIIlIIllIIllIIlIllIIIIlIlIIllIIllIIllllIlIIllIIIIIIllIllIlll.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI;
         String hover = current.a().getHoverName().getString();
         Intrinsics.checkNotNullExpressionValue(hover, "getString(...)");
         if (!StringsKt.contains(formatter.a(hover), "Heated", false)) {
            supplier = lIIllIlIIllIIIlIIlIIlIIllIIllIIIllIIIlIlIIlIlIlIlIlIllIllIlIIlIIIllIlIIIlIIlIIlIIIlII::I;
         } else {
            var type = IlIllIIllIIIlllIlIIlIlIIIIIIlIIlIIlllIIIlIllIllllIlIIlIIlllIIIllIllIllIIlIIIlllllIllI.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.f(current.a());
            supplier = type == null ? lIIllIlIIllIIIlIIlIIlIIllIIllIIIllIIIlIlIIlIlIlIlIlIllIllIlIIlIIIllIlIIIlIIlIIlIIIlII::J : () -> a(type);
         }
      }
      IllIlllIlIIlIlIllIlllIlIlIIIIIIIllllllIIIIIllIIIlIlIllllIlllIllIllllIllllIlllllIllIIl = supplier != null ? supplier : lIIllIlIIllIIIlIIlIIlIIllIIllIIIllIIIlIlIIlIlIlIlIlIllIllIlIIlIIIllIlIIIlIIlIIlIIIlII::K;
   }

   @NotNull
   public final ArrayList<Entity> E() {
      ArrayList<Entity> var2 = new ArrayList<Entity>();
      for (Entity var9 : this.a().level.entitiesForRendering()) {
         if (llllIIlIIIIlIIllIIIIIllIlIlIllIlIllllIlllIIlIllIIlIIIIllllllIllllIIllIIlIIlIlllIlllll.contains(Reflection.getOrCreateKotlinClass(var9.getClass()))) {
            var2.add(var9);
         } else if (!(var9 instanceof net.minecraft.world.entity.decoration.ArmorStand) && var9.getDisplayName() != null) {
            boolean var16 = false;
            for (String var15 : llIlIIllIIllIIlIIlIlIlIIlIlllIlIlIIIIllIlllIlIllIIlIIIIIIIlIIllllIIIIlIIllIlIIIIIllll) {
               if (me.octo.client.utils.IIllIIIlIllllIlIlIIIlIIIlIIIlIIllIIllIIlIllIIIIlIlIIllIIllIIllllIlIIllIIIIIIllIllIlll.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.a(var9.getDisplayName().getString()).contains(var15)) {
                  var16 = true;
                  break;
               }
            }
            if (var16) {
               var2.add(var9);
            }
         }
      }
      return new ArrayList<Entity>(var2);
   }

   @NotNull
   public final ArrayList<Entity> F() {
      ArrayList<Entity> var2 = new ArrayList<Entity>();
      for (Entity var9 : this.a().level.entitiesForRendering()) {
         if (var9 instanceof RemotePlayer) {
            String var11 = ((RemotePlayer)var9).getName().getString();
            if (var11.contains("Golden Goblin") || var11.contains("Diamond Goblin")) {
               var2.add(var9);
            }
         }
      }
      return new ArrayList<Entity>(var2);
   }

   @Nullable
   public final Integer G() {
      Regex var2 = new Regex("\\b([1-9][0-9]?)\\b");
      ArrayList<kotlin.Pair<Integer, Integer>> var3 = new ArrayList<>();
      var var4 = this.a().player;
      if (var4 == null) {
         return null;
      }
      var var5 = var4.getInventory();
      for (int var6 = 0; var6 < 9; var6++) {
         var var7 = var5.getItem(var6);
         if (var7.isEmpty()) {
            continue;
         }
         for (Component var12 : me.octo.client.utils.player.IlIllIIllIIIlllIlIIlIlIIIIIIlIIlIIlllIIIlIllIllllIlIIlIIlllIIIllIllIllIIlIIIlllllIllI.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.d(var7)) {
            String var13 = me.octo.client.utils.IIllIIIlIllllIlIlIIIlIIIlIIIlIIllIIllIIlIllIIIIlIlIIllIIllIIllllIlIIllIIIIIIllIllIlll.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.a(var12.getString());
            if (!var13.contains("Mining Wisdom:")) {
               continue;
            }
            MatchResult var14 = var2.find(var13, 0);
            if (var14 == null) {
               continue;
            }
            String var15 = var14.getValue();
            if (var15 == null) {
               continue;
            }
            Integer var16 = StringsKt.toIntOrNull(var15);
            if (var16 == null) {
               continue;
            }
            var3.add(new kotlin.Pair<>(var6, var16));
         }
      }
      if (var3.isEmpty()) {
         return IlllllIllIlIIlIllllIlIlIIlIIllIlIIlIIllIlllllllllIlIIlIIlIlIlIIIllIlIllllIIIlIIlllIIl != null ? IlllllIllIlIIlIllllIlIlIIlIIllIlIIlIIllIlllllllllIlIIlIIlIlIlIIIllIlIllllIIIlIIlllIIl.b() : me.octo.client.utils.player.IllIIlIIIIlIIIlIlIlllllIIIIlllllIlIllIllIIllIIlllIllllIIIlIIIllIIlIIIIllIlIlIIIlllIll.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.K();
      }
      Iterator<kotlin.Pair<Integer, Integer>> var17 = var3.iterator();
      if (!var17.hasNext()) {
         return null;
      }
      kotlin.Pair<Integer, Integer> var18 = var17.next();
      int var19 = var18.getSecond();
      while (var17.hasNext()) {
         kotlin.Pair<Integer, Integer> var20 = var17.next();
         int var21 = var20.getSecond();
         if (var19 < var21) {
            var18 = var20;
            var19 = var21;
         }
      }
      return var18.getFirst();
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   public final void a(int var1, boolean var2) {
      label22: {
         int[] var3 = IIlIIIIlIIIIlllllIlIIlIIllIIlIIllllIlllIlIIlIIlIllIIIIlIlIllIlIIlIlIlIIlIIIIlllIIlIIl.c();
         if (var2) {
            llIllIllllIllIllIIllllIIIIlIlIIIlIIlIIllIIIlIlllIIIIlllllllllIIIlIlllllllIIIllIIlIlll var4 = new llIllIllllIllIllIIllllIIIIlIlIIIlIIlIIllIIIlIlllIIIIlllllllllIIIlIlllllllIIIllIIlIlll(
               0.0, 1, null
            );

            try {
               llIlllllIIlllIllllIllIIIlllIIIIlllIIlIlIlIllIlIllIIIlIlllIlIIllllIlIIlIlIIlllIllIIIII.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl
                  .a(() -> a(var4), 16777215, var1);
               if (var3 != null) {
                  break label22;
               }
            } catch (ConcurrentModificationException var7) {
               throw (RuntimeException)a(var7);
            }
         }

         try {
            llIlllllIIlllIllllIllIIIlllIIIIlllIIlIlIlIllIlIllIIIlIlllIlIIllllIlIIlIlIIlllIllIIIII.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl
               .a(lIIllIlIIllIIIlIIlIIlIIllIIllIIIllIIIlIlIIlIlIlIlIlIllIllIlIIlIIIllIlIIIlIIlIIlIIIlII::L, 16777215, var1);
         } catch (ConcurrentModificationException var6) {
            throw (RuntimeException)a(var6);
         }
      }

      try {
         ;
      } catch (ConcurrentModificationException var5) {
         throw (RuntimeException)a(var5);
      }
   }

   public final void b(int var1) {
      llIlllllIIlllIllllIllIIIlllIIIIlllIIlIlIlIllIlIllIIIlIlllIlIIllllIlIIlIlIIlllIllIIIII.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl
         .a(lIIllIlIIllIIIlIIlIIlIIllIIllIIIllIIIlIlIIlIlIlIlIlIllIllIlIIlIIIllIlIIIlIIlIIlIIIlII::M, 16777215, var1);
   }

   public final void c(int var1) {
      llIlllllIIlllIllllIllIIIlllIIIIlllIIlIlIlIllIlIllIIIlIlllIlIIllllIlIIlIlIIlllIllIIIII.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl
         .a(lIIllIlIIllIIIlIIlIIlIIllIIllIIIllIIIlIlIIlIlIlIlIlIllIllIlIIlIIIllIlIIIlIIlIIlIIIlII::N, 16777215, var1);
   }

   public final void d(int var1) {
      llIlllllIIlllIllllIllIIIlllIIIIlllIIlIlIlIllIlIllIIIlIlllIlIIllllIlIIlIlIIlllIllIIIII.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl
         .a(lIIllIlIIllIIIlIIlIIlIIllIIllIIIllIIIlIlIIlIlIlIlIlIllIllIlIIlIIIllIlIIIlIIlIIlIIIlII::O, 16777215, var1);
   }

   public final void e(int var1) {
      llIlllllIIlllIllllIllIIIlllIIIIlllIIlIlIlIllIlIllIIIlIlllIlIIllllIlIIlIlIIlllIllIIIII.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl
         .a(lIIllIlIIllIIIlIIlIIlIIllIIllIIIllIIIlIlIIlIlIlIlIlIllIllIlIIlIIIllIlIIIlIIlIIlIIIlII::P, 16777215, var1);
   }

   public final void f(int var1) {
      llIlllllIIlllIllllIllIIIlllIIIIlllIIlIlIlIllIlIllIIIlIlllIlIIllllIlIIlIlIIlllIllIIIII.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl
         .a(lIIllIlIIllIIIlIIlIIlIIllIIllIIIllIIIlIlIIlIlIlIlIlIllIllIlIIlIIIllIlIIIlIIlIIlIIIlII::Q, 16777215, var1);
   }

   public final void g(int var1) {
      llIlllllIIlllIllllIllIIIlllIIIIlllIIlIlIlIllIlIllIIIlIlllIlIIllllIlIIlIlIIlllIllIIIII.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl
         .a(lIIllIlIIllIIIlIIlIIlIIllIIllIIIllIIIlIlIIlIlIlIlIlIllIllIlIIlIIIllIlIIIlIIlIIlIIIlII::R, 16777215, var1);
   }

   public final void h(int var1) {
      llIlllllIIlllIllllIllIIIlllIIIIlllIIlIlIlIllIlIllIIIlIlllIlIIllllIlIIlIlIIlllIllIIIII.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl
         .a(lIIllIlIIllIIIlIIlIIlIIllIIllIIIllIIIlIlIIlIlIlIlIlIllIllIlIIlIIIllIlIIIlIIlIIlIIIlII::S, 16777215, var1);
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   public final void b(int var1, boolean var2) {
      label22: {
         int[] var3 = IIlIIIIlIIIIlllllIlIIlIIllIIlIIllllIlllIlIIlIIlIllIIIIlIlIllIlIIlIlIlIIlIIIIlllIIlIIl.c();
         if (var2) {
            llIllIllllIllIllIIllllIIIIlIlIIIlIIlIIllIIIlIlllIIIIlllllllllIIIlIlllllllIIIllIIlIlll var4 = new llIllIllllIllIllIIllllIIIIlIlIIIlIIlIIllIIIlIlllIIIIlllllllllIIIlIlllllllIIIllIIlIlll(
               0.0, 1, null
            );

            try {
               llIlllllIIlllIllllIllIIIlllIIIIlllIIlIlIlIllIlIllIIIlIlllIlIIllllIlIIlIlIIlllIllIIIII.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl
                  .a(() -> b(var4), 16777215, var1);
               if (var3 != null) {
                  break label22;
               }
            } catch (ConcurrentModificationException var7) {
               throw (RuntimeException)a(var7);
            }
         }

         try {
            llIlllllIIlllIllllIllIIIlllIIIIlllIIlIlIlIllIlIllIIIlIlllIlIIllllIlIIlIlIIlllIllIIIII.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl
               .a(lIIllIlIIllIIIlIIlIIlIIllIIllIIIllIIIlIlIIlIlIlIlIlIllIllIlIIlIIIllIlIIIlIIlIIlIIIlII::T, 16777215, var1);
         } catch (ConcurrentModificationException var6) {
            throw (RuntimeException)a(var6);
         }
      }

      try {
         ;
      } catch (ConcurrentModificationException var5) {
         throw (RuntimeException)a(var5);
      }
   }

   public final void a(int var1, int var2) {
      llIlllllIIlllIllllIllIIIlllIIIIlllIIlIlIlIllIlIllIIIlIlllIlIIllllIlIIlIlIIlllIllIIIII.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl
         .a(lIIllIlIIllIIIlIIlIIlIIllIIllIIIllIIIlIlIIlIlIlIlIlIllIllIlIIlIIIllIlIIIlIIlIIlIIIlII::U, 16777215, var1);
      llIlllllIIlllIllllIllIIIlllIIIIlllIIlIlIlIllIlIllIIIlIlllIlIIllllIlIIlIlIIlllIllIIIII.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl
         .a(lIIllIlIIllIIIlIIlIIlIIllIIllIIIllIIIlIlIIlIlIlIlIlIllIllIlIIlIIIllIlIIIlIIlIIlIIIlII::V, 16777215, var1);
      llIlllllIIlllIllllIllIIIlllIIIIlllIIlIlIlIllIlIllIIIlIlllIlIIllllIlIIlIlIIlllIllIIIII.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl
         .a(() -> t(var2), 16777215, var1);
      llIlllllIIlllIllllIllIIIlllIIIIlllIIlIlIlIllIlIllIIIlIlllIlIIllllIlIIlIlIIlllIllIIIII.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl
         .a(() -> u(var2), 16777215, var1);
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   public final void c(int var1, boolean var2) {
      label22: {
         int[] var3 = IIlIIIIlIIIIlllllIlIIlIIllIIlIIllllIlllIlIIlIIlIllIIIIlIlIllIlIIlIlIlIIlIIIIlllIIlIIl.c();
         if (var2) {
            llIllIllllIllIllIIllllIIIIlIlIIIlIIlIIllIIIlIlllIIIIlllllllllIIIlIlllllllIIIllIIlIlll var4 = new llIllIllllIllIllIIllllIIIIlIlIIIlIIlIIllIIIlIlllIIIIlllllllllIIIlIlllllllIIIllIIlIlll(
               0.0, 1, null
            );

            try {
               llIlllllIIlllIllllIllIIIlllIIIIlllIIlIlIlIllIlIllIIIlIlllIlIIllllIlIIlIlIIlllIllIIIII.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl
                  .a(() -> c(var4), 16777215, var1);
               if (var3 != null) {
                  break label22;
               }
            } catch (ConcurrentModificationException var7) {
               throw (RuntimeException)a(var7);
            }
         }

         try {
            llIlllllIIlllIllllIllIIIlllIIIIlllIIlIlIlIllIlIllIIIlIlllIlIIllllIlIIlIlIIlllIllIIIII.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl
               .a(lIIllIlIIllIIIlIIlIIlIIllIIllIIIllIIIlIlIIlIlIlIlIlIllIllIlIIlIIIllIlIIIlIIlIIlIIIlII::W, 16777215, var1);
         } catch (ConcurrentModificationException var6) {
            throw (RuntimeException)a(var6);
         }
      }

      try {
         ;
      } catch (ConcurrentModificationException var5) {
         throw (RuntimeException)a(var5);
      }
   }

   public final void i(int var1) {
      llIlllllIIlllIllllIllIIIlllIIIIlllIIlIlIlIllIlIllIIIlIlllIlIIllllIlIIlIlIIlllIllIIIII.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl
         .a(lIIllIlIIllIIIlIIlIIlIIllIIllIIIllIIIlIlIIlIlIlIlIlIllIllIlIIlIIIllIlIIIlIIlIIlIIIlII::X, 16777215, var1);
   }

   public final void j(int var1) {
      llIlllllIIlllIllllIllIIIlllIIIIlllIIlIlIlIllIlIllIIIlIlllIlIIllllIlIIlIlIIlllIllIIIII.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl
         .a(lIIllIlIIllIIIlIIlIIlIIllIIllIIIllIIIlIlIIlIlIlIlIlIllIllIlIIlIIIllIlIIIlIIlIIlIIIlII::Y, 16777215, var1);
   }

   public final void k(int var1) {
      llIlllllIIlllIllllIllIIIlllIIIIlllIIlIlIlIllIlIllIIIlIlllIlIIllllIlIIlIlIIlllIllIIIII.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl
         .a(lIIllIlIIllIIIlIIlIIlIIllIIllIIIllIIIlIlIIlIlIlIlIlIllIllIlIIlIIIllIlIIIlIIlIIlIIIlII::Z, 16777215, var1);
   }

   public final void l(int var1) {
      llIlllllIIlllIllllIllIIIlllIIIIlllIIlIlIlIllIlIllIIIlIlllIlIIllllIlIIlIlIIlllIllIIIII.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl
         .a(lIIllIlIIllIIIlIIlIIlIIllIIllIIIllIIIlIlIIlIlIlIlIlIllIllIlIIlIIIllIlIIIlIIlIIlIIIlII::aa, 16777215, var1);
   }

   public final void m(int var1) {
      llIlllllIIlllIllllIllIIIlllIIIIlllIIlIlIlIllIlIllIIIlIlllIlIIllllIlIIlIlIIlllIllIIIII.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl
         .a(lIIllIlIIllIIIlIIlIIlIIllIIllIIIllIIIlIlIIlIlIlIlIlIllIllIlIIlIIIllIlIIIlIIlIIlIIIlII::ab, 16777215, var1);
   }

   public final void n(int var1) {
      llIlllllIIlllIllllIllIIIlllIIIIlllIIlIlIlIllIlIllIIIlIlllIlIIllllIlIIlIlIIlllIllIIIII.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl
         .a(lIIllIlIIllIIIlIIlIIlIIllIIllIIIllIIIlIlIIlIlIlIlIlIllIllIlIIlIIIllIlIIIlIIlIIlIIIlII::ac, 16777215, var1);
   }

   public final void o(int var1) {
      llIlllllIIlllIllllIllIIIlllIIIIlllIIlIlIlIllIlIllIIIlIlllIlIIllllIlIIlIlIIlllIllIIIII.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl
         .a(lIIllIlIIllIIIlIIlIIlIIllIIllIIIllIIIlIlIIlIlIlIlIlIllIllIlIIlIIIllIlIIIlIIlIIlIIIlII::ad, 16777215, var1);
   }

   public final void p(int var1) {
      llIlllllIIlllIllllIllIIIlllIIIIlllIIlIlIlIllIlIllIIIlIlllIlIIllllIlIIlIlIIlllIllIIIII.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl
         .a(lIIllIlIIllIIIlIIlIIlIIllIIllIIIllIIIlIlIIlIlIlIlIlIllIllIlIIlIIIllIlIIIlIIlIIlIIIlII::ae, 16777215, var1);
   }

   public final void q(int var1) {
      llIlllllIIlllIllllIllIIIlllIIIIlllIIlIlIlIllIlIllIIIlIlllIlIIllllIlIIlIlIIlllIllIIIII.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl
         .a(lIIllIlIIllIIIlIIlIIlIIllIIllIIIllIIIlIlIIlIlIlIlIlIllIllIlIIlIIIllIlIIIlIIlIIlIIIlII::af, 16777215, var1);
   }

   public final void r(int var1) {
      llIlllllIIlllIllllIllIIIlllIIIIlllIIlIlIlIllIlIllIIIlIlllIlIIllllIlIIlIlIIlllIllIIIII.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl
         .a(lIIllIlIIllIIIlIIlIIlIIllIIllIIIllIIIlIlIIlIlIlIlIlIllIllIlIIlIIIllIlIIIlIIlIIlIIIlII::ag, 16777215, var1);
   }

   public final void s(int var1) {
      llIlllllIIlllIllllIllIIIlllIIIIlllIIlIlIlIllIlIllIIIlIlllIlIIllllIlIIlIlIIlllIllIIIII.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl
         .a(lIIllIlIIllIIIlIIlIIlIIllIIllIIIllIIIlIlIIlIlIlIlIlIllIllIlIIlIIIllIlIIIlIIlIIlIIIlII::ah, 16777215, var1);
   }

   private static final double H() {
      return 0.0;
   }

   private static final Unit a(JsonBuilder var0) {
      short var10001 = 31518;
      short var10002 = 14554;
      Intrinsics.checkNotNullParameter(var0, "$this$Json");
      var0.setIgnoreUnknownKeys(true);
      var0.setCoerceInputValues(true);
      return Unit.INSTANCE;
   }

   private static final double I() {
      return 0.0;
   }

   private static final double J() {
      return 0.0;
   }

   private static final double a(
      me.octo.client.utils.player.IlIllIIllIIIlllIlIIlIlIIIIIIlIIlIIlllIIIlIllIllllIlIIlIIlllIIIllIllIllIIlIIIlllllIllI.IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll param0
   ) {
      int[] guard = IIlIIIIlIIIIlllllIlIIlIIllIIlIIllllIlllIlIIlIIlIllIIIIlIlIllIlIIlIlIlIIlIIIIlllIIlIIl.c();
      int mapped = lIIllIlIIllIIIlIIlIIlIIllIIllIIIllIIIlIlIIlIlIlIlIlIllIllIlIIlIIIllIlIIIlIIlIIlIIIlII$llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII[param0.ordinal()];
      if (guard == null) {
         return mapped * 1.0;
      }
      return switch (mapped) {
         case 1 -> IllllIIIIIlllIIllIIIIIllIlIllllIIIIllIlIlIIllIIIlllllIIIIIIIIlIIlIlIIIIIlIllIIIlIlIlI.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.h() * 1.0;
         case 2 -> IllllIIIIIlllIIllIIIIIllIlIllllIIIIllIlIlIIllIIIlllllIIIIIIIIlIIlIlIIIIIlIllIIIlIlIlI.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.h() * 1.4;
         case 3 -> IllllIIIIIlllIIllIIIIIllIlIllllIIIIllIlIlIIllIIIlllllIIIIIIIIlIIlIlIIIIIlIllIIIlIlIlI.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.h() * 1.8;
         case 4 -> IllllIIIIIlllIIllIIIIIllIlIllllIIIIllIlIlIIllIIIlllllIIIIIIIIlIIlIlIIIIIlIllIIIlIlIlI.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.h() * 2.2;
         case 5 -> IllllIIIIIlllIIllIIIIIllIlIllllIIIIllIlIlIIllIIIlllllIIIIIIIIlIIlIlIIIIIlIllIIIlIlIlI.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.h() * 2.8;
         case 6 -> IllllIIIIIlllIIllIIIIIllIlIllllIIIIllIlIlIIllIIIlllllIIIIIIIIlIIlIlIIIIIlIllIIIlIlIlI.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.h() * 3.4;
         case 7 -> IllllIIIIIlllIIllIIIIIllIlIllllIIIIllIlIlIIllIIIlllllIIIIIIIIlIIlIlIIIIIlIllIIIlIlIlI.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.h() * 4.0;
         default -> 0.0;
      };
   }

   private static final boolean a(List<? extends Component> param0) {
      int[] guard = IIlIIIIlIIIIlllllIlIIlIIllIIlIIllllIlllIlIIlIIlIllIIIIlIlIllIlIIlIlIlIIlIIIIlllIIlIIl.c();
      Iterable<? extends Component> lines = param0;
      if (guard != null && lines instanceof Collection<?> collection && collection.isEmpty()) {
         return false;
      }
      for (Component component : lines) {
         IIllIIIlIllllIlIlIIIlIIIlIIIlIIllIIllIIlIllIIIIlIlIIllIIllIIllllIlIIllIIIIIIllIllIlll formatter = IIllIIIlIllllIlIlIIIlIIIlIIIlIIllIIllIIlIllIIIIlIlIIllIIllIIllllIlIIllIIIIIIllIllIlll.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI;
         String raw = component.getString();
         Intrinsics.checkNotNullExpressionValue(raw, "getString(...)");
         boolean match = StringsKt.contains(formatter.a(raw), "Blue Cheese", false);
         // The original back edge at 158 rechecks the same match on a null guard.
         while (match) {
            if (guard != null) {
               return true;
            }
         }
      }
      return false;
   }

   private static final int b(List<? extends Component> var0) {
      Object var10000 = IIlIIIIlIIIIlllllIlIIlIIllIIlIIllllIlllIlIIlIIlIllIIIIlIlIllIlIIlIlIlIIlIIIIlllIIlIIl.c();
      Iterator var2 = var0.iterator();
      Object var1 = var10000;

      label32:
      while (var2.hasNext()) {
         var10000 = var2.next();

         do {
            Component var3 = (Component)(Object)var10000;
            IIllIIIlIllllIlIlIIIlIIIlIIIlIIllIIllIIlIllIIIIlIlIIllIIllIIllllIlIIllIIIIIIllIllIlll var8 = IIllIIIlIllllIlIlIIIlIIIlIIIlIIllIIllIIlIllIIIIlIlIIllIIllIIllllIlIIllIIIIIIllIllIlll.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI;
            String var10001 = var3.getString();
            short var10003 = 31493;
            short var10004 = -14693;
            Intrinsics.checkNotNullExpressionValue(var10001, "getString(...)");
            String var4 = var8.a(var10001);
            MatchResult var5 = (IlIIlllIllIIlIlllIlIIlIIlIIIlllIIIllIlIllllllIlllIIIIIIlIlIIIIllIIlllIIlIlIIIIlllllII).find( var4, 0);
            if (var5 == null) {
               continue label32;
            }

            var10000 = StringsKt.toIntOrNull(StringsKt.replace((String)var5.getGroupValues().get(1), ",", "", false));
         } while (var1 == null);

         try {
            if (var10000 != null) {
               return ((Integer)var10000).intValue();
            }
         } catch (ConcurrentModificationException var6) {
            throw (RuntimeException)a(var6);
         }

         return 0;
      }

      return 0;
   }

   private static final double K() {
      return 0.0;
   }

   private static final String a(llIllIllllIllIllIIllllIIIIlIlIIIlIIlIIllIIIlIlllIIIIlllllllllIIIlIlllllllIIIllIIlIlll var0) {
      String var10000 = IlIIIllIllIIIIIIIIllIIIIIlIlIIIlIllIlllIlIlIlIIIllIlIIIlIIlIlIllIllIIlllIlllIllllIlIl.a(
         Long.valueOf(Math.round(var0.a(IIIIIlIIIlIIIIlIllllIIIIIIIlllIlllIIIlIlIllllllIIIllIIIllIIIlIllIIIllIlIlIIlIIIllIlII.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.e())))
      );
      short var10001 = 31586;
      short var10002 = 6583;
      return "Mithril Powder Gained: " + var10000;
   }

   private static final String L() {
      String var10000 = IlIIIllIllIIIIIIIIllIIIIIlIlIIIlIllIlllIlIlIlIIIllIlIIIlIIlIlIllIllIIlllIlllIllllIlIl.a(
         Double.valueOf(
            IIIIIlIIIlIIIIlIllllIIIIIIIlllIlllIIIlIlIllllllIIIllIIIllIIIlIllIIIllIlIlIIlIIIllIlII.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl
               .e()
         )
      );
      short var10001 = 31510;
      short var10002 = 9179;
      return "Mithril Powder Gained: " + var10000;
   }

   private static final String M() {
      String var10000 = IlIIIllIllIIIIIIIIllIIIIIlIlIIIlIllIlllIlIlIlIIIllIlIIIlIIlIlIllIllIIlllIlllIllllIlIl.a(
         Double.valueOf(
            IIIIIlIIIlIIIIlIllllIIIIIIIlllIlllIIIlIlIllllllIIIllIIIllIIIlIllIIIllIlIlIIlIIIllIlII.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl
               .d()
         )
      );
      short var10001 = 31499;
      short var10002 = 10259;
      return "Gemstone Powder Gained: " + var10000;
   }

   private static final String N() {
      String var10000 = IlIIIllIllIIIIIIIIllIIIIIlIlIIIlIllIlllIlIlIlIIIllIlIIIlIIlIlIllIllIIlllIlllIllllIlIl.a(
         Double.valueOf(
            IIIIIlIIIlIIIIlIllllIIIIIIIlllIlllIIIlIlIllllllIIIllIIIllIIIlIllIIIllIlIlIIlIIIllIlII.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl
               .f()
         )
      );
      short var10001 = 31490;
      short var10002 = -8743;
      return "Glacite Powder Gained: " + var10000;
   }

   private static final String O() {
      short var10001 = 31594;
      short var10002 = -5691;
      String var10000 = IlIIIllIllIIIIIIIIllIIIIIlIlIIIlIllIlllIlIlIlIIIllIlIIIlIIlIlIllIllIIlllIlllIllllIlIl.a(
         IlllllllIlIIIlIlIIIlIIllIllIIIlllIlllIIIlIlIlIIIlIlIlIIlIlllIIlIllIlIlIlIlIllIllIllII.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl
            .b("glacitePowder")
      );
      var10001 = 31562;
      var10002 = -7513;
      return "Glacite Powder / hr: " + var10000;
   }

   private static final String P() {
      short var10001 = 31489;
      short var10002 = -22152;
      String var10000 = IlIIIllIllIIIIIIIIllIIIIIlIlIIIlIllIlllIlIlIlIIIllIlIIIlIIlIlIllIllIIlllIlllIllllIlIl.a(
         IlllllllIlIIIlIlIIIlIIllIllIIIlllIlllIIIlIlIlIIIlIlIlIIlIlllIIlIllIlIlIlIlIllIllIllII.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl
            .b("mithrilPowder")
      );
      var10001 = 31587;
      var10002 = 25489;
      return "Mithril Powder / hr: " + var10000;
   }

   private static final String Q() {
      short var10001 = 31549;
      short var10002 = 11305;
      String var10000 = IlIIIllIllIIIIIIIIllIIIIIlIlIIIlIllIlllIlIlIlIIIllIlIIIlIIlIlIllIllIIlllIlllIllllIlIl.a(
         IlllllllIlIIIlIlIIIlIIllIllIIIlllIlllIIIlIlIlIIIlIlIlIIlIlllIIlIllIlIlIlIlIllIllIllII.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl
            .b("gemstonePowder")
      );
      var10001 = 31511;
      var10002 = 29249;
      return "Gemstone Powder / hr: " + var10000;
   }

   private static final String R() {
      String var10000 = IlIIIllIllIIIIIIIIllIIIIIlIlIIIlIllIlllIlIlIlIIIllIlIIIlIIlIlIllIllIIlllIlllIllllIlIl.a(
         Double.valueOf(
            IIlIIIllllIIlIlIlIllIIlIIlIllIllllIIllIlIIIllllIIllIlIIllllIlllIIIlllIIIIIIIIIIIlIIll.IIIllIIlIIlllllIlIlIIIIllIIIIlIlIlllIlIlIlIlIIlIIIlIIllIllIIIIIllllllIlIlIIIIIIIlllll
               .b()
         )
      );
      short var10001 = 31546;
      short var10002 = 12563;
      return "Efficiency: " + var10000 + "%";
   }

   private static final String S() {
      short var10001 = 31599;
      short var10002 = -359;
      String var10000 = IlIIIllIllIIIIIIIIllIIIIIlIlIIIlIllIlllIlIlIlIIIllIlIIIlIIlIlIllIllIIlllIlllIllllIlIl.a(
         IlllllllIlIIIlIlIIIlIIllIllIIIlllIlllIIIlIlIlIIIlIlIlIIlIlllIIlIllIlIlIlIlIllIllIllII.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl
            .b("miningXp")
      );
      var10001 = 31610;
      var10002 = -9740;
      return "Mining XP / hr: " + var10000;
   }

   private static final String b(llIllIllllIllIllIIllllIIIIlIlIIIlIIlIIllIIIlIlllIIIIlllllllllIIIlIlllllllIIIllIIlIlll var0) {
      String var10000 = IlIIIllIllIIIIIIIIllIIIIIlIlIIIlIllIlllIlIlIlIIIllIlIIIlIIlIlIllIllIIlllIlllIllllIlIl.a(
         Long.valueOf(Math.round(var0.a(lIIllIlIlllIlIIIIIIIIlIllllIlIlIIlllIllIIIlIllIIlIIlIIlIlIlIIIIlIIIlllIIIlIlIIIIlllIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.c())))
      );
      short var10001 = 31574;
      short var10002 = 25252;
      return "Mining XP Gained: " + var10000;
   }

   private static final String T() {
      String var10000 = IlIIIllIllIIIIIIIIllIIIIIlIlIIIlIllIlllIlIlIlIIIllIlIIIlIIlIlIllIllIIlllIlllIllllIlIl.a(
         Double.valueOf(
            lIIllIlIlllIlIIIIIIIIlIllllIlIlIIlllIllIIIlIllIIlIIlIIlIlIlIIIIlIIIlllIIIlIlIIIIlllIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl
               .c()
         )
      );
      short var10001 = 31568;
      short var10002 = -23904;
      return "Mining XP Gained: " + var10000;
   }

   private static final String U() {
      String var10000 = IlIIIllIllIIIIIIIIllIIIIIlIlIIIlIllIlllIlIlIlIIIllIlIIIlIIlIlIllIllIIlllIlllIllllIlIl.a(
         Integer.valueOf(IllllIIIIIlllIIllIIIIIllIlIllllIIIIllIlIlIIllIIIlllllIIIIIIIIlIIlIlIIIIIlIllIIIlIlIlI.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.y())
      );
      short var10001 = 31567;
      short var10002 = -6410;
      return "Commissions Completed: " + var10000;
   }

   private static final String V() {
      short var10001 = 31491;
      short var10002 = -17042;
      String var10000 = IlIIIllIllIIIIIIIIllIIIIIlIlIIIlIllIlllIlIlIlIIIllIlIIIlIIlIlIllIllIIlllIlllIllllIlIl.a(
         IlllllllIlIIIlIlIIIlIIllIllIIIlllIlllIIIlIlIlIIIlIlIlIIlIlllIIlIllIlIlIlIlIllIllIllII.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl
            .b("commissions")
      );
      var10001 = 31588;
      var10002 = 17530;
      return "Commissions / hr: " + var10000;
   }

   private static final String t(int var0) {
      String var10000 = IlIIIllIllIIIIIIIIllIIIIIlIlIIIlIllIlllIlIlIlIIIllIlIIIlIIlIlIllIllIIlllIlllIllllIlIl.a(
         Integer.valueOf(IllllIIIIIlllIIllIIIIIllIlIllllIIIIllIlIlIIllIIIlllllIIIIIIIIlIIlIlIIIIIlIllIIIlIlIlI.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.y() * var0)
      );
      short var10001 = 31515;
      short var10002 = -8614;
      return "HOTM XP gained: " + var10000;
   }

   private static final String u(int param0) {
      int[] guard = IIlIIIIlIIIIlllllIlIIlIIllIIlIIllllIlllIlIIlIIlIllIIIIlIlIllIlIIlIlIlIIlIIIIlllIIlIIl.c();
      String var3 = null;
      if (guard != null) {
         Number var2;
         try {
            var2 = IlllllllIlIIIlIlIIIlIIllIllIIIlllIlllIIIlIlIlIIIlIlIlIIlIlllIIlIllIlIlIlIlIllIllIllII.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.a("commissions");
         } catch (ConcurrentModificationException error) {
            throw (RuntimeException)a(error);
         }
         if (var2 != null) {
            double rate = var2.doubleValue();
            try {
               var3 = IlIIIllIllIIIIIIIIllIIIIIlIlIIIlIllIlllIlIlIlIIIllIlIIIlIIlIlIllIllIIlllIlllIllllIlIl.a(Long.valueOf((long)(rate * param0)));
            } catch (ConcurrentModificationException error) {
               throw (RuntimeException)a(error);
            }
         }
      }
      return "HOTM XP / hr: " + (var3 != null ? var3 : "Calculating...");
   }

   private static final String c(llIllIllllIllIllIIllllIIIIlIlIIIlIIlIIllIIIlIlllIIIIlllllllllIIIlIlllllllIIIllIIlIlll var0) {
      String var10000 = IlIIIllIllIIIIIIIIllIIIIIlIlIIIlIllIlllIlIlIlIIIllIlIIIlIIlIlIllIllIIlllIlllIllllIlIl.a(
         Long.valueOf(Math.round(var0.a(IllllIIIIIlllIIllIIIIIllIlIllllIIIIllIlIlIIllIIIlllllIIIIIIIIlIIlIlIIIIIlIllIIIlIlIlI.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.l())))
      );
      short var10001 = 31543;
      short var10002 = 145;
      return "Mithril Blocks Mined: " + var10000;
   }

   private static final String W() {
      String var10000 = IlIIIllIllIIIIIIIIllIIIIIlIlIIIlIllIlllIlIlIlIIIllIlIIIlIIlIlIllIllIIlllIlllIllllIlIl.a(
         Integer.valueOf(IllllIIIIIlllIIllIIIIIllIlIllllIIIIllIlIlIIllIIIlllllIIIIIIIIlIIlIlIIIIIlIllIIIlIlIlI.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.l())
      );
      short var10001 = 31520;
      short var10002 = 25637;
      return "Mithril Blocks Mined: " + var10000;
   }

   private static final String X() {
      String var10000 = IlIIIllIllIIIIIIIIllIIIIIlIlIIIlIllIlllIlIlIlIIIllIlIIIlIIlIlIllIllIIlllIlllIllllIlIl.a(
         Integer.valueOf(IllllIIIIIlllIIllIIIIIllIlIllllIIIIllIlIlIIllIIIlllllIIIIIIIIlIIlIlIIIIIlIllIIIlIlIlI.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.k())
      );
      short var10001 = 31545;
      short var10002 = -15928;
      return "Titanium Blocks Mined: " + var10000;
   }

   private static final String Y() {
      String var10000 = IlIIIllIllIIIIIIIIllIIIIIlIlIIIlIllIlllIlIlIlIIIllIlIIIlIIlIlIllIllIIlllIlllIllllIlIl.a(
         Integer.valueOf(IllllIIIIIlllIIllIIIIIllIlIllllIIIIllIlIlIIllIIIlllllIIIIIIIIlIIlIlIIIIIlIllIIIlIlIlI.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.m())
      );
      short var10001 = 31606;
      short var10002 = -11673;
      return "Gemstone Blocks Mined: " + var10000;
   }

   private static final String Z() {
      String var10000 = IlIIIllIllIIIIIIIIllIIIIIlIlIIIlIllIlllIlIlIlIIIllIlIIIlIIlIlIllIllIIlllIlllIllllIlIl.a(
         Integer.valueOf(IllllIIIIIlllIIllIIIIIllIlIllllIIIIllIlIlIIllIIIlllllIIIIIIIIlIIlIlIIIIIlIllIIIlIlIlI.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.o())
      );
      short var10001 = 31602;
      short var10002 = 19593;
      return "Tungsten Blocks Mined: " + var10000;
   }

   private static final String aa() {
      String var10000 = IlIIIllIllIIIIIIIIllIIIIIlIlIIIlIllIlllIlIlIlIIIllIlIIIlIIlIlIllIllIIlllIlllIllllIlIl.a(
         Integer.valueOf(IllllIIIIIlllIIllIIIIIllIlIllllIIIIllIlIlIIllIIIlllllIIIIIIIIlIIlIlIIIIIlIllIIIlIlIlI.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.n())
      );
      short var10001 = 31551;
      short var10002 = 20175;
      return "Umber Blocks Mined: " + var10000;
   }

   private static final String ab() {
      String var10000 = IlIIIllIllIIIIIIIIllIIIIIlIlIIIlIllIlllIlIlIlIIIllIlIIIlIIlIlIllIllIIlllIlllIllllIlIl.a(
         Integer.valueOf(IllllIIIIIlllIIllIIIIIllIlIllllIIIIllIlIlIIllIIIlllllIIIIIIIIlIIlIlIIIIIlIllIIIlIlIlI.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.p())
      );
      short var10001 = 31565;
      short var10002 = 11585;
      return "Glacite Blocks Mined: " + var10000;
   }

   private static final String ac() {
      String var10000 = IlIIIllIllIIIIIIIIllIIIIIlIlIIIlIllIlllIlIlIlIIIllIlIIIlIIlIlIllIllIIlllIlllIllllIlIl.a(
         Integer.valueOf(IllllIIIIIlllIIllIIIIIllIlIllllIIIIllIlIlIIllIIIlllllIIIIIIIIlIIlIlIIIIIlIllIIIlIlIlI.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.r())
      );
      short var10001 = 31522;
      short var10002 = 11547;
      return "Obsidian Blocks Mined: " + var10000;
   }

   private static final String ad() {
      String var10000 = IlIIIllIllIIIIIIIIllIIIIIlIlIIIlIllIlllIlIlIlIIIllIlIIIlIIlIlIllIllIIlllIlllIllllIlIl.a(
         Integer.valueOf(IllllIIIIIlllIIllIIIIIllIlIllllIIIIllIlIlIIllIIIlllllIIIIIIIIlIIlIlIIIIIlIllIIIlIlIlI.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.s())
      );
      short var10001 = 31601;
      short var10002 = 1178;
      return "Endstone Blocks Mined: " + var10000;
   }

   private static final String ae() {
      String var10000 = IlIIIllIllIIIIIIIIllIIIIIlIlIIIlIllIlllIlIlIlIIIllIlIIIlIIlIlIllIllIIlllIlllIllllIlIl.a(
         Integer.valueOf(IllllIIIIIlllIIllIIIIIllIlIllllIIIIllIlIlIIllIIIlllllIIIIIIIIlIIlIlIIIIIlIllIIIlIlIlI.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.u())
      );
      short var10001 = 31550;
      short var10002 = 15739;
      return "Cobblestone Blocks Mined: " + var10000;
   }

   private static final String af() {
      String var10000 = IlIIIllIllIIIIIIIIllIIIIIlIlIIIlIllIlllIlIlIlIIIllIlIIIlIIlIlIllIllIIlllIlllIllllIlIl.a(
         Integer.valueOf(IllllIIIIIlllIIllIIIIIllIlIllllIIIIllIlIlIIllIIIlllllIIIIIIIIlIIlIlIIIIIlIllIIIlIlIlI.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.q())
      );
      short var10001 = 31535;
      short var10002 = 29873;
      return "Ore Blocks Mined: " + var10000;
   }

   private static final String ag() {
      String var10000 = IlIIIllIllIIIIIIIIllIIIIIlIlIIIlIllIlllIlIlIlIIIllIlIIIlIIlIlIllIllIIlllIlllIllllIlIl.a(
         Integer.valueOf(IllllIIIIIlllIIllIIIIIllIlIllllIIIIllIlIlIIllIIIlllllIIIIIIIIlIIlIlIIIIIlIllIIIlIlIlI.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.t())
      );
      short var10001 = 31563;
      short var10002 = 1574;
      return "Hardstone Blocks Mined: " + var10000;
   }

   private static final String ah() {
      String var10000 = IlIIIllIllIIIIIIIIllIIIIIlIlIIIlIllIlllIlIlIlIIIllIlIIIlIIlIlIllIllIIlllIlllIllllIlIl.a(
         Integer.valueOf(IIIIIIlIIIlIIIIllIllIlIllIIIIIIlIIIllIllllllIIIllllIlIIlIlIIIlllIIIIllllIIIIlIIIllllI.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.c())
      );
      short var10001 = 31600;
      short var10002 = -17238;
      return "Coins Per Hour: " + var10000;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static {
      char[] var25 = null; // PX-FIX
   pxClinit: {
      String[] var5 = new String[119];
      int var3 = 0;
      String var2 = "\u009cJ'\u0086ì\u007f½\u0007¯\u0016ÊxRb÷¥¢c\"æ\u0094 B¶\u009f\u0092|ÊQãy\u008a²Ç\"#Øáj¹\n\u0091´ÿ·=ñ\u008f\u0004Æ\u000f\t\u0091\u0082W?,Â¼å§\u0016D\u000eÛã\u0013\u0005ÿ%£,¡DE_ºa]ZÙ¬\u0005\n\u008d\u000eÖ\u000b\u001c¡ù&b|\u009a\u0016\u000b\f\u0096\u0097.$\u008aÞ\u0083xìW\u008eÚ¤¥d\u0095¾ò\u0006ªï\u00035ôå\u0016\u0001}Æöì\u000fy\u008a\u0017oòÓj²d\u009d·Lk\u0093*µ\u001cË16|\u001a6\u0000\u008b5\u0095(z\u008f\u009f\u008d#\u0013³&ù\\á1oÐp\u008cz\u0017\b\u0012¢p\u0091þ\u000fú\u0017ÈßÀ¤Eç\u0015Ú\u009am¯Þ\t\u0088\u0006 \u0096.\"Å\u0014\u001fimìÎExZ$\u0092ß²zQÄrgJÓWg\u0015\u0083×à\u0001?\u0011êè\u008d³$ãµ\u0080îa#\u001b³¬\\û\u009aKM-W\"iÅc[\u0007\u0083ÝÑ¥\u001fRÀ\u0000OPÖö%\u0011\u000eµf?#Õò\u009d\u0003\u000b\u009d±\f.÷\u0012õ\u0094\u000bûVê\u001bÐ\u0011\u0010qî¾ãù º¹\t8¢³\u009b~Üïs¶\u0011k¯äõ<~\u001d\u0015}\u0012Çñð«ÎjÁ\u000f\u0012×\u008b+ ,ö1\u0018êN\u008e¦-ú\u001f\u001dÑÒ¿\u001dBF÷æNf\u009c¦j4û\u0082 N\u00128[ñe\u0017©!\u008d\nrß\u0005\u0083à£9à\u001e\u0000Éq¼i;Üâ$èÖÌE`-¶\u0002J¨Ñ·X\u0015!n\u0086\u001cEÔÛ\u0003¬ãî\u0016xÒé\u0003\t±Å]\u0080\u0095\u0000\u008c4Y¯àÎãDfÏ\u000b\u001e'À\u0018I}Óv7\u0018\u001aW.Þ$\u0083{uQÆU\u0094÷%Yð²@ÃL#\u0019¶G0±2ç¢\u009agÃ\u009f\u0012÷H\u0088{ÉKn\u0003\u0090ÚÌ\u009dÊ\u0017ì½Ãm\u009d¹º[OÑ\u0089{³ ÅÎ%\u001bñ\u000bÏÞD\u00157\u0093R½B\u0018hë\u0015\u0086\u0081É½¥y\u0082)ÍrÞ[\u0007N~\u0013cæ\u0094¼\u000e\u0011w²!^\u008bë\u0099\u0015ãú&~ê\u001a@37ó\u0018è%¯M\u0017;Ý1GLñ\u00167Xkòèä¬\u001aá\u0014\u0018¾è\u0007ýÔuÝPO\u0096))Ág)»\u00978ç\u001dS\u0007@\u0095\u000f\u0086/\u0094\u0082\u0005|3ò\u00855X\u009bªmpK-#ò4azÓ\u0080\u0017íÐaJ\u0004°â0<òº\u0087\b\u00adr\bh9;Û\u0014\u0087Ñ\fÏ×\u0004Lõy`\n=íçw\u0010ò_R<øHý£t*:LæÎ±ÿ\b\u0095\u001b\u001e5Ð´1\f\u000eíÛ4\u0094´\u0004±Ý\u008eF\u0001w8\u0098\u001c°&gA«\u0099\u008c\u0005%¶µ\u009d)©¸U\u0014\u009a(ãÉ/\u001b\u008d\u001a,ÆÙ\u0003\u0093ç\t\u000e7AýáÌ\u000fìwK¡3æÅ@\r\u0085ër$zU«±`m\u009fí´\u0017\u0017!ZÓÓÜïNÿô§ÄÕ¶\\6¸u\u0088Rb¶\u001f\u000b\u008fËåã©\u0012¶9?{c\u000f\u0083â\u0096\u0005æq8E-\u0093éá\u008eöö\u0012\u0096é\n«ùÅúáa\u001aq>Y\u0010T\u001bÕ¬\u0004ûyM\\\u0005`Tkn·\u000b\u0096ý\u009dåo\t²àëßU\u000eVô6Æ·&Á\u0017îZ\u0088\u0085I¼*\u000fK\u0090¾\u0000]\nÝ3\\X\u0014&Í¤n¾¸Ð#Ô ý\u0093\u0093á6Åð\f\u0006\u008aTÛ¶2MrñgÞ\u0083\u0018\u0006(tÊ\u0086öð6\u0006)þ´äÞ\t©,\u0005ÿ^j\u0003%Þ\u0011ê[õáæm\u0081v\u0093<¯Ì\u001dú¯\u0001A\u0015#\u008d\u0082èdÌhò3~¶##\u0011ÙÅYÌ-nS\u0017è\rûøKÎ\u008d²\u009bk+7DÈnùþ\u008c@m{Q<\u0016R¸þØ×´Ú~C V\u0095ñú«-\u0010Ô\u001c\u0011h1\u000e\u0018F2\u0093nÌÃ\u0003Ç\u0082®a\u00ad]\u0019\u000f{*ÐwêÅe¬¨\u001cy\u0007íBà¤ÉzÇpR\u0096ùe\u0003¿4ç\fNÛ@\u008e:\tdÏù\u008c\u008fï*Fê4\u0005÷^É\u001cö©°$^«9ÉbB\rÔQ}×]Æ»Üû°0\u001d\u009e\bú\u0094\u009d¥\u001e¨\u00030ñ\u000e<p\u0017Àq\u0080\u0094\u0019AnÅYA%\nÞ5e@\u0006µ#j\u0093H\u001f\u009a\u0097\u00952ÈTD2^ß\u00935\u0085°uÚ¼]`¢\u001a£\u008a.õXF<æWj\u000b@c\u001cö\u0096°QmÃñü\u0011¦á|¶×\u0087§+W\u00977¹\u000eTÍÔ\r\u0015«ý\u0093æF\r,Ê»y§Ã\u0001\r\u009dFÑ¼=`p\u0010-¯Æk\u009a\f\u0093ýÔ\u008c\r\u000e]²W\u0005\u0012]\u001e\u009bYfEOÓ\u0000&\u0084û\u007fÏB4aï\ru\u0089\u001b¢[\u000f6\n\u0016úY¤y\u000eý\u0091Ü¬Ùôûâ\u0091.å/>M\u001a\u00ad&i\u0094\u0005kÂK5\u00965h\u00ad`\u0004î\u001f\u0006\u000eöÂ8v4\u000b\u001c\u0003\u0004\u009c_\fbÏ[oí]¸é±j§V\u0017\u0084Ûv\"ú\u0095»Ù]\u0006ó\u009a_}\rO\u0092ZÍ·Ê\n\n\u0015\u0000ïæ¤èEùÃ\u0015Eúò~p)\u0086W\u0007\u0000b¨\u0010\u0086a\f|©vWè\u008aûiúß\u0085\u008a\u0003\u0006\u0090¥&×YV\u0007³W¥ÕP\u00ad\u009f\bBò\u0090\u0006c>#3\b«\u008a\u0003zð\u0083¡\u0098\u0003hãn\r\u0013]þ\\G-}\u0000\u0092[Á+\u007f\u0006JfòW¥¸\u0012â¿è8\u0015¨\u0082ýHF-\u009fÏ®C\u000b®2$ú\u0007.e\u0082\u0000©\u0085\u0083\u000b&^Á+kå¶ À\u0092É¬TÞm\"f\u009d»t¸å§@\u0018ï\u0017³\u001dÂlP\"*¬]h\u0096Ô\u008dÇÂE~\u0090ùîL!Ú\u0005Ã ¢§U\u0010ÅÞ\u008cB\u001a\u0016º\u008cä\u000e\u009d6Z\u0082¥×\u0017\u0087Ë\u000fÜÁ4\u0018n\u001b0^ß\u0094¦ái\u001a\u0015u^Ý7è\u0017u\u000eh\ba#àÿnhðÔAÇ[EM\u0090\u009fî\u0080!C\u0007ä:÷\u0086Èê§\ryí 9\u0085¤OÂ\u009cwhõ7\u001dbá=¹à\u0085äã\u0007±|ð\u0019VÍ\bàÕåqeYkä\u0006,<i`\u000bÝñ1@s\u001b\u0097ÂDãÞ\u0005\u0096sµ\u008al\u0005\u0087\u0017\u001eß\f#Á¨I\u0090n£4B2PM\u009e#Ï-F\u0091\u0090\u001bò\rnmßª\r*Õ\u0001A¸»%5ü\u0010È\u0088åIÍ×\u008e&>ÁÇ\u0080\u0087ò Ù\u0005\u0006À\u0011{¼+®ß¤,\u0086\u000fÚ\u0097)\u0015\u001b=Nè·Ã\n)?ß>¶\u0011*v(úÝ\u001d\u0019ú8\u009dòPÙ×MÍ8ñ\u008eê\u0005\u0087q*\u008dD\u0019\u0014jIò\u001b®Hí\u001d¹*[Á©\u009ah¿Ø\u0019å\u001c\u0016\u001bqÔ\blj!\u001b7qÍ´\u000e\u009cå\u0095ôvO\u0093\u009e¿\u0000Ò\u0094F\u009f\t\u0082á;ýL\u0081\u0089\u001d>\u000bÚÏR\b\rVY\u008b°½Ï1\u001d\u008fÒ&HN\u0003¿\u0012\u0010|\u009d¢ü*I¹qFÐÿÍ0\u0093hc9rc°ë\u0095üÅf\u008exÉ\u0004\u00ad\n\u0089\bª5\r\u008fA\u009e\u000b,´ÊÌ\u0085,ïD@K \u0016RtòyÆ\u0089Mä¹¢'jÐ\u00853{]\u00906\b\u0081Æ\f%O-\u001c\u0097[Ñ\u0085OÅYÆ\u0017 ¥$.\u0091«±\u000eß\u009d\u007f\u008clnÄ¤Búa.\u00069\u0093)\u00945ãqn¤Çâ\u008a»oèÀR{\u009c ÉØ\u0080X]>OI\u0018¹\u008e\u0017$êÙ¶n$Â]\u0003Káo\u000eC\u009d³ïè\u008eO]Ý\u0096\u0003\u0080ú+\u0015Ö/b\u0012Ôä\u000fIã\u0014$Ø¥5R.8\u0012íÀ\u0015\u0018\u0086V\u0095\u0096A\u0093îé¡ÈÊíá\u008bÚ\u0096\u000b÷\u0090©\u0087ý\u0098\u0001\f^øBx½~Ùøç½õø\u0007Bíà¡D,\u008a\u0012d'p¼\u007fiØñô;ö\u009eÅD\u0096ÔW'\u0005\u007fH<,\u0013\u0012Ôëf%½Z\u0080\u0097ÿ÷\u0097\u0007éw\u0013²çë";
      int var4 = "\u009cJ'\u0086ì\u007f½\u0007¯\u0016ÊxRb÷¥¢c\"æ\u0094 B¶\u009f\u0092|ÊQãy\u008a²Ç\"#Øáj¹\n\u0091´ÿ·=ñ\u008f\u0004Æ\u000f\t\u0091\u0082W?,Â¼å§\u0016D\u000eÛã\u0013\u0005ÿ%£,¡DE_ºa]ZÙ¬\u0005\n\u008d\u000eÖ\u000b\u001c¡ù&b|\u009a\u0016\u000b\f\u0096\u0097.$\u008aÞ\u0083xìW\u008eÚ¤¥d\u0095¾ò\u0006ªï\u00035ôå\u0016\u0001}Æöì\u000fy\u008a\u0017oòÓj²d\u009d·Lk\u0093*µ\u001cË16|\u001a6\u0000\u008b5\u0095(z\u008f\u009f\u008d#\u0013³&ù\\á1oÐp\u008cz\u0017\b\u0012¢p\u0091þ\u000fú\u0017ÈßÀ¤Eç\u0015Ú\u009am¯Þ\t\u0088\u0006 \u0096.\"Å\u0014\u001fimìÎExZ$\u0092ß²zQÄrgJÓWg\u0015\u0083×à\u0001?\u0011êè\u008d³$ãµ\u0080îa#\u001b³¬\\û\u009aKM-W\"iÅc[\u0007\u0083ÝÑ¥\u001fRÀ\u0000OPÖö%\u0011\u000eµf?#Õò\u009d\u0003\u000b\u009d±\f.÷\u0012õ\u0094\u000bûVê\u001bÐ\u0011\u0010qî¾ãù º¹\t8¢³\u009b~Üïs¶\u0011k¯äõ<~\u001d\u0015}\u0012Çñð«ÎjÁ\u000f\u0012×\u008b+ ,ö1\u0018êN\u008e¦-ú\u001f\u001dÑÒ¿\u001dBF÷æNf\u009c¦j4û\u0082 N\u00128[ñe\u0017©!\u008d\nrß\u0005\u0083à£9à\u001e\u0000Éq¼i;Üâ$èÖÌE`-¶\u0002J¨Ñ·X\u0015!n\u0086\u001cEÔÛ\u0003¬ãî\u0016xÒé\u0003\t±Å]\u0080\u0095\u0000\u008c4Y¯àÎãDfÏ\u000b\u001e'À\u0018I}Óv7\u0018\u001aW.Þ$\u0083{uQÆU\u0094÷%Yð²@ÃL#\u0019¶G0±2ç¢\u009agÃ\u009f\u0012÷H\u0088{ÉKn\u0003\u0090ÚÌ\u009dÊ\u0017ì½Ãm\u009d¹º[OÑ\u0089{³ ÅÎ%\u001bñ\u000bÏÞD\u00157\u0093R½B\u0018hë\u0015\u0086\u0081É½¥y\u0082)ÍrÞ[\u0007N~\u0013cæ\u0094¼\u000e\u0011w²!^\u008bë\u0099\u0015ãú&~ê\u001a@37ó\u0018è%¯M\u0017;Ý1GLñ\u00167Xkòèä¬\u001aá\u0014\u0018¾è\u0007ýÔuÝPO\u0096))Ág)»\u00978ç\u001dS\u0007@\u0095\u000f\u0086/\u0094\u0082\u0005|3ò\u00855X\u009bªmpK-#ò4azÓ\u0080\u0017íÐaJ\u0004°â0<òº\u0087\b\u00adr\bh9;Û\u0014\u0087Ñ\fÏ×\u0004Lõy`\n=íçw\u0010ò_R<øHý£t*:LæÎ±ÿ\b\u0095\u001b\u001e5Ð´1\f\u000eíÛ4\u0094´\u0004±Ý\u008eF\u0001w8\u0098\u001c°&gA«\u0099\u008c\u0005%¶µ\u009d)©¸U\u0014\u009a(ãÉ/\u001b\u008d\u001a,ÆÙ\u0003\u0093ç\t\u000e7AýáÌ\u000fìwK¡3æÅ@\r\u0085ër$zU«±`m\u009fí´\u0017\u0017!ZÓÓÜïNÿô§ÄÕ¶\\6¸u\u0088Rb¶\u001f\u000b\u008fËåã©\u0012¶9?{c\u000f\u0083â\u0096\u0005æq8E-\u0093éá\u008eöö\u0012\u0096é\n«ùÅúáa\u001aq>Y\u0010T\u001bÕ¬\u0004ûyM\\\u0005`Tkn·\u000b\u0096ý\u009dåo\t²àëßU\u000eVô6Æ·&Á\u0017îZ\u0088\u0085I¼*\u000fK\u0090¾\u0000]\nÝ3\\X\u0014&Í¤n¾¸Ð#Ô ý\u0093\u0093á6Åð\f\u0006\u008aTÛ¶2MrñgÞ\u0083\u0018\u0006(tÊ\u0086öð6\u0006)þ´äÞ\t©,\u0005ÿ^j\u0003%Þ\u0011ê[õáæm\u0081v\u0093<¯Ì\u001dú¯\u0001A\u0015#\u008d\u0082èdÌhò3~¶##\u0011ÙÅYÌ-nS\u0017è\rûøKÎ\u008d²\u009bk+7DÈnùþ\u008c@m{Q<\u0016R¸þØ×´Ú~C V\u0095ñú«-\u0010Ô\u001c\u0011h1\u000e\u0018F2\u0093nÌÃ\u0003Ç\u0082®a\u00ad]\u0019\u000f{*ÐwêÅe¬¨\u001cy\u0007íBà¤ÉzÇpR\u0096ùe\u0003¿4ç\fNÛ@\u008e:\tdÏù\u008c\u008fï*Fê4\u0005÷^É\u001cö©°$^«9ÉbB\rÔQ}×]Æ»Üû°0\u001d\u009e\bú\u0094\u009d¥\u001e¨\u00030ñ\u000e<p\u0017Àq\u0080\u0094\u0019AnÅYA%\nÞ5e@\u0006µ#j\u0093H\u001f\u009a\u0097\u00952ÈTD2^ß\u00935\u0085°uÚ¼]`¢\u001a£\u008a.õXF<æWj\u000b@c\u001cö\u0096°QmÃñü\u0011¦á|¶×\u0087§+W\u00977¹\u000eTÍÔ\r\u0015«ý\u0093æF\r,Ê»y§Ã\u0001\r\u009dFÑ¼=`p\u0010-¯Æk\u009a\f\u0093ýÔ\u008c\r\u000e]²W\u0005\u0012]\u001e\u009bYfEOÓ\u0000&\u0084û\u007fÏB4aï\ru\u0089\u001b¢[\u000f6\n\u0016úY¤y\u000eý\u0091Ü¬Ùôûâ\u0091.å/>M\u001a\u00ad&i\u0094\u0005kÂK5\u00965h\u00ad`\u0004î\u001f\u0006\u000eöÂ8v4\u000b\u001c\u0003\u0004\u009c_\fbÏ[oí]¸é±j§V\u0017\u0084Ûv\"ú\u0095»Ù]\u0006ó\u009a_}\rO\u0092ZÍ·Ê\n\n\u0015\u0000ïæ¤èEùÃ\u0015Eúò~p)\u0086W\u0007\u0000b¨\u0010\u0086a\f|©vWè\u008aûiúß\u0085\u008a\u0003\u0006\u0090¥&×YV\u0007³W¥ÕP\u00ad\u009f\bBò\u0090\u0006c>#3\b«\u008a\u0003zð\u0083¡\u0098\u0003hãn\r\u0013]þ\\G-}\u0000\u0092[Á+\u007f\u0006JfòW¥¸\u0012â¿è8\u0015¨\u0082ýHF-\u009fÏ®C\u000b®2$ú\u0007.e\u0082\u0000©\u0085\u0083\u000b&^Á+kå¶ À\u0092É¬TÞm\"f\u009d»t¸å§@\u0018ï\u0017³\u001dÂlP\"*¬]h\u0096Ô\u008dÇÂE~\u0090ùîL!Ú\u0005Ã ¢§U\u0010ÅÞ\u008cB\u001a\u0016º\u008cä\u000e\u009d6Z\u0082¥×\u0017\u0087Ë\u000fÜÁ4\u0018n\u001b0^ß\u0094¦ái\u001a\u0015u^Ý7è\u0017u\u000eh\ba#àÿnhðÔAÇ[EM\u0090\u009fî\u0080!C\u0007ä:÷\u0086Èê§\ryí 9\u0085¤OÂ\u009cwhõ7\u001dbá=¹à\u0085äã\u0007±|ð\u0019VÍ\bàÕåqeYkä\u0006,<i`\u000bÝñ1@s\u001b\u0097ÂDãÞ\u0005\u0096sµ\u008al\u0005\u0087\u0017\u001eß\f#Á¨I\u0090n£4B2PM\u009e#Ï-F\u0091\u0090\u001bò\rnmßª\r*Õ\u0001A¸»%5ü\u0010È\u0088åIÍ×\u008e&>ÁÇ\u0080\u0087ò Ù\u0005\u0006À\u0011{¼+®ß¤,\u0086\u000fÚ\u0097)\u0015\u001b=Nè·Ã\n)?ß>¶\u0011*v(úÝ\u001d\u0019ú8\u009dòPÙ×MÍ8ñ\u008eê\u0005\u0087q*\u008dD\u0019\u0014jIò\u001b®Hí\u001d¹*[Á©\u009ah¿Ø\u0019å\u001c\u0016\u001bqÔ\blj!\u001b7qÍ´\u000e\u009cå\u0095ôvO\u0093\u009e¿\u0000Ò\u0094F\u009f\t\u0082á;ýL\u0081\u0089\u001d>\u000bÚÏR\b\rVY\u008b°½Ï1\u001d\u008fÒ&HN\u0003¿\u0012\u0010|\u009d¢ü*I¹qFÐÿÍ0\u0093hc9rc°ë\u0095üÅf\u008exÉ\u0004\u00ad\n\u0089\bª5\r\u008fA\u009e\u000b,´ÊÌ\u0085,ïD@K \u0016RtòyÆ\u0089Mä¹¢'jÐ\u00853{]\u00906\b\u0081Æ\f%O-\u001c\u0097[Ñ\u0085OÅYÆ\u0017 ¥$.\u0091«±\u000eß\u009d\u007f\u008clnÄ¤Búa.\u00069\u0093)\u00945ãqn¤Çâ\u008a»oèÀR{\u009c ÉØ\u0080X]>OI\u0018¹\u008e\u0017$êÙ¶n$Â]\u0003Káo\u000eC\u009d³ïè\u008eO]Ý\u0096\u0003\u0080ú+\u0015Ö/b\u0012Ôä\u000fIã\u0014$Ø¥5R.8\u0012íÀ\u0015\u0018\u0086V\u0095\u0096A\u0093îé¡ÈÊíá\u008bÚ\u0096\u000b÷\u0090©\u0087ý\u0098\u0001\f^øBx½~Ùøç½õø\u0007Bíà¡D,\u008a\u0012d'p¼\u007fiØñô;ö\u009eÅD\u0096ÔW'\u0005\u007fH<,\u0013\u0012Ôëf%½Z\u0080\u0097ÿ÷\u0097\u0007éw\u0013²çë"
         .length();
      char var1 = '#';
      int var9 = -1;

      label52:
      while (true) {
         byte var10000 = 116;
         String var10001 = var2.substring(++var9, var9 + var1);
         short var10002 = -1;

         while (true) {
            label47: {
               char[] var59 = var10001.toCharArray();
               int var10004 = var59.length;
               int var6 = 0;
               byte var62 = var10000;
               var25 = var59;
               int var19 = var10004;
               byte var97;
               char[] var101;
               int var10006;
               if (var10004 <= 1) {
                  var101 = var59;
                  var97 = var10000;
                  var10006 = var6;
               } else {
                  var62 = var10000;
                  var19 = var10004;
                  if (var10004 <= var6) {
                     break label47;
                  }

                  var101 = var59;
                  var97 = var10000;
                  var10006 = var6;
               }

               while (true) {
                  var101[var10006] = (char)(var101[var10006] ^ var97 ^ switch (var6 % 7) {
                     case 0 -> 61;
                     case 1 -> 36;
                     case 2 -> 43;
                     case 3 -> 11;
                     case 4 -> 35;
                     case 5 -> 70;
                     default -> 42;
                  });
                  var6++;
                  if (var62 == 0) {
                     var10006 = var62;
                     var101 = var25;
                     var97 = var62;
                  } else {
                     if (var19 <= var6) {
                        break;
                     }

                     var101 = var25;
                     var97 = var62;
                     var10006 = var6;
                  }
               }
            }

            String var64 = new String(var25).intern();
            switch (var10002) {
               case 0:
                  var5[var3++] = var64;
                  if ((var9 += var1) >= var4) {
                     c = var5;
                     d = new String[119];
                     IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI = new lIIllIlIIllIIIlIIlIIlIIllIIllIIIllIIIlIlIIlIlIlIlIlIllIllIlIIlIIIllIlIIIlIIlIIlIIIlII();
                     var10002 = 31570;
                     short var65 = -32532;
                     IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll = new Regex("\\[Lvl (\\d+)]");
                     var10002 = 31548;
                     short var66 = -27997;
                     lIlIIllIIIIIIIIlIllIllIllIIIlIlllIlIlIllIlIIlllIllIIIllllllIlIlIIlIIIllIIIlIIlIIIIlll = new Regex("\\d{1,2}");
                     var10002 = 31516;
                     short var67 = 13989;
                     IlIIlllIllIIlIlllIlIIlIIlIIIlllIIIllIlIllllllIlllIIIIIIlIlIIIIllIIlllIIlIlIIIIlllllII = new Regex(
                        "Mining Speed\\s*:\\s*\\+?(\\d{1,3}(?:,\\d{3})*)"
                     );
                     var10002 = 31572;
                     short var68 = -12907;
                     llIllIllIllllllIllIlIIIlIllIIlIlIllIllIllIIIllIIlIlIIIllllllllIllIlllllIlIIlIlIlllllI = new Regex("\\+(\\d{2,3})!");
                     lIIIIIIlllIlllllIlllIllIIIlIlllIllIlIllIIIlllIlIllIlIllllllIIlIIlIlllIIIlIIIlIIlIlIIl = new lIIllIIIlllIIIlIIIIllllllIIlllIIllllIIIllllllllIIlIIIlllIllllIlllIllIIIIIIllIIIlllIlI();
                     IllIlllIlIIlIlIllIlllIlIlIIIIIIIllllllIIIIIllIIIlIlIllllIlllIllIllllIllllIlllllIllIIl = lIIllIlIIllIIIlIIlIIlIIllIIllIIIllIIIlIlIIlIlIlIlIlIllIllIlIIlIIIllIlIIIlIIlIIlIIIlII::H;
                     IIllllIllllIIIIllIIlIllIIlIllIlIlllIlIlIlIIIllIllIllIllIlIIIlllIlllIlIllllIlIIlIIllll = true;
                     IllIIlllIIIlllllIlIIIllllIllIIlIIIIIlIIIIIIlIlllllllIIIlllIIllllIlIlIlIIlIlIIlllIllll = new lIIllIIIlllIIIlIIIIllllllIIlllIIllllIIIllllllllIIlIIIlllIllllIlllIllIIIIIIllIIIlllIlI();
                     lIIIIIllIllIllIllllIIlllIlIlllIIIlIllIlIlIIIIIIIIlIIllllIIIIIIIllIlIlIIIlIlIllIllIlll = new lIIllIIIlllIIIlIIIIllllllIIlllIIllllIIIllllllllIIlIIIlllIllllIlllIllIIIIIIllIIIlllIlI();
                     IIllIllIlllIlllIIllIlIIlllIlIIlIIIIIIIlIllIlIlIlIIIlIIIlllIIIIlIllIlIlIlllIIIllIllIll = new lIIllIIIlllIIIlIIIIllllllIIlllIIllllIIIllllllllIIlIIIlllIllllIlllIllIIIIIIllIIIlllIlI();
                     IIlllllIlIIlIllIllllIlIIlIIIlllllIIllIlIlIlIIIIlllIIlllIllIllIIIIIllllIIIIllllIIlIlII = new lIIllIIIlllIIIlIIIIllllllIIlllIIllllIIIllllllllIIlIIIlllIllllIlllIllIIIIIIllIIIlllIlI();
                     String[] var7 = new String[6];
                     var10002 = 31605;
                     short var69 = 21767;
                     var7[0] = "Your Mining Speed Boost has expired!";
                     var10002 = 31613;
                     short var70 = -6277;
                     var7[1] = "Your Sheer Force has expired!";
                     var10002 = 31541;
                     short var71 = -31843;
                     var7[2] = "Your Maniac Miner has expired!";
                     var10002 = 31525;
                     short var72 = -28807;
                     var7[3] = "Your Gemstone Infusion has expired!";
                     var10002 = 31531;
                     short var73 = -30039;
                     var7[4] = "Your Tunnel Vision has expired!";
                     var10002 = 31494;
                     short var74 = 26606;
                     var7[5] = "Your Pickobulus has expired!";
                     lIllllIlllIIllIllllllIIIIIIIIIIllIIlllIIIlllIIlIIIIllIIllIIllIIllIIIIlllIIIlIlllIlIlI = SetsKt.setOf(var7);
                     var7 = new String[6];
                     var10002 = 31533;
                     short var75 = -5306;
                     var7[0] = "Mining Speed Boost is now available!";
                     var10002 = 31544;
                     short var76 = 25967;
                     var7[1] = "Sheer Force is now available!";
                     var10002 = 31536;
                     short var77 = -2006;
                     var7[2] = "Maniac Miner is now available!";
                     var10002 = 31524;
                     short var78 = 7986;
                     var7[3] = "Gemstone Infusion is now available!";
                     var10002 = 31519;
                     short var79 = -27543;
                     var7[4] = "Tunnel Vision is now available!";
                     var10002 = 31521;
                     short var80 = 30272;
                     var7[5] = "Pickobulus is now available!";
                     lIlIllIlIlIIlIllIlllllIlIllIlIIllIlIIIIlllIIIIlIIIIIlllIIIlIIIIlIIIIllllllIIIIllIIllI = SetsKt.setOf(var7);
                     var7 = new String[6];
                     var10002 = 31555;
                     short var81 = 19625;
                     var7[0] = "You used your Mining Speed Boost Pickaxe Ability!";
                     var10002 = 31498;
                     short var82 = -31183;
                     var7[1] = "You used your Sheer Force Pickaxe Ability!";
                     var10002 = 31556;
                     short var83 = 15643;
                     var7[2] = "You used your Maniac Miner Pickaxe Ability!";
                     var10002 = 31569;
                     short var84 = 31322;
                     var7[3] = "You used your Gemstone Infusion Pickaxe Ability!";
                     var10002 = 31526;
                     short var85 = -17937;
                     var7[4] = "You used your Tunnel Vision Pickaxe Ability!";
                     var10002 = 31560;
                     short var86 = -28405;
                     var7[5] = "You used your Pickobulus Pickaxe Ability!";
                     IIlIllIIlllllIlIlllllllIllllIIlIIIllIIllIIllIlIIIllllIIIlllIllIIIIlIlIIIllIllllIlIlll = SetsKt.setOf(var7);
                     KClass[] var12 = new KClass[]{
                        Reflection.getOrCreateKotlinClass(Zombie.class),
                        Reflection.getOrCreateKotlinClass(Spider.class),
                        Reflection.getOrCreateKotlinClass(Creeper.class),
                        Reflection.getOrCreateKotlinClass(Skeleton.class),
                        Reflection.getOrCreateKotlinClass(Slime.class),
                        Reflection.getOrCreateKotlinClass(MagmaCube.class),
                        Reflection.getOrCreateKotlinClass(Silverfish.class)
                     };
                     llllIIlIIIIlIIllIIIIIllIlIlIllIlIllllIlllIIlIllIIlIIIIllllllIllllIIllIIlIIlIlllIlllll = SetsKt.setOf(var12);
                     var7 = new String[8];
                     var10002 = 31593;
                     short var87 = -22203;
                     var7[0] = "Yog";
                     var10002 = 31523;
                     short var88 = -2554;
                     var7[1] = "Sludge";
                     var10002 = 31612;
                     short var89 = 13524;
                     var7[2] = "Boss Corleone";
                     var10002 = 31595;
                     short var90 = -19554;
                     var7[3] = "Goblin";
                     var10002 = 31530;
                     short var91 = 6727;
                     var7[4] = "Team Treasurite";
                     var10002 = 31611;
                     short var92 = 806;
                     var7[5] = "Thyst";
                     var10002 = 31553;
                     short var93 = 6109;
                     var7[6] = "Automaton";
                     var10002 = 31506;
                     short var94 = 8656;
                     var7[7] = "Bal";
                     llIlIIllIIllIIlIIlIlIlIIlIlllIlIlIIIIllIlllIlIllIIlIIIIIIIlIIllllIIIIlIIllIlIIIIIllll = CollectionsKt.listOf(var7);
                     break pxClinit;
                  }

                  var1 = var2.charAt(var9);
                  break;
               default:
                  var5[var3++] = var64;
                  if ((var9 += var1) < var4) {
                     var1 = var2.charAt(var9);
                     continue label52;
                  }

                  var2 = "ÑÞ\u009cÛV&\u0017eG\u009c\u0001ÛÚãøq|6P¾ýèp<æê\u0000çjÂÆX@LR~h\u0010\u0087>râ\u0096R^}\u009d~\f´Æ¬<W\u0015@\u0002\r\u001dÂÛ";
                  var4 = "ÑÞ\u009cÛV&\u0017eG\u009c\u0001ÛÚãøq|6P¾ýèp<æê\u0000çjÂÆX@LR~h\u0010\u0087>râ\u0096R^}\u009d~\f´Æ¬<W\u0015@\u0002\r\u001dÂÛ".length();
                  var1 = '0';
                  var9 = -1;
            }

            var10000 = 40;
            var10001 = var2.substring(++var9, var9 + var1);
            var10002 = 0;
         }
      }
   }
}

   private static Exception a(Exception var0) {
      return var0;
   }

   private static String c(int var0, int var1) {
      int var2 = (var0 ^ 31524) & 65535;
      if (d[var2] == null) {
         char[] var3 = c[var2].toCharArray();

         short var4 = switch (var3[0] & 0xFF) {
            case 0 -> 185;
            case 1 -> 214;
            case 2 -> 209;
            case 3 -> 90;
            case 4 -> 124;
            case 5 -> 96;
            case 6 -> 252;
            case 7 -> 72;
            case 8 -> 115;
            case 9 -> 49;
            case 10 -> 227;
            case 11 -> 51;
            case 12 -> 142;
            case 13 -> 251;
            case 14 -> 65;
            case 15 -> 99;
            case 16 -> 237;
            case 17 -> 250;
            case 18 -> 116;
            case 19 -> 54;
            case 20 -> 35;
            case 21 -> 148;
            case 22 -> 70;
            case 23 -> 74;
            case 24 -> 117;
            case 25 -> 198;
            case 26 -> 38;
            case 27 -> 229;
            case 28 -> 37;
            case 29 -> 102;
            case 30 -> 182;
            case 31 -> 218;
            case 32 -> 109;
            case 33 -> 205;
            case 34 -> 181;
            case 35 -> 248;
            case 36 -> 118;
            case 37 -> 222;
            case 38 -> 157;
            case 39 -> 17;
            case 40 -> 241;
            case 41 -> 112;
            case 42 -> 66;
            case 43 -> 9;
            case 44 -> 186;
            case 45 -> 68;
            case 46 -> 47;
            case 47 -> 166;
            case 48 -> 98;
            case 49 -> 21;
            case 50 -> 23;
            case 51 -> 244;
            case 52 -> 138;
            case 53 -> 183;
            case 54 -> 36;
            case 55 -> 172;
            case 56 -> 119;
            case 57 -> 162;
            case 58 -> 53;
            case 59 -> 231;
            case 60 -> 33;
            case 61 -> 155;
            case 62 -> 59;
            case 63 -> 87;
            case 64 -> 140;
            case 65 -> 13;
            case 66 -> 24;
            case 67 -> 230;
            case 68 -> 58;
            case 69 -> 130;
            case 70 -> 18;
            case 71 -> 144;
            case 72 -> 32;
            case 73 -> 141;
            case 74 -> 158;
            case 75 -> 220;
            case 76 -> 5;
            case 77 -> 126;
            case 78 -> 88;
            case 79 -> 11;
            case 80 -> 131;
            case 81 -> 203;
            case 82 -> 200;
            case 83 -> 184;
            case 84 -> 156;
            case 85 -> 48;
            case 86 -> 161;
            case 87 -> 197;
            case 88 -> 234;
            case 89 -> 191;
            case 90 -> 136;
            case 91 -> 56;
            case 92 -> 176;
            case 93 -> 20;
            case 94 -> 192;
            case 95 -> 171;
            case 96 -> 132;
            case 97 -> 73;
            case 98 -> 79;
            case 99 -> 139;
            case 100 -> 46;
            case 101 -> 22;
            case 102 -> 81;
            case 103 -> 253;
            case 104 -> 84;
            case 105 -> 235;
            case 106 -> 108;
            case 107 -> 100;
            case 108 -> 14;
            case 109 -> 111;
            case 110 -> 7;
            case 111 -> 180;
            case 112 -> 153;
            case 113 -> 106;
            case 114 -> 133;
            case 115 -> 243;
            case 116 -> 152;
            case 117 -> 60;
            case 118 -> 105;
            case 119 -> 217;
            case 120 -> 163;
            case 121 -> 123;
            case 122 -> 19;
            case 123 -> 16;
            case 124 -> 45;
            case 125 -> 178;
            case 126 -> 71;
            case 127 -> 0;
            case 128 -> 154;
            case 129 -> 40;
            case 130 -> 110;
            case 131 -> 245;
            case 132 -> 193;
            case 133 -> 145;
            case 134 -> 80;
            case 135 -> 254;
            case 136 -> 6;
            case 137 -> 196;
            case 138 -> 107;
            case 139 -> 236;
            case 140 -> 219;
            case 141 -> 44;
            case 142 -> 211;
            case 143 -> 199;
            case 144 -> 92;
            case 145 -> 177;
            case 146 -> 167;
            case 147 -> 26;
            case 148 -> 64;
            case 149 -> 77;
            case 150 -> 206;
            case 151 -> 39;
            case 152 -> 3;
            case 153 -> 42;
            case 154 -> 240;
            case 155 -> 175;
            case 156 -> 173;
            case 157 -> 208;
            case 158 -> 213;
            case 159 -> 207;
            case 160 -> 164;
            case 161 -> 239;
            case 162 -> 114;
            case 163 -> 146;
            case 164 -> 216;
            case 165 -> 97;
            case 166 -> 228;
            case 167 -> 224;
            case 168 -> 255;
            case 169 -> 1;
            case 170 -> 95;
            case 171 -> 12;
            case 172 -> 179;
            case 173 -> 101;
            case 174 -> 149;
            case 175 -> 247;
            case 176 -> 174;
            case 177 -> 151;
            case 178 -> 187;
            case 179 -> 29;
            case 180 -> 204;
            case 181 -> 89;
            case 182 -> 232;
            case 183 -> 134;
            case 184 -> 121;
            case 185 -> 30;
            case 186 -> 67;
            case 187 -> 137;
            case 188 -> 190;
            case 189 -> 82;
            case 190 -> 104;
            case 191 -> 31;
            case 192 -> 128;
            case 193 -> 202;
            case 194 -> 169;
            case 195 -> 61;
            case 196 -> 189;
            case 197 -> 143;
            case 198 -> 201;
            case 199 -> 85;
            case 200 -> 246;
            case 201 -> 69;
            case 202 -> 210;
            case 203 -> 83;
            case 204 -> 215;
            case 205 -> 55;
            case 206 -> 15;
            case 207 -> 159;
            case 208 -> 94;
            case 209 -> 91;
            case 210 -> 195;
            case 211 -> 226;
            case 212 -> 122;
            case 213 -> 160;
            case 214 -> 188;
            case 215 -> 223;
            case 216 -> 27;
            case 217 -> 242;
            case 218 -> 63;
            case 219 -> 249;
            case 220 -> 8;
            case 221 -> 135;
            case 222 -> 41;
            case 223 -> 50;
            case 224 -> 125;
            case 225 -> 233;
            case 226 -> 129;
            case 227 -> 120;
            case 228 -> 225;
            case 229 -> 2;
            case 230 -> 194;
            case 231 -> 93;
            case 232 -> 62;
            case 233 -> 76;
            case 234 -> 212;
            case 235 -> 86;
            case 236 -> 52;
            case 237 -> 147;
            case 238 -> 103;
            case 239 -> 34;
            case 240 -> 221;
            case 241 -> 150;
            case 242 -> 43;
            case 243 -> 165;
            case 244 -> 25;
            case 245 -> 10;
            case 246 -> 28;
            case 247 -> 168;
            case 248 -> 75;
            case 249 -> 78;
            case 250 -> 170;
            case 251 -> 127;
            case 252 -> 57;
            case 253 -> 4;
            case 254 -> 113;
            default -> 238;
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

   public static enum IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI {
      IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl("SPEEDBOOST"),
      lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI("PICKOBULUS"),
      IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII("TUNNEL_VISION"),
      IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI("MANIAC"),
      IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll("INFUSION"),
      lIlIIllIIIIIIIIlIllIllIllIIIlIlllIlIlIllIlIIlllIllIIIllllllIlIlIIlIIIllIIIlIIlIIIIlll("SHEERFORCE"),
      IlIIlllIllIIlIlllIlIIlIIlIIIlllIIIllIlIllllllIlllIIIIIIlIlIIIIllIIlllIIlIlIIIIlllllII("NONE");

      @NotNull
      public static lIIllIlIIllIIIlIIlIIlIIllIIllIIIllIIIlIlIIlIlIlIlIlIllIllIlIIlIIIllIlIIIlIIlIIlIIIlII.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl;
      @NotNull
      private final String lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII;

      private IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI(String var3) {
         this.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII = var3;
      }

      @NotNull
      public final String a() {
         return this.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII;
      }

      public static lIIllIlIIllIIIlIIlIIlIIllIIllIIIllIIIlIlIIlIlIlIlIlIllIllIlIIlIIIllIlIIIlIIlIIlIIIlII.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI[] b() {
         return (lIIllIlIIllIIIlIIlIIlIIllIIllIIIllIIIlIlIIlIlIlIlIlIllIllIlIIlIIIllIlIIIlIIlIIlIIIlII.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI[])llIllIllIllllllIllIlIIIlIllIIlIlIllIllIllIIIllIIlIlIIIllllllllIllIlllllIlIIlIlIlllllI.clone();
      }

      public static lIIllIlIIllIIIlIIlIIlIIllIIllIIIllIIIlIlIIlIlIlIlIlIllIllIlIIlIIIllIlIIIlIIlIIlIIIlII.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI a(
         String var0
      ) {
         return Enum.valueOf(
            lIIllIlIIllIIIlIIlIIlIIllIIllIIIllIIIlIlIIlIlIlIlIlIllIllIlIIlIIIllIlIIIlIIlIIlIIIlII.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.class,
            var0
         );
      }

      @NotNull
      public static EnumEntries<lIIllIlIIllIIIlIIlIIlIIllIIllIIIllIIIlIlIIlIlIlIlIlIllIllIlIIlIIIllIlIIIlIIlIIlIIIlII.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI> c() {
         return lIIIIIIlllIlllllIlllIllIIIlIlllIllIlIllIIIlllIlIllIlIllllllIIlIIlIlllIIIlIIIlIIlIlIIl;
      }

      private static final IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI[] llIllIllIllllllIllIlIIIlIllIIlIlIllIllIllIIIllIIlIlIIIllllllllIllIlllllIlIIlIlIlllllI = d();
      private static final EnumEntries<IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI> lIIIIIIlllIlllllIlllIllIIIlIlllIllIlIllIIIlllIlIllIlIllllllIIlIIlIlllIIIlIIIlIIlIlIIl = kotlin.enums.EnumEntriesKt.enumEntries(llIllIllIllllllIllIlIIIlIllIIlIlIllIllIllIIIllIIlIlIIIllllllllIllIlllllIlIIlIlIlllllI);

      static {
         IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl = new llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll((kotlin.jvm.internal.DefaultConstructorMarker)null);
      }

      public static final class llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll {
         private static String a;

         private llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll() {
         }

         public llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll(kotlin.jvm.internal.DefaultConstructorMarker marker) {
            this();
         }

         @NotNull
         public final lIIllIlIIllIIIlIIlIIlIIllIIllIIIllIIIlIlIIlIlIlIlIlIllIllIlIIlIIIllIlIIIlIIlIIlIIIlII.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI a(
            @NotNull String var1
         ) {
            Object var10000 = IIlIIIIlIIIIlllllIlIIlIIllIIlIIllllIlllIlIIlIIlIllIIIIlIlIllIlIIlIlIlIIlIIIIlllIIlIIl.c();
            Intrinsics.checkNotNullParameter(var1, a);
            Iterable var3 = (Iterable)lIIllIlIIllIIIlIIlIIlIIllIIllIIIllIIIlIlIIlIlIlIlIlIllIllIlIIlIIIllIlIIIlIIlIIlIIIlII.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.c();
            Object var2 = var10000;
            Iterator var4 = var3.iterator();

            label24:
            while (true) {
               if (var4.hasNext()) {
                  Object var5 = var4.next();
                  var10000 = var5;

                  while (true) {
                     lIIllIlIIllIIIlIIlIIlIIllIIllIIIllIIIlIlIIlIlIlIlIlIllIllIlIIlIIIllIlIIIlIIlIIlIIIlII.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI var6 = (lIIllIlIIllIIIlIIlIIlIIllIIllIIIllIIIlIlIIlIlIlIlIlIllIllIlIIlIIIllIlIIIlIIlIIlIIIlII.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI)var10000;
                     boolean var7 = false;
                     if (!Intrinsics.areEqual(var6.a(), var1)) {
                        continue label24;
                     }

                     var10000 = var5;
                     if (var2 != null) {
                        break label24;
                     }
                  }
               }

               var10000 = null;
               break;
            }

            lIIllIlIIllIIIlIIlIIlIIllIIllIIIllIIIlIlIIlIlIlIlIlIllIllIlIIlIIIllIlIIIlIIlIIlIIIlII.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI var9 = (lIIllIlIIllIIIlIIlIIlIIllIIllIIIllIIIlIlIIlIlIlIlIlIllIllIlIIlIIIllIlIIIlIIlIIlIIIlII.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI)var10000;
            if ((lIIllIlIIllIIIlIIlIIlIIllIIllIIIllIIIlIlIIlIlIlIlIlIllIllIlIIlIIIllIlIIIlIIlIIlIIIlII.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI)var10000
               == null) {
               var9 = lIIllIlIIllIIIlIIlIIlIIllIIllIIIllIIIlIlIIlIlIlIlIlIllIllIlIIlIIIllIlIIIlIIlIIlIIIlII.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.IlIIlllIllIIlIlllIlIIlIIlIIIlllIIIllIlIllllllIlllIIIIIIlIlIIIIllIIlllIIlIlIIIIlllllII;
            }

            return var9;
         }

         // $VF: Irreducible bytecode was duplicated to produce valid code
         static {
   pxClinit: {
            char[] var10003 = "f_2P~".toCharArray();
            int var10004 = var10003.length;
            int var0 = 0;
            byte var6 = 5;
            char[] var10002 = var10003;
            int var1 = var10004;
            byte var10;
            char[] var10005;
            int var10006;
            if (var10004 <= 1) {
               var10005 = var10003;
               var10 = 5;
               var10006 = var0;
            } else {
               var6 = 5;
               var1 = var10004;
               if (var10004 <= var0) {
                  String var9 = new String(var10003).intern();
                  byte var4 = -1;
                  a = var9;
                  break pxClinit;
               }

               var10005 = var10003;
               var10 = 5;
               var10006 = var0;
            }

            while (true) {
               var10005[var10006] = (char)(var10005[var10006] ^ var10 ^ switch (var0 % 7) {
                  case 0 -> 21;
                  case 1 -> 59;
                  case 2 -> 91;
                  case 3 -> 32;
                  case 4 -> 30;
                  case 5 -> 80;
                  default -> 53;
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

   private static final IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI[] d() {
      return new IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI[]{IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl, lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI, IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII, IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI, IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll, lIlIIllIIIIIIIIlIllIllIllIIIlIlllIlIlIllIlIIlllIllIIIllllllIlIlIIlIIIllIIIlIIlIIIIlll, IlIIlllIllIIlIlllIlIIlIIlIIIlllIIIllIlIllllllIlllIIIIIIlIlIIIIllIIlllIIlIlIIIIlllllII};
   }

   }

   public static void a(
      me.octo.client.utils.lIIllIlIIllIIIlIIlIIlIIllIIllIIIllIIIlIlIIlIlIlIlIlIllIllIlIIlIIIllIlIIIlIIlIIlIIIlII var0,
      int var1,
      boolean var2,
      int var3,
      java.lang.Object var4
   ) {
      if ((var3 & 2) != 0) {
         var2 = false;
      }
      
      var0.a(var1, var2);
   }

   public static boolean a(
      me.octo.client.utils.lIIllIlIIllIIIlIIlIIlIIllIIllIIIllIIIlIlIIlIlIlIlIlIllIllIlIIlIIIllIlIIIlIIlIIlIIIlII var0,
      boolean var1,
      int var2,
      java.lang.Object var3
   ) {
      int[] guard = IIlIIIIlIIIIlllllIlIIlIIllIIlIIllllIlllIlIIlIIlIllIIIIlIlIllIlIIlIlIlIIlIIIIlllIIlIIl.c();
      if (guard == null) {
         return (var2 & 1) != 0;
      }
      if ((var2 & 1) != 0) {
         var1 = false;
      }
      
      return var0.e(var1);
   }

   public static void b(
      me.octo.client.utils.lIIllIlIIllIIIlIIlIIlIIllIIllIIIllIIIlIlIIlIlIlIlIlIllIllIlIIlIIIllIlIIIlIIlIIlIIIlII var0,
      int var1,
      boolean var2,
      int var3,
      java.lang.Object var4
   ) {
      if ((var3 & 2) != 0) {
         var2 = false;
      }
      
      var0.b(var1, var2);
   }

   public static void c(
      me.octo.client.utils.lIIllIlIIllIIIlIIlIIlIIllIIllIIIllIIIlIlIIlIlIlIlIlIllIllIlIIlIIIllIlIIIlIIlIIlIIIlII var0,
      int var1,
      boolean var2,
      int var3,
      java.lang.Object var4
   ) {
      if ((var3 & 2) != 0) {
         var2 = false;
      }
      
      var0.c(var1, var2);
   }
}
