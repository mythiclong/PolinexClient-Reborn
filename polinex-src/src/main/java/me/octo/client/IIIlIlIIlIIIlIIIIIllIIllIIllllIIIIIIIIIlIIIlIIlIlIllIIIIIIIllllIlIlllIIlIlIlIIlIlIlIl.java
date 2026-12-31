package me.octo.client;

import com.mojang.brigadier.Command;
import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.builder.ArgumentBuilder;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.suggestion.Suggestions;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CompletableFuture;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import me.octo.client.events.impl.base.EventPriority;
import me.octo.client.events.impl.base.annotations.SubscribeEvent;
import me.octo.client.utils.JNIC;
import net.fabricmc.fabric.api.client.command.v2.ClientCommandRegistrationCallback;
import net.fabricmc.fabric.api.client.command.v2.FabricClientCommandSource;
import net.minecraft.commands.CommandBuildContext;
import net.minecraft.network.protocol.Packet;
import org.jetbrains.annotations.NotNull;
import org.reflections.Reflections;

public final class IIIlIlIIlIIIlIIIIIllIIllIIllllIIIIIIIIIlIIIlIIlIlIllIIIIIIIllllIlIlllIIlIlIlIIlIlIlIl {
   @NotNull
   public static IIIlIlIIlIIIlIIIIIllIIllIIllllIIIIIIIIIlIIIlIIlIlIllIIIIIIIllllIlIlllIIlIlIlIIlIlIlIl.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl = new llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll();
   @NotNull
   private final List<IllIIIIIIIlIIlIIIIlIllIIIIlIlIlIlIIIlllllIIllIIIIlIIlIIlIIIlllIlIIIIllIIlIlllllllIIlI> lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII = new ArrayList<>();
   @NotNull
   private final String[] IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl;
   public static char lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI;
   public static IIIlIlIIlIIIlIIIIIllIIllIIllllIIIIIIIIIlIIIlIIlIlIllIIIIIIIllllIlIlllIIlIlIlIIlIlIlIl IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII;
   private static me.octo.client.utils.lllIlIIllIlIIIIIllllIllIlllllIlIIIIIIlIlIllIIlIIlllIllIlllllIIIIIIlIIIIIlIllllIlllIll[] IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI;
   private static String[] a;
   private static String[] b;

   public IIIlIlIIlIIIlIIIIIllIIllIIllllIIIIIIIIIlIIIlIIlIlIllIIIIIIIllllIlIlllIIlIlIlIIlIlIlIl() {
      String[] var1 = new String[1];
      short var10003 = 18623;
      short var10004 = -29516;
      var1[0] = "me.octo.client";
      this.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl = var1;
      // PX-FIX r39: the dispatcher singleton is now initialised on the field itself; the command
      // factory registers with it, which is what the jar's native <clinit> does implicitly.
      IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.a(this);
      // PX-FIX r44: the jar registers its command tree through Fabric's client-command callback
      // (BootstrapMethods #0 -> a(this, CommandDispatcher, CommandBuildContext)). Without this call the
      // commands never reach the chat dispatcher, which is why /pn and /polinex were unknown in game.
      ClientCommandRegistrationCallback.EVENT.register((dispatcher, context) -> a(this, dispatcher, context));
   }

   @NotNull
   public final List<IllIIIIIIIlIIlIIIIlIllIIIIlIlIlIlIIIlllllIIllIIIIlIIlIIlIIIlllIlIIIIllIIlIlllllllIIlI> a() {
      return this.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII;
   }

   public final void b() {
      this.c();
      this.d();
      int var10000 = this.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII.size();
      short var10001 = 18603;
      short var10002 = -22439;
      var10002 = 18561;
      short var10003 = 21118;
      me.octo.client.utils.lllIlIIIIllIIIlIllIllIlIIlIllIIlIlllIIlllIlIllIllIllIIIlllIIlIIIlIIIlIllIlllIIllIIIlI.d(
         "Commands initialized with " + var10000 + " commands"
      );
   }

   private final void c() {
      try {
         for (java.lang.Class var4 : this.e()) {
            if (var4.isAnnotationPresent(me.octo.client.lIIlllllIIIlllIIIllIIlllIllllllIIIIIlllllIIlIIIIIIIlllIlIlIIlIlllIIlIIlIIlIIlllIIlllI.class) && me.octo.client.lIllIllIIlIIlllIIIIIlIIlIlIIIIlIIlIllIIIIIIIIIlIIIIlIIlIlllIIIIIlIIIlIIIIIllIllIlIIIl.class.isAssignableFrom(var4)) {
               try {
                  java.lang.reflect.Constructor var5 = var4.getDeclaredConstructor(new java.lang.Class[0]);
                  var5.setAccessible(true);
                  java.lang.Object var9 = var5.newInstance(new java.lang.Object[0]);
                  kotlin.jvm.internal.Intrinsics.checkNotNull(var9, "null cannot be cast to non-null type me.octo.client.commands.CommandProvider");
                  me.octo.client.lIllIllIIlIIlllIIIIIlIIlIlIIIIlIIlIllIIIIIIIIIlIIIIlIIlIlllIIIIIlIIIlIIIIIllIllIlIIIl var6 = (me.octo.client.lIllIllIIlIIlllIIIIIlIIlIlIIIIlIIlIllIIIIIIIIIlIIIIlIIlIlllIIIIIlIIIlIIIIIllIllIlIIIl) var9;
                  this.a(var6.a());
               } catch (java.lang.Exception var5) {
                  me.octo.client.utils.lllIlIIIIllIIIlIllIllIlIIlIllIIlIlllIIlllIlIllIllIllIIIlllIIlIIIlIIIlIllIlllIIllIIIlI.b("Failed to instantiate command: " + var4.getSimpleName() + ", error: " + var5);
               }
            }
         }
      } catch (java.lang.Exception var2) {
         me.octo.client.utils.lllIlIIIIllIIIlIllIllIlIIlIllIIlIlllIIlllIlIllIllIllIIIlllIIlIIIlIIIlIllIlllIIllIIIlI.b("Failed to scan for commands: " + var2);
      }
   }

   private final void d() {
      me.octo.client.utils.lllIlIIllIlIIIIIllllIllIlllllIlIIIIIIlIlIllIIlIIlllIllIlllllIIIIIIlIIIIIlIllllIlllIll[] var10000 = g();
      Iterator var2 = lIllllIIlIllIIlllIIlIllIIlIlIIllIlIlllIlIIlIIlllIIlIlllIlIlIIlllIllIlIIIIllIlIIlIIIlI.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl
         .a()
         .iterator();
      me.octo.client.utils.lllIlIIllIlIIIIIllllIllIlllllIlIIIIIIlIlIllIIlIIlllIllIlllllIIIIIIlIIIIIlIllllIlllIll[] var1 = var10000;

      while (var2.hasNext()) {
         llIIlllIlIIlllIIllIlIlIIIlIIllIlllIllIlIllIIllIlIllIIIlllIlIllllIIIIIlIIlllIlIIlIlIII var3 = (llIIlllIlIIlllIIllIlIlIIIlIIllIlllIllIlIllIIllIlIllIIIlllIlIllllIIIIIlIIlllIlIIlIlIII)var2.next();

         try {
            if (var1 != null
               || !lIllllIIlIllIIlllIIlIllIIlIlIIllIlIlllIlIIlIIlllIIlIlllIlIlIIlllIllIlIIIIllIlIIlIIIlI.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl
                  .a(var3)) {
               continue;
            }
         } catch (Exception var6) {
            throw (RuntimeException)a(var6);
         }

         try {
            this.a(
               IIIIIIIlllIIllIlllIlllIIlIIIIllIllIlllIlIIllllllIlIIlIIlllIllIllIIlIIlIlIllIlllllIIlI.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl
                  .a(var3, true)
            );
         } catch (Exception var5) {
            String var7 = var3.f();
            short var10002 = 18620;
            short var10003 = 18712;
            var10003 = 18593;
            short var10004 = 28497;
            me.octo.client.utils.lllIlIIIIllIIIlIllIllIlIIlIllIIlIlllIIlllIlIllIllIllIIIlllIIlIIIlIIIlIllIlllIIllIIIlI.b(
               "Failed to register command for editor: " + var7 + ", error: " + var5
            );
            if (var1 != null) {
               break;
            }
         }
      }
   }

   private final List<Class<?>> e() {
      Object[] var2 = new Object[]{ArraysKt.toList(this.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl)};
      Reflections var1 = new Reflections(var2);
      Set var10000 = var1.getTypesAnnotatedWith(lIIlllllIIIlllIIIllIIlllIllllllIIIIIlllllIIlIIIIIIIlllIlIlIIlIlllIIlIIlIIlIIlllIIlllI.class);
      short var10002 = 18566;
      short var10003 = -860;
      Intrinsics.checkNotNullExpressionValue(var10000, "getTypesAnnotatedWith(...)");
      return CollectionsKt.toList(var10000);
   }

   public final void a(@NotNull IllIIIIIIIlIIlIIIIlIllIIIIlIlIlIlIIIlllllIIllIIIIlIIlIIlIIIlllIlIIIIllIIlIlllllllIIlI param1) {
      me.octo.client.utils.lllIlIIllIlIIIIIllllIllIlllllIlIIIIIIlIlIllIIlIIlllIllIlllllIIIIIIlIIIIIlIllllIlllIll[] guard = g();
      Intrinsics.checkNotNullParameter(param1, "command");
      List<IllIIIIIIIlIIlIIIIlIllIIIIlIlIlIlIIIlllllIIllIIIIlIIlIIlIIIlllIlIIIIllIIlIlllllllIIlI> variants;
      boolean empty = param1.c().isEmpty();
      if (guard == null ? !empty : empty) {
         List<IllIIIIIIIlIIlIIIIlIllIIIIlIlIlIlIIIlllllIIllIIIIlIIlIIlIIIlllIlIIIIllIIlIlllllllIIlI> children = new ArrayList<>();
         boolean direct = false;
         for (IllIIIIIIIlIIlIIIIlIllIIIIlIlIlIlIIIlllllIIllIIIIlIIlIIlIIIlllIlIIIIllIIlIlllllllIIlI child : param1.c()) {
            if (guard != null) {
               direct = true;
               break;
            }
            children.addAll(this.b(child));
         }
         variants = direct ? children : CollectionsKt.listOf(
            new IllIIIIIIIlIIlIIIIlIllIIIIlIlIlIlIIIlllllIIllIIIIlIIlIIlIIIlllIlIIIIllIIlIlllllllIIlI(param1.a(), param1.b(), children, param1.d(), param1.e())
         );
      } else {
         variants = this.b(param1);
      }

      for (IllIIIIIIIlIIlIIIIlIllIIIIlIlIlIlIIIlllllIIllIIIIlIIlIIlIIIlllIlIIIIllIIlIlllllllIIlI variant : variants) {
         if (guard != null) {
            return;
         }
         for (IllIIIIIIIlIIlIIIIlIllIIIIlIlIlIlIIIlllllIIllIIIIlIIlIIlIIIlllIlIIIIllIIlIlllllllIIlI existing : this.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII) {
            if (!StringsKt.equals(existing.a().a(), variant.a().a(), true) || existing.b().size() != variant.b().size()) {
               continue;
            }
            Iterable<IllIIIIIIIlIIlIIIIlIllIIIIlIlIlIlIIIlllllIIllIIIIlIIlIIlIIIlllIlIIIIllIIlIlllllllIIlI> oldChildren = existing.c();
            List<kotlin.Pair<String, Integer>> oldSignatures = new ArrayList<>(CollectionsKt.collectionSizeOrDefault(oldChildren, 10));
            for (IllIIIIIIIlIIlIIIIlIllIIIIlIlIlIlIIIlllllIIllIIIIlIIlIIlIIIlllIlIIIIllIIlIlllllllIIlI child : oldChildren) {
               oldSignatures.add(kotlin.TuplesKt.to(child.a().a(), child.b().size()));
            }
            Iterable<IllIIIIIIIlIIlIIIIlIllIIIIlIlIlIlIIIlllllIIllIIIIlIIlIIlIIIlllIlIIIIllIIlIlllllllIIlI> newChildren = variant.c();
            List<kotlin.Pair<String, Integer>> newSignatures = new ArrayList<>(CollectionsKt.collectionSizeOrDefault(newChildren, 10));
            for (IllIIIIIIIlIIlIIIIlIllIIIIlIlIlIlIIIlllllIIllIIIIlIIlIIlIIIlllIlIIIIllIIlIlllllllIIlI child : newChildren) {
               newSignatures.add(kotlin.TuplesKt.to(child.a().a(), child.b().size()));
            }
            if (Intrinsics.areEqual(oldSignatures, newSignatures)) {
               throw new RuntimeException("Command '" + variant.a().a() + "' already registered with same signature");
            }
         }
         this.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII.add(variant);
      }
   }

   private final List<IllIIIIIIIlIIlIIIIlIllIIIIlIlIlIlIIIlllllIIllIIIIlIIlIIlIIIlllIlIIIIllIIlIlllllllIIlI> b(
      IllIIIIIIIlIIlIIIIlIllIIIIlIlIlIlIIIlllllIIllIIIIlIIlIIlIIIlllIlIIIIllIIlIlllllllIIlI param1
   ) {
      java.lang.Iterable<me.octo.client.IlIlIlllllIIlIIIIIllllIIIIlIlIlIIIlIlllIlIlllIIllIIIlIllIllIllIlllIlIllllIIlIlIlllIll> var3 = param1.b();
      me.octo.client.utils.lllIlIIllIlIIIIIllllIllIlllllIlIIIIIIlIlIllIIlIIlllIllIlllllIIIIIIlIIIIIlIllllIlllIll[] var2 = g();
      boolean var4 = var2 == null && var3 instanceof java.util.Collection && ((java.util.Collection<?>)var3).isEmpty();
      if (!var4) {
         var4 = true;
         for (java.lang.Object var5 : var3) {
            if (((me.octo.client.IlIlIlllllIIlIIIIIllllIIIIlIlIlIIIlIlllIlIlllIIllIIIlIllIllIllIlllIlIllllIIlIlIlllIll)var5).d() && var2 == null) {
               var4 = false;
               break;
            }
         }
      }
      if (var4) {
         return kotlin.collections.CollectionsKt.listOf(param1);
      }
      java.util.List<me.octo.client.IlIlIlllllIIlIIIIIllllIIIIlIlIlIIIlIlllIlIlllIIllIIIlIllIllIllIlllIlIllllIIlIlIlllIll> var6 = param1.b();
      int var7 = 0;
      int var8 = -1;
      for (me.octo.client.IlIlIlllllIIlIIIIIllllIIIIlIlIlIIIlIlllIlIlllIIllIIIlIllIllIllIlllIlIllllIIlIlIlllIll var9 : var6) {
         if (var9.d()) {
            var8 = var7;
            break;
         }
         var7++;
      }
      java.util.List<me.octo.client.IlIlIlllllIIlIIIIIllllIIIIlIlIlIIIlIlllIlIlllIIllIIIlIllIllIllIlllIlIllllIIlIlIlllIll> var10 = kotlin.collections.CollectionsKt.take(param1.b(), var8);
      java.util.List<me.octo.client.IlIlIlllllIIlIIIIIllllIIIIlIlIlIIIlIlllIlIlllIIllIIIlIllIllIllIlllIlIllllIIlIlIlllIll> var11 = kotlin.collections.CollectionsKt.drop(param1.b(), var8);
      java.util.List<me.octo.client.IllIIIIIIIlIIlIIIIlIllIIIIlIlIlIlIIIlllllIIllIIIIlIIlIIlIIIlllIlIIIIllIIlIlllllllIIlI> var12 = new java.util.ArrayList<>();
      var12.add(new me.octo.client.IllIIIIIIIlIIlIIIIlIllIIIIlIlIlIlIIIlllllIIllIIIIlIIlIIlIIIlllIlIIIIllIIlIlllllllIIlI(me.octo.client.IIllIlllIllIIlIIIIlIllIIlIlIIlIIlllllIlIlIllIIIllIIIIIIllllllllIIlIIllIIllIIllIlllIll.a(param1.a(), (java.lang.String)null, (java.lang.String)null, (java.util.List<java.lang.String>)null, 7, (java.lang.Object)null), var10, param1.c(), param1.d(), param1.e()));
      int var13 = 1;
      int var14 = var11.size();
      for (; var13 <= var14; var13++) {
         java.lang.Iterable<me.octo.client.IlIlIlllllIIlIIIIIllllIIIIlIlIlIIIlIlllIlIlllIIllIIIlIllIllIllIlllIlIllllIIlIlIlllIll> var15 = kotlin.collections.CollectionsKt.take(var11, var13);
         java.util.Collection<me.octo.client.IlIlIlllllIIlIIIIIllllIIIIlIlIlIIIlIlllIlIlllIIllIIIlIllIllIllIlllIlIllllIIlIlIlllIll> var16 = new java.util.ArrayList<>(kotlin.collections.CollectionsKt.collectionSizeOrDefault(var15, 10));
         for (me.octo.client.IlIlIlllllIIlIIIIIllllIIIIlIlIlIIIlIlllIlIlllIIllIIIlIllIllIllIlllIlIllllIIlIlIlllIll var17 : var15) {
            var16.add(me.octo.client.IlIlIlllllIIlIIIIIllllIIIIlIlIlIIIlIlllIlIlllIIllIIIlIllIllIllIlllIlIllllIIlIlIlllIll.a(var17, (java.lang.String)null, (me.octo.client.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI)null, (me.octo.client.IllIIlIlIlllIIIIllllIIllIlIIIIIllIllIIIllllIlllllIlIlIIlIIlIlIIIlIlIIIIIIlllIllllIIII)null, false, 7, (java.lang.Object)null));
         }
         java.util.List<me.octo.client.IlIlIlllllIIlIIIIIllllIIIIlIlIlIIIlIlllIlIlllIIllIIIlIllIllIllIlllIlIllllIIlIlIlllIll> var18 = kotlin.collections.CollectionsKt.plus(var10, var16);
         var12.add(new me.octo.client.IllIIIIIIIlIIlIIIIlIllIIIIlIlIlIlIIIlllllIIllIIIIlIIlIIlIIIlllIlIIIIllIIlIlllllllIIlI(me.octo.client.IIllIlllIllIIlIIIIlIllIIlIlIIlIIlllllIlIlIllIIIllIIIIIIllllllllIIlIIllIIllIIllIlllIll.a(param1.a(), (java.lang.String)null, (java.lang.String)null, (java.util.List<java.lang.String>)null, 7, (java.lang.Object)null), var18, param1.c(), param1.d(), param1.e()));
      }
      return var12;
   }

   @SubscribeEvent(
      priority = EventPriority.HIGHEST
   )
   @JNIC
   public final void a(@NotNull me.octo.client.events.impl.IIIIIIlIIIlIIIIllIllIlIllIIIIIIlIIIllIllllllIIIllllIlIIlIlIIIlllIIIIllllIIIIlIIIllllI var1) {
      if (var1 == null) {
         throw new IllegalArgumentException("event");
      } else {
         try {
            Class var2 = Class.forName("me.octo.client.utils.llIIIlIIllIIIllIIIlllllllIlIlIlIlIllllIlIIllIIIllIlIlllIIIlllIIlIllIlIlIIIlIllIIIIlII");
            Object var3 = var2.getMethod("a").invoke(null);
            if (!(var3 instanceof Boolean) || !(Boolean)var3) {
               return;
            }

            Packet var4 = var1.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI;
            if (var4 == null) {
               return;
            }

            String var5 = var4.getClass().getName();
            if (var5.indexOf("Chat") < 0 && var5.indexOf("chat") < 0) {
               return;
            }

            String var6 = null;
            String[] var7 = new String[]{"message", "content", "chatMessage"};
            int var8 = 0;

            while (true) {
               if (var8 >= var7.length || var6 != null) {
                  if (var6 == null && var5.indexOf("Command") >= 0) {
                     try {
                        Method var12 = var4.getClass().getMethod("command");
                        Object var13 = var12.invoke(var4);
                        if (var13 != null) {
                           var6 = "/" + String.valueOf(var13);
                        }
                     } catch (Throwable var19) {
                     }
                  }
                  break;
               }

               try {
                  Method var9 = var4.getClass().getMethod(var7[var8]);
                  Object var10 = var9.invoke(var4);
                  if (var10 != null) {
                     var6 = String.valueOf(var10);
                  }
               } catch (Throwable var20) {
               }

               var8++;
            }

            if (var6 == null) {
               return;
            }

            var6 = var6.trim();
            if (var6.length() == 0) {
               return;
            }

            if (var6.startsWith("/") || var6.startsWith(".")) {
               return;
            }

            Object var15 = var2.getMethod("a", String.class).invoke(null, var6);
            if (var15 instanceof Boolean && (Boolean)var15) {
               var1.a(true);
            }
         } catch (Throwable var21) {
            Throwable var16 = var21;

            try {
               System.err.println("IRC packet redirect failed: " + var16);
            } catch (Throwable var18) {
            }
         }
      }
   }

   @SubscribeEvent(
      priority = EventPriority.HIGHEST
   )
   public final void a(@NotNull me.octo.client.events.impl.IlllIlllllIIIlIIllIIIlIlIIlIIIlIlIIIlIllIIIIllllIIIIlIllIllllIlllIlIIlIllIIIlIIIlIlIl param1) {
      Intrinsics.checkNotNullParameter(param1, "event");
      me.octo.client.utils.lllIlIIllIlIIIIIllllIllIlllllIlIIIIIIlIlIllIIlIIlllIllIlllllIIIIIIlIIIIIlIllllIlllIll[] guard = g();
      String text = param1.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI;
      Intrinsics.checkNotNullExpressionValue(text, "command");
      String lower = text.toLowerCase(java.util.Locale.ROOT);
      Intrinsics.checkNotNullExpressionValue(lower, "toLowerCase(...)");
      boolean mode = Intrinsics.areEqual(lower, "chat irc");
      if (guard == null && mode) {
         param1.a(true);
         this.f();
         return;
      }

      String name;
      if (guard == null ? StringsKt.startsWith(lower, "chat ", false) : mode) {
         String channel = lower.substring(5);
         Intrinsics.checkNotNullExpressionValue(channel, "substring(...)");
         channel = StringsKt.trim((CharSequence)channel).toString();
         List<String> channels = CollectionsKt.listOf("all", "party", "guild", "officer", "skyblock-coop", "a", "p", "g", "o", "sbc");
         if (guard != null) {
            name = (String)(Object)channels;
         } else {
            if (channels.contains(channel) && me.octo.client.utils.llIIIlIIllIIIllIIIlllllllIlIlIlIlIllllIlIIllIIIllIlIlllIIIlllIIlIllIlIlIIIlIllIIIIlII.a()) {
               me.octo.client.utils.llIIIlIIllIIIllIIIlllllllIlIlIlIlIllllIlIIllIIIllIlIlllIIIlllIIlIllIlIlIIIlIllIIIIlII.a(false);
               me.octo.client.lIIIlIllIIllIIlllIIIIIIlllIIIlIlIllIIllIlIIIIIllIlIllllIlIlIlIIllIIlIllIlIlIllllllIll.lIlIIIlIlIllllIlIIllIIllIIIIllllIIlIIlllIlIIIlIIlIIIlllIlIllIIlIllllIIIlIlIllIIllIlll.ag();
            }
            text = param1.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI;
            Intrinsics.checkNotNullExpressionValue(text, "command");
            name = StringsKt.split(text, new String[]{" "}, false, 0).get(0);
         }
      } else {
         text = param1.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI;
         Intrinsics.checkNotNullExpressionValue(text, "command");
         name = StringsKt.split(text, new String[]{" "}, false, 0).get(0);
      }

      IllIIIIIIIlIIlIIIIlIllIIIIlIlIlIlIIIlllllIIllIIIIlIIlIIlIIIlllIlIIIIllIIlIlllllllIIlI command = this.a(name);
      if (guard != null || command != null) {
         if (guard == null) {
            param1.a(true);
         }
         text = param1.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI;
         Intrinsics.checkNotNullExpressionValue(text, "command");
         String[] args = CollectionsKt.drop(StringsKt.split(text, new String[]{" "}, false, 0), 1).toArray(new String[0]);
         this.a(name, args);
      }
      if (me.octo.client.utils.lllIlIIllIlIIIIIllllIllIlllllIlIIIIIIlIlIllIIlIIlllIllIlllllIIIIIIlIIIIIlIllllIlllIll.f() == null) {
         b(new me.octo.client.utils.lllIlIIllIlIIIIIllllIllIlllllIlIIIIIIlIlIllIIlIIlllIllIlllllIIIIIIlIIIIIlIllllIlllIll[4]);
      }
   }

   private final void f() {
      me.octo.client.utils.lllIlIIllIlIIIIIllllIllIlllllIlIIIIIIlIlIllIIlIIlllIllIlllllIIIIIIlIIIIIlIllllIlllIll[] guard = g();
      boolean connected = me.octo.client.utils.llIIIlIIllIIIllIIIlllllllIlIlIlIlIllllIlIIllIIIllIlIlllIIIlllIIlIllIlIlIIIlIllIIIIlII.f();
      if (guard == null) {
         if (!connected) {
            me.octo.client.utils.player.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.c("§cYou must connect to IRC first! Use §f/" + me.octo.client.llIllIIllIlIlIIIIllllIlIIIlIllllIlIIIIIIlIllIIIIIllIIlllIIlIlIlIIlllIIIIIIIllIIllIIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.p() + " join");
            return;
         }
         if (me.octo.client.utils.llIIIlIIllIIIllIIIlllllllIlIlIlIlIllllIlIIllIIIllIlIlllIIIlllIIlIllIlIlIIIlIllIIIIlII.a()) {
            me.octo.client.utils.player.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.c("§aYou are already in IRC chat mode!");
            return;
         }
      }
      me.octo.client.utils.llIIIlIIllIIIllIIIlllllllIlIlIlIlIllllIlIIllIIIllIlIlllIIIlllIIlIllIlIlIIIlIllIIIIlII.a(guard == null || connected);
      me.octo.client.utils.player.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.c("§aYou are now chatting in: §fIRC");
      me.octo.client.utils.player.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.c("§7All messages will now go to IRC. Use §f/chat all§7 to return to public chat.");
      me.octo.client.lIIIlIllIIllIIlllIIIIIIlllIIIlIlIllIIllIlIIIIIllIlIllllIlIlIlIIllIIlIllIlIlIllllllIll.lIlIIIlIlIllllIlIIllIIllIIIIllllIIlIIlllIlIIIlIIlIIIlllIlIllIIlIllllIIIlIlIllIIllIlll.ag();
   }

   private final void a(IllIIIIIIIlIIlIIIIlIllIIIIlIlIlIlIIIlllllIIllIIIIlIIlIIlIIIlllIlIIIIllIIlIlllllllIIlI param1, String[] param2) {
      me.octo.client.utils.lllIlIIllIlIIIIIllllIllIlllllIlIIIIIIlIlIllIIlIIlllIllIlllllIIIIIIlIIIIIlIllllIlllIll[] guard = g();
      if (guard == null ? param2.length == 0 : param2.length != 0) {
         if (guard == null && param1.e() != null) {
            llIllIllIlllllIIlIlllIlIllIllIIlllllIlIlIIlIIlllIlIIlIllIlIIIIIIlllIlIIllIIlIIllllIII context = new llIllIllIlllllIIlIlllIlIllIllIIlllllIlIlIIlIIlllIlIIlIllIlIIIIIIlllIlIIllIIlIIllllIII(param1, new Object[0], new String[0]);
            param1.e().invoke(context);
            return;
         }
         Iterable<IllIIIIIIIlIIlIIIIlIllIIIIlIlIlIlIIIlllllIIllIIIIlIIlIIlIIIlllIlIIIIllIIlIlllllllIIlI> children = param1.c();
         List<String> names = new ArrayList<>(CollectionsKt.collectionSizeOrDefault(children, 10));
         String separator = ", ";
         for (IllIIIIIIIlIIlIIIIlIllIIIIlIlIlIlIIIlllllIIllIIIIlIIlIIlIIIlllIlIIIIllIIlIlllllllIIlI child : children) {
            String name = child.a().a();
            if (guard != null) {
               separator = name;
               break;
            }
            names.add(name);
         }
         String joined = CollectionsKt.joinToString(guard == null ? CollectionsKt.distinct(names) : names, separator, "", "", -1, "...", null);
         me.octo.client.utils.player.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.c("§cSubcommand required §7(" + joined + ")");
         return;
      }

      String name = param2[0];
      String[] args = ArraysKt.drop(param2, 1).toArray(new String[0]);
      for (IllIIIIIIIlIIlIIIIlIllIIIIlIlIlIlIIIlllllIIllIIIIlIIlIIlIIIlllIlIIIIllIIlIlllllllIIlI child : param1.c()) {
         if (this.a(child, name, true) && child.b().size() == args.length) {
            this.b(child, args);
            return;
         }
      }
      for (IllIIIIIIIlIIlIIIIlIllIIIIlIlIlIlIIIlllllIIllIIIIlIIlIIlIIIlllIlIIIIllIIlIlllllllIIlI child : param1.c()) {
         if (!this.a(child, name, true)) {
            continue;
         }
         if (!child.c().isEmpty()) {
            this.a(child, args);
            return;
         }
         if (child.b().isEmpty() && child.d() != null) {
            llIllIllIlllllIIlIlllIlIllIllIIlllllIlIlIIlIIlllIlIIlIllIlIIIIIIlllIlIIllIIlIIllllIII context = new llIllIllIlllllIIlIlllIlIllIllIIlllllIlIlIIlIIlllIlIIlIllIlIIIIIIlllIlIIllIIlIIllllIII(child, new Object[0], args);
            child.d().invoke(context);
            return;
         }
         me.octo.client.utils.player.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.c("§cWrong number of arguments for §f" + name + "§c. Expected " + child.b().size() + ", got " + args.length);
         return;
      }
      if (param1.e() != null) {
         llIllIllIlllllIIlIlllIlIllIllIIlllllIlIlIIlIIlllIlIIlIllIlIIIIIIlllIlIIllIIlIIllllIII context = new llIllIllIlllllIIlIlllIlIllIllIIlllllIlIlIIlIIlllIlIIlIllIlIIIIIIlllIlIIllIIlIIllllIII(param1, new Object[0], param2);
         param1.e().invoke(context);
         return;
      }
      me.octo.client.utils.player.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.c("§cUnknown subcommand: §f" + name);
   }

   private final void b(IllIIIIIIIlIIlIIIIlIllIIIIlIlIlIlIIIlllllIIllIIIIlIIlIIlIIIlllIlIIIIllIIlIlllllllIIlI param1, String[] param2) {
      me.octo.client.utils.lllIlIIllIlIIIIIllllIllIlllllIlIIIIIIlIlIllIIlIIlllIllIlllllIIIIIIlIIIIIlIllllIlllIll[] guard = g();
      if (guard != null) {
         return;
      }
      kotlin.jvm.functions.Function1<llIllIllIlllllIIlIlllIlIllIllIIlllllIlIlIIlIIlllIlIIlIllIlIIIIIIlllIlIIllIIlIIllllIII, kotlin.Unit> executor = param1.d();
      if (executor == null) {
         return;
      }
      if (param2.length != param1.b().size()) {
         IllIIIIIIIlIIlIIIIlIllIIIIlIlIlIlIIIlllllIIllIIIIlIIlIIlIIIlllIlIIIIllIIlIlllllllIIlI variant = this.a(param1, param2.length);
         if (variant != null) {
            this.b(variant, param2);
            return;
         }
         me.octo.client.utils.player.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.c("§cExpected " + param1.b().size() + " arguments, got " + param2.length);
         return;
      }
      List<Object> parsed = new ArrayList<>();
      int count = param1.b().size();
      for (int i = 0; i < count; i++) {
         IlIlIlllllIIlIIIIIllllIIIIlIlIlIIIlIlllIlIlllIIllIIIlIllIllIllIlllIlIllllIIlIlIlllIll arg = param1.b().get(i);
         String token = param2[i];
         if (!arg.b().b(token)) {
            me.octo.client.utils.player.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.c("§cInvalid argument '§f" + token + "§c' for §f" + arg.a());
            return;
         }
         parsed.add(arg.b().a(token));
      }
      llIllIllIlllllIIlIlllIlIllIllIIlllllIlIlIIlIIlllIlIIlIllIlIIIIIIlllIlIIllIIlIIllllIII context = new llIllIllIlllllIIlIlllIlIllIllIIlllllIlIlIIlIIlllIlIIlIllIlIIIIIIlllIlIIllIIlIIllllIII(param1, parsed.toArray(new Object[0]), param2);
      executor.invoke(context);
   }

   private final IllIIIIIIIlIIlIIIIlIllIIIIlIlIlIlIIIlllllIIllIIIIlIIlIIlIIIlllIlIIIIllIIlIlllllllIIlI a(
      IllIIIIIIIlIIlIIIIlIllIIIIlIlIlIlIIIlllllIIllIIIIlIIlIIlIIIlllIlIIIIllIIlIlllllllIIlI param1, int param2
   ) {
      me.octo.client.utils.lllIlIIllIlIIIIIllllIllIlllllIlIIIIIIlIlIllIIlIIlllIllIlllllIIIIIIlIIIIIlIllllIlllIll[] guard = g();
      for (IllIIIIIIIlIIlIIIIlIllIIIIlIlIlIlIIIlllllIIllIIIIlIIlIIlIIIlllIlIIIIllIIlIlllllllIIlI command : this.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII) {
         while (true) {
            boolean sameName = StringsKt.equals(command.a().a(), param1.a().a(), true);
            if (guard == null && !sameName) {
               break;
            }
            int arity = guard == null ? command.b().size() : (sameName ? 1 : 0);
            if (arity != param2 || command.d() == null) {
               break;
            }
            if (guard == null) {
               return command;
            }
         }
      }
      return null;
   }

   private final IllIIIIIIIlIIlIIIIlIllIIIIlIlIlIlIIIlllllIIllIIIIlIIlIIlIIIlllIlIIIIllIIlIlllllllIIlI a(String param1) {
      me.octo.client.utils.lllIlIIllIlIIIIIllllIllIlllllIlIIIIIIlIlIllIIlIIlllIllIlllllIIIIIIlIIIIIlIllllIlllIll[] guard = g();
      String prefix = me.octo.client.llIllIIllIlIlIIIIllllIlIIIlIllllIlIIIIIIlIllIIIIIllIIlllIIlIlIlIIlllIIIIIIIllIIllIIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.p();
      if (StringsKt.equals(param1, prefix, true) && (guard != null || !StringsKt.isBlank(prefix))) {
         for (IllIIIIIIIlIIlIIIIlIllIIIIlIlIlIlIIIlllllIIllIIIIlIIlIIlIIIlllIlIIIIllIIlIlllllllIIlI command : this.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII) {
            while (StringsKt.equals(command.a().a(), "irc", true)) {
               if (guard == null) {
                  return command;
               }
            }
         }
      } else {
         for (IllIIIIIIIlIIlIIIIlIllIIIIlIlIlIlIIIlllllIIllIIIIlIIlIIlIIIlllIlIIIIllIIlIlllllllIIlI command : this.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII) {
            while (this.a(command, param1, true)) {
               if (guard == null) {
                  return command;
               }
            }
         }
      }
      return null;
   }

   private final boolean a(IllIIIIIIIlIIlIIIIlIllIIIIlIlIlIlIIIlllllIIllIIIIlIIlIIlIIIlllIlIIIIllIIlIlllllllIIlI param1, String param2, boolean param3) {
      String name = param1.a().a();
      me.octo.client.utils.lllIlIIllIlIIIIIllllIllIlllllIlIIIIIIlIlIllIIlIIlllIllIlllllIIIIIIlIIIIIlIllllIlllIll[] guard = g();
      List<String> aliases = param1.a().c();
      if (guard != null) {
         return param3;
      }
      if (param3 ? StringsKt.equals(name, param2, true) : StringsKt.startsWith(name, param2, true)) {
         return true;
      }
      if (aliases instanceof Collection && aliases.isEmpty()) {
         return false;
      }
      for (String alias : aliases) {
         if (param3 ? StringsKt.equals(alias, param2, true) : StringsKt.startsWith(alias, param2, true)) {
            return true;
         }
      }
      return false;
   }

   private final void a(CommandDispatcher<FabricClientCommandSource> var1) {
      me.octo.client.utils.lllIlIIllIlIIIIIllllIllIlllllIlIIIIIIlIlIllIIlIIlllIllIlllllIIIIIIlIIIIIlIllllIlllIll[] var10000 = g();
      Iterable var4 = this.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII;
      boolean var5 = false;
      me.octo.client.utils.lllIlIIllIlIIIIIllllIllIlllllIlIIIIIIlIlIllIIlIIlllIllIlllllIIIIIIlIIIIIlIllllIlllIll[] var2 = var10000;
      HashSet var6 = new HashSet();
      ArrayList var7 = new ArrayList();

      for (Object var9 : var4) {
         IllIIIIIIIlIIlIIIIlIllIIIIlIlIlIlIIIlllllIIllIIIIlIIlIIlIIIlllIlIIIIllIIlIlllllllIIlI var10 = (IllIIIIIIIlIIlIIIIlIllIIIIlIlIlIlIIIlllllIIllIIIIlIIlIIlIIIlllIlIIIIllIIlIlllllllIIlI)var9;
         boolean var11 = false;
         String var20 = var10.a().a();

         label56: {
            try {
               boolean var22 = var6.add(var20);
               if (var2 != null) {
                  break label56;
               }

               if (!var22) {
                  continue;
               }
            } catch (RuntimeException var13) {
               throw (RuntimeException)a(var13);
            }

            var7.add(var9);
         }

         if (var2 != null) {
            break;
         }
      }

      List var3 = var7;

      label44:
      for (IllIIIIIIIlIIlIIIIlIllIIIIlIlIlIlIIIlllllIIllIIIIlIIlIIlIIIlllIlIIIIllIIlIlllllllIIlI var15 :(java.util.List<IllIIIIIIIlIIlIIIIlIllIIIIlIlIlIlIIIlllllIIllIIIIlIIlIIlIIIlllIlIIIIllIIlIlllllllIIlI>)(Object)var3) {
         List var16 = CollectionsKt.plus(CollectionsKt.listOf(var15.a().a()), var15.a().c());

         while (true) {
            Iterator var17 = var16.iterator();

            while (true) {
               if (!var17.hasNext()) {
                  continue label44;
               }

               String var18 = (String)var17.next();
               short var23 = 18581;
               LiteralArgumentBuilder var19 = LiteralArgumentBuilder.literal(var18);
               short var10001 = -18028;
               var var21 = (RequiredArgumentBuilder)RequiredArgumentBuilder.argument("args", (ArgumentType)StringArgumentType.greedyString()).executes((Command)(var1x -> a(this, var18, var1x)));
               var19.executes((Command)(var1x -> b(this, var18, var1x)));
               var19.then((ArgumentBuilder)var21);
               var1.register(var19);
               if (var2 != null) {
                  break;
               }

               try {
                  if (var2 != null) {
                     return;
                  }

                  if (var2 != null) {
                     break label44;
                  }
               } catch (RuntimeException var12) {
                  throw (RuntimeException)a(var12);
               }
            }
         }
      }

      int var24 = var3.size();
      short var25 = 18617;
      short var10002 = -20562;
      var10002 = 18595;
      short var10003 = -18584;
      me.octo.client.utils.lllIlIIIIllIIIlIllIllIlIIlIllIIlIlllIIlllIlIllIllIllIIIlllIIlIIIlIIIlIllIlllIIllIIIlI.d(
         "Registered " + var24 + " commands with Brigadier"
      );
   }

   private final void a(String param1, String[] param2) {
      me.octo.client.utils.lllIlIIllIlIIIIIllllIllIlllllIlIIIIIIlIlIllIIlIIlllIllIlllllIIIIIIlIIIIIlIllllIlllIll[] guard = g();
      IllIIIIIIIlIIlIIIIlIllIIIIlIlIlIlIIIlllllIIllIIIIlIIlIIlIIIlllIlIIIIllIIlIlllllllIIlI command = this.a(param1);
      if (guard == null && command == null) {
         me.octo.client.utils.player.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.c("§cUnknown command. Use §e.help §cfor a list of commands.");
         return;
      }

      try {
         boolean empty = command.c().isEmpty();
         if (guard == null ? !empty : empty) {
            this.a(command, param2);
            if (guard == null) {
               return;
            }
         }
         this.b(command, param2);
      } catch (Exception failure) {
         me.octo.client.utils.lllIlIIIIllIIIlIllIllIlIIlIllIIlIlllIIlllIlIllIllIllIIIlllIIlIIIlIIIlIllIlllIIllIIIlI.b("Error executing command '" + command.a().a() + "': " + failure);
         me.octo.client.utils.player.IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI.c("§cError: " + failure.getMessage());
      }
   }

    public static final CompletableFuture<Suggestions> a(IIIlIlIIlIIIlIIIIIllIIllIIllllIIIIIIIIIlIIIlIIlIlIllIIIIIIIllllIlIlllIIlIlIlIIlIlIlIl var0, String var1, int var2) {
       return var0.a(var1, var2);
    }

   private final CompletableFuture<Suggestions> a(String param1, int param2) {
      me.octo.client.utils.lllIlIIllIlIIIIIllllIllIlllllIlIIIIIIlIlIllIIlIIlllIllIlllllIIIIIIlIIIIIlIllllIlllIll[] guard = g();
      try {
         if (guard == null ? param2 < 1 || param1.isEmpty() : param2 != 0) {
            CompletableFuture<Suggestions> empty = Suggestions.empty();
            Intrinsics.checkNotNullExpressionValue(empty, "empty(...)");
            return empty;
         }

         List<String> parts = StringsKt.split(param1, new String[]{" "}, false, 0);
         char first = param1.charAt(0);
         String name = "";
         if (guard == null ? !parts.isEmpty() : parts.isEmpty()) {
            name = parts.get(0).substring(1);
            Intrinsics.checkNotNullExpressionValue(name, "substring(...)");
         }

         int index = 0;
         int position = 0;
         int count = parts.size();
         if (guard == null) {
            for (int i = 0; i < count; i++) {
               if (param2 >= position && param2 <= position + parts.get(i).length()) {
                  index = i;
                  break;
               }
               position += parts.get(i).length() + 1;
            }
            if (StringsKt.endsWith(param1, " ", false) && param2 == param1.length()) {
               index = parts.size();
            }
         }
         String token = guard == null && index < parts.size() ? parts.get(index) : "";
         int start = 0;
         int end = kotlin.ranges.RangesKt.coerceAtMost(index, parts.size());
         for (int i = 0; i < end; i++) {
            start += parts.get(i).length() + 1;
         }
         if (guard == null) {
            if (index == 0) {
               start = 1;
            }
            start = kotlin.ranges.RangesKt.coerceAtMost(start, param1.length());
         }

         com.mojang.brigadier.suggestion.SuggestionsBuilder builder = new com.mojang.brigadier.suggestion.SuggestionsBuilder(param1, start);
         if (index == 0) {
            String prefix = llIllIIllIlIlIIIIllllIlIIIlIllllIlIIIIIIlIllIIIIIllIIlllIIlIlIlIIlllIIIIIIIllIIllIIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.p();
            boolean blank = StringsKt.isBlank(prefix);
            if ((guard == null ? !blank : blank) && StringsKt.startsWith(prefix, name, true)) {
               builder.suggest(prefix);
            }
            for (IllIIIIIIIlIIlIIIIlIllIIIIlIlIlIlIIIlllllIIllIIIIlIIlIIlIIIlllIlIIIIllIIlIlllllllIIlI command : this.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII) {
               if (guard != null) {
                  break;
               }
               if (StringsKt.startsWith(command.a().a(), name, true)) {
                  builder.suggest(command.a().a());
               }
               for (String alias : command.a().c()) {
                  if (StringsKt.startsWith(alias, name, true)) {
                     builder.suggest(alias);
                  }
               }
            }
            CompletableFuture<Suggestions> result = builder.buildFuture();
            Intrinsics.checkNotNullExpressionValue(result, "buildFuture(...)");
            return result;
         }

         IllIIIIIIIlIIlIIIIlIllIIIIlIlIlIlIIIlllllIIllIIIIlIIlIIlIIIlllIlIIIIllIIlIlllllllIIlI command = this.a(name);
         if (command == null) {
            CompletableFuture<Suggestions> empty = Suggestions.empty();
            Intrinsics.checkNotNullExpressionValue(empty, "empty(...)");
            return empty;
         }
         boolean hasChildren = !command.c().isEmpty();
         String filter = name;
         if (hasChildren) {
            filter = parts.size() > 1 ? parts.get(1) : "";
            if (index == 1) {
               Iterable<IllIIIIIIIlIIlIIIIlIllIIIIlIlIlIlIIIlllllIIllIIIIlIIlIIlIIIlllIlIIIIllIIlIlllllllIIlI> children = command.c();
               List<String> names = new ArrayList<>(CollectionsKt.collectionSizeOrDefault(children, 10));
               for (IllIIIIIIIlIIlIIIIlIllIIIIlIlIlIlIIIlllllIIllIIIIlIIlIIlIIIlllIlIIIIllIIlIlllllllIIlI child : children) {
                  names.add(child.a().a());
               }
               List<String> filtered = new ArrayList<>();
               for (String childName : CollectionsKt.distinct(names)) {
                  if (StringsKt.startsWith(childName, filter, true)) {
                     filtered.add(childName);
                  }
               }
               for (String childName : filtered) {
                  builder.suggest(childName);
               }
               CompletableFuture<Suggestions> result = builder.buildFuture();
               Intrinsics.checkNotNullExpressionValue(result, "buildFuture(...)");
               return result;
            }
         }

         Iterable<IllIIIIIIIlIIlIIIIlIllIIIIlIlIlIlIIIlllllIIllIIIIlIIlIIlIIIlllIlIIIIllIIlIlllllllIIlI> choices = hasChildren ? command.c() : this.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII;
         List<IllIIIIIIIlIIlIIIIlIllIIIIlIlIlIlIIIlllllIIllIIIIlIIlIIlIIIlllIlIIIIllIIlIlllllllIIlI> matches = new ArrayList<>();
         for (IllIIIIIIIlIIlIIIIlIllIIIIlIlIlIlIIIlllllIIllIIIIlIIlIIlIIIlllIlIIIIllIIlIlllllllIIlI choice : choices) {
            if (StringsKt.equals(choice.a().a(), filter, true)) {
               matches.add(choice);
            }
         }
         Iterator<IllIIIIIIIlIIlIIIIlIllIIIIlIlIlIlIIIlllllIIllIIIIlIIlIIlIIIlllIlIIIIllIIlIlllllllIIlI> iterator = matches.iterator();
         IllIIIIIIIlIIlIIIIlIllIIIIlIlIlIlIIIlllllIIllIIIIlIIlIIlIIIlllIlIIIIllIIlIlllllllIIlI best = null;
         if (iterator.hasNext()) {
            best = iterator.next();
            if (iterator.hasNext()) {
               int max = best.b().size();
               do {
                  IllIIIIIIIlIIlIIIIlIllIIIIlIlIlIlIIIlllllIIllIIIIlIIlIIlIIIlllIlIIIIllIIlIlllllllIIlI next = iterator.next();
                  int size = next.b().size();
                  if (max < size) {
                     best = next;
                     max = size;
                  }
               } while (iterator.hasNext());
            }
         }
         if (best == null) {
            if (hasChildren) {
               CompletableFuture<Suggestions> empty = Suggestions.empty();
               Intrinsics.checkNotNullExpressionValue(empty, "empty(...)");
               return empty;
            }
            best = command;
         }

         int argumentIndex = index - (hasChildren ? 2 : 1);
         if (argumentIndex < best.b().size()) {
            IlIlIlllllIIlIIIIIllllIIIIlIlIlIIIlIlllIlIlllIIllIIIlIllIllIllIlllIlIllllIIlIlIlllIll argument = best.b().get(argumentIndex);
            IllIIlIlIlllIIIIllllIIllIlIIIIIllIllIIIllllIlllllIlIlIIlIIlIlIIIlIlIIIIIIlllIllllIIII provider = argument.c();
            if (provider != null) {
               String input = token.toLowerCase(java.util.Locale.ROOT);
               Intrinsics.checkNotNullExpressionValue(input, "toLowerCase(...)");
               for (String suggestion : provider.a(input)) {
                  builder.suggest(suggestion);
               }
            }
         }
         CompletableFuture<Suggestions> result = builder.buildFuture();
         Intrinsics.checkNotNullExpressionValue(result, "buildFuture(...)");
         return result;
      } catch (Exception failure) {
         me.octo.client.utils.lllIlIIIIllIIIlIllIllIlIIlIllIIlIlllIIlllIlIllIllIllIIIlllIIlIIIlIIIlIllIlllIIllIIIlI.b("Error in completeSuggestionsImpl: " + failure);
         failure.printStackTrace();
         CompletableFuture<Suggestions> empty = Suggestions.empty();
         Intrinsics.checkNotNullExpressionValue(empty, "empty(...)");
         return empty;
      }
   }

   private static final void a(
      IIIlIlIIlIIIlIIIIIllIIllIIllllIIIIIIIIIlIIIlIIlIlIllIIIIIIIllllIlIlllIIlIlIlIIlIlIlIl param0, CommandDispatcher param1, CommandBuildContext param2
   ) {
      me.octo.client.utils.lllIlIIllIlIIIIIllllIllIlllllIlIIIIIIlIlIllIIlIIlllIllIlllllIIIIIIlIIIIIlIllllIlllIll[] var3 = g();
      Intrinsics.checkNotNullParameter(param1, "dispatcher");
      Intrinsics.checkNotNullParameter(param2, "<unused var>");
      if (var3 == null) {
         if (param0.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII.isEmpty()) {
            param0.b();
         }
      }
      param0.a(param1);
   }

   private static final int a(IIIlIlIIlIIIlIIIIIllIIllIIllllIIIIIIIIIlIIIlIIlIlIllIIIIIIIllllIlIlllIIlIlIlIIlIlIlIl var0, String var1, CommandContext var2) {
      short var10001 = 18567;
      short var10002 = 30264;
      String var3 = StringArgumentType.getString(var2, "args");
      Intrinsics.checkNotNull(var3);
      CharSequence var10000 = var3;
      String[] var5 = new String[]{" "};
      Collection var8 = (StringsKt.split(var10000, var5, false, 0));
      boolean var6 = false;
      String[] var4 = ((String[])(Object)(var8.toArray(new String[0])));
      var0.a(var1, var4);
      return 1;
   }

   private static final int b(IIIlIlIIlIIIlIIIIIllIIllIIllllIIIIIIIIIlIIIlIIlIlIllIIIIIIIllllIlIlllIIlIlIlIIlIlIlIl var0, String var1, CommandContext var2) {
      var0.a(var1, new String[0]);
      return 1;
   }

   @JvmStatic
   @NotNull
   public static final CompletableFuture<Suggestions> b(@NotNull String var0, int var1) {
      return IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.a(var0, var1);
   }

   @JvmStatic
   public static final boolean b(@NotNull String var0) {
      return IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.a(var0);
   }

   public static void b(me.octo.client.utils.lllIlIIllIlIIIIIllllIllIlllllIlIIIIIIlIlIllIIlIIlllIllIlllllIIIIIIlIIIIIlIllllIlllIll[] var0) {
      IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI = var0;
   }

   public static me.octo.client.utils.lllIlIIllIlIIIIIllllIllIlllllIlIIIIIIlIlIllIIlIIlllIllIlllllIIIIIIlIIIIIlIllllIlllIll[] g() {
      return IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI;
   }

   private static Exception a(Exception var0) {
      return var0;
   }

   private static String a(int var0, int var1) {
      int var2 = (var0 ^ 18613) & 65535;
      if (b[var2] == null) {
         char[] var3 = a[var2].toCharArray();

         short var4 = switch (var3[0] & 0xFF) {
            case 0 -> 102;
            case 1 -> 247;
            case 2 -> 3;
            case 3 -> 146;
            case 4 -> 244;
            case 5 -> 198;
            case 6 -> 104;
            case 7 -> 145;
            case 8 -> 164;
            case 9 -> 55;
            case 10 -> 92;
            case 11 -> 95;
            case 12 -> 75;
            case 13 -> 9;
            case 14 -> 170;
            case 15 -> 189;
            case 16 -> 235;
            case 17 -> 37;
            case 18 -> 119;
            case 19 -> 112;
            case 20 -> 150;
            case 21 -> 2;
            case 22 -> 44;
            case 23 -> 69;
            case 24 -> 74;
            case 25 -> 210;
            case 26 -> 107;
            case 27 -> 147;
            case 28 -> 67;
            case 29 -> 188;
            case 30 -> 73;
            case 31 -> 245;
            case 32 -> 115;
            case 33 -> 242;
            case 34 -> 124;
            case 35 -> 68;
            case 36 -> 35;
            case 37 -> 65;
            case 38 -> 45;
            case 39 -> 82;
            case 40 -> 203;
            case 41 -> 233;
            case 42 -> 196;
            case 43 -> 238;
            case 44 -> 232;
            case 45 -> 63;
            case 46 -> 120;
            case 47 -> 116;
            case 48 -> 12;
            case 49 -> 1;
            case 50 -> 152;
            case 51 -> 136;
            case 52 -> 171;
            case 53 -> 225;
            case 54 -> 36;
            case 55 -> 21;
            case 56 -> 5;
            case 57 -> 6;
            case 58 -> 202;
            case 59 -> 149;
            case 60 -> 226;
            case 61 -> 94;
            case 62 -> 59;
            case 63 -> 42;
            case 64 -> 230;
            case 65 -> 38;
            case 66 -> 194;
            case 67 -> 30;
            case 68 -> 229;
            case 69 -> 251;
            case 70 -> 39;
            case 71 -> 173;
            case 72 -> 70;
            case 73 -> 86;
            case 74 -> 205;
            case 75 -> 53;
            case 76 -> 14;
            case 77 -> 78;
            case 78 -> 106;
            case 79 -> 43;
            case 80 -> 180;
            case 81 -> 10;
            case 82 -> 179;
            case 83 -> 154;
            case 84 -> 34;
            case 85 -> 135;
            case 86 -> 15;
            case 87 -> 66;
            case 88 -> 190;
            case 89 -> 183;
            case 90 -> 98;
            case 91 -> 201;
            case 92 -> 223;
            case 93 -> 153;
            case 94 -> 191;
            case 95 -> 20;
            case 96 -> 182;
            case 97 -> 192;
            case 98 -> 17;
            case 99 -> 50;
            case 100 -> 221;
            case 101 -> 8;
            case 102 -> 143;
            case 103 -> 144;
            case 104 -> 175;
            case 105 -> 47;
            case 106 -> 209;
            case 107 -> 158;
            case 108 -> 76;
            case 109 -> 214;
            case 110 -> 4;
            case 111 -> 96;
            case 112 -> 19;
            case 113 -> 32;
            case 114 -> 108;
            case 115 -> 130;
            case 116 -> 222;
            case 117 -> 132;
            case 118 -> 138;
            case 119 -> 193;
            case 120 -> 87;
            case 121 -> 134;
            case 122 -> 85;
            case 123 -> 122;
            case 124 -> 11;
            case 125 -> 212;
            case 126 -> 80;
            case 127 -> 249;
            case 128 -> 23;
            case 129 -> 220;
            case 130 -> 31;
            case 131 -> 0;
            case 132 -> 40;
            case 133 -> 79;
            case 134 -> 24;
            case 135 -> 169;
            case 136 -> 81;
            case 137 -> 46;
            case 138 -> 176;
            case 139 -> 185;
            case 140 -> 254;
            case 141 -> 199;
            case 142 -> 246;
            case 143 -> 7;
            case 144 -> 184;
            case 145 -> 129;
            case 146 -> 174;
            case 147 -> 49;
            case 148 -> 178;
            case 149 -> 160;
            case 150 -> 25;
            case 151 -> 155;
            case 152 -> 187;
            case 153 -> 140;
            case 154 -> 255;
            case 155 -> 250;
            case 156 -> 156;
            case 157 -> 157;
            case 158 -> 213;
            case 159 -> 133;
            case 160 -> 110;
            case 161 -> 139;
            case 162 -> 26;
            case 163 -> 228;
            case 164 -> 167;
            case 165 -> 123;
            case 166 -> 128;
            case 167 -> 151;
            case 168 -> 99;
            case 169 -> 91;
            case 170 -> 253;
            case 171 -> 239;
            case 172 -> 208;
            case 173 -> 100;
            case 174 -> 13;
            case 175 -> 206;
            case 176 -> 186;
            case 177 -> 113;
            case 178 -> 16;
            case 179 -> 197;
            case 180 -> 168;
            case 181 -> 166;
            case 182 -> 28;
            case 183 -> 131;
            case 184 -> 72;
            case 185 -> 148;
            case 186 -> 252;
            case 187 -> 90;
            case 188 -> 77;
            case 189 -> 241;
            case 190 -> 142;
            case 191 -> 165;
            case 192 -> 109;
            case 193 -> 22;
            case 194 -> 217;
            case 195 -> 234;
            case 196 -> 163;
            case 197 -> 231;
            case 198 -> 62;
            case 199 -> 101;
            case 200 -> 27;
            case 201 -> 137;
            case 202 -> 61;
            case 203 -> 117;
            case 204 -> 97;
            case 205 -> 52;
            case 206 -> 64;
            case 207 -> 127;
            case 208 -> 172;
            case 209 -> 141;
            case 210 -> 41;
            case 211 -> 105;
            case 212 -> 240;
            case 213 -> 18;
            case 214 -> 177;
            case 215 -> 161;
            case 216 -> 56;
            case 217 -> 71;
            case 218 -> 118;
            case 219 -> 248;
            case 220 -> 93;
            case 221 -> 33;
            case 222 -> 103;
            case 223 -> 48;
            case 224 -> 159;
            case 225 -> 204;
            case 226 -> 89;
            case 227 -> 215;
            case 228 -> 218;
            case 229 -> 88;
            case 230 -> 29;
            case 231 -> 219;
            case 232 -> 195;
            case 233 -> 54;
            case 234 -> 126;
            case 235 -> 51;
            case 236 -> 162;
            case 237 -> 125;
            case 238 -> 60;
            case 239 -> 58;
            case 240 -> 57;
            case 241 -> 207;
            case 242 -> 243;
            case 243 -> 121;
            case 244 -> 114;
            case 245 -> 216;
            case 246 -> 224;
            case 247 -> 111;
            case 248 -> 84;
            case 249 -> 227;
            case 250 -> 236;
            case 251 -> 200;
            case 252 -> 181;
            case 253 -> 211;
            case 254 -> 237;
            default -> 83;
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

   static {
      $jnicClinit();
   }

   public static final class llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll {
      private static String[] a;
      private static String[] b;

      private llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll() {
      }
      public llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll(kotlin.jvm.internal.DefaultConstructorMarker pxMarker) {
         this();
      }


      @JvmStatic
      @NotNull
      public final CompletableFuture<Suggestions> a(@NotNull String var1, int var2) {
         short var10001 = -14385;
         short var10002 = 19096;
         Intrinsics.checkNotNullParameter(var1, "text");
         return this.a().a(var1, var2);
      }

      @JvmStatic
      public final boolean a(@NotNull String var1) {
      boolean var25 = false; // PX-FIX
      Object var24 = null; // PX-FIX
         me.octo.client.utils.lllIlIIllIlIIIIIllllIllIlllllIlIIIIIIlIlIllIIlIIlllIllIlllllIIIIIIlIIIIIlIllllIlllIll[] var10000 = IIIlIlIIlIIIlIIIIIllIIllIIllllIIIIIIIIIlIIIlIIlIlIllIIIIIIIllllIlIlllIIlIlIlIIlIlIlIl.g();
         short var10002 = -14391;
         short var10003 = 29028;
         Intrinsics.checkNotNullParameter(var1, "text");
         me.octo.client.utils.lllIlIIllIlIIIIIllllIllIlllllIlIIIIIIlIlIllIIlIIlllIllIlllllIIIIIIlIIIIIlIllllIlllIll[] var2 = var10000;
         String var18 = var1;
         String var10001 = "/";
         if (var2 == null) {
            if (!StringsKt.startsWith(var1, "/", false)) {
               return false;
            }

            var18 = var1.substring(1);
            var10001 = var18;
         }

         var10002 = -14386;
         var10003 = 4347;
         Intrinsics.checkNotNullExpressionValue(var10001, "substring(...)");
         CharSequence var19 = var18;
         String[] var4 = new String[]{" "};
         String var3 = (String)StringsKt.split(var19, var4, false, 0).get(0);
         String var17 = llIllIIllIlIlIIIIllllIlIIIlIllllIlIIIIIIlIllIIIIIllIIlllIIlIlIlIIlllIIIIIIIllIIllIIIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl
            .p();
         boolean var20 = StringsKt.isBlank(var17);
         if (var2 == null) {
            var20 = !var20;
         }

         if (var20) {
            boolean var21 = StringsKt.equals(var3, var17, true);
            if (var2 != null) {
               return var21;
            }

            if (var21) {
               return true;
            }
         }

         var var5 = this.a().a();
         boolean var6 = false;
         java.lang.Iterable<?> var1000b = (java.lang.Iterable<?>)(Object)(var5);
         label100:
         if (var2 == null) {
            if (var5 instanceof Collection) {
               java.util.Collection var1000a = (java.util.Collection)var5;
               if (var2 != null) {
                  break label100;
               }

               if ((var1000a.isEmpty())) {
                  return false;
               }
            }

            var1000b = (java.lang.Iterable<?>)(Object)(var5);
         }

         label91:
         for (Object var8 : var1000b) {
            IllIIIIIIIlIIlIIIIlIllIIIIlIlIlIlIIIlllllIIllIIIIlIIlIIlIIIlllIlIIIIllIIlIlllllllIIlI var9 = (IllIIIIIIIlIIlIIIIlIllIIIIlIlIlIlIIIlllllIIllIIIIlIIlIIlIIIlllIlIIIIllIIlIlllllllIIlI)var8;
            boolean var10 = false;
            boolean var23 = StringsKt.startsWith(var9.a().a(), var3, true);

            do {
               label64:
               if (var2 == null) {
                  if (!var23) {
                     label120: {
                        var var11 = var9.a().c();
                        boolean var12 = false;
                        var24 = var11;
                        label82:
                        if (var2 == null) {
                           if (var11 instanceof Collection) {
                              var24 = (Collection)var11;
                              if (var2 != null) {
                                 break label82;
                              }

                              if (((java.util.Collection)var24).isEmpty()) {
                                 var25 = false;
                                 break label120;
                              }
                           }

                           var24 = var11;
                        }

                        Iterator var13 = ((java.util.Collection)var24).iterator();

                        label75:
                        while (true) {
                           if (!var13.hasNext()) {
                              var25 = false;
                              break;
                           }

                           Object var14 = var13.next();
                           String var15 = (String)var14;
                           boolean var16 = false;
                           var25 = StringsKt.startsWith(var15, var3, true);

                           while (var25) {
                              var25 = true;
                              if (var2 == null) {
                                 break label75;
                              }
                           }
                        }
                     }

                     if (!var25) {
                        var23 = false;
                        break label64;
                     }
                  }

                  var23 = true;
               }

               if (!var23) {
                  continue label91;
               }

               var23 = true;
            } while (var2 != null);

            return true;
         }

         return false;
      }

      @NotNull
      public final IIIlIlIIlIIIlIIIIIllIIllIIllllIIIIIIIIIlIIIlIIlIlIllIIIIIIIllllIlIlllIIlIlIlIIlIlIlIl a() {
         me.octo.client.utils.lllIlIIllIlIIIIIllllIllIlllllIlIIIIIIlIlIllIIlIIlllIllIlllllIIIIIIlIIIIIlIllllIlllIll[] var1 = IIIlIlIIlIIIlIIIIIllIIllIIllllIIIIIIIIIlIIIlIIlIlIllIIIIIIIllllIlIlllIIlIlIlIIlIlIlIl.g();
         if (var1 == null) {
            if (IIIlIlIIlIIIlIIIIIllIIllIIllllIIIIIIIIIlIIIlIIlIlIllIIIIIIIllllIlIlllIIlIlIlIIlIlIlIl.IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII
               != null) {
               return IIIlIlIIlIIIlIIIIIllIIllIIllllIIIIIIIIIlIIIlIIlIlIllIIIIIIIllllIlIlllIIlIlIlIIlIlIlIl.IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII;
            }

            short var10000 = -14387;
            short var10001 = -25302;
            Intrinsics.throwUninitializedPropertyAccessException("INSTANCE");
         }

         return null;
      }

      public final void a(@NotNull IIIlIlIIlIIIlIIIIIllIIllIIllllIIIIIIIIIlIIIlIIlIlIllIIIIIIIllllIlIlllIIlIlIlIIlIlIlIl var1) {
         short var10001 = -14388;
         short var10002 = -4106;
         Intrinsics.checkNotNullParameter(var1, "<set-?>");
         IIIlIlIIlIIIlIIIIIllIIllIIllllIIIIIIIIIlIIIlIIlIlIllIIIIIIIllllIlIlllIIlIlIlIIlIlIlIl.IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII = var1;
      }

      // $VF: Irreducible bytecode was duplicated to produce valid code
      static {
      char[] var20 = null; // PX-FIX
   pxClinit: {
         String[] var5 = new String[5];
         int var3 = 0;
         String var2 = "¸\u001eJ°\u0082K\u0016\t\u00077GV!\u009d,i\u0004-\\I\u0096";
         int var4 = "¸\u001eJ°\u0082K\u0016\t\u00077GV!\u009d,i\u0004-\\I\u0096".length();
         char var1 = '\b';
         int var8 = -1;

         label52:
         while (true) {
            byte var10000 = 30;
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
                        case 0 -> 29;
                        case 1 -> 43;
                        case 2 -> 16;
                        case 3 -> 24;
                        case 4 -> 108;
                        case 5 -> 19;
                        default -> 60;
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
                        b = new String[5];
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

                     var2 = "=\u0018|Á¬P 0\u008c)^_\t\u008f\u0004\u0091©\u0014â";
                     var4 = "=\u0018|Á¬P 0\u008c)^_\t\u008f\u0004\u0091©\u0014â".length();
                     var1 = 14;
                     var8 = -1;
               }

               var10000 = 49;
               var10001 = var2.substring(++var8, var8 + var1);
               var10002 = 0;
            }
         }
      }
}

      private static String a(int var0, int var1) {
         int var2 = (var0 ^ -14387) & 65535;
         if (b[var2] == null) {
            char[] var3 = a[var2].toCharArray();

            short var4 = switch (var3[0] & 0xFF) {
               case 0 -> 230;
               case 1 -> 55;
               case 2 -> 23;
               case 3 -> 215;
               case 4 -> 232;
               case 5 -> 90;
               case 6 -> 218;
               case 7 -> 32;
               case 8 -> 164;
               case 9 -> 17;
               case 10 -> 89;
               case 11 -> 33;
               case 12 -> 219;
               case 13 -> 197;
               case 14 -> 112;
               case 15 -> 146;
               case 16 -> 119;
               case 17 -> 153;
               case 18 -> 82;
               case 19 -> 121;
               case 20 -> 6;
               case 21 -> 210;
               case 22 -> 34;
               case 23 -> 1;
               case 24 -> 13;
               case 25 -> 254;
               case 26 -> 2;
               case 27 -> 244;
               case 28 -> 80;
               case 29 -> 37;
               case 30 -> 67;
               case 31 -> 157;
               case 32 -> 83;
               case 33 -> 177;
               case 34 -> 172;
               case 35 -> 226;
               case 36 -> 109;
               case 37 -> 136;
               case 38 -> 118;
               case 39 -> 241;
               case 40 -> 105;
               case 41 -> 224;
               case 42 -> 8;
               case 43 -> 235;
               case 44 -> 192;
               case 45 -> 137;
               case 46 -> 62;
               case 47 -> 93;
               case 48 -> 149;
               case 49 -> 30;
               case 50 -> 150;
               case 51 -> 50;
               case 52 -> 238;
               case 53 -> 183;
               case 54 -> 114;
               case 55 -> 70;
               case 56 -> 168;
               case 57 -> 117;
               case 58 -> 42;
               case 59 -> 134;
               case 60 -> 3;
               case 61 -> 221;
               case 62 -> 47;
               case 63 -> 110;
               case 64 -> 69;
               case 65 -> 36;
               case 66 -> 27;
               case 67 -> 40;
               case 68 -> 131;
               case 69 -> 113;
               case 70 -> 63;
               case 71 -> 64;
               case 72 -> 178;
               case 73 -> 243;
               case 74 -> 35;
               case 75 -> 179;
               case 76 -> 194;
               case 77 -> 28;
               case 78 -> 86;
               case 79 -> 191;
               case 80 -> 151;
               case 81 -> 122;
               case 82 -> 11;
               case 83 -> 126;
               case 84 -> 240;
               case 85 -> 46;
               case 86 -> 216;
               case 87 -> 247;
               case 88 -> 233;
               case 89 -> 128;
               case 90 -> 39;
               case 91 -> 212;
               case 92 -> 124;
               case 93 -> 19;
               case 94 -> 180;
               case 95 -> 54;
               case 96 -> 170;
               case 97 -> 193;
               case 98 -> 182;
               case 99 -> 48;
               case 100 -> 125;
               case 101 -> 99;
               case 102 -> 68;
               case 103 -> 184;
               case 104 -> 92;
               case 105 -> 59;
               case 106 -> 196;
               case 107 -> 202;
               case 108 -> 161;
               case 109 -> 111;
               case 110 -> 227;
               case 111 -> 75;
               case 112 -> 104;
               case 113 -> 12;
               case 114 -> 65;
               case 115 -> 115;
               case 116 -> 132;
               case 117 -> 195;
               case 118 -> 7;
               case 119 -> 95;
               case 120 -> 72;
               case 121 -> 234;
               case 122 -> 20;
               case 123 -> 139;
               case 124 -> 220;
               case 125 -> 246;
               case 126 -> 96;
               case 127 -> 217;
               case 128 -> 141;
               case 129 -> 24;
               case 130 -> 147;
               case 131 -> 207;
               case 132 -> 4;
               case 133 -> 156;
               case 134 -> 41;
               case 135 -> 107;
               case 136 -> 43;
               case 137 -> 26;
               case 138 -> 189;
               case 139 -> 185;
               case 140 -> 208;
               case 141 -> 163;
               case 142 -> 245;
               case 143 -> 97;
               case 144 -> 166;
               case 145 -> 242;
               case 146 -> 129;
               case 147 -> 25;
               case 148 -> 173;
               case 149 -> 51;
               case 150 -> 84;
               case 151 -> 252;
               case 152 -> 236;
               case 153 -> 58;
               case 154 -> 120;
               case 155 -> 49;
               case 156 -> 186;
               case 157 -> 169;
               case 158 -> 127;
               case 159 -> 144;
               case 160 -> 214;
               case 161 -> 22;
               case 162 -> 94;
               case 163 -> 78;
               case 164 -> 250;
               case 165 -> 103;
               case 166 -> 140;
               case 167 -> 248;
               case 168 -> 18;
               case 169 -> 203;
               case 170 -> 74;
               case 171 -> 106;
               case 172 -> 231;
               case 173 -> 188;
               case 174 -> 167;
               case 175 -> 38;
               case 176 -> 21;
               case 177 -> 87;
               case 178 -> 61;
               case 179 -> 142;
               case 180 -> 81;
               case 181 -> 222;
               case 182 -> 73;
               case 183 -> 239;
               case 184 -> 15;
               case 185 -> 108;
               case 186 -> 60;
               case 187 -> 56;
               case 188 -> 213;
               case 189 -> 155;
               case 190 -> 0;
               case 191 -> 102;
               case 192 -> 204;
               case 193 -> 5;
               case 194 -> 130;
               case 195 -> 145;
               case 196 -> 228;
               case 197 -> 176;
               case 198 -> 29;
               case 199 -> 206;
               case 200 -> 152;
               case 201 -> 237;
               case 202 -> 158;
               case 203 -> 71;
               case 204 -> 16;
               case 205 -> 175;
               case 206 -> 200;
               case 207 -> 160;
               case 208 -> 162;
               case 209 -> 123;
               case 210 -> 159;
               case 211 -> 138;
               case 212 -> 57;
               case 213 -> 205;
               case 214 -> 171;
               case 215 -> 143;
               case 216 -> 76;
               case 217 -> 53;
               case 218 -> 88;
               case 219 -> 190;
               case 220 -> 66;
               case 221 -> 225;
               case 222 -> 198;
               case 223 -> 209;
               case 224 -> 98;
               case 225 -> 44;
               case 226 -> 77;
               case 227 -> 45;
               case 228 -> 91;
               case 229 -> 211;
               case 230 -> 174;
               case 231 -> 116;
               case 232 -> 181;
               case 233 -> 251;
               case 234 -> 187;
               case 235 -> 148;
               case 236 -> 255;
               case 237 -> 223;
               case 238 -> 79;
               case 239 -> 52;
               case 240 -> 229;
               case 241 -> 133;
               case 242 -> 101;
               case 243 -> 249;
               case 244 -> 14;
               case 245 -> 9;
               case 246 -> 135;
               case 247 -> 253;
               case 248 -> 199;
               case 249 -> 201;
               case 250 -> 31;
               case 251 -> 10;
               case 252 -> 165;
               case 253 -> 154;
               case 254 -> 100;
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

            b[var2] = new String(var3).intern();
         }

         return b[var2];
      }
   }

    // PX-FIX JNIC placeholder (Phase 2: Ghidra restore)
    public static void $jnicLoader() {
    }

    private static void $jnicClinit() {
    }
}