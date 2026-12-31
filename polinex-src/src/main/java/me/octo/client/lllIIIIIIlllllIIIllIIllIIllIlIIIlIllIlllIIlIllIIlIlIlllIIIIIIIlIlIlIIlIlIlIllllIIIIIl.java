package me.octo.client;

import java.util.ArrayList;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import kotlin.text.StringsKt;
import me.octo.client.events.impl.IlIIIlIlIIlIlllIlIIlIIllIllIlllllIIIlIllllIlIIIlIlIlllllIIIIIllIlllIlIlllllIlllIlIIll;
import me.octo.client.events.impl.llIlIllIllIllIlIllllIIlIlllIIIlllIlIllIllIIlIIIlIIlIIllllllIIlIlIIllIIIlIlIllIIllIllI;
import me.octo.client.utils.lIIllIIIlllIIIlIIIIllllllIIlllIIllllIIIllllllllIIlIIIlllIllllIlllIllIIIIIIllIIIlllIlI;
import me.octo.client.utils.lllIlIIllIlIIIIIllllIllIlllllIlIIIIIIlIlIllIIlIIlllIllIlllllIIIIIIlIIIIIlIllllIlllIll;
import me.octo.client.utils.player.IIIIIIIIlIIIIIlIlllIllllIllllIlIlllIIllIIlllIIIlIIIlllIlIlIlIIlllIIlllIIIIIlIIIlIIllI;
import me.octo.client.utils.IlIIIllIllIIIIIIIIllIIIIIlIlIIIlIllIlllIlIlIlIIIllIlIIIlIIlIlIllIllIIlllIlllIllllIlIl;
import me.octo.client.utils.IIllIIIlIllllIlIlIIIlIIIlIIIlIIllIIllIIlIllIIIIlIlIIllIIllIIllllIlIIllIIIIIIllIllIlll;
import me.octo.client.utils.player.lIlIIIlIlIllllllIllllIIIIllIlllIIllIlllIlIIllIlllllllIllIIIIlIIIIIIIIllllIIIlllIlIlII;
import me.octo.client.utils.player.llIIlllIIllIlllllllIllIlIIIIllllllIlIlIIllllllIllllIIIIlIIIlllllIlllIlIIlIlIllIIIlIIl;
import me.octo.client.utils.player.IlIllIIllIIIlllIlIIlIlIIIIIIlIIlIIlllIIIlIllIllllIlIIlIIlllIIIllIllIllIIlIIIlllllIllI;
import me.octo.client.utils.player.IllIIlIIIIlIIIlIlIlllllIIIIlllllIlIllIllIIllIIlllIllllIIIlIIIllIIlIIIIllIlIlIIIlllIll;
import me.octo.client.utils.player.IIlllIlIIIlllllllIIlllllIIIlIIllIIlllIlllllIIlIllllIIlllIIllllIIlIlIllllIllIlllllIlll;
import me.octo.client.utils.player.IllIIlIllIIIllIlIIlIIIlllllllllIIIIIIIIIlIlllIIIlIlIIIlIlIIlllIIIlIllllIIlIlIIlIlllIl;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.inventory.ContainerInput;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.Items;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class lllIIIIIIlllllIIIllIIllIIllIlIIIlIllIlllIIlIllIIlIlIlllIIIIIIIlIlIlIIlIlIlIllllIIIIIl
   extends IlIlIIIllIIlIIlllIlIlIlIIlIIIlIllIllIIIllIIlIlIIllIIlIIlIlllIIIlllIlIIlIIIIlIllIlIlII {
   @NotNull
   public static lllIIIIIIlllllIIIllIIllIIllIlIIIlIllIlllIIlIllIIlIlIlllIIIIIIIlIlIlIIlIlIlIllllIIIIIl.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll IlIIlllIllIIlIlllIlIIlIIlIIIlllIIIllIlIllllllIlllIIIIIIlIlIIIIllIIlllIIlIlIIIIlllllII;
   @NotNull
   private lllIIIIIIlllllIIIllIIllIIllIlIIIlIllIlllIIlIllIIlIlIlllIIIIIIIlIlIlIIlIlIlIllllIIIIIl.IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll llIllIllIllllllIllIlIIIlIllIIlIlIllIllIllIIIllIIlIlIIIllllllllIllIlllllIlIIlIlIlllllI;
   private boolean lIIIIIIlllIlllllIlllIllIIIlIlllIllIlIllIIIlllIlIllIlIllllllIIlIIlIlllIIIlIIIlIIlIlIIl;
   @NotNull
   private final ArrayList<String> lllIlIIIIIllIIIIlllIlllIIIlllIllllIIIlIIlIlIIlllIIIIIlIllIlIlIlllIlIIlllIIlIlIIlllIlI;
   @NotNull
   private List<String> lIIlIlIlIllIlIIIlllIllllIllIIlllllIlIlIIlIIlIIlIIlllIlllIIllIIlllIIIIIlIIIIIlIlllllIl;
   @NotNull
   private List<String> lIlIIIlIlIllllIlIIllIIllIIIIllllIIlIIlllIlIIIlIIlIIIlllIlIllIIlIllllIIIlIlIllIIllIlll;
   private int IIllIlIIIIlIllllllllllIlIIllIIIIllIlIllIlllIIlIIlIIIIIlIlIIlIlIIlIllIllIIIIIllllIlIIl;
   @NotNull
   private final Vec3 llIIlIIIlIlIlIIIllIlIlllllllllIllIlIlIIIlIlIllIllIIIllIIlllllIIllIlIIlIllllIlIllIlllI;
   @NotNull
   private final BlockPos IllIlllIlIIlIlIllIlllIlIlIIIIIIIllllllIIIIIllIIIlIlIllllIlllIllIllllIllllIlllllIllIIl;
   @NotNull
   private final Vec3 IlIlIlIIIIIlIllllllIllIIIIllIlIIlIIIlllllIllIIlIIlIIIllIlIlIIllIlIIllIIllllIlIIllIlIl;
   @NotNull
   private final BlockPos IIllllIllllIIIIllIIlIllIIlIllIlIlllIlIlIlIIIllIllIllIllIlIIIlllIlllIlIllllIlIIlIIllll;
   private boolean IIllIlIlIlIIlIIIlIIIIlIlIllllIlIlIIIIlIIlIIlIIlllIllllllIlIIIlIllIllIlllIlIllIllIllIl;
   private int llIIllIIllIlIIlIIllllIlIlIIllIlIIIlIIlIIIIlIIIIllIllllIIlIIlllIllIllIlIllIIlllIlIlIlI;
   @Nullable
   private me.octo.client.utils.player.IlIllIIllIIIlllIlIIlIlIIIIIIlIIlIIlllIIIlIllIllllIlIIlIIlllIIIllIllIllIIlIIIlllllIllI.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll IllIIlllIIIlllllIlIIIllllIllIIlIIIIIlIIIIIIlIlllllllIIIlllIIllllIlIlIlIIlIlIIlllIllll;
   @NotNull
   private static lIIllIIIlllIIIlIIIIllllllIIlllIIllllIIIllllllllIIlIIIlllIllllIlllIllIIIIIIllIIIlllIlI lllllIllllIlIIIIIIlllIIllllllIlIlIIlIIllIIlllllIIlIIIIIIlllllIIllllllllIIIlllIlllllll;
   @NotNull
   private static lIIllIIIlllIIIlIIIIllllllIIlllIIllllIIIllllllllIIlIIIlllIllllIlllIllIIIIIIllIIIlllIlI llllllIIIlIlIIIllllIIIIllIIlIlIlIIIlIIlIlIIIlllIlIllIlllIIllIlIIIIIllIlIlIlIlllllllIl;
   private static String[] c;
   private static String[] d;

   public lllIIIIIIlllllIIIllIIllIIllIlIIIlIllIlllIIlIllIIlIlIlllIIIIIIIlIlIlIIlIlIlIllllIIIIIl() {
      short var10001 = 10668;
      short var10002 = 5107;
      super("Auto Sell");
      this.llIllIllIllllllIllIlIIIlIllIIlIlIllIllIllIIIllIIlIlIIIllllllllIllIlllllIlIIlIlIlllllI = lllIIIIIIlllllIIIllIIllIIllIlIIIlIllIlllIIlIllIIlIlIlllIIIIIIIlIlIlIIlIlIlIllllIIIIIl.IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl;
      String[] var2 = new String[1];
      short var10003 = 10687;
      short var10004 = -13838;
      var2[0] = "Builder";
      this.lllIlIIIIIllIIIIlllIlllIIIlllIllllIIIlIIlIlIIlllIIIIIlIllIlIlIlllIlIIlllIIlIlIIlllIlI = CollectionsKt.arrayListOf(var2);
      var2 = new String[14];
      var10003 = 10650;
      var10004 = 9311;
      var2[0] = "Mithril";
      var10003 = 10667;
      var10004 = -15577;
      var2[1] = "Titanium";
      var10003 = 10655;
      var10004 = 25912;
      var2[2] = "Goblin";
      var10003 = 10632;
      var10004 = 32331;
      var2[3] = "Ice";
      var10003 = 10661;
      var10004 = 26395;
      var2[4] = "Glacite";
      var10003 = 10666;
      var10004 = 5781;
      var2[5] = "Cobblestone";
      var10003 = 10674;
      var10004 = 23292;
      var2[6] = "Rune ";
      var10003 = 10626;
      var10004 = -29120;
      var2[7] = "Endstone";
      var10003 = 10660;
      var10004 = 2510;
      var2[8] = "Hard Stone";
      var10003 = 10684;
      var10004 = -20975;
      var2[9] = "Obsidian";
      var10003 = 10669;
      var10004 = 1856;
      var2[10] = "End Stone";
      var10003 = 10627;
      var10004 = 20879;
      var2[11] = "Flawed";
      var10003 = 10664;
      var10004 = 10795;
      var2[12] = "Rough";
      var10003 = 10686;
      var10004 = 26352;
      var2[13] = "Stone";
      this.lIIlIlIlIllIlIIIlllIllllIllIIlllllIlIlIIlIIlIIlIIlllIlllIIllIIlllIIIIIlIIIIIlIlllllIl = CollectionsKt.listOf(var2);
      var2 = new String[15];
      var10003 = 10685;
      var10004 = 5598;
      var2[0] = "Drill";
      var10003 = 10681;
      var10004 = 22603;
      var2[1] = "Pickaxe";
      var10003 = 10630;
      var10004 = 31251;
      var2[2] = "Tasty";
      var10003 = 10658;
      var10004 = -15349;
      var2[3] = "Jewel";
      var10003 = 10657;
      var10004 = 31231;
      var2[4] = "Omelette";
      var10003 = 10638;
      var10004 = 13761;
      var2[5] = "Sludge";
      var10003 = 10649;
      var10004 = -26780;
      var2[6] = "Minecart";
      var10003 = 10636;
      var10004 = 28056;
      var2[7] = "Sword";
      var10003 = 10683;
      var10004 = -2260;
      var2[8] = "Ice Spray";
      var10003 = 10633;
      var10004 = -27342;
      var2[9] = "Barrel";
      var10003 = 10631;
      var10004 = -11685;
      var2[10] = "Slice";
      var10003 = 10679;
      var10004 = 27352;
      var2[11] = "Gauntlet";
      var10003 = 10680;
      var10004 = -30940;
      var2[12] = "Sack";
      var10003 = 10656;
      var10004 = 15977;
      var2[13] = "Bob-ombs";
      var10003 = 10670;
      var10004 = -32373;
      var2[14] = "Necklace";
      this.lIlIIIlIlIllllIlIIllIIllIIIIllllIIlIIlllIlIIIlIIlIIIlllIlIllIIlIllllIIIlIlIllIIllIlll = CollectionsKt.listOf(var2);
      String var10000 = IlllIIIIlIIlIlIlIIlIIlllIlIIIllllIlIlllIIlIIllIIllIlIIlIllIlllIIIlIIIIlllIIlllIIllIlI.B();
      this.IIllIlIIIIlIllllllllllIlIIllIIIIllIlIllIlllIIlIIlIIIIIlIlIIlIlIIlIllIllIIIIIllllIlIIl = 400 + Random.Default.nextInt(200);
      this.llIIlIIIlIlIlIIIllIlIlllllllllIllIlIlIIIlIlIllIllIIIllIIlllllIIllIlIIlIllllIlIllIlllI = new Vec3(-8.5, 70.0, -61.5);
      this.IllIlllIlIIlIlIllIlllIlIlIIIIIIIllllllIIIIIllIIIlIlIllllIlllIllIllllIllllIlllllIllIIl = new BlockPos(-10, 70, -60);
      String var1 = var10000;

      try {
         this.IlIlIlIIIIIlIllllllIllIIIIllIlIIlIIIlllllIllIIlIIlIIIllIlIlIIllIlIIllIIllllIlIIllIlIl = new Vec3(-33.5, 72.0, -22.5);
         this.IIllllIllllIIIIllIIlIllIIlIllIlIlllIlIlIlIIIllIllIllIllIlIIIlllIlllIlIllllIlIIlIIllll = new BlockPos(-34, 72, -25);
         if (var1 == null) {
            lllIlIIllIlIIIIIllllIllIlllllIlIIIIIIlIlIllIIlIIlllIllIlllllIIIIIIlIIIIIlIllllIlllIll.b(
               new lllIlIIllIlIIIIIllllIllIlllllIlIIIIIIlIlIllIIlIIlllIllIlllllIIIIIIlIIIIIlIllllIlllIll[5]
            );
         }
      } catch (NoWhenBranchMatchedException var3) {
         throw (RuntimeException)a(var3);
      }
   }

   public void g() {
      String gate = IlllIIIIlIIlIlIlIIlIIlllIlIIIllllIlIlllIIlIIllIIllIlIIlIllIlllIIIlIIIIlllIIlllIIllIlI.B();
      int phase = this.c().ordinal();
      if (phase == 1) {
         if (gate != null && (!this.f() || this.e().a().ordinal() != 3)) {
            return;
         }
         this.a(this.llIllIllIllllllIllIlIIIlIllIIlIlIllIllIllIIIllIIlIlIIIllllllllIllIlllllIlIIlIlIlllllI == IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll.IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII
            ? IlIlIIIllIIlIIlllIlIlIlIIlIIIlIllIllIIIllIIlIlIIllIIlIIlIlllIIIlllIlIIlIIIIlIllIlIlII.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll.IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII
            : IlIlIIIllIIlIIlllIlIlIlIIlIIIlIllIllIIIllIIlIlIIllIIlIIlIlllIIIlllIlIIlIIIIlIllIlIlII.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl);
         if (gate != null) {
            return;
         }
      } else if (gate == null || phase < 2 || phase > 4) {
         return;
      }

      boolean bazaar = phase == 4;
      if (gate != null && this.llIllIllIllllllIllIlIIIlIllIIlIlIllIllIllIIIllIIlIlIIIllllllllIllIlllllIlIIlIlIlllllI != (phase == 2 ? IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl : IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll.IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII)) {
         llIIlllIIllIlllllllIllIlIIIIllllllIlIlIIllllllIllllIIIIlIIIlllllIlllIlIIlIlIllIIIlIIl.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.t();
         return;
      }
      if (phase == 3) {
         if (this.d().a((Number)1000)) {
            this.d().f();
            me.octo.client.utils.player.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.a((Object)"/bz");
         }
         return;
      }

      var selection = this.IllIIlllIIIlllllIlIIIllllIllIIlIIIIIlIIIIIIlIlllllllIIIlllIIllllIlIlIlIIlIlIIlllIllll;
      if (gate != null && selection != null && IllIIlIIIIlIIIlIlIlllllIIIIlllllIlIllIllIIllIIlllIllllIIIlIIIllIIlIIIIllIlIlIIIlllIll.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.K() != selection.b()) {
         IllIIlIIIIlIIIlIlIlllllIIIIlllllIlIllIllIIllIIlllIllllIIIlIIIllIIlIIIIllIlIlIIIlllIll.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.b(selection.b());
         return;
      }
      Vec3 target = bazaar ? this.IlIlIlIIIIIlIllllllIllIIIIllIlIIlIIIlllllIllIIlIIlIIIllIlIlIIllIlIIllIIllllIlIIllIlIl : this.llIIlIIIlIlIlIIIllIlIlllllllllIllIlIlIIIlIlIllIllIIIllIIlllllIIllIlIIlIllllIlIllIlllI;
      double distance = IlIIIllIllIIIIIIIIllIIIIIlIlIIIlIllIlllIlIlIlIIIllIlIIIlIIlIlIllIllIIlllIlllIllllIlIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.b(target, false);
      if (gate != null) {
         if (distance < 3.0) {
            llIIlllIIllIlllllllIllIlIIIIllllllIlIlIIllllllIllllIIIIlIIIlllllIlllIlIIlIlIllIIIlIIl.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.r();
            if (!IllllllIllIIIllIllIIlIIIllIllIlIlIlIllllllllIIlllIllllIllIlIIIIlIIlIIIlIIlIlIIlIIIIlI.IllIlllIlIIlIlIllIlllIlIlIIIIIIIllllllIIIIIllIIIlIlIllllIlllIllIllllIllllIlllllIllIIl.e().d()) {
               IllllllIllIIIllIllIIlIIIllIllIlIlIlIllllllllIIlllIllllIllIlIIIIlIIlIIIlIIlIlIIlIIIIlI.IllIlllIlIIlIlIllIlllIlIlIIIIIIIllllllIIIIIllIIIlIlIllllIlllIllIllllIllllIlllllIllIIl.e().k();
            }
         } else if (IllllllIllIIIllIllIIlIIIllIllIlIlIlIllllllllIIlllIllllIllIlIIIIlIIlIIIlIIlIlIIlIIIIlI.IllIlllIlIIlIlIllIlllIlIlIIIIIIIllllllIIIIIllIIIlIlIllllIlllIllIllllIllllIlllllIllIIl.e().d()) {
            IllIllllIlIllIIIlIlIlIllllllllIlIlIIllIIIIIllllIIlllIllIlIlIIIIIlIlllIlllIllIIlllllll.a(IllllllIllIIIllIllIIlIIIllIllIlIlIlIllllllllIIlllIllllIllIlIIIIlIIlIIIlIIlIlIIlIIIIlI.IllIlllIlIIlIlIllIlllIlIlIIIIIIIllllllIIIIIllIIIlIlIllllIlllIllIllllIllllIlllllIllIIl.e(), bazaar ? this.IIllllIllllIIIIllIIlIllIIlIllIlIlllIlIlIlIIIllIllIllIllIlIIIlllIlllIlIllllIlIIlIIllll : this.IllIlllIlIIlIlIllIlllIlIlIIIIIIIllllllIIIIIllIIIlIlIllllIlllIllIllllIllllIlllllIllIIl, null, false, 6, null);
         }
         if (!IllllllIllIIIllIllIIlIIIllIllIlIlIlIllllllllIIlllIllllIllIlIIIIlIIlIIIlIIlIlIIlIIIIlI.IllIlllIlIIlIlIllIlllIlIlIIIIIIIllllllIIIIIllIIIlIlIllllIlllIllIllllIllllIlllllIllIIl.e().d()) {
            return;
         }
      } else if (distance == 3.0) {
         return;
      }

      Vec3 aim = target.add(0.0, 1.52, 0.0);
      Intrinsics.checkNotNullExpressionValue(aim, "add(...)");
      IllIIlIllIIIllIlIIlIIIlllllllllIIIIIIIIIlIlllIIIlIlIIIlIlIIlllIIIlIllllIIlIlIIlIlllIl.a(aim);
      var level = this.a().level;
      Intrinsics.checkNotNull(level);
      var entities = level.entitiesForRendering();
      Intrinsics.checkNotNullExpressionValue(entities, "entitiesForRendering(...)");
      Entity found = null;
      for (Entity entity : entities) {
         double delta;
         do {
            var metric = IlIIIllIllIIIIIIIIllIIIIIlIlIIIlIllIlllIlIlIlIIIllIlIIIlIIlIlIllIllIIlllIlllIllllIlIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl;
            Intrinsics.checkNotNull(entity);
            delta = metric.c(target, IIlllIlIIIlllllllIIlllllIIIlIIllIIlllIlllllIIlIllllIIlllIIllllIIlIlIllllIllIlllllIlll.a(entity));
            // The null branch rechecks the same entry until dcmpg returns zero.
         } while (gate == null && delta != 0.01);
         if (delta < 0.01) {
            found = entity;
            break;
         }
      }
      if (found != null && Math.abs(lIlIIIlIlIllllllIllllIIIIllIlllIIllIlllIlIIllIlllllllIllIIIIlIIIIIIIIllllIIIlllIlIlII.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.c(target).a()) < 5.0F && this.d().a((Number)1500)) {
         me.octo.client.utils.player.IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.a(found);
         this.d().f();
      }
   }

   public void b(@NotNull llIlIllIllIllIlIllllIIlIlllIIIlllIlIllIllIIlIIIlIIlIIllllllIIlIlIIllIIIlIlIllIIllIllI param1) {
      String gate = IlllIIIIlIIlIlIlIIlIIlllIlIIIllllIlIlllIIlIIllIIllIlIIlIllIlllIIIlIIIIlllIIlllIIllIlI.B();
      Intrinsics.checkNotNullParameter(param1, "event");
      if (gate != null && (param1.k() == null || param1.m() == null) || param1.l() == null) {
         return;
      }
      if (!this.d().a((Number)this.IIllIlIIIIlIllllllllllIlIIllIIIIllIlIllIlllIIlIIlIIIIIlIlIIlIlIIlIllIllIIIIIllllIlIIl)) {
         return;
      }

      switch (gate == null ? 0 : this.llIllIllIllllllIllIlIIIlIllIIlIlIllIllIllIIIllIIlIlIIIllllllllIllIlllllIlIIlIlIlllllI.ordinal()) {
         case 0:
            if (gate != null && !Intrinsics.areEqual(param1.k(), "SkyBlock Menu")) {
               return;
            }
            if (param1.m().get(51).getItem() == null) {
               return;
            }
            me.octo.client.utils.player.IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.a(51, 0, ContainerInput.PICKUP);
            this.a(IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII);
            if (gate != null) {
               return;
            }
            // Null gate falls through at 258 and sends the title to the cast at 316.
         case 1: {
            if (gate != null && !Intrinsics.areEqual(param1.k(), "Booster Cookie")) {
               return;
            }
            var slot = gate == null ? (Slot)(Object)param1.k() : param1.m().get(49);
            var stack = slot.getItem();
            if (stack == null) {
               return;
            }
            if (!stack.is(Items.BARRIER)) {
               this.a(IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll.lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI);
               return;
            }
            var player = this.a().player;
            Intrinsics.checkNotNull(player);
            player.closeContainer();
            this.n();
            return;
         }
         case 2:
            if (this.lllIlIIIIIllIIIIlllIlllIIIlllIllllIIIlIIlIlIIlllIIIIIlIllIlIlIlllIlIIlllIIlIlIIlllIlI.contains(param1.k())) {
               this.a(IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll.lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI);
            }
            return;
         case 3: {
            for (Slot slot : CollectionsKt.takeLast(param1.m(), 36)) {
               var stack = slot.getItem();
               if (stack == null) {
                  continue;
               }
               var component = stack.getHoverName();
               if (component == null) {
                  continue;
               }
               String raw = component.getString();
               if (raw == null) {
                  continue;
               }
               String name = IIllIIIlIllllIlIlIIIlIIIlIIIlIIllIIllIIlIllIIIIlIlIIllIIllIIllllIlIIllIIIIIIllIllIlll.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.a(raw);
               if (name == null) {
                  continue;
               }

               // Both StringsKt.contains$default calls use mask 2 (case sensitive).
               var includes = this.lIIlIlIlIllIlIIIlllIllllIllIIlllllIlIlIIlIIlIIlIIlllIlllIIllIIlllIIIIIlIIIIIlIlllllIl;
               boolean matched = false;
               if (!includes.isEmpty()) {
                  for (String token : includes) {
                     if (StringsKt.contains(name, token, false)) {
                        matched = true;
                        break;
                     }
                  }
               }
               if (!matched) {
                  continue;
               }
               var excludes = this.lIlIIIlIlIllllIlIIllIIllIIIIllllIIlIIlllIlIIIlIIlIIIlllIlIllIIlIllllIIIlIlIllIIllIlll;
               boolean excluded = false;
               if (!excludes.isEmpty()) {
                  for (String token : excludes) {
                     if (StringsKt.contains(name, token, false)) {
                        excluded = true;
                        break;
                     }
                  }
               }
               if (!excluded) {
                  me.octo.client.utils.player.IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.a(slot.index, 0, ContainerInput.PICKUP);
                  this.d().f();
                  this.IIllIlIIIIlIllllllllllIlIIllIIIIllIlIllIlllIIlIIlIIIIIlIlIIlIlIIlIllIllIIIIIllllIlIIl = 200 + Random.Default.nextInt(200);
                  return;
               }
            }

            var player = this.a().player;
            if (player != null) {
               player.closeContainer();
            }
            me.octo.client.utils.lIlIIlIlIlIlllIlllIIlllIlIllIIIIIlllIIIIllIIlllIlllllllIllIllIIIIlllIIlIIllIlllIIIlll.a("auto_sell_complete", MapsKt.emptyMap(), true, true);
            lIlIllllIllIIlIIIIIIlIIIlllllIIIIllIIIIIIllllIIIIIIlllIlIllIIIIIIIIllllIIlllllIllIlII.lIlIIIlIlIllllIlIIllIIllIIIIllllIIlIIlllIlIIIlIIlIIIlllIlIllIIlIllllIIIlIlIllIIllIlll = false;
            lIlIllllIllIIlIIIIIIlIIIlllllIIIIllIIIIIIllllIIIIIIlllIlIllIIIIIIIIllllIIlllllIllIlII.IIllIlIIIIlIllllllllllIlIIllIIIIllIlIllIlllIIlIIlIIIIIlIlIIlIlIIlIllIllIIIIIllllIlIIl = false;
            this.a(true);
            return;
         }
         case 4:
            if (StringsKt.startsWith(param1.k(), "Bazaar", false)) {
               this.IIllIlIlIlIIlIIIlIIIIlIlIllllIlIlIIIIlIIlIIlIIlllIllllllIlIIIlIllIllIlllIlIllIllIllIl = true;
               this.llIIllIIllIlIIlIIllllIlIlIIllIlIIIlIIlIIIIlIIIIllIllllIIlIIlllIllIllIlIllIIlllIlIlIlI = 0;
               this.a(IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI);
            }
            return;
         case 5: {
            if (!this.IIllIlIlIlIIlIIIlIIIIlIlIllllIlIlIIIIlIIlIIlIIlllIllllllIlIIIlIllIllIlllIlIllIllIllIl || this.llIIllIIllIlIIlIIllllIlIlIIllIlIIIlIIlIIIIlIIIIllIllllIIlIIlllIllIllIlIllIIlllIlIlIlI >= 1) {
               var player = this.a().player;
               if (player != null) {
                  player.closeContainer();
               }
               this.n();
               return;
            }

            String title = param1.k();
            if (StringsKt.startsWith(title, "Bazaar", false)) {
               var stack = param1.m().get(47).getItem();
               if (stack == null) {
                  return;
               }
               var description = IlIllIIllIIIlllIlIIlIlIIIIIIlIIlIIlllIIIlIllIllllIlIIlIIlllIIIllIllIllIIlIIIlllllIllI.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.d(stack);
               if (!description.isEmpty()) {
                  for (var line : description) {
                     var cleaner = IIllIIIlIllllIlIlIIIlIIIlIIIlIIllIIllIIlIllIIIIlIlIIllIIllIIllllIlIIllIIIIIIllIllIlll.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI;
                     String text = line.getString();
                     Intrinsics.checkNotNullExpressionValue(text, "getString(...)");
                     if (Intrinsics.areEqual(cleaner.a(text), "You don't have anything to sell")) {
                        var player = this.a().player;
                        if (player != null) {
                           player.closeContainer();
                        }
                        this.n();
                        return;
                     }
                  }
               }
               me.octo.client.utils.player.IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.a(47, 0, ContainerInput.PICKUP);
               this.d().f();
               this.IIllIlIIIIlIllllllllllIlIIllIIIIllIlIllIlllIIlIIlIIIIIlIlIIlIlIIlIllIllIIIIIllllIlIIl = 400;
            } else if (StringsKt.startsWith(title, "Are you sure", false)) {
               if (param1.m().get(11).getItem() == null) {
                  return;
               }
               me.octo.client.utils.player.IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.a(11, 0, ContainerInput.PICKUP);
               this.d().f();
               this.IIllIlIIIIlIllllllllllIlIIllIIIIllIlIllIlllIIlIIlIIIIIlIlIIlIlIIlIllIllIIIIIllllIlIIl = 500;
               this.IIllIlIlIlIIlIIIlIIIIlIlIllllIlIlIIIIlIIlIIlIIlllIllllllIlIIIlIllIllIlllIlIllIllIllIl = false;
            }
            return;
         }
         default:
            throw new NoWhenBranchMatchedException();
      }
   }

   public void b(@NotNull IlIIIlIlIIlIlllIlIIlIIllIllIlllllIIIlIllllIlIIIlIlIlllllIIIIIllIlllIlIlllllIlllIlIIll param1) {
java.lang.String var1 = me.octo.client.IlllIIIIlIIlIlIlIIlIIlllIlIIIllllIlIlllIIlIIllIIllIlIIlIllIlllIIIlIIIIlllIIlllIIllIlI.B();
net.minecraft.network.protocol.Packet var2 = param1.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI;
if (!(var2 instanceof net.minecraft.network.protocol.game.ClientboundSystemChatPacket)) {
   return;
}
if (((net.minecraft.network.protocol.game.ClientboundSystemChatPacket)var2).overlay()) {
   return;
}
java.lang.String var3 = me.octo.client.utils.IIllIIIlIllllIlIlIIIlIIIlIIIlIIllIIllIIlIllIIIIlIlIIllIIllIIllllIlIIllIIIIIIllIllIlll.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.a(((net.minecraft.network.protocol.game.ClientboundSystemChatPacket)var2).content().getString());
if (this.llIllIllIllllllIllIlIIIlIllIIlIlIllIllIllIIIllIIlIlIIIllllllllIllIlllllIlIIlIlIlllllI == me.octo.client.lllIIIIIIlllllIIIllIIllIIllIlIIIlIllIlllIIlIllIIlIlIlllIIIIIIIlIlIlIIlIlIlIllllIIIIIl.IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI
      && (kotlin.jvm.internal.Intrinsics.areEqual(var3, "[Bazaar] You don't have enough of an item in your inventories.")
         || kotlin.jvm.internal.Intrinsics.areEqual(var3, "[Bazaar] No items could be matched to buyers!")
         || kotlin.jvm.internal.Intrinsics.areEqual(var3, "[Bazaar] You don't have anything to sell!"))) {
   this.IIllIlIlIlIIlIIIlIIIIlIlIllllIlIlIIIIlIIlIIlIIlllIllllllIlIIIlIllIllIlllIlIllIllIllIl = true;
   this.llIIllIIllIlIIlIIllllIlIlIIllIlIIIlIIlIIIIlIIIIllIllllIIlIIlllIllIllIlIllIIlllIlIlIlI++;
}
if (var3.startsWith("This server is too laggy to use the Bazaar")
      && (this.llIllIllIllllllIllIlIIIlIllIIlIlIllIllIllIIIllIIlIlIIIllllllllIllIlllllIlIIlIlIlllllI == me.octo.client.lllIIIIIIlllllIIIllIIllIIllIlIIIlIllIlllIIlIllIIlIlIlllIIIIIIIlIlIlIIlIlIlIllllIIIIIl.IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI
         || this.c() == me.octo.client.IlIlIIIllIIlIIlllIlIlIlIIlIIIlIllIllIIIllIIlIlIIllIIlIIlIlllIIIlllIlIIlIIIIlIllIlIlII.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll.lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI)) {
   me.octo.client.lllIIIIIIlllllIIIllIIllIIllIlIIIlIllIlllIIlIllIIlIlIlllIIIIIIIlIlIlIIlIlIlIllllIIIIIl.lllllIllllIlIIIIIIlllIIllllllIlIlIIlIIllIIlllllIIlIIIIIIlllllIIllllllllIIIlllIlllllll.f();
   me.octo.client.utils.lIlIIlIlIlIlllIlllIIlllIlIllIIIIIlllIIIIllIIlllIlllllllIllIllIIIIlllIIlIIllIlllIIIlll.a("auto_sell_complete", kotlin.collections.MapsKt.mapOf(kotlin.TuplesKt.to("reason", "bazaar_laggy")), true, true);
   this.a(true);
}
if (var3.startsWith("You need SkyBlock Level 7 to acccess this feature!")) {
   this.k();
}
   }

   private final void n() {
      if (IlllIIIIlIIlIlIlIIlIIlllIlIIIllllIlIlllIIlIIllIIllIlIIlIllIlllIIIlIIIIlllIIlllIIllIlI.B() != null) {
         if (me.octo.client.utils.llIlIIIIlIlllIIllllIIllIllIIIlIIIIIIIlIIIllIIllIllllllllllIllIIIllIlIlIlIlIIlIIIllIII.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.g() && !this.lIIIIIIlllIlllllIlllIllIIIlIlllIllIlIllIIIlllIlIllIlIllllllIIlIIlIlllIIIlIIIlIIlIlIIl) {
            this.a(IlIlIIIllIIlIIlllIlIlIlIIlIIIlIllIllIIIllIIlIlIIllIIlIIlIlllIIIlllIlIIlIIIIlIllIlIlII.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl);
            this.a(IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl);
            me.octo.client.utils.player.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.a((Object)"/sbmenu");
            return;
         }
         this.a(IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl);
      }
      this.a(me.octo.client.IIIIIIIIlIIIIIlIlllIllllIllllIlIlllIIllIIlllIIIlIIIlllIlIlIlIIlllIIlllIIIIIlIIIlIIllI.lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI, 2000);
   }

   private final void o() {
      if (IlllIIIIlIIlIlIlIIlIIlllIlIIIllllIlIlllIIlIIllIIllIlIIlIllIlllIIIlIIIIlllIIlllIIllIlI.B() != null) {
         if (me.octo.client.utils.llIlIIIIlIlllIIllllIIllIllIIIlIIIIIIIlIIIllIIllIllllllllllIllIIIllIlIlIlIlIIlIIIllIII.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.g() && !this.lIIIIIIlllIlllllIlllIllIIIlIlllIllIlIllIIIlllIlIllIlIllllllIIlIIlIlllIIIlIIIlIIlIlIIl) {
            this.a(IlIlIIIllIIlIIlllIlIlIlIIlIIIlIllIllIIIllIIlIlIIllIIlIIlIlllIIIlllIlIIlIIIIlIllIlIlII.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll.lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI);
            this.a(IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll.IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII);
            return;
         }
         this.a(IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll.IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII);
      }
      this.a(me.octo.client.IIIIIIIIlIIIIIlIlllIllllIllllIlIlllIIllIIlllIIIlIIIlllIlIlIlIIlllIIlllIIIIIlIIIlIIllI.lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI, 2000);
   }

   private final void a(
      lllIIIIIIlllllIIIllIIllIIllIlIIIlIllIlllIIlIllIIlIlIlllIIIIIIIlIlIlIIlIlIlIllllIIIIIl.IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll var1
   ) {
      this.llIllIllIllllllIllIlIIIlIllIIlIlIllIllIllIIIllIIlIlIIIllllllllIllIlllllIlIIlIlIlllllI = var1;
      this.d().f();
      this.IIllIlIIIIlIllllllllllIlIIllIIIIllIlIllIlllIIlIIlIIIIIlIlIIlIlIIlIllIllIIIIIllllIlIIl = 400 + Random.Default.nextInt(200);
   }

   public void j() {
      String gate = IlllIIIIlIIlIlIlIIlIIlllIlIIIllllIlIlllIIlIIllIIllIlIIlIllIlllIIIlIIIIlllIIlllIIllIlI.B();
      super.j();
      var active = lIlIllIlIlIllIlllllIlIlIIIlIllIIIllIIlllIIIIIIlIlIIllIIlIlllllIIIlllIlIllIIIlllIllIII.llIIlIIIlIlIlIIIllIlIlllllllllIllIlIlIIIlIlIllIllIIIllIIlllllIIllIlIIlIllllIlIllIlllI;
      var module = gate == null || active instanceof IllllllIllIIIllIllIIlIIIllIllIlIlIlIllllllllIIlllIllllIllIlIIIIlIIlIIIlIIlIlIIlIIIIlI ? (IllllllIllIIIllIllIIlIIIllIllIlIlIlIllllllllIIlllIllllIllIlIIIIlIIlIIIlIIlIlIIlIIIIlI)active : null;
      this.lIIIIIIlllIlllllIlllIllIIIlIlllIllIlIllIIIlllIlIllIlIllllllIIlIIlIlllIIIlIIIlIIlIlIIl = module != null && module.ai();
      lIlIllllIllIIlIIIIIIlIIIlllllIIIIllIIIIIIllllIIIIIIlllIlIllIIIIIIIIllllIIlllllIllIlII.lIlIIIlIlIllllIlIIllIIllIIIIllllIIlIIlllIlIIIlIIlIIIlllIlIllIIlIllllIIIlIlIllIIllIlll = true;
      lIlIllllIllIIlIIIIIIlIIIlllllIIIIllIIIIIIllllIIIIIIlllIlIllIIIIIIIIllllIIlllllIllIlII.IIllIlIIIIlIllllllllllIlIIllIIIIllIlIllIlllIIlIIlIIIIIlIlIIlIlIIlIllIllIIIIIllllIlIIl = true;
      me.octo.client.utils.lIlIIlIlIlIlllIlllIIlllIlIllIIIIIlllIIIIllIIlllIlllllllIllIllIIIIlllIIlIIllIlllIIIlll.a(
         "auto_sell_start", MapsKt.mapOf(kotlin.TuplesKt.to("bazaar_first", IIlIIllIIlIIIIllIIIIllllIIIIIIlllIIllIllllIlIlIIllIlIlIIIIIlllIIllIIIlllIlIllIIIllIlI.a().al())), false, true
      );
      if (gate != null && IIlIIllIIlIIIIllIIIIllllIIIIIIlllIIllIllllIlIlIIllIlIlIIIIIlllIIllIIIlllIlIllIIIllIlI.a().al()) {
         this.o();
      } else {
         this.n();
      }
   }

   public void k() {
      super.k();
      lIlIllllIllIIlIIIIIIlIIIlllllIIIIllIIIIIIllllIIIIIIlllIlIllIIIIIIIIllllIIlllllIllIlII.lIlIIIlIlIllllIlIIllIIllIIIIllllIIlIIlllIlIIIlIIlIIIlllIlIllIIlIllllIIIlIlIllIIllIlll = false;
      lIlIllllIllIIlIIIIIIlIIIlllllIIIIllIIIIIIllllIIIIIIlllIlIllIIIIIIIIllllIIlllllIllIlII.IIllIlIIIIlIllllllllllIlIIllIIIIllIlIllIlllIIlIIlIIIIIlIlIIlIlIIlIllIllIIIIIllllIlIIl = false;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static {
      char[] var20 = null; // PX-FIX
   pxClinit: {
      String[] var5 = new String[58];
      int var3 = 0;
      String var2 = "}À\u0013®ñ.\u0000¸2Ý×äLÙTArQ\u00adq\u0005ö&îÖlá7áéÅy\tíÕ\u0084M\u001fÚüa\u0003Ú ´¹§o\u0097g*Â\u0094Ë;±s4&\t\\hÎ\u00adóø\u0083\u001fE\tYÛúì\u0014Qhëz\u000bË\u0000hô¿IÙÁÙôÈ\bl\u00ad\u007f\u0084\u008b(\u001by\u0005k5XWH\fÒ@V0n¥c±)è\u001b\u001f\u0005h\u0091ùðr\f]¨ÿ\u001d¿thy5&Ý\u008a\nó\u0081\u0015\rN\u0086%Ó Å\u0007\u0086qF¸\u001cð\u001e\u0005ZÚgãé\u000eP»7\u0092à¶(jê^\rÒÖ\u0085\bÔ¶ªmäÔÀ|\b¿slÖÑÓ;°\u0005\u0085L¾\tÀ\u0007\\Ò°ùÆ'þ\b\u0014Ä\u000fËhÈ8f\u0005×ö\u0007\u009a8\b)CT¼¼\bî\u0096\tXÍV\u0082 \u0098ãY©\u0004\bù\u0003\r\u0007Y\rJ\u009a×±n-çYõOb!ÏauÌñÎI5]¡IÀ§Ï2BiÑ³\u008bäi\u008c\tç§fi\u0099äè\u001eéböN¯ã°\b<è\u0005*ÿ\u0016Ü\u0002\u00032§®)\u0003_i\u008fñ9½b;»8\u00809\u00139tÚMH§ð²¦\u0096hh¥fßÏ¨Îfº;Ø\u0006\u0002¥\u0015è\u0005A¨\u0006¿³\u0005\u0081ÑÄøÕ\u0006Õz¿á%Ó\u000f¯G\u0094HÇd\u0095¨\u0087óvN.ý©\u0006_\u009cÿ\u0002³Q\fX\u001f\u0007ÛDØ&\u0014\u0089\u0002\u0012ø\u0005}Æ¡'\"\u0012T\u0089ë\u0091(_hÏ8\u001f\u0091ÈÌW`aÁ\u0094\u0019À°ýÈÁ¨\u001bw|Äg¸)ÝÝíy\t\u008d\u009e\u0086#Cù¾\u0007¶_&\u008f\u007fÃï\u0003ª3\b\u0006@¦(ÿ¬3\u0005\u0007õ\u0015\u00936\u0005½{¿ù&\u0006<*¯}Q\f*ö\u001e1Á²Ê«cZm\u0095´{}^VØKI\u001bÐ° ¼«E¢Îö\u001e8êJ\u008dj¡V)®ù\u001d¼\bY@úÌ3wN\\\u0006\u001e\u0012tÀVy\u00199\u009eÂ\r&\u0010ç`ã&\u0094äWV\u0012\u009c\u0080'²[a\u009b¿î!\r\u0005µ¸æÝ%\u0085\u0018\u000f\u0010´x¶\u001f¦Ô\u008b,>Rýºøì\u0099(¼\u0091Z\nYa\f\u008e®\u008ff*'þ¢\u0092@³õ\u0006èõ\u0088D¦\u009b>çXõob%ÏáuËñ\u008e\u0000Ò\u001eL>JÔGc®Ô\u0015\"\u0018~i\u007f\u000e\u001cß1ÅQ§×f¾\u001dÜög\u0004ÐN¡vx`Ê\u001e\u007fõ¥¿-ï\u0016°\u0005m\u0006[PC2Ìå\u0007îo\u0015ÕÚ*·\u0012\u0086;±Çc\u0095\u0001\u0096\u001544\u00adxûöô\u0013&\u000e\u0013+ÅëÆª÷RM\u0099\u0018ÀZf\b\u008e\u0019\u0003\u0016PöË²";
      int var4 = "}À\u0013®ñ.\u0000¸2Ý×äLÙTArQ\u00adq\u0005ö&îÖlá7áéÅy\tíÕ\u0084M\u001fÚüa\u0003Ú ´¹§o\u0097g*Â\u0094Ë;±s4&\t\\hÎ\u00adóø\u0083\u001fE\tYÛúì\u0014Qhëz\u000bË\u0000hô¿IÙÁÙôÈ\bl\u00ad\u007f\u0084\u008b(\u001by\u0005k5XWH\fÒ@V0n¥c±)è\u001b\u001f\u0005h\u0091ùðr\f]¨ÿ\u001d¿thy5&Ý\u008a\nó\u0081\u0015\rN\u0086%Ó Å\u0007\u0086qF¸\u001cð\u001e\u0005ZÚgãé\u000eP»7\u0092à¶(jê^\rÒÖ\u0085\bÔ¶ªmäÔÀ|\b¿slÖÑÓ;°\u0005\u0085L¾\tÀ\u0007\\Ò°ùÆ'þ\b\u0014Ä\u000fËhÈ8f\u0005×ö\u0007\u009a8\b)CT¼¼\bî\u0096\tXÍV\u0082 \u0098ãY©\u0004\bù\u0003\r\u0007Y\rJ\u009a×±n-çYõOb!ÏauÌñÎI5]¡IÀ§Ï2BiÑ³\u008bäi\u008c\tç§fi\u0099äè\u001eéböN¯ã°\b<è\u0005*ÿ\u0016Ü\u0002\u00032§®)\u0003_i\u008fñ9½b;»8\u00809\u00139tÚMH§ð²¦\u0096hh¥fßÏ¨Îfº;Ø\u0006\u0002¥\u0015è\u0005A¨\u0006¿³\u0005\u0081ÑÄøÕ\u0006Õz¿á%Ó\u000f¯G\u0094HÇd\u0095¨\u0087óvN.ý©\u0006_\u009cÿ\u0002³Q\fX\u001f\u0007ÛDØ&\u0014\u0089\u0002\u0012ø\u0005}Æ¡'\"\u0012T\u0089ë\u0091(_hÏ8\u001f\u0091ÈÌW`aÁ\u0094\u0019À°ýÈÁ¨\u001bw|Äg¸)ÝÝíy\t\u008d\u009e\u0086#Cù¾\u0007¶_&\u008f\u007fÃï\u0003ª3\b\u0006@¦(ÿ¬3\u0005\u0007õ\u0015\u00936\u0005½{¿ù&\u0006<*¯}Q\f*ö\u001e1Á²Ê«cZm\u0095´{}^VØKI\u001bÐ° ¼«E¢Îö\u001e8êJ\u008dj¡V)®ù\u001d¼\bY@úÌ3wN\\\u0006\u001e\u0012tÀVy\u00199\u009eÂ\r&\u0010ç`ã&\u0094äWV\u0012\u009c\u0080'²[a\u009b¿î!\r\u0005µ¸æÝ%\u0085\u0018\u000f\u0010´x¶\u001f¦Ô\u008b,>Rýºøì\u0099(¼\u0091Z\nYa\f\u008e®\u008ff*'þ¢\u0092@³õ\u0006èõ\u0088D¦\u009b>çXõob%ÏáuËñ\u008e\u0000Ò\u001eL>JÔGc®Ô\u0015\"\u0018~i\u007f\u000e\u001cß1ÅQ§×f¾\u001dÜög\u0004ÐN¡vx`Ê\u001e\u007fõ¥¿-ï\u0016°\u0005m\u0006[PC2Ìå\u0007îo\u0015ÕÚ*·\u0012\u0086;±Çc\u0095\u0001\u0096\u001544\u00adxûöô\u0013&\u000e\u0013+ÅëÆª÷RM\u0099\u0018ÀZf\b\u008e\u0019\u0003\u0016PöË²"
         .length();
      char var1 = '\b';
      int var8 = -1;

      label52:
      while (true) {
         byte var10000 = 79;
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
                     case 0 -> 116;
                     case 1 -> 20;
                     case 2 -> 112;
                     case 3 -> 48;
                     case 4 -> 88;
                     case 5 -> 60;
                     default -> 17;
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
                     d = new String[58];
                     IlIIlllIllIIlIlllIlIIlIIlIIIlllIIIllIlIllllllIlllIIIIIIlIlIIIIllIIlllIIlIlIIIIlllllII = new lllIIIIIIlllllIIIllIIllIIllIlIIIlIllIlllIIlIllIIlIlIlllIIIIIIIlIlIlIIlIlIlIllllIIIIIl.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll(
                        (kotlin.jvm.internal.DefaultConstructorMarker) null
                     );
                     lllllIllllIlIIIIIIlllIIllllllIlIlIIlIIllIIlllllIIlIIIIIIlllllIIllllllllIIIlllIlllllll = new lIIllIIIlllIIIlIIIIllllllIIlllIIllllIIIllllllllIIlIIIlllIllllIlllIllIIIIIIllIIIlllIlI();
                     llllllIIIlIlIIIllllIIIIllIIlIlIlIIIlIIlIlIIIlllIlIllIlllIIllIlIIIIIllIlIlIlIlllllllIl = new lIIllIIIlllIIIlIIIIllllllIIlllIIllllIIIllllllllIIlIIIlllIllllIlllIllIIIIIIllIIIlllIlI();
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

                  var2 = "\u00856û(s -¹\u000e±Ò«î103;ï\u008ev\u0018\u00adG";
                  var4 = "\u00856û(s -¹\u000e±Ò«î103;ï\u008ev\u0018\u00adG".length();
                  var1 = '\b';
                  var8 = -1;
            }

            var10000 = 86;
            var10001 = var2.substring(++var8, var8 + var1);
            var10002 = 0;
         }
      }
   }
}

   private static NoWhenBranchMatchedException a(NoWhenBranchMatchedException var0) {
      return var0;
   }

   private static String b(int var0, int var1) {
      int var2 = (var0 ^ 10670) & 65535;
      if (d[var2] == null) {
         char[] var3 = c[var2].toCharArray();

         short var4 = switch (var3[0] & 0xFF) {
            case 0 -> 57;
            case 1 -> 76;
            case 2 -> 37;
            case 3 -> 211;
            case 4 -> 247;
            case 5 -> 154;
            case 6 -> 113;
            case 7 -> 152;
            case 8 -> 122;
            case 9 -> 228;
            case 10 -> 172;
            case 11 -> 181;
            case 12 -> 203;
            case 13 -> 4;
            case 14 -> 168;
            case 15 -> 0;
            case 16 -> 252;
            case 17 -> 19;
            case 18 -> 91;
            case 19 -> 50;
            case 20 -> 56;
            case 21 -> 5;
            case 22 -> 201;
            case 23 -> 11;
            case 24 -> 77;
            case 25 -> 98;
            case 26 -> 12;
            case 27 -> 101;
            case 28 -> 48;
            case 29 -> 178;
            case 30 -> 58;
            case 31 -> 66;
            case 32 -> 133;
            case 33 -> 109;
            case 34 -> 8;
            case 35 -> 202;
            case 36 -> 87;
            case 37 -> 44;
            case 38 -> 149;
            case 39 -> 116;
            case 40 -> 47;
            case 41 -> 216;
            case 42 -> 169;
            case 43 -> 42;
            case 44 -> 62;
            case 45 -> 214;
            case 46 -> 185;
            case 47 -> 177;
            case 48 -> 217;
            case 49 -> 123;
            case 50 -> 137;
            case 51 -> 196;
            case 52 -> 150;
            case 53 -> 13;
            case 54 -> 17;
            case 55 -> 82;
            case 56 -> 195;
            case 57 -> 28;
            case 58 -> 162;
            case 59 -> 248;
            case 60 -> 171;
            case 61 -> 94;
            case 62 -> 244;
            case 63 -> 135;
            case 64 -> 118;
            case 65 -> 179;
            case 66 -> 166;
            case 67 -> 173;
            case 68 -> 130;
            case 69 -> 114;
            case 70 -> 131;
            case 71 -> 220;
            case 72 -> 234;
            case 73 -> 69;
            case 74 -> 229;
            case 75 -> 38;
            case 76 -> 80;
            case 77 -> 111;
            case 78 -> 141;
            case 79 -> 221;
            case 80 -> 41;
            case 81 -> 32;
            case 82 -> 128;
            case 83 -> 29;
            case 84 -> 225;
            case 85 -> 23;
            case 86 -> 59;
            case 87 -> 36;
            case 88 -> 110;
            case 89 -> 237;
            case 90 -> 159;
            case 91 -> 22;
            case 92 -> 218;
            case 93 -> 213;
            case 94 -> 183;
            case 95 -> 105;
            case 96 -> 71;
            case 97 -> 224;
            case 98 -> 25;
            case 99 -> 2;
            case 100 -> 138;
            case 101 -> 102;
            case 102 -> 165;
            case 103 -> 205;
            case 104 -> 30;
            case 105 -> 83;
            case 106 -> 250;
            case 107 -> 27;
            case 108 -> 227;
            case 109 -> 6;
            case 110 -> 43;
            case 111 -> 191;
            case 112 -> 167;
            case 113 -> 182;
            case 114 -> 74;
            case 115 -> 223;
            case 116 -> 93;
            case 117 -> 125;
            case 118 -> 35;
            case 119 -> 208;
            case 120 -> 242;
            case 121 -> 192;
            case 122 -> 212;
            case 123 -> 249;
            case 124 -> 16;
            case 125 -> 67;
            case 126 -> 70;
            case 127 -> 106;
            case 128 -> 187;
            case 129 -> 163;
            case 130 -> 10;
            case 131 -> 193;
            case 132 -> 52;
            case 133 -> 34;
            case 134 -> 134;
            case 135 -> 254;
            case 136 -> 246;
            case 137 -> 18;
            case 138 -> 176;
            case 139 -> 155;
            case 140 -> 153;
            case 141 -> 24;
            case 142 -> 15;
            case 143 -> 180;
            case 144 -> 251;
            case 145 -> 115;
            case 146 -> 26;
            case 147 -> 49;
            case 148 -> 96;
            case 149 -> 81;
            case 150 -> 156;
            case 151 -> 95;
            case 152 -> 240;
            case 153 -> 60;
            case 154 -> 121;
            case 155 -> 197;
            case 156 -> 86;
            case 157 -> 46;
            case 158 -> 92;
            case 159 -> 186;
            case 160 -> 236;
            case 161 -> 72;
            case 162 -> 126;
            case 163 -> 51;
            case 164 -> 144;
            case 165 -> 89;
            case 166 -> 230;
            case 167 -> 204;
            case 168 -> 200;
            case 169 -> 241;
            case 170 -> 143;
            case 171 -> 139;
            case 172 -> 64;
            case 173 -> 231;
            case 174 -> 75;
            case 175 -> 68;
            case 176 -> 20;
            case 177 -> 21;
            case 178 -> 142;
            case 179 -> 198;
            case 180 -> 160;
            case 181 -> 108;
            case 182 -> 161;
            case 183 -> 245;
            case 184 -> 120;
            case 185 -> 55;
            case 186 -> 107;
            case 187 -> 40;
            case 188 -> 85;
            case 189 -> 33;
            case 190 -> 3;
            case 191 -> 88;
            case 192 -> 104;
            case 193 -> 97;
            case 194 -> 146;
            case 195 -> 235;
            case 196 -> 184;
            case 197 -> 190;
            case 198 -> 219;
            case 199 -> 61;
            case 200 -> 78;
            case 201 -> 65;
            case 202 -> 100;
            case 203 -> 14;
            case 204 -> 148;
            case 205 -> 189;
            case 206 -> 99;
            case 207 -> 90;
            case 208 -> 1;
            case 209 -> 243;
            case 210 -> 84;
            case 211 -> 164;
            case 212 -> 215;
            case 213 -> 199;
            case 214 -> 174;
            case 215 -> 210;
            case 216 -> 222;
            case 217 -> 158;
            case 218 -> 132;
            case 219 -> 209;
            case 220 -> 147;
            case 221 -> 112;
            case 222 -> 206;
            case 223 -> 255;
            case 224 -> 239;
            case 225 -> 207;
            case 226 -> 145;
            case 227 -> 175;
            case 228 -> 9;
            case 229 -> 79;
            case 230 -> 103;
            case 231 -> 232;
            case 232 -> 233;
            case 233 -> 140;
            case 234 -> 194;
            case 235 -> 238;
            case 236 -> 54;
            case 237 -> 151;
            case 238 -> 39;
            case 239 -> 188;
            case 240 -> 226;
            case 241 -> 31;
            case 242 -> 157;
            case 243 -> 53;
            case 244 -> 253;
            case 245 -> 7;
            case 246 -> 170;
            case 247 -> 136;
            case 248 -> 73;
            case 249 -> 117;
            case 250 -> 45;
            case 251 -> 129;
            case 252 -> 127;
            case 253 -> 124;
            case 254 -> 119;
            default -> 63;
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


@NotNull
   public static final me.octo.client.utils.lIIllIIIlllIIIlIIIIllllllIIlllIIllllIIIllllllllIIlIIIlllIllllIlllIllIIIIIIllIIIlllIlI p() {
      return lllllIllllIlIIIIIIlllIIllllllIlIlIIlIIllIIlllllIIlIIIIIIlllllIIllllllllIIIlllIlllllll;
   }

@NotNull
   public static final me.octo.client.utils.lIIllIIIlllIIIlIIIIllllllIIlllIIllllIIIllllllllIIlIIIlllIllllIlllIllIIIIIIllIIIlllIlI q() {
      return llllllIIIlIlIIIllllIIIIllIIlIlIlIIIlIIlIlIIIlllIlIllIlllIIllIlIIIIIllIlIlIlIlllllllIl;
   }
   public static enum IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll {
      IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl,
      lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII,
      IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl,
      lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI,
      IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII,
      IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI;

      public static lllIIIIIIlllllIIIllIIllIIllIlIIIlIllIlllIIlIllIIlIlIlllIIIIIIIlIlIlIIlIlIlIllllIIIIIl.IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll[] a() {
         return (lllIIIIIIlllllIIIllIIllIIllIlIIIlIllIlllIIlIllIIlIlIlllIIIIIIIlIlIlIIlIlIlIllllIIIIIl.IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll[])IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll.clone();
      }

      public static lllIIIIIIlllllIIIllIIllIIllIlIIIlIllIlllIIlIllIIlIlIlllIIIIIIIlIlIlIIlIlIlIllllIIIIIl.IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll a(
         String var0
      ) {
         return Enum.valueOf(
            lllIIIIIIlllllIIIllIIllIIllIlIIIlIllIlllIIlIllIIlIlIlllIIIIIIIlIlIlIIlIlIlIllllIIIIIl.IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll.class,
            var0
         );
      }

      @NotNull
      public static EnumEntries<lllIIIIIIlllllIIIllIIllIIllIlIIIlIllIlllIIlIllIIlIlIlllIIIIIIIlIlIlIIlIlIlIllllIIIIIl.IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll> b() {
         return lIlIIllIIIIIIIIlIllIllIllIIIlIlllIlIlIllIlIIlllIllIIIllllllIlIlIIlIIIllIIIlIIlIIIIlll;
      }

      // $VF: Irreducible bytecode was duplicated to produce valid code
      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      private static final IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll[] IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll = new IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll[]{IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl, lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII, IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl, lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI, IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII, IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI};
      private static final EnumEntries<IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll> lIlIIllIIIIIIIIlIllIllIllIIIlIlllIlIlIllIlIIlllIllIIIllllllIlIlIIlIIIllIIIlIIlIIIIlll = kotlin.enums.EnumEntriesKt.enumEntries(IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll);
      public static IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll[] c() {
    IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll[] var0 = new IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll[6];
    var0[0] = IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl;
    var0[1] = lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII;
    var0[2] = IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl;
    var0[3] = lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI;
    var0[4] = IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII;
    var0[5] = IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI;
    return var0;
   }
   }

   public static final class llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll {
        // PX-FIX varargs-ctor: entry args lost by obfuscator
        public llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll(Object... px) {
        }

      private llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll() {
      }

      @NotNull
      public final lIIllIIIlllIIIlIIIIllllllIIlllIIllllIIIllllllllIIlIIIlllIllllIlllIllIIIIIIllIIIlllIlI a() {
         return lllIIIIIIlllllIIIllIIllIIllIlIIIlIllIlllIIlIllIIlIlIlllIIIIIIIlIlIlIIlIlIlIllllIIIIIl.p();
      }

      public final boolean b() {
         String gate = IlllIIIIlIIlIlIlIIlIIlllIlIIIllllIlIlllIIlIIllIIllIlIIlIllIlllIIIlIIIIlllIIlllIIllIlI.B();
         int count = IIIIIIIIlIIIIIlIlllIllllIllllIlIlllIIllIIlllIIIlIIIlllIlIlIlIIlllIIlllIIIIIlIIIlIIllI.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.h();
         if (gate == null) {
            // The original ireturn narrows the count to the low bit for a boolean result.
            return (count & 1) != 0;
         }
         if (count > 2) {
            lllIIIIIIlllllIIIllIIllIIllIlIIIlIllIlllIIlIllIIlIlIlllIIIIIIIlIlIlIIlIlIlIllllIIIIIl.q().f();
         }
         return IIlIIllIIlIIIIllIIIIllllIIIIIIlllIIllIllllIlIlIIllIlIlIIIIIlllIIllIIIlllIlIllIIIllIlI.lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI.aA()
            && lllIIIIIIlllllIIIllIIllIIllIlIIIlIllIlllIIlIllIIlIlIlllIIIIIIIlIlIlIIlIlIlIllllIIIIIl.q().a((Number)1000)
            && this.a().a((Number)60000);
      }

      public llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll(kotlin.jvm.internal.DefaultConstructorMarker p0) { this(); }
   }
}
