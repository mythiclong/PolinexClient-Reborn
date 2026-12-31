package me.octo.client;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.UnknownFieldException;
import kotlinx.serialization.builtins.BuiltinSerializersKt;
import kotlinx.serialization.encoding.CompositeDecoder;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.IntSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.StringSerializer;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.internal.GeneratedSerializer;
import kotlinx.serialization.internal.DoubleSerializer;
import kotlinx.serialization.Serializable;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Serializable
public final class IIlIIlIIIIIIlIIIllllIIIIIllIIlIIIllIIIlIIllIIIlIllIllIllIlIlIIlIlIlIIIlIIllIIIIIIlIIl
   implements lllIlIIllIIlIlIlIllIllIIlIllIIlIlllIIlIIlIIIIlIIlIIIlIlIIlIIIlIIllllIIIIIllllllIIllll {

   @NotNull
   public static IIlIIlIIIIIIlIIIllllIIIIIllIIlIIIllIIIlIIllIIIlIllIllIllIlIlIIlIlIlIIIlIIllIIIIIIlIIl.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl;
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

   public IIlIIlIIIIIIlIIIllllIIIIIllIIlIIIllIIIlIIllIIIlIllIllIllIlIlIIlIlIlIIIlIIllIIIIIIlIIl(
      @NotNull String var1, @NotNull String var2, int var3, @Nullable Double var4, @Nullable Double var5
   ) {
      short var10001 = 23399;
      short var10002 = -13213;
      Intrinsics.checkNotNullParameter(var1, "id");
      var10001 = 23400;
      var10002 = -1642;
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
   public final IIlIIlIIIIIIlIIIllllIIIIIllIIlIIIllIIIlIIllIIIlIllIllIllIlIlIIlIlIlIIIlIIllIIIIIIlIIl a(
      @NotNull String var1, @NotNull String var2, int var3, @Nullable Double var4, @Nullable Double var5
   ) {
      short var10001 = 23392;
      short var10002 = -16439;
      Intrinsics.checkNotNullParameter(var1, "id");
      var10001 = 23393;
      var10002 = 20941;
      Intrinsics.checkNotNullParameter(var2, "displayName");
      return new IIlIIlIIIIIIlIIIllllIIIIIllIIlIIIllIIIlIIllIIIlIllIllIllIlIlIIlIlIlIIIlIIllIIIIIIlIIl(var1, var2, var3, var4, var5);
   }

   @NotNull
   @Override
   public String toString() {
      short var10000 = 23397;
      Double var1 = this.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI;
      Double var2 = this.IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII;
      int var3 = this.lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI;
      String var4 = this.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl;
      String var5 = this.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII;
      short var10001 = -9873;
      short var10002 = 23398;
      short var10003 = 15692;
      short var10004 = 23394;
      short var10005 = 13216;
      short var10006 = 23396;
      short var10007 = 21537;
      short var10008 = 23395;
      short var10009 = -25578;
      return "MuseumWeapon(id=" + var5 + ", displayName=" + var4 + ", xp=" + var3 + ", price=" + var2 + ", pricePerXP=" + var1 + ")";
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
         if (!(var10000 instanceof IIlIIlIIIIIIlIIIllllIIIIIllIIlIIIllIIIlIIllIIIlIllIllIllIlIlIIlIlIlIIIlIIllIIIIIIlIIl)) {
            return false;
         }

         var10000 = var1;
      }

      IIlIIlIIIIIIlIIIllllIIIIIllIIlIIIllIIIlIIllIIIlIllIllIllIlIlIIlIlIlIIIlIIllIIIIIIlIIl var3 = (IIlIIlIIIIIIlIIIllllIIIIIllIIlIIIllIIIlIIllIIIlIllIllIllIlIlIIlIlIlIIIlIIllIIIIIIlIIl)var10000;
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
      String var2 = "ý\u008f\u000b+ßÝa\u0018\u0097áÃc±ê\u0005dh~÷W\réêÇ¥=Oü\u0084[\u009bTÍ@\b\u0089¿Ë\u000f¼\u001aÌC\u0010¡z\u0080_ªë£êÀÇ\u0094:\u009c÷èï\u000e1yÈÌP\t\u0001\fÐ¡\u0083\fü\u0006";
      int var4 = "ý\u008f\u000b+ßÝa\u0018\u0097áÃc±ê\u0005dh~÷W\réêÇ¥=Oü\u0084[\u009bTÍ@\b\u0089¿Ë\u000f¼\u001aÌC\u0010¡z\u0080_ªë£êÀÇ\u0094:\u009c÷èï\u000e1yÈÌP\t\u0001\fÐ¡\u0083\fü\u0006"
         .length();
      char var1 = 2;
      int var8 = -1;

      label52:
while (true) {
         byte var10000 = 56;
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
                     case 0 -> 3;
                     case 1 -> 118;
                     case 2 -> 124;
                     case 3 -> 95;
                     case 4 -> 98;
                     case 5 -> 112;
                     default -> 9;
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
                     IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl = new IIlIIlIIIIIIlIIIllllIIIIIllIIlIIIllIIIlIIllIIIlIllIllIllIlIlIIlIlIlIIIlIIllIIIIIIlIIl.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI(
                        (kotlin.jvm.internal.DefaultConstructorMarker)null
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

                  var2 = "^\u008f\u000b\u009b|¶h\bË\u009e5ñ\u0012Å";
                  var4 = "^\u008f\u000b\u009b|¶h\bË\u009e5ñ\u0012Å".length();
                  var1 = 2;
                  var8 = -1;
            }

            var10000 = 2;
            var10001 = var2.substring(++var8, var8 + var1);
            var10002 = 0;
         }
      }
   }

   private static String a(int var0, int var1) {
      int var2 = (var0 ^ 23392) & 65535;
      if (b[var2] == null) {
         char[] var3 = a[var2].toCharArray();

         short var4 = switch (var3[0] & 0xFF) {
            case 0 -> 146;
            case 1 -> 53;
            case 2 -> 192;
            case 3 -> 69;
            case 4 -> 134;
            case 5 -> 216;
            case 6 -> 193;
            case 7 -> 243;
            case 8 -> 111;
            case 9 -> 44;
            case 10 -> 38;
            case 11 -> 27;
            case 12 -> 149;
            case 13 -> 62;
            case 14 -> 161;
            case 15 -> 129;
            case 16 -> 89;
            case 17 -> 99;
            case 18 -> 223;
            case 19 -> 36;
            case 20 -> 246;
            case 21 -> 83;
            case 22 -> 172;
            case 23 -> 118;
            case 24 -> 119;
            case 25 -> 67;
            case 26 -> 55;
            case 27 -> 0;
            case 28 -> 128;
            case 29 -> 126;
            case 30 -> 96;
            case 31 -> 112;
            case 32 -> 247;
            case 33 -> 34;
            case 34 -> 15;
            case 35 -> 77;
            case 36 -> 176;
            case 37 -> 145;
            case 38 -> 68;
            case 39 -> 107;
            case 40 -> 132;
            case 41 -> 75;
            case 42 -> 59;
            case 43 -> 165;
            case 44 -> 46;
            case 45 -> 22;
            case 46 -> 241;
            case 47 -> 63;
            case 48 -> 29;
            case 49 -> 13;
            case 50 -> 137;
            case 51 -> 84;
            case 52 -> 70;
            case 53 -> 242;
            case 54 -> 43;
            case 55 -> 54;
            case 56 -> 238;
            case 57 -> 166;
            case 58 -> 181;
            case 59 -> 212;
            case 60 -> 180;
            case 61 -> 71;
            case 62 -> 42;
            case 63 -> 234;
            case 64 -> 28;
            case 65 -> 235;
            case 66 -> 169;
            case 67 -> 124;
            case 68 -> 11;
            case 69 -> 171;
            case 70 -> 186;
            case 71 -> 39;
            case 72 -> 200;
            case 73 -> 33;
            case 74 -> 127;
            case 75 -> 254;
            case 76 -> 185;
            case 77 -> 229;
            case 78 -> 167;
            case 79 -> 239;
            case 80 -> 3;
            case 81 -> 7;
            case 82 -> 196;
            case 83 -> 16;
            case 84 -> 198;
            case 85 -> 190;
            case 86 -> 47;
            case 87 -> 157;
            case 88 -> 170;
            case 89 -> 220;
            case 90 -> 213;
            case 91 -> 199;
            case 92 -> 210;
            case 93 -> 244;
            case 94 -> 32;
            case 95 -> 45;
            case 96 -> 214;
            case 97 -> 78;
            case 98 -> 1;
            case 99 -> 79;
            case 100 -> 189;
            case 101 -> 18;
            case 102 -> 80;
            case 103 -> 6;
            case 104 -> 194;
            case 105 -> 211;
            case 106 -> 144;
            case 107 -> 184;
            case 108 -> 5;
            case 109 -> 164;
            case 110 -> 81;
            case 111 -> 188;
            case 112 -> 49;
            case 113 -> 108;
            case 114 -> 218;
            case 115 -> 115;
            case 116 -> 163;
            case 117 -> 160;
            case 118 -> 143;
            case 119 -> 215;
            case 120 -> 240;
            case 121 -> 155;
            case 122 -> 73;
            case 123 -> 105;
            case 124 -> 219;
            case 125 -> 98;
            case 126 -> 204;
            case 127 -> 120;
            case 128 -> 19;
            case 129 -> 86;
            case 130 -> 9;
            case 131 -> 147;
            case 132 -> 133;
            case 133 -> 191;
            case 134 -> 251;
            case 135 -> 182;
            case 136 -> 168;
            case 137 -> 12;
            case 138 -> 61;
            case 139 -> 93;
            case 140 -> 230;
            case 141 -> 148;
            case 142 -> 109;
            case 143 -> 222;
            case 144 -> 195;
            case 145 -> 91;
            case 146 -> 95;
            case 147 -> 121;
            case 148 -> 114;
            case 149 -> 21;
            case 150 -> 87;
            case 151 -> 156;
            case 152 -> 17;
            case 153 -> 162;
            case 154 -> 152;
            case 155 -> 140;
            case 156 -> 102;
            case 157 -> 110;
            case 158 -> 183;
            case 159 -> 233;
            case 160 -> 122;
            case 161 -> 76;
            case 162 -> 221;
            case 163 -> 197;
            case 164 -> 92;
            case 165 -> 94;
            case 166 -> 248;
            case 167 -> 113;
            case 168 -> 175;
            case 169 -> 37;
            case 170 -> 40;
            case 171 -> 125;
            case 172 -> 30;
            case 173 -> 173;
            case 174 -> 10;
            case 175 -> 217;
            case 176 -> 227;
            case 177 -> 104;
            case 178 -> 131;
            case 179 -> 179;
            case 180 -> 225;
            case 181 -> 232;
            case 182 -> 72;
            case 183 -> 138;
            case 184 -> 187;
            case 185 -> 250;
            case 186 -> 236;
            case 187 -> 51;
            case 188 -> 154;
            case 189 -> 245;
            case 190 -> 65;
            case 191 -> 203;
            case 192 -> 130;
            case 193 -> 206;
            case 194 -> 100;
            case 195 -> 66;
            case 196 -> 50;
            case 197 -> 237;
            case 198 -> 26;
            case 199 -> 139;
            case 200 -> 14;
            case 201 -> 35;
            case 202 -> 158;
            case 203 -> 48;
            case 204 -> 249;
            case 205 -> 56;
            case 206 -> 2;
            case 207 -> 205;
            case 208 -> 178;
            case 209 -> 136;
            case 210 -> 24;
            case 211 -> 207;
            case 212 -> 209;
            case 213 -> 8;
            case 214 -> 142;
            case 215 -> 25;
            case 216 -> 101;
            case 217 -> 20;
            case 218 -> 58;
            case 219 -> 135;
            case 220 -> 202;
            case 221 -> 85;
            case 222 -> 97;
            case 223 -> 90;
            case 224 -> 253;
            case 225 -> 150;
            case 226 -> 64;
            case 227 -> 151;
            case 228 -> 57;
            case 229 -> 52;
            case 230 -> 153;
            case 231 -> 60;
            case 232 -> 201;
            case 233 -> 82;
            case 234 -> 116;
            case 235 -> 41;
            case 236 -> 123;
            case 237 -> 141;
            case 238 -> 159;
            case 239 -> 23;
            case 240 -> 103;
            case 241 -> 4;
            case 242 -> 74;
            case 243 -> 255;
            case 244 -> 31;
            case 245 -> 208;
            case 246 -> 228;
            case 247 -> 224;
            case 248 -> 117;
            case 249 -> 106;
            case 250 -> 177;
            case 251 -> 231;
            case 252 -> 174;
            case 253 -> 88;
            case 254 -> 226;
            default -> 252;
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
      public IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI(kotlin.jvm.internal.DefaultConstructorMarker px) {
         this();
      }

      private IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI() {
      }

      @NotNull
      public final KSerializer<IIlIIlIIIIIIlIIIllllIIIIIllIIlIIIllIIIlIIllIIIlIllIllIllIlIlIIlIlIlIIIlIIllIIIIIIlIIl> a() {
         return (KSerializer<IIlIIlIIIIIIlIIIllllIIIIIllIIlIIIllIIIlIIllIIIlIllIllIllIlIlIIlIlIlIIIlIIllIIIIIIlIIl>)llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl;
      }
   }

   public IIlIIlIIIIIIlIIIllllIIIIIllIIlIIIllIIIlIIllIIIlIllIllIllIlIlIIlIlIlIIIlIIllIIIIIIlIIl(
      @NotNull String var1, @NotNull String var2, int var3, @Nullable Double var4, @Nullable Double var5, int var6, kotlin.jvm.internal.DefaultConstructorMarker var7
   ) {
      this(var1, var2, var3, (var6 & 8) != 0 ? null : var4, var5);
   }

   public IIlIIlIIIIIIlIIIllllIIIIIllIIlIIIllIIIlIIllIIIlIllIllIllIlIlIIlIlIlIIIlIIllIIIIIIlIIl(
      int var1, @NotNull String var2, @NotNull String var3, int var4, @Nullable Double var5, @Nullable Double var6, @NotNull kotlinx.serialization.internal.SerializationConstructorMarker var7
   ) {
      String guard = lIIlIIIIIIlIIlIIIIlIIIlllIlllIIIllIllIllIlIIlIlIIIIllIIllIIIIlIIllllIIlIllIlIllllIlll.g();
      if ((23 & var1) != 23) {
         kotlinx.serialization.internal.PluginExceptionsKt.throwMissingFieldException(var1, 23, llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.getDescriptor());
      }
      super();
      this.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII = var2;
      this.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl = var3;
      this.lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI = guard == null ? 0 : var4;
      this.IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII = guard == null || (var1 & 8) != 0 ? var5 : null;
      this.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI = var6;
   }

   public static IIlIIlIIIIIIlIIIllllIIIIIllIIlIIIllIIIlIIllIIIlIllIllIllIlIlIIlIlIlIIIlIIllIIIIIIlIIl a(
      IIlIIlIIIIIIlIIIllllIIIIIllIIlIIIllIIIlIIllIIIlIllIllIllIlIlIIlIlIlIIIlIIllIIIIIIlIIl var0, @NotNull String var1, @NotNull String var2, int var3, @Nullable Double var4, @Nullable Double var5, int var6, @Nullable Object var7
   ) {
      if (lIIlIIIIIIlIIlIIIIlIIIlllIlllIIIllIllIllIlIIlIlIIIIllIIllIIIIlIIllllIIlIllIlIllllIlll.g() == null) {
         return var0.a(var1, var2, var3, var4, (var6 & 1) != 0 ? var0.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI : var5);
      }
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
      @NotNull IIlIIlIIIIIIlIIIllllIIIIIllIIlIIIllIIIlIIllIIIlIllIllIllIlIlIIlIlIlIIIlIIllIIIIIIlIIl var0, @NotNull kotlinx.serialization.encoding.CompositeEncoder var1, @NotNull kotlinx.serialization.descriptors.SerialDescriptor var2
   ) {
      String guard = lIIlIIIIIIlIIlIIIIlIIIlllIlllIIIllIllIllIlIIlIlIIIIllIIllIIIIlIIllllIIlIllIlIllllIlll.g();
      var1.encodeStringElement(var2, 0, var0.a());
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

      public final void a(Encoder encoder, IIlIIlIIIIIIlIIIllllIIIIIllIIlIIIllIIIlIIllIIIlIllIllIllIlIlIIlIlIlIIIlIIllIIIIIIlIIl value) {
         Intrinsics.checkNotNullParameter(encoder, "encoder");
         Intrinsics.checkNotNullParameter(value, "value");
         SerialDescriptor descriptor = lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII;
         CompositeEncoder output = encoder.beginStructure(descriptor);
         IIlIIlIIIIIIlIIIllllIIIIIllIIlIIIllIIIlIIllIIIlIllIllIllIlIlIIlIlIlIIIlIIllIIIIIIlIIl.a(value, output, descriptor);
         output.endStructure(descriptor);
      }

      public final IIlIIlIIIIIIlIIIllllIIIIIllIIlIIIllIIIlIIllIIIlIllIllIllIlIlIIlIlIlIIIlIIllIIIIIIlIIl a(Decoder decoder) {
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
         return new IIlIIlIIIIIIlIIIllllIIIIIllIIlIIIllIIIlIIllIIIlIllIllIllIlIlIIlIlIlIIIlIIllIIIIIIlIIl(seen, id, displayName, xp, price, pricePerXp, null);
      }

      @Override
      public final SerialDescriptor getDescriptor() {
         return lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII;
      }

      @Override
      public final KSerializer<?>[] childSerializers() {
         return new KSerializer<?>[]{
            StringSerializer.INSTANCE,
            StringSerializer.INSTANCE,
            IntSerializer.INSTANCE,
            BuiltinSerializersKt.getNullable(DoubleSerializer.INSTANCE),
            BuiltinSerializersKt.getNullable(DoubleSerializer.INSTANCE)
         };
      }

      @Override
      public KSerializer<?>[] typeParametersSerializers() {
         return GeneratedSerializer.super.typeParametersSerializers();
      }

      @Override
      public void serialize(Encoder encoder, Object value) {
         this.a(encoder, (IIlIIlIIIIIIlIIIllllIIIIIllIIlIIIllIIIlIIllIIIlIllIllIllIlIlIIlIlIlIIIlIIllIIIIIIlIIl)value);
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
            "me.octo.client.IIlIIlIIIIIIlIIIllllIIIIIllIIlIIIllIIIlIIllIIIlIllIllIllIlIlIIlIlIlIIIlIIllIIIIIIlIIl", IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl, 5
         );
         descriptor.addElement("id", false);
         descriptor.addElement("display_name", false);
         descriptor.addElement("xp", false);
         descriptor.addElement("bin", true);
         descriptor.addElement("bin_per_xp", false);
         lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII = descriptor;
      }
   }
}
