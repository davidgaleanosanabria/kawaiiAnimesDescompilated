package com.darkdeveloper.kawaiianimes.ui.player.viewmodel;

import androidx.compose.runtime.internal.StabilityInferred;
import co.touchlab.kermit.BaseLogger;
import co.touchlab.kermit.Logger;
import co.touchlab.kermit.Severity;
import java.util.ArrayList;
import java.util.Iterator;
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
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;

/* JADX INFO: compiled from: StreamCache.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/viewmodel/StreamCache.class */
@StabilityInferred(parameters = 0)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\"\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\fH\u0086@¢\u0006\u0002\u0010\u0011J\u001c\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\f0\u00132\u0006\u0010\u000f\u001a\u00020\nH\u0086@¢\u0006\u0002\u0010\u0014J\u0018\u0010\u0015\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000f\u001a\u00020\nH\u0086@¢\u0006\u0002\u0010\u0014J\u0016\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u000f\u001a\u00020\nH\u0086@¢\u0006\u0002\u0010\u0014J\u0014\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\n0\u0019H\u0086@¢\u0006\u0002\u0010\u001aJ\u0016\u0010\u001b\u001a\u00020\u000e2\u0006\u0010\u001c\u001a\u00020\nH\u0086@¢\u0006\u0002\u0010\u0014J\u000e\u0010\u001d\u001a\u00020\u000eH\u0086@¢\u0006\u0002\u0010\u001aJ\b\u0010\u001e\u001a\u00020\u001fH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\b\u001a\u0014\u0012\u0004\u0012\u00020\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\tX\u0082\u0004¢\u0006\u0002\n\u0000Ê\u0001\f\b!\u0012\b\b\"\u0012\u0004\b\u0003\u0010\u0000¨\u0006 "}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/player/viewmodel/StreamCache;", "", "<init>", "()V", "log", "Lco/touchlab/kermit/Logger;", "mutex", "Lkotlinx/coroutines/sync/Mutex;", "cache", "", "", "", "Lcom/darkdeveloper/kawaiianimes/ui/player/viewmodel/ResolvedServer;", "put", "", "language", "server", "(Ljava/lang/String;Lcom/darkdeveloper/kawaiianimes/ui/player/viewmodel/ResolvedServer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getServers", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getBestServer", "hasLanguage", "", "cachedLanguages", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "removeServer", "serverName", "clear", "totalSize", "", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@SourceDebugExtension({"SMAP\nStreamCache.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StreamCache.kt\ncom/darkdeveloper/kawaiianimes/ui/player/viewmodel/StreamCache\n+ 2 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n+ 3 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 5 Logger.kt\nco/touchlab/kermit/Logger\n+ 6 BaseLogger.kt\nco/touchlab/kermit/BaseLogger\n+ 7 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,121:1\n117#2,7:122\n125#2,2:167\n117#2,10:169\n117#2,10:179\n117#2,10:189\n117#2,7:199\n125#2,2:213\n117#2,7:215\n125#2,2:236\n117#2,7:238\n125#2,2:257\n460#3,7:129\n651#3,7:206\n363#4,7:136\n2199#4,2:222\n71#5,2:143\n73#5:154\n71#5,2:155\n73#5:166\n71#5,2:224\n73#5:235\n71#5,2:245\n73#5:256\n31#6,9:145\n31#6,9:157\n31#6,9:226\n31#6,9:247\n1#7:259\n*S KotlinDebug\n*F\n+ 1 StreamCache.kt\ncom/darkdeveloper/kawaiianimes/ui/player/viewmodel/StreamCache\n*L\n38#1:122,7\n38#1:167,2\n56#1:169,10\n66#1:179,10\n75#1:189,10\n84#1:199,7\n84#1:213,2\n91#1:215,7\n91#1:236,2\n108#1:238,7\n108#1:257,2\n39#1:129,7\n85#1:206,7\n40#1:136,7\n92#1:222,2\n43#1:143,2\n43#1:154\n46#1:155,2\n46#1:166\n98#1:224,2\n98#1:235\n111#1:245,2\n111#1:256\n43#1:145,9\n46#1:157,9\n98#1:226,9\n111#1:247,9\n*E\n"})
public final class StreamCache {
    private final Logger log = Logger.Companion.withTag("StreamCache");
    private final Mutex mutex = MutexKt.Mutex$default(false, 1, (Object) null);
    private final Map<String, List<ResolvedServer>> cache = new LinkedHashMap();

    @JvmField
    private static int $stable;

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.player.viewmodel.StreamCache$cachedLanguages$1, reason: invalid class name */
    /* JADX INFO: compiled from: StreamCache.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/viewmodel/StreamCache$cachedLanguages$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
    @DebugMetadata(f = "StreamCache.kt", l = {126}, nl = {127}, i = {0}, s = {"L$0"}, n = {"$this$withLock_u24default$iv"}, m = "cachedLanguages", c = "com.darkdeveloper.kawaiianimes.ui.player.viewmodel.StreamCache", v = 2)
    static final class AnonymousClass1 extends ContinuationImpl {
        Mutex L$0$5f790d9c;
        /* synthetic */ Object result;
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object $result) {
            this.result = $result;
            this.label |= Integer.MIN_VALUE;
            return StreamCache.this.cachedLanguages((Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.player.viewmodel.StreamCache$clear$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: StreamCache.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/viewmodel/StreamCache$clear$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
    @DebugMetadata(f = "StreamCache.kt", l = {126}, nl = {127}, i = {0}, s = {"L$0"}, n = {"$this$withLock_u24default$iv"}, m = "clear", c = "com.darkdeveloper.kawaiianimes.ui.player.viewmodel.StreamCache", v = 2)
    static final class C04371 extends ContinuationImpl {
        Mutex L$0$5f790d9c;
        /* synthetic */ Object result;
        int label;

        C04371(Continuation<? super C04371> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object $result) {
            this.result = $result;
            this.label |= Integer.MIN_VALUE;
            return StreamCache.this.clear((Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.player.viewmodel.StreamCache$getBestServer$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: StreamCache.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/viewmodel/StreamCache$getBestServer$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
    @DebugMetadata(f = "StreamCache.kt", l = {126}, nl = {127}, i = {0, 0}, s = {"L$0", "L$1"}, n = {"language", "$this$withLock_u24default$iv"}, m = "getBestServer", c = "com.darkdeveloper.kawaiianimes.ui.player.viewmodel.StreamCache", v = 2)
    static final class C04381 extends ContinuationImpl {
        Object L$0;
        Mutex L$1$5f790d9c;
        /* synthetic */ Object result;
        int label;

        C04381(Continuation<? super C04381> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object $result) {
            this.result = $result;
            this.label |= Integer.MIN_VALUE;
            return StreamCache.this.getBestServer(null, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.player.viewmodel.StreamCache$getServers$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: StreamCache.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/viewmodel/StreamCache$getServers$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
    @DebugMetadata(f = "StreamCache.kt", l = {126}, nl = {127}, i = {0, 0}, s = {"L$0", "L$1"}, n = {"language", "$this$withLock_u24default$iv"}, m = "getServers", c = "com.darkdeveloper.kawaiianimes.ui.player.viewmodel.StreamCache", v = 2)
    static final class C04391 extends ContinuationImpl {
        Object L$0;
        Mutex L$1$5f790d9c;
        /* synthetic */ Object result;
        int label;

        C04391(Continuation<? super C04391> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object $result) {
            this.result = $result;
            this.label |= Integer.MIN_VALUE;
            return StreamCache.this.getServers(null, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.player.viewmodel.StreamCache$hasLanguage$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: StreamCache.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/viewmodel/StreamCache$hasLanguage$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
    @DebugMetadata(f = "StreamCache.kt", l = {126}, nl = {127}, i = {0, 0}, s = {"L$0", "L$1"}, n = {"language", "$this$withLock_u24default$iv"}, m = "hasLanguage", c = "com.darkdeveloper.kawaiianimes.ui.player.viewmodel.StreamCache", v = 2)
    static final class C04401 extends ContinuationImpl {
        Object L$0;
        Mutex L$1$5f790d9c;
        /* synthetic */ Object result;
        int label;

        C04401(Continuation<? super C04401> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object $result) {
            this.result = $result;
            this.label |= Integer.MIN_VALUE;
            return StreamCache.this.hasLanguage(null, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.player.viewmodel.StreamCache$put$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: StreamCache.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/viewmodel/StreamCache$put$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
    @DebugMetadata(f = "StreamCache.kt", l = {126}, nl = {127}, i = {0, 0, 0}, s = {"L$0", "L$1", "L$2"}, n = {"language", "server", "$this$withLock_u24default$iv"}, m = "put", c = "com.darkdeveloper.kawaiianimes.ui.player.viewmodel.StreamCache", v = 2)
    static final class C04411 extends ContinuationImpl {
        Object L$0;
        ResolvedServer L$1$5f790d9c;
        Mutex L$2$5f790d9c;
        /* synthetic */ Object result;
        int label;

        C04411(Continuation<? super C04411> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object $result) {
            this.result = $result;
            this.label |= Integer.MIN_VALUE;
            return StreamCache.this.put(null, null, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.player.viewmodel.StreamCache$removeServer$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: StreamCache.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/viewmodel/StreamCache$removeServer$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
    @DebugMetadata(f = "StreamCache.kt", l = {126}, nl = {127}, i = {0, 0}, s = {"L$0", "L$1"}, n = {"serverName", "$this$withLock_u24default$iv"}, m = "removeServer", c = "com.darkdeveloper.kawaiianimes.ui.player.viewmodel.StreamCache", v = 2)
    static final class C04421 extends ContinuationImpl {
        Object L$0;
        Mutex L$1$5f790d9c;
        /* synthetic */ Object result;
        int label;

        C04421(Continuation<? super C04421> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object $result) {
            this.result = $result;
            this.label |= Integer.MIN_VALUE;
            return StreamCache.this.removeServer(null, (Continuation) this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0026  */
    public final Object put(String language, ResolvedServer server, Continuation<? super Unit> continuation) {
        C04411 c04411;
        Mutex $this$withLock_u24default$iv;
        Object obj;
        int i;
        if (continuation instanceof C04411) {
            C04411 c04412 = (C04411) continuation;
            c04411 = c04412;
            if ((c04412.label & Integer.MIN_VALUE) != 0) {
                c04411.label -= Integer.MIN_VALUE;
            } else {
                c04411 = new C04411(continuation);
            }
        } else {
            c04411 = new C04411(continuation);
        }
        Object $result = c04411.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c04411.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                Mutex mutex = this.mutex;
                $this$withLock_u24default$iv = mutex;
                C04411 c04413 = c04411;
                c04413.L$0 = language;
                c04411.L$1$5f790d9c = server;
                c04411.L$2$5f790d9c = $this$withLock_u24default$iv;
                c04411.label = 1;
                if (mutex.lock((Object) null, c04413) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                $this$withLock_u24default$iv = c04411.L$2$5f790d9c;
                server = c04411.L$1$5f790d9c;
                language = (String) c04411.L$0;
                ResultKt.throwOnFailure($result);
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        try {
            Map<String, List<ResolvedServer>> map = this.cache;
            String str = language;
            Object value$iv = map.get(str);
            if (value$iv == null) {
                ArrayList arrayList = new ArrayList();
                map.put(str, arrayList);
                obj = arrayList;
            } else {
                obj = value$iv;
            }
            List<ResolvedServer> list = (List) obj;
            int index$iv = 0;
            Iterator<ResolvedServer> it = list.iterator();
            while (true) {
                if (it.hasNext()) {
                    if (Intrinsics.areEqual(it.next().getServerName(), server.getServerName())) {
                        i = index$iv;
                    } else {
                        index$iv++;
                    }
                } else {
                    i = -1;
                }
            }
            int existingIndex = i;
            if (i >= 0) {
                list.set(existingIndex, server);
                BaseLogger baseLogger = this.log;
                baseLogger.getTag();
                BaseLogger this_$iv$iv = baseLogger;
                if (this_$iv$iv.getConfig().getMinSeverity().compareTo(Severity.Debug) <= 0) {
                    String str2 = "Cache updated: " + language + "/" + server.getServerName();
                }
            } else {
                list.add(server);
                BaseLogger baseLogger2 = this.log;
                baseLogger2.getTag();
                BaseLogger this_$iv$iv2 = baseLogger2;
                if (this_$iv$iv2.getConfig().getMinSeverity().compareTo(Severity.Debug) <= 0) {
                    String str3 = "Cache added: " + language + "/" + server.getServerName() + " (total: " + totalSize() + ")";
                }
            }
            Unit unit = Unit.INSTANCE;
            Mutex mutex2 = $this$withLock_u24default$iv;
            return Unit.INSTANCE;
        } finally {
            $this$withLock_u24default$iv.unlock((Object) null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x00b5 A[Catch: all -> 0x00c3, TryCatch #0 {all -> 0x00c3, blocks: (B:15:0x0099, B:17:0x00aa, B:20:0x00b5), top: B:30:0x0099 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0026  */
    public final Object getServers(String language, Continuation<? super List<ResolvedServer>> continuation) {
        C04391 c04391;
        Mutex $this$withLock_u24default$iv;
        List listEmptyList;
        if (continuation instanceof C04391) {
            C04391 c04392 = (C04391) continuation;
            c04391 = c04392;
            if ((c04392.label & Integer.MIN_VALUE) != 0) {
                c04391.label -= Integer.MIN_VALUE;
            } else {
                c04391 = new C04391(continuation);
            }
        } else {
            c04391 = new C04391(continuation);
        }
        Object $result = c04391.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c04391.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                Mutex mutex = this.mutex;
                $this$withLock_u24default$iv = mutex;
                C04391 c04393 = c04391;
                c04393.L$0 = language;
                c04391.L$1$5f790d9c = $this$withLock_u24default$iv;
                c04391.label = 1;
                if (mutex.lock((Object) null, c04393) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                $this$withLock_u24default$iv = c04391.L$1$5f790d9c;
                language = (String) c04391.L$0;
                ResultKt.throwOnFailure($result);
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        try {
            List<ResolvedServer> list = this.cache.get(language);
            if (list != null) {
                listEmptyList = CollectionsKt.toList(list);
                if (listEmptyList == null) {
                    listEmptyList = CollectionsKt.emptyList();
                }
            } else {
                listEmptyList = CollectionsKt.emptyList();
            }
            List list2 = listEmptyList;
            Mutex mutex2 = $this$withLock_u24default$iv;
            return list2;
        } finally {
            $this$withLock_u24default$iv.unlock((Object) null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0026  */
    public final Object getBestServer(String language, Continuation<? super ResolvedServer> continuation) {
        C04381 c04381;
        Mutex $this$withLock_u24default$iv;
        if (continuation instanceof C04381) {
            C04381 c04382 = (C04381) continuation;
            c04381 = c04382;
            if ((c04382.label & Integer.MIN_VALUE) != 0) {
                c04381.label -= Integer.MIN_VALUE;
            } else {
                c04381 = new C04381(continuation);
            }
        } else {
            c04381 = new C04381(continuation);
        }
        Object $result = c04381.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c04381.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                Mutex mutex = this.mutex;
                $this$withLock_u24default$iv = mutex;
                C04381 c04383 = c04381;
                c04383.L$0 = null;
                c04381.L$1$5f790d9c = $this$withLock_u24default$iv;
                c04381.label = 1;
                if (mutex.lock((Object) null, c04383) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                $this$withLock_u24default$iv = c04381.L$1$5f790d9c;
                language = (String) c04381.L$0;
                ResultKt.throwOnFailure($result);
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        try {
            List<ResolvedServer> list = this.cache.get(language);
            ResolvedServer resolvedServer = list != null ? (ResolvedServer) CollectionsKt.firstOrNull(list) : null;
            Mutex mutex2 = $this$withLock_u24default$iv;
            return resolvedServer;
        } finally {
            $this$withLock_u24default$iv.unlock((Object) null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0026  */
    public final Object hasLanguage(String language, Continuation<? super Boolean> continuation) {
        C04401 c04401;
        Mutex $this$withLock_u24default$iv;
        boolean z;
        if (continuation instanceof C04401) {
            C04401 c04402 = (C04401) continuation;
            c04401 = c04402;
            if ((c04402.label & Integer.MIN_VALUE) != 0) {
                c04401.label -= Integer.MIN_VALUE;
            } else {
                c04401 = new C04401(continuation);
            }
        } else {
            c04401 = new C04401(continuation);
        }
        Object $result = c04401.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c04401.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                Mutex mutex = this.mutex;
                $this$withLock_u24default$iv = mutex;
                C04401 c04403 = c04401;
                c04403.L$0 = null;
                c04401.L$1$5f790d9c = $this$withLock_u24default$iv;
                c04401.label = 1;
                if (mutex.lock((Object) null, c04403) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                $this$withLock_u24default$iv = c04401.L$1$5f790d9c;
                language = (String) c04401.L$0;
                ResultKt.throwOnFailure($result);
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        try {
            List<ResolvedServer> list = this.cache.get(language);
            if (list != null) {
                z = !list.isEmpty();
            } else {
                z = false;
            }
            Boolean boolBoxBoolean = Boxing.boxBoolean(z);
            Mutex mutex2 = $this$withLock_u24default$iv;
            return boolBoxBoolean;
        } finally {
            $this$withLock_u24default$iv.unlock((Object) null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0024  */
    public final Object cachedLanguages(Continuation<? super Set<String>> continuation) {
        AnonymousClass1 anonymousClass1;
        Mutex $this$withLock_u24default$iv;
        if (continuation instanceof AnonymousClass1) {
            AnonymousClass1 anonymousClass2 = (AnonymousClass1) continuation;
            anonymousClass1 = anonymousClass2;
            if ((anonymousClass2.label & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label -= Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object $result = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (anonymousClass1.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                Mutex mutex = this.mutex;
                $this$withLock_u24default$iv = mutex;
                AnonymousClass1 anonymousClass3 = anonymousClass1;
                anonymousClass3.L$0$5f790d9c = $this$withLock_u24default$iv;
                anonymousClass1.label = 1;
                if (mutex.lock((Object) null, anonymousClass3) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                $this$withLock_u24default$iv = anonymousClass1.L$0$5f790d9c;
                ResultKt.throwOnFailure($result);
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        try {
            Map<String, List<ResolvedServer>> map = this.cache;
            LinkedHashMap result$iv = new LinkedHashMap();
            for (Map.Entry<String, List<ResolvedServer>> entry : map.entrySet()) {
                if (!entry.getValue().isEmpty()) {
                    result$iv.put(entry.getKey(), entry.getValue());
                }
            }
            Set set = CollectionsKt.toSet(result$iv.keySet());
            Mutex mutex2 = $this$withLock_u24default$iv;
            return set;
        } finally {
            $this$withLock_u24default$iv.unlock((Object) null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0026  */
    public final Object removeServer(String serverName, Continuation<? super Unit> continuation) {
        C04421 c04421;
        Mutex $this$withLock_u24default$iv;
        if (continuation instanceof C04421) {
            C04421 c04422 = (C04421) continuation;
            c04421 = c04422;
            if ((c04422.label & Integer.MIN_VALUE) != 0) {
                c04421.label -= Integer.MIN_VALUE;
            } else {
                c04421 = new C04421(continuation);
            }
        } else {
            c04421 = new C04421(continuation);
        }
        Object $result = c04421.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c04421.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                Mutex mutex = this.mutex;
                $this$withLock_u24default$iv = mutex;
                C04421 c04423 = c04421;
                c04423.L$0 = serverName;
                c04421.L$1$5f790d9c = $this$withLock_u24default$iv;
                c04421.label = 1;
                if (mutex.lock((Object) null, c04423) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                $this$withLock_u24default$iv = c04421.L$1$5f790d9c;
                serverName = (String) c04421.L$0;
                ResultKt.throwOnFailure($result);
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        try {
            Iterator<T> it = this.cache.values().iterator();
            while (it.hasNext()) {
                String str = serverName;
                CollectionsKt.removeAll((List) it.next(), (v1) -> {
                    return removeServer$lambda$0$0$0(r1, v1);
                });
            }
            CollectionsKt.removeAll(this.cache.entrySet(), StreamCache::removeServer$lambda$0$1);
            BaseLogger baseLogger = this.log;
            baseLogger.getTag();
            BaseLogger this_$iv$iv = baseLogger;
            if (this_$iv$iv.getConfig().getMinSeverity().compareTo(Severity.Debug) <= 0) {
                String str2 = "Cache removed server: " + serverName;
            }
            Unit unit = Unit.INSTANCE;
            Mutex mutex2 = $this$withLock_u24default$iv;
            return Unit.INSTANCE;
        } finally {
            $this$withLock_u24default$iv.unlock((Object) null);
        }
    }

    private static final boolean removeServer$lambda$0$0$0(String $serverName, ResolvedServer it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return StringsKt.equals(it.getServerName(), $serverName, true);
    }

    private static final boolean removeServer$lambda$0$1(Map.Entry it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return ((List) it.getValue()).isEmpty();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0024  */
    public final Object clear(Continuation<? super Unit> continuation) {
        C04371 c04371;
        Mutex $this$withLock_u24default$iv;
        if (continuation instanceof C04371) {
            C04371 c04372 = (C04371) continuation;
            c04371 = c04372;
            if ((c04372.label & Integer.MIN_VALUE) != 0) {
                c04371.label -= Integer.MIN_VALUE;
            } else {
                c04371 = new C04371(continuation);
            }
        } else {
            c04371 = new C04371(continuation);
        }
        Object $result = c04371.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c04371.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                Mutex mutex = this.mutex;
                $this$withLock_u24default$iv = mutex;
                C04371 c04373 = c04371;
                c04373.L$0$5f790d9c = $this$withLock_u24default$iv;
                c04371.label = 1;
                if (mutex.lock((Object) null, c04373) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                $this$withLock_u24default$iv = c04371.L$0$5f790d9c;
                ResultKt.throwOnFailure($result);
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        try {
            int size = totalSize();
            this.cache.clear();
            BaseLogger baseLogger = this.log;
            baseLogger.getTag();
            BaseLogger this_$iv$iv = baseLogger;
            if (this_$iv$iv.getConfig().getMinSeverity().compareTo(Severity.Debug) <= 0) {
                String str = "Cache cleared (" + size + " entries)";
            }
            Unit unit = Unit.INSTANCE;
            Mutex mutex2 = $this$withLock_u24default$iv;
            return Unit.INSTANCE;
        } finally {
            $this$withLock_u24default$iv.unlock((Object) null);
        }
    }

    private final int totalSize() {
        int size = 0;
        Iterator<T> it = this.cache.values().iterator();
        while (it.hasNext()) {
            List it2 = (List) it.next();
            size += it2.size();
        }
        return size;
    }
}
