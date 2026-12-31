package me.octo.client;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import me.octo.client.events.impl.IIIIlllIlllIllIlllIIlIlIlIIIlIlIlllIlIlIlIIIlIlIllIlllIlIllllIlIlIIllllIllIllIlIIlIIl;
import me.octo.client.events.impl.IlIIIlIlIIlIlllIlIIlIIllIllIlllllIIIlIllllIlIIIlIlIlllllIIIIIllIlllIlIlllllIlllIlIIll;
import me.octo.client.events.impl.base.annotations.SubscribeEvent;
import me.octo.client.utils.IIlllIllIIllIIllIlIIlIlIlIlllllllIllIllIIIIllllIlIIIIIIlIllIIlllIlIlIIIIllllIlllllIIl;
import me.octo.client.utils.IlIIIlIIIllIlIIIlIIIlIIIIlIIIlIIllIIIlIIlIIIlIllIllIIllIlIIIlllllIlllllIlIlIllIIIIIII;
import me.octo.client.utils.IllllIIIIIlllIIllIIIIIllIlIllllIIIIllIlIlIIllIIIlllllIIIIIIIIlIIlIlIIIIIlIllIIIlIlIlI;
import me.octo.client.utils.IllllIIlIIIlIIIIlIlIIlIIIllIllIIIIIlIIIllIlIIlIllllllIIIlllllIIIIlIllIlIlllIllIIIIIll;
import me.octo.client.utils.lIIllIIIlllIIIlIIIIllllllIIlllIIllllIIIllllllllIIlIIIlllIllllIlllIllIIIIIIllIIIlllIlI;
import me.octo.client.utils.lIIllIlIIllIIIlIIlIIlIIllIIllIIIllIIIlIlIIlIlIlIlIlIllIllIlIIlIIIllIlIIIlIIlIIlIIIlII;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import net.minecraft.network.protocol.game.ClientboundSystemChatPacket;
import java.util.Collection;
import net.minecraft.world.inventory.ContainerInput;
import me.octo.client.utils.IIIlIIIIlIlIIllIIIIIlIlllIIIIlllIllllIllllIllllIIllllIlIIIlIlIIIIIIlllIIIlllIllIIIlII;
import me.octo.client.utils.IIllIIIlIllllIlIlIIIlIIIlIIIlIIllIIllIIlIllIIIIlIlIIllIIllIIllllIlIIllIIIIIIllIllIlll;
import me.octo.client.utils.IlIIIllIllIIIIIIIIllIIIIIlIlIIIlIllIlllIlIlIlIIIllIlIIIlIIlIlIllIllIIlllIlllIllllIlIl;
import me.octo.client.utils.player.IllIIlIllIIIllIlIIlIIIlllllllllIIIIIIIIIlIlllIIIlIlIIIlIlIIlllIIIlIllllIIlIlIIlIlllIl;
import net.minecraft.world.item.ItemStack;
import java.util.Iterator;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.player.RemotePlayer;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.world.entity.Entity;
import me.octo.client.utils.dwarven.PolinexDwarvenRouteRecovery;
import me.octo.client.utils.commission.PolinexDwarvenClaimPriorityGuard;
import me.octo.client.utils.dwarven.PolinexDwarvenSlayerTravelRecovery;
import net.minecraft.world.inventory.Slot;
import kotlin.text.StringsKt;
import me.octo.client.utils.lIIllIIIlIlIIIlIIIIIlIlIIlIIIIIIIIlIIllIIIIlIlllIIllIIllIIlllllllIIllIllIlllllIlIlIII;

public final class IIlIIllIlIlllllIIIllllllIlIlIlIIIIllIlIIIlIllIIIllIllIlllIlIIIlllIllIIlIIIIIIIllllIIl
   extends lIllIIIIIlIIllIlllIIlIIIIIlIlIlIlIIIllIIlIlIlIIIIIIlllIIIlIllIlIIlIIllIIllIlIIIIIlIll {

   @NotNull
   public static IIlIIllIlIlllllIIIllllllIlIlIlIIIIllIlIIIlIllIIIllIllIlllIlIIIlllIllIIlIIIIIIIllllIIl.IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll IIIllIIlIIlllllIlIlIIIIllIIIIlIlIlllIlIlIlIlIIlIIIlIIllIllIIIIIllllllIlIlIIIIIIIlllll;
   @Nullable
   private IlIIIlIIIllIlIIIlIIIlIIIIlIIIlIIllIIIlIIlIIIlIllIllIIllIlIIIlllllIlllllIlIlIllIIIIIII lIIlIIIIIIIIIIlIlllIlIlIIlllIlIllIIIIIlllIlIlIlllIIIlIlllllllllllllllllllIIIllIIIlIIl;
   @Nullable
   private IlIIIlIIIllIlIIIlIIIlIIIIlIIIlIIllIIIlIIlIIIlIllIllIIllIlIIIlllllIlllllIlIlIllIIIIIII IIllIIllIllIIlIlIlIllIlIIlIIlIIlIIIIIlIIIIIllIllIIIIIllllIIIlIIllllIIIIllIIllIllIllll;
   @Nullable
   private IllllIIlIIIlIIIIlIlIIlIIIllIllIIIIIlIIIllIlIIlIllllllIIIlllllIIIIlIllIlIlllIllIIIIIll IIIlIIllIIlIlIlIlllIIIIlIlIIIIlIllllllIIlllIllIlllIlIllIIllllIIIllllIIlIlIllIIIIllIll;
   private boolean lIIIIlIIIIlIIllIlIlIIlIlIlIIlIIlIllIIllllIlIllIllIIllIIIIllllllIlIlIlIIllIIlIIIlIlllI;
   private boolean llIlllIlIlllllllIlllIIlllIlIIIllllIIlIlIIIIIIIIlIIIIIIIIlIIllIIIIIIIIlIllllIlllIlllIl;
   @NotNull
   private final ArrayList<BlockPos> lIlIIlIIIlIllIIIlIIIIlllllllllIIlllIlIllllIIIIIIlIlIIlIIIIIllIllllIllllIlllIlIlIlllII;
   @NotNull
   private final HashSet<Pair<String, BlockPos>> IIIIIIIIllIllIIIlIllIllllIlIIlIIIIllIIIIIllIIIllIIlllIIlIIIlIIllIIllIIlIlIIIIIIIlllII;
   @NotNull
   private final lIIllIIIlllIIIlIIIIllllllIIlllIIllllIIIllllllllIIlIIIlllIllllIlllIllIIIIIIllIIIlllIlI lIlIlIIllIIIllIIlllllIlIIlIllIlIIlIllIIIlIIlllIlIllllllllllIIIIlIIIlIllIIlIlIlIlIlIIl;
   @NotNull
   private final lIIllIIIlllIIIlIIIIllllllIIlllIIllllIIIllllllllIIlIIIlllIllllIlllIllIIIIIIllIIIlllIlI IllllIlIIllIlIlIlllIlllIIllIIlIllIIlIIIIllIllIIIIllIIlIlIlIIlIllIIIllIlIllIlIlllIlIll;
   @NotNull
   private final lIIllIIIlllIIIlIIIIllllllIIlllIIllllIIIllllllllIIlIIIlllIllllIlllIllIIIIIIllIIIlllIlI lllIIllIIIlIllIllIlllIIlllIIIIlIIIllIIIlIlIIlIIlIllIlllIIllIlIllllIIlIIIllllIllIlIllI;
   private int lIIIIIIIllIllIlIIIlllIlIIlIIllIllllIlIlIIlIIllIIllIIIlIIlllIlIIIIIlllllIllllllIIlIllI;
   private int IllIIlIllIIIlIllIlIIlIIIIlllIIIIIIlIllIllIllIIlIIIIIlIIIlIIlllIlllIIlllIIIlIIlIlIlIII;
   private int lIIIlIlIlIIlIIlIllIlIIlllIIIlIIlIlIIIlIlIIlIllIlllllIllIIIIlIlIlIIllIllIlIllIlIIIIIll;
   private boolean IIIIlIIIlIllllIlIIlIlIlllllIIlIllIIIlIlllIIllIIlIIIIlIIlIIIIIIlllIIlIlIllIIlIIIllllIl;
   @Nullable
   private BlockPos lllIIllIIlIIIlllIIlllIIIlIlIllIIIlIIIllIlllIIlIIIlIlIlIIlllIIlllIlIlllIlIIlllIlIIIIIl;
   @Nullable
   private IllllllIllIIIllIllIIlIIIllIllIlIlIlIllllllllIIlllIllllIllIlIIIIlIIlIIIlIIlIlIIlIIIIlI.IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll llIIIlIIlllllllllllIIllllIllIIIIlIlIIIlIlllIlIllIIlIlIllIlIIllllIllIIlllIlllllllIlIlI;
   private long IllllIlIIIIIIIlIllIlIIIlIllIIlllIIllIIllIIIIIllIIIlIllIlIlIIIlIIIIIlIIIlllIllllllIIII;
   @Nullable
   private IIlIIllIlIlllllIIIllllllIlIlIlIIIIllIlIIIlIllIIIllIllIlllIlIIIlllIllIIlIIIIIIIllllIIl.llIlIllIllIllIlIllllIIlIlllIIIlllIlIllIllIIlIIIlIIlIIllllllIIlIlIIllIIIlIlIllIIllIllI IllIllIIllIlllIIIllllIllIIIlIIIIllllIIllIlIIIIIIIIlIIllllllIIIllIIIIlIlIlIIlIlIlIlIll;
   @Nullable
   private IlIIIlIIIllIlIIIlIIIlIIIIlIIIlIIllIIIlIIlIIIlIllIllIIllIlIIIlllllIlllllIlIlIllIIIIIII IllIIlIlIlIlIIllIIllIIIIIIIIIlllIIlllIlIllIIlIlllIIIIIlIllllIIlIlIllllIllllllIIIIIllI;
   private int IIIIIlIIIIllllIlIIIllIIIlIIllIIllIllIIlIIlIllIllIIIIlllIIIlIllIlIllIlllIllIlIllIlllll;
   @NotNull
   private final List<Pair<String, Vec3>> llIllllIIlllIlIIllIIIIIIIIIIlIIlIlIllIIlIIlIlIlIllIllllllllIIllllIlIllIllIIIIllIIIlll;
   @NotNull
   private static IIlIIllIlIlllllIIIllllllIlIlIlIIIIllIlIIIlIllIIIllIllIlllIlIIIlllIllIIlIIIIIIIllllIIl IIllIIIIIIlllIIlIIlIIllIlllIlIllIlIllIlIIIlIllIIIlIIllllIIIlllIIIIlIlIlIllIIIllIllIll;
   @NotNull
   private static List<String> IlllllIlIIIIIIlIIIllIIIIIIIIIIIllIllllllIIlIIllIIIIIIlllllIIIIIlIlllIIIlIllIlllIllllI;
   @NotNull
   private static List<String> lIIIIIllllIlIllIllIIIlIlIlIlllIIlIIIIIIIIlIlIllIlIIlIIIIlIIIIlIIIIIIIllIlIIIIIlllIIIl;
   @NotNull
   private static List<String> lIllllIIIlIllIIIllllIIIlIIIlllIIlllIIllllIIlllIlllIIlIIIllIlllIllIlllIlIIIIIlIIIIIIll;
   @NotNull
   private static List<String> llIIIIlIlIllIllIllIIIlIllIIlIIlIIllIlIlIIIllIllIlIIllIllIIlIIIIllIIIIllIIIIIIIIlIllII;
   @NotNull
   private static Set<IllllllIllIIIllIllIIlIIIllIllIlIlIlIllllllllIIlllIllllIllIlIIIIlIIlIIIlIIlIlIIlIIIIlI.IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll> IlIIlIlIIllIllllllIlIIlIIIIIllIIIIIIlIIIIllIIIIlIIlIIIIIlIlllIlIlIlIllIIIIlIIIllIIIIl;
   @NotNull
   private static Set<IllllllIllIIIllIllIIlIIIllIllIlIlIlIllllllllIIlllIllllIllIlIIIIlIIlIIIlIIlIlIIlIIIIlI.IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll> IlIIlIIllIIlllIllllllIlIllIIlllIIlIlIIlllIlIllIIIllIlIIllllIlIIIlIlIlllIllIllIlllllII;
   private static long IlIllIIlllIIlIlIIIlllIlIlllIIlIlIIlIlllIIIllllIlIllIIlIlIlIIIIIIIllIlIIlIllIIlllIIllI = 900000L;
   private static long IIIIlIlllIIlllIIIIlllIlIIlllIIlIIlllllIlIIllIIIlllIIlIIlIIlIlIllIIIllIIlIlIIllIIIlIlI = 10000L;
   private static long llIlllIIIIlllllIIIlIIIlIIIIllIllIIIlIlIIIllIIlIlllIIlllIIIlIIIIlIIIlIlIllllIllIlIllIl = 3000L;
   private static int IIlIIIIlllIlIIIlllllllIIIIllIllIIlIIllIlIlllIlIlllIIlllIlIllIllIIIIIIIlllIlIlllllIIII = 2000;
   private static int lIllIIllIIllIIIlIlIlIIlllllllIllIIllIlIlIIlIlIIlIIlllIIlIlIIlIllIlIllIllIIllIlllIIlII = 4;
   private static double lIlIllIIlIlIIIIlIIIllIIIIIIlIIlIIlIlIIllIIllllllIlIIIIIlllllIlIlIIIllIlIlIIlllllIllII = 0.8;
   private static String[] j;
   private static String[] k;

   public IIlIIllIlIlllllIIIllllllIlIlIlIIIIllIlIIIlIllIIIllIllIlllIlIIIlllIllIIlIIIIIIIllllIIl() {
      super(
         "Dwarven Commission Macro",
         "Completes commissions in the Dwarven Mines.",
         me.octo.client.IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI,
         "Dwarven Mines",
         null,
         null,
         true,
         new IIlIIIIlllIIlIlIIlllllIllllllIIllllIllllIlIlIIllIlIIIIIIIllllIllIIlllIIIIlllIIlllIlll[]{IIlIlIllllIlllIIlIIlIlIlllIIIIlllllllIIIIIIIIllIIllIlllllIIIllIlIlIIIlIlIlllIllIllIlI.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.a(), IIlIlIllllIlllIIlIIlIlIlllIIIIlllllllIIIIIIIIllIIllIlllllIIIllIlIlIIIlIlIlllIllIllIlI.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.d(), IIlIlIllllIlllIIlIIlIlIlllIIIIlllllllIIIIIIIIllIIllIlllllIIIllIlIlIIIlIlIlllIllIllIlI.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.e(), IIlIlIllllIlllIIlIIlIlIlllIIIIlllllllIIIIIIIIllIIllIlllllIIIllIlIlIIIlIlIlllIllIllIlI.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.f(), IIlIlIllllIlllIIlIIlIlIlllIIIIlllllllIIIIIIIIllIIllIlllllIIIllIlIlIIIlIlIlllIllIllIlI.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.g()},
         48,
         null
      );
      this.lIlIIlIIIlIllIIIlIIIIlllllllllIIlllIlIllllIIIIIIlIlIIlIIIIIllIllllIllllIlllIlIlIlllII = new ArrayList<>();
      this.IIIIIIIIllIllIIIlIllIllllIlIIlIIIIllIIIIIllIIIllIIlllIIlIIIlIIllIIllIIlIlIIIIIIIlllII = new HashSet<>();
      this.lIlIlIIllIIIllIIlllllIlIIlIllIlIIlIllIIIlIIlllIlIllllllllllIIIIlIIIlIllIIlIlIlIlIlIIl = new lIIllIIIlllIIIlIIIIllllllIIlllIIllllIIIllllllllIIlIIIlllIllllIlllIllIIIIIIllIIIlllIlI();
      this.IllllIlIIllIlIlIlllIlllIIllIIlIllIIlIIIIllIllIIIIllIIlIlIlIIlIllIIIllIlIllIlIlllIlIll = new lIIllIIIlllIIIlIIIIllllllIIlllIIllllIIIllllllllIIlIIIlllIllllIlllIllIIIIIIllIIIlllIlI();
      this.lllIIllIIIlIllIllIlllIIlllIIIIlIIIllIIIlIlIIlIIlIllIlllIIllIlIllllIIlIIIllllIllIlIllI = new lIIllIIIlllIIIlIIIIllllllIIlllIIllllIIIllllllllIIlIIIlllIllllIlllIllIIIIIIllIIIlllIlI();
      this.lIIIIIIIllIllIlIIIlllIlIIlIIllIllllIlIlIIlIIllIIllIIIlIIlllIlIIIIIlllllIllllllIIlIllI = 500;
      this.IllIIlIllIIIlIllIlIIlIIIIlllIIIIIIlIllIllIllIIlIIIIIlIIIlIIlllIlllIIlllIIIlIIlIlIlIII = 500;
      this.llIllllIIlllIlIIllIIIIIIIIIIlIIlIlIllIIlIIlIlIlIllIllllllllIIllllIlIllIllIIIIllIIIlll = CollectionsKt.listOf(
         TuplesKt.to("e78c25ac8d793a73af31e5da3e8bf2d63a6c0026fde9a9682fc9caf615540c79", new Vec3(42.5, 134.5, 22.5)),
         TuplesKt.to("e1172b17eb3318b841fa94be0b8fbd0b7cddb5add1d2b35ad5e6adc8ab7d5206", new Vec3(171.5, 150.0, 31.5)),
         TuplesKt.to("c765fee97bcfae7c136b6a6b8ca95381af964d6aebc08bfdd2350af78e2cf51a", new Vec3(-72.5, 153.0, -10.5)),
         TuplesKt.to("38dfab2a93e5b5030003cdb1e3ab82c115ae1fca75b45d756e274e0af2af5f50", new Vec3(58.5, 198.0, -8.5)),
         TuplesKt.to("9a43322511f4bba710bd78c98c90e83ac92a2da0f05a0a6951089bace0cf203a", new Vec3(-132.5, 174.0, -50.5))
      );
   }

   @NotNull
   @Override
   protected lIIllIIlIllIIllIIlIIIIIlIlIlllIIIlllllllllIlIllIIIIlllllllllIlIllIIIlIlllllllIlllIlll aL() {
      return new lIIllIIlIllIIllIIlIIIIIlIlIlllIIIlllllllllIlIllIIIIlllllllllIlIllIIIlIlllllllIlllIlll(true, true, true, false, false, null, 56, null);
   }

   @Override
   protected void aD() {
      IllllllIllIIIllIllIIlIIIllIllIlIlIlIllllllllIIlllIllllIllIlIIIIlIIlIIIlIIlIlIIlIIIIlI.a(
         this, "Dwarven commission travel", IllllllIllIIIllIllIIlIIIllIllIlIlIlIllllllllIIlllIllllIllIlIIIIlIIlIIIlIIlIlIIlIIIIlI.IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII,
         (Function0<Long>)() -> a(this), 5000L, false, false,
         () -> b(this), new llIlllIlIIIIlIlIIIIlIIIlIIIIIIlIlIIIIlIllIllllllIlIIlIIIlllIIlllIIllIIIIllIllllIlIIII(this), 48, null
      );
      IllllllIllIIIllIllIIlIIIllIllIlIlIlIllllllllIIlllIllllIllIlIIIIlIIlIIIlIIlIlIIlIIIIlI.a(
         this, "Dwarven commission emissary", IllllllIllIIIllIllIIlIIIllIllIlIlIlIllllllllIIlllIllllIllIlIIIIlIIlIIIlIIlIlIIlIIIIlI.IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll.lIIlllIlIIlIIIllIllllllIIIIIIllIIllIIIIIllIllIllllllIIlIIlIIIlllIIIIIlIIllIlIIIIIIIlI,
         120000L, 0L, true, false,
         () -> c(this), new lIlIIIlIlIllllllIllllIIIIllIlllIIllIlllIlIIllIlllllllIllIIIIlIIIIIIIIllllIIIlllIlIlII(this), 40, null
      );
      IllllllIllIIIllIllIIlIIIllIllIlIlIlIllllllllIIlllIllllIllIlIIIIlIIlIIIlIIlIlIIlIIIIlI.a(
         this, "Dwarven commission pigeon", IllllllIllIIIllIllIIlIIIllIllIlIlIlIllllllllIIlllIllllIllIlIIIIlIIlIIIlIIlIlIIlIIIIlI.IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll.lIlllllIIIIlllllIlIIIIIIIllllIlIllIllIIlIIIIIIIIIlIlIIIlIIlIlIIIlIlllIllIIllIllIllllI,
         15000L, 0L, true, false,
         () -> d(this), new lllIlIIIIllIIIlIllIllIlIIlIllIIlIlllIIlllIlIllIllIllIIIlllIIlIIIlIIIlIllIlllIIllIIIlI(this), 40, null
      );
      IllllllIllIIIllIllIIlIIIllIllIlIlIlIllllllllIIlllIllllIllIlIIIIlIIlIIIlIIlIlIIlIIIIlI.a(
         this, "Dwarven commission route", IllllllIllIIIllIllIIlIIIllIllIlIlIlIllllllllIIlllIllllIllIlIIIIlIIlIIIlIIlIlIIlIIIIlI.IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll.lllllIllllIlIIIIIIlllIIllllllIlIlIIlIIllIIlllllIIlIIIIIIlllllIIllllllllIIIlllIlllllll,
         60000L, 0L, false, false,
         () -> e(this), new lllIlIIllIlIIIIIllllIllIlllllIlIIIIIIlIlIllIIlIIlllIllIlllllIIIIIIlIIIIIlIllllIlllIll(this), 56, null
      );

      int var1 = llIIllIlIIIIllIIlIIIlIllIllIllIIIllllIIlIIlIlIllIIllIIlIlIIIllllllllIIIIllIIlIIlIlIll.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.d();
      IllllllIllIIIllIllIIlIIIllIllIlIlIlIllllllllIIlllIllllIllIlIIIIlIIlIIIlIIlIlIIlIIIIlI.a(
         this, "Dwarven commission mining", IllllllIllIIIllIllIIlIIIllIllIlIlIlIllllllllIIlllIllllIllIlIIIIlIIlIIIlIIlIlIIlIIIIlI.IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll.IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll,
         15000L, 0L, (Function0<Boolean>)() -> f(this), false, false,
         () -> g(this), new IlIllIIllIIIlllIlIIlIlIIIIIIlIIlIIlllIIIlIllIllllIlIIlIIlllIIIllIllIllIIlIIIlllllIllI(this), 104, null
      );
      IllllllIllIIIllIllIIlIIIllIllIlIlIlIllllllllIIlllIllllIllIlIIIIlIIlIIIlIIlIlIIlIIIIlI.a(
         this, "Dwarven commission combat", SetsKt.setOf(IllllllIllIIIllIllIIlIIIllIllIlIlIlIllllllllIIlllIllllIllIlIIIIlIIlIIIlIIlIlIIlIIIIlI.IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll.IlllllIllIlIIlIllllIlIlIIlIIllIlIIlIIllIlllllllllIlIIlIIlIlIlIIIllIlIllllIIIlIIlllIIl, IllllllIllIIIllIllIIlIIIllIllIlIlIlIllllllllIIlllIllllIllIlIIIIlIIlIIIlIIlIlIIlIIIIlI.IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll.IlllIIllIlIllIIllIIIIlIlIllIlIIlllIIIIlIIIIIIIIIIlIlIIlllIllIlIlIlIllIIllIIlIIlIllllI),
         60000L, 0L, (Function0<Boolean>)() -> h(this), false, false,
         () -> i(this), new llIIlllIIllIlllllllIllIlIIIIllllllIlIlIIllllllIllllIIIIlIIIlllllIlllIlIIlIlIllIIIlIIl(this), 104, null
      );
      IllllllIllIIIllIllIIlIIIllIllIlIlIlIllllllllIIlllIllllIllIlIIIIlIIlIIIlIIlIlIIlIIIIlI.a(
         this, "Dwarven commission completion", IlIIlIIllIIlllIllllllIlIllIIlllIIlIlIIlllIlIllIIIllIlIIllllIlIIIlIlIlllIllIllIlllllII,
         900000L, 0L, null, true, false,
         IIlIIllIlIlllllIIIllllllIlIlIlIIIIllIlIIIlIllIIIllIllIlllIlIIIlllIllIIlIIIIIIIllllIIl::bE, new IllIIlIIIIlIIIlIlIlllllIIIIlllllIlIllIllIIllIIlllIllllIIIlIIIllIIlIIIIllIlIlIIIlllIll(this), 16, null
      );
      if (me.octo.client.utils.lllIlIIllIlIIIIIllllIllIlllllIlIIIIIIlIlIllIIlIIlllIllIlllllIIIIIIlIIIIIlIllllIlllIll.f() == null) {
         llIIllIlIIIIllIIlIIIlIllIllIllIIIllllIIlIIlIlIllIIllIIlIlIIIllllllllIIIIllIIlIIlIlIll.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.b(++var1);
      }
   }

   @Override
   public void aC() {
      if (PolinexDwarvenClaimPriorityGuard.shouldForceClaimState() && this.W() != IllllllIllIIIllIllIIlIIIllIllIlIlIlIllllllllIIlllIllllIllIlIIIIlIIlIIIlIIlIlIIlIIIIlI.IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll.lIlllllIIIIlllllIlIIIIIIIllllIlIllIllIIlIIIIIIIIIlIlIIIlIIlIlIIIlIlllIllIIllIllIllllI) {
         this.bz();
         return;
      }
      int var1 = llIIllIlIIIIllIIlIIIlIllIllIllIIIllllIIlIIlIlIllIIllIIlIlIIIllllllllIIIIllIIlIIlIlIll.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.c();
      if (var1 == 0) {
         return;
      }
      LocalPlayer var2 = this.ap().player;
      if (var2 == null) {
         return;
      }
      if (me.octo.client.utils.player.IllIIlIIIIlIIIlIlIlllllIIIIlllllIlIllIllIIllIIlllIllllIIIlIIIllIIlIIIIllIlIlIIIlllIll.n()) {
         me.octo.client.utils.player.llIIlllIIllIlllllllIllIlIIIIllllllIlIlIIllllllIllllIIIIlIIIlllllIlllIlIIlIlIllIIIlIIl.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.t();
         return;
      }

      if ((this.W() == IllllllIllIIIllIllIIlIIIllIllIlIlIlIllllllllIIlllIllllIllIlIIIIlIIlIIIlIIlIlIIlIIIIlI.IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll.IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll || this.W() == IllllllIllIIIllIllIIlIIIllIllIlIlIlIllllllllIIlllIllllIllIlIIIIlIIlIIIlIIlIlIIlIIIIlI.IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll.IlllllIllIlIIlIllllIlIlIIlIIllIlIIlIIllIlllllllllIlIIlIIlIlIlIIIllIlIllllIIIlIIlllIIl || this.W() == IllllllIllIIIllIllIIlIIIllIllIlIlIlIllllllllIIlllIllllIllIlIIIIlIIlIIIlIIlIlIIlIIIIlI.IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll.IlllIIllIlIllIIllIIIIlIlIllIlIIlllIIIIlIIIIIIIIIIlIlIIlllIllIlIlIlIllIIllIIlIIlIllllI) && this.llIlllIlIlllllllIlllIIlllIlIIIllllIIlIlIIIIIIIIlIIIIIIIIlIIllIIIIIIIIlIllllIlllIlllIl) {
         this.aO();
         boolean var3 = this.W() == IllllllIllIIIllIllIIlIIIllIllIlIlIlIllllllllIIlllIllllIllIlIIIIlIIlIIIlIIlIlIIlIIIIlI.IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll.IlllllIllIlIIlIllllIlIlIIlIIllIlIIlIIllIlllllllllIlIIlIIlIlIlIIIllIlIllllIIIlIIlllIIl || this.W() == IllllllIllIIIllIllIIlIIIllIllIlIlIlIllllllllIIlllIllllIllIlIIIIlIIlIIIlIIlIlIIlIIIIlI.IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll.IlllIIllIlIllIIllIIIIlIlIllIlIIlllIIIIlIIIIIIIIIIlIlIIlllIllIlIlIlIllIIllIIlIIlIllllI;
         this.IIllIIllIllIIlIlIlIllIlIIlIIlIIlIIIIIlIIIIIllIllIIIIIllllIIIlIIllllIIIIllIIllIllIllll = this.lIIlIIIIIIIIIIlIlllIlIlIIlllIlIllIIIIIlllIlIlIlllIIIlIlllllllllllllllllllIIIllIIIlIIl;
         this.lIIlIIIIIIIIIIlIlllIlIlIIlllIlIllIIIIIlllIlIlIlllIIIlIlllllllllllllllllllIIIllIIIlIIl = null;
         this.llIlllIlIlllllllIlllIIlllIlIIIllllIIlIlIIIIIIIIlIIIIIIIIlIIllIIIIIIIIlIllllIlllIlllIl = false;
         this.lIIIIlIIIIlIIllIlIlIIlIlIlIIlIIlIllIIllllIlIllIllIIllIIIIllllllIlIlIlIIllIIlIIIlIlllI = false;
         if (PolinexDwarvenClaimPriorityGuard.begin()) {
            this.bz();
            return;
         }
         if (lIIllIlIIllIIIlIIlIIlIIllIIllIIIllIIIlIlIIlIlIlIlIlIllIllIlIIlIIIllIlIIIlIIlIIlIIIlII.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.t() != null) {
            this.bz();
         }
         if (var3 && this.bu()) {
            this.IllIllIIllIlllIIIllllIllIIIlIIIIllllIIllIlIIIIIIIIlIIllllllIIIllIIIIlIlIlIIlIlIlIlIll = llIlIllIllIllIlIllllIIlIlllIIIlllIlIllIllIIlIIIlIIlIIllllllIIlIlIIllIIIlIlIllIIllIllI.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII;
            this.a(IIIIIIIIlIIIIIlIlllIllllIllllIlIlllIIllIIlllIIIlIIIlllIlIlIlIIlllIIlllIIIIIlIIIlIIllI.llIIlIIIlIlIlIIIllIlIlllllllllIllIlIlIIIlIlIllIllIIIllIIlllllIIllIlIIlIllllIlIllIlllI, 2000);
         } else {
            this.a(IIIIlllIlIlIIllllIlIlIIlIlIllIlIllllIIIIIlIIIIIIIlIIIlIIIlIllIlIIlIIllllIlIlllllIllIl.llIlIIlIlIIllIlIIIlIIlIlIIIlIlIIIIIIIIIllllIlIllIIlIIlIllIIIIIIlIlIllIIIllIlllllIlllI.S());
         }
         return;
      }

      if (this.W() == IllllllIllIIIllIllIIlIIIllIllIlIlIlIllllllllIIlllIllllIllIlIIIIlIIlIIIlIIlIlIIlIIIIlI.IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll.IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll) {
         IlIIIlIIIllIlIIIlIIIlIIIIlIIIlIIllIIIlIIlIIIlIllIllIIllIlIIIlllllIlllllIlIlIllIIIIIII active = this.lIIlIIIIIIIIIIlIlllIlIlIIlllIlIllIIIIIlllIlIlIlllIIIlIlllllllllllllllllllIIIllIIIlIIl;
         BlockPos var3 = active != null ? active.h() : null;
         if (var3 != null) {
            Vec3 var4 = var3.getCenter();
            Intrinsics.checkNotNullExpressionValue(var4, "getCenter(...)");
            ClientLevel level = this.ap().level;
            Iterable<Entity> entities = level != null ? level.entitiesForRendering() : null;
            if (entities != null) {
               for (Entity var12 : entities) {
                  String name = var12.getName().getString();
                  Intrinsics.checkNotNullExpressionValue(name, "getString(...)");
                  if (StringsKt.contains(name, "Star Sentry", false)) {
                     me.octo.client.utils.lIllIIlIlIlIlllllIlIIIIlIIlllllllIlllIllIIIlllIIlIIlIllllllllIlIlIlllIlIIIIllIlIIIllI check = me.octo.client.utils.lIllIIlIlIlIlllllIlIIIIlIIlllllllIlllIllIIIlllIIlIIlIllllllllIlIlIlllIlIIIIllIlIIIllI.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI;
                     Intrinsics.checkNotNull(var12);
                     if (check.a(var4, me.octo.client.utils.player.IIlllIlIIIlllllllIIlllllIIIlIIllIIlllIlllllIIlIllllIIlllIIllllIIlIlIllllIllIlllllIlll.a(var12), 3.0)
                           && Math.abs(var2.getY() - var12.getY()) <= 3.0) {
                        me.octo.client.utils.player.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.c("§c[Star Sentry] Detected! Lobby hopping for safety");
                        this.aO();
                        this.a(IIIIIIIIlIIIIIlIlllIllllIllllIlIlllIIllIIlllIIIlIIIlllIlIlIlIIlllIIlllIIIIIlIIIlIIllI.lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI, 5000);
                        return;
                     }
                  }
               }
            }
         }
      }
      if (this.W() == IllllllIllIIIllIllIIlIIIllIllIlIlIlIllllllllIIlllIllllIllIlIIIIlIIlIIIlIIlIlIIlIIIIlI.IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll.IlllIIllIlIllIIllIIIIlIlIllIlIIlllIIIIlIIIIIIIIIIlIlIIlllIllIlIlIlIllIIllIIlIIlIllllI || this.W() == IllllllIllIIIllIllIIlIIIllIllIlIlIlIllllllllIIlllIllllIllIlIIIIlIIlIIIlIIlIlIIlIIIIlI.IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll.IlllllIllIlIIlIllllIlIlIIlIIllIlIIlIIllIlllllllllIlIIlIIlIlIlIIIllIlIllllIIIlIIlllIIl) {
         ClientLevel level = this.ap().level;
         Iterable<Entity> entities = level != null ? level.entitiesForRendering() : null;
         if (entities != null) {
            for (Entity var10 : entities) {
               String name = var10.getName().getString();
               Intrinsics.checkNotNullExpressionValue(name, "getString(...)");
               if (StringsKt.contains(name, "Black Hole", false)) {
                  IlIIIllIllIIIIIIIIllIIIIIlIlIIIlIllIlllIlIlIlIIIllIlIIIlIIlIlIllIllIIlllIlllIllllIlIl check = IlIIIllIllIIIIIIIIllIIIIIlIlIIIlIllIlllIlIlIlIIIllIlIIIlIIlIlIllIllIIlllIlllIllllIlIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl;
                  Intrinsics.checkNotNull(var10);
                  if (check.b(me.octo.client.utils.player.IIlllIlIIIlllllllIIlllllIIIlIIllIIlllIlllllIIlIllllIIlllIIllllIIlIlIllllIllIlllllIlll.a(var10), true) < 30.0) {
                     me.octo.client.utils.player.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.c("§c[Black Hole] Detected! Lobby hopping for safety");
                     this.aO();
                     this.a(IIIIIIIIlIIIIIlIlllIllllIllllIlIlllIIllIIlllIIIlIIIlllIlIlIlIIlllIIlllIIIIIlIIIlIIllI.lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI, 5000);
                     return;
                  }
               }
            }
         }
      }

      // The three ordinal tables follow the original nested switch initializer.
      switch (this.W().ordinal()) {
         case 1: {
            if (!this.aK()) {
               return;
            }
            switch (this.aJ().a().ordinal()) {
               case 3:
                  this.a(IIIIIIIIlIIIIIlIlllIllllIllllIlIlllIIllIIlllIIIlIIIlllIlIlIlIIlllIIlllIIIIIlIIIlIIllI.llIIlIIIlIlIlIIIllIlIlllllllllIllIlIlIIIlIlIllIllIIIllIIlllllIIllIlIIlIllllIlIllIlllI, 2000);
                  return;
               case 15:
                  llIlIllIllIllIlIllllIIlIlllIIIlllIlIllIllIIlIIIlIIlIIllllllIIlIlIIllIIIlIlIllIIllIllI pending = this.IllIllIIllIlllIIIllllIllIIIlIIIIllllIIllIlIIIIIIIIlIIllllllIIIllIIIIlIlIlIIlIlIlIlIll;
                  switch (pending == null ? -1 : pending.ordinal()) {
                     case -1:
                        this.ba();
                        return;
                     case 0:
                        this.IllIllIIllIlllIIIllllIllIIIlIIIIllllIIllIlIIIIIIIIlIIllllllIIIllIIIIlIlIlIIlIlIlIlIll = null;
                        IlIIIlIIIllIlIIIlIIIlIIIIlIIIlIIllIIIlIIlIIIlIllIllIIllIlIIIlllllIlllllIlIlIllIIIIIII var9 = this.IllIIlIlIlIlIIllIIllIIIIIIIIIlllIIlllIlIllIIlIlllIIIIIlIllllIIlIlIllllIllllllIIIIIllI;
                        this.IllIIlIlIlIlIIllIIllIIIIIIIIIlllIIlllIlIllIIlIlllIIIIIlIllllIIlIlIllllIllllllIIIIIllI = null;
                        if (var9 != null) {
                           this.b(var9);
                        } else {
                           this.ba();
                        }
                        return;
                     case 1:
                        this.IllIllIIllIlllIIIllllIllIIIlIIIIllllIIllIlIIIIIIIIlIIllllllIIIllIIIIlIlIlIIlIlIlIlIll = null;
                        this.a(IIIIlllIlIlIIllllIlIlIIlIlIllIlIllllIIIIIlIIIIIIIlIIIlIIIlIllIlIIlIIllllIlIlllllIllIl.llIlIIlIlIIllIlIIIlIIlIlIIIlIlIIIIIIIIIllllIlIllIIlIIlIllIIIIIIlIlIllIIIllIlllllIlllI.S());
                        return;
                     case 2:
                        this.IllIllIIllIlllIIIllllIllIIIlIIIIllllIIllIlIIIIIIIIlIIllllllIIIllIIIIlIlIlIIlIlIlIlIll = null;
                        this.bv();
                        return;
                     default:
                        throw new NoWhenBranchMatchedException();
                  }
               default:
                  return;
            }
         }
         case 32: {
            IllllIIlIIIlIIIIlIlIIlIIIllIllIIIIIlIIIllIlIIlIllllllIIIlllllIIIIlIllIlIlllIllIIIIIll var5 = this.IIIlIIllIIlIlIlIlllIIIIlIlIIIIlIllllllIIlllIllIlllIlIllIIllllIIIllllIIlIlIllIIIIllIll;
            if (var5 == null) {
               return;
            }
            double var6 = IlIIIllIllIIIIIIIIllIIIIIlIlIIIlIllIlllIlIlIlIIIllIlIIIlIIlIlIllIllIIlllIlllIllllIlIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.b(var5.b(), true);
            if (!(var6 < 3.0)) {
               if (IllllllIllIIIllIllIIlIIIllIllIlIlIlIllllllllIIlllIllllIllIlIIIIlIIlIIIlIIlIlIIlIIIIlI.IllIlllIlIIlIlIllIlllIlIlIIIIIIIllllllIIIIIllIIIlIlIllllIlllIllIllllIllllIlllllIllIIl.e().d()) {
                  this.a(var5.a());
               }
               return;
            }

            this.bw();
            if (!IllllllIllIIIllIllIIlIIIllIllIlIlIlIllllllllIIlllIllllIllIlIIIIlIIlIIIlIIlIlIIlIIIIlI.IllIlllIlIIlIlIllIlllIlIlIIIIIIIllllllIIIIIllIIIlIlIllllIlllIllIllllIllllIlllllIllIIl.e().d()) {
               IllllllIllIIIllIllIIlIIIllIllIlIlIlIllllllllIIlllIllllIllIlIIIIlIIlIIIlIIlIlIIlIIIIlI.IllIlllIlIIlIlIllIlllIlIlIIIIIIIllllllIIIIIllIIIlIlIllllIlllIllIllllIllllIlllllIllIIl.e().k();
            }
            IllIIlIllIIIllIlIIlIIIlllllllllIIIIIIIIIlIlllIIIlIlIIIlIlIIlllIIIlIllllIIlIlIIlIlllIl.a(var5.b());
            if (this.e(0)) {
               return;
            }
            Integer var8 = IIlIlIllllIlllIIlIIlIlIlllIIIIlllllllIIIIIIIIllIIllIlllllIIIllIlIlIIIlIlIlllIllIllIlI.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.d().al() ? lIIllIlIIllIIIlIIlIIlIIllIIllIIIllIIIlIlIIlIlIlIlIlIllIllIlIIlIIIllIlIIIlIIlIIlIIIlII.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.G() : null;
            if (var8 == null) {
               me.octo.client.utils.player.IlIllIIllIIIlllIlIIlIlIIIIIIlIIlIIlllIIIlIllIllllIlIIlIIlllIIIllIllIllIIlIIIlllllIllI.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll item = lIIllIlIIllIIIlIIlIIlIIllIIllIIIllIIIlIlIIlIlIlIlIlIllIllIlIIlIIIllIlIIIlIIlIIlIIIlII.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.q();
               var8 = item != null ? item.b() : null;
            }
            if (var8 != null && me.octo.client.utils.player.IllIIlIIIIlIIIlIlIlllllIIIIlllllIlIllIllIIllIIlllIllllIIIlIIIllIIlIIIIllIlIlIIIlllIll.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.K() != var8.intValue()) {
               me.octo.client.utils.player.IllIIlIIIIlIIIlIlIlllllIIIIlllllIlIllIllIIllIIlllIllllIIIlIIIllIIlIIIIllIlIlIIIlllIll.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.b(var8.intValue());
               return;
            }

            if (Math.abs(me.octo.client.utils.player.lIlIIIlIlIllllllIllllIIIIllIlllIIllIlllIlIIllIlllllllIllIIIIlIIIIIIIIllllIIIlllIlIlII.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.c(var5.b()).a()) < 10.0F && this.lllIIllIIIlIllIllIlllIIlllIIIIlIIIllIIIlIlIIlIIlIllIlllIIllIlIllllIIlIIIllllIllIlIllI.a((Number)500)) {
               ClientLevel level = this.ap().level;
               if (level == null) {
                  return;
               }
               Iterable<?> var11 = level.entitiesForRendering();
               Intrinsics.checkNotNullExpressionValue(var11, "entitiesForRendering(...)");
               ArrayList<RemotePlayer> var14 = new ArrayList<>();
               for (Object var17 : var11) {
                  if (var17 instanceof RemotePlayer remote) {
                     var14.add(remote);
                  }
               }
               for (RemotePlayer var15 : var14) {
                  if (IlIIIllIllIIIIIIIIllIIIIIlIlIIIlIllIlllIlIlIlIIIllIlIIIlIIlIlIllIllIIlllIlllIllllIlIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.c(me.octo.client.utils.player.llIlIIIIlIlllIIllllIIllIllIIIlIIIIIIIlIIIllIIllIllllllllllIllIIIllIlIlIlIlIIlIIIllIII.a((Entity)var15), var5.b()) < 0.3) {
                     List<Pair<String, Vec3>> positions = this.llIllllIIlllIlIIllIIIIIIIIIIlIIlIlIllIIlIIlIlIlIllIllllllllIIllllIlIllIllIIIIllIIIlll;
                     if (!positions.isEmpty()) {
                        for (Pair<String, Vec3> var21 : positions) {
                           if (IlIIIllIllIIIIIIIIllIIIIIlIlIIIlIllIlllIlIlIlIIIllIlIIIlIIlIlIllIllIIlllIlllIllllIlIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.c(me.octo.client.utils.player.llIlIIIIlIlllIIllllIIllIllIIIlIIIIIIIlIIIllIIllIllllllllllIllIIIllIlIlIlIlIIlIIIllIII.a((Entity)var15), var21.getSecond()) < 0.3
                                 && Intrinsics.areEqual(me.octo.client.utils.player.IIlllIlIIIlllllllIIlllllIIIlIIllIIlllIlllllIIlIllllIIlllIIllllIIlIlIllllIllIlllllIlll.a(var15), var21.getFirst())) {
                              me.octo.client.utils.player.IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.a((Entity)var15);
                              this.lllIIllIIIlIllIllIlllIIlllIIIIlIIIllIIIlIlIIlIIlIllIlllIIllIlIllllIIlIIIllllIllIlIllI.f();
                              return;
                           }
                        }
                     }
                  }
               }
            }
            return;
         }
         case 33: {
            if (!me.octo.client.utils.player.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.g()) {
               me.octo.client.utils.player.llIIlllIIllIlllllllIllIlIIIIllllllIlIlIIllllllIllllIIIIlIIIlllllIlllIlIIlIlIllIIIlIIl.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.t();
               return;
            }
            if (me.octo.client.utils.player.llIIlllIIllIlllllllIllIlIIIIllllllIlIlIIllllllIllllIIIIlIIIlllllIlllIlIIlIlIllIIIlIIl.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.a("attack")) {
               me.octo.client.utils.player.llIIlllIIllIlllllllIllIlIIIIllllllIlIlIIllllllIllllIIIIlIIIlllllIlllIlIIlIlIllIIIlIIl.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.a("attack", false);
               return;
            }
            if (this.e(0)) {
               return;
            }
            if (IlIIIllIllIIIIIIIIllIIIIIlIlIIIlIllIlllIlIlIlIIIllIlIIIlIIlIlIllIllIIlllIlllIllllIlIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.a(IIlllIllIIllIIllIlIIlIlIlIlllllllIllIllIIIIllllIlIIIIIIlIllIIlllIlIlIIIIllllIlllllIIl.a(IIlllIllIIllIIllIlIIlIlIlIlllllllIllIllIIIIllllIlIIIIIIlIllIIlllIlIlIIIIllllIlllllIIl.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI, IIIIIIIIlIIIIIlIlllIllllIllllIlIlllIIllIIlllIIIlIIIlllIlIlIlIIlllIIlllIIIIIlIIIlIIllI.llIIlIIIlIlIlIIIllIlIlllllllllIllIlIlIIIlIlIllIllIIIllIIlllllIIllIlIIlIllllIlIllIlllI, 0, 2, null).c(), me.octo.client.utils.player.llIlIIIIlIlllIIllllIIllIllIIIlIIIIIIIlIIIllIIllIllllllllllIllIIIllIlIlIlIlIIlIIIllIII.a((Entity)var2)) < 2.0
                  && me.octo.client.utils.player.IllIIlIIIIlIIIlIlIlllllIIIIlllllIlIllIllIIllIIlllIllllIIIlIIIllIIlIIIIllIlIlIIIlllIll.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.H() != null) {
               IllIIlIllIIIllIlIIlIIIlllllllllIIIIIIIIIlIlllIIIlIlIIIlIlIIlllIIIlIllllIIlIlIIlIlllIl.a(0.0F, 0.0F);
            } else {
               IllIIlIllIIIllIlIIlIIIlllllllllIIIIIIIIIlIlllIIIlIlIIIlIlIIlllIIIlIllllIIlIlIIlIlllIl.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.g();
            }

            me.octo.client.utils.player.IlIllIIllIIIlllIlIIlIlIIIIIIlIIlIIlllIIIlIllIllllIlIIlIIlllIIIllIllIllIIlIIIlllllIllI.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll var5 = lIIllIlIIllIIIlIIlIIlIIllIIllIIIllIIIlIlIIlIlIlIlIlIllIllIlIIlIIIllIlIIIlIIlIIlIIIlII.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.t();
            if (var5 == null) {
               return;
            }
            if (!this.IIIIlIIIlIllllIlIIlIlIlllllIIlIllIIIlIlllIIllIIlIIIIlIIlIIIIIIlllIIlIlIllIIlIIIllllIl) {
               if (me.octo.client.utils.player.IllIIlIIIIlIIIlIlIlllllIIIIlllllIlIllIllIIllIIlllIllllIIIlIIIllIIlIIIIllIlIlIIIlllIll.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.K() != var5.b()) {
                  me.octo.client.utils.player.IllIIlIIIIlIIIlIlIlllllIIIIlllllIlIllIllIIllIIlllIllllIIIlIIIllIIlIIIIllIlIlIIIlllIll.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.b(var5.b());
                  this.lllIIllIIIlIllIllIlllIIlllIIIIlIIIllIIIlIlIIlIIlIllIlllIIllIlIllllIIlIIIllllIllIlIllI.f();
                  this.bA();
                  return;
               }
            } else if (IIlIlIllllIlllIIlIIlIlIlllIIIIlllllllIIIIIIIIllIIllIlllllIIIllIlIlIIIlIlIlllIllIllIlI.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.d().al()) {
               Integer var8 = lIIllIlIIllIIIlIIlIIlIIllIIllIIIllIIIlIlIIlIlIlIlIlIllIllIlIIlIIIllIlIIIlIIlIIlIIIlII.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.G();
               if (var8 == null) {
                  me.octo.client.utils.player.IlIllIIllIIIlllIlIIlIlIIIIIIlIIlIIlllIIIlIllIllllIlIIlIIlllIIIllIllIllIIlIIIlllllIllI.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll fallback = lIIllIlIIllIIIlIIlIIlIIllIIllIIIllIIIlIlIIlIlIlIlIlIllIllIlIIlIIIllIlIIIlIIlIIlIIIlII.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.q();
                  var8 = fallback != null ? fallback.b() : null;
               }
               if (var8 != null && me.octo.client.utils.player.IllIIlIIIIlIIIlIlIlllllIIIIlllllIlIllIllIIllIIlllIllllIIIlIIIllIIlIIIIllIlIlIIIlllIll.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.K() != var8.intValue()) {
                  LocalPlayer player = this.ap().player;
                  Intrinsics.checkNotNull(player);
                  player.getInventory().setSelectedSlot(var8.intValue());
                  return;
               }
            }

            if (this.IIIIlIIIlIllllIlIIlIlIlllllIIlIllIIIlIlllIIllIIlIIIIlIIlIIIIIIlllIIlIlIllIIlIIIllllIl) {
               if (this.lllIIllIIIlIllIllIlllIIlllIIIIlIIIllIIIlIlIIlIIlIllIlllIIllIlIllllIIlIIIllllIllIlIllI.a((Number)400)) {
                  this.IIIIlIIIlIllllIlIIlIlIlllllIIlIllIIIlIlllIIllIIlIIIIlIIlIIIIIIlllIIlIlIllIIlIIIllllIl = false;
               }
            } else if (this.lllIIllIIIlIllIllIlllIIlllIIIIlIIIllIIIlIlIIlIIlIllIlllIIllIlIllllIIlIIIllllIllIlIllI.a((Number)this.IllIIlIllIIIlIllIlIIlIIIIlllIIIIIIlIllIllIllIIlIIIIIlIIIlIIlllIlllIIlllIIIlIIlIlIlIII) && me.octo.client.utils.player.IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.k()) {
               this.lllIIllIIIlIllIllIlllIIlllIIIIlIIIllIIIlIlIIlIIlIllIlllIIllIlIllllIIlIIIllllIllIlIllI.f();
               this.IIIIlIIIlIllllIlIIlIlIlllllIIlIllIIIlIlllIIllIIlIIIIlIIlIIIIIIlllIIlIlIllIIlIIIllllIl = true;
               this.bA();
            }
            return;
         }
         case 22: {
            if (this.e(1)) {
               return;
            }
            IlIIIlIIIllIlIIIlIIIlIIIIlIIIlIIllIIIlIIlIIIlIllIllIIllIlIIIlllllIlllllIlIlIllIIIIIII var5 = this.lIIlIIIIIIIIIIlIlllIlIlIIlllIlIllIIIIIlllIlIlIlllIIIlIlllllllllllllllllllIIIllIIIlIIl;
            if (var5 == null) {
               return;
            }
            BlockPos var6 = var5.g();
            if (var6 == null) {
               me.octo.client.utils.player.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.c("Every vein is being mined by another player");
               this.a(IIIIIIIIlIIIIIlIlllIllllIllllIlIlllIIllIIlllIIIlIIIlllIlIlIlIIlllIIlllIIIIIlIIIlIIllI.lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI, 10000);
               return;
            }
            ClientLevel level = this.ap().level;
            Intrinsics.checkNotNull(level);
            List<?> players = level.players();
            Intrinsics.checkNotNullExpressionValue(players, "players(...)");
            List<String> names = CollectionsKt.plus(
               CollectionsKt.plus(IllllllIllIIIllIllIIlIIIllIllIlIlIlIllllllllIIlllIllllIllIlIIIIlIIlIIIlIIlIlIIlIIIIlI.IllIlllIlIIlIlIllIlllIlIlIIIIIIIllllllIIIIIllIIIlIlIllllIlllIllIllllIllllIlllllIllIIl.h().a().e(), IllllllIllIIIllIllIIlIIIllIllIlIlIlIllllllllIIlllIllllIllIlIIIIlIIlIIIlIIlIlIIlIIIIlI.IllIlllIlIIlIlIllIlllIlIlIIIIIIIllllllIIIIIllIIIlIlIllllIlllIllIllllIllllIlllllIllIIl.g().a().e()), "Treasuer Hunter"
            );
            boolean changed = false;
            players:
            for (Object next : players) {
               Intrinsics.checkNotNullExpressionValue(next, "next(...)");
               AbstractClientPlayer var11 = (AbstractClientPlayer)next;
               Component name = var11.getName();
               LocalPlayer player = this.ap().player;
               if (Intrinsics.areEqual(name, player != null ? player.getName() : null)) {
                  continue;
               }
               String var12 = var11.getName().getString();
               Intrinsics.checkNotNullExpressionValue(var12, "getString(...)");
               if (!names.isEmpty()) {
                  for (String part : names) {
                     if (StringsKt.contains(var12, part, true)) {
                        continue players;
                     }
                  }
               }
               for (BlockPos var17 : var5.i()) {
                  if (!this.lIlIIlIIIlIllIIIlIIIIlllllllllIIlllIlIllllIIIIIIlIlIIlIIIIIllIllllIllllIlllIlIlIlllII.contains(var17)) {
                     me.octo.client.utils.lIllIIlIlIlIlllllIlIIIIlIIlllllllIlllIllIIIlllIIlIIlIllllllllIlIlIlllIlIIIIllIlIIIllI check = me.octo.client.utils.lIllIIlIlIlIlllllIlIIIIlIIlllllllIlllIllIIIlllIIlIIlIllllllllIlIlIlllIlIIIIllIlIIIllI.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI;
                     Vec3 center = var17.getCenter();
                     Intrinsics.checkNotNullExpressionValue(center, "getCenter(...)");
                     if (check.a(center, me.octo.client.utils.player.IIlllIlIIIlllllllIIlllllIIIlIIllIIlllIlllllIIlIllllIIlllIIllllIIlIlIllllIllIlllllIlll.a((Entity)var11), 6.0)
                           && Math.abs(var11.getY() - var17.getY()) < 3.0) {
                        Pair<String, BlockPos> var19 = new Pair<>(var12, var17);
                        if (this.IIIIIIIIllIllIIIlIllIllllIlIIlIIIIllIIIIIllIIIllIIlllIIlIIIlIIllIIllIIlIlIIIIIIIlllII.add(var19)) {
                           me.octo.client.utils.player.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.c("Detected player " + var12 + " at a location");
                           this.lIlIIlIIIlIllIIIlIIIIlllllllllIIlllIlIllllIIIIIIlIlIIlIIIIIllIllllIllllIlllIlIlIlllII.add(var17);
                           changed = true;
                        }
                     }
                  }
               }
            }

            if (changed) {
               IlIIIlIIIllIlIIIlIIIlIIIIlIIIlIIllIIIlIIlIIIlIllIllIIllIlIIIlllllIlllllIlIlIllIIIIIII active = this.lIIlIIIIIIIIIIlIlllIlIlIIlllIlIllIIIIIlllIlIlIlllIIIlIlllllllllllllllllllIIIllIIIlIIl;
               if (active != null) {
                  active.b(this.lIlIIlIIIlIllIIIlIIIIlllllllllIIlllIlIllllIIIIIIlIlIIlIIIIIllIllllIllllIlllIlIlIlllII);
               }
               active = this.lIIlIIIIIIIIIIlIlllIlIlIIlllIlIllIIIIIlllIlIlIlllIIIlIlllllllllllllllllllIIIllIIIlIIl;
               if (active == null || active.g() == null) {
                  me.octo.client.utils.player.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.c("All veins blacklisted after detection");
                  this.a(IIIIIIIIlIIIIIlIlllIllllIllllIlIlllIIllIIlllIIIlIIIlllIlIlIlIIlllIIlllIIIIIlIIIlIIllI.lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI, 10000);
                  return;
               }
               if (!IllllllIllIIIllIllIIlIIIllIllIlIlIlIllllllllIIlllIllllIllIlIIIIlIIlIIIlIIlIlIIlIIIIlI.IllIlllIlIIlIlIllIlllIlIlIIIIIIIllllllIIIIIllIIIlIlIllllIlllIllIllllIllllIlllllIllIIl.e().d()) {
                  IllllllIllIIIllIllIIlIIIllIllIlIlIlIllllllllIIlllIllllIllIlIIIIlIIlIIIlIIlIlIIlIIIIlI.IllIlllIlIIlIlIllIlllIlIlIIIIIIIllllllIIIIIllIIIlIlIllllIlllIllIllllIllllIlllllIllIIl.e().k();
               }
            }

            BlockPos var7 = var5.h();
            if (var7 == null) {
               PolinexDwarvenRouteRecovery.onMissing(var5, this.lIlIIlIIIlIllIIIlIIIIlllllllllIIlllIlIllllIIIIIIlIlIIlIIIIIllIllllIllllIlllIlIlIlllII);
               return;
            }
            PolinexDwarvenRouteRecovery.onResolved(var5);
            Vec3 var8 = me.octo.client.utils.lIllIIlIlIlIlllllIlIIIIlIIlllllllIlllIllIIIlllIIlIIlIllllllllIlIlIlllIlIIIIllIlIIIllI.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.g(var7);
            double var9 = IlIIIllIllIIIIIIIIllIIIIIlIlIIIlIllIlllIlIlIlIIIllIlIIIlIIlIlIllIllIIlllIlllIllllIlIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.b(var8, false);
            Vec3 var11 = me.octo.client.utils.player.llIlIIIIlIlllIIllllIIllIllIIIlIIIIIIIlIIIllIIllIllllllllllIllIIIllIlIlIlIlIIlIIIllIII.a((Entity)var2);
            if (!me.octo.client.utils.lIllIIlIlIlIlllllIlIIIIlIIlllllllIlllIllIIIlllIIlIIlIllllllllIlIlIlllIlIIIIllIlIIIllI.a(me.octo.client.utils.lIllIIlIlIlIlllllIlIIIIlIIlllllllIlllIllIIIlllIIlIIlIllllllllIlIlIlllIlIIIIllIlIIIllI.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI, var11, var8, null, 0, false, 0.0, false, true, 0.0, 380, null)
                  || Math.abs(var11.y - var8.y) >= 2.5) {
               this.lIlIlIIllIIIllIIlllllIlIIlIllIlIIlIllIIIlIIlllIlIllllllllllIIIIlIIIlIllIIlIlIlIlIlIIl.f();
            }
            if (var9 < 6.0 && this.lIlIlIIllIIIllIIlllllIlIIlIllIlIIlIllIIIlIIlllIlIllllllllllIIIIlIIIlIllIIlIlIlIlIlIIl.a((Number)300)) {
               this.bw();
               if (!IllllllIllIIIllIllIIlIIIllIllIlIlIlIllllllllIIlllIllllIllIlIIIIlIIlIIIlIIlIlIIlIIIIlI.IllIlllIlIIlIlIllIlllIlIlIIIIIIIllllllIIIIIllIIIlIlIllllIlllIllIllllIllllIlllllIllIIl.e().d()) {
                  IllllllIllIIIllIllIIlIIIllIllIlIlIlIllllllllIIlllIllllIllIlIIIIlIIlIIIlIIlIlIIlIIIIlI.IllIlllIlIIlIlIllIlllIlIlIIIIIIIllllllIIIIIllIIIlIlIllllIlllIllIllllIllllIlllllIllIIl.e().k();
               }
               if (StringsKt.contains(var5.a(), "Slayer", false)) {
                  this.bt();
                  return;
               }
               if (me.octo.client.utils.lIllIIlIlIlIlllllIlIIIIlIIlllllllIlllIllIIIlllIIlIIlIllllllllIlIlIlllIlIIIIllIlIIIllI.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.a(var8, var11, 0.7) && !me.octo.client.utils.player.IllIIlIIIIlIIIlIlIlllllIIIIlllllIlIllIllIIllIIlllIllllIIIlIIIllIIlIIIIllIlIlIIIlllIll.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.j().a((Number)500)) {
                  this.bt();
                  return;
               }
               if (me.octo.client.utils.lIllIIlIlIlIlllllIlIIIIlIIlllllllIlllIllIIIlllIIlIIlIllllllllIlIlIlllIlIIIIllIlIIIllI.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.a(var8, var11, 2.0)) {
                  IllIIlIllIIIllIlIIlIIIlllllllllIIIIIIIIIlIlllIIIlIlIIIlIlIIlllIIIlIllllIIlIlIIlIlllIl.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.g();
               } else {
                  Vec3 target = var8.add(me.octo.client.utils.player.IllIIlIIIIlIIIlIlIlllllIIIIlllllIlIllIllIIllIIlllIllllIIIlIIIllIIlIIIIllIlIlIIIlllIll.g());
                  Intrinsics.checkNotNullExpressionValue(target, "add(...)");
                  IllIIlIllIIIllIlIIlIIIlllllllllIIIIIIIIIlIlllIIIlIlIIIlIlIIlllIIIlIllllIIlIlIIlIlllIl.a(target);
               }
               boolean var12 = !me.octo.client.utils.player.IllIIlIIIIlIIIlIlIlllllIIIIlllllIlIllIllIIllIIlllIllllIIIlIIIllIIlIIIIllIlIlIIIlllIll.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.j().a((Number)100);
               double var13 = me.octo.client.utils.lIllIIlIlIlIlllllIlIIIIlIIlllllllIlllIllIIIlllIIlIIlIllllllllIlIlIlllIlIIIIllIlIIIllI.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.a(var8, var11, 1.0) ? 0.2 : 0.4;
               if (!var12 || me.octo.client.utils.player.IllIIlIIIIlIIIlIlIlllllIIIIlllllIlIllIllIIllIIlllIllllIIIlIIIllIIlIIIIllIlIlIIIlllIll.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.Q() > var13) {
                  me.octo.client.utils.player.llIIlllIIllIlllllllIllIlIIIIllllllIlIlIIllllllIllllIIIIlIIIlllllIlllIlIIlIlIllIIIlIIl.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.p();
                  if (!var12) {
                     me.octo.client.utils.player.llIIlllIIllIlllllllIllIlIIIIllllllIlIlIIllllllIllllIIIIlIIIlllllIlllIlIIlIlIllIIIlIIl.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.a("backward", true);
                  }
               } else {
                  me.octo.client.utils.player.llIIlllIIllIlllllllIllIlIIIIllllllIlIlIIllllllIllllIIIIlIIIlllllIlllIlIIlIlIllIIIlIIl.a(me.octo.client.utils.player.llIIlllIIllIlllllllIllIlIIIIllllllIlIlIIllllllIllllIIIIlIIIlllllIlllIlIIlIlIllIIIlIIl.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI, var11, var8, false, 0.0, 12, null);
               }
               me.octo.client.utils.player.llIIlllIIllIlllllllIllIlIIIIllllllIlIlIIllllllIllllIIIIlIIIlllllIlllIlIIlIlIllIIIlIIl.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.a("jump", me.octo.client.utils.player.llIIlllIIllIlllllllIllIlIIIIllllllIlIlIIllllllIllllIIIIlIIIlllllIlllIlIIlIlIllIIIlIIl.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.j());
               me.octo.client.utils.player.llIIlllIIllIlllllllIllIlIIIIllllllIlIlIIllllllIllllIIIIlIIIlllllIlllIlIIlIlIllIIIlIIl.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.a("sneak", !me.octo.client.utils.player.IllIIlIIIIlIIIlIlIlllllIIIIlllllIlIllIllIIllIIlllIllllIIIlIIIllIIlIIIIllIlIlIIIlllIll.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.P() && Math.abs(var2.getY() - var8.y) < 0.5
                  && me.octo.client.utils.lIllIIlIlIlIlllllIlIIIIlIIlllllllIlllIllIIIlllIIlIIlIllllllllIlIlIlllIlIIIIllIlIIIllI.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.a(var8, var11, 1.5));
            } else if (IllllllIllIIIllIllIIlIIIllIllIlIlIlIllllllllIIlllIllllIllIlIIIIlIIlIIIlIIlIlIIlIIIIlI.IllIlllIlIIlIlIllIlllIlIlIIIIIIIllllllIIIIIllIIIlIlIllllIlllIllIllllIllllIlllllIllIIl.e().d()) {
               this.a(var7);
            }
            return;
         }
         case 6: {
            IlIIIlIIIllIlIIIlIIIlIIIIlIIIlIIllIIIlIIlIIIlIllIllIIllIlIIIlllllIlllllIlIlIllIIIIIII var5 = this.lIIlIIIIIIIIIIlIlllIlIlIIlllIlIllIIIIIlllIlIlIlllIIIlIlllllllllllllllllllIIIllIIIlIIl;
            if (var5 == null) {
               return;
            }
            BlockPos var6 = var5.h();
            if (var6 == null) {
               return;
            }
            if (!lIllIIIIIlIIllIlllIIlIIIIIlIlIlIlIIIllIIlIlIlIIIIIIlllIIIlIllIlIIlIIllIIllIlIIIIIlIll.lIllllIlllIIllIllllllIIIIIIIIIIllIIlllIIIlllIIlIIIIllIIllIIllIIllIIIIlllIIIlIlllIlIlI.a().b() && !this.lIIIIlIIIIlIIllIlIlIIlIlIlIIlIIlIllIIllllIlIllIllIIllIIIIllllllIlIlIlIIllIIlIIIlIlllI) {
               LocalPlayer player = this.ap().player;
               Intrinsics.checkNotNull(player);
               if (player.onGround()) {
                  lIllIIIIIlIIllIlllIIlIIIIIlIlIlIlIIIllIIlIlIlIIIIIIlllIIIlIllIlIIlIIllIIllIlIIIIIlIll.lIllllIlllIIllIllllllIIIIIIIIIIllIIlllIIIlllIIlIIIIllIIllIIllIIllIIIIlllIIIlIlllIlIlI.a().a(IIlIIlIlIlIIIlIIIIIlIlllllIlIIIlllIllllIlIIlIlIIIllllIllIllllIlIlIIIlIIlIIlllllIIlIII.IIIIIIIIlIIIIIlIlllIllllIllllIlIlllIIllIIlllIIIlIIIlllIlIlIlIIlllIIlllIIIIIlIIIlIIllI.IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll);
                  lIllIIIIIlIIllIlllIIlIIIIIlIlIlIlIIIllIIlIlIlIIIIIIlllIIIlIllIlIIlIIllIIllIlIIIIIlIll.lIllllIlllIIllIllllllIIIIIIIIIIllIIlllIIIlllIIlIIIIllIIllIIllIIllIIIIlllIIIlIlllIlIlI.a().k(StringsKt.contains(var5.f(), "Titanium", false));
                  lIllIIIIIlIIllIlllIIlIIIIIlIlIlIlIIIllIIlIlIlIIIIIIlllIIIlIllIlIIlIIllIIllIlIIIIIlIll.lIllllIlllIIllIllllllIIIIIIIIIIllIIlllIIIlllIIlIIIIllIIllIIllIIllIIIIlllIIIlIlllIlIlI.a().d(IIlIlIllllIlllIIlIIlIlIlllIIIIlllllllIIIIIIIIllIIllIlllllIIIllIlIlIIIlIlIlllIllIllIlI.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.b().al());
                  lIllIIIIIlIIllIlllIIlIIIIIlIlIlIlIIIllIIlIlIlIIIIIIlllIIIlIllIlIIlIIllIIllIlIIIIIlIll.lIllllIlllIIllIllllllIIIIIIIIIIllIIlllIIIlllIIlIIIIllIIllIIllIIllIIIIlllIIIlIlllIlIlI.a().l(IIlIlIllllIlllIIlIIlIlIlllIIIIlllllllIIIIIIIIllIIllIlllllIIIllIlIlIIIlIlIlllIllIllIlI.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.c().al());
                  lIllIIIIIlIIllIlllIIlIIIIIlIlIlIlIIIllIIlIlIlIIIIIIlllIIIlIllIlIIlIIllIIllIlIIIIIlIll.lIllllIlllIIllIllllllIIIIIIIIIIllIIlllIIIlllIIlIIIIllIIllIIllIIllIIIIlllIIIlIlllIlIlI.a().c(IIlIlIllllIlllIIlIIlIlIlllIIIIlllllllIIIIIIIIllIIllIlllllIIIllIlIlIIIlIlIlllIllIllIlI.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.a().c("Mining Ability"));
                  lIllIIIIIlIIllIlllIIlIIIIIlIlIlIlIIIllIIlIlIlIIIIIIlllIIIlIllIlIIlIIllIIllIlIIIIIlIll.lIllllIlllIIllIllllllIIIIIIIIIIllIIlllIIIlllIIlIIIIllIIllIIllIIllIIIIlllIIIlIlllIlIlI.a().c(var6);
               }
            }
            return;
         }
         case 34:
            if (!IllllllIllIIIllIllIIlIIIllIllIlIlIlIllllllllIIlllIllllIllIlIIIIlIIlIIIlIIlIlIIlIIIIlI.IllIlllIlIIlIlIllIlllIlIlIIIIIIIllllllIIIIIllIIIlIlIllllIlllIllIllllIllllIlllllIllIIl.g().c() && !this.lIIIIlIIIIlIIllIlIlIIlIlIlIIlIIlIllIIllllIlIllIllIIllIIIIllllllIlIlIlIIllIIlIIIlIlllI) {
               IllllllIllIIIllIllIIlIIIllIllIlIlIlIllllllllIIlllIllllIllIlIIIIlIIlIIIlIIlIlIIlIIIIlI.IllIlllIlIIlIlIllIlllIlIlIIIIIIIllllllIIIIIllIIIlIlIllllIlllIllIllllIllllIlllllIllIIl.g().o();
            }
            return;
         case 35:
            if (!IllllllIllIIIllIllIIlIIIllIllIlIlIlIllllllllIIlllIllllIllIlIIIIlIIlIIIlIIlIlIIlIIIIlI.IllIlllIlIIlIlIllIlllIlIlIIIIIIIllllllIIIIIllIIIlIlIllllIlllIllIllllIllllIlllllIllIIl.h().c() && !this.lIIIIlIIIIlIIllIlIlIIlIlIlIIlIIlIllIIllllIlIllIllIIllIIIIllllllIlIlIlIIllIIlIIIlIlllI) {
               IllllllIllIIIllIllIIlIIIllIllIlIlIlIllllllllIIlllIllllIllIlIIIIlIIlIIIlIIlIlIIlIIIIlI.IllIlllIlIIlIlIllIlllIlIlIIIIIIIllllllIIIIIllIIIlIlIllllIlllIllIllllIllllIlllllIllIIl.h().c(false);
               IllllllIllIIIllIllIIlIIIllIllIlIlIlIllllllllIIlllIllllIllIlIIIIlIIlIIIlIIlIlIIlIIIIlI.IllIlllIlIIlIlIllIlllIlIlIIIIIIIllllllIIIIIllIIIlIlIllllIlllIllIllllIllllIlllllIllIIl.h().o();
            }
            return;
         case 36:
         default:
            return;
      }
   }

   @SubscribeEvent
   public final void a(@NotNull me.octo.client.events.impl.llIlIllIllIllIlIllllIIlIlllIIIlllIlIllIllIIlIIIlIIlIIllllllIIlIlIIllIIIlIlIllIIllIllI param1) {
      int var2 = llIIllIlIIIIllIIlIIIlIllIllIllIIIllllIIlIIlIlIllIIllIIlIlIIIllllllllIIIIllIIlIIlIlIll.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.c();
      Intrinsics.checkNotNullParameter(param1, "event");
      if (var2 == 0) {
         return;
      }
      String var3 = param1.k();
      if (var3 == null) {
         return;
      }
      List<Slot> var4 = param1.m();
      if (var4 == null) {
         return;
      }

      int stage = this.W().ordinal();
      if (stage != 32 && stage != 33) {
         return;
      }
      if (!Intrinsics.areEqual(var3, "Commissions") || !this.lllIIllIIIlIllIllIlllIIlllIIIIlIIIllIIIlIlIIlIIlIllIlllIIllIlIllllIIlIIIllllIllIlIllI.a((Number)this.lIIIIIIIllIllIlIIIlllIlIIlIIllIllllIlIlIIlIIllIIllIIIlIIlllIlIIIIIlllllIllllllIIlIllI)) {
         return;
      }

      List<Slot> first = CollectionsKt.take(var4, 27);
      if (!first.isEmpty()) {
         for (Slot slot : first) {
            if (slot.getItem().isEmpty()) {
               return;
            }
         }
      }

      Integer var5 = this.b(param1);
      if (var5 != null) {
         me.octo.client.utils.player.IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.a(var5.intValue(), 0, ContainerInput.PICKUP);
         this.lllIIllIIIlIllIllIlllIIlllIIIIlIIIllIIIlIlIIlIIlIllIlllIIllIlIllllIIlIIIllllIllIlIllI.f();
         this.lIIIIIIIllIllIlIIIlllIlIIlIIllIllllIlIlIIlIIllIIllIIIlIIlllIlIIIIIlllllIllllllIIlIllI = IIlllllIlIlllIllllIlllIllIllIIllIIIIlllIIlIlllIlIlIlIlIIllllIllIIIlIlIIIIlIIIlllIIllI.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.e();
         return;
      }

      List<IlIIIlIIIllIlIIIlIIIlIIIIlIIIlIIllIIIlIIlIIIlIllIllIIllIlIIIlllllIlllllIlIlIllIIIIIII> var6 = this.c(param1);
      if (var6 == null || var6.isEmpty()) {
         return;
      }
      LocalPlayer player = this.ap().player;
      if (player != null) {
         player.closeContainer();
      }
      IlIIIlIIIllIlIIIlIIIlIIIIlIIIlIIllIIIlIIlIIIlIllIllIIllIlIIIlllllIlllllIlIlIllIIIIIII var7 = this.c(var6);
      if (this.W() == IllllllIllIIIllIllIIlIIIllIllIlIlIlIllllllllIIlllIllllIllIlIIIIlIIlIIIlIIlIlIIlIIIIlI.IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll.lIlllllIIIIlllllIlIIIIIIIllllIlIllIllIIlIIIIIIIIIlIlIIIlIIlIlIIIlIlllIllIIllIllIllllI && IIlIlIllllIlllIIlIIlIlIlllIIIIlllllllIIIIIIIIllIIllIlllllIIIllIlIlIIIlIlIlllIllIllIlI.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.e().al()
            && this.a(this.IIllIIllIllIIlIlIlIllIlIIlIIlIIlIIIIIlIIIIIllIllIIIIIllllIIIlIIllllIIIIllIIllIllIllll) && !this.a(var7)) {
         this.IllIIlIlIlIlIIllIIllIIIIIIIIIlllIIlllIlIllIIlIlllIIIIIlIllllIIlIlIllllIllllllIIIIIllI = var7;
         this.IllIllIIllIlllIIIllllIllIIIlIIIIllllIIllIlIIIIIIIIlIIllllllIIIllIIIIlIlIlIIlIlIlIlIll = llIlIllIllIllIlIllllIIlIlllIIIlllIlIllIllIIlIIIlIIlIIllllllIIlIlIIllIIIlIlIllIIllIllI.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl;
         this.a(IIIIIIIIlIIIIIlIlllIllllIllllIlIlllIIllIIlllIIIlIIIlllIlIlIlIIlllIIlllIIIIIlIIIlIIllI.llIIlIIIlIlIlIIIllIlIlllllllllIllIlIlIIIlIlIllIllIIIllIIlllllIIllIlIIlIllllIlIllIlllI, 2000);
      } else {
         this.b(var7);
      }
   }

   @SubscribeEvent
   public final void c(@NotNull IlIIIlIlIIlIlllIlIIlIIllIllIlllllIIIlIllllIlIIIlIlIlllllIIIIIllIlllIlIlllllIlllIlIIll param1) {
      int var2 = llIIllIlIIIIllIIlIIIlIllIllIllIIIllllIIlIIlIlIllIIllIIlIlIIIllllllllIIIIllIIlIIlIlIll.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.d();
      Intrinsics.checkNotNullParameter(param1, "event");
      net.minecraft.network.protocol.Packet<?> var3 = param1.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI;
      if (var2 != 0) {
         if (var3 instanceof ClientboundSystemChatPacket) {
            return;
         }
      } else if (!(var3 instanceof ClientboundSystemChatPacket) || ((ClientboundSystemChatPacket)var3).overlay()) {
         return;
      }

      IIllIIIlIllllIlIlIIIlIIIlIIIlIIllIIllIIlIllIIIIlIlIIllIIllIIllllIlIIllIIIIIIllIllIlll format = IIllIIIlIllllIlIlIIIlIIIlIIIlIIllIIllIIlIllIIIIlIlIIllIIllIIllllIlIIllIIIIIIllIllIlll.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI;
      String text = ((ClientboundSystemChatPacket)var3).content().getString();
      Intrinsics.checkNotNullExpressionValue(text, "getString(...)");
      String var4 = format.a(text);
      if ((this.W() == IllllllIllIIIllIllIIlIIIllIllIlIlIlIllllllllIIlllIllllIllIlIIIIlIIlIIIlIIlIlIIlIIIIlI.IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll.IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll || this.W() == IllllllIllIIIllIllIIlIIIllIllIlIlIlIllllllllIIlllIllllIllIlIIIIlIIlIIIlIIlIlIIlIIIIlI.IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll.IlllllIllIlIIlIllllIlIlIIlIIllIlIIlIIllIlllllllllIlIIlIIlIlIlIIIllIlIllllIIIlIIlllIIl || this.W() == IllllllIllIIIllIllIIlIIIllIllIlIlIlIllllllllIIlllIllllIllIlIIIIlIIlIIIlIIlIlIIlIIIIlI.IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll.IlllIIllIlIllIIllIIIIlIlIllIlIIlllIIIIlIIIIIIIIIIlIlIIlllIllIlIlIlIllIIllIIlIIlIllllI)
         && !StringsKt.startsWith(var4, "[", false)
         && StringsKt.contains(var4, " Commission Complete! ", false)) {
         IllllllIllIIIllIllIIlIIIllIllIlIlIlIllllllllIIlllIllllIllIlIIIIlIIlIIIlIIlIlIIlIIIIlI.IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll var5 = this.W();
         new Thread(() -> a(this, var5)).start();
      }

      if (StringsKt.startsWith(var4, "Oh no! Your", false)) {
         IIIlIIIIlIlIIllIIIIIlIlllIIIIlllIllllIllllIllllIIllllIlIIIlIlIIIIIIlllIIIlllIllIIIlII.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.a(1000L, (Function0<Unit>)() -> j(this));
      }
   }

   @SubscribeEvent
   public final void b(@NotNull IIIIlllIlllIllIlllIIlIlIlIIIlIlIlllIlIlIlIIIlIlIllIlllIlIllllIlIlIIllllIllIllIlIIlIIl var1) {
      short var10001 = -24358;
      short var10002 = -8939;
      Intrinsics.checkNotNullParameter(var1, "event");
      this.lIIIIlIIIIlIIllIlIlIIlIlIlIIlIIlIllIIllllIlIllIllIIllIIIIllllllIlIlIlIIllIIlIIIlIlllI = false;
   }

   private final boolean e(int param1) {
      int var2 = llIIllIlIIIIllIIlIIIlIllIllIllIIIllllIIlIIlIlIllIIllIIlIlIIIllllllllIIIIllIIlIIlIlIll.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.d();
      boolean var3 = me.octo.client.utils.player.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.g();
      if (var2 != 0) {
         return var3;
      }
      if (!var3) {
         return true;
      }
      me.octo.client.utils.player.IlIllIIllIIIlllIlIIlIlIIIIIIlIIlIIlllIIIlIllIllllIlIIlIIlllIIIllIllIllIIlIIIlllllIllI.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll var4 = me.octo.client.utils.player.IlIllIIllIIIlllIlIIlIlIIIIIIlIIlIIlllIIIlIllIllllIlIIlIIlllIIIllIllIllIIlIIIlllllIllI.a(
         me.octo.client.utils.player.IlIllIIllIIIlllIlIIlIlIIIIIIlIIlIIlllIIIlIllIllllIlIIlIIlllIIIllIllIllIIlIIIlllllIllI.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI, false, 1, null
      );
      if (var4 == null || !IIlIlIllllIlllIIlIIlIlIlllIIIIlllllllIIIIIIIIllIIllIlllllIIIllIlIlIIIlIlIlllIllIllIlI.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.a().c("Claiming Commission")) {
         return false;
      }
      if (this.lIIIlIlIlIIlIIlIllIlIIlllIIIlIIlIlIIIlIlIIlIllIlllllIllIIIIlIlIlIIllIllIlIllIlIIIIIll != param1) {
         return this.lIIIlIlIlIIlIIlIllIlIIlllIIIlIIlIlIIIlIlIIlIllIlllllIllIIIIlIlIlIIllIllIlIllIlIIIIIll == param1 + 1 && !this.IllllIlIIllIlIlIlllIlllIIllIIlIllIIlIIIIllIllIIIIllIIlIlIlIIlIllIIIllIlIllIlIlllIlIll.a(Integer.valueOf(this.lIIIIIIIllIllIlIIIlllIlIIlIIllIllllIlIlIIlIIllIIllIIIlIIlllIlIIIIIlllllIllllllIIlIllI));
      }
      if (me.octo.client.utils.player.IllIIlIIIIlIIIlIlIlllllIIIIlllllIlIllIllIIllIIlllIllllIIIlIIIllIIlIIIIllIlIlIIIlllIll.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.K() != var4.b()) {
         me.octo.client.utils.player.IllIIlIIIIlIIIlIlIlllllIIIIlllllIlIllIllIIllIIlllIllllIIIlIIIllIIlIIIIllIlIlIIIlllIll.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.b(var4.b());
         this.IllllIlIIllIlIlIlllIlllIIllIIlIllIIlIIIIllIllIIIIllIIlIlIlIIlIllIIIllIlIllIlIlllIlIll.f();
         this.lIIIIIIIllIllIlIIIlllIlIIlIIllIllllIlIlIIlIIllIIllIIIlIIlllIlIIIIIlllllIllllllIIlIllI = IIlllllIlIlllIllllIlllIllIllIIllIIIIlllIIlIlllIlIlIlIlIIllllIllIIIlIlIIIIlIIIlllIIllI.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.b();
         return true;
      }
      if (this.IllllIlIIllIlIlIlllIlllIIllIIlIllIIlIIIIllIllIIIIllIIlIlIlIIlIllIIIllIlIllIlIlllIlIll.a(Integer.valueOf(this.lIIIIIIIllIllIlIIIlllIlIIlIIllIllllIlIlIIlIIllIIllIIIlIIlllIlIIIIIlllllIllllllIIlIllI)) && me.octo.client.utils.player.IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.k()) {
         ++this.lIIIlIlIlIIlIIlIllIlIIlllIIIlIIlIlIIIlIlIIlIllIlllllIllIIIIlIlIlIIllIllIlIllIlIIIIIll;
         this.IllllIlIIllIlIlIlllIlllIIllIIlIllIIlIIIIllIllIIIIllIIlIlIlIIlIllIIIllIlIllIlIlllIlIll.f();
         this.lIIIIIIIllIllIlIIIlllIlIIlIIllIllllIlIlIIlIIllIIllIIIlIIlllIlIIIIIlllllIllllllIIlIllI = IIlllllIlIlllIllllIlllIllIllIIllIIIIlllIIlIlllIlIlIlIlIIllllIllIIIlIlIIIIlIIIlllIIllI.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.b();
      }
      return true;
   }

   private final void bp() {
      this.a(
         IllllllIllIIIllIllIIlIIIllIllIlIlIlIllllllllIIlllIllllIllIlIIIIlIIlIIIlIIlIlIIlIIIIlI.IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll.IIllIlIlIIIIIIIIIlIlIlIIllllIIlllIlllIlIIIlIllIIIIIlllIIIlllIIIIllIlIlllIlIIllIIIlIlI
      );
      this.aO();
   }

   private final void bq() {
      this.aO();
      this.a(
         IllllllIllIIIllIllIIlIIIllIllIlIlIlIllllllllIIlllIllllIllIlIIIIlIIlIIIlIIlIlIIlIIIIlI.IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll.IlllllIllIlIIlIllllIlIlIIlIIllIlIIlIIllIlllllllllIlIIlIIlIlIlIIIllIlIllllIIIlIIlllIIl
      );
   }

   private final void br() {
      this.aO();
      this.a(
         IllllllIllIIIllIllIIlIIIllIllIlIlIlIllllllllIIlllIllllIllIlIIIIlIIlIIIlIIlIlIIlIIIIlI.IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll.IlllIIllIlIllIIllIIIIlIlIllIlIIlllIIIIlIIIIIIIIIIlIlIIlllIllIlIlIlIllIIllIIlIIlIllllI
      );
   }

   private final void bs() {
      int var1 = me.octo.client.llIIllIlIIIIllIIlIIIlIllIllIllIIIllllIIlIIlIlIllIIllIIlIlIIIllllllllIIIIllIIlIIlIlIll.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.c();
      if (var1 != 0) {
         if (!me.octo.client.IllllllIllIIIllIllIIlIIIllIllIlIlIlIllllllllIIlllIllllIllIlIIIIlIIlIIIlIIlIlIIlIIIIlI.IllIlllIlIIlIlIllIlllIlIlIIIIIIIllllllIIIIIllIIIlIlIllllIlllIllIllllIllllIlllllIllIIl.e().d()) {
            me.octo.client.IllllllIllIIIllIllIIlIIIllIllIlIlIlIllllllllIIlllIllllIllIlIIIIlIIlIIIlIIlIlIIlIIIIlI.IllIlllIlIIlIlIllIlllIlIlIIIIIIIllllllIIIIIllIIIlIlIllllIlllIllIllllIllllIlllllIllIIl.e().k();
         }
         me.octo.client.utils.player.llIIlllIIllIlllllllIllIlIIIIllllllIlIlIIllllllIllllIIIIlIIIlllllIlllIlIIlIlIllIIIlIIl.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.q();
         this.a(IllllllIllIIIllIllIIlIIIllIllIlIlIlIllllllllIIlllIllllIllIlIIIIlIIlIIIlIIlIlIIlIIIIlI.IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll.IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll);
      }
   }

   private final void bt() {
      int var1 = me.octo.client.llIIllIlIIIIllIIlIIIlIllIllIllIIIllllIIlIIlIlIllIIllIIlIlIIIllllllllIIIIllIIlIIlIlIll.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.d();
      me.octo.client.utils.player.IllIIlIllIIIllIlIIlIIIlllllllllIIIIIIIIIlIlllIIIlIlIIIlIlIIlllIIIlIllllIIlIlIIlIlllIl.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.g();
      this.IIIIIlIIIIllllIlIIIllIIIlIIllIIllIllIIlIIlIllIllIIIIlllIIIlIllIlIllIlllIllIlIllIlllll = 0;
      if (var1 != 0) {
        return;
      }
      var var2 = this.lIIlIIIIIIIIIIlIlllIlIlIIlllIlIllIIIIIlllIlIlIlllIIIlIlllllllllllllllllllIIIllIIIlIIl;
      if (var2 == null) {
        return;
      }
      String var3 = var2.a();
      if (Intrinsics.areEqual(var3, "Goblin Slayer")) {
        this.bq();
        return;
      }
      if (Intrinsics.areEqual(var3, "Glacite Walker Slayer")) {
        this.br();
        return;
      }
      this.bs();
   }

   private final boolean a(BlockPos param1) {
      param1 = (BlockPos)me.octo.client.utils.dwarven.PolinexDwarvenSlayerTravelRecovery.resolveMovementTarget((Object)param1);
      int var2 = me.octo.client.llIIllIlIIIIllIIlIIIlIllIllIllIIIllllIIlIIlIlIllIIllIIlIlIIIllllllllIIIIllIIlIIlIlIll.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.c();
      boolean var3 = me.octo.client.IllIllllIlIllIIIlIlIlIllllllllIlIlIIllIIIIIllllIIlllIllIlIlIIIIIlIlllIlllIllIIlllllll.a(me.octo.client.IllllllIllIIIllIllIIlIIIllIllIlIlIlIllllllllIIlllIllllIllIlIIIIlIIlIIIlIIlIlIIlIIIIlI.IllIlllIlIIlIlIllIlllIlIlIIIIIIIllllllIIIIIllIIIlIlIllllIlllIllIllllIllllIlllllIllIIl.e(), param1, (Vec3)null, false, 6, (Object)null);
      if (var2 == 0) {
         return var3;
      }
      if (var3) {
         this.bw();
         return true;
      }
      long var4 = System.currentTimeMillis();
      if (!(kotlin.jvm.internal.Intrinsics.areEqual((Object)this.lllIIllIIlIIIlllIIlllIIIlIlIllIIIlIIIllIlllIIlIIIlIlIlIIlllIIlllIlIlllIlIIlllIlIIIIIl, (Object)param1) && this.llIIIlIIlllllllllllIIllllIllIIIIlIlIIIlIlllIlIllIIlIlIllIlIIllllIllIIlllIlllllllIlIlI == this.W() && this.IllllIlIIIIIIIlIllIlIIIlIllIIlllIIllIIllIIIIIllIIIlIllIlIlIIIlIIIIIlIIIlllIllllllIIII != 0L)) {
         this.lllIIllIIlIIIlllIIlllIIIlIlIllIIIlIIIllIlllIIlIIIlIlIlIIlllIIlllIlIlllIlIIlllIlIIIIIl = param1;
         this.llIIIlIIlllllllllllIIllllIllIIIIlIlIIIlIlllIlIllIIlIlIllIlIIllllIllIIlllIlllllllIlIlI = this.W();
         this.IllllIlIIIIIIIlIllIlIIIlIllIIlllIIllIIllIIIIIllIIIlIllIlIlIIIlIIIIIlIIIlllIllllllIIII = var4;
         return false;
      }
      long var6 = var4 - this.IllllIlIIIIIIIlIllIlIIIlIllIIlllIIllIIllIIIIIllIIIlIllIlIlIIIlIIIIIlIIIlllIllllllIIII;
      if (this.W() == me.octo.client.IllllllIllIIIllIllIIlIIIllIllIlIlIlIllllllllIIlllIllllIllIlIIIIlIIlIIIlIIlIlIIlIIIIlI.IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll.lllllIllllIlIIIIIIlllIIllllllIlIlIIlIIllIIlllllIIlIIIIIIlllllIIllllllllIIIlllIlllllll && this.a(this.lIIlIIIIIIIIIIlIlllIlIlIIlllIlIllIIIIIlllIlIlIlllIIIlIlllllllllllllllllllIIIllIIIlIIl) && var6 >= 3000L) {
         if (this.IIIIIlIIIIllllIlIIIllIIIlIIllIIllIllIIlIIlIllIllIIIIlllIIIlIllIlIllIlllIllIlIllIlllll >= 4) {
            this.a(this.W(), "Slayer pathfinding failed after " + this.IIIIIlIIIIllllIlIIIllIIIlIIllIIllIllIIlIIlIllIllIIIIlllIIIlIllIlIllIlllIllIlIllIlllll + " forge warps");
            return false;
         }
         int var7 = this.IIIIIlIIIIllllIlIIIllIIIlIIllIIllIllIIlIIlIllIllIIIIlllIIIlIllIlIllIlllIllIlIllIlllll;
         this.IIIIIlIIIIllllIlIIIllIIIlIIllIIllIllIIlIIlIllIllIIIIlllIIIlIllIlIllIlllIllIlIllIlllll = var7 + 1;
         this.bw();
         this.IllIllIIllIlllIIIllllIllIIIlIIIIllllIIllIlIIIIIIIIlIIllllllIIIllIIIIlIlIlIIlIlIlIlIll = llIlIllIllIllIlIllllIIlIlllIIIlllIlIllIllIIlIIIlIIlIIllllllIIlIlIIllIIIlIlIllIIllIllI.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl;
         me.octo.client.utils.player.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.c("§e[Dwarven] Slayer path failed — warping to forge (retry " + this.IIIIIlIIIIllllIlIIIllIIIlIIllIIllIllIIlIIlIllIllIIIIlllIIIlIllIlIllIlllIllIlIllIlllll + "/4)");
         this.a(me.octo.client.IIIIIIIIlIIIIIlIlllIllllIllllIlIlllIIllIIlllIIIlIIIlllIlIlIlIIlllIIlllIIIIIlIIIlIIllI.llIIlIIIlIlIlIIIllIlIlllllllllIllIlIlIIIlIlIllIllIIIllIIlllllIIllIlIIlIllllIlIllIlllI, 2000);
         return false;
      }
      if (var6 >= 10000L) {
         this.a(this.W(), "Dwarven commission pathfinding failed for " + var6 / 1000L + "s");
      }
      return false;
   }

   private final boolean a(IlIIIlIIIllIlIIIlIIIlIIIIlIIIlIIllIIIlIIlIIIlIllIllIIllIlIIIlllllIlllllIlIlIllIIIIIII param1) {
      int var2 = llIIllIlIIIIllIIlIIIlIllIllIllIIIllllIIlIIlIlIllIIllIIlIlIIIllllllllIIIIllIIlIIlIlIll.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.d();
      if (param1 == null) {
         return false;
      }
      List<String> var3 = lIllllIIIlIllIIIllllIIIlIIIlllIIlllIIllllIIlllIlllIIlIIIllIlllIllIlllIlIIIIIlIIIIIIll;
      if (var2 == 0 && var3.isEmpty()) {
         return false;
      }
      for (String var7 : var3) {
         boolean var8 = StringsKt.contains(param1.a(), var7, false);
         // Original bci 129..134 keeps a match pending forever under the unreachable nonzero d() guard.
         while (var8) {
            if (var2 == 0) {
               return true;
            }
         }
      }
      return false;
   }

   private final boolean bu() {
      int var1 = me.octo.client.llIIllIlIIIIllIIlIIIlIllIllIllIIIllllIIlIIlIlIllIIllIIlIlIIIllllllllIIIIllIIlIIlIlIll.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.d();
      boolean var2 = me.octo.client.IIlIlIllllIlllIIlIIlIlIlllIIIIlllllllIIIIIIIIllIIllIlllllIIIllIlIlIIIlIlIlllIllIllIlI.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.e().al();
      if (var1 != 0) {
         return var2;
      }
      if (var2) {
         return true;
      }
      return Math.random() < 0.8;
   }

   private final void bv() {
      int var1 = me.octo.client.llIIllIlIIIIllIIlIIIlIllIllIllIIIllllIIlIIlIlIllIIllIIlIlIIIllllllllIIIIllIIlIIlIlIll.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.c();
      IlIIIlIIIllIlIIIlIIIlIIIIlIIIlIIllIIIlIIlIIIlIllIllIIllIlIIIlllllIlllllIlIlIllIIIIIII var2 = this.lIIlIIIIIIIIIIlIlllIlIlIIlllIlIllIIIIIlllIlIlIlllIIIlIlllllllllllllllllllIIIllIIIlIIl;
      if (var1 != 0) {
         if (var2 != null) {
            this.aO();
            this.bw();
            this.a(IllllllIllIIIllIllIIlIIIllIllIlIlIlIllllllllIIlllIllllIllIlIIIIlIIlIIIlIIlIlIIlIIIIlI.IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll.lllllIllllIlIIIIIIlllIIllllllIlIlIIlIIllIIlllllIIlIIIIIIlllllIIllllllllIIIlllIlllllll);
         } else {
            this.ba();
            return;
         }
      }
      var2.b(this.lIlIIlIIIlIllIIIlIIIIlllllllllIIlllIlIllllIIIIIIlIlIIlIIIIIllIllllIllllIlllIlIlIlllII);
   }

   private final void bw() {
      this.lllIIllIIlIIIlllIIlllIIIlIlIllIIIlIIIllIlllIIlIIIlIlIlIIlllIIlllIlIlllIlIIlllIlIIIIIl = null;
      this.llIIIlIIlllllllllllIIllllIllIIIIlIlIIIlIlllIlIllIIlIlIllIlIIllllIllIIlllIlllllllIlIlI = null;
      this.IllllIlIIIIIIIlIllIlIIIlIllIIlllIIllIIllIIIIIllIIIlIllIlIlIIIlIIIIIlIIIlllIllllllIIII = 0L;
   }

   private final void b(IlIIIlIIIllIlIIIlIIIlIIIIlIIIlIIllIIIlIIlIIIlIllIllIIllIlIIIlllllIlllllIlIlIllIIIIIII param1) {
      int var2 = me.octo.client.llIIllIlIIIIllIIlIIIlIllIllIllIIIllllIIlIIlIlIllIIllIIlIlIIIllllllllIIIIllIIlIIlIlIll.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.c();
      this.aO();
      this.bw();
      this.IIIIIlIIIIllllIlIIIllIIIlIIllIIllIllIIlIIlIllIllIIIIlllIIIlIllIlIllIlllIllIlIllIlllll = 0;
      this.a(me.octo.client.IllllllIllIIIllIllIIlIIIllIllIlIlIlIllllllllIIlllIllllIllIlIIIIlIIlIIIlIIlIlIIlIIIIlI.IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll.lllllIllllIlIIIIIIlllIIllllllIlIlIIlIIllIIlllllIIlIIIIIIlllllIIllllllllIIIlllIlllllll);
      this.lIlIIlIIIlIllIIIlIIIIlllllllllIIlllIlIllllIIIIIIlIlIIlIIIIIllIllllIllllIlllIlIlIlllII.clear();
      this.IIIIIIIIllIllIIIlIllIllllIlIIlIIIIllIIIIIllIIIllIIlllIIlIIIlIIllIIllIIlIlIIIIIIIlllII.clear();
      this.lIIlIIIIIIIIIIlIlllIlIlIIlllIlIllIIIIIlllIlIlIlllIIIlIlllllllllllllllllllIIIllIIIlIIl = param1;
      if (var2 != 0 && this.lIIlIIIIIIIIIIlIlllIlIlIIlllIlIllIIIIIlllIlIlIlllIIIlIlllllllllllllllllllIIIllIIIlIIl != null) {
        this.lIIlIIIIIIIIIIlIlllIlIlIIlllIlIllIIIIIlllIlIlIlllIIIlIlllllllllllllllllllIIIllIIIlIIl.b(this.lIlIIlIIIlIllIIIlIIIIlllllllllIIlllIlIllllIIIIIIlIlIIlIIIIIllIllllIllllIlllIlIlIlllII);
      }
   }

   private final void a(IIllIlIIlIIlIllIIlllllllIlllIIlIIllllIlIlIllIlllIIllIIllIlIlllIllIIIlIlIllIlIllllllll var1) {
      IllllllIllIIIllIllIIlIIIllIllIlIlIlIllllllllIIlllIllllIllIlIIIIlIIlIIIlIIlIlIIlIIIIlI.IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll var2 = var1.b();
      this.a(var2, var1.d());
   }

   private final void a(
      IllllllIllIIIllIllIIlIIIllIllIlIlIlIllllllllIIlllIllllIllIlIIIIlIIlIIIlIIlIlIIlIIIIlI.IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll var1,
      String var2
   ) {
      this.ae().a(
         new lllIllIIllIIIIIIIlIIlIIIIIllllIlIIIIIllllIIlIIIIlllIIIIIIlIIIIlIlIIIIllIIllIIlllIIlll.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll(
            IIIIIIIIlIIIIIlIlllIllllIllllIlIlllIIllIIlllIIIlIIIlllIlIlIlIIlllIIlllIIIIIlIIIlIIllI.llIIlIIIlIlIlIIIllIlIlllllllllIllIlIlIIIlIlIllIllIIIllIIlllllIIllIlIIlIllllIlIllIlllI, (Function0<Unit>)() -> b(this, var1),
            var2, 0, 0, 0L, 0, (Function0<Unit>)() -> k(this), 120, null
         )
      );
   }

   private final void bx() {
      int var1 = llIIllIlIIIIllIIlIIIlIllIllIllIIIllllIIlIIlIlIllIIllIIlIlIIIllllllllIIIIllIIlIIlIlIll.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.c();
      this.lIIIIlIIIIlIIllIlIlIIlIlIlIIlIIlIllIIllllIlIllIllIIllIIIIllllllIlIlIlIIllIIlIIIlIlllI = false;
      this.llIlllIlIlllllllIlllIIlllIlIIIllllIIlIlIIIIIIIIlIIIIIIIIlIIllIIIIIIIIlIllllIlllIlllIl = false;
      this.IIIIlIIIlIllllIlIIlIlIlllllIIlIllIIIlIlllIIllIIlIIIIlIIlIIIIIIlllIIlIlIllIIlIIIllllIl = false;
      this.lIIIlIlIlIIlIIlIllIlIIlllIIIlIIlIlIIIlIlIIlIllIlllllIllIIIIlIlIlIIllIllIlIllIlIIIIIll = 0;
      if (var1 != 0) {
         LocalPlayer var2 = this.ap().player;
         if (var2 != null) {
            var2.clientSideCloseContainer();
         }
      }
      this.bw();
      this.IllIllIIllIlllIIIllllIllIIIlIIIIllllIIllIlIIIIIIIIlIIllllllIIIllIIIIlIlIlIIlIlIlIlIll = null;
      this.IllIIlIlIlIlIIllIIllIIIIIIIIIlllIIlllIlIllIIlIlllIIIIIlIllllIIlIlIllllIllllllIIIIIllI = null;
      this.IIIIIlIIIIllllIlIIIllIIIlIIllIIllIllIIlIIlIllIllIIIIlllIIIlIllIlIllIlllIllIlIllIlllll = 0;
      this.aO();
   }

   private final void b(
      IllllllIllIIIllIllIIlIIIllIllIlIlIlIllllllllIIlllIllllIllIlIIIIlIIlIIIlIIlIlIIlIIIIlI.IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll param1
   ) {
      int var2 = llIIllIlIIIIllIIlIIIlIllIllIllIIIllllIIlIIlIlIllIIllIIlIlIIIllllllllIIIIllIIlIIlIlIll.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.c();
      this.bx();
      me.octo.client.utils.IlIIIlIIIllIlIIIlIIIlIIIIlIIIlIIllIIIlIIlIIIlIllIllIIllIlIIIlllllIlllllIlIlIllIIIIIII var3 = this.lIIlIIIIIIIIIIlIlllIlIlIIlllIlIllIIIIIlllIlIlIlllIIIlIlllllllllllllllllllIIIllIIIlIIl;
      if (var3 != null && IIlIIllIlIlllllIIIllllllIlIlIlIIIIllIlIIIlIllIIIllIllIlllIlIIIlllIllIIlIIIIIIIllllIIl.IlIIlIlIIllIllllllIlIIlIIIIIllIIIIIIlIIIIllIIIIlIIlIIIIIlIlllIlIlIlIllIIIIlIIIllIIIIl.contains(param1)) {
         var3.j();
         this.b(var3);
         if (var2 != 0) {
            return;
         }
      }
      this.ba();
   }

   private final IIlIIllIlIlllllIIIllllllIlIlIlIIIIllIlIIIlIllIIIllIllIlllIlIIIlllIllIIlIIIIIIIllllIIl.llllIllIIlllIllIIlllIllIIIIlIlIIIIIllIIIlIlllIIllIIllllllIlIlllIIIllIlIIlIlIIllIIIIll by() {
      IlIIIlIIIllIlIIIlIIIlIIIIlIIIlIIllIIIlIIlIIIlIllIllIIllIlIIIlllllIlllllIlIlIllIIIIIII var1 = this.lIIlIIIIIIIIIIlIlllIlIlIIlllIlIllIIIIIlllIlIlIlllIIIlIlllllllllllllllllllIIIllIIIlIIl;
      String var2 = var1 != null ? var1.f() : null;
      if (var2 == null && var1 != null) {
         var2 = var1.a();
      }
      return new IIlIIllIlIlllllIIIllllllIlIlIlIIIIllIlIIIlIllIIIllIllIlllIlIIIlllIllIIlIIIIIIIllllIIl.llllIllIIlllIllIIlllIllIIIIlIlIIIIIllIIIlIlllIIllIIllllllIlIlllIIIllIlIIlIlIIllIIIIll(
         var2,
         var1 != null ? var1.h() : null,
         var1 != null ? var1.g() : null,
         this.lIlIIlIIIlIllIIIlIIIIlllllllllIIlllIlIllllIIIIIIlIlIIlIIIIIllIllllIllllIlllIlIlIlllII.size(),
         IllllllIllIIIllIllIIlIIIllIllIlIlIlIllllllllIIlllIllllIllIlIIIIlIIlIIIlIIlIlIIlIIIIlI.a(this, 0.0, 1, null)
      );
   }

   private final void bz() {
      this.aO();
      this.bw();
      this.IIIIlIIIlIllllIlIIlIlIlllllIIlIllIIIlIlllIIllIIlIIIIlIIlIIIIIIlllIIlIlIllIIlIIIllllIl = false;
      this.lIIIlIlIlIIlIIlIllIlIIlllIIIlIIlIlIIIlIlIIlIllIlllllIllIIIIlIlIlIIllIllIlIllIlIIIIIll = 0;
      this.lIIIIIIIllIllIlIIIlllIlIIlIIllIllllIlIlIIlIIllIIllIIIlIIlllIlIIIIIlllllIllllllIIlIllI = IIlllllIlIlllIllllIlllIllIllIIllIIIIlllIIlIlllIlIlIlIlIIllllIllIIIlIlIIIIlIIIlllIIllI.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl
         .d();
      this.bA();
      this.a(
         IllllllIllIIIllIllIIlIIIllIllIlIlIlIllllllllIIlllIllllIllIlIIIIlIIlIIIlIIlIlIIlIIIIlI.IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll.lIlllllIIIIlllllIlIIIIIIIllllIlIllIllIIlIIIIIIIIIlIlIIIlIIlIlIIIlIlllIllIIllIllIllllI
      );
   }

   private final void a(IllllIIlIIIlIIIIlIlIIlIIIllIllIIIIIlIIIllIlIIlIllllllIIIlllllIIIIlIllIlIlllIllIIIIIll var1) {
      this.aO();
      this.bw();
      this.IIIlIIllIIlIlIlIlllIIIIlIlIIIIlIllllllIIlllIllIlllIlIllIIllllIIIllllIIlIlIllIIIIllIll = var1;
      this.lIIIlIlIlIIlIIlIllIlIIlllIIIlIIlIlIIIlIlIIlIllIlllllIllIIIIlIlIlIIllIllIlIllIlIIIIIll = 0;
      this.lIIIIIIIllIllIlIIIlllIlIIlIIllIllllIlIlIIlIIllIIllIIIlIIlllIlIIIIIlllllIllllllIIlIllI = IIlllllIlIlllIllllIlllIllIllIIllIIIIlllIIlIlllIlIlIlIlIIllllIllIIIlIlIIIIlIIIlllIIllI.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl
         .d();
      this.a(
         IllllllIllIIIllIllIIlIIIllIllIlIlIlIllllllllIIlllIllllIllIlIIIIlIIlIIIlIIlIlIIlIIIIlI.IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll.lIIlllIlIIlIIIllIllllllIIIIIIllIIllIIIIIllIllIllllllIIlIIlIIIlllIIIIIlIIllIlIIIIIIIlI
      );
   }

   private final void bA() {
      this.IllIIlIllIIIlIllIlIIlIIIIlllIIIIIIlIllIllIllIIlIIIIIlIIIlIIlllIlllIIlllIIIlIIlIlIlIII = IIlllllIlIlllIllllIlllIllIllIIllIIIIlllIIlIlllIlIlIlIlIIllllIllIIIlIlIIIIlIIIlllIIllI.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl
         .c();
   }

   private final void bB() {
      if (me.octo.client.utils.commission.PolinexDwarvenClaimPriorityGuard.begin()) {
         this.bz();
         return;
      }
      this.aO();
      this.IIllIIllIllIIlIlIlIllIlIIlIIlIIlIIIIIlIIIIIllIllIIIIIllllIIIlIIllllIIIIllIIllIllIllll = this.lIIlIIIIIIIIIIlIlllIlIlIIlllIlIllIIIIIlllIlIlIlllIIIlIlllllllllllllllllllIIIllIIIlIIl;
      int var1 = llIIllIlIIIIllIIlIIIlIllIllIllIIIllllIIlIIlIlIllIIllIIlIlIIIllllllllIIIIllIIlIIlIlIll.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.d();
      me.octo.client.utils.player.IlIllIIllIIIlllIlIIlIlIIIIIIlIIlIIlllIIIlIllIllllIlIIlIIlllIIIllIllIllIIlIIIlllllIllI.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll var2 = lIIllIlIIllIIIlIIlIIlIIllIIllIIIllIIIlIlIIlIlIlIlIlIllIllIlIIlIIIllIlIIIlIIlIIlIIIlII.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.t();
      if (var1 == 0 && var2 != null) {
         this.bz();
      } else {
         this.a(IIIIlllIlIlIIllllIlIlIIlIlIllIlIllllIIIIIlIIIIIIIlIIIlIIIlIllIlIIlIIllllIlIlllllIllIl.llIlIIlIlIIllIlIIIlIIlIlIIIlIlIIIIIIIIIllllIlIllIIlIIlIllIIIIIIlIlIllIIIllIlllllIlllI.S());
      }
   }

   private final IlIIIlIIIllIlIIIlIIIlIIIIlIIIlIIllIIIlIIlIIIlIllIllIIllIlIIIlllllIlllllIlIlIllIIIIIII c(
      List<IlIIIlIIIllIlIIIlIIIlIIIIlIIIlIIllIIIlIIlIIIlIllIllIIllIlIIIlllllIlllllIlIlIllIIIIIII> param1
   ) {
      int var2 = llIIllIlIIIIllIIlIIIlIllIllIllIIIllllIIlIIlIlIllIIllIIlIlIIIllllllllIIIIllIIlIIlIlIll.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.d();
      Iterator<IlIIIlIIIllIlIIIlIIIlIIIIlIIIlIIllIIIlIIlIIIlIllIllIIllIlIIIlllllIlllllIlIlIllIIIIIII> var5 = param1.iterator();
      while (var5.hasNext()) {
         var5.next().j();
         if (var2 != 0) {
            // The nonstandard guard sends the iterator itself to the checkcast at 161.
            return (IlIIIlIIIllIlIIIlIIIlIIIIlIIIlIIllIIIlIIlIIIlIllIllIIllIlIIIlllllIlllllIlIlIllIIIIIII)(Object)var5;
         }
      }

      var5 = param1.iterator();
      if (var2 != 0) {
         return (IlIIIlIIIllIlIIIlIIIlIIIIlIIIlIIllIIIlIIlIIIlIllIllIIllIlIIIlllllIlllllIlIlIllIIIIIII)(Object)var5;
      }
      if (!var5.hasNext()) {
         throw new java.util.NoSuchElementException();
      }
      IlIIIlIIIllIlIIIlIIIlIIIIlIIIlIIllIIIlIIlIIIlIllIllIIllIlIIIlllllIlllllIlIlIllIIIIIII var6 = var5.next();
      if (!var5.hasNext()) {
         return var6;
      }

      Iterator<BlockPos> var13 = var6.i().iterator();
      BlockPos var14 = null;
      if (var13.hasNext()) {
         var14 = var13.next();
         if (var13.hasNext()) {
            double var15 = IlIIIllIllIIIIIIIIllIIIIIlIlIIIlIllIlllIlIlIlIIIllIlIIIlIIlIlIllIllIIlllIlllIllllIlIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.c(var14, true);
            do {
               BlockPos var17 = var13.next();
               double var18 = IlIIIllIllIIIIIIIIllIIIIIlIlIIIlIllIlllIlIlIlIIIllIlIIIlIIlIlIllIllIIlllIlllIllllIlIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.c(var17, true);
               if (Double.compare(var15, var18) > 0) {
                  var14 = var17;
                  var15 = var18;
               }
            } while (var13.hasNext());
         }
      }
      double var7 = var14 != null ? IlIIIllIllIIIIIIIIllIIIIIlIlIIIlIllIlllIlIlIlIIIllIlIIIlIIlIlIllIllIIlllIlllIllllIlIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.c(var14, true) : Double.MAX_VALUE;
      do {
         IlIIIlIIIllIlIIIlIIIlIIIIlIIIlIIllIIIlIIlIIIlIllIllIIllIlIIIlllllIlllllIlIlIllIIIIIII var9 = var5.next();
         Iterator<BlockPos> var15 = var9.i().iterator();
         BlockPos var17 = null;
         if (var15.hasNext()) {
            var17 = var15.next();
            if (var15.hasNext()) {
               double var18 = IlIIIllIllIIIIIIIIllIIIIIlIlIIIlIllIlllIlIlIlIIIllIlIIIlIIlIlIllIllIIlllIlllIllllIlIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.c(var17, true);
               do {
                  BlockPos var20 = var15.next();
                  double var21 = IlIIIllIllIIIIIIIIllIIIIIlIlIIIlIllIlllIlIlIlIIIllIlIIIlIIlIlIllIllIIlllIlllIllllIlIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.c(var20, true);
                  if (Double.compare(var18, var21) > 0) {
                     var17 = var20;
                     var18 = var21;
                  }
               } while (var15.hasNext());
            }
         }
         double var10 = var17 != null ? IlIIIllIllIIIIIIIIllIIIIIlIlIIIlIllIlllIlIlIlIIIllIlIIIlIIlIlIllIllIIlllIlllIllllIlIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.c(var17, true) : Double.MAX_VALUE;
         if (Double.compare(var7, var10) > 0) {
            var6 = var9;
            var7 = var10;
         }
      } while (var5.hasNext());
      return var6;
   }

   private final IlIIIlIIIllIlIIIlIIIlIIIIlIIIlIIllIIIlIIlIIIlIllIllIIllIlIIIlllllIlllllIlIlIllIIIIIII bC() {
      IlIIIlIIIllIlIIIlIIIlIIIIlIIIlIIllIIIlIIlIIIlIllIllIIllIlIIIlllllIlllllIlIlIllIIIIIII var2 = null;
      double var3 = Double.MAX_VALUE;
      int var1 = llIIllIlIIIIllIIlIIIlIllIllIllIIIllllIIlIIlIlIllIIllIIlIlIIIllllllllIIIIllIIlIIlIlIll.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.c();
      for (String var6 : llIIIIlIlIllIllIllIIIlIllIIlIIlIIllIlIlIIIllIllIlIIllIllIIlIIIIllIIIIllIIIIIIIIlIllII) {
         if (var1 == 0) {
            continue;
         }
         IlIIIlIIIllIlIIIlIIIlIIIIlIIIlIIllIIIlIIlIIIlIllIllIIllIlIIIlllllIlllllIlIlIllIIIIIII var7 = IIIIlllIlIlIIllllIlIlIIlIlIllIlIllllIIIIIlIIIIIIIlIIIlIIIlIllIlIIlIIllllIlIlllllIllIl.llIlIIlIlIIllIlIIIlIIlIlIIIlIlIIIIIIIIIllllIlIllIIlIIlIllIIIIIIlIlIllIIIllIlllllIlllI.o(var6);
         if (var7 == null) {
            continue;
         }

         Iterator<BlockPos> var10 = var7.i().iterator();
         double var8 = Double.MAX_VALUE;
         if (var10.hasNext()) {
            var8 = IlIIIllIllIIIIIIIIllIIIIIlIlIIIlIllIlllIlIlIlIIIllIlIIIlIIlIlIllIllIIlllIlllIllllIlIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.c(var10.next(), true);
            while (var10.hasNext()) {
               var8 = Math.min(var8, IlIIIllIllIIIIIIIIllIIIIIlIlIIIlIllIlllIlIlIlIIIllIlIIIlIIlIlIllIllIIlllIlllIllllIlIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.c(var10.next(), true));
            }
         }
         if (var8 < var3) {
            var3 = var8;
            var2 = var7;
         }
      }
      return var2;
   }

   private final Integer b(me.octo.client.events.impl.llIlIllIllIllIlIllllIIlIlllIIIlllIlIllIllIIlIIIlIIlIIllllllIIlIlIIllIIIlIlIllIIllIllI param1) {
      int var2 = llIIllIlIIIIllIIlIIIlIllIllIllIIIllllIIlIIlIlIllIIllIIlIlIIIllllllllIIIIllIIlIIlIlIll.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.c();
      List<Slot> var3 = var2 != 0 ? param1.m() : null;
      if (var3 == null) {
         var3 = CollectionsKt.emptyList();
      }
      List<Slot> first = CollectionsKt.take(var3, 27);
      if (var2 == 0 || !first.isEmpty()) {
         for (Slot var8 : first) {
            if (var8.getItem().isEmpty()) {
               return null;
            }
         }
      }

      for (int var4 = 9; var4 < 17; ++var4) {
         Slot var5 = var3.get(var4);
         me.octo.client.utils.player.IlIllIIllIIIlllIlIIlIlIIIIIIlIIlIIlllIIIlIllIllllIlIIlIIlllIIIllIllIllIIlIIIlllllIllI items = me.octo.client.utils.player.IlIllIIllIIIlllIlIIlIlIIIIIIlIIlIIlllIIIlIllIllllIlIIlIIlllIIIllIllIllIIlIIIlllllIllI.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI;
         ItemStack item = var5.getItem();
         Intrinsics.checkNotNullExpressionValue(item, "getItem(...)");
         List<Component> var6 = items.d(item);
         if (!var6.isEmpty()) {
            for (Component var11 : var6) {
               IIllIIIlIllllIlIlIIIlIIIlIIIlIIllIIllIIlIllIIIIlIlIIllIIllIIllllIlIIllIIIIIIllIllIlll format = IIllIIIlIllllIlIlIIIlIIIlIIIlIIllIIllIIlIllIIIIlIlIIllIIllIIllllIlIIllIIIIIIllIllIlll.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI;
               String text = var11.getString();
               Intrinsics.checkNotNullExpressionValue(text, "getString(...)");
               if (StringsKt.contains(format.a(text), "COMPLETED", false)) {
                  return var5.index;
               }
            }
         }
      }
      return null;
   }

   private final List<IlIIIlIIIllIlIIIlIIIlIIIIlIIIlIIllIIIlIIlIIIlIllIllIIllIlIIIlllllIlllllIlIlIllIIIIIII> c(
      me.octo.client.events.impl.llIlIllIllIllIlIllllIIlIlllIIIlllIlIllIllIIlIIIlIIlIIllllllIIlIlIIllIIIlIlIllIIllIllI param1
   ) {
      int var2 = llIIllIlIIIIllIIlIIIlIllIllIllIIIllllIIlIIlIlIllIIllIIlIlIIIllllllllIIIIllIIlIIlIlIll.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.c();
      List<Slot> var3 = var2 != 0 ? param1.m() : null;
      if (var3 == null) {
         var3 = CollectionsKt.emptyList();
      }
      List<Slot> first = CollectionsKt.take(var3, 27);
      if (var2 == 0 || !first.isEmpty()) {
         for (Slot var8 : first) {
            if (var8.getItem().isEmpty()) {
               return null;
            }
         }
      }

      ArrayList<IlIIIlIIIllIlIIIlIIIlIIIIlIIIlIIllIIIlIIlIIIlIllIllIIllIlIIIlllllIlllllIlIlIllIIIIIII> var4 = new ArrayList<>();
      slots:
      for (int var5 = 9; var5 < 17; ++var5) {
         if (var5 >= var3.size()) {
            if (var2 == 0) {
               break;
            }
            continue;
         }
         Slot var6 = var3.get(var5);
         ItemStack var7 = var6.getItem();
         if (var7 == null) {
            continue;
         }
         List<Component> var8 = me.octo.client.utils.player.IlIllIIllIIIlllIlIIlIlIIIIIIlIIlIIlllIIIlIllIllllIlIIlIIlllIIIllIllIllIIlIIIlllllIllI.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.d(var7);
         if (!var8.isEmpty()) {
            for (Component var13 : var8) {
               IIllIIIlIllllIlIlIIIlIIIlIIIlIIllIIllIIlIllIIIIlIlIIllIIllIIllllIlIIllIIIIIIllIllIlll format = IIllIIIlIllllIlIlIIIlIIIlIIIlIIllIIllIIlIllIIIIlIlIIllIIllIIllllIlIIllIIIIIIllIllIlll.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI;
               String text = var13.getString();
               Intrinsics.checkNotNullExpressionValue(text, "getString(...)");
               if (StringsKt.contains(format.a(text), "COMPLETED", false)) {
                  continue slots;
               }
            }
         }
         if (var8.size() < 5) {
            continue;
         }
         IIllIIIlIllllIlIlIIIlIIIlIIIlIIllIIllIIlIllIIIIlIlIIllIIllIIllllIlIIllIIIIIIllIllIlll format = IIllIIIlIllllIlIlIIIlIIIlIIIlIIllIIllIIlIllIIIIlIlIIllIIllIIllllIlIIllIIIIIIllIllIlll.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI;
         String text = var8.get(4).getString();
         Intrinsics.checkNotNullExpressionValue(text, "getString(...)");
         String var9 = format.a(text);
         if (StringsKt.contains(var9, "Elusive", false) || StringsKt.contains(var9, "Golden Goblin", false)) {
            continue;
         }

         List<String> generic = lIIIIIllllIlIllIllIIIlIlIlIlllIIlIIIIIIIIlIlIllIlIIlIIIIlIIIIlIIIIIIIllIlIIIIIlllIIIl;
         boolean mine = false;
         if (!generic.isEmpty()) {
            for (String part : generic) {
               if (StringsKt.contains(var9, part, false)) {
                  mine = true;
                  break;
               }
            }
         }
         if (mine) {
            IlIIIlIIIllIlIIIlIIIlIIIIlIIIlIIllIIIlIIlIIIlIllIllIIllIlIIIlllllIlllllIlIlIllIIIIIII var10 = this.IIllIIllIllIIlIlIlIllIlIIlIIlIIlIIIIIlIIIIIllIllIIIIIllllIIIlIIllllIIIIllIIllIllIllll;
            if (var10 != null) {
               List<String> combat = lIllllIIIlIllIIIllllIIIlIIIlllIIlllIIllllIIlllIlllIIlIIIllIlllIllIlllIlIIIIIlIIIIIIll;
               boolean slayer = false;
               if (!combat.isEmpty()) {
                  for (String part : combat) {
                     if (StringsKt.contains(var10.a(), part, false)) {
                        slayer = true;
                        break;
                     }
                  }
               }
               if (!slayer) {
                  IlIIIlIIIllIlIIIlIIIlIIIIlIIIlIIllIIIlIIlIIIlIllIllIIllIlIIIlllllIlllllIlIlIllIIIIIII var11 = new IlIIIlIIIllIlIIIlIIIlIIIIlIIIlIIllIIIlIIlIIIlIllIllIIllIlIIIlllllIlllllIlIlIllIIIIIII(var10.a(), var10.b(), var10.c(), var10.d(), var10.e());
                  var11.a(var9);
                  var4.add(var11);
                  continue;
               }
            }

            IlIIIlIIIllIlIIIlIIIlIIIIlIIIlIIllIIIlIIlIIIlIllIllIIllIlIIIlllllIlllllIlIlIllIIIIIII var13 = this.bC();
            if (var13 != null) {
               var13.a(var9);
               var4.add(var13);
            }
         } else {
            List<String> names = IlllllIlIIIIIIlIIIllIIIIIIIIIIIllIllllllIIlIIllIIIIIIlllllIIIIIlIlllIIIlIllIlllIllllI;
            if (!names.isEmpty()) {
               for (String part : names) {
                  if (StringsKt.contains(var9, part, false)) {
                     IlIIIlIIIllIlIIIlIIIlIIIIlIIIlIIllIIIlIIlIIIlIllIllIIllIlIIIlllllIlllllIlIlIllIIIIIII var12 = IIIIlllIlIlIIllllIlIlIIlIlIllIlIllllIIIIIlIIIIIIIlIIIlIIIlIllIlIIlIIllllIlIlllllIllIl.llIlIIlIlIIllIlIIIlIIlIlIIIlIlIIIIIIIIIllllIlIllIIlIIlIllIIIIIIlIlIllIIIllIlllllIlllI.o(var9);
                     if (var12 != null) {
                        var12.a(var9);
                        var4.add(var12);
                     }
                     continue slots;
                  }
               }
            }
         }
      }
      return CollectionsKt.toList(var4);
   }

   private final List<IlIIIlIIIllIlIIIlIIIlIIIIlIIIlIIllIIIlIIlIIIlIllIllIIllIlIIIlllllIlllllIlIlIllIIIIIII> bD() {
      ArrayList<IlIIIlIIIllIlIIIlIIIlIIIIlIIIlIIllIIIlIIlIIIlIllIllIIllIlIIIlllllIlllllIlIlIllIIIIIII> var2 = new ArrayList<>();
      int var1 = llIIllIlIIIIllIIlIIIlIllIllIllIIIllllIIlIIlIlIllIIllIIlIlIIIllllllllIIIIllIIlIIlIlIll.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.c();
      for (String var5 : lIIllIIIlIlIIIlIIIIIlIlIIlIIIIIIIIlIIllIIIIlIlllIIllIIllIIlllllllIIllIllIlllllIlIlIII.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.h()) {
         if (StringsKt.contains(var5, "Elusive", false)
            || var1 != 0 && (StringsKt.contains(var5, "Golden Goblin", false) || StringsKt.contains(var5, "DONE", false))) {
            continue;
         }

         List<String> generic = lIIIIIllllIlIllIllIIIlIlIlIlllIIlIIIIIIIIlIlIllIlIIlIIIIlIIIIlIIIIIIIllIlIIIIIlllIIIl;
         boolean mine = false;
         if (var1 == 0 || !generic.isEmpty()) {
            for (String part : generic) {
               if (StringsKt.contains(var5, part, false)) {
                  // With a forced zero guard the match loops at bci 278..283.
                  do {
                     mine = true;
                  } while (var1 == 0);
                  break;
               }
            }
         }
         if (mine) {
            IlIIIlIIIllIlIIIlIIIlIIIIlIIIlIIllIIIlIIlIIIlIllIllIIllIlIIIlllllIlllllIlIlIllIIIIIII var6 = this.IIllIIllIllIIlIlIlIllIlIIlIIlIIlIIIIIlIIIIIllIllIIIIIllllIIIlIIllllIIIIllIIllIllIllll;
            if (var6 != null) {
               List<String> combat = lIllllIIIlIllIIIllllIIIlIIIlllIIlllIIllllIIlllIlllIIlIIIllIlllIllIlllIlIIIIIlIIIIIIll;
               boolean slayer = false;
               if (!combat.isEmpty()) {
                  for (String part : combat) {
                     if (StringsKt.contains(var6.a(), part, false)) {
                        slayer = true;
                        break;
                     }
                  }
               }
               if (!slayer) {
                  IlIIIlIIIllIlIIIlIIIlIIIIlIIIlIIllIIIlIIlIIIlIllIllIIllIlIIIlllllIlllllIlIlIllIIIIIII var7 = new IlIIIlIIIllIlIIIlIIIlIIIIlIIIlIIllIIIlIIlIIIlIllIllIIllIlIIIlllllIlllllIlIlIllIIIIIII(var6.a(), var6.b(), var6.c(), var6.d(), var6.e());
                  var7.a(var5);
                  var2.add(var7);
                  continue;
               }
            }

            IlIIIlIIIllIlIIIlIIIlIIIIlIIIlIIllIIIlIIlIIIlIllIllIIllIlIIIlllllIlllllIlIlIllIIIIIII var9 = this.bC();
            if (var9 != null) {
               var9.a(var5);
               var2.add(var9);
            }
         } else {
            names:
            for (String part : IlllllIlIIIIIIlIIIllIIIIIIIIIIIllIllllllIIlIIllIIIIIIlllllIIIIIlIlllIIIlIllIlllIllllI) {
               // At bci 611 a zero guard repeats this comparison with the same string.
               while (StringsKt.contains(var5, part, false)) {
                  if (var1 != 0) {
                     IlIIIlIIIllIlIIIlIIIlIIIIlIIIlIIllIIIlIIlIIIlIllIllIIllIlIIIlllllIlllllIlIlIllIIIIIII var9 = IIIIlllIlIlIIllllIlIlIIlIlIllIlIllllIIIIIlIIIIIIIlIIIlIIIlIllIlIIlIIllllIlIlllllIllIl.llIlIIlIlIIllIlIIIlIIlIlIIIlIlIIIIIIIIIllllIlIllIIlIIlIllIIIIIIlIlIllIIIllIlllllIlllI.o(part);
                     if (var9 != null) {
                        var9.a(var5);
                        var2.add(var9);
                     }
                     break names;
                  }
               }
            }
         }
      }
      return CollectionsKt.toList(var2);
   }

   @Override
   public void ba() {
      int var1 = llIIllIlIIIIllIIlIIIlIllIllIllIIIllllIIlIIlIlIllIIllIIlIlIIIllllllllIIIIllIIlIIlIlIll.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.c();
      if (var1 != 0 && IIlllIllIIllIIllIlIIlIlIlIlllllllIllIllIIIIllllIlIIIIIIlIllIIlllIlIlIIIIllllIlllllIIl.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.g() != IIIIIIIIlIIIIIlIlllIllllIllllIlIlllIIllIIlllIIIlIIIlllIlIlIlIIlllIIlllIIIIIlIIIlIIllI.IIllIlIIIIlIllllllllllIlIIllIIIIllIlIllIlllIIlIIlIIIIIlIlIIlIlIIlIllIllIIIIIllllIlIIl) {
         this.a(IIIIIIIIlIIIIIlIlllIllllIllllIlIlllIIllIIlllIIIlIIIlllIlIlIlIIlllIIlllIIIIIlIIIlIIllI.llIIlIIIlIlIlIIIllIlIlllllllllIllIlIlIIIlIlIllIllIIIllIIlllllIIllIlIIlIllllIlIllIlllI, 5000);
         return;
      }
      List<IlIIIlIIIllIlIIIlIIIlIIIIlIIIlIIllIIIlIIlIIIlIllIllIIllIlIIIlllllIlllllIlIlIllIIIIIII> var2 = this.bD();
      if (var1 != 0 && var2.isEmpty()) {
         this.bB();
         return;
      }
      this.b(this.c(var2));
   }

   @Override
   public void M() {
      int var1 = llIIllIlIIIIllIIlIIIlIllIllIllIIIllllIIlIIlIlIllIIllIIlIlIIIllllllllIIIIllIIlIIlIlIll.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.d();
      this.aM();
      boolean var2 = lIIllIlIIllIIIlIIlIIlIIllIIllIIIllIIIlIlIIlIlIlIlIlIllIllIlIIlIIIllIlIIIlIIlIIlIIIlII.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.g() != null;
      boolean var3 = lIIllIlIIllIIIlIIlIIlIIllIIllIIIllIIIlIlIIlIlIlIlIlIllIllIlIIlIIIllIlIIIlIIlIIlIIIlII.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.q() != null;
      boolean var4 = this.a5() != null;
      boolean var5 = IIlllIllIIllIIllIlIIlIlIlIlllllllIllIllIIIIllllIlIIIIIIlIllIIlllIlIlIIIIllllIlllllIIl.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.g() == IIIIIIIIlIIIIIlIlllIllllIllllIlIlllIIllIIlllIIIlIIIlllIlIlIlIIlllIIlllIIIIIlIIIlIIllI.IIllIlIIIIlIllllllllllIlIIllIIIIllIlIllIlllIIlIIlIIIIIlIlIIlIlIIlIllIllIIIIIllllIlIIl;
      if (var1 != 0) {
         if (!var2) {
            this.b(CollectionsKt.listOf(IIIIIIIIlIIIIIlIlllIllllIllllIlIlllIIllIIlllIIIlIIIlllIlIlIlIIlllIIlllIIIIIlIIIlIIllI.IIllIlIIIIlIllllllllllIlIIllIIIIllIlIllIlllIIlIIlIIIIIlIlIIlIlIIlIllIllIIIIIllllIlIIl));
         }
         this.N();
         return;
      }
      if (!var2 || !var3 || !var4 || !var5) {
         if (!var2) {
            this.bg();
         }
         if (!var3) {
            this.c(4);
         }
         if (!var4) {
            this.bf();
         }
         if (!var5) {
            this.b(CollectionsKt.listOf(IIIIIIIIlIIIIIlIlllIllllIllllIlIlllIIllIIlllIIIlIIIlllIlIlIlIIlllIIlllIIIIIlIIIlIIllI.IIllIlIIIIlIllllllllllIlIIllIIIIllIlIllIlllIIlIIlIIIIIlIlIIlIlIIlIllIllIIIIIllllIlIIl));
         }
         this.N();
         return;
      }

      super.M();
      this.IIllIIllIllIIlIlIlIllIlIIlIIlIIlIIIIIlIIIIIllIllIIIIIllllIIIlIIllllIIIIllIIllIllIllll = null;
      this.lIIlIIIIIIIIIIlIlllIlIlIIlllIlIllIIIIIlllIlIlIlllIIIlIlllllllllllllllllllIIIllIIIlIIl = null;
      this.llIlllIlIlllllllIlllIIlllIlIIIllllIIlIlIIIIIIIIlIIIIIIIIlIIllIIIIIIIIlIllllIlllIlllIl = false;
      this.lIIIIlIIIIlIIllIlIlIIlIlIlIIlIIlIllIIllllIlIllIllIIllIIIIllllllIlIlIlIIllIIlIIIlIlllI = false;
      this.IllIllIIllIlllIIIllllIllIIIlIIIIllllIIllIlIIIIIIIIlIIllllllIIIllIIIIlIlIlIIlIlIlIlIll = null;
      this.IllIIlIlIlIlIIllIIllIIIIIIIIIlllIIlllIlIllIIlIlllIIIIIlIllllIIlIlIllllIllllllIIIIIllI = null;
      this.IIIIIlIIIIllllIlIIIllIIIlIIllIIllIllIIlIIlIllIllIIIIlllIIIlIllIlIllIlllIllIlIllIlllll = 0;
      this.a(CollectionsKt.listOf(
         new llIIIlllIllIIlIlIllllIlIlIIlIIIIIIlIllllIllllIllIIIlIllllIlIlIlllIlIIIIlIIllIlIIIIllI(me.octo.client.llIIlllIIllIlllllllIllIlIIIIllllllIlIlIIllllllIllllIIIIlIIIlllllIlllIlIIlIlIllIIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl, () -> l(this), true),
         new llIIIlllIllIIlIlIllllIlIlIIlIIIIIIlIllllIllllIllIIIlIllllIlIlIlllIlIIIIlIIllIlIIIIllI(me.octo.client.llIIlllIIllIlllllllIllIlIIIIllllllIlIlIIllllllIllllIIIIlIIIlllllIlllIlIIlIlIllIIIlIIl.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII, IIlIIllIlIlllllIIIllllllIlIlIlIIIIllIlIIIlIllIIIllIllIlllIlIIIlllIllIIlIIIIIIIllllIIl::bF, false),
         new llIIIlllIllIIlIlIllllIlIlIIlIIIIIIlIllllIllllIllIIIlIllllIlIlIlllIlIIIIlIIllIlIIIIllI(me.octo.client.llIIlllIIllIlllllllIllIlIIIIllllllIlIlIIllllllIllllIIIIlIIIlllllIlllIlIIlIlIllIIIlIIl.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl, IIlIIllIlIlllllIIIllllllIlIlIlIIIIllIlIIIlIllIIIllIllIlllIlIIIlllIllIIlIIIIIIIllllIIl::bG, false),
         new llIIIlllIllIIlIlIllllIlIlIIlIIIIIIlIllllIllllIllIIIlIllllIlIlIlllIlIIIIlIIllIlIIIIllI(me.octo.client.llIIlllIIllIlllllllIllIlIIIIllllllIlIlIIllllllIllllIIIIlIIIlllllIlllIlIIlIlIllIIIlIIl.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI, IIlIIllIlIlllllIIIllllllIlIlIlIIIIllIlIIIlIllIIIllIllIlllIlIIIlllIllIIlIIIIIIIllllIIl::bH, false)
      ));
      this.ba();
   }

   @Override
   public void O() {
      int var1 = llIIllIlIIIIllIIlIIIlIllIllIllIIIllllIIlIIlIlIllIIllIIlIlIIIllllllllIIIIllIIlIIlIlIll.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.c();
      llIlllllIIlllIllllIllIIIlllIIIIlllIIlIlIlIllIlIllIIIlIlllIlIIllllIlIIlIlIIlllIllIIIII.a(llIlllllIIlllIllllIllIIIlllIIIIlllIIlIlIlIllIlIllIIIlIlllIlIIllllIlIIlIlIIlllIllIIIII.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl, "Commission Info", 0, 2, null);
      me.octo.client.utils.llIlllllllllllIlIIlIIIIlllIlllIIlIlllllIllIIIllIIlllIlIIlIlIlIlIIllllllIlllIIIlIlIllI.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll var3 = var1 != 0 ? lIIllIlIIllIIIlIIlIIlIIllIIllIIIllIIIlIlIIlIlIlIlIlIllIllIlIIlIIIllIlIIIlIIlIIlIIIlII.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.g() : null;
      int var2 = 400;
      if (var3 != null) {
         int var4 = var3.g();
         if (var4 == 0 || var4 == 1) {
            var2 = 100;
         } else if (var4 == 2) {
            var2 = 200;
         }
      }
      lIIllIlIIllIIIlIIlIIlIIllIIllIIIllIIIlIlIIlIlIlIlIlIllIllIlIIlIIIllIlIIIlIIlIIlIIIlII.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.a(0, var2);
      llIlllllIIlllIllllIllIIIlllIIIIlllIIlIlIlIllIlIllIIIlIlllIlIIllllIlIIlIlIIlllIllIIIII.a(llIlllllIIlllIllllIllIIIlllIIIIlllIIlIlIlIllIlIllIIIlIlllIlIIllllIlIIlIlIIlllIllIIIII.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl, "Mining Info", 0, 2, null);
      lIIllIlIIllIIIlIIlIIlIIllIIllIIIllIIIlIlIIlIlIlIlIlIllIllIlIIlIIIllIlIIIlIIlIIlIIIlII.b(lIIllIlIIllIIIlIIlIIlIIllIIllIIIllIIIlIlIIlIlIlIlIlIllIllIlIIlIIIllIlIIIlIIlIIlIIIlII.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI, 1, false, 2, null);
      lIIllIlIIllIIIlIIlIIlIIllIIllIIIllIIIlIlIIlIlIlIlIlIllIllIlIIlIIIllIlIIIlIIlIIlIIIlII.a(lIIllIlIIllIIIlIIlIIlIIllIIllIIIllIIIlIlIIlIlIlIlIlIllIllIlIIlIIIllIlIIIlIIlIIlIIIlII.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI, 1, false, 2, null);
      lIIllIlIIllIIIlIIlIIlIIllIIllIIIllIIIlIlIIlIlIlIlIlIllIllIlIIlIIIllIlIIIlIIlIIlIIIlII.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.h(1);
      lIIllIlIIllIIIlIIlIIlIIllIIllIIIllIIIlIlIIlIlIlIlIlIllIllIlIIlIIIllIlIIIlIIlIIlIIIlII.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.e(1);
      lIIllIlIIllIIIlIIlIIlIIllIIllIIIllIIIlIlIIlIlIlIlIlIllIllIlIIlIIIllIlIIIlIIlIIlIIIlII.c(lIIllIlIIllIIIlIIlIIlIIllIIllIIIllIIIlIlIIlIlIlIlIlIllIllIlIIlIIIllIlIIIlIIlIIlIIIlII.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI, 1, false, 2, null);
      lIIllIlIIllIIIlIIlIIlIIllIIllIIIllIIIlIlIIlIlIlIlIlIllIllIlIIlIIIllIlIIIlIIlIIlIIIlII.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.i(1);
   }

   @Override
   public boolean af() {
      try {
         if (this.W()
            == IllllllIllIIIllIllIIlIIIllIllIlIlIlIllllllllIIlllIllllIllIlIIIIlIIlIIIlIIlIlIIlIIIIlI.IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll.IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll
            )
          {
            return true;
         }
      } catch (NoWhenBranchMatchedException var1) {
         throw (RuntimeException)a(var1);
      }

      return false;
   }

   private static final long a(IIlIIllIlIlllllIIIllllllIlIlIlIIIIllIlIIIlIllIIIllIllIlllIlIIIlllIllIIlIIIIIIIllllIIl var0) {
      return var0.aJ().b() + 15000L;
   }

   private static final Object b(IIlIIllIlIlllllIIIllllllIlIlIlIIIIllIlIIIlIllIIIllIllIlllIlIIIlllIllIIlIIIIIIIllllIIl var0) {
      return TuplesKt.to(
         var0.aJ().a(),
         IIlllIllIIllIIllIlIIlIlIlIlllllllIllIllIIIIllllIlIIIIIIlIllIIlllIlIlIIIIllllIlllllIIl.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI
            .g()
      );
   }

   private static final Object c(IIlIIllIlIlllllIIIllllllIlIlIlIIIIllIlIIIlIllIIIllIllIlllIlIIIlllIllIIlIIIIIIIllllIIl var0) {
      int var1 = llIIllIlIIIIllIIlIIIlIllIllIllIIIllllIIlIIlIlIllIIllIIlIlIIIllllllllIIIIllIIlIIlIlIll.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.c();
      IllllIIlIIIlIIIIlIlIIlIIIllIllIIIIIlIIIllIlIIlIllllllIIIlllllIIIIlIllIlIlllIllIIIIIll var2 = var0.IIIlIIllIIlIlIlIlllIIIIlIlIIIIlIllllllIIlllIllIlllIlIllIIllllIIIllllIIlIlIllIIIIllIll;
      BlockPos var3 = var2 != null ? var2.a() : null;
      Triple<Integer, Integer, Integer> var4 = IllllllIllIIIllIllIIlIIIllIllIlIlIlIllllllllIIlllIllllIllIlIIIIlIIlIIIlIIlIlIIlIIIIlI.a(var0, 0.0, 1, null);
      int var5 = me.octo.client.utils.player.IllIIlIIIIlIIIlIlIlllllIIIIlllllIlIllIllIIllIIlllIllllIIIlIIIllIIlIIIIllIlIlIIIlllIll.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.K();
      int var6 = var0.lIIIlIlIlIIlIIlIllIlIIlllIIIlIIlIlIIIlIlIIlIllIlllllIllIIIIlIlIlIIllIllIlIllIlIIIIIll;
      boolean var7 = var0.IIIIlIIIlIllllIlIIlIlIlllllIIlIllIIIlIlllIIllIIlIIIIlIIlIIIIIIlllIIlIlIllIIlIIIllllIl;
      Screen var8 = var0.ap().screen;
      Component var9 = var8 != null ? var8.getTitle() : null;
      String var10 = var9 != null ? var9.getString() : null;
      return new IIlIIllIlIlllllIIIllllllIlIlIlIIIIllIlIIIlIllIIIllIllIlllIlIIIlllIllIIlIIIIIIIllllIIl.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll(var3, var4, var5, var6, var7, var1 != 0 ? var10 : null, IllllIIIIIlllIIllIIIIIllIlIllllIIIIllIlIlIIllIIIlllllIIIIIIIIlIIlIlIIIIIlIllIIIlIlIlI.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.y());
   }

   private static final Object d(IIlIIllIlIlllllIIIllllllIlIlIlIIIIllIlIIIlIllIIIllIllIlllIlIIIlllIllIIlIIIIIIIllllIIl var0) {
      int var1 = llIIllIlIIIIllIIlIIIlIllIllIllIIIllllIIlIIlIlIllIIllIIlIlIIIllllllllIIIIllIIlIIlIlIll.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.c();
      me.octo.client.utils.player.IlIllIIllIIIlllIlIIlIlIIIIIIlIIlIIlllIIIlIllIllllIlIIlIIlllIIIllIllIllIIlIIIlllllIllI.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll var2 = lIIllIlIIllIIIlIIlIIlIIllIIllIIIllIIIlIlIIlIlIlIlIlIllIllIlIIlIIIllIlIIIlIIlIIlIIIlII.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.t();
      Integer var3 = var2 != null ? var2.b() : null;
      Triple<Integer, Integer, Integer> var4 = IllllllIllIIIllIllIIlIIIllIllIlIlIlIllllllllIIlllIllllIllIlIIIIlIIlIIIlIIlIlIIlIIIIlI.a(var0, 0.0, 1, null);
      int var5 = me.octo.client.utils.player.IllIIlIIIIlIIIlIlIlllllIIIIlllllIlIllIllIIllIIlllIllllIIIlIIIllIIlIIIIllIlIlIIIlllIll.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.K();
      int var6 = var0.lIIIlIlIlIIlIIlIllIlIIlllIIIlIIlIlIIIlIlIIlIllIlllllIllIIIIlIlIlIIllIllIlIllIlIIIIIll;
      boolean var7 = var0.IIIIlIIIlIllllIlIIlIlIlllllIIlIllIIIlIlllIIllIIlIIIIlIIlIIIIIIlllIIlIlIllIIlIIIllllIl;
      Screen var8 = var0.ap().screen;
      Component var9 = var8 != null ? var8.getTitle() : null;
      String var10 = var9 != null ? var9.getString() : null;
      return new IIlIIllIlIlllllIIIllllllIlIlIlIIIIllIlIIIlIllIIIllIllIlllIlIIIlllIllIIlIIIIIIIllllIIl.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll(var3, var4, var5, var6, var7, var1 != 0 ? var10 : null, IllllIIIIIlllIIllIIIIIllIlIllllIIIIllIlIlIIllIIIlllllIIIIIIIIlIIlIlIIIIIlIllIIIlIlIlI.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.y());
   }

   private static final Object e(IIlIIllIlIlllllIIIllllllIlIlIlIIIIllIlIIIlIllIIIllIllIlllIlIIIlllIllIIlIIIIIIIllllIIl var0) {
      return var0.by();
   }

   private static final boolean f(IIlIIllIlIlllllIIIllllllIlIlIlIIIIllIlIIIlIllIIIllIllIlllIlIIIlllIllIIlIIIIIIIllllIIl var0) {
      int var1 = me.octo.client.llIIllIlIIIIllIIlIIIlIllIllIllIIIllllIIlIIlIlIllIIllIIlIlIIIllllllllIIIIllIIlIIlIlIll.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.c();

      try {
         if (var1 == 0) {
            return var0.lIIIIlIIIIlIIllIlIlIIlIlIlIIlIIlIllIIllllIlIllIllIIllIIIIllllllIlIlIlIIllIIlIIIlIlllI;
         }

         if (!var0.lIIIIlIIIIlIIllIlIlIIlIlIlIIlIIlIllIIllllIlIllIllIIllIIIIllllllIlIlIlIIllIIlIIIlIlllI) {
            return true;
         }
      } catch (NoWhenBranchMatchedException var2) {
         throw (RuntimeException)a(var2);
      }

      return false;
   }

   private static final Object g(IIlIIllIlIlllllIIIllllllIlIlIlIIIIllIlIIIlIllIIIllIllIlllIlIIIlllIllIIlIIIIIIIllllIIl var0) {
      return new IIlIIllIlIlllllIIIllllllIlIlIlIIIIllIlIIIlIllIIIllIllIlllIlIIIlllIllIIlIIIIIIIllllIIl.IIlllIlIIIlllllllIIlllllIIIlIIllIIlllIlllllIIlIllllIIlllIIllllIIlIlIllllIllIlllllIlll(
         IllllIIIIIlllIIllIIIIIllIlIllllIIIIllIlIlIIllIIIlllllIIIIIIIIlIIlIlIIIIIlIllIIIlIlIlI.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI
               .l()
            + IllllIIIIIlllIIllIIIIIllIlIllllIIIIllIlIlIIllIIIlllllIIIIIIIIlIIlIlIIIIIlIllIIIlIlIlI.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI
               .k(),
         IllllIIIIIlllIIllIIIIIllIlIllllIIIIllIlIlIIllIIIlllllIIIIIIIIlIIlIlIIIIIlIllIIIlIlIlI.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI
            .y(),
         var0.llIlllIlIlllllllIlllIIlllIlIIIllllIIlIlIIIIIIIIlIIIIIIIIlIIllIIIIIIIIlIllllIlllIlllIl
      );
   }

   private static final boolean h(IIlIIllIlIlllllIIIllllllIlIlIlIIIIllIlIIIlIllIIIllIllIlllIlIIIlllIllIIlIIIIIIIllllIIl var0) {
      int var1 = me.octo.client.llIIllIlIIIIllIIlIIIlIllIllIllIIIllllIIlIIlIlIllIIllIIlIlIIIllllllllIIIIllIIlIIlIlIll.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.d();

      try {
         if (var1 != 0) {
            return var0.lIIIIlIIIIlIIllIlIlIIlIlIlIIlIIlIllIIllllIlIllIllIIllIIIIllllllIlIlIlIIllIIlIIIlIlllI;
         }

         if (!var0.lIIIIlIIIIlIIllIlIlIIlIlIlIIlIIlIllIIllllIlIllIllIIllIIIIllllllIlIlIlIIllIIlIIIlIlllI) {
            return true;
         }
      } catch (NoWhenBranchMatchedException var2) {
         throw (RuntimeException)a(var2);
      }

      return false;
   }

   private static final Object i(IIlIIllIlIlllllIIIllllllIlIlIlIIIIllIlIIIlIllIIIllIllIlllIlIIIlllIllIIlIIIIIIIllllIIl var0) {
      return new IIlIIllIlIlllllIIIllllllIlIlIlIIIIllIlIIIlIllIIIllIllIlllIlIIIlllIllIIlIIIIIIIllllIIl.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI(
         var0.W() == IllllllIllIIIllIllIIlIIIllIllIlIlIlIllllllllIIlllIllllIllIlIIIIlIIlIIIlIIlIlIIlIIIIlI.IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll.IlllllIllIlIIlIllllIlIlIIlIIllIlIIlIIllIlllllllllIlIIlIIlIlIlIIIllIlIllllIIIlIIlllIIl ? IllllllIllIIIllIllIIlIIIllIllIlIlIlIllllllllIIlllIllllIllIlIIIIlIIlIIIlIIlIlIIlIIIIlI.IllIlllIlIIlIlIllIlllIlIlIIIIIIIllllllIIIIIllIIIlIlIllllIlllIllIllllIllllIlllllIllIIl.g().k() : IllllllIllIIIllIllIIlIIIllIllIlIlIlIllllllllIIlllIllllIllIlIIIIlIIlIIIlIIlIlIIlIIIIlI.IllIlllIlIIlIlIllIlllIlIlIIIIIIIllllllIIIIIllIIIlIlIllllIlllIllIllllIllllIlllllIllIIl.h().k(),
         IllllllIllIIIllIllIIlIIIllIllIlIlIlIllllllllIIlllIllllIllIlIIIIlIIlIIIlIIlIlIIlIIIIlI.a(var0, 0.0, 1, null),
         IllllIIIIIlllIIllIIIIIllIlIllllIIIIllIlIlIIllIIIlllllIIIIIIIIlIIlIlIIIIIlIllIIIlIlIlI.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.y(),
         var0.llIlllIlIlllllllIlllIIlllIlIIIllllIIlIlIIIIIIIIlIIIIIIIIlIIllIIIIIIIIlIllllIlllIlllIl
      );
   }

   private static final Object bE() {
      return IllllIIIIIlllIIllIIIIIllIlIllllIIIIllIlIlIIllIIIlllllIIIIIIIIlIIlIlIIIIIlIllIIIlIlIlI.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI
         .y();
   }

   @SuppressWarnings("unchecked")
   private static final <T extends Throwable> void a(
      IIlIIllIlIlllllIIIllllllIlIlIlIIIIllIlIIIlIllIIIllIllIlllIlIIIlllIllIIlIIIIIIIllllIIl param0,
      IllllllIllIIIllIllIIlIIIllIllIlIlIlIllllllllIIlllIllllIllIlIIIIlIIlIIIlIIlIlIIlIIIIlI.IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll param1
   ) throws T {
      int var2 = llIIllIlIIIIllIIlIIIlIllIllIllIIIllllIIlIIlIlIllIIllIIlIlIIIllllllllIIIIllIIlIIlIlIll.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.d();
      try {
         Thread.sleep((long)IIlllllIlIlllIllllIlllIllIllIIllIIIIlllIIlIlllIlIlIlIlIIllllIllIIIlIlIIIIlIIIlllIIllI.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.f());
         if (var2 != 0) {
            param0.llIlllIlIlllllllIlllIIlllIlIIIllllIIlIlIIIIIIIIlIIIIIIIIlIIllIIIIIIIIlIllllIlllIlllIl = false;
            return;
         }
         if (!param0.G()) {
            return;
         }
         if (param0.W() != param1) {
            param0.lIIlIIIIIIIIIIlIlllIlIlIIlllIlIllIIIIIlllIlIlIlllIIIlIlllllllllllllllllllIIIllIIIlIIl = null;
            param0.llIlllIlIlllllllIlllIIlllIlIIIllllIIlIlIIIIIIIIlIIIIIIIIlIIllIIIIIIIIlIllllIlllIlllIl = false;
            return;
         }

         param0.lIIIIlIIIIlIIllIlIlIIlIlIlIIlIIlIllIIllllIlIllIllIIllIIIIllllllIlIlIlIIllIIlIIIlIlllI = true;
         param0.aO();
         Thread.sleep((long)IIlllllIlIlllIllllIlllIllIllIIllIIIIlllIIlIlllIlIlIlIlIIllllIllIIIlIlIIIIlIIIlllIIllI.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.g());
         if (param0.G() && param0.W() == param1) {
            param0.llIlllIlIlllllllIlllIIlllIlIIIllllIIlIlIIIIIIIIlIIIIIIIIlIIllIIIIIIIIlIllllIlllIlllIl = true;
         }
      } catch (InterruptedException var3) {
         // The original Runnable propagates the same checked exception from either sleep.
         throw (T)var3;
      }
   }

   private static final Unit j(IIlIIllIlIlllllIIIllllllIlIlIlIIIIllIlIIIlIllIIIllIllIlllIlIIIlllIllIIlIIIIIIIllllIIl var0) {
      var0.bp();
      return Unit.INSTANCE;
   }

   private static final Unit b(
      IIlIIllIlIlllllIIIllllllIlIlIlIIIIllIlIIIlIllIIIllIllIlllIlIIIlllIllIIlIIIIIIIllllIIl var0,
      IllllllIllIIIllIllIIlIIIllIllIlIlIlIllllllllIIlllIllllIllIlIIIIlIIlIIIlIIlIlIIlIIIIlI.IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll var1
   ) {
      var0.b(var1);
      return Unit.INSTANCE;
   }

   private static final Unit k(IIlIIllIlIlllllIIIllllllIlIlIlIIIIllIlIIIlIllIIIllIllIlllIlIIIlllIllIIlIIIIIIIllllIIl var0) {
      var0.bx();
      return Unit.INSTANCE;
   }

   private static final boolean l(IIlIIllIlIlllllIIIllllllIlIlIlIIIIllIlIIIlIllIIIllIllIlllIlIIIlllIllIIlIIIIIIIllllIIl param0) {
        boolean bl;
        block8: {
            block7: {
                int n;
                block6: {
                    n = llIIllIlIIIIllIIlIIIlIllIllIllIIIllllIIlIIlIlIllIIllIIlIlIIIllllllllIIIIllIIlIIlIlIll.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.d();
                    try {
                        try {
                            bl = param0.af();
                            if (n != 0) break block6;
                            if (!bl) break block7;
                        }
                        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                            throw IIlIIllIlIlllllIIIllllllIlIlIlIIIIllIlIIIlIllIIIllIllIlllIlIIIlllIllIIlIIIIIIIllllIIl.a(noWhenBranchMatchedException);
                        }
                        bl = lllIIIIIIlllllIIIllIIllIIllIlIIIlIllIlllIIlIllIIlIlIlllIIIIIIIlIlIlIIlIlIlIllllIIIIIl.IlIIlllIllIIlIlllIlIIlIIlIIIlllIIIllIlIllllllIlllIIIIIIlIlIIIIllIIlllIIlIlIIIIlllllII.b();
                    }
                    catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                        throw IIlIIllIlIlllllIIIllllllIlIlIlIIIIllIlIIIlIllIIIllIllIlllIlIIIlllIllIIlIIIIIIIllllIIl.a(noWhenBranchMatchedException);
                    }
                }
                try {
                    if (n != 0) break block8;
                    if (!bl) break block7;
                }
                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                    throw IIlIIllIlIlllllIIIllllllIlIlIlIIIIllIlIIIlIllIIIllIllIlllIlIIIlllIllIIlIIIIIIIllllIIl.a(noWhenBranchMatchedException);
                }
                bl = true;
                break block8;
            }
            bl = false;
        }
        return bl;
   }

   private static final boolean bF() {
      return IlllIIIIlIIlIlIlIIlIIlllIlIIIllllIlIlllIIlIIllIIllIlIIlIllIlllIIIlIIIIlllIIlllIIllIlI.IlIIlllIllIIlIlllIlIIlIIlIIIlllIIIllIlIllllllIlllIIIIIIlIlIIIIllIIlllIIlIlIIIIlllllII
         .e();
   }

   private static final boolean bG() {
      return IlllIIIIlIlllIlllllIlIlIIllIlllIlIIllllllIlllllIllIllllIllIIIllIIlIlIlllIIlIllIIlIlll.IlIIlllIllIIlIlllIlIIlIIlIIIlllIIIllIlIllllllIlllIIIIIIlIlIIIIllIIlllIIlIlIIIIlllllII
         .a();
   }

   private static final boolean bH() {
      return IIlIIIIllllllIIlIIIIIIlIllIlllIllIllIlIIllIIlIllIlIIIlIIlIllllllllIIllIllIllIIllIlllI.IlIIlllIllIIlIlllIlIIlIIlIIIlllIIIllIlIllllllIlllIIIIIIlIlIIIIllIIlllIIlIlIIIIlllllII
         .a();
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { String[] var5 = null; // PX-FIX hoist
         int var4 = 0; // PX-FIX hoist
         int var10004 = 0; // PX-FIX hoist
        
      char[] var26 = null; // PX-FIX
   pxClinit: {
       var5 = new String[78];
      int var3 = 0;
      String var2 = "\u000e¶y¥ \u0081Ü\u0014\u001f±Ã;²êA(\u0016¬qóó\u000b\u0090T<óÁ_\u0080B·ï\u0084\u0013JmuÔ¥ùãâåâ\u00061avaã.ÿÄ\u0010>úÄ\u0093\u00120\u0082ãÃéÅGì¸\\H\u001dî\u008d\u0006«Ðb5[|V\u001c\u000ed\u008bE\u001f¬8\u001c\u00891\u00adÎo3S\u0088\u0006Å\u0003\u0083¦å\u000f0\u000eËmèÛ\u009c,`\u0087¬ôt¡ø\u0005kI·\u000e`\u000b\u0093äB\u0082Ê\u00ad\u0097?\u009a»S\u0006\u000eJ\u008e#c\f9,´ûê\u0013¾p\u0012MâÌôr/ègC9ª%éP\u0002¦²ºÛ\u008f¤n\u000b⃀N·uã\u0089_Ðã×zO\u008f{K\u009cÂ3\r\u009d\u0081\nS´\u0010t\r¯]@¼§_äñÍ\u0085¦Ü\u0015+åªBnÓ\u009f£L¿XbêUÀ+CT>\u0082\nOò]\t\u009dãwØ\u001e6ÿ\u0015\u0003\u0006\u0006)3\u001fß×-+\u007f\f^\u007f¢\u0086Wº©½\u001cÂ·±\u000fC\b\\w\u0082yj¨v« \u001f¯½<\u0010Wá$a6ßU\u009bY\u009d\u0092\u0087\u0084!J×\u0019ûê¤G\u0084ÿ¿è- 6À!Rí$¹_¾vc)W·¼\u0018\u0086i\u000b7qñ\u0001)ú\u0018ÌÇ~²\u00068ÄÜ\u0011\u0004\u00907þ.\u0005ñj0~\u008f\u0016uÒ\u0093í¶Z\u009c\u0082ýTd\u0003\"Òü²E¼\u0016uà¹\r@Þî\u0006~\u0082fÊzb4F\u0019\rÑë\u008fj^\u0085Ûª*îZ±\u008a\fÌ$¤\u00adZ¢\u0019\u0014|\u001fC\u0087\u0006&ÉêP^`\bOß5/\u0019\u008f\f&\u000e>@Ncliç\u0081ÅÍì\u0091\u0016\t\u0007\u008cþ\u007f¼v²\u0016\u000e\u0096Õô&.\u008e\u001dd;\u0019í,fV\u0004ÙùÏ-\u000f'çÐ\u008a\u0013ÆX_0UhÀ¶F\u001f@o\u0002±Ï\u009cÐ\r¥þ`_\u0004m©\u001c6\u0089ÖoÆ\rö\t®ç\u0083´¶\u0013Âî÷ÀÄÜ\u0019Ç|\u001c|æp½Cbµg\u008cÐ@£Q\u008a\\`?ÚÂ\u0087ùæëbÔ\u000bd·p*è(g9¼Wª\t\u0005t\rÂÕÂ@cÐ@\u001dÓ$9¢S¸dx\u0091öÈr\u009fÒ\u0097\u009c0ÆÓ\u0011¦\u0095P\u0098\t0s¡h\u008c¾a\b¶Ñ\fstEÒÅks³¸&\u007fÿHòìÃÉ_»\u008e¨\u0085C8÷ÿ6\u0004ä® \u008f\u000bZ+²\u008fqV¦yDx©\fi\u0004¤ñ1uH±ýC\u008b\u0081\u0005â¦\u0086óF\u0006½ýøÕ\u00adÒ\u0007u\u0094@ñ\u0091\u001bê1oÑ\u0093\u0086\u0005õÛfNôs\u0098ÇVïbÊ\u0005Þw\u009fzwÑ×XÿUáçD3è=\u0016NÈ\u009ckUh\u008bQ$\u0019\u000e QM@ûµ8\u001e¥E2\u0019\u0011+¨.ð\u009aþé¯©Ø~·\u0000\u0081¯\u008aú·\u0091}4\u00852¥*;M\u0001p¥îÂ\\\u00156Ïáv¯ÐýÂ7éyñ~\u0090ª¯¶¦T\u008bî\u0019Ç\u0086#ÊtN¡ÞîæN\u0018.I\fG\u008539ÿ\u0088\u009aA\r\r\u0019ð\u0088Å\u000b¨v:Ù\u009d\u0006 \u0004ãÊµ7²=ß)I¹ÓàÑ \u0011 \fm\u0082Ç@JW5>\u0011\u0085\u001fn3=´\u000f5]\u009b\u0090$fF\u000bs¦»*o\tÔ\u0015\u008a¥Òå2êÆ\u0019Å¨s.Ë¦\u001f\u001dv§Ã\u000fon¾\u0011;s\u001e\u0003±;/ÔÖ2D\u001föN±ßGh\u009d:\u0015Ñ=@8dÃ<ëe\u001dïÓ\u0015cAk\u009a4©§Êá\\Ð\u0087\u0017\u00960z¥ý\u0092\u0007kT=ì\u0080Ó\u000eÇU$~;¥Hcè\u0097¡S[B%8\u008btA2'n½àB\u0092+S\u001e²ºO4ò°9\u0001´\u0014^f\rÜ\u0007À\nEó[á\u0000\f\u0015\u001e\r{Ò`oÔÉ\u001e\nãL¶\u0004Áõ\u0006\u0017s\u0084³\u0019¹¿ìí\u008dª\u009eB\tu²j±\u0007ÿ\u008eû\nöÁjhz¶\u009d\u000f\u0015Ð\u0092\u0004Ð}Ô%òø\rÞ¥$\u0086@öÜ\u0091\u008e\u008fiÇ#\u001cnÀ®8ã\u0083ÌæTÖóåÏ` 5r¶\u0081P\u0007×u\u008f\u0091|P¿è\u0082¿\u008b!% å¡Î0î\"\u001cs\u0017·üuó\u0000\u0005[\u0099\u001fQï\t\u001c\u000f\u0093æñ\u008dVçJ\u000bÌìigM ò¦\u000f¥à\u000b\u0019ãÚ\u0096|u\u0007\u001dpô/\u0014¿étê\u0014zRZ9\u0010C\u0003\u0084S9\u0014\"\" ½@\rg/=ëZÁ¬PP\u0001<\n\u0013Ê\u007f5\u0010Y:AÀN¹&·\u0084G3<\u000eüë\u009c1\u0006¶kh±j\u0016?ý\u001b\tS[dí\u001bn:r'gt«\u0082Î\u009fM©\u0015\ré\u0083æjÌZ¶\\\"°?\u001cy\u000e\u001eWJ\u0091ý9û\u001fít^¦@ï\f!Pá×\u008fª\\à\u00868\u0002ü\bF\u0098\u0097\"\u001f\tß\u001d\u000b\u007f\u0081ø\"\u000eg\u0094_\u0002¼a\u000e¥\nH\u009dïÞ\u0087ï¬\u008b&w\u001f*\n9):VJ«þÀè\u0089\f\u0099\u0087ö-mõ\u0000\u000b\rEsS\r\u000b»Úh7Ì{\u0097=ÜÎ\u0098³\rwÜU\u0084ÆQE$úª6V¬*\u0013\u0006¹Ú'LË\u009e£îç\u0019\u001biªCQ³£ëÈ\u0089&Û9\u0094I¡Q\rß½\u0095:j\u0098Ò\u008c%ñ2e\bõW\u0085=ã\u008en\u0006\u001b_ñ0$\u0016\u0093íeg\u0091\u007fö\b\u0094Èü\u001dD*\u0000õ^\u0017\u008ao\u0015\u0097\u000e\u0015i+FÀÍr\u0015w_ºÃÜC\u000e¾¿^\u008c\u007f\u009a«kçú\u001fwhÕ\u0010\u0099À0Ô\u008cØQþ¹J\u008a3\u00056a\u0099\u0018\u0088HÊ\u0013Iu\u0006¹:\nð\u0085ùúö1ÚýÒ\u001fæ\u009aùE";
       var4 = "\u000e¶y¥ \u0081Ü\u0014\u001f±Ã;²êA(\u0016¬qóó\u000b\u0090T<óÁ_\u0080B·ï\u0084\u0013JmuÔ¥ùãâåâ\u00061avaã.ÿÄ\u0010>úÄ\u0093\u00120\u0082ãÃéÅGì¸\\H\u001dî\u008d\u0006«Ðb5[|V\u001c\u000ed\u008bE\u001f¬8\u001c\u00891\u00adÎo3S\u0088\u0006Å\u0003\u0083¦å\u000f0\u000eËmèÛ\u009c,`\u0087¬ôt¡ø\u0005kI·\u000e`\u000b\u0093äB\u0082Ê\u00ad\u0097?\u009a»S\u0006\u000eJ\u008e#c\f9,´ûê\u0013¾p\u0012MâÌôr/ègC9ª%éP\u0002¦²ºÛ\u008f¤n\u000b⃀N·uã\u0089_Ðã×zO\u008f{K\u009cÂ3\r\u009d\u0081\nS´\u0010t\r¯]@¼§_äñÍ\u0085¦Ü\u0015+åªBnÓ\u009f£L¿XbêUÀ+CT>\u0082\nOò]\t\u009dãwØ\u001e6ÿ\u0015\u0003\u0006\u0006)3\u001fß×-+\u007f\f^\u007f¢\u0086Wº©½\u001cÂ·±\u000fC\b\\w\u0082yj¨v« \u001f¯½<\u0010Wá$a6ßU\u009bY\u009d\u0092\u0087\u0084!J×\u0019ûê¤G\u0084ÿ¿è- 6À!Rí$¹_¾vc)W·¼\u0018\u0086i\u000b7qñ\u0001)ú\u0018ÌÇ~²\u00068ÄÜ\u0011\u0004\u00907þ.\u0005ñj0~\u008f\u0016uÒ\u0093í¶Z\u009c\u0082ýTd\u0003\"Òü²E¼\u0016uà¹\r@Þî\u0006~\u0082fÊzb4F\u0019\rÑë\u008fj^\u0085Ûª*îZ±\u008a\fÌ$¤\u00adZ¢\u0019\u0014|\u001fC\u0087\u0006&ÉêP^`\bOß5/\u0019\u008f\f&\u000e>@Ncliç\u0081ÅÍì\u0091\u0016\t\u0007\u008cþ\u007f¼v²\u0016\u000e\u0096Õô&.\u008e\u001dd;\u0019í,fV\u0004ÙùÏ-\u000f'çÐ\u008a\u0013ÆX_0UhÀ¶F\u001f@o\u0002±Ï\u009cÐ\r¥þ`_\u0004m©\u001c6\u0089ÖoÆ\rö\t®ç\u0083´¶\u0013Âî÷ÀÄÜ\u0019Ç|\u001c|æp½Cbµg\u008cÐ@£Q\u008a\\`?ÚÂ\u0087ùæëbÔ\u000bd·p*è(g9¼Wª\t\u0005t\rÂÕÂ@cÐ@\u001dÓ$9¢S¸dx\u0091öÈr\u009fÒ\u0097\u009c0ÆÓ\u0011¦\u0095P\u0098\t0s¡h\u008c¾a\b¶Ñ\fstEÒÅks³¸&\u007fÿHòìÃÉ_»\u008e¨\u0085C8÷ÿ6\u0004ä® \u008f\u000bZ+²\u008fqV¦yDx©\fi\u0004¤ñ1uH±ýC\u008b\u0081\u0005â¦\u0086óF\u0006½ýøÕ\u00adÒ\u0007u\u0094@ñ\u0091\u001bê1oÑ\u0093\u0086\u0005õÛfNôs\u0098ÇVïbÊ\u0005Þw\u009fzwÑ×XÿUáçD3è=\u0016NÈ\u009ckUh\u008bQ$\u0019\u000e QM@ûµ8\u001e¥E2\u0019\u0011+¨.ð\u009aþé¯©Ø~·\u0000\u0081¯\u008aú·\u0091}4\u00852¥*;M\u0001p¥îÂ\\\u00156Ïáv¯ÐýÂ7éyñ~\u0090ª¯¶¦T\u008bî\u0019Ç\u0086#ÊtN¡ÞîæN\u0018.I\fG\u008539ÿ\u0088\u009aA\r\r\u0019ð\u0088Å\u000b¨v:Ù\u009d\u0006 \u0004ãÊµ7²=ß)I¹ÓàÑ \u0011 \fm\u0082Ç@JW5>\u0011\u0085\u001fn3=´\u000f5]\u009b\u0090$fF\u000bs¦»*o\tÔ\u0015\u008a¥Òå2êÆ\u0019Å¨s.Ë¦\u001f\u001dv§Ã\u000fon¾\u0011;s\u001e\u0003±;/ÔÖ2D\u001föN±ßGh\u009d:\u0015Ñ=@8dÃ<ëe\u001dïÓ\u0015cAk\u009a4©§Êá\\Ð\u0087\u0017\u00960z¥ý\u0092\u0007kT=ì\u0080Ó\u000eÇU$~;¥Hcè\u0097¡S[B%8\u008btA2'n½àB\u0092+S\u001e²ºO4ò°9\u0001´\u0014^f\rÜ\u0007À\nEó[á\u0000\f\u0015\u001e\r{Ò`oÔÉ\u001e\nãL¶\u0004Áõ\u0006\u0017s\u0084³\u0019¹¿ìí\u008dª\u009eB\tu²j±\u0007ÿ\u008eû\nöÁjhz¶\u009d\u000f\u0015Ð\u0092\u0004Ð}Ô%òø\rÞ¥$\u0086@öÜ\u0091\u008e\u008fiÇ#\u001cnÀ®8ã\u0083ÌæTÖóåÏ` 5r¶\u0081P\u0007×u\u008f\u0091|P¿è\u0082¿\u008b!% å¡Î0î\"\u001cs\u0017·üuó\u0000\u0005[\u0099\u001fQï\t\u001c\u000f\u0093æñ\u008dVçJ\u000bÌìigM ò¦\u000f¥à\u000b\u0019ãÚ\u0096|u\u0007\u001dpô/\u0014¿étê\u0014zRZ9\u0010C\u0003\u0084S9\u0014\"\" ½@\rg/=ëZÁ¬PP\u0001<\n\u0013Ê\u007f5\u0010Y:AÀN¹&·\u0084G3<\u000eüë\u009c1\u0006¶kh±j\u0016?ý\u001b\tS[dí\u001bn:r'gt«\u0082Î\u009fM©\u0015\ré\u0083æjÌZ¶\\\"°?\u001cy\u000e\u001eWJ\u0091ý9û\u001fít^¦@ï\f!Pá×\u008fª\\à\u00868\u0002ü\bF\u0098\u0097\"\u001f\tß\u001d\u000b\u007f\u0081ø\"\u000eg\u0094_\u0002¼a\u000e¥\nH\u009dïÞ\u0087ï¬\u008b&w\u001f*\n9):VJ«þÀè\u0089\f\u0099\u0087ö-mõ\u0000\u000b\rEsS\r\u000b»Úh7Ì{\u0097=ÜÎ\u0098³\rwÜU\u0084ÆQE$úª6V¬*\u0013\u0006¹Ú'LË\u009e£îç\u0019\u001biªCQ³£ëÈ\u0089&Û9\u0094I¡Q\rß½\u0095:j\u0098Ò\u008c%ñ2e\bõW\u0085=ã\u008en\u0006\u001b_ñ0$\u0016\u0093íeg\u0091\u007fö\b\u0094Èü\u001dD*\u0000õ^\u0017\u008ao\u0015\u0097\u000e\u0015i+FÀÍr\u0015w_ºÃÜC\u000e¾¿^\u008c\u007f\u009a«kçú\u001fwhÕ\u0010\u0099À0Ô\u008cØQþ¹J\u008a3\u00056a\u0099\u0018\u0088HÊ\u0013Iu\u0006¹:\nð\u0085ùúö1ÚýÒ\u001fæ\u009aùE"
         .length();
      char var1 = 21;
      int var9 = -1;

      label52:
      while (true) {
         byte var10000 = 116;
         String var10001 = var2.substring(++var9, var9 + var1);
         short var10002 = -1;

         while (true) {
            label47: {
               char[] var46 = var10001.toCharArray();
                var10004 = var46.length;
               int var6 = 0;
               byte var49 = var10000;
               var26 = var46;
               int var20 = var10004;
               byte var70;
               char[] var74;
               int var10006;
               if (var10004 <= 1) {
                  var74 = var46;
                  var70 = var10000;
                  var10006 = var6;
               } else {
                  var49 = var10000;
                  var20 = var10004;
                  if (var10004 <= var6) {
                     break label47;
                  }

                  var74 = var46;
                  var70 = var10000;
                  var10006 = var6;
               }

               while (true) {
                  var74[var10006] = (char)(var74[var10006] ^ var70 ^ switch (var6 % 7) {
                     case 0 -> 14;
                     case 1 -> 97;
                     case 2 -> 77;
                     case 3 -> 39;
                     case 4 -> 120;
                     case 5 -> 80;
                     default -> 12;
                  });
                  var6++;
                  if (var49 == 0) {
                     var10006 = var49;
                     var74 = var26;
                     var70 = var49;
                  } else {
                     if (var20 <= var6) {
                        break;
                     }

                     var74 = var26;
                     var70 = var49;
                     var10006 = var6;
                  }
               }
            }

            String var51 = new String(var26).intern();
            switch (var10002) {
               case 0:
                  var5[var3++] = var51;
                  if ((var9 += var1) >= var4) {
                     j = var5;
                     k = new String[78];
                     IIIllIIlIIlllllIlIlIIIIllIIIIlIlIlllIlIlIlIlIIlIIIlIIllIllIIIIIllllllIlIlIIIIIIIlllll = new IIlIIllIlIlllllIIIllllllIlIlIlIIIIllIlIIIlIllIIIllIllIlllIlIIIlllIllIIlIIIIIIIllllIIl.IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll((kotlin.jvm.internal.DefaultConstructorMarker)null);
                     IIllIIIIIIlllIIlIIlIIllIlllIlIllIlIllIlIIIlIllIIIlIIllllIIIlllIIIIlIlIlIllIIIllIllIll = new IIlIIllIlIlllllIIIllllllIlIlIlIIIIllIlIIIlIllIIIllIllIlllIlIIIlllIllIIlIIIIIIIllllIIl();
                     IlllllIlIIIIIIlIIIllIIIIIIIIIIIllIllllllIIlIIllIIIIIIlllllIIIIIlIlllIIIlIllIlllIllllI = CollectionsKt.listOf(
                        "Lava Springs", "Upper Mines", "Royal Mines", "Cliffside Veins", "Rampart's Quarry",
                        "Goblin Slayer", "Glacite Walker Slayer"
                     );
                     lIIIIIllllIlIllIllIIIlIlIlIlllIIlIIIIIIIIlIlIllIlIIlIIIIlIIIIlIIIIIIIllIlIIIIIlllIIIl = CollectionsKt.listOf("Titanium Miner", "Mithril Miner");
                     lIllllIIIlIllIIIllllIIIlIIIlllIIlllIIllllIIlllIlllIIlIIIllIlllIllIlllIlIIIIIlIIIIIIll = CollectionsKt.listOf("Goblin Slayer", "Glacite Walker Slayer");
                     llIIIIlIlIllIllIllIIIlIllIIlIIlIIllIlIlIIIllIllIlIIllIllIIlIIIIllIIIIllIIIIIIIIlIllII = CollectionsKt.listOf("Lava Springs", "Upper Mines", "Royal Mines", "Cliffside Veins", "Rampart's Quarry");
                     IlIIlIlIIllIllllllIlIIlIIIIIllIIIIIIlIIIIllIIIIlIIlIIIIIlIlllIlIlIlIllIIIIlIIIllIIIIl = SetsKt.setOf(IllllllIllIIIllIllIIlIIIllIllIlIlIlIllllllllIIlllIllllIllIlIIIIlIIlIIIlIIlIlIIlIIIIlI.IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll.lllllIllllIlIIIIIIlllIIllllllIlIlIIlIIllIIlllllIIlIIIIIIlllllIIllllllllIIIlllIlllllll, IllllllIllIIIllIllIIlIIIllIllIlIlIlIllllllllIIlllIllllIllIlIIIIlIIlIIIlIIlIlIIlIIIIlI.IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll.IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll, IllllllIllIIIllIllIIlIIIllIllIlIlIlIllllllllIIlllIllllIllIlIIIIlIIlIIIlIIlIlIIlIIIIlI.IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll.IlllllIllIlIIlIllllIlIlIIlIIllIlIIlIIllIlllllllllIlIIlIIlIlIlIIIllIlIllllIIIlIIlllIIl, IllllllIllIIIllIllIIlIIIllIllIlIlIlIllllllllIIlllIllllIllIlIIIIlIIlIIIlIIlIlIIlIIIIlI.IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll.IlllIIllIlIllIIllIIIIlIlIllIlIIlllIIIIlIIIIIIIIIIlIlIIlllIllIlIlIlIllIIllIIlIIlIllllI);
                     IlIIlIIllIIlllIllllllIlIllIIlllIIlIlIIlllIlIllIIIllIlIIllllIlIIIlIlIlllIllIllIlllllII = SetsKt.setOf(
                        IllllllIllIIIllIllIIlIIIllIllIlIlIlIllllllllIIlllIllllIllIlIIIIlIIlIIIlIIlIlIIlIIIIlI.IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII, IllllllIllIIIllIllIIlIIIllIllIlIlIlIllllllllIIlllIllllIllIlIIIIlIIlIIIlIIlIlIIlIIIIlI.IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll.lIIlllIlIIlIIIllIllllllIIIIIIllIIllIIIIIllIllIllllllIIlIIlIIIlllIIIIIlIIllIlIIIIIIIlI, IllllllIllIIIllIllIIlIIIllIllIlIlIlIllllllllIIlllIllllIllIlIIIIlIIlIIIlIIlIlIIlIIIIlI.IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll.lIlllllIIIIlllllIlIIIIIIIllllIlIllIllIIlIIIIIIIIIlIlIIIlIIlIlIIIlIlllIllIIllIllIllllI,
                        IllllllIllIIIllIllIIlIIIllIllIlIlIlIllllllllIIlllIllllIllIlIIIIlIIlIIIlIIlIlIIlIIIIlI.IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll.lllllIllllIlIIIIIIlllIIllllllIlIlIIlIIllIIlllllIIlIIIIIIlllllIIllllllllIIIlllIlllllll, IllllllIllIIIllIllIIlIIIllIllIlIlIlIllllllllIIlllIllllIllIlIIIIlIIlIIIlIIlIlIIlIIIIlI.IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll.IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll, IllllllIllIIIllIllIIlIIIllIllIlIlIlIllllllllIIlllIllllIllIlIIIIlIIlIIIlIIlIlIIlIIIIlI.IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll.IlllllIllIlIIlIllllIlIlIIlIIllIlIIlIIllIlllllllllIlIIlIIlIlIlIIIllIlIllllIIIlIIlllIIl, IllllllIllIIIllIllIIlIIIllIllIlIlIlIllllllllIIlllIllllIllIlIIIIlIIlIIIlIIlIlIIlIIIIlI.IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll.IlllIIllIlIllIIllIIIIlIlIllIlIIlllIIIIlIIIIIIIIIIlIlIIlllIllIlIlIlIllIIllIIlIIlIllllI
                     );
                     break pxClinit;
                  }

                  var1 = var2.charAt(var9);
                  break;
               default:
                  var5[var3++] = var51;
                  if ((var9 += var1) < var4) {
                     var1 = var2.charAt(var9);
                     continue label52;
                  }

                  var2 = "\u0018\u00135g'¿\u008e£Dí\u0001Û\nk\u0010ÂEÛ÷\u0019ðXv1]Ü¯ûHî*\u0087\u0083\u0083Ö^/U_\r\u0082\u008eO\u000béë,i\u0092\b\u0001´¶Çñ";
                  var4 = "\u0018\u00135g'¿\u008e£Dí\u0001Û\nk\u0010ÂEÛ÷\u0019ðXv1]Ü¯ûHî*\u0087\u0083\u0083Ö^/U_\r\u0082\u008eO\u000béë,i\u0092\b\u0001´¶Çñ"
                     .length();
                  var1 = '+';
                  var9 = -1;
            }

            var10000 = 31;
            var10001 = var2.substring(++var9, var9 + var1);
            var10002 = 0;
         }
      }
   }
}

   private static NoWhenBranchMatchedException a(NoWhenBranchMatchedException var0) {
      return var0;
   }

   private static String e(int var0, int var1) { int var5 = 0; // PX-FIX hoist
         short var4 = (short)0; // PX-FIX hoist
        
      int var2 = (var0 ^ -24321) & 65535;
      if (k[var2] == null) {
         char[] var3 = j[var2].toCharArray();

          var4 = switch (var3[0] & 0xFF) {
            case 0 -> 155;
            case 1 -> 216;
            case 2 -> 213;
            case 3 -> 81;
            case 4 -> 118;
            case 5 -> 101;
            case 6 -> 2;
            case 7 -> 68;
            case 8 -> 222;
            case 9 -> 179;
            case 10 -> 8;
            case 11 -> 55;
            case 12 -> 5;
            case 13 -> 20;
            case 14 -> 185;
            case 15 -> 201;
            case 16 -> 130;
            case 17 -> 61;
            case 18 -> 138;
            case 19 -> 203;
            case 20 -> 238;
            case 21 -> 11;
            case 22 -> 129;
            case 23 -> 169;
            case 24 -> 153;
            case 25 -> 59;
            case 26 -> 235;
            case 27 -> 82;
            case 28 -> 207;
            case 29 -> 46;
            case 30 -> 36;
            case 31 -> 65;
            case 32 -> 39;
            case 33 -> 83;
            case 34 -> 9;
            case 35 -> 199;
            case 36 -> 136;
            case 37 -> 143;
            case 38 -> 242;
            case 39 -> 35;
            case 40 -> 6;
            case 41 -> 14;
            case 42 -> 105;
            case 43 -> 196;
            case 44 -> 219;
            case 45 -> 90;
            case 46 -> 92;
            case 47 -> 146;
            case 48 -> 132;
            case 49 -> 64;
            case 50 -> 183;
            case 51 -> 58;
            case 52 -> 171;
            case 53 -> 112;
            case 54 -> 98;
            case 55 -> 113;
            case 56 -> 117;
            case 57 -> 141;
            case 58 -> 23;
            case 59 -> 67;
            case 60 -> 79;
            case 61 -> 198;
            case 62 -> 246;
            case 63 -> 38;
            case 64 -> 25;
            case 65 -> 149;
            case 66 -> 225;
            case 67 -> 190;
            case 68 -> 76;
            case 69 -> 160;
            case 70 -> 72;
            case 71 -> 40;
            case 72 -> 204;
            case 73 -> 247;
            case 74 -> 245;
            case 75 -> 212;
            case 76 -> 231;
            case 77 -> 144;
            case 78 -> 147;
            case 79 -> 119;
            case 80 -> 42;
            case 81 -> 151;
            case 82 -> 221;
            case 83 -> 152;
            case 84 -> 0;
            case 85 -> 50;
            case 86 -> 54;
            case 87 -> 45;
            case 88 -> 109;
            case 89 -> 223;
            case 90 -> 104;
            case 91 -> 66;
            case 92 -> 100;
            case 93 -> 139;
            case 94 -> 189;
            case 95 -> 124;
            case 96 -> 167;
            case 97 -> 211;
            case 98 -> 123;
            case 99 -> 220;
            case 100 -> 159;
            case 101 -> 186;
            case 102 -> 57;
            case 103 -> 10;
            case 104 -> 77;
            case 105 -> 177;
            case 106 -> 250;
            case 107 -> 205;
            case 108 -> 103;
            case 109 -> 15;
            case 110 -> 93;
            case 111 -> 244;
            case 112 -> 200;
            case 113 -> 122;
            case 114 -> 218;
            case 115 -> 70;
            case 116 -> 176;
            case 117 -> 74;
            case 118 -> 21;
            case 119 -> 84;
            case 120 -> 206;
            case 121 -> 180;
            case 122 -> 172;
            case 123 -> 91;
            case 124 -> 145;
            case 125 -> 78;
            case 126 -> 197;
            case 127 -> 7;
            case 128 -> 217;
            case 129 -> 115;
            case 130 -> 202;
            case 131 -> 53;
            case 132 -> 214;
            case 133 -> 31;
            case 134 -> 1;
            case 135 -> 251;
            case 136 -> 161;
            case 137 -> 4;
            case 138 -> 87;
            case 139 -> 26;
            case 140 -> 88;
            case 141 -> 71;
            case 142 -> 226;
            case 143 -> 47;
            case 144 -> 30;
            case 145 -> 121;
            case 146 -> 140;
            case 147 -> 17;
            case 148 -> 150;
            case 149 -> 233;
            case 150 -> 52;
            case 151 -> 234;
            case 152 -> 24;
            case 153 -> 128;
            case 154 -> 175;
            case 155 -> 12;
            case 156 -> 195;
            case 157 -> 166;
            case 158 -> 32;
            case 159 -> 137;
            case 160 -> 170;
            case 161 -> 86;
            case 162 -> 158;
            case 163 -> 135;
            case 164 -> 239;
            case 165 -> 165;
            case 166 -> 182;
            case 167 -> 192;
            case 168 -> 174;
            case 169 -> 3;
            case 170 -> 229;
            case 171 -> 163;
            case 172 -> 114;
            case 173 -> 230;
            case 174 -> 80;
            case 175 -> 43;
            case 176 -> 62;
            case 177 -> 127;
            case 178 -> 33;
            case 179 -> 254;
            case 180 -> 210;
            case 181 -> 89;
            case 182 -> 193;
            case 183 -> 168;
            case 184 -> 178;
            case 185 -> 187;
            case 186 -> 95;
            case 187 -> 28;
            case 188 -> 96;
            case 189 -> 29;
            case 190 -> 73;
            case 191 -> 154;
            case 192 -> 228;
            case 193 -> 75;
            case 194 -> 97;
            case 195 -> 253;
            case 196 -> 63;
            case 197 -> 99;
            case 198 -> 248;
            case 199 -> 237;
            case 200 -> 19;
            case 201 -> 110;
            case 202 -> 18;
            case 203 -> 209;
            case 204 -> 232;
            case 205 -> 131;
            case 206 -> 120;
            case 207 -> 181;
            case 208 -> 142;
            case 209 -> 134;
            case 210 -> 34;
            case 211 -> 208;
            case 212 -> 241;
            case 213 -> 13;
            case 214 -> 56;
            case 215 -> 173;
            case 216 -> 236;
            case 217 -> 252;
            case 218 -> 148;
            case 219 -> 240;
            case 220 -> 48;
            case 221 -> 22;
            case 222 -> 44;
            case 223 -> 194;
            case 224 -> 243;
            case 225 -> 51;
            case 226 -> 162;
            case 227 -> 106;
            case 228 -> 85;
            case 229 -> 191;
            case 230 -> 126;
            case 231 -> 224;
            case 232 -> 133;
            case 233 -> 69;
            case 234 -> 116;
            case 235 -> 156;
            case 236 -> 107;
            case 237 -> 94;
            case 238 -> 255;
            case 239 -> 215;
            case 240 -> 184;
            case 241 -> 102;
            case 242 -> 157;
            case 243 -> 164;
            case 244 -> 108;
            case 245 -> 16;
            case 246 -> 41;
            case 247 -> 27;
            case 248 -> 37;
            case 249 -> 125;
            case 250 -> 111;
            case 251 -> 49;
            case 252 -> 60;
            case 253 -> 188;
            case 254 -> 249;
            default -> 227;
         };
          var5 = (var1 & 0xFF) - var4;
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

         k[var2] = new String(var3).intern();
      }

      return k[var2];
   }

   static final class llIlllIlIIIIlIlIIIIlIIIlIIIIIIlIlIIIIlIllIllllllIlIIlIIIlllIIlllIIllIIIIllIllllIlIIII extends kotlin.jvm.internal.FunctionReferenceImpl implements Function1 {
      private static String[] a;
      private static String[] b;

      llIlllIlIIIIlIlIIIIlIIIlIIIIIIlIlIIIIlIllIllllllIlIIlIIIlllIIlllIIllIIIIllIllllIlIIII(Object var1) {
         super(1, var1, IIlIIllIlIlllllIIIllllllIlIlIlIIIIllIlIIIlIllIIIllIllIlllIlIIIlllIllIIlIIIIIIIllllIIl.class, "handleDwarvenCommissionStuck", "handleDwarvenCommissionStuck(Lme/octo/client/IIllIlIIlIIlIllIIlllllllIlllIIlIIllllIlIlIllIlllIIllIIllIlIlllIllIIIlIlIllIlIllllllll;)V", 0);
      }

      public final void a(IIllIlIIlIIlIllIIlllllllIlllIIlIIllllIlIlIllIlllIIllIIllIlIlllIllIIIlIlIllIlIllllllll var1) {
         Intrinsics.checkNotNullParameter(var1, "p0");
         IIlIIllIlIlllllIIIllllllIlIlIlIIIIllIlIIIlIllIIIllIllIlllIlIIIlllIllIIlIIIIIIIllllIIl.a((IIlIIllIlIlllllIIIllllllIlIlIlIIIIllIlIIIlIllIIIllIllIlllIlIIIlllIllIIlIIIIIIIllllIIl)this.receiver, var1);
      }

      @Override
      public Object invoke(Object var1) {
         this.a((IIllIlIIlIIlIllIIlllllllIlllIIlIIllllIlIlIllIlllIIllIIllIlIlllIllIIIlIlIllIlIllllllll)var1);
         return Unit.INSTANCE;
      }

      // $VF: Irreducible bytecode was duplicated to produce valid code
      static { String[] var5 = null; // PX-FIX hoist
int var4 = 0; // PX-FIX hoist
int var10004 = 0; // PX-FIX hoist
char[] var10003 = null; // PX-FIX hoist

      pxClinit: {
          var5 = new String[3];
         int var3 = 0;
         String var2 = "0£ÚÚº®\u0004þ6ãz\u000bá\u001deþ\u0094ñ\u000fqcÉ]?û\u0085\u009eö\u0085dúPñëË.RsvÒ¹ôKÇ4À¨\u0085Z2¬w\u0093¾\u00106DtÙ\u0019\u001câ]\u0003È\u001b\u001b\u0005ë¾\u000fhGVÜgï\u0016ÀTæ¥þå\u0081%\u0002þËY©Ñ¬¬Ï\u009fZ\u0006\u0015ØµA\u0099®G\nÕVaÀ\u008fÈ\u008a¥ÇJòk\u008e\u0016HTv¥ìÀÃ%o\u007fÂL\tò¸Èh\u0013/²»ê`£\u0006s5\u0094\u009b\u0004\u008d\u008a\u0093¤\t\u008c·Ëü\u008d/M\u0002\u0003ï";
          var4 = "0£ÚÚº®\u0004þ6ãz\u000bá\u001deþ\u0094ñ\u000fqcÉ]?û\u0085\u009eö\u0085dúPñëË.RsvÒ¹ôKÇ4À¨\u0085Z2¬w\u0093¾\u00106DtÙ\u0019\u001câ]\u0003È\u001b\u001b\u0005ë¾\u000fhGVÜgï\u0016ÀTæ¥þå\u0081%\u0002þËY©Ñ¬¬Ï\u009fZ\u0006\u0015ØµA\u0099®G\nÕVaÀ\u008fÈ\u008a¥ÇJòk\u008e\u0016HTv¥ìÀÃ%o\u007fÂL\tò¸Èh\u0013/²»ê`£\u0006s5\u0094\u009b\u0004\u008d\u008a\u0093¤\t\u008c·Ëü\u008d/M\u0002\u0003ï"
            .length();
         char var1 = 28;
         int var0 = -1;

         while (true) {
            char[] var10002x;
            label38: {
                var10003 = var2.substring(++var0, var0 + var1).toCharArray();
                var10004 = var10003.length;
               int var6 = 0;
               byte var13 = 81;
               var10002x = var10003;
               int var8 = var10004;
               byte var16;
               char[] var10005;
               int var10006;
               if (var10004 <= 1) {
                  var10005 = var10003;
                  var16 = 81;
                  var10006 = var6;
               } else {
                  var13 = 81;
                  var8 = var10004;
                  if (var10004 <= var6) {
                     break label38;
                  }

                  var10005 = var10003;
                  var16 = 81;
                  var10006 = var6;
               }

               while (true) {
                  var10005[var10006] = (char)(var10005[var10006] ^ var16 ^ switch (var6 % 7) {
                     case 0 -> 111;
                     case 1 -> 36;
                     case 2 -> 65;
                     case 3 -> 120;
                     case 4 -> 125;
                     case 5 -> 12;
                     default -> 34;
                  });
                  var6++;
                  if (var13 == 0) {
                     var10006 = var13;
                     var10005 = var10002x;
                     var16 = var13;
                  } else {
                     if (var8 <= var6) {
                        break;
                     }

                     var10005 = var10002x;
                     var16 = var13;
                     var10006 = var6;
                  }
               }
            }

            String var15 = new String(var10002x).intern();
            byte var10 = -1;
            var5[var3++] = var15;
            if ((var0 += var1) >= var4) {
               a = var5;
               b = new String[3];
               break pxClinit;
            }

            var1 = var2.charAt(var0);
         }
      }
      }

      private static String a(int var0, int var1) { int var5 = 0; // PX-FIX hoist
short var4 = (short)0; // PX-FIX hoist

         int var2 = (var0 ^ 10701) & 65535;
         if (b[var2] == null) {
            char[] var3 = a[var2].toCharArray();

             var4 = switch (var3[0] & 0xFF) {
               case 0 -> 255;
               case 1 -> 125;
               case 2 -> 169;
               case 3 -> 162;
               case 4 -> 129;
               case 5 -> 43;
               case 6 -> 85;
               case 7 -> 188;
               case 8 -> 42;
               case 9 -> 100;
               case 10 -> 26;
               case 11 -> 6;
               case 12 -> 36;
               case 13 -> 179;
               case 14 -> 219;
               case 15 -> 182;
               case 16 -> 154;
               case 17 -> 14;
               case 18 -> 240;
               case 19 -> 249;
               case 20 -> 146;
               case 21 -> 209;
               case 22 -> 194;
               case 23 -> 158;
               case 24 -> 165;
               case 25 -> 149;
               case 26 -> 195;
               case 27 -> 244;
               case 28 -> 93;
               case 29 -> 25;
               case 30 -> 107;
               case 31 -> 70;
               case 32 -> 235;
               case 33 -> 176;
               case 34 -> 191;
               case 35 -> 253;
               case 36 -> 64;
               case 37 -> 41;
               case 38 -> 2;
               case 39 -> 150;
               case 40 -> 103;
               case 41 -> 214;
               case 42 -> 133;
               case 43 -> 9;
               case 44 -> 78;
               case 45 -> 144;
               case 46 -> 68;
               case 47 -> 217;
               case 48 -> 51;
               case 49 -> 56;
               case 50 -> 173;
               case 51 -> 29;
               case 52 -> 237;
               case 53 -> 131;
               case 54 -> 111;
               case 55 -> 254;
               case 56 -> 151;
               case 57 -> 16;
               case 58 -> 224;
               case 59 -> 28;
               case 60 -> 27;
               case 61 -> 91;
               case 62 -> 104;
               case 63 -> 225;
               case 64 -> 97;
               case 65 -> 105;
               case 66 -> 110;
               case 67 -> 50;
               case 68 -> 3;
               case 69 -> 212;
               case 70 -> 37;
               case 71 -> 152;
               case 72 -> 167;
               case 73 -> 157;
               case 74 -> 82;
               case 75 -> 63;
               case 76 -> 164;
               case 77 -> 163;
               case 78 -> 153;
               case 79 -> 13;
               case 80 -> 230;
               case 81 -> 34;
               case 82 -> 174;
               case 83 -> 233;
               case 84 -> 160;
               case 85 -> 7;
               case 86 -> 113;
               case 87 -> 220;
               case 88 -> 236;
               case 89 -> 89;
               case 90 -> 218;
               case 91 -> 245;
               case 92 -> 106;
               case 93 -> 193;
               case 94 -> 231;
               case 95 -> 15;
               case 96 -> 17;
               case 97 -> 128;
               case 98 -> 40;
               case 99 -> 59;
               case 100 -> 112;
               case 101 -> 102;
               case 102 -> 118;
               case 103 -> 198;
               case 104 -> 134;
               case 105 -> 241;
               case 106 -> 74;
               case 107 -> 0;
               case 108 -> 48;
               case 109 -> 44;
               case 110 -> 203;
               case 111 -> 53;
               case 112 -> 207;
               case 113 -> 80;
               case 114 -> 156;
               case 115 -> 98;
               case 116 -> 90;
               case 117 -> 147;
               case 118 -> 137;
               case 119 -> 84;
               case 120 -> 130;
               case 121 -> 122;
               case 122 -> 229;
               case 123 -> 251;
               case 124 -> 11;
               case 125 -> 33;
               case 126 -> 57;
               case 127 -> 242;
               case 128 -> 47;
               case 129 -> 186;
               case 130 -> 205;
               case 131 -> 67;
               case 132 -> 172;
               case 133 -> 141;
               case 134 -> 132;
               case 135 -> 201;
               case 136 -> 208;
               case 137 -> 143;
               case 138 -> 8;
               case 139 -> 115;
               case 140 -> 210;
               case 141 -> 65;
               case 142 -> 142;
               case 143 -> 145;
               case 144 -> 178;
               case 145 -> 247;
               case 146 -> 211;
               case 147 -> 227;
               case 148 -> 223;
               case 149 -> 1;
               case 150 -> 136;
               case 151 -> 116;
               case 152 -> 39;
               case 153 -> 114;
               case 154 -> 62;
               case 155 -> 69;
               case 156 -> 180;
               case 157 -> 197;
               case 158 -> 92;
               case 159 -> 88;
               case 160 -> 183;
               case 161 -> 77;
               case 162 -> 79;
               case 163 -> 20;
               case 164 -> 10;
               case 165 -> 181;
               case 166 -> 55;
               case 167 -> 87;
               case 168 -> 213;
               case 169 -> 250;
               case 170 -> 60;
               case 171 -> 126;
               case 172 -> 206;
               case 173 -> 94;
               case 174 -> 127;
               case 175 -> 23;
               case 176 -> 175;
               case 177 -> 228;
               case 178 -> 101;
               case 179 -> 184;
               case 180 -> 83;
               case 181 -> 199;
               case 182 -> 120;
               case 183 -> 54;
               case 184 -> 234;
               case 185 -> 52;
               case 186 -> 108;
               case 187 -> 24;
               case 188 -> 189;
               case 189 -> 21;
               case 190 -> 32;
               case 191 -> 155;
               case 192 -> 96;
               case 193 -> 135;
               case 194 -> 221;
               case 195 -> 123;
               case 196 -> 22;
               case 197 -> 190;
               case 198 -> 171;
               case 199 -> 119;
               case 200 -> 58;
               case 201 -> 192;
               case 202 -> 49;
               case 203 -> 148;
               case 204 -> 75;
               case 205 -> 73;
               case 206 -> 138;
               case 207 -> 185;
               case 208 -> 30;
               case 209 -> 168;
               case 210 -> 12;
               case 211 -> 239;
               case 212 -> 202;
               case 213 -> 187;
               case 214 -> 18;
               case 215 -> 95;
               case 216 -> 170;
               case 217 -> 243;
               case 218 -> 226;
               case 219 -> 166;
               case 220 -> 215;
               case 221 -> 45;
               case 222 -> 117;
               case 223 -> 121;
               case 224 -> 222;
               case 225 -> 71;
               case 226 -> 4;
               case 227 -> 81;
               case 228 -> 5;
               case 229 -> 177;
               case 230 -> 76;
               case 231 -> 140;
               case 232 -> 31;
               case 233 -> 252;
               case 234 -> 159;
               case 235 -> 72;
               case 236 -> 200;
               case 237 -> 246;
               case 238 -> 232;
               case 239 -> 99;
               case 240 -> 19;
               case 241 -> 124;
               case 242 -> 248;
               case 243 -> 139;
               case 244 -> 204;
               case 245 -> 161;
               case 246 -> 86;
               case 247 -> 109;
               case 248 -> 61;
               case 249 -> 46;
               case 250 -> 38;
               case 251 -> 35;
               case 252 -> 66;
               case 253 -> 196;
               case 254 -> 216;
               default -> 238;
            };
             var5 = (var1 & 0xFF) - var4;
            if (var5 < 0) {
               var5 += 256;
            }

            int var6 = ((var1 & 65535) >>> 8) - var4;
            if (var6 < 0) {
               var6 += 256;
            }

            for (int var7 = 0; var7 < var3.length; var7++) {
               int var8 = var7 % 2;
               char var10002x = var3[var7];
               if (var8 == 0) {
                  var3[var7] = (char)(var10002x ^ var5);
                  var5 = ((var5 >>> 3 | var5 << 5) ^ var3[var7]) & 0xFF;
               } else {
                  var3[var7] = (char)(var10002x ^ var6);
                  var6 = ((var6 >>> 3 | var6 << 5) ^ var3[var7]) & 0xFF;
               }
            }

            b[var2] = new String(var3).intern();
         }

         return b[var2];
      }
   }

   static final class lIlIIIlIlIllllllIllllIIIIllIlllIIllIlllIlIIllIlllllllIllIIIIlIIIIIIIIllllIIIlllIlIlII extends kotlin.jvm.internal.FunctionReferenceImpl implements Function1 {
      private static String[] a;
      private static String[] b;

      lIlIIIlIlIllllllIllllIIIIllIlllIIllIlllIlIIllIlllllllIllIIIIlIIIIIIIIllllIIIlllIlIlII(Object var1) {
         super(1, var1, IIlIIllIlIlllllIIIllllllIlIlIlIIIIllIlIIIlIllIIIllIllIlllIlIIIlllIllIIlIIIIIIIllllIIl.class, "handleDwarvenCommissionStuck", "handleDwarvenCommissionStuck(Lme/octo/client/IIllIlIIlIIlIllIIlllllllIlllIIlIIllllIlIlIllIlllIIllIIllIlIlllIllIIIlIlIllIlIllllllll;)V", 0);
      }

      public final void a(IIllIlIIlIIlIllIIlllllllIlllIIlIIllllIlIlIllIlllIIllIIllIlIlllIllIIIlIlIllIlIllllllll var1) {
         Intrinsics.checkNotNullParameter(var1, "p0");
         IIlIIllIlIlllllIIIllllllIlIlIlIIIIllIlIIIlIllIIIllIllIlllIlIIIlllIllIIlIIIIIIIllllIIl.a((IIlIIllIlIlllllIIIllllllIlIlIlIIIIllIlIIIlIllIIIllIllIlllIlIIIlllIllIIlIIIIIIIllllIIl)this.receiver, var1);
      }

      @Override
      public Object invoke(Object var1) {
         this.a((IIllIlIIlIIlIllIIlllllllIlllIIlIIllllIlIlIllIlllIIllIIllIlIlllIllIIIlIlIllIlIllllllll)var1);
         return Unit.INSTANCE;
      }

      // $VF: Irreducible bytecode was duplicated to produce valid code
      static { String[] var5 = null; // PX-FIX hoist
int var4 = 0; // PX-FIX hoist
int var10004 = 0; // PX-FIX hoist
char[] var10003 = null; // PX-FIX hoist

      pxClinit: {
          var5 = new String[3];
         int var3 = 0;
         String var2 = "êï\u0086\u0081ºq\u0014\u001b¹XY÷1\u0092a\u0082\u0013¬tn\u001c4?\u0087e\u0019ùu\u0093râ»\u0016\u001d\u008dÞGÞ\\Ø!y\u0085\u0004ìf»\f\u009d¢¨\u00adè\u001cøÍ\u0098\u0006N\u0099ÄWrmUðr6\u000f\u0088ç\u008b¡\u008c9Qè\t\u0087ý(\u0097a\u0099\u008e((Ý¬ßþ|Ä÷eWl¤®\u000e\t<\tbJËR\u0001\u0092\u00896\u007fduuv\"\u008f®ÒÎ£\u0001ÝaÐ*\u0001\u0018ø|\u001bc\u0002¿V\u001c´RM6Ã\u0087;Å\\\u0083å\u008c¦ý\u0093oM\u0011¿ÙeÂ\u0010Y\u0080ÂE\u000e";
          var4 = "êï\u0086\u0081ºq\u0014\u001b¹XY÷1\u0092a\u0082\u0013¬tn\u001c4?\u0087e\u0019ùu\u0093râ»\u0016\u001d\u008dÞGÞ\\Ø!y\u0085\u0004ìf»\f\u009d¢¨\u00adè\u001cøÍ\u0098\u0006N\u0099ÄWrmUðr6\u000f\u0088ç\u008b¡\u008c9Qè\t\u0087ý(\u0097a\u0099\u008e((Ý¬ßþ|Ä÷eWl¤®\u000e\t<\tbJËR\u0001\u0092\u00896\u007fduuv\"\u008f®ÒÎ£\u0001ÝaÐ*\u0001\u0018ø|\u001bc\u0002¿V\u001c´RM6Ã\u0087;Å\\\u0083å\u008c¦ý\u0093oM\u0011¿ÙeÂ\u0010Y\u0080ÂE\u000e"
            .length();
         char var1 = 133;
         int var0 = -1;

         while (true) {
            char[] var10002;
            label38: {
                var10003 = var2.substring(++var0, var0 + var1).toCharArray();
                var10004 = var10003.length;
               int var6 = 0;
               byte var13 = 52;
               var10002 = var10003;
               int var8 = var10004;
               byte var16;
               char[] var10005;
               int var10006;
               if (var10004 <= 1) {
                  var10005 = var10003;
                  var16 = 52;
                  var10006 = var6;
               } else {
                  var13 = 52;
                  var8 = var10004;
                  if (var10004 <= var6) {
                     break label38;
                  }

                  var10005 = var10003;
                  var16 = 52;
                  var10006 = var6;
               }

               while (true) {
                  var10005[var10006] = (char)(var10005[var10006] ^ var16 ^ switch (var6 % 7) {
                     case 0 -> 90;
                     case 1 -> 102;
                     case 2 -> 41;
                     case 3 -> 43;
                     case 4 -> 50;
                     case 5 -> 27;
                     default -> 18;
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
               b = new String[3];
               break pxClinit;
            }

            var1 = var2.charAt(var0);
         }
      }
      }

      private static String a(int var0, int var1) { int var5 = 0; // PX-FIX hoist
short var4 = (short)0; // PX-FIX hoist

         int var2 = (var0 ^ -30235) & 65535;
         if (b[var2] == null) {
            char[] var3 = a[var2].toCharArray();

             var4 = switch (var3[0] & 0xFF) {
               case 0 -> 17;
               case 1 -> 63;
               case 2 -> 122;
               case 3 -> 234;
               case 4 -> 127;
               case 5 -> 108;
               case 6 -> 150;
               case 7 -> 231;
               case 8 -> 194;
               case 9 -> 38;
               case 10 -> 218;
               case 11 -> 190;
               case 12 -> 93;
               case 13 -> 229;
               case 14 -> 125;
               case 15 -> 167;
               case 16 -> 35;
               case 17 -> 104;
               case 18 -> 169;
               case 19 -> 86;
               case 20 -> 0;
               case 21 -> 164;
               case 22 -> 171;
               case 23 -> 21;
               case 24 -> 126;
               case 25 -> 255;
               case 26 -> 172;
               case 27 -> 61;
               case 28 -> 118;
               case 29 -> 197;
               case 30 -> 133;
               case 31 -> 115;
               case 32 -> 222;
               case 33 -> 16;
               case 34 -> 130;
               case 35 -> 188;
               case 36 -> 12;
               case 37 -> 191;
               case 38 -> 82;
               case 39 -> 139;
               case 40 -> 141;
               case 41 -> 223;
               case 42 -> 159;
               case 43 -> 49;
               case 44 -> 215;
               case 45 -> 116;
               case 46 -> 146;
               case 47 -> 4;
               case 48 -> 153;
               case 49 -> 179;
               case 50 -> 244;
               case 51 -> 60;
               case 52 -> 96;
               case 53 -> 114;
               case 54 -> 247;
               case 55 -> 15;
               case 56 -> 178;
               case 57 -> 196;
               case 58 -> 47;
               case 59 -> 72;
               case 60 -> 78;
               case 61 -> 98;
               case 62 -> 205;
               case 63 -> 170;
               case 64 -> 143;
               case 65 -> 242;
               case 66 -> 123;
               case 67 -> 100;
               case 68 -> 129;
               case 69 -> 23;
               case 70 -> 180;
               case 71 -> 235;
               case 72 -> 57;
               case 73 -> 67;
               case 74 -> 85;
               case 75 -> 252;
               case 76 -> 161;
               case 77 -> 243;
               case 78 -> 107;
               case 79 -> 210;
               case 80 -> 200;
               case 81 -> 25;
               case 82 -> 214;
               case 83 -> 238;
               case 84 -> 110;
               case 85 -> 195;
               case 86 -> 29;
               case 87 -> 18;
               case 88 -> 101;
               case 89 -> 137;
               case 90 -> 50;
               case 91 -> 105;
               case 92 -> 73;
               case 93 -> 151;
               case 94 -> 97;
               case 95 -> 19;
               case 96 -> 119;
               case 97 -> 147;
               case 98 -> 6;
               case 99 -> 174;
               case 100 -> 46;
               case 101 -> 241;
               case 102 -> 14;
               case 103 -> 87;
               case 104 -> 216;
               case 105 -> 237;
               case 106 -> 204;
               case 107 -> 132;
               case 108 -> 224;
               case 109 -> 111;
               case 110 -> 109;
               case 111 -> 76;
               case 112 -> 148;
               case 113 -> 128;
               case 114 -> 166;
               case 115 -> 131;
               case 116 -> 154;
               case 117 -> 62;
               case 118 -> 168;
               case 119 -> 28;
               case 120 -> 199;
               case 121 -> 51;
               case 122 -> 44;
               case 123 -> 88;
               case 124 -> 22;
               case 125 -> 75;
               case 126 -> 239;
               case 127 -> 230;
               case 128 -> 32;
               case 129 -> 120;
               case 130 -> 41;
               case 131 -> 10;
               case 132 -> 226;
               case 133 -> 246;
               case 134 -> 240;
               case 135 -> 138;
               case 136 -> 83;
               case 137 -> 58;
               case 138 -> 144;
               case 139 -> 55;
               case 140 -> 74;
               case 141 -> 80;
               case 142 -> 160;
               case 143 -> 65;
               case 144 -> 2;
               case 145 -> 251;
               case 146 -> 106;
               case 147 -> 134;
               case 148 -> 11;
               case 149 -> 42;
               case 150 -> 175;
               case 151 -> 208;
               case 152 -> 184;
               case 153 -> 201;
               case 154 -> 155;
               case 155 -> 219;
               case 156 -> 45;
               case 157 -> 198;
               case 158 -> 187;
               case 159 -> 202;
               case 160 -> 189;
               case 161 -> 245;
               case 162 -> 84;
               case 163 -> 59;
               case 164 -> 24;
               case 165 -> 173;
               case 166 -> 113;
               case 167 -> 217;
               case 168 -> 227;
               case 169 -> 181;
               case 170 -> 232;
               case 171 -> 3;
               case 172 -> 225;
               case 173 -> 221;
               case 174 -> 152;
               case 175 -> 94;
               case 176 -> 40;
               case 177 -> 99;
               case 178 -> 54;
               case 179 -> 158;
               case 180 -> 254;
               case 181 -> 162;
               case 182 -> 145;
               case 183 -> 90;
               case 184 -> 249;
               case 185 -> 212;
               case 186 -> 236;
               case 187 -> 8;
               case 188 -> 56;
               case 189 -> 112;
               case 190 -> 27;
               case 191 -> 36;
               case 192 -> 68;
               case 193 -> 211;
               case 194 -> 79;
               case 195 -> 9;
               case 196 -> 71;
               case 197 -> 48;
               case 198 -> 13;
               case 199 -> 64;
               case 200 -> 163;
               case 201 -> 89;
               case 202 -> 5;
               case 203 -> 253;
               case 204 -> 156;
               case 205 -> 34;
               case 206 -> 135;
               case 207 -> 183;
               case 208 -> 142;
               case 209 -> 77;
               case 210 -> 176;
               case 211 -> 186;
               case 212 -> 30;
               case 213 -> 31;
               case 214 -> 91;
               case 215 -> 213;
               case 216 -> 52;
               case 217 -> 233;
               case 218 -> 182;
               case 219 -> 7;
               case 220 -> 177;
               case 221 -> 248;
               case 222 -> 203;
               case 223 -> 228;
               case 224 -> 121;
               case 225 -> 102;
               case 226 -> 209;
               case 227 -> 193;
               case 228 -> 206;
               case 229 -> 117;
               case 230 -> 136;
               case 231 -> 43;
               case 232 -> 33;
               case 233 -> 92;
               case 234 -> 66;
               case 235 -> 81;
               case 236 -> 69;
               case 237 -> 185;
               case 238 -> 149;
               case 239 -> 157;
               case 240 -> 124;
               case 241 -> 165;
               case 242 -> 39;
               case 243 -> 1;
               case 244 -> 103;
               case 245 -> 220;
               case 246 -> 95;
               case 247 -> 250;
               case 248 -> 140;
               case 249 -> 70;
               case 250 -> 53;
               case 251 -> 26;
               case 252 -> 192;
               case 253 -> 37;
               case 254 -> 20;
               default -> 207;
            };
             var5 = (var1 & 0xFF) - var4;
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

   static final class lllIlIIIIllIIIlIllIllIlIIlIllIIlIlllIIlllIlIllIllIllIIIlllIIlIIIlIIIlIllIlllIIllIIIlI extends kotlin.jvm.internal.FunctionReferenceImpl implements Function1 {
      private static String[] a;
      private static String[] b;

      lllIlIIIIllIIIlIllIllIlIIlIllIIlIlllIIlllIlIllIllIllIIIlllIIlIIIlIIIlIllIlllIIllIIIlI(Object var1) {
         super(1, var1, IIlIIllIlIlllllIIIllllllIlIlIlIIIIllIlIIIlIllIIIllIllIlllIlIIIlllIllIIlIIIIIIIllllIIl.class, "handleDwarvenCommissionStuck", "handleDwarvenCommissionStuck(Lme/octo/client/IIllIlIIlIIlIllIIlllllllIlllIIlIIllllIlIlIllIlllIIllIIllIlIlllIllIIIlIlIllIlIllllllll;)V", 0);
      }

      public final void a(IIllIlIIlIIlIllIIlllllllIlllIIlIIllllIlIlIllIlllIIllIIllIlIlllIllIIIlIlIllIlIllllllll var1) {
         Intrinsics.checkNotNullParameter(var1, "p0");
         IIlIIllIlIlllllIIIllllllIlIlIlIIIIllIlIIIlIllIIIllIllIlllIlIIIlllIllIIlIIIIIIIllllIIl.a((IIlIIllIlIlllllIIIllllllIlIlIlIIIIllIlIIIlIllIIIllIllIlllIlIIIlllIllIIlIIIIIIIllllIIl)this.receiver, var1);
      }

      @Override
      public Object invoke(Object var1) {
         this.a((IIllIlIIlIIlIllIIlllllllIlllIIlIIllllIlIlIllIlllIIllIIllIlIlllIllIIIlIlIllIlIllllllll)var1);
         return Unit.INSTANCE;
      }

      // $VF: Irreducible bytecode was duplicated to produce valid code
      static { String[] var5 = null; // PX-FIX hoist
int var4 = 0; // PX-FIX hoist
int var10004 = 0; // PX-FIX hoist
char[] var10003 = null; // PX-FIX hoist

      pxClinit: {
          var5 = new String[3];
         int var3 = 0;
         String var2 = "ÉR\u001cçÃã)¥áÊnG2«\têp}ûT®/«JëÐ¸µMfÂ\u0085¯ñêo\u0084)îwÃ\u0011;møü?j\u001c\u009c&ík#ô¡1nö¦\u0015-ö}'@\u0096\u0012\u0001\u0083¹À\u0018GÅæ \u0017\u0091§å°\u0082+\u0080\u007fp\u009cî\tDU6K\u0011\u0089\u001c¨v\u008e\n¢ ë\u009d\u00ad\rðSZÕSOñ\bhÄ3¥\u0093®\u0093\u0083\u0092Nî\u0019Çf\u008b\u0088Î\t\tºA\u0001È\u001e¥6®'¦!k\u0019\u0098\u001c×T¾´êcG¨¾té\u0017È.\u0098\u0014";
          var4 = "ÉR\u001cçÃã)¥áÊnG2«\têp}ûT®/«JëÐ¸µMfÂ\u0085¯ñêo\u0084)îwÃ\u0011;møü?j\u001c\u009c&ík#ô¡1nö¦\u0015-ö}'@\u0096\u0012\u0001\u0083¹À\u0018GÅæ \u0017\u0091§å°\u0082+\u0080\u007fp\u009cî\tDU6K\u0011\u0089\u001c¨v\u008e\n¢ ë\u009d\u00ad\rðSZÕSOñ\bhÄ3¥\u0093®\u0093\u0083\u0092Nî\u0019Çf\u008b\u0088Î\t\tºA\u0001È\u001e¥6®'¦!k\u0019\u0098\u001c×T¾´êcG¨¾té\u0017È.\u0098\u0014"
            .length();
         char var1 = 2;
         int var0 = -1;

         while (true) {
            char[] var10002;
            label38: {
                var10003 = var2.substring(++var0, var0 + var1).toCharArray();
                var10004 = var10003.length;
               int var6 = 0;
               byte var13 = 74;
               var10002 = var10003;
               int var8 = var10004;
               byte var16;
               char[] var10005;
               int var10006;
               if (var10004 <= 1) {
                  var10005 = var10003;
                  var16 = 74;
                  var10006 = var6;
               } else {
                  var13 = 74;
                  var8 = var10004;
                  if (var10004 <= var6) {
                     break label38;
                  }

                  var10005 = var10003;
                  var16 = 74;
                  var10006 = var6;
               }

               while (true) {
                  var10005[var10006] = (char)(var10005[var10006] ^ var16 ^ switch (var6 % 7) {
                     case 0 -> 98;
                     case 1 -> 82;
                     case 2 -> 91;
                     case 3 -> 49;
                     case 4 -> 126;
                     case 5 -> 108;
                     default -> 23;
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
               b = new String[3];
               break pxClinit;
            }

            var1 = var2.charAt(var0);
         }
      }
      }

      private static String a(int var0, int var1) { int var5 = 0; // PX-FIX hoist
short var4 = (short)0; // PX-FIX hoist

         int var2 = (var0 ^ -20762) & 65535;
         if (b[var2] == null) {
            char[] var3 = a[var2].toCharArray();

             var4 = switch (var3[0] & 0xFF) {
               case 0 -> 102;
               case 1 -> 244;
               case 2 -> 58;
               case 3 -> 134;
               case 4 -> 55;
               case 5 -> 122;
               case 6 -> 252;
               case 7 -> 146;
               case 8 -> 100;
               case 9 -> 144;
               case 10 -> 121;
               case 11 -> 34;
               case 12 -> 29;
               case 13 -> 137;
               case 14 -> 218;
               case 15 -> 83;
               case 16 -> 118;
               case 17 -> 85;
               case 18 -> 67;
               case 19 -> 40;
               case 20 -> 31;
               case 21 -> 59;
               case 22 -> 234;
               case 23 -> 30;
               case 24 -> 253;
               case 25 -> 74;
               case 26 -> 87;
               case 27 -> 126;
               case 28 -> 110;
               case 29 -> 42;
               case 30 -> 22;
               case 31 -> 46;
               case 32 -> 213;
               case 33 -> 251;
               case 34 -> 97;
               case 35 -> 204;
               case 36 -> 157;
               case 37 -> 73;
               case 38 -> 132;
               case 39 -> 79;
               case 40 -> 75;
               case 41 -> 245;
               case 42 -> 71;
               case 43 -> 161;
               case 44 -> 246;
               case 45 -> 196;
               case 46 -> 68;
               case 47 -> 189;
               case 48 -> 66;
               case 49 -> 50;
               case 50 -> 193;
               case 51 -> 61;
               case 52 -> 182;
               case 53 -> 19;
               case 54 -> 11;
               case 55 -> 216;
               case 56 -> 101;
               case 57 -> 243;
               case 58 -> 6;
               case 59 -> 225;
               case 60 -> 123;
               case 61 -> 127;
               case 62 -> 9;
               case 63 -> 111;
               case 64 -> 64;
               case 65 -> 33;
               case 66 -> 247;
               case 67 -> 13;
               case 68 -> 44;
               case 69 -> 208;
               case 70 -> 148;
               case 71 -> 183;
               case 72 -> 162;
               case 73 -> 249;
               case 74 -> 156;
               case 75 -> 147;
               case 76 -> 93;
               case 77 -> 25;
               case 78 -> 16;
               case 79 -> 80;
               case 80 -> 108;
               case 81 -> 195;
               case 82 -> 221;
               case 83 -> 2;
               case 84 -> 235;
               case 85 -> 173;
               case 86 -> 4;
               case 87 -> 82;
               case 88 -> 39;
               case 89 -> 187;
               case 90 -> 124;
               case 91 -> 191;
               case 92 -> 15;
               case 93 -> 43;
               case 94 -> 152;
               case 95 -> 186;
               case 96 -> 119;
               case 97 -> 48;
               case 98 -> 70;
               case 99 -> 166;
               case 100 -> 109;
               case 101 -> 76;
               case 102 -> 89;
               case 103 -> 92;
               case 104 -> 129;
               case 105 -> 241;
               case 106 -> 220;
               case 107 -> 223;
               case 108 -> 151;
               case 109 -> 81;
               case 110 -> 242;
               case 111 -> 62;
               case 112 -> 170;
               case 113 -> 185;
               case 114 -> 52;
               case 115 -> 69;
               case 116 -> 238;
               case 117 -> 57;
               case 118 -> 239;
               case 119 -> 38;
               case 120 -> 99;
               case 121 -> 211;
               case 122 -> 171;
               case 123 -> 104;
               case 124 -> 96;
               case 125 -> 133;
               case 126 -> 177;
               case 127 -> 23;
               case 128 -> 78;
               case 129 -> 143;
               case 130 -> 54;
               case 131 -> 116;
               case 132 -> 227;
               case 133 -> 138;
               case 134 -> 232;
               case 135 -> 41;
               case 136 -> 107;
               case 137 -> 150;
               case 138 -> 178;
               case 139 -> 27;
               case 140 -> 154;
               case 141 -> 198;
               case 142 -> 103;
               case 143 -> 231;
               case 144 -> 176;
               case 145 -> 91;
               case 146 -> 45;
               case 147 -> 164;
               case 148 -> 18;
               case 149 -> 158;
               case 150 -> 205;
               case 151 -> 181;
               case 152 -> 53;
               case 153 -> 1;
               case 154 -> 210;
               case 155 -> 217;
               case 156 -> 149;
               case 157 -> 8;
               case 158 -> 207;
               case 159 -> 224;
               case 160 -> 14;
               case 161 -> 47;
               case 162 -> 172;
               case 163 -> 248;
               case 164 -> 95;
               case 165 -> 28;
               case 166 -> 17;
               case 167 -> 192;
               case 168 -> 153;
               case 169 -> 7;
               case 170 -> 125;
               case 171 -> 169;
               case 172 -> 35;
               case 173 -> 49;
               case 174 -> 203;
               case 175 -> 12;
               case 176 -> 63;
               case 177 -> 88;
               case 178 -> 226;
               case 179 -> 197;
               case 180 -> 202;
               case 181 -> 236;
               case 182 -> 115;
               case 183 -> 106;
               case 184 -> 222;
               case 185 -> 214;
               case 186 -> 160;
               case 187 -> 254;
               case 188 -> 5;
               case 189 -> 145;
               case 190 -> 180;
               case 191 -> 128;
               case 192 -> 184;
               case 193 -> 250;
               case 194 -> 51;
               case 195 -> 26;
               case 196 -> 163;
               case 197 -> 136;
               case 198 -> 190;
               case 199 -> 98;
               case 200 -> 94;
               case 201 -> 168;
               case 202 -> 165;
               case 203 -> 215;
               case 204 -> 237;
               case 205 -> 200;
               case 206 -> 201;
               case 207 -> 37;
               case 208 -> 179;
               case 209 -> 3;
               case 210 -> 230;
               case 211 -> 199;
               case 212 -> 20;
               case 213 -> 24;
               case 214 -> 155;
               case 215 -> 120;
               case 216 -> 56;
               case 217 -> 139;
               case 218 -> 113;
               case 219 -> 159;
               case 220 -> 255;
               case 221 -> 228;
               case 222 -> 130;
               case 223 -> 60;
               case 224 -> 142;
               case 225 -> 140;
               case 226 -> 21;
               case 227 -> 112;
               case 228 -> 0;
               case 229 -> 141;
               case 230 -> 105;
               case 231 -> 240;
               case 232 -> 229;
               case 233 -> 72;
               case 234 -> 175;
               case 235 -> 131;
               case 236 -> 32;
               case 237 -> 84;
               case 238 -> 65;
               case 239 -> 219;
               case 240 -> 233;
               case 241 -> 86;
               case 242 -> 90;
               case 243 -> 167;
               case 244 -> 117;
               case 245 -> 114;
               case 246 -> 135;
               case 247 -> 188;
               case 248 -> 209;
               case 249 -> 77;
               case 250 -> 36;
               case 251 -> 174;
               case 252 -> 10;
               case 253 -> 206;
               case 254 -> 194;
               default -> 212;
            };
             var5 = (var1 & 0xFF) - var4;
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

   static final class lllIlIIllIlIIIIIllllIllIlllllIlIIIIIIlIlIllIIlIIlllIllIlllllIIIIIIlIIIIIlIllllIlllIll extends kotlin.jvm.internal.FunctionReferenceImpl implements Function1 {
      private static String[] a;
      private static String[] b;

      lllIlIIllIlIIIIIllllIllIlllllIlIIIIIIlIlIllIIlIIlllIllIlllllIIIIIIlIIIIIlIllllIlllIll(Object var1) {
         super(1, var1, IIlIIllIlIlllllIIIllllllIlIlIlIIIIllIlIIIlIllIIIllIllIlllIlIIIlllIllIIlIIIIIIIllllIIl.class, "handleDwarvenCommissionStuck", "handleDwarvenCommissionStuck(Lme/octo/client/IIllIlIIlIIlIllIIlllllllIlllIIlIIllllIlIlIllIlllIIllIIllIlIlllIllIIIlIlIllIlIllllllll;)V", 0);
      }

      public final void a(IIllIlIIlIIlIllIIlllllllIlllIIlIIllllIlIlIllIlllIIllIIllIlIlllIllIIIlIlIllIlIllllllll var1) {
         Intrinsics.checkNotNullParameter(var1, "p0");
         IIlIIllIlIlllllIIIllllllIlIlIlIIIIllIlIIIlIllIIIllIllIlllIlIIIlllIllIIlIIIIIIIllllIIl.a((IIlIIllIlIlllllIIIllllllIlIlIlIIIIllIlIIIlIllIIIllIllIlllIlIIIlllIllIIlIIIIIIIllllIIl)this.receiver, var1);
      }

      @Override
      public Object invoke(Object var1) {
         this.a((IIllIlIIlIIlIllIIlllllllIlllIIlIIllllIlIlIllIlllIIllIIllIlIlllIllIIIlIlIllIlIllllllll)var1);
         return Unit.INSTANCE;
      }

      // $VF: Irreducible bytecode was duplicated to produce valid code
      static { String[] var5 = null; // PX-FIX hoist
int var4 = 0; // PX-FIX hoist
int var10004 = 0; // PX-FIX hoist
char[] var10003 = null; // PX-FIX hoist

      pxClinit: {
          var5 = new String[3];
         int var3 = 0;
         String var2 = "µI\u0003Òÿ\u0094ÍEâýµ¶#ËÁÉiBÎ<:\u009c\u009büv\u0083\u0014W\u0002\u001at\u0085Ì',\u001f\u001a-qru\u001bGj}P\nº\u0010,áñß%'Ëáeæ\u008b\u0092Í¬Ë*\u009c{\fùê\f«¤f×\u0087È\u0091Ê}Ân#Z\u001e\u0017©ÝPd9Rß¡`Qw\u0019±þøàûæL¦q\u009b\u0090²èäBA£24=\u0011ø~ôÕûÁiBq\u0007\u0011!Ø\u0096a\u000fFû\u00ad\u0004£ß(\u0010:B½ßè\u0082ÓË»\u0002à\u001f@-\u0012A9\u001bxé\u0084 ";
          var4 = "µI\u0003Òÿ\u0094ÍEâýµ¶#ËÁÉiBÎ<:\u009c\u009büv\u0083\u0014W\u0002\u001at\u0085Ì',\u001f\u001a-qru\u001bGj}P\nº\u0010,áñß%'Ëáeæ\u008b\u0092Í¬Ë*\u009c{\fùê\f«¤f×\u0087È\u0091Ê}Ân#Z\u001e\u0017©ÝPd9Rß¡`Qw\u0019±þøàûæL¦q\u009b\u0090²èäBA£24=\u0011ø~ôÕûÁiBq\u0007\u0011!Ø\u0096a\u000fFû\u00ad\u0004£ß(\u0010:B½ßè\u0082ÓË»\u0002à\u001f@-\u0012A9\u001bxé\u0084 "
            .length();
         char var1 = 28;
         int var0 = -1;

         while (true) {
            char[] var10002;
            label38: {
                var10003 = var2.substring(++var0, var0 + var1).toCharArray();
                var10004 = var10003.length;
               int var6 = 0;
               byte var13 = 95;
               var10002 = var10003;
               int var8 = var10004;
               byte var16;
               char[] var10005;
               int var10006;
               if (var10004 <= 1) {
                  var10005 = var10003;
                  var16 = 95;
                  var10006 = var6;
               } else {
                  var13 = 95;
                  var8 = var10004;
                  if (var10004 <= var6) {
                     break label38;
                  }

                  var10005 = var10003;
                  var16 = 95;
                  var10006 = var6;
               }

               while (true) {
                  var10005[var10006] = (char)(var10005[var10006] ^ var16 ^ switch (var6 % 7) {
                     case 0 -> 59;
                     case 1 -> 3;
                     case 2 -> 109;
                     case 3 -> 6;
                     case 4 -> 73;
                     case 5 -> 55;
                     default -> 10;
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
               b = new String[3];
               break pxClinit;
            }

            var1 = var2.charAt(var0);
         }
      }
      }

      private static String a(int var0, int var1) { int var5 = 0; // PX-FIX hoist
short var4 = (short)0; // PX-FIX hoist

         int var2 = (var0 ^ 29190) & 65535;
         if (b[var2] == null) {
            char[] var3 = a[var2].toCharArray();

             var4 = switch (var3[0] & 0xFF) {
               case 0 -> 6;
               case 1 -> 46;
               case 2 -> 245;
               case 3 -> 54;
               case 4 -> 166;
               case 5 -> 27;
               case 6 -> 231;
               case 7 -> 191;
               case 8 -> 171;
               case 9 -> 152;
               case 10 -> 168;
               case 11 -> 200;
               case 12 -> 247;
               case 13 -> 45;
               case 14 -> 26;
               case 15 -> 89;
               case 16 -> 136;
               case 17 -> 99;
               case 18 -> 235;
               case 19 -> 218;
               case 20 -> 2;
               case 21 -> 242;
               case 22 -> 42;
               case 23 -> 141;
               case 24 -> 221;
               case 25 -> 105;
               case 26 -> 123;
               case 27 -> 214;
               case 28 -> 55;
               case 29 -> 146;
               case 30 -> 151;
               case 31 -> 0;
               case 32 -> 64;
               case 33 -> 60;
               case 34 -> 175;
               case 35 -> 75;
               case 36 -> 3;
               case 37 -> 137;
               case 38 -> 194;
               case 39 -> 4;
               case 40 -> 149;
               case 41 -> 103;
               case 42 -> 101;
               case 43 -> 23;
               case 44 -> 222;
               case 45 -> 130;
               case 46 -> 61;
               case 47 -> 112;
               case 48 -> 176;
               case 49 -> 252;
               case 50 -> 110;
               case 51 -> 108;
               case 52 -> 62;
               case 53 -> 67;
               case 54 -> 197;
               case 55 -> 129;
               case 56 -> 58;
               case 57 -> 162;
               case 58 -> 243;
               case 59 -> 217;
               case 60 -> 240;
               case 61 -> 7;
               case 62 -> 29;
               case 63 -> 249;
               case 64 -> 114;
               case 65 -> 188;
               case 66 -> 170;
               case 67 -> 189;
               case 68 -> 178;
               case 69 -> 253;
               case 70 -> 85;
               case 71 -> 88;
               case 72 -> 24;
               case 73 -> 234;
               case 74 -> 131;
               case 75 -> 118;
               case 76 -> 30;
               case 77 -> 233;
               case 78 -> 134;
               case 79 -> 204;
               case 80 -> 111;
               case 81 -> 209;
               case 82 -> 68;
               case 83 -> 254;
               case 84 -> 91;
               case 85 -> 11;
               case 86 -> 65;
               case 87 -> 180;
               case 88 -> 154;
               case 89 -> 133;
               case 90 -> 206;
               case 91 -> 120;
               case 92 -> 185;
               case 93 -> 161;
               case 94 -> 119;
               case 95 -> 83;
               case 96 -> 251;
               case 97 -> 246;
               case 98 -> 138;
               case 99 -> 169;
               case 100 -> 66;
               case 101 -> 193;
               case 102 -> 227;
               case 103 -> 183;
               case 104 -> 143;
               case 105 -> 76;
               case 106 -> 17;
               case 107 -> 237;
               case 108 -> 144;
               case 109 -> 21;
               case 110 -> 78;
               case 111 -> 15;
               case 112 -> 79;
               case 113 -> 236;
               case 114 -> 50;
               case 115 -> 248;
               case 116 -> 51;
               case 117 -> 211;
               case 118 -> 40;
               case 119 -> 196;
               case 120 -> 207;
               case 121 -> 135;
               case 122 -> 230;
               case 123 -> 74;
               case 124 -> 73;
               case 125 -> 195;
               case 126 -> 232;
               case 127 -> 127;
               case 128 -> 219;
               case 129 -> 140;
               case 130 -> 117;
               case 131 -> 165;
               case 132 -> 163;
               case 133 -> 190;
               case 134 -> 63;
               case 135 -> 69;
               case 136 -> 115;
               case 137 -> 177;
               case 138 -> 142;
               case 139 -> 220;
               case 140 -> 150;
               case 141 -> 34;
               case 142 -> 121;
               case 143 -> 59;
               case 144 -> 98;
               case 145 -> 182;
               case 146 -> 38;
               case 147 -> 216;
               case 148 -> 1;
               case 149 -> 192;
               case 150 -> 37;
               case 151 -> 122;
               case 152 -> 31;
               case 153 -> 202;
               case 154 -> 39;
               case 155 -> 49;
               case 156 -> 81;
               case 157 -> 198;
               case 158 -> 148;
               case 159 -> 125;
               case 160 -> 203;
               case 161 -> 18;
               case 162 -> 36;
               case 163 -> 87;
               case 164 -> 57;
               case 165 -> 9;
               case 166 -> 184;
               case 167 -> 19;
               case 168 -> 86;
               case 169 -> 25;
               case 170 -> 94;
               case 171 -> 32;
               case 172 -> 90;
               case 173 -> 93;
               case 174 -> 174;
               case 175 -> 187;
               case 176 -> 244;
               case 177 -> 145;
               case 178 -> 107;
               case 179 -> 212;
               case 180 -> 14;
               case 181 -> 255;
               case 182 -> 167;
               case 183 -> 84;
               case 184 -> 82;
               case 185 -> 77;
               case 186 -> 238;
               case 187 -> 139;
               case 188 -> 160;
               case 189 -> 97;
               case 190 -> 225;
               case 191 -> 158;
               case 192 -> 10;
               case 193 -> 213;
               case 194 -> 215;
               case 195 -> 12;
               case 196 -> 226;
               case 197 -> 102;
               case 198 -> 106;
               case 199 -> 113;
               case 200 -> 179;
               case 201 -> 109;
               case 202 -> 250;
               case 203 -> 153;
               case 204 -> 104;
               case 205 -> 70;
               case 206 -> 100;
               case 207 -> 56;
               case 208 -> 95;
               case 209 -> 5;
               case 210 -> 157;
               case 211 -> 20;
               case 212 -> 43;
               case 213 -> 205;
               case 214 -> 210;
               case 215 -> 223;
               case 216 -> 48;
               case 217 -> 199;
               case 218 -> 13;
               case 219 -> 155;
               case 220 -> 156;
               case 221 -> 71;
               case 222 -> 172;
               case 223 -> 173;
               case 224 -> 52;
               case 225 -> 47;
               case 226 -> 224;
               case 227 -> 33;
               case 228 -> 228;
               case 229 -> 16;
               case 230 -> 181;
               case 231 -> 186;
               case 232 -> 159;
               case 233 -> 208;
               case 234 -> 164;
               case 235 -> 132;
               case 236 -> 229;
               case 237 -> 126;
               case 238 -> 72;
               case 239 -> 239;
               case 240 -> 53;
               case 241 -> 92;
               case 242 -> 44;
               case 243 -> 96;
               case 244 -> 35;
               case 245 -> 80;
               case 246 -> 41;
               case 247 -> 8;
               case 248 -> 147;
               case 249 -> 201;
               case 250 -> 241;
               case 251 -> 28;
               case 252 -> 128;
               case 253 -> 22;
               case 254 -> 116;
               default -> 124;
            };
             var5 = (var1 & 0xFF) - var4;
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

   static final class IlIllIIllIIIlllIlIIlIlIIIIIIlIIlIIlllIIIlIllIllllIlIIlIIlllIIIllIllIllIIlIIIlllllIllI extends kotlin.jvm.internal.FunctionReferenceImpl implements Function1 {
      private static String[] a;
      private static String[] b;

      IlIllIIllIIIlllIlIIlIlIIIIIIlIIlIIlllIIIlIllIllllIlIIlIIlllIIIllIllIllIIlIIIlllllIllI(Object var1) {
         super(1, var1, IIlIIllIlIlllllIIIllllllIlIlIlIIIIllIlIIIlIllIIIllIllIlllIlIIIlllIllIIlIIIIIIIllllIIl.class, "handleDwarvenCommissionStuck", "handleDwarvenCommissionStuck(Lme/octo/client/IIllIlIIlIIlIllIIlllllllIlllIIlIIllllIlIlIllIlllIIllIIllIlIlllIllIIIlIlIllIlIllllllll;)V", 0);
      }

      public final void a(IIllIlIIlIIlIllIIlllllllIlllIIlIIllllIlIlIllIlllIIllIIllIlIlllIllIIIlIlIllIlIllllllll var1) {
         Intrinsics.checkNotNullParameter(var1, "p0");
         IIlIIllIlIlllllIIIllllllIlIlIlIIIIllIlIIIlIllIIIllIllIlllIlIIIlllIllIIlIIIIIIIllllIIl.a((IIlIIllIlIlllllIIIllllllIlIlIlIIIIllIlIIIlIllIIIllIllIlllIlIIIlllIllIIlIIIIIIIllllIIl)this.receiver, var1);
      }

      @Override
      public Object invoke(Object var1) {
         this.a((IIllIlIIlIIlIllIIlllllllIlllIIlIIllllIlIlIllIlllIIllIIllIlIlllIllIIIlIlIllIlIllllllll)var1);
         return Unit.INSTANCE;
      }

      // $VF: Irreducible bytecode was duplicated to produce valid code
      static { String[] var5 = null; // PX-FIX hoist
int var4 = 0; // PX-FIX hoist
int var10004 = 0; // PX-FIX hoist
char[] var10003 = null; // PX-FIX hoist

      pxClinit: {
          var5 = new String[3];
         int var3 = 0;
         String var2 = "qn\u001cßE¬·âÚà\u001dÇ\u0014õcÉÿ\rÏ\u0012fIZDÁÔµ{BWá\u0085¦W\u0083õ\u0007\u0092\\\u0014P5\u0007G\u0097{Æ_ktf\u0018¡\u0089h¼ìc¥Åk\u0084q\u0006yÇ\u009föåWkôª\u0003\u0087« ð?³ò&¥±*\u0082ÍáMcxV\u001fÃö\u008c%@\u001f=Ï\u0016\u008c¸@\u0089\u0018\u009c3Ã\u001c(80\u000e\u0092\u0010©w\u008eZØßï\u0000\t\u009e\u0095~\u0003\u009f\u001a£ÝA3¼\u0092l¦6`Ï½(Íp\u0002\u009flæÝ'Î_mÇ9\u008dÜ` nmÞ";
          var4 = "qn\u001cßE¬·âÚà\u001dÇ\u0014õcÉÿ\rÏ\u0012fIZDÁÔµ{BWá\u0085¦W\u0083õ\u0007\u0092\\\u0014P5\u0007G\u0097{Æ_ktf\u0018¡\u0089h¼ìc¥Åk\u0084q\u0006yÇ\u009föåWkôª\u0003\u0087« ð?³ò&¥±*\u0082ÍáMcxV\u001fÃö\u008c%@\u001f=Ï\u0016\u008c¸@\u0089\u0018\u009c3Ã\u001c(80\u000e\u0092\u0010©w\u008eZØßï\u0000\t\u009e\u0095~\u0003\u009f\u001a£ÝA3¼\u0092l¦6`Ï½(Íp\u0002\u009flæÝ'Î_mÇ9\u008dÜ` nmÞ"
            .length();
         char var1 = 2;
         int var0 = -1;

         while (true) {
            char[] var10002;
            label38: {
                var10003 = var2.substring(++var0, var0 + var1).toCharArray();
                var10004 = var10003.length;
               int var6 = 0;
               byte var13 = 27;
               var10002 = var10003;
               int var8 = var10004;
               byte var16;
               char[] var10005;
               int var10006;
               if (var10004 <= 1) {
                  var10005 = var10003;
                  var16 = 27;
                  var10006 = var6;
               } else {
                  var13 = 27;
                  var8 = var10004;
                  if (var10004 <= var6) {
                     break label38;
                  }

                  var10005 = var10003;
                  var16 = 27;
                  var10006 = var6;
               }

               while (true) {
                  var10005[var10006] = (char)(var10005[var10006] ^ var16 ^ switch (var6 % 7) {
                     case 0 -> 3;
                     case 1 -> 3;
                     case 2 -> 68;
                     case 3 -> 46;
                     case 4 -> 72;
                     case 5 -> 28;
                     default -> 104;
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
               b = new String[3];
               break pxClinit;
            }

            var1 = var2.charAt(var0);
         }
      }
      }

      private static String a(int var0, int var1) { int var5 = 0; // PX-FIX hoist
short var4 = (short)0; // PX-FIX hoist

         int var2 = (var0 ^ -22381) & 65535;
         if (b[var2] == null) {
            char[] var3 = a[var2].toCharArray();

             var4 = switch (var3[0] & 0xFF) {
               case 0 -> 135;
               case 1 -> 25;
               case 2 -> 113;
               case 3 -> 146;
               case 4 -> 165;
               case 5 -> 178;
               case 6 -> 172;
               case 7 -> 55;
               case 8 -> 26;
               case 9 -> 97;
               case 10 -> 127;
               case 11 -> 102;
               case 12 -> 50;
               case 13 -> 207;
               case 14 -> 35;
               case 15 -> 62;
               case 16 -> 177;
               case 17 -> 240;
               case 18 -> 49;
               case 19 -> 45;
               case 20 -> 82;
               case 21 -> 123;
               case 22 -> 3;
               case 23 -> 73;
               case 24 -> 20;
               case 25 -> 93;
               case 26 -> 140;
               case 27 -> 228;
               case 28 -> 94;
               case 29 -> 194;
               case 30 -> 108;
               case 31 -> 244;
               case 32 -> 85;
               case 33 -> 38;
               case 34 -> 65;
               case 35 -> 67;
               case 36 -> 27;
               case 37 -> 7;
               case 38 -> 241;
               case 39 -> 187;
               case 40 -> 129;
               case 41 -> 239;
               case 42 -> 14;
               case 43 -> 195;
               case 44 -> 212;
               case 45 -> 141;
               case 46 -> 76;
               case 47 -> 196;
               case 48 -> 223;
               case 49 -> 6;
               case 50 -> 105;
               case 51 -> 131;
               case 52 -> 23;
               case 53 -> 68;
               case 54 -> 104;
               case 55 -> 203;
               case 56 -> 171;
               case 57 -> 128;
               case 58 -> 32;
               case 59 -> 229;
               case 60 -> 134;
               case 61 -> 119;
               case 62 -> 175;
               case 63 -> 39;
               case 64 -> 181;
               case 65 -> 90;
               case 66 -> 200;
               case 67 -> 170;
               case 68 -> 232;
               case 69 -> 64;
               case 70 -> 211;
               case 71 -> 174;
               case 72 -> 11;
               case 73 -> 13;
               case 74 -> 215;
               case 75 -> 15;
               case 76 -> 209;
               case 77 -> 70;
               case 78 -> 9;
               case 79 -> 77;
               case 80 -> 126;
               case 81 -> 33;
               case 82 -> 72;
               case 83 -> 147;
               case 84 -> 246;
               case 85 -> 183;
               case 86 -> 130;
               case 87 -> 75;
               case 88 -> 158;
               case 89 -> 69;
               case 90 -> 145;
               case 91 -> 18;
               case 92 -> 52;
               case 93 -> 210;
               case 94 -> 208;
               case 95 -> 78;
               case 96 -> 88;
               case 97 -> 43;
               case 98 -> 80;
               case 99 -> 24;
               case 100 -> 125;
               case 101 -> 47;
               case 102 -> 188;
               case 103 -> 249;
               case 104 -> 205;
               case 105 -> 182;
               case 106 -> 255;
               case 107 -> 150;
               case 108 -> 176;
               case 109 -> 19;
               case 110 -> 118;
               case 111 -> 247;
               case 112 -> 224;
               case 113 -> 51;
               case 114 -> 252;
               case 115 -> 89;
               case 116 -> 214;
               case 117 -> 192;
               case 118 -> 233;
               case 119 -> 92;
               case 120 -> 0;
               case 121 -> 41;
               case 122 -> 173;
               case 123 -> 204;
               case 124 -> 8;
               case 125 -> 31;
               case 126 -> 206;
               case 127 -> 12;
               case 128 -> 79;
               case 129 -> 100;
               case 130 -> 91;
               case 131 -> 162;
               case 132 -> 197;
               case 133 -> 2;
               case 134 -> 234;
               case 135 -> 231;
               case 136 -> 198;
               case 137 -> 222;
               case 138 -> 57;
               case 139 -> 154;
               case 140 -> 166;
               case 141 -> 34;
               case 142 -> 116;
               case 143 -> 242;
               case 144 -> 71;
               case 145 -> 142;
               case 146 -> 81;
               case 147 -> 143;
               case 148 -> 117;
               case 149 -> 83;
               case 150 -> 138;
               case 151 -> 56;
               case 152 -> 151;
               case 153 -> 53;
               case 154 -> 144;
               case 155 -> 168;
               case 156 -> 248;
               case 157 -> 189;
               case 158 -> 101;
               case 159 -> 133;
               case 160 -> 185;
               case 161 -> 36;
               case 162 -> 167;
               case 163 -> 227;
               case 164 -> 86;
               case 165 -> 54;
               case 166 -> 21;
               case 167 -> 96;
               case 168 -> 10;
               case 169 -> 124;
               case 170 -> 48;
               case 171 -> 60;
               case 172 -> 216;
               case 173 -> 109;
               case 174 -> 137;
               case 175 -> 193;
               case 176 -> 184;
               case 177 -> 95;
               case 178 -> 156;
               case 179 -> 99;
               case 180 -> 74;
               case 181 -> 17;
               case 182 -> 164;
               case 183 -> 218;
               case 184 -> 114;
               case 185 -> 169;
               case 186 -> 238;
               case 187 -> 213;
               case 188 -> 110;
               case 189 -> 28;
               case 190 -> 226;
               case 191 -> 63;
               case 192 -> 236;
               case 193 -> 42;
               case 194 -> 16;
               case 195 -> 5;
               case 196 -> 180;
               case 197 -> 98;
               case 198 -> 221;
               case 199 -> 122;
               case 200 -> 190;
               case 201 -> 217;
               case 202 -> 66;
               case 203 -> 111;
               case 204 -> 107;
               case 205 -> 155;
               case 206 -> 152;
               case 207 -> 139;
               case 208 -> 251;
               case 209 -> 199;
               case 210 -> 153;
               case 211 -> 84;
               case 212 -> 58;
               case 213 -> 201;
               case 214 -> 30;
               case 215 -> 250;
               case 216 -> 235;
               case 217 -> 253;
               case 218 -> 1;
               case 219 -> 219;
               case 220 -> 120;
               case 221 -> 191;
               case 222 -> 112;
               case 223 -> 136;
               case 224 -> 186;
               case 225 -> 4;
               case 226 -> 40;
               case 227 -> 103;
               case 228 -> 115;
               case 229 -> 46;
               case 230 -> 202;
               case 231 -> 59;
               case 232 -> 22;
               case 233 -> 179;
               case 234 -> 121;
               case 235 -> 245;
               case 236 -> 29;
               case 237 -> 237;
               case 238 -> 161;
               case 239 -> 220;
               case 240 -> 163;
               case 241 -> 132;
               case 242 -> 230;
               case 243 -> 106;
               case 244 -> 148;
               case 245 -> 61;
               case 246 -> 157;
               case 247 -> 44;
               case 248 -> 254;
               case 249 -> 149;
               case 250 -> 159;
               case 251 -> 225;
               case 252 -> 37;
               case 253 -> 243;
               case 254 -> 87;
               default -> 160;
            };
             var5 = (var1 & 0xFF) - var4;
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

   static final class llIIlllIIllIlllllllIllIlIIIIllllllIlIlIIllllllIllllIIIIlIIIlllllIlllIlIIlIlIllIIIlIIl extends kotlin.jvm.internal.FunctionReferenceImpl implements Function1 {
      private static String[] a;
      private static String[] b;

      llIIlllIIllIlllllllIllIlIIIIllllllIlIlIIllllllIllllIIIIlIIIlllllIlllIlIIlIlIllIIIlIIl(Object var1) {
         super(1, var1, IIlIIllIlIlllllIIIllllllIlIlIlIIIIllIlIIIlIllIIIllIllIlllIlIIIlllIllIIlIIIIIIIllllIIl.class, "handleDwarvenCommissionStuck", "handleDwarvenCommissionStuck(Lme/octo/client/IIllIlIIlIIlIllIIlllllllIlllIIlIIllllIlIlIllIlllIIllIIllIlIlllIllIIIlIlIllIlIllllllll;)V", 0);
      }

      public final void a(IIllIlIIlIIlIllIIlllllllIlllIIlIIllllIlIlIllIlllIIllIIllIlIlllIllIIIlIlIllIlIllllllll var1) {
         Intrinsics.checkNotNullParameter(var1, "p0");
         IIlIIllIlIlllllIIIllllllIlIlIlIIIIllIlIIIlIllIIIllIllIlllIlIIIlllIllIIlIIIIIIIllllIIl.a((IIlIIllIlIlllllIIIllllllIlIlIlIIIIllIlIIIlIllIIIllIllIlllIlIIIlllIllIIlIIIIIIIllllIIl)this.receiver, var1);
      }

      @Override
      public Object invoke(Object var1) {
         this.a((IIllIlIIlIIlIllIIlllllllIlllIIlIIllllIlIlIllIlllIIllIIllIlIlllIllIIIlIlIllIlIllllllll)var1);
         return Unit.INSTANCE;
      }

      // $VF: Irreducible bytecode was duplicated to produce valid code
      static {
      pxClinit: { String[] var5 = null; // PX-FIX hoist
      int var4 = 0; // PX-FIX hoist
      int var10004 = 0; // PX-FIX hoist
      char[] var10003 = null; // PX-FIX hoist
      // PX-FIX
          var5 = new String[3];
         int var3 = 0;
         String var2 = "|?øPà/\u0084\fÑ\u0016\u009f«\u008dÂ*òÖiY²bs\u008aÃ\u0018\u00042\r6\u0007úÞ\u0080Õ\u0084\u001b\u001cÊüÏQ@WY\u001a\u0006ðd/s\u0084;¦[Uþñ\u001aÏÑa:\u001d\u001cÂrKóLëS\u009d\u009b\u0085ë\u0014i}ÍßªFUxÔnÏÞÅÛ\b `Ð:&ãQ\u0083Ê\u0000o½l\u0007Ö\u0081\u000e#ýd*ò¥\u000b§xÑ>Å¦íÇ\u0081Ý\u0080aqÝ=QÇ\u001d\u001cÎ¨®¢*qÝÇúoú\u0084!'¿Ndþ\u000f@¨-Ó\b3}W\"\u0002Â?";
          var4 = "|?øPà/\u0084\fÑ\u0016\u009f«\u008dÂ*òÖiY²bs\u008aÃ\u0018\u00042\r6\u0007úÞ\u0080Õ\u0084\u001b\u001cÊüÏQ@WY\u001a\u0006ðd/s\u0084;¦[Uþñ\u001aÏÑa:\u001d\u001cÂrKóLëS\u009d\u009b\u0085ë\u0014i}ÍßªFUxÔnÏÞÅÛ\b `Ð:&ãQ\u0083Ê\u0000o½l\u0007Ö\u0081\u000e#ýd*ò¥\u000b§xÑ>Å¦íÇ\u0081Ý\u0080aqÝ=QÇ\u001d\u001cÎ¨®¢*qÝÇúoú\u0084!'¿Ndþ\u000f@¨-Ó\b3}W\"\u0002Â?"
            .length();
         char var1 = 133;
         int var0 = -1;

         while (true) {
            char[] var10002;
            label38: {
                var10003 = var2.substring(++var0, var0 + var1).toCharArray();
                var10004 = var10003.length;
               int var6 = 0;
               byte var13 = 103;
               var10002 = var10003;
               int var8 = var10004;
               byte var16;
               char[] var10005;
               int var10006;
               if (var10004 <= 1) {
                  var10005 = var10003;
                  var16 = 103;
                  var10006 = var6;
               } else {
                  var13 = 103;
                  var8 = var10004;
                  if (var10004 <= var6) {
                     break label38;
                  }

                  var10005 = var10003;
                  var16 = 103;
                  var10006 = var6;
               }

               while (true) {
                  var10005[var10006] = (char)(var10005[var10006] ^ var16 ^ switch (var6 % 7) {
                     case 0 -> 92;
                     case 1 -> 97;
                     case 2 -> 124;
                     case 3 -> 57;
                     case 4 -> 52;
                     case 5 -> 4;
                     default -> 48;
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
               b = new String[3];
               break pxClinit; // PX-FIX
            }

            var1 = var2.charAt(var0);
         }
      } // PX-FIX end pxClinit
      }

      private static String a(int var0, int var1) {
         int var2 = (var0 ^ 22326) & 65535;
         if (b[var2] == null) {
            char[] var3 = a[var2].toCharArray();

            short var4 = switch (var3[0] & 0xFF) {
               case 0 -> 71;
               case 1 -> 13;
               case 2 -> 164;
               case 3 -> 75;
               case 4 -> 100;
               case 5 -> 41;
               case 6 -> 191;
               case 7 -> 92;
               case 8 -> 182;
               case 9 -> 39;
               case 10 -> 101;
               case 11 -> 215;
               case 12 -> 174;
               case 13 -> 142;
               case 14 -> 125;
               case 15 -> 82;
               case 16 -> 123;
               case 17 -> 72;
               case 18 -> 136;
               case 19 -> 209;
               case 20 -> 163;
               case 21 -> 230;
               case 22 -> 38;
               case 23 -> 121;
               case 24 -> 175;
               case 25 -> 18;
               case 26 -> 84;
               case 27 -> 67;
               case 28 -> 17;
               case 29 -> 98;
               case 30 -> 138;
               case 31 -> 173;
               case 32 -> 145;
               case 33 -> 132;
               case 34 -> 242;
               case 35 -> 146;
               case 36 -> 33;
               case 37 -> 105;
               case 38 -> 46;
               case 39 -> 5;
               case 40 -> 62;
               case 41 -> 16;
               case 42 -> 168;
               case 43 -> 52;
               case 44 -> 44;
               case 45 -> 194;
               case 46 -> 243;
               case 47 -> 207;
               case 48 -> 26;
               case 49 -> 181;
               case 50 -> 246;
               case 51 -> 162;
               case 52 -> 119;
               case 53 -> 147;
               case 54 -> 130;
               case 55 -> 116;
               case 56 -> 188;
               case 57 -> 185;
               case 58 -> 122;
               case 59 -> 222;
               case 60 -> 154;
               case 61 -> 118;
               case 62 -> 88;
               case 63 -> 135;
               case 64 -> 187;
               case 65 -> 225;
               case 66 -> 224;
               case 67 -> 7;
               case 68 -> 79;
               case 69 -> 22;
               case 70 -> 203;
               case 71 -> 51;
               case 72 -> 201;
               case 73 -> 54;
               case 74 -> 150;
               case 75 -> 106;
               case 76 -> 120;
               case 77 -> 47;
               case 78 -> 139;
               case 79 -> 153;
               case 80 -> 78;
               case 81 -> 49;
               case 82 -> 192;
               case 83 -> 77;
               case 84 -> 2;
               case 85 -> 200;
               case 86 -> 124;
               case 87 -> 97;
               case 88 -> 165;
               case 89 -> 107;
               case 90 -> 218;
               case 91 -> 9;
               case 92 -> 161;
               case 93 -> 202;
               case 94 -> 226;
               case 95 -> 87;
               case 96 -> 255;
               case 97 -> 180;
               case 98 -> 134;
               case 99 -> 53;
               case 100 -> 43;
               case 101 -> 23;
               case 102 -> 213;
               case 103 -> 94;
               case 104 -> 144;
               case 105 -> 74;
               case 106 -> 228;
               case 107 -> 219;
               case 108 -> 170;
               case 109 -> 50;
               case 110 -> 254;
               case 111 -> 206;
               case 112 -> 85;
               case 113 -> 247;
               case 114 -> 103;
               case 115 -> 156;
               case 116 -> 211;
               case 117 -> 152;
               case 118 -> 199;
               case 119 -> 155;
               case 120 -> 234;
               case 121 -> 220;
               case 122 -> 86;
               case 123 -> 34;
               case 124 -> 3;
               case 125 -> 166;
               case 126 -> 90;
               case 127 -> 29;
               case 128 -> 32;
               case 129 -> 184;
               case 130 -> 129;
               case 131 -> 159;
               case 132 -> 27;
               case 133 -> 63;
               case 134 -> 61;
               case 135 -> 104;
               case 136 -> 60;
               case 137 -> 57;
               case 138 -> 36;
               case 139 -> 140;
               case 140 -> 99;
               case 141 -> 80;
               case 142 -> 198;
               case 143 -> 231;
               case 144 -> 40;
               case 145 -> 6;
               case 146 -> 112;
               case 147 -> 214;
               case 148 -> 190;
               case 149 -> 177;
               case 150 -> 66;
               case 151 -> 137;
               case 152 -> 91;
               case 153 -> 126;
               case 154 -> 20;
               case 155 -> 19;
               case 156 -> 108;
               case 157 -> 241;
               case 158 -> 113;
               case 159 -> 30;
               case 160 -> 240;
               case 161 -> 179;
               case 162 -> 114;
               case 163 -> 148;
               case 164 -> 171;
               case 165 -> 158;
               case 166 -> 251;
               case 167 -> 55;
               case 168 -> 117;
               case 169 -> 172;
               case 170 -> 252;
               case 171 -> 68;
               case 172 -> 189;
               case 173 -> 1;
               case 174 -> 59;
               case 175 -> 4;
               case 176 -> 235;
               case 177 -> 160;
               case 178 -> 237;
               case 179 -> 83;
               case 180 -> 167;
               case 181 -> 64;
               case 182 -> 31;
               case 183 -> 249;
               case 184 -> 197;
               case 185 -> 89;
               case 186 -> 25;
               case 187 -> 56;
               case 188 -> 248;
               case 189 -> 193;
               case 190 -> 195;
               case 191 -> 115;
               case 192 -> 245;
               case 193 -> 141;
               case 194 -> 24;
               case 195 -> 238;
               case 196 -> 70;
               case 197 -> 111;
               case 198 -> 221;
               case 199 -> 229;
               case 200 -> 233;
               case 201 -> 14;
               case 202 -> 21;
               case 203 -> 95;
               case 204 -> 212;
               case 205 -> 35;
               case 206 -> 169;
               case 207 -> 45;
               case 208 -> 127;
               case 209 -> 42;
               case 210 -> 232;
               case 211 -> 8;
               case 212 -> 76;
               case 213 -> 128;
               case 214 -> 69;
               case 215 -> 48;
               case 216 -> 37;
               case 217 -> 109;
               case 218 -> 183;
               case 219 -> 236;
               case 220 -> 208;
               case 221 -> 0;
               case 222 -> 217;
               case 223 -> 12;
               case 224 -> 151;
               case 225 -> 96;
               case 226 -> 143;
               case 227 -> 253;
               case 228 -> 210;
               case 229 -> 178;
               case 230 -> 204;
               case 231 -> 239;
               case 232 -> 81;
               case 233 -> 15;
               case 234 -> 73;
               case 235 -> 131;
               case 236 -> 196;
               case 237 -> 223;
               case 238 -> 28;
               case 239 -> 133;
               case 240 -> 10;
               case 241 -> 205;
               case 242 -> 58;
               case 243 -> 93;
               case 244 -> 216;
               case 245 -> 110;
               case 246 -> 244;
               case 247 -> 227;
               case 248 -> 186;
               case 249 -> 149;
               case 250 -> 11;
               case 251 -> 65;
               case 252 -> 102;
               case 253 -> 176;
               case 254 -> 250;
               default -> 157;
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

   static final class IllIIlIIIIlIIIlIlIlllllIIIIlllllIlIllIllIIllIIlllIllllIIIlIIIllIIlIIIIllIlIlIIIlllIll extends kotlin.jvm.internal.FunctionReferenceImpl implements Function1 {
      private static String[] a;
      private static String[] b;

      IllIIlIIIIlIIIlIlIlllllIIIIlllllIlIllIllIIllIIlllIllllIIIlIIIllIIlIIIIllIlIlIIIlllIll(Object var1) {
         super(1, var1, IIlIIllIlIlllllIIIllllllIlIlIlIIIIllIlIIIlIllIIIllIllIlllIlIIIlllIllIIlIIIIIIIllllIIl.class, "handleDwarvenCommissionStuck", "handleDwarvenCommissionStuck(Lme/octo/client/IIllIlIIlIIlIllIIlllllllIlllIIlIIllllIlIlIllIlllIIllIIllIlIlllIllIIIlIlIllIlIllllllll;)V", 0);
      }

      public final void a(IIllIlIIlIIlIllIIlllllllIlllIIlIIllllIlIlIllIlllIIllIIllIlIlllIllIIIlIlIllIlIllllllll var1) {
         Intrinsics.checkNotNullParameter(var1, "p0");
         IIlIIllIlIlllllIIIllllllIlIlIlIIIIllIlIIIlIllIIIllIllIlllIlIIIlllIllIIlIIIIIIIllllIIl.a((IIlIIllIlIlllllIIIllllllIlIlIlIIIIllIlIIIlIllIIIllIllIlllIlIIIlllIllIIlIIIIIIIllllIIl)this.receiver, var1);
      }

      @Override
      public Object invoke(Object var1) {
         this.a((IIllIlIIlIIlIllIIlllllllIlllIIlIIllllIlIlIllIlllIIllIIllIlIlllIllIIIlIlIllIlIllllllll)var1);
         return Unit.INSTANCE;
      }

      // $VF: Irreducible bytecode was duplicated to produce valid code
      static {
      pxClinit: { String[] var5 = null; // PX-FIX hoist
      int var4 = 0; // PX-FIX hoist
      int var10004 = 0; // PX-FIX hoist
      char[] var10003 = null; // PX-FIX hoist
      // PX-FIX
          var5 = new String[3];
         int var3 = 0;
         String var2 = "2Z*\u0083\u009c\u009b7j+Á¿wGe\u0083\u008aø\u0019ºr\"\u009b\u000eÅ÷â\u0001í\u0002Óé\u0085\u007f'\u0083,©n\u0091Ôÿ\u0016%\u008d\u0014:éaµd\u0013Ý\u0017n¨{#5\u009b\u0017óÈYXÒËò(^·ËFyM¢t¿ÜbñA1Åhñ\u0017qK\u0085 Zéõó³Õ\u009bP\u001f\u0091\b\u009b+\u001f\u008fªO?ÁèTvæU\u0012&Ì)×Iàç\u0090Wÿ%¶¾¼~\u0098£x=\u0094è\u001e¶.\u0019©9û\u008eñ½pÛ1\u0090+\u001d\u0088í}§Dx¢â¾0\u001b¨h";
          var4 = "2Z*\u0083\u009c\u009b7j+Á¿wGe\u0083\u008aø\u0019ºr\"\u009b\u000eÅ÷â\u0001í\u0002Óé\u0085\u007f'\u0083,©n\u0091Ôÿ\u0016%\u008d\u0014:éaµd\u0013Ý\u0017n¨{#5\u009b\u0017óÈYXÒËò(^·ËFyM¢t¿ÜbñA1Åhñ\u0017qK\u0085 Zéõó³Õ\u009bP\u001f\u0091\b\u009b+\u001f\u008fªO?ÁèTvæU\u0012&Ì)×Iàç\u0090Wÿ%¶¾¼~\u0098£x=\u0094è\u001e¶.\u0019©9û\u008eñ½pÛ1\u0090+\u001d\u0088í}§Dx¢â¾0\u001b¨h"
            .length();
         char var1 = 28;
         int var0 = -1;

         while (true) {
            char[] var10002;
            label38: {
                var10003 = var2.substring(++var0, var0 + var1).toCharArray();
                var10004 = var10003.length;
               int var6 = 0;
               byte var13 = 77;
               var10002 = var10003;
               int var8 = var10004;
               byte var16;
               char[] var10005;
               int var10006;
               if (var10004 <= 1) {
                  var10005 = var10003;
                  var16 = 77;
                  var10006 = var6;
               } else {
                  var13 = 77;
                  var8 = var10004;
                  if (var10004 <= var6) {
                     break label38;
                  }

                  var10005 = var10003;
                  var16 = 77;
                  var10006 = var6;
               }

               while (true) {
                  var10005[var10006] = (char)(var10005[var10006] ^ var16 ^ switch (var6 % 7) {
                     case 0 -> 39;
                     case 1 -> 64;
                     case 2 -> 103;
                     case 3 -> 13;
                     case 4 -> 30;
                     case 5 -> 35;
                     default -> 38;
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
               b = new String[3];
               break pxClinit; // PX-FIX
            }

            var1 = var2.charAt(var0);
         }
      } // PX-FIX end pxClinit
      }

      private static String a(int var0, int var1) {
         int var2 = (var0 ^ 32715) & 65535;
         if (b[var2] == null) {
            char[] var3 = a[var2].toCharArray();

            short var4 = switch (var3[0] & 0xFF) {
               case 0 -> 138;
               case 1 -> 200;
               case 2 -> 129;
               case 3 -> 100;
               case 4 -> 116;
               case 5 -> 204;
               case 6 -> 253;
               case 7 -> 184;
               case 8 -> 127;
               case 9 -> 78;
               case 10 -> 42;
               case 11 -> 32;
               case 12 -> 190;
               case 13 -> 43;
               case 14 -> 19;
               case 15 -> 20;
               case 16 -> 220;
               case 17 -> 187;
               case 18 -> 246;
               case 19 -> 118;
               case 20 -> 148;
               case 21 -> 60;
               case 22 -> 87;
               case 23 -> 62;
               case 24 -> 75;
               case 25 -> 126;
               case 26 -> 39;
               case 27 -> 27;
               case 28 -> 186;
               case 29 -> 219;
               case 30 -> 128;
               case 31 -> 188;
               case 32 -> 80;
               case 33 -> 9;
               case 34 -> 238;
               case 35 -> 202;
               case 36 -> 227;
               case 37 -> 115;
               case 38 -> 18;
               case 39 -> 12;
               case 40 -> 181;
               case 41 -> 149;
               case 42 -> 6;
               case 43 -> 51;
               case 44 -> 85;
               case 45 -> 29;
               case 46 -> 230;
               case 47 -> 222;
               case 48 -> 52;
               case 49 -> 135;
               case 50 -> 122;
               case 51 -> 150;
               case 52 -> 36;
               case 53 -> 40;
               case 54 -> 168;
               case 55 -> 109;
               case 56 -> 124;
               case 57 -> 156;
               case 58 -> 11;
               case 59 -> 197;
               case 60 -> 198;
               case 61 -> 169;
               case 62 -> 178;
               case 63 -> 225;
               case 64 -> 111;
               case 65 -> 72;
               case 66 -> 112;
               case 67 -> 142;
               case 68 -> 174;
               case 69 -> 177;
               case 70 -> 96;
               case 71 -> 213;
               case 72 -> 152;
               case 73 -> 164;
               case 74 -> 207;
               case 75 -> 108;
               case 76 -> 210;
               case 77 -> 131;
               case 78 -> 167;
               case 79 -> 155;
               case 80 -> 215;
               case 81 -> 119;
               case 82 -> 217;
               case 83 -> 125;
               case 84 -> 209;
               case 85 -> 95;
               case 86 -> 151;
               case 87 -> 231;
               case 88 -> 139;
               case 89 -> 106;
               case 90 -> 239;
               case 91 -> 92;
               case 92 -> 185;
               case 93 -> 89;
               case 94 -> 203;
               case 95 -> 82;
               case 96 -> 242;
               case 97 -> 101;
               case 98 -> 21;
               case 99 -> 41;
               case 100 -> 22;
               case 101 -> 241;
               case 102 -> 14;
               case 103 -> 68;
               case 104 -> 104;
               case 105 -> 28;
               case 106 -> 73;
               case 107 -> 1;
               case 108 -> 103;
               case 109 -> 65;
               case 110 -> 218;
               case 111 -> 221;
               case 112 -> 13;
               case 113 -> 205;
               case 114 -> 110;
               case 115 -> 120;
               case 116 -> 0;
               case 117 -> 79;
               case 118 -> 145;
               case 119 -> 199;
               case 120 -> 233;
               case 121 -> 245;
               case 122 -> 70;
               case 123 -> 77;
               case 124 -> 38;
               case 125 -> 67;
               case 126 -> 132;
               case 127 -> 71;
               case 128 -> 30;
               case 129 -> 47;
               case 130 -> 133;
               case 131 -> 46;
               case 132 -> 74;
               case 133 -> 157;
               case 134 -> 144;
               case 135 -> 81;
               case 136 -> 98;
               case 137 -> 15;
               case 138 -> 147;
               case 139 -> 35;
               case 140 -> 66;
               case 141 -> 113;
               case 142 -> 249;
               case 143 -> 136;
               case 144 -> 195;
               case 145 -> 59;
               case 146 -> 214;
               case 147 -> 172;
               case 148 -> 234;
               case 149 -> 194;
               case 150 -> 34;
               case 151 -> 86;
               case 152 -> 158;
               case 153 -> 180;
               case 154 -> 130;
               case 155 -> 84;
               case 156 -> 141;
               case 157 -> 206;
               case 158 -> 31;
               case 159 -> 37;
               case 160 -> 161;
               case 161 -> 232;
               case 162 -> 223;
               case 163 -> 170;
               case 164 -> 216;
               case 165 -> 243;
               case 166 -> 159;
               case 167 -> 57;
               case 168 -> 25;
               case 169 -> 7;
               case 170 -> 143;
               case 171 -> 153;
               case 172 -> 196;
               case 173 -> 134;
               case 174 -> 247;
               case 175 -> 16;
               case 176 -> 48;
               case 177 -> 137;
               case 178 -> 91;
               case 179 -> 244;
               case 180 -> 44;
               case 181 -> 224;
               case 182 -> 53;
               case 183 -> 83;
               case 184 -> 64;
               case 185 -> 254;
               case 186 -> 248;
               case 187 -> 55;
               case 188 -> 33;
               case 189 -> 117;
               case 190 -> 173;
               case 191 -> 26;
               case 192 -> 3;
               case 193 -> 49;
               case 194 -> 192;
               case 195 -> 121;
               case 196 -> 24;
               case 197 -> 235;
               case 198 -> 45;
               case 199 -> 140;
               case 200 -> 93;
               case 201 -> 237;
               case 202 -> 97;
               case 203 -> 105;
               case 204 -> 88;
               case 205 -> 56;
               case 206 -> 229;
               case 207 -> 162;
               case 208 -> 179;
               case 209 -> 76;
               case 210 -> 4;
               case 211 -> 23;
               case 212 -> 228;
               case 213 -> 191;
               case 214 -> 2;
               case 215 -> 240;
               case 216 -> 212;
               case 217 -> 193;
               case 218 -> 58;
               case 219 -> 17;
               case 220 -> 201;
               case 221 -> 107;
               case 222 -> 189;
               case 223 -> 94;
               case 224 -> 250;
               case 225 -> 5;
               case 226 -> 69;
               case 227 -> 236;
               case 228 -> 63;
               case 229 -> 171;
               case 230 -> 176;
               case 231 -> 252;
               case 232 -> 160;
               case 233 -> 251;
               case 234 -> 208;
               case 235 -> 226;
               case 236 -> 182;
               case 237 -> 10;
               case 238 -> 114;
               case 239 -> 175;
               case 240 -> 165;
               case 241 -> 102;
               case 242 -> 183;
               case 243 -> 99;
               case 244 -> 255;
               case 245 -> 166;
               case 246 -> 123;
               case 247 -> 154;
               case 248 -> 163;
               case 249 -> 8;
               case 250 -> 61;
               case 251 -> 211;
               case 252 -> 90;
               case 253 -> 50;
               case 254 -> 146;
               default -> 54;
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

   public static final class IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll {
      private IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll() {
         super();
      }

      @NotNull
      public final IIlIIllIlIlllllIIIllllllIlIlIlIIIIllIlIIIlIllIIIllIllIlllIlIIIlllIllIIlIIIIIIIllllIIl a() {
         return IIlIIllIlIlllllIIIllllllIlIlIlIIIIllIlIIIlIllIIIllIllIlllIlIIIlllIllIIlIIIIIIIllllIIl.bI();
      }

      @NotNull
      public final List<String> b() {
         return IIlIIllIlIlllllIIIllllllIlIlIlIIIIllIlIIIlIllIIIllIllIlllIlIIIlllIllIIlIIIIIIIllllIIl.bJ();
      }

      @NotNull
      public final List<String> c() {
         return IIlIIllIlIlllllIIIllllllIlIlIlIIIIllIlIIIlIllIIIllIllIlllIlIIIlllIllIIlIIIIIIIllllIIl.bK();
      }

      @NotNull
      public final List<String> d() {
         return IIlIIllIlIlllllIIIllllllIlIlIlIIIIllIlIIIlIllIIIllIllIlllIlIIIlllIllIIlIIIIIIIllllIIl.bL();
      }

      @NotNull
      public final List<String> e() {
         return IIlIIllIlIlllllIIIllllllIlIlIlIIIIllIlIIIlIllIIIllIllIlllIlIIIlllIllIIlIIIIIIIllllIIl.bM();
      }

      public IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll(kotlin.jvm.internal.DefaultConstructorMarker px) {
         this();
      }
   }

   private static final class IIlllIlIIIlllllllIIlllllIIIlIIllIIlllIlllllIIlIllllIIlllIIllllIIlIlIllllIllIlllllIlll {
      private final int IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl;
      private final int lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII;
      private final boolean IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl;
      private static String[] a;
      private static String[] b;

      public IIlllIlIIIlllllllIIlllllIIIlIIllIIlllIlllllIIlIllllIIlllIIllllIIlIlIllllIllIlllllIlll(int var1, int var2, boolean var3) {
         this.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl = var1;
         this.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII = var2;
         this.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl = var3;
      }

      public final int a() {
         return this.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl;
      }

      public final int b() {
         return this.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII;
      }

      public final boolean c() {
         return this.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl;
      }

      public final int d() {
         return this.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl;
      }

      public final int e() {
         return this.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII;
      }

      public final boolean f() {
         return this.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl;
      }

      @NotNull
      public final IIlIIllIlIlllllIIIllllllIlIlIlIIIIllIlIIIlIllIIIllIllIlllIlIIIlllIllIIlIIIIIIIllllIIl.IIlllIlIIIlllllllIIlllllIIIlIIllIIlllIlllllIIlIllllIIlllIIllllIIlIlIllllIllIlllllIlll a(
         int var1, int var2, boolean var3
      ) {
         return new IIlIIllIlIlllllIIIllllllIlIlIlIIIIllIlIIIlIllIIIllIllIlllIlIIIlllIllIIlIIIIIIIllllIIl.IIlllIlIIIlllllllIIlllllIIIlIIllIIlllIlllllIIlIllllIIlllIIllllIIlIlIllllIllIlllllIlll(
            var1, var2, var3
         );
      }

      @NotNull
      @Override
      public String toString() { short var10005 = (short)0; // PX-FIX hoist
         short var10004 = (short)0; // PX-FIX hoist
         short var10003 = (short)0; // PX-FIX hoist
        
         short var10000 = -32356;
         boolean var1 = this.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl;
         int var2 = this.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII;
         int var3 = this.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl;
         short var10001 = 10210;
         short var10002 = -32353;
          var10003 = -16667;
          var10004 = -32355;
          var10005 = -23457;
         return "MiningProgress(minedBlocks=" + var3 + ", commissionsCompleted=" + var2 + ", commissionDone=" + var1 + ")";
      }

      @Override
      public int hashCode() {
         int var1 = Integer.hashCode(this.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl);
         var1 = var1 * 31 + Integer.hashCode(this.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII);
         return var1 * 31 + Boolean.hashCode(this.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl);
      }

      @Override
      public boolean equals(@Nullable Object var1) { int var4 = 0; // PX-FIX hoist
        
         int var2 = me.octo.client.llIIllIlIIIIllIIlIIIlIllIllIllIIIllllIIlIIlIlIllIIllIIlIlIIIllllllllIIIIllIIlIIlIlIll.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.d();
         Object var10000 = this;
         if (var2 == 0) {
            if (this == var1) {
               return true;
            }

            var10000 = var1;
         }

         if (var2 == 0) {
            if (!(
               var10000 instanceof IIlIIllIlIlllllIIIllllllIlIlIlIIIIllIlIIIlIllIIIllIllIlllIlIIIlllIllIIlIIIIIIIllllIIl.IIlllIlIIIlllllllIIlllllIIIlIIllIIlllIlllllIIlIllllIIlllIIllllIIlIlIllllIllIlllllIlll
            )) {
               return false;
            }

            var10000 = var1;
         }

         IIlIIllIlIlllllIIIllllllIlIlIlIIIIllIlIIIlIllIIIllIllIlllIlIIIlllIllIIlIIIIIIIllllIIl.IIlllIlIIIlllllllIIlllllIIIlIIllIIlllIlllllIIlIllllIIlllIIllllIIlIlIllllIllIlllllIlll var3 = (IIlIIllIlIlllllIIIllllllIlIlIlIIIIllIlIIIlIllIIIllIllIlllIlIIIlllIllIIlIIIIIIIllllIIl.IIlllIlIIIlllllllIIlllllIIIlIIllIIlllIlllllIIlIllllIIlllIIllllIIlIlIllllIllIlllllIlll)var10000;
          var4 = this.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl;
         int var10001 = var3.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl;
         if (var2 == 0) {
            if (this.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl
               != var3.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl) {
               return false;
            }

            var4 = this.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII;
            var10001 = var3.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII;
         }

         if (var2 == 0) {
            if (var4 != var10001) {
               return false;
            }

            var4 = ((this.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl) ? 1 : 0);
            if (var2 != 0) {
               return this.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl;
            }

            var10001 = ((var3.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl) ? 1 : 0);
         }

         return !(var4 != var10001);
      }

      // $VF: Irreducible bytecode was duplicated to produce valid code
      static { String[] var5 = null; // PX-FIX hoist
         int var4 = 0; // PX-FIX hoist
         int var10004 = 0; // PX-FIX hoist
         char[] var10003 = null; // PX-FIX hoist
        
   pxClinit: {
          var5 = new String[3];
         int var3 = 0;
         String var2 = "³\u00ad\u0083\u008a*ò==7ìà\u008f\u0096ì Ýµ\u001bV`\u007fU\u001aÅa\u0091¾VS\u001cièÈÊb\u0083Uûð+ÜØ\u0006_·\u0017}\u0003Z_\u0011HZjÛ\u0006}Ò\u0012kà\u008cÑI\u0019ð^P\u0098";
          var4 = "³\u00ad\u0083\u008a*ò==7ìà\u008f\u0096ì Ýµ\u001bV`\u007fU\u001aÅa\u0091¾VS\u001cièÈÊb\u0083Uûð+ÜØ\u0006_·\u0017}\u0003Z_\u0011HZjÛ\u0006}Ò\u0012kà\u008cÑI\u0019ð^P\u0098"
            .length();
         char var1 = 17;
         int var0 = -1;

         while (true) {
            char[] var10002;
            label38: {
                var10003 = var2.substring(++var0, var0 + var1).toCharArray();
                var10004 = var10003.length;
               int var6 = 0;
               byte var13 = 49;
               var10002 = var10003;
               int var8 = var10004;
               byte var16;
               char[] var10005;
               int var10006;
               if (var10004 <= 1) {
                  var10005 = var10003;
                  var16 = 49;
                  var10006 = var6;
               } else {
                  var13 = 49;
                  var8 = var10004;
                  if (var10004 <= var6) {
                     break label38;
                  }

                  var10005 = var10003;
                  var16 = 49;
                  var10006 = var6;
               }

               while (true) {
                  var10005[var10006] = (char)(var10005[var10006] ^ var16 ^ switch (var6 % 7) {
                     case 0 -> 9;
                     case 1 -> 80;
                     case 2 -> 9;
                     case 3 -> 105;
                     case 4 -> 14;
                     case 5 -> 118;
                     default -> 7;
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
               b = new String[3];
               break pxClinit;
            }

            var1 = var2.charAt(var0);
         }
      }
}

      private static String a(int var0, int var1) { int var5 = 0; // PX-FIX hoist
         short var4 = (short)0; // PX-FIX hoist
        
         int var2 = (var0 ^ -32355) & 65535;
         if (b[var2] == null) {
            char[] var3 = a[var2].toCharArray();

             var4 = switch (var3[0] & 0xFF) {
               case 0 -> 236;
               case 1 -> 246;
               case 2 -> 105;
               case 3 -> 3;
               case 4 -> 7;
               case 5 -> 179;
               case 6 -> 232;
               case 7 -> 121;
               case 8 -> 137;
               case 9 -> 26;
               case 10 -> 123;
               case 11 -> 160;
               case 12 -> 1;
               case 13 -> 67;
               case 14 -> 209;
               case 15 -> 171;
               case 16 -> 141;
               case 17 -> 23;
               case 18 -> 72;
               case 19 -> 157;
               case 20 -> 80;
               case 21 -> 235;
               case 22 -> 247;
               case 23 -> 132;
               case 24 -> 108;
               case 25 -> 165;
               case 26 -> 20;
               case 27 -> 66;
               case 28 -> 249;
               case 29 -> 146;
               case 30 -> 102;
               case 31 -> 11;
               case 32 -> 47;
               case 33 -> 166;
               case 34 -> 39;
               case 35 -> 151;
               case 36 -> 188;
               case 37 -> 122;
               case 38 -> 212;
               case 39 -> 254;
               case 40 -> 89;
               case 41 -> 81;
               case 42 -> 41;
               case 43 -> 76;
               case 44 -> 5;
               case 45 -> 12;
               case 46 -> 226;
               case 47 -> 42;
               case 48 -> 30;
               case 49 -> 181;
               case 50 -> 140;
               case 51 -> 222;
               case 52 -> 206;
               case 53 -> 155;
               case 54 -> 205;
               case 55 -> 213;
               case 56 -> 36;
               case 57 -> 174;
               case 58 -> 95;
               case 59 -> 106;
               case 60 -> 88;
               case 61 -> 197;
               case 62 -> 223;
               case 63 -> 233;
               case 64 -> 27;
               case 65 -> 21;
               case 66 -> 114;
               case 67 -> 49;
               case 68 -> 230;
               case 69 -> 124;
               case 70 -> 211;
               case 71 -> 145;
               case 72 -> 6;
               case 73 -> 75;
               case 74 -> 84;
               case 75 -> 250;
               case 76 -> 240;
               case 77 -> 40;
               case 78 -> 18;
               case 79 -> 112;
               case 80 -> 244;
               case 81 -> 253;
               case 82 -> 65;
               case 83 -> 129;
               case 84 -> 62;
               case 85 -> 175;
               case 86 -> 32;
               case 87 -> 19;
               case 88 -> 252;
               case 89 -> 71;
               case 90 -> 193;
               case 91 -> 10;
               case 92 -> 243;
               case 93 -> 22;
               case 94 -> 195;
               case 95 -> 149;
               case 96 -> 219;
               case 97 -> 13;
               case 98 -> 16;
               case 99 -> 96;
               case 100 -> 135;
               case 101 -> 4;
               case 102 -> 28;
               case 103 -> 97;
               case 104 -> 225;
               case 105 -> 24;
               case 106 -> 52;
               case 107 -> 159;
               case 108 -> 162;
               case 109 -> 154;
               case 110 -> 191;
               case 111 -> 107;
               case 112 -> 215;
               case 113 -> 43;
               case 114 -> 163;
               case 115 -> 0;
               case 116 -> 228;
               case 117 -> 234;
               case 118 -> 17;
               case 119 -> 101;
               case 120 -> 54;
               case 121 -> 239;
               case 122 -> 152;
               case 123 -> 200;
               case 124 -> 87;
               case 125 -> 251;
               case 126 -> 237;
               case 127 -> 187;
               case 128 -> 138;
               case 129 -> 164;
               case 130 -> 248;
               case 131 -> 161;
               case 132 -> 199;
               case 133 -> 119;
               case 134 -> 180;
               case 135 -> 85;
               case 136 -> 134;
               case 137 -> 142;
               case 138 -> 202;
               case 139 -> 184;
               case 140 -> 131;
               case 141 -> 117;
               case 142 -> 204;
               case 143 -> 73;
               case 144 -> 201;
               case 145 -> 178;
               case 146 -> 150;
               case 147 -> 183;
               case 148 -> 60;
               case 149 -> 207;
               case 150 -> 46;
               case 151 -> 198;
               case 152 -> 64;
               case 153 -> 229;
               case 154 -> 168;
               case 155 -> 68;
               case 156 -> 153;
               case 157 -> 210;
               case 158 -> 156;
               case 159 -> 177;
               case 160 -> 91;
               case 161 -> 44;
               case 162 -> 8;
               case 163 -> 63;
               case 164 -> 190;
               case 165 -> 125;
               case 166 -> 147;
               case 167 -> 34;
               case 168 -> 148;
               case 169 -> 100;
               case 170 -> 130;
               case 171 -> 103;
               case 172 -> 15;
               case 173 -> 51;
               case 174 -> 133;
               case 175 -> 238;
               case 176 -> 79;
               case 177 -> 255;
               case 178 -> 245;
               case 179 -> 50;
               case 180 -> 78;
               case 181 -> 192;
               case 182 -> 167;
               case 183 -> 90;
               case 184 -> 116;
               case 185 -> 59;
               case 186 -> 218;
               case 187 -> 185;
               case 188 -> 53;
               case 189 -> 203;
               case 190 -> 194;
               case 191 -> 136;
               case 192 -> 61;
               case 193 -> 118;
               case 194 -> 93;
               case 195 -> 109;
               case 196 -> 242;
               case 197 -> 99;
               case 198 -> 170;
               case 199 -> 111;
               case 200 -> 31;
               case 201 -> 58;
               case 202 -> 172;
               case 203 -> 110;
               case 204 -> 9;
               case 205 -> 69;
               case 206 -> 139;
               case 207 -> 186;
               case 208 -> 70;
               case 209 -> 227;
               case 210 -> 126;
               case 211 -> 113;
               case 212 -> 143;
               case 213 -> 144;
               case 214 -> 48;
               case 215 -> 29;
               case 216 -> 128;
               case 217 -> 182;
               case 218 -> 2;
               case 219 -> 120;
               case 220 -> 241;
               case 221 -> 208;
               case 222 -> 216;
               case 223 -> 127;
               case 224 -> 224;
               case 225 -> 37;
               case 226 -> 214;
               case 227 -> 92;
               case 228 -> 189;
               case 229 -> 176;
               case 230 -> 82;
               case 231 -> 25;
               case 232 -> 217;
               case 233 -> 221;
               case 234 -> 169;
               case 235 -> 33;
               case 236 -> 83;
               case 237 -> 173;
               case 238 -> 86;
               case 239 -> 220;
               case 240 -> 38;
               case 241 -> 35;
               case 242 -> 196;
               case 243 -> 98;
               case 244 -> 77;
               case 245 -> 14;
               case 246 -> 45;
               case 247 -> 55;
               case 248 -> 115;
               case 249 -> 104;
               case 250 -> 94;
               case 251 -> 231;
               case 252 -> 158;
               case 253 -> 74;
               case 254 -> 57;
               default -> 56;
            };
             var5 = (var1 & 0xFF) - var4;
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

      public static IIlllIlIIIlllllllIIlllllIIIlIIllIIlllIlllllIIlIllllIIlllIIllllIIlIlIllllIllIlllllIlll a(IIlllIlIIIlllllllIIlllllIIIlIIllIIlllIlllllIIlIllllIIlllIIllllIIlIlIllllIllIlllllIlll var0, int var1, int var2, boolean var3, int var4, Object var5) {
         if (llIIllIlIIIIllIIlIIIlIllIllIllIIIllllIIlIIlIlIllIIllIIlIlIIIllllllllIIIIllIIlIIlIlIll.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.c() == 0) {
            return var0.a(var1, var2, (var4 & 1) != 0);
         }
         if ((var4 & 1) != 0) { var1 = var0.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl; }
         if ((var4 & 2) != 0) { var2 = var0.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII; }
         if ((var4 & 4) != 0) { var3 = var0.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl; }
         return var0.a(var1, var2, var3);
      }
   }

   private static final class IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI {
      @NotNull
      private final Object IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl;
      @NotNull
      private final Triple<Integer, Integer, Integer> lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII;
      private final int IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl;
      private final boolean lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI;
      private static String[] a;
      private static String[] b;

      public IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI(
         @NotNull Object var1, @NotNull Triple<Integer, Integer, Integer> var2, int var3, boolean var4
      ) {
         short var10001 = 14260;
         short var10002 = -6963;
         Intrinsics.checkNotNullParameter(var1, "botProgress");
         var10001 = 14263;
         var10002 = 11913;
         Intrinsics.checkNotNullParameter(var2, "playerPos");
         super();
         this.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl = var1;
         this.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII = var2;
         this.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl = var3;
         this.lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI = var4;
      }

      @NotNull
      public final Object a() {
         return this.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl;
      }

      @NotNull
      public final Triple<Integer, Integer, Integer> b() {
         return this.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII;
      }

      public final int c() {
         return this.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl;
      }

      public final boolean d() {
         return this.lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI;
      }

      @NotNull
      public final Object e() {
         return this.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl;
      }

      @NotNull
      public final Triple<Integer, Integer, Integer> f() {
         return this.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII;
      }

      public final int g() {
         return this.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl;
      }

      public final boolean h() {
         return this.lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI;
      }

      @NotNull
      public final IIlIIllIlIlllllIIIllllllIlIlIlIIIIllIlIIIlIllIIIllIllIlllIlIIIlllIllIIlIIIIIIIllllIIl.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI a(
         @NotNull Object var1, @NotNull Triple<Integer, Integer, Integer> var2, int var3, boolean var4
      ) {
         short var10001 = 14258;
         short var10002 = 18989;
         Intrinsics.checkNotNullParameter(var1, "botProgress");
         var10001 = 14256;
         var10002 = 7926;
         Intrinsics.checkNotNullParameter(var2, "playerPos");
         return new IIlIIllIlIlllllIIIllllllIlIlIlIIIIllIlIIIlIllIIIllIllIlllIlIIIlllIllIIlIIIIIIIllllIIl.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI(
            var1, var2, var3, var4
         );
      }

      @NotNull
      @Override
      public String toString() { Object var4 = null; // PX-FIX hoist
         short var10006 = (short)0; // PX-FIX hoist
         short var10005 = (short)0; // PX-FIX hoist
         short var10004 = (short)0; // PX-FIX hoist
         short var10003 = (short)0; // PX-FIX hoist
        
         short var10000 = 14257;
         boolean var1 = this.lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI;
         int var2 = this.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl;
         Triple var3 = this.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII;
          var4 = this.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl;
         short var10001 = 25388;
         short var10002 = 14262;
          var10003 = -636;
          var10004 = 14259;
          var10005 = -10627;
          var10006 = 14261;
         short var10007 = 8218;
         return "CombatProgress(botProgress=" + var4 + ", playerPos=" + var3 + ", commissionsCompleted=" + var2 + ", commissionDone=" + var1 + ")";
      }

      @Override
      public int hashCode() {
         int var1 = this.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.hashCode();
         var1 = var1 * 31 + this.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII.hashCode();
         var1 = var1 * 31 + Integer.hashCode(this.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl);
         return var1 * 31 + Boolean.hashCode(this.lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI);
      }

      @Override
      public boolean equals(@Nullable Object var1) { int var4 = 0; // PX-FIX hoist
        
         int var2 = me.octo.client.llIIllIlIIIIllIIlIIIlIllIllIllIIIllllIIlIIlIlIllIIllIIlIlIIIllllllllIIIIllIIlIIlIlIll.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.d();
         Object var10000 = this;
         if (var2 == 0) {
            if (this == var1) {
               return true;
            }

            var10000 = var1;
         }

         if (var2 == 0) {
            if (!(
               var10000 instanceof IIlIIllIlIlllllIIIllllllIlIlIlIIIIllIlIIIlIllIIIllIllIlllIlIIIlllIllIIlIIIIIIIllllIIl.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI
            )) {
               return false;
            }

            var10000 = var1;
         }

         IIlIIllIlIlllllIIIllllllIlIlIlIIIIllIlIIIlIllIIIllIllIlllIlIIIlllIllIIlIIIIIIIllllIIl.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI var3 = (IIlIIllIlIlllllIIIllllllIlIlIlIIIIllIlIIIlIllIIIllIllIlllIlIIIlllIllIIlIIIIIIIllllIIl.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI)var10000;
          var4 = ((Intrinsics.areEqual(
            this.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl,
            var3.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl
         )) ? 1 : 0);
         if (var2 == 0) {
            if (var4 == 0) {
               return false;
            }

            var4 = ((Intrinsics.areEqual(
               this.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII,
               var3.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII
            )) ? 1 : 0);
         }

         if (var2 == 0) {
            if (var4 == 0) {
               return false;
            }

            var4 = this.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl;
         }

         int var10001 = var3.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl;
         if (var2 == 0) {
            if (var4 != var3.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl) {
               return false;
            }

            var4 = ((this.lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI) ? 1 : 0);
            if (var2 != 0) {
               return this.lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI;
            }

            var10001 = ((var3.lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI) ? 1 : 0);
         }

         return !(var4 != var10001);
      }

      // $VF: Irreducible bytecode was duplicated to produce valid code
      static { String[] var5 = null; // PX-FIX hoist
         int var4 = 0; // PX-FIX hoist
         int var10004 = 0; // PX-FIX hoist
        
      char[] var20 = null; // PX-FIX
   pxClinit: {
          var5 = new String[8];
         int var3 = 0;
         String var2 = "á0ÎðU!tçæ\fvuú\u0088ä\u0092óæ¦b\u0093W\u0011¥Õ\u0093\u009f´\u0007xÃyá3²»ÝE\u001dÛ\u000bºÚàç0Ò\u001a:ìåI\u00175¨\u00810öò0}p6\u0012H¨®÷Òá\u0098\u0083\u009d\u009b½Æ\u000bç¿KKEG´\u00889³ó";
          var4 = "á0ÎðU!tçæ\fvuú\u0088ä\u0092óæ¦b\u0093W\u0011¥Õ\u0093\u009f´\u0007xÃyá3²»ÝE\u001dÛ\u000bºÚàç0Ò\u001a:ìåI\u00175¨\u00810öò0}p6\u0012H¨®÷Òá\u0098\u0083\u009d\u009b½Æ\u000bç¿KKEG´\u00889³ó"
            .length();
         char var1 = '\t';
         int var8 = -1;

         label52:
         while (true) {
            byte var10000 = 105;
            String var10001 = var2.substring(++var8, var8 + var1);
            byte var10002 = -1;

            while (true) {
               label47: {
                  char[] var24 = var10001.toCharArray();
                   var10004 = var24.length;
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
                        case 0 -> 55;
                        case 1 -> 65;
                        case 2 -> 79;
                        case 3 -> 2;
                        case 4 -> 9;
                        case 5 -> 31;
                        default -> 34;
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
                        b = new String[8];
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

                     var2 = "ÿü\u008fÊ/Ãd»#\u001a!Ò«|\u000bj\u0015¢\u000f\u001cH\u0093cª\u0096\u00902\tZ\u0018b.\u001b!f<\u007f";
                     var4 = "ÿü\u008fÊ/Ãd»#\u001a!Ò«|\u000bj\u0015¢\u000f\u001cH\u0093cª\u0096\u00902\tZ\u0018b.\u001b!f<\u007f".length();
                     var1 = 27;
                     var8 = -1;
               }

               var10000 = 28;
               var10001 = var2.substring(++var8, var8 + var1);
               var10002 = 0;
            }
         }
      }
}

      private static String a(int var0, int var1) { int var5 = 0; // PX-FIX hoist
         short var4 = (short)0; // PX-FIX hoist
        
         int var2 = (var0 ^ 14263) & 65535;
         if (b[var2] == null) {
            char[] var3 = a[var2].toCharArray();

             var4 = switch (var3[0] & 0xFF) {
               case 0 -> 200;
               case 1 -> 35;
               case 2 -> 90;
               case 3 -> 66;
               case 4 -> 232;
               case 5 -> 96;
               case 6 -> 107;
               case 7 -> 78;
               case 8 -> 156;
               case 9 -> 136;
               case 10 -> 154;
               case 11 -> 255;
               case 12 -> 176;
               case 13 -> 15;
               case 14 -> 120;
               case 15 -> 18;
               case 16 -> 185;
               case 17 -> 58;
               case 18 -> 155;
               case 19 -> 177;
               case 20 -> 97;
               case 21 -> 229;
               case 22 -> 191;
               case 23 -> 94;
               case 24 -> 59;
               case 25 -> 216;
               case 26 -> 163;
               case 27 -> 93;
               case 28 -> 235;
               case 29 -> 19;
               case 30 -> 210;
               case 31 -> 114;
               case 32 -> 99;
               case 33 -> 164;
               case 34 -> 198;
               case 35 -> 239;
               case 36 -> 197;
               case 37 -> 116;
               case 38 -> 143;
               case 39 -> 121;
               case 40 -> 128;
               case 41 -> 21;
               case 42 -> 244;
               case 43 -> 204;
               case 44 -> 205;
               case 45 -> 135;
               case 46 -> 1;
               case 47 -> 56;
               case 48 -> 75;
               case 49 -> 248;
               case 50 -> 207;
               case 51 -> 38;
               case 52 -> 247;
               case 53 -> 73;
               case 54 -> 10;
               case 55 -> 218;
               case 56 -> 89;
               case 57 -> 16;
               case 58 -> 166;
               case 59 -> 201;
               case 60 -> 111;
               case 61 -> 84;
               case 62 -> 50;
               case 63 -> 53;
               case 64 -> 159;
               case 65 -> 148;
               case 66 -> 83;
               case 67 -> 251;
               case 68 -> 147;
               case 69 -> 211;
               case 70 -> 246;
               case 71 -> 100;
               case 72 -> 14;
               case 73 -> 206;
               case 74 -> 178;
               case 75 -> 220;
               case 76 -> 144;
               case 77 -> 157;
               case 78 -> 202;
               case 79 -> 101;
               case 80 -> 145;
               case 81 -> 5;
               case 82 -> 81;
               case 83 -> 184;
               case 84 -> 61;
               case 85 -> 123;
               case 86 -> 195;
               case 87 -> 88;
               case 88 -> 203;
               case 89 -> 28;
               case 90 -> 167;
               case 91 -> 253;
               case 92 -> 132;
               case 93 -> 222;
               case 94 -> 224;
               case 95 -> 29;
               case 96 -> 194;
               case 97 -> 7;
               case 98 -> 47;
               case 99 -> 153;
               case 100 -> 109;
               case 101 -> 12;
               case 102 -> 252;
               case 103 -> 237;
               case 104 -> 217;
               case 105 -> 209;
               case 106 -> 225;
               case 107 -> 54;
               case 108 -> 34;
               case 109 -> 152;
               case 110 -> 254;
               case 111 -> 137;
               case 112 -> 187;
               case 113 -> 245;
               case 114 -> 8;
               case 115 -> 214;
               case 116 -> 33;
               case 117 -> 208;
               case 118 -> 63;
               case 119 -> 183;
               case 120 -> 44;
               case 121 -> 161;
               case 122 -> 77;
               case 123 -> 231;
               case 124 -> 0;
               case 125 -> 240;
               case 126 -> 179;
               case 127 -> 46;
               case 128 -> 190;
               case 129 -> 41;
               case 130 -> 6;
               case 131 -> 230;
               case 132 -> 76;
               case 133 -> 115;
               case 134 -> 106;
               case 135 -> 236;
               case 136 -> 118;
               case 137 -> 189;
               case 138 -> 250;
               case 139 -> 249;
               case 140 -> 134;
               case 141 -> 233;
               case 142 -> 25;
               case 143 -> 151;
               case 144 -> 4;
               case 145 -> 52;
               case 146 -> 219;
               case 147 -> 180;
               case 148 -> 173;
               case 149 -> 40;
               case 150 -> 226;
               case 151 -> 11;
               case 152 -> 212;
               case 153 -> 213;
               case 154 -> 129;
               case 155 -> 215;
               case 156 -> 13;
               case 157 -> 79;
               case 158 -> 192;
               case 159 -> 142;
               case 160 -> 113;
               case 161 -> 87;
               case 162 -> 57;
               case 163 -> 127;
               case 164 -> 182;
               case 165 -> 188;
               case 166 -> 24;
               case 167 -> 49;
               case 168 -> 108;
               case 169 -> 117;
               case 170 -> 241;
               case 171 -> 55;
               case 172 -> 171;
               case 173 -> 98;
               case 174 -> 172;
               case 175 -> 91;
               case 176 -> 51;
               case 177 -> 140;
               case 178 -> 9;
               case 179 -> 39;
               case 180 -> 122;
               case 181 -> 65;
               case 182 -> 174;
               case 183 -> 43;
               case 184 -> 36;
               case 185 -> 82;
               case 186 -> 158;
               case 187 -> 125;
               case 188 -> 165;
               case 189 -> 3;
               case 190 -> 138;
               case 191 -> 186;
               case 192 -> 243;
               case 193 -> 42;
               case 194 -> 27;
               case 195 -> 104;
               case 196 -> 85;
               case 197 -> 72;
               case 198 -> 228;
               case 199 -> 32;
               case 200 -> 124;
               case 201 -> 69;
               case 202 -> 196;
               case 203 -> 2;
               case 204 -> 60;
               case 205 -> 133;
               case 206 -> 119;
               case 207 -> 175;
               case 208 -> 74;
               case 209 -> 31;
               case 210 -> 23;
               case 211 -> 130;
               case 212 -> 149;
               case 213 -> 45;
               case 214 -> 181;
               case 215 -> 110;
               case 216 -> 150;
               case 217 -> 131;
               case 218 -> 48;
               case 219 -> 62;
               case 220 -> 64;
               case 221 -> 17;
               case 222 -> 223;
               case 223 -> 26;
               case 224 -> 168;
               case 225 -> 139;
               case 226 -> 95;
               case 227 -> 30;
               case 228 -> 71;
               case 229 -> 68;
               case 230 -> 227;
               case 231 -> 193;
               case 232 -> 20;
               case 233 -> 37;
               case 234 -> 102;
               case 235 -> 238;
               case 236 -> 141;
               case 237 -> 80;
               case 238 -> 221;
               case 239 -> 146;
               case 240 -> 234;
               case 241 -> 86;
               case 242 -> 103;
               case 243 -> 92;
               case 244 -> 126;
               case 245 -> 160;
               case 246 -> 22;
               case 247 -> 169;
               case 248 -> 105;
               case 249 -> 112;
               case 250 -> 70;
               case 251 -> 67;
               case 252 -> 170;
               case 253 -> 162;
               case 254 -> 242;
               default -> 199;
            };
             var5 = (var1 & 0xFF) - var4;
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

      public static IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI a(IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI var0, Object var1, Triple<Integer, Integer, Integer> var2, int var3, boolean var4, int var5, Object var6) {
         if (llIIllIlIIIIllIIlIIIlIllIllIllIIIllllIIlIIlIlIllIIllIIlIlIIIllllllllIIIIllIIlIIlIlIll.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.c() == 0) {
            return var0.a(var1, var2, var3, (var5 & 1) != 0);
         }
         if ((var5 & 1) != 0) { var1 = var0.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl; }
         if ((var5 & 2) != 0) { var2 = var0.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII; }
         if ((var5 & 4) != 0) { var3 = var0.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl; }
         if ((var5 & 8) != 0) { var4 = var0.lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI; }
         return var0.a(var1, var2, var3, var4);
      }
   }

   private static final class llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll {
      @Nullable
      private final Object IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl;
      @NotNull
      private final Triple<Integer, Integer, Integer> lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII;
      private final int IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl;
      private final int lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI;
      private final boolean IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII;
      @Nullable
      private final String IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI;
      private final int IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll;
      private static String[] a;
      private static String[] b;

      public llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll(
         @Nullable Object var1, @NotNull Triple<Integer, Integer, Integer> var2, int var3, int var4, boolean var5, @Nullable String var6, int var7
      ) {
         short var10001 = -19178;
         short var10002 = 32605;
         Intrinsics.checkNotNullParameter(var2, "playerPos");
         super();
         this.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl = var1;
         this.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII = var2;
         this.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl = var3;
         this.lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI = var4;
         this.IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII = var5;
         this.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI = var6;
         this.IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll = var7;
      }

      @Nullable
      public final Object a() {
         return this.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl;
      }

      @NotNull
      public final Triple<Integer, Integer, Integer> b() {
         return this.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII;
      }

      public final int c() {
         return this.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl;
      }

      public final int d() {
         return this.lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI;
      }

      public final boolean e() {
         return this.IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII;
      }

      @Nullable
      public final String f() {
         return this.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI;
      }

      public final int g() {
         return this.IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll;
      }

      @Nullable
      public final Object h() {
         return this.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl;
      }

      @NotNull
      public final Triple<Integer, Integer, Integer> i() {
         return this.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII;
      }

      public final int j() {
         return this.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl;
      }

      public final int k() {
         return this.lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI;
      }

      public final boolean l() {
         return this.IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII;
      }

      @Nullable
      public final String m() {
         return this.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI;
      }

      public final int n() {
         return this.IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll;
      }

      @NotNull
      public final IIlIIllIlIlllllIIIllllllIlIlIlIIIIllIlIIIlIllIIIllIllIlllIlIIIlllIllIIlIIIIIIIllllIIl.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll a(
         @Nullable Object var1, @NotNull Triple<Integer, Integer, Integer> var2, int var3, int var4, boolean var5, @Nullable String var6, int var7
      ) {
         short var10001 = -19183;
         short var10002 = 4318;
         Intrinsics.checkNotNullParameter(var2, "playerPos");
         return new IIlIIllIlIlllllIIIllllllIlIlIlIIIIllIlIIIlIllIIIllIllIlllIlIIIlllIllIIlIIIIIIIllllIIl.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll(
            var1, var2, var3, var4, var5, var6, var7
         );
      }

      @NotNull
      @Override
      public String toString() { int var5 = 0; // PX-FIX hoist
         int var4 = 0; // PX-FIX hoist
         short var10006 = (short)0; // PX-FIX hoist
         short var10005 = (short)0; // PX-FIX hoist
         short var10004 = (short)0; // PX-FIX hoist
         short var10003 = (short)0; // PX-FIX hoist
        
         short var10000 = -19179;
         int var1 = this.IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll;
         String var2 = this.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI;
         boolean var3 = this.IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII;
          var4 = this.lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI;
          var5 = this.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl;
         Triple var6 = this.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII;
         Object var7 = this.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl;
         short var10001 = 3103;
         short var10002 = -19177;
          var10003 = -30554;
          var10004 = -19181;
          var10005 = 18976;
          var10006 = -19182;
         short var10007 = 21903;
         short var10008 = -19184;
         short var10009 = 8136;
         short var10010 = -19180;
         short var10011 = -13370;
         short var10012 = -19175;
         short var10013 = 5229;
         return "ClaimProgress(target="
            + var7
            + ", playerPos="
            + var6
            + ", heldSlot="
            + var5
            + ", rodThrows="
            + var4
            + ", clicked="
            + var3
            + ", screenTitle="
            + var2
            + ", commissionsCompleted="
            + var1
            + ")";
      }

      @Override
      public int hashCode() {
         int var1;
         int var8;
         label25: {
            var1 = me.octo.client.llIIllIlIIIIllIIlIIIlIllIllIllIIIllllIIlIIlIlIllIIllIIlIlIIIllllllllIIIIllIIlIIlIlIll.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.d();
            Object var10000 = this.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl;
            if (var1 == 0) {
               if (this.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl == null) {
                  var8 = 0;
                  break label25;
               }

               var10000 = this.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl;
            }

            var8 = var10000.hashCode();
         }

         int var10;
         label19: {
            int var2 = var8;
            var2 = var2 * 31 + this.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII.hashCode();
            var2 = var2 * 31 + Integer.hashCode(this.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl);
            var2 = var2 * 31 + Integer.hashCode(this.lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI);
            var2 = var2 * 31 + Boolean.hashCode(this.IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII);
            var8 = var2 * 31;
            String var10001 = this.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI;
            if (var1 == 0) {
               if (this.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI == null) {
                  var10 = 0;
                  break label19;
               }

               var10001 = this.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI;
            }

            var10 = var10001.hashCode();
         }

         int var7 = var8 + var10;
         return var7 * 31 + Integer.hashCode(this.IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll);
      }

      @Override
      public boolean equals(@Nullable Object var1) { int var4 = 0; // PX-FIX hoist
        
         int var2 = me.octo.client.llIIllIlIIIIllIIlIIIlIllIllIllIIIllllIIlIIlIlIllIIllIIlIlIIIllllllllIIIIllIIlIIlIlIll.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.d();
         Object var10000 = this;
         if (var2 == 0) {
            if (this == var1) {
               return true;
            }

            var10000 = var1;
         }

         if (var2 == 0) {
            if (!(
               var10000 instanceof IIlIIllIlIlllllIIIllllllIlIlIlIIIIllIlIIIlIllIIIllIllIlllIlIIIlllIllIIlIIIIIIIllllIIl.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll
            )) {
               return false;
            }

            var10000 = var1;
         }

         IIlIIllIlIlllllIIIllllllIlIlIlIIIIllIlIIIlIllIIIllIllIlllIlIIIlllIllIIlIIIIIIIllllIIl.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll var3 = (IIlIIllIlIlllllIIIllllllIlIlIlIIIIllIlIIIlIllIIIllIllIlllIlIIIlllIllIIlIIIIIIIllllIIl.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll)var10000;
          var4 = ((Intrinsics.areEqual(
            this.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl,
            var3.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl
         )) ? 1 : 0);
         if (var2 == 0) {
            if (var4 == 0) {
               return false;
            }

            var4 = ((Intrinsics.areEqual(
               this.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII,
               var3.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII
            )) ? 1 : 0);
         }

         if (var2 == 0) {
            if (var4 == 0) {
               return false;
            }

            var4 = this.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl;
         }

         int var10001 = var3.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl;
         if (var2 == 0) {
            if (var4 != var3.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl) {
               return false;
            }

            var4 = this.lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI;
            var10001 = var3.lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI;
         }

         label80: {
            if (var2 == 0) {
               if (var4 != var10001) {
                  return false;
               }

               var4 = ((this.IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII) ? 1 : 0);
               if (var2 != 0) {
                  break label80;
               }

               var10001 = ((var3.IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII) ? 1 : 0);
            }

            if (var4 != var10001) {
               return false;
            }

            var4 = ((Intrinsics.areEqual(
               this.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI,
               var3.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI
            )) ? 1 : 0);
         }

         if (var2 == 0) {
            if (var4 == 0) {
               return false;
            }

            var4 = this.IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll;
         }

         if (var2 == 0) {
            if (var4 != var3.IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll) {
               return false;
            }

            var4 = 1;
         }

         return (var4 != 0);
      }

      // $VF: Irreducible bytecode was duplicated to produce valid code
      static { String[] var5 = null; // PX-FIX hoist
         int var4 = 0; // PX-FIX hoist
         int var10004 = 0; // PX-FIX hoist
        
      char[] var20 = null; // PX-FIX
   pxClinit: {
          var5 = new String[9];
         int var3 = 0;
         String var2 = "(g\u0098ù\u0016Ðcm/\n\u0081[x®D\u009c\u009fÝûÍ\u000b\u0096M\u0091e\u0016ÊHù5(\u0094\f²õ\u000fx\u0094\u0012*Ê%\u0090Ø\u009b\u0015À\u009bÐv\u0017\u0011h3<\u0014äàí\u0011ð\u0004\u0014'öÐ\u0012\u000eEEðb\\íê>ª\u008frô\u001az\fm\u0082ö\u0095ìá\u008d<BVìX";
          var4 = "(g\u0098ù\u0016Ðcm/\n\u0081[x®D\u009c\u009fÝûÍ\u000b\u0096M\u0091e\u0016ÊHù5(\u0094\f²õ\u000fx\u0094\u0012*Ê%\u0090Ø\u009b\u0015À\u009bÐv\u0017\u0011h3<\u0014äàí\u0011ð\u0004\u0014'öÐ\u0012\u000eEEðb\\íê>ª\u008frô\u001az\fm\u0082ö\u0095ìá\u008d<BVìX"
            .length();
         char var1 = '\t';
         int var8 = -1;

         label52:
         while (true) {
            byte var10000 = 35;
            String var10001 = var2.substring(++var8, var8 + var1);
            byte var10002 = -1;

            while (true) {
               label47: {
                  char[] var24 = var10001.toCharArray();
                   var10004 = var24.length;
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
                        case 0 -> 110;
                        case 1 -> 111;
                        case 2 -> 8;
                        case 3 -> 39;
                        case 4 -> 107;
                        case 5 -> 104;
                        default -> 18;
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
                        b = new String[9];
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

                     var2 = "d\u009bªÝëïg1\u0014\u0017À\u0014ëÿ\u0089`\u001b \u0085Iô\u0095\u001fÑ\u000e\u00ad\n/Ì\u0000¶\u0001ó";
                     var4 = "d\u009bªÝëïg1\u0014\u0017À\u0014ëÿ\u0089`\u001b \u0085Iô\u0095\u001fÑ\u000e\u00ad\n/Ì\u0000¶\u0001ó".length();
                     var1 = '\t';
                     var8 = -1;
               }

               var10000 = 31;
               var10001 = var2.substring(++var8, var8 + var1);
               var10002 = 0;
            }
         }
      }
}

      private static String a(int var0, int var1) { int var5 = 0; // PX-FIX hoist
         short var4 = (short)0; // PX-FIX hoist
        
         int var2 = (var0 ^ -19183) & 65535;
         if (b[var2] == null) {
            char[] var3 = a[var2].toCharArray();

             var4 = switch (var3[0] & 0xFF) {
               case 0 -> 199;
               case 1 -> 176;
               case 2 -> 142;
               case 3 -> 28;
               case 4 -> 105;
               case 5 -> 193;
               case 6 -> 223;
               case 7 -> 12;
               case 8 -> 162;
               case 9 -> 59;
               case 10 -> 165;
               case 11 -> 226;
               case 12 -> 192;
               case 13 -> 159;
               case 14 -> 216;
               case 15 -> 152;
               case 16 -> 122;
               case 17 -> 11;
               case 18 -> 241;
               case 19 -> 10;
               case 20 -> 183;
               case 21 -> 248;
               case 22 -> 42;
               case 23 -> 164;
               case 24 -> 128;
               case 25 -> 103;
               case 26 -> 25;
               case 27 -> 127;
               case 28 -> 33;
               case 29 -> 230;
               case 30 -> 96;
               case 31 -> 18;
               case 32 -> 154;
               case 33 -> 221;
               case 34 -> 211;
               case 35 -> 21;
               case 36 -> 253;
               case 37 -> 23;
               case 38 -> 189;
               case 39 -> 44;
               case 40 -> 171;
               case 41 -> 86;
               case 42 -> 106;
               case 43 -> 34;
               case 44 -> 135;
               case 45 -> 206;
               case 46 -> 139;
               case 47 -> 57;
               case 48 -> 177;
               case 49 -> 74;
               case 50 -> 182;
               case 51 -> 79;
               case 52 -> 185;
               case 53 -> 234;
               case 54 -> 108;
               case 55 -> 144;
               case 56 -> 100;
               case 57 -> 244;
               case 58 -> 210;
               case 59 -> 184;
               case 60 -> 3;
               case 61 -> 112;
               case 62 -> 114;
               case 63 -> 180;
               case 64 -> 161;
               case 65 -> 85;
               case 66 -> 225;
               case 67 -> 77;
               case 68 -> 220;
               case 69 -> 17;
               case 70 -> 166;
               case 71 -> 117;
               case 72 -> 4;
               case 73 -> 48;
               case 74 -> 158;
               case 75 -> 70;
               case 76 -> 69;
               case 77 -> 88;
               case 78 -> 224;
               case 79 -> 168;
               case 80 -> 149;
               case 81 -> 104;
               case 82 -> 9;
               case 83 -> 109;
               case 84 -> 187;
               case 85 -> 82;
               case 86 -> 65;
               case 87 -> 205;
               case 88 -> 13;
               case 89 -> 26;
               case 90 -> 196;
               case 91 -> 93;
               case 92 -> 14;
               case 93 -> 52;
               case 94 -> 236;
               case 95 -> 131;
               case 96 -> 218;
               case 97 -> 240;
               case 98 -> 209;
               case 99 -> 99;
               case 100 -> 191;
               case 101 -> 201;
               case 102 -> 49;
               case 103 -> 37;
               case 104 -> 56;
               case 105 -> 153;
               case 106 -> 133;
               case 107 -> 194;
               case 108 -> 169;
               case 109 -> 1;
               case 110 -> 97;
               case 111 -> 32;
               case 112 -> 2;
               case 113 -> 239;
               case 114 -> 138;
               case 115 -> 51;
               case 116 -> 202;
               case 117 -> 46;
               case 118 -> 53;
               case 119 -> 8;
               case 120 -> 118;
               case 121 -> 213;
               case 122 -> 175;
               case 123 -> 151;
               case 124 -> 36;
               case 125 -> 78;
               case 126 -> 247;
               case 127 -> 27;
               case 128 -> 172;
               case 129 -> 19;
               case 130 -> 120;
               case 131 -> 190;
               case 132 -> 72;
               case 133 -> 123;
               case 134 -> 116;
               case 135 -> 75;
               case 136 -> 50;
               case 137 -> 91;
               case 138 -> 5;
               case 139 -> 54;
               case 140 -> 83;
               case 141 -> 81;
               case 142 -> 249;
               case 143 -> 30;
               case 144 -> 107;
               case 145 -> 219;
               case 146 -> 170;
               case 147 -> 198;
               case 148 -> 39;
               case 149 -> 38;
               case 150 -> 207;
               case 151 -> 45;
               case 152 -> 90;
               case 153 -> 246;
               case 154 -> 163;
               case 155 -> 147;
               case 156 -> 35;
               case 157 -> 22;
               case 158 -> 130;
               case 159 -> 237;
               case 160 -> 7;
               case 161 -> 134;
               case 162 -> 62;
               case 163 -> 214;
               case 164 -> 24;
               case 165 -> 125;
               case 166 -> 115;
               case 167 -> 64;
               case 168 -> 84;
               case 169 -> 124;
               case 170 -> 252;
               case 171 -> 243;
               case 172 -> 229;
               case 173 -> 212;
               case 174 -> 143;
               case 175 -> 16;
               case 176 -> 227;
               case 177 -> 208;
               case 178 -> 92;
               case 179 -> 31;
               case 180 -> 238;
               case 181 -> 186;
               case 182 -> 89;
               case 183 -> 66;
               case 184 -> 235;
               case 185 -> 145;
               case 186 -> 141;
               case 187 -> 136;
               case 188 -> 0;
               case 189 -> 157;
               case 190 -> 6;
               case 191 -> 119;
               case 192 -> 129;
               case 193 -> 111;
               case 194 -> 228;
               case 195 -> 43;
               case 196 -> 20;
               case 197 -> 132;
               case 198 -> 55;
               case 199 -> 231;
               case 200 -> 197;
               case 201 -> 179;
               case 202 -> 73;
               case 203 -> 68;
               case 204 -> 232;
               case 205 -> 215;
               case 206 -> 173;
               case 207 -> 87;
               case 208 -> 245;
               case 209 -> 94;
               case 210 -> 146;
               case 211 -> 71;
               case 212 -> 80;
               case 213 -> 40;
               case 214 -> 254;
               case 215 -> 58;
               case 216 -> 101;
               case 217 -> 217;
               case 218 -> 47;
               case 219 -> 41;
               case 220 -> 156;
               case 221 -> 160;
               case 222 -> 110;
               case 223 -> 195;
               case 224 -> 137;
               case 225 -> 140;
               case 226 -> 203;
               case 227 -> 121;
               case 228 -> 15;
               case 229 -> 200;
               case 230 -> 150;
               case 231 -> 251;
               case 232 -> 250;
               case 233 -> 255;
               case 234 -> 113;
               case 235 -> 102;
               case 236 -> 63;
               case 237 -> 242;
               case 238 -> 29;
               case 239 -> 67;
               case 240 -> 155;
               case 241 -> 233;
               case 242 -> 95;
               case 243 -> 148;
               case 244 -> 222;
               case 245 -> 126;
               case 246 -> 60;
               case 247 -> 178;
               case 248 -> 76;
               case 249 -> 167;
               case 250 -> 98;
               case 251 -> 181;
               case 252 -> 61;
               case 253 -> 204;
               case 254 -> 174;
               default -> 188;
            };
             var5 = (var1 & 0xFF) - var4;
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

      public static llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll a(llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll var0, Object var1, Triple<Integer, Integer, Integer> var2, int var3, int var4, boolean var5, String var6, int var7, int var8, Object var9) {
         if (llIIllIlIIIIllIIlIIIlIllIllIllIIIllllIIlIIlIlIllIIllIIlIlIIIllllllllIIIIllIIlIIlIlIll.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.c() == 0) {
            return var0.a(var1, var2, var3, var4, var5, var6, var8 & 1);
         }
         if ((var8 & 1) != 0) { var1 = var0.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl; }
         if ((var8 & 2) != 0) { var2 = var0.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII; }
         if ((var8 & 4) != 0) { var3 = var0.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl; }
         if ((var8 & 8) != 0) { var4 = var0.lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI; }
         if ((var8 & 16) != 0) { var5 = var0.IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII; }
         if ((var8 & 32) != 0) { var6 = var0.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI; }
         if ((var8 & 64) != 0) { var7 = var0.IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll; }
         return var0.a(var1, var2, var3, var4, var5, var6, var7);
      }
   }

   private static enum llIlIllIllIllIlIllllIIlIlllIIIlllIlIllIllIIlIIIlIIlIIllllllIIlIlIIllIIIlIlIllIIllIllI {
      IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl,
      lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII,
      IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl;

      private static llIlIllIllIllIlIllllIIlIlllIIIlllIlIllIllIIlIIIlIIlIIllllllIIlIlIIllIIIlIlIllIIllIllI[] lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI = c();
      private static EnumEntries<llIlIllIllIllIlIllllIIlIlllIIIlllIlIllIllIIlIIIlIIlIIllllllIIlIlIIllIIIlIlIllIIllIllI> IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII = EnumEntriesKt.enumEntries(lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI);

      public static IIlIIllIlIlllllIIIllllllIlIlIlIIIIllIlIIIlIllIIIllIllIlllIlIIIlllIllIIlIIIIIIIllllIIl.llIlIllIllIllIlIllllIIlIlllIIIlllIlIllIllIIlIIIlIIlIIllllllIIlIlIIllIIIlIlIllIIllIllI[] a() {
         return lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI.clone();
      }

      public static IIlIIllIlIlllllIIIllllllIlIlIlIIIIllIlIIIlIllIIIllIllIlllIlIIIlllIllIIlIIIIIIIllllIIl.llIlIllIllIllIlIllllIIlIlllIIIlllIlIllIllIIlIIIlIIlIIllllllIIlIlIIllIIIlIlIllIIllIllI a(String var0) {
         return Enum.valueOf(IIlIIllIlIlllllIIIllllllIlIlIlIIIIllIlIIIlIllIIIllIllIlllIlIIIlllIllIIlIIIIIIIllllIIl.llIlIllIllIllIlIllllIIlIlllIIIlllIlIllIllIIlIIIlIIlIIllllllIIlIlIIllIIIlIlIllIIllIllI.class, var0);
      }

      @NotNull
      public static EnumEntries<IIlIIllIlIlllllIIIllllllIlIlIlIIIIllIlIIIlIllIIIllIllIlllIlIIIlllIllIIlIIIIIIIllllIIl.llIlIllIllIllIlIllllIIlIlllIIIlllIlIllIllIIlIIIlIIlIIllllllIIlIlIIllIIIlIlIllIIllIllI> b() {
         return IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII;
      }

      private static final IIlIIllIlIlllllIIIllllllIlIlIlIIIIllIlIIIlIllIIIllIllIlllIlIIIlllIllIIlIIIIIIIllllIIl.llIlIllIllIllIlIllllIIlIlllIIIlllIlIllIllIIlIIIlIIlIIllllllIIlIlIIllIIIlIlIllIIllIllI[] c() {
         return new IIlIIllIlIlllllIIIllllllIlIlIlIIIIllIlIIIlIllIIIllIllIlllIlIIIlllIllIIlIIIIIIIllllIIl.llIlIllIllIllIlIllllIIlIlllIIIlllIlIllIllIIlIIIlIIlIIllllllIIlIlIIllIIIlIlIllIIllIllI[]{IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl, lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII, IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl};
      }
   }

   private static final class llllIllIIlllIllIIlllIllIIIIlIlIIIIIllIIIlIlllIIllIIllllllIlIlllIIIllIlIIlIlIIllIIIIll {
      @Nullable
      private final String IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl;
      @Nullable
      private final BlockPos lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII;
      @Nullable
      private final BlockPos IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl;
      private final int lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI;
      @NotNull
      private final Triple<Integer, Integer, Integer> IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII;
      private static String[] a;
      private static String[] b;

      public llllIllIIlllIllIIlllIllIIIIlIlIIIIIllIIIlIlllIIllIIllllllIlIlllIIIllIlIIlIlIIllIIIIll(
         @Nullable String var1, @Nullable BlockPos var2, @Nullable BlockPos var3, int var4, @NotNull Triple<Integer, Integer, Integer> var5
      ) {
        
         short var10001 = 30845;
         short var10002 = -32218;
         Intrinsics.checkNotNullParameter(var5, "playerPos");
         super();
         this.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl = var1;
         this.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII = var2;
         this.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl = var3;
         this.lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI = var4;
         this.IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII =((Triple)( var5));
      }

      @Nullable
      public final String a() {
         return this.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl;
      }

      @Nullable
      public final BlockPos b() {
         return this.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII;
      }

      @Nullable
      public final BlockPos c() {
         return this.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl;
      }

      public final int d() {
         return this.lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI;
      }

      @NotNull
      public final Triple<Integer, Integer, Integer> e() {
         return this.IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII;
      }

      @Nullable
      public final String f() {
         return this.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl;
      }

      @Nullable
      public final BlockPos g() {
         return this.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII;
      }

      @Nullable
      public final BlockPos h() {
         return this.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl;
      }

      public final int i() {
         return this.lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI;
      }

      @NotNull
      public final Triple<Integer, Integer, Integer> j() {
         return this.IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII;
      }

      @NotNull
      public final IIlIIllIlIlllllIIIllllllIlIlIlIIIIllIlIIIlIllIIIllIllIlllIlIIIlllIllIIlIIIIIIIllllIIl.llllIllIIlllIllIIlllIllIIIIlIlIIIIIllIIIlIlllIIllIIllllllIlIlllIIIllIlIIlIlIIllIIIIll a(
         @Nullable String var1, @Nullable BlockPos var2, @Nullable BlockPos var3, int var4, @NotNull Triple<Integer, Integer, Integer> var5
      ) {
         short var10001 = 30844;
         short var10002 = 18554;
         Intrinsics.checkNotNullParameter(var5, "playerPos");
         return new IIlIIllIlIlllllIIIllllllIlIlIlIIIIllIlIIIlIllIIIllIllIlllIlIIIlllIllIIlIIIIIIIllllIIl.llllIllIIlllIllIIlllIllIIIIlIlIIIIIllIIIlIlllIIllIIllllllIlIlllIIIllIlIIlIlIIllIIIIll(
            var1, var2, var3, var4,((Triple)( var5
         )));
      }

      @NotNull
      @Override
      public String toString() { String var5 = null; // PX-FIX hoist
         BlockPos var4 = null; // PX-FIX hoist
         short var10006 = (short)0; // PX-FIX hoist
         short var10005 = (short)0; // PX-FIX hoist
         short var10004 = (short)0; // PX-FIX hoist
         short var10003 = (short)0; // PX-FIX hoist
        
         short var10000 = 30840;
         Triple var1 = this.IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII;
         int var2 = this.lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI;
         BlockPos var3 = this.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl;
          var4 = this.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII;
          var5 = this.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl;
         short var10001 = -28460;
         short var10002 = 30841;
          var10003 = -2176;
          var10004 = 30842;
          var10005 = 5174;
          var10006 = 30843;
         short var10007 = 13186;
         short var10008 = 30847;
         short var10009 = -395;
         return "MoveProgress(commissionName="
            + var5
            + ", walkPosition="
            + var4
            + ", bestPosition="
            + var3
            + ", blacklistedVeins="
            + var2
            + ", playerPos="
            + var1
            + ")";
      }

      @Override
      public int hashCode() { int var4 = 0; // PX-FIX hoist
        
         int var1;
         int var6;
         label36: {
            var1 = me.octo.client.llIIllIlIIIIllIIlIIIlIllIllIllIIIllllIIlIIlIlIllIIllIIlIlIIIllllllllIIIIllIIlIIlIlIll.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.c();
            String var10000 = this.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl;
            if (var1 != 0) {
               if (this.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl == null) {
                  var6 = 0;
                  break label36;
               }

               var10000 = this.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl;
            }

            var6 = var10000.hashCode();
         }

         int var9;
         label30: {
            int var2 = var6;
            var6 = var2 * 31;
            BlockPos var10001 = this.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII;
            if (var1 != 0) {
               if (this.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII == null) {
                  var9 = 0;
                  break label30;
               }

               var10001 = this.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII;
            }

            var9 = var10001.hashCode();
         }

         label24: {
            int var3 = var6 + var9;
            var6 = var3 * 31;
            BlockPos var10 = this.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl;
            if (var1 != 0) {
               if (this.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl == null) {
                  var9 = 0;
                  break label24;
               }

               var10 = this.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl;
            }

            var9 = var10.hashCode();
         }

          var4 = var6 + var9;
         var4 = var4 * 31 + Integer.hashCode(this.lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI);
         return var4 * 31 + this.IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII.hashCode();
      }

      @Override
      public boolean equals(@Nullable Object var1) { int var4 = 0; // PX-FIX hoist
        
         int var2 = me.octo.client.llIIllIlIIIIllIIlIIIlIllIllIllIIIllllIIlIIlIlIllIIllIIlIlIIIllllllllIIIIllIIlIIlIlIll.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.d();
         Object var10000 = this;
         if (var2 == 0) {
            if (this == var1) {
               return true;
            }

            var10000 = var1;
         }

         if (var2 == 0) {
            if (!(
               var10000 instanceof IIlIIllIlIlllllIIIllllllIlIlIlIIIIllIlIIIlIllIIIllIllIlllIlIIIlllIllIIlIIIIIIIllllIIl.llllIllIIlllIllIIlllIllIIIIlIlIIIIIllIIIlIlllIIllIIllllllIlIlllIIIllIlIIlIlIIllIIIIll
            )) {
               return false;
            }

            var10000 = var1;
         }

         IIlIIllIlIlllllIIIllllllIlIlIlIIIIllIlIIIlIllIIIllIllIlllIlIIIlllIllIIlIIIIIIIllllIIl.llllIllIIlllIllIIlllIllIIIIlIlIIIIIllIIIlIlllIIllIIllllllIlIlllIIIllIlIIlIlIIllIIIIll var3 = (IIlIIllIlIlllllIIIllllllIlIlIlIIIIllIlIIIlIllIIIllIllIlllIlIIIlllIllIIlIIIIIIIllllIIl.llllIllIIlllIllIIlllIllIIIIlIlIIIIIllIIIlIlllIIllIIllllllIlIlllIIIllIlIIlIlIIllIIIIll)var10000;
          var4 = ((Intrinsics.areEqual(
            this.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl,
            var3.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl
         )) ? 1 : 0);
         if (var2 == 0) {
            if (var4 == 0) {
               return false;
            }

            var4 = ((Intrinsics.areEqual(
               this.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII,
               var3.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII
            )) ? 1 : 0);
         }

         if (var2 == 0) {
            if (var4 == 0) {
               return false;
            }

            var4 = ((Intrinsics.areEqual(
               this.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl,
               var3.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl
            )) ? 1 : 0);
         }

         if (var2 == 0) {
            if (var4 == 0) {
               return false;
            }

            var4 = this.lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI;
         }

         if (var2 == 0) {
            if (var4 != var3.lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI) {
               return false;
            }

            var4 = ((Intrinsics.areEqual(
               this.IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII,
               var3.IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII
            )) ? 1 : 0);
         }

         if (var2 == 0) {
            if (var4 == 0) {
               return false;
            }

            var4 = 1;
         }

         return (var4 != 0);
      }

      // $VF: Irreducible bytecode was duplicated to produce valid code
      static { String[] var5 = null; // PX-FIX hoist
         int var4 = 0; // PX-FIX hoist
         int var10004 = 0; // PX-FIX hoist
        
      char[] var20 = null; // PX-FIX
   pxClinit: {
          var5 = new String[7];
         int var3 = 0;
         String var2 = "\u0014õH\u007f¬.\u0082¡õËS\u0004\u0018\f±\u001c\b\u008a\u00872H\u001a\u009a\u0015/X.á\u0017ä\u00adrNc*¼\u0097èTÅÌ\u0002V\u001b\u0013\u0015,}I°L\u0096ç1z\u0092g+ÕåÃ\u000fË/\u000fOÅ6}Ëõ\u0092&÷;\u0013\u001a\u0010Ï°\tNÒÂF \u000b;?Â";
          var4 = "\u0014õH\u007f¬.\u0082¡õËS\u0004\u0018\f±\u001c\b\u008a\u00872H\u001a\u009a\u0015/X.á\u0017ä\u00adrNc*¼\u0097èTÅÌ\u0002V\u001b\u0013\u0015,}I°L\u0096ç1z\u0092g+ÕåÃ\u000fË/\u000fOÅ6}Ëõ\u0092&÷;\u0013\u001a\u0010Ï°\tNÒÂF \u000b;?Â"
            .length();
         char var1 = 15;
         int var8 = -1;

         label52:
         while (true) {
            byte var10000 = 123;
            String var10001 = var2.substring(++var8, var8 + var1);
            byte var10002 = -1;

            while (true) {
               label47: {
                  char[] var24 = var10001.toCharArray();
                   var10004 = var24.length;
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
                        case 0 -> 26;
                        case 1 -> 126;
                        case 2 -> 67;
                        case 3 -> 95;
                        case 4 -> 44;
                        case 5 -> 24;
                        default -> 55;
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
                        b = new String[7];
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

                     var2 = "\u009c6\u007f=p\u0083ÖÉ\u0098\fÑ\u0006\u0010ëªå<ruîäÕ";
                     var4 = "\u009c6\u007f=p\u0083ÖÉ\u0098\fÑ\u0006\u0010ëªå<ruîäÕ".length();
                     var1 = '\t';
                     var8 = -1;
               }

               var10000 = 124;
               var10001 = var2.substring(++var8, var8 + var1);
               var10002 = 0;
            }
         }
      }
}

      private static String a(int var0, int var1) { int var5 = 0; // PX-FIX hoist
         short var4 = (short)0; // PX-FIX hoist
        
         int var2 = (var0 ^ 30841) & 65535;
         if (b[var2] == null) {
            char[] var3 = a[var2].toCharArray();

             var4 = switch (var3[0] & 0xFF) {
               case 0 -> 46;
               case 1 -> 147;
               case 2 -> 171;
               case 3 -> 128;
               case 4 -> 10;
               case 5 -> 45;
               case 6 -> 26;
               case 7 -> 94;
               case 8 -> 172;
               case 9 -> 161;
               case 10 -> 28;
               case 11 -> 208;
               case 12 -> 224;
               case 13 -> 53;
               case 14 -> 142;
               case 15 -> 57;
               case 16 -> 9;
               case 17 -> 174;
               case 18 -> 206;
               case 19 -> 152;
               case 20 -> 3;
               case 21 -> 141;
               case 22 -> 51;
               case 23 -> 109;
               case 24 -> 204;
               case 25 -> 38;
               case 26 -> 6;
               case 27 -> 251;
               case 28 -> 229;
               case 29 -> 211;
               case 30 -> 71;
               case 31 -> 19;
               case 32 -> 246;
               case 33 -> 27;
               case 34 -> 0;
               case 35 -> 250;
               case 36 -> 175;
               case 37 -> 81;
               case 38 -> 37;
               case 39 -> 126;
               case 40 -> 49;
               case 41 -> 186;
               case 42 -> 50;
               case 43 -> 191;
               case 44 -> 162;
               case 45 -> 75;
               case 46 -> 52;
               case 47 -> 199;
               case 48 -> 65;
               case 49 -> 104;
               case 50 -> 136;
               case 51 -> 66;
               case 52 -> 254;
               case 53 -> 114;
               case 54 -> 182;
               case 55 -> 132;
               case 56 -> 177;
               case 57 -> 140;
               case 58 -> 156;
               case 59 -> 47;
               case 60 -> 201;
               case 61 -> 209;
               case 62 -> 43;
               case 63 -> 222;
               case 64 -> 213;
               case 65 -> 20;
               case 66 -> 148;
               case 67 -> 87;
               case 68 -> 76;
               case 69 -> 91;
               case 70 -> 72;
               case 71 -> 108;
               case 72 -> 121;
               case 73 -> 5;
               case 74 -> 82;
               case 75 -> 194;
               case 76 -> 179;
               case 77 -> 195;
               case 78 -> 115;
               case 79 -> 236;
               case 80 -> 110;
               case 81 -> 130;
               case 82 -> 173;
               case 83 -> 223;
               case 84 -> 169;
               case 85 -> 197;
               case 86 -> 227;
               case 87 -> 61;
               case 88 -> 202;
               case 89 -> 98;
               case 90 -> 89;
               case 91 -> 149;
               case 92 -> 245;
               case 93 -> 103;
               case 94 -> 106;
               case 95 -> 125;
               case 96 -> 32;
               case 97 -> 160;
               case 98 -> 117;
               case 99 -> 64;
               case 100 -> 138;
               case 101 -> 120;
               case 102 -> 153;
               case 103 -> 235;
               case 104 -> 233;
               case 105 -> 176;
               case 106 -> 12;
               case 107 -> 234;
               case 108 -> 183;
               case 109 -> 84;
               case 110 -> 151;
               case 111 -> 58;
               case 112 -> 192;
               case 113 -> 99;
               case 114 -> 60;
               case 115 -> 158;
               case 116 -> 42;
               case 117 -> 39;
               case 118 -> 35;
               case 119 -> 15;
               case 120 -> 239;
               case 121 -> 80;
               case 122 -> 180;
               case 123 -> 21;
               case 124 -> 30;
               case 125 -> 187;
               case 126 -> 237;
               case 127 -> 83;
               case 128 -> 167;
               case 129 -> 144;
               case 130 -> 253;
               case 131 -> 184;
               case 132 -> 85;
               case 133 -> 95;
               case 134 -> 150;
               case 135 -> 166;
               case 136 -> 137;
               case 137 -> 143;
               case 138 -> 111;
               case 139 -> 54;
               case 140 -> 249;
               case 141 -> 154;
               case 142 -> 7;
               case 143 -> 185;
               case 144 -> 134;
               case 145 -> 139;
               case 146 -> 16;
               case 147 -> 48;
               case 148 -> 207;
               case 149 -> 102;
               case 150 -> 11;
               case 151 -> 44;
               case 152 -> 92;
               case 153 -> 1;
               case 154 -> 40;
               case 155 -> 217;
               case 156 -> 189;
               case 157 -> 228;
               case 158 -> 101;
               case 159 -> 33;
               case 160 -> 62;
               case 161 -> 79;
               case 162 -> 2;
               case 163 -> 196;
               case 164 -> 14;
               case 165 -> 23;
               case 166 -> 181;
               case 167 -> 67;
               case 168 -> 96;
               case 169 -> 70;
               case 170 -> 255;
               case 171 -> 188;
               case 172 -> 193;
               case 173 -> 113;
               case 174 -> 25;
               case 175 -> 163;
               case 176 -> 252;
               case 177 -> 135;
               case 178 -> 77;
               case 179 -> 118;
               case 180 -> 159;
               case 181 -> 124;
               case 182 -> 41;
               case 183 -> 218;
               case 184 -> 247;
               case 185 -> 18;
               case 186 -> 165;
               case 187 -> 93;
               case 188 -> 59;
               case 189 -> 225;
               case 190 -> 55;
               case 191 -> 219;
               case 192 -> 31;
               case 193 -> 74;
               case 194 -> 243;
               case 195 -> 78;
               case 196 -> 90;
               case 197 -> 131;
               case 198 -> 145;
               case 199 -> 168;
               case 200 -> 86;
               case 201 -> 63;
               case 202 -> 241;
               case 203 -> 155;
               case 204 -> 97;
               case 205 -> 232;
               case 206 -> 133;
               case 207 -> 238;
               case 208 -> 205;
               case 209 -> 170;
               case 210 -> 248;
               case 211 -> 212;
               case 212 -> 220;
               case 213 -> 116;
               case 214 -> 29;
               case 215 -> 34;
               case 216 -> 231;
               case 217 -> 100;
               case 218 -> 221;
               case 219 -> 157;
               case 220 -> 226;
               case 221 -> 244;
               case 222 -> 112;
               case 223 -> 56;
               case 224 -> 36;
               case 225 -> 24;
               case 226 -> 68;
               case 227 -> 105;
               case 228 -> 73;
               case 229 -> 190;
               case 230 -> 146;
               case 231 -> 4;
               case 232 -> 215;
               case 233 -> 127;
               case 234 -> 22;
               case 235 -> 88;
               case 236 -> 129;
               case 237 -> 203;
               case 238 -> 122;
               case 239 -> 230;
               case 240 -> 242;
               case 241 -> 178;
               case 242 -> 8;
               case 243 -> 13;
               case 244 -> 17;
               case 245 -> 164;
               case 246 -> 200;
               case 247 -> 119;
               case 248 -> 123;
               case 249 -> 69;
               case 250 -> 240;
               case 251 -> 107;
               case 252 -> 210;
               case 253 -> 216;
               case 254 -> 214;
               default -> 198;
            };
             var5 = (var1 & 0xFF) - var4;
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

      public static llllIllIIlllIllIIlllIllIIIIlIlIIIIIllIIIlIlllIIllIIllllllIlIlllIIIllIlIIlIlIIllIIIIll a(llllIllIIlllIllIIlllIllIIIIlIlIIIIIllIIIlIlllIIllIIllllllIlIlllIIIllIlIIlIlIIllIIIIll var0, String var1, BlockPos var2, BlockPos var3, int var4, Triple<Integer, Integer, Integer> var5, int var6, Object var7) {
         if (llIIllIlIIIIllIIlIIIlIllIllIllIIIllllIIlIIlIlIllIIllIIlIlIIIllllllllIIIIllIIlIIlIlIll.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.d() != 0) {
            return var0.a(var1, var2, var3, var4, (var6 & 1) != 0 ? var0.IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII : var5);
         }
         if ((var6 & 1) != 0) { var1 = var0.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl; }
         if ((var6 & 2) != 0) { var2 = var0.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII; }
         if ((var6 & 4) != 0) { var3 = var0.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl; }
         if ((var6 & 8) != 0) { var4 = var0.lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI; }
         if ((var6 & 16) != 0) { var5 = var0.IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII; }
         return var0.a(var1, var2, var3, var4, var5);
      }
   }

    // --- Phase A S1b: hand-written synthetic accessors/bridges (jar flags 0x1019) ---
    // javac cannot emit ACC_SYNTHETIC/ACC_BRIDGE; acceptance is descriptor-exact (name+descriptor).
    public static final me.octo.client.IIlIIllIlIlllllIIIllllllIlIlIlIIIIllIlIIIlIllIIIllIllIlllIlIIIlllIllIIlIIIIIIIllllIIl bI() { return IIllIIIIIIlllIIlIIlIIllIlllIlIllIlIllIlIIIlIllIIIlIIllllIIIlllIIIIlIlIlIllIIIllIllIll; }   /* flags 0x1019 -> written as public static final; ACC_SYNTHETIC/ACC_BRIDGE are unreproducible */
    public static final java.util.List bJ() { return IlllllIlIIIIIIlIIIllIIIIIIIIIIIllIllllllIIlIIllIIIIIIlllllIIIIIlIlllIIIlIllIlllIllllI; }   /* flags 0x1019 -> written as public static final; ACC_SYNTHETIC/ACC_BRIDGE are unreproducible */
    public static final java.util.List bK() { return lIIIIIllllIlIllIllIIIlIlIlIlllIIlIIIIIIIIlIlIllIlIIlIIIIlIIIIlIIIIIIIllIlIIIIIlllIIIl; }   /* flags 0x1019 -> written as public static final; ACC_SYNTHETIC/ACC_BRIDGE are unreproducible */
    public static final java.util.List bL() { return lIllllIIIlIllIIIllllIIIlIIIlllIIlllIIllllIIlllIlllIIlIIIllIlllIllIlllIlIIIIIlIIIIIIll; }   /* flags 0x1019 -> written as public static final; ACC_SYNTHETIC/ACC_BRIDGE are unreproducible */
    public static final java.util.List bM() { return llIIIIlIlIllIllIllIIIlIllIIlIIlIIllIlIlIIIllIllIlIIllIllIIlIIIIllIIIIllIIIIIIIIlIllII; }   /* flags 0x1019 -> written as public static final; ACC_SYNTHETIC/ACC_BRIDGE are unreproducible */
    public static final void a(me.octo.client.IIlIIllIlIlllllIIIllllllIlIlIlIIIIllIlIIIlIllIIIllIllIlllIlIIIlllIllIIlIIIIIIIllllIIl p0, me.octo.client.IIllIlIIlIIlIllIIlllllllIlllIIlIIllllIlIlIllIlllIIllIIllIlIlllIllIIIlIlIllIlIllllllll p1) { p0.a(p1); }   /* same-family gap: jar access 0x1019, absent from the S1b dispatch list */
}
