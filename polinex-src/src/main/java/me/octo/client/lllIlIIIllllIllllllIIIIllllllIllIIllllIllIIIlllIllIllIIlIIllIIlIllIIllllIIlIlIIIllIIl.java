package me.octo.client;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Set;
import kotlin.Triple;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import me.octo.client.events.impl.IlIIIlIlIIlIlllIlIIlIIllIllIlllllIIIlIllllIlIIIlIlIlllllIIIIIllIlllIlIlllllIlllIlIIll;
import me.octo.client.events.impl.llIlIllIllIllIlIllllIIlIlllIIIlllIlIllIllIIlIIIlIIlIIllllllIIlIlIIllIIIlIlIllIIllIllI;
import me.octo.client.events.impl.base.annotations.SubscribeEvent;
import me.octo.client.utils.IIllIIIlIllllIlIlIIIlIIIlIIIlIIllIIllIIlIllIIIIlIlIIllIIllIIllllIlIIllIIIIIIllIllIlll;
import me.octo.client.utils.IlIIIllIllIIIIIIIIllIIIIIlIlIIIlIllIlllIlIlIlIIIllIlIIIlIIlIlIllIllIIlllIlllIllllIlIl;
import me.octo.client.utils.lIIllIIIlllIIIlIIIIllllllIIlllIIllllIIIllllllllIIlIIIlllIllllIlllIllIIIIIIllIIIlllIlI;
import me.octo.client.utils.lllIlIIllIlIIIIIllllIllIlllllIlIIIIIIlIlIllIIlIIlllIllIlllllIIIIIIlIIIIIlIllllIlllIll;
import me.octo.client.utils.player.llIlIIIIlIlllIIllllIIllIllIIIlIIIIIIIlIIIllIIllIllllllllllIllIIIllIlIlIlIlIIlIIIllIII;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class lllIlIIIllllIllllllIIIIllllllIllIIllllIllIIIlllIllIllIIlIIllIIlIllIIllllIIlIlIIIllIIl
   extends IllllllIllIIIllIllIIlIIIllIllIlIlIlIllllllllIIlllIllllIllIlIIIIlIIlIIIlIIlIlIIlIIIIlI {
   @NotNull
   public static lllIlIIIllllIllllllIIIIllllllIllIIllllIllIIIlllIllIllIIlIIllIIlIllIIllllIIlIlIIIllIIl.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll lIllllIlllIIllIllllllIIIIIIIIIIllIIlllIIIlllIIlIIIIllIIllIIllIIllIIIIlllIIIlIlllIlIlI;
   private boolean lIlIllIlIlIIlIllIlllllIlIllIlIIllIlIIIIlllIIIIlIIIIIlllIIIlIIIIlIIIIllllllIIIIllIIllI;
   @NotNull
   private final lIIllIIIlllIIIlIIIIllllllIIlllIIllllIIIllllllllIIlIIIlllIllllIlllIllIIIIIIllIIIlllIlI IIlIllIIlllllIlIlllllllIllllIIlIIIllIIllIIllIlIIIllllIIIlllIllIIIIlIlIIIllIllllIlIlll;
   @NotNull
   private final lIIllIIIlllIIIlIIIIllllllIIlllIIllllIIIllllllllIIlIIIlllIllllIlllIllIIIIIIllIIIlllIlI llllIIlIIIIlIIllIIIIIllIlIlIllIlIllllIlllIIlIllIIlIIIIllllllIllllIIllIIlIIlIlllIlllll;
   private boolean llIlIIllIIllIIlIIlIlIlIIlIlllIlIlIIIIllIlllIlIllIIlIIIIIIIlIIllllIIIIlIIllIlIIIIIllll;
   private boolean IIIlllIIlIIIIlIIIIIllIIIIlllIllIlIIIlllIlIlllllllllIlIIIllIIlIIlllIlIlllIllIllIIIIIII;
   private int llIllIIIlllIlIIIIlIlIIlIlIllllIlIlllIIlllllIlIllllIIllIIllllIIIllIIIlIIlIIlllIlllllIl;
   @Nullable
   private IllllllIllIIIllIllIIlIIIllIllIlIlIlIllllllllIIlllIllllIllIlIIIIlIIlIIIlIIlIlIIlIIIIlI.IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll lIIIllIlIIIlllIIllIIlllIIIlIIIllIIlIlllllllllIIIIIIllllllIllIllIIlIIIIIllIIIllIIIIlIl;
   private int IllIllIIllIIIIlIIlIlIIlIllIIIlIIlllIlIllIIlIlIIlllllIIIlIlIlIllIIIIIIlIlIIIIlllIllllI;
   private int lIlIIIIIlIlIIIllIIIIlIlIllllllllllIIIIIIIIIIllIIlIlIIIlllIllIIlIIIlllIlIlIlIlllllIlII;
   @Nullable
   private Vec3 llIlllIlIIllIlIllIIIIIIlllllIlIlIllIlIllIIIlIIIIIlIllIlIllIIIlllIllIlIIIllIllIIlIlllI;
   @NotNull
   private final lIIllIIIlllIIIlIIIIllllllIIlllIIllllIIIllllllllIIlIIIlllIllllIlllIllIIIIIIllIIIlllIlI lIIIIIlIlIIIIIIlIIlIIIlIlIIIllIlIIlIlIlllIllIllIIIlIlIllIlIlIlIIIIIIIIIllIIIlIIIIllII;
   @NotNull
   private static lllIlIIIllllIllllllIIIIllllllIllIIllllIllIIIlllIllIllIIlIIllIIlIllIIllllIIlIlIIIllIIl lIllllIIIIIIlIlIIlIIlIlIllIIIlllllIlllIIIIlIlllIIIlIIlIIllllIllllIllIlIIllIlIllIIIlII;
   @NotNull
   private static BlockPos IIIllIIlIIlllllIlIlIIIIllIIIIlIlIlllIlIlIlIlIIlIIIlIIllIllIIIIIllllllIlIlIIIIIIIlllll;
   @NotNull
   private static lIllllIlIlIlIlIIIlIlIllIIlIIIlIIIIIllllIllllIIlIllIlIIllIlIlIIIllllIllIIlIIIlllIIllII lIIlIIIIIIIIIIlIlllIlIlIIlllIlIllIIIIIlllIlIlIlllIIIlIlllllllllllllllllllIIIllIIIlIIl;
   @NotNull
   private static lIIIIIIIIlIlIlIlIIIlIlIllIIIlIIllIIllIlIlIIlIIIlIlIIIIIIIIllIllIIllllllIlIIlIIllIIlIl IIllIIllIllIIlIlIlIllIlIIlIIlIIlIIIIIlIIIIIllIllIIIIIllllIIIlIIllllIIIIllIIllIllIllll;
   @NotNull
   private static Set<? extends lllIlIIllIIlIlIlIllIllIIlIllIIlIlllIIlIIlIIIIlIIlIIIlIlIIlIIIlIIllllIIIIIllllllIIllll> IIIlIIllIIlIlIlIlllIIIIlIlIIIIlIllllllIIlllIllIlllIlIllIIllllIIIllllIIlIlIllIIIIllIll;
   @Nullable
   private static lllIlIIllIIlIlIlIllIllIIlIllIIlIlllIIlIIlIIIIlIIlIIIlIlIIlIIIlIIllllIIIIIllllllIIllll lIIIIlIIIIlIIllIlIlIIlIlIlIIlIIlIllIIllllIlIllIllIIllIIIIllllllIlIlIlIIllIIlIIIlIlllI;
   @Nullable
   private static String llIlllIlIlllllllIlllIIlllIlIIIllllIIlIlIIIIIIIIlIIIIIIIIlIIllIIIIIIIIlIllllIlllIlllIl;
   @NotNull
   private static Set<String> lIlIIlIIIlIllIIIlIIIIlllllllllIIlllIlIllllIIIIIIlIlIIlIIIIIllIllllIllllIlllIlIlIlllII;
   @NotNull
   private static lIIlIIIIIIlIIlIIIIlIIIlllIlllIIIllIllIllIlIIlIlIIIIllIIllIIIIlIIllllIIlIllIlIllllIlll IIIIIIIIllIllIIIlIllIllllIlIIlIIIIllIIIIIllIIIllIIlllIIlIIIlIIllIIllIIlIlIIIIIIIlllII;
   @NotNull
   private static List<ItemStack> lIlIlIIllIIIllIIlllllIlIIlIllIlIIlIllIIIlIIlllIlIllllllllllIIIIlIIIlIllIIlIlIlIlIlIIl;
   private static boolean IllllIlIIllIlIlIlllIlllIIllIIlIllIIlIIIIllIllIIIIllIIlIlIlIIlIllIIIllIlIllIlIlllIlIll;
   private static String[] h;
   private static String[] i;

   private lllIlIIIllllIllllllIIIIllllllIllIIllllIllIIIlllIllIllIIlIIllIIlIllIIllllIIlIlIIIllIIl() {
      short var10001 = -15326;
      short var10002 = 2698;
      var10002 = -15299;
      short var10003 = 4276;
      me.octo.client.IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll var3 = me.octo.client.IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI;
      short var10004 = -15295;
      short var10005 = 10246;
      List var4 = CollectionsKt.emptyList();
      List var10006 = CollectionsKt.emptyList();
      IIlIIIIlllIIlIlIIlllllIllllllIIllllIllllIlIlIIllIlIIIIIIIllllIllIIlllIIIIlllIIlllIlll[] var1 = new IIlIIIIlllIIlIlIIlllllIllllllIIllllIllllIlIlIIllIlIIIIIIIllllIllIIlllIIIIlllIIlllIlll[]{
         IlIIIlIIIlIIIlIIlIIllIIIIlIllIllIlIlIIllllIIlIIIIIllIIIlIlllIIIlIIllIllIlIlllIllIllIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl
            .a(),
         IlIIIlIIIlIIIlIIlIIllIIIIlIllIllIlIlIIllllIIlIIIIIllIIIlIlllIIIlIIllIllIlIlllIllIllIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl
            .b(),
         IlIIIlIIIlIIIlIIlIIllIIIIlIllIllIlIlIIllllIIlIIIIIllIIIlIlllIIIlIIllIllIlIlllIllIllIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl
            .c(),
         IlIIIlIIIlIIIlIIlIIllIIIIlIllIllIlIlIIllllIIlIIIIIllIIIlIlllIIIlIIllIllIlIlllIllIllIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl
            .d()
      };
      super("Museum Macro", "Grows your museum automatically.", var3, "Rift", var4, var10006, false, var1);
      this.IIlIllIIlllllIlIlllllllIllllIIlIIIllIIllIIllIlIIIllllIIIlllIllIIIIlIlIIIllIllllIlIlll = new lIIllIIIlllIIIlIIIIllllllIIlllIIllllIIIllllllllIIlIIIlllIllllIlllIllIIIIIIllIIIlllIlI();
      this.llllIIlIIIIlIIllIIIIIllIlIlIllIlIllllIlllIIlIllIIlIIIIllllllIllllIIllIIlIIlIlllIlllll = new lIIllIIIlllIIIlIIIIllllllIIlllIIllllIIIllllllllIIlIIIlllIllllIlllIllIIIIIIllIIIlllIlI();
      this.llIlIIllIIllIIlIIlIlIlIIlIlllIlIlIIIIllIlllIlIllIIlIIIIIIIlIIllllIIIIlIIllIlIIIIIllll = true;
      this.IllIllIIllIIIIlIIlIlIIlIllIIIlIIlllIlIllIIlIlIIlllllIIIlIlIlIllIIIIIIlIlIIIIlllIllllI = -1;
      this.lIIIIIlIlIIIIIIlIIlIIIlIlIIIllIlIIlIlIlllIllIllIIIlIlIllIlIlIlIIIIIIIIIllIIIlIIIIllII = new lIIllIIIlllIIIlIIIIllllllIIlllIIllllIIIllllllllIIlIIIlllIllllIlllIllIIIIIIllIIIlllIlI();
   }

   public final boolean a5() {
      return this.lIlIllIlIlIIlIllIlllllIlIllIlIIllIlIIIIlllIIIIlIIIIIlllIIIlIIIIlIIIIllllllIIIIllIIllI;
   }

   public final void e(boolean var1) {
      this.lIlIllIlIlIIlIllIlllllIlIllIlIIllIlIIIIlllIIIIlIIIIIlllIIIlIIIIlIIIIllllllIIIIllIIllI = var1;
   }

   @NotNull
   public final lIIllIIIlllIIIlIIIIllllllIIlllIIllllIIIllllllllIIlIIIlllIllllIlllIllIIIIIIllIIIlllIlI a6() {
      return this.IIlIllIIlllllIlIlllllllIllllIIlIIIllIIllIIllIlIIIllllIIIlllIllIIIIlIlIIIllIllllIlIlll;
   }

   @NotNull
   public final lIIllIIIlllIIIlIIIIllllllIIlllIIllllIIIllllllllIIlIIIlllIllllIlllIllIIIIIIllIIIlllIlI a7() {
      return this.llllIIlIIIIlIIllIIIIIllIlIlIllIlIllllIlllIIlIllIIlIIIIllllllIllllIIllIIlIIlIlllIlllll;
   }

   public final boolean a8() {
      return this.llIlIIllIIllIIlIIlIlIlIIlIlllIlIlIIIIllIlllIlIllIIlIIIIIIIlIIllllIIIIlIIllIlIIIIIllll;
   }

   public final void f(boolean var1) {
      this.llIlIIllIIllIIlIIlIlIlIIlIlllIlIlIIIIllIlllIlIllIIlIIIIIIIlIIllllIIIIlIIllIlIIIIIllll = var1;
   }

   public final boolean a9() {
      return this.IIIlllIIlIIIIlIIIIIllIIIIlllIllIlIIIlllIlIlllllllllIlIIIllIIlIIlllIlIlllIllIllIIIIIII;
   }

   public final void g(boolean var1) {
      this.IIIlllIIlIIIIlIIIIIllIIIIlllIllIlIIIlllIlIlllllllllIlIIIllIIlIIlllIlIlllIllIllIIIIIII = var1;
   }

   public final int a_() {
      return this.llIllIIIlllIlIIIIlIlIIlIlIllllIlIlllIIlllllIlIllllIIllIIllllIIIllIIIlIIlIIlllIlllllIl;
   }

   public final void a(int var1) {
      this.llIllIIIlllIlIIIIlIlIIlIlIllllIlIlllIIlllllIlIllllIIllIIllllIIIllIIIlIIlIIlllIlllllIl = var1;
   }

   @Override
   public void aC() {
      lllIlIIllIlIIIIIllllIllIlllllIlIIIIIIlIlIllIIlIIlllIllIlllllIIIIIIlIIIIIlIllllIlllIll[] guard = lllIlIIIllllIllllllIIIIllllllIllIIllllIllIIIlllIllIllIIlIIllIIlIllIIllllIIlIlIIIllIIl.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll.k();
      if (IllllIlIIllIlIlIlllIlllIIllIIlIllIIlIIIIllIllIIIIllIIlIlIlIIlIllIIIllIlIllIlIlllIlIll) {
         var state = this.W();
         var pending = guard == null ? null : lIIIIlIIIIlIIllIlIlIIlIlIlIIlIIlIllIIllllIlIllIllIIllIIIIllllllIlIlIlIIllIIlIIIlIlllI;
         String name = pending == null ? null : pending.a();
         boolean bought = llllllIlllllIlIlIIlIlIIIlIlIIIlIIIlllIIlllIlllIIllIlIIIlIllIlIllllIlIlIlIIlllllllllIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.g();
         me.octo.client.utils.player.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.g("MuseumMacro requested stop. state=" + state + " toBuy=" + name + " itemBought=" + bought);
         IllllIlIIllIlIlIlllIlllIIllIIlIllIIlIIIIllIllIIIIllIIlIlIlIIlIllIIIllIlIllIlIlllIlIll = false;
         this.N();
         return;
      }

      var previous = this.lIIIllIlIIIlllIIllIIlllIIIlIIIllIIlIlllllllllIIIIIIllllllIllIllIIlIIIIIllIIIllIIIIlIl;
      if (guard != null && previous != this.W()) {
         var state = this.W();
         var helper = llIIlIlllIlIllIllIllIlIlIlllllIlllIIIIlIIllIIIlIllIlIlIlIIIIIIlllIlIlllIlllIllIlIlIIl.a();
         String helperName = helper == null ? "none" : helper.getClass().getSimpleName();
         boolean started = this.IIIlllIIlIIIIlIIIIIllIIIIlllIllIlIIIlllIlIlllllllllIlIIIllIIlIIlllIlIlllIllIllIIIIIII;
         boolean scanned = llllllIlllllIlIlIIlIlIIIlIlIIIlIIIlllIIlllIlllIIllIlIIIlIllIlIllllIlIlIlIIlllllllllIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.e();
         boolean needGui = llllllIlllllIlIlIIlIlIIIlIlIIIlIIIlllIIlllIlllIIllIlIIIlIllIlIllllIlIlIlIIlllllllllIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.f();
         boolean bought = llllllIlllllIlIlIIlIlIIIlIlIIIlIIIlllIIlllIlllIIllIlIIIlIllIlIllllIlIlIlIIlllllllllIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.g();
         var pending = lIIIIlIIIIlIIllIlIlIIlIlIlIIlIIlIllIIllllIlIllIllIIllIIIIllllllIlIlIlIIllIIlIIIlIlllI;
         String name = pending == null ? null : pending.a();
         me.octo.client.utils.player.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.g("MuseumMacro state -> " + state + " | helper=" + helperName
            + " travelStarted=" + started + " museumScanned=" + scanned + " needGui=" + needGui + " itemBought=" + bought + " toBuy=" + name);
         this.lIIIllIlIIIlllIIllIIlllIIIlIIIllIIlIlllllllllIIIIIIllllllIllIllIIlIIIIIllIIIllIIIIlIl = this.W();
      }

      int phase = (guard == null ? previous : this.W()).ordinal();
      // The null guard sends the dispatch number directly to the branch at 491.
      if (guard == null || phase == IllllllIllIIIllIllIIlIIIllIllIlIlIlIllllllllIIlllIllllIllIlIIIIlIIlIIIlIIlIlIIlIIIIlI.IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII.ordinal()) {
         if (guard == null || !lIIlIIIIIIIIIIlIlllIlIlIIlllIlIllIIIIIlllIlIlIlllIIIlIlllllllllllllllllllIIIllIIIlIIl.a() || !lIIlIIIIIIIIIIlIlllIlIlIIlllIlIllIIIIIlllIlIlIlllIIIlIlllllllllllllllllllIIIllIIIlIIl.c()) {
            boolean requested = guard == null
               ? phase == IllllllIllIIIllIllIIlIIIllIllIlIlIlIllllllllIIlllIllllIllIlIIIIlIIlIIIlIIlIlIIlIIIIlI.IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII.ordinal() || phase == IllllllIllIIIllIllIIlIIIllIllIlIlIlIllllllllIIlllIllllIllIlIIIIlIIlIIIlIIlIlIIlIIIIlI.IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll.lIlIllIlIlIIlIllIlllllIlIllIlIIllIlIIIIlllIIIIlIIIIIlllIIIlIIIIlIIIIllllllIIIIllIIllI.ordinal()
                  || phase == IllllllIllIIIllIllIIlIIIllIllIlIlIlIllllllllIIlllIllllIllIlIIIIlIIlIIIlIIlIlIIlIIIIlI.IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll.llIlIIllIIllIIlIIlIlIlIIlIlllIlIlIIIIllIlllIlIllIIlIIIIIIIlIIllllIIIIlIIllIlIIIIIllll.ordinal() || phase == IllllllIllIIIllIllIIlIIIllIllIlIlIlIllllllllIIlllIllllIllIlIIIIlIIlIIIlIIlIlIIlIIIIlI.IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll.llllIIlIIIIlIIllIIIIIllIlIlIllIlIllllIlllIIlIllIIlIIIIllllllIllllIIllIIlIIlIlllIlllll.ordinal()
               : llllllIlllllIlIlIIlIlIIIlIlIIIlIIIlllIIlllIlllIIllIlIIIlIllIlIllllIlIlIlIIlllllllllIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.a();
            if (!requested && llIIlIlllIlIllIllIllIlIlIlllllIlllIIIIlIIllIIIlIllIlIlIlIIIIIIlllIlIlllIlllIllIlIlIIl.a() == null) {
               me.octo.client.utils.player.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.g("MuseumMacro requesting bank scan before travel");
               llllllIlllllIlIlIIlIlIIIlIlIIIlIIIlllIIlllIlllIIllIlIIIlIllIlIllllIlIlIlIIlllllllllIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.a(true);
            }
            return;
         }
         if (!this.IIIlllIIlIIIIlIIIIIllIIIIlllIllIlIIIlllIlIlllllllllIlIIIllIIlIIlllIlIlllIllIllIIIIIII) {
            me.octo.client.utils.player.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.g("MuseumMacro starting travel to museum");
            this.a(IIIIIIIIlIIIIIlIlllIllllIllllIlIlllIIllIIlllIIIlIIIlllIlIlIlIIlllIIlllIIIIIlIIIlIIllI.lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI, 1000);
            this.IIIlllIIlIIIIlIIIIIllIIIIlllIllIlIIIlllIlIlllllllllIlIIIllIIlIIlllIlIlllIllIllIIIIIII = true;
            this.llIlllIlIIllIlIllIIIIIIlllllIlIlIllIlIllIIIlIIIIIlIllIlIllIIIlllIllIlIIIllIllIIlIlllI = null;
            this.lIlIIIIIlIlIIIllIIIIlIlIllllllllllIIIIIIIIIIllIIlIlIIIlllIllIIlIIIlllIlIlIlIlllllIlII = 0;
            this.lIIIIIlIlIIIIIIlIIlIIIlIlIIIllIlIIlIlIlllIllIllIIIlIlIllIlIlIlIIIIIIIIIllIIIlIIIIllII.f();
         }
         if (!llllllIlllllIlIlIIlIlIIIlIlIIIlIIIlllIIlllIlllIIllIlIIIlIllIlIllllIlIlIlIIlllllllllIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.f() && !this.aK()) {
            return;
         }
         if (!llllllIlllllIlIlIIlIlIIIlIlIIIlIIIlllIIlllIlllIIllIlIIIlIllIlIllllIlIlIlIIlllllllllIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.f() && llIIlIlllIlIllIllIllIlIlIlllllIlllIIIIlIIllIIIlIllIlIlIlIIIIIIlllIlIlllIlllIllIlIlIIl.a() == null) {
            me.octo.client.utils.player.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.g("MuseumMacro travel completed, preparing Eleanor interaction");
            this.a("Checking your balance...", me.octo.client.utils.IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII);
            llllllIlllllIlIlIIlIlIIIlIlIIIlIIIlllIIlllIlllIIllIlIIIlIllIlIllllIlIlIlIIlllllllllIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.f(true);
         }
         if (me.octo.client.utils.player.IllIIlIIIIlIIIlIlIlllllIIIIlllllIlIllIllIIllIIlllIllllIIIlIIIllIIlIIIIllIlIlIIIlllIll.n()) {
            var screen = this.ap().screen;
            String screenName = screen == null ? "null" : screen.getClass().getSimpleName();
            me.octo.client.utils.player.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.g("MuseumMacro returning because screen=" + screenName
               + " museumScanned=" + llllllIlllllIlIlIIlIlIIIlIlIIIlIIIlllIIlllIlllIIllIlIIIlIllIlIllllIlIlIlIIlllllllllIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.e() + " needGui=" + llllllIlllllIlIlIIlIlIIIlIlIIIlIIIlllIIlllIlllIIllIlIIIlIllIlIllllIlIlIlIIlllllllllIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.f() + " itemBought=" + llllllIlllllIlIlIIlIlIIIlIlIIIlIIIlllIIlllIlllIIllIlIIIlIllIlIllllIlIlIlIIlllllllllIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.g());
            this.a(!llllllIlllllIlIlIIlIlIIIlIlIIIlIIIlllIIlllIlllIIllIlIIIlIllIlIllllIlIlIlIIlllllllllIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.e() ? IllllllIllIIIllIllIIlIIIllIllIlIlIlIllllllllIIlllIllllIllIlIIIIlIIlIIIlIIlIlIIlIIIIlI.IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll.lIlIllIlIlIIlIllIlllllIlIllIlIIllIlIIIIlllIIIIlIIIIIlllIIIlIIIIlIIIIllllllIIIIllIIllI
               : (llllllIlllllIlIlIIlIlIIIlIlIIIlIIIlllIIlllIlllIIllIlIIIlIllIlIllllIlIlIlIIlllllllllIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.g() ? IllllllIllIIIllIllIIlIIIllIllIlIlIlIllllllllIIlllIllllIllIlIIIIlIIlIIIlIIlIlIIlIIIIlI.IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll.llIlIIllIIllIIlIIlIlIlIIlIlllIlIlIIIIllIlllIlIllIIlIIIIIIIlIIllllIIIIlIIllIlIIIIIllll : IllllllIllIIIllIllIIlIIIllIllIlIlIlIllllllllIIlllIllllIllIlIIIIlIIlIIIlIIlIlIIlIIIIlI.IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll.llllIIlIIIIlIIllIIIIIllIlIlIllIlIllllIlllIIlIllIIlIIIIllllllIllllIIllIIlIIlIlllIlllll));
            return;
         }

         var distance = IlIIIllIllIIIIIIIIllIIIIIlIlIIIlIllIlllIlIlIlIIIllIlIIIlIIlIlIllIllIIlllIlllIllllIlIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl;
         Vec3 center = IIIllIIlIIlllllIlIlIIIIllIIIIlIlIlllIlIlIlIlIIlIIIlIIllIllIIIIIllllllIlIlIIIIIIIlllll.getCenter();
         Intrinsics.checkNotNullExpressionValue(center, "getCenter(...)");
         double approach = distance.b(center, false);
         if (approach >= 4.0D) {
            if (IllllllIllIIIllIllIIlIIIllIllIlIlIlIllllllllIIlllIllllIllIlIIIIlIIlIIIlIIlIlIIlIIIIlI.IllIlllIlIIlIlIllIlllIlIlIIIIIIIllllllIIIIIllIIIlIlIllllIlllIllIllllIllllIlllllIllIIl.e().d()
                  && !IllIllllIlIllIIIlIlIlIllllllllIlIlIIllIIIIIllllIIlllIllIlIlIIIIIlIlllIlllIllIIlllllll.a(IllllllIllIIIllIllIIlIIIllIllIlIlIlIllllllllIIlllIllllIllIlIIIIlIIlIIIlIIlIlIIlIIIIlI.IllIlllIlIIlIlIllIlllIlIlIIIIIIIllllllIIIIIllIIIlIlIllllIlllIllIllllIllllIlllllIllIIl.e(), IIIllIIlIIlllllIlIlIIIIllIIIIlIlIlllIlIlIlIlIIlIIIlIIllIllIIIIIllllllIlIlIIIIIIIlllll, null, true, 2, null)) {
               me.octo.client.utils.player.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.h("Couldn't path to Eleanor.");
               this.N();
            }
            return;
         }
         if (!IllllllIllIIIllIllIIlIIIllIllIlIlIlIllllllllIIlllIllllIllIlIIIIlIIlIIIlIIlIlIIlIIIIlI.IllIlllIlIIlIlIllIlllIlIlIIIIIIIllllllIIIIIllIIIlIlIllllIlllIllIllllIllllIlllllIllIIl.e().d()) {
            IllllllIllIIIllIllIIlIIIllIllIlIlIlIllllllllIIlllIllllIllIlIIIIlIIlIIIlIIlIlIIlIIIIlI.IllIlllIlIIlIlIllIlllIlIlIIIIIIIllllllIIIIIllIIIlIlIllllIlllIllIllllIllllIlllllIllIIl.e().k();
         }

         // The sorted diagnostic list and the first matching entity use separate world snapshots.
         var level = this.ap().level;
         Iterable<Entity> entities = level == null ? null : level.entitiesForRendering();
         var sequence = entities == null ? null : CollectionsKt.asSequence(entities);
         kotlin.sequences.Sequence<Triple> entries = sequence == null ? null
            : kotlin.sequences.SequencesKt.map(sequence, lllIlIIIllllIllllllIIIIllllllIllIIllllIllIIIlllIllIllIIlIIllIIlIllIIllllIIlIlIIIllIIl::a);
         var filtered = entries == null ? null : kotlin.sequences.SequencesKt.filter(entries, lllIlIIIllllIllllllIIIIllllllIllIIllllIllIIIlllIllIllIIlIIllIIlIllIIllllIIlIlIIIllIIl::a);
         var sorted = filtered == null ? null
            : kotlin.sequences.SequencesKt.sortedWith(filtered, new lllIlIIIllllIllllllIIIIllllllIllIIllllIllIIIlllIllIllIIlIIllIIlIllIIllllIIlIlIIIllIIl$IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll<Triple>());
         var nearby = sorted == null ? null : kotlin.sequences.SequencesKt.toList(sorted);
         if (nearby == null) {
            nearby = CollectionsKt.emptyList();
         }
         String details = CollectionsKt.joinToString(nearby, " | ", "", "", -1, "...", lllIlIIIllllIllllllIIIIllllllIllIIllllIllIIIlllIllIllIIlIIllIIlIllIIllllIIlIlIIIllIIl::b);
         me.octo.client.utils.player.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.g("MuseumMacro nearby Eleanor-like entities=" + details);

         var searchLevel = this.ap().level;
         Iterable<Entity> candidates = searchLevel == null ? null : searchLevel.entitiesForRendering();
         Entity eleanor = null;
         if (candidates != null) {
            for (Entity entity : candidates) {
               var cleaner = IIllIIIlIllllIlIlIIIlIIIlIIIlIIllIIllIIlIllIIIIlIlIIllIIllIIllllIlIIllIIIIIIllIllIlll.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI;
               String text = entity.getName().getString();
               Intrinsics.checkNotNullExpressionValue(text, "getString(...)");
               String name = cleaner.a(text);
               if (kotlin.text.StringsKt.contains(name, "Eleanor", false)) {
                  var metric = IlIIIllIllIIIIIIIIllIIIIIlIlIIIlIllIlllIlIlIlIIIllIlIIIlIIlIlIllIllIIlllIlllIllllIlIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl;
                  Intrinsics.checkNotNull(entity);
                  if (metric.b(llIlIIIIlIlllIIllllIIllIllIIIlIIIIIIIlIIIllIIllIllllllllllIllIIIllIlIlIlIlIIlIIIllIII.a(entity), true) < 10.0D) {
                     eleanor = entity;
                     break;
                  }
               }
            }
         }
         if (eleanor == null) {
            this.llIllIIIlllIlIIIIlIlIIlIlIllllIlIlllIIlllllIlIllllIIllIIllllIIIllIIIlIIlIIlllIlllllIl++;
            if (this.llIllIIIlllIlIIIIlIlIIlIlIllllIlIlllIIlllllIlIllllIIllIIllllIIIllIIIlIIlIIlllIlllllIl == 1 || this.llIllIIIlllIlIIIIlIlIIlIlIllllIlIlllIIlllllIlIllllIIllIIllllIIIllIIIlIIlIIlllIlllllIl % 20 == 0) {
               int retries = this.llIllIIIlllIlIIIIlIlIIlIlIllllIlIlllIIlllllIlIllllIIllIIllllIIIllIIIlIIlIIlllIlllllIl;
               var player = this.ap().player;
               Vec3 pos = player == null ? null : llIlIIIIlIlllIIllllIIllIllIIIlIIIIIIIlIIIllIIllIllllllllllIllIIIllIlIlIlIlIIlIIIllIII.a(player);
               me.octo.client.utils.player.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.g("MuseumMacro could not find Eleanor near approach pos. retries=" + retries + " playerPos=" + pos);
               this.IllIllIIllIIIIlIIlIlIIlIllIIIlIIlllIlIllIIlIlIIlllllIIIlIlIlIllIIIIIIlIlIIIIlllIllllI = this.llIllIIIlllIlIIIIlIlIIlIlIllllIlIlllIIlllllIlIllllIIllIIllllIIIllIIIlIIlIIlllIlllllIl;
            }
            if (this.llIllIIIlllIlIIIIlIlIIlIlIllllIlIlllIIlllllIlIllllIIllIIllllIIIllIIIlIIlIIlllIlllllIl > 200) {
               me.octo.client.utils.player.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.h("Couldn't find Eleanor near the museum desk.");
               me.octo.client.utils.player.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.g("MuseumMacro disabling because Eleanor was not found near approach position");
               this.N();
            }
            return;
         }
         if (this.IllIllIIllIIIIlIIlIlIIlIllIIIlIIlllIlIllIIlIlIIlllllIIIlIlIlIllIIIIIIlIlIIIIlllIllllI != -1) {
            me.octo.client.utils.player.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.g("MuseumMacro found Eleanor after " + this.llIllIIIlllIlIIIIlIlIIlIlIllllIlIlllIIlllllIlIllllIIllIIllllIIIllIIIlIIlIIlllIlllllIl
               + " retries at " + me.octo.client.utils.player.IIlllIlIIIlllllllIIlllllIIIlIIllIIlllIlllllIIlIllllIIlllIIllllIIlIlIllllIllIlllllIlll.a(eleanor));
            this.IllIllIIllIIIIlIIlIlIIlIllIIIlIIlllIlIllIIlIlIIlllllIIIlIlIlIllIIIIIIlIlIIIIlllIllllI = -1;
            this.llIllIIIlllIlIIIIlIlIIlIlIllllIlIlllIIlllllIlIllllIIllIIllllIIIllIIIlIIlIIlllIlllllIl = 0;
         }
         String type = eleanor.getClass().getSimpleName();
         var cleaner = IIllIIIlIllllIlIlIIIlIIIlIIIlIIllIIllIIlIllIIIIlIlIIllIIllIIllllIlIIllIIIIIIllIllIlll.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI;
         String text = eleanor.getName().getString();
         Intrinsics.checkNotNullExpressionValue(text, "getString(...)");
         String name = cleaner.a(text);
         Vec3 pos = me.octo.client.utils.player.IIlllIlIIIlllllllIIlllllIIIlIIllIIlllIlllllIIlIllllIIlllIIllllIIlIlIllllIllIlllllIlll.a(eleanor);
         me.octo.client.utils.player.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.g("MuseumMacro selected Eleanor class=" + type + " name=" + name + " pos=" + pos);

         double range = IlIIIllIllIIIIIIIIllIIIIIlIlIIIlIllIlllIlIlIlIIIllIlIIIlIIlIlIllIllIIlllIlllIllllIlIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.b(me.octo.client.utils.player.IIlllIlIIIlllllllIIlllllIIIlIIllIIlllIlllllIIlIllllIIlllIIllllIIlIlIllllIllIlllllIlll.a(eleanor), true);
         var hit = me.octo.client.utils.player.IllIIlIIIIlIIIlIlIlllllIIIIlllllIlIllIllIIllIIlllIllllIIIlIIIllIIlIIIIllIlIlIIIlllIll.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.H();
         Entity mouseOver = hit == null ? null : hit.getEntity();
         var hoverComponent = mouseOver == null ? null : mouseOver.getName();
         String hoverText = hoverComponent == null ? null : hoverComponent.getString();
         String hoverName = hoverText == null ? null : IIllIIIlIllllIlIlIIIlIIIlIIIlIIllIIllIIlIllIIIIlIlIIllIIllIIllllIlIIllIIIIIIllIllIlll.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.a(hoverText);
         boolean hovering = mouseOver != null
            && (Intrinsics.areEqual(me.octo.client.utils.player.IIlllIlIIIlllllllIIlllllIIIlIIllIIlllIlllllIIlIllllIIlllIIllllIIlIlIllllIllIlllllIlll.a(mouseOver), me.octo.client.utils.player.IIlllIlIIIlllllllIIlllllIIIlIIllIIlllIlllllIIlIllllIIlllIIllllIIlIlIllllIllIlllllIlll.a(eleanor))
               || (hoverName != null && kotlin.text.StringsKt.contains(hoverName, "Eleanor", false)
                  && kotlin.text.StringsKt.contains(hoverName, "Goldsworth", false)));
         me.octo.client.utils.player.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.g("MuseumMacro distanceToEleanor=" + range
            + " mouseOver=" + (hoverName == null ? "null" : hoverName) + " hoveringEleanor=" + hovering);
         if (range < 4.0D && !me.octo.client.utils.player.lllIlIIIIllIIIlIllIllIlIIlIllIIlIlllIIlllIlIllIllIllIIIlllIIlIIIlIIIlIllIlllIIllIIIlI.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.i()) {
            me.octo.client.utils.player.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.g("MuseumMacro reached Eleanor range, rotating to interact");
            me.octo.client.utils.player.lllIlIIIIllIIIlIllIllIlIIlIllIIlIlllIIlllIlIllIllIllIIIlllIIlIIIlIIIlIllIlllIIllIIIlI.a(new IlllIIIIlIIIllIIlIllIIIllIIlIllIIIllIIlIIlIlIlIIIIllIlIIlIIIIIIIlIIlIIIlIlIIIlIIllIII(null, 0L, 3, null).a((net.minecraft.world.entity.LivingEntity)eleanor));
         }
         if (hovering && (llllllIlllllIlIlIIlIlIIIlIlIIIlIIIlllIIlllIlllIIllIlIIIlIllIlIllllIlIlIlIIlllllllllIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.f() || !llllllIlllllIlIlIIlIlIIIlIlIIIlIIIlllIIlllIlllIIllIlIIIlIllIlIllllIlIlIlIIlllllllllIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.e() || llllllIlllllIlIlIIlIlIIIlIlIIIlIIIlllIIlllIlllIIllIlIIIlIllIlIllllIlIlIlIIlllllllllIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.g())) {
            me.octo.client.utils.player.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.g("MuseumMacro interacting with Eleanor in TRAVEL. museumScanned="
               + llllllIlllllIlIlIIlIlIIIlIlIIIlIIIlllIIlllIlllIIllIlIIIlIllIlIllllIlIlIlIIlllllllllIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.e() + " needGui=" + llllllIlllllIlIlIIlIlIIIlIlIIIlIIIlllIIlllIlllIIllIlIIIlIllIlIllllIlIlIlIIlllllllllIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.f() + " itemBought=" + llllllIlllllIlIlIIlIlIIIlIlIIIlIIIlllIIlllIlllIIllIlIIIlIllIlIllllIlIlIlIIlllllllllIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.g());
            me.octo.client.utils.player.lllIlIIIIllIIIlIllIllIlIIlIllIIlIlllIIlllIlIllIllIllIIIlllIIlIIIlIIIlIllIlllIIllIIIlI.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.g();
            var player = this.ap().player;
            var inventory = player == null ? null : player.getInventory();
            if (inventory != null) {
               for (int slot = 0; slot < 9; slot++) {
                  ItemStack stack = inventory.getItem(slot);
                  Intrinsics.checkNotNullExpressionValue(stack, "getItem(...)");
                  if (stack.isEmpty()) {
                     inventory.setSelectedSlot(slot);
                     break;
                  }
               }
            }
            me.octo.client.utils.player.IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.j();
         }
         return;
      }

      if (phase == IllllllIllIIIllIllIIlIIIllIllIlIlIlIllllllllIIlllIllllIllIlIIIIlIIlIIIlIIlIlIIlIIIIlI.IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll.lIlIllIlIlIIlIllIlllllIlIllIlIIllIlIIIIlllIIIIlIIIIIlllIIIlIIIIlIIIIllllllIIIIllIIllI.ordinal()) {
         if (!me.octo.client.utils.player.IllIIlIIIIlIIIlIlIlllllIIIIlllllIlIllIllIIllIIlllIllllIIIlIIIllIIlIIIIllIlIlIIIlllIll.n()) {
            this.a(IllllllIllIIIllIllIIlIIIllIllIlIlIlIllllllllIIlllIllllIllIlIIIIlIIlIIIlIIlIlIIlIIIIlI.IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII);
            return;
         }
         if (!llllllIlllllIlIlIIlIlIIIlIlIIIlIIIlllIIlllIlllIIllIlIIIlIllIlIllllIlIlIlIIlllllllllIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.e() && !llllllIlllllIlIlIIlIlIIIlIlIIIlIIIlllIIlllIlllIIllIlIIIlIllIlIllllIlIlIlIIlllllllllIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.b()) {
            me.octo.client.utils.player.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.g("MuseumMacro requesting museum scan helper");
            llllllIlllllIlIlIIlIlIIIlIlIIIlIIIlllIIlllIlllIIllIlIIIlIllIlIllllIlIlIlIIlllllllllIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.b(true);
         }
         return;
      }

      boolean queued = phase == IllllllIllIIIllIllIIlIIIllIllIlIlIlIllllllllIIlllIllllIllIlIIIIlIIlIIIlIIlIlIIlIIIIlI.IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll.llIlIIllIIllIIlIIlIlIlIIlIlllIlIlIIIIllIlllIlIllIIlIIIIIIIlIIllllIIIIlIIllIlIIIIIllll.ordinal();
      boolean armorSet = false;
      if (queued) {
         if (!llllllIlllllIlIlIIlIlIIIlIlIIIlIIIlllIIlllIlllIIllIlIIIlIllIlIllllIlIlIlIIlllllllllIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.g()) {
            this.a(IllllllIllIIIllIllIIlIIIllIllIlIlIlIllllllllIIlllIllllIllIlIIIIlIIlIIIlIIlIlIIlIIIIlI.IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll.llllIIlIIIIlIIllIIIIIllIlIlIllIlIllllIlllIIlIllIIlIIIIllllllIllllIIllIIlIIlIlllIlllll);
            return;
         }
         if (IIIlIIllIIlIlIlIlllIIIIlIlIIIIlIllllllIIlllIllIlllIlIllIIllllIIIllllIIlIlIllIIIIllIll.isEmpty()) {
            var pending = lIIIIlIIIIlIIllIlIlIIlIlIlIIlIIlIllIIllllIlIllIllIIllIIIIllllllIlIlIlIIllIIlIIIlIlllI;
            String name = pending == null ? null : pending.a();
            me.octo.client.utils.player.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.g("MuseumMacro requesting add-item helper for bought item " + name + " uuid=" + llIlllIlIlllllllIlllIIlllIlIIIllllIIlIlIIIIIIIIlIIIIIIIIlIIllIIIIIIIIlIllllIlllIlllIl);
            llllllIlllllIlIlIIlIlIIIlIlIIIlIIIlllIIlllIlllIIllIlIIIlIllIlIllllIlIlIlIIlllllllllIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.g(false);
            llllllIlllllIlIlIIlIlIIIlIlIIIlIIIlllIIlllIlllIIllIlIIIlIllIlIllllIlIlIlIIlllllllllIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.d(true);
            return;
         }
         llllllIlllllIlIlIIlIlIIIlIlIIIlIIIlllIIlllIlllIIllIlIIIlIllIlIllllIlIlIlIIlllllllllIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.g(false);
         java.util.Iterator<?> it = IIIlIIllIIlIlIlIlllIIIIlIlIIIIlIllllllIIlllIllIlllIlIllIIllllIIIllllIIlIlIllIIIIllIll.iterator();
         if (!it.hasNext()) {
            throw new NoSuchElementException();
         }
         Object cheapest = it.next();
         if (it.hasNext()) {
            Double value = ((lllIlIIllIIlIlIlIllIllIIlIllIIlIlllIIlIIlIIIIlIIlIIIlIlIIlIIIlIIllllIIIIIllllllIIllll)cheapest).c();
            Intrinsics.checkNotNull(value);
            double min = value.doubleValue();
            do {
               Object next = it.next();
               Double price = ((lllIlIIllIIlIlIlIllIllIIlIllIIlIlllIIlIIlIIIIlIIlIIIlIlIIlIIIlIIllllIIIIIllllllIIllll)next).c();
               Intrinsics.checkNotNull(price);
               double cost = price.doubleValue();
               if (Double.compare(min, cost) > 0) {
                  cheapest = next;
                  min = cost;
               }
            } while (it.hasNext());
         }
         lIIIIlIIIIlIIllIlIlIIlIlIlIIlIIlIllIIllllIlIllIllIIllIIIIllllllIlIlIlIIllIIlIIIlIlllI = (lllIlIIllIIlIlIlIllIllIIlIllIIlIlllIIlIIlIIIIlIIlIIIlIlIIlIIIlIIllllIIIIIllllllIIllll)cheapest;
         var remaining = IIIlIIllIIlIlIlIlllIIIIlIlIIIIlIllllllIIlllIllIlllIlIllIIllllIIIllllIIlIlIllIIIIllIll;
         var selected = lIIIIlIIIIlIIllIlIlIIlIlIlIIlIIlIllIIllllIlIllIllIIllIIIIllllllIlIlIlIIllIIlIIIlIlllI;
         Intrinsics.checkNotNull(selected);
         IIIlIIllIIlIlIlIlllIIIIlIlIIIIlIllllllIIlllIllIlllIlIllIIllllIIIllllIIlIlIllIIIIllIll = SetsKt.<lllIlIIllIIlIlIlIllIllIIlIllIIlIlllIIlIIlIIIIlIIlIIIlIlIIlIIIlIIllllIIIIIllllllIIllll>minus(remaining, selected);
      } else {
         if (phase != IllllllIllIIIllIllIIlIIIllIllIlIlIlIllllllllIIlllIllllIllIlIIIIlIIlIIIlIIlIlIIlIIIIlI.IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll.llllIIlIIIIlIIllIIIIIllIlIlIllIlIllllIlllIIlIllIIlIIIIllllllIllllIIllIIlIIlIlllIlllll.ordinal()) {
            return;
         }
         if (this.llllIIlIIIIlIIllIIIIIllIlIlIllIlIllllIlllIIlIllIIlIIIIllllllIllllIIllIIlIIlIlllIlllll.a(Integer.valueOf(120000)) || this.llIlIIllIIllIIlIIlIlIlIIlIlllIlIlIIIIllIlllIlIllIIlIIIIIIIlIIllllIIIIlIIllIlIIIIIllll) {
            me.octo.client.utils.player.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.g("MuseumMacro refreshing museum cache. firstRefresh=" + this.llIlIIllIIllIIlIIlIlIlIIlIlllIlIlIIIIllIlllIlIllIIlIIIIIIIlIIllllIIIIlIIllIlIIIIIllll);
            this.llIlIIllIIllIIlIIlIlIlIIlIlllIlIlIIIIllIlllIlIllIIlIIIIIIIlIIllllIIIIlIIllIlIIIIIllll = false;
            IIIIIIIIllIllIIIlIllIllllIlIIlIIIIllIIIIIllIIIllIIlllIIlIIIlIIllIIllIIlIlIIIIIIIlllII.d();
            this.llllIIlIIIIlIIllIIIIIllIlIlIllIlIllllIlllIIlIllIIlIIIIllllllIllllIIllIIlIIlIlllIlllll.f();
         }
         if (llllllIlllllIlIlIIlIlIIIlIlIIIlIIIlllIIlllIlllIIllIlIIIlIllIlIllllIlIlIlIIlllllllllIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.g()) {
            this.a(IllllllIllIIIllIllIIlIIIllIllIlIlIlIllllllllIIlllIllllIllIlIIIIlIIlIIIlIIlIlIIlIIIIlI.IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll.llIlIIllIIllIIlIIlIlIlIIlIlllIlIlIIIIllIlllIlIllIIlIIIIIIIlIIllllIIIIlIIllIlIIIIIllll);
            return;
         }
         lllIlIIllIIlIlIlIllIllIIlIllIIlIlllIIlIIlIIIIlIIlIIIlIlIIlIIIlIIllllIIIIIllllllIIllll candidate;
         while (true) {
            if (lIIIIlIIIIlIIllIlIlIIlIlIlIIlIIlIllIIllllIlIllIllIIllIIIIllllllIlIlIlIIllIIlIIIlIlllI != null) {
               return;
            }
            candidate = IIIIIIIIllIllIIIlIllIllllIlIIlIIIIllIIIIIllIIIllIIlllIIlIIIlIIllIIllIIlIlIIIIIIIlllII.f();
            if (candidate == null) {
               me.octo.client.utils.player.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.g("MuseumMacro found no candidate item, reparsing museum cache");
               this.llIlIIllIIllIIlIIlIlIlIIlIlllIlIlIIIIllIlllIlIllIIlIIIIIIIlIIllllIIIIlIIllIlIIIIIllll = false;
               IIIIIIIIllIllIIIlIllIllllIlIIlIIIIllIIIIIllIIIllIIlllIIlIIIlIIllIIllIIlIlIIIIIIIlllII.d();
               this.llllIIlIIIIlIIllIIIIIllIlIlIllIlIllllIlllIIlIllIIlIIIIllllllIllllIIllIIlIIlIlllIlllll.f();
               return;
            }
            me.octo.client.utils.player.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.g("MuseumMacro evaluating candidate " + candidate.a()
               + " price=" + candidate.c() + " xp=" + candidate.d());

            Double price = candidate.c();
            Intrinsics.checkNotNull(price);
            boolean tooHigh = price.doubleValue() > (double)((long)IlIIIlIIIlIIIlIIlIIllIIIIlIllIllIlIlIIllllIIlIIIIIllIIIlIlllIIIlIIllIllIlIlllIllIllIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.a().M() * 1000000L);
            if (!tooHigh) {
               BigDecimal spent = lIIlIIIIIIIIIIlIlllIlIlIIlllIlIllIIIIIlllIlIlIlllIIIlIlllllllllllllllllllIIIllIIIlIIl.d();
               Double cost = candidate.c();
               Intrinsics.checkNotNull(cost);
               BigDecimal total = spent.add(new BigDecimal(cost.doubleValue()));
               BigDecimal limit = new BigDecimal((long)IlIIIlIIIlIIIlIIlIIllIIIIlIllIllIlIlIIllllIIlIIIIIllIIIlIlllIIIlIIllIllIlIlllIllIllIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.d().M() * 1000000L);
               if (total.compareTo(limit) <= 0 && !lIlIIlIIIlIllIIIlIIIIlllllllllIIlllIlIllllIIIIIIlIlIIlIIIIIllIllllIllllIlllIlIlIlllII.contains(candidate.a())) {
                  break;
               }
            }

            // The rejection log recomputes every reason, including those skipped above.
            String rejected = candidate.a();
            Double unitPrice = candidate.c();
            Intrinsics.checkNotNull(unitPrice);
            boolean overPrice = unitPrice.doubleValue() > (double)((long)IlIIIlIIIlIIIlIIlIIllIIIIlIllIllIlIlIIllllIIlIIIIIllIIIlIlllIIIlIIllIllIlIlllIllIllIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.a().M() * 1000000L);
            BigDecimal spent = lIIlIIIIIIIIIIlIlllIlIlIIlllIlIllIIIIIlllIlIlIlllIIIlIlllllllllllllllllllIIIllIIIlIIl.d();
            Double cost = candidate.c();
            Intrinsics.checkNotNull(cost);
            BigDecimal total = spent.add(new BigDecimal(cost.doubleValue()));
            boolean overBudget = total.compareTo(new BigDecimal((long)IlIIIlIIIlIIIlIIlIIllIIIIlIllIllIlIlIIllllIIlIIIIIllIIIlIlllIIIlIIllIllIlIlllIllIllIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.d().M() * 1000000L)) > 0;
            boolean skipped = lIlIIlIIIlIllIIIlIIIIlllllllllIIlllIlIllllIIIIIIlIlIIlIIIIIllIllllIllllIlllIlIlIlllII.contains(candidate.a());
            me.octo.client.utils.player.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.g("MuseumMacro rejecting candidate " + rejected
               + " priceTooHigh=" + overPrice + " budgetExceeded=" + overBudget + " skipItem=" + skipped);
            if (IIIIIIIIllIllIIIlIllIllllIlIIlIIIIllIIIIIllIIIllIIlllIIlIIIlIIllIIllIIlIlIIIIIIIlllII.a(candidate)) {
               me.octo.client.utils.player.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.h("You don't have enough money.");
               me.octo.client.utils.player.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.g("MuseumMacro disabling because cheapest candidate is not affordable");
               this.N();
            }
         }

         if (candidate instanceof IllIIIlIllIIlIllIlllIIllllIIlllIllIIIlIIlIlIllIIllIlllIIIIlIllIllIIIlIIIIIlllIlIlIIIl armor) {
            armorSet = true;
            var pieces = armor.k();
            java.util.Iterator<?> it = pieces.iterator();
            if (!it.hasNext()) {
               throw new NoSuchElementException();
            }
            Object cheapest = it.next();
            if (it.hasNext()) {
               Double value = ((IlIlllllIIIIlIlIIlIIIIllllIlIIlllllIIlIIIlIlllIIIllllllIIIlIlIIIlIlIIllIlIIlIllllIlII)cheapest).c();
               Intrinsics.checkNotNull(value);
               double min = value.doubleValue();
               do {
                  Object next = it.next();
                  Double price = ((IlIlllllIIIIlIlIIlIIIIllllIlIIlllllIIlIIIlIlllIIIllllllIIIlIlIIIlIlIIllIlIIlIllllIlII)next).c();
                  Intrinsics.checkNotNull(price);
                  double cost = price.doubleValue();
                  if (Double.compare(min, cost) > 0) {
                     cheapest = next;
                     min = cost;
                  }
               } while (it.hasNext());
            }
            lIIIIlIIIIlIIllIlIlIIlIlIlIIlIIlIllIIllllIlIllIllIIllIIIIllllllIlIlIlIIllIIlIIIlIlllI = (lllIlIIllIIlIlIlIllIllIIlIllIIlIlllIIlIIlIIIIlIIlIIIlIlIIlIIIlIIllllIIIIIllllllIIllll)cheapest;
            var selected = lIIIIlIIIIlIIllIlIlIIlIlIlIIlIIlIllIIllllIlIllIllIIllIIIIllllllIlIlIlIIllIIlIIIlIlllI;
            Intrinsics.checkNotNull(selected);
            IIIlIIllIIlIlIlIlllIIIIlIlIIIIlIllllllIIlllIllIlllIlIllIIllllIIIllllIIlIlIllIIIIllIll = SetsKt.<lllIlIIllIIlIlIlIllIllIIlIllIIlIlllIIlIIlIIIIlIIlIIIlIlIIlIIIlIIllllIIIIIllllllIIllll>minus(pieces, selected);
         } else {
            lIIIIlIIIIlIIllIlIlIIlIlIlIIlIIlIllIIllllIlIllIllIIllIIIIllllllIlIlIlIIllIIlIIIlIlllI = candidate;
         }
      }

      lIlIlIIllIIIllIIlllllIlIIlIllIlIIlIllIIIlIIlllIlIllllllllllIIIIlIIIlIllIIlIlIlIlIlIIl.clear();
      var snapshot = lIlIlIIllIIIllIIlllllIlIIlIllIlIIlIllIIIlIIlllIlIllllllllllIIIIlIIIlIllIIlIlIlIlIlIIl;
      var player = this.ap().player;
      Intrinsics.checkNotNull(player);
      var inventory = player.getInventory();
      Intrinsics.checkNotNull(inventory, "null cannot be cast to non-null type me.octo.client.mixin.accessors.InventoryAccessor");
      var items = ((me.octo.client.mixin.accessors.InventoryAccessor)(Object)inventory).getItems();
      Intrinsics.checkNotNullExpressionValue(items, "getItems(...)");
      snapshot.addAll(items);
      var current = this.ap().player;
      Intrinsics.checkNotNull(current);
      current.closeContainer();
      llllllIlllllIlIlIIlIlIIIlIlIIIlIIIlllIIlllIlllIIllIlIIIlIllIlIllllIlIlIlIIlllllllllIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.f(false);
      llllllIlllllIlIlIIlIlIIIlIlIIIlIIIlllIIlllIlllIIllIlIIIlIllIlIllllIlIlIlIIlllllllllIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.c(true);
      var selected = lIIIIlIIIIlIIllIlIlIIlIlIlIIlIIlIllIIllllIlIllIllIIllIIIIllllllIlIlIlIIllIIlIIIlIlllI;
      Intrinsics.checkNotNull(selected);
      String name = selected.a();
      if (queued) {
         me.octo.client.utils.player.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.g("MuseumMacro MUSEUM_INPUT requesting BIN helper for queued armor piece " + name);
      } else if (armorSet) {
         var remaining = IIIlIIllIIlIlIlIlllIIIIlIlIIIIlIllllllIIlllIllIlllIlIllIIllllIIIllllIIlIlIllIIIIllIll;
         java.util.Collection<String> names = new ArrayList<>(CollectionsKt.collectionSizeOrDefault(remaining, 10));
         for (lllIlIIllIIlIlIlIllIllIIlIllIIlIlllIIlIIlIIIIlIIlIIIlIlIIlIIIlIIllllIIIIIllllllIIllll piece : remaining) {
            names.add(piece.a());
         }
         me.octo.client.utils.player.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.g("MuseumMacro requesting BIN helper for armor set piece " + name + "; queued=" + names);
      } else {
         me.octo.client.utils.player.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.g("MuseumMacro requesting BIN helper for " + name);
      }
   }

   @SubscribeEvent
   public final void c(@NotNull IlIIIlIlIIlIlllIlIIlIIllIllIlllllIIIlIllllIlIIIlIlIlllllIIIIIllIlllIlIlllllIlllIlIIll param1) {
      kotlin.jvm.internal.Intrinsics.checkNotNullParameter(param1, "event");
      Object var2 = param1.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI;
      if (!(var2 instanceof net.minecraft.network.protocol.game.ClientboundSystemChatPacket)) {
         return;
      }
      String var3 = ((net.minecraft.network.protocol.game.ClientboundSystemChatPacket)var2).content().getString();
      kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(var3, "getString(...)");
      if (!var3.startsWith("You need the Cookie Buff active to use this feature!") && !var3.startsWith("You can only open the personal bank every")) {
         return;
      }
      me.octo.client.utils.player.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.h("Personal bank not available. Disable the \"Use Bank\" feature.");
      this.N();
   }

   @SubscribeEvent
   public final void a(@NotNull llIlIllIllIllIlIllllIIlIlllIIIlllIlIllIllIIlIIIlIIlIIllllllIIlIlIIllIIIlIlIllIIllIllI param1) {
      var var2 = me.octo.client.lllIlIIIllllIllllllIIIIllllllIllIIllllIllIIIlllIllIllIIlIIllIIlIllIIllllIIlIlIIIllIIl.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll.k();
      kotlin.jvm.internal.Intrinsics.checkNotNullParameter(param1, "event");
      boolean var4;
      if (var2 == null) {
        var4 = me.octo.client.utils.player.IllIIlIIIIlIIIlIlIlllllIIIIlllllIlIllIllIIllIIlllIllllIIIlIIIllIIlIIIIllIlIlIIIlllIll.m();
      } else {
        if (!me.octo.client.utils.player.IllIIlIIIIlIIIlIlIlllllIIIIlllllIlIllIllIIllIIlllIllllIIIlIIIllIIlIIIIllIlIlIIIlllIll.m()) {
          return;
        }
        var4 = this.IIlIllIIlllllIlIlllllllIllllIIlIIIllIIllIIllIlIIIllllIIIlllIllIIIIlIlIIIllIllllIlIlll.a(java.lang.Integer.valueOf(500));
      }
      if (!var4) {
        return;
      }
      var var3 = param1.m();
   }

   @Override
   public void M() {
      me.octo.client.utils.player.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.g("MuseumMacro enabled");
      this.a(new me.octo.client.lIllllIllllIIllIlIllIlIlIIIIlIIlllllllIlIIIIIIlIlIlIIIlIIIIllIllllIllllIIIlllIIIIlIlI(me.octo.client.IIIIIIIIlIIIIIlIlllIllllIllllIlIlllIIllIIlllIIIlIIIlllIlIlIlIIlllIIlllIIIIIlIIIlIIllI.lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI, 2000, new net.minecraft.world.phys.Vec3(-29.5D, 72.0D, 1.5D), "/warp museum"));
      BigDecimal purse = BigDecimal.ZERO;
      Intrinsics.checkNotNullExpressionValue(purse, "ZERO");
      BigDecimal spent = BigDecimal.ZERO;
      Intrinsics.checkNotNullExpressionValue(spent, "ZERO");
      lIIlIIIIIIIIIIlIlllIlIlIIlllIlIllIIIIIlllIlIlIlllIIIlIlllllllllllllllllllIIIllIIIlIIl = new lIllllIlIlIlIlIIIlIlIllIIlIIIlIIIIIllllIllllIIlIllIlIIllIlIlIIIllllIllIIlIIIlllIIllII(false, purse, false, spent);
      IIllIIllIllIIlIlIlIllIlIIlIIlIIlIIIIIlIIIIIllIllIIIIIllllIIIlIIllllIIIIllIIllIllIllll = new lIIIIIIIIlIlIlIlIIIlIlIllIIIlIIllIIllIlIlIIlIIIlIlIIIIIIIIllIllIIllllllIlIIlIIllIIlIl(0, 0, null, 6, null);
      this.lIlIllIlIlIIlIllIlllllIlIllIlIIllIlIIIIlllIIIIlIIIIIlllIIIlIIIIlIIIIllllllIIIIllIIllI = false;
      me.octo.client.llllllIlllllIlIlIIlIlIIIlIlIIIlIIIlllIIlllIlllIIllIlIIIlIllIlIllllIlIlIlIIlllllllllIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.e(false);
      me.octo.client.llllllIlllllIlIlIIlIlIIIlIlIIIlIIIlllIIlllIlllIIllIlIIIlIllIlIllllIlIlIlIIlllllllllIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.f(false);
      me.octo.client.llllllIlllllIlIlIIlIlIIIlIlIIIlIIIlllIIlllIlllIIllIlIIIlIllIlIllllIlIlIlIIlllllllllIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.g(false);
      me.octo.client.lllIlIIIllllIllllllIIIIllllllIllIIllllIllIIIlllIllIllIIlIIllIIlIllIIllllIIlIlIIIllIIl.llIlllIlIlllllllIlllIIlllIlIIIllllIIlIlIIIIIIIIlIIIIIIIIlIIllIIIIIIIIlIllllIlllIlllIl = null;
      this.IIlIllIIlllllIlIlllllllIllllIIlIIIllIIllIIllIlIIIllllIIIlllIllIIIIlIlIIIllIllllIlIlll.d();
      me.octo.client.utils.lllIlIIllIlIIIIIllllIllIlllllIlIIIIIIlIlIllIIlIIlllIllIlllllIIIIIIlIIIIIlIllllIlllIll[] var1 = me.octo.client.lllIlIIIllllIllllllIIIIllllllIllIIllllIllIIIlllIllIllIIlIIllIIlIllIIllllIIlIlIIIllIIl.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll.k();
      this.IIIlllIIlIIIIlIIIIIllIIIIlllIllIlIIIlllIlIlllllllllIlIIIllIIlIIlllIlIlllIllIllIIIIIII = false;
      this.llIllIIIlllIlIIIIlIlIIlIlIllllIlIlllIIlllllIlIllllIIllIIllllIIIllIIIlIIlIIlllIlllllIl = 0;
      this.lIIIllIlIIIlllIIllIIlllIIIlIIIllIIlIlllllllllIIIIIIllllllIllIllIIlIIIIIllIIIllIIIIlIl = (me.octo.client.IllllllIllIIIllIllIIlIIIllIllIlIlIlIllllllllIIlllIllllIllIlIIIIlIIlIIIlIIlIlIIlIIIIlI.IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll) null;
      this.IllIllIIllIIIIlIIlIlIIlIllIIIlIIlllIlIllIIlIlIIlllllIIIlIlIlIllIIIIIIlIlIIIIlllIllllI = -1;
      this.lIlIIIIIlIlIIIllIIIIlIlIllllllllllIIIIIIIIIIllIIlIlIIIlllIllIIlIIIlllIlIlIlIlllllIlII = 0;
      this.llIlllIlIIllIlIllIIIIIIlllllIlIlIllIlIllIIIlIIIIIlIllIlIllIIIlllIllIlIIIllIllIIlIlllI = (net.minecraft.world.phys.Vec3) null;
      this.lIIIIIlIlIIIIIIlIIlIIIlIlIIIllIlIIlIlIlllIllIllIIIlIlIllIlIlIlIIIIIIIIIllIIIlIIIIllII.f();
      if (var1 != null) {
         if (!me.octo.client.IlIIIlIIIlIIIlIIlIIllIIIIlIllIllIlIlIIllllIIlIIIIIllIIIlIlllIIIlIIllIllIlIlllIllIllIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.b().ae()) {
            me.octo.client.lllIlIIIllllIllllllIIIIllllllIllIIllllIllIIIlllIllIllIIlIIllIIlIllIIllllIIlIlIIIllIIl.lIIlIIIIIIIIIIlIlllIlIlIIlllIlIllIIIIIlllIlIlIlllIIIlIlllllllllllllllllllIIIllIIIlIIl.a(true);
         }
         this.aM();
      }
      me.octo.client.llIIIlllIllIIlIlIllllIlIlIIlIIIIIIlIllllIllllIllIIIlIllllIlIlIlllIlIIIIlIIllIlIIIIllI[] var2 = new me.octo.client.llIIIlllIllIIlIlIllllIlIlIIlIIIIIIlIllllIllllIllIIIlIllllIlIlIlllIlIIIIlIIllIlIIIIllI[4];
      var2[0] = new me.octo.client.llIIIlllIllIIlIlIllllIlIlIIlIIIIIIlIllllIllllIllIIIlIllllIlIlIlllIlIIIIlIIllIlIIIIllI(me.octo.client.llIIlllIIllIlllllllIllIlIIIIllllllIlIlIIllllllIllllIIIIlIIIlllllIlllIlIIlIlIllIIIlIIl.IlIIlllIllIIlIlllIlIIlIIlIIIlllIIIllIlIllllllIlllIIIIIIlIlIIIIllIIlllIIlIlIIIIlllllII, lllIlIIIllllIllllllIIIIllllllIllIIllllIllIIIlllIllIllIIlIIllIIlIllIIllllIIlIlIIIllIIl::ba, true);
      var2[1] = new me.octo.client.llIIIlllIllIIlIlIllllIlIlIIlIIIIIIlIllllIllllIllIIIlIllllIlIlIlllIlIIIIlIIllIlIIIIllI(me.octo.client.llIIlllIIllIlllllllIllIlIIIIllllllIlIlIIllllllIllllIIIIlIIIlllllIlllIlIIlIlIllIIIlIIl.llIllIllIllllllIllIlIIIlIllIIlIlIllIllIllIIIllIIlIlIIIllllllllIllIlllllIlIIlIlIlllllI, lllIlIIIllllIllllllIIIIllllllIllIIllllIllIIIlllIllIllIIlIIllIIlIllIIllllIIlIlIIIllIIl::bb, true);
      var2[2] = new me.octo.client.llIIIlllIllIIlIlIllllIlIlIIlIIIIIIlIllllIllllIllIIIlIllllIlIlIlllIlIIIIlIIllIlIIIIllI(me.octo.client.llIIlllIIllIlllllllIllIlIIIIllllllIlIlIIllllllIllllIIIIlIIIlllllIlllIlIIlIlIllIIIlIIl.lIIIIIIlllIlllllIlllIllIIIlIlllIllIlIllIIIlllIlIllIlIllllllIIlIIlIlllIIIlIIIlIIlIlIIl, lllIlIIIllllIllllllIIIIllllllIllIIllllIllIIIlllIllIllIIlIIllIIlIllIIllllIIlIlIIIllIIl::bc, true);
      var2[3] = new me.octo.client.llIIIlllIllIIlIlIllllIlIlIIlIIIIIIlIllllIllllIllIIIlIllllIlIlIlllIlIIIIlIIllIlIIIIllI(me.octo.client.llIIlllIIllIlllllllIllIlIIIIllllllIlIlIIllllllIllllIIIIlIIIlllllIlllIlIIlIlIllIIIlIIl.lllIlIIIIIllIIIIlllIlllIIIlllIllllIIIlIIlIlIIlllIIIIIlIllIlIlIlllIlIIlllIIlIlIIlllIlI, lllIlIIIllllIllllllIIIIllllllIllIIllllIllIIIlllIllIllIIlIIllIIlIllIIllllIIlIlIIIllIIl::bd, true);
      this.a(kotlin.collections.CollectionsKt.listOf(var2));
      super.M();
      me.octo.client.lllIlIIIllllIllllllIIIIllllllIllIIllllIllIIIlllIllIllIIlIIllIIlIllIIllllIIlIlIIIllIIl.lIlIlIIllIIIllIIlllllIlIIlIllIlIIlIllIIIlIIlllIlIllllllllllIIIIlIIIlIllIIlIlIlIlIlIIl.clear();
      me.octo.client.lllIlIIIllllIllllllIIIIllllllIllIIllllIllIIIlllIllIllIIlIIllIIlIllIIllllIIlIlIIIllIIl.lIIIIlIIIIlIIllIlIlIIlIlIlIIlIIlIllIIllllIlIllIllIIllIIIIllllllIlIlIlIIllIIlIIIlIlllI = null;
      me.octo.client.lllIlIIIllllIllllllIIIIllllllIllIIllllIllIIIlllIllIllIIlIIllIIlIllIIllllIIlIlIIIllIIl.IIIlIIllIIlIlIlIlllIIIIlIlIIIIlIllllllIIlllIllIlllIlIllIIllllIIIllllIIlIlIllIIIIllIll = kotlin.collections.SetsKt.emptySet();
      me.octo.client.lllIlIIIllllIllllllIIIIllllllIllIIllllIllIIIlllIllIllIIlIIllIIlIllIIllllIIlIlIIIllIIl.lIlIIlIIIlIllIIIlIIIIlllllllllIIlllIlIllllIIIIIIlIlIIlIIIIIllIllllIllllIlllIlIlIlllII = new java.util.LinkedHashSet();
      this.llllIIlIIIIlIIllIIIIIllIlIlIllIlIllllIlllIIlIllIIlIIIIllllllIllllIIllIIlIIlIlllIlllll.f();
      this.llIlIIllIIllIIlIIlIlIlIIlIlllIlIlIIIIllIlllIlIllIIlIIIIIIIlIIllllIIIIlIIllIlIIIIIllll = true;
      this.a(me.octo.client.IllllllIllIIIllIllIIlIIIllIllIlIlIlIllllllllIIlllIllllIllIlIIIIlIIlIIIlIIlIlIIlIIIIlI.IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII);
      if (var1 == null) {
         me.octo.client.utils.lllIlIIllIlIIIIIllllIllIlllllIlIIIIIIlIlIllIIlIIlllIllIlllllIIIIIIlIIIIIlIllllIlllIll.b(new me.octo.client.utils.lllIlIIllIlIIIIIllllIllIlllllIlIIIIIIlIlIllIIlIIlllIllIlllllIIIIIIlIIIIIlIllllIlllIll[5]);
      }
   }

   @Override
   public void ah() {
      boolean var2 = me.octo.client.llllllIlllllIlIlIIlIlIIIlIlIIIlIIIlllIIlllIlllIIllIlIIIlIllIlIllllIlIlIlIIlllllllllIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.a();
      me.octo.client.utils.lllIlIIllIlIIIIIllllIllIlllllIlIIIIIIlIlIllIIlIIlllIllIlllllIIIIIIlIIIIIlIllllIlllIll[] var1 = me.octo.client.lllIlIIIllllIllllllIIIIllllllIllIIllllIllIIIlllIllIllIIlIIllIIlIllIIllllIIlIlIIIllIIl.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll.k();
      boolean var3 = me.octo.client.llllllIlllllIlIlIIlIlIIIlIlIIIlIIIlllIIlllIlllIIllIlIIIlIllIlIllllIlIlIlIIlllllllllIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.b();
      boolean var4 = me.octo.client.llllllIlllllIlIlIIlIlIIIlIlIIIlIIIlllIIlllIlllIIllIlIIIlIllIlIllllIlIlIlIIlllllllllIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.c();
      boolean var5 = me.octo.client.llllllIlllllIlIlIIlIlIIIlIlIIIlIIIlllIIlllIlllIIllIlIIIlIllIlIllllIlIlIlIIlllllllllIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.d();
      var helper = var1 == null ? null : llIIlIlllIlIllIllIllIlIlIlllllIlllIIIIlIIllIIIlIllIlIlIlIIIIIIlllIlIlllIlllIllIlIlIIl.a();
      String var9 = helper == null ? "none" : helper.getClass().getSimpleName();
      boolean var8 = me.octo.client.llllllIlllllIlIlIIlIlIIIlIlIIIlIIIlllIIlllIlllIIllIlIIIlIllIlIllllIlIlIlIIlllllllllIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.e();
      boolean var7 = me.octo.client.llllllIlllllIlIlIIlIlIIIlIlIIIlIIIlllIIlllIlllIIllIlIIIlIllIlIllllIlIlIlIIlllllllllIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.f();
      boolean var6 = me.octo.client.llllllIlllllIlIlIIlIlIIIlIlIIIlIIIlllIIlllIlllIIllIlIIIlIllIlIllllIlIlIlIIlllllllllIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.g();
      me.octo.client.utils.player.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.g("MuseumMacro helper completed. currentHelper=" + var9 + " museumScanned=" + var8 + " needGui=" + var7 + " itemBought=" + var6);
      me.octo.client.llllllIlllllIlIlIIlIlIIIlIlIIIlIIIlllIIlllIlllIIllIlIIIlIllIlIllllIlIlIlIIlllllllllIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.a(false);
      me.octo.client.llllllIlllllIlIlIIlIlIIIlIlIIIlIIIlllIIlllIlllIIllIlIIIlIllIlIllllIlIlIlIIlllllllllIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.b(false);
      me.octo.client.llllllIlllllIlIlIIlIlIIIlIlIIIlIIIlllIIlllIlllIIllIlIIIlIllIlIllllIlIlIlIIlllllllllIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.c(false);
      me.octo.client.llllllIlllllIlIlIIlIlIIIlIlIIIlIIIlllIIlllIlllIIllIlIIIlIllIlIllllIlIlIlIIlllllllllIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.d(false);
      IllllllIllIIIllIllIIlIIIllIllIlIlIlIllllllllIIlllIllllIllIlIIIIlIIlIIIlIIlIlIIlIIIIlI.IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll var10;
      if (var1 == null) {
         var10 = var2 ? IllllllIllIIIllIllIIlIIIllIllIlIlIlIllllllllIIlllIllllIllIlIIIIlIIlIIIlIIlIlIIlIIIIlI.IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll.llllIIlIIIIlIIllIIIIIllIlIlIllIlIllllIlllIIlIllIIlIIIIllllllIllllIIllIIlIIlIlllIlllll : IllllllIllIIIllIllIIlIIIllIllIlIlIlIllllllllIIlllIllllIllIlIIIIlIIlIIIlIIlIlIIlIIIIlI.IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII;
      } else {
         var10 = var2 ? IllllllIllIIIllIllIIlIIIllIllIlIlIlIllllllllIIlllIllllIllIlIIIIlIIlIIIlIIlIlIIlIIIIlI.IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII
            : (var3 ? IllllllIllIIIllIllIIlIIIllIllIlIlIlIllllllllIIlllIllllIllIlIIIIlIIlIIIlIIlIlIIlIIIIlI.IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll.llllIIlIIIIlIIllIIIIIllIlIlIllIlIllllIlllIIlIllIIlIIIIllllllIllllIIllIIlIIlIlllIlllll : (var4 ? IllllllIllIIIllIllIIlIIIllIllIlIlIlIllllllllIIlllIllllIllIlIIIIlIIlIIIlIIlIlIIlIIIIlI.IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll.llIlIIllIIllIIlIIlIlIlIIlIlllIlIlIIIIllIlllIlIllIIlIIIIIIIlIIllllIIIIlIIllIlIIIIIllll : (var5 ? IllllllIllIIIllIllIIlIIIllIllIlIlIlIllllllllIIlllIllllIllIlIIIIlIIlIIIlIIlIlIIlIIIIlI.IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll.llllIIlIIIIlIIllIIIIIllIlIlIllIlIllllIlllIIlIllIIlIIIIllllllIllllIIllIIlIIlIlllIlllll : IllllllIllIIIllIllIIlIIIllIllIlIlIlIllllllllIIlllIllllIllIlIIIIlIIlIIIlIIlIlIIlIIIIlI.IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII)));
      }
      this.a(var10);
   }

   @Override
   public void N() {
      var guard = lllIlIIIllllIllllllIIIIllllllIllIIllllIllIIIlllIllIllIIlIIllIIlIllIIllllIIlIlIIIllIIl.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll.k();
      var state = this.W();
      boolean started = this.IIIlllIIlIIIIlIIIIIllIIIIlllIllIlIIIlllIlIlllllllllIlIIIllIIlIIlllIlIlllIllIllIIIIIII;
      int retries = this.llIllIIIlllIlIIIIlIlIIlIlIllllIlIlllIIlllllIlIllllIIllIIllllIIIllIIIlIIlIIlllIlllllIl;
      boolean scanned = llllllIlllllIlIlIIlIlIIIlIlIIIlIIIlllIIlllIlllIIllIlIIIlIllIlIllllIlIlIlIIlllllllllIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.e();
      boolean needGui = llllllIlllllIlIlIIlIlIIIlIlIIIlIIIlllIIlllIlllIIllIlIIIlIllIlIllllIlIlIlIIlllllllllIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.f();
      boolean bought = llllllIlllllIlIlIIlIlIIIlIlIIIlIIIlllIIlllIlllIIllIlIIIlIllIlIllllIlIlIlIIlllllllllIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.g();
      var pending = guard == null ? null : lIIIIlIIIIlIIllIlIlIIlIlIlIIlIIlIllIIllllIlIllIllIIllIIIIllllllIlIlIlIIllIIlIIIlIlllI;
      String name = pending == null ? null : pending.a();
      String uuid = llIlllIlIlllllllIlllIIlllIlIIIllllIIlIlIIIIIIIIlIIIIIIIIlIIllIIIIIIIIlIllllIlllIlllIl;
      me.octo.client.utils.player.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.g(
         "MuseumMacro onDisable. state=" + state + " travelStarted=" + started + " eleanorRetries=" + retries
            + " museumScanned=" + scanned + " needGui=" + needGui + " itemBought=" + bought + " toBuy=" + name
            + " boughtItemUUID=" + uuid);
      this.IIlIllIIlllllIlIlllllllIllllIIlIIIllIIllIIllIlIIIllllIIIlllIllIIIIlIlIIIllIllllIlIlll.d();
      this.llllIIlIIIIlIIllIIIIIllIlIlIllIlIllllIlllIIlIllIIlIIIIllllllIllllIIllIIlIIlIlllIlllll.d();
      llllllIlllllIlIlIIlIlIIIlIlIIIlIIIlllIIlllIlllIIllIlIIIlIllIlIllllIlIlIlIIlllllllllIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.a(false);
      llllllIlllllIlIlIIlIlIIIlIlIIIlIIIlllIIlllIlllIIllIlIIIlIllIlIllllIlIlIlIIlllllllllIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.b(false);
      llllllIlllllIlIlIIlIlIIIlIlIIIlIIIlllIIlllIlllIIllIlIIIlIllIlIllllIlIlIlIIlllllllllIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.c(false);
      llllllIlllllIlIlIIlIlIIIlIlIIIlIIIlllIIlllIlllIIllIlIIIlIllIlIllllIlIlIlIIlllllllllIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.d(false);
      llllllIlllllIlIlIIlIlIIIlIlIIIlIIIlllIIlllIlllIIllIlIIIlIllIlIllllIlIlIlIIlllllllllIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.e(false);
      llllllIlllllIlIlIIlIlIIIlIlIIIlIIIlllIIlllIlllIIllIlIIIlIllIlIllllIlIlIlIIlllllllllIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.f(false);
      llllllIlllllIlIlIIlIlIIIlIlIIIlIIIlllIIlllIlllIIllIlIIIlIllIlIllllIlIlIlIIlllllllllIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.g(false);
      this.a(IllllllIllIIIllIllIIlIIIllIllIlIlIlIllllllllIIlllIllllIllIlIIIIlIIlIIIlIIlIlIIlIIIIlI.IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII);
      this.IIIlllIIlIIIIlIIIIIllIIIIlllIllIlIIIlllIlIlllllllllIlIIIllIIlIIlllIlIlllIllIllIIIIIII = false;
      this.llIllIIIlllIlIIIIlIlIIlIlIllllIlIlllIIlllllIlIllllIIllIIllllIIIllIIIlIIlIIlllIlllllIl = 0;
      this.lIIIllIlIIIlllIIllIIlllIIIlIIIllIIlIlllllllllIIIIIIllllllIllIllIIlIIIIIllIIIllIIIIlIl = null;
      this.IllIllIIllIIIIlIIlIlIIlIllIIIlIIlllIlIllIIlIlIIlllllIIIlIlIlIllIIIIIIlIlIIIIlllIllllI = -1;
      this.lIlIIIIIlIlIIIllIIIIlIlIllllllllllIIIIIIIIIIllIIlIlIIIlllIllIIlIIIlllIlIlIlIlllllIlII = 0;
      this.llIlllIlIIllIlIllIIIIIIlllllIlIlIllIlIllIIIlIIIIIlIllIlIllIIIlllIllIlIIIllIllIIlIlllI = null;
      this.lIIIIIlIlIIIIIIlIIlIIIlIlIIIllIlIIlIlIlllIllIllIIIlIlIllIlIlIlIIIIIIIIIllIIIlIIIIllII.f();
      this.lIlIllIlIlIIlIllIlllllIlIllIlIIllIlIIIIlllIIIIlIIIIIlllIIIlIIIIlIIIIllllllIIIIllIIllI = false;
      lllIlIIIllllIllllllIIIIllllllIllIIllllIllIIIlllIllIllIIlIIllIIlIllIIllllIIlIlIIIllIIl.llIlllIlIlllllllIlllIIlllIlIIIllllIIlIlIIIIIIIIlIIIIIIIIlIIllIIIIIIIIlIllllIlllIlllIl = null;
      lllIlIIIllllIllllllIIIIllllllIllIIllllIllIIIlllIllIllIIlIIllIIlIllIIllllIIlIlIIIllIIl.lIIIIlIIIIlIIllIlIlIIlIlIlIIlIIlIllIIllllIlIllIllIIllIIIIllllllIlIlIlIIllIIlIIIlIlllI = null;
      lllIlIIIllllIllllllIIIIllllllIllIIllllIllIIIlllIllIllIIlIIllIIlIllIIllllIIlIlIIIllIIl.IIIlIIllIIlIlIlIlllIIIIlIlIIIIlIllllllIIlllIllIlllIlIllIIllllIIIllllIIlIlIllIIIIllIll = kotlin.collections.SetsKt.emptySet();
      lllIlIIIllllIllllllIIIIllllllIllIIllllIllIIIlllIllIllIIlIIllIIlIllIIllllIIlIlIIIllIIl.lIlIlIIllIIIllIIlllllIlIIlIllIlIIlIllIIIlIIlllIlIllllllllllIIIIlIIIlIllIIlIlIlIlIlIIl.clear();
      IllllllIllIIIllIllIIlIIIllIllIlIlIlIllllllllIIlllIllllIllIlIIIIlIIlIIIlIIlIlIIlIIIIlI.IllIlllIlIIlIlIllIlllIlIlIIIIIIIllllllIIIIIllIIIlIlIllllIlllIllIllllIllllIlllllIllIIl
         .e().k();
      me.octo.client.utils.player.lllIlIIIIllIIIlIllIllIlIIlIllIIlIlllIIlllIlIllIllIllIIIlllIIlIIIlIIIlIllIlllIIllIIIlI.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.g();
      this.aN();
      super.N();
      if (me.octo.client.utils.lllIlIIllIlIIIIIllllIllIlllllIlIIIIIIlIlIllIIlIIlllIllIlllllIIIIIIlIIIIIlIllllIlllIll.f() == null) {
         lllIlIIIllllIllllllIIIIllllllIllIIllllIllIIIlllIllIllIIlIIllIIlIllIIllllIIlIlIIIllIIl.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll.b(
            new me.octo.client.utils.lllIlIIllIlIIIIIllllIllIlllllIlIIIIIIlIlIllIIlIIlllIllIlllllIIIIIIlIIIIIlIllllIlllIll[3]);
      }
   }

   private static final Triple a(Entity var0) {
      short var10001 = -15262;
      short var10002 = 17875;
      Intrinsics.checkNotNullParameter(var0, "entity");
      IIllIIIlIllllIlIlIIIlIIIlIIIlIIllIIllIIlIllIIIIlIlIIllIIllIIllllIlIIllIIIIIIllIllIlll var10000 = IIllIIIlIllllIlIlIIIlIIIlIIIlIIllIIllIIlIllIIIIlIlIIllIIllIIllllIlIIllIIIIIIllIllIlll.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI;
      String var2 = var0.getName().getString();
      short var10003 = -15264;
      short var10004 = 7267;
      Intrinsics.checkNotNullExpressionValue(var2, "getString(...)");
      String var1 = var10000.a(var2);
      return new Triple(
         var0,
         var1,
         IlIIIllIllIIIIIIIIllIIIIIlIlIIIlIllIlllIlIlIlIIIllIlIIIlIIlIlIllIllIIlllIlllIllllIlIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl
            .b(llIlIIIIlIlllIIllllIIllIllIIIlIIIIIIIlIIIllIIllIllllllllllIllIIIllIlIlIlIlIIlIIIllIII.a(var0), true)
      );
   }

   private static final boolean a(Triple param0) {
      kotlin.jvm.internal.Intrinsics.checkNotNullParameter(param0, "<destruct>");
      var guard = lllIlIIIllllIllllllIIIIllllllIllIIllllIllIIIlllIllIllIIlIIllIIlIllIIllllIIlIlIIIllIIl.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll.k();
      String name = (String)param0.component2();
      double distance = ((Number)param0.component3()).doubleValue();
      if (guard == null) {
         return distance != 12.0D;
      }
      return distance < 12.0D && (kotlin.text.StringsKt.contains(name, "Eleanor", false)
         || kotlin.text.StringsKt.contains(name, "Goldsworth", false));
   }

   private static final CharSequence b(Triple var0) {
      short var10001 = -15235;
      short var10002 = -29707;
      Intrinsics.checkNotNullParameter(var0, "<destruct>");
      Object var10000 = var0.component1();
      var10002 = -15315;
      short var10003 = -2747;
      Intrinsics.checkNotNullExpressionValue(var10000, "component1(...)");
      Entity var1 = (Entity)var10000;
      String var2 = (String)var0.component2();
      double var3 = ((Number)var0.component3()).doubleValue();
      var10000 = var1.getClass().getSimpleName();
      var10002 = -15320;
      var10003 = 29595;
      String var5 = "%.2f";
      Object[] var6 = new Object[]{var3};
      String var13 = String.format(var5, Arrays.copyOf(var6, var6.length));
      short var10004 = -15300;
      short var10005 = 21653;
      Intrinsics.checkNotNullExpressionValue(var13, "format(...)");
      Vec3 var7 = llIlIIIIlIlllIIllllIIllIllIIIlIIIIIIIlIIIllIIllIllllllllllIllIIIllIlIlIlIlIIlIIIllIII.a(var1);
      String var8 = var13;
      var10005 = -15247;
      short var10006 = -30374;
      return var10000 + ":" + var2 + "@" + var8 + " pos=" + var7;
   }

   private static final boolean ba() {
      return llllllIlllllIlIlIIlIlIIIlIlIIIlIIIlllIIlllIlllIIllIlIIIlIllIlIllllIlIlIlIIlllllllllIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl
         .a();
   }

   private static final boolean bb() {
      return llllllIlllllIlIlIIlIlIIIlIlIIIlIIIlllIIlllIlllIIllIlIIIlIllIlIllllIlIlIlIIlllllllllIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl
         .b();
   }

   private static final boolean bc() {
      return llllllIlllllIlIlIIlIlIIIlIlIIIlIIIlllIIlllIlllIIllIlIIIlIllIlIllllIlIlIlIIlllllllllIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl
         .c();
   }

   private static final boolean bd() {
      return llllllIlllllIlIlIIlIlIIIlIlIIIlIIIlllIIlllIlllIIllIlIIIlIllIlIllllIlIlIlIIlllllllllIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl
         .d();
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static {
      char[] var20 = null; // PX-FIX
   pxClinit: {
      String[] var5 = new String[92];
      int var3 = 0;
      String var2 = "ûëî\u0001\u0083§\u0085\u0089\u0006\bb+\u009fGgebÛ/\u0095¥ílú\u0002Á\u0019eA \u0094\u0091Ë{C\u0014\u00ad)\u009b¥rÔÀü\u001a.¾\u0089ûÝ\u009dá;êqvÏ¡\u0005\u00ad(òËÒ\tJ\u001e·¨·f\u0095\u0089ícé\u0002ÁÓ\u0018gT¤N\u0000\u008c\u000bnÓ9ó2\u00adÞ7¯¢\u001bín\u00180ÕÅ\"³²ç*¢Â¡%\u0082\u009dò\u0099\u008d\u0011 ¯8\u009f\u008c¨l 'RTö\u0005ãä\u001dæïÂ\u0019;\u0082ÑÁFfO9\u0094\u0091«\u0090_ÕÃ¹¥\u008eõaÖÌçí\u009bV\u008fe·ìïA\u009fNñ=\u0007v=MÝ\"Ô¦þ¡>\u0081\u0002\u0002/Ï\u008b\u009f¼s±Þ\"·\fÈÑ´\u0013\u009d]Ã&ú|õ\u001d7\nQÐVDM}Ô\u0019£\u0081^ãéý¦\u009c|¤EZ<ò\u0001;4\u0095G \u009cP{úëÕzÀ\u00019\u0098 äû.\u0086L<A®Ä\"\u0016.«ß\nö\u0097\u0097D²¦?\rAS\u000bt\fÀ\\¶\u0080\u0091UP\u0085w+\r¤ù¸¶»z|\u009d\u0015<P\u0084êá$²ÆÇÙJE*ïEpæ%L\nÊ'>t\u001a:Öº¼ /Å\nF_ûz\u0003\u0011ç×\u0081L\t+\u000b\u0089sZå!Þ²UÏF\u001aÀ^\u0082©~UÄ\u0004çÂK\u00186û\u00adùÃóZ«Ã÷¶!¯\fñ\u0012uÑ¢·\u009b\u0095«=á±Lç÷\u0081µé§²¸.ÝÑ*F\u001bO\u0096\u0094d«._\u0016ÉS´VüAÈßæI3®\u0010Ðâ³*\fæÚ>yS¸´2¼Ø¢\\/¥ó\u0007?fª¶\u0094\u0086\u0017\u0006ËrÂFàÖ\nóO¦°_Z\u0007È~.\u000e¦Á-`\u001ddS\u0002xÍh\u008cë0\u0007¾ÓY8º\u0006å%\u000b£ð\b@\u0086ý\u00ad\t\u008c\u0083»¢Dô1¡±\u009662å!!¬:bÍ\u0005Ã|Uè:Àó\u008d\n\u008eP\tSª&¹G©ß\u0006ÏãºpIÐ\u0004³L¿ü\u001eÊ\u0099ÈOGn\u001d°\u0015/\u0000ÏÅ×ÿû\u0085)¨À-b\u000f¤«\"ñ\u00053.\u001c7\u001cçãu\u0014Kû\u008f\u009a¡ \u0004OÄtÔêz\u009b\u009f\u0004ÊÍ5h_\u0089\n¹ë5$Ñ®à\u008d!C>&ZU7ôakQÛ\u0013ÙHó \u0092óÜ\u0014ò\u0098[[yî\u0011¦ì\u009b\u009bb=\u0006\u0011Dc\u0085ÿãw.:Ð\u0004eª¾ \u0011ñ¯¼M=;\f§\u0005¤\u0085\u0090AÅ\u0006N\u0082\u009e Z^\u000f\u009b\u000f$\u0090\fYF\u007fZ±è#øÀ7#n\u0082\\,Õ\u0002O=_\u009eIùû\u001dÒ>Þ¸\u0087ªz$6\n\u0084Ð\u0091¨L{ÇÃ\\eÈ\u0010^\u0011\u009cª\u0019û¿/DmXñ\u0085ñàûUj;\u0084\u0012gãÊÁKò|Ê4{TôÉ 6\u001a+Ô\u008epXõ\u0087\u0010Ñü\u008b\u009cÒí³R\u0019è Å\u0091S\u0018;ÑD\u008bÍ\u0096O^b\u009eøHQÌq]d³ÅiÞn²þr¨¨ßâ+#\u009fÏkXi\u0007\u0085ª)D\u0096\u0005\u0001\"m\u008b$\u0019}b÷`w B\u001f\u009aoÔÑ\u009c\u0083^\n\u0017D\u009c#p\u001f\u001d4Í6\u009d\u0082\",\u001a\u0002¶=`\u009e®ù\u0006\u001dQ.\u0016¯I¢Þ«iº\u0082%3(û=Àá\"ö}IF\u008dWÑé\nSÒ#Ù;ñ\u008e¯ûÔ\u0011\u0083\u000f\u001c°ÓO\u0006âw\u001aJ\u001d\u0003¬\u001ahk\n<ÏBÝì\u0007\u008c×V¨\u0013D\u0001\u0019\\}\fZüý¦\u001dþgö\u0098.4L5)³\u009dçÏ¢~¡²\u0082oòÇ\u008dÚ Ö8°\u008cAf×~\u001a\\Æ\u0016Óº°â\u0093\u00160Ì\u0011é-F\u0017ç\u0004î¹\u0016\u00127ä$\røÿ\u0098\nn÷ô\\´X´\u009a\u001bo\tfv;1ÕÊ8Fá*\u001cU\u0012\u0081ÜRñ/\u008bïZ\u0091#\u0089\u001a^\u000eR\u0012ÚÞÂy\u000eÌ`S\fPmóïÆÛ,FZÍLM Ò(Ëy'¨\u0011h\u009440¬Á½;jÞ\f@êã\u0001ê\u0004N\u0014·£\u0013\u008aìz\tÏµ¾²Lûwe9\u000f\u0080(Gt`ÅËìëÃÞm>\tï\u000fK\u000f9¸[\u001cÜÅ?æ\u00adÓÏ\u0087Ñ\u000b¿²º!\u0090¹#T\u0096Fä\fç\"ª§ô\\R(\u009e°îx\u0004$\rüS\u00159[¶\u0017\u0088eäÑ*\u0003çJ.zeð\u0082\u0006\u0082ù\u009b\u00101:h)»¡69'xJ\u0082ùjÔ\u0088\fC\u008b>\u0092fú\u0000üÔ*§+\u0007«Î8£Æ$]\u00102Ú\u000bÂ²ÈÊéæ>\u0089m\u0087x\u0097c\u000e-<õR×HÂsØ¢2DI]\u0004Ì\u0086Ü°\u0004ü ÚtBWg{\u00901\u0095ÓÏÌÀ;2¢h\u0013\u0019\u001bÀ\u0012´\u0002É\u0098~\u009cQÊw;âËÒ%}~[óÐ\u0081µV´?mmJ\u0007BY4Mä\u0018á÷ý¹Ì\u001a\u009e\u00ad\u0016\u008b\u0094aß\ruxWMR\u008f¾\u0097\u000eÇ\u0000\u000bá ²ÊÇ%¦#!\u0019\u0092\u001aðiÍ\u000f3|$ðÔ©Új\u0082\u000eóÞ\u00974\u000b+O}\tÕ&\u0091W>g\b\u008fÄ\u0004\u008b\u0006#H\u0004àâÕ)\rW²\u0013\u0014Ú¤¯ò,kD\u009ei<\fP¯r\u0090\u001e\u0092Ð\u000e\u009fF\u0085ÍP\rppn£¼;\u009awp¯\u0019\u009d\u008f\u0086o\u009b\u0090`NN^9p©§S|Ç«d\u008a17!\u001c\u0094£P\u0003â¾¸n¯\u001d\u0007KXçIm(\u001f\u0005¥ä\u001e\u0088HJ\u0099\f¢ý\n8´z v¦ä\u0011²eBÕ«ËÙ9dÿËpçW¡\u00888\u009b\u008dÍ\u0012}¼O3`\u0015Å¬\u0017ï3\u009dÌÛ%K*ì\u0001êÁ\u0085\u0089ÜcdV¾ôê\u008at\u0086óþöjÂÞ°\u000f\u009a\n7q\u007f\u001dk²áÂ,W¥LªUPÿÃ\u008a\u008fð×£è¾\bCºJ\u0085Òóäq\u0082ÃÇ\u0093\u0012û¹ó\u0099_ÍZºè)ôÊñû½§2\u001fl²_uZë¬\u008b\u0019úvëU3o=)í=ô¸øTv¹ê@»Â\u0080\u0088oëFåi¸!¿nnÜ~\tÌ\u0011Þ&@iö7\t>Ì\u009e\b¯_r\u001e3u_\fÁC\u0010ÎÝ`¸¼\u007f#\u0091Éy?9Gé|\u0084\tõ5Lg\u0007\u009c$êß#Ì\u0085¤§\u000b#g(%\u007f¯\u0081þ\u008aýÅ5-=¤p\u0011\u008eI\u009cøBö\u008bPcêIã\u008a¸¯÷L\u0004\u0098g¦£\u0005aKa¦¥\n\u001c\u001fFÇlD\u009c¿T¥;N]X×U}_Ò]c\tFôýÙÄ\u0015\u008e}p\u0087°3¼¿4x{6\u0096\u0019F\u000e§\n$TÐk¯\u0080ÞDj)\u00adÂ4n\u0010ÌÂÓÆ\u0006\u0082zôc2NcX\u0010U\u0085_Í]\u0080\t:òeØ&ÒIÍ~Ñ0\u0088æ\u0082YÍ ÁÎ\u009d^éÍ4.^ND'\u009cÏ\u0000Wx\u0093ö\u001e\u001c?\f\u0093\f5\u000b+Ñ_Ñ3@ôS\f\u009e\nB=\u0016 ZU?+\u001a3,\u0000Õ\u0091Æl_x\u0096¹ë\u0095W{Èº\u0091Õüeã\u0084ÂSò³ýùB\u0004±\u000e¥\u008a>kIáÄa\u0083¶\u0097\u00067)®\u0087D\u008cÖ\u0016/¿SÎÈóÖ\\Ä\u0001±§\u000eÄêÌì8}à#/Y^\f/\u001b\u008c½\u0087\bÛ\\z\\\u001d\u0096PCv6I3TÐ³¸\\Ù¢!¯\u009d\u0012ú@w\u001b6ýTõ'õÿ46\u0095ÇÒ{8Êv\u0081T¾#±\u008d¡ÄÛ±.q-£øÏW\u0004\u008eÚkæJ\u0086Â¸á<Z?´lù}õúÃÜ\u0085\u0005ëôò\u0085 'Ò\"Ó\u0083àw\u008bü\u0087¦\u0097¦\"¶\u001dt\u009a\u0019!yL\u0089lG\u009fRµõ¦ Ù\u000bú\u001e\u0081î[JmA\u009fëó\u0007yÿ\u007f*\u0086G\u0081\u0005³\u0094Ü\u0086\u0010\u000e\u0006s9&\u008e¢\u000fNX.Ûð\u009d¿&\u008cÀ\u0000d^\u000b>\u001cqº\u008c}B\u008dÙ<\u0007íkê\u009a¢á\u009b\u0093\u0001\u0011¬¿\u00adHó3´_\u0001\u0002\u0084\u0003¤U\u0096\u000e\u009fs\n6ù®Ï[ëæ\u001aé¥\u009c";
      int var4 = "ûëî\u0001\u0083§\u0085\u0089\u0006\bb+\u009fGgebÛ/\u0095¥ílú\u0002Á\u0019eA \u0094\u0091Ë{C\u0014\u00ad)\u009b¥rÔÀü\u001a.¾\u0089ûÝ\u009dá;êqvÏ¡\u0005\u00ad(òËÒ\tJ\u001e·¨·f\u0095\u0089ícé\u0002ÁÓ\u0018gT¤N\u0000\u008c\u000bnÓ9ó2\u00adÞ7¯¢\u001bín\u00180ÕÅ\"³²ç*¢Â¡%\u0082\u009dò\u0099\u008d\u0011 ¯8\u009f\u008c¨l 'RTö\u0005ãä\u001dæïÂ\u0019;\u0082ÑÁFfO9\u0094\u0091«\u0090_ÕÃ¹¥\u008eõaÖÌçí\u009bV\u008fe·ìïA\u009fNñ=\u0007v=MÝ\"Ô¦þ¡>\u0081\u0002\u0002/Ï\u008b\u009f¼s±Þ\"·\fÈÑ´\u0013\u009d]Ã&ú|õ\u001d7\nQÐVDM}Ô\u0019£\u0081^ãéý¦\u009c|¤EZ<ò\u0001;4\u0095G \u009cP{úëÕzÀ\u00019\u0098 äû.\u0086L<A®Ä\"\u0016.«ß\nö\u0097\u0097D²¦?\rAS\u000bt\fÀ\\¶\u0080\u0091UP\u0085w+\r¤ù¸¶»z|\u009d\u0015<P\u0084êá$²ÆÇÙJE*ïEpæ%L\nÊ'>t\u001a:Öº¼ /Å\nF_ûz\u0003\u0011ç×\u0081L\t+\u000b\u0089sZå!Þ²UÏF\u001aÀ^\u0082©~UÄ\u0004çÂK\u00186û\u00adùÃóZ«Ã÷¶!¯\fñ\u0012uÑ¢·\u009b\u0095«=á±Lç÷\u0081µé§²¸.ÝÑ*F\u001bO\u0096\u0094d«._\u0016ÉS´VüAÈßæI3®\u0010Ðâ³*\fæÚ>yS¸´2¼Ø¢\\/¥ó\u0007?fª¶\u0094\u0086\u0017\u0006ËrÂFàÖ\nóO¦°_Z\u0007È~.\u000e¦Á-`\u001ddS\u0002xÍh\u008cë0\u0007¾ÓY8º\u0006å%\u000b£ð\b@\u0086ý\u00ad\t\u008c\u0083»¢Dô1¡±\u009662å!!¬:bÍ\u0005Ã|Uè:Àó\u008d\n\u008eP\tSª&¹G©ß\u0006ÏãºpIÐ\u0004³L¿ü\u001eÊ\u0099ÈOGn\u001d°\u0015/\u0000ÏÅ×ÿû\u0085)¨À-b\u000f¤«\"ñ\u00053.\u001c7\u001cçãu\u0014Kû\u008f\u009a¡ \u0004OÄtÔêz\u009b\u009f\u0004ÊÍ5h_\u0089\n¹ë5$Ñ®à\u008d!C>&ZU7ôakQÛ\u0013ÙHó \u0092óÜ\u0014ò\u0098[[yî\u0011¦ì\u009b\u009bb=\u0006\u0011Dc\u0085ÿãw.:Ð\u0004eª¾ \u0011ñ¯¼M=;\f§\u0005¤\u0085\u0090AÅ\u0006N\u0082\u009e Z^\u000f\u009b\u000f$\u0090\fYF\u007fZ±è#øÀ7#n\u0082\\,Õ\u0002O=_\u009eIùû\u001dÒ>Þ¸\u0087ªz$6\n\u0084Ð\u0091¨L{ÇÃ\\eÈ\u0010^\u0011\u009cª\u0019û¿/DmXñ\u0085ñàûUj;\u0084\u0012gãÊÁKò|Ê4{TôÉ 6\u001a+Ô\u008epXõ\u0087\u0010Ñü\u008b\u009cÒí³R\u0019è Å\u0091S\u0018;ÑD\u008bÍ\u0096O^b\u009eøHQÌq]d³ÅiÞn²þr¨¨ßâ+#\u009fÏkXi\u0007\u0085ª)D\u0096\u0005\u0001\"m\u008b$\u0019}b÷`w B\u001f\u009aoÔÑ\u009c\u0083^\n\u0017D\u009c#p\u001f\u001d4Í6\u009d\u0082\",\u001a\u0002¶=`\u009e®ù\u0006\u001dQ.\u0016¯I¢Þ«iº\u0082%3(û=Àá\"ö}IF\u008dWÑé\nSÒ#Ù;ñ\u008e¯ûÔ\u0011\u0083\u000f\u001c°ÓO\u0006âw\u001aJ\u001d\u0003¬\u001ahk\n<ÏBÝì\u0007\u008c×V¨\u0013D\u0001\u0019\\}\fZüý¦\u001dþgö\u0098.4L5)³\u009dçÏ¢~¡²\u0082oòÇ\u008dÚ Ö8°\u008cAf×~\u001a\\Æ\u0016Óº°â\u0093\u00160Ì\u0011é-F\u0017ç\u0004î¹\u0016\u00127ä$\røÿ\u0098\nn÷ô\\´X´\u009a\u001bo\tfv;1ÕÊ8Fá*\u001cU\u0012\u0081ÜRñ/\u008bïZ\u0091#\u0089\u001a^\u000eR\u0012ÚÞÂy\u000eÌ`S\fPmóïÆÛ,FZÍLM Ò(Ëy'¨\u0011h\u009440¬Á½;jÞ\f@êã\u0001ê\u0004N\u0014·£\u0013\u008aìz\tÏµ¾²Lûwe9\u000f\u0080(Gt`ÅËìëÃÞm>\tï\u000fK\u000f9¸[\u001cÜÅ?æ\u00adÓÏ\u0087Ñ\u000b¿²º!\u0090¹#T\u0096Fä\fç\"ª§ô\\R(\u009e°îx\u0004$\rüS\u00159[¶\u0017\u0088eäÑ*\u0003çJ.zeð\u0082\u0006\u0082ù\u009b\u00101:h)»¡69'xJ\u0082ùjÔ\u0088\fC\u008b>\u0092fú\u0000üÔ*§+\u0007«Î8£Æ$]\u00102Ú\u000bÂ²ÈÊéæ>\u0089m\u0087x\u0097c\u000e-<õR×HÂsØ¢2DI]\u0004Ì\u0086Ü°\u0004ü ÚtBWg{\u00901\u0095ÓÏÌÀ;2¢h\u0013\u0019\u001bÀ\u0012´\u0002É\u0098~\u009cQÊw;âËÒ%}~[óÐ\u0081µV´?mmJ\u0007BY4Mä\u0018á÷ý¹Ì\u001a\u009e\u00ad\u0016\u008b\u0094aß\ruxWMR\u008f¾\u0097\u000eÇ\u0000\u000bá ²ÊÇ%¦#!\u0019\u0092\u001aðiÍ\u000f3|$ðÔ©Új\u0082\u000eóÞ\u00974\u000b+O}\tÕ&\u0091W>g\b\u008fÄ\u0004\u008b\u0006#H\u0004àâÕ)\rW²\u0013\u0014Ú¤¯ò,kD\u009ei<\fP¯r\u0090\u001e\u0092Ð\u000e\u009fF\u0085ÍP\rppn£¼;\u009awp¯\u0019\u009d\u008f\u0086o\u009b\u0090`NN^9p©§S|Ç«d\u008a17!\u001c\u0094£P\u0003â¾¸n¯\u001d\u0007KXçIm(\u001f\u0005¥ä\u001e\u0088HJ\u0099\f¢ý\n8´z v¦ä\u0011²eBÕ«ËÙ9dÿËpçW¡\u00888\u009b\u008dÍ\u0012}¼O3`\u0015Å¬\u0017ï3\u009dÌÛ%K*ì\u0001êÁ\u0085\u0089ÜcdV¾ôê\u008at\u0086óþöjÂÞ°\u000f\u009a\n7q\u007f\u001dk²áÂ,W¥LªUPÿÃ\u008a\u008fð×£è¾\bCºJ\u0085Òóäq\u0082ÃÇ\u0093\u0012û¹ó\u0099_ÍZºè)ôÊñû½§2\u001fl²_uZë¬\u008b\u0019úvëU3o=)í=ô¸øTv¹ê@»Â\u0080\u0088oëFåi¸!¿nnÜ~\tÌ\u0011Þ&@iö7\t>Ì\u009e\b¯_r\u001e3u_\fÁC\u0010ÎÝ`¸¼\u007f#\u0091Éy?9Gé|\u0084\tõ5Lg\u0007\u009c$êß#Ì\u0085¤§\u000b#g(%\u007f¯\u0081þ\u008aýÅ5-=¤p\u0011\u008eI\u009cøBö\u008bPcêIã\u008a¸¯÷L\u0004\u0098g¦£\u0005aKa¦¥\n\u001c\u001fFÇlD\u009c¿T¥;N]X×U}_Ò]c\tFôýÙÄ\u0015\u008e}p\u0087°3¼¿4x{6\u0096\u0019F\u000e§\n$TÐk¯\u0080ÞDj)\u00adÂ4n\u0010ÌÂÓÆ\u0006\u0082zôc2NcX\u0010U\u0085_Í]\u0080\t:òeØ&ÒIÍ~Ñ0\u0088æ\u0082YÍ ÁÎ\u009d^éÍ4.^ND'\u009cÏ\u0000Wx\u0093ö\u001e\u001c?\f\u0093\f5\u000b+Ñ_Ñ3@ôS\f\u009e\nB=\u0016 ZU?+\u001a3,\u0000Õ\u0091Æl_x\u0096¹ë\u0095W{Èº\u0091Õüeã\u0084ÂSò³ýùB\u0004±\u000e¥\u008a>kIáÄa\u0083¶\u0097\u00067)®\u0087D\u008cÖ\u0016/¿SÎÈóÖ\\Ä\u0001±§\u000eÄêÌì8}à#/Y^\f/\u001b\u008c½\u0087\bÛ\\z\\\u001d\u0096PCv6I3TÐ³¸\\Ù¢!¯\u009d\u0012ú@w\u001b6ýTõ'õÿ46\u0095ÇÒ{8Êv\u0081T¾#±\u008d¡ÄÛ±.q-£øÏW\u0004\u008eÚkæJ\u0086Â¸á<Z?´lù}õúÃÜ\u0085\u0005ëôò\u0085 'Ò\"Ó\u0083àw\u008bü\u0087¦\u0097¦\"¶\u001dt\u009a\u0019!yL\u0089lG\u009fRµõ¦ Ù\u000bú\u001e\u0081î[JmA\u009fëó\u0007yÿ\u007f*\u0086G\u0081\u0005³\u0094Ü\u0086\u0010\u000e\u0006s9&\u008e¢\u000fNX.Ûð\u009d¿&\u008cÀ\u0000d^\u000b>\u001cqº\u008c}B\u008dÙ<\u0007íkê\u009a¢á\u009b\u0093\u0001\u0011¬¿\u00adHó3´_\u0001\u0002\u0084\u0003¤U\u0096\u000e\u009fs\n6ù®Ï[ëæ\u001aé¥\u009c"
         .length();
      char var1 = '%';
      int var8 = -1;

      label52:
      while (true) {
         byte var10000 = 123;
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
               byte var33;
               char[] var37;
               int var10006;
               if (var10004 <= 1) {
                  var37 = var24;
                  var33 = var10000;
                  var10006 = var6;
               } else {
                  var27 = var10000;
                  var14 = var10004;
                  if (var10004 <= var6) {
                     break label47;
                  }

                  var37 = var24;
                  var33 = var10000;
                  var10006 = var6;
               }

               while (true) {
                  var37[var10006] = (char)(var37[var10006] ^ var33 ^ switch (var6 % 7) {
                     case 0 -> 66;
                     case 1 -> 110;
                     case 2 -> 90;
                     case 3 -> 27;
                     case 4 -> 105;
                     case 5 -> 84;
                     default -> 90;
                  });
                  var6++;
                  if (var27 == 0) {
                     var10006 = var27;
                     var37 = var20;
                     var33 = var27;
                  } else {
                     if (var14 <= var6) {
                        break;
                     }

                     var37 = var20;
                     var33 = var27;
                     var10006 = var6;
                  }
               }
            }

            String var29 = new String(var20).intern();
            switch (var10002) {
               case 0:
                  var5[var3++] = var29;
                  if ((var8 += var1) >= var4) {
                     h = var5;
                     i = new String[92];
                     lIllllIlllIIllIllllllIIIIIIIIIIllIIlllIIIlllIIlIIIIllIIllIIllIIllIIIIlllIIIlIlllIlIlI = new lllIlIIIllllIllllllIIIIllllllIllIIllllIllIIIlllIllIllIIlIIllIIlIllIIllllIIlIlIIIllIIl.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll(
                        (kotlin.jvm.internal.DefaultConstructorMarker) null
                     );
                     lIllllIIIIIIlIlIIlIIlIlIllIIIlllllIlllIIIIlIlllIIIlIIlIIllllIllllIllIlIIllIlIllIIIlII = new lllIlIIIllllIllllllIIIIllllllIllIIllllIllIIIlllIllIllIIlIIllIIlIllIIllllIIlIlIIIllIIl();
                     IIIllIIlIIlllllIlIlIIIIllIIIIlIlIlllIlIlIlIlIIlIIIlIIllIllIIIIIllllllIlIlIIIIIIIlllll = new BlockPos(33, 72, 11);
                     BigDecimal var30 = BigDecimal.ZERO;
                     short var41 = -15271;
                     short var46 = -32207;
                     Intrinsics.checkNotNullExpressionValue(BigDecimal.ZERO, "ZERO");
                     BigDecimal var42 = BigDecimal.ZERO;
                     short var49 = -15271;
                     short var52 = -32207;
                     Intrinsics.checkNotNullExpressionValue(BigDecimal.ZERO, "ZERO");
                     lIIlIIIIIIIIIIlIlllIlIlIIlllIlIllIIIIIlllIlIlIlllIIIlIlllllllllllllllllllIIIllIIIlIIl = new lIllllIlIlIlIlIIIlIlIllIIlIIIlIIIIIllllIllllIIlIllIlIIllIlIlIIIllllIllIIlIIIlllIIllII(
                        false, var30, false, var42
                     );
                     IIllIIllIllIIlIlIlIllIlIIlIIlIIlIIIIIlIIIIIllIllIIIIIllllIIIlIIllllIIIIllIIllIllIllll = new lIIIIIIIIlIlIlIlIIIlIlIllIIIlIIllIIllIlIlIIlIIIlIlIIIIIIIIllIllIIllllllIlIIlIIllIIlIl(
                        0, 0, null, 6, null
                     );
                     IIIlIIllIIlIlIlIlllIIIIlIlIIIIlIllllllIIlllIllIlllIlIllIIllllIIIllllIIlIlIllIIIIllIll = SetsKt.emptySet();
                     lIlIIlIIIlIllIIIlIIIIlllllllllIIlllIlIllllIIIIIIlIlIIlIIIIIllIllllIllllIlllIlIlIlllII = new LinkedHashSet<>();
                     IIIIIIIIllIllIIIlIllIllllIlIIlIIIIllIIIIIllIIIllIIlllIIlIIIlIIllIIllIIlIlIIIIIIIlllII = new lIIlIIIIIIlIIlIIIIlIIIlllIlllIIIllIllIllIlIIlIlIIIIllIIllIIIIlIIllllIIlIllIlIllllIlll();
                     lIlIlIIllIIIllIIlllllIlIIlIllIlIIlIllIIIlIIlllIlIllllllllllIIIIlIIIlIllIIlIlIlIlIlIIl = new ArrayList<>();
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

                  var2 = "\u0084O=©Å\u008eq\u0090¤\u0017\nô¹\u0093\u007f«í\u000b\u0018ZÈ\u0088\u0097ÃI\u0013\u001f÷\u008fÖW\f:\u0004\u009f\u0081\u0004)";
                  var4 = "\u0084O=©Å\u008eq\u0090¤\u0017\nô¹\u0093\u007f«í\u000b\u0018ZÈ\u0088\u0097ÃI\u0013\u001f÷\u008fÖW\f:\u0004\u009f\u0081\u0004)"
                     .length();
                  var1 = '!';
                  var8 = -1;
            }

            var10000 = 9;
            var10001 = var2.substring(++var8, var8 + var1);
            var10002 = 0;
         }
      }
   }
}

   private static NoSuchElementException a(NoSuchElementException var0) {
      return var0;
   }

   private static String a(int var0, int var1) {
      int var2 = (var0 ^ -15249) & 65535;
      if (i[var2] == null) {
         char[] var3 = h[var2].toCharArray();

         short var4 = switch (var3[0] & 0xFF) {
            case 0 -> 241;
            case 1 -> 22;
            case 2 -> 185;
            case 3 -> 157;
            case 4 -> 161;
            case 5 -> 59;
            case 6 -> 246;
            case 7 -> 37;
            case 8 -> 231;
            case 9 -> 118;
            case 10 -> 48;
            case 11 -> 198;
            case 12 -> 221;
            case 13 -> 126;
            case 14 -> 85;
            case 15 -> 140;
            case 16 -> 78;
            case 17 -> 170;
            case 18 -> 110;
            case 19 -> 237;
            case 20 -> 218;
            case 21 -> 249;
            case 22 -> 151;
            case 23 -> 255;
            case 24 -> 8;
            case 25 -> 62;
            case 26 -> 13;
            case 27 -> 230;
            case 28 -> 57;
            case 29 -> 183;
            case 30 -> 91;
            case 31 -> 56;
            case 32 -> 54;
            case 33 -> 92;
            case 34 -> 131;
            case 35 -> 196;
            case 36 -> 228;
            case 37 -> 138;
            case 38 -> 30;
            case 39 -> 124;
            case 40 -> 169;
            case 41 -> 17;
            case 42 -> 69;
            case 43 -> 14;
            case 44 -> 236;
            case 45 -> 254;
            case 46 -> 209;
            case 47 -> 100;
            case 48 -> 184;
            case 49 -> 11;
            case 50 -> 38;
            case 51 -> 212;
            case 52 -> 18;
            case 53 -> 76;
            case 54 -> 238;
            case 55 -> 44;
            case 56 -> 66;
            case 57 -> 83;
            case 58 -> 50;
            case 59 -> 129;
            case 60 -> 20;
            case 61 -> 251;
            case 62 -> 232;
            case 63 -> 199;
            case 64 -> 173;
            case 65 -> 148;
            case 66 -> 189;
            case 67 -> 252;
            case 68 -> 46;
            case 69 -> 174;
            case 70 -> 222;
            case 71 -> 25;
            case 72 -> 127;
            case 73 -> 73;
            case 74 -> 226;
            case 75 -> 144;
            case 76 -> 190;
            case 77 -> 216;
            case 78 -> 112;
            case 79 -> 128;
            case 80 -> 192;
            case 81 -> 67;
            case 82 -> 134;
            case 83 -> 77;
            case 84 -> 29;
            case 85 -> 94;
            case 86 -> 225;
            case 87 -> 200;
            case 88 -> 88;
            case 89 -> 58;
            case 90 -> 186;
            case 91 -> 9;
            case 92 -> 253;
            case 93 -> 24;
            case 94 -> 202;
            case 95 -> 177;
            case 96 -> 210;
            case 97 -> 111;
            case 98 -> 36;
            case 99 -> 163;
            case 100 -> 51;
            case 101 -> 28;
            case 102 -> 64;
            case 103 -> 224;
            case 104 -> 130;
            case 105 -> 141;
            case 106 -> 68;
            case 107 -> 119;
            case 108 -> 250;
            case 109 -> 120;
            case 110 -> 31;
            case 111 -> 152;
            case 112 -> 132;
            case 113 -> 6;
            case 114 -> 63;
            case 115 -> 99;
            case 116 -> 180;
            case 117 -> 19;
            case 118 -> 33;
            case 119 -> 217;
            case 120 -> 168;
            case 121 -> 178;
            case 122 -> 5;
            case 123 -> 136;
            case 124 -> 117;
            case 125 -> 219;
            case 126 -> 97;
            case 127 -> 191;
            case 128 -> 162;
            case 129 -> 7;
            case 130 -> 213;
            case 131 -> 182;
            case 132 -> 101;
            case 133 -> 72;
            case 134 -> 167;
            case 135 -> 27;
            case 136 -> 108;
            case 137 -> 40;
            case 138 -> 0;
            case 139 -> 175;
            case 140 -> 10;
            case 141 -> 207;
            case 142 -> 211;
            case 143 -> 197;
            case 144 -> 171;
            case 145 -> 220;
            case 146 -> 214;
            case 147 -> 187;
            case 148 -> 93;
            case 149 -> 61;
            case 150 -> 79;
            case 151 -> 204;
            case 152 -> 1;
            case 153 -> 16;
            case 154 -> 87;
            case 155 -> 147;
            case 156 -> 47;
            case 157 -> 122;
            case 158 -> 105;
            case 159 -> 107;
            case 160 -> 43;
            case 161 -> 23;
            case 162 -> 176;
            case 163 -> 133;
            case 164 -> 244;
            case 165 -> 65;
            case 166 -> 115;
            case 167 -> 160;
            case 168 -> 26;
            case 169 -> 104;
            case 170 -> 172;
            case 171 -> 159;
            case 172 -> 137;
            case 173 -> 239;
            case 174 -> 75;
            case 175 -> 195;
            case 176 -> 149;
            case 177 -> 165;
            case 178 -> 125;
            case 179 -> 229;
            case 180 -> 243;
            case 181 -> 80;
            case 182 -> 223;
            case 183 -> 106;
            case 184 -> 166;
            case 185 -> 4;
            case 186 -> 235;
            case 187 -> 42;
            case 188 -> 181;
            case 189 -> 74;
            case 190 -> 96;
            case 191 -> 102;
            case 192 -> 193;
            case 193 -> 142;
            case 194 -> 89;
            case 195 -> 240;
            case 196 -> 45;
            case 197 -> 146;
            case 198 -> 155;
            case 199 -> 113;
            case 200 -> 121;
            case 201 -> 179;
            case 202 -> 81;
            case 203 -> 32;
            case 204 -> 70;
            case 205 -> 247;
            case 206 -> 49;
            case 207 -> 234;
            case 208 -> 34;
            case 209 -> 98;
            case 210 -> 103;
            case 211 -> 206;
            case 212 -> 35;
            case 213 -> 90;
            case 214 -> 145;
            case 215 -> 203;
            case 216 -> 71;
            case 217 -> 52;
            case 218 -> 194;
            case 219 -> 2;
            case 220 -> 201;
            case 221 -> 109;
            case 222 -> 227;
            case 223 -> 135;
            case 224 -> 123;
            case 225 -> 143;
            case 226 -> 116;
            case 227 -> 3;
            case 228 -> 139;
            case 229 -> 248;
            case 230 -> 82;
            case 231 -> 154;
            case 232 -> 55;
            case 233 -> 84;
            case 234 -> 114;
            case 235 -> 233;
            case 236 -> 12;
            case 237 -> 242;
            case 238 -> 150;
            case 239 -> 208;
            case 240 -> 95;
            case 241 -> 21;
            case 242 -> 60;
            case 243 -> 156;
            case 244 -> 188;
            case 245 -> 245;
            case 246 -> 158;
            case 247 -> 153;
            case 248 -> 164;
            case 249 -> 15;
            case 250 -> 215;
            case 251 -> 205;
            case 252 -> 86;
            case 253 -> 39;
            case 254 -> 53;
            default -> 41;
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

         i[var2] = new String(var3).intern();
      }

      return i[var2];
   }

   public static final class llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll {
        // PX-FIX varargs-ctor: entry args lost by obfuscator
        public llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll(Object... px) {
        }
      public llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll(kotlin.jvm.internal.DefaultConstructorMarker px) {
         this();
      }

      private static lllIlIIllIlIIIIIllllIllIlllllIlIIIIIIlIlIllIIlIIlllIllIlllllIIIIIIlIIIIIlIllllIlllIll[] IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl;
      private static String[] a;
      private static String[] b;

      private llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll() {
      }

      @NotNull
      public final lllIlIIIllllIllllllIIIIllllllIllIIllllIllIIIlllIllIllIIlIIllIIlIllIIllllIIlIlIIIllIIl a() {
         return lllIlIIIllllIllllllIIIIllllllIllIIllllIllIIIlllIllIllIIlIIllIIlIllIIllllIIlIlIIIllIIl.lIllllIIIIIIlIlIIlIIlIlIllIIIlllllIlllIIIIlIlllIIIlIIlIIllllIllllIllIlIIllIlIllIIIlII;
      }

      @NotNull
      public final lIllllIlIlIlIlIIIlIlIllIIlIIIlIIIIIllllIllllIIlIllIlIIllIlIlIIIllllIllIIlIIIlllIIllII b() {
         return lllIlIIIllllIllllllIIIIllllllIllIIllllIllIIIlllIllIllIIlIIllIIlIllIIllllIIlIlIIIllIIl.lIIlIIIIIIIIIIlIlllIlIlIIlllIlIllIIIIIlllIlIlIlllIIIlIlllllllllllllllllllIIIllIIIlIIl;
      }

      public final void a(@NotNull lIllllIlIlIlIlIIIlIlIllIIlIIIlIIIIIllllIllllIIlIllIlIIllIlIlIIIllllIllIIlIIIlllIIllII var1) {
         short var10001 = -26081;
         short var10002 = 25997;
         Intrinsics.checkNotNullParameter(var1, "<set-?>");
         lllIlIIIllllIllllllIIIIllllllIllIIllllIllIIIlllIllIllIIlIIllIIlIllIIllllIIlIlIIIllIIl.lIIlIIIIIIIIIIlIlllIlIlIIlllIlIllIIIIIlllIlIlIlllIIIlIlllllllllllllllllllIIIllIIIlIIl = var1;
      }

      @NotNull
      public final lIIIIIIIIlIlIlIlIIIlIlIllIIIlIIllIIllIlIlIIlIIIlIlIIIIIIIIllIllIIllllllIlIIlIIllIIlIl c() {
         return lllIlIIIllllIllllllIIIIllllllIllIIllllIllIIIlllIllIllIIlIIllIIlIllIIllllIIlIlIIIllIIl.IIllIIllIllIIlIlIlIllIlIIlIIlIIlIIIIIlIIIIIllIllIIIIIllllIIIlIIllllIIIIllIIllIllIllll;
      }

      public final void a(@NotNull lIIIIIIIIlIlIlIlIIIlIlIllIIIlIIllIIllIlIlIIlIIIlIlIIIIIIIIllIllIIllllllIlIIlIIllIIlIl var1) {
         short var10001 = -26081;
         short var10002 = 25997;
         Intrinsics.checkNotNullParameter(var1, "<set-?>");
         lllIlIIIllllIllllllIIIIllllllIllIIllllIllIIIlllIllIllIIlIIllIIlIllIIllllIIlIlIIIllIIl.IIllIIllIllIIlIlIlIllIlIIlIIlIIlIIIIIlIIIIIllIllIIIIIllllIIIlIIllllIIIIllIIllIllIllll = var1;
      }

      @NotNull
      public final Set<lllIlIIllIIlIlIlIllIllIIlIllIIlIlllIIlIIlIIIIlIIlIIIlIlIIlIIIlIIllllIIIIIllllllIIllll> d() {
         return ((Set<lllIlIIllIIlIlIlIllIllIIlIllIIlIlllIIlIIlIIIIlIIlIIIlIlIIlIIIlIIllllIIIIIllllllIIllll>)(Object)(lllIlIIIllllIllllllIIIIllllllIllIIllllIllIIIlllIllIllIIlIIllIIlIllIIllllIIlIlIIIllIIl.IIIlIIllIIlIlIlIlllIIIIlIlIIIIlIllllllIIlllIllIlllIlIllIIllllIIIllllIIlIlIllIIIIllIll));
      }

      public final void a(@NotNull Set<? extends lllIlIIllIIlIlIlIllIllIIlIllIIlIlllIIlIIlIIIIlIIlIIIlIlIIlIIIlIIllllIIIIIllllllIIllll> var1) {
         short var10001 = -26082;
         short var10002 = 15325;
         Intrinsics.checkNotNullParameter(var1, "<set-?>");
         lllIlIIIllllIllllllIIIIllllllIllIIllllIllIIIlllIllIllIIlIIllIIlIllIIllllIIlIlIIIllIIl.IIIlIIllIIlIlIlIlllIIIIlIlIIIIlIllllllIIlllIllIlllIlIllIIllllIIIllllIIlIlIllIIIIllIll = var1;
      }

      @Nullable
      public final lllIlIIllIIlIlIlIllIllIIlIllIIlIlllIIlIIlIIIIlIIlIIIlIlIIlIIIlIIllllIIIIIllllllIIllll e() {
         return lllIlIIIllllIllllllIIIIllllllIllIIllllIllIIIlllIllIllIIlIIllIIlIllIIllllIIlIlIIIllIIl.lIIIIlIIIIlIIllIlIlIIlIlIlIIlIIlIllIIllllIlIllIllIIllIIIIllllllIlIlIlIIllIIlIIIlIlllI;
      }

      public final void a(@Nullable lllIlIIllIIlIlIlIllIllIIlIllIIlIlllIIlIIlIIIIlIIlIIIlIlIIlIIIlIIllllIIIIIllllllIIllll var1) {
         lllIlIIIllllIllllllIIIIllllllIllIIllllIllIIIlllIllIllIIlIIllIIlIllIIllllIIlIlIIIllIIl.lIIIIlIIIIlIIllIlIlIIlIlIlIIlIIlIllIIllllIlIllIllIIllIIIIllllllIlIlIlIIllIIlIIIlIlllI = var1;
      }

      @Nullable
      public final String f() {
         return lllIlIIIllllIllllllIIIIllllllIllIIllllIllIIIlllIllIllIIlIIllIIlIllIIllllIIlIlIIIllIIl.llIlllIlIlllllllIlllIIlllIlIIIllllIIlIlIIIIIIIIlIIIIIIIIlIIllIIIIIIIIlIllllIlllIlllIl;
      }

      public final void a(@Nullable String var1) {
         lllIlIIIllllIllllllIIIIllllllIllIIllllIllIIIlllIllIllIIlIIllIIlIllIIllllIIlIlIIIllIIl.llIlllIlIlllllllIlllIIlllIlIIIllllIIlIlIIIIIIIIlIIIIIIIIlIIllIIIIIIIIlIllllIlllIlllIl = var1;
      }

      @NotNull
      public final Set<String> g() {
         return lllIlIIIllllIllllllIIIIllllllIllIIllllIllIIIlllIllIllIIlIIllIIlIllIIllllIIlIlIIIllIIl.lIlIIlIIIlIllIIIlIIIIlllllllllIIlllIlIllllIIIIIIlIlIIlIIIIIllIllllIllllIlllIlIlIlllII;
      }

      public final void b(@NotNull Set<String> var1) {
         short var10001 = -26081;
         short var10002 = 25997;
         Intrinsics.checkNotNullParameter(var1, "<set-?>");
         lllIlIIIllllIllllllIIIIllllllIllIIllllIllIIIlllIllIllIIlIIllIIlIllIIllllIIlIlIIIllIIl.lIlIIlIIIlIllIIIlIIIIlllllllllIIlllIlIllllIIIIIIlIlIIlIIIIIllIllllIllllIlllIlIlIlllII = var1;
      }

      @NotNull
      public final lIIlIIIIIIlIIlIIIIlIIIlllIlllIIIllIllIllIlIIlIlIIIIllIIllIIIIlIIllllIIlIllIlIllllIlll h() {
         return lllIlIIIllllIllllllIIIIllllllIllIIllllIllIIIlllIllIllIIlIIllIIlIllIIllllIIlIlIIIllIIl.IIIIIIIIllIllIIIlIllIllllIlIIlIIIIllIIIIIllIIIllIIlllIIlIIIlIIllIIllIIlIlIIIIIIIlllII;
      }

      public final void a(@NotNull lIIlIIIIIIlIIlIIIIlIIIlllIlllIIIllIllIllIlIIlIlIIIIllIIllIIIIlIIllllIIlIllIlIllllIlll var1) {
         short var10001 = -26081;
         short var10002 = 25997;
         Intrinsics.checkNotNullParameter(var1, "<set-?>");
         lllIlIIIllllIllllllIIIIllllllIllIIllllIllIIIlllIllIllIIlIIllIIlIllIIllllIIlIlIIIllIIl.IIIIIIIIllIllIIIlIllIllllIlIIlIIIIllIIIIIllIIIllIIlllIIlIIIlIIllIIllIIlIlIIIIIIIlllII = var1;
      }

      @NotNull
      public final List<ItemStack> i() {
         return lllIlIIIllllIllllllIIIIllllllIllIIllllIllIIIlllIllIllIIlIIllIIlIllIIllllIIlIlIIIllIIl.lIlIlIIllIIIllIIlllllIlIIlIllIlIIlIllIIIlIIlllIlIllllllllllIIIIlIIIlIllIIlIlIlIlIlIIl;
      }

      public final boolean j() {
         return lllIlIIIllllIllllllIIIIllllllIllIIllllIllIIIlllIllIllIIlIIllIIlIllIIllllIIlIlIIIllIIl.IllllIlIIllIlIlIlllIlllIIllIIlIllIIlIIIIllIllIIIIllIIlIlIlIIlIllIIIllIlIllIlIlllIlIll;
      }

      public final void a(boolean var1) {
         lllIlIIIllllIllllllIIIIllllllIllIIllllIllIIIlllIllIllIIlIIllIIlIllIIllllIIlIlIIIllIIl.IllllIlIIllIlIlIlllIlllIIllIIlIllIIlIIIIllIllIIIIllIIlIlIlIIlIllIIIllIlIllIlIlllIlIll = var1;
      }

      public static void b(lllIlIIllIlIIIIIllllIllIlllllIlIIIIIIlIlIllIIlIIlllIllIlllllIIIIIIlIIIIIlIllllIlllIll[] var0) {
         IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl = var0;
      }

      public static lllIlIIllIlIIIIIllllIllIlllllIlIIIIIIlIlIllIIlIIlllIllIlllllIIIIIIlIIIIIlIllllIlllIll[] k() {
         return IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl;
      }

      // $VF: Irreducible bytecode was duplicated to produce valid code
      static {
   pxClinit: {
         String[] var5 = new String[2];
         lllIlIIllIlIIIIIllllIllIlllllIlIIIIIIlIlIllIIlIIlllIllIlllllIIIIIIlIIIIIlIllllIlllIll[] var10000 = new lllIlIIllIlIIIIIllllIllIlllllIlIIIIIIlIlIllIIlIIlllIllIlllllIIIIIIlIIIIIlIllllIlllIll[2];
         int var3 = 0;
         String var2 = "í\u0089\u001ci\u0097ÂY\u00076DgÐøõ´";
         int var4 = "í\u0089\u001ci\u0097ÂY\u00076DgÐøõ´".length();
         b(var10000);
         char var1 = 7;
         int var0 = -1;

         while (true) {
            char[] var10002;
            label38: {
               char[] var10003 = var2.substring(++var0, var0 + var1).toCharArray();
               int var10004 = var10003.length;
               int var6 = 0;
               byte var13 = 114;
               var10002 = var10003;
               int var8 = var10004;
               byte var16;
               char[] var10005;
               int var10006;
               if (var10004 <= 1) {
                  var10005 = var10003;
                  var16 = 114;
                  var10006 = var6;
               } else {
                  var13 = 114;
                  var8 = var10004;
                  if (var10004 <= var6) {
                     break label38;
                  }

                  var10005 = var10003;
                  var16 = 114;
                  var10006 = var6;
               }

               while (true) {
                  var10005[var10006] = (char)(var10005[var10006] ^ var16 ^ switch (var6 % 7) {
                     case 0 -> 113;
                     case 1 -> 34;
                     case 2 -> 109;
                     case 3 -> 73;
                     case 4 -> 97;
                     case 5 -> 63;
                     default -> 13;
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
         int var2 = (var0 ^ -26081) & 65535;
         if (b[var2] == null) {
            char[] var3 = a[var2].toCharArray();

            short var4 = switch (var3[0] & 0xFF) {
               case 0 -> 218;
               case 1 -> 79;
               case 2 -> 123;
               case 3 -> 60;
               case 4 -> 177;
               case 5 -> 184;
               case 6 -> 78;
               case 7 -> 64;
               case 8 -> 80;
               case 9 -> 241;
               case 10 -> 62;
               case 11 -> 130;
               case 12 -> 6;
               case 13 -> 76;
               case 14 -> 150;
               case 15 -> 158;
               case 16 -> 68;
               case 17 -> 31;
               case 18 -> 186;
               case 19 -> 4;
               case 20 -> 164;
               case 21 -> 166;
               case 22 -> 41;
               case 23 -> 199;
               case 24 -> 135;
               case 25 -> 22;
               case 26 -> 202;
               case 27 -> 26;
               case 28 -> 53;
               case 29 -> 242;
               case 30 -> 157;
               case 31 -> 36;
               case 32 -> 95;
               case 33 -> 136;
               case 34 -> 148;
               case 35 -> 55;
               case 36 -> 223;
               case 37 -> 159;
               case 38 -> 221;
               case 39 -> 18;
               case 40 -> 72;
               case 41 -> 1;
               case 42 -> 182;
               case 43 -> 210;
               case 44 -> 200;
               case 45 -> 255;
               case 46 -> 189;
               case 47 -> 227;
               case 48 -> 54;
               case 49 -> 238;
               case 50 -> 67;
               case 51 -> 14;
               case 52 -> 102;
               case 53 -> 212;
               case 54 -> 100;
               case 55 -> 129;
               case 56 -> 188;
               case 57 -> 105;
               case 58 -> 176;
               case 59 -> 243;
               case 60 -> 77;
               case 61 -> 229;
               case 62 -> 153;
               case 63 -> 167;
               case 64 -> 73;
               case 65 -> 12;
               case 66 -> 140;
               case 67 -> 134;
               case 68 -> 20;
               case 69 -> 66;
               case 70 -> 197;
               case 71 -> 240;
               case 72 -> 133;
               case 73 -> 63;
               case 74 -> 254;
               case 75 -> 246;
               case 76 -> 2;
               case 77 -> 233;
               case 78 -> 245;
               case 79 -> 87;
               case 80 -> 93;
               case 81 -> 8;
               case 82 -> 48;
               case 83 -> 117;
               case 84 -> 250;
               case 85 -> 49;
               case 86 -> 81;
               case 87 -> 137;
               case 88 -> 92;
               case 89 -> 174;
               case 90 -> 252;
               case 91 -> 141;
               case 92 -> 201;
               case 93 -> 90;
               case 94 -> 30;
               case 95 -> 57;
               case 96 -> 156;
               case 97 -> 180;
               case 98 -> 121;
               case 99 -> 172;
               case 100 -> 112;
               case 101 -> 213;
               case 102 -> 58;
               case 103 -> 138;
               case 104 -> 91;
               case 105 -> 195;
               case 106 -> 225;
               case 107 -> 219;
               case 108 -> 206;
               case 109 -> 139;
               case 110 -> 165;
               case 111 -> 98;
               case 112 -> 42;
               case 113 -> 181;
               case 114 -> 61;
               case 115 -> 249;
               case 116 -> 205;
               case 117 -> 50;
               case 118 -> 24;
               case 119 -> 170;
               case 120 -> 52;
               case 121 -> 74;
               case 122 -> 106;
               case 123 -> 32;
               case 124 -> 13;
               case 125 -> 97;
               case 126 -> 237;
               case 127 -> 37;
               case 128 -> 45;
               case 129 -> 231;
               case 130 -> 190;
               case 131 -> 236;
               case 132 -> 65;
               case 133 -> 175;
               case 134 -> 251;
               case 135 -> 145;
               case 136 -> 108;
               case 137 -> 230;
               case 138 -> 196;
               case 139 -> 169;
               case 140 -> 152;
               case 141 -> 111;
               case 142 -> 86;
               case 143 -> 226;
               case 144 -> 204;
               case 145 -> 161;
               case 146 -> 120;
               case 147 -> 220;
               case 148 -> 207;
               case 149 -> 143;
               case 150 -> 43;
               case 151 -> 10;
               case 152 -> 15;
               case 153 -> 19;
               case 154 -> 179;
               case 155 -> 119;
               case 156 -> 162;
               case 157 -> 40;
               case 158 -> 208;
               case 159 -> 185;
               case 160 -> 125;
               case 161 -> 7;
               case 162 -> 131;
               case 163 -> 70;
               case 164 -> 39;
               case 165 -> 99;
               case 166 -> 228;
               case 167 -> 28;
               case 168 -> 83;
               case 169 -> 3;
               case 170 -> 69;
               case 171 -> 154;
               case 172 -> 47;
               case 173 -> 21;
               case 174 -> 183;
               case 175 -> 215;
               case 176 -> 118;
               case 177 -> 82;
               case 178 -> 16;
               case 179 -> 89;
               case 180 -> 5;
               case 181 -> 23;
               case 182 -> 232;
               case 183 -> 211;
               case 184 -> 85;
               case 185 -> 198;
               case 186 -> 124;
               case 187 -> 56;
               case 188 -> 94;
               case 189 -> 116;
               case 190 -> 33;
               case 191 -> 29;
               case 192 -> 214;
               case 193 -> 84;
               case 194 -> 244;
               case 195 -> 38;
               case 196 -> 128;
               case 197 -> 146;
               case 198 -> 71;
               case 199 -> 171;
               case 200 -> 203;
               case 201 -> 216;
               case 202 -> 224;
               case 203 -> 103;
               case 204 -> 115;
               case 205 -> 122;
               case 206 -> 178;
               case 207 -> 234;
               case 208 -> 27;
               case 209 -> 194;
               case 210 -> 75;
               case 211 -> 168;
               case 212 -> 35;
               case 213 -> 235;
               case 214 -> 151;
               case 215 -> 192;
               case 216 -> 11;
               case 217 -> 126;
               case 218 -> 44;
               case 219 -> 127;
               case 220 -> 160;
               case 221 -> 217;
               case 222 -> 25;
               case 223 -> 193;
               case 224 -> 59;
               case 225 -> 9;
               case 226 -> 113;
               case 227 -> 104;
               case 228 -> 191;
               case 229 -> 222;
               case 230 -> 110;
               case 231 -> 114;
               case 232 -> 96;
               case 233 -> 239;
               case 234 -> 247;
               case 235 -> 142;
               case 236 -> 132;
               case 237 -> 163;
               case 238 -> 187;
               case 239 -> 109;
               case 240 -> 101;
               case 241 -> 147;
               case 242 -> 51;
               case 243 -> 0;
               case 244 -> 17;
               case 245 -> 34;
               case 246 -> 209;
               case 247 -> 149;
               case 248 -> 107;
               case 249 -> 248;
               case 250 -> 88;
               case 251 -> 173;
               case 252 -> 144;
               case 253 -> 46;
               case 254 -> 253;
               default -> 155;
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

    // --- Phase A S1b: hand-written synthetic accessors/bridges (jar flags 0x1019) ---
    // javac cannot emit ACC_SYNTHETIC/ACC_BRIDGE; acceptance is descriptor-exact (name+descriptor).
    public static final me.octo.client.lllIlIIIllllIllllllIIIIllllllIllIIllllIllIIIlllIllIllIIlIIllIIlIllIIllllIIlIlIIIllIIl be() { return lIllllIIIIIIlIlIIlIIlIlIllIIIlllllIlllIIIIlIlllIIIlIIlIIllllIllllIllIlIIllIlIllIIIlII; }   /* flags 0x1019 -> written as public static final; ACC_SYNTHETIC/ACC_BRIDGE are unreproducible */
    public static final me.octo.client.lIllllIlIlIlIlIIIlIlIllIIlIIIlIIIIIllllIllllIIlIllIlIIllIlIlIIIllllIllIIlIIIlllIIllII bf() { return lIIlIIIIIIIIIIlIlllIlIlIIlllIlIllIIIIIlllIlIlIlllIIIlIlllllllllllllllllllIIIllIIIlIIl; }   /* flags 0x1019 -> written as public static final; ACC_SYNTHETIC/ACC_BRIDGE are unreproducible */
    public static final me.octo.client.lIIIIIIIIlIlIlIlIIIlIlIllIIIlIIllIIllIlIlIIlIIIlIlIIIIIIIIllIllIIllllllIlIIlIIllIIlIl bg() { return IIllIIllIllIIlIlIlIllIlIIlIIlIIlIIIIIlIIIIIllIllIIIIIllllIIIlIIllllIIIIllIIllIllIllll; }   /* flags 0x1019 -> written as public static final; ACC_SYNTHETIC/ACC_BRIDGE are unreproducible */
    public static final java.util.Set bh() { return IIIlIIllIIlIlIlIlllIIIIlIlIIIIlIllllllIIlllIllIlllIlIllIIllllIIIllllIIlIlIllIIIIllIll; }   /* flags 0x1019 -> written as public static final; ACC_SYNTHETIC/ACC_BRIDGE are unreproducible */
    public static final me.octo.client.lllIlIIllIIlIlIlIllIllIIlIllIIlIlllIIlIIlIIIIlIIlIIIlIlIIlIIIlIIllllIIIIIllllllIIllll bi() { return lIIIIlIIIIlIIllIlIlIIlIlIlIIlIIlIllIIllllIlIllIllIIllIIIIllllllIlIlIlIIllIIlIIIlIlllI; }   /* flags 0x1019 -> written as public static final; ACC_SYNTHETIC/ACC_BRIDGE are unreproducible */
    public static final java.lang.String bj() { return llIlllIlIlllllllIlllIIlllIlIIIllllIIlIlIIIIIIIIlIIIIIIIIlIIllIIIIIIIIlIllllIlllIlllIl; }   /* flags 0x1019 -> written as public static final; ACC_SYNTHETIC/ACC_BRIDGE are unreproducible */
    public static final java.util.Set bk() { return lIlIIlIIIlIllIIIlIIIIlllllllllIIlllIlIllllIIIIIIlIlIIlIIIIIllIllllIllllIlllIlIlIlllII; }   /* flags 0x1019 -> written as public static final; ACC_SYNTHETIC/ACC_BRIDGE are unreproducible */
    public static final me.octo.client.lIIlIIIIIIlIIlIIIIlIIIlllIlllIIIllIllIllIlIIlIlIIIIllIIllIIIIlIIllllIIlIllIlIllllIlll bl() { return IIIIIIIIllIllIIIlIllIllllIlIIlIIIIllIIIIIllIIIllIIlllIIlIIIlIIllIIllIIlIlIIIIIIIlllII; }   /* flags 0x1019 -> written as public static final; ACC_SYNTHETIC/ACC_BRIDGE are unreproducible */
    public static final java.util.List bm() { return lIlIlIIllIIIllIIlllllIlIIlIllIlIIlIllIIIlIIlllIlIllllllllllIIIIlIIIlIllIIlIlIlIlIlIIl; }   /* flags 0x1019 -> written as public static final; ACC_SYNTHETIC/ACC_BRIDGE are unreproducible */
    public static final boolean bn() { return IllllIlIIllIlIlIlllIlllIIllIIlIllIIlIIIIllIllIIIIllIIlIlIlIIlIllIIIllIlIllIlIlllIlIll; }   /* flags 0x1019 -> written as public static final; ACC_SYNTHETIC/ACC_BRIDGE are unreproducible */
    public static final void a(java.util.Set p0) { IIIlIIllIIlIlIlIlllIIIIlIlIIIIlIllllllIIlllIllIlllIlIllIIllllIIIllllIIlIlIllIIIIllIll = p0; }   /* same-family gap: jar access 0x1019, absent from the S1b dispatch list */
    public static final void a(me.octo.client.lIIIIIIIIlIlIlIlIIIlIlIllIIIlIIllIIllIlIlIIlIIIlIlIIIIIIIIllIllIIllllllIlIIlIIllIIlIl p0) { IIllIIllIllIIlIlIlIllIlIIlIIlIIlIIIIIlIIIIIllIllIIIIIllllIIIlIIllllIIIIllIIllIllIllll = p0; }   /* same-family gap: jar access 0x1019, absent from the S1b dispatch list */
    public static final void a(me.octo.client.lIIlIIIIIIlIIlIIIIlIIIlllIlllIIIllIllIllIlIIlIlIIIIllIIllIIIIlIIllllIIlIllIlIllllIlll p0) { IIIIIIIIllIllIIIlIllIllllIlIIlIIIIllIIIIIllIIIllIIlllIIlIIIlIIllIIllIIlIlIIIIIIIlllII = p0; }   /* same-family gap: jar access 0x1019, absent from the S1b dispatch list */
    public static final void a(me.octo.client.lIllllIlIlIlIlIIIlIlIllIIlIIIlIIIIIllllIllllIIlIllIlIIllIlIlIIIllllIllIIlIIIlllIIllII p0) { lIIlIIIIIIIIIIlIlllIlIlIIlllIlIllIIIIIlllIlIlIlllIIIlIlllllllllllllllllllIIIllIIIlIIl = p0; }   /* same-family gap: jar access 0x1019, absent from the S1b dispatch list */
    public static final void a(me.octo.client.lllIlIIllIIlIlIlIllIllIIlIllIIlIlllIIlIIlIIIIlIIlIIIlIlIIlIIIlIIllllIIIIIllllllIIllll p0) { lIIIIlIIIIlIIllIlIlIIlIlIlIIlIIlIllIIllllIlIllIllIIllIIIIllllllIlIlIlIIllIIlIIIlIlllI = p0; }   /* same-family gap: jar access 0x1019, absent from the S1b dispatch list */
    public static final void b(java.util.Set p0) { lIlIIlIIIlIllIIIlIIIIlllllllllIIlllIlIllllIIIIIIlIlIIlIIIIIllIllllIllllIlllIlIlIlllII = p0; }   /* same-family gap: jar access 0x1019, absent from the S1b dispatch list */
    public static final void e(java.lang.String p0) { llIlllIlIlllllllIlllIIlllIlIIIllllIIlIlIIIIIIIIlIIIIIIIIlIIllIIIIIIIIlIllllIlllIlllIl = p0; }   /* same-family gap: jar access 0x1019, absent from the S1b dispatch list */
    public static final void h(boolean p0) { IllllIlIIllIlIlIlllIlllIIllIIlIllIIlIIIIllIllIIIIllIIlIlIlIIlIllIIIllIlIllIlIlllIlIll = p0; }   /* same-family gap: jar access 0x1019, absent from the S1b dispatch list */
}
