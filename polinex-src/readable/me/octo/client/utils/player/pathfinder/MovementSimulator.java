package me.octo.client.utils.player.pathfinder;

import java.util.Iterator;
import java.util.Set;
import java.util.UUID;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import me.octo.client.events.impl.IIllIlllIIIIIllllIlllIIllIIIlIIllIIllIIlIllIIllIIIlIllIIlIIIIIlIIIIlIlIIIIIIlIlllIllI;
import me.octo.client.events.impl.base.annotations.SubscribeEvent;
import me.octo.client.utils.IlIIIllIllIIIIIIIIllIIIIIlIlIIIlIllIlllIlIlIlIIIllIlIIIlIIlIlIllIllIIlllIlllIllllIlIl;
import me.octo.client.utils.lIIllIIIlllIIIlIIIIllllllIIlllIIllllIIIllllllllIIlIIIlllIllllIlllIllIIIIIIllIIIlllIlI;
import me.octo.client.utils.lllIlIIllIlIIIIIllllIllIlllllIlIIIIIIlIlIllIIlIIlllIllIlllllIIIIIIlIIIIIlIllllIlllIll;
import me.octo.client.utils.player.lllIlIIIIllIIIlIllIllIlIIlIllIIlIlllIIlllIlIllIllIllIIIlllIIlIIIlIIIlIllIlllIIllIIIlI;
import me.octo.client.utils.player.lllllIllIlIIllIIlIllllIlIIlIlllllIlIllllIIIlIllIlllllllllIllIIlllIIIIIlIllIIllllIlllI;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.Direction.Axis;
import net.minecraft.resources.Identifier;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class MovementSimulator
   extends lllIlIIllIlIIIIIllllIllIlllllIlIIIIIIlIlIllIIlIIlllIllIlllllIIIIIIlIIIIIlIllllIlllIll {
   @NotNull
   public static me.octo.client.utils.player.pathfinder.MovementSimulator INSTANCE;
   private static float turnScale;
   private static boolean steeringActive;
   @Nullable
   private static Vec3 targetPoint;
   @Nullable
   private static lllllIllIlIIllIIlIllllIlIIlIlllllIlIllllIIIlIllIlllllllllIllIIlllIIIIIlIllIIllllIlllI targetRotation;
   private static boolean lockPitchToZero;
   @NotNull
   private static lllllIllIlIIllIIlIllllIlIIlIlllllIlIllllIIIlIllIlllllllllIllIIlllIIIIIlIllIIllllIlllI startingRotation;
   @NotNull
   private static lIIllIIIlllIIIlIIIIllllllIIlllIIllllIIIllllllllIIlIIIlllIllllIlllIllIIIIIIllIIIlllIlI targetTimer;
   @NotNull
   private static lIIllIIIlllIIIlIIIIllllllIIlllIIllllIIIllllllllIIlIIIlllIllllIlllIllIIIIIIllIIIlllIlI updateTimer;
   private static double stepRise;
   private static boolean horizontalCollision;
   private static String[] c;
   private static String[] d;

   private MovementSimulator() {
   }

   private final float turnSpeed() {
      return 130.0F;
   }

   private final float h() {
      return 10.0F;
   }

   public final float getTurnScale() {
      return turnScale;
   }

   public final void setTurnScale(float scale) {
      turnScale = scale;
   }

   @SubscribeEvent
   public final void updateSteering(@NotNull IIllIlllIIIIIllllIlllIIllIIIlIIllIIllIIlIllIIllIIIlIllIIlIIIIIlIIIIlIlIIIIIIlIlllIllI event) {
      int guard = me.octo.client.utils.player.pathfinder.PackedPathfinder.Bounds.j();
      Intrinsics.checkNotNullParameter(event, "event");
      boolean active = steeringActive;
      if (!active) {
         return;
      }
      if (guard == 0) {
         if (lllIlIIIIllIIIlIllIllIlIIlIllIIlIlllIIlllIlIllIllIllIIIlllIIlIIIlIIIlIllIlllIIllIIIlI.j() || System.currentTimeMillis() - me.octo.client.utils.player.llIlllIlIIIIlIlIIIIlIIIlIIIIIIlIlIIIIlIllIllllllIlIIlIIIlllIIlllIIllIIIIllIllllIlIIII.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.a() < 150L) {
            return;
         }
         if (!updateTimer.a(Integer.valueOf(10))) {
            return;
         }
      }

      Vec3 origin = me.octo.client.utils.player.IllIIlIIIIlIIIlIlIlllllIIIIlllllIlIllIllIIllIIlllIllllIIIlIIIllIIlIIIIllIlIlIIIlllIll.u();
      LocalPlayer player = this.a().player;
      Intrinsics.checkNotNull(player);
      float yaw = player.getYRot();
      player = this.a().player;
      Intrinsics.checkNotNull(player);
      lllllIllIlIIllIIlIllllIlIIlIlllllIlIllllIIIlIllIlllllllllIllIIlllIIIIIlIllIIllllIlllI delta = this.rotationDelta(origin, yaw, player.getXRot());
      if (guard == 0 && delta == null) {
         this.stopSteering();
      } else {
         player = this.a().player;
         Intrinsics.checkNotNull(player);
         player.setYRot(player.getYRot() + delta.a());
         player = this.a().player;
         Intrinsics.checkNotNull(player);
         player.setXRot(player.getXRot() + delta.b());
      }
      updateTimer.f();
   }

   private final lllllIllIlIIllIIlIllllIlIIlIlllllIlIllllIIIlIllIlllllllllIllIIlllIIIIIlIllIIllllIlllI rotationDelta(Vec3 origin, float yaw, float pitch) {
      if (me.octo.client.utils.player.pathfinder.PackedPathfinder.Bounds.j() != 0) {
         return null;
      }
      // The worker can clear the target during a frame. Use the value we tested.
      Vec3 point = targetPoint;
      lllllIllIlIIllIIlIllllIlIIlIlllllIlIllllIIIlIllIlllllllllIllIIlllIIIIIlIllIIllllIlllI target;
      if (point != null) {
         target = new lllllIllIlIIllIIlIllllIlIIlIlllllIlIllllIIIlIllIlllllllllIllIIlllIIIIIlIllIIllllIlllI(
            me.octo.client.utils.player.lIlIIIlIlIllllllIllllIIIIllIlllIIllIlllIlIIllIlllllllIllIIIIlIIIIIIIIllllIIIlllIlIlII.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.a(origin, point).a(),
            me.octo.client.utils.player.lIlIIIlIlIllllllIllllIIIIllIlllIIllIlllIlIIllIlllllllIllIIIIlIIIIIIIIllllIIIlllIlIlII.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.a(origin, point).b());
      } else {
         target = targetRotation;
         if (target == null) {
            return null;
         }
      }

      float vertical = lockPitchToZero ? 0.0F : IlIIIllIllIIIIIIIIllIIIIIlIlIIIlIllIlllIlIlIlIIIllIlIIIlIIlIlIllIllIIlllIlllIllllIlIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.a(-35.0F, 40.0F, target.b());
      target = new lllllIllIlIIllIIlIllllIlIIlIlllllIlIllllIIIlIllIlllllllllIllIIlllIIIIIlIllIIllllIlllI(target.a(), vertical);
      lllllIllIlIIllIIlIllllIlIIlIlllllIlIllllIIIlIllIlllllllllIllIIlllIIIIIlIllIIllllIlllI delta = this.scaledDelta(target, yaw, pitch);
      lllllIllIlIIllIIlIllllIlIIlIlllllIlIllllIIIlIllIlllllllllIllIIlllIIIIIlIllIIllllIlllI remaining = me.octo.client.utils.player.lIlIIIlIlIllllllIllllIIIIllIlllIIllIlllIlIIllIlllllllIllIIIIlIIIIIIIIllllIIIlllIlIlII.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.a(
         new lllllIllIlIIllIIlIllllIlIIlIlllllIlIllllIIIlIllIlllllllllIllIIlllIIIIIlIllIIllllIlllI(yaw + delta.a(), pitch + delta.b()), target);
      return IlIIIllIllIIIIIIIIllIIIIIlIlIIIlIllIlllIlIlIlIIIllIlIIIlIIlIlIllIllIIlllIlllIllllIlIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.a(remaining.a(), remaining.b()) > 0.1 ? delta : null;
   }

   private final lllllIllIlIIllIIlIllllIlIIlIlllllIlIllllIIIlIllIlllllllllIllIIlllIIIIIlIllIIllllIlllI scaledDelta(
      lllllIllIlIIllIIlIllllIlIIlIlllllIlIllllIIIlIllIlllllllllIllIIlllIIIIIlIllIIllllIlllI target, float yaw, float pitch
   ) {
      lllllIllIlIIllIIlIllllIlIIlIlllllIlIllllIIIlIllIlllllllllIllIIlllIIIIIlIllIIllllIlllI var4 = new lllllIllIlIIllIIlIllllIlIIlIlllllIlIllllIIIlIllIlllllllllIllIIlllIIIIIlIllIIllllIlllI(
         yaw, pitch
      );
      float var5 = me.octo.client.utils.player.lIlIIIlIlIllllllIllllIIIIllIlllIIllIlllIlIIllIlllllllIllIIIIlIIIIIIIIllllIIIlllIlIlII.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI
         .c(target.a() - var4.a());
      float var6 = target.b() - var4.b();
      float var7 = IlIIIllIllIIIIIIIIllIIIIIlIlIIIlIllIlllIlIlIlIIIllIlIIIlIIlIlIllIllIIlllIlllIllllIlIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl
         .a(var5, var6);
      float var8 = Math.abs(
         me.octo.client.utils.player.lIlIIIlIlIllllllIllllIIIIllIlllIIllIlllIlIIllIlllllllIllIIIIlIIIIIIIIllllIIIlllIlIlII.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI
            .c(startingRotation.a() - target.a())
      );
      float var9 = Math.abs(startingRotation.b() - target.b());
      float var10 = this.turnSpeed() / (2.0F * Math.abs(var5 / var7) * this.ease(var8));
      float var11 = this.turnSpeed() / (2.0F * Math.abs(var6 / var7) * this.ease(var9));
      float var12 = IlIIIllIllIIIIIIIIllIIIIIlIlIIIlIllIlllIlIlIlIIIllIlIIIlIIlIlIllIllIIlllIlllIllllIlIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl
            .a(-var10, var10, var5)
         * 0.1F
         * turnScale;
      float var13 = IlIIIllIllIIIIIIIIllIIIIIlIlIIIlIllIlllIlIlIlIIIllIlIIIlIIlIlIllIllIIlllIlllIllllIlIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl
            .a(-var11, var11, var6)
         * 0.1F
         * turnScale;
      return new lllllIllIlIIllIIlIllllIlIIlIlllllIlIllllIIIlIllIlllllllllIllIIlllIIIIIlIllIIllllIlllI(var12, var13);
   }

   private final float ease(float offset) {
      return 1.02F - (float)Math.exp(-Math.abs(offset) * 0.02F);
   }

   public final void aimAtRotation(@NotNull lllllIllIlIIllIIlIllllIlIIlIlllllIlIllllIIIlIllIlllllllllIllIIlllIIIIIlIllIIllllIlllI rotation) {
      int guard = me.octo.client.utils.player.pathfinder.PackedPathfinder.Bounds.j();
      Intrinsics.checkNotNullParameter(rotation, "rotation");
      lllllIllIlIIllIIlIllllIlIIlIlllllIlIllllIIIlIllIlllllllllIllIIlllIIIIIlIllIIllllIlllI current = targetRotation;
      if (guard == 0) {
         if (current == null) {
            startingRotation = me.octo.client.utils.player.IllIIlIIIIlIIIlIlIlllllIIIIlllllIlIllIllIIllIIlllIllllIIIlIIIllIIlIIIIllIlIlIIIlllIll.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.o();
         }
         steeringActive = true;
         targetTimer.f();
         current = rotation;
      }
      targetRotation = current;
      targetPoint = null;
   }

   public final void aimAtPoint(@NotNull Vec3 point) {
      int guard = me.octo.client.utils.player.pathfinder.PackedPathfinder.Bounds.j();
      Intrinsics.checkNotNullParameter(point, "point");
      Vec3 current = targetPoint;
      if (guard == 0) {
         if (current == null) {
            startingRotation = me.octo.client.utils.player.IllIIlIIIIlIIIlIlIlllllIIIIlllllIlIllIllIIllIIlllIllllIIIlIIIllIIlIIIIllIlIlIIIlllIll.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.o();
         }
         steeringActive = true;
         targetTimer.f();
         current = point;
      }
      targetPoint = current;
      targetRotation = null;
      lockPitchToZero = false;
   }

   public final void aimAtPoint(@NotNull Vec3 point, boolean horizontalOnly) {
      int guard = me.octo.client.utils.player.pathfinder.PackedPathfinder.Bounds.j();
      Intrinsics.checkNotNullParameter(point, "point");
      Vec3 current = targetPoint;
      if (guard == 0) {
         if (current == null) {
            startingRotation = me.octo.client.utils.player.IllIIlIIIIlIIIlIlIlllllIIIIlllllIlIllIllIIllIIlllIllllIIIlIIIllIIlIIIIllIlIlIIIlllIll.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.o();
         }
         steeringActive = true;
         targetTimer.f();
         current = point;
      }
      targetPoint = current;
      targetRotation = null;
      lockPitchToZero = horizontalOnly;
   }

   public final void stopSteering() {
      steeringActive = false;
      targetPoint = null;
      lockPitchToZero = false;
   }

   @Nullable
   public static me.octo.client.utils.player.pathfinder.MovementSimulator.State stepDefault(
      @NotNull me.octo.client.utils.player.pathfinder.MovementSimulator simulator,
      double forward, double strafe, @NotNull me.octo.client.utils.player.pathfinder.MovementSimulator.State lastState,
      boolean usePlayerSpeed, double margin, int mask, Object marker
   ) {
      boolean normal = me.octo.client.utils.player.pathfinder.PackedPathfinder.Bounds.k() != 0;
      if (normal && (mask & 8) != 0) usePlayerSpeed = false;
      if ((mask & (normal ? 16 : 8)) != 0) margin = 0.0;
      return simulator.step(forward, strafe, lastState, usePlayerSpeed, margin);
   }

   @Nullable
   public static me.octo.client.utils.player.pathfinder.MovementSimulator.State stepDefault(
      @NotNull me.octo.client.utils.player.pathfinder.MovementSimulator simulator,
      double forward, double strafe, boolean jump, @NotNull me.octo.client.utils.player.pathfinder.MovementSimulator.State lastState,
      boolean usePlayerSpeed, double margin, int mask, Object marker
   ) {
      boolean normal = me.octo.client.utils.player.pathfinder.PackedPathfinder.Bounds.j() == 0;
      if (normal && (mask & 16) != 0) usePlayerSpeed = false;
      if ((mask & (normal ? 32 : 16)) != 0) margin = 0.0;
      return simulator.step(forward, strafe, jump, lastState, usePlayerSpeed, margin);
   }

   @Nullable
   public final me.octo.client.utils.player.pathfinder.MovementSimulator.State step(
      double forward, double strafe, @NotNull me.octo.client.utils.player.pathfinder.MovementSimulator.State lastState, boolean usePlayerSpeed, double margin
   ) {
      Intrinsics.checkNotNullParameter(lastState, "lastState");
      return this.step(forward, strafe, false, lastState, usePlayerSpeed, margin);
   }

   @Nullable
   public final me.octo.client.utils.player.pathfinder.MovementSimulator.State step(
      double forward, double strafe, boolean jump, @NotNull me.octo.client.utils.player.pathfinder.MovementSimulator.State lastState, boolean usePlayerSpeed, double margin
   ) {
      int mode = me.octo.client.utils.player.pathfinder.PackedPathfinder.Bounds.j();
      Intrinsics.checkNotNullParameter(lastState, "lastState");
      if (mode != 0) return null;
      LocalPlayer player = this.a().player;
      if (player == null) return null;
      ClientLevel level = this.a().level;
      if (level == null) return null;

      Vec3 position = lastState.getPosition();
      Vec3 velocity = lastState.getVelocity();
      float yaw = lastState.getYaw();
      float pitch = lastState.getPitch();
      boolean wasOnGround = lastState.isGrounded();
      double halfWidth = player.getBbWidth() / 2.0;
      float height = player.getBbHeight();
      AABB box = new AABB(
         position.x - halfWidth - margin, position.y, position.z - halfWidth - margin,
         position.x + halfWidth + margin, position.y + height, position.z + halfWidth + margin
      );
      boolean grounded = this.isGrounded(level, player, box, velocity);
      AttributeInstance speed = player.getAttribute(Attributes.MOVEMENT_SPEED);
      if (speed == null) return null;
      Set<AttributeModifier> modifiers = speed.getModifiers();
      Intrinsics.checkNotNullExpressionValue(modifiers, "getModifiers(...)");
      Iterable<AttributeModifier> ordered = modifiers;
      AttributeModifier sprintModifier = null;
      for (AttributeModifier modifier : ordered) {
         // The original compares an Identifier with a UUID, even on this version of Minecraft.
         Identifier id = modifier.id();
         if (id.equals(UUID.fromString("662A6B8D-DA3E-4C1C-8813-96EA6097278D"))) {
            sprintModifier = modifier;
            break;
         }
      }

      double base = usePlayerSpeed ? speed.getValue() / speed.getBaseValue() : 2.0;
      double multiplier = player.isSprinting()
         ? base + (sprintModifier == null ? 0.3 : sprintModifier.amount())
         : (forward == 0.0 && strafe == 0.0 ? 0.0 : base);
      // Drag uses the previous sample. Acceleration and jumping use the new contact test.
      double drag = wasOnGround ? 0.6 : 1.0;
      double motionX = velocity.x * drag * 0.91;
      double accelerationX = grounded ? 0.1 * multiplier * 1.0 : 0.02 * multiplier;
      double motionZ = velocity.z * drag * 0.91;
      double accelerationZ = grounded ? 0.1 * multiplier * 1.0 : 0.02 * multiplier;
      float facing = yaw + 180.0F;
      float lateral = facing + 90.0F;
      double inputX = (forward * (float)Math.sin(IlIIIllIllIIIIIIIIllIIIIIlIlIIIlIllIlllIlIlIlIIIllIlIIIlIIlIlIllIllIIlllIlllIllllIlIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.f(facing))
         + strafe * (float)Math.sin(IlIIIllIllIIIIIIIIllIIIIIlIlIIIlIllIlllIlIlIlIIIllIlIIIlIIlIlIllIllIIlllIlllIllllIlIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.f(lateral))) / IlIIIllIllIIIIIIIIllIIIIIlIlIIIlIllIlllIlIlIlIIIllIlIIIlIIlIlIllIllIIlllIlllIllllIlIl.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl;
      double inputZ = (forward * -(float)Math.cos(IlIIIllIllIIIIIIIIllIIIIIlIlIIIlIllIlllIlIlIlIIIllIlIIIlIIlIlIllIllIIlllIlllIllllIlIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.f(facing))
         + strafe * -(float)Math.cos(IlIIIllIllIIIIIIIIllIIIIIlIlIIIlIllIlllIlIlIlIIIllIlIIIlIIlIlIllIllIIlllIlllIllllIlIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.f(lateral))) / IlIIIllIllIIIIIIIIllIIIIIlIlIIIlIllIlllIlIlIlIIIllIlIIIlIIlIlIllIllIIlllIlllIllllIlIl.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl;
      MobEffectInstance boost = player.getEffect(MobEffects.JUMP_BOOST);
      int amplifier = boost == null ? 0 : boost.getAmplifier();
      double dx = motionX + accelerationX * inputX;
      double dz = motionZ + accelerationZ * inputZ;
      double dy = grounded && jump ? 0.42 + amplifier * 0.1 : (grounded ? -0.08 : velocity.y - 0.08) * 0.98;
      Vec3 displacement = this.resolveStep(level, player, box, new Vec3(dx, dy, dz), grounded);
      Vec3 nextPosition = position.add(displacement);
      Intrinsics.checkNotNullExpressionValue(nextPosition, "add(...)");
      Vec3 nextVelocity = displacement.subtract(0.0, stepRise, 0.0);
      Intrinsics.checkNotNullExpressionValue(nextVelocity, "subtract(...)");
      return new me.octo.client.utils.player.pathfinder.MovementSimulator.State(nextPosition, nextVelocity, yaw, pitch, grounded);
   }

   public final boolean hasHorizontalCollision() {
      return horizontalCollision;
   }

   public final void setHorizontalCollision(boolean collided) {
      horizontalCollision = collided;
   }

   private final Vec3 resolveStep(Level level, Entity entity, AABB box, Vec3 requested, boolean grounded) {
      boolean normal = me.octo.client.utils.player.pathfinder.PackedPathfinder.Bounds.j() == 0;
      stepRise = 0.0;
      horizontalCollision = false;
      Vec3 direct = this.collideAxes(level, entity, box, requested);
      boolean clipped = (direct.x == requested.x) != normal || (direct.z == requested.z) != normal;
      if (normal && !clipped) return direct;

      double height = (normal ? grounded : clipped) ? entity.maxUpStep() : 0.0;
      Vec3 up = this.collideAxes(level, entity, box, new Vec3(0.0, height, 0.0));
      AABB raised = box.move(up);
      Intrinsics.checkNotNullExpressionValue(raised, "move(...)");
      Vec3 across = this.collideAxes(level, entity, raised, new Vec3(requested.x, 0.0, requested.z));
      AABB shifted = raised.move(across);
      Intrinsics.checkNotNullExpressionValue(shifted, "move(...)");
      Vec3 down = this.collideAxes(level, entity, shifted, new Vec3(0.0, -height, 0.0));
      Vec3 stepped = new Vec3(across.x, up.y + down.y, across.z);
      // The next velocity subtracts this rise even if the direct candidate wins.
      stepRise = stepped.y;
      double directDistance = direct.x * direct.x + direct.z * direct.z;
      double steppedDistance = stepped.x * stepped.x + stepped.z * stepped.z;
      Vec3 result = steppedDistance > directDistance ? stepped : direct;
      horizontalCollision = (result.x == requested.x) != normal || (result.z == requested.z) != normal;
      return result;
   }

   private final Vec3 collideAxes(Level level, Entity entity, AABB box, Vec3 requested) {
      boolean normal = me.octo.client.utils.player.pathfinder.PackedPathfinder.Bounds.k() != 0;
      double dx = requested.x;
      double dy = requested.y;
      double dz = requested.z;
      if ((dy != 0.0) == normal) {
         dy = Shapes.collide(Axis.Y, box, level.getBlockCollisions(entity, box.expandTowards(0.0, dy, 0.0)), dy);
         box = box.move(0.0, dy, 0.0);
         Intrinsics.checkNotNullExpressionValue(box, "move(...)");
      }
      if ((dx != 0.0) == normal) {
         dx = Shapes.collide(Axis.X, box, level.getBlockCollisions(entity, box.expandTowards(dx, 0.0, 0.0)), dx);
         box = box.move(dx, 0.0, 0.0);
         Intrinsics.checkNotNullExpressionValue(box, "move(...)");
      }
      if ((dz != 0.0) == normal) {
         dz = Shapes.collide(Axis.Z, box, level.getBlockCollisions(entity, box.expandTowards(0.0, 0.0, dz)), dz);
      }
      return new Vec3(dx, dy, dz);
   }

   private final double maxRise(Level level, Entity entity, AABB box, Vec3 requested) {
      int mode = me.octo.client.utils.player.pathfinder.PackedPathfinder.Bounds.k();
      AABB sweep = box.expandTowards(requested.x, 0.0, requested.z);
      Intrinsics.checkNotNullExpressionValue(sweep, "expandTowards(...)");
      double maxRise = 0.0;
      Iterator<?> shapes = level.getBlockCollisions(entity, sweep).iterator();
      while (shapes.hasNext()) {
         Object next = shapes.next();
         Intrinsics.checkNotNullExpressionValue(next, "next(...)");
         AABB bounds = ((VoxelShape)next).bounds();
         Intrinsics.checkNotNullExpressionValue(bounds, "bounds(...)");
         if (mode == 0) return bounds.maxY;
         if (bounds.maxY > box.minY) {
            double rise = bounds.maxY - box.minY;
            if (rise > maxRise) maxRise = rise;
         }
      }
      return maxRise;
   }

   private final boolean isGrounded(Level level, Entity entity, AABB box, Vec3 velocity) {
      int mode = me.octo.client.utils.player.pathfinder.PackedPathfinder.Bounds.k();
      if (mode == 0) return velocity.y != 0.0;
      if (velocity.y > 0.0) return false;
      AABB below = box.move(0.0, -1.0E-4, 0.0);
      Intrinsics.checkNotNullExpressionValue(below, "move(...)");
      Iterable<VoxelShape> collisions = level.getBlockCollisions(entity, below);
      Intrinsics.checkNotNullExpressionValue(collisions, "getBlockCollisions(...)");
      return CollectionsKt.any(collisions);
   }

   @Nullable
   public final me.octo.client.utils.player.pathfinder.MovementSimulator.State snapshotPlayer() {
      if (me.octo.client.utils.player.pathfinder.PackedPathfinder.Bounds.k() == 0) return null;
      LocalPlayer player = this.a().player;
      if (player == null) return null;
      Vec3 position = me.octo.client.utils.player.IIlllIlIIIlllllllIIlllllIIIlIIllIIlllIlllllIIlIllllIIlllIIllllIIlIlIllllIllIlllllIlll.a((Entity)player);
      Vec3 velocity = player.getDeltaMovement();
      Intrinsics.checkNotNullExpressionValue(velocity, "getDeltaMovement(...)");
      return new me.octo.client.utils.player.pathfinder.MovementSimulator.State(position, velocity, player.getYRot(), player.getXRot(), player.onGround());
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static {
   pxClinit: { // PX-FIX
      char[] var20 = null; // PX-FIX
      String[] var5 = new String[17];
      int var3 = 0;
      String var2 = "\u0018k:E\u0011s\u009fê¬òqp\u0018£C\u0015\u0084ðÛ\u0093GÚ9\u0005YÚA.U\t\u001dd¾\u0092H85¯w\b!4ªÆ\u001bBÉ\u000f\u0005ÖÀ\u000bW\u0091\u0012¥0Ë³©áýÖ\u0005ÿè\u0016ì=Ã·{\u0097\tm\u0085ù*±uQM\u0011\u00052\u0016\u0097\u008d\u0002\të\u009e)I«\u0019\u0012Ày\t\u0090\u009ab\u0017\u001c»¿ß&\rgÂUT6¯¦¡à&¼Áë$uôª\u008c×\u0004\r£ :~x]H\u001fÑ¦ñ.\u0093J\u0011VÞ\u0005¥E:\u001e\rÌ\u0003u8Ýÿ\u0015I\u0093\u0010\\]\u0095)_\u0081\u000f\u0001ÆKKªÇ\u0018\u008fÀ\u008aå\t\u0000ípù^f÷d/\u0011\t5\u0018\u0081V\u000e\u001e\"ýM*Óïv\u0093\u0018v";
      int var4 = "\u0018k:E\u0011s\u009fê¬òqp\u0018£C\u0015\u0084ðÛ\u0093GÚ9\u0005YÚA.U\t\u001dd¾\u0092H85¯w\b!4ªÆ\u001bBÉ\u000f\u0005ÖÀ\u000bW\u0091\u0012¥0Ë³©áýÖ\u0005ÿè\u0016ì=Ã·{\u0097\tm\u0085ù*±uQM\u0011\u00052\u0016\u0097\u008d\u0002\të\u009e)I«\u0019\u0012Ày\t\u0090\u009ab\u0017\u001c»¿ß&\rgÂUT6¯¦¡à&¼Áë$uôª\u008c×\u0004\r£ :~x]H\u001fÑ¦ñ.\u0093J\u0011VÞ\u0005¥E:\u001e\rÌ\u0003u8Ýÿ\u0015I\u0093\u0010\\]\u0095)_\u0081\u000f\u0001ÆKKªÇ\u0018\u008fÀ\u008aå\t\u0000ípù^f÷d/\u0011\t5\u0018\u0081V\u000e\u001e\"ýM*Óïv\u0093\u0018v"
         .length();
      char var1 = 23;
      int var8 = -1;

      label52:
      while (true) {
         byte var10000 = 35;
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
                     case 0 -> 45;
                     case 1 -> 87;
                     case 2 -> 36;
                     case 3 -> 14;
                     case 4 -> 3;
                     case 5 -> 56;
                     default -> 24;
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
                     d = new String[17];
                     INSTANCE = new me.octo.client.utils.player.pathfinder.MovementSimulator();
                     turnScale = 1.0F;
                     startingRotation = new lllllIllIlIIllIIlIllllIlIIlIlllllIlIllllIIIlIllIlllllllllIllIIlllIIIIIlIllIIllllIlllI(
                        0.0F, 0.0F
                     );
                     targetTimer = new lIIllIIIlllIIIlIIIIllllllIIlllIIllllIIIllllllllIIlIIIlllIllllIlllIllIIIIIIllIIIlllIlI();
                     updateTimer = new lIIllIIIlllIIIlIIIIllllllIIlllIIllllIIIllllllllIIlIIIlllIllllIlllIllIIIIIIllIIIlllIlI();
                     break pxClinit; // PX-FIX
                  }

                  var1 = var2.charAt(var8);
                  break;
               default:
                  var5[var3++] = var29;
                  if ((var8 += var1) < var4) {
                     var1 = var2.charAt(var8);
                     continue label52;
                  }

                  var2 = "KC\u0007Ôl\u0007\u0081MÓYè\bð©\u0002¥µú¿\u0003";
                  var4 = "KC\u0007Ôl\u0007\u0081MÓYè\bð©\u0002¥µú¿\u0003".length();
                  var1 = 11;
                  var8 = -1;
            }

            var10000 = 95;
            var10001 = var2.substring(++var8, var8 + var1);
            var10002 = 0;
         }
      }
   } // PX-FIX end pxClinit
   }

   private static String a(int var0, int var1) {
      int var2 = (var0 ^ -14910) & 65535;
      if (d[var2] == null) {
         char[] var3 = c[var2].toCharArray();

         short var4 = switch (var3[0] & 0xFF) {
            case 0 -> 228;
            case 1 -> 39;
            case 2 -> 135;
            case 3 -> 225;
            case 4 -> 138;
            case 5 -> 28;
            case 6 -> 144;
            case 7 -> 12;
            case 8 -> 252;
            case 9 -> 53;
            case 10 -> 250;
            case 11 -> 20;
            case 12 -> 107;
            case 13 -> 198;
            case 14 -> 65;
            case 15 -> 50;
            case 16 -> 85;
            case 17 -> 215;
            case 18 -> 249;
            case 19 -> 115;
            case 20 -> 96;
            case 21 -> 201;
            case 22 -> 0;
            case 23 -> 243;
            case 24 -> 146;
            case 25 -> 159;
            case 26 -> 55;
            case 27 -> 195;
            case 28 -> 6;
            case 29 -> 22;
            case 30 -> 248;
            case 31 -> 109;
            case 32 -> 36;
            case 33 -> 75;
            case 34 -> 11;
            case 35 -> 181;
            case 36 -> 67;
            case 37 -> 51;
            case 38 -> 58;
            case 39 -> 227;
            case 40 -> 15;
            case 41 -> 242;
            case 42 -> 87;
            case 43 -> 32;
            case 44 -> 209;
            case 45 -> 7;
            case 46 -> 130;
            case 47 -> 173;
            case 48 -> 241;
            case 49 -> 29;
            case 50 -> 88;
            case 51 -> 140;
            case 52 -> 47;
            case 53 -> 61;
            case 54 -> 43;
            case 55 -> 118;
            case 56 -> 113;
            case 57 -> 153;
            case 58 -> 200;
            case 59 -> 18;
            case 60 -> 37;
            case 61 -> 170;
            case 62 -> 129;
            case 63 -> 171;
            case 64 -> 190;
            case 65 -> 68;
            case 66 -> 136;
            case 67 -> 141;
            case 68 -> 4;
            case 69 -> 44;
            case 70 -> 33;
            case 71 -> 185;
            case 72 -> 194;
            case 73 -> 230;
            case 74 -> 232;
            case 75 -> 40;
            case 76 -> 245;
            case 77 -> 191;
            case 78 -> 236;
            case 79 -> 14;
            case 80 -> 158;
            case 81 -> 226;
            case 82 -> 216;
            case 83 -> 116;
            case 84 -> 16;
            case 85 -> 95;
            case 86 -> 206;
            case 87 -> 239;
            case 88 -> 57;
            case 89 -> 82;
            case 90 -> 21;
            case 91 -> 103;
            case 92 -> 17;
            case 93 -> 8;
            case 94 -> 84;
            case 95 -> 23;
            case 96 -> 214;
            case 97 -> 98;
            case 98 -> 105;
            case 99 -> 213;
            case 100 -> 2;
            case 101 -> 222;
            case 102 -> 104;
            case 103 -> 167;
            case 104 -> 117;
            case 105 -> 237;
            case 106 -> 155;
            case 107 -> 110;
            case 108 -> 166;
            case 109 -> 60;
            case 110 -> 42;
            case 111 -> 90;
            case 112 -> 246;
            case 113 -> 205;
            case 114 -> 244;
            case 115 -> 9;
            case 116 -> 31;
            case 117 -> 253;
            case 118 -> 38;
            case 119 -> 255;
            case 120 -> 180;
            case 121 -> 254;
            case 122 -> 125;
            case 123 -> 99;
            case 124 -> 76;
            case 125 -> 69;
            case 126 -> 251;
            case 127 -> 124;
            case 128 -> 74;
            case 129 -> 52;
            case 130 -> 184;
            case 131 -> 114;
            case 132 -> 10;
            case 133 -> 196;
            case 134 -> 165;
            case 135 -> 46;
            case 136 -> 211;
            case 137 -> 131;
            case 138 -> 93;
            case 139 -> 97;
            case 140 -> 66;
            case 141 -> 19;
            case 142 -> 62;
            case 143 -> 63;
            case 144 -> 111;
            case 145 -> 145;
            case 146 -> 234;
            case 147 -> 73;
            case 148 -> 77;
            case 149 -> 169;
            case 150 -> 13;
            case 151 -> 217;
            case 152 -> 137;
            case 153 -> 49;
            case 154 -> 199;
            case 155 -> 210;
            case 156 -> 163;
            case 157 -> 126;
            case 158 -> 192;
            case 159 -> 168;
            case 160 -> 238;
            case 161 -> 220;
            case 162 -> 70;
            case 163 -> 231;
            case 164 -> 188;
            case 165 -> 187;
            case 166 -> 81;
            case 167 -> 235;
            case 168 -> 119;
            case 169 -> 147;
            case 170 -> 56;
            case 171 -> 212;
            case 172 -> 34;
            case 173 -> 176;
            case 174 -> 24;
            case 175 -> 218;
            case 176 -> 78;
            case 177 -> 160;
            case 178 -> 224;
            case 179 -> 219;
            case 180 -> 3;
            case 181 -> 59;
            case 182 -> 1;
            case 183 -> 64;
            case 184 -> 233;
            case 185 -> 152;
            case 186 -> 148;
            case 187 -> 41;
            case 188 -> 132;
            case 189 -> 178;
            case 190 -> 45;
            case 191 -> 174;
            case 192 -> 127;
            case 193 -> 183;
            case 194 -> 100;
            case 195 -> 177;
            case 196 -> 229;
            case 197 -> 122;
            case 198 -> 5;
            case 199 -> 207;
            case 200 -> 142;
            case 201 -> 208;
            case 202 -> 202;
            case 203 -> 102;
            case 204 -> 143;
            case 205 -> 35;
            case 206 -> 54;
            case 207 -> 186;
            case 208 -> 134;
            case 209 -> 25;
            case 210 -> 149;
            case 211 -> 204;
            case 212 -> 139;
            case 213 -> 197;
            case 214 -> 164;
            case 215 -> 27;
            case 216 -> 91;
            case 217 -> 133;
            case 218 -> 72;
            case 219 -> 48;
            case 220 -> 157;
            case 221 -> 175;
            case 222 -> 26;
            case 223 -> 94;
            case 224 -> 151;
            case 225 -> 150;
            case 226 -> 79;
            case 227 -> 240;
            case 228 -> 247;
            case 229 -> 156;
            case 230 -> 120;
            case 231 -> 108;
            case 232 -> 89;
            case 233 -> 193;
            case 234 -> 80;
            case 235 -> 101;
            case 236 -> 86;
            case 237 -> 71;
            case 238 -> 162;
            case 239 -> 223;
            case 240 -> 123;
            case 241 -> 179;
            case 242 -> 112;
            case 243 -> 106;
            case 244 -> 92;
            case 245 -> 128;
            case 246 -> 83;
            case 247 -> 203;
            case 248 -> 189;
            case 249 -> 221;
            case 250 -> 161;
            case 251 -> 154;
            case 252 -> 30;
            case 253 -> 182;
            case 254 -> 121;
            default -> 172;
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

   public static final class State {
      @NotNull
      private final Vec3 position;
      @NotNull
      private final Vec3 velocity;
      private final float yaw;
      private final float pitch;
      private final boolean grounded;
      private static String[] a;
      private static String[] b;

      public State(
         @NotNull Vec3 var1, @NotNull Vec3 var2, float var3, float var4, boolean var5
      ) {
         short var10001 = -5566;
         short var10002 = -28046;
         Intrinsics.checkNotNullParameter(var1, "pos");
         var10001 = -5563;
         var10002 = 31052;
         Intrinsics.checkNotNullParameter(var2, "velocity");
         super();
         this.position = var1;
         this.velocity = var2;
         this.yaw = var3;
         this.pitch = var4;
         this.grounded = var5;
      }

      @NotNull
      public final Vec3 getPosition() {
         return this.position;
      }

      @NotNull
      public final Vec3 getVelocity() {
         return this.velocity;
      }

      public final float getYaw() {
         return this.yaw;
      }

      public final float getPitch() {
         return this.pitch;
      }

      public final boolean isGrounded() {
         return this.grounded;
      }

      @NotNull
      public final Vec3 component1() {
         return this.position;
      }

      @NotNull
      public final Vec3 component2() {
         return this.velocity;
      }

      public final float component3() {
         return this.yaw;
      }

      public final float component4() {
         return this.pitch;
      }

      public final boolean component5() {
         return this.grounded;
      }

      @NotNull
      public final me.octo.client.utils.player.pathfinder.MovementSimulator.State copy(
         @NotNull Vec3 position, @NotNull Vec3 velocity, float yaw, float pitch, boolean grounded
      ) {
         short var10001 = -5561;
         short var10002 = -21221;
         Intrinsics.checkNotNullParameter(position, "pos");
         var10001 = -5562;
         var10002 = 1851;
         Intrinsics.checkNotNullParameter(velocity, "velocity");
         return new me.octo.client.utils.player.pathfinder.MovementSimulator.State(
            position, velocity, yaw, pitch, grounded
         );
      }

      @NotNull
      @Override
      public String toString() {
         short var10000 = -5567;
         boolean var1 = this.grounded;
         float var2 = this.pitch;
         float var3 = this.yaw;
         Vec3 var4 = this.velocity;
         Vec3 var5 = this.position;
         short var10001 = 24039;
         short var10002 = -5564;
         short var10003 = -26985;
         short var10004 = -5568;
         short var10005 = 19455;
         short var10006 = -5560;
         short var10007 = -31124;
         short var10008 = -5565;
         short var10009 = 26410;
         return "SimState(pos=" + var5 + ", velocity=" + var4 + ", yaw=" + var3 + ", pitch=" + var2 + ", onGround=" + var1 + ")";
      }

      @Override
      public int hashCode() {
         int var1 = this.position.hashCode();
         var1 = var1 * 31 + this.velocity.hashCode();
         var1 = var1 * 31 + Float.hashCode(this.yaw);
         var1 = var1 * 31 + Float.hashCode(this.pitch);
         return var1 * 31 + Boolean.hashCode(this.grounded);
      }

      @Override
      public boolean equals(@Nullable Object var1) {
         int var2 = me.octo.client.utils.player.pathfinder.PackedPathfinder.Bounds.j();
         Object var10000 = this;
         if (var2 == 0) {
            if (this == var1) {
               return true;
            }

            var10000 = var1;
         }

         if (var2 == 0) {
            if (!(
               var10000 instanceof me.octo.client.utils.player.pathfinder.MovementSimulator.State
            )) {
               return false;
            }

            var10000 = var1;
         }

         me.octo.client.utils.player.pathfinder.MovementSimulator.State var3 = (me.octo.client.utils.player.pathfinder.MovementSimulator.State)var10000;
         int var4 = ((Intrinsics.areEqual(
            this.position,
            var3.position
         )) ? 1 : 0);
         if (var2 == 0) {
            if (var4 == 0) {
               return false;
            }

            var4 = ((Intrinsics.areEqual(
               this.velocity,
               var3.velocity
            )) ? 1 : 0);
         }

         if (var2 == 0) {
            if (var4 == 0) {
               return false;
            }

            var4 = Float.compare(
               this.yaw,
               var3.yaw
            );
         }

         if (var2 == 0) {
            if (var4 != 0) {
               return false;
            }

            var4 = Float.compare(
               this.pitch,
               var3.pitch
            );
         }

         if (var2 == 0) {
            if (var4 != 0) {
               return false;
            }

            var4 = ((this.grounded) ? 1 : 0);
         }

         if (var2 == 0) {
            if (var4 != (var3.grounded ? 1 : 0)) {
               return false;
            }

            var4 = 1;
         }

         return (var4 != 0);
      }

      // $VF: Irreducible bytecode was duplicated to produce valid code
      static {
   pxClinit: { // PX-FIX
      char[] var20 = null; // PX-FIX
         String[] var5 = new String[9];
         int var3 = 0;
         String var2 = "\u00adßÈ\u0018þ\u009d\roå\u0014\rð\u0017\u0015\u0018é\u0017Ù)j\u0003Õ \u001a\u000b$aïÀþ'\u009a\u007f&ýü\u000bñôLy\u009bgtÕl*ì\bÄªáUx¯ñ\u001a\bè=d§ÈñçÑ";
         int var4 = "\u00adßÈ\u0018þ\u009d\roå\u0014\rð\u0017\u0015\u0018é\u0017Ù)j\u0003Õ \u001a\u000b$aïÀþ'\u009a\u007f&ýü\u000bñôLy\u009bgtÕl*ì\bÄªáUx¯ñ\u001a\bè=d§ÈñçÑ"
            .length();
         char var1 = 6;
         int var8 = -1;

         label52:
         while (true) {
            byte var10000 = 76;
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
                        case 0 -> 83;
                        case 1 -> 89;
                        case 2 -> 2;
                        case 3 -> 72;
                        case 4 -> 67;
                        case 5 -> 34;
                        default -> 40;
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
                        break pxClinit; // PX-FIX
                     }

                     var1 = var2.charAt(var8);
                     break;
                  default:
                     var5[var3++] = var29;
                     if ((var8 += var1) < var4) {
                        var1 = var2.charAt(var8);
                        continue label52;
                     }

                     var2 = "³Ð4\b\u0084¸\u0006\u001eîè(\u001f";
                     var4 = "³Ð4\b\u0084¸\u0006\u001eîè(\u001f".length();
                     var1 = 3;
                     var8 = -1;
               }

               var10000 = 106;
               var10001 = var2.substring(++var8, var8 + var1);
               var10002 = 0;
            }
         }
   } // PX-FIX end pxClinit
      }

      private static String a(int var0, int var1) {
         int var2 = (var0 ^ -5568) & 65535;
         if (b[var2] == null) {
            char[] var3 = a[var2].toCharArray();

            short var4 = switch (var3[0] & 0xFF) {
               case 0 -> 41;
               case 1 -> 99;
               case 2 -> 14;
               case 3 -> 199;
               case 4 -> 6;
               case 5 -> 119;
               case 6 -> 20;
               case 7 -> 174;
               case 8 -> 114;
               case 9 -> 192;
               case 10 -> 84;
               case 11 -> 16;
               case 12 -> 152;
               case 13 -> 72;
               case 14 -> 102;
               case 15 -> 42;
               case 16 -> 132;
               case 17 -> 101;
               case 18 -> 217;
               case 19 -> 178;
               case 20 -> 169;
               case 21 -> 2;
               case 22 -> 85;
               case 23 -> 153;
               case 24 -> 188;
               case 25 -> 236;
               case 26 -> 22;
               case 27 -> 92;
               case 28 -> 78;
               case 29 -> 205;
               case 30 -> 203;
               case 31 -> 253;
               case 32 -> 98;
               case 33 -> 107;
               case 34 -> 254;
               case 35 -> 131;
               case 36 -> 93;
               case 37 -> 212;
               case 38 -> 190;
               case 39 -> 176;
               case 40 -> 166;
               case 41 -> 161;
               case 42 -> 195;
               case 43 -> 91;
               case 44 -> 13;
               case 45 -> 165;
               case 46 -> 197;
               case 47 -> 145;
               case 48 -> 28;
               case 49 -> 17;
               case 50 -> 171;
               case 51 -> 39;
               case 52 -> 5;
               case 53 -> 87;
               case 54 -> 154;
               case 55 -> 181;
               case 56 -> 7;
               case 57 -> 201;
               case 58 -> 21;
               case 59 -> 19;
               case 60 -> 109;
               case 61 -> 65;
               case 62 -> 232;
               case 63 -> 163;
               case 64 -> 231;
               case 65 -> 43;
               case 66 -> 105;
               case 67 -> 191;
               case 68 -> 53;
               case 69 -> 117;
               case 70 -> 47;
               case 71 -> 58;
               case 72 -> 226;
               case 73 -> 44;
               case 74 -> 135;
               case 75 -> 149;
               case 76 -> 67;
               case 77 -> 202;
               case 78 -> 103;
               case 79 -> 9;
               case 80 -> 68;
               case 81 -> 214;
               case 82 -> 147;
               case 83 -> 124;
               case 84 -> 251;
               case 85 -> 95;
               case 86 -> 100;
               case 87 -> 237;
               case 88 -> 52;
               case 89 -> 157;
               case 90 -> 86;
               case 91 -> 243;
               case 92 -> 35;
               case 93 -> 225;
               case 94 -> 36;
               case 95 -> 59;
               case 96 -> 69;
               case 97 -> 116;
               case 98 -> 204;
               case 99 -> 60;
               case 100 -> 54;
               case 101 -> 50;
               case 102 -> 23;
               case 103 -> 223;
               case 104 -> 121;
               case 105 -> 27;
               case 106 -> 10;
               case 107 -> 34;
               case 108 -> 151;
               case 109 -> 63;
               case 110 -> 211;
               case 111 -> 18;
               case 112 -> 196;
               case 113 -> 61;
               case 114 -> 209;
               case 115 -> 129;
               case 116 -> 4;
               case 117 -> 29;
               case 118 -> 71;
               case 119 -> 221;
               case 120 -> 88;
               case 121 -> 80;
               case 122 -> 164;
               case 123 -> 74;
               case 124 -> 1;
               case 125 -> 224;
               case 126 -> 76;
               case 127 -> 140;
               case 128 -> 218;
               case 129 -> 240;
               case 130 -> 12;
               case 131 -> 15;
               case 132 -> 168;
               case 133 -> 38;
               case 134 -> 244;
               case 135 -> 104;
               case 136 -> 162;
               case 137 -> 234;
               case 138 -> 33;
               case 139 -> 183;
               case 140 -> 238;
               case 141 -> 120;
               case 142 -> 3;
               case 143 -> 123;
               case 144 -> 138;
               case 145 -> 242;
               case 146 -> 136;
               case 147 -> 143;
               case 148 -> 62;
               case 149 -> 182;
               case 150 -> 30;
               case 151 -> 167;
               case 152 -> 194;
               case 153 -> 66;
               case 154 -> 81;
               case 155 -> 31;
               case 156 -> 83;
               case 157 -> 172;
               case 158 -> 142;
               case 159 -> 106;
               case 160 -> 189;
               case 161 -> 141;
               case 162 -> 239;
               case 163 -> 206;
               case 164 -> 94;
               case 165 -> 8;
               case 166 -> 0;
               case 167 -> 198;
               case 168 -> 118;
               case 169 -> 90;
               case 170 -> 126;
               case 171 -> 45;
               case 172 -> 247;
               case 173 -> 79;
               case 174 -> 235;
               case 175 -> 246;
               case 176 -> 230;
               case 177 -> 193;
               case 178 -> 97;
               case 179 -> 113;
               case 180 -> 24;
               case 181 -> 137;
               case 182 -> 222;
               case 183 -> 179;
               case 184 -> 227;
               case 185 -> 25;
               case 186 -> 110;
               case 187 -> 56;
               case 188 -> 173;
               case 189 -> 219;
               case 190 -> 241;
               case 191 -> 233;
               case 192 -> 57;
               case 193 -> 49;
               case 194 -> 70;
               case 195 -> 128;
               case 196 -> 207;
               case 197 -> 73;
               case 198 -> 252;
               case 199 -> 249;
               case 200 -> 255;
               case 201 -> 180;
               case 202 -> 184;
               case 203 -> 177;
               case 204 -> 108;
               case 205 -> 220;
               case 206 -> 150;
               case 207 -> 250;
               case 208 -> 200;
               case 209 -> 96;
               case 210 -> 229;
               case 211 -> 228;
               case 212 -> 148;
               case 213 -> 111;
               case 214 -> 40;
               case 215 -> 185;
               case 216 -> 187;
               case 217 -> 144;
               case 218 -> 48;
               case 219 -> 159;
               case 220 -> 82;
               case 221 -> 46;
               case 222 -> 115;
               case 223 -> 122;
               case 224 -> 158;
               case 225 -> 170;
               case 226 -> 37;
               case 227 -> 89;
               case 228 -> 77;
               case 229 -> 245;
               case 230 -> 156;
               case 231 -> 175;
               case 232 -> 127;
               case 233 -> 210;
               case 234 -> 11;
               case 235 -> 215;
               case 236 -> 208;
               case 237 -> 216;
               case 238 -> 213;
               case 239 -> 125;
               case 240 -> 134;
               case 241 -> 75;
               case 242 -> 51;
               case 243 -> 64;
               case 244 -> 155;
               case 245 -> 160;
               case 246 -> 55;
               case 247 -> 186;
               case 248 -> 146;
               case 249 -> 32;
               case 250 -> 112;
               case 251 -> 130;
               case 252 -> 133;
               case 253 -> 26;
               case 254 -> 139;
               default -> 248;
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

public static me.octo.client.utils.player.pathfinder.MovementSimulator.State copyDefault(me.octo.client.utils.player.pathfinder.MovementSimulator.State state, net.minecraft.world.phys.Vec3 position, net.minecraft.world.phys.Vec3 velocity, float yaw, float pitch, boolean grounded, int mask, java.lang.Object marker) {
         if (me.octo.client.utils.player.pathfinder.PackedPathfinder.Bounds.k() != 0) {
            if ((mask & 1) != 0) position = state.position;
            if ((mask & 2) != 0) velocity = state.velocity;
            if ((mask & 4) != 0) yaw = state.yaw;
            if ((mask & 8) != 0) pitch = state.pitch;
            if ((mask & 16) != 0) grounded = state.grounded;
         } else {
            grounded = (mask & 1) != 0;
         }
         return state.copy(position, velocity, yaw, pitch, grounded);
      }
}
}
