package me.octo.client;

public final class lIlIIlIlIlIlllIlllIIlllIlIllIIIIIlllIIIIllIIlllIlllllllIllIllIIIIlllIIlIIllIlllIIIlll$llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll extends me.octo.client.IllIllIIIIIlIIlllIIIIIIIIlIllIlllIllIllIlIIIIIlIIlIlllIlllllIIIlIIIllIllIlIIIIIIlllIl {
    private static java.lang.String[] j;
    private static java.lang.String[] k;

    lIlIIlIlIlIlllIlllIIlllIlIllIIIIIlllIIIIllIIlllIlllllllIllIllIIIIlllIIlIIllIlllIIIlll$llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll(java.lang.String[] p0) {
        super("Sound File", "Select a sound file from polinex/sounds/", p0, 0, 8, null);
    }

    @Override
    public boolean b() {
        return me.octo.client.lIlIIlIlIlIlllIlllIIlllIlIllIIIIIlllIIIIllIIlllIlllllllIllIllIIIIlllIIlIIllIlllIIIlll.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.c().al();
    }
    private static String e(int n, int n2) {
        int n3 = (n ^ 0x5FF) & 0xFFFF;
        if (k[n3] == null) {
            int n4;
            char[] cArray = j[n3].toCharArray();
            int n5 = switch (cArray[0] & 0xFF) {
                case 0 -> 214;
                case 1 -> 61;
                case 2 -> 106;
                case 3 -> 182;
                case 4 -> 118;
                case 5 -> 228;
                case 6 -> 193;
                case 7 -> 6;
                case 8 -> 213;
                case 9 -> 38;
                case 10 -> 23;
                case 11 -> 97;
                case 12 -> 71;
                case 13 -> 53;
                case 14 -> 66;
                case 15 -> 116;
                case 16 -> 175;
                case 17 -> 253;
                case 18 -> 140;
                case 19 -> 81;
                case 20 -> 244;
                case 21 -> 42;
                case 22 -> 52;
                case 23 -> 59;
                case 24 -> 43;
                case 25 -> 132;
                case 26 -> 112;
                case 27 -> 80;
                case 28 -> 19;
                case 29 -> 135;
                case 30 -> 73;
                case 31 -> 251;
                case 32 -> 162;
                case 33 -> 95;
                case 34 -> 36;
                case 35 -> 104;
                case 36 -> 113;
                case 37 -> 194;
                case 38 -> 0;
                case 39 -> 28;
                case 40 -> 130;
                case 41 -> 57;
                case 42 -> 84;
                case 43 -> 138;
                case 44 -> 211;
                case 45 -> 249;
                case 46 -> 199;
                case 47 -> 243;
                case 48 -> 188;
                case 49 -> 239;
                case 50 -> 236;
                case 51 -> 139;
                case 52 -> 127;
                case 53 -> 216;
                case 54 -> 24;
                case 55 -> 217;
                case 56 -> 37;
                case 57 -> 74;
                case 58 -> 120;
                case 59 -> 219;
                case 60 -> 40;
                case 61 -> 79;
                case 62 -> 252;
                case 63 -> 227;
                case 64 -> 231;
                case 65 -> 206;
                case 66 -> 21;
                case 67 -> 48;
                case 68 -> 149;
                case 69 -> 103;
                case 70 -> 51;
                case 71 -> 69;
                case 72 -> 78;
                case 73 -> 62;
                case 74 -> 204;
                case 75 -> 222;
                case 76 -> 229;
                case 77 -> 195;
                case 78 -> 83;
                case 79 -> 207;
                case 80 -> 184;
                case 81 -> 250;
                case 82 -> 196;
                case 83 -> 89;
                case 84 -> 128;
                case 85 -> 186;
                case 86 -> 174;
                case 87 -> 35;
                case 88 -> 15;
                case 89 -> 31;
                case 90 -> 34;
                case 91 -> 215;
                case 92 -> 125;
                case 93 -> 14;
                case 94 -> 171;
                case 95 -> 205;
                case 96 -> 191;
                case 97 -> 96;
                case 98 -> 119;
                case 99 -> 157;
                case 100 -> 242;
                case 101 -> 202;
                case 102 -> 208;
                case 103 -> 177;
                case 104 -> 152;
                case 105 -> 88;
                case 106 -> 137;
                case 107 -> 87;
                case 108 -> 245;
                case 109 -> 198;
                case 110 -> 47;
                case 111 -> 124;
                case 112 -> 143;
                case 113 -> 82;
                case 114 -> 122;
                case 115 -> 126;
                case 116 -> 3;
                case 117 -> 129;
                case 118 -> 148;
                case 119 -> 72;
                case 120 -> 117;
                case 121 -> 77;
                case 122 -> 68;
                case 123 -> 155;
                case 124 -> 115;
                case 125 -> 76;
                case 126 -> 247;
                case 127 -> 11;
                case 128 -> 44;
                case 129 -> 248;
                case 130 -> 107;
                case 131 -> 98;
                case 132 -> 1;
                case 133 -> 238;
                case 134 -> 234;
                case 135 -> 133;
                case 136 -> 105;
                case 137 -> 100;
                case 138 -> 90;
                case 139 -> 197;
                case 140 -> 93;
                case 141 -> 235;
                case 142 -> 13;
                case 143 -> 12;
                case 144 -> 150;
                case 145 -> 108;
                case 146 -> 210;
                case 147 -> 151;
                case 148 -> 153;
                case 149 -> 114;
                case 150 -> 232;
                case 151 -> 33;
                case 152 -> 180;
                case 153 -> 39;
                case 154 -> 181;
                case 155 -> 54;
                case 156 -> 8;
                case 157 -> 241;
                case 158 -> 201;
                case 159 -> 134;
                case 160 -> 220;
                case 161 -> 29;
                case 162 -> 86;
                case 163 -> 63;
                case 164 -> 131;
                case 165 -> 65;
                case 166 -> 2;
                case 167 -> 156;
                case 168 -> 45;
                case 169 -> 254;
                case 170 -> 41;
                case 171 -> 94;
                case 172 -> 154;
                case 173 -> 237;
                case 174 -> 165;
                case 175 -> 25;
                case 176 -> 5;
                case 177 -> 223;
                case 178 -> 67;
                case 179 -> 170;
                case 180 -> 166;
                case 181 -> 46;
                case 182 -> 30;
                case 183 -> 240;
                case 184 -> 224;
                case 185 -> 200;
                case 186 -> 56;
                case 187 -> 17;
                case 188 -> 183;
                case 189 -> 189;
                case 190 -> 145;
                case 191 -> 10;
                case 192 -> 9;
                case 193 -> 70;
                case 194 -> 147;
                case 195 -> 58;
                case 196 -> 111;
                case 197 -> 172;
                case 198 -> 173;
                case 199 -> 185;
                case 200 -> 110;
                case 201 -> 187;
                case 202 -> 246;
                case 203 -> 7;
                case 204 -> 101;
                case 205 -> 55;
                case 206 -> 203;
                case 207 -> 233;
                case 208 -> 50;
                case 209 -> 109;
                case 210 -> 75;
                case 211 -> 225;
                case 212 -> 121;
                case 213 -> 209;
                case 214 -> 136;
                case 215 -> 167;
                case 216 -> 27;
                case 217 -> 255;
                case 218 -> 212;
                case 219 -> 26;
                case 220 -> 102;
                case 221 -> 49;
                case 222 -> 190;
                case 223 -> 163;
                case 224 -> 32;
                case 225 -> 176;
                case 226 -> 161;
                case 227 -> 230;
                case 228 -> 178;
                case 229 -> 20;
                case 230 -> 192;
                case 231 -> 179;
                case 232 -> 64;
                case 233 -> 218;
                case 234 -> 146;
                case 235 -> 16;
                case 236 -> 60;
                case 237 -> 144;
                case 238 -> 99;
                case 239 -> 4;
                case 240 -> 169;
                case 241 -> 85;
                case 242 -> 221;
                case 243 -> 158;
                case 244 -> 159;
                case 245 -> 18;
                case 246 -> 142;
                case 247 -> 91;
                case 248 -> 226;
                case 249 -> 141;
                case 250 -> 164;
                case 251 -> 22;
                case 252 -> 160;
                case 253 -> 92;
                case 254 -> 123;
                default -> 168;
            };
            int n6 = (n2 & 0xFF) - n5;
            if (n6 < 0) {
                n6 += 256;
            }
            if ((n4 = ((n2 & 0xFFFF) >>> 8) - n5) < 0) {
                n4 += 256;
            }
            int n7 = 0;
            while (n7 < cArray.length) {
                int n8 = n7 % 2;
                int n9 = n7;
                char[] cArray2 = cArray;
                char c = cArray[n9];
                if (n8 == 0) {
                    cArray2[n9] = (char)(c ^ n6);
                    n6 = ((n6 >>> 3 | n6 << 5) ^ cArray[n7]) & 0xFF;
                } else {
                    cArray2[n9] = (char)(c ^ n4);
                    n4 = ((n4 >>> 3 | n4 << 5) ^ cArray[n7]) & 0xFF;
                }
                ++n7;
            }
            k[n3] = new String(cArray).intern();
        }
        return k[n3];
    }
    static {
       String[] var5 = new String[2];
       int var3 = 0;
       String var2 = "Û¶\u008e\u0018\u0081\u0003!.\u008d](\u009eÐ?\u0094\u008a¬Á\rw&\u0087C\u009fhsÈ\u009aý\u009dý£êúµßé3\u0090\u008eÖI# ã\u001e\u0017dä~´";
       int var4 = "Û¶\u008e\u0018\u0081\u0003!.\u008d](\u009eÐ?\u0094\u008a¬Á\rw&\u0087C\u009fhsÈ\u009aý\u009dý£êúµßé3\u0090\u008eÖI# ã\u001e\u0017dä~´"
          .length();
       char var1 = '\n';
       int var0 = -1;

       while (true) {
          char[] var10002;
          label38: {
             char[] var10003 = var2.substring(++var0, var0 + var1).toCharArray();
             int var10004 = var10003.length;
             int var6 = 0;
             byte var13 = 96;
             var10002 = var10003;
             int var8 = var10004;
             byte var16;
             char[] var10005;
             int var10006;
             if (var10004 <= 1) {
                var10005 = var10003;
                var16 = 96;
                var10006 = var6;
             } else {
                var13 = 96;
                var8 = var10004;
                if (var10004 <= var6) {
                   break label38;
                }

                var10005 = var10003;
                var16 = 96;
                var10006 = var6;
             }

             while (true) {
                var10005[var10006] = (char)(var10005[var10006] ^ var16 ^ switch (var6 % 7) {
                   case 0 -> 15;
                   case 1 -> 73;
                   case 2 -> 52;
                   case 3 -> 103;
                   case 4 -> 5;
                   case 5 -> 3;
                   default -> 115;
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
             j = var5;
             k = new String[2];
             break; // PX-FIX
          }

          var1 = var2.charAt(var0);
       }
    }
}
