package me.octo.client;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientboundSystemChatPacket;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.inventory.ContainerInput;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.NotNull;

public final class lIlIIlIIlllIlIlIlllIlllIIIIlllIlIIIIIllIllllIllIIIIIIlIlIIIIIIIlllIIllIIIllIIIllIIIlI
   extends IlIlIIIllIIlIIlllIlIlIlIIlIIIlIllIllIIIllIIlIlIIllIIlIIlIlllIIIlllIlIIlIIIIlIllIlIlII {

   @NotNull
   public static lIlIIlIIlllIlIlIlllIlllIIIIlllIlIIIIIllIllllIllIIIIIIlIlIIIIIIIlllIIllIIIllIIIllIIIlI.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll IlIIlllIllIIlIlllIlIIlIIlIIIlllIIIllIlIllllllIlllIIIIIIlIlIIIIllIIlllIIlIlIIIIlllllII;
   @NotNull
   private lIlIIlIIlllIlIlIlllIlllIIIIlllIlIIIIIllIllllIllIIIIIIlIlIIIIIIIlllIIllIIIllIIIllIIIlI.IIlllIlIIIlllllllIIlllllIIIlIIllIIlllIlllllIIlIllllIIlllIIllllIIlIlIllllIllIlllllIlll llIllIllIllllllIllIlIIIlIllIIlIlIllIllIllIIIllIIlIlIIIllllllllIllIlllllIlIIlIlIlllllI;
   private int lIIIIIIlllIlllllIlllIllIIIlIlllIllIlIllIIIlllIlIllIlIllllllIIlIIlIlllIIIlIIIlIIlIlIIl;
   @NotNull
   private lIlIIlIIlllIlIlIlllIlllIIIIlllIlIIIIIllIllllIllIIIIIIlIlIIIIIIIlllIIllIIIllIIIllIIIlI.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI[] lllIlIIIIIllIIIIlllIlllIIIlllIllllIIIlIIlIlIIlllIIIIIlIllIlIlIlllIlIIlllIIlIlIIlllIlI;
   private int lIIlIlIlIllIlIIIlllIllllIllIIlllllIlIlIIlIIlIIlIIlllIlllIIllIIlllIIIIIlIIIIIlIlllllIl;
   @NotNull
   private final ArrayList<String> lIlIIIlIlIllllIlIIllIIllIIIIllllIIlIIlllIlIIIlIIlIIIlllIlIllIIlIllllIIIlIlIllIIllIlll;
   @NotNull
   private final Map<String, Integer> IIllIlIIIIlIllllllllllIlIIllIIIIllIlIllIlllIIlIIlIIIIIlIlIIlIlIIlIllIllIIIIIllllIlIIl;
   @NotNull
   private final Map<String, Integer> llIIlIIIlIlIlIIIllIlIlllllllllIllIlIlIIIlIlIllIllIIIllIIlllllIIllIlIIlIllllIlIllIlllI;
   private int IllIlllIlIIlIlIllIlllIlIlIIIIIIIllllllIIIIIllIIIlIlIllllIlllIllIllllIllllIlllllIllIIl;
   @NotNull
   private final List<Pair<BlockPos, Vec3>> IlIlIlIIIIIlIllllllIllIIIIllIlIIlIIIlllllIllIIlIIlIIIllIlIlIIllIlIIllIIllllIlIIllIlIl;
   @NotNull
   private BlockPos IIllllIllllIIIIllIIlIllIIlIllIlIlllIlIlIlIIIllIllIllIllIlIIIlllIlllIlIllllIlIIlIIllll;
   @NotNull
   private Vec3 IIllIlIlIlIIlIIIlIIIIlIlIllllIlIlIIIIlIIlIIlIIlllIllllllIlIIIlIllIllIlllIlIllIllIllIl;
   private int llIIllIIllIlIIlIIllllIlIlIIllIlIIIlIIlIIIIlIIIIllIllllIIlIIlllIllIllIlIllIIlllIlIlIlI;
   private boolean IllIIlllIIIlllllIlIIIllllIllIIlIIIIIlIIIIIIlIlllllllIIIlllIIllllIlIlIlIIlIlIIlllIllll;
   private boolean lllllIllllIlIIIIIIlllIIllllllIlIlIIlIIllIIlllllIIlIIIIIIlllllIIllllllllIIIlllIlllllll;
   private boolean llllllIIIlIlIIIllllIIIIllIIlIlIlIIIlIIlIlIIIlllIlIllIlllIIllIlIIIIIllIlIlIlIlllllllIl;
   @NotNull
   private final me.octo.client.utils.lIIllIIIlllIIIlIIIIllllllIIlllIIllllIIIllllllllIIlIIIlllIllllIlllIllIIIIIIllIIIlllIlI lIIIIIllIllIllIllllIIlllIlIlllIIIlIllIlIlIIIIIIIIlIIllllIIIIIIIllIlIlIIIlIlIllIllIlll;
   private int IIllIllIlllIlllIIllIlIIlllIlIIlIIIIIIIlIllIlIlIlIIIlIIIlllIIIIlIllIlIlIlllIIIllIllIll;
   private boolean IIlllllIlIIlIllIllllIlIIlIIIlllllIIllIlIlIlIIIIlllIIlllIllIllIIIIIllllIIIIllllIIlIlII;
   @NotNull
   private String IIlllllIlIlIIIIIlIIlllllIIIIllIlIIIIllIIllIIIIllIIIIIIIIlllIllIllIlIllIIlllIlllIlIlll;
   @NotNull
   private static me.octo.client.utils.lIIllIIIlllIIIlIIIIllllllIIlllIIllllIIIllllllllIIlIIIlllIllllIlllIllIIIIIIllIIIlllIlI llIlIIlIlIIllIlIIIlIIlIlIIIlIlIIIIIIIIIllllIlIllIIlIIlIllIIIIIIlIlIllIIIllIlllllIlllI;
   private static boolean lIllIIllIlllIlIlllIllIlIlIIIllllllllllIlllIllIlIIlIIlllIlIIlllIlIIIlllIIllIIllIllIlII;
   private static String[] c;
   private static String[] d;

   public lIlIIlIIlllIlIlIlllIlllIIIIlllIlIIIIIllIllllIllIIIIIIlIlIIIIIIIlllIIllIIIllIIIllIIIlI() {
      short var10001 = -4601;
      short var10002 = 18881;
      super("Auto Forge");
      me.octo.client.utils.lllIlIIllIlIIIIIllllIllIlllllIlIIIIIIlIlIllIIlIIlllIllIlllllIIIIIIlIIIIIlIllllIlllIll[] var10000 = IIlIIIIllllllIIlIIIIIIlIllIlllIllIllIlIIllIIlIllIlIIIlIIlIllllllllIIllIllIllIIllIlllI.s();
      this.llIllIllIllllllIllIlIIIlIllIIlIlIllIllIllIIIllIIlIlIIIllllllllIllIlllllIlIIlIlIlllllI = lIlIIlIIlllIlIlIlllIlllIIIIlllIlIIIIIllIllllIllIIIIIIlIlIIIIIIIlllIIllIIIllIIIllIIIlI.IIlllIlIIIlllllllIIlllllIIIlIIllIIlllIlllllIIlIllllIIlllIIllllIIlIlIllllIllIlllllIlll.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl;
      this.lllIlIIIIIllIIIIlllIlllIIIlllIllllIIIlIIlIlIIlllIIIIIlIllIlIlIlllIlIIlllIIlIlIIlllIlI = new lIlIIlIIlllIlIlIlllIlllIIIIlllIlIIIIIllIllllIllIIIIIIlIlIIIIIIIlllIIllIIIllIIIllIIIlI.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI[7];
      this.lIlIIIlIlIllllIlIIllIIllIIIIllllIIlIIlllIlIIIlIIlIIIlllIlIllIIlIllllIIIlIlIllIIllIlll = new ArrayList<>();
      this.IIllIlIIIIlIllllllllllIlIIllIIIIllIlIllIlllIIlIIlIIIIIlIlIIlIlIIlIllIllIIIIIllllIlIIl = new LinkedHashMap<>();
      this.llIIlIIIlIlIlIIIllIlIlllllllllIllIlIlIIIlIlIllIllIIIllIIlllllIIllIlIIlIllllIlIllIlllI = new LinkedHashMap<>();
      this.IllIlllIlIIlIlIllIlllIlIlIIIIIIIllllllIIIIIllIIIlIlIllllIlllIllIllllIllllIlllllIllIIl = 500;
      Pair[] var2 = new Pair[]{
         new Pair(new BlockPos(22, 150, -88), new Vec3(23.5, 152.5, -87.5)),
         new Pair(new BlockPos(-22, 150, -80), new Vec3(-22.5, 152.5, -79.5)),
         new Pair(new BlockPos(22, 150, -58), new Vec3(23.5, 152.5, -57.5)),
         new Pair(new BlockPos(-22, 150, -50), new Vec3(-22.5, 152.5, -49.5))
      };
      this.IlIlIlIIIIIlIllllllIllIIIIllIlIIlIIIlllllIllIIlIIlIIIllIlIlIIllIlIIllIIllllIlIIllIlIl = CollectionsKt.listOf(var2);
      BlockPos var3 = BlockPos.ZERO;
      short var10004 = -4589;
      short var10005 = 23099;
      Intrinsics.checkNotNullExpressionValue(BlockPos.ZERO, "ZERO");
      this.IIllllIllllIIIIllIIlIllIIlIllIlIlllIlIlIlIIIllIllIllIllIlIIIlllIlllIlIllllIlIIlIIllll = var3;
      Vec3 var4 = Vec3.ZERO;
      var10004 = -4605;
      var10005 = -11385;
      Intrinsics.checkNotNullExpressionValue(Vec3.ZERO, "ZERO");
      this.IIllIlIlIlIIlIIIlIIIIlIlIllllIlIlIIIIlIIlIIlIIlllIllllllIlIIIlIllIllIlllIlIllIllIllIl = var4;
      me.octo.client.utils.lllIlIIllIlIIIIIllllIllIlllllIlIIIIIIlIlIllIIlIIlllIllIlllllIIIIIIlIIIIIlIllllIlllIll[] var1 = var10000;
      this.lIIIIIllIllIllIllllIIlllIlIlllIIIlIllIlIlIIIIIIIIlIIllllIIIIIIIllIlIlIIIlIlIllIllIlll = new me.octo.client.utils.lIIllIIIlllIIIlIIIIllllllIIlllIIllllIIIllllllllIIlIIIlllIllllIlllIllIIIIIIllIIIlllIlI();
      this.IIlllllIlIlIIIIIlIIlllllIIIIllIlIIIIllIIllIIIIllIIIIIIIIlllIllIllIlIllIIlllIlllIlIlll = "";
      if (var1 != null) {
         me.octo.client.utils.lllIlIIllIlIIIIIllllIllIlllllIlIIIIIIlIlIllIIlIIlllIllIlllllIIIIIIlIIIIIlIllllIlllIll.b(
            new me.octo.client.utils.lllIlIIllIlIIIIIllllIllIlllllIlIIIIIIlIlIllIIlIIlllIllIlllllIIIIIIlIIIIIlIllllIlllIll[2]
         );
      }
   }

   @Override
   public void g() {
      me.octo.client.utils.lllIlIIllIlIIIIIllllIllIlllllIlIIIIIIlIlIllIIlIIlllIllIlllllIIIIIIlIIIIIlIllllIlllIll[] var1 = IIlIIIIllllllIIlIIIIIIlIllIlllIllIllIlIIllIIlIllIlIIIlIIlIllllllllIIllIllIllIIllIlllI.s();
      int var2 = lIlIIlIIlllIlIlIlllIlllIIIIlllIlIIIIIllIllllIllIIIIIIlIlIIIIIIIlllIIllIIIllIIIllIIIlI$IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII[this.c().ordinal()];
      if (var1 != null) {
         if (var2 == 1) {
            this.p();
            this.q();
         }
         return;
      }

      switch (var2) {
         case 1:
            if (this.f() && lIlIIlIIlllIlIlIlllIlllIIIIlllIlIIIIIllIllllIllIIIIIIlIlIIIIIIIlllIIllIIIllIIIllIIIlI$IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl[this.e().a().ordinal()] == 1) {
               this.p();
            }
            return;
         case 2:
            if (this.llIllIllIllllllIllIlIIIlIllIIlIlIllIllIllIIIllIIlIlIIIllllllllIllIlllllIlIIlIlIlllllI == IIlllIlIIIlllllllIIlllllIIIlIIllIIlllIlllllIIlIllllIIlllIIllllIIlIlIllllIllIlllllIlll.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII) {
               this.q();
               return;
            }
            if (me.octo.client.utils.player.IllIIlIIIIlIIIlIlIlllllIIIIlllllIlIllIllIIllIIlllIllllIIIlIIIllIIlIIIIllIlIlIIIlllIll.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.K() != this.lIIIIIIlllIlllllIlllIllIIIlIlllIllIlIllIIIlllIlIllIlIllllllIIlIIlIlllIIIlIIIlIIlIlIIl) {
               me.octo.client.utils.player.IllIIlIIIIlIIIlIlIlllllIIIIlllllIlIllIllIIllIIlllIllllIIIlIIIllIIlIIIIllIlIlIIIlllIll.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.b(this.lIIIIIIlllIlllllIlllIllIIIlIlllIllIlIllIIIlllIlIllIlIllllllIIlIIlIlllIIIlIIIlIIlIlIIl);
               return;
            }
            if (me.octo.client.utils.IlIIIllIllIIIIIIIIllIIIIIlIlIIIlIllIlllIlIlIlIIIllIlIIIlIIlIlIllIllIIlllIlllIllllIlIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.b(this.IIllIlIlIlIIlIIIlIIIIlIlIllllIlIlIIIIlIIlIIlIIlllIllllllIlIIIlIllIllIlllIlIllIllIllIl, true) < 3.5) {
               me.octo.client.utils.player.llIIlllIIllIlllllllIllIlIIIIllllllIlIlIIllllllIllllIIIIlIIIlllllIlllIlIIlIlIllIIIlIIl.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.t();
               if (!IllllllIllIIIllIllIIlIIIllIllIlIlIlIllllllllIIlllIllllIllIlIIIIlIIlIIIlIIlIlIIlIIIIlI.IllIlllIlIIlIlIllIlllIlIlIIIIIIIllllllIIIIIllIIIlIlIllllIlllIllIllllIllllIlllllIllIIl.e().d()) {
                  IllllllIllIIIllIllIIlIIIllIllIlIlIlIllllllllIIlllIllllIllIlIIIIlIIlIIIlIIlIlIIlIIIIlI.IllIlllIlIIlIlIllIlllIlIlIIIIIIIllllllIIIIIllIIIlIlIllllIlllIllIllllIllllIlllllIllIIl.e().k();
               }
            } else {
               if (IllllllIllIIIllIllIIlIIIllIllIlIlIlIllllllllIIlllIllllIllIlIIIIlIIlIIIlIIlIlIIlIIIIlI.IllIlllIlIIlIlIllIlllIlIlIIIIIIIllllllIIIIIllIIIlIlIllllIlllIllIllllIllllIlllllIllIIl.e().d()) {
                  IllIllllIlIllIIIlIlIlIllllllllIlIlIIllIIIIIllllIIlllIllIlIlIIIIIlIlllIlllIllIIlllllll.a(IllllllIllIIIllIllIIlIIIllIllIlIlIlIllllllllIIlllIllllIllIlIIIIlIIlIIIlIIlIlIIlIIIIlI.IllIlllIlIIlIlIllIlllIlIlIIIIIIIllllllIIIIIllIIIlIlIllllIlllIllIllllIllllIlllllIllIIl.e(), this.IIllllIllllIIIIllIIlIllIIlIllIlIlllIlIlIlIIIllIllIllIllIlIIIlllIlllIlIllllIlIIlIIllll, null, false, 6, null);
               }
               IllllllIllIIIllIllIIlIIIllIllIlIlIlIllllllllIIlllIllllIllIlIIIIlIIlIIIlIIlIlIIlIIIIlI.IllIlllIlIIlIlIllIlllIlIlIIIIIIIllllllIIIIIllIIIlIlIllllIlllIllIllllIllllIlllllIllIIl.e().c(false);
            }
            break;
         case 3:
            if (this.llIllIllIllllllIllIlIIIlIllIIlIlIllIllIllIIIllIIlIlIIIllllllllIllIlllllIlIIlIlIlllllI == IIlllIlIIIlllllllIIlllllIIIlIIllIIlllIlllllIIlIllllIIlllIIllllIIlIlIllllIllIlllllIlll.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII) {
               this.q();
               return;
            }
            if (this.lllllIllllIlIIIIIIlllIIllllllIlIlIIlIIllIIlllllIIlIIIIIIlllllIIllllllllIIIlllIlllllll) {
               if (this.lIIIIIllIllIllIllllIIlllIlIlllIIIlIllIlIlIIIIIIIIlIIllllIIIIIIIllIlIlIIIlIlIllIllIlll.a(Long.valueOf(this.llllllIIIlIlIIIllllIIIIllIIlIlIlIIIlIIlIlIIIlllIlIllIlllIIllIlIIIIIllIlIlIlIlllllllIl ? 2500L : 6000L))) {
                  this.o();
               }
               return;
            }
            if (me.octo.client.utils.player.IllIIlIIIIlIIIlIlIlllllIIIIlllllIlIllIllIIllIIlllIllllIIIlIIIllIIlIIIIllIlIlIIIlllIll.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.K() != this.llIIllIIllIlIIlIIllllIlIlIIllIlIIIlIIlIIIIlIIIIllIllllIIlIIlllIllIllIlIllIIlllIlIlIlI) {
               me.octo.client.utils.player.IllIIlIIIIlIIIlIlIlllllIIIIlllllIlIllIllIIllIIlllIllllIIIlIIIllIIlIIIIllIlIlIIIlllIll.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.b(this.llIIllIIllIlIIlIIllllIlIlIIllIlIIIlIIlIIIIlIIIIllIllllIIlIIlllIllIllIlIllIIlllIlIlIlI);
               return;
            }
            if (me.octo.client.utils.player.IIIIIIIIlIIIIIlIlllIllllIllllIlIlllIIllIIlllIIIlIIIlllIlIlIlIIlllIIlllIIIIIlIIIlIIllI.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.g() == null && this.d().a(Integer.valueOf(this.IllIlllIlIIlIlIllIlllIlIlIIIIIIIllllllIIIIIllIIIlIlIllllIlllIllIllllIllllIlllllIllIIl))
               && me.octo.client.utils.player.IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.j()) {
               this.s();
            }
            return;
         case 4:
            if (me.octo.client.utils.player.IIIIIIIIlIIIIIlIlllIllllIllllIlIlllIIllIIlllIIIlIIIlllIlIlIlIIlllIIlllIIIIIlIIIlIIllI.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.g() != null) {
               me.octo.client.utils.player.IllIIlIllIIIllIlIIlIIIlllllllllIIIIIIIIIlIlllIIIlIlIIIlIlIIlllIIIlIllllIIlIlIIlIlllIl.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.g();
               return;
            }
            if (this.IllIIlllIIIlllllIlIIIllllIllIIlIIIIIlIIIIIIlIlllllllIIIlllIIllllIlIlIlIIlIlIIlllIllll) {
               if (this.d().a(Integer.valueOf(1000))) {
                  this.n();
               }
               return;
            }
            break;
         default:
            return;
      }

      me.octo.client.utils.player.IllIIlIllIIIllIlIIlIIIlllllllllIIIIIIIIIlIlllIIIlIlIIIlIlIIlllIIIlIllllIIlIlIIlIlllIl.a(this.IIllIlIlIlIIlIIIlIIIIlIlIllllIlIlIIIIlIIlIIlIIlllIllllllIlIIIlIllIllIlllIlIllIllIllIl);
      EntityHitResult var3 = me.octo.client.utils.player.IllIIlIIIIlIIIlIlIlllllIIIIlllllIlIllIllIIllIIlllIllllIIIlIIIllIIlIIIIllIlIlIIIlllIll.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.H();
      if (var3 != null) {
         me.octo.client.utils.IlIIIllIllIIIIIIIIllIIIIIlIlIIIlIllIlllIlIlIlIIIllIlIIIlIIlIlIllIllIIlllIlllIllllIlIl var4 = me.octo.client.utils.IlIIIllIllIIIIIIIIllIIIIIlIlIIIlIllIlllIlIlIlIIIllIlIIIlIIlIlIllIllIIlllIlllIllllIlIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl;
         Vec3 var5 = this.IIllIlIlIlIIlIIIlIIIIlIlIllllIlIlIIIIlIIlIIlIIlllIllllllIlIIIlIllIllIlllIlIllIllIllIl;
         Entity var6 = var3.getEntity();
         Intrinsics.checkNotNullExpressionValue(var6, "getEntity(...)");
         if (var4.c(var5, me.octo.client.utils.player.IIlllIlIIIlllllllIIlllllIIIlIIllIIlllIlllllIIlIllllIIlllIIllllIIlIlIllllIllIlllllIlll.a(var6)) < 0.2 && this.d().a(Integer.valueOf(1000))) {
            me.octo.client.utils.player.IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.j();
            this.d().f();
         }
      }
   }

   @Override
   public void b(@NotNull me.octo.client.events.impl.llIlIllIllIllIlIllllIIlIlllIIIlllIlIllIllIIlIIIlIIlIIllllllIIlIlIIllIIIlIlIllIIllIllI var1) {
      me.octo.client.utils.lllIlIIllIlIIIIIllllIllIlllllIlIIIIIIlIlIllIIlIIlllIllIlllllIIIIIIlIIIIIlIllllIlllIll[] var2 = IIlIIIIllllllIIlIIIIIIlIllIlllIllIllIlIIllIIlIllIlIIIlIIlIllllllllIIllIllIllIIllIlllI.s();
      Intrinsics.checkNotNullParameter(var1, "event");
      if (var2 != null) {
         return;
      }
      String var3 = var1.k();
      if (var3 == null) {
         return;
      }
      List<Slot> var4 = var1.m();
      if (var4 == null) {
         return;
      }

      switch (lIlIIlIIlllIlIlIlllIlllIIIIlllIlIIIIIllIllllIllIIIIIIlIlIIIIIIIlllIIllIIIllIIIllIIIlI$IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII[this.c().ordinal()]) {
         case 2:
            if (Intrinsics.areEqual(var3, "The Forge")) {
               this.llIllIllIllllllIllIlIIIlIllIIlIlIllIllIllIIIllIIlIlIIIllllllllIllIlllllIlIIlIlIlllllI = IIlllIlIIIlllllllIIlllllIIIlIIllIIlllIlllllIIlIllllIIlllIIllllIIlIlIllllIllIlllllIlll.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII;
            }
            return;
         case 3:
            if (Intrinsics.areEqual(var3, "The Forge")) {
               this.llIllIllIllllllIllIlIIIlIllIIlIlIllIllIllIIIllIIlIlIIIllllllllIllIlllllIlIIlIlIlllllI = IIlllIlIIIlllllllIIlllllIIIlIIllIIlllIlllllIIlIllllIIlllIIllllIIlIlIllllIllIlllllIlll.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII;
               return;
            }
            if (this.lllllIllllIlIIIIIIlllIIllllllIlIlIIlIIllIIlllllIIlIIIIIIlllllIIllllllllIIIlllIlllllll || !StringsKt.contains(var3, "Abiphone", false) || !this.d().a(Integer.valueOf(this.IllIlllIlIIlIlIllIlllIlIlIIIIIIIllllllIIIIIllIIIlIlIllllIlllIllIllllIllllIlllllIllIIl))) {
               return;
            }
            for (Slot var6 : var4) {
               me.octo.client.utils.IIllIIIlIllllIlIlIIIlIIIlIIIlIIllIIllIIlIllIIIIlIlIIllIIllIIllllIlIIllIIIIIIllIllIlll var7 = me.octo.client.utils.IIllIIIlIllllIlIlIIIlIIIlIIIlIIllIIllIIlIllIIIIlIlIIllIIllIIllllIlIIllIIIIIIllIllIlll.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI;
               String var8 = var6.getItem().getHoverName().getString();
               Intrinsics.checkNotNullExpressionValue(var8, "getString(...)");
               if (StringsKt.contains(var7.a(var8), "Fred", false)) {
                  me.octo.client.utils.player.IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.a(var6.index, 0, ContainerInput.PICKUP);
                  this.lllllIllllIlIIIIIIlllIIllllllIlIlIIlIIllIIlllllIIlIIIIIIlllllIIllllllllIIIlllIlllllll = true;
                  this.llllllIIIlIlIIIllllIIIIllIIlIlIlIIIlIIlIlIIIlllIlIllIlllIIllIlIIIIIllIlIlIlIlllllllIl = false;
                  this.lIIIIIllIllIllIllllIIlllIlIlllIIIlIllIlIlIIIIIIIIlIIllllIIIIIIIllIlIlIIIlIlIllIllIlll.f();
                  this.s();
                  return;
               }
            }
            return;
         case 5:
            if (!this.d().a(Integer.valueOf(this.IllIlllIlIIlIlIllIlllIlIlIIIIIIIllllllIIIIIllIIIlIlIllllIlllIllIllllIllllIlllllIllIIl))) {
               return;
            }
            boolean var5 = false;
            for (int var6 = 0; var6 < 7; ++var6) {
               Slot var7 = null;
               for (Slot var8 : var4) {
                  if (var8.index == 10 + var6) {
                     var7 = var8;
                     break;
                  }
               }
               if (var7 == null) {
                  continue;
               }
               me.octo.client.utils.player.IlIllIIllIIIlllIlIIlIlIIIIIIlIIlIIlllIIIlIllIllllIlIIlIIlllIIIllIllIllIIlIIIlllllIllI var9 = me.octo.client.utils.player.IlIllIIllIIIlllIlIIlIlIIIIIIlIIlIIlllIIIlIllIllllIlIIlIIlllIIIllIllIllIIlIIIlllllIllI.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI;
               ItemStack var10 = var7.getItem();
               Intrinsics.checkNotNullExpressionValue(var10, "getItem(...)");
               Iterable<Component> var11 = var9.d(var10);
               if (var11 instanceof Collection<?> var12 && var12.isEmpty()) {
                  continue;
               }
               boolean var13 = false;
               for (Component var14 : var11) {
                  me.octo.client.utils.IIllIIIlIllllIlIlIIIlIIIlIIIlIIllIIllIIlIllIIIIlIlIIllIIllIIllllIlIIllIIIIIIllIllIlll var15 = me.octo.client.utils.IIllIIIlIllllIlIlIIIlIIIlIIIlIIllIIllIIlIllIIIIlIlIIllIIllIIllllIlIIllIIIIIIllIllIlll.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI;
                  String var16 = var14.getString();
                  Intrinsics.checkNotNullExpressionValue(var16, "getString(...)");
                  if (StringsKt.contains(var15.a(var16), "Completed", false)) {
                     var13 = true;
                     break;
                  }
               }

               if (var13) {
                  me.octo.client.utils.IIllIIIlIllllIlIlIIIlIIIlIIIlIIllIIllIIlIllIIIIlIlIIllIIllIIllllIlIIllIIIIIIllIllIlll var14 = me.octo.client.utils.IIllIIIlIllllIlIlIIIlIIIlIIIlIIllIIllIIlIllIIIIlIlIIllIIllIIllllIlIIllIIIIIIllIllIlll.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI;
                  String var15 = var7.getItem().getHoverName().getString();
                  Intrinsics.checkNotNullExpressionValue(var15, "getString(...)");
                  String var16 = var14.a(var15);
                  Map<String, Integer> var17 = this.IIllIlIIIIlIllllllllllIlIIllIIIIllIlIllIlllIIlIIlIIIIIlIlIIlIlIIlIllIllIIIIIllllIlIIl;
                  Integer var18 = this.IIllIlIIIIlIllllllllllIlIIllIIIIllIlIllIlllIIlIIlIIIIIlIlIIlIlIIlIllIllIIIIIllllIlIIl.get(var16);
                  var17.put(var16, (var18 == null ? 0 : var18) + 1);
                  var5 = true;
               }
            }
            if (var5) {
               me.octo.client.utils.player.IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.a(48, 0, ContainerInput.PICKUP);
            }
            this.a(IlIlIIIllIIlIIlllIlIlIlIIlIIIlIllIllIIIllIIlIlIIllIIlIIlIlllIIIlllIlIIlIIIIlIllIlIlII.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll.IlIIlllIllIIlIlllIlIIlIIlIIIlllIIIllIlIllllllIlllIIIIIIlIlIIIIllIIlllIIlIlIIIIlllllII);
            this.s();
            return;
         case 4:
            break;
         default:
            return;
      }

      if (this.llIllIllIllllllIllIlIIIlIllIIlIlIllIllIllIIIllIIlIlIIIllllllllIllIlllllIlIIlIlIlllllI == IIlllIlIIIlllllllIIlllllIIIlIIllIIlllIlllllIIlIllllIIlllIIllllIIlIlIllllIllIlllllIlll.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI) {
         if (Intrinsics.areEqual(var3, "The Forge")) {
            this.r();
            return;
         }
         if (this.IIlllllIlIIlIllIllllIlIIlIIIlllllIIllIlIlIlIIIIlllIIlllIllIllIIIIIllllIIIIllllIIlIlII) {
            if (!Intrinsics.areEqual(var3, this.IIlllllIlIlIIIIIlIIlllllIIIIllIlIIIIllIIllIIIIllIIIIIIIIlllIllIllIlIllIIlllIlllIlIlll) || this.d().a(Integer.valueOf(2000))) {
               this.IIlllllIlIIlIllIllllIlIIlIIIlllllIIllIlIlIlIIIIlllIIlllIllIllIIIIIllllIIIIllllIIlIlII = false;
               this.d().f();
            }
            return;
         }
         if (!this.d().a(Integer.valueOf(200))) {
            return;
         }
         me.octo.client.utils.player.IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.a(48, 0, ContainerInput.PICKUP);
         this.IIlllllIlIlIIIIIlIIlllllIIIIllIlIIIIllIIllIIIIllIIIIIIIIlllIllIllIlIllIIlllIlllIlIlll = var3;
         this.IIlllllIlIIlIllIllllIlIIlIIIlllllIIllIlIlIlIIIIlllIIlllIllIllIIIIIllllIIIIllllIIlIlII = true;
         this.d().f();
         return;
      }

      if (!this.d().a(Integer.valueOf(this.IllIlllIlIIlIlIllIlllIlIlIIIIIIIllllllIIIIIllIIIlIlIllllIlllIllIllllIllllIlllllIllIIl))) {
         return;
      }
      switch (lIlIIlIIlllIlIlIlllIlllIIIIlllIlIIIIIllIllllIllIIIIIIlIlIIIIIIIlllIIllIIIllIIIllIIIlI$IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl[this.llIllIllIllllllIllIlIIIlIllIIlIlIllIllIllIIIllIIlIlIIIllllllllIllIlllllIlIIlIlIlllllI.ordinal()]) {
         case 1: {
            if (!Intrinsics.areEqual(var3, "The Forge")) {
               return;
            }
            for (int var7 = this.lIIlIlIlIllIlIIIlllIllllIllIIlllllIlIlIIlIIlIIlIIlllIlllIIllIIlllIIIIIlIIIIIlIlllllIl; var7 < 7; ++var7) {
               IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI var8 = this.lllIlIIIIIllIIIIlllIlllIIIlllIllllIIIlIIlIlIIlllIIIIIlIllIlIlIlllIlIIlllIIlIlIIlllIlI[var7];
               if (var8 == null || this.lIlIIIlIlIllllIlIIllIIllIIIIllllIIlIIlllIlIIIlIIlIIIlllIlIllIIlIllllIIIlIlIllIIllIlll.contains(var8.d())) {
                  continue;
               }
               Slot var9 = CollectionsKt.getOrNull(var4, 10 + var7);
               if (var9 == null || !var9.hasItem()) {
                  continue;
               }
               me.octo.client.utils.IIllIIIlIllllIlIlIIIlIIIlIIIlIIllIIllIIlIllIIIIlIlIIllIIllIIllllIlIIllIIIIIIllIllIlll var10 = me.octo.client.utils.IIllIIIlIllllIlIlIIIlIIIlIIIlIIllIIllIIlIllIIIIlIlIIllIIllIIllllIlIIllIIIIIIllIllIlll.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI;
               String var11 = var9.getItem().getHoverName().getString();
               Intrinsics.checkNotNullExpressionValue(var11, "getString(...)");
               if (StringsKt.contains(var10.a(var11), "Slot #", false)) {
                  me.octo.client.utils.player.IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.a(var9.index, 0, ContainerInput.PICKUP);
                  this.lIIlIlIlIllIlIIIlllIllllIllIIlllllIlIlIIlIIlIIlIIlllIlllIIllIIlllIIIIIlIIIIIlIlllllIl = var7;
                  this.llIllIllIllllllIllIlIIIlIllIIlIlIllIllIllIIIllIIlIlIIIllllllllIllIlllllIlIIlIlIlllllI = IIlllIlIIIlllllllIIlllllIIIlIIllIIlllIlllllIIlIllllIIlllIIllllIIlIlIllllIllIlllllIlll.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl;
                  this.s();
                  return;
               }
            }

            LocalPlayer var7 = this.a().player;
            if (var7 != null) {
               var7.closeContainer();
            }
            me.octo.client.utils.lIlIIlIlIlIlllIlllIIlllIlIllIIIIIlllIIIIllIIlllIlllllllIllIllIIIIlllIIlIIllIlllIIIlll.a("auto_forge_complete", MapsKt.mapOf(
               TuplesKt.to("claimed", MapsKt.toMap(this.IIllIlIIIIlIllllllllllIlIIllIIIIllIlIllIlllIIlIIlIIIIIlIlIIlIlIIlIllIllIIIIIllllIlIIl)),
               TuplesKt.to("started", MapsKt.toMap(this.llIIlIIIlIlIlIIIllIlIlllllllllIllIlIlIIIlIlIllIllIIIllIIlllllIIllIlIIlIllllIlIllIlllI))
            ), false, true);
            this.a(true);
            return;
         }
         case 2: {
            if (!StringsKt.startsWith(var3, "Select Process", false)) {
               return;
            }
            IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI var7 = this.lllIlIIIIIllIIIIlllIlllIIIlllIllllIIIlIIlIlIIlllIIIIIlIllIlIlIlllIlIIlllIIlIlIIlllIlI[this.lIIlIlIlIllIlIIIlllIllllIllIIlllllIlIlIIlIIlIIlIIlllIlllIIllIIlllIIIIIlIIIIIlIlllllIl];
            if (var7 == null) {
               this.r();
               return;
            }
            me.octo.client.utils.player.IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.a(var7.b(), 0, ContainerInput.PICKUP);
            this.llIllIllIllllllIllIlIIIlIllIIlIlIllIllIllIIIllIIlIlIIIllllllllIllIlllllIlIIlIlIlllllI = IIlllIlIIIlllllllIIlllllIIIlIIllIIlllIlllllIIlIllllIIlllIIllllIIlIlIllllIllIlllllIlll.lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI;
            this.s();
            return;
         }
         case 3: {
            IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI var7 = this.lllIlIIIIIllIIIIlllIlllIIIlllIllllIIIlIIlIlIIlllIIIIIlIllIlIlIlllIlIIlllIIlIlIIlllIlI[this.lIIlIlIlIllIlIIIlllIllllIllIIlllllIlIlIIlIIlIIlIIlllIlllIIllIIlllIIIIIlIIIIIlIlllllIl];
            if (var7 == null) {
               this.r();
               return;
            }
            if (!Intrinsics.areEqual(var3, var7.a())) {
               return;
            }
            for (Slot var9 : var4) {
               if (var9.hasItem()) {
                  me.octo.client.utils.player.IlIllIIllIIIlllIlIIlIlIIIIIIlIIlIIlllIIIlIllIllllIlIIlIIlllIIIllIllIllIIlIIIlllllIllI var10 = me.octo.client.utils.player.IlIllIIllIIIlllIlIIlIlIIIIIIlIIlIIlllIIIlIllIllllIlIIlIIlllIIIllIllIllIIlIIIlllllIllI.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI;
                  ItemStack var11 = var9.getItem();
                  Intrinsics.checkNotNullExpressionValue(var11, "getItem(...)");
                  if (Intrinsics.areEqual(var10.b(var11), var7.d())) {
                     me.octo.client.utils.player.IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.a(var9.index, 0, ContainerInput.PICKUP);
                     this.llIllIllIllllllIllIlIIIlIllIIlIlIllIllIllIIIllIIlIlIIIllllllllIllIlllllIlIIlIlIlllllI = IIlllIlIIIlllllllIIlllllIIIlIIllIIlllIlllllIIlIllllIIlllIIllllIIlIlIllllIllIlllllIlll.IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII;
                     this.s();
                     return;
                  }
               }
            }
            return;
         }
         case 4: {
            IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI var7 = this.lllIlIIIIIllIIIIlllIlllIIIlllIllllIIIlIIlIlIIlllIIIIIlIllIlIlIlllIlIIlllIIlIlIIlllIlI[this.lIIlIlIlIllIlIIIlllIllllIllIIlllllIlIlIIlIIlIIlIIlllIlllIIllIIlllIIIIIlIIIIIlIlllllIl];
            if (var7 == null) {
               this.r();
               return;
            }
            Slot var8 = null;
            for (Slot var9 : var4) {
               if (var9.hasItem()) {
                  me.octo.client.utils.IIllIIIlIllllIlIlIIIlIIIlIIIlIIllIIllIIlIllIIIIlIlIIllIIllIIllllIlIIllIIIIIIllIllIlll var10 = me.octo.client.utils.IIllIIIlIllllIlIlIIIlIIIlIIIlIIllIIllIIlIllIIIIlIlIIllIIllIIllllIlIIllIIIIIIllIllIlll.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI;
                  String var11 = var9.getItem().getHoverName().getString();
                  Intrinsics.checkNotNullExpressionValue(var11, "getString(...)");
                  if (Intrinsics.areEqual(StringsKt.trim(var10.a(var11)).toString(), "Confirm")) {
                     var8 = var9;
                     break;
                  }
               }
            }

            if (var8 == null) {
               return;
            }
            Item var9 = Item.BY_BLOCK.get(Blocks.RED_TERRACOTTA);
            if (var9 != null && var8.getItem().is(var9)) {
               this.lIlIIIlIlIllllIlIIllIIllIIIIllllIIlIIlllIlIIIlIIlIIIlllIlIllIIlIllllIIIlIlIllIIllIlll.add(var7.d());
               if (this.IllIIlllIIIlllllIlIIIllllIllIIlIIIIIlIIIIIIlIlllllllIIIlllIIllllIlIlIlIIlIlIIlllIllll) {
                  this.llIllIllIllllllIllIlIIIlIllIIlIlIllIllIllIIIllIIlIlIIIllllllllIllIlllllIlIIlIlIlllllI = IIlllIlIIIlllllllIIlllllIIIlIIllIIlllIlllllIIlIllllIIlllIIllllIIlIlIllllIllIlllllIlll.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI;
                  this.IIlllllIlIIlIllIllllIlIIlIIIlllllIIllIlIlIlIIIIlllIIlllIllIllIIIIIllllIIIIllllIIlIlII = false;
                  this.d().f();
               } else {
                  LocalPlayer var10 = this.a().player;
                  if (var10 != null) {
                     var10.closeContainer();
                  }
                  this.r();
               }
               return;
            }

            Map<String, Integer> var10 = this.llIIlIIIlIlIlIIIllIlIlllllllllIllIlIlIIIlIlIllIllIIIllIIlllllIIllIlIIlIllllIlIllIlllI;
            String var11 = var7.c();
            Integer var12 = this.llIIlIIIlIlIlIIIllIlIlllllllllIllIlIlIIIlIlIllIllIIIllIIlllllIIllIlIIlIllllIlIllIlllI.get(var7.c());
            var10.put(var11, (var12 == null ? 0 : var12) + 1);
            me.octo.client.utils.player.IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.a(var8.index, 0, ContainerInput.PICKUP);
            this.r();
         }
      }
   }

   @Override
   public void b(@NotNull me.octo.client.events.impl.IlIIIlIlIIlIlllIlIIlIIllIllIlllllIIIlIllllIlIIIlIlIlllllIIIIIllIlllIlIlllllIlllIlIIll var1) {
      me.octo.client.utils.lllIlIIllIlIIIIIllllIllIlllllIlIIIIIIlIlIllIIlIIlllIllIlllllIIIIIIlIIIIIlIllllIlllIll[] var10000 = IIlIIIIllllllIIlIIIIIIlIllIlllIllIllIlIIllIIlIllIlIIIlIIlIllllllllIIllIllIllIIllIlllI.s();
      short var10002 = -4608;
      short var10003 = 14348;
      Intrinsics.checkNotNullParameter(var1, "event");
      me.octo.client.utils.lllIlIIllIlIIIIIllllIllIlllllIlIIIIIIlIlIllIIlIIlllIllIlllllIIIIIIlIIIIIlIllllIlllIll[] var2 = var10000;
      lIlIIlIIlllIlIlIlllIlllIIIIlllIlIIIIIllIllllIllIIIIIIlIlIIIIIIIlllIIllIIIllIIIllIIIlI var4 = this;
      if (var2 == null) {
         if (this.c()
            != IlIlIIIllIIlIIlllIlIlIlIIlIIIlIllIllIIIllIIlIlIIllIIlIIlIlllIIIlllIlIIlIIIIlIllIlIlII.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI
            )
          {
            return;
         }

         var4 = this;
      }

      if (var4.lllllIllllIlIIIIIIlllIIllllllIlIlIIlIIllIIlllllIIlIIIIIIlllllIIllllllllIIIlllIlllllll) {
         Packet var3 = var1.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI;
         boolean var5 = var3 instanceof ClientboundSystemChatPacket;
         if (var2 == null) {
            if (!var5) {
               return;
            }

            var5 = ((ClientboundSystemChatPacket)var3).overlay();
         }

         if (var2 == null) {
            if (var5) {
               return;
            }

            me.octo.client.utils.IIllIIIlIllllIlIlIIIlIIIlIIIlIIllIIllIIlIllIIIIlIlIIllIIllIIllllIlIIllIIIIIIllIllIlll var6 = me.octo.client.utils.IIllIIIlIllllIlIlIIIlIIIlIIIlIIllIIllIIlIllIIIIlIlIIllIIllIIllllIlIIllIIIIIIllIllIlll.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI;
            String var10001 = ((ClientboundSystemChatPacket)var3).content().getString();
            var10003 = -4587;
            short var10004 = -22356;
            Intrinsics.checkNotNullExpressionValue(var10001, "getString(...)");
            String var7 = var6.a(var10001);
            short var8 = -4584;
            var10002 = -8817;
            var5 = StringsKt.startsWith(var7, "[NPC] Fred", false);
         }

         if (var5) {
            this.llllllIIIlIlIIIllllIIIIllIIlIlIlIIIlIIlIlIIIlllIlIllIlllIIllIlIIIIIllIlIlIlIlllllllIl = true;
            this.lIIIIIllIllIllIllllIIlllIlIlllIIIlIllIlIlIIIIIIIIlIIllllIIIIIIIllIlIlIIIlIlIllIllIlll.f();
         }
      }
   }

   private final void n() {
      this.a(
         IlIlIIIllIIlIIlllIlIlIlIIlIIIlIllIllIIIllIIlIlIIllIIlIIlIlllIIIlllIlIIlIIIIlIllIlIlII.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI
      );
      this.llIllIllIllllllIllIlIIIlIllIIlIlIllIllIllIIIllIIlIlIIIllllllllIllIlllllIlIIlIlIlllllI = lIlIIlIIlllIlIlIlllIlllIIIIlllIlIIIIIllIllllIllIIIIIIlIlIIIIIIIlllIIllIIIllIIIllIIIlI.IIlllIlIIIlllllllIIlllllIIIlIIllIIlllIlllllIIlIllllIIlllIIllllIIlIlIllllIllIlllllIlll.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl;
      this.lllllIllllIlIIIIIIlllIIllllllIlIlIIlIIllIIlllllIIlIIIIIIlllllIIllllllllIIIlllIlllllll = false;
      this.llllllIIIlIlIIIllllIIIIllIIlIlIlIIIlIIlIlIIIlllIlIllIlllIIllIlIIIIIllIlIlIlIlllllllIl = false;
      this.s();
   }

   private final void o() {
      label21: {
         me.octo.client.utils.lllIlIIllIlIIIIIllllIllIlllllIlIIIIIIlIlIllIIlIIlllIllIlllllIIIIIIlIIIIIlIllllIlllIll[] var10000 = IIlIIIIllllllIIlIIIIIIlIllIlllIllIllIlIIllIIlIllIlIIIlIIlIllllllllIIllIllIllIIllIlllI.s();
         int var2 = this.IIllIllIlllIlllIIllIlIIlllIlIIlIIIIIIIlIllIlIlIlIIIlIIIlllIIIIlIllIlIlIlllIIIllIllIll;
         me.octo.client.utils.lllIlIIllIlIIIIIllllIllIlllllIlIIIIIIlIlIllIIlIIlllIllIlllllIIIIIIlIIIIIlIllllIlllIll[] var1 = var10000;
         this.IIllIllIlllIlllIIllIlIIlllIlIIlIIIIIIIlIllIlIlIlIIIlIIIlllIIIIlIllIlIlIlllIIIllIllIll = var2 + 1;
         lIlIIlIIlllIlIlIlllIlllIIIIlllIlIIIIIllIllllIllIIIIIIlIlIIIIIIIlllIIllIIIllIIIllIIIlI var3 = this;
         if (var1 == null) {
            if (this.IIllIllIlllIlllIIllIlIIlllIlIIlIIIIIIIlIllIlIlIlIIIlIIIlllIIIIlIllIlIlIlllIIIllIllIll >= 10) {
               llIlIIlIlIIllIlIIIlIIlIlIIIlIlIIIIIIIIIllllIlIllIIlIIlIllIIIIIIlIlIllIIIllIlllllIlllI.f();
               this.a(true);
               return;
            }

            this.lllllIllllIlIIIIIIlllIIllllllIlIlIIlIIllIIlllllIIlIIIIIIlllllIIllllllllIIIlllIlllllll = false;
            this.llllllIIIlIlIIIllllIIIIllIIlIlIlIIIlIIlIlIIIlllIlIllIlllIIllIlIIIIIllIlIlIlIlllllllIl = false;
            if (var1 != null) {
               break label21;
            }

            var3 = this;
         }

         LocalPlayer var4 = var3.a().player;
         if (var4 != null) {
            var4.closeContainer();
         }
      }

      this.s();
   }

   private final void p() {
      this.a(
         IlIlIIIllIIlIIlllIlIlIlIIlIIIlIllIllIIIllIIlIlIIllIIlIIlIlllIIIlllIlIIlIIIIlIllIlIlII.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl
      );
      this.llIllIllIllllllIllIlIIIlIllIIlIlIllIllIllIIIllIIlIlIIIllllllllIllIlllllIlIIlIlIlllllI = lIlIIlIIlllIlIlIlllIlllIIIIlllIlIIIIIllIllllIllIIIIIIlIlIIIIIIIlllIIllIIIllIIIllIIIlI.IIlllIlIIIlllllllIIlllllIIIlIIllIIlllIlllllIIlIllllIIlllIIllllIIlIlIllllIllIlllllIlll.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl;
      this.s();
   }

   private final void q() {
      this.a(
         IlIlIIIllIIlIIlllIlIlIlIIlIIIlIllIllIIIllIIlIlIIllIIlIIlIlllIIIlllIlIIlIIIIlIllIlIlII.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll.lIlIIllIIIIIIIIlIllIllIllIIIlIlllIlIlIllIlIIlllIllIIIllllllIlIlIIlIIIllIIIlIIlIIIIlll
      );
      this.s();
   }

   private final void r() {
      this.llIllIllIllllllIllIlIIIlIllIIlIlIllIllIllIIIllIIlIlIIIllllllllIllIlllllIlIIlIlIlllllI = lIlIIlIIlllIlIlIlllIlllIIIIlllIlIIIIIllIllllIllIIIIIIlIlIIIIIIIlllIIllIIIllIIIllIIIlI.IIlllIlIIIlllllllIIlllllIIIlIIllIIlllIlllllIIlIllllIIlllIIllllIIlIlIllllIllIlllllIlll.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII;
      int var1 = this.lIIlIlIlIllIlIIIlllIllllIllIIlllllIlIlIIlIIlIIlIIlllIlllIIllIIlllIIIIIlIIIIIlIlllllIl++;
      this.s();
   }

   private final void s() {
      this.IllIlllIlIIlIlIllIlllIlIlIIIIIIIllllllIIIIIllIIIlIlIllllIlllIllIllllIllllIlllllIllIIl = 500 + Random.Default.nextInt(500);
      this.d().f();
   }

   @Override
   public void j() {
      me.octo.client.utils.lllIlIIllIlIIIIIllllIllIlllllIlIIIIIIlIlIllIIlIIlllIllIlllllIIIIIIlIIIIIlIllllIlllIll[] var1 = IIlIIIIllllllIIlIIIIIIlIllIlllIllIllIlIIllIIlIllIlIIIlIIlIllllllllIIllIllIllIIllIlllI.s();
      super.j();
      this.IIllIlIIIIlIllllllllllIlIIllIIIIllIlIllIlllIIlIIlIIIIIlIlIIlIlIIlIllIllIIIIIllllIlIIl.clear();
      this.llIIlIIIlIlIlIIIllIlIlllllllllIllIlIlIIIlIlIllIllIIIllIIlllllIIllIlIIlIllllIlIllIlllI.clear();
      this.lIlIIIlIlIllllIlIIllIIllIIIIllllIIlIIlllIlIIIlIIlIIIlllIlIllIIlIllllIIIlIlIllIIllIlll.clear();
      me.octo.client.utils.lIlIIlIlIlIlllIlllIIlllIlIllIIIIIlllIIIIllIIlllIlllllllIllIllIIIIlllIIlIIllIlllIIIlll.a("auto_forge_start", MapsKt.emptyMap(), false, true);
      this.lllIlIIIIIllIIIIlllIlllIIIlllIllllIIIlIIlIlIIlllIIIIIlIllIlIlIlllIlIIlllIIlIlIIlllIlI = new IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI[7];
      for (int var2 = 1; var2 < 8; ++var2) {
         if (var1 != null || !IlIIIIlIlIllllllIIIlIllIIlllIllllIIIIlIIIIllIlIlIIIlIIIIllIIlIIllIlIlIllllllIlIllIIlI.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.b(var2)) {
            String var3 = IlIIIIlIlIllllllIIIlIllIIlllIllllIIIIlIIIIllIlIlIIIlIIIIllIIlIIllIlIlIllllllIlIllIIlI.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.a(var2);
            if (var3 != null) {
               this.lllIlIIIIIllIIIIlllIlllIIIlllIllllIIIlIIlIlIIlllIIIIIlIllIlIlIlllIlIIlllIIlIlIIlllIlI[var2 - 1] = this.b(var3);
            }
         }
         if (var1 != null) {
            break;
         }
      }

      this.lIIlIlIlIllIlIIIlllIllllIllIIlllllIlIlIIlIIlIIlIIlllIlllIIllIIlllIIIIIlIIIIIlIlllllIl = 0;
      llIlIIlIlIIllIlIIIlIIlIlIIIlIlIIIIIIIIIllllIlIllIIlIIlIllIIIIIIlIlIllIIIllIlllllIlllI.f();
      this.IIllIllIlllIlllIIllIlIIlllIlIIlIIIIIIIlIllIlIlIlIIIlIIIlllIIIIlIllIlIlIlllIIIllIllIll = 0;
      String var2 = IlIlIIlIlIlllIIIIllIlllIlIlllIlllIIlIlIllIIIllIllIllIlIllIllIIIIIIIllIllIllIlllIllIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.d().y();
      Pair<?, ?> var3;
      if (var1 != null) {
         // The original 149 -> 232 branch casts the mode string itself.
         var3 = (Pair<?, ?>)(Object)var2;
      } else {
         if (Intrinsics.areEqual(var2, "Abiphone Mode") && me.octo.client.utils.lIIllIlIIllIIIlIIlIIlIIllIIllIIIllIIIlIlIIlIlIlIlIlIllIllIlIIlIIIllIlIIIlIIlIIlIIIlII.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.u() != null) {
            this.IllIIlllIIIlllllIlIIIllllIllIIlIIIIIlIIIIIIlIlllllllIIIlllIIllllIlIlIlIIlIlIIlllIllll = true;
            me.octo.client.utils.player.IlIllIIllIIIlllIlIIlIlIIIIIIlIIlIIlllIIIlIllIllllIlIIlIIlllIIIllIllIllIIlIIIlllllIllI.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll var4 = me.octo.client.utils.lIIllIlIIllIIIlIIlIIlIIllIIllIIIllIIIlIlIIlIlIlIlIlIllIllIlIIlIIIllIlIIIlIIlIIlIIIlII.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.u();
            Intrinsics.checkNotNull(var4);
            this.llIIllIIllIlIIlIIllllIlIlIIllIlIIIlIIlIIIIlIIIIllIllllIIlIIlllIllIllIlIllIIlllIlIlIlI = var4.b();
            this.n();
            return;
         }
         this.IllIIlllIIIlllllIlIIIllllIllIIlIIIIIlIIIIIIlIlllllllIIIlllIIllllIlIlIlIIlIlIIlllIllll = false;
         var3 = CollectionsKt.random(this.IlIlIlIIIIIlIllllllIllIIIIllIlIIlIIIlllllIllIIlIIlIIIllIlIlIIllIlIIllIIllllIlIIllIlIl, Random.Default);
      }
      this.IIllllIllllIIIIllIIlIllIIlIllIlIlllIlIlIlIIIllIllIllIllIlIIIlllIlllIlIllllIlIIlIIllll = (BlockPos)var3.getFirst();
      this.IIllIlIlIlIIlIIIlIIIIlIlIllllIlIlIIIIlIIlIIlIIlllIllllllIlIIIlIllIllIlllIlIllIllIllIl = (Vec3)var3.getSecond();
      this.a(IIIIIIIIlIIIIIlIlllIllllIllllIlIlllIIllIIlllIIIlIIIlllIlIlIlIIlllIIlllIIIIIlIIIlIIllI.llIIlIIIlIlIlIIIllIlIlllllllllIllIlIlIIIlIlIllIllIIIllIIlllllIIllIlIIlIllllIlIllIlllI, 2000);
   }

   @Override
   public void k() {
      this.IIllIllIlllIlllIIllIlIIlllIlIIlIIIIIIIlIllIlIlIlIIIlIIIlllIIIIlIllIlIlIlllIIIllIllIll = 0;
      this.lllllIllllIlIIIIIIlllIIllllllIlIlIIlIIllIIlllllIIlIIIIIIlllllIIllllllllIIIlllIlllllll = false;
      this.llllllIIIlIlIIIllllIIIIllIIlIlIlIIIlIIlIlIIIlllIlIllIlllIIllIlIIIIIllIlIlIlIlllllllIl = false;
      this.IllIIlllIIIlllllIlIIIllllIllIIlIIIIIlIIIIIIlIlllllllIIIlllIIllllIlIlIlIIlIlIIlllIllll = false;
      this.IIlllllIlIIlIllIllllIlIIlIIIlllllIIllIlIlIlIIIIlllIIlllIllIllIIIIIllllIIIIllllIIlIlII = false;
      IllllllIllIIIllIllIIlIIIllIllIlIlIlIllllllllIIlllIllllIllIlIIIIlIIlIIIlIIlIlIIlIIIIlI.IllIlllIlIIlIlIllIlllIlIlIIIIIIIllllllIIIIIllIIIlIlIllllIlllIllIllllIllllIlllllIllIIl
         .e()
         .c(true);
      super.k();
   }

   private final lIlIIlIIlllIlIlIlllIlllIIIIlllIlIIIIIllIllllIllIIIIIIlIlIIIIIIIlllIIllIIIllIIIllIIIlI.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI b(
      String var1
   ) {
      me.octo.client.utils.lllIlIIllIlIIIIIllllIllIlllllIlIIIIIIlIlIllIIlIIlllIllIlllllIIIIIIlIIIIIlIllllIlllIll[] var2 = IIlIIIIllllllIIlIIIIIIlIllIlllIllIllIlIIllIIlIllIlIIIlIIlIllllllllIIllIllIllIIllIlllI.s();
      if (var2 == null) {
         IIllllIlIIIllllIlIIlIIIIIIlIlIlIIIIllIIIIllllIllIIIlllIllIlIIlllIlIIlIIllIIIIIlllllIl.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI var10000 = IIllllIlIIIllllIlIIlIIIIIIlIlIlIIIIllIIIIllllIllIIIlllIllIlIIlllIlIIlIIllIIIIIlllllIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl
            .a(var1);
         if (var10000 != null) {
            IIllllIlIIIllllIlIIlIIIIIIlIlIlIIIIllIIIIllllIllIIIlllIllIlIIlllIlIIlIIllIIIIIlllllIl.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI var3 = var10000;
            return new lIlIIlIIlllIlIlIlllIlllIIIIlllIlIIIIIllIllllIllIIIIIIlIlIIIIIIIlllIIllIIIllIIIllIIIlI.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI(
               var3.c(), var3.d(), var3.b(), var3.a()
            );
         }
      }

      return null;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static {
      char[] var20 = null; // PX-FIX
      String[] var5 = new String[25];
      int var3 = 0;
      String var2 = "ÙRJs'zoI\u000eõ\u00920¯Ê»JÄöb\u001c\rCã\u0004\u0085b*s\u0013¹Â\u007f\u008b\b\u0090Z+2MõA`Ê\u001fi\u0089ßß\u0005â\u000b\u0081ÐÏ\u000eÈÍ\u0097D>ÆÔk%\u0097f³\f4\réäL¥ç w\u0012ñ·\u00124 \u0004äa®é\t]zamáã@xÍ\t-\u008c\u0092\u0004¼\u009e\u0082\u009eR\u0006z\u0091hÀíÄ\u0007½\u001bº\u008c,Í\u009b\nÊhH®LÛ¹Ì@°\u000e\u0096¦\\?]{á\u0000\u009d£¬5Uä\u0007¶[É\u0084[´O\f\u0083¨þò\u0013^uËÜ\u000b9á\t\u0081{úM\u0092ç.ø\u0000\u0007\u00adÏ\u0081z¸\u0092¾\u000e\u0082&Þ/\ryë@Ü«\u00844PÄ\n9\u008cKBñ\u0089õ,Ç\u00ad\u0005&`\u0019½Ü\f\u0017\u0016l%A¤?\u0094\u0095à\u0010\u009c\u000eøm;f§t[Å¡ü\f:ø}";
      int var4 = "ÙRJs'zoI\u000eõ\u00920¯Ê»JÄöb\u001c\rCã\u0004\u0085b*s\u0013¹Â\u007f\u008b\b\u0090Z+2MõA`Ê\u001fi\u0089ßß\u0005â\u000b\u0081ÐÏ\u000eÈÍ\u0097D>ÆÔk%\u0097f³\f4\réäL¥ç w\u0012ñ·\u00124 \u0004äa®é\t]zamáã@xÍ\t-\u008c\u0092\u0004¼\u009e\u0082\u009eR\u0006z\u0091hÀíÄ\u0007½\u001bº\u008c,Í\u009b\nÊhH®LÛ¹Ì@°\u000e\u0096¦\\?]{á\u0000\u009d£¬5Uä\u0007¶[É\u0084[´O\f\u0083¨þò\u0013^uËÜ\u000b9á\t\u0081{úM\u0092ç.ø\u0000\u0007\u00adÏ\u0081z¸\u0092¾\u000e\u0082&Þ/\ryë@Ü«\u00844PÄ\n9\u008cKBñ\u0089õ,Ç\u00ad\u0005&`\u0019½Ü\f\u0017\u0016l%A¤?\u0094\u0095à\u0010\u009c\u000eøm;f§t[Å¡ü\f:ø}"
         .length();
      char var1 = '\b';
      int var8 = -1;

      label52:
while (true) {
         byte var10000 = 96;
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
                     case 0 -> 32;
                     case 1 -> 89;
                     case 2 -> 25;
                     case 3 -> 32;
                     case 4 -> 13;
                     case 5 -> 109;
                     default -> 77;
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
                     c = var5;
                     d = new String[25];
                     IlIIlllIllIIlIlllIlIIlIIlIIIlllIIIllIlIllllllIlllIIIIIIlIlIIIIllIIlllIIlIlIIIIlllllII = new lIlIIlIIlllIlIlIlllIlllIIIIlllIlIIIIIllIllllIllIIIIIIlIlIIIIIIIlllIIllIIIllIIIllIIIlI.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll((kotlin.jvm.internal.DefaultConstructorMarker)null);
                     llIlIIlIlIIllIlIIIlIIlIlIIIlIlIIIIIIIIIllllIlIllIIlIIlIllIIIIIIlIlIllIIIllIlllllIlllI = new me.octo.client.utils.lIIllIIIlllIIIlIIIIllllllIIlllIIllllIIIllllllllIIlIIIlllIllllIlllIllIIIIIIllIIIlllIlI();
                     break label52;
                  }

                  var1 = var2.charAt(var8);
                  break;
               default:
                  var5[var3++] = var29;
                  if ((var8 += var1) < var4) {
                     var1 = var2.charAt(var8);
                     continue label52;
                  }

                  var2 = "@r\u008b:\u0010/\u008b\u001c\u0013Õ2PÎÂ@ZA?e?¸";
                  var4 = "@r\u008b:\u0010/\u008b\u001c\u0013Õ2PÎÂ@ZA?e?¸".length();
                  var1 = 4;
                  var8 = -1;
            }

            var10000 = 30;
            var10001 = var2.substring(++var8, var8 + var1);
            var10002 = 0;
         }
      }
   }

   private static String b(int var0, int var1) {
      int var2 = (var0 ^ -4588) & 65535;
      if (d[var2] == null) {
         char[] var3 = c[var2].toCharArray();

         short var4 = switch (var3[0] & 0xFF) {
            case 0 -> 11;
            case 1 -> 70;
            case 2 -> 28;
            case 3 -> 55;
            case 4 -> 69;
            case 5 -> 208;
            case 6 -> 89;
            case 7 -> 151;
            case 8 -> 103;
            case 9 -> 252;
            case 10 -> 26;
            case 11 -> 127;
            case 12 -> 139;
            case 13 -> 47;
            case 14 -> 161;
            case 15 -> 136;
            case 16 -> 65;
            case 17 -> 150;
            case 18 -> 41;
            case 19 -> 23;
            case 20 -> 200;
            case 21 -> 174;
            case 22 -> 236;
            case 23 -> 44;
            case 24 -> 73;
            case 25 -> 83;
            case 26 -> 187;
            case 27 -> 231;
            case 28 -> 63;
            case 29 -> 157;
            case 30 -> 156;
            case 31 -> 147;
            case 32 -> 179;
            case 33 -> 155;
            case 34 -> 42;
            case 35 -> 105;
            case 36 -> 71;
            case 37 -> 6;
            case 38 -> 191;
            case 39 -> 167;
            case 40 -> 7;
            case 41 -> 193;
            case 42 -> 50;
            case 43 -> 153;
            case 44 -> 21;
            case 45 -> 25;
            case 46 -> 66;
            case 47 -> 189;
            case 48 -> 229;
            case 49 -> 32;
            case 50 -> 56;
            case 51 -> 124;
            case 52 -> 209;
            case 53 -> 33;
            case 54 -> 233;
            case 55 -> 201;
            case 56 -> 130;
            case 57 -> 77;
            case 58 -> 90;
            case 59 -> 132;
            case 60 -> 12;
            case 61 -> 79;
            case 62 -> 251;
            case 63 -> 241;
            case 64 -> 108;
            case 65 -> 230;
            case 66 -> 220;
            case 67 -> 14;
            case 68 -> 4;
            case 69 -> 76;
            case 70 -> 112;
            case 71 -> 52;
            case 72 -> 204;
            case 73 -> 181;
            case 74 -> 186;
            case 75 -> 20;
            case 76 -> 175;
            case 77 -> 219;
            case 78 -> 223;
            case 79 -> 166;
            case 80 -> 152;
            case 81 -> 183;
            case 82 -> 141;
            case 83 -> 101;
            case 84 -> 135;
            case 85 -> 46;
            case 86 -> 125;
            case 87 -> 51;
            case 88 -> 227;
            case 89 -> 146;
            case 90 -> 247;
            case 91 -> 57;
            case 92 -> 67;
            case 93 -> 158;
            case 94 -> 253;
            case 95 -> 202;
            case 96 -> 243;
            case 97 -> 86;
            case 98 -> 110;
            case 99 -> 95;
            case 100 -> 244;
            case 101 -> 180;
            case 102 -> 9;
            case 103 -> 78;
            case 104 -> 216;
            case 105 -> 195;
            case 106 -> 92;
            case 107 -> 120;
            case 108 -> 242;
            case 109 -> 238;
            case 110 -> 177;
            case 111 -> 43;
            case 112 -> 2;
            case 113 -> 31;
            case 114 -> 245;
            case 115 -> 215;
            case 116 -> 211;
            case 117 -> 72;
            case 118 -> 18;
            case 119 -> 210;
            case 120 -> 0;
            case 121 -> 137;
            case 122 -> 143;
            case 123 -> 188;
            case 124 -> 159;
            case 125 -> 60;
            case 126 -> 99;
            case 127 -> 196;
            case 128 -> 8;
            case 129 -> 16;
            case 130 -> 194;
            case 131 -> 199;
            case 132 -> 40;
            case 133 -> 169;
            case 134 -> 197;
            case 135 -> 68;
            case 136 -> 39;
            case 137 -> 19;
            case 138 -> 190;
            case 139 -> 117;
            case 140 -> 226;
            case 141 -> 81;
            case 142 -> 178;
            case 143 -> 173;
            case 144 -> 102;
            case 145 -> 203;
            case 146 -> 10;
            case 147 -> 37;
            case 148 -> 36;
            case 149 -> 213;
            case 150 -> 192;
            case 151 -> 58;
            case 152 -> 64;
            case 153 -> 13;
            case 154 -> 234;
            case 155 -> 126;
            case 156 -> 205;
            case 157 -> 149;
            case 158 -> 142;
            case 159 -> 74;
            case 160 -> 185;
            case 161 -> 107;
            case 162 -> 184;
            case 163 -> 94;
            case 164 -> 61;
            case 165 -> 59;
            case 166 -> 221;
            case 167 -> 133;
            case 168 -> 148;
            case 169 -> 240;
            case 170 -> 249;
            case 171 -> 138;
            case 172 -> 246;
            case 173 -> 97;
            case 174 -> 164;
            case 175 -> 123;
            case 176 -> 128;
            case 177 -> 85;
            case 178 -> 29;
            case 179 -> 84;
            case 180 -> 22;
            case 181 -> 218;
            case 182 -> 131;
            case 183 -> 100;
            case 184 -> 176;
            case 185 -> 111;
            case 186 -> 228;
            case 187 -> 232;
            case 188 -> 53;
            case 189 -> 255;
            case 190 -> 62;
            case 191 -> 34;
            case 192 -> 17;
            case 193 -> 225;
            case 194 -> 250;
            case 195 -> 118;
            case 196 -> 165;
            case 197 -> 91;
            case 198 -> 106;
            case 199 -> 160;
            case 200 -> 162;
            case 201 -> 207;
            case 202 -> 15;
            case 203 -> 140;
            case 204 -> 115;
            case 205 -> 3;
            case 206 -> 114;
            case 207 -> 212;
            case 208 -> 248;
            case 209 -> 235;
            case 210 -> 145;
            case 211 -> 171;
            case 212 -> 87;
            case 213 -> 98;
            case 214 -> 119;
            case 215 -> 104;
            case 216 -> 27;
            case 217 -> 144;
            case 218 -> 82;
            case 219 -> 224;
            case 220 -> 134;
            case 221 -> 48;
            case 222 -> 45;
            case 223 -> 206;
            case 224 -> 30;
            case 225 -> 217;
            case 226 -> 198;
            case 227 -> 38;
            case 228 -> 237;
            case 229 -> 163;
            case 230 -> 1;
            case 231 -> 168;
            case 232 -> 54;
            case 233 -> 129;
            case 234 -> 122;
            case 235 -> 93;
            case 236 -> 182;
            case 237 -> 24;
            case 238 -> 96;
            case 239 -> 154;
            case 240 -> 80;
            case 241 -> 109;
            case 242 -> 35;
            case 243 -> 121;
            case 244 -> 5;
            case 245 -> 239;
            case 246 -> 254;
            case 247 -> 88;
            case 248 -> 214;
            case 249 -> 75;
            case 250 -> 172;
            case 251 -> 116;
            case 252 -> 113;
            case 253 -> 170;
            case 254 -> 49;
            default -> 222;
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
      IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII,
      IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI;
      private static final IIlllIlIIIlllllllIIlllllIIIlIIllIIlllIlllllIIlIllllIIlllIIllllIIlIlIllllIllIlllllIlll[] c() {
         return new IIlllIlIIIlllllllIIlllllIIIlIIllIIlllIlllllIIlIllllIIlllIIllllIIlIlIllllIllIlllllIlll[]{ IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl, lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII, IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl, lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI, IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII, IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI };
      }


      public static lIlIIlIIlllIlIlIlllIlllIIIIlllIlIIIIIllIllllIllIIIIIIlIlIIIIIIIlllIIllIIIllIIIllIIIlI.IIlllIlIIIlllllllIIlllllIIIlIIllIIlllIlllllIIlIllllIIlllIIllllIIlIlIllllIllIlllllIlll[] a() {
         return (lIlIIlIIlllIlIlIlllIlllIIIIlllIlIIIIIllIllllIllIIIIIIlIlIIIIIIIlllIIllIIIllIIIllIIIlI.IIlllIlIIIlllllllIIlllllIIIlIIllIIlllIlllllIIlIllllIIlllIIllllIIlIlIllllIllIlllllIlll[])IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll.clone();
      }

      public static lIlIIlIIlllIlIlIlllIlllIIIIlllIlIIIIIllIllllIllIIIIIIlIlIIIIIIIlllIIllIIIllIIIllIIIlI.IIlllIlIIIlllllllIIlllllIIIlIIllIIlllIlllllIIlIllllIIlllIIllllIIlIlIllllIllIlllllIlll a(
         String var0
      ) {
         return Enum.valueOf(
            lIlIIlIIlllIlIlIlllIlllIIIIlllIlIIIIIllIllllIllIIIIIIlIlIIIIIIIlllIIllIIIllIIIllIIIlI.IIlllIlIIIlllllllIIlllllIIIlIIllIIlllIlllllIIlIllllIIlllIIllllIIlIlIllllIllIlllllIlll.class,
            var0
         );
      }

      @NotNull
      public static EnumEntries<lIlIIlIIlllIlIlIlllIlllIIIIlllIlIIIIIllIllllIllIIIIIIlIlIIIIIIIlllIIllIIIllIIIllIIIlI.IIlllIlIIIlllllllIIlllllIIIlIIllIIlllIlllllIIlIllllIIlllIIllllIIlIlIllllIllIlllllIlll> b() {
         return lIlIIllIIIIIIIIlIllIllIllIIIlIlllIlIlIllIlIIlllIllIIIllllllIlIlIIlIIIllIIIlIIlIIIIlll;
      }

      // $VF: Irreducible bytecode was duplicated to produce valid code
      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      private static final IIlllIlIIIlllllllIIlllllIIIlIIllIIlllIlllllIIlIllllIIlllIIllllIIlIlIllllIllIlllllIlll[] IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll = new IIlllIlIIIlllllllIIlllllIIIlIIllIIlllIlllllIIlIllllIIlllIIllllIIlIlIllllIllIlllllIlll[]{IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl, lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII, IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl, lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI, IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII, IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI};
      private static final EnumEntries<IIlllIlIIIlllllllIIlllllIIIlIIllIIlllIlllllIIlIllllIIlllIIllllIIlIlIllllIllIlllllIlll> lIlIIllIIIIIIIIlIllIllIllIIIlIlllIlIlIllIlIIlllIllIIIllllllIlIlIIlIIIllIIIlIIlIIIIlll = kotlin.enums.EnumEntriesKt.enumEntries(IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll);
   }

   public static final class IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI {
      @NotNull
      private final String IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl;
      private final int lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII;
      @NotNull
      private final String IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl;
      @NotNull
      private final String lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI;
      private static String[] a;
      private static String[] b;

      public IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI(
         @NotNull String var1, int var2, @NotNull String var3, @NotNull String var4
      ) {
         short var10001 = -29851;
         short var10002 = -22373;
         Intrinsics.checkNotNullParameter(var1, "processName");
         var10001 = -29852;
         var10002 = 4798;
         Intrinsics.checkNotNullParameter(var3, "itemName");
         var10001 = -29850;
         var10002 = 11645;
         Intrinsics.checkNotNullParameter(var4, "skyblockId");
         super();
         this.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl = var1;
         this.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII = var2;
         this.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl = var3;
         this.lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI = var4;
      }

      @NotNull
      public final String a() {
         return this.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl;
      }

      public final int b() {
         return this.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII;
      }

      @NotNull
      public final String c() {
         return this.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl;
      }

      @NotNull
      public final String d() {
         return this.lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI;
      }

      // $VF: Irreducible bytecode was duplicated to produce valid code
      static {
         pxClinit: {
         String[] var5 = new String[3];
         int var3 = 0;
         String var2 = "/¬ã%!\u009f¼´\u000b_\nÝ9\u0086Á\u0018\u0004\u009aM\\\n\u0010:A\u0004È[éí\u009eø";
         int var4 = "/¬ã%!\u009f¼´\u000b_\nÝ9\u0086Á\u0018\u0004\u009aM\\\n\u0010:A\u0004È[éí\u009eø".length();
         char var1 = '\b';
         int var0 = -1;

         while (true) {
            char[] var10002;
            label38: {
               char[] var10003 = var2.substring(++var0, var0 + var1).toCharArray();
               int var10004 = var10003.length;
               int var6 = 0;
               byte var13 = 107;
               var10002 = var10003;
               int var8 = var10004;
               byte var16;
               char[] var10005;
               int var10006;
               if (var10004 <= 1) {
                  var10005 = var10003;
                  var16 = 107;
                  var10006 = var6;
               } else {
                  var13 = 107;
                  var8 = var10004;
                  if (var10004 <= var6) {
                     break label38;
                  }

                  var10005 = var10003;
                  var16 = 107;
                  var10006 = var6;
               }

               while (true) {
                  var10005[var10006] = (char)(var10005[var10006] ^ var16 ^ switch (var6 % 7) {
                     case 0 -> 106;
                     case 1 -> 40;
                     case 2 -> 108;
                     case 3 -> 36;
                     case 4 -> 81;
                     case 5 -> 24;
                     default -> 94;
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

      private static String a(int var0, int var1) {
         int var2 = (var0 ^ -29852) & 65535;
         if (b[var2] == null) {
            char[] var3 = a[var2].toCharArray();

            short var4 = switch (var3[0] & 0xFF) {
               case 0 -> 30;
               case 1 -> 199;
               case 2 -> 110;
               case 3 -> 147;
               case 4 -> 91;
               case 5 -> 184;
               case 6 -> 7;
               case 7 -> 164;
               case 8 -> 145;
               case 9 -> 194;
               case 10 -> 11;
               case 11 -> 221;
               case 12 -> 138;
               case 13 -> 139;
               case 14 -> 36;
               case 15 -> 135;
               case 16 -> 94;
               case 17 -> 27;
               case 18 -> 188;
               case 19 -> 81;
               case 20 -> 1;
               case 21 -> 245;
               case 22 -> 171;
               case 23 -> 172;
               case 24 -> 192;
               case 25 -> 45;
               case 26 -> 143;
               case 27 -> 200;
               case 28 -> 133;
               case 29 -> 213;
               case 30 -> 9;
               case 31 -> 241;
               case 32 -> 58;
               case 33 -> 159;
               case 34 -> 187;
               case 35 -> 166;
               case 36 -> 52;
               case 37 -> 79;
               case 38 -> 156;
               case 39 -> 75;
               case 40 -> 222;
               case 41 -> 179;
               case 42 -> 230;
               case 43 -> 8;
               case 44 -> 102;
               case 45 -> 238;
               case 46 -> 119;
               case 47 -> 113;
               case 48 -> 108;
               case 49 -> 71;
               case 50 -> 226;
               case 51 -> 198;
               case 52 -> 59;
               case 53 -> 26;
               case 54 -> 112;
               case 55 -> 98;
               case 56 -> 12;
               case 57 -> 64;
               case 58 -> 90;
               case 59 -> 165;
               case 60 -> 39;
               case 61 -> 140;
               case 62 -> 243;
               case 63 -> 117;
               case 64 -> 50;
               case 65 -> 228;
               case 66 -> 41;
               case 67 -> 227;
               case 68 -> 92;
               case 69 -> 186;
               case 70 -> 223;
               case 71 -> 46;
               case 72 -> 150;
               case 73 -> 87;
               case 74 -> 240;
               case 75 -> 206;
               case 76 -> 74;
               case 77 -> 190;
               case 78 -> 158;
               case 79 -> 107;
               case 80 -> 125;
               case 81 -> 232;
               case 82 -> 212;
               case 83 -> 48;
               case 84 -> 86;
               case 85 -> 89;
               case 86 -> 151;
               case 87 -> 235;
               case 88 -> 25;
               case 89 -> 54;
               case 90 -> 57;
               case 91 -> 173;
               case 92 -> 63;
               case 93 -> 134;
               case 94 -> 109;
               case 95 -> 67;
               case 96 -> 104;
               case 97 -> 118;
               case 98 -> 215;
               case 99 -> 116;
               case 100 -> 2;
               case 101 -> 218;
               case 102 -> 193;
               case 103 -> 146;
               case 104 -> 220;
               case 105 -> 123;
               case 106 -> 31;
               case 107 -> 80;
               case 108 -> 163;
               case 109 -> 70;
               case 110 -> 136;
               case 111 -> 56;
               case 112 -> 43;
               case 113 -> 141;
               case 114 -> 219;
               case 115 -> 10;
               case 116 -> 55;
               case 117 -> 77;
               case 118 -> 208;
               case 119 -> 185;
               case 120 -> 14;
               case 121 -> 32;
               case 122 -> 169;
               case 123 -> 175;
               case 124 -> 247;
               case 125 -> 174;
               case 126 -> 111;
               case 127 -> 176;
               case 128 -> 68;
               case 129 -> 47;
               case 130 -> 128;
               case 131 -> 130;
               case 132 -> 126;
               case 133 -> 115;
               case 134 -> 205;
               case 135 -> 224;
               case 136 -> 65;
               case 137 -> 153;
               case 138 -> 78;
               case 139 -> 76;
               case 140 -> 250;
               case 141 -> 96;
               case 142 -> 137;
               case 143 -> 49;
               case 144 -> 44;
               case 145 -> 60;
               case 146 -> 62;
               case 147 -> 249;
               case 148 -> 214;
               case 149 -> 229;
               case 150 -> 148;
               case 151 -> 217;
               case 152 -> 154;
               case 153 -> 40;
               case 154 -> 236;
               case 155 -> 162;
               case 156 -> 129;
               case 157 -> 97;
               case 158 -> 182;
               case 159 -> 196;
               case 160 -> 195;
               case 161 -> 204;
               case 162 -> 6;
               case 163 -> 22;
               case 164 -> 237;
               case 165 -> 157;
               case 166 -> 252;
               case 167 -> 66;
               case 168 -> 34;
               case 169 -> 181;
               case 170 -> 216;
               case 171 -> 246;
               case 172 -> 120;
               case 173 -> 160;
               case 174 -> 203;
               case 175 -> 4;
               case 176 -> 255;
               case 177 -> 149;
               case 178 -> 16;
               case 179 -> 161;
               case 180 -> 144;
               case 181 -> 127;
               case 182 -> 85;
               case 183 -> 21;
               case 184 -> 101;
               case 185 -> 202;
               case 186 -> 99;
               case 187 -> 18;
               case 188 -> 211;
               case 189 -> 84;
               case 190 -> 37;
               case 191 -> 239;
               case 192 -> 197;
               case 193 -> 33;
               case 194 -> 53;
               case 195 -> 131;
               case 196 -> 95;
               case 197 -> 29;
               case 198 -> 210;
               case 199 -> 152;
               case 200 -> 207;
               case 201 -> 15;
               case 202 -> 242;
               case 203 -> 191;
               case 204 -> 178;
               case 205 -> 13;
               case 206 -> 124;
               case 207 -> 19;
               case 208 -> 5;
               case 209 -> 73;
               case 210 -> 72;
               case 211 -> 35;
               case 212 -> 24;
               case 213 -> 180;
               case 214 -> 168;
               case 215 -> 122;
               case 216 -> 177;
               case 217 -> 83;
               case 218 -> 167;
               case 219 -> 105;
               case 220 -> 103;
               case 221 -> 142;
               case 222 -> 244;
               case 223 -> 17;
               case 224 -> 251;
               case 225 -> 28;
               case 226 -> 0;
               case 227 -> 132;
               case 228 -> 254;
               case 229 -> 253;
               case 230 -> 201;
               case 231 -> 69;
               case 232 -> 248;
               case 233 -> 170;
               case 234 -> 20;
               case 235 -> 23;
               case 236 -> 3;
               case 237 -> 61;
               case 238 -> 233;
               case 239 -> 42;
               case 240 -> 51;
               case 241 -> 231;
               case 242 -> 225;
               case 243 -> 121;
               case 244 -> 82;
               case 245 -> 209;
               case 246 -> 38;
               case 247 -> 155;
               case 248 -> 114;
               case 249 -> 234;
               case 250 -> 106;
               case 251 -> 183;
               case 252 -> 93;
               case 253 -> 88;
               case 254 -> 100;
               default -> 189;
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

   public static final class llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll {
      public llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll(kotlin.jvm.internal.DefaultConstructorMarker var1) {
         this();
      }

      private static String[] a;
      private static String[] b;

      private llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll() {
      }

      private final List<String> a() {
         Map<Integer, String> var2 = IlIIIIlIlIllllllIIIlIllIIlllIllllIIIIlIIIIllIlIlIIIlIIIIllIIlIIllIlIlIllllllIlIllIIlI.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.b();
         me.octo.client.utils.lllIlIIllIlIIIIIllllIllIlllllIlIIIIIIlIlIllIIlIIlllIllIlllllIIIIIIlIIIIIlIllllIlllIll[] var1 = IIlIIIIllllllIIlIIIIIIlIllIlllIllIllIlIIllIIlIllIlIIIlIIlIllllllllIIllIllIllIIllIlllI.s();
         LinkedHashMap<Integer, String> var4 = new LinkedHashMap<>();
         for (Entry<Integer, String> var6 : var2.entrySet()) {
            int var7 = ((Number)var6.getKey()).intValue();
            boolean var8 = IlIIIIlIlIllllllIIIlIllIIlllIllllIIIIlIIIIllIlIlIIIlIIIIllIIlIIllIlIlIllllllIlIllIIlI.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.b(var7);
            if (var1 == null ? !var8 : var8) {
               var4.put(var6.getKey(), var6.getValue());
               if (var1 != null) {
                  break;
               }
            }
         }

         List<String> var5 = new ArrayList<>();
         for (String var13 : var4.values()) {
            if (var1 != null) {
               break;
            }
            IIllllIlIIIllllIlIIlIIIIIIlIlIlIIIIllIIIIllllIllIIIlllIllIlIIlllIlIIlIIllIIIIIlllllIl.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI var14 = IIllllIlIIIllllIlIIlIIIIIIlIlIlIIIIllIIIIllllIllIIIlllIllIlIIlllIlIIlIIllIIIIIlllllIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.a(var13);
            if (var14 != null) {
               String var15 = var14.b();
               if (var15 != null) {
                  var5.add(var15);
               }
            }
         }
         return var5;
      }

      public final boolean b() {
         me.octo.client.utils.lllIlIIllIlIIIIIllllIllIlllllIlIIIIIIlIlIllIIlIIlllIllIlllllIIIIIIlIIIIIlIllllIlllIll[] var1 = IIlIIIIllllllIIlIIIIIIlIllIlllIllIllIlIIllIIlIllIlIIIlIIlIllllllllIIllIllIllIIllIlllI.s();
         boolean var2 = IlIlIIlIlIlllIIIIllIlllIlIlllIlllIIlIlIllIIIllIllIllIlIllIllIIIIIIIllIllIllIlllIllIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.e().aA();
         if (var1 != null) {
            return var2;
         }
         if (!var2) {
            return false;
         }
         if (lIlIIlIIlllIlIlIlllIlllIIIIlllIlIIIIIllIllllIllIIIIIIlIlIIIIIIIlllIIllIIIllIIIllIIIlI.t() && !lIlIIlIIlllIlIlIlllIlllIIIIlllIlIIIIIllIllllIllIIIIIIlIlIIIIIIIlllIIllIIIllIIIllIIIlI.u().a(Long.valueOf((long)IlIlIIlIlIlllIIIIllIlllIlIlllIlllIIlIlIllIIIllIllIllIlIllIllIIIIIIIllIllIllIlllIllIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.c().M() * 60000L))) {
            return false;
         }
         boolean var3 = !lIlIIlIIlllIlIlIlllIlllIIIIlllIlIIIIIllIllllIllIIIIIIlIlIIIIIIIlllIIllIIIllIIIllIIIlI.t() || IlIlIIlIlIlllIIIIllIlllIlIlllIlllIIlIlIllIIIllIllIllIlIllIllIIIIIIIllIllIllIlllIllIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.b().al() && lIlIIlIIlllIlIlIlllIlllIIIIlllIlIIIIIllIllllIllIIIIIIlIlIIIIIIIlllIIllIIIllIIIllIIIlI.u().a(Long.valueOf(1800000L)) || c();
         if (var3) {
            lIlIIlIIlllIlIlIlllIlllIIIIlllIlIIIIIllIllllIllIIIIIIlIlIIIIIIIlllIIllIIIllIIIllIIIlI.c(true);
         }
         return var3;
      }

      private static final boolean c() {
         List<String> var1 = me.octo.client.utils.lIIllIIIlIlIIIlIIIIIlIlIIlIIIIIIIIlIIllIIIIlIlllIIllIIllIIlllllllIIllIllIlllllIlIlIII.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.h();
         List<String> var2 = lIlIIlIIlllIlIlIlllIlllIIIIlllIlIIIIIllIllllIllIIIIIIlIlIIIIIIIlllIIllIIIllIIIllIIIlI.IlIIlllIllIIlIlllIlIIlIIlIIIlllIIIllIlIllllllIlllIIIIIIlIlIIIIllIIlllIIlIlIIIIlllllII.a();
         Regex var3 = new Regex("^(\\d+)\\.\\s+EMPTY$");
         boolean var4 = false;
         boolean var5 = false;
         me.octo.client.utils.lllIlIIllIlIIIIIllllIllIlllllIlIIIIIIlIlIllIIlIIlllIllIlllllIIIIIIlIIIIIlIllllIlllIll[] var0 = IIlIIIIllllllIIlIIIIIIlIllIlllIllIllIlIIllIIlIllIlIIIlIIlIllllllllIIllIllIllIIllIlllI.s();
         for (String var7 : var1) {
            String var8 = StringsKt.trim(var7).toString();
            MatchResult var9 = var3.find(var8, 0);
            if (var0 != null) {
               return false;
            }
            if (var9 != null) {
               Integer var10 = StringsKt.toIntOrNull(var9.getGroupValues().get(1));
               if (var10 != null && var10 >= 1 && var10 < 8 && !IlIIIIlIlIllllllIIIlIllIIlllIllllIIIIlIIIIllIlIlIIIlIIIIllIIlIIllIlIlIllllllIlIllIIlI.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.b(var10.intValue())) {
                  var4 = true;
               }
               continue;
            }
            if (var2.isEmpty()) {
               continue;
            }
            boolean var10 = false;
            for (String var14 : var2) {
               if (StringsKt.contains(var8, var14, false)) {
                  var10 = true;
                  break;
               }
            }
            if (var10) {
               if (StringsKt.endsWith(var8, ": Ready!", false)) {
                  var4 = true;
               } else if (me.octo.client.utils.IIllIIIlIllllIlIlIIIlIIIlIIIlIIllIIllIIlIllIIIIlIlIIllIIllIIllllIlIIllIIIIIIllIllIlll.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.b(var8) < 300) {
                  var5 = true;
               }
            }
         }
         return var4 && !var5;
      }

      // $VF: Irreducible bytecode was duplicated to produce valid code
      static {
         pxClinit: {
         String[] var5 = new String[2];
         int var3 = 0;
         String var2 = "1!´.!+ÌæY\u001f\u0094ð¾YÆcy\b\u000f\u0019\u0095!\u0080¦Þ¼";
         int var4 = "1!´.!+ÌæY\u001f\u0094ð¾YÆcy\b\u000f\u0019\u0095!\u0080¦Þ¼".length();
         char var1 = 17;
         int var0 = -1;

         while (true) {
            char[] var10002;
            label38: {
               char[] var10003 = var2.substring(++var0, var0 + var1).toCharArray();
               int var10004 = var10003.length;
               int var6 = 0;
               byte var13 = 42;
               var10002 = var10003;
               int var8 = var10004;
               byte var16;
               char[] var10005;
               int var10006;
               if (var10004 <= 1) {
                  var10005 = var10003;
                  var16 = 42;
                  var10006 = var6;
               } else {
                  var13 = 42;
                  var8 = var10004;
                  if (var10004 <= var6) {
                     break label38;
                  }

                  var10005 = var10003;
                  var16 = 42;
                  var10006 = var6;
               }

               while (true) {
                  var10005[var10006] = (char)(var10005[var10006] ^ var16 ^ switch (var6 % 7) {
                     case 0 -> 99;
                     case 1 -> 42;
                     case 2 -> 88;
                     case 3 -> 105;
                     case 4 -> 47;
                     case 5 -> 109;
                     default -> 112;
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
         int var2 = (var0 ^ -24534) & 65535;
         if (b[var2] == null) {
            char[] var3 = a[var2].toCharArray();

            short var4 = switch (var3[0] & 0xFF) {
               case 0 -> 216;
               case 1 -> 108;
               case 2 -> 171;
               case 3 -> 206;
               case 4 -> 4;
               case 5 -> 168;
               case 6 -> 3;
               case 7 -> 61;
               case 8 -> 81;
               case 9 -> 66;
               case 10 -> 71;
               case 11 -> 84;
               case 12 -> 215;
               case 13 -> 2;
               case 14 -> 247;
               case 15 -> 159;
               case 16 -> 255;
               case 17 -> 42;
               case 18 -> 218;
               case 19 -> 145;
               case 20 -> 127;
               case 21 -> 99;
               case 22 -> 196;
               case 23 -> 87;
               case 24 -> 39;
               case 25 -> 140;
               case 26 -> 68;
               case 27 -> 1;
               case 28 -> 114;
               case 29 -> 151;
               case 30 -> 116;
               case 31 -> 27;
               case 32 -> 180;
               case 33 -> 21;
               case 34 -> 250;
               case 35 -> 72;
               case 36 -> 231;
               case 37 -> 20;
               case 38 -> 89;
               case 39 -> 48;
               case 40 -> 97;
               case 41 -> 199;
               case 42 -> 252;
               case 43 -> 80;
               case 44 -> 139;
               case 45 -> 125;
               case 46 -> 245;
               case 47 -> 50;
               case 48 -> 60;
               case 49 -> 14;
               case 50 -> 92;
               case 51 -> 62;
               case 52 -> 138;
               case 53 -> 249;
               case 54 -> 52;
               case 55 -> 220;
               case 56 -> 200;
               case 57 -> 190;
               case 58 -> 82;
               case 59 -> 227;
               case 60 -> 175;
               case 61 -> 75;
               case 62 -> 40;
               case 63 -> 246;
               case 64 -> 244;
               case 65 -> 79;
               case 66 -> 5;
               case 67 -> 212;
               case 68 -> 137;
               case 69 -> 188;
               case 70 -> 150;
               case 71 -> 235;
               case 72 -> 65;
               case 73 -> 70;
               case 74 -> 217;
               case 75 -> 111;
               case 76 -> 109;
               case 77 -> 187;
               case 78 -> 19;
               case 79 -> 251;
               case 80 -> 104;
               case 81 -> 64;
               case 82 -> 224;
               case 83 -> 88;
               case 84 -> 15;
               case 85 -> 129;
               case 86 -> 229;
               case 87 -> 208;
               case 88 -> 103;
               case 89 -> 41;
               case 90 -> 118;
               case 91 -> 106;
               case 92 -> 197;
               case 93 -> 130;
               case 94 -> 96;
               case 95 -> 85;
               case 96 -> 26;
               case 97 -> 179;
               case 98 -> 202;
               case 99 -> 233;
               case 100 -> 78;
               case 101 -> 242;
               case 102 -> 239;
               case 103 -> 28;
               case 104 -> 152;
               case 105 -> 143;
               case 106 -> 241;
               case 107 -> 225;
               case 108 -> 45;
               case 109 -> 240;
               case 110 -> 128;
               case 111 -> 47;
               case 112 -> 133;
               case 113 -> 172;
               case 114 -> 189;
               case 115 -> 12;
               case 116 -> 112;
               case 117 -> 205;
               case 118 -> 219;
               case 119 -> 223;
               case 120 -> 191;
               case 121 -> 102;
               case 122 -> 74;
               case 123 -> 237;
               case 124 -> 164;
               case 125 -> 122;
               case 126 -> 160;
               case 127 -> 110;
               case 128 -> 120;
               case 129 -> 8;
               case 130 -> 153;
               case 131 -> 0;
               case 132 -> 198;
               case 133 -> 156;
               case 134 -> 73;
               case 135 -> 148;
               case 136 -> 30;
               case 137 -> 194;
               case 138 -> 185;
               case 139 -> 228;
               case 140 -> 9;
               case 141 -> 163;
               case 142 -> 155;
               case 143 -> 124;
               case 144 -> 59;
               case 145 -> 209;
               case 146 -> 173;
               case 147 -> 24;
               case 148 -> 35;
               case 149 -> 69;
               case 150 -> 6;
               case 151 -> 232;
               case 152 -> 56;
               case 153 -> 221;
               case 154 -> 36;
               case 155 -> 176;
               case 156 -> 86;
               case 157 -> 248;
               case 158 -> 57;
               case 159 -> 204;
               case 160 -> 135;
               case 161 -> 55;
               case 162 -> 182;
               case 163 -> 166;
               case 164 -> 131;
               case 165 -> 234;
               case 166 -> 141;
               case 167 -> 49;
               case 168 -> 77;
               case 169 -> 147;
               case 170 -> 107;
               case 171 -> 158;
               case 172 -> 11;
               case 173 -> 210;
               case 174 -> 29;
               case 175 -> 32;
               case 176 -> 253;
               case 177 -> 13;
               case 178 -> 222;
               case 179 -> 161;
               case 180 -> 214;
               case 181 -> 142;
               case 182 -> 236;
               case 183 -> 170;
               case 184 -> 23;
               case 185 -> 44;
               case 186 -> 165;
               case 187 -> 157;
               case 188 -> 132;
               case 189 -> 144;
               case 190 -> 63;
               case 191 -> 37;
               case 192 -> 33;
               case 193 -> 134;
               case 194 -> 113;
               case 195 -> 207;
               case 196 -> 177;
               case 197 -> 186;
               case 198 -> 91;
               case 199 -> 46;
               case 200 -> 193;
               case 201 -> 38;
               case 202 -> 201;
               case 203 -> 230;
               case 204 -> 178;
               case 205 -> 149;
               case 206 -> 192;
               case 207 -> 7;
               case 208 -> 22;
               case 209 -> 90;
               case 210 -> 25;
               case 211 -> 169;
               case 212 -> 76;
               case 213 -> 211;
               case 214 -> 183;
               case 215 -> 119;
               case 216 -> 117;
               case 217 -> 94;
               case 218 -> 16;
               case 219 -> 51;
               case 220 -> 115;
               case 221 -> 121;
               case 222 -> 238;
               case 223 -> 136;
               case 224 -> 126;
               case 225 -> 93;
               case 226 -> 213;
               case 227 -> 34;
               case 228 -> 254;
               case 229 -> 123;
               case 230 -> 18;
               case 231 -> 243;
               case 232 -> 17;
               case 233 -> 226;
               case 234 -> 31;
               case 235 -> 83;
               case 236 -> 195;
               case 237 -> 54;
               case 238 -> 98;
               case 239 -> 162;
               case 240 -> 58;
               case 241 -> 10;
               case 242 -> 203;
               case 243 -> 105;
               case 244 -> 100;
               case 245 -> 146;
               case 246 -> 95;
               case 247 -> 174;
               case 248 -> 53;
               case 249 -> 154;
               case 250 -> 43;
               case 251 -> 167;
               case 252 -> 181;
               case 253 -> 184;
               case 254 -> 67;
               default -> 101;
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
    public static final void c(boolean var0) {
        lIllIIllIlllIlIlllIllIlIlIIIllllllllllIlllIllIlIIlIIlllIlIIlllIlIIIlllIIllIIllIllIlII = var0;
    }

    public static final boolean t() {
        return lIllIIllIlllIlIlllIllIlIlIIIllllllllllIlllIllIlIIlIIlllIlIIlllIlIIIlllIIllIIllIllIlII;
    }

    public static final me.octo.client.utils.lIIllIIIlllIIIlIIIIllllllIIlllIIllllIIIllllllllIIlIIIlllIllllIlllIllIIIIIIllIIIlllIlI u() {
        return llIlIIlIlIIllIlIIIlIIlIlIIIlIlIIIIIIIIIllllIlIllIIlIIlIllIIIIIIlIlIllIIIllIlllllIlllI;
    }

}
