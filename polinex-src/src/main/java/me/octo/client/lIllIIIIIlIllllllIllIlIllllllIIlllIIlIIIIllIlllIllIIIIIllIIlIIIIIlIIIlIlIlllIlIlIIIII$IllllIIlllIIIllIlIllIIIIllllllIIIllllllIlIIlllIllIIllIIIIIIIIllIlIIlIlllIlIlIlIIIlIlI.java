package me.octo.client;

public final class lIllIIIIIlIllllllIllIlIllllllIIlllIIlIIIIllIlllIllIIIIIllIIlIIIIIlIIIlIlIlllIlIlIIIII$IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI extends me.octo.client.IllIIIIlIlIllllIIIllIllIIIIIlIIllIIIlIIIIllIlIIlIIIIIIIllIIIIIllIlIllIIIIIIlIlllllIII {
    private static java.lang.String[] f;
    private static java.lang.String[] g;
    lIllIIIIIlIllllllIllIlIllllllIIlllIIlIIIIllIlllIllIIIIIllIIlIIIIIlIIIlIlIlllIlIlIIIII$IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI() {
        super("Aspect Ratio", "Target horizontal aspect ratio.", 0.5F, 3.0F, 1.333F, 0.001F, 3);
    }

    @Override
    public void r() {
       String var1 = me.octo.client.lIIllIlllllllIIlIllIIIIIIllIlIlllIIIIlIIlIllIlllIllIllIlIlllIlIIlIIIlIIIlllIIllllIIIl.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll.l();
       boolean var2 = lIllIIIIIlIllllllIllIlIllllllIIlllIIlIIIIllIlllIllIIIIIllIIlIIIIIlIIIlIlIlllIlIlIIIII.c();
       if (var1 == null && (var2 || lIllIIIIIlIllllllIllIlIllllllIIlllIIlIIIIllIlllIllIIIIIllIIlIIIIIlIIIlIlIlllIlIlIIIII.a().z() == 7)) {
          return;
       }
       lIllIIIIIlIllllllIllIlIllllllIIlllIIlIIIIllIlllIllIIIIIllIIlIIIIIlIIIlIlIlllIlIlIIIII.a().d(7);
    }

    @Override
    public boolean b() {
       String var1 = me.octo.client.lIIllIlllllllIIlIllIIIIIIllIlIlllIIIIlIIlIllIlllIllIllIlIlllIlIIlIIIlIIIlllIIllllIIIl.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll.l();
       int var2 = lIllIIIIIlIllllllIllIlIllllllIIlllIIlIIIIllIlllIllIIIIIllIIlIIIIIlIIIlIlIlllIlIlIIIII.a().z();
       return var1 != null ? (var2 & 1) != 0 : var2 == 7;
    }

    private static String c(int n, int n2) {
        int n3 = (n ^ 0xFFFF9DD6) & 0xFFFF;
        if (g[n3] == null) {
            int n4;
            char[] cArray = f[n3].toCharArray();
            int n5 = switch (cArray[0] & 0xFF) {
                case 0 -> 101;
                case 1 -> 81;
                case 2 -> 226;
                case 3 -> 227;
                case 4 -> 160;
                case 5 -> 93;
                case 6 -> 252;
                case 7 -> 91;
                case 8 -> 44;
                case 9 -> 50;
                case 10 -> 175;
                case 11 -> 176;
                case 12 -> 164;
                case 13 -> 80;
                case 14 -> 72;
                case 15 -> 57;
                case 16 -> 195;
                case 17 -> 112;
                case 18 -> 22;
                case 19 -> 28;
                case 20 -> 43;
                case 21 -> 246;
                case 22 -> 51;
                case 23 -> 165;
                case 24 -> 189;
                case 25 -> 118;
                case 26 -> 27;
                case 27 -> 46;
                case 28 -> 1;
                case 29 -> 106;
                case 30 -> 38;
                case 31 -> 86;
                case 32 -> 37;
                case 33 -> 82;
                case 34 -> 102;
                case 35 -> 105;
                case 36 -> 56;
                case 37 -> 152;
                case 38 -> 90;
                case 39 -> 172;
                case 40 -> 159;
                case 41 -> 49;
                case 42 -> 173;
                case 43 -> 79;
                case 44 -> 240;
                case 45 -> 45;
                case 46 -> 187;
                case 47 -> 137;
                case 48 -> 213;
                case 49 -> 130;
                case 50 -> 131;
                case 51 -> 244;
                case 52 -> 42;
                case 53 -> 219;
                case 54 -> 239;
                case 55 -> 115;
                case 56 -> 108;
                case 57 -> 25;
                case 58 -> 135;
                case 59 -> 99;
                case 60 -> 157;
                case 61 -> 59;
                case 62 -> 55;
                case 63 -> 138;
                case 64 -> 97;
                case 65 -> 229;
                case 66 -> 87;
                case 67 -> 126;
                case 68 -> 15;
                case 69 -> 237;
                case 70 -> 103;
                case 71 -> 217;
                case 72 -> 207;
                case 73 -> 75;
                case 74 -> 155;
                case 75 -> 214;
                case 76 -> 9;
                case 77 -> 32;
                case 78 -> 36;
                case 79 -> 144;
                case 80 -> 7;
                case 81 -> 0;
                case 82 -> 221;
                case 83 -> 168;
                case 84 -> 161;
                case 85 -> 76;
                case 86 -> 190;
                case 87 -> 142;
                case 88 -> 216;
                case 89 -> 149;
                case 90 -> 4;
                case 91 -> 223;
                case 92 -> 254;
                case 93 -> 156;
                case 94 -> 230;
                case 95 -> 201;
                case 96 -> 233;
                case 97 -> 62;
                case 98 -> 111;
                case 99 -> 3;
                case 100 -> 121;
                case 101 -> 151;
                case 102 -> 248;
                case 103 -> 153;
                case 104 -> 162;
                case 105 -> 124;
                case 106 -> 211;
                case 107 -> 167;
                case 108 -> 184;
                case 109 -> 71;
                case 110 -> 133;
                case 111 -> 6;
                case 112 -> 95;
                case 113 -> 249;
                case 114 -> 58;
                case 115 -> 128;
                case 116 -> 203;
                case 117 -> 74;
                case 118 -> 250;
                case 119 -> 96;
                case 120 -> 224;
                case 121 -> 146;
                case 122 -> 182;
                case 123 -> 70;
                case 124 -> 197;
                case 125 -> 23;
                case 126 -> 123;
                case 127 -> 247;
                case 128 -> 13;
                case 129 -> 169;
                case 130 -> 89;
                case 131 -> 63;
                case 132 -> 139;
                case 133 -> 67;
                case 134 -> 39;
                case 135 -> 117;
                case 136 -> 191;
                case 137 -> 186;
                case 138 -> 2;
                case 139 -> 84;
                case 140 -> 24;
                case 141 -> 215;
                case 142 -> 141;
                case 143 -> 116;
                case 144 -> 154;
                case 145 -> 243;
                case 146 -> 18;
                case 147 -> 242;
                case 148 -> 171;
                case 149 -> 205;
                case 150 -> 83;
                case 151 -> 204;
                case 152 -> 150;
                case 153 -> 198;
                case 154 -> 192;
                case 155 -> 158;
                case 156 -> 231;
                case 157 -> 94;
                case 158 -> 14;
                case 159 -> 92;
                case 160 -> 54;
                case 161 -> 185;
                case 162 -> 60;
                case 163 -> 234;
                case 164 -> 255;
                case 165 -> 145;
                case 166 -> 127;
                case 167 -> 73;
                case 168 -> 48;
                case 169 -> 196;
                case 170 -> 241;
                case 171 -> 47;
                case 172 -> 110;
                case 173 -> 114;
                case 174 -> 178;
                case 175 -> 77;
                case 176 -> 17;
                case 177 -> 125;
                case 178 -> 40;
                case 179 -> 174;
                case 180 -> 245;
                case 181 -> 11;
                case 182 -> 88;
                case 183 -> 129;
                case 184 -> 78;
                case 185 -> 218;
                case 186 -> 202;
                case 187 -> 30;
                case 188 -> 238;
                case 189 -> 188;
                case 190 -> 136;
                case 191 -> 210;
                case 192 -> 21;
                case 193 -> 193;
                case 194 -> 163;
                case 195 -> 206;
                case 196 -> 10;
                case 197 -> 179;
                case 198 -> 85;
                case 199 -> 33;
                case 200 -> 147;
                case 201 -> 20;
                case 202 -> 251;
                case 203 -> 41;
                case 204 -> 66;
                case 205 -> 52;
                case 206 -> 104;
                case 207 -> 113;
                case 208 -> 222;
                case 209 -> 132;
                case 210 -> 220;
                case 211 -> 209;
                case 212 -> 26;
                case 213 -> 170;
                case 214 -> 199;
                case 215 -> 61;
                case 216 -> 148;
                case 217 -> 69;
                case 218 -> 166;
                case 219 -> 253;
                case 220 -> 119;
                case 221 -> 235;
                case 222 -> 181;
                case 223 -> 183;
                case 224 -> 8;
                case 225 -> 53;
                case 226 -> 12;
                case 227 -> 122;
                case 228 -> 200;
                case 229 -> 35;
                case 230 -> 177;
                case 231 -> 236;
                case 232 -> 16;
                case 233 -> 134;
                case 234 -> 194;
                case 235 -> 208;
                case 236 -> 225;
                case 237 -> 5;
                case 238 -> 143;
                case 239 -> 140;
                case 240 -> 107;
                case 241 -> 100;
                case 242 -> 98;
                case 243 -> 29;
                case 244 -> 180;
                case 245 -> 65;
                case 246 -> 109;
                case 247 -> 228;
                case 248 -> 31;
                case 249 -> 64;
                case 250 -> 212;
                case 251 -> 19;
                case 252 -> 34;
                case 253 -> 232;
                case 254 -> 120;
                default -> 68;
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
            g[n3] = new String(cArray).intern();
        }
        return g[n3];
    }
    static {
        f = null;
        g = null;
    }
}
