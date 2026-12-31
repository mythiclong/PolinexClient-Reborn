package me.octo.client.events;

import java.lang.annotation.ElementType;
import java.lang.annotation.RetentionPolicy;
import kotlin.annotation.AnnotationRetention;
import kotlin.annotation.AnnotationTarget;
import kotlin.annotation.Retention;
import kotlin.annotation.Target;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import me.octo.client.events.impl.base.EventPriority;
import me.octo.client.utils.lllIlIIllIlIIIIIllllIllIlllllIlIIIIIIlIlIllIIlIIlllIllIlllllIIIIIIlIIIIIlIllllIlllIll;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public abstract class llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll {
   private boolean IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl;
   @NotNull
   private llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll.IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII;
   @Nullable
   private EventPriority IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl;
   @JvmField
   @NotNull
   public me.octo.client.events.impl.base.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI;
   private static int[] IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII;
   private static String[] a;
   private static String[] b;

   public llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll() {
      this.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII = llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll.IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII;
      this.lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI = me.octo.client.events.impl.base.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl;
      this.h();
   }

   @Nullable
   public final EventPriority a() {
      return this.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl;
   }

   public final void a(@Nullable EventPriority var1) {
      this.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl = var1;
   }

   public final boolean b() {
      try {
         if (this.lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI
            == me.octo.client.events.impl.base.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl
            )
          {
            return true;
         }
      } catch (IllegalArgumentException var1) {
         throw (RuntimeException)a(var1);
      }

      return false;
   }

   public final boolean c() {
      int[] var1 = j();

      try {
         boolean var10000 = this.b();
         if (var1 == null) {
            return var10000;
         }

         if (!var10000) {
            return true;
         }
      } catch (IllegalArgumentException var2) {
         throw (RuntimeException)a(var2);
      }

      return false;
   }

   public boolean d() {
      return this.getClass()
         .isAnnotationPresent(
            me.octo.client.events.impl.base.annotations.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll.class
         );
   }

   public final boolean e() {
      return this.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl;
   }

   public final void a(boolean var1) {
      int[] var2 = j();

      label22: {
         llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll var10000;
         label21: {
            try {
               var10000 = this;
               if (var2 == null) {
                  break label21;
               }

               if (!this.d()) {
                  break label22;
               }
            } catch (IllegalArgumentException var4) {
               throw (RuntimeException)a(var4);
            }

            var10000 = this;
         }

         var10000.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl = var1;
         return;
      }

      boolean var3 = false;
      short var6 = 21972;
      short var10001 = 4811;
      String var5 = "Attempted to cancel a uncancelable event";
      throw new IllegalArgumentException(var5.toString());
   }

   public boolean f() {
      return false;
   }

   @NotNull
   public final llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll.IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll g() {
      return this.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII;
   }

   public final void a(
      @NotNull llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll.IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll var1
   ) {
      short var10001 = 21971;
      short var10002 = 11308;
      Intrinsics.checkNotNullParameter(var1, "value");
      this.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII = var1;
   }

   protected void h() {
   }

   @NotNull
   public final llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll a(
      @NotNull me.octo.client.events.impl.base.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll var1
   ) {
      j();
      Intrinsics.checkNotNullParameter(var1, "s");

      try {
         this.lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI = var1;
         if (lllIlIIllIlIIIIIllllIllIlllllIlIIIIIIlIlIllIIlIIlllIllIlllllIIIIIIlIIIIIlIllllIlllIll.f() == null) {
            b(new int[4]);
         }

         return this;
      } catch (IllegalArgumentException var3) {
         throw (RuntimeException)a(var3);
      }
   }

   @Nullable
   public final EventPriority i() {
      return this.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl;
   }

   public final void b(@NotNull EventPriority param1) {
      int[] var2 = j();
      Intrinsics.checkNotNullParameter(param1, "value");
      EventPriority current = var2 == null ? null : this.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl;
      int var3 = current == null ? -1 : current.ordinal();
      if (var2 != null && var3 == param1.ordinal()) {
         return;
      }
      if (var3 >= param1.ordinal()) {
         // The original diagnostic reads the current priority twice.
         EventPriority first = this.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl;
         EventPriority second = this.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl;
         String message = "Attempted to set event phase to " + first + " when already " + second;
         throw new IllegalArgumentException(message.toString());
      }

      this.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl = param1;
      if (var2 == null) {
         lllIlIIllIlIIIIIllllIllIlllllIlIIIIIIlIlIllIIlIIlllIllIlllllIIIIIIlIIIIIlIllllIlllIll.b(new lllIlIIllIlIIIIIllllIllIlllllIlIIIIIIlIlIllIIlIIlllIllIlllllIIIIIIlIIIIIlIllllIlllIll[2]);
      }
   }

   public static void b(int[] var0) {
      IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII = var0;
   }

   public static int[] j() {
      return IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII;
   }

   private static IllegalArgumentException a(IllegalArgumentException var0) {
      return var0;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static {
      char[] var21 = null; // PX-FIX
   pxClinit: {
      String[] var5 = new String[5];
      int[] var10000 = new int[3];
      int var3 = 0;
      b(var10000);
      String var2 = "fÅ\u0099¶\u0088rmAL\u0089\u0084VWó¿hV\u0003´Ñ\u0088\u0093í°`%\u0007DÉJ:\u0002\u0005\u0011å¾\u0015\u007f\u000e||\u008bâV¨ÀIXåÇ=Ñ§";
      int var4 = "fÅ\u0099¶\u0088rmAL\u0089\u0084VWó¿hV\u0003´Ñ\u0088\u0093í°`%\u0007DÉJ:\u0002\u0005\u0011å¾\u0015\u007f\u000e||\u008bâV¨ÀIXåÇ=Ñ§".length();
      char var1 = ' ';
      int var8 = -1;

      label52:
      while (true) {
         byte var9 = 47;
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
                     case 0 -> 117;
                     case 1 -> 120;
                     case 2 -> 44;
                     case 3 -> 84;
                     case 4 -> 99;
                     case 5 -> 93;
                     default -> 110;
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
                     a = var5;
                     b = new String[5];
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

                  var2 = "\u0014\u000eD2z(\u00ad^º\u009f¶\rðô¥eã\u0091áA7lÚ\u0080N¾Û\u009dfë¿ÉÑ\u0085²öì\u0096ÊÞ\n96\u0099Ûø";
                  var4 = "\u0014\u000eD2z(\u00ad^º\u009f¶\rðô¥eã\u0091áA7lÚ\u0080N¾Û\u009dfë¿ÉÑ\u0085²öì\u0096ÊÞ\n96\u0099Ûø".length();
                  var1 = 5;
                  var8 = -1;
            }

            var9 = 127;
            var10001 = var2.substring(++var8, var8 + var1);
            var10002 = 0;
         }
      }
   }
}

   private static String a(int var0, int var1) {
      int var2 = (var0 ^ 21968) & 65535;
      if (b[var2] == null) {
         char[] var3 = a[var2].toCharArray();

         short var4 = switch (var3[0] & 0xFF) {
            case 0 -> 113;
            case 1 -> 214;
            case 2 -> 121;
            case 3 -> 32;
            case 4 -> 174;
            case 5 -> 42;
            case 6 -> 73;
            case 7 -> 83;
            case 8 -> 132;
            case 9 -> 212;
            case 10 -> 6;
            case 11 -> 160;
            case 12 -> 48;
            case 13 -> 92;
            case 14 -> 105;
            case 15 -> 201;
            case 16 -> 180;
            case 17 -> 86;
            case 18 -> 67;
            case 19 -> 188;
            case 20 -> 152;
            case 21 -> 54;
            case 22 -> 101;
            case 23 -> 82;
            case 24 -> 231;
            case 25 -> 71;
            case 26 -> 60;
            case 27 -> 140;
            case 28 -> 109;
            case 29 -> 22;
            case 30 -> 196;
            case 31 -> 16;
            case 32 -> 222;
            case 33 -> 15;
            case 34 -> 58;
            case 35 -> 143;
            case 36 -> 198;
            case 37 -> 255;
            case 38 -> 30;
            case 39 -> 11;
            case 40 -> 151;
            case 41 -> 224;
            case 42 -> 200;
            case 43 -> 77;
            case 44 -> 161;
            case 45 -> 127;
            case 46 -> 65;
            case 47 -> 230;
            case 48 -> 221;
            case 49 -> 25;
            case 50 -> 232;
            case 51 -> 90;
            case 52 -> 169;
            case 53 -> 163;
            case 54 -> 49;
            case 55 -> 189;
            case 56 -> 249;
            case 57 -> 235;
            case 58 -> 27;
            case 59 -> 46;
            case 60 -> 187;
            case 61 -> 158;
            case 62 -> 41;
            case 63 -> 75;
            case 64 -> 239;
            case 65 -> 213;
            case 66 -> 53;
            case 67 -> 17;
            case 68 -> 166;
            case 69 -> 194;
            case 70 -> 104;
            case 71 -> 120;
            case 72 -> 20;
            case 73 -> 103;
            case 74 -> 136;
            case 75 -> 111;
            case 76 -> 185;
            case 77 -> 203;
            case 78 -> 119;
            case 79 -> 28;
            case 80 -> 81;
            case 81 -> 193;
            case 82 -> 8;
            case 83 -> 51;
            case 84 -> 115;
            case 85 -> 21;
            case 86 -> 234;
            case 87 -> 228;
            case 88 -> 78;
            case 89 -> 126;
            case 90 -> 106;
            case 91 -> 89;
            case 92 -> 182;
            case 93 -> 139;
            case 94 -> 110;
            case 95 -> 210;
            case 96 -> 248;
            case 97 -> 183;
            case 98 -> 184;
            case 99 -> 10;
            case 100 -> 69;
            case 101 -> 173;
            case 102 -> 63;
            case 103 -> 98;
            case 104 -> 13;
            case 105 -> 26;
            case 106 -> 254;
            case 107 -> 59;
            case 108 -> 149;
            case 109 -> 137;
            case 110 -> 129;
            case 111 -> 117;
            case 112 -> 178;
            case 113 -> 197;
            case 114 -> 40;
            case 115 -> 167;
            case 116 -> 252;
            case 117 -> 35;
            case 118 -> 19;
            case 119 -> 215;
            case 120 -> 130;
            case 121 -> 116;
            case 122 -> 95;
            case 123 -> 146;
            case 124 -> 156;
            case 125 -> 153;
            case 126 -> 218;
            case 127 -> 251;
            case 128 -> 233;
            case 129 -> 226;
            case 130 -> 168;
            case 131 -> 124;
            case 132 -> 47;
            case 133 -> 80;
            case 134 -> 209;
            case 135 -> 9;
            case 136 -> 164;
            case 137 -> 243;
            case 138 -> 190;
            case 139 -> 24;
            case 140 -> 133;
            case 141 -> 61;
            case 142 -> 4;
            case 143 -> 199;
            case 144 -> 62;
            case 145 -> 87;
            case 146 -> 5;
            case 147 -> 88;
            case 148 -> 236;
            case 149 -> 99;
            case 150 -> 135;
            case 151 -> 37;
            case 152 -> 107;
            case 153 -> 172;
            case 154 -> 216;
            case 155 -> 247;
            case 156 -> 12;
            case 157 -> 244;
            case 158 -> 159;
            case 159 -> 241;
            case 160 -> 56;
            case 161 -> 138;
            case 162 -> 208;
            case 163 -> 207;
            case 164 -> 50;
            case 165 -> 165;
            case 166 -> 205;
            case 167 -> 229;
            case 168 -> 154;
            case 169 -> 66;
            case 170 -> 175;
            case 171 -> 68;
            case 172 -> 74;
            case 173 -> 242;
            case 174 -> 76;
            case 175 -> 155;
            case 176 -> 3;
            case 177 -> 122;
            case 178 -> 142;
            case 179 -> 44;
            case 180 -> 93;
            case 181 -> 206;
            case 182 -> 176;
            case 183 -> 128;
            case 184 -> 91;
            case 185 -> 150;
            case 186 -> 112;
            case 187 -> 223;
            case 188 -> 219;
            case 189 -> 177;
            case 190 -> 245;
            case 191 -> 131;
            case 192 -> 108;
            case 193 -> 100;
            case 194 -> 246;
            case 195 -> 250;
            case 196 -> 33;
            case 197 -> 253;
            case 198 -> 134;
            case 199 -> 14;
            case 200 -> 181;
            case 201 -> 70;
            case 202 -> 123;
            case 203 -> 45;
            case 204 -> 240;
            case 205 -> 157;
            case 206 -> 162;
            case 207 -> 52;
            case 208 -> 97;
            case 209 -> 125;
            case 210 -> 191;
            case 211 -> 237;
            case 212 -> 2;
            case 213 -> 147;
            case 214 -> 102;
            case 215 -> 238;
            case 216 -> 148;
            case 217 -> 57;
            case 218 -> 227;
            case 219 -> 171;
            case 220 -> 84;
            case 221 -> 145;
            case 222 -> 85;
            case 223 -> 34;
            case 224 -> 204;
            case 225 -> 72;
            case 226 -> 186;
            case 227 -> 7;
            case 228 -> 195;
            case 229 -> 179;
            case 230 -> 141;
            case 231 -> 94;
            case 232 -> 23;
            case 233 -> 192;
            case 234 -> 114;
            case 235 -> 55;
            case 236 -> 96;
            case 237 -> 211;
            case 238 -> 64;
            case 239 -> 0;
            case 240 -> 18;
            case 241 -> 38;
            case 242 -> 170;
            case 243 -> 1;
            case 244 -> 220;
            case 245 -> 79;
            case 246 -> 144;
            case 247 -> 31;
            case 248 -> 43;
            case 249 -> 29;
            case 250 -> 217;
            case 251 -> 225;
            case 252 -> 118;
            case 253 -> 36;
            case 254 -> 202;
            default -> 39;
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

   public static enum IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll {
      IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl,
      lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII,
      IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl;

      public static llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll.IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll[] a() {
         return (llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll.IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll[])lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI.clone();
      }

      public static llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll.IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll a(
         String var0
      ) {
         return Enum.valueOf(
            llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll.IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll.class,
            var0
         );
      }

      @NotNull
      public static EnumEntries<llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll.IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll> b() {
         return IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII;
      }

      // $VF: Irreducible bytecode was duplicated to produce valid code
      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      private static IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll[] lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI = c();
      private static EnumEntries IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII = kotlin.enums.EnumEntriesKt.enumEntries(lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI);
      private static final IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll[] c() {
         return new IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll[]{IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl, lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII, IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl};
      }

   }

   @Retention(AnnotationRetention.RUNTIME)
   @Target(
      allowedTargets = {AnnotationTarget.CLASS}
   )
   @java.lang.annotation.Retention(RetentionPolicy.RUNTIME)
   @java.lang.annotation.Target({ElementType.TYPE})
   public @interface IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI {
   }
}
