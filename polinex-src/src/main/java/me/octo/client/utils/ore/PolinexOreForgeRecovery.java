package me.octo.client.utils.ore;

import dev.jnic.PdfVaZ.JNICLoader;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Objects;
import java.util.Map;

public final class PolinexOreForgeRecovery {
   private static final String PREFIX = "[PNX Ore Debug] ";
   private static final long EMPTY_ROUTE_RETRY_NANOS = 650000000L;
   private static final long STALL_NANOS = 3500000000L;
   private static final long ARM_NANOS = 18000000000L;
   private static final long LOG_NANOS = 1500000000L;
   private static final int MAX_EMPTY_ROUTE_REPAIRS = 4;
   private static final int MAX_RESELECTS = 3;
   private static final String ROUTE_MANAGER_CLASS = "me.octo.client.llIllIIIIIIIlllIIIIlIlllIlllIIIIIIIlIlllIIlIIlIIlIllIIlIllIIllIlIlIllIlIIlIlIIIlIlIll";
   private static final String ROUTE_MANAGER_SINGLETON = "llIlIIlIlIIllIlIIIlIIlIlIIIlIlIIIIIIIIIllllIlIllIIlIIlIllIIIIIIlIlIllIIIllIlllllIlllI";
   private static final String TRAVEL_ROUTE_FIELD = "lIIlIIIIIIIIIIlIlllIlIlIIlllIlIllIIIIIlllIlIlIlllIIIlIlllllllllllllllllllIIIllIIIlIIl";
   private static final String MINE_ROUTE_FIELD = "IIllIIllIllIIlIlIlIllIlIIlIIlIIlIIIIIlIIIIIllIllIIIIIllllIIIlIIllllIIIIllIIllIllIllll";
   private static Map<Object, PolinexOreForgeRecovery.State> STATES;

   private PolinexOreForgeRecovery() {
   }

   public static void onMacroStart(Object var0) {
      STATES.remove(var0);
      System.out.println(PREFIX + "macro start; cleared stale Forge-route recovery state");
   }

   public static void onForgeArrival(Object var0) {
      try {
         long now = System.nanoTime();
         Snapshot current = snapshot(var0);
         if (current.routeSize <= 0) {
            RouteRefresh refresh = refreshRouteFields(var0);
            invokeNoArg(var0, "bq");
            invokeNoArg(var0, "ba");
            current = snapshot(var0);
            System.out.println(PREFIX + "Forge arrival route refresh: travel=" + refresh.travelSize + ", mine=" + refresh.mineSize
               + ", active=" + current.routeSize + ", index=" + current.index);
         }

         State previous = STATES.get(var0);
         if (previous != null && now - previous.armedAt < ARM_NANOS && current.routeSize <= 0 && samePosition(previous, current)) {
            ++previous.arrivalSignals;
            System.out.println(PREFIX + "duplicate Forge-arrival signal retained existing recovery timer: " + current.describe()
               + ", signals=" + previous.arrivalSignals);
            return;
         }

         State state = new State();
         state.armedAt = now;
         state.lastProgress = now;
         state.arrivalSignals = 1;
         copySnapshot(state, current);
         STATES.put(var0, state);
         System.out.println(PREFIX + "Forge route initialized from actual landing position: " + current.describe());
      } catch (Throwable failure) {
         System.out.println(PREFIX + "Forge arrival diagnostic failed: " + failure);
      }
   }

   public static void afterTick(Object var0) {
      State state = STATES.get(var0);
      if (state == null) {
         return;
      }

      try {
         long now = System.nanoTime();
         Snapshot current = snapshot(var0);
         if (current.routeSize <= 0 && state.emptyRouteRepairs < MAX_EMPTY_ROUTE_REPAIRS
            && now - state.lastEmptyRouteRepair >= EMPTY_ROUTE_RETRY_NANOS) {
            state.lastEmptyRouteRepair = now;
            ++state.emptyRouteRepairs;
            System.out.println(PREFIX + "active route is empty; rebuilding route list with bq() then selecting nearest index with ba() (attempt "
               + state.emptyRouteRepairs + "): " + current.describe());
            RouteRefresh refresh = refreshRouteFields(var0);
            invokeNoArg(var0, "bq");
            invokeNoArg(var0, "ba");
            current = snapshot(var0);
            System.out.println(PREFIX + "route source refresh result: travel=" + refresh.travelSize + ", mine=" + refresh.mineSize);
            if (current.routeSize > 0) {
               state.lastProgress = now;
               copySnapshot(state, current);
               System.out.println(PREFIX + "empty route repaired: " + current.describe());
            } else {
               System.out.println(PREFIX + "route list is still empty after rebuild: " + current.describe());
            }
         }

         double dx = current.x - state.lastX;
         double dy = current.y - state.lastY;
         double dz = current.z - state.lastZ;
         boolean moved = current.havePosition && state.havePosition && dx * dx + dy * dy + dz * dz > 0.09;
         if (moved || state.lastIndex != current.index || state.lastRouteSize != current.routeSize
            || !safeEquals(state.lastRouteState, current.routeState)) {
            state.lastProgress = now;
            copySnapshot(state, current);
            if (!state.progressLogged && current.routeSize > 0) {
               state.progressLogged = true;
               System.out.println(PREFIX + "Ore route started progressing after Forge arrival: " + current.describe());
            }
         }

         long idle = now - state.lastProgress;
         if (now - state.lastLog >= LOG_NANOS) {
            state.lastLog = now;
            System.out.println(PREFIX + "post-Forge route state: " + current.describe() + ", idleMs=" + idle / 1000000L
               + ", emptyRepairs=" + state.emptyRouteRepairs + ", reselections=" + state.reselections);
         }

         if (current.routeSize > 0 && idle >= STALL_NANOS && state.reselections < MAX_RESELECTS) {
            ++state.reselections;
            System.out.println(PREFIX + "route has entries but made no movement; invoking ba() to reselect nearest index (attempt "
               + state.reselections + "): " + current.describe());
            invokeNoArg(var0, "ba");
            Snapshot selected = snapshot(var0);
            state.lastProgress = now;
            copySnapshot(state, selected);
            System.out.println(PREFIX + "route reselection result: " + selected.describe());
         }

         if (now - state.armedAt >= ARM_NANOS) {
            System.out.println(PREFIX + "Forge recovery window finished: " + current.describe());
            STATES.remove(var0);
         }
      } catch (Throwable failure) {
         System.out.println(PREFIX + "recovery tick failed without interrupting macro: " + failure);
      }
   }

   private static boolean samePosition(PolinexOreForgeRecovery.State var0, PolinexOreForgeRecovery.Snapshot var1) {
      if (!var0.havePosition || !var1.havePosition) {
         return false;
      }
      double dx = var0.lastX - var1.x;
      double dy = var0.lastY - var1.y;
      double dz = var0.lastZ - var1.z;
      return dx * dx + dy * dy + dz * dz < 0.04;
   }

   private static void copySnapshot(PolinexOreForgeRecovery.State var0, PolinexOreForgeRecovery.Snapshot var1) {
      var0.lastIndex = var1.index;
      var0.lastRouteSize = var1.routeSize;
      var0.lastRouteState = var1.routeState;
      var0.lastX = var1.x;
      var0.lastY = var1.y;
      var0.lastZ = var1.z;
      var0.havePosition = var1.havePosition;
   }

   private static PolinexOreForgeRecovery.Snapshot snapshot(Object var0) throws Exception {
      Snapshot current = new Snapshot();
      Object index = invokeNoArg(var0, "a9");
      current.index = index instanceof Number n ? n.intValue() : -1;
      Object route = invokeNoArg(var0, "ac");
      current.routeSize = route instanceof java.util.List<?> list ? list.size() : -1;
      current.routeState = String.valueOf(readField(var0, "IIIlIIllIIlIlIlIlllIIIIlIlIIIIlIllllllIIlllIllIlllIlIllIIllllIIIllllIIlIlIllIIIIllIll"));

      try {
         Object client = invokeNoArg(var0, "ap");
         Object player = client == null ? null : readField(client, "player");
         if (player != null) {
            current.x = number(invokeNoArg(player, "getX"));
            current.y = number(invokeNoArg(player, "getY"));
            current.z = number(invokeNoArg(player, "getZ"));
            current.havePosition = true;
         }
      } catch (Throwable failure) {
         // Position is optional. The original retains any axes read before the failure.
         current.havePosition = false;
      }
      return current;
   }

   private static PolinexOreForgeRecovery.RouteRefresh refreshRouteFields(Object var0) throws Exception {
      Class<?> manager = Class.forName(ROUTE_MANAGER_CLASS, true, var0.getClass().getClassLoader());
      Object editor = findField(manager, ROUTE_MANAGER_SINGLETON).get(null);
      Method read = findMethod(manager, "a", int.class);
      ArrayList<?> travel = asArrayList(read.invoke(editor, 0));
      ArrayList<?> mine = asArrayList(read.invoke(editor, 1));
      findField(var0.getClass(), TRAVEL_ROUTE_FIELD).set(var0, travel);
      findField(var0.getClass(), MINE_ROUTE_FIELD).set(var0, mine);
      return new RouteRefresh(travel.size(), mine.size());
   }

   private static ArrayList<?> asArrayList(Object var0) {
      if (var0 instanceof ArrayList) {
         return (ArrayList<?>)var0;
      } else {
         return var0 instanceof Collection ? new ArrayList<>((Collection<?>)var0) : new ArrayList<>();
      }
   }

   private static Object invokeNoArg(Object var0, String var1) throws Exception {
      return findMethod(var0.getClass(), var1).invoke(var0);
   }

   private static Method findMethod(Class<?> var0, String var1) throws NoSuchMethodException {
      for (Class<?> k = var0; k != null; k = k.getSuperclass()) {
         try {
            Method m = k.getDeclaredMethod(var1);
            m.setAccessible(true);
            return m;
         } catch (NoSuchMethodException missing) {
            // Continue with the superclass.
         }
      }
      throw new NoSuchMethodException(var0.getName() + "." + var1);
   }

   private static Method findMethod(Class<?> var0, String var1, Class<?>... var2) throws NoSuchMethodException {
      for (Class<?> k = var0; k != null; k = k.getSuperclass()) {
         try {
            Method m = k.getDeclaredMethod(var1, var2);
            m.setAccessible(true);
            return m;
         } catch (NoSuchMethodException missing) {
            // Continue with the superclass.
         }
      }
      throw new NoSuchMethodException(var0.getName() + "." + var1);
   }

   private static Field findField(Class<?> var0, String var1) throws NoSuchFieldException {
      for (Class<?> k = var0; k != null; k = k.getSuperclass()) {
         try {
            Field f = k.getDeclaredField(var1);
            f.setAccessible(true);
            return f;
         } catch (NoSuchFieldException missing) {
            // Continue with the superclass.
         }
      }
      throw new NoSuchFieldException(var0.getName() + "." + var1);
   }

   private static Object readField(Object var0, String var1) throws Exception {
      return findField(var0.getClass(), var1).get(var0);
   }

   private static double number(Object var0) {
      return var0 instanceof Number ? ((Number)var0).doubleValue() : Double.NaN;
   }

   private static boolean safeEquals(Object var0, Object var1) {
      return Objects.equals(var0, var1);
   }

   static {
      $jnicLoader();
      $jnicClinit();
   }

   private static final class RouteRefresh {
      final int travelSize;
      final int mineSize;

      RouteRefresh(int var1, int var2) {
         this.travelSize = var1;
         this.mineSize = var2;
      }
   }

   private static final class Snapshot {
      int index;
      int routeSize;
      String routeState;
      double x;
      double y;
      double z;
      boolean havePosition;

      String describe() {
         String position = this.havePosition
            ? String.format(java.util.Locale.ROOT, "(%.2f, %.2f, %.2f)", this.x, this.y, this.z)
            : "unavailable";
         return "state=" + this.routeState + ", index=" + this.index + "/" + this.routeSize + ", pos=" + position;
      }

      public static void $jnicLoader() {
         JNICLoader.init();
      }

      static {
         $jnicLoader();
      }
   }

   private static final class State {
      long armedAt;
      long lastProgress;
      long lastLog;
      long lastEmptyRouteRepair;
      int lastIndex;
      int lastRouteSize;
      String lastRouteState;
      double lastX;
      double lastY;
      double lastZ;
      boolean havePosition;
      boolean progressLogged;
      int emptyRouteRepairs;
      int reselections;
      int arrivalSignals;
   }

   static void $jnicClinit() {
      STATES = java.util.Collections.synchronizedMap(new java.util.WeakHashMap<>());
   }

   public static void $jnicLoader() {
      JNICLoader.init();
   }
}
