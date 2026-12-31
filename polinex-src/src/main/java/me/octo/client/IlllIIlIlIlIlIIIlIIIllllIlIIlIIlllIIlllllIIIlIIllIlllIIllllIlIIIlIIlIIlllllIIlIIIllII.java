package me.octo.client;

import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import kotlin.collections.MapsKt;
import net.minecraft.client.Camera;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4f;
import org.joml.Matrix4fc;
import org.lwjgl.opengl.GL11C;
import net.minecraft.world.level.chunk.LevelChunk;
import net.minecraft.world.level.chunk.LevelChunkSection;
import net.minecraft.world.level.chunk.PalettedContainer;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.core.BlockPos;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentHashMap.KeySetView;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref.IntRef;
import me.octo.client.events.impl.IIIIlllIlllIllIlllIIlIlIlIIIlIlIlllIlIlIlIIIlIlIllIlllIlIllllIlIlIIllllIllIllIlIIlIIl;
import me.octo.client.events.impl.IlIIIllIllIIIIIIIIllIIIIIlIlIIIlIllIlllIlIlIlIIIllIlIIIlIIlIlIllIllIIlllIlllIllllIlIl;
import me.octo.client.events.impl.llIlIIIIlIlllIIllllIIllIllIIIlIIIIIIIlIIIllIIllIllllllllllIllIIIllIlIlIlIlIIlIIIllIII;
import me.octo.client.events.impl.base.annotations.SubscribeEvent;
import me.octo.client.utils.IIlIIIIlIIIIlllllIlIIlIIllIIlIIllllIlllIlIIlIIlIllIIIIlIlIllIlIIlIlIlIIlIIIIlllIIlIIl;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import org.jetbrains.annotations.NotNull;
import java.util.Collection;
import me.octo.client.utils.IIlllIllIIllIIllIlIIlIlIlIlllllllIllIllIIIIllllIlIIIIIIlIllIIlllIlIlIIIIllllIlllllIIl;
import me.octo.client.events.impl.IllIIIIIIIlIIlIIIIlIllIIIIlIlIlIlIIIlllllIIllIIIIlIIlIIlIIIlllIlIIIIllIIlIlllllllIIlI;
import kotlin.ranges.RangesKt;

public final class IlllIIlIlIlIlIIIlIIIllllIlIIlIIlllIIlllllIIIlIIllIlllIIllllIlIIIlIIlIIlllllIIlIIIllII
   extends llIllIlIlIlIllIlIlIIIllIIlllIlIllIIlIIllllIIIlIlIIlllIIIlIllllIlIIIllIIIIIIIIIIIlIlIl {
   @NotNull
   public static IlllIIlIlIlIlIIIlIIIllllIlIIlIIlllIIlllllIIIlIIllIlllIIllllIlIIIlIIlIIlllllIIlIIIllII.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll lllIlIIIIIllIIIIlllIlllIIIlllIllllIIIlIIlIlIIlllIIIIIlIllIlIlIlllIlIIlllIIlIlIIlllIlI;
   private final KeySetView<Long, Boolean> lIIlIlIlIllIlIIIlllIllllIllIIlllllIlIlIIlIIlIIlIIlllIlllIIllIIlllIIIIIlIIIIIlIlllllIl;
   private final KeySetView<Long, Boolean> lIlIIIlIlIllllIlIIllIIllIIIIllllIIlIIlllIlIIIlIIlIIIlllIlIllIIlIllllIIIlIlIllIIllIlll;
   private final KeySetView<Long, Boolean> IIllIlIIIIlIllllllllllIlIIllIIIIllIlIllIlllIIlIIlIIIIIlIlIIlIlIIlIllIllIIIIIllllIlIIl;
   private volatile boolean llIIlIIIlIlIlIIIllIlIlllllllllIllIlIlIIIlIlIllIllIIIllIIlllllIIllIlIIlIllllIlIllIlllI;
   private volatile boolean IllIlllIlIIlIlIllIlllIlIlIIIIIIIllllllIIIIIllIIIlIlIllllIlllIllIllllIllllIlllllIllIIl;
   private long IlIlIlIIIIIlIllllllIllIIIIllIlIIlIIIlllllIllIIlIIlIIIllIlIlIIllIlIIllIIllllIlIIllIlIl;
   private int IIllllIllllIIIIllIIlIllIIlIllIlIlllIlIlIlIIIllIllIllIllIlIIIlllIlllIlIllllIlIIlIIllll;
   @NotNull
   private volatile AABB[] IIllIlIlIlIIlIIIlIIIIlIlIllllIlIlIIIIlIIlIIlIIlllIllllllIlIIIlIllIllIlllIlIllIllIllIl;
   @NotNull
   private AABB[] llIIllIIllIlIIlIIllllIlIlIIllIlIIIlIIlIIIIlIIIIllIllllIIlIIlllIllIllIlIllIIlllIlIlIlI;
   @JvmField
   @NotNull
   public static IlllIIlIlIlIlIIIlIIIllllIlIIlIIlllIIlllllIIIlIIllIlllIIllllIlIIIlIIlIIlllllIIlIIIllII IllIIlllIIIlllllIlIIIllllIllIIlIIIIIlIIIIIIlIlllllllIIIlllIIllllIlIlIlIIlIlIIlllIllll;
   private static String[] f;
   private static String[] g;

   private IlllIIlIlIlIlIIIlIIIllllIlIIlIIlllIIlllllIIIlIIllIlllIIllllIlIIIlIIlIIlllllIIlIIIllII() {
      short var10001 = 14009;
      short var10002 = -30594;
      var10002 = 14000;
      short var10003 = -17918;
      IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll var3 = IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll.IIllIlIIIIlIllllllllllIlIIllIIIIllIlIllIlllIIlIIlIIIIIlIlIIlIlIIlIllIllIIIIIllllIlIIl;
      short var10004 = 14015;
      short var10005 = 694;
      IIlIIIIlllIIlIlIIlllllIllllllIIllllIllllIlIlIIllIlIIIIIIIllllIllIIlllIIIIlllIIlllIlll[] var1 = new IIlIIIIlllIIlIlIIlllllIllllllIIllllIllllIlIlIIllIlIIIIIIIllllIllIIlllIIIIlllIIlllIlll[]{
         llIIIlIIIIIlIllIIIllllllllIllIlllIlIIlIlllIlIIIlIIIIIIlIIlIllIlIIIIlIllIIIIIllIIIIlll.a(),
         llIIIlIIIIIlIllIIIllllllllIllIlllIlIIlIlllIlIIIlIIIIIIlIIlIllIlIIIIlIllIIIIIllIIIIlll.b(),
         llIIIlIIIIIlIllIIIllllllllIllIlllIlIIlIlllIlIIIlIIIIIIlIIlIllIlIIIIlIllIIIIIllIIIIlll.c(),
         llIIIlIIIIIlIllIIIllllllllIllIlllIlIIlIlllIlIIIlIIIIIIlIIlIllIlIIIIlIllIIIIIllIIIIlll.d(),
         llIIIlIIIIIlIllIIIllllllllIllIlllIlIIlIlllIlIIIlIIIIIIlIIlIllIlIIIIlIllIIIIIllIIIIlll.e(),
         llIIIlIIIIIlIllIIIllllllllIllIlllIlIIlIlllIlIIIlIIIIIIlIIlIllIlIIIIlIllIIIIIllIIIIlll.f(),
         llIIIlIIIIIlIllIIIllllllllIllIlllIlIIlIlllIlIIIlIIIIIIlIIlIllIlIIIIlIllIIIIIllIIIIlll.g()
      };
      super("Titanium ESP", "Highlights titanium blocks.", var3, "ESP", var1);
      this.lIIlIlIlIllIlIIIlllIllllIllIIlllllIlIlIIlIIlIIlIIlllIlllIIllIIlllIIIIIlIIIIIlIlllllIl = ConcurrentHashMap.newKeySet();
      this.lIlIIIlIlIllllIlIIllIIllIIIIllllIIlIIlllIlIIIlIIlIIIlllIlIllIIlIllllIIIlIlIllIIllIlll = ConcurrentHashMap.newKeySet();
      this.IIllIlIIIIlIllllllllllIlIIllIIIIllIlIllIlllIIlIIlIIIIIlIlIIlIlIIlIllIllIIIIIllllIlIIl = ConcurrentHashMap.newKeySet();
      this.IIllIlIlIlIIlIIIlIIIIlIlIllllIlIlIIIIlIIlIIlIIlllIllllllIlIIIlIllIllIlllIlIllIllIllIl = new AABB[0];
      this.llIIllIIllIlIIlIIllllIlIlIIllIlIIIlIIlIIIIlIIIIllIllllIIlIIlllIllIllIlIllIIlllIlIlIlI = new AABB[256];
   }

   private final void a(int var1) {
      int[] var2 = lIIllIIIIIllIIlIlIlIIllIIIlIIIIlllIIlIlIIIIIlIllIlIllIlIIllllIIIlIIlIIIIIlIIIIlIIIIll.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.g();
      int var3 = this.llIIllIIllIlIIlIIllllIlIlIIllIlIIIlIIlIIIIlIIIIllIllllIIlIIlllIllIllIlIllIIlllIlIlIlI.length;
      if (var2 != null) {
         if (var3 >= var1) {
            return;
         }
         var3 = this.llIIllIIllIlIIlIIllllIlIlIIllIlIIIlIIlIIIIlIIIIllIllllIIlIIlllIllIllIlIllIIlllIlIlIlI.length;
      }
      while (var3 < var1) {
         var3 *= 2;
         if (var2 == null) {
            return;
         }
      }
      this.llIIllIIllIlIIlIIllllIlIlIIllIlIIIlIIlIIIIlIIIIllIllllIIlIIlllIllIllIlIllIIlllIlIlIlI = new AABB[var3];
   }

   public void aB() {
      super.aB();
      this.ag();
   }

   public void aC() {
      super.aC();
      this.ag();
   }

   @SubscribeEvent
   public final void a(@NotNull IIIIlllIlllIllIlllIIlIlIlIIIlIlIlllIlIlIlIIIlIlIllIlllIlIllllIlIlIIllllIllIllIlIIlIIl var1) {
      short var10001 = 14010;
      short var10002 = -26641;
      Intrinsics.checkNotNullParameter(var1, "event");
      this.ag();
   }

   private final void ag() {
      this.lIIlIlIlIllIlIIIlllIllllIllIIlllllIlIlIIlIIlIIlIIlllIlllIIllIIlllIIIIIlIIIIIlIlllllIl.clear();
      this.lIlIIIlIlIllllIlIIllIIllIIIIllllIIlIIlllIlIIIlIIlIIIlllIlIllIIlIllllIIIlIlIllIIllIlll.clear();
      this.IIllIlIIIIlIllllllllllIlIIllIIIIllIlIllIlllIIlIIlIIIIIlIlIIlIlIIlIllIllIIIIIllllIlIIl.clear();
      this.IIllIlIlIlIIlIIIlIIIIlIlIllllIlIlIIIIlIIlIIlIIlllIllllllIlIIIlIllIllIlllIlIllIllIllIl = new AABB[0];
      this.IllIlllIlIIlIlIllIlllIlIlIIIIIIIllllllIIIIIllIIIlIlIllllIlllIllIllllIllllIlllllIllIIl = false;
   }

   private final boolean ah() {
        IIIIIIIIlIIIIIlIlllIllllIllllIlIlllIIllIIlllIIIlIIIlllIlIlIlIIlllIIlllIIIIIlIIIlIIllI iIIIIIIIlIIIIIlIlllIllllIllllIlIlllIIllIIlllIIIlIIIlllIlIlIlIIlllIIlllIIIIIlIIIlIIllI;
        IIIIIIIIlIIIIIlIlllIllllIllllIlIlllIIllIIlllIIIlIIIlllIlIlIlIIlllIIlllIIIIIlIIIlIIllI iIIIIIIIlIIIIIlIlllIllllIllllIlIlllIIllIIlllIIIlIIIlllIlIlIlIIlllIIlllIIIIIlIIIlIIllI2;
        block6: {
            int[] nArray = lIIllIIIIIllIIlIlIlIIllIIIlIIIIlllIIlIlIIIIIlIllIlIllIlIIllllIIIlIIlIIIIIlIIIIlIIIIll.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.g();
            try {
                try {
                    iIIIIIIIlIIIIIlIlllIllllIllllIlIlllIIllIIlllIIIlIIIlllIlIlIlIIlllIIlllIIIIIlIIIlIIllI2 = IIlllIllIIllIIllIlIIlIlIlIlllllllIllIllIIIIllllIlIIIIIIlIllIIlllIlIlIIIIllllIlllllIIl.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.g();
                    iIIIIIIIlIIIIIlIlllIllllIllllIlIlllIIllIIlllIIIlIIIlllIlIlIlIIlllIIlllIIIIIlIIIlIIllI = IIIIIIIIlIIIIIlIlllIllllIllllIlIlllIIllIIlllIIIlIIIlllIlIlIlIIlllIIlllIIIIIlIIIlIIllI.IIllIlIIIIlIllllllllllIlIIllIIIIllIlIllIlllIIlIIlIIIIIlIlIIlIlIIlIllIllIIIIIllllIlIIl;
                    if (nArray == null) break block6;
                    if (iIIIIIIIlIIIIIlIlllIllllIllllIlIlllIIllIIlllIIIlIIIlllIlIlIlIIlllIIlllIIIIIlIIIlIIllI2 == iIIIIIIIlIIIIIlIlllIllllIllllIlIlllIIllIIlllIIIlIIIlllIlIlIlIIlllIIlllIIIIIlIIIlIIllI) return true;
                }
                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                    throw IlllIIlIlIlIlIIIlIIIllllIlIIlIIlllIIlllllIIIlIIllIlllIIllllIlIIIlIIlIIlllllIIlIIIllII.a(noWhenBranchMatchedException);
                }
                iIIIIIIIlIIIIIlIlllIllllIllllIlIlllIIllIIlllIIIlIIIlllIlIlIlIIlllIIlllIIIIIlIIIlIIllI2 = IIlllIllIIllIIllIlIIlIlIlIlllllllIllIllIIIIllllIlIIIIIIlIllIIlllIlIlIIIIllllIlllllIIl.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.g();
                iIIIIIIIlIIIIIlIlllIllllIllllIlIlllIIllIIlllIIIlIIIlllIlIlIlIIlllIIlllIIIIIlIIIlIIllI = IIIIIIIIlIIIIIlIlllIllllIllllIlIlllIIllIIlllIIIlIIIlllIlIlIlIIlllIIlllIIIIIlIIIlIIllI.llIIlIIIlIlIlIIIllIlIlllllllllIllIlIlIIIlIlIllIllIIIllIIlllllIIllIlIIlIllllIlIllIlllI;
            }
            catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                throw IlllIIlIlIlIlIIIlIIIllllIlIIlIIlllIIlllllIIIlIIllIlllIIllllIlIIIlIIlIIlllllIIlIIIllII.a(noWhenBranchMatchedException);
            }
        }
        try {
            if (iIIIIIIIlIIIIIlIlllIllllIllllIlIlllIIllIIlllIIIlIIIlllIlIlIlIIlllIIlllIIIIIlIIIlIIllI2 != iIIIIIIIlIIIIIlIlllIllllIllllIlIlllIIllIIlllIIIlIIIlllIlIlIlIIlllIIlllIIIIIlIIIlIIllI) return false;
            return true;
        }
        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
            throw IlllIIlIlIlIlIIIlIIIllllIlIIlIIlllIIlllllIIIlIIllIlllIIllllIlIIIlIIlIIlllllIIlIIIllII.a(noWhenBranchMatchedException);
        }
   }

   @SubscribeEvent
   public final void a(@NotNull llIlIIIIlIlllIIllllIIllIllIIIlIIIIIIIlIIIllIIllIllllllllllIllIIIllIlIlIlIlIIlIIIllIII var1) {
      int[] var2 = lIIllIIIIIllIIlIlIlIIllIIIlIIIIlllIIlIlIIIIIlIllIlIllIlIIllllIIIlIIlIIIIIlIIIIlIIIIll.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.g();
      Intrinsics.checkNotNullParameter(var1, "event");
      if (var2 != null && !this.ah()) {
         KeySetView<Long, Boolean> var10000 = this.lIIlIlIlIllIlIIIlllIllllIllIIlllllIlIlIIlIIlIIlIIlllIlllIIllIIlllIIIIIlIIIIIlIlllllIl;
         Intrinsics.checkNotNullExpressionValue(var10000, "blocks");
         if (!((Collection<?>)var10000).isEmpty()) {
            this.ag();
         }
         return;
      }
      LocalPlayer var3 = this.ap().player;
      if (var3 == null || var2 == null) {
         return;
      }
      ClientLevel var4 = this.ap().level;
      if (var4 == null) {
         return;
      }
      this.a(var4);
      if (this.llIIlIIIlIlIlIIIllIlIlllllllllIllIlIlIIIlIlIllIllIIIllIIlllllIIllIlIIlIllllIlIllIlllI) {
         return;
      }

      int var5 = llIIIlIIIIIlIllIIIllllllllIllIlllIlIIlIlllIlIIIlIIIIIIlIIlIllIlIIIIlIllIIIIIllIIIIlll.a().M();
      if (var5 != this.IIllllIllllIIIIllIIlIllIIlIllIlIlllIlIlIlIIIllIllIllIllIlIIIlllIlllIlIllllIlIIlIIllll) {
         this.IIllllIllllIIIIllIIlIllIIlIllIlIlllIlIlIlIIIllIllIllIllIlIIIlllIlllIlIllllIlIIlIIllll = var5;
         this.lIlIIIlIlIllllIlIIllIIllIIIIllllIIlIIlllIlIIIlIIlIIIlllIlIllIIlIllllIIIlIlIllIIllIlll.clear();
         this.IIllIlIIIIlIllllllllllIlIIllIIIIllIlIllIlllIIlIIlIIIIIlIlIIlIlIIlIllIllIIIIIllllIlIIl.clear();
      }
      int var6 = var3.blockPosition().getX() >> 4;
      int var7 = var3.blockPosition().getZ() >> 4;
      int var8 = var6 - var5;
      int var9 = var6 + var5;
      int var10 = var7 - var5;
      int var11 = var7 + var5;
      ArrayList<Long> var12 = new ArrayList<>();
      HashSet<Long> var13 = new HashSet<>();
      if (var8 <= var9) {
         for (int var14 = var8; ; var14++) {
            if (var10 <= var11) {
               for (int var15 = var10; ; var15++) {
                  long var16 = ChunkPos.pack(var14, var15);
                  var13.add(var16);
                  if ((!this.lIlIIIlIlIllllIlIIllIIllIIIIllllIIlIIlllIlIIIlIIlIIIlllIlIllIIlIllllIIIlIlIllIIllIlll.contains(var16) || this.IIllIlIIIIlIllllllllllIlIIllIIIIllIlIllIlllIIlIIlIIIIIlIlIIlIlIIlIllIllIIIIIllllIlIIl.contains(var16)) && var4.getChunkSource().hasChunk(var14, var15)) {
                     var12.add(var16);
                  }
                  if (var15 == var11) {
                     break;
                  }
               }
            }
            if (var14 == var9) {
               break;
            }
         }
      }

      if (var12.isEmpty()) {
         Iterable<Long> var15 = this.lIlIIIlIlIllllIlIIllIIllIIIIllllIIlIIlllIlIIIlIIlIIIlllIlIllIIlIllllIIIlIlIllIIllIlll;
         Intrinsics.checkNotNullExpressionValue(var15, "scannedChunks");
         Collection<Long> var18 = new ArrayList<>();
         for (Long var22 : var15) {
            if (!var13.contains(var22)) {
               var18.add(var22);
            }
         }
         List<Long> var14 = (List<Long>)var18;
         if (!((Collection<?>)var14).isEmpty()) {
            this.a(var14);
         }
         return;
      }

      this.llIIlIIIlIlIlIIIllIlIlllllllllIllIlIlIIIlIlIllIllIIIllIIlllllIIllIlIIlIllllIlIllIlllI = true;
      int var14 = var3.blockPosition().getY();
      int var15 = var5 * 16;
      IlllIIlIlIlIlIIIlIIIllllIlIIlIIlllIIlllllIIIlIIllIlllIIllllIlIIIlIIlIIlllllIIlIIIllII var17 = this;
      me.octo.client.utils.IIIlIIIIlIlIIllIIIIIlIlllIIIIlllIllllIllllIllllIIllllIlIIIlIlIIIIIIlllIIIlllIllIIIlII.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.a(() -> a(var14, var15, var12, var4, var17, var13));
   }

   private final void a(ClientLevel var1) {
      int[] var2 = lIIllIIIIIllIIlIlIlIIllIIIlIIIIlllIIlIlIIIIIlIllIlIllIlIIllllIIIlIIlIIIIIlIIIIlIIIIll.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.g();
      boolean var3 = this.lIIlIlIlIllIlIIIlllIllllIllIIlllllIlIlIIlIIlIIlIIlllIlllIIllIIlllIIIIIlIIIIIlIlllllIl.isEmpty();
      if (var2 != null && var3) {
         return;
      }
      BlockPos.MutableBlockPos var4 = new BlockPos.MutableBlockPos();
      Iterator<Long> var5 = this.lIIlIlIlIllIlIIIlllIllllIllIIlllllIlIlIIlIIlIIlIIlllIlllIIllIIlllIIIIIlIIIIIlIlllllIl.iterator();
      Intrinsics.checkNotNullExpressionValue(var5, "iterator(...)");
      while (var5.hasNext()) {
         Long var6 = var5.next();
         Intrinsics.checkNotNull(var6);
         var4.set(BlockPos.getX(var6), BlockPos.getY(var6), BlockPos.getZ(var6));
         IIlIIIIlIIIIlllllIlIIlIIllIIlIIllllIlllIlIIlIIlIllIIIIlIlIllIlIIlIlIlIIlIIIIlllIIlIIl var7 = IIlIIIIlIIIIlllllIlIIlIIllIIlIIllllIlllIlIIlIIlIllIIIIlIlIllIlIIlIlIlIIlIIIIlllIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl;
         BlockState var8 = var1.getBlockState(var4);
         Intrinsics.checkNotNullExpressionValue(var8, "getBlockState(...)");
         boolean var9 = var7.k(var8);
         if (var2 == null) {
            var3 = var9;
            break;
         }
         if (!var9) {
            var5.remove();
            var3 = true;
         }
      }
      if (var3) {
         this.IllIlllIlIIlIlIllIlllIlIlIIIIIIIllllllIIIIIllIIIlIlIllllIlllIllIllllIllllIlllllIllIIl = true;
      }
   }

   private final void a(int var1, int var2) {
      int var4 = var1 << 4;
      int[] var3 = lIIllIIIIIllIIlIlIlIIllIIIlIIIIlllIIlIlIIIIIlIllIlIllIlIIllllIIIlIIlIIIIIlIIIIlIIIIll.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.g();
      int var5 = var4 + 15;
      int var6 = var2 << 4;
      int var7 = var6 + 15;
      Iterator<Long> var8 = this.lIIlIlIlIllIlIIIlllIllllIllIIlllllIlIlIIlIIlIIlIIlllIlllIIllIIlllIIIIIlIIIIIlIlllllIl.iterator();
      Intrinsics.checkNotNullExpressionValue(var8, "iterator(...)");
      while (var8.hasNext()) {
         Long var9 = var8.next();
         Intrinsics.checkNotNull(var9);
         int var10 = BlockPos.getX(var9);
         int var11 = BlockPos.getZ(var9);
         if (var4 <= var10 && (var3 == null || var10 <= var5) && var6 <= var11 && (var3 == null || var11 <= var7)) {
            var8.remove();
            if (var3 == null) {
               break;
            }
         }
      }
   }

   private final void a(List<Long> var1) {
      int[] var10000 = me.octo.client.lIIllIIIIIllIIlIlIlIIllIIIlIIIIlllIIlIlIIIIIlIllIlIllIlIIllllIIIlIIlIIIIIlIIIIlIIIIll.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.g();
      Iterator var3 = var1.iterator();
      int[] var2 = var10000;

      while (var3.hasNext()) {
         long var4 = ((Number)var3.next()).longValue();
         this.lIlIIIlIlIllllIlIIllIIllIIIIllllIIlIIlllIlIIIlIIlIIIlllIlIllIIlIllllIIIlIlIllIIllIlll.remove(var4);
         this.a(ChunkPos.getX(var4), ChunkPos.getZ(var4));
         if (var2 == null) {
            break;
         }
      }
   }

   @SubscribeEvent
   public final void a(@NotNull me.octo.client.events.impl.IllIIIIIIIlIIlIIIIlIllIIIIlIlIlIlIIIlllllIIllIIIIlIIlIIlIIIlllIlIIIIllIIlIlllllllIIlI var1) {
      int[] var2 = lIIllIIIIIllIIlIlIlIIllIIIlIIIIlllIIlIlIIIIIlIllIlIllIlIIllllIIIlIIlIIIIIlIIIIlIIIIll.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.g();
      Intrinsics.checkNotNullParameter(var1, "event");
      if (var2 == null) {
         return;
      }
      BlockPos var3 = var1.k();
      if (var3 == null) {
         return;
      }
      BlockState var4 = var1.m();
      if (var4 == null) {
         return;
      }
      long var5 = var3.asLong();
      if (IIlIIIIlIIIIlllllIlIIlIIllIIlIIllllIlllIlIIlIIlIllIIIIlIlIllIlIIlIlIlIIlIIIIlllIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.k(var4)) {
         this.lIIlIlIlIllIlIIIlllIllllIllIIlllllIlIlIIlIIlIIlIIlllIlllIIllIIlllIIIIIlIIIIIlIlllllIl.add(var5);
      } else {
         this.lIIlIlIlIllIlIIIlllIllllIllIIlllllIlIlIIlIIlIIlIIlllIlllIIllIIlllIIIIIlIIIIIlIlllllIl.remove(var5);
      }
      this.IIllIlIIIIlIllllllllllIlIIllIIIIllIlIllIlllIIlIIlIIIIIlIlIIlIlIIlIllIllIIIIIllllIlIIl.add(ChunkPos.pack(var3.getX() >> 4, var3.getZ() >> 4));
      this.IllIlllIlIIlIlIllIlllIlIlIIIIIIIllllllIIIIIllIIIlIlIllllIlllIllIllllIllllIlllllIllIIl = true;
   }

   @SubscribeEvent
   public final void a(@NotNull IlIIIllIllIIIIIIIIllIIIIIlIlIIIlIllIlllIlIlIlIIIllIlIIIlIIlIlIllIllIIlllIlllIllllIlIl var1) {
      int[] var2 = lIIllIIIIIllIIlIlIlIIllIIIlIIIIlllIIlIlIIIIIlIllIlIllIlIIllllIIIlIIlIIIIIlIIIIlIIIIll.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.g();
      Intrinsics.checkNotNullParameter(var1, "event");
      Minecraft var10000 = this.ap();
      if (var2 != null) {
         if (var10000.level == null) {
            return;
         }
         var10000 = this.ap();
      }
      if (var10000.player == null) {
         return;
      }
      if (var2 != null && this.IllIlllIlIIlIlIllIlllIlIlIIIIIIIllllllIIIIIllIIIlIlIllllIlllIllIllllIllllIlllllIllIIl && !this.llIIlIIIlIlIlIIIllIlIlllllllllIllIlIlIIIlIlIllIllIIIllIIlllllIIllIlIIlIllllIlIllIlllI) {
         long var3 = System.currentTimeMillis();
         if (var3 - this.IlIlIlIIIIIlIllllllIllIIIIllIlIIlIIIlllllIllIIlIIlIIIllIlIlIIllIlIIllIIllllIlIIllIlIl > 500L) {
            this.IllIlllIlIIlIlIllIlllIlIlIIIIIIIllllllIIIIIllIIIlIlIllllIlllIllIllllIllllIlllllIllIIl = false;
            this.IlIlIlIIIIIlIllllllIllIIIIllIlIIlIIIlllllIllIIlIIlIIIllIlIlIIllIlIIllIIllllIlIIllIlIl = var3;
            this.ai();
         }
      }

      AABB[] var3 = this.IIllIlIlIlIIlIIIlIIIIlIlIllllIlIlIIIIlIIlIIlIIlllIllllllIlIIIlIllIllIlllIlIllIllIllIl;
      if (var2 != null ? var3.length == 0 : var3.length != 0) {
         return;
      }
      String var4 = llIIIlIIIIIlIllIIIllllllllIllIlllIlIIlIlllIlIIIlIIIIIIlIIlIllIlIIIIlIllIIIIIllIIIIlll.b().B();
      boolean var5 = Intrinsics.areEqual(var4, "Fill") || var2 != null && Intrinsics.areEqual(var4, "Fill + Outline");
      boolean var6 = Intrinsics.areEqual(var4, "Outline") || var2 != null && Intrinsics.areEqual(var4, "Fill + Outline");
      boolean var7 = Intrinsics.areEqual(var4, "Chams");
      if (var2 == null) {
         return;
      }
      LocalPlayer var8 = this.ap().player;
      if (var8 == null) {
         return;
      }
      double var9 = var8.getX();
      double var11 = var8.getY();
      double var13 = var8.getZ();
      double var15 = (double)llIIIlIIIIIlIllIIIllllllllIllIlllIlIIlIlllIlIIIlIIIIIIlIIlIllIlIIIIlIllIIIIIllIIIIlll.a().M() * 16.0;
      double var17 = var15 * var15;
      int var19 = llIIIlIIIIIlIllIIIllllllllIllIlllIlIIlIlllIlIIIlIIIIIIlIIlIllIlIIIIlIllIIIIIllIIIIlll.c().j() & 16777215;
      int var20 = RangesKt.coerceIn((int)(llIIIlIIIIIlIllIIIllllllllIllIlllIlIIlIlllIlIIIlIIIIIIlIIlIllIlIIIIlIllIIIIIllIIIIlll.d().n() * 255.0F), 0, 255);
      int var21 = RangesKt.coerceIn((int)(llIIIlIIIIIlIllIIIllllllllIllIlllIlIIlIlllIlIIIlIIIIIIlIIlIllIlIIIIlIllIIIIIllIIIIlll.f().n() * 255.0F), 0, 255);
      float var22 = llIIIlIIIIIlIllIIIllllllllIllIlllIlIIlIlllIlIIIlIIIIIIlIIlIllIlIIIIlIllIIIIIllIIIIlll.e().n();
      int var23 = RangesKt.coerceIn((int)(llIIIlIIIIIlIllIIIllllllllIllIlllIlIIlIlllIlIIIlIIIIIIlIIlIllIlIIIIlIllIIIIIllIIIIlll.g().n() * 255.0F), 0, 255);

      this.a(var3.length);
      IntRef var24 = new IntRef();
      AABB[] var25 = this.llIIllIIllIlIIlIIllllIlIlIIllIlIIIlIIlIIIIlIIIIllIllllIIlIIlllIllIllIlIllIIlllIlIlIlI;
      for (int var26 = 0, var27 = var3.length; var26 < var27; var26++) {
         AABB var28 = var3[var26];
         double var29 = (var28.minX + var28.maxX) * 0.5 - var9;
         double var31 = (var28.minY + var28.maxY) * 0.5 - var11;
         double var33 = (var28.minZ + var28.maxZ) * 0.5 - var13;
         if (!(var29 * var29 + var31 * var31 + var33 * var33 > var17) && me.octo.client.utils.llllIllllllIllllIlIlllllllIllIIlIlllIIIlllllllIlIIIlIIIlIIIIllIIllllIlIlIIIllIIlIIIlI.a(var28)) {
            var25[var24.element] = var28;
            int var35 = var24.element;
            var24.element = var35 + 1;
         }
      }
      if (var24.element == 0) {
         return;
      }

      if (var5 && var20 > 0) {
         int var26 = var20 << 24 | var19;
         int var29 = var24.element;
         int[] var30 = new int[var29];
         for (int var28 = 0; var28 < var29; var28++) {
            var30[var28] = var26;
         }
         IlIIIIIlllIIIIIIIlIlIIIIIIIIIlIllIllllllIlIlIlIllllllIlIIlIIIIlIllIIllIllIIIIlIIIlIII.a(var25, var30, var24.element);
      }
      if (var6 && var21 > 0) {
         int var26 = var21 << 24 | var19;
         lIlIIIllllIllllllllIlIIIllIIIIIIIIlIllllllIIllIlllIIIIIlIllIIIIIIlllIlIllIIIIlIIlllIl.a(var22);
         lIlIIIllllIllllllllIlIIIllIIIIIIIIlIllllllIIllIlllIIIIIlIllIIIIIIlllIlIllIIIIlIIlllIl.a(var1.k(), var27 -> a(var24, var25, var26, var27));
      }
      if (!var7 || var23 <= 0) {
         return;
      }
      int var26 = var23 << 24 | var19;
      PoseStack var27 = var1.k();
      RenderTarget var28 = me.octo.client.utils.lIlIIIlIlIllllllIllllIIIIllIlllIIllIlllIlIIllIlllllllIllIIIIlIIIIIIIIllllIIIlllIlIlII.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII.getMainRenderTarget();
      Intrinsics.checkNotNullExpressionValue(var28, "getMainRenderTarget(...)");
      IIllIlIllIllllIIllllllIIlIlIIIlllIlIIllIllIllIIlIIIlIlIIIllIIIllllIlIIIIllllIIlIlIlIl var29 = IIllIlIllIllllIIllllllIIlIlIIIlllIlIIllIllIllIIlIIIlIlIIIllIIIllllIlIIIIllllIIlIlIlIl.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII;
      Camera var30 = me.octo.client.utils.lIlIIIlIlIllllllIllllIIIIllIlllIIllIlllIlIIllIlllllllIllIIIIlIIIIIIIIllllIIIlllIlIlII.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII.gameRenderer.getMainCamera();
      Intrinsics.checkNotNullExpressionValue(var30, "getMainCamera(...)");
      GL11C.glEnable(2848);
      IIllIlllIlIIllIlIIIlllIIIIIIllllllIIlIIIIlllIIIllllIIIIIIIlIllIllIIIIllIIIlIllIlIIIlI var32 = IIllIlllIlIIllIlIIIlllIIIIIIllllllIIlIIIIlllIIIllllIIIIIIIlIllIllIIIIllIIIlIllIlIIIlI.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.b(var28, var27, var30);
      try {
         switch (lllIIIlIIIlllllIllIIIllllIlIlIIIIllIIlIIIlIlIIlIllIlllIIllIlIlIIlllIIIlIlIIIIIlllllll$llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl[var29.ordinal()]) {
            case 1: {
               IIllIlIllIllllIIllllllIIlIlIIIlllIlIIllIllIllIIlIIIlIlIIIllIIIllllIlIIIIllllIIlIlIlIl var36 = IIllIlIllIllllIIllllllIIlIlIIIlllIlIIllIllIllIIlIIIlIlIIIllIIIllllIlIIIIllllIIlIlIlIl.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII;
               IIllIlIllIllllIIllllllIIlIlIIIlllIlIIllIllIllIIlIIIlIlIIIllIIIllllIlIIIIllllIIlIlIlIl var38 = var32.d();
               var32.a(var36);
               try {
                  PoseStack var43 = var32.b();
                  var43.pushPose();
                  try {
                     Vec3 var47 = var32.c().position();
                     Intrinsics.checkNotNullExpressionValue(var47, "position(...)");
                     var43.translate(-var47.x, -var47.y, -var47.z);
                     VertexConsumer var55 = var32.a(IIIlIIIIlIlllllllllIlIIllIIIIIIIIIIIIlllIIIlIllIIIlIllIllIIIllIIIIlllIlIlIIllIIIIlIIl.llIllIllIllllllIllIlIIIlIllIIlIlIllIllIllIIIllIIlIlIIIllllllllIllIlllllIlIIlIlIlllllI, MapsKt.emptyMap(), MapsKt.emptyMap());
                     try {
                        PoseStack.Pose var56 = var32.b().last();
                        Intrinsics.checkNotNullExpressionValue(var56, "last(...)");
                        Matrix4f var59 = var56.pose();
                        Intrinsics.checkNotNullExpressionValue(var59, "pose(...)");
                        for (int var60 = 0, var61 = var24.element; var60 < var61; var60++) {
                           AABB var62 = var25[var60];
                           Intrinsics.checkNotNull(var62);
                           lIllIlIIIIIIIIlllIIIIlIIIlIlIlIlIlIIIlIIlIIlllIllIIIIlllIIlIIIIlIlllIIIlIIllllIlllllI.b(var55, (Matrix4fc)var59, var62, new llllllIllIlllIllIllllIIllIlllIIIlIIIlllIIllIIIIllIIlllIIlIlIllIllIIIlIllIIIIllIIlIIll(var26), 0, 8, null);
                        }
                     } finally {
                        IIllIlllIlIIllIlIIIlllIIIIIIllllllIIlIIIIlllIIIllllIIIIIIIlIllIllIIIIllIIIlIllIlIIIlI.a(var32, var55, false, 2, null);
                     }
                  } finally {
                     var43.popPose();
                  }
               } finally {
                  var32.a(var38);
               }
               break;
            }
            case 2: {
               IIllIlIllIllllIIllllllIIlIlIIIlllIlIIllIllIllIIlIIIlIlIIIllIIIllllIlIIIIllllIIlIlIlIl var36 = IIllIlIllIllllIIllllllIIlIlIIIlllIlIIllIllIllIIlIIIlIlIIIllIIIllllIlIIIIllllIIlIlIlIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl;
               IIllIlIllIllllIIllllllIIlIlIIIlllIlIIllIllIllIIlIIIlIlIIIllIIIllllIlIIIIllllIIlIlIlIl var38 = var32.d();
               var32.a(var36);
               try {
                  PoseStack var43 = var32.b();
                  var43.pushPose();
                  try {
                     Vec3 var47 = var32.c().position();
                     Intrinsics.checkNotNullExpressionValue(var47, "position(...)");
                     var43.translate(-var47.x, -var47.y, -var47.z);
                     VertexConsumer var55 = var32.a(IIIlIIIIlIlllllllllIlIIllIIIIIIIIIIIIlllIIIlIllIIIlIllIllIIIllIIIIlllIlIlIIllIIIIlIIl.llIllIllIllllllIllIlIIIlIllIIlIlIllIllIllIIIllIIlIlIIIllllllllIllIlllllIlIIlIlIlllllI, MapsKt.emptyMap(), MapsKt.emptyMap());
                     try {
                        PoseStack.Pose var56 = var32.b().last();
                        Intrinsics.checkNotNullExpressionValue(var56, "last(...)");
                        Matrix4f var59 = var56.pose();
                        Intrinsics.checkNotNullExpressionValue(var59, "pose(...)");
                        for (int var60 = 0, var61 = var24.element; var60 < var61; var60++) {
                           AABB var62 = var25[var60];
                           Intrinsics.checkNotNull(var62);
                           lIllIlIIIIIIIIlllIIIIlIIIlIlIlIlIlIIIlIIlIIlllIllIIIIlllIIlIIIIlIlllIIIlIIllllIlllllI.b(var55, (Matrix4fc)var59, var62, new llllllIllIlllIllIllllIIllIlllIIIlIIIlllIIllIIIIllIIlllIIlIlIllIllIIIlIllIIIIllIIlIIll(var26), 0, 8, null);
                        }
                     } finally {
                        IIllIlllIlIIllIlIIIlllIIIIIIllllllIIlIIIIlllIIIllllIIIIIIIlIllIllIIIIllIIIlIllIlIIIlI.a(var32, var55, false, 2, null);
                     }
                  } finally {
                     var43.popPose();
                  }
               } finally {
                  var32.a(var38);
               }
               break;
            }
            default:
               throw new NoWhenBranchMatchedException();
         }
      } finally {
         var32.f();
         GL11C.glDisable(2848);
      }
   }

   private final void ai() {
      int[] var1 = lIIllIIIIIllIIlIlIlIIllIIIlIIIIlllIIlIlIIIIIlIllIlIllIlIIllllIIIlIIlIIIIIlIIIIlIIIIll.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.g();
      KeySetView<Long, Boolean> var10000 = this.lIIlIlIlIllIlIIIlllIllllIllIIlllllIlIlIIlIIlIIlIIlllIlllIIllIIlllIIIIIlIIIIIlIlllllIl;
      Intrinsics.checkNotNullExpressionValue(var10000, "blocks");
      long[] var2 = CollectionsKt.toLongArray(var10000);
      if (var1 != null ? var2.length == 0 : var2.length != 0) {
         this.IIllIlIlIlIIlIIIlIIIIlIlIllllIlIlIIIIlIIlIIlIIlllIllllllIlIIIlIllIllIlllIlIllIllIllIl = new AABB[0];
         return;
      }
      AABB[] var3 = new AABB[var2.length];
      for (int var4 = 0, var5 = var2.length; var4 < var5; var4++) {
         long var6 = var2[var4];
         int var8 = BlockPos.getX(var6);
         int var9 = BlockPos.getY(var6);
         int var10 = BlockPos.getZ(var6);
         var3[var4] = new AABB(var8, var9, var10, var8 + 1.0, var9 + 1.0, var10 + 1.0);
      }
      this.IIllIlIlIlIIlIIIlIIIIlIlIllllIlIlIIIIlIIlIIlIIlllIllllllIlIIIlIllIllIlllIlIllIllIllIl = var3;
   }

   private static final boolean a(BlockState var0) {
      short var10001 = 13997;
      byte var10002 = -122;
      Intrinsics.checkNotNullParameter(var0, "it");
      return IIlIIIIlIIIIlllllIlIIlIIllIIlIIllllIlllIlIIlIIlIllIIIIlIlIllIlIIlIlIlIIlIIIIlllIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl
         .k(var0);
   }

   private static final Unit a(
      int var0, int var1, ArrayList<Long> var2, ClientLevel var3,
      IlllIIlIlIlIlIIIlIIIllllIlIIlIIlllIIlllllIIIlIIllIlllIIllllIlIIIlIIlIIlllllIIlIIIllII var4, HashSet<Long> var5
   ) {
      int[] var6 = lIIllIIIIIllIIlIlIlIIllIIIlIIIIlllIIlIlIIIIIlIllIlIllIlIIllllIIIlIIlIIIIIlIIIIlIIIIll.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.g();
      try {
         int var7 = RangesKt.coerceAtLeast(var0 - var1, 31);
         int var8 = RangesKt.coerceAtMost(var0 + var1, 189);
         boolean var9 = false;
         Iterator<Long> var10 = var2.iterator();
         Intrinsics.checkNotNullExpressionValue(var10, "iterator(...)");
         while (var10.hasNext()) {
            Object var10000 = var10.next();
            Intrinsics.checkNotNullExpressionValue(var10000, "next(...)");
            long var11 = ((Number)var10000).longValue();
            int var13 = ChunkPos.getX(var11);
            int var14 = ChunkPos.getZ(var11);
            if (var6 != null && !var3.getChunkSource().hasChunk(var13, var14)) {
               continue;
            }
            LevelChunk var15 = var3.getChunk(var13, var14);
            Intrinsics.checkNotNullExpressionValue(var15, "getChunk(...)");
            boolean var10001 = var4.IIllIlIIIIlIllllllllllIlIIllIIIIllIlIllIlllIIlIIlIIIIIlIlIIlIlIIlIllIllIIIIIllllIlIIl.remove(var11);
            if (var6 != null && var10001) {
               var4.a(var13, var14);
            }
            int var16 = var6 != null ? var13 << 4 : (var10001 ? 1 : 0);
            int var17 = var14 << 4;
            for (int var18 = 0, var19 = var15.getSections().length; var18 < var19; var18++) {
               LevelChunkSection var20 = var15.getSections()[var18];
               Intrinsics.checkNotNullExpressionValue(var20, "get(...)");
               if (var6 == null) {
                  break;
               }
               if (var20.hasOnlyAir()) {
                  continue;
               }
               int var21 = var15.getMinY() + var18 * 16;
               if (var21 + 15 < var7 || var21 > var8) {
                  continue;
               }
               PalettedContainer<BlockState> var22 = var20.getStates();
               Intrinsics.checkNotNullExpressionValue(var22, "getStates(...)");
               if (!var22.maybeHas(IlllIIlIlIlIlIIIlIIIllllIlIIlIIlllIIlllllIIIlIIllIlllIIllllIlIIIlIIlIIlllllIIlIIIllII::a)) {
                  continue;
               }
               for (int var23 = 0; var23 < 16; var23++) {
                  for (int var24 = 0; var24 < 16; var24++) {
                     for (int var25 = 0; var25 < 16; var25++) {
                        int var26 = var21 + var25;
                        if (var26 < var7 || var26 > var8) {
                           continue;
                        }
                        Object var10002 = var22.get(var23, var25, var24);
                        Intrinsics.checkNotNullExpressionValue(var10002, "get(...)");
                        BlockState var27 = (BlockState)var10002;
                        if (IIlIIIIlIIIIlllllIlIIlIIllIIlIIllllIlllIlIIlIIlIllIIIIlIlIllIlIIlIlIlIIlIIIIlllIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.k(var27) && var4.lIIlIlIlIllIlIIIlllIllllIllIIlllllIlIlIIlIIlIIlIIlllIlllIIllIIlllIIIIIlIIIIIlIlllllIl.add(BlockPos.asLong(var16 + var23, var26, var17 + var24))) {
                           var9 = true;
                        }
                     }
                  }
               }
            }
            var4.lIlIIIlIlIllllIlIIllIIllIIIIllllIIlIIlllIlIIIlIIlIIIlllIlIllIIlIllllIIIlIlIllIIllIlll.add(var11);
            if (var6 == null) {
               break;
            }
         }

         Iterable<Long> var11 = var4.lIlIIIlIlIllllIlIIllIIllIIIIllllIIlIIlllIlIIIlIIlIIIlllIlIllIIlIllllIIIlIlIllIIllIlll;
         Intrinsics.checkNotNullExpressionValue(var11, "scannedChunks");
         Collection<Long> var14 = new ArrayList<>();
         for (Long var18 : var11) {
            if (var6 == null) {
               var14 = var5;
               break;
            }
            if (!var5.contains(var18)) {
               var14.add(var18);
            }
         }
         List<Long> var10b = (List<Long>)var14;
         boolean var10000 = ((Collection<?>)var10b).isEmpty();
         if (var6 != null ? !var10000 : var10000) {
            var4.a(var10b);
            var9 = true;
         }
         if (var9) {
            var4.ai();
         }
      } finally {
         var4.llIIlIIIlIlIlIIIllIlIlllllllllIllIlIlIIIlIlIllIllIIIllIIlllllIIllIlIIlIllllIlIllIlllI = false;
      }
      return Unit.INSTANCE;
   }

   private static final Unit a(IntRef var0, AABB[] var1, int var2, IIllIlllIlIIllIlIIIlllIIIIIIllllllIIlIIIIlllIIIllllIIIIIIIlIllIllIIIIllIIIlIllIlIIIlI var3) {
      Intrinsics.checkNotNullParameter(var3, "$this$paintOutlineMask");
      int[] var4 = lIIllIIIIIllIIlIlIlIIllIIIlIIIIlllIIlIlIIIIIlIllIlIllIlIIllllIIIlIIlIIIIIlIIIIlIIIIll.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.g();
      for (int var5 = 0, var6 = var0.element; var5 < var6; var5++) {
         AABB var7 = var1[var5];
         Intrinsics.checkNotNull(var7);
         lllIIIlIIIlllllIllIIIllllIlIlIIIIllIIlIIIlIlIIlIllIlllIIllIlIlIIlllIIIlIlIIIIIlllllll.a(var3, var7, new llllllIllIlllIllIllllIIllIlllIIIlIIIlllIIllIIIIllIIlllIIlIlIllIllIIIlIllIIIIllIIlIIll(var2), null, 0, 0, 0.0F, 56, null);
         if (var4 == null) {
            break;
         }
      }
      return Unit.INSTANCE;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static {
      char[] var20 = null; // PX-FIX
   pxClinit: {
      String[] var5 = new String[32];
      int var3 = 0;
      String var2 = "Ò\u0099ôs\u0082dýÚa\u001bU\u008f/z+®MjJø4_&ËrñÉO9ÿ+$8¥Iáì\r\u008aWÿ¦¿\u0014Ì;/IAÅ\u0007\u0006±pÔ+Zô\u0012_G·ËD\u0019\u0005·~\u0013@ùM\u0085Y¯M\u0090\u0004]\rê.\tul\u009f\u0013ï[P=Ô\t6Z÷Õâ\u0083ñ&à\fR\u0016C@ÕÁÂ\u0082¿v'Z\t\u0096àª\u0006#ùÉiç\u0007/ª\u0094E(Ê\u008a\u0005Iñ&OP\u0005¶\u0085?\u001fð\u0005\u0088à\u001emW\u0003\u0004¥\u009e\u000eÖ.\u009bJ\u009bnÙ_v\u009aÞé¹²\r\u0095\u00ad0\u009a\u0087ö|Å9\t\u0083Í_\rût#£ßÇ^Û\\ð/òÊ\u0016´\u000fýÕ\u00807Ó´q\u0016¹\u0007U\u009c\u008e\u001cý\u0005xå6\t\r«ãÛ0;Æ\\a=\u0002\u0003¬O\u0018L\u0091Õ\u0011\bB\u008cÍKlcb\u001b\u007f\u00ad_<\u0015Q®PEÓÉ\t\u008b\nß\u0001ç*Q\u0013ô\u000eZ\u009b\nü©¸\u009f\u0085¾ÁÇ\u0082\u009aß\b+¤9ÒÚ´0Ç\rÇ\u0087'6îí´¤\nií´\u0080\u0006O\u0088\u000b4¡\u0017\u0012\t\u008e}ý\u00107.\u009c\u0085BOï,\u0081ñ/X\u0080\b\u0098\u009eO\u0095\u0014\\éÚ\u0002 ù\r-Æ'÷e[ p²¿ò\u001bq";
      int var4 = "Ò\u0099ôs\u0082dýÚa\u001bU\u008f/z+®MjJø4_&ËrñÉO9ÿ+$8¥Iáì\r\u008aWÿ¦¿\u0014Ì;/IAÅ\u0007\u0006±pÔ+Zô\u0012_G·ËD\u0019\u0005·~\u0013@ùM\u0085Y¯M\u0090\u0004]\rê.\tul\u009f\u0013ï[P=Ô\t6Z÷Õâ\u0083ñ&à\fR\u0016C@ÕÁÂ\u0082¿v'Z\t\u0096àª\u0006#ùÉiç\u0007/ª\u0094E(Ê\u008a\u0005Iñ&OP\u0005¶\u0085?\u001fð\u0005\u0088à\u001emW\u0003\u0004¥\u009e\u000eÖ.\u009bJ\u009bnÙ_v\u009aÞé¹²\r\u0095\u00ad0\u009a\u0087ö|Å9\t\u0083Í_\rût#£ßÇ^Û\\ð/òÊ\u0016´\u000fýÕ\u00807Ó´q\u0016¹\u0007U\u009c\u008e\u001cý\u0005xå6\t\r«ãÛ0;Æ\\a=\u0002\u0003¬O\u0018L\u0091Õ\u0011\bB\u008cÍKlcb\u001b\u007f\u00ad_<\u0015Q®PEÓÉ\t\u008b\nß\u0001ç*Q\u0013ô\u000eZ\u009b\nü©¸\u009f\u0085¾ÁÇ\u0082\u009aß\b+¤9ÒÚ´0Ç\rÇ\u0087'6îí´¤\nií´\u0080\u0006O\u0088\u000b4¡\u0017\u0012\t\u008e}ý\u00107.\u009c\u0085BOï,\u0081ñ/X\u0080\b\u0098\u009eO\u0095\u0014\\éÚ\u0002 ù\r-Æ'÷e[ p²¿ò\u001bq"
         .length();
      char var1 = '\t';
      int var8 = -1;

      label52:
      while (true) {
         byte var10000 = 43;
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
                     case 0 -> 53;
                     case 1 -> 118;
                     case 2 -> 75;
                     case 3 -> 39;
                     case 4 -> 14;
                     case 5 -> 71;
                     default -> 33;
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
                     f = var5;
                     g = new String[32];
                     lllIlIIIIIllIIIIlllIlllIIIlllIllllIIIlIIlIlIIlllIIIIIlIllIlIlIlllIlIIlllIIlIlIIlllIlI = new IlllIIlIlIlIlIIIlIIIllllIlIIlIIlllIIlllllIIIlIIllIlllIIllllIlIIIlIIlIIlllllIIlIIIllII.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll(
                        (kotlin.jvm.internal.DefaultConstructorMarker) null
                     );
                     IllIIlllIIIlllllIlIIIllllIllIIlIIIIIlIIIIIIlIlllllllIIIlllIIllllIlIlIlIIlIlIIlllIllll = new IlllIIlIlIlIlIIIlIIIllllIlIIlIIlllIIlllllIIIlIIllIlllIIllllIlIIIlIIlIIlllllIIlIIIllII();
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

                  var2 = "\u000bT¤.ªéì\u001f\u00918?´Vc\røåYã¸ÎçYùO\néå";
                  var4 = "\u000bT¤.ªéì\u001f\u00918?´Vc\røåYã¸ÎçYùO\néå".length();
                  var1 = 14;
                  var8 = -1;
            }

            var10000 = 92;
            var10001 = var2.substring(++var8, var8 + var1);
            var10002 = 0;
         }
      }
   }
}

   private static NoWhenBranchMatchedException a(NoWhenBranchMatchedException var0) {
      return var0;
   }

   private static String d(int var0, int var1) {
      int var2 = (var0 ^ 14001) & 65535;
      if (g[var2] == null) {
         char[] var3 = f[var2].toCharArray();

         short var4 = switch (var3[0] & 0xFF) {
            case 0 -> 183;
            case 1 -> 224;
            case 2 -> 172;
            case 3 -> 10;
            case 4 -> 119;
            case 5 -> 138;
            case 6 -> 170;
            case 7 -> 133;
            case 8 -> 65;
            case 9 -> 237;
            case 10 -> 176;
            case 11 -> 209;
            case 12 -> 157;
            case 13 -> 162;
            case 14 -> 12;
            case 15 -> 147;
            case 16 -> 3;
            case 17 -> 64;
            case 18 -> 59;
            case 19 -> 233;
            case 20 -> 167;
            case 21 -> 238;
            case 22 -> 21;
            case 23 -> 36;
            case 24 -> 33;
            case 25 -> 202;
            case 26 -> 87;
            case 27 -> 210;
            case 28 -> 97;
            case 29 -> 152;
            case 30 -> 235;
            case 31 -> 92;
            case 32 -> 185;
            case 33 -> 24;
            case 34 -> 228;
            case 35 -> 115;
            case 36 -> 18;
            case 37 -> 144;
            case 38 -> 100;
            case 39 -> 143;
            case 40 -> 35;
            case 41 -> 134;
            case 42 -> 45;
            case 43 -> 218;
            case 44 -> 4;
            case 45 -> 163;
            case 46 -> 30;
            case 47 -> 174;
            case 48 -> 106;
            case 49 -> 254;
            case 50 -> 50;
            case 51 -> 141;
            case 52 -> 184;
            case 53 -> 31;
            case 54 -> 178;
            case 55 -> 62;
            case 56 -> 139;
            case 57 -> 8;
            case 58 -> 182;
            case 59 -> 121;
            case 60 -> 122;
            case 61 -> 110;
            case 62 -> 47;
            case 63 -> 76;
            case 64 -> 195;
            case 65 -> 149;
            case 66 -> 19;
            case 67 -> 66;
            case 68 -> 116;
            case 69 -> 54;
            case 70 -> 41;
            case 71 -> 72;
            case 72 -> 140;
            case 73 -> 20;
            case 74 -> 165;
            case 75 -> 255;
            case 76 -> 102;
            case 77 -> 42;
            case 78 -> 175;
            case 79 -> 248;
            case 80 -> 203;
            case 81 -> 44;
            case 82 -> 126;
            case 83 -> 227;
            case 84 -> 22;
            case 85 -> 159;
            case 86 -> 204;
            case 87 -> 189;
            case 88 -> 83;
            case 89 -> 164;
            case 90 -> 219;
            case 91 -> 9;
            case 92 -> 142;
            case 93 -> 86;
            case 94 -> 177;
            case 95 -> 241;
            case 96 -> 39;
            case 97 -> 91;
            case 98 -> 94;
            case 99 -> 253;
            case 100 -> 180;
            case 101 -> 166;
            case 102 -> 49;
            case 103 -> 236;
            case 104 -> 211;
            case 105 -> 206;
            case 106 -> 111;
            case 107 -> 71;
            case 108 -> 137;
            case 109 -> 109;
            case 110 -> 79;
            case 111 -> 67;
            case 112 -> 34;
            case 113 -> 53;
            case 114 -> 95;
            case 115 -> 55;
            case 116 -> 193;
            case 117 -> 37;
            case 118 -> 226;
            case 119 -> 124;
            case 120 -> 197;
            case 121 -> 199;
            case 122 -> 29;
            case 123 -> 118;
            case 124 -> 132;
            case 125 -> 108;
            case 126 -> 127;
            case 127 -> 99;
            case 128 -> 151;
            case 129 -> 104;
            case 130 -> 25;
            case 131 -> 239;
            case 132 -> 194;
            case 133 -> 229;
            case 134 -> 173;
            case 135 -> 158;
            case 136 -> 169;
            case 137 -> 251;
            case 138 -> 40;
            case 139 -> 68;
            case 140 -> 190;
            case 141 -> 252;
            case 142 -> 27;
            case 143 -> 90;
            case 144 -> 244;
            case 145 -> 1;
            case 146 -> 51;
            case 147 -> 181;
            case 148 -> 81;
            case 149 -> 7;
            case 150 -> 168;
            case 151 -> 113;
            case 152 -> 70;
            case 153 -> 154;
            case 154 -> 249;
            case 155 -> 23;
            case 156 -> 232;
            case 157 -> 63;
            case 158 -> 223;
            case 159 -> 243;
            case 160 -> 105;
            case 161 -> 61;
            case 162 -> 136;
            case 163 -> 56;
            case 164 -> 2;
            case 165 -> 221;
            case 166 -> 89;
            case 167 -> 179;
            case 168 -> 220;
            case 169 -> 146;
            case 170 -> 0;
            case 171 -> 74;
            case 172 -> 246;
            case 173 -> 234;
            case 174 -> 85;
            case 175 -> 230;
            case 176 -> 84;
            case 177 -> 77;
            case 178 -> 107;
            case 179 -> 200;
            case 180 -> 198;
            case 181 -> 245;
            case 182 -> 52;
            case 183 -> 103;
            case 184 -> 11;
            case 185 -> 222;
            case 186 -> 117;
            case 187 -> 242;
            case 188 -> 46;
            case 189 -> 225;
            case 190 -> 186;
            case 191 -> 188;
            case 192 -> 155;
            case 193 -> 205;
            case 194 -> 208;
            case 195 -> 125;
            case 196 -> 148;
            case 197 -> 101;
            case 198 -> 17;
            case 199 -> 6;
            case 200 -> 96;
            case 201 -> 15;
            case 202 -> 38;
            case 203 -> 32;
            case 204 -> 130;
            case 205 -> 161;
            case 206 -> 216;
            case 207 -> 215;
            case 208 -> 129;
            case 209 -> 150;
            case 210 -> 171;
            case 211 -> 214;
            case 212 -> 120;
            case 213 -> 57;
            case 214 -> 114;
            case 215 -> 26;
            case 216 -> 240;
            case 217 -> 16;
            case 218 -> 82;
            case 219 -> 43;
            case 220 -> 98;
            case 221 -> 112;
            case 222 -> 14;
            case 223 -> 212;
            case 224 -> 192;
            case 225 -> 217;
            case 226 -> 75;
            case 227 -> 201;
            case 228 -> 207;
            case 229 -> 131;
            case 230 -> 13;
            case 231 -> 5;
            case 232 -> 156;
            case 233 -> 135;
            case 234 -> 78;
            case 235 -> 58;
            case 236 -> 160;
            case 237 -> 88;
            case 238 -> 60;
            case 239 -> 187;
            case 240 -> 247;
            case 241 -> 191;
            case 242 -> 145;
            case 243 -> 128;
            case 244 -> 123;
            case 245 -> 69;
            case 246 -> 153;
            case 247 -> 73;
            case 248 -> 93;
            case 249 -> 250;
            case 250 -> 28;
            case 251 -> 196;
            case 252 -> 48;
            case 253 -> 213;
            case 254 -> 80;
            default -> 231;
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

         g[var2] = new String(var3).intern();
      }

      return g[var2];
   }

   public static final class llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll {
      public llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll(kotlin.jvm.internal.DefaultConstructorMarker px) {
         this();
      }

      private llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll() {
      }
   }
}
