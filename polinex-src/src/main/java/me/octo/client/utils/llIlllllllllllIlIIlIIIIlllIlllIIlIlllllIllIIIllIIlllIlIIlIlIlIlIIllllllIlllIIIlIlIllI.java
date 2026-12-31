package me.octo.client.utils;

import com.google.gson.Gson;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.UnknownFieldException;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeDecoder;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.BooleanSerializer;
import kotlinx.serialization.internal.DoubleSerializer;
import kotlinx.serialization.internal.GeneratedSerializer;
import kotlinx.serialization.internal.IntSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;
import me.octo.client.events.impl.base.annotations.SubscribeEvent;
import net.minecraft.network.chat.Component;
import net.minecraft.world.inventory.ContainerInput;
import net.minecraft.world.inventory.Slot;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import kotlin.io.CloseableKt;
import java.io.File;
import me.octo.client.utils.player.IlIllIIllIIIlllIlIIlIlIIIIIIlIIlIIlllIIIlIllIllllIlIIlIIlllIIIllIllIllIIlIIIlllllIllI;
import me.octo.client.utils.player.IllIIlIIIIlIIIlIlIlllllIIIIlllllIlIllIllIIllIIlllIllllIIIlIIIllIIlIIIIllIlIlIIIlllIll;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.client.player.LocalPlayer;
import kotlin.Unit;
import me.octo.client.events.impl.llIlIllIllIllIlIllllIIlIlllIIIlllIlIllIllIIlIIIlIIlIIllllllIIlIlIIllIIIlIlIllIIllIllI;

public final class llIlllllllllllIlIIlIIIIlllIlllIIlIlllllIllIIIllIIlllIlIIlIlIlIlIIllllllIlllIIIlIlIllI
   extends lllIlIIllIlIIIIIllllIllIlllllIlIIIIIIlIlIllIIlIIlllIllIlllllIIIIIIlIIIIIlIllllIlllIll {
   public static <T> T a(Object p0, Object p1, Object p2, Object p3, Object p4, Object p5, Object p6, Object p7, Object p8, Object p9, Object p10, Object p11, Object p12, Object p13, Object p14, Object p15, Object p16, Object p17, Object p18, Object p19, Object p20, Object p21, Object p22, Object p23, Object p24, Object p25, Object p26, Object p27, Object p28, Object p29, Object p30, Object p31, Object p32, Object p33, Object p34, Object p35, Object p36, Object p37, Object p38, Object p39, Object p40, Object p41, Object p42, Object p43, Object p44, Object p45, Object p46, Object p47, Object p48) { return null; } // PX-FIX ovld

   @NotNull
   public static llIlllllllllllIlIIlIIIIlllIlllIIlIlllllIllIIIllIIlllIlIIlIlIlIlIIllllllIlllIIIlIlIllI IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI;
   @NotNull
   private static String IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll;
   @NotNull
   private static Gson lIlIIllIIIIIIIIlIllIllIllIIIlIlllIlIlIllIlIIlllIllIIIllllllIlIlIIlIIIllIIIlIIlIIIIlll;
   @NotNull
   private static me.octo.client.utils.player.IlIllIIllIIIlllIlIIlIlIIIIIIlIIlIIlllIIIlIllIllllIlIIlIIlllIIIllIllIllIIlIIIlllllIllI.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll IlIIlllIllIIlIlllIlIIlIIlIIIlllIIIllIlIllllllIlllIIIIIIlIlIIIIllIIlllIIlIlIIIIlllllII;
   @NotNull
   private static llIlllllllllllIlIIlIIIIlllIlllIIlIlllllIllIIIllIIlllIlIIlIlIlIlIIllllllIlllIIIlIlIllI.IIlllIlIIIlllllllIIlllllIIIlIIllIIlllIlllllIIlIllllIIlllIIllllIIlIlIllllIllIlllllIlll llIllIllIllllllIllIlIIIlIllIIlIlIllIllIllIIIllIIlIlIIIllllllllIllIlllllIlIIlIlIlllllI;
   @NotNull
   private static llIlllllllllllIlIIlIIIIlllIlllIIlIlllllIllIIIllIIlllIlIIlIlIlIlIIllllllIlllIIIlIlIllI.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll lIIIIIIlllIlllllIlllIllIIIlIlllIllIlIllIIIlllIlIllIlIllllllIIlIIlIlllIIIlIIIlIIlIlIIl;
   @NotNull
   private static lIIllIIIlllIIIlIIIIllllllIIlllIIllllIIIllllllllIIlIIIlllIllllIlllIllIIIIIIllIIIlllIlI lllIlIIIIIllIIIIlllIlllIIIlllIllllIIIlIIlIlIIlllIIIIIlIllIlIlIlllIlIIlllIIlIlIIlllIlI;
   @NotNull
   private static List<Integer> lIIlIlIlIllIlIIIlllIllllIllIIlllllIlIlIIlIIlIIlIIlllIlllIIllIIlllIIIIIlIIIIIlIlllllIl;
   private static String[] c;
   private static String[] d;

   private llIlllllllllllIlIIlIIIIlllIlllIIlIlllllIllIIIllIIlllIlIIlIlIlIlIIllllllIlllIIIlIlIllI() {
   }

   @NotNull
   public final String g() {
      return IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll;
   }

   @SubscribeEvent
   public final void a(@NotNull me.octo.client.events.impl.llIlIIIIlIlllIIllllIIllIllIIIlIIIIIIIlIIIllIIllIllllllllllIllIIIllIlIlIlIlIIlIIIllIII param1) {
      int[] guard = IIlIIIIlIIIIlllllIlIIlIIllIIlIIllllIlllIlIIlIIlIllIIIIlIlIllIlIIlIlIlIIlIIIIlllIIlIIl.c();
      Intrinsics.checkNotNullParameter(param1, "event");
      boolean ready = IllIIlIIIIlIIIlIlIlllllIIIIlllllIlIllIllIIllIIlllIllllIIIlIIIllIIlIIIIllIlIlIIIlllIll.m();
      if (guard != null && (!ready || llIllIllIllllllIllIlIIIlIllIIlIlIllIllIllIIIllIIlIlIIIllllllllIllIlllllIlIIlIlIlllllI.ordinal() != 0)) {
         return;
      }
      if (guard == null ? !ready : IllIIlIIIIlIIIlIlIlllllIIIIlllllIlIllIllIIllIIlllIllllIIIlIIIllIIlIIIIllIlIlIIIlllIll.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.K() != IlIIlllIllIIlIlllIlIIlIIlIIIlllIIIllIlIllllllIlllIIIIIIlIlIIIIllIIlllIIlIlIIIIlllllII.b()) {
         IllIIlIIIIlIIIlIlIlllllIIIIlllllIlIllIllIIllIIlllIllllIIIlIIIllIIlIIIIllIlIlIIIlllIll.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.b(IlIIlllIllIIlIlllIlIIlIIlIIIlllIIIllIlIllllllIlllIIIIIIlIlIIIIllIIlllIIlIlIIIIlllllII.b());
         lllIlIIIIIllIIIIlllIlllIIIlllIllllIIIlIIlIlIIlllIIIIIlIllIlIlIlllIlIIlllIIlIlIIlllIlI.f();
         if (guard != null) {
            return;
         }
      }
      if (guard != null) {
         if (!lllIlIIIIIllIIIIlllIlllIIIlllIllllIIIlIIlIlIIlllIIIIIlIllIlIlIlllIlIIlllIIlIlIIlllIlI.a((Number)Integer.valueOf(500))) {
            return;
         }
         me.octo.client.utils.player.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.a((Object)"/stats");
      }
      lllIlIIIIIllIIIIlllIlllIIIlllIllllIIIlIIlIlIIlllIIIIIlIllIlIlIlllIlIIlllIIlIlIIlllIlI.f();
      llIllIllIllllllIllIlIIIlIllIIlIlIllIllIllIIIllIIlIlIIIllllllllIllIlllllIlIIlIlIlllllI = IIlllIlIIIlllllllIIlllllIIIlIIllIIlllIlllllIIlIllllIIlllIIllllIIlIlIllllIllIlllllIlll.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl;
   }

   @SubscribeEvent
   public final void a(@NotNull me.octo.client.events.impl.llIlIllIllIllIlIllllIIlIlllIIIlllIlIllIllIIlIIIlIIlIIllllllIIlIlIIllIIIlIlIllIIllIllI param1) {
      int[] guard = IIlIIIIlIIIIlllllIlIIlIIllIIlIIllllIlllIlIIlIIlIllIIIIlIlIllIlIIlIlIlIIlIIIIlllIIlIIl.c();
      Intrinsics.checkNotNullParameter(param1, "event");
      if (!IllIIlIIIIlIIIlIlIlllllIIIIlllllIlIllIllIIllIIlllIllllIIIlIIIllIIlIIIIllIlIlIIIlllIll.m() || guard != null && !lllIlIIIIIllIIIIlllIlllIIIlllIllllIIIlIIlIlIIlllIIIIIlIllIlIlIlllIlIIlllIIlIlIIlllIlI.a((Number)Integer.valueOf(250))) {
         return;
      }
      String title = param1.k();
      if (guard == null || title == null) {
         return;
      }
      title = IIllIIIlIllllIlIlIIIlIIIlIIIlIIllIIllIIlIllIIIIlIlIIllIIllIIllllIlIIllIIIIIIllIllIlll.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.a(title);
      if (title == null) {
         return;
      }
      List<Slot> slots = param1.m();
      if (slots == null) {
         return;
      }

      switch (llIllIllIllllllIllIlIIIlIllIIlIlIllIllIllIIIllIIlIlIIIllllllllIllIlllllIlIIlIlIlllllI.ordinal()) {
         case 2: {
            if (!Intrinsics.areEqual(title, "Stats & Equipment")) {
               return;
            }
            ItemStack mining = slots.get(15).getItem();
            if (mining == null) {
               return;
            }
            String heading = mining.getHoverName().getString();
            Intrinsics.checkNotNullExpressionValue(heading, "getString(...)");
            IIllIIIlIllllIlIlIIIlIIIlIIIlIIllIIllIIlIllIIIIlIlIIllIIllIIllllIlIIllIIIIIIllIllIlll.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.a(heading);
            kotlin.text.Regex speed = new kotlin.text.Regex("\\d{1,3}(,\\d{3})*|\\d+");
            List<Component> lines = IlIllIIllIIIlllIlIIlIlIIIIIIlIIlIIlllIIIlIllIllllIlIIlIIlllIIIllIllIllIIlIIIlllllIllI.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.d(mining);
            List<String> cleaned = new ArrayList<>(CollectionsKt.collectionSizeOrDefault(lines, 10));
            for (Component line : lines) {
               String raw = line.getString();
               Intrinsics.checkNotNullExpressionValue(raw, "getString(...)");
               cleaned.add(IIllIIIlIllllIlIlIIIlIIIlIIIlIIllIIllIIlIllIIIIlIlIIllIIllIIllllIlIIllIIIIIIllIllIlll.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.a(raw));
            }
            for (String line : cleaned) {
               if (StringsKt.contains(line, "Mining Speed", false)) {
                  kotlin.text.MatchResult match = speed.find(line, 0);
                  String value = match == null ? null : match.getValue();
                  if (value != null) {
                     lIIIIIIlllIlllllIlllIllIIIlIlllIllIlIllIIIlllIlIllIlIllllllIIlIIlIlllIIIlIIIlIIlIlIIl.a((double)Integer.parseInt(StringsKt.replace(value, ",", "", false)) - lIIllIlIIllIIIlIIlIIlIIllIIllIIIllIIIlIlIIlIlIlIlIlIllIllIlIIlIIIllIlIIIlIIlIIlIIIlII.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.A());
                  }
               }
            }

            ItemStack misc = slots.get(25).getItem();
            if (misc == null) {
               return;
            }
            heading = misc.getHoverName().getString();
            Intrinsics.checkNotNullExpressionValue(heading, "getString(...)");
            IIllIIIlIllllIlIlIIIlIIIlIIIlIIllIIllIIlIllIIIIlIlIIllIIllIIllllIlIIllIIIIIIllIllIlll.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.a(heading);
            kotlin.text.Regex resistance = new kotlin.text.Regex("\\b\\d{1,3}(?:\\.\\d)?\\b");
            lines = IlIllIIllIIIlllIlIIlIlIIIIIIlIIlIIlllIIIlIllIllllIlIIlIIlllIIIllIllIllIIlIIIlllllIllI.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.d(misc);
            cleaned = new ArrayList<>(CollectionsKt.collectionSizeOrDefault(lines, 10));
            for (Component line : lines) {
               String raw = line.getString();
               Intrinsics.checkNotNullExpressionValue(raw, "getString(...)");
               cleaned.add(IIllIIIlIllllIlIlIIIlIIIlIIIlIIllIIllIIlIllIIIIlIlIIllIIllIIllllIlIIllIIIIIIllIllIlll.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.a(raw));
            }
            for (String line : cleaned) {
               if (StringsKt.contains(line, "Cold Resistance", false)) {
                  kotlin.text.MatchResult match = resistance.find(line, 0);
                  String value = match == null ? null : match.getValue();
                  Double parsed = value == null ? null : StringsKt.toDoubleOrNull(value);
                  if (parsed != null) {
                     lIIIIIIlllIlllllIlllIllIIIlIlllIllIlIllIIIlllIlIllIlIllllllIIlIIlIlllIIIlIIIlIIlIlIIl.e(parsed.doubleValue());
                  }
               }
            }
            me.octo.client.utils.player.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.a((Object)"/hotm");
            lllIlIIIIIllIIIIlllIlllIIIlllIllllIIIlIIlIlIIlllIIIIIlIllIlIlIlllIlIIlllIIlIlIIlllIlI.f();
            llIllIllIllllllIllIlIIIlIllIIlIlIllIllIllIIIllIIlIlIIIllllllllIllIlllllIlIIlIlIlllllI = IIlllIlIIIlllllllIIlllllIIIlIIllIIlllIlllllIIlIllllIIlllIIllllIIlIlIllllIllIlllllIlll.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII;
            return;
         }
         case 1: {
            ItemStack item = slots.get(4).getItem();
            if (item == null) {
               return;
            }
            if (!item.is(Items.BEDROCK)) {
               me.octo.client.utils.player.IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.a(53, 1, ContainerInput.PICKUP);
            }
            lllIlIIIIIllIIIIlllIlllIIIlllIllllIIIlIIlIlIIlllIIIIIlIllIlIlIlllIlIIlllIIlIlIIlllIlI.f();
            llIllIllIllllllIllIlIIIlIllIIlIlIllIllIllIIIllIIlIlIIIllllllllIllIlllllIlIIlIlIlllllI = IIlllIlIIIlllllllIIlllllIIIlIIllIIlllIlllllIIlIllllIIlllIIllllIIlIlIllllIllIlllllIlll.lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI;
            return;
         }
         case 3: {
            if (!Intrinsics.areEqual(title, "Heart of the Mountain")) {
               return;
            }
            for (Number index : lIIlIlIlIllIlIIIlllIllllIllIIlllllIlIlIIlIIlIIlIIlllIlllIIllIIlllIIIIIlIIIIIlIlllllIl) {
               ItemStack tier = slots.get(index.intValue()).getItem();
               if (tier == null) {
                  return;
               }
               if (Intrinsics.areEqual(tier.getItem(), Items.GREEN_STAINED_GLASS_PANE)) {
                  String raw = tier.getHoverName().getString();
                  Intrinsics.checkNotNullExpressionValue(raw, "getString(...)");
                  int value = Integer.parseInt(StringsKt.replace(IIllIIIlIllllIlIlIIIlIIIlIIIlIIllIIllIIlIllIIIIlIlIIllIIllIIllllIlIIllIIIIIIllIllIlll.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.a(raw), "Tier ", "", false));
                  lIIIIIIlllIlllllIlllIllIIIlIlllIllIlIllIIIlllIlIllIlIllllllIIlIIlIlllIIIlIIIlIIlIlIIl.a(value);
               }
            }
            ItemStack status = slots.get(4).getItem();
            if (status == null) {
               return;
            }
            lIIIIIIlllIlllllIlllIllIIIlIlllIllIlIllIIIlllIlIllIlIllllllIIlIIlIlllIIIlIIIlIIlIlIIl.a(!status.is(Items.BEDROCK));
            this.a(29, slots, lIIllIlIIllIIIlIIlIIlIIllIIllIIIllIIIlIlIIlIlIlIlIlIllIllIlIIlIIIllIlIIIlIIlIIlIIIlII.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl);
            ItemStack selected = slots.get(33).getItem();
            if (selected == null) {
               return;
            }
            if (selected.is(Items.EMERALD_BLOCK) && selected.hasFoil()) {
               lIIIIIIlllIlllllIlllIllIIIlIlllIllIlIllIIIlllIlIllIlIllllllIIlIIlIlllIIIlIIIlIIlIlIIl.a(lIIllIlIIllIIIlIIlIIlIIllIIllIIIllIIIlIlIIlIlIlIlIlIllIllIlIIlIIIllIlIIIlIIlIIlIIIlII.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI);
            }
            {
               ItemStack perk = slots.get(22).getItem();
               if (perk == null) {
                  return;
               }
               String raw = perk.getHoverName().getString();
               Intrinsics.checkNotNullExpressionValue(raw, "getString(...)");
               if (!Intrinsics.areEqual(IIllIIIlIllllIlIlIIIlIIIlIIIlIIllIIllIIlIllIIIIlIlIIllIIllIIllllIlIIllIIIIIIllIllIlll.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.a(raw), "Efficient Miner")) {
                  return;
               }
               llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll values = lIIIIIIlllIlllllIlllIllIIIlIlllIllIlIllIIIlllIlIllIlIllllllIIlIIlIlllIIIlIIIlIIlIlIIl;
               if (perk.is(Items.COAL_ORE)) {
                  values.c(0);
               } else {
                  llIlllllllllllIlIIlIIIIlllIlllIIlIlllllIllIIIllIIlllIlIIlIlIlIlIIllllllIlllIIIlIlIllI reader = IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI;
                  List<Component> lines = IlIllIIllIIIlllIlIIlIlIIIIIIlIIlIIlllIIIlIllIllllIlIIlIIlllIIIllIllIllIIlIIIlllllIllI.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.d(perk);
                  List<String> lore = new ArrayList<>(CollectionsKt.collectionSizeOrDefault(lines, 10));
                  for (Component line : lines) {
                     lore.add(line.getString());
                  }
                  values.c(reader.e(lore));
               }
            }
            {
               ItemStack perk = slots.get(12).getItem();
               if (perk == null) {
                  return;
               }
               String raw = perk.getHoverName().getString();
               Intrinsics.checkNotNullExpressionValue(raw, "getString(...)");
               if (!Intrinsics.areEqual(IIllIIIlIllllIlIlIIIlIIIlIIIlIIllIIllIIlIllIIIIlIlIIllIIllIIllllIlIIllIIIIIIllIllIlll.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.a(raw), "Professional")) {
                  return;
               }
               llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll values = lIIIIIIlllIlllllIlllIllIIIlIlllIllIlIllIIIlllIlIllIlIllllllIIlIIlIlllIIIlIIIlIIlIlIIl;
               if (perk.is(Items.COAL_ORE)) {
                  values.b(0.0);
               } else {
                  llIlllllllllllIlIIlIIIIlllIlllIIlIlllllIllIIIllIIlllIlIIlIlIlIlIIllllllIlllIIIlIlIllI reader = IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI;
                  List<Component> lines = IlIllIIllIIIlllIlIIlIlIIIIIIlIIlIIlllIIIlIllIllllIlIIlIIlllIIIllIllIllIIlIIIlllllIllI.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.d(perk);
                  List<String> lore = new ArrayList<>(CollectionsKt.collectionSizeOrDefault(lines, 10));
                  for (Component line : lines) {
                     lore.add(line.getString());
                  }
                  values.b(reader.d(lore));
               }
            }
            me.octo.client.utils.player.IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.a(8, 1, ContainerInput.PICKUP);
            lllIlIIIIIllIIIIlllIlllIIIlllIllllIIIlIIlIlIIlllIIIIIlIllIlIlIlllIlIIlllIIlIlIIlllIlI.f();
            llIllIllIllllllIllIlIIIlIllIIlIlIllIllIllIIIllIIlIlIIIllllllllIllIlllllIlIIlIlIlllllI = IIlllIlIIIlllllllIIlllllIIIlIIllIIlllIlllllIIlIllllIIlllIIllllIIlIlIllllIllIlllllIlll.IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII;
            return;
         }
         case 4: {
            if (!Intrinsics.areEqual(title, "Heart of the Mountain")) {
               return;
            }
            ItemStack item = slots.get(0).getItem();
            Component heading = item == null ? null : item.getHoverName();
            String name = heading == null ? null : heading.getString();
            if (!Intrinsics.areEqual(name == null ? null : IIllIIIlIllllIlIlIIIlIIIlIIIlIIllIIllIIlIllIIIIlIlIIllIIllIIllllIlIIllIIIIIIllIllIlll.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.a(name), "Tier 10")) {
               return;
            }
            for (Number index : lIIlIlIlIllIlIIIlllIllllIllIIlllllIlIlIIlIIlIIlIIlllIlllIIllIIlllIIIIIlIIIIIlIlllllIl) {
               ItemStack tier = slots.get(index.intValue()).getItem();
               if (tier == null) {
                  return;
               }
               if (Intrinsics.areEqual(tier.getItem(), Items.GREEN_STAINED_GLASS_PANE)) {
                  String raw = tier.getHoverName().getString();
                  Intrinsics.checkNotNullExpressionValue(raw, "getString(...)");
                  int value = Integer.parseInt(StringsKt.replace(IIllIIIlIllllIlIlIIIlIIIlIIIlIIllIIllIIlIllIIIIlIlIIllIIllIIllllIlIIllIIIIIIllIllIlll.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.a(raw), "Tier ", "", false));
                  lIIIIIIlllIlllllIlllIllIIIlIlllIllIlIllIIIlllIlIllIlIllllllIIlIIlIlllIIIlIIIlIIlIlIIl.a(value);
               }
            }
            this.a(1, slots, lIIllIlIIllIIIlIIlIIlIIllIIllIIIllIIIlIlIIlIlIlIlIlIllIllIlIIlIIIllIlIIIlIIlIIlIIIlII.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll);
            this.a(7, slots, lIIllIlIIllIIIlIIlIIlIIllIIllIIIllIIIlIlIIlIlIlIlIlIllIllIlIIlIIIllIlIIIlIIlIIlIIIlII.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.lIlIIllIIIIIIIIlIllIllIllIIIlIlllIlIlIllIlIIlllIllIIIllllllIlIlIIlIIIllIIIlIIlIIIIlll);
            this.a(37, slots, lIIllIlIIllIIIlIIlIIlIIllIIllIIIllIIIlIlIIlIlIlIlIlIllIllIlIIlIIIllIlIIIlIIlIIlIIIlII.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII);
            this.a(43, slots, lIIllIlIIllIIIlIIlIIlIIllIIllIIIllIIIlIlIIlIlIlIlIlIllIllIlIIlIIIllIlIIIlIIlIIlIIIlII.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI);
            {
               ItemStack perk = slots.get(42).getItem();
               if (perk == null) {
                  return;
               }
               String raw = perk.getHoverName().getString();
               Intrinsics.checkNotNullExpressionValue(raw, "getString(...)");
               if (!Intrinsics.areEqual(IIllIIIlIllllIlIlIIIlIIIlIIIlIIllIIllIIlIllIIIIlIlIIllIIllIIllllIlIIllIIIIIIllIllIlll.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.a(raw), "Great Explorer")) {
                  return;
               }
               llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll values = lIIIIIIlllIlllllIlllIllIIIlIlllIllIlIllIIIlllIlIllIlIllllllIIlIIlIlllIIIlIIIlIIlIlIIl;
               if (perk.is(Items.COAL_ORE)) {
                  values.b(0);
               } else {
                  llIlllllllllllIlIIlIIIIlllIlllIIlIlllllIllIIIllIIlllIlIIlIlIlIlIIllllllIlllIIIlIlIllI reader = IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI;
                  List<Component> lines = IlIllIIllIIIlllIlIIlIlIIIIIIlIIlIIlllIIIlIllIllllIlIIlIIlllIIIllIllIllIIlIIIlllllIllI.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.d(perk);
                  List<String> lore = new ArrayList<>(CollectionsKt.collectionSizeOrDefault(lines, 10));
                  for (Component line : lines) {
                     lore.add(line.getString());
                  }
                  values.b(reader.c(lore));
               }
            }
            {
               ItemStack perk = slots.get(21).getItem();
               if (perk == null) {
                  return;
               }
               String raw = perk.getHoverName().getString();
               Intrinsics.checkNotNullExpressionValue(raw, "getString(...)");
               if (!Intrinsics.areEqual(IIllIIIlIllllIlIlIIIlIIIlIIIlIIllIIllIIlIllIIIIlIlIIllIIllIIllllIlIIllIIIIIIllIllIlll.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.a(raw), "Strong Arm")) {
                  return;
               }
               llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll values = lIIIIIIlllIlllllIlllIllIIIlIlllIllIlIllIIIlllIlIllIlIllllllIIlIIlIlllIIIlIIIlIIlIlIIl;
               if (perk.is(Items.COAL_ORE)) {
                  values.c(0.0);
               } else {
                  llIlllllllllllIlIIlIIIIlllIlllIIlIlllllIllIIIllIIlllIlIIlIlIlIlIIllllllIlllIIIlIlIllI reader = IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI;
                  List<Component> lines = IlIllIIllIIIlllIlIIlIlIIIIIIlIIlIIlllIIIlIllIllllIlIIlIIlllIIIllIllIllIIlIIIlllllIllI.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.d(perk);
                  List<String> lore = new ArrayList<>(CollectionsKt.collectionSizeOrDefault(lines, 10));
                  for (Component line : lines) {
                     lore.add(line.getString());
                  }
                  values.c(reader.b(lore));
               }
            }
            {
               ItemStack perk = slots.get(15).getItem();
               if (perk == null) {
                  return;
               }
               String raw = perk.getHoverName().getString();
               Intrinsics.checkNotNullExpressionValue(raw, "getString(...)");
               if (!Intrinsics.areEqual(IIllIIIlIllllIlIlIIIlIIIlIIIlIIllIIllIIlIllIIIIlIlIIllIIllIIllllIlIIllIIIIIIllIllIlll.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.a(raw), "Eager Adventurer")) {
                  return;
               }
               llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll values = lIIIIIIlllIlllllIlllIllIIIlIlllIllIlIllIIIlllIlIllIlIllllllIIlIIlIlllIIIlIIIlIIlIlIIl;
               if (perk.is(Items.COAL_ORE)) {
                  values.d(0.0);
               } else {
                  llIlllllllllllIlIIlIIIIlllIlllIIlIlllllIllIIIllIIlllIlIIlIlIlIlIIllllllIlllIIIlIlIllI reader = IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI;
                  List<Component> lines = IlIllIIllIIIlllIlIIlIlIIIIIIlIIlIIlllIIIlIllIllllIlIIlIIlllIIIllIllIllIIlIIIlllllIllI.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.d(perk);
                  List<String> lore = new ArrayList<>(CollectionsKt.collectionSizeOrDefault(lines, 10));
                  for (Component line : lines) {
                     lore.add(line.getString());
                  }
                  values.d(reader.a(lore));
               }
            }
            LocalPlayer player = this.a().player;
            if (player != null) {
               player.closeContainer();
            }
            this.h();
            this.j();
         }
      }
   }

   private final double a(List<String> var1) {
      int[] guard = IIlIIIIlIIIIlllllIlIIlIIllIIlIIllllIlllIlIIlIIlIllIIIIlIlIllIlIIlIlIlIIlIIIIlllIIlIIl.c();
      for (String line : var1) {
         String text = IIllIIIlIllllIlIlIIIlIIIlIIIlIIllIIllIIlIllIIIIlIlIIllIIllIIllllIlIIllIIIIIIllIllIlll.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.a(line);
         if (guard != null && !StringsKt.startsWith(text, "Grants ", false)) {
            continue;
         }
         String prefix = guard == null ? text : "Grants ";
         String tail = text.substring(prefix.length());
         Intrinsics.checkNotNullExpressionValue(tail, "substring(...)");
         StringBuilder digits = new StringBuilder();
         for (int i = 0; i < tail.length(); i++) {
            char ch = tail.charAt(i);
            if (Character.isDigit(ch)) {
               digits.append(ch);
            }
         }
         String amount = digits.toString();
         if (!amount.isEmpty()) {
            try {
               return Double.parseDouble(amount);
            } catch (NumberFormatException invalid) {
               return 0.0;
            }
         }
      }
      return 0.0;
   }

   private final double b(List<String> param1) {
      int[] guard = IIlIIIIlIIIIlllllIlIIlIIllIIlIIllllIlllIlIIlIIlIllIIIIlIlIllIlIIlIlIlIIlIIIIlllIIlIIl.c();
      kotlin.text.Regex digits = new kotlin.text.Regex("\\d+");
      for (String line : param1) {
         Object value = line;
         while (true) {
            String text = IIllIIIlIllllIlIlIIIlIIIlIIIlIIllIIllIIlIllIIIIlIlIIllIIllIIllllIlIIllIIIIIIllIllIlll.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.a((String)value);
            if (!StringsKt.contains(text, "Gain ", false)) {
               break;
            }
            kotlin.text.MatchResult match = digits.find(text, 0);
            if (guard == null) {
               value = match;
               continue;
            }
            String token = match == null ? null : match.getValue();
            Double parsed = token == null ? null : StringsKt.toDoubleOrNull(token);
            return parsed == null ? 0.0 : parsed.doubleValue();
         }
      }
      return 0.0;
   }

   public final int c(@NotNull List<String> param1) {
      int[] guard = IIlIIIIlIIIIlllllIlIIlIIllIIlIIllllIlllIlIIlIIlIllIIIIlIlIllIlIIlIlIlIIlIIIIlllIIlIIl.c();
      Intrinsics.checkNotNullParameter(param1, "lore");
      kotlin.text.Regex digits = new kotlin.text.Regex("\\d+");
      for (String line : param1) {
         Object value = line;
         while (true) {
            String text = IIllIIIlIllllIlIlIIIlIIIlIIIlIIllIIllIIlIllIIIIlIlIIllIIllIIllllIlIIllIIIIIIllIllIlll.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.a((String)value);
            if (!StringsKt.contains(text, "Level", false)) {
               break;
            }
            kotlin.text.MatchResult match = digits.find(text, 0);
            if (guard == null) {
               value = match;
               continue;
            }
            String token = match == null ? null : match.getValue();
            Integer parsed = token == null ? null : StringsKt.toIntOrNull(token);
            return parsed == null ? 0 : parsed.intValue();
         }
      }
      return 0;
   }

   private final double d(List<String> param1) {
      int[] guard = IIlIIIIlIIIIlllllIlIIlIIllIIlIIllllIlllIlIIlIIlIllIIIIlIlIllIlIIlIlIlIIlIIIIlllIIlIIl.c();
      kotlin.text.Regex digits = new kotlin.text.Regex("\\d+");
      for (String line : param1) {
         Object value = line;
         while (true) {
            String text = IIllIIIlIllllIlIlIIIlIIIlIIIlIIllIIllIIlIllIIIIlIlIIllIIllIIllllIlIIllIIIIIIllIllIlll.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.a((String)value);
            if (!StringsKt.contains(text, "Gain ", false)) {
               break;
            }
            kotlin.text.MatchResult match = digits.find(text, 0);
            if (guard == null) {
               value = match;
               continue;
            }
            String token = match == null ? null : match.getValue();
            Double parsed = token == null ? null : StringsKt.toDoubleOrNull(token);
            return parsed == null ? 0.0 : parsed.doubleValue();
         }
      }
      return 0.0;
   }

   private final int e(List<String> var1) {
      int[] guard = IIlIIIIlIIIIlllllIlIIlIIllIIlIIllllIlllIlIIlIIlIllIIIIlIlIllIlIIlIlIlIIlIIIIlllIIlIIl.c();
      for (String line : var1) {
         String text = IIllIIIlIllllIlIlIIIlIIIlIIIlIIllIIllIIlIllIIIIlIlIIllIIllIIllllIlIIllIIIIIIllIllIlll.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.a(line);
         if (guard != null && !StringsKt.startsWith(text, "Grants ", false)) {
            continue;
         }
         String prefix = guard == null ? text : "Grants ";
         String tail = text.substring(prefix.length());
         Intrinsics.checkNotNullExpressionValue(tail, "substring(...)");
         StringBuilder digits = new StringBuilder();
         for (int i = 0; i < tail.length(); i++) {
            char ch = tail.charAt(i);
            if (Character.isDigit(ch)) {
               digits.append(ch);
            }
         }
         String amount = digits.toString();
         if (!amount.isEmpty()) {
            try {
               return Integer.parseInt(amount);
            } catch (NumberFormatException invalid) {
               return 0;
            }
         }
      }
      return 0;
   }

   private final void a(
      int param1,
      List<? extends Slot> param2,
      lIIllIlIIllIIIlIIlIIlIIllIIllIIIllIIIlIlIIlIlIlIlIlIllIllIlIIlIIIllIlIIIlIIlIIlIIIlII.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI param3
   ) {
      if (IIlIIIIlIIIIlllllIlIIlIIllIIlIIllllIlllIlIIlIIlIllIIIIlIlIllIlIIlIlIlIIlIIIIlllIIlIIl.c() != null) {
         ItemStack item = param2.get(param1).getItem();
         if (item != null && item.is(Items.EMERALD_BLOCK) && item.hasFoil()) {
            lIIIIIIlllIlllllIlllIllIIIlIlllIllIlIllIIIlllIlIllIlIllllllIIlIIlIlllIIIlIIIlIIlIlIIl.a(param3);
         }
      }
   }

   @SuppressWarnings("unchecked")
   private final <E extends Throwable> void h() throws E {
      int[] guard = IIlIIIIlIIIIlllllIlIIlIIllIIlIIllllIlllIlIIlIIlIllIIIIlIlIllIlIIlIlIlIIlIIIIlllIIlIIl.c();
      IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI snapshot = new IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI(
         lIIIIIIlllIlllllIlllIllIIIlIlllIllIlIllIIIlllIlIllIlIllllllIIlIIlIlllIIIlIIIlIIlIlIIl.a(), lIIIIIIlllIlllllIlllIllIIIlIlllIllIlIllIIIlllIlIllIlIllllllIIlIIlIlllIIIlIIIlIIlIlIIl.b(), lIIIIIIlllIlllllIlllIllIIIlIlllIllIlIllIIIlllIlIllIlIllllllIIlIIlIlllIIIlIIIlIIlIlIIl.c(), lIIIIIIlllIlllllIlllIllIIIlIlllIllIlIllIIIlllIlIllIlIllllllIIlIIlIlllIIIlIIIlIIlIlIIl.d(), lIIIIIIlllIlllllIlllIllIIIlIlllIllIlIllIIIlllIlIllIlIllllllIIlIIlIlllIIIlIIIlIIlIlIIl.e(), lIIIIIIlllIlllllIlllIllIIIlIlllIllIlIllIIIlllIlIllIlIllllllIIlIIlIlllIIIlIIIlIIlIlIIl.f().a(),
         lIIIIIIlllIlllllIlllIllIIIlIlllIllIlIllIIIlllIlIllIlIllllllIIlIIlIlllIIIlIIIlIIlIlIIl.g(), lIIIIIIlllIlllllIlllIllIIIlIlllIllIlIllIIIlllIlIllIlIllllllIIlIIlIlllIIIlIIIlIIlIlIIl.h(), lIIIIIIlllIlllllIlllIllIIIlIlllIllIlIllIIIlllIlIllIlIllllllIIlIIlIlllIIIlIIIlIIlIlIIl.i(), lIIIIIIlllIlllllIlllIllIIIlIlllIllIlIllIIIlllIlIllIlIllllllIIlIIlIlllIIIlIIIlIIlIlIIl.j(), lIIIIIIlllIlllllIlllIllIIIlIlllIllIlIllIIIlllIlIllIlIllllllIIlIIlIlllIIIlIIIlIIlIlIIl.k()
      );
      File directory = new File(IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll);
      File target = directory;
      if (guard != null) {
         if (!directory.exists()) {
            directory.mkdir();
         }
         target = new File(directory, snapshot.a() + ".json");
      }

      java.io.FileWriter writer;
      try {
         writer = new java.io.FileWriter(target);
      } catch (java.io.IOException failure) {
         throw (E)failure;
      }
      Throwable pending = null;
      try {
         lIlIIllIIIIIIIIlIllIllIllIIIlIlllIlIlIllIlIIlllIllIIIllllllIlIlIIlIIIllIIIlIIlIIIIlll.toJson(snapshot, (Appendable)writer);
      } catch (Throwable failure) {
         pending = failure;
         throw failure;
      } finally {
         CloseableKt.closeFinally(writer, pending);
      }

      String abilityColor = lIIIIIIlllIlllllIlllIllIIIlIlllIllIlIllIIIlllIlIllIlIllllllIIlIIlIlllIIIlIIIlIIlIlIIl.f() == lIIllIlIIllIIIlIIlIIlIIllIIllIIIllIIIlIlIIlIlIlIlIlIllIllIlIIlIIIllIlIIIlIIlIIlIIIlII.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.IlIIlllIllIIlIlllIlIIlIIlIIIlllIIIllIlIllllllIlllIIIIIIlIlIIIIllIIlllIIlIlIIIIlllllII ? "f" : "e";
      String unlockedColor = lIIIIIIlllIlllllIlllIllIIIlIlllIllIlIllIIIlllIlIllIlIllllllIIlIIlIlllIIIlIIIlIIlIlIIl.h() ? "a" : "c";
      me.octo.client.utils.player.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.c("  Your Mining Data");
      me.octo.client.utils.player.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.c("- Mining Speed: §e" + lIIIIIIlllIlllllIlllIllIIIlIlllIllIlIllIIIlllIlIllIlIllllllIIlIIlIlllIIIlIIIlIIlIlIIl.b());
      me.octo.client.utils.player.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.c("- Professional: §e" + lIIIIIIlllIlllllIlllIllIIIlIlllIllIlIllIIIlllIlIllIlIllllllIIlIIlIlllIIIlIIIlIIlIlIIl.c());
      me.octo.client.utils.player.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.c("- Strong Arm: §e" + lIIIIIIlllIlllllIlllIllIIIlIlllIllIlIllIIIlllIlIllIlIllllllIIlIIlIlllIIIlIIIlIIlIlIIl.d());
      me.octo.client.utils.player.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.c("- Eager Adventurer: §e" + lIIIIIIlllIlllllIlllIllIIIlIlllIllIlIllIIIlllIlIllIlIllllllIIlIIlIlllIIIlIIIlIIlIlIIl.e());
      me.octo.client.utils.player.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.c("- Mining Ability: §" + abilityColor + lIIIIIIlllIlllllIlllIllIIIlIlllIllIlIllIIIlllIlIllIlIllllllIIlIIlIlllIIIlIIIlIIlIlIIl.f().a());
      me.octo.client.utils.player.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.c("- HOTM Level: " + lIIIIIIlllIlllllIlllIllIIIlIlllIllIlIllIIIlllIlIllIlIllllllIIlIIlIlllIIIlIIIlIIlIlIIl.g());
      me.octo.client.utils.player.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.c("- Unlocked COTM: §" + unlockedColor + lIIIIIIlllIlllllIlllIllIIIlIlllIllIlIllIIIlllIlIllIlIllllllIIlIIlIlllIIIlIIIlIIlIlIIl.h());
      me.octo.client.utils.player.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.c("- Cold Resistance: §b" + lIIIIIIlllIlllllIlllIllIIIlIlllIllIlIllIIIlllIlIllIlIllllllIIlIIlIlllIIIlIIIlIIlIlIIl.i());
      me.octo.client.utils.player.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.c("- Great Explorer: " + lIIIIIIlllIlllllIlllIllIIIlIlllIllIlIllIIIlllIlIllIlIllllllIIlIIlIlllIIIlIIIlIIlIlIIl.j());
      me.octo.client.utils.player.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.c("- Efficient Miner: §e" + lIIIIIIlllIlllllIlllIllIIIlIlllIllIlIllIIIlllIlIllIlIllllllIIlIIlIlllIIIlIIIlIIlIlIIl.k());
   }

   public final void i() {
      me.octo.client.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII.a(this);
      int[] guard = IIlIIIIlIIIIlllllIlIIlIIllIIlIIllllIlllIlIIlIIlIllIIIIlIlIllIlIIlIlIlIIlIIIIlllIIlIIl.c();
      lIIllIlIIllIIIlIIlIIlIIllIIllIIIllIIIlIlIIlIlIlIlIlIllIllIlIIlIIIllIlIIIlIIlIIlIIIlII.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.D();
      IlIllIIllIIIlllIlIIlIlIIIIIIlIIlIIlllIIIlIllIllllIlIIlIIlllIIIllIllIllIIlIIIlllllIllI.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll drill = lIIllIlIIllIIIlIIlIIlIIllIIllIIIllIIIlIlIIlIlIlIlIlIllIllIlIIlIIIllIlIIIlIIlIIlIIIlII.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.q();
      LocalPlayer player = this.a().player;
      if (guard == null) {
         return;
      }
      if (drill == null || player == null) {
         me.octo.client.utils.player.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.c("No Drill! please run the command after you put a drill in your hotbar!");
         this.j();
         return;
      }
      if (lIIllIlIIllIIIlIIlIIlIIllIIllIIIllIIIlIlIIlIlIlIlIlIllIllIlIIlIIIllIlIIIlIIlIIlIIIlII.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.i()) {
         me.octo.client.utils.player.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.c("Ability Active! please run the command again after it expires!");
         this.j();
         return;
      }
      if (IllllIIIIIlllIIllIIIIIllIlIllllIIIIllIlIlIIllIIIlllllIIIIIIIIlIIlIlIIIIIlIllIIIlIlIlI.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.j() != 0) {
         me.octo.client.utils.player.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.c("Flowstate effect is active, which results in inaccurate mining data. Please retry in ~10 seconds!");
         this.j();
         return;
      }
      IlIIlllIllIIlIlllIlIIlIIlIIIlllIIIllIlIllllllIlllIIIIIIlIlIIIIllIIlllIIlIlIIIIlllllII = drill;
      String uuid = player.getStringUUID();
      Intrinsics.checkNotNullExpressionValue(uuid, "getStringUUID(...)");
      lIIIIIIlllIlllllIlllIllIIIlIlllIllIlIllIIIlllIlIllIlIllllllIIlIIlIlllIIIlIIIlIIlIlIIl = new llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll(uuid, 0.0, 0.0, 0.0, 0.0, null, 0, false, 0.0, 0, 0, 2046, null);
      llIllIllIllllllIllIlIIIlIllIIlIlIllIllIllIIIllIIlIlIIIllllllllIllIlllllIlIIlIlIlllllI = IIlllIlIIIlllllllIIlllllIIIlIIllIIlllIlllllIIlIllllIIlllIIllllIIlIlIllllIllIlllllIlll.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl;
   }

   public final void j() {
      Object llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll = null; // PX-FIX
      me.octo.client.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl
         .lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII
         .b(this);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static {
      char[] var23 = null; // PX-FIX
      Object llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll = null; // PX-FIX
   pxClinit: {
      String[] var5 = new String[50];
      int var3 = 0;
      String var2 = "Ma\u0094É~]ß|·¯\nÏ\u0013\u0089e6\u008e/\u0005PçAø\u009a\u0003VsÎ\u0005XWVSC\u0012L§¾\n{U\u000f3\u0091Â\u0007%¸ê\u0004Ü\u008b/\u0010µzÄÏ\u0007Y@\u009fØ\u0086e\u000b34,\u0007\u0005\u0097\u0097Ìy\u009b\u0005\u0000?Cyç\u0010?}ÄWµ69×kÈ\u0093{=R\u0089Ä\n\u009aCàU(\u0006[þò#\u000e#ªcg\u0084îÞ{7\u001cëæñÃ\u0015Âbk¯LZ\u0095\u0005<3\u008fn\u0088lql\u0010\u0010\u008d\u0091*\u0015wY68\u0099R{ü\u0002¹¤Î\u0098\u0080¬N\u0081Î\u0094\u0003l\u0005Î\u0088¹ñ\"\u0016$©±ØÚz\u007fR]ò\u001cµ\u001cÖ¡\u009drUÛÿ|J\u0003\u0011F&\u0014ã\u0096\u000f0+\u0096\u0080\u0002\u000bÅ$ÉI·V¶Ì©¯Æ>Ì=aMgu\f\u0080Y¯\u009eõ\u0016B¯nx-rl)Q×i\u0003\u0019Ò)âuá¬\u0011¾\u0010\u0082c\u0081Gßâ\nJ\u00adÕß\u009e\u008bÁ\r\u001e\f;\u0083±ñ{ï\u009btZ/\u000fQ\u0088\u0095_\u0015\u0018>\u009c¨\u0005\u008dºl¤¿\u0005\u009eæ\u0090B\u009dFãÌ#÷T\u0012\u0007\u009eïê sV3\u0084\u0081U#\u009d\u007f\u0095Ì1þË\u0013{ÝtÕØ;þ§@9\bW@É\nÇ\u0017\u009cK1ôôGCq\u0011ÖlRØô°¼õÒ\u0007|@\u000bá)Á0\u0089\u000bb1\u0017 ©\u0080Ë#\\\u0000\u000f\u0015«Ì@såä¨E°z\u0003ª\u009eÅ\u00adV\u009c\u0091é¡¡\u000eú|Ø\u008f'×ª\\¹ø:zËP\u0007\u009fûÅ\u0085ç)û\u0007÷\u009cÈiF´Ï\u000f\f\u0012ò)ñA\u0089öC¥w\u009f-\u000f\u0080\u0006pÆH\fáö\u0015n0\u0015\u0015ý÷÷H\u0093/\u0096\u001cÞÚd\u0005\u0098§·.\b\u000eß;|g³Ê8ÿë\u008cpô\u0082\u0081\fb{\u0081\u009d±#Qä\u0097N¹`\u0014Ææ\u008c\u00adÏØð\u0092/Û\u0080±\u0082\u0082Øg\u0093w\u0083[\u0013UpÅ\u0081¦\u001a¬7Õ6Þ\u001cc¥Ö+zC\u0017\u0012\u0016]âU\u000f¹Û\u001a\u000eÏ\u001bµÉ¤º\u009auº\fÈÝk>Æ\u00ad\u0086\u0099K\u0097Ú9\u0005°¨(\u009e\u0007\u0012\f\u0014¤`a\u0089s,Ë\u001f8.%g»ÇK\u008a\u0013K©TÐf~Ü\u0018×1\u0014@\u0089øPí2cúatj\u0097seÊ\r#FFÌì\u007f\u008fÒ\u0083\u008dK\u0080D±;Àù<xZ;aä$2Î \u0013±âr\u0085\u0087k÷í{!\r\bÍ\u001cc6éÔ\u0013ûe/.³@ÝbåW6\u008eBcl\n1±^$\u0085ðÖ«]6\u0080¼f\u0000\\\u0012fk\u009da/¦\u008cMß\u001f{\u0012æ¼YtJ7oco\u001ehhgS×àº\u0098\u000e\u009f/ô×vø\u0080¹üD\u0092íÞ¢\u0005½\u0019ã]§\u0012Ø\u0085\u001c\u0082kR#ì\u0088\u0093g¢\u001eÁÕô\u0087ô\fñ\u008fLt\"ä\u001a°Ü¶½\u008e\u0005O\u0084½îl\u000e%Ü\u0096n\téC\u0095:Qþßqh\u0004Ñ\u001bQ,\u000e\u0007MØjhï.¡K\u007fm]\u0017·";
      int var4 = "Ma\u0094É~]ß|·¯\nÏ\u0013\u0089e6\u008e/\u0005PçAø\u009a\u0003VsÎ\u0005XWVSC\u0012L§¾\n{U\u000f3\u0091Â\u0007%¸ê\u0004Ü\u008b/\u0010µzÄÏ\u0007Y@\u009fØ\u0086e\u000b34,\u0007\u0005\u0097\u0097Ìy\u009b\u0005\u0000?Cyç\u0010?}ÄWµ69×kÈ\u0093{=R\u0089Ä\n\u009aCàU(\u0006[þò#\u000e#ªcg\u0084îÞ{7\u001cëæñÃ\u0015Âbk¯LZ\u0095\u0005<3\u008fn\u0088lql\u0010\u0010\u008d\u0091*\u0015wY68\u0099R{ü\u0002¹¤Î\u0098\u0080¬N\u0081Î\u0094\u0003l\u0005Î\u0088¹ñ\"\u0016$©±ØÚz\u007fR]ò\u001cµ\u001cÖ¡\u009drUÛÿ|J\u0003\u0011F&\u0014ã\u0096\u000f0+\u0096\u0080\u0002\u000bÅ$ÉI·V¶Ì©¯Æ>Ì=aMgu\f\u0080Y¯\u009eõ\u0016B¯nx-rl)Q×i\u0003\u0019Ò)âuá¬\u0011¾\u0010\u0082c\u0081Gßâ\nJ\u00adÕß\u009e\u008bÁ\r\u001e\f;\u0083±ñ{ï\u009btZ/\u000fQ\u0088\u0095_\u0015\u0018>\u009c¨\u0005\u008dºl¤¿\u0005\u009eæ\u0090B\u009dFãÌ#÷T\u0012\u0007\u009eïê sV3\u0084\u0081U#\u009d\u007f\u0095Ì1þË\u0013{ÝtÕØ;þ§@9\bW@É\nÇ\u0017\u009cK1ôôGCq\u0011ÖlRØô°¼õÒ\u0007|@\u000bá)Á0\u0089\u000bb1\u0017 ©\u0080Ë#\\\u0000\u000f\u0015«Ì@såä¨E°z\u0003ª\u009eÅ\u00adV\u009c\u0091é¡¡\u000eú|Ø\u008f'×ª\\¹ø:zËP\u0007\u009fûÅ\u0085ç)û\u0007÷\u009cÈiF´Ï\u000f\f\u0012ò)ñA\u0089öC¥w\u009f-\u000f\u0080\u0006pÆH\fáö\u0015n0\u0015\u0015ý÷÷H\u0093/\u0096\u001cÞÚd\u0005\u0098§·.\b\u000eß;|g³Ê8ÿë\u008cpô\u0082\u0081\fb{\u0081\u009d±#Qä\u0097N¹`\u0014Ææ\u008c\u00adÏØð\u0092/Û\u0080±\u0082\u0082Øg\u0093w\u0083[\u0013UpÅ\u0081¦\u001a¬7Õ6Þ\u001cc¥Ö+zC\u0017\u0012\u0016]âU\u000f¹Û\u001a\u000eÏ\u001bµÉ¤º\u009auº\fÈÝk>Æ\u00ad\u0086\u0099K\u0097Ú9\u0005°¨(\u009e\u0007\u0012\f\u0014¤`a\u0089s,Ë\u001f8.%g»ÇK\u008a\u0013K©TÐf~Ü\u0018×1\u0014@\u0089øPí2cúatj\u0097seÊ\r#FFÌì\u007f\u008fÒ\u0083\u008dK\u0080D±;Àù<xZ;aä$2Î \u0013±âr\u0085\u0087k÷í{!\r\bÍ\u001cc6éÔ\u0013ûe/.³@ÝbåW6\u008eBcl\n1±^$\u0085ðÖ«]6\u0080¼f\u0000\\\u0012fk\u009da/¦\u008cMß\u001f{\u0012æ¼YtJ7oco\u001ehhgS×àº\u0098\u000e\u009f/ô×vø\u0080¹üD\u0092íÞ¢\u0005½\u0019ã]§\u0012Ø\u0085\u001c\u0082kR#ì\u0088\u0093g¢\u001eÁÕô\u0087ô\fñ\u008fLt\"ä\u001a°Ü¶½\u008e\u0005O\u0084½îl\u000e%Ü\u0096n\téC\u0095:Qþßqh\u0004Ñ\u001bQ,\u000e\u0007MØjhï.¡K\u007fm]\u0017·"
         .length();
      char var1 = 18;
      int var9 = -1;

      label52:
      while (true) {
         byte var10000 = 66;
         String var10001 = var2.substring(++var9, var9 + var1);
         short var10002 = -1;

         while (true) {
            label47: {
               char[] var28 = var10001.toCharArray();
               int var10004 = var28.length;
               int var6 = 0;
               byte var31 = var10000;
               var23 = var28;
               int var16 = var10004;
               byte var36;
               char[] var40;
               int var10006;
               if (var10004 <= 1) {
                  var40 = var28;
                  var36 = var10000;
                  var10006 = var6;
               } else {
                  var31 = var10000;
                  var16 = var10004;
                  if (var10004 <= var6) {
                     break label47;
                  }

                  var40 = var28;
                  var36 = var10000;
                  var10006 = var6;
               }

               while (true) {
                  var40[var10006] = (char)(var40[var10006] ^ var36 ^ switch (var6 % 7) {
                     case 0 -> 31;
                     case 1 -> 6;
                     case 2 -> 17;
                     case 3 -> 98;
                     case 4 -> 78;
                     case 5 -> 15;
                     default -> 30;
                  });
                  var6++;
                  if (var31 == 0) {
                     var10006 = var31;
                     var40 = var23;
                     var36 = var31;
                  } else {
                     if (var16 <= var6) {
                        break;
                     }

                     var40 = var23;
                     var36 = var31;
                     var10006 = var6;
                  }
               }
            }

            String var33 = new String(var23).intern();
            switch (var10002) {
               case 0:
                  var5[var3++] = var33;
                  if ((var9 += var1) >= var4) {
                     c = var5;
                     d = new String[50];
                     IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI = new llIlllllllllllIlIIlIIIIlllIlllIIlIlllllIllIIIllIIlllIlIIlIlIlIlIIllllllIlllIIIlIlIllI();
                     String var11 = me.octo.client.llIllIIllIlIlIIIIllllIlIIIlIllllIlIIIIIIlIllIIIIIllIIlllIIlIlIlIIlllIIIIIIIllIIllIIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl
                        .a();
                     short var18 = -4812;
                     var10002 = -31877;
                     IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll = var11 + "/miningdata";
                     lIlIIllIIIIIIIIlIllIllIllIIIlIlllIlIlIllIlIIlllIllIIIllllllIlIlIIlIIIllIIIlIIlIIIIlll = new Gson();
                     IlIIlllIllIIlIlllIlIIlIIlIIIlllIIIllIlIllllllIlllIIIIIIlIlIIIIllIIlllIIlIlIIIIlllllII = me.octo.client.utils.player.IlIllIIllIIIlllIlIIlIlIIIIIIlIIlIIlllIIIlIllIllllIlIIlIIlllIIIllIllIllIIlIIIlllllIllI.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl
                        .a();
                     llIllIllIllllllIllIlIIIlIllIIlIlIllIllIllIIIllIIlIlIIIllllllllIllIlllllIlIIlIlIlllllI = llIlllllllllllIlIIlIIIIlllIlllIIlIlllllIllIIIllIIlllIlIIlIlIlIlIIllllllIlllIIIlIlIllI.IIlllIlIIIlllllllIIlllllIIIlIIllIIlllIlllllIIlIllllIIlllIIllllIIlIlIllllIllIlllllIlll.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl;
                     lIIIIIIlllIlllllIlllIllIIIlIlllIllIlIllIIIlllIlIllIlIllllllIIlIIlIlllIIIlIIIlIIlIlIIl = new llIlllllllllllIlIIlIIIIlllIlllIIlIlllllIllIIIllIIlllIlIIlIlIlIlIIllllllIlllIIIlIlIllI.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll(
                        "", 0.0, 0.0, 0.0, 0.0, null, 0, false, 0.0, 0, 0, 2046, null
                     );
                     lllIlIIIIIllIIIIlllIlllIIIlllIllllIIIlIIlIlIIlllIIIIIlIllIlIlIlllIlIIlllIIlIlIIlllIlI = new lIIllIIIlllIIIlIIIIllllllIIlllIIllllIIIllllllllIIlIIIlllIllllIlllIllIIIIIIllIIIlllIlI();
                     Integer[] var7 = new Integer[]{36, 27, 18, 9, 0};
                     lIIlIlIlIllIlIIIlllIllllIllIIlllllIlIlIIlIIlIIlIIlllIlllIIllIIlllIIIIIlIIIIIlIlllllIl = CollectionsKt.listOf(var7);
                     break pxClinit;
                  }

                  var1 = var2.charAt(var9);
                  break;
               default:
                  var5[var3++] = var33;
                  if ((var9 += var1) < var4) {
                     var1 = var2.charAt(var9);
                     continue label52;
                  }

                  var2 = " ÐØqµ-\rúk?ß©/f¡«µÇ`9²¸$â\u0007Ò**èùjÅ";
                  var4 = " ÐØqµ-\rúk?ß©/f¡«µÇ`9²¸$â\u0007Ò**èùjÅ".length();
                  var1 = 24;
                  var9 = -1;
            }

            var10000 = 83;
            var10001 = var2.substring(++var9, var9 + var1);
            var10002 = 0;
         }
      }
   }
}

   private static Throwable a(Throwable var0) {
      return var0;
   }

   private static String a(int var0, int var1) {
      int var2 = (var0 ^ -4831) & 65535;
      if (d[var2] == null) {
         char[] var3 = c[var2].toCharArray();

         short var4 = switch (var3[0] & 0xFF) {
            case 0 -> 111;
            case 1 -> 189;
            case 2 -> 204;
            case 3 -> 64;
            case 4 -> 132;
            case 5 -> 250;
            case 6 -> 87;
            case 7 -> 249;
            case 8 -> 157;
            case 9 -> 253;
            case 10 -> 108;
            case 11 -> 55;
            case 12 -> 127;
            case 13 -> 4;
            case 14 -> 73;
            case 15 -> 164;
            case 16 -> 136;
            case 17 -> 181;
            case 18 -> 205;
            case 19 -> 114;
            case 20 -> 187;
            case 21 -> 60;
            case 22 -> 243;
            case 23 -> 186;
            case 24 -> 175;
            case 25 -> 143;
            case 26 -> 19;
            case 27 -> 77;
            case 28 -> 84;
            case 29 -> 2;
            case 30 -> 179;
            case 31 -> 212;
            case 32 -> 97;
            case 33 -> 56;
            case 34 -> 44;
            case 35 -> 75;
            case 36 -> 137;
            case 37 -> 133;
            case 38 -> 229;
            case 39 -> 36;
            case 40 -> 240;
            case 41 -> 6;
            case 42 -> 39;
            case 43 -> 82;
            case 44 -> 66;
            case 45 -> 246;
            case 46 -> 46;
            case 47 -> 210;
            case 48 -> 8;
            case 49 -> 124;
            case 50 -> 203;
            case 51 -> 177;
            case 52 -> 68;
            case 53 -> 167;
            case 54 -> 197;
            case 55 -> 33;
            case 56 -> 104;
            case 57 -> 140;
            case 58 -> 139;
            case 59 -> 224;
            case 60 -> 162;
            case 61 -> 135;
            case 62 -> 196;
            case 63 -> 107;
            case 64 -> 61;
            case 65 -> 242;
            case 66 -> 238;
            case 67 -> 163;
            case 68 -> 74;
            case 69 -> 191;
            case 70 -> 85;
            case 71 -> 195;
            case 72 -> 30;
            case 73 -> 70;
            case 74 -> 10;
            case 75 -> 54;
            case 76 -> 92;
            case 77 -> 166;
            case 78 -> 214;
            case 79 -> 220;
            case 80 -> 123;
            case 81 -> 3;
            case 82 -> 192;
            case 83 -> 199;
            case 84 -> 78;
            case 85 -> 52;
            case 86 -> 38;
            case 87 -> 50;
            case 88 -> 94;
            case 89 -> 198;
            case 90 -> 63;
            case 91 -> 202;
            case 92 -> 115;
            case 93 -> 106;
            case 94 -> 89;
            case 95 -> 151;
            case 96 -> 141;
            case 97 -> 226;
            case 98 -> 31;
            case 99 -> 131;
            case 100 -> 225;
            case 101 -> 11;
            case 102 -> 43;
            case 103 -> 228;
            case 104 -> 183;
            case 105 -> 142;
            case 106 -> 145;
            case 107 -> 0;
            case 108 -> 81;
            case 109 -> 173;
            case 110 -> 80;
            case 111 -> 112;
            case 112 -> 234;
            case 113 -> 182;
            case 114 -> 88;
            case 115 -> 129;
            case 116 -> 119;
            case 117 -> 40;
            case 118 -> 69;
            case 119 -> 208;
            case 120 -> 100;
            case 121 -> 27;
            case 122 -> 109;
            case 123 -> 57;
            case 124 -> 160;
            case 125 -> 98;
            case 126 -> 9;
            case 127 -> 159;
            case 128 -> 150;
            case 129 -> 76;
            case 130 -> 29;
            case 131 -> 95;
            case 132 -> 47;
            case 133 -> 213;
            case 134 -> 216;
            case 135 -> 251;
            case 136 -> 193;
            case 137 -> 180;
            case 138 -> 41;
            case 139 -> 190;
            case 140 -> 161;
            case 141 -> 176;
            case 142 -> 35;
            case 143 -> 45;
            case 144 -> 236;
            case 145 -> 219;
            case 146 -> 215;
            case 147 -> 17;
            case 148 -> 222;
            case 149 -> 172;
            case 150 -> 23;
            case 151 -> 118;
            case 152 -> 13;
            case 153 -> 101;
            case 154 -> 12;
            case 155 -> 72;
            case 156 -> 170;
            case 157 -> 25;
            case 158 -> 231;
            case 159 -> 15;
            case 160 -> 125;
            case 161 -> 207;
            case 162 -> 188;
            case 163 -> 34;
            case 164 -> 59;
            case 165 -> 22;
            case 166 -> 53;
            case 167 -> 18;
            case 168 -> 154;
            case 169 -> 248;
            case 170 -> 116;
            case 171 -> 5;
            case 172 -> 67;
            case 173 -> 16;
            case 174 -> 83;
            case 175 -> 241;
            case 176 -> 230;
            case 177 -> 28;
            case 178 -> 221;
            case 179 -> 62;
            case 180 -> 171;
            case 181 -> 24;
            case 182 -> 209;
            case 183 -> 200;
            case 184 -> 206;
            case 185 -> 178;
            case 186 -> 117;
            case 187 -> 96;
            case 188 -> 153;
            case 189 -> 223;
            case 190 -> 26;
            case 191 -> 113;
            case 192 -> 148;
            case 193 -> 149;
            case 194 -> 48;
            case 195 -> 218;
            case 196 -> 65;
            case 197 -> 58;
            case 198 -> 237;
            case 199 -> 168;
            case 200 -> 126;
            case 201 -> 79;
            case 202 -> 49;
            case 203 -> 121;
            case 204 -> 86;
            case 205 -> 71;
            case 206 -> 99;
            case 207 -> 146;
            case 208 -> 37;
            case 209 -> 144;
            case 210 -> 1;
            case 211 -> 90;
            case 212 -> 155;
            case 213 -> 7;
            case 214 -> 254;
            case 215 -> 102;
            case 216 -> 185;
            case 217 -> 245;
            case 218 -> 158;
            case 219 -> 227;
            case 220 -> 122;
            case 221 -> 42;
            case 222 -> 252;
            case 223 -> 201;
            case 224 -> 184;
            case 225 -> 169;
            case 226 -> 194;
            case 227 -> 105;
            case 228 -> 232;
            case 229 -> 244;
            case 230 -> 110;
            case 231 -> 93;
            case 232 -> 235;
            case 233 -> 21;
            case 234 -> 120;
            case 235 -> 233;
            case 236 -> 51;
            case 237 -> 14;
            case 238 -> 138;
            case 239 -> 247;
            case 240 -> 152;
            case 241 -> 130;
            case 242 -> 156;
            case 243 -> 128;
            case 244 -> 147;
            case 245 -> 239;
            case 246 -> 165;
            case 247 -> 91;
            case 248 -> 134;
            case 249 -> 255;
            case 250 -> 174;
            case 251 -> 32;
            case 252 -> 20;
            case 253 -> 211;
            case 254 -> 217;
            default -> 103;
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

   public static enum IIlllIlIIIlllllllIIlllllIIIlIIllIIlllIlllllIIlIllllIIlllIIllllIIlIlIllllIllIlllllIlll {
      IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl,
      lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII,
      IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl,
      lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI,
      IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII;

      public static llIlllllllllllIlIIlIIIIlllIlllIIlIlllllIllIIIllIIlllIlIIlIlIlIlIIllllllIlllIIIlIlIllI.IIlllIlIIIlllllllIIlllllIIIlIIllIIlllIlllllIIlIllllIIlllIIllllIIlIlIllllIllIlllllIlll[] a() {
         return (llIlllllllllllIlIIlIIIIlllIlllIIlIlllllIllIIIllIIlllIlIIlIlIlIlIIllllllIlllIIIlIlIllI.IIlllIlIIIlllllllIIlllllIIIlIIllIIlllIlllllIIlIllllIIlllIIllllIIlIlIllllIllIlllllIlll[])IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.clone();
      }

      public static llIlllllllllllIlIIlIIIIlllIlllIIlIlllllIllIIIllIIlllIlIIlIlIlIlIIllllllIlllIIIlIlIllI.IIlllIlIIIlllllllIIlllllIIIlIIllIIlllIlllllIIlIllllIIlllIIllllIIlIlIllllIllIlllllIlll a(
         String var0
      ) {
         return Enum.valueOf(
            llIlllllllllllIlIIlIIIIlllIlllIIlIlllllIllIIIllIIlllIlIIlIlIlIlIIllllllIlllIIIlIlIllI.IIlllIlIIIlllllllIIlllllIIIlIIllIIlllIlllllIIlIllllIIlllIIllllIIlIlIllllIllIlllllIlll.class,
            var0
         );
      }

      @NotNull
      public static EnumEntries<llIlllllllllllIlIIlIIIIlllIlllIIlIlllllIllIIIllIIlllIlIIlIlIlIlIIllllllIlllIIIlIlIllI.IIlllIlIIIlllllllIIlllllIIIlIIllIIlllIlllllIIlIllllIIlllIIllllIIlIlIllllIllIlllllIlll> b() {
         return IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll;
      }

      // $VF: Irreducible bytecode was duplicated to produce valid code
      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      private static final IIlllIlIIIlllllllIIlllllIIIlIIllIIlllIlllllIIlIllllIIlllIIllllIIlIlIllllIllIlllllIlll[] IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI = new IIlllIlIIIlllllllIIlllllIIIlIIllIIlllIlllllIIlIllllIIlllIIllllIIlIlIllllIllIlllllIlll[]{IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl, lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII, IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl, lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI, IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII};
      private static final EnumEntries<IIlllIlIIIlllllllIIlllllIIIlIIllIIlllIlllllIIlIllllIIlllIIllllIIlIlIllllIllIlllllIlll> IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll = kotlin.enums.EnumEntriesKt.enumEntries(IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI);
   

  // PX-FIX synth restored from jar bytecode

  // PX-FIX synth restored from jar bytecode: anewarray + getstatic*/aastore
  public static final me.octo.client.utils.llIlllllllllllIlIIlIIIIlllIlllIIlIlllllIllIIIllIIlllIlIIlIlIlIlIIllllllIlllIIIlIlIllI.IIlllIlIIIlllllllIIlllllIIIlIIllIIlllIlllllIIlIllllIIlllIIllllIIlIlIllllIllIlllllIlll[] c() { return new me.octo.client.utils.llIlllllllllllIlIIlIIIIlllIlllIIlIlllllIllIIIllIIlllIlIIlIlIlIlIIllllllIlllIIIlIlIllI.IIlllIlIIIlllllllIIlllllIIIlIIllIIlllIlllllIIlIllllIIlllIIllllIIlIlIllllIllIlllllIlll[] { IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl, lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII, IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl, lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI, IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII }; }
}

   @Serializable
   public static final class IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI {
      // PX-FIX RC4-4: Kotlin default-args bridge restored from jar bytecode (descriptor (Lme/octo/client/utils/llIlllllllllllIlIIlIIIIlllIlllIIlIlllllIllIIIllIIlllIlIIlIlIlIlIIllllllIlllIIIlIlIllI$IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI;Ljava/lang/String;DDDDLjava/lang/String;IZDIIILjava/lang/Object;)Lme/octo/client/utils/llIlllllllllllIlIIlIIIIlllIlllIIlIlllllIllIIIllIIlllIlIIlIlIlIlIIllllllIlllIIIlIlIllI$IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI;)
      public static IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI a(IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI self, java.lang.String p1, double p2, double p3, double p4, double p5, java.lang.String p6, int p7, boolean p8, double p9, int p10, int p11, int mask, java.lang.Object marker) {
      if ((mask & 1) != 0) { p1 = self.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII; }
      if ((mask & 2) != 0) { p2 = self.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl; }
      if ((mask & 4) != 0) { p3 = self.lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI; }
      if ((mask & 8) != 0) { p4 = self.IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII; }
      if ((mask & 16) != 0) { p5 = self.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI; }
      if ((mask & 32) != 0) { p6 = self.IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll; }
      if ((mask & 64) != 0) { p7 = self.lIlIIllIIIIIIIIlIllIllIllIIIlIlllIlIlIllIlIIlllIllIIIllllllIlIlIIlIIIllIIIlIIlIIIIlll; }
      if ((mask & 128) != 0) { p8 = self.IlIIlllIllIIlIlllIlIIlIIlIIIlllIIIllIlIllllllIlllIIIIIIlIlIIIIllIIlllIIlIlIIIIlllllII; }
      if ((mask & 256) != 0) { p9 = self.llIllIllIllllllIllIlIIIlIllIIlIlIllIllIllIIIllIIlIlIIIllllllllIllIlllllIlIIlIlIlllllI; }
      if ((mask & 512) != 0) { p10 = self.lIIIIIIlllIlllllIlllIllIIIlIlllIllIlIllIIIlllIlIllIlIllllllIIlIIlIlllIIIlIIIlIIlIlIIl; }
      if ((mask & 1024) != 0) { p11 = self.lllIlIIIIIllIIIIlllIlllIIIlllIllllIIIlIIlIlIIlllIIIIIlIllIlIlIlllIlIIlllIIlIlIIlllIlI; }
      return self.a(p1, p2, p3, p4, p5, p6, p7, p8, p9, p10, p11);
      }
      @NotNull
      public static llIlllllllllllIlIIlIIIIlllIlllIIlIlllllIllIIIllIIlllIlIIlIlIlIlIIllllllIlllIIIlIlIllI.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl;
      @SerializedName("uuid")
      @NotNull
      private String lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII;
      @SerializedName("miningSpeed")
      private double IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl;
      @SerializedName("professional")
      private double lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI;
      @SerializedName("strongArm")
      private double IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII;
      @SerializedName("eagerAdventurer")
      private double IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI;
      @SerializedName("abilityType")
      @NotNull
      private String IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll;
      @SerializedName("hotmLevel")
      private int lIlIIllIIIIIIIIlIllIllIllIIIlIlllIlIlIllIlIIlllIllIIIllllllIlIlIIlIIIllIIIlIIlIIIIlll;
      @SerializedName("cotm")
      private boolean IlIIlllIllIIlIlllIlIIlIIlIIIlllIIIllIlIllllllIlllIIIIIIlIlIIIIllIIlllIIlIlIIIIlllllII;
      @SerializedName("coldResistance")
      private double llIllIllIllllllIllIlIIIlIllIIlIlIllIllIllIIIllIIlIlIIIllllllllIllIlllllIlIIlIlIlllllI;
      @SerializedName("greatExplorerLevel")
      private int lIIIIIIlllIlllllIlllIllIIIlIlllIllIlIllIIIlllIlIllIlIllllllIIlIIlIlllIIIlIIIlIIlIlIIl;
      @SerializedName("efficientMiner")
      private int lllIlIIIIIllIIIIlllIlllIIIlllIllllIIIlIIlIlIIlllIIIIIlIllIlIlIlllIlIIlllIIlIlIIlllIlI;
      private static String[] a;
      private static String[] b;

      public IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI(
         @NotNull String var1,
         double var2,
         double var4,
         double var6,
         double var8,
         @NotNull String var10,
         int var11,
         boolean var12,
         double var13,
         int var15,
         int var16
      ) {
         short var10001 = 20397;
         short var10002 = 1776;
         Intrinsics.checkNotNullParameter(var1, "uuid");
         var10001 = 20410;
         var10002 = 30626;
         Intrinsics.checkNotNullParameter(var10, "abilityType");
         super();
         this.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII = var1;
         this.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl = var2;
         this.lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI = var4;
         this.IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII = var6;
         this.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI = var8;
         this.IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll = var10;
         this.lIlIIllIIIIIIIIlIllIllIllIIIlIlllIlIlIllIlIIlllIllIIIllllllIlIlIIlIIIllIIIlIIlIIIIlll = var11;
         this.IlIIlllIllIIlIlllIlIIlIIlIIIlllIIIllIlIllllllIlllIIIIIIlIlIIIIllIIlllIIlIlIIIIlllllII = var12;
         this.llIllIllIllllllIllIlIIIlIllIIlIlIllIllIllIIIllIIlIlIIIllllllllIllIlllllIlIIlIlIlllllI = var13;
         this.lIIIIIIlllIlllllIlllIllIIIlIlllIllIlIllIIIlllIlIllIlIllllllIIlIIlIlllIIIlIIIlIIlIlIIl = var15;
         this.lllIlIIIIIllIIIIlllIlllIIIlllIllllIIIlIIlIlIIlllIIIIIlIllIlIlIlllIlIIlllIIlIlIIlllIlI = var16;
      }

      // PX-RESTORE pass119: Kotlin 序列化合成构造器（MiningDataCache，掩码 0x7FF 全字段必需），
      // 语义按 jar 字节码 <init>(ILjava/lang/String;DDDDLjava/lang/String;IZDIILSerializationConstructorMarker;)V 还原
      public IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI(
         int var1,
         @NotNull String var2,
         double var3,
         double var5,
         double var7,
         double var9,
         @NotNull String var11,
         int var12,
         boolean var13,
         double var14,
         int var16,
         int var17,
         SerializationConstructorMarker var18
      ) {
         if ((var1 & 2047) != 2047) {
            PluginExceptionsKt.throwMissingFieldException(
               var1,
               2047,
               llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.getDescriptor()
            );
         }

         super();
         this.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII = var2;
         this.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl = var3;
         this.lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI = var5;
         this.IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII = var7;
         this.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI = var9;
         this.IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll = var11;
         this.lIlIIllIIIIIIIIlIllIllIllIIIlIlllIlIlIllIlIIlllIllIIIllllllIlIlIIlIIIllIIIlIIlIIIIlll = var12;
         this.IlIIlllIllIIlIlllIlIIlIIlIIIlllIIIllIlIllllllIlllIIIIIIlIlIIIIllIIlllIIlIlIIIIlllllII = var13;
         this.llIllIllIllllllIllIlIIIlIllIIlIlIllIllIllIIIllIIlIlIIIllllllllIllIlllllIlIIlIlIlllllI = var14;
         this.lIIIIIIlllIlllllIlllIllIIIlIlllIllIlIllIIIlllIlIllIlIllllllIIlIIlIlllIIIlIIIlIIlIlIIl = var16;
         this.lllIlIIIIIllIIIIlllIlllIIIlllIllllIIIlIIlIlIIlllIIIIIlIllIlIlIlllIlIIlllIIlIlIIlllIlI = var17;
      }

      // PX-RESTORE pass119: Kotlin 序列化生成 writer（供 $llIIllll…$serializer.serialize 调用）
      public static final void a(
         @NotNull IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI var0,
         @NotNull CompositeEncoder var1,
         @NotNull SerialDescriptor var2
      ) {
         var1.encodeStringElement(var2, 0, var0.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII);
         var1.encodeDoubleElement(var2, 1, var0.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl);
         var1.encodeDoubleElement(var2, 2, var0.lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI);
         var1.encodeDoubleElement(var2, 3, var0.IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII);
         var1.encodeDoubleElement(var2, 4, var0.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI);
         var1.encodeStringElement(var2, 5, var0.IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll);
         var1.encodeIntElement(var2, 6, var0.lIlIIllIIIIIIIIlIllIllIllIIIlIlllIlIlIllIlIIlllIllIIIllllllIlIlIIlIIIllIIIlIIlIIIIlll);
         var1.encodeBooleanElement(var2, 7, var0.IlIIlllIllIIlIlllIlIIlIIlIIIlllIIIllIlIllllllIlllIIIIIIlIlIIIIllIIlllIIlIlIIIIlllllII);
         var1.encodeDoubleElement(var2, 8, var0.llIllIllIllllllIllIlIIIlIllIIlIlIllIllIllIIIllIIlIlIIIllllllllIllIlllllIlIIlIlIlllllI);
         var1.encodeIntElement(var2, 9, var0.lIIIIIIlllIlllllIlllIllIIIlIlllIllIlIllIIIlllIlIllIlIllllllIIlIIlIlllIIIlIIIlIIlIlIIl);
         var1.encodeIntElement(var2, 10, var0.lllIlIIIIIllIIIIlllIlllIIIlllIllllIIIlIIlIlIIlllIIIIIlIllIlIlIlllIlIIlllIIlIlIIlllIlI);
      }

      @NotNull
      public final String a() {
         return this.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII;
      }

      public final void a(@NotNull String var1) {
         short var10001 = 20407;
         short var10002 = 1410;
         Intrinsics.checkNotNullParameter(var1, "<set-?>");
         this.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII = var1;
      }

      public final double b() {
         return this.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl;
      }

      public final void a(double var1) {
         this.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl = var1;
      }

      public final double c() {
         return this.lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI;
      }

      public final void b(double var1) {
         this.lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI = var1;
      }

      public final double d() {
         return this.IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII;
      }

      public final void c(double var1) {
         this.IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII = var1;
      }

      public final double e() {
         return this.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI;
      }

      public final void d(double var1) {
         this.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI = var1;
      }

      @NotNull
      public final String f() {
         return this.IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll;
      }

      public final void b(@NotNull String var1) {
         short var10001 = 20404;
         short var10002 = -32300;
         Intrinsics.checkNotNullParameter(var1, "<set-?>");
         this.IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll = var1;
      }

      public final int g() {
         return this.lIlIIllIIIIIIIIlIllIllIllIIIlIlllIlIlIllIlIIlllIllIIIllllllIlIlIIlIIIllIIIlIIlIIIIlll;
      }

      public final void a(int var1) {
         this.lIlIIllIIIIIIIIlIllIllIllIIIlIlllIlIlIllIlIIlllIllIIIllllllIlIlIIlIIIllIIIlIIlIIIIlll = var1;
      }

      public final boolean h() {
         return this.IlIIlllIllIIlIlllIlIIlIIlIIIlllIIIllIlIllllllIlllIIIIIIlIlIIIIllIIlllIIlIlIIIIlllllII;
      }

      public final void a(boolean var1) {
         this.IlIIlllIllIIlIlllIlIIlIIlIIIlllIIIllIlIllllllIlllIIIIIIlIlIIIIllIIlllIIlIlIIIIlllllII = var1;
      }

      public final double i() {
         return this.llIllIllIllllllIllIlIIIlIllIIlIlIllIllIllIIIllIIlIlIIIllllllllIllIlllllIlIIlIlIlllllI;
      }

      public final void e(double var1) {
         this.llIllIllIllllllIllIlIIIlIllIIlIlIllIllIllIIIllIIlIlIIIllllllllIllIlllllIlIIlIlIlllllI = var1;
      }

      public final int j() {
         return this.lIIIIIIlllIlllllIlllIllIIIlIlllIllIlIllIIIlllIlIllIlIllllllIIlIIlIlllIIIlIIIlIIlIlIIl;
      }

      public final void b(int var1) {
         this.lIIIIIIlllIlllllIlllIllIIIlIlllIllIlIllIIIlllIlIllIlIllllllIIlIIlIlllIIIlIIIlIIlIlIIl = var1;
      }

      public final int k() {
         return this.lllIlIIIIIllIIIIlllIlllIIIlllIllllIIIlIIlIlIIlllIIIIIlIllIlIlIlllIlIIlllIIlIlIIlllIlI;
      }

      public final void c(int var1) {
         this.lllIlIIIIIllIIIIlllIlllIIIlllIllllIIIlIIlIlIIlllIIIIIlIllIlIlIlllIlIIlllIIlIlIIlllIlI = var1;
      }

      @NotNull
      public final String l() {
         return this.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII;
      }

      public final double m() {
         return this.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl;
      }

      public final double n() {
         return this.lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI;
      }

      public final double o() {
         return this.IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII;
      }

      public final double p() {
         return this.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI;
      }

      @NotNull
      public final String q() {
         return this.IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll;
      }

      public final int r() {
         return this.lIlIIllIIIIIIIIlIllIllIllIIIlIlllIlIlIllIlIIlllIllIIIllllllIlIlIIlIIIllIIIlIIlIIIIlll;
      }

      public final boolean s() {
         return this.IlIIlllIllIIlIlllIlIIlIIlIIIlllIIIllIlIllllllIlllIIIIIIlIlIIIIllIIlllIIlIlIIIIlllllII;
      }

      public final double t() {
         return this.llIllIllIllllllIllIlIIIlIllIIlIlIllIllIllIIIllIIlIlIIIllllllllIllIlllllIlIIlIlIlllllI;
      }

      public final int u() {
         return this.lIIIIIIlllIlllllIlllIllIIIlIlllIllIlIllIIIlllIlIllIlIllllllIIlIIlIlllIIIlIIIlIIlIlIIl;
      }

      public final int v() {
         return this.lllIlIIIIIllIIIIlllIlllIIIlllIllllIIIlIIlIlIIlllIIIIIlIllIlIlIlllIlIIlllIIlIlIIlllIlI;
      }

      @NotNull
      public final llIlllllllllllIlIIlIIIIlllIlllIIlIlllllIllIIIllIIlllIlIIlIlIlIlIIllllllIlllIIIlIlIllI.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI a(
         @NotNull String var1,
         double var2,
         double var4,
         double var6,
         double var8,
         @NotNull String var10,
         int var11,
         boolean var12,
         double var13,
         int var15,
         int var16
      ) {
         short var10001 = 20414;
         short var10002 = -10895;
         Intrinsics.checkNotNullParameter(var1, "uuid");
         var10001 = 20412;
         var10002 = 7693;
         Intrinsics.checkNotNullParameter(var10, "abilityType");
         return new llIlllllllllllIlIIlIIIIlllIlllIIlIlllllIllIIIllIIlllIlIIlIlIlIlIIllllllIlllIIIlIlIllI.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI(
            var1, var2, var4, var6, var8, var10, var11, var12, var13, var15, var16
         );
      }

      @NotNull
      @Override
      public String toString() {
         short var10000 = 20408;
         int var1 = this.lllIlIIIIIllIIIIlllIlllIIIlllIllllIIIlIIlIlIIlllIIIIIlIllIlIlIlllIlIIlllIIlIlIIlllIlI;
         int var2 = this.lIIIIIIlllIlllllIlllIllIIIlIlllIllIlIllIIIlllIlIllIlIllllllIIlIIlIlllIIIlIIIlIIlIlIIl;
         double var3 = this.llIllIllIllllllIllIlIIIlIllIIlIlIllIllIllIIIllIIlIlIIIllllllllIllIlllllIlIIlIlIlllllI;
         boolean var5 = this.IlIIlllIllIIlIlllIlIIlIIlIIIlllIIIllIlIllllllIlllIIIIIIlIlIIIIllIIlllIIlIlIIIIlllllII;
         int var6 = this.lIlIIllIIIIIIIIlIllIllIllIIIlIlllIlIlIllIlIIlllIllIIIllllllIlIlIIlIIIllIIIlIIlIIIIlll;
         String var7 = this.IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll;
         double var8 = this.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI;
         double var10 = this.IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII;
         double var12 = this.lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI;
         double var14 = this.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl;
         String var16 = this.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII;
         short var10001 = -21323;
         short var10002 = 20402;
         short var10003 = 4503;
         short var10004 = 20411;
         short var10005 = 19502;
         short var10006 = 20406;
         short var10007 = 2544;
         short var10008 = 20400;
         short var10009 = -13323;
         short var10010 = 20403;
         short var10011 = -9475;
         short var10012 = 20401;
         short var10013 = -23358;
         short var10014 = 20415;
         short var10015 = -24528;
         short var10016 = 20409;
         short var10017 = -32505;
         short var10018 = 20405;
         short var10019 = -509;
         short var10020 = 20413;
         short var10021 = -18642;
         return "MiningDataCache(uuid="
            + var16
            + ", miningSpeed="
            + var14
            + ", professional="
            + var12
            + ", strongArm="
            + var10
            + ", eagerAdventurer="
            + var8
            + ", abilityType="
            + var7
            + ", hotmLevel="
            + var6
            + ", cotm="
            + var5
            + ", coldResistance="
            + var3
            + ", greatExplorerLevel="
            + var2
            + ", efficientMiner="
            + var1
            + ")";
      }

      @Override
      public int hashCode() {
         IIlIIIIlIIIIlllllIlIIlIIllIIlIIllllIlllIlIIlIIlIllIIIIlIlIllIlIIlIlIlIIlIIIIlllIIlIIl.c();
         int var2 = this.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII.hashCode();
         var2 = var2 * 31 + Double.hashCode(this.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl);
         var2 = var2 * 31 + Double.hashCode(this.lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI);
         var2 = var2 * 31 + Double.hashCode(this.IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII);
         var2 = var2 * 31 + Double.hashCode(this.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI);
         var2 = var2 * 31 + this.IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll.hashCode();
         var2 = var2 * 31 + Integer.hashCode(this.lIlIIllIIIIIIIIlIllIllIllIIIlIlllIlIlIllIlIIlllIllIIIllllllIlIlIIlIIIllIIIlIIlIIIIlll);
         var2 = var2 * 31 + Boolean.hashCode(this.IlIIlllIllIIlIlllIlIIlIIlIIIlllIIIllIlIllllllIlllIIIIIIlIlIIIIllIIlllIIlIlIIIIlllllII);
         var2 = var2 * 31 + Double.hashCode(this.llIllIllIllllllIllIlIIIlIllIIlIlIllIllIllIIIllIIlIlIIIllllllllIllIlllllIlIIlIlIlllllI);
         var2 = var2 * 31 + Integer.hashCode(this.lIIIIIIlllIlllllIlllIllIIIlIlllIllIlIllIIIlllIlIllIlIllllllIIlIIlIlllIIIlIIIlIIlIlIIl);
         var2 = var2 * 31 + Integer.hashCode(this.lllIlIIIIIllIIIIlllIlllIIIlllIllllIIIlIIlIlIIlllIIIIIlIllIlIlIlllIlIIlllIIlIlIIlllIlI);
         if (lllIlIIllIlIIIIIllllIllIlllllIlIIIIIIlIlIllIIlIIlllIllIlllllIIIIIIlIIIIIlIllllIlllIll.f() == null) {
            IIlIIIIlIIIIlllllIlIIlIIllIIlIIllllIlllIlIIlIIlIllIIIIlIlIllIlIIlIlIlIIlIIIIlllIIlIIl.b(new int[1]);
         }

         return var2;
      }

      @Override
      public boolean equals(@Nullable Object var1) {
         int[] var2 = IIlIIIIlIIIIlllllIlIIlIIllIIlIIllllIlllIlIIlIIlIllIIIIlIlIllIlIIlIlIlIIlIIIIlllIIlIIl.c();
         Object var10000 = this;
         if (var2 != null) {
            if (this == var1) {
               return true;
            }

            var10000 = var1;
         }

         if (var2 != null) {
            if (!(
               var10000 instanceof llIlllllllllllIlIIlIIIIlllIlllIIlIlllllIllIIIllIIlllIlIIlIlIlIlIIllllllIlllIIIlIlIllI.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI
            )) {
               return false;
            }

            var10000 = var1;
         }

         llIlllllllllllIlIIlIIIIlllIlllIIlIlllllIllIIIllIIlllIlIIlIlIlIlIIllllllIlllIIIlIlIllI.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI var3 = (llIlllllllllllIlIIlIIIIlllIlllIIlIlllllIllIIIllIIlllIlIIlIlIlIlIIllllllIlllIIIlIlIllI.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI)var10000;
         int var4 = ((Intrinsics.areEqual(
            this.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII,
            var3.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII
         )) ? 1 : 0);
         if (var2 != null) {
            if (var4 == 0) {
               return false;
            }

            var4 = Double.compare(
               this.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl,
               var3.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl
            );
         }

         if (var2 != null) {
            if (var4 != 0) {
               return false;
            }

            var4 = Double.compare(
               this.lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI,
               var3.lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI
            );
         }

         if (var2 != null) {
            if (var4 != 0) {
               return false;
            }

            var4 = Double.compare(
               this.IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII,
               var3.IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII
            );
         }

         if (var2 != null) {
            if (var4 != 0) {
               return false;
            }

            var4 = Double.compare(
               this.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI,
               var3.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI
            );
         }

         if (var2 != null) {
            if (var4 != 0) {
               return false;
            }

            var4 = ((Intrinsics.areEqual(
               this.IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll,
               var3.IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll
            )) ? 1 : 0);
         }

         if (var2 != null) {
            if (var4 == 0) {
               return false;
            }

            var4 = this.lIlIIllIIIIIIIIlIllIllIllIIIlIlllIlIlIllIlIIlllIllIIIllllllIlIlIIlIIIllIIIlIIlIIIIlll;
         }

         label114: {
            int var10001 = var3.lIlIIllIIIIIIIIlIllIllIllIIIlIlllIlIlIllIlIIlllIllIIIllllllIlIlIIlIIIllIIIlIIlIIIIlll;
            if (var2 != null) {
               if (var4 != var3.lIlIIllIIIIIIIIlIllIllIllIIIlIlllIlIlIllIlIIlllIllIIIllllllIlIlIIlIIIllIIIlIIlIIIIlll) {
                  return false;
               }

               var4 = ((this.IlIIlllIllIIlIlllIlIIlIIlIIIlllIIIllIlIllllllIlllIIIIIIlIlIIIIllIIlllIIlIlIIIIlllllII) ? 1 : 0);
               if (var2 == null) {
                  break label114;
               }

               var10001 = ((var3.IlIIlllIllIIlIlllIlIIlIIlIIIlllIIIllIlIllllllIlllIIIIIIlIlIIIIllIIlllIIlIlIIIIlllllII) ? 1 : 0);
            }

            if (var4 != var10001) {
               return false;
            }

            var4 = Double.compare(
               this.llIllIllIllllllIllIlIIIlIllIIlIlIllIllIllIIIllIIlIlIIIllllllllIllIlllllIlIIlIlIlllllI,
               var3.llIllIllIllllllIllIlIIIlIllIIlIlIllIllIllIIIllIIlIlIIIllllllllIllIlllllIlIIlIlIlllllI
            );
         }

         if (var2 != null) {
            if (var4 != 0) {
               return false;
            }

            var4 = this.lIIIIIIlllIlllllIlllIllIIIlIlllIllIlIllIIIlllIlIllIlIllllllIIlIIlIlllIIIlIIIlIIlIlIIl;
         }

         int var5 = var3.lIIIIIIlllIlllllIlllIllIIIlIlllIllIlIllIIIlllIlIllIlIllllllIIlIIlIlllIIIlIIIlIIlIlIIl;
         if (var2 != null) {
            if (var4 != var3.lIIIIIIlllIlllllIlllIllIIIlIlllIllIlIllIIIlllIlIllIlIllllllIIlIIlIlllIIIlIIIlIIlIlIIl) {
               return false;
            }

            var4 = this.lllIlIIIIIllIIIIlllIlllIIIlllIllllIIIlIIlIlIIlllIIIIIlIllIlIlIlllIlIIlllIIlIlIIlllIlI;
            if (var2 == null) {
               return (boolean)(this.lllIlIIIIIllIIIIlllIlllIIIlllIllllIIIlIIlIlIIlllIIIIIlIllIlIlIlllIlIIlllIIlIlIIlllIlI != 0);
            }

            var5 = var3.lllIlIIIIIllIIIIlllIlllIIIlllIllllIIIlIIlIlIIlllIIIIIlIllIlIlIlllIlIIlllIIlIlIIlllIlI;
         }

         return !(var4 != var5);
      }

      // $VF: Irreducible bytecode was duplicated to produce valid code
      static {
      char[] var20 = null; // PX-FIX
   pxClinit: {
         String[] var5 = new String[17];
         int var3 = 0;
         String var2 = "\u0096O¹\u0080[\u0091\u0089@Ê\u0085Ï\u009d(\u0012{\u0002<\u000b\u0013MáÀÒÏL\b7\bþ\u0007Ü.ö¥f\u0019 \u0004åÇ©l\u0011Ê\u00124\"&à\\ÎqÞk(Sº\u001b\u0000ö\u0015V3ç`òm\u0092\u0018{\u0088ýþµÑ\u0083æk¯\u001c\bÑ\u000f»ç\t\u0081ó(²\u0083}£ö\u009d\u007fWÀ\u000byß¬\u0092{\u0085yA\u0091!*\u00157~\u008f²ÜI\r~²õfl\u001dA²<¨\u001fzu\u0090\u0007'\u0093\u009d0\u0094\u0081\u000f\u0007\u0003\u0081\u0019r\u0004É\u001d\fËp\u0004u,yü\u0095ìì²_\f¦\u0006² \u0084¹\rÍ\u0083²\u008fa\u0012©\u0011^L¦ã\u0006«\tÍ\u0087¬\u000fh6\"/\u009b\u000eáÎS´\u008d\u0096·\u0018Z\nO,\u0098í";
         int var4 = "\u0096O¹\u0080[\u0091\u0089@Ê\u0085Ï\u009d(\u0012{\u0002<\u000b\u0013MáÀÒÏL\b7\bþ\u0007Ü.ö¥f\u0019 \u0004åÇ©l\u0011Ê\u00124\"&à\\ÎqÞk(Sº\u001b\u0000ö\u0015V3ç`òm\u0092\u0018{\u0088ýþµÑ\u0083æk¯\u001c\bÑ\u000f»ç\t\u0081ó(²\u0083}£ö\u009d\u007fWÀ\u000byß¬\u0092{\u0085yA\u0091!*\u00157~\u008f²ÜI\r~²õfl\u001dA²<¨\u001fzu\u0090\u0007'\u0093\u009d0\u0094\u0081\u000f\u0007\u0003\u0081\u0019r\u0004É\u001d\fËp\u0004u,yü\u0095ìì²_\f¦\u0006² \u0084¹\rÍ\u0083²\u008fa\u0012©\u0011^L¦ã\u0006«\tÍ\u0087¬\u000fh6\"/\u009b\u000eáÎS´\u008d\u0096·\u0018Z\nO,\u0098í"
            .length();
         char var1 = 17;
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
                        case 0 -> 108;
                        case 1 -> 34;
                        case 2 -> 62;
                        case 3 -> 123;
                        case 4 -> 16;
                        case 5 -> 57;
                        default -> 61;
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
                        b = new String[17];
                        IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl = new llIlllllllllllIlIIlIIIIlllIlllIIlIlllllIllIIIllIIlllIlIIlIlIlIlIIllllllIlllIIIlIlIllI.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll(null);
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

                     var2 = "z¶FÚÏ^uÝ¥\u008d©\u0003°Õ\u0004¹ÁHÆ";
                     var4 = "z¶FÚÏ^uÝ¥\u008d©\u0003°Õ\u0004¹ÁHÆ".length();
                     var1 = 14;
                     var8 = -1;
               }

               var10000 = 112;
               var10001 = var2.substring(++var8, var8 + var1);
               var10002 = 0;
            }
         }
      }
}

      private static String a(int var0, int var1) {
         int var2 = (var0 ^ 20413) & 65535;
         if (b[var2] == null) {
            char[] var3 = a[var2].toCharArray();

            short var4 = switch (var3[0] & 0xFF) {
               case 0 -> 42;
               case 1 -> 4;
               case 2 -> 119;
               case 3 -> 126;
               case 4 -> 168;
               case 5 -> 72;
               case 6 -> 128;
               case 7 -> 165;
               case 8 -> 182;
               case 9 -> 34;
               case 10 -> 47;
               case 11 -> 6;
               case 12 -> 191;
               case 13 -> 33;
               case 14 -> 229;
               case 15 -> 18;
               case 16 -> 227;
               case 17 -> 91;
               case 18 -> 108;
               case 19 -> 161;
               case 20 -> 90;
               case 21 -> 192;
               case 22 -> 187;
               case 23 -> 224;
               case 24 -> 95;
               case 25 -> 88;
               case 26 -> 105;
               case 27 -> 127;
               case 28 -> 53;
               case 29 -> 122;
               case 30 -> 112;
               case 31 -> 64;
               case 32 -> 247;
               case 33 -> 70;
               case 34 -> 20;
               case 35 -> 139;
               case 36 -> 188;
               case 37 -> 190;
               case 38 -> 106;
               case 39 -> 228;
               case 40 -> 240;
               case 41 -> 55;
               case 42 -> 217;
               case 43 -> 244;
               case 44 -> 145;
               case 45 -> 159;
               case 46 -> 230;
               case 47 -> 31;
               case 48 -> 200;
               case 49 -> 215;
               case 50 -> 58;
               case 51 -> 214;
               case 52 -> 101;
               case 53 -> 40;
               case 54 -> 212;
               case 55 -> 41;
               case 56 -> 123;
               case 57 -> 117;
               case 58 -> 1;
               case 59 -> 153;
               case 60 -> 148;
               case 61 -> 107;
               case 62 -> 246;
               case 63 -> 206;
               case 64 -> 183;
               case 65 -> 169;
               case 66 -> 216;
               case 67 -> 85;
               case 68 -> 167;
               case 69 -> 23;
               case 70 -> 15;
               case 71 -> 198;
               case 72 -> 241;
               case 73 -> 220;
               case 74 -> 51;
               case 75 -> 221;
               case 76 -> 30;
               case 77 -> 43;
               case 78 -> 59;
               case 79 -> 14;
               case 80 -> 163;
               case 81 -> 179;
               case 82 -> 75;
               case 83 -> 5;
               case 84 -> 140;
               case 85 -> 152;
               case 86 -> 249;
               case 87 -> 243;
               case 88 -> 54;
               case 89 -> 98;
               case 90 -> 46;
               case 91 -> 97;
               case 92 -> 48;
               case 93 -> 63;
               case 94 -> 209;
               case 95 -> 103;
               case 96 -> 80;
               case 97 -> 45;
               case 98 -> 210;
               case 99 -> 114;
               case 100 -> 151;
               case 101 -> 83;
               case 102 -> 77;
               case 103 -> 203;
               case 104 -> 162;
               case 105 -> 44;
               case 106 -> 49;
               case 107 -> 208;
               case 108 -> 120;
               case 109 -> 36;
               case 110 -> 147;
               case 111 -> 27;
               case 112 -> 16;
               case 113 -> 196;
               case 114 -> 213;
               case 115 -> 160;
               case 116 -> 181;
               case 117 -> 180;
               case 118 -> 231;
               case 119 -> 233;
               case 120 -> 202;
               case 121 -> 157;
               case 122 -> 239;
               case 123 -> 68;
               case 124 -> 248;
               case 125 -> 131;
               case 126 -> 137;
               case 127 -> 118;
               case 128 -> 71;
               case 129 -> 129;
               case 130 -> 135;
               case 131 -> 158;
               case 132 -> 115;
               case 133 -> 144;
               case 134 -> 96;
               case 135 -> 154;
               case 136 -> 74;
               case 137 -> 66;
               case 138 -> 21;
               case 139 -> 104;
               case 140 -> 130;
               case 141 -> 100;
               case 142 -> 219;
               case 143 -> 89;
               case 144 -> 65;
               case 145 -> 204;
               case 146 -> 178;
               case 147 -> 236;
               case 148 -> 24;
               case 149 -> 11;
               case 150 -> 194;
               case 151 -> 78;
               case 152 -> 173;
               case 153 -> 2;
               case 154 -> 155;
               case 155 -> 146;
               case 156 -> 76;
               case 157 -> 197;
               case 158 -> 226;
               case 159 -> 57;
               case 160 -> 116;
               case 161 -> 56;
               case 162 -> 222;
               case 163 -> 94;
               case 164 -> 12;
               case 165 -> 32;
               case 166 -> 29;
               case 167 -> 195;
               case 168 -> 218;
               case 169 -> 254;
               case 170 -> 125;
               case 171 -> 245;
               case 172 -> 174;
               case 173 -> 143;
               case 174 -> 86;
               case 175 -> 87;
               case 176 -> 110;
               case 177 -> 37;
               case 178 -> 176;
               case 179 -> 207;
               case 180 -> 164;
               case 181 -> 52;
               case 182 -> 189;
               case 183 -> 177;
               case 184 -> 124;
               case 185 -> 7;
               case 186 -> 199;
               case 187 -> 193;
               case 188 -> 175;
               case 189 -> 79;
               case 190 -> 99;
               case 191 -> 132;
               case 192 -> 134;
               case 193 -> 113;
               case 194 -> 172;
               case 195 -> 39;
               case 196 -> 141;
               case 197 -> 205;
               case 198 -> 92;
               case 199 -> 170;
               case 200 -> 121;
               case 201 -> 253;
               case 202 -> 102;
               case 203 -> 73;
               case 204 -> 84;
               case 205 -> 25;
               case 206 -> 133;
               case 207 -> 156;
               case 208 -> 252;
               case 209 -> 17;
               case 210 -> 242;
               case 211 -> 251;
               case 212 -> 3;
               case 213 -> 8;
               case 214 -> 238;
               case 215 -> 166;
               case 216 -> 69;
               case 217 -> 201;
               case 218 -> 62;
               case 219 -> 232;
               case 220 -> 0;
               case 221 -> 22;
               case 222 -> 142;
               case 223 -> 9;
               case 224 -> 184;
               case 225 -> 225;
               case 226 -> 138;
               case 227 -> 109;
               case 228 -> 93;
               case 229 -> 171;
               case 230 -> 38;
               case 231 -> 136;
               case 232 -> 13;
               case 233 -> 19;
               case 234 -> 26;
               case 235 -> 28;
               case 236 -> 149;
               case 237 -> 111;
               case 238 -> 255;
               case 239 -> 185;
               case 240 -> 67;
               case 241 -> 186;
               case 242 -> 234;
               case 243 -> 82;
               case 244 -> 10;
               case 245 -> 61;
               case 246 -> 35;
               case 247 -> 211;
               case 248 -> 237;
               case 249 -> 235;
               case 250 -> 223;
               case 251 -> 50;
               case 252 -> 150;
               case 253 -> 60;
               case 254 -> 250;
               default -> 81;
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

      public static final class IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll {
         private IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll() {
            super();
         }

         @NotNull
         public final KSerializer<llIlllllllllllIlIIlIIIIlllIlllIIlIlllllIllIIIllIIlllIlIIlIlIlIlIIllllllIlllIIIlIlIllI.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI> a() {
            return (KSerializer<llIlllllllllllIlIIlIIIIlllIlllIIlIlllllIllIIIllIIlllIlIIlIlIlIlIIllllllIlllIIIlIlIllI.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI>)(Object)llIlllllllllllIlIIlIIIIlllIlllIIlIlllllIllIIIllIIlllIlIIlIlIlIlIIllllllIlllIIIlIlIllI.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl;
         }

         public IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll(
            kotlin.jvm.internal.DefaultConstructorMarker marker
         ) {
            this();
         }
      }

      public static final class llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll
         implements GeneratedSerializer {
         public static llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl;
         private static SerialDescriptor lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII;

         private llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll() {
         }

         public final void a(@NotNull Encoder var1, @NotNull IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI var2) {
            Intrinsics.checkNotNullParameter(var1, null);
            Intrinsics.checkNotNullParameter(var2, null);
            SerialDescriptor var3 = lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII;
            CompositeEncoder var4 = var1.beginStructure(var3);
            IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.a(var2, var4, var3);
            var4.endStructure(var3);
         }

         @NotNull
         public final IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI a(@NotNull Decoder var1) {
            Intrinsics.checkNotNullParameter(var1, null);
            int[] guard = IIlIIIIlIIIIlllllIlIIlIIllIIlIIllllIlllIlIIlIIlIllIIIIlIlIllIlIIlIlIlIIlIIIIlllIIlIIl.c();
            SerialDescriptor var2 = lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII;
            int var3 = 0;
            String var4 = null;
            double var5 = 0.0;
            double var6 = 0.0;
            double var7 = 0.0;
            double var8 = 0.0;
            String var9 = null;
            int var10 = 0;
            boolean var11 = false;
            double var12 = 0.0;
            int var13 = 0;
            int var14 = 0;
            CompositeDecoder var15 = var1.beginStructure(var2);

            boolean sequential;
            // The outer handler also covers the first handler's rethrow.
            try {
               try {
                  sequential = guard == null || var15.decodeSequentially();
               } catch (UnknownFieldException first) {
                  throw a(first);
               }
            } catch (UnknownFieldException second) {
               throw a(second);
            }

            if (sequential) {
               var4 = var15.decodeStringElement(var2, 0);
               var3 |= 1;
               var5 = var15.decodeDoubleElement(var2, 1);
               var3 |= 2;
               var6 = var15.decodeDoubleElement(var2, 2);
               var3 |= 4;
               var7 = var15.decodeDoubleElement(var2, 3);
               var3 |= 8;
               var8 = var15.decodeDoubleElement(var2, 4);
               var3 |= 16;
               var9 = var15.decodeStringElement(var2, 5);
               var3 |= 32;
               var10 = var15.decodeIntElement(var2, 6);
               var3 |= 64;
               var11 = var15.decodeBooleanElement(var2, 7);
               var3 |= 128;
               var12 = var15.decodeDoubleElement(var2, 8);
               var3 |= 256;
               var13 = var15.decodeIntElement(var2, 9);
               var3 |= 512;
               var14 = var15.decodeIntElement(var2, 10);
               var3 |= 1024;
            }

            boolean reading = true;
            while (true) {
               try {
                  if (sequential && guard != null || !reading) {
                     break;
                  }
               } catch (UnknownFieldException boundary) {
                  throw a(boundary);
               }

               int var16 = var15.decodeElementIndex(var2);
               // Only dispatch lies in the final protected range. Field reads and unknown-index failure lie outside it.
               unknown: {
                  field10: {
                     field9: {
                        field8: {
                           field7: {
                              field6: {
                                 field5: {
                                    field4: {
                                       field3: {
                                          field2: {
                                             field1: {
                                                field0: {
                                                   try {
                                                      int index;
                                                      try {
                                                         index = guard == null ? -1 : var16;
                                                      } catch (UnknownFieldException beforeSwitch) {
                                                         throw a(beforeSwitch);
                                                      }
                                                      switch (index) {
                                                         case -1:
                                                            reading = false;
                                                            continue;
                                                         case 0: break field0;
                                                         case 1: break field1;
                                                         case 2: break field2;
                                                         case 3: break field3;
                                                         case 4: break field4;
                                                         case 5: break field5;
                                                         case 6: break field6;
                                                         case 7: break field7;
                                                         case 8: break field8;
                                                         case 9: break field9;
                                                         case 10: break field10;
                                                         default: break unknown;
                                                      }
                                                   } catch (UnknownFieldException dispatch) {
                                                      throw a(dispatch);
                                                   }
                                                }
                                                var4 = var15.decodeStringElement(var2, 0);
                                                var3 |= 1;
                                                continue;
                                             }
                                             var5 = var15.decodeDoubleElement(var2, 1);
                                             var3 |= 2;
                                             continue;
                                          }
                                          var6 = var15.decodeDoubleElement(var2, 2);
                                          var3 |= 4;
                                          continue;
                                       }
                                       var7 = var15.decodeDoubleElement(var2, 3);
                                       var3 |= 8;
                                       continue;
                                    }
                                    var8 = var15.decodeDoubleElement(var2, 4);
                                    var3 |= 16;
                                    continue;
                                 }
                                 var9 = var15.decodeStringElement(var2, 5);
                                 var3 |= 32;
                                 continue;
                              }
                              var10 = var15.decodeIntElement(var2, 6);
                              var3 |= 64;
                              continue;
                           }
                           var11 = var15.decodeBooleanElement(var2, 7);
                           var3 |= 128;
                           continue;
                        }
                        var12 = var15.decodeDoubleElement(var2, 8);
                        var3 |= 256;
                        continue;
                     }
                     var13 = var15.decodeIntElement(var2, 9);
                     var3 |= 512;
                     continue;
                  }
                  var14 = var15.decodeIntElement(var2, 10);
                  var3 |= 1024;
                  continue;
               }
               throw new UnknownFieldException(var16);
            }

            if (guard != null) {
               var15.endStructure(var2);
            }
            return new IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI(
               var3, var4, var5, var6, var7, var8, var9, var10, var11, var12, var13, var14, (SerializationConstructorMarker)null
            );
         }

         @NotNull
         public final SerialDescriptor getDescriptor() {
            return lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII;
         }

         @NotNull
         public final KSerializer<?>[] childSerializers() {
            return new KSerializer[]{
               StringSerializer.INSTANCE,
               DoubleSerializer.INSTANCE,
               DoubleSerializer.INSTANCE,
               DoubleSerializer.INSTANCE,
               DoubleSerializer.INSTANCE,
               StringSerializer.INSTANCE,
               IntSerializer.INSTANCE,
               BooleanSerializer.INSTANCE,
               DoubleSerializer.INSTANCE,
               IntSerializer.INSTANCE,
               IntSerializer.INSTANCE
            };
         }

         @NotNull
         public KSerializer<?>[] typeParametersSerializers() {
            return GeneratedSerializer.super.typeParametersSerializers();
         }

         @Override
         public void serialize(@NotNull Encoder var1, Object var2) {
            this.a(var1, (IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI)var2);
         }

         @NotNull
         @Override
         public Object deserialize(@NotNull Decoder var1) {
            return this.a(var1);
         }

         private static UnknownFieldException a(UnknownFieldException exception) {
            return exception;
         }

         static {
            IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl = new llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll();
            PluginGeneratedSerialDescriptor var0 = new PluginGeneratedSerialDescriptor(
               "MiningDataCache",
               (GeneratedSerializer)IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl,
               11
            );
            var0.addElement("uuid", false);
            var0.addElement("miningSpeed", false);
            var0.addElement("professional", false);
            var0.addElement("strongArm", false);
            var0.addElement("eagerAdventurer", false);
            var0.addElement("abilityType", false);
            var0.addElement("hotmLevel", false);
            var0.addElement("cotm", false);
            var0.addElement("coldResistance", false);
            var0.addElement("greatExplorerLevel", false);
            var0.addElement("efficientMiner", false);
            lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII = (SerialDescriptor)var0;
         }
      }
   }

   public static final class llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll {
        // PX-FIX RC4-46: masked default-arg constructor restored from jar bytecode (descriptor (Ljava/lang/String;DDDDLme/octo/client/utils/lIIllIlIIllIIIlIIlIIlIIllIIllIIIllIIIlIlIIlIlIlIlIlIllIllIlIIlIIIllIlIIIlIIlIIlIIIlII$IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI;IZDIIILkotlin/jvm/internal/DefaultConstructorMarker;)V)
        public llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll(java.lang.String p1, double p2, double p3, double p4, double p5, me.octo.client.utils.lIIllIlIIllIIIlIIlIIlIIllIIllIIIllIIIlIlIIlIlIlIlIlIllIllIlIIlIIIllIlIIIlIIlIIlIIIlII.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI p6, int p7, boolean p8, double p9, int p10, int p11, int mask, kotlin.jvm.internal.DefaultConstructorMarker marker) {
      if ((mask & 1) != 0) { p1 = ""; }
      if ((mask & 2) != 0) { p2 = 0D; }
      if ((mask & 4) != 0) { p3 = 0D; }
      if ((mask & 8) != 0) { p4 = 0D; }
      if ((mask & 16) != 0) { p5 = 0D; }
      if ((mask & 32) != 0) { p6 = me.octo.client.utils.lIIllIlIIllIIIlIIlIIlIIllIIllIIIllIIIlIlIIlIlIlIlIlIllIllIlIIlIIIllIlIIIlIIlIIlIIIlII.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.IlIIlllIllIIlIlllIlIIlIIlIIIlllIIIllIlIllllllIlllIIIIIIlIlIIIIllIIlllIIlIlIIIIlllllII; }
      if ((mask & 64) != 0) { p7 = 10; }
      if ((mask & 128) != 0) { p8 = false; }
      if ((mask & 256) != 0) { p9 = 0D; }
      if ((mask & 512) != 0) { p10 = 0; }
      if ((mask & 1024) != 0) { p11 = 0; }
      this(p1, p2, p3, p4, p5, p6, p7, p8, p9, p10, p11);
        }
        // PX-FIX RC4-46: Kotlin default-args bridge restored from jar bytecode (descriptor (Lme/octo/client/utils/llIlllllllllllIlIIlIIIIlllIlllIIlIlllllIllIIIllIIlllIlIIlIlIlIlIIllllllIlllIIIlIlIllI$llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll;Ljava/lang/String;DDDDLme/octo/client/utils/lIIllIlIIllIIIlIIlIIlIIllIIllIIIllIIIlIlIIlIlIlIlIlIllIllIlIIlIIIllIlIIIlIIlIIlIIIlII$IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI;IZDIIILjava/lang/Object;)Lme/octo/client/utils/llIlllllllllllIlIIlIIIIlllIlllIIlIlllllIllIIIllIIlllIlIIlIlIlIlIIllllllIlllIIIlIlIllI$llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll;)
        public static llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll a(llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll self, java.lang.String p1, double p2, double p3, double p4, double p5, me.octo.client.utils.lIIllIlIIllIIIlIIlIIlIIllIIllIIIllIIIlIlIIlIlIlIlIlIllIllIlIIlIIIllIlIIIlIIlIIlIIIlII.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI p6, int p7, boolean p8, double p9, int p10, int p11, int mask, java.lang.Object marker) {
         if (IIlIIIIlIIIIlllllIlIIlIIllIIlIIllllIlllIlIIlIIlIllIIIIlIlIllIlIIlIlIlIIlIIIIlllIIlIIl.c() == null) {
            // Offsets 11→26→…→199→211 store mask bit 0 as efficientMiner.
            p11 = mask & 1;
         } else {
            if ((mask & 1) != 0) { p1 = self.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl; }
            if ((mask & 2) != 0) { p2 = self.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII; }
            if ((mask & 4) != 0) { p3 = self.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl; }
            if ((mask & 8) != 0) { p4 = self.lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI; }
            if ((mask & 16) != 0) { p5 = self.IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII; }
            if ((mask & 32) != 0) { p6 = self.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI; }
            if ((mask & 64) != 0) { p7 = self.IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll; }
            if ((mask & 128) != 0) { p8 = self.lIlIIllIIIIIIIIlIllIllIllIIIlIlllIlIlIllIlIIlllIllIIIllllllIlIlIIlIIIllIIIlIIlIIIIlll; }
            if ((mask & 256) != 0) { p9 = self.IlIIlllIllIIlIlllIlIIlIIlIIIlllIIIllIlIllllllIlllIIIIIIlIlIIIIllIIlllIIlIlIIIIlllllII; }
            if ((mask & 512) != 0) { p10 = self.llIllIllIllllllIllIlIIIlIllIIlIlIllIllIllIIIllIIlIlIIIllllllllIllIlllllIlIIlIlIlllllI; }
            if ((mask & 1024) != 0) { p11 = self.lIIIIIIlllIlllllIlllIllIIIlIlllIllIlIllIIIlllIlIllIlIllllllIIlIIlIlllIIIlIIIlIIlIlIIl; }
         }
         return self.a(p1, p2, p3, p4, p5, p6, p7, p8, p9, p10, p11);
        }

      @NotNull
      private String IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl;
      private double lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII;
      private double IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl;
      private double lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI;
      private double IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII;
      @NotNull
      private lIIllIlIIllIIIlIIlIIlIIllIIllIIIllIIIlIlIIlIlIlIlIlIllIllIlIIlIIIllIlIIIlIIlIIlIIIlII.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI;
      private int IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll;
      private boolean lIlIIllIIIIIIIIlIllIllIllIIIlIlllIlIlIllIlIIlllIllIIIllllllIlIlIIlIIIllIIIlIIlIIIIlll;
      private double IlIIlllIllIIlIlllIlIIlIIlIIIlllIIIllIlIllllllIlllIIIIIIlIlIIIIllIIlllIIlIlIIIIlllllII;
      private int llIllIllIllllllIllIlIIIlIllIIlIlIllIllIllIIIllIIlIlIIIllllllllIllIlllllIlIIlIlIlllllI;
      private int lIIIIIIlllIlllllIlllIllIIIlIlllIllIlIllIIIlllIlIllIlIllllllIIlIIlIlllIIIlIIIlIIlIlIIl;
      private static String[] a;
      private static String[] b;

      public llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll(
         @NotNull String var1,
         double var2,
         double var4,
         double var6,
         double var8,
         @NotNull lIIllIlIIllIIIlIIlIIlIIllIIllIIIllIIIlIlIIlIlIlIlIlIllIllIlIIlIIIllIlIIIlIIlIIlIIIlII.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI var10,
         int var11,
         boolean var12,
         double var13,
         int var15,
         int var16
      ) {
         short var10001 = 10984;
         short var10002 = -23126;
         Intrinsics.checkNotNullParameter(var1, "uuid");
         var10001 = 10980;
         var10002 = -32088;
         Intrinsics.checkNotNullParameter(var10, "abilityType");
         super();
         this.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl = var1;
         this.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII = var2;
         this.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl = var4;
         this.lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI = var6;
         this.IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII = var8;
         this.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI = var10;
         this.IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll = var11;
         this.lIlIIllIIIIIIIIlIllIllIllIIIlIlllIlIlIllIlIIlllIllIIIllllllIlIlIIlIIIllIIIlIIlIIIIlll = var12;
         this.IlIIlllIllIIlIlllIlIIlIIlIIIlllIIIllIlIllllllIlllIIIIIIlIlIIIIllIIlllIIlIlIIIIlllllII = var13;
         this.llIllIllIllllllIllIlIIIlIllIIlIlIllIllIllIIIllIIlIlIIIllllllllIllIlllllIlIIlIlIlllllI = var15;
         this.lIIIIIIlllIlllllIlllIllIIIlIlllIllIlIllIIIlllIlIllIlIllllllIIlIIlIlllIIIlIIIlIIlIlIIl = var16;
      }

      @NotNull
      public final String a() {
         return this.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl;
      }

      public final void a(@NotNull String var1) {
         short var10001 = 10981;
         short var10002 = -5696;
         Intrinsics.checkNotNullParameter(var1, "<set-?>");
         this.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl = var1;
      }

      public final double b() {
         return this.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII;
      }

      public final void a(double var1) {
         this.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII = var1;
      }

      public final double c() {
         return this.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl;
      }

      public final void b(double var1) {
         this.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl = var1;
      }

      public final double d() {
         return this.lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI;
      }

      public final void c(double var1) {
         this.lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI = var1;
      }

      public final double e() {
         return this.IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII;
      }

      public final void d(double var1) {
         this.IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII = var1;
      }

      @NotNull
      public final lIIllIlIIllIIIlIIlIIlIIllIIllIIIllIIIlIlIIlIlIlIlIlIllIllIlIIlIIIllIlIIIlIIlIIlIIIlII.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI f() {
         return this.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI;
      }

      public final void a(
         @NotNull lIIllIlIIllIIIlIIlIIlIIllIIllIIIllIIIlIlIIlIlIlIlIlIllIllIlIIlIIIllIlIIIlIIlIIlIIIlII.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI var1
      ) {
         short var10001 = 11000;
         short var10002 = 13681;
         Intrinsics.checkNotNullParameter(var1, "<set-?>");
         this.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI = var1;
      }

      public final int g() {
         return this.IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll;
      }

      public final void a(int var1) {
         this.IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll = var1;
      }

      public final boolean h() {
         return this.lIlIIllIIIIIIIIlIllIllIllIIIlIlllIlIlIllIlIIlllIllIIIllllllIlIlIIlIIIllIIIlIIlIIIIlll;
      }

      public final void a(boolean var1) {
         this.lIlIIllIIIIIIIIlIllIllIllIIIlIlllIlIlIllIlIIlllIllIIIllllllIlIlIIlIIIllIIIlIIlIIIIlll = var1;
      }

      public final double i() {
         return this.IlIIlllIllIIlIlllIlIIlIIlIIIlllIIIllIlIllllllIlllIIIIIIlIlIIIIllIIlllIIlIlIIIIlllllII;
      }

      public final void e(double var1) {
         this.IlIIlllIllIIlIlllIlIIlIIlIIIlllIIIllIlIllllllIlllIIIIIIlIlIIIIllIIlllIIlIlIIIIlllllII = var1;
      }

      public final int j() {
         return this.llIllIllIllllllIllIlIIIlIllIIlIlIllIllIllIIIllIIlIlIIIllllllllIllIlllllIlIIlIlIlllllI;
      }

      public final void b(int var1) {
         this.llIllIllIllllllIllIlIIIlIllIIlIlIllIllIllIIIllIIlIlIIIllllllllIllIlllllIlIIlIlIlllllI = var1;
      }

      public final int k() {
         return this.lIIIIIIlllIlllllIlllIllIIIlIlllIllIlIllIIIlllIlIllIlIllllllIIlIIlIlllIIIlIIIlIIlIlIIl;
      }

      public final void c(int var1) {
         this.lIIIIIIlllIlllllIlllIllIIIlIlllIllIlIllIIIlllIlIllIlIllllllIIlIIlIlllIIIlIIIlIIlIlIIl = var1;
      }

      @NotNull
      public final String l() {
         return this.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl;
      }

      public final double m() {
         return this.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII;
      }

      public final double n() {
         return this.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl;
      }

      public final double o() {
         return this.lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI;
      }

      public final double p() {
         return this.IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII;
      }

      @NotNull
      public final lIIllIlIIllIIIlIIlIIlIIllIIllIIIllIIIlIlIIlIlIlIlIlIllIllIlIIlIIIllIlIIIlIIlIIlIIIlII.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI q() {
         return this.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI;
      }

      public final int r() {
         return this.IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll;
      }

      public final boolean s() {
         return this.lIlIIllIIIIIIIIlIllIllIllIIIlIlllIlIlIllIlIIlllIllIIIllllllIlIlIIlIIIllIIIlIIlIIIIlll;
      }

      public final double t() {
         return this.IlIIlllIllIIlIlllIlIIlIIlIIIlllIIIllIlIllllllIlllIIIIIIlIlIIIIllIIlllIIlIlIIIIlllllII;
      }

      public final int u() {
         return this.llIllIllIllllllIllIlIIIlIllIIlIlIllIllIllIIIllIIlIlIIIllllllllIllIlllllIlIIlIlIlllllI;
      }

      public final int v() {
         return this.lIIIIIIlllIlllllIlllIllIIIlIlllIllIlIllIIIlllIlIllIlIllllllIIlIIlIlllIIIlIIIlIIlIlIIl;
      }

      @NotNull
      public final llIlllllllllllIlIIlIIIIlllIlllIIlIlllllIllIIIllIIlllIlIIlIlIlIlIIllllllIlllIIIlIlIllI.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll a(
         @NotNull String var1,
         double var2,
         double var4,
         double var6,
         double var8,
         @NotNull lIIllIlIIllIIIlIIlIIlIIllIIllIIIllIIIlIlIIlIlIlIlIlIllIllIlIIlIIIllIlIIIlIIlIIlIIIlII.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI var10,
         int var11,
         boolean var12,
         double var13,
         int var15,
         int var16
      ) {
      Object llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll = null; // PX-FIX
         short var10001 = 10986;
         short var10002 = 2324;
         Intrinsics.checkNotNullParameter(var1, "uuid");
         var10001 = 10987;
         var10002 = 13191;
         Intrinsics.checkNotNullParameter(var10, "abilityType");
         return new llIlllllllllllIlIIlIIIIlllIlllIIlIlllllIllIIIllIIlllIlIIlIlIlIlIIllllllIlllIIIlIlIllI.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll(
            var1, var2, var4, var6, var8, var10, var11, var12, var13, var15, var16
         );
      }

      @NotNull
      @Override
      public String toString() {
         short var10000 = 10991;
         int var1 = this.lIIIIIIlllIlllllIlllIllIIIlIlllIllIlIllIIIlllIlIllIlIllllllIIlIIlIlllIIIlIIIlIIlIlIIl;
         int var2 = this.llIllIllIllllllIllIlIIIlIllIIlIlIllIllIllIIIllIIlIlIIIllllllllIllIlllllIlIIlIlIlllllI;
         double var3 = this.IlIIlllIllIIlIlllIlIIlIIlIIIlllIIIllIlIllllllIlllIIIIIIlIlIIIIllIIlllIIlIlIIIIlllllII;
         boolean var5 = this.lIlIIllIIIIIIIIlIllIllIllIIIlIlllIlIlIllIlIIlllIllIIIllllllIlIlIIlIIIllIIIlIIlIIIIlll;
         int var6 = this.IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll;
         lIIllIlIIllIIIlIIlIIlIIllIIllIIIllIIIlIlIIlIlIlIlIlIllIllIlIIlIIIllIlIIIlIIlIIlIIIlII.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI var7 = this.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI;
         double var8 = this.IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII;
         double var10 = this.lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI;
         double var12 = this.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl;
         double var14 = this.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII;
         String var16 = this.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl;
         short var10001 = -13650;
         short var10002 = 10990;
         short var10003 = 19473;
         short var10004 = 10983;
         short var10005 = 11310;
         short var10006 = 10978;
         short var10007 = 25133;
         short var10008 = 10977;
         short var10009 = 26669;
         short var10010 = 10979;
         short var10011 = -3560;
         short var10012 = 10989;
         short var10013 = -9139;
         short var10014 = 10985;
         short var10015 = -8508;
         short var10016 = 10982;
         short var10017 = 15143;
         short var10018 = 10976;
         short var10019 = -12451;
         short var10020 = 10988;
         short var10021 = -22059;
         return "MiningCache(uuid="
            + var16
            + ", miningSpeed="
            + var14
            + ", professional="
            + var12
            + ", strongArm="
            + var10
            + ", eagerAdventurer="
            + var8
            + ", abilityType="
            + var7
            + ", hotmLevel="
            + var6
            + ", cotm="
            + var5
            + ", coldResistance="
            + var3
            + ", greatExplorerLevel="
            + var2
            + ", efficientMiner="
            + var1
            + ")";
      }

      @Override
      public int hashCode() {
         int var1 = this.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.hashCode();
         var1 = var1 * 31 + Double.hashCode(this.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII);
         var1 = var1 * 31 + Double.hashCode(this.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl);
         var1 = var1 * 31 + Double.hashCode(this.lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI);
         var1 = var1 * 31 + Double.hashCode(this.IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII);
         var1 = var1 * 31 + this.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.hashCode();
         var1 = var1 * 31 + Integer.hashCode(this.IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll);
         var1 = var1 * 31 + Boolean.hashCode(this.lIlIIllIIIIIIIIlIllIllIllIIIlIlllIlIlIllIlIIlllIllIIIllllllIlIlIIlIIIllIIIlIIlIIIIlll);
         var1 = var1 * 31 + Double.hashCode(this.IlIIlllIllIIlIlllIlIIlIIlIIIlllIIIllIlIllllllIlllIIIIIIlIlIIIIllIIlllIIlIlIIIIlllllII);
         var1 = var1 * 31 + Integer.hashCode(this.llIllIllIllllllIllIlIIIlIllIIlIlIllIllIllIIIllIIlIlIIIllllllllIllIlllllIlIIlIlIlllllI);
         return var1 * 31 + Integer.hashCode(this.lIIIIIIlllIlllllIlllIllIIIlIlllIllIlIllIIIlllIlIllIlIllllllIIlIIlIlllIIIlIIIlIIlIlIIl);
      }

      @Override
      public boolean equals(@Nullable Object var1) {
         int[] var2 = IIlIIIIlIIIIlllllIlIIlIIllIIlIIllllIlllIlIIlIIlIllIIIIlIlIllIlIIlIlIlIIlIIIIlllIIlIIl.c();
         if (var2 == null) {
            // Offsets 6→16→29 select this. The UUID result reaches ifeq at 128.
            if (Intrinsics.areEqual(this.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl,
               this.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl)) {
               return false;
            }
            return this.IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll
               == this.IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll
               && Double.compare(this.IlIIlllIllIIlIlllIlIIlIIlIIIlllIIIllIlIllllllIlllIIIIIIlIlIIIIllIIlllIIlIlIIIIlllllII,
                  this.IlIIlllIllIIlIlllIlIIlIIlIIIlllIIIllIlIllllllIlllIIIIIIlIlIIIIllIIlllIIlIlIIIIlllllII)
                  == this.llIllIllIllllllIllIlIIIlIllIIlIlIllIllIllIIIllIIlIlIIIllllllllIllIlllllIlIIlIlIlllllI;
         }
         if (this == var1) {
            return true;
         }
         if (!(var1 instanceof llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll var3)) {
            return false;
         }
         if (!Intrinsics.areEqual(
            this.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl,
            var3.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl
         )) {
            return false;
         }
         if (Double.compare(
            this.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII,
            var3.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII
         ) != 0) {
            return false;
         }
         if (Double.compare(
            this.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl,
            var3.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl
         ) != 0) {
            return false;
         }
         if (Double.compare(
            this.lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI,
            var3.lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI
         ) != 0) {
            return false;
         }
         if (Double.compare(
            this.IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII,
            var3.IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII
         ) != 0) {
            return false;
         }
         if (this.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI
            != var3.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI) {
            return false;
         }
         if (this.IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll
            != var3.IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll) {
            return false;
         }
         if (this.lIlIIllIIIIIIIIlIllIllIllIIIlIlllIlIlIllIlIIlllIllIIIllllllIlIlIIlIIIllIIIlIIlIIIIlll
            != var3.lIlIIllIIIIIIIIlIllIllIllIIIlIlllIlIlIllIlIIlllIllIIIllllllIlIlIIlIIIllIIIlIIlIIIIlll) {
            return false;
         }
         if (Double.compare(
            this.IlIIlllIllIIlIlllIlIIlIIlIIIlllIIIllIlIllllllIlllIIIIIIlIlIIIIllIIlllIIlIlIIIIlllllII,
            var3.IlIIlllIllIIlIlllIlIIlIIlIIIlllIIIllIlIllllllIlllIIIIIIlIlIIIIllIIlllIIlIlIIIIlllllII
         ) != 0) {
            return false;
         }
         if (this.llIllIllIllllllIllIlIIIlIllIIlIlIllIllIllIIIllIIlIlIIIllllllllIllIlllllIlIIlIlIlllllI
            != var3.llIllIllIllllllIllIlIIIlIllIIlIlIllIllIllIIIllIIlIlIIIllllllllIllIlllllIlIIlIlIlllllI) {
            return false;
         }
         return this.lIIIIIIlllIlllllIlllIllIIIlIlllIllIlIllIIIlllIlIllIlIllllllIIlIIlIlllIIIlIIIlIIlIlIIl
            == var3.lIIIIIIlllIlllllIlllIllIIIlIlllIllIlIllIIIlllIlIllIlIllllllIIlIIlIlllIIIlIIIlIIlIlIIl;
      }

      public llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll() {
         this(null, 0.0, 0.0, 0.0, 0.0, null, 0, false, 0.0, 0, 0, 2047, null);
      }

      // $VF: Irreducible bytecode was duplicated to produce valid code
      static {
      char[] var20 = null; // PX-FIX
   pxClinit: {
         String[] var5 = new String[17];
         int var3 = 0;
         String var2 = "\u0095²\u0084À\u00071+h\u0007ï\u009dh\u0004\u008a½g!\u000b\u00adN\u0015¢\u0016S\u00adRÙ`!\u0011Ñ5rÍxè\u0094¦»zã8}ß\u0018is\f³\u00123 îy9\u001c×«\u0007\u0018\u000eW\"ª b»ÓÂÉ'Lf¶j\u0011h\u008c\u0003\u00954\u00034\u001c\u008d\"ò\u0090p\u0018*ÿ¸\u0015éKw\u0016\u0099\rÜ?ZþyW._\u001d-~?ú¡ù\u0012!Ül÷ºDü\u0096\u0084I4f©H+ô¯C\f!Æz¡¹37\u0015GßÅc\u000e\u001e\b\u008fnL\u001dö  >\u0012ðã\u000f\u000bé¼\u009dü\u0007\u0098\u008f+\u009dO©\u0007ÎÔ\u0083Ú\r\fE\u0011§»º\u0015\u00adÖTÁ¢\u001c\u0013*\u008c\u0083)õ\u0093";
         int var4 = "\u0095²\u0084À\u00071+h\u0007ï\u009dh\u0004\u008a½g!\u000b\u00adN\u0015¢\u0016S\u00adRÙ`!\u0011Ñ5rÍxè\u0094¦»zã8}ß\u0018is\f³\u00123 îy9\u001c×«\u0007\u0018\u000eW\"ª b»ÓÂÉ'Lf¶j\u0011h\u008c\u0003\u00954\u00034\u001c\u008d\"ò\u0090p\u0018*ÿ¸\u0015éKw\u0016\u0099\rÜ?ZþyW._\u001d-~?ú¡ù\u0012!Ül÷ºDü\u0096\u0084I4f©H+ô¯C\f!Æz¡¹37\u0015GßÅc\u000e\u001e\b\u008fnL\u001dö  >\u0012ðã\u000f\u000bé¼\u009dü\u0007\u0098\u008f+\u009dO©\u0007ÎÔ\u0083Ú\r\fE\u0011§»º\u0015\u00adÖTÁ¢\u001c\u0013*\u008c\u0083)õ\u0093"
            .length();
         char var1 = 4;
         int var8 = -1;

         label52:
         while (true) {
            byte var10000 = 18;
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
                        case 0 -> 70;
                        case 1 -> 122;
                        case 2 -> 28;
                        case 3 -> 54;
                        case 4 -> 74;
                        case 5 -> 4;
                        default -> 75;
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
                        b = new String[17];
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

                     var2 = "\u0086´Û¿¥iW4E ¥á\u0093÷Â\u0007Üó\u0097hÙ\f\u0089";
                     var4 = "\u0086´Û¿¥iW4E ¥á\u0093÷Â\u0007Üó\u0097hÙ\f\u0089".length();
                     var1 = 15;
                     var8 = -1;
               }

               var10000 = 107;
               var10001 = var2.substring(++var8, var8 + var1);
               var10002 = 0;
            }
         }
      }
}

      private static String a(int var0, int var1) {
         int var2 = (var0 ^ 10984) & 65535;
         if (b[var2] == null) {
            char[] var3 = a[var2].toCharArray();

            short var4 = switch (var3[0] & 0xFF) {
               case 0 -> 143;
               case 1 -> 196;
               case 2 -> 65;
               case 3 -> 226;
               case 4 -> 138;
               case 5 -> 85;
               case 6 -> 114;
               case 7 -> 116;
               case 8 -> 93;
               case 9 -> 10;
               case 10 -> 232;
               case 11 -> 98;
               case 12 -> 145;
               case 13 -> 124;
               case 14 -> 172;
               case 15 -> 76;
               case 16 -> 132;
               case 17 -> 73;
               case 18 -> 59;
               case 19 -> 156;
               case 20 -> 202;
               case 21 -> 50;
               case 22 -> 151;
               case 23 -> 9;
               case 24 -> 236;
               case 25 -> 69;
               case 26 -> 254;
               case 27 -> 235;
               case 28 -> 216;
               case 29 -> 79;
               case 30 -> 208;
               case 31 -> 184;
               case 32 -> 4;
               case 33 -> 247;
               case 34 -> 54;
               case 35 -> 190;
               case 36 -> 142;
               case 37 -> 253;
               case 38 -> 99;
               case 39 -> 170;
               case 40 -> 83;
               case 41 -> 100;
               case 42 -> 237;
               case 43 -> 219;
               case 44 -> 49;
               case 45 -> 191;
               case 46 -> 90;
               case 47 -> 23;
               case 48 -> 78;
               case 49 -> 223;
               case 50 -> 133;
               case 51 -> 14;
               case 52 -> 92;
               case 53 -> 182;
               case 54 -> 94;
               case 55 -> 66;
               case 56 -> 249;
               case 57 -> 95;
               case 58 -> 75;
               case 59 -> 193;
               case 60 -> 61;
               case 61 -> 185;
               case 62 -> 205;
               case 63 -> 63;
               case 64 -> 135;
               case 65 -> 194;
               case 66 -> 187;
               case 67 -> 248;
               case 68 -> 3;
               case 69 -> 42;
               case 70 -> 157;
               case 71 -> 179;
               case 72 -> 39;
               case 73 -> 128;
               case 74 -> 178;
               case 75 -> 144;
               case 76 -> 252;
               case 77 -> 244;
               case 78 -> 180;
               case 79 -> 136;
               case 80 -> 30;
               case 81 -> 41;
               case 82 -> 29;
               case 83 -> 127;
               case 84 -> 233;
               case 85 -> 82;
               case 86 -> 250;
               case 87 -> 175;
               case 88 -> 186;
               case 89 -> 18;
               case 90 -> 241;
               case 91 -> 101;
               case 92 -> 206;
               case 93 -> 35;
               case 94 -> 62;
               case 95 -> 217;
               case 96 -> 55;
               case 97 -> 119;
               case 98 -> 251;
               case 99 -> 201;
               case 100 -> 214;
               case 101 -> 123;
               case 102 -> 231;
               case 103 -> 37;
               case 104 -> 70;
               case 105 -> 20;
               case 106 -> 243;
               case 107 -> 5;
               case 108 -> 141;
               case 109 -> 51;
               case 110 -> 86;
               case 111 -> 56;
               case 112 -> 13;
               case 113 -> 108;
               case 114 -> 221;
               case 115 -> 234;
               case 116 -> 120;
               case 117 -> 212;
               case 118 -> 68;
               case 119 -> 162;
               case 120 -> 224;
               case 121 -> 238;
               case 122 -> 104;
               case 123 -> 117;
               case 124 -> 36;
               case 125 -> 255;
               case 126 -> 96;
               case 127 -> 215;
               case 128 -> 242;
               case 129 -> 165;
               case 130 -> 88;
               case 131 -> 147;
               case 132 -> 171;
               case 133 -> 44;
               case 134 -> 168;
               case 135 -> 183;
               case 136 -> 109;
               case 137 -> 107;
               case 138 -> 220;
               case 139 -> 174;
               case 140 -> 210;
               case 141 -> 149;
               case 142 -> 115;
               case 143 -> 177;
               case 144 -> 33;
               case 145 -> 140;
               case 146 -> 126;
               case 147 -> 229;
               case 148 -> 121;
               case 149 -> 91;
               case 150 -> 112;
               case 151 -> 211;
               case 152 -> 228;
               case 153 -> 58;
               case 154 -> 26;
               case 155 -> 25;
               case 156 -> 6;
               case 157 -> 77;
               case 158 -> 129;
               case 159 -> 32;
               case 160 -> 176;
               case 161 -> 71;
               case 162 -> 27;
               case 163 -> 38;
               case 164 -> 87;
               case 165 -> 137;
               case 166 -> 89;
               case 167 -> 113;
               case 168 -> 12;
               case 169 -> 203;
               case 170 -> 48;
               case 171 -> 167;
               case 172 -> 213;
               case 173 -> 2;
               case 174 -> 31;
               case 175 -> 148;
               case 176 -> 227;
               case 177 -> 57;
               case 178 -> 198;
               case 179 -> 155;
               case 180 -> 21;
               case 181 -> 84;
               case 182 -> 53;
               case 183 -> 218;
               case 184 -> 150;
               case 185 -> 103;
               case 186 -> 74;
               case 187 -> 1;
               case 188 -> 139;
               case 189 -> 204;
               case 190 -> 60;
               case 191 -> 125;
               case 192 -> 80;
               case 193 -> 246;
               case 194 -> 64;
               case 195 -> 17;
               case 196 -> 97;
               case 197 -> 47;
               case 198 -> 19;
               case 199 -> 197;
               case 200 -> 225;
               case 201 -> 181;
               case 202 -> 46;
               case 203 -> 195;
               case 204 -> 158;
               case 205 -> 24;
               case 206 -> 110;
               case 207 -> 166;
               case 208 -> 11;
               case 209 -> 45;
               case 210 -> 209;
               case 211 -> 102;
               case 212 -> 188;
               case 213 -> 207;
               case 214 -> 200;
               case 215 -> 240;
               case 216 -> 16;
               case 217 -> 161;
               case 218 -> 173;
               case 219 -> 169;
               case 220 -> 199;
               case 221 -> 134;
               case 222 -> 105;
               case 223 -> 22;
               case 224 -> 192;
               case 225 -> 7;
               case 226 -> 15;
               case 227 -> 152;
               case 228 -> 189;
               case 229 -> 40;
               case 230 -> 163;
               case 231 -> 130;
               case 232 -> 245;
               case 233 -> 154;
               case 234 -> 146;
               case 235 -> 28;
               case 236 -> 81;
               case 237 -> 52;
               case 238 -> 118;
               case 239 -> 230;
               case 240 -> 0;
               case 241 -> 164;
               case 242 -> 67;
               case 243 -> 72;
               case 244 -> 8;
               case 245 -> 43;
               case 246 -> 106;
               case 247 -> 122;
               case 248 -> 153;
               case 249 -> 239;
               case 250 -> 159;
               case 251 -> 111;
               case 252 -> 34;
               case 253 -> 160;
               case 254 -> 222;
               default -> 131;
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
