package me.octo.client.utils.player.etherwarp;

import dev.jnic.PdfVaZ.JNICLoader;
import java.util.Set;
import java.util.stream.Stream;

public final class PolinexGlaciteTunnelEtherwarpCompatibility {
   private static final String GLACITE_COMMISSION = "me.octo.client.IIIlllIlIIlIlllIIIIIIIllIIlllIIlllIIIlIlIlIIlIllIIIlIlIIllIlIIllIIIllIIIIlIllIIIlIlll";
   private static final String TUNNEL_MINER = "me.octo.client.llIIlllIIlIIIIlIIIIllIIIIlIlllIllIlllIIIIlIlllIlIIllIlIIIllllllIIIlIIIIlIIlIlIlIllllI";
   private static final String EXCAVATOR = "me.octo.client.IlIIIIIllIllIIllIIlIllIIIlllIIlIIlIlllIIlIllllIllllIlIlllIlIllIIIIIlIIlllllllIIllIlII";
   private static Set<String> LOGGED_CALLERS;
   private static volatile long activeUntilNanos;
   private static volatile String activeMacro;

   private PolinexGlaciteTunnelEtherwarpCompatibility() {
   }

   public static void markActive(String var0) {
      activeMacro = var0;
      activeUntilNanos = System.nanoTime() + 750000000L;
   }

   public static boolean shouldUseReferenceSemantics() {
      if (System.nanoTime() < activeUntilNanos) {
         logOnce(activeMacro);
         return true;
      }

      String var0 = StackWalker.getInstance().walk(PolinexGlaciteTunnelEtherwarpCompatibility::lambda$shouldUseReferenceSemantics$0);
      if (var0 == null) {
         return false;
      }

      String var1 = readableName(var0);
      markActive(var1);
      logOnce(var1);
      return true;
   }

   private static void logOnce(String var0) {
      if (LOGGED_CALLERS.add(var0)) {
         System.out.println("[PNX Glacite Tunnel Compat] Exact reference Etherwarp lifecycle active for " + var0);
      }
   }

   private static boolean isGlaciteTunnelMacroFrame(String var0) {
      return matches(var0, GLACITE_COMMISSION) || matches(var0, TUNNEL_MINER) || matches(var0, EXCAVATOR);
   }

   private static boolean matches(String var0, String var1) {
      return var0.equals(var1) || var0.startsWith(var1 + "$");
   }

   private static String readableName(String var0) {
      if (var0.startsWith(GLACITE_COMMISSION)) {
         return "Glacite Commission Macro";
      } else if (var0.startsWith(TUNNEL_MINER)) {
         return "Tunnel Miner";
      } else {
         return var0.startsWith(EXCAVATOR) ? "Excavator Macro" : var0;
      }
   }

   private static String lambda$shouldUseReferenceSemantics$0(Stream<StackWalker.StackFrame> var0) {
      return var0.map(StackWalker.StackFrame::getClassName)
         .filter(PolinexGlaciteTunnelEtherwarpCompatibility::isGlaciteTunnelMacroFrame)
         .findFirst().orElse(null);
   }

   static void $jnicClinit() {
      LOGGED_CALLERS = java.util.concurrent.ConcurrentHashMap.newKeySet();
   }

   public static void $jnicLoader() {
      JNICLoader.init();
   }

   static {
      $jnicLoader();
      $jnicClinit();
   }
}
