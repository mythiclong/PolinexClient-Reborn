package me.octo.client;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.CollectionsKt;
import kotlin.io.FilesKt;
import kotlin.io.path.PathsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class llIlIIllIIlllIlIllIIllIllIIIIlIIlIIlIIIIIllIlIlllllIIIllIIllIIlIlIllIlIllIIlIlIIIIIlI {
   @NotNull
   private final String IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl;
   @NotNull
   private final Lazy lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII;
   private static String[] a;
   private static String[] b;

   public llIlIIllIIlllIlIllIIllIllIIIIlIIlIIlIIIIIllIlIlllllIIIllIIllIIlIlIllIlIllIIlIlIIIIIlI(@NotNull String var1) {
      short var10001 = -2108;
      short var10002 = 19611;
      Intrinsics.checkNotNullParameter(var1, "parentFolderName");
      super();
      this.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl = var1;
      this.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII = LazyKt.lazy(
         () -> a(this)
      );
   }

   @NotNull
   public final String a() {
      return this.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl;
   }

   @NotNull
   public final Path b() {
      Lazy var1 = this.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII;
      return (Path)var1.getValue();
   }

   @Nullable
   public final IIlllIIIIlIIlIIlIIIIllllIlIIlllIIIllllIIIllIlIIlIIllIIIllIlIlllIlllllIlIlIlIIIlllllll a(@NotNull String fileName) {
      boolean alternate = llIIlllIlIIlllIIllIlIlIIIlIIllIlllIllIlIllIIllIlIllIIIlllIlIllllIIIIIlIIlllIlIIlIlIII.R();
      Intrinsics.checkNotNullParameter(fileName, "fileName");
      Path path = lIlIIIlIIIIIlIllIIllllIllIIIlIllllllIIIlIlIlllIIIIlIIIIIlIlIIIIlIIlIIlIllIlIIlIIlIlIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.a(this.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl, fileName);
      if (!alternate && !Files.exists(path)) return null;
      try {
         me.octo.client.utils.llllllIIIllllIIlllIIIlIlIIlIIIIlIIllllIlllIllIIIIllIIIlllIIlllIlIllllllIlIlllllllIIII reader = me.octo.client.utils.llllllIIIllllIIlllIIIlIlIIlIIIIlIIllllIlllIllIIIIllIIIlllIIlllIlIllllllIlIlllllllIIII.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl;
         File file = path.toFile();
         Intrinsics.checkNotNullExpressionValue(file, "toFile(...)");
         String contents = FilesKt.readText(file, kotlin.text.Charsets.UTF_8);
         return me.octo.client.utils.llllllIIIllllIIlllIIIlIlIIlIIIIlIIllllIlllIllIIIIllIIIlllIIlllIlIllllllIlIlllllllIIII.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII.fromJson(contents, IIlllIIIIlIIlIIlIIIIllllIlIIlllIIIllllIIIllIlIIlIIllIIIllIlIlllIlllllIlIlIlIIIlllllll.class);
      } catch (Exception failure) {
         return null;
      }
   }

   @Nullable
   public final IIlllIIIIlIIlIIlIIIIllllIlIIlllIIIllllIIIllIlIIlIIllIIIllIlIlllIlllllIlIlIlIIIlllllll a(@NotNull String folderName, @NotNull String fileName) {
      Intrinsics.checkNotNullParameter(folderName, "folderName");
      Intrinsics.checkNotNullParameter(fileName, "fileName");
      boolean alternate = llIIlllIlIIlllIIllIlIlIIIlIIllIlllIllIlIllIIllIlIllIIIlllIlIllllIIIIIlIIlllIlIIlIlIII.R();
      Path path = lIlIIIlIIIIIlIllIIllllIllIIIlIllllllIIIlIlIlllIIIIlIIIIIlIlIIIIlIIlIIlIllIlIIlIIlIlIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.a(this.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl, folderName, fileName);
      if (!alternate && !Files.exists(path)) return null;
      try {
         me.octo.client.utils.llllllIIIllllIIlllIIIlIlIIlIIIIlIIllllIlllIllIIIIllIIIlllIIlllIlIllllllIlIlllllllIIII reader = me.octo.client.utils.llllllIIIllllIIlllIIIlIlIIlIIIIlIIllllIlllIllIIIIllIIIlllIIlllIlIllllllIlIlllllllIIII.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl;
         File file = path.toFile();
         Intrinsics.checkNotNullExpressionValue(file, "toFile(...)");
         String contents = FilesKt.readText(file, kotlin.text.Charsets.UTF_8);
         return me.octo.client.utils.llllllIIIllllIIlllIIIlIlIIlIIIIlIIllllIlllIllIIIIllIIIlllIIlllIlIllllllIlIlllllllIIII.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII.fromJson(contents, IIlllIIIIlIIlIIlIIIIllllIlIIlllIIIllllIIIllIlIIlIIllIIIllIlIlllIlllllIlIlIlIIIlllllll.class);
      } catch (Exception failure) {
         return null;
      }
   }

   @Nullable
   public final IIlllIIIIlIIlIIlIIIIllllIlIIlllIIIllllIIIllIlIIlIIllIIIllIlIlllIlllllIlIlIlIIIlllllll a(@NotNull String folderName, @NotNull String subFolderName, @NotNull String fileName) {
      boolean active = llIIlllIlIIlllIIllIlIlIIIlIIllIlllIllIlIllIIllIlIllIIIlllIlIllllIIIIIlIIlllIlIIlIlIII.Q();
      Intrinsics.checkNotNullParameter(folderName, "folderName");
      Intrinsics.checkNotNullParameter(subFolderName, "subFolderName");
      Intrinsics.checkNotNullParameter(fileName, "fileName");
      Path path = lIlIIIlIIIIIlIllIIllllIllIIIlIllllllIIIlIlIlllIIIIlIIIIIlIlIIIIlIIlIIlIllIlIIlIIlIlIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.a(this.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl, folderName, subFolderName, fileName);
      if (active && !Files.exists(path)) return null;
      try {
         me.octo.client.utils.llllllIIIllllIIlllIIIlIlIIlIIIIlIIllllIlllIllIIIIllIIIlllIIlllIlIllllllIlIlllllllIIII reader = me.octo.client.utils.llllllIIIllllIIlllIIIlIlIIlIIIIlIIllllIlllIllIIIIllIIIlllIIlllIlIllllllIlIlllllllIIII.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl;
         File file = path.toFile();
         Intrinsics.checkNotNullExpressionValue(file, "toFile(...)");
         String contents = FilesKt.readText(file, kotlin.text.Charsets.UTF_8);
         return me.octo.client.utils.llllllIIIllllIIlllIIIlIlIIlIIIIlIIllllIlllIllIIIIllIIIlllIIlllIlIllllllIlIlllllllIIII.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII.fromJson(contents, IIlllIIIIlIIlIIlIIIIllllIlIIlllIIIllllIIIllIlIIlIIllIIIllIlIlllIlllllIlIlIlIIIlllllll.class);
      } catch (Exception failure) {
         return null;
      }
   }

   public final boolean a(@NotNull String fileName, @NotNull IIlllIIIIlIIlIIlIIIIllllIlIIlllIIIllllIIIllIlIIlIIllIIIllIlIlllIlllllIlIlIlIIIlllllll route) {
      Intrinsics.checkNotNullParameter(fileName, "fileName");
      boolean alternate = llIIlllIlIIlllIIllIlIlIIIlIIllIlllIllIlIllIIllIlIllIIIlllIlIllllIIIIIlIIlllIlIIlIlIII.R();
      Intrinsics.checkNotNullParameter(route, "route");
      Path path = lIlIIIlIIIIIlIllIIllllIllIIIlIllllllIIIlIlIlllIIIIlIIIIIlIlIIIIlIIlIIlIllIlIIlIIlIlIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.a(this.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl, fileName);
      try {
         if (!alternate) {
            Path parent = path.getParent();
            if (parent != null) {
               Path created = Files.createDirectories(parent);
               Intrinsics.checkNotNullExpressionValue(created, "createDirectories(...)");
            }
         }
         me.octo.client.utils.llllllIIIllllIIlllIIIlIlIIlIIIIlIIllllIlllIllIIIIllIIIlllIIlllIlIllllllIlIlllllllIIII writer = me.octo.client.utils.llllllIIIllllIIlllIIIlIlIIlIIIIlIIllllIlllIllIIIIllIIIlllIIlllIlIllllllIlIlllllllIIII.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl;
         File file = path.toFile();
         Intrinsics.checkNotNullExpressionValue(file, "toFile(...)");
         writer.b(route, file, true);
         return true;
      } catch (Exception failure) {
         return false;
      }
   }

   public final boolean a(@NotNull String folderName, @NotNull String fileName, @NotNull IIlllIIIIlIIlIIlIIIIllllIlIIlllIIIllllIIIllIlIIlIIllIIIllIlIlllIlllllIlIlIlIIIlllllll route) {
      Intrinsics.checkNotNullParameter(folderName, "folderName");
      boolean active = llIIlllIlIIlllIIllIlIlIIIlIIllIlllIllIlIllIIllIlIllIIIlllIlIllllIIIIIlIIlllIlIIlIlIII.Q();
      Intrinsics.checkNotNullParameter(fileName, "fileName");
      Intrinsics.checkNotNullParameter(route, "route");
      Path path = lIlIIIlIIIIIlIllIIllllIllIIIlIllllllIIIlIlIlllIIIIlIIIIIlIlIIIIlIIlIIlIllIlIIlIIlIlIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.a(this.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl, folderName, fileName);
      try {
         if (active) {
            Path parent = path.getParent();
            if (parent != null) {
               Path created = Files.createDirectories(parent);
               Intrinsics.checkNotNullExpressionValue(created, "createDirectories(...)");
            }
         }
         me.octo.client.utils.llllllIIIllllIIlllIIIlIlIIlIIIIlIIllllIlllIllIIIIllIIIlllIIlllIlIllllllIlIlllllllIIII writer = me.octo.client.utils.llllllIIIllllIIlllIIIlIlIIlIIIIlIIllllIlllIllIIIIllIIIlllIIlllIlIllllllIlIlllllllIIII.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl;
         File file = path.toFile();
         Intrinsics.checkNotNullExpressionValue(file, "toFile(...)");
         writer.b(route, file, true);
         return true;
      } catch (Exception failure) {
         return false;
      }
   }

   public final boolean a(@NotNull String folderName, @NotNull String subFolderName, @NotNull String fileName, @NotNull IIlllIIIIlIIlIIlIIIIllllIlIIlllIIIllllIIIllIlIIlIIllIIIllIlIlllIlllllIlIlIlIIIlllllll route) {
      boolean alternate = llIIlllIlIIlllIIllIlIlIIIlIIllIlllIllIlIllIIllIlIllIIIlllIlIllllIIIIIlIIlllIlIIlIlIII.R();
      Intrinsics.checkNotNullParameter(folderName, "folderName");
      Intrinsics.checkNotNullParameter(subFolderName, "subFolderName");
      Intrinsics.checkNotNullParameter(fileName, "fileName");
      Intrinsics.checkNotNullParameter(route, "route");
      Path path = lIlIIIlIIIIIlIllIIllllIllIIIlIllllllIIIlIlIlllIIIIlIIIIIlIlIIIIlIIlIIlIllIlIIlIIlIlIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.a(this.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl, folderName, subFolderName, fileName);
      try {
         if (!alternate) {
            Path parent = path.getParent();
            if (parent != null) {
               Path created = Files.createDirectories(parent);
               Intrinsics.checkNotNullExpressionValue(created, "createDirectories(...)");
            }
         }
         me.octo.client.utils.llllllIIIllllIIlllIIIlIlIIlIIIIlIIllllIlllIllIIIIllIIIlllIIlllIlIllllllIlIlllllllIIII writer = me.octo.client.utils.llllllIIIllllIIlllIIIlIlIIlIIIIlIIllllIlllIllIIIIllIIIlllIIlllIlIllllllIlIlllllllIIII.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl;
         File file = path.toFile();
         Intrinsics.checkNotNullExpressionValue(file, "toFile(...)");
         writer.b(route, file, true);
         return true;
      } catch (Exception failure) {
         return false;
      }
   }

   public final boolean b(@NotNull String folderName) {
      boolean active = llIIlllIlIIlllIIllIlIlIIIlIIllIlllIllIlIllIIllIlIllIIIlllIlIllllIIIIIlIIlllIlIIlIlIII.Q();
      Intrinsics.checkNotNullParameter(folderName, "folderName");
      Path path = lIlIIIlIIIIIlIllIIllllIllIIIlIllllllIIIlIlIlllIIIIlIIIIIlIlIIIIlIIlIIlIllIlIIlIIlIlIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.b(this.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl, folderName);
      boolean exists = Files.exists(path);
      if (!active) return exists;
      if (exists) return false;
      try {
         Path created = Files.createDirectories(path);
         Intrinsics.checkNotNullExpressionValue(created, "createDirectories(...)");
         return true;
      } catch (Exception failure) {
         return false;
      }
   }

   public final boolean c(@NotNull String folderName) {
      boolean active = llIIlllIlIIlllIIllIlIlIIIlIIllIlllIllIlIllIIllIlIllIIIlllIlIllllIIIIIlIIlllIlIIlIlIII.Q();
      Intrinsics.checkNotNullParameter(folderName, "folderName");
      Path path = lIlIIIlIIIIIlIllIIllllIllIIIlIllllllIIIlIlIlllIIIIlIIIIIlIlIIIIlIIlIIlIllIlIIlIIlIlIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.b(this.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl, folderName);
      boolean exists = Files.exists(path);
      if (!active || !exists) return exists;
      try {
         File folder = path.toFile();
         Intrinsics.checkNotNullExpressionValue(folder, "toFile(...)");
         FilesKt.deleteRecursively(folder);
         return true;
      } catch (Exception failure) {
         return false;
      }
   }

   public final boolean d(@NotNull String fileName) {
      boolean active = llIIlllIlIIlllIIllIlIlIIIlIIllIlllIllIlIllIIllIlIllIIIlllIlIllllIIIIIlIIlllIlIIlIlIII.Q();
      Intrinsics.checkNotNullParameter(fileName, "fileName");
      Path path = lIlIIIlIIIIIlIllIIllllIllIIIlIllllllIIIlIlIlllIIIIlIIIIIlIlIIIIlIIlIIlIllIlIIlIIlIlIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.a(this.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl, fileName);
      try {
         if (active && !Files.exists(path)) return false;
         Files.delete(path);
         return true;
      } catch (Exception failure) {
         return false;
      }
   }

   public final boolean e(@NotNull String var1) {
      short var10001 = -2111;
      short var10002 = 19837;
      Intrinsics.checkNotNullParameter(var1, "fileName");
      Path var10000 = lIlIIIlIIIIIlIllIIllllIllIIIlIllllllIIIlIlIlllIIIIlIIIIIlIlIIIIlIIlIIlIllIlIIlIIlIlIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl
         .a(this.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl, var1);
      LinkOption[] var2 = new LinkOption[0];
      return Files.exists(var10000, Arrays.copyOf(var2, var2.length));
   }

   @NotNull
   public final List<String> c() {
      boolean active = llIIlllIlIIlllIIllIlIlIIIlIIllIlllIllIlIllIIllIlIllIIIlllIlIllllIIIIIlIIlllIlIIlIlIII.Q();
      try {
         List<Path> paths = PathsKt.listDirectoryEntries(this.b(), "*.json");
         List<String> names = new ArrayList<>(CollectionsKt.collectionSizeOrDefault(paths, 10));
         for (Path path : paths) {
            if (!active) break;
            names.add(PathsKt.getNameWithoutExtension(path));
         }
         return names;
      } catch (Exception failure) {
         return CollectionsKt.emptyList();
      }
   }

   @NotNull
   public final List<String> d() {
      boolean alternate = llIIlllIlIIlllIIllIlIlIIIlIIllIlllIllIlIllIIllIlIllIIIlllIlIllllIIIIIlIIlllIlIIlIlIII.R();
      try {
         List<Path> entries = PathsKt.listDirectoryEntries(this.b(), "*");
         List<Path> directories = new ArrayList<>();
         boolean reuseEntries = false;
         for (Path entry : entries) {
            boolean directory = Files.isDirectory(entry);
            if (alternate) {
               reuseEntries = true;
               break;
            }
            if (directory) directories.add(entry);
         }
         List<Path> paths = reuseEntries ? entries : directories;
         List<String> names = reuseEntries ? new ArrayList<>() : new ArrayList<>(CollectionsKt.collectionSizeOrDefault(paths, 10));
         for (Path path : paths) {
            if (alternate) break;
            names.add(PathsKt.getName(path));
         }
         return names;
      } catch (Exception failure) {
         return CollectionsKt.emptyList();
      }
   }

   private static final Path a(llIlIIllIIlllIlIllIIllIllIIIIlIIlIIlIIIIIllIlIlllllIIIllIIllIIlIlIllIlIllIIlIlIIIIIlI var0) {
      return lIlIIIlIIIIIlIllIIllllIllIIIlIllllllIIIlIlIlllIIIIlIIIIIlIlIIIIlIIlIIlIllIlIIlIIlIlIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl
         .a(var0.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl);
   }

   private static Exception a(Exception var0) {
      return var0;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static {
      char[] var20 = null; // PX-FIX
   pxClinit: {
      String[] var5 = new String[14];
      int var3 = 0;
      String var2 = ")]¥r\u0095\u0011àfæ¢\rÇ\u0002ÁâÜ{¨ò\u009f\u009f\u0091¼ß\n\u0007O`0-Y÷o\u0004\u0083\u0010´>ÜÐlb½ÀE¸\u0013( \u008d÷\u0089\u0006^b\u0088ëüË\u0005Ú>T\u000e\u0091\bª\u001fÕý°Ò)k\r\u0014¸»µ\u0093\u0091A¯¢46É+\u000b\u0015¤X@Lì\u0095c¡ïÉ\u000bvy4ûÁ\u009b$\u008d\u00972\u000f\u0005\u0089\u009d>zÜ\b\u0087£pj\u0004 ¿5";
      int var4 = ")]¥r\u0095\u0011àfæ¢\rÇ\u0002ÁâÜ{¨ò\u009f\u009f\u0091¼ß\n\u0007O`0-Y÷o\u0004\u0083\u0010´>ÜÐlb½ÀE¸\u0013( \u008d÷\u0089\u0006^b\u0088ëüË\u0005Ú>T\u000e\u0091\bª\u001fÕý°Ò)k\r\u0014¸»µ\u0093\u0091A¯¢46É+\u000b\u0015¤X@Lì\u0095c¡ïÉ\u000bvy4ûÁ\u009b$\u008d\u00972\u000f\u0005\u0089\u009d>zÜ\b\u0087£pj\u0004 ¿5"
         .length();
      char var1 = '\n';
      int var8 = -1;

      label52:
      while (true) {
         byte var10000 = 42;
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
                     case 0 -> 122;
                     case 1 -> 48;
                     case 2 -> 102;
                     case 3 -> 86;
                     case 4 -> 6;
                     case 5 -> 96;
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
                     b = new String[14];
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

                  var2 = "\u001dßÓÅ>\tðÄì£¡0Í\u0007\u0017õÏ<3\u001d*$\u0016¿y\u0087\u0011´\u0093¡\u0097ÆÉä}e®\u0002Àm\u009agÉ ¾";
                  var4 = "\u001dßÓÅ>\tðÄì£¡0Í\u0007\u0017õÏ<3\u001d*$\u0016¿y\u0087\u0011´\u0093¡\u0097ÆÉä}e®\u0002Àm\u009agÉ ¾".length();
                  var1 = 22;
                  var8 = -1;
            }

            var10000 = 17;
            var10001 = var2.substring(++var8, var8 + var1);
            var10002 = 0;
         }
      }
   }
}

   private static String a(int var0, int var1) {
      int var2 = (var0 ^ -2105) & 65535;
      if (b[var2] == null) {
         char[] var3 = a[var2].toCharArray();

         short var4 = switch (var3[0] & 0xFF) {
            case 0 -> 140;
            case 1 -> 1;
            case 2 -> 23;
            case 3 -> 153;
            case 4 -> 6;
            case 5 -> 228;
            case 6 -> 208;
            case 7 -> 222;
            case 8 -> 232;
            case 9 -> 171;
            case 10 -> 9;
            case 11 -> 197;
            case 12 -> 250;
            case 13 -> 93;
            case 14 -> 141;
            case 15 -> 216;
            case 16 -> 119;
            case 17 -> 182;
            case 18 -> 4;
            case 19 -> 253;
            case 20 -> 234;
            case 21 -> 27;
            case 22 -> 190;
            case 23 -> 188;
            case 24 -> 78;
            case 25 -> 73;
            case 26 -> 42;
            case 27 -> 173;
            case 28 -> 207;
            case 29 -> 68;
            case 30 -> 22;
            case 31 -> 46;
            case 32 -> 104;
            case 33 -> 35;
            case 34 -> 108;
            case 35 -> 61;
            case 36 -> 166;
            case 37 -> 155;
            case 38 -> 14;
            case 39 -> 224;
            case 40 -> 239;
            case 41 -> 64;
            case 42 -> 123;
            case 43 -> 219;
            case 44 -> 114;
            case 45 -> 244;
            case 46 -> 89;
            case 47 -> 30;
            case 48 -> 151;
            case 49 -> 81;
            case 50 -> 152;
            case 51 -> 235;
            case 52 -> 221;
            case 53 -> 94;
            case 54 -> 144;
            case 55 -> 33;
            case 56 -> 249;
            case 57 -> 18;
            case 58 -> 160;
            case 59 -> 227;
            case 60 -> 174;
            case 61 -> 67;
            case 62 -> 44;
            case 63 -> 101;
            case 64 -> 88;
            case 65 -> 126;
            case 66 -> 159;
            case 67 -> 55;
            case 68 -> 215;
            case 69 -> 98;
            case 70 -> 109;
            case 71 -> 203;
            case 72 -> 131;
            case 73 -> 13;
            case 74 -> 2;
            case 75 -> 111;
            case 76 -> 84;
            case 77 -> 74;
            case 78 -> 147;
            case 79 -> 252;
            case 80 -> 138;
            case 81 -> 199;
            case 82 -> 15;
            case 83 -> 34;
            case 84 -> 185;
            case 85 -> 51;
            case 86 -> 238;
            case 87 -> 58;
            case 88 -> 240;
            case 89 -> 107;
            case 90 -> 176;
            case 91 -> 106;
            case 92 -> 248;
            case 93 -> 181;
            case 94 -> 91;
            case 95 -> 180;
            case 96 -> 127;
            case 97 -> 85;
            case 98 -> 214;
            case 99 -> 241;
            case 100 -> 202;
            case 101 -> 149;
            case 102 -> 105;
            case 103 -> 45;
            case 104 -> 130;
            case 105 -> 218;
            case 106 -> 11;
            case 107 -> 220;
            case 108 -> 212;
            case 109 -> 162;
            case 110 -> 247;
            case 111 -> 59;
            case 112 -> 16;
            case 113 -> 242;
            case 114 -> 243;
            case 115 -> 209;
            case 116 -> 37;
            case 117 -> 52;
            case 118 -> 237;
            case 119 -> 69;
            case 120 -> 21;
            case 121 -> 110;
            case 122 -> 112;
            case 123 -> 53;
            case 124 -> 223;
            case 125 -> 79;
            case 126 -> 56;
            case 127 -> 217;
            case 128 -> 164;
            case 129 -> 31;
            case 130 -> 254;
            case 131 -> 255;
            case 132 -> 29;
            case 133 -> 128;
            case 134 -> 47;
            case 135 -> 170;
            case 136 -> 28;
            case 137 -> 115;
            case 138 -> 179;
            case 139 -> 161;
            case 140 -> 49;
            case 141 -> 76;
            case 142 -> 122;
            case 143 -> 229;
            case 144 -> 99;
            case 145 -> 19;
            case 146 -> 137;
            case 147 -> 210;
            case 148 -> 175;
            case 149 -> 71;
            case 150 -> 139;
            case 151 -> 143;
            case 152 -> 50;
            case 153 -> 0;
            case 154 -> 158;
            case 155 -> 136;
            case 156 -> 205;
            case 157 -> 77;
            case 158 -> 195;
            case 159 -> 230;
            case 160 -> 95;
            case 161 -> 125;
            case 162 -> 206;
            case 163 -> 36;
            case 164 -> 118;
            case 165 -> 54;
            case 166 -> 236;
            case 167 -> 129;
            case 168 -> 102;
            case 169 -> 245;
            case 170 -> 8;
            case 171 -> 57;
            case 172 -> 39;
            case 173 -> 48;
            case 174 -> 3;
            case 175 -> 142;
            case 176 -> 145;
            case 177 -> 87;
            case 178 -> 189;
            case 179 -> 233;
            case 180 -> 148;
            case 181 -> 5;
            case 182 -> 124;
            case 183 -> 100;
            case 184 -> 113;
            case 185 -> 103;
            case 186 -> 60;
            case 187 -> 10;
            case 188 -> 70;
            case 189 -> 187;
            case 190 -> 90;
            case 191 -> 177;
            case 192 -> 213;
            case 193 -> 97;
            case 194 -> 204;
            case 195 -> 196;
            case 196 -> 183;
            case 197 -> 200;
            case 198 -> 193;
            case 199 -> 157;
            case 200 -> 211;
            case 201 -> 184;
            case 202 -> 62;
            case 203 -> 66;
            case 204 -> 72;
            case 205 -> 12;
            case 206 -> 186;
            case 207 -> 192;
            case 208 -> 201;
            case 209 -> 168;
            case 210 -> 154;
            case 211 -> 167;
            case 212 -> 194;
            case 213 -> 25;
            case 214 -> 117;
            case 215 -> 116;
            case 216 -> 246;
            case 217 -> 133;
            case 218 -> 135;
            case 219 -> 20;
            case 220 -> 43;
            case 221 -> 120;
            case 222 -> 65;
            case 223 -> 80;
            case 224 -> 191;
            case 225 -> 251;
            case 226 -> 169;
            case 227 -> 41;
            case 228 -> 7;
            case 229 -> 92;
            case 230 -> 24;
            case 231 -> 231;
            case 232 -> 172;
            case 233 -> 150;
            case 234 -> 96;
            case 235 -> 146;
            case 236 -> 82;
            case 237 -> 198;
            case 238 -> 121;
            case 239 -> 134;
            case 240 -> 132;
            case 241 -> 32;
            case 242 -> 156;
            case 243 -> 86;
            case 244 -> 40;
            case 245 -> 26;
            case 246 -> 17;
            case 247 -> 83;
            case 248 -> 75;
            case 249 -> 165;
            case 250 -> 225;
            case 251 -> 38;
            case 252 -> 163;
            case 253 -> 63;
            case 254 -> 226;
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
}
