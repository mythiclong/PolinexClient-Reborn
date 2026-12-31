package me.octo.client;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import me.octo.client.events.impl.IIlllIllIIllIIllIlIIlIlIlIlllllllIllIllIIIIllllIlIIIIIIlIllIIlllIlIlIIIIllllIlllllIIl;
import me.octo.client.events.impl.IlIIIllIllIIIIIIIIllIIIIIlIlIIIlIllIlllIlIlIlIIIllIlIIIlIIlIlIllIllIIlllIlllIllllIlIl;
import me.octo.client.events.impl.lIllIllIIlIIlllIIIIIlIIlIlIIIIlIIlIllIIIIIIIIIlIIIIlIIlIlllIIIIIlIIIlIIIIIllIllIlIIIl;
import me.octo.client.events.impl.base.EventPriority;
import me.octo.client.events.impl.base.annotations.SubscribeEvent;
import me.octo.client.utils.IllIIlIllIIlIIlIIllIllllIlllIIIIlIllllIlIllllIIIllllIllIIlIllIIlllllllIIIlllIIIlIllII;
import net.minecraft.core.BlockPos;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import java.util.Arrays;
import kotlin.collections.ArraysKt;
import kotlin.comparisons.ComparisonsKt;
import java.nio.file.Files;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import java.util.Locale;
import net.minecraft.client.Minecraft;
import kotlin.io.path.PathsKt;
import kotlin.ranges.RangesKt;
import me.octo.client.utils.lIIIIlIIllIIlIlIIlIllIIllIIIlIllIIllIIIlIlIllIlIlIIlIlIIlIIlIIlIlIlIllllIIIllIIlIIIll;
import me.octo.client.utils.lIlIIIlIlIllllllIllllIIIIllIlllIIllIlllIlIIllIlllllllIllIIIIlIIIIIIIIllllIIIlllIlIlII;
import me.octo.client.utils.llIIIIlIIIllIIllIllIIllIlIIlIlIlllIlllIlIlIlIIlIlIIIIllllllIllIIIIlIllIllIIIlIIlIllll;
import me.octo.client.utils.lllIIlIllIIIIIlIIIIlIllllllIIllIlIlIIlllllIIlIIlIIIIlIIllIIIlIlIIIllllIIIIlIlIIIIlIIl;
import me.octo.client.utils.llllllIIlIIIIIIlllllllIlIlIlIlIIlllllIlIIIllIIlllIllllIIlllIIIIlIIlIlIIlIlIlIlIIIIllI;

public final class llIlIlIllIIIllllIIIlIIlIlIIlIIllIllIlIlIIlIlIlIIlllIlIIlIllIIllIIIIlIIIllIIIllllllIII {
   @NotNull
   public static llIlIlIllIIIllllIIIlIIlIlIIlIIllIllIlIlIIlIlIlIIlllIlIIlIllIIllIIIIlIIIllIIIllllllIII IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl;
   private static boolean lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII;
   @Nullable
   private static llIlIlIllIIIllllIIIlIIlIlIIlIIllIllIlIlIIlIlIlIIlllIlIIlIllIIllIIIIlIIIllIIIllllllIII.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl;
   @NotNull
   private static List<IlIlllIIIllllIIIIIlIIIIIIIlIllIlIIIlllIllllIlIlIIIlIlIIllIIllIlIIIlllIIIllllllIIlIlll> lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI;
   private static int IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII;
   private static String[] a;
   private static String[] b;

   @Nullable
   public final llIIlllIlIIlllIIllIlIlIIIlIIllIlllIllIlIllIIllIlIllIIIlllIlIllllIIIIIlIIlllIlIIlIlIII c() {
      int var1 = k();
      if (var1 != 0 || this.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl == null) {
         return null;
      }
      return this.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl.b();
   }

   @Nullable
   public final String d() {
      int var1 = j();
      if (var1 == 0 || this.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl == null) {
         return null;
      }
      return this.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl.c();
   }

   @NotNull
   public final List<IlIllIIllIIIlllIlIIlIlIIIIIIlIIlIIlllIIIlIllIllllIlIIlIIlllIIIllIllIllIIlIIIlllllIllI> e() {
      int var1 = j();
      if (var1 == 0 || this.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl == null) {
         return CollectionsKt.emptyList();
      }
      List<IlIllIIllIIIlllIlIIlIlIIIIIIlIIlIIlllIIIlIllIllllIlIIlIIlllIIIllIllIllIIlIIIlllllIllI> var2 = this.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl.b().e();
      return var2 != null ? var2 : CollectionsKt.emptyList();
   }

   public final void f() {
      me.octo.client.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII.a(this);
   }

   @NotNull
   public final List<IllIllIlIIIlIllIllIllllllIlIllllllllIllIIlllIIIIIIIlllIIIllIlIllIIIlllIIllIIIlIIlIIlI> g() {
      ArrayList<IllIllIlIIIlIllIllIllllllIlIllllllllIllIIlllIIIIIIIlllIIIllIlIllIIIlllIIllIIIlIIlIIlI> var1 = new ArrayList<>();
      for (IllIllIlIIIlIllIllIllllllIlIllllllllIllIIlllIIIIIIIlllIIIllIlIllIIIlllIIllIIIlIIlIIlI var9 : lIlIllIlIlIllIlllllIlIlIIIlIllIIIllIIlllIIIIIIlIlIIllIIlIlllllIIIlllIlIllIIIlllIllIII.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl) {
         if (IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.a(var9) != null && IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.b(var9) != null) {
            var1.add(var9);
         }
      }
      return var1;
   }

   @Nullable
   public final Object a(@NotNull IllIllIlIIIlIllIllIllllllIlIllllllllIllIIlllIIIIIIIlllIIIllIlIllIIIlllIIllIIIlIIlIIlI macro) {
      int flag = j();
      Intrinsics.checkNotNullParameter(macro, "macro");
      for (IIlIIIIlllIIlIlIIlllllIllllllIIllllIllllIlIlIIllIlIIIIIIIllllIllIIlllIIIIlllIIlllIlll var6 : macro.ax()) {
         if (var6 instanceof IIIlllIllIIIlIlIIIIlIlIlIIIlIllIIllllIIIlIlllIlllIlIlIlIIIIlIIIIIlIlllIIIIIllIlllIIII) {
            return var6;
         }
         if (flag == 0) {
            break;
         }
         if (var6 instanceof IlllllIlIlllllIIlIIlIllIIIlllIIlllIlIlIIIIllllIIIIlIIllllIIlllIllllIIlllIlllIIIIlIIIl) {
            return var6;
         }
      }
      return null;
   }

   private llIlIlIllIIIllllIIIlIIlIlIIlIIllIllIlIlIIlIlIlIIlllIlIIlIllIIllIIIIlIIIllIIIllllllIII() {
   }

   public final boolean a() {
      return lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII;
   }

   @Nullable
   public final IllIllIlIIIlIllIllIllllllIlIllllllllIllIIlllIIIIIIIlllIIIllIlIllIIIlllIIllIIIlIIlIIlI b() {
      int var1 = k();
      if (var1 != 0 || this.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl == null) {
         return null;
      }
      return this.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl.a();
   }

   @Nullable
   public final llIIlllIlIIlllIIllIlIlIIIlIIllIlllIllIlIllIIllIlIllIIIlllIlIllllIIIIIlIIlllIlIIlIlIII b(
      @NotNull IllIllIlIIIlIllIllIllllllIlIllllllllIllIIlllIIIIIIIlllIIIllIlIllIIIlllIIllIIIlIIlIIlI param1
   ) {
      int var2 = k();
      Intrinsics.checkNotNullParameter(param1, "macro");
      if (var2 != 0) {
         return null;
      }
      Object var3 = this.a(param1);
      if (var3 == null) {
         return null;
      }
      for (llIIlllIlIIlllIIllIlIlIIIlIIllIlllIllIlIllIIllIlIllIIIlllIlIllllIIIIIlIIlllIlIIlIlIII var8 : llIIlllIlIIlllIIllIlIlIIIlIIllIlllIllIlIllIIllIlIllIIIlllIlIllllIIIIIlIIlllIlIIlIlIII.IIlllllIlIIlIllIllllIlIIlIIIlllllIIllIlIlIlIIIIlllIIlllIllIllIIIIIllllIIIIllllIIlIlII) {
         if (var8.K() == var3 || var8.J() == var3) {
            return var8;
         }
      }
      return null;
   }

   private final boolean a(llIIlllIlIIlllIIllIlIlIIIlIIllIlllIllIlIllIIllIlIllIIIlllIlIllllIIIIIlIIlllIlIIlIlIII param1) {
      int var2 = k();
      if (var2 != 0) {
         return param1.i().isEmpty();
      }
      return param1.g() == llIIlllIlIIlllIIllIlIlIIIlIIllIlllIllIlIllIIllIlIllIIIlllIlIllllIIIIIlIIlllIlIIlIlIII.IIIIIIIIlIIIIIlIlllIllllIllllIlIlllIIllIIlllIIIlIIIlllIlIlIlIIlllIIlllIIIIIlIIIlIIllI.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII && param1.i().isEmpty() && !param1.h().isEmpty();
   }

   private final List<String> a(llIIlllIlIIlllIIllIlIlIIIlIIllIlllIllIlIllIIllIlIllIIIlllIlIllllIIIIIlIIlllIlIIlIlIII editor, String folder) {
      int flag = k();
      java.nio.file.Path path = lIlIIIlIIIIIlIllIIllllIllIIIlIllllllIIIlIlIlllIIIIlIIIIIlIlIIIIlIIlIIlIllIlIIlIIlIlIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.b(editor.b(), folder);
      if (flag == 0 && !Files.exists(path)) {
         return CollectionsKt.emptyList();
      }
      try {
         Iterable<java.nio.file.Path> entries = flag == 0 ? PathsKt.listDirectoryEntries(path, "*.json") : path;
         List<String> names = new ArrayList<>(CollectionsKt.collectionSizeOrDefault(entries, 10));
         for (java.nio.file.Path entry : entries) {
            if (flag != 0) {
               break;
            }
            names.add(PathsKt.getNameWithoutExtension(entry));
         }
         return names;
      } catch (Exception failure) {
         return CollectionsKt.emptyList();
      }
   }

   public final boolean b(@NotNull llIIlllIlIIlllIIllIlIlIIIlIIllIlllIllIlIllIIllIlIllIIIlllIlIllllIIIIIlIIlllIlIIlIlIII editor, @NotNull String routeName) {
      int flag = j();
      Intrinsics.checkNotNullParameter(editor, "editor");
      Intrinsics.checkNotNullParameter(routeName, "routeName");
      llIIlllIlIIlllIIllIlIlIIIlIIllIlllIllIlIllIIllIlIllIIIlllIlIllllIIIIIlIIlllIlIIlIlIII.IIIIIIIIlIIIIIlIlllIllllIllllIlIlllIIllIIlllIIIlIIIlllIlIlIlIIlllIIlllIIIIIlIIIlIIllI type = editor.g();
      int kind = IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl[type.ordinal()];
      if (flag == 0) {
         return (kind & 1) != 0;
      }
      return switch (kind) {
         case 1 -> editor.u().containsKey(routeName);
         case 2 -> editor.v().containsKey(routeName);
         case 3 -> false;
         default -> throw new NoWhenBranchMatchedException();
      };
   }

   public final boolean a(@NotNull IllIllIlIIIlIllIllIllllllIlIllllllllIllIIlllIIIIIIIlllIIIllIlIllIIIlllIIllIIIlIIlIIlI param1, @NotNull String param2) {
      int var3 = j();
      Intrinsics.checkNotNullParameter(param1, "macro");
      Intrinsics.checkNotNullParameter(param2, "routeName");
      if (var3 == 0) {
         return false;
      }
      Object var4 = this.a(param1);
      if (var4 == null) {
         return false;
      }
      String[] var5;
      if (var4 instanceof IIIlllIllIIIlIlIIIIlIlIlIIIlIllIIllllIIIlIlllIlllIlIlIlIIIIlIIIIIlIlllIIIIIllIlllIIII) {
         var5 = ((IIIlllIllIIIlIlIIIIlIlIlIIIlIllIIllllIIIlIlllIlllIlIlIlIIIIlIIIIIlIlllIIIIIllIlllIIII)var4).A();
      } else if (var4 instanceof IlllllIlIlllllIIlIIlIllIIIlllIIlllIlIlIIIIllllIIIIlIIllllIIlllIllllIIlllIlllIIIIlIIIl) {
         var5 = ((IlllllIlIlllllIIlIIlIllIIIlllIIlllIlIlIIIIllllIIIIlIIllllIIlllIllllIIlllIlllIIIIlIIIl)var4).A();
      } else {
         return false;
      }
      int var6 = ArraysKt.indexOf(var5, param2);
      if (var6 < 0) {
         return false;
      }
      if (var4 instanceof IIIlllIllIIIlIlIIIIlIlIlIIIlIllIIllllIIIlIlllIlllIlIlIlIIIIlIIIIIlIlllIIIIIllIlllIIII) {
         ((IIIlllIllIIIlIlIIIIlIlIlIIIlIllIIllllIIIlIlllIlllIlIlIlIIIIlIIIIIlIlllIIIIIllIlllIIII)var4).c(var6);
      } else if (var4 instanceof IlllllIlIlllllIIlIIlIllIIIlllIIlllIlIlIIIIllllIIIIlIIllllIIlllIllllIIlllIlllIIIIlIIIl) {
         ((IlllllIlIlllllIIlIIlIllIIIlllIIlllIlIlIIIIllllIIIIlIIllllIIlllIllllIIlllIlllIIIIlIIIl)var4).c(var6);
      }
      return true;
   }

   @Nullable
   public final String c(@NotNull IllIllIlIIIlIllIllIllllllIlIllllllllIllIIlllIIIIIIIlllIIIllIlIllIIIlllIIllIIIlIIlIIlI param1) {
      int var2 = j();
      Intrinsics.checkNotNullParameter(param1, "macro");
      if (var2 == 0) {
         return null;
      }
      Object var3 = this.a(param1);
      if (var3 == null) {
         return null;
      }
      if (var3 instanceof IIIlllIllIIIlIlIIIIlIlIlIIIlIllIIllllIIIlIlllIlllIlIlIlIIIIlIIIIIlIlllIIIIIllIlllIIII) {
         return ((IIIlllIllIIIlIlIIIIlIlIlIIIlIllIIllllIIIlIlllIlllIlIlIlIIIIlIIIIIlIlllIIIIIllIlllIIII)var3).T();
      }
      return var3 instanceof IlllllIlIlllllIIlIIlIllIIIlllIIlllIlIlIIIIllllIIIIlIIllllIIlllIllllIIlllIlllIIIIlIIIl ? ((IlllllIlIlllllIIlIIlIllIIIlllIIlllIlIlIIIIllllIIIIlIIllllIIlllIllllIIlllIlllIIIIlIIIl)var3).V() : null;
   }

   @NotNull
   public final List<String> d(@NotNull IllIllIlIIIlIllIllIllllllIlIllllllllIllIIlllIIIIIIIlllIIIllIlIllIIIlllIIllIIIlIIlIIlI param1) {
      int var2 = k();
      Intrinsics.checkNotNullParameter(param1, "macro");
      llIIlllIlIIlllIIllIlIlIIIlIIllIlllIllIlIllIIllIlIllIIIlllIlIllllIIIIIlIIlllIlIIlIlIII var3 = this.b(param1);
      if (var2 == 0 && var3 != null && this.a(var3)) {
         List var6 = var3.h();
         ArrayList<String> var7 = new ArrayList<>();
         for (Object var10 : var6) {
            String var11 = (String)var10;
            List var13 = IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.a(var3, var11);
            ArrayList<String> var16 = new ArrayList<>(CollectionsKt.collectionSizeOrDefault(var13, 10));
            for (Object var19 : var13) {
               String var20 = (String)var19;
               var16.add(var11 + "/" + var20);
            }
            CollectionsKt.addAll(var7, var16);
         }
         return var7;
      }
      Object var4 = var2 != 0 ? (Object)var3 : this.a(param1);
      if (var4 == null) {
         return CollectionsKt.emptyList();
      }
      if (var4 instanceof IIIlllIllIIIlIlIIIIlIlIlIIIlIllIIllllIIIlIlllIlllIlIlIlIIIIlIIIIIlIlllIIIIIllIlllIIII) {
         return ArraysKt.toList(((IIIlllIllIIIlIlIIIIlIlIlIIIlIllIIllllIIIlIlllIlllIlIlIlIIIIlIIIIIlIlllIIIIIllIlllIIII)var4).A());
      }
      return var4 instanceof IlllllIlIlllllIIlIIlIllIIIlllIIlllIlIlIIIIllllIIIIlIIllllIIlllIllllIIlllIlllIIIIlIIIl ? ArraysKt.toList(((IlllllIlIlllllIIlIIlIllIIIlllIIlllIlIlIIIIllllIIIIlIIllllIIlllIllllIIlllIlllIIIIlIIIl)var4).A()) : CollectionsKt.emptyList();
   }

   public final int b(@NotNull IllIllIlIIIlIllIllIllllllIlIllllllllIllIIlllIIIIIIIlllIIIllIlIllIIIlllIIllIIIlIIlIIlI macro, @NotNull String routeName) {
      int flag = k();
      Intrinsics.checkNotNullParameter(macro, "macro");
      Intrinsics.checkNotNullParameter(routeName, "routeName");
      if (flag != 0) {
         return 0;
      }
      llIIlllIlIIlllIIllIlIlIIIlIIllIlllIllIlIllIIllIlIllIIIlllIlIllllIIIIIlIIlllIlIIlIlIII editor = this.b(macro);
      if (editor == null) {
         return 0;
      }
      try {
         if (this.a(editor)) {
            List<String> parts = StringsKt.split(routeName, new char[]{'/'}, false, 2);
            if (parts.size() != 2) {
               return 0;
            }
            IIlllIIIIlIIlIIlIIIIllllIlIIlllIIIllllIIIllIlIIlIIllIIIllIlIlllIlllllIlIlIlIIIlllllll route = new llIlIIllIIlllIlIllIIllIllIIIIlIIlIIlIIIIIllIlIlllllIIIllIIllIIlIlIllIlIllIIlIlIIIIIlI(editor.b()).a(parts.get(0), parts.get(1));
            List<?> points = route == null ? null : route.a();
            return points == null ? 0 : points.size();
         }
         if (editor.g() == llIIlllIlIIlllIIllIlIlIIIlIIllIlllIllIlIllIIllIlIllIIIlllIlIllllIIIIIlIIlllIlIIlIlIII.IIIIIIIIlIIIIIlIlllIllllIllllIlIlllIIllIIlllIIIlIIIlllIlIlIlIIlllIIlllIIIIIlIIIlIIllI.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl) {
            IIlllIIIIlIIlIIlIIIIllllIlIIlllIIIllllIIIllIlIIlIIllIIIllIlIlllIlllllIlIlIlIIIlllllll route = new llIlIIllIIlllIlIllIIllIllIIIIlIIlIIlIIIIIllIlIlllllIIIllIIllIIlIlIllIlIllIIlIlIIIIIlI(editor.b()).a(routeName);
            List<?> points = route == null ? null : route.a();
            return points == null ? 0 : points.size();
         }
         if (editor.g() == llIIlllIlIIlllIIllIlIlIIIlIIllIlllIllIlIllIIllIlIllIIIlllIlIllllIIIIIlIIlllIlIIlIlIII.IIIIIIIIlIIIIIlIlllIllllIllllIlIlllIIllIIlllIIIlIIIlllIlIlIlIIlllIIlllIIIIIlIIIlIIllI.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII) {
            llIlIIllIIlllIlIllIIllIllIIIIlIIlIIlIIIIIllIlIlllllIIIllIIllIIlIlIllIlIllIIlIlIIIIIlI files = new llIlIIllIIlllIlIllIIllIllIIIIlIIlIIlIIIIIllIlIlllllIIIllIIllIIlIlIllIlIllIIlIlIIIIIlI(editor.b());
            int count = 0;
            for (String segment : editor.i()) {
               IIlllIIIIlIIlIIlIIIIllllIlIIlllIIIllllIIIllIlIIlIIllIIIllIlIlllIlllllIlIlIlIIIlllllll route = files.a(routeName, segment);
               List<?> points = route == null ? null : route.a();
               count += points == null ? 0 : points.size();
            }
            return count;
         }
         return 0;
      } catch (Exception failure) {
         return 0;
      }
   }

   public final void c(@NotNull IllIllIlIIIlIllIllIllllllIlIllllllllIllIIlllIIIIIIIlllIIIllIlIllIIIlllIIllIIIlIIlIIlI param1, @NotNull String param2) {
      int var3 = k();
      Intrinsics.checkNotNullParameter(param1, "macro");
      Intrinsics.checkNotNullParameter(param2, "routeName");

      if (var3 != 0) {
         return;
      }

      llIIlllIlIIlllIIllIlIlIIIlIIllIlllIllIlIllIIllIlIllIIIlllIlIllllIIIIIlIIlllIlIIlIlIII var4 = this.b(param1);
      if (var4 == null) {
         return;
      }

      llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll var5 = llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.a(param1, var4, param2);
      if (var5 == null) {
         a(this, "Unsupported route target type for this macro", null, 2, null);
         return;
      }

      IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl = var5;
      lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI.clear();
      lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI.addAll(var5.d());
      lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII = true;
      Minecraft.getInstance().setScreen(null);
      this.a("Editing route: " + var5.c() + " (" + lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI.size() + " waypoints)", me.octo.client.utils.IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl);
   }

   public final void h() { short var10002 = (short)0; // PX-FIX hoist
        
      try {
         if (!lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII) {
            return;
         }
      } catch (NoWhenBranchMatchedException var3) {
         throw (RuntimeException)a(var3);
      }

      String var10000;
      label32: {
         try {
            if (IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl != null) {
               var10000 = IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl.c();
               break label32;
            }
         } catch (NoWhenBranchMatchedException var4) {
            throw (RuntimeException)a(var4);
         }

         var10000 = null;
      }

      String var1 = var10000;

      try {
         lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII = false;
         IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl = null;
         lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI.clear();
         if (var1 != null) {
            short var10001 = 8041;
             var10002 = 29897;
            this.a(
               "Exited route edit mode",
               me.octo.client.utils.IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl
            );
         }
      } catch (NoWhenBranchMatchedException var2) {
         throw (RuntimeException)a(var2);
      }
   }

   public final int i() {
      return lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI.size();
   }

   public final void a(@NotNull BlockPos param1, @NotNull IlIllIIllIIIlllIlIIlIlIIIIIIlIIlIIlllIIIlIllIllllIlIIlIIlllIIIllIllIllIIlIIIlllllIllI param2, int param3) {
      Intrinsics.checkNotNullParameter(param1, "pos");
      int var4 = j();
      Intrinsics.checkNotNullParameter(param2, "type");

      if (var4 == 0) {
         return;
      }

      llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll var5 = IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl;
      if (var5 == null) {
         return;
      }

      int var6;
      if (var4 == 0) {
         var6 = param3;
      } else if (param3 < 0) {
         var6 = lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI.size();
      } else if (param3 <= lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI.size()) {
         var6 = param3;
      } else {
         var6 = lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI.size();
      }

      lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI.add(var6, new IlIlllIIIllllIIIIIlIIIIIIIlIllIlIIIlllIllllIlIlIIIlIlIIllIIllIlIIIlllIIIllllllIIlIlll(param1, param2));
      var5.a(lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI);
      this.a("Added " + param2.a() + " at #" + (var6 + 1), me.octo.client.utils.IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl);
   }

   @Nullable
   public final String e(@NotNull IllIllIlIIIlIllIllIllllllIlIllllllllIllIIlllIIIIIIIlllIIIllIlIllIIIlllIIllIIIlIIlIIlI macro) {
      int flag = j();
      Intrinsics.checkNotNullParameter(macro, "macro");
      if (flag == 0) {
         return null;
      }
      Object setting = this.a(macro);
      if (setting == null) {
         return null;
      }
      llIIlllIlIIlllIIllIlIlIIIlIIllIlllIllIlIllIIllIlIllIIIlllIlIllllIIIIIlIIlllIlIIlIlIII editor = this.b(macro);
      if (editor == null) {
         return null;
      }
      java.util.Set<String> names = CollectionsKt.toSet(this.d(macro));
      String base = "new_route";
      int suffix = 1;
      String name = base;
      while (names.contains(name)) {
         name = base + "_" + ++suffix;
      }
      boolean created;
      if (setting instanceof IIIlllIllIIIlIlIIIIlIlIlIIIlIllIIllllIIIlIlllIlllIlIlIlIIIIlIIIIIlIlllIIIIIllIlllIIII single) {
         created = single.h(name);
      } else if (setting instanceof IlllllIlIlllllIIlIIlIllIIIlllIIlllIlIlIIIIllllIIIIlIIllllIIlllIllllIIlllIlllIIIIlIIIl grouped) {
         created = grouped.a(name, editor.i());
      } else {
         created = false;
      }
      if (!created) {
         this.a("Failed to create new route", me.octo.client.utils.IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll.IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII);
         return null;
      }
      if (setting instanceof IIIlllIllIIIlIlIIIIlIlIlIIIlIllIIllllIIIlIlllIlllIlIlIlIIIIlIIIIIlIlllIIIIIllIlllIIII single) {
         single.F();
      }
      if (setting instanceof IlllllIlIlllllIIlIIlIllIIIlllIIlllIlIlIIIIllllIIIIlIIllllIIlllIllllIIlllIlllIIIIlIIIl grouped) {
         grouped.F();
      }
      return name;
   }

   public final boolean a(@NotNull BlockPos param1) {
      int var2 = k();
      Intrinsics.checkNotNullParameter(param1, "pos");
      if (var2 != 0) {
         return false;
      }
      llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll var3 = IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl;
      if (var3 == null) {
         return false;
      }
      int var4 = -1;
      int var7 = 0;
      for (IlIlllIIIllllIIIIIlIIIIIIIlIllIlIIIlllIllllIlIlIIIlIlIIllIIllIlIIIlllIIIllllllIIlIlll var10 : lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI) {
         if (Intrinsics.areEqual(var10.a(), param1)) {
            var4 = var7;
            break;
         }
         var7++;
      }
      if (var4 < 0) {
         return false;
      }
      IlIlllIIIllllIIIIIlIIIIIIIlIllIlIIIlllIllllIlIlIIIlIlIIllIIllIlIIIlllIIIllllllIIlIlll var5 = (IlIlllIIIllllIIIIIlIIIIIIIlIllIlIIIlllIllllIlIlIIIlIlIIllIIllIlIIIlllIIIllllllIIlIlll)lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI.remove(var4);
      var3.a(lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI);
      this.a("Removed " + var5.b().a() + " #" + (var4 + 1), me.octo.client.utils.IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl);
      return true;
   }

   @SubscribeEvent
   public final void a(@NotNull lIllIllIIlIIlllIIIIIlIIlIlIIIIlIIlIllIIIIIIIIIlIIIIlIIlIlllIIIIIlIIIlIIIIIllIllIlIIIl param1) {
      int var2 = k();
      Intrinsics.checkNotNullParameter(param1, "event");
      if (!lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII || (var2 == 0 && !param1.n()) || lIlIIIlIlIllllllIllllIIIIllIlllIIllIlllIlIIllIlllllllIllIIIIlIIIIIIIIllllIIIlllIlIlII.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII.screen != null) {
         return;
      }
      net.minecraft.world.phys.BlockHitResult var4 = me.octo.client.utils.player.IllIIlIIIIlIIIlIlIlllllIIIIlllllIlIllIllIIllIIlllIllllIIIlIIIllIIlIIIIllIlIlIIIlllIll.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.I();
      BlockPos var3 = var4 == null ? null : var4.getBlockPos();
      if (var3 == null) {
         return;
      }
      int button = var2 == 0 ? param1.k() : 0;
      if (button == 0) {
         param1.a(true);
         Minecraft.getInstance().setScreen(new lllIIIIIIIlIllIlIllIIIlllIllIIlIIIllIlIIIlllIIllllllIIllIlIIIlIIlIIlIIIIllIlIIIllIllI(var3));
         if (var2 == 0) {
            return;
         }
      }
      if ((button == 0 || button == 1) && this.a(var3)) {
         param1.a(true);
      }
   }

   @SubscribeEvent(
      priority = EventPriority.HIGH
   )
   public final void a(@NotNull IlIIIllIllIIIIIIIIllIIIIIlIlIIIlIllIlllIlIlIlIIIllIlIIIlIIlIlIllIllIIlllIlllIllllIlIl param1) {
      int var2 = j();
      kotlin.jvm.internal.Intrinsics.checkNotNullParameter(param1, "event");

      if (var2 != 0 ? !lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII || lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI.isEmpty() : lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII) {
         return;
      }
      llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll state = IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl;
      llIIlllIlIIlllIIllIlIlIIIlIIllIlllIllIlIllIIllIlIllIIIlllIlIllllIIIIIlIIlllIlIIlIlIII var3 = state == null ? null : state.b();
      if (var3 != null) {
         llIIlllIlIIlllIIllIlIlIIIlIIllIlllIllIlIllIIllIlIllIIIlllIlIllllIIIIIlIIlllIlIIlIlIII.a(var3, param1.k(), new ArrayList<>(lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI),
               new llIIIIlIIIllIIllIllIIllIlIIlIlIlllIlllIlIlIlIIlIlIIIIllllllIllIIIIlIllIllIIIlIIlIllll(120, 200, 255), new llIIIIlIIIllIIllIllIIllIlIIlIlIlllIlllIlIlIlIIlIlIIIIllllllIllIIIIlIllIllIIIlIIlIllll(60, 140, 200),
               0.32F, false, 32, null);
      }
   }

   @SubscribeEvent
   public final void a(@NotNull IIlllIllIIllIIllIlIIlIlIlIlllllllIllIllIIIIllllIlIIIIIIlIllIIlllIlIlIIIIllllIlllllIIl param1) {
      int var2 = k();
      if (var2 == 0) {
         Intrinsics.checkNotNullParameter(param1, "event");
         if (!lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII) {
            return;
         }
      }

      GuiGraphicsExtractor var3 = param1.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI;
      if (var3 == null) {
         return;
      }

      String var10000 = System.getProperty("os.name");
      Intrinsics.checkNotNullExpressionValue(var10000, "getProperty(...)");
      String var10001 = var10000.toLowerCase(Locale.ROOT);
      Intrinsics.checkNotNullExpressionValue(var10001, "toLowerCase(...)");
      boolean var4 = var10001.contains("mac");

      float var5;
      if (var2 == 0) {
         var5 = var4 ? (float)lIlIIIlIlIllllllIllllIIIIllIlllIIllIlllIlIIllIlllllllIllIIIIlIIIIIIIIllllIIIlllIlIlII.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII.getWindow().getScreenWidth() : (float)lIlIIIlIlIllllllIllllIIIIllIlllIIllIlllIlIIllIlllllllIllIIIIlIIIIIIIIllllIIIlllIlIlII.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII.getWindow().getWidth();
      } else {
         var5 = var4 ? 1.0F : 0.0F;
      }

      float var6;
      if (var2 == 0) {
         var6 = var4 ? (float)lIlIIIlIlIllllllIllllIIIIllIlllIIllIlllIlIIllIlllllllIllIIIIlIIIIIIIIllllIIIlllIlIlII.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII.getWindow().getScreenHeight() : (float)lIlIIIlIlIllllllIllllIIIIllIlllIIllIlllIlIIllIlllllllIllIIIIlIIIIIIIIllllIIIlllIlIlII.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII.getWindow().getHeight();
      } else {
         var6 = var4 ? 1.0F : 0.0F;
      }

      llllllIIlIIIIIIlllllllIlIlIlIlIIlllllIlIIIllIIlllIllllIIlllIIIIlIIlIlIIlIlIlIlIIIIllI.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.a(var3, 0, 0, var3.guiWidth(), var3.guiHeight(), () -> c(var5, var6));
   }

   private final void a(float param1, float param2) {
      if (k() != 0) {
         return;
      }
      llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll state = IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl;
      if (state == null) {
         return;
      }
      float x = 14.0F;
      float y = 14.0F;
      float padX = 14.0F;
      float padY = 12.0F;
      String macro = state.a().aj();
      String route = state.c();
      Iterable<IlIllIIllIIIlllIlIIlIlIIIIIIlIIlIIlllIIIlIllIllllIlIIlIIlllIIIllIllIllIIlIIIlllllIllI> types = state.b().e();
      List<String> names = new ArrayList<>(CollectionsKt.collectionSizeOrDefault(types, 10));
      for (IlIllIIllIIIlllIlIIlIlIIIIIIlIIlIIlllIIIlIllIllllIlIIlIIlllIIIllIllIllIIlIIIlllllIllI type : types) {
         names.add(type.a());
      }
      boolean canCycle = IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl instanceof llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll.IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll;
      List<drawInfoHud$llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll> controls = CollectionsKt.createListBuilder();
      controls.add(new drawInfoHud$llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll(
         "\n        <svg viewBox=\"0 0 24 24\" fill=\"none\" stroke=\"currentColor\" stroke-width=\"1.7\" stroke-linecap=\"round\" stroke-linejoin=\"round\">\n            <path d=\"M11.5 3.2 C 8.3 3.7 6 6.3 6 9.5 V 11 L 11.5 11 Z\" fill=\"currentColor\" stroke=\"none\"/>\n            <rect x=\"6\" y=\"3\" width=\"12\" height=\"18\" rx=\"6\"/>\n            <line x1=\"6\" y1=\"11\" x2=\"18\" y2=\"11\"/>\n            <line x1=\"12\" y1=\"3\" x2=\"12\" y2=\"11\"/>\n        </svg>\n    ", "Add waypoint"
      ));
      controls.add(new drawInfoHud$llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll(
         "\n        <svg viewBox=\"0 0 24 24\" fill=\"none\" stroke=\"currentColor\" stroke-width=\"1.7\" stroke-linecap=\"round\" stroke-linejoin=\"round\">\n            <path d=\"M12.5 3.2 C 15.7 3.7 18 6.3 18 9.5 V 11 L 12.5 11 Z\" fill=\"currentColor\" stroke=\"none\"/>\n            <rect x=\"6\" y=\"3\" width=\"12\" height=\"18\" rx=\"6\"/>\n            <line x1=\"6\" y1=\"11\" x2=\"18\" y2=\"11\"/>\n            <line x1=\"12\" y1=\"3\" x2=\"12\" y2=\"11\"/>\n        </svg>\n    ", "Remove waypoint"
      ));
      if (canCycle) {
         controls.add(new drawInfoHud$llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll(
            "\n        <svg viewBox=\"0 0 24 24\" fill=\"none\" stroke=\"currentColor\" stroke-width=\"2\" stroke-linecap=\"round\" stroke-linejoin=\"round\">\n            <polyline points=\"5,10 3,12 5,14\"/>\n            <polyline points=\"19,14 21,12 19,10\"/>\n            <line x1=\"12\" y1=\"6\" x2=\"12\" y2=\"18\"/>\n            <line x1=\"8\" y1=\"12\" x2=\"3\" y2=\"12\"/>\n            <line x1=\"16\" y1=\"12\" x2=\"21\" y2=\"12\"/>\n        </svg>\n    ", "Cycle route type"
         ));
      }
      controls.add(new drawInfoHud$llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll(
         "\n    <svg viewBox=\"0 0 24 24\" fill=\"none\" stroke=\"currentColor\" stroke-width=\"1.9\" stroke-linecap=\"round\" stroke-linejoin=\"round\">\n        <path d=\"M12 15L15 12L12 9\"/>\n        <line x1=\"15\" y1=\"12\" x2=\"4\" y2=\"12\"/>\n        <path d=\"M4 7.2 C 4 5.5 4.4 4.7 5.1 4.2 C 5.5 4 6.1 4 7.2 4 H 16.8 C 17.9 4 18.5 4 18.9 4.2 C 19.6 4.7 20 5.5 20 7.2 V 16.8 C 20 18.5 19.6 19.3 18.9 19.8 C 18.5 20 17.9 20 16.8 20 H 7.2 C 6.1 20 5.5 20 5.1 19.8 C 4.4 19.3 4 18.5 4 16.8\"/>\n    </svg>\n", "/routeedit exit"
      ));
      controls = CollectionsKt.build(controls);

      float titleWidth = (float)lIIIIlIIllIIlIlIIlIllIIllIIIlIllIIllIIIlIlIllIlIlIIlIlIIlIIlIIlIlIlIllllIIIllIIlIIIll.a(lIIIIlIIllIIlIlIIlIllIIllIIIlIllIIllIIIlIlIllIlIlIIlIlIIlIIlIIlIlIlIllllIIIllIIlIIIll.IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll, "ROUTE EDIT MODE", false, 2, null);
      float macroWidth = (float)lIIIIlIIllIIlIlIIlIllIIllIIIlIllIIllIIIlIlIllIlIlIIlIlIIlIIlIIlIlIlIllllIIIllIIlIIIll.a(lIIIIlIIllIIlIlIIlIllIIllIIIlIllIIllIIIlIlIllIlIlIIlIlIIlIIlIIlIlIlIllllIIIllIIlIIIll.llIllIllIllllllIllIlIIIlIllIIlIlIllIllIllIIIllIIlIlIIIllllllllIllIlllllIlIIlIlIlllllI, macro, false, 2, null);
      float routeWidth = (float)lIIIIlIIllIIlIlIIlIllIIllIIIlIllIIllIIIlIlIllIlIlIIlIlIIlIIlIIlIlIlIllllIIIllIIlIIIll.a(lIIIIlIIllIIlIlIIlIllIIllIIIlIllIIllIIIlIlIllIlIlIIlIlIIlIIlIIlIlIlIllllIIIllIIlIIIll.IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll, route, false, 2, null);
      lIIIIlIIllIIlIlIIlIllIIllIIIlIllIIllIIIlIlIllIlIlIIlIlIIlIIlIIlIlIlIllllIIIllIIlIIIll font = lIIIIlIIllIIlIlIIlIllIIllIIIlIllIIllIIIlIlIllIlIlIIlIlIIlIIlIIlIlIlIllllIIIllIIlIIIll.IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll;
      float inset = 7.0F;
      float chipHeight = 15.0F;
      float gap = 5.0F;
      List<Float> widths = new ArrayList<>(CollectionsKt.collectionSizeOrDefault(names, 10));
      for (String name : names) {
         widths.add((float)lIIIIlIIllIIlIlIIlIllIIllIIIlIllIIllIIIlIlIllIlIlIIlIlIIlIIlIIlIlIlIllllIIIllIIlIIIll.a(font, name, false, 2, null) + inset * 2.0F);
      }
      float chipWidth = CollectionsKt.sumOfFloat(widths) + gap * RangesKt.coerceAtLeast(names.size() - 1, 0);
      float iconSize = 16.0F;
      float iconGap = 8.0F;
      Iterator<drawInfoHud$llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll> it = controls.iterator();
      if (!it.hasNext()) {
         throw new java.util.NoSuchElementException();
      }
      drawInfoHud$llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll first = it.next();
      float controlsWidth = iconSize + iconGap + (float)lIIIIlIIllIIlIlIIlIllIIllIIIlIllIIllIIIlIlIllIlIlIIlIlIIlIIlIIlIlIlIllllIIIllIIlIIIll.a(lIIIIlIIllIIlIlIIlIllIIllIIIlIllIIllIIIlIlIllIlIlIIlIlIIlIIlIIlIlIlIllllIIIllIIlIIIll.IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll, first.b(), false, 2, null);
      while (it.hasNext()) {
         drawInfoHud$llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll next = it.next();
         float w = iconSize + iconGap + (float)lIIIIlIIllIIlIlIIlIllIIllIIIlIllIIllIIIlIlIllIlIlIIlIlIIlIIlIIlIlIlIllllIIIllIIlIIIll.a(lIIIIlIIllIIlIlIIlIllIIllIIIlIllIIllIIIlIlIllIlIlIIlIlIIlIIlIIlIlIlIllllIIIllIIlIIIll.IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll, next.b(), false, 2, null);
         controlsWidth = Math.max(controlsWidth, w);
      }
      float countWidth = (float)lIIIIlIIllIIlIlIIlIllIIllIIIlIllIIllIIIlIlIllIlIlIIlIlIIlIIlIIlIlIlIllllIIIllIIlIIIll.a(lIIIIlIIllIIlIlIIlIllIIllIIIlIllIIllIIIlIlIllIlIlIIlIlIIlIIlIIlIlIlIllllIIIllIIlIIIll.IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll, lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI.size() + " waypoints", false, 2, null);
      float minWidth = ComparisonsKt.maxOf(titleWidth, new float[]{macroWidth, routeWidth, countWidth, controlsWidth, 178.0F});
      float innerWidth = Math.max(minWidth, Math.min(chipWidth, 260.0F));
      float width = innerWidth + padX * 2.0F;
      float line = 14.0F;
      float macroLine = 17.0F;
      float macroGap = 3.0F;
      float separator = 10.0F;
      float sectionGap = 8.0F;
      float controlLine = 17.0F;
      List<List<Integer>> rows = this.a(names, widths, innerWidth, gap);
      float rowsHeight = rows.size() * chipHeight + RangesKt.coerceAtLeast(rows.size() - 1, 0) * 4.0F;
      float height = padY + line + 2.0F + macroLine + macroGap + line + separator + line + 4.0F
         + rowsHeight + sectionGap + 2.0F + controlLine * controls.size() + padY;
      lllIIlIllIIIIIlIIIIlIllllllIIllIlIlIIlllllIIlIIlIIIIlIIllIIIlIlIIIllllIIIIlIlIIIIlIIl.a(x, y, width, height, IllIIIlIIIIllIIlIlIIIlllIIllllIllllllIlIlIlIIlllIlIlIllllIIlIlIIlIIIlIIIIlIIlIIIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.e().a(0.78F), IllIIIlIIIIllIIlIlIIIlllIIllllIllllllIlIlIlIIlllIlIlIllllIIlIlIIlIIIlIIIIlIIlIIIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.aq());
      lllIIlIllIIIIIlIIIIlIllllllIIllIlIlIIlllllIIlIIlIIIIlIIllIIIlIlIIIllllIIIIlIlIIIIlIIl.a(x, y, width, height, 1.0F, IllIIIlIIIIllIIlIlIIIlllIIllllIllllllIlIlIlIIlllIlIlIllllIIlIlIIlIIIlIIIIlIIlIIIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.y().a(0.55F), IllIIIlIIIIllIIlIlIIIlllIIllllIllllllIlIlIlIIlllIlIlIllllIIlIlIIlIIIlIIIIlIIlIIIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.aq());

      float top = y + padY;
      lIIIIlIIllIIlIlIIlIllIIllIIIlIllIIllIIIlIlIllIlIlIIlIlIIlIIlIIlIlIlIllllIIIllIIlIIIll.b(lIIIIlIIllIIlIlIIlIllIIllIIIlIllIIllIIIlIlIllIlIlIIlIlIIlIIlIIlIlIlIllllIIIllIIlIIIll.IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll, "ROUTE EDIT MODE", x + padX, top, IllIIIlIIIIllIIlIlIIIlllIIllllIllllllIlIlIlIIlllIlIlIllllIIlIlIIlIIIlIIIIlIIlIIIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.ah().a(0.9F), false, 16, null);
      String count = lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI.size() + " waypoints";
      float textWidth = (float)lIIIIlIIllIIlIlIIlIllIIllIIIlIllIIllIIIlIlIllIlIlIIlIlIIlIIlIIlIlIlIllllIIIllIIlIIIll.a(lIIIIlIIllIIlIlIIlIllIIllIIIlIllIIllIIIlIlIllIlIlIIlIlIIlIIlIIlIlIlIllllIIIllIIlIIIll.IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll, count, false, 2, null);
      lIIIIlIIllIIlIlIIlIllIIllIIIlIllIIllIIIlIlIllIlIlIIlIlIIlIIlIIlIlIlIllllIIIllIIlIIIll.b(lIIIIlIIllIIlIlIIlIllIIllIIIlIllIIllIIIlIlIllIlIlIIlIlIIlIIlIIlIlIlIllllIIIllIIlIIIll.IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll, count, x + width - padX - textWidth, top, IllIIIlIIIIllIIlIlIIIlllIIllllIllllllIlIlIlIIlllIlIlIllllIIlIlIIlIIIlIIIIlIIlIIIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.b(), false, 16, null);
      top += line + 2.0F;
      lIIIIlIIllIIlIlIIlIllIIllIIIlIllIIllIIIlIlIllIlIlIIlIlIIlIIlIIlIlIlIllllIIIllIIlIIIll.b(lIIIIlIIllIIlIlIIlIllIIllIIIlIllIIllIIIlIlIllIlIlIIlIlIIlIIlIIlIlIlIllllIIIllIIlIIIll.llIllIllIllllllIllIlIIIlIllIIlIlIllIllIllIIIllIIlIlIIIllllllllIllIlllllIlIIlIlIlllllI, macro, x + padX, top, IllIIIlIIIIllIIlIlIIIlllIIllllIllllllIlIlIlIIlllIlIlIllllIIlIlIIlIIIlIIIIlIIlIIIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.a(), false, 16, null);
      top += macroLine + macroGap;
      lIIIIlIIllIIlIlIIlIllIIllIIIlIllIIllIIIlIlIllIlIlIIlIlIIlIIlIIlIlIlIllllIIIllIIlIIIll.b(lIIIIlIIllIIlIlIIlIllIIllIIIlIllIIllIIIlIlIllIlIlIIlIlIIlIIlIIlIlIlIllllIIIllIIlIIIll.IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll, route, x + padX, top, IllIIIlIIIIllIIlIlIIIlllIIllllIllllllIlIlIlIIlllIlIlIllllIIlIlIIlIIIlIIIIlIIlIIIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.c(), false, 16, null);
      top += line;
      top += separator / 2.0F;
      lllIIlIllIIIIIlIIIIlIllllllIIllIlIlIIlllllIIlIIlIIIIlIIllIIIlIlIIIllllIIIIlIlIIIIlIIl.a(x + padX, top, width - padX * 2.0F, 1.0F, IllIIIlIIIIllIIlIlIIIlllIIllllIllllllIlIlIlIIlllIlIlIllllIIlIlIIlIIIlIIIIlIIlIIIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.y().a(0.35F), 0.5F);
      top += separator / 2.0F;
      lIIIIlIIllIIlIlIIlIllIIllIIIlIllIIllIIIlIlIllIlIlIIlIlIIlIIlIIlIlIlIllllIIIllIIlIIIll.b(lIIIIlIIllIIlIlIIlIllIIllIIIlIllIIllIIIlIlIllIlIlIIlIlIIlIIlIIlIlIlIllllIIIllIIlIIIll.IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll, "Allowed waypoint types", x + padX, top, IllIIIlIIIIllIIlIlIIIlllIIllllIllllllIlIlIlIIlllIlIlIllllIIlIlIIlIIIlIIIIlIIlIIIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.c().a(0.7F), false, 16, null);
      top += line + 4.0F;
      for (List<Integer> row : rows) {
         float left = x + padX;
         for (int index : row) {
            String name = names.get(index);
            float labelWidth = (float)lIIIIlIIllIIlIlIIlIllIIllIIIlIllIIllIIIlIlIllIlIlIIlIlIIlIIlIIlIlIlIllllIIIllIIlIIIll.a(font, name, false, 2, null);
            float w = labelWidth + inset * 2.0F;
            lllIIlIllIIIIIlIIIIlIllllllIIllIlIlIIlllllIIlIIlIIIIlIIllIIIlIlIIIllllIIIIlIlIIIIlIIl.a(left, top, w, chipHeight, IllIIIlIIIIllIIlIlIIIlllIIllllIllllllIlIlIlIIlllIlIlIllllIIlIlIIlIIIlIIIIlIIlIIIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.ah().a(0.16F), chipHeight / 2.0F);
            lllIIlIllIIIIIlIIIIlIllllllIIllIlIlIIlllllIIlIIlIIIIlIIllIIIlIlIIIllllIIIIlIlIIIIlIIl.a(left, top, w, chipHeight, 0.8F, IllIIIlIIIIllIIlIlIIIlllIIllllIllllllIlIlIlIIlllIlIlIllllIIlIlIIlIIIlIIIIlIIlIIIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.ah().a(0.45F), chipHeight / 2.0F);
            lIIIIlIIllIIlIlIIlIllIIllIIIlIllIIllIIIlIlIllIlIlIIlIlIIlIIlIIlIlIlIllllIIIllIIlIIIll.b(font, name, left + inset, top + 2.5F, IllIIIlIIIIllIIlIlIIIlllIIllllIllllllIlIlIlIIlllIlIlIllllIIlIlIIlIIIlIIIIlIIlIIIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.a().a(0.95F), false, 16, null);
            left += w + gap;
         }
         top += chipHeight + 4.0F;
      }
      top += sectionGap - 4.0F;
      top += 2.0F;
      for (drawInfoHud$llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll control : controls) {
         float left = x + padX;
         float iconY = top - 1.0F;
         lllIIlIllIIIIIlIIIIlIllllllIIllIlIlIIlllllIIlIIlIIIIlIIllIIIlIlIIIllllIIIIlIlIIIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.b(control.a(), left, iconY, iconSize, IllIIIlIIIIllIIlIlIIIlllIIllllIllllllIlIlIlIIlllIlIlIllllIIlIlIIlIIIlIIIIlIIlIIIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.b().a(0.85F), 1.0F);
         lIIIIlIIllIIlIlIIlIllIIllIIIlIllIIllIIIlIlIllIlIlIIlIlIIlIIlIIlIlIlIllllIIIllIIlIIIll.b(lIIIIlIIllIIlIlIIlIllIIllIIIlIllIIllIIIlIlIllIlIlIIlIlIIlIIlIIlIlIlIllllIIIllIIlIIIll.IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll, control.b(), left + iconSize + iconGap, top, IllIIIlIIIIllIIlIlIIIlllIIllllIllllllIlIlIlIIlllIlIlIllllIIlIlIIlIIIlIIIIlIIlIIIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.b().a(0.85F), false, 16, null);
         top += controlLine;
      }
   }

   private final List<List<Integer>> a(List<String> param1, List<Float> param2, float param3, float param4) {
      int var5 = k();
      List<List<Integer>> var6 = new ArrayList<>();
      List<Integer> var7 = new ArrayList<>();
      float var8 = 0.0F;
      int var9 = 0;
      int var10 = param1.size();
      while (var9 < var10) {
         float var11 = ((Number)param2.get(var9)).floatValue();
         if (var5 != 0) {
            break;
         }
         float var12 = var7.isEmpty() ? var11 : var8 + param4 + var11;
         if (var12 > param3 && !var7.isEmpty()) {
            var6.add(var7);
            var7 = new ArrayList<>();
            var8 = 0.0F;
         }
         var7.add(var9);
         if (var8 != 0.0F) {
            var8 = var8 + param4 + var11;
         } else {
            var8 = var11;
         }
         var9++;
      }
      if (var5 == 0 ? !var7.isEmpty() : var7.isEmpty()) {
         var6.add(var7);
      }
      return var6;
   }

   private final void b(float param1, float param2) {
      int flag = j();
      llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll state = IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl;
      llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll.IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll folder = flag == 0 || state instanceof llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll.IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll ? (llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll.IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll)state : null;
      String type = folder == null ? null : folder.g();
      String title = "EDIT MODE";
      boolean hasType = type != null;
      float titleWidth = (float)lIIIIlIIllIIlIlIIlIllIIllIIIlIllIIllIIIlIlIllIlIlIIlIlIIlIIlIIlIlIlIllllIIIllIIlIIIll.a(lIIIIlIIllIIlIlIIlIllIIllIIIlIllIIllIIIlIlIllIlIlIIlIlIIlIIlIIlIlIlIllllIIIllIIlIIIll.lIlIIllIIIIIIIIlIllIllIllIIIlIlllIlIlIllIlIIlllIllIIIllllllIlIlIIlIIIllIIIlIIlIIIIlll, title, false, 2, null);
      float typeWidth = 0.0F;
      if (hasType) {
         Intrinsics.checkNotNull(type);
         typeWidth = (float)lIIIIlIIllIIlIlIIlIllIIllIIIlIllIIllIIIlIlIllIlIlIIlIlIIlIIlIIlIlIlIllllIIIllIIlIIIll.a(lIIIIlIIllIIlIlIIlIllIIllIIIlIllIIllIIIlIlIllIlIlIIlIlIIlIIlIIlIlIlIllllIIIllIIlIIIll.IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll, type, false, 2, null);
      }
      float width = Math.max(titleWidth, typeWidth) + 14.0F * 2.0F;
      float height = 7.0F * 2.0F + 11.0F;
      if (flag != 0 && hasType) {
         height += 3.0F + 9.0F;
      }
      float centerX = param1 / 2.0F;
      float centerY = param2 / 2.0F - 36.0F;
      float x = centerX - width / 2.0F;
      float y = centerY - height / 2.0F;
      lllIIlIllIIIIIlIIIIlIllllllIIllIlIlIIlllllIIlIIlIIIIlIIllIIIlIlIIIllllIIIIlIlIIIIlIIl.a(x, y, width, height, IllIIIlIIIIllIIlIlIIIlllIIllllIllllllIlIlIlIIlllIlIlIllllIIlIlIIlIIIlIIIIlIIlIIIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.e().a(0.7F), 6.0F);
      lllIIlIllIIIIIlIIIIlIllllllIIllIlIlIIlllllIIlIIlIIIIlIIllIIIlIlIIIllllIIIIlIlIIIIlIIl.a(x, y, width, height, 1.0F, IllIIIlIIIIllIIlIlIIIlllIIllllIllllllIlIlIlIIlllIlIlIllllIIlIlIIlIIIlIIIIlIIlIIIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.ah().a(0.6F), 6.0F);
      if (hasType && type != null) {
         lIIIIlIIllIIlIlIIlIllIIllIIIlIllIIllIIIlIlIllIlIlIIlIlIIlIIlIIlIlIlIllllIIIllIIlIIIll.lIlIIllIIIIIIIIlIllIllIllIIIlIlllIlIlIllIlIIlllIllIIIllllllIlIlIIlIIIllIIIlIIlIIIIlll.a(title, (int)centerX, (int)(y + 7.0F), IllIIIlIIIIllIIlIlIIIlllIIllllIllllllIlIlIlIIlllIlIlIllllIIlIlIIlIIIlIIIIlIIlIIIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.a().a(0.92F));
         lIIIIlIIllIIlIlIIlIllIIllIIIlIllIIllIIIlIlIllIlIlIIlIlIIlIIlIIlIlIlIllllIIIllIIlIIIll.IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll.a(type, (int)centerX, (int)(y + 7.0F + 11.0F + 3.0F), IllIIIlIIIIllIIlIlIIIlllIIllllIllllllIlIlIlIIlllIlIlIllllIIlIlIIlIIIlIIIIlIIlIIIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.ah().a(0.9F));
      } else {
         lIIIIlIIllIIlIlIIlIllIIllIIIlIllIIllIIIlIlIllIlIlIIlIlIIlIIlIIlIlIlIllllIIIllIIlIIIll.IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll.b(title, (int)centerX, (int)centerY, IllIIIlIIIIllIIlIlIIIlllIIllllIllllllIlIlIlIIlllIlIlIllllIIlIlIIlIIIlIIIIlIIlIIIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.a().a(0.92F));
      }
   }

   private final void a(String var1, me.octo.client.utils.IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll var2) { short var10003 = (short)0; // PX-FIX hoist
         short var10002 = (short)0; // PX-FIX hoist
        
       var10002 = 8061;
       var10003 = 19803;
      IllIIlIllIIlIIlIIllIllllIlllIIIIlIllllIlIllllIIIllllIllIIlIllIIlllllllIIIlllIIIlIllII.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl
         .b(3500L, "Route Edit", var1, var2);
   }

   public final void a(int param1) {
      int var2 = j();
      llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll.IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll var3;
      if (var2 == 0) {
         var3 = (llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll.IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll)IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl;
      } else if (IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl instanceof llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll.IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll) {
         var3 = (llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll.IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll)IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl;
      } else {
         var3 = null;
      }

      if (var3 == null) {
         this.a("This macro has only one route file", me.octo.client.utils.IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII);
         return;
      }

      List<String> var4 = var3.b().i();
      int size = var4.size();
      if (var2 != 0 && size < 2) {
         this.a("This macro has only one route file", me.octo.client.utils.IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII);
         return;
      }

      int var5 = var2 == 0 ? size % 2 : ((var3.f() + param1) % var4.size() + var4.size()) % var4.size();
      var3.a(var5);
      lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI.clear();
      lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI.addAll(var3.d());
      this.a("Switched to " + var3.g() + "  (" + lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI.size() + " waypoints)", me.octo.client.utils.IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl);
   }

   public final boolean b(int param1) {
      int var2 = j();
      if (var2 == 0) {
         return lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII;
      } else if (!lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII) {
         return false;
      } else if (lIlIIIlIlIllllllIllllIIIIllIlllIIllIlllIlIIllIlllllllIllIIIIlIIIIIIIIllllIIIlllIlIlII.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII.screen != null) {
         return false;
      } else {
         switch (param1) {
            case 262:
               this.a(1);
               return true;
            case 263:
               this.a(-1);
               return true;
            default:
               return false;
         }
      }
   }

   private static final Unit c(float var0, float var1) {
      IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.a(var0, var1);
      IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.b(var0, var1);
      return Unit.INSTANCE;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { byte var10002 = (byte)0; // PX-FIX hoist
        
      char[] var20 = null; // PX-FIX
   pxClinit: {
      String[] var5 = new String[46];
      int var3 = 0;
      String var2 = "\u0015âjë\u001e\u0082\u001bkåi\u00ad\u0083\u0005\u009bRH/\u001d\t~ \u001e¸\tÎ;\t \u000flZXãÅï¢§\u009fôéy;=¾\u000f·\u0010Ë\u0011ûñR©\u00851\u008eÍà«%\u0005Î2\u0011q\u008f\u0003À!\u008c\u000bÕTg0¥R\u0011\u009c}Û&\u0005\u000e°õ\u009aw\u0005Ô\u0018¡f \u0010\u009eF\u0003¨~¹ÆFþ¦;z· FH\u000f\u009câ\u008f\u009a¨ª\u0084ì\u0006NÓK©\u001bæ\tçÂÀ\u009a,\u00ad\\/\u0007Ƭ\u008cþb\u0081<Y1\u0015M\"¤ý\u0083\u0095·\u0090³{\u0089ôñ\u001b\u0004Q\u009cXú½u\u008c¶Ûô\u0084,ç,L\u0003>ù|È\u0007\u0000SaWñE\u0006×¡e \rSg«ä¼\u0011°_\u0094àhtulûw°SI¹zð\u0010\u0006\u009fó5\u0084¼6þ\u0089û3X\u000b\u0083Ò\u008fÏ\u0013j\u0098\u008aô{¶êm..â\u001eà»þ\"%\u008b\u0019.ë\u0096È\u009cHo3l\u00ad62WUrx}ã¬=¤×ýL\u0081â¬\u0002å)\n\u0007z¢\u001f\u0005T\u0013©ÇzõíêN¬\u0006\u0007ý_å]\u009cÕ2Dù\u0007\u0087¸ToÌ®ýmF\t4gÅ\u0087\u0000á¤aÊõ!;E\fÄÍÕ\u0095Ã*\u0002êW/¶W¡C\u0084î'IEnn\fÅH5.ÛGp\u0012f:.\u0012?\u008dZþÍ\u0099\u008a\u0091.éW\b\u0098â\u0017À¼hþ»á\u001c ÝdÎh==\u0082Ò¦.3SM\"ì)\u0084>îÝT¬\u0003ÈRäb¯B´q*U&\u009c²\u0018ciý\u001c\u0012Æ\"é÷R=\u0096\"þé´lý\u0011áRUü\u0094ô\u000eÀ\u00ad=Õ\u0012ôYuJ\u0089Î§ò¼\u001böeY=\u0013\n\u000f+\u009a\u009d?w!\u0081OBM\u0019\u0090\u0010\u001fC¶\u0082,æv\u0082¾9a\u0019G¿¶\u0087¿Z\u0085ö§¥\u0003hÇ}¢\u009cZÒr÷aú\u0081¬\u0000\u008d¬\u009d°}ç\u008f¤\u0017±\u009bÅ\u007fgÕk¸ZOÈöph0f\u009a\u0092?4\u009d\u0000¦\u001e\u000fnç{Â\u0016o¼pCìâÒ\u008fª,ïÌ©<ãØgÏÅ\u001e9ô\u0016ZÕWã¿\u008f¬Q±û\u009aµä¨æÚØeø\u008a\t\u008c\tæ\u000f\rMkpwÞ©\u000bsY³\u0091?fB\u001a\u0017\u000bk\u001a\u001dBÜ3Î\u008e\u0082wt¬5·¡\u0019³d4q³\u0097-#\u0081µ\u009c|\nr\u00ad\u0093\u000f;µÂ`\u0007D\u0003¸È\u0082ǚi\u000fÞ¿«\u0082\u0090§\u0007ôG§Xuº7½\u0003\u0096§&È¯\u0085¿\u0090\u001a°/ë}j\u001d\bÍø\"\u008eÓB\u0096\u0013ý]Hd*\u0006Ì\u0011\u000f©Æèìý\u001a0N\u001bP\u009d\u0018\u0095yz\u001a®y\u0080>Á¾\u009f\u0093\u001e\u0007¾$\u0007ð]M\fÃ\u0081u==á°çöEDt\u009aL5\u000e7Ò~\u0088üãå´\u0089w\u000b»p½wb»èciïÌ&\u0005 [Â»Aû0ËßG\u0090tLþàur\u001bÜ\u001c5ï\r\r\u0019n¯\u008eÝrÚ\u00833\u001d°Øÿdg#û\u0016#(\u009e³ (tl8³lö\u009fx\u0011\u009c\u009bMþ¹\u009eñ21\u009a¡\u001c+Û|\u0015Õnþ¯ø\u0011\u008b\t{d\r\u008aEÀ\u0093µs\u009aÃ8)l¹ÓG\u0013^@ðJN\u0018~°ì³Ò~ê'å=\u0018\b]jÂxhÆ^%µOÏU\u009c·\u0002f'Ü\u0015×0 ¹^\u0081ïUÃ;«\u000eCñÆm¡ÝÜ\u0003BÄ\u0090Æ\u009c±Q\u001e|\u0093\u001ezªç|ªÿÄ¡ñ\u0005\u0018ö\u0091Oá\u0080\r6÷XoU\u008a\u0098 K\u0088)xq\u0095ß\u0019iü\u0092\u0011ôLò\u001b¢Ü\u0098=}É=\u0080\u0018_µ|Ë.ëzlù®D\u0019ÕKîÑ,÷\u0000\u009d\\\u0015ø\u0085I\u0005¸°f\u009dð\u0017©¥xÿv¹¥µòû9\u0006¼»[*\f\u0011ÛÓ8ö\t\u00ad^>9c²\"vWx¦j¯Ü¶òyn\u0081\u009eO³ÐÇ*1\u0016Ý¢\u0082å`q_R\u0082\u001eÄ2\u008bÚ4%mÝ\u0014É#NÛÅÍ\u0001Ê\u0081\t\u008fëGÄ\u00959 \u009ay¹Õ\u0081InY¸\u0092å\u0081^ì>\u0006íM\u0085oï\b\"b,cÉ|$x\u001d_[\u00adõ\u009d\u001aä^N\u007fgCg\u0018d\u0018m<\u0089ÃµÍ\u0081®\u0082\u0099Ʃðwí°Í\u007f\u000fÑ\u008aº\\î\u009c÷TÜÏò\u0006Å\u0000=:\u0095[À\u0002®jîU\u0097\u0088\r£ÖÝj=ú>ä0\u0014\u001f1\u0082\u001b\u008dÌ\u0089æPC\u009eÉ\u0094ÿS÷£sS\u0013èiçE\u0084JÅ³wË±ªe\u0092óJãzºµM\u0010ÀM<« \u0018\u009c°l\u0083oã\u0017»\u0005]\u0088.ª¶Öñ\u0001\u0082X²^¬\u0004(ßÍ¨\f[Ð\u0097 sÏÕ~+ÜýI\u008cÅ\u0092ùcO\u0005_\u009e\u0080ON\u0099 \u00856\u008b\u0084!Á\u0093\u008bQÔe\u0097\r¦1%é6\u0000yZ\u0099bVØ[\t\fñp¶\u0092J,çü¥ôåÎã\u007f\u000bÑ£·\u0019ÙJ}fùv®\u0018\u00ad\u0086Â¹ñm\u0007\u0006z&ã¥5½b\\$Yüä¬\u001c´\u0019å®¶Î.<\u0018ÓpÔs:;üî_GFî~ã¤àÊl0;8\f\u0087\u008dZ\u0083Dee-£}]Í\u008eÏ=\n\u0097YQ\\¸#Í×\u0093ã\u001c&O\u0090Üs\u0087x`Ï\u008e&âCy\u0013ë9\\æ}9\u0098\u007f\u0090ð{¨Q~¶\u0091¦[bU;zï´±§½\u008ee¾tþìúç¬\u0093JHÎ\u0004¨\u000e\u0005ãf\u0090Ãbÿ\u0000à;\u0005\núá]\u0088\u001fÈÝr'\u0010\u0094k$Sïö¿âHa\u0012ÀkWS²s84ËÃ\u0018~\u0084\\»f3®A1¹\u001d\u009a\u00ad8ÎÞµ\u001fy\u008cc¤\u001ewÇr¦>½q\u0089Y¢¹\u009c §¿B\u0004\u0016ð\u0010@\u0012o\u0081\u0011hÜÐø?\u0000A\u0015\u0099]\u009e\u0006îªH\u0082ñÔ\nqAÛ\u0084±'\b\u009eê×\f=\u00822Â\u00adpç\tª®ã\u0091\u0002¿H\u0003¯\u008c`\u0005ckXáÂ,°\u008e\u0002]Ym\u0088\u009b\u0088²ÕËM\u0080Ú\u0089}±f\u001eöÓè\u001d®Yå\u0013µS\u0081{\u009c ibÑÂ\u0004\\¨\u009a\u0010\\\u0006\u0094\u0005\u000fbÝR\b'Ù\tÇãr\u0012\u009d\u0003X\\0\u000f»\u009b\u009a\u008f\u0091{\u0018ë)\u0005Bí2ãL\"t\u009c¡ß$æsE>P\u0081\u0094\u00186TÛXÏ¥U?Úo@\f7¥¢0á1+\u0094)\u0010ñV\u0010}Ä%Á\u0014\nB3\tì\u0090b¿\n\u0010\u008bßË²-ós!&\u0007â\u001ehêóþä\u000fµÅc\u0010¢\u0091Nh\u0002\rZFMÚp\tô´ÒZÅýCs¹ƔXbø\u0012o+[[\u0000ë\rÄ¶²\u0011tgç\u0013g¢in\u001fÑ\u0091S\u0084@«\u0010? \u0018¶t\u007f>ip´µa>5tÇ³%Ù\u009cDò\u0017ÊC\u001e®\u0002Ý\u00896\u0016»@|òç&\u001e\u00919ý\u009aà\u0080O×¶âKo¬\u001bû\u0019·\u0016\u0017ø·\u000e<¸RBçR¹Uó\u0018\u0003'>a)|j«OR\u0084Â#§ñ\u0016\u00ad1|ð9\u0013Ë8J!=ÁR\u0083\u0094\u0093\u0096î\u008c\u00adø\u0003!\u000b¸?g\u0092\n¼<ôPÕè)¤óG3p;l\u009aÝd«Z\u0081Î\u000f¾\u001d\u0016àî¦E&\u0005\u0003\u008cÍúè4\u0081Ø@r¾p¼\u0092É>\u0000¡( \u0010qùb\u000eÏåv\n\u008aü$\u009a@\u0094iÉÝ¼\u0001íàÁób\u0089keÚo\u001a\u0099©É\u0083Ê.)¬\u0093«\u0019é}MÆ\u0003ªÝBÀ¿ÄPèP.\u0004\u0084¹=\u0018£®\u0082åí\u0010\u0091'ü\u0015¿ú\u0011z[¼gHß\u008eÑæb_S\u0082ÜnðQ@Zaý\u0012È\u0092\u0091©~\u0004DúZ0\u009d/\u001eÀ¹ëX¢2Ó(\u000b\u008bqSê\u009c\u0012ãÌM»o\u0091â\u0006\u009cZ>Mq\u0097Enö½·\u0001ÈK\u0099{\u0095\u008d!\bú\u008cOÐ/øê Ú[D3\u0091\bhÍIÛ\u000e\u009fSË¤\u0014ÿù&S\u0000¦oûØ\rø¥\u0083ê\u00004¶¸¡\u0084¦XÃ?ÃQ\u008bt\u0001";
      int var4 = "\u0015âjë\u001e\u0082\u001bkåi\u00ad\u0083\u0005\u009bRH/\u001d\t~ \u001e¸\tÎ;\t \u000flZXãÅï¢§\u009fôéy;=¾\u000f·\u0010Ë\u0011ûñR©\u00851\u008eÍà«%\u0005Î2\u0011q\u008f\u0003À!\u008c\u000bÕTg0¥R\u0011\u009c}Û&\u0005\u000e°õ\u009aw\u0005Ô\u0018¡f \u0010\u009eF\u0003¨~¹ÆFþ¦;z· FH\u000f\u009câ\u008f\u009a¨ª\u0084ì\u0006NÓK©\u001bæ\tçÂÀ\u009a,\u00ad\\/\u0007Ƭ\u008cþb\u0081<Y1\u0015M\"¤ý\u0083\u0095·\u0090³{\u0089ôñ\u001b\u0004Q\u009cXú½u\u008c¶Ûô\u0084,ç,L\u0003>ù|È\u0007\u0000SaWñE\u0006×¡e \rSg«ä¼\u0011°_\u0094àhtulûw°SI¹zð\u0010\u0006\u009fó5\u0084¼6þ\u0089û3X\u000b\u0083Ò\u008fÏ\u0013j\u0098\u008aô{¶êm..â\u001eà»þ\"%\u008b\u0019.ë\u0096È\u009cHo3l\u00ad62WUrx}ã¬=¤×ýL\u0081â¬\u0002å)\n\u0007z¢\u001f\u0005T\u0013©ÇzõíêN¬\u0006\u0007ý_å]\u009cÕ2Dù\u0007\u0087¸ToÌ®ýmF\t4gÅ\u0087\u0000á¤aÊõ!;E\fÄÍÕ\u0095Ã*\u0002êW/¶W¡C\u0084î'IEnn\fÅH5.ÛGp\u0012f:.\u0012?\u008dZþÍ\u0099\u008a\u0091.éW\b\u0098â\u0017À¼hþ»á\u001c ÝdÎh==\u0082Ò¦.3SM\"ì)\u0084>îÝT¬\u0003ÈRäb¯B´q*U&\u009c²\u0018ciý\u001c\u0012Æ\"é÷R=\u0096\"þé´lý\u0011áRUü\u0094ô\u000eÀ\u00ad=Õ\u0012ôYuJ\u0089Î§ò¼\u001böeY=\u0013\n\u000f+\u009a\u009d?w!\u0081OBM\u0019\u0090\u0010\u001fC¶\u0082,æv\u0082¾9a\u0019G¿¶\u0087¿Z\u0085ö§¥\u0003hÇ}¢\u009cZÒr÷aú\u0081¬\u0000\u008d¬\u009d°}ç\u008f¤\u0017±\u009bÅ\u007fgÕk¸ZOÈöph0f\u009a\u0092?4\u009d\u0000¦\u001e\u000fnç{Â\u0016o¼pCìâÒ\u008fª,ïÌ©<ãØgÏÅ\u001e9ô\u0016ZÕWã¿\u008f¬Q±û\u009aµä¨æÚØeø\u008a\t\u008c\tæ\u000f\rMkpwÞ©\u000bsY³\u0091?fB\u001a\u0017\u000bk\u001a\u001dBÜ3Î\u008e\u0082wt¬5·¡\u0019³d4q³\u0097-#\u0081µ\u009c|\nr\u00ad\u0093\u000f;µÂ`\u0007D\u0003¸È\u0082ǚi\u000fÞ¿«\u0082\u0090§\u0007ôG§Xuº7½\u0003\u0096§&È¯\u0085¿\u0090\u001a°/ë}j\u001d\bÍø\"\u008eÓB\u0096\u0013ý]Hd*\u0006Ì\u0011\u000f©Æèìý\u001a0N\u001bP\u009d\u0018\u0095yz\u001a®y\u0080>Á¾\u009f\u0093\u001e\u0007¾$\u0007ð]M\fÃ\u0081u==á°çöEDt\u009aL5\u000e7Ò~\u0088üãå´\u0089w\u000b»p½wb»èciïÌ&\u0005 [Â»Aû0ËßG\u0090tLþàur\u001bÜ\u001c5ï\r\r\u0019n¯\u008eÝrÚ\u00833\u001d°Øÿdg#û\u0016#(\u009e³ (tl8³lö\u009fx\u0011\u009c\u009bMþ¹\u009eñ21\u009a¡\u001c+Û|\u0015Õnþ¯ø\u0011\u008b\t{d\r\u008aEÀ\u0093µs\u009aÃ8)l¹ÓG\u0013^@ðJN\u0018~°ì³Ò~ê'å=\u0018\b]jÂxhÆ^%µOÏU\u009c·\u0002f'Ü\u0015×0 ¹^\u0081ïUÃ;«\u000eCñÆm¡ÝÜ\u0003BÄ\u0090Æ\u009c±Q\u001e|\u0093\u001ezªç|ªÿÄ¡ñ\u0005\u0018ö\u0091Oá\u0080\r6÷XoU\u008a\u0098 K\u0088)xq\u0095ß\u0019iü\u0092\u0011ôLò\u001b¢Ü\u0098=}É=\u0080\u0018_µ|Ë.ëzlù®D\u0019ÕKîÑ,÷\u0000\u009d\\\u0015ø\u0085I\u0005¸°f\u009dð\u0017©¥xÿv¹¥µòû9\u0006¼»[*\f\u0011ÛÓ8ö\t\u00ad^>9c²\"vWx¦j¯Ü¶òyn\u0081\u009eO³ÐÇ*1\u0016Ý¢\u0082å`q_R\u0082\u001eÄ2\u008bÚ4%mÝ\u0014É#NÛÅÍ\u0001Ê\u0081\t\u008fëGÄ\u00959 \u009ay¹Õ\u0081InY¸\u0092å\u0081^ì>\u0006íM\u0085oï\b\"b,cÉ|$x\u001d_[\u00adõ\u009d\u001aä^N\u007fgCg\u0018d\u0018m<\u0089ÃµÍ\u0081®\u0082\u0099Ʃðwí°Í\u007f\u000fÑ\u008aº\\î\u009c÷TÜÏò\u0006Å\u0000=:\u0095[À\u0002®jîU\u0097\u0088\r£ÖÝj=ú>ä0\u0014\u001f1\u0082\u001b\u008dÌ\u0089æPC\u009eÉ\u0094ÿS÷£sS\u0013èiçE\u0084JÅ³wË±ªe\u0092óJãzºµM\u0010ÀM<« \u0018\u009c°l\u0083oã\u0017»\u0005]\u0088.ª¶Öñ\u0001\u0082X²^¬\u0004(ßÍ¨\f[Ð\u0097 sÏÕ~+ÜýI\u008cÅ\u0092ùcO\u0005_\u009e\u0080ON\u0099 \u00856\u008b\u0084!Á\u0093\u008bQÔe\u0097\r¦1%é6\u0000yZ\u0099bVØ[\t\fñp¶\u0092J,çü¥ôåÎã\u007f\u000bÑ£·\u0019ÙJ}fùv®\u0018\u00ad\u0086Â¹ñm\u0007\u0006z&ã¥5½b\\$Yüä¬\u001c´\u0019å®¶Î.<\u0018ÓpÔs:;üî_GFî~ã¤àÊl0;8\f\u0087\u008dZ\u0083Dee-£}]Í\u008eÏ=\n\u0097YQ\\¸#Í×\u0093ã\u001c&O\u0090Üs\u0087x`Ï\u008e&âCy\u0013ë9\\æ}9\u0098\u007f\u0090ð{¨Q~¶\u0091¦[bU;zï´±§½\u008ee¾tþìúç¬\u0093JHÎ\u0004¨\u000e\u0005ãf\u0090Ãbÿ\u0000à;\u0005\núá]\u0088\u001fÈÝr'\u0010\u0094k$Sïö¿âHa\u0012ÀkWS²s84ËÃ\u0018~\u0084\\»f3®A1¹\u001d\u009a\u00ad8ÎÞµ\u001fy\u008cc¤\u001ewÇr¦>½q\u0089Y¢¹\u009c §¿B\u0004\u0016ð\u0010@\u0012o\u0081\u0011hÜÐø?\u0000A\u0015\u0099]\u009e\u0006îªH\u0082ñÔ\nqAÛ\u0084±'\b\u009eê×\f=\u00822Â\u00adpç\tª®ã\u0091\u0002¿H\u0003¯\u008c`\u0005ckXáÂ,°\u008e\u0002]Ym\u0088\u009b\u0088²ÕËM\u0080Ú\u0089}±f\u001eöÓè\u001d®Yå\u0013µS\u0081{\u009c ibÑÂ\u0004\\¨\u009a\u0010\\\u0006\u0094\u0005\u000fbÝR\b'Ù\tÇãr\u0012\u009d\u0003X\\0\u000f»\u009b\u009a\u008f\u0091{\u0018ë)\u0005Bí2ãL\"t\u009c¡ß$æsE>P\u0081\u0094\u00186TÛXÏ¥U?Úo@\f7¥¢0á1+\u0094)\u0010ñV\u0010}Ä%Á\u0014\nB3\tì\u0090b¿\n\u0010\u008bßË²-ós!&\u0007â\u001ehêóþä\u000fµÅc\u0010¢\u0091Nh\u0002\rZFMÚp\tô´ÒZÅýCs¹ƔXbø\u0012o+[[\u0000ë\rÄ¶²\u0011tgç\u0013g¢in\u001fÑ\u0091S\u0084@«\u0010? \u0018¶t\u007f>ip´µa>5tÇ³%Ù\u009cDò\u0017ÊC\u001e®\u0002Ý\u00896\u0016»@|òç&\u001e\u00919ý\u009aà\u0080O×¶âKo¬\u001bû\u0019·\u0016\u0017ø·\u000e<¸RBçR¹Uó\u0018\u0003'>a)|j«OR\u0084Â#§ñ\u0016\u00ad1|ð9\u0013Ë8J!=ÁR\u0083\u0094\u0093\u0096î\u008c\u00adø\u0003!\u000b¸?g\u0092\n¼<ôPÕè)¤óG3p;l\u009aÝd«Z\u0081Î\u000f¾\u001d\u0016àî¦E&\u0005\u0003\u008cÍúè4\u0081Ø@r¾p¼\u0092É>\u0000¡( \u0010qùb\u000eÏåv\n\u008aü$\u009a@\u0094iÉÝ¼\u0001íàÁób\u0089keÚo\u001a\u0099©É\u0083Ê.)¬\u0093«\u0019é}MÆ\u0003ªÝBÀ¿ÄPèP.\u0004\u0084¹=\u0018£®\u0082åí\u0010\u0091'ü\u0015¿ú\u0011z[¼gHß\u008eÑæb_S\u0082ÜnðQ@Zaý\u0012È\u0092\u0091©~\u0004DúZ0\u009d/\u001eÀ¹ëX¢2Ó(\u000b\u008bqSê\u009c\u0012ãÌM»o\u0091â\u0006\u009cZ>Mq\u0097Enö½·\u0001ÈK\u0099{\u0095\u008d!\bú\u008cOÐ/øê Ú[D3\u0091\bhÍIÛ\u000e\u009fSË¤\u0014ÿù&S\u0000¦oûØ\rø¥\u0083ê\u00004¶¸¡\u0084¦XÃ?ÃQ\u008bt\u0001"
         .length();
      c(25);
      char var1 = '\f';
      int var8 = -1;

      label52:
      while (true) {
         byte var10000 = 110;
         String var10001 = var2.substring(++var8, var8 + var1);
          var10002 = -1;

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
                     case 0 -> 48;
                     case 1 -> 47;
                     case 2 -> 61;
                     case 3 -> 28;
                     case 4 -> 112;
                     case 5 -> 77;
                     default -> 31;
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
                     b = new String[46];
                     IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl = new llIlIlIllIIIllllIIIlIIlIlIIlIIllIllIlIlIIlIlIlIIlllIlIIlIllIIllIIIIlIIIllIIIllllllIII();
                     lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI = new ArrayList<>();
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

                  var2 = "\u008béÒå\u0002éß";
                  var4 = "\u008béÒå\u0002éß".length();
                  var1 = 4;
                  var8 = -1;
            }

            var10000 = 16;
            var10001 = var2.substring(++var8, var8 + var1);
            var10002 = 0;
         }
      }
   }
}

   public static void c(int var0) {
      IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII = var0;
   }

   public static int j() {
      return IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII;
   }

   public static int k() {
      int var0 = j();

      try {
         return var0 == 0 ? 63 : 0;
      } catch (NoWhenBranchMatchedException var1) {
         throw (RuntimeException)a(var1);
      }
   }

   private static Exception a(Exception var0) {
      return var0;
   }

   private static String a(int var0, int var1) { char var10002 = '\0'; // PX-FIX hoist
        
      int var2 = (var0 ^ 8038) & 65535;
      if (b[var2] == null) {
         char[] var3 = a[var2].toCharArray();

         short var4 = switch (var3[0] & 0xFF) {
            case 0 -> 130;
            case 1 -> 19;
            case 2 -> 53;
            case 3 -> 126;
            case 4 -> 136;
            case 5 -> 137;
            case 6 -> 152;
            case 7 -> 116;
            case 8 -> 191;
            case 9 -> 168;
            case 10 -> 217;
            case 11 -> 147;
            case 12 -> 47;
            case 13 -> 64;
            case 14 -> 251;
            case 15 -> 97;
            case 16 -> 7;
            case 17 -> 18;
            case 18 -> 135;
            case 19 -> 129;
            case 20 -> 89;
            case 21 -> 160;
            case 22 -> 9;
            case 23 -> 234;
            case 24 -> 41;
            case 25 -> 20;
            case 26 -> 69;
            case 27 -> 99;
            case 28 -> 193;
            case 29 -> 16;
            case 30 -> 124;
            case 31 -> 179;
            case 32 -> 185;
            case 33 -> 204;
            case 34 -> 83;
            case 35 -> 141;
            case 36 -> 104;
            case 37 -> 170;
            case 38 -> 153;
            case 39 -> 139;
            case 40 -> 49;
            case 41 -> 122;
            case 42 -> 184;
            case 43 -> 171;
            case 44 -> 215;
            case 45 -> 15;
            case 46 -> 190;
            case 47 -> 222;
            case 48 -> 46;
            case 49 -> 42;
            case 50 -> 57;
            case 51 -> 188;
            case 52 -> 107;
            case 53 -> 181;
            case 54 -> 13;
            case 55 -> 95;
            case 56 -> 0;
            case 57 -> 210;
            case 58 -> 142;
            case 59 -> 240;
            case 60 -> 75;
            case 61 -> 11;
            case 62 -> 65;
            case 63 -> 73;
            case 64 -> 187;
            case 65 -> 252;
            case 66 -> 117;
            case 67 -> 26;
            case 68 -> 175;
            case 69 -> 158;
            case 70 -> 155;
            case 71 -> 250;
            case 72 -> 52;
            case 73 -> 173;
            case 74 -> 169;
            case 75 -> 156;
            case 76 -> 226;
            case 77 -> 10;
            case 78 -> 148;
            case 79 -> 203;
            case 80 -> 63;
            case 81 -> 55;
            case 82 -> 146;
            case 83 -> 40;
            case 84 -> 131;
            case 85 -> 149;
            case 86 -> 103;
            case 87 -> 244;
            case 88 -> 145;
            case 89 -> 82;
            case 90 -> 221;
            case 91 -> 112;
            case 92 -> 249;
            case 93 -> 144;
            case 94 -> 86;
            case 95 -> 36;
            case 96 -> 34;
            case 97 -> 164;
            case 98 -> 127;
            case 99 -> 219;
            case 100 -> 81;
            case 101 -> 255;
            case 102 -> 87;
            case 103 -> 183;
            case 104 -> 80;
            case 105 -> 85;
            case 106 -> 74;
            case 107 -> 96;
            case 108 -> 79;
            case 109 -> 84;
            case 110 -> 163;
            case 111 -> 159;
            case 112 -> 212;
            case 113 -> 214;
            case 114 -> 161;
            case 115 -> 115;
            case 116 -> 213;
            case 117 -> 194;
            case 118 -> 59;
            case 119 -> 100;
            case 120 -> 151;
            case 121 -> 246;
            case 122 -> 76;
            case 123 -> 177;
            case 124 -> 118;
            case 125 -> 172;
            case 126 -> 31;
            case 127 -> 67;
            case 128 -> 195;
            case 129 -> 6;
            case 130 -> 2;
            case 131 -> 232;
            case 132 -> 8;
            case 133 -> 14;
            case 134 -> 242;
            case 135 -> 25;
            case 136 -> 48;
            case 137 -> 66;
            case 138 -> 143;
            case 139 -> 140;
            case 140 -> 44;
            case 141 -> 198;
            case 142 -> 247;
            case 143 -> 235;
            case 144 -> 162;
            case 145 -> 54;
            case 146 -> 199;
            case 147 -> 24;
            case 148 -> 111;
            case 149 -> 254;
            case 150 -> 167;
            case 151 -> 109;
            case 152 -> 30;
            case 153 -> 120;
            case 154 -> 166;
            case 155 -> 211;
            case 156 -> 43;
            case 157 -> 88;
            case 158 -> 134;
            case 159 -> 93;
            case 160 -> 12;
            case 161 -> 98;
            case 162 -> 106;
            case 163 -> 154;
            case 164 -> 108;
            case 165 -> 125;
            case 166 -> 50;
            case 167 -> 236;
            case 168 -> 225;
            case 169 -> 56;
            case 170 -> 230;
            case 171 -> 206;
            case 172 -> 62;
            case 173 -> 128;
            case 174 -> 223;
            case 175 -> 192;
            case 176 -> 102;
            case 177 -> 119;
            case 178 -> 241;
            case 179 -> 4;
            case 180 -> 243;
            case 181 -> 101;
            case 182 -> 237;
            case 183 -> 197;
            case 184 -> 196;
            case 185 -> 218;
            case 186 -> 71;
            case 187 -> 3;
            case 188 -> 1;
            case 189 -> 207;
            case 190 -> 60;
            case 191 -> 123;
            case 192 -> 229;
            case 193 -> 174;
            case 194 -> 248;
            case 195 -> 22;
            case 196 -> 245;
            case 197 -> 114;
            case 198 -> 45;
            case 199 -> 253;
            case 200 -> 94;
            case 201 -> 35;
            case 202 -> 58;
            case 203 -> 224;
            case 204 -> 202;
            case 205 -> 51;
            case 206 -> 29;
            case 207 -> 17;
            case 208 -> 231;
            case 209 -> 209;
            case 210 -> 110;
            case 211 -> 176;
            case 212 -> 182;
            case 213 -> 70;
            case 214 -> 189;
            case 215 -> 38;
            case 216 -> 113;
            case 217 -> 105;
            case 218 -> 138;
            case 219 -> 33;
            case 220 -> 133;
            case 221 -> 23;
            case 222 -> 68;
            case 223 -> 220;
            case 224 -> 200;
            case 225 -> 21;
            case 226 -> 132;
            case 227 -> 201;
            case 228 -> 37;
            case 229 -> 233;
            case 230 -> 165;
            case 231 -> 90;
            case 232 -> 39;
            case 233 -> 72;
            case 234 -> 216;
            case 235 -> 27;
            case 236 -> 92;
            case 237 -> 238;
            case 238 -> 78;
            case 239 -> 91;
            case 240 -> 180;
            case 241 -> 205;
            case 242 -> 32;
            case 243 -> 228;
            case 244 -> 227;
            case 245 -> 61;
            case 246 -> 121;
            case 247 -> 208;
            case 248 -> 5;
            case 249 -> 28;
            case 250 -> 157;
            case 251 -> 150;
            case 252 -> 186;
            case 253 -> 77;
            case 254 -> 239;
            default -> 178;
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
             var10002 = var3[var7];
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

   private abstract static sealed class llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll
      permits llIlIlIllIIIllllIIIlIIlIlIIlIIllIllIlIlIIlIlIlIIlllIlIIlIllIIllIIIIlIIIllIIIllllllIII.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI,
      llIlIlIllIIIllllIIIlIIlIlIIlIIllIllIlIlIIlIlIlIIlllIlIIlIllIIllIIIIlIIIllIIIllllllIII.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll.IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll,
      llIlIlIllIIIllllIIIlIIlIlIIlIIllIllIlIlIIlIlIlIIlllIlIIlIllIIllIIIIlIIIllIIIllllllIII.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll.IIlllIlIIIlllllllIIlllllIIIlIIllIIlllIlllllIIlIllllIIlllIIllllIIlIlIllllIllIlllllIlll {
      @NotNull
      public static llIlIlIllIIIllllIIIlIIlIlIIlIIllIllIlIlIIlIlIlIIlllIlIIlIllIIllIIIIlIIIllIIIllllllIII.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll.llllIllIIlllIllIIlllIllIIIIlIlIIIIIllIIIlIlllIIllIIllllllIlIlllIIIllIlIIlIlIIllIIIIll IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl = new llIlIlIllIIIllllIIIlIIlIlIIlIIllIllIlIlIIlIlIlIIlllIlIIlIllIIllIIIIlIIIllIIIllllllIII.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll.llllIllIIlllIllIIlllIllIIIIlIlIIIIIllIIIlIlllIIllIIllllllIlIlllIIIllIlIIlIlIIllIIIIll(
         (DefaultConstructorMarker)null
      );
      @NotNull
      private final IllIllIlIIIlIllIllIllllllIlIllllllllIllIIlllIIIIIIIlllIIIllIlIllIIIlllIIllIIIlIIlIIlI lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII;
      @NotNull
      private final llIIlllIlIIlllIIllIlIlIIIlIIllIlllIllIlIllIIllIlIllIIIlllIlIllllIIIIIlIIlllIlIIlIlIII IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl;

      // PX-FIX jar member (row4): Kotlin synthetic ctor <init>(LIllIllIlIIIlIllIllIllllllIlIllllllllIllIIlllIIIIIIIlllIIIllIlIllIIIlllIIllIIIlIIlIIlI;LllIIlllIlIIlllIIllIlIlIIIlIIllIlllIllIlIllIIllIlIllIIIlllIlIllllIIIIIlIIlllIlIIlIlIII;Lkotlin/jvm/internal/DefaultConstructorMarker;)V
      public llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll(
         IllIllIlIIIlIllIllIllllllIlIllllllllIllIIlllIIIIIIIlllIIIllIlIllIIIlllIIllIIIlIIlIIlI var1,
         llIIlllIlIIlllIIllIlIlIIIlIIllIlllIllIlIllIIllIlIllIIIlllIlIllllIIIIIlIIlllIlIIlIlIII var2,
         kotlin.jvm.internal.DefaultConstructorMarker var3
      ) {
         this(var1, var2);
      }

      private llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll(
         IllIllIlIIIlIllIllIllllllIlIllllllllIllIIlllIIIIIIIlllIIIllIlIllIIIlllIIllIIIlIIlIIlI var1,
         llIIlllIlIIlllIIllIlIlIIIlIIllIlllIllIlIllIIllIlIllIIIlllIlIllllIIIIIlIIlllIlIIlIlIII var2
      ) {
         this.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII = var1;
         this.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl = var2;
      }

      @NotNull
      public final IllIllIlIIIlIllIllIllllllIlIllllllllIllIIlllIIIIIIIlllIIIllIlIllIIIlllIIllIIIlIIlIIlI a() {
         return this.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII;
      }

      @NotNull
      public final llIIlllIlIIlllIIllIlIlIIIlIIllIlllIllIlIllIIllIlIllIIIlllIlIllllIIIIIlIIlllIlIIlIlIII b() {
         return this.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl;
      }

      @NotNull
      public abstract String c();

      @NotNull
      public abstract List<IlIlllIIIllllIIIIIlIIIIIIIlIllIlIIIlllIllllIlIlIIIlIlIIllIIllIlIIIlllIIIllllllIIlIlll> d();

      public abstract void a(@NotNull List<IlIlllIIIllllIIIIIlIIIIIIIlIllIlIIIlllIllllIlIlIIIlIlIIllIIllIlIIIlllIIIllllllIIlIlll> var1);

      public static final class IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll
         extends llIlIlIllIIIllllIIIlIIlIlIIlIIllIllIlIlIIlIlIlIIlllIlIIlIllIIllIIIIlIIIllIIIllllllIII.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll {
         @NotNull
         private final String lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI;
         private int IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII;
         @NotNull
         private final llIlIIllIIlllIlIllIIllIllIIIIlIIlIIlIIIIIllIlIlllllIIIllIIllIIlIlIllIlIllIIlIlIIIIIlI IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI;
         private static String[] a;
         private static String[] b;

         public IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll(
            @NotNull IllIllIlIIIlIllIllIllllllIlIllllllllIllIIlllIIIIIIIlllIIIllIlIllIIIlllIIllIIIlIIlIIlI var1,
            @NotNull llIIlllIlIIlllIIllIlIlIIIlIIllIlllIllIlIllIIllIlIllIIIlllIlIllllIIIIIlIIlllIlIIlIlIII var2,
            @NotNull String var3
         ) { short var10002 = (short)0; // PX-FIX hoist
        
            short var10001 = -30203;
             var10002 = -19337;
            Intrinsics.checkNotNullParameter(var1, "macro");
            var10001 = -30204;
            var10002 = -15344;
            Intrinsics.checkNotNullParameter(var2, "editor");
            var10001 = -30207;
            var10002 = 26111;
            Intrinsics.checkNotNullParameter(var3, "folderName");
            super(var1, var2, null);
            this.lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI = var3;
            this.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI = new llIlIIllIIlllIlIllIIllIllIIIIlIIlIIlIIIIIllIlIlllllIIIllIIllIIlIlIllIlIllIIlIlIIIIIlI(
               var2.b()
            );
         }

         @NotNull
         public final String e() {
            return this.lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI;
         }

         public final int f() {
            return this.IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII;
         }

         public final void a(int var1) {
            this.IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII = var1;
         }

         @NotNull
         public final String g() {
            List var2;
            int var3;
            int var6;
            label26: {
               var6 = llIlIlIllIIIllllIIIlIIlIlIIlIIllIllIlIlIIlIlIlIIlllIlIIlIllIIllIIIIlIIIllIIIllllllIII.k();
               var2 = this.b().i();
               int var1 = var6;
               var3 = this.IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII;
               var6 = 0;
               int var10001 = var3;
               if (var1 == 0) {
                  if (0 > var3) {
                     var6 = 0;
                     break label26;
                  }

                  var6 = var3;
                  if (var1 != 0) {
                     break label26;
                  }

                  var10001 = var2.size();
               }

               var6 = var6 < var10001 ? 1 : 0;
            }

            Object var7;
            if (var6 != 0) {
               var7 = var2.get(var3);
            } else {
               short var8 = -30201;
               boolean var5 = false;
               short var9 = 11053;
               var7 = "route";
            }

            return (String)var7;
         }

         @NotNull
         @Override
         public String c() { short var10003 = (short)0; // PX-FIX hoist
         short var10002 = (short)0; // PX-FIX hoist
        
            String var10000 = this.lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI;
            String var10001 = this.g();
             var10002 = -30202;
             var10003 = 14186;
            return var10000 + " / " + var10001;
         }

         @NotNull
         @Override
         public List<IlIlllIIIllllIIIIIlIIIIIIIlIllIlIIIlllIllllIlIlIIIlIlIIllIIllIlIIIlllIIIllllllIIlIlll> d() { IlIllIIllIIIlllIlIIlIlIIIIIIlIIlIIlllIIIlIllIllllIlIIlIIlllIIIllIllIllIIlIIIlllllIllI var10003 = null; // PX-FIX hoist
         BlockPos var10002 = null; // PX-FIX hoist
        
      Collection var13 = null; // PX-FIX
            int var1 = llIlIlIllIIIllllIIIlIIlIlIIlIIllIllIlIlIIlIlIlIIlllIlIIlIllIIllIIIIlIIIllIIIllllllIII.k();
            if (var1 == 0) {
               IIlllIIIIlIIlIIlIIIIllllIlIIlllIIIllllIIIllIlIIlIIllIIIllIlIlllIlllllIlIlIlIIIlllllll var10000 = this.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI
                  .a(this.lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI, this.g());
               if (var10000 != null) {
                  IIlllIIIIlIIlIIlIIIIllllIlIIlllIIIllllIIIllIlIIlIIllIIIllIlIlllIlllllIlIlIlIIIlllllll var2 = var10000;
                  Iterable var3 = var2.a();
                  boolean var4 = false;
                  Collection var6 = new ArrayList(CollectionsKt.collectionSizeOrDefault(var3, 10));
                  boolean var7 = false;
                  Iterator var8 = var3.iterator();

                  while (true) {
                     if (var8.hasNext()) {
                        Object var9 = var8.next();
                        var13 = var6;
                        IlIllllIlIlllIIlllllllllIllIIIIIIIIIIlIllIIIlIIIIIIIIIlIlIllIIlIlIIlIIIllllIIIlIlIIIl var10 = (IlIllllIlIlllIIlllllllllIllIIIIIIIIIIlIllIIIlIIIIIIIIIlIlIllIIlIlIIlIIIllllIIIlIlIIIl)var9;
                        if (var1 != 0) {
                           break;
                        }

                        boolean var11 = false;
                        if (var1 == 0) {
                            BlockPos pos = var10.e();
                            IlIllIIllIIIlllIlIIlIlIIIIIIlIIlIIlllIIIlIllIllllIlIIlIIlllIIIllIllIllIIlIIIlllllIllI type =
                               IlIllIIllIIIlllIlIIlIlIIIIIIlIIlIIlllIIIlIllIllllIlIIlIIlllIIIllIllIllIIlIIIlllllIllI.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl
                                  .a(var10.d());
                            if (type == null) {
                               type = IlIllIIllIIIlllIlIIlIlIIIIIIlIIlIIlllIIIlIllIllllIlIIlIIlllIIIllIllIllIIlIIIlllllIllI.IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII;
                            }
                            var6.add(new IlIlllIIIllllIIIIIlIIIIIIIlIllIlIIIlllIllllIlIlIIIlIlIIllIIllIlIIIlllIIIllllllIIlIlll(pos, type));
                        }

                        if (var1 == 0) {
                           continue;
                        }
                     }

                     var13 = var6;
                     break;
                  }

                  return (List<IlIlllIIIllllIIIIIlIIIIIIIlIllIlIIIlllIllllIlIlIIIlIlIIllIIllIlIIIlllIIIllllllIIlIlll>)var13;
               }
            }

            return CollectionsKt.emptyList();
         }

         @Override
         public void a(@NotNull List<IlIlllIIIllllIIIIIlIIIIIIIlIllIlIIIlllIllllIlIlIIIlIlIIllIIllIlIIIlllIIIllllllIIlIlll> var1) { short var10002 = (short)0; // PX-FIX hoist
        
      Collection var20 = null; // PX-FIX
            short var10001 = -30208;
             var10002 = 16751;
            Intrinsics.checkNotNullParameter(var1, "waypoints");
            Iterable var4 = var1;
            boolean var5 = false;
            int var10000 = llIlIlIllIIIllllIIIlIIlIlIIlIIllIllIlIlIIlIlIlIIlllIlIIlIllIIllIIIIlIIIllIIIllllllIII.k();
            Collection var7 = new ArrayList(CollectionsKt.collectionSizeOrDefault(var4, 10));
            int var2 = var10000;
            boolean var8 = false;
            Iterator var9 = var4.iterator();

            while (true) {
               if (var9.hasNext()) {
                  Object var10 = var9.next();
                  var20 = var7;
                  IlIlllIIIllllIIIIIlIIIIIIIlIllIlIIIlllIllllIlIlIIIlIlIIllIIllIlIIIlllIIIllllllIIlIlll var11 = (IlIlllIIIllllIIIIIlIIIIIIIlIllIlIIIlllIllllIlIlIIIlIlIIllIIllIlIIIlllIIIllllllIIlIlll)var10;
                  if (var2 != 0) {
                     break;
                  }

                  boolean var12 = false;
                  var7.add(
                     IlIllllIlIlllIIlllllllllIllIIIIIIIIIIlIllIIIlIIIIIIIIIlIlIllIIlIlIIlIIIllllIIIlIlIIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl
                        .a(var11.a(), var11.b().a())
                  );
                  if (var2 == 0) {
                     continue;
                  }
               }

               var20 = var7;
               break;
            }

            List var21 = (List)var20;
            Object var14 = null;
            byte var15 = 14;
            Object var16 = null;
            Object var17 = null;
            Object var18 = null;
            List var19 = var21;
            IIlllIIIIlIIlIIlIIIIllllIlIIlllIIIllllIIIllIlIIlIIllIIIllIlIlllIlllllIlIlIlIIIlllllll var3 = new IIlllIIIIlIIlIIlIIIIllllIlIIlllIIIllllIIIllIlIIlIIllIIIllIlIlllIlllllIlIlIlIIIlllllll(
               var19,
               (String)var18,
               (IIIllIlIIlIllIlIlllIlIllIIllIIlIlIllIlIlllIlIlIllIIIIIlIlIllllIlIlIIIIIIlIIIIllllIllI)var17,
               (lIIIllIlllIlIIIlIIlIIlIIlIlIlIIllIlIlllIIlIlllllIllllIIIllllllIIllllIIIIIIIlIlIllIlll)var16,
               var15,
               (DefaultConstructorMarker)var14
            );
            this.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI
               .a(this.lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI, this.g(), var3);
         }

         // $VF: Irreducible bytecode was duplicated to produce valid code
         static { byte var10002 = (byte)0; // PX-FIX hoist
      char[] var20 = null; // PX-FIX
   pxClinit: {
            String[] var5 = new String[6];
            int var3 = 0;
            String var2 = "Ì\u001d\u0085snI\u0005Ú\u0097D\u0081\u001d\u00030Ô¾\u0005+,\u0090?Y";
            int var4 = "Ì\u001d\u0085snI\u0005Ú\u0097D\u0081\u001d\u00030Ô¾\u0005+,\u0090?Y".length();
            char var1 = 6;
            int var8 = -1;

            label52:
            while (true) {
               byte var10000 = 44;
               String var10001 = var2.substring(++var8, var8 + var1);
                var10002 = -1;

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
                           case 0 -> 41;
                           case 1 -> 53;
                           case 2 -> 48;
                           case 3 -> 67;
                           case 4 -> 90;
                           case 5 -> 110;
                           default -> 95;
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
                           b = new String[6];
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

                        var2 = "¢ú\u009e¸\u00899öÌï\n\u0095*^y,\u008c)\u0017.à";
                        var4 = "¢ú\u009e¸\u00899öÌï\n\u0095*^y,\u008c)\u0017.à".length();
                        var1 = '\t';
                        var8 = -1;
                  }

                  var10000 = 56;
                  var10001 = var2.substring(++var8, var8 + var1);
                  var10002 = 0;
               }
            }
         }
}

         private static String a(int var0, int var1) { char var10002 = '\0'; // PX-FIX hoist
        
            int var2 = (var0 ^ -30204) & 65535;
            if (b[var2] == null) {
               char[] var3 = a[var2].toCharArray();

               short var4 = switch (var3[0] & 0xFF) {
                  case 0 -> 98;
                  case 1 -> 28;
                  case 2 -> 56;
                  case 3 -> 245;
                  case 4 -> 17;
                  case 5 -> 189;
                  case 6 -> 166;
                  case 7 -> 96;
                  case 8 -> 224;
                  case 9 -> 117;
                  case 10 -> 156;
                  case 11 -> 238;
                  case 12 -> 221;
                  case 13 -> 170;
                  case 14 -> 249;
                  case 15 -> 76;
                  case 16 -> 8;
                  case 17 -> 237;
                  case 18 -> 191;
                  case 19 -> 186;
                  case 20 -> 146;
                  case 21 -> 12;
                  case 22 -> 187;
                  case 23 -> 39;
                  case 24 -> 99;
                  case 25 -> 196;
                  case 26 -> 11;
                  case 27 -> 226;
                  case 28 -> 201;
                  case 29 -> 77;
                  case 30 -> 179;
                  case 31 -> 252;
                  case 32 -> 107;
                  case 33 -> 135;
                  case 34 -> 55;
                  case 35 -> 236;
                  case 36 -> 51;
                  case 37 -> 4;
                  case 38 -> 246;
                  case 39 -> 94;
                  case 40 -> 255;
                  case 41 -> 1;
                  case 42 -> 132;
                  case 43 -> 235;
                  case 44 -> 59;
                  case 45 -> 20;
                  case 46 -> 209;
                  case 47 -> 173;
                  case 48 -> 69;
                  case 49 -> 116;
                  case 50 -> 41;
                  case 51 -> 53;
                  case 52 -> 38;
                  case 53 -> 85;
                  case 54 -> 141;
                  case 55 -> 185;
                  case 56 -> 137;
                  case 57 -> 227;
                  case 58 -> 223;
                  case 59 -> 2;
                  case 60 -> 10;
                  case 61 -> 60;
                  case 62 -> 92;
                  case 63 -> 66;
                  case 64 -> 167;
                  case 65 -> 234;
                  case 66 -> 200;
                  case 67 -> 244;
                  case 68 -> 136;
                  case 69 -> 21;
                  case 70 -> 217;
                  case 71 -> 30;
                  case 72 -> 159;
                  case 73 -> 57;
                  case 74 -> 27;
                  case 75 -> 188;
                  case 76 -> 153;
                  case 77 -> 150;
                  case 78 -> 125;
                  case 79 -> 219;
                  case 80 -> 206;
                  case 81 -> 148;
                  case 82 -> 142;
                  case 83 -> 36;
                  case 84 -> 128;
                  case 85 -> 158;
                  case 86 -> 182;
                  case 87 -> 144;
                  case 88 -> 163;
                  case 89 -> 50;
                  case 90 -> 112;
                  case 91 -> 229;
                  case 92 -> 157;
                  case 93 -> 172;
                  case 94 -> 233;
                  case 95 -> 164;
                  case 96 -> 90;
                  case 97 -> 178;
                  case 98 -> 231;
                  case 99 -> 152;
                  case 100 -> 72;
                  case 101 -> 52;
                  case 102 -> 111;
                  case 103 -> 130;
                  case 104 -> 64;
                  case 105 -> 239;
                  case 106 -> 195;
                  case 107 -> 127;
                  case 108 -> 193;
                  case 109 -> 105;
                  case 110 -> 58;
                  case 111 -> 216;
                  case 112 -> 225;
                  case 113 -> 138;
                  case 114 -> 215;
                  case 115 -> 177;
                  case 116 -> 161;
                  case 117 -> 124;
                  case 118 -> 25;
                  case 119 -> 168;
                  case 120 -> 147;
                  case 121 -> 62;
                  case 122 -> 15;
                  case 123 -> 151;
                  case 124 -> 49;
                  case 125 -> 44;
                  case 126 -> 242;
                  case 127 -> 48;
                  case 128 -> 93;
                  case 129 -> 230;
                  case 130 -> 80;
                  case 131 -> 134;
                  case 132 -> 29;
                  case 133 -> 26;
                  case 134 -> 183;
                  case 135 -> 75;
                  case 136 -> 194;
                  case 137 -> 181;
                  case 138 -> 89;
                  case 139 -> 180;
                  case 140 -> 82;
                  case 141 -> 102;
                  case 142 -> 88;
                  case 143 -> 253;
                  case 144 -> 211;
                  case 145 -> 121;
                  case 146 -> 243;
                  case 147 -> 22;
                  case 148 -> 6;
                  case 149 -> 95;
                  case 150 -> 220;
                  case 151 -> 5;
                  case 152 -> 114;
                  case 153 -> 213;
                  case 154 -> 154;
                  case 155 -> 241;
                  case 156 -> 207;
                  case 157 -> 97;
                  case 158 -> 139;
                  case 159 -> 202;
                  case 160 -> 86;
                  case 161 -> 67;
                  case 162 -> 169;
                  case 163 -> 101;
                  case 164 -> 254;
                  case 165 -> 133;
                  case 166 -> 13;
                  case 167 -> 198;
                  case 168 -> 122;
                  case 169 -> 203;
                  case 170 -> 192;
                  case 171 -> 123;
                  case 172 -> 115;
                  case 173 -> 248;
                  case 174 -> 222;
                  case 175 -> 218;
                  case 176 -> 23;
                  case 177 -> 70;
                  case 178 -> 110;
                  case 179 -> 171;
                  case 180 -> 250;
                  case 181 -> 210;
                  case 182 -> 65;
                  case 183 -> 46;
                  case 184 -> 78;
                  case 185 -> 109;
                  case 186 -> 174;
                  case 187 -> 0;
                  case 188 -> 31;
                  case 189 -> 119;
                  case 190 -> 19;
                  case 191 -> 103;
                  case 192 -> 83;
                  case 193 -> 145;
                  case 194 -> 3;
                  case 195 -> 113;
                  case 196 -> 40;
                  case 197 -> 162;
                  case 198 -> 212;
                  case 199 -> 37;
                  case 200 -> 74;
                  case 201 -> 100;
                  case 202 -> 81;
                  case 203 -> 106;
                  case 204 -> 108;
                  case 205 -> 68;
                  case 206 -> 79;
                  case 207 -> 214;
                  case 208 -> 24;
                  case 209 -> 175;
                  case 210 -> 228;
                  case 211 -> 16;
                  case 212 -> 184;
                  case 213 -> 143;
                  case 214 -> 7;
                  case 215 -> 232;
                  case 216 -> 71;
                  case 217 -> 120;
                  case 218 -> 140;
                  case 219 -> 32;
                  case 220 -> 104;
                  case 221 -> 199;
                  case 222 -> 131;
                  case 223 -> 197;
                  case 224 -> 91;
                  case 225 -> 165;
                  case 226 -> 118;
                  case 227 -> 160;
                  case 228 -> 73;
                  case 229 -> 45;
                  case 230 -> 240;
                  case 231 -> 247;
                  case 232 -> 190;
                  case 233 -> 47;
                  case 234 -> 61;
                  case 235 -> 251;
                  case 236 -> 14;
                  case 237 -> 155;
                  case 238 -> 208;
                  case 239 -> 149;
                  case 240 -> 43;
                  case 241 -> 84;
                  case 242 -> 63;
                  case 243 -> 35;
                  case 244 -> 33;
                  case 245 -> 34;
                  case 246 -> 129;
                  case 247 -> 87;
                  case 248 -> 54;
                  case 249 -> 176;
                  case 250 -> 9;
                  case 251 -> 42;
                  case 252 -> 126;
                  case 253 -> 204;
                  case 254 -> 205;
                  default -> 18;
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
                   var10002 = var3[var7];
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
      }

      public static final class IIlllIlIIIlllllllIIlllllIIIlIIllIIlllIlllllIIlIllllIIlllIIllllIIlIlIllllIllIlllllIlll
         extends llIlIlIllIIIllllIIIlIIlIlIIlIIllIllIlIlIIlIlIlIIlllIlIIlIllIIllIIIIlIIIllIIIllllllIII.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll {
         @NotNull
         private final String lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI;
         @NotNull
         private final String IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII;
         @NotNull
         private final llIlIIllIIlllIlIllIIllIllIIIIlIIlIIlIIIIIllIlIlllllIIIllIIllIIlIlIllIlIllIIlIlIIIIIlI IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI;
         private static String[] a;
         private static String[] b;

         public IIlllIlIIIlllllllIIlllllIIIlIIllIIlllIlllllIIlIllllIIlllIIllllIIlIlIllllIllIlllllIlll(
            @NotNull IllIllIlIIIlIllIllIllllllIlIllllllllIllIIlllIIIIIIIlllIIIllIlIllIIIlllIIllIIIlIIlIIlI var1,
            @NotNull llIIlllIlIIlllIIllIlIlIIIlIIllIlllIllIlIllIIllIlIllIIIlllIlIllllIIIIIlIIlllIlIIlIlIII var2,
            @NotNull String var3,
            @NotNull String var4
         ) { short var10002 = (short)0; // PX-FIX hoist
        
            short var10001 = -17138;
             var10002 = 18052;
            Intrinsics.checkNotNullParameter(var1, "macro");
            var10001 = -17137;
            var10002 = -9591;
            Intrinsics.checkNotNullParameter(var2, "editor");
            var10001 = -17139;
            var10002 = -5248;
            Intrinsics.checkNotNullParameter(var3, "folderName");
            var10001 = -17144;
            var10002 = 4342;
            Intrinsics.checkNotNullParameter(var4, "fileName");
            super(var1, var2, null);
            this.lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI = var3;
            this.IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII = var4;
            this.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI = new llIlIIllIIlllIlIllIIllIllIIIIlIIlIIlIIIIIllIlIlllllIIIllIIllIIlIlIllIlIllIIlIlIIIIIlI(
               var2.b()
            );
         }

         @NotNull
         public final String e() {
            return this.lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI;
         }

         @NotNull
         public final String f() {
            return this.IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII;
         }

         @NotNull
         @Override
         public String c() { short var10003 = (short)0; // PX-FIX hoist
         short var10002 = (short)0; // PX-FIX hoist
        
             var10002 = -17140;
             var10003 = -22874;
            return this.lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI
               + " / "
               + this.IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII;
         }

         @NotNull
         @Override
         public List<IlIlllIIIllllIIIIIlIIIIIIIlIllIlIIIlllIllllIlIlIIIlIlIIllIIllIlIIIlllIIIllllllIIlIlll> d() { IlIllIIllIIIlllIlIIlIlIIIIIIlIIlIIlllIIIlIllIllllIlIIlIIlllIIIllIllIllIIlIIIlllllIllI var10003 = null; // PX-FIX hoist
         BlockPos var10002 = null; // PX-FIX hoist
        
      Collection var13 = null; // PX-FIX
            int var1 = llIlIlIllIIIllllIIIlIIlIlIIlIIllIllIlIlIIlIlIlIIlllIlIIlIllIIllIIIIlIIIllIIIllllllIII.k();
            if (var1 == 0) {
               IIlllIIIIlIIlIIlIIIIllllIlIIlllIIIllllIIIllIlIIlIIllIIIllIlIlllIlllllIlIlIlIIIlllllll var10000 = this.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI
                  .a(
                     this.lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI,
                     this.IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII
                  );
               if (var10000 != null) {
                  IIlllIIIIlIIlIIlIIIIllllIlIIlllIIIllllIIIllIlIIlIIllIIIllIlIlllIlllllIlIlIlIIIlllllll var2 = var10000;
                  Iterable var3 = var2.a();
                  boolean var4 = false;
                  Collection var6 = new ArrayList(CollectionsKt.collectionSizeOrDefault(var3, 10));
                  boolean var7 = false;
                  Iterator var8 = var3.iterator();

                  while (true) {
                     if (var8.hasNext()) {
                        Object var9 = var8.next();
                        var13 = var6;
                        IlIllllIlIlllIIlllllllllIllIIIIIIIIIIlIllIIIlIIIIIIIIIlIlIllIIlIlIIlIIIllllIIIlIlIIIl var10 = (IlIllllIlIlllIIlllllllllIllIIIIIIIIIIlIllIIIlIIIIIIIIIlIlIllIIlIlIIlIIIllllIIIlIlIIIl)var9;
                        if (var1 != 0) {
                           break;
                        }

                        boolean var11 = false;
                        if (var1 == 0) {
                            BlockPos pos = var10.e();
                            IlIllIIllIIIlllIlIIlIlIIIIIIlIIlIIlllIIIlIllIllllIlIIlIIlllIIIllIllIllIIlIIIlllllIllI type =
                               IlIllIIllIIIlllIlIIlIlIIIIIIlIIlIIlllIIIlIllIllllIlIIlIIlllIIIllIllIllIIlIIIlllllIllI.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl
                                  .a(var10.d());
                            if (type == null) {
                               type = IlIllIIllIIIlllIlIIlIlIIIIIIlIIlIIlllIIIlIllIllllIlIIlIIlllIIIllIllIllIIlIIIlllllIllI.IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII;
                            }
                            var6.add(new IlIlllIIIllllIIIIIlIIIIIIIlIllIlIIIlllIllllIlIlIIIlIlIIllIIllIlIIIlllIIIllllllIIlIlll(pos, type));
                        }

                        if (var1 == 0) {
                           continue;
                        }
                     }

                     var13 = var6;
                     break;
                  }

                  return (List<IlIlllIIIllllIIIIIlIIIIIIIlIllIlIIIlllIllllIlIlIIIlIlIIllIIllIlIIIlllIIIllllllIIlIlll>)var13;
               }
            }

            return CollectionsKt.emptyList();
         }

         @Override
         public void a(@NotNull List<IlIlllIIIllllIIIIIlIIIIIIIlIllIlIIIlllIllllIlIlIIIlIlIIllIIllIlIIIlllIIIllllllIIlIlll> var1) { short var10003 = (short)0; // PX-FIX hoist
         short var10002 = (short)0; // PX-FIX hoist
        
      Collection var20 = null; // PX-FIX
            int var10000 = llIlIlIllIIIllllIIIlIIlIlIIlIIllIllIlIlIIlIlIlIIlllIlIIlIllIIllIIIIlIIIllIIIllllllIII.j();
             var10002 = -17143;
             var10003 = -26487;
            Intrinsics.checkNotNullParameter(var1, "waypoints");
            int var2 = var10000;
            Iterable var4 = var1;
            boolean var5 = false;
            Collection var7 = new ArrayList(CollectionsKt.collectionSizeOrDefault(var4, 10));
            boolean var8 = false;
            Iterator var9 = var4.iterator();

            while (true) {
               if (var9.hasNext()) {
                  Object var10 = var9.next();
                  var20 = var7;
                  IlIlllIIIllllIIIIIlIIIIIIIlIllIlIIIlllIllllIlIlIIIlIlIIllIIllIlIIIlllIIIllllllIIlIlll var11 = (IlIlllIIIllllIIIIIlIIIIIIIlIllIlIIIlllIllllIlIlIIIlIlIIllIIllIlIIIlllIIIllllllIIlIlll)var10;
                  if (var2 == 0) {
                     break;
                  }

                  boolean var12 = false;
                  var7.add(
                     IlIllllIlIlllIIlllllllllIllIIIIIIIIIIlIllIIIlIIIIIIIIIlIlIllIIlIlIIlIIIllllIIIlIlIIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl
                        .a(var11.a(), var11.b().a())
                  );
                  if (var2 != 0) {
                     continue;
                  }
               }

               var20 = var7;
               break;
            }

            List var21 = (List)var20;
            Object var14 = null;
            byte var15 = 14;
            Object var16 = null;
            Object var17 = null;
            Object var18 = null;
            List var19 = var21;
            IIlllIIIIlIIlIIlIIIIllllIlIIlllIIIllllIIIllIlIIlIIllIIIllIlIlllIlllllIlIlIlIIIlllllll var3 = new IIlllIIIIlIIlIIlIIIIllllIlIIlllIIIllllIIIllIlIIlIIllIIIllIlIlllIlllllIlIlIlIIIlllllll(
               var19,
               (String)var18,
               (IIIllIlIIlIllIlIlllIlIllIIllIIlIlIllIlIlllIlIlIllIIIIIlIlIllllIlIlIIIIIIlIIIIllllIllI)var17,
               (lIIIllIlllIlIIIlIIlIIlIIlIlIlIIllIlIlllIIlIlllllIllllIIIllllllIIllllIIIIIIIlIlIllIlll)var16,
               var15,
               (DefaultConstructorMarker)var14
            );
            this.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI
               .a(
                  this.lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI,
                  this.IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII,
                  var3
               );
         }

         // $VF: Irreducible bytecode was duplicated to produce valid code
         static { byte var10002 = (byte)0; // PX-FIX hoist
        
      char[] var20 = null; // PX-FIX
   pxClinit: {
            String[] var5 = new String[6];
            int var3 = 0;
            String var2 = "j½xÙ\u0011M4¦\u009d\u000f\u0003f(;\u0006± e\u0000\u001dd\u0005ÏÀ©¯Ï";
            int var4 = "j½xÙ\u0011M4¦\u009d\u000f\u0003f(;\u0006± e\u0000\u001dd\u0005ÏÀ©¯Ï".length();
            char var1 = '\n';
            int var8 = -1;

            label52:
            while (true) {
               byte var10000 = 82;
               String var10001 = var2.substring(++var8, var8 + var1);
                var10002 = -1;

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
                           case 0 -> 36;
                           case 1 -> 101;
                           case 2 -> 111;
                           case 3 -> 60;
                           case 4 -> 111;
                           case 5 -> 115;
                           default -> 100;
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
                           b = new String[6];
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

                        var2 = "\u0097÷£\t\u0095\u0098\u008d3Ò\bÄ¬ï~\u008aÉh\u0001";
                        var4 = "\u0097÷£\t\u0095\u0098\u008d3Ò\bÄ¬ï~\u008aÉh\u0001".length();
                        var1 = '\t';
                        var8 = -1;
                  }

                  var10000 = 80;
                  var10001 = var2.substring(++var8, var8 + var1);
                  var10002 = 0;
               }
            }
         }
}

         private static String a(int var0, int var1) { char var10002 = '\0'; // PX-FIX hoist
        
            int var2 = (var0 ^ -17139) & 65535;
            if (b[var2] == null) {
               char[] var3 = a[var2].toCharArray();

               short var4 = switch (var3[0] & 0xFF) {
                  case 0 -> 103;
                  case 1 -> 157;
                  case 2 -> 121;
                  case 3 -> 230;
                  case 4 -> 8;
                  case 5 -> 35;
                  case 6 -> 233;
                  case 7 -> 134;
                  case 8 -> 38;
                  case 9 -> 139;
                  case 10 -> 218;
                  case 11 -> 255;
                  case 12 -> 116;
                  case 13 -> 148;
                  case 14 -> 45;
                  case 15 -> 204;
                  case 16 -> 118;
                  case 17 -> 9;
                  case 18 -> 213;
                  case 19 -> 115;
                  case 20 -> 125;
                  case 21 -> 29;
                  case 22 -> 13;
                  case 23 -> 225;
                  case 24 -> 47;
                  case 25 -> 65;
                  case 26 -> 250;
                  case 27 -> 205;
                  case 28 -> 6;
                  case 29 -> 15;
                  case 30 -> 114;
                  case 31 -> 10;
                  case 32 -> 189;
                  case 33 -> 69;
                  case 34 -> 200;
                  case 35 -> 11;
                  case 36 -> 43;
                  case 37 -> 99;
                  case 38 -> 61;
                  case 39 -> 72;
                  case 40 -> 34;
                  case 41 -> 22;
                  case 42 -> 156;
                  case 43 -> 158;
                  case 44 -> 217;
                  case 45 -> 1;
                  case 46 -> 152;
                  case 47 -> 101;
                  case 48 -> 143;
                  case 49 -> 131;
                  case 50 -> 44;
                  case 51 -> 238;
                  case 52 -> 168;
                  case 53 -> 107;
                  case 54 -> 170;
                  case 55 -> 122;
                  case 56 -> 206;
                  case 57 -> 190;
                  case 58 -> 33;
                  case 59 -> 63;
                  case 60 -> 18;
                  case 61 -> 196;
                  case 62 -> 123;
                  case 63 -> 60;
                  case 64 -> 201;
                  case 65 -> 154;
                  case 66 -> 212;
                  case 67 -> 136;
                  case 68 -> 197;
                  case 69 -> 142;
                  case 70 -> 140;
                  case 71 -> 40;
                  case 72 -> 128;
                  case 73 -> 56;
                  case 74 -> 46;
                  case 75 -> 155;
                  case 76 -> 106;
                  case 77 -> 94;
                  case 78 -> 199;
                  case 79 -> 0;
                  case 80 -> 92;
                  case 81 -> 119;
                  case 82 -> 70;
                  case 83 -> 17;
                  case 84 -> 216;
                  case 85 -> 173;
                  case 86 -> 184;
                  case 87 -> 165;
                  case 88 -> 39;
                  case 89 -> 104;
                  case 90 -> 19;
                  case 91 -> 54;
                  case 92 -> 25;
                  case 93 -> 71;
                  case 94 -> 77;
                  case 95 -> 81;
                  case 96 -> 149;
                  case 97 -> 243;
                  case 98 -> 68;
                  case 99 -> 227;
                  case 100 -> 84;
                  case 101 -> 50;
                  case 102 -> 248;
                  case 103 -> 234;
                  case 104 -> 202;
                  case 105 -> 223;
                  case 106 -> 188;
                  case 107 -> 211;
                  case 108 -> 164;
                  case 109 -> 96;
                  case 110 -> 124;
                  case 111 -> 20;
                  case 112 -> 49;
                  case 113 -> 91;
                  case 114 -> 95;
                  case 115 -> 105;
                  case 116 -> 27;
                  case 117 -> 171;
                  case 118 -> 174;
                  case 119 -> 85;
                  case 120 -> 97;
                  case 121 -> 151;
                  case 122 -> 144;
                  case 123 -> 21;
                  case 124 -> 62;
                  case 125 -> 228;
                  case 126 -> 220;
                  case 127 -> 198;
                  case 128 -> 67;
                  case 129 -> 3;
                  case 130 -> 162;
                  case 131 -> 133;
                  case 132 -> 244;
                  case 133 -> 181;
                  case 134 -> 219;
                  case 135 -> 14;
                  case 136 -> 26;
                  case 137 -> 112;
                  case 138 -> 120;
                  case 139 -> 239;
                  case 140 -> 193;
                  case 141 -> 215;
                  case 142 -> 224;
                  case 143 -> 12;
                  case 144 -> 208;
                  case 145 -> 214;
                  case 146 -> 78;
                  case 147 -> 132;
                  case 148 -> 229;
                  case 149 -> 203;
                  case 150 -> 179;
                  case 151 -> 207;
                  case 152 -> 138;
                  case 153 -> 41;
                  case 154 -> 5;
                  case 155 -> 147;
                  case 156 -> 175;
                  case 157 -> 2;
                  case 158 -> 183;
                  case 159 -> 127;
                  case 160 -> 79;
                  case 161 -> 192;
                  case 162 -> 75;
                  case 163 -> 247;
                  case 164 -> 150;
                  case 165 -> 241;
                  case 166 -> 182;
                  case 167 -> 226;
                  case 168 -> 153;
                  case 169 -> 191;
                  case 170 -> 102;
                  case 171 -> 42;
                  case 172 -> 209;
                  case 173 -> 161;
                  case 174 -> 240;
                  case 175 -> 16;
                  case 176 -> 32;
                  case 177 -> 126;
                  case 178 -> 195;
                  case 179 -> 24;
                  case 180 -> 58;
                  case 181 -> 249;
                  case 182 -> 242;
                  case 183 -> 180;
                  case 184 -> 31;
                  case 185 -> 176;
                  case 186 -> 166;
                  case 187 -> 36;
                  case 188 -> 246;
                  case 189 -> 87;
                  case 190 -> 129;
                  case 191 -> 4;
                  case 192 -> 177;
                  case 193 -> 83;
                  case 194 -> 57;
                  case 195 -> 23;
                  case 196 -> 186;
                  case 197 -> 113;
                  case 198 -> 74;
                  case 199 -> 231;
                  case 200 -> 232;
                  case 201 -> 88;
                  case 202 -> 236;
                  case 203 -> 146;
                  case 204 -> 111;
                  case 205 -> 117;
                  case 206 -> 254;
                  case 207 -> 93;
                  case 208 -> 76;
                  case 209 -> 109;
                  case 210 -> 86;
                  case 211 -> 48;
                  case 212 -> 7;
                  case 213 -> 137;
                  case 214 -> 80;
                  case 215 -> 167;
                  case 216 -> 53;
                  case 217 -> 135;
                  case 218 -> 163;
                  case 219 -> 185;
                  case 220 -> 28;
                  case 221 -> 159;
                  case 222 -> 37;
                  case 223 -> 251;
                  case 224 -> 235;
                  case 225 -> 221;
                  case 226 -> 110;
                  case 227 -> 245;
                  case 228 -> 222;
                  case 229 -> 98;
                  case 230 -> 210;
                  case 231 -> 172;
                  case 232 -> 253;
                  case 233 -> 66;
                  case 234 -> 64;
                  case 235 -> 52;
                  case 236 -> 237;
                  case 237 -> 55;
                  case 238 -> 100;
                  case 239 -> 141;
                  case 240 -> 108;
                  case 241 -> 90;
                  case 242 -> 169;
                  case 243 -> 73;
                  case 244 -> 178;
                  case 245 -> 160;
                  case 246 -> 82;
                  case 247 -> 194;
                  case 248 -> 252;
                  case 249 -> 89;
                  case 250 -> 130;
                  case 251 -> 51;
                  case 252 -> 187;
                  case 253 -> 30;
                  case 254 -> 59;
                  default -> 145;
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
                   var10002 = var3[var7];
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
      }

      public static final class IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI
         extends llIlIlIllIIIllllIIIlIIlIlIIlIIllIllIlIlIIlIlIlIIlllIlIIlIllIIllIIIIlIIIllIIIllllllIII.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll {
         @NotNull
         private final String lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI;
         @NotNull
         private final llIlIIllIIlllIlIllIIllIllIIIIlIIlIIlIIIIIllIlIlllllIIIllIIllIIlIlIllIlIllIIlIlIIIIIlI IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII;
         private static String[] a;
         private static String[] b;

         public IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI(
            @NotNull IllIllIlIIIlIllIllIllllllIlIllllllllIllIIlllIIIIIIIlllIIIllIlIllIIIlllIIllIIIlIIlIIlI var1,
            @NotNull llIIlllIlIIlllIIllIlIlIIIlIIllIlllIllIlIllIIllIlIllIIIlllIlIllllIIIIIlIIlllIlIIlIlIII var2,
            @NotNull String var3
         ) { short var10002 = (short)0; // PX-FIX hoist
        
            short var10001 = -13471;
             var10002 = 120;
            Intrinsics.checkNotNullParameter(var1, "macro");
            var10001 = -13472;
            var10002 = 27363;
            Intrinsics.checkNotNullParameter(var2, "editor");
            var10001 = -13470;
            var10002 = 17644;
            Intrinsics.checkNotNullParameter(var3, "routeName");
            super(var1, var2, null);
            this.lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI = var3;
            this.IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII = new llIlIIllIIlllIlIllIIllIllIIIIlIIlIIlIIIIIllIlIlllllIIIllIIllIIlIlIllIlIllIIlIlIIIIIlI(
               var2.b()
            );
         }

         @NotNull
         public final String e() {
            return this.lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI;
         }

         @NotNull
         @Override
         public String c() {
            return this.lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI;
         }

         @NotNull
         @Override
         public List<IlIlllIIIllllIIIIIlIIIIIIIlIllIlIIIlllIllllIlIlIIIlIlIIllIIllIlIIIlllIIIllllllIIlIlll> d() { IlIllIIllIIIlllIlIIlIlIIIIIIlIIlIIlllIIIlIllIllllIlIIlIIlllIIIllIllIllIIlIIIlllllIllI var10003 = null; // PX-FIX hoist
         BlockPos var10002 = null; // PX-FIX hoist
        
      Collection var13 = null; // PX-FIX
            int var1 = llIlIlIllIIIllllIIIlIIlIlIIlIIllIllIlIlIIlIlIlIIlllIlIIlIllIIllIIIIlIIIllIIIllllllIII.j();
            if (var1 != 0) {
               IIlllIIIIlIIlIIlIIIIllllIlIIlllIIIllllIIIllIlIIlIIllIIIllIlIlllIlllllIlIlIlIIIlllllll var10000 = this.IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII
                  .a(this.lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI);
               if (var10000 != null) {
                  IIlllIIIIlIIlIIlIIIIllllIlIIlllIIIllllIIIllIlIIlIIllIIIllIlIlllIlllllIlIlIlIIIlllllll var2 = var10000;
                  Iterable var3 = var2.a();
                  boolean var4 = false;
                  Collection var6 = new ArrayList(CollectionsKt.collectionSizeOrDefault(var3, 10));
                  boolean var7 = false;
                  Iterator var8 = var3.iterator();

                  while (true) {
                     if (var8.hasNext()) {
                        Object var9 = var8.next();
                        var13 = var6;
                        IlIllllIlIlllIIlllllllllIllIIIIIIIIIIlIllIIIlIIIIIIIIIlIlIllIIlIlIIlIIIllllIIIlIlIIIl var10 = (IlIllllIlIlllIIlllllllllIllIIIIIIIIIIlIllIIIlIIIIIIIIIlIlIllIIlIlIIlIIIllllIIIlIlIIIl)var9;
                        if (var1 == 0) {
                           break;
                        }

                        boolean var11 = false;
                        if (var1 != 0) {
                            BlockPos pos = var10.e();
                            IlIllIIllIIIlllIlIIlIlIIIIIIlIIlIIlllIIIlIllIllllIlIIlIIlllIIIllIllIllIIlIIIlllllIllI type =
                               IlIllIIllIIIlllIlIIlIlIIIIIIlIIlIIlllIIIlIllIllllIlIIlIIlllIIIllIllIllIIlIIIlllllIllI.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl
                                  .a(var10.d());
                            if (type == null) {
                               type = IlIllIIllIIIlllIlIIlIlIIIIIIlIIlIIlllIIIlIllIllllIlIIlIIlllIIIllIllIllIIlIIIlllllIllI.IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII;
                            }
                            var6.add(new IlIlllIIIllllIIIIIlIIIIIIIlIllIlIIIlllIllllIlIlIIIlIlIIllIIllIlIIIlllIIIllllllIIlIlll(pos, type));
                        }

                        if (var1 != 0) {
                           continue;
                        }
                     }

                     var13 = var6;
                     break;
                  }

                  return (List<IlIlllIIIllllIIIIIlIIIIIIIlIllIlIIIlllIllllIlIlIIIlIlIIllIIllIlIIIlllIIIllllllIIlIlll>)var13;
               }
            }

            return CollectionsKt.emptyList();
         }

         @Override
         public void a(@NotNull List<IlIlllIIIllllIIIIIlIIIIIIIlIllIlIIIlllIllllIlIlIIIlIlIIllIIllIlIIIlllIIIllllllIIlIlll> var1) { short var10002 = (short)0; // PX-FIX hoist
        
      Collection var20 = null; // PX-FIX
            short var10001 = -13469;
             var10002 = -15336;
            Intrinsics.checkNotNullParameter(var1, "waypoints");
            Iterable var4 = var1;
            boolean var5 = false;
            int var10000 = llIlIlIllIIIllllIIIlIIlIlIIlIIllIllIlIlIIlIlIlIIlllIlIIlIllIIllIIIIlIIIllIIIllllllIII.j();
            Collection var7 = new ArrayList(CollectionsKt.collectionSizeOrDefault(var4, 10));
            boolean var8 = false;
            int var2 = var10000;
            Iterator var9 = var4.iterator();

            while (true) {
               if (var9.hasNext()) {
                  Object var10 = var9.next();
                  var20 = var7;
                  IlIlllIIIllllIIIIIlIIIIIIIlIllIlIIIlllIllllIlIlIIIlIlIIllIIllIlIIIlllIIIllllllIIlIlll var11 = (IlIlllIIIllllIIIIIlIIIIIIIlIllIlIIIlllIllllIlIlIIIlIlIIllIIllIlIIIlllIIIllllllIIlIlll)var10;
                  if (var2 == 0) {
                     break;
                  }

                  boolean var12 = false;
                  var7.add(
                     IlIllllIlIlllIIlllllllllIllIIIIIIIIIIlIllIIIlIIIIIIIIIlIlIllIIlIlIIlIIIllllIIIlIlIIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl
                        .a(var11.a(), var11.b().a())
                  );
                  if (var2 != 0) {
                     continue;
                  }
               }

               var20 = var7;
               break;
            }

            List var21 = (List)var20;
            Object var14 = null;
            byte var15 = 14;
            Object var16 = null;
            Object var17 = null;
            Object var18 = null;
            List var19 = var21;
            IIlllIIIIlIIlIIlIIIIllllIlIIlllIIIllllIIIllIlIIlIIllIIIllIlIlllIlllllIlIlIlIIIlllllll var3 = new IIlllIIIIlIIlIIlIIIIllllIlIIlllIIIllllIIIllIlIIlIIllIIIllIlIlllIlllllIlIlIlIIIlllllll(
               var19,
               (String)var18,
               (IIIllIlIIlIllIlIlllIlIllIIllIIlIlIllIlIlllIlIlIllIIIIIlIlIllllIlIlIIIIIIlIIIIllllIllI)var17,
               (lIIIllIlllIlIIIlIIlIIlIIlIlIlIIllIlIlllIIlIlllllIllllIIIllllllIIllllIIIIIIIlIlIllIlll)var16,
               var15,
               (DefaultConstructorMarker)var14
            );
            this.IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII
               .a(this.lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI, var3);
         }

         // $VF: Irreducible bytecode was duplicated to produce valid code
         static { byte var10002 = (byte)0; // PX-FIX hoist
      char[] var20 = null; // PX-FIX
   pxClinit: {
            String[] var5 = new String[4];
            int var3 = 0;
            String var2 = "\u0088+Z\u0092Ð\u0083\u0018~Ñ\tï3\u001fZÿ9¹ó\u001d";
            int var4 = "\u0088+Z\u0092Ð\u0083\u0018~Ñ\tï3\u001fZÿ9¹ó\u001d".length();
            char var1 = '\t';
            int var8 = -1;

            label52:
            while (true) {
               byte var10000 = 24;
               String var10001 = var2.substring(++var8, var8 + var1);
                var10002 = -1;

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
                           case 0 -> 102;
                           case 1 -> 127;
                           case 2 -> 124;
                           case 3 -> 62;
                           case 4 -> 54;
                           case 5 -> 26;
                           default -> 51;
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

                        var2 = "@Í?s\u001a\u0006¬-¡Ì\u0082è";
                        var4 = "@Í?s\u001a\u0006¬-¡Ì\u0082è".length();
                        var1 = 5;
                        var8 = -1;
                  }

                  var10000 = 32;
                  var10001 = var2.substring(++var8, var8 + var1);
                  var10002 = 0;
               }
            }
         }
}

         private static String a(int var0, int var1) { char var10002 = '\0'; // PX-FIX hoist
        
            int var2 = (var0 ^ -13469) & 65535;
            if (b[var2] == null) {
               char[] var3 = a[var2].toCharArray();

               short var4 = switch (var3[0] & 0xFF) {
                  case 0 -> 25;
                  case 1 -> 184;
                  case 2 -> 6;
                  case 3 -> 176;
                  case 4 -> 24;
                  case 5 -> 237;
                  case 6 -> 13;
                  case 7 -> 214;
                  case 8 -> 222;
                  case 9 -> 221;
                  case 10 -> 123;
                  case 11 -> 26;
                  case 12 -> 190;
                  case 13 -> 74;
                  case 14 -> 216;
                  case 15 -> 175;
                  case 16 -> 140;
                  case 17 -> 33;
                  case 18 -> 71;
                  case 19 -> 78;
                  case 20 -> 142;
                  case 21 -> 165;
                  case 22 -> 179;
                  case 23 -> 89;
                  case 24 -> 119;
                  case 25 -> 163;
                  case 26 -> 171;
                  case 27 -> 87;
                  case 28 -> 63;
                  case 29 -> 114;
                  case 30 -> 148;
                  case 31 -> 204;
                  case 32 -> 244;
                  case 33 -> 39;
                  case 34 -> 153;
                  case 35 -> 211;
                  case 36 -> 126;
                  case 37 -> 134;
                  case 38 -> 113;
                  case 39 -> 149;
                  case 40 -> 121;
                  case 41 -> 37;
                  case 42 -> 186;
                  case 43 -> 76;
                  case 44 -> 146;
                  case 45 -> 217;
                  case 46 -> 100;
                  case 47 -> 240;
                  case 48 -> 28;
                  case 49 -> 229;
                  case 50 -> 107;
                  case 51 -> 125;
                  case 52 -> 3;
                  case 53 -> 98;
                  case 54 -> 94;
                  case 55 -> 41;
                  case 56 -> 138;
                  case 57 -> 31;
                  case 58 -> 234;
                  case 59 -> 141;
                  case 60 -> 69;
                  case 61 -> 200;
                  case 62 -> 102;
                  case 63 -> 224;
                  case 64 -> 111;
                  case 65 -> 32;
                  case 66 -> 62;
                  case 67 -> 210;
                  case 68 -> 251;
                  case 69 -> 83;
                  case 70 -> 57;
                  case 71 -> 160;
                  case 72 -> 196;
                  case 73 -> 181;
                  case 74 -> 209;
                  case 75 -> 15;
                  case 76 -> 135;
                  case 77 -> 178;
                  case 78 -> 23;
                  case 79 -> 235;
                  case 80 -> 233;
                  case 81 -> 198;
                  case 82 -> 40;
                  case 83 -> 144;
                  case 84 -> 5;
                  case 85 -> 133;
                  case 86 -> 185;
                  case 87 -> 66;
                  case 88 -> 213;
                  case 89 -> 159;
                  case 90 -> 86;
                  case 91 -> 212;
                  case 92 -> 35;
                  case 93 -> 177;
                  case 94 -> 232;
                  case 95 -> 139;
                  case 96 -> 60;
                  case 97 -> 99;
                  case 98 -> 124;
                  case 99 -> 85;
                  case 100 -> 11;
                  case 101 -> 97;
                  case 102 -> 167;
                  case 103 -> 104;
                  case 104 -> 254;
                  case 105 -> 194;
                  case 106 -> 193;
                  case 107 -> 116;
                  case 108 -> 34;
                  case 109 -> 203;
                  case 110 -> 253;
                  case 111 -> 245;
                  case 112 -> 92;
                  case 113 -> 246;
                  case 114 -> 208;
                  case 115 -> 7;
                  case 116 -> 54;
                  case 117 -> 82;
                  case 118 -> 91;
                  case 119 -> 130;
                  case 120 -> 169;
                  case 121 -> 180;
                  case 122 -> 103;
                  case 123 -> 137;
                  case 124 -> 95;
                  case 125 -> 236;
                  case 126 -> 197;
                  case 127 -> 220;
                  case 128 -> 45;
                  case 129 -> 191;
                  case 130 -> 27;
                  case 131 -> 157;
                  case 132 -> 132;
                  case 133 -> 22;
                  case 134 -> 226;
                  case 135 -> 75;
                  case 136 -> 110;
                  case 137 -> 21;
                  case 138 -> 20;
                  case 139 -> 189;
                  case 140 -> 59;
                  case 141 -> 56;
                  case 142 -> 166;
                  case 143 -> 241;
                  case 144 -> 223;
                  case 145 -> 9;
                  case 146 -> 18;
                  case 147 -> 173;
                  case 148 -> 182;
                  case 149 -> 250;
                  case 150 -> 249;
                  case 151 -> 215;
                  case 152 -> 43;
                  case 153 -> 30;
                  case 154 -> 143;
                  case 155 -> 156;
                  case 156 -> 201;
                  case 157 -> 161;
                  case 158 -> 12;
                  case 159 -> 147;
                  case 160 -> 206;
                  case 161 -> 106;
                  case 162 -> 77;
                  case 163 -> 65;
                  case 164 -> 112;
                  case 165 -> 158;
                  case 166 -> 80;
                  case 167 -> 131;
                  case 168 -> 53;
                  case 169 -> 252;
                  case 170 -> 88;
                  case 171 -> 58;
                  case 172 -> 101;
                  case 173 -> 205;
                  case 174 -> 150;
                  case 175 -> 79;
                  case 176 -> 170;
                  case 177 -> 48;
                  case 178 -> 117;
                  case 179 -> 218;
                  case 180 -> 136;
                  case 181 -> 19;
                  case 182 -> 36;
                  case 183 -> 55;
                  case 184 -> 238;
                  case 185 -> 73;
                  case 186 -> 243;
                  case 187 -> 70;
                  case 188 -> 51;
                  case 189 -> 164;
                  case 190 -> 248;
                  case 191 -> 219;
                  case 192 -> 10;
                  case 193 -> 202;
                  case 194 -> 14;
                  case 195 -> 118;
                  case 196 -> 2;
                  case 197 -> 195;
                  case 198 -> 108;
                  case 199 -> 247;
                  case 200 -> 120;
                  case 201 -> 230;
                  case 202 -> 0;
                  case 203 -> 127;
                  case 204 -> 145;
                  case 205 -> 109;
                  case 206 -> 122;
                  case 207 -> 105;
                  case 208 -> 225;
                  case 209 -> 47;
                  case 210 -> 90;
                  case 211 -> 115;
                  case 212 -> 93;
                  case 213 -> 231;
                  case 214 -> 29;
                  case 215 -> 38;
                  case 216 -> 46;
                  case 217 -> 188;
                  case 218 -> 155;
                  case 219 -> 128;
                  case 220 -> 81;
                  case 221 -> 154;
                  case 222 -> 207;
                  case 223 -> 199;
                  case 224 -> 187;
                  case 225 -> 67;
                  case 226 -> 168;
                  case 227 -> 255;
                  case 228 -> 44;
                  case 229 -> 64;
                  case 230 -> 72;
                  case 231 -> 8;
                  case 232 -> 228;
                  case 233 -> 49;
                  case 234 -> 84;
                  case 235 -> 42;
                  case 236 -> 61;
                  case 237 -> 52;
                  case 238 -> 174;
                  case 239 -> 129;
                  case 240 -> 96;
                  case 241 -> 239;
                  case 242 -> 50;
                  case 243 -> 192;
                  case 244 -> 1;
                  case 245 -> 17;
                  case 246 -> 151;
                  case 247 -> 162;
                  case 248 -> 68;
                  case 249 -> 16;
                  case 250 -> 242;
                  case 251 -> 4;
                  case 252 -> 183;
                  case 253 -> 152;
                  case 254 -> 227;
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
                   var10002 = var3[var7];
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
      }

       public static final class llllIllIIlllIllIIlllIllIIIIlIlIIIIIllIIIlIlllIIllIIllllllIlIlllIIIllIlIIlIlIIllIIIIll {
         private static String[] a;
         private static String[] b;

         // PX-FIX jar member (row8): Kotlin synthetic ctor <init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V
         public llllIllIIlllIllIIlllIllIIIIlIlIIIIIllIIIlIlllIIllIIllllllIlIlllIIIllIlIIlIlIIllIIIIll(kotlin.jvm.internal.DefaultConstructorMarker var1) {
            this();
         }

         private llllIllIIlllIllIIlllIllIIIIlIlIIIIIllIIIlIlllIIllIIllllllIlIlllIIIllIlIIlIlIIllIIIIll() {
         }

         @Nullable
         public final llIlIlIllIIIllllIIIlIIlIlIIlIIllIllIlIlIIlIlIlIIlllIlIIlIllIIllIIIIlIIIllIIIllllllIII.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll a(
            @NotNull IllIllIlIIIlIllIllIllllllIlIllllllllIllIIlllIIIIIIIlllIIIllIlIllIIIlllIIllIIIlIIlIIlI var1,
            @NotNull llIIlllIlIIlllIIllIlIlIIIlIIllIlllIllIlIllIIllIlIllIIIlllIlIllllIIIIIlIIlllIlIIlIlIII var2,
            @NotNull String var3
         ) {
            int var4 = llIlIlIllIIIllllIIIlIIlIlIIlIIllIllIlIlIIlIlIlIIlllIlIIlIllIIllIIIIlIIIllIIIllllllIII.j();
            Intrinsics.checkNotNullParameter(var1, "macro");
            Intrinsics.checkNotNullParameter(var2, "editor");
            Intrinsics.checkNotNullParameter(var3, "routeName");

            llIIlllIlIIlllIIllIlIlIIIlIIllIlllIllIlIllIIllIlIllIIIlllIlIllllIIIIIlIIlllIlIIlIlIII.IIIIIIIIlIIIIIlIlllIllllIllllIlIlllIIllIIlllIIIlIIIlllIlIlIlIIlllIIlllIIIIIlIIIlIIllI type = var2.g();
            switch (IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl[type.ordinal()]) {
               case 1:
                  return new llIlIlIllIIIllllIIIlIIlIlIIlIIllIllIlIlIIlIlIlIIlllIlIIlIllIIllIIIIlIIIllIIIllllllIII.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI(var1, var2, var3);
               case 2:
                  boolean empty = var2.i().isEmpty();
                  if (var4 == 0 ? empty : !empty) {
                     return new llIlIlIllIIIllllIIIlIIlIlIIlIIllIllIlIlIIlIlIlIIlllIlIIlIllIIllIIIIlIIIllIIIllllllIII.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll.IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll(var1, var2, var3);
                  }
                  empty = var2.h().isEmpty();
                  if (var4 == 0 ? empty : !empty) {
                     // Kotlin split$default uses limit 2 and defaults only ignoreCase.
                     List<String> var5 = StringsKt.split(var3, new char[]{'/'}, false, 2);
                     if (var5.size() != 2) {
                        return null;
                     }
                     return new llIlIlIllIIIllllIIIlIIlIlIIlIIllIllIlIlIIlIlIlIIlllIlIIlIllIIllIIIIlIIIllIIIllllllIII.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll.IIlllIlIIIlllllllIIlllllIIIlIIllIIlllIlllllIIlIllllIIlllIIllllIIlIlIllllIllIlllllIlll(var1, var2, var5.get(0), var5.get(1));
                  }
                  return null;
               case 3:
                  return null;
               default:
                  throw new NoWhenBranchMatchedException();
            }
         }

         private static NoWhenBranchMatchedException a(NoWhenBranchMatchedException var0) {
            return var0;
         }

         // $VF: Irreducible bytecode was duplicated to produce valid code
         static { char[] var10003 = null; // PX-FIX hoist
        
   pxClinit: {
            String[] var5 = new String[3];
            int var3 = 0;
            String var2 = "Nº\u0014Å¸uá\u0001\u008a\u0005Zi|vk\u0006Ö]îSr\u009b";
            int var4 = "Nº\u0014Å¸uá\u0001\u008a\u0005Zi|vk\u0006Ö]îSr\u009b".length();
            char var1 = '\t';
            int var0 = -1;

            while (true) {
               char[] var10002;
               label38: {
                   var10003 = var2.substring(++var0, var0 + var1).toCharArray();
                  int var10004 = var10003.length;
                  int var6 = 0;
                  byte var13 = 117;
                  var10002 = var10003;
                  int var8 = var10004;
                  byte var16;
                  char[] var10005;
                  int var10006;
                  if (var10004 <= 1) {
                     var10005 = var10003;
                     var16 = 117;
                     var10006 = var6;
                  } else {
                     var13 = 117;
                     var8 = var10004;
                     if (var10004 <= var6) {
                        break label38;
                     }

                     var10005 = var10003;
                     var16 = 117;
                     var10006 = var6;
                  }

                  while (true) {
                     var10005[var10006] = (char)(var10005[var10006] ^ var16 ^ switch (var6 % 7) {
                        case 0 -> 50;
                        case 1 -> 12;
                        case 2 -> 9;
                        case 3 -> 62;
                        case 4 -> 126;
                        case 5 -> 101;
                        default -> 74;
                     });
                     var6++;
                     if (var13 == 0) {
                        var10006 = var13;
                        var10005 = var10002;
                        var16 = var13;
                     } else {
                        if (var8 <= var6) {
                           break;
                        }

                        var10005 = var10002;
                        var16 = var13;
                        var10006 = var6;
                     }
                  }
               }

               String var15 = new String(var10002).intern();
               byte var10 = -1;
               var5[var3++] = var15;
               if ((var0 += var1) >= var4) {
                  a = var5;
                  b = new String[3];
                  break pxClinit;
               }

               var1 = var2.charAt(var0);
            }
         }
}

         private static String a(int var0, int var1) { char var10002 = '\0'; // PX-FIX hoist
        
            int var2 = (var0 ^ 25895) & 65535;
            if (b[var2] == null) {
               char[] var3 = a[var2].toCharArray();

               short var4 = switch (var3[0] & 0xFF) {
                  case 0 -> 166;
                  case 1 -> 70;
                  case 2 -> 137;
                  case 3 -> 200;
                  case 4 -> 168;
                  case 5 -> 220;
                  case 6 -> 167;
                  case 7 -> 43;
                  case 8 -> 54;
                  case 9 -> 59;
                  case 10 -> 100;
                  case 11 -> 173;
                  case 12 -> 52;
                  case 13 -> 8;
                  case 14 -> 228;
                  case 15 -> 65;
                  case 16 -> 159;
                  case 17 -> 211;
                  case 18 -> 162;
                  case 19 -> 192;
                  case 20 -> 135;
                  case 21 -> 243;
                  case 22 -> 237;
                  case 23 -> 44;
                  case 24 -> 119;
                  case 25 -> 60;
                  case 26 -> 46;
                  case 27 -> 126;
                  case 28 -> 51;
                  case 29 -> 63;
                  case 30 -> 104;
                  case 31 -> 91;
                  case 32 -> 69;
                  case 33 -> 24;
                  case 34 -> 87;
                  case 35 -> 191;
                  case 36 -> 234;
                  case 37 -> 17;
                  case 38 -> 205;
                  case 39 -> 153;
                  case 40 -> 214;
                  case 41 -> 146;
                  case 42 -> 30;
                  case 43 -> 84;
                  case 44 -> 225;
                  case 45 -> 201;
                  case 46 -> 117;
                  case 47 -> 5;
                  case 48 -> 248;
                  case 49 -> 134;
                  case 50 -> 72;
                  case 51 -> 144;
                  case 52 -> 232;
                  case 53 -> 171;
                  case 54 -> 48;
                  case 55 -> 127;
                  case 56 -> 3;
                  case 57 -> 155;
                  case 58 -> 151;
                  case 59 -> 229;
                  case 60 -> 47;
                  case 61 -> 12;
                  case 62 -> 161;
                  case 63 -> 40;
                  case 64 -> 176;
                  case 65 -> 81;
                  case 66 -> 188;
                  case 67 -> 109;
                  case 68 -> 49;
                  case 69 -> 216;
                  case 70 -> 190;
                  case 71 -> 219;
                  case 72 -> 128;
                  case 73 -> 23;
                  case 74 -> 25;
                  case 75 -> 113;
                  case 76 -> 64;
                  case 77 -> 239;
                  case 78 -> 96;
                  case 79 -> 101;
                  case 80 -> 249;
                  case 81 -> 42;
                  case 82 -> 152;
                  case 83 -> 6;
                  case 84 -> 186;
                  case 85 -> 254;
                  case 86 -> 28;
                  case 87 -> 182;
                  case 88 -> 148;
                  case 89 -> 187;
                  case 90 -> 115;
                  case 91 -> 95;
                  case 92 -> 255;
                  case 93 -> 170;
                  case 94 -> 149;
                  case 95 -> 131;
                  case 96 -> 41;
                  case 97 -> 195;
                  case 98 -> 253;
                  case 99 -> 18;
                  case 100 -> 78;
                  case 101 -> 194;
                  case 102 -> 114;
                  case 103 -> 158;
                  case 104 -> 90;
                  case 105 -> 169;
                  case 106 -> 142;
                  case 107 -> 212;
                  case 108 -> 111;
                  case 109 -> 83;
                  case 110 -> 204;
                  case 111 -> 26;
                  case 112 -> 21;
                  case 113 -> 73;
                  case 114 -> 218;
                  case 115 -> 138;
                  case 116 -> 93;
                  case 117 -> 203;
                  case 118 -> 55;
                  case 119 -> 132;
                  case 120 -> 215;
                  case 121 -> 236;
                  case 122 -> 252;
                  case 123 -> 185;
                  case 124 -> 85;
                  case 125 -> 178;
                  case 126 -> 14;
                  case 127 -> 94;
                  case 128 -> 31;
                  case 129 -> 177;
                  case 130 -> 105;
                  case 131 -> 20;
                  case 132 -> 122;
                  case 133 -> 29;
                  case 134 -> 33;
                  case 135 -> 11;
                  case 136 -> 231;
                  case 137 -> 67;
                  case 138 -> 50;
                  case 139 -> 181;
                  case 140 -> 133;
                  case 141 -> 89;
                  case 142 -> 32;
                  case 143 -> 99;
                  case 144 -> 124;
                  case 145 -> 235;
                  case 146 -> 74;
                  case 147 -> 107;
                  case 148 -> 120;
                  case 149 -> 4;
                  case 150 -> 22;
                  case 151 -> 45;
                  case 152 -> 163;
                  case 153 -> 112;
                  case 154 -> 193;
                  case 155 -> 57;
                  case 156 -> 27;
                  case 157 -> 16;
                  case 158 -> 61;
                  case 159 -> 160;
                  case 160 -> 175;
                  case 161 -> 139;
                  case 162 -> 39;
                  case 163 -> 7;
                  case 164 -> 76;
                  case 165 -> 250;
                  case 166 -> 86;
                  case 167 -> 125;
                  case 168 -> 136;
                  case 169 -> 157;
                  case 170 -> 184;
                  case 171 -> 71;
                  case 172 -> 150;
                  case 173 -> 172;
                  case 174 -> 103;
                  case 175 -> 174;
                  case 176 -> 116;
                  case 177 -> 202;
                  case 178 -> 2;
                  case 179 -> 206;
                  case 180 -> 123;
                  case 181 -> 129;
                  case 182 -> 198;
                  case 183 -> 98;
                  case 184 -> 77;
                  case 185 -> 247;
                  case 186 -> 179;
                  case 187 -> 183;
                  case 188 -> 141;
                  case 189 -> 37;
                  case 190 -> 145;
                  case 191 -> 210;
                  case 192 -> 199;
                  case 193 -> 92;
                  case 194 -> 143;
                  case 195 -> 34;
                  case 196 -> 147;
                  case 197 -> 75;
                  case 198 -> 238;
                  case 199 -> 79;
                  case 200 -> 165;
                  case 201 -> 154;
                  case 202 -> 224;
                  case 203 -> 233;
                  case 204 -> 88;
                  case 205 -> 246;
                  case 206 -> 227;
                  case 207 -> 38;
                  case 208 -> 244;
                  case 209 -> 223;
                  case 210 -> 118;
                  case 211 -> 164;
                  case 212 -> 130;
                  case 213 -> 106;
                  case 214 -> 108;
                  case 215 -> 1;
                  case 216 -> 156;
                  case 217 -> 209;
                  case 218 -> 13;
                  case 219 -> 56;
                  case 220 -> 58;
                  case 221 -> 230;
                  case 222 -> 221;
                  case 223 -> 10;
                  case 224 -> 208;
                  case 225 -> 15;
                  case 226 -> 207;
                  case 227 -> 80;
                  case 228 -> 140;
                  case 229 -> 222;
                  case 230 -> 180;
                  case 231 -> 36;
                  case 232 -> 197;
                  case 233 -> 53;
                  case 234 -> 68;
                  case 235 -> 35;
                  case 236 -> 242;
                  case 237 -> 19;
                  case 238 -> 110;
                  case 239 -> 226;
                  case 240 -> 245;
                  case 241 -> 189;
                  case 242 -> 66;
                  case 243 -> 97;
                  case 244 -> 240;
                  case 245 -> 251;
                  case 246 -> 196;
                  case 247 -> 217;
                  case 248 -> 241;
                  case 249 -> 121;
                  case 250 -> 62;
                  case 251 -> 102;
                  case 252 -> 213;
                  case 253 -> 82;
                  case 254 -> 9;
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
                   var10002 = var3[var7];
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
         public static final class IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI {
            public static int[] IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl;

            static {
               int[] var0 = new int[llIIlllIlIIlllIIllIlIlIIIlIIllIlllIllIlIllIIllIlIllIIIlllIlIllllIIIIIlIIlllIlIIlIlIII.IIIIIIIIlIIIIIlIlllIllllIllllIlIlllIIllIIlllIIIlIIIlllIlIlIlIIlllIIlllIIIIIlIIIlIIllI.a().length];
               try {
                  var0[llIIlllIlIIlllIIllIlIlIIIlIIllIlllIllIlIllIIllIlIllIIIlllIlIllllIIIIIlIIlllIlIIlIlIII.IIIIIIIIlIIIIIlIlllIllllIllllIlIlllIIllIIlllIIIlIIIlllIlIlIlIIlllIIlllIIIIIlIIIlIIllI.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl.ordinal()] = 1;
               } catch (NoSuchFieldError ignored) {
               }
               try {
                  var0[llIIlllIlIIlllIIllIlIlIIIlIIllIlllIllIlIllIIllIlIllIIIlllIlIllllIIIIIlIIlllIlIIlIlIII.IIIIIIIIlIIIIIlIlllIllllIllllIlIlllIIllIIlllIIIlIIIlllIlIlIlIIlllIIlllIIIIIlIIIlIIllI.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII.ordinal()] = 2;
               } catch (NoSuchFieldError ignored) {
               }
               try {
                  var0[llIIlllIlIIlllIIllIlIlIIIlIIllIlllIllIlIllIIllIlIllIIIlllIlIllllIIIIIlIIlllIlIIlIlIII.IIIIIIIIlIIIIIlIlllIllllIllllIlIlllIIllIIlllIIIlIIIlllIlIlIlIIlllIIlllIIIIIlIIIlIIllI.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.ordinal()] = 3;
               } catch (NoSuchFieldError ignored) {
               }
               IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl = var0;
            }
         }
      }
   }
   // ===== PX-FIX begin: convention (b) nested-inline recovery (agent B2) =====

   public static final class IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI {
      public static int[] IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl;

      static {
         int[] var0 = new int[llIIlllIlIIlllIIllIlIlIIIlIIllIlllIllIlIllIIllIlIllIIIlllIlIllllIIIIIlIIlllIlIIlIlIII.IIIIIIIIlIIIIIlIlllIllllIllllIlIlllIIllIIlllIIIlIIIlllIlIlIlIIlllIIlllIIIIIlIIIlIIllI.a().length];
         try {
            var0[llIIlllIlIIlllIIllIlIlIIIlIIllIlllIllIlIllIIllIlIllIIIlllIlIllllIIIIIlIIlllIlIIlIlIII.IIIIIIIIlIIIIIlIlllIllllIllllIlIlllIIllIIlllIIIlIIIlllIlIlIlIIlllIIlllIIIIIlIIIlIIllI.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl.ordinal()] = 1;
         } catch (NoSuchFieldError ignored) {
         }
         try {
            var0[llIIlllIlIIlllIIllIlIlIIIlIIllIlllIllIlIllIIllIlIllIIIlllIlIllllIIIIIlIIlllIlIIlIlIII.IIIIIIIIlIIIIIlIlllIllllIllllIlIlllIIllIIlllIIIlIIIlllIlIlIlIIlllIIlllIIIIIlIIIlIIllI.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII.ordinal()] = 2;
         } catch (NoSuchFieldError ignored) {
         }
         try {
            var0[llIIlllIlIIlllIIllIlIlIIIlIIllIlllIllIlIllIIllIlIllIIIlllIlIllllIIIIIlIIlllIlIIlIlIII.IIIIIIIIlIIIIIlIlllIllllIllllIlIlllIIllIIlllIIIlIIIlllIlIlIlIIlllIIlllIIIIIlIIIlIIllI.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.ordinal()] = 3;
         } catch (NoSuchFieldError ignored) {
         }
         IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl = var0;
      }
   }

   public static final class drawInfoHud$llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll {
      private final String IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl;
      private final String lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII;
      private static String[] a;
      private static String[] b;

      public drawInfoHud$llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll(String var1, String var2) {
         Intrinsics.checkNotNullParameter(var1, "icon");
         Intrinsics.checkNotNullParameter(var2, "label");
         this.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl = var1;
         this.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII = var2;
      }

      public final String a() {
         return this.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl;
      }

      public final String b() {
         return this.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII;
      }

      public final String c() {
         return this.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl;
      }

      public final String d() {
         return this.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII;
      }

      public final drawInfoHud$llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll a(String var1, String var2) {
         Intrinsics.checkNotNullParameter(var1, "icon");
         Intrinsics.checkNotNullParameter(var2, "label");
         return new drawInfoHud$llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll(var1, var2);
      }

      public static drawInfoHud$llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll a(drawInfoHud$llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll var0, String var1, String var2, int var3, Object var4) {
         int var5 = llIlIlIllIIIllllIIIlIIlIlIIlIIllIllIlIlIIlIlIlIIlllIlIIlIllIIllIIIIlIIIllIIIllllllIII.k();
         int bit = var3 & 1;
         if (var5 == 0) {
            if (bit != 0) {
               var1 = var0.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl;
            }
            bit = var3 & 2;
         }
         if (bit != 0) {
            var2 = var0.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII;
         }

         return var0.a(var1, var2);
      }

      public String toString() {
         return "Ctrl(icon=" + this.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl + ", label=" + this.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII + ")";
      }

      public int hashCode() {
         return this.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.hashCode() * 31 + this.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII.hashCode();
      }

      public boolean equals(Object var0) {
         int flag = llIlIlIllIIIllllIIIlIIlIlIIlIIllIllIlIlIIlIlIlIIlllIlIIlIllIIllIIIIlIIIllIIIllllllIII.j();
         if (flag == 0) {
            return Intrinsics.areEqual(this.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl, this.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl);
         }
         if (this == var0) {
            return true;
         }
         return var0 instanceof drawInfoHud$llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll var1
            && Intrinsics.areEqual(this.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl, var1.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl)
            && Intrinsics.areEqual(this.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII, var1.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII);
      }

      static {
         a = new String[]{"", "", "", "", "", ""}; // PX-FIX: obfuscated string table not reconstructed
         b = new String[6];
      }

      private static String a(int var0, int var1) { char var10002 = '\0'; // PX-FIX hoist
        
         int var2 = (var0 ^ -11729) & 65535;
         if (b[var2] == null) {
            char[] var3 = a[var2].toCharArray();

            short var4 = switch (var3[0] & 0xFF) {
               case 0 -> 162;
               case 1 -> 82;
               case 2 -> 61;
               case 3 -> 210;
               case 4 -> 83;
               case 5 -> 255;
               case 6 -> 45;
               case 7 -> 141;
               case 8 -> 243;
               case 9 -> 67;
               case 10 -> 6;
               case 11 -> 178;
               case 12 -> 120;
               case 13 -> 216;
               case 14 -> 24;
               case 15 -> 134;
               case 16 -> 155;
               case 17 -> 80;
               case 18 -> 149;
               case 19 -> 104;
               case 20 -> 197;
               case 21 -> 31;
               case 22 -> 223;
               case 23 -> 47;
               case 24 -> 62;
               case 25 -> 32;
               case 26 -> 19;
               case 27 -> 70;
               case 28 -> 37;
               case 29 -> 55;
               case 30 -> 129;
               case 31 -> 242;
               case 32 -> 42;
               case 33 -> 44;
               case 34 -> 98;
               case 35 -> 109;
               case 36 -> 7;
               case 37 -> 26;
               case 38 -> 103;
               case 39 -> 41;
               case 40 -> 90;
               case 41 -> 20;
               case 42 -> 170;
               case 43 -> 235;
               case 44 -> 193;
               case 45 -> 2;
               case 46 -> 113;
               case 47 -> 138;
               case 48 -> 233;
               case 49 -> 225;
               case 50 -> 14;
               case 51 -> 126;
               case 52 -> 23;
               case 53 -> 190;
               case 54 -> 63;
               case 55 -> 64;
               case 56 -> 38;
               case 57 -> 135;
               case 58 -> 211;
               case 59 -> 213;
               case 60 -> 232;
               case 61 -> 10;
               case 62 -> 175;
               case 63 -> 203;
               case 64 -> 49;
               case 65 -> 71;
               case 66 -> 51;
               case 67 -> 59;
               case 68 -> 43;
               case 69 -> 119;
               case 70 -> 112;
               case 71 -> 146;
               case 72 -> 218;
               case 73 -> 139;
               case 74 -> 97;
               case 75 -> 58;
               case 76 -> 237;
               case 77 -> 108;
               case 78 -> 144;
               case 79 -> 187;
               case 80 -> 221;
               case 81 -> 202;
               case 82 -> 18;
               case 83 -> 30;
               case 84 -> 169;
               case 85 -> 76;
               case 86 -> 117;
               case 87 -> 74;
               case 88 -> 157;
               case 89 -> 15;
               case 90 -> 12;
               case 91 -> 214;
               case 92 -> 17;
               case 93 -> 127;
               case 94 -> 99;
               case 95 -> 78;
               case 96 -> 160;
               case 97 -> 228;
               case 98 -> 105;
               case 99 -> 140;
               case 100 -> 93;
               case 101 -> 229;
               case 102 -> 201;
               case 103 -> 154;
               case 104 -> 81;
               case 105 -> 219;
               case 106 -> 35;
               case 107 -> 116;
               case 108 -> 111;
               case 109 -> 53;
               case 110 -> 159;
               case 111 -> 246;
               case 112 -> 147;
               case 113 -> 177;
               case 114 -> 240;
               case 115 -> 156;
               case 116 -> 215;
               case 117 -> 25;
               case 118 -> 48;
               case 119 -> 239;
               case 120 -> 148;
               case 121 -> 150;
               case 122 -> 106;
               case 123 -> 96;
               case 124 -> 179;
               case 125 -> 9;
               case 126 -> 28;
               case 127 -> 247;
               case 128 -> 1;
               case 129 -> 249;
               case 130 -> 238;
               case 131 -> 250;
               case 132 -> 73;
               case 133 -> 183;
               case 134 -> 254;
               case 135 -> 195;
               case 136 -> 87;
               case 137 -> 234;
               case 138 -> 176;
               case 139 -> 50;
               case 140 -> 166;
               case 141 -> 174;
               case 142 -> 69;
               case 143 -> 142;
               case 144 -> 244;
               case 145 -> 209;
               case 146 -> 92;
               case 147 -> 118;
               case 148 -> 4;
               case 149 -> 205;
               case 150 -> 222;
               case 151 -> 185;
               case 152 -> 21;
               case 153 -> 110;
               case 154 -> 52;
               case 155 -> 153;
               case 156 -> 189;
               case 157 -> 66;
               case 158 -> 212;
               case 159 -> 151;
               case 160 -> 65;
               case 161 -> 75;
               case 162 -> 13;
               case 163 -> 198;
               case 164 -> 200;
               case 165 -> 95;
               case 166 -> 226;
               case 167 -> 132;
               case 168 -> 231;
               case 169 -> 101;
               case 170 -> 165;
               case 171 -> 158;
               case 172 -> 184;
               case 173 -> 173;
               case 174 -> 33;
               case 175 -> 121;
               case 176 -> 34;
               case 177 -> 85;
               case 178 -> 27;
               case 179 -> 115;
               case 180 -> 236;
               case 181 -> 182;
               case 182 -> 94;
               case 183 -> 194;
               case 184 -> 145;
               case 185 -> 84;
               case 186 -> 46;
               case 187 -> 5;
               case 188 -> 143;
               case 189 -> 77;
               case 190 -> 114;
               case 191 -> 188;
               case 192 -> 206;
               case 193 -> 0;
               case 194 -> 245;
               case 195 -> 136;
               case 196 -> 79;
               case 197 -> 252;
               case 198 -> 137;
               case 199 -> 16;
               case 200 -> 207;
               case 201 -> 199;
               case 202 -> 251;
               case 203 -> 224;
               case 204 -> 163;
               case 205 -> 88;
               case 206 -> 107;
               case 207 -> 8;
               case 208 -> 164;
               case 209 -> 227;
               case 210 -> 128;
               case 211 -> 57;
               case 212 -> 241;
               case 213 -> 86;
               case 214 -> 130;
               case 215 -> 171;
               case 216 -> 196;
               case 217 -> 208;
               case 218 -> 204;
               case 219 -> 40;
               case 220 -> 91;
               case 221 -> 22;
               case 222 -> 60;
               case 223 -> 102;
               case 224 -> 39;
               case 225 -> 131;
               case 226 -> 89;
               case 227 -> 192;
               case 228 -> 54;
               case 229 -> 186;
               case 230 -> 220;
               case 231 -> 191;
               case 232 -> 100;
               case 233 -> 133;
               case 234 -> 230;
               case 235 -> 152;
               case 236 -> 217;
               case 237 -> 56;
               case 238 -> 248;
               case 239 -> 161;
               case 240 -> 125;
               case 241 -> 72;
               case 242 -> 3;
               case 243 -> 167;
               case 244 -> 180;
               case 245 -> 253;
               case 246 -> 124;
               case 247 -> 68;
               case 248 -> 122;
               case 249 -> 181;
               case 250 -> 36;
               case 251 -> 11;
               case 252 -> 29;
               case 253 -> 123;
               case 254 -> 168;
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
                var10002 = var3[var7];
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
   }

   public static void a(llIlIlIllIIIllllIIIlIIlIlIIlIIllIllIlIlIIlIlIlIIlllIlIIlIllIIllIIIIlIIIllIIIllllllIII var0, int var1, int var2, Object var3) {
      int var4 = k();
      if (var4 != 0) {
         var1 = var2 & 1;
      } else if ((var2 & 1) != 0) {
         var1 = 1;
      }

      var0.a(var1);
   }
   static void a(llIlIlIllIIIllllIIIlIIlIlIIlIIllIllIlIlIIlIlIlIIlllIlIIlIllIIllIIIIlIIIllIIIllllllIII var0, String var1, me.octo.client.utils.IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll var2, int var3, Object var4) {
      if ((var3 & 2) != 0) {
         var2 = me.octo.client.utils.IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII;
      }

      var0.a(var1, var2);
   }
   public static void a(llIlIlIllIIIllllIIIlIIlIlIIlIIllIllIlIlIIlIlIlIIlllIlIIlIllIIllIIIIlIIIllIIIllllllIII var0, BlockPos var1, me.octo.client.IlIllIIllIIIlllIlIIlIlIIIIIIlIIlIIlllIIIlIllIllllIlIIlIIlllIIIllIllIllIIlIIIlllllIllI var2, int var3, int var4, Object var5) {
      int var6 = j();
      if (var6 == 0) {
         var3 = var4 & 4;
      } else if ((var4 & 4) != 0) {
         var3 = -1;
      }

      var0.a(var1, var2, var3);
   }

   // ===== PX-FIX end: convention (b) nested-inline recovery (agent B2) =====
}
