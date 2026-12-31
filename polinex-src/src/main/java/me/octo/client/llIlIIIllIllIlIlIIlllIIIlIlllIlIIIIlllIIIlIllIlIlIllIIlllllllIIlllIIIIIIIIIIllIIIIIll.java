package me.octo.client;

import java.util.ArrayList;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import me.octo.client.utils.IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll;
import me.octo.client.utils.IllIIlIllIIlIIlIIllIllllIlllIIIIlIllllIlIllllIIIllllIllIIlIllIIlllllllIIIlllIIIlIllII;
import me.octo.client.utils.IllllllIllllIIIIIlIIlIlIIIllIlIllIIlllIIllIlllllllllIIIllIlIIlIIIllIIIIIllIIIIIllllIl;
import me.octo.client.utils.lIIIIIllIIIlIIlIllIlIllllIlIlIIIllIlllllIlIllIIllllIIlIllIIIlllIIIllIIlIlIlIlIIIIIlIl;
import me.octo.client.utils.lIIIIlIIllIIlIlIIlIllIIllIIIlIllIIllIIIlIlIllIlIlIIlIlIIlIIlIIlIlIlIllllIIIllIIlIIIll;
import me.octo.client.utils.llIIIIlIIIllIIllIllIIllIlIIlIlIlllIlllIlIlIlIIlIlIIIIllllllIllIIIIlIllIllIIIlIIlIllll;
import me.octo.client.utils.llIlIllIllIllIlIllllIIlIlllIIIlllIlIllIllIIlIIIlIIlIIllllllIIlIlIIllIIIlIlIllIIllIllI;
import me.octo.client.utils.lllIIlIllIIIIIlIIIIlIllllllIIllIlIlIIlllllIIlIIlIIIIlIIllIIIlIlIIIllllIIIIlIlIIIIlIIl;
import me.octo.client.utils.lllIlIIIIllIIIlIllIllIlIIlIllIIlIlllIIlllIlIllIllIllIIIlllIIlIIIlIIIlIllIlllIIllIIIlI;
import me.octo.client.utils.lllIlIIllIlIIIIIllllIllIlllllIlIIIIIIlIlIllIIlIIlllIllIlllllIIIIIIlIIIIIlIllllIlllIll;
import net.minecraft.client.Minecraft;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class llIlIIIllIllIlIlIIlllIIIlIlllIlIIIIlllIIIlIllIlIlIllIIlllllllIIlllIIIIIIIIIIllIIIIIll {
   @NotNull
   private final Function1<lIIlIlIIllIlIllIlIllIllIlIlllllllllIIIIIlIIIIllIIIlllIIllllIIlIIIlIIIIIllIlllllIllIII, Unit> IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl;
   @NotNull
   private final Function0<Unit> lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII;
   private int IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl;
   private static String[] a;
   private static String[] b;

   public llIlIIIllIllIlIlIIlllIIIlIlllIlIIIIlllIIIlIllIlIlIllIIlllllllIIlllIIIIIIIIIIllIIIIIll(
      @NotNull Function1<? super lIIlIlIIllIlIllIlIllIllIlIlllllllllIIIIIlIIIIllIIIlllIIllllIIlIIIlIIIIIllIlllllIllIII, Unit> var1,
      @NotNull Function0<Unit> var2
   ) {
      short var10001 = 32453;
      short var10002 = 24020;
      Intrinsics.checkNotNullParameter(var1, "requestPopup");
      var10001 = 32498;
      var10002 = -3228;
      Intrinsics.checkNotNullParameter(var2, "dismissPopup");
      super();
      this.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl = ((Function1<lIIlIlIIllIlIllIlIllIllIlIlllllllllIIIIIlIIIIllIIIlllIIllllIIlIIIlIIIIIllIlllllIllIII,Unit>)(Object)(var1));
      this.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII = var2;
   }

   private final List<llIlIIIllIllIlIlIIlllIIIlIlllIlIIIIlllIIIlIllIlIlIllIIlllllllIIlllIIIIIIIIIIllIIIIIll.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll> a() {
      lllIlIIllIlIIIIIllllIllIlllllIlIIIIIIlIlIllIIlIIlllIllIlllllIIIIIIlIIIIIlIllllIlllIll[] guard = IIIlIIIIlIlllIlIlIllIlIlIlIIIIIlIlIIlIIlllllIlIllIlIIllIIllIIIIllIIlIIIIllIlIIIIlIIll.i();
      IdentityHashMap<llIIlllIlIIlllIIllIlIlIIIlIIllIlllIllIlIllIIllIlIllIIIlllIlIllllIIIIIlIIlllIlIIlIlIII, Boolean> seen = new IdentityHashMap<>();
      List<llIlIIIllIllIlIlIIlllIIIlIlllIlIIIIlllIIIlIllIlIlIllIIlllllllIIlllIIIIIIIIIIllIIIIIll.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll> tabs = new ArrayList<>();
      for (llIIlllIlIIlllIIllIlIlIIIlIIllIlllIllIlIllIIllIlIllIIIlllIlIllllIIIIIlIIlllIlIIlIlIII editor : llIIlllIlIIlllIIllIlIlIIIlIIllIlllIllIlIllIIllIlIllIIIlllIlIllllIIIIIlIIlllIlIIlIlIII.IIlllllIlIIlIllIllllIlIIlIIIlllllIIllIlIlIlIIIIlllIIlllIllIllIIIIIllllIIIIllllIIlIlII) {
         List<IllIllIlIIIlIllIllIllllllIlIllllllllIllIIlllIIIIIIIlllIIIllIlIllIIIlllIIllIIIlIIlIIlI> macros = lIlIllIlIlIllIlllllIlIlIIIlIllIIIllIIlllIIIIIIlIlIIllIIlIlllllIIIlllIlIllIIIlllIllIII.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl;
         if (guard == null) {
            return (List<llIlIIIllIllIlIlIIlllIIIlIlllIlIIIIlllIIIlIllIlIlIllIIlllllllIIlllIIIIIIIIIIllIIIIIll.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll>)(List<?>)macros;
         }
         for (IllIllIlIIIlIllIllIllllllIlIllllllllIllIIlllIIIIIIIlllIIIllIlIllIIIlllIIllIIIlIIlIIlI macro : macros) {
            if (llIlIlIllIIIllllIIIlIIlIlIIlIIllIllIlIlIIlIlIlIIlllIlIIlIllIIllIIIIlIIIllIIIllllllIII.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.b(macro) == editor) {
               if (macro != null && seen.put(editor, Boolean.TRUE) == null) {
                  tabs.add(new llIlIIIllIllIlIlIIlllIIIlIlllIlIIIIlllIIIlIllIlIlIllIIlllllllIIlllIIIIIIIIIIllIIIIIll.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll(macro, editor));
               }
               break;
            }
         }
      }
      return tabs;
   }

   @Nullable
   public final IllIllIlIIIlIllIllIllllllIlIllllllllIllIIlllIIIIIIIlllIIIllIlIllIIIlllIIllIIIlIIlIIlI b() {
      lllIlIIllIlIIIIIllllIllIlllllIlIIIIIIlIlIllIIlIIlllIllIlllllIIIIIIlIIIIIlIllllIlllIll[] var1 = IIIlIIIIlIlllIlIlIllIlIlIlIIIIIlIlIIlIIlllllIlIllIlIIllIIllIIIIllIIlIIIIllIlIIIIlIIll.i();
      if (var1 != null) {
         llIlIIIllIllIlIlIIlllIIIlIlllIlIIIIlllIIIlIllIlIlIllIIlllllllIIlllIIIIIIIIIIllIIIIIll.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll var10000 = (llIlIIIllIllIlIlIIlllIIIlIlllIlIIIIlllIIIlIllIlIlIllIIlllllllIIlllIIIIIIIIIIllIIIIIll.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll)CollectionsKt.getOrNull(
            this.a(), this.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl
         );
         if (var10000 != null) {
            return var10000.a();
         }
      }

      return null;
   }

   @Nullable
   public final llIIlllIlIIlllIIllIlIlIIIlIIllIlllIllIlIllIIllIlIllIIIlllIlIllllIIIIIlIIlllIlIIlIlIII c() {
      lllIlIIllIlIIIIIllllIllIlllllIlIIIIIIlIlIllIIlIIlllIllIlllllIIIIIIlIIIIIlIllllIlllIll[] var1 = IIIlIIIIlIlllIlIlIllIlIlIlIIIIIlIlIIlIIlllllIlIllIlIIllIIllIIIIllIIlIIIIllIlIIIIlIIll.i();
      if (var1 != null) {
         llIlIIIllIllIlIlIIlllIIIlIlllIlIIIIlllIIIlIllIlIlIllIIlllllllIIlllIIIIIIIIIIllIIIIIll.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll var10000 = (llIlIIIllIllIlIlIIlllIIIlIlllIlIIIIlllIIIlIllIlIlIllIIlllllllIIlllIIIIIIIIIIllIIIIIll.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll)CollectionsKt.getOrNull(
            this.a(), this.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl
         );
         if (var10000 != null) {
            return var10000.b();
         }
      }

      return null;
   }

   @Nullable
   public final IlIIlIIIlIIlIlIIlllIlllIIIlIlIllIllIIIlIlIllIIlIIIlIIllIlllIIllIIIIlIlIlllIllllllIIII a(
      float var1, float var2, float var3, float var4, int var5, int var6, float var7
   ) { IlIIlIIIlIIlIlIIlllIlllIIIlIlIllIllIIIlIlIllIIlIIIlIIllIlllIIllIIIIlIlIlllIllllllIIII var13 = null; // PX-FIX hoist
        
      lllIlIIllIlIIIIIllllIllIlllllIlIIIIIIlIlIllIIlIIlllIllIlllllIIIIIIlIIIIIlIllllIlllIll[] var8;
      List var9;
      label65: {
         llIlIIIllIllIlIlIIlllIIIlIlllIlIIIIlllIIIlIllIlIlIllIIlllllllIIlllIIIIIIIIIIllIIIIIll var22;
         label68: {
            lllIlIIllIlIIIIIllllIllIlllllIlIIIIIIlIlIllIIlIIlllIllIlllllIIIIIIlIIIIIlIllllIlllIll[] var10000 = IIIlIIIIlIlllIlIlIllIlIlIlIIIIIlIlIIlIIlllllIlIllIlIIllIIllIIIIllIIlIIIIllIlIIIIlIIll.i();
            var9 = this.a();
            var8 = var10000;
            int var21 = ((var9.isEmpty()) ? 1 : 0);
            if (var8 != null) {
               if (var21 != 0) {
                  short var10001 = 32473;
                  short var10002 = 32244;
                  lIIIIlIIllIIlIlIIlIllIIllIIIlIllIIllIIIlIlIllIlIlIIlIlIIlIIlIIlIlIlIllllIIIllIIlIIIll.lIIIIIIlllIlllllIlllIllIIIlIlllIllIlIllIIIlllIlIllIlIllllllIIlIIlIlllIIIlIIIlIIlIlIIl
                     .a(
                        "No editable macros found",
                        var1 + var3 / 2.0F,
                        var2 + var4 / 2.0F,
                        IllIIIlIIIIllIIlIlIIIlllIIllllIllllllIlIlIlIIlllIlIlIllllIIlIlIIlIIIlIIIIlIIlIIIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl
                           .c()
                     );
                  return null;
               }

               var22 = this;
               if (var8 == null) {
                  break label68;
               }

               var21 = this.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl;
            }

            if (var21 < var9.size()) {
               break label65;
            }

            var22 = this;
         }

         var22.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl = 0;
      }

      IlIIlIIIlIIlIlIIlllIlllIIIlIlIllIllIIIlIlIllIIlIIIlIIllIlllIIllIIIIlIlIlllIllllllIIII var10;
      float var11;
      float var12;
      label54: {
         var10 = null;
         var11 = var2 + 6.0F;
         var12 = 84.0F;
          var13 = this.a(
            var9, var1 + 8.0F, var11, var3 - 16.0F, var12, var5, var6
         );
         IlIIlIIIlIIlIlIIlllIlllIIIlIlIllIllIIIlIlIllIIlIIIlIIllIlllIIllIIIIlIlIlllIllllllIIII var23 = var13;
         if (var8 != null) {
            if (var13 == null) {
               break label54;
            }

            var23 = var13;
         }

         var10 = var23;
      }

      float var14;
      float var15;
      label70: {
         var14 = var11 + var12 + 10.0F;
         var15 = 34.0F;
         IlIIlIIIlIIlIlIIlllIlllIIIlIlIllIllIIIlIlIllIIlIIIlIIllIlllIIllIIIIlIlIlllIllllllIIII var16 = this.a(
            var1 + 8.0F, var14, var3 - 16.0F, var15, var5, var6
         );
         IlIIlIIIlIIlIlIIlllIlllIIIlIlIllIllIIIlIlIllIIlIIIlIIllIlllIIllIIIIlIlIlllIllllllIIII var24 = var16;
         if (var8 != null) {
            if (var16 == null) {
               break label70;
            }

            var24 = var10;
         }

         if (var8 != null) {
            if (var24 != null) {
               break label70;
            }

            var24 = var16;
         }

         var10 = var24;
      }

      float var17 = var14 + var15 + 10.0F;
      float var18 = var4 - (var17 - var2) - 8.0F;
      llIlIIIllIllIlIlIIlllIIIlIlllIlIIIIlllIIIlIllIlIlIllIIlllllllIIlllIIIIIIIIIIllIIIIIll.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll var19 = (llIlIIIllIllIlIlIIlllIIIlIlllIlIIIIlllIIIlIllIlIlIllIIlllllllIIlllIIIIIIIIIIllIIIIIll.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll)var9.get(
         this.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl
      );
      IlIIlIIIlIIlIlIIlllIlllIIIlIlIllIllIIIlIlIllIIlIIIlIIllIlllIIllIIIIlIlIlllIllllllIIII var20 = this.a(
         var19, var1 + 8.0F, var17, var3 - 16.0F, var18, var5, var6, var7
      );
      IlIIlIIIlIIlIlIIlllIlllIIIlIlIllIllIIIlIlIllIIlIIIlIIllIlllIIllIIIIlIlIlllIllllllIIII var25 = var20;
      if (var8 != null) {
         if (var20 != null) {
            if (var8 == null) {
               return var10;
            }

            if (var10 == null) {
               var10 = var20;
            }
         }

         var25 = var10;
      }

      return var25;
   }

   private final IlIIlIIIlIIlIlIIlllIlllIIIlIlIllIllIIIlIlIllIIlIIIlIIllIlllIIllIIIIlIlIlllIllllllIIII a(
      List<llIlIIIllIllIlIlIIlllIIIlIlllIlIIIIlllIIIlIllIlIlIllIIlllllllIIlllIIIIIIIIIIllIIIIIll.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll> tabs, float x, float y, float width, float height, int mouseX, int mouseY
   ) {
      float tabHeight = 38.0F;
      float gap = 6.0F;
      float rowGap = 6.0F;
      float left = x;
      lllIlIIllIlIIIIIllllIllIlllllIlIIIIIIlIlIllIIlIIlllIllIlllllIIIIIIlIIIIIlIllllIlllIll[] guard = IIIlIIIIlIlllIlIlIllIlIlIlIIIIIlIlIIlIIlllllIlIllIlIIllIIllIIIIllIIlIIIIllIlIIIIlIIll.i();
      float top = y;
      IlIIlIIIlIIlIlIIlllIlllIIIlIlIllIllIIIlIlIllIIlIIIlIIllIlllIIllIIIIlIlIlllIllllllIIII action = null;
      float icon = 34.0F;
      float pad = 6.0F;
      float iconGap = 6.0F;
      float end = 12.0F;
      int i = 0;
      for (llIlIIIllIllIlIlIIlllIIIlIlllIlIIIIlllIIIlIllIlIlIllIIlllllllIIlllIIIIIIIIIIllIIIIIll.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll tab : tabs) {
         int index = i++;
         String name = tab.b().a();
         String count = String.valueOf(llIlIlIllIIIllllIIIlIIlIlIIlIIllIllIlIlIIlIlIlIIlllIlIIlIllIIllIIIIlIIIllIIIllllllIII.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.d(tab.a()).size());
         float nameWidth = (float)lIIIIlIIllIIlIlIIlIllIIllIIIlIllIIllIIIlIlIllIlIlIIlIlIIlIIlIIlIlIlIllllIIIllIIlIIIll.a(lIIIIlIIllIIlIlIIlIllIIllIIIlIllIIllIIIlIlIllIlIlIIlIlIIlIIlIIlIlIlIllllIIIllIIlIIIll.IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll, name, false, 2, null);
         float countWidth = (float)lIIIIlIIllIIlIlIIlIllIIllIIIlIllIIllIIIlIlIllIlIlIIlIlIIlIIlIIlIlIlIllllIIIllIIlIIIll.a(lIIIIlIIllIIlIlIIlIllIIllIIIlIllIIllIIIlIlIllIlIlIIlIlIIlIIlIIlIlIlIllllIIIllIIlIIIll.IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII, count, false, 2, null);
         float tabWidth = pad + icon + iconGap + nameWidth + 6.0F + countWidth + end;
         if (guard != null && left + tabWidth > x + width) {
            left = x;
            top += tabHeight + rowGap;
            if (top + tabHeight > y + height) {
               break;
            }
         }
         boolean selected = guard == null ? left + tabWidth != x + width : index == this.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl;
         boolean hover = guard == null ? mouseX != left
            : mouseX >= left && mouseX <= left + tabWidth && mouseY >= top && mouseY <= top + tabHeight;
         llIIIIlIIIllIIllIllIIllIlIIlIlIlllIlllIlIlIlIIlIlIIIIllllllIllIIIIlIllIllIIIlIIlIllll fill = guard != null && selected ? IllIIIlIIIIllIIlIlIIIlllIIllllIllllllIlIlIlIIlllIlIlIllllIIlIlIIlIIIlIIIIlIIlIIIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.h()
            : (guard == null ? selected : hover) ? IllIIIlIIIIllIIlIlIIIlllIIllllIllllllIlIlIlIIlllIlIlIllllIIlIlIIlIIIlIIIIlIIlIIIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.g() : IllIIIlIIIIllIIlIlIIIlllIIllllIllllllIlIlIlIIlllIlIlIllllIIlIlIIlIIIlIIIIlIIlIIIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.j();
         llIIIIlIIIllIIllIllIIllIlIIlIlIlllIlllIlIlIlIIlIlIIIIllllllIllIIIIlIllIllIIIlIIlIllll edge = selected ? IllIIIlIIIIllIIlIlIIIlllIIllllIllllllIlIlIlIIlllIlIlIllllIIlIlIIlIIIlIIIIlIIlIIIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.z().a(0.75F) : IllIIIlIIIIllIIlIlIIIlllIIllllIllllllIlIlIlIIlllIlIlIllllIIlIlIIlIIIlIIIIlIIlIIIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.y().a(0.35F);
         lllIIlIllIIIIIlIIIIlIllllllIIllIlIlIIlllllIIlIIlIIIIlIIllIIIlIlIIIllllIIIIlIlIIIIlIIl.a(left, top, tabWidth, tabHeight, fill, IllIIIlIIIIllIIlIlIIIlllIIllllIllllllIlIlIlIIlllIlIlIllllIIlIlIIlIIIlIIIIlIIlIIIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.aq());
         lllIIlIllIIIIIlIIIIlIllllllIIllIlIlIIlllllIIlIIlIIIIlIIllIIIlIlIIIllllIIIIlIlIIIIlIIl.a(left, top, tabWidth, tabHeight, 1.0F, edge, IllIIIlIIIIllIIlIlIIIlllIIllllIllllllIlIlIlIIlllIlIlIllllIIlIlIIlIIIlIIIIlIIlIIIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.aq());
         IIIlllllIIllIlIllIIllIlIIllIIlIIlIIlllIlIIlIlIIIllllIllllllIIIIlIllIlllIIIIIIllIllIll.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll image = IIIlllllIIllIlIllIIllIlIIllIIlIIlIIlllIlIIlIlIIIllllIllllllIIIIlIllIlllIIIIIIllIllIll.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.c(tab.b().d());
         float iconX = left + pad - 2.0F;
         float iconY = top + (tabHeight - icon) / 2.0F - 1.0F;
         IllllllIllllIIIIIlIIlIlIIIllIlIllIIlllIIllIlllllllllIIIllIlIIlIIIllIIIIIllIIIIIllllIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.a(image.b(), image.a(), iconX, iconY, icon, selected || guard != null && hover ? 1.0F : 0.9F, true);
         float middle = top + tabHeight / 2.0F;
         lIIIIlIIllIIlIlIIlIllIIllIIIlIllIIllIIIlIlIllIlIlIIlIlIIlIIlIIlIlIlIllllIIIllIIlIIIll.d(lIIIIlIIllIIlIlIIlIllIIllIIIlIllIIllIIIlIlIllIlIlIIlIlIIlIIlIIlIlIlIllllIIIllIIlIIIll.IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll, name, left + pad + icon + iconGap, middle,
            selected ? IllIIIlIIIIllIIlIlIIIlllIIllllIllllllIlIlIlIIlllIlIlIllllIIlIlIIlIIIlIIIIlIIlIIIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.a() : IllIIIlIIIIllIIlIlIIIlllIIllllIllllllIlIlIlIIlllIlIlIllllIIlIlIIlIIIlIIIIlIIlIIIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.b(), false, 16, null);
         lIIIIlIIllIIlIlIIlIllIIllIIIlIllIIllIIIlIlIllIlIlIIlIlIIlIIlIIlIlIlIllllIIIllIIlIIIll.d(lIIIIlIIllIIlIlIIlIllIIllIIIlIllIIllIIIlIlIllIlIlIIlIlIIlIIlIIlIlIlIllllIIIllIIlIIIll.IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII, count, left + pad + icon + iconGap + nameWidth + 6.0F, middle,
            selected ? IllIIIlIIIIllIIlIlIIIlllIIllllIllllllIlIlIlIIlllIlIlIllllIIlIlIIlIIIlIIIIlIIlIIIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.c() : IllIIIlIIIIllIIlIlIIIlllIIllllIllllllIlIlIlIIlllIlIlIllllIIlIlIIlIIIlIIIIlIIlIIIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.c().a(0.55F), false, 16, null);
         if (guard == null) {
            break;
         }
         if (hover && action == null) {
            action = this.a(() -> a(this, index));
         }
         left += tabWidth + gap;
      }
      return action;
   }

   private final IlIIlIIIlIIlIlIIlllIlllIIIlIlIllIllIIIlIlIllIIlIIIlIIllIlllIIllIIIIlIlIlllIllllllIIII a(float x, float y, float width, float height, int mouseX, int mouseY) {
      IlIIlIIIlIIlIlIIlllIlllIIIlIlIllIllIIIlIlIllIIlIIIlIIllIlllIIllIIIIlIlIlllIllllllIIII action = null;
      float createWidth = 128.0F;
      lllIlIIllIlIIIIIllllIllIlllllIlIIIIIIlIlIllIIlIIlllIllIlllllIIIIIIlIIIIIlIllllIlllIll[] guard = IIIlIIIIlIlllIlIlIllIlIlIlIIIIIlIlIIlIIlllllIlIllIlIIllIIllIIIIllIIlIIIIllIlIIIIlIIll.i();
      float importWidth = 128.0F;
      float createX = x + width - createWidth;
      if (guard != null) {
         boolean hover = mouseX >= createX && mouseX <= createX + createWidth && mouseY >= y && mouseY <= y + height;
         this.a(createX, y, createWidth, height, "\n    <svg viewBox=\"0 0 24 24\" fill=\"none\" stroke=\"currentColor\" stroke-width=\"2\">\n        <line x1=\"12\" y1=\"5\" x2=\"12\" y2=\"19\"/>\n        <line x1=\"5\" y1=\"12\" x2=\"19\" y2=\"12\"/>\n    </svg>\n", "New route", hover, true);
         if (hover) {
            action = this.a(() -> a(this));
         }
      } else {
         action = this.a(() -> a(this));
      }
      float importX = createX - importWidth - 8.0F;
      boolean hover = guard == null ? mouseX != importX
         : mouseX >= importX && mouseX <= importX + importWidth && mouseY >= y && mouseY <= y + height;
      this.a(importX, y, importWidth, height, "\n        <svg viewBox=\"0 0 24 24\" fill=\"none\" stroke=\"currentColor\" stroke-width=\"2\">\n            <path d=\"M21 15v4a2 2 0 0 1-2 2H5a2 2 0 0 1-2-2v-4\"/>\n            <polyline points=\"7,10 12,15 17,10\"/>\n            <line x1=\"12\" y1=\"15\" x2=\"12\" y2=\"3\"/>\n        </svg>\n    ", "Import", hover, false);
      if (hover && guard != null && action == null) {
         action = this.a(() -> b(this));
      }
      return action;
   }

   private final void a(float x, float y, float width, float height, String icon, String title, boolean hover, boolean primary) {
      lllIlIIllIlIIIIIllllIllIlllllIlIIIIIIlIlIllIIlIIlllIllIlllllIIIIIIlIIIIIlIllllIlllIll[] guard = IIIlIIIIlIlllIlIlIllIlIlIlIIIIIlIlIIlIIlllllIlIllIlIIllIIllIIIIllIIlIIIIllIlIIIIlIIll.i();
      float pulse = lIIIIIllIIIlIIlIllIlIllllIlIlIIIllIlllllIlIllIIllllIIlIllIIIlllIIIllIIlIlIlIlIIIIIlIl.a(lIIIIIllIIIlIIlIllIlIllllIlIlIIIllIlllllIlIllIIllllIIlIllIIIlllIIIllIIlIlIlIlIIIIIlIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl, "editortab:btn:" + title, hover, 0.0F, 4, null);
      if (guard != null && pulse > 0.01F) {
         lIIIIIllIIIlIIlIllIlIllllIlIlIIIllIlllllIlIllIIllllIIlIllIIIlllIIIllIIlIlIlIlIIIIIlIl.a(lIIIIIllIIIlIIlIllIlIllllIlIlIIIllIlllllIlIllIIllllIIlIllIIIlllIIIllIIlIlIlIlIIIIIlIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl, x, y, width, height, IllIIIlIIIIllIIlIlIIIlllIIllllIllllllIlIlIlIIlllIlIlIllllIIlIlIIlIIIlIIIIlIIlIIIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.aq(), IllIIIlIIIIllIIlIlIIIlllIIllllIllllllIlIlIlIIlllIlIlIllllIIlIlIIlIIIlIIIIlIIlIIIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.ah(),
            pulse * (primary ? 0.6F : 0.45F), 4.0F, 0, 256, null);
      }
      llIIIIlIIIllIIllIllIIllIlIIlIlIlllIlllIlIlIlIIlIlIIIIllllllIllIIIIlIllIllIIIlIIlIllll fill;
      if (guard != null && primary) {
         fill = hover ? IllIIIlIIIIllIIlIlIIIlllIIllllIllllllIlIlIlIIlllIlIlIllllIIlIlIIlIIIlIIIIlIIlIIIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.g().b(6.0F, 6.0F, 6.0F) : IllIIIlIIIIllIIlIlIIIlllIIllllIllllllIlIlIlIIlllIlIlIllllIIlIlIIlIIIlIIIIlIIlIIIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.h();
      } else {
         fill = (guard == null ? pulse != 0.01F : hover) ? IllIIIlIIIIllIIlIlIIIlllIIllllIllllllIlIlIlIIlllIlIlIllllIIlIlIIlIIIlIIIIlIIlIIIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.g() : IllIIIlIIIIllIIlIlIIIlllIIllllIllllllIlIlIlIIlllIlIlIllllIIlIlIIlIIIlIIIIlIIlIIIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.j();
      }
      boolean active = primary || guard != null && hover;
      llIIIIlIIIllIIllIllIIllIlIIlIlIlllIlllIlIlIlIIlIlIIIIllllllIllIIIIlIllIllIIIlIIlIllll edge = active ? IllIIIlIIIIllIIlIlIIIlllIIllllIllllllIlIlIlIIlllIlIlIllllIIlIlIIlIIIlIIIIlIIlIIIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.z().a(0.7F) : IllIIIlIIIIllIIlIlIIIlllIIllllIllllllIlIlIlIIlllIlIlIllllIIlIlIIlIIIlIIIIlIIlIIIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.y().a(0.4F);
      lllIIlIllIIIIIlIIIIlIllllllIIllIlIlIIlllllIIlIIlIIIIlIIllIIIlIlIIIllllIIIIlIlIIIIlIIl.a(x, y, width, height, fill, IllIIIlIIIIllIIlIlIIIlllIIllllIllllllIlIlIlIIlllIlIlIllllIIlIlIIlIIIlIIIIlIIlIIIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.aq());
      lllIIlIllIIIIIlIIIIlIllllllIIllIlIlIIlllllIIlIIlIIIIlIIllIIIlIlIIIllllIIIIlIlIIIIlIIl.a(x, y, width, height, 1.0F, edge, IllIIIlIIIIllIIlIlIIIlllIIllllIllllllIlIlIlIIlllIlIlIllllIIlIlIIlIIIlIIIIlIIlIIIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.aq());
      llIIIIlIIIllIIllIllIIllIlIIlIlIlllIlllIlIlIlIIlIlIIIIllllllIllIIIIlIllIllIIIlIIlIllll text = active ? IllIIIlIIIIllIIlIlIIIlllIIllllIllllllIlIlIlIIlllIlIlIllllIIlIlIIlIIIlIIIIlIIlIIIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.a() : IllIIIlIIIIllIIlIlIIIlllIIllllIllllllIlIlIlIIlllIlIlIllllIIlIlIIlIIIlIIIIlIIlIIIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.b();
      float size = 16.0F;
      float labelWidth = (float)lIIIIlIIllIIlIlIIlIllIIllIIIlIllIIllIIIlIlIllIlIlIIlIlIIlIIlIIlIlIlIllllIIIllIIlIIIll.a(lIIIIlIIllIIlIlIIlIllIIllIIIlIllIIllIIIlIlIllIlIlIIlIlIIlIIlIIlIlIlIllllIIIllIIlIIIll.IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll, title, false, 2, null);
      float total = size + 10.0F + labelWidth;
      float left = x + (width - total) / 2.0F;
      float middle = y + height / 2.0F;
      lllIIlIllIIIIIlIIIIlIllllllIIllIlIlIIlllllIIlIIlIIIIlIIllIIIlIlIIIllllIIIIlIlIIIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.b(icon, left, middle - size / 2.0F + 0.5F, size, text, 1.0F);
      lIIIIlIIllIIlIlIIlIllIIllIIIlIllIIllIIIlIlIllIlIlIIlIlIIlIIlIIlIlIlIllllIIIllIIlIIIll.d(lIIIIlIIllIIlIlIIlIllIIllIIIlIllIIllIIIlIlIllIlIlIIlIlIIlIIlIIlIlIlIllllIIIllIIlIIIll.IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll, title, left + size + 10.0F, middle, text, false, 16, null);
   }

   private final IlIIlIIIlIIlIlIIlllIlllIIIlIlIllIllIIIlIlIllIIlIIIlIIllIlllIIllIIIIlIlIlllIllllllIIII a(
      llIlIIIllIllIlIlIIlllIIIlIlllIlIIIIlllIIIlIllIlIlIllIIlllllllIIlllIIIIIIIIIIllIIIIIll.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll tab, float x, float y, float width, float height, int mouseX, int mouseY, float delta
   ) {
      List<String> routes = llIlIlIllIIIllllIIIlIIlIlIIlIIllIllIlIlIIlIlIlIIlllIlIIlIllIIllIIIIlIIIllIIIllllllIII.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.d(tab.a());
      lllIlIIllIlIIIIIllllIllIlllllIlIIIIIIlIlIllIIlIIlllIllIlllllIIIIIIlIIIIIlIllllIlllIll[] guard = IIIlIIIIlIlllIlIlIllIlIlIlIIIIIlIlIIlIIlllllIlIllIlIIllIIllIIIIllIIlIIIIllIlIIIIlIIll.i();
      float cardWidth = (width - 10.0F) / 2;
      float cardHeight = 70.0F;
      IlIIlIIIlIIlIlIIlllIlllIIIlIlIllIllIIIlIlIllIIlIIIlIIllIlllIIllIIIIlIlIlllIllllllIIII action = null;
      boolean create = guard == null || mouseX >= x && mouseX <= x + cardWidth && mouseY >= y && mouseY <= y + cardHeight;
      if (guard != null) {
         this.a(x, y, cardWidth, cardHeight, create);
      }
      if (create) {
         action = this.a(() -> c(this));
      }
      String selected = llIlIlIllIIIllllIIIlIIlIlIIlIIllIllIlIlIIlIlIlIIlllIlIIlIllIIllIIIIlIIIllIIIllllllIII.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.c(tab.a());
      int index = 0;
      for (Object entry : routes) {
         int current = index++;
         if (guard == null) {
            break;
         }
         if (current < 0) {
            CollectionsKt.throwIndexOverflow();
         }
         String name = (String)entry;
         int slot = current + 1;
         int col = slot % 2;
         int row = slot / 2;
         float left = x + col * (cardWidth + 10.0F);
         float top = y + row * (cardHeight + 10.0F);
         if (top + cardHeight > y + height) {
            continue;
         }
         int count = llIlIlIllIIIllllIIIlIIlIlIIlIIllIllIlIlIIlIlIlIIlllIlIIlIllIIllIIIIlIIIllIIIllllllIII.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.b(tab.a(), name);
         boolean hover = mouseX >= left && mouseX <= left + cardWidth && mouseY >= top && mouseY <= top + cardHeight;
         boolean preset = llIlIlIllIIIllllIIIlIIlIlIIlIIllIllIlIlIIlIlIlIIlllIlIIlIllIIllIIIIlIIIllIIIllllllIII.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.b(tab.b(), name);
         boolean active = Intrinsics.areEqual(name, selected);
         int button = this.a(left, top, cardWidth, cardHeight, name, count, hover, mouseX, mouseY, preset, active);
         if (hover && action == null) {
            IllIllIlIIIlIllIllIllllllIlIllllllllIllIIlllIIIIIIIlllIIIllIlIllIIIlllIIllIIIlIIlIIlI macro = tab.a();
            llIIlllIlIIlllIIllIlIlIIIlIIllIlllIllIlIllIIllIlIllIIIlllIlIllllIIIIIlIIlllIlIIlIlIII editor = tab.b();
            if (preset) {
               action = this.a(() -> b(macro, name));
            } else {
               action = switch (button) {
                  case 0 -> this.a(() -> c(macro, name));
                  case 1 -> this.a(() -> a(this, editor, name));
                  case 2 -> this.a(() -> b(this, editor, name));
                  default -> this.a(() -> d(macro, name));
               };
            }
         }
      }
      return action;
   }

   private final IlIIlIIIlIIlIlIIlllIlllIIIlIlIllIllIIIlIlIllIIlIIIlIIllIlllIIllIIIIlIlIlllIllllllIIII a(final Function0<Unit> var1) {
      return new llIlIIIllIllIlIlIIlllIIIlIlllIlIIIIlllIIIlIllIlIlIllIIlllllllIIlllIIIIIIIIIIllIIIIIll$IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll(var1);
   }

   private final void a(float x, float y, float width, float height, boolean hover) {
      lllIlIIllIlIIIIIllllIllIlllllIlIIIIIIlIlIllIIlIIlllIllIlllllIIIIIIlIIIIIlIllllIlllIll[] guard = IIIlIIIIlIlllIlIlIllIlIlIlIIIIIlIlIIlIIlllllIlIllIlIIllIIllIIIIllIIlIIIIllIlIIIIlIIll.i();
      float pulse = lIIIIIllIIIlIIlIllIlIllllIlIlIIIllIlllllIlIllIIllllIIlIllIIIlllIIIllIIlIlIlIlIIIIIlIl.a(lIIIIIllIIIlIIlIllIlIllllIlIlIIIllIlllllIlIllIIllllIIlIllIIIlllIIIllIIlIlIlIlIIIIIlIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl, "editortab:createcard", hover, 0.0F, 4, null);
      if (guard != null && pulse > 0.01F) {
         lIIIIIllIIIlIIlIllIlIllllIlIlIIIllIlllllIlIllIIllllIIlIllIIIlllIIIllIIlIlIlIlIIIIIlIl.a(lIIIIIllIIIlIIlIllIlIllllIlIlIIIllIlllllIlIllIIllllIIlIllIIIlllIIIllIIlIlIlIlIIIIIlIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl, x, y, width, height, IllIIIlIIIIllIIlIlIIIlllIIllllIllllllIlIlIlIIlllIlIlIllllIIlIlIIlIIIlIIIIlIIlIIIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.aq(), IllIIIlIIIIllIIlIlIIIlllIIllllIllllllIlIlIlIIlllIlIlIllllIIlIlIIlIIIlIIIIlIIlIIIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.ah(), pulse * 0.4F, 4.0F, 0, 256, null);
      }
      llIIIIlIIIllIIllIllIIllIlIIlIlIlllIlllIlIlIlIIlIlIIIIllllllIllIIIIlIllIllIIIlIIlIllll fill = (guard == null ? pulse != 0.01F : hover) ? IllIIIlIIIIllIIlIlIIIlllIIllllIllllllIlIlIlIIlllIlIlIllllIIlIlIIlIIIlIIIIlIIlIIIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.g() : IllIIIlIIIIllIIlIlIIIlllIIllllIllllllIlIlIlIIlllIlIlIllllIIlIlIIlIIIlIIIIlIIlIIIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.e().a(0.6F);
      lllIIlIllIIIIIlIIIIlIllllllIIllIlIlIIlllllIIlIIlIIIIlIIllIIIlIlIIIllllIIIIlIlIIIIlIIl.a(x, y, width, height, fill, IllIIIlIIIIllIIlIlIIIlllIIllllIllllllIlIlIlIIlllIlIlIllllIIlIlIIlIIIlIIIIlIIlIIIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.aq());
      lllIIlIllIIIIIlIIIIlIllllllIIllIlIlIIlllllIIlIIlIIIIlIIllIIIlIlIIIllllIIIIlIlIIIIlIIl.a(x, y, width, height, 1.0F, IllIIIlIIIIllIIlIlIIIlllIIllllIllllllIlIlIlIIlllIlIlIllllIIlIlIIlIIIlIIIIlIIlIIIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.y().a(hover ? 0.8F : 0.35F), IllIIIlIIIIllIIlIlIIIlllIIllllIllllllIlIlIlIIlllIlIlIllllIIlIlIIlIIIlIIIIlIIlIIIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.aq());
      String label = "Create new route";
      float labelWidth = (float)lIIIIlIIllIIlIlIIlIllIIllIIIlIllIIllIIIlIlIllIlIlIIlIlIIlIIlIIlIlIlIllllIIIllIIlIIIll.a(lIIIIlIIllIIlIlIIlIllIIllIIIlIllIIllIIIlIlIllIlIlIIlIlIIlIIlIIlIlIlIllllIIIllIIlIIIll.IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll, label, false, 2, null);
      float size = 12.0F;
      float total = size + 8.0F + labelWidth;
      float left = x + (width - total) / 2.0F;
      float middle = y + height / 2.0F;
      lllIIlIllIIIIIlIIIIlIllllllIIllIlIlIIlllllIIlIIlIIIIlIIllIIIlIlIIIllllIIIIlIlIIIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.b("\n    <svg viewBox=\"0 0 24 24\" fill=\"none\" stroke=\"currentColor\" stroke-width=\"2\">\n        <line x1=\"12\" y1=\"5\" x2=\"12\" y2=\"19\"/>\n        <line x1=\"5\" y1=\"12\" x2=\"19\" y2=\"12\"/>\n    </svg>\n", left, middle - size / 2.0F, size, hover ? IllIIIlIIIIllIIlIlIIIlllIIllllIllllllIlIlIlIIlllIlIlIllllIIlIlIIlIIIlIIIIlIIlIIIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.a() : IllIIIlIIIIllIIlIlIIIlllIIllllIllllllIlIlIlIIlllIlIlIllllIIlIlIIlIIIlIIIIlIIlIIIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.c(), 1.0F);
      lIIIIlIIllIIlIlIIlIllIIllIIIlIllIIllIIIlIlIllIlIlIIlIlIIlIIlIIlIlIlIllllIIIllIIlIIIll.d(lIIIIlIIllIIlIlIIlIllIIllIIIlIllIIllIIIlIlIllIlIlIIlIlIIlIIlIIlIlIlIllllIIIllIIlIIIll.IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll, label, left + size + 8.0F, middle, hover ? IllIIIlIIIIllIIlIlIIIlllIIllllIllllllIlIlIlIIlllIlIlIllllIIlIlIIlIIIlIIIIlIIlIIIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.a() : IllIIIlIIIIllIIlIlIIIlllIIllllIllllllIlIlIlIIlllIlIlIllllIIlIlIIlIIIlIIIIlIIlIIIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.c(), false, 16, null);
   }

   private final int a(float x, float y, float width, float height, String name, int count, boolean hover,
      int mouseX, int mouseY, boolean preset, boolean selected) {
      lllIlIIllIlIIIIIllllIllIlllllIlIIIIIIlIlIllIIlIIlllIllIlllllIIIIIIlIIIIIlIllllIlllIll[] guard = IIIlIIIIlIlllIlIlIllIlIlIlIIIIIlIlIIlIIlllllIlIllIlIIllIIllIIIIllIIlIIIIllIlIIIIlIIll.i();
      float pulse = lIIIIIllIIIlIIlIllIlIllllIlIlIIIllIlllllIlIllIIllllIIlIllIIIlllIIIllIIlIlIlIlIIIIIlIl.a(lIIIIIllIIIlIIlIllIlIllllIlIlIIIllIlllllIlIllIIllllIIlIllIIIlllIIIllIIlIlIlIlIIIIIlIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl, "editortab:routecard:" + name, hover && (guard == null || !selected), 0.0F, 4, null);
      if (guard == null || pulse > 0.01F || selected) {
         float alpha = (guard == null ? pulse != 0.01F : selected) ? 0.55F : pulse * 0.4F;
         lIIIIIllIIIlIIlIllIlIllllIlIlIIIllIlllllIlIllIIllllIIlIllIIIlllIIIllIIlIlIlIlIIIIIlIl.a(lIIIIIllIIIlIIlIllIlIllllIlIlIIIllIlllllIlIllIIllllIIlIllIIIlllIIIllIIlIlIlIlIIIIIlIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl, x, y, width, height, IllIIIlIIIIllIIlIlIIIlllIIllllIllllllIlIlIlIIlllIlIlIllllIIlIlIIlIIIlIIIIlIIlIIIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.aq(), IllIIIlIIIIllIIlIlIIIlllIIllllIllllllIlIlIlIIlllIlIlIllllIIlIlIIlIIIlIIIIlIIlIIIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.ah(), alpha, 4.0F, 0, 256, null);
      }
      boolean highlighted = guard == null ? selected : hover;
      llIIIIlIIIllIIllIllIIllIlIIlIlIlllIlllIlIlIlIIlIlIIIIllllllIllIIIIlIllIllIIIlIIlIllll fill = guard != null && selected ? IllIIIlIIIIllIIlIlIIIlllIIllllIllllllIlIlIlIIlllIlIlIllllIIlIlIIlIIIlIIIIlIIlIIIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.h().a(0.35F)
         : highlighted ? IllIIIlIIIIllIIlIlIIIlllIIllllIllllllIlIlIlIIlllIlIlIllllIIlIlIIlIIIlIIIIlIIlIIIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.g().b(3.0F, 3.0F, 3.0F) : IllIIIlIIIIllIIlIlIIIlllIIllllIllllllIlIlIlIIlllIlIlIllllIIlIlIIlIIIlIIIIlIIlIIIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.j();
      llIIIIlIIIllIIllIllIIllIlIIlIlIlllIlllIlIlIlIIlIlIIIIllllllIllIIIIlIllIllIIIlIIlIllll edge = guard != null && selected ? IllIIIlIIIIllIIlIlIIIlllIIllllIllllllIlIlIlIIlllIlIlIllllIIlIlIIlIIIlIIIIlIIlIIIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.z().a(0.9F)
         : highlighted ? IllIIIlIIIIllIIlIlIIIlllIIllllIllllllIlIlIlIIlllIlIlIllllIIlIlIIlIIIlIIIIlIIlIIIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.z().a(0.7F) : IllIIIlIIIIllIIlIlIIIlllIIllllIllllllIlIlIlIIlllIlIlIllllIIlIlIIlIIIlIIIIlIIlIIIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.y().a(0.35F);
      lllIIlIllIIIIIlIIIIlIllllllIIllIlIlIIlllllIIlIIlIIIIlIIllIIIlIlIIIllllIIIIlIlIIIIlIIl.a(x, y, width, height, fill, IllIIIlIIIIllIIlIlIIIlllIIllllIllllllIlIlIlIIlllIlIlIllllIIlIlIIlIIIlIIIIlIIlIIIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.aq());
      lllIIlIllIIIIIlIIIIlIllllllIIllIlIlIIlllllIIlIIlIIIIlIIllIIIlIlIIIllllIIIIlIlIIIIlIIl.a(x, y, width, height, 1.0F, edge, IllIIIlIIIIllIIlIlIIIlllIIllllIllllllIlIlIlIIlllIlIlIllllIIlIlIIlIIIlIIIIlIIlIIIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.aq());
      float left = x + 16.0F;
      float middle = y + height / 2.0F;
      String label = name;
      if (guard != null && name.length() > 22) {
         String prefix = name.substring(0, 21);
         Intrinsics.checkNotNullExpressionValue(prefix, "substring(...)");
         label = prefix + "…";
      }
      lIIIIlIIllIIlIlIIlIllIIllIIIlIllIIllIIIlIlIllIlIlIIlIlIIlIIlIIlIlIlIllllIIIllIIlIIIll.d(lIIIIlIIllIIlIlIIlIllIIllIIIlIllIIllIIIlIlIllIlIlIIlIlIIlIIlIIlIlIlIllllIIIllIIlIIIll.IIllllIllllIIIIllIIlIllIIlIllIlIlllIlIlIlIIIllIllIllIllIlIIIlllIlllIlIllllIlIIlIIllll, label, left, middle - 9.0F,
         hover || guard != null && selected ? IllIIIlIIIIllIIlIlIIIlllIIllllIllllllIlIlIlIIlllIlIlIllllIIlIlIIlIIIlIIIIlIIlIIIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.a() : IllIIIlIIIIllIIlIlIIIlllIIllllIllllllIlIlIlIIlllIlIlIllllIIlIlIIlIIIlIIIIlIIlIIIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.a().a(0.92F), false, 16, null);
      String detail = guard != null && preset ? count + " waypoints · preset"
         : (guard == null ? (preset ? 1 : 0) : count) + " waypoints";
      lIIIIlIIllIIlIlIIlIllIIllIIIlIllIIllIIIlIlIllIlIlIIlIlIIlIIlIIlIlIlIllllIIIllIIlIIIll.d(lIIIIlIIllIIlIlIIlIllIIllIIIlIllIIllIIIlIlIllIlIlIIlIlIIlIIlIIlIlIlIllllIIIllIIlIIIll.IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll, detail, left, middle + 10.0F, IllIIIlIIIIllIIlIlIIIlllIIllllIllllllIlIlIlIIlllIlIlIllllIIlIlIIlIIIlIIIIlIIlIIIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.c(), false, 16, null);
      if (guard == null) {
         return preset ? 1 : 0;
      }
      if (preset) {
         return -1;
      }
      float buttonWidth = 54.0F;
      float buttonHeight = 40.0F;
      float size = 28.0F;
      float gap = 8.0F;
      float right = x + width - 16.0F;
      float editX = right - buttonWidth;
      float editY = y + (height - buttonHeight) / 2.0F;
      float uploadX = editX - size - gap;
      float deleteX = uploadX - size - gap;
      float iconY = y + (height - size) / 2.0F;
      int result = -1;
      if (this.a(deleteX, iconY, size, "\n        <svg viewBox=\"0 0 24 24\" fill=\"none\" stroke=\"currentColor\" stroke-width=\"2\">\n            <line x1=\"18\" y1=\"6\" x2=\"6\" y2=\"18\"/>\n            <line x1=\"6\" y1=\"6\" x2=\"18\" y2=\"18\"/>\n        </svg>\n    ", mouseX, mouseY)) {
         result = 2;
      }
      if (this.a(uploadX, iconY, size, "\n        <svg viewBox=\"0 0 24 24\" fill=\"none\" stroke=\"currentColor\" stroke-width=\"2\">\n            <path d=\"M21 15v4a2 2 0 0 1-2 2H5a2 2 0 0 1-2-2v-4\"/>\n            <polyline points=\"17,8 12,3 7,8\"/>\n            <line x1=\"12\" y1=\"3\" x2=\"12\" y2=\"15\"/>\n        </svg>\n    ", mouseX, mouseY)) {
         result = 1;
      }
      if (this.a(editX, editY, buttonWidth, buttonHeight, "\n        <svg viewBox=\"0 0 24 24\" fill=\"none\" stroke=\"currentColor\" stroke-width=\"2\">\n            <path d=\"M11 4H4a2 2 0 0 0-2 2v14a2 2 0 0 0 2 2h14a2 2 0 0 0 2-2v-7\"/>\n            <path d=\"m18.5 2.5 3 3L12 15l-4 1 1-4 9.5-9.5z\"/>\n        </svg>\n    ", mouseX, mouseY)) {
         result = 0;
      }
      return result;
   }

   private final boolean a(float x, float y, float width, float height, String icon, int mouseX, int mouseY) {
      lllIlIIllIlIIIIIllllIllIlllllIlIIIIIIlIlIllIIlIIlllIllIlllllIIIIIIlIIIIIlIllllIlllIll[] guard = IIIlIIIIlIlllIlIlIllIlIlIlIIIIIlIlIIlIIlllllIlIllIlIIllIIllIIIIllIIlIIIIllIlIIIIlIIll.i();
      boolean hover = guard == null ? mouseX != x
         : mouseX >= x && mouseX <= x + width && mouseY >= y && mouseY <= y + height;
      float pulse = lIIIIIllIIIlIIlIllIlIllllIlIlIIIllIlllllIlIllIIllllIIlIllIIIlllIIIllIIlIlIlIlIIIIIlIl.a(lIIIIIllIIIlIIlIllIlIllllIlIlIIIllIlllllIlIllIIllllIIlIllIIIlllIIIllIIlIlIlIlIIIIIlIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl, "editortab:primaryicon:" + x + "_" + y, hover, 0.0F, 4, null);
      if (guard != null && pulse > 0.01F) {
         lIIIIIllIIIlIIlIllIlIllllIlIlIIIllIlllllIlIllIIllllIIlIllIIIlllIIIllIIlIlIlIlIIIIIlIl.a(lIIIIIllIIIlIIlIllIlIllllIlIlIIIllIlllllIlIllIIllllIIlIllIIIlllIIIllIIlIlIlIlIIIIIlIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl, x, y, width, height, IllIIIlIIIIllIIlIlIIIlllIIllllIllllllIlIlIlIIlllIlIlIllllIIlIlIIlIIIlIIIIlIIlIIIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.aq(), IllIIIlIIIIllIIlIlIIIlllIIllllIllllllIlIlIlIIlllIlIlIllllIIlIlIIlIIIlIIIIlIIlIIIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.ah(), pulse * 0.55F, 4.0F, 0, 256, null);
      }
      llIIIIlIIIllIIllIllIIllIlIIlIlIlllIlllIlIlIlIIlIlIIIIllllllIllIIIIlIllIllIIIlIIlIllll fill = (guard == null ? pulse != 0.01F : hover) ? IllIIIlIIIIllIIlIlIIIlllIIllllIllllllIlIlIlIIlllIlIlIllllIIlIlIIlIIIlIIIIlIIlIIIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.h().b(8.0F, 8.0F, 8.0F) : IllIIIlIIIIllIIlIlIIIlllIIllllIllllllIlIlIlIIlllIlIlIllllIIlIlIIlIIIlIIIIlIIlIIIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.h();
      llIIIIlIIIllIIllIllIIllIlIIlIlIlllIlllIlIlIlIIlIlIIIIllllllIllIIIIlIllIllIIIlIIlIllll edge = hover ? IllIIIlIIIIllIIlIlIIIlllIIllllIllllllIlIlIlIIlllIlIlIllllIIlIlIIlIIIlIIIIlIIlIIIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.z().a(0.8F) : IllIIIlIIIIllIIlIlIIIlllIIllllIllllllIlIlIlIIlllIlIlIllllIIlIlIIlIIIlIIIIlIIlIIIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.y().a(0.5F);
      lllIIlIllIIIIIlIIIIlIllllllIIllIlIlIIlllllIIlIIlIIIIlIIllIIIlIlIIIllllIIIIlIlIIIIlIIl.a(x, y, width, height, fill, IllIIIlIIIIllIIlIlIIIlllIIllllIllllllIlIlIlIIlllIlIlIllllIIlIlIIlIIIlIIIIlIIlIIIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.aq());
      lllIIlIllIIIIIlIIIIlIllllllIIllIlIlIIlllllIIlIIlIIIIlIIllIIIlIlIIIllllIIIIlIlIIIIlIIl.a(x, y, width, height, 1.0F, edge, IllIIIlIIIIllIIlIlIIIlllIIllllIllllllIlIlIlIIlllIlIlIllllIIlIlIIlIIIlIIIIlIIlIIIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.aq());
      float size = 20.0F;
      lllIIlIllIIIIIlIIIIlIllllllIIllIlIlIIlllllIIlIIlIIIIlIIllIIIlIlIIIllllIIIIlIlIIIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.b(icon, x + (width - size) / 2.0F, y + (height - size) / 2.0F, size,
         hover ? IllIIIlIIIIllIIlIlIIIlllIIllllIllllllIlIlIlIIlllIlIlIllllIIlIlIIlIIIlIIIIlIIlIIIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.a() : IllIIIlIIIIllIIlIlIIIlllIIllllIllllllIlIlIlIIlllIlIlIllllIIlIlIIlIIIlIIIIlIIlIIIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.a().a(0.9F), 1.0F);
      return hover;
   }

   private final boolean a(float x, float y, float size, String icon, int mouseX, int mouseY) {
      lllIlIIllIlIIIIIllllIllIlllllIlIIIIIIlIlIllIIlIIlllIllIlllllIIIIIIlIIIIIlIllllIlllIll[] guard = IIIlIIIIlIlllIlIlIllIlIlIlIIIIIlIlIIlIIlllllIlIllIlIIllIIllIIIIllIIlIIIIllIlIIIIlIIll.i();
      boolean hover = guard == null ? mouseX != x
         : mouseX >= x && mouseX <= x + size && mouseY >= y && mouseY <= y + size;
      llIIIIlIIIllIIllIllIIllIlIIlIlIlllIlllIlIlIlIIlIlIIIIllllllIllIIIIlIllIllIIIlIIlIllll fill = hover ? IllIIIlIIIIllIIlIlIIIlllIIllllIllllllIlIlIlIIlllIlIlIllllIIlIlIIlIIIlIIIIlIIlIIIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.g() : IllIIIlIIIIllIIlIlIIIlllIIllllIllllllIlIlIlIIlllIlIlIllllIIlIlIIlIIIlIIIIlIIlIIIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.e().a(0.3F);
      lllIIlIllIIIIIlIIIIlIllllllIIllIlIlIIlllllIIlIIlIIIIlIIllIIIlIlIIIllllIIIIlIlIIIIlIIl.a(x, y, size, size, fill, 6.0F);
      lllIIlIllIIIIIlIIIIlIllllllIIllIlIlIIlllllIIlIIlIIIIlIIllIIIlIlIIIllllIIIIlIlIIIIlIIl.a(x, y, size, size, 1.0F, IllIIIlIIIIllIIlIlIIIlllIIllllIllllllIlIlIlIIlllIlIlIllllIIlIlIIlIIIlIIIIlIIlIIIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.y().a(hover ? 0.5F : 0.2F), 6.0F);
      float iconSize = size - 14.0F;
      lllIIlIllIIIIIlIIIIlIllllllIIllIlIlIIlllllIIlIIlIIIIlIIllIIIlIlIIIllllIIIIlIlIIIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.b(icon, x + (size - iconSize) / 2.0F, y + (size - iconSize) / 2.0F, iconSize,
         hover ? IllIIIlIIIIllIIlIlIIIlllIIllllIllllllIlIlIlIIlllIlIlIllllIIlIlIIlIIIlIIIIlIIlIIIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.a() : IllIIIlIIIIllIIlIlIIIlllIIllllIllllllIlIlIlIIlllIlIlIllllIIlIlIIlIIIlIIIIlIIlIIIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.b(), 1.0F);
      return hover;
   }

   private final void d() {
      lllIlIIllIlIIIIIllllIllIlllllIlIIIIIIlIlIllIIlIIlllIllIlllllIIIIIIlIIIIIlIllllIlllIll[] var1 = IIIlIIIIlIlllIlIlIllIlIlIlIIIIIlIlIIlIIlllllIlIllIlIIllIIllIIIIllIIlIIIIllIlIIIIlIIll.i();
      if (var1 != null) {
         llIlIIIllIllIlIlIIlllIIIlIlllIlIIIIlllIIIlIllIlIlIllIIlllllllIIlllIIIIIIIIIIllIIIIIll.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll var10000 = (llIlIIIllIllIlIlIIlllIIIlIlllIlIIIIlllIIIlIllIlIlIllIIlllllllIIlllIIIIIIIIIIllIIIIIll.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll)CollectionsKt.getOrNull(
            this.a(), this.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl
         );
         if (var10000 != null) {
            llIlIIIllIllIlIlIIlllIIIlIlllIlIIIIlllIIIlIllIlIlIllIIlllllllIIlllIIIIIIIIIIllIIIIIll.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll var2 = var10000;
            Function1 var3 = this.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl;
            short var10003 = 32471;
            short var10004 = 17557;
            String var4 = var2.b().a();
            short var10005 = 32486;
            short var10006 = -1785;
            String var5 = var4 + " · New file";
            var10006 = 32502;
            short var10007 = -25934;
            var3.invoke(
               new lIIlIlIIllIlIllIlIllIllIlIlllllllllIIIIIlIIIIllIIIlllIIllllIIlIIIlIIIIIllIlllllIllIII(
                  "New route",
                  var5,
                  "",
                  "Create",
                  null,
                  (kotlin.jvm.functions.Function1<String, Unit>) name -> a(this, var2, name),
                  null,
                  this.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII,
                  80,
                  null
               )
            );
            return;
         }
      }
   }

   private final void e() { short var13 = (short)0; // PX-FIX hoist
        
      String var2;
      boolean var6;
      label30: {
         label33: {
            lllIlIIllIlIIIIIllllIllIlllllIlIIIIIIlIlIllIIlIIlllIllIlllllIIIIIIlIIIIIlIllllIlllIll[] var10000 = IIIlIIIIlIlllIlIlIllIlIlIlIIIIIlIlIIlIIlllllIlIllIlIIllIIllIIIIllIIlIIIIllIlIIIIlIIll.i();
            var2 = llIlIllIllIllIlIllllIIlIlllIIIlllIlIllIllIIlIIIlIIlIIllllllIIlIlIIllIIIlIlIllIIllIllI.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI
               .g();
            lllIlIIllIlIIIIIllllIllIlllllIlIIIIIIlIlIllIIlIIlllIllIlllllIIIIIIlIIIIIlIllllIlllIll[] var1 = var10000;
            CharSequence var3 = var2;
            CharSequence var5 = var3;
            if (var1 != null) {
               if (var3 == null) {
                  break label33;
               }

               var5 = var3;
            }

            var6 = StringsKt.isBlank(var5);
            if (var1 == null) {
               break label30;
            }

            if (!var6) {
               var6 = false;
               break label30;
            }
         }

         var6 = true;
      }

      if (var6) {
         short var10002 = 32451;
         short var9 = 26054;
         var9 = 32464;
          var13 = 15979;
         IllIIlIllIIlIIlIIllIllllIlllIIIIlIllllIlIllllIIIllllIllIIlIllIIlllllllIIIlllIIIlIllII.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl
            .b(
               3000L,
               "Route editor",
               "Clipboard is empty",
               IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll.IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII
            );
      } else {
         llIlIIIllIllIlIlIIlllIIIlIlllIlIIIIlllIIIlIllIlIlIllIIlllllllIIlllIIIIIIIIIIllIIIIIll.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll var7 = (llIlIIIllIllIlIlIIlllIIIlIlllIlIIIIlllIIIlIllIlIlIllIIlllllllIIlllIIIIIIIIIIllIIIIIll.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll)CollectionsKt.getOrNull(
            this.a(), this.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl
         );
         if (var7 != null) {
            llIlIIIllIllIlIlIIlllIIIlIlllIlIIIIlllIIIlIllIlIlIllIIlllllllIIlllIIIIIIIIIIllIIIIIll.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll var4 = var7;
            Function1 var8 = this.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl;
            short var10003 = 32496;
            short var10004 = -27068;
            String var11 = var4.b().a();
            short var10005 = 32463;
            short var10006 = -24902;
            String var12 = var11 + " · name the imported route";
            long var14 = System.currentTimeMillis() % 100000;
            var10006 = 32507;
            short var10007 = -2772;
            String var15 = "imported_" + var14;
            var10006 = 32497;
            var10007 = -27557;
            var8.invoke(
               new lIIlIlIIllIlIllIlIllIllIlIlllllllllIIIIIlIIIIllIIIlllIIllllIIlIIIlIIIIIllIlllllIllIII(
                  "Import from clipboard",
                  var12,
                  var15,
                  "Create",
                  null,
                  (kotlin.jvm.functions.Function1<String, Unit>) rawName -> a(this, var4, var2, rawName),
                  null,
                  this.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII,
                  80,
                  null
               )
            );
         }
      }
   }

   private final void a(IllIllIlIIIlIllIllIllllllIlIllllllllIllIIlllIIIIIIIlllIIIllIlIllIIIlllIIllIIIlIIlIIlI var1, String var2) { String var13 = null; // PX-FIX hoist
        
      lllIlIIllIlIIIIIllllIllIlllllIlIIIIIIlIlIllIIlIIlllIllIlllllIIIIIIlIIIIIlIllllIlllIll[] var10000 = IIIlIIIIlIlllIlIlIllIlIlIlIIIIIlIlIIlIIlllllIlIllIlIIllIIllIIIIllIIlIIIIllIlIIIIlIIll.i();
      String var4 = this.a(var2);
      lllIlIIllIlIIIIIllllIllIlllllIlIIIIIIlIlIllIIlIIlllIllIlllllIIIIIIlIIIIIlIllllIlllIll[] var3 = var10000;
      int var15 = var4.length();
      if (var3 != null) {
         var15 = var15 == 0 ? 1 : 0;
      }

      if (var15 != 0) {
         short var25 = 32451;
         short var32 = 26054;
         var32 = 32503;
         short var38 = -6002;
         IllIIlIllIIlIIlIIllIllllIlllIIIIlIllllIlIllllIIIllllIllIIlIllIIlllllllIIIlllIIIlIllII.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl
            .b(
               3000L,
               "Route editor",
               "Invalid name",
               IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll.IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII
            );
      } else {
         llIIlllIlIIlllIIllIlIlIIIlIIllIlllIllIlIllIIllIlIllIIIlllIlIllllIIIIIlIIlllIlIIlIlIII var16 = llIlIlIllIIIllllIIIlIIlIlIIlIIllIllIlIlIIlIlIlIIlllIlIIlIllIIllIIIIlIIIllIIIllllllIII.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl
            .b(var1);
         if (var16 != null) {
            llIIlllIlIIlllIIllIlIlIIIlIIllIlllIllIlIllIIllIlIllIIIlllIlIllllIIIIIlIIlllIlIIlIlIII var5 = var16;
            llIlIIllIIlllIlIllIIllIllIIIIlIIlIIlIIIIIllIlIlllllIIIllIIllIIlIlIllIlIllIIlIlIIIIIlI var6 = new llIlIIllIIlllIlIllIIllIllIIIIlIIlIIlIIIIIllIlIlllllIIIllIIllIIlIlIllIlIllIIlIlIIIIIlI(
               var5.b()
            );
            llIIlllIlIIlllIIllIlIlIIIlIIllIlllIllIlIllIIllIlIllIIIlllIlIllllIIIIIlIIlllIlIIlIlIII var17 = var5;
            if (var3 != null) {
               if (var5.g()
                  == llIIlllIlIIlllIIllIlIlIIIlIIllIlllIllIlIllIIllIlIllIIIlllIlIllllIIIIIlIIlllIlIIlIlIII.IIIIIIIIlIIIIIlIlllIllllIllllIlIlllIIllIIlllIIIlIIIlllIlIlIlIIlllIIlllIIIIIlIIIlIIllI.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl
                  )
                {
                  boolean var18 = var6.e(var4);
                  if (var3 != null) {
                     if (var18) {
                        short var24 = 32451;
                        short var30 = 26054;
                        var30 = 32499;
                        short var37 = -19573;
                        IllIIlIllIIlIIlIIllIllllIlllIIIIlIllllIlIllllIIIllllIllIIlIllIIlllllllIIIlllIIIlIllII.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl
                           .b(
                              3000L,
                              "Route editor",
                              "Route already exists",
                              IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll.IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII
                           );
                        return;
                     }

                     var6.a(
                        var4,
                        new IIlllIIIIlIIlIIlIIIIllllIlIIlllIIIllllIIIllIlIIlIIllIIIllIlIlllIlllllIlIlIlIIIlllllll(
                           CollectionsKt.emptyList(), null, null, null, 14, null
                        )
                     );
                  }

                  short var10002 = 32451;
                  short var10003 = 26054;
                  short var10004 = 32472;
                  short var10005 = 32575;
                  IllIIlIllIIlIIlIIllIllllIlllIIIIlIllllIlIllllIIIllllIllIIlIllIIlllllllIIIlllIIIlIllII.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl
                     .b(
                        2500L,
                        "Route editor",
                        "Created " + var4,
                        IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl
                     );
                  llIlIlIllIIIllllIIIlIIlIlIIlIIllIllIlIlIIlIlIlIIlllIlIIlIllIIllIIIIlIIIllIIIllllllIII.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl
                     .c(var1, var4);
                  if (var3 != null) {
                     return;
                  }
               }

               var17 = var5;
            }

            boolean var19 = var17.i().isEmpty();
            if (var3 != null) {
               var19 = !var19;
            }

            if (var19) {
               Iterable var7 = var5.i();
               boolean var8 = false;

               label67: {
                  for (Object var10 : var7) {
                     String var11 = (String)var10;
                     boolean var12 = false;
                     var6.a(
                        var4,
                        var11,
                        new IIlllIIIIlIIlIIlIIIIllllIlIIlllIIIllllIIIllIlIIlIIllIIIllIlIlllIlllllIlIlIlIIIlllllll(
                           CollectionsKt.emptyList(), null, null, null, 14, null
                        )
                     );
                     if (var3 == null) {
                        break label67;
                     }

                     if (var3 == null) {
                        break;
                     }
                  }

                  short var21 = 32451;
                  short var26 = 26054;
                  short var34 = 32480;
                  short var39 = -31100;
                  IllIIlIllIIlIIlIIllIllllIlllIIIIlIllllIlIllllIIIllllIllIIlIllIIlllllllIIIlllIIIlIllII.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl
                     .b(
                        2500L,
                        "Route editor",
                        "Created folder " + var4,
                        IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl
                     );
                  llIlIlIllIIIllllIIIlIIlIlIIlIIllIllIlIlIIlIlIlIIlllIlIIlIllIIllIIIIlIIIllIIIllllllIII.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl
                     .c(var1, var4);
               }

               if (var3 != null) {
                  return;
               }
            }

            boolean var20 = var5.h().isEmpty();
            if (var3 != null) {
               var20 = !var20;
            }

            if (var20) {
                var13 = (String)CollectionsKt.first(var5.h());
               var6.a(
                  var13,
                  var4,
                  new IIlllIIIIlIIlIIlIIIIllllIlIIlllIIIllllIIIllIlIIlIIllIIIllIlIlllIlllllIlIlIlIIIlllllll(
                     CollectionsKt.emptyList(), null, null, null, 14, null
                  )
               );
               String var14 = var13 + "/" + var4;
               short var22 = 32451;
               short var27 = 26054;
               short var35 = 32495;
               short var40 = -19396;
               IllIIlIllIIlIIlIIllIllllIlllIIIIlIllllIlIllllIIIllllIllIIlIllIIlllllllIIIlllIIIlIllII.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl
                  .b(
                     2500L,
                     "Route editor",
                     "Created " + var14,
                     IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl
                  );
               llIlIlIllIIIllllIIIlIIlIlIIlIIllIllIlIlIIlIlIlIIlllIlIIlIllIIllIIIIlIIIllIIIllllllIII.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl
                  .c(var1, var14);
               if (var3 != null) {
                  return;
               }
            }

            short var23 = 32451;
            short var28 = 26054;
            var28 = 32462;
            short var36 = -18692;
            IllIIlIllIIlIIlIIllIllllIlllIIIIlIllllIlIllllIIIllllIllIIlIllIIlllllllIIIlllIIIlIllII.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl
               .b(
                  3000L,
                  "Route editor",
                  "This editor has no save target",
                  IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll.IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII
               );
         }
      }
   }

   private final void a(llIIlllIlIIlllIIllIlIlIIIlIIllIlllIllIlIllIIllIlIllIIIlllIlIllllIIIIIlIIlllIlIIlIlIII editor, String name) {
      lllIlIIllIlIIIIIllllIllIlllllIlIIIIIIlIlIllIIlIIlllIllIlllllIIIIIIlIIIIIlIllllIlllIll[] guard = IIIlIIIIlIlllIlIlIllIlIlIlIIIIIlIlIIlIIlllllIlIllIlIIllIIllIIIIllIIlIIIIllIlIIIIlIIll.i();
      llIlIIllIIlllIlIllIIllIllIIIIlIIlIIlIIIIIllIlIlllllIIIllIIllIIlIlIllIlIllIIlIlIIIIIlI files = new llIlIIllIIlllIlIllIIllIllIIIIlIIlIIlIIIIIllIlIlllllIIIllIIllIIlIlIllIlIllIIlIlIIIIIlI(editor.b());
      boolean deleted;
      if (StringsKt.contains(name, '/', false) && (guard == null || editor.i().isEmpty())) {
         List<String> parts = StringsKt.split(name, new char[]{'/'}, false, 2);
         java.nio.file.Path path = lIlIIIlIIIIIlIllIIllllIllIIIlIllllllIIIlIlIlllIIIIlIIIIIlIlIIIIlIIlIIlIllIlIIlIIlIlIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.a(editor.b(), parts.get(0), parts.get(1));
         try {
            deleted = path.toFile().exists() && (guard == null || path.toFile().delete());
         } catch (Exception failure) {
            deleted = false;
         }
      } else {
         deleted = editor.g() == llIIlllIlIIlllIIllIlIlIIIlIIllIlllIllIlIllIIllIlIllIIIlllIlIllllIIIIIlIIlllIlIIlIlIII.IIIIIIIIlIIIIIlIlllIllllIllllIlIlllIIllIIlllIIIlIIIlllIlIlIlIIlllIIlllIIIIIlIIIlIIllI.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl ? files.d(name) : files.c(name);
      }
      if (guard != null && deleted) {
         IllIIlIllIIlIIlIIllIllllIlllIIIIlIllllIlIllllIIIllllIllIIlIllIIlllllllIIIlllIIIlIllII.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.b(2500L, "Route editor", "Deleted " + name, IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl);
      } else {
         IllIIlIllIIlIIlIIllIllllIlllIIIIlIllllIlIllllIIIllllIllIIlIllIIlllllllIIIlllIIIlIllII.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.b(3000L, "Route editor", "Delete failed", IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll.IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII);
      }
   }

   private final void b(llIIlllIlIIlllIIllIlIlIIIlIIllIlllIllIlIllIIllIlIllIIIlllIlIllllIIIIIlIIlllIlIIlIlIII param1, String param2) {
      lllIlIIllIlIIIIIllllIllIlllllIlIIIIIIlIlIllIIlIIlllIllIlllllIIIIIIlIIIIIlIllllIlllIll[] var3 = IIIlIIIIlIlllIlIlIllIlIlIlIIIIIlIlIIlIIlllllIlIllIlIIllIIllIIIIllIIlIIIIllIlIIIIlIIll.i();
      llIlIIllIIlllIlIllIIllIllIIIIlIIlIIlIIIIIllIlIlllllIIIllIIllIIlIlIllIlIllIIlIlIIIIIlI var4 = new llIlIIllIIlllIlIllIIllIllIIIIlIIlIIlIIIIIllIlIlllllIIIllIIllIIlIlIllIlIllIIlIlIIIIIlI(param1.b());
      String var6;
      try {
         if (StringsKt.contains(param2, '/', false) && (var3 == null || param1.i().isEmpty())) {
            List<String> parts = StringsKt.split(param2, new char[]{'/'}, false, 2);
            IIlllIIIIlIIlIIlIIIIllllIlIIlllIIIllllIIIllIlIIlIIllIIIllIlIlllIlllllIlIlIlIIIlllllll route = var3 == null ? null : var4.a(parts.get(0), parts.get(1));
            var6 = route == null ? null : me.octo.client.utils.llllllIIIllllIIlllIIIlIlIIlIIIIlIIllllIlllIllIIIIllIIIlllIIlllIlIllllllIlIlllllllIIII.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.a(route);
         } else if (param1.g() == llIIlllIlIIlllIIllIlIlIIIlIIllIlllIllIlIllIIllIlIllIIIlllIlIllllIIIIIlIIlllIlIIlIlIII.IIIIIIIIlIIIIIlIlllIllllIllllIlIlllIIllIIlllIIIlIIIlllIlIlIlIIlllIIlllIIIIIlIIIlIIllI.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl) {
            if (var3 == null) {
               String part = CollectionsKt.firstOrNull(param1.i());
               if (part == null) {
                  return;
               }
               var6 = null;
            } else {
               IIlllIIIIlIIlIIlIIIIllllIlIIlllIIIllllIIIllIlIIlIIllIIIllIlIlllIlllllIlIlIlIIIlllllll route = var4.a(param2);
               var6 = route == null ? null : me.octo.client.utils.llllllIIIllllIIlllIIIlIlIIlIIIIlIIllllIlllIllIIIIllIIIlllIIlllIlIllllllIlIlllllllIIII.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.a(route);
            }
         } else if (var3 == null) {
            var6 = null;
         } else if (param1.g() == llIIlllIlIIlllIIllIlIlIIIlIIllIlllIllIlIllIIllIlIllIIIlllIlIllllIIIIIlIIlllIlIIlIlIII.IIIIIIIIlIIIIIlIlllIllllIllllIlIlllIIllIIlllIIIlIIIlllIlIlIlIIlllIIlllIIIIIlIIIlIIllI.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII && param1.i().size() > 1) {
            com.google.gson.JsonObject routes = new com.google.gson.JsonObject();
            for (String part : param1.i()) {
               IIlllIIIIlIIlIIlIIIIllllIlIIlllIIIllllIIIllIlIIlIIllIIIllIlIlllIlllllIlIlIlIIIlllllll route = var4.a(param2, part);
               if (route == null) {
                  route = new IIlllIIIIlIIlIIlIIIIllllIlIIlllIIIllllIIIllIlIIlIIllIIIllIlIlllIlllllIlIlIlIIIlllllll(CollectionsKt.emptyList(), null, null, null, 14, null);
               }
               routes.add(part, me.octo.client.utils.llllllIIIllllIIlllIIIlIlIIlIIIIlIIllllIlllIllIIIIllIIIlllIIlllIlIllllllIlIlllllllIIII.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.c(route));
            }
            var6 = me.octo.client.utils.llllllIIIllllIIlllIIIlIlIIlIIIIlIIllllIlllIllIIIIllIIIlllIIlllIlIllllllIlIlllllllIIII.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.a((Object)routes);
         } else if (param1.g() == llIIlllIlIIlllIIllIlIlIIIlIIllIlllIllIlIllIIllIlIllIIIlllIlIllllIIIIIlIIlllIlIIlIlIII.IIIIIIIIlIIIIIlIlllIllllIllllIlIlllIIllIIlllIIIlIIIlllIlIlIlIIlllIIlllIIIIIlIIIlIIllI.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII) {
            String part = CollectionsKt.firstOrNull(param1.i());
            if (part == null) {
               return;
            }
            IIlllIIIIlIIlIIlIIIIllllIlIIlllIIIllllIIIllIlIIlIIllIIIllIlIlllIlllllIlIlIlIIIlllllll route = var4.a(param2, part);
            var6 = route == null ? null : me.octo.client.utils.llllllIIIllllIIlllIIIlIlIIlIIIIlIIllllIlllIllIIIIllIIIlllIIlllIlIllllllIlIlllllllIIII.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.a(route);
         } else {
            var6 = null;
         }
      } catch (Exception var7) {
         // The original handler at 500 joins the failed-read branch at 505.
         var6 = null;
      }
      String var5 = var6;
      if (var3 == null) {
         lllIlIIIIllIIIlIllIllIlIIlIllIIlIlllIIlllIlIllIllIllIIIlllIIlIIIlIIIlIllIlllIIllIIIlI.e(var5);
      } else {
         if (var5 == null) {
            IllIIlIllIIlIIlIIllIllllIlllIIIIlIllllIlIllllIIIllllIllIIlIllIIlllllllIIIlllIIIlIllII.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.b(3000L, "Route editor", "Couldn't read route", IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll.IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII);
            return;
         }
         lllIlIIIIllIIIlIllIllIlIIlIllIIlIlllIIlllIlIllIllIllIIIlllIIlIIIlIIIlIllIlllIIllIIIlI.e("[Routes/Editor] uploading '" + param2 + "' type=" + param1.d());
      }
      new Thread(() -> a(param2, param1, var5, this)).start();
      IllIIlIllIIlIIlIIllIllllIlllIIIIlIllllIlIllllIIIllllIllIIlIllIIlllllllIIIlllIIIlIllII.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.b(2000L, "Route editor", "Uploading…", IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII);
   }

   private final void a(lIIllIIIIlIIlIIllIIlIllIIllIllIlIIlllIllIIIlIIllIlIIllIIlIIIlllIllIlIlIllIIlllIlIlllI result, llIIlllIlIIlllIIllIlIlIIIlIIllIlllIllIlIllIIllIlIllIIIlllIlIllllIIIIIlIIlllIlIIlIlIII editor, String name, String json) {
      lllIlIIllIlIIIIIllllIllIlllllIlIIIIIIlIlIllIIlIIlllIllIlllllIIIIIIlIIIIIlIllllIlllIll[] guard = IIIlIIIIlIlllIlIlIllIlIlIlIIIIIlIlIIlIIlllllIlIllIlIIllIIllIIIIllIIlIIIIllIlIIIIlIIll.i();
      if (guard != null && result == null) {
         llIlIllIllIllIlIllllIIlIlllIIIlllIlIllIllIIlIIIlIIlIIllllllIIlIlIIllIIIlIlIllIIllIllI.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.a(json);
         IllIIlIllIIlIIlIIllIllllIlllIIIIlIllllIlIllllIIIllllIllIIlIllIIlllllllIIIlllIIIlIllII.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.b(4000L, "Route editor", "Upload failed · copied JSON to clipboard", IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll.IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII);
         return;
      }
      boolean success = result.a();
      if (guard != null && success) {
         IllIIlIllIIlIIlIIllIllllIlllIIIIlIllllIlIllllIIIllllIllIIlIllIIlllllllIIIlllIIIlIllII.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.b(3500L, "Route editor", "Uploaded " + name, IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl);
         return;
      }
      if (guard == null ? success : result.b()) {
         this.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.invoke(new lIIlIlIIllIlIllIlIllIllIlIlllllllllIIIIIlIIIIllIIIlllIIllllIIlIIIlIIIIIllIlllllIllIII(
            "Route already uploaded",
            "'" + name + "' exists on the browser. Update it, rename, or cancel.",
            name,
            "Rename & upload",
            "Update existing",
            newName -> a(this, editor, json, newName),
            () -> b(result, json, this, editor, name),
            this.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII
         ));
         return;
      }
      String message = guard == null ? null : result.c();
      IllIIlIllIIlIIlIIllIllllIlllIIIIlIllllIlIllllIIIllllIllIIlIllIIlllllllIIIlllIIIlIllII.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.b(3500L, "Route editor", message == null ? "Upload failed" : message, IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll.IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII);
   }

   private final String a(String var1) {
      CharSequence var2 = StringsKt.trim(var1).toString();
      short var10002 = 32510;
      short var10003 = -26212;
      Regex var3 = new Regex("[^A-Za-z0-9_-]");
      String var4 = "_";
      return var3.replace(var2, var4);
   }

   private static final Unit a(llIlIIIllIllIlIlIIlllIIIlIlllIlIIIIlllIIIlIllIlIlIllIIlllllllIIlllIIIIIIIIIIllIIIIIll var0, int var1) {
      var0.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl = var1;
      return Unit.INSTANCE;
   }

   private static final Unit a(llIlIIIllIllIlIlIIlllIIIlIlllIlIIIIlllIIIlIllIlIlIllIIlllllllIIlllIIIIIIIIIIllIIIIIll var0) {
      var0.d();
      return Unit.INSTANCE;
   }

   private static final Unit b(llIlIIIllIllIlIlIIlllIIIlIlllIlIIIIlllIIIlIllIlIlIllIIlllllllIIlllIIIIIIIIIIllIIIIIll var0) {
      var0.e();
      return Unit.INSTANCE;
   }

   private static final Unit b(IllIllIlIIIlIllIllIllllllIlIllllllllIllIIlllIIIIIIIlllIIIllIlIllIIIlllIIllIIIlIIlIIlI var0, String var1) {
      llIlIlIllIIIllllIIIlIIlIlIIlIIllIllIlIlIIlIlIlIIlllIlIIlIllIIllIIIIlIIIllIIIllllllIII.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl
         .a(var0, var1);
      return Unit.INSTANCE;
   }

   private static final Unit c(IllIllIlIIIlIllIllIllllllIlIllllllllIllIIlllIIIIIIIlllIIIllIlIllIIIlllIIllIIIlIIlIIlI var0, String var1) {
      llIlIlIllIIIllllIIIlIIlIlIIlIIllIllIlIlIIlIlIlIIlllIlIIlIllIIllIIIIlIIIllIIIllllllIII.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl
         .c(var0, var1);
      return Unit.INSTANCE;
   }

   private static final Unit a(
      llIlIIIllIllIlIlIIlllIIIlIlllIlIIIIlllIIIlIllIlIlIllIIlllllllIIlllIIIIIIIIIIllIIIIIll var0,
      llIIlllIlIIlllIIllIlIlIIIlIIllIlllIllIlIllIIllIlIllIIIlllIlIllllIIIIIlIIlllIlIIlIlIII var1,
      String var2
   ) {
      var0.b(var1, var2);
      return Unit.INSTANCE;
   }

   private static final Unit b(
      llIlIIIllIllIlIlIIlllIIIlIlllIlIIIIlllIIIlIllIlIlIllIIlllllllIIlllIIIIIIIIIIllIIIIIll var0,
      llIIlllIlIIlllIIllIlIlIIIlIIllIlllIllIlIllIIllIlIllIIIlllIlIllllIIIIIlIIlllIlIIlIlIII var1,
      String var2
   ) {
      var0.a(var1, var2);
      return Unit.INSTANCE;
   }

   private static final Unit d(IllIllIlIIIlIllIllIllllllIlIllllllllIllIIlllIIIIIIIlllIIIllIlIllIIIlllIIllIIIlIIlIIlI var0, String var1) {
      llIlIlIllIIIllllIIIlIIlIlIIlIIllIllIlIlIIlIlIlIIlllIlIIlIllIIllIIIIlIIIllIIIllllllIII.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl
         .a(var0, var1);
      return Unit.INSTANCE;
   }

   private static final Unit c(llIlIIIllIllIlIlIIlllIIIlIlllIlIIIIlllIIIlIllIlIlIllIIlllllllIIlllIIIIIIIIIIllIIIIIll var0) {
      var0.d();
      return Unit.INSTANCE;
   }

   private static final Unit a(
      llIlIIIllIllIlIlIIlllIIIlIlllIlIIIIlllIIIlIllIlIlIllIIlllllllIIlllIIIIIIIIIIllIIIIIll var0,
      llIlIIIllIllIlIlIIlllIIIlIlllIlIIIIlllIIIlIllIlIlIllIIlllllllIIlllIIIIIIIIIIllIIIIIll.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll var1,
      String var2
   ) {
      short var10001 = 32483;
      short var10002 = -32550;
      Intrinsics.checkNotNullParameter(var2, "name");
      var0.a(var1.a(), var2);
      return Unit.INSTANCE;
   }

   private static final Unit a(llIlIIIllIllIlIlIIlllIIIlIlllIlIIIIlllIIIlIllIlIlIllIIlllllllIIlllIIIIIIIIIIllIIIIIll page, llIlIIIllIllIlIlIIlllIIIlIlllIlIIIIlllIIIlIllIlIlIllIIlllllllIIlllIIIIIIIIIIllIIIIIll.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll tab, String json, String rawName) {
      lllIlIIllIlIIIIIllllIllIlllllIlIIIIIIlIlIllIIlIIlllIllIlllllIIIIIIlIIIIIlIllllIlllIll[] guard = IIIlIIIIlIlllIlIlIllIlIlIlIIIIIlIlIIlIIlllllIlIllIlIIllIIllIIIIllIIlIIIIllIlIIIIlIIll.i();
      Intrinsics.checkNotNullParameter(rawName, "rawName");
      String name = page.a(rawName);
      llIlIIllIIlllIlIllIIllIllIIIIlIIlIIlIIIIIllIlIlllllIIIllIIllIIlIlIllIlIllIIlIlIIIIIlI files = new llIlIIllIIlllIlIllIIllIllIIIIlIIlIIlIIIIIllIlIlllllIIIllIIllIIlIlIllIlIllIIlIlIIIIIlI(tab.b().b());
      try {
         me.octo.client.utils.llllllIIIllllIIlllIIIlIlIIlIIIIlIIllllIlllIllIIIIllIIIlllIIlllIlIllllllIlIlllllllIIII codec = me.octo.client.utils.llllllIIIllllIIlllIIIlIlIIlIIIIlIIllllIlllIllIIIIllIIIlllIIlllIlIllllllIlIlllllllIIII.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl;
         IIlllIIIIlIIlIIlIIIIllllIlIIlllIIIllllIIIllIlIIlIIllIIIllIlIlllIlllllIlIlIlIIIlllllll route = me.octo.client.utils.llllllIIIllllIIlllIIIlIlIIlIIIIlIIllllIlllIllIIIIllIIIlllIIlllIlIllllllIlIlllllllIIII.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII.fromJson(json, IIlllIIIIlIIlIIlIIIIllllIlIIlllIIIllllIIIllIlIIlIIllIIIllIlIlllIlllllIlIlIlIIIlllllll.class);
         if (guard != null) {
            llIIlllIlIIlllIIllIlIlIIIlIIllIlllIllIlIllIIllIlIllIIIlllIlIllllIIIIIlIIlllIlIIlIlIII.IIIIIIIIlIIIIIlIlllIllllIllllIlIlllIIllIIlllIIIlIIIlllIlIlIlIIlllIIlllIIIIIlIIIlIIllI type = tab.b().g();
            switch (llIlIIIllIllIlIlIIlllIIIlIlllIlIIIIlllIIIlIllIlIlIllIIlllllllIIlllIIIIIIIIIIllIIIIIll$IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl[type.ordinal()]) {
               case 1:
                  files.a(name, route);
                  break;
               case 2:
                  for (String part : tab.b().i()) {
                     files.a(name, part, route);
                  }
                  break;
            }
            IllIIlIllIIlIIlIIllIllllIlllIIIIlIllllIlIllllIIIllllIllIIlIllIIlllllllIIIlllIIIlIllII.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.b(2500L, "Route editor", "Imported " + name, IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl);
         }
      } catch (Exception failure) {
         IllIIlIllIIlIIlIIllIllllIlllIIIIlIllllIlIllllIIIllllIllIIlIllIIlllllllIIIlllIIIlIllII.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.b(3500L, "Route editor", "Invalid route JSON", IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll.IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII);
      }
      return Unit.INSTANCE;
   }

   private static final void a(
      lIIllIIIIlIIlIIllIIlIllIIllIllIlIIlllIllIIIlIIllIlIIllIIlIIIlllIllIlIlIllIIlllIlIlllI var0,
      String var1,
      llIlIIIllIllIlIlIIlllIIIlIlllIlIIIIlllIIIlIllIlIlIllIIlllllllIIlllIIIIIIIIIIllIIIIIll var2,
      llIIlllIlIIlllIIllIlIlIIIlIIllIlllIllIlIllIIllIlIllIIIlllIlIllllIIIIIlIIlllIlIIlIlIII var3,
      String var4
   ) {
      label17: {
         label16: {
            lllIlIIllIlIIIIIllllIllIlllllIlIIIIIIlIlIllIIlIIlllIllIlllllIIIIIIlIIIIIlIllllIlllIll[] var5 = IIIlIIIIlIlllIlIlIllIlIlIlIIIIIlIlIIlIIlllllIlIllIlIIllIIllIIIIllIIlIIIIllIlIIIIlIIll.i();
            if (var5 != null) {
               if (var0 != null) {
                  break label16;
               }

               short var10001 = 32482;
               short var10002 = 32742;
               var10002 = 32448;
               short var10003 = 956;
               lllIlIIIIllIIIlIllIllIlIIlIllIIlIlllIIlllIlIllIllIllIIIlllIIlIIIlIIIlIllIlllIIllIIIlI.c("[Routes/Editor] upload '" + var1 + "' — null response");
            }

            if (var5 != null) {
               break label17;
            }
         }

         short var11 = ((short)((var0.a()) ? 1 : 0));
         short var14 = ((short)((var0.b()) ? 1 : 0));
         String var7 = var0.d();
         String var6 = var0.c();
         boolean var8 = (var14 != 0);
         boolean var9 = (var11 != 0);
         short var10000 = 32476;
         var11 = 12030;
         var14 = 32478;
         short var16 = -26195;
         short var10004 = 32493;
         short var10005 = 17850;
         short var10006 = 32470;
         short var10007 = 16520;
         short var10008 = 32456;
         short var10009 = 28475;
         lllIlIIIIllIIIlIllIllIlIIlIllIIlIlllIIlllIlIllIllIllIIIlllIIlIIIlIIIlIllIlllIIllIIIlI.e(
            "[Routes/Editor] upload '" + var1 + "' — success=" + var9 + " duplicate=" + var8 + " id=" + var7 + " msg=" + var6
         );
      }

      var2.a(var0, var3, var1, var4);
   }

   private static final void a(
      String var0,
      llIIlllIlIIlllIIllIlIlIIIlIIllIlllIllIlIllIIllIlIllIIIlllIlIllllIIIIIlIIlllIlIIlIlIII var1,
      String var2,
      llIlIIIllIllIlIlIIlllIIIlIlllIlIIIIlllIIIlIllIlIlIllIIlllllllIIlllIIIIIIIIIIllIIIIIll var3
   ) {
      lIIllIIIIlIIlIIllIIlIllIIllIllIlIIlllIllIIIlIIllIlIIllIIlIIIlllIllIlIlIllIIlllIlIlllI var4 = IIllIIIllllllIIllIIIlIllIllIIlIIlIlllIlllIIIIllIIlIIIIllIlIllIIlllIllllIllIIlllIlIlII.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl
         .a(var0, var1.d(), var2);
      Minecraft.getInstance().execute(() -> a(var4, var0, var3, var1, var2));
   }

   private static final void a(
      llIlIIIllIllIlIlIIlllIIIlIlllIlIIIIlllIIIlIllIlIlIllIIlllllllIIlllIIIIIIIIIIllIIIIIll var0,
      lIIllIIIIlIIlIIllIIlIllIIllIllIlIIlllIllIIIlIIllIlIIllIIlIIIlllIllIlIlIllIIlllIlIlllI var1,
      llIIlllIlIIlllIIllIlIlIIIlIIllIlllIllIlIllIIllIlIllIIIlllIlIllllIIIIIlIIlllIlIIlIlIII var2,
      String var3,
      String var4
   ) {
      var0.a(var1, var2, var3, var4);
   }

   private static final void b(
      String var0,
      llIIlllIlIIlllIIllIlIlIIIlIIllIlllIllIlIllIIllIlIllIIIlllIlIllllIIIIIlIIlllIlIIlIlIII var1,
      String var2,
      llIlIIIllIllIlIlIIlllIIIlIlllIlIIIIlllIIIlIllIlIlIllIIlllllllIIlllIIIIIIIIIIllIIIIIll var3
   ) {
      lIIllIIIIlIIlIIllIIlIllIIllIllIlIIlllIllIIIlIIllIlIIllIIlIIIlllIllIlIlIllIIlllIlIlllI var4 = IIllIIIllllllIIllIIIlIllIllIIlIIlIlllIlllIIIIllIIlIIIIllIlIllIIlllIllllIllIIlllIlIlII.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl
         .a(var0, var1.d(), var2);
      Minecraft.getInstance().execute(() -> a(var3, var4, var1, var0, var2));
   }

   private static final void b(
      llIlIIIllIllIlIlIIlllIIIlIlllIlIIIIlllIIIlIllIlIlIllIIlllllllIIlllIIIIIIIIIIllIIIIIll var0,
      lIIllIIIIlIIlIIllIIlIllIIllIllIlIIlllIllIIIlIIllIlIIllIIlIIIlllIllIlIlIllIIlllIlIlllI var1,
      llIIlllIlIIlllIIllIlIlIIIlIIllIlllIllIlIllIIllIlIllIIIlllIlIllllIIIIIlIIlllIlIIlIlIII var2,
      String var3,
      String var4
   ) {
      var0.a(var1, var2, var3, var4);
   }

   private static final void a(
      String var0,
      String var1,
      llIlIIIllIllIlIlIIlllIIIlIlllIlIIIIlllIIIlIllIlIlIllIIlllllllIIlllIIIIIIIIIIllIIIIIll var2,
      llIIlllIlIIlllIIllIlIlIIIlIIllIlllIllIlIllIIllIlIllIIIlllIlIllllIIIIIlIIlllIlIIlIlIII var3,
      String var4
   ) {
      IIllIIIllllllIIllIIIlIllIllIIlIIlIlllIlllIIIIllIIlIIIIllIlIllIIlllIllllIllIIlllIlIlII var10000 = IIllIIIllllllIIllIIIlIllIllIIlIIlIlllIlllIIIIllIIlIIIIllIlIllIIlllIllllIllIIlllIlIlII.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl;
      Intrinsics.checkNotNull(var0);
      lIIllIIIIlIIlIIllIIlIllIIllIllIlIIlllIllIIIlIIllIlIIllIIlIIIlllIllIlIlIllIIlllIlIlllI var5 = var10000.a(var0, var1);
      Minecraft.getInstance().execute(() -> b(var2, var5, var3, var4, var1));
   }

   private static final Unit a(
      llIlIIIllIllIlIlIIlllIIIlIlllIlIIIIlllIIIlIllIlIlIllIIlllllllIIlllIIIIIIIIIIllIIIIIll var0,
      llIIlllIlIIlllIIllIlIlIIIlIIllIlllIllIlIllIIllIlIllIIIlllIlIllllIIIIIlIIlllIlIIlIlIII var1,
      String var2,
      String var3
   ) {
      short var10001 = 32477;
      short var10002 = 2291;
      Intrinsics.checkNotNullParameter(var3, "newName");
      String var4 = var0.a(var3);
      new Thread(() -> b(var4, var1, var2, var0)).start();
      return Unit.INSTANCE;
   }

   private static final Unit b(
      lIIllIIIIlIIlIIllIIlIllIIllIllIlIIlllIllIIIlIIllIlIIllIIlIIIlllIllIlIlIllIIlllIlIlllI var0,
      String var1,
      llIlIIIllIllIlIlIIlllIIIlIlllIlIIIIlllIIIlIllIlIlIllIIlllllllIIlllIIIIIIIIIIllIIIIIll var2,
      llIIlllIlIIlllIIllIlIlIIIlIIllIlllIllIlIllIIllIlIllIIIlllIlIllllIIIIIlIIlllIlIIlIlIII var3,
      String var4
   ) {
      String var5 = var0.d();
      new Thread(() -> a(var5, var1, var2, var3, var4)).start();
      return Unit.INSTANCE;
   }

   private static Exception a(Exception var0) {
      return var0;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static {
      char[] var20 = null; // PX-FIX
   pxClinit: {
      String[] var5 = new String[61];
      int var3 = 0;
      String var2 = "\u001ae5É\u0006¿Ì<;¬\u0089\u0017-±\u0089y\u001dÿ\u0010n«ã\u008fµ{ågÅXö\u00947R¿Ì\u0006ù÷\u0011\u0004ë\n\fjð;{Çéôö ûm#\u0015¼!ç,\u0084Ñ\u0005\tÎ\u0084/Fä\tU\u0088ì§¦¦t\u0006JUgP%\u0080\f¾\u0015,,\u0085\u0094\u000ep\u008bD!ò\u0014?}êþ\u0097§Ó\u0013}\u0086U\t<`\u001bh£®0\u0019\u0007 PÓð\u0084\u008fZ»\f\u00ad\u008a\u0016!xúm\u001dUù\u0093@È,×\u0097âÓTµ#\u008a\u0000æ þ\u009d&\u0019¤É&³\u0091\u001aþ*µÖ\u0095º\b?\u000eÕâÿî»\u001c\u0004Y]Ðp\bÖô:\u0007vÉ}\u0014\u009fJ\u0012¼,\u0013\u0003ã:8eID¹¬Ú\u008d S¯V\u0091iB\u008bÙ\u0096Ñ=¼P\u0084\u0096uße\bí÷+D6ÝÎ\u008bÈæ ®\"Ùd¬Q%\u0004¯q*Óùä_<\u0095\u0098\u0014\u009e)ïA^D!Ó\u0004ccz\r§\u001dôßMCÈ¡¥0ØSè\u0000©ÃÌë¦ï\u009e@LÌçR\u000f\u000b\u0018°l÷\u0086] \u0011\u0096EV²ë£\u000eàï\râæ\u0017iz\u00ad7\u001dE2Èúé\u008463¶À[³W\u000e\u001ax\u009b\u001e!¶\u0099BÌ\u001cb\u0093!¸Åe\u001e!|Ho¾Ïçp\u001eð\u008beÆúX=ÔFÔ©hÓ7\u0015a>³\u009cìA\f\u0011tëÌaqùÝ8Ó°£ÖÙí{âs4<\u008eg±ß<6b\u0092õ\u009eÎuT\u0005¶Äuè\b\u0090¶~lbÜ4\u00130\u0090±â\u0097ÉXúµ\u001f\u0091úÖÒ1f@ozFÂÏ&Ë&\u0081\u00109ÀY|Èÿ½r\u001er§íÆS\u0014\u0094ÌrS|ÌB2v\"o4K\u0006\u0080\u0006)èûA®G4ã%\f\u0002\fë½\u0019\u0014S$û\u007f\u009d\u00851\u001e\u0085SÕ¥\u008dëüÕÝ´\u0089·]\"\r«f)[µZ\u0005¹±Úþ\u007f¯kuá>×j¥)\u0097,át*à¿U\u0081ùT\u009cú5Ò\rzÊ \u0091Ü=µF½kÇ\u0007\u008d%\u009a\u0000ßHZ\u0013ÒÇd±G\u001b®\u001b\u000e\u008b'XëïH\u008e \u0080Î\u0016º\u001a\u0097x\u00ad%ÊVùÝÆÀmÀ'\u0092° W\u009d\u0002¤\tf<\u0098\u008fk¥½\u0085\u0019\r2ªµãB8¬&èg\u009b¹T\u001b!<\u001bMáµ<ÿç1ßÎrØ>?$\u0014G1áo \u000b\u0080\u0096\u001e\u000bÕ[ÞÃî*½\u0015Â\u0004ÞÍâ W·\u009aPÞ¡çL\f0Y\u0017y\u0097\u0092f\u00ad\u0098N\u0003¤ªu'\bi¾A7\u009fÄÃ\u0011\u009aÜ\u001bàÔJ\u001a+\u009c\u0084ÝñIØ\u0013tå\u0012#\u0019þñN\u0007<)Å9PòùYW\u009c3SË]9ô;ö5ÖFºû]²N\u0002p\u008c~7BMtÍ-É\u0003´×æHô\\¿³M\u0004ü\u008cµ\u0006 p)\u0005·x\u0010V³ä\\mSK3ÙH0øÙã\u0087Ã\u0090Øl\u0004+\rÎ\u009d½\u0010Ç¤u?\u008eÏ¤\u0002\u0017Jüdµ\u001en%\u0094\u0014¿\u0089eéJdø¢5¥yH\u0093¹UAf\nÅ\u0096\"ú|8\"ÎÉr\u0005*\u00035Ú$<\u0000\u009d!F_*@y\u000f&\u001eê9\u0094\u00ad\u0085ó\u0006U¡8\u0012\u0014\u0004\u0006ß\u0013\u008bj\t\u0019\u0018\u001a\u00ad|\u007f\ró¡7T(©í¼¼ç³\u001f\u0085 \u0003\r)ô\u008a\u0004|Â!×\b\u0088ÒÑQÛ$lÂ\u000b\u0080N!öçk÷ç½´×\u0013r\u0016k\u0085$+\u001a&Kt\u0014P$²}u\u0080¥\r\b \u008e*+\u008cï\u0086»6Ù\u0099ýÈk¿Ô6xÔâL)L\u0015ôio\u0018\u0004{Ó8ý¼ua¼\u009c3Û\u001b¯\u0091\u0014GaÉÙåW\u001d©r\u0093¿¤\nX\u008f\u001dWgy\u0014\u0017!\"\u001f\u001bÉ\u001cË#n\u009f«\u0018\n\u0012à\u008aÆ\f|\n\u009eþ iði³\u0004m\u2065\töç®ô\u00adÊeh}»\u0003GkK\u001dÓ}\u0018íûçF\u0083rT\u0080\u0098\b2\t\u0089\u0088\ru\u0016\u008eàHå£Ü\u009e)YpGÂ\u00812£e\u0014\u0016êÍo\u009a¨áQýYeöW\u0005øxêïÄÌ±*\u001bu«O\u0080\u0087\u0094v\u0013\u0094&°\u008aþÁûÕgÁ\u000e\u0093ý\u0016\u001c²%ÇC\u0012\u0087Ä\u0007\u008b|\u0094\u0082Y£j\u0082Ûê(\b\r1°±¯DÃ\u0084X\u0007ÖPô\u0001oÿ\u0010C\u009c\b3\u007fyI¢\u0082h4®ê?\u0006ÇÙ\u001b-\u0002Mü©ãæÄ½Q\u000b.\r\u0090RxþÌ&\nûÓ5Ç9<ILÚÈ¢È;øl¼ý-=Â#BE½\tÐÀ\u008aVÎ#\u0019=¥\u0004\u000f)Áû\tUÆ:\u0096Ø;Û>ý\u0012^\u0019é\u0015o\u0011+}tÓ¨YÓÚ\u009cÚGûč>¡Ì\u0097éT°!*\\µ2nW\u009f\u009fNg6¸=\u0007Ê*¸7±k\u0089\u0001Ñ\u0097\u0018Â\u008aº¯\u001f\u008eT\u0087\n\u0092\u009e³\u009d\u0017A\u0004\u0012ïÅa'w~<^¾>\u001e\u0085ßX.øÂwï7=K\u0090)M9Áu0NfúÆ\u0092=\u0006\u001e\f³'ûOC\u008dËÁßµLÚ3ö7¦nb?û\u0014Þtt0×Á\u0084Ì_V@¶lwýK?ãwZ%~&ç\u0006\u0082¤³äÒ\u0011ò\u0013\u001b`QPú)ÍØF¯³\u0017ÝÞßx\u008b©ü\u009e£·ËÖ\u000fAµ\u009dé\u009bhR=®\u0088Y\u0086\u008fµG²\u0081\r~\\c\u0014øýöz¢\u0004V?ªG+÷ÃsÓR\u001eé³\u009bûØ_3\u009e\u009dP¹\u0014\u001a¨ÑÊÌåb\u009b9¿fü\u0001E\u0006Þ-ù¬â\u000f0\u009e·Ì\u0002»¼zK°ÝmY\u0006\u0017¤Aä\u008e\ruQr÷¼ÝÇ\u007fÄ\u008b\tÀ\u0087ëF\u0089\u008c\u0090²Ã\u000e\u0097\u00162ù\u0019\u0015\\P+\u001d\u008eÞ3\u0092\u0018Ã\rGkjqMgÉ\"\u001a¬Ê\u0094)¶Æ%\u001b\u0017j«\u0018Ú\u0007<\u00173Âê\u0010ü\fEi‟\u008er\"¹Sev±\u009a\r\"E\u0084£qz}OÒJÜ\u001c¼\b\u009fùÝÅr2Y\u0000\u0018\r¢f\u0014ø\u0080\n\u009aá\u0012Ð÷\u001c2\u008fAñÀèÁßH/Ö\u0016üù\u0092n\u0098µ2QAÎÒ\u0000ÌA\u0015Du>Z\u0083êS\u0014\u0000«ÀNGã\u0097\u008eRÆ £Ü \u0089\u0004È\u008f\u0010z(k\\\u009e='ã\u0000]}\b)T\u0002ê°aTÀ\u0081Q¢¥\u0085v`öÙÑgIVoö)Æ¬ñºi\n\fÔO·ò¸T#hÉGi\u0092\u000fökÈb£Æ\u001d\u0098\u009fä\u0000_³â?\u000e¯óêqsãt\u0081\u0095Û°\fqÊ\u0011\u001eÅ⁴\u001b\u0002\u0090\u0006\n9²Ám#VÛ\u0003Ý\f\u0095[¿:=?\u0082\bÈý\u0095C\nLâ¬\u001bÜø\u0005\\¨;\f®eØýÑÇ\u001f\u0017{\u001eã?\u000fã¸\u0087¯\u0018\u007fPìn]nï\u001bàïĐÕv±mF\u000bEÊ\u0094!b\u009d\u0094¢À!¥°KB\u0092X?Á\u0006JfÄsô\u008e)ó\u0015÷@\u0000@{¿9wE1IhHÿïÅ\u0092?Îx\u0082\u0095\u0082#i\u0091äp\u0080æÅ/¿\u008d@hÈ .T\u009a\u0096;\u0080oð\u008d-»h\u0092Yëç\rZ,à¹x\u0094\u007f4b1 \u009c©ÂMÐ\u001fèTî++ÊÛ\u0000¼~c\u0000£«\b\u0011 R±Ê¼É±ò\u0003ÜHYwO\r\u0099\u0005¾\bæDÞº\u0087\u0087Ób\u0087³D\rj\nq%\u008dÔ\u0017\u0017IÞMd\u0089úª\u000bà>4\u0092§b\u0010c\u008eûu\u001a\u0018Aq¨\u0010V§U`×ðjÈü«ÐÔO$Åæè\u0018!g\u0087\u009cV\u001eaÿH\\ea÷\fçbê-µ\u0019²O\u0003\u001a\u000bô\u0083\u0004ã³î±a©É[ò\u0098\u001fåu\u0005ý\u0096±âî\u008d²P]©Û\u0093öÙâCðÔ\u0000i)\u0094\u009c^ãm\u001eG&?u÷t7\u0081B{g¹\u001aûú*L©~f\u0003\bpù\u0014\u000e¨bã\u008b";
      int var4 = "\u001ae5É\u0006¿Ì<;¬\u0089\u0017-±\u0089y\u001dÿ\u0010n«ã\u008fµ{ågÅXö\u00947R¿Ì\u0006ù÷\u0011\u0004ë\n\fjð;{Çéôö ûm#\u0015¼!ç,\u0084Ñ\u0005\tÎ\u0084/Fä\tU\u0088ì§¦¦t\u0006JUgP%\u0080\f¾\u0015,,\u0085\u0094\u000ep\u008bD!ò\u0014?}êþ\u0097§Ó\u0013}\u0086U\t<`\u001bh£®0\u0019\u0007 PÓð\u0084\u008fZ»\f\u00ad\u008a\u0016!xúm\u001dUù\u0093@È,×\u0097âÓTµ#\u008a\u0000æ þ\u009d&\u0019¤É&³\u0091\u001aþ*µÖ\u0095º\b?\u000eÕâÿî»\u001c\u0004Y]Ðp\bÖô:\u0007vÉ}\u0014\u009fJ\u0012¼,\u0013\u0003ã:8eID¹¬Ú\u008d S¯V\u0091iB\u008bÙ\u0096Ñ=¼P\u0084\u0096uße\bí÷+D6ÝÎ\u008bÈæ ®\"Ùd¬Q%\u0004¯q*Óùä_<\u0095\u0098\u0014\u009e)ïA^D!Ó\u0004ccz\r§\u001dôßMCÈ¡¥0ØSè\u0000©ÃÌë¦ï\u009e@LÌçR\u000f\u000b\u0018°l÷\u0086] \u0011\u0096EV²ë£\u000eàï\râæ\u0017iz\u00ad7\u001dE2Èúé\u008463¶À[³W\u000e\u001ax\u009b\u001e!¶\u0099BÌ\u001cb\u0093!¸Åe\u001e!|Ho¾Ïçp\u001eð\u008beÆúX=ÔFÔ©hÓ7\u0015a>³\u009cìA\f\u0011tëÌaqùÝ8Ó°£ÖÙí{âs4<\u008eg±ß<6b\u0092õ\u009eÎuT\u0005¶Äuè\b\u0090¶~lbÜ4\u00130\u0090±â\u0097ÉXúµ\u001f\u0091úÖÒ1f@ozFÂÏ&Ë&\u0081\u00109ÀY|Èÿ½r\u001er§íÆS\u0014\u0094ÌrS|ÌB2v\"o4K\u0006\u0080\u0006)èûA®G4ã%\f\u0002\fë½\u0019\u0014S$û\u007f\u009d\u00851\u001e\u0085SÕ¥\u008dëüÕÝ´\u0089·]\"\r«f)[µZ\u0005¹±Úþ\u007f¯kuá>×j¥)\u0097,át*à¿U\u0081ùT\u009cú5Ò\rzÊ \u0091Ü=µF½kÇ\u0007\u008d%\u009a\u0000ßHZ\u0013ÒÇd±G\u001b®\u001b\u000e\u008b'XëïH\u008e \u0080Î\u0016º\u001a\u0097x\u00ad%ÊVùÝÆÀmÀ'\u0092° W\u009d\u0002¤\tf<\u0098\u008fk¥½\u0085\u0019\r2ªµãB8¬&èg\u009b¹T\u001b!<\u001bMáµ<ÿç1ßÎrØ>?$\u0014G1áo \u000b\u0080\u0096\u001e\u000bÕ[ÞÃî*½\u0015Â\u0004ÞÍâ W·\u009aPÞ¡çL\f0Y\u0017y\u0097\u0092f\u00ad\u0098N\u0003¤ªu'\bi¾A7\u009fÄÃ\u0011\u009aÜ\u001bàÔJ\u001a+\u009c\u0084ÝñIØ\u0013tå\u0012#\u0019þñN\u0007<)Å9PòùYW\u009c3SË]9ô;ö5ÖFºû]²N\u0002p\u008c~7BMtÍ-É\u0003´×æHô\\¿³M\u0004ü\u008cµ\u0006 p)\u0005·x\u0010V³ä\\mSK3ÙH0øÙã\u0087Ã\u0090Øl\u0004+\rÎ\u009d½\u0010Ç¤u?\u008eÏ¤\u0002\u0017Jüdµ\u001en%\u0094\u0014¿\u0089eéJdø¢5¥yH\u0093¹UAf\nÅ\u0096\"ú|8\"ÎÉr\u0005*\u00035Ú$<\u0000\u009d!F_*@y\u000f&\u001eê9\u0094\u00ad\u0085ó\u0006U¡8\u0012\u0014\u0004\u0006ß\u0013\u008bj\t\u0019\u0018\u001a\u00ad|\u007f\ró¡7T(©í¼¼ç³\u001f\u0085 \u0003\r)ô\u008a\u0004|Â!×\b\u0088ÒÑQÛ$lÂ\u000b\u0080N!öçk÷ç½´×\u0013r\u0016k\u0085$+\u001a&Kt\u0014P$²}u\u0080¥\r\b \u008e*+\u008cï\u0086»6Ù\u0099ýÈk¿Ô6xÔâL)L\u0015ôio\u0018\u0004{Ó8ý¼ua¼\u009c3Û\u001b¯\u0091\u0014GaÉÙåW\u001d©r\u0093¿¤\nX\u008f\u001dWgy\u0014\u0017!\"\u001f\u001bÉ\u001cË#n\u009f«\u0018\n\u0012à\u008aÆ\f|\n\u009eþ iði³\u0004m\u2065\töç®ô\u00adÊeh}»\u0003GkK\u001dÓ}\u0018íûçF\u0083rT\u0080\u0098\b2\t\u0089\u0088\ru\u0016\u008eàHå£Ü\u009e)YpGÂ\u00812£e\u0014\u0016êÍo\u009a¨áQýYeöW\u0005øxêïÄÌ±*\u001bu«O\u0080\u0087\u0094v\u0013\u0094&°\u008aþÁûÕgÁ\u000e\u0093ý\u0016\u001c²%ÇC\u0012\u0087Ä\u0007\u008b|\u0094\u0082Y£j\u0082Ûê(\b\r1°±¯DÃ\u0084X\u0007ÖPô\u0001oÿ\u0010C\u009c\b3\u007fyI¢\u0082h4®ê?\u0006ÇÙ\u001b-\u0002Mü©ãæÄ½Q\u000b.\r\u0090RxþÌ&\nûÓ5Ç9<ILÚÈ¢È;øl¼ý-=Â#BE½\tÐÀ\u008aVÎ#\u0019=¥\u0004\u000f)Áû\tUÆ:\u0096Ø;Û>ý\u0012^\u0019é\u0015o\u0011+}tÓ¨YÓÚ\u009cÚGûč>¡Ì\u0097éT°!*\\µ2nW\u009f\u009fNg6¸=\u0007Ê*¸7±k\u0089\u0001Ñ\u0097\u0018Â\u008aº¯\u001f\u008eT\u0087\n\u0092\u009e³\u009d\u0017A\u0004\u0012ïÅa'w~<^¾>\u001e\u0085ßX.øÂwï7=K\u0090)M9Áu0NfúÆ\u0092=\u0006\u001e\f³'ûOC\u008dËÁßµLÚ3ö7¦nb?û\u0014Þtt0×Á\u0084Ì_V@¶lwýK?ãwZ%~&ç\u0006\u0082¤³äÒ\u0011ò\u0013\u001b`QPú)ÍØF¯³\u0017ÝÞßx\u008b©ü\u009e£·ËÖ\u000fAµ\u009dé\u009bhR=®\u0088Y\u0086\u008fµG²\u0081\r~\\c\u0014øýöz¢\u0004V?ªG+÷ÃsÓR\u001eé³\u009bûØ_3\u009e\u009dP¹\u0014\u001a¨ÑÊÌåb\u009b9¿fü\u0001E\u0006Þ-ù¬â\u000f0\u009e·Ì\u0002»¼zK°ÝmY\u0006\u0017¤Aä\u008e\ruQr÷¼ÝÇ\u007fÄ\u008b\tÀ\u0087ëF\u0089\u008c\u0090²Ã\u000e\u0097\u00162ù\u0019\u0015\\P+\u001d\u008eÞ3\u0092\u0018Ã\rGkjqMgÉ\"\u001a¬Ê\u0094)¶Æ%\u001b\u0017j«\u0018Ú\u0007<\u00173Âê\u0010ü\fEi‟\u008er\"¹Sev±\u009a\r\"E\u0084£qz}OÒJÜ\u001c¼\b\u009fùÝÅr2Y\u0000\u0018\r¢f\u0014ø\u0080\n\u009aá\u0012Ð÷\u001c2\u008fAñÀèÁßH/Ö\u0016üù\u0092n\u0098µ2QAÎÒ\u0000ÌA\u0015Du>Z\u0083êS\u0014\u0000«ÀNGã\u0097\u008eRÆ £Ü \u0089\u0004È\u008f\u0010z(k\\\u009e='ã\u0000]}\b)T\u0002ê°aTÀ\u0081Q¢¥\u0085v`öÙÑgIVoö)Æ¬ñºi\n\fÔO·ò¸T#hÉGi\u0092\u000fökÈb£Æ\u001d\u0098\u009fä\u0000_³â?\u000e¯óêqsãt\u0081\u0095Û°\fqÊ\u0011\u001eÅ⁴\u001b\u0002\u0090\u0006\n9²Ám#VÛ\u0003Ý\f\u0095[¿:=?\u0082\bÈý\u0095C\nLâ¬\u001bÜø\u0005\\¨;\f®eØýÑÇ\u001f\u0017{\u001eã?\u000fã¸\u0087¯\u0018\u007fPìn]nï\u001bàïĐÕv±mF\u000bEÊ\u0094!b\u009d\u0094¢À!¥°KB\u0092X?Á\u0006JfÄsô\u008e)ó\u0015÷@\u0000@{¿9wE1IhHÿïÅ\u0092?Îx\u0082\u0095\u0082#i\u0091äp\u0080æÅ/¿\u008d@hÈ .T\u009a\u0096;\u0080oð\u008d-»h\u0092Yëç\rZ,à¹x\u0094\u007f4b1 \u009c©ÂMÐ\u001fèTî++ÊÛ\u0000¼~c\u0000£«\b\u0011 R±Ê¼É±ò\u0003ÜHYwO\r\u0099\u0005¾\bæDÞº\u0087\u0087Ób\u0087³D\rj\nq%\u008dÔ\u0017\u0017IÞMd\u0089úª\u000bà>4\u0092§b\u0010c\u008eûu\u001a\u0018Aq¨\u0010V§U`×ðjÈü«ÐÔO$Åæè\u0018!g\u0087\u009cV\u001eaÿH\\ea÷\fçbê-µ\u0019²O\u0003\u001a\u000bô\u0083\u0004ã³î±a©É[ò\u0098\u001fåu\u0005ý\u0096±âî\u008d²P]©Û\u0093öÙâCðÔ\u0000i)\u0094\u009c^ãm\u001eG&?u÷t7\u0081B{g¹\u001aûú*L©~f\u0003\bpù\u0014\u000e¨bã\u008b"
         .length();
      char var1 = 18;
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
                     case 0 -> 115;
                     case 1 -> 100;
                     case 2 -> 49;
                     case 3 -> 20;
                     case 4 -> 109;
                     case 5 -> 31;
                     default -> 27;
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
                     b = new String[61];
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

                  var2 = "S÷L4ú¨¼\u0018PmpÞNY\u0010þ,Ìêç\u007f\u008bÞ\u001aÈË\u0005m\u000bØ#\r";
                  var4 = "S÷L4ú¨¼\u0018PmpÞNY\u0010þ,Ìêç\u007f\u008bÞ\u001aÈË\u0005m\u000bØ#\r".length();
                  var1 = 26;
                  var8 = -1;
            }

            var10000 = 58;
            var10001 = var2.substring(++var8, var8 + var1);
            var10002 = 0;
         }
      }
   }
}

   private static String a(int var0, int var1) {
      int var2 = (var0 ^ 32500) & 65535;
      if (b[var2] == null) {
         char[] var3 = a[var2].toCharArray();

         short var4 = switch (var3[0] & 0xFF) {
            case 0 -> 183;
            case 1 -> 25;
            case 2 -> 145;
            case 3 -> 28;
            case 4 -> 46;
            case 5 -> 217;
            case 6 -> 5;
            case 7 -> 237;
            case 8 -> 215;
            case 9 -> 233;
            case 10 -> 71;
            case 11 -> 180;
            case 12 -> 164;
            case 13 -> 138;
            case 14 -> 132;
            case 15 -> 154;
            case 16 -> 98;
            case 17 -> 68;
            case 18 -> 62;
            case 19 -> 224;
            case 20 -> 75;
            case 21 -> 21;
            case 22 -> 156;
            case 23 -> 205;
            case 24 -> 66;
            case 25 -> 88;
            case 26 -> 128;
            case 27 -> 255;
            case 28 -> 121;
            case 29 -> 9;
            case 30 -> 69;
            case 31 -> 245;
            case 32 -> 228;
            case 33 -> 38;
            case 34 -> 96;
            case 35 -> 32;
            case 36 -> 55;
            case 37 -> 251;
            case 38 -> 140;
            case 39 -> 223;
            case 40 -> 17;
            case 41 -> 204;
            case 42 -> 123;
            case 43 -> 158;
            case 44 -> 253;
            case 45 -> 232;
            case 46 -> 91;
            case 47 -> 31;
            case 48 -> 77;
            case 49 -> 137;
            case 50 -> 175;
            case 51 -> 112;
            case 52 -> 143;
            case 53 -> 115;
            case 54 -> 78;
            case 55 -> 129;
            case 56 -> 65;
            case 57 -> 252;
            case 58 -> 52;
            case 59 -> 240;
            case 60 -> 250;
            case 61 -> 92;
            case 62 -> 63;
            case 63 -> 119;
            case 64 -> 50;
            case 65 -> 130;
            case 66 -> 103;
            case 67 -> 179;
            case 68 -> 36;
            case 69 -> 114;
            case 70 -> 236;
            case 71 -> 222;
            case 72 -> 167;
            case 73 -> 26;
            case 74 -> 82;
            case 75 -> 41;
            case 76 -> 85;
            case 77 -> 136;
            case 78 -> 225;
            case 79 -> 76;
            case 80 -> 131;
            case 81 -> 220;
            case 82 -> 161;
            case 83 -> 124;
            case 84 -> 12;
            case 85 -> 74;
            case 86 -> 148;
            case 87 -> 182;
            case 88 -> 239;
            case 89 -> 16;
            case 90 -> 107;
            case 91 -> 152;
            case 92 -> 81;
            case 93 -> 195;
            case 94 -> 149;
            case 95 -> 187;
            case 96 -> 108;
            case 97 -> 174;
            case 98 -> 93;
            case 99 -> 40;
            case 100 -> 8;
            case 101 -> 54;
            case 102 -> 194;
            case 103 -> 97;
            case 104 -> 118;
            case 105 -> 64;
            case 106 -> 226;
            case 107 -> 20;
            case 108 -> 184;
            case 109 -> 86;
            case 110 -> 146;
            case 111 -> 221;
            case 112 -> 210;
            case 113 -> 99;
            case 114 -> 127;
            case 115 -> 83;
            case 116 -> 101;
            case 117 -> 106;
            case 118 -> 208;
            case 119 -> 218;
            case 120 -> 70;
            case 121 -> 67;
            case 122 -> 4;
            case 123 -> 242;
            case 124 -> 58;
            case 125 -> 33;
            case 126 -> 27;
            case 127 -> 234;
            case 128 -> 59;
            case 129 -> 47;
            case 130 -> 229;
            case 131 -> 192;
            case 132 -> 151;
            case 133 -> 249;
            case 134 -> 3;
            case 135 -> 185;
            case 136 -> 43;
            case 137 -> 51;
            case 138 -> 39;
            case 139 -> 176;
            case 140 -> 89;
            case 141 -> 166;
            case 142 -> 159;
            case 143 -> 61;
            case 144 -> 170;
            case 145 -> 214;
            case 146 -> 162;
            case 147 -> 116;
            case 148 -> 53;
            case 149 -> 2;
            case 150 -> 23;
            case 151 -> 6;
            case 152 -> 186;
            case 153 -> 120;
            case 154 -> 201;
            case 155 -> 254;
            case 156 -> 0;
            case 157 -> 80;
            case 158 -> 73;
            case 159 -> 231;
            case 160 -> 133;
            case 161 -> 216;
            case 162 -> 248;
            case 163 -> 122;
            case 164 -> 135;
            case 165 -> 7;
            case 166 -> 163;
            case 167 -> 34;
            case 168 -> 117;
            case 169 -> 29;
            case 170 -> 202;
            case 171 -> 172;
            case 172 -> 126;
            case 173 -> 141;
            case 174 -> 42;
            case 175 -> 244;
            case 176 -> 19;
            case 177 -> 243;
            case 178 -> 193;
            case 179 -> 24;
            case 180 -> 238;
            case 181 -> 199;
            case 182 -> 144;
            case 183 -> 188;
            case 184 -> 219;
            case 185 -> 235;
            case 186 -> 147;
            case 187 -> 104;
            case 188 -> 109;
            case 189 -> 206;
            case 190 -> 197;
            case 191 -> 213;
            case 192 -> 125;
            case 193 -> 113;
            case 194 -> 56;
            case 195 -> 72;
            case 196 -> 60;
            case 197 -> 94;
            case 198 -> 171;
            case 199 -> 153;
            case 200 -> 200;
            case 201 -> 105;
            case 202 -> 95;
            case 203 -> 207;
            case 204 -> 35;
            case 205 -> 45;
            case 206 -> 191;
            case 207 -> 84;
            case 208 -> 173;
            case 209 -> 57;
            case 210 -> 247;
            case 211 -> 150;
            case 212 -> 168;
            case 213 -> 79;
            case 214 -> 22;
            case 215 -> 48;
            case 216 -> 198;
            case 217 -> 227;
            case 218 -> 155;
            case 219 -> 196;
            case 220 -> 203;
            case 221 -> 37;
            case 222 -> 189;
            case 223 -> 49;
            case 224 -> 165;
            case 225 -> 209;
            case 226 -> 178;
            case 227 -> 139;
            case 228 -> 111;
            case 229 -> 15;
            case 230 -> 190;
            case 231 -> 157;
            case 232 -> 230;
            case 233 -> 11;
            case 234 -> 30;
            case 235 -> 181;
            case 236 -> 102;
            case 237 -> 44;
            case 238 -> 10;
            case 239 -> 241;
            case 240 -> 90;
            case 241 -> 142;
            case 242 -> 13;
            case 243 -> 177;
            case 244 -> 18;
            case 245 -> 211;
            case 246 -> 212;
            case 247 -> 134;
            case 248 -> 14;
            case 249 -> 160;
            case 250 -> 1;
            case 251 -> 100;
            case 252 -> 169;
            case 253 -> 246;
            case 254 -> 110;
            default -> 87;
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

   private static final class llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll {
      // PX-FIX RC4-207: Kotlin default-args bridge restored from jar bytecode (descriptor (Lme/octo/client/llIlIIIllIllIlIlIIlllIIIlIlllIlIIIIlllIIIlIllIlIlIllIIlllllllIIlllIIIIIIIIIIllIIIIIll$llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll;Lme/octo/client/IllIllIlIIIlIllIllIllllllIlIllllllllIllIIlllIIIIIIIlllIIIllIlIllIIIlllIIllIIIlIIlIIlI;Lme/octo/client/llIIlllIlIIlllIIllIlIlIIIlIIllIlllIllIlIllIIllIlIllIIIlllIlIllllIIIIIlIIlllIlIIlIlIII;ILjava/lang/Object;)Lme/octo/client/llIlIIIllIllIlIlIIlllIIIlIlllIlIIIIlllIIIlIllIlIlIllIIlllllllIIlllIIIIIIIIIIllIIIIIll$llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll;)
      public static llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll a(llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll self, me.octo.client.IllIllIlIIIlIllIllIllllllIlIllllllllIllIIlllIIIIIIIlllIIIllIlIllIIIlllIIllIIIlIIlIIlI p1, me.octo.client.llIIlllIlIIlllIIllIlIlIIIlIIllIlllIllIlIllIIllIlIllIIIlllIlIllllIIIIIlIIlllIlIIlIlIII p2, int mask, java.lang.Object marker) {
      if ((mask & 1) != 0) { p1 = self.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl; }
      if ((mask & 2) != 0) { p2 = self.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII; }
      return self.a(p1, p2);
      }
      @NotNull
      private final IllIllIlIIIlIllIllIllllllIlIllllllllIllIIlllIIIIIIIlllIIIllIlIllIIIlllIIllIIIlIIlIIlI IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl;
      @NotNull
      private final llIIlllIlIIlllIIllIlIlIIIlIIllIlllIllIlIllIIllIlIllIIIlllIlIllllIIIIIlIIlllIlIIlIlIII lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII;
      private static String[] a;
      private static String[] b;

      public llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll(
         @NotNull IllIllIlIIIlIllIllIllllllIlIllllllllIllIIlllIIIIIIIlllIIIllIlIllIIIlllIIllIIIlIIlIIlI var1,
         @NotNull llIIlllIlIIlllIIllIlIlIIIlIIllIlllIllIlIllIIllIlIllIIIlllIlIllllIIIIIlIIlllIlIIlIlIII var2
      ) {
         short var10001 = -17046;
         short var10002 = -10315;
         Intrinsics.checkNotNullParameter(var1, "macro");
         var10001 = -17043;
         var10002 = -7445;
         Intrinsics.checkNotNullParameter(var2, "editor");
         super();
         this.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl = var1;
         this.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII = var2;
      }

      @NotNull
      public final IllIllIlIIIlIllIllIllllllIlIllllllllIllIIlllIIIIIIIlllIIIllIlIllIIIlllIIllIIIlIIlIIlI a() {
         return this.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl;
      }

      @NotNull
      public final llIIlllIlIIlllIIllIlIlIIIlIIllIlllIllIlIllIIllIlIllIIIlllIlIllllIIIIIlIIlllIlIIlIlIII b() {
         return this.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII;
      }

      @NotNull
      public final IllIllIlIIIlIllIllIllllllIlIllllllllIllIIlllIIIIIIIlllIIIllIlIllIIIlllIIllIIIlIIlIIlI c() {
         return this.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl;
      }

      @NotNull
      public final llIIlllIlIIlllIIllIlIlIIIlIIllIlllIllIlIllIIllIlIllIIIlllIlIllllIIIIIlIIlllIlIIlIlIII d() {
         return this.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII;
      }

      @NotNull
      public final llIlIIIllIllIlIlIIlllIIIlIlllIlIIIIlllIIIlIllIlIlIllIIlllllllIIlllIIIIIIIIIIllIIIIIll.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll a(
         @NotNull IllIllIlIIIlIllIllIllllllIlIllllllllIllIIlllIIIIIIIlllIIIllIlIllIIIlllIIllIIIlIIlIIlI var1,
         @NotNull llIIlllIlIIlllIIllIlIlIIIlIIllIlllIllIlIllIIllIlIllIIIlllIlIllllIIIIIlIIlllIlIIlIlIII var2
      ) {
         short var10001 = -17042;
         short var10002 = 9673;
         Intrinsics.checkNotNullParameter(var1, "macro");
         var10001 = -17045;
         var10002 = -13840;
         Intrinsics.checkNotNullParameter(var2, "editor");
         return new llIlIIIllIllIlIlIIlllIIIlIlllIlIIIIlllIIIlIllIlIlIllIIlllllllIIlllIIIIIIIIIIllIIIIIll.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll(
            var1, var2
         );
      }

      @NotNull
      @Override
      public String toString() {
         short var10002 = -17041;
         short var10003 = -13482;
         var10003 = -17044;
         short var10004 = 12885;
         return "EditorEntry(macro="
            + this.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl
            + ", editor="
            + this.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII
            + ")";
      }

      @Override
      public int hashCode() {
         int var1 = this.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.hashCode();
         return var1 * 31 + this.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII.hashCode();
      }

      @Override
      public boolean equals(@Nullable Object var1) {
         lllIlIIllIlIIIIIllllIllIlllllIlIIIIIIlIlIllIIlIIlllIllIlllllIIIIIIlIIIIIlIllllIlllIll[] var2 = IIIlIIIIlIlllIlIlIllIlIlIlIIIIIlIlIIlIIlllllIlIllIlIIllIIllIIIIllIIlIIIIllIlIIIIlIIll.i();
         Object var10000 = this;
         if (var2 != null) {
            if (this == var1) {
               return true;
            }

            var10000 = var1;
         }

         if (var2 != null) {
            if (!(
               var10000 instanceof llIlIIIllIllIlIlIIlllIIIlIlllIlIIIIlllIIIlIllIlIlIllIIlllllllIIlllIIIIIIIIIIllIIIIIll.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll
            )) {
               return false;
            }

            var10000 = var1;
         }

         llIlIIIllIllIlIlIIlllIIIlIlllIlIIIIlllIIIlIllIlIlIllIIlllllllIIlllIIIIIIIIIIllIIIIIll.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll var3 = (llIlIIIllIllIlIlIIlllIIIlIlllIlIIIIlllIIIlIllIlIlIllIIlllllllIIlllIIIIIIIIIIllIIIIIll.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll)var10000;
         boolean var4 = Intrinsics.areEqual(
            this.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl,
            var3.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl
         );
         if (var2 != null) {
            if (!var4) {
               return false;
            }

            var4 = Intrinsics.areEqual(
               this.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII,
               var3.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII
            );
         }

         if (var2 != null) {
            if (!var4) {
               return false;
            }

            var4 = true;
         }

         return var4;
      }

      // $VF: Irreducible bytecode was duplicated to produce valid code
      static {
      char[] var20 = null; // PX-FIX
   pxClinit: {
         String[] var5 = new String[6];
         int var3 = 0;
         String var2 = "¡¶çÞê\u0002ì\u001e\u008dE¦\u0081¾\nx÷8k\u0005\u0007*\u0014îß\u0006®Õ\"²R\u008f\tÝa ø\u0099ÒnÞû";
         int var4 = "¡¶çÞê\u0002ì\u001e\u008dE¦\u0081¾\nx÷8k\u0005\u0007*\u0014îß\u0006®Õ\"²R\u008f\tÝa ø\u0099ÒnÞû".length();
         char var1 = 18;
         int var8 = -1;

         label52:
         while (true) {
            byte var10000 = 40;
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
                        case 1 -> 6;
                        case 2 -> 19;
                        case 3 -> 121;
                        case 4 -> 114;
                        case 5 -> 83;
                        default -> 21;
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
                        b = new String[6];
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

                     var2 = "î},¡\u0095ë\u0005¢Í¦\u0014\u008f";
                     var4 = "î},¡\u0095ë\u0005¢Í¦\u0014\u008f".length();
                     var1 = 6;
                     var8 = -1;
               }

               var10000 = 67;
               var10001 = var2.substring(++var8, var8 + var1);
               var10002 = 0;
            }
         }
      }
}

      private static String a(int var0, int var1) {
         int var2 = (var0 ^ -17041) & 65535;
         if (b[var2] == null) {
            char[] var3 = a[var2].toCharArray();

            short var4 = switch (var3[0] & 0xFF) {
               case 0 -> 59;
               case 1 -> 223;
               case 2 -> 103;
               case 3 -> 62;
               case 4 -> 194;
               case 5 -> 75;
               case 6 -> 14;
               case 7 -> 178;
               case 8 -> 233;
               case 9 -> 250;
               case 10 -> 197;
               case 11 -> 202;
               case 12 -> 242;
               case 13 -> 71;
               case 14 -> 139;
               case 15 -> 188;
               case 16 -> 120;
               case 17 -> 8;
               case 18 -> 112;
               case 19 -> 131;
               case 20 -> 84;
               case 21 -> 147;
               case 22 -> 182;
               case 23 -> 228;
               case 24 -> 211;
               case 25 -> 226;
               case 26 -> 159;
               case 27 -> 9;
               case 28 -> 230;
               case 29 -> 143;
               case 30 -> 77;
               case 31 -> 69;
               case 32 -> 114;
               case 33 -> 105;
               case 34 -> 162;
               case 35 -> 41;
               case 36 -> 0;
               case 37 -> 124;
               case 38 -> 221;
               case 39 -> 218;
               case 40 -> 153;
               case 41 -> 50;
               case 42 -> 237;
               case 43 -> 154;
               case 44 -> 191;
               case 45 -> 53;
               case 46 -> 252;
               case 47 -> 196;
               case 48 -> 60;
               case 49 -> 7;
               case 50 -> 102;
               case 51 -> 56;
               case 52 -> 15;
               case 53 -> 87;
               case 54 -> 247;
               case 55 -> 55;
               case 56 -> 248;
               case 57 -> 240;
               case 58 -> 25;
               case 59 -> 23;
               case 60 -> 6;
               case 61 -> 232;
               case 62 -> 163;
               case 63 -> 51;
               case 64 -> 44;
               case 65 -> 137;
               case 66 -> 88;
               case 67 -> 254;
               case 68 -> 176;
               case 69 -> 17;
               case 70 -> 96;
               case 71 -> 72;
               case 72 -> 169;
               case 73 -> 118;
               case 74 -> 212;
               case 75 -> 135;
               case 76 -> 64;
               case 77 -> 107;
               case 78 -> 156;
               case 79 -> 150;
               case 80 -> 98;
               case 81 -> 79;
               case 82 -> 148;
               case 83 -> 239;
               case 84 -> 189;
               case 85 -> 40;
               case 86 -> 164;
               case 87 -> 16;
               case 88 -> 80;
               case 89 -> 108;
               case 90 -> 78;
               case 91 -> 52;
               case 92 -> 136;
               case 93 -> 97;
               case 94 -> 146;
               case 95 -> 122;
               case 96 -> 22;
               case 97 -> 74;
               case 98 -> 36;
               case 99 -> 1;
               case 100 -> 192;
               case 101 -> 35;
               case 102 -> 151;
               case 103 -> 160;
               case 104 -> 215;
               case 105 -> 145;
               case 106 -> 34;
               case 107 -> 39;
               case 108 -> 219;
               case 109 -> 58;
               case 110 -> 26;
               case 111 -> 70;
               case 112 -> 28;
               case 113 -> 57;
               case 114 -> 234;
               case 115 -> 170;
               case 116 -> 243;
               case 117 -> 101;
               case 118 -> 93;
               case 119 -> 201;
               case 120 -> 30;
               case 121 -> 119;
               case 122 -> 82;
               case 123 -> 117;
               case 124 -> 244;
               case 125 -> 253;
               case 126 -> 38;
               case 127 -> 63;
               case 128 -> 130;
               case 129 -> 184;
               case 130 -> 133;
               case 131 -> 48;
               case 132 -> 27;
               case 133 -> 42;
               case 134 -> 246;
               case 135 -> 177;
               case 136 -> 185;
               case 137 -> 204;
               case 138 -> 37;
               case 139 -> 5;
               case 140 -> 91;
               case 141 -> 4;
               case 142 -> 174;
               case 143 -> 245;
               case 144 -> 181;
               case 145 -> 3;
               case 146 -> 104;
               case 147 -> 73;
               case 148 -> 43;
               case 149 -> 100;
               case 150 -> 66;
               case 151 -> 225;
               case 152 -> 140;
               case 153 -> 186;
               case 154 -> 241;
               case 155 -> 49;
               case 156 -> 208;
               case 157 -> 134;
               case 158 -> 206;
               case 159 -> 45;
               case 160 -> 65;
               case 161 -> 123;
               case 162 -> 116;
               case 163 -> 47;
               case 164 -> 144;
               case 165 -> 18;
               case 166 -> 183;
               case 167 -> 20;
               case 168 -> 33;
               case 169 -> 236;
               case 170 -> 238;
               case 171 -> 251;
               case 172 -> 94;
               case 173 -> 21;
               case 174 -> 173;
               case 175 -> 155;
               case 176 -> 198;
               case 177 -> 199;
               case 178 -> 158;
               case 179 -> 138;
               case 180 -> 19;
               case 181 -> 54;
               case 182 -> 187;
               case 183 -> 193;
               case 184 -> 214;
               case 185 -> 92;
               case 186 -> 220;
               case 187 -> 110;
               case 188 -> 235;
               case 189 -> 90;
               case 190 -> 195;
               case 191 -> 224;
               case 192 -> 210;
               case 193 -> 205;
               case 194 -> 207;
               case 195 -> 115;
               case 196 -> 99;
               case 197 -> 149;
               case 198 -> 83;
               case 199 -> 168;
               case 200 -> 95;
               case 201 -> 157;
               case 202 -> 190;
               case 203 -> 165;
               case 204 -> 121;
               case 205 -> 67;
               case 206 -> 229;
               case 207 -> 113;
               case 208 -> 11;
               case 209 -> 13;
               case 210 -> 167;
               case 211 -> 125;
               case 212 -> 217;
               case 213 -> 61;
               case 214 -> 132;
               case 215 -> 81;
               case 216 -> 200;
               case 217 -> 231;
               case 218 -> 175;
               case 219 -> 172;
               case 220 -> 106;
               case 221 -> 2;
               case 222 -> 166;
               case 223 -> 227;
               case 224 -> 255;
               case 225 -> 76;
               case 226 -> 31;
               case 227 -> 68;
               case 228 -> 216;
               case 229 -> 249;
               case 230 -> 109;
               case 231 -> 180;
               case 232 -> 126;
               case 233 -> 85;
               case 234 -> 86;
               case 235 -> 24;
               case 236 -> 12;
               case 237 -> 179;
               case 238 -> 222;
               case 239 -> 152;
               case 240 -> 128;
               case 241 -> 203;
               case 242 -> 141;
               case 243 -> 10;
               case 244 -> 161;
               case 245 -> 213;
               case 246 -> 129;
               case 247 -> 111;
               case 248 -> 29;
               case 249 -> 127;
               case 250 -> 46;
               case 251 -> 89;
               case 252 -> 209;
               case 253 -> 32;
               case 254 -> 142;
               default -> 171;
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
}
