package me.octo.client;

import kotlin.jvm.internal.Intrinsics;
import me.octo.client.IIIlIlllllllIlIlIllIlIIIlIlIlIIIIIIllllIIIlIlIlIIIlIlllllIlIIllIIllllIlIIIllllIllllll.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll;
import me.octo.client.events.impl.lIllIllIIlIIlllIIIIIlIIlIlIIIIlIIlIllIIIIIIIIIlIIIIlIIlIlllIIIIIlIIIlIIIIIllIllIlIIIl;
import me.octo.client.events.impl.base.annotations.SubscribeEvent;
import me.octo.client.utils.lIlIIIlIlIllllllIllllIIIIllIlllIIllIlllIlIIllIlllllllIllIIIIlIIIIIIIIllllIIIlllIlIlII;
import me.octo.client.utils.llIlIllIllIllIlIllllIIlIlllIIIlllIlIllIllIIlIIIlIIlIIllllllIIlIlIIllIIIlIlIllIIllIllI;
import net.minecraft.ChatFormatting;
import net.minecraft.client.gui.screens.ChatScreen;
import net.minecraft.network.chat.Style;
import net.minecraft.util.FormattedCharSequence;
import org.jetbrains.annotations.NotNull;
import org.lwjgl.glfw.GLFW;
import me.octo.client.mixin.accessors.ChatComponentAccessor;
import kotlin.collections.CollectionsKt;
import net.minecraft.network.chat.Component;
import java.lang.reflect.Field;
import java.util.List;
import java.lang.reflect.Method;
import kotlin.ranges.RangesKt;

public final class lIIlIIlllllIIllIlIllIllIIIIllIllllIIllIIllIllIlIIIIIllIllIIlIIIllIllIIIIlIIIIllllIIII {
   @NotNull
   public static lIIlIIlllllIIllIlIllIllIIIIllIllllIIllIIllIllIlIIIIIllIllIIlIIIllIllIIIIlIIIIllllIIII IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl;
   private static String[] a;
   private static String[] b;

   private lIIlIIlllllIIllIlIllIllIIIIllIllllIIllIIllIllIlIIIIIllIllIIlIIIllIllIIIIlIIIIllllIIII() {
   }

   @SubscribeEvent
   public final void a(@NotNull lIllIllIIlIIlllIIIIIlIIlIlIIIIlIIlIllIIIIIIIIIlIIIIlIIlIlllIIIIIlIIIlIIIIIllIllIlIIIl var1) {
      String[] var2 = llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll.b();
      Intrinsics.checkNotNullParameter(var1, "event");
      boolean var3 = IIIlIlllllllIlIlIllIlIIIlIlIlIIIIIIllllIIIlIlIlIIIlIlllllIlIIllIIllllIlIIIllllIllllll.lIIlIlIlIllIlIIIlllIllllIllIIlllllIlIlIIlIIlIIlIIlllIlllIIllIIlllIIIIIlIIIIIlIlllllIl.ae();
      if (var2 == null) {
         if (!var3 || !var1.n() || !(lIlIIIlIlIllllllIllllIIIIllIlllIIllIlllIlIIllIlllllllIllIIIIlIIIIIIIIllllIIIlllIlIlII.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII.screen instanceof ChatScreen)) {
            return;
         }

         if (var1.k() != 0 && var1.k() != 1) {
            return;
         }

         var3 = (var1.m() & 2) != 0
            || GLFW.glfwGetKey(lIlIIIlIlIllllllIllllIIIIllIlllIIllIlllIlIIllIlllllllIllIIIIlIIIIIIIIllllIIIlllIlIlII.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII.getWindow().handle(), 341) == 1
            || GLFW.glfwGetKey(lIlIIIlIlIllllllIllllIIIIllIlllIIllIlllIlIIllIlllllllIllIIIIlIIIIIIIIllllIIIlllIlIlII.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII.getWindow().handle(), 345) == 1;
      }

      boolean var4 = (var1.m() & 1) != 0;
      if (var2 == null) {
         var4 = var4
            || GLFW.glfwGetKey(lIlIIIlIlIllllllIllllIIIIllIlllIIllIlllIlIIllIlllllllIllIIIIlIIIIIIIIllllIIIlllIlIlII.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII.getWindow().handle(), 340) == 1
            || GLFW.glfwGetKey(lIlIIIlIlIllllllIllllIIIIllIlllIIllIlllIlIIllIlllllllIllIIIIlIIIIIIIIllllIIIlllIlIlII.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII.getWindow().handle(), 344) == 1;
      }

      if (!var3 && (var2 != null || !var4)) {
         return;
      }

      String var5 = this.a();
      if (var5 == null) {
         return;
      }

      var1.a(true);
      if (var2 == null) {
         if (var1.k() == 0) {
            String var6 = var5;
            if (!IIIlIlllllllIlIlIllIlIIIlIlIlIIIIIIllllIIIlIlIlIIIlIlllllIlIIllIIllllIlIIIllllIllllll.lllIlIIIIIllIIIIlllIlllIIIlllIllllIIIlIIlIlIIlllIIIIIlIllIlIlIlllIlIIlllIIlIlIIlllIlI.a().ae() && !var4) {
               var6 = ChatFormatting.stripFormatting(var5);
               if (var6 == null) {
                  var6 = var5;
               }
            }

            llIlIllIllIllIlIllllIIlIlllIIIlllIlIllIllIIlIIIlIIlIIllllllIIlIlIIllIIIlIlIllIIllIllI.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.a(var6);
            me.octo.client.utils.player.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.c("Copied chat message to clipboard!");
            return;
         }

         llIlIllIllIllIlIllllIIlIlllIIIlllIlIllIllIIlIIIlIIlIIllllllIIlIlIIllIIIlIlIllIIllIllI.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.a(var5);
      }

      me.octo.client.utils.player.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.c("Copied raw chat line to clipboard!");
   }

   private final String a() {
      String[] var1 = llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll.b();
      try {
         if (var1 != null) {
            return null;
         }

         var var2 = me.octo.client.utils.lIlIIIlIlIllllllIllllIIIIllIlllIIllIlllIlIIllIlllllllIllIIIIlIIIIIIIIllllIIIlllIlIlII.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII.gui;
         if (var2 == null) {
            return null;
         }
         var var3 = var2.getChat();
         if (var3 == null) {
            return null;
         }
         var var4 = (ChatComponentAccessor) var3;
         var var5 = new double[1];
         var var6 = new double[1];
         GLFW.glfwGetCursorPos(me.octo.client.utils.lIlIIIlIlIllllllIllllIIIIllIlllIIllIlllIlIIllIlllllllIllIIIIlIIIIIIIIllllIIIlllIlIlII.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII.getWindow().handle(), var5, var6);
         double var7 = var5[0] * (double)me.octo.client.utils.lIlIIIlIlIllllllIllllIIIIllIlllIIllIlllIlIIllIlllllllIllIIIIlIIIIIIIIllllIIIlllIlIlII.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII.getWindow().getGuiScaledWidth() / (double)me.octo.client.utils.lIlIIIlIlIllllllIllllIIIIllIlllIIllIlllIlIIllIlllllllIllIIIIlIIIIIIIIllllIIIlllIlIlII.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII.getWindow().getScreenWidth();
         double var8 = var6[0] * (double)me.octo.client.utils.lIlIIIlIlIllllllIllllIIIIllIlllIIllIlllIlIIllIlllllllIllIIIIlIIIIIIIIllllIIIlllIlIlII.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII.getWindow().getGuiScaledHeight() / (double)me.octo.client.utils.lIlIIIlIlIllllllIllllIIIIllIlllIIllIlllIlIIllIlllllllIllIIIIlIIIIIIIIllllIIIlllIlIlII.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII.getWindow().getScreenHeight();
         double var9 = var4.invokeGetScale();
         if (var9 <= 0.0) {
            return null;
         }
         double var10 = var7 / var9 - 4.0;
         double var11 = ((double)me.octo.client.utils.lIlIIIlIlIllllllIllllIIIIllIlllIIllIlllIlIIllIlllllllIllIIIIlIIIIIIIIllllIIIlllIlIlII.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII.getWindow().getGuiScaledHeight() - var8 - 40.0) / var9;
         if (var10 < 0.0) {
            return null;
         }
         if (var11 < 0.0) {
            return null;
         }
         int var12 = var4.invokeGetWidth();
         int var13 = var4.invokeGetHeight();
         if (var10 > (double)var12) {
            return null;
         }
         if (var11 > (double)var13) {
            return null;
         }
         int var14 = RangesKt.coerceAtLeast(var4.invokeGetLineHeight(), 1);
         int var15 = (int)(var11 / (double)var14) + var4.getChatScrollbarPos();
         if (var15 < 0) {
            return null;
         }
         var var16 = var4.getTrimmedMessages();
         if (var15 >= var16.size()) {
            return null;
         }
         Object var17 = var16.get(var15);
         Intrinsics.checkNotNullExpressionValue(var17, "get(...)");
         return this.a(var17);
      } catch (Throwable var17) {
         return null;
      }
   }

   private final String a(Object param1) {
      String[] var2 = llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll.b();
      List<String> var3 = CollectionsKt.listOf("content", "getContent", "text", "getText", "message", "getMessage", "string", "getString");
      Object fieldOwner = param1;
      for (String var5 : var3) {
         Method[] var8 = param1.getClass().getMethods();
         Intrinsics.checkNotNullExpressionValue(var8, "getMethods(...)");
         if (var2 != null) {
            fieldOwner = var8;
            break;
         }

         Method var6 = null;
         for (Method var13 : var8) {
            if (Intrinsics.areEqual(var13.getName(), var5) && var13.getParameterCount() == 0) {
               var6 = var13;
               break;
            }
         }

         if (var6 != null) {
            try {
               Object var7 = var6.invoke(param1);
               if (var7 == null) {
                  continue;
               }
               if (var7 instanceof String) {
                  return (String)var7;
               }
               if (var7 instanceof Component) {
                  return ((Component)var7).getString();
               }
               if (var7 instanceof FormattedCharSequence) {
                  return this.a((FormattedCharSequence)var7);
               }
               return var7.toString();
            } catch (Exception var9) {
               continue;
            }
         }
      }

      Field[] var4 = fieldOwner.getClass().getDeclaredFields();
      Intrinsics.checkNotNullExpressionValue(var4, "getDeclaredFields(...)");
      for (Field var7 : var4) {
         try {
            var7.setAccessible(true);
            if (var2 != null) {
               break;
            }
            Object var8 = var7.get(param1);
            if (var8 instanceof String) {
               return (String)var8;
            }
            if (var8 instanceof Component) {
               return ((Component)var8).getString();
            }
            if (var8 instanceof FormattedCharSequence) {
               return this.a((FormattedCharSequence)var8);
            }
            if (var8 instanceof Style) {
               continue;
            }
         } catch (Exception var9) {
            if (var2 != null) {
               break;
            }
         }
      }
      return param1.toString();
   }

   private final String a(FormattedCharSequence var1) {
      StringBuilder var2 = new StringBuilder();
      var1.accept((p0, p1, p2) -> a(var2, p0, p1, p2));
      String var10000 = var2.toString();
      short var10002 = 771;
      short var10003 = -7567;
      Intrinsics.checkNotNullExpressionValue(var10000, "toString(...)");
      return var10000;
   }

   private static final boolean a(StringBuilder var0, int var1, Style var2, int var3) {
      short var10001 = 777;
      short var10002 = -11170;
      Intrinsics.checkNotNullParameter(var2, "<unused var>");
      var0.appendCodePoint(var3);
      return true;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static {
      char[] var20 = null; // PX-FIX
   pxClinit: {
      String[] var5 = new String[16];
      int var3 = 0;
      String var2 = "ººx\u0080ß'-\u0005Mô\u0099%\"\u0004Ú1Eö\nÈzz¨v\u001dÆúµ~\rqØ\u001b\u0080\u0084Î<eõ\u0095ÐÛ\u0095\u0007\u0006`=\u0097Í+ú\tP¶i!\u000f\"\u008c\u0089K!¨cÒêí0ª\u0012à°`×ÖEöë>jC«+¡FIíãa¤¢\"8\u0000¶\u000fq\u009fM\u001a\u009a\u009e\fÙyV\u0082U\u001e\u0091\u009e\u0016ñ×]\u001a\u0098¡HÅc\fY¢çAK|g\"s\nU\u001c\nÈºz¾|\rËBúü\"Õ«}ó\u0018\u0013\u0014g>;Ç1ù¶±B<h¤aé\u000e\u008f\u0087}\u0014\u0084í)Uö7[¶\bB'+h\u001dC\u00985\u0006b\u0080¿î\t³";
      int var4 = "ººx\u0080ß'-\u0005Mô\u0099%\"\u0004Ú1Eö\nÈzz¨v\u001dÆúµ~\rqØ\u001b\u0080\u0084Î<eõ\u0095ÐÛ\u0095\u0007\u0006`=\u0097Í+ú\tP¶i!\u000f\"\u008c\u0089K!¨cÒêí0ª\u0012à°`×ÖEöë>jC«+¡FIíãa¤¢\"8\u0000¶\u000fq\u009fM\u001a\u009a\u009e\fÙyV\u0082U\u001e\u0091\u009e\u0016ñ×]\u001a\u0098¡HÅc\fY¢çAK|g\"s\nU\u001c\nÈºz¾|\rËBúü\"Õ«}ó\u0018\u0013\u0014g>;Ç1ù¶±B<h¤aé\u000e\u008f\u0087}\u0014\u0084í)Uö7[¶\bB'+h\u001dC\u00985\u0006b\u0080¿î\t³"
         .length();
      char var1 = 7;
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
                     case 0 -> 121;
                     case 1 -> 92;
                     case 2 -> 56;
                     case 3 -> 109;
                     case 4 -> 32;
                     case 5 -> 107;
                     default -> 113;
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
                     b = new String[16];
                     IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl = new lIIlIIlllllIIllIlIllIllIIIIllIllllIIllIIllIllIlIIIIIllIllIIlIIIllIllIIIIlIIIIllllIIII();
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

                  var2 = "i\u008f¿éP\u0015V\u000fvã²x\u0007§îLöaî´";
                  var4 = "i\u008f¿éP\u0015V\u000fvã²x\u0007§îLöaî´".length();
                  var1 = '\f';
                  var8 = -1;
            }

            var10000 = 18;
            var10001 = var2.substring(++var8, var8 + var1);
            var10002 = 0;
         }
      }
   }
}

   private static Throwable a(Throwable var0) {
      return var0;
   }

   private static String a(int var0, int var1) {
      int var2 = (var0 ^ 775) & 65535;
      if (b[var2] == null) {
         char[] var3 = a[var2].toCharArray();

         short var4 = switch (var3[0] & 0xFF) {
            case 0 -> 82;
            case 1 -> 205;
            case 2 -> 32;
            case 3 -> 230;
            case 4 -> 17;
            case 5 -> 79;
            case 6 -> 101;
            case 7 -> 27;
            case 8 -> 193;
            case 9 -> 13;
            case 10 -> 110;
            case 11 -> 121;
            case 12 -> 22;
            case 13 -> 37;
            case 14 -> 238;
            case 15 -> 208;
            case 16 -> 254;
            case 17 -> 215;
            case 18 -> 176;
            case 19 -> 92;
            case 20 -> 234;
            case 21 -> 188;
            case 22 -> 243;
            case 23 -> 226;
            case 24 -> 229;
            case 25 -> 228;
            case 26 -> 210;
            case 27 -> 239;
            case 28 -> 217;
            case 29 -> 137;
            case 30 -> 218;
            case 31 -> 251;
            case 32 -> 185;
            case 33 -> 144;
            case 34 -> 84;
            case 35 -> 54;
            case 36 -> 97;
            case 37 -> 6;
            case 38 -> 187;
            case 39 -> 106;
            case 40 -> 45;
            case 41 -> 149;
            case 42 -> 237;
            case 43 -> 70;
            case 44 -> 111;
            case 45 -> 67;
            case 46 -> 29;
            case 47 -> 221;
            case 48 -> 196;
            case 49 -> 167;
            case 50 -> 39;
            case 51 -> 56;
            case 52 -> 165;
            case 53 -> 73;
            case 54 -> 91;
            case 55 -> 184;
            case 56 -> 150;
            case 57 -> 219;
            case 58 -> 191;
            case 59 -> 0;
            case 60 -> 255;
            case 61 -> 233;
            case 62 -> 242;
            case 63 -> 36;
            case 64 -> 225;
            case 65 -> 140;
            case 66 -> 186;
            case 67 -> 214;
            case 68 -> 128;
            case 69 -> 49;
            case 70 -> 173;
            case 71 -> 93;
            case 72 -> 75;
            case 73 -> 89;
            case 74 -> 127;
            case 75 -> 98;
            case 76 -> 31;
            case 77 -> 52;
            case 78 -> 222;
            case 79 -> 204;
            case 80 -> 252;
            case 81 -> 8;
            case 82 -> 40;
            case 83 -> 112;
            case 84 -> 71;
            case 85 -> 35;
            case 86 -> 146;
            case 87 -> 115;
            case 88 -> 132;
            case 89 -> 55;
            case 90 -> 68;
            case 91 -> 88;
            case 92 -> 60;
            case 93 -> 118;
            case 94 -> 158;
            case 95 -> 30;
            case 96 -> 48;
            case 97 -> 78;
            case 98 -> 21;
            case 99 -> 169;
            case 100 -> 57;
            case 101 -> 94;
            case 102 -> 43;
            case 103 -> 231;
            case 104 -> 211;
            case 105 -> 227;
            case 106 -> 246;
            case 107 -> 100;
            case 108 -> 253;
            case 109 -> 58;
            case 110 -> 105;
            case 111 -> 86;
            case 112 -> 235;
            case 113 -> 26;
            case 114 -> 245;
            case 115 -> 14;
            case 116 -> 236;
            case 117 -> 83;
            case 118 -> 141;
            case 119 -> 195;
            case 120 -> 156;
            case 121 -> 44;
            case 122 -> 104;
            case 123 -> 63;
            case 124 -> 34;
            case 125 -> 179;
            case 126 -> 80;
            case 127 -> 241;
            case 128 -> 95;
            case 129 -> 189;
            case 130 -> 18;
            case 131 -> 240;
            case 132 -> 142;
            case 133 -> 209;
            case 134 -> 201;
            case 135 -> 125;
            case 136 -> 248;
            case 137 -> 223;
            case 138 -> 183;
            case 139 -> 199;
            case 140 -> 220;
            case 141 -> 113;
            case 142 -> 244;
            case 143 -> 61;
            case 144 -> 147;
            case 145 -> 81;
            case 146 -> 174;
            case 147 -> 123;
            case 148 -> 232;
            case 149 -> 117;
            case 150 -> 28;
            case 151 -> 135;
            case 152 -> 224;
            case 153 -> 180;
            case 154 -> 19;
            case 155 -> 64;
            case 156 -> 131;
            case 157 -> 170;
            case 158 -> 46;
            case 159 -> 138;
            case 160 -> 10;
            case 161 -> 192;
            case 162 -> 11;
            case 163 -> 20;
            case 164 -> 177;
            case 165 -> 87;
            case 166 -> 4;
            case 167 -> 99;
            case 168 -> 194;
            case 169 -> 143;
            case 170 -> 162;
            case 171 -> 250;
            case 172 -> 171;
            case 173 -> 9;
            case 174 -> 198;
            case 175 -> 129;
            case 176 -> 163;
            case 177 -> 164;
            case 178 -> 160;
            case 179 -> 151;
            case 180 -> 166;
            case 181 -> 178;
            case 182 -> 126;
            case 183 -> 12;
            case 184 -> 42;
            case 185 -> 1;
            case 186 -> 182;
            case 187 -> 102;
            case 188 -> 77;
            case 189 -> 90;
            case 190 -> 130;
            case 191 -> 172;
            case 192 -> 148;
            case 193 -> 65;
            case 194 -> 122;
            case 195 -> 38;
            case 196 -> 116;
            case 197 -> 247;
            case 198 -> 249;
            case 199 -> 157;
            case 200 -> 108;
            case 201 -> 152;
            case 202 -> 206;
            case 203 -> 154;
            case 204 -> 119;
            case 205 -> 212;
            case 206 -> 66;
            case 207 -> 120;
            case 208 -> 159;
            case 209 -> 103;
            case 210 -> 139;
            case 211 -> 161;
            case 212 -> 114;
            case 213 -> 168;
            case 214 -> 153;
            case 215 -> 51;
            case 216 -> 203;
            case 217 -> 62;
            case 218 -> 59;
            case 219 -> 133;
            case 220 -> 181;
            case 221 -> 175;
            case 222 -> 69;
            case 223 -> 33;
            case 224 -> 53;
            case 225 -> 197;
            case 226 -> 16;
            case 227 -> 207;
            case 228 -> 76;
            case 229 -> 155;
            case 230 -> 216;
            case 231 -> 134;
            case 232 -> 5;
            case 233 -> 213;
            case 234 -> 25;
            case 235 -> 96;
            case 236 -> 190;
            case 237 -> 24;
            case 238 -> 3;
            case 239 -> 200;
            case 240 -> 15;
            case 241 -> 202;
            case 242 -> 85;
            case 243 -> 145;
            case 244 -> 50;
            case 245 -> 136;
            case 246 -> 41;
            case 247 -> 109;
            case 248 -> 47;
            case 249 -> 23;
            case 250 -> 124;
            case 251 -> 2;
            case 252 -> 7;
            case 253 -> 107;
            case 254 -> 72;
            default -> 74;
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
