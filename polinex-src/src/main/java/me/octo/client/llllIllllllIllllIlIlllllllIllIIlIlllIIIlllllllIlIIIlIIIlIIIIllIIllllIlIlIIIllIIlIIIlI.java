package me.octo.client;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import dev.jnic.PdfVaZ.JNICLoader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentHashMap.KeySetView;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.builders.MapBuilder;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class llllIllllllIllllIlIlllllllIllIIlIlllIIIlllllllIlIIIlIIIlIIIIllIIllllIlIlIIIllIIlIIIlI {
   @NotNull
   public static llllIllllllIllllIlIlllllllIllIIlIlllIIIlllllllIlIIIlIIIlIIIIllIIllllIlIlIIIllIIlIIIlI IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl;
   @NotNull
   private static String lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII;
   private static long IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl;
   private static long lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI;
   @NotNull
   private static String[] IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII;
   @NotNull
   private static volatile String IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI;
   @NotNull
   private static ConcurrentHashMap<String, llllIllllllIllllIlIlllllllIllIIlIlllIIIlllllllIlIIIlIIIlIIIIllIIllllIlIlIIIllIIlIIIlI.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI> IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll;
   private static KeySetView<String, Boolean> lIlIIllIIIIIIIIlIllIllIllIIIlIlllIlIlIllIlIIlllIllIIIllllllIlIlIIlIIIllIIIlIIlIIIIlll;
   @NotNull
   private static ConcurrentHashMap<String, Long> IlIIlllIllIIlIlllIlIIlIIlIIIlllIIIllIlIllllllIlllIIIIIIlIlIIIIllIIlllIIlIlIIIIlllllII;
   @NotNull
   private static volatile List<llllIllllllIllllIlIlllllllIllIIlIlllIIIlllllllIlIIIlIIIlIIIIllIIllllIlIlIIIllIIlIIIlI.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll> llIllIllIllllllIllIlIIIlIllIIlIlIllIllIllIIIllIIlIlIIIllllllllIllIlllllIlIIlIlIlllllI;
   @NotNull
   private static volatile List<String> lIIIIIIlllIlllllIlllIllIIIlIlllIllIlIllIIIlllIlIllIlIllllllIIlIIlIlllIIIlIIIlIIlIlIIl;
   @NotNull
   private static AtomicBoolean lllIlIIIIIllIIIIlllIlllIIIlllIllllIIIlIIlIlIIlllIIIIIlIllIlIlIlllIlIIlllIIlIlIIlllIlI;
   private static volatile boolean lIIlIlIlIllIlIIIlllIllllIllIIlllllIlIlIIlIIlIIlIIlllIlllIIllIIlllIIIIIlIIIIIlIlllllIl;
   @NotNull
   private static volatile List<llllIllllllIllllIlIlllllllIllIIlIlllIIIlllllllIlIIIlIIIlIIIIllIIllllIlIlIIIllIIlIIIlI.llllIllIIlllIllIIlllIllIIIIlIlIIIIIllIIIlIlllIIllIIllllllIlIlllIIIllIlIIlIlIIllIIIIll> lIlIIIlIlIllllIlIIllIIllIIIIllllIIlIIlllIlIIIlIIlIIIlllIlIllIIlIllllIIIlIlIllIIllIlll;
   private static volatile long IIllIlIIIIlIllllllllllIlIIllIIIIllIlIllIlllIIlIIlIIIIIlIlIIlIlIIlIllIllIIIIIllllIlIIl;
   @NotNull
   private static AtomicBoolean llIIlIIIlIlIlIIIllIlIlllllllllIllIlIlIIIlIlIllIllIIIllIIlllllIIllIlIIlIllllIlIllIlllI;
   private static String[] a;
   private static String[] b;

   private llllIllllllIllllIlIlllllllIllIIlIlllIIIlllllllIlIIIlIIIlIIIIllIIllllIlIlIIIllIIlIIIlI() {
   }

   @NotNull
   public final String a() {
      return IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI;
   }

   public final void a(int var1) {
      String var2 = var1 >= 0 && var1 < IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII.length ? IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII[var1] : "7d";
      if (!Intrinsics.areEqual(IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI, var2)) {
         IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI = var2;
         IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll.clear();
         IlIIlllIllIIlIlllIlIIlIIlIIIlllIIIllIlIllllllIlllIIIIIIlIlIIIIllIIlllIIlIlIIIIlllllII.clear();
         llIllIllIllllllIllIlIIIlIllIIlIlIllIllIllIIIllIIlIlIIIllllllllIllIlllllIlIIlIlIlllllI = CollectionsKt.emptyList();
         lIIIIIIlllIlllllIlllIllIIIlIlllIllIlIllIIIlllIlIllIlIllllllIIlIIlIlllIIIlIIIlIIlIlIIl = CollectionsKt.emptyList();
         lllIlIIIIIllIIIIlllIlllIIIlllIllllIIIlIIlIlIIlllIIIIIlIllIlIlIlllIlIIlllIIlIlIIlllIlI.set(false);
         lIIlIlIlIllIlIIIlllIllllIllIIlllllIlIlIIlIIlIIlIIlllIlllIIllIIlllIIIIIlIIIIIlIlllllIl = false;
         me.octo.client.utils.lllIlIIIIllIIIlIllIllIlIIlIllIIlIlllIIlllIlIllIllIllIIIlllIIlIIIlIIIlIllIlllIIllIIIlI.d("[ProfileDataStore] period → " + var2 + ", cache cleared");
      }
   }

   @NotNull
   public final List<llllIllllllIllllIlIlllllllIllIIlIlllIIIlllllllIlIIIlIIIlIIIIllIIllllIlIlIIIllIIlIIIlI.IIIIIIIIlIIIIIlIlllIllllIllllIlIlllIIllIIlllIIIlIIIlllIlIlIlIIlllIIlllIIIIIlIIIlIIllI> a(
      @Nullable String var1
   ) {
      String var2 = var1 == null ? "all" : var1;
      this.f(var2);
      llllIllllllIllllIlIlllllllIllIIlIlllIIIlllllllIlIIIlIIIlIIIIllIIllllIlIlIIIllIIlIIIlI.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI var3 = IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll.get(var2);
      return var3 == null ? CollectionsKt.emptyList() : var3.a();
   }

   @NotNull
   public final List<llllIllllllIllllIlIlllllllIllIIlIlllIIIlllllllIlIIIlIIIlIIIIllIIllllIlIlIIIllIIlIIIlI.IIlllIlIIIlllllllIIlllllIIIlIIllIIlllIlllllIIlIllllIIlllIIllllIIlIlIllllIllIlllllIlll> b(
      @Nullable String var1
   ) {
      String var2 = var1 == null ? "all" : var1;
      this.f(var2);
      llllIllllllIllllIlIlllllllIllIIlIlllIIIlllllllIlIIIlIIIlIIIIllIIllllIlIlIIIllIIlIIIlI.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI var3 = IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll.get(var2);
      return var3 == null ? CollectionsKt.emptyList() : var3.b();
   }

   @NotNull
   public final List<llllIllllllIllllIlIlllllllIllIIlIlllIIIlllllllIlIIIlIIIlIIIIllIIllllIlIlIIIllIIlIIIlI.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll> b() {
      this.f();
      return llIllIllIllllllIllIlIIIlIllIIlIlIllIllIllIIIllIIlIlIIIllllllllIllIlllllIlIIlIlIlllllI;
   }

   @NotNull
   public final List<llllIllllllIllllIlIlllllllIllIIlIlllIIIlllllllIlIIIlIIIlIIIIllIIllllIlIlIIIllIIlIIIlI.llllIllIIlllIllIIlllIllIIIIlIlIIIIIllIIIlIlllIIllIIllllllIlIlllIIIllIlIIlIlIIllIIIIll> c(
      @Nullable String var1
   ) {
      String var2 = var1 == null ? "all" : var1;
      this.f(var2);
      llllIllllllIllllIlIlllllllIllIIlIlllIIIlllllllIlIIIlIIIlIIIIllIIllllIlIlIIIllIIlIIIlI.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI var3 = IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll.get(var2);
      List<llllIllllllIllllIlIlllllllIllIIlIlllIIIlllllllIlIIIlIIIlIIIIllIIllllIlIlIIIllIIlIIIlI.llllIllIIlllIllIIlllIllIIIIlIlIIIIIllIIIlIlllIIllIIllllllIlIlllIIIllIlIIlIlIIllIIIIll> var4 = var3 == null ? CollectionsKt.emptyList() : var3.d();
      if (!Intrinsics.areEqual(var2, "all")) {
         return var4;
      }
      List<llllIllllllIllllIlIlllllllIllIIlIlllIIIlllllllIlIIIlIIIlIIIIllIIllllIlIlIIIllIIlIIIlI.llllIllIIlllIllIIlllIllIIIIlIlIIIIIllIIIlIlllIIllIIllllllIlIlllIIIllIlIIlIlIIllIIIIll> var5 = lIlIIIlIlIllllIlIIllIIllIIIIllllIIlIIlllIlIIIlIIlIIIlllIlIllIIlIllllIIIlIlIllIIllIlll;
      if (var5.isEmpty()) {
         return var4;
      }
      HashSet<String> var6 = new HashSet<>();
      for (llllIllllllIllllIlIlllllllIllIIlIlllIIIlllllllIlIIIlIIIlIIIIllIIllllIlIlIIIllIIlIIIlI.llllIllIIlllIllIIlllIllIIIIlIlIIIIIllIIIlIlllIIllIIllllllIlIlllIIIllIlIIlIlIIllIIIIll var7 : var5) {
         var6.add(var7.b());
      }
      ArrayList<llllIllllllIllllIlIlllllllIllIIlIlllIIIlllllllIlIIIlIIIlIIIIllIIllllIlIlIIIllIIlIIIlI.llllIllIIlllIllIIlllIllIIIIlIlIIIIIllIIIlIlllIIllIIllllllIlIlllIIIllIlIIlIlIIllIIIIll> var8 = new ArrayList<>(var5);
      for (llllIllllllIllllIlIlllllllIllIIlIlllIIIlllllllIlIIIlIIIlIIIIllIIllllIlIlIIIllIIlIIIlI.llllIllIIlllIllIIlllIllIIIIlIlIIIIIllIIIlIlllIIllIIllllllIlIlllIIIllIlIIlIlIIllIIIIll var9 : var4) {
         if (!var9.a() || !var6.contains(var9.b())) {
            var8.add(var9);
         }
      }
      if (var8.size() < 2) {
         return CollectionsKt.toList(var8);
      }
      llllIllllllIllllIlIlllllllIllIIlIlllIIIlllllllIlIIIlIIIlIIIIllIIllllIlIlIIIllIIlIIIlI.llllIllIIlllIllIIlllIllIIIIlIlIIIIIllIIIlIlllIIllIIllllllIlIlllIIIllIlIIlIlIIllIIIIll[] var10 = var8.toArray(new llllIllllllIllllIlIlllllllIllIIlIlllIIIlllllllIlIIIlIIIlIIIIllIIllllIlIlIIIllIIlIIIlI.llllIllIIlllIllIIlllIllIIIIlIlIIIIIllIIIlIlllIIllIIllllllIlIlllIIIllIlIIlIlIIllIIIIll[0]);
      Arrays.sort(var10, (left, right) -> Boolean.compare(right.a(), left.a()));
      return Arrays.asList(var10);
   }

   @NotNull
   public final List<llllIllllllIllllIlIlllllllIllIIlIlllIIIlllllllIlIIIlIIIlIIIIllIIllllIlIlIIIllIIlIIIlI.IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll> d(
      @Nullable String var1
   ) {
      String var2 = var1 == null ? "all" : var1;
      this.f(var2);
      llllIllllllIllllIlIlllllllIllIIlIlllIIIlllllllIlIIIlIIIlIIIIllIIllllIlIlIIIllIIlIIIlI.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI var3 = IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll.get(var2);
      return var3 == null ? CollectionsKt.emptyList() : var3.c();
   }

   @NotNull
   public final List<String> c() {
      this.f();
      return lIIIIIIlllIlllllIlllIllIIIlIlllIllIlIllIIIlllIlIllIlIllllllIIlIIlIlllIIIlIIIlIIlIlIIl;
   }

   @Nullable
   public final String a(@Nullable String var1, @NotNull String var2) {
      Intrinsics.checkNotNullParameter(var2, "key");
      String var3 = var1 == null ? "all" : var1;
      this.f(var3);
      llllIllllllIllllIlIlllllllIllIIlIlllIIIlllllllIlIIIlIIIlIIIIllIIllllIlIlIIIllIIlIIIlI.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI var4 = IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll.get(var3);
      return var4 == null ? null : var4.e().get(var2);
   }

   public final boolean e(@Nullable String var1) {
      String var2 = var1 == null ? "all" : var1;
      return lllIlIIIIIllIIIIlllIlllIIIlllIllllIIIlIIlIlIIlllIIIIIlIllIlIlIlllIlIIlllIIlIlIIlllIlI.get() || !lIIlIlIlIllIlIIIlllIllllIllIIlllllIlIlIIlIIlIIlIIlllIlllIIllIIlllIIIIIlIIIIIlIlllllIl || lIlIIllIIIIIIIIlIllIllIllIIIlIlllIlIlIllIlIIlllIllIIIllllllIlIlIIlIIIllIIIlIIlIIIIlll.contains(var2) || !IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll.containsKey(var2);
   }

   public final void d() {
      if (System.currentTimeMillis() - IIllIlIIIIlIllllllllllIlIIllIIIIllIlIllIlllIIlIIlIIIIIlIlIIlIlIIlIllIllIIIIIllllIlIIl < 45000L || !llIIlIIIlIlIlIIIllIlIlllllllllIllIlIlIIIlIlIllIllIIIllIIlllllIIllIlIIlIllllIlIllIlllI.compareAndSet(false, true)) {
         return;
      }
      me.octo.client.utils.lllIlIIIIllIIIlIllIllIlIIlIllIIlIlllIIlllIlIllIllIllIIIlllIIlIIIlIIIlIllIlllIIllIIIlI.d("[ProfileDataStore] polling live sessions");
      me.octo.client.utils.IIIlIIIIlIlIIllIIIIIlIlllIIIIlllIllllIllllIllllIIllllIlIIIlIlIIIIIIlllIIIlllIllIIIlII.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.a(llllIllllllIllllIlIlllllllIllIIlIlllIIIlllllllIlIIIlIIIlIIIIllIIllllIlIlIIIllIIlIIIlI::g);
   }

   public final void e() {
      me.octo.client.utils.lllIlIIIIllIIIlIllIllIlIIlIllIIlIlllIIlllIlIllIllIllIIIlllIIlIIIlIIIlIllIlllIIllIIIlI.d("[ProfileDataStore] reload — clearing all caches");
      IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll.clear();
      IlIIlllIllIIlIlllIlIIlIIlIIIlllIIIllIlIllllllIlllIIIIIIlIlIIIIllIIlllIIlIlIIIIlllllII.clear();
      llIllIllIllllllIllIlIIIlIllIIlIlIllIllIllIIIllIIlIlIIIllllllllIllIlllllIlIIlIlIlllllI = CollectionsKt.emptyList();
      lIIIIIIlllIlllllIlllIllIIIlIlllIllIlIllIIIlllIlIllIlIllllllIIlIIlIlllIIIlIIIlIIlIlIIl = CollectionsKt.emptyList();
      lllIlIIIIIllIIIIlllIlllIIIlllIllllIIIlIIlIlIIlllIIIIIlIllIlIlIlllIlIIlllIIlIlIIlllIlI.set(false);
      lIIlIlIlIllIlIIIlllIllllIllIIlllllIlIlIIlIIlIIlIIlllIlllIIllIIlllIIIIIlIIIIIlIlllllIl = false;
      lIlIIIlIlIllllIlIIllIIllIIIIllllIIlIIlllIlIIIlIIlIIIlllIlIllIIlIllllIIIlIlIllIIllIlll = CollectionsKt.emptyList();
      IIllIlIIIIlIllllllllllIlIIllIIIIllIlIllIlllIIlIIlIIIIIlIlIIlIlIIlIllIllIIIIIllllIlIIl = 0L;
   }

   private final void f() {
      if (lIIlIlIlIllIlIIIlllIllllIllIIlllllIlIlIIlIIlIIlIIlllIlllIIllIIlllIIIIIlIIIIIlIlllllIl || !lllIlIIIIIllIIIIlllIlllIIIlllIllllIIIlIIlIlIIlllIIIIIlIllIlIlIlllIlIIlllIIlIlIIlllIlI.compareAndSet(false, true)) {
         return;
      }
      String var1 = IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI;
      me.octo.client.utils.lllIlIIIIllIIIlIllIllIlIIlIllIIlIlllIIlllIlIllIllIllIIIlllIIlIIIlIIIlIllIlllIIllIIIlI.d("[ProfileDataStore] fetching accounts");
      me.octo.client.utils.IIIlIIIIlIlIIllIIIIIlIlllIIIIlllIllllIllllIllllIIllllIlIIIlIlIIIIIIlllIIIlllIllIIIlII.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.a(() -> g(var1));
   }

   private final void f(String var1) {
      this.f();
      if (IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll.containsKey(var1)) {
         return;
      }
      Long var2 = IlIIlllIllIIlIlllIlIIlIIlIIIlllIIIllIlIllllllIlllIIIIIIlIlIIIIllIIlllIIlIlIIIIlllllII.get(var1);
      if (var2 != null && System.currentTimeMillis() - var2.longValue() < 30000L) {
         return;
      }
      if (lIlIIllIIIIIIIIlIllIllIllIIIlIlllIlIlIllIlIIlllIllIIIllllllIlIlIIlIIIllIIIlIIlIIIIlll.add(var1)) {
         String var3 = IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI;
         me.octo.client.utils.lllIlIIIIllIIIlIllIllIlIIlIllIIlIlllIIlllIlIllIllIllIIIlllIIlIIIlIIIlIllIlllIIllIIIlI.d("[ProfileDataStore] fetching account '" + var1 + "'");
         me.octo.client.utils.IIIlIIIIlIlIIllIIIIIlIlllIIIIlllIllllIllllIllllIIllllIlIIIlIlIIIIIIlllIIIlllIllIIIlII.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.a(() -> b(var1, var3));
      }
   }

   private final Map<String, String> a(JsonObject var1) {
      MapBuilder<String, String> var2 = new MapBuilder<>();
      JsonElement var3 = var1.get("username");
      if (var3 != null) {
         var2.put("username", var3.getAsString());
      }
      JsonElement var4 = var1.get("uid");
      if (var4 != null) {
         var2.put("uid", var4.getAsString());
      }
      return var2.build();
   }

   private final List<llllIllllllIllllIlIlllllllIllIIlIlllIIIlllllllIlIIIlIIIlIIIIllIIllllIlIlIIIllIIlIIIlI.IIIIIIIIlIIIIIlIlllIllllIllllIlIlllIIllIIlllIIIlIIIlllIlIlIlIIlllIIlllIIIIIlIIIlIIllI> b(
      JsonObject var1
   ) {
      JsonElement var2 = var1.get("total_runtime");
      String var3 = var2 == null ? "0h" : var2.getAsString();
      JsonElement var4 = var1.get("total_sessions");
      int var5 = var4 == null ? 0 : var4.getAsInt();
      JsonElement var6 = var1.get("most_used_macro");
      String var7 = var6 == null ? "" : var6.getAsString();
      JsonElement var8 = var1.get("accounts");
      int var9 = var8 == null ? 1 : var8.getAsInt();
      return Arrays.asList(
         new llllIllllllIllllIlIlllllllIllIIlIlllIIIlllllllIlIIIlIIIlIIIIllIIllllIlIlIIIllIIlIIIlI.IIIIIIIIlIIIIIlIlllIllllIllllIlIlllIIllIIlllIIIlIIIlllIlIlIlIIlllIIlllIIIIIlIIIlIIllI("Total Runtime", var3, ""),
         new llllIllllllIllllIlIlllllllIllIIlIlllIIIlllllllIlIIIlIIIlIIIIllIIllllIlIlIIIllIIlIIIlI.IIIIIIIIlIIIIIlIlllIllllIllllIlIlllIIllIIlllIIIlIIIlllIlIlIlIIlllIIlllIIIIIlIIIlIIllI("Total Sessions", String.valueOf(var5), "runs"),
         new llllIllllllIllllIlIlllllllIllIIlIlllIIIlllllllIlIIIlIIIlIIIIllIIllllIlIlIIIllIIlIIIlI.IIIIIIIIlIIIIIlIlllIllllIllllIlIlllIIllIIlllIIIlIIIlllIlIlIlIIlllIIlllIIIIIlIIIlIIllI("Most Used Macro", var7, ""),
         new llllIllllllIllllIlIlllllllIllIIlIlllIIIlllllllIlIIIlIIIlIIIIllIIllllIlIlIIIllIIlIIIlI.IIIIIIIIlIIIIIlIlllIllllIllllIlIlllIIllIIlllIIIlIIIlllIlIlIlIIlllIIlllIIIIIlIIIlIIllI("Accounts", String.valueOf(var9), "")
      );
   }

   private final List<llllIllllllIllllIlIlllllllIllIIlIlllIIIlllllllIlIIIlIIIlIIIIllIIllllIlIlIIIllIIlIIIlI.IIlllIlIIIlllllllIIlllllIIIlIIllIIlllIlllllIIlIllllIIlllIIllllIIlIlIllllIllIlllllIlll> a(
      JsonArray var1
   ) {
      ArrayList<llllIllllllIllllIlIlllllllIllIIlIlllIIIlllllllIlIIIlIIIlIIIIllIIllllIlIlIIIllIIlIIIlI.IIlllIlIIIlllllllIIlllllIIIlIIllIIlllIlllllIIlIllllIIlllIIllllIIlIlIllllIllIlllllIlll> var2 = new ArrayList<>();
      for (JsonElement var3 : var1) {
         JsonObject var4 = var3.getAsJsonObject();
         JsonElement var5 = var4.get("macro_name");
         if (var5 == null) {
            continue;
         }
         String var6 = var5.getAsString();
         JsonElement var7 = var4.get("formatted_runtime");
         String var8 = var7 == null ? "" : var7.getAsString();
         JsonElement var9 = var4.get("fraction");
         var2.add(new llllIllllllIllllIlIlllllllIllIIlIlllIIIlllllllIlIIIlIIIlIIIIllIIllllIlIlIIIllIIlIIIlI.IIlllIlIIIlllllllIIlllllIIIlIIllIIlllIlllllIIlIllllIIlllIIllllIIlIlIllllIllIlllllIlll(var6, var8, var9 == null ? 0.0F : var9.getAsFloat()));
      }
      return var2;
   }

   private final List<llllIllllllIllllIlIlllllllIllIIlIlllIIIlllllllIlIIIlIIIlIIIIllIIllllIlIlIIIllIIlIIIlI.IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll> b(
      JsonArray var1
   ) {
      ArrayList<llllIllllllIllllIlIlllllllIllIIlIlllIIIlllllllIlIIIlIIIlIIIIllIIllllIlIlIIIllIIlIIIlI.IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll> var2 = new ArrayList<>();
      for (JsonElement var3 : var1) {
         JsonObject var4 = var3.getAsJsonObject();
         JsonElement var5 = var4.get("day_label");
         if (var5 == null) {
            continue;
         }
         String var6 = var5.getAsString();
         JsonElement var7 = var4.get("hours_float");
         var2.add(new llllIllllllIllllIlIlllllllIllIIlIlllIIIlllllllIlIIIlIIIlIIIIllIIllllIlIlIIIllIIlIIIlI.IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll(var6, var7 == null ? 0.0F : var7.getAsFloat()));
      }
      return var2;
   }

   private final List<llllIllllllIllllIlIlllllllIllIIlIlllIIIlllllllIlIIIlIIIlIIIIllIIllllIlIlIIIllIIlIIIlI.llllIllIIlllIllIIlllIllIIIIlIlIIIIIllIIIlIlllIIllIIllllllIlIlllIIIllIlIIlIlIIllIIIIll> c(
      JsonArray var1
   ) {
      ArrayList<llllIllllllIllllIlIlllllllIllIIlIlllIIIlllllllIlIIIlIIIlIIIIllIIllllIlIlIIIllIIlIIIlI.llllIllIIlllIllIIlllIllIIIIlIlIIIIIllIIIlIlllIIllIIllllllIlIlllIIIllIlIIlIlIIllIIIIll> var2 = new ArrayList<>();
      for (JsonElement var3 : var1) {
         JsonObject var4 = var3.getAsJsonObject();
         JsonElement var5 = var4.get("username");
         if (var5 == null) {
            continue;
         }
         String var6 = var5.getAsString();
         JsonElement var7 = var4.get("status");
         boolean var8 = var7 != null && "live".equalsIgnoreCase(var7.getAsString());
         JsonElement var9 = var4.get("macro_name");
         String var10 = var9 == null ? "" : var9.getAsString();
         JsonElement var11 = var4.get("duration");
         String var12 = var11 == null ? "" : var11.getAsString();
         JsonElement var13 = var4.get("when_label");
         var2.add(new llllIllllllIllllIlIlllllllIllIIlIlllIIIlllllllIlIIIlIIIlIIIIllIIllllIlIlIIIllIIlIIIlI.llllIllIIlllIllIIlllIllIIIIlIlIIIIIllIIIlIlllIIllIIllllllIlIlllIIIllIlIIlIlIIllIIIIll(var8, var6, var10, var12, var13 == null ? "" : var13.getAsString()));
      }
      return var2;
   }

   private static final CharSequence a(
      llllIllllllIllllIlIlllllllIllIIlIlllIIIlllllllIlIIIlIIIlIIIIllIIllllIlIlIIIllIIlIIIlI.llllIllIIlllIllIIlllIllIIIIlIlIIIIIllIIIlIlllIIllIIllllllIlIlllIIIllIlIIlIlIIllIIIIll var0
   ) {
      return var0.b() + "/" + var0.c();
   }

   private static final native Unit g();

   private static final CharSequence a(
      llllIllllllIllllIlIlllllllIllIIlIlllIIIlllllllIlIIIlIIIlIIIIllIIllllIlIlIIIllIIlIIIlI.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll var0
   ) {
      return var0.a() + "(" + var0.c() + ")";
   }

   private static final native Unit g(String var0);

   private static final native Unit b(String var0, String var1);

   private static Exception a(Exception var0) {
      return var0;
   }

   private static native String a(int var0, int var1);

   static {
      JNICLoader.init();
      $jnicLoader();
      $jnicClinit();
   }

   public static final class IIIIIIIIlIIIIIlIlllIllllIllllIlIlllIIllIIlllIIIlIIIlllIlIlIlIIlllIIlllIIIIIlIIIlIIllI {
      @NotNull
      private final String IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl;
      @NotNull
      private final String lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII;
      @NotNull
      private final String IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl;
      private static String[] a;
      private static String[] b;

      public IIIIIIIIlIIIIIlIlllIllllIllllIlIlllIIllIIlllIIIlIIIlllIlIlIlIIlllIIlllIIIIIlIIIlIIllI(
         @NotNull String var1, @NotNull String var2, @NotNull String var3
      ) {
         short var10001 = 11010;
         short var10002 = 20056;
         Intrinsics.checkNotNullParameter(var1, "label");
         var10001 = 11014;
         var10002 = 31123;
         Intrinsics.checkNotNullParameter(var2, "value");
         var10001 = 11009;
         var10002 = 13646;
         Intrinsics.checkNotNullParameter(var3, "unit");
         super();
         this.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl = var1;
         this.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII = var2;
         this.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl = var3;
      }

      @NotNull
      public final String a() {
         return this.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl;
      }

      @NotNull
      public final String b() {
         return this.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII;
      }

      @NotNull
      public final String c() {
         return this.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl;
      }

      @NotNull
      public final String d() {
         return this.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl;
      }

      @NotNull
      public final String e() {
         return this.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII;
      }

      @NotNull
      public final String f() {
         return this.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl;
      }

      @NotNull
      public final llllIllllllIllllIlIlllllllIllIIlIlllIIIlllllllIlIIIlIIIlIIIIllIIllllIlIlIIIllIIlIIIlI.IIIIIIIIlIIIIIlIlllIllllIllllIlIlllIIllIIlllIIIlIIIlllIlIlIlIIlllIIlllIIIIIlIIIlIIllI a(
         @NotNull String var1, @NotNull String var2, @NotNull String var3
      ) {
         short var10001 = 11022;
         short var10002 = 22163;
         Intrinsics.checkNotNullParameter(var1, "label");
         var10001 = 11011;
         var10002 = 23029;
         Intrinsics.checkNotNullParameter(var2, "value");
         var10001 = 11012;
         var10002 = -27333;
         Intrinsics.checkNotNullParameter(var3, "unit");
         return new llllIllllllIllllIlIlllllllIllIIlIlllIIIlllllllIlIIIlIIIlIIIIllIIllllIlIlIIIllIIlIIIlI.IIIIIIIIlIIIIIlIlllIllllIllllIlIlllIIllIIlllIIIlIIIlllIlIlIlIIlllIIlllIIIIIlIIIlIIllI(
            var1, var2, var3
         );
      }

      @NotNull
      @Override
      public String toString() {
         short var10000 = 11015;
         String var1 = this.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl;
         String var2 = this.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII;
         String var3 = this.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl;
         short var10001 = -18484;
         short var10002 = 11013;
         short var10003 = 21926;
         short var10004 = 11008;
         short var10005 = 21969;
         return "Stat(label=" + var3 + ", value=" + var2 + ", unit=" + var1 + ")";
      }

      @Override
      public int hashCode() {
         int var1 = this.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.hashCode();
         var1 = var1 * 31 + this.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII.hashCode();
         return var1 * 31 + this.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl.hashCode();
      }

      @Override
      public boolean equals(@Nullable Object var1) {
         int[] var2 = llIlllIIIIIlllIIlIllllIIlIllIllIIllllIIllllllIIIllIIlIIllIllIIlIlllllllIIIlIlIIIlIlll.n();
         Object var10000 = this;
         if (var2 == null) {
            if (this == var1) {
               return true;
            }

            var10000 = var1;
         }

         if (var2 == null) {
            if (!(
               var10000 instanceof llllIllllllIllllIlIlllllllIllIIlIlllIIIlllllllIlIIIlIIIlIIIIllIIllllIlIlIIIllIIlIIIlI.IIIIIIIIlIIIIIlIlllIllllIllllIlIlllIIllIIlllIIIlIIIlllIlIlIlIIlllIIlllIIIIIlIIIlIIllI
            )) {
               return false;
            }

            var10000 = var1;
         }

         llllIllllllIllllIlIlllllllIllIIlIlllIIIlllllllIlIIIlIIIlIIIIllIIllllIlIlIIIllIIlIIIlI.IIIIIIIIlIIIIIlIlllIllllIllllIlIlllIIllIIlllIIIlIIIlllIlIlIlIIlllIIlllIIIIIlIIIlIIllI var3 = (llllIllllllIllllIlIlllllllIllIIlIlllIIIlllllllIlIIIlIIIlIIIIllIIllllIlIlIIIllIIlIIIlI.IIIIIIIIlIIIIIlIlllIllllIllllIlIlllIIllIIlllIIIlIIIlllIlIlIlIIlllIIlllIIIIIlIIIlIIllI)var10000;
         boolean var4 = Intrinsics.areEqual(
            this.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl,
            var3.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl
         );
         if (var2 == null) {
            if (!var4) {
               return false;
            }

            var4 = Intrinsics.areEqual(
               this.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII,
               var3.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII
            );
         }

         if (var2 == null) {
            if (!var4) {
               return false;
            }

            var4 = Intrinsics.areEqual(
               this.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl,
               var3.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl
            );
         }

         if (var2 == null) {
            if (!var4) {
               return false;
            }

            var4 = true;
         }

         return var4;
      }

      // $VF: Irreducible bytecode was duplicated to produce valid code
      static {
   pxClinit: { // PX-FIX
      char[] var20 = null; // PX-FIX
         String[] var5 = new String[9];
         int var3 = 0;
         String var2 = "\u0084\u0089~\u0097E\u000b|Lí\u0099Öú1¥\rÌË\u0004\u0090\u0011\u009ak\bJ«¬®O²ÊÉ\u0005ñº\u0087á¼\u0005\u007f°\u0001°ª\u0007þJ9\u009d\u009b;\u00ad";
         int var4 = "\u0084\u0089~\u0097E\u000b|Lí\u0099Öú1¥\rÌË\u0004\u0090\u0011\u009ak\bJ«¬®O²ÊÉ\u0005ñº\u0087á¼\u0005\u007f°\u0001°ª\u0007þJ9\u009d\u009b;\u00ad"
            .length();
         char var1 = 5;
         int var8 = -1;

         label52:
         while (true) {
            byte var10000 = 84;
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
                        case 0 -> 15;
                        case 1 -> 51;
                        case 2 -> 5;
                        case 3 -> 38;
                        case 4 -> 112;
                        case 5 -> 69;
                        default -> 119;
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

                     var2 = "ÐÞ°°\u0005\bz\u009aÛ=";
                     var4 = "ÐÞ°°\u0005\bz\u009aÛ=".length();
                     var1 = 4;
                     var8 = -1;
               }

               var10000 = 31;
               var10001 = var2.substring(++var8, var8 + var1);
               var10002 = 0;
            }
         }
   } // PX-FIX end pxClinit
      }

      private static String a(int var0, int var1) {
         int var2 = (var0 ^ 11014) & 65535;
         if (b[var2] == null) {
            char[] var3 = a[var2].toCharArray();

            short var4 = switch (var3[0] & 0xFF) {
               case 0 -> 229;
               case 1 -> 97;
               case 2 -> 96;
               case 3 -> 247;
               case 4 -> 120;
               case 5 -> 131;
               case 6 -> 46;
               case 7 -> 40;
               case 8 -> 152;
               case 9 -> 43;
               case 10 -> 34;
               case 11 -> 203;
               case 12 -> 98;
               case 13 -> 133;
               case 14 -> 121;
               case 15 -> 113;
               case 16 -> 111;
               case 17 -> 105;
               case 18 -> 22;
               case 19 -> 193;
               case 20 -> 51;
               case 21 -> 9;
               case 22 -> 59;
               case 23 -> 218;
               case 24 -> 31;
               case 25 -> 70;
               case 26 -> 188;
               case 27 -> 27;
               case 28 -> 249;
               case 29 -> 226;
               case 30 -> 165;
               case 31 -> 158;
               case 32 -> 191;
               case 33 -> 238;
               case 34 -> 117;
               case 35 -> 168;
               case 36 -> 163;
               case 37 -> 136;
               case 38 -> 207;
               case 39 -> 88;
               case 40 -> 176;
               case 41 -> 93;
               case 42 -> 126;
               case 43 -> 119;
               case 44 -> 223;
               case 45 -> 47;
               case 46 -> 77;
               case 47 -> 69;
               case 48 -> 95;
               case 49 -> 236;
               case 50 -> 118;
               case 51 -> 209;
               case 52 -> 138;
               case 53 -> 199;
               case 54 -> 36;
               case 55 -> 110;
               case 56 -> 45;
               case 57 -> 151;
               case 58 -> 114;
               case 59 -> 202;
               case 60 -> 179;
               case 61 -> 132;
               case 62 -> 252;
               case 63 -> 26;
               case 64 -> 81;
               case 65 -> 169;
               case 66 -> 182;
               case 67 -> 149;
               case 68 -> 29;
               case 69 -> 160;
               case 70 -> 16;
               case 71 -> 181;
               case 72 -> 140;
               case 73 -> 147;
               case 74 -> 130;
               case 75 -> 91;
               case 76 -> 198;
               case 77 -> 220;
               case 78 -> 52;
               case 79 -> 3;
               case 80 -> 39;
               case 81 -> 50;
               case 82 -> 139;
               case 83 -> 54;
               case 84 -> 49;
               case 85 -> 171;
               case 86 -> 215;
               case 87 -> 112;
               case 88 -> 155;
               case 89 -> 57;
               case 90 -> 83;
               case 91 -> 60;
               case 92 -> 129;
               case 93 -> 87;
               case 94 -> 225;
               case 95 -> 92;
               case 96 -> 122;
               case 97 -> 237;
               case 98 -> 106;
               case 99 -> 71;
               case 100 -> 99;
               case 101 -> 208;
               case 102 -> 177;
               case 103 -> 30;
               case 104 -> 44;
               case 105 -> 227;
               case 106 -> 53;
               case 107 -> 221;
               case 108 -> 204;
               case 109 -> 148;
               case 110 -> 55;
               case 111 -> 101;
               case 112 -> 67;
               case 113 -> 205;
               case 114 -> 5;
               case 115 -> 28;
               case 116 -> 14;
               case 117 -> 58;
               case 118 -> 4;
               case 119 -> 25;
               case 120 -> 166;
               case 121 -> 216;
               case 122 -> 24;
               case 123 -> 80;
               case 124 -> 68;
               case 125 -> 142;
               case 126 -> 210;
               case 127 -> 255;
               case 128 -> 233;
               case 129 -> 164;
               case 130 -> 33;
               case 131 -> 8;
               case 132 -> 75;
               case 133 -> 76;
               case 134 -> 206;
               case 135 -> 192;
               case 136 -> 248;
               case 137 -> 123;
               case 138 -> 90;
               case 139 -> 107;
               case 140 -> 180;
               case 141 -> 48;
               case 142 -> 175;
               case 143 -> 102;
               case 144 -> 219;
               case 145 -> 173;
               case 146 -> 128;
               case 147 -> 245;
               case 148 -> 154;
               case 149 -> 104;
               case 150 -> 23;
               case 151 -> 144;
               case 152 -> 190;
               case 153 -> 228;
               case 154 -> 6;
               case 155 -> 84;
               case 156 -> 213;
               case 157 -> 20;
               case 158 -> 239;
               case 159 -> 251;
               case 160 -> 253;
               case 161 -> 145;
               case 162 -> 56;
               case 163 -> 246;
               case 164 -> 17;
               case 165 -> 72;
               case 166 -> 187;
               case 167 -> 79;
               case 168 -> 32;
               case 169 -> 86;
               case 170 -> 146;
               case 171 -> 11;
               case 172 -> 103;
               case 173 -> 64;
               case 174 -> 222;
               case 175 -> 21;
               case 176 -> 10;
               case 177 -> 2;
               case 178 -> 196;
               case 179 -> 18;
               case 180 -> 174;
               case 181 -> 150;
               case 182 -> 235;
               case 183 -> 156;
               case 184 -> 38;
               case 185 -> 66;
               case 186 -> 65;
               case 187 -> 201;
               case 188 -> 162;
               case 189 -> 137;
               case 190 -> 232;
               case 191 -> 159;
               case 192 -> 153;
               case 193 -> 124;
               case 194 -> 61;
               case 195 -> 78;
               case 196 -> 94;
               case 197 -> 161;
               case 198 -> 13;
               case 199 -> 85;
               case 200 -> 186;
               case 201 -> 109;
               case 202 -> 197;
               case 203 -> 125;
               case 204 -> 189;
               case 205 -> 62;
               case 206 -> 214;
               case 207 -> 100;
               case 208 -> 73;
               case 209 -> 89;
               case 210 -> 172;
               case 211 -> 141;
               case 212 -> 41;
               case 213 -> 170;
               case 214 -> 15;
               case 215 -> 1;
               case 216 -> 74;
               case 217 -> 185;
               case 218 -> 63;
               case 219 -> 108;
               case 220 -> 135;
               case 221 -> 7;
               case 222 -> 240;
               case 223 -> 234;
               case 224 -> 212;
               case 225 -> 183;
               case 226 -> 157;
               case 227 -> 242;
               case 228 -> 194;
               case 229 -> 143;
               case 230 -> 244;
               case 231 -> 134;
               case 232 -> 243;
               case 233 -> 116;
               case 234 -> 115;
               case 235 -> 231;
               case 236 -> 178;
               case 237 -> 211;
               case 238 -> 250;
               case 239 -> 12;
               case 240 -> 37;
               case 241 -> 127;
               case 242 -> 19;
               case 243 -> 184;
               case 244 -> 217;
               case 245 -> 230;
               case 246 -> 241;
               case 247 -> 224;
               case 248 -> 254;
               case 249 -> 82;
               case 250 -> 35;
               case 251 -> 200;
               case 252 -> 167;
               case 253 -> 42;
               case 254 -> 195;
               default -> 0;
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

   // >>> SYN6-BACKFILL-BEGIN (from .analysis/me-octo-only.jar; do not edit by hand)
   public static me.octo.client.llllIllllllIllllIlIlllllllIllIIlIlllIIIlllllllIlIIIlIIIlIIIIllIIllllIlIlIIIllIIlIIIlI.IIIIIIIIlIIIIIlIlllIllllIllllIlIlllIIllIIlllIIIlIIIlllIlIlIlIIlllIIlllIIIIIlIIIlIIllI a(me.octo.client.llllIllllllIllllIlIlllllllIllIIlIlllIIIlllllllIlIIIlIIIlIIIIllIIllllIlIlIIIllIIlIIIlI.IIIIIIIIlIIIIIlIlllIllllIllllIlIlllIIllIIlllIIIlIIIlllIlIlIlIIlllIIlllIIIIIlIIIlIIllI p0, java.lang.String p1, java.lang.String p2, java.lang.String p3, int p4, java.lang.Object p5) {
      if (llIlllIIIIIlllIIlIllllIIlIllIllIIllllIIllllllIIIllIIlIIllIllIIlIlllllllIIIlIlIIIlIlll.n() != null) {
         return p0.a(p1, p2, (p4 & 1) != 0 ? p0.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl : p3);
      }
      if ((p4 & 1) != 0) {
         p1 = p0.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl;
      }
      if ((p4 & 2) != 0) {
         p2 = p0.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII;
      }
      if ((p4 & 4) != 0) {
         p3 = p0.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl;
      }
      return p0.a(p1, p2, p3);
   }
   // >>> SYN6-BACKFILL-END
   }

   public static final class IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll {
      @NotNull
      private final String IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl;
      private final float lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII;
      private static String[] a;
      private static String[] b;

      public IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll(@NotNull String var1, float var2) {
         short var10001 = -28156;
         short var10002 = -24996;
         Intrinsics.checkNotNullParameter(var1, "label");
         super();
         this.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl = var1;
         this.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII = var2;
      }

      @NotNull
      public final String a() {
         return this.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl;
      }

      public final float b() {
         return this.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII;
      }

      @NotNull
      public final String c() {
         return this.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl;
      }

      public final float d() {
         return this.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII;
      }

      @NotNull
      public final llllIllllllIllllIlIlllllllIllIIlIlllIIIlllllllIlIIIlIIIlIIIIllIIllllIlIlIIIllIIlIIIlI.IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll a(
         @NotNull String var1, float var2
      ) {
         short var10001 = -28155;
         short var10002 = -3808;
         Intrinsics.checkNotNullParameter(var1, "label");
         return new llllIllllllIllllIlIlllllllIllIIlIlllIIIlllllllIlIIIlIIIlIIIIllIIllllIlIlIIIllIIlIIIlI.IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll(
            var1, var2
         );
      }

      @NotNull
      @Override
      public String toString() {
         short var10002 = -28153;
         short var10003 = -17366;
         var10003 = -28154;
         short var10004 = -8341;
         return "DailyPoint(label="
            + this.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl
            + ", hours="
            + this.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII
            + ")";
      }

      @Override
      public int hashCode() {
         int var1 = this.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.hashCode();
         return var1 * 31 + Float.hashCode(this.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII);
      }

      @Override
      public boolean equals(@Nullable Object var1) {
         int[] var2 = llIlllIIIIIlllIIlIllllIIlIllIllIIllllIIllllllIIIllIIlIIllIllIIlIlllllllIIIlIlIIIlIlll.n();
         Object var10000 = this;
         if (var2 == null) {
            if (this == var1) {
               return true;
            }

            var10000 = var1;
         }

         if (var2 == null) {
            if (!(
               var10000 instanceof llllIllllllIllllIlIlllllllIllIIlIlllIIIlllllllIlIIIlIIIlIIIIllIIllllIlIlIIIllIIlIIIlI.IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll
            )) {
               return false;
            }

            var10000 = var1;
         }

         llllIllllllIllllIlIlllllllIllIIlIlllIIIlllllllIlIIIlIIIlIIIIllIIllllIlIlIIIllIIlIIIlI.IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll var3 = (llllIllllllIllllIlIlllllllIllIIlIlllIIIlllllllIlIIIlIIIlIIIIllIIllllIlIlIIIllIIlIIIlI.IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll)var10000;
         int var4 = ((Intrinsics.areEqual(
            this.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl,
            var3.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl
         )) ? 1 : 0);
         if (var2 == null) {
            if (var4 == 0) {
               return false;
            }

            var4 = Float.compare(
               this.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII,
               var3.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII
            );
         }

         if (var2 == null) {
            if (var4 != 0) {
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
         String[] var5 = new String[4];
         int var3 = 0;
         String var2 = "ÀèDÑr\u0005\u0011H~Å5";
         int var4 = "ÀèDÑr\u0005\u0011H~Å5".length();
         char var1 = 5;
         int var8 = -1;

         label52:
         while (true) {
            byte var10000 = 40;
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
                        case 0 -> 46;
                        case 1 -> 77;
                        case 2 -> 55;
                        case 3 -> 96;
                        case 4 -> 115;
                        case 5 -> 44;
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
                        a = var5;
                        b = new String[4];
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

                     var2 = "W\u008cI\u0083<0Æ<\u0011Þ\u000e\u001c¹»6§Î'\u008b6â:6T»\u001c";
                     var4 = "W\u008cI\u0083<0Æ<\u0011Þ\u000e\u001c¹»6§Î'\u008b6â:6T»\u001c".length();
                     var1 = '\b';
                     var8 = -1;
               }

               var10000 = 127;
               var10001 = var2.substring(++var8, var8 + var1);
               var10002 = 0;
            }
         }
   } // PX-FIX end pxClinit
      }

      private static String a(int var0, int var1) {
         int var2 = (var0 ^ -28156) & 65535;
         if (b[var2] == null) {
            char[] var3 = a[var2].toCharArray();

            short var4 = switch (var3[0] & 0xFF) {
               case 0 -> 120;
               case 1 -> 243;
               case 2 -> 126;
               case 3 -> 110;
               case 4 -> 130;
               case 5 -> 198;
               case 6 -> 65;
               case 7 -> 154;
               case 8 -> 186;
               case 9 -> 225;
               case 10 -> 226;
               case 11 -> 62;
               case 12 -> 43;
               case 13 -> 20;
               case 14 -> 196;
               case 15 -> 38;
               case 16 -> 94;
               case 17 -> 26;
               case 18 -> 12;
               case 19 -> 23;
               case 20 -> 104;
               case 21 -> 159;
               case 22 -> 179;
               case 23 -> 165;
               case 24 -> 9;
               case 25 -> 174;
               case 26 -> 55;
               case 27 -> 177;
               case 28 -> 72;
               case 29 -> 252;
               case 30 -> 97;
               case 31 -> 32;
               case 32 -> 253;
               case 33 -> 161;
               case 34 -> 232;
               case 35 -> 220;
               case 36 -> 106;
               case 37 -> 77;
               case 38 -> 148;
               case 39 -> 42;
               case 40 -> 151;
               case 41 -> 189;
               case 42 -> 25;
               case 43 -> 205;
               case 44 -> 57;
               case 45 -> 191;
               case 46 -> 74;
               case 47 -> 101;
               case 48 -> 6;
               case 49 -> 236;
               case 50 -> 40;
               case 51 -> 116;
               case 52 -> 4;
               case 53 -> 210;
               case 54 -> 109;
               case 55 -> 98;
               case 56 -> 108;
               case 57 -> 199;
               case 58 -> 240;
               case 59 -> 239;
               case 60 -> 48;
               case 61 -> 100;
               case 62 -> 53;
               case 63 -> 119;
               case 64 -> 187;
               case 65 -> 219;
               case 66 -> 51;
               case 67 -> 235;
               case 68 -> 249;
               case 69 -> 251;
               case 70 -> 250;
               case 71 -> 190;
               case 72 -> 19;
               case 73 -> 59;
               case 74 -> 234;
               case 75 -> 99;
               case 76 -> 124;
               case 77 -> 102;
               case 78 -> 138;
               case 79 -> 60;
               case 80 -> 244;
               case 81 -> 35;
               case 82 -> 207;
               case 83 -> 241;
               case 84 -> 18;
               case 85 -> 13;
               case 86 -> 50;
               case 87 -> 76;
               case 88 -> 73;
               case 89 -> 247;
               case 90 -> 58;
               case 91 -> 233;
               case 92 -> 44;
               case 93 -> 255;
               case 94 -> 201;
               case 95 -> 127;
               case 96 -> 242;
               case 97 -> 162;
               case 98 -> 113;
               case 99 -> 39;
               case 100 -> 166;
               case 101 -> 52;
               case 102 -> 86;
               case 103 -> 229;
               case 104 -> 87;
               case 105 -> 84;
               case 106 -> 79;
               case 107 -> 132;
               case 108 -> 69;
               case 109 -> 54;
               case 110 -> 145;
               case 111 -> 168;
               case 112 -> 112;
               case 113 -> 115;
               case 114 -> 111;
               case 115 -> 117;
               case 116 -> 0;
               case 117 -> 204;
               case 118 -> 88;
               case 119 -> 82;
               case 120 -> 93;
               case 121 -> 173;
               case 122 -> 90;
               case 123 -> 193;
               case 124 -> 29;
               case 125 -> 181;
               case 126 -> 140;
               case 127 -> 68;
               case 128 -> 28;
               case 129 -> 47;
               case 130 -> 80;
               case 131 -> 75;
               case 132 -> 45;
               case 133 -> 5;
               case 134 -> 134;
               case 135 -> 96;
               case 136 -> 248;
               case 137 -> 137;
               case 138 -> 214;
               case 139 -> 1;
               case 140 -> 200;
               case 141 -> 222;
               case 142 -> 206;
               case 143 -> 95;
               case 144 -> 135;
               case 145 -> 133;
               case 146 -> 21;
               case 147 -> 169;
               case 148 -> 49;
               case 149 -> 182;
               case 150 -> 128;
               case 151 -> 213;
               case 152 -> 183;
               case 153 -> 227;
               case 154 -> 202;
               case 155 -> 194;
               case 156 -> 228;
               case 157 -> 64;
               case 158 -> 143;
               case 159 -> 33;
               case 160 -> 24;
               case 161 -> 144;
               case 162 -> 66;
               case 163 -> 46;
               case 164 -> 118;
               case 165 -> 192;
               case 166 -> 230;
               case 167 -> 170;
               case 168 -> 56;
               case 169 -> 22;
               case 170 -> 218;
               case 171 -> 121;
               case 172 -> 41;
               case 173 -> 3;
               case 174 -> 208;
               case 175 -> 212;
               case 176 -> 34;
               case 177 -> 15;
               case 178 -> 215;
               case 179 -> 89;
               case 180 -> 147;
               case 181 -> 156;
               case 182 -> 175;
               case 183 -> 36;
               case 184 -> 150;
               case 185 -> 2;
               case 186 -> 81;
               case 187 -> 184;
               case 188 -> 246;
               case 189 -> 83;
               case 190 -> 216;
               case 191 -> 107;
               case 192 -> 61;
               case 193 -> 155;
               case 194 -> 16;
               case 195 -> 114;
               case 196 -> 180;
               case 197 -> 238;
               case 198 -> 178;
               case 199 -> 163;
               case 200 -> 221;
               case 201 -> 122;
               case 202 -> 10;
               case 203 -> 245;
               case 204 -> 142;
               case 205 -> 167;
               case 206 -> 149;
               case 207 -> 70;
               case 208 -> 7;
               case 209 -> 171;
               case 210 -> 141;
               case 211 -> 27;
               case 212 -> 209;
               case 213 -> 78;
               case 214 -> 123;
               case 215 -> 176;
               case 216 -> 237;
               case 217 -> 31;
               case 218 -> 146;
               case 219 -> 139;
               case 220 -> 67;
               case 221 -> 71;
               case 222 -> 164;
               case 223 -> 224;
               case 224 -> 211;
               case 225 -> 11;
               case 226 -> 92;
               case 227 -> 125;
               case 228 -> 129;
               case 229 -> 30;
               case 230 -> 103;
               case 231 -> 217;
               case 232 -> 85;
               case 233 -> 152;
               case 234 -> 172;
               case 235 -> 131;
               case 236 -> 203;
               case 237 -> 153;
               case 238 -> 136;
               case 239 -> 91;
               case 240 -> 158;
               case 241 -> 188;
               case 242 -> 157;
               case 243 -> 105;
               case 244 -> 17;
               case 245 -> 254;
               case 246 -> 185;
               case 247 -> 14;
               case 248 -> 223;
               case 249 -> 8;
               case 250 -> 37;
               case 251 -> 231;
               case 252 -> 63;
               case 253 -> 160;
               case 254 -> 195;
               default -> 197;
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

   // >>> SYN6-BACKFILL-BEGIN (from .analysis/me-octo-only.jar; do not edit by hand)
   public static me.octo.client.llllIllllllIllllIlIlllllllIllIIlIlllIIIlllllllIlIIIlIIIlIIIIllIIllllIlIlIIIllIIlIIIlI.IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll a(me.octo.client.llllIllllllIllllIlIlllllllIllIIlIlllIIIlllllllIlIIIlIIIlIIIIllIIllllIlIlIIIllIIlIIIlI.IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll p0, java.lang.String p1, float p2, int p3, java.lang.Object p4) {
      if (llIlllIIIIIlllIIlIllllIIlIllIllIIllllIIllllllIIIllIIlIIllIllIIlIlllllllIIIlIlIIIlIlll.n() != null) {
         return p0.a(p1, (p3 & 1) != 0 ? p0.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII : p2);
      }
      if ((p3 & 1) != 0) {
         p1 = p0.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl;
      }
      if ((p3 & 2) != 0) {
         p2 = p0.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII;
      }
      return p0.a(p1, p2);
   }
   // >>> SYN6-BACKFILL-END
   }

   public static final class IIlllIlIIIlllllllIIlllllIIIlIIllIIlllIlllllIIlIllllIIlllIIllllIIlIlIllllIllIlllllIlll {
      @NotNull
      private final String IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl;
      @NotNull
      private final String lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII;
      private final float IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl;
      private static String[] a;
      private static String[] b;

      public IIlllIlIIIlllllllIIlllllIIIlIIllIIlllIlllllIIlIllllIIlllIIllllIIlIlIllllIllIlllllIlll(@NotNull String var1, @NotNull String var2, float var3) {
         short var10001 = 15516;
         short var10002 = 17097;
         Intrinsics.checkNotNullParameter(var1, "label");
         var10001 = 15512;
         var10002 = -25503;
         Intrinsics.checkNotNullParameter(var2, "value");
         super();
         this.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl = var1;
         this.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII = var2;
         this.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl = var3;
      }

      @NotNull
      public final String a() {
         return this.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl;
      }

      @NotNull
      public final String b() {
         return this.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII;
      }

      public final float c() {
         return this.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl;
      }

      @NotNull
      public final String d() {
         return this.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl;
      }

      @NotNull
      public final String e() {
         return this.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII;
      }

      public final float f() {
         return this.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl;
      }

      @NotNull
      public final llllIllllllIllllIlIlllllllIllIIlIlllIIIlllllllIlIIIlIIIlIIIIllIIllllIlIlIIIllIIlIIIlI.IIlllIlIIIlllllllIIlllllIIIlIIllIIlllIlllllIIlIllllIIlllIIllllIIlIlIllllIllIlllllIlll a(
         @NotNull String var1, @NotNull String var2, float var3
      ) {
         short var10001 = 15513;
         short var10002 = 13145;
         Intrinsics.checkNotNullParameter(var1, "label");
         var10001 = 15517;
         var10002 = -26740;
         Intrinsics.checkNotNullParameter(var2, "value");
         return new llllIllllllIllllIlIlllllllIllIIlIlllIIIlllllllIlIIIlIIIlIIIIllIIllllIlIlIIIllIIlIIIlI.IIlllIlIIIlllllllIIlllllIIIlIIllIIlllIlllllIIlIllllIIlllIIllllIIlIlIllllIllIlllllIlll(
            var1, var2, var3
         );
      }

      @NotNull
      @Override
      public String toString() {
         short var10000 = 15519;
         float var1 = this.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl;
         String var2 = this.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII;
         String var3 = this.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl;
         short var10001 = 4957;
         short var10002 = 15514;
         short var10003 = 23930;
         short var10004 = 15518;
         short var10005 = 17989;
         return "MacroBreakdown(label=" + var3 + ", value=" + var2 + ", pct=" + var1 + ")";
      }

      @Override
      public int hashCode() {
         int var1 = this.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.hashCode();
         var1 = var1 * 31 + this.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII.hashCode();
         return var1 * 31 + Float.hashCode(this.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl);
      }

      @Override
      public boolean equals(@Nullable Object var1) {
         int[] var2 = llIlllIIIIIlllIIlIllllIIlIllIllIIllllIIllllllIIIllIIlIIllIllIIlIlllllllIIIlIlIIIlIlll.n();
         Object var10000 = this;
         if (var2 == null) {
            if (this == var1) {
               return true;
            }

            var10000 = var1;
         }

         if (var2 == null) {
            if (!(
               var10000 instanceof llllIllllllIllllIlIlllllllIllIIlIlllIIIlllllllIlIIIlIIIlIIIIllIIllllIlIlIIIllIIlIIIlI.IIlllIlIIIlllllllIIlllllIIIlIIllIIlllIlllllIIlIllllIIlllIIllllIIlIlIllllIllIlllllIlll
            )) {
               return false;
            }

            var10000 = var1;
         }

         llllIllllllIllllIlIlllllllIllIIlIlllIIIlllllllIlIIIlIIIlIIIIllIIllllIlIlIIIllIIlIIIlI.IIlllIlIIIlllllllIIlllllIIIlIIllIIlllIlllllIIlIllllIIlllIIllllIIlIlIllllIllIlllllIlll var3 = (llllIllllllIllllIlIlllllllIllIIlIlllIIIlllllllIlIIIlIIIlIIIIllIIllllIlIlIIIllIIlIIIlI.IIlllIlIIIlllllllIIlllllIIIlIIllIIlllIlllllIIlIllllIIlllIIllllIIlIlIllllIllIlllllIlll)var10000;
         int var4 = ((Intrinsics.areEqual(
            this.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl,
            var3.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl
         )) ? 1 : 0);
         if (var2 == null) {
            if (var4 == 0) {
               return false;
            }

            var4 = ((Intrinsics.areEqual(
               this.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII,
               var3.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII
            )) ? 1 : 0);
         }

         if (var2 == null) {
            if (var4 == 0) {
               return false;
            }

            var4 = Float.compare(
               this.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl,
               var3.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl
            );
         }

         if (var2 == null) {
            if (var4 != 0) {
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
         String[] var5 = new String[7];
         int var3 = 0;
         String var2 = "\bÐ=A9\u0005ËM\u0012â\u001a\u0006¾ß±Ïà|\u0015\u0007\u0089Ø}§ffË?d½9\u009f©*T¶z\"ºÒ\u00056\n\u00ad\ní";
         int var4 = "\bÐ=A9\u0005ËM\u0012â\u001a\u0006¾ß±Ïà|\u0015\u0007\u0089Ø}§ffË?d½9\u009f©*T¶z\"ºÒ\u00056\n\u00ad\ní".length();
         char var1 = 5;
         int var8 = -1;

         label52:
         while (true) {
            byte var10000 = 124;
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
                        case 0 -> 58;
                        case 1 -> 86;
                        case 2 -> 11;
                        case 3 -> 74;
                        case 4 -> 78;
                        case 5 -> 13;
                        default -> 88;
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
                        b = new String[7];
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

                     var2 = "ô¿\b\u00065\b[V¡V\u0096ï\u009eÙ";
                     var4 = "ô¿\b\u00065\b[V¡V\u0096ï\u009eÙ".length();
                     var1 = 5;
                     var8 = -1;
               }

               var10000 = 26;
               var10001 = var2.substring(++var8, var8 + var1);
               var10002 = 0;
            }
         }
   } // PX-FIX end pxClinit
      }

      private static String a(int var0, int var1) {
         int var2 = (var0 ^ 15516) & 65535;
         if (b[var2] == null) {
            char[] var3 = a[var2].toCharArray();

            short var4 = switch (var3[0] & 0xFF) {
               case 0 -> 117;
               case 1 -> 124;
               case 2 -> 68;
               case 3 -> 55;
               case 4 -> 244;
               case 5 -> 200;
               case 6 -> 38;
               case 7 -> 146;
               case 8 -> 94;
               case 9 -> 69;
               case 10 -> 76;
               case 11 -> 192;
               case 12 -> 138;
               case 13 -> 80;
               case 14 -> 144;
               case 15 -> 241;
               case 16 -> 86;
               case 17 -> 126;
               case 18 -> 131;
               case 19 -> 157;
               case 20 -> 42;
               case 21 -> 242;
               case 22 -> 121;
               case 23 -> 148;
               case 24 -> 162;
               case 25 -> 71;
               case 26 -> 175;
               case 27 -> 54;
               case 28 -> 46;
               case 29 -> 39;
               case 30 -> 195;
               case 31 -> 25;
               case 32 -> 210;
               case 33 -> 255;
               case 34 -> 219;
               case 35 -> 119;
               case 36 -> 214;
               case 37 -> 132;
               case 38 -> 217;
               case 39 -> 84;
               case 40 -> 120;
               case 41 -> 23;
               case 42 -> 1;
               case 43 -> 143;
               case 44 -> 228;
               case 45 -> 173;
               case 46 -> 174;
               case 47 -> 229;
               case 48 -> 230;
               case 49 -> 74;
               case 50 -> 79;
               case 51 -> 26;
               case 52 -> 27;
               case 53 -> 142;
               case 54 -> 43;
               case 55 -> 213;
               case 56 -> 12;
               case 57 -> 180;
               case 58 -> 155;
               case 59 -> 253;
               case 60 -> 100;
               case 61 -> 6;
               case 62 -> 0;
               case 63 -> 72;
               case 64 -> 3;
               case 65 -> 81;
               case 66 -> 206;
               case 67 -> 224;
               case 68 -> 252;
               case 69 -> 222;
               case 70 -> 218;
               case 71 -> 169;
               case 72 -> 47;
               case 73 -> 14;
               case 74 -> 66;
               case 75 -> 202;
               case 76 -> 115;
               case 77 -> 225;
               case 78 -> 167;
               case 79 -> 186;
               case 80 -> 7;
               case 81 -> 227;
               case 82 -> 215;
               case 83 -> 133;
               case 84 -> 77;
               case 85 -> 75;
               case 86 -> 88;
               case 87 -> 114;
               case 88 -> 166;
               case 89 -> 83;
               case 90 -> 182;
               case 91 -> 5;
               case 92 -> 238;
               case 93 -> 190;
               case 94 -> 170;
               case 95 -> 50;
               case 96 -> 181;
               case 97 -> 152;
               case 98 -> 102;
               case 99 -> 231;
               case 100 -> 188;
               case 101 -> 232;
               case 102 -> 204;
               case 103 -> 247;
               case 104 -> 122;
               case 105 -> 221;
               case 106 -> 17;
               case 107 -> 51;
               case 108 -> 28;
               case 109 -> 103;
               case 110 -> 235;
               case 111 -> 18;
               case 112 -> 91;
               case 113 -> 233;
               case 114 -> 40;
               case 115 -> 116;
               case 116 -> 168;
               case 117 -> 243;
               case 118 -> 184;
               case 119 -> 137;
               case 120 -> 251;
               case 121 -> 107;
               case 122 -> 52;
               case 123 -> 35;
               case 124 -> 128;
               case 125 -> 11;
               case 126 -> 112;
               case 127 -> 250;
               case 128 -> 45;
               case 129 -> 61;
               case 130 -> 9;
               case 131 -> 141;
               case 132 -> 185;
               case 133 -> 85;
               case 134 -> 60;
               case 135 -> 203;
               case 136 -> 151;
               case 137 -> 73;
               case 138 -> 33;
               case 139 -> 211;
               case 140 -> 41;
               case 141 -> 145;
               case 142 -> 92;
               case 143 -> 183;
               case 144 -> 20;
               case 145 -> 34;
               case 146 -> 31;
               case 147 -> 87;
               case 148 -> 177;
               case 149 -> 245;
               case 150 -> 15;
               case 151 -> 234;
               case 152 -> 49;
               case 153 -> 194;
               case 154 -> 212;
               case 155 -> 53;
               case 156 -> 30;
               case 157 -> 135;
               case 158 -> 163;
               case 159 -> 209;
               case 160 -> 70;
               case 161 -> 105;
               case 162 -> 136;
               case 163 -> 154;
               case 164 -> 127;
               case 165 -> 160;
               case 166 -> 237;
               case 167 -> 205;
               case 168 -> 58;
               case 169 -> 16;
               case 170 -> 216;
               case 171 -> 97;
               case 172 -> 178;
               case 173 -> 63;
               case 174 -> 197;
               case 175 -> 101;
               case 176 -> 19;
               case 177 -> 196;
               case 178 -> 149;
               case 179 -> 65;
               case 180 -> 89;
               case 181 -> 189;
               case 182 -> 150;
               case 183 -> 147;
               case 184 -> 57;
               case 185 -> 2;
               case 186 -> 110;
               case 187 -> 208;
               case 188 -> 156;
               case 189 -> 179;
               case 190 -> 171;
               case 191 -> 36;
               case 192 -> 226;
               case 193 -> 95;
               case 194 -> 4;
               case 195 -> 139;
               case 196 -> 21;
               case 197 -> 44;
               case 198 -> 164;
               case 199 -> 93;
               case 200 -> 240;
               case 201 -> 90;
               case 202 -> 172;
               case 203 -> 158;
               case 204 -> 201;
               case 205 -> 24;
               case 206 -> 99;
               case 207 -> 134;
               case 208 -> 236;
               case 209 -> 254;
               case 210 -> 111;
               case 211 -> 198;
               case 212 -> 161;
               case 213 -> 22;
               case 214 -> 96;
               case 215 -> 199;
               case 216 -> 165;
               case 217 -> 56;
               case 218 -> 8;
               case 219 -> 248;
               case 220 -> 29;
               case 221 -> 37;
               case 222 -> 129;
               case 223 -> 48;
               case 224 -> 246;
               case 225 -> 13;
               case 226 -> 62;
               case 227 -> 140;
               case 228 -> 118;
               case 229 -> 193;
               case 230 -> 223;
               case 231 -> 104;
               case 232 -> 64;
               case 233 -> 191;
               case 234 -> 123;
               case 235 -> 67;
               case 236 -> 98;
               case 237 -> 153;
               case 238 -> 207;
               case 239 -> 32;
               case 240 -> 106;
               case 241 -> 82;
               case 242 -> 220;
               case 243 -> 130;
               case 244 -> 176;
               case 245 -> 109;
               case 246 -> 159;
               case 247 -> 108;
               case 248 -> 113;
               case 249 -> 249;
               case 250 -> 10;
               case 251 -> 239;
               case 252 -> 78;
               case 253 -> 187;
               case 254 -> 59;
               default -> 125;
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

   // >>> SYN6-BACKFILL-BEGIN (from .analysis/me-octo-only.jar; do not edit by hand)
   public static me.octo.client.llllIllllllIllllIlIlllllllIllIIlIlllIIIlllllllIlIIIlIIIlIIIIllIIllllIlIlIIIllIIlIIIlI.IIlllIlIIIlllllllIIlllllIIIlIIllIIlllIlllllIIlIllllIIlllIIllllIIlIlIllllIllIlllllIlll a(me.octo.client.llllIllllllIllllIlIlllllllIllIIlIlllIIIlllllllIlIIIlIIIlIIIIllIIllllIlIlIIIllIIlIIIlI.IIlllIlIIIlllllllIIlllllIIIlIIllIIlllIlllllIIlIllllIIlllIIllllIIlIlIllllIllIlllllIlll p0, java.lang.String p1, java.lang.String p2, float p3, int p4, java.lang.Object p5) {
      if (llIlllIIIIIlllIIlIllllIIlIllIllIIllllIIllllllIIIllIIlIIllIllIIlIlllllllIIIlIlIIIlIlll.n() != null) {
         return p0.a(p1, p2, (p4 & 1) != 0 ? p0.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl : p3);
      }
      if ((p4 & 1) != 0) {
         p1 = p0.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl;
      }
      if ((p4 & 2) != 0) {
         p2 = p0.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII;
      }
      if ((p4 & 4) != 0) {
         p3 = p0.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl;
      }
      return p0.a(p1, p2, p3);
   }
   // >>> SYN6-BACKFILL-END
   }

   private static final class IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI {
      @NotNull
      private final List<llllIllllllIllllIlIlllllllIllIIlIlllIIIlllllllIlIIIlIIIlIIIIllIIllllIlIlIIIllIIlIIIlI.IIIIIIIIlIIIIIlIlllIllllIllllIlIlllIIllIIlllIIIlIIIlllIlIlIlIIlllIIlllIIIIIlIIIlIIllI> IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl;
      @NotNull
      private final List<llllIllllllIllllIlIlllllllIllIIlIlllIIIlllllllIlIIIlIIIlIIIIllIIllllIlIlIIIllIIlIIIlI.IIlllIlIIIlllllllIIlllllIIIlIIllIIlllIlllllIIlIllllIIlllIIllllIIlIlIllllIllIlllllIlll> lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII;
      @NotNull
      private final List<llllIllllllIllllIlIlllllllIllIIlIlllIIIlllllllIlIIIlIIIlIIIIllIIllllIlIlIIIllIIlIIIlI.IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll> IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl;
      @NotNull
      private final List<llllIllllllIllllIlIlllllllIllIIlIlllIIIlllllllIlIIIlIIIlIIIIllIIllllIlIlIIIllIIlIIIlI.llllIllIIlllIllIIlllIllIIIIlIlIIIIIllIIIlIlllIIllIIllllllIlIlllIIIllIlIIlIlIIllIIIIll> lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI;
      @NotNull
      private final Map<String, String> IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII;
      private static String[] a;
      private static String[] b;

      public IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI(
         @NotNull List<llllIllllllIllllIlIlllllllIllIIlIlllIIIlllllllIlIIIlIIIlIIIIllIIllllIlIlIIIllIIlIIIlI.IIIIIIIIlIIIIIlIlllIllllIllllIlIlllIIllIIlllIIIlIIIlllIlIlIlIIlllIIlllIIIIIlIIIlIIllI> var1,
         @NotNull List<llllIllllllIllllIlIlllllllIllIIlIlllIIIlllllllIlIIIlIIIlIIIIllIIllllIlIlIIIllIIlIIIlI.IIlllIlIIIlllllllIIlllllIIIlIIllIIlllIlllllIIlIllllIIlllIIllllIIlIlIllllIllIlllllIlll> var2,
         @NotNull List<llllIllllllIllllIlIlllllllIllIIlIlllIIIlllllllIlIIIlIIIlIIIIllIIllllIlIlIIIllIIlIIIlI.IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll> var3,
         @NotNull List<llllIllllllIllllIlIlllllllIllIIlIlllIIIlllllllIlIIIlIIIlIIIIllIIllllIlIlIIIllIIlIIIlI.llllIllIIlllIllIIlllIllIIIIlIlIIIIIllIIIlIlllIIllIIllllllIlIlllIIIllIlIIlIlIIllIIIIll> var4,
         @NotNull Map<String, String> var5
      ) {
         short var10001 = 27211;
         short var10002 = -18134;
         Intrinsics.checkNotNullParameter(var1, "stats");
         var10001 = 27202;
         var10002 = -1636;
         Intrinsics.checkNotNullParameter(var2, "macros");
         var10001 = 27203;
         var10002 = -16366;
         Intrinsics.checkNotNullParameter(var3, "daily");
         var10001 = 27210;
         var10002 = -15465;
         Intrinsics.checkNotNullParameter(var4, "sessions");
         var10001 = 27213;
         var10002 = 12351;
         Intrinsics.checkNotNullParameter(var5, "header");
         super();
         this.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl = var1;
         this.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII = var2;
         this.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl = var3;
         this.lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI = var4;
         this.IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII = var5;
      }

      @NotNull
      public final List<llllIllllllIllllIlIlllllllIllIIlIlllIIIlllllllIlIIIlIIIlIIIIllIIllllIlIlIIIllIIlIIIlI.IIIIIIIIlIIIIIlIlllIllllIllllIlIlllIIllIIlllIIIlIIIlllIlIlIlIIlllIIlllIIIIIlIIIlIIllI> a() {
         return this.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl;
      }

      @NotNull
      public final List<llllIllllllIllllIlIlllllllIllIIlIlllIIIlllllllIlIIIlIIIlIIIIllIIllllIlIlIIIllIIlIIIlI.IIlllIlIIIlllllllIIlllllIIIlIIllIIlllIlllllIIlIllllIIlllIIllllIIlIlIllllIllIlllllIlll> b() {
         return this.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII;
      }

      @NotNull
      public final List<llllIllllllIllllIlIlllllllIllIIlIlllIIIlllllllIlIIIlIIIlIIIIllIIllllIlIlIIIllIIlIIIlI.IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll> c() {
         return this.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl;
      }

      @NotNull
      public final List<llllIllllllIllllIlIlllllllIllIIlIlllIIIlllllllIlIIIlIIIlIIIIllIIllllIlIlIIIllIIlIIIlI.llllIllIIlllIllIIlllIllIIIIlIlIIIIIllIIIlIlllIIllIIllllllIlIlllIIIllIlIIlIlIIllIIIIll> d() {
         return this.lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI;
      }

      @NotNull
      public final Map<String, String> e() {
         return this.IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII;
      }

      @NotNull
      public final List<llllIllllllIllllIlIlllllllIllIIlIlllIIIlllllllIlIIIlIIIlIIIIllIIllllIlIlIIIllIIlIIIlI.IIIIIIIIlIIIIIlIlllIllllIllllIlIlllIIllIIlllIIIlIIIlllIlIlIlIIlllIIlllIIIIIlIIIlIIllI> f() {
         return this.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl;
      }

      @NotNull
      public final List<llllIllllllIllllIlIlllllllIllIIlIlllIIIlllllllIlIIIlIIIlIIIIllIIllllIlIlIIIllIIlIIIlI.IIlllIlIIIlllllllIIlllllIIIlIIllIIlllIlllllIIlIllllIIlllIIllllIIlIlIllllIllIlllllIlll> g() {
         return this.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII;
      }

      @NotNull
      public final List<llllIllllllIllllIlIlllllllIllIIlIlllIIIlllllllIlIIIlIIIlIIIIllIIllllIlIlIIIllIIlIIIlI.IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll> h() {
         return this.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl;
      }

      @NotNull
      public final List<llllIllllllIllllIlIlllllllIllIIlIlllIIIlllllllIlIIIlIIIlIIIIllIIllllIlIlIIIllIIlIIIlI.llllIllIIlllIllIIlllIllIIIIlIlIIIIIllIIIlIlllIIllIIllllllIlIlllIIIllIlIIlIlIIllIIIIll> i() {
         return this.lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI;
      }

      @NotNull
      public final Map<String, String> j() {
         return this.IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII;
      }

      @NotNull
      public final llllIllllllIllllIlIlllllllIllIIlIlllIIIlllllllIlIIIlIIIlIIIIllIIllllIlIlIIIllIIlIIIlI.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI a(
         @NotNull List<llllIllllllIllllIlIlllllllIllIIlIlllIIIlllllllIlIIIlIIIlIIIIllIIllllIlIlIIIllIIlIIIlI.IIIIIIIIlIIIIIlIlllIllllIllllIlIlllIIllIIlllIIIlIIIlllIlIlIlIIlllIIlllIIIIIlIIIlIIllI> var1,
         @NotNull List<llllIllllllIllllIlIlllllllIllIIlIlllIIIlllllllIlIIIlIIIlIIIIllIIllllIlIlIIIllIIlIIIlI.IIlllIlIIIlllllllIIlllllIIIlIIllIIlllIlllllIIlIllllIIlllIIllllIIlIlIllllIllIlllllIlll> var2,
         @NotNull List<llllIllllllIllllIlIlllllllIllIIlIlllIIIlllllllIlIIIlIIIlIIIIllIIllllIlIlIIIllIIlIIIlI.IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll> var3,
         @NotNull List<llllIllllllIllllIlIlllllllIllIIlIlllIIIlllllllIlIIIlIIIlIIIIllIIllllIlIlIIIllIIlIIIlI.llllIllIIlllIllIIlllIllIIIIlIlIIIIIllIIIlIlllIIllIIllllllIlIlllIIIllIlIIlIlIIllIIIIll> var4,
         @NotNull Map<String, String> var5
      ) {
         short var10001 = 27212;
         short var10002 = -20076;
         Intrinsics.checkNotNullParameter(var1, "stats");
         var10001 = 27201;
         var10002 = -8108;
         Intrinsics.checkNotNullParameter(var2, "macros");
         var10001 = 27215;
         var10002 = -9833;
         Intrinsics.checkNotNullParameter(var3, "daily");
         var10001 = 27209;
         var10002 = -3421;
         Intrinsics.checkNotNullParameter(var4, "sessions");
         var10001 = 27214;
         var10002 = -29070;
         Intrinsics.checkNotNullParameter(var5, "header");
         return new llllIllllllIllllIlIlllllllIllIIlIlllIIIlllllllIlIIIlIIIlIIIIllIIllllIlIlIIIllIIlIIIlI.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI(
            var1, var2, var3, var4, var5
         );
      }

      @NotNull
      @Override
      public String toString() {
         short var10000 = 27208;
         Map var1 = this.IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII;
         List var2 = this.lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI;
         List var3 = this.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl;
         List var4 = this.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII;
         List var5 = this.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl;
         short var10001 = 8585;
         short var10002 = 27206;
         short var10003 = 949;
         short var10004 = 27207;
         short var10005 = 12588;
         short var10006 = 27200;
         short var10007 = -7709;
         short var10008 = 27205;
         short var10009 = -32648;
         return "AccountData(stats=" + var5 + ", macros=" + var4 + ", daily=" + var3 + ", sessions=" + var2 + ", header=" + var1 + ")";
      }

      @Override
      public int hashCode() {
         int var1 = this.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.hashCode();
         var1 = var1 * 31 + this.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII.hashCode();
         var1 = var1 * 31 + this.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl.hashCode();
         var1 = var1 * 31 + this.lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI.hashCode();
         return var1 * 31 + this.IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII.hashCode();
      }

      @Override
      public boolean equals(@Nullable Object var1) {
         int[] var2 = llIlllIIIIIlllIIlIllllIIlIllIllIIllllIIllllllIIIllIIlIIllIllIIlIlllllllIIIlIlIIIlIlll.n();
         Object var10000 = this;
         if (var2 == null) {
            if (this == var1) {
               return true;
            }

            var10000 = var1;
         }

         if (var2 == null) {
            if (!(
               var10000 instanceof llllIllllllIllllIlIlllllllIllIIlIlllIIIlllllllIlIIIlIIIlIIIIllIIllllIlIlIIIllIIlIIIlI.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI
            )) {
               return false;
            }

            var10000 = var1;
         }

         llllIllllllIllllIlIlllllllIllIIlIlllIIIlllllllIlIIIlIIIlIIIIllIIllllIlIlIIIllIIlIIIlI.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI var3 = (llllIllllllIllllIlIlllllllIllIIlIlllIIIlllllllIlIIIlIIIlIIIIllIIllllIlIlIIIllIIlIIIlI.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI)var10000;
         boolean var4 = Intrinsics.areEqual(
            this.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl,
            var3.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl
         );
         if (var2 == null) {
            if (!var4) {
               return false;
            }

            var4 = Intrinsics.areEqual(
               this.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII,
               var3.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII
            );
         }

         if (var2 == null) {
            if (!var4) {
               return false;
            }

            var4 = Intrinsics.areEqual(
               this.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl,
               var3.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl
            );
         }

         if (var2 == null) {
            if (!var4) {
               return false;
            }

            var4 = Intrinsics.areEqual(
               this.lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI,
               var3.lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI
            );
         }

         if (var2 == null) {
            if (!var4) {
               return false;
            }

            var4 = Intrinsics.areEqual(
               this.IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII,
               var3.IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII
            );
         }

         if (var2 == null) {
            if (!var4) {
               return false;
            }

            var4 = true;
         }

         return var4;
      }

      // $VF: Irreducible bytecode was duplicated to produce valid code
      static {
   pxClinit: { // PX-FIX
      char[] var20 = null; // PX-FIX
         String[] var5 = new String[15];
         int var3 = 0;
         String var2 = "\u0010\u0093àËù\bÓd\u008a\u0001þ\u0001ý \b¶¤&\u0019k\u0002OÀ\u0012Ú%ÏóXÁ¬®ió6w«¿x\u001e¯3\u0005:\bX\u0017í\u0006Ô@\u0000\u0092ó\u009b\u0006Ø\u0091\u0081¨ÃÜ\u0005f7._ \u0005$\u0086\u009bÆ\u0095\u0006\u009dA\u008e j\u0018\u0006\u0007\u008aÝY\u00007\u000b\u008döõ¨\u000bü\u001d\u009cîüt\b\u0088ôBì\u0012ïwP";
         int var4 = "\u0010\u0093àËù\bÓd\u008a\u0001þ\u0001ý \b¶¤&\u0019k\u0002OÀ\u0012Ú%ÏóXÁ¬®ió6w«¿x\u001e¯3\u0005:\bX\u0017í\u0006Ô@\u0000\u0092ó\u009b\u0006Ø\u0091\u0081¨ÃÜ\u0005f7._ \u0005$\u0086\u009bÆ\u0095\u0006\u009dA\u008e j\u0018\u0006\u0007\u008aÝY\u00007\u000b\u008döõ¨\u000bü\u001d\u009cîüt\b\u0088ôBì\u0012ïwP"
            .length();
         char var1 = 5;
         int var8 = -1;

         label52:
         while (true) {
            byte var10000 = 88;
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
                        case 0 -> 14;
                        case 1 -> 123;
                        case 2 -> 12;
                        case 3 -> 11;
                        case 4 -> 9;
                        case 5 -> 97;
                        default -> 122;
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
                        b = new String[15];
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

                     var2 = "¯\u00843~\u0082?¤EÐ\tM<jm\u000eÏ}\u008e ";
                     var4 = "¯\u00843~\u0082?¤EÐ\tM<jm\u000eÏ}\u008e ".length();
                     var1 = '\t';
                     var8 = -1;
               }

               var10000 = 14;
               var10001 = var2.substring(++var8, var8 + var1);
               var10002 = 0;
            }
         }
   } // PX-FIX end pxClinit
      }

      private static String a(int var0, int var1) {
         int var2 = (var0 ^ 27211) & 65535;
         if (b[var2] == null) {
            char[] var3 = a[var2].toCharArray();

            short var4 = switch (var3[0] & 0xFF) {
               case 0 -> 88;
               case 1 -> 3;
               case 2 -> 162;
               case 3 -> 204;
               case 4 -> 113;
               case 5 -> 139;
               case 6 -> 76;
               case 7 -> 11;
               case 8 -> 154;
               case 9 -> 240;
               case 10 -> 219;
               case 11 -> 10;
               case 12 -> 140;
               case 13 -> 44;
               case 14 -> 133;
               case 15 -> 205;
               case 16 -> 184;
               case 17 -> 165;
               case 18 -> 46;
               case 19 -> 135;
               case 20 -> 211;
               case 21 -> 168;
               case 22 -> 56;
               case 23 -> 251;
               case 24 -> 124;
               case 25 -> 134;
               case 26 -> 64;
               case 27 -> 249;
               case 28 -> 13;
               case 29 -> 85;
               case 30 -> 163;
               case 31 -> 222;
               case 32 -> 39;
               case 33 -> 194;
               case 34 -> 93;
               case 35 -> 191;
               case 36 -> 141;
               case 37 -> 78;
               case 38 -> 190;
               case 39 -> 198;
               case 40 -> 74;
               case 41 -> 244;
               case 42 -> 22;
               case 43 -> 155;
               case 44 -> 232;
               case 45 -> 119;
               case 46 -> 183;
               case 47 -> 57;
               case 48 -> 81;
               case 49 -> 9;
               case 50 -> 110;
               case 51 -> 212;
               case 52 -> 180;
               case 53 -> 203;
               case 54 -> 115;
               case 55 -> 71;
               case 56 -> 67;
               case 57 -> 224;
               case 58 -> 145;
               case 59 -> 0;
               case 60 -> 125;
               case 61 -> 68;
               case 62 -> 63;
               case 63 -> 187;
               case 64 -> 70;
               case 65 -> 166;
               case 66 -> 206;
               case 67 -> 77;
               case 68 -> 253;
               case 69 -> 177;
               case 70 -> 245;
               case 71 -> 21;
               case 72 -> 106;
               case 73 -> 213;
               case 74 -> 200;
               case 75 -> 174;
               case 76 -> 60;
               case 77 -> 23;
               case 78 -> 148;
               case 79 -> 49;
               case 80 -> 235;
               case 81 -> 24;
               case 82 -> 178;
               case 83 -> 176;
               case 84 -> 229;
               case 85 -> 172;
               case 86 -> 150;
               case 87 -> 210;
               case 88 -> 69;
               case 89 -> 117;
               case 90 -> 19;
               case 91 -> 37;
               case 92 -> 95;
               case 93 -> 103;
               case 94 -> 65;
               case 95 -> 111;
               case 96 -> 216;
               case 97 -> 158;
               case 98 -> 218;
               case 99 -> 29;
               case 100 -> 131;
               case 101 -> 5;
               case 102 -> 129;
               case 103 -> 61;
               case 104 -> 35;
               case 105 -> 225;
               case 106 -> 223;
               case 107 -> 202;
               case 108 -> 143;
               case 109 -> 157;
               case 110 -> 43;
               case 111 -> 186;
               case 112 -> 80;
               case 113 -> 48;
               case 114 -> 252;
               case 115 -> 59;
               case 116 -> 144;
               case 117 -> 153;
               case 118 -> 182;
               case 119 -> 169;
               case 120 -> 226;
               case 121 -> 82;
               case 122 -> 72;
               case 123 -> 189;
               case 124 -> 199;
               case 125 -> 8;
               case 126 -> 100;
               case 127 -> 227;
               case 128 -> 254;
               case 129 -> 14;
               case 130 -> 136;
               case 131 -> 99;
               case 132 -> 27;
               case 133 -> 161;
               case 134 -> 105;
               case 135 -> 91;
               case 136 -> 1;
               case 137 -> 242;
               case 138 -> 118;
               case 139 -> 132;
               case 140 -> 188;
               case 141 -> 146;
               case 142 -> 89;
               case 143 -> 192;
               case 144 -> 101;
               case 145 -> 55;
               case 146 -> 142;
               case 147 -> 217;
               case 148 -> 92;
               case 149 -> 52;
               case 150 -> 12;
               case 151 -> 175;
               case 152 -> 42;
               case 153 -> 138;
               case 154 -> 47;
               case 155 -> 6;
               case 156 -> 195;
               case 157 -> 238;
               case 158 -> 181;
               case 159 -> 53;
               case 160 -> 66;
               case 161 -> 171;
               case 162 -> 79;
               case 163 -> 87;
               case 164 -> 207;
               case 165 -> 197;
               case 166 -> 220;
               case 167 -> 18;
               case 168 -> 4;
               case 169 -> 185;
               case 170 -> 231;
               case 171 -> 15;
               case 172 -> 127;
               case 173 -> 84;
               case 174 -> 51;
               case 175 -> 50;
               case 176 -> 25;
               case 177 -> 45;
               case 178 -> 167;
               case 179 -> 122;
               case 180 -> 156;
               case 181 -> 230;
               case 182 -> 102;
               case 183 -> 243;
               case 184 -> 160;
               case 185 -> 75;
               case 186 -> 208;
               case 187 -> 97;
               case 188 -> 7;
               case 189 -> 20;
               case 190 -> 201;
               case 191 -> 30;
               case 192 -> 38;
               case 193 -> 130;
               case 194 -> 121;
               case 195 -> 221;
               case 196 -> 215;
               case 197 -> 248;
               case 198 -> 179;
               case 199 -> 109;
               case 200 -> 17;
               case 201 -> 36;
               case 202 -> 104;
               case 203 -> 246;
               case 204 -> 120;
               case 205 -> 28;
               case 206 -> 241;
               case 207 -> 2;
               case 208 -> 147;
               case 209 -> 114;
               case 210 -> 126;
               case 211 -> 149;
               case 212 -> 209;
               case 213 -> 193;
               case 214 -> 159;
               case 215 -> 62;
               case 216 -> 239;
               case 217 -> 112;
               case 218 -> 116;
               case 219 -> 236;
               case 220 -> 41;
               case 221 -> 31;
               case 222 -> 58;
               case 223 -> 32;
               case 224 -> 16;
               case 225 -> 196;
               case 226 -> 234;
               case 227 -> 151;
               case 228 -> 237;
               case 229 -> 128;
               case 230 -> 173;
               case 231 -> 26;
               case 232 -> 250;
               case 233 -> 98;
               case 234 -> 96;
               case 235 -> 137;
               case 236 -> 54;
               case 237 -> 90;
               case 238 -> 123;
               case 239 -> 255;
               case 240 -> 83;
               case 241 -> 164;
               case 242 -> 73;
               case 243 -> 107;
               case 244 -> 94;
               case 245 -> 170;
               case 246 -> 34;
               case 247 -> 108;
               case 248 -> 233;
               case 249 -> 247;
               case 250 -> 86;
               case 251 -> 214;
               case 252 -> 152;
               case 253 -> 33;
               case 254 -> 228;
               default -> 40;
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

   // >>> SYN6-BACKFILL-BEGIN (from .analysis/me-octo-only.jar; do not edit by hand)
   public static me.octo.client.llllIllllllIllllIlIlllllllIllIIlIlllIIIlllllllIlIIIlIIIlIIIIllIIllllIlIlIIIllIIlIIIlI.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI a(me.octo.client.llllIllllllIllllIlIlllllllIllIIlIlllIIIlllllllIlIIIlIIIlIIIIllIIllllIlIlIIIllIIlIIIlI.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI p0, java.util.List p1, java.util.List p2, java.util.List p3, java.util.List p4, java.util.Map p5, int p6, java.lang.Object p7) {
      if ((p6 & 1) != 0) {
         p1 = p0.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl;
      }
      if ((p6 & 2) != 0) {
         p2 = p0.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII;
      }
      if ((p6 & 4) != 0) {
         p3 = p0.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl;
      }
      if ((p6 & 8) != 0) {
         p4 = p0.lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI;
      }
      if ((p6 & 16) != 0) {
         p5 = p0.IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII;
      }
      return p0.a(p1, p2, p3, p4, p5);
   }
   // >>> SYN6-BACKFILL-END
   }

   public static final class llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll {
      @NotNull
      private final String IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl;
      private final float lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII;
      @NotNull
      private final String IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl;
      private static String[] a;
      private static String[] b;

      public llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll(@NotNull String var1, float var2, @NotNull String var3) {
         short var10001 = -10129;
         short var10002 = -31135;
         Intrinsics.checkNotNullParameter(var1, "name");
         var10001 = -10136;
         var10002 = 8923;
         Intrinsics.checkNotNullParameter(var3, "runtime");
         super();
         this.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl = var1;
         this.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII = var2;
         this.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl = var3;
      }

      @NotNull
      public final String a() {
         return this.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl;
      }

      public final float b() {
         return this.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII;
      }

      @NotNull
      public final String c() {
         return this.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl;
      }

      @NotNull
      public final String d() {
         return this.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl;
      }

      public final float e() {
         return this.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII;
      }

      @NotNull
      public final String f() {
         return this.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl;
      }

      @NotNull
      public final llllIllllllIllllIlIlllllllIllIIlIlllIIIlllllllIlIIIlIIIlIIIIllIIllllIlIlIIIllIIlIIIlI.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll a(
         @NotNull String var1, float var2, @NotNull String var3
      ) {
         short var10001 = -10135;
         short var10002 = -9938;
         Intrinsics.checkNotNullParameter(var1, "name");
         var10001 = -10130;
         var10002 = 4803;
         Intrinsics.checkNotNullParameter(var3, "runtime");
         return new llllIllllllIllllIlIlllllllIllIIlIlllIIIlllllllIlIIIlIIIlIIIIllIIllllIlIlIIIllIIlIIIlI.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll(
            var1, var2, var3
         );
      }

      @NotNull
      @Override
      public String toString() {
         short var10000 = -10131;
         String var1 = this.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl;
         float var2 = this.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII;
         String var3 = this.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl;
         short var10001 = 26764;
         short var10002 = -10132;
         short var10003 = -31155;
         short var10004 = -10133;
         short var10005 = 32129;
         return "Account(name=" + var3 + ", pct=" + var2 + ", runtime=" + var1 + ")";
      }

      @Override
      public int hashCode() {
         int var1 = this.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.hashCode();
         var1 = var1 * 31 + Float.hashCode(this.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII);
         return var1 * 31 + this.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl.hashCode();
      }

      @Override
      public boolean equals(@Nullable Object var1) {
         int[] var2 = llIlllIIIIIlllIIlIllllIIlIllIllIIllllIIllllllIIIllIIlIIllIllIIlIlllllllIIIlIlIIIlIlll.n();
         Object var10000 = this;
         if (var2 == null) {
            if (this == var1) {
               return true;
            }

            var10000 = var1;
         }

         if (var2 == null) {
            if (!(
               var10000 instanceof llllIllllllIllllIlIlllllllIllIIlIlllIIIlllllllIlIIIlIIIlIIIIllIIllllIlIlIIIllIIlIIIlI.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll
            )) {
               return false;
            }

            var10000 = var1;
         }

         llllIllllllIllllIlIlllllllIllIIlIlllIIIlllllllIlIIIlIIIlIIIIllIIllllIlIlIIIllIIlIIIlI.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll var3 = (llllIllllllIllllIlIlllllllIllIIlIlllIIIlllllllIlIIIlIIIlIIIIllIIllllIlIlIIIllIIlIIIlI.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll)var10000;
         int var4 = ((Intrinsics.areEqual(
            this.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl,
            var3.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl
         )) ? 1 : 0);
         if (var2 == null) {
            if (var4 == 0) {
               return false;
            }

            var4 = Float.compare(
               this.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII,
               var3.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII
            );
         }

         if (var2 == null) {
            if (var4 != 0) {
               return false;
            }

            var4 = ((Intrinsics.areEqual(
               this.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl,
               var3.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl
            )) ? 1 : 0);
         }

         if (var2 == null) {
            if (var4 == 0) {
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
         String[] var5 = new String[7];
         int var3 = 0;
         String var2 = "\r\u0098\u0091L2¢ô\u008bJ\u0007¸²-\u0006[}\u0088×a\u000f\u0004\b?õð\u0007óh\u0016\u009drãr\u00040Ùò,";
         int var4 = "\r\u0098\u0091L2¢ô\u008bJ\u0007¸²-\u0006[}\u0088×a\u000f\u0004\b?õð\u0007óh\u0016\u009drãr\u00040Ùò,".length();
         char var1 = '\r';
         int var8 = -1;

         label52:
         while (true) {
            byte var10000 = 103;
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
                        case 0 -> 54;
                        case 1 -> 101;
                        case 2 -> 119;
                        case 3 -> 24;
                        case 4 -> 31;
                        case 5 -> 79;
                        default -> 117;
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
                        b = new String[7];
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

                     var2 = "ÔKsx_ÞV\nÖ\u008dº^þ\"\u0089\u0006Ñ\u0086";
                     var4 = "ÔKsx_ÞV\nÖ\u008dº^þ\"\u0089\u0006Ñ\u0086".length();
                     var1 = 7;
                     var8 = -1;
               }

               var10000 = 66;
               var10001 = var2.substring(++var8, var8 + var1);
               var10002 = 0;
            }
         }
   } // PX-FIX end pxClinit
      }

      private static String a(int var0, int var1) {
         int var2 = (var0 ^ -10131) & 65535;
         if (b[var2] == null) {
            char[] var3 = a[var2].toCharArray();

            short var4 = switch (var3[0] & 0xFF) {
               case 0 -> 95;
               case 1 -> 36;
               case 2 -> 116;
               case 3 -> 17;
               case 4 -> 126;
               case 5 -> 12;
               case 6 -> 184;
               case 7 -> 186;
               case 8 -> 175;
               case 9 -> 92;
               case 10 -> 39;
               case 11 -> 136;
               case 12 -> 145;
               case 13 -> 213;
               case 14 -> 61;
               case 15 -> 72;
               case 16 -> 163;
               case 17 -> 98;
               case 18 -> 46;
               case 19 -> 201;
               case 20 -> 117;
               case 21 -> 167;
               case 22 -> 146;
               case 23 -> 247;
               case 24 -> 162;
               case 25 -> 22;
               case 26 -> 78;
               case 27 -> 134;
               case 28 -> 0;
               case 29 -> 252;
               case 30 -> 41;
               case 31 -> 205;
               case 32 -> 125;
               case 33 -> 20;
               case 34 -> 54;
               case 35 -> 194;
               case 36 -> 200;
               case 37 -> 199;
               case 38 -> 147;
               case 39 -> 172;
               case 40 -> 77;
               case 41 -> 178;
               case 42 -> 130;
               case 43 -> 48;
               case 44 -> 58;
               case 45 -> 246;
               case 46 -> 69;
               case 47 -> 10;
               case 48 -> 139;
               case 49 -> 218;
               case 50 -> 104;
               case 51 -> 187;
               case 52 -> 88;
               case 53 -> 80;
               case 54 -> 160;
               case 55 -> 224;
               case 56 -> 151;
               case 57 -> 120;
               case 58 -> 150;
               case 59 -> 38;
               case 60 -> 211;
               case 61 -> 255;
               case 62 -> 248;
               case 63 -> 102;
               case 64 -> 195;
               case 65 -> 182;
               case 66 -> 122;
               case 67 -> 51;
               case 68 -> 190;
               case 69 -> 4;
               case 70 -> 173;
               case 71 -> 185;
               case 72 -> 62;
               case 73 -> 29;
               case 74 -> 158;
               case 75 -> 196;
               case 76 -> 53;
               case 77 -> 143;
               case 78 -> 67;
               case 79 -> 231;
               case 80 -> 76;
               case 81 -> 169;
               case 82 -> 142;
               case 83 -> 47;
               case 84 -> 166;
               case 85 -> 59;
               case 86 -> 154;
               case 87 -> 7;
               case 88 -> 115;
               case 89 -> 42;
               case 90 -> 229;
               case 91 -> 99;
               case 92 -> 111;
               case 93 -> 96;
               case 94 -> 121;
               case 95 -> 216;
               case 96 -> 233;
               case 97 -> 31;
               case 98 -> 75;
               case 99 -> 174;
               case 100 -> 168;
               case 101 -> 86;
               case 102 -> 232;
               case 103 -> 128;
               case 104 -> 83;
               case 105 -> 240;
               case 106 -> 132;
               case 107 -> 131;
               case 108 -> 64;
               case 109 -> 234;
               case 110 -> 159;
               case 111 -> 37;
               case 112 -> 214;
               case 113 -> 32;
               case 114 -> 112;
               case 115 -> 228;
               case 116 -> 19;
               case 117 -> 204;
               case 118 -> 26;
               case 119 -> 212;
               case 120 -> 217;
               case 121 -> 253;
               case 122 -> 235;
               case 123 -> 144;
               case 124 -> 74;
               case 125 -> 119;
               case 126 -> 97;
               case 127 -> 191;
               case 128 -> 221;
               case 129 -> 60;
               case 130 -> 180;
               case 131 -> 101;
               case 132 -> 244;
               case 133 -> 25;
               case 134 -> 11;
               case 135 -> 239;
               case 136 -> 156;
               case 137 -> 170;
               case 138 -> 113;
               case 139 -> 3;
               case 140 -> 18;
               case 141 -> 152;
               case 142 -> 149;
               case 143 -> 56;
               case 144 -> 87;
               case 145 -> 118;
               case 146 -> 133;
               case 147 -> 157;
               case 148 -> 33;
               case 149 -> 155;
               case 150 -> 65;
               case 151 -> 49;
               case 152 -> 164;
               case 153 -> 71;
               case 154 -> 108;
               case 155 -> 91;
               case 156 -> 106;
               case 157 -> 225;
               case 158 -> 236;
               case 159 -> 165;
               case 160 -> 9;
               case 161 -> 8;
               case 162 -> 243;
               case 163 -> 57;
               case 164 -> 183;
               case 165 -> 227;
               case 166 -> 161;
               case 167 -> 50;
               case 168 -> 123;
               case 169 -> 189;
               case 170 -> 73;
               case 171 -> 107;
               case 172 -> 24;
               case 173 -> 203;
               case 174 -> 66;
               case 175 -> 226;
               case 176 -> 193;
               case 177 -> 215;
               case 178 -> 63;
               case 179 -> 79;
               case 180 -> 135;
               case 181 -> 192;
               case 182 -> 28;
               case 183 -> 129;
               case 184 -> 114;
               case 185 -> 34;
               case 186 -> 209;
               case 187 -> 2;
               case 188 -> 13;
               case 189 -> 43;
               case 190 -> 177;
               case 191 -> 1;
               case 192 -> 82;
               case 193 -> 16;
               case 194 -> 44;
               case 195 -> 81;
               case 196 -> 188;
               case 197 -> 210;
               case 198 -> 141;
               case 199 -> 176;
               case 200 -> 6;
               case 201 -> 251;
               case 202 -> 68;
               case 203 -> 100;
               case 204 -> 237;
               case 205 -> 93;
               case 206 -> 105;
               case 207 -> 202;
               case 208 -> 197;
               case 209 -> 85;
               case 210 -> 35;
               case 211 -> 127;
               case 212 -> 84;
               case 213 -> 206;
               case 214 -> 27;
               case 215 -> 5;
               case 216 -> 230;
               case 217 -> 241;
               case 218 -> 208;
               case 219 -> 181;
               case 220 -> 238;
               case 221 -> 153;
               case 222 -> 148;
               case 223 -> 109;
               case 224 -> 15;
               case 225 -> 254;
               case 226 -> 222;
               case 227 -> 14;
               case 228 -> 124;
               case 229 -> 245;
               case 230 -> 110;
               case 231 -> 45;
               case 232 -> 103;
               case 233 -> 40;
               case 234 -> 179;
               case 235 -> 140;
               case 236 -> 207;
               case 237 -> 219;
               case 238 -> 137;
               case 239 -> 138;
               case 240 -> 52;
               case 241 -> 250;
               case 242 -> 55;
               case 243 -> 242;
               case 244 -> 198;
               case 245 -> 171;
               case 246 -> 249;
               case 247 -> 90;
               case 248 -> 30;
               case 249 -> 70;
               case 250 -> 94;
               case 251 -> 23;
               case 252 -> 89;
               case 253 -> 220;
               case 254 -> 223;
               default -> 21;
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

   // >>> SYN6-BACKFILL-BEGIN (from .analysis/me-octo-only.jar; do not edit by hand)
   public static me.octo.client.llllIllllllIllllIlIlllllllIllIIlIlllIIIlllllllIlIIIlIIIlIIIIllIIllllIlIlIIIllIIlIIIlI.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll a(me.octo.client.llllIllllllIllllIlIlllllllIllIIlIlllIIIlllllllIlIIIlIIIlIIIIllIIllllIlIlIIIllIIlIIIlI.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll p0, java.lang.String p1, float p2, java.lang.String p3, int p4, java.lang.Object p5) {
      if ((p4 & 1) != 0) {
         p1 = p0.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl;
      }
      if ((p4 & 2) != 0) {
         p2 = p0.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII;
      }
      if ((p4 & 4) != 0) {
         p3 = p0.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl;
      }
      return p0.a(p1, p2, p3);
   }
   // >>> SYN6-BACKFILL-END
   }

   public static final class llllIllIIlllIllIIlllIllIIIIlIlIIIIIllIIIlIlllIIllIIllllllIlIlllIIIllIlIIlIlIIllIIIIll {
      private final boolean IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl;
      @NotNull
      private final String lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII;
      @NotNull
      private final String IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl;
      @NotNull
      private final String lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI;
      @NotNull
      private final String IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII;
      private static String[] a;
      private static String[] b;

      public llllIllIIlllIllIIlllIllIIIIlIlIIIIIllIIIlIlllIIllIIllllllIlIlllIIIllIlIIlIlIIllIIIIll(
         boolean var1, @NotNull String var2, @NotNull String var3, @NotNull String var4, @NotNull String var5
      ) {
         short var10001 = 1023;
         short var10002 = -19292;
         Intrinsics.checkNotNullParameter(var2, "username");
         var10001 = 1022;
         var10002 = 31883;
         Intrinsics.checkNotNullParameter(var3, "macro");
         var10001 = 1019;
         var10002 = -18201;
         Intrinsics.checkNotNullParameter(var4, "dur");
         var10001 = 1020;
         var10002 = 23740;
         Intrinsics.checkNotNullParameter(var5, "whenLabel");
         super();
         this.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl = var1;
         this.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII = var2;
         this.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl = var3;
         this.lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI = var4;
         this.IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII = var5;
      }

      public final boolean a() {
         return this.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl;
      }

      @NotNull
      public final String b() {
         return this.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII;
      }

      @NotNull
      public final String c() {
         return this.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl;
      }

      @NotNull
      public final String d() {
         return this.lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI;
      }

      @NotNull
      public final String e() {
         return this.IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII;
      }

      public final boolean f() {
         return this.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl;
      }

      @NotNull
      public final String g() {
         return this.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII;
      }

      @NotNull
      public final String h() {
         return this.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl;
      }

      @NotNull
      public final String i() {
         return this.lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI;
      }

      @NotNull
      public final String j() {
         return this.IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII;
      }

      @NotNull
      public final llllIllllllIllllIlIlllllllIllIIlIlllIIIlllllllIlIIIlIIIlIIIIllIIllllIlIlIIIllIIlIIIlI.llllIllIIlllIllIIlllIllIIIIlIlIIIIIllIIIlIlllIIllIIllllllIlIlllIIIllIlIIlIlIIllIIIIll a(
         boolean var1, @NotNull String var2, @NotNull String var3, @NotNull String var4, @NotNull String var5
      ) {
         short var10001 = 1015;
         short var10002 = 8320;
         Intrinsics.checkNotNullParameter(var2, "username");
         var10001 = 1017;
         var10002 = 19972;
         Intrinsics.checkNotNullParameter(var3, "macro");
         var10001 = 1021;
         var10002 = -2878;
         Intrinsics.checkNotNullParameter(var4, "dur");
         var10001 = 1008;
         var10002 = -27075;
         Intrinsics.checkNotNullParameter(var5, "whenLabel");
         return new llllIllllllIllllIlIlllllllIllIIlIlllIIIlllllllIlIIIlIIIlIIIIllIIllllIlIlIIIllIIlIIIlI.llllIllIIlllIllIIlllIllIIIIlIlIIIIIllIIIlIlllIIllIIllllllIlIlllIIIllIlIIlIlIIllIIIIll(
            var1, var2, var3, var4, var5
         );
      }

      @NotNull
      @Override
      public String toString() {
         short var10000 = 1011;
         String var1 = this.IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII;
         String var2 = this.lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI;
         String var3 = this.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl;
         String var4 = this.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII;
         boolean var5 = this.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl;
         short var10001 = -12497;
         short var10002 = 1016;
         short var10003 = -9997;
         short var10004 = 1018;
         short var10005 = -1395;
         short var10006 = 1009;
         short var10007 = 8722;
         short var10008 = 1010;
         short var10009 = 19536;
         return "Session(live=" + var5 + ", username=" + var4 + ", macro=" + var3 + ", dur=" + var2 + ", whenLabel=" + var1 + ")";
      }

      @Override
      public int hashCode() {
         int var1 = Boolean.hashCode(this.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl);
         var1 = var1 * 31 + this.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII.hashCode();
         var1 = var1 * 31 + this.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl.hashCode();
         var1 = var1 * 31 + this.lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI.hashCode();
         return var1 * 31 + this.IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII.hashCode();
      }

      @Override
      public boolean equals(@Nullable Object var1) {
         int[] var2 = llIlllIIIIIlllIIlIllllIIlIllIllIIllllIIllllllIIIllIIlIIllIllIIlIlllllllIIIlIlIIIlIlll.n();
         Object var10000 = this;
         if (var2 == null) {
            if (this == var1) {
               return true;
            }

            var10000 = var1;
         }

         if (var2 == null) {
            if (!(
               var10000 instanceof llllIllllllIllllIlIlllllllIllIIlIlllIIIlllllllIlIIIlIIIlIIIIllIIllllIlIlIIIllIIlIIIlI.llllIllIIlllIllIIlllIllIIIIlIlIIIIIllIIIlIlllIIllIIllllllIlIlllIIIllIlIIlIlIIllIIIIll
            )) {
               return false;
            }

            var10000 = var1;
         }

         llllIllllllIllllIlIlllllllIllIIlIlllIIIlllllllIlIIIlIIIlIIIIllIIllllIlIlIIIllIIlIIIlI.llllIllIIlllIllIIlllIllIIIIlIlIIIIIllIIIlIlllIIllIIllllllIlIlllIIIllIlIIlIlIIllIIIIll var3 = (llllIllllllIllllIlIlllllllIllIIlIlllIIIlllllllIlIIIlIIIlIIIIllIIllllIlIlIIIllIIlIIIlI.llllIllIIlllIllIIlllIllIIIIlIlIIIIIllIIIlIlllIIllIIllllllIlIlllIIIllIlIIlIlIIllIIIIll)var10000;
         boolean var4 = this.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl;
         if (var2 == null) {
            if (this.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl
               != var3.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl) {
               return false;
            }

            var4 = Intrinsics.areEqual(
               this.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII,
               var3.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII
            );
         }

         if (var2 == null) {
            if (!var4) {
               return false;
            }

            var4 = Intrinsics.areEqual(
               this.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl,
               var3.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl
            );
         }

         if (var2 == null) {
            if (!var4) {
               return false;
            }

            var4 = Intrinsics.areEqual(
               this.lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI,
               var3.lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI
            );
         }

         if (var2 == null) {
            if (!var4) {
               return false;
            }

            var4 = Intrinsics.areEqual(
               this.IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII,
               var3.IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII
            );
         }

         if (var2 == null) {
            if (!var4) {
               return false;
            }

            var4 = true;
         }

         return var4;
      }

      // $VF: Irreducible bytecode was duplicated to produce valid code
      static {
   pxClinit: { // PX-FIX
      char[] var20 = null; // PX-FIX
         String[] var5 = new String[13];
         int var3 = 0;
         String var2 = "\u0096/`\ba\u0087À½¢F\u0082û\u0005Õn1ú_\u000bÉ§Í«\u001eÔÒõ´¾c\bÿ°iq\u0093½\n\u00ad\u0005F C3\u0011\u0003àF®\t}»{tó\u0082oJ\u008f\r³\u001c\u00141ï\u009aaËÃ\u0015ç\u009a·\fq\u0000ØDþMìY\u001a+\t\u0088\u0006f#)=¦\u008f";
         int var4 = "\u0096/`\ba\u0087À½¢F\u0082û\u0005Õn1ú_\u000bÉ§Í«\u001eÔÒõ´¾c\bÿ°iq\u0093½\n\u00ad\u0005F C3\u0011\u0003àF®\t}»{tó\u0082oJ\u008f\r³\u001c\u00141ï\u009aaËÃ\u0015ç\u009a·\fq\u0000ØDþMìY\u001a+\t\u0088\u0006f#)=¦\u008f"
            .length();
         char var1 = 3;
         int var8 = -1;

         label52:
         while (true) {
            byte var10000 = 123;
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
                        case 0 -> 33;
                        case 1 -> 88;
                        case 2 -> 24;
                        case 3 -> 23;
                        case 4 -> 14;
                        case 5 -> 56;
                        default -> 99;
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
                        b = new String[13];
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

                     var2 = "Ïö`\u0090ÝSç=Ó\bïp&$7ZÓ\u001c";
                     var4 = "Ïö`\u0090ÝSç=Ó\bïp&$7ZÓ\u001c".length();
                     var1 = '\t';
                     var8 = -1;
               }

               var10000 = 26;
               var10001 = var2.substring(++var8, var8 + var1);
               var10002 = 0;
            }
         }
   } // PX-FIX end pxClinit
      }

      private static String a(int var0, int var1) {
         int var2 = (var0 ^ 1019) & 65535;
         if (b[var2] == null) {
            char[] var3 = a[var2].toCharArray();

            short var4 = switch (var3[0] & 0xFF) {
               case 0 -> 235;
               case 1 -> 172;
               case 2 -> 23;
               case 3 -> 89;
               case 4 -> 208;
               case 5 -> 114;
               case 6 -> 105;
               case 7 -> 247;
               case 8 -> 28;
               case 9 -> 225;
               case 10 -> 174;
               case 11 -> 204;
               case 12 -> 197;
               case 13 -> 12;
               case 14 -> 18;
               case 15 -> 245;
               case 16 -> 49;
               case 17 -> 21;
               case 18 -> 210;
               case 19 -> 51;
               case 20 -> 59;
               case 21 -> 5;
               case 22 -> 237;
               case 23 -> 72;
               case 24 -> 54;
               case 25 -> 100;
               case 26 -> 3;
               case 27 -> 214;
               case 28 -> 26;
               case 29 -> 183;
               case 30 -> 11;
               case 31 -> 32;
               case 32 -> 48;
               case 33 -> 35;
               case 34 -> 121;
               case 35 -> 198;
               case 36 -> 171;
               case 37 -> 62;
               case 38 -> 251;
               case 39 -> 108;
               case 40 -> 67;
               case 41 -> 45;
               case 42 -> 47;
               case 43 -> 73;
               case 44 -> 103;
               case 45 -> 217;
               case 46 -> 7;
               case 47 -> 170;
               case 48 -> 113;
               case 49 -> 43;
               case 50 -> 147;
               case 51 -> 87;
               case 52 -> 246;
               case 53 -> 102;
               case 54 -> 180;
               case 55 -> 242;
               case 56 -> 8;
               case 57 -> 85;
               case 58 -> 40;
               case 59 -> 118;
               case 60 -> 2;
               case 61 -> 83;
               case 62 -> 69;
               case 63 -> 99;
               case 64 -> 163;
               case 65 -> 4;
               case 66 -> 136;
               case 67 -> 231;
               case 68 -> 38;
               case 69 -> 14;
               case 70 -> 160;
               case 71 -> 15;
               case 72 -> 116;
               case 73 -> 141;
               case 74 -> 66;
               case 75 -> 193;
               case 76 -> 130;
               case 77 -> 30;
               case 78 -> 95;
               case 79 -> 36;
               case 80 -> 82;
               case 81 -> 234;
               case 82 -> 13;
               case 83 -> 178;
               case 84 -> 29;
               case 85 -> 244;
               case 86 -> 137;
               case 87 -> 199;
               case 88 -> 239;
               case 89 -> 79;
               case 90 -> 248;
               case 91 -> 177;
               case 92 -> 156;
               case 93 -> 120;
               case 94 -> 241;
               case 95 -> 97;
               case 96 -> 31;
               case 97 -> 81;
               case 98 -> 10;
               case 99 -> 128;
               case 100 -> 135;
               case 101 -> 60;
               case 102 -> 155;
               case 103 -> 94;
               case 104 -> 111;
               case 105 -> 207;
               case 106 -> 161;
               case 107 -> 252;
               case 108 -> 91;
               case 109 -> 220;
               case 110 -> 192;
               case 111 -> 134;
               case 112 -> 179;
               case 113 -> 243;
               case 114 -> 249;
               case 115 -> 115;
               case 116 -> 151;
               case 117 -> 206;
               case 118 -> 253;
               case 119 -> 132;
               case 120 -> 250;
               case 121 -> 68;
               case 122 -> 157;
               case 123 -> 230;
               case 124 -> 27;
               case 125 -> 166;
               case 126 -> 104;
               case 127 -> 209;
               case 128 -> 74;
               case 129 -> 224;
               case 130 -> 190;
               case 131 -> 53;
               case 132 -> 22;
               case 133 -> 98;
               case 134 -> 9;
               case 135 -> 169;
               case 136 -> 112;
               case 137 -> 187;
               case 138 -> 119;
               case 139 -> 80;
               case 140 -> 168;
               case 141 -> 175;
               case 142 -> 185;
               case 143 -> 34;
               case 144 -> 44;
               case 145 -> 76;
               case 146 -> 125;
               case 147 -> 52;
               case 148 -> 189;
               case 149 -> 158;
               case 150 -> 55;
               case 151 -> 143;
               case 152 -> 144;
               case 153 -> 201;
               case 154 -> 71;
               case 155 -> 70;
               case 156 -> 164;
               case 157 -> 129;
               case 158 -> 219;
               case 159 -> 107;
               case 160 -> 127;
               case 161 -> 110;
               case 162 -> 19;
               case 163 -> 159;
               case 164 -> 202;
               case 165 -> 212;
               case 166 -> 148;
               case 167 -> 1;
               case 168 -> 39;
               case 169 -> 139;
               case 170 -> 0;
               case 171 -> 238;
               case 172 -> 142;
               case 173 -> 146;
               case 174 -> 215;
               case 175 -> 173;
               case 176 -> 216;
               case 177 -> 203;
               case 178 -> 133;
               case 179 -> 78;
               case 180 -> 25;
               case 181 -> 41;
               case 182 -> 46;
               case 183 -> 182;
               case 184 -> 152;
               case 185 -> 92;
               case 186 -> 228;
               case 187 -> 149;
               case 188 -> 162;
               case 189 -> 181;
               case 190 -> 211;
               case 191 -> 255;
               case 192 -> 233;
               case 193 -> 240;
               case 194 -> 101;
               case 195 -> 200;
               case 196 -> 131;
               case 197 -> 86;
               case 198 -> 140;
               case 199 -> 109;
               case 200 -> 167;
               case 201 -> 227;
               case 202 -> 65;
               case 203 -> 84;
               case 204 -> 63;
               case 205 -> 77;
               case 206 -> 154;
               case 207 -> 213;
               case 208 -> 96;
               case 209 -> 153;
               case 210 -> 50;
               case 211 -> 191;
               case 212 -> 223;
               case 213 -> 221;
               case 214 -> 150;
               case 215 -> 145;
               case 216 -> 16;
               case 217 -> 56;
               case 218 -> 254;
               case 219 -> 218;
               case 220 -> 6;
               case 221 -> 57;
               case 222 -> 61;
               case 223 -> 229;
               case 224 -> 122;
               case 225 -> 194;
               case 226 -> 126;
               case 227 -> 222;
               case 228 -> 226;
               case 229 -> 165;
               case 230 -> 42;
               case 231 -> 188;
               case 232 -> 37;
               case 233 -> 117;
               case 234 -> 184;
               case 235 -> 138;
               case 236 -> 236;
               case 237 -> 232;
               case 238 -> 196;
               case 239 -> 195;
               case 240 -> 58;
               case 241 -> 90;
               case 242 -> 123;
               case 243 -> 205;
               case 244 -> 186;
               case 245 -> 88;
               case 246 -> 20;
               case 247 -> 124;
               case 248 -> 33;
               case 249 -> 106;
               case 250 -> 17;
               case 251 -> 93;
               case 252 -> 64;
               case 253 -> 75;
               case 254 -> 24;
               default -> 176;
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

   // >>> SYN6-BACKFILL-BEGIN (from .analysis/me-octo-only.jar; do not edit by hand)
   public static me.octo.client.llllIllllllIllllIlIlllllllIllIIlIlllIIIlllllllIlIIIlIIIlIIIIllIIllllIlIlIIIllIIlIIIlI.llllIllIIlllIllIIlllIllIIIIlIlIIIIIllIIIlIlllIIllIIllllllIlIlllIIIllIlIIlIlIIllIIIIll a(me.octo.client.llllIllllllIllllIlIlllllllIllIIlIlllIIIlllllllIlIIIlIIIlIIIIllIIllllIlIlIIIllIIlIIIlI.llllIllIIlllIllIIlllIllIIIIlIlIIIIIllIIIlIlllIIllIIllllllIlIlllIIIllIlIIlIlIIllIIIIll p0, boolean p1, java.lang.String p2, java.lang.String p3, java.lang.String p4, java.lang.String p5, int p6, java.lang.Object p7) {
      if ((p6 & 1) != 0) {
         p1 = p0.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl;
      }
      if ((p6 & 2) != 0) {
         p2 = p0.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII;
      }
      if ((p6 & 4) != 0) {
         p3 = p0.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl;
      }
      if ((p6 & 8) != 0) {
         p4 = p0.lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI;
      }
      if ((p6 & 16) != 0) {
         p5 = p0.IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII;
      }
      return p0.a(p1, p2, p3, p4, p5);
   }
   // >>> SYN6-BACKFILL-END
   }

   static void $jnicClinit() {
      a = new String[]{
         "%U\u0007\u0095\u0080\u00d1\u00fc\u00efQ\u00d5",
         "\u0012\u00e9\u0000\bZ\u00ea\u008d|\u0014':\u00c8\u00ee \u008b\u008c\u0096\u00f0;\u0098,\u0001k\u00a8\u00e26\u00df!\u00b6\u00b3\u00f7\u00eeD\u009c\u00e6)\u00a8W?\u001b",
         "\u00fe\u001d<\u00bb\u00ce\u00cem\u00dex\u00e3\u00b0\u00b3\u00a1\u00b7\u00a7\u00b7\u00bbO\u0005\u00f9Q\u00f9",
         "\u009b\u00f8\u00ab\u00f0(\u00aa<\u00ca\u0019\u00cf\u00b98e\u00a8f\u0082\u00ed",
         "K\u00ca+l?f!\u00ed\u0081\u0015\u0088\u008e\u00b8\u00e8A\u0095\u00cf\u00d3\u0010\u00edE\u0093\u00c8\b\u00f5\u00ae=\b",
         "\u00e1?~\u00d2\u0095\u00b1t\u0017+J\u00dde\u0012\u0095\u0014:e&ES\u00efD\u009d\u00f2_\u00f1;\u00e4\u001c\u00dd]\u00119\r$\u00e4G\u00bd\u00c92\u00ca\u008e",
         "\u0001\u00b8",
         "V\u00f1D\u00dd\u001e\u00a9Q\u00e4D&\u00fc\u00b6\u00b5'",
         "\u0005\u00df\u00e2\u00ce\u00062\u0006geD\u0014\u00a4+\u00ad3=\u0081\u00c6\u00d9Hz\u00d7\u00e5h\u00da\u0006xC\u00e5/\u0092\u0085(\\\u00aa[",
         "\u00c5\u008b\u0005}\u0000\u00fc  ",
         "\u000f`\u0002\u0001\u0001,\u0080\u00d60x\u008dC\u00dfc\u00d1\u00aa\u00d5\u00bc?\u00daC2\u00e6\u00ab\u0002\u00df\u00d2\u00d8\u001f\u00d6\u00aeA\u00f2T#\u00a31\u00f2\u0005",
         "\u0082t\u0002!\u008a\u00b3p\u00e9\u00ab\u00e8\u00f65\u009c",
         "Q=",
         "lI\u00a3I\u000e\u00c5nh",
         "\u00ef\u0002\u00bfu\u00adEs\u0089\u00cb\u0099\u00c1\u001f\u0091\u00dad\u00d3k\u001b\u0084\u00f9\u00dd\u00a8\u009a\u008d\u00e9\u00f0S\u00a4\u001e\u00e6\u00e9-\u00be\u00ca\u0092\u0012?\u00a9\u00a6zm=\u00bdVq\u00ed\u00c7",
         "h\u0018O6\u00b3-\u00b0\u0084\u00b38\u00ce+p\\X\u0003\u00ec\u0001t\u00b7\u00c9\u00d8Ya\u00c7\u0083(\u00aat\u001e\u000e%\u00e9(\u00ce\u00cd",
         "\u008c\u00cc2\u00a6&\u00b7(#\u00cbL",
         "\u00f7\b\u00bfoM\u0099\u00db\u0019\u008a\u00bd",
         "\u00db\u001896}-i\u0084\u00888\u00a9+\u009c\\\u00c5\u0003_\u0001\u0002\u00ba\r\u00c0\u0080\u0080\u00aaQ;\u0090\u0013`H\u00fd\u008a\u00d7\u0005E\u00bf4\u00df\u0018\b\u00cb",
         "\u0088\u0019T\u00a2\u00abi\u00a9",
         "\u000b\u00a5\u00f6B\u00e3\u00e7+f\u001c%&\u00e1C\u0003\b",
         "\u00cb\u00cd\u00057\u009e",
         "\bg\u00be",
         "a\u00a7\u0086\u0017F\u008fz\u00b0\u0005\u00ac\u00d4\u00e7\u00b0\r",
         "D\u0019\u00ca\u0016\u0003)\u00a6\u0004q(\u0096){\u001c9\u000b\u00c0\u0000\u00f1\u0090\u007f\u00ccE\u000b\u00cej\u00fa\u00ce\u00b5\u009e\u0098\u00b3i\u009a\u0082\u00d0\u008d",
         "f\u00d8\u008b5\u0011\u00dc\u00ce4\t\\\u2028\u008f",
         "@\u0085\f\u001d\u00a99",
         "\u00bc\u00ec\u00d2>e\u00a7\u00e3K",
         "k\u000f",
         "\u009d}\u00a2%\u00dd\u00e0\u0089N\u009asw>\u00daCI\u0083\u00a6Q\u000f\u0080\u00fav\u00db\u00e4\u00c6\u0011L\u00ac^sA\u00cb:\u0092\u00c8s\u00c2\u0088B\u00b4\u00ec;\u0006\u00d9\u00bc\u00b5\u00a9",
         "\rn\u0080",
         "\u00df\u00d9",
         "\u00aa-\u00d2\u00e9\u00bc,\bi",
         "\u00de?\u00c7",
         "E\u0011\u00ea\u0017\u0007\t&\u0000a\u00a8\u00949;\u001e1K\u00c1\b\u00d1\u009bw\u00e4\u00cf\u0004C\u00c1\u0006\u0082\u00b4\"\u00bc\u00b5\u0014\u00cd\u00c3g\u00d2~u\u00cc\u00ebZ\\j\u000e\u00be\t",
         "\u00c0\u0002\u00a7",
         "\u00cb\u00e4\u00f7\u007fh\u00fd\u009e~\u0081`\u00fa\u009b~",
         "\u0086\u00d4\u0092\u00af\b\u001e\u00c7\u00e2]\u00f4\u0013\u00b2\u00cbo/e\u0002\u00cd\u00a9\bT\u00faG",
         "d\u00f0)_\u00fbA\u00ed\u0007\u00be\u00a5\u0014\u0095\u00a37\u0087.",
         "\u00f6a\u009c\u0019\u00c9\u00c8\u00ff8Z\u00af\u00f3\u00d9\u00d7\u0002\u00ac\u00c8rx\u00a7\u0089\u00b5=\u0016\u00f4\u00e2<\u2126\u0083",
         "\u00a7\u0093\u000b\u00fa\u00e8et\u00e7\u001d\u00ae\u0080^\u00b5\u00c8s\u00db",
         "`\u001cP\u0091P\u00f4\u00c1\u00c1\u0001^\u00b5\u00e1",
         "~\u00a2\u0005\u0011\u00cc\u0007\u00f3\u00a5\u00d4\u00fc\u00f0\u001f\u00a5\u00cb\u00ec",
         "xEa\u0012X0!\u00f7",
         "~\u00b7UL\u00e2\u00ad\u00c9\u009f",
         "F\nk~\r\u00acASc7\u00ce\u00cf\u00b0f\u00fa",
         "zi\u001e\u007fv%\u0003\u0087\u00e3S",
         "\u00d7\u00ba\u00b8bM\u00a7o\u00d5H\u0012\u00b1n\u009f\u00f4\u00a5\u0016S\u00a3\u0083\u00ee=J\u0086\u00d1j{#\u00d5\u0010\u00c8(\u00e8\u009c \u0083I\u00c3\u001e\f\u00b0\u00a2\u0095\u00f8\u00e5\u00b9\u00d2\u008d.\u00c3\u00ef\u0089y\f\u008d\u00d7\u008e\u00a7\u0094\u0099\u00ady\u00d1\u00fe{\u0090\u00d6`\u00ca\u00fd\u009f",
         "\u0080\u000fR\u00d4\u0010q\u00c4\u000f=I\u001f\u0005J\u0099\u001f\u00bb\u0004\u0016isL\u0095D",
         "\u00c4\u00c1)}n\u00c2&\u0019\u008b\u009a\u0003C\u0091\u00ae\u0015<",
         "#\u0001&\u0015\u009eI\u0015\b\u0007\u00a9X\u0019\u00a2\u001a\u0002\u00cb\u00a7\u0018\u001d\u0091\u00f5\u00b5\u00f2PO\u0095\u0005\u0011#",
         "\u00c9\u00b8E\u0099\u0090\u00ba",
         "&\u00b8zx\u00e8R\u00d3b",
         "\u0010\u00aaR)\u00c4\u001b_",
         "\u0002&P4\u00a2\u00e5/d \f\u00f2",
         "\u00e4\u00db\u001dZ\u009e\u00f5\u00e4i\u00a5K8D\u00cb\u00b5",
         "\u00c9kF",
         "^\u001ea \u00bai\u00e4|\u00ea \u0097\u0093\u00d3",
         "o\u0000\u00c3`\u0002\u00e0\u00ef\u00cc",
         "\u00f7xo\u001d\u00d7vy\u00e6m",
         "\u00aa\u009d\u0017\u0086\u00b8;\u00d1F\u009f`K \u00c0=N/.\u0084,\n\u00c8\u00d68B\u00bd\t\u00d9\u009bO\u0001\u00c3\u00d1\u00e1\u0007$\u00a9=\u0081\u00a0\u00e5,\u0003J\u00d7\u0088iPb\u00b3>f6\n",
         "i\u00dfo\u00ce\u00b720g\u00a3D\u00cc\u00a40\u00adP=\u00ed\u00c6TO\u00cd\u00c7\u00d9\u0082\u00d7\u00ff*%*\u00e1\u000eQ*k\n\u00d43\u008a\u0097\u0097\u00d5\u001b",
         "\u00c6\u00cf\u0013\u00a6[\u00b2\u00fe|",
         "oq\u00dc",
         "\u00c6\u00a7f\u009bk.\u00a3\u00ed",
         "\u00d1\u00c4\u00ad\u00b9",
         "\u00ff\u0080\u00bd%\u00edO{\u00c8\u00ca\u00b1\u00e1\u001a\u0095z\u00e4\u00c7{\u0099\u0086\u00a4\u0097\u00ba\u0092-\u00be\n\u0007\u0081\u00dd(\u00f2\u00bc\u00ea\u0090\u0088*\u00ae\u008ab\u0090\u00dfS\u00b4\u00d3\u00e4jm\u008b",
         "\u0089Hs<4l@\u00ac\u00ad=\r\u008b\bHW\u0081\rQH\u00aeH\u0085\u00af0\u0013k\u209ei&e\u00ae,n\u00a1\u009f\u0017p\bF \t\u0086d\u00bc\u00a9\u00fd#",
         "L\u00ac\u0098\u001f\u009a\u00a7a\u00a6\u0087n\u00d4\u009d\u00ae7\u00c7\rw\u00805\u00ba\u00bd13\f\u00db\f\u00ef\u000f*\u0007\u00cfE\u00ebC\u00f2I\u0085\u00cf\u00aa\\\u00f1&\u00a5z\u00c8\u00c1'\u00ed\u008a\u0012?\u00f8\u0093mX\\\u0087\u00faS\u00c8K",
         "a,~-",
         "\u0013\u00e9\u00d1\u00cbx\u00f6\u00c8``\u009a\u0089\u0086\u0092\u00ef2",
         "\u00b2\u0017\u00e0\u000f\u00ae\u0006>J\u009a\u0011{\u0017\u0088\u00e1\u00d4\u00fe",
         "0Q\fJ\u00fb\u00a5\u00d0d",
         "\u00a9\u0014$\b\rE\u0093\u00fa\u00d9\u00e5\u001f\u00ec\u00d7\u0019\u00e8\u00c8\u00928\u0089\u00ad*\u00d3\u00c1P\u0085\u0087$~S)\u00e0\u0080\u000e\u00fbN^\u0012-X\u0000\u00af\u00adn\u000b\u00b1\u00ef\b(}\u00ac\u0081\u00f5JR\u00e6\u00c6",
         "\u0000\u0086\u00af\u009bu\u0095\u0086>9\u203b#\u0099%7\t\u00ce\u00bb-",
         ";\u00f1\u009b5\u00e5ii\u00ae\u0005\u0097",
         "\u00daX5\u00b1\u00d2Dpy",
         "\u00d9Y",
         "\u0003>\"\u00f2\u001e\u00b5\u0005\u0097\u0005Z\u0018g\u00aa\u00d5\u00032\u0087'\u0019sd@\u00ecrq\u00e1\u00ad\u00e1",
         "\u009b\u00b4R",
         "\u00ce\r\u00c8+\u0090! v\u00aft\u00d1\u00de\u000e_\u00d3\u0000\u00f5!e\u008e\u00b7\u00b7r\u00dc\u00f3\u0016\u00eaL\u008ao\u00dbHi\u00e2\u00a2}\u008fI\u00eb\u008c\u00d9<\u00a09h\u00a93\u00e0\u001a\u00b5m\u00d6\u00d76U\u0016o\u00afP\u00f9\u00aalu2"
      };
      b = new String[a.length];
      IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl = new llllIllllllIllllIlIlllllllIllIIlIlllIIIlllllllIlIIIlIIIlIIIIllIIllllIlIlIIIllIIlIIIlI();
      lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII = "https://api.polinexclient.net/polinex/mod/stats";
      IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl = 45000L;
      lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI = 30000L;
      IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII = new String[]{"24h", "7d", "30d", "all"};
      IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI = "7d";
      IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll = new ConcurrentHashMap<>();
      lIlIIllIIIIIIIIlIllIllIllIIIlIlllIlIlIllIlIIlllIllIIIllllllIlIlIIlIIIllIIIlIIlIIIIlll = ConcurrentHashMap.newKeySet();
      IlIIlllIllIIlIlllIlIIlIIlIIIlllIIIllIlIllllllIlllIIIIIIlIlIIIIllIIlllIIlIlIIIIlllllII = new ConcurrentHashMap<>();
      llIllIllIllllllIllIlIIIlIllIIlIlIllIllIllIIIllIIlIlIIIllllllllIllIlllllIlIIlIlIlllllI = CollectionsKt.emptyList();
      lIIIIIIlllIlllllIlllIllIIIlIlllIllIlIllIIIlllIlIllIlIllllllIIlIIlIlllIIIlIIIlIIlIlIIl = CollectionsKt.emptyList();
      lllIlIIIIIllIIIIlllIlllIIIlllIllllIIIlIIlIlIIlllIIIIIlIllIlIlIlllIlIIlllIIlIlIIlllIlI = new AtomicBoolean(false);
      lIIlIlIlIllIlIIIlllIllllIllIIlllllIlIlIIlIIlIIlIIlllIlllIIllIIlllIIIIIlIIIIIlIlllllIl = false;
      lIlIIIlIlIllllIlIIllIIllIIIIllllIIlIIlllIlIIIlIIlIIIlllIlIllIIlIllllIIIlIlIllIIllIlll = CollectionsKt.emptyList();
      IIllIlIIIIlIllllllllllIlIIllIIIIllIlIllIlllIIlIIlIIIIIlIlIIlIlIIlIllIllIIIIIllllIlIIl = 0L;
      llIIlIIIlIlIlIIIllIlIlllllllllIllIlIlIIIlIlIllIllIIIllIIlllllIIllIlIIlIllllIlIllIlllI = new AtomicBoolean(false);
   }

    // PX-FIX JNIC placeholder (Phase 2: Ghidra restore)
    private static void $jnicLoader() {
    }

   // >>> SYN6-BACKFILL-BEGIN (from .analysis/me-octo-only.jar; do not edit by hand)
   public static java.util.List a(me.octo.client.llllIllllllIllllIlIlllllllIllIIlIlllIIIlllllllIlIIIlIIIlIIIIllIIllllIlIlIIIllIIlIIIlI p0, java.lang.String p1, int p2, java.lang.Object p3) {
      if ((p2 & 1) != 0) {
         p1 = null;
      }
      return p0.a(p1);
   }
   public static java.util.List b(me.octo.client.llllIllllllIllllIlIlllllllIllIIlIlllIIIlllllllIlIIIlIIIlIIIIllIIllllIlIlIIIllIIlIIIlI p0, java.lang.String p1, int p2, java.lang.Object p3) {
      if ((p2 & 1) != 0) {
         p1 = null;
      }
      return p0.b(p1);
   }
   public static java.util.List c(me.octo.client.llllIllllllIllllIlIlllllllIllIIlIlllIIIlllllllIlIIIlIIIlIIIIllIIllllIlIlIIIllIIlIIIlI p0, java.lang.String p1, int p2, java.lang.Object p3) {
      if ((p2 & 1) != 0) {
         p1 = null;
      }
      return p0.c(p1);
   }
   public static java.util.List d(me.octo.client.llllIllllllIllllIlIlllllllIllIIlIlllIIIlllllllIlIIIlIIIlIIIIllIIllllIlIlIIIllIIlIIIlI p0, java.lang.String p1, int p2, java.lang.Object p3) {
      if ((p2 & 1) != 0) {
         p1 = null;
      }
      return p0.d(p1);
   }
   public static boolean e(me.octo.client.llllIllllllIllllIlIlllllllIllIIlIlllIIIlllllllIlIIIlIIIlIIIIllIIllllIlIlIIIllIIlIIIlI p0, java.lang.String p1, int p2, java.lang.Object p3) {
      if ((p2 & 1) != 0) {
         p1 = null;
      }
      return p0.e(p1);
   }
   // >>> SYN6-BACKFILL-END
}
