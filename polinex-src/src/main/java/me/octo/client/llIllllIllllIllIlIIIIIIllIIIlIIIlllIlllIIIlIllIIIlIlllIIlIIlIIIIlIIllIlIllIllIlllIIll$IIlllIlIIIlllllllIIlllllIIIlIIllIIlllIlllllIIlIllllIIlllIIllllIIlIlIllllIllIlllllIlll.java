package me.octo.client;

import java.util.Comparator;
import kotlin.comparisons.ComparisonsKt;
import net.minecraft.world.scores.PlayerScoreEntry;

public final class llIllllIllllIllIlIIIIIIllIIIlIIIlllIlllIIIlIllIIIlIlllIIlIIlIIIIlIIllIlIllIllIlllIIll$IIlllIlIIIlllllllIIlllllIIIlIIllIIlllIlllllIIlIllllIIlllIIllllIIlIlIllllIllIlllllIlll<T>
   implements Comparator<T> {
   final Comparator IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl;

   public llIllllIllllIllIlIIIIIIllIIIlIIIlllIlllIIIlIllIIIlIlllIIlIIlIIIIlIIllIlIllIllIlllIIll$IIlllIlIIIlllllllIIlllllIIIlIIllIIlllIlllllIIlIllllIIlllIIllllIIlIlIllllIllIlllllIlll(
      Comparator var1
   ) {
      this.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl = var1;
      super();
   }

   public final int compare(T var1, T var2) {
      String var3 = lIIllIlllllllIIlIllIIIIIIllIlIlllIIIIlIIlIllIlllIllIllIlIlllIlIIlIIIlIIIlllIIllllIIIl.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll.l();
      int var4 = this.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.compare(var1, var2);
      if (var3 != null || var4 != 0) {
         return var4;
      }

      PlayerScoreEntry var5 = (PlayerScoreEntry)var1;
      String var7 = var5.owner();
      var5 = (PlayerScoreEntry)var2;
      String var11 = var5.owner();
      return ComparisonsKt.compareValues(var7, var11);
   }
}
