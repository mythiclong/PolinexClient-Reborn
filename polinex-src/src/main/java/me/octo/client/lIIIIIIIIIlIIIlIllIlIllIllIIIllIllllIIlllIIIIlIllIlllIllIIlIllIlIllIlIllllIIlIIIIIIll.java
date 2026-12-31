package me.octo.client;

import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.vertex.PoseStack;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.client.Camera;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import org.lwjgl.opengl.GL11C;
import net.minecraft.client.player.AbstractClientPlayer;
import java.util.Set;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.JvmField;
import kotlin.text.StringsKt;
import me.octo.client.events.impl.IlIIIllIllIIIIIIIIllIIIIIlIlIIIlIllIlllIlIlIlIIIllIlIIIlIIlIlIllIllIIlllIlllIllllIlIl;
import me.octo.client.events.impl.base.EventPriority;
import me.octo.client.events.impl.base.annotations.SubscribeEvent;
import net.minecraft.world.entity.player.Player;
import org.jetbrains.annotations.NotNull;

public final class lIIIIIIIIIlIIIlIllIlIllIllIIIllIllllIIlllIIIIlIllIlllIllIIlIllIlIllIlIllllIIlIIIIIIll
   extends llIllIlIlIlIllIlIlIIIllIIlllIlIllIIlIIllllIIIlIlIIlllIIIlIllllIlIIIllIIIIIIIIIIIlIlIl {
   @NotNull
   public static lIIIIIIIIIlIIIlIllIlIllIllIIIllIllllIIlllIIIIlIllIlllIllIIlIllIlIllIlIllllIIlIIIIIIll.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll lllIlIIIIIllIIIIlllIlllIIIlllIllllIIIlIIlIlIIlllIIIIIlIllIlIlIlllIlIIlllIIlIlIIlllIlI;
   @JvmField
   @NotNull
   public static lIIIIIIIIIlIIIlIllIlIllIllIIIllIllllIIlllIIIIlIllIlllIllIIlIllIlIllIlIllllIIlIIIIIIll lIIlIlIlIllIlIIIlllIllllIllIIlllllIlIlIIlIIlIIlIIlllIlllIIllIIlllIIIIIlIIIIIlIlllllIl;
   @NotNull
   private static Set<Character> lIlIIIlIlIllllIlIIllIIllIIIIllllIIlIIlllIlIIIlIIlIIIlllIlIllIIlIllllIIIlIlIllIIllIlll;
   private static String[] f;
   private static String[] g;

   private lIIIIIIIIIlIIIlIllIlIllIllIIIllIllllIIlllIIIIlIllIlllIllIIlIllIlIllIlIllllIIlIIIIIIll() {
      short var10001 = -8143;
      short var10002 = -11556;
      var10002 = -8159;
      short var10003 = 6668;
      IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll var3 = IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll.llIllIllIllllllIllIlIIIlIllIIlIlIllIllIllIIIllIIlIlIIIllllllllIllIlllllIlIIlIlIlllllI;
      short var10004 = -8158;
      short var10005 = -23044;
      IIlIIIIlllIIlIlIIlllllIllllllIIllllIllllIlIlIIllIlIIIIIIIllllIllIIlllIIIIlllIIlllIlll[] var1 = new IIlIIIIlllIIlIlIIlllllIllllllIIllllIllllIlIlIIllIlIIIIIIIllllIllIIlllIIIIlllIIlllIlll[]{
         IIllllllIlllIIlIlllIIlllIlIllIIIIIIlIIllIlIlIlIllIIllIIllllllIlIIIlIIIIIlIlIlIllllIll.d(),
         IIllllllIlllIIlIlllIIlllIlIllIIIIIIlIIllIlIlIlIllIIllIIllllllIlIIIlIIIIIlIlIlIllllIll.e(),
         IIllllllIlllIIlIlllIIlllIlIllIIIIIIlIIllIlIlIlIllIIllIIllllllIlIIIlIIIIIlIlIlIllllIll.f(),
         IIllllllIlllIIlIlllIIlllIlIllIIIIIIlIIllIlIlIlIllIIllIIllllllIlIIIlIIIIIlIlIlIllllIll.g(),
         IIllllllIlllIIlIlllIIlllIlIllIIIIIIlIIllIlIlIlIllIIllIIllllllIlIIIlIIIIIlIlIlIllllIll.h(),
         IIllllllIlllIIlIlllIIlllIlIllIIIIIIlIIllIlIlIlIllIIllIIllllllIlIIIlIIIIIlIlIlIllllIll.i(),
         IIllllllIlllIIlIlllIIlllIlIllIIIIIIlIIllIlIlIlIllIIllIIllllllIlIIIlIIIIIlIlIlIllllIll.j(),
         IIllllllIlllIIlIlllIIlllIlIllIIIIIIlIIllIlIlIlIllIIllIIllllllIlIIIlIIIIIlIlIlIllllIll.k(),
         IIllllllIlllIIlIlllIIlllIlIllIIIIIIlIIllIlIlIlIllIIllIIllllllIlIIIlIIIIIlIlIlIllllIll.l(),
         IIllllllIlllIIlIlllIIlllIlIllIIIIIIlIIllIlIlIlIllIIllIIllllllIlIIIlIIIIIlIlIlIllllIll.m(),
         IIllllllIlllIIlIlllIIlllIlIllIIIIIIlIIllIlIlIlIllIIllIIllllllIlIIIlIIIIIlIlIlIllllIll.n()
      };
      super("PlayerESP", "Highlights players with ESP effects.", var3, "Player", var1);
   }

   public void aC() {
      super.aC();
      IIlIlIIIIlIllllIIllIlIllIIllIlllIIIIIllIIIllllllIllIIllIIIlIIIlllllIIIIIlIIllllllIIII.a();
   }

   @SubscribeEvent(
      priority = EventPriority.HIGH
   )
   public final void a(@NotNull IlIIIllIllIIIIIIIIllIIIIIlIlIIIlIllIlllIlIlIlIIIllIlIIIlIIlIlIllIllIIlllIlllIllllIlIl var1) {
      String var2 = lIIllIlllllllIIlIllIIIIIIllIlIlllIIIIlIIlIllIlllIllIllIlIlllIlIIlIIIlIIIlllIIllllIIIl.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll.l();
      Intrinsics.checkNotNullParameter(var1, "event");
      if (var2 != null) {
         return;
      }
      ClientLevel var3 = this.ap().level;
      if (var3 == null) {
         return;
      }
      LocalPlayer var4 = this.ap().player;
      if (var4 == null) {
         return;
      }
      float var5 = var1.m();
      String var6 = IIllllllIlllIIlIlllIIlllIlIllIIIIIIlIIllIlIlIlIllIIllIIllllllIlIIIlIIIIIlIlIlIllllIll.e().B();
      boolean var7 = IIllllllIlllIIlIlllIIlllIlIllIIIIIIlIIllIlIlIlIllIIllIIllllllIlIIIlIIIIIlIlIlIllllIll.d().c("Box");
      boolean var8 = IIllllllIlllIIlIlllIIlllIlIllIIIIIIlIIllIlIlIlIllIIllIIllllllIlIIIlIIIIIlIlIlIllllIll.f().ae();
      int var9 = IIllllllIlllIIlIlllIIlllIlIllIIIIIIlIIllIlIlIlIllIIllIIllllllIlIIIlIIIIIlIlIlIllllIll.g().j() & 16777215;
      llllllIllIlllIllIllllIIllIlllIIIlIIIlllIIllIIIIllIIlllIIlIlIllIllIIIlIllIIIIllIIlIIll var10 = new llllllIllIlllIllIllllIIllIlllIIIlIIIlllIIllIIIIllIIlllIIlIlIllIllIIIlIllIIIIllIIlIIll(-16777216 | var9);
      float var11 = IIllllllIlllIIlIlllIIlllIlIllIIIIIIlIIllIlIlIlIllIIllIIllllllIlIIIlIIIIIlIlIlIllllIll.h().n();
      float var12 = IIllllllIlllIIlIlllIIlllIlIllIIIIIIlIIllIlIlIlIllIIllIIllllllIlIIIlIIIIIlIlIlIllllIll.i().n();
      float var13 = IIllllllIlllIIlIlllIIlllIlIllIIIIIIlIIllIlIlIlIllIIllIIllllllIlIIIlIIIIIlIlIlIllllIll.j().n();
      int var14 = kotlin.ranges.RangesKt.coerceIn((int)(IIllllllIlllIIlIlllIIlllIlIllIIIIIIlIIllIlIlIlIllIIllIIllllllIlIIIlIIIIIlIlIlIllllIll.k().n() * 255.0F), 0, 255);
      llllllIllIlllIllIllllIIllIlllIIIlIIIlllIIllIIIIllIIlllIIlIlIllIllIIIlIllIIIIllIIlIIll var15 = var14 > 0 ? new llllllIllIlllIllIllllIIllIlllIIIlIIIlllIIllIIIIllIIlllIIlIlIllIllIIIlIllIIIIllIIlIIll(var14 << 24 | var9) : null;
      Iterator<?> var16 = var3.players().iterator();
      while (var16.hasNext()) {
         Object var10000 = var16.next();
         Intrinsics.checkNotNullExpressionValue(var10000, "next(...)");
         AbstractClientPlayer var17 = (AbstractClientPlayer)var10000;
         if (Intrinsics.areEqual(var17, var4) || !var17.isAlive() || IIllllllIlllIIlIlllIIlllIlIllIIIIIIlIIllIlIlIlIllIIllIIllllllIlIIIlIIIIIlIlIlIllllIll.n().ae() && this.a((Player)var17)) {
            continue;
         }
         IIlIlIIIIlIllllIIllIlIllIIllIlllIIIIIllIIIllllllIllIIllIIIlIIIlllllIIIIIlIIllllllIIII.a(var17);
         if (var7 && var8) {
            IIIIIlIlIIlIIllllllIlllllIlIlIIIIIIIIlIlllllIlIIlIlIIlIIIIIIIlllIIIlllIIIlllllIlIIlII.a(var17, null, 0.0F, null, 0.0F, 0.0F, false, null, 0.0F, 0.0F, false, true, 2046, null);
         }
         if (var7) {
            Vec3 var18 = var17.getPosition(var5);
            Intrinsics.checkNotNullExpressionValue(var18, "getPosition(...)");
            AABB var19 = var17.getBoundingBox().move(var18.x - var17.getX(), var18.y - var17.getY(), var18.z - var17.getZ());
            Intrinsics.checkNotNullExpressionValue(var19, "move(...)");
            switch (var6) {
               case "Outline":
                  IIIIIlIllIlllIlllIIIIlIIIIlIllllIIllIIIIIlllIllIllllIIllllIllllllIIIIIlIlIlIIlIlIIIll.a(var19, null, var10, var11, null, null, 0.0F, false, 0.0F, 498, null);
                  break;
               case "Glow":
                  IIIIIlIllIlllIlllIIIIlIIIIlIllllIIllIIIIIlllIllIllllIIllllIllllllIIIIIlIlIlIIlIlIIIll.a(var19, null, null, 0.0F, null, var10, var12, false, var13, 158, null);
                  break;
               case "Glow Outline":
                  IIIIIlIllIlllIlllIIIIlIIIIlIllllIIllIIIIIlllIllIllllIIllllIllllllIIIIIlIlIlIIlIlIIIll.a(var19, null, var10, var11, null, var10, var12, false, var13, 146, null);
                  break;
               case "Filled":
                  IIIIIlIllIlllIlllIIIIlIIIIlIllllIIllIIIIIlllIllIllllIIllllIllllllIIIIIlIlIlIIlIlIIIll.a(var19, var15, null, 0.0F, null, null, 0.0F, false, 0.0F, 508, null);
                  break;
               case "Filled + Outline":
                  IIIIIlIllIlllIlllIIIIlIIIIlIllllIIllIIIIIlllIllIllllIIllllIllllllIIIIIlIlIlIIlIlIIIll.a(var19, var15, var10, var11, null, null, 0.0F, false, 0.0F, 496, null);
                  break;
               default:
                  IIIIIlIllIlllIlllIIIIlIIIIlIllllIIllIIIIIlllIllIllllIIllllIllllllIIIIIlIlIlIIlIlIIIll.a(var19, null, var10, var11, null, null, 0.0F, false, 0.0F, 498, null);
            }
         } else {
            llllllIllIlllIllIllllIIllIlllIIIlIIIlllIIllIIIIllIIlllIIlIlIllIllIIIlIllIIIIllIIlIIll var18 = var15 != null ? var15 : var10;
            switch (var6) {
               case "Outline":
                  IIIIIlIlIIlIIllllllIlllllIlIlIIIIIIIIlIlllllIlIIlIlIIlIIIIIIIlllIIIlllIIIlllllIlIIlII.a(var17, var10, var11, null, 0.0F, 0.0F, false, null, 0.0F, 0.0F, false, var8, 2040, null);
                  break;
               case "Glow":
                  IIIIIlIlIIlIIllllllIlllllIlIlIIIIIIIIlIlllllIlIIlIlIIlIIIIIIIlllIIIlllIIIlllllIlIIlII.a(var17, null, 0.0F, var10, var12, var13, false, null, 0.0F, 0.0F, false, var8, 1990, null);
                  break;
               case "Glow Outline":
                  IIIIIlIlIIlIIllllllIlllllIlIlIIIIIIIIlIlllllIlIIlIlIIlIIIIIIIlllIIIlllIIIlllllIlIIlII.a(var17, var10, var11, var10, var12, var13, false, null, 0.0F, 0.0F, false, var8, 1984, null);
                  break;
               case "Filled":
                  IIIIIlIlIIlIIllllllIlllllIlIlIIIIIIIIlIlllllIlIIlIlIIlIIIIIIIlllIIIlllIIIlllllIlIIlII.a(var17, null, 0.0F, var18, var12, var13, false, null, 0.0F, 0.0F, false, var8, 1926, null);
                  break;
               case "Filled + Outline":
                  IIIIIlIlIIlIIllllllIlllllIlIlIIIIIIIIlIlllllIlIIlIlIIlIIIIIIIlllIIIlllIIIlllllIlIIlII.a(var17, var10, var11, var18, var12, var13, false, null, 0.0F, 0.0F, false, var8, 1920, null);
                  break;
               default:
                  IIIIIlIlIIlIIllllllIlllllIlIlIIIIIIIIlIlllllIlIIlIlIIlIIIIIIIlllIIIlllIIIlllllIlIIlII.a(var17, null, 0.0F, null, 0.0F, 0.0F, false, null, 0.0F, 0.0F, false, var8, 2046, null);
            }
         }
         if (!IIllllllIlllIIlIlllIIlllIlIllIIIIIIlIIllIlIlIlIllIIllIIllllllIlIIIlIIIIIlIlIlIllllIll.l().ae()) {
            continue;
         }
         Vec3 var18 = var17.getPosition(var5);
         Intrinsics.checkNotNullExpressionValue(var18, "getPosition(...)");
         Vec3 var19 = new Vec3(var18.x, var18.y + (double)var17.getBbHeight() * 0.5, var18.z);
         int var20 = -16777216 | var9;
         float var21 = IIllllllIlllIIlIlllIIlllIlIllIIIIIIlIIllIlIlIlIllIIllIIllllllIlIIIlIIIIIlIlIlIllllIll.m().n();
         PoseStack var22 = var1.k();
         RenderTarget var23 = me.octo.client.utils.lIlIIIlIlIllllllIllllIIIIllIlllIIllIlllIlIIllIlllllllIllIIIIlIIIIIIIIllllIIIlllIlIlII.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII.getMainRenderTarget();
         Intrinsics.checkNotNullExpressionValue(var23, "getMainRenderTarget(...)");
         IIllIlIllIllllIIllllllIIlIlIIIlllIlIIllIllIllIIlIIIlIlIIIllIIIllllIlIIIIllllIIlIlIlIl var24 = IIllIlIllIllllIIllllllIIlIlIIIlllIlIIllIllIllIIlIIIlIlIIIllIIIllllIlIIIIllllIIlIlIlIl.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII;
         Camera var25 = me.octo.client.utils.lIlIIIlIlIllllllIllllIIIIllIlllIIllIlllIlIIllIlllllllIllIIIIlIIIIIIIIllllIIIlllIlIlII.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII.gameRenderer.getMainCamera();
         Intrinsics.checkNotNullExpressionValue(var25, "getMainCamera(...)");
         GL11C.glEnable(2848);
         IIllIlllIlIIllIlIIIlllIIIIIIllllllIIlIIIIlllIIIllllIIIIIIIlIllIllIIIIllIIIlIllIlIIIlI var27 = IIllIlllIlIIllIlIIIlllIIIIIIllllllIIlIIIIlllIIIllllIIIIIIIlIllIllIIIIllIIIlIllIlIIIlI.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.b(var23, var22, var25);
         try {
            switch (lllIIIlIIIlllllIllIIIllllIlIlIIIIllIIlIIIlIlIIlIllIlllIIllIlIlIIlllIIIlIlIIIIIlllllll$llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl[var24.ordinal()]) {
               case 1: {
                  IIllIlIllIllllIIllllllIIlIlIIIlllIlIIllIllIllIIlIIIlIlIIIllIIIllllIlIIIIllllIIlIlIlIl var31 = IIllIlIllIllllIIllllllIIlIlIIIlllIlIIllIllIllIIlIIIlIlIIIllIIIllllIlIIIIllllIIlIlIlIl.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII;
                  IIllIlIllIllllIIllllllIIlIlIIIlllIlIIllIllIllIIlIIIlIlIIIllIIIllllIlIIIIllllIIlIlIlIl var33 = var27.d();
                  var27.a(var31);
                  try {
                     lllIIIlIIIlllllIllIIIllllIlIlIIIIllIIlIIIlIlIIlIllIlllIIllIlIlIIlllIIIlIlIIIIIlllllll.a(var27, 0.0F, 0.0F, 0.9F, var19, var20, var21);
                  } finally {
                     var27.a(var33);
                  }
                  break;
               }
               case 2: {
                  IIllIlIllIllllIIllllllIIlIlIIIlllIlIIllIllIllIIlIIIlIlIIIllIIIllllIlIIIIllllIIlIlIlIl var31 = IIllIlIllIllllIIllllllIIlIlIIIlllIlIIllIllIllIIlIIIlIlIIIllIIIllllIlIIIIllllIIlIlIlIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl;
                  IIllIlIllIllllIIllllllIIlIlIIIlllIlIIllIllIllIIlIIIlIlIIIllIIIllllIlIIIIllllIIlIlIlIl var33 = var27.d();
                  var27.a(var31);
                  try {
                     lllIIIlIIIlllllIllIIIllllIlIlIIIIllIIlIIIlIlIIlIllIlllIIllIlIlIIlllIIIlIlIIIIIlllllll.a(var27, 0.0F, 0.0F, 0.9F, var19, var20, var21);
                  } finally {
                     var27.a(var33);
                  }
                  break;
               }
               default:
                  throw new NoWhenBranchMatchedException();
            }
         } finally {
            var27.f();
            GL11C.glDisable(2848);
         }
      }
   }

   private final boolean a(Player var1) {
      String var2 = lIIllIlllllllIIlIllIIIIIIllIlIlllIIIIlIIlIllIlllIllIllIlIlllIlIIlIIIlIIIlllIIllllIIIl.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll.l();
      boolean var10000 = var1.isDeadOrDying();
      if (var2 != null) {
         return var10000;
      }
      if (var10000 || var1.isSpectator() || var1.tickCount < 20) {
         return true;
      }
      java.util.UUID var3 = var1.getUUID();
      Intrinsics.checkNotNullExpressionValue(var3, "getUUID(...)");
      if (var3.version() != 4) {
         return true;
      }
      net.minecraft.client.multiplayer.ClientPacketListener var4 = this.ap().getConnection();
      if (var4 == null || var4.getPlayerInfo(var3) == null) {
         return true;
      }
      String var5 = var1.getName().getString();
      Intrinsics.checkNotNullExpressionValue(var5, "getString(...)");
      if (var5.length() > 16 || ((CharSequence)var5).length() == 0) {
         return true;
      }
      CharSequence var6 = var5;
      for (int var7 = 0; var7 < var6.length(); var7++) {
         char var8 = var6.charAt(var7);
         if (!lIlIIIlIlIllllIlIIllIIllIIIIllllIIlIIlllIlIIIlIIlIIIlllIlIllIIlIllllIIIlIlIllIIllIlll.contains(var8)) {
            return true;
         }
      }
      return false;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static {
      char[] var22 = null; // PX-FIX
   pxClinit: {
      String[] var5 = new String[24];
      int var3 = 0;
      String var2 = "Øæ2öýÍ\u0018º\u009d\u009dà^=\u0016èy\u0006>\u0000î*fV\u000e÷IÊ±èëÀï¡½\u0093\u008b!ý\u0010·zÂÔò%û\rÈÿ1j=\u0000¢X?-\u008aD\u001dÙ¿ßñ\u0087þÙ¯Â03KZc\\¶©\u009e\u0007Ü\u0006\u00adE\u0088FÁi´¼Â;\u0097Òr3þ_BØÞü\u0091È(û\u0005\u0005fÅô\n\u0090á\fSK½ð¸\t¬¡\u0085\u008bÐ3Wc²\tvA>²ÐäØ3<\u0012üT«\fÑ\u009aW\u0094²\u001f|n±\u0097\u0095k¼\u00ad\u0006\f\u009f¨Ù®(\tsä\u0013yÍ^ôÎÆ\u0007\u0018\u0081\u001a\u0085ï©\u0092\f\u00101\t²¼\u0016\u0088Ð<B\nV\fÌ#\u0092ðÏ^æÙñc³r\u0010OØÝ\u0080\u0011¯\u0087\\GÕÀ/\u0003¨eM\u0003Ê\u001dà\u0018\u0081t\u0004\b$\u001aé\u0095a\u000f\u0083\u0018|Ð\u0012,£Þ´¬\fVÞÃ\u0007\tÙ8\u008e«È\u001a\u0010\u0002\u007fiÅ\u0096«uv0\u0004Um\u008bp>µ\f\u0001j\u0014Ó\u0012Z·Ã\u008e°\u0016ë\u0005QjM\u0099+\u0004A2#Ò\u0006k³\u009dì¤/";
      int var4 = "Øæ2öýÍ\u0018º\u009d\u009dà^=\u0016èy\u0006>\u0000î*fV\u000e÷IÊ±èëÀï¡½\u0093\u008b!ý\u0010·zÂÔò%û\rÈÿ1j=\u0000¢X?-\u008aD\u001dÙ¿ßñ\u0087þÙ¯Â03KZc\\¶©\u009e\u0007Ü\u0006\u00adE\u0088FÁi´¼Â;\u0097Òr3þ_BØÞü\u0091È(û\u0005\u0005fÅô\n\u0090á\fSK½ð¸\t¬¡\u0085\u008bÐ3Wc²\tvA>²ÐäØ3<\u0012üT«\fÑ\u009aW\u0094²\u001f|n±\u0097\u0095k¼\u00ad\u0006\f\u009f¨Ù®(\tsä\u0013yÍ^ôÎÆ\u0007\u0018\u0081\u001a\u0085ï©\u0092\f\u00101\t²¼\u0016\u0088Ð<B\nV\fÌ#\u0092ðÏ^æÙñc³r\u0010OØÝ\u0080\u0011¯\u0087\\GÕÀ/\u0003¨eM\u0003Ê\u001dà\u0018\u0081t\u0004\b$\u001aé\u0095a\u000f\u0083\u0018|Ð\u0012,£Þ´¬\fVÞÃ\u0007\tÙ8\u008e«È\u001a\u0010\u0002\u007fiÅ\u0096«uv0\u0004Um\u008bp>µ\f\u0001j\u0014Ó\u0012Z·Ã\u008e°\u0016ë\u0005QjM\u0099+\u0004A2#Ò\u0006k³\u009dì¤/"
         .length();
      char var1 = 16;
      int var8 = -1;

      label52:
      while (true) {
         short var10000 = 14;
         String var10001 = var2.substring(++var8, var8 + var1);
         byte var10002 = -1;

         while (true) {
            label47: {
               char[] var26 = var10001.toCharArray();
               int var10004 = var26.length;
               int var6 = 0;
               byte var29 = (byte)var10000;
               var22 = var26;
               int var15 = var10004;
               byte var34;
               char[] var38;
               int var10006;
               if (var10004 <= 1) {
                  var38 = var26;
                  var34 = (byte)var10000;
                  var10006 = var6;
               } else {
                  var29 = (byte)var10000;
                  var15 = var10004;
                  if (var10004 <= var6) {
                     break label47;
                  }

                  var38 = var26;
                  var34 = (byte)var10000;
                  var10006 = var6;
               }

               while (true) {
                  var38[var10006] = (char)(var38[var10006] ^ var34 ^ switch (var6 % 7) {
                     case 0 -> 9;
                     case 1 -> 52;
                     case 2 -> 37;
                     case 3 -> 75;
                     case 4 -> 84;
                     case 5 -> 48;
                     default -> 11;
                  });
                  var6++;
                  if (var29 == 0) {
                     var10006 = var29;
                     var38 = var22;
                     var34 = var29;
                  } else {
                     if (var15 <= var6) {
                        break;
                     }

                     var38 = var22;
                     var34 = var29;
                     var10006 = var6;
                  }
               }
            }

            String var31 = new String(var22).intern();
            switch (var10002) {
               case 0:
                  var5[var3++] = var31;
                  if ((var8 += var1) >= var4) {
                     f = var5;
                     g = new String[24];
                     lllIlIIIIIllIIIIlllIlllIIIlllIllllIIIlIIlIlIIlllIIIIIlIllIlIlIlllIlIIlllIIlIlIIlllIlI = new lIIIIIIIIIlIIIlIllIlIllIllIIIllIllllIIlllIIIIlIllIlllIllIIlIllIlIllIlIllllIIlIIIIIIll.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll(
                        (kotlin.jvm.internal.DefaultConstructorMarker) null
                     );
                     var10000 = -8141;
                     lIIlIlIlIllIlIIIlllIllllIllIIlllllIlIlIIlIIlIIlIIlllIlllIIllIIlllIIIIIlIIIIIlIlllllIl = new lIIIIIIIIIlIIIlIllIlIllIllIIIllIllllIIlllIIIIlIllIlllIllIIlIllIlIllIlIllllIIlIIIIIIll();
                     short var17 = 24279;
                     lIlIIIlIlIllllIlIIllIIllIIIIllllIIlIIlllIlIIIlIIlIIIlllIlIllIIlIllllIIIlIlIllIIllIlll = StringsKt.toSet(
                        "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz1234567890_"
                     );
                     break pxClinit;
                  }

                  var1 = var2.charAt(var8);
                  break;
               default:
                  var5[var3++] = var31;
                  if ((var8 += var1) < var4) {
                     var1 = var2.charAt(var8);
                     continue label52;
                  }

                  var2 = "(&\u0081\u0083\u0081\u0083\u0091õ>\nvzyw\u001e5Ewâ{6+\u0019\u001dh\u0082On\u007f|â+Ã'#\u0099\u0004·Þ\u0094&";
                  var4 = "(&\u0081\u0083\u0081\u0083\u0091õ>\nvzyw\u001e5Ewâ{6+\u0019\u001dh\u0082On\u007f|â+Ã'#\u0099\u0004·Þ\u0094&".length();
                  var1 = '$';
                  var8 = -1;
            }

            var10000 = 79;
            var10001 = var2.substring(++var8, var8 + var1);
            var10002 = 0;
         }
      }
   }
}

   private static NoWhenBranchMatchedException a(NoWhenBranchMatchedException var0) {
      return var0;
   }

   private static String a(int var0, int var1) {
      int var2 = (var0 ^ -8137) & 65535;
      if (g[var2] == null) {
         char[] var3 = f[var2].toCharArray();

         short var4 = switch (var3[0] & 0xFF) {
            case 0 -> 14;
            case 1 -> 208;
            case 2 -> 250;
            case 3 -> 179;
            case 4 -> 167;
            case 5 -> 189;
            case 6 -> 177;
            case 7 -> 252;
            case 8 -> 1;
            case 9 -> 49;
            case 10 -> 72;
            case 11 -> 62;
            case 12 -> 47;
            case 13 -> 206;
            case 14 -> 27;
            case 15 -> 67;
            case 16 -> 156;
            case 17 -> 184;
            case 18 -> 124;
            case 19 -> 71;
            case 20 -> 2;
            case 21 -> 198;
            case 22 -> 13;
            case 23 -> 57;
            case 24 -> 9;
            case 25 -> 249;
            case 26 -> 114;
            case 27 -> 45;
            case 28 -> 58;
            case 29 -> 157;
            case 30 -> 8;
            case 31 -> 131;
            case 32 -> 81;
            case 33 -> 149;
            case 34 -> 91;
            case 35 -> 203;
            case 36 -> 201;
            case 37 -> 160;
            case 38 -> 239;
            case 39 -> 151;
            case 40 -> 89;
            case 41 -> 83;
            case 42 -> 108;
            case 43 -> 166;
            case 44 -> 69;
            case 45 -> 59;
            case 46 -> 150;
            case 47 -> 170;
            case 48 -> 76;
            case 49 -> 120;
            case 50 -> 224;
            case 51 -> 29;
            case 52 -> 12;
            case 53 -> 104;
            case 54 -> 85;
            case 55 -> 80;
            case 56 -> 90;
            case 57 -> 82;
            case 58 -> 26;
            case 59 -> 65;
            case 60 -> 116;
            case 61 -> 105;
            case 62 -> 24;
            case 63 -> 210;
            case 64 -> 255;
            case 65 -> 51;
            case 66 -> 195;
            case 67 -> 199;
            case 68 -> 142;
            case 69 -> 202;
            case 70 -> 253;
            case 71 -> 237;
            case 72 -> 10;
            case 73 -> 159;
            case 74 -> 148;
            case 75 -> 164;
            case 76 -> 20;
            case 77 -> 5;
            case 78 -> 209;
            case 79 -> 53;
            case 80 -> 191;
            case 81 -> 130;
            case 82 -> 222;
            case 83 -> 188;
            case 84 -> 158;
            case 85 -> 46;
            case 86 -> 235;
            case 87 -> 41;
            case 88 -> 21;
            case 89 -> 64;
            case 90 -> 139;
            case 91 -> 228;
            case 92 -> 153;
            case 93 -> 28;
            case 94 -> 78;
            case 95 -> 194;
            case 96 -> 44;
            case 97 -> 48;
            case 98 -> 146;
            case 99 -> 134;
            case 100 -> 125;
            case 101 -> 79;
            case 102 -> 234;
            case 103 -> 141;
            case 104 -> 225;
            case 105 -> 94;
            case 106 -> 182;
            case 107 -> 155;
            case 108 -> 192;
            case 109 -> 4;
            case 110 -> 230;
            case 111 -> 204;
            case 112 -> 107;
            case 113 -> 187;
            case 114 -> 180;
            case 115 -> 126;
            case 116 -> 174;
            case 117 -> 144;
            case 118 -> 31;
            case 119 -> 36;
            case 120 -> 152;
            case 121 -> 74;
            case 122 -> 101;
            case 123 -> 197;
            case 124 -> 77;
            case 125 -> 214;
            case 126 -> 216;
            case 127 -> 54;
            case 128 -> 109;
            case 129 -> 88;
            case 130 -> 118;
            case 131 -> 0;
            case 132 -> 117;
            case 133 -> 132;
            case 134 -> 247;
            case 135 -> 42;
            case 136 -> 226;
            case 137 -> 231;
            case 138 -> 200;
            case 139 -> 227;
            case 140 -> 136;
            case 141 -> 84;
            case 142 -> 169;
            case 143 -> 3;
            case 144 -> 190;
            case 145 -> 93;
            case 146 -> 34;
            case 147 -> 178;
            case 148 -> 19;
            case 149 -> 25;
            case 150 -> 75;
            case 151 -> 60;
            case 152 -> 56;
            case 153 -> 112;
            case 154 -> 70;
            case 155 -> 127;
            case 156 -> 99;
            case 157 -> 32;
            case 158 -> 11;
            case 159 -> 30;
            case 160 -> 115;
            case 161 -> 95;
            case 162 -> 196;
            case 163 -> 137;
            case 164 -> 113;
            case 165 -> 217;
            case 166 -> 244;
            case 167 -> 229;
            case 168 -> 161;
            case 169 -> 172;
            case 170 -> 223;
            case 171 -> 133;
            case 172 -> 96;
            case 173 -> 162;
            case 174 -> 232;
            case 175 -> 110;
            case 176 -> 98;
            case 177 -> 111;
            case 178 -> 254;
            case 179 -> 38;
            case 180 -> 171;
            case 181 -> 61;
            case 182 -> 52;
            case 183 -> 17;
            case 184 -> 18;
            case 185 -> 135;
            case 186 -> 15;
            case 187 -> 218;
            case 188 -> 22;
            case 189 -> 63;
            case 190 -> 245;
            case 191 -> 92;
            case 192 -> 181;
            case 193 -> 123;
            case 194 -> 7;
            case 195 -> 241;
            case 196 -> 183;
            case 197 -> 147;
            case 198 -> 154;
            case 199 -> 251;
            case 200 -> 129;
            case 201 -> 219;
            case 202 -> 145;
            case 203 -> 243;
            case 204 -> 168;
            case 205 -> 122;
            case 206 -> 138;
            case 207 -> 240;
            case 208 -> 55;
            case 209 -> 205;
            case 210 -> 106;
            case 211 -> 165;
            case 212 -> 220;
            case 213 -> 236;
            case 214 -> 100;
            case 215 -> 73;
            case 216 -> 103;
            case 217 -> 37;
            case 218 -> 119;
            case 219 -> 68;
            case 220 -> 207;
            case 221 -> 242;
            case 222 -> 86;
            case 223 -> 176;
            case 224 -> 186;
            case 225 -> 233;
            case 226 -> 50;
            case 227 -> 193;
            case 228 -> 23;
            case 229 -> 185;
            case 230 -> 140;
            case 231 -> 211;
            case 232 -> 102;
            case 233 -> 39;
            case 234 -> 128;
            case 235 -> 16;
            case 236 -> 238;
            case 237 -> 213;
            case 238 -> 173;
            case 239 -> 33;
            case 240 -> 212;
            case 241 -> 6;
            case 242 -> 35;
            case 243 -> 221;
            case 244 -> 43;
            case 245 -> 175;
            case 246 -> 215;
            case 247 -> 87;
            case 248 -> 246;
            case 249 -> 248;
            case 250 -> 97;
            case 251 -> 40;
            case 252 -> 121;
            case 253 -> 143;
            case 254 -> 66;
            default -> 163;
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

   public static final class llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll {
      private llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll() {
      }

      public llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll(kotlin.jvm.internal.DefaultConstructorMarker var1) {
         this();
      }
   }
}
