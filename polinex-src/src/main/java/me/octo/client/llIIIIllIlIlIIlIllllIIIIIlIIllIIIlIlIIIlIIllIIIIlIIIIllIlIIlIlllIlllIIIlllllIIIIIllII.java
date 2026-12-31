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

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentHashMap.KeySetView;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref.IntRef;
import me.octo.client.events.impl.IIIIlllIlllIllIlllIIlIlIlIIIlIlIlllIlIlIlIIIlIlIllIlllIlIllllIlIlIIllllIllIllIlIIlIIl;
import me.octo.client.events.impl.IlIIIllIllIIIIIIIIllIIIIIlIlIIIlIllIlllIlIlIlIIIllIlIIIlIIlIlIllIllIIlllIlllIllllIlIl;
import me.octo.client.events.impl.llIlIIIIlIlllIIllllIIllIllIIIlIIIIIIIlIIIllIIllIllllllllllIllIIIllIlIlIlIlIIlIIIllIII;
import me.octo.client.events.impl.base.annotations.SubscribeEvent;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.LevelChunk;
import net.minecraft.world.level.chunk.LevelChunkSection;
import net.minecraft.world.level.chunk.PalettedContainer;
import net.minecraft.world.phys.AABB;
import org.jetbrains.annotations.NotNull;
import net.minecraft.core.BlockPos;
import java.util.Collection;
import java.util.HashMap;
import me.octo.client.utils.IIlIIIIlIIIIlllllIlIIlIIllIIlIIllllIlllIlIIlIIlIllIIIIlIlIllIlIIlIlIlIIlIIIIlllIIlIIl;
import me.octo.client.events.impl.IllIIIIIIIlIIlIIIIlIllIIIIlIlIlIlIIIlllllIIllIIIIlIIlIIlIIIlllIlIIIIllIIlIlllllllIIlI;
import java.util.Map;
import kotlin.ranges.RangesKt;

public final class llIIIIllIlIlIIlIllllIIIIIlIIllIIIlIlIIIlIIllIIIIlIIIIllIlIIlIlllIlllIIIlllllIIIIIllII
   extends llIllIlIlIlIllIlIlIIIllIIlllIlIllIIlIIllllIIIlIlIIlllIIIlIllllIlIIIllIIIIIIIIIIIlIlIl {
   @NotNull
   public static llIIIIllIlIlIIlIllllIIIIIlIIllIIIlIlIIIlIIllIIIIlIIIIllIlIIlIlllIlllIIIlllllIIIIIllII.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll lllIlIIIIIllIIIIlllIlllIIIlllIllllIIIlIIlIlIIlllIIIIIlIllIlIlIlllIlIIlllIIlIlIIlllIlI;
   @NotNull
   private final ConcurrentHashMap<Long, Integer> lIIlIlIlIllIlIIIlllIllllIllIIlllllIlIlIIlIIlIIlIIlllIlllIIllIIlllIIIIIlIIIIIlIlllllIl;
   private final KeySetView<Long, Boolean> lIlIIIlIlIllllIlIIllIIllIIIIllllIIlIIlllIlIIIlIIlIIIlllIlIllIIlIllllIIIlIlIllIIllIlll;
   private final KeySetView<Long, Boolean> IIllIlIIIIlIllllllllllIlIIllIIIIllIlIllIlllIIlIIlIIIIIlIlIIlIlIIlIllIllIIIIIllllIlIIl;
   private boolean llIIlIIIlIlIlIIIllIlIlllllllllIllIlIlIIIlIlIllIllIIIllIIlllllIIllIlIIlIllllIlIllIlllI;
   private volatile boolean IllIlllIlIIlIlIllIlllIlIlIIIIIIIllllllIIIIIllIIIlIlIllllIlllIllIllllIllllIlllllIllIIl;
   private volatile boolean IlIlIlIIIIIlIllllllIllIIIIllIlIIlIIIlllllIllIIlIIlIIIllIlIlIIllIlIIllIIllllIlIIllIlIl;
   private long IIllllIllllIIIIllIIlIllIIlIllIlIlllIlIlIlIIIllIllIllIllIlIIIlllIlllIlIllllIlIIlIIllll;
   private int IIllIlIlIlIIlIIIlIIIIlIlIllllIlIlIIIIlIIlIIlIIlllIllllllIlIIIlIllIllIlllIlIllIllIllIl;
   @NotNull
   private volatile AABB[] llIIllIIllIlIIlIIllllIlIlIIllIlIIIlIIlIIIIlIIIIllIllllIIlIIlllIllIllIlIllIIlllIlIlIlI;
   @NotNull
   private volatile int[] IllIIlllIIIlllllIlIIIllllIllIIlIIIIIlIIIIIIlIlllllllIIIlllIIllllIlIlIlIIlIlIIlllIllll;
   @NotNull
   private AABB[] lllllIllllIlIIIIIIlllIIllllllIlIlIIlIIllIIlllllIIlIIIIIIlllllIIllllllllIIIlllIlllllll;
   @NotNull
   private int[] llllllIIIlIlIIIllllIIIIllIIlIlIlIIIlIIlIlIIIlllIlIllIlllIIllIlIIIIIllIlIlIlIlllllllIl;
   @JvmField
   @NotNull
   public static llIIIIllIlIlIIlIllllIIIIIlIIllIIIlIlIIIlIIllIIIIlIIIIllIlIIlIlllIlllIIIlllllIIIIIllII lIIIIIllIllIllIllllIIlllIlIlllIIIlIllIlIlIIIIIIIIlIIllllIIIIIIIllIlIlIIIlIlIllIllIlll;
   @NotNull
   private static int[] IIllIllIlllIlllIIllIlIIlllIlIIlIIIIIIIlIllIlIlIlIIIlIIIlllIIIIlIllIlIlIlllIIIllIllIll;
   private static String[] f;
   private static String[] g;

   private llIIIIllIlIlIIlIllllIIIIIlIIllIIIlIlIIIlIIllIIIIlIIIIllIlIIlIlllIlllIIIlllllIIIIIllII() {
      short var10001 = -1660;
      short var10002 = -18679;
      var10002 = -1612;
      short var10003 = 17191;
      IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll var3 = IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll.lIlIIllIIIIIIIIlIllIllIllIIIlIlllIlIlIllIlIIlllIllIIIllllllIlIlIIlIIIllIIIlIIlIIIIlll;
      short var10004 = -1640;
      short var10005 = -13828;
      IIlIIIIlllIIlIlIIlllllIllllllIIllllIllllIlIlIIllIlIIIIIIIllllIllIIlllIIIIlllIIlllIlll[] var1 = new IIlIIIIlllIIlIlIIlllllIllllllIIllllIllllIlIlIIllIlIIIIIIIllllIllIIlllIIIIlllIIlllIlll[]{
         IIIIlIlIIIIIllIlllllIlIllIIIlllllIIlIllIlllllIlIlIllIllIlIlllllllllllllIllIlIIlIIlIlI.a(),
         IIIIlIlIIIIIllIlllllIlIllIIIlllllIIlIllIlllllIlIlIllIllIlIlllllllllllllIllIlIIlIIlIlI.b(),
         IIIIlIlIIIIIllIlllllIlIllIIIlllllIIlIllIlllllIlIlIllIllIlIlllllllllllllIllIlIIlIIlIlI.c(),
         IIIIlIlIIIIIllIlllllIlIllIIIlllllIIlIllIlllllIlIlIllIllIlIlllllllllllllIllIlIIlIIlIlI.d(),
         IIIIlIlIIIIIllIlllllIlIllIIIlllllIIlIllIlllllIlIlIllIllIlIlllllllllllllIllIlIIlIIlIlI.e(),
         IIIIlIlIIIIIllIlllllIlIllIIIlllllIIlIllIlllllIlIlIllIllIlIlllllllllllllIllIlIIlIIlIlI.f(),
         IIIIlIlIIIIIllIlllllIlIllIIIlllllIIlIllIlllllIlIlIllIllIlIlllllllllllllIllIlIIlIIlIlI.g(),
         IIIIlIlIIIIIllIlllllIlIllIIIlllllIIlIllIlllllIlIlIllIllIlIlllllllllllllIllIlIIlIIlIlI.h()
      };
      super("Gemstone ESP", "Scans and highlights gemstone blocks", var3, "Visuals", var1);
      this.lIIlIlIlIllIlIIIlllIllllIllIIlllllIlIlIIlIIlIIlIIlllIlllIIllIIlllIIIIIlIIIIIlIlllllIl = new ConcurrentHashMap<>();
      this.lIlIIIlIlIllllIlIIllIIllIIIIllllIIlIIlllIlIIIlIIlIIIlllIlIllIIlIllllIIIlIlIllIIllIlll = ConcurrentHashMap.newKeySet();
      this.IIllIlIIIIlIllllllllllIlIIllIIIIllIlIllIlllIIlIIlIIIIIlIlIIlIlIIlIllIllIIIIIllllIlIIl = ConcurrentHashMap.newKeySet();
      this.llIIllIIllIlIIlIIllllIlIlIIllIlIIIlIIlIIIIlIIIIllIllllIIlIIlllIllIllIlIllIIlllIlIlIlI = new AABB[0];
      this.IllIIlllIIIlllllIlIIIllllIllIIlIIIIIlIIIIIIlIlllllllIIIlllIIllllIlIlIlIIlIlIIlllIllll = new int[0];
      this.lllllIllllIlIIIIIIlllIIllllllIlIlIIlIIllIIlllllIIlIIIIIIlllllIIllllllllIIIlllIlllllll = new AABB[256];
      this.llllllIIIlIlIIIllllIIIIllIIlIlIlIIIlIIlIlIIIlllIlIllIlllIIllIlIIIIIllIlIlIlIlllllllIl = new int[256];
   }

   private final void a(int var1) {
      String var2 = lIIllIlllllllIIlIllIIIIIIllIlIlllIIIIlIIlIllIlllIllIllIlIlllIlIIlIIIlIIIlllIIllllIIIl.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll.l();
      int var3 = this.lllllIllllIlIIIIIIlllIIllllllIlIlIIlIIllIIlllllIIlIIIIIIlllllIIllllllllIIIlllIlllllll.length;
      if (var2 == null) {
         if (var3 >= var1) {
            return;
         }
         var3 = this.lllllIllllIlIIIIIIlllIIllllllIlIlIIlIIllIIlllllIIlIIIIIIlllllIIllllllllIIIlllIlllllll.length;
      }
      while (var3 < var1) {
         var3 *= 2;
         if (var2 != null) {
            return;
         }
      }
      this.lllllIllllIlIIIIIIlllIIllllllIlIlIIlIIllIIlllllIIlIIIIIIlllllIIllllllllIIIlllIlllllll = new AABB[var3];
      this.llllllIIIlIlIIIllllIIIIllIIlIlIlIIIlIIlIlIIIlllIlIllIlllIIllIlIIIIIllIlIlIlIlllllllIl = new int[var3];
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
      short var10001 = -1635;
      short var10002 = 26652;
      Intrinsics.checkNotNullParameter(var1, "event");
      this.ag();
   }

   private final void ag() {
      this.lIIlIlIlIllIlIIIlllIllllIllIIlllllIlIlIIlIIlIIlIIlllIlllIIllIIlllIIIIIlIIIIIlIlllllIl.clear();
      this.lIlIIIlIlIllllIlIIllIIllIIIIllllIIlIIlllIlIIIlIIlIIIlllIlIllIIlIllllIIIlIlIllIIllIlll.clear();
      this.IIllIlIIIIlIllllllllllIlIIllIIIIllIlIllIlllIIlIIlIIIIIlIlIIlIlIIlIllIllIIIIIllllIlIIl.clear();
      this.llIIllIIllIlIIlIIllllIlIlIIllIlIIIlIIlIIIIlIIIIllIllllIIlIIlllIllIllIlIllIIlllIlIlIlI = new AABB[0];
      this.IllIIlllIIIlllllIlIIIllllIllIIlIIIIIlIIIIIIlIlllllllIIIlllIIllllIlIlIlIIlIlIIlllIllll = new int[0];
      this.llIIlIIIlIlIlIIIllIlIlllllllllIllIlIlIIIlIlIllIllIIIllIIlllllIIllIlIIlIllllIlIllIlllI = false;
      this.IlIlIlIIIIIlIllllllIllIIIIllIlIIlIIIlllllIllIIlIIlIIIllIlIlIIllIlIIllIIllllIlIIllIlIl = false;
   }

   @SubscribeEvent
   public final void a(@NotNull llIlIIIIlIlllIIllllIIllIllIIIlIIIIIIIlIIIllIIllIllllllllllIllIIIllIlIlIlIlIIlIIIllIII var1) {
      String var2 = lIIllIlllllllIIlIllIIIIIIllIlIlllIIIIlIIlIllIlllIllIllIlIlllIlIIlIIIlIIIlllIIllllIIIl.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll.l();
      Intrinsics.checkNotNullParameter(var1, "event");
      if (var2 != null) {
         return;
      }
      LocalPlayer var3 = this.ap().player;
      if (var3 == null) {
         return;
      }
      ClientLevel var4 = this.ap().level;
      if (var4 == null) {
         return;
      }
      this.a(var4);
      if (this.IllIlllIlIIlIlIllIlllIlIlIIIIIIIllllllIIIIIllIIIlIlIllllIlllIllIllllIllllIlllllIllIIl) {
         return;
      }

      int var5 = IIIIlIlIIIIIllIlllllIlIllIIIlllllIIlIllIlllllIlIlIllIllIlIlllllllllllllIllIlIIlIIlIlI.a().M();
      if (var5 != this.IIllIlIlIlIIlIIIlIIIIlIlIllllIlIlIIIIlIIlIIlIIlllIllllllIlIIIlIllIllIlllIlIllIllIllIl) {
         this.IIllIlIlIlIIlIIIlIIIIlIlIllllIlIlIIIIlIIlIIlIIlllIllllllIlIIIlIllIllIlllIlIllIllIllIl = var5;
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

      this.IllIlllIlIIlIlIllIlllIlIlIIIIIIIllllllIIIIIllIIIlIlIllllIlllIllIllllIllllIlllllIllIIl = true;
      int var14 = var3.blockPosition().getY();
      boolean var15 = IIIIlIlIIIIIllIlllllIlIllIIIlllllIIlIllIlllllIlIlIllIllIlIlllllllllllllIllIlIIlIIlIlI.b().ae();
      int var16 = var5 * 16;
      llIIIIllIlIlIIlIllllIIIIIlIIllIIIlIlIIIlIIllIIIIlIIIIllIlIIlIlllIlllIIIlllllIIIIIllII var17 = this;
      me.octo.client.utils.IIIlIIIIlIlIIllIIIIIlIlllIIIIlllIllllIllllIllllIIllllIlIIIlIlIIIIIIlllIIIlllIllIIIlII.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.a(() -> a(var14, var16, var12, var4, var17, var15, var13));
   }

   private final void a(ClientLevel var1) {
      String var2 = lIIllIlllllllIIlIllIIIIIIllIlIlllIIIIlIIlIllIlllIllIllIlIlllIlIIlIIIlIIIlllIIllllIIIl.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll.l();
      boolean var3 = this.lIIlIlIlIllIlIIIlllIllllIllIIlllllIlIlIIlIIlIIlIIlllIlllIIllIIlllIIIIIlIIIIIlIlllllIl.isEmpty();
      if (var2 == null) {
         if (var3) {
            return;
         }
         var3 = IIIIlIlIIIIIllIlllllIlIllIIIlllllIIlIllIlllllIlIlIllIllIlIlllllllllllllIllIlIIlIIlIlI.b().ae();
      }
      boolean var4 = false;
      BlockPos.MutableBlockPos var5 = new BlockPos.MutableBlockPos();
      Iterator<Map.Entry<Long, Integer>> var6 = this.lIIlIlIlIllIlIIIlllIllllIllIIlllllIlIlIIlIIlIIlIIlllIlllIIllIIlllIIIIIlIIIIIlIlllllIl.entrySet().iterator();
      while (var6.hasNext()) {
         Object var10000 = var6.next();
         Intrinsics.checkNotNullExpressionValue(var10000, "next(...)");
         Map.Entry<Long, Integer> var7 = (Map.Entry<Long, Integer>)var10000;
         Object var10001 = var7.getKey();
         Intrinsics.checkNotNullExpressionValue(var10001, "<get-key>(...)");
         long var8 = ((Number)var10001).longValue();
         var5.set(BlockPos.getX(var8), BlockPos.getY(var8), BlockPos.getZ(var8));
         BlockState var10 = var1.getBlockState(var5);
         Intrinsics.checkNotNullExpressionValue(var10, "getBlockState(...)");
         int var11 = this.b(var10, var3);
         if (var2 != null) {
            var4 = var11 != 0;
            break;
         }
         if (var11 < 0) {
            var6.remove();
            var4 = true;
         } else {
            Integer var12 = var7.getValue();
            if (var12 == null || var11 != var12.intValue()) {
               var7.setValue(var11);
               var4 = true;
            }
         }
      }
      if (var4) {
         this.IlIlIlIIIIIlIllllllIllIIIIllIlIIlIIIlllllIllIIlIIlIIIllIlIlIIllIlIIllIIllllIlIIllIlIl = true;
      }
   }

   private final void a(int var1, int var2) {
      int var4 = var1 << 4;
      String var3 = lIIllIlllllllIIlIllIIIIIIllIlIlllIIIIlIIlIllIlllIllIllIlIlllIlIIlIIIlIIIlllIIllllIIIl.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll.l();
      int var5 = var4 + 15;
      int var6 = var2 << 4;
      int var7 = var6 + 15;
      Iterator<Long> var8 = this.lIIlIlIlIllIlIIIlllIllllIllIIlllllIlIlIIlIIlIIlIIlllIlllIIllIIlllIIIIIlIIIIIlIlllllIl.keySet().iterator();
      Intrinsics.checkNotNullExpressionValue(var8, "iterator(...)");
      while (var8.hasNext()) {
         Long var9 = var8.next();
         Intrinsics.checkNotNull(var9);
         int var10 = BlockPos.getX(var9);
         int var11 = BlockPos.getZ(var9);
         if (var4 <= var10 && (var3 != null || var10 <= var5) && var6 <= var11 && (var3 != null || var11 <= var7)) {
            var8.remove();
            if (var3 != null) {
               break;
            }
         }
      }
   }

   private final void a(List<Long> var1) {
      String var10000 = lIIllIlllllllIIlIllIIIIIIllIlIlllIIIIlIIlIllIlllIllIllIlIlllIlIIlIIIlIIIlllIIllllIIIl.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll.l();
      Iterator var3 = var1.iterator();
      String var2 = var10000;

      while (var3.hasNext()) {
         long var4 = ((Number)var3.next()).longValue();
         this.lIlIIIlIlIllllIlIIllIIllIIIIllllIIlIIlllIlIIIlIIlIIIlllIlIllIIlIllllIIIlIlIllIIllIlll.remove(var4);
         this.a(ChunkPos.getX(var4), ChunkPos.getZ(var4));
         if (var2 != null) {
            break;
         }
      }
   }

   @SubscribeEvent
   public final void a(@NotNull me.octo.client.events.impl.IllIIIIIIIlIIlIIIIlIllIIIIlIlIlIlIIIlllllIIllIIIIlIIlIIlIIIlllIlIIIIllIIlIlllllllIIlI var1) {
      String var2 = lIIllIlllllllIIlIllIIIIIIllIlIlllIIIIlIIlIllIlllIllIllIlIlllIlIIlIIIlIIIlllIIllllIIIl.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll.l();
      Intrinsics.checkNotNullParameter(var1, "event");
      if (var2 != null) {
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
      boolean var5 = IIIIlIlIIIIIllIlllllIlIllIIIlllllIIlIllIlllllIlIlIllIllIlIlllllllllllllIllIlIIlIIlIlI.b().ae();
      long var6 = var3.asLong();
      int var8 = this.b(var4, var5);
      if (var8 >= 0) {
         ((Map<Long, Integer>)this.lIIlIlIlIllIlIIIlllIllllIllIIlllllIlIlIIlIIlIIlIIlllIlllIIllIIlllIIIIIlIIIIIlIlllllIl).put(var6, var8);
      } else {
         this.lIIlIlIlIllIlIIIlllIllllIllIIlllllIlIlIIlIIlIIlIIlllIlllIIllIIlllIIIIIlIIIIIlIlllllIl.remove(var6);
      }
      this.IIllIlIIIIlIllllllllllIlIIllIIIIllIlIllIlllIIlIIlIIIIIlIlIIlIlIIlIllIllIIIIIllllIlIIl.add(ChunkPos.pack(var3.getX() >> 4, var3.getZ() >> 4));
      this.IlIlIlIIIIIlIllllllIllIIIIllIlIIlIIIlllllIllIIlIIlIIIllIlIlIIllIlIIllIIllllIlIIllIlIl = true;
   }

   @SubscribeEvent
   public final void a(@NotNull IlIIIllIllIIIIIIIIllIIIIIlIlIIIlIllIlllIlIlIlIIIllIlIIIlIIlIlIllIllIIlllIlllIllllIlIl var1) {
      String var2 = lIIllIlllllllIIlIllIIIIIIllIlIlllIIIIlIIlIllIlllIllIllIlIlllIlIIlIIIlIIIlllIIllllIIIl.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll.l();
      Intrinsics.checkNotNullParameter(var1, "event");
      Minecraft var10000 = this.ap();
      if (var2 == null) {
         if (var10000.level == null) {
            return;
         }
         var10000 = this.ap();
      }
      if (var10000.player == null) {
         return;
      }
      if (var2 == null && this.IlIlIlIIIIIlIllllllIllIIIIllIlIIlIIIlllllIllIIlIIlIIIllIlIlIIllIlIIllIIllllIlIIllIlIl && !this.IllIlllIlIIlIlIllIlllIlIlIIIIIIIllllllIIIIIllIIIlIlIllllIlllIllIllllIllllIlllllIllIIl) {
         long var3 = System.currentTimeMillis();
         if (var3 - this.IIllllIllllIIIIllIIlIllIIlIllIlIlllIlIlIlIIIllIllIllIllIlIIIlllIlllIlIllllIlIIlIIllll > 500L) {
            this.IlIlIlIIIIIlIllllllIllIIIIllIlIIlIIIlllllIllIIlIIlIIIllIlIlIIllIlIIllIIllllIlIIllIlIl = false;
            this.IIllllIllllIIIIllIIlIllIIlIllIlIlllIlIlIlIIIllIllIllIllIlIIIlllIlllIlIllllIlIIlIIllll = var3;
            this.ah();
         }
      }

      AABB[] var3 = this.llIIllIIllIlIIlIIllllIlIlIIllIlIIIlIIlIIIIlIIIIllIllllIIlIIlllIllIllIlIllIIlllIlIlIlI;
      int[] var4 = this.IllIIlllIIIlllllIlIIIllllIllIIlIIIIIlIIIIIIlIlllllllIIIlllIIllllIlIlIlIIlIlIIlllIllll;
      if (var2 == null ? var3.length == 0 : var3.length != 0) {
         return;
      }
      String var5 = IIIIlIlIIIIIllIlllllIlIllIIIlllllIIlIllIlllllIlIlIllIllIlIlllllllllllllIllIlIIlIIlIlI.c().B();
      boolean var6 = Intrinsics.areEqual(var5, "Fill") || var2 == null && Intrinsics.areEqual(var5, "Fill + Outline");
      boolean var7 = Intrinsics.areEqual(var5, "Outline") || var2 == null && Intrinsics.areEqual(var5, "Fill + Outline");
      boolean var8 = Intrinsics.areEqual(var5, "Chams");
      if (var2 != null) {
         return;
      }
      LocalPlayer var9 = this.ap().player;
      if (var9 == null) {
         return;
      }
      double var10 = var9.getX();
      double var12 = var9.getY();
      double var14 = var9.getZ();
      double var16 = (double)IIIIlIlIIIIIllIlllllIlIllIIIlllllIIlIllIlllllIlIlIllIllIlIlllllllllllllIllIlIIlIIlIlI.a().M() * 16.0;
      double var18 = var16 * var16;
      int var20 = RangesKt.coerceIn((int)(IIIIlIlIIIIIllIlllllIlIllIIIlllllIIlIllIlllllIlIlIllIllIlIlllllllllllllIllIlIIlIIlIlI.d().n() * 255.0F), 0, 255);
      int var21 = RangesKt.coerceIn((int)(IIIIlIlIIIIIllIlllllIlIllIIIlllllIIlIllIlllllIlIlIllIllIlIlllllllllllllIllIlIIlIIlIlI.f().n() * 255.0F), 0, 255);
      float var22 = IIIIlIlIIIIIllIlllllIlIllIIIlllllIIlIllIlllllIlIlIllIllIlIlllllllllllllIllIlIIlIIlIlI.e().n();
      int var23 = RangesKt.coerceIn((int)(IIIIlIlIIIIIllIlllllIlIllIIIlllllIIlIllIlllllIlIlIllIllIlIlllllllllllllIllIlIIlIIlIlI.g().n() * 255.0F), 0, 255);

      this.a(var3.length);
      IntRef var24 = new IntRef();
      AABB[] var25 = this.lllllIllllIlIIIIIIlllIIllllllIlIlIIlIIllIIlllllIIlIIIIIIlllllIIllllllllIIIlllIlllllll;
      int[] var26 = this.llllllIIIlIlIIIllllIIIIllIIlIlIlIIIlIIlIlIIIlllIlIllIlllIIllIlIIIIIllIlIlIlIlllllllIl;
      for (int var27 = 0, var28 = var3.length; var27 < var28; var27++) {
         AABB var29 = var3[var27];
         double var30 = (var29.minX + var29.maxX) * 0.5 - var10;
         double var32 = (var29.minY + var29.maxY) * 0.5 - var12;
         double var34 = (var29.minZ + var29.maxZ) * 0.5 - var14;
         if (!(var30 * var30 + var32 * var32 + var34 * var34 > var18) && me.octo.client.utils.llllIllllllIllllIlIlllllllIllIIlIlllIIIlllllllIlIIIlIIIlIIIIllIIllllIlIlIIIllIIlIIIlI.a(var29)) {
            var25[var24.element] = var29;
            var26[var24.element] = var4[var27];
            int var36 = var24.element;
            var24.element = var36 + 1;
         }
      }
      if (var24.element == 0) {
         return;
      }

      if (var6 && var20 > 0) {
         int var29 = var24.element;
         int[] var30 = new int[var29];
         for (int var28 = 0; var28 < var29; var28++) {
            var30[var28] = var20 << 24 | var26[var28];
         }
         IlIIIIIlllIIIIIIIlIlIIIIIIIIIlIllIllllllIlIlIlIllllllIlIIlIIIIlIllIIllIllIIIIlIIIlIII.a(var25, var30, var24.element);
      }
      if (var7 && var21 > 0) {
         lIlIIIllllIllllllllIlIIIllIIIIIIIIlIllllllIIllIlllIIIIIlIllIIIIIIlllIlIllIIIIlIIlllIl.a(var22);
         lIlIIIllllIllllllllIlIIIllIIIIIIIIlIllllllIIllIlllIIIIIlIllIIIIIIlllIlIllIIIIlIIlllIl.a(var1.k(), var27 -> a(var24, var25, var21, var26, var27));
      }
      if (!var8 || var23 <= 0) {
         return;
      }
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
                           lIllIlIIIIIIIIlllIIIIlIIIlIlIlIlIlIIIlIIlIIlllIllIIIIlllIIlIIIIlIlllIIIlIIllllIlllllI.b(var55, (Matrix4fc)var59, var62, new llllllIllIlllIllIllllIIllIlllIIIlIIIlllIIllIIIIllIIlllIIlIlIllIllIIIlIllIIIIllIIlIIll(var23 << 24 | var26[var60]), 0, 8, null);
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
                           lIllIlIIIIIIIIlllIIIIlIIIlIlIlIlIlIIIlIIlIIlllIllIIIIlllIIlIIIIlIlllIIIlIIllllIlllllI.b(var55, (Matrix4fc)var59, var62, new llllllIllIlllIllIllllIIllIlllIIIlIIIlllIIllIIIIllIIlllIIlIlIllIllIIIlIllIIIIllIIlIIll(var23 << 24 | var26[var60]), 0, 8, null);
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

   private final void ah() {
      String var1 = lIIllIlllllllIIlIllIIIIIIllIlIlllIIIIlIIlIllIlllIllIllIlIlllIlIIlIIIlIIIlllIIllllIIIl.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll.l();
      HashMap<Long, Integer> var2 = new HashMap<>(this.lIIlIlIlIllIlIIIlllIllllIllIIlllllIlIlIIlIIlIIlIIlllIlllIIllIIlllIIIIIlIIIIIlIlllllIl);
      boolean var10000 = var2.isEmpty();
      int var3;
      if (var1 == null) {
         if (var10000) {
            this.llIIllIIllIlIIlIIllllIlIlIIllIlIIIlIIlIIIIlIIIIllIllllIIlIIlllIllIllIlIllIIlllIlIlIlI = new AABB[0];
            this.IllIIlllIIIlllllIlIIIllllIllIIlIIIIIlIIIIIIlIlllllllIIIlllIIllllIlIlIlIIlIlIIlllIllll = new int[0];
            return;
         }
         var3 = var2.size();
      } else {
         var3 = var10000 ? 1 : 0;
      }
      AABB[] var4 = new AABB[var3];
      int[] var5 = new int[var3];
      int var6 = 0;
      for (Map.Entry<Long, Integer> var8 : ((Map<Long, Integer>)var2).entrySet()) {
         Long var9 = var8.getKey();
         Integer var10 = var8.getValue();
         Intrinsics.checkNotNull(var9);
         int var11 = BlockPos.getX(var9);
         int var12 = BlockPos.getY(var9);
         int var13 = BlockPos.getZ(var9);
         var4[var6] = new AABB(var11, var12, var13, var11 + 1.0, var12 + 1.0, var13 + 1.0);
         int[] var10001 = IIllIllIlllIlllIIllIlIIlllIlIIlIIIIIIIlIllIlIlIlIIIlIIIlllIIIIlIllIlIlIlllIIIllIllIll;
         Intrinsics.checkNotNull(var10);
         var5[var6] = var10001[var10];
         var6++;
         if (var1 != null) {
            return;
         }
      }
      this.llIIllIIllIlIIlIIllllIlIlIIllIlIIIlIIlIIIIlIIIIllIllllIIlIIlllIllIllIlIllIIlllIlIlIlI = var4;
      this.IllIIlllIIIlllllIlIIIllllIllIIlIIIIIlIIIIIIlIlllllllIIIlllIIllllIlIlIlIIlIlIIlllIllll = var5;
   }

   private final boolean a(BlockState var1, boolean var2) {
      String var3 = lIIllIlllllllIIlIllIIIIIIllIlIlllIIIIlIIlIllIlllIllIllIlIlllIlIIlIIIlIIIlllIIllllIIIl.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll.l();
      if (var3 != null) {
         return var2;
      }
      if (!var2 && var1.getBlock() instanceof net.minecraft.world.level.block.StainedGlassPaneBlock) {
         return false;
      }
      return IIlIIIIlIIIIlllllIlIIlIIllIIlIIllllIlllIlIIlIIlIllIIIIlIlIllIlIIlIlIlIIlIIIIlllIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.B(var1)
         || IIlIIIIlIIIIlllllIlIIlIIllIIlIIllllIlllIlIIlIIlIllIIIIlIlIllIlIIlIlIlIIlIIIIlllIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.s(var1)
         || IIlIIIIlIIIIlllllIlIIlIIllIIlIIllllIlllIlIIlIIlIllIIIIlIlIllIlIIlIlIlIIlIIIIlllIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.t(var1)
         || IIlIIIIlIIIIlllllIlIIlIIllIIlIIllllIlllIlIIlIIlIllIIIIlIlIllIlIIlIlIlIIlIIIIlllIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.u(var1)
         || IIlIIIIlIIIIlllllIlIIlIIllIIlIIllllIlllIlIIlIIlIllIIIIlIlIllIlIIlIlIlIIlIIIIlllIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.v(var1)
         || IIlIIIIlIIIIlllllIlIIlIIllIIlIIllllIlllIlIIlIIlIllIIIIlIlIllIlIIlIlIlIIlIIIIlllIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.r(var1)
         || IIlIIIIlIIIIlllllIlIIlIIllIIlIIllllIlllIlIIlIIlIllIIIIlIlIllIlIIlIlIlIIlIIIIlllIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.w(var1)
         || IIlIIIIlIIIIlllllIlIIlIIllIIlIIllllIlllIlIIlIIlIllIIIIlIlIllIlIIlIlIlIIlIIIIlllIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.x(var1)
         || IIlIIIIlIIIIlllllIlIIlIIllIIlIIllllIlllIlIIlIIlIllIIIIlIlIllIlIIlIlIlIIlIIIIlllIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.z(var1)
         || IIlIIIIlIIIIlllllIlIIlIIllIIlIIllllIlllIlIIlIIlIllIIIIlIlIllIlIIlIlIlIIlIIIIlllIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.A(var1)
         || IIlIIIIlIIIIlllllIlIIlIIllIIlIIllllIlllIlIIlIIlIllIIIIlIlIllIlIIlIlIlIIlIIIIlllIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.y(var1)
         || IIlIIIIlIIIIlllllIlIIlIIllIIlIIllllIlllIlIIlIIlIllIIIIlIlIllIlIIlIlIlIIlIIIIlllIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.q(var1);
   }

   private final int b(BlockState param1, boolean param2) {
      String var3 = lIIllIlllllllIIlIllIIIIIIllIlIlllIIIIlIIlIllIlllIllIllIlIlllIlIIlIIIlIIIlllIIllllIIIl.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll.l();
      if (var3 != null) {
         return param2 ? 1 : 0;
      }
      if (!param2 && param1.getBlock() instanceof net.minecraft.world.level.block.StainedGlassPaneBlock) {
         return -1;
      }
      if (IIlIIIIlIIIIlllllIlIIlIIllIIlIIllllIlllIlIIlIIlIllIIIIlIlIllIlIIlIlIlIIlIIIIlllIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.B(param1)
            && IIIIlIlIIIIIllIlllllIlIllIIIlllllIIlIllIlllllIlIlIllIllIlIlllllllllllllIllIlIIlIIlIlI.h().b("Ruby")) {
         return 0;
      }
      if (IIlIIIIlIIIIlllllIlIIlIIllIIlIIllllIlllIlIIlIIlIllIIIIlIlIllIlIIlIlIlIIlIIIIlllIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.s(param1)
            && IIIIlIlIIIIIllIlllllIlIllIIIlllllIIlIllIlllllIlIlIllIllIlIlllllllllllllIllIlIIlIIlIlI.h().b("Amber")) {
         return 1;
      }
      if (IIlIIIIlIIIIlllllIlIIlIIllIIlIIllllIlllIlIIlIIlIllIIIIlIlIllIlIIlIlIlIIlIIIIlllIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.t(param1)
            && IIIIlIlIIIIIllIlllllIlIllIIIlllllIIlIllIlllllIlIlIllIllIlIlllllllllllllIllIlIIlIIlIlI.h().b("Sapphire")) {
         return 2;
      }
      if (IIlIIIIlIIIIlllllIlIIlIIllIIlIIllllIlllIlIIlIIlIllIIIIlIlIllIlIIlIlIlIIlIIIIlllIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.u(param1)
            && IIIIlIlIIIIIllIlllllIlIllIIIlllllIIlIllIlllllIlIlIllIllIlIlllllllllllllIllIlIIlIIlIlI.h().b("Jade")) {
         return 3;
      }
      if (IIlIIIIlIIIIlllllIlIIlIIllIIlIIllllIlllIlIIlIIlIllIIIIlIlIllIlIIlIlIlIIlIIIIlllIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.v(param1)
            && IIIIlIlIIIIIllIlllllIlIllIIIlllllIIlIllIlllllIlIlIllIllIlIlllllllllllllIllIlIIlIIlIlI.h().b("Amethyst")) {
         return 4;
      }
      if (IIlIIIIlIIIIlllllIlIIlIIllIIlIIllllIlllIlIIlIIlIllIIIIlIlIllIlIIlIlIlIIlIIIIlllIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.r(param1)
            && IIIIlIlIIIIIllIlllllIlIllIIIlllllIIlIllIlllllIlIlIllIllIlIlllllllllllllIllIlIIlIIlIlI.h().b("Topaz")) {
         return 5;
      }
      if (IIlIIIIlIIIIlllllIlIIlIIllIIlIIllllIlllIlIIlIIlIllIIIIlIlIllIlIIlIlIlIIlIIIIlllIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.w(param1)
            && IIIIlIlIIIIIllIlllllIlIllIIIlllllIIlIllIlllllIlIlIllIllIlIlllllllllllllIllIlIIlIIlIlI.h().b("Jasper")) {
         if (!this.llIIlIIIlIlIlIIIllIlIlllllllllIllIlIlIIIlIlIllIllIIIllIIlllllIIllIlIIlIllllIlIllIlllI) {
            this.llIIlIIIlIlIlIIIllIlIlllllllllIllIlIlIIIlIlIllIllIIIllIIlllllIIllIlIIlIllllIlIllIlllI = true;
            this.ap().execute(llIIIIllIlIlIIlIllllIIIIIlIIllIIIlIlIIIlIIllIIIIlIIIIllIlIIlIlllIlllIIIlllllIIIIIllII::ai);
         }
         return 6;
      }
      if (IIlIIIIlIIIIlllllIlIIlIIllIIlIIllllIlllIlIIlIIlIllIIIIlIlIllIlIIlIlIlIIlIIIIlllIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.x(param1)
            && IIIIlIlIIIIIllIlllllIlIllIIIlllllIIlIllIlllllIlIlIllIllIlIlllllllllllllIllIlIIlIIlIlI.h().b("Aquamarine")) {
         return 7;
      }
      if (IIlIIIIlIIIIlllllIlIIlIIllIIlIIllllIlllIlIIlIIlIllIIIIlIlIllIlIIlIlIlIIlIIIIlllIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.z(param1)
            && IIIIlIlIIIIIllIlllllIlIllIIIlllllIIlIllIlllllIlIlIllIllIlIlllllllllllllIllIlIIlIIlIlI.h().b("Peridot")) {
         return 8;
      }
      if (IIlIIIIlIIIIlllllIlIIlIIllIIlIIllllIlllIlIIlIIlIllIIIIlIlIllIlIIlIlIlIIlIIIIlllIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.A(param1)
            && IIIIlIlIIIIIllIlllllIlIllIIIlllllIIlIllIlllllIlIlIllIllIlIlllllllllllllIllIlIIlIIlIlI.h().b("Onyx")) {
         return 9;
      }
      if (IIlIIIIlIIIIlllllIlIIlIIllIIlIIllllIlllIlIIlIIlIllIIIIlIlIllIlIIlIlIlIIlIIIIlllIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.y(param1)
            && IIIIlIlIIIIIllIlllllIlIllIIIlllllIIlIllIlllllIlIlIllIllIlIlllllllllllllIllIlIIlIIlIlI.h().b("Citrine")) {
         return 10;
      }
      if (IIlIIIIlIIIIlllllIlIIlIIllIIlIIllllIlllIlIIlIIlIllIIIIlIlIllIlIIlIlIlIIlIIIIlllIIlIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.q(param1)
            && IIIIlIlIIIIIllIlllllIlIllIIIlllllIIlIllIlllllIlIlIllIllIlIlllllllllllllIllIlIIlIIlIlI.h().b("Opal")) {
         return 11;
      }
      return -1;
   }

   private static final boolean a(llIIIIllIlIlIIlIllllIIIIIlIIllIIIlIlIIIlIIllIIIIlIIIIllIlIIlIlllIlllIIIlllllIIIIIllII var0, boolean var1, BlockState var2) {
      short var10001 = -1642;
      short var10002 = -26731;
      Intrinsics.checkNotNullParameter(var2, "it");
      return var0.a(var2, var1);
   }

   private static final Unit a(
      int var0, int var1, ArrayList<Long> var2, ClientLevel var3,
      llIIIIllIlIlIIlIllllIIIIIlIIllIIIlIlIIIlIIllIIIIlIIIIllIlIIlIlllIlllIIIlllllIIIIIllII var4, boolean var5, HashSet<Long> var6
   ) {
      String var7 = lIIllIlllllllIIlIllIIIIIIllIlIlllIIIIlIIlIllIlllIllIllIlIlllIlIIlIIIlIIIlllIIllllIIIl.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll.l();
      try {
         int var8 = RangesKt.coerceAtLeast(var0 - var1, 31);
         int var9 = RangesKt.coerceAtMost(var0 + var1, 189);
         boolean var10 = false;
         Iterator<Long> var11 = var2.iterator();
         Intrinsics.checkNotNullExpressionValue(var11, "iterator(...)");
         scan:
         while (var11.hasNext()) {
            Object var10000 = var11.next();
            entry:
            while (true) {
               Intrinsics.checkNotNullExpressionValue(var10000, "next(...)");
               long var12 = ((Number)var10000).longValue();
               int var14 = ChunkPos.getX(var12);
               int var15 = ChunkPos.getZ(var12);
               if (var7 == null && !var3.getChunkSource().hasChunk(var14, var15)) {
                  continue scan;
               }
               LevelChunk var16 = var3.getChunk(var14, var15);
               if (var16 == null) {
                  continue scan;
               }
               boolean var10001 = var4.IIllIlIIIIlIllllllllllIlIIllIIIIllIlIllIlllIIlIIlIIIIIlIlIIlIlIIlIllIllIIIIIllllIlIIl.remove(var12);
               if (var7 == null && var10001) {
                  var4.a(var14, var15);
               }
               int var17 = var7 == null ? var14 << 4 : (var10001 ? 1 : 0);
               int var18 = var15 << 4;
               for (int var19 = 0, var20 = var16.getSections().length; var19 < var20; var19++) {
                  LevelChunkSection var21 = var16.getSections()[var19];
                  if (var7 != null) {
                     var10000 = var21;
                     continue entry;
                  }
                  if (var21 == null || var21.hasOnlyAir()) {
                     continue;
                  }
                  int var22 = var16.getMinY() + var19 * 16;
                  if (var22 + 15 < var8 || var22 > var9) {
                     continue;
                  }
                  PalettedContainer<BlockState> var23 = var21.getStates();
                  Intrinsics.checkNotNullExpressionValue(var23, "getStates(...)");
                  if (!var23.maybeHas(var24 -> a(var4, var5, var24))) {
                     continue;
                  }
                  for (int var24 = 0; var24 < 16; var24++) {
                     for (int var25 = 0; var25 < 16; var25++) {
                        for (int var26 = 0; var26 < 16; var26++) {
                           int var27 = var22 + var26;
                           if (var27 < var8 || var27 > var9) {
                              continue;
                           }
                           Object var10002 = var23.get(var24, var26, var25);
                           Intrinsics.checkNotNullExpressionValue(var10002, "get(...)");
                           BlockState var28 = (BlockState)var10002;
                           int var29 = var4.b(var28, var5);
                           if (var29 >= 0) {
                              ((Map<Long, Integer>)var4.lIIlIlIlIllIlIIIlllIllllIllIIlllllIlIlIIlIIlIIlIIlllIlllIIllIIlllIIIIIlIIIIIlIlllllIl).put(BlockPos.asLong(var17 + var24, var27, var18 + var25), var29);
                              var10 = true;
                           }
                        }
                     }
                  }
               }
               var4.lIlIIIlIlIllllIlIIllIIllIIIIllllIIlIIlllIlIIIlIIlIIIlllIlIllIIlIllllIIIlIlIllIIllIlll.add(var12);
               break;
            }
            if (var7 != null) {
               break;
            }
         }

         Iterable<Long> var12 = var4.lIlIIIlIlIllllIlIIllIIllIIIIllllIIlIIlllIlIIIlIIlIIIlllIlIllIIlIllllIIIlIlIllIIllIlll;
         Intrinsics.checkNotNullExpressionValue(var12, "scannedChunks");
         Collection<Long> var15 = new ArrayList<>();
         for (Long var19 : var12) {
            if (var7 != null) {
               var15 = var6;
               break;
            }
            if (!var6.contains(var19)) {
               var15.add(var19);
            }
         }
         List<Long> var11b = (List<Long>)var15;
         boolean var10000 = ((Collection<?>)var11b).isEmpty();
         if (var7 == null ? !var10000 : var10000) {
            var4.a(var11b);
            var10 = true;
         }
         if (var10) {
            var4.ah();
         }
      } finally {
         var4.IllIlllIlIIlIlIllIlllIlIlIIIIIIIllllllIIIIIllIIIlIlIllllIlllIllIllllIllllIlllllIllIIl = false;
      }
      return Unit.INSTANCE;
   }

   private static final Unit a(IntRef var0, AABB[] var1, int var2, int[] var3, IIllIlllIlIIllIlIIIlllIIIIIIllllllIIlIIIIlllIIIllllIIIIIIIlIllIllIIIIllIIIlIllIlIIIlI var4) {
      String var5 = lIIllIlllllllIIlIllIIIIIIllIlIlllIIIIlIIlIllIlllIllIllIlIlllIlIIlIIIlIIIlllIIllllIIIl.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll.l();
      Intrinsics.checkNotNullParameter(var4, "$this$paintOutlineMask");
      for (int var6 = 0, var7 = var0.element; var6 < var7; var6++) {
         AABB var8 = var1[var6];
         Intrinsics.checkNotNull(var8);
         lllIIIlIIIlllllIllIIIllllIlIlIIIIllIIlIIIlIlIIlIllIlllIIllIlIlIIlllIIIlIlIIIIIlllllll.a(var4, var8, new llllllIllIlllIllIllllIIllIlllIIIlIIIlllIIllIIIIllIIlllIIlIlIllIllIIIlIllIIIIllIIlIIll(var2 << 24 | var3[var6]), null, 0, 0, 0.0F, 56, null);
         if (var5 != null) {
            break;
         }
      }
      return Unit.INSTANCE;
   }

   private static final void ai() {
      short var10000 = -1658;
      short var10001 = -23754;
      me.octo.client.utils.player.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.c("Found a Jasper Gemstone!");
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static {
      char[] var21 = null; // PX-FIX
   pxClinit: {
      String[] var5 = new String[43];
      int var3 = 0;
      String var2 = "µóQ©K»\u001dÆÖ\u000f\u0092Ò\u0099\u000b\u00058\u0000®)È\n\u0089¢(\u0095\u0013Ú ÏbÝ\r'VÀ½\u0010»PO\u0084þlº\u000b\u0007\u0099*Ù\u008bç\u0082²\u0005°o¿Äê\tZÇCàý¿Ì\u0082\u007f\u0004MHÖT\u000eg9\u0016BìTc\u0012Á¦ôw\u001f\\\u0005=ú\fC%\u0002ÿ\u0093\tº`ÀÊ\u008dÉÂL¾\u0007þ)\u0085ì\u0083\u008b!\b¤\u0002\u009d\u000b²¦0F\rßOß\u009eóß,Ã\u000bo\u009d\u00885\u0016\u0087º=;\u0011C?\u0019Ô\u0005Uìa?+PïÔ³v\u0091X\u0004\u0090±pá\u00042$\u009c \tH\u009c×Ñ\u0005ªÓ \u009c\u0007E\u0087\u007f¸ÜÜÊ\u000e¸¶ð\u0001\u007f®\u009bd\u0006[\u0088XÚZ\t]%£¼á4Oó\u000f\t{Å±úÉÏJ\u008c¯\u0004\u008cÍvn\f /Ó n\")\u0013\u0082ëØ`\u0007»QZu³Á\u009a\u0018\rÈ_\nô\u0086gdÏÌv\u0004òü\u0007À¤%\u008eTÓ®¹R\u0018\u00926¨½.~\u0096i0^T\u00adTXg\u0083ÃÖ'\u007f@\\éL\u0006\u0014O÷+&-\b\u0005\u0096ZÌ?ÞR©\bÅ¾ô\u0015(ñb¯\u0004:D\u0085e\u0005\u0098¾\u001d\u008d_\tn\\ZMÞ9¨Ró\r\u001b\u0086kÄ¤ñq¤ \u001cèæ\u009b\rø\u0092\u0017F+¡\u0080®\u009e]/Îc\u0005\u0019\u0002l·\u0013\u0012/é\u001fIÕ\bHXq|\u0089¡]\u0096üõ_\u0083\u0012\u008eÈ+b^\u0085\u0098\u0007õ£ifÁ¨ë2½{\rª«,ë\u0006ÿwÅJã½l#$°\u0083Kî÷\u001aò¹S±\u0015Ûä'ËÌúJ\u0000\u001bª©0ÖCÎ^=\u009c\u0000=·F0QÊ";
      int var4 = "µóQ©K»\u001dÆÖ\u000f\u0092Ò\u0099\u000b\u00058\u0000®)È\n\u0089¢(\u0095\u0013Ú ÏbÝ\r'VÀ½\u0010»PO\u0084þlº\u000b\u0007\u0099*Ù\u008bç\u0082²\u0005°o¿Äê\tZÇCàý¿Ì\u0082\u007f\u0004MHÖT\u000eg9\u0016BìTc\u0012Á¦ôw\u001f\\\u0005=ú\fC%\u0002ÿ\u0093\tº`ÀÊ\u008dÉÂL¾\u0007þ)\u0085ì\u0083\u008b!\b¤\u0002\u009d\u000b²¦0F\rßOß\u009eóß,Ã\u000bo\u009d\u00885\u0016\u0087º=;\u0011C?\u0019Ô\u0005Uìa?+PïÔ³v\u0091X\u0004\u0090±pá\u00042$\u009c \tH\u009c×Ñ\u0005ªÓ \u009c\u0007E\u0087\u007f¸ÜÜÊ\u000e¸¶ð\u0001\u007f®\u009bd\u0006[\u0088XÚZ\t]%£¼á4Oó\u000f\t{Å±úÉÏJ\u008c¯\u0004\u008cÍvn\f /Ó n\")\u0013\u0082ëØ`\u0007»QZu³Á\u009a\u0018\rÈ_\nô\u0086gdÏÌv\u0004òü\u0007À¤%\u008eTÓ®¹R\u0018\u00926¨½.~\u0096i0^T\u00adTXg\u0083ÃÖ'\u007f@\\éL\u0006\u0014O÷+&-\b\u0005\u0096ZÌ?ÞR©\bÅ¾ô\u0015(ñb¯\u0004:D\u0085e\u0005\u0098¾\u001d\u008d_\tn\\ZMÞ9¨Ró\r\u001b\u0086kÄ¤ñq¤ \u001cèæ\u009b\rø\u0092\u0017F+¡\u0080®\u009e]/Îc\u0005\u0019\u0002l·\u0013\u0012/é\u001fIÕ\bHXq|\u0089¡]\u0096üõ_\u0083\u0012\u008eÈ+b^\u0085\u0098\u0007õ£ifÁ¨ë2½{\rª«,ë\u0006ÿwÅJã½l#$°\u0083Kî÷\u001aò¹S±\u0015Ûä'ËÌúJ\u0000\u001bª©0ÖCÎ^=\u009c\u0000=·F0QÊ"
         .length();
      char var1 = 14;
      int var9 = -1;

      label52:
      while (true) {
         byte var10000 = 35;
         String var10001 = var2.substring(++var9, var9 + var1);
         byte var10002 = -1;

         while (true) {
            label47: {
               char[] var25 = var10001.toCharArray();
               int var10004 = var25.length;
               int var6 = 0;
               byte var28 = var10000;
               var21 = var25;
               int var15 = var10004;
               byte var33;
               char[] var37;
               int var10006;
               if (var10004 <= 1) {
                  var37 = var25;
                  var33 = var10000;
                  var10006 = var6;
               } else {
                  var28 = var10000;
                  var15 = var10004;
                  if (var10004 <= var6) {
                     break label47;
                  }

                  var37 = var25;
                  var33 = var10000;
                  var10006 = var6;
               }

               while (true) {
                  var37[var10006] = (char)(var37[var10006] ^ var33 ^ switch (var6 % 7) {
                     case 0 -> 115;
                     case 1 -> 12;
                     case 2 -> 44;
                     case 3 -> 57;
                     case 4 -> 98;
                     case 5 -> 36;
                     default -> 123;
                  });
                  var6++;
                  if (var28 == 0) {
                     var10006 = var28;
                     var37 = var21;
                     var33 = var28;
                  } else {
                     if (var15 <= var6) {
                        break;
                     }

                     var37 = var21;
                     var33 = var28;
                     var10006 = var6;
                  }
               }
            }

            String var30 = new String(var21).intern();
            switch (var10002) {
               case 0:
                  var5[var3++] = var30;
                  if ((var9 += var1) >= var4) {
                     f = var5;
                     g = new String[43];
                     lllIlIIIIIllIIIIlllIlllIIIlllIllllIIIlIIlIlIIlllIIIIIlIllIlIlIlllIlIIlllIIlIlIIlllIlI = new llIIIIllIlIlIIlIllllIIIIIlIIllIIIlIlIIIlIIllIIIIlIIIIllIlIIlIlllIlllIIIlllllIIIIIllII.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll(
                        (kotlin.jvm.internal.DefaultConstructorMarker) null
                     );
                     lIIIIIllIllIllIllllIIlllIlIlllIIIlIllIlIlIIIIIIIIlIIllllIIIIIIIllIlIlIIIlIlIllIllIlll = new llIIIIllIlIlIIlIllllIIIIIlIIllIIIlIlIIIlIIllIIIIlIIIIllIlIIlIlllIlllIIIlllllIIIIIllII();
                     int[] var7 = new int[]{13111085, 16739840, 6730495, 10551087, 7868364, 16765440, 16384250, 3301375, 2643744, 1315860, 8416266, 14474460};
                     IIllIllIlllIlllIIllIlIIlllIlIIlIIIIIIIlIllIlIlIlIIIlIIIlllIIIIlIllIlIlIlllIIIllIllIll = var7;
                     break pxClinit;
                  }

                  var1 = var2.charAt(var9);
                  break;
               default:
                  var5[var3++] = var30;
                  if ((var9 += var1) < var4) {
                     var1 = var2.charAt(var9);
                     continue label52;
                  }

                  var2 = "\u0098õå\u0093Õ\u008a\n³¿ ò\u008aòÎ\r\u0006,\u00946<i\u001d:*1\u009c\u001b*";
                  var4 = "\u0098õå\u0093Õ\u008a\n³¿ ò\u008aòÎ\r\u0006,\u00946<i\u001d:*1\u009c\u001b*".length();
                  var1 = 14;
                  var9 = -1;
            }

            var10000 = 11;
            var10001 = var2.substring(++var9, var9 + var1);
            var10002 = 0;
         }
      }
   }
}

   private static NoWhenBranchMatchedException a(NoWhenBranchMatchedException var0) {
      return var0;
   }

   private static String d(int var0, int var1) {
      int var2 = (var0 ^ -1636) & 65535;
      if (g[var2] == null) {
         char[] var3 = f[var2].toCharArray();

         short var4 = switch (var3[0] & 0xFF) {
            case 0 -> 192;
            case 1 -> 252;
            case 2 -> 217;
            case 3 -> 62;
            case 4 -> 38;
            case 5 -> 110;
            case 6 -> 3;
            case 7 -> 64;
            case 8 -> 214;
            case 9 -> 35;
            case 10 -> 231;
            case 11 -> 246;
            case 12 -> 128;
            case 13 -> 66;
            case 14 -> 163;
            case 15 -> 131;
            case 16 -> 177;
            case 17 -> 112;
            case 18 -> 158;
            case 19 -> 45;
            case 20 -> 67;
            case 21 -> 115;
            case 22 -> 239;
            case 23 -> 5;
            case 24 -> 6;
            case 25 -> 30;
            case 26 -> 49;
            case 27 -> 139;
            case 28 -> 76;
            case 29 -> 203;
            case 30 -> 70;
            case 31 -> 201;
            case 32 -> 223;
            case 33 -> 233;
            case 34 -> 55;
            case 35 -> 174;
            case 36 -> 37;
            case 37 -> 32;
            case 38 -> 29;
            case 39 -> 122;
            case 40 -> 25;
            case 41 -> 114;
            case 42 -> 80;
            case 43 -> 241;
            case 44 -> 96;
            case 45 -> 88;
            case 46 -> 167;
            case 47 -> 1;
            case 48 -> 249;
            case 49 -> 196;
            case 50 -> 219;
            case 51 -> 175;
            case 52 -> 73;
            case 53 -> 54;
            case 54 -> 95;
            case 55 -> 105;
            case 56 -> 248;
            case 57 -> 56;
            case 58 -> 194;
            case 59 -> 187;
            case 60 -> 208;
            case 61 -> 41;
            case 62 -> 60;
            case 63 -> 52;
            case 64 -> 204;
            case 65 -> 151;
            case 66 -> 235;
            case 67 -> 232;
            case 68 -> 218;
            case 69 -> 254;
            case 70 -> 89;
            case 71 -> 59;
            case 72 -> 44;
            case 73 -> 243;
            case 74 -> 185;
            case 75 -> 106;
            case 76 -> 134;
            case 77 -> 173;
            case 78 -> 109;
            case 79 -> 221;
            case 80 -> 156;
            case 81 -> 124;
            case 82 -> 211;
            case 83 -> 189;
            case 84 -> 69;
            case 85 -> 78;
            case 86 -> 108;
            case 87 -> 161;
            case 88 -> 53;
            case 89 -> 160;
            case 90 -> 68;
            case 91 -> 24;
            case 92 -> 216;
            case 93 -> 27;
            case 94 -> 11;
            case 95 -> 164;
            case 96 -> 74;
            case 97 -> 148;
            case 98 -> 40;
            case 99 -> 107;
            case 100 -> 98;
            case 101 -> 236;
            case 102 -> 162;
            case 103 -> 140;
            case 104 -> 15;
            case 105 -> 8;
            case 106 -> 10;
            case 107 -> 159;
            case 108 -> 244;
            case 109 -> 118;
            case 110 -> 136;
            case 111 -> 57;
            case 112 -> 9;
            case 113 -> 83;
            case 114 -> 182;
            case 115 -> 170;
            case 116 -> 171;
            case 117 -> 165;
            case 118 -> 172;
            case 119 -> 206;
            case 120 -> 141;
            case 121 -> 176;
            case 122 -> 17;
            case 123 -> 86;
            case 124 -> 87;
            case 125 -> 240;
            case 126 -> 137;
            case 127 -> 200;
            case 128 -> 145;
            case 129 -> 178;
            case 130 -> 179;
            case 131 -> 23;
            case 132 -> 101;
            case 133 -> 234;
            case 134 -> 245;
            case 135 -> 242;
            case 136 -> 58;
            case 137 -> 104;
            case 138 -> 46;
            case 139 -> 0;
            case 140 -> 65;
            case 141 -> 143;
            case 142 -> 157;
            case 143 -> 19;
            case 144 -> 190;
            case 145 -> 209;
            case 146 -> 227;
            case 147 -> 71;
            case 148 -> 127;
            case 149 -> 220;
            case 150 -> 36;
            case 151 -> 225;
            case 152 -> 81;
            case 153 -> 31;
            case 154 -> 184;
            case 155 -> 186;
            case 156 -> 91;
            case 157 -> 144;
            case 158 -> 215;
            case 159 -> 18;
            case 160 -> 238;
            case 161 -> 191;
            case 162 -> 130;
            case 163 -> 213;
            case 164 -> 224;
            case 165 -> 119;
            case 166 -> 210;
            case 167 -> 180;
            case 168 -> 12;
            case 169 -> 247;
            case 170 -> 4;
            case 171 -> 94;
            case 172 -> 197;
            case 173 -> 202;
            case 174 -> 34;
            case 175 -> 207;
            case 176 -> 47;
            case 177 -> 75;
            case 178 -> 142;
            case 179 -> 250;
            case 180 -> 20;
            case 181 -> 237;
            case 182 -> 50;
            case 183 -> 123;
            case 184 -> 205;
            case 185 -> 13;
            case 186 -> 133;
            case 187 -> 48;
            case 188 -> 100;
            case 189 -> 51;
            case 190 -> 188;
            case 191 -> 113;
            case 192 -> 7;
            case 193 -> 125;
            case 194 -> 146;
            case 195 -> 72;
            case 196 -> 121;
            case 197 -> 155;
            case 198 -> 63;
            case 199 -> 150;
            case 200 -> 39;
            case 201 -> 93;
            case 202 -> 229;
            case 203 -> 16;
            case 204 -> 222;
            case 205 -> 79;
            case 206 -> 230;
            case 207 -> 226;
            case 208 -> 43;
            case 209 -> 111;
            case 210 -> 199;
            case 211 -> 212;
            case 212 -> 84;
            case 213 -> 255;
            case 214 -> 166;
            case 215 -> 22;
            case 216 -> 152;
            case 217 -> 2;
            case 218 -> 85;
            case 219 -> 138;
            case 220 -> 129;
            case 221 -> 92;
            case 222 -> 28;
            case 223 -> 126;
            case 224 -> 116;
            case 225 -> 181;
            case 226 -> 153;
            case 227 -> 193;
            case 228 -> 99;
            case 229 -> 195;
            case 230 -> 77;
            case 231 -> 117;
            case 232 -> 147;
            case 233 -> 135;
            case 234 -> 103;
            case 235 -> 198;
            case 236 -> 154;
            case 237 -> 168;
            case 238 -> 149;
            case 239 -> 169;
            case 240 -> 82;
            case 241 -> 14;
            case 242 -> 251;
            case 243 -> 132;
            case 244 -> 61;
            case 245 -> 183;
            case 246 -> 228;
            case 247 -> 42;
            case 248 -> 120;
            case 249 -> 21;
            case 250 -> 33;
            case 251 -> 253;
            case 252 -> 97;
            case 253 -> 102;
            case 254 -> 26;
            default -> 90;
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
