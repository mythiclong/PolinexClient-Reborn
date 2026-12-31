package me.octo.client.utils.dwarven;

import dev.jnic.PdfVaZ.JNICLoader;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PolinexDwarvenGoblinDirectRecovery {
   private static final String PATHFINDER_CLASS = "me.octo.client.utils.player.pathfinder.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI";
   private static final String MINECRAFT_CLASS = "net.minecraft.client.Minecraft";
   private static final int GOBLIN_X = 5;
   private static final int GOBLIN_Y = 127;
   private static final int GOBLIN_Z = 151;
   private static final int GLACITE_X = -104;
   private static final int GLACITE_Y = 144;
   private static final int GLACITE_Z = 139;
   private static final double STAGE_REACHED_DISTANCE = 6.5;
   private static final double ROUTE_ENTRY_MAX_DISTANCE = 72.0;
   private static final double LOCAL_TARGET_DISTANCE = 36.0;
   private static final long IDLE_DETOUR_MS = 1650L;
   private static final int MAX_DETOURS_BEFORE_FORGE = 5;
   private static final long RESOLVE_RETRY_MS = 350L;
   private static final long LOG_THROTTLE_MS = 1500L;
   private static final int GOBLIN_DIRECT_STAGE = 5;
   private static final int DIRECT_MAX_EXPANDED = 9000;
   private static final int DIRECT_MAX_RADIUS = 58;
   private static final int DIRECT_FRONTIER_DISTANCE = 42;
   private static final int DIRECT_MAX_VERTICAL = 24;
   private static final int DIRECT_CHECKPOINT_STEPS = 3;
   private static final double DIRECT_CHECKPOINT_REACHED = 2.6;
   private static final long DIRECT_CHECKPOINT_MAX_AGE_MS = 3000L;
   private static final long DIRECT_REPLAN_MIN_INTERVAL_MS = 180L;
   private static final long DIRECT_NO_PATH_FORGE_MS = 8000L;
   private static final double GOBLIN_FALL_Y = 105.0;
   private static PolinexDwarvenGoblinDirectRecovery.RouteDefinition GOBLIN_ROUTE;
   private static PolinexDwarvenGoblinDirectRecovery.RouteDefinition GLACITE_ROUTE;
   private static PolinexDwarvenGoblinDirectRecovery.State STATE;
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
   private static volatile PolinexDwarvenGoblinDirectRecovery.LiveWorldAccess liveWorldAccess;

   private PolinexDwarvenGoblinDirectRecovery() {
   }

   public static Object resolveMovementTarget(Object var0) {
      if (var0 == null) {
         return null;
      }
      try {
         Access access = access(var0.getClass());
         RouteDefinition route = routeFor(coordinate(access.getX, var0), coordinate(access.getY, var0), coordinate(access.getZ, var0));
         if (route == null) {
            if (STATE.route != null) {
               log("left Slayer travel; clearing route state");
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
               + oneDecimal(STATE.routeEntryDistance) + "); allowing stock Forge warp before travel");
            return var0;
         }

         if (route == GOBLIN_ROUTE && STATE.stageIndex >= GOBLIN_DIRECT_STAGE) {
            return resolveGoblinDirect(access, player, var0);
         }
         return resolveStagedTarget(access, route, player, var0);
      } catch (Throwable failure) {
         logThrottled("Slayer route recovery failed: " + rootMessage(failure));
         return var0;
      }
   }

   private static Object resolveStagedTarget(
      PolinexDwarvenGoblinDirectRecovery.Access var0,
      PolinexDwarvenGoblinDirectRecovery.RouteDefinition var1,
      PolinexDwarvenGoblinDirectRecovery.PlayerSnapshot var2,
      Object var3
   ) throws Exception {
      int[] stage = var1.points[STATE.stageIndex];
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
            log("no movement toward " + var1.name + " stage " + STATE.stageIndex + "/" + (var1.points.length - 1)
               + " for " + idle + "ms; trying local detour " + detour + "/" + MAX_DETOURS_BEFORE_FORGE);
         }
      }
      if (STATE.allowForgeRecovery) {
         return var3;
      }

      double remaining = distance(var2, stage[0], stage[1], stage[2]);
      Object anchor = remaining > LOCAL_TARGET_DISTANCE
         ? projectedLocalAnchor(var0, var2, stage, STATE.detourAttempt)
         : newBlockPos(var0, stage[0], stage[1], stage[2]);
      boolean walk = stage[3] == 1;
      Object resolved = resolveCached(var0, anchor, walk, var2);
      if (resolved == null) {
         if (walk && remaining <= 52.0) {
            logThrottled("path cache has no state for verified WALK stage " + format(stage) + "; using supplied route coordinate directly");
            return newBlockPos(var0, stage[0], stage[1], stage[2]);
         }
         logThrottled("no cached standable point around local Slayer anchor " + anchor + "; using local anchor while chunks populate");
         return anchor;
      }
      logTargetIfChanged(var1, var2, stage, anchor, resolved, remaining, idle);
      return resolved;
   }

   private static Object resolveGoblinDirect(
      PolinexDwarvenGoblinDirectRecovery.Access var0, PolinexDwarvenGoblinDirectRecovery.PlayerSnapshot var1, Object var2
   ) throws Exception {
      if (var1.y < GOBLIN_FALL_Y) {
         STATE.allowForgeRecovery = true;
         STATE.directCheckpoint = null;
         logThrottled("unsafe vertical drop detected at y=" + oneDecimal(var1.y) + "; abandoning direct route and allowing stock Forge-warp recovery");
         return var2;
      }

      long now = System.currentTimeMillis();
      if (STATE.directCheckpoint != null) {
         int x = coordinate(var0.getX, STATE.directCheckpoint);
         int y = coordinate(var0.getY, STATE.directCheckpoint);
         int z = coordinate(var0.getZ, STATE.directCheckpoint);
         if (distance(var1, x, y + 1.0, z) <= DIRECT_CHECKPOINT_REACHED) {
            log("reached live direct checkpoint " + STATE.directCheckpoint + "; replanning toward Goblin Slayer target");
            STATE.directNoPathSince = 0L;
         } else if (now - STATE.directCheckpointAt < DIRECT_CHECKPOINT_MAX_AGE_MS && new PlanContext(liveWorld(var0)).isStandable(x, y, z)) {
            return STATE.directCheckpoint;
         }
         STATE.directCheckpoint = null;
      }
      if (STATE.directLastSafeHold != null && now - STATE.directLastPlanAt < DIRECT_REPLAN_MIN_INTERVAL_MS) {
         return STATE.directLastSafeHold;
      }

      STATE.directLastPlanAt = now;
      LivePathPlan plan = planLivePath(var0, var1, GOBLIN_X, GOBLIN_Y, GOBLIN_Z);
      if (plan != null) {
         STATE.directNoPathSince = 0L;
         STATE.directCheckpoint = plan.checkpoint;
         STATE.directCheckpointAt = now;
         STATE.directLastSafeHold = plan.startFloor;
         log("live direct path: player=" + var1 + ", goal=(" + GOBLIN_X + "," + GOBLIN_Y + "," + GOBLIN_Z
            + "), expanded=" + plan.expanded + ", pathNodes=" + plan.pathLength + ", frontier=" + plan.frontier
            + ", checkpoint=" + plan.checkpoint + ", remaining=" + oneDecimal(plan.remainingDistance));
         return plan.checkpoint;
      }
      if (STATE.directNoPathSince == 0L) {
         STATE.directNoPathSince = now;
      }
      long elapsed = now - STATE.directNoPathSince;
      if (elapsed >= DIRECT_NO_PATH_FORGE_MS) {
         STATE.allowForgeRecovery = true;
         log("live direct planner found no safe loaded path for " + elapsed + "ms; allowing stock Forge-warp recovery instead of walking over unknown terrain");
         return var2;
      }
      Object hold = safeHoldPosition(var0, var1);
      if (hold != null) {
         STATE.directLastSafeHold = hold;
         logThrottled("live direct planner is waiting for a safe loaded continuation (" + elapsed
            + "ms); holding current floor instead of using the old shaft-crossing stage");
         return hold;
      }
      return var2;
   }

   private static PolinexDwarvenGoblinDirectRecovery.LivePathPlan planLivePath(
      PolinexDwarvenGoblinDirectRecovery.Access var0, PolinexDwarvenGoblinDirectRecovery.PlayerSnapshot var1, int var2, int var3, int var4
   ) throws Exception {
      PlanContext var5 = new PlanContext(liveWorld(var0));
      PathNode var6 = findStartFloor(var5, var1);
      if (var6 == null) {
         logThrottled("live direct planner cannot find a standable floor below the player");
         return null;
      }

      java.util.PriorityQueue<PathNode> var7 = new java.util.PriorityQueue<>(
         java.util.Comparator.comparingDouble(PolinexDwarvenGoblinDirectRecovery::lambda$planLivePath$0)
      );
      Map<Long, Double> var8 = new HashMap<>();
      java.util.Set<Long> var9 = new java.util.HashSet<>();
      var6.f = directHeuristic(var6.x, var6.y, var6.z, var2, var3, var4);
      var7.add(var6);
      var8.put(pack(var6.x, var6.y, var6.z), 0.0);
      PathNode var10 = var6;
      double var11 = var6.f;
      int var13 = 0;
      int[][] var14 = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};
      int[] var15 = {0, 1, -1};
      while (!var7.isEmpty() && var13 < DIRECT_MAX_EXPANDED) {
         PathNode var16 = var7.poll();
         if (!var9.add(pack(var16.x, var16.y, var16.z))) {
            continue;
         }
         var13++;
         double var17 = directHeuristic(var16.x, var16.y, var16.z, var2, var3, var4);
         if (var17 + var16.g * 0.025 + 0.01 < var11 + var10.g * 0.025) {
            var10 = var16;
            var11 = var17;
         }
         if ((Math.abs(var16.x - var2) <= 1 && Math.abs(var16.z - var4) <= 1 && Math.abs(var16.y - var3) <= 2)
            || Math.max(Math.abs(var16.x - var6.x), Math.abs(var16.z - var6.z)) >= DIRECT_FRONTIER_DISTANCE) {
            var10 = var16;
            var11 = var17;
            break;
         }
         for (int[] var19 : var14) {
            int var20 = var16.x + var19[0];
            int var21 = var16.z + var19[1];
            if (Math.abs(var20 - var6.x) > DIRECT_MAX_RADIUS || Math.abs(var21 - var6.z) > DIRECT_MAX_RADIUS) {
               continue;
            }
            for (int var22 : var15) {
               int var23 = var16.y + var22;
               if (Math.abs(var23 - var6.y) > DIRECT_MAX_VERTICAL || !var5.isStandable(var20, var23, var21)) {
                  continue;
               }
               long var24 = pack(var20, var23, var21);
               double var26 = var16.g + (var22 == 0 ? 1.0 : 1.38);
               if (!var9.contains(var24) && var26 < var8.getOrDefault(var24, Double.POSITIVE_INFINITY)) {
                  PathNode var28 = new PathNode(var20, var23, var21, var16);
                  var28.g = var26;
                  var28.f = var26 + directHeuristic(var20, var23, var21, var2, var3, var4) * 1.12;
                  var8.put(var24, var26);
                  var7.add(var28);
               }
               break;
            }
         }
      }

      List<PathNode> var29 = reconstruct(var10);
      if (var29.size() < 2) {
         return null;
      }
      PathNode var30 = var29.get(Math.min(DIRECT_CHECKPOINT_STEPS, var29.size() - 1));
      return new LivePathPlan(
         newBlockPos(var0, var6.x, var6.y, var6.z),
         newBlockPos(var0, var30.x, var30.y, var30.z),
         newBlockPos(var0, var10.x, var10.y, var10.z),
         var29.size(), var13, var11
      );
   }

   private static List<PolinexDwarvenGoblinDirectRecovery.PathNode> reconstruct(PolinexDwarvenGoblinDirectRecovery.PathNode var0) {
      List<PathNode> var1 = new java.util.ArrayList<>();
      for (PathNode var2 = var0; var2 != null; var2 = var2.parent) {
         var1.add(var2);
      }
      java.util.Collections.reverse(var1);
      return var1;
   }

   private static PolinexDwarvenGoblinDirectRecovery.PathNode findStartFloor(
      PolinexDwarvenGoblinDirectRecovery.PlanContext var0, PolinexDwarvenGoblinDirectRecovery.PlayerSnapshot var1
   ) throws Exception {
      int var2 = floor(var1.x);
      int var3 = floor(var1.y) - 1;
      int var4 = floor(var1.z);
      int[] var5 = {0, -1, 1, -2, 2, -3, 3};
      for (int var6 = 0; var6 <= 3; var6++) {
         PathNode var7 = null;
         double var8 = Double.POSITIVE_INFINITY;
         for (int var10 = -var6; var10 <= var6; var10++) {
            for (int var11 = -var6; var11 <= var6; var11++) {
               if (Math.max(Math.abs(var10), Math.abs(var11)) != var6) {
                  continue;
               }
               for (int var12 : var5) {
                  if (var0.isStandable(var2 + var10, var3 + var12, var4 + var11)) {
                     double var13 = Math.abs(var10) + Math.abs(var11) + 1.5 * Math.abs(var12);
                     if (var13 < var8) {
                        var7 = new PathNode(var2 + var10, var3 + var12, var4 + var11, null);
                        var8 = var13;
                     }
                  }
               }
            }
         }
         if (var7 != null) {
            return var7;
         }
      }
      return null;
   }

   private static Object safeHoldPosition(PolinexDwarvenGoblinDirectRecovery.Access var0, PolinexDwarvenGoblinDirectRecovery.PlayerSnapshot var1) throws Exception {
      PathNode var2 = findStartFloor(new PlanContext(liveWorld(var0)), var1);
      return var2 == null ? null : newBlockPos(var0, var2.x, var2.y, var2.z);
   }

   private static double directHeuristic(int var0, int var1, int var2, int var3, int var4, int var5) {
      // Fitted to the original: horizontal distance + 1.35 per vertical block, symmetric in both points.
      double var6 = var0 - var3;
      double var8 = var2 - var5;
      double var10 = Math.abs(var1 - var4);
      return Math.sqrt(var6 * var6 + var8 * var8) + 1.35 * var10;
   }

   private static PolinexDwarvenGoblinDirectRecovery.LiveWorldAccess liveWorld(PolinexDwarvenGoblinDirectRecovery.Access var0) throws Exception {
      LiveWorldAccess var1 = liveWorldAccess;
      if (var1 == null || var1.currentLevel() != var1.level) {
         var1 = LiveWorldAccess.create(minecraftInstance(), var0.constructor.getDeclaringClass());
         liveWorldAccess = var1;
         log("initialized live-world safety planner using " + var1.level.getClass().getName());
      }
      return var1;
   }

   private static Object minecraftInstance() throws Exception {
      if (minecraft == null) {
         Class<?> var0 = Class.forName(MINECRAFT_CLASS);
         minecraft = var0.getMethod("getInstance").invoke(null);
         minecraftPlayerField = var0.getField("player");
      }
      return minecraft;
   }

   private static void updateStateForRouteAndTeleport(
      PolinexDwarvenGoblinDirectRecovery.RouteDefinition var0, PolinexDwarvenGoblinDirectRecovery.PlayerSnapshot var1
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
         STATE.directCheckpoint = null;
         STATE.directLastSafeHold = null;
         STATE.directNoPathSince = 0L;
         int[] var4 = var0.points[STATE.stageIndex];
         STATE.routeEntryDistance = var0 == GOBLIN_ROUTE && STATE.stageIndex >= GOBLIN_DIRECT_STAGE
            ? nearestPrefixDistance(var0, var1, GOBLIN_DIRECT_STAGE)
            : distance(var1, var4[0], var4[1], var4[2]);
         STATE.awaitingForgeEntry = STATE.routeEntryDistance > ROUTE_ENTRY_MAX_DISTANCE;
         if (var0 == GOBLIN_ROUTE && var1.y < GOBLIN_FALL_Y) {
            STATE.stageIndex = 0;
            STATE.awaitingForgeEntry = true;
         }
         log((var2 ? "started offline " : "teleport detected; restarted offline ") + var0.name
            + " travel at stage " + STATE.stageIndex + "/" + (var0.points.length - 1)
            + ", player=" + var1 + ", entryDistance=" + oneDecimal(STATE.routeEntryDistance)
            + ", awaitingForgeEntry=" + STATE.awaitingForgeEntry);
      }
   }

   private static double nearestPrefixDistance(
      PolinexDwarvenGoblinDirectRecovery.RouteDefinition var0, PolinexDwarvenGoblinDirectRecovery.PlayerSnapshot var1, int var2
   ) {
      double var3 = Double.POSITIVE_INFINITY;
      for (int var5 = 0; var5 < var2 && var5 < var0.points.length; var5++) {
         int[] var6 = var0.points[var5];
         var3 = Math.min(var3, distance(var1, var6[0], var6[1], var6[2]));
      }
      return var3;
   }

   private static int chooseInitialStage(PolinexDwarvenGoblinDirectRecovery.RouteDefinition var0, PolinexDwarvenGoblinDirectRecovery.PlayerSnapshot var1) {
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

   private static void updateMovementProgress(PolinexDwarvenGoblinDirectRecovery.PlayerSnapshot var0) {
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

   private static void advanceReachedStages(PolinexDwarvenGoblinDirectRecovery.PlayerSnapshot var0) {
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
         STATE.directCheckpoint = null;
         STATE.directNoPathSince = 0L;
      }
   }

   private static Object projectedLocalAnchor(
      PolinexDwarvenGoblinDirectRecovery.Access var0, PolinexDwarvenGoblinDirectRecovery.PlayerSnapshot var1, int[] var2, int var3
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
      PolinexDwarvenGoblinDirectRecovery.Access var0, Object var1, boolean var2, PolinexDwarvenGoblinDirectRecovery.PlayerSnapshot var3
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
      PolinexDwarvenGoblinDirectRecovery.Access var0, Object var1, boolean var2, PolinexDwarvenGoblinDirectRecovery.PlayerSnapshot var3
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
      PolinexDwarvenGoblinDirectRecovery.RouteDefinition var0,
      PolinexDwarvenGoblinDirectRecovery.PlayerSnapshot var1,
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

   private static PolinexDwarvenGoblinDirectRecovery.RouteDefinition routeFor(int var0, int var1, int var2) {
      if (var0 == GOBLIN_X && var1 == GOBLIN_Y && var2 == GOBLIN_Z) {
         return GOBLIN_ROUTE;
      }
      return var0 == GLACITE_X && var1 == GLACITE_Y && var2 == GLACITE_Z ? GLACITE_ROUTE : null;
   }

   private static PolinexDwarvenGoblinDirectRecovery.Access access(Class<?> var0) throws Exception {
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

   private static PolinexDwarvenGoblinDirectRecovery.PlayerSnapshot playerSnapshot() throws Exception {
      Object var0 = minecraftInstance();
      Object var1 = minecraftPlayerField.get(var0);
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

   private static Object newBlockPos(PolinexDwarvenGoblinDirectRecovery.Access var0, int var1, int var2, int var3) throws Exception {
      return var0.constructor.newInstance(var1, var2, var3);
   }

   private static int coordinate(Method var0, Object var1) throws Exception {
      if (var0 == null) {
         throw new NullPointerException();
      }

      Object var2 = var0.invoke(var1);
      if (var2 == null) {
         throw new NullPointerException();
      } else if (!(var2 instanceof Number)) {
         throw new ClassCastException("");
      } else {
         return ((Number)var2).intValue();
      }
   }

   private static double number(Object var0) {
      if (var0 == null) {
         throw new NullPointerException();
      } else if (!(var0 instanceof Number)) {
         throw new ClassCastException("");
      } else {
         return ((Number)var0).doubleValue();
      }
   }

   private static boolean sameBlock(PolinexDwarvenGoblinDirectRecovery.Access var0, Object var1, Object var2) throws Exception {
      return coordinate(var0.getX, var1) == coordinate(var0.getX, var2)
         && coordinate(var0.getY, var1) == coordinate(var0.getY, var2)
         && coordinate(var0.getZ, var1) == coordinate(var0.getZ, var2);
   }

   private static double distance(PolinexDwarvenGoblinDirectRecovery.PlayerSnapshot var0, int var1, int var2, int var3) {
      return distance(var0, var1 + 0.5, var2, var3 + 0.5);
   }

   private static double distance(PolinexDwarvenGoblinDirectRecovery.PlayerSnapshot var0, double var1, double var3, double var5) {
      double var7 = var1 - var0.x;
      double var9 = var3 - var0.y;
      double var11 = var5 - var0.z;
      return Math.sqrt(var7 * var7 + var9 * var9 + var11 * var11);
   }

   private static int floor(double var0) {
      return (int)Math.floor(var0);
   }

   private static long pack(int var0, int var1, int var2) {
      // Fitted to 9 original-jar samples: x in bits 38..63 (26-bit mask), z in bits 12..37
      // (26-bit mask), y in bits 0..11 (12-bit mask); the long is formed with 64-bit wraparound.
      return ((long)(var0 & 0x3FFFFFF) << 38) | ((long)(var2 & 0x3FFFFFF) << 12) | (long)(var1 & 0xFFF);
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
      // Probe: stdout line with this exact prefix.
      System.out.println("[PNX Dwarven Slayer Direct] " + var0);
   }

   private static Method findNoArgBooleanMethod(Class<?> var0, String var1) {
      if (var0 == null) {
         throw new NullPointerException();
      } else if (var1 == null) {
         return null;
      }

      try {
         Method var2 = var0.getMethod(var1);
         if (var2.getReturnType() == boolean.class
            && var2.getParameterCount() == 0
            && !Modifier.isStatic(var2.getModifiers())) {
            var2.setAccessible(true);
            return var2;
         }
      } catch (NoSuchMethodException var3) {
      }

      return null;
   }

   private static double lambda$planLivePath$0(PolinexDwarvenGoblinDirectRecovery.PathNode var0) {
      return var0.f;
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

   private static final class LivePathPlan {
      final Object startFloor;
      final Object checkpoint;
      final Object frontier;
      final int pathLength;
      final int expanded;
      final double remainingDistance;

      LivePathPlan(Object var1, Object var2, Object var3, int var4, int var5, double var6) {
         this.startFloor = var1;
         this.checkpoint = var2;
         this.frontier = var3;
         this.pathLength = var4;
         this.expanded = var5;
         this.remainingDistance = var6;
      }
   }

   private static final class LiveWorldAccess {
      final Object minecraft;
      final Field levelField;
      final Object level;
      final Constructor<?> blockPosConstructor;
      final Method getBlockState;
      final Method hasChunkAt;
      final Method stateBlocksMotion;
      final Method stateIsAir;

      LiveWorldAccess(Object var1, Field var2, Object var3, Constructor<?> var4, Method var5, Method var6, Method var7, Method var8) {
         this.minecraft = var1;
         this.levelField = var2;
         this.level = var3;
         this.blockPosConstructor = var4;
         this.getBlockState = var5;
         this.hasChunkAt = var6;
         this.stateBlocksMotion = var7;
         this.stateIsAir = var8;
      }

      static PolinexDwarvenGoblinDirectRecovery.LiveWorldAccess create(Object var0, Class<?> var1) throws Exception {
         Field var2 = var0.getClass().getField("level");
         Object var3 = var2.get(var0);
         if (var3 == null) {
            throw new IllegalStateException("Minecraft.level is null");
         }
         Constructor<?> var4 = var1.getConstructor(int.class, int.class, int.class);
         var4.setAccessible(true);
         Method var5 = var3.getClass().getMethod("getBlockState", var1);
         var5.setAccessible(true);
         Method var6;
         try {
            var6 = var3.getClass().getMethod("hasChunkAt", var1);
            var6.setAccessible(true);
         } catch (NoSuchMethodException var7) {
            var6 = null;
         }
         Object var8 = var5.invoke(var3, var4.newInstance(0, 0, 0));
         if (var8 == null) {
            throw new IllegalStateException("getBlockState returned null");
         }
         Method var9 = findNoArgBooleanMethod(var8.getClass(), "blocksMotion");
         Method var10 = findNoArgBooleanMethod(var8.getClass(), "isAir");
         if (var9 == null && var10 == null) {
            throw new NoSuchMethodException("BlockState.blocksMotion()/isAir()");
         }
         return new LiveWorldAccess(var0, var2, var3, var4, var5, var6, var9, var10);
      }

      Object currentLevel() {
         try {
            return this.levelField.get(this.minecraft);
         } catch (IllegalAccessException var1) {
            // The original reports no current level when access is lost, invalidating the cached world.
            return null;
         }
      }

      boolean isStandableFloor(int var1, int var2, int var3, Map<Long, Boolean> var4) throws Exception {
         long var5 = pack(var1, var2, var3);
         Boolean var7 = var4.get(var5);
         if (var7 != null) {
            return var7;
         }
         boolean var8 = this.isLoaded(var1, var2, var3) && this.blocksMotion(var1, var2, var3)
            && !this.blocksMotion(var1, var2 + 1, var3) && !this.blocksMotion(var1, var2 + 2, var3);
         var4.put(var5, var8);
         return var8;
      }

      private boolean isLoaded(int var1, int var2, int var3) throws Exception {
         return this.hasChunkAt == null || (Boolean)this.hasChunkAt.invoke(this.level, this.blockPosConstructor.newInstance(var1, var2, var3));
      }

      private boolean blocksMotion(int var1, int var2, int var3) throws Exception {
         Object var4 = this.getBlockState.invoke(this.level, this.blockPosConstructor.newInstance(var1, var2, var3));
         if (this.stateBlocksMotion != null) {
            return (Boolean)this.stateBlocksMotion.invoke(var4);
         }
         return !(Boolean)this.stateIsAir.invoke(var4);
      }

      public static void $jnicLoader() {
         JNICLoader.init();
      }

      static {
         $jnicLoader();
      }
   }

   private static final class PathNode {
      final int x;
      final int y;
      final int z;
      final PolinexDwarvenGoblinDirectRecovery.PathNode parent;
      double g;
      double f;

      PathNode(int var1, int var2, int var3, PolinexDwarvenGoblinDirectRecovery.PathNode var4) {
         this.x = var1;
         this.y = var2;
         this.z = var3;
         this.parent = var4;
      }
   }

   private static final class PlanContext {
      final PolinexDwarvenGoblinDirectRecovery.LiveWorldAccess world;
      final Map<Long, Boolean> standable = new HashMap<>();

      PlanContext(PolinexDwarvenGoblinDirectRecovery.LiveWorldAccess var1) {
         this.world = var1;
      }

      boolean isStandable(int var1, int var2, int var3) throws Exception {
         return this.world.isStandableFloor(var1, var2, var3, this.standable);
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
      PolinexDwarvenGoblinDirectRecovery.RouteDefinition route;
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
      Object directCheckpoint;
      Object directLastSafeHold;
      long directCheckpointAt;
      long directLastPlanAt;
      long directNoPathSince;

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
         this.directCheckpoint = null;
         this.directLastSafeHold = null;
         this.directCheckpointAt = 0L;
         this.directLastPlanAt = 0L;
         this.directNoPathSince = 0L;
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
         {10, 127, 68, 1},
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
