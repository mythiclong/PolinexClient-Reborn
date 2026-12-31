package me.octo.client;

import java.nio.file.Path;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import me.octo.client.utils.IIlllIllIIllIIllIlIIlIlIlIlllllllIllIllIIIIllllIlIIIIIIlIllIIlllIlIlIIIIllllIlllllIIl;
import net.minecraft.client.Minecraft;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class IIIlllllIlIIlllIllllIllIlllIlllIIIIIlIlIllIllIlIlIlIlIIIIIIlIIIIlIIIllllIllllllIIIIll
   extends IlllllIlIlllllIIlIIlIllIIIlllIIlllIlIlIIIIllllIIIIlIIllllIIlllIllllIIlllIlllIIIIlIIIl {
   @Nullable
   private volatile Path llIlIIlIlIIllIlIIIlIIlIlIIIlIlIIIIIIIIIllllIlIllIIlIIlIllIIIIIIlIlIllIIIllIlllllIlllI;
   @NotNull
   private final ConcurrentHashMap<String, String> lIllIIllIlllIlIlllIllIlIlIIIllllllllllIlllIllIlIIlIIlllIlIIlllIlIIIlllIIllIIllIllIlII;
   @Nullable
   private volatile String IIIlIIIIIlIllIIllIlIIllIIllIlllIllIIIllIlIlIlIIIIIllIIIIlIlllIIIIIllIIlIIlIllIllIIIll;
   private static boolean IIIlllIIIIlIIllIlIIIllIIIllllllIIIIIIlIIIlllllIIIlllllIIIIIlIIlIIlIIIIIIIIlIlllIIlIlI;
   private static String[] j;
   private static String[] k;

   public IIIlllllIlIIlllIllllIllIlllIlllIIIIIlIlIllIllIlIlIlIlIIIIIIlIIIIlIIIllllIllllllIIIIll(
      @NotNull String var1, @NotNull String var2, @NotNull String var3, @NotNull List<String> var4
   ) {
      short var10001 = -18613;
      short var10002 = 13727;
      Intrinsics.checkNotNullParameter(var1, "name");
      var10001 = -18618;
      var10002 = -24998;
      Intrinsics.checkNotNullParameter(var2, "description");
      var10001 = -18620;
      var10002 = 972;
      Intrinsics.checkNotNullParameter(var3, "parentFolderName");
      var10001 = -18611;
      var10002 = -6649;
      Intrinsics.checkNotNullParameter(var4, "requiredFiles");
      super(var1, var2, var3, new String[0], 0, var4, 16, null);
      this.lIllIIllIlllIlIlllIllIlIlIIIllllllllllIlllIllIlIIlIIlllIlIIlllIlIIIlllIIllIIllIllIlII = new ConcurrentHashMap<>();
   }

   @Nullable
   @Override
   protected Object a(
      @NotNull Continuation<? super Map<String, ? extends IlllllIlIlllllIIlIIlIllIIIlllIIlllIlIlIIIIllllIIIIlIIllllIIlllIllllIIlllIlllIIIIlIIIl.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll>> var1
   ) {
      return a(this, var1);
   }

   static Object a(@NotNull IIIlllllIlIIlllIllllIllIlllIlllIIIIIlIlIllIllIlIlIlIlIIIIIIlIIIIlIIIllllIllllllIIIIll owner, @NotNull Continuation<? super Map<String, ? extends IlllllIlIlllllIIlIIlIllIIIlllIIlllIlIlIIIIllllIIIIlIIllllIIlllIllllIIlllIlllIIIIlIIIl.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll>> completion) {
      boolean alternate = ac();
      llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll frame;
      if (alternate) {
         frame = (llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll)(Object)completion;
      } else if (completion instanceof llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll previous && (previous.IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll & Integer.MIN_VALUE) != 0) {
         previous.IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll -= Integer.MIN_VALUE;
         frame = previous;
      } else {
         frame = new llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll(owner, completion);
      }
      Object result = frame.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI;
      Object suspended = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
      String group;
      int changed;
      if (alternate || frame.IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll == 0) {
         kotlin.ResultKt.throwOnFailure(alternate ? frame : result);
         me.octo.client.IIIIIIIIlIIIIIlIlllIllllIllllIlIlllIIllIIlllIIIlIIIlllIlIlIlIIlllIIlllIIIIIlIIIlIIllI location = IIlllIllIIllIIllIlIIlIlIlIlllllllIllIllIIIIllllIlIIIIIIlIllIIlllIlIlIIIIllllIlllllIIl.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI.g();
         group = llIIIIllllIIIIlIIIlIlllllIllllIlIlIlIlIlIlIIlIIIllllIIlIllllIIlIlllIlIlIlIIIlllllIlll.llIlIIlIlIIllIlIIIlIIlIlIIIlIlIIIIIIIIIllllIlIllIIlIIlIllIIIIIIlIlIllIIIllIlllllIlllI.b(location);
         if (!alternate && group == null) {
            owner.llIlIIlIlIIllIlIIIlIIlIlIIIlIlIIIIIIIIIllllIlIllIIlIIlIllIIIIIIlIlIllIIIllIlllllIlllI = null;
            owner.IIIlIIIIIlIllIIllIlIIllIIllIlllIllIIIllIlIlIlIIIIIllIIIIlIlllIIIIIllIIlIIlIllIllIIIll = null;
            return new java.util.LinkedHashMap<String, IlllllIlIlllllIIlIIlIllIIIlllIIlllIlIlIIIIllllIIIIlIIllllIIlllIllllIIlllIlllIIIIlIIIl.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll>();
         }
         boolean same = Intrinsics.areEqual(alternate ? group : owner.IIIlIIIIIlIllIIllIlIIllIIllIlllIllIIIllIlIlIlIIIIIllIIIIlIlllIIIIIllIIlIIlIllIllIIIll, group);
         changed = (alternate ? same : !same) ? 1 : 0;
         owner.IIIlIIIIIlIllIIllIlIIllIIllIlllIllIIIllIlIlIlIIIIIllIIIIlIlllIIIIIllIIlIIlIllIllIIIll = group;
         Path path = lIlIIIlIIIIIlIllIIllllIllIIIlIllllllIIIlIlIlllIIIIlIIIIIlIlIIIIlIIlIIlIllIlIIlIIlIlIl.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl.b(owner.R(), group);
         owner.llIlIIlIlIIllIlIIIlIIlIlIIIlIlIIIIIIIIIllllIlIllIIlIIlIllIIIIIIlIlIllIIIllIlllllIlllI = path;
         kotlin.coroutines.CoroutineContext io = kotlinx.coroutines.Dispatchers.getIO();
         IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI reader = new IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI(path, null);
         frame.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl = owner;
         frame.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(location);
         frame.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl = group;
         frame.lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(path);
         frame.IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII = changed;
         frame.IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll = 1;
         result = kotlinx.coroutines.BuildersKt.withContext(io, reader, frame);
         if (alternate || result == suspended) return result;
      } else if (frame.IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll == 1) {
         changed = frame.IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII;
         Path path = (Path)frame.lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI;
         group = (String)frame.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl;
         me.octo.client.IIIIIIIIlIIIIIlIlllIllllIllllIlIlllIIllIIlllIIIlIIIlllIlIlIlIIlllIIlllIIIIIlIIIlIIllI location = (me.octo.client.IIIIIIIIlIIIIIlIlllIllllIllllIlIlllIIllIIlllIIIlIIIlllIlIlIlIIlllIIlllIIIIIlIIIlIIllI)frame.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII;
         owner = (IIIlllllIlIIlllIllllIllIlllIlllIIIIIlIlIllIllIlIlIlIlIIIIIIlIIIIlIIIllllIllllllIIIIll)frame.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl;
         kotlin.ResultKt.throwOnFailure(result);
      } else {
         throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
      }
      java.util.LinkedHashMap<String, IlllllIlIlllllIIlIIlIllIIIlllIIlllIlIlIIIIllllIIIIlIIllllIIlllIllllIIlllIlllIIIIlIIIl.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll> items = (java.util.LinkedHashMap<String, IlllllIlIlllllIIlIIlIllIIIlllIIlllIlIlIIIIllllIIIIlIIllllIIlllIllllIIlllIlllIIIIlIIIl.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll>)result;
      if (changed != 0 && !items.isEmpty()) {
         String saved = owner.lIllIIllIlllIlIlllIllIlIlIIIllllllllllIlllIllIlIIlIIlllIlIIlllIlIIIlllIIllIIllIllIlII.get(group);
         if (saved != null && items.containsKey(saved)) owner.a(group, saved, items);
      }
      return items;
   }

   static final class llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll extends kotlin.coroutines.jvm.internal.ContinuationImpl {
      Object IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl;
      Object lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII;
      Object IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl;
      Object lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI;
      int IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII;
      Object IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI;
      final IIIlllllIlIIlllIllllIllIlllIlllIIIIIlIlIllIllIlIlIlIlIIIIIIlIIIIlIIIllllIllllllIIIIll this$0;
      int IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll;

      llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll(IIIlllllIlIIlllIllllIllIlllIlllIIIIIlIlIllIllIlIlIlIlIIIIIIlIIIIlIIIllllIllllllIIIIll owner, Continuation<?> completion) {
         this.this$0 = owner;
         super((Continuation<Object>)completion);
      }

      @Override
      public final Object invokeSuspend(Object result) {
         this.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI = result;
         this.IIIIlIIIIlllllIlIllIllIIllIIlllllIlllIllllIlIllIIIIlIIIllIIIlIllIllIIlllIIIIIIIIlllll |= Integer.MIN_VALUE;
         return IIIlllllIlIIlllIllllIllIlllIlllIIIIIlIlIllIllIlIlIlIlIIIIIIlIIIIlIIIllllIllllllIIIIll.a(this.this$0, this);
      }
   }

   static final class IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI extends kotlin.coroutines.jvm.internal.SuspendLambda
         implements kotlin.jvm.functions.Function2<Object, Object, Object> {
      int IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl;
      final Path lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII;
      private static String[] a;
      private static String[] b;

      IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI(Path directory, Continuation<?> completion) {
         this.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII = directory;
         super(2, (Continuation<Object>)completion);
      }

      @Override
      public final Object invokeSuspend(Object result) {
         boolean active = IIIlllllIlIIlllIllllIllIlllIlllIIIIIlIlIllIllIlIlIlIlIIIIIIlIIIIlIIIllllIllllllIIIIll.Y();
         kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
         if (active && this.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }
         kotlin.ResultKt.throwOnFailure(active ? result : this);
         java.util.LinkedHashMap<String, IlllllIlIlllllIIlIIlIllIIIlllIIlllIlIlIIIIllllIIIIlIIllllIIlllIllllIIlllIlllIIIIlIIIl.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll> items = new java.util.LinkedHashMap<>();
         if (!java.nio.file.Files.exists(this.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII) || active && !java.nio.file.Files.isDirectory(this.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII)) {
            return items;
         }
         try {
            java.nio.file.DirectoryStream<Path> stream = java.nio.file.Files.newDirectoryStream(this.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII, "*.json");
            Throwable failure = null;
            try {
               Intrinsics.checkNotNull(stream);
               for (Path entry : stream) {
                  Intrinsics.checkNotNull(entry);
                  if (!active) break;
                  if (!java.nio.file.Files.isRegularFile(entry) || kotlin.io.path.PathsKt.getName(entry).startsWith(".")) {
                     continue;
                  }
                  String name = kotlin.text.StringsKt.removeSuffix(kotlin.io.path.PathsKt.getName(entry), ".json");
                  items.put(name, new IlllllIlIlllllIIlIIlIllIIIlllIIlllIlIlIIIIllllIIIIlIIllllIIlllIllllIIlllIlllIIIIlIIIl.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll(name, java.nio.file.Files.getLastModifiedTime(entry).toMillis(), true));
               }
            } catch (Throwable error) {
               failure = error;
               throw error;
            } finally {
               kotlin.io.CloseableKt.closeFinally(stream, failure);
            }
         } catch (Exception failure) {
            // The original directory loop returns entries collected before this exception.
            return items;
         }
         return items;
      }

      @Override
      public final Continuation<kotlin.Unit> create(Object scope, Continuation<?> completion) {
         return (Continuation)new IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI(this.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII, completion);
      }

      public final Object a(kotlinx.coroutines.CoroutineScope scope,
            Continuation<? super java.util.LinkedHashMap<String, IlllllIlIlllllIIlIIlIllIIIlllIIlllIlIlIIIIllllIIIIlIIllllIIlllIllllIIlllIlllIIIIlIIIl.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll>> completion) {
         return ((IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI)(Object)this.create(scope, completion)).invokeSuspend(kotlin.Unit.INSTANCE);
      }

      @Override
      public Object invoke(Object scope, Object completion) {
         return this.a((kotlinx.coroutines.CoroutineScope)scope, (Continuation)completion);
      }

      private static Throwable a(Throwable error) {
         return error;
      }

    private static java.lang.String a(int param0, int param1) {
        int var2 = (param0 ^ -13861) & 65535;
        if (b[var2] != null) {
            return b[var2];
        }
        char[] var3 = a[var2].toCharArray();
        int var4;
        switch (var3[0] & 255) {
            case 0:
                var4 = 36;
                break;
            case 1:
                var4 = 237;
                break;
            case 2:
                var4 = 130;
                break;
            case 3:
                var4 = 152;
                break;
            case 4:
                var4 = 53;
                break;
            case 5:
                var4 = 218;
                break;
            case 6:
                var4 = 209;
                break;
            case 7:
                var4 = 41;
                break;
            case 8:
                var4 = 87;
                break;
            case 9:
                var4 = 171;
                break;
            case 10:
                var4 = 3;
                break;
            case 11:
                var4 = 72;
                break;
            case 12:
                var4 = 71;
                break;
            case 13:
                var4 = 77;
                break;
            case 14:
                var4 = 115;
                break;
            case 15:
                var4 = 94;
                break;
            case 16:
                var4 = 75;
                break;
            case 17:
                var4 = 155;
                break;
            case 18:
                var4 = 153;
                break;
            case 19:
                var4 = 19;
                break;
            case 20:
                var4 = 179;
                break;
            case 21:
                var4 = 216;
                break;
            case 22:
                var4 = 43;
                break;
            case 23:
                var4 = 201;
                break;
            case 24:
                var4 = 117;
                break;
            case 25:
                var4 = 61;
                break;
            case 26:
                var4 = 63;
                break;
            case 27:
                var4 = 170;
                break;
            case 28:
                var4 = 186;
                break;
            case 29:
                var4 = 23;
                break;
            case 30:
                var4 = 64;
                break;
            case 31:
                var4 = 238;
                break;
            case 32:
                var4 = 177;
                break;
            case 33:
                var4 = 172;
                break;
            case 34:
                var4 = 24;
                break;
            case 35:
                var4 = 44;
                break;
            case 36:
                var4 = 133;
                break;
            case 37:
                var4 = 124;
                break;
            case 38:
                var4 = 20;
                break;
            case 39:
                var4 = 22;
                break;
            case 40:
                var4 = 66;
                break;
            case 41:
                var4 = 175;
                break;
            case 42:
                var4 = 55;
                break;
            case 43:
                var4 = 219;
                break;
            case 44:
                var4 = 56;
                break;
            case 45:
                var4 = 191;
                break;
            case 46:
                var4 = 93;
                break;
            case 47:
                var4 = 139;
                break;
            case 48:
                var4 = 31;
                break;
            case 49:
                var4 = 232;
                break;
            case 50:
                var4 = 165;
                break;
            case 51:
                var4 = 129;
                break;
            case 52:
                var4 = 145;
                break;
            case 53:
                var4 = 239;
                break;
            case 54:
                var4 = 91;
                break;
            case 55:
                var4 = 141;
                break;
            case 56:
                var4 = 214;
                break;
            case 57:
                var4 = 167;
                break;
            case 58:
                var4 = 108;
                break;
            case 59:
                var4 = 114;
                break;
            case 60:
                var4 = 8;
                break;
            case 61:
                var4 = 90;
                break;
            case 62:
                var4 = 204;
                break;
            case 63:
                var4 = 230;
                break;
            case 64:
                var4 = 249;
                break;
            case 65:
                var4 = 227;
                break;
            case 66:
                var4 = 80;
                break;
            case 67:
                var4 = 199;
                break;
            case 68:
                var4 = 248;
                break;
            case 69:
                var4 = 25;
                break;
            case 70:
                var4 = 47;
                break;
            case 71:
                var4 = 252;
                break;
            case 72:
                var4 = 39;
                break;
            case 73:
                var4 = 220;
                break;
            case 74:
                var4 = 10;
                break;
            case 75:
                var4 = 116;
                break;
            case 76:
                var4 = 156;
                break;
            case 77:
                var4 = 33;
                break;
            case 78:
                var4 = 30;
                break;
            case 79:
                var4 = 254;
                break;
            case 80:
                var4 = 189;
                break;
            case 81:
                var4 = 166;
                break;
            case 82:
                var4 = 103;
                break;
            case 83:
                var4 = 4;
                break;
            case 84:
                var4 = 78;
                break;
            case 85:
                var4 = 2;
                break;
            case 86:
                var4 = 28;
                break;
            case 87:
                var4 = 158;
                break;
            case 88:
                var4 = 18;
                break;
            case 89:
                var4 = 50;
                break;
            case 90:
                var4 = 251;
                break;
            case 91:
                var4 = 231;
                break;
            case 92:
                var4 = 123;
                break;
            case 93:
                var4 = 5;
                break;
            case 94:
                var4 = 14;
                break;
            case 95:
                var4 = 15;
                break;
            case 96:
                var4 = 100;
                break;
            case 97:
                var4 = 250;
                break;
            case 98:
                var4 = 168;
                break;
            case 99:
                var4 = 187;
                break;
            case 100:
                var4 = 110;
                break;
            case 101:
                var4 = 32;
                break;
            case 102:
                var4 = 198;
                break;
            case 103:
                var4 = 210;
                break;
            case 104:
                var4 = 67;
                break;
            case 105:
                var4 = 88;
                break;
            case 106:
                var4 = 134;
                break;
            case 107:
                var4 = 70;
                break;
            case 108:
                var4 = 104;
                break;
            case 109:
                var4 = 84;
                break;
            case 110:
                var4 = 62;
                break;
            case 111:
                var4 = 79;
                break;
            case 112:
                var4 = 65;
                break;
            case 113:
                var4 = 211;
                break;
            case 114:
                var4 = 149;
                break;
            case 115:
                var4 = 97;
                break;
            case 116:
                var4 = 183;
                break;
            case 117:
                var4 = 226;
                break;
            case 118:
                var4 = 127;
                break;
            case 119:
                var4 = 81;
                break;
            case 120:
                var4 = 95;
                break;
            case 121:
                var4 = 52;
                break;
            case 122:
                var4 = 224;
                break;
            case 123:
                var4 = 253;
                break;
            case 124:
                var4 = 174;
                break;
            case 125:
                var4 = 208;
                break;
            case 126:
                var4 = 57;
                break;
            case 127:
                var4 = 105;
                break;
            case 128:
                var4 = 215;
                break;
            case 129:
                var4 = 240;
                break;
            case 130:
                var4 = 99;
                break;
            case 131:
                var4 = 137;
                break;
            case 132:
                var4 = 102;
                break;
            case 133:
                var4 = 142;
                break;
            case 134:
                var4 = 143;
                break;
            case 135:
                var4 = 212;
                break;
            case 136:
                var4 = 241;
                break;
            case 137:
                var4 = 217;
                break;
            case 138:
                var4 = 161;
                break;
            case 139:
                var4 = 49;
                break;
            case 140:
                var4 = 151;
                break;
            case 141:
                var4 = 109;
                break;
            case 142:
                var4 = 169;
                break;
            case 143:
                var4 = 146;
                break;
            case 144:
                var4 = 163;
                break;
            case 145:
                var4 = 233;
                break;
            case 146:
                var4 = 96;
                break;
            case 147:
                var4 = 35;
                break;
            case 148:
                var4 = 190;
                break;
            case 149:
                var4 = 205;
                break;
            case 150:
                var4 = 203;
                break;
            case 151:
                var4 = 7;
                break;
            case 152:
                var4 = 34;
                break;
            case 153:
                var4 = 38;
                break;
            case 154:
                var4 = 113;
                break;
            case 155:
                var4 = 126;
                break;
            case 156:
                var4 = 29;
                break;
            case 157:
                var4 = 247;
                break;
            case 158:
                var4 = 195;
                break;
            case 159:
                var4 = 101;
                break;
            case 160:
                var4 = 6;
                break;
            case 161:
                var4 = 120;
                break;
            case 162:
                var4 = 206;
                break;
            case 163:
                var4 = 176;
                break;
            case 164:
                var4 = 193;
                break;
            case 165:
                var4 = 11;
                break;
            case 166:
                var4 = 213;
                break;
            case 167:
                var4 = 12;
                break;
            case 168:
                var4 = 118;
                break;
            case 169:
                var4 = 221;
                break;
            case 170:
                var4 = 60;
                break;
            case 171:
                var4 = 1;
                break;
            case 172:
                var4 = 150;
                break;
            case 173:
                var4 = 69;
                break;
            case 174:
                var4 = 181;
                break;
            case 175:
                var4 = 147;
                break;
            case 176:
                var4 = 121;
                break;
            case 177:
                var4 = 51;
                break;
            case 178:
                var4 = 135;
                break;
            case 179:
                var4 = 225;
                break;
            case 180:
                var4 = 54;
                break;
            case 181:
                var4 = 222;
                break;
            case 182:
                var4 = 140;
                break;
            case 183:
                var4 = 40;
                break;
            case 184:
                var4 = 46;
                break;
            case 185:
                var4 = 234;
                break;
            case 186:
                var4 = 16;
                break;
            case 187:
                var4 = 243;
                break;
            case 188:
                var4 = 173;
                break;
            case 189:
                var4 = 112;
                break;
            case 190:
                var4 = 122;
                break;
            case 191:
                var4 = 106;
                break;
            case 192:
                var4 = 157;
                break;
            case 193:
                var4 = 255;
                break;
            case 194:
                var4 = 154;
                break;
            case 195:
                var4 = 98;
                break;
            case 196:
                var4 = 59;
                break;
            case 197:
                var4 = 188;
                break;
            case 198:
                var4 = 74;
                break;
            case 199:
                var4 = 68;
                break;
            case 200:
                var4 = 160;
                break;
            case 201:
                var4 = 119;
                break;
            case 202:
                var4 = 184;
                break;
            case 203:
                var4 = 76;
                break;
            case 204:
                var4 = 48;
                break;
            case 205:
                var4 = 246;
                break;
            case 206:
                var4 = 182;
                break;
            case 207:
                var4 = 107;
                break;
            case 208:
                var4 = 242;
                break;
            case 209:
                var4 = 180;
                break;
            case 210:
                var4 = 245;
                break;
            case 211:
                var4 = 136;
                break;
            case 212:
                var4 = 0;
                break;
            case 213:
                var4 = 21;
                break;
            case 214:
                var4 = 223;
                break;
            case 215:
                var4 = 244;
                break;
            case 216:
                var4 = 164;
                break;
            case 217:
                var4 = 207;
                break;
            case 218:
                var4 = 148;
                break;
            case 219:
                var4 = 144;
                break;
            case 220:
                var4 = 178;
                break;
            case 221:
                var4 = 92;
                break;
            case 222:
                var4 = 85;
                break;
            case 223:
                var4 = 228;
                break;
            case 224:
                var4 = 236;
                break;
            case 225:
                var4 = 83;
                break;
            case 226:
                var4 = 200;
                break;
            case 227:
                var4 = 45;
                break;
            case 228:
                var4 = 192;
                break;
            case 229:
                var4 = 132;
                break;
            case 230:
                var4 = 138;
                break;
            case 231:
                var4 = 196;
                break;
            case 232:
                var4 = 42;
                break;
            case 233:
                var4 = 73;
                break;
            case 234:
                var4 = 194;
                break;
            case 235:
                var4 = 128;
                break;
            case 236:
                var4 = 197;
                break;
            case 237:
                var4 = 229;
                break;
            case 238:
                var4 = 17;
                break;
            case 239:
                var4 = 125;
                break;
            case 240:
                var4 = 13;
                break;
            case 241:
                var4 = 26;
                break;
            case 242:
                var4 = 86;
                break;
            case 243:
                var4 = 162;
                break;
            case 244:
                var4 = 82;
                break;
            case 245:
                var4 = 131;
                break;
            case 246:
                var4 = 37;
                break;
            case 247:
                var4 = 27;
                break;
            case 248:
                var4 = 9;
                break;
            case 249:
                var4 = 185;
                break;
            case 250:
                var4 = 89;
                break;
            case 251:
                var4 = 159;
                break;
            case 252:
                var4 = 58;
                break;
            case 253:
                var4 = 202;
                break;
            case 254:
                var4 = 235;
                break;
            default:
                var4 = 111;
        }
        int var5 = (param1 & 255) - var4;
        if (var5 < 0) {
            var5 += 256;
        }
        int var6 = ((param1 & 65535) >>> 8) - var4;
        if (var6 < 0) {
            var6 += 256;
        }
        for (int var7 = 0; var7 < var3.length; var7++) {
            if (var7 % 2 == 0) {
                var3[var7] = (char)(var3[var7] ^ var5);
                var5 = (((var5 >>> 3) | (var5 << 5)) ^ var3[var7]) & 255;
            } else {
                var3[var7] = (char)(var3[var7] ^ var6);
                var6 = (((var6 >>> 3) | (var6 << 5)) ^ var3[var7]) & 255;
            }
        }
        b[var2] = new java.lang.String(var3).intern();
        return b[var2];
    }

    static {
        java.lang.String[] var5 = new java.lang.String[3];
        int var3 = 0;
        java.lang.String var2 = "\267\220G'\203/~\236\205\217iN\325s(\021\336uMmw}.s\234\014\2069\000\022\223\027\365c\022\210\214M`7\362kE\236\323\200-N\214\010\012\350x\006\030\274/r\265\027";
        int var4 = var2.length();
        int var1 = 5;
        int var0 = -1;
        while (true) {
            var0++;
            char[] var6 = var2.substring(var0, var0 + var1).toCharArray();
            for (int var7 = 0; var7 < var6.length; var7++) {
                int var8;
                switch (var7 % 7) {
                    case 0:
                        var8 = 43;
                        break;
                    case 1:
                        var8 = 82;
                        break;
                    case 2:
                        var8 = 67;
                        break;
                    case 3:
                        var8 = 56;
                        break;
                    case 4:
                        var8 = 127;
                        break;
                    case 5:
                        var8 = 34;
                        break;
                    default:
                        var8 = 83;
                }
                var6[var7] = (char)(var6[var7] ^ var8 ^ 99);
            }
            var5[var3++] = new java.lang.String(var6).intern();
            var0 = var0 + var1;
            if (var0 >= var4) {
                break;
            }
            var1 = var2.charAt(var0);
        }
        a = var5;
        b = new java.lang.String[3];
    }
}

   private final void a(String group, String selected, Map<String, IlllllIlIlllllIIlIIlIllIIIlllIIlllIlIlIIIIllllIIIIlIIllllIIlllIllllIIlllIlllIIIIlIIIl.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll> items) {
      List<String> order = CollectionsKt.toList(items.keySet());
      boolean active = Y();
      int index = order.indexOf(selected);
      if (active && index < 0) return;
      try {
         Minecraft client = Minecraft.getInstance();
         Intrinsics.checkNotNullExpressionValue(client, "getInstance(...)");
         client.execute(() -> b(client, this, group, index));
      } catch (Exception failure) {
         // The original skips the pending selection if scheduling failed.
         return;
      }
   }

   @NotNull
   @Override
   protected Set<Path> a(@NotNull Map<String, ? extends IlllllIlIlllllIIlIIlIllIIIlllIIlllIlIlIIIIllllIIIIlIIllllIIlllIllllIIlllIlllIIIIlIIIl.llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll> items) {
      Intrinsics.checkNotNullParameter(items, "items");
      boolean alternate = ac();
      Path path = this.llIlIIlIlIIllIlIIIlIIlIlIIIlIlIIIIIIIIIllllIlIllIIlIIlIllIIIIIIlIlIllIIIllIlllllIlllI;
      return alternate || path != null && java.nio.file.Files.exists(path)
            ? SetsKt.setOf(path) : SetsKt.emptySet();
   }

   @Override
   public void c(int index) {
      boolean alternate = ac();
      String group = this.IIIlIIIIIlIllIIllIlIIllIIllIlllIllIIIllIlIlIlIIIIIllIIIIlIlllIIIIIllIIlIIlIllIllIIIll;
      if (alternate) return;
      if (group != null && index >= 0) {
         try {
            if (index < this.w().length) {
               String current = this.H();
               if (current != null) this.lIllIIllIlllIlIlllIllIlIlIIIllllllllllIlllIllIlIIlIIlllIlIIlllIlIIIlllIIllIIllIllIlII.put(group, current);
            }
         } catch (Exception failure) {
            // Keep the original parent selection even when remembering the prior selection fails.
         }
      }
      super.c(index);
   }

   @Override
   public void a(@NotNull llIlIIlllIllIllIlIIllllIIllIIlIIIlIlIIllIlIllIlIIllIlIlIlIIIlIIIllIlIIlIIlIllIlIIllll data) {
      Intrinsics.checkNotNullParameter(data, "data");
      data.a("index", Integer.valueOf(this.z()));
      boolean active = Y();
      llIlIIlllIllIllIlIIllllIIllIIlIIIlIlIIllIlIllIlIIllIlIlIlIIIlIIIllIlIIlIIlIllIlIIllll routes = new llIlIIlllIllIllIlIIllllIIllIIlIIIlIlIIllIlIllIlIIllIlIlIlIIIlIIIllIlIIlIIlIllIlIIllll();
      boolean attach = true;
      for (Map.Entry<String,String> entry : this.lIllIIllIlllIlIlllIllIlIlIIIllllllllllIlllIllIlIIlIIlllIlIIlllIlIIIlllIIllIIllIllIlII.entrySet()) {
         routes.a(entry.getKey(), (Object)entry.getValue());
         if (!active) {
            attach = false;
            break;
         }
      }
      if (attach) data.a("locationRoutes", routes);
      if (me.octo.client.utils.lllIlIIllIlIIIIIllllIllIlllllIlIIIIIIlIlIllIIlIIlllIllIlllllIIIIIIlIIIIIlIllllIlllIll.f() == null) b(!active);
   }

   @Override
   public void b(@NotNull llIlIIlllIllIllIlIIllllIIllIIlIIIlIlIIllIlIllIlIIllIlIlIlIIIlIIIllIlIIlIIlIllIlIIllll data) {
      boolean alternate = ac();
      if (!alternate) {
         Intrinsics.checkNotNullParameter(data, "data");
         this.d(llIlIIlllIllIllIlIIllllIIllIIlIIIlIlIIllIlIllIlIIllIlIlIlIIIlIIIllIlIIlIIlIllIlIIllll.a(data, "index", 0, 2, null));
         if (this.z() >= this.w().length) this.d(0);
      }
      llIlIIlllIllIllIlIIllllIIllIIlIIIlIlIIllIlIllIlIIllIlIlIlIIIlIIIllIlIIlIIlIllIlIIllll routes = data.a(alternate ? "data" : "locationRoutes");
      if (routes != null) {
         this.lIllIIllIlllIlIlllIllIlIlIIIllllllllllIlllIllIlIIlIIlllIlIIlllIlIIIlllIIllIIllIllIlII.clear();
         for (String group : CollectionsKt.listOf("hub", "crimson_isle", "winter_island",
               "crystal_hollows", "spider_den", "end", "park")) {
            String saved = routes.a(group, "");
            if (alternate) break;
            if (!saved.isEmpty()) this.lIllIIllIlllIlIlllIllIlIlIIIllllllllllIlllIllIlIIlIIlllIlIIlllIlIIIlllIIllIIllIllIlII.put(group, saved);
         }
      }
      this.C();
   }

   @NotNull
   public final me.octo.client.IIIIIIIIlIIIIIlIlllIllllIllllIlIlllIIllIIlllIIIlIIIlllIlIlIlIIlllIIlllIIIIIlIIIlIIllI W() {
      return IIlllIllIIllIIllIlIIlIlIlIlllllllIllIllIIIIllllIlIIIIIIlIllIIlllIlIlIIIIllllIlllllIIl.IIIIlIlllllIlIlIIIlllIlIIIllIlIIIIlIllllIlllIIlllIlllllIIIlIlIllllIlllllIllIlIIlllllI
         .g();
   }

   @Nullable
   public final String X() {
      return llIIIIllllIIIIlIIIlIlllllIllllIlIlIlIlIlIlIIlIIIllllIIlIllllIIlIlllIlIlIlIIIlllllIlll.llIlIIlIlIIllIlIIIlIIlIlIIIlIlIIIIIIIIIllllIlIllIIlIIlIllIIIIIIlIlIllIIIllIlllllIlllI
         .b(this.W());
   }

   private static final void a(IIIlllllIlIIlllIllllIllIlllIlllIIIIIlIlIllIllIlIlIlIlIIIIIIlIIIIlIIIllllIllllllIIIIll owner, String group, int index) {
      boolean active = Y();
      try {
         boolean matches = Intrinsics.areEqual(owner.IIIlIIIIIlIllIIllIlIIllIIllIlllIllIIIllIlIlIlIIIIIllIIIIlIlllIIIIIllIIlIIlIllIllIIIll, group);
         if (active && !matches) return;
         int test = active ? index : matches ? 1 : 0;
         if (test < owner.w().length) owner.d(index);
      } catch (Exception failure) {
         // Delayed selection is best effort in the original, including index lookup.
         return;
      }
   }

   private static final void a(Minecraft client, IIIlllllIlIIlllIllllIllIlllIlllIIIIIlIlIllIllIlIlIlIlIIIIIIlIIIIlIIIllllIllllllIIIIll owner, String group, int index) {
      try {
         Thread.sleep(100L);
      } catch (InterruptedException interruption) {
         throw IIIlllllIlIIlllIllllIllIlllIlllIIIIIlIlIllIllIlIlIlIlIIIIIIlIIIIlIIIllllIllllllIIIIll.sneakyThrow(interruption);
      }
      client.execute(() -> a(owner, group, index));
   }

   @SuppressWarnings("unchecked")
   private static <E extends Throwable> RuntimeException sneakyThrow(Throwable error) throws E {
      throw (E)error;
   }

   private static final void b(
      Minecraft var0, IIIlllllIlIIlllIllllIllIlllIlllIIIIIlIlIllIllIlIlIlIlIIIIIIlIIIIlIIIllllIllllllIIIIll var1, String var2, int var3
   ) {
      new Thread(() -> a(var0, var1, var2, var3)).start();
   }

   public static void b(boolean var0) {
      IIIlllIIIIlIIllIlIIIllIIIllllllIIIIIIlIIIlllllIIIlllllIIIIIlIIlIIlIIIIIIIIlIlllIIlIlI = var0;
   }

   public static boolean Y() {
      return IIIlllIIIIlIIllIlIIIllIIIllllllIIIIIIlIIIlllllIIIlllllIIIIIlIIlIIlIIIIIIIIlIlllIIlIlI;
   }

   public static boolean ac() {
      boolean var0 = Y();

      try {
         return !var0;
      } catch (IllegalStateException var1) {
         throw (RuntimeException)a(var1);
      }
   }

   private static Exception a(Exception var0) {
      return var0;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static {
      char[] var20 = null; // PX-FIX
   pxClinit: {
      String[] var5 = new String[20];
      int var3 = 0;
      String var2 = "Le\u0019ì \u0083êp\u0003l/{4èýþ®ìW·X\nfyÄÉð4ååpb\u008e$)0J/\u0003q<-ün¯ø@¼6Ë¯\u0080`\u0001uv`Í\u0004C\u0080\u0010f\u0004\u0090ôúâ\u0005\u0091÷öbl\u0010æ\u00924 ö=Cj\u0005O~QÌ\u000f+F\u000e\u0017Ó\u0084ÃÉØÔiÅ\u0005\u008ftË\u007f\u000b\u00ad\fÊq\u0014Ì¶ñNO¹\u0004rF6¾\r\u009a<@íì±s;&«âØñ\u0004d\u009d¦Á\u0003ø\u0092ü\r}U\u0006LÔ¤Ã\u0094x÷·ýà\u000f\u0081\\¢\u009eT+d/\u008aÚ\u0002\u0097J\u001cà\u0005«\u0091±®\u0084\u0005øaÚáÃ\u000eÜ\u0085ý\tæ\u00811By`\u0018Ø9ê\u0003¼dÞ";
      int var4 = "Le\u0019ì \u0083êp\u0003l/{4èýþ®ìW·X\nfyÄÉð4ååpb\u008e$)0J/\u0003q<-ün¯ø@¼6Ë¯\u0080`\u0001uv`Í\u0004C\u0080\u0010f\u0004\u0090ôúâ\u0005\u0091÷öbl\u0010æ\u00924 ö=Cj\u0005O~QÌ\u000f+F\u000e\u0017Ó\u0084ÃÉØÔiÅ\u0005\u008ftË\u007f\u000b\u00ad\fÊq\u0014Ì¶ñNO¹\u0004rF6¾\r\u009a<@íì±s;&«âØñ\u0004d\u009d¦Á\u0003ø\u0092ü\r}U\u0006LÔ¤Ã\u0094x÷·ýà\u000f\u0081\\¢\u009eT+d/\u008aÚ\u0002\u0097J\u001cà\u0005«\u0091±®\u0084\u0005øaÚáÃ\u000eÜ\u0085ý\tæ\u00811By`\u0018Ø9ê\u0003¼dÞ"
         .length();
      b(true);
      char var1 = '\n';
      int var8 = -1;

      label52:
      while (true) {
         byte var10000 = 69;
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
                     case 0 -> 112;
                     case 1 -> 108;
                     case 2 -> 7;
                     case 3 -> 58;
                     case 4 -> 47;
                     case 5 -> 46;
                     default -> 112;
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
                     j = var5;
                     k = new String[20];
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

                  var2 = "\u001f¶E±£\u001cf\u001aj4l>S\u0001JÐ\fßuÄ\u00180\u0095°\u008aîÏ\u0012\u001e";
                  var4 = "\u001f¶E±£\u001cf\u001aj4l>S\u0001JÐ\fßuÄ\u00180\u0095°\u008aîÏ\u0012\u001e".length();
                  var1 = 16;
                  var8 = -1;
            }

            var10000 = 18;
            var10001 = var2.substring(++var8, var8 + var1);
            var10002 = 0;
         }
      }
   }
}

   private static String e(int var0, int var1) {
      int var2 = (var0 ^ -18623) & 65535;
      if (k[var2] == null) {
         char[] var3 = j[var2].toCharArray();

         short var4 = switch (var3[0] & 0xFF) {
            case 0 -> 255;
            case 1 -> 126;
            case 2 -> 151;
            case 3 -> 77;
            case 4 -> 208;
            case 5 -> 236;
            case 6 -> 148;
            case 7 -> 0;
            case 8 -> 117;
            case 9 -> 114;
            case 10 -> 201;
            case 11 -> 222;
            case 12 -> 204;
            case 13 -> 158;
            case 14 -> 10;
            case 15 -> 232;
            case 16 -> 54;
            case 17 -> 212;
            case 18 -> 179;
            case 19 -> 71;
            case 20 -> 146;
            case 21 -> 127;
            case 22 -> 241;
            case 23 -> 32;
            case 24 -> 35;
            case 25 -> 64;
            case 26 -> 178;
            case 27 -> 141;
            case 28 -> 159;
            case 29 -> 87;
            case 30 -> 60;
            case 31 -> 73;
            case 32 -> 55;
            case 33 -> 176;
            case 34 -> 214;
            case 35 -> 246;
            case 36 -> 184;
            case 37 -> 61;
            case 38 -> 166;
            case 39 -> 136;
            case 40 -> 90;
            case 41 -> 172;
            case 42 -> 191;
            case 43 -> 112;
            case 44 -> 181;
            case 45 -> 253;
            case 46 -> 147;
            case 47 -> 244;
            case 48 -> 72;
            case 49 -> 217;
            case 50 -> 139;
            case 51 -> 68;
            case 52 -> 120;
            case 53 -> 103;
            case 54 -> 81;
            case 55 -> 173;
            case 56 -> 251;
            case 57 -> 5;
            case 58 -> 183;
            case 59 -> 250;
            case 60 -> 219;
            case 61 -> 242;
            case 62 -> 24;
            case 63 -> 247;
            case 64 -> 170;
            case 65 -> 118;
            case 66 -> 15;
            case 67 -> 33;
            case 68 -> 157;
            case 69 -> 195;
            case 70 -> 38;
            case 71 -> 153;
            case 72 -> 205;
            case 73 -> 137;
            case 74 -> 131;
            case 75 -> 161;
            case 76 -> 95;
            case 77 -> 230;
            case 78 -> 149;
            case 79 -> 91;
            case 80 -> 3;
            case 81 -> 96;
            case 82 -> 80;
            case 83 -> 119;
            case 84 -> 18;
            case 85 -> 19;
            case 86 -> 197;
            case 87 -> 128;
            case 88 -> 88;
            case 89 -> 235;
            case 90 -> 209;
            case 91 -> 115;
            case 92 -> 185;
            case 93 -> 12;
            case 94 -> 122;
            case 95 -> 8;
            case 96 -> 187;
            case 97 -> 7;
            case 98 -> 56;
            case 99 -> 140;
            case 100 -> 160;
            case 101 -> 53;
            case 102 -> 142;
            case 103 -> 62;
            case 104 -> 113;
            case 105 -> 188;
            case 106 -> 100;
            case 107 -> 31;
            case 108 -> 224;
            case 109 -> 67;
            case 110 -> 239;
            case 111 -> 59;
            case 112 -> 16;
            case 113 -> 150;
            case 114 -> 152;
            case 115 -> 104;
            case 116 -> 215;
            case 117 -> 254;
            case 118 -> 156;
            case 119 -> 82;
            case 120 -> 238;
            case 121 -> 52;
            case 122 -> 240;
            case 123 -> 79;
            case 124 -> 2;
            case 125 -> 129;
            case 126 -> 237;
            case 127 -> 248;
            case 128 -> 65;
            case 129 -> 40;
            case 130 -> 39;
            case 131 -> 99;
            case 132 -> 221;
            case 133 -> 192;
            case 134 -> 57;
            case 135 -> 29;
            case 136 -> 48;
            case 137 -> 111;
            case 138 -> 182;
            case 139 -> 145;
            case 140 -> 207;
            case 141 -> 4;
            case 142 -> 107;
            case 143 -> 26;
            case 144 -> 121;
            case 145 -> 124;
            case 146 -> 45;
            case 147 -> 74;
            case 148 -> 234;
            case 149 -> 210;
            case 150 -> 63;
            case 151 -> 169;
            case 152 -> 94;
            case 153 -> 167;
            case 154 -> 21;
            case 155 -> 227;
            case 156 -> 46;
            case 157 -> 196;
            case 158 -> 76;
            case 159 -> 105;
            case 160 -> 93;
            case 161 -> 27;
            case 162 -> 216;
            case 163 -> 202;
            case 164 -> 162;
            case 165 -> 98;
            case 166 -> 171;
            case 167 -> 11;
            case 168 -> 198;
            case 169 -> 252;
            case 170 -> 138;
            case 171 -> 199;
            case 172 -> 6;
            case 173 -> 218;
            case 174 -> 135;
            case 175 -> 194;
            case 176 -> 134;
            case 177 -> 49;
            case 178 -> 163;
            case 179 -> 84;
            case 180 -> 43;
            case 181 -> 243;
            case 182 -> 190;
            case 183 -> 42;
            case 184 -> 86;
            case 185 -> 165;
            case 186 -> 229;
            case 187 -> 189;
            case 188 -> 220;
            case 189 -> 50;
            case 190 -> 133;
            case 191 -> 180;
            case 192 -> 211;
            case 193 -> 155;
            case 194 -> 200;
            case 195 -> 233;
            case 196 -> 85;
            case 197 -> 108;
            case 198 -> 168;
            case 199 -> 225;
            case 200 -> 228;
            case 201 -> 22;
            case 202 -> 30;
            case 203 -> 193;
            case 204 -> 1;
            case 205 -> 154;
            case 206 -> 75;
            case 207 -> 177;
            case 208 -> 143;
            case 209 -> 37;
            case 210 -> 58;
            case 211 -> 41;
            case 212 -> 116;
            case 213 -> 66;
            case 214 -> 186;
            case 215 -> 14;
            case 216 -> 213;
            case 217 -> 25;
            case 218 -> 20;
            case 219 -> 70;
            case 220 -> 9;
            case 221 -> 51;
            case 222 -> 34;
            case 223 -> 13;
            case 224 -> 206;
            case 225 -> 106;
            case 226 -> 102;
            case 227 -> 23;
            case 228 -> 175;
            case 229 -> 36;
            case 230 -> 89;
            case 231 -> 123;
            case 232 -> 226;
            case 233 -> 223;
            case 234 -> 203;
            case 235 -> 125;
            case 236 -> 132;
            case 237 -> 231;
            case 238 -> 110;
            case 239 -> 174;
            case 240 -> 44;
            case 241 -> 47;
            case 242 -> 144;
            case 243 -> 249;
            case 244 -> 28;
            case 245 -> 245;
            case 246 -> 92;
            case 247 -> 69;
            case 248 -> 17;
            case 249 -> 109;
            case 250 -> 130;
            case 251 -> 83;
            case 252 -> 101;
            case 253 -> 78;
            case 254 -> 97;
            default -> 164;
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

         k[var2] = new String(var3).intern();
      }

      return k[var2];
   }
}
