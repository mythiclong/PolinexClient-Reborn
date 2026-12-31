package me.octo.client;

import java.util.ArrayList;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import me.octo.client.events.impl.IlIIIllIllIIIIIIIIllIIIIIlIlIIIlIllIlllIlIlIlIIIllIlIIIlIIlIlIllIllIIlllIlllIllllIlIl;
import me.octo.client.events.impl.base.EventPriority;
import me.octo.client.events.impl.base.annotations.SubscribeEvent;
import me.octo.client.utils.IIlllIllIIllIIllIlIIlIlIlIlllllllIllIllIIIIllllIlIIIIIIlIllIIlllIlIlIIIIllllIlllllIIl;
import me.octo.client.utils.IllllIIIIIlllIIllIIIIIllIlIllllIIIIllIlIlIIllIIIlllllIIIIIIIIlIIlIlIIIIIlIllIIIlIlIlI;
import me.octo.client.utils.player.IllIIlIIIIlIIIlIlIlllllIIIIlllllIlIllIllIIllIIlllIllllIIIlIIIllIIlIIIIllIlIlIIIlllIll;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import java.util.Collection;
import kotlin.collections.CollectionsKt;
import me.octo.client.utils.player.IlIllIIllIIIlllIlIIlIlIIIIIIlIIlIIlllIIIlIllIllllIlIIlIIlllIIIllIllIllIIlIIIlllllIllI;
import me.octo.client.utils.IllIIlIllIIlIIlIIllIllllIlllIIIIlIllllIlIllllIIIllllIllIIlIllIIlllllllIIIlllIIIlIllII;
import java.util.List;
import java.util.Locale;
import kotlin.text.StringsKt;

public final class IlllIlIIIIIIIlIllIIllIlIIIIlllIlllIIlIIIllllllIIIlIlIIIIIlllllIlllIIlIllIIlIIllllllII
   extends lIllIIIIIlIIllIlllIIlIIIIIlIlIlIlIIIllIIlIlIlIIIIIIlllIIIlIllIlIIlIIllIIllIlIIIIIlIll {
   public Object receiver; // PX-FIX kotlin lambda receiver

   @NotNull
   public static IlllIlIIIIIIIlIllIIllIlIIIIlllIlllIIlIIIllllllIIIlIlIIIIIlllllIlllIIlIllIIlIIllllllII.IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll IIIllIIlIIlllllIlIlIIIIllIIIIlIlIlllIlIlIlIlIIlIIIlIIllIllIIIIIllllllIlIlIIIIIIIlllll;
   @Nullable
   private me.octo.client.utils.player.IlIllIIllIIIlllIlIIlIlIIIIIIlIIlIIlllIIIlIllIllllIlIIlIIlllIIIllIllIllIIlIIIlllllIllI.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll lIIlIIIIIIIIIIlIlllIlIlIIlllIlIllIIIIIlllIlIlIlllIIIlIlllllllllllllllllllIIIllIIIlIIl;
   @NotNull
   private ArrayList<IlIlllIIIllllIIIIIlIIIIIIIlIllIlIIIlllIllllIlIlIIIlIlIIllIIllIlIIIlllIIIllllllIIlIlll> IIllIIllIllIIlIlIlIllIlIIlIIlIIlIIIIIlIIIIIllIllIIIIIllllIIIlIIllllIIIIllIIllIllIllll;
   @NotNull
   private static IlllIlIIIIIIIlIllIIllIlIIIIlllIlllIIlIIIllllllIIIlIlIIIIIlllllIlllIIlIllIIlIIllllllII IIIlIIllIIlIlIlIlllIIIIlIlIIIIlIllllllIIlllIllIlllIlIllIIllllIIIllllIIlIlIllIIIIllIll;
   @NotNull
   private static llllIlllIlllIlIIIIlllIlIlllllIllllllIllIIIIlIllllllIIIlIIIlIllIIIllllllIlllIlIlIlIllI lIIIIlIIIIlIIllIlIlIIlIlIlIIlIIlIllIIllllIlIllIllIIllIIIIllllllIlIlIlIIllIIlIIIlIlllI;
   private static String[] j;
   private static String[] k;

   public IlllIlIIIIIIIlIllIIllIlIIIIlllIlllIIlIIIllllllIIIlIlIIIIIlllllIlllIIlIllIIlIIllllllII() {
      short var10001 = -25463;
      short var10002 = -10025;
      var10002 = -25457;
      short var10003 = 8736;
      me.octo.client.IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll var3 = me.octo.client.IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI;
      short var10004 = -25442;
      short var10005 = -22896;
      IIlIIIIlllIIlIlIIlllllIllllllIIllllIllllIlIlIIllIlIIIIIIIllllIllIIlllIIIIlllIIlllIlll[] var1 = new IIlIIIIlllIIlIlIIlllllIllllllIIllllIllllIlIlIIllIlIIIIIIIllllIllIIlllIIIIlllIIlllIlll[]{
         lIIIlllIIIllIIIllllIllIIlIIIIllIlIllIlIllIIllllIlIlIllIIIIlllIlIIllIIIIllIlIllIIlIIII.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl
            .a(),
         lIIIlllIIIllIIIllllIllIIlIIIIllIlIllIlIllIIllllIlIlIllIIIIlllIlIIllIIIIllIlIllIIlIIII.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl
            .b(),
         lIIIlllIIIllIIIllllIllIIlIIIIllIlIllIlIllIIllllIlIlIllIIIIlllIlIIllIIIIllIlIllIIlIIII.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl
            .c(),
         lIIIlllIIIllIIIllllIllIIlIIIIllIlIllIlIllIIllllIlIlIllIIIIlllIlIIllIIIIllIlIllIIlIIII.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl
            .d(),
         lIIIlllIIIllIIIllllIllIIlIIIIllIlIllIlIllIIllllIlIlIllIIIIlllIlIIllIIIIllIlIllIIlIIII.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl
            .e(),
         lIIIlllIIIllIIIllllIllIIlIIIIllIlIllIlIllIIllllIlIlIllIIIIlllIlIIllIIIIllIlIllIIlIIII.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl
            .f()
      };
      super("Sand Mining Macro", "Mines sand in the Mushroom Desert using a smooth path route.", var3, "Mushroom Desert", null, null, true, var1, 48, null);
      this.IIllIIllIllIIlIlIlIllIlIIlIIlIIlIIIIIlIIIIIllIllIIIIIllllIIIlIIllllIIIIllIIllIllIllll = new ArrayList<>();
   }

   @Override
   protected void aD() {
      IllllllIllIIIllIllIIlIIIllIllIlIlIlIllllllllIIlllIllllIllIlIIIIlIIlIIIlIIlIlIIlIIIIlI.a(
         this, "Sand travel", IllllllIllIIIllIllIIlIIIllIllIlIlIlIllllllllIIlllIllllIllIlIIIIlIIlIIIlIIlIlIIlIIIIlI.IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII,
         () -> a(this), 5000L, false, false, () -> b(this),
         new IlllIlIIIIIIIlIllIIllIlIIIIlllIlllIIlIIIllllllIIIlIlIIIIIlllllIlllIIlIllIIlIIllllllII.IIIIIIIIlIIIIIlIlllIllllIllllIlIlllIIllIIlllIIIlIIIlllIlIlIlIIlllIIlllIIIIIlIIIlIIllI(this), 48, null
      );
      IllllllIllIIIllIllIIlIIIllIllIlIlIlIllllllllIIlllIllllIllIlIIIIlIIlIIIlIIlIlIIlIIIIlI.a(
         this, "Sand approach", IllllllIllIIIllIllIIlIIIllIllIlIlIlIllllllllIIlllIllllIllIlIIIIlIIlIIIlIIlIlIIlIIIIlI.IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll.IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll,
         30000L, 0L, IlllIlIIIIIIIlIllIIllIlIIIIlllIlllIIlIIIllllllIIIlIlIIIIIlllllIlllIIlIllIIlIIllllllII::br, false, false, () -> c(this),
         new IlllIlIIIIIIIlIllIIllIlIIIIlllIlllIIlIIIllllllIIIlIlIIIIIlllllIlllIIlIllIIlIIllllllII.IlIllIIllIIIlllIlIIlIlIIIIIIlIIlIIlllIIIlIllIllllIlIIlIIlllIIIllIllIllIIlIIIlllllIllI(this), 104, null
      );
      IllllllIllIIIllIllIIlIIIllIllIlIlIlIllllllllIIlllIllllIllIlIIIIlIIlIIIlIIlIlIIlIIIIlI.a(
         this, "Sand path", IllllllIllIIIllIllIIlIIIllIllIlIlIlIllllllllIIlllIllllIllIlIIIIlIIlIIIlIIlIlIIlIIIIlI.IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll.IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll,
         15000L, 0L, IlllIlIIIIIIIlIllIIllIlIIIIlllIlllIIlIIIllllllIIIlIlIIIIIlllllIlllIIlIllIIlIIllllllII::bs, false, false, () -> d(this),
         new IlllIlIIIIIIIlIllIIllIlIIIIlllIlllIIlIIIllllllIIIlIlIIIIIlllllIlllIIlIllIIlIIllllllII.llIIlllIIllIlllllllIllIlIIIIllllllIlIlIIllllllIllllIIIIlIIIlllllIlllIlIIlIlIllIIIlIIl(this), 104, null
      );
      IllllllIllIIIllIllIIlIIIllIllIlIlIlIllllllllIIlllIllllIllIlIIIIlIIlIIIlIIlIlIIlIIIIlI.a(
         this, "Sand mined progress", IllllllIllIIIllIllIIlIIIllIllIlIlIlIllllllllIIlllIllllIllIlIIIIlIIlIIIlIIlIlIIlIIIIlI.IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll.IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll,
         20000L, 0L, IlllIlIIIIIIIlIllIIllIlIIIIlllIlllIIlIIIllllllIIIlIlIIIIIlllllIlllIIlIllIIlIIllllllII::bt, false, false, IlllIlIIIIIIIlIllIIllIlIIIIlllIlllIIlIIIllllllIIIlIlIIIIIlllllIlllIIlIllIIlIIllllllII::bu,
         new IlllIlIIIIIIIlIllIIllIlIIIIlllIlllIIlIIIllllllIIIlIlIIIIIlllllIlllIIlIllIIlIIllllllII.llllIllIIlllIllIIlllIllIIIIlIlIIIIIllIIIlIlllIIllIIllllllIlIlllIIIllIlIIlIlIIllIIIIll(this), 104, null
      );
   }

   @Override
   public void aC() {
      int guard = llIIllIlIIIIllIIlIIIlIllIllIllIIIllllIIlIIlIlIllIIllIIlIlIIIllllllllIIIIllIIlIIlIlIll.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.d();
      if (!this.G() || (guard == 0 && !IllIIlIIIIlIIIlIlIlllllIIIIlllllIlIllIllIIllIIlllIllllIIIlIIIllIIlIIIIllIlIlIIIlllIll.m())) {
         return;
      }
      if ((guard == 0 && this.ap().level == null) || this.ap().player == null) {
         return;
      }

      int phase = this.W().ordinal();
      if (phase == 1 || guard != 0) {
         int area;
         if (guard == 0) {
            if (!this.aK()) {
               return;
            }
            area = this.aJ().a().ordinal();
         } else {
            // At 96 the first dispatch key also selects the second branch.
            area = phase == 1 ? 3 : phase == 6 ? 23 : -1;
         }
         if (area == 3) {
            this.a(me.octo.client.IIIIIIIIlIIIIIlIlllIllllIllllIlIlllIIllIIlllIIIlIIIlllIlIlIlIIlllIIlllIIIIIlIIIlIIllI.llllllIIIlIlIIIllllIIIIllIIlIlIlIIIlIIlIlIIIlllIlIllIlllIIllIlIIIIIllIlIlIlIlllllllIl, 5000);
            if (guard == 0) {
               return;
            }
         }
         if (area == 23 || area == 3) {
            me.octo.client.utils.IIIlIIIIlIlIIllIIIIIlIlllIIIIlllIllllIllllIllllIIllllIlIIIlIlIIIIIIlllIIIlllIllIIIlII.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.a(3000L, () -> IlllIlIIIIIIIlIllIIllIlIIIIlllIlllIIlIIIllllllIIIlIlIIIIIlllllIlllIIlIllIIlIIllllllII.e(this));
         }
         if (guard == 0) {
            return;
         }
      } else if (phase != 6) {
         return;
      }

      boolean active = lIIIIlIIIIlIIllIlIlIIlIlIlIIlIIlIllIIllllIlIllIllIIllIIIIllllllIlIlIlIIllIIlIIIlIlllI.a();
      if (guard == 0 ? !active && this.a_() : active) {
         this.a("Player on route, swapping lobbies", me.octo.client.utils.IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII);
         this.a(me.octo.client.IIIIIIIIlIIIIIlIlllIllllIllllIlIlllIIllIIlllIIIlIIIlllIlIlIlIIlllIIlllIIIIIlIIIlIIllI.lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI, 5000);
         return;
      }
      var selection = this.lIIlIIIIIIIIIIlIlllIlIlIIlllIlIllIIIIIlllIlIlIlllIIIlIlllllllllllllllllllIIIllIIIlIIl;
      if (guard == 0 && selection != null && IllIIlIIIIlIIIlIlIlllllIIIIlllllIlIllIllIIllIIlllIllllIIIlIIIllIIlIIIIllIlIlIIIlllIll.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.K() != selection.b()) {
         IllIIlIIIIlIIIlIlIlllllIIIIlllllIlIllIllIIllIIlllIllllIIIlIIIllIIlIIIIllIlIlIIIlllIll.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.b(selection.b());
         return;
      }
      if (guard != 0 || lIIIIlIIIIlIIllIlIlIIlIlIlIIlIIlIllIIllllIlIllIllIIllIIIIllllllIlIlIlIIllIIlIIIlIlllI.a()) {
         lIIIIlIIIIlIIllIlIlIIlIlIlIIlIIlIllIIllllIlIllIllIIllIIIIllllllIlIlIlIIllIIlIIIlIlllI.h();
         return;
      }

      Iterable<IlIlllIIIllllIIIIIlIIIIIIIlIllIlIIIlllIllllIlIlIIIlIlIIllIIllIlIIIlllIIIllllllIIlIlll> route = this.IIllIIllIllIIlIlIlIllIlIIlIIlIIlIIIIIlIIIIIllIllIIIIIllllIIIlIIllllIIIIllIIllIllIllll;
      List<IlIlllIIIllllIIIIIlIIIIIIIlIllIlIIIlllIllllIlIlIIIlIlIIllIIllIlIIIlllIIIllllllIIlIlll> points = new ArrayList<>();
      for (var point : route) {
         if (point.b() == me.octo.client.IlIllIIllIIIlllIlIIlIlIIIIIIlIIlIIlllIIIlIllIllllIlIIlIIlllIIIllIllIllIIlIIIlllllIllI.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl) {
            points.add(point);
         }
      }
      if (points.isEmpty()) {
         me.octo.client.utils.player.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.c("\u00a7cNo MINE waypoints found in route!");
         this.N();
         return;
      }

      var first = CollectionsKt.first(points);
      var position = me.octo.client.utils.lIllIIlIlIlIlllllIlIIIIlIIlllllllIlllIllIIIlllIIlIIlIllllllllIlIlIlllIlIIIIllIlIIIllI.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.g(first.a());
      if (IllIIlIIIIlIIIlIlIlllllIIIIlllllIlIllIllIIllIIlllIllllIIIlIIIllIIlIIIIllIlIlIIIlllIll.w().distanceTo(position) > 2.0) {
         if (IllllllIllIIIllIllIIlIIIllIllIlIlIlIllllllllIIlllIllllIllIlIIIIlIIlIIIlIIlIlIIlIIIIlI.IllIlllIlIIlIlIllIlllIlIlIIIIIIIllllllIIIIIllIIIlIlIllllIlllIllIllllIllllIlllllIllIIl.e().d()) {
            try {
               IllIllllIlIllIIIlIlIlIllllllllIlIlIIllIIIIIllllIIlllIllIlIlIIIIIlIlllIlllIllIIlllllll.a(IllllllIllIIIllIllIIlIIIllIllIlIlIlIllllllllIIlllIllllIllIlIIIIlIIlIIIlIIlIlIIlIIIIlI.IllIlllIlIIlIlIllIlllIlIlIIIIIIIllllllIIIIIllIIIlIlIllllIlllIllIllllIllllIlllllIllIIl.e(), first.a(), null, false, 6, null);
            } catch (NullPointerException exception) {
               // Original handler 650..670 -> 673 exits only this tick.
               return;
            }
         }
         return;
      }

      IllllllIllIIIllIllIIlIIIllIllIlIlIlIllllllllIIlllIllllIllIlIIIIlIIlIIIlIIlIlIIlIIIIlI.IllIlllIlIIlIlIllIlllIlIlIIIIIIIllllllIIIIIllIIIlIlIllllIlllIllIllllIllllIlllllIllIIl.e().k();
      lIIIIlIIIIlIIllIlIlIIlIlIlIIlIIlIllIIllllIlIllIllIIllIIIIllllllIlIlIlIIllIIlIIIlIlllI.b(lIIIlllIIIllIIIllllIllIIlIIIIllIlIllIlIllIIllllIlIlIllIIIIlllIlIIllIIIIllIlIllIIlIIII.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.b().al());
      lIIIIlIIIIlIIllIlIlIIlIlIlIIlIIlIllIIllllIlIllIllIIllIIIIllllllIlIlIlIIllIIlIIIlIlllI.c(lIIIlllIIIllIIIllllIllIIlIIIIllIlIllIlIllIIllllIlIlIllIIIIlllIlIIllIIIIllIlIllIIlIIII.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.c().al());
      lIIIIlIIIIlIIllIlIlIIlIlIlIIlIIlIllIIllllIlIllIllIIllIIIIllllllIlIlIlIIllIIlIIIlIlllI.d(lIIIlllIIIllIIIllllIllIIlIIIIllIlIllIlIllIIllllIlIlIllIIIIlllIlIIllIIIIllIlIllIIlIIII.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.d().al());
      lIIIIlIIIIlIIllIlIlIIlIlIlIIlIIlIllIIllllIlIllIllIIllIIIIllllllIlIlIlIIllIIlIIIlIlllI.e(lIIIlllIIIllIIIllllIllIIlIIIIllIlIllIlIllIIllllIlIlIllIIIIlllIlIIllIIIIllIlIllIIlIIII.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.e().al());
      lIIIIlIIIIlIIllIlIlIIlIlIlIIlIIlIllIIllllIlIllIllIIllIIIIllllllIlIlIlIIllIIlIIIlIlllI.a(points, this.lIIlIIIIIIIIIIlIlllIlIlIIlllIlIllIIIIIlllIlIlIlllIIIlIlllllllllllllllllllIIIllIIIlIIl);
   }

   private final void a(IIllIlIIlIIlIllIIlllllllIlllIIlIIllllIlIlIllIlllIIllIIllIlIlllIllIIIlIlIllIlIllllllll var1) {
      this.ae().a(new lllIllIIllIIIIIIIlIIlIIIIIllllIlIIIIIllllIIlIIIIlllIIIIIIlIIIIlIlIIIIllIIllIIlllIIlll.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll(
         me.octo.client.IIIIIIIIlIIIIIlIlllIllllIllllIlIlllIIllIIlllIIIlIIIlllIlIlIlIIlllIIlllIIIIIlIIIlIIllI.llllllIIIlIlIIIllllIIIIllIIlIlIlIIIlIIlIlIIIlllIlIllIlllIIllIlIIIIIllIlIlIlIlllllllIl, () -> IlllIlIIIIIIIlIllIIllIlIIIIlllIlllIIlIIIllllllIIIlIlIIIIIlllllIlllIIlIllIIlIIllllllII.f(this), var1.d(),
         0, 0, 0L, 0, () -> IlllIlIIIIIIIlIllIIllIlIIIIlllIlllIIlIIIllllllIIIlIlIIIIIlllllIlllIIlIllIIlIIllllllII.g(this), 120, null
      ));
   }

   private final void bp() {
      int var1 = me.octo.client.llIIllIlIIIIllIIlIIIlIllIllIllIIIllllIIlIIlIlIllIIllIIlIlIIIllllllllIIIIllIIlIIlIlIll.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.d();
      if (var1 != 0) {
        return;
      }
      if (this.lIIIIlIIIIlIIllIlIlIIlIlIlIIlIIlIllIIllllIlIllIllIIllIIIIllllllIlIlIlIIllIIlIIIlIlllI.a()) {
        this.lIIIIlIIIIlIIllIlIlIIlIlIlIIlIIlIllIIllllIlIllIllIIllIIIIllllllIlIlIlIIllIIlIIIlIlllI.l();
      }
      me.octo.client.utils.player.llIIlllIIllIlllllllIllIlIIIIllllllIlIlIIllllllIllllIIIIlIIIlllllIlllIlIIlIlIllIIIlIIl.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.p();
      me.octo.client.utils.player.llIIlllIIllIlllllllIllIlIIIIllllllIlIlIIllllllIllllIIIIlIIIlllllIlllIlIIlIlIllIIIlIIl.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.a("attack", false);
      me.octo.client.IllllllIllIIIllIllIIlIIIllIllIlIlIlIllllllllIIlllIllllIllIlIIIIlIIlIIIlIIlIlIIlIIIIlI.IllIlllIlIIlIlIllIlllIlIlIIIIIIIllllllIIIIIllIIIlIlIllllIlllIllIllllIllllIlllllIllIIl.e().k();
   }

   @Override
   public void ba() {
      int var1 = me.octo.client.llIIllIlIIIIllIIlIIIlIllIllIllIIIllllIIlIIlIlIllIIllIIlIlIIIllllllllIIIIllIIlIIlIlIll.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.c();
      if (var1 != 0 && me.octo.client.utils.IIlllIllIIllIIllIlIIlIlIlIlllllllIllIllIIIIllllIlIIIIIIlIllIIlllIlIlIIIIllllIlllllIIl.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.g() == me.octo.client.IIIIIIIIlIIIIIlIlllIllllIllllIlIlllIIllIIlllIIIlIIIlllIlIlIlIIlllIIlllIIIIIlIIIlIIllI.llllllIIIlIlIIIllllIIIIllIIlIlIlIIIlIIlIlIIIlllIlIllIlllIIllIlIIIIIllIlIlIlIlllllllIl) {
         this.a(me.octo.client.IllllllIllIIIllIllIIlIIIllIllIlIlIlIllllllllIIlllIllllIllIlIIIIlIIlIIIlIIlIlIIlIIIIlI.IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll.IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll);
         return;
      }
      this.a(me.octo.client.IIIIIIIIlIIIIIlIlllIllllIllllIlIlllIIllIIlllIIIlIIIlllIlIlIlIIlllIIlllIIIIIlIIIlIIllI.llllllIIIlIlIIIllllIIIIllIIlIlIlIIIlIIlIlIIIlllIlIllIlllIIllIlIIIIIllIlIlIlIlllllllIl, 2000);
   }

   @Override
   public void M() {
      int var1 = llIIllIlIIIIllIIlIIIlIllIllIllIIIllllIIlIIlIlIllIIllIIlIlIIIllllllllIIIIllIIlIIlIlIll.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.d();
      this.aM();
      this.lIIlIIIIIIIIIIlIlllIlIlIIlllIlIllIIIIIlllIlIlIlllIIIlIlllllllllllllllllllIIIllIIIlIIl = this.bq();
      this.IIllIIllIllIIlIlIlIllIlIIlIIlIIlIIIIIlIIIIIllIllIIIIIllllIIIlIIllllIIIIllIIllIllIllll = lllllIIIIIlllIIIIIlIlllIIlIlIIlIIllIIllIlIIlIIIIlIllIlIlIIIlIIIIllllllllIlllllllIlIIl.llIlIIlIlIIllIlIIIlIIlIlIIIlIlIIIIIIIIIllllIlIllIIlIIlIllIIIIIIlIlIllIIIllIlllllIlllI.o();

      boolean var2 = this.lIIlIIIIIIIIIIlIlllIlIlIIlllIlIllIIIIIlllIlIlIlllIIIlIlllllllllllllllllllIIIllIIIlIIl != null;
      boolean var3 = var1 == 0 ? !this.IIllIIllIllIIlIlIlIllIlIIlIIlIIlIIIIIlIIIIIllIllIIIIIllllIIIlIIllllIIIIllIIllIllIllll.isEmpty() : this.IIllIIllIllIIlIlIlIllIlIIlIIlIIlIIIIIlIIIIIllIllIIIIIllllIIIlIIllllIIIIllIIllIllIllll.isEmpty();
      boolean var4 = false;
      Iterable<IlIlllIIIllllIIIIIlIIIIIIIlIllIlIIIlllIllllIlIlIIIlIlIIllIIllIlIIIlllIIIllllllIIlIlll> var5 = this.IIllIIllIllIIlIlIlIllIlIIlIIlIIlIIIIIlIIIIIllIllIIIIIllllIIIlIIllllIIIIllIIllIllIllll;
      if (var1 != 0 || !(var5 instanceof Collection<?> var6) || !var6.isEmpty()) {
         mine:
         for (IlIlllIIIllllIIIIIlIIIIIIIlIllIlIIIlllIllllIlIlIIIlIlIIllIIllIlIIIlllIIIllllllIIlIlll var7 : var5) {
            while (var7.b() == me.octo.client.IlIllIIllIIIlllIlIIlIlIIIIIIlIIlIIlllIIIlIllIllllIlIIlIIlllIIIllIllIllIIlIIIlllllIllI.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl) {
               if (var1 == 0) {
                  var4 = true;
                  break mine;
               }
            }
         }
      }

      if (var1 != 0 || !var2 || !var3 || !var4) {
         if (var1 == 0) {
            if (!var2) {
               IllIIlIllIIlIIlIIllIllllIlllIIIIlIllllIlIllllIIIllllIllIIlIllIIlllllllIIIlllIIIlIllII.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.b(5000L, this.aj(), "No shovel found in hotbar!", me.octo.client.utils.IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll.IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII);
               me.octo.client.utils.player.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.c("\u00a7cPlease put a shovel in your hotbar");
            }
            if (!var3) {
               lllllIIIIIlllIIIIIlIlllIIlIlIIlIIllIIllIlIIlIIIIlIllIlIlIIIlIIIIllllllllIlllllllIlIIl.llIlIIlIlIIllIlIIIlIIlIlIIIlIlIIIIIIIIIllllIlIllIIlIIlIllIIIIIIlIlIllIIIllIlllllIlllI.O();
            }
         }
         if (var1 == 0 ? !var4 && var3 : var2) {
            me.octo.client.utils.player.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.c("\u00a7cRoute must have MINE waypoints!");
            IllIIlIllIIlIIlIIllIllllIlllIIIIlIllllIlIllllIIIllllIllIIlIllIIlllllllIIIlllIIIlIllII.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.b(5000L, this.aj(), "No MINE waypoints in route", me.octo.client.utils.IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll.IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII);
         }
         this.N();
         return;
      }

      if (lIIIlllIIIllIIIllllIllIIlIIIIllIlIllIlIllIIllllIlIlIllIIIIlllIlIIllIIIIllIlIllIIlIIII.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.c().al()
         && me.octo.client.utils.player.IlIllIIllIIIlllIlIIlIlIIIIIIlIIlIIlllIIIlIllIllllIlIIlIIlllIIIllIllIllIIlIIIlllllIllI.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.a("Rogue Sword") == null) {
         IllIIlIllIIlIIlIIllIllllIlllIIIIlIllllIlIllllIIIllllIllIIlIllIIlllllllIIIlllIIIlIllII.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.b(5000L, this.aj(), "No Rogue Sword found in hotbar!", me.octo.client.utils.IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll.IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII);
         me.octo.client.utils.player.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.c("\u00a7cPut a Rogue Sword in your hotbar or disable the setting");
      }
      if (lIIIlllIIIllIIIllllIllIIlIIIIllIlIllIlIllIIllllIlIlIllIIIIlllIlIIllIIIIllIlIllIIlIIII.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.d().al()
         && me.octo.client.utils.player.IlIllIIllIIIlllIlIIlIlIIIIIIlIIlIIlllIIIlIllIllllIlIIlIIlllIIIllIllIllIIlIIIlllllIllI.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.b(CollectionsKt.listOf("Weird Tuba", "Weirder Tuba")) == null) {
         IllIIlIllIIlIIlIIllIllllIlllIIIIlIllllIlIllllIIIllllIllIIlIllIIlllllllIIIlllIIIlIllII.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.b(5000L, this.aj(), "No Weird/Weirder Tuba found in hotbar!", me.octo.client.utils.IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll.IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII);
         me.octo.client.utils.player.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.c("\u00a7cPut a Weird/Weirder Tuba in your hotbar or disable the setting");
      }
      if (lIIIlllIIIllIIIllllIllIIlIIIIllIlIllIlIllIIllllIlIlIllIIIIlllIlIIllIIIIllIlIllIIlIIII.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.e().al()
         && me.octo.client.utils.player.IlIllIIllIIIlllIlIIlIlIIIIIIlIIlIIlllIIIlIllIllllIlIIlIIlllIIIllIllIllIIlIIIlllllIllI.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.s() == null) {
         IllIIlIllIIlIIlIIllIllllIlllIIIIlIllllIlIllllIIIllllIllIIlIllIIlllllllIIIlllIIIlIllII.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.b(5000L, this.aj(), "No lantern found in hotbar!", me.octo.client.utils.IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll.IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII);
         me.octo.client.utils.player.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.c("\u00a7cPut a lantern in your hotbar or disable the setting");
      }

      this.a(this.IIllIIllIllIIlIlIlIllIlIIlIIlIIlIIIIIlIIIIIllIllIIIIIllllIIIlIIllllIIIIllIIllIllIllll);
      this.a(CollectionsKt.listOf(
         new llIIIlllIllIIlIlIllllIlIlIIlIIIIIIlIllllIllllIllIIIlIllllIlIlIlllIlIIIIlIIllIlIIIIllI(me.octo.client.llIIlllIIllIlllllllIllIlIIIIllllllIlIlIIllllllIllllIIIIlIIIlllllIlllIlIIlIlIllIIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl, () -> IlllIlIIIIIIIlIllIIllIlIIIIlllIlllIIlIIIllllllIIIlIlIIIIIlllllIlllIIlIllIIlIIllllllII.h(this), true),
         new llIIIlllIllIIlIlIllllIlIlIIlIIIIIIlIllllIllllIllIIIlIllllIlIlIlllIlIIIIlIIllIlIIIIllI(me.octo.client.llIIlllIIllIlllllllIllIlIIIIllllllIlIlIIllllllIllllIIIIlIIIlllllIlllIlIIlIlIllIIIlIIl.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII, IlllIlIIIIIIIlIllIIllIlIIIIlllIlllIIlIIIllllllIIIlIlIIIIIlllllIlllIIlIllIIlIIllllllII::bv, false),
         new llIIIlllIllIIlIlIllllIlIlIIlIIIIIIlIllllIllllIllIIIlIllllIlIlIlllIlIIIIlIIllIlIIIIllI(me.octo.client.llIIlllIIllIlllllllIllIlIIIIllllllIlIlIIllllllIllllIIIIlIIIlllllIlllIlIIlIlIllIIIlIIl.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl, IlllIlIIIIIIIlIllIIllIlIIIIlllIlllIIlIIIllllllIIIlIlIIIIIlllllIlllIIlIllIIlIIllllllII::bw, false)
      ));
      super.M();
      this.ba();
   }

   @Override
   public void N() {
      this.bp();
      super.N();
   }

   @Override
   public void aN() {
      this.bp();
      super.aN();
   }

   @SubscribeEvent(
      priority = EventPriority.HIGH
   )
   public final void a(@NotNull IlIIIllIllIIIIIIIIllIIIIIlIlIIIlIllIlllIlIlIlIIIllIlIIIlIIlIlIllIllIIlllIlllIllllIlIl var1) {
      kotlin.jvm.internal.Intrinsics.checkNotNullParameter(var1, "event");
      if (!this.G()) { return; }
      var a = me.octo.client.lIIllIlllllllIIlIllIIIIIIllIlIlllIIIIlIIlIllIlllIllIllIlIlllIlIIlIIIlIIIlllIIllllIIIl.lllIlIIIIIllIIIIlllIlllIIIlllIllllIIIlIIlIlIIlllIIIIIlIllIlIlIlllIlIIlllIIlIlIIlllIlI;
      var d = lIIIIlIIIIlIIllIlIlIIlIlIlIIlIIlIllIIllllIlIllIllIIllIIIIllllllIlIlIlIIllIIlIIIlIlllI;
      if (!a.a(me.octo.client.lIIIlllIIIllIIIllllIllIIlIIIIllIlIllIlIllIIllllIlIlIllIIIIlllIlIIllIIIIllIlIllIIlIIII.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.f().al())) { return; }
      if (!d.a()) { return; }
      a.a(var1.k(), d.m(), d.o());
      a.a((java.util.List) this.ac(), d.n(), me.octo.client.IlIllIIllIIIlllIlIIlIlIIIIIIlIIlIIlllIIIlIllIllllIlIIlIIlllIIIllIllIllIIlIIIlllllIllI.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl);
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
      } catch (NullPointerException var1) {
         throw (RuntimeException)a(var1);
      }

      return false;
   }

   private final me.octo.client.utils.player.IlIllIIllIIIlllIlIIlIlIIIIIIlIIlIIlllIIIlIllIllllIlIIlIIlllIIIllIllIllIIlIIIlllllIllI.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll bq() {
      int var1 = me.octo.client.llIIllIlIIIIllIIlIIIlIllIllIllIIIllllIIlIIlIlIllIIllIIlIlIIIllllllllIIIIllIIlIIlIlIll.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.d();
      if (var1 != 0) {
         return null;
      }

      net.minecraft.client.player.LocalPlayer var6 = this.ap().player;
      if (var6 == null) {
         return null;
      }

      net.minecraft.world.entity.player.Inventory var2 = var6.getInventory();
      if (var2 == null) {
         return null;
      }

      int var3 = 0;
      while (var3 < 9) {
         net.minecraft.world.item.ItemStack var4 = var2.getItem(var3);
         Intrinsics.checkNotNullExpressionValue(var4, "getItem(...)");
         if (var1 != 0) {
            return null;
         }

         if (!var4.isEmpty()) {
            String var5 = var4.getHoverName().getString();
            Intrinsics.checkNotNullExpressionValue(var5, "getString(...)");
            var5 = var5.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(var5, "toLowerCase(...)");
            if (var1 != 0) {
               return null;
            }

            if (StringsKt.contains((CharSequence)var5, (CharSequence)"shovel", false)) {
               return new me.octo.client.utils.player.IlIllIIllIIIlllIlIIlIlIIIIIIlIIlIIlllIIIlIllIllllIlIIlIIlllIIIllIllIllIIlIIIlllllIllI.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll(
                  var4,
                  var3,
                  me.octo.client.utils.player.IlIllIIllIIIlllIlIIlIlIIIIIIlIIlIIlllIIIlIllIllllIlIIlIIlllIIIllIllIllIIlIIIlllllIllI.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI);
            }
         }

         var3++;
         if (var1 != 0) {
            return null;
         }
      }

      return null;
   }

   private static final long a(IlllIlIIIIIIIlIllIIllIlIIIIlllIlllIIlIIIllllllIIIlIlIIIIIlllllIlllIIlIllIIlIIllllllII var0) {
      return var0.aJ().b() + 15000L;
   }

   private static final Object b(IlllIlIIIIIIIlIllIIllIlIIIIlllIlllIIlIIIllllllIIIlIlIIIIIlllllIlllIIlIllIIlIIllllllII var0) {
      return TuplesKt.to(
         var0.aJ().a(),
         IIlllIllIIllIIllIlIIlIlIlIlllllllIllIllIIIIllllIlIIIIIIlIllIIlllIlIlIIIIllllIlllllIIl.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI
            .g()
      );
   }

   private static final boolean br() {
      int var0 = me.octo.client.llIIllIlIIIIllIIlIIIlIllIllIllIIIllllIIlIIlIlIllIIllIIlIlIIIllllllllIIIIllIIlIIlIlIll.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.d();

      try {
         boolean var10000 = lIIIIlIIIIlIIllIlIlIIlIlIlIIlIIlIllIIllllIlIllIllIIllIIIIllllllIlIlIlIIllIIlIIIlIlllI.a();
         if (var0 != 0) {
            return var10000;
         }

         if (!var10000) {
            return true;
         }
      } catch (NullPointerException var1) {
         throw (RuntimeException)a(var1);
      }

      return false;
   }

   private static final Object c(IlllIlIIIIIIIlIllIIllIlIIIIlllIlllIIlIIIllllllIIIlIlIIIIIlllllIlllIIlIllIIlIIllllllII var0) {
      return new IlllIlIIIIIIIlIllIIllIlIIIIlllIlllIIlIIIllllllIIIlIlIIIIIlllllIlllIIlIllIIlIIllllllII.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll(
         IllIIlIIIIlIIIlIlIlllllIIIIlllllIlIllIllIIllIIlllIllllIIIlIIIllIIlIIIIllIlIlIIIlllIll.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI
            .K(),
         IllllllIllIIIllIllIIlIIIllIllIlIlIlIllllllllIIlllIllllIllIlIIIIlIIlIIIlIIlIlIIlIIIIlI.a(var0, 0.0, 1, null)
      );
   }

   private static final boolean bs() {
      return lIIIIlIIIIlIIllIlIlIIlIlIlIIlIIlIllIIllllIlIllIllIIllIIIIllllllIlIlIlIIllIIlIIIlIlllI.a();
   }

   private static final Object d(IlllIlIIIIIIIlIllIIllIlIIIIlllIlllIIlIIIllllllIIIlIlIIIIIlllllIlllIIlIllIIlIIllllllII var0) {
      return new IlllIlIIIIIIIlIllIIllIlIIIIlllIlllIIlIIIllllllIIIlIlIIIIIlllllIlllIIlIllIIlIIllllllII.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI(
         lIIIIlIIIIlIIllIlIlIIlIlIlIIlIIlIllIIllllIlIllIllIIllIIIIllllllIlIlIlIIllIIlIIIlIlllI.o(),
         lIIIIlIIIIlIIllIlIlIIlIlIlIIlIIlIllIIllllIlIllIllIIllIIIIllllllIlIlIlIIllIIlIIIlIlllI.n(),
         IllllllIllIIIllIllIIlIIIllIllIlIlIlIllllllllIIlllIllllIllIlIIIIlIIlIIIlIIlIlIIlIIIIlI.a(var0, 0.0, 1, null)
      );
   }

   private static final boolean bt() {
      return lIIIIlIIIIlIIllIlIlIIlIlIlIIlIIlIllIIllllIlIllIllIIllIIIIllllllIlIlIlIIllIIlIIIlIlllI.a();
   }

   private static final Object bu() {
      return IllllIIIIIlllIIllIIIIIllIlIllllIIIIllIlIlIIllIIIlllllIIIIIIIIlIIlIlIIIIIlIllIIIlIlIlI.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI
         .v();
   }

   private static final Unit e(IlllIlIIIIIIIlIllIIllIlIIIIlllIlllIIlIIIllllllIIIlIlIIIIIlllllIlllIIlIllIIlIIllllllII param0) {
        block4: {
            try {
                try {
                    if (!param0.G() || IIlllIllIIllIIllIlIIlIlIlIlllllllIllIllIIIIllllIlIIIIIIlIllIIlllIlIlIIIIllllIlllllIIl.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.g() != me.octo.client.IIIIIIIIlIIIIIlIlllIllllIllllIlIlllIIllIIlllIIIlIIIlllIlIlIlIIlllIIlllIIIIIlIIIlIIllI.llllllIIIlIlIIIllllIIIIllIIlIlIlIIIlIIlIlIIIlllIlIllIlllIIllIlIIIIIllIlIlIlIlllllllIl) break block4;
                }
                catch (NullPointerException nullPointerException) {
                    throw IlllIlIIIIIIIlIllIIllIlIIIIlllIlllIIlIIIllllllIIIlIlIIIIIlllllIlllIIlIllIIlIIllllllII.a(nullPointerException);
                }
                param0.ba();
            }
            catch (NullPointerException nullPointerException) {
                throw IlllIlIIIIIIIlIllIIllIlIIIIlllIlllIIlIIIllllllIIIlIlIIIIIlllllIlllIIlIllIIlIIllllllII.a(nullPointerException);
            }
        }
        return Unit.INSTANCE;
   }

   private static final Unit f(IlllIlIIIIIIIlIllIIllIlIIIIlllIlllIIlIIIllllllIIIlIlIIIIIlllllIlllIIlIllIIlIIllllllII var0) {
      var0.ba();
      return Unit.INSTANCE;
   }

   private static final Unit g(IlllIlIIIIIIIlIllIIllIlIIIIlllIlllIIlIIIllllllIIIlIlIIIIIlllllIlllIIlIllIIlIIllllllII var0) {
      var0.bp();
      return Unit.INSTANCE;
   }

   private static final boolean h(IlllIlIIIIIIIlIllIIllIlIIIIlllIlllIIlIIIllllllIIIlIlIIIIIlllllIlllIIlIllIIlIIllllllII param0) {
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
                        catch (NullPointerException nullPointerException) {
                            throw IlllIlIIIIIIIlIllIIllIlIIIIlllIlllIIlIIIllllllIIIlIlIIIIIlllllIlllIIlIllIIlIIllllllII.a(nullPointerException);
                        }
                        bl = lllIIIIIIlllllIIIllIIllIIllIlIIIlIllIlllIIlIllIIlIlIlllIIIIIIIlIlIlIIlIlIlIllllIIIIIl.IlIIlllIllIIlIlllIlIIlIIlIIIlllIIIllIlIllllllIlllIIIIIIlIlIIIIllIIlllIIlIlIIIIlllllII.b();
                    }
                    catch (NullPointerException nullPointerException) {
                        throw IlllIlIIIIIIIlIllIIllIlIIIIlllIlllIIlIIIllllllIIIlIlIIIIIlllllIlllIIlIllIIlIIllllllII.a(nullPointerException);
                    }
                }
                try {
                    if (n != 0) break block8;
                    if (!bl) break block7;
                }
                catch (NullPointerException nullPointerException) {
                    throw IlllIlIIIIIIIlIllIIllIlIIIIlllIlllIIlIIIllllllIIIlIlIIIIIlllllIlllIIlIllIIlIIllllllII.a(nullPointerException);
                }
                bl = true;
                break block8;
            }
            bl = false;
        }
        return bl;
   }

   private static final boolean bv() {
      return IlllIIIIlIIlIlIlIIlIIlllIlIIIllllIlIlllIIlIIllIIllIlIIlIllIlllIIIlIIIIlllIIlllIIllIlI.IlIIlllIllIIlIlllIlIIlIIlIIIlllIIIllIlIllllllIlllIIIIIIlIlIIIIllIIlllIIlIlIIIIlllllII
         .e();
   }

   private static final boolean bw() {
      return IlllIIIIlIlllIlllllIlIlIIllIlllIlIIllllllIlllllIllIllllIllIIIllIIlIlIlllIIlIllIIlIlll.IlIIlllIllIIlIlllIlIIlIIlIIIlllIIIllIlIllllllIlllIIIIIIlIlIIIIllIIlllIIlIlIIIIlllllII
         .a();
   }

   @NotNull
   public static final IlllIlIIIIIIIlIllIIllIlIIIIlllIlllIIlIIIllllllIIIlIlIIIIIlllllIlllIIlIllIIlIIllllllII bx() {
      return IIIllIIlIIlllllIlIlIIIIllIIIIlIlIlllIlIlIlIlIIlIIIlIIllIllIIIIIllllllIlIlIIIIIIIlllll.a();
   }

   @NotNull
   public static final IlllIlIIIIIIIlIllIIllIlIIIIlllIlllIIlIIIllllllIIIlIlIIIIIlllllIlllIIlIllIIlIIllllllII by() {
      return IIIlIIllIIlIlIlIlllIIIIlIlIIIIlIllllllIIlllIllIlllIlIllIIllllIIIllllIIlIlIllIIIIllIll;
   }

   @NotNull
   public static final llllIlllIlllIlIIIIlllIlIlllllIllllllIllIIIIlIllllllIIIlIIIlIllIIIllllllIlllIlIlIlIllI bz() {
      return lIIIIlIIIIlIIllIlIlIIlIlIlIIlIIlIllIIllllIlIllIllIIllIIIIllllllIlIlIlIIllIIlIIIlIlllI;
   }

   public static final void a(IlllIlIIIIIIIlIllIIllIlIIIIlllIlllIIlIIIllllllIIIlIlIIIIIlllllIlllIIlIllIIlIIllllllII var0, me.octo.client.IIllIlIIlIIlIllIIlllllllIlllIIlIIllllIlIlIllIlllIIllIIllIlIlllIllIIIlIlIllIlIllllllll var1) {
      var0.a(var1);
   }


   // $VF: Irreducible bytecode was duplicated to produce valid code
   static {
      char[] var20 = null; // PX-FIX
   pxClinit: {
      String[] var5 = new String[28];
      int var3 = 0;
      String var2 = "Ô\u009e%µ¬'\u0083¼ý(+\u008d0At\u0092\u0015[¥\u0011P÷\u001e\u0006ÐÑh!Þ\u0012Âªx½\u009eór7u\u0004\u008d=j±}&f·IM\u008b+¼È´\u000f\u001f\bËYï\u0005Éû\u008d!A@i06ô¥{\u0000õ\u001fç¿\nÉ}\u0018\u0005Ï\u0093\u00945'Ñ\u0089s\u0005\u0099°8Âf\u009a\u000f=\u000fs+ ll[Ï)4v<\u001e\u0087Fú){v&>\u0096w\tQxËÿôD#\u0006ç&Ý×oÂ\u001f\u00adÏ\n¡GU0ÚøÙÄ mÍ/2¶\u0011w\u0083Bo\u0007\u0091£4{Ijp99Ð?\u0001\u0015CGÜr\u0081\u001dÇ\u0019\b÷\u0005¨îvvÌ`Mmkn\u0003#´®ØÜsM,ëH.³\u0015v'Ä\u0005¼óÞ\u008e\u0089aê\u0093\u0004\u0093pÿµB\u0006õ£Ôï07<\u0098«\u0081Ü\u00adlôVèû\u0016³\u0096=\u009bîô\u0010WMR\u0084 \u0082ßòGõ7\u0004Rgºî÷\u0014Ié\u0082ó¤U4æìû&\u008b1úfMa>%£s\u0087È¬\fµÕz\u0089\"vñ¹S~^8!\u0092²qFKò¯\u0093ºÈ\u000e\u001f\u0096:ò\u0094¯Àëz»ìe\u0095\u0007|\u0019ë>\u0098\u0098Ði\u000b\u001eW\u008cK_ë\u0092x\u001d?ÿ&Q\\\u0095Ö¾\u0010C¼~0è\u009f¸üÐ\u0000ëàa¾¹G\u0019»tÖ/vú\u0081#sba\u0083))Q5y\u001a4±åÓ\bà%A£\\¬,¬\u009cGQÁî\\`~ï\u0013ûm°¨O`2\u0017ú\u0095\u008c,¬rù\u001bÑ@s\u008f£\u0006+\u0086FFDc\u0011|ZÀêÖæ¸È?ÌLWQ\u00803*\u001e\u0010Xª¥0Kÿ\u00adëí=\u001dßZ×\u0010=\f\u001fy\u0004'CÿÐ\u0080ñ\u000bsî\u000eÑLÝ\u009bx&³\bP\u0092'\u001c?n\n4]J\u0098$\u0011\u0017í[\u001f\r··¹Wù}D\f\u0081\u0088å½\u0087$ë³f\u009d¾-B\u0013pÃ×?\u001fSyQ{Ð1ãÝ\u000b63*ñ\u00102l¸ÁÔdd8N\u000bTòí!\u001eÁvõ\u009dMÝ\tCw'O*o/yÅ\u0013ÕÈõ¸p\u008cl¡©ëT¨Â+\u009d\u0090EÕ_\u001aÃ\u0013Ç%Ø\u0010\u0011;½:ß7ÜÞéîõ\u008f\u0087¥»û9.Y6\u000f\u0094¯\u001dÎ\u0081ÍLÈ.\u0085\fB3\bE";
      int var4 = "Ô\u009e%µ¬'\u0083¼ý(+\u008d0At\u0092\u0015[¥\u0011P÷\u001e\u0006ÐÑh!Þ\u0012Âªx½\u009eór7u\u0004\u008d=j±}&f·IM\u008b+¼È´\u000f\u001f\bËYï\u0005Éû\u008d!A@i06ô¥{\u0000õ\u001fç¿\nÉ}\u0018\u0005Ï\u0093\u00945'Ñ\u0089s\u0005\u0099°8Âf\u009a\u000f=\u000fs+ ll[Ï)4v<\u001e\u0087Fú){v&>\u0096w\tQxËÿôD#\u0006ç&Ý×oÂ\u001f\u00adÏ\n¡GU0ÚøÙÄ mÍ/2¶\u0011w\u0083Bo\u0007\u0091£4{Ijp99Ð?\u0001\u0015CGÜr\u0081\u001dÇ\u0019\b÷\u0005¨îvvÌ`Mmkn\u0003#´®ØÜsM,ëH.³\u0015v'Ä\u0005¼óÞ\u008e\u0089aê\u0093\u0004\u0093pÿµB\u0006õ£Ôï07<\u0098«\u0081Ü\u00adlôVèû\u0016³\u0096=\u009bîô\u0010WMR\u0084 \u0082ßòGõ7\u0004Rgºî÷\u0014Ié\u0082ó¤U4æìû&\u008b1úfMa>%£s\u0087È¬\fµÕz\u0089\"vñ¹S~^8!\u0092²qFKò¯\u0093ºÈ\u000e\u001f\u0096:ò\u0094¯Àëz»ìe\u0095\u0007|\u0019ë>\u0098\u0098Ði\u000b\u001eW\u008cK_ë\u0092x\u001d?ÿ&Q\\\u0095Ö¾\u0010C¼~0è\u009f¸üÐ\u0000ëàa¾¹G\u0019»tÖ/vú\u0081#sba\u0083))Q5y\u001a4±åÓ\bà%A£\\¬,¬\u009cGQÁî\\`~ï\u0013ûm°¨O`2\u0017ú\u0095\u008c,¬rù\u001bÑ@s\u008f£\u0006+\u0086FFDc\u0011|ZÀêÖæ¸È?ÌLWQ\u00803*\u001e\u0010Xª¥0Kÿ\u00adëí=\u001dßZ×\u0010=\f\u001fy\u0004'CÿÐ\u0080ñ\u000bsî\u000eÑLÝ\u009bx&³\bP\u0092'\u001c?n\n4]J\u0098$\u0011\u0017í[\u001f\r··¹Wù}D\f\u0081\u0088å½\u0087$ë³f\u009d¾-B\u0013pÃ×?\u001fSyQ{Ð1ãÝ\u000b63*ñ\u00102l¸ÁÔdd8N\u000bTòí!\u001eÁvõ\u009dMÝ\tCw'O*o/yÅ\u0013ÕÈõ¸p\u008cl¡©ëT¨Â+\u009d\u0090EÕ_\u001aÃ\u0013Ç%Ø\u0010\u0011;½:ß7ÜÞéîõ\u008f\u0087¥»û9.Y6\u000f\u0094¯\u001dÎ\u0081ÍLÈ.\u0085\fB3\bE"
         .length();
      char var1 = 27;
      int var8 = -1;

      label52:
      while (true) {
         byte var10000 = 93;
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
                     case 0 -> 4;
                     case 1 -> 17;
                     case 2 -> 110;
                     case 3 -> 92;
                     case 4 -> 118;
                     case 5 -> 99;
                     default -> 23;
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
                     j = var5;
                     k = new String[28];
                     IIIllIIlIIlllllIlIlIIIIllIIIIlIlIlllIlIlIlIlIIlIIIlIIllIllIIIIIllllllIlIlIIIIIIIlllll = new IlllIlIIIIIIIlIllIIllIlIIIIlllIlllIIlIIIllllllIIIlIlIIIIIlllllIlllIIlIllIIlIIllllllII.IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll(
                        (kotlin.jvm.internal.DefaultConstructorMarker) null
                     );
                     IIIlIIllIIlIlIlIlllIIIIlIlIIIIlIllllllIIlllIllIlllIlIllIIllllIIIllllIIlIlIllIIIIllIll = new IlllIlIIIIIIIlIllIIllIlIIIIlllIlllIIlIIIllllllIIIlIlIIIIIlllllIlllIIlIllIIlIIllllllII();
                     lIIIIlIIIIlIIllIlIlIIlIlIlIIlIIlIllIIllllIlIllIllIIllIIIIllllllIlIlIlIIllIIlIIIlIlllI = new llllIlllIlllIlIIIIlllIlIlllllIllllllIllIIIIlIllllllIIIlIIIlIllIIIllllllIlllIlIlIlIllI();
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

                  var2 = "nLZØb_Xºò\u008eyÿÆ\u0014Ñ,\u008bop\u0010B¥\u0085\u001fLê#\u00120oÆ/!\u008f8ù\u0090\u00052v|Aµô&+(\u0019øÑÃ%\u009e\u0013\u009e°/m\f>\t\u001b";
                  var4 = "nLZØb_Xºò\u008eyÿÆ\u0014Ñ,\u008bop\u0010B¥\u0085\u001fLê#\u00120oÆ/!\u008f8ù\u0090\u00052v|Aµô&+(\u0019øÑÃ%\u009e\u0013\u009e°/m\f>\t\u001b"
                     .length();
                  var1 = 26;
                  var8 = -1;
            }

            var10000 = 84;
            var10001 = var2.substring(++var8, var8 + var1);
            var10002 = 0;
         }
      }
   }
}

   private static NullPointerException a(NullPointerException var0) {
      return var0;
   }

   private static String e(int var0, int var1) {
      int var2 = (var0 ^ -25465) & 65535;
      if (k[var2] == null) {
         char[] var3 = j[var2].toCharArray();

         short var4 = switch (var3[0] & 0xFF) {
            case 0 -> 95;
            case 1 -> 213;
            case 2 -> 234;
            case 3 -> 204;
            case 4 -> 238;
            case 5 -> 101;
            case 6 -> 232;
            case 7 -> 158;
            case 8 -> 236;
            case 9 -> 15;
            case 10 -> 215;
            case 11 -> 81;
            case 12 -> 26;
            case 13 -> 76;
            case 14 -> 174;
            case 15 -> 208;
            case 16 -> 107;
            case 17 -> 77;
            case 18 -> 198;
            case 19 -> 167;
            case 20 -> 40;
            case 21 -> 137;
            case 22 -> 138;
            case 23 -> 111;
            case 24 -> 193;
            case 25 -> 209;
            case 26 -> 183;
            case 27 -> 2;
            case 28 -> 164;
            case 29 -> 85;
            case 30 -> 39;
            case 31 -> 162;
            case 32 -> 119;
            case 33 -> 216;
            case 34 -> 51;
            case 35 -> 248;
            case 36 -> 191;
            case 37 -> 97;
            case 38 -> 63;
            case 39 -> 202;
            case 40 -> 145;
            case 41 -> 9;
            case 42 -> 243;
            case 43 -> 24;
            case 44 -> 222;
            case 45 -> 221;
            case 46 -> 249;
            case 47 -> 184;
            case 48 -> 62;
            case 49 -> 106;
            case 50 -> 182;
            case 51 -> 197;
            case 52 -> 135;
            case 53 -> 205;
            case 54 -> 43;
            case 55 -> 120;
            case 56 -> 206;
            case 57 -> 11;
            case 58 -> 38;
            case 59 -> 78;
            case 60 -> 233;
            case 61 -> 20;
            case 62 -> 168;
            case 63 -> 179;
            case 64 -> 35;
            case 65 -> 70;
            case 66 -> 141;
            case 67 -> 124;
            case 68 -> 37;
            case 69 -> 94;
            case 70 -> 156;
            case 71 -> 118;
            case 72 -> 32;
            case 73 -> 0;
            case 74 -> 83;
            case 75 -> 42;
            case 76 -> 104;
            case 77 -> 117;
            case 78 -> 159;
            case 79 -> 56;
            case 80 -> 3;
            case 81 -> 244;
            case 82 -> 96;
            case 83 -> 199;
            case 84 -> 192;
            case 85 -> 1;
            case 86 -> 251;
            case 87 -> 177;
            case 88 -> 126;
            case 89 -> 45;
            case 90 -> 108;
            case 91 -> 123;
            case 92 -> 114;
            case 93 -> 6;
            case 94 -> 211;
            case 95 -> 178;
            case 96 -> 220;
            case 97 -> 73;
            case 98 -> 122;
            case 99 -> 187;
            case 100 -> 130;
            case 101 -> 131;
            case 102 -> 116;
            case 103 -> 161;
            case 104 -> 175;
            case 105 -> 157;
            case 106 -> 169;
            case 107 -> 241;
            case 108 -> 66;
            case 109 -> 4;
            case 110 -> 155;
            case 111 -> 129;
            case 112 -> 25;
            case 113 -> 127;
            case 114 -> 98;
            case 115 -> 110;
            case 116 -> 195;
            case 117 -> 44;
            case 118 -> 250;
            case 119 -> 153;
            case 120 -> 69;
            case 121 -> 100;
            case 122 -> 115;
            case 123 -> 242;
            case 124 -> 58;
            case 125 -> 142;
            case 126 -> 163;
            case 127 -> 121;
            case 128 -> 92;
            case 129 -> 48;
            case 130 -> 240;
            case 131 -> 90;
            case 132 -> 53;
            case 133 -> 33;
            case 134 -> 219;
            case 135 -> 21;
            case 136 -> 8;
            case 137 -> 254;
            case 138 -> 102;
            case 139 -> 59;
            case 140 -> 128;
            case 141 -> 34;
            case 142 -> 55;
            case 143 -> 227;
            case 144 -> 218;
            case 145 -> 10;
            case 146 -> 225;
            case 147 -> 68;
            case 148 -> 188;
            case 149 -> 143;
            case 150 -> 149;
            case 151 -> 67;
            case 152 -> 231;
            case 153 -> 17;
            case 154 -> 46;
            case 155 -> 105;
            case 156 -> 194;
            case 157 -> 166;
            case 158 -> 54;
            case 159 -> 36;
            case 160 -> 140;
            case 161 -> 57;
            case 162 -> 80;
            case 163 -> 203;
            case 164 -> 82;
            case 165 -> 165;
            case 166 -> 28;
            case 167 -> 217;
            case 168 -> 86;
            case 169 -> 185;
            case 170 -> 61;
            case 171 -> 12;
            case 172 -> 14;
            case 173 -> 150;
            case 174 -> 151;
            case 175 -> 50;
            case 176 -> 64;
            case 177 -> 103;
            case 178 -> 65;
            case 179 -> 214;
            case 180 -> 133;
            case 181 -> 72;
            case 182 -> 226;
            case 183 -> 30;
            case 184 -> 49;
            case 185 -> 18;
            case 186 -> 201;
            case 187 -> 93;
            case 188 -> 160;
            case 189 -> 75;
            case 190 -> 239;
            case 191 -> 139;
            case 192 -> 186;
            case 193 -> 148;
            case 194 -> 172;
            case 195 -> 84;
            case 196 -> 170;
            case 197 -> 99;
            case 198 -> 74;
            case 199 -> 136;
            case 200 -> 134;
            case 201 -> 5;
            case 202 -> 228;
            case 203 -> 252;
            case 204 -> 132;
            case 205 -> 16;
            case 206 -> 207;
            case 207 -> 13;
            case 208 -> 173;
            case 209 -> 29;
            case 210 -> 180;
            case 211 -> 88;
            case 212 -> 246;
            case 213 -> 146;
            case 214 -> 224;
            case 215 -> 109;
            case 216 -> 237;
            case 217 -> 47;
            case 218 -> 91;
            case 219 -> 19;
            case 220 -> 125;
            case 221 -> 60;
            case 222 -> 176;
            case 223 -> 31;
            case 224 -> 212;
            case 225 -> 223;
            case 226 -> 190;
            case 227 -> 171;
            case 228 -> 245;
            case 229 -> 147;
            case 230 -> 41;
            case 231 -> 230;
            case 232 -> 52;
            case 233 -> 23;
            case 234 -> 27;
            case 235 -> 71;
            case 236 -> 235;
            case 237 -> 154;
            case 238 -> 144;
            case 239 -> 200;
            case 240 -> 22;
            case 241 -> 255;
            case 242 -> 229;
            case 243 -> 210;
            case 244 -> 152;
            case 245 -> 79;
            case 246 -> 87;
            case 247 -> 112;
            case 248 -> 181;
            case 249 -> 89;
            case 250 -> 7;
            case 251 -> 247;
            case 252 -> 253;
            case 253 -> 196;
            case 254 -> 189;
            default -> 113;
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

         k[var2] = new String(var3).intern();
      }

      return k[var2];
   }

   public static final class IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll {
      private IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll() {
      }

      @NotNull
      public final IlllIlIIIIIIIlIllIIllIlIIIIlllIlllIIlIIIllllllIIIlIlIIIIIlllllIlllIIlIllIIlIIllllllII a() {
         return IlllIlIIIIIIIlIllIIllIlIIIIlllIlllIIlIIIllllllIIIlIlIIIIIlllllIlllIIlIllIIlIIllllllII.by();
      }

      @NotNull
      public final llllIlllIlllIlIIIIlllIlIlllllIllllllIllIIIIlIllllllIIIlIIIlIllIIIllllllIlllIlIlIlIllI c() {
         return IlllIlIIIIIIIlIllIIllIlIIIIlllIlllIIlIIIllllllIIIlIlIIIIIlllllIlllIIlIllIIlIIllllllII.bz();
      }
   
   public IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll(kotlin.jvm.internal.DefaultConstructorMarker p0) {
      this();
   }
   public static void b() {
   }
}

   private static final class IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI {
      private final int IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl;
      private final int lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII;
      @NotNull
      private final Triple<Integer, Integer, Integer> IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl;
      private static String[] a;
      private static String[] b;

      public IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI(
         int var1, int var2, @NotNull Triple<Integer, Integer, Integer> var3
      ) {
         short var10001 = 27896;
         short var10002 = -31325;
         Intrinsics.checkNotNullParameter(var3, "playerPos");
         super();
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

      @NotNull
      public final Triple<Integer, Integer, Integer> c() {
         return this.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl;
      }

      public final int d() {
         return this.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl;
      }

      public final int e() {
         return this.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII;
      }

      @NotNull
      public final Triple<Integer, Integer, Integer> f() {
         return this.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl;
      }

      @NotNull
      public final IlllIlIIIIIIIlIllIIllIlIIIIlllIlllIIlIIIllllllIIIlIlIIIIIlllllIlllIIlIllIIlIIllllllII.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI a(
         int var1, int var2, @NotNull Triple<Integer, Integer, Integer> var3
      ) {
         short var10001 = 27903;
         short var10002 = -875;
         Intrinsics.checkNotNullParameter(var3, "playerPos");
         return new IlllIlIIIIIIIlIllIIllIlIIIIlllIlllIIlIIIllllllIIIlIlIIIIIlllllIlllIIlIllIIlIIllllllII.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI(
            var1, var2, var3
         );
      }

      @NotNull
      @Override
      public String toString() {
         short var10000 = 27900;
         Triple var1 = this.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl;
         int var2 = this.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII;
         int var3 = this.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl;
         short var10001 = 3323;
         short var10002 = 27901;
         short var10003 = 26958;
         short var10004 = 27902;
         short var10005 = -27231;
         return "BotProgress(pathIndex=" + var3 + ", waypointIndex=" + var2 + ", playerPos=" + var1 + ")";
      }

      @Override
      public int hashCode() {
         int var1 = Integer.hashCode(this.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl);
         var1 = var1 * 31 + Integer.hashCode(this.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII);
         return var1 * 31 + this.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl.hashCode();
      }

      @Override
      public boolean equals(@Nullable Object var1) {
         int guard = me.octo.client.llIIllIlIIIIllIIlIIIlIllIllIllIIIllllIIlIIlIlIllIIllIIlIlIIIllllllllIIIIllIIlIIlIlIll.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.c();
         IlllIlIIIIIIIlIllIIllIlIIIIlllIlllIIlIIIllllllIIIlIlIIIIIlllllIlllIIlIllIIlIIllllllII.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI other = this;
         if (guard != 0) {
            if (this == var1) {
               return true;
            }
            if (!(var1 instanceof IlllIlIIIIIIIlIllIIllIlIIIIlllIlllIIlIIIllllllIIIlIlIIIIIlllllIlllIIlIllIIlIIllllllII.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI value)) {
               return false;
            }
            other = value;
            if (this.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl != other.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl || this.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII != other.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII) {
               return false;
            }
         }
         return Intrinsics.areEqual(this.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl, other.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl);
      }

      // $VF: Irreducible bytecode was duplicated to produce valid code
      static {
      char[] var20 = null; // PX-FIX
   pxClinit: {
         String[] var5 = new String[5];
         int var3 = 0;
         String var2 = "èÝ2Ñ)ÔX©æ+Þ·m\u009cdµn\u0005.½s\u0080\u0010\u001f3l\u009b\u008a\u0095Nf&\u00ad\u0096Æ\r8òð\fËÄñhÆNÖ.@Ç\u0099 ";
         int var4 = "èÝ2Ñ)ÔX©æ+Þ·m\u009cdµn\u0005.½s\u0080\u0010\u001f3l\u009b\u008a\u0095Nf&\u00ad\u0096Æ\r8òð\fËÄñhÆNÖ.@Ç\u0099 ".length();
         char var1 = 22;
         int var8 = -1;

         label52:
         while (true) {
            byte var10000 = 19;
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
                        case 0 -> 122;
                        case 1 -> 117;
                        case 2 -> 111;
                        case 3 -> 103;
                        case 4 -> 123;
                        case 5 -> 70;
                        default -> 56;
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
                        b = new String[5];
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

                     var2 = "\u001dç\u0096§fp\båP\t_¢Þ\u000foe)Gt";
                     var4 = "\u001dç\u0096§fp\båP\t_¢Þ\u000foe)Gt".length();
                     var1 = '\t';
                     var8 = -1;
               }

               var10000 = 66;
               var10001 = var2.substring(++var8, var8 + var1);
               var10002 = 0;
            }
         }
      }
}

      private static String a(int var0, int var1) {
         int var2 = (var0 ^ 27900) & 65535;
         if (b[var2] == null) {
            char[] var3 = a[var2].toCharArray();

            short var4 = switch (var3[0] & 0xFF) {
               case 0 -> 7;
               case 1 -> 81;
               case 2 -> 52;
               case 3 -> 68;
               case 4 -> 216;
               case 5 -> 46;
               case 6 -> 247;
               case 7 -> 100;
               case 8 -> 250;
               case 9 -> 11;
               case 10 -> 252;
               case 11 -> 54;
               case 12 -> 196;
               case 13 -> 165;
               case 14 -> 110;
               case 15 -> 221;
               case 16 -> 146;
               case 17 -> 156;
               case 18 -> 232;
               case 19 -> 45;
               case 20 -> 24;
               case 21 -> 173;
               case 22 -> 157;
               case 23 -> 101;
               case 24 -> 61;
               case 25 -> 151;
               case 26 -> 204;
               case 27 -> 94;
               case 28 -> 210;
               case 29 -> 3;
               case 30 -> 236;
               case 31 -> 97;
               case 32 -> 113;
               case 33 -> 51;
               case 34 -> 183;
               case 35 -> 233;
               case 36 -> 83;
               case 37 -> 64;
               case 38 -> 195;
               case 39 -> 154;
               case 40 -> 111;
               case 41 -> 182;
               case 42 -> 162;
               case 43 -> 121;
               case 44 -> 149;
               case 45 -> 76;
               case 46 -> 159;
               case 47 -> 189;
               case 48 -> 220;
               case 49 -> 132;
               case 50 -> 84;
               case 51 -> 161;
               case 52 -> 166;
               case 53 -> 37;
               case 54 -> 9;
               case 55 -> 69;
               case 56 -> 8;
               case 57 -> 237;
               case 58 -> 170;
               case 59 -> 130;
               case 60 -> 92;
               case 61 -> 172;
               case 62 -> 16;
               case 63 -> 4;
               case 64 -> 98;
               case 65 -> 199;
               case 66 -> 224;
               case 67 -> 118;
               case 68 -> 215;
               case 69 -> 70;
               case 70 -> 77;
               case 71 -> 239;
               case 72 -> 222;
               case 73 -> 93;
               case 74 -> 48;
               case 75 -> 198;
               case 76 -> 25;
               case 77 -> 60;
               case 78 -> 241;
               case 79 -> 95;
               case 80 -> 212;
               case 81 -> 105;
               case 82 -> 197;
               case 83 -> 66;
               case 84 -> 115;
               case 85 -> 136;
               case 86 -> 134;
               case 87 -> 90;
               case 88 -> 103;
               case 89 -> 41;
               case 90 -> 12;
               case 91 -> 240;
               case 92 -> 135;
               case 93 -> 5;
               case 94 -> 138;
               case 95 -> 89;
               case 96 -> 62;
               case 97 -> 53;
               case 98 -> 133;
               case 99 -> 208;
               case 100 -> 58;
               case 101 -> 50;
               case 102 -> 39;
               case 103 -> 140;
               case 104 -> 153;
               case 105 -> 214;
               case 106 -> 74;
               case 107 -> 176;
               case 108 -> 174;
               case 109 -> 143;
               case 110 -> 35;
               case 111 -> 47;
               case 112 -> 168;
               case 113 -> 88;
               case 114 -> 201;
               case 115 -> 192;
               case 116 -> 249;
               case 117 -> 73;
               case 118 -> 244;
               case 119 -> 229;
               case 120 -> 155;
               case 121 -> 125;
               case 122 -> 213;
               case 123 -> 137;
               case 124 -> 128;
               case 125 -> 223;
               case 126 -> 59;
               case 127 -> 230;
               case 128 -> 109;
               case 129 -> 56;
               case 130 -> 142;
               case 131 -> 194;
               case 132 -> 144;
               case 133 -> 209;
               case 134 -> 80;
               case 135 -> 106;
               case 136 -> 254;
               case 137 -> 108;
               case 138 -> 15;
               case 139 -> 96;
               case 140 -> 82;
               case 141 -> 114;
               case 142 -> 122;
               case 143 -> 13;
               case 144 -> 126;
               case 145 -> 152;
               case 146 -> 124;
               case 147 -> 175;
               case 148 -> 248;
               case 149 -> 63;
               case 150 -> 36;
               case 151 -> 191;
               case 152 -> 44;
               case 153 -> 20;
               case 154 -> 79;
               case 155 -> 190;
               case 156 -> 245;
               case 157 -> 225;
               case 158 -> 27;
               case 159 -> 145;
               case 160 -> 30;
               case 161 -> 187;
               case 162 -> 19;
               case 163 -> 17;
               case 164 -> 180;
               case 165 -> 40;
               case 166 -> 158;
               case 167 -> 117;
               case 168 -> 85;
               case 169 -> 203;
               case 170 -> 255;
               case 171 -> 102;
               case 172 -> 123;
               case 173 -> 112;
               case 174 -> 55;
               case 175 -> 78;
               case 176 -> 29;
               case 177 -> 200;
               case 178 -> 104;
               case 179 -> 188;
               case 180 -> 242;
               case 181 -> 246;
               case 182 -> 65;
               case 183 -> 177;
               case 184 -> 193;
               case 185 -> 235;
               case 186 -> 218;
               case 187 -> 120;
               case 188 -> 179;
               case 189 -> 243;
               case 190 -> 186;
               case 191 -> 26;
               case 192 -> 42;
               case 193 -> 67;
               case 194 -> 49;
               case 195 -> 33;
               case 196 -> 99;
               case 197 -> 148;
               case 198 -> 226;
               case 199 -> 167;
               case 200 -> 147;
               case 201 -> 181;
               case 202 -> 38;
               case 203 -> 227;
               case 204 -> 10;
               case 205 -> 1;
               case 206 -> 31;
               case 207 -> 131;
               case 208 -> 43;
               case 209 -> 211;
               case 210 -> 238;
               case 211 -> 141;
               case 212 -> 150;
               case 213 -> 169;
               case 214 -> 139;
               case 215 -> 164;
               case 216 -> 6;
               case 217 -> 71;
               case 218 -> 32;
               case 219 -> 253;
               case 220 -> 0;
               case 221 -> 2;
               case 222 -> 160;
               case 223 -> 107;
               case 224 -> 185;
               case 225 -> 116;
               case 226 -> 14;
               case 227 -> 72;
               case 228 -> 34;
               case 229 -> 163;
               case 230 -> 23;
               case 231 -> 234;
               case 232 -> 171;
               case 233 -> 219;
               case 234 -> 86;
               case 235 -> 178;
               case 236 -> 202;
               case 237 -> 184;
               case 238 -> 18;
               case 239 -> 28;
               case 240 -> 228;
               case 241 -> 57;
               case 242 -> 119;
               case 243 -> 129;
               case 244 -> 206;
               case 245 -> 87;
               case 246 -> 127;
               case 247 -> 207;
               case 248 -> 75;
               case 249 -> 91;
               case 250 -> 217;
               case 251 -> 205;
               case 252 -> 21;
               case 253 -> 231;
               case 254 -> 22;
               default -> 251;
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
   
      public static IlllIlIIIIIIIlIllIIllIlIIIIlllIlllIIlIIIllllllIIIlIlIIIIIlllllIlllIIlIllIIlIIllllllII.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI a(
         IlllIlIIIIIIIlIllIIllIlIIIIlllIlllIIlIIIllllllIIIlIlIIIIIlllllIlllIIlIllIIlIIllllllII.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI p0, int p1, int p2, kotlin.Triple p3, int p4, java.lang.Object p5
      ) {
         int guard = me.octo.client.llIIllIlIIIIllIIlIIIlIllIllIllIIIllllIIlIIlIlIllIIllIIlIlIIIllllllllIIIIllIIlIIlIlIll.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.c();
         if (guard != 0) {
            if ((p4 & 1) != 0) {
               p1 = p0.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl;
            }
            if ((p4 & 2) != 0) {
               p2 = p0.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII;
            }
         }
         if ((p4 & (guard == 0 ? 1 : 4)) != 0) {
            p3 = p0.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl;
         }
         return p0.a(p1, p2, p3);
      }
}

   private static final class llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll {
      private final int IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl;
      @NotNull
      private final Triple<Integer, Integer, Integer> lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII;
      private static String[] a;
      private static String[] b;

      public llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll(int var1, @NotNull Triple<Integer, Integer, Integer> var2) {
         short var10001 = 10922;
         short var10002 = -6579;
         Intrinsics.checkNotNullParameter(var2, "playerPos");
         super();
         this.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl = var1;
         this.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII = var2;
      }

      public final int a() {
         return this.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl;
      }

      @NotNull
      public final Triple<Integer, Integer, Integer> b() {
         return this.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII;
      }

      public final int c() {
         return this.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl;
      }

      @NotNull
      public final Triple<Integer, Integer, Integer> d() {
         return this.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII;
      }

      @NotNull
      public final IlllIlIIIIIIIlIllIIllIlIIIIlllIlllIIlIIIllllllIIIlIlIIIIIlllllIlllIIlIllIIlIIllllllII.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll a(
         int var1, @NotNull Triple<Integer, Integer, Integer> var2
      ) {
         short var10001 = 10920;
         short var10002 = 10598;
         Intrinsics.checkNotNullParameter(var2, "playerPos");
         return new IlllIlIIIIIIIlIllIIllIlIIIIlllIlllIIlIIIllllllIIIlIlIIIIIlllllIlllIIlIllIIlIIllllllII.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll(
            var1, var2
         );
      }

      @NotNull
      @Override
      public String toString() {
         short var10002 = 10923;
         short var10003 = -14072;
         var10003 = 10921;
         short var10004 = 23658;
         return "ApproachProgress(heldSlot="
            + this.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl
            + ", playerPos="
            + this.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII
            + ")";
      }

      @Override
      public int hashCode() {
         int var1 = Integer.hashCode(this.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl);
         return var1 * 31 + this.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII.hashCode();
      }

      @Override
      public boolean equals(@Nullable Object var1) {
         if (me.octo.client.llIIllIlIIIIllIIlIIIlIllIllIllIIIllllIIlIIlIlIllIIllIIlIlIIIllllllllIIIIllIIlIIlIlIll.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.c() == 0) {
            // The original ireturn at 71 narrows the held slot to its low bit.
            return (this.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl & 1) != 0;
         }
         if (this == var1) {
            return true;
         }
         return var1 instanceof IlllIlIIIIIIIlIllIIllIlIIIIlllIlllIIlIIIllllllIIIlIlIIIIIlllllIlllIIlIllIIlIIllllllII.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll other
            && this.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl == other.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl
            && Intrinsics.areEqual(this.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII, other.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII);
      }

      // $VF: Irreducible bytecode was duplicated to produce valid code
      static {
      char[] var20 = null; // PX-FIX
   pxClinit: {
         String[] var5 = new String[4];
         int var3 = 0;
         String var2 = "{îÕN:vqËù\u001aÖ\u000efÆu\u001eà°½¤\u0089gZ\u00adRñÚ@»\u009au·Ô\u0005\u0004·";
         int var4 = "{îÕN:vqËù\u001aÖ\u000efÆu\u001eà°½¤\u0089gZ\u00adRñÚ@»\u009au·Ô\u0005\u0004·".length();
         char var1 = '\t';
         int var8 = -1;

         label52:
         while (true) {
            byte var10000 = 8;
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
                        case 0 -> 28;
                        case 1 -> 50;
                        case 2 -> 47;
                        case 3 -> 68;
                        case 4 -> 68;
                        case 5 -> 26;
                        default -> 46;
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
                        b = new String[4];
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

                     var2 = "n\u0019j\u00adÐ\u00171úì\f¯¿\u0094©8+\u009d\nÉª\u0006_";
                     var4 = "n\u0019j\u00adÐ\u00171úì\f¯¿\u0094©8+\u009d\nÉª\u0006_".length();
                     var1 = '\t';
                     var8 = -1;
               }

               var10000 = 123;
               var10001 = var2.substring(++var8, var8 + var1);
               var10002 = 0;
            }
         }
      }
}

      private static String a(int var0, int var1) {
         int var2 = (var0 ^ 10922) & 65535;
         if (b[var2] == null) {
            char[] var3 = a[var2].toCharArray();

            short var4 = switch (var3[0] & 0xFF) {
               case 0 -> 27;
               case 1 -> 175;
               case 2 -> 125;
               case 3 -> 233;
               case 4 -> 102;
               case 5 -> 180;
               case 6 -> 122;
               case 7 -> 67;
               case 8 -> 41;
               case 9 -> 237;
               case 10 -> 146;
               case 11 -> 69;
               case 12 -> 99;
               case 13 -> 145;
               case 14 -> 151;
               case 15 -> 222;
               case 16 -> 244;
               case 17 -> 250;
               case 18 -> 51;
               case 19 -> 14;
               case 20 -> 251;
               case 21 -> 176;
               case 22 -> 12;
               case 23 -> 85;
               case 24 -> 227;
               case 25 -> 29;
               case 26 -> 3;
               case 27 -> 187;
               case 28 -> 234;
               case 29 -> 255;
               case 30 -> 170;
               case 31 -> 82;
               case 32 -> 152;
               case 33 -> 191;
               case 34 -> 235;
               case 35 -> 128;
               case 36 -> 16;
               case 37 -> 194;
               case 38 -> 38;
               case 39 -> 249;
               case 40 -> 138;
               case 41 -> 228;
               case 42 -> 60;
               case 43 -> 17;
               case 44 -> 43;
               case 45 -> 209;
               case 46 -> 174;
               case 47 -> 173;
               case 48 -> 42;
               case 49 -> 93;
               case 50 -> 36;
               case 51 -> 19;
               case 52 -> 81;
               case 53 -> 172;
               case 54 -> 115;
               case 55 -> 53;
               case 56 -> 116;
               case 57 -> 68;
               case 58 -> 7;
               case 59 -> 231;
               case 60 -> 104;
               case 61 -> 40;
               case 62 -> 240;
               case 63 -> 183;
               case 64 -> 80;
               case 65 -> 120;
               case 66 -> 65;
               case 67 -> 189;
               case 68 -> 76;
               case 69 -> 86;
               case 70 -> 10;
               case 71 -> 212;
               case 72 -> 229;
               case 73 -> 110;
               case 74 -> 98;
               case 75 -> 108;
               case 76 -> 248;
               case 77 -> 77;
               case 78 -> 201;
               case 79 -> 59;
               case 80 -> 241;
               case 81 -> 139;
               case 82 -> 215;
               case 83 -> 113;
               case 84 -> 135;
               case 85 -> 178;
               case 86 -> 6;
               case 87 -> 168;
               case 88 -> 193;
               case 89 -> 78;
               case 90 -> 157;
               case 91 -> 130;
               case 92 -> 132;
               case 93 -> 169;
               case 94 -> 25;
               case 95 -> 0;
               case 96 -> 220;
               case 97 -> 117;
               case 98 -> 207;
               case 99 -> 21;
               case 100 -> 223;
               case 101 -> 131;
               case 102 -> 103;
               case 103 -> 94;
               case 104 -> 211;
               case 105 -> 186;
               case 106 -> 107;
               case 107 -> 47;
               case 108 -> 214;
               case 109 -> 185;
               case 110 -> 163;
               case 111 -> 46;
               case 112 -> 118;
               case 113 -> 30;
               case 114 -> 124;
               case 115 -> 111;
               case 116 -> 9;
               case 117 -> 24;
               case 118 -> 197;
               case 119 -> 202;
               case 120 -> 89;
               case 121 -> 106;
               case 122 -> 140;
               case 123 -> 225;
               case 124 -> 2;
               case 125 -> 198;
               case 126 -> 88;
               case 127 -> 161;
               case 128 -> 199;
               case 129 -> 153;
               case 130 -> 121;
               case 131 -> 160;
               case 132 -> 33;
               case 133 -> 232;
               case 134 -> 171;
               case 135 -> 96;
               case 136 -> 158;
               case 137 -> 147;
               case 138 -> 218;
               case 139 -> 74;
               case 140 -> 79;
               case 141 -> 119;
               case 142 -> 253;
               case 143 -> 58;
               case 144 -> 216;
               case 145 -> 239;
               case 146 -> 129;
               case 147 -> 245;
               case 148 -> 18;
               case 149 -> 162;
               case 150 -> 13;
               case 151 -> 44;
               case 152 -> 136;
               case 153 -> 28;
               case 154 -> 200;
               case 155 -> 217;
               case 156 -> 164;
               case 157 -> 148;
               case 158 -> 150;
               case 159 -> 50;
               case 160 -> 219;
               case 161 -> 177;
               case 162 -> 167;
               case 163 -> 84;
               case 164 -> 8;
               case 165 -> 192;
               case 166 -> 45;
               case 167 -> 159;
               case 168 -> 137;
               case 169 -> 166;
               case 170 -> 105;
               case 171 -> 123;
               case 172 -> 143;
               case 173 -> 37;
               case 174 -> 109;
               case 175 -> 55;
               case 176 -> 182;
               case 177 -> 83;
               case 178 -> 57;
               case 179 -> 32;
               case 180 -> 56;
               case 181 -> 127;
               case 182 -> 4;
               case 183 -> 48;
               case 184 -> 149;
               case 185 -> 188;
               case 186 -> 92;
               case 187 -> 23;
               case 188 -> 203;
               case 189 -> 181;
               case 190 -> 252;
               case 191 -> 66;
               case 192 -> 224;
               case 193 -> 100;
               case 194 -> 133;
               case 195 -> 34;
               case 196 -> 39;
               case 197 -> 54;
               case 198 -> 20;
               case 199 -> 114;
               case 200 -> 134;
               case 201 -> 196;
               case 202 -> 154;
               case 203 -> 63;
               case 204 -> 72;
               case 205 -> 26;
               case 206 -> 62;
               case 207 -> 190;
               case 208 -> 49;
               case 209 -> 226;
               case 210 -> 254;
               case 211 -> 246;
               case 212 -> 35;
               case 213 -> 155;
               case 214 -> 213;
               case 215 -> 205;
               case 216 -> 64;
               case 217 -> 238;
               case 218 -> 208;
               case 219 -> 71;
               case 220 -> 75;
               case 221 -> 101;
               case 222 -> 1;
               case 223 -> 230;
               case 224 -> 206;
               case 225 -> 97;
               case 226 -> 70;
               case 227 -> 184;
               case 228 -> 195;
               case 229 -> 165;
               case 230 -> 22;
               case 231 -> 5;
               case 232 -> 243;
               case 233 -> 179;
               case 234 -> 95;
               case 235 -> 91;
               case 236 -> 142;
               case 237 -> 87;
               case 238 -> 210;
               case 239 -> 31;
               case 240 -> 73;
               case 241 -> 247;
               case 242 -> 126;
               case 243 -> 90;
               case 244 -> 141;
               case 245 -> 15;
               case 246 -> 112;
               case 247 -> 144;
               case 248 -> 11;
               case 249 -> 156;
               case 250 -> 61;
               case 251 -> 221;
               case 252 -> 236;
               case 253 -> 52;
               case 254 -> 242;
               default -> 204;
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
   
      public static IlllIlIIIIIIIlIllIIllIlIIIIlllIlllIIlIIIllllllIIIlIlIIIIIlllllIlllIIlIllIIlIIllllllII.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll a(
         IlllIlIIIIIIIlIllIIllIlIIIIlllIlllIIlIIIllllllIIIlIlIIIIIlllllIlllIIlIllIIlIIllllllII.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll p0, int p1, kotlin.Triple p2, int p3, java.lang.Object p4
      ) {
         int guard = me.octo.client.llIIllIlIIIIllIIlIIIlIllIllIllIIIllllIIlIIlIlIllIIllIIlIlIIIllllllllIIIIllIIlIIlIlIll.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.c();
         if (guard != 0 && (p3 & 1) != 0) {
            p1 = p0.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl;
         }
         if ((p3 & (guard == 0 ? 1 : 2)) != 0) {
            p2 = p0.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII;
         }
         return p0.a(p1, p2);
      }
}

   static final class IIIIIIIIlIIIIIlIlllIllllIllllIlIlllIIllIIlllIIIlIIIlllIlIlIlIIlllIIlllIIIIIlIIIlIIllI extends kotlin.jvm.internal.FunctionReferenceImpl implements kotlin.jvm.functions.Function1 {
      private static String[] a;
      private static String[] b;

      IIIIIIIIlIIIIIlIlllIllllIllllIlIlllIIllIIlllIIIlIIIlllIlIlIlIIlllIIlllIIIIIlIIIlIIllI(Object var1) {
         super(1, var1, me.octo.client.IlllIlIIIIIIIlIllIIllIlIIIIlllIlllIIlIIIllllllIIIlIlIIIIIlllllIlllIIlIllIIlIIllllllII.class, "handleSandStuck", "handleSandStuck(Lme/octo/client/IIllIlIIlIIlIllIIlllllllIlllIIlIIllllIlIlIllIlllIIllIIllIlIlllIllIIIlIlIllIlIllllllll;)V", 0);
      }

      public final void a(me.octo.client.IIllIlIIlIIlIllIIlllllllIlllIIlIIllllIlIlIllIlllIIllIIllIlIlllIllIIIlIlIllIlIllllllll var1) {
         kotlin.jvm.internal.Intrinsics.checkNotNullParameter(var1, "p0");
         me.octo.client.IlllIlIIIIIIIlIllIIllIlIIIIlllIlllIIlIIIllllllIIIlIlIIIIIlllllIlllIIlIllIIlIIllllllII.a((me.octo.client.IlllIlIIIIIIIlIllIIllIlIIIIlllIlllIIlIIIllllllIIIlIlIIIIIlllllIlllIIlIllIIlIIllllllII)this.receiver, var1);
      }

      @Override
      public Object invoke(Object var1) {
         this.a((me.octo.client.IIllIlIIlIIlIllIIlllllllIlllIIlIIllllIlIlIllIlllIIllIIllIlIlllIllIIIlIlIllIlIllllllll)var1);
         return kotlin.Unit.INSTANCE;
      }

      static {
   pxClinit: {
         String[] var5 = new String[3];
         int var3 = 0;
         String var2 = "T\u0012x\r\u00975\u0091b¯lÏ!O\u009e~\u008fÄÓD¯\u0082^¯ÿÎò&Á.\u008e1Ç÷Ú8ã\u0094â\f\u000f\u0093\u0082ÑL\u0081³ÇÀ?\u001f_ÙuÌ¼^\u0011V=ðÑ\u008dý\u0012\u0007Ü[Èø_\u0099v\tÑó(\u001d\u0083¿Jè¾\u000f5BºÖm\u0089>wds7q\u0011<À\u0001\u0004\u001aº\u0091ÄQ\u001e\u0013ÜüÈ\u008dz7SùuI¼î\u0011\u0017xz\u000fX&\u009f§7iÆ\u0017tT4\u001dÚ¨y";
         int var4 = "T\u0012x\r\u00975\u0091b¯lÏ!O\u009e~\u008fÄÓD¯\u0082^¯ÿÎò&Á.\u008e1Ç÷Ú8ã\u0094â\f\u000f\u0093\u0082ÑL\u0081³ÇÀ?\u001f_ÙuÌ¼^\u0011V=ðÑ\u008dý\u0012\u0007Ü[Èø_\u0099v\tÑó(\u001d\u0083¿Jè¾\u000f5BºÖm\u0089>wds7q\u0011<À\u0001\u0004\u001aº\u0091ÄQ\u001e\u0013ÜüÈ\u008dz7SùuI¼î\u0011\u0017xz\u000fX&\u009f§7iÆ\u0017tT4\u001dÚ¨y"
            .length();
         char var1 = 2;
         int var0 = -1;

         while (true) {
            char[] var10002x;
            label38: {
               char[] var10003 = var2.substring(++var0, var0 + var1).toCharArray();
               int var10004 = var10003.length;
               int var6 = 0;
               byte var13 = 122;
               var10002x = var10003;
               int var8 = var10004;
               byte var16;
               char[] var10005;
               int var10006;
               if (var10004 <= 1) {
                  var10005 = var10003;
                  var16 = 122;
                  var10006 = var6;
               } else {
                  var13 = 122;
                  var8 = var10004;
                  if (var10004 <= var6) {
                     break label38;
                  }

                  var10005 = var10003;
                  var16 = 122;
                  var10006 = var6;
               }

               while (true) {
                  var10005[var10006] = (char)(var10005[var10006] ^ var16 ^ switch (var6 % 7) {
                     case 0 -> 79;
                     case 1 -> 99;
                     case 2 -> 67;
                     case 3 -> 19;
                     case 4 -> 86;
                     case 5 -> 71;
                     default -> 109;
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

      private static String a(int var0, int var1) {
         int var2 = (var0 ^ -4611) & 65535;
         if (b[var2] == null) {
            char[] var3 = a[var2].toCharArray();

            short var4 = switch (var3[0] & 0xFF) {
               case 0 -> 230;
               case 1 -> 51;
               case 2 -> 136;
               case 3 -> 106;
               case 4 -> 229;
               case 5 -> 253;
               case 6 -> 194;
               case 7 -> 235;
               case 8 -> 196;
               case 9 -> 186;
               case 10 -> 236;
               case 11 -> 8;
               case 12 -> 20;
               case 13 -> 117;
               case 14 -> 152;
               case 15 -> 216;
               case 16 -> 206;
               case 17 -> 202;
               case 18 -> 99;
               case 19 -> 137;
               case 20 -> 12;
               case 21 -> 125;
               case 22 -> 84;
               case 23 -> 4;
               case 24 -> 156;
               case 25 -> 146;
               case 26 -> 123;
               case 27 -> 239;
               case 28 -> 145;
               case 29 -> 179;
               case 30 -> 138;
               case 31 -> 124;
               case 32 -> 168;
               case 33 -> 34;
               case 34 -> 111;
               case 35 -> 94;
               case 36 -> 159;
               case 37 -> 108;
               case 38 -> 22;
               case 39 -> 29;
               case 40 -> 219;
               case 41 -> 200;
               case 42 -> 27;
               case 43 -> 58;
               case 44 -> 140;
               case 45 -> 128;
               case 46 -> 19;
               case 47 -> 215;
               case 48 -> 42;
               case 49 -> 49;
               case 50 -> 83;
               case 51 -> 132;
               case 52 -> 139;
               case 53 -> 160;
               case 54 -> 71;
               case 55 -> 103;
               case 56 -> 193;
               case 57 -> 30;
               case 58 -> 195;
               case 59 -> 2;
               case 60 -> 38;
               case 61 -> 242;
               case 62 -> 220;
               case 63 -> 149;
               case 64 -> 14;
               case 65 -> 166;
               case 66 -> 118;
               case 67 -> 246;
               case 68 -> 82;
               case 69 -> 112;
               case 70 -> 63;
               case 71 -> 172;
               case 72 -> 251;
               case 73 -> 135;
               case 74 -> 24;
               case 75 -> 17;
               case 76 -> 93;
               case 77 -> 237;
               case 78 -> 74;
               case 79 -> 249;
               case 80 -> 85;
               case 81 -> 52;
               case 82 -> 0;
               case 83 -> 44;
               case 84 -> 180;
               case 85 -> 192;
               case 86 -> 90;
               case 87 -> 114;
               case 88 -> 207;
               case 89 -> 40;
               case 90 -> 178;
               case 91 -> 244;
               case 92 -> 169;
               case 93 -> 174;
               case 94 -> 212;
               case 95 -> 163;
               case 96 -> 241;
               case 97 -> 182;
               case 98 -> 81;
               case 99 -> 75;
               case 100 -> 97;
               case 101 -> 78;
               case 102 -> 255;
               case 103 -> 32;
               case 104 -> 7;
               case 105 -> 162;
               case 106 -> 80;
               case 107 -> 188;
               case 108 -> 77;
               case 109 -> 122;
               case 110 -> 116;
               case 111 -> 203;
               case 112 -> 227;
               case 113 -> 234;
               case 114 -> 185;
               case 115 -> 189;
               case 116 -> 88;
               case 117 -> 184;
               case 118 -> 148;
               case 119 -> 26;
               case 120 -> 119;
               case 121 -> 221;
               case 122 -> 171;
               case 123 -> 208;
               case 124 -> 187;
               case 125 -> 233;
               case 126 -> 141;
               case 127 -> 211;
               case 128 -> 60;
               case 129 -> 64;
               case 130 -> 191;
               case 131 -> 87;
               case 132 -> 143;
               case 133 -> 72;
               case 134 -> 181;
               case 135 -> 232;
               case 136 -> 50;
               case 137 -> 9;
               case 138 -> 47;
               case 139 -> 25;
               case 140 -> 13;
               case 141 -> 205;
               case 142 -> 197;
               case 143 -> 10;
               case 144 -> 199;
               case 145 -> 48;
               case 146 -> 198;
               case 147 -> 102;
               case 148 -> 134;
               case 149 -> 56;
               case 150 -> 151;
               case 151 -> 183;
               case 152 -> 41;
               case 153 -> 105;
               case 154 -> 53;
               case 155 -> 61;
               case 156 -> 37;
               case 157 -> 54;
               case 158 -> 3;
               case 159 -> 16;
               case 160 -> 142;
               case 161 -> 170;
               case 162 -> 167;
               case 163 -> 245;
               case 164 -> 79;
               case 165 -> 254;
               case 166 -> 69;
               case 167 -> 46;
               case 168 -> 161;
               case 169 -> 23;
               case 170 -> 240;
               case 171 -> 129;
               case 172 -> 214;
               case 173 -> 222;
               case 174 -> 92;
               case 175 -> 15;
               case 176 -> 228;
               case 177 -> 68;
               case 178 -> 130;
               case 179 -> 209;
               case 180 -> 5;
               case 181 -> 144;
               case 182 -> 66;
               case 183 -> 73;
               case 184 -> 43;
               case 185 -> 231;
               case 186 -> 153;
               case 187 -> 110;
               case 188 -> 28;
               case 189 -> 133;
               case 190 -> 127;
               case 191 -> 158;
               case 192 -> 224;
               case 193 -> 96;
               case 194 -> 147;
               case 195 -> 62;
               case 196 -> 165;
               case 197 -> 100;
               case 198 -> 113;
               case 199 -> 210;
               case 200 -> 150;
               case 201 -> 21;
               case 202 -> 190;
               case 203 -> 70;
               case 204 -> 217;
               case 205 -> 201;
               case 206 -> 120;
               case 207 -> 35;
               case 208 -> 18;
               case 209 -> 238;
               case 210 -> 107;
               case 211 -> 67;
               case 212 -> 126;
               case 213 -> 98;
               case 214 -> 155;
               case 215 -> 31;
               case 216 -> 6;
               case 217 -> 39;
               case 218 -> 164;
               case 219 -> 250;
               case 220 -> 76;
               case 221 -> 86;
               case 222 -> 225;
               case 223 -> 121;
               case 224 -> 57;
               case 225 -> 154;
               case 226 -> 213;
               case 227 -> 33;
               case 228 -> 101;
               case 229 -> 45;
               case 230 -> 36;
               case 231 -> 175;
               case 232 -> 176;
               case 233 -> 243;
               case 234 -> 115;
               case 235 -> 177;
               case 236 -> 109;
               case 237 -> 59;
               case 238 -> 248;
               case 239 -> 252;
               case 240 -> 11;
               case 241 -> 95;
               case 242 -> 1;
               case 243 -> 131;
               case 244 -> 65;
               case 245 -> 91;
               case 246 -> 104;
               case 247 -> 223;
               case 248 -> 157;
               case 249 -> 204;
               case 250 -> 55;
               case 251 -> 218;
               case 252 -> 89;
               case 253 -> 173;
               case 254 -> 247;
               default -> 226;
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

   static final class IlIllIIllIIIlllIlIIlIlIIIIIIlIIlIIlllIIIlIllIllllIlIIlIIlllIIIllIllIllIIlIIIlllllIllI extends kotlin.jvm.internal.FunctionReferenceImpl implements kotlin.jvm.functions.Function1 {
      private static String[] a;
      private static String[] b;

      IlIllIIllIIIlllIlIIlIlIIIIIIlIIlIIlllIIIlIllIllllIlIIlIIlllIIIllIllIllIIlIIIlllllIllI(Object var1) {
         super(1, var1, me.octo.client.IlllIlIIIIIIIlIllIIllIlIIIIlllIlllIIlIIIllllllIIIlIlIIIIIlllllIlllIIlIllIIlIIllllllII.class, "handleSandStuck", "handleSandStuck(Lme/octo/client/IIllIlIIlIIlIllIIlllllllIlllIIlIIllllIlIlIllIlllIIllIIllIlIlllIllIIIlIlIllIlIllllllll;)V", 0);
      }

      public final void a(me.octo.client.IIllIlIIlIIlIllIIlllllllIlllIIlIIllllIlIlIllIlllIIllIIllIlIlllIllIIIlIlIllIlIllllllll var1) {
         kotlin.jvm.internal.Intrinsics.checkNotNullParameter(var1, "p0");
         me.octo.client.IlllIlIIIIIIIlIllIIllIlIIIIlllIlllIIlIIIllllllIIIlIlIIIIIlllllIlllIIlIllIIlIIllllllII.a((me.octo.client.IlllIlIIIIIIIlIllIIllIlIIIIlllIlllIIlIIIllllllIIIlIlIIIIIlllllIlllIIlIllIIlIIllllllII)this.receiver, var1);
      }

      @Override
      public Object invoke(Object var1) {
         this.a((me.octo.client.IIllIlIIlIIlIllIIlllllllIlllIIlIIllllIlIlIllIlllIIllIIllIlIlllIllIIIlIlIllIlIllllllll)var1);
         return kotlin.Unit.INSTANCE;
      }

      static {
   pxClinit: {
         String[] var5 = new String[3];
         int var3 = 0;
         String var2 = "ìvÁ\u0082j4 /¤\u009b\u0001r\u0085\u0088\u0001\u0002\u0013Êx\u001f\u001f¿¯¥\u0091Y\u009b\u009b\ræ yÒ\u009e\u009aÎväÈe±½\u0001\u0007\\¯²p\u009bä\u009a²9\u0005*ï\u009f±ÆÓ®Ó>\u0004/\u0011¤Õ\u0099QéÂ-<w.\u0084\u009exæN\u008fá¾g¾ü³húÃ\u00854 cãà\u0097Æ?í\u0002îé\u0092f;ù\u0003IìÂG\u0095øWèCÓ36v\u0006\u001cÍÌcÕ|_]gÁ6ÐÖ)M.";
         int var4 = "ìvÁ\u0082j4 /¤\u009b\u0001r\u0085\u0088\u0001\u0002\u0013Êx\u001f\u001f¿¯¥\u0091Y\u009b\u009b\ræ yÒ\u009e\u009aÎväÈe±½\u0001\u0007\\¯²p\u009bä\u009a²9\u0005*ï\u009f±ÆÓ®Ó>\u0004/\u0011¤Õ\u0099QéÂ-<w.\u0084\u009exæN\u008fá¾g¾ü³húÃ\u00854 cãà\u0097Æ?í\u0002îé\u0092f;ù\u0003IìÂG\u0095øWèCÓ36v\u0006\u001cÍÌcÕ|_]gÁ6ÐÖ)M."
            .length();
         char var1 = 15;
         int var0 = -1;

         while (true) {
            char[] var10002;
            label38: {
               char[] var10003 = var2.substring(++var0, var0 + var1).toCharArray();
               int var10004 = var10003.length;
               int var6 = 0;
               byte var13 = 117;
               var10002 = var10003;
               int var8 = var10004;
               byte var16;
               char[] var10005;
               int var10006;
               if (var10004 <= 1) {
                  var10005 = var10003;
                  var16 = 117;
                  var10006 = var6;
               } else {
                  var13 = 117;
                  var8 = var10004;
                  if (var10004 <= var6) {
                     break label38;
                  }

                  var10005 = var10003;
                  var16 = 117;
                  var10006 = var6;
               }

               while (true) {
                  var10005[var10006] = (char)(var10005[var10006] ^ var16 ^ switch (var6 % 7) {
                     case 0 -> 124;
                     case 1 -> 52;
                     case 2 -> 3;
                     case 3 -> 56;
                     case 4 -> 38;
                     case 5 -> 53;
                     default -> 64;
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
         int var2 = (var0 ^ 16650) & 65535;
         if (b[var2] == null) {
            char[] var3 = a[var2].toCharArray();

            short var4 = switch (var3[0] & 0xFF) {
               case 0 -> 131;
               case 1 -> 255;
               case 2 -> 8;
               case 3 -> 127;
               case 4 -> 20;
               case 5 -> 23;
               case 6 -> 239;
               case 7 -> 91;
               case 8 -> 186;
               case 9 -> 9;
               case 10 -> 125;
               case 11 -> 70;
               case 12 -> 24;
               case 13 -> 230;
               case 14 -> 123;
               case 15 -> 117;
               case 16 -> 148;
               case 17 -> 112;
               case 18 -> 108;
               case 19 -> 175;
               case 20 -> 219;
               case 21 -> 75;
               case 22 -> 176;
               case 23 -> 237;
               case 24 -> 159;
               case 25 -> 218;
               case 26 -> 33;
               case 27 -> 35;
               case 28 -> 19;
               case 29 -> 172;
               case 30 -> 98;
               case 31 -> 245;
               case 32 -> 88;
               case 33 -> 12;
               case 34 -> 43;
               case 35 -> 85;
               case 36 -> 53;
               case 37 -> 251;
               case 38 -> 246;
               case 39 -> 194;
               case 40 -> 109;
               case 41 -> 153;
               case 42 -> 223;
               case 43 -> 155;
               case 44 -> 76;
               case 45 -> 170;
               case 46 -> 144;
               case 47 -> 80;
               case 48 -> 115;
               case 49 -> 167;
               case 50 -> 133;
               case 51 -> 48;
               case 52 -> 114;
               case 53 -> 64;
               case 54 -> 39;
               case 55 -> 67;
               case 56 -> 135;
               case 57 -> 63;
               case 58 -> 81;
               case 59 -> 145;
               case 60 -> 111;
               case 61 -> 71;
               case 62 -> 216;
               case 63 -> 221;
               case 64 -> 121;
               case 65 -> 215;
               case 66 -> 40;
               case 67 -> 147;
               case 68 -> 41;
               case 69 -> 236;
               case 70 -> 199;
               case 71 -> 55;
               case 72 -> 37;
               case 73 -> 25;
               case 74 -> 181;
               case 75 -> 152;
               case 76 -> 203;
               case 77 -> 214;
               case 78 -> 118;
               case 79 -> 99;
               case 80 -> 156;
               case 81 -> 106;
               case 82 -> 161;
               case 83 -> 174;
               case 84 -> 59;
               case 85 -> 120;
               case 86 -> 157;
               case 87 -> 206;
               case 88 -> 132;
               case 89 -> 93;
               case 90 -> 11;
               case 91 -> 62;
               case 92 -> 68;
               case 93 -> 18;
               case 94 -> 220;
               case 95 -> 51;
               case 96 -> 72;
               case 97 -> 22;
               case 98 -> 46;
               case 99 -> 158;
               case 100 -> 32;
               case 101 -> 36;
               case 102 -> 163;
               case 103 -> 254;
               case 104 -> 31;
               case 105 -> 94;
               case 106 -> 179;
               case 107 -> 209;
               case 108 -> 166;
               case 109 -> 79;
               case 110 -> 97;
               case 111 -> 142;
               case 112 -> 134;
               case 113 -> 178;
               case 114 -> 224;
               case 115 -> 187;
               case 116 -> 222;
               case 117 -> 213;
               case 118 -> 6;
               case 119 -> 252;
               case 120 -> 141;
               case 121 -> 34;
               case 122 -> 82;
               case 123 -> 3;
               case 124 -> 60;
               case 125 -> 17;
               case 126 -> 100;
               case 127 -> 201;
               case 128 -> 124;
               case 129 -> 86;
               case 130 -> 205;
               case 131 -> 28;
               case 132 -> 49;
               case 133 -> 185;
               case 134 -> 10;
               case 135 -> 195;
               case 136 -> 21;
               case 137 -> 253;
               case 138 -> 61;
               case 139 -> 78;
               case 140 -> 90;
               case 141 -> 182;
               case 142 -> 54;
               case 143 -> 136;
               case 144 -> 169;
               case 145 -> 250;
               case 146 -> 84;
               case 147 -> 27;
               case 148 -> 0;
               case 149 -> 150;
               case 150 -> 196;
               case 151 -> 151;
               case 152 -> 231;
               case 153 -> 204;
               case 154 -> 14;
               case 155 -> 154;
               case 156 -> 168;
               case 157 -> 1;
               case 158 -> 180;
               case 159 -> 238;
               case 160 -> 58;
               case 161 -> 207;
               case 162 -> 77;
               case 163 -> 83;
               case 164 -> 162;
               case 165 -> 248;
               case 166 -> 69;
               case 167 -> 247;
               case 168 -> 57;
               case 169 -> 225;
               case 170 -> 165;
               case 171 -> 210;
               case 172 -> 191;
               case 173 -> 183;
               case 174 -> 228;
               case 175 -> 119;
               case 176 -> 202;
               case 177 -> 241;
               case 178 -> 193;
               case 179 -> 95;
               case 180 -> 7;
               case 181 -> 107;
               case 182 -> 137;
               case 183 -> 235;
               case 184 -> 197;
               case 185 -> 56;
               case 186 -> 104;
               case 187 -> 143;
               case 188 -> 160;
               case 189 -> 65;
               case 190 -> 101;
               case 191 -> 116;
               case 192 -> 211;
               case 193 -> 140;
               case 194 -> 149;
               case 195 -> 52;
               case 196 -> 126;
               case 197 -> 190;
               case 198 -> 139;
               case 199 -> 4;
               case 200 -> 73;
               case 201 -> 184;
               case 202 -> 103;
               case 203 -> 29;
               case 204 -> 5;
               case 205 -> 38;
               case 206 -> 138;
               case 207 -> 249;
               case 208 -> 243;
               case 209 -> 171;
               case 210 -> 232;
               case 211 -> 229;
               case 212 -> 113;
               case 213 -> 96;
               case 214 -> 129;
               case 215 -> 212;
               case 216 -> 234;
               case 217 -> 192;
               case 218 -> 87;
               case 219 -> 244;
               case 220 -> 30;
               case 221 -> 26;
               case 222 -> 208;
               case 223 -> 50;
               case 224 -> 189;
               case 225 -> 66;
               case 226 -> 242;
               case 227 -> 92;
               case 228 -> 122;
               case 229 -> 173;
               case 230 -> 198;
               case 231 -> 128;
               case 232 -> 177;
               case 233 -> 217;
               case 234 -> 240;
               case 235 -> 105;
               case 236 -> 102;
               case 237 -> 130;
               case 238 -> 45;
               case 239 -> 44;
               case 240 -> 188;
               case 241 -> 200;
               case 242 -> 110;
               case 243 -> 226;
               case 244 -> 13;
               case 245 -> 2;
               case 246 -> 74;
               case 247 -> 42;
               case 248 -> 15;
               case 249 -> 164;
               case 250 -> 47;
               case 251 -> 16;
               case 252 -> 146;
               case 253 -> 227;
               case 254 -> 89;
               default -> 233;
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

   static final class llIIlllIIllIlllllllIllIlIIIIllllllIlIlIIllllllIllllIIIIlIIIlllllIlllIlIIlIlIllIIIlIIl extends kotlin.jvm.internal.FunctionReferenceImpl implements kotlin.jvm.functions.Function1 {
      private static String[] a;
      private static String[] b;

      llIIlllIIllIlllllllIllIlIIIIllllllIlIlIIllllllIllllIIIIlIIIlllllIlllIlIIlIlIllIIIlIIl(Object var1) {
         super(1, var1, me.octo.client.IlllIlIIIIIIIlIllIIllIlIIIIlllIlllIIlIIIllllllIIIlIlIIIIIlllllIlllIIlIllIIlIIllllllII.class, "handleSandStuck", "handleSandStuck(Lme/octo/client/IIllIlIIlIIlIllIIlllllllIlllIIlIIllllIlIlIllIlllIIllIIllIlIlllIllIIIlIlIllIlIllllllll;)V", 0);
      }

      public final void a(me.octo.client.IIllIlIIlIIlIllIIlllllllIlllIIlIIllllIlIlIllIlllIIllIIllIlIlllIllIIIlIlIllIlIllllllll var1) {
         kotlin.jvm.internal.Intrinsics.checkNotNullParameter(var1, "p0");
         me.octo.client.IlllIlIIIIIIIlIllIIllIlIIIIlllIlllIIlIIIllllllIIIlIlIIIIIlllllIlllIIlIllIIlIIllllllII.a((me.octo.client.IlllIlIIIIIIIlIllIIllIlIIIIlllIlllIIlIIIllllllIIIlIlIIIIIlllllIlllIIlIllIIlIIllllllII)this.receiver, var1);
      }

      @Override
      public Object invoke(Object var1) {
         this.a((me.octo.client.IIllIlIIlIIlIllIIlllllllIlllIIlIIllllIlIlIllIlllIIllIIllIlIlllIllIIIlIlIllIlIllllllll)var1);
         return kotlin.Unit.INSTANCE;
      }

      static {
   pxClinit: {
         String[] var5 = new String[3];
         int var3 = 0;
         String var2 = "«W\u000f\u0098+õì¡ÒJ°ÿÒ¯\u0016{\u0097\u009dxá\u008bÚøDPöàhØ]W%¿V1mÆÝõÑU-'ÐÕ~\u0010\tÉq\u0015Mãi2d&\u0005¼nr'£ YØA\u007ff\u0002¬mÈâX¶g7Á\u009eR\u0013!+ÅÉåvØ\u0001Ó@óU°ÎÙ4[\u008e\u0013\u001f¢\t\u001dÀ\u000f`®é\u001aÐ#\u00129\u008cC{ \u008e\u009d\u008cXÐESÈãD²É\u0099US\u00877èâU";
         int var4 = "«W\u000f\u0098+õì¡ÒJ°ÿÒ¯\u0016{\u0097\u009dxá\u008bÚøDPöàhØ]W%¿V1mÆÝõÑU-'ÐÕ~\u0010\tÉq\u0015Mãi2d&\u0005¼nr'£ YØA\u007ff\u0002¬mÈâX¶g7Á\u009eR\u0013!+ÅÉåvØ\u0001Ó@óU°ÎÙ4[\u008e\u0013\u001f¢\t\u001dÀ\u000f`®é\u001aÐ#\u00129\u008cC{ \u008e\u009d\u008cXÐESÈãD²É\u0099US\u00877èâU"
            .length();
         char var1 = 2;
         int var0 = -1;

         while (true) {
            char[] var10002;
            label38: {
               char[] var10003 = var2.substring(++var0, var0 + var1).toCharArray();
               int var10004 = var10003.length;
               int var6 = 0;
               byte var13 = 118;
               var10002 = var10003;
               int var8 = var10004;
               byte var16;
               char[] var10005;
               int var10006;
               if (var10004 <= 1) {
                  var10005 = var10003;
                  var16 = 118;
                  var10006 = var6;
               } else {
                  var13 = 118;
                  var8 = var10004;
                  if (var10004 <= var6) {
                     break label38;
                  }

                  var10005 = var10003;
                  var16 = 118;
                  var10006 = var6;
               }

               while (true) {
                  var10005[var10006] = (char)(var10005[var10006] ^ var16 ^ switch (var6 % 7) {
                     case 0 -> 120;
                     case 1 -> 91;
                     case 2 -> 90;
                     case 3 -> 115;
                     case 4 -> 35;
                     case 5 -> 20;
                     default -> 16;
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
         int var2 = (var0 ^ 8921) & 65535;
         if (b[var2] == null) {
            char[] var3 = a[var2].toCharArray();

            short var4 = switch (var3[0] & 0xFF) {
               case 0 -> 140;
               case 1 -> 123;
               case 2 -> 76;
               case 3 -> 129;
               case 4 -> 200;
               case 5 -> 15;
               case 6 -> 211;
               case 7 -> 104;
               case 8 -> 8;
               case 9 -> 85;
               case 10 -> 132;
               case 11 -> 181;
               case 12 -> 232;
               case 13 -> 153;
               case 14 -> 111;
               case 15 -> 60;
               case 16 -> 4;
               case 17 -> 6;
               case 18 -> 90;
               case 19 -> 23;
               case 20 -> 58;
               case 21 -> 116;
               case 22 -> 146;
               case 23 -> 7;
               case 24 -> 193;
               case 25 -> 34;
               case 26 -> 73;
               case 27 -> 233;
               case 28 -> 186;
               case 29 -> 197;
               case 30 -> 83;
               case 31 -> 20;
               case 32 -> 95;
               case 33 -> 91;
               case 34 -> 224;
               case 35 -> 3;
               case 36 -> 28;
               case 37 -> 137;
               case 38 -> 174;
               case 39 -> 64;
               case 40 -> 35;
               case 41 -> 82;
               case 42 -> 36;
               case 43 -> 175;
               case 44 -> 56;
               case 45 -> 230;
               case 46 -> 81;
               case 47 -> 87;
               case 48 -> 134;
               case 49 -> 241;
               case 50 -> 112;
               case 51 -> 122;
               case 52 -> 74;
               case 53 -> 125;
               case 54 -> 46;
               case 55 -> 135;
               case 56 -> 243;
               case 57 -> 148;
               case 58 -> 189;
               case 59 -> 213;
               case 60 -> 101;
               case 61 -> 221;
               case 62 -> 155;
               case 63 -> 208;
               case 64 -> 49;
               case 65 -> 114;
               case 66 -> 159;
               case 67 -> 139;
               case 68 -> 30;
               case 69 -> 138;
               case 70 -> 124;
               case 71 -> 156;
               case 72 -> 163;
               case 73 -> 32;
               case 74 -> 194;
               case 75 -> 105;
               case 76 -> 80;
               case 77 -> 205;
               case 78 -> 171;
               case 79 -> 225;
               case 80 -> 68;
               case 81 -> 31;
               case 82 -> 86;
               case 83 -> 218;
               case 84 -> 249;
               case 85 -> 192;
               case 86 -> 227;
               case 87 -> 100;
               case 88 -> 145;
               case 89 -> 187;
               case 90 -> 126;
               case 91 -> 231;
               case 92 -> 9;
               case 93 -> 94;
               case 94 -> 18;
               case 95 -> 252;
               case 96 -> 165;
               case 97 -> 235;
               case 98 -> 5;
               case 99 -> 143;
               case 100 -> 229;
               case 101 -> 0;
               case 102 -> 16;
               case 103 -> 25;
               case 104 -> 17;
               case 105 -> 54;
               case 106 -> 39;
               case 107 -> 250;
               case 108 -> 52;
               case 109 -> 127;
               case 110 -> 33;
               case 111 -> 51;
               case 112 -> 214;
               case 113 -> 27;
               case 114 -> 113;
               case 115 -> 119;
               case 116 -> 172;
               case 117 -> 120;
               case 118 -> 21;
               case 119 -> 254;
               case 120 -> 22;
               case 121 -> 128;
               case 122 -> 1;
               case 123 -> 195;
               case 124 -> 78;
               case 125 -> 209;
               case 126 -> 190;
               case 127 -> 98;
               case 128 -> 215;
               case 129 -> 130;
               case 130 -> 220;
               case 131 -> 236;
               case 132 -> 37;
               case 133 -> 55;
               case 134 -> 199;
               case 135 -> 185;
               case 136 -> 183;
               case 137 -> 157;
               case 138 -> 216;
               case 139 -> 77;
               case 140 -> 12;
               case 141 -> 168;
               case 142 -> 88;
               case 143 -> 89;
               case 144 -> 251;
               case 145 -> 226;
               case 146 -> 176;
               case 147 -> 180;
               case 148 -> 162;
               case 149 -> 167;
               case 150 -> 53;
               case 151 -> 170;
               case 152 -> 149;
               case 153 -> 142;
               case 154 -> 99;
               case 155 -> 203;
               case 156 -> 109;
               case 157 -> 115;
               case 158 -> 121;
               case 159 -> 188;
               case 160 -> 84;
               case 161 -> 43;
               case 162 -> 245;
               case 163 -> 62;
               case 164 -> 118;
               case 165 -> 202;
               case 166 -> 198;
               case 167 -> 63;
               case 168 -> 102;
               case 169 -> 108;
               case 170 -> 141;
               case 171 -> 72;
               case 172 -> 61;
               case 173 -> 48;
               case 174 -> 97;
               case 175 -> 14;
               case 176 -> 191;
               case 177 -> 239;
               case 178 -> 164;
               case 179 -> 228;
               case 180 -> 66;
               case 181 -> 184;
               case 182 -> 50;
               case 183 -> 240;
               case 184 -> 207;
               case 185 -> 57;
               case 186 -> 223;
               case 187 -> 93;
               case 188 -> 67;
               case 189 -> 59;
               case 190 -> 117;
               case 191 -> 154;
               case 192 -> 41;
               case 193 -> 204;
               case 194 -> 70;
               case 195 -> 44;
               case 196 -> 26;
               case 197 -> 182;
               case 198 -> 178;
               case 199 -> 217;
               case 200 -> 24;
               case 201 -> 212;
               case 202 -> 92;
               case 203 -> 107;
               case 204 -> 65;
               case 205 -> 219;
               case 206 -> 131;
               case 207 -> 238;
               case 208 -> 19;
               case 209 -> 244;
               case 210 -> 234;
               case 211 -> 206;
               case 212 -> 10;
               case 213 -> 196;
               case 214 -> 158;
               case 215 -> 177;
               case 216 -> 47;
               case 217 -> 147;
               case 218 -> 11;
               case 219 -> 2;
               case 220 -> 110;
               case 221 -> 29;
               case 222 -> 103;
               case 223 -> 237;
               case 224 -> 248;
               case 225 -> 166;
               case 226 -> 150;
               case 227 -> 255;
               case 228 -> 75;
               case 229 -> 38;
               case 230 -> 253;
               case 231 -> 210;
               case 232 -> 201;
               case 233 -> 79;
               case 234 -> 222;
               case 235 -> 133;
               case 236 -> 69;
               case 237 -> 151;
               case 238 -> 136;
               case 239 -> 96;
               case 240 -> 246;
               case 241 -> 42;
               case 242 -> 161;
               case 243 -> 242;
               case 244 -> 152;
               case 245 -> 13;
               case 246 -> 169;
               case 247 -> 173;
               case 248 -> 247;
               case 249 -> 106;
               case 250 -> 160;
               case 251 -> 144;
               case 252 -> 40;
               case 253 -> 179;
               case 254 -> 45;
               default -> 71;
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

   static final class llllIllIIlllIllIIlllIllIIIIlIlIIIIIllIIIlIlllIIllIIllllllIlIlllIIIllIlIIlIlIIllIIIIll extends kotlin.jvm.internal.FunctionReferenceImpl implements kotlin.jvm.functions.Function1 {
      private static String[] a;
      private static String[] b;

      llllIllIIlllIllIIlllIllIIIIlIlIIIIIllIIIlIlllIIllIIllllllIlIlllIIIllIlIIlIlIIllIIIIll(Object var1) {
         super(1, var1, me.octo.client.IlllIlIIIIIIIlIllIIllIlIIIIlllIlllIIlIIIllllllIIIlIlIIIIIlllllIlllIIlIllIIlIIllllllII.class, "handleSandStuck", "handleSandStuck(Lme/octo/client/IIllIlIIlIIlIllIIlllllllIlllIIlIIllllIlIlIllIlllIIllIIllIlIlllIllIIIlIlIllIlIllllllll;)V", 0);
      }

      public final void a(me.octo.client.IIllIlIIlIIlIllIIlllllllIlllIIlIIllllIlIlIllIlllIIllIIllIlIlllIllIIIlIlIllIlIllllllll var1) {
         kotlin.jvm.internal.Intrinsics.checkNotNullParameter(var1, "p0");
         me.octo.client.IlllIlIIIIIIIlIllIIllIlIIIIlllIlllIIlIIIllllllIIIlIlIIIIIlllllIlllIIlIllIIlIIllllllII.a((me.octo.client.IlllIlIIIIIIIlIllIIllIlIIIIlllIlllIIlIIIllllllIIIlIlIIIIIlllllIlllIIlIllIIlIIllllllII)this.receiver, var1);
      }

      @Override
      public Object invoke(Object var1) {
         this.a((me.octo.client.IIllIlIIlIIlIllIIlllllllIlllIIlIIllllIlIlIllIlllIIllIIllIlIlllIllIIIlIlIllIlIllllllll)var1);
         return kotlin.Unit.INSTANCE;
      }

      static {
   pxClinit: {
         String[] var5 = new String[3];
         int var3 = 0;
         String var2 = "áHsÇ$E#\b°l\u0001\u0094\\\u001e3ghK(¶¶w£ÊF=^ÔG3\u0011\r\u0014\u0012\u009bFX\u0001Å\r\u0084\u009d0<kíä%! «Ý\u001f³^îkÓ%\u0010\u0089\u009a(r.\u0006.Èx¤\u008a>\u0098\t\u001b\u001dÞ&T\rÅ\u008c\u0084\u00880:N¬ä( \u0080\u009bÙ<3»Û×Ñ²ô^\u0087SôAWæâàÄ\u0099\u0096ú¸Wý7½\u000fxÚ@\u0095B\u000fïA)E2±:ºÿ\u0002O\u0007";
         int var4 = "áHsÇ$E#\b°l\u0001\u0094\\\u001e3ghK(¶¶w£ÊF=^ÔG3\u0011\r\u0014\u0012\u009bFX\u0001Å\r\u0084\u009d0<kíä%! «Ý\u001f³^îkÓ%\u0010\u0089\u009a(r.\u0006.Èx¤\u008a>\u0098\t\u001b\u001dÞ&T\rÅ\u008c\u0084\u00880:N¬ä( \u0080\u009bÙ<3»Û×Ñ²ô^\u0087SôAWæâàÄ\u0099\u0096ú¸Wý7½\u000fxÚ@\u0095B\u000fïA)E2±:ºÿ\u0002O\u0007"
            .length();
         char var1 = 'x';
         int var0 = -1;

         while (true) {
            char[] var10002;
            label38: {
               char[] var10003 = var2.substring(++var0, var0 + var1).toCharArray();
               int var10004 = var10003.length;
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
                     case 0 -> 55;
                     case 1 -> 17;
                     case 2 -> 16;
                     case 3 -> 119;
                     case 4 -> 53;
                     case 5 -> 108;
                     default -> 1;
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
         int var2 = (var0 ^ 6289) & 65535;
         if (b[var2] == null) {
            char[] var3 = a[var2].toCharArray();

            short var4 = switch (var3[0] & 0xFF) {
               case 0 -> 224;
               case 1 -> 223;
               case 2 -> 37;
               case 3 -> 129;
               case 4 -> 82;
               case 5 -> 193;
               case 6 -> 28;
               case 7 -> 164;
               case 8 -> 161;
               case 9 -> 151;
               case 10 -> 99;
               case 11 -> 79;
               case 12 -> 132;
               case 13 -> 127;
               case 14 -> 10;
               case 15 -> 65;
               case 16 -> 68;
               case 17 -> 184;
               case 18 -> 248;
               case 19 -> 191;
               case 20 -> 14;
               case 21 -> 138;
               case 22 -> 204;
               case 23 -> 226;
               case 24 -> 31;
               case 25 -> 42;
               case 26 -> 200;
               case 27 -> 41;
               case 28 -> 1;
               case 29 -> 20;
               case 30 -> 233;
               case 31 -> 136;
               case 32 -> 205;
               case 33 -> 108;
               case 34 -> 11;
               case 35 -> 102;
               case 36 -> 215;
               case 37 -> 178;
               case 38 -> 197;
               case 39 -> 149;
               case 40 -> 16;
               case 41 -> 201;
               case 42 -> 64;
               case 43 -> 46;
               case 44 -> 236;
               case 45 -> 141;
               case 46 -> 47;
               case 47 -> 93;
               case 48 -> 244;
               case 49 -> 17;
               case 50 -> 70;
               case 51 -> 195;
               case 52 -> 243;
               case 53 -> 118;
               case 54 -> 15;
               case 55 -> 97;
               case 56 -> 73;
               case 57 -> 187;
               case 58 -> 91;
               case 59 -> 169;
               case 60 -> 247;
               case 61 -> 62;
               case 62 -> 144;
               case 63 -> 18;
               case 64 -> 168;
               case 65 -> 253;
               case 66 -> 56;
               case 67 -> 230;
               case 68 -> 225;
               case 69 -> 78;
               case 70 -> 100;
               case 71 -> 116;
               case 72 -> 7;
               case 73 -> 86;
               case 74 -> 165;
               case 75 -> 133;
               case 76 -> 84;
               case 77 -> 152;
               case 78 -> 112;
               case 79 -> 111;
               case 80 -> 206;
               case 81 -> 222;
               case 82 -> 50;
               case 83 -> 171;
               case 84 -> 135;
               case 85 -> 95;
               case 86 -> 110;
               case 87 -> 54;
               case 88 -> 96;
               case 89 -> 185;
               case 90 -> 245;
               case 91 -> 250;
               case 92 -> 213;
               case 93 -> 85;
               case 94 -> 229;
               case 95 -> 227;
               case 96 -> 35;
               case 97 -> 162;
               case 98 -> 241;
               case 99 -> 30;
               case 100 -> 198;
               case 101 -> 130;
               case 102 -> 107;
               case 103 -> 98;
               case 104 -> 69;
               case 105 -> 255;
               case 106 -> 113;
               case 107 -> 119;
               case 108 -> 2;
               case 109 -> 58;
               case 110 -> 74;
               case 111 -> 39;
               case 112 -> 173;
               case 113 -> 172;
               case 114 -> 220;
               case 115 -> 128;
               case 116 -> 216;
               case 117 -> 159;
               case 118 -> 29;
               case 119 -> 105;
               case 120 -> 143;
               case 121 -> 252;
               case 122 -> 167;
               case 123 -> 163;
               case 124 -> 194;
               case 125 -> 123;
               case 126 -> 72;
               case 127 -> 103;
               case 128 -> 117;
               case 129 -> 158;
               case 130 -> 33;
               case 131 -> 157;
               case 132 -> 208;
               case 133 -> 59;
               case 134 -> 221;
               case 135 -> 52;
               case 136 -> 242;
               case 137 -> 211;
               case 138 -> 174;
               case 139 -> 237;
               case 140 -> 124;
               case 141 -> 246;
               case 142 -> 190;
               case 143 -> 160;
               case 144 -> 231;
               case 145 -> 210;
               case 146 -> 49;
               case 147 -> 77;
               case 148 -> 12;
               case 149 -> 235;
               case 150 -> 188;
               case 151 -> 214;
               case 152 -> 34;
               case 153 -> 182;
               case 154 -> 147;
               case 155 -> 203;
               case 156 -> 4;
               case 157 -> 234;
               case 158 -> 154;
               case 159 -> 139;
               case 160 -> 228;
               case 161 -> 120;
               case 162 -> 196;
               case 163 -> 48;
               case 164 -> 232;
               case 165 -> 209;
               case 166 -> 6;
               case 167 -> 122;
               case 168 -> 114;
               case 169 -> 13;
               case 170 -> 90;
               case 171 -> 25;
               case 172 -> 0;
               case 173 -> 9;
               case 174 -> 239;
               case 175 -> 23;
               case 176 -> 125;
               case 177 -> 189;
               case 178 -> 43;
               case 179 -> 186;
               case 180 -> 26;
               case 181 -> 83;
               case 182 -> 155;
               case 183 -> 146;
               case 184 -> 134;
               case 185 -> 170;
               case 186 -> 251;
               case 187 -> 5;
               case 188 -> 115;
               case 189 -> 75;
               case 190 -> 3;
               case 191 -> 80;
               case 192 -> 238;
               case 193 -> 240;
               case 194 -> 126;
               case 195 -> 22;
               case 196 -> 8;
               case 197 -> 175;
               case 198 -> 179;
               case 199 -> 131;
               case 200 -> 40;
               case 201 -> 51;
               case 202 -> 199;
               case 203 -> 101;
               case 204 -> 87;
               case 205 -> 140;
               case 206 -> 81;
               case 207 -> 212;
               case 208 -> 217;
               case 209 -> 45;
               case 210 -> 148;
               case 211 -> 166;
               case 212 -> 89;
               case 213 -> 176;
               case 214 -> 55;
               case 215 -> 202;
               case 216 -> 19;
               case 217 -> 44;
               case 218 -> 192;
               case 219 -> 63;
               case 220 -> 106;
               case 221 -> 60;
               case 222 -> 21;
               case 223 -> 32;
               case 224 -> 177;
               case 225 -> 88;
               case 226 -> 145;
               case 227 -> 71;
               case 228 -> 249;
               case 229 -> 137;
               case 230 -> 121;
               case 231 -> 153;
               case 232 -> 181;
               case 233 -> 36;
               case 234 -> 92;
               case 235 -> 104;
               case 236 -> 142;
               case 237 -> 61;
               case 238 -> 76;
               case 239 -> 219;
               case 240 -> 67;
               case 241 -> 218;
               case 242 -> 109;
               case 243 -> 38;
               case 244 -> 24;
               case 245 -> 66;
               case 246 -> 150;
               case 247 -> 180;
               case 248 -> 156;
               case 249 -> 183;
               case 250 -> 53;
               case 251 -> 27;
               case 252 -> 57;
               case 253 -> 94;
               case 254 -> 207;
               default -> 254;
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
