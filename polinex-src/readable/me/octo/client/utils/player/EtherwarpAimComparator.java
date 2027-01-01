package me.octo.client.utils.player;

import java.util.Comparator;
import kotlin.comparisons.ComparisonsKt;
import net.minecraft.core.BlockPos;
import net.minecraft.world.phys.Vec3;

public final class EtherwarpAimComparator<T>
   implements Comparator<T> {
   final BlockPos target;

   public EtherwarpAimComparator(BlockPos target) {
      this.target = target;
   }

   @Override
   public final int compare(T first, T second) {
      me.octo.client.utils.lllIlIIllIlIIIIIllllIllIlllllIlIIIIIIlIlIllIIlIIlllIllIlllllIIIIIIlIIIIIlIllllIlllIll[] guard = IlIllIIllIIIlllIlIIlIlIIIIIIlIIlIIlllIIIlIllIllllIlIIlIIlllIIIllIllIllIIlIIIlllllIllI.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll.h();
      // Evaluate the first hit all the way through its score before casting the second.
      // The projection prefers X on a tie. A tied Y still incurs the vertical penalty.
      double firstCost;
      {
         EtherwarpTargeting.Hit hit = (EtherwarpTargeting.Hit)first;
         Vec3 point = guard == null ? null : hit.getAim();
         if (point == null) {
            firstCost = Double.MAX_VALUE;
         } else {
            double x = point.x - this.target.getX();
            double y = point.y - this.target.getY();
            double z = point.z - this.target.getZ();
            double dx = Math.abs(x - 0.5);
            double dy = Math.abs(y - 0.5);
            double dz = Math.abs(z - 0.5);
            double largest = Math.max(dx, Math.max(dy, dz));
            boolean vertical = largest == dy;
            double offset;
            if (largest == dx) {
               offset = dy * dy + dz * dz;
            } else if (largest == dy) {
               offset = dx * dx + dz * dz;
            } else {
               offset = dx * dx + dy * dy;
            }

            double margin = EtherwarpTargeting.measureMargin(EtherwarpTargeting.INSTANCE, point, this.target);
            double edgePenalty = Math.max(0.0, 0.24 - margin) * 18.0;
            double verticalPenalty = vertical ? 0.35 : 0.0;
            double missPenalty = (EtherwarpTargeting.getFallbackOffsets().length - hit.getScore()) * 1.25;
            firstCost = missPenalty + offset + edgePenalty + verticalPenalty;
         }
      }

      Double boxedFirst = firstCost;
      double secondCost;
      {
         EtherwarpTargeting.Hit hit = (EtherwarpTargeting.Hit)second;
         Vec3 point = guard == null ? null : hit.getAim();
         if (point == null) {
            secondCost = Double.MAX_VALUE;
         } else {
            double x = point.x - this.target.getX();
            double y = point.y - this.target.getY();
            double z = point.z - this.target.getZ();
            double dx = Math.abs(x - 0.5);
            double dy = Math.abs(y - 0.5);
            double dz = Math.abs(z - 0.5);
            double largest = Math.max(dx, Math.max(dy, dz));
            boolean vertical = largest == dy;
            double offset;
            if (largest == dx) {
               offset = dy * dy + dz * dz;
            } else if (largest == dy) {
               offset = dx * dx + dz * dz;
            } else {
               offset = dx * dx + dy * dy;
            }

            double margin = EtherwarpTargeting.measureMargin(EtherwarpTargeting.INSTANCE, point, this.target);
            double edgePenalty = Math.max(0.0, 0.24 - margin) * 18.0;
            double verticalPenalty = vertical ? 0.35 : 0.0;
            double missPenalty = (EtherwarpTargeting.getFallbackOffsets().length - hit.getScore()) * 1.25;
            secondCost = missPenalty + offset + edgePenalty + verticalPenalty;
         }
      }
      return ComparisonsKt.compareValues(boxedFirst, secondCost);
   }
}
