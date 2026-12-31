package me.octo.client;

import java.util.ArrayList;
import java.util.regex.Pattern;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import me.octo.client.events.impl.llIlIllIllIllIlIllllIIlIlllIIIlllIlIllIllIIlIIIlIIlIIllllllIIlIlIIllIIIlIlIllIIllIllI;
import me.octo.client.events.impl.base.annotations.SubscribeEvent;
import me.octo.client.utils.IIllIIIlIllllIlIlIIIlIIIlIIIlIIllIIllIIlIllIIIIlIlIIllIIllIIllllIlIIllIIIIIIllIllIlll;
import me.octo.client.utils.player.IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll;
import me.octo.client.utils.player.IlIllIIllIIIlllIlIIlIlIIIIIIlIIlIIlllIIIlIllIllllIlIIlIIlllIIIllIllIllIIlIIIlllllIllI;
import me.octo.client.utils.player.IllIIlIIIIlIIIlIlIlllllIIIIlllllIlIllIllIIllIIlllIllllIIIlIIIllIIlIIIIllIlIlIIIlllIll;
import net.minecraft.world.inventory.ContainerInput;
import net.minecraft.world.item.Items;
import org.jetbrains.annotations.NotNull;

public final class IllIlllIlIIlIIIIlIIIlIlIIlIIlIIlIllIlIIIlIlllIlllllIlllIllllIIllIIlIIIIlIllIlIlllIlII
   extends IlIlIIIllIIlIIlllIlIlIlIIlIIIlIllIllIIIllIIlIlIIllIIlIIlIlllIIIlllIlIIlIIIIlIllIlIlII {
   @NotNull
   private final Pattern IlIIlllIllIIlIlllIlIIlIIlIIIlllIIIllIlIllllllIlllIIIIIIlIlIIIIllIIlllIIlIlIIIIlllllII;
   private boolean llIllIllIllllllIllIlIIIlIllIIlIlIllIllIllIIIllIIlIlIIIllllllllIllIlllllIlIIlIlIlllllI;
   private static String[] c;
   private static String[] d;

   public IllIlllIlIIlIIIIlIIIlIlIIlIIlIIlIllIlIIIlIlllIlllllIlllIllllIIllIIlIIIIlIllIlIlllIlII() {
      short var10001 = 12909;
      short var10002 = -20244;
      super("Museum Scanner");
      var10001 = 12900;
      var10002 = -32128;
      Pattern var2 = Pattern.compile("Milestone:\\s*(\\d+)\\s*/\\s*(\\d+)");
      short var10003 = 12903;
      short var10004 = 30933;
      Intrinsics.checkNotNullExpressionValue(var2, "compile(...)");
      this.IlIIlllIllIIlIlllIlIIlIIlIIIlllIIIllIlIllllllIlllIIIIIIlIlIIIIllIIlllIIlIlIIIIlllllII = var2;
   }

   @NotNull
   public final Pattern n() {
      return this.IlIIlllIllIIlIlllIlIIlIIlIIIlllIIIllIlIllllllIlllIIIIIIlIlIIIIllIIlllIIlIlIIIIlllllII;
   }

   public final boolean o() {
      return this.llIllIllIllllllIllIlIIIlIllIIlIlIllIllIllIIIllIIlIlIIIllllllllIllIlllllIlIIlIlIlllllI;
   }

   public final void c(boolean var1) {
      this.llIllIllIllllllIllIlIIIlIllIIlIlIllIllIllIIIllIIlIlIIIllllllllIllIlllllIlIIlIlIlllllI = var1;
   }

   public void g() {
   }

   @SubscribeEvent
   public final void c(@NotNull llIlIllIllIllIlIllllIIlIlllIIIlllIlIllIllIIlIIIlIIlIIllllllIIlIlIIllIIIlIlIllIIllIllI param1) {
      int gate = IIllllIIIIlIIIIlllIIIlllIlIlIIllllllIllIlIllIlIIlIIlIIIIlIllIIlIlIlIIIIIIIlIlllIllIlI.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll.p();
      Intrinsics.checkNotNullParameter(param1, "event");
      if (!IllIIlIIIIlIIIlIlIlllllIIIIlllllIlIllIllIIllIIlllIllllIIIlIIIllIIlIIIIllIlIlIIIlllIll.m() || gate == 0 && !this.d().a((Number)500)) {
         return;
      }
      var slots = param1.m();
      if (slots == null) {
         return;
      }

      boolean home = Intrinsics.areEqual(param1.k(), "Your Museum");
      if (home || gate != 0) {
         if (gate == 0 ? !this.llIllIllIllllllIllIlIIIlIllIIlIlIllIllIllIIIllIIlIlIIIllllllllIllIlllllIlIIlIlIlllllI : !home) {
            var rewards = slots.get(52).getItem();
            if (rewards == null) {
               return;
            }
            var formatter = IIllIIIlIllllIlIlIIIlIIIlIIIlIIllIIllIIlIllIIIIlIlIIllIIllIIllllIlIIllIIIIIIllIllIlll.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI;
            String label = rewards.getHoverName().getString();
            Intrinsics.checkNotNullExpressionValue(label, "getString(...)");
            if (!Intrinsics.areEqual(formatter.a(label), "Museum Rewards")) {
               return;
            }

            var lore = IlIllIIllIIIlllIlIIlIlIIIIIIlIIlIIlllIIIlIllIllllIlIIlIIlllIIIllIllIllIIlIIIlllllIllI.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.d(rewards);
            var lines = new ArrayList<String>(CollectionsKt.collectionSizeOrDefault(lore, 10));
            Iterable<?> mapped = lines;
            for (var line : lore) {
               var cleaner = IIllIIIlIllllIlIlIIIlIIIlIIIlIIllIIllIIlIllIIIIlIlIIllIIllIIllllIlIIllIIIIIIllIllIlll.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI;
               String text = line.getString();
               Intrinsics.checkNotNullExpressionValue(text, "getString(...)");
               lines.add(cleaner.a(text));
               if (gate != 0) {
                  mapped = lore;
                  break;
               }
            }
            for (Object line : mapped) {
               var matcher = this.IlIIlllIllIIlIlllIlIIlIIlIIIlllIIIllIlIllllllIlllIIIIIIlIlIIIIllIIlllIIlIlIIIIlllllII.matcher((String)line);
               if (gate != 0) {
                  break;
               }
               if (matcher.find()) {
                  try {
                     var museum = lllIlIIIllllIllllllIIIIllllllIllIIllllIllIIIlllIllIllIIlIIllIIlIllIIllllIIlIlIIIllIIl.lIllllIlllIIllIllllllIIIIIIIIIIllIIlllIIIlllIIlIIIIllIIllIIllIIllIIIIlllIIIlIlllIlIlI.c();
                     String current = matcher.group(1);
                     Intrinsics.checkNotNullExpressionValue(current, "group(...)");
                     museum.a(Integer.parseInt(current));
                  } catch (Exception ignored) {
                     // Original 445..480 catches only this milestone update. Category failures propagate.
                     continue;
                  }
               }
            }

            boolean scanned = true;
            for (var category : lllIlIIIllllIllllllIIIIllllllIllIIllllIllIIIlllIllIllIIlIIllIIlIllIIllllIIlIlIIIllIIl.lIllllIlllIIllIllllllIIIIIIIIIIllIIlllIIIlllIIlIIIIllIIllIIllIIllIIIIlllIIIlIlllIlIlI.c().c().a()) {
               if (gate != 0) {
                  scanned = false;
                  break;
               }
               var stack = slots.get(category.b()).getItem();
               if (stack == null) {
                  continue;
               }
               var cleaner = IIllIIIlIllllIlIlIIIlIIIlIIIlIIllIIllIIlIllIIIIlIlIIllIIllIIllllIlIIllIIIIIIllIllIlll.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI;
               String name = stack.getHoverName().getString();
               Intrinsics.checkNotNullExpressionValue(name, "getString(...)");
               if (!Intrinsics.areEqual(cleaner.a(name), category.a())) {
                  continue;
               }
               var description = IlIllIIllIIIlllIlIIlIlIIIIIIlIIlIIlllIIIlIllIllllIlIIlIIlllIIIllIllIllIIlIIIlllllIllI.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.d(stack);
               var counts = new ArrayList<String>(CollectionsKt.collectionSizeOrDefault(description, 10));
               for (var line : description) {
                  var normalizer = IIllIIIlIllllIlIlIIIlIIIlIIIlIIllIIllIIlIllIIIIlIlIIllIIllIIllllIlIIllIIIIIIllIllIlll.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI;
                  String text = line.getString();
                  Intrinsics.checkNotNullExpressionValue(text, "getString(...)");
                  counts.add(normalizer.a(text));
               }
               for (String text : counts) {
                  // Regex.find$default mask 2 sets the start index to zero.
                  var result = new Regex("(\\d+)/(\\d+)").find(text, 0);
                  if (result != null) {
                     var values = result.getDestructured();
                     String count = values.getMatch().getGroupValues().get(1);
                     String total = values.getMatch().getGroupValues().get(2);
                     category.a(Integer.parseInt(count));
                     var museum = lllIlIIIllllIllllllIIIIllllllIllIIllllIllIIIlllIllIllIIlIIllIIlIllIIllllIIlIlIIIllIIl.lIllllIlllIIllIllllllIIIIIIIIIIllIIlllIIIlllIIlIIIIllIIllIIllIIllIIIIlllIIIlIlllIlIlI.c();
                     museum.b(museum.b() + category.c());
                     category.b(Integer.parseInt(total));
                  }
               }
            }
            if (scanned) {
               this.llIllIllIllllllIllIlIIIlIllIIlIlIllIllIllIIIllIIlIlIIIllllllllIllIlllllIlIIlIlIlllllI = true;
            }
            if (gate == 0) {
               return;
            }
         }

         lllIlIIIllllIllllllIIIIllllllIllIIllllIllIIIlllIllIllIIlIIllIIlIllIIllllIIlIlIIIllIIl.lIllllIlllIIllIllllllIIIIIIIIIIllIIlllIIIlllIIlIIIIllIIllIIllIIllIIIIlllIIIlIlllIlIlI.c().c().d();
         var player = IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI;
         var categories = lllIlIIIllllIllllllIIIIllllllIllIIllllIllIIIlllIllIllIIlIIllIIlIllIIllllIIlIlIIIllIIl.lIllllIlllIIllIllllllIIIIIIIIIIllIIlllIIIlllIIlIIIIllIIllIIllIIllIIIIlllIIIlIlllIlIlI.c().c();
         String name = lllIlIIIllllIllllllIIIIllllllIllIIllllIllIIIlllIllIllIIlIIllIIlIllIIllllIIlIlIIIllIIl.lIllllIlllIIllIllllllIIIIIIIIIIllIIlllIIIlllIIlIIIIllIIllIIllIIllIIIIlllIIIlIlllIlIlI.c().c().c();
         Intrinsics.checkNotNull(name);
         Integer index = categories.d(name);
         Intrinsics.checkNotNull(index);
         player.a(index.intValue(), 0, ContainerInput.PICKUP);
         this.d().f();
         if (gate == 0) {
            return;
         }
      }

      var category = lllIlIIIllllIllllllIIIIllllllIllIIllllIllIIIlllIllIllIIlIIllIIlIllIIllllIIlIlIIIllIIl.lIllllIlllIIllIllllllIIIIIIIIIIllIIlllIIIlllIIlIIIIllIIllIIllIIllIIIIlllIIIlIlllIlIlI.c().c().e();
      if (category == null) {
         return;
      }
      String title = param1.k();
      // StringsKt.contains$default mask 2 leaves both checks case-sensitive.
      if (gate == 0 && title == null || !StringsKt.contains(title, gate == 0 ? "Museum" : title, false)) {
         return;
      }
      boolean matches = StringsKt.contains(param1.k(), category.a(), false);
      if (gate == 0 && !matches) {
         return;
      }
      int index = gate == 0 ? 10 : (matches ? 1 : 0);
      while (index < 44) {
         var stack = slots.get(index).getItem();
         Intrinsics.checkNotNullExpressionValue(stack, "getItem(...)");
         var formatter = IIllIIIlIllllIlIlIIIlIIIlIIIlIIllIIllIIlIllIIIIlIlIIllIIllIIllllIlIIllIIIIIIllIllIlll.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI;
         String label = stack.getHoverName().getString();
         Intrinsics.checkNotNullExpressionValue(label, "getString(...)");
         String name = formatter.a(label);
         if (gate != 0) {
            break;
         }
         if (!Intrinsics.areEqual(stack.getItem(), Items.AIR)) {
            if (!Intrinsics.areEqual(stack.getItem(), Items.GRAY_DYE)
               && !Intrinsics.areEqual(stack.getItem(), Items.BLACK_STAINED_GLASS_PANE)) {
               category.e().add(name);
            } else if (Intrinsics.areEqual(stack.getItem(), Items.GRAY_DYE)) {
               category.f().add(name);
            }
         }
         ++index;
      }

      boolean next = Intrinsics.areEqual(slots.get(53).getItem().getItem(), Items.ARROW);
      if (gate == 0) {
         if (next) {
            IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.a(53, 0, ContainerInput.PICKUP);
            this.d().f();
            return;
         }
         if (!Intrinsics.areEqual(slots.get(48).getItem().getItem(), Items.ARROW)) {
            return;
         }
         IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.a(48, 0, ContainerInput.PICKUP);
         this.d().f();
         if (!lllIlIIIllllIllllllIIIIllllllIllIIllllIllIIIlllIllIllIIlIIllIIlIllIIllllIIlIlIIIllIIl.lIllllIlllIIllIllllllIIIIIIIIIIllIIlllIIIlllIIlIIIIllIIllIIllIIllIIIIlllIIIlIlllIlIlI.c().c().f()) {
            return;
         }
      } else if (!next) {
         return;
      }
      this.a(true);
      llllllIlllllIlIlIIlIlIIIlIlIIIlIIIlllIIlllIlllIIllIlIIIlIllIlIllllIlIlIlIIlllllllllIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.e(true);
      llllllIlllllIlIlIIlIlIIIlIlIIIlIIIlllIIlllIlllIIllIlIIIlIllIlIllllIlIlIlIIlllllllllIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.f(true);
   }

   public void j() {
      this.d().f();
      super.j();
   }

   public void k() {
      this.d().d();
      super.k();
   }

   private static Exception a(Exception var0) {
      return var0;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static {
      char[] var20 = null; // PX-FIX
   pxClinit: {
      String[] var5 = new String[12];
      int var3 = 0;
      String var2 = "J\u007f{\n0¨%Ð\u00899`ä¥øÖ\u009c\u009c\u0096Lù%\\]\u0088\u0092é5%\u000b¯\u000e7û£!7;$dm½Ìy\b¼\u0006]P\u0086puþ\fRð\u0092(6C¶ðû§~û\u000bÒ\u0001©\u001896R\u0001Éf<\u000e\u0018\u0085Fî\u008bÂ³[\u009fZ\u0092\u0085Ã#\u000eÞ\u0086öª{¥Åw3;\nA<6\u0005\u0093ÚdIü\noF³EI\u000f(³\n\u000e\u000ef\u0001áZ\u0099»\u0099µ¾TrdÜ\f";
      int var4 = "J\u007f{\n0¨%Ð\u00899`ä¥øÖ\u009c\u009c\u0096Lù%\\]\u0088\u0092é5%\u000b¯\u000e7û£!7;$dm½Ìy\b¼\u0006]P\u0086puþ\fRð\u0092(6C¶ðû§~û\u000bÒ\u0001©\u001896R\u0001Éf<\u000e\u0018\u0085Fî\u008bÂ³[\u009fZ\u0092\u0085Ã#\u000eÞ\u0086öª{¥Åw3;\nA<6\u0005\u0093ÚdIü\noF³EI\u000f(³\n\u000e\u000ef\u0001áZ\u0099»\u0099µ¾TrdÜ\f"
         .length();
      char var1 = 30;
      int var8 = -1;

      label52:
      while (true) {
         byte var10000 = 53;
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
                     case 0 -> 75;
                     case 1 -> 88;
                     case 2 -> 64;
                     case 3 -> 92;
                     case 4 -> 86;
                     case 5 -> 76;
                     default -> 8;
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
                     c = var5;
                     d = new String[12];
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

                  var2 = "½'ü&_\u0017\u001dÒ!~²\fÙç\u0088N¤n¤\u008bF>?>";
                  var4 = "½'ü&_\u0017\u001dÒ!~²\fÙç\u0088N¤n¤\u008bF>?>".length();
                  var1 = 11;
                  var8 = -1;
            }

            var10000 = 104;
            var10001 = var2.substring(++var8, var8 + var1);
            var10002 = 0;
         }
      }
   }
}

   private static String b(int var0, int var1) {
      int var2 = (var0 ^ 12900) & 65535;
      if (d[var2] == null) {
         char[] var3 = c[var2].toCharArray();

         short var4 = switch (var3[0] & 0xFF) {
            case 0 -> 87;
            case 1 -> 114;
            case 2 -> 172;
            case 3 -> 248;
            case 4 -> 174;
            case 5 -> 203;
            case 6 -> 222;
            case 7 -> 100;
            case 8 -> 196;
            case 9 -> 215;
            case 10 -> 190;
            case 11 -> 229;
            case 12 -> 135;
            case 13 -> 187;
            case 14 -> 13;
            case 15 -> 65;
            case 16 -> 68;
            case 17 -> 107;
            case 18 -> 78;
            case 19 -> 166;
            case 20 -> 72;
            case 21 -> 246;
            case 22 -> 99;
            case 23 -> 75;
            case 24 -> 151;
            case 25 -> 89;
            case 26 -> 155;
            case 27 -> 49;
            case 28 -> 186;
            case 29 -> 242;
            case 30 -> 93;
            case 31 -> 98;
            case 32 -> 70;
            case 33 -> 153;
            case 34 -> 38;
            case 35 -> 8;
            case 36 -> 33;
            case 37 -> 201;
            case 38 -> 221;
            case 39 -> 251;
            case 40 -> 133;
            case 41 -> 137;
            case 42 -> 50;
            case 43 -> 25;
            case 44 -> 134;
            case 45 -> 16;
            case 46 -> 31;
            case 47 -> 126;
            case 48 -> 184;
            case 49 -> 10;
            case 50 -> 79;
            case 51 -> 163;
            case 52 -> 7;
            case 53 -> 167;
            case 54 -> 208;
            case 55 -> 51;
            case 56 -> 147;
            case 57 -> 144;
            case 58 -> 205;
            case 59 -> 69;
            case 60 -> 1;
            case 61 -> 136;
            case 62 -> 34;
            case 63 -> 131;
            case 64 -> 108;
            case 65 -> 46;
            case 66 -> 42;
            case 67 -> 123;
            case 68 -> 81;
            case 69 -> 86;
            case 70 -> 0;
            case 71 -> 43;
            case 72 -> 168;
            case 73 -> 71;
            case 74 -> 207;
            case 75 -> 213;
            case 76 -> 182;
            case 77 -> 206;
            case 78 -> 240;
            case 79 -> 162;
            case 80 -> 236;
            case 81 -> 27;
            case 82 -> 97;
            case 83 -> 14;
            case 84 -> 41;
            case 85 -> 2;
            case 86 -> 91;
            case 87 -> 234;
            case 88 -> 24;
            case 89 -> 28;
            case 90 -> 171;
            case 91 -> 161;
            case 92 -> 111;
            case 93 -> 32;
            case 94 -> 115;
            case 95 -> 211;
            case 96 -> 244;
            case 97 -> 181;
            case 98 -> 76;
            case 99 -> 52;
            case 100 -> 152;
            case 101 -> 96;
            case 102 -> 21;
            case 103 -> 82;
            case 104 -> 90;
            case 105 -> 112;
            case 106 -> 139;
            case 107 -> 110;
            case 108 -> 5;
            case 109 -> 122;
            case 110 -> 119;
            case 111 -> 77;
            case 112 -> 127;
            case 113 -> 239;
            case 114 -> 227;
            case 115 -> 113;
            case 116 -> 149;
            case 117 -> 109;
            case 118 -> 56;
            case 119 -> 230;
            case 120 -> 22;
            case 121 -> 35;
            case 122 -> 217;
            case 123 -> 102;
            case 124 -> 159;
            case 125 -> 116;
            case 126 -> 180;
            case 127 -> 143;
            case 128 -> 39;
            case 129 -> 245;
            case 130 -> 224;
            case 131 -> 226;
            case 132 -> 233;
            case 133 -> 228;
            case 134 -> 164;
            case 135 -> 202;
            case 136 -> 192;
            case 137 -> 140;
            case 138 -> 188;
            case 139 -> 54;
            case 140 -> 29;
            case 141 -> 30;
            case 142 -> 12;
            case 143 -> 255;
            case 144 -> 57;
            case 145 -> 179;
            case 146 -> 15;
            case 147 -> 73;
            case 148 -> 58;
            case 149 -> 156;
            case 150 -> 210;
            case 151 -> 247;
            case 152 -> 160;
            case 153 -> 175;
            case 154 -> 118;
            case 155 -> 148;
            case 156 -> 194;
            case 157 -> 216;
            case 158 -> 200;
            case 159 -> 223;
            case 160 -> 19;
            case 161 -> 45;
            case 162 -> 177;
            case 163 -> 219;
            case 164 -> 241;
            case 165 -> 105;
            case 166 -> 173;
            case 167 -> 117;
            case 168 -> 80;
            case 169 -> 185;
            case 170 -> 88;
            case 171 -> 218;
            case 172 -> 23;
            case 173 -> 146;
            case 174 -> 125;
            case 175 -> 106;
            case 176 -> 74;
            case 177 -> 3;
            case 178 -> 18;
            case 179 -> 48;
            case 180 -> 63;
            case 181 -> 61;
            case 182 -> 20;
            case 183 -> 59;
            case 184 -> 94;
            case 185 -> 62;
            case 186 -> 189;
            case 187 -> 53;
            case 188 -> 47;
            case 189 -> 60;
            case 190 -> 243;
            case 191 -> 26;
            case 192 -> 157;
            case 193 -> 150;
            case 194 -> 55;
            case 195 -> 252;
            case 196 -> 232;
            case 197 -> 95;
            case 198 -> 254;
            case 199 -> 11;
            case 200 -> 250;
            case 201 -> 209;
            case 202 -> 121;
            case 203 -> 158;
            case 204 -> 176;
            case 205 -> 170;
            case 206 -> 44;
            case 207 -> 145;
            case 208 -> 249;
            case 209 -> 253;
            case 210 -> 9;
            case 211 -> 214;
            case 212 -> 191;
            case 213 -> 195;
            case 214 -> 165;
            case 215 -> 130;
            case 216 -> 66;
            case 217 -> 64;
            case 218 -> 67;
            case 219 -> 141;
            case 220 -> 84;
            case 221 -> 40;
            case 222 -> 6;
            case 223 -> 204;
            case 224 -> 120;
            case 225 -> 154;
            case 226 -> 237;
            case 227 -> 36;
            case 228 -> 193;
            case 229 -> 101;
            case 230 -> 17;
            case 231 -> 197;
            case 232 -> 124;
            case 233 -> 235;
            case 234 -> 198;
            case 235 -> 129;
            case 236 -> 220;
            case 237 -> 231;
            case 238 -> 92;
            case 239 -> 4;
            case 240 -> 132;
            case 241 -> 212;
            case 242 -> 104;
            case 243 -> 183;
            case 244 -> 238;
            case 245 -> 37;
            case 246 -> 103;
            case 247 -> 225;
            case 248 -> 199;
            case 249 -> 138;
            case 250 -> 178;
            case 251 -> 142;
            case 252 -> 83;
            case 253 -> 128;
            case 254 -> 169;
            default -> 85;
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

         d[var2] = new String(var3).intern();
      }

      return d[var2];
   }
}
