package me.octo.client;

import java.util.ArrayList;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import me.octo.client.utils.IIllIlllIllIIlIIIIlIllIIlIlIIlIIlllllIlIlIllIIIllIIIIIIllllllllIIlIIllIIllIIllIlllIll;
import me.octo.client.utils.lllIIlIllIIIIIlIIIIlIllllllIIllIlIlIIlllllIIlIIlIIIIlIIllIIIlIlIIIllllIIIIlIlIIIIlIIl;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import java.util.Iterator;
import net.minecraft.client.Minecraft;
import kotlin.text.StringsKt;
import me.octo.client.utils.lIIIIlIIllIIlIlIIlIllIIllIIIlIllIIllIIIlIlIllIlIlIIlIlIIlIIlIIlIlIlIllllIIIllIIlIIIll;
import me.octo.client.utils.lllIlIIllIlIIIIIllllIllIlllllIlIIIIIIlIlIllIIlIIlllIllIlllllIIIIIIlIIIIIlIllllIlllIll;
import me.octo.client.utils.llllllIIlIIIIIIlllllllIlIlIlIlIIlllllIlIIIllIIlllIllllIIlllIIIIlIIlIlIIlIlIlIlIIIIllI;

public final class IIlIlIlllIlIlIlllIlIIIlIlIlIIIIlIIIllIIIIIlllIIIlIlIlIlIlllIlIllIIlIIIlIlIIIIlIllIIlI
   extends llllIIllIIlIIlllllllIIlIIIIllllllllIIIIIlIlIlIIlllIlIIIIIIllIlIlIIlIlIIlllIIIlllllIll {
   @NotNull
   private IIlIlIlllIlIlIlllIlIIIlIlIlIIIIlIIIllIIIIIlllIIIlIlIlIlIlllIlIllIIlIIIlIlIIIIlIllIIlI.IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl = IIlIlIlllIlIlIlllIlIIIlIlIlIIIIlIIIllIIIIIlllIIIlIlIlIlIlllIlIllIIlIIIlIlIIIIlIllIIlI.IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl;
   private int lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI = 1;
   @Nullable
   private me.octo.client.IIllllIlIIIllllIlIIlIIIIIIlIlIlIIIIllIIIIllllIllIIIlllIllIlIIlllIlIIlIIllIIIIIlllllIl.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII;
   @NotNull
   private final ArrayList<IIlIlIlllIlIlIlllIlIIIlIlIlIIIIlIIIllIIIIIlllIIIlIlIlIlIlllIlIllIIlIIIlIlIIIIlIllIIlI.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI> IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI = new ArrayList<>();
   @Nullable
   private float[] IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll;
   @Nullable
   private float[] lIlIIllIIIIIIIIlIllIllIllIIIlIlllIlIlIllIlIIlllIllIIIllllllIlIlIIlIIIllIIIlIIlIIIIlll;
   @Nullable
   private float[] IlIIlllIllIIlIlllIlIIlIIlIIIlllIIIllIlIllllllIlllIIIIIIlIlIIIIllIIlllIIlIlIIIIlllllII;
   private final int llIllIllIllllllIllIlIIIlIllIIlIlIllIllIllIIIllIIlIlIIIllllllllIllIlllllIlIIlIlIlllllI;
   private final int lIIIIIIlllIlllllIlllIllIIIlIlllIllIlIllIIIlllIlIllIlIllllllIIlIIlIlllIIIlIIIlIIlIlIIl;
   private final float lllIlIIIIIllIIIIlllIlllIIIlllIllllIIIlIIlIlIIlllIIIIIlIllIlIlIlllIlIIlllIIlIlIIlllIlI;
   private final float lIIlIlIlIllIlIIIlllIllllIllIIlllllIlIlIIlIIlIIlIIlllIlllIIllIIlllIIIIIlIIIIIlIlllllIl;
   private final float lIlIIIlIlIllllIlIIllIIllIIIIllllIIlIIlllIlIIIlIIlIIIlllIlIllIIlIllllIIIlIlIllIIllIlll;
   private final float IIllIlIIIIlIllllllllllIlIIllIIIIllIlIllIlllIIlIIlIIIIIlIlIIlIlIIlIllIllIIIIIllllIlIIl;
   private final float llIIlIIIlIlIlIIIllIlIlllllllllIllIlIlIIIlIlIllIllIIIllIIlllllIIllIlIIlIllllIlIllIlllI;
   private final float IllIlllIlIIlIlIllIlllIlIlIIIIIIIllllllIIIIIllIIIlIlIllllIlllIllIllllIllllIlllllIllIIl;
   private final float IlIlIlIIIIIlIllllllIllIIIIllIlIIlIIIlllllIllIIlIIlIIIllIlIlIIllIlIIllIIllllIlIIllIlIl;
   private static String[] e;
   private static String[] f;

   public IIlIlIlllIlIlIlllIlIIIlIlIlIIIIlIIIllIIIIIlllIIIlIlIlIlIlllIlIllIIlIIIlIlIIIIlIllIIlI() {
      this.llIllIllIllllllIllIlIIIlIllIIlIlIllIllIllIIIllIIlIlIIIllllllllIllIlllllIlIIlIlIlllllI = 7;
      this.lIIIIIIlllIlllllIlllIllIIIlIlllIllIlIllIIIlllIlIllIlIllllllIIlIIlIlllIIIlIIIlIIlIlIIl = 3;
      this.lllIlIIIIIllIIIIlllIlllIIIlllIllllIIIlIIlIlIIlllIIIIIlIllIlIlIlllIlIIlllIIlIlIIlllIlI = 54.0F;
      this.lIIlIlIlIllIlIIIlllIllllIllIIlllllIlIlIIlIIlIIlIIlllIlllIIllIIlllIIIIIlIIIIIlIlllllIl = 56.0F;
      this.lIlIIIlIlIllllIlIIllIIllIIIIllllIIlIIlllIlIIIlIIlIIIlllIlIllIIlIllllIIIlIlIllIIllIlll = 2.0F;
      this.IIllIlIIIIlIllllllllllIlIIllIIIIllIlIllIlllIIlIIlIIIIIlIlIIlIlIIlIllIllIIIIIllllIlIIl = 32.0F;
      this.llIIlIIIlIlIlIIIllIlIlllllllllIllIlIlIIIlIlIllIllIIIllIIlllllIIllIlIIlIllllIlIllIlllI = 16.0F;
      this.IllIlllIlIIlIlIllIlllIlIlIIIIIIIllllllIIIIIllIIIlIlIllllIlllIllIllllIllllIlllllIllIIl = 58.0F;
      this.IlIlIlIIIIIlIllllllIllIIIIllIlIIlIIIlllllIllIIlIIlIIIllIlIlIIllIlIIllIIllllIlIIllIlIl = 30.0F;
      IIllllIlIIIllllIlIIlIIIIIIlIlIlIIIIllIIIIllllIllIIIlllIllIlIIlllIlIIlIIllIIIIIlllllIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl
         .c();
   }

   private final int d() {
        int n;
        block6: {
            IIlIlIlllIlIlIlllIlIIIlIlIlIIIIlIIIllIIIIIlllIIIlIlIlIlIlllIlIllIIlIIIlIlIIIIlIllIIlI iIlIlIlllIlIlIlllIlIIIlIlIlIIIIlIIIllIIIIIlllIIIlIlIlIlIlllIlIllIIlIIIlIlIIIIlIllIIlI;
            block4: {
                block5: {
                    lllIlIIllIlIIIIIllllIllIlllllIlIIIIIIlIlIllIIlIIlllIllIlllllIIIIIIlIIIIIlIllllIlllIll[] lllIlIIllIlIIIIIllllIllIlllllIlIIIIIIlIlIllIIlIIlllIllIlllllIIIIIIlIIIIIlIllllIlllIllArray = IIlIIIIllllllIIlIIIIIIlIllIlllIllIllIlIIllIIlIllIlIIIlIIlIllllllllIIllIllIllIIllIlllI.s();
                    try {
                        try {
                            iIlIlIlllIlIlIlllIlIIIlIlIlIIIIlIIIllIIIIIlllIIIlIlIlIlIlllIlIllIIlIIIlIlIIIIlIllIIlI = this;
                            if (lllIlIIllIlIIIIIllllIllIlllllIlIIIIIIlIlIllIIlIIlllIllIlllllIIIIIIlIIIIIlIllllIlllIllArray != null) break block4;
                            if (iIlIlIlllIlIlIlllIlIIIlIlIlIIIIlIIIllIIIIIlllIIIlIlIlIlIlllIlIllIIlIIIlIlIIIIlIllIIlI.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl != IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII) break block5;
                        }
                        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                            throw IIlIlIlllIlIlIlllIlIIIlIlIlIIIIlIIIllIIIIIlllIIIlIlIlIlIlllIlIllIIlIIIlIlIIIIlIllIIlI.a(noWhenBranchMatchedException);
                        }
                        n = this.lIIIIIIlllIlllllIlllIllIIIlIlllIllIlIllIIIlllIlIllIlIllllllIIlIIlIlllIIIlIIIlIIlIlIIl;
                        break block6;
                    }
                    catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                        throw IIlIlIlllIlIlIlllIlIIIlIlIlIIIIlIIIllIIIIIlllIIIlIlIlIlIlllIlIllIIlIIIlIlIIIIlIllIIlI.a(noWhenBranchMatchedException);
                    }
                }
                iIlIlIlllIlIlIlllIlIIIlIlIlIIIIlIIIllIIIIIlllIIIlIlIlIlIlllIlIllIIlIIIlIlIIIIlIllIIlI = this;
            }
            n = iIlIlIlllIlIlIlllIlIIIlIlIlIIIIlIIIllIIIIIlllIIIlIlIlIlIlllIlIllIIlIIIlIlIIIIlIllIIlI.llIllIllIllllllIllIlIIIlIllIIlIlIllIllIllIIIllIIlIlIIIllllllllIllIlllllIlIIlIlIlllllI;
        }
        return n;
   }

   private final float e() {
        float f;
        block6: {
            IIlIlIlllIlIlIlllIlIIIlIlIlIIIIlIIIllIIIIIlllIIIlIlIlIlIlllIlIllIIlIIIlIlIIIIlIllIIlI iIlIlIlllIlIlIlllIlIIIlIlIlIIIIlIIIllIIIIIlllIIIlIlIlIlIlllIlIllIIlIIIlIlIIIIlIllIIlI;
            block4: {
                block5: {
                    lllIlIIllIlIIIIIllllIllIlllllIlIIIIIIlIlIllIIlIIlllIllIlllllIIIIIIlIIIIIlIllllIlllIll[] lllIlIIllIlIIIIIllllIllIlllllIlIIIIIIlIlIllIIlIIlllIllIlllllIIIIIIlIIIIIlIllllIlllIllArray = IIlIIIIllllllIIlIIIIIIlIllIlllIllIllIlIIllIIlIllIlIIIlIIlIllllllllIIllIllIllIIllIlllI.s();
                    try {
                        try {
                            iIlIlIlllIlIlIlllIlIIIlIlIlIIIIlIIIllIIIIIlllIIIlIlIlIlIlllIlIllIIlIIIlIlIIIIlIllIIlI = this;
                            if (lllIlIIllIlIIIIIllllIllIlllllIlIIIIIIlIlIllIIlIIlllIllIlllllIIIIIIlIIIIIlIllllIlllIllArray != null) break block4;
                            if (iIlIlIlllIlIlIlllIlIIIlIlIlIIIIlIIIllIIIIIlllIIIlIlIlIlIlllIlIllIIlIIIlIlIIIIlIllIIlI.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl != IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII) break block5;
                        }
                        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                            throw IIlIlIlllIlIlIlllIlIIIlIlIlIIIIlIIIllIIIIIlllIIIlIlIlIlIlllIlIllIIlIIIlIlIIIIlIllIIlI.a(noWhenBranchMatchedException);
                        }
                        f = (this.g() - this.llIIlIIIlIlIlIIIllIlIlllllllllIllIlIlIIIlIlIllIllIIIllIIlllllIIllIlIIlIllllIlIllIlllI * (float)2) / (float)this.lIIIIIIlllIlllllIlllIllIIIlIlllIllIlIllIIIlllIlIllIlIllllllIIlIIlIlllIIIlIIIlIIlIlIIl;
                        break block6;
                    }
                    catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                        throw IIlIlIlllIlIlIlllIlIIIlIlIlIIIIlIIIllIIIIIlllIIIlIlIlIlIlllIlIllIIlIIIlIlIIIIlIllIIlI.a(noWhenBranchMatchedException);
                    }
                }
                iIlIlIlllIlIlIlllIlIIIlIlIlIIIIlIIIllIIIIIlllIIIlIlIlIlIlllIlIllIIlIIIlIlIIIIlIllIIlI = this;
            }
            f = iIlIlIlllIlIlIlllIlIIIlIlIlIIIIlIIIllIIIIIlllIIIlIlIlIlIlllIlIllIIlIIIlIlIIIIlIllIIlI.lllIlIIIIIllIIIIlllIlllIIIlllIllllIIIlIIlIlIIlllIIIIIlIllIlIlIlllIlIIlllIIlIlIIlllIlI;
        }
        return f;
   }

   private final int a(int param1) {
      me.octo.client.utils.lllIlIIllIlIIIIIllllIllIlllllIlIIIIIIlIlIllIIlIIlllIllIlllllIIIIIIlIIIIIlIllllIlllIll[] var2 = me.octo.client.IIlIIIIllllllIIlIIIIIIlIllIlllIllIllIlIIllIIlIllIlIIIlIIlIllllllllIIllIllIllIIllIlllI.s();
      if (var2 == null) { return param1 > 0 ? (param1 + this.d() - 1) / this.d() : 1; }
      return param1 / this.d();
   }

   private final int f() {
      lllIlIIllIlIIIIIllllIllIlllllIlIIIIIIlIlIllIIlIIlllIllIlllllIIIIIIlIIIIIlIllllIlllIll[] guard = IIlIIIIllllllIIlIIIIIIlIllIlllIllIllIlIIllIIlIllIlIIIlIIlIllllllllIIllIllIllIIllIlllI.s();
      int page = this.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl.ordinal() + 1;
      if (guard != null) {
         return page;
      }
      switch (page) {
         case 1:
            return 1;
         case 2:
            return this.a(IIllllIlIIIllllIlIIlIIIIIIlIlIlIIIIllIIIIllllIllIIIlllIllIlIIlllIlIIlIIllIIIIIlllllIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.b().size());
         case 3:
            IIllllIlIIIllllIlIIlIIIIIIlIlIlIIIIllIIIIllllIllIIIlllIllIlIIlllIlIIlIIllIIIIIlllllIl.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll category = this.IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII;
            java.util.List<?> items = category == null ? null : category.c();
            return this.a(items == null ? 0 : items.size());
         default:
            throw new NoWhenBranchMatchedException();
      }
   }

   private final float g() {
      return this.llIIlIIIlIlIlIIIllIlIlllllllllIllIlIlIIIlIlIllIllIIIllIIlllllIIllIlIIlIllllIlIllIlllI * 2
         + this.llIllIllIllllllIllIlIIIlIllIIlIlIllIllIllIIIllIIlIlIIIllllllllIllIlllllIlIIlIlIlllllI
            * this.lllIlIIIIIllIIIIlllIlllIIIlllIllllIIIlIIlIlIIlllIIIIIlIllIlIlIlllIlIIlllIIlIlIIlllIlI;
   }

   private final float h() {
      return this.IllIlllIlIIlIlIllIlllIlIlIIIIIIIllllllIIIIIllIIIlIlIllllIlllIllIllllIllllIlllllIllIIl
         + this.f() * this.lIIlIlIlIllIlIIIlllIllllIllIIlllllIlIlIIlIIlIIlIIlllIlllIIllIIlllIIIIIlIIIIIlIlllllIl
         + this.IlIlIlIIIIIlIllllllIllIIIIllIlIIlIIIlllllIllIIlIIlIIIllIlIlIIllIlIIllIIllllIlIIllIlIl;
   }

   @Override
   public void extractRenderState(@NotNull GuiGraphicsExtractor param1, int param2, int param3, float param4) {
      kotlin.jvm.internal.Intrinsics.checkNotNullParameter(param1, "context");
      me.octo.client.utils.lllIlIIllIlIIIIIllllIllIlllllIlIIIIIIlIlIllIIlIIlllIllIlllllIIIIIIlIIIIIlIllllIlllIll[] var5 = me.octo.client.IIlIIIIllllllIIlIIIIIIlIllIlllIllIllIlIIllIIlIllIlIIIlIIlIllllllllIIllIllIllIIllIlllI.s();
      float var6 = (float) this.a().getWindow().getGuiScale();
      float var7 = (float) this.a().getWindow().getGuiScaledWidth();
      float var8 = (float) this.a().getWindow().getGuiScaledHeight();
      float var9 = this.g();
      float var10 = this.h();
      float var11 = (var7 - var9) / 2.0F;
      float var12 = (var8 - var10) / 2.0F;
      this.a(var11, var12);
      me.octo.client.utils.llllllIIlIIIIIIlllllllIlIlIlIlIIlllllIlIIIllIIlllIllllIIlllIIIIlIIlIlIIlIlIlIlIIIIllI.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.a(param1, 0, 0, param1.guiWidth(), param1.guiHeight(), (kotlin.jvm.functions.Function0) () -> a(this, var6, var11, var12, var9, var10, param2, param3));
      Iterator<IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI> iterator = this.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.iterator();
      Intrinsics.checkNotNullExpressionValue(iterator, "iterator(...)");
      boolean callParent = true;
      while (iterator.hasNext()) {
         Object element = iterator.next();
         Intrinsics.checkNotNullExpressionValue(element, "next(...)");
         IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI cell = (IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI)element;
         if (var5 != null) {
            callParent = false;
            break;
         }
         ItemStack item = cell.i();
         if (item != null) {
            this.a(param1, item, cell.e(), cell.f(), this.lIlIIIlIlIllllIlIIllIIllIIIIllllIIlIIlllIlIIIlIIlIIIlllIlIllIIlIllllIIIlIlIllIIllIlll);
         }
      }
      if (callParent) {
         super.extractRenderState(param1, param2, param3, param4);
      }
      if (me.octo.client.utils.lllIlIIllIlIIIIIllllIllIlllllIlIIIIIIlIlIllIIlIIlllIllIlllllIIIIIIlIIIIIlIllllIlllIll.f() == null) {
         me.octo.client.IIlIIIIllllllIIlIIIIIIlIllIlllIllIllIlIIllIIlIllIlIIIlIIlIllllllllIIllIllIllIIllIlllI.b(new me.octo.client.utils.lllIlIIllIlIIIIIllllIllIlllllIlIIIIIIlIlIllIIlIIlllIllIlllllIIIIIIlIIIIIlIllllIlllIll[4]);
      }
   }

   private final void a(float param1, float param2) {
      lllIlIIllIlIIIIIllllIllIlllllIlIIIIIIlIlIllIIlIIlllIllIlllllIIIIIIlIIIIIlIllllIlllIll[] guard = IIlIIIIllllllIIlIIIIIIlIllIlllIllIllIlIIllIIlIllIlIIIlIIlIllllllllIIllIllIllIIllIlllI.s();
      this.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.clear();
      float left = param1 + this.llIIlIIIlIlIlIIIllIlIlllllllllIllIlIlIIIlIlIllIllIIIllIIlllllIIllIlIIlIllllIlIllIlllI;
      float top = param2 + this.IllIlllIlIIlIlIllIlllIlIlIIIIIIIllllllIIIIIllIIIlIlIllllIlllIllIllllIllllIlllllIllIIl;
      int page = this.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl.ordinal() + 1;

      if (guard != null || page == 1) {
         for (int column = guard == null ? 0 : page; column < 7; column++) {
            int slot = column + 1;
            String id = IlIIIIlIlIllllllIIIlIllIIlllIllllIIIIlIIIIllIlIlIIIlIIIIllIIlIIllIlIlIllllllIlIllIIlI.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.a(slot);
            IIllllIlIIIllllIlIIlIIIIIIlIlIlIIIIllIIIIllllIllIIIlllIllIlIIlllIlIIlIIllIIIIIlllllIl.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI entry = guard == null && id != null ? IIllllIlIIIllllIlIIlIIIIIIlIlIlIIIIllIIIIllllIllIIIlllIllIlIIlllIlIIlIIllIIIIIlllllIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.a(id) : null;
            ItemStack icon = entry == null ? null : entry.g();
            boolean disabled = IlIIIIlIlIllllllIIIlIllIIlllIllllIIIIlIIIIllIlIlIIIlIIIIllIIlIIllIlIlIllllllIlIllIIlI.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.b(slot);
            String detail;
            if (guard != null || disabled) {
               int number = guard == null ? slot : (disabled ? 1 : 0);
               detail = "Slot #" + number + "  →  disabled (right-click to enable)";
            } else if (entry != null) {
               detail = "Slot #" + slot + "  →  " + entry.b() + "  ·  right-click to disable";
            } else {
               detail = "Slot #" + slot + "  →  empty (click to set)";
            }
            a(this, left, top, column, 0, "#" + slot, detail, disabled ? null : icon,
               entry != null && !disabled, entry == null, disabled, () -> b(slot), () -> a(this, slot));
            if (guard != null) {
               break;
            }
         }
         if (guard == null || page >= 7) {
            return;
         }
      }

      if (guard != null || page == 2) {
         int index = 0;
         Iterator<IIllllIlIIIllllIlIIlIIIIIIlIlIlIIIIllIIIIllllIllIIIlllIllIlIIlllIlIIlIIllIIIIIlllllIl.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll> categories = IIllllIlIIIllllIlIIlIIIIIIlIlIlIIIIllIIIIllllIllIIIlllIllIlIIlllIlIIlIIllIIIIIlllllIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.b().iterator();
         while (true) {
            if (!categories.hasNext()) {
               return;
            }
            int position = index++;
            IIllllIlIIIllllIlIIlIIIIIIlIlIlIIIIllIIIIllllIllIIIlllIllIlIIlllIlIIlIIllIIIIIlllllIl.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll category = categories.next();
            IIllllIlIIIllllIlIIlIIIIIIlIlIlIIIIllIIIIllllIllIIIlllIllIlIIlllIlIIlIIllIIIIIlllllIl.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI first = guard == null ? kotlin.collections.CollectionsKt.firstOrNull(category.c()) : null;
            ItemStack icon = first == null ? null : first.g();
            a(this, left, top, position % this.d(), position / this.d(), this.a(category.a(), 16),
               category.a() + "  ·  " + category.c().size() + " items", icon, false, false, false, null,
               () -> a(this, category), 3072, null);
            if (guard != null) {
               break;
            }
         }
      }

      if (guard == null && page != 3) {
         throw new NoWhenBranchMatchedException();
      }
      IIllllIlIIIllllIlIIlIIIIIIlIlIlIIIIllIIIIllllIllIIIlllIllIlIIlllIlIIlIIllIIIIIlllllIl.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll category = this.IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII;
      if (category == null) {
         return;
      }
      int index = 0;
      for (IIllllIlIIIllllIlIIlIIIIIIlIlIlIIIIllIIIIllllIllIIIlllIllIlIIlllIlIIlIIllIIIIIlllllIl.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI entry : category.c()) {
         int position = index++;
         ItemStack icon = entry.g();
         boolean selected = Intrinsics.areEqual(IlIIIIlIlIllllllIIIlIllIIlllIllllIIIIlIIIIllIlIlIIIlIIIIllIIlIIllIlIlIllllllIlIllIIlI.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.a(this.lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI), entry.a());
         String detail = selected ? entry.b() + "  ·  click to unbind" : entry.b();
         a(this, left, top, position % this.d(), position / this.d(), null, detail, icon, selected,
            false, false, null, () -> a(selected, this, entry), 3072, null);
         if (guard != null) {
            throw new NoWhenBranchMatchedException();
         }
      }
   }

   private final void a(float param1, float param2, float param3, float param4, int param5, int param6) {
      this.IlIIlllIllIIlIlllIlIIlIIlIIIlllIIIllIlIllllllIlllIIIIIIlIlIIIIllIIlllIIlIlIIIIlllllII = new float[]{param1, param2, param3, param4};
      lllIIlIllIIIIIlIIIIlIllllllIIllIlIlIIlllllIIlIIlIIIIlIIllIIIlIlIIIllllIIIIlIlIIIIlIIl.a(param1, param2, param3, param4, IllIIIlIIIIllIIlIlIIIlllIIllllIllllllIlIlIlIIlllIlIlIllllIIlIlIIlIIIlIIIIlIIlIIIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.e().a(0.98F), 14.0F);
      lllIIlIllIIIIIlIIIIlIllllllIIllIlIlIIlllllIIlIIlIIIIlIIllIIIlIlIIIllllIIIIlIlIIIIlIIl.a(param1, param2, param3, param4, 1.0F, IllIIIlIIIIllIIlIlIIIlllIIllllIllllllIlIlIlIIlllIlIlIllllIIlIlIIlIIIlIIIIlIIlIIIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.y().a(0.6F), 14.0F);

      lllIlIIllIlIIIIIllllIllIlllllIlIIIIIIlIlIllIIlIIlllIllIlllllIIIIIIlIIIIIlIllllIlllIll[] guard = IIlIIIIllllllIIlIIIIIIlIllIlllIllIllIlIIllIIlIllIlIIIlIIlIllllllllIIllIllIllIIllIlllI.s();
      String title;
      String subtitle;
      switch (this.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl.ordinal()) {
         case 0:
            title = "The Forge";
            subtitle = "Left-click a slot to set it · right-click to disable.";
            break;
         case 1:
            title = "Select Category";
            subtitle = "Slot #" + this.lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI + " — choose a category.";
            break;
         case 2:
            IIllllIlIIIllllIlIIlIIIIIIlIlIlIIIIllIIIIllllIllIIIlllIllIlIIlllIlIIlIIllIIIIIlllllIl.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll category = this.IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII;
            title = category == null ? null : category.a();
            if (title == null) {
               title = "Forge";
            }
            subtitle = "Slot #" + this.lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI + " — click an item to assign it.";
            break;
         default:
            throw new NoWhenBranchMatchedException();
      }

      lIIIIlIIllIIlIlIIlIllIIllIIIlIllIIllIIIlIlIllIlIlIIlIlIIlIIlIIlIlIlIllllIIIllIIlIIIll.b(lIIIIlIIllIIlIlIIlIllIIllIIIlIllIIllIIIlIlIllIlIlIIlIlIIlIIlIIlIlIlIllllIIIllIIlIIIll.llIllIllIllllllIllIlIIIlIllIIlIlIllIllIllIIIllIIlIlIIIllllllllIllIlllllIlIIlIlIlllllI, title, (double)(param1 + this.llIIlIIIlIlIlIIIllIlIlllllllllIllIlIlIIIlIlIllIllIIIllIIlllllIIllIlIIlIllllIlIllIlllI), (double)(param2 + 12.0F), IllIIIlIIIIllIIlIlIIIlllIIllllIllllllIlIlIlIIlllIlIlIllllIIlIlIIlIIIlIIIIlIIlIIIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.ah(), false, 16, null);
      lIIIIlIIllIIlIlIIlIllIIllIIIlIllIIllIIIlIlIllIlIlIIlIlIIlIIlIIlIlIlIllllIIIllIIlIIIll.b(lIIIIlIIllIIlIlIIlIllIIllIIIlIllIIllIIIlIlIllIlIlIIlIlIIlIIlIIlIlIlIllllIIIllIIlIIIll.IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII, subtitle, (double)(param1 + this.llIIlIIIlIlIlIIIllIlIlllllllllIllIlIlIIIlIlIllIllIIIllIIlllllIIllIlIIlIllllIlIllIlllI), (double)(param2 + 30.0F), IllIIIlIIIIllIIlIlIIIlllIIllllIllllllIlIlIlIIlllIlIlIllllIIlIlIIlIIIlIIIIlIIlIIIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.c(), false, 16, null);
      lllIIlIllIIIIIlIIIIlIllllllIIllIlIlIIlllllIIlIIlIIIIlIIllIIIlIlIIIllllIIIIlIlIIIIlIIl.a(param1 + this.llIIlIIIlIlIlIIIllIlIlllllllllIllIlIlIIIlIlIllIllIIIllIIlllllIIllIlIIlIllllIlIllIlllI, param2 + this.IllIlllIlIIlIlIllIlllIlIlIIIIIIIllllllIIIIIllIIIlIlIllllIlllIllIllllIllllIlllllIllIIl - 8.0F, param3 - this.llIIlIIIlIlIlIIIllIlIlllllllllIllIlIlIIIlIlIllIllIIIllIIlllllIIllIlIIlIllllIlIllIlllI * 2.0F, 1.0F,
         IllIIIlIIIIllIIlIlIIIlllIIllllIllllllIlIlIlIIlllIlIlIllllIIlIlIIlIIIlIIIIlIIlIIIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.A().a(0.6F), 0.5F);

      float button = 18.0F;
      float closeX = param1 + param3 - this.llIIlIIIlIlIlIIIllIlIlllllllllIllIlIlIIIlIlIllIllIIIllIIlllllIIllIlIIlIllllIlIllIlllI - button;
      float buttonY = param2 + 12.0F;
      boolean closeHover = guard == null
         ? param5 >= closeX && param5 <= closeX + button && param6 >= buttonY && param6 <= buttonY + button
         : param5 != closeX;
      lllIIlIllIIIIIlIIIIlIllllllIIllIlIlIIlllllIIlIIlIIIIlIIllIIIlIlIIIllllIIIIlIlIIIIlIIl.a(closeX, buttonY, button, button, closeHover ? IllIIIlIIIIllIIlIlIIIlllIIllllIllllllIlIlIlIIlllIlIlIllllIIlIlIIlIIIlIIIIlIIlIIIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.g() : IllIIIlIIIIllIIlIlIIIlllIIllllIllllllIlIlIlIIlllIlIlIllllIIlIlIIlIIIlIIIIlIIlIIIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.j(), 5.0F);
      lIIIIlIIllIIlIlIIlIllIIllIIIlIllIIllIIIlIlIllIlIlIIlIlIIlIIlIIlIlIlIllllIIIllIIlIIIll.e(lIIIIlIIllIIlIlIIlIllIIllIIIlIllIIllIIIlIlIllIlIlIIlIlIIlIIlIIlIlIlIllllIIIllIIlIIIll.IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll, "x", (double)(closeX + button / 2.0F), (double)(buttonY + button / 2.0F),
         IllIIIlIIIIllIIlIlIIIlllIIllllIllllllIlIlIlIIlllIlIlIllllIIlIlIIlIIIlIIIIlIIlIIIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.b(), false, 16, null);
      this.IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll = new float[]{closeX, buttonY, button, button};
      this.lIlIIllIIIIIIIIlIllIllIllIIIlIlllIlIlIllIlIIlllIllIIIllllllIlIlIIlIIIllIIIlIIlIIIIlll = null;
      if (this.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl != IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl) {
         float backWidth = 46.0F;
         float backX = closeX - 8.0F - backWidth;
         boolean backHover = guard == null
            ? param5 >= backX && param5 <= backX + backWidth && param6 >= buttonY && param6 <= buttonY + button
            : param5 != backX;
         lllIIlIllIIIIIlIIIIlIllllllIIllIlIlIIlllllIIlIIlIIIIlIIllIIIlIlIIIllllIIIIlIlIIIIlIIl.a(backX, buttonY, backWidth, button, backHover ? IllIIIlIIIIllIIlIlIIIlllIIllllIllllllIlIlIlIIlllIlIlIllllIIlIlIIlIIIlIIIIlIIlIIIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.g() : IllIIIlIIIIllIIlIlIIIlllIIllllIllllllIlIlIlIIlllIlIlIllllIIlIlIIlIIIlIIIIlIIlIIIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.j(), 5.0F);
         lIIIIlIIllIIlIlIIlIllIIllIIIlIllIIllIIIlIlIllIlIlIIlIlIIlIIlIIlIlIlIllllIIIllIIlIIIll.e(lIIIIlIIllIIlIlIIlIllIIllIIIlIllIIllIIIlIlIllIlIlIIlIlIIlIIlIIlIlIlIllllIIIllIIlIIIll.IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII, "‹ Back", (double)(backX + backWidth / 2.0F), (double)(buttonY + button / 2.0F),
            IllIIIlIIIIllIIlIlIIIlllIIllllIllllllIlIlIlIIlllIlIlIllllIIlIlIIlIIIlIIIIlIIlIIIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.b(), false, 16, null);
         this.lIlIIllIIIIIIIIlIllIllIllIIIlIlllIlIlIllIlIIlllIllIIIllllllIlIlIIlIIIllIIIlIIlIIIIlll = new float[]{backX, buttonY, backWidth, button};
      }

      String detail = null;
      Iterator<IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI> iterator = this.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.iterator();
      Intrinsics.checkNotNullExpressionValue(iterator, "iterator(...)");
      while (iterator.hasNext()) {
         Object element = iterator.next();
         Intrinsics.checkNotNullExpressionValue(element, "next(...)");
         IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI cell = (IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI)element;
         float cellX = cell.a();
         if (guard != null) {
            int comparison = param5 > cellX ? 1 : (param5 == cellX ? 0 : -1);
            detail = comparison + "/7 slots configured";
            break;
         }
         boolean hover = param5 >= cellX && param5 <= cell.a() + cell.c() && param6 >= cell.b() && param6 <= cell.b() + cell.d();
         if (hover) {
            detail = cell.h();
         }
         float x = cell.a() + 3.0F;
         float y = cell.b() + 3.0F;
         float width = cell.c() - 6.0F;
         float height = cell.d() - 6.0F;
         me.octo.client.utils.llIIIIlIIIllIIllIllIIllIlIIlIlIlllIlllIlIlIlIIlIlIIIIllllllIllIIIIlIllIllIIIlIIlIllll fill;
         if (cell.l()) {
            fill = IllIIIlIIIIllIIlIlIIIlllIIllllIllllllIlIlIlIIlllIlIlIllllIIlIlIIlIIIlIIIIlIIlIIIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.e().a(0.7F);
         } else if (cell.j()) {
            fill = IllIIIlIIIIllIIlIlIIIlllIIllllIllllllIlIlIlIIlllIlIlIllllIIlIlIIlIIIlIIIIlIIlIIIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.h().a(0.9F);
         } else {
            fill = hover ? IllIIIlIIIIllIIlIlIIIlllIIllllIllllllIlIlIlIIlllIlIlIllllIIlIlIIlIIIlIIIIlIIlIIIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.g() : IllIIIlIIIIllIIlIlIIIlllIIllllIllllllIlIlIlIIlllIlIlIllllIIlIlIIlIIIlIIIIlIIlIIIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.j().a(0.55F);
         }
         lllIIlIllIIIIIlIIIIlIllllllIIllIlIlIIlllllIIlIIlIIIIlIIllIIIlIlIIIllllIIIIlIlIIIIlIIl.a(x, y, width, height, fill, 8.0F);
         lllIIlIllIIIIIlIIIIlIllllllIIllIlIlIIlllllIIlIIlIIIIlIIllIIIlIlIIIllllIIIIlIlIIIIlIIl.a(x, y, width, height, 1.0F,
            cell.l() ? IllIIIlIIIIllIIlIlIIIlllIIllllIllllllIlIlIlIIlllIlIlIllllIIlIlIIlIIIlIIIIlIIlIIIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.y().a(0.2F) : (cell.j() || hover ? IllIIIlIIIIllIIlIlIIIlllIIllllIllllllIlIlIlIIlllIlIlIllllIIlIlIIlIIIlIIIIlIIlIIIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.ah().a(0.65F) : IllIIIlIIIIllIIlIlIIIlllIIllllIllllllIlIlIlIIlllIlIlIllllIIlIlIIlIIIlIIIIlIIlIIIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.y().a(0.3F)), 8.0F);
         if (cell.l()) {
            lIIIIlIIllIIlIlIIlIllIIllIIIlIllIIllIIIlIlIllIlIlIIlIlIIlIIlIIlIlIlIllllIIIllIIlIIIll.e(lIIIIlIIllIIlIlIIlIllIIllIIIlIllIIllIIIlIlIllIlIlIIlIlIIlIIlIIlIlIlIllllIIIllIIlIIIll.IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll, "OFF", (double)(cell.a() + cell.c() / 2.0F), (double)(cell.b() + cell.d() / 2.0F),
               IllIIIlIIIIllIIlIlIIIlllIIllllIllllllIlIlIlIIlllIlIlIllllIIlIlIIlIIIlIIIIlIIlIIIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.c().a(0.8F), false, 16, null);
         }
         if (cell.k() && cell.i() == null && !cell.l()) {
            float size = this.IIllIlIIIIlIllllllllllIlIIllIIIIllIlIllIlllIIlIIlIIIIIlIlIIlIlIIlIllIllIIIIIllllIlIIl * 0.7F;
            float iconX = cell.a() + cell.c() / 2.0F - size / 2.0F;
            float iconY = cell.f() + (this.IIllIlIIIIlIllllllllllIlIIllIIIIllIlIllIlllIIlIIlIIIIIlIlIIlIlIIlIllIllIIIIIllllIlIIl - size) / 2.0F;
            lllIIlIllIIIIIlIIIIlIllllllIIllIlIlIIlllllIIlIIlIIIIlIIllIIIlIlIIIllllIIIIlIlIIIIlIIl.a(iconX, iconY, size, size, IllIIIlIIIIllIIlIlIIIlllIIllllIllllllIlIlIlIIlllIlIlIllllIIlIlIIlIIIlIIIIlIIlIIIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.e().a(0.85F), 5.0F);
            lllIIlIllIIIIIlIIIIlIllllllIIllIlIlIIlllllIIlIIlIIIIlIIllIIIlIlIIIllllIIIIlIlIIIIlIIl.a(iconX, iconY, size, size, 1.0F, IllIIIlIIIIllIIlIlIIIlllIIllllIllllllIlIlIlIIlllIlIlIllllIIlIlIIlIIIlIIIIlIIlIIIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.y().a(0.4F), 5.0F);
            lllIIlIllIIIIIlIIIIlIllllllIIllIlIlIIlllllIIlIIlIIIIlIIllIIIlIlIIIllllIIIIlIlIIIIlIIl.a(iconX + 4.0F, iconY + size - 7.0F, size - 8.0F, 3.0F, IllIIIlIIIIllIIlIlIIIlllIIllllIllllllIlIlIlIIlllIlIlIllllIIlIlIIlIIIlIIIIlIIlIIIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.A().a(0.7F), 1.0F);
         }
         if (cell.g() != null && !cell.l()) {
            lIIIIlIIllIIlIlIIlIllIIllIIIlIllIIllIIIlIlIllIlIlIIlIlIIlIIlIIlIlIlIllllIIIllIIlIIIll.c(lIIIIlIIllIIlIlIIlIllIIllIIIlIllIIllIIIlIlIllIlIlIIlIlIIlIIlIIlIlIlIllllIIIllIIlIIIll.lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI, cell.g(), (double)(cell.a() + cell.c() / 2.0F), (double)(cell.b() + cell.d() - 12.0F),
               hover || cell.j() ? IllIIIlIIIIllIIlIlIIIlllIIllllIllllllIlIlIlIIlllIlIlIllllIIlIlIIlIIIlIIIIlIIlIIIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.a() : IllIIIlIIIIllIIlIlIIIlllIIllllIllllllIlIlIlIIlllIlIlIllllIIlIlIIlIIIlIIIIlIIlIIIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.c(), false, 16, null);
         }
      }

      String footer = detail;
      if (footer == null) {
         int page = this.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl.ordinal() + 1;
         if (guard != null || page == 1) {
            int configured = guard == null ? IlIIIIlIlIllllllIIIlIllIIlllIllllIIIIlIIIIllIlIlIIIlIIIIllIIlIIllIlIlIllllllIlIllIIlI.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.b().size() : page;
            footer = configured + "/7 slots configured";
         } else {
            footer = "";
         }
      }
      if (!footer.isEmpty()) {
         lIIIIlIIllIIlIlIIlIllIIllIIIlIllIIllIIIlIlIllIlIlIIlIlIIlIIlIIlIlIlIllllIIIllIIlIIIll.b(lIIIIlIIllIIlIlIIlIllIIllIIIlIllIIllIIIlIlIllIlIlIIlIlIIlIIlIIlIlIlIllllIIIllIIlIIIll.IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII, footer, (double)(param1 + this.llIIlIIIlIlIlIIIllIlIlllllllllIllIlIlIIIlIlIllIllIIIllIIlllllIIllIlIIlIllllIlIllIlllI), (double)(param2 + param4 - 19.0F),
            detail != null && guard == null ? IllIIIlIIIIllIIlIlIIIlllIIllllIllllllIlIlIlIIlllIlIlIllllIIlIlIIlIIIlIIIIlIIlIIIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.a() : IllIIIlIIIIllIIlIlIIIlllIIllllIllllllIlIlIlIIlllIlIlIllllIIlIlIIlIIIlIIIIlIIlIIIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.c(), false, 16, null);
      }
   }

   private final String a(String param1, int param2) {
      me.octo.client.utils.lllIlIIllIlIIIIIllllIllIlllllIlIIIIIIlIlIllIIlIIlllIllIlllllIIIIIIlIIIIIlIllllIlllIll[] var3 = me.octo.client.IIlIIIIllllllIIlIIIIIIlIllIlllIllIllIlIIllIIlIllIlIIIlIIlIllllllllIIllIllIllIIllIlllI.s();
      if (var3 != null) { return param1; }
      if (param1.length() <= param2) { return param1; }
      return kotlin.text.StringsKt.take(param1, param2 - 1) + "…";
   }

   private final void a(GuiGraphicsExtractor var1, ItemStack var2, float var3, float var4, float var5) {
      var1.pose().pushMatrix();
      var1.pose().translate(var3, var4);
      var1.pose().scale(var5, var5);
      var1.item(var2, 0, 0);
      var1.pose().popMatrix();
   }

   @Override
   public void a(int var1, int var2) {
   }

   @Override
   public boolean a(double param1, double param3, int param5) {
      lllIlIIllIlIIIIIllllIllIlllllIlIIIIIIlIlIllIIlIIlllIllIlllllIIIIIIlIIIIIlIllllIlllIll[] guard = IIlIIIIllllllIIlIIIIIIlIllIlllIllIllIlIIllIIlIllIlIIIlIIlIllllllllIIllIllIllIIllIlllI.s();
      float x = (float)param1;
      float y = (float)param3;
      if (param5 == 0) {
         float[] close = this.IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll;
         if (close != null) {
            boolean hit = this.a(x, y, close);
            if (guard != null) {
               return hit;
            }
            if (hit) {
               this.i();
               Minecraft.getInstance().setScreen(null);
               return true;
            }
         }
         float[] back = this.lIlIIllIIIIIIIIlIllIllIllIIIlIlllIlIlIllIlIIlllIllIIIllllllIlIlIIlIIIllIIIlIIlIIIIlll;
         if (back != null) {
            boolean hit = this.a(x, y, back);
            if (guard != null) {
               return hit;
            }
            if (hit) {
               this.i();
               this.j();
               return true;
            }
         }
      }

      Iterator<IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI> iterator = this.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.iterator();
      Intrinsics.checkNotNullExpressionValue(iterator, "iterator(...)");
      while (iterator.hasNext()) {
         Object element = iterator.next();
         Intrinsics.checkNotNullExpressionValue(element, "next(...)");
         IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI cell = (IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI)element;
         float left = cell.a();
         if (guard != null) {
            // Offsets 213, 287 and 294 feed the button back into the comparison.
            int comparison = x > left ? 1 : (x == left ? 0 : -1);
            while (comparison <= 0) {
               comparison = param5;
            }
            continue;
         }
         if (x >= left && x <= cell.a() + cell.c() && y >= cell.b() && y <= cell.b() + cell.d()) {
            if (param5 == 1) {
               Function0<Unit> right = cell.m();
               if (right != null) {
                  right.invoke();
                  this.i();
               }
            } else if (param5 == 0) {
               cell.n().invoke();
               this.i();
            }
            return true;
         }
      }

      float[] panel = this.IlIIlllIllIIlIlllIlIIlIIlIIIlllIIIllIlIllllllIlllIIIIIIlIlIIIIllIIlllIIlIlIIIIlllllII;
      if (panel != null) {
         boolean inside = this.a(x, y, panel);
         if (guard != null) {
            return inside;
         }
         if (!inside) {
            Minecraft.getInstance().setScreen(null);
         }
      }
      return true;
   }

   private final boolean a(float param1, float param2, float[] param3) {
      lllIlIIllIlIIIIIllllIllIlllllIlIIIIIIlIlIllIIlIIlllIllIlllllIIIIIIlIIIIIlIllllIlllIll[] guard = IIlIIIIllllllIIlIIIIIIlIllIlllIllIllIlIIllIIlIllIlIIIlIIlIllllllllIIllIllIllIIllIlllI.s();
      float left = param3[0];
      if (guard != null) {
         return param1 != left;
      }
      return param1 >= left && param1 <= param3[0] + param3[2]
         && param2 >= param3[1] && param2 <= param3[1] + param3[3];
   }

   private final void i() {
      String var2;
      try {
         var2 = lllllIllIIlIlIlIllIlIIlllIlIlIllIlIlIlIIIIlllllIllllIIllIllIllIlllIlIIIlIlIlllIIlllll.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl
            .c()
            .D();
      } catch (Throwable var6) {
         short var10000 = 6335;
         short var10001 = -7679;
         var2 = "Vanilla";
      }

      float var3;
      try {
         var3 = lllllIllIIlIlIlIllIlIIlllIlIlIllIlIlIlIIIIlllllIllllIIllIllIllIlllIlIIIlIlIlllIIlllll.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl
            .d()
            .n();
      } catch (Throwable var5) {
         var3 = 0.6F;
      }

      IIllIlllIllIIlIIIIlIllIIlIlIIlIIlllllIlIlIllIIIllIIIIIIllllllllIIlIIllIIllIIllIlllIll.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl
         .a(var2, var3);
   }

   private final void j() {
      lllIlIIllIlIIIIIllllIllIlllllIlIIIIIIlIlIllIIlIIlllIllIlllllIIIIIIlIIIIIlIllllIlllIll[] guard = IIlIIIIllllllIIlIIIIIIlIllIlllIllIllIlIIllIIlIllIlIIIlIIlIllllllllIIllIllIllIIllIlllI.s();
      IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll page = this.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl;
      if (guard == null) {
         switch (page.ordinal()) {
            case 0:
            case 1:
               page = IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl;
               break;
            case 2:
               page = IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII;
               break;
            default:
               throw new NoWhenBranchMatchedException();
         }
      }
      this.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl = page;
   }

   @Override
   public boolean a(int param1, int param2, int param3) {
      lllIlIIllIlIIIIIllllIllIlllllIlIIIIIIlIlIllIIlIIlllIllIlllllIIIIIIlIIIIIlIllllIlllIll[] guard = IIlIIIIllllllIIlIIIIIIlIllIlllIllIllIlIIllIIlIllIlIIIlIIlIllllllllIIllIllIllIIllIlllI.s();
      if (guard != null) {
         return (param1 & 1) != 0;
      }
      if (param1 != 256) {
         return super.a(param1, param2, param3);
      }
      if (this.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl == IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl) {
         Minecraft.getInstance().setScreen(null);
      } else {
         this.j();
      }
      return true;
   }

   private static final Unit a(
      IIlIlIlllIlIlIlllIlIIIlIlIlIIIIlIIIllIIIIIlllIIIlIlIlIlIlllIlIllIIlIIIlIlIIIIlIllIIlI var0,
      float var1,
      float var2,
      float var3,
      float var4,
      float var5,
      int var6,
      int var7
   ) {
      lllIIlIllIIIIIlIIIIlIllllllIIllIlIlIIlllllIIlIIlIIIIlIIllIIIlIlIIIllllIIIIlIlIIIIlIIl.a(
         0.0F,
         0.0F,
         var0.a().getWindow().getWidth(),
         var0.a().getWindow().getHeight(),
         IllIIIlIIIIllIIlIlIIIlllIIllllIllllllIlIlIlIIlllIlIlIllllIIlIlIIlIIIlIIIIlIIlIIIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl
            .e()
            .a(0.65F),
         0.0F
      );
      lllIIlIllIIIIIlIIIIlIllllllIIllIlIlIIlllllIIlIIlIIIIlIIllIIIlIlIIIllllIIIIlIlIIIIlIIl.g();
      lllIIlIllIIIIIlIIIIlIllllllIIllIlIlIIlllllIIlIIlIIIIlIIllIIIlIlIIIllllIIIIlIlIIIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl
         .a(var1, var1);
      var0.a(var2, var3, var4, var5, var6, var7);
      lllIIlIllIIIIIlIIIIlIllllllIIllIlIlIIlllllIIlIIlIIIIlIIllIIIlIlIIIllllIIIIlIlIIIIlIIl.h();
      return Unit.INSTANCE;
   }

   private static final void a(
      IIlIlIlllIlIlIlllIlIIIlIlIlIIIIlIIIllIIIIIlllIIIlIlIlIlIlllIlIllIIlIIIlIlIIIIlIllIIlI var0,
      float var1,
      float var2,
      int var3,
      int var4,
      String var5,
      String var6,
      ItemStack var7,
      boolean var8,
      boolean var9,
      boolean var10,
      Function0<Unit> var11,
      Function0<Unit> var12
   ) {
      float var13 = var0.e();
      float var14 = var1 + var3 * var13;
      float var15 = var2 + var4 * var0.lIIlIlIlIllIlIIIlllIllllIllIIlllllIlIlIIlIIlIIlIIlllIlllIIllIIlllIIIIIlIIIIIlIlllllIl;
      float var16 = var14 + var13 / 2.0F - var0.IIllIlIIIIlIllllllllllIlIIllIIIIllIlIllIlllIIlIIlIIIIIlIlIIlIlIIlIllIllIIIIIllllIlIIl / 2.0F;

      float var10000;
      label17: {
         try {
            if (var5 != null) {
               var10000 = var15 + 6.0F;
               break label17;
            }
         } catch (NoWhenBranchMatchedException var18) {
            throw (RuntimeException)a(var18);
         }

         var10000 = var15
            + (
                  var0.lIIlIlIlIllIlIIIlllIllllIllIIlllllIlIlIIlIIlIIlIIlllIlllIIllIIlllIIIIIlIIIIIlIlllllIl
                     - var0.IIllIlIIIIlIllllllllllIlIIllIIIIllIlIllIlllIIlIIlIIIIIlIlIIlIlIIlIllIllIIIIIllllIlIIl
               )
               / 2.0F
            - 1.0F;
      }

      float var17 = var10000;
      var0.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI
         .add(
            new IIlIlIlllIlIlIlllIlIIIlIlIlIIIIlIIIllIIIIIlllIIIlIlIlIlIlllIlIllIIlIIIlIlIIIIlIllIIlI.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI(
               var14,
               var15,
               var13,
               var0.lIIlIlIlIllIlIIIlllIllllIllIIlllllIlIlIIlIIlIIlIIlllIlllIIllIIlllIIIIIlIIIIIlIlllllIl,
               var16,
               var17,
               var5,
               var6,
               var7,
               var8,
               var9,
               var10,
               var11,
               var12
            )
         );
   }

   static void a(
      IIlIlIlllIlIlIlllIlIIIlIlIlIIIIlIIIllIIIIIlllIIIlIlIlIlIlllIlIllIIlIIIlIlIIIIlIllIIlI var0,
      float var1,
      float var2,
      int var3,
      int var4,
      String var5,
      String var6,
      ItemStack var7,
      boolean var8,
      boolean var9,
      boolean var10,
      Function0<Unit> var11,
      Function0<Unit> var12,
      int var13,
      Object var14
   ) {
      lllIlIIllIlIIIIIllllIllIlllllIlIIIIIIlIlIllIIlIIlllIllIlllllIIIIIIlIIIIIlIllllIlllIll[] guard = IIlIIIIllllllIIlIIIIIIlIllIlllIllIllIlIIllIIlIllIlIIIlIIlIllllllllIIllIllIllIIllIlllI.s();
      int defaults = var13 & 1024;
      if (guard == null) {
         if (defaults != 0) {
            var10 = false;
         }
         defaults = var13 & 2048;
      }
      if (defaults != 0) {
         var11 = null;
      }
      a(var0, var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, var12);
   }

   private static final Unit b(int var0) {
      IlIIIIlIlIllllllIIIlIllIIlllIllllIIIIlIIIIllIlIlIIIlIIIIllIIlIIllIlIlIllllllIlIllIIlI.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl
         .c(var0);
      return Unit.INSTANCE;
   }

   private static final Unit a(IIlIlIlllIlIlIlllIlIIIlIlIlIIIIlIIIllIIIIIlllIIIlIlIlIlIlllIlIllIIlIIIlIlIIIIlIllIIlI var0, int var1) {
      var0.lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI = var1;
      var0.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl = IIlIlIlllIlIlIlllIlIIIlIlIlIIIIlIIIllIIIIIlllIIIlIlIlIlIlllIlIllIIlIIIlIlIIIIlIllIIlI.IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII;
      return Unit.INSTANCE;
   }

   private static final Unit a(
      IIlIlIlllIlIlIlllIlIIIlIlIlIIIIlIIIllIIIIIlllIIIlIlIlIlIlllIlIllIIlIIIlIlIIIIlIllIIlI var0,
      me.octo.client.IIllllIlIIIllllIlIIlIIIIIIlIlIlIIIIllIIIIllllIllIIIlllIllIlIIlllIlIIlIIllIIIIIlllllIl.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll var1
   ) {
      var0.IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII = var1;
      var0.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl = IIlIlIlllIlIlIlllIlIIIlIlIlIIIIlIIIllIIIIIlllIIIlIlIlIlIlllIlIllIIlIIIlIlIIIIlIllIIlI.IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl;
      return Unit.INSTANCE;
   }

   private static final Unit a(
      boolean param0,
      IIlIlIlllIlIlIlllIlIIIlIlIlIIIIlIIIllIIIIIlllIIIlIlIlIlIlllIlIllIIlIIIlIlIIIIlIllIIlI param1,
      me.octo.client.IIllllIlIIIllllIlIIlIIIIIIlIlIlIIIIllIIIIllllIllIIIlllIllIlIIlllIlIIlIIllIIIIIlllllIl.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI param2
   ) {
      me.octo.client.utils.lllIlIIllIlIIIIIllllIllIlllllIlIIIIIIlIlIllIIlIIlllIllIlllllIIIIIIlIIIIIlIllllIlllIll[] var3 = me.octo.client.IIlIIIIllllllIIlIIIIIIlIllIlllIllIllIlIIllIIlIllIlIIIlIIlIllllllllIIllIllIllIIllIlllI.s();
      IlIIIIlIlIllllllIIIlIllIIlllIllllIIIIlIIIIllIlIlIIIlIIIIllIIlIIllIlIlIllllllIlIllIIlI.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.a(param1.lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI, var3 == null && param0 ? null : param2.a());
      param1.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl = IIlIlIlllIlIlIlllIlIIIlIlIlIIIIlIIIllIIIIIlllIIIlIlIlIlIlllIlIllIIlIIIlIlIIIIlIllIIlI.IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl;
      return Unit.INSTANCE;
   }

   private static NoWhenBranchMatchedException a(NoWhenBranchMatchedException var0) {
      return var0;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static {
      char[] var20 = null; // PX-FIX
   pxClinit: {
      String[] var5 = new String[24];
      int var3 = 0;
      String var2 = ";È¿Ñ 00E!zh\u0087\u001c\u0012\u0082\u0006⁵Á\u007f\u0019Ó²\t;î1\u0004,ã\u009dC\u0013\u0019_Ä⇐ø¯é§~\"Eú\u0083¯*i¥\u008fÿÖ\u0003\u001bk@\u0089\u008c\u00051GWiæ\u0003FZ¥\u0005_8⇐g¯\u00055õ¸Þ#\u001eg\u209eeB±\u0099¯æ¸69þZ\u0094\u0090gv<Ðêâð\u0000ç\u001e\u0083ß¡Q<%üÖ↤º! ru\t\\d\u0095¾@í<t¸÷_\u00ad\u00883ú\u0080%\u0088Í \u0001~\u000e2·|G%\u0007pÜqÛ´ä\r\u0015¬₻\u001cæ\u009a\u000bBjÍýuî7\u0083g:ü\u00853üo\u001b£\u009cjóy\u009fyRa8\u0000ËS\u0004\u0012Íà¯\u0002\u0098½¤N<Òó¦\u0006$Ä_i\u001cC\u0006¢4\u0089Ãóu\r\u008b\u00adÝYFÔñèö\u0082¹ÀB5xâ!\u0085ö\u009e!OÄKÓ[ÉN\u008bÙiýöC\u001fcÀ\u0088\u0095×U\u0085\u001dÖ\u001dó\u00adåQ\u000eÑ¨8Â\u009fl{¤8\u0016\u001fîÝXøÍ´\rÏ\u009fU\u001fW\u001cÓñ²¡1¤S\u0007ÄQt¸\u001d\"\u0005\t4\u0098ÐÊ\u0010:\u001axã\u0013V\u001d\u00ade¨i\u009b&Ë7VÒ\u0099\u008b\u0004\"ô\u009e\u0093\u0006\u0013Î¹(Àk";
      int var4 = ";È¿Ñ 00E!zh\u0087\u001c\u0012\u0082\u0006⁵Á\u007f\u0019Ó²\t;î1\u0004,ã\u009dC\u0013\u0019_Ä⇐ø¯é§~\"Eú\u0083¯*i¥\u008fÿÖ\u0003\u001bk@\u0089\u008c\u00051GWiæ\u0003FZ¥\u0005_8⇐g¯\u00055õ¸Þ#\u001eg\u209eeB±\u0099¯æ¸69þZ\u0094\u0090gv<Ðêâð\u0000ç\u001e\u0083ß¡Q<%üÖ↤º! ru\t\\d\u0095¾@í<t¸÷_\u00ad\u00883ú\u0080%\u0088Í \u0001~\u000e2·|G%\u0007pÜqÛ´ä\r\u0015¬₻\u001cæ\u009a\u000bBjÍýuî7\u0083g:ü\u00853üo\u001b£\u009cjóy\u009fyRa8\u0000ËS\u0004\u0012Íà¯\u0002\u0098½¤N<Òó¦\u0006$Ä_i\u001cC\u0006¢4\u0089Ãóu\r\u008b\u00adÝYFÔñèö\u0082¹ÀB5xâ!\u0085ö\u009e!OÄKÓ[ÉN\u008bÙiýöC\u001fcÀ\u0088\u0095×U\u0085\u001dÖ\u001dó\u00adåQ\u000eÑ¨8Â\u009fl{¤8\u0016\u001fîÝXøÍ´\rÏ\u009fU\u001fW\u001cÓñ²¡1¤S\u0007ÄQt¸\u001d\"\u0005\t4\u0098ÐÊ\u0010:\u001axã\u0013V\u001d\u00ade¨i\u009b&Ë7VÒ\u0099\u008b\u0004\"ô\u009e\u0093\u0006\u0013Î¹(Àk"
         .length();
      char var1 = 15;
      int var8 = -1;

      label52:
      while (true) {
         byte var10000 = 96;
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
                     case 0 -> 93;
                     case 1 -> 33;
                     case 2 -> 74;
                     case 3 -> 44;
                     case 4 -> 112;
                     case 5 -> 94;
                     default -> 121;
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
                     e = var5;
                     f = new String[24];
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

                  var2 = "9ì¬h4h@\u0004}·qDGÜp&¯ÿuý\t<\u009a$çË\u0095\u000b8Ï";
                  var4 = "9ì¬h4h@\u0004}·qDGÜp&¯ÿuý\t<\u009a$çË\u0095\u000b8Ï".length();
                  var1 = 20;
                  var8 = -1;
            }

            var10000 = 62;
            var10001 = var2.substring(++var8, var8 + var1);
            var10002 = 0;
         }
      }
   }
}

   private static String b(int var0, int var1) {
      int var2 = (var0 ^ 6325) & 65535;
      if (f[var2] == null) {
         char[] var3 = e[var2].toCharArray();

         short var4 = switch (var3[0] & 0xFF) {
            case 0 -> 117;
            case 1 -> 184;
            case 2 -> 103;
            case 3 -> 34;
            case 4 -> 0;
            case 5 -> 91;
            case 6 -> 206;
            case 7 -> 210;
            case 8 -> 224;
            case 9 -> 166;
            case 10 -> 41;
            case 11 -> 227;
            case 12 -> 222;
            case 13 -> 183;
            case 14 -> 213;
            case 15 -> 6;
            case 16 -> 3;
            case 17 -> 63;
            case 18 -> 152;
            case 19 -> 45;
            case 20 -> 24;
            case 21 -> 57;
            case 22 -> 11;
            case 23 -> 250;
            case 24 -> 191;
            case 25 -> 242;
            case 26 -> 128;
            case 27 -> 90;
            case 28 -> 1;
            case 29 -> 56;
            case 30 -> 176;
            case 31 -> 148;
            case 32 -> 139;
            case 33 -> 143;
            case 34 -> 124;
            case 35 -> 122;
            case 36 -> 237;
            case 37 -> 196;
            case 38 -> 88;
            case 39 -> 219;
            case 40 -> 15;
            case 41 -> 127;
            case 42 -> 140;
            case 43 -> 241;
            case 44 -> 94;
            case 45 -> 37;
            case 46 -> 119;
            case 47 -> 145;
            case 48 -> 125;
            case 49 -> 80;
            case 50 -> 52;
            case 51 -> 27;
            case 52 -> 73;
            case 53 -> 51;
            case 54 -> 141;
            case 55 -> 44;
            case 56 -> 33;
            case 57 -> 168;
            case 58 -> 22;
            case 59 -> 243;
            case 60 -> 215;
            case 61 -> 92;
            case 62 -> 144;
            case 63 -> 82;
            case 64 -> 189;
            case 65 -> 21;
            case 66 -> 40;
            case 67 -> 201;
            case 68 -> 19;
            case 69 -> 50;
            case 70 -> 202;
            case 71 -> 162;
            case 72 -> 205;
            case 73 -> 74;
            case 74 -> 177;
            case 75 -> 134;
            case 76 -> 175;
            case 77 -> 230;
            case 78 -> 47;
            case 79 -> 161;
            case 80 -> 223;
            case 81 -> 65;
            case 82 -> 150;
            case 83 -> 83;
            case 84 -> 113;
            case 85 -> 85;
            case 86 -> 179;
            case 87 -> 115;
            case 88 -> 12;
            case 89 -> 197;
            case 90 -> 123;
            case 91 -> 252;
            case 92 -> 8;
            case 93 -> 87;
            case 94 -> 170;
            case 95 -> 71;
            case 96 -> 29;
            case 97 -> 38;
            case 98 -> 121;
            case 99 -> 48;
            case 100 -> 209;
            case 101 -> 169;
            case 102 -> 233;
            case 103 -> 39;
            case 104 -> 218;
            case 105 -> 154;
            case 106 -> 99;
            case 107 -> 254;
            case 108 -> 187;
            case 109 -> 98;
            case 110 -> 110;
            case 111 -> 53;
            case 112 -> 25;
            case 113 -> 18;
            case 114 -> 89;
            case 115 -> 20;
            case 116 -> 112;
            case 117 -> 193;
            case 118 -> 120;
            case 119 -> 178;
            case 120 -> 146;
            case 121 -> 67;
            case 122 -> 32;
            case 123 -> 66;
            case 124 -> 173;
            case 125 -> 79;
            case 126 -> 81;
            case 127 -> 156;
            case 128 -> 14;
            case 129 -> 216;
            case 130 -> 5;
            case 131 -> 195;
            case 132 -> 96;
            case 133 -> 251;
            case 134 -> 132;
            case 135 -> 159;
            case 136 -> 235;
            case 137 -> 160;
            case 138 -> 217;
            case 139 -> 133;
            case 140 -> 116;
            case 141 -> 240;
            case 142 -> 172;
            case 143 -> 55;
            case 144 -> 149;
            case 145 -> 16;
            case 146 -> 212;
            case 147 -> 130;
            case 148 -> 60;
            case 149 -> 129;
            case 150 -> 108;
            case 151 -> 76;
            case 152 -> 59;
            case 153 -> 225;
            case 154 -> 228;
            case 155 -> 244;
            case 156 -> 75;
            case 157 -> 97;
            case 158 -> 36;
            case 159 -> 142;
            case 160 -> 10;
            case 161 -> 28;
            case 162 -> 68;
            case 163 -> 136;
            case 164 -> 78;
            case 165 -> 95;
            case 166 -> 155;
            case 167 -> 105;
            case 168 -> 255;
            case 169 -> 253;
            case 170 -> 54;
            case 171 -> 9;
            case 172 -> 137;
            case 173 -> 46;
            case 174 -> 4;
            case 175 -> 232;
            case 176 -> 138;
            case 177 -> 181;
            case 178 -> 131;
            case 179 -> 114;
            case 180 -> 188;
            case 181 -> 84;
            case 182 -> 109;
            case 183 -> 23;
            case 184 -> 167;
            case 185 -> 49;
            case 186 -> 231;
            case 187 -> 200;
            case 188 -> 190;
            case 189 -> 236;
            case 190 -> 226;
            case 191 -> 104;
            case 192 -> 153;
            case 193 -> 239;
            case 194 -> 249;
            case 195 -> 43;
            case 196 -> 220;
            case 197 -> 30;
            case 198 -> 247;
            case 199 -> 180;
            case 200 -> 158;
            case 201 -> 86;
            case 202 -> 13;
            case 203 -> 245;
            case 204 -> 62;
            case 205 -> 64;
            case 206 -> 157;
            case 207 -> 61;
            case 208 -> 204;
            case 209 -> 198;
            case 210 -> 182;
            case 211 -> 111;
            case 212 -> 174;
            case 213 -> 208;
            case 214 -> 234;
            case 215 -> 93;
            case 216 -> 171;
            case 217 -> 221;
            case 218 -> 165;
            case 219 -> 26;
            case 220 -> 107;
            case 221 -> 211;
            case 222 -> 185;
            case 223 -> 151;
            case 224 -> 58;
            case 225 -> 194;
            case 226 -> 17;
            case 227 -> 186;
            case 228 -> 207;
            case 229 -> 163;
            case 230 -> 106;
            case 231 -> 135;
            case 232 -> 126;
            case 233 -> 147;
            case 234 -> 246;
            case 235 -> 248;
            case 236 -> 118;
            case 237 -> 31;
            case 238 -> 42;
            case 239 -> 70;
            case 240 -> 192;
            case 241 -> 35;
            case 242 -> 164;
            case 243 -> 100;
            case 244 -> 69;
            case 245 -> 238;
            case 246 -> 77;
            case 247 -> 101;
            case 248 -> 2;
            case 249 -> 229;
            case 250 -> 7;
            case 251 -> 199;
            case 252 -> 72;
            case 253 -> 203;
            case 254 -> 102;
            default -> 214;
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

         f[var2] = new String(var3).intern();
      }

      return f[var2];
   }

   private static enum IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll {
      IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl,
      lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII,
      IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl;
      private static IIlIlIlllIlIlIlllIlIIIlIlIlIIIIlIIIllIIIIIlllIIIlIlIlIlIlllIlIllIIlIIIlIlIIIIlIllIIlI.IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll[] lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI = { IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl, lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII, IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl };

      public static IIlIlIlllIlIlIlllIlIIIlIlIlIIIIlIIIllIIIIIlllIIIlIlIlIlIlllIlIllIIlIIIlIlIIIIlIllIIlI.IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll[] a() {
         return (IIlIlIlllIlIlIlllIlIIIlIlIlIIIIlIIIllIIIIIlllIIIlIlIlIlIlllIlIllIIlIIIlIlIIIIlIllIIlI.IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll[])lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI.clone();
      }

      public static IIlIlIlllIlIlIlllIlIIIlIlIlIIIIlIIIllIIIIIlllIIIlIlIlIlIlllIlIllIIlIIIlIlIIIIlIllIIlI.IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll a(
         String var0
      ) {
         return Enum.valueOf(
            IIlIlIlllIlIlIlllIlIIIlIlIlIIIIlIIIllIIIIIlllIIIlIlIlIlIlllIlIllIIlIIIlIlIIIIlIllIIlI.IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll.class,
            var0
         );
      }

      @NotNull
      public static EnumEntries<IIlIlIlllIlIlIlllIlIIIlIlIlIIIIlIIIllIIIIIlllIIIlIlIlIlIlllIlIllIIlIIIlIlIIIIlIllIIlI.IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll> b() {
         return IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII;
      }

      // $VF: Irreducible bytecode was duplicated to produce valid code
      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      private static final EnumEntries<IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll> IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII = kotlin.enums.EnumEntriesKt.enumEntries(lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI);
   

  // PX-FIX synth restored from jar bytecode

  // PX-FIX synth restored from jar bytecode: anewarray + getstatic*/aastore
  public static final me.octo.client.IIlIlIlllIlIlIlllIlIIIlIlIlIIIIlIIIllIIIIIlllIIIlIlIlIlIlllIlIllIIlIIIlIlIIIIlIllIIlI.IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll[] c() { return new me.octo.client.IIlIlIlllIlIlIlllIlIIIlIlIlIIIIlIIIllIIIIIlllIIIlIlIlIlIlllIlIllIIlIIIlIlIIIIlIllIIlI.IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll[] { IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl, lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII, IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl }; }
}

   private static final class IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI {
      // PX-FIX RC4-312: masked default-arg constructor restored from jar bytecode (descriptor (FFFFFFLjava/lang/String;Ljava/lang/String;Lnet/minecraft/world/item/ItemStack;ZZZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;ILkotlin/jvm/internal/DefaultConstructorMarker;)V)
      public IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI(float p1, float p2, float p3, float p4, float p5, float p6, java.lang.String p7, java.lang.String p8, net.minecraft.world.item.ItemStack p9, boolean p10, boolean p11, boolean p12, kotlin.jvm.functions.Function0 p13, kotlin.jvm.functions.Function0 p14, int mask, kotlin.jvm.internal.DefaultConstructorMarker marker) {
      if ((mask & 2048) != 0) { p12 = false; }
      if ((mask & 4096) != 0) { p13 = null; }
      this(p1, p2, p3, p4, p5, p6, p7, p8, p9, p10, p11, p12, p13, p14);
      }
      private final float IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl;
      private final float lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII;
      private final float IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl;
      private final float lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI;
      private final float IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII;
      private final float IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI;
      @Nullable
      private final String IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll;
      @NotNull
      private final String lIlIIllIIIIIIIIlIllIllIllIIIlIlllIlIlIllIlIIlllIllIIIllllllIlIlIIlIIIllIIIlIIlIIIIlll;
      @Nullable
      private final ItemStack IlIIlllIllIIlIlllIlIIlIIlIIIlllIIIllIlIllllllIlllIIIIIIlIlIIIIllIIlllIIlIlIIIIlllllII;
      private final boolean llIllIllIllllllIllIlIIIlIllIIlIlIllIllIllIIIllIIlIlIIIllllllllIllIlllllIlIIlIlIlllllI;
      private final boolean lIIIIIIlllIlllllIlllIllIIIlIlllIllIlIllIIIlllIlIllIlIllllllIIlIIlIlllIIIlIIIlIIlIlIIl;
      private final boolean lllIlIIIIIllIIIIlllIlllIIIlllIllllIIIlIIlIlIIlllIIIIIlIllIlIlIlllIlIIlllIIlIlIIlllIlI;
      @Nullable
      private final Function0<Unit> lIIlIlIlIllIlIIIlllIllllIllIIlllllIlIlIIlIIlIIlIIlllIlllIIllIIlllIIIIIlIIIIIlIlllllIl;
      @NotNull
      private final Function0<Unit> lIlIIIlIlIllllIlIIllIIllIIIIllllIIlIIlllIlIIIlIIlIIIlllIlIllIIlIllllIIIlIlIllIIllIlll;
      private static String[] a;
      private static String[] b;

      public IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI(
         float var1,
         float var2,
         float var3,
         float var4,
         float var5,
         float var6,
         @Nullable String var7,
         @NotNull String var8,
         @Nullable ItemStack var9,
         boolean var10,
         boolean var11,
         boolean var12,
         @Nullable Function0<Unit> var13,
         @NotNull Function0<Unit> var14
      ) {
         short var10001 = 16459;
         short var10002 = -3899;
         Intrinsics.checkNotNullParameter(var8, "detail");
         var10001 = 16458;
         var10002 = 15457;
         Intrinsics.checkNotNullParameter(var14, "action");
         super();
         this.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl = var1;
         this.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII = var2;
         this.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl = var3;
         this.lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI = var4;
         this.IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII = var5;
         this.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI = var6;
         this.IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll = var7;
         this.lIlIIllIIIIIIIIlIllIllIllIIIlIlllIlIlIllIlIIlllIllIIIllllllIlIlIIlIIIllIIIlIIlIIIIlll = var8;
         this.IlIIlllIllIIlIlllIlIIlIIlIIIlllIIIllIlIllllllIlllIIIIIIlIlIIIIllIIlllIIlIlIIIIlllllII = var9;
         this.llIllIllIllllllIllIlIIIlIllIIlIlIllIllIllIIIllIIlIlIIIllllllllIllIlllllIlIIlIlIlllllI = var10;
         this.lIIIIIIlllIlllllIlllIllIIIlIlllIllIlIllIIIlllIlIllIlIllllllIIlIIlIlllIIIlIIIlIIlIlIIl = var11;
         this.lllIlIIIIIllIIIIlllIlllIIIlllIllllIIIlIIlIlIIlllIIIIIlIllIlIlIlllIlIIlllIIlIlIIlllIlI = var12;
         this.lIIlIlIlIllIlIIIlllIllllIllIIlllllIlIlIIlIIlIIlIIlllIlllIIllIIlllIIIIIlIIIIIlIlllllIl = var13;
         this.lIlIIIlIlIllllIlIIllIIllIIIIllllIIlIIlllIlIIIlIIlIIIlllIlIllIIlIllllIIIlIlIllIIllIlll = var14;
      }

      public final float a() {
         return this.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl;
      }

      public final float b() {
         return this.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII;
      }

      public final float c() {
         return this.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl;
      }

      public final float d() {
         return this.lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI;
      }

      public final float e() {
         return this.IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII;
      }

      public final float f() {
         return this.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI;
      }

      @Nullable
      public final String g() {
         return this.IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll;
      }

      @NotNull
      public final String h() {
         return this.lIlIIllIIIIIIIIlIllIllIllIIIlIlllIlIlIllIlIIlllIllIIIllllllIlIlIIlIIIllIIIlIIlIIIIlll;
      }

      @Nullable
      public final ItemStack i() {
         return this.IlIIlllIllIIlIlllIlIIlIIlIIIlllIIIllIlIllllllIlllIIIIIIlIlIIIIllIIlllIIlIlIIIIlllllII;
      }

      public final boolean j() {
         return this.llIllIllIllllllIllIlIIIlIllIIlIlIllIllIllIIIllIIlIlIIIllllllllIllIlllllIlIIlIlIlllllI;
      }

      public final boolean k() {
         return this.lIIIIIIlllIlllllIlllIllIIIlIlllIllIlIllIIIlllIlIllIlIllllllIIlIIlIlllIIIlIIIlIIlIlIIl;
      }

      public final boolean l() {
         return this.lllIlIIIIIllIIIIlllIlllIIIlllIllllIIIlIIlIlIIlllIIIIIlIllIlIlIlllIlIIlllIIlIlIIlllIlI;
      }

      @Nullable
      public final Function0<Unit> m() {
         return this.lIIlIlIlIllIlIIIlllIllllIllIIlllllIlIlIIlIIlIIlIIlllIlllIIllIIlllIIIIIlIIIIIlIlllllIl;
      }

      @NotNull
      public final Function0<Unit> n() {
         return this.lIlIIIlIlIllllIlIIllIIllIIIIllllIIlIIlllIlIIIlIIlIIIlllIlIllIIlIllllIIIlIlIllIIllIlll;
      }

      // $VF: Irreducible bytecode was duplicated to produce valid code
      static {
   pxClinit: {
         String[] var5 = new String[2];
         int var3 = 0;
         String var2 = "ÖþrÇÀ¸\u0006+\u0000hÖ\u0085\u0091";
         int var4 = "ÖþrÇÀ¸\u0006+\u0000hÖ\u0085\u0091".length();
         char var1 = 6;
         int var0 = -1;

         while (true) {
            char[] var10002;
            label38: {
               char[] var10003 = var2.substring(++var0, var0 + var1).toCharArray();
               int var10004 = var10003.length;
               int var6 = 0;
               byte var13 = 87;
               var10002 = var10003;
               int var8 = var10004;
               byte var16;
               char[] var10005;
               int var10006;
               if (var10004 <= 1) {
                  var10005 = var10003;
                  var16 = 87;
                  var10006 = var6;
               } else {
                  var13 = 87;
                  var8 = var10004;
                  if (var10004 <= var6) {
                     break label38;
                  }

                  var10005 = var10003;
                  var16 = 87;
                  var10006 = var6;
               }

               while (true) {
                  var10005[var10006] = (char)(var10005[var10006] ^ var16 ^ switch (var6 % 7) {
                     case 0 -> 1;
                     case 1 -> 118;
                     case 2 -> 12;
                     case 3 -> 13;
                     case 4 -> 39;
                     case 5 -> 118;
                     default -> 88;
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

      private static String a(int var0, int var1) {
         int var2 = (var0 ^ 16458) & 65535;
         if (b[var2] == null) {
            char[] var3 = a[var2].toCharArray();

            short var4 = switch (var3[0] & 0xFF) {
               case 0 -> 246;
               case 1 -> 64;
               case 2 -> 238;
               case 3 -> 129;
               case 4 -> 150;
               case 5 -> 53;
               case 6 -> 209;
               case 7 -> 255;
               case 8 -> 132;
               case 9 -> 217;
               case 10 -> 212;
               case 11 -> 151;
               case 12 -> 47;
               case 13 -> 118;
               case 14 -> 13;
               case 15 -> 111;
               case 16 -> 43;
               case 17 -> 234;
               case 18 -> 247;
               case 19 -> 130;
               case 20 -> 77;
               case 21 -> 201;
               case 22 -> 214;
               case 23 -> 254;
               case 24 -> 122;
               case 25 -> 220;
               case 26 -> 59;
               case 27 -> 206;
               case 28 -> 26;
               case 29 -> 137;
               case 30 -> 4;
               case 31 -> 229;
               case 32 -> 159;
               case 33 -> 50;
               case 34 -> 58;
               case 35 -> 42;
               case 36 -> 198;
               case 37 -> 49;
               case 38 -> 230;
               case 39 -> 222;
               case 40 -> 237;
               case 41 -> 251;
               case 42 -> 95;
               case 43 -> 199;
               case 44 -> 249;
               case 45 -> 142;
               case 46 -> 221;
               case 47 -> 76;
               case 48 -> 244;
               case 49 -> 195;
               case 50 -> 202;
               case 51 -> 27;
               case 52 -> 204;
               case 53 -> 138;
               case 54 -> 17;
               case 55 -> 243;
               case 56 -> 232;
               case 57 -> 139;
               case 58 -> 205;
               case 59 -> 242;
               case 60 -> 241;
               case 61 -> 96;
               case 62 -> 10;
               case 63 -> 99;
               case 64 -> 105;
               case 65 -> 235;
               case 66 -> 184;
               case 67 -> 186;
               case 68 -> 120;
               case 69 -> 106;
               case 70 -> 123;
               case 71 -> 100;
               case 72 -> 133;
               case 73 -> 124;
               case 74 -> 166;
               case 75 -> 226;
               case 76 -> 148;
               case 77 -> 25;
               case 78 -> 8;
               case 79 -> 228;
               case 80 -> 21;
               case 81 -> 200;
               case 82 -> 30;
               case 83 -> 11;
               case 84 -> 156;
               case 85 -> 41;
               case 86 -> 103;
               case 87 -> 91;
               case 88 -> 0;
               case 89 -> 233;
               case 90 -> 110;
               case 91 -> 55;
               case 92 -> 83;
               case 93 -> 9;
               case 94 -> 31;
               case 95 -> 37;
               case 96 -> 216;
               case 97 -> 135;
               case 98 -> 114;
               case 99 -> 240;
               case 100 -> 66;
               case 101 -> 127;
               case 102 -> 143;
               case 103 -> 147;
               case 104 -> 253;
               case 105 -> 175;
               case 106 -> 102;
               case 107 -> 125;
               case 108 -> 78;
               case 109 -> 227;
               case 110 -> 116;
               case 111 -> 73;
               case 112 -> 69;
               case 113 -> 219;
               case 114 -> 108;
               case 115 -> 145;
               case 116 -> 36;
               case 117 -> 79;
               case 118 -> 82;
               case 119 -> 113;
               case 120 -> 160;
               case 121 -> 98;
               case 122 -> 81;
               case 123 -> 92;
               case 124 -> 126;
               case 125 -> 172;
               case 126 -> 248;
               case 127 -> 67;
               case 128 -> 128;
               case 129 -> 6;
               case 130 -> 185;
               case 131 -> 29;
               case 132 -> 252;
               case 133 -> 207;
               case 134 -> 173;
               case 135 -> 35;
               case 136 -> 188;
               case 137 -> 75;
               case 138 -> 181;
               case 139 -> 210;
               case 140 -> 34;
               case 141 -> 117;
               case 142 -> 104;
               case 143 -> 161;
               case 144 -> 215;
               case 145 -> 107;
               case 146 -> 97;
               case 147 -> 12;
               case 148 -> 109;
               case 149 -> 192;
               case 150 -> 167;
               case 151 -> 239;
               case 152 -> 45;
               case 153 -> 33;
               case 154 -> 39;
               case 155 -> 154;
               case 156 -> 170;
               case 157 -> 2;
               case 158 -> 84;
               case 159 -> 131;
               case 160 -> 203;
               case 161 -> 28;
               case 162 -> 177;
               case 163 -> 46;
               case 164 -> 87;
               case 165 -> 32;
               case 166 -> 180;
               case 167 -> 94;
               case 168 -> 62;
               case 169 -> 65;
               case 170 -> 72;
               case 171 -> 15;
               case 172 -> 57;
               case 173 -> 197;
               case 174 -> 196;
               case 175 -> 80;
               case 176 -> 60;
               case 177 -> 146;
               case 178 -> 149;
               case 179 -> 169;
               case 180 -> 208;
               case 181 -> 194;
               case 182 -> 168;
               case 183 -> 89;
               case 184 -> 115;
               case 185 -> 74;
               case 186 -> 19;
               case 187 -> 119;
               case 188 -> 153;
               case 189 -> 231;
               case 190 -> 70;
               case 191 -> 134;
               case 192 -> 223;
               case 193 -> 54;
               case 194 -> 211;
               case 195 -> 71;
               case 196 -> 174;
               case 197 -> 14;
               case 198 -> 218;
               case 199 -> 88;
               case 200 -> 44;
               case 201 -> 5;
               case 202 -> 162;
               case 203 -> 245;
               case 204 -> 16;
               case 205 -> 144;
               case 206 -> 40;
               case 207 -> 22;
               case 208 -> 176;
               case 209 -> 193;
               case 210 -> 164;
               case 211 -> 86;
               case 212 -> 48;
               case 213 -> 171;
               case 214 -> 61;
               case 215 -> 189;
               case 216 -> 183;
               case 217 -> 90;
               case 218 -> 190;
               case 219 -> 179;
               case 220 -> 163;
               case 221 -> 24;
               case 222 -> 63;
               case 223 -> 250;
               case 224 -> 224;
               case 225 -> 20;
               case 226 -> 165;
               case 227 -> 101;
               case 228 -> 182;
               case 229 -> 52;
               case 230 -> 112;
               case 231 -> 38;
               case 232 -> 187;
               case 233 -> 191;
               case 234 -> 155;
               case 235 -> 68;
               case 236 -> 140;
               case 237 -> 93;
               case 238 -> 213;
               case 239 -> 141;
               case 240 -> 1;
               case 241 -> 236;
               case 242 -> 178;
               case 243 -> 121;
               case 244 -> 51;
               case 245 -> 136;
               case 246 -> 225;
               case 247 -> 152;
               case 248 -> 23;
               case 249 -> 85;
               case 250 -> 7;
               case 251 -> 157;
               case 252 -> 18;
               case 253 -> 158;
               case 254 -> 3;
               default -> 56;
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
