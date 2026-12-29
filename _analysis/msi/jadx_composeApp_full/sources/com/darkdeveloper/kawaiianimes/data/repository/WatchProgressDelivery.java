package com.darkdeveloper.kawaiianimes.data.repository;

import androidx.compose.runtime.internal.StabilityInferred;
import com.darkdeveloper.kawaiianimes.domain.model.WatchProgress;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.NonCancellable;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;

/* JADX INFO: compiled from: WatchProgressDelivery.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/repository/WatchProgressDelivery.class */
@StabilityInferred(parameters = 1)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\u00020\u0001Bµ\u0001\u0012(\u0010\u0002\u001a$\b\u0001\u0012\u0004\u0012\u00020\u0004\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0003\u0012.\u0010\b\u001a*\b\u0001\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00010\t\u0012(\u0010\u000b\u001a$\b\u0001\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00010\t\u0012(\u0010\f\u001a$\b\u0001\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00010\t¢\u0006\u0004\b\r\u0010\u000eJ&\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u0017H\u0086@¢\u0006\u0002\u0010\u0018J\u0016\u0010\u0019\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\u0004H\u0086@¢\u0006\u0002\u0010\u001aJZ\u0010\u001b\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u00042\u001c\u0010\u001d\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u001e2\u001c\u0010\u001f\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u001eH\u0086@¢\u0006\u0002\u0010 J\u001e\u0010!\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\u00042\u0006\u0010\"\u001a\u00020\u0004H\u0086@¢\u0006\u0002\u0010#J\u001e\u0010$\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u0007H\u0082@¢\u0006\u0002\u0010%J\u001e\u0010&\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\u00042\u0006\u0010\"\u001a\u00020\u0004H\u0082@¢\u0006\u0002\u0010#R2\u0010\u0002\u001a$\b\u0001\u0012\u0004\u0012\u00020\u0004\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0003X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u000fR8\u0010\b\u001a*\b\u0001\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00010\tX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0010R2\u0010\u000b\u001a$\b\u0001\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00010\tX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0010R2\u0010\f\u001a$\b\u0001\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00010\tX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0010R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000Ê\u0001\f\b(\u0012\b\b)\u0012\u0004\b\u0003\u0010\u0002¨\u0006'"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/data/repository/WatchProgressDelivery;", "", "readPending", "Lkotlin/Function2;", "", "Lkotlin/coroutines/Continuation;", "", "Lcom/darkdeveloper/kawaiianimes/domain/model/WatchProgress;", "writePending", "Lkotlin/Function3;", "", "send", "saveLocal", "<init>", "(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;)V", "Lkotlin/jvm/functions/Function2;", "Lkotlin/jvm/functions/Function3;", "mutex", "Lkotlinx/coroutines/sync/Mutex;", "save", "userId", "progress", "online", "", "(ILcom/darkdeveloper/kawaiianimes/domain/model/WatchProgress;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "flush", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteAnime", "animeId", "remote", "Lkotlin/Function1;", "local", "(IILkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "discardEpisode", "episodeId", "(IILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "enqueue", "(ILcom/darkdeveloper/kawaiianimes/domain/model/WatchProgress;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "remove", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@SourceDebugExtension({"SMAP\nWatchProgressDelivery.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WatchProgressDelivery.kt\ncom/darkdeveloper/kawaiianimes/data/repository/WatchProgressDelivery\n+ 2 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,94:1\n117#2,10:95\n117#2,10:105\n117#2,7:115\n125#2,2:125\n117#2,7:127\n125#2,2:137\n832#3:122\n862#3,2:123\n832#3:134\n862#3,2:135\n832#3:139\n862#3,2:140\n832#3:142\n862#3,2:143\n*S KotlinDebug\n*F\n+ 1 WatchProgressDelivery.kt\ncom/darkdeveloper/kawaiianimes/data/repository/WatchProgressDelivery\n*L\n17#1:95,10\n43#1:105,10\n52#1:115,7\n52#1:125,2\n58#1:127,7\n58#1:137,2\n54#1:122\n54#1:123,2\n59#1:134\n59#1:135,2\n63#1:139\n63#1:140,2\n67#1:142\n67#1:143,2\n*E\n"})
public final class WatchProgressDelivery {
    private final Function2<Integer, Continuation<? super List<WatchProgress>>, Object> readPending;
    private final Function3<Integer, List<WatchProgress>, Continuation<? super Unit>, Object> writePending;
    private final Function3<Integer, WatchProgress, Continuation<? super WatchProgress>, Object> send;
    private final Function3<Integer, WatchProgress, Continuation<? super Unit>, Object> saveLocal;
    private final Mutex mutex;

    @JvmField
    private static int $stable;

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.repository.WatchProgressDelivery$deleteAnime$1, reason: invalid class name */
    /* JADX INFO: compiled from: WatchProgressDelivery.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/repository/WatchProgressDelivery$deleteAnime$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
    @DebugMetadata(f = "WatchProgressDelivery.kt", l = {99, 53, 54, 54, 55}, nl = {100, 54, 102, 55, 56}, i = {0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4}, s = {"L$0", "L$1", "L$2", "I$0", "I$1", "L$0", "L$1", "L$2", "I$0", "I$1", "L$0", "L$1", "L$2", "I$0", "I$1", "L$0", "L$1", "L$2", "I$0", "I$1", "L$0", "L$1", "L$2", "I$0", "I$1"}, n = {"remote", "local", "$this$withLock_u24default$iv", "userId", "animeId", "remote", "local", "$this$withLock_u24default$iv", "userId", "animeId", "remote", "local", "$this$withLock_u24default$iv", "userId", "animeId", "remote", "local", "$this$withLock_u24default$iv", "userId", "animeId", "remote", "local", "$this$withLock_u24default$iv", "userId", "animeId"}, m = "deleteAnime", c = "com.darkdeveloper.kawaiianimes.data.repository.WatchProgressDelivery", v = 2)
    static final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        Mutex L$2$5f790d9c;
        Object L$3;
        Function3 L$4$5f790d9c;
        /* synthetic */ Object result;
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object $result) {
            this.result = $result;
            this.label |= Integer.MIN_VALUE;
            return WatchProgressDelivery.this.deleteAnime(0, 0, null, null, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.repository.WatchProgressDelivery$discardEpisode$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WatchProgressDelivery.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/repository/WatchProgressDelivery$discardEpisode$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
    @DebugMetadata(f = "WatchProgressDelivery.kt", l = {99, 59, 59}, nl = {100, 102, 60}, i = {0, 0, 0, 1, 1, 1, 2, 2, 2}, s = {"L$0", "I$0", "I$1", "L$0", "I$0", "I$1", "L$0", "I$0", "I$1"}, n = {"$this$withLock_u24default$iv", "userId", "episodeId", "$this$withLock_u24default$iv", "userId", "episodeId", "$this$withLock_u24default$iv", "userId", "episodeId"}, m = "discardEpisode", c = "com.darkdeveloper.kawaiianimes.data.repository.WatchProgressDelivery", v = 2)
    static final class C02701 extends ContinuationImpl {
        int I$0;
        int I$1;
        Mutex L$0$5f790d9c;
        Object L$1;
        Function3 L$2$5f790d9c;
        /* synthetic */ Object result;
        int label;

        C02701(Continuation<? super C02701> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object $result) {
            this.result = $result;
            this.label |= Integer.MIN_VALUE;
            return WatchProgressDelivery.this.discardEpisode(0, 0, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.repository.WatchProgressDelivery$enqueue$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WatchProgressDelivery.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/repository/WatchProgressDelivery$enqueue$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
    @DebugMetadata(f = "WatchProgressDelivery.kt", l = {63, 64}, nl = {95, 65}, i = {0, 0, 1, 1, 1}, s = {"L$0", "I$0", "L$0", "L$1", "I$0"}, n = {"progress", "userId", "progress", "pending", "userId"}, m = "enqueue", c = "com.darkdeveloper.kawaiianimes.data.repository.WatchProgressDelivery", v = 2)
    static final class C02711 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        /* synthetic */ Object result;
        int label;

        C02711(Continuation<? super C02711> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object $result) {
            this.result = $result;
            this.label |= Integer.MIN_VALUE;
            return WatchProgressDelivery.this.enqueue(0, null, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.repository.WatchProgressDelivery$flush$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WatchProgressDelivery.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/repository/WatchProgressDelivery$flush$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
    @DebugMetadata(f = "WatchProgressDelivery.kt", l = {99, 44, 46, 47, 48}, nl = {100, 46, 47, 48, 50}, i = {0, 0, 1, 1, 2, 2, 2, 3, 3, 3, 3, 4, 4, 4, 4}, s = {"L$0", "I$0", "L$0", "I$0", "L$0", "L$2", "I$0", "L$0", "L$2", "L$3", "I$0", "L$0", "L$2", "L$3", "I$0"}, n = {"$this$withLock_u24default$iv", "userId", "$this$withLock_u24default$iv", "userId", "$this$withLock_u24default$iv", "progress", "userId", "$this$withLock_u24default$iv", "progress", "confirmed", "userId", "$this$withLock_u24default$iv", "progress", "confirmed", "userId"}, m = "flush", c = "com.darkdeveloper.kawaiianimes.data.repository.WatchProgressDelivery", v = 2)
    static final class C02721 extends ContinuationImpl {
        int I$0;
        Mutex L$0$5f790d9c;
        Object L$1;
        Object L$2;
        Object L$3;
        /* synthetic */ Object result;
        int label;

        C02721(Continuation<? super C02721> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object $result) {
            this.result = $result;
            this.label |= Integer.MIN_VALUE;
            return WatchProgressDelivery.this.flush(0, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.repository.WatchProgressDelivery$remove$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WatchProgressDelivery.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/repository/WatchProgressDelivery$remove$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
    @DebugMetadata(f = "WatchProgressDelivery.kt", l = {67, 67}, nl = {95, -1}, i = {0, 0, 1, 1}, s = {"I$0", "I$1", "I$0", "I$1"}, n = {"userId", "episodeId", "userId", "episodeId"}, m = "remove", c = "com.darkdeveloper.kawaiianimes.data.repository.WatchProgressDelivery", v = 2)
    static final class C02731 extends ContinuationImpl {
        int I$0;
        int I$1;
        Function3 L$0$5f790d9c;
        Object L$1;
        /* synthetic */ Object result;
        int label;

        C02731(Continuation<? super C02731> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object $result) {
            this.result = $result;
            this.label |= Integer.MIN_VALUE;
            return WatchProgressDelivery.access$remove(WatchProgressDelivery.this, 0, 0, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.repository.WatchProgressDelivery$save$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WatchProgressDelivery.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/repository/WatchProgressDelivery$save$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
    @DebugMetadata(f = "WatchProgressDelivery.kt", l = {99, 19, 23, 24, 28, 29, 30, 33, 37, 38}, nl = {100, 20, 24, 25, 29, 30, 31, 34, 38, 39}, i = {0, 0, 0, 0, 1, 1, 1, 1, 2, 2, 2, 2, 3, 3, 3, 3, 4, 4, 4, 4, 5, 5, 5, 5, 5, 6, 6, 6, 6, 6, 7, 7, 7, 7, 7, 8, 8, 8, 8, 8, 9, 9, 9, 9, 9}, s = {"L$0", "L$1", "I$0", "Z$0", "L$0", "L$1", "I$0", "Z$0", "L$0", "L$1", "I$0", "Z$0", "L$0", "L$1", "I$0", "Z$0", "L$0", "L$1", "I$0", "Z$0", "L$0", "L$1", "L$2", "I$0", "Z$0", "L$0", "L$1", "L$2", "I$0", "Z$0", "L$0", "L$1", "L$2", "I$0", "Z$0", "L$0", "L$1", "L$2", "I$0", "Z$0", "L$0", "L$1", "L$2", "I$0", "Z$0"}, n = {"progress", "$this$withLock_u24default$iv", "userId", "online", "progress", "$this$withLock_u24default$iv", "userId", "online", "progress", "$this$withLock_u24default$iv", "userId", "online", "progress", "$this$withLock_u24default$iv", "userId", "online", "progress", "$this$withLock_u24default$iv", "userId", "online", "progress", "$this$withLock_u24default$iv", "confirmed", "userId", "online", "progress", "$this$withLock_u24default$iv", "confirmed", "userId", "online", "progress", "$this$withLock_u24default$iv", "e", "userId", "online", "progress", "$this$withLock_u24default$iv", "e", "userId", "online", "progress", "$this$withLock_u24default$iv", "e", "userId", "online"}, m = "save", c = "com.darkdeveloper.kawaiianimes.data.repository.WatchProgressDelivery", v = 2)
    static final class C02741 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Mutex L$1$5f790d9c;
        Object L$2;
        boolean Z$0;
        /* synthetic */ Object result;
        int label;

        C02741(Continuation<? super C02741> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object $result) {
            this.result = $result;
            this.label |= Integer.MIN_VALUE;
            return WatchProgressDelivery.this.save(0, null, false, (Continuation) this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public WatchProgressDelivery(Function2<? super Integer, ? super Continuation<? super List<WatchProgress>>, ? extends Object> function2, Function3<? super Integer, ? super List<WatchProgress>, ? super Continuation<? super Unit>, ? extends Object> function3, Function3<? super Integer, ? super WatchProgress, ? super Continuation<? super WatchProgress>, ? extends Object> function4, Function3<? super Integer, ? super WatchProgress, ? super Continuation<? super Unit>, ? extends Object> function5) {
        Intrinsics.checkNotNullParameter(function2, "readPending");
        Intrinsics.checkNotNullParameter(function3, "writePending");
        Intrinsics.checkNotNullParameter(function4, "send");
        Intrinsics.checkNotNullParameter(function5, "saveLocal");
        this.readPending = function2;
        this.writePending = function3;
        this.send = function4;
        this.saveLocal = function5;
        this.mutex = MutexKt.Mutex$default(false, 1, (Object) null);
    }

    public static final /* synthetic */ Object access$remove(WatchProgressDelivery $this, int userId, int episodeId, Continuation $completion) {
        return $this.remove(0, 0, $completion);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x00e2 A[Catch: all -> 0x049a, TRY_LEAVE, TryCatch #0 {all -> 0x049a, blocks: (B:17:0x00e2, B:83:0x048b, B:26:0x0146, B:32:0x0198, B:39:0x01f8, B:46:0x0255, B:52:0x02ca, B:60:0x0338, B:67:0x03b2, B:69:0x03b5, B:75:0x0419, B:82:0x048a, B:22:0x013a, B:31:0x0193, B:37:0x01f0, B:45:0x024e, B:51:0x02c5, B:57:0x032e, B:65:0x03ab, B:74:0x0414, B:80:0x0483), top: B:92:0x0045, inners: #1, #2 }] */
    /* JADX WARN: Code duplicated, block: B:19:0x0118  */
    /* JADX WARN: Code duplicated, block: B:24:0x0142  */
    /* JADX WARN: Code duplicated, block: B:26:0x0146 A[Catch: all -> 0x049a, TRY_LEAVE, TryCatch #0 {all -> 0x049a, blocks: (B:17:0x00e2, B:83:0x048b, B:26:0x0146, B:32:0x0198, B:39:0x01f8, B:46:0x0255, B:52:0x02ca, B:60:0x0338, B:67:0x03b2, B:69:0x03b5, B:75:0x0419, B:82:0x048a, B:22:0x013a, B:31:0x0193, B:37:0x01f0, B:45:0x024e, B:51:0x02c5, B:57:0x032e, B:65:0x03ab, B:74:0x0414, B:80:0x0483), top: B:92:0x0045, inners: #1, #2 }] */
    /* JADX WARN: Code duplicated, block: B:28:0x0171  */
    /* JADX WARN: Code duplicated, block: B:34:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:39:0x01f8 A[Catch: CancellationException -> 0x0336, Exception -> 0x03b3, all -> 0x049a, TRY_ENTER, TRY_LEAVE, TryCatch #1 {Exception -> 0x03b3, blocks: (B:39:0x01f8, B:46:0x0255, B:52:0x02ca, B:45:0x024e, B:51:0x02c5, B:57:0x032e), top: B:92:0x0045, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:42:0x022c  */
    /* JADX WARN: Code duplicated, block: B:48:0x0299  */
    /* JADX WARN: Code duplicated, block: B:54:0x0303  */
    /* JADX WARN: Code duplicated, block: B:7:0x0028  */
    public final Object save(int userId, WatchProgress progress, boolean online, Continuation<? super Unit> continuation) {
        C02741 c02741;
        Mutex $this$withLock_u24default$iv;
        WatchProgress confirmed;
        Object objInvoke;
        int episodeId;
        C02741 c02742;
        Function3<Integer, WatchProgress, Continuation<? super Unit>, Object> function3;
        Integer numBoxInt;
        C02741 c02743;
        C02741 c02744;
        C02741 c02745;
        C02741 c02746;
        if (continuation instanceof C02741) {
            C02741 c02747 = (C02741) continuation;
            c02741 = c02747;
            if ((c02747.label & Integer.MIN_VALUE) != 0) {
                c02741.label -= Integer.MIN_VALUE;
            } else {
                c02741 = new C02741(continuation);
            }
        } else {
            c02741 = new C02741(continuation);
        }
        Object $result = c02741.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            try {
                try {
                    switch (c02741.label) {
                        case 0:
                            ResultKt.throwOnFailure($result);
                            Mutex mutex = this.mutex;
                            $this$withLock_u24default$iv = mutex;
                            C02741 c02748 = c02741;
                            c02748.L$0 = progress;
                            c02741.L$1$5f790d9c = $this$withLock_u24default$iv;
                            c02741.I$0 = userId;
                            c02741.Z$0 = online;
                            c02741.label = 1;
                            if (mutex.lock((Object) null, c02748) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            if (userId == 0) {
                                c02746 = c02741;
                                c02746.L$0 = SpillingKt.nullOutSpilledVariable(progress);
                                c02741.L$1$5f790d9c = $this$withLock_u24default$iv;
                                c02741.I$0 = userId;
                                c02741.Z$0 = online;
                                c02741.label = 2;
                                if (this.saveLocal.invoke(Boxing.boxInt(userId), progress, c02746) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                Unit unit = Unit.INSTANCE;
                                $this$withLock_u24default$iv.unlock((Object) null);
                                return unit;
                            }
                            if (!online) {
                                c02745 = c02741;
                                c02745.L$0 = progress;
                                c02741.L$1$5f790d9c = $this$withLock_u24default$iv;
                                c02741.I$0 = userId;
                                c02741.Z$0 = online;
                                c02741.label = 3;
                                if (enqueue(userId, progress, c02745) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                c02744 = c02741;
                                c02744.L$0 = SpillingKt.nullOutSpilledVariable(progress);
                                c02741.L$1$5f790d9c = $this$withLock_u24default$iv;
                                c02741.I$0 = userId;
                                c02741.Z$0 = online;
                                c02741.label = 4;
                                if (this.saveLocal.invoke(Boxing.boxInt(userId), progress, c02744) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                Unit unit2 = Unit.INSTANCE;
                                $this$withLock_u24default$iv.unlock((Object) null);
                                return unit2;
                            }
                            C02741 c02749 = c02741;
                            c02749.L$0 = progress;
                            c02741.L$1$5f790d9c = $this$withLock_u24default$iv;
                            c02741.I$0 = userId;
                            c02741.Z$0 = online;
                            c02741.label = 5;
                            objInvoke = this.send.invoke(Boxing.boxInt(userId), progress, c02749);
                            if (objInvoke == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            confirmed = (WatchProgress) objInvoke;
                            function3 = this.saveLocal;
                            numBoxInt = Boxing.boxInt(userId);
                            c02743 = c02741;
                            c02743.L$0 = progress;
                            c02741.L$1$5f790d9c = $this$withLock_u24default$iv;
                            c02741.L$2 = SpillingKt.nullOutSpilledVariable(confirmed);
                            c02741.I$0 = userId;
                            c02741.Z$0 = online;
                            c02741.label = 6;
                            if (function3.invoke(numBoxInt, confirmed, c02743) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            episodeId = progress.getEpisodeId();
                            c02742 = c02741;
                            c02742.L$0 = progress;
                            c02741.L$1$5f790d9c = $this$withLock_u24default$iv;
                            c02741.L$2 = SpillingKt.nullOutSpilledVariable(confirmed);
                            c02741.I$0 = userId;
                            c02741.Z$0 = online;
                            c02741.label = 7;
                            if (remove(userId, episodeId, c02742) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            Unit unit3 = Unit.INSTANCE;
                            $this$withLock_u24default$iv.unlock((Object) null);
                            return unit3;
                        case 1:
                            online = c02741.Z$0;
                            userId = c02741.I$0;
                            $this$withLock_u24default$iv = c02741.L$1$5f790d9c;
                            progress = (WatchProgress) c02741.L$0;
                            ResultKt.throwOnFailure($result);
                            if (userId == 0) {
                                c02746 = c02741;
                                c02746.L$0 = SpillingKt.nullOutSpilledVariable(progress);
                                c02741.L$1$5f790d9c = $this$withLock_u24default$iv;
                                c02741.I$0 = userId;
                                c02741.Z$0 = online;
                                c02741.label = 2;
                                if (this.saveLocal.invoke(Boxing.boxInt(userId), progress, c02746) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                Unit unit4 = Unit.INSTANCE;
                                $this$withLock_u24default$iv.unlock((Object) null);
                                return unit4;
                            }
                            if (!online) {
                                c02745 = c02741;
                                c02745.L$0 = progress;
                                c02741.L$1$5f790d9c = $this$withLock_u24default$iv;
                                c02741.I$0 = userId;
                                c02741.Z$0 = online;
                                c02741.label = 3;
                                if (enqueue(userId, progress, c02745) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                c02744 = c02741;
                                c02744.L$0 = SpillingKt.nullOutSpilledVariable(progress);
                                c02741.L$1$5f790d9c = $this$withLock_u24default$iv;
                                c02741.I$0 = userId;
                                c02741.Z$0 = online;
                                c02741.label = 4;
                                if (this.saveLocal.invoke(Boxing.boxInt(userId), progress, c02744) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                Unit unit5 = Unit.INSTANCE;
                                $this$withLock_u24default$iv.unlock((Object) null);
                                return unit5;
                            }
                            C02741 c027410 = c02741;
                            c027410.L$0 = progress;
                            c02741.L$1$5f790d9c = $this$withLock_u24default$iv;
                            c02741.I$0 = userId;
                            c02741.Z$0 = online;
                            c02741.label = 5;
                            objInvoke = this.send.invoke(Boxing.boxInt(userId), progress, c027410);
                            if (objInvoke == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            confirmed = (WatchProgress) objInvoke;
                            function3 = this.saveLocal;
                            numBoxInt = Boxing.boxInt(userId);
                            c02743 = c02741;
                            c02743.L$0 = progress;
                            c02741.L$1$5f790d9c = $this$withLock_u24default$iv;
                            c02741.L$2 = SpillingKt.nullOutSpilledVariable(confirmed);
                            c02741.I$0 = userId;
                            c02741.Z$0 = online;
                            c02741.label = 6;
                            if (function3.invoke(numBoxInt, confirmed, c02743) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            episodeId = progress.getEpisodeId();
                            c02742 = c02741;
                            c02742.L$0 = progress;
                            c02741.L$1$5f790d9c = $this$withLock_u24default$iv;
                            c02741.L$2 = SpillingKt.nullOutSpilledVariable(confirmed);
                            c02741.I$0 = userId;
                            c02741.Z$0 = online;
                            c02741.label = 7;
                            if (remove(userId, episodeId, c02742) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            Unit unit6 = Unit.INSTANCE;
                            $this$withLock_u24default$iv.unlock((Object) null);
                            return unit6;
                        case 2:
                            boolean z = c02741.Z$0;
                            int i = c02741.I$0;
                            $this$withLock_u24default$iv = c02741.L$1$5f790d9c;
                            ResultKt.throwOnFailure($result);
                            Unit unit7 = Unit.INSTANCE;
                            $this$withLock_u24default$iv.unlock((Object) null);
                            return unit7;
                        case 3:
                            online = c02741.Z$0;
                            userId = c02741.I$0;
                            $this$withLock_u24default$iv = c02741.L$1$5f790d9c;
                            progress = (WatchProgress) c02741.L$0;
                            ResultKt.throwOnFailure($result);
                            c02744 = c02741;
                            c02744.L$0 = SpillingKt.nullOutSpilledVariable(progress);
                            c02741.L$1$5f790d9c = $this$withLock_u24default$iv;
                            c02741.I$0 = userId;
                            c02741.Z$0 = online;
                            c02741.label = 4;
                            if (this.saveLocal.invoke(Boxing.boxInt(userId), progress, c02744) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            Unit unit8 = Unit.INSTANCE;
                            $this$withLock_u24default$iv.unlock((Object) null);
                            return unit8;
                        case 4:
                            boolean z2 = c02741.Z$0;
                            int i2 = c02741.I$0;
                            $this$withLock_u24default$iv = c02741.L$1$5f790d9c;
                            ResultKt.throwOnFailure($result);
                            Unit unit9 = Unit.INSTANCE;
                            $this$withLock_u24default$iv.unlock((Object) null);
                            return unit9;
                        case 5:
                            online = c02741.Z$0;
                            userId = c02741.I$0;
                            $this$withLock_u24default$iv = c02741.L$1$5f790d9c;
                            progress = (WatchProgress) c02741.L$0;
                            ResultKt.throwOnFailure($result);
                            objInvoke = $result;
                            confirmed = (WatchProgress) objInvoke;
                            function3 = this.saveLocal;
                            numBoxInt = Boxing.boxInt(userId);
                            c02743 = c02741;
                            c02743.L$0 = progress;
                            c02741.L$1$5f790d9c = $this$withLock_u24default$iv;
                            c02741.L$2 = SpillingKt.nullOutSpilledVariable(confirmed);
                            c02741.I$0 = userId;
                            c02741.Z$0 = online;
                            c02741.label = 6;
                            if (function3.invoke(numBoxInt, confirmed, c02743) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            episodeId = progress.getEpisodeId();
                            c02742 = c02741;
                            c02742.L$0 = progress;
                            c02741.L$1$5f790d9c = $this$withLock_u24default$iv;
                            c02741.L$2 = SpillingKt.nullOutSpilledVariable(confirmed);
                            c02741.I$0 = userId;
                            c02741.Z$0 = online;
                            c02741.label = 7;
                            if (remove(userId, episodeId, c02742) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            Unit unit10 = Unit.INSTANCE;
                            $this$withLock_u24default$iv.unlock((Object) null);
                            return unit10;
                        case 6:
                            online = c02741.Z$0;
                            userId = c02741.I$0;
                            confirmed = (WatchProgress) c02741.L$2;
                            $this$withLock_u24default$iv = c02741.L$1$5f790d9c;
                            progress = (WatchProgress) c02741.L$0;
                            ResultKt.throwOnFailure($result);
                            episodeId = progress.getEpisodeId();
                            c02742 = c02741;
                            c02742.L$0 = progress;
                            c02741.L$1$5f790d9c = $this$withLock_u24default$iv;
                            c02741.L$2 = SpillingKt.nullOutSpilledVariable(confirmed);
                            c02741.I$0 = userId;
                            c02741.Z$0 = online;
                            c02741.label = 7;
                            if (remove(userId, episodeId, c02742) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            Unit unit11 = Unit.INSTANCE;
                            $this$withLock_u24default$iv.unlock((Object) null);
                            return unit11;
                        case 7:
                            boolean z3 = c02741.Z$0;
                            int i3 = c02741.I$0;
                            $this$withLock_u24default$iv = c02741.L$1$5f790d9c;
                            ResultKt.throwOnFailure($result);
                            Unit unit12 = Unit.INSTANCE;
                            $this$withLock_u24default$iv.unlock((Object) null);
                            return unit12;
                        case 8:
                            boolean z4 = c02741.Z$0;
                            int i4 = c02741.I$0;
                            e = (CancellationException) c02741.L$2;
                            Mutex mutex2 = c02741.L$1$5f790d9c;
                            ResultKt.throwOnFailure($result);
                            throw e;
                        case 9:
                            online = c02741.Z$0;
                            userId = c02741.I$0;
                            e = (Exception) c02741.L$2;
                            continuation = c02741.L$1$5f790d9c;
                            progress = (WatchProgress) c02741.L$0;
                            ResultKt.throwOnFailure($result);
                            C02741 c027411 = c02741;
                            c027411.L$0 = SpillingKt.nullOutSpilledVariable(progress);
                            c02741.L$1$5f790d9c = continuation;
                            c02741.L$2 = e;
                            c02741.I$0 = userId;
                            c02741.Z$0 = online;
                            c02741.label = 10;
                            if (this.saveLocal.invoke(Boxing.boxInt(userId), progress, c027411) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            throw e;
                        case 10:
                            boolean z5 = c02741.Z$0;
                            int i5 = c02741.I$0;
                            e = (Exception) c02741.L$2;
                            Mutex mutex3 = c02741.L$1$5f790d9c;
                            ResultKt.throwOnFailure($result);
                            throw e;
                        default:
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } catch (Exception e) {
                    e = e;
                    C02741 c027412 = c02741;
                    c027412.L$0 = progress;
                    c02741.L$1$5f790d9c = continuation;
                    c02741.L$2 = e;
                    c02741.I$0 = userId;
                    c02741.Z$0 = online;
                    c02741.label = 9;
                    if (enqueue(userId, progress, c027412) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            } catch (CancellationException e2) {
                e = e2;
                CoroutineContext coroutineContext = NonCancellable.INSTANCE;
                WatchProgressDelivery$save$2$1 watchProgressDelivery$save$2$1 = new WatchProgressDelivery$save$2$1(this, userId, progress, null);
                C02741 c027413 = c02741;
                c027413.L$0 = SpillingKt.nullOutSpilledVariable(progress);
                c02741.L$1$5f790d9c = continuation;
                c02741.L$2 = e;
                c02741.I$0 = userId;
                c02741.Z$0 = online;
                c02741.label = 8;
                if (BuildersKt.withContext(coroutineContext, watchProgressDelivery$save$2$1, c027413) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        } catch (Throwable th) {
            continuation.unlock((Object) null);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:25:0x00fd A[Catch: all -> 0x0265, TRY_LEAVE, TryCatch #0 {all -> 0x0265, blocks: (B:15:0x00a8, B:22:0x00e7, B:23:0x00f4, B:25:0x00fd, B:32:0x016f, B:38:0x01e6, B:45:0x0257, B:21:0x00e0, B:31:0x0168, B:37:0x01e1, B:43:0x024f), top: B:54:0x0042 }] */
    /* JADX WARN: Code duplicated, block: B:28:0x0143  */
    /* JADX WARN: Code duplicated, block: B:34:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:40:0x0222  */
    /* JADX WARN: Code duplicated, block: B:44:0x0254  */
    /* JADX WARN: Code duplicated, block: B:7:0x0026  */
    /*  JADX ERROR: StackOverflowError in pass: RegionMakerVisitor
        java.lang.StackOverflowError
        	at jadx.core.utils.BlockUtils.traverseSuccessorsUntil(BlockUtils.java:731)
        	at jadx.core.utils.BlockUtils.traverseSuccessorsUntil(BlockUtils.java:749)
        */
    public final java.lang.Object flush(int r8, kotlin.coroutines.Continuation<? super kotlin.Unit> r9) {
        /*
            Method dump skipped, instruction units count: 635
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.darkdeveloper.kawaiianimes.data.repository.WatchProgressDelivery.flush(int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0110  */
    /* JADX WARN: Code duplicated, block: B:24:0x0198  */
    /* JADX WARN: Code duplicated, block: B:31:0x0213 A[Catch: all -> 0x0335, TryCatch #0 {all -> 0x0335, blocks: (B:15:0x00db, B:21:0x0141, B:28:0x01df, B:29:0x0209, B:31:0x0213, B:36:0x0232, B:37:0x023f, B:43:0x02bd, B:49:0x0326, B:20:0x013c, B:27:0x01d8, B:42:0x02b8, B:48:0x0321), top: B:58:0x0045 }] */
    /* JADX WARN: Code duplicated, block: B:33:0x022a  */
    /* JADX WARN: Code duplicated, block: B:34:0x022e  */
    /* JADX WARN: Code duplicated, block: B:39:0x028c  */
    /* JADX WARN: Code duplicated, block: B:45:0x02f6  */
    /* JADX WARN: Code duplicated, block: B:60:0x0232 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:63:0x0209 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0028  */
    public final Object deleteAnime(int userId, int animeId, Function1<? super Continuation<? super Unit>, ? extends Object> function1, Function1<? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super Unit> continuation) {
        AnonymousClass1 anonymousClass1;
        Function3<Integer, List<WatchProgress>, Continuation<? super Unit>, Object> function3;
        Integer numBoxInt;
        Object objInvoke;
        AnonymousClass1 anonymousClass2;
        Function3<Integer, List<WatchProgress>, Continuation<? super Unit>, Object> function4;
        Integer num;
        Collection destination$iv$iv;
        AnonymousClass1 anonymousClass3;
        boolean z;
        AnonymousClass1 anonymousClass4;
        if (continuation instanceof AnonymousClass1) {
            AnonymousClass1 anonymousClass5 = (AnonymousClass1) continuation;
            anonymousClass1 = anonymousClass5;
            if ((anonymousClass5.label & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label -= Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object $result = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            switch (anonymousClass1.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    Continuation<? super Unit> continuation2 = this.mutex;
                    continuation = continuation2;
                    AnonymousClass1 anonymousClass6 = anonymousClass1;
                    anonymousClass6.L$0 = function1;
                    anonymousClass1.L$1 = function2;
                    anonymousClass1.L$2$5f790d9c = continuation;
                    anonymousClass1.I$0 = userId;
                    anonymousClass1.I$1 = animeId;
                    anonymousClass1.label = 1;
                    if (continuation2.lock((Object) null, anonymousClass6) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    anonymousClass4 = anonymousClass1;
                    anonymousClass4.L$0 = SpillingKt.nullOutSpilledVariable(function1);
                    anonymousClass1.L$1 = function2;
                    anonymousClass1.L$2$5f790d9c = continuation;
                    anonymousClass1.I$0 = userId;
                    anonymousClass1.I$1 = animeId;
                    anonymousClass1.label = 2;
                    if (function1.invoke(anonymousClass4) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    Function3<Integer, List<WatchProgress>, Continuation<? super Unit>, Object> function5 = this.writePending;
                    numBoxInt = Boxing.boxInt(userId);
                    function3 = function5;
                    Function2<Integer, Continuation<? super List<WatchProgress>>, Object> function6 = this.readPending;
                    Integer numBoxInt2 = Boxing.boxInt(userId);
                    AnonymousClass1 anonymousClass7 = anonymousClass1;
                    anonymousClass7.L$0 = SpillingKt.nullOutSpilledVariable(function1);
                    anonymousClass1.L$1 = function2;
                    anonymousClass1.L$2$5f790d9c = continuation;
                    anonymousClass1.L$3 = numBoxInt;
                    anonymousClass1.L$4$5f790d9c = function3;
                    anonymousClass1.I$0 = userId;
                    anonymousClass1.I$1 = animeId;
                    anonymousClass1.label = 3;
                    objInvoke = function6.invoke(numBoxInt2, anonymousClass7);
                    if (objInvoke == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    Object $result2 = objInvoke;
                    function4 = function3;
                    num = numBoxInt;
                    Iterable $this$filterNot$iv = (Iterable) $result2;
                    destination$iv$iv = new ArrayList();
                    for (Object element$iv$iv : $this$filterNot$iv) {
                        if (((WatchProgress) element$iv$iv).getAnimeId() == animeId) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (!z) {
                            destination$iv$iv.add(element$iv$iv);
                        }
                    }
                    anonymousClass3 = anonymousClass1;
                    anonymousClass3.L$0 = SpillingKt.nullOutSpilledVariable(function1);
                    anonymousClass1.L$1 = function2;
                    anonymousClass1.L$2$5f790d9c = continuation;
                    anonymousClass1.L$3 = null;
                    anonymousClass1.L$4$5f790d9c = null;
                    anonymousClass1.I$0 = userId;
                    anonymousClass1.I$1 = animeId;
                    anonymousClass1.label = 4;
                    if (function4.invoke(num, (List) destination$iv$iv, anonymousClass3) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    anonymousClass2 = anonymousClass1;
                    anonymousClass2.L$0 = SpillingKt.nullOutSpilledVariable(function1);
                    anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(function2);
                    anonymousClass1.L$2$5f790d9c = continuation;
                    anonymousClass1.I$0 = userId;
                    anonymousClass1.I$1 = animeId;
                    anonymousClass1.label = 5;
                    if (function2.invoke(anonymousClass2) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    Unit unit = Unit.INSTANCE;
                    continuation.unlock((Object) null);
                    return unit;
                case 1:
                    animeId = anonymousClass1.I$1;
                    userId = anonymousClass1.I$0;
                    continuation = anonymousClass1.L$2$5f790d9c;
                    function2 = (Function1) anonymousClass1.L$1;
                    function1 = (Function1) anonymousClass1.L$0;
                    ResultKt.throwOnFailure($result);
                    anonymousClass4 = anonymousClass1;
                    anonymousClass4.L$0 = SpillingKt.nullOutSpilledVariable(function1);
                    anonymousClass1.L$1 = function2;
                    anonymousClass1.L$2$5f790d9c = continuation;
                    anonymousClass1.I$0 = userId;
                    anonymousClass1.I$1 = animeId;
                    anonymousClass1.label = 2;
                    if (function1.invoke(anonymousClass4) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    Function3<Integer, List<WatchProgress>, Continuation<? super Unit>, Object> function7 = this.writePending;
                    numBoxInt = Boxing.boxInt(userId);
                    function3 = function7;
                    Function2<Integer, Continuation<? super List<WatchProgress>>, Object> function8 = this.readPending;
                    Integer numBoxInt3 = Boxing.boxInt(userId);
                    AnonymousClass1 anonymousClass8 = anonymousClass1;
                    anonymousClass8.L$0 = SpillingKt.nullOutSpilledVariable(function1);
                    anonymousClass1.L$1 = function2;
                    anonymousClass1.L$2$5f790d9c = continuation;
                    anonymousClass1.L$3 = numBoxInt;
                    anonymousClass1.L$4$5f790d9c = function3;
                    anonymousClass1.I$0 = userId;
                    anonymousClass1.I$1 = animeId;
                    anonymousClass1.label = 3;
                    objInvoke = function8.invoke(numBoxInt3, anonymousClass8);
                    if (objInvoke == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    Object $result3 = objInvoke;
                    function4 = function3;
                    num = numBoxInt;
                    Iterable $this$filterNot$iv2 = (Iterable) $result3;
                    destination$iv$iv = new ArrayList();
                    while (r0.hasNext()) {
                        if (((WatchProgress) element$iv$iv).getAnimeId() == animeId) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (!z) {
                            destination$iv$iv.add(element$iv$iv);
                        }
                    }
                    anonymousClass3 = anonymousClass1;
                    anonymousClass3.L$0 = SpillingKt.nullOutSpilledVariable(function1);
                    anonymousClass1.L$1 = function2;
                    anonymousClass1.L$2$5f790d9c = continuation;
                    anonymousClass1.L$3 = null;
                    anonymousClass1.L$4$5f790d9c = null;
                    anonymousClass1.I$0 = userId;
                    anonymousClass1.I$1 = animeId;
                    anonymousClass1.label = 4;
                    if (function4.invoke(num, (List) destination$iv$iv, anonymousClass3) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    anonymousClass2 = anonymousClass1;
                    anonymousClass2.L$0 = SpillingKt.nullOutSpilledVariable(function1);
                    anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(function2);
                    anonymousClass1.L$2$5f790d9c = continuation;
                    anonymousClass1.I$0 = userId;
                    anonymousClass1.I$1 = animeId;
                    anonymousClass1.label = 5;
                    if (function2.invoke(anonymousClass2) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    Unit unit2 = Unit.INSTANCE;
                    continuation.unlock((Object) null);
                    return unit2;
                case 2:
                    animeId = anonymousClass1.I$1;
                    userId = anonymousClass1.I$0;
                    continuation = anonymousClass1.L$2$5f790d9c;
                    function2 = (Function1) anonymousClass1.L$1;
                    function1 = (Function1) anonymousClass1.L$0;
                    ResultKt.throwOnFailure($result);
                    Function3<Integer, List<WatchProgress>, Continuation<? super Unit>, Object> function9 = this.writePending;
                    numBoxInt = Boxing.boxInt(userId);
                    function3 = function9;
                    Function2<Integer, Continuation<? super List<WatchProgress>>, Object> function10 = this.readPending;
                    Integer numBoxInt4 = Boxing.boxInt(userId);
                    AnonymousClass1 anonymousClass9 = anonymousClass1;
                    anonymousClass9.L$0 = SpillingKt.nullOutSpilledVariable(function1);
                    anonymousClass1.L$1 = function2;
                    anonymousClass1.L$2$5f790d9c = continuation;
                    anonymousClass1.L$3 = numBoxInt;
                    anonymousClass1.L$4$5f790d9c = function3;
                    anonymousClass1.I$0 = userId;
                    anonymousClass1.I$1 = animeId;
                    anonymousClass1.label = 3;
                    objInvoke = function10.invoke(numBoxInt4, anonymousClass9);
                    if (objInvoke == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    Object $result4 = objInvoke;
                    function4 = function3;
                    num = numBoxInt;
                    Iterable $this$filterNot$iv3 = (Iterable) $result4;
                    destination$iv$iv = new ArrayList();
                    while (r0.hasNext()) {
                        if (((WatchProgress) element$iv$iv).getAnimeId() == animeId) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (!z) {
                            destination$iv$iv.add(element$iv$iv);
                        }
                    }
                    anonymousClass3 = anonymousClass1;
                    anonymousClass3.L$0 = SpillingKt.nullOutSpilledVariable(function1);
                    anonymousClass1.L$1 = function2;
                    anonymousClass1.L$2$5f790d9c = continuation;
                    anonymousClass1.L$3 = null;
                    anonymousClass1.L$4$5f790d9c = null;
                    anonymousClass1.I$0 = userId;
                    anonymousClass1.I$1 = animeId;
                    anonymousClass1.label = 4;
                    if (function4.invoke(num, (List) destination$iv$iv, anonymousClass3) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    anonymousClass2 = anonymousClass1;
                    anonymousClass2.L$0 = SpillingKt.nullOutSpilledVariable(function1);
                    anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(function2);
                    anonymousClass1.L$2$5f790d9c = continuation;
                    anonymousClass1.I$0 = userId;
                    anonymousClass1.I$1 = animeId;
                    anonymousClass1.label = 5;
                    if (function2.invoke(anonymousClass2) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    Unit unit3 = Unit.INSTANCE;
                    continuation.unlock((Object) null);
                    return unit3;
                case 3:
                    animeId = anonymousClass1.I$1;
                    userId = anonymousClass1.I$0;
                    function3 = anonymousClass1.L$4$5f790d9c;
                    numBoxInt = (Integer) anonymousClass1.L$3;
                    continuation = anonymousClass1.L$2$5f790d9c;
                    function2 = (Function1) anonymousClass1.L$1;
                    function1 = (Function1) anonymousClass1.L$0;
                    ResultKt.throwOnFailure($result);
                    objInvoke = $result;
                    Object $result5 = objInvoke;
                    function4 = function3;
                    num = numBoxInt;
                    Iterable $this$filterNot$iv4 = (Iterable) $result5;
                    destination$iv$iv = new ArrayList();
                    while (r0.hasNext()) {
                        if (((WatchProgress) element$iv$iv).getAnimeId() == animeId) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (!z) {
                            destination$iv$iv.add(element$iv$iv);
                        }
                    }
                    anonymousClass3 = anonymousClass1;
                    anonymousClass3.L$0 = SpillingKt.nullOutSpilledVariable(function1);
                    anonymousClass1.L$1 = function2;
                    anonymousClass1.L$2$5f790d9c = continuation;
                    anonymousClass1.L$3 = null;
                    anonymousClass1.L$4$5f790d9c = null;
                    anonymousClass1.I$0 = userId;
                    anonymousClass1.I$1 = animeId;
                    anonymousClass1.label = 4;
                    if (function4.invoke(num, (List) destination$iv$iv, anonymousClass3) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    anonymousClass2 = anonymousClass1;
                    anonymousClass2.L$0 = SpillingKt.nullOutSpilledVariable(function1);
                    anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(function2);
                    anonymousClass1.L$2$5f790d9c = continuation;
                    anonymousClass1.I$0 = userId;
                    anonymousClass1.I$1 = animeId;
                    anonymousClass1.label = 5;
                    if (function2.invoke(anonymousClass2) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    Unit unit4 = Unit.INSTANCE;
                    continuation.unlock((Object) null);
                    return unit4;
                case 4:
                    animeId = anonymousClass1.I$1;
                    userId = anonymousClass1.I$0;
                    continuation = anonymousClass1.L$2$5f790d9c;
                    function2 = (Function1) anonymousClass1.L$1;
                    function1 = (Function1) anonymousClass1.L$0;
                    ResultKt.throwOnFailure($result);
                    anonymousClass2 = anonymousClass1;
                    anonymousClass2.L$0 = SpillingKt.nullOutSpilledVariable(function1);
                    anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(function2);
                    anonymousClass1.L$2$5f790d9c = continuation;
                    anonymousClass1.I$0 = userId;
                    anonymousClass1.I$1 = animeId;
                    anonymousClass1.label = 5;
                    if (function2.invoke(anonymousClass2) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    Unit unit5 = Unit.INSTANCE;
                    continuation.unlock((Object) null);
                    return unit5;
                case 5:
                    int i = anonymousClass1.I$1;
                    int i2 = anonymousClass1.I$0;
                    continuation = anonymousClass1.L$2$5f790d9c;
                    ResultKt.throwOnFailure($result);
                    Unit unit6 = Unit.INSTANCE;
                    continuation.unlock((Object) null);
                    return unit6;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } catch (Throwable th) {
            continuation.unlock((Object) null);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:25:0x0159 A[Catch: all -> 0x01ec, TryCatch #0 {all -> 0x01ec, blocks: (B:15:0x00ac, B:22:0x0125, B:23:0x014f, B:25:0x0159, B:30:0x0178, B:31:0x0185, B:37:0x01de, B:21:0x011e, B:36:0x01d9), top: B:46:0x0042 }] */
    /* JADX WARN: Code duplicated, block: B:27:0x0170  */
    /* JADX WARN: Code duplicated, block: B:28:0x0174  */
    /* JADX WARN: Code duplicated, block: B:33:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:49:0x0178 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:51:0x014f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0026  */
    public final Object discardEpisode(int userId, int episodeId, Continuation<? super Unit> continuation) {
        C02701 c02701;
        Function3<Integer, List<WatchProgress>, Continuation<? super Unit>, Object> function3;
        Integer numBoxInt;
        Object objInvoke;
        Function3<Integer, List<WatchProgress>, Continuation<? super Unit>, Object> function4;
        Integer num;
        Collection destination$iv$iv;
        C02701 c02702;
        boolean z;
        if (continuation instanceof C02701) {
            C02701 c02703 = (C02701) continuation;
            c02701 = c02703;
            if ((c02703.label & Integer.MIN_VALUE) != 0) {
                c02701.label -= Integer.MIN_VALUE;
            } else {
                c02701 = new C02701(continuation);
            }
        } else {
            c02701 = new C02701(continuation);
        }
        Object $result = c02701.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            switch (c02701.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    Continuation<? super Unit> continuation2 = this.mutex;
                    continuation = continuation2;
                    C02701 c02704 = c02701;
                    c02704.L$0$5f790d9c = continuation;
                    c02701.I$0 = userId;
                    c02701.I$1 = episodeId;
                    c02701.label = 1;
                    if (continuation2.lock((Object) null, c02704) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    Function3<Integer, List<WatchProgress>, Continuation<? super Unit>, Object> function5 = this.writePending;
                    numBoxInt = Boxing.boxInt(userId);
                    function3 = function5;
                    Function2<Integer, Continuation<? super List<WatchProgress>>, Object> function2 = this.readPending;
                    Integer numBoxInt2 = Boxing.boxInt(userId);
                    C02701 c02705 = c02701;
                    c02705.L$0$5f790d9c = continuation;
                    c02701.L$1 = numBoxInt;
                    c02701.L$2$5f790d9c = function3;
                    c02701.I$0 = userId;
                    c02701.I$1 = episodeId;
                    c02701.label = 2;
                    objInvoke = function2.invoke(numBoxInt2, c02705);
                    if (objInvoke == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    Object $result2 = objInvoke;
                    function4 = function3;
                    num = numBoxInt;
                    Iterable $this$filterNot$iv = (Iterable) $result2;
                    destination$iv$iv = new ArrayList();
                    for (Object element$iv$iv : $this$filterNot$iv) {
                        if (((WatchProgress) element$iv$iv).getEpisodeId() == episodeId) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (!z) {
                            destination$iv$iv.add(element$iv$iv);
                        }
                    }
                    c02702 = c02701;
                    c02702.L$0$5f790d9c = continuation;
                    c02701.L$1 = null;
                    c02701.L$2$5f790d9c = null;
                    c02701.I$0 = userId;
                    c02701.I$1 = episodeId;
                    c02701.label = 3;
                    if (function4.invoke(num, (List) destination$iv$iv, c02702) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    Unit unit = Unit.INSTANCE;
                    continuation.unlock((Object) null);
                    return unit;
                case 1:
                    episodeId = c02701.I$1;
                    userId = c02701.I$0;
                    continuation = c02701.L$0$5f790d9c;
                    ResultKt.throwOnFailure($result);
                    Function3<Integer, List<WatchProgress>, Continuation<? super Unit>, Object> function6 = this.writePending;
                    numBoxInt = Boxing.boxInt(userId);
                    function3 = function6;
                    Function2<Integer, Continuation<? super List<WatchProgress>>, Object> function7 = this.readPending;
                    Integer numBoxInt3 = Boxing.boxInt(userId);
                    C02701 c02706 = c02701;
                    c02706.L$0$5f790d9c = continuation;
                    c02701.L$1 = numBoxInt;
                    c02701.L$2$5f790d9c = function3;
                    c02701.I$0 = userId;
                    c02701.I$1 = episodeId;
                    c02701.label = 2;
                    objInvoke = function7.invoke(numBoxInt3, c02706);
                    if (objInvoke == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    Object $result3 = objInvoke;
                    function4 = function3;
                    num = numBoxInt;
                    Iterable $this$filterNot$iv2 = (Iterable) $result3;
                    destination$iv$iv = new ArrayList();
                    while (r0.hasNext()) {
                        if (((WatchProgress) element$iv$iv).getEpisodeId() == episodeId) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (!z) {
                            destination$iv$iv.add(element$iv$iv);
                        }
                    }
                    c02702 = c02701;
                    c02702.L$0$5f790d9c = continuation;
                    c02701.L$1 = null;
                    c02701.L$2$5f790d9c = null;
                    c02701.I$0 = userId;
                    c02701.I$1 = episodeId;
                    c02701.label = 3;
                    if (function4.invoke(num, (List) destination$iv$iv, c02702) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    Unit unit2 = Unit.INSTANCE;
                    continuation.unlock((Object) null);
                    return unit2;
                case 2:
                    episodeId = c02701.I$1;
                    userId = c02701.I$0;
                    function3 = c02701.L$2$5f790d9c;
                    numBoxInt = (Integer) c02701.L$1;
                    continuation = c02701.L$0$5f790d9c;
                    ResultKt.throwOnFailure($result);
                    objInvoke = $result;
                    Object $result4 = objInvoke;
                    function4 = function3;
                    num = numBoxInt;
                    Iterable $this$filterNot$iv3 = (Iterable) $result4;
                    destination$iv$iv = new ArrayList();
                    while (r0.hasNext()) {
                        if (((WatchProgress) element$iv$iv).getEpisodeId() == episodeId) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (!z) {
                            destination$iv$iv.add(element$iv$iv);
                        }
                    }
                    c02702 = c02701;
                    c02702.L$0$5f790d9c = continuation;
                    c02701.L$1 = null;
                    c02701.L$2$5f790d9c = null;
                    c02701.I$0 = userId;
                    c02701.I$1 = episodeId;
                    c02701.label = 3;
                    if (function4.invoke(num, (List) destination$iv$iv, c02702) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    Unit unit3 = Unit.INSTANCE;
                    continuation.unlock((Object) null);
                    return unit3;
                case 3:
                    int i = c02701.I$1;
                    int i2 = c02701.I$0;
                    continuation = c02701.L$0$5f790d9c;
                    ResultKt.throwOnFailure($result);
                    Unit unit4 = Unit.INSTANCE;
                    continuation.unlock((Object) null);
                    return unit4;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } catch (Throwable th) {
            continuation.unlock((Object) null);
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:18:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:20:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:21:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:26:0x012c  */
    /* JADX WARN: Code duplicated, block: B:34:0x00e0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:36:0x00b6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0026  */
    public final Object enqueue(int userId, WatchProgress progress, Continuation<? super Unit> continuation) {
        C02711 c02711;
        Object objInvoke;
        Collection destination$iv$iv;
        List pending;
        Function3<Integer, List<WatchProgress>, Continuation<? super Unit>, Object> function3;
        Integer numBoxInt;
        C02711 c02712;
        boolean z;
        if (continuation instanceof C02711) {
            C02711 c02713 = (C02711) continuation;
            c02711 = c02713;
            if ((c02713.label & Integer.MIN_VALUE) != 0) {
                c02711.label -= Integer.MIN_VALUE;
            } else {
                c02711 = new C02711(continuation);
            }
        } else {
            c02711 = new C02711(continuation);
        }
        Object $result = c02711.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c02711.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                Function2<Integer, Continuation<? super List<WatchProgress>>, Object> function2 = this.readPending;
                Integer numBoxInt2 = Boxing.boxInt(userId);
                C02711 c02714 = c02711;
                c02714.L$0 = progress;
                c02711.I$0 = userId;
                c02711.label = 1;
                objInvoke = function2.invoke(numBoxInt2, c02714);
                if (objInvoke == coroutine_suspended) {
                    return coroutine_suspended;
                }
                Iterable $this$filterNotTo$iv$iv = (Iterable) objInvoke;
                destination$iv$iv = new ArrayList();
                for (Object element$iv$iv : $this$filterNotTo$iv$iv) {
                    if (((WatchProgress) element$iv$iv).getEpisodeId() == progress.getEpisodeId()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (!z) {
                        destination$iv$iv.add(element$iv$iv);
                    }
                }
                pending = CollectionsKt.plus((List) destination$iv$iv, progress);
                function3 = this.writePending;
                numBoxInt = Boxing.boxInt(userId);
                c02712 = c02711;
                c02712.L$0 = SpillingKt.nullOutSpilledVariable(progress);
                c02711.L$1 = SpillingKt.nullOutSpilledVariable(pending);
                c02711.I$0 = userId;
                c02711.label = 2;
                if (function3.invoke(numBoxInt, pending, c02712) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return Unit.INSTANCE;
            case 1:
                userId = c02711.I$0;
                progress = (WatchProgress) c02711.L$0;
                ResultKt.throwOnFailure($result);
                objInvoke = $result;
                Iterable $this$filterNotTo$iv$iv2 = (Iterable) objInvoke;
                destination$iv$iv = new ArrayList();
                while (r0.hasNext()) {
                    if (((WatchProgress) element$iv$iv).getEpisodeId() == progress.getEpisodeId()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (!z) {
                        destination$iv$iv.add(element$iv$iv);
                    }
                }
                pending = CollectionsKt.plus((List) destination$iv$iv, progress);
                function3 = this.writePending;
                numBoxInt = Boxing.boxInt(userId);
                c02712 = c02711;
                c02712.L$0 = SpillingKt.nullOutSpilledVariable(progress);
                c02711.L$1 = SpillingKt.nullOutSpilledVariable(pending);
                c02711.I$0 = userId;
                c02711.label = 2;
                if (function3.invoke(numBoxInt, pending, c02712) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return Unit.INSTANCE;
            case 2:
                int i = c02711.I$0;
                ResultKt.throwOnFailure($result);
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:20:0x010a  */
    /* JADX WARN: Code duplicated, block: B:21:0x010e  */
    /* JADX WARN: Code duplicated, block: B:26:0x0153  */
    /* JADX WARN: Code duplicated, block: B:34:0x0112 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:36:0x00eb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0026  */
    private final Object remove(int userId, int episodeId, Continuation<? super Unit> continuation) {
        C02731 c02731;
        Integer numBoxInt;
        Function3<Integer, List<WatchProgress>, Continuation<? super Unit>, Object> function3;
        Object objInvoke;
        Function3<Integer, List<WatchProgress>, Continuation<? super Unit>, Object> function4;
        Integer num;
        Collection destination$iv$iv;
        C02731 c02732;
        boolean z;
        if (continuation instanceof C02731) {
            C02731 c02733 = (C02731) continuation;
            c02731 = c02733;
            if ((c02733.label & Integer.MIN_VALUE) != 0) {
                c02731.label -= Integer.MIN_VALUE;
            } else {
                c02731 = new C02731(continuation);
            }
        } else {
            c02731 = new C02731(continuation);
        }
        Object $result = c02731.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c02731.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                Function3<Integer, List<WatchProgress>, Continuation<? super Unit>, Object> function5 = this.writePending;
                numBoxInt = Boxing.boxInt(userId);
                function3 = function5;
                Function2<Integer, Continuation<? super List<WatchProgress>>, Object> function2 = this.readPending;
                Integer numBoxInt2 = Boxing.boxInt(userId);
                C02731 c02734 = c02731;
                c02734.L$0$5f790d9c = function3;
                c02731.L$1 = numBoxInt;
                c02731.I$0 = userId;
                c02731.I$1 = episodeId;
                c02731.label = 1;
                objInvoke = function2.invoke(numBoxInt2, c02734);
                if (objInvoke == coroutine_suspended) {
                    return coroutine_suspended;
                }
                Object $result2 = objInvoke;
                function4 = function3;
                num = numBoxInt;
                Iterable $this$filterNot$iv = (Iterable) $result2;
                destination$iv$iv = new ArrayList();
                for (Object element$iv$iv : $this$filterNot$iv) {
                    if (((WatchProgress) element$iv$iv).getEpisodeId() == episodeId) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (!z) {
                        destination$iv$iv.add(element$iv$iv);
                    }
                }
                c02732 = c02731;
                c02732.L$0$5f790d9c = null;
                c02731.L$1 = null;
                c02731.I$0 = userId;
                c02731.I$1 = episodeId;
                c02731.label = 2;
                if (function4.invoke(num, (List) destination$iv$iv, c02732) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return Unit.INSTANCE;
            case 1:
                episodeId = c02731.I$1;
                userId = c02731.I$0;
                numBoxInt = (Integer) c02731.L$1;
                function3 = c02731.L$0$5f790d9c;
                ResultKt.throwOnFailure($result);
                objInvoke = $result;
                Object $result3 = objInvoke;
                function4 = function3;
                num = numBoxInt;
                Iterable $this$filterNot$iv2 = (Iterable) $result3;
                destination$iv$iv = new ArrayList();
                while (r0.hasNext()) {
                    if (((WatchProgress) element$iv$iv).getEpisodeId() == episodeId) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (!z) {
                        destination$iv$iv.add(element$iv$iv);
                    }
                }
                c02732 = c02731;
                c02732.L$0$5f790d9c = null;
                c02731.L$1 = null;
                c02731.I$0 = userId;
                c02731.I$1 = episodeId;
                c02731.label = 2;
                if (function4.invoke(num, (List) destination$iv$iv, c02732) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return Unit.INSTANCE;
            case 2:
                int i = c02731.I$1;
                int i2 = c02731.I$0;
                ResultKt.throwOnFailure($result);
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
