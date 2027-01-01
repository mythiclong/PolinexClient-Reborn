package me.octo.client.utils.player.pathfinder;

import java.util.Comparator;
import kotlin.Pair;
import kotlin.comparisons.ComparisonsKt;

public final class IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI$IlIllIIllIIIlllIlIIlIlIIIIIIlIIlIIlllIIIlIllIllllIlIIlIIlllIIIllIllIllIIlIIIlllllIllI<T>
   implements Comparator<T> {
   @Override
   public final int compare(T left, T right) {
      Double rightArea = (Double)((Pair<?, ?>)right).getSecond();
      Double leftArea = (Double)((Pair<?, ?>)left).getSecond();
      return ComparisonsKt.compareValues(rightArea, leftArea);
   }
}
