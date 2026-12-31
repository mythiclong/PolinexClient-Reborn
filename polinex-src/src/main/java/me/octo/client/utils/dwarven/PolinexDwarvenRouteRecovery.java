package me.octo.client.utils.dwarven;

import dev.jnic.PdfVaZ.JNICLoader;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Map;

public final class PolinexDwarvenRouteRecovery {
   private static final String PATHFINDER_CLASS = "me.octo.client.utils.player.pathfinder.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI";
   private static final String DISTANCE_CLASS = "me.octo.client.utils.IlIIIllIllIIIIIIIIllIIIIIlIlIIIlIllIlllIlIlIlIIIllIlIIIlIIlIlIllIllIIlllIlllIllllIlIl";
   private static final double DISTANT_ANCHOR_THRESHOLD = 64.0;
   private static final String MINECRAFT_CLASS = "net.minecraft.client.Minecraft";
   private static final String COMMAND_SENDER_CLASS = "me.octo.client.utils.player.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI";
   private static final double FORGE_X = 0.5;
   private static final double FORGE_Y = 149.0;
   private static final double FORGE_Z = -68.5;
   private static final double FORGE_ARRIVAL_RADIUS = 18.0;
   private static final long FORGE_WARP_RETRY_MS = 4500L;
   private static final long FORGE_WARP_TIMEOUT_MS = 15000L;
   private static final long POST_FORGE_NAVIGATION_MAX_MS = 120000L;
   private static final int RETRY_EVERY_TICKS = 10;
   private static final int REBUILD_EVERY_TICKS = 40;
   private static final int RESELECT_AFTER_TICKS = 160;
   private static Map<Object, PolinexDwarvenRouteRecovery.State> STATES;
   private static Map<Object, Long> LAST_RESOLVER_LOG;
   private static volatile Object pathfinder;
   private static volatile Method pathfinderResolve;
   private static volatile Object distanceHelper;
   private static volatile Method distanceToBlock;
   private static PolinexDwarvenRouteRecovery.ForgeWarpState FORGE_WARP_STATE;
   private static volatile Object minecraft;
   private static volatile Field minecraftPlayerField;
   private static volatile Method playerGetX;
   private static volatile Method playerGetY;
   private static volatile Method playerGetZ;
   private static volatile Method sendCommandMethod;

   private PolinexDwarvenRouteRecovery() {
   }

   public static void onMissing(Object var0, ArrayList var1) {
      Object target = invokeNoArg(var0, "g");
      State state = STATES.computeIfAbsent(var0, PolinexDwarvenRouteRecovery::lambda$onMissing$0);
      if (!java.util.Objects.equals(state.target, target)) {
         state.reset(target);
      }
      if (consumePostForgeRestart(var0, var1, target, state)) {
         return;
      }

      state.missingTicks++;
      if (state.missingTicks == 1 || state.missingTicks - state.lastLogTick >= 20) {
         state.lastLogTick = state.missingTicks;
         log("walkPosition unresolved: target=" + target + ", missingTicks=" + state.missingTicks + ", retries=" + state.retries
            + ", blacklisted=" + var1.size());
      }
      if (state.missingTicks != 1 && state.missingTicks % RETRY_EVERY_TICKS != 0) {
         return;
      }

      try {
         if (state.missingTicks >= RESELECT_AFTER_TICKS && target != null) {
            if (!var1.contains(target)) {
               var1.add(target);
               log("route target remained unusable; blacklisted and selecting another: " + target);
            }
            state.reset(null);
         }
         if (state.missingTicks == 1 || state.missingTicks % REBUILD_EVERY_TICKS == 0) {
            invokeNoArgStrict(var0, "j");
         }
         var0.getClass().getMethod("b", ArrayList.class).invoke(var0, var1);
         state.retries++;
         Object position = invokeNoArg(var0, "h");
         Object selected = invokeNoArg(var0, "g");
         if (position != null) {
            log("walkPosition recovered: target=" + selected + " -> " + position + " after retries=" + state.retries);
            state.reset(selected);
         } else if (!java.util.Objects.equals(target, selected)) {
            log("route reselected after null walkPosition: " + target + " -> " + selected);
            state.reset(selected);
         }
      } catch (Throwable failure) {
         log("route retry failed: " + rootMessage(failure));
      }
   }

   public static void onResolved(Object var0) {
      State state = STATES.get(var0);
      if (state == null) {
         return;
      }
      Object position = invokeNoArg(var0, "h");
      if (position != null && state.missingTicks > 0) {
         log("walkPosition resumed normally: " + position + " (previousMissingTicks=" + state.missingTicks + ")");
         state.reset(invokeNoArg(var0, "g"));
      }
   }

   public static Object resolveNearby(Object var0, Object var1) {
      if (var1 != null || var0 == null) {
         return var1;
      }
      double distance = distanceFromPlayer(var0);
      if (distance >= DISTANT_ANCHOR_THRESHOLD) {
         return handleDistantAnchor(var0, distance);
      }
      try {
         Access access = pathfinderAccess(var0.getClass());
         int[][] directions = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}, {1, 1}, {1, -1}, {-1, 1}, {-1, -1}};
         int[] heights = {0, 1, -1};
         for (int radius = 1; radius <= 3; radius++) {
            for (int dy : heights) {
               for (int[] direction : directions) {
                  Object candidate = access.offset.invoke(var0, direction[0] * radius, dy, direction[1] * radius);
                  Object resolved = access.resolve.invoke(access.pathfinder, candidate);
                  if (resolved != null) {
                     log("nearby walkPosition selected: anchor=" + var0 + ", candidate=" + candidate + ", resolved=" + resolved);
                     return resolved;
                  }
               }
            }
         }
         logThrottled(var0, "no standable point near route anchor: " + var0);
      } catch (Throwable failure) {
         logThrottled(var0, "nearby resolver unavailable: " + rootMessage(failure));
      }
      return null;
   }

   private static boolean consumePostForgeRestart(Object var0, ArrayList var1, Object var2, PolinexDwarvenRouteRecovery.State var3) {
      ForgeWarpState state = FORGE_WARP_STATE;
      if (!state.restartRoutePending || var2 == null || !String.valueOf(var2).equals(state.targetKey)) {
         return false;
      }
      state.restartRoutePending = false;
      state.postForgeNavigation = true;
      state.postForgeStartedAt = System.currentTimeMillis();
      try {
         var1.clear();
         invokeNoArgStrict(var0, "j");
         var0.getClass().getMethod("b", ArrayList.class).invoke(var0, var1);
         Object selected = invokeNoArg(var0, "g");
         Object position = invokeNoArg(var0, "h");
         var3.reset(selected);
         log("Forge arrival route restart executed: requestedTarget=" + var2 + ", selectedTarget=" + selected
            + ", walkPosition=" + position + "; navigation/pathfinding restarted from Forge");
         return true;
      } catch (Throwable failure) {
         log("Forge arrival route restart failed; allowing the normal route tick to rebuild: " + rootMessage(failure));
         return false;
      }
   }

   private static Object handleDistantAnchor(Object var0, double var1) {
      PlayerSnapshot player = playerSnapshot();
      if (player == null) {
         logThrottled(var0, "distant route anchor detected but player position is unavailable: anchor=" + var0
            + ", distance=" + formatDistance(var1) + "; using normal route recovery");
         return var0;
      }
      String key = String.valueOf(var0);
      ForgeWarpState state = FORGE_WARP_STATE;
      if (!key.equals(state.targetKey)) {
         state.reset(key);
      }

      long now = System.currentTimeMillis();
      if (state.postForgeNavigation) {
         if (now - state.postForgeStartedAt <= POST_FORGE_NAVIGATION_MAX_MS) {
            logThrottled(var0, "post-Forge navigation active for distant anchor=" + var0 + ", distance=" + formatDistance(var1)
               + "; suppressing repeated warp and continuing navigation");
            return var0;
         }
         log("post-Forge navigation window expired for " + var0 + "; a future distant-route failure may warp again");
         state.reset(key);
      }

      if (state.awaitingForgeArrival) {
         if (isAtForge(player)) {
            state.awaitingForgeArrival = false;
            state.restartRoutePending = true;
            state.arrivedAt = now;
            log("Forge landing detected at " + player + " for distant anchor=" + var0
               + "; clearing stale route state and restarting navigation/pathfinding");
            return null;
         }
         long elapsed = now - state.firstWarpAt;
         if (state.attempts < 2 && now - state.lastWarpAt >= FORGE_WARP_RETRY_MS && sendForgeWarp()) {
            state.attempts++;
            state.lastWarpAt = now;
            log("still waiting for Forge landing; resent /warp forge (attempt " + state.attempts + "/2), player=" + player);
         } else if (elapsed >= FORGE_WARP_TIMEOUT_MS) {
            log("Forge warp arrival timed out after " + elapsed + "ms; releasing the route to normal recovery");
            state.reset(key);
         } else {
            logThrottled(var0, "waiting for /warp forge arrival before route restart: player=" + player + ", target=" + var0
               + ", elapsed=" + elapsed + "ms");
         }
         return var0;
      }

      if (isAtForge(player)) {
         state.restartRoutePending = true;
         state.postForgeNavigation = true;
         state.postForgeStartedAt = now;
         log("distant route requested while already at Forge: anchor=" + var0 + ", distance=" + formatDistance(var1)
            + "; restarting navigation/pathfinding without another warp");
         return null;
      }
      if (sendForgeWarp()) {
         state.awaitingForgeArrival = true;
         state.attempts = 1;
         state.firstWarpAt = now;
         state.lastWarpAt = now;
         log("distant route anchor detected: anchor=" + var0 + ", distance=" + formatDistance(var1)
            + "; sent /warp forge immediately and paused route until Forge landing");
      } else {
         logThrottled(var0, "failed to dispatch /warp forge for distant anchor=" + var0 + "; using normal route recovery");
      }
      return var0;
   }

   private static boolean sendForgeWarp() {
      try {
         if (sendCommandMethod == null) {
            sendCommandMethod = Class.forName(COMMAND_SENDER_CLASS).getMethod("b", String.class);
            sendCommandMethod.setAccessible(true);
         }
         sendCommandMethod.invoke(null, "warp forge");
         return true;
      } catch (Throwable failure) {
         log("/warp forge dispatch failed: " + rootMessage(failure));
         return false;
      }
   }

   private static PolinexDwarvenRouteRecovery.PlayerSnapshot playerSnapshot() {
      try {
         if (minecraft == null) {
            Class<?> var0 = Class.forName(MINECRAFT_CLASS);
            minecraft = var0.getMethod("getInstance").invoke(null);
            minecraftPlayerField = var0.getField("player");
         }
         Object var1 = minecraftPlayerField.get(minecraft);
         if (var1 == null) {
            return null;
         }
         if (playerGetX == null) {
            Class<?> var2 = var1.getClass();
            playerGetX = var2.getMethod("getX");
            playerGetY = var2.getMethod("getY");
            playerGetZ = var2.getMethod("getZ");
            playerGetX.setAccessible(true);
            playerGetY.setAccessible(true);
            playerGetZ.setAccessible(true);
         }
         return new PlayerSnapshot(number(playerGetX.invoke(var1)), number(playerGetY.invoke(var1)), number(playerGetZ.invoke(var1)));
      } catch (Throwable failure) {
         // The original reports a missing snapshot for an inaccessible player. The caller logs the route context.
         return null;
      }
   }

   private static boolean isAtForge(PolinexDwarvenRouteRecovery.PlayerSnapshot var0) {
      double var1 = var0.x - FORGE_X;
      double var3 = var0.z - FORGE_Z;
      return Math.sqrt(var1 * var1 + var3 * var3) <= FORGE_ARRIVAL_RADIUS && Math.abs(var0.y - FORGE_Y) <= 12.0;
   }

   private static double number(Object var0) {
      return var0 instanceof Number ? ((Number)var0).doubleValue() : Double.NaN;
   }

   private static void logThrottled(Object var0, String var1) {
      long var2 = System.currentTimeMillis();
      Long var4 = LAST_RESOLVER_LOG.get(var0);
      if (var4 == null || var2 - var4 >= 2000L) {
         LAST_RESOLVER_LOG.put(var0, var2);
         log(var1);
      }
   }

   private static double distanceFromPlayer(Object var0) {
      try {
         if (distanceHelper == null || distanceToBlock == null) {
            Class<?> var1 = Class.forName(DISTANCE_CLASS);
            distanceHelper = var1.getField("IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl").get(null);
            try {
               distanceToBlock = var1.getMethod("b", var0.getClass(), boolean.class);
            } catch (NoSuchMethodException missing) {
               throw new NoSuchMethodException("distance b(BlockPos, boolean)");
            }
            distanceToBlock.setAccessible(true);
         }
         return number(distanceToBlock.invoke(distanceHelper, var0, false));
      } catch (Throwable failure) {
         logThrottled(var0, "distance probe unavailable: " + rootMessage(failure));
         return Double.NaN;
      }
   }

   private static String formatDistance(double var0) {
      return String.format(java.util.Locale.ROOT, "%.1f", var0);
   }

   private static PolinexDwarvenRouteRecovery.Access pathfinderAccess(Class<?> var0) throws Exception {
      if (pathfinder == null || pathfinderResolve == null) {
         Class<?> var1 = Class.forName(PATHFINDER_CLASS);
         pathfinder = var1.getField("IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI").get(null);
         try {
            pathfinderResolve = var1.getMethod("a", var0);
         } catch (NoSuchMethodException missing) {
            throw new NoSuchMethodException("pathfinder a(BlockPos)");
         }
         pathfinderResolve.setAccessible(true);
      }
      return new Access(pathfinder, pathfinderResolve, var0.getMethod("offset", int.class, int.class, int.class));
   }

   private static Object invokeNoArg(Object var0, String var1) {
      try {
         return invokeNoArgStrict(var0, var1);
      } catch (Exception failure) {
         // Optional getters report an absent value. Required actions use invokeNoArgStrict.
         return null;
      }
   }

   private static Object invokeNoArgStrict(Object var0, String var1) throws Exception {
      try {
         return var0.getClass().getMethod(var1).invoke(var0);
      } catch (NoSuchMethodException var2) {
         String var3 = var0.getClass().getName();
         throw new NoSuchMethodException(var3 + "." + var1 + "()");
      }
   }

   private static String rootMessage(Throwable var0) {
      Throwable var1 = var0;

      while (var1.getCause() != null && var1.getCause() != var1) {
         var1 = var1.getCause();
      }

      String var2 = var1.getMessage();
      return var1.getClass().getSimpleName() + (var2 == null ? "" : ": " + var2);
   }

   private static void log(String var0) {
      System.out.println("[PNX Dwarven Debug] " + var0);
   }

   static {
      $jnicLoader();
      $jnicClinit();
   }

   private record Access(Object pathfinder, Method resolve, Method offset) {
      public static void $jnicLoader() {
         JNICLoader.init();
      }

      static {
         $jnicLoader();
      }
   }

   private static final class ForgeWarpState {
      String targetKey;
      boolean awaitingForgeArrival;
      boolean restartRoutePending;
      boolean postForgeNavigation;
      int attempts;
      long firstWarpAt;
      long lastWarpAt;
      long arrivedAt;
      long postForgeStartedAt;

      void reset(String var1) {
         this.targetKey = var1;
         this.awaitingForgeArrival = false;
         this.restartRoutePending = false;
         this.postForgeNavigation = false;
         this.attempts = 0;
         this.firstWarpAt = 0L;
         this.lastWarpAt = 0L;
         this.arrivedAt = 0L;
         this.postForgeStartedAt = 0L;
      }

      public static void $jnicLoader() {
         JNICLoader.init();
      }

      static {
         $jnicLoader();
      }
   }

   private static final class PlayerSnapshot {
      final double x;
      final double y;
      final double z;

      PlayerSnapshot(double var1, double var3, double var5) {
         this.x = var1;
         this.y = var3;
         this.z = var5;
      }

      @Override
      public String toString() {
         return "(" + formatDistance(this.x) + "," + formatDistance(this.y) + "," + formatDistance(this.z) + ")";
      }

      public static void $jnicLoader() {
         JNICLoader.init();
      }

      static {
         $jnicLoader();
      }
   }

   private static final class State {
      Object target;
      int missingTicks;
      int retries;
      int lastLogTick;

      void reset(Object var1) {
         this.target = var1;
         this.missingTicks = 0;
         this.retries = 0;
         this.lastLogTick = 0;
      }

      public static void $jnicLoader() {
         JNICLoader.init();
      }

      static {
         $jnicLoader();
      }
   }

   static void $jnicClinit() {
      STATES = new java.util.WeakHashMap<>();
      LAST_RESOLVER_LOG = new java.util.WeakHashMap<>();
      FORGE_WARP_STATE = new ForgeWarpState();
   }

   public static void $jnicLoader() {
      JNICLoader.init();
   }

   private static PolinexDwarvenRouteRecovery.State lambda$onMissing$0(Object var0) {
      return new State();
   }
}
