/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  co.touchlab.kermit.BaseLogger
 *  co.touchlab.kermit.Logger
 *  co.touchlab.kermit.Severity
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.Boxing
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.text.StringsKt
 *  kotlinx.coroutines.sync.Mutex
 *  kotlinx.coroutines.sync.MutexKt
 */
package com.darkdeveloper.kawaiianimes.ui.player.viewmodel;

import androidx.compose.runtime.internal.StabilityInferred;
import co.touchlab.kermit.BaseLogger;
import co.touchlab.kermit.Logger;
import co.touchlab.kermit.Severity;
import com.darkdeveloper.kawaiianimes.ui.player.viewmodel.ResolvedServer;
import com.darkdeveloper.kawaiianimes.ui.player.viewmodel.StreamCache;
import java.lang.invoke.LambdaMetafactory;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\"\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\fH\u0086@\u00a2\u0006\u0002\u0010\u0011J\u001c\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\f0\u00132\u0006\u0010\u000f\u001a\u00020\nH\u0086@\u00a2\u0006\u0002\u0010\u0014J\u0018\u0010\u0015\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000f\u001a\u00020\nH\u0086@\u00a2\u0006\u0002\u0010\u0014J\u0016\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u000f\u001a\u00020\nH\u0086@\u00a2\u0006\u0002\u0010\u0014J\u0014\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\n0\u0019H\u0086@\u00a2\u0006\u0002\u0010\u001aJ\u0016\u0010\u001b\u001a\u00020\u000e2\u0006\u0010\u001c\u001a\u00020\nH\u0086@\u00a2\u0006\u0002\u0010\u0014J\u000e\u0010\u001d\u001a\u00020\u000eH\u0086@\u00a2\u0006\u0002\u0010\u001aJ\b\u0010\u001e\u001a\u00020\u001fH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R \u0010\b\u001a\u0014\u0012\u0004\u0012\u00020\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00ca\u0001\f\b!\u0012\b\b\"\u0012\u0004\b\u0003\u0010\u0000\u00a8\u0006 "}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/player/viewmodel/StreamCache;", "", "<init>", "()V", "log", "Lco/touchlab/kermit/Logger;", "mutex", "Lkotlinx/coroutines/sync/Mutex;", "cache", "", "", "", "Lcom/darkdeveloper/kawaiianimes/ui/player/viewmodel/ResolvedServer;", "put", "", "language", "server", "(Ljava/lang/String;Lcom/darkdeveloper/kawaiianimes/ui/player/viewmodel/ResolvedServer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getServers", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getBestServer", "hasLanguage", "", "cachedLanguages", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "removeServer", "serverName", "clear", "totalSize", "", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=0)
@SourceDebugExtension(value={"SMAP\nStreamCache.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StreamCache.kt\ncom/darkdeveloper/kawaiianimes/ui/player/viewmodel/StreamCache\n+ 2 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n+ 3 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 5 Logger.kt\nco/touchlab/kermit/Logger\n+ 6 BaseLogger.kt\nco/touchlab/kermit/BaseLogger\n+ 7 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,121:1\n117#2,7:122\n125#2,2:167\n117#2,10:169\n117#2,10:179\n117#2,10:189\n117#2,7:199\n125#2,2:213\n117#2,7:215\n125#2,2:236\n117#2,7:238\n125#2,2:257\n460#3,7:129\n651#3,7:206\n363#4,7:136\n2199#4,2:222\n71#5,2:143\n73#5:154\n71#5,2:155\n73#5:166\n71#5,2:224\n73#5:235\n71#5,2:245\n73#5:256\n31#6,9:145\n31#6,9:157\n31#6,9:226\n31#6,9:247\n1#7:259\n*S KotlinDebug\n*F\n+ 1 StreamCache.kt\ncom/darkdeveloper/kawaiianimes/ui/player/viewmodel/StreamCache\n*L\n38#1:122,7\n38#1:167,2\n56#1:169,10\n66#1:179,10\n75#1:189,10\n84#1:199,7\n84#1:213,2\n91#1:215,7\n91#1:236,2\n108#1:238,7\n108#1:257,2\n39#1:129,7\n85#1:206,7\n40#1:136,7\n92#1:222,2\n43#1:143,2\n43#1:154\n46#1:155,2\n46#1:166\n98#1:224,2\n98#1:235\n111#1:245,2\n111#1:256\n43#1:145,9\n46#1:157,9\n98#1:226,9\n111#1:247,9\n*E\n"})
public final class StreamCache {
    private final Logger log = Logger.Companion.withTag("StreamCache");
    private final Mutex mutex = MutexKt.Mutex$default((boolean)false, (int)1, null);
    private final Map<String, List<ResolvedServer>> cache = new LinkedHashMap();
    @JvmField
    private static int $stable;

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    public final Object put(String language, ResolvedServer server, Continuation<? super Unit> $completion) {
        if (!($completion instanceof put.1)) ** GOTO lbl-1000
        var5_5 = $completion;
        if ((var5_5.label & -2147483648) != 0) {
            var5_5.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                ResolvedServer L$1$5f790d9c;
                Mutex L$2$5f790d9c;
                /* synthetic */ Object result;
                private /* synthetic */ StreamCache this$0;
                int label;
                {
                    void var2_2;
                    void var1_1;
                    this.this$0 = var1_1;
                    super((Continuation)var2_2);
                }

                /*
                 * WARNING - void declaration
                 */
                public final Object invokeSuspend(Object $result) {
                    void var1_1;
                    this.result = var1_1;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.put(null, null, (Continuation<? super Unit>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var6_10 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $this$withLock_u24default$iv = this.mutex;
                $continuation.L$0 = language;
                $continuation.L$1$5f790d9c = server;
                $continuation.L$2$5f790d9c = $this$withLock_u24default$iv;
                $continuation.label = 1;
                if ($this$withLock_u24default$iv.lock(null, (Continuation)$continuation) == var6_10) {
                    return var6_10;
                }
                ** GOTO lbl25
            }
            case 1: {
                $this$withLock_u24default$iv = $continuation.L$2$5f790d9c;
                server = $continuation.L$1$5f790d9c;
                language = (String)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
lbl25:
                // 2 sources

                try {
                    $result = this.cache;
                    key$iv = language;
                    value$iv = $this$getOrPut$iv.get(key$iv);
                    if (value$iv == null) {
                        answer$iv = new ArrayList<E>();
                        $this$getOrPut$iv.put(key$iv, answer$iv);
                        v0 /* !! */  = answer$iv;
                    } else {
                        v0 /* !! */  = value$iv;
                    }
                    servers = (List)v0 /* !! */ ;
                    $this$indexOfFirst$iv = servers;
                    index$iv = 0;
                    var7_12 = $this$indexOfFirst$iv.iterator();
                    while (var7_12.hasNext()) {
                        $this$getOrPut$iv = var7_12.next();
                        $this$indexOfFirst$iv = (ResolvedServer)$this$getOrPut$iv;
                        if (!Intrinsics.areEqual((Object)$this$indexOfFirst$iv.getServerName(), (Object)server.getServerName())) ** GOTO lbl46
                        v1 = index$iv;
                        ** GOTO lbl49
lbl46:
                        // 1 sources

                        ++index$iv;
                    }
                    v1 = existingIndex = -1;
lbl49:
                    // 2 sources

                    if (v1 >= 0) {
                        servers.set(existingIndex, server);
                        $this$iv = this.log;
                        $this$iv.getTag();
                        existingIndex = (BaseLogger)$this$iv;
                        severity$iv$iv = Severity.Debug;
                        if (this_$iv$iv.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv) <= 0) {
                            "Cache updated: " + language + "/" + server.getServerName();
                        }
                    } else {
                        servers.add(server);
                        $this$iv = this.log;
                        $this$iv.getTag();
                        this_$iv$iv = (BaseLogger)$this$iv;
                        severity$iv$iv = Severity.Debug;
                        if (this_$iv$iv.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv) <= 0) {
                            "Cache added: " + (String)var1_1 + "/" + var2_3.getServerName() + " (total: " + this.totalSize() + ")";
                        }
                    }
                }
                catch (Throwable var1_2) {
                    var3_4.unlock(null);
                    throw var1_2;
                }
                $this$withLock_u24default$iv.unlock(null);
                return Unit.INSTANCE;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    public final Object getServers(String language, Continuation<? super List<ResolvedServer>> $completion) {
        if (!($completion instanceof getServers.1)) ** GOTO lbl-1000
        var4_4 = $completion;
        if ((var4_4.label & -2147483648) != 0) {
            var4_4.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Mutex L$1$5f790d9c;
                /* synthetic */ Object result;
                private /* synthetic */ StreamCache this$0;
                int label;
                {
                    void var2_2;
                    void var1_1;
                    this.this$0 = var1_1;
                    super((Continuation)var2_2);
                }

                /*
                 * WARNING - void declaration
                 */
                public final Object invokeSuspend(Object $result) {
                    void var1_1;
                    this.result = var1_1;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.getServers(null, (Continuation<? super List<ResolvedServer>>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var5_6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $this$withLock_u24default$iv = this.mutex;
                $continuation.L$0 = language;
                $continuation.L$1$5f790d9c = $this$withLock_u24default$iv;
                $continuation.label = 1;
                if ($this$withLock_u24default$iv.lock(null, (Continuation)$continuation) == var5_6) {
                    return var5_6;
                }
                ** GOTO lbl23
            }
            case 1: {
                $this$withLock_u24default$iv = $continuation.L$1$5f790d9c;
                language = (String)$continuation.L$0;
                ResultKt.throwOnFailure((Object)var3_5);
lbl23:
                // 2 sources

                try {
                    v0 = this.cache.get(var1_1);
                    if (v0 == null || (v0 = CollectionsKt.toList((Iterable)v0)) == null) {
                        v0 = CollectionsKt.emptyList();
                    }
                    var1_1 = v0;
                }
                catch (Throwable var1_2) {
                    var2_3.unlock(null);
                    throw var1_2;
                }
                $this$withLock_u24default$iv.unlock(null);
                return var1_1;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    public final Object getBestServer(String language, Continuation<? super ResolvedServer> $completion) {
        if (!($completion instanceof getBestServer.1)) ** GOTO lbl-1000
        var4_4 = $completion;
        if ((var4_4.label & -2147483648) != 0) {
            var4_4.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Mutex L$1$5f790d9c;
                /* synthetic */ Object result;
                private /* synthetic */ StreamCache this$0;
                int label;
                {
                    void var2_2;
                    void var1_1;
                    this.this$0 = var1_1;
                    super((Continuation)var2_2);
                }

                /*
                 * WARNING - void declaration
                 */
                public final Object invokeSuspend(Object $result) {
                    void var1_1;
                    this.result = var1_1;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.getBestServer(null, (Continuation<? super ResolvedServer>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var5_6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $this$withLock_u24default$iv = this.mutex;
                $continuation.L$0 = null;
                $continuation.L$1$5f790d9c = $this$withLock_u24default$iv;
                $continuation.label = 1;
                if ($this$withLock_u24default$iv.lock(null, (Continuation)$continuation) == var5_6) {
                    return var5_6;
                }
                ** GOTO lbl23
            }
            case 1: {
                $this$withLock_u24default$iv = $continuation.L$1$5f790d9c;
                language = (String)$continuation.L$0;
                ResultKt.throwOnFailure((Object)var3_5);
lbl23:
                // 2 sources

                try {
                    v0 = this.cache.get(var1_1);
                    var1_1 = v0 != null ? (ResolvedServer)CollectionsKt.firstOrNull(v0) : null;
                }
                catch (Throwable var1_2) {
                    var2_3.unlock(null);
                    throw var1_2;
                }
                $this$withLock_u24default$iv.unlock(null);
                return var1_1;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    public final Object hasLanguage(String language, Continuation<? super Boolean> $completion) {
        if (!($completion instanceof hasLanguage.1)) ** GOTO lbl-1000
        var4_4 = $completion;
        if ((var4_4.label & -2147483648) != 0) {
            var4_4.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Mutex L$1$5f790d9c;
                /* synthetic */ Object result;
                private /* synthetic */ StreamCache this$0;
                int label;
                {
                    void var2_2;
                    void var1_1;
                    this.this$0 = var1_1;
                    super((Continuation)var2_2);
                }

                /*
                 * WARNING - void declaration
                 */
                public final Object invokeSuspend(Object $result) {
                    void var1_1;
                    this.result = var1_1;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.hasLanguage(null, (Continuation<? super Boolean>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var5_6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $this$withLock_u24default$iv = this.mutex;
                $continuation.L$0 = null;
                $continuation.L$1$5f790d9c = $this$withLock_u24default$iv;
                $continuation.label = 1;
                if ($this$withLock_u24default$iv.lock(null, (Continuation)$continuation) == var5_6) {
                    return var5_6;
                }
                ** GOTO lbl23
            }
            case 1: {
                $this$withLock_u24default$iv = $continuation.L$1$5f790d9c;
                language = (String)$continuation.L$0;
                ResultKt.throwOnFailure((Object)var3_5);
lbl23:
                // 2 sources

                try {
                    v0 = this.cache.get(var1_1);
                    var1_1 = Boxing.boxBoolean((boolean)(v0 != null ? ((Collection)v0).isEmpty() == false : false));
                }
                catch (Throwable var1_2) {
                    var2_3.unlock(null);
                    throw var1_2;
                }
                $this$withLock_u24default$iv.unlock(null);
                return var1_1;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    public final Object cachedLanguages(Continuation<? super Set<String>> $completion) {
        if (!($completion instanceof cachedLanguages.1)) ** GOTO lbl-1000
        var3_2 = $completion;
        if ((var3_2.label & -2147483648) != 0) {
            var3_2.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Mutex L$0$5f790d9c;
                /* synthetic */ Object result;
                private /* synthetic */ StreamCache this$0;
                int label;
                {
                    void var2_2;
                    void var1_1;
                    this.this$0 = var1_1;
                    super((Continuation)var2_2);
                }

                /*
                 * WARNING - void declaration
                 */
                public final Object invokeSuspend(Object $result) {
                    void var1_1;
                    this.result = var1_1;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.cachedLanguages((Continuation<? super Set<String>>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var4_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0$5f790d9c = $this$withLock_u24default$iv = this.mutex;
                $continuation.label = 1;
                if ($this$withLock_u24default$iv.lock(null, (Continuation)$continuation) == var4_5) {
                    return var4_5;
                }
                ** GOTO lbl20
            }
            case 1: {
                $this$withLock_u24default$iv = $continuation.L$0$5f790d9c;
                ResultKt.throwOnFailure((Object)$result);
lbl20:
                // 2 sources

                try {
                    $this$filterValues$iv = this.cache;
                    result$iv = new LinkedHashMap<K, V>();
                    for (Map.Entry<K, V> entry$iv : var2_3.entrySet()) {
                        var5_6 = (List)entry$iv.getValue();
                        if (!(((Collection)var5_6).isEmpty() == false)) continue;
                        result$iv.put(entry$iv.getKey(), entry$iv.getValue());
                    }
                    var2_3 = CollectionsKt.toSet((Iterable)((Map)var3_2).keySet());
                }
                catch (Throwable var2_4) {
                    var1_1.unlock(null);
                    throw var2_4;
                }
                $this$withLock_u24default$iv.unlock(null);
                return var2_3;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    public final Object removeServer(String serverName, Continuation<? super Unit> $completion) {
        if (!($completion instanceof removeServer.1)) ** GOTO lbl-1000
        var4_4 = $completion;
        if ((var4_4.label & -2147483648) != 0) {
            var4_4.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation /* !! */  = new ContinuationImpl(this, $completion){
                Object L$0;
                Mutex L$1$5f790d9c;
                /* synthetic */ Object result;
                private /* synthetic */ StreamCache this$0;
                int label;
                {
                    void var2_2;
                    void var1_1;
                    this.this$0 = var1_1;
                    super((Continuation)var2_2);
                }

                /*
                 * WARNING - void declaration
                 */
                public final Object invokeSuspend(Object $result) {
                    void var1_1;
                    this.result = var1_1;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.removeServer(null, (Continuation<? super Unit>)((Continuation)this));
                }
            };
        }
        $result = $continuation /* !! */ .result;
        var5_6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation /* !! */ .label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $this$withLock_u24default$iv = this.mutex;
                $continuation /* !! */ .L$0 = serverName;
                $continuation /* !! */ .L$1$5f790d9c = $this$withLock_u24default$iv;
                $continuation /* !! */ .label = 1;
                if ($this$withLock_u24default$iv.lock(null, (Continuation)$continuation /* !! */ ) == var5_6) {
                    return var5_6;
                }
                ** GOTO lbl23
            }
            case 1: {
                $this$withLock_u24default$iv = $continuation /* !! */ .L$1$5f790d9c;
                serverName = (String)$continuation /* !! */ .L$0;
                ResultKt.throwOnFailure((Object)$result);
lbl23:
                // 2 sources

                try {
                    $result = this.cache.values();
                    $result = $result.iterator();
                    while ($result.hasNext()) {
                        $continuation /* !! */  = $result.next();
                        $continuation /* !! */  = (List)$continuation /* !! */ ;
                        CollectionsKt.removeAll((List)$continuation /* !! */ , (Function1)(Function1)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, removeServer$lambda$0$0$0(java.lang.String com.darkdeveloper.kawaiianimes.ui.player.viewmodel.ResolvedServer ), (Lcom/darkdeveloper/kawaiianimes/ui/player/viewmodel/ResolvedServer;)Ljava/lang/Boolean;)((String)serverName));
                    }
                    CollectionsKt.removeAll((Iterable)this.cache.entrySet(), (Function1)(Function1)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, removeServer$lambda$0$1(java.util.Map$Entry ), (Ljava/util/Map$Entry;)Ljava/lang/Boolean;)());
                    $this$iv = this.log;
                    $this$iv.getTag();
                    $continuation /* !! */  = (BaseLogger)$this$iv;
                    severity$iv$iv = Severity.Debug;
                    if (this_$iv$iv.getConfig().getMinSeverity().compareTo((Enum)var3_5) <= 0) {
                        "Cache removed server: " + (String)var1_1;
                    }
                }
                catch (Throwable var1_2) {
                    var2_3.unlock(null);
                    throw var1_2;
                }
                $this$withLock_u24default$iv.unlock(null);
                return Unit.INSTANCE;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    public final Object clear(Continuation<? super Unit> $completion) {
        if (!($completion instanceof clear.1)) ** GOTO lbl-1000
        var3_2 = $completion;
        if ((var3_2.label & -2147483648) != 0) {
            var3_2.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Mutex L$0$5f790d9c;
                /* synthetic */ Object result;
                private /* synthetic */ StreamCache this$0;
                int label;
                {
                    void var2_2;
                    void var1_1;
                    this.this$0 = var1_1;
                    super((Continuation)var2_2);
                }

                /*
                 * WARNING - void declaration
                 */
                public final Object invokeSuspend(Object $result) {
                    void var1_1;
                    this.result = var1_1;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.clear((Continuation<? super Unit>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var4_6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0$5f790d9c = $this$withLock_u24default$iv = this.mutex;
                $continuation.label = 1;
                if ($this$withLock_u24default$iv.lock(null, (Continuation)$continuation) == var4_6) {
                    return var4_6;
                }
                ** GOTO lbl20
            }
            case 1: {
                $this$withLock_u24default$iv = $continuation.L$0$5f790d9c;
                ResultKt.throwOnFailure((Object)$result);
lbl20:
                // 2 sources

                try {
                    size = this.totalSize();
                    this.cache.clear();
                    $this$iv = this.log;
                    $this$iv.getTag();
                    $this$iv = (BaseLogger)$this$iv;
                    severity$iv$iv = Severity.Debug;
                    if (var3_2.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv) <= 0) {
                        "Cache cleared (" + (int)var2_4 + " entries)";
                    }
                }
                catch (Throwable var2_5) {
                    var1_1.unlock(null);
                    throw var2_5;
                }
                $this$withLock_u24default$iv.unlock(null);
                return Unit.INSTANCE;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * WARNING - void declaration
     */
    private final int totalSize() {
        Object object = this.cache.values();
        int n = 0;
        object = object.iterator();
        while (object.hasNext()) {
            void var2_3;
            Object e = object.next();
            List it = (List)e;
            int n2 = n;
            n = var2_3.size();
            n = n2 + n;
        }
        return n;
    }

    /*
     * WARNING - void declaration
     */
    private static final boolean removeServer$lambda$0$0$0(String $serverName, ResolvedServer it) {
        String string2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)it, (String)"it");
        return StringsKt.equals((String)var1_1.getServerName(), (String)string2, (boolean)true);
    }

    private static final boolean removeServer$lambda$0$1(Map.Entry it) {
        Map.Entry entry;
        Intrinsics.checkNotNullParameter((Object)it, (String)"it");
        return ((List)entry.getValue()).isEmpty();
    }
}

