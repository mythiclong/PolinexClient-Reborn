package me.octo.client;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.encoding.CompositeDecoder;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.internal.GeneratedSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.UnknownFieldException;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.DoubleSerializer;
import kotlinx.serialization.internal.IntSerializer;
import kotlinx.serialization.internal.StringSerializer;
import kotlinx.serialization.builtins.BuiltinSerializersKt;

@Serializable
public final class IllIIlllIllIllIIlIlllIIIIIIIlIlIIIlIlIlIIllIlIllIllllllIlIlIlIllIIllIlIIIllllIlIllIIl
   implements lllIlIIllIIlIlIlIllIllIIlIllIIlIlllIIlIIlIIIIlIIlIIIlIlIIlIIIlIIllllIIIIIllllllIIllll {

   @NotNull
   public static IllIIlllIllIllIIlIlllIIIIIIIlIlIIIlIlIlIIllIlIllIllllllIlIlIlIllIIllIlIIIllllIlIllIIl.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl;
   @NotNull
   private final String lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII;
   @NotNull
   private final String IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl;
   private final int lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI;
   @Nullable
   private Double IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII;
   @Nullable
   private Double IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI;
   private static String[] a;
   private static String[] b;

   public IllIIlllIllIllIIlIlllIIIIIIIlIlIIIlIlIlIIllIlIllIllllllIlIlIlIllIIllIlIIIllllIlIllIIl(
      @NotNull String var1, @NotNull String var2, int var3, @Nullable Double var4, @Nullable Double var5
   ) {
      short var10001 = 31755;
      short var10002 = -1690;
      Intrinsics.checkNotNullParameter(var1, "id");
      var10001 = 31758;
      var10002 = -24964;
      Intrinsics.checkNotNullParameter(var2, "displayName");
      super();
      this.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII = var1;
      this.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl = var2;
      this.lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI = var3;
      this.IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII = var4;
      this.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI = var5;
   }

   @NotNull
   @Override
   public String a() {
      return this.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII;
   }

   @NotNull
   @Override
   public String b() {
      return this.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl;
   }

   @Override
   public int d() {
      return this.lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI;
   }

   @Nullable
   @Override
   public Double c() {
      return this.IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII;
   }

   @Override
   public void a(@Nullable Double var1) {
      this.IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII = var1;
   }

   @Nullable
   @Override
   public Double e() {
      return this.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI;
   }

   @Override
   public void b(@Nullable Double var1) {
      this.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI = var1;
   }

   @NotNull
   public final String k() {
      return this.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII;
   }

   @NotNull
   public final String l() {
      return this.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl;
   }

   public final int m() {
      return this.lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI;
   }

   @Nullable
   public final Double n() {
      return this.IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII;
   }

   @Nullable
   public final Double o() {
      return this.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI;
   }

   @NotNull
   public final IllIIlllIllIllIIlIlllIIIIIIIlIlIIIlIlIlIIllIlIllIllllllIlIlIlIllIIllIlIIIllllIlIllIIl a(
      @NotNull String var1, @NotNull String var2, int var3, @Nullable Double var4, @Nullable Double var5
   ) {
      short var10001 = 31759;
      short var10002 = -10057;
      Intrinsics.checkNotNullParameter(var1, "id");
      var10001 = 31753;
      var10002 = -18158;
      Intrinsics.checkNotNullParameter(var2, "displayName");
      return new IllIIlllIllIllIIlIlllIIIIIIIlIlIIIlIlIlIIllIlIllIllllllIlIlIlIllIIllIlIIIllllIlIllIIl(var1, var2, var3, var4, var5);
   }

   @NotNull
   @Override
   public String toString() {
      short var10000 = 31752;
      Double var1 = this.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI;
      Double var2 = this.IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII;
      int var3 = this.lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI;
      String var4 = this.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl;
      String var5 = this.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII;
      short var10001 = 18905;
      short var10002 = 31757;
      short var10003 = -10330;
      short var10004 = 31748;
      short var10005 = -24850;
      short var10006 = 31756;
      short var10007 = 11780;
      short var10008 = 31754;
      short var10009 = -24342;
      return "MuseumRarity(id=" + var5 + ", displayName=" + var4 + ", xp=" + var3 + ", price=" + var2 + ", pricePerXP=" + var1 + ")";
   }

   @Override
   public int hashCode() {
      String var1;
      int var6;
      int var8;
      label25: {
         String var10000 = lIIlIIIIIIlIIlIIIIlIIIlllIlllIIIllIllIllIlIIlIlIIIIllIIllIIIIlIIllllIIlIllIlIllllIlll.g();
         int var2 = this.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII.hashCode();
         var1 = var10000;
         var2 = var2 * 31 + this.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl.hashCode();
         var2 = var2 * 31 + Integer.hashCode(this.lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI);
         var6 = var2 * 31;
         Double var10001 = this.IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII;
         if (var1 != null) {
            if (this.IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII == null) {
               var8 = 0;
               break label25;
            }

            var10001 = this.IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII;
         }

         var8 = var10001.hashCode();
      }

      int var5 = var6 + var8;
      var6 = var5 * 31;
      Double var9 = this.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI;
      if (var1 != null) {
         if (this.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI == null) {
            return var6 + 0;
         }

         var9 = this.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI;
      }

      return var6 + var9.hashCode();
   }

   @Override
   public boolean equals(@Nullable Object var1) {
      String var2 = lIIlIIIIIIlIIlIIIIlIIIlllIlllIIIllIllIllIlIIlIlIIIIllIIllIIIIlIIllllIIlIllIlIllllIlll.g();
      Object var10000 = this;
      if (var2 != null) {
         if (this == var1) {
            return true;
         }

         var10000 = var1;
      }

      if (var2 != null) {
         if (!(var10000 instanceof IllIIlllIllIllIIlIlllIIIIIIIlIlIIIlIlIlIIllIlIllIllllllIlIlIlIllIIllIlIIIllllIlIllIIl)) {
            return false;
         }

         var10000 = var1;
      }

      IllIIlllIllIllIIlIlllIIIIIIIlIlIIIlIlIlIIllIlIllIllllllIlIlIlIllIIllIlIIIllllIlIllIIl var3 = (IllIIlllIllIllIIlIlllIIIIIIIlIlIIIlIlIlIIllIlIllIllllllIlIlIlIllIIllIlIIIllllIlIllIIl)var10000;
      int var4 = ((Intrinsics.areEqual(
         this.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII,
         var3.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII
      )) ? 1 : 0);
      if (var2 != null) {
         if (var4 == 0) {
            return false;
         }

         var4 = ((Intrinsics.areEqual(
            this.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl,
            var3.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl
         )) ? 1 : 0);
      }

      if (var2 != null) {
         if (var4 == 0) {
            return false;
         }

         var4 = this.lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI;
      }

      if (var2 != null) {
         if (var4 != var3.lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI) {
            return false;
         }

         var4 = ((Intrinsics.areEqual(
            this.IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII,
            var3.IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII
         )) ? 1 : 0);
      }

      if (var2 != null) {
         if (var4 == 0) {
            return false;
         }

         var4 = ((Intrinsics.areEqual(
            this.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI,
            var3.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI
         )) ? 1 : 0);
      }

      if (var2 != null) {
         if (var4 == 0) {
            return false;
         }

         var4 = 1;
      }

      return (var4 != 0);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static {
      char[] var20 = null; // PX-FIX
      String[] var5 = new String[9];
      int var3 = 0;
      String var2 = "\u00adÕ\t\u007f÷ÅI=\u000e\u0014·*(\u001fD\u0004 tb*g\u0018\u0087\u000bg\u0012\u0012åòÖPnQB\u0091\u00023A\u0010Ã5\u008a\u008bø \u0000\u0002\u0006\u0001\u001bÜÄ2fS\u000bö\u000e f´¦\u0098`H\u0083²\r\":ø\u0082Éz\u008e§\u0011¹ \u009a\u001f";
      int var4 = "\u00adÕ\t\u007f÷ÅI=\u000e\u0014·*(\u001fD\u0004 tb*g\u0018\u0087\u000bg\u0012\u0012åòÖPnQB\u0091\u00023A\u0010Ã5\u008a\u008bø \u0000\u0002\u0006\u0001\u001bÜÄ2fS\u000bö\u000e f´¦\u0098`H\u0083²\r\":ø\u0082Éz\u008e§\u0011¹ \u009a\u001f"
         .length();
      char var1 = '\b';
      int var8 = -1;

      label52:
while (true) {
         byte var10000 = 104;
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
                     case 0 -> 56;
                     case 1 -> 102;
                     case 2 -> 7;
                     case 3 -> 58;
                     case 4 -> 68;
                     case 5 -> 87;
                     default -> 123;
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
                     IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl = new IllIIlllIllIllIIlIlllIIIIIIIlIlIIIlIlIlIIllIlIllIllllllIlIlIlIllIIllIlIIIllllIlIllIIl.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI(
                        (kotlin.jvm.internal.DefaultConstructorMarker) null
                     );
                     break label52;
                  }

                  var1 = var2.charAt(var8);
                  break;
               default:
                  var5[var3++] = var29;
                  if ((var8 += var1) < var4) {
                     var1 = var2.charAt(var8);
                     continue label52;
                  }

                  var2 = "\u0085E\u0005U×\f/\u0018";
                  var4 = "\u0085E\u0005U×\f/\u0018".length();
                  var1 = 2;
                  var8 = -1;
            }

            var10000 = 120;
            var10001 = var2.substring(++var8, var8 + var1);
            var10002 = 0;
         }
      }
   }

   private static String a(int var0, int var1) {
      int var2 = (var0 ^ 31756) & 65535;
      if (b[var2] == null) {
         char[] var3 = a[var2].toCharArray();

         short var4 = switch (var3[0] & 0xFF) {
            case 0 -> 55;
            case 1 -> 56;
            case 2 -> 189;
            case 3 -> 63;
            case 4 -> 124;
            case 5 -> 5;
            case 6 -> 207;
            case 7 -> 198;
            case 8 -> 152;
            case 9 -> 252;
            case 10 -> 28;
            case 11 -> 36;
            case 12 -> 234;
            case 13 -> 128;
            case 14 -> 92;
            case 15 -> 110;
            case 16 -> 148;
            case 17 -> 39;
            case 18 -> 178;
            case 19 -> 229;
            case 20 -> 7;
            case 21 -> 181;
            case 22 -> 168;
            case 23 -> 220;
            case 24 -> 232;
            case 25 -> 253;
            case 26 -> 254;
            case 27 -> 156;
            case 28 -> 174;
            case 29 -> 216;
            case 30 -> 9;
            case 31 -> 144;
            case 32 -> 98;
            case 33 -> 52;
            case 34 -> 86;
            case 35 -> 12;
            case 36 -> 129;
            case 37 -> 221;
            case 38 -> 236;
            case 39 -> 106;
            case 40 -> 162;
            case 41 -> 125;
            case 42 -> 247;
            case 43 -> 100;
            case 44 -> 204;
            case 45 -> 1;
            case 46 -> 24;
            case 47 -> 27;
            case 48 -> 235;
            case 49 -> 165;
            case 50 -> 153;
            case 51 -> 37;
            case 52 -> 215;
            case 53 -> 42;
            case 54 -> 78;
            case 55 -> 41;
            case 56 -> 19;
            case 57 -> 136;
            case 58 -> 160;
            case 59 -> 182;
            case 60 -> 122;
            case 61 -> 243;
            case 62 -> 238;
            case 63 -> 96;
            case 64 -> 176;
            case 65 -> 132;
            case 66 -> 18;
            case 67 -> 134;
            case 68 -> 62;
            case 69 -> 97;
            case 70 -> 143;
            case 71 -> 135;
            case 72 -> 16;
            case 73 -> 53;
            case 74 -> 171;
            case 75 -> 72;
            case 76 -> 71;
            case 77 -> 150;
            case 78 -> 94;
            case 79 -> 248;
            case 80 -> 89;
            case 81 -> 226;
            case 82 -> 43;
            case 83 -> 209;
            case 84 -> 138;
            case 85 -> 20;
            case 86 -> 108;
            case 87 -> 25;
            case 88 -> 141;
            case 89 -> 49;
            case 90 -> 113;
            case 91 -> 201;
            case 92 -> 211;
            case 93 -> 38;
            case 94 -> 26;
            case 95 -> 58;
            case 96 -> 91;
            case 97 -> 21;
            case 98 -> 65;
            case 99 -> 173;
            case 100 -> 115;
            case 101 -> 107;
            case 102 -> 199;
            case 103 -> 40;
            case 104 -> 200;
            case 105 -> 95;
            case 106 -> 187;
            case 107 -> 104;
            case 108 -> 131;
            case 109 -> 244;
            case 110 -> 32;
            case 111 -> 83;
            case 112 -> 170;
            case 113 -> 193;
            case 114 -> 140;
            case 115 -> 112;
            case 116 -> 250;
            case 117 -> 13;
            case 118 -> 224;
            case 119 -> 59;
            case 120 -> 218;
            case 121 -> 120;
            case 122 -> 133;
            case 123 -> 137;
            case 124 -> 146;
            case 125 -> 116;
            case 126 -> 60;
            case 127 -> 29;
            case 128 -> 48;
            case 129 -> 90;
            case 130 -> 166;
            case 131 -> 245;
            case 132 -> 99;
            case 133 -> 33;
            case 134 -> 82;
            case 135 -> 73;
            case 136 -> 227;
            case 137 -> 161;
            case 138 -> 180;
            case 139 -> 206;
            case 140 -> 31;
            case 141 -> 191;
            case 142 -> 109;
            case 143 -> 117;
            case 144 -> 217;
            case 145 -> 208;
            case 146 -> 188;
            case 147 -> 251;
            case 148 -> 2;
            case 149 -> 127;
            case 150 -> 142;
            case 151 -> 167;
            case 152 -> 185;
            case 153 -> 75;
            case 154 -> 76;
            case 155 -> 67;
            case 156 -> 3;
            case 157 -> 105;
            case 158 -> 45;
            case 159 -> 50;
            case 160 -> 118;
            case 161 -> 169;
            case 162 -> 147;
            case 163 -> 74;
            case 164 -> 214;
            case 165 -> 241;
            case 166 -> 80;
            case 167 -> 44;
            case 168 -> 15;
            case 169 -> 64;
            case 170 -> 164;
            case 171 -> 54;
            case 172 -> 177;
            case 173 -> 212;
            case 174 -> 102;
            case 175 -> 219;
            case 176 -> 203;
            case 177 -> 194;
            case 178 -> 231;
            case 179 -> 157;
            case 180 -> 159;
            case 181 -> 10;
            case 182 -> 70;
            case 183 -> 179;
            case 184 -> 47;
            case 185 -> 213;
            case 186 -> 34;
            case 187 -> 30;
            case 188 -> 154;
            case 189 -> 22;
            case 190 -> 85;
            case 191 -> 145;
            case 192 -> 190;
            case 193 -> 35;
            case 194 -> 11;
            case 195 -> 240;
            case 196 -> 249;
            case 197 -> 186;
            case 198 -> 57;
            case 199 -> 149;
            case 200 -> 139;
            case 201 -> 121;
            case 202 -> 242;
            case 203 -> 87;
            case 204 -> 81;
            case 205 -> 228;
            case 206 -> 230;
            case 207 -> 66;
            case 208 -> 183;
            case 209 -> 61;
            case 210 -> 192;
            case 211 -> 223;
            case 212 -> 151;
            case 213 -> 8;
            case 214 -> 6;
            case 215 -> 196;
            case 216 -> 114;
            case 217 -> 197;
            case 218 -> 119;
            case 219 -> 239;
            case 220 -> 79;
            case 221 -> 237;
            case 222 -> 126;
            case 223 -> 255;
            case 224 -> 93;
            case 225 -> 0;
            case 226 -> 233;
            case 227 -> 77;
            case 228 -> 225;
            case 229 -> 4;
            case 230 -> 202;
            case 231 -> 69;
            case 232 -> 246;
            case 233 -> 17;
            case 234 -> 123;
            case 235 -> 210;
            case 236 -> 130;
            case 237 -> 175;
            case 238 -> 46;
            case 239 -> 111;
            case 240 -> 172;
            case 241 -> 155;
            case 242 -> 14;
            case 243 -> 88;
            case 244 -> 195;
            case 245 -> 184;
            case 246 -> 205;
            case 247 -> 84;
            case 248 -> 158;
            case 249 -> 68;
            case 250 -> 103;
            case 251 -> 163;
            case 252 -> 23;
            case 253 -> 51;
            case 254 -> 101;
            default -> 222;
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

   public static final class IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI {
      private IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI() {
         super();
      }

      public IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI(kotlin.jvm.internal.DefaultConstructorMarker marker) {
         this();
      }

      @NotNull
      public final KSerializer<IllIIlllIllIllIIlIlllIIIIIIIlIlIIIlIlIlIIllIlIllIllllllIlIlIlIllIIllIlIIIllllIlIllIIl> a() {
         return (KSerializer<IllIIlllIllIllIIlIlllIIIIIIIlIlIIIlIlIlIIllIlIllIllllllIlIlIlIllIIllIlIIIllllIlIllIIl>) IllIIlllIllIllIIlIlllIIIIIIIlIlIIIlIlIlIIllIlIllIllllllIlIlIlIllIIllIlIIIllllIlIllIIl.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl;
      }
   }

   public IllIIlllIllIllIIlIlllIIIIIIIlIlIIIlIlIlIIllIlIllIllllllIlIlIlIllIIllIlIIIllllIlIllIIl(
      @NotNull String var1, @NotNull String var2, int var3, @Nullable Double var4, @Nullable Double var5, int var6, kotlin.jvm.internal.DefaultConstructorMarker var7
   ) {
      this(var1, var2, var3, (var6 & 8) != 0 ? null : var4, var5);
   }

   public IllIIlllIllIllIIlIlllIIIIIIIlIlIIIlIlIlIIllIlIllIllllllIlIlIlIllIIllIlIIIllllIlIllIIl(
      int var1, @NotNull String var2, @NotNull String var3, int var4, @Nullable Double var5, @Nullable Double var6, @NotNull kotlinx.serialization.internal.SerializationConstructorMarker var7
   ) {
      String guard = lIIlIIIIIIlIIlIIIIlIIIlllIlllIIIllIllIllIlIIlIlIIIIllIIllIIIIlIIllllIIlIllIlIllllIlll.g();
      if ((var1 & 23) != 23) {
         PluginExceptionsKt.throwMissingFieldException(var1, 23, IllIIlllIllIllIIlIlllIIIIIIIlIlIIIlIlIlIIllIlIllIllllllIlIlIlIllIIllIlIIIllllIlIllIIl.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.getDescriptor());
      }
      super();
      this.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII = var2;
      this.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl = var3;
      this.lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI = guard != null ? var4 : 0;
      this.IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII = guard != null && (var1 & 8) == 0 ? null : var5;
      this.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI = var6;
   }

   public static IllIIlllIllIllIIlIlllIIIIIIIlIlIIIlIlIlIIllIlIllIllllllIlIlIlIllIIllIlIIIllllIlIllIIl a(
      IllIIlllIllIllIIlIlllIIIIIIIlIlIIIlIlIlIIllIlIllIllllllIlIlIlIllIIllIlIIIllllIlIllIIl var0, @NotNull String var1, @NotNull String var2, int var3, @Nullable Double var4, @Nullable Double var5, int var6, @Nullable Object var7
   ) {
      if ((var6 & 1) != 0) {
         var1 = var0.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII;
      }

      if ((var6 & 2) != 0) {
         var2 = var0.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl;
      }

      if ((var6 & 4) != 0) {
         var3 = var0.lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI;
      }

      if ((var6 & 8) != 0) {
         var4 = var0.IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII;
      }

      if ((var6 & 16) != 0) {
         var5 = var0.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI;
      }

      return var0.a(var1, var2, var3, var4, var5);
   }

   public static final void a(
      @NotNull IllIIlllIllIllIIlIlllIIIIIIIlIlIIIlIlIlIIllIlIllIllllllIlIlIlIllIIllIlIIIllllIlIllIIl var0, @NotNull kotlinx.serialization.encoding.CompositeEncoder var1, @NotNull kotlinx.serialization.descriptors.SerialDescriptor var2
   ) {
      var1.encodeStringElement(var2, 0, var0.a());
      String guard = lIIlIIIIIIlIIlIIIIlIIIlllIlllIIIllIllIllIlIIlIlIIIIllIIllIIIIlIIllllIIlIllIlIllllIlll.g();
      var1.encodeStringElement(var2, 1, var0.b());
      var1.encodeIntElement(var2, 2, var0.d());
      if (var1.shouldEncodeElementDefault(var2, 3) || guard != null && var0.c() != null) {
         var1.encodeNullableSerializableElement(var2, 3, (kotlinx.serialization.SerializationStrategy)(kotlinx.serialization.internal.DoubleSerializer.INSTANCE), var0.c());
      }

      var1.encodeNullableSerializableElement(var2, 4, (kotlinx.serialization.SerializationStrategy)(kotlinx.serialization.internal.DoubleSerializer.INSTANCE), var0.e());
   }

   public static void f() {
   }

   public static void g() {
   }

   public static void h() {
   }

   public static void i() {
   }

   public static void j() {
   }

   public static final class llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll implements GeneratedSerializer {
      public static llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl;
      private static SerialDescriptor lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII;

      private llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll() {
         super();
      }

      public final void a(Encoder encoder, IllIIlllIllIllIIlIlllIIIIIIIlIlIIIlIlIlIIllIlIllIllllllIlIlIlIllIIllIlIIIllllIlIllIIl value) {
         Intrinsics.checkNotNullParameter(encoder, "encoder");
         Intrinsics.checkNotNullParameter(value, "value");
         SerialDescriptor descriptor = lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII;
         CompositeEncoder output = encoder.beginStructure(descriptor);
         IllIIlllIllIllIIlIlllIIIIIIIlIlIIIlIlIlIIllIlIllIllllllIlIlIlIllIIllIlIIIllllIlIllIIl.a(value, output, descriptor);
         output.endStructure(descriptor);
      }

      public final IllIIlllIllIllIIlIlllIIIIIIIlIlIIIlIlIlIIllIlIllIllllllIlIlIlIllIIllIlIIIllllIlIllIIl a(Decoder decoder) {
         String guard = lIIlIIIIIIlIIlIIIIlIIIlllIlllIIIllIllIllIlIIlIlIIIIllIIllIIIIlIIllllIIlIllIlIllllIlll.g();
         Intrinsics.checkNotNullParameter(decoder, "decoder");
         SerialDescriptor descriptor = lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII;
         int seen = 0;
         String id = null;
         String displayName = null;
         int xp = 0;
         Double price = null;
         Double pricePerXp = null;
         CompositeDecoder input = decoder.beginStructure(descriptor);
         if (guard == null || input.decodeSequentially()) {
            id = input.decodeStringElement(descriptor, 0);
            displayName = input.decodeStringElement(descriptor, 1);
            xp = input.decodeIntElement(descriptor, 2);
            price = (Double)input.decodeNullableSerializableElement(descriptor, 3, DoubleSerializer.INSTANCE, price);
            pricePerXp = (Double)input.decodeNullableSerializableElement(descriptor, 4, DoubleSerializer.INSTANCE, pricePerXp);
            seen = 31;
            if (guard == null) {
               input.decodeElementIndex(descriptor);
            }
         } else {
            boolean reading = true;
            while (reading) {
               int index = input.decodeElementIndex(descriptor);
               switch (index) {
                  case -1 -> reading = false;
                  case 0 -> {
                     id = input.decodeStringElement(descriptor, 0);
                     seen |= 1;
                  }
                  case 1 -> {
                     displayName = input.decodeStringElement(descriptor, 1);
                     seen |= 2;
                  }
                  case 2 -> {
                     xp = input.decodeIntElement(descriptor, 2);
                     seen |= 4;
                  }
                  case 3 -> {
                     price = (Double)input.decodeNullableSerializableElement(descriptor, 3, DoubleSerializer.INSTANCE, price);
                     seen |= 8;
                  }
                  case 4 -> {
                     pricePerXp = (Double)input.decodeNullableSerializableElement(descriptor, 4, DoubleSerializer.INSTANCE, pricePerXp);
                     seen |= 16;
                  }
                  default -> throw new UnknownFieldException(index);
               }
            }
         }
         if (guard != null) {
            input.endStructure(descriptor);
         }
         return new IllIIlllIllIllIIlIlllIIIIIIIlIlIIIlIlIlIIllIlIllIllllllIlIlIlIllIIllIlIIIllllIlIllIIl(seen, id, displayName, xp, price, pricePerXp, null);
      }

      @Override
      public final SerialDescriptor getDescriptor() {
         return lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII;
      }

      @Override
      public final KSerializer<?>[] childSerializers() {
         Object[] result = new KSerializer<?>[5];
         result[0] = StringSerializer.INSTANCE;
         result[1] = StringSerializer.INSTANCE;
         result[2] = IntSerializer.INSTANCE;
         result[3] = BuiltinSerializersKt.getNullable(DoubleSerializer.INSTANCE);
         result[4] = BuiltinSerializersKt.getNullable(DoubleSerializer.INSTANCE);
         return (KSerializer<?>[])result;
      }

      @Override
      public KSerializer<?>[] typeParametersSerializers() {
         return GeneratedSerializer.super.typeParametersSerializers();
      }

      @Override
      public void serialize(Encoder encoder, Object value) {
         this.a(encoder, (IllIIlllIllIllIIlIlllIIIIIIIlIlIIIlIlIlIIllIlIllIllllllIlIlIlIllIIllIlIIIllllIlIllIIl)value);
      }

      @Override
      public Object deserialize(Decoder decoder) {
         return this.a(decoder);
      }

      private static UnknownFieldException a(UnknownFieldException exception) {
         return exception;
      }

      static {
         IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl = new llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll();
         PluginGeneratedSerialDescriptor descriptor = new PluginGeneratedSerialDescriptor(
            "me.octo.client.IllIIlllIllIllIIlIlllIIIIIIIlIlIIIlIlIlIIllIlIllIllllllIlIlIlIllIIllIlIIIllllIlIllIIl", IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl, 5
         );
         descriptor.addElement("id", false);
         descriptor.addElement("display_name", false);
         descriptor.addElement("xp", false);
         descriptor.addElement("bin_total", true);
         descriptor.addElement("bin_per_xp", false);
         lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII = descriptor;
      }
   }
}
