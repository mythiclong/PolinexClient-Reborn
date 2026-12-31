/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Pair
 *  kotlin.Result
 *  kotlin.ResultKt
 *  kotlin.TuplesKt
 *  kotlin.Unit
 *  kotlin.collections.ArraysKt
 *  kotlin.collections.CollectionsKt
 *  kotlin.collections.SetsKt
 *  kotlin.comparisons.ComparisonsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.CoroutineContext
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.Intrinsics
 *  kotlinx.coroutines.BuildersKt
 *  kotlinx.coroutines.CoroutineScope
 *  kotlinx.coroutines.CoroutineScopeKt
 *  kotlinx.coroutines.Dispatchers
 *  kotlinx.coroutines.Job
 *  kotlinx.coroutines.Job$DefaultImpls
 *  kotlinx.coroutines.SupervisorKt
 *  kotlinx.coroutines.TimeoutCancellationException
 *  kotlinx.coroutines.channels.BufferOverflow
 *  kotlinx.coroutines.flow.Flow
 *  kotlinx.coroutines.flow.FlowCollector
 *  kotlinx.coroutines.flow.FlowKt
 *  kotlinx.coroutines.flow.MutableSharedFlow
 *  kotlinx.coroutines.flow.SharedFlow
 *  kotlinx.coroutines.flow.SharedFlowKt
 *  net.minecraft.client.Minecraft
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package me.octo.client;

import java.io.File;
import java.io.IOException;
import java.lang.invoke.LambdaMetafactory;
import java.nio.file.FileSystems;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardWatchEventKinds;
import java.nio.file.WatchEvent;
import java.nio.file.WatchKey;
import java.nio.file.WatchService;
import java.nio.file.attribute.FileAttribute;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.TimeoutCancellationException;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.SharedFlow;
import kotlinx.coroutines.flow.SharedFlowKt;
import me.octo.client.IllIIlllIlIIllIIIlIIIIIIlIIIIIIlIlIlIIlIIlIllIllllIIlIllllllIIlIllIlIlIIIIIllIllIIlIl;
import me.octo.client.lIIlIlIIlIIIlIlIlIIlllIllIllllIlllIlIIIllIlIlIllIlIIIIlllIlIlIlIIlIlllIIIIIllIllllIII;
import me.octo.client.llIlIIlllIllIllIlIIllllIIllIIlIIIlIlIIllIlIllIlIIllIlIlIlIIIlIIIllIlIIlIIlIllIlIIllll;
import net.minecraft.client.Minecraft;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public abstract class lIIIlllIlIIlIlIIlIIIllllllIllIllllIIIIIlIIIIllIlllIIIllIllIIIlllIIlIIlIllIIllIIlIllII<T>
extends lIIlIlIIlIIIlIlIlIIlllIllIllllIlllIlIIIllIlIlIllIlIIIIlllIlIlIlIIlIlllIIIIIllIllllIII {

    @NotNull
    private final String[] lIlIIllIIIIIIIIlIllIllIllIIIlIlllIlIlIllIlIIlllIllIIIllllllIlIlIIlIIIllIIIlIIlIIIIlll;
    @NotNull
    private final String IlIIlllIllIIlIlllIlIIlIIlIIIlllIIIllIlIllllllIlllIIIIIIlIlIIIIllIIlllIIlIlIIIIlllllII;
    @NotNull
    private final String llIllIllIllllllIllIlIIIlIllIIlIlIllIllIllIIIllIIlIlIIIllllllllIllIlllllIlIIlIlIlllllI;
    @NotNull
    private final String lIIIIIIlllIlllllIlllIllIIIlIlllIllIlIllIIIlllIlIllIlIllllllIIlIIlIlllIIIlIIIlIIlIlIIl;
    @NotNull
    private final CoroutineScope lllIlIIIIIllIIIIlllIlllIIIlllIllllIIIlIIlIlIIlllIIIIIlIllIlIlIlllIlIIlllIIlIlIIlllIlI;
    private final WatchService lIIlIlIlIllIlIIIlllIllllIllIIlllllIlIlIIlIIlIIlIIlllIlllIIllIIlllIIIIIlIIIIIlIlllllIl;
    @Nullable
    private Job lIlIIIlIlIllllIlIIllIIllIIIIllllIIlIIlllIlIIIlIIlIIIlllIlIllIIlIllllIIIlIlIllIIllIlll;
    @Nullable
    private Job IIllIlIIIIlIllllllllllIlIIllIIIIllIlIllIlllIIlIIlIIIIIlIlIIlIlIIlIllIllIIIIIllllIlIIl;
    @NotNull
    private final ConcurrentHashMap<Path, WatchKey> llIIlIIIlIlIlIIIllIlIlllllllllIllIlIlIIIlIlIllIllIIIllIIlllllIIllIlIIlIllllIlIllIlllI;
    @NotNull
    private final ConcurrentHashMap<String, String> IllIlllIlIIlIlIllIlllIlIlIIIIIIIllllllIIIIIllIIIlIlIllllIlllIllIllllIllllIlllllIllIIl;
    @NotNull
    private final ConcurrentHashMap<String, String> IlIlIlIIIIIlIllllllIllIIIIllIlIIlIIIlllllIllIIlIIlIIIllIlIlIIllIlIIllIIllllIlIIllIlIl;
    @NotNull
    private final ConcurrentHashMap<String, T> IIllllIllllIIIIllIIlIllIIlIllIlIlllIlIlIlIIIllIllIllIllIlIIIlllIlllIlIllllIlIIlIIllll;
    @Nullable
    private volatile String IIllIlIlIlIIlIIIlIIIIlIlIllllIlIlIIIIlIIlIIlIIlllIllllllIlIIIlIllIllIlllIlIllIllIllIl;
    @NotNull
    private final MutableSharedFlow<Unit> llIIllIIllIlIIlIIllllIlIlIIllIlIIIlIIlIIIIlIIIIllIllllIIlIIlllIllIllIlIllIIlllIlIlIlI;
    private volatile boolean IllIIlllIIIlllllIlIIIllllIllIIlIIIIIlIIIIIIlIlllllllIIIlllIIllllIlIlIlIIlIlIIlllIllll;
    private static String lllllIllllIlIIIIIIlllIIllllllIlIlIIlIIllIIlllllIIlIIIIIIlllllIIllllllllIIIlllIlllllll;
    private static String[] f;
    private static String[] g;

    public lIIIlllIlIIlIlIIlIIIllllllIllIllllIIIIIlIIIIllIlllIIIllIllIIIlllIIlIIlIllIIllIIlIllII(@NotNull String string, @NotNull String string2, @NotNull String[] stringArray, @NotNull String string3, @NotNull String string4, @NotNull String string5) {
        String[] stringArray2;
        Intrinsics.checkNotNullParameter((Object)string, (String)"name");
        Intrinsics.checkNotNullParameter((Object)string2, (String)"description");
        Intrinsics.checkNotNullParameter((Object)stringArray, (String)"staticOptions");
        Intrinsics.checkNotNullParameter((Object)string3, (String)"loadingLabel");
        Intrinsics.checkNotNullParameter((Object)string4, (String)"emptyLabel");
        Intrinsics.checkNotNullParameter((Object)string5, (String)"errorLabel");
        if (stringArray.length == 0) {
            String[] stringArray3 = new String[]{string3};
            stringArray2 = stringArray3;
        } else {
            stringArray2 = stringArray;
        }
        String[] stringArray4 = stringArray2;
        super(string, string2, Arrays.copyOf(stringArray4, stringArray4.length));
        this.lIlIIllIIIIIIIIlIllIllIllIIIlIlllIlIlIllIlIIlllIllIIIllllllIlIlIIlIIIllIIIlIIlIIIIlll = stringArray;
        this.IlIIlllIllIIlIlllIlIIlIIlIIIlllIIIllIlIllllllIlllIIIIIIlIlIIIIllIIlllIIlIlIIIIlllllII = string3;
        this.llIllIllIllllllIllIlIIIlIllIIlIlIllIllIllIIIllIIlIlIIIllllllllIllIlllllIlIIlIlIlllllI = string4;
        this.lIIIIIIlllIlllllIlllIllIIIlIlllIllIlIllIIIlllIlIllIlIllllllIIlIIlIlllIIIlIIIlIIlIlIIl = string5;
        this.lllIlIIIIIllIIIIlllIlllIIIlllIllllIIIlIIlIlIIlllIIIIIlIllIlIlIlllIlIIlllIIlIlIIlllIlI = CoroutineScopeKt.CoroutineScope((CoroutineContext)Dispatchers.getIO().plus((CoroutineContext)SupervisorKt.SupervisorJob((Job)null)));
        try {
            this.lIIlIlIlIllIlIIIlllIllllIllIIlllllIlIlIIlIIlIIlIIlllIlllIIllIIlllIIIIIlIIIIIlIlllllIl = FileSystems.getDefault().newWatchService();
        }
        catch (IOException iOException) {
            throw sneakyThrow(iOException);
        }
        this.llIIlIIIlIlIlIIIllIlIlllllllllIllIlIlIIIlIlIllIllIIIllIIlllllIIllIlIIlIllllIlIllIlllI = new ConcurrentHashMap();
        this.IllIlllIlIIlIlIllIlllIlIlIIIIIIIllllllIIIIIllIIIlIlIllllIlllIllIllllIllllIlllllIllIIl = new ConcurrentHashMap();
        this.IlIlIlIIIIIlIllllllIllIIIIllIlIIlIIIlllllIllIIlIIlIIIllIlIlIIllIlIIllIIllllIlIIllIlIl = new ConcurrentHashMap();
        this.IIllllIllllIIIIllIIlIllIIlIllIlIlllIlIlIlIIIllIllIllIllIlIIIlllIlllIlIllllIlIIlIIllll = new ConcurrentHashMap();
        this.llIIllIIllIlIIlIIllllIlIlIIllIlIIIlIIlIIIIlIIIIllIllllIIlIIlllIllIllIlIllIIlllIlIlIlI = SharedFlowKt.MutableSharedFlow(0, 64, BufferOverflow.DROP_OLDEST);
        BuildersKt.launch(this.lllIlIIIIIllIIIIlllIlllIIIlllIllllIIIlIIlIlIIlllIIIIIlIllIlIlIlllIlIIlllIIlIlIIlllIlI, kotlin.coroutines.EmptyCoroutineContext.INSTANCE,
                kotlinx.coroutines.CoroutineStart.DEFAULT, (Function2) new IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll<>(this, null));
        Runtime.getRuntime().addShutdownHook(new Thread(() -> lIIIlllIlIIlIlIIlIIIllllllIllIllllIIIIIlIIIIllIlllIIIllIllIIIlllIIlIIlIllIIllIIlIllII.a(this)));
    }

    @NotNull
    public final String d(@NotNull String string) {
        Intrinsics.checkNotNullParameter((Object)string, (String)"display");
        String string2 = this.IllIlllIlIIlIlIllIlllIlIlIIIIIIIllllllIIIIIllIIIlIlIllllIlllIllIllllIllllIlllllIllIIl.getOrDefault(string, string);
        Intrinsics.checkNotNullExpressionValue((Object)string2, (String)"getOrDefault(...)");
        return string2;
    }

    @NotNull
    protected abstract Path E();

    @Nullable
    protected abstract Object a(@NotNull Continuation<? super Map<String, ? extends T>> var1);

    @NotNull
    protected abstract String a(T var1);

    @NotNull
    protected abstract String b(T var1);

    protected boolean c(T t) {
        return true;
    }

    @NotNull
    protected Set<Path> a(@NotNull Map<String, ? extends T> map) {
        Intrinsics.checkNotNullParameter(map, (String)"items");
        return SetsKt.setOf(this.E());
    }

    protected final void b(@NotNull Map<String, ? extends T> items) {
        Intrinsics.checkNotNullParameter(items, (String)"items");
        this.IllIlllIlIIlIlIllIlllIlIlIIIIIIIllllllIIIIIllIIIlIlIllllIlllIllIllllIllllIlllllIllIIl.clear();
        this.IlIlIlIIIIIlIllllllIllIIIIllIlIIlIIIlllllIllIIlIIlIIIllIlIlIIllIlIIllIIllllIlIIllIlIl.clear();
        for (Map.Entry<String, ? extends T> entry : items.entrySet()) {
            String display = this.a(entry.getValue());
            this.IllIlllIlIIlIlIllIlllIlIlIIIIIIIllllllIIIIIllIIIlIlIllllIlllIllIllllIllllIlllllIllIIl.put(display, entry.getKey());
            this.IlIlIlIIIIIlIllllllIllIIIIllIlIIlIIIlllllIllIIlIIlIIIllIlIlIIllIlIIllIIllllIlIIllIlIl.put(entry.getKey(), display);
        }
    }

    public final void F() {
        if (IllIIlllIlIIllIIIlIIIIIIlIIIIIIlIlIlIIlIIlIllIllllIIlIllllllIIlIllIlIlIIIIIllIllIIlIl.ao() == null && !this.IllIIlllIIIlllllIlIIIllllIllIIlIIIIIlIIIIIIlIlllllllIIIlllIIllllIlIlIlIIlIlIIlllIllll) {
            System.out.println((Object) "[WatchDrivenDropdownSetting] Ignoring refreshNow - not yet initialized");
            return;
        }
        BuildersKt.launch(this.lllIlIIIIIllIIIIlllIlllIIIlllIllllIIIlIIlIlIIlllIIIIIlIllIlIlIlllIlIIlllIIlIlIIlllIlI, kotlin.coroutines.EmptyCoroutineContext.INSTANCE,
                kotlinx.coroutines.CoroutineStart.DEFAULT, (Function2) new llllIllIIlllIllIIlllIllIIIIlIlIIIIIllIIIlIlllIIllIIllllllIlIlllIIIllIlIIlIlIIllIIIIll<>(this, null));
    }

    /*
     * Loose catch block
     */
    public final void G() {
        String[] gate = IllIIlllIlIIllIIIlIIIIIIlIIIIIIlIlIlIIlIIlIllIllllIIlIllllllIIlIllIlIlIIIIIllIllIIlIl.ao();
        if (gate == null) {
            Job first = this.lIlIIIlIlIllllIlIIllIIllIIIIllllIIlIIlllIlIIIlIIlIIIlllIlIllIIlIllllIIIlIlIllIIllIlll;
            if (first != null) {
                first.cancel((java.util.concurrent.CancellationException)null);
            }
        }
        Job second = this.IIllIlIIIIlIllllllllllIlIIllIIIIllIlIllIlllIIlIIlIIIIIlIlIIlIlIIlIllIllIIIIIllllIlIIl;
        if (second != null) {
            second.cancel((java.util.concurrent.CancellationException)null);
        }
        CoroutineScopeKt.cancel(this.lllIlIIIIIllIIIIlllIlllIIIlllIllllIIIlIIlIlIIlllIIIIIlIllIlIlIlllIlIIlllIIlIlIIlllIlI,
            (java.util.concurrent.CancellationException)null);

        Collection<WatchKey> keys = this.llIIlIIIlIlIlIIIllIlIlllllllllIllIlIlIIIlIlIllIllIIIllIIlllllIIllIlIIlIllllIlIllIlllI.values();
        Intrinsics.checkNotNullExpressionValue(keys, "<get-values>(...)");
        boolean clear = true;
        for (WatchKey key : (Iterable<WatchKey>)keys) {
            try {
                key.cancel();
            } catch (Throwable ignored) {
                // Original inlined runCatching discards the per-key result but still attempts closure.
                if (gate != null) break;
                continue;
            }
            if (gate != null) {
                clear = false;
                break;
            }
        }
        if (clear) {
            this.llIIlIIIlIlIlIIIllIlIlllllllllIllIlIlIIIlIlIllIllIIIllIIlllllIIllIlIIlIllllIlIllIlllI.clear();
        }
        try {
            this.lIIlIlIlIllIlIIIlllIllllIllIIlllllIlIlIIlIIlIIlIIlllIlllIIllIIlllIIIIIlIIIIIlIlllllIl.close();
        } catch (Throwable failure) {
            String message = "[WatchDrivenDropdownSetting] Failed to close WatchService: " + failure.getMessage();
            System.out.println(message);
        }
    }

    @Nullable
    protected final String H() {
        String[] guard = IllIIlllIlIIllIIIlIIIIIIlIIIIIIlIlIlIIlIIlIllIllllIIlIllllllIIlIllIlIlIIIIIllIllIIlIl.ao();
        String current = this.N();
        boolean loading = Intrinsics.areEqual(current, this.IlIIlllIllIIlIlllIlIIlIIlIIIlllIIIllIlIllllllIlllIIIIIIlIlIIIIllIIlllIIlIlIIIIlllllII);
        if (guard == null) {
            if (loading || Intrinsics.areEqual(current, this.llIllIllIllllllIllIlIIIlIllIIlIlIllIllIllIIIllIIlIlIIIllllllllIllIlllllIlIIlIlIlllllI) || Intrinsics.areEqual(current, this.lIIIIIIlllIlllllIlllIllIIIlIlllIllIlIllIIIlllIlIllIlIllllllIIlIIlIlllIIIlIIIlIIlIlIIl)) return null;
            if (ArraysKt.contains(this.lIlIIllIIIIIIIIlIllIllIllIIIlIlllIlIlIllIlIIlllIllIIIllllllIlIlIIlIIIllIIIlIIlIIIIlll, current)) return current;
        } else if (loading) {
            return current;
        }
        return this.IllIlllIlIIlIlIllIlllIlIlIIIIIIIllllllIIIIIllIIIlIlIllllIlllIllIllllIllllIlllllIllIIl.get(current);
    }

    private final void I() {
        this.J();
        this.K();
        this.F();
    }

    private final void J() {
        if (IllIIlllIlIIllIIIlIIIIIIlIIIIIIlIlIlIIlIIlIllIllllIIlIllllllIIlIllIlIlIIIIIllIllIIlIl.ao() == null) {
            Job previous = this.lIlIIIlIlIllllIlIIllIIllIIIIllllIIlIIlllIlIIIlIIlIIIlllIlIllIIlIllllIIIlIlIllIIllIlll;
            if (previous != null) previous.cancel((java.util.concurrent.CancellationException) null);
        }
        this.lIlIIIlIlIllllIlIIllIIllIIIIllllIIlIIlllIlIIIlIIlIIIlllIlIllIIlIllllIIIlIlIllIIllIlll = BuildersKt.launch(this.lllIlIIIIIllIIIIlllIlllIIIlllIllllIIIlIIlIlIIlllIIIIIlIllIlIlIlllIlIIlllIIlIlIIlllIlI, kotlin.coroutines.EmptyCoroutineContext.INSTANCE,
                kotlinx.coroutines.CoroutineStart.DEFAULT, (Function2) new IllIIlIIIIlIIIlIlIlllllIIIIlllllIlIllIllIIllIIlllIllllIIIlIIIllIIlIIIIllIlIlIIIlllIll<>(this, null));
    }

    private final void K() {
        String[] guard = IllIIlllIlIIllIIIlIIIIIIlIIIIIIlIlIlIIlIIlIllIllllIIlIllllllIIlIllIlIlIIIIIllIllIIlIl.ao();
        Flow<Unit> scheduled = FlowKt.onStart(FlowKt.flow((Function2) new IlIllIIllIIIlllIlIIlIlIIIIIIlIIlIIlllIIIlIllIllllIlIIlIIlllIIIllIllIllIIlIIIlllllIllI(null)),
                (Function2) new llIIlllIIllIlllllllIllIlIIIIllllllIlIlIIllllllIllllIIIIlIIIlllllIlllIlIIlIlIllIIIlIIl(null));
        if (guard == null) {
            Job previous = this.IIllIlIIIIlIllllllllllIlIIllIIIIllIlIllIlllIIlIIlIIIIIlIlIIlIlIIlIllIllIIIIIllllIlIIl;
            if (previous != null) previous.cancel((java.util.concurrent.CancellationException) null);
        }
        this.IIllIlIIIIlIllllllllllIlIIllIIIIllIlIllIlllIIlIIlIIIIIlIlIIlIlIIlIllIllIIIIIllllIlIIl = BuildersKt.launch(this.lllIlIIIIIllIIIIlllIlllIIIlllIllllIIIlIIlIlIIlllIIIIIlIllIlIlIlllIlIIlllIIlIlIIlllIlI, kotlin.coroutines.EmptyCoroutineContext.INSTANCE,
                kotlinx.coroutines.CoroutineStart.DEFAULT, (Function2) new lIIIlllIlIIlIlIIlIIIllllllIllIllllIIIIIlIIIIllIlllIIIllIllIIIlllIIlIIlIllIIllIIlIllII$IIIIIIIIlIIIIIlIlllIllllIllllIlIlllIIllIIlllIIIlIIIlllIlIlIlIIlllIIlllIIIIIlIIIlIIllI<>(this, scheduled, null));
    }

    static final class IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll<T> extends kotlin.coroutines.jvm.internal.SuspendLambda
            implements Function2<Object, Object, Object> {
        int IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl;
        final lIIIlllIlIIlIlIIlIIIllllllIllIllllIIIIIlIIIIllIlllIIIllIllIIIlllIIlIIlIllIIllIIlIllII<T> this$0;
        private static String a;

        IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll(lIIIlllIlIIlIlIIlIIIllllllIllIllllIIIIIlIIIIllIlllIIIllIllIIIlllIIlIIlIllIIllIIlIllII<T> owner, Continuation<? super IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll> completion) {
            this.this$0 = owner;
            super(2, (Continuation) completion);
        }

        @Override
        public final Object invokeSuspend(Object result) {
            String[] guard = IllIIlllIlIIllIIIlIIIIIIlIIIIIIlIlIlIIlIIlIllIllllIIlIllllllIIlIllIlIlIIIIIllIllIIlIl.ao();
            Object suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (guard == null) {
                switch (this.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl) {
                    case 0 -> {
                        ResultKt.throwOnFailure(result);
                        this.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl = 1;
                        if (kotlinx.coroutines.YieldKt.yield(this) == suspended) return suspended;
                    }
                    case 1 -> ResultKt.throwOnFailure(result);
                    default -> throw new IllegalStateException(a);
                }
            }
            lIIIlllIlIIlIlIIlIIIllllllIllIllllIIIIIlIIIIllIlllIIIllIllIIIlllIIlIIlIllIIllIIlIllII.a(this.this$0, true);
            lIIIlllIlIIlIlIIlIIIllllllIllIllllIIIIIlIIIIllIlllIIIllIllIIIlllIIlIIlIllIIllIIlIllII.h(this.this$0);
            return Unit.INSTANCE;
        }

        @Override
        public final Continuation<Unit> create(Object context, Continuation<?> completion) {
            IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll<T> instance = new IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll<>(this.this$0, (Continuation) completion);
            return (Continuation) instance;
        }

        public final Object a(CoroutineScope context, Continuation<? super Unit> completion) {
            return ((IIIlIlllIlllIIIIlllIIIlIIlIlIIlIlIlIlIIIllIIIlllllllIlIlIlIIIIllllIllIllIIIlllIlIIlll) (Continuation) this.create(context, completion)).invokeSuspend(Unit.INSTANCE);
        }

        @Override
        public Object invoke(Object context, Object completion) {
            return this.a((CoroutineScope) context, (Continuation) completion);
        }

        private static IllegalStateException a(IllegalStateException failure) {
            return failure;
        }

        static {
            a = "call to 'resume' before 'invoke' with coroutine";
        }
    }

    static final class llllIllIIlllIllIIlllIllIIIIlIlIIIIIllIIIlIlllIIllIIllllllIlIlllIIIllIlIIlIlIIllIIIIll<T> extends kotlin.coroutines.jvm.internal.SuspendLambda
            implements Function2<Object, Object, Object> {
        int IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl;
        final lIIIlllIlIIlIlIIlIIIllllllIllIllllIIIIIlIIIIllIlllIIIllIllIIIlllIIlIIlIllIIllIIlIllII<T> this$0;
        private static String a;

        llllIllIIlllIllIIlllIllIIIIlIlIIIIIllIIIlIlllIIllIIllllllIlIlllIIIllIlIIlIlIIllIIIIll(lIIIlllIlIIlIlIIlIIIllllllIllIllllIIIIIlIIIIllIlllIIIllIllIIIlllIIlIIlIllIIllIIlIllII<T> owner, Continuation<? super llllIllIIlllIllIIlllIllIIIIlIlIIIIIllIIIlIlllIIllIIllllllIlIlllIIIllIlIIlIlIIllIIIIll> completion) {
            this.this$0 = owner;
            super(2, (Continuation) completion);
        }

        @Override
        public final Object invokeSuspend(Object result) {
            String[] guard = IllIIlllIlIIllIIIlIIIIIIlIIIIIIlIlIlIIlIIlIllIllllIIlIllllllIIlIllIlIlIIIIIllIllIIlIl.ao();
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (guard == null) {
                if (this.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl != 0) throw new IllegalStateException(a);
                ResultKt.throwOnFailure(result);
            }
            lIIIlllIlIIlIlIIlIIIllllllIllIllllIIIIIlIIIIllIlllIIIllIllIIIlllIIlIIlIllIIllIIlIllII.d(this.this$0);
            return Unit.INSTANCE;
        }

        @Override
        public final Continuation<Unit> create(Object context, Continuation<?> completion) {
            llllIllIIlllIllIIlllIllIIIIlIlIIIIIllIIIlIlllIIllIIllllllIlIlllIIIllIlIIlIlIIllIIIIll<T> instance = new llllIllIIlllIllIIlllIllIIIIlIlIIIIIllIIIlIlllIIllIIllllllIlIlllIIIllIlIIlIlIIllIIIIll<>(this.this$0, (Continuation) completion);
            return (Continuation) instance;
        }

        public final Object a(CoroutineScope context, Continuation<? super Unit> completion) {
            return ((llllIllIIlllIllIIlllIllIIIIlIlIIIIIllIIIlIlllIIllIIllllllIlIlllIIIllIlIIlIlIIllIIIIll) (Continuation) this.create(context, completion)).invokeSuspend(Unit.INSTANCE);
        }

        @Override
        public Object invoke(Object context, Object completion) {
            return this.a((CoroutineScope) context, (Continuation) completion);
        }

        private static IllegalStateException a(IllegalStateException failure) {
            return failure;
        }

        static {
            a = "call to 'resume' before 'invoke' with coroutine";
        }
    }

    static final class IllIIlIIIIlIIIlIlIlllllIIIIlllllIlIllIllIIllIIlllIllllIIIlIIIllIIlIIIIllIlIlIIIlllIll<T> extends kotlin.coroutines.jvm.internal.SuspendLambda
            implements Function2<Object, Object, Object> {
        Object IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl;
        int lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII;
        private Object IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl;
        final lIIIlllIlIIlIlIIlIIIllllllIllIllllIIIIIlIIIIllIlllIIIllIllIIIlllIIlIIlIllIIllIIlIllII<T> this$0;
        private static String a;

        IllIIlIIIIlIIIlIlIlllllIIIIlllllIlIllIllIIllIIlllIllllIIIlIIIllIIlIIIIllIlIlIIIlllIll(lIIIlllIlIIlIlIIlIIIllllllIllIllllIIIIIlIIIIllIlllIIIllIllIIIlllIIlIIlIllIIllIIlIllII<T> owner, Continuation<? super IllIIlIIIIlIIIlIlIlllllIIIIlllllIlIllIllIIllIIlllIllllIIIlIIIllIIlIIIIllIlIlIIIlllIll> completion) {
            this.this$0 = owner;
            super(2, (Continuation) completion);
        }

        @Override
        public final Object invokeSuspend(Object result) {
            String[] guard = IllIIlllIlIIllIIIlIIIIIIlIIIIIIlIlIlIIlIIlIllIllllIIlIllllllIIlIllIlIlIIIIIllIllIIlIl.ao();
            CoroutineScope scope = (CoroutineScope) this.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl;
            Object suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (guard != null) {
                ResultKt.throwOnFailure(this);
            } else {
                switch (this.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII) {
                    case 0 -> ResultKt.throwOnFailure(result);
                    case 1 -> {
                        WatchKey previous = (WatchKey) this.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl;
                        ResultKt.throwOnFailure(result);
                    }
                    default -> throw new IllegalStateException(a);
                }
            }
            while (CoroutineScopeKt.isActive(scope)) {
                WatchKey key;
                try {
                    key = lIIIlllIlIIlIlIIlIIIllllllIllIllllIIIIIlIIIIllIlllIIIllIllIIIlllIIlIIlIllIIllIIlIllII.e(this.this$0).take();
                } catch (Exception stopped) {
                    // Original offset 88 ends this loop when take() fails.
                    break;
                }
                key.pollEvents();
                key.reset();
                lIIIlllIlIIlIlIIlIIIllllllIllIllllIIIIIlIIIIllIlllIIIllIllIIIlllIIlIIlIllIIllIIlIllII.d(this.this$0);
                if (guard != null) break;
                this.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl = scope;
                this.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(key);
                this.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII = 1;
                if (kotlinx.coroutines.DelayKt.delay(50L, this) == suspended) return suspended;
            }
            return Unit.INSTANCE;
        }

        @Override
        public final Continuation<Unit> create(Object context, Continuation<?> completion) {
            IllIIlIIIIlIIIlIlIlllllIIIIlllllIlIllIllIIllIIlllIllllIIIlIIIllIIlIIIIllIlIlIIIlllIll<T> instance = new IllIIlIIIIlIIIlIlIlllllIIIIlllllIlIllIllIIllIIlllIllllIIIlIIIllIIlIIIIllIlIlIIIlllIll<>(this.this$0, (Continuation) completion);
            instance.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl = context;
            return (Continuation) instance;
        }

        public final Object a(CoroutineScope context, Continuation<? super Unit> completion) {
            return ((IllIIlIIIIlIIIlIlIlllllIIIIlllllIlIllIllIIllIIlllIllllIIIlIIIllIIlIIIIllIlIlIIIlllIll) (Continuation) this.create(context, completion)).invokeSuspend(Unit.INSTANCE);
        }

        @Override
        public Object invoke(Object context, Object completion) {
            return this.a((CoroutineScope) context, (Continuation) completion);
        }

        private static Exception a(Exception failure) {
            return failure;
        }

        static {
            a = "call to 'resume' before 'invoke' with coroutine";
        }
    }

    static final class IlIllIIllIIIlllIlIIlIlIIIIIIlIIlIIlllIIIlIllIllllIlIIlIIlllIIIllIllIllIIlIIIlllllIllI extends kotlin.coroutines.jvm.internal.SuspendLambda
            implements Function2<Object, Object, Object> {
        int IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl;
        private Object lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII;
        private static String a;

        IlIllIIllIIIlllIlIIlIlIIIIIIlIIlIIlllIIIlIllIllllIlIIlIIlllIIIllIllIllIIlIIIlllllIllI(Continuation<? super IlIllIIllIIIlllIlIIlIlIIIIIIlIIlIIlllIIIlIllIllllIlIIlIIlllIIIllIllIllIIlIIIlllllIllI> completion) {
            super(2, (Continuation) completion);
        }

        @Override
        public final Object invokeSuspend(Object result) {
            String[] guard = IllIIlllIlIIllIIIlIIIIIIlIIIIIIlIlIlIIlIIlIllIllllIIlIllllllIIlIllIlIlIIIIIllIllIIlIl.ao();
            FlowCollector<? super Unit> collector = (FlowCollector<? super Unit>) this.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII;
            Object suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int state = guard == null ? this.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl : 0;
            if (state < 0 || state > 2) throw new IllegalStateException(a);
            ResultKt.throwOnFailure(guard == null ? result : this);
            while (state == 1 || kotlinx.coroutines.JobKt.isActive(this.getContext())) {
                if (state != 1) {
                    this.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII = collector;
                    this.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl = 1;
                    if (collector.emit(Unit.INSTANCE, this) == suspended) return suspended;
                }
                if (guard == null) {
                    this.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII = collector;
                    this.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl = 2;
                    if (kotlinx.coroutines.DelayKt.delay(2000L, this) == suspended) return suspended;
                }
                state = 0;
            }
            return Unit.INSTANCE;
        }

        @Override
        public final Continuation<Unit> create(Object context, Continuation<?> completion) {
            IlIllIIllIIIlllIlIIlIlIIIIIIlIIlIIlllIIIlIllIllllIlIIlIIlllIIIllIllIllIIlIIIlllllIllI instance = new IlIllIIllIIIlllIlIIlIlIIIIIIlIIlIIlllIIIlIllIllllIlIIlIIlllIIIllIllIllIIlIIIlllllIllI((Continuation) completion);
            instance.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII = context;
            return (Continuation) instance;
        }

        public final Object a(FlowCollector<? super Unit> context, Continuation<? super Unit> completion) {
            return ((IlIllIIllIIIlllIlIIlIlIIIIIIlIIlIIlllIIIlIllIllllIlIIlIIlllIIIllIllIllIIlIIIlllllIllI) (Continuation) this.create(context, completion)).invokeSuspend(Unit.INSTANCE);
        }

        @Override
        public Object invoke(Object context, Object completion) {
            return this.a((FlowCollector) context, (Continuation) completion);
        }

        private static IllegalStateException a(IllegalStateException failure) {
            return failure;
        }

        static {
            a = "call to 'resume' before 'invoke' with coroutine";
        }
    }

    static final class llIIlllIIllIlllllllIllIlIIIIllllllIlIlIIllllllIllllIIIIlIIIlllllIlllIlIIlIlIllIIIlIIl extends kotlin.coroutines.jvm.internal.SuspendLambda
            implements Function2<Object, Object, Object> {
        int IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl;
        private Object lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII;
        private static String a;

        llIIlllIIllIlllllllIllIlIIIIllllllIlIlIIllllllIllllIIIIlIIIlllllIlllIlIIlIlIllIIIlIIl(Continuation<? super llIIlllIIllIlllllllIllIlIIIIllllllIlIlIIllllllIllllIIIIlIIIlllllIlllIlIIlIlIllIIIlIIl> completion) {
            super(2, (Continuation) completion);
        }

        @Override
        public final Object invokeSuspend(Object result) {
            String[] guard = IllIIlllIlIIllIIIlIIIIIIlIIIIIIlIlIlIIlIIlIllIllllIIlIllllllIIlIllIlIlIIIIIllIllIIlIl.ao();
            FlowCollector<? super Unit> collector = (FlowCollector<? super Unit>) this.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII;
            Object suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (guard == null) {
                switch (this.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl) {
                    case 0 -> {
                        ResultKt.throwOnFailure(result);
                        this.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(collector);
                        this.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl = 1;
                        if (collector.emit(Unit.INSTANCE, this) == suspended) return suspended;
                    }
                    case 1 -> ResultKt.throwOnFailure(result);
                    default -> throw new IllegalStateException(a);
                }
            }
            return Unit.INSTANCE;
        }

        @Override
        public final Continuation<Unit> create(Object context, Continuation<?> completion) {
            llIIlllIIllIlllllllIllIlIIIIllllllIlIlIIllllllIllllIIIIlIIIlllllIlllIlIIlIlIllIIIlIIl instance = new llIIlllIIllIlllllllIllIlIIIIllllllIlIlIIllllllIllllIIIIlIIIlllllIlllIlIIlIlIllIIIlIIl((Continuation) completion);
            instance.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII = context;
            return (Continuation) instance;
        }

        public final Object a(FlowCollector<? super Unit> context, Continuation<? super Unit> completion) {
            return ((llIIlllIIllIlllllllIllIlIIIIllllllIlIlIIllllllIllllIIIIlIIIlllllIlllIlIIlIlIllIIIlIIl) (Continuation) this.create(context, completion)).invokeSuspend(Unit.INSTANCE);
        }

        @Override
        public Object invoke(Object context, Object completion) {
            return this.a((FlowCollector) context, (Continuation) completion);
        }

        private static IllegalStateException a(IllegalStateException failure) {
            return failure;
        }

        static {
            a = "call to 'resume' before 'invoke' with coroutine";
        }
    }

    private final Object b(Continuation<? super Unit> continuation) {
        String[] guard = IllIIlllIlIIllIIIlIIIIIIlIIIIIIlIlIlIIlIIlIllIllllIIlIllllllIIlIllIlIlIIIIIllIllIIlIl.ao();
        IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI<T> frame;
        if (guard != null) {
            frame = (IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI<T>) (Continuation<?>) continuation;
        } else if (continuation instanceof IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI<?> resumed && (resumed.IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII & Integer.MIN_VALUE) != 0) {
            frame = (IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI<T>) resumed;
            frame.IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII -= Integer.MIN_VALUE;
        } else {
            frame = new IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI<>(this, (Continuation) continuation);
        }
        Object result = frame.lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI;
        Object suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int label = guard == null ? frame.IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII : 0;
        int attempt;
        Exception last;
        switch (label) {
            case 0 -> {
                ResultKt.throwOnFailure(guard == null ? result : frame);
                last = null;
                attempt = 1;
            }
            case 1 -> {
                attempt = frame.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl;
                last = (Exception) frame.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl;
            }
            case 2, 3 -> {
                attempt = frame.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl;
                Exception saved = label == 2 ? (TimeoutCancellationException) frame.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII : (Exception) frame.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII;
                last = (Exception) frame.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl;
                ResultKt.throwOnFailure(result);
                ++attempt;
            }
            default -> throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        while (label == 1 || attempt < 4) {
            try {
                if (label == 1) {
                    label = 0;
                    ResultKt.throwOnFailure(result);
                } else {
                    this.L();
                    IIlllIlIIIlllllllIIlllllIIIlIIllIIlllIlllllIIlIllllIIlllIIllllIIlIlIllllIllIlllllIlll<T> task = new IIlllIlIIIlllllllIIlllllIIIlIIllIIlllIlllllIIlIllllIIlllIIllllIIlIlIllllIllIlllllIlll<>(this, null);
                    frame.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(last);
                    frame.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII = null;
                    frame.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl = attempt;
                    frame.IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII = 1;
                    result = kotlinx.coroutines.TimeoutKt.withTimeout(5000L, (Function2) task, (Continuation) frame);
                    if (guard != null || result == suspended) return result;
                }
                Map<String, T> items = (Map<String, T>) result;
                this.IIllllIllllIIIIllIIlIllIIlIllIlIlllIlIlIlIIIllIllIllIllIlIIIlllIlllIlIllllIlIIlIIllll.clear();
                this.IIllllIllllIIIIllIIlIllIIlIllIlIlllIlIlIlIIIllIllIllIllIlIIIlllIlllIlIllllIlIIlIIllll.putAll(items);
                this.a(this.a(items));
                this.a((Function0<Unit>) () -> lIIIlllIlIIlIlIIlIIIllllllIllIllllIIIIIlIIIIllIlllIIIllIllIIIlllIIlIIlIllIIllIIlIllII.b(this));
                return Unit.INSTANCE;
            } catch (TimeoutCancellationException failure) {
                last = new Exception("Scan timeout after 5 seconds", failure);
                System.out.println((Object) ("[WatchDrivenDropdownSetting] Scan timed out (attempt " + attempt + "/3)"));
                if (guard != null) break;
                if (attempt < 3) {
                    frame.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl = last;
                    frame.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(failure);
                    frame.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl = attempt;
                    frame.IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII = 2;
                    if (kotlinx.coroutines.DelayKt.delay(200L * attempt, frame) == suspended) return suspended;
                }
            } catch (Exception failure) {
                last = failure;
                System.out.println((Object) ("[WatchDrivenDropdownSetting] Scan failed (attempt " + attempt + "/3): " + failure.getMessage()));
                failure.printStackTrace();
                if (guard != null) break;
                if (attempt < 3) {
                    frame.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl = last;
                    frame.lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(failure);
                    frame.IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl = attempt;
                    frame.IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII = 3;
                    if (kotlinx.coroutines.DelayKt.delay(100L * attempt, frame) == suspended) return suspended;
                }
            }
            ++attempt;
        }
        System.out.println((Object) ("[WatchDrivenDropdownSetting] All scan attempts failed: " + (last == null ? null : last.getMessage())));
        if (guard == null && last != null) last.printStackTrace();
        this.IIllllIllllIIIIllIIlIllIIlIllIlIlllIlIlIlIIIllIllIllIllIlIIIlllIlllIlIllllIlIIlIIllll.clear();
        this.a((Function0<Unit>) () -> lIIIlllIlIIlIlIIlIIIllllllIllIllllIIIIIlIIIIllIlllIIIllIllIIIlllIIlIIlIllIIllIIlIllII.c(this));
        return Unit.INSTANCE;
    }

    static final class IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI<T> extends kotlin.coroutines.jvm.internal.ContinuationImpl {
        Object IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl;
        Object lIIIIIllIIlIlllIllIIIllllIIIIIlIlllllllIIIlIIIIllIlIllIlIIlIIllllIIlIlIIlIIlIIlIlIIII;
        int IllllIlIIIlIlIIlIlIIIlIlIllllIIIlIllIIIIlllllIlIIIlIIlllIIIIlIIllIlIIlIlllIlIIIlIlIIl;
        Object lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI;
        final lIIIlllIlIIlIlIIlIIIllllllIllIllllIIIIIlIIIIllIlllIIIllIllIIIlllIIlIIlIllIIllIIlIllII<T> this$0;
        int IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII;

        IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI(lIIIlllIlIIlIlIIlIIIllllllIllIllllIIIIIlIIIIllIlllIIIllIllIIIlllIIlIIlIllIIllIIlIllII<T> owner, Continuation<? super IllllIIlllIIIllIlIllIIIIllllllIIIllllllIlIIlllIllIIllIIIIIIIIllIlIIlIlllIlIlIlIIIlIlI> completion) {
            this.this$0 = owner;
            super((Continuation) completion);
        }

        @Override
        public final Object invokeSuspend(Object result) {
            this.lIIIlIIlIIIllIIIlIlllIIlllIlIlIIlIIlIIIllIlIlIIlIllIIllIlIlIIIlllIlIIIIIlIlIlIIlIlIlI = result;
            this.IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII |= Integer.MIN_VALUE;
            return lIIIlllIlIIlIlIIlIIIllllllIllIllllIIIIIlIIIIllIlllIIIllIllIIIlllIIlIIlIllIIllIIlIllII.a(this.this$0, (Continuation) this);
        }
    }

    static final class IIlllIlIIIlllllllIIlllllIIIlIIllIIlllIlllllIIlIllllIIlllIIllllIIlIlIllllIllIlllllIlll<T> extends kotlin.coroutines.jvm.internal.SuspendLambda
            implements Function2<Object, Object, Object> {
        int IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl;
        final lIIIlllIlIIlIlIIlIIIllllllIllIllllIIIIIlIIIIllIlllIIIllIllIIIlllIIlIIlIllIIllIIlIllII<T> this$0;
        private static String a;

        IIlllIlIIIlllllllIIlllllIIIlIIllIIlllIlllllIIlIllllIIlllIIllllIIlIlIllllIllIlllllIlll(lIIIlllIlIIlIlIIlIIIllllllIllIllllIIIIIlIIIIllIlllIIIllIllIIIlllIIlIIlIllIIllIIlIllII<T> owner, Continuation<? super IIlllIlIIIlllllllIIlllllIIIlIIllIIlllIlllllIIlIllllIIlllIIllllIIlIlIllllIllIlllllIlll> completion) {
            this.this$0 = owner;
            super(2, (Continuation) completion);
        }

        @Override
        public final Object invokeSuspend(Object result) {
            String[] guard = IllIIlllIlIIllIIIlIIIIIIlIIIIIIlIlIlIIlIIlIllIllllIIlIllllllIIlIllIlIlIIIIIllIllIIlIl.ao();
            Object suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (guard != null) return this;
            switch (this.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl) {
                case 0 -> {
                    ResultKt.throwOnFailure(result);
                    this.IIIIIIIIIllIlIllIIllIlIIIllIllIlIlIIIllllIlllIIlIllIIlllIIIIIIllIIlllIIIIlIIllIIlllIl = 1;
                    Object loaded = this.this$0.a((Continuation) this);
                    return loaded == suspended ? suspended : loaded;
                }
                case 1 -> {
                    ResultKt.throwOnFailure(result);
                    return result;
                }
                default -> throw new IllegalStateException(a);
            }
        }

        @Override
        public final Continuation<Unit> create(Object scope, Continuation<?> completion) {
            return (Continuation) new IIlllIlIIIlllllllIIlllllIIIlIIllIIlllIlllllIIlIllllIIlllIIllllIIlIlIllllIllIlllllIlll<>(this.this$0, (Continuation) completion);
        }

        public final Object a(CoroutineScope scope, Continuation<? super Map<String, ? extends T>> completion) {
            return ((IIlllIlIIIlllllllIIlllllIIIlIIllIIlllIlllllIIlIllllIIlllIIllllIIlIlIllllIllIlllllIlll<?>) (Continuation) this.create(scope, completion)).invokeSuspend(Unit.INSTANCE);
        }

        @Override
        public Object invoke(Object scope, Object completion) {
            return this.a((CoroutineScope) scope, (Continuation) completion);
        }

        private static IllegalStateException a(IllegalStateException failure) {
            return failure;
        }

        static {
            a = "call to 'resume' before 'invoke' with coroutine";
        }
    }

    private final void L() {
        String[] guard = IllIIlllIlIIllIIIlIIIIIIlIIIIIIlIlIlIIlIIlIllIllllIIlIllllllIIlIllIlIlIIIIIllIllIIlIl.ao();
        File root = this.E().toFile();
        boolean exists = root.exists();
        if (guard == null && !exists) root.mkdirs();
    }

    public static final class llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll<T> implements Comparator<T> {
        final lIIIlllIlIIlIlIIlIIIllllllIllIllllIIIIIlIIIIllIlllIIIllIllIIIlllIIlIIlIllIIllIIlIllII<T> this$0;

        public llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll(lIIIlllIlIIlIlIIlIIIllllllIllIllllIIIIIlIIIIllIlllIIIllIllIIIlllIIlIIlIllIIllIIlIllII<T> owner) {
            this.this$0 = owner;
            super();
        }

        @Override
        public final int compare(T left, T right) {
            return ComparisonsKt.compareValues(this.this$0.a(left), this.this$0.a(right));
        }
    }

    private final void M() {
        String[] guard = IllIIlllIlIIllIIIlIIIIIIlIIIIIIlIlIlIIlIIlIllIllllIIlIllllllIIlIllIlIlIIIIIllIllIIlIl.ao();
        Collection<T> values = this.IIllllIllllIIIIllIIlIllIIlIllIlIlllIlIlIlIIIllIllIllIllIlIIIlllIlllIlIllllIlIIlIIllll.values();
        Intrinsics.checkNotNullExpressionValue(values, "<get-values>(...)");
        Collection<T> filtered = new ArrayList<>();
        for (T item : values) {
            boolean accepted = this.c(item);
            if (guard != null) {
                filtered = values;
                break;
            }
            if (accepted) filtered.add(item);
        }
        List<T> items = CollectionsKt.sortedWith(filtered, new llIIllllIllIIlIllIIIIIlllIIIIIIllIIlllIIlIllIIIlIlIIIlIlIIlIlIIIIlllIIlIIllIlIlIlIIll<>(this));
        LinkedHashSet<String> used = new LinkedHashSet<>();
        this.IllIlllIlIIlIlIllIlllIlIlIIIIIIIllllllIIIIIllIIIlIlIllllIlllIllIllllIllllIlllllIllIIl.clear();
        this.IlIlIlIIIIIlIllllllIllIIIIllIlIIlIIIlllllIllIIlIIlIIIllIlIlIIllIlIIllIIllllIlIIllIlIl.clear();
        ArrayList<Pair<T, String>> pairs = new ArrayList<>(items.size());
        for (T item : items) {
            String display = this.b(item);
            if (guard != null) {
                Pair<?, ?> ignored = (Pair<?, ?>) item;
                break;
            }
            pairs.add(TuplesKt.to(item, display.isEmpty() ? this.a(item) : display));
        }
        ArrayList<String> labels = new ArrayList<>(pairs.size());
        for (Pair<T, String> pair : pairs) {
            T item = pair.component1();
            String display = pair.component2();
            String unique = display;
            int suffix = 2;
            while (!used.add(unique)) {
                unique = display + "[" + suffix++ + "]";
            }
            String key = this.a(item);
            this.IllIlllIlIIlIlIllIlllIlIlIIIIIIIllllllIIIIIllIIIlIlIllllIlllIllIllllIllllIlllllIllIIl.put(unique, key);
            this.IlIlIlIIIIIlIllllllIllIIIIllIlIIlIIIlllllIllIIlIIlIIIllIlIlIIllIlIIllIIllllIlIIllIlIl.put(key, unique);
            labels.add(unique);
        }

        String[] dynamic = labels.toArray(new String[0]);
        boolean includeFixed = guard == null ? this.lIlIIllIIIIIIIIlIllIllIllIIIlIlllIlIlIllIlIIlllIllIIIllllllIlIlIIlIIIllIIIlIIlIIIIlll.length != 0 : this.lIlIIllIIIIIIIIlIllIllIllIIIlIlllIlIlIllIlIIlllIllIIIllllllIlIlIIlIIIllIIIlIIlIIIIlll.length == 0;
        boolean includeDynamic = guard == null ? dynamic.length != 0 : dynamic.length == 0;
        String[] options;
        if (includeFixed && includeDynamic) {
            options = ArraysKt.plus(this.lIlIIllIIIIIIIIlIllIllIllIIIlIlllIlIlIllIlIIlllIllIIIllllllIlIlIIlIIIllIIIlIIlIIIIlll, dynamic);
        } else if (includeFixed) {
            options = this.lIlIIllIIIIIIIIlIllIllIllIIIlIlllIlIlIllIlIIlllIllIIIllllllIlIlIIlIIIllIIIlIIlIIIIlll;
        } else if (includeDynamic) {
            options = dynamic;
        } else {
            options = new String[]{this.llIllIllIllllllIllIlIIIlIllIIlIlIllIllIllIIIllIIlIlIIIllllllllIllIlllllIlIIlIlIlllllI};
        }
        this.a(options);

        if (guard == null) {
            String pending = this.IIllIlIlIlIIlIIIlIIIIlIlIllllIlIlIIIIlIIlIIlIIlllIllllllIlIIIlIllIllIlllIlIllIllIllIl;
            if (pending != null) {
                String mapped = this.IlIlIlIIIIIlIllllllIllIIIIllIlIIlIIIlllllIllIIlIIlIIIllIlIlIIllIlIIllIIllllIlIIllIlIl.get(pending);
                int position = ArraysKt.indexOf(options, mapped == null ? pending : mapped);
                if (position != -1) {
                    this.d(position);
                    this.C();
                }
                this.IIllIlIlIlIIlIIIlIIIIlIlIllllIlIlIIIIlIIlIIlIIlllIllllllIlIIIlIllIllIlllIlIllIllIllIl = null;
            }
        }
    }

    private final void a(String[] options) {
        String[] guard = IllIIlllIlIIllIIIlIIIIIIlIIIIIIlIlIlIIlIIlIllIllllIIlIllllllIIlIllIlIlIIIIIllIllIIlIl.ao();
        try {
            String previous = this.N();
            java.lang.reflect.Field field = lIIlIlIIlIIIlIlIlIIlllIllIllllIlllIlIIIllIlIlIllIlIIIIlllIlIlIlIIlIlllIIIIIllIllllIII.class.getDeclaredField("IIIlIlIIlIIIIIIlIllIlllIIlIllllIllIIIIIIIIIlIllllllIIllIllIllIllIIlllIlllllIlIllIlIII");
            field.setAccessible(true);
            field.set(this, options);
            int position = ArraysKt.indexOf(options, previous);
            if (guard != null) {
                if (position >= -1) this.d(0);
            } else if (position != -1) {
                this.d(position);
            } else if (this.z() >= options.length) {
                this.d(0);
            }
            this.C();
        } catch (Exception ignored) {
            // The original handler at bytecode offset 127 returns with any earlier changes intact.
            return;
        }
    }

    @Override
    public void a(@NotNull llIlIIlllIllIllIlIIllllIIllIIlIIIlIlIIllIlIllIlIIllIlIlIlIIIlIIIllIlIIlIIlIllIlIIllll llIlIIlllIllIllIlIIllllIIllIIlIIIlIlIIllIlIllIlIIllIlIlIlIIIlIIIllIlIIlIIlIllIlIIllll2) {
        Intrinsics.checkNotNullParameter((Object)llIlIIlllIllIllIlIIllllIIllIIlIIIlIlIIllIlIllIlIIllIlIlIlIIIlIIIllIlIIlIIlIllIlIIllll2, (String)"data");
        String string = this.H();
        try {
            if (string != null) {
                llIlIIlllIllIllIlIIllllIIllIIlIIIlIlIIllIlIllIlIIllIlIlIlIIIlIIIllIlIIlIIlIllIlIIllll2.a("selectedKey", (Object)string);
            }
        }
        catch (TimeoutCancellationException timeoutCancellationException) {
            throw (RuntimeException)lIIIlllIlIIlIlIIlIIIllllllIllIllllIIIIIlIIIIllIlllIIIllIllIIIlllIIlIIlIllIIllIIlIllII.a(timeoutCancellationException);
        }
    }

    @Override
    public void b(@NotNull llIlIIlllIllIllIlIIllllIIllIIlIIIlIlIIllIlIllIlIIllIlIlIlIIIlIIIllIlIIlIIlIllIlIIllll llIlIIlllIllIllIlIIllllIIllIIlIIIlIlIIllIlIllIlIIllIlIlIlIIIlIIIllIlIIlIIlIllIlIIllll2) {
        block14: {
            block17: {
                String string;
                String[] stringArray;
                block16: {
                    String string2;
                    block15: {
                        int n;
                        block12: {
                            block13: {
                                String[] stringArray2 = IllIIlllIlIIllIIIlIIIIIIlIIIIIIlIlIlIIlIIlIllIllllIIlIllllllIIlIllIlIlIIIIIllIllIIlIl.ao();
                                Intrinsics.checkNotNullParameter((Object)llIlIIlllIllIllIlIIllllIIllIIlIIIlIlIIllIlIllIlIIllIlIlIlIIIlIIIllIlIIlIIlIllIlIIllll2, (String)"data");
                                stringArray = stringArray2;
                                string2 = llIlIIlllIllIllIlIIllllIIllIIlIIIlIlIIllIlIllIlIIllIlIlIlIIIlIIIllIlIIlIIlIllIlIIllll2.a("selectedKey", "");
                                try {
                                    n = ((CharSequence)string2).length();
                                    if (stringArray != null) break block12;
                                    if (n <= 0) break block13;
                                }
                                catch (TimeoutCancellationException timeoutCancellationException) {
                                    throw (RuntimeException)lIIIlllIlIIlIlIIlIIIllllllIllIllllIIIIIlIIIIllIlllIIIllIllIIIlllIIlIIlIllIIllIIlIllII.a(timeoutCancellationException);
                                }
                                n = 1;
                                break block12;
                            }
                            n = 0;
                        }
                        try {
                            try {
                                try {
                                    if (n == 0) break block14;
                                    this.IIllIlIlIlIIlIIIlIIIIlIlIllllIlIlIIIIlIIlIIlIIlllIllllllIlIIIlIllIllIlllIlIllIllIllIl = string2;
                                    if (stringArray != null) break block15;
                                }
                                catch (TimeoutCancellationException timeoutCancellationException) {
                                    throw (RuntimeException)lIIIlllIlIIlIlIIlIIIllllllIllIllllIIIIIlIIIIllIlllIIIllIllIIIlllIIlIIlIllIIllIIlIllII.a(timeoutCancellationException);
                                }
                                string = this.IlIlIlIIIIIlIllllllIllIIIIllIlIIlIIIlllllIllIIlIIlIIIllIlIlIIllIlIIllIIllllIlIIllIlIl.get(string2);
                                if (string != null) break block16;
                            }
                            catch (TimeoutCancellationException timeoutCancellationException) {
                                throw (RuntimeException)lIIIlllIlIIlIlIIlIIIllllllIllIllllIIIIIlIIIIllIlllIIIllIllIIIlllIIlIIlIllIIllIIlIllII.a(timeoutCancellationException);
                            }
                        }
                        catch (TimeoutCancellationException timeoutCancellationException) {
                            throw (RuntimeException)lIIIlllIlIIlIlIIlIIIllllllIllIllllIIIIIlIIIIllIlllIIIllIllIIIlllIIlIIlIllIIllIIlIllII.a(timeoutCancellationException);
                        }
                    }
                    string = string2;
                }
                String string3 = string;
                Object[] objectArray = super.w();
                int n = ArraysKt.indexOf((Object[])objectArray, (Object)string3);
                try {
                    try {
                        if (stringArray != null) break block17;
                        if (n == -1) break block14;
                    }
                    catch (TimeoutCancellationException timeoutCancellationException) {
                        throw (RuntimeException)lIIIlllIlIIlIlIIlIIIllllllIllIllllIIIIIlIIIIllIlllIIIllIllIIIlllIIlIIlIllIIllIIlIllII.a(timeoutCancellationException);
                    }
                    this.d(n);
                }
                catch (TimeoutCancellationException timeoutCancellationException) {
                    throw (RuntimeException)lIIIlllIlIIlIlIIlIIIllllllIllIllllIIIIIlIIIIllIlllIIIllIllIIIlllIIlIIlIllIIllIIlIllII.a(timeoutCancellationException);
                }
            }
            this.C();
        }
    }

    private final String N() {
        String[] guard = IllIIlllIlIIllIIIlIIIIIIlIIIIIIlIlIlIIlIIlIllIllllIIlIllllllIIlIllIlIlIIIIIllIllIIlIl.ao();
        try {
            String[] options = super.w();
            if (guard != null) return options.length == 0 ? super.y() : this.IlIIlllIllIIlIlllIlIIlIIlIIIlllIIIllIlIllllllIlllIIIIIIlIlIIIIllIIlllIIlIlIIIIlllllII;
            return options.length == 0 || this.z() >= options.length ? this.IlIIlllIllIIlIlllIlIIlIIlIIIlllIIIllIlIllllllIlllIIIIIIlIlIIIIllIIlllIIlIlIIIIlllllII : super.y();
        } catch (Exception ignored) {
            return this.IlIIlllIllIIlIlllIlIIlIIlIIIlllIIIllIlIllllllIlllIIIIIIlIlIIIIllIIlllIIlIlIIIIlllllII;
        }
    }

    private final void a(Set<? extends Path> paths) {
        String[] guard = IllIIlllIlIIllIIIlIIIIIIlIIIIIIlIlIlIIlIIlIllIllllIIlIllllllIIlIllIlIlIIIIIllIllIIlIl.ao();
        Collection<Path> mapped = new ArrayList<>(paths.size());
        Iterable<Path> normalized = mapped;
        for (Path path : paths) {
            Path absolute = path.toAbsolutePath().normalize();
            if (guard != null) {
                normalized = absolute;
                break;
            }
            mapped.add(absolute);
        }
        Set<Path> requested = CollectionsKt.toSet(normalized);
        Set<Path> keys = this.llIIlIIIlIlIlIIIllIlIlllllllllIllIlIlIIIlIlIllIllIIIllIIlllllIIllIlIIlIllllIlIllIlllI.keySet();
        Intrinsics.checkNotNullExpressionValue(keys, "<get-keys>(...)");
        Set<Path> current = CollectionsKt.toSet(keys);
        Set<Path> stale = SetsKt.minus(current, (Iterable<Path>) requested);
        Set<Path> added = SetsKt.minus(requested, (Iterable<Path>) current);
        for (Path path : stale) {
            if (guard != null) break;
            WatchKey key = this.llIIlIIIlIlIlIIIllIlIlllllllllIllIlIlIIIlIlIllIllIIIllIIlllllIIllIlIIlIllllIlIllIlllI.remove(path);
            if (key != null) key.cancel();
        }
        for (Path path : added) {
            try {
                Files.createDirectories(path);
                WatchKey key = path.register(this.lIIlIlIlIllIlIIIlllIllllIllIIlllllIlIlIIlIIlIIlIIlllIlllIIllIIlllIIIIIlIIIIIlIlllllIl, StandardWatchEventKinds.ENTRY_CREATE,
                        StandardWatchEventKinds.ENTRY_DELETE, StandardWatchEventKinds.ENTRY_MODIFY);
                this.llIIlIIIlIlIlIIIllIlIlllllllllIllIlIlIIIlIlIllIllIIIllIIlllllIIllIlIIlIllllIlIllIlllI.put(path, key);
            } catch (Throwable failure) {
                // Kotlin runCatching at offsets 340-462 records a per-path failure, then visits the next path.
                ResultKt.createFailure(failure);
            }
            if (guard != null) break;
        }
    }

    private final SharedFlow<Unit> O() {
        return (SharedFlow)this.llIIllIIllIlIIlIIllllIlIlIIllIlIIIlIIlIIIIlIIIIllIllllIIlIIlllIllIllIlIllIIlllIlIlIlI;
    }

    /*
     * Loose catch block
     */
    private final void P() {
        block6: {
            boolean bl;
            block7: {
                String[] stringArray = IllIIlllIlIIllIIIlIIIIIIlIIIIIIlIlIlIIlIIlIllIllllIIlIllllllIIlIllIlIlIIIIIllIllIIlIl.ao();
                bl = this.IllIIlllIIIlllllIlIIIllllIllIIlIIIIIlIIIIIIlIlllllllIIIlllIIllllIlIlIlIIlIlIIlllIllll;
                if (stringArray != null) break block6;
                try {
                    block8: {
                        if (bl) break block7;
                        break block8;
                        // PX-FIX removed bogus catch
                    }
                    System.out.println((Object)"[WatchDrivenDropdownSetting] Ignoring trigger - not yet initialized");
                    return;
                }
                catch (Exception exception) {
                    throw (RuntimeException)lIIIlllIlIIlIlIIlIIIllllllIllIllllIIIIIlIIIIllIlllIIIllIllIIIlllIIlIIlIllIIllIIlIllII.a(exception);
                }
            }
            try {
                bl = this.llIIllIIllIlIIlIIllllIlIlIIllIlIIIlIIlIIIIlIIIIllIllllIIlIIlllIllIllIlIllIIlllIlIlIlI.tryEmit((Unit)(Object)Unit.INSTANCE);
            }
            catch (Exception exception) {
                System.out.println((Object)("[WatchDrivenDropdownSetting] Failed to emit trigger: " + exception.getMessage()));
            }
        }
    }

    private final void a(Function0<Unit> function0) {
        try {
            Minecraft minecraft = Minecraft.getInstance();
            Intrinsics.checkNotNullExpressionValue((Object)minecraft, (String)"getInstance(...)");
            Minecraft minecraft2 = minecraft;
            minecraft2.execute(() -> lIIIlllIlIIlIlIIlIIIllllllIllIllllIIIIIlIIIIllIlllIIIllIllIIIlllIIlIIlIllIIllIIlIllII.b(function0));
        }
        catch (Throwable throwable) {
            function0.invoke();
        }
    }

    private static final void a(lIIIlllIlIIlIlIIlIIIllllllIllIllllIIIIIlIIIIllIlllIIIllIllIIIlllIIlIIlIllIIllIIlIllII lIIIlllIlIIlIlIIlIIIllllllIllIllllIIIIIlIIIIllIlllIIIllIllIIIlllIIlIIlIllIIllIIlIllII2) {
        lIIIlllIlIIlIlIIlIIIllllllIllIllllIIIIIlIIIIllIlllIIIllIllIIIlllIIlIIlIllIIllIIlIllII2.G();
    }

    private static final Unit b(lIIIlllIlIIlIlIIlIIIllllllIllIllllIIIIIlIIIIllIlllIIIllIllIIIlllIIlIIlIllIIllIIlIllII lIIIlllIlIIlIlIIlIIIllllllIllIllllIIIIIlIIIIllIlllIIIllIllIIIlllIIlIIlIllIIllIIlIllII2) {
        lIIIlllIlIIlIlIIlIIIllllllIllIllllIIIIIlIIIIllIlllIIIllIllIIIlllIIlIIlIllIIllIIlIllII2.M();
        return Unit.INSTANCE;
    }

    private static final Unit c(lIIIlllIlIIlIlIIlIIIllllllIllIllllIIIIIlIIIIllIlllIIIllIllIIIlllIIlIIlIllIIllIIlIllII lIIIlllIlIIlIlIIlIIIllllllIllIllllIIIIIlIIIIllIlllIIIllIllIIIlllIIlIIlIllIIllIIlIllII2) {
        String[] stringArray = new String[]{lIIIlllIlIIlIlIIlIIIllllllIllIllllIIIIIlIIIIllIlllIIIllIllIIIlllIIlIIlIllIIllIIlIllII2.lIIIIIIlllIlllllIlllIllIIIlIlllIllIlIllIIIlllIlIllIlIllllllIIlIIlIlllIIIlIIIlIIlIlIIl};
        lIIIlllIlIIlIlIIlIIIllllllIllIllllIIIIIlIIIIllIlllIIIllIllIIIlllIIlIIlIllIIllIIlIllII2.a(stringArray);
        return Unit.INSTANCE;
    }

    private static final void b(Function0 function0) {
        function0.invoke();
    }

    public static final /* synthetic */ void d(lIIIlllIlIIlIlIIlIIIllllllIllIllllIIIIIlIIIIllIlllIIIllIllIIIlllIIlIIlIllIIllIIlIllII lIIIlllIlIIlIlIIlIIIllllllIllIllllIIIIIlIIIIllIlllIIIllIllIIIlllIIlIIlIllIIllIIlIllII2) {
        lIIIlllIlIIlIlIIlIIIllllllIllIllllIIIIIlIIIIllIlllIIIllIllIIIlllIIlIIlIllIIllIIlIllII2.P();
    }

    public static final /* synthetic */ WatchService e(lIIIlllIlIIlIlIIlIIIllllllIllIllllIIIIIlIIIIllIlllIIIllIllIIIlllIIlIIlIllIIllIIlIllII lIIIlllIlIIlIlIIlIIIllllllIllIllllIIIIIlIIIIllIlllIIIllIllIIIlllIIlIIlIllIIllIIlIllII2) {
        return lIIIlllIlIIlIlIIlIIIllllllIllIllllIIIIIlIIIIllIlllIIIllIllIIIlllIIlIIlIllIIllIIlIllII2.lIIlIlIlIllIlIIIlllIllllIllIIlllllIlIlIIlIIlIIlIIlllIlllIIllIIlllIIIIIlIIIIIlIlllllIl;
    }

    public static final /* synthetic */ SharedFlow f(lIIIlllIlIIlIlIIlIIIllllllIllIllllIIIIIlIIIIllIlllIIIllIllIIIlllIIlIIlIllIIllIIlIllII lIIIlllIlIIlIlIIlIIIllllllIllIllllIIIIIlIIIIllIlllIIIllIllIIIlllIIlIIlIllIIllIIlIllII2) {
        return lIIIlllIlIIlIlIIlIIIllllllIllIllllIIIIIlIIIIllIlllIIIllIllIIIlllIIlIIlIllIIllIIlIllII2.O();
    }

    public static final /* synthetic */ void a(lIIIlllIlIIlIlIIlIIIllllllIllIllllIIIIIlIIIIllIlllIIIllIllIIIlllIIlIIlIllIIllIIlIllII lIIIlllIlIIlIlIIlIIIllllllIllIllllIIIIIlIIIIllIlllIIIllIllIIIlllIIlIIlIllIIllIIlIllII2, Function0 function0) {
        lIIIlllIlIIlIlIIlIIIllllllIllIllllIIIIIlIIIIllIlllIIIllIllIIIlllIIlIIlIllIIllIIlIllII2.a((Function0<Unit>)function0);
    }

    public static final /* synthetic */ void a(lIIIlllIlIIlIlIIlIIIllllllIllIllllIIIIIlIIIIllIlllIIIllIllIIIlllIIlIIlIllIIllIIlIllII lIIIlllIlIIlIlIIlIIIllllllIllIllllIIIIIlIIIIllIlllIIIllIllIIIlllIIlIIlIllIIllIIlIllII2, boolean bl) {
        lIIIlllIlIIlIlIIlIIIllllllIllIllllIIIIIlIIIIllIlllIIIllIllIIIlllIIlIIlIllIIllIIlIllII2.IllIIlllIIIlllllIlIIIllllIllIIlIIIIIlIIIIIIlIlllllllIIIlllIIllllIlIlIlIIlIlIIlllIllll = bl;
    }

    public static final /* synthetic */ void h(lIIIlllIlIIlIlIIlIIIllllllIllIllllIIIIIlIIIIllIlllIIIllIllIIIlllIIlIIlIllIIllIIlIllII lIIIlllIlIIlIlIIlIIIllllllIllIllllIIIIIlIIIIllIlllIIIllIllIIIlllIIlIIlIllIIllIIlIllII2) {
        lIIIlllIlIIlIlIIlIIIllllllIllIllllIIIIIlIIIIllIlllIIIllIllIIIlllIIlIIlIllIIllIIlIllII2.I();
    }


    public static final /* synthetic */ Object a(lIIIlllIlIIlIlIIlIIIllllllIllIllllIIIIIlIIIIllIlllIIIllIllIIIlllIIlIIlIllIIllIIlIllII var0, Continuation var1) {
        return var0.b(var1);
    }

    public static final /* synthetic */ void a(lIIIlllIlIIlIlIIlIIIllllllIllIllllIIIIIlIIIIllIlllIIIllIllIIIlllIIlIIlIllIIllIIlIllII var0, String[] var1) {
        var0.a(var1);
    }

    public static final /* synthetic */ String g(lIIIlllIlIIlIlIIlIIIllllllIllIllllIIIIIlIIIIllIlllIIIllIllIIIlllIIlIIlIllIIllIIlIllII var0) {
        return var0.lIIIIIIlllIlllllIlllIllIIIlIlllIllIlIllIIIlllIlIllIlIllllllIIlIIlIlllIIIlIIIlIIlIlIIl;
    }

    public static void f(String string) {
        lllllIllllIlIIIIIIlllIIllllllIlIlIIlIIllIIlllllIIlIIIIIIlllllIIllllllllIIIlllIlllllll = string;
    }

    public static String Q() {
        return lllllIllllIlIIIIIIlllIIllllllIlIlIIlIIllIIlllllIIlIIIIIIlllllIIllllllllIIIlllIlllllll;
    }

    private static Throwable a(Throwable throwable) {
        return throwable;
    }

    private static <T extends Throwable> RuntimeException sneakyThrow(Throwable throwable) throws T {
        throw (T) throwable;
    }

    static {
        f("XTpnB");
    }

    private static String c(int n, int n2) {
        int n3 = (n ^ 0x739E) & 0xFFFF;
        if (g[n3] == null) {
            int n4;
            char[] cArray = f[n3].toCharArray();
            int n5 = switch (cArray[0] & 0xFF) {
                case 0 -> 192;
                case 1 -> 39;
                case 2 -> 113;
                case 3 -> 234;
                case 4 -> 20;
                case 5 -> 208;
                case 6 -> 107;
                case 7 -> 172;
                case 8 -> 152;
                case 9 -> 196;
                case 10 -> 16;
                case 11 -> 42;
                case 12 -> 45;
                case 13 -> 82;
                case 14 -> 209;
                case 15 -> 65;
                case 16 -> 231;
                case 17 -> 55;
                case 18 -> 48;
                case 19 -> 108;
                case 20 -> 121;
                case 21 -> 214;
                case 22 -> 92;
                case 23 -> 14;
                case 24 -> 211;
                case 25 -> 185;
                case 26 -> 249;
                case 27 -> 227;
                case 28 -> 219;
                case 29 -> 11;
                case 30 -> 218;
                case 31 -> 74;
                case 32 -> 115;
                case 33 -> 193;
                case 34 -> 130;
                case 35 -> 205;
                case 36 -> 212;
                case 37 -> 51;
                case 38 -> 200;
                case 39 -> 97;
                case 40 -> 32;
                case 41 -> 38;
                case 42 -> 116;
                case 43 -> 21;
                case 44 -> 58;
                case 45 -> 171;
                case 46 -> 188;
                case 47 -> 174;
                case 48 -> 103;
                case 49 -> 215;
                case 50 -> 3;
                case 51 -> 248;
                case 52 -> 28;
                case 53 -> 197;
                case 54 -> 22;
                case 55 -> 132;
                case 56 -> 220;
                case 57 -> 81;
                case 58 -> 119;
                case 59 -> 19;
                case 60 -> 99;
                case 61 -> 254;
                case 62 -> 106;
                case 63 -> 243;
                case 64 -> 210;
                case 65 -> 140;
                case 66 -> 123;
                case 67 -> 9;
                case 68 -> 54;
                case 69 -> 244;
                case 70 -> 198;
                case 71 -> 147;
                case 72 -> 49;
                case 73 -> 242;
                case 74 -> 159;
                case 75 -> 79;
                case 76 -> 191;
                case 77 -> 8;
                case 78 -> 127;
                case 79 -> 118;
                case 80 -> 53;
                case 81 -> 131;
                case 82 -> 186;
                case 83 -> 225;
                case 84 -> 235;
                case 85 -> 83;
                case 86 -> 170;
                case 87 -> 110;
                case 88 -> 6;
                case 89 -> 85;
                case 90 -> 93;
                case 91 -> 150;
                case 92 -> 29;
                case 93 -> 91;
                case 94 -> 96;
                case 95 -> 70;
                case 96 -> 69;
                case 97 -> 24;
                case 98 -> 155;
                case 99 -> 230;
                case 100 -> 126;
                case 101 -> 141;
                case 102 -> 52;
                case 103 -> 122;
                case 104 -> 101;
                case 105 -> 7;
                case 106 -> 36;
                case 107 -> 148;
                case 108 -> 30;
                case 109 -> 138;
                case 110 -> 105;
                case 111 -> 176;
                case 112 -> 129;
                case 113 -> 187;
                case 114 -> 252;
                case 115 -> 26;
                case 116 -> 109;
                case 117 -> 180;
                case 118 -> 162;
                case 119 -> 239;
                case 120 -> 221;
                case 121 -> 47;
                case 122 -> 124;
                case 123 -> 134;
                case 124 -> 169;
                case 125 -> 62;
                case 126 -> 139;
                case 127 -> 33;
                case 128 -> 87;
                case 129 -> 37;
                case 130 -> 64;
                case 131 -> 125;
                case 132 -> 216;
                case 133 -> 246;
                case 134 -> 67;
                case 135 -> 143;
                case 136 -> 18;
                case 137 -> 154;
                case 138 -> 10;
                case 139 -> 163;
                case 140 -> 4;
                case 141 -> 63;
                case 142 -> 156;
                case 143 -> 17;
                case 144 -> 167;
                case 145 -> 77;
                case 146 -> 59;
                case 147 -> 202;
                case 148 -> 190;
                case 149 -> 13;
                case 150 -> 88;
                case 151 -> 0;
                case 152 -> 178;
                case 153 -> 213;
                case 154 -> 177;
                case 155 -> 166;
                case 156 -> 15;
                case 157 -> 34;
                case 158 -> 165;
                case 159 -> 164;
                case 160 -> 75;
                case 161 -> 228;
                case 162 -> 194;
                case 163 -> 46;
                case 164 -> 181;
                case 165 -> 179;
                case 166 -> 35;
                case 167 -> 255;
                case 168 -> 90;
                case 169 -> 98;
                case 170 -> 50;
                case 171 -> 40;
                case 172 -> 117;
                case 173 -> 226;
                case 174 -> 100;
                case 175 -> 43;
                case 176 -> 146;
                case 177 -> 76;
                case 178 -> 44;
                case 179 -> 111;
                case 180 -> 135;
                case 181 -> 112;
                case 182 -> 66;
                case 183 -> 137;
                case 184 -> 133;
                case 185 -> 223;
                case 186 -> 250;
                case 187 -> 217;
                case 188 -> 201;
                case 189 -> 189;
                case 190 -> 73;
                case 191 -> 207;
                case 192 -> 195;
                case 193 -> 151;
                case 194 -> 168;
                case 195 -> 241;
                case 196 -> 2;
                case 197 -> 161;
                case 198 -> 236;
                case 199 -> 61;
                case 200 -> 153;
                case 201 -> 5;
                case 202 -> 60;
                case 203 -> 237;
                case 204 -> 95;
                case 205 -> 102;
                case 206 -> 183;
                case 207 -> 222;
                case 208 -> 251;
                case 209 -> 182;
                case 210 -> 27;
                case 211 -> 78;
                case 212 -> 157;
                case 213 -> 1;
                case 214 -> 206;
                case 215 -> 247;
                case 216 -> 203;
                case 217 -> 104;
                case 218 -> 120;
                case 219 -> 23;
                case 220 -> 114;
                case 221 -> 173;
                case 222 -> 145;
                case 223 -> 142;
                case 224 -> 31;
                case 225 -> 199;
                case 226 -> 128;
                case 227 -> 25;
                case 228 -> 240;
                case 229 -> 204;
                case 230 -> 80;
                case 231 -> 84;
                case 232 -> 232;
                case 233 -> 229;
                case 234 -> 253;
                case 235 -> 184;
                case 236 -> 68;
                case 237 -> 57;
                case 238 -> 149;
                case 239 -> 89;
                case 240 -> 12;
                case 241 -> 136;
                case 242 -> 144;
                case 243 -> 245;
                case 244 -> 175;
                case 245 -> 41;
                case 246 -> 56;
                case 247 -> 158;
                case 248 -> 224;
                case 249 -> 238;
                case 250 -> 86;
                case 251 -> 71;
                case 252 -> 160;
                case 253 -> 72;
                case 254 -> 94;
                default -> 233;
            };
            int n6 = (n2 & 0xFF) - n5;
            if (n6 < 0) {
                n6 += 256;
            }
            if ((n4 = ((n2 & 0xFFFF) >>> 8) - n5) < 0) {
                n4 += 256;
            }
            int n7 = 0;
            while (n7 < cArray.length) {
                int n8 = n7 % 2;
                int n9 = n7;
                char[] cArray2 = cArray;
                char c = cArray[n9];
                if (n8 == 0) {
                    cArray2[n9] = (char)(c ^ n6);
                    n6 = ((n6 >>> 3 | n6 << 5) ^ cArray[n7]) & 0xFF;
                } else {
                    cArray2[n9] = (char)(c ^ n4);
                    n4 = ((n4 >>> 3 | n4 << 5) ^ cArray[n7]) & 0xFF;
                }
                ++n7;
            }
            lIIIlllIlIIlIlIIlIIIllllllIllIllllIIIIIlIIIIllIlllIIIllIllIIIlllIIlIIlIllIIllIIlIllII.g[n3] = new String(cArray).intern();
        }
        return g[n3];
    }
}
