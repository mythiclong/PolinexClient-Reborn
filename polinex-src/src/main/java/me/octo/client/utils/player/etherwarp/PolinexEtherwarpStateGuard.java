package me.octo.client.utils.player.etherwarp;

import dev.jnic.PdfVaZ.JNICLoader;
import java.lang.reflect.Field;
import java.util.Map;

public final class PolinexEtherwarpStateGuard {
   private static final long DEBUG_AFTER_MS = 750L;
   private static final long DEBUG_INTERVAL_MS = 1500L;
   private static final long STALL_RECOVERY_MS = 4500L;
   private static final long RECOVERY_COOLDOWN_MS = 3500L;
   private static final String RESET_METHOD = "o";
   private static final String PENDING_TELEPORT_FIELD = "IIllIlIlIIIIIIIIIlIlIlIIllllIIlllIlllIlIIIlIllIIIIIlllIIIlllIIIIllIlIlllIlIIllIIIlIlI";
   private static final String LAST_PLAYER_POSITION_FIELD = "lIlllllIIIIlllllIlIIIIIIIllllIlIllIllIIlIIIIIIIIIlIlIIIlIIlIlIIIlIlllIllIIllIllIllllI";
   private static final String CACHED_AIM_FIELD = "IlllllIllIlIIlIllllIlIlIIlIIllIlIIlIIllIlllllllllIlIIlIIlIlIlIIIllIlIllllIIIlIIlllIIl";
   private static final String TELEPORT_ORIGIN_FIELD = "IlllIIllIlIllIIllIIIIlIlIllIlIIlllIIIIlIIIIIIIIIIlIlIIlllIllIlIlIlIllIIllIIlIIlIllllI";
   private static final String AUXILIARY_AIM_FIELD = "lIIIIIlIlIIIIIIlIIlIIIlIlIIIllIlIIlIlIlllIllIllIIIlIlIllIlIlIlIIIIIIIIIllIIIlIIIIllII";
   private static final String MOVE_STEP_FIELD = "lIllllIIIIIIlIlIIlIIlIlIllIIIlllllIlllIIIIlIlllIIIlIIlIIllllIllllIllIlIIllIlIllIIIlII";
   private static final String SIDE_STEP_FIELD = "IIIllIIlIIlllllIlIlIIIIllIIIIlIlIlllIlIlIlIlIIlIIIlIIllIllIIIIIllllllIlIlIIIIIIIlllll";
   private static final String RETRY_FIELD = "IIllIIllIllIIlIlIlIllIlIIlIIlIIlIIIIIlIIIIIllIllIIIIIllllIIIlIIllllIIIIllIIllIllIllll";
   private static final String FAILURE_FIELD = "lIIlIIIIIIIIIIlIlllIlIlIIlllIlIllIIIIIlllIlIlIlllIIIlIlllllllllllllllllllIIIllIIIlIIl";
   private static Map<Object, PolinexEtherwarpStateGuard.State> STATES;
   private static Map<Class<?>, PolinexEtherwarpStateGuard.Access> ACCESS;

   private PolinexEtherwarpStateGuard() {
   }

   public static void before(Object var0, Object var1) {
      if (var0 == null || var1 == null) {
         return;
      }

      long var2 = System.currentTimeMillis();
      synchronized (STATES) {
         State var4 = STATES.computeIfAbsent(var0, PolinexEtherwarpStateGuard::lambda$before$0);
         String var5 = snapshot(var0);
         if (!var1.equals(var4.target)) {
            if (var4.target != null) {
               resetHandler(var0);
               var5 = snapshot(var0);
               log("target transition fully reset shared state: " + var4.target + " -> " + var1);
            } else if (readBoolean(var0, PENDING_TELEPORT_FIELD)) {
               writeBoolean(var0, PENDING_TELEPORT_FIELD, false);
               var5 = snapshot(var0);
               log("first target cleared stale pending-teleport latch: " + var1);
            }

            var4.target = var1;
            var4.snapshot = var5;
            var4.startedAt = var2;
            var4.lastProgressAt = var2;
            var4.lastDebugAt = 0L;
            var4.lastRecoveryAt = 0L;
            var4.recoveries = 0;
            var4.completed = false;
            var4.forceFailure = false;
            var4.completedAt = 0L;
            log("target=" + var1 + " started; " + var5);
            return;
         }

         if (!var5.equals(var4.snapshot)) {
            var4.snapshot = var5;
            var4.lastProgressAt = var2;
         }

         if (var4.completed) {
            if (var2 - var4.completedAt >= DEBUG_AFTER_MS) {
               var4.startedAt = var2;
               var4.lastProgressAt = var2;
               var4.lastDebugAt = 0L;
               var4.lastRecoveryAt = 0L;
               var4.recoveries = 0;
               var4.completed = false;
               log("same target=" + var1 + " started a new etherwarp cycle");
            }
            return;
         }

         long var6 = var2 - var4.lastProgressAt;
         if (var6 >= STALL_RECOVERY_MS && var2 - var4.lastRecoveryAt >= RECOVERY_COOLDOWN_MS) {
            log("STALL target=" + var1 + " idle=" + var6 + "ms; resetting state machine; " + var5);
            var4.lastRecoveryAt = var2;
            ++var4.recoveries;
            resetHandler(var0);
            var4.snapshot = snapshot(var0);
            var4.lastProgressAt = var2;
            if (var4.recoveries >= 3) {
               var4.forceFailure = true;
            }
         } else if (var6 >= DEBUG_AFTER_MS && var2 - var4.lastDebugAt >= DEBUG_INTERVAL_MS) {
            var4.lastDebugAt = var2;
            log("waiting target=" + var1 + " elapsed=" + (var2 - var4.startedAt) + "ms idle=" + var6 + "ms; " + var5);
         }
      }
   }

   public static boolean after(Object var0, Object var1, boolean var2) {
      if (var0 == null || var1 == null) {
         return var2;
      }

      long var3 = System.currentTimeMillis();
      synchronized (STATES) {
         State var5 = STATES.computeIfAbsent(var0, PolinexEtherwarpStateGuard::lambda$after$1);
         String var6 = snapshot(var0);
         if (!var6.equals(var5.snapshot)) {
            var5.snapshot = var6;
            var5.lastProgressAt = var3;
         }

         if (var2 && !var5.completed) {
            log("target=" + var1 + " completed in " + (var3 - var5.startedAt) + "ms (recoveries=" + var5.recoveries + "); " + var6);
            var5.completed = true;
            var5.completedAt = var3;
            resetHandler(var0);
            var5.snapshot = snapshot(var0);
         } else if (!var2 && var5.forceFailure) {
            var5.forceFailure = false;
            writeBoolean(var0, FAILURE_FIELD, true);
            log("target=" + var1 + " exceeded recovery budget; marking failed so the macro can reselect");
         } else if (readBoolean(var0, FAILURE_FIELD)) {
            log("target=" + var1 + " marked failed; " + var6);
         }

         return var2;
      }
   }

   public static void onInternalReset(Object var0) {
      if (readBoolean(var0, PENDING_TELEPORT_FIELD)) {
         // The caller writes the flag after this notification.
         log("clearing stale pending-teleport flag during internal reset");
      }
   }

   private static void resetHandler(Object var0) {
      try {
         java.lang.reflect.Method var1 = var0.getClass().getDeclaredMethod(RESET_METHOD);
         var1.setAccessible(true);
         var1.invoke(var0);
         releaseSharedInputState();
      } catch (ReflectiveOperationException var2) {
         log("watchdog reset failed: " + var2.getClass().getSimpleName() + ": " + var2.getMessage());
      }
   }

   private static void releaseSharedInputState() {
      invokeSingletonNoArg("me.octo.client.utils.player.llIIlllIIllIlllllllIllIlIIIIllllllIlIlIIllllllIllllIIIIlIIIlllllIlllIlIIlIlIllIIIlIIl", "p");
      invokeSingletonNoArg("me.octo.client.utils.player.lllIlIIllIlIIIIIllllIllIlllllIlIIIIIIlIlIllIIlIIlllIllIlllllIIIIIIlIIIIIlIllllIlllIll", "h");
   }

   private static void invokeSingletonNoArg(String var0, String var1) {
      try {
         Class<?> var2 = Class.forName(var0);
         for (Field var3 : var2.getDeclaredFields()) {
            if (java.lang.reflect.Modifier.isStatic(var3.getModifiers()) && var3.getType() == var2) {
               var3.setAccessible(true);
               Object var4 = var3.get(null);
               if (var4 != null) {
                  java.lang.reflect.Method var5 = var2.getDeclaredMethod(var1);
                  var5.setAccessible(true);
                  var5.invoke(var4);
                  return;
               }
            }
         }
      } catch (ReflectiveOperationException | LinkageError var6) {
         // An unavailable controller does not prevent the second release in the original.
         return;
      }
   }

   private static String snapshot(Object var0) {
      try {
         Access var1 = access(var0.getClass());
         return "pendingTeleport=" + var1.pendingTeleport.getBoolean(var0)
            + ", lastPos=" + compact(var1.lastPlayerPosition.get(var0))
            + ", cachedAim=" + compact(var1.cachedAim.get(var0))
            + ", teleportOrigin=" + compact(var1.teleportOrigin.get(var0))
            + ", auxiliaryAim=" + compact(var1.auxiliaryAim.get(var0))
            + ", moveStep=" + var1.moveStep.getInt(var0)
            + ", sideStep=" + var1.sideStep.getInt(var0)
            + ", retries=" + var1.retries.getInt(var0)
            + ", failed=" + var1.failure.getBoolean(var0);
      } catch (ReflectiveOperationException | RuntimeException var2) {
         return "snapshotUnavailable=" + var2.getClass().getSimpleName();
      }
   }

   private static String compact(Object var0) {
      String var1 = String.valueOf(var0);
      return var1.length() > 96 ? var1.substring(0, 93) + "..." : var1;
   }

   private static boolean readBoolean(Object var0, String var1) {
      try {
         return field(var0.getClass(), var1).getBoolean(var0);
      } catch (ReflectiveOperationException | RuntimeException var2) {
         return false;
      }
   }

   private static void writeBoolean(Object var0, String var1, boolean var2) {
      try {
         field(var0.getClass(), var1).setBoolean(var0, var2);
      } catch (ReflectiveOperationException | RuntimeException var3) {
         // Absent and non-primitive fields remain untouched.
         return;
      }
   }

   private static Access access(Class<?> var0) throws ReflectiveOperationException {
      synchronized (ACCESS) {
         Access var1 = ACCESS.get(var0);
         if (var1 == null) {
            var1 = new Access(
               field(var0, PENDING_TELEPORT_FIELD),
               field(var0, LAST_PLAYER_POSITION_FIELD),
               field(var0, CACHED_AIM_FIELD),
               field(var0, TELEPORT_ORIGIN_FIELD),
               field(var0, AUXILIARY_AIM_FIELD),
               field(var0, MOVE_STEP_FIELD),
               field(var0, SIDE_STEP_FIELD),
               field(var0, RETRY_FIELD),
               field(var0, FAILURE_FIELD)
            );
            ACCESS.put(var0, var1);
         }
         return var1;
      }
   }

   private static Field field(Class<?> var0, String var1) throws NoSuchFieldException {
      Field var2 = var0.getDeclaredField(var1);
      var2.setAccessible(true);
      return var2;
   }

   private static void log(String var0) {
      System.out.println("[PNX Etherwarp Debug] " + var0);
   }

   private static State lambda$before$0(Object var0) {
      return new State();
   }

   private static State lambda$after$1(Object var0) {
      return new State();
   }

   static void $jnicClinit() {
      STATES = new java.util.WeakHashMap<>();
      ACCESS = new java.util.WeakHashMap<>();
   }

   public static void $jnicLoader() {
      JNICLoader.init();
   }

   static {
      $jnicLoader();
      $jnicClinit();
   }

   private record Access(
      Field pendingTeleport,
      Field lastPlayerPosition,
      Field cachedAim,
      Field teleportOrigin,
      Field auxiliaryAim,
      Field moveStep,
      Field sideStep,
      Field retries,
      Field failure
   ) {
      public static void $jnicLoader() {
         JNICLoader.init();
      }

      static {
         $jnicLoader();
      }
   }

   private static final class State {
      Object target;
      String snapshot;
      long startedAt;
      long lastProgressAt;
      long lastDebugAt;
      long lastRecoveryAt;
      int recoveries;
      boolean completed;
      boolean forceFailure;
      long completedAt;
   }
}
