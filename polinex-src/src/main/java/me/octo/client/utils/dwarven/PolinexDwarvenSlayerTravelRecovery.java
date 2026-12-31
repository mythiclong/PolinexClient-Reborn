package me.octo.client.utils.dwarven;

import dev.jnic.PdfVaZ.JNICLoader;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

public final class PolinexDwarvenSlayerTravelRecovery {
   private static final String PATHFINDER_CLASS = "me.octo.client.utils.player.pathfinder.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI";
   private static final String MINECRAFT_CLASS = "net.minecraft.client.Minecraft";
   private static final int GOBLIN_X = 5;
   private static final int GOBLIN_Y = 127;
   private static final int GOBLIN_Z = 151;
   private static final int GLACITE_X = -104;
   private static final int GLACITE_Y = 144;
   private static final int GLACITE_Z = 139;
   private static final double STAGE_REACHED_DISTANCE = 6.5;
   private static final double LOCAL_TARGET_DISTANCE = 36.0;
   private static final double ROUTE_ENTRY_MAX_DISTANCE = 72.0;
   private static final long IDLE_DETOUR_MS = 1650L;
   private static final int MAX_DETOURS_BEFORE_FORGE = 5;
   private static final long RESOLVE_RETRY_MS = 350L;
   private static final long LOG_THROTTLE_MS = 1500L;
   private static PolinexDwarvenSlayerTravelRecovery.RouteDefinition GOBLIN_ROUTE;
   private static PolinexDwarvenSlayerTravelRecovery.RouteDefinition GLACITE_ROUTE;
   private static PolinexDwarvenSlayerTravelRecovery.State STATE;
   private static volatile Object pathfinder;
   private static volatile Method pathfinderResolve;
   private static volatile Constructor<?> blockPosConstructor;
   private static volatile Method blockPosGetX;
   private static volatile Method blockPosGetY;
   private static volatile Method blockPosGetZ;
   private static volatile Method blockPosOffset;
   private static volatile Object minecraft;
   private static volatile Field minecraftPlayerField;
   private static volatile Method playerGetX;
   private static volatile Method playerGetY;
   private static volatile Method playerGetZ;

   private PolinexDwarvenSlayerTravelRecovery() {
   }

   public static Object resolveMovementTarget(Object var0) {
      if (var0 == null) {
         return null;
      }
      if (PolinexDwarvenSlayerRouteDispatch.isGoblinTarget(var0)) {
         return PolinexDwarvenGoblinDirectRecovery.resolveMovementTarget(var0);
      }
      try {
         Access access = access(var0.getClass());
         RouteDefinition route = routeFor(coordinate(access.getX, var0), coordinate(access.getY, var0), coordinate(access.getZ, var0));
         if (route == null) {
            if (STATE.route != null) {
               log("left Slayer staged travel; clearing route state");
               STATE.clear();
            }
            return var0;
         }
         PlayerSnapshot player = playerSnapshot();
         if (player == null) {
            logThrottled("player position unavailable; using stock Slayer target " + var0);
            return var0;
         }

         updateStateForRouteAndTeleport(route, player);
         updateMovementProgress(player);
         advanceReachedStages(player);
         if (STATE.stageIndex >= route.points.length) {
            return var0;
         }
         if (STATE.awaitingForgeEntry) {
            logThrottled("player is outside the offline " + route.name + " route entry (nearestStageDistance="
               + oneDecimal(STATE.routeEntryDistance) + "); allowing stock Forge warp before staged travel");
            return var0;
         }

         int[] stage = route.points[STATE.stageIndex];
         long idle = System.currentTimeMillis() - STATE.lastProgressAt;
         int detour = (int)(idle / IDLE_DETOUR_MS);
         if (detour > STATE.detourAttempt) {
            STATE.detourAttempt = detour;
            STATE.cachedResolved = null;
            if (detour > MAX_DETOURS_BEFORE_FORGE) {
               if (!STATE.allowForgeRecovery) {
                  STATE.allowForgeRecovery = true;
                  log("staged Slayer travel exhausted local detours; allowing stock Forge-warp recovery");
               }
            } else {
               log("no movement toward " + route.name + " stage " + STATE.stageIndex + "/" + (route.points.length - 1)
                  + " for " + idle + "ms; trying local detour " + detour + "/" + MAX_DETOURS_BEFORE_FORGE);
            }
         }
         if (STATE.allowForgeRecovery) {
            return var0;
         }

         double remaining = distance(player, stage[0], stage[1], stage[2]);
         Object anchor = remaining > LOCAL_TARGET_DISTANCE
            ? projectedLocalAnchor(access, player, stage, STATE.detourAttempt)
            : newBlockPos(access, stage[0], stage[1], stage[2]);
         boolean walk = stage[3] == 1;
         Object resolved = resolveCached(access, anchor, walk, player);
         if (resolved == null) {
            if (walk && remaining <= 52.0) {
               logThrottled("path cache has no state for verified WALK stage " + format(stage) + "; using supplied route coordinate directly");
               return newBlockPos(access, stage[0], stage[1], stage[2]);
            }
            logThrottled("no cached standable point around local Slayer anchor " + anchor + "; using local anchor while chunks populate");
            return anchor;
         }
         logTargetIfChanged(route, player, stage, anchor, resolved, remaining, idle);
         return resolved;
      } catch (Throwable failure) {
         logThrottled("staged Slayer route failed: " + rootMessage(failure));
         return var0;
      }
   }

   private static void updateStateForRouteAndTeleport(
      PolinexDwarvenSlayerTravelRecovery.RouteDefinition var0, PolinexDwarvenSlayerTravelRecovery.PlayerSnapshot var1
   ) {
      boolean var2 = STATE.route != var0;
      boolean var3 = STATE.hasPlayer && distance(var1, STATE.lastX, STATE.lastY, STATE.lastZ) > 48.0;
      if (var2 || var3) {
         STATE.route = var0;
         STATE.stageIndex = chooseInitialStage(var0, var1);
         STATE.detourAttempt = 0;
         STATE.allowForgeRecovery = false;
         STATE.bestStageDistance = Double.POSITIVE_INFINITY;
         STATE.lastProgressAt = System.currentTimeMillis();
         STATE.cachedAnchor = null;
         STATE.cachedResolved = null;
         STATE.lastLoggedTarget = null;
         int[] var4 = var0.points[STATE.stageIndex];
         STATE.routeEntryDistance = distance(var1, var4[0], var4[1], var4[2]);
         STATE.awaitingForgeEntry = STATE.routeEntryDistance > ROUTE_ENTRY_MAX_DISTANCE;
         log((var2 ? "started offline " : "teleport detected; restarted offline ") + var0.name
            + " staged route at stage " + STATE.stageIndex + "/" + (var0.points.length - 1)
            + ", player=" + var1 + ", entryDistance=" + oneDecimal(STATE.routeEntryDistance)
            + ", awaitingForgeEntry=" + STATE.awaitingForgeEntry);
      }
   }

   private static int chooseInitialStage(PolinexDwarvenSlayerTravelRecovery.RouteDefinition var0, PolinexDwarvenSlayerTravelRecovery.PlayerSnapshot var1) {
      int var2 = 0;
      double var3 = Double.POSITIVE_INFINITY;
      for (int var5 = 0; var5 < var0.points.length; var5++) {
         int[] var6 = var0.points[var5];
         double var7 = distance(var1, var6[0], var6[1], var6[2]);
         if (var7 < var3) {
            var2 = var5;
            var3 = var7;
         }
      }
      if (var3 <= STAGE_REACHED_DISTANCE && var2 < var0.points.length - 1) {
         var2++;
      }
      return var2;
   }

   private static void updateMovementProgress(PolinexDwarvenSlayerTravelRecovery.PlayerSnapshot var0) {
      long var1 = System.currentTimeMillis();
      if (!STATE.hasPlayer) {
         STATE.hasPlayer = true;
         STATE.lastProgressAt = var1;
         STATE.lastX = var0.x;
         STATE.lastY = var0.y;
         STATE.lastZ = var0.z;
         return;
      }
      if (distance(var0, STATE.lastX, STATE.lastY, STATE.lastZ) >= 0.65) {
         STATE.lastX = var0.x;
         STATE.lastY = var0.y;
         STATE.lastZ = var0.z;
         STATE.lastProgressAt = var1;
         STATE.detourAttempt = 0;
         STATE.allowForgeRecovery = false;
      }
      if (STATE.stageIndex < STATE.route.points.length) {
         int[] var3 = STATE.route.points[STATE.stageIndex];
         double var4 = distance(var0, var3[0], var3[1], var3[2]);
         if (var4 + 0.75 < STATE.bestStageDistance) {
            STATE.bestStageDistance = var4;
            STATE.lastProgressAt = var1;
            STATE.detourAttempt = 0;
            STATE.allowForgeRecovery = false;
         }
      }
   }

   private static void advanceReachedStages(PolinexDwarvenSlayerTravelRecovery.PlayerSnapshot var0) {
      while (STATE.stageIndex < STATE.route.points.length) {
         int[] var1 = STATE.route.points[STATE.stageIndex];
         if (distance(var0, var1[0], var1[1], var1[2]) > STAGE_REACHED_DISTANCE) {
            break;
         }
         log("reached " + STATE.route.name + " stage " + STATE.stageIndex + ": (" + var1[0] + "," + var1[1] + "," + var1[2] + ")");
         STATE.stageIndex++;
         STATE.detourAttempt = 0;
         STATE.allowForgeRecovery = false;
         STATE.bestStageDistance = Double.POSITIVE_INFINITY;
         STATE.lastProgressAt = System.currentTimeMillis();
         STATE.cachedAnchor = null;
         STATE.cachedResolved = null;
      }
   }

   private static Object projectedLocalAnchor(
      PolinexDwarvenSlayerTravelRecovery.Access var0, PolinexDwarvenSlayerTravelRecovery.PlayerSnapshot var1, int[] var2, int var3
   ) throws Exception {
      double var4 = var2[0] + 0.5 - var1.x;
      double var6 = var2[2] + 0.5 - var1.z;
      double var8 = Math.sqrt(var4 * var4 + var6 * var6);
      if (var8 < 0.001) {
         return newBlockPos(var0, var2[0], var2[1], var2[2]);
      }
      double var10 = Math.min(30.0, Math.max(18.0, var8 - 5.0));
      double var12 = 0.0;
      if (var3 > 0) {
         int var14 = (var3 - 1) % 4;
         var10 = var14 % 2 == 0 ? 22.0 : 26.0;
         var12 = Math.toRadians(switch (var14) {
            case 0 -> 24.0;
            case 1 -> -24.0;
            case 2 -> 42.0;
            default -> -42.0;
         });
      }
      double var15 = var4 / var8;
      double var17 = var6 / var8;
      int var19 = (int)Math.floor(var1.x + (var15 * Math.cos(var12) - var17 * Math.sin(var12)) * var10);
      int var20 = (int)Math.floor(var1.z + (var15 * Math.sin(var12) + var17 * Math.cos(var12)) * var10);
      int var21 = (int)Math.floor(var1.y);
      int var22 = (int)Math.round(var1.y + (var2[1] - var1.y) * Math.min(1.0, var10 / var8));
      return newBlockPos(var0, var19, clamp(var22, var21 - 10, var21 + 10), var20);
   }

   private static Object resolveCached(
      PolinexDwarvenSlayerTravelRecovery.Access var0, Object var1, boolean var2, PolinexDwarvenSlayerTravelRecovery.PlayerSnapshot var3
   ) throws Exception {
      long var4 = System.currentTimeMillis();
      if (STATE.cachedAnchor != null && sameBlock(var0, STATE.cachedAnchor, var1)
         && var4 - STATE.cachedAt < (STATE.cachedResolved == null ? RESOLVE_RETRY_MS : 1000L)) {
         return STATE.cachedResolved;
      }
      Object var6 = var0.resolve.invoke(var0.pathfinder, var1);
      if (var6 == null) {
         var6 = searchNearby(var0, var1, var2, var3);
      }
      STATE.cachedAnchor = var1;
      STATE.cachedResolved = var6;
      STATE.cachedAt = var4;
      return var6;
   }

   private static Object searchNearby(
      PolinexDwarvenSlayerTravelRecovery.Access var0, Object var1, boolean var2, PolinexDwarvenSlayerTravelRecovery.PlayerSnapshot var3
   ) throws Exception {
      int[] var4 = var2 ? new int[]{1, 2, 3, 4} : new int[]{1, 2, 3, 4, 6, 8};
      int[] var5 = {0, 1, -1, 2, -2, 4, -4, 6, -6};
      int[][] var6 = {
         {1, 0}, {-1, 0}, {0, 1}, {0, -1},
         {1, 1}, {1, -1}, {-1, 1}, {-1, -1},
         {2, 1}, {2, -1}, {-2, 1}, {-2, -1},
         {1, 2}, {1, -2}, {-1, 2}, {-1, -2}
      };
      for (int var7 : var4) {
         for (int var8 : var5) {
            for (int[] var9 : var6) {
               int var10 = normalize(var9[0], var9[1], var7, true);
               int var11 = normalize(var9[0], var9[1], var7, false);
               Object var12 = var0.offset.invoke(var1, var10, var8, var11);
               Object var13 = var0.resolve.invoke(var0.pathfinder, var12);
               if (var13 != null) {
                  return var13;
               }
            }
         }
      }
      return null;
   }

   private static int normalize(int var0, int var1, int var2, boolean var3) {
      int var4 = Math.max(1, Math.max(Math.abs(var0), Math.abs(var1)));
      return (var3 ? var0 : var1) * var2 / var4;
   }

   private static void logTargetIfChanged(
      PolinexDwarvenSlayerTravelRecovery.RouteDefinition var0,
      PolinexDwarvenSlayerTravelRecovery.PlayerSnapshot var1,
      int[] var2,
      Object var3,
      Object var4,
      double var5,
      long var7
   ) {
      long var9 = System.currentTimeMillis();
      String var11 = STATE.stageIndex + ":" + var4;
      if (!var11.equals(STATE.lastLoggedTarget) || var9 - STATE.lastLogAt >= 2500L) {
         STATE.lastLoggedTarget = var11;
         STATE.lastLogAt = var9;
         log("route=" + var0.name + ", stage=" + STATE.stageIndex + "/" + (var0.points.length - 1)
            + " (" + var2[0] + "," + var2[1] + "," + var2[2] + "), player=" + var1
            + ", stageDistance=" + oneDecimal(var5) + ", localAnchor=" + var3 + ", resolved=" + var4
            + ", idleMs=" + var7 + ", detour=" + STATE.detourAttempt);
      }
   }

   private static PolinexDwarvenSlayerTravelRecovery.RouteDefinition routeFor(int var0, int var1, int var2) {
      if (var0 == GOBLIN_X && var1 == GOBLIN_Y && var2 == GOBLIN_Z) {
         return GOBLIN_ROUTE;
      }
      return var0 == GLACITE_X && var1 == GLACITE_Y && var2 == GLACITE_Z ? GLACITE_ROUTE : null;
   }

   private static PolinexDwarvenSlayerTravelRecovery.Access access(Class<?> var0) throws Exception {
      if (pathfinder == null || pathfinderResolve == null) {
         Class<?> var1 = Class.forName(PATHFINDER_CLASS);
         pathfinder = var1.getField("IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI").get(null);
         pathfinderResolve = var1.getMethod("a", var0);
         pathfinderResolve.setAccessible(true);
      }
      if (blockPosConstructor == null) {
         blockPosConstructor = var0.getConstructor(int.class, int.class, int.class);
         blockPosConstructor.setAccessible(true);
         blockPosGetX = var0.getMethod("getX");
         blockPosGetY = var0.getMethod("getY");
         blockPosGetZ = var0.getMethod("getZ");
         blockPosOffset = var0.getMethod("offset", int.class, int.class, int.class);
         blockPosGetX.setAccessible(true);
         blockPosGetY.setAccessible(true);
         blockPosGetZ.setAccessible(true);
         blockPosOffset.setAccessible(true);
      }
      return new Access(pathfinder, pathfinderResolve, blockPosConstructor, blockPosGetX, blockPosGetY, blockPosGetZ, blockPosOffset);
   }

   private static PolinexDwarvenSlayerTravelRecovery.PlayerSnapshot playerSnapshot() throws Exception {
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
   }

   private static Object newBlockPos(PolinexDwarvenSlayerTravelRecovery.Access var0, int var1, int var2, int var3) throws Exception {
      return var0.constructor.newInstance(var1, var2, var3);
   }

   private static int coordinate(Method var0, Object var1) throws Exception {
      if (var0 == null) {
         throw new NullPointerException();
      }
      Object var2 = var0.invoke(var1);
      if (var2 == null) {
         throw new NullPointerException();
      }
      if (!(var2 instanceof Number)) {
         throw new ClassCastException("");
      }
      return ((Number)var2).intValue();
   }

   private static double number(Object var0) {
      if (var0 == null) {
         throw new NullPointerException();
      }
      if (!(var0 instanceof Number)) {
         throw new ClassCastException("");
      }
      return ((Number)var0).doubleValue();
   }

   private static boolean sameBlock(PolinexDwarvenSlayerTravelRecovery.Access var0, Object var1, Object var2) throws Exception {
      return coordinate(var0.getX, var1) == coordinate(var0.getX, var2)
         && coordinate(var0.getY, var1) == coordinate(var0.getY, var2)
         && coordinate(var0.getZ, var1) == coordinate(var0.getZ, var2);
   }

   private static double distance(PolinexDwarvenSlayerTravelRecovery.PlayerSnapshot var0, int var1, int var2, int var3) {
      return distance(var0, var1 + 0.5, var2, var3 + 0.5);
   }

   private static double distance(PolinexDwarvenSlayerTravelRecovery.PlayerSnapshot var0, double var1, double var3, double var5) {
      double var7 = var1 - var0.x;
      double var9 = var3 - var0.y;
      double var11 = var5 - var0.z;
      return Math.sqrt(var7 * var7 + var9 * var9 + var11 * var11);
   }

   private static int clamp(int var0, int var1, int var2) {
      return Math.max(var1, Math.min(var2, var0));
   }

   private static String format(int[] var0) {
      return "(" + var0[0] + "," + var0[1] + "," + var0[2] + ")";
   }

   private static String oneDecimal(double var0) {
      return String.format(java.util.Locale.ROOT, "%.1f", var0);
   }

   private static String rootMessage(Throwable var0) {
      Throwable var1 = var0;

      while (var1.getCause() != null && var1.getCause() != var1) {
         var1 = var1.getCause();
      }

      String var2 = var1.getMessage();
      return var1.getClass().getSimpleName() + (var2 == null ? "" : ": " + var2);
   }

   private static void logThrottled(String var0) {
      long var1 = System.currentTimeMillis();
      if (!var0.equals(STATE.lastGenericLog) || var1 - STATE.lastGenericLogAt >= LOG_THROTTLE_MS) {
         STATE.lastGenericLog = var0;
         STATE.lastGenericLogAt = var1;
         log(var0);
      }
   }

   private static void log(String var0) {
      System.out.println("[PNX Dwarven Slayer Route] " + var0);
   }

   static {
      $jnicLoader();
      $jnicClinit();
   }

   private static final class Access {
      final Object pathfinder;
      final Method resolve;
      final Constructor<?> constructor;
      final Method getX;
      final Method getY;
      final Method getZ;
      final Method offset;

      Access(Object var1, Method var2, Constructor<?> var3, Method var4, Method var5, Method var6, Method var7) {
         this.pathfinder = var1;
         this.resolve = var2;
         this.constructor = var3;
         this.getX = var4;
         this.getY = var5;
         this.getZ = var6;
         this.offset = var7;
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
         return "(" + oneDecimal(this.x) + "," + oneDecimal(this.y) + "," + oneDecimal(this.z) + ")";
      }

      public static void $jnicLoader() {
         JNICLoader.init();
      }

      static {
         $jnicLoader();
      }
   }

   private static final class RouteDefinition {
      final String name;
      final int[][] points;

      RouteDefinition(String var1, int[][] var2) {
         this.name = var1;
         this.points = var2;
      }
   }

   private static final class State {
      PolinexDwarvenSlayerTravelRecovery.RouteDefinition route;
      int stageIndex;
      int detourAttempt;
      boolean allowForgeRecovery;
      boolean awaitingForgeEntry;
      boolean hasPlayer;
      double lastX;
      double lastY;
      double lastZ;
      double bestStageDistance = Double.POSITIVE_INFINITY;
      double routeEntryDistance = Double.POSITIVE_INFINITY;
      long lastProgressAt;
      Object cachedAnchor;
      Object cachedResolved;
      long cachedAt;
      String lastLoggedTarget;
      long lastLogAt;
      String lastGenericLog;
      long lastGenericLogAt;

      void clear() {
         this.route = null;
         this.stageIndex = 0;
         this.detourAttempt = 0;
         this.allowForgeRecovery = false;
         this.awaitingForgeEntry = false;
         this.bestStageDistance = Double.POSITIVE_INFINITY;
         this.routeEntryDistance = Double.POSITIVE_INFINITY;
         this.lastProgressAt = 0L;
         this.cachedAnchor = null;
         this.cachedResolved = null;
         this.lastLoggedTarget = null;
      }

      public static void $jnicLoader() {
         JNICLoader.init();
      }

      static {
         $jnicLoader();
      }
   }

   static void $jnicClinit() {
      GOBLIN_ROUTE = new RouteDefinition("Goblin Slayer", new int[][] {
         {-1, 148, -70, 1},
         {4, 146, -32, 1},
         {44, 135, 17, 1},
         {13, 127, 37, 1},
         {10, 127, 68, 0},
         {9, 127, 99, 0},
         {7, 127, 128, 0},
         {5, 127, 151, 1}
      });
      GLACITE_ROUTE = new RouteDefinition("Glacite Walker Slayer", new int[][] {
         {-10, 148, -64, 1},
         {-10, 148, -52, 1},
         {-4, 146, -41, 1},
         {-19, 144, -18, 1},
         {-65, 138, 11, 1},
         {-102, 147, 2, 1},
         {-151, 148, 22, 1},
         {-119, 149, 72, 1},
         {-97, 152, 79, 1},
         {-90, 155, 82, 1},
         {-95, 151, 108, 0},
         {-100, 147, 130, 0},
         {-104, 144, 139, 1}
      });
      STATE = new State();
   }

   public static void $jnicLoader() {
      JNICLoader.init();
   }
}
