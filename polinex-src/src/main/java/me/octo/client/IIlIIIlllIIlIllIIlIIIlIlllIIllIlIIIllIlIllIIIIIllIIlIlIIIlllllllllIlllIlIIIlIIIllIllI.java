package me.octo.client;

import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class IIlIIIlllIIlIllIIlIIIlIlllIIllIlIIIllIlIllIIIIIllIIlIlIIIlllllllllIlllIlIIIlIIIllIllI
   implements lIllIllIIlIIlllIIIIIlIIlIlIIIIlIIlIllIIIIIIIIIlIIIIlIIlIlllIIIIIlIIIlIIIIIllIllIlIIIl {
   @NotNull
   private final HashMap<IIlIIIlllIIlIllIIlIIIlIlllIIllIlIIIllIlIllIIIIIllIIlIlIIIlllllllllIlllIlIIIlIIIllIllI.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll, LinkedHashSet<IIlIIIlllIIlIllIIlIIIlIlllIIllIlIIIllIlIllIIIIIllIIlIlIIIlllllllllIlllIlIIIlIIIllIllI.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI>> IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl = new HashMap<>();
   private static String[] lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII;
   private static String[] b;
   private static String[] c;

   @NotNull
   @Override
   public IllIIIIIIIlIIlIIIIlIllIIIIlIlIlIlIIIlllllIIllIIIIlIIlIIlIIIlllIlIIIIllIIlIlllllllIIlI a() {
      IllIIIIIIIlIIlIIIIlIllIIIIlIlIlIlIIIlllllIIllIIIIlIIlIIlIIIlllIlIIIIllIIlIlllllllIIlI.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll var10000 = IllIIIIIIIlIIlIIIIlIllIIIIlIlIlIlIIIlllllIIllIIIIlIIlIIlIIIlllIlIIIIllIIlIlllllllIIlI.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl
         .a();
      short var10001 = -10782;
      short var10002 = -19465;
      var10002 = -10781;
      short var10003 = -11800;
      return var10000.a("generate-cache", "Generate world cache for pathfinding")
         .a((Function1<llIllIllIlllllIIlIlllIlIllIllIIlllllIlIlIIlIIlllIlIIlIllIlIIIIIIlllIlIIllIIlIIllllIII, Unit>)context -> a(this, context))
         .a();
   }

   private final void b() {
      String[] guard = c();
      File root = new File(llIllIIllIlIlIIIIllllIlIIIlIllllIlIIIIIIlIllIIIIIllIIlllIIlIlIlIIlllIIIIIIIllIIllIIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.a(), IIIllIlIIllIIlIlllIIIIlllllIllIlIIIIlIIIlIlIIIlIllIllIIlIIllIIIIllIIlIllIlIIllIllIIll.lllIlIIIIIllIIIIlllIlllIIIlllIllllIIIlIIlIlIIlllIIIIIlIllIlIlIlllIlIIlllIIlIlIIlllIlI.a());
      if (guard != null && !root.exists()) {
         return;
      }

      File[] directories = root.listFiles((java.io.FileFilter)IIlIIIlllIIlIllIIlIIIlIlllIIllIlIIIllIlIllIIIIIllIIlIlIIIlllllllllIlllIlIIIlIIIllIllI::a);
      List<String> regions;
      if (directories == null && guard != null) {
         regions = CollectionsKt.emptyList();
      } else {
         regions = new ArrayList<>(directories.length);
         for (File directory : directories) {
            if (guard == null) {
               break;
            }
            regions.add(directory.getName());
         }
      }

      this.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.clear();
      try {
         for (String region : regions) {
            File directory = new File(root, region);
            File[] files = directory.listFiles(IIlIIIlllIIlIllIIlIIIlIlllIIllIlIIIllIlIllIIIIIllIIlIlIIIlllllllllIlllIlIIIlIIIllIllI::b);
            if (files == null) {
               continue;
            }
            List<File> inputs = ArraysKt.toList(files);
            if (inputs == null) {
               continue;
            }
            for (File file : inputs) {
               try (BufferedInputStream buffer = new BufferedInputStream(new FileInputStream(file), 65536);
                    DataInputStream input = new DataInputStream(buffer)) {
                  int count = input.readInt();
                  for (int i = 0; i < count; i++) {
                     byte type = input.readByte();
                     int x = input.readInt();
                     int y = input.readInt();
                     int z = input.readInt();
                     llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll chunk = new llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll(x >> 4, z >> 4);
                     Function1<llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll, LinkedHashSet<IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI>> factory = IIlIIIlllIIlIllIIlIIIlIlllIIllIlIIIllIlIllIIIIIllIIlIlIIIlllllllllIlllIlIIIlIIIllIllI::a;
                     this.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.computeIfAbsent(chunk, key -> a(factory, key))
                        .add(new IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI(x & 15, y, z & 15, type));
                  }
               }
            }

            File outputFile = new File(root, region + ".dat");
            Collection<LinkedHashSet<IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI>> values = this.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.values();
            Intrinsics.checkNotNullExpressionValue(values, "<get-values>(...)");
            int total = 0;
            for (var blocks : values) {
               total += blocks.size();
            }
            int size = 4 + this.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.keySet().size() * 12 + total * 5;
            try (BufferedOutputStream buffer = new BufferedOutputStream(new FileOutputStream(outputFile), size);
                 DataOutputStream output = new DataOutputStream(buffer)) {
               output.writeInt(this.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.size());
               for (var entry : this.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.entrySet()) {
                  var chunk = entry.getKey();
                  var blocks = entry.getValue();
                  output.writeInt(blocks.size());
                  output.writeInt(chunk.a());
                  output.writeInt(chunk.b());
                  var iterator = blocks.iterator();
                  Intrinsics.checkNotNullExpressionValue(iterator, "iterator(...)");
                  while (iterator.hasNext()) {
                     Object value = iterator.next();
                     Intrinsics.checkNotNullExpressionValue(value, "next(...)");
                     IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI block = (IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI)value;
                     output.writeByte(block.d());
                     output.writeInt(block.e());
                  }
               }
               output.flush();
            }
            this.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.clear();
            me.octo.client.utils.player.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.c("Wrote all files to " + outputFile.getName());
         }
      } catch (IOException failure) {
         kotlin.ResultKt.throwOnFailure(kotlin.ResultKt.createFailure(failure));
      }
   }

   private static final Unit a(
      IIlIIIlllIIlIllIIlIIIlIlllIIllIlIIIllIlIllIIIIIllIIlIlIIIlllllllllIlllIlIIIlIIIllIllI var0,
      llIllIllIlllllIIlIlllIlIllIllIIlllllIlIlIIlIIlllIlIIlIllIlIIIIIIlllIlIIllIIlIIllllIII var1
   ) {
      short var10001 = -10774;
      short var10002 = -7494;
      Intrinsics.checkNotNullParameter(var1, "<unused var>");
      var0.b();
      return Unit.INSTANCE;
   }

   private static final LinkedHashSet a(
      IIlIIIlllIIlIllIIlIIIlIlllIIllIlIIIllIlIllIIIIIllIIlIlIIIlllllllllIlllIlIIIlIIIllIllI.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll var0
   ) {
      short var10001 = -10783;
      short var10002 = -13229;
      Intrinsics.checkNotNullParameter(var0, "it");
      return new LinkedHashSet();
   }

   private static final LinkedHashSet a(Function1 var0, Object var1) {
      return (LinkedHashSet)var0.invoke(var1);
   }

   private static final boolean a(File var0) {
      return var0.isDirectory();
   }

   private static final boolean b(File var0) {
      String[] var1 = c();
      boolean var10000 = var0.isFile();
      if (var1 != null) {
         if (!var10000) {
            return false;
         }

         Intrinsics.checkNotNull(var0);
         String var2 = FilesKt.getExtension(var0);
         short var10001 = -10779;
         short var10002 = 18529;
         var10000 = Intrinsics.areEqual(var2, "dat");
      }

      return var1 == null ? var10000 : var10000;
   }

   public static void b(String[] var0) {
      lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII = var0;
   }

   public static String[] c() {
      return lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII;
   }

   private static Throwable a(Throwable var0) {
      return var0;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static {
      char[] var21 = null; // PX-FIX
   pxClinit: {
      String[] var5 = new String[10];
      String[] var10000 = new String[2];
      int var3 = 0;
      b(var10000);
      String var2 = "\\\u001aÛ\u0001,(³è&\u0002ÃªýA$Óè\u000e_\u0096ãä\u0091Á9\u009dJýo»á\u0087¾S\u001dQÉæT\u0090@÷|\u001e\u0094z¸é}ÅI\u0013º\u007f0IgS:çá\u0088UÚÌ\u0004Îî\u0005xü\u00025±\t\u008eQ¿y.[¸kR\rþ:K!GÌ´Ô»=\u009aä1\u0011\u0016Í©¨W9}6\u0010÷D\u008f\u001dXeIÛ\u0003\b*(";
      int var4 = "\\\u001aÛ\u0001,(³è&\u0002ÃªýA$Óè\u000e_\u0096ãä\u0091Á9\u009dJýo»á\u0087¾S\u001dQÉæT\u0090@÷|\u001e\u0094z¸é}ÅI\u0013º\u007f0IgS:çá\u0088UÚÌ\u0004Îî\u0005xü\u00025±\t\u008eQ¿y.[¸kR\rþ:K!GÌ´Ô»=\u009aä1\u0011\u0016Í©¨W9}6\u0010÷D\u008f\u001dXeIÛ\u0003\b*("
         .length();
      char var1 = 14;
      int var8 = -1;

      label52:
      while (true) {
         byte var9 = 45;
         String var10001 = var2.substring(++var8, var8 + var1);
         byte var10002 = -1;

         while (true) {
            label47: {
               char[] var25 = var10001.toCharArray();
               int var10004 = var25.length;
               int var6 = 0;
               byte var28 = var9;
               var21 = var25;
               int var15 = var10004;
               byte var33;
               char[] var37;
               int var10006;
               if (var10004 <= 1) {
                  var37 = var25;
                  var33 = var9;
                  var10006 = var6;
               } else {
                  var28 = var9;
                  var15 = var10004;
                  if (var10004 <= var6) {
                     break label47;
                  }

                  var37 = var25;
                  var33 = var9;
                  var10006 = var6;
               }

               while (true) {
                  var37[var10006] = (char)(var37[var10006] ^ var33 ^ switch (var6 % 7) {
                     case 0 -> 97;
                     case 1 -> 97;
                     case 2 -> 17;
                     case 3 -> 74;
                     case 4 -> 44;
                     case 5 -> 97;
                     default -> 115;
                  });
                  var6++;
                  if (var28 == 0) {
                     var10006 = var28;
                     var37 = var21;
                     var33 = var28;
                  } else {
                     if (var15 <= var6) {
                        break;
                     }

                     var37 = var21;
                     var33 = var28;
                     var10006 = var6;
                  }
               }
            }

            String var30 = new String(var21).intern();
            switch (var10002) {
               case 0:
                  var5[var3++] = var30;
                  if ((var8 += var1) >= var4) {
                     b = var5;
                     c = new String[10];
                     break pxClinit;
                  }

                  var1 = var2.charAt(var8);
                  break;
               default:
                  var5[var3++] = var30;
                  if ((var8 += var1) < var4) {
                     var1 = var2.charAt(var8);
                     continue label52;
                  }

                  var2 = "Ý|NZ\nÀÓ¡öQoJ\u0004B\nâ¦";
                  var4 = "Ý|NZ\nÀÓ¡öQoJ\u0004B\nâ¦".length();
                  var1 = '\f';
                  var8 = -1;
            }

            var9 = 115;
            var10001 = var2.substring(++var8, var8 + var1);
            var10002 = 0;
         }
      }
   }
}

   private static String a(int var0, int var1) {
      int var2 = (var0 ^ -10782) & 65535;
      if (c[var2] == null) {
         char[] var3 = b[var2].toCharArray();

         short var4 = switch (var3[0] & 0xFF) {
            case 0 -> 227;
            case 1 -> 103;
            case 2 -> 4;
            case 3 -> 78;
            case 4 -> 40;
            case 5 -> 11;
            case 6 -> 145;
            case 7 -> 209;
            case 8 -> 198;
            case 9 -> 171;
            case 10 -> 144;
            case 11 -> 61;
            case 12 -> 238;
            case 13 -> 193;
            case 14 -> 49;
            case 15 -> 3;
            case 16 -> 128;
            case 17 -> 122;
            case 18 -> 27;
            case 19 -> 56;
            case 20 -> 150;
            case 21 -> 217;
            case 22 -> 46;
            case 23 -> 175;
            case 24 -> 156;
            case 25 -> 41;
            case 26 -> 190;
            case 27 -> 157;
            case 28 -> 106;
            case 29 -> 226;
            case 30 -> 110;
            case 31 -> 179;
            case 32 -> 133;
            case 33 -> 237;
            case 34 -> 109;
            case 35 -> 170;
            case 36 -> 206;
            case 37 -> 43;
            case 38 -> 121;
            case 39 -> 8;
            case 40 -> 123;
            case 41 -> 45;
            case 42 -> 115;
            case 43 -> 138;
            case 44 -> 129;
            case 45 -> 201;
            case 46 -> 21;
            case 47 -> 244;
            case 48 -> 68;
            case 49 -> 1;
            case 50 -> 38;
            case 51 -> 17;
            case 52 -> 69;
            case 53 -> 34;
            case 54 -> 92;
            case 55 -> 54;
            case 56 -> 255;
            case 57 -> 161;
            case 58 -> 210;
            case 59 -> 101;
            case 60 -> 162;
            case 61 -> 147;
            case 62 -> 176;
            case 63 -> 172;
            case 64 -> 2;
            case 65 -> 196;
            case 66 -> 221;
            case 67 -> 239;
            case 68 -> 65;
            case 69 -> 241;
            case 70 -> 116;
            case 71 -> 124;
            case 72 -> 39;
            case 73 -> 228;
            case 74 -> 108;
            case 75 -> 132;
            case 76 -> 223;
            case 77 -> 14;
            case 78 -> 13;
            case 79 -> 254;
            case 80 -> 235;
            case 81 -> 59;
            case 82 -> 117;
            case 83 -> 95;
            case 84 -> 242;
            case 85 -> 20;
            case 86 -> 48;
            case 87 -> 112;
            case 88 -> 79;
            case 89 -> 153;
            case 90 -> 25;
            case 91 -> 24;
            case 92 -> 37;
            case 93 -> 126;
            case 94 -> 240;
            case 95 -> 80;
            case 96 -> 154;
            case 97 -> 93;
            case 98 -> 253;
            case 99 -> 55;
            case 100 -> 118;
            case 101 -> 167;
            case 102 -> 220;
            case 103 -> 81;
            case 104 -> 72;
            case 105 -> 222;
            case 106 -> 246;
            case 107 -> 213;
            case 108 -> 77;
            case 109 -> 214;
            case 110 -> 143;
            case 111 -> 75;
            case 112 -> 218;
            case 113 -> 207;
            case 114 -> 211;
            case 115 -> 51;
            case 116 -> 82;
            case 117 -> 134;
            case 118 -> 159;
            case 119 -> 63;
            case 120 -> 231;
            case 121 -> 67;
            case 122 -> 113;
            case 123 -> 248;
            case 124 -> 245;
            case 125 -> 76;
            case 126 -> 107;
            case 127 -> 73;
            case 128 -> 184;
            case 129 -> 9;
            case 130 -> 234;
            case 131 -> 142;
            case 132 -> 178;
            case 133 -> 152;
            case 134 -> 252;
            case 135 -> 166;
            case 136 -> 119;
            case 137 -> 131;
            case 138 -> 232;
            case 139 -> 233;
            case 140 -> 84;
            case 141 -> 62;
            case 142 -> 204;
            case 143 -> 194;
            case 144 -> 60;
            case 145 -> 87;
            case 146 -> 219;
            case 147 -> 98;
            case 148 -> 177;
            case 149 -> 215;
            case 150 -> 85;
            case 151 -> 141;
            case 152 -> 44;
            case 153 -> 31;
            case 154 -> 189;
            case 155 -> 83;
            case 156 -> 29;
            case 157 -> 149;
            case 158 -> 136;
            case 159 -> 16;
            case 160 -> 160;
            case 161 -> 102;
            case 162 -> 140;
            case 163 -> 183;
            case 164 -> 243;
            case 165 -> 10;
            case 166 -> 42;
            case 167 -> 250;
            case 168 -> 230;
            case 169 -> 229;
            case 170 -> 23;
            case 171 -> 168;
            case 172 -> 163;
            case 173 -> 169;
            case 174 -> 125;
            case 175 -> 100;
            case 176 -> 30;
            case 177 -> 32;
            case 178 -> 182;
            case 179 -> 96;
            case 180 -> 97;
            case 181 -> 127;
            case 182 -> 58;
            case 183 -> 114;
            case 184 -> 89;
            case 185 -> 188;
            case 186 -> 35;
            case 187 -> 208;
            case 188 -> 251;
            case 189 -> 203;
            case 190 -> 74;
            case 191 -> 88;
            case 192 -> 155;
            case 193 -> 164;
            case 194 -> 18;
            case 195 -> 197;
            case 196 -> 249;
            case 197 -> 187;
            case 198 -> 70;
            case 199 -> 174;
            case 200 -> 185;
            case 201 -> 205;
            case 202 -> 192;
            case 203 -> 202;
            case 204 -> 216;
            case 205 -> 64;
            case 206 -> 186;
            case 207 -> 199;
            case 208 -> 66;
            case 209 -> 173;
            case 210 -> 181;
            case 211 -> 247;
            case 212 -> 165;
            case 213 -> 57;
            case 214 -> 99;
            case 215 -> 26;
            case 216 -> 180;
            case 217 -> 137;
            case 218 -> 5;
            case 219 -> 53;
            case 220 -> 135;
            case 221 -> 12;
            case 222 -> 71;
            case 223 -> 52;
            case 224 -> 151;
            case 225 -> 90;
            case 226 -> 212;
            case 227 -> 15;
            case 228 -> 7;
            case 229 -> 236;
            case 230 -> 225;
            case 231 -> 195;
            case 232 -> 200;
            case 233 -> 6;
            case 234 -> 22;
            case 235 -> 224;
            case 236 -> 191;
            case 237 -> 111;
            case 238 -> 0;
            case 239 -> 86;
            case 240 -> 91;
            case 241 -> 148;
            case 242 -> 33;
            case 243 -> 28;
            case 244 -> 158;
            case 245 -> 47;
            case 246 -> 105;
            case 247 -> 50;
            case 248 -> 146;
            case 249 -> 94;
            case 250 -> 104;
            case 251 -> 130;
            case 252 -> 19;
            case 253 -> 36;
            case 254 -> 120;
            default -> 139;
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

         c[var2] = new String(var3).intern();
      }

      return c[var2];
   }

   private static final class IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI {
      private final int IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl;
      private final int lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII;
      private final int IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl;
      private final byte lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI;
      private final int IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII;
      private static String[] a;
      private static String[] b;

      public IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI(int var1, int var2, int var3, byte var4) {
         this.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl = var1;
         this.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII = var2;
         this.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl = var3;
         this.lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI = var4;
         this.IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII = this.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII
               << 8
            | this.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl << 4
            | this.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl;
      }

      public final int a() {
         return this.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl;
      }

      public final int b() {
         return this.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII;
      }

      public final int c() {
         return this.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl;
      }

      public final byte d() {
         return this.lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI;
      }

      public final int e() {
         return this.IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII;
      }

      @Override
      public boolean equals(@Nullable Object var1) {
         String[] var2 = IIlIIIlllIIlIllIIlIIIlIlllIIllIlIIIllIlIllIIIIIllIIlIlIIIlllllllllIlllIlIIIlIIIllIllI.c();
         Object var10000 = this;
         if (var2 != null) {
            if (this == var1) {
               return true;
            }

            var10000 = var1;
         }

         int var3 = ((var10000 instanceof IIlIIIlllIIlIllIIlIIIlIlllIIllIlIIIllIlIllIIIIIllIIlIlIIIlllllllllIlllIlIIIlIIIllIllI.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI) ? 1 : 0);
         if (var2 != null) {
            if (var3 == 0) {
               return false;
            }

            var3 = this.IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII;
         }

         if (var2 != null) {
            var3 = var3
                  == ((IIlIIIlllIIlIllIIlIIIlIlllIIllIlIIIllIlIllIIIIIllIIlIlIIIlllllllllIlllIlIIIlIIIllIllI.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI)var1)
                     .IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII
               ? 1
               : 0;
         }

         return (var3 != 0);
      }

      @Override
      public int hashCode() {
         return this.IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII;
      }

      public final int f() {
         return this.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl;
      }

      public final int g() {
         return this.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII;
      }

      public final int h() {
         return this.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl;
      }

      public final byte i() {
         return this.lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI;
      }

      @NotNull
      public final IIlIIIlllIIlIllIIlIIIlIlllIIllIlIIIllIlIllIIIIIllIIlIlIIIlllllllllIlllIlIIIlIIIllIllI.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI a(
         int var1, int var2, int var3, byte var4
      ) {
         return new IIlIIIlllIIlIllIIlIIIlIlllIIllIlIIIllIlIllIIIIIllIIlIlIIIlllllllllIlllIlIIIlIIIllIllI.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI(
            var1, var2, var3, var4
         );
      }

      @NotNull
      @Override
      public String toString() {
         short var10000 = -1595;
         byte var1 = this.lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI;
         int var2 = this.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl;
         int var3 = this.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII;
         int var4 = this.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl;
         short var10001 = -28345;
         short var10002 = -1594;
         short var10003 = 19017;
         short var10004 = -1596;
         short var10005 = 14546;
         short var10006 = -1593;
         short var10007 = -18414;
         return "LocalPos(x=" + var4 + ", y=" + var3 + ", z=" + var2 + ", state=" + var1 + ")";
      }

      // $VF: Irreducible bytecode was duplicated to produce valid code
      static {
      char[] var20 = null; // PX-FIX
   pxClinit: {
         String[] var5 = new String[4];
         int var3 = 0;
         String var2 = "¸2\u000e\u0088\u000b1xJ;ÛÉ¢s<Á@";
         int var4 = "¸2\u000e\u0088\u000b1xJ;ÛÉ¢s<Á@".length();
         char var1 = 4;
         int var8 = -1;

         label52:
         while (true) {
            byte var10000 = 86;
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
                        case 1 -> 26;
                        case 2 -> 17;
                        case 3 -> 8;
                        case 4 -> 79;
                        case 5 -> 46;
                        default -> 34;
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

                     var2 = "\u00149È¹\bÂH\u0018ÞÞ¶ô\"";
                     var4 = "\u00149È¹\bÂH\u0018ÞÞ¶ô\"".length();
                     var1 = 4;
                     var8 = -1;
               }

               var10000 = 68;
               var10001 = var2.substring(++var8, var8 + var1);
               var10002 = 0;
            }
         }
      }
}

      private static String a(int var0, int var1) {
         int var2 = (var0 ^ -1596) & 65535;
         if (b[var2] == null) {
            char[] var3 = a[var2].toCharArray();

            short var4 = switch (var3[0] & 0xFF) {
               case 0 -> 250;
               case 1 -> 69;
               case 2 -> 224;
               case 3 -> 139;
               case 4 -> 115;
               case 5 -> 32;
               case 6 -> 117;
               case 7 -> 90;
               case 8 -> 73;
               case 9 -> 169;
               case 10 -> 61;
               case 11 -> 145;
               case 12 -> 215;
               case 13 -> 235;
               case 14 -> 196;
               case 15 -> 58;
               case 16 -> 103;
               case 17 -> 208;
               case 18 -> 176;
               case 19 -> 239;
               case 20 -> 80;
               case 21 -> 17;
               case 22 -> 149;
               case 23 -> 166;
               case 24 -> 39;
               case 25 -> 47;
               case 26 -> 199;
               case 27 -> 92;
               case 28 -> 60;
               case 29 -> 0;
               case 30 -> 178;
               case 31 -> 143;
               case 32 -> 53;
               case 33 -> 231;
               case 34 -> 222;
               case 35 -> 22;
               case 36 -> 147;
               case 37 -> 48;
               case 38 -> 114;
               case 39 -> 121;
               case 40 -> 72;
               case 41 -> 16;
               case 42 -> 74;
               case 43 -> 66;
               case 44 -> 25;
               case 45 -> 2;
               case 46 -> 216;
               case 47 -> 128;
               case 48 -> 95;
               case 49 -> 122;
               case 50 -> 27;
               case 51 -> 112;
               case 52 -> 33;
               case 53 -> 111;
               case 54 -> 177;
               case 55 -> 211;
               case 56 -> 161;
               case 57 -> 126;
               case 58 -> 119;
               case 59 -> 253;
               case 60 -> 78;
               case 61 -> 5;
               case 62 -> 230;
               case 63 -> 210;
               case 64 -> 174;
               case 65 -> 188;
               case 66 -> 30;
               case 67 -> 219;
               case 68 -> 186;
               case 69 -> 12;
               case 70 -> 183;
               case 71 -> 144;
               case 72 -> 59;
               case 73 -> 55;
               case 74 -> 236;
               case 75 -> 6;
               case 76 -> 226;
               case 77 -> 70;
               case 78 -> 83;
               case 79 -> 100;
               case 80 -> 118;
               case 81 -> 43;
               case 82 -> 232;
               case 83 -> 246;
               case 84 -> 205;
               case 85 -> 88;
               case 86 -> 1;
               case 87 -> 104;
               case 88 -> 194;
               case 89 -> 129;
               case 90 -> 81;
               case 91 -> 26;
               case 92 -> 110;
               case 93 -> 54;
               case 94 -> 156;
               case 95 -> 155;
               case 96 -> 138;
               case 97 -> 41;
               case 98 -> 254;
               case 99 -> 116;
               case 100 -> 229;
               case 101 -> 87;
               case 102 -> 13;
               case 103 -> 150;
               case 104 -> 157;
               case 105 -> 120;
               case 106 -> 3;
               case 107 -> 42;
               case 108 -> 68;
               case 109 -> 165;
               case 110 -> 89;
               case 111 -> 168;
               case 112 -> 162;
               case 113 -> 240;
               case 114 -> 109;
               case 115 -> 134;
               case 116 -> 75;
               case 117 -> 175;
               case 118 -> 96;
               case 119 -> 131;
               case 120 -> 141;
               case 121 -> 71;
               case 122 -> 184;
               case 123 -> 10;
               case 124 -> 181;
               case 125 -> 202;
               case 126 -> 40;
               case 127 -> 179;
               case 128 -> 225;
               case 129 -> 36;
               case 130 -> 133;
               case 131 -> 146;
               case 132 -> 62;
               case 133 -> 185;
               case 134 -> 227;
               case 135 -> 79;
               case 136 -> 248;
               case 137 -> 204;
               case 138 -> 190;
               case 139 -> 9;
               case 140 -> 173;
               case 141 -> 37;
               case 142 -> 244;
               case 143 -> 214;
               case 144 -> 187;
               case 145 -> 84;
               case 146 -> 243;
               case 147 -> 249;
               case 148 -> 98;
               case 149 -> 97;
               case 150 -> 124;
               case 151 -> 201;
               case 152 -> 189;
               case 153 -> 105;
               case 154 -> 221;
               case 155 -> 11;
               case 156 -> 91;
               case 157 -> 153;
               case 158 -> 182;
               case 159 -> 125;
               case 160 -> 20;
               case 161 -> 148;
               case 162 -> 192;
               case 163 -> 102;
               case 164 -> 217;
               case 165 -> 4;
               case 166 -> 160;
               case 167 -> 237;
               case 168 -> 21;
               case 169 -> 64;
               case 170 -> 238;
               case 171 -> 18;
               case 172 -> 99;
               case 173 -> 212;
               case 174 -> 135;
               case 175 -> 213;
               case 176 -> 172;
               case 177 -> 127;
               case 178 -> 171;
               case 179 -> 35;
               case 180 -> 200;
               case 181 -> 137;
               case 182 -> 252;
               case 183 -> 56;
               case 184 -> 51;
               case 185 -> 233;
               case 186 -> 255;
               case 187 -> 247;
               case 188 -> 130;
               case 189 -> 245;
               case 190 -> 19;
               case 191 -> 45;
               case 192 -> 14;
               case 193 -> 241;
               case 194 -> 76;
               case 195 -> 24;
               case 196 -> 82;
               case 197 -> 63;
               case 198 -> 52;
               case 199 -> 50;
               case 200 -> 28;
               case 201 -> 140;
               case 202 -> 94;
               case 203 -> 93;
               case 204 -> 107;
               case 205 -> 136;
               case 206 -> 7;
               case 207 -> 193;
               case 208 -> 31;
               case 209 -> 8;
               case 210 -> 251;
               case 211 -> 132;
               case 212 -> 218;
               case 213 -> 195;
               case 214 -> 29;
               case 215 -> 151;
               case 216 -> 101;
               case 217 -> 209;
               case 218 -> 170;
               case 219 -> 223;
               case 220 -> 113;
               case 221 -> 142;
               case 222 -> 234;
               case 223 -> 163;
               case 224 -> 242;
               case 225 -> 108;
               case 226 -> 57;
               case 227 -> 65;
               case 228 -> 49;
               case 229 -> 46;
               case 230 -> 198;
               case 231 -> 207;
               case 232 -> 85;
               case 233 -> 220;
               case 234 -> 15;
               case 235 -> 167;
               case 236 -> 180;
               case 237 -> 191;
               case 238 -> 38;
               case 239 -> 106;
               case 240 -> 44;
               case 241 -> 86;
               case 242 -> 154;
               case 243 -> 197;
               case 244 -> 158;
               case 245 -> 152;
               case 246 -> 77;
               case 247 -> 34;
               case 248 -> 67;
               case 249 -> 23;
               case 250 -> 159;
               case 251 -> 123;
               case 252 -> 164;
               case 253 -> 206;
               case 254 -> 203;
               default -> 228;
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
         public static me.octo.client.IIlIIIlllIIlIllIIlIIIlIlllIIllIlIIIllIlIllIIIIIllIIlIlIIIlllllllllIlllIlIIIlIIIllIllI.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI a(me.octo.client.IIlIIIlllIIlIllIIlIIIlIlllIIllIlIIIllIlIllIIIIIllIIlIlIIIlllllllllIlllIlIIIlIIIllIllI.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI p0, int p1, int p2, int p3, byte p4, int mask, java.lang.Object marker) {
         if (IIlIIIlllIIlIllIIlIIIlIlllIIllIlIIIllIlIllIIIIIllIIlIlIIIlllllllllIlllIlIIIlIIIllIllI.c() == null) {
            return p0.a(p1, p2, p3, (byte)(mask & 1));
         }
         if ((mask & 1) != 0) { p1 = p0.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl; }
         if ((mask & 2) != 0) { p2 = p0.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII; }
         if ((mask & 4) != 0) { p3 = p0.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl; }
         if ((mask & 8) != 0) { p4 = p0.lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI; }
         return p0.a(p1, p2, p3, p4);
      }
}

   private static final class llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll {
      private final int IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl;
      private final int lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII;
      private static String[] a;
      private static String[] b;

      public llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll(int var1, int var2) {
         this.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl = var1;
         this.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII = var2;
      }

      public final int a() {
         return this.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl;
      }

      public final int b() {
         return this.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII;
      }

      public final int c() {
         return this.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl;
      }

      public final int d() {
         return this.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII;
      }

      @NotNull
      public final IIlIIIlllIIlIllIIlIIIlIlllIIllIlIIIllIlIllIIIIIllIIlIlIIIlllllllllIlllIlIIIlIIIllIllI.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll a(
         int var1, int var2
      ) {
         return new IIlIIIlllIIlIllIIlIIIlIlllIIllIlIIIllIlIllIIIIIllIIlIlIIIlllllllllIlllIlIIIlIIIllIllI.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll(
            var1, var2
         );
      }

      @NotNull
      @Override
      public String toString() {
         short var10002 = 30150;
         short var10003 = -5938;
         var10003 = 30151;
         short var10004 = -1141;
         return "ChunkPos(x="
            + this.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl
            + ", z="
            + this.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII
            + ")";
      }

      @Override
      public int hashCode() {
         int var1 = Integer.hashCode(this.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl);
         return var1 * 31 + Integer.hashCode(this.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII);
      }

      @Override
      public boolean equals(@Nullable Object var1) {
         String[] var2 = IIlIIIlllIIlIllIIlIIIlIlllIIllIlIIIllIlIllIIIIIllIIlIlIIIlllllllllIlllIlIIIlIIIllIllI.c();
         Object var10000 = this;
         if (var2 != null) {
            if (this == var1) {
               return true;
            }

            var10000 = var1;
         }

         if (var2 != null) {
            if (!(
               var10000 instanceof IIlIIIlllIIlIllIIlIIIlIlllIIllIlIIIllIlIllIIIIIllIIlIlIIIlllllllllIlllIlIIIlIIIllIllI.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll
            )) {
               return false;
            }

            var10000 = var1;
         }

         IIlIIIlllIIlIllIIlIIIlIlllIIllIlIIIllIlIllIIIIIllIIlIlIIIlllllllllIlllIlIIIlIIIllIllI.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll var3 = (IIlIIIlllIIlIllIIlIIIlIlllIIllIlIIIllIlIllIIIIIllIIlIlIIIlllllllllIlllIlIIIlIIIllIllI.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll)var10000;
         int var4 = this.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl;
         int var10001 = var3.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl;
         if (var2 != null) {
            if (this.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl
               != var3.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl) {
               return false;
            }

            var4 = this.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII;
            if (var2 == null) {
               return (boolean)(this.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII != 0);
            }

            var10001 = var3.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII;
         }

         return !(var4 != var10001);
      }

      // $VF: Irreducible bytecode was duplicated to produce valid code
      static {
   pxClinit: {
         String[] var5 = new String[2];
         int var3 = 0;
         String var2 = "ÌÖ9Oiß6\u0080Ê\u008b×\u0004ËLT\u000e";
         int var4 = "ÌÖ9Oiß6\u0080Ê\u008b×\u0004ËLT\u000e".length();
         char var1 = 11;
         int var0 = -1;

         while (true) {
            char[] var10002;
            label38: {
               char[] var10003 = var2.substring(++var0, var0 + var1).toCharArray();
               int var10004 = var10003.length;
               int var6 = 0;
               byte var13 = 36;
               var10002 = var10003;
               int var8 = var10004;
               byte var16;
               char[] var10005;
               int var10006;
               if (var10004 <= 1) {
                  var10005 = var10003;
                  var16 = 36;
                  var10006 = var6;
               } else {
                  var13 = 36;
                  var8 = var10004;
                  if (var10004 <= var6) {
                     break label38;
                  }

                  var10005 = var10003;
                  var16 = 36;
                  var10006 = var6;
               }

               while (true) {
                  var10005[var10006] = (char)(var10005[var10006] ^ var16 ^ switch (var6 % 7) {
                     case 0 -> 50;
                     case 1 -> 41;
                     case 2 -> 24;
                     case 3 -> 27;
                     case 4 -> 93;
                     case 5 -> 6;
                     default -> 121;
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
               b = new String[2];
               break pxClinit;
            }

            var1 = var2.charAt(var0);
         }
      }
}

      private static String b(int var0, int var1) {
         int var2 = (var0 ^ 30150) & 65535;
         if (b[var2] == null) {
            char[] var3 = a[var2].toCharArray();

            short var4 = switch (var3[0] & 0xFF) {
               case 0 -> 134;
               case 1 -> 207;
               case 2 -> 114;
               case 3 -> 91;
               case 4 -> 217;
               case 5 -> 225;
               case 6 -> 238;
               case 7 -> 158;
               case 8 -> 70;
               case 9 -> 59;
               case 10 -> 9;
               case 11 -> 199;
               case 12 -> 254;
               case 13 -> 179;
               case 14 -> 26;
               case 15 -> 240;
               case 16 -> 183;
               case 17 -> 177;
               case 18 -> 48;
               case 19 -> 122;
               case 20 -> 172;
               case 21 -> 30;
               case 22 -> 150;
               case 23 -> 164;
               case 24 -> 58;
               case 25 -> 6;
               case 26 -> 210;
               case 27 -> 86;
               case 28 -> 76;
               case 29 -> 253;
               case 30 -> 185;
               case 31 -> 5;
               case 32 -> 119;
               case 33 -> 40;
               case 34 -> 242;
               case 35 -> 178;
               case 36 -> 56;
               case 37 -> 78;
               case 38 -> 175;
               case 39 -> 203;
               case 40 -> 126;
               case 41 -> 65;
               case 42 -> 73;
               case 43 -> 105;
               case 44 -> 36;
               case 45 -> 121;
               case 46 -> 130;
               case 47 -> 151;
               case 48 -> 236;
               case 49 -> 19;
               case 50 -> 245;
               case 51 -> 123;
               case 52 -> 222;
               case 53 -> 99;
               case 54 -> 133;
               case 55 -> 144;
               case 56 -> 197;
               case 57 -> 152;
               case 58 -> 255;
               case 59 -> 101;
               case 60 -> 72;
               case 61 -> 116;
               case 62 -> 186;
               case 63 -> 194;
               case 64 -> 100;
               case 65 -> 14;
               case 66 -> 190;
               case 67 -> 113;
               case 68 -> 206;
               case 69 -> 93;
               case 70 -> 189;
               case 71 -> 111;
               case 72 -> 17;
               case 73 -> 146;
               case 74 -> 215;
               case 75 -> 181;
               case 76 -> 2;
               case 77 -> 115;
               case 78 -> 138;
               case 79 -> 94;
               case 80 -> 196;
               case 81 -> 62;
               case 82 -> 45;
               case 83 -> 233;
               case 84 -> 162;
               case 85 -> 226;
               case 86 -> 234;
               case 87 -> 88;
               case 88 -> 140;
               case 89 -> 117;
               case 90 -> 148;
               case 91 -> 60;
               case 92 -> 103;
               case 93 -> 13;
               case 94 -> 50;
               case 95 -> 106;
               case 96 -> 193;
               case 97 -> 246;
               case 98 -> 68;
               case 99 -> 252;
               case 100 -> 34;
               case 101 -> 95;
               case 102 -> 176;
               case 103 -> 87;
               case 104 -> 21;
               case 105 -> 214;
               case 106 -> 159;
               case 107 -> 168;
               case 108 -> 173;
               case 109 -> 25;
               case 110 -> 18;
               case 111 -> 139;
               case 112 -> 208;
               case 113 -> 129;
               case 114 -> 221;
               case 115 -> 98;
               case 116 -> 229;
               case 117 -> 22;
               case 118 -> 110;
               case 119 -> 118;
               case 120 -> 39;
               case 121 -> 92;
               case 122 -> 97;
               case 123 -> 165;
               case 124 -> 80;
               case 125 -> 127;
               case 126 -> 218;
               case 127 -> 213;
               case 128 -> 220;
               case 129 -> 135;
               case 130 -> 191;
               case 131 -> 33;
               case 132 -> 71;
               case 133 -> 157;
               case 134 -> 239;
               case 135 -> 67;
               case 136 -> 120;
               case 137 -> 200;
               case 138 -> 64;
               case 139 -> 8;
               case 140 -> 232;
               case 141 -> 49;
               case 142 -> 187;
               case 143 -> 108;
               case 144 -> 174;
               case 145 -> 219;
               case 146 -> 28;
               case 147 -> 107;
               case 148 -> 166;
               case 149 -> 42;
               case 150 -> 160;
               case 151 -> 156;
               case 152 -> 89;
               case 153 -> 192;
               case 154 -> 27;
               case 155 -> 241;
               case 156 -> 142;
               case 157 -> 1;
               case 158 -> 137;
               case 159 -> 230;
               case 160 -> 47;
               case 161 -> 15;
               case 162 -> 132;
               case 163 -> 46;
               case 164 -> 38;
               case 165 -> 251;
               case 166 -> 249;
               case 167 -> 184;
               case 168 -> 136;
               case 169 -> 228;
               case 170 -> 61;
               case 171 -> 182;
               case 172 -> 143;
               case 173 -> 77;
               case 174 -> 231;
               case 175 -> 55;
               case 176 -> 12;
               case 177 -> 131;
               case 178 -> 205;
               case 179 -> 3;
               case 180 -> 24;
               case 181 -> 11;
               case 182 -> 247;
               case 183 -> 104;
               case 184 -> 29;
               case 185 -> 83;
               case 186 -> 149;
               case 187 -> 43;
               case 188 -> 41;
               case 189 -> 167;
               case 190 -> 84;
               case 191 -> 75;
               case 192 -> 198;
               case 193 -> 248;
               case 194 -> 195;
               case 195 -> 128;
               case 196 -> 244;
               case 197 -> 10;
               case 198 -> 216;
               case 199 -> 81;
               case 200 -> 79;
               case 201 -> 155;
               case 202 -> 125;
               case 203 -> 85;
               case 204 -> 54;
               case 205 -> 31;
               case 206 -> 223;
               case 207 -> 35;
               case 208 -> 112;
               case 209 -> 141;
               case 210 -> 69;
               case 211 -> 147;
               case 212 -> 44;
               case 213 -> 0;
               case 214 -> 204;
               case 215 -> 74;
               case 216 -> 250;
               case 217 -> 52;
               case 218 -> 53;
               case 219 -> 188;
               case 220 -> 23;
               case 221 -> 154;
               case 222 -> 209;
               case 223 -> 63;
               case 224 -> 4;
               case 225 -> 170;
               case 226 -> 169;
               case 227 -> 224;
               case 228 -> 227;
               case 229 -> 124;
               case 230 -> 211;
               case 231 -> 243;
               case 232 -> 90;
               case 233 -> 109;
               case 234 -> 235;
               case 235 -> 145;
               case 236 -> 16;
               case 237 -> 201;
               case 238 -> 82;
               case 239 -> 153;
               case 240 -> 96;
               case 241 -> 171;
               case 242 -> 37;
               case 243 -> 7;
               case 244 -> 163;
               case 245 -> 202;
               case 246 -> 57;
               case 247 -> 212;
               case 248 -> 237;
               case 249 -> 102;
               case 250 -> 51;
               case 251 -> 180;
               case 252 -> 32;
               case 253 -> 66;
               case 254 -> 161;
               default -> 20;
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
         public static me.octo.client.IIlIIIlllIIlIllIIlIIIlIlllIIllIlIIIllIlIllIIIIIllIIlIlIIIlllllllllIlllIlIIIlIIIllIllI.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll a(me.octo.client.IIlIIIlllIIlIllIIlIIIlIlllIIllIlIIIllIlIllIIIIIllIIlIlIIIlllllllllIlllIlIIIlIIIllIllI.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll p0, int p1, int p2, int mask, java.lang.Object marker) {
         if (IIlIIIlllIIlIllIIlIIIlIlllIIllIlIIIllIlIllIIIIIllIIlIlIIIlllllllllIlllIlIIIlIIIllIllI.c() == null) {
            return p0.a(p1, mask & 1);
         }
         if ((mask & 1) != 0) { p1 = p0.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl; }
         if ((mask & 2) != 0) { p2 = p0.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII; }
         return p0.a(p1, p2);
      }
}
}
