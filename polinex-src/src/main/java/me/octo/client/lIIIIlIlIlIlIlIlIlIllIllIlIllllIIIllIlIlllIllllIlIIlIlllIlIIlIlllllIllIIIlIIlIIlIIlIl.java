package me.octo.client;

import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.vertex.PoseStack;
import kotlin.NoWhenBranchMatchedException;
import net.minecraft.client.Camera;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import org.lwjgl.opengl.GL11C;
import net.minecraft.network.chat.Component;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import me.octo.client.events.impl.IlIIIllIllIIIIIIIIllIIIIIlIlIIIlIllIlllIlIlIlIIIllIlIIIlIIlIlIllIllIIlllIlllIllllIlIl;
import me.octo.client.events.impl.base.EventPriority;
import me.octo.client.events.impl.base.annotations.SubscribeEvent;
import me.octo.client.utils.IIllIIIlIllllIlIlIIIlIIIlIIIlIIllIIllIIlIllIIIIlIlIIllIIllIIllllIlIIllIIIIIIllIllIlll;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.decoration.ArmorStand;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import java.util.Collection;
import java.util.Iterator;
import me.octo.client.utils.lllIlIIllIlIIIIIllllIllIlllllIlIIIIIIlIlIllIIlIIlllIllIlllllIIIIIIlIIIIIlIllllIlllIll;

public final class lIIIIlIlIlIlIlIlIlIllIllIlIllllIIIllIlIlllIllllIlIIlIlllIlIIlIlllllIllIIIlIIlIIlIIlIl
   extends llIllIlIlIlIllIlIlIIIllIIlllIlIllIIlIIllllIIIlIlIIlllIIIlIllllIlIIIllIIIIIIIIIIIlIlIl {
   @NotNull
   public static lIIIIlIlIlIlIlIlIlIllIllIlIllllIIIllIlIlllIllllIlIIlIlllIlIIlIlllllIllIIIlIIlIIlIIlIl.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll lllIlIIIIIllIIIIlllIlllIIIlllIllllIIIlIIlIlIIlllIIIIIlIllIlIlIlllIlIIlllIIlIlIIlllIlI;
   @NotNull
   private final List<IIlIIlIlllllIIlIIIlIIllIIIIIIlIIlIlIIIllIlIlIIIIllllIIIIIIIIlIIIllIlllIlIIllIIllIIIlI> lIIlIlIlIllIlIIIlllIllllIllIIlllllIlIlIIlIIlIIlIIlllIlllIIllIIlllIIIIIlIIIIIlIlllllIl;
   @JvmField
   @NotNull
   public static lIIIIlIlIlIlIlIlIlIllIllIlIllllIIIllIlIlllIllllIlIIlIlllIlIIlIlllllIllIIIlIIlIIlIIlIl lIlIIIlIlIllllIlIIllIIllIIIIllllIIlIIlllIlIIIlIIlIIIlllIlIllIIlIllllIIIlIlIllIIllIlll;
   private static String[] f;
   private static String[] g;

   private lIIIIlIlIlIlIlIlIlIllIllIlIllllIIIllIlIlllIllllIlIIlIlllIlIIlIlllllIllIIIlIIlIIlIIlIl() {
      short var10001 = 19878;
      short var10002 = -317;
      var10002 = 19893;
      short var10003 = 8248;
      IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll var3 = IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll.llIllIllIllllllIllIlIIIlIllIIlIlIllIllIllIIIllIIlIlIIIllllllllIllIlllllIlIIlIlIlllllI;
      short var10004 = 19894;
      short var10005 = -12429;
      IIlIIIIlllIIlIlIIlllllIllllllIIllllIllllIlIlIIllIlIIIIIIIllllIllIIlllIIIIlllIIlllIlll[] var1 = new IIlIIIIlllIIlIlIIlllllIllllllIIllllIllllIlIlIIllIlIIIIIIIllllIllIIlllIIIIlllIIlllIlll[]{
         IIIlIlllIllIIlllIIlIlllIIllllIIIIlIllIIlIIIlIIlIlllIIlllllllIIllllIlllllllIIIIIIlIlII.d(),
         IIIlIlllIllIIlllIIlIlllIIllllIIIIlIllIIlIIIlIIlIlllIIlllllllIIllllIlllllllIIIIIIlIlII.e(),
         IIIlIlllIllIIlllIIlIlllIIllllIIIIlIllIIlIIIlIIlIlllIIlllllllIIllllIlllllllIIIIIIlIlII.f(),
         IIIlIlllIllIIlllIIlIlllIIllllIIIIlIllIIlIIIlIIlIlllIIlllllllIIllllIlllllllIIIIIIlIlII.g(),
         IIIlIlllIllIIlllIIlIlllIIllllIIIIlIllIIlIIIlIIlIlllIIlllllllIIllllIlllllllIIIIIIlIlII.h(),
         IIIlIlllIllIIlllIIlIlllIIllllIIIIlIllIIlIIIlIIlIlllIIlllllllIIllllIlllllllIIIIIIlIlII.i(),
         IIIlIlllIllIIlllIIlIlllIIllllIIIIlIllIIlIIIlIIlIlllIIlllllllIIllllIlllllllIIIIIIlIlII.j(),
         IIIlIlllIllIIlllIIlIlllIIllllIIIIlIllIIlIIIlIIlIlllIIlllllllIIllllIlllllllIIIIIIlIlII.k(),
         IIIlIlllIllIIlllIIlIlllIIllllIIIIlIllIIlIIIlIIlIlllIIlllllllIIllllIlllllllIIIIIIlIlII.l(),
         IIIlIlllIllIIlllIIlIlllIIllllIIIIlIllIIlIIIlIIlIlllIIlllllllIIllllIlllllllIIIIIIlIlII.m(),
         IIIlIlllIllIIlllIIlIlllIIllllIIIIlIllIIlIIIlIIlIlllIIlllllllIIllllIlllllllIIIIIIlIlII.n()
      };
      super("CustomESP", "Custom entity ESP. Use .pn esp to manage entries.", var3, "Misc", var1);
      this.lIIlIlIlIllIlIIIlllIllllIllIIlllllIlIlIIlIIlIIlIIlllIlllIIllIIlllIIIIIlIIIIIlIlllllIl = new ArrayList<>();
   }

   @NotNull
   public final List<IIlIIlIlllllIIlIIIlIIllIIIIIIlIIlIlIIIllIlIlIIIIllllIIIIIIIIlIIIllIlllIlIIllIIllIIIlI> ag() {
      return this.lIIlIlIlIllIlIIIlllIllllIllIIlllllIlIlIIlIIlIIlIIlllIlllIIllIIlllIIIIIlIIIIIlIlllllIl;
   }

   public final void a(
      @NotNull String var1, @Nullable Integer var2, @NotNull IllIIlIIIIlIIIlIlIlllllIIIIlllllIlIllIllIIllIIlllIllllIIIlIIIllIIlIIIIllIlIlIIIlllIll var3
   ) {
      short var10001 = 19884;
      short var10002 = 11403;
      Intrinsics.checkNotNullParameter(var1, "name");
      var10001 = 19844;
      var10002 = -31232;
      Intrinsics.checkNotNullParameter(var3, "matchMode");
      CollectionsKt.removeAll(this.lIIlIlIlIllIlIIIlllIllllIllIIlllllIlIlIIlIIlIIlIIlllIlllIIllIIlllIIIIIlIIIIIlIlllllIl, var4 -> a(var1, var3, var4));
      this.lIIlIlIlIllIlIIIlllIllllIllIIlllllIlIlIIlIIlIIlIIlllIlllIIllIIlllIIIIIlIIIIIlIlllllIl.add(new IIlIIlIlllllIIlIIIlIIllIIIIIIlIIlIlIIIllIlIlIIIIllllIIIIIIIIlIIIllIlllIlIIllIIllIIIlI(var1, var2, var3));
      llIllIIllIlIlIIIIllllIlIIIlIllllIlIIIIIIlIllIIIIIllIIlllIIlIlIlIIlllIIIIIIIllIIllIIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.e();
   }

   public static void a(lIIIIlIlIlIlIlIlIlIllIllIlIllllIIIllIlIlllIllllIlIIlIlllIlIIlIlllllIllIIIlIIlIIlIIlIl var0, String var1, Integer var2, IllIIlIIIIlIIIlIlIlllllIIIIlllllIlIllIllIIllIIlllIllllIIIlIIIllIIlIIIIllIlIlIIIlllIll var3, int var4, Object var5) {
      String var6 = lIIllIlllllllIIlIllIIIIIIllIlIlllIIIIlIIlIllIlllIllIllIlIlllIlIIlIIIlIIIlllIIllllIIIl.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll.l();
      if (var6 == null && (var4 & 2) != 0) {
         var2 = null;
      }
      if ((var4 & (var6 == null ? 4 : 2)) != 0) {
         var3 = IllIIlIIIIlIIIlIlIlllllIIIIlllllIlIllIllIIllIIlllIllllIIIlIIIllIIlIIIIllIlIlIIIlllIll.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl;
      }
      var0.a(var1, var2, var3);
   }

   public final boolean e(@NotNull String var1) {
      Intrinsics.checkNotNullParameter(var1, "name");
      String var2 = lIIllIlllllllIIlIllIIIIIIllIlIlllIIIIlIIlIllIlllIllIllIlIlllIlIIlIIIlIIIlllIIllllIIIl.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll.l();
      int var3 = this.lIIlIlIlIllIlIIIlllIllllIllIIlllllIlIlIIlIIlIIlIIlllIlllIIllIIlllIIIIIlIIIIIlIlllllIl.size();
      CollectionsKt.removeAll(this.lIIlIlIlIllIlIIIlllIllllIllIIlllllIlIlIIlIIlIIlIIlllIlllIIllIIlllIIIIIlIIIIIlIlllllIl, var0 -> a(var1, var0));
      int var4 = this.lIIlIlIlIllIlIIIlllIllllIllIIlllllIlIlIIlIIlIIlIIlllIlllIIllIIlllIIIIIlIIIIIlIlllllIl.size();
      if (var2 != null) {
         return (var4 & 1) != 0;
      }
      boolean var5 = var4 != var3;
      if (var5) {
         llIllIIllIlIlIIIIllllIlIIIlIllllIlIIIIIIlIllIIIIIllIIlllIIlIlIlIIlllIIIIIIIllIIllIIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.e();
      }
      return var5;
   }

   public final void ah() {
      String var1 = lIIllIlllllllIIlIllIIIIIIllIlIlllIIIIlIIlIllIlllIllIllIlIlllIlIIlIIIlIIIlllIIllllIIIl.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll.l();
      List<IIlIIlIlllllIIlIIIlIIllIIIIIIlIIlIlIIIllIlIlIIIIllllIIIIIIIIlIIIllIlllIlIIllIIllIIIlI> var2 = this.lIIlIlIlIllIlIIIlllIllllIllIIlllllIlIlIIlIIlIIlIIlllIlllIIllIIlllIIIIIlIIIIIlIlllllIl;
      if (var1 == null) {
         if (var2.isEmpty()) {
            return;
         }
         var2 = this.lIIlIlIlIllIlIIIlllIllllIllIIlllllIlIlIIlIIlIIlIIlllIlllIIllIIlllIIIIIlIIIIIlIlllllIl;
      }
      var2.clear();
      llIllIIllIlIlIIIIllllIlIIIlIllllIlIIIIIIlIllIIIIIllIIlllIIlIlIlIIlllIIIIIIIllIIllIIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.e();
   }

   public void aC() {
      super.aC();
      IIlIlIIIIlIllllIIllIlIllIIllIlllIIIIIllIIIllllllIllIIllIIIlIIIlllllIIIIIlIIllllllIIII.a();
   }

   private final boolean a(String var1, String var2) {
      return StringsKt.contains(
         IIllIIIlIllllIlIlIIIlIIIlIIIlIIllIIllIIlIllIIIIlIlIIllIIllIIllllIlIIllIIIIIIllIllIlll.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI
            .a(var1),
         IIllIIIlIllllIlIlIIIlIIIlIIIlIIllIIllIIlIllIIIIlIlIIllIIllIIllllIlIIllIIIIIIllIllIlll.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI
            .a(var2),
         true
      );
   }

   private final Pair<IIlIIlIlllllIIlIIIlIIllIIIIIIlIIlIlIIIllIlIlIIIIllllIIIIIIIIlIIIllIlllIlIIllIIllIIIlI, ArmorStand> a(Entity var1) {
      String var2 = lIIllIlllllllIIlIllIIIIIIllIlIlllIIIIlIIlIllIlllIllIllIlIlllIlIIlIIIlIIIlllIIllllIIIl.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll.l();
      IIllIIIlIllllIlIlIIIlIIIlIIIlIIllIIllIIlIllIIIIlIlIIllIIllIIllllIlIIllIIIIIIllIllIlll var10000 = IIllIIIlIllllIlIlIIIlIIIlIIIlIIllIIllIIlIllIIIIlIlIIllIIllIIllllIlIIllIIIIIIllIllIlll.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI;
      String var10001 = var1.getName().getString();
      Intrinsics.checkNotNullExpressionValue(var10001, "getString(...)");
      String var3 = var10000.a(var10001);
      String var4 = null;
      if (var2 == null) {
         Component var10002 = var1.getCustomName();
         if (var10002 != null) {
            String var10003 = var10002.getString();
            if (var10003 != null) {
               var4 = IIllIIIlIllllIlIlIIIlIIIlIIIlIIllIIllIIlIllIIIIlIlIIllIIllIIllllIlIIllIIIIIIllIllIlll.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.a(var10003);
            }
         }
      }

      for (Object var10004 : this.lIIlIlIlIllIlIIIlllIllllIllIIlllllIlIlIIlIIlIIlIIlllIlllIIllIIlllIIIIIlIIIIIlIlllllIl) {
         while (true) {
            IIlIIlIlllllIIlIIIlIIllIIIIIIlIIlIlIIIllIlIlIIIIllllIIIIIIIIlIIIllIlllIlIIllIIllIIIlI var6 = (IIlIIlIlllllIIlIIIlIIllIIIIIIlIIlIlIIIllIlIlIIIIllllIIIIIIIIlIIIllIlllIlIIllIIllIIIlI)var10004;
            IllIIlIIIIlIIIlIlIlllllIIIIlllllIlIllIllIIllIIlllIllllIIIlIIIllIIlIIIIllIlIlIIIlllIll var10005 = var6.c();
            int var10006 = IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl[var10005.ordinal()];
            switch (var2 == null ? var10006 : 1) {
               case 1:
                  if (var2 == null ? this.a(var3, var6.a()) : var10006 != 0) {
                     Pair<IIlIIlIlllllIIlIIIlIIllIIIIIIlIIlIlIIIllIlIlIIIIllllIIIIIIIIlIIIllIlllIlIIllIIllIIIlI, ArmorStand> var10007 = kotlin.TuplesKt.to(var6, null);
                     if (var2 == null) {
                        return var10007;
                     }
                     var10004 = var10007;
                     continue;
                  }
                  break;
               case 2:
                  if (this.a(var3, var6.a())) {
                     return kotlin.TuplesKt.to(var6, null);
                  }
                  if (var4 != null && this.a(var4, var6.a())) {
                     return kotlin.TuplesKt.to(var6, null);
                  }
                  break;
               default:
                  throw new NoWhenBranchMatchedException();
            }
            break;
         }
      }

      Iterable<IIlIIlIlllllIIlIIIlIIllIIIIIIlIIlIlIIIllIlIlIIIIllllIIIIIIIIlIIIllIlllIlIIllIIllIIIlI> var6 = this.lIIlIlIlIllIlIIIlllIllllIllIIlllllIlIlIIlIIlIIlIIlllIlllIIllIIlllIIIIIlIIIIIlIlllllIl;
      Collection<IIlIIlIlllllIIlIIIlIIllIIIIIIlIIlIlIIIllIlIlIIIIllllIIIIIIIIlIIIllIlllIlIIllIIllIIIlI> var9 = new ArrayList<>();
      for (IIlIIlIlllllIIlIIIlIIllIIIIIIlIIlIlIIIllIlIlIIIIllllIIIIIIIIlIIIllIlllIlIIllIIllIIIlI var13 : var6) {
         if (var13.c() == IllIIlIIIIlIIIlIlIlllllIIIIlllllIlIllIllIIllIIlllIllllIIIlIIIllIIlIIIIllIlIlIIIlllIll.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl) {
            var9.add(var13);
            if (var2 != null) {
               break;
            }
         }
      }
      List<IIlIIlIlllllIIlIIIlIIllIIIIIIlIIlIlIIIllIlIlIIIIllllIIIIIIIIlIIIllIlllIlIIllIIllIIIlI> var5 = (List<IIlIIlIlllllIIlIIIlIIllIIIIIIlIIlIlIIIllIlIlIIIIllllIIIIIIIIlIIIllIlllIlIIllIIllIIIlI>)var9;
      if (var5.isEmpty()) {
         return null;
      }
      ClientLevel var14 = this.ap().level;
      if (var14 == null) {
         return null;
      }
      AABB var7 = var1.getBoundingBox().inflate(0.5, 3.0, 0.5);
      Intrinsics.checkNotNullExpressionValue(var7, "inflate(...)");
      Function1<ArmorStand, Boolean> var10008 = lIIIIlIlIlIlIlIlIlIllIllIlIllllIIIllIlIlllIllllIlIIlIlllIlIIlIlllllIllIIIlIIlIIlIIlIl::a;
      Iterator<?> var8 = var14.getEntitiesOfClass(ArmorStand.class, var7, (java.util.function.Predicate<Object>)(var0 -> a(var10008, var0))).iterator();
      while (var8.hasNext()) {
         Object var10009 = var8.next();
         Intrinsics.checkNotNullExpressionValue(var10009, "next(...)");
         ArmorStand var15 = (ArmorStand)var10009;
         IIllIIIlIllllIlIlIIIlIIIlIIIlIIllIIllIIlIllIIIIlIlIIllIIllIIllllIlIIllIIIIIIllIllIlll var10010 = IIllIIIlIllllIlIlIIIlIIIlIIIlIIllIIllIIlIllIIIIlIlIIllIIllIIllllIlIIllIIIIIIllIllIlll.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI;
         Component var10011 = var15.getCustomName();
         String var10012 = var2 == null && var10011 != null ? var10011.getString() : null;
         if (var10012 == null) {
            if (var2 == null) {
               var10011 = var15.getName();
            }
            var10012 = var10011.getString();
            Intrinsics.checkNotNullExpressionValue(var10012, "getString(...)");
         }
         String var10 = var10010.a(var10012);
         Iterator<?> var11 = var5.iterator();
         boolean var10013 = false;
         while (var10013 || var11.hasNext()) {
            Object var10014 = var11.next();
            IIlIIlIlllllIIlIIIlIIllIIIIIIlIIlIlIIIllIlIlIIIIllllIIIIIIIIlIIIllIlllIlIIllIIllIIIlI var12 = (IIlIIlIlllllIIlIIIlIIllIIIIIIlIIlIlIIIllIlIlIIIIllllIIIIIIIIlIIIllIlllIlIIllIIllIIIlI)var10014;
            boolean var10015 = this.a(var10, var12.a());
            if (var2 != null) {
               if (!var10015) {
                  break;
               }
               var10013 = true;
               continue;
            }
            if (var10015) {
               return kotlin.TuplesKt.to(var12, var15);
            }
         }
      }
      return null;
   }

   @SubscribeEvent(
      priority = EventPriority.HIGH
   )
   public final void a(@NotNull IlIIIllIllIIIIIIIIllIIIIIlIlIIIlIllIlllIlIlIlIIIllIlIIIlIIlIlIllIllIIlllIlllIllllIlIl var1) {
      String var2 = lIIllIlllllllIIlIllIIIIIIllIlIlllIIIIlIIlIllIlllIllIllIlIlllIlIIlIIIlIIIlllIIllllIIIl.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll.l();
      Intrinsics.checkNotNullParameter(var1, "event");
      if (var2 == null && this.lIIlIlIlIllIlIIIlllIllllIllIIlllllIlIlIIlIIlIIlIIlllIlllIIllIIlllIIIIIlIIIIIlIlllllIl.isEmpty()) {
         return;
      }
      ClientLevel var3 = this.ap().level;
      if (var3 == null || var2 != null) {
         return;
      }
      LocalPlayer var4 = this.ap().player;
      if (var4 == null) {
         return;
      }
      String var5 = IIIlIlllIllIIlllIIlIlllIIllllIIIIlIllIIlIIIlIIlIlllIIlllllllIIllllIlllllllIIIIIIlIlII.e().B();
      boolean var6 = IIIlIlllIllIIlllIIlIlllIIllllIIIIlIllIIlIIIlIIlIlllIIlllllllIIllllIlllllllIIIIIIlIlII.d().c("Box");
      boolean var7 = IIIlIlllIllIIlllIIlIlllIIllllIIIIlIllIIlIIIlIIlIlllIIlllllllIIllllIlllllllIIIIIIlIlII.f().ae();
      double var10000 = IIIlIlllIllIIlllIIlIlllIIllllIIIIlIllIIlIIIlIIlIlllIIlllllllIIllllIlllllllIIIIIIlIlII.h().M();
      double var8 = var10000 * var10000;
      float var10 = var1.m();
      float var11 = IIIlIlllIllIIlllIIlIlllIIllllIIIIlIllIIlIIIlIIlIlllIIlllllllIIllllIlllllllIIIIIIlIlII.i().n();
      float var12 = IIIlIlllIllIIlllIIlIlllIIllllIIIIlIllIIlIIIlIIlIlllIIlllllllIIllllIlllllllIIIIIIlIlII.j().n();
      float var13 = IIIlIlllIllIIlllIIlIlllIIllllIIIIlIllIIlIIIlIIlIlllIIlllllllIIllllIlllllllIIIIIIlIlII.k().n();
      int var14 = kotlin.ranges.RangesKt.coerceIn((int)(IIIlIlllIllIIlllIIlIlllIIllllIIIIlIllIIlIIIlIIlIlllIIlllllllIIllllIlllllllIIIIIIlIlII.l().n() * 255.0F), 0, 255);
      Iterator<?> var15 = var3.entitiesForRendering().iterator();
      while (var15.hasNext()) {
         Object var10001 = var15.next();
         Intrinsics.checkNotNullExpressionValue(var10001, "next(...)");
         Entity var16 = (Entity)var10001;
         if (Intrinsics.areEqual(var16, var4) || !var16.isAlive() || var16 instanceof ArmorStand || var16.distanceToSqr(var4) > var8) {
            continue;
         }
         Pair<IIlIIlIlllllIIlIIIlIIllIIIIIIlIIlIlIIIllIlIlIIIIllllIIIIIIIIlIIIllIlllIlIIllIIllIIIlI, ArmorStand> var17 = this.a(var16);
         if (var17 == null) {
            continue;
         }
         IIlIIlIlllllIIlIIIlIIllIIIIIIlIIlIlIIIllIlIlIIIIllllIIIIIIIIlIIIllIlllIlIIllIIllIIIlI var18 = var17.getFirst();
         IIlIlIIIIlIllllIIllIlIllIIllIlllIIIIIllIIIllllllIllIIllIIIlIIIlllllIIIIIlIIllllllIIII.a(var16);
         ArmorStand var10002 = var17.getSecond();
         if (var10002 != null) {
            IIlIlIIIIlIllllIIllIlIllIIllIlllIIIIIllIIIllllllIllIIllIIIlIIIlllllIIIIIlIIllllllIIII.a(var10002);
         }
         Integer var10003 = var18.b();
         int var19 = (var10003 != null ? var10003.intValue() : IIIlIlllIllIIlllIIlIlllIIllllIIIIlIllIIlIIIlIIlIlllIIlllllllIIllllIlllllllIIIIIIlIlII.g().j()) & 16777215;
         llllllIllIlllIllIllllIIllIlllIIIlIIIlllIIllIIIIllIIlllIIlIlIllIllIIIlIllIIIIllIIlIIll var20 = new llllllIllIlllIllIllllIIllIlllIIIlIIIlllIIllIIIIllIIlllIIlIlIllIllIIIlIllIIIIllIIlIIll(-16777216 | var19);
         llllllIllIlllIllIllllIIllIlllIIIlIIIlllIIllIIIIllIIlllIIlIlIllIllIIIlIllIIIIllIIlIIll var21 = var14 > 0 ? new llllllIllIlllIllIllllIIllIlllIIIlIIIlllIIllIIIIllIIlllIIlIlIllIllIIIlIllIIIIllIIlIIll(var14 << 24 | var19) : null;
         if (var6 && var7) {
            IIIIIlIlIIlIIllllllIlllllIlIlIIIIIIIIlIlllllIlIIlIlIIlIIIIIIIlllIIIlllIIIlllllIlIIlII.a(var16, null, 0.0F, null, 0.0F, 0.0F, false, null, 0.0F, 0.0F, false, true, 2046, null);
         }
         if (var6) {
            Vec3 var22 = var16.getPosition(var10);
            Intrinsics.checkNotNullExpressionValue(var22, "getPosition(...)");
            AABB var23 = var16.getBoundingBox().move(var22.x - var16.getX(), var22.y - var16.getY(), var22.z - var16.getZ());
            Intrinsics.checkNotNullExpressionValue(var23, "move(...)");
            switch (var5) {
               case "Outline":
                  IIIIIlIllIlllIlllIIIIlIIIIlIllllIIllIIIIIlllIllIllllIIllllIllllllIIIIIlIlIlIIlIlIIIll.a(var23, null, var20, var11, null, null, 0.0F, false, 0.0F, 498, null);
                  break;
               case "Glow":
                  IIIIIlIllIlllIlllIIIIlIIIIlIllllIIllIIIIIlllIllIllllIIllllIllllllIIIIIlIlIlIIlIlIIIll.a(var23, null, null, 0.0F, null, var20, var12, false, var13, 158, null);
                  break;
               case "Glow Outline":
                  IIIIIlIllIlllIlllIIIIlIIIIlIllllIIllIIIIIlllIllIllllIIllllIllllllIIIIIlIlIlIIlIlIIIll.a(var23, null, var20, var11, null, var20, var12, false, var13, 146, null);
                  break;
               case "Filled":
                  IIIIIlIllIlllIlllIIIIlIIIIlIllllIIllIIIIIlllIllIllllIIllllIllllllIIIIIlIlIlIIlIlIIIll.a(var23, var21, null, 0.0F, null, null, 0.0F, false, 0.0F, 508, null);
                  break;
               case "Filled + Outline":
                  IIIIIlIllIlllIlllIIIIlIIIIlIllllIIllIIIIIlllIllIllllIIllllIllllllIIIIIlIlIlIIlIlIIIll.a(var23, var21, var20, var11, null, null, 0.0F, false, 0.0F, 496, null);
                  break;
               default:
                  IIIIIlIllIlllIlllIIIIlIIIIlIllllIIllIIIIIlllIllIllllIIllllIllllllIIIIIlIlIlIIlIlIIIll.a(var23, null, var20, var11, null, null, 0.0F, false, 0.0F, 498, null);
            }
         } else {
            llllllIllIlllIllIllllIIllIlllIIIlIIIlllIIllIIIIllIIlllIIlIlIllIllIIIlIllIIIIllIIlIIll var22 = var21 != null ? var21 : var20;
            switch (var5) {
               case "Outline":
                  IIIIIlIlIIlIIllllllIlllllIlIlIIIIIIIIlIlllllIlIIlIlIIlIIIIIIIlllIIIlllIIIlllllIlIIlII.a(var16, var20, var11, null, 0.0F, 0.0F, false, null, 0.0F, 0.0F, false, var7, 2040, null);
                  break;
               case "Glow":
                  IIIIIlIlIIlIIllllllIlllllIlIlIIIIIIIIlIlllllIlIIlIlIIlIIIIIIIlllIIIlllIIIlllllIlIIlII.a(var16, null, 0.0F, var20, var12, var13, false, null, 0.0F, 0.0F, false, var7, 1990, null);
                  break;
               case "Glow Outline":
                  IIIIIlIlIIlIIllllllIlllllIlIlIIIIIIIIlIlllllIlIIlIlIIlIIIIIIIlllIIIlllIIIlllllIlIIlII.a(var16, var20, var11, var20, var12, var13, false, null, 0.0F, 0.0F, false, var7, 1984, null);
                  break;
               case "Filled":
                  IIIIIlIlIIlIIllllllIlllllIlIlIIIIIIIIlIlllllIlIIlIlIIlIIIIIIIlllIIIlllIIIlllllIlIIlII.a(var16, null, 0.0F, var22, var12, var13, false, null, 0.0F, 0.0F, false, var7, 1926, null);
                  break;
               case "Filled + Outline":
                  IIIIIlIlIIlIIllllllIlllllIlIlIIIIIIIIlIlllllIlIIlIlIIlIIIIIIIlllIIIlllIIIlllllIlIIlII.a(var16, var20, var11, var22, var12, var13, false, null, 0.0F, 0.0F, false, var7, 1920, null);
                  break;
               default:
                  IIIIIlIlIIlIIllllllIlllllIlIlIIIIIIIIlIlllllIlIIlIlIIlIIIIIIIlllIIIlllIIIlllllIlIIlII.a(var16, null, 0.0F, null, 0.0F, 0.0F, false, null, 0.0F, 0.0F, false, var7, 2046, null);
            }
         }
         if (!IIIlIlllIllIIlllIIlIlllIIllllIIIIlIllIIlIIIlIIlIlllIIlllllllIIllllIlllllllIIIIIIlIlII.m().ae()) {
            continue;
         }
         Vec3 var22 = var16.getPosition(var10);
         Intrinsics.checkNotNullExpressionValue(var22, "getPosition(...)");
         Vec3 var23 = new Vec3(var22.x, var22.y + (double)var16.getBbHeight() * 0.5, var22.z);
         int var24 = -16777216 | var19;
         float var25 = IIIlIlllIllIIlllIIlIlllIIllllIIIIlIllIIlIIIlIIlIlllIIlllllllIIllllIlllllllIIIIIIlIlII.n().n();
         PoseStack var26 = var1.k();
         RenderTarget var27 = me.octo.client.utils.lIlIIIlIlIllllllIllllIIIIllIlllIIllIlllIlIIllIlllllllIllIIIIlIIIIIIIIllllIIIlllIlIlII.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII.getMainRenderTarget();
         Intrinsics.checkNotNullExpressionValue(var27, "getMainRenderTarget(...)");
         IIllIlIllIllllIIllllllIIlIlIIIlllIlIIllIllIllIIlIIIlIlIIIllIIIllllIlIIIIllllIIlIlIlIl var28 = IIllIlIllIllllIIllllllIIlIlIIIlllIlIIllIllIllIIlIIIlIlIIIllIIIllllIlIIIIllllIIlIlIlIl.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII;
         Camera var29 = me.octo.client.utils.lIlIIIlIlIllllllIllllIIIIllIlllIIllIlllIlIIllIlllllllIllIIIIlIIIIIIIIllllIIIlllIlIlII.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII.gameRenderer.getMainCamera();
         Intrinsics.checkNotNullExpressionValue(var29, "getMainCamera(...)");
         GL11C.glEnable(2848);
         IIllIlllIlIIllIlIIIlllIIIIIIllllllIIlIIIIlllIIIllllIIIIIIIlIllIllIIIIllIIIlIllIlIIIlI var31 = IIllIlllIlIIllIlIIIlllIIIIIIllllllIIlIIIIlllIIIllllIIIIIIIlIllIllIIIIllIIIlIllIlIIIlI.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.b(var27, var26, var29);
         try {
            switch (lllIIIlIIIlllllIllIIIllllIlIlIIIIllIIlIIIlIlIIlIllIlllIIllIlIlIIlllIIIlIlIIIIIlllllll$llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl[var28.ordinal()]) {
               case 1: {
                  IIllIlIllIllllIIllllllIIlIlIIIlllIlIIllIllIllIIlIIIlIlIIIllIIIllllIlIIIIllllIIlIlIlIl var35 = IIllIlIllIllllIIllllllIIlIlIIIlllIlIIllIllIllIIlIIIlIlIIIllIIIllllIlIIIIllllIIlIlIlIl.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII;
                  IIllIlIllIllllIIllllllIIlIlIIIlllIlIIllIllIllIIlIIIlIlIIIllIIIllllIlIIIIllllIIlIlIlIl var37 = var31.d();
                  var31.a(var35);
                  try {
                     lllIIIlIIIlllllIllIIIllllIlIlIIIIllIIlIIIlIlIIlIllIlllIIllIlIlIIlllIIIlIlIIIIIlllllll.a(var31, 0.0F, 0.0F, 0.9F, var23, var24, var25);
                  } finally {
                     var31.a(var37);
                  }
                  break;
               }
               case 2: {
                  IIllIlIllIllllIIllllllIIlIlIIIlllIlIIllIllIllIIlIIIlIlIIIllIIIllllIlIIIIllllIIlIlIlIl var35 = IIllIlIllIllllIIllllllIIlIlIIIlllIlIIllIllIllIIlIIIlIlIIIllIIIllllIlIIIIllllIIlIlIlIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl;
                  IIllIlIllIllllIIllllllIIlIlIIIlllIlIIllIllIllIIlIIIlIlIIIllIIIllllIlIIIIllllIIlIlIlIl var37 = var31.d();
                  var31.a(var35);
                  try {
                     lllIIIlIIIlllllIllIIIllllIlIlIIIIllIIlIIIlIlIIlIllIlllIIllIlIlIIlllIIIlIlIIIIIlllllll.a(var31, 0.0F, 0.0F, 0.9F, var23, var24, var25);
                  } finally {
                     var31.a(var37);
                  }
                  break;
               }
               default:
                  throw new NoWhenBranchMatchedException();
            }
         } finally {
            var31.f();
            GL11C.glDisable(2848);
         }
      }
   }

   public void a(@NotNull llIlIIlllIllIllIlIIllllIIllIIlIIIlIlIIllIlIllIlIIllIlIlIlIIIlIIIllIlIIlIIlIllIlIIllll var1) {
      Intrinsics.checkNotNullParameter(var1, "data");
      super.a(var1);
      Iterable<IIlIIlIlllllIIlIIIlIIllIIIIIIlIIlIlIIIllIlIlIIIIllllIIIIIIIIlIIIllIlllIlIIllIIllIIIlI> var4 = this.lIIlIlIlIllIlIIIlllIllllIllIIlllllIlIlIIlIIlIIlIIlllIlllIIllIIlllIIIIIlIIIIIlIlllllIl;
      String var2 = lIIllIlllllllIIlIllIIIIIIllIlIlllIIIIlIIlIllIlllIllIllIlIlllIlIIlIIIlIIIlllIIllllIIIl.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll.l();
      Collection<llIlIIlllIllIllIlIIllllIIllIIlIIIlIlIIllIlIllIlIIllIlIlIlIIIlIIIllIlIIlIIlIllIlIIllll> var7 = new ArrayList<>(CollectionsKt.collectionSizeOrDefault(var4, 10));
      for (IIlIIlIlllllIIlIIIlIIllIIIIIIlIIlIlIIIllIlIlIIIIllllIIIIIIIIlIIIllIlllIlIIllIIllIIIlI var11 : var4) {
         if (var2 != null) {
            break;
         }
         llIlIIlllIllIllIlIIllllIIllIIlIIIlIlIIllIlIllIlIIllIlIlIlIIIlIIIllIlIIlIIlIllIlIIllll var13 = new llIlIIlllIllIllIlIIllllIIllIIlIIIlIlIIllIlIllIlIIllIlIlIlIIIlIIIllIlIIlIIlIllIlIIllll();
         var13.a("name", (Object)var11.a());
         var13.a("hasColor", (Object)Boolean.valueOf(var11.b() != null));
         if (var11.b() != null) {
            var13.a("color", (Object)var11.b());
         }
         var13.a("mode", (Object)var11.c().name());
         var7.add(var13);
      }
      List<llIlIIlllIllIllIlIIllllIIllIIlIIIlIlIIllIlIllIlIIllIlIlIlIIIlIIIllIlIIlIIlIllIlIIllll> var3 = (List<llIlIIlllIllIllIlIIllllIIllIIlIIIlIlIIllIlIllIlIIllIlIlIlIIIlIIIllIlIIlIIlIllIlIIllll>)var7;
      var1.a("esp_entries", var3);
      if (lllIlIIllIlIIIIIllllIllIlllllIlIIIIIIlIlIllIIlIIlllIllIlllllIIIIIIlIIIIIlIllllIlllIll.f() == null) {
         lIIllIlllllllIIlIllIIIIIIllIlIlllIIIIlIIlIllIlllIllIllIlIlllIlIIlIIIlIIIlllIIllllIIIl.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll.b("BVyFE");
      }
   }

   public void b(@NotNull llIlIIlllIllIllIlIIllllIIllIIlIIIlIlIIllIlIllIlIIllIlIlIlIIIlIIIllIlIIlIIlIllIlIIllll var1) {
      Intrinsics.checkNotNullParameter(var1, "data");
      super.b(var1);
      String var2 = lIIllIlllllllIIlIllIIIIIIllIlIlllIIIIlIIlIllIlllIllIllIlIlllIlIIlIIIlIIIlllIIllllIIIl.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll.l();
      this.lIIlIlIlIllIlIIIlllIllllIllIIlllllIlIlIIlIIlIIlIIlllIlllIIllIIlllIIIIIlIIIIIlIlllllIl.clear();
      for (llIlIIlllIllIllIlIIllllIIllIIlIIIlIlIIllIlIllIlIIllIlIlIlIIIlIIIllIlIIlIIlIllIlIIllll var4 : var1.b("esp_entries")) {
         String var5 = llIlIIlllIllIllIlIIllllIIllIIlIIIlIlIIllIlIllIlIIllIlIlIlIIIlIIIllIlIIlIIlIllIlIIllll.a(var4, "name", (String)null, 2, null);
         boolean var6 = var4.a("hasColor", true);
         Integer var7;
         if (var2 == null && !var6) {
            var7 = null;
         } else {
            var7 = var2 == null ? var4.a("color", IIIlIlllIllIIlllIIlIlllIIllllIIIIlIllIIlIIIlIIlIlllIIlllllllIIllllIlllllllIIIIIIlIlII.g().j()) : (var6 ? 1 : 0);
         }
         IllIIlIIIIlIIIlIlIlllllIIIIlllllIlIllIllIIllIIlllIllllIIIlIIIllIIlIIIIllIlIlIIIlllIll var8;
         try {
            var8 = IllIIlIIIIlIIIlIlIlllllIIIIlllllIlIllIllIIllIIlllIllllIIIlIIIllIIlIIIIllIlIlIIIlllIll.a(var4.a("mode", "NAME"));
         } catch (Exception var10) {
            var8 = IllIIlIIIIlIIIlIlIlllllIIIIlllllIlIllIllIIllIIlllIllllIIIlIIIllIIlIIIIllIlIlIIIlllIll.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl;
         }
         if (((CharSequence)var5).length() > 0) {
            this.lIIlIlIlIllIlIIIlllIllllIllIIlllllIlIlIIlIIlIIlIIlllIlllIIllIIlllIIIIIlIIIIIlIlllllIl.add(new IIlIIlIlllllIIlIIIlIIllIIIIIIlIIlIlIIIllIlIlIIIIllllIIIIIIIIlIIIllIlllIlIIllIIllIIIlI(var5, var7, var8));
            if (var2 != null) {
               break;
            }
         }
      }
   }

   private static final boolean a(
      String param0,
      IllIIlIIIIlIIIlIlIlllllIIIIlllllIlIllIllIIllIIlllIllllIIIlIIIllIIlIIIIllIlIlIIIlllIll param1,
      IIlIIlIlllllIIlIIIlIIllIIIIIIlIIlIlIIIllIlIlIIIIllllIIIIIIIIlIIIllIlllIlIIllIIllIIIlI param2
   ) {
      String var3 = me.octo.client.lIIllIlllllllIIlIllIIIIIIllIlIlllIIIIlIIlIllIlllIllIllIlIlllIlIIlIIIlIIIlllIIllllIIIl.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll.l();
      kotlin.jvm.internal.Intrinsics.checkNotNullParameter(param2, "it");
      if (var3 == null && !kotlin.text.StringsKt.equals(param2.a(), param0, true)) {
         return false;
      }
      return param2.c() == param1;
   }

   private static final boolean a(String var0, IIlIIlIlllllIIlIIIlIIllIIIIIIlIIlIlIIIllIlIlIIIIllllIIIIIIIIlIIIllIlllIlIIllIIllIIIlI var1) {
      short var10001 = 19888;
      short var10002 = 32143;
      Intrinsics.checkNotNullParameter(var1, "it");
      return StringsKt.equals(var1.a(), var0, true);
   }

   private static final boolean a(ArmorStand var0) {
      short var10001 = 19873;
      short var10002 = -15348;
      Intrinsics.checkNotNullParameter(var0, "it");
      return true;
   }

   private static final boolean a(Function1 var0, Object var1) {
      return (Boolean)var0.invoke(var1);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static {
      char[] var20 = null; // PX-FIX
   pxClinit: {
      String[] var5 = new String[41];
      int var3 = 0;
      String var2 = "äv<¶\u001cRu«»5z\u000eü`y¬!\u0080ür:ÜØ\u0018\u0080\u008a\u0002Wò\u0004Æ\u0088]\u0007\f\u0086åëI6â¥¾ÕÍEû\töõ\u009f+\u0001¬¬6®\u0007Ä¯SxyÞE\b\u0017\u008aíeOµO\u0015\u0004}ñ\u0012ã\u0004Ý\u0098l\u0001\u0010øÆù{*\u0018åZ\u0017ÇòÒ\u008d\u0012D\u0006\u0010\u0007I\u001b;g¼NdK\u0094\u0002À©À\u008a¿\b0ö\têÓDÜ+\u0007\u009f¥89\u0014öè\füUF\u0006êHGëÙ÷\u008e_\u0004\u0001Ý÷©\u0004X;\u008eq\u0006\u0084ûkmiv\t\u0091m\u009dp£·<\u0003Ã\u0002¢Ñ\u0004$\u008c]=\u0004¢\u0012Ú_1º\u0084\u0016\u00050iï¸1³Öx¹\u009e\u0014\"&i>ÍÛ\u0013À\u009cv\u0096Î_¾ÔóªµÑ\u0012OjÜ³3\u0083\u0081\n\u000b\u0089Èèp±\u000b\u0019³\u0083\u000eëE\u008bIdi\u0081\u000e\u0004\u00adf\u0015Â·\u0080\u0094µ\u0000)\u0083¾ù\u0010ós\u0085|´T4y\u00047ë´\u0094N-n\u0004=\u008ftç\u0004¿¹Jê\tT»HðÖ\u0094\u0092g\u0016\u0005z[5¼µ\u0006#§\u009fæ÷\u0007\u0005bãù\u0090\u0002\u0005Wò\u0090\u0089\u0001\t\u007ft-\tz«\u0007\u0080¤\u0010\n#§Çá\u008f\u009c¨8\u0099\u0017\u00191kÓ)\u0018çz\u001añXíc\u009b,\u001c\u0012Å\u0086n½ç\u0084\u009fïLbº\u000f\u008c\u0012QdÌ2\u0082\u00958\u0085CïzÏ¹¦dQPÒ\f\u001eÌ\u001a5a.6'÷nKl\u00033\r\r";
      int var4 = "äv<¶\u001cRu«»5z\u000eü`y¬!\u0080ür:ÜØ\u0018\u0080\u008a\u0002Wò\u0004Æ\u0088]\u0007\f\u0086åëI6â¥¾ÕÍEû\töõ\u009f+\u0001¬¬6®\u0007Ä¯SxyÞE\b\u0017\u008aíeOµO\u0015\u0004}ñ\u0012ã\u0004Ý\u0098l\u0001\u0010øÆù{*\u0018åZ\u0017ÇòÒ\u008d\u0012D\u0006\u0010\u0007I\u001b;g¼NdK\u0094\u0002À©À\u008a¿\b0ö\têÓDÜ+\u0007\u009f¥89\u0014öè\füUF\u0006êHGëÙ÷\u008e_\u0004\u0001Ý÷©\u0004X;\u008eq\u0006\u0084ûkmiv\t\u0091m\u009dp£·<\u0003Ã\u0002¢Ñ\u0004$\u008c]=\u0004¢\u0012Ú_1º\u0084\u0016\u00050iï¸1³Öx¹\u009e\u0014\"&i>ÍÛ\u0013À\u009cv\u0096Î_¾ÔóªµÑ\u0012OjÜ³3\u0083\u0081\n\u000b\u0089Èèp±\u000b\u0019³\u0083\u000eëE\u008bIdi\u0081\u000e\u0004\u00adf\u0015Â·\u0080\u0094µ\u0000)\u0083¾ù\u0010ós\u0085|´T4y\u00047ë´\u0094N-n\u0004=\u008ftç\u0004¿¹Jê\tT»HðÖ\u0094\u0092g\u0016\u0005z[5¼µ\u0006#§\u009fæ÷\u0007\u0005bãù\u0090\u0002\u0005Wò\u0090\u0089\u0001\t\u007ft-\tz«\u0007\u0080¤\u0010\n#§Çá\u008f\u009c¨8\u0099\u0017\u00191kÓ)\u0018çz\u001añXíc\u009b,\u001c\u0012Å\u0086n½ç\u0084\u009fïLbº\u000f\u008c\u0012QdÌ2\u0082\u00958\u0085CïzÏ¹¦dQPÒ\f\u001eÌ\u001a5a.6'÷nKl\u00033\r\r"
         .length();
      char var1 = 11;
      int var8 = -1;

      label52:
      while (true) {
         byte var10000 = 24;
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
                     case 0 -> 42;
                     case 1 -> 90;
                     case 2 -> 71;
                     case 3 -> 106;
                     case 4 -> 115;
                     case 5 -> 8;
                     default -> 62;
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
                     f = var5;
                     g = new String[41];
                     lllIlIIIIIllIIIIlllIlllIIIlllIllllIIIlIIlIlIIlllIIIIIlIllIlIlIlllIlIIlllIIlIlIIlllIlI = new lIIIIlIlIlIlIlIlIlIllIllIlIllllIIIllIlIlllIllllIlIIlIlllIlIIlIlllllIllIIIlIIlIIlIIlIl.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll(
                        (kotlin.jvm.internal.DefaultConstructorMarker) null
                     );
                     lIlIIIlIlIllllIlIIllIIllIIIIllllIIlIIlllIlIIIlIIlIIIlllIlIllIIlIllllIIIlIlIllIIllIlll = new lIIIIlIlIlIlIlIlIlIllIllIlIllllIIIllIlIlllIllllIlIIlIlllIlIIlIlllllIllIIIlIIlIIlIIlIl();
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

                  var2 = "í\u0017\bî\u000bÙ8\u0093~\u0004/\u0016$v";
                  var4 = "í\u0017\bî\u000bÙ8\u0093~\u0004/\u0016$v".length();
                  var1 = '\t';
                  var8 = -1;
            }

            var10000 = 74;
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
      int var2 = (var0 ^ 19875) & 65535;
      if (g[var2] == null) {
         char[] var3 = f[var2].toCharArray();

         short var4 = switch (var3[0] & 0xFF) {
            case 0 -> 101;
            case 1 -> 185;
            case 2 -> 177;
            case 3 -> 129;
            case 4 -> 204;
            case 5 -> 170;
            case 6 -> 43;
            case 7 -> 201;
            case 8 -> 30;
            case 9 -> 154;
            case 10 -> 41;
            case 11 -> 175;
            case 12 -> 145;
            case 13 -> 216;
            case 14 -> 77;
            case 15 -> 220;
            case 16 -> 152;
            case 17 -> 191;
            case 18 -> 144;
            case 19 -> 183;
            case 20 -> 142;
            case 21 -> 89;
            case 22 -> 241;
            case 23 -> 239;
            case 24 -> 17;
            case 25 -> 59;
            case 26 -> 108;
            case 27 -> 195;
            case 28 -> 54;
            case 29 -> 143;
            case 30 -> 44;
            case 31 -> 137;
            case 32 -> 188;
            case 33 -> 13;
            case 34 -> 65;
            case 35 -> 56;
            case 36 -> 88;
            case 37 -> 68;
            case 38 -> 87;
            case 39 -> 173;
            case 40 -> 136;
            case 41 -> 103;
            case 42 -> 52;
            case 43 -> 184;
            case 44 -> 249;
            case 45 -> 236;
            case 46 -> 15;
            case 47 -> 157;
            case 48 -> 199;
            case 49 -> 85;
            case 50 -> 126;
            case 51 -> 46;
            case 52 -> 210;
            case 53 -> 155;
            case 54 -> 27;
            case 55 -> 165;
            case 56 -> 58;
            case 57 -> 19;
            case 58 -> 50;
            case 59 -> 209;
            case 60 -> 149;
            case 61 -> 217;
            case 62 -> 134;
            case 63 -> 7;
            case 64 -> 55;
            case 65 -> 139;
            case 66 -> 38;
            case 67 -> 72;
            case 68 -> 24;
            case 69 -> 187;
            case 70 -> 40;
            case 71 -> 84;
            case 72 -> 234;
            case 73 -> 222;
            case 74 -> 64;
            case 75 -> 81;
            case 76 -> 62;
            case 77 -> 47;
            case 78 -> 48;
            case 79 -> 107;
            case 80 -> 133;
            case 81 -> 10;
            case 82 -> 215;
            case 83 -> 219;
            case 84 -> 200;
            case 85 -> 99;
            case 86 -> 212;
            case 87 -> 238;
            case 88 -> 244;
            case 89 -> 42;
            case 90 -> 28;
            case 91 -> 96;
            case 92 -> 193;
            case 93 -> 121;
            case 94 -> 128;
            case 95 -> 39;
            case 96 -> 49;
            case 97 -> 23;
            case 98 -> 119;
            case 99 -> 172;
            case 100 -> 156;
            case 101 -> 0;
            case 102 -> 5;
            case 103 -> 124;
            case 104 -> 253;
            case 105 -> 75;
            case 106 -> 97;
            case 107 -> 163;
            case 108 -> 61;
            case 109 -> 162;
            case 110 -> 105;
            case 111 -> 240;
            case 112 -> 226;
            case 113 -> 167;
            case 114 -> 208;
            case 115 -> 250;
            case 116 -> 76;
            case 117 -> 140;
            case 118 -> 123;
            case 119 -> 246;
            case 120 -> 254;
            case 121 -> 159;
            case 122 -> 53;
            case 123 -> 174;
            case 124 -> 51;
            case 125 -> 248;
            case 126 -> 166;
            case 127 -> 213;
            case 128 -> 205;
            case 129 -> 202;
            case 130 -> 11;
            case 131 -> 160;
            case 132 -> 255;
            case 133 -> 8;
            case 134 -> 176;
            case 135 -> 78;
            case 136 -> 109;
            case 137 -> 63;
            case 138 -> 83;
            case 139 -> 237;
            case 140 -> 218;
            case 141 -> 32;
            case 142 -> 141;
            case 143 -> 115;
            case 144 -> 150;
            case 145 -> 94;
            case 146 -> 71;
            case 147 -> 189;
            case 148 -> 146;
            case 149 -> 125;
            case 150 -> 117;
            case 151 -> 82;
            case 152 -> 181;
            case 153 -> 4;
            case 154 -> 194;
            case 155 -> 229;
            case 156 -> 79;
            case 157 -> 161;
            case 158 -> 9;
            case 159 -> 247;
            case 160 -> 74;
            case 161 -> 114;
            case 162 -> 203;
            case 163 -> 110;
            case 164 -> 92;
            case 165 -> 182;
            case 166 -> 221;
            case 167 -> 168;
            case 168 -> 98;
            case 169 -> 26;
            case 170 -> 33;
            case 171 -> 67;
            case 172 -> 198;
            case 173 -> 130;
            case 174 -> 148;
            case 175 -> 112;
            case 176 -> 132;
            case 177 -> 21;
            case 178 -> 192;
            case 179 -> 69;
            case 180 -> 1;
            case 181 -> 197;
            case 182 -> 224;
            case 183 -> 104;
            case 184 -> 86;
            case 185 -> 113;
            case 186 -> 31;
            case 187 -> 3;
            case 188 -> 90;
            case 189 -> 206;
            case 190 -> 233;
            case 191 -> 37;
            case 192 -> 93;
            case 193 -> 242;
            case 194 -> 228;
            case 195 -> 106;
            case 196 -> 60;
            case 197 -> 211;
            case 198 -> 135;
            case 199 -> 66;
            case 200 -> 2;
            case 201 -> 243;
            case 202 -> 227;
            case 203 -> 186;
            case 204 -> 35;
            case 205 -> 179;
            case 206 -> 14;
            case 207 -> 164;
            case 208 -> 190;
            case 209 -> 232;
            case 210 -> 91;
            case 211 -> 138;
            case 212 -> 158;
            case 213 -> 100;
            case 214 -> 16;
            case 215 -> 29;
            case 216 -> 18;
            case 217 -> 25;
            case 218 -> 73;
            case 219 -> 225;
            case 220 -> 120;
            case 221 -> 127;
            case 222 -> 251;
            case 223 -> 45;
            case 224 -> 230;
            case 225 -> 214;
            case 226 -> 80;
            case 227 -> 122;
            case 228 -> 20;
            case 229 -> 196;
            case 230 -> 118;
            case 231 -> 171;
            case 232 -> 245;
            case 233 -> 6;
            case 234 -> 57;
            case 235 -> 70;
            case 236 -> 36;
            case 237 -> 153;
            case 238 -> 235;
            case 239 -> 12;
            case 240 -> 207;
            case 241 -> 102;
            case 242 -> 178;
            case 243 -> 180;
            case 244 -> 223;
            case 245 -> 116;
            case 246 -> 169;
            case 247 -> 131;
            case 248 -> 34;
            case 249 -> 147;
            case 250 -> 95;
            case 251 -> 111;
            case 252 -> 231;
            case 253 -> 22;
            case 254 -> 151;
            default -> 252;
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

         g[var2] = new String(var3).intern();
      }

      return g[var2];
   }

   public static final class IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI {
      public static int[] IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl;

      static {
         int[] var0 = new int[IllIIlIIIIlIIIlIlIlllllIIIIlllllIlIllIllIIllIIlllIllllIIIlIIIllIIlIIIIllIlIlIIIlllIll.a().length];
         try {
            var0[IllIIlIIIIlIIIlIlIlllllIIIIlllllIlIllIllIIllIIlllIllllIIIlIIIllIIlIIIIllIlIlIIIlllIll.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII.ordinal()] = 1;
         } catch (NoSuchFieldError ignored) {
         }
         try {
            var0[IllIIlIIIIlIIIlIlIlllllIIIIlllllIlIllIllIIllIIlllIllllIIIlIIIllIIlIIIIllIlIlIIIlllIll.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.ordinal()] = 2;
         } catch (NoSuchFieldError ignored) {
         }
         IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl = var0;
      }
   }

   public static final class llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll {
      private llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll() {
      }

      public llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll(kotlin.jvm.internal.DefaultConstructorMarker var1) {
         this();
      }
   }
}
