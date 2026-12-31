package me.octo.client.utils;

import java.io.File;
import java.nio.file.Path;

public class llIlIlIlIllllIlIIllIllIllllIIIllIIIIIIlllIIIIlIIllllIlIIIIlllIIIIIIIIIIlIIIlIlIIIlIlI {
   private static IIlIIIlllIIlIllIIlIIIlIlllIIllIlIIIllIlIllIIIIIllIIlIlIIIlllllllllIlllIlIIIlIIIllIllI IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl;
   private static String[] a;
   private static String[] b;

   public static void a(String var0) {
      b(var0);
   }

   public static void a(Boolean var0) {
      String var1 = IIllIlllIllIIlIIIIlIllIIlIlIIlIIlllllIlIlIllIIIllIIIIIIllllllllIIlIIllIIllIIllIlllIll.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.b();
      if (IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.a(1000L, true)) {
         label24: {
            label23: {
               Path var2 = me.octo.client.lIlIIlIlIlIlllIlllIIlllIlIllIIIIIlllIIIIllIIlllIlllllllIllIllIIIIlllIIlIIllIlllIIIlll.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl
                  .e();
               Path var10000 = var2;
               if (var1 == null) {
                  if (var2 == null) {
                     break label23;
                  }

                  var10000 = var2;
               }

               a(var10000.toFile());
               if (var1 == null) {
                  break label24;
               }
            }

            short var3 = -28919;
            short var10001 = -998;
            b("staff.wav");
         }

         if (var0) {
            short var4 = -28920;
            short var5 = 7066;
            b("siren.wav");
         }
      }
   }

   public static void a(File var0) {
      String var1 = IIllIlllIllIIlIIIIlIllIIlIlIIlIIlllllIlIlIllIIIllIIIIIIllllllllIIlIIllIIllIIllIlllIll.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.b();
      File var10000 = var0;
      if (var1 == null) {
         if (var0 == null) {
            return;
         }

         var10000 = var0;
      }

      if (var10000.exists()) {
         IlIIIlIlIIlIlllIlIIlIIllIllIlllllIIIlIllllIlIIIlIlIlllllIIIIIllIlllIlIlllllIlllIlIIll.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl
            .a(var0, a());
      }
   }

   private static void b(String var0) {
      short var10002 = -28918;
      short var10003 = -9429;
      IlIIIlIlIIlIlllIlIIlIIllIllIlllllIIIlIllllIlIIIlIlIlllllIIIIIllIlllIlIlllllIlllIlIIll.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl
         .a("sounds/" + var0, a());
   }

   private static float a() {
      String var10000 = IIllIlllIllIIlIIIIlIllIIlIlIIlIIlllllIlIlIllIIIllIIIIIIllllllllIIlIIllIIllIIllIlllIll.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.b();
      float var1 = me.octo.client.lIlIIlIlIlIlllIlllIIlllIlIllIIIIIlllIIIIllIIlllIlllllllIllIllIIIIlllIIlIIllIlllIIIlll.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl
            .a()
            .M()
         / 100.0F;
      String var0 = var10000;
      float var4;
      int var2 = (var4 = var1 - 0.0F) == 0.0F ? 0 : (var4 < 0.0F ? -1 : 1);
      if (var0 == null) {
         if (var2 < 0) {
            var1 = 0.0F;
         }

         if (var0 != null) {
            return var1;
         }

         float var5;
         var2 = (var5 = var1 - 1.0F) == 0.0F ? 0 : (var5 < 0.0F ? -1 : 1);
      }

      if (var2 > 0) {
         var1 = 1.0F;
      }

      return var1;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static {
   pxClinit: { // PX-FIX
      String[] var5 = new String[3];
      int var3 = 0;
      String var2 = "ÂLt`½Ð\t_°\tq\u0087\u0011¤h+º Æ\u0007\u0093èY9õÌ\u0013";
      int var4 = "ÂLt`½Ð\t_°\tq\u0087\u0011¤h+º Æ\u0007\u0093èY9õÌ\u0013".length();
      char var1 = '\t';
      int var0 = -1;

      while (true) {
         char[] var10002;
         label38: {
            char[] var10003 = var2.substring(++var0, var0 + var1).toCharArray();
            int var10004 = var10003.length;
            int var6 = 0;
            byte var13 = 69;
            var10002 = var10003;
            int var8 = var10004;
            byte var16;
            char[] var10005;
            int var10006;
            if (var10004 <= 1) {
               var10005 = var10003;
               var16 = 69;
               var10006 = var6;
            } else {
               var13 = 69;
               var8 = var10004;
               if (var10004 <= var6) {
                  break label38;
               }

               var10005 = var10003;
               var16 = 69;
               var10006 = var6;
            }

            while (true) {
               var10005[var10006] = (char)(var10005[var10006] ^ var16 ^ switch (var6 % 7) {
                  case 0 -> 69;
                  case 1 -> 82;
                  case 2 -> 6;
                  case 3 -> 111;
                  case 4 -> 76;
                  case 5 -> 59;
                  default -> 14;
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
            IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl = new IIlIIIlllIIlIllIIlIIIlIlllIIllIlIIIllIlIllIIIIIllIIlIlIIIlllllllllIlllIlIIIlIIIllIllI();
            break pxClinit; // PX-FIX
         }

         var1 = var2.charAt(var0);
      }
   } // PX-FIX end pxClinit
   }

   private static String a(int var0, int var1) {
      int var2 = (var0 ^ -28920) & 65535;
      if (b[var2] == null) {
         char[] var3 = a[var2].toCharArray();

         short var4 = switch (var3[0] & 0xFF) {
            case 0 -> 128;
            case 1 -> 19;
            case 2 -> 165;
            case 3 -> 239;
            case 4 -> 102;
            case 5 -> 168;
            case 6 -> 11;
            case 7 -> 73;
            case 8 -> 90;
            case 9 -> 106;
            case 10 -> 6;
            case 11 -> 56;
            case 12 -> 228;
            case 13 -> 116;
            case 14 -> 50;
            case 15 -> 104;
            case 16 -> 216;
            case 17 -> 204;
            case 18 -> 248;
            case 19 -> 26;
            case 20 -> 232;
            case 21 -> 158;
            case 22 -> 212;
            case 23 -> 164;
            case 24 -> 137;
            case 25 -> 236;
            case 26 -> 222;
            case 27 -> 215;
            case 28 -> 120;
            case 29 -> 127;
            case 30 -> 15;
            case 31 -> 145;
            case 32 -> 218;
            case 33 -> 10;
            case 34 -> 246;
            case 35 -> 67;
            case 36 -> 182;
            case 37 -> 119;
            case 38 -> 1;
            case 39 -> 224;
            case 40 -> 118;
            case 41 -> 240;
            case 42 -> 131;
            case 43 -> 14;
            case 44 -> 53;
            case 45 -> 237;
            case 46 -> 156;
            case 47 -> 122;
            case 48 -> 209;
            case 49 -> 35;
            case 50 -> 188;
            case 51 -> 171;
            case 52 -> 105;
            case 53 -> 51;
            case 54 -> 197;
            case 55 -> 199;
            case 56 -> 30;
            case 57 -> 214;
            case 58 -> 109;
            case 59 -> 217;
            case 60 -> 49;
            case 61 -> 59;
            case 62 -> 93;
            case 63 -> 121;
            case 64 -> 150;
            case 65 -> 238;
            case 66 -> 213;
            case 67 -> 135;
            case 68 -> 3;
            case 69 -> 166;
            case 70 -> 110;
            case 71 -> 25;
            case 72 -> 80;
            case 73 -> 161;
            case 74 -> 149;
            case 75 -> 226;
            case 76 -> 200;
            case 77 -> 31;
            case 78 -> 84;
            case 79 -> 47;
            case 80 -> 32;
            case 81 -> 42;
            case 82 -> 117;
            case 83 -> 155;
            case 84 -> 159;
            case 85 -> 151;
            case 86 -> 63;
            case 87 -> 244;
            case 88 -> 39;
            case 89 -> 60;
            case 90 -> 136;
            case 91 -> 242;
            case 92 -> 66;
            case 93 -> 97;
            case 94 -> 95;
            case 95 -> 81;
            case 96 -> 227;
            case 97 -> 253;
            case 98 -> 0;
            case 99 -> 173;
            case 100 -> 36;
            case 101 -> 194;
            case 102 -> 12;
            case 103 -> 100;
            case 104 -> 99;
            case 105 -> 157;
            case 106 -> 17;
            case 107 -> 112;
            case 108 -> 45;
            case 109 -> 252;
            case 110 -> 88;
            case 111 -> 147;
            case 112 -> 125;
            case 113 -> 24;
            case 114 -> 174;
            case 115 -> 61;
            case 116 -> 34;
            case 117 -> 64;
            case 118 -> 13;
            case 119 -> 79;
            case 120 -> 62;
            case 121 -> 179;
            case 122 -> 230;
            case 123 -> 101;
            case 124 -> 71;
            case 125 -> 58;
            case 126 -> 255;
            case 127 -> 241;
            case 128 -> 48;
            case 129 -> 167;
            case 130 -> 229;
            case 131 -> 129;
            case 132 -> 46;
            case 133 -> 163;
            case 134 -> 208;
            case 135 -> 251;
            case 136 -> 123;
            case 137 -> 114;
            case 138 -> 130;
            case 139 -> 70;
            case 140 -> 22;
            case 141 -> 85;
            case 142 -> 160;
            case 143 -> 52;
            case 144 -> 221;
            case 145 -> 247;
            case 146 -> 20;
            case 147 -> 75;
            case 148 -> 154;
            case 149 -> 153;
            case 150 -> 8;
            case 151 -> 82;
            case 152 -> 140;
            case 153 -> 86;
            case 154 -> 5;
            case 155 -> 28;
            case 156 -> 206;
            case 157 -> 72;
            case 158 -> 234;
            case 159 -> 16;
            case 160 -> 144;
            case 161 -> 74;
            case 162 -> 107;
            case 163 -> 134;
            case 164 -> 132;
            case 165 -> 181;
            case 166 -> 43;
            case 167 -> 254;
            case 168 -> 141;
            case 169 -> 77;
            case 170 -> 177;
            case 171 -> 196;
            case 172 -> 189;
            case 173 -> 225;
            case 174 -> 18;
            case 175 -> 41;
            case 176 -> 178;
            case 177 -> 89;
            case 178 -> 124;
            case 179 -> 191;
            case 180 -> 69;
            case 181 -> 235;
            case 182 -> 55;
            case 183 -> 192;
            case 184 -> 37;
            case 185 -> 94;
            case 186 -> 96;
            case 187 -> 2;
            case 188 -> 38;
            case 189 -> 57;
            case 190 -> 65;
            case 191 -> 111;
            case 192 -> 152;
            case 193 -> 133;
            case 194 -> 233;
            case 195 -> 202;
            case 196 -> 142;
            case 197 -> 68;
            case 198 -> 23;
            case 199 -> 138;
            case 200 -> 108;
            case 201 -> 148;
            case 202 -> 139;
            case 203 -> 201;
            case 204 -> 21;
            case 205 -> 210;
            case 206 -> 146;
            case 207 -> 193;
            case 208 -> 183;
            case 209 -> 29;
            case 210 -> 219;
            case 211 -> 44;
            case 212 -> 9;
            case 213 -> 40;
            case 214 -> 186;
            case 215 -> 76;
            case 216 -> 170;
            case 217 -> 175;
            case 218 -> 33;
            case 219 -> 190;
            case 220 -> 249;
            case 221 -> 113;
            case 222 -> 250;
            case 223 -> 126;
            case 224 -> 185;
            case 225 -> 195;
            case 226 -> 172;
            case 227 -> 143;
            case 228 -> 27;
            case 229 -> 87;
            case 230 -> 162;
            case 231 -> 4;
            case 232 -> 211;
            case 233 -> 176;
            case 234 -> 98;
            case 235 -> 7;
            case 236 -> 115;
            case 237 -> 207;
            case 238 -> 220;
            case 239 -> 83;
            case 240 -> 243;
            case 241 -> 184;
            case 242 -> 223;
            case 243 -> 92;
            case 244 -> 198;
            case 245 -> 103;
            case 246 -> 231;
            case 247 -> 205;
            case 248 -> 203;
            case 249 -> 180;
            case 250 -> 187;
            case 251 -> 78;
            case 252 -> 91;
            case 253 -> 245;
            case 254 -> 54;
            default -> 169;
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
