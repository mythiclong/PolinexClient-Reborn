package me.octo.client;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.io.File;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import me.octo.client.events.impl.IllIIlIllIIIllIlIIlIIIlllllllllIIIIIIIIIlIlllIIIlIlIIIlIlIIlllIIIlIllllIIlIlIIlIlllIl;
import me.octo.client.events.impl.llIlIllIllIllIlIllllIIlIlllIIIlllIlIllIllIIlIIIlIIlIIllllllIIlIlIIllIIIlIlIllIIllIllI;
import me.octo.client.events.impl.base.annotations.SubscribeEvent;
import me.octo.client.utils.lIIllIIIlllIIIlIIIIllllllIIlllIIllllIIIllllllllIIlIIIlllIllllIlllIllIIIIIIllIIIlllIlI;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.core.NonNullList;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.inventory.ContainerInput;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.DyedItemColor;
import org.jetbrains.annotations.NotNull;
import java.util.Collection;
import net.minecraft.world.item.component.CustomData;
import java.nio.file.Files;
import me.octo.client.utils.IIllIIIlIllllIlIlIIIlIIIlIIIlIIllIIllIIlIllIIIIlIlIIllIIllIIllllIlIIllIIIIIIllIllIlll;
import me.octo.client.utils.player.IlIllIIllIIIlllIlIIlIlIIIIIIlIIlIIlllIIIlIllIllllIlIIlIIlllIIIllIllIllIIlIIIlllllIllI;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.item.component.ResolvableProfile;
import java.nio.charset.StandardCharsets;
import kotlin.text.StringsKt;
import me.octo.client.utils.lIlIIIlIlIllllllIllllIIIIllIlllIIllIlllIlIIllIlllllllIllIIIIlIIIIIIIIllllIIIlllIlIlII;

public final class IlIIlIllIlIIlIIIIIlllIlIIllllIlllIlIIllllIlIIlIlIlIIIIIIIlIllIlIllIIIllIIIIllllIllIII {
   @NotNull
   public static IlIIlIllIlIIlIIIIIlllIlIIllllIlllIlIIllllIlIIlIlIlIIIIIIIlIllIlIllIIIllIIIIllllIllIII IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl;
   private static boolean lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII;
   private static boolean IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl;
   @NotNull
   private static IlIIlIllIlIIlIIIIIlllIlIIllllIlllIlIIllllIlIIlIlIlIIIIIIIlIllIlIllIIIllIIIIllllIllIII.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI;
   private static Gson IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII;
   @NotNull
   private static File IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI;
   @NotNull
   private static lIIllIIIlllIIIlIIIIllllllIIlllIIllllIIIllllllllIIlIIIlllIllllIlllIllIIIIIIllIIIlllIlI IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll;
   private static int lIlIIllIIIIIIIIlIllIllIllIIIlIlllIlIlIllIlIIlllIllIIIllllllIlIlIIlIIIllIIIlIIlIIIIlll;
   private static int IlIIlllIllIIlIlllIlIIlIIlIIIlllIIIllIlIllllllIlllIIIIIIlIlIIIIllIIlllIIlIlIIIIlllllII;
   private static int llIllIllIllllllIllIlIIIlIllIIlIlIllIllIllIIIllIIlIlIIIllllllllIllIlllllIlIIlIlIlllllI;
   @NotNull
   private static JsonObject lIIIIIIlllIlllllIlllIllIIIlIlllIllIlIllIIIlllIlIllIlIllllllIIlIIlIlllIIIlIIIlIIlIlIIl;
   private static boolean lllIlIIIIIllIIIIlllIlllIIIlllIllllIIIlIIlIlIIlllIIIIIlIllIlIlIlllIlIIlllIIlIlIIlllIlI;
   @NotNull
   private static lIIllIIIlllIIIlIIIIllllllIIlllIIllllIIIllllllllIIlIIIlllIllllIlllIllIIIIIIllIIIlllIlI lIIlIlIlIllIlIIIlllIllllIllIIlllllIlIlIIlIIlIIlIIlllIlllIIllIIlllIIIIIlIIIIIlIlllllIl;
   @NotNull
   private static lIIllIIIlllIIIlIIIIllllllIIlllIIllllIIIllllllllIIlIIIlllIllllIlllIllIIIIIIllIIIlllIlI lIlIIIlIlIllllIlIIllIIllIIIIllllIIlIIlllIlIIIlIIlIIIlllIlIllIIlIllllIIIlIlIllIIllIlll;
   private static String[] a;
   private static String[] b;

   private IlIIlIllIlIIlIIIIIlllIlIIllllIlllIlIIllllIlIIlIlIlIIIIIIIlIllIlIllIIIllIIIIllllIllIII() {
   }

   @SubscribeEvent
   public final void a(@NotNull IllIIlIllIIIllIlIIlIIIlllllllllIIIIIIIIIlIlllIIIlIlIIIlIlIIlllIIIlIllllIIlIlIIlIlllIl param1) {
      boolean alternate = IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.d();
      Intrinsics.checkNotNullParameter(param1, "event");
      if (!alternate && (!lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII || !IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl)) return;

      // Original switch entries 1..25 follow declaration order. Only the alternate
      // enum flag permits fall-through between stages during one update.
      int stage = alternate ? (lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII ? 1 : 0) : lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI.ordinal() + 1;
      switch (stage) {
         case 1:
            me.octo.client.utils.player.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.c("§e[ItemParser] Starting process...");
            lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI = IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII;
            IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll.f();
            if (!alternate) return;
         case 2:
            if (!IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll.a((Number)100)) return;
            me.octo.client.utils.player.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.c("§e[ItemParser] Closing any open GUIs...");
            if (!alternate) {
               LocalPlayer player = lIlIIIlIlIllllllIllllIIIIllIlllIIllIlllIlIIllIlllllllIllIIIIlIIIIIIIIllllIIIlllIlIlII.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII.player;
               if (player != null) player.closeContainer();
            }
            lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI = IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl;
            IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll.f();
            if (!alternate) return;
         case 3:
            if (!alternate) {
               if (!IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll.a((Number)250)) return;
               me.octo.client.utils.player.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.c("§e[ItemParser] Fetching inventory items...");
               this.b();
               lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI = IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI;
            }
            IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll.f();
            if (!alternate) return;
         case 4: {
            if (!IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll.a((Number)100)) return;
            LocalPlayer player = lIlIIIlIlIllllllIllllIIIIllIlllIIllIlllIlIIllIlllllllIllIIIIlIIIIIIIIllllIIIlllIlIlII.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII.player;
            if (player != null) player.closeContainer();
            lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI = IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII;
            IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll.f();
            if (!alternate) return;
         }
         case 5:
            if (!alternate) {
               if (!IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll.a((Number)500)) return;
               me.octo.client.utils.player.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.c("§e[ItemParser] Opening storage for enderchest...");
               me.octo.client.utils.player.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.a((Object)"/storage");
               lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI = IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI;
            }
            IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll.f();
            if (!alternate) return;
         case 6:
            if (!alternate) return;
         case 7: {
            boolean elapsed = IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll.a((Number)500);
            if (!alternate) {
               if (!elapsed) return;
               me.octo.client.utils.player.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.c("§e[ItemParser] Opening enderchest (slot 9)...");
               me.octo.client.utils.player.IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.a(9, 0, ContainerInput.PICKUP);
               lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI = IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.lIlIIllIIIIIIIIlIllIllIllIIIlIlllIlIlIllIlIIlllIllIIIllllllIlIlIIlIIIllIIIlIIlIIIIlll;
            }
            lllIlIIIIIllIIIIlllIlllIIIlllIllllIIIlIIlIlIIlllIIIIIlIllIlIlIlllIlIIlllIIlIlIIlllIlI = alternate && elapsed;
            IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll.f();
            if (!alternate) return;
         }
         case 8:
            if (!alternate) return;
         case 9: {
            boolean elapsed = IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll.a((Number)500);
            if (!alternate && (!elapsed || lllIlIIIIIllIIIIlllIlllIIIlllIllllIIIlIIlIlIIlllIIIIIlIllIlIlIlllIlIIlllIIlIlIIlllIlI)) return;
            lllIlIIIIIllIIIIlllIlllIIIlllIllllIIIlIIlIlIIlllIIIIIlIllIlIlIlllIlIIlllIIlIlIIlllIlI = !alternate || elapsed;
            var current = lIlIIIlIlIllllllIllllIIIIllIlllIIllIlllIlIIllIlllllllIllIIIIlIIIIIIIIllllIIIlllIlIlII.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII.screen;
            if (!alternate && !(current instanceof AbstractContainerScreen)) return;
            AbstractContainerScreen<?> screen = (AbstractContainerScreen<?>)current;
            String title = screen.getTitle().getString();
            Intrinsics.checkNotNullExpressionValue(title, "getString(...)");
            var match = new kotlin.text.Regex("Ender Chest \\((\\d+)/(\\d+)\\)").find(title, 0);
            List<String> groups = alternate || match == null ? null : match.getGroupValues();
            String first = groups == null ? null : groups.get(1);
            int page = first == null ? 1 : Integer.parseInt(first);
            NonNullList<Slot> slots = screen.getMenu().slots;
            Intrinsics.checkNotNullExpressionValue(slots, "slots");
            a(this, CollectionsKt.dropLast(slots, 45), "enderchest_page_" + page, false, 4, null);
            lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI = IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.llIllIllIllllllIllIlIIIlIllIIlIlIllIllIllIIIllIIlIlIIIllllllllIllIlllllIlIIlIlIlllllI;
            IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll.f();
            if (!alternate) return;
         }
         case 10: {
            if (!IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll.a((Number)500)) return;
            Object current = lIlIIIlIlIllllllIllllIIIIllIlllIIllIlllIlIIllIlllllllIllIIIIlIIIIIIIIllllIIIlllIlIlII.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII.screen;
            Slot button;
            if (alternate) {
               button = (Slot)current;
            } else {
               if (!(current instanceof AbstractContainerScreen<?> screen)) return;
               NonNullList<Slot> slots = screen.getMenu().slots;
               Intrinsics.checkNotNullExpressionValue(slots, "slots");
               button = CollectionsKt.getOrNull(slots, 7);
            }
            ItemStack stack = button == null ? null : button.getItem();
            var component = alternate || stack == null ? null : stack.getHoverName();
            String name = component == null ? null : component.getString();
            if (name == null) name = "empty";
            if (!alternate && StringsKt.contains(name, "Next Page", true)) {
               me.octo.client.utils.player.IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.a(7, 0, ContainerInput.PICKUP);
               lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI = IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.lIlIIllIIIIIIIIlIllIllIllIIIlIlllIlIlIllIlIIlllIllIIIllllllIlIlIIlIIIllIIIlIIlIIIIlll;
               lllIlIIIIIllIIIIlllIlllIIIlllIllllIIIlIIlIlIIlllIIIIIlIllIlIlIlllIlIIlllIIlIlIIlllIlI = false;
               IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll.f();
               return;
            }
            me.octo.client.utils.player.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.c(alternate ? name : "§e[ItemParser] Ender Chest complete");
            if (!alternate) {
               LocalPlayer player = lIlIIIlIlIllllllIllllIIIIllIlllIIllIlllIlIIllIlllllllIllIIIIlIIIIIIIIllllIIIlllIlIlII.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII.player;
               if (player != null) player.closeContainer();
            }
            lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI = IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.lIIIIIIlllIlllllIlllIllIIIlIlllIllIlIllIIIlllIlIllIlIllllllIIlIIlIlllIIIlIIIlIIlIlIIl;
            IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll.f();
            if (!alternate) return;
         }
         case 11:
            if (!alternate) {
               if (!IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll.a((Number)500)) return;
               me.octo.client.utils.player.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.a((Object)"/storage");
               lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI = IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.lllIlIIIIIllIIIIlllIlllIIIlllIllllIIIlIIlIlIIlllIIIIIlIllIlIlIlllIlIIlllIIlIlIIlllIlI;
            }
            IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll.f();
            if (!alternate) return;
         case 12:
            if (!alternate) return;
         case 13: {
            boolean elapsed = IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll.a((Number)500);
            if (!alternate) {
               if (!elapsed) return;
               int slot = this.a();
               if (slot != -1) {
                  lIlIIllIIIIIIIIlIllIllIllIIIlIlllIlIlIllIlIIlllIllIIIllllllIlIlIIlIIIllIIIlIIlIIIIlll = slot;
                  me.octo.client.utils.player.IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.a(slot, 0, ContainerInput.PICKUP);
                  lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI = IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.lIlIIIlIlIllllIlIIllIIllIIIIllllIIlIIlllIlIIIlIIlIIIlllIlIllIIlIllllIIIlIlIllIIllIlll;
                  lllIlIIIIIllIIIIlllIlllIIIlllIllllIIIlIIlIlIIlllIIIIIlIllIlIlIlllIlIIlllIIlIlIIlllIlI = false;
               } else {
                  me.octo.client.utils.player.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.c("§e[ItemParser] No backpacks found, skipping...");
                  lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI = IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.IllIlllIlIIlIlIllIlllIlIlIIIIIIIllllllIIIIIllIIIlIlIllllIlllIllIllllIllllIlllllIllIIl;
               }
               IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll.f();
               return;
            }
         }
         case 14:
            if (!alternate) return;
         case 15: {
            boolean elapsed = IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll.a((Number)500);
            if (!alternate && (!elapsed || lllIlIIIIIllIIIIlllIlllIIIlllIllllIIIlIIlIlIIlllIIIIIlIllIlIlIlllIlIIlllIIlIlIIlllIlI)) return;
            lllIlIIIIIllIIIIlllIlllIIIlllIllllIIIlIIlIlIIlllIIIIIlIllIlIlIlllIlIIlllIIlIlIIlllIlI = !alternate || elapsed;
            var current = lIlIIIlIlIllllllIllllIIIIllIlllIIllIlllIlIIllIlllllllIllIIIIlIIIIIIIIllllIIIlllIlIlII.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII.screen;
            if (!alternate && !(current instanceof AbstractContainerScreen)) return;
            AbstractContainerScreen<?> screen = (AbstractContainerScreen<?>)current;
            String title = screen.getTitle().getString();
            Intrinsics.checkNotNullExpressionValue(title, "getString(...)");
            StringBuilder digits = new StringBuilder();
            for (int i = 0; i < title.length(); ++i) {
               char ch = title.charAt(i);
               if (alternate) return;
               if (Character.isDigit(ch)) digits.append(ch);
            }
            String number = digits.toString();
            NonNullList<Slot> slots = screen.getMenu().slots;
            Intrinsics.checkNotNullExpressionValue(slots, "slots");
            a(this, CollectionsKt.dropLast(slots, 45), "backpack_slot_" + number, false, 4, null);
            lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI = IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.llIIlIIIlIlIlIIIllIlIlllllllllIllIlIlIIIlIlIllIllIIIllIIlllllIIllIlIIlIllllIlIllIlllI;
            IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll.f();
            if (!alternate) return;
         }
         case 16: {
            if (!IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll.a((Number)500)) return;
            Object current = lIlIIIlIlIllllllIllllIIIIllIlllIIllIlllIlIIllIlllllllIllIIIIlIIIIIIIIllllIIIlllIlIlII.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII.screen;
            Slot button;
            if (alternate) {
               button = (Slot)current;
            } else {
               if (!(current instanceof AbstractContainerScreen<?> screen)) return;
               NonNullList<Slot> slots = screen.getMenu().slots;
               Intrinsics.checkNotNullExpressionValue(slots, "slots");
               button = CollectionsKt.getOrNull(slots, 7);
            }
            ItemStack stack = button == null ? null : button.getItem();
            var component = alternate || stack == null ? null : stack.getHoverName();
            String name = component == null ? null : component.getString();
            if (name == null) name = "empty";
            if (!alternate && StringsKt.contains(name, "Next Page", true)) {
               me.octo.client.utils.player.IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.a(7, 0, ContainerInput.PICKUP);
               lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI = IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.lIlIIIlIlIllllIlIIllIIllIIIIllllIIlIIlllIlIIIlIIlIIIlllIlIllIIlIllllIIIlIlIllIIllIlll;
               lllIlIIIIIllIIIIlllIlllIIIlllIllllIIIlIIlIlIIlllIIIIIlIllIlIlIlllIlIIlllIIlIlIIlllIlI = false;
               IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll.f();
               return;
            }
            me.octo.client.utils.player.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.c(alternate ? name : "§e[ItemParser] Backpacks complete");
            if (!alternate) {
               LocalPlayer player = lIlIIIlIlIllllllIllllIIIIllIlllIIllIlllIlIIllIlllllllIllIIIIlIIIIIIIIllllIIIlllIlIlII.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII.player;
               if (player != null) player.closeContainer();
            }
            lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI = IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.IllIlllIlIIlIlIllIlllIlIlIIIIIIIllllllIIIIIllIIIlIlIllllIlllIllIllllIllllIlllllIllIIl;
            IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll.f();
            if (!alternate) return;
         }
         case 17:
            if (!alternate) {
               if (!IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll.a((Number)500)) return;
               me.octo.client.utils.player.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.c("§e[ItemParser] Opening wardrobe...");
               me.octo.client.utils.player.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.a((Object)"/wd");
               lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI = IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.IlIlIlIIIIIlIllllllIllIIIIllIlIIlIIIlllllIllIIlIIlIIIllIlIlIIllIlIIllIIllllIlIIllIlIl;
               lIIlIlIlIllIlIIIlllIllllIllIIlllllIlIlIIlIIlIIlIIlllIlllIIllIIlllIIIIIlIIIIIlIlllllIl.f();
            }
            IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll.f();
            if (!alternate) return;
         case 18:
            if (alternate) {
               lIIlIlIlIllIlIIIlllIllllIllIIlllllIlIlIIlIIlIIlIIlllIlllIIllIIlllIIIIIlIIIIIlIlllllIl.f();
            } else {
               if (!lIIlIlIlIllIlIIIlllIllllIllIIlllllIlIlIIlIIlIIlIIlllIlllIIllIIlllIIIIIlIIIIIlIlllllIl.a((Number)3000)) return;
               me.octo.client.utils.player.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.c("§c[ItemParser] Wardrobe open timeout, retrying...");
               lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI = IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.IllIlllIlIIlIlIllIlllIlIlIIIIIIIllllllIIIIIllIIIlIlIllllIlllIllIllllIllllIlllllIllIIl;
               IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll.f();
               return;
            }
         case 19: {
            boolean elapsed = IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll.a((Number)500);
            if (!alternate && (!elapsed || lllIlIIIIIllIIIIlllIlllIIIlllIllllIIIlIIlIlIIlllIIIIIlIllIlIlIlllIlIIlllIIlIlIIlllIlI)) return;
            lllIlIIIIIllIIIIlllIlllIIIlllIllllIIIlIIlIlIIlllIIIIIlIllIlIlIlllIlIIlllIIlIlIIlllIlI = !alternate || elapsed;
            var current = lIlIIIlIlIllllllIllllIIIIllIlllIIllIlllIlIIllIlllllllIllIIIIlIIIIIIIIllllIIIlllIlIlII.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII.screen;
            if (alternate) {
               lllIlIIIIIllIIIIlllIlllIIIlllIllllIIIlIIlIlIIlllIIIIIlIllIlIlIlllIlIIlllIIlIlIIlllIlI = current instanceof AbstractContainerScreen;
            } else if (current instanceof AbstractContainerScreen<?> screen) {
               String title = screen.getTitle().getString();
               Intrinsics.checkNotNullExpressionValue(title, "getString(...)");
               var match = new kotlin.text.Regex("Wardrobe \\((\\d+)/(\\d+)\\)").find(title, 0);
               List<String> groups = match == null ? null : match.getGroupValues();
               String first = groups == null ? null : groups.get(1);
               int page = first == null ? 1 : Integer.parseInt(first);
               groups = match == null ? null : match.getGroupValues();
               String second = groups == null ? null : groups.get(2);
               // The original parses both groups before committing the page number.
               int total = second == null ? 1 : Integer.parseInt(second);
               IlIIlllIllIIlIlllIlIIlIIlIIIlllIIIllIlIllllllIlllIIIIIIlIlIIIIllIIlllIIlIlIIIIlllllII = page;
               this.a(screen, page);
               lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI = IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.IIllIlIlIlIIlIIIlIIIIlIlIllllIlIlIIIIlIIlIIlIIlllIllllllIlIIIlIllIllIlllIlIllIllIllIl;
            } else {
               me.octo.client.utils.player.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.c("§c[ItemParser] No screen open for wardrobe");
               lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI = IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.IlIlIlIIIIIlIllllllIllIIIIllIlIIlIIIlllllIllIIlIIlIIIllIlIlIIllIlIIllIIllllIlIIllIlIl;
               lllIlIIIIIllIIIIlllIlllIIIlllIllllIIIlIIlIlIIlllIIIIIlIllIlIlIlllIlIIlllIIlIlIIlllIlI = false;
            }
            IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll.f();
            if (!alternate) return;
         }
         case 20: {
            if (!IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll.a((Number)500)) return;
            var current = lIlIIIlIlIllllllIllllIIIIllIlllIIllIlllIlIIllIlllllllIllIIIIlIIIIIIIIllllIIIlllIlIlII.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII.screen;
            if (!alternate) {
               if (!(current instanceof AbstractContainerScreen)) {
                  me.octo.client.utils.player.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.c("§c[ItemParser] No screen open for wardrobe next");
                  lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI = IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.IlIlIlIIIIIlIllllllIllIIIIllIlIIlIIIlllllIllIIlIIlIIIllIlIlIIllIlIIllIIllllIlIIllIlIl;
               } else if (IlIIlllIllIIlIlllIlIIlIIlIIIlllIIIllIlIllllllIlllIIIIIIlIlIIIIllIIlllIIlIlIIIIlllllII == 1) {
                  me.octo.client.utils.player.IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.a(53, 0, ContainerInput.PICKUP);
                  lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI = IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.IlIlIlIIIIIlIllllllIllIIIIllIlIIlIIIlllllIllIIlIIlIIIllIlIlIIllIlIIllIIllllIlIIllIlIl;
                  lllIlIIIIIllIIIIlllIlllIIIlllIllllIIIlIIlIlIIlllIIIIIlIllIlIlIlllIlIIlllIIlIlIIlllIlI = false;
               } else {
                  me.octo.client.utils.player.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.c("§e[ItemParser] Wardrobe complete");
                  LocalPlayer player = lIlIIIlIlIllllllIllllIIIIllIlllIIllIlllIlIIllIlllllllIllIIIIlIIIIIIIIllllIIIlllIlIlII.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII.player;
                  if (player != null) player.closeContainer();
                  lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI = IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.llIIllIIllIlIIlIIllllIlIlIIllIlIIIlIIlIIIIlIIIIllIllllIIlIIlllIllIllIlIllIIlllIlIlIlI;
               }
               IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll.f();
               return;
            }
         }
         case 21:
            if (!alternate) {
               if (!IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll.a((Number)500)) return;
               me.octo.client.utils.player.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.c("§e[ItemParser] Opening pets...");
               me.octo.client.utils.player.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.a((Object)"/pets");
               lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI = IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.IllIIlllIIIlllllIlIIIllllIllIIlIIIIIlIIIIIIlIlllllllIIIlllIIllllIlIlIlIIlIlIIlllIllll;
               lIlIIIlIlIllllIlIIllIIllIIIIllllIIlIIlllIlIIIlIIlIIIlllIlIllIIlIllllIIIlIlIllIIllIlll.f();
            }
            IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll.f();
            if (!alternate) return;
         case 22:
            if (alternate) {
               lIlIIIlIlIllllIlIIllIIllIIIIllllIIlIIlllIlIIIlIIlIIIlllIlIllIIlIllllIIIlIlIllIIllIlll.f();
            } else {
               if (!lIlIIIlIlIllllIlIIllIIllIIIIllllIIlIIlllIlIIIlIIlIIIlllIlIllIIlIllllIIIlIlIllIIllIlll.a((Number)3000)) return;
               me.octo.client.utils.player.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.c("§c[ItemParser] Pets open timeout, retrying...");
               lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI = IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.llIIllIIllIlIIlIIllllIlIlIIllIlIIIlIIlIIIIlIIIIllIllllIIlIIlllIllIllIlIllIIlllIlIlIlI;
               IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll.f();
               return;
            }
         case 23: {
            boolean elapsed = IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll.a((Number)500);
            if (!alternate && (!elapsed || lllIlIIIIIllIIIIlllIlllIIIlllIllllIIIlIIlIlIIlllIIIIIlIllIlIlIlllIlIIlllIIlIlIIlllIlI)) return;
            lllIlIIIIIllIIIIlllIlllIIIlllIllllIIIlIIlIlIIlllIIIIIlIllIlIlIlllIlIIlllIIlIlIIlllIlI = !alternate || elapsed;
            var current = lIlIIIlIlIllllllIllllIIIIllIlllIIllIlllIlIIllIlllllllIllIIIIlIIIIIIIIllllIIIlllIlIlII.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII.screen;
            if (alternate) {
               lllIlIIIIIllIIIIlllIlllIIIlllIllllIIIlIIlIlIIlllIIIIIlIllIlIlIlllIlIIlllIIlIlIIlllIlI = current instanceof AbstractContainerScreen;
            } else if (current instanceof AbstractContainerScreen<?> screen) {
               String title = screen.getTitle().getString();
               Intrinsics.checkNotNullExpressionValue(title, "getString(...)");
               me.octo.client.utils.player.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.c("§e[ItemParser] Pets title: " + title);
               var match = new kotlin.text.Regex("Pets \\((\\d+)/(\\d+)\\)").find(title, 0);
               List<String> groups = match == null ? null : match.getGroupValues();
               String first = groups == null ? null : groups.get(1);
               int page = first == null ? 1 : Integer.parseInt(first);
               groups = match == null ? null : match.getGroupValues();
               String second = groups == null ? null : groups.get(2);
               int total = second == null ? 1 : Integer.parseInt(second);
               llIllIllIllllllIllIlIIIlIllIIlIlIllIllIllIIIllIIlIlIIIllllllllIllIlllllIlIIlIlIlllllI = page;
               this.b(screen, page);
               lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI = IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.llllllIIIlIlIIIllllIIIIllIIlIlIlIIIlIIlIlIIIlllIlIllIlllIIllIlIIIIIllIlIlIlIlllllllIl;
            } else {
               me.octo.client.utils.player.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.c("§c[ItemParser] No screen open for pets");
               lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI = IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.IllIIlllIIIlllllIlIIIllllIllIIlIIIIIlIIIIIIlIlllllllIIIlllIIllllIlIlIlIIlIlIIlllIllll;
               lllIlIIIIIllIIIIlllIlllIIIlllIllllIIIlIIlIlIIlllIIIIIlIllIlIlIlllIlIIlllIIlIlIIlllIlI = false;
            }
            IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll.f();
            if (!alternate) return;
         }
         case 24: {
            if (!IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll.a((Number)500)) return;
            var current = lIlIIIlIlIllllllIllllIIIIllIlllIIllIlllIlIIllIlllllllIllIIIIlIIIIIIIIllllIIIlllIlIlII.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII.screen;
            if (!alternate) {
               if (current instanceof AbstractContainerScreen<?> screen) {
                  NonNullList<Slot> slots = screen.getMenu().slots;
                  Intrinsics.checkNotNullExpressionValue(slots, "slots");
                  Slot button = CollectionsKt.getOrNull(slots, 53);
                  ItemStack stack = button == null ? null : button.getItem();
                  var component = stack == null ? null : stack.getHoverName();
                  String name = component == null ? null : component.getString();
                  if (name == null) name = "empty";
                  if (StringsKt.contains(name, "Next Page", true)) {
                     me.octo.client.utils.player.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.c("§e[ItemParser] Clicking next pets page (slot 53)...");
                     me.octo.client.utils.player.IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.a(53, 0, ContainerInput.PICKUP);
                     lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI = IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.IllIIlllIIIlllllIlIIIllllIllIIlIIIIIlIIIIIIlIlllllllIIIlllIIllllIlIlIlIIlIlIIlllIllll;
                     lllIlIIIIIllIIIIlllIlllIIIlllIllllIIIlIIlIlIIlllIIIIIlIllIlIlIlllIlIIlllIIlIlIIlllIlI = false;
                  } else {
                     me.octo.client.utils.player.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.c("§e[ItemParser] Pets complete");
                     LocalPlayer player = lIlIIIlIlIllllllIllllIIIIllIlllIIllIlllIlIIllIlllllllIllIIIIlIIIIIIIIllllIIIlllIlIlII.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII.player;
                     if (player != null) player.closeContainer();
                     lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI = IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.lIIIIIllIllIllIllllIIlllIlIlllIIIlIllIlIlIIIIIIIIlIIllllIIIIIIIllIlIlIIIlIlIllIllIlll;
                  }
               } else {
                  me.octo.client.utils.player.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.c("§c[ItemParser] No screen open for pets next");
                  lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI = IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.IllIIlllIIIlllllIlIIIllllIllIIlIIIIIlIIIIIIlIlllllllIIIlllIIllllIlIlIlIIlIlIIlllIllll;
               }
               IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll.f();
               return;
            }
         }
         case 25:
            me.octo.client.utils.player.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.c("§a[ItemParser] Complete! Saving...");
            if (!alternate) {
               LocalPlayer player = lIlIIIlIlIllllllIllllIIIIllIlllIIllIlllIlIIllIlllllllIllIIIIlIIIIIIIIllllIIIlllIlIlII.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII.player;
               if (player != null) player.closeContainer();
            }
            this.c();
            me.octo.client.utils.player.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.c("§a[ItemParser] Saved to " + IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.getAbsolutePath());
            IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl = false;
            lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI = IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl;
            if (!alternate) return;
         default:
            throw new NoWhenBranchMatchedException();
      }
   }

   @SubscribeEvent
   public final void a(@NotNull llIlIllIllIllIlIllllIIlIlllIIIlllIlIllIllIIlIIIlIIlIIllllllIIlIlIIllIIIlIlIllIIllIllI param1) {
      boolean normal = IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.e();
      Intrinsics.checkNotNullParameter(param1, "event");
      if (!lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII || (normal && !IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl) || param1.m() == null) return;
      int stage = lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI.ordinal() + 1;
      if (!normal) stage = stage == 0 ? 0 : 6;
      switch (stage) {
         case 6:
            if (normal && !Intrinsics.areEqual(param1.k(), "Storage")) return;
            me.octo.client.utils.player.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.c("§e[ItemParser] Storage GUI opened");
            lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI = IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll;
            IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll.f();
            if (normal) return;
         case 12: {
            String title = param1.k();
            if (normal && !Intrinsics.areEqual(title, "Storage")) return;
            me.octo.client.utils.player.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.c(normal ? "§e[ItemParser] Storage GUI opened for backpacks" : title);
            lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI = IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.lIIlIlIlIllIlIIIlllIllllIllIIlllllIlIlIIlIIlIIlIIlllIlllIIllIIlllIIIIIlIIIIIlIlllllIl;
            IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll.f();
            if (normal) return;
         }
         case 8: {
            String title = param1.k();
            if ((normal && title == null) || !StringsKt.contains(title, normal ? "Ender Chest" : title, false)) return;
            me.octo.client.utils.player.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.c("§e[ItemParser] Ender Chest GUI opened");
            lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI = IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.IlIIlllIllIIlIlllIlIIlIIlIIIlllIIIllIlIllllllIlllIIIIIIlIlIIIIllIIlllIIlIlIIIIlllllII;
            lllIlIIIIIllIIIIlllIlllIIIlllIllllIIIlIIlIlIIlllIIIIIlIllIlIlIlllIlIIlllIIlIlIIlllIlI = false;
            IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll.f();
            if (normal) return;
         }
         case 14: {
            String title = param1.k();
            if ((normal && title == null) || !StringsKt.contains(title, normal ? "Backpack" : title, false)) return;
            me.octo.client.utils.player.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.c("§e[ItemParser] Backpack GUI opened");
            lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI = IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.IIllIlIIIIlIllllllllllIlIIllIIIIllIlIllIlllIIlIIlIIIIIlIlIIlIlIIlIllIllIIIIIllllIlIIl;
            lllIlIIIIIllIIIIlllIlllIIIlllIllllIIIlIIlIlIIlllIIIIIlIllIlIlIlllIlIIlllIIlIlIIlllIlI = false;
            IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll.f();
            if (normal) return;
         }
         case 18: {
            String title = param1.k();
            if ((normal && title == null) || !StringsKt.contains(title, normal ? "Wardrobe" : title, false)) return;
            me.octo.client.utils.player.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.c("§e[ItemParser] Wardrobe GUI opened");
            lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI = IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.IIllllIllllIIIIllIIlIllIIlIllIlIlllIlIlIlIIIllIllIllIllIlIIIlllIlllIlIllllIlIIlIIllll;
            lllIlIIIIIllIIIIlllIlllIIIlllIllllIIIlIIlIlIIlllIIIIIlIllIlIlIlllIlIIlllIIlIlIIlllIlI = false;
            IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll.f();
            if (normal) return;
         }
         case 22: {
            String title = param1.k();
            if ((normal && title == null) || !StringsKt.contains(title, normal ? "Pets" : title, false)) return;
            me.octo.client.utils.player.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.c("§e[ItemParser] Pets GUI opened");
            lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI = IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.lllllIllllIlIIIIIIlllIIllllllIlIlIIlIIllIIlllllIIlIIIIIIlllllIIllllllllIIIlllIlllllll;
            lllIlIIIIIllIIIIlllIlllIIIlllIllllIIIlIIlIlIIlllIIIIIlIllIlIlIlllIlIIlllIIlIlIIlllIlI = false;
            IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll.f();
         }
      }
   }

   private final int a() {
      boolean alternate = IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.d();
      var current = lIlIIIlIlIllllllIllllIIIIllIlllIIllIlllIlIIllIlllllllIllIIIIlIIIIIIIIllllIIIlllIlIlII.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII.screen;
      if (alternate) return current instanceof AbstractContainerScreen ? 1 : 0;
      if (!(current instanceof AbstractContainerScreen<?> screen)) return -1;
      me.octo.client.utils.player.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.c("§e[ItemParser] Scanning for backpacks...");
      for (int i = 27; i < 45; i++) {
         NonNullList<Slot> slots = screen.getMenu().slots;
         Intrinsics.checkNotNullExpressionValue(slots, "slots");
         Slot slot = CollectionsKt.getOrNull(slots, i);
         ItemStack stack = slot == null ? null : slot.getItem();
         if (stack == null || stack.isEmpty()) continue;
         var formatter = IIllIIIlIllllIlIlIIIlIIIlIIIlIIllIIllIIlIllIIIIlIlIIllIIllIIllllIlIIllIIIIIIllIllIlll.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI;
         String text = stack.getHoverName().getString();
         Intrinsics.checkNotNullExpressionValue(text, "getString(...)");
         String name = formatter.a(text);
         if (StringsKt.contains(name, "Backpack", false)
               && !StringsKt.contains(name, "Locked", false)
               && !StringsKt.contains(name, "Empty", false)) {
            me.octo.client.utils.player.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.c("§e[ItemParser] Found backpack!");
            return i;
         }
      }
      return -1;
   }

   private final void b() {
      if (!IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.e()) return;
      LocalPlayer player = lIlIIIlIlIllllllIllllIIIIllIlllIIllIlllIlIIllIlllllllIllIIIIlIIIIIIIIllllIIIlllIlIlII.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII.player;
      if (player == null) return;
      var inventory = player.getInventory();
      if (inventory == null) return;
      JsonArray items = new JsonArray();
      for (int i = 0; i < 36; i++) {
         ItemStack stack = inventory.getItem(i);
         Intrinsics.checkNotNullExpressionValue(stack, "getItem(...)");
         if (!stack.isEmpty() && this.a(stack)) items.add(this.b(stack));
      }
      lIIIIIIlllIlllllIlllIllIIIlIlllIllIlIllIIIlllIlIllIlIllllllIIlIIlIlllIIIlIIIlIIlIlIIl.add("inventory", items);
   }

   private final void a(List<? extends Slot> param1, String param2, boolean param3) {
      JsonArray found = new JsonArray();
      boolean normal = IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.e();
      for (Slot slot : param1) {
         ItemStack stack = slot.getItem();
         Intrinsics.checkNotNullExpressionValue(stack, "getItem(...)");
         boolean empty = stack.isEmpty();
         if (!normal) {
            if (!empty) lIIIIIIlllIlllllIlllIllIIIlIlllIllIlIllIIIlllIlIllIlIllllllIIlIIlIlllIIIlIIIlIIlIlIIl.add(param2, found);
            break;
         }
         if (empty || (param3 && !this.a(stack))) continue;
         found.add(this.b(stack));
      }
      if (normal && !lIIIIIIlllIlllllIlllIllIIIlIlllIllIlIllIIIlllIlIllIlIllllllIIlIIlIlllIIIlIIIlIIlIlIIl.has(param2)) {
         lIIIIIIlllIlllllIlllIllIIIlIlllIllIlIllIIIlllIlIllIlIllllllIIlIIlIlllIIIlIIIlIIlIlIIl.add(param2, found);
      } else {
         JsonArray existing = lIIIIIIlllIlllllIlllIllIIIlIlllIllIlIllIIIlllIlIllIlIllllllIIlIIlIlllIIIlIIIlIIlIlIIl.getAsJsonArray(param2);
         for (JsonElement item : found) existing.add(item);
      }
      me.octo.client.utils.player.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.c("§e[ItemParser] " + param2 + ": Found " + found.size() + " items");
   }

   private final void a(AbstractContainerScreen<?> var1, int var2) {
      ItemStack var33 = null; // PX-FIX
      Object var32 = null; // PX-FIX
      JsonObject var4 = new JsonObject();
      List[] var6 = new List[9];
      Integer[] var7 = new Integer[]{0, 9, 18, 27};
      var6[0] = CollectionsKt.listOf(var7);
      var7 = new Integer[]{1, 10, 19, 28};
      var6[1] = CollectionsKt.listOf(var7);
      int var10000 = ((IlIIlIllIlIIlIIIIIlllIlIIllllIlllIlIIllllIlIIlIlIlIIIIIIIlIllIlIllIIIllIIIIllllIllIII.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.d()) ? 1 : 0);
      var7 = new Integer[]{2, 11, 20, 29};
      var6[2] = CollectionsKt.listOf(var7);
      var7 = new Integer[]{3, 12, 21, 30};
      var6[3] = CollectionsKt.listOf(var7);
      var7 = new Integer[]{4, 13, 22, 31};
      var6[4] = CollectionsKt.listOf(var7);
      var7 = new Integer[]{5, 14, 23, 32};
      var6[5] = CollectionsKt.listOf(var7);
      var7 = new Integer[]{6, 15, 24, 33};
      var6[6] = CollectionsKt.listOf(var7);
      var7 = new Integer[]{7, 16, 25, 34};
      var6[7] = CollectionsKt.listOf(var7);
      var7 = new Integer[]{8, 17, 26, 35};
      var6[8] = CollectionsKt.listOf(var7);
      List var5 = CollectionsKt.listOf(var6);
      Iterator var18 = var5.iterator();
      boolean var3 = (var10000 != 0);
      int var27 = 0;

      label95:
      while (true) {
         var10000 = ((var18.hasNext()) ? 1 : 0);

         while (var10000 != 0) {
            int var8 = var27++;
            Object var29 = var18.next();

            JsonArray var10;
            label89:
            while (true) {
               List var9 = (List)var29;
               var10 = new JsonArray();
               if (var3) {
                  return;
               }

               Iterator var11 = var9.iterator();

               label87:
               while (true) {
                  boolean var30 = var11.hasNext();

                  ItemStack var13;
                  do {
                     if (!var30) {
                        break label89;
                     }

                     int var12 = ((Number)var11.next()).intValue();

                     label80: {
                        label103: {
                           try {
                              if (var3) {
                                 break label103;
                              }

                              NonNullList var31 = var1.getMenu().slots;
                              short var10002 = 4236;
                              short var10003 = 27288;
                              Intrinsics.checkNotNullExpressionValue(var31, "slots");
                              var29 = (Slot)CollectionsKt.getOrNull(var31, var12);
                              if (var3) {
                                 continue label89;
                              }
                           } catch (NoWhenBranchMatchedException var16) {
                              throw (RuntimeException)a(var16);
                           }

                           try {
                              if (var29 != null) {
                                 var32 = ((net.minecraft.world.inventory.Slot)(var29)).getItem();
                                 break label80;
                              }
                           } catch (NoWhenBranchMatchedException var17) {
                              throw (RuntimeException)a(var17);
                           }
                        }

                        var32 = null;
                     }

                     var13 =((ItemStack)( var32));

                     label65: {
                        try {
                           var33 = var13;
                           if (var3) {
                              break label65;
                           }

                           if (var13 == null) {
                              continue label87;
                           }
                        } catch (NoWhenBranchMatchedException var15) {
                           throw (RuntimeException)a(var15);
                        }

                        var33 = var13;
                     }

                     var30 = var33.isEmpty();
                  } while (var3);

                  if (!var30) {
                     JsonObject var14 = this.b(var13);
                     var10.add((JsonElement)var14);
                     if (var3) {
                        break label89;
                     }
                  }
               }
            }

            var10000 = var10.size();
            if (!var3) {
               if (var10000 <= 0) {
                  continue label95;
               }

               int var10001 = var8 + 1;
               short var35 = 4317;
               short var38 = 27856;
               var4.add("set_" + var10001, (JsonElement)var10);
               if (!var3) {
                  continue label95;
               }
               break;
            }
         }

         short var36 = 4265;
         short var39 = 15641;
         lIIIIIIlllIlllllIlllIllIIIlIlllIllIlIllIIIlllIlIllIlIllllllIIlIIlIlllIIIlIIIlIIlIlIIl.add("wardrobe_page_" + var2, (JsonElement)var4);
         int var34 = var4.size();
         var36 = 4318;
         var39 = 913;
         var39 = 4238;
         short var10004 = 18344;
         var10004 = 4257;
         short var10005 = -30239;
         me.octo.client.utils.player.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.c(
            "§e[ItemParser] Wardrobe page " + var2 + ": Found " + var34 + " sets"
         );
         return;
      }
   }

   private final void b(AbstractContainerScreen<?> param1, int param2) {
      boolean alternate = IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.d();
      JsonArray pets = new JsonArray();
      if (alternate) return;
      for (int i = 9; i < 45; ++i) {
         NonNullList<Slot> slots = param1.getMenu().slots;
         Intrinsics.checkNotNullExpressionValue(slots, "slots");
         Slot slot = CollectionsKt.getOrNull(slots, i);
         ItemStack stack = slot == null ? null : slot.getItem();
         if (stack == null || stack.isEmpty()) continue;
         String raw = stack.getItem().toString();
         Intrinsics.checkNotNullExpressionValue(raw, "toString(...)");
         String name = StringsKt.replace(StringsKt.substringAfterLast(raw, '.', raw), "Item", "", false);
         if (StringsKt.contains(name, "skull", true)
               || StringsKt.contains(name, "head", true)
               || StringsKt.contains(name, "player_head", true)) {
            pets.add(this.b(stack));
         }
      }
      lIIIIIIlllIlllllIlllIllIIIlIlllIllIlIllIIIlllIlIllIlIllllllIIlIIlIlllIIIlIIIlIIlIlIIl.add("pets_page_" + param2, pets);
      me.octo.client.utils.player.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.c("§e[ItemParser] Pets page " + param2 + ": Found " + pets.size() + " pets");
   }

   private final boolean a(ItemStack param1) {
      var formatter = IIllIIIlIllllIlIlIIIlIIIlIIIlIIllIIllIIlIllIIIIlIlIIllIIllIIllllIlIIllIIIIIIllIllIlll.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI;
      String title = param1.getHoverName().getString();
      Intrinsics.checkNotNullExpressionValue(title, "getString(...)");
      String name = formatter.a(title);
      boolean normal = IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.e();
      for (int group = 0; group < 6; ++group) {
         var catalog = IlIllIIllIIIlllIlIIlIlIIIIIIlIIlIIlllIIIlIllIllllIlIIlIIlllIIIllIllIllIIlIIIlllllIllI.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI;
         List<String> entries = switch (group) {
            case 0 -> catalog.g();
            case 1 -> catalog.i();
            case 2 -> catalog.h();
            case 3 -> catalog.j();
            case 4 -> catalog.k();
            default -> catalog.l();
         };
         if (normal && entries != null && entries.isEmpty()) continue;
         for (String entry : entries) {
            boolean matched = StringsKt.contains(name, entry, true);
            // A forced alternate flag loops on a positive result (156..164
            // and the five corresponding checks). Normal callers return here.
            while (matched) {
               if (normal) return true;
            }
         }
      }
      return false;
   }

   private final JsonObject b(ItemStack param1) {
      var formatter = IIllIIIlIllllIlIlIIIlIIIlIIIlIIllIIllIIlIllIIIIlIlIIllIIllIIllllIlIIllIIIIIIllIllIlll.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI;
      String text = param1.getHoverName().getString();
      Intrinsics.checkNotNullExpressionValue(text, "getString(...)");
      String name = formatter.a(text);
      String raw = param1.getItem().toString();
      Intrinsics.checkNotNullExpressionValue(raw, "toString(...)");
      String type = StringsKt.replace(StringsKt.substringAfterLast(raw, '.', raw), "Item", "", false);
      boolean alternate = IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.d();
      JsonObject item = new JsonObject();
      item.addProperty("name", name);
      item.addProperty("type", type);
      if (!alternate && (StringsKt.contains(type, "skull", true)
            || StringsKt.contains(type, "head", true)
            || StringsKt.contains(type, "player_head", true))) {
         String head = IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.d(param1);
         if (head != null) item.addProperty("headId", head);
      }
      if (StringsKt.contains(type, "leather_", true)) {
         String color = IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.c(param1);
         if (!alternate && color != null) item.addProperty("color", color);
      }
      return item;
   }

   private final String c(ItemStack var1) {
      boolean var2 = IlIIlIllIlIIlIIIIIlllIlIIllllIlllIlIIllllIlIIlIlIlIIIIIIIlIllIlIllIIIllIIIIllllIllIII.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.d();

      try {
         DyedItemColor var3 = var1.get(DataComponents.DYED_COLOR);

         DyedItemColor var10000;
         label24: {
            try {
               var10000 = var3;
               if (var2) {
                  break label24;
               }

               if (var3 == null) {
                  return null;
               }
            } catch (Exception var7) {
               throw (RuntimeException)a(var7);
            }

            var10000 = var3;
         }

         int var4 = var10000.rgb();
         short var9 = 4340;
         short var10001 = -1507;
         String var5 = "#%06X";
         Object[] var6 = new Object[]{var4 & 16777215};
         String var10 = String.format(var5, Arrays.copyOf(var6, var6.length));
         short var10002 = 4342;
         short var10003 = 11934;
         Intrinsics.checkNotNullExpressionValue(var10, "format(...)");
         return var10;
      } catch (Exception var8) {
         return null;
      }
   }

   private final String d(ItemStack param1) {
      boolean normal = IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.e();
      try {
         ResolvableProfile profile = param1.get(DataComponents.PROFILE);
         if (normal && profile != null) {
            for (var property : profile.partialProfile().properties().values()) {
               if (Intrinsics.areEqual(property.name(), "textures")) return property.value();
            }
         }
         CustomData data = normal ? param1.get(DataComponents.CUSTOM_DATA) : (CustomData)(Object)profile;
         if (normal && data == null) return null;
         var tag = data.copyTag();
         Intrinsics.checkNotNullExpressionValue(tag, "copyTag(...)");
         var owner = tag.getCompoundOrEmpty("SkullOwner");
         Intrinsics.checkNotNullExpressionValue(owner, "getCompoundOrEmpty(...)");
         var properties = owner.getCompoundOrEmpty("Properties");
         Intrinsics.checkNotNullExpressionValue(properties, "getCompoundOrEmpty(...)");
         var textures = properties.getListOrEmpty("textures");
         Intrinsics.checkNotNullExpressionValue(textures, "getListOrEmpty(...)");
         if (normal && textures.size() <= 0) return null;
         var first = textures.getCompoundOrEmpty(0);
         Intrinsics.checkNotNullExpressionValue(first, "getCompoundOrEmpty(...)");
         return first.getStringOr("Value", "");
      } catch (Exception failure) {
         // The original handler at 314 treats malformed profile data as absent.
         return null;
      }
   }

   private final void c() {
      boolean alternate = IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.d();
      try {
         if (!alternate) {
            File parent = IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.getParentFile();
            if (parent != null) parent.mkdirs();
         }
         var path = IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.toPath();
         String json = IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII.toJson((JsonElement)lIIIIIIlllIlllllIlllIllIIIlIlllIllIlIllIIIlllIlIllIlIllllllIIlIIlIlllIIIlIIIlIIlIlIIl);
         Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
         var charset = StandardCharsets.UTF_8;
         Intrinsics.checkNotNullExpressionValue(charset, "UTF_8");
         byte[] bytes = json.getBytes(charset);
         Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
         Files.write(path, bytes);
      } catch (Exception failure) {
         me.octo.client.utils.player.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.c("§c[ItemParser] Failed to save: " + failure.getMessage());
      }
   }

   public final void d() {
      // PX-RESTORE R2023: the closed guard still writes the prior registration flag.
      boolean var1 = IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.e();
      boolean var2 = lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII;
      if (var1) {
         if (var2) {
            return;
         }
         try {
            me.octo.client.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII.a(this);
            var2 = true;
         } catch (kotlin.NoWhenBranchMatchedException var3) {
            throw (kotlin.NoWhenBranchMatchedException)a(var3);
         }
      }
      lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII = var2;
   }

   public final void e() {
      if (IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.d()) {
         IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl = lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII;
         return;
      }
      if (!lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII) {
         me.octo.client.utils.player.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.c("§c[ItemParser] Not initialized!");
         return;
      }
      if (IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl) {
         me.octo.client.utils.player.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.c("§c[ItemParser] Already running!");
         return;
      }
      lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI = IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl;
      lIlIIllIIIIIIIIlIllIllIllIIIlIlllIlIlIllIlIIlllIllIIIllllllIlIlIIlIIIllIIIlIIlIIIIlll = -1;
      IlIIlllIllIIlIlllIlIIlIIlIIIlllIIIllIlIllllllIlllIIIIIIlIlIIIIllIIlllIIlIlIIIIlllllII = 1;
      llIllIllIllllllIllIlIIIlIllIIlIlIllIllIllIIIllIIlIlIIIllllllllIllIlllllIlIIlIlIlllllI = 1;
      lllIlIIIIIllIIIIlllIlllIIIlllIllllIIIlIIlIlIIlllIIIIIlIllIlIlIlllIlIIlllIIlIlIIlllIlI = false;
      lIIIIIIlllIlllllIlllIllIIIlIlllIllIlIllIIIlllIlIllIlIllllllIIlIIlIlllIIIlIIIlIIlIlIIl.entrySet().clear();
      IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll.f();
      lIIlIlIlIllIlIIIlllIllllIllIIlllllIlIlIIlIIlIIlIIlllIlllIIllIIlllIIIIIlIIIIIlIlllllIl.f();
      lIlIIIlIlIllllIlIIllIIllIIIIllllIIlIIlllIlIIIlIIlIIIlllIlIllIIlIllllIIIlIlIllIIllIlll.f();
      IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl = true;
   }

   public final void f() {
      boolean normal = IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.e();
      if (normal && !IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl) return;
      IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl = !normal && IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl;
      lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI = IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl;
      if (normal) {
         LocalPlayer player = lIlIIIlIlIllllllIllllIIIIllIlllIIllIlllIlIIllIlllllllIllIIIIlIIIIIIIIllllIIIlllIlIlII.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII.player;
         if (player != null) player.closeContainer();
      }
      me.octo.client.utils.player.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.c("§e[ItemParser] Stopped");
   }

   public final boolean g() {
      return IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl;
   }

   public final void h() {
      boolean var1 = IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.e();
      try {
         if (var1) {
            if (!IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.exists()) {
               return;
            }

            IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.delete();
         }

         me.octo.client.utils.player.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.c("§a[ItemParser] Items cleared");
         lIIIIIIlllIlllllIlllIllIIIlIlllIllIlIllIIIlllIlIllIlIllllllIIlIIlIlllIIIlIIIlIIlIlIIl.entrySet().clear();
      } catch (Exception var2) {
         me.octo.client.utils.player.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.c("§c[ItemParser] Failed to clear: " + var2.getMessage());
      }
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static {
      char[] var20 = null; // PX-FIX
   pxClinit: {
      String[] var5 = new String[108];
      int var3 = 0;
      String var2 = "æ\u0010 ðÕÐç\u00801ÌjUéô\"W÷À\nðAÐgmss}\u0006òéçi\u0016\u0081\u0015\u0015²~\u0017\u009f\u0005I\u000eµÙ\u0094\u0016æÿ \rÕoçw12j\u008aé\u000f\"(à!\u0003\u001d±º\u000b¼vêzRmÿâÝ¾t\u0004ã×\u008d\u001f\u0005ç<¤#¼\u000bÔ¦ÞW\"R$Äë©Í*ÄUd\u009e]\u001dö9\u0013û.³a(3ÑÙï_qNGü»\u0004.\u001fèð\u0098/*¨,\u0094Ã\u0015¥\u009e¦Fù\u0004qóß\u009b\bl\u000e\u0010\u0095è\u001eÊæ\r¬TÈ\u000eÇ\u0099`\u0013ë3\f6\u0088\u0006iÞ\u007f@\u0010¡\u0005\u0014è\u0004úä\u0004\u009b\n\r\u0000\bP§~;\u007f32ó\bâs*¡Òw.¢\u000e¦òË\u0005¢ìÀy\u0005b\u0007À\u0003\u0006-¦n(ùÔñÇ¤5HêÅùæ \u0016±\u009e\u0019Â\u009b\u000fø\u0005\u0084â\u0016\u0001àãTøè\u000e\f\u0083¥?E'[\råh\u008d\u001cô±b@\u009dÆîB\u0010\u0094N^m\u0095²aò[\\\u001a¡>\u0010Yð\u0005ý2\bH\u008b\u0094%x\bØ$\u000e\u0097/ù\r$!ÝuôÑI¬'\u009d\u0012\u0018ßåb¦¦Å1Êl\n\u008f0ÕrNòÈ\u0005\u00001Mà;\u0005Äo\u000frç\u0005÷bKWF\u001f´@j<\u009cIÎ³\u0014ªÎ\u0099}m°q§»@\u009dGY\u0018\u0094«öû\u007fT\u0001\u0097\u000e\u009b~x'\u0014dÛÝ4ÄQ\u000e$É*\u008a$\u00advd\u0000Ñ\u009a÷\u008f²=òùAã\u009dô\u008cÇ=ðèi\u008dòHRÜ\u009b£\u0089\u001aæ¶\u008f\u009b\u0092»)\u008f*\b÷*1|H¨|\u0095\u0004$G¾²!\u0093z\u008e½\u0000y]µfj\u0080\u0081´n\u0089\u0015\u0080¹£\u0083ÙnqEzCÏÀ\bØîüä\t\u001a´HYËJöw\u009a\u0005\u000fX}\u0013\u008d+8àû(®Ë\u0088ãÜ ×Ø^EÔ|%ZÀÇ½\u0091\u0082aËuæ\u0083ÏõÈ\u0087T\u0099\fqç`Tê\u0000L¾'YÔ×h+Ã8âÊ\u0080\u0015Ü\u0006ÅßaG\u001aïcDLg\u0097ÔSÒ\u0099\r¸E\u008cÙ+\u0017êÀ\u009a¯\u0018\u0018>8\u009cÜß\u000f\u001f\u0083\u0082\u000e:{Ä\u00905\u0087ðó\u009cHQwû\u0013|þ\u0084(\u0096x(^áÜ\u001f\u0093\u009c¿Bã¿Ë \u001e¬þi-ükÂ÷\u0095\"þ\u0088{Op#»8X\u0016\u009b°ù=Bfd\u0016#i\u0005KÃ2\u0000i\u000e¸¨®A?\u00840µ:7í\u0001ã7\neg\u0014ô ûH´\u0099³-6Î:+\u0096«\u008fï<!ËèÝC¤½4\u0006\u0003«gU\u0003°X.\u0006\u0095i\u008a³5^PÓ^WM\r\u009e©\u0014\u0006Ìñ#)`Ùþê\u0011\u0000¸ÍËõµ\u001aè\\Â5£õ%\u009dØ\u0093¡\u0016\u001c4ÐÎ\u0014ß\\uÕÈ\f\r\u0016ª0NÈ\u0094û\u0010\u0088µF\u0005|>×cÒ\b\u008a\u0015\u001b¢~|^¤\"µ®J'\u0098*Nß\u0004'Ì(=[¸¦¦ih¨@H\u0083ó\u008c\u009a¼F\u009bð`|5\u0083\u0004«A¯à\u0005õåózì ª\u0092©fä\u0002ÁÚõ\u0087ò<úÙ@ç¹i\u0083Ç?\u0012\u0017ýJËÊÙÚìØó\"Ë\u0007\u0085\u0012a\u008cq\u000bã½0{¢1KóÉÏ¼\u0092\u0090rýF\u0088¶óRúxL}û¡\u0004¾T'U\u001b\u007fä\u0092(]'\u001e«á\u0097óZ\u0013\u008d\u009e¬n\u001b\u0099ÉÝ¬\u009e\u009d`4â\u0005À\u0083\u009e\u0097·\b\u0088\u008f[ñv\u0016_é\bg°#/\nÂ4Ø\u0007Ã2Ú¼-\u0007G\u0005Æ³\u0095\u0085\u0091\u000b0$ín\u0000\"\\\u00136\u0092\u0019\f/\nnÈrå=Ún¬zÂ\u0017¨¢\u001e¬Ã\u0018@¯oí ÄU±øÇ_\u008d¬\u0002\\\u0086%\u0006Ë\nÝ\u0012¹3.Ç\u000b\u0004\u0093Q¼w\r#}(c¡2+\u0092Ú\u0087.~Bê[Î\u0004j7¡\u009e\u0013øü5Û¤¢·Ôò;\u0082½pV_}&*\u000f¹Õæt\u0081\u0014ý^ó\u0007Ú¾D\u00037µ\u0082:õ.\u008b\u0096ê\u008bÂ\\K\u000eXøFvN\u008c¯ß\u000b3¡\u008dÞ\f4ÝÑ\u0006Ê\u001f\bÃ\u0086C\u008b³=âC\"ûò\u0083(¡Ëiãà PØ®EÊqæ\u001a»$¦\u0012\u0014m\u0019n\u00adH\u0092³\u0085\u0089\u0080?\u0019ì4atý@â\u0092\u0091\u008e~\u001dkýruûòPO\u00ad¯À)Á\"×B\u0006º\u0011\u0099\u007f©\"é\bñ¥`«ÔÄ\u0081+\u0084È\u008eS\nY¥\u0006¡Ì\f\u008aãhp\b\u0083@\u0006ÇW»\u009e;\tÝ;°¨Ôt\u0015°æ!\u0004Û|\u0089^ÿ\u0096e\u001fp¯ÂQ\u00065\t\u0002\u0005]\u0088::\u0080=\u0013Ôv_\u0099`×Ò¨\u0005\u009a/æ\u009dó\r\u000f¸êîKh\u0090\u0087\u009f7\u0082¶Y%ü\u001ccq½àê\u0086\u0090\f^Mo÷ò!àßOªÊ)y\u009fKÛ\u009f\f\u0081\u000b\u001b\u001c¢¯\u008eZz xdó~¯\u0001¨ºØ\u008bW½NéÖðk£Ññwce\u0096t\f'¹K@\bÖ\u001e[Q\u0097Ø#Õ9 êØ\u0011×\u0086¤ÏHF\u0080±d\u007f\u0005Æ\u0019\u008cÉ=î\u0082\u009f\u0005ub-\u0089^\u0010\u0005Wù^0ª\u0098<iÎ\u001dÆ½\u000b\u009cÙ\u000b\u009b\u008c_\f#þË\b\u00160r\u0005o\u007fé¥,\u000fAeÔ^K\u00054:K\u009b%¿\u0000©\u001f\tGÜ./\u0086\u0093ÖùM\u00071î\u0084'æt>\u001bô\u009eb!\u009dêîÇ\u0010$NHmW² ãXS\u001aÉ\rÛ}\u0096áð\u0005r\u0002'\u0086v\u001f'Û\u0018OÒ'\u0007~-\u0013é®\u0099\u008b,¥:5pþ\u008eñjç¤A{yM\u0012µ\u0003Y~q3\u0090Gî\u001a\f\u008dÜ+V¹\u0086ût!\u0091ý\u008e\u008fÆ\u0015tÉÁN¯\u001dåÔè|¨÷:ïà»i«ô\u0001\u0002«1\u008cp,\u008cô ¿\u00ad\r\u001c2ÞÂ\u0005\u00008 àUmú¤/<\u008e{å¾r\u008aÔ\u009cFß\u0004_Þô\u000f!4@\n\u00ad(\u0080V\u008b\u0093î_ÎnèôP÷\u008b¸öÊâKÉD4C3ÁN\u0004fc<³/AªÔ§K:4ÝKg% \u0000Z\u001f\u0082Gtõ¦/ÿ\"\u0085GÃü½È<ýYí\tùi\u008b{]¿-\u001bÙhÒY³\u0014®=\u000fo®g\u0013\u0010\u007f¿a£\u0086\u009aEv }\u0093A\u001c§\u0099\bÁÐöGD%TèF¹\u0096(\u0018°_9ú\u0093\u0017|äQ\u0012t$\n«Ï´Çä?ë±\u008eõ\u001f6\u0000:4\u0096H\u008f\u0093<®Ë\u0019Ý}¤t(ç\u0014jåz\u0018\u009f 4z\u0086\u0081\u009fF1;}\u009b\u009b¢½\t-ìyÑã\u009e\"Ì\u0089(\u008c¹\u0014zßÄ\u0001Lá¥æ^gr\túE)]¾\u0085~dLý\t\u0086í\u0081¥^»\"\u001c7\u007f\u0014>L\u009a\u0013\u009e¾\u009f\u001bW=õn\u001aç^\u000eTVÅ½1tü\u001b{s!/\u0082ë0æí OÕ'ç~1\u0013j®é\u008b\"¤ä%\u0019Ï$Ùk7O\u0001ª\t\reþq\u0001=Hý/æQÓKä\u0000æI\u009dh½\u00042îÛ9\u0006\u00adºE\u00889V\u0018á[À\u001dÉmd7A:d\u008b(/\u001a,ò¸ã\u0000_\u009fÌÝ\u001dDZt¹_ù¶¥\u001bh/ÁAf7\u0001W\u009dV6\u0087\u009b{\u0089¤áFÞ`\u0017\u00ad*¾½×:Âë?e*Õ\u0014\u0093Ð\u0083Z\u0005\f\u0013H¤§\féM6[Ý¥æV^=|ð";
      int var4 = "æ\u0010 ðÕÐç\u00801ÌjUéô\"W÷À\nðAÐgmss}\u0006òéçi\u0016\u0081\u0015\u0015²~\u0017\u009f\u0005I\u000eµÙ\u0094\u0016æÿ \rÕoçw12j\u008aé\u000f\"(à!\u0003\u001d±º\u000b¼vêzRmÿâÝ¾t\u0004ã×\u008d\u001f\u0005ç<¤#¼\u000bÔ¦ÞW\"R$Äë©Í*ÄUd\u009e]\u001dö9\u0013û.³a(3ÑÙï_qNGü»\u0004.\u001fèð\u0098/*¨,\u0094Ã\u0015¥\u009e¦Fù\u0004qóß\u009b\bl\u000e\u0010\u0095è\u001eÊæ\r¬TÈ\u000eÇ\u0099`\u0013ë3\f6\u0088\u0006iÞ\u007f@\u0010¡\u0005\u0014è\u0004úä\u0004\u009b\n\r\u0000\bP§~;\u007f32ó\bâs*¡Òw.¢\u000e¦òË\u0005¢ìÀy\u0005b\u0007À\u0003\u0006-¦n(ùÔñÇ¤5HêÅùæ \u0016±\u009e\u0019Â\u009b\u000fø\u0005\u0084â\u0016\u0001àãTøè\u000e\f\u0083¥?E'[\råh\u008d\u001cô±b@\u009dÆîB\u0010\u0094N^m\u0095²aò[\\\u001a¡>\u0010Yð\u0005ý2\bH\u008b\u0094%x\bØ$\u000e\u0097/ù\r$!ÝuôÑI¬'\u009d\u0012\u0018ßåb¦¦Å1Êl\n\u008f0ÕrNòÈ\u0005\u00001Mà;\u0005Äo\u000frç\u0005÷bKWF\u001f´@j<\u009cIÎ³\u0014ªÎ\u0099}m°q§»@\u009dGY\u0018\u0094«öû\u007fT\u0001\u0097\u000e\u009b~x'\u0014dÛÝ4ÄQ\u000e$É*\u008a$\u00advd\u0000Ñ\u009a÷\u008f²=òùAã\u009dô\u008cÇ=ðèi\u008dòHRÜ\u009b£\u0089\u001aæ¶\u008f\u009b\u0092»)\u008f*\b÷*1|H¨|\u0095\u0004$G¾²!\u0093z\u008e½\u0000y]µfj\u0080\u0081´n\u0089\u0015\u0080¹£\u0083ÙnqEzCÏÀ\bØîüä\t\u001a´HYËJöw\u009a\u0005\u000fX}\u0013\u008d+8àû(®Ë\u0088ãÜ ×Ø^EÔ|%ZÀÇ½\u0091\u0082aËuæ\u0083ÏõÈ\u0087T\u0099\fqç`Tê\u0000L¾'YÔ×h+Ã8âÊ\u0080\u0015Ü\u0006ÅßaG\u001aïcDLg\u0097ÔSÒ\u0099\r¸E\u008cÙ+\u0017êÀ\u009a¯\u0018\u0018>8\u009cÜß\u000f\u001f\u0083\u0082\u000e:{Ä\u00905\u0087ðó\u009cHQwû\u0013|þ\u0084(\u0096x(^áÜ\u001f\u0093\u009c¿Bã¿Ë \u001e¬þi-ükÂ÷\u0095\"þ\u0088{Op#»8X\u0016\u009b°ù=Bfd\u0016#i\u0005KÃ2\u0000i\u000e¸¨®A?\u00840µ:7í\u0001ã7\neg\u0014ô ûH´\u0099³-6Î:+\u0096«\u008fï<!ËèÝC¤½4\u0006\u0003«gU\u0003°X.\u0006\u0095i\u008a³5^PÓ^WM\r\u009e©\u0014\u0006Ìñ#)`Ùþê\u0011\u0000¸ÍËõµ\u001aè\\Â5£õ%\u009dØ\u0093¡\u0016\u001c4ÐÎ\u0014ß\\uÕÈ\f\r\u0016ª0NÈ\u0094û\u0010\u0088µF\u0005|>×cÒ\b\u008a\u0015\u001b¢~|^¤\"µ®J'\u0098*Nß\u0004'Ì(=[¸¦¦ih¨@H\u0083ó\u008c\u009a¼F\u009bð`|5\u0083\u0004«A¯à\u0005õåózì ª\u0092©fä\u0002ÁÚõ\u0087ò<úÙ@ç¹i\u0083Ç?\u0012\u0017ýJËÊÙÚìØó\"Ë\u0007\u0085\u0012a\u008cq\u000bã½0{¢1KóÉÏ¼\u0092\u0090rýF\u0088¶óRúxL}û¡\u0004¾T'U\u001b\u007fä\u0092(]'\u001e«á\u0097óZ\u0013\u008d\u009e¬n\u001b\u0099ÉÝ¬\u009e\u009d`4â\u0005À\u0083\u009e\u0097·\b\u0088\u008f[ñv\u0016_é\bg°#/\nÂ4Ø\u0007Ã2Ú¼-\u0007G\u0005Æ³\u0095\u0085\u0091\u000b0$ín\u0000\"\\\u00136\u0092\u0019\f/\nnÈrå=Ún¬zÂ\u0017¨¢\u001e¬Ã\u0018@¯oí ÄU±øÇ_\u008d¬\u0002\\\u0086%\u0006Ë\nÝ\u0012¹3.Ç\u000b\u0004\u0093Q¼w\r#}(c¡2+\u0092Ú\u0087.~Bê[Î\u0004j7¡\u009e\u0013øü5Û¤¢·Ôò;\u0082½pV_}&*\u000f¹Õæt\u0081\u0014ý^ó\u0007Ú¾D\u00037µ\u0082:õ.\u008b\u0096ê\u008bÂ\\K\u000eXøFvN\u008c¯ß\u000b3¡\u008dÞ\f4ÝÑ\u0006Ê\u001f\bÃ\u0086C\u008b³=âC\"ûò\u0083(¡Ëiãà PØ®EÊqæ\u001a»$¦\u0012\u0014m\u0019n\u00adH\u0092³\u0085\u0089\u0080?\u0019ì4atý@â\u0092\u0091\u008e~\u001dkýruûòPO\u00ad¯À)Á\"×B\u0006º\u0011\u0099\u007f©\"é\bñ¥`«ÔÄ\u0081+\u0084È\u008eS\nY¥\u0006¡Ì\f\u008aãhp\b\u0083@\u0006ÇW»\u009e;\tÝ;°¨Ôt\u0015°æ!\u0004Û|\u0089^ÿ\u0096e\u001fp¯ÂQ\u00065\t\u0002\u0005]\u0088::\u0080=\u0013Ôv_\u0099`×Ò¨\u0005\u009a/æ\u009dó\r\u000f¸êîKh\u0090\u0087\u009f7\u0082¶Y%ü\u001ccq½àê\u0086\u0090\f^Mo÷ò!àßOªÊ)y\u009fKÛ\u009f\f\u0081\u000b\u001b\u001c¢¯\u008eZz xdó~¯\u0001¨ºØ\u008bW½NéÖðk£Ññwce\u0096t\f'¹K@\bÖ\u001e[Q\u0097Ø#Õ9 êØ\u0011×\u0086¤ÏHF\u0080±d\u007f\u0005Æ\u0019\u008cÉ=î\u0082\u009f\u0005ub-\u0089^\u0010\u0005Wù^0ª\u0098<iÎ\u001dÆ½\u000b\u009cÙ\u000b\u009b\u008c_\f#þË\b\u00160r\u0005o\u007fé¥,\u000fAeÔ^K\u00054:K\u009b%¿\u0000©\u001f\tGÜ./\u0086\u0093ÖùM\u00071î\u0084'æt>\u001bô\u009eb!\u009dêîÇ\u0010$NHmW² ãXS\u001aÉ\rÛ}\u0096áð\u0005r\u0002'\u0086v\u001f'Û\u0018OÒ'\u0007~-\u0013é®\u0099\u008b,¥:5pþ\u008eñjç¤A{yM\u0012µ\u0003Y~q3\u0090Gî\u001a\f\u008dÜ+V¹\u0086ût!\u0091ý\u008e\u008fÆ\u0015tÉÁN¯\u001dåÔè|¨÷:ïà»i«ô\u0001\u0002«1\u008cp,\u008cô ¿\u00ad\r\u001c2ÞÂ\u0005\u00008 àUmú¤/<\u008e{å¾r\u008aÔ\u009cFß\u0004_Þô\u000f!4@\n\u00ad(\u0080V\u008b\u0093î_ÎnèôP÷\u008b¸öÊâKÉD4C3ÁN\u0004fc<³/AªÔ§K:4ÝKg% \u0000Z\u001f\u0082Gtõ¦/ÿ\"\u0085GÃü½È<ýYí\tùi\u008b{]¿-\u001bÙhÒY³\u0014®=\u000fo®g\u0013\u0010\u007f¿a£\u0086\u009aEv }\u0093A\u001c§\u0099\bÁÐöGD%TèF¹\u0096(\u0018°_9ú\u0093\u0017|äQ\u0012t$\n«Ï´Çä?ë±\u008eõ\u001f6\u0000:4\u0096H\u008f\u0093<®Ë\u0019Ý}¤t(ç\u0014jåz\u0018\u009f 4z\u0086\u0081\u009fF1;}\u009b\u009b¢½\t-ìyÑã\u009e\"Ì\u0089(\u008c¹\u0014zßÄ\u0001Lá¥æ^gr\túE)]¾\u0085~dLý\t\u0086í\u0081¥^»\"\u001c7\u007f\u0014>L\u009a\u0013\u009e¾\u009f\u001bW=õn\u001aç^\u000eTVÅ½1tü\u001b{s!/\u0082ë0æí OÕ'ç~1\u0013j®é\u008b\"¤ä%\u0019Ï$Ùk7O\u0001ª\t\reþq\u0001=Hý/æQÓKä\u0000æI\u009dh½\u00042îÛ9\u0006\u00adºE\u00889V\u0018á[À\u001dÉmd7A:d\u008b(/\u001a,ò¸ã\u0000_\u009fÌÝ\u001dDZt¹_ù¶¥\u001bh/ÁAf7\u0001W\u009dV6\u0087\u009b{\u0089¤áFÞ`\u0017\u00ad*¾½×:Âë?e*Õ\u0014\u0093Ð\u0083Z\u0005\f\u0013H¤§\féM6[Ý¥æV^=|ð"
         .length();
      char var1 = '(';
      int var8 = -1;

      label52:
      while (true) {
         byte var10000 = 22;
         String var10001 = var2.substring(++var8, var8 + var1);
         short var10002 = -1;

         while (true) {
            label47: {
               char[] var25 = var10001.toCharArray();
               int var10004 = var25.length;
               int var6 = 0;
               byte var28 = var10000;
               var20 = var25;
               int var14 = var10004;
               byte var34;
               char[] var38;
               int var10006;
               if (var10004 <= 1) {
                  var38 = var25;
                  var34 = var10000;
                  var10006 = var6;
               } else {
                  var28 = var10000;
                  var14 = var10004;
                  if (var10004 <= var6) {
                     break label47;
                  }

                  var38 = var25;
                  var34 = var10000;
                  var10006 = var6;
               }

               while (true) {
                  var38[var10006] = (char)(var38[var10006] ^ var34 ^ switch (var6 % 7) {
                     case 0 -> 17;
                     case 1 -> 127;
                     case 2 -> 2;
                     case 3 -> 73;
                     case 4 -> 1;
                     case 5 -> 54;
                     default -> 62;
                  });
                  var6++;
                  if (var28 == 0) {
                     var10006 = var28;
                     var38 = var20;
                     var34 = var28;
                  } else {
                     if (var14 <= var6) {
                        break;
                     }

                     var38 = var20;
                     var34 = var28;
                     var10006 = var6;
                  }
               }
            }

            String var30 = new String(var20).intern();
            switch (var10002) {
               case 0:
                  var5[var3++] = var30;
                  if ((var8 += var1) >= var4) {
                     a = var5;
                     b = new String[108];
                     IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl = new IlIIlIllIlIIlIIIIIlllIlIIllllIlllIlIIllllIlIIlIlIlIIIIIIIlIllIlIllIIIllIIIIllllIllIII();
                     lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI = IlIIlIllIlIIlIIIIIlllIlIIllllIlllIlIIllllIlIIlIlIlIIIIIIIlIllIlIllIIIllIIIIllllIllIII.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl;
                     IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII = new GsonBuilder().setPrettyPrinting().create();
                     var10002 = 4268;
                     short var31 = 13514;
                     IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI = new File("polinex/items.json");
                     IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll = new lIIllIIIlllIIIlIIIIllllllIIlllIIllllIIIllllllllIIlIIIlllIllllIlllIllIIIIIIllIIIlllIlI();
                     lIlIIllIIIIIIIIlIllIllIllIIIlIlllIlIlIllIlIIlllIllIIIllllllIlIlIIlIIIllIIIlIIlIIIIlll = -1;
                     IlIIlllIllIIlIlllIlIIlIIlIIIlllIIIllIlIllllllIlllIIIIIIlIlIIIIllIIlllIIlIlIIIIlllllII = 1;
                     llIllIllIllllllIllIlIIIlIllIIlIlIllIllIllIIIllIIlIlIIIllllllllIllIlllllIlIIlIlIlllllI = 1;
                     lIIIIIIlllIlllllIlllIllIIIlIlllIllIlIllIIIlllIlIllIlIllllllIIlIIlIlllIIIlIIIlIIlIlIIl = new JsonObject();
                     lIIlIlIlIllIlIIIlllIllllIllIIlllllIlIlIIlIIlIIlIIlllIlllIIllIIlllIIIIIlIIIIIlIlllllIl = new lIIllIIIlllIIIlIIIIllllllIIlllIIllllIIIllllllllIIlIIIlllIllllIlllIllIIIIIIllIIIlllIlI();
                     lIlIIIlIlIllllIlIIllIIllIIIIllllIIlIIlllIlIIIlIIlIIIlllIlIllIIlIllllIIIlIlIllIIllIlll = new lIIllIIIlllIIIlIIIIllllllIIlllIIllllIIIllllllllIIlIIIlllIllllIlllIllIIIIIIllIIIlllIlI();
                     break pxClinit;
                  }

                  var1 = var2.charAt(var8);
                  break;
               default:
                  var5[var3++] = var30;
                  if ((var8 += var1) < var4) {
                     var1 = var2.charAt(var8);
                     continue label52;
                  }

                  var2 = "÷Ê|Õ \n'¥W\u0016ØpÁ.Ynõ\u0002EUÑô«ï8\u001c\bãO«\n*¤Å\"ö\u009c¿÷Í ";
                  var4 = "÷Ê|Õ \n'¥W\u0016ØpÁ.Ynõ\u0002EUÑô«ï8\u001c\bãO«\n*¤Å\"ö\u009c¿÷Í ".length();
                  var1 = 30;
                  var8 = -1;
            }

            var10000 = 102;
            var10001 = var2.substring(++var8, var8 + var1);
            var10002 = 0;
         }
      }
   }
}

   private static Exception a(Exception var0) {
      return var0;
   }

   private static String a(int var0, int var1) {
      int var2 = (var0 ^ 4281) & 65535;
      if (b[var2] == null) {
         char[] var3 = a[var2].toCharArray();

         short var4 = switch (var3[0] & 0xFF) {
            case 0 -> 113;
            case 1 -> 43;
            case 2 -> 150;
            case 3 -> 181;
            case 4 -> 198;
            case 5 -> 110;
            case 6 -> 249;
            case 7 -> 25;
            case 8 -> 233;
            case 9 -> 88;
            case 10 -> 106;
            case 11 -> 187;
            case 12 -> 205;
            case 13 -> 132;
            case 14 -> 71;
            case 15 -> 80;
            case 16 -> 130;
            case 17 -> 191;
            case 18 -> 51;
            case 19 -> 89;
            case 20 -> 189;
            case 21 -> 86;
            case 22 -> 153;
            case 23 -> 175;
            case 24 -> 163;
            case 25 -> 69;
            case 26 -> 158;
            case 27 -> 176;
            case 28 -> 81;
            case 29 -> 38;
            case 30 -> 182;
            case 31 -> 91;
            case 32 -> 32;
            case 33 -> 241;
            case 34 -> 139;
            case 35 -> 215;
            case 36 -> 85;
            case 37 -> 167;
            case 38 -> 15;
            case 39 -> 94;
            case 40 -> 16;
            case 41 -> 236;
            case 42 -> 103;
            case 43 -> 55;
            case 44 -> 8;
            case 45 -> 18;
            case 46 -> 108;
            case 47 -> 101;
            case 48 -> 119;
            case 49 -> 157;
            case 50 -> 73;
            case 51 -> 56;
            case 52 -> 195;
            case 53 -> 138;
            case 54 -> 57;
            case 55 -> 40;
            case 56 -> 111;
            case 57 -> 179;
            case 58 -> 254;
            case 59 -> 239;
            case 60 -> 4;
            case 61 -> 217;
            case 62 -> 244;
            case 63 -> 196;
            case 64 -> 70;
            case 65 -> 211;
            case 66 -> 109;
            case 67 -> 173;
            case 68 -> 121;
            case 69 -> 177;
            case 70 -> 188;
            case 71 -> 147;
            case 72 -> 242;
            case 73 -> 222;
            case 74 -> 149;
            case 75 -> 206;
            case 76 -> 142;
            case 77 -> 238;
            case 78 -> 104;
            case 79 -> 134;
            case 80 -> 27;
            case 81 -> 26;
            case 82 -> 79;
            case 83 -> 50;
            case 84 -> 87;
            case 85 -> 114;
            case 86 -> 201;
            case 87 -> 2;
            case 88 -> 166;
            case 89 -> 31;
            case 90 -> 53;
            case 91 -> 154;
            case 92 -> 66;
            case 93 -> 209;
            case 94 -> 100;
            case 95 -> 180;
            case 96 -> 78;
            case 97 -> 192;
            case 98 -> 143;
            case 99 -> 247;
            case 100 -> 64;
            case 101 -> 105;
            case 102 -> 212;
            case 103 -> 133;
            case 104 -> 216;
            case 105 -> 145;
            case 106 -> 9;
            case 107 -> 49;
            case 108 -> 193;
            case 109 -> 22;
            case 110 -> 58;
            case 111 -> 45;
            case 112 -> 20;
            case 113 -> 118;
            case 114 -> 204;
            case 115 -> 203;
            case 116 -> 235;
            case 117 -> 21;
            case 118 -> 155;
            case 119 -> 185;
            case 120 -> 125;
            case 121 -> 28;
            case 122 -> 52;
            case 123 -> 232;
            case 124 -> 6;
            case 125 -> 131;
            case 126 -> 171;
            case 127 -> 84;
            case 128 -> 248;
            case 129 -> 237;
            case 130 -> 90;
            case 131 -> 184;
            case 132 -> 107;
            case 133 -> 234;
            case 134 -> 253;
            case 135 -> 227;
            case 136 -> 200;
            case 137 -> 34;
            case 138 -> 33;
            case 139 -> 255;
            case 140 -> 165;
            case 141 -> 124;
            case 142 -> 42;
            case 143 -> 246;
            case 144 -> 243;
            case 145 -> 75;
            case 146 -> 199;
            case 147 -> 0;
            case 148 -> 54;
            case 149 -> 97;
            case 150 -> 127;
            case 151 -> 202;
            case 152 -> 160;
            case 153 -> 39;
            case 154 -> 224;
            case 155 -> 218;
            case 156 -> 164;
            case 157 -> 128;
            case 158 -> 214;
            case 159 -> 62;
            case 160 -> 46;
            case 161 -> 67;
            case 162 -> 226;
            case 163 -> 178;
            case 164 -> 136;
            case 165 -> 72;
            case 166 -> 5;
            case 167 -> 231;
            case 168 -> 115;
            case 169 -> 23;
            case 170 -> 159;
            case 171 -> 172;
            case 172 -> 98;
            case 173 -> 162;
            case 174 -> 37;
            case 175 -> 140;
            case 176 -> 141;
            case 177 -> 47;
            case 178 -> 129;
            case 179 -> 250;
            case 180 -> 208;
            case 181 -> 220;
            case 182 -> 197;
            case 183 -> 83;
            case 184 -> 245;
            case 185 -> 65;
            case 186 -> 122;
            case 187 -> 24;
            case 188 -> 144;
            case 189 -> 251;
            case 190 -> 213;
            case 191 -> 44;
            case 192 -> 152;
            case 193 -> 229;
            case 194 -> 137;
            case 195 -> 183;
            case 196 -> 221;
            case 197 -> 68;
            case 198 -> 230;
            case 199 -> 228;
            case 200 -> 169;
            case 201 -> 82;
            case 202 -> 117;
            case 203 -> 151;
            case 204 -> 14;
            case 205 -> 76;
            case 206 -> 194;
            case 207 -> 13;
            case 208 -> 61;
            case 209 -> 19;
            case 210 -> 190;
            case 211 -> 207;
            case 212 -> 174;
            case 213 -> 210;
            case 214 -> 148;
            case 215 -> 102;
            case 216 -> 112;
            case 217 -> 161;
            case 218 -> 252;
            case 219 -> 60;
            case 220 -> 77;
            case 221 -> 156;
            case 222 -> 186;
            case 223 -> 126;
            case 224 -> 123;
            case 225 -> 3;
            case 226 -> 29;
            case 227 -> 30;
            case 228 -> 116;
            case 229 -> 48;
            case 230 -> 63;
            case 231 -> 59;
            case 232 -> 93;
            case 233 -> 36;
            case 234 -> 146;
            case 235 -> 225;
            case 236 -> 92;
            case 237 -> 168;
            case 238 -> 11;
            case 239 -> 12;
            case 240 -> 17;
            case 241 -> 120;
            case 242 -> 74;
            case 243 -> 135;
            case 244 -> 35;
            case 245 -> 95;
            case 246 -> 41;
            case 247 -> 99;
            case 248 -> 219;
            case 249 -> 1;
            case 250 -> 96;
            case 251 -> 223;
            case 252 -> 7;
            case 253 -> 170;
            case 254 -> 240;
            default -> 10;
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

   public static enum IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI {
      IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl,
      lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII,
      IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl,
      lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI,
      IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII,
      IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI,
      IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll,
      lIlIIllIIIIIIIIlIllIllIllIIIlIlllIlIlIllIlIIlllIllIIIllllllIlIlIIlIIIllIIIlIIlIIIIlll,
      IlIIlllIllIIlIlllIlIIlIIlIIIlllIIIllIlIllllllIlllIIIIIIlIlIIIIllIIlllIIlIlIIIIlllllII,
      llIllIllIllllllIllIlIIIlIllIIlIlIllIllIllIIIllIIlIlIIIllllllllIllIlllllIlIIlIlIlllllI,
      lIIIIIIlllIlllllIlllIllIIIlIlllIllIlIllIIIlllIlIllIlIllllllIIlIIlIlllIIIlIIIlIIlIlIIl,
      lllIlIIIIIllIIIIlllIlllIIIlllIllllIIIlIIlIlIIlllIIIIIlIllIlIlIlllIlIIlllIIlIlIIlllIlI,
      lIIlIlIlIllIlIIIlllIllllIllIIlllllIlIlIIlIIlIIlIIlllIlllIIllIIlllIIIIIlIIIIIlIlllllIl,
      lIlIIIlIlIllllIlIIllIIllIIIIllllIIlIIlllIlIIIlIIlIIIlllIlIllIIlIllllIIIlIlIllIIllIlll,
      IIllIlIIIIlIllllllllllIlIIllIIIIllIlIllIlllIIlIIlIIIIIlIlIIlIlIIlIllIllIIIIIllllIlIIl,
      llIIlIIIlIlIlIIIllIlIlllllllllIllIlIlIIIlIlIllIllIIIllIIlllllIIllIlIIlIllllIlIllIlllI,
      IllIlllIlIIlIlIllIlllIlIlIIIIIIIllllllIIIIIllIIIlIlIllllIlllIllIllllIllllIlllllIllIIl,
      IlIlIlIIIIIlIllllllIllIIIIllIlIIlIIIlllllIllIIlIIlIIIllIlIlIIllIlIIllIIllllIlIIllIlIl,
      IIllllIllllIIIIllIIlIllIIlIllIlIlllIlIlIlIIIllIllIllIllIlIIIlllIlllIlIllllIlIIlIIllll,
      IIllIlIlIlIIlIIIlIIIIlIlIllllIlIlIIIIlIIlIIlIIlllIllllllIlIIIlIllIllIlllIlIllIllIllIl,
      llIIllIIllIlIIlIIllllIlIlIIllIlIIIlIIlIIIIlIIIIllIllllIIlIIlllIllIllIlIllIIlllIlIlIlI,
      IllIIlllIIIlllllIlIIIllllIllIIlIIIIIlIIIIIIlIlllllllIIIlllIIllllIlIlIlIIlIlIIlllIllll,
      lllllIllllIlIIIIIIlllIIllllllIlIlIIlIIllIIlllllIIlIIIIIIlllllIIllllllllIIIlllIlllllll,
      llllllIIIlIlIIIllllIIIIllIIlIlIlIIIlIIlIlIIIlllIlIllIlllIIllIlIIIIIllIlIlIlIlllllllIl,
      lIIIIIllIllIllIllllIIlllIlIlllIIIlIllIlIlIIIIIIIIlIIllllIIIIIIIllIlIlIIIlIlIllIllIlll;
   

      private static boolean IIlllllIlIlIIIIIlIIlllllIIIIllIlIIIIllIIllIIIIllIIIIIIIIlllIllIllIlIllIIlllIlllIlIlll;

      public static IlIIlIllIlIIlIIIIIlllIlIIllllIlllIlIIllllIlIIlIlIlIIIIIIIlIllIlIllIIIllIIIIllllIllIII.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI[] a() {
         return (IlIIlIllIlIIlIIIIIlllIlIIllllIlllIlIIllllIlIIlIlIlIIIIIIIlIllIlIllIIIllIIIIllllIllIII.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI[])IIllIllIlllIlllIIllIlIIlllIlIIlIIIIIIIlIllIlIlIlIIIlIIIlllIIIIlIllIlIlIlllIIIllIllIll.clone();
      }

      public static IlIIlIllIlIIlIIIIIlllIlIIllllIlllIlIIllllIlIIlIlIlIIIIIIIlIllIlIllIIIllIIIIllllIllIII.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI a(
         String var0
      ) {
         return Enum.valueOf(
            IlIIlIllIlIIlIIIIIlllIlIIllllIlllIlIIllllIlIIlIlIlIIIIIIIlIllIlIllIIIllIIIIllllIllIII.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.class,
            var0
         );
      }

      @NotNull
      public static EnumEntries<IlIIlIllIlIIlIIIIIlllIlIIllllIlllIlIIllllIlIIlIlIlIIIIIIIlIllIlIllIIIllIIIIllllIllIII.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI> b() {
         return IIlllllIlIIlIllIllllIlIIlIIIlllllIIllIlIlIlIIIIlllIIlllIllIllIIIIIllllIIIIllllIIlIlII;
      }

      // $VF: Irreducible bytecode was duplicated to produce valid code
      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      private static final IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI[] IIllIllIlllIlllIIllIlIIlllIlIIlIIIIIIIlIllIlIlIlIIIlIIIlllIIIIlIllIlIlIlllIIIllIllIll = new IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI[]{IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl, lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII, IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl, lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI, IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII, IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI, IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll, lIlIIllIIIIIIIIlIllIllIllIIIlIlllIlIlIllIlIIlllIllIIIllllllIlIlIIlIIIllIIIlIIlIIIIlll, IlIIlllIllIIlIlllIlIIlIIlIIIlllIIIllIlIllllllIlllIIIIIIlIlIIIIllIIlllIIlIlIIIIlllllII, llIllIllIllllllIllIlIIIlIllIIlIlIllIllIllIIIllIIlIlIIIllllllllIllIlllllIlIIlIlIlllllI, lIIIIIIlllIlllllIlllIllIIIlIlllIllIlIllIIIlllIlIllIlIllllllIIlIIlIlllIIIlIIIlIIlIlIIl, lllIlIIIIIllIIIIlllIlllIIIlllIllllIIIlIIlIlIIlllIIIIIlIllIlIlIlllIlIIlllIIlIlIIlllIlI, lIIlIlIlIllIlIIIlllIllllIllIIlllllIlIlIIlIIlIIlIIlllIlllIIllIIlllIIIIIlIIIIIlIlllllIl, lIlIIIlIlIllllIlIIllIIllIIIIllllIIlIIlllIlIIIlIIlIIIlllIlIllIIlIllllIIIlIlIllIIllIlll, IIllIlIIIIlIllllllllllIlIIllIIIIllIlIllIlllIIlIIlIIIIIlIlIIlIlIIlIllIllIIIIIllllIlIIl, llIIlIIIlIlIlIIIllIlIlllllllllIllIlIlIIIlIlIllIllIIIllIIlllllIIllIlIIlIllllIlIllIlllI, IllIlllIlIIlIlIllIlllIlIlIIIIIIIllllllIIIIIllIIIlIlIllllIlllIllIllllIllllIlllllIllIIl, IlIlIlIIIIIlIllllllIllIIIIllIlIIlIIIlllllIllIIlIIlIIIllIlIlIIllIlIIllIIllllIlIIllIlIl, IIllllIllllIIIIllIIlIllIIlIllIlIlllIlIlIlIIIllIllIllIllIlIIIlllIlllIlIllllIlIIlIIllll, IIllIlIlIlIIlIIIlIIIIlIlIllllIlIlIIIIlIIlIIlIIlllIllllllIlIIIlIllIllIlllIlIllIllIllIl, llIIllIIllIlIIlIIllllIlIlIIllIlIIIlIIlIIIIlIIIIllIllllIIlIIlllIllIllIlIllIIlllIlIlIlI, IllIIlllIIIlllllIlIIIllllIllIIlIIIIIlIIIIIIlIlllllllIIIlllIIllllIlIlIlIIlIlIIlllIllll, lllllIllllIlIIIIIIlllIIllllllIlIlIIlIIllIIlllllIIlIIIIIIlllllIIllllllllIIIlllIlllllll, llllllIIIlIlIIIllllIIIIllIIlIlIlIIIlIIlIlIIIlllIlIllIlllIIllIlIIIIIllIlIlIlIlllllllIl, lIIIIIllIllIllIllllIIlllIlIlllIIIlIllIlIlIIIIIIIIlIIllllIIIIIIIllIlIlIIIlIlIllIllIlll};
   private static final EnumEntries<IlIIlIllIlIIlIIIIIlllIlIIllllIlllIlIIllllIlIIlIlIlIIIIIIIlIllIlIllIIIllIIIIllllIllIII.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI> IIlllllIlIIlIllIllllIlIIlIIIlllllIIllIlIlIlIIIIlllIIlllIllIllIIIIIllllIIIIllllIIlIlII = kotlin.enums.EnumEntriesKt.enumEntries(IIllIllIlllIlllIIllIlIIlllIlIIlIIIIIIIlIllIlIlIlIIIlIIIlllIIIIlIllIlIlIlllIIIllIllIll);

      public static void b(boolean var0) {
         IIlllllIlIlIIIIIlIIlllllIIIIllIlIIIIllIIllIIIIllIIIIIIIIlllIllIllIlIllIIlllIlllIlIlll = var0;
      }

      public static boolean d() {
         return IIlllllIlIlIIIIIlIIlllllIIIIllIlIIIIllIIllIIIIllIIIIIIIIlllIllIllIlIllIIlllIlllIlIlll;
      }

      public static boolean e() {
         boolean var0 = d();
         return !var0;
      }
   

  // PX-FIX synth restored from jar bytecode

  // PX-FIX synth restored from jar bytecode: anewarray + getstatic*/aastore
  public static final me.octo.client.IlIIlIllIlIIlIIIIIlllIlIIllllIlllIlIIllllIlIIlIlIlIIIIIIIlIllIlIllIIIllIIIIllllIllIII.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI[] c() { return new me.octo.client.IlIIlIllIlIIlIIIIIlllIlIIllllIlllIlIIllllIlIIlIlIlIIIIIIIlIllIlIllIIIllIIIIllllIllIII.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI[] { IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl, lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII, IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl, lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI, IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII, IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI, IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll, lIlIIllIIIIIIIIlIllIllIllIIIlIlllIlIlIllIlIIlllIllIIIllllllIlIlIIlIIIllIIIlIIlIIIIlll, IlIIlllIllIIlIlllIlIIlIIlIIIlllIIIllIlIllllllIlllIIIIIIlIlIIIIllIIlllIIlIlIIIIlllllII, llIllIllIllllllIllIlIIIlIllIIlIlIllIllIllIIIllIIlIlIIIllllllllIllIlllllIlIIlIlIlllllI, lIIIIIIlllIlllllIlllIllIIIlIlllIllIlIllIIIlllIlIllIlIllllllIIlIIlIlllIIIlIIIlIIlIlIIl, lllIlIIIIIllIIIIlllIlllIIIlllIllllIIIlIIlIlIIlllIIIIIlIllIlIlIlllIlIIlllIIlIlIIlllIlI, lIIlIlIlIllIlIIIlllIllllIllIIlllllIlIlIIlIIlIIlIIlllIlllIIllIIlllIIIIIlIIIIIlIlllllIl, lIlIIIlIlIllllIlIIllIIllIIIIllllIIlIIlllIlIIIlIIlIIIlllIlIllIIlIllllIIIlIlIllIIllIlll, IIllIlIIIIlIllllllllllIlIIllIIIIllIlIllIlllIIlIIlIIIIIlIlIIlIlIIlIllIllIIIIIllllIlIIl, llIIlIIIlIlIlIIIllIlIlllllllllIllIlIlIIIlIlIllIllIIIllIIlllllIIllIlIIlIllllIlIllIlllI, IllIlllIlIIlIlIllIlllIlIlIIIIIIIllllllIIIIIllIIIlIlIllllIlllIllIllllIllllIlllllIllIIl, IlIlIlIIIIIlIllllllIllIIIIllIlIIlIIIlllllIllIIlIIlIIIllIlIlIIllIlIIllIIllllIlIIllIlIl, IIllllIllllIIIIllIIlIllIIlIllIlIlllIlIlIlIIIllIllIllIllIlIIIlllIlllIlIllllIlIIlIIllll, IIllIlIlIlIIlIIIlIIIIlIlIllllIlIlIIIIlIIlIIlIIlllIllllllIlIIIlIllIllIlllIlIllIllIllIl, llIIllIIllIlIIlIIllllIlIlIIllIlIIIlIIlIIIIlIIIIllIllllIIlIIlllIllIllIlIllIIlllIlIlIlI, IllIIlllIIIlllllIlIIIllllIllIIlIIIIIlIIIIIIlIlllllllIIIlllIIllllIlIlIlIIlIlIIlllIllll, lllllIllllIlIIIIIIlllIIllllllIlIlIIlIIllIIlllllIIlIIIIIIlllllIIllllllllIIIlllIlllllll, llllllIIIlIlIIIllllIIIIllIIlIlIlIIIlIIlIlIIIlllIlIllIlllIIllIlIIIIIllIlIlIlIlllllllIl, lIIIIIllIllIllIllllIIlllIlIlllIIIlIllIlIlIIIIIIIIlIIllllIIIIIIIllIlIlIIIlIlIllIllIlll }; }
}


   static void a(IlIIlIllIlIIlIIIIIlllIlIIllllIlllIlIIllllIlIIlIlIlIIIIIIIlIllIlIllIIIllIIIIllllIllIII p0, List p1, String p2, boolean p3, int p4, Object p5) {
      boolean alternate = IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.d();
      if (alternate) {
         p3 = (p4 & 4) != 0;
      } else if ((p4 & 4) != 0) {
         p3 = true;
      }
      p0.a(p1, p2, p3);
      if (alternate) me.octo.client.utils.lllIlIIllIlIIIIIllllIllIlllllIlIIIIIIlIlIllIIlIIlllIllIlllllIIIIIIlIIIIIlIllllIlllIll.b(new me.octo.client.utils.lllIlIIllIlIIIIIllllIllIlllllIlIIIIIIlIlIllIIlIIlllIllIlllllIIIIIIlIIIIIlIllllIlllIll[5]);
   }
}
