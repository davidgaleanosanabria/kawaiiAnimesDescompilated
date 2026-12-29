/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.Boxing
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.functions.Function3
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.text.StringsKt
 *  kotlinx.coroutines.CoroutineScope
 *  kotlinx.coroutines.DelayKt
 *  kotlinx.coroutines.TimeoutKt
 *  kotlinx.coroutines.flow.Flow
 *  kotlinx.coroutines.flow.FlowCollector
 *  kotlinx.coroutines.flow.FlowKt
 *  kotlinx.coroutines.flow.MutableStateFlow
 *  kotlinx.coroutines.flow.StateFlowKt
 *  kotlinx.coroutines.sync.Mutex
 *  kotlinx.coroutines.sync.MutexKt
 */
package com.darkdeveloper.kawaiianimes.data.ads;

import androidx.compose.runtime.internal.StabilityInferred;
import com.darkdeveloper.kawaiianimes.data.ads.ChristmasGiftGate;
import com.darkdeveloper.kawaiianimes.data.ads.ChristmasGiftResponse;
import com.darkdeveloper.kawaiianimes.data.ads.ChristmasGiftStatus;
import com.darkdeveloper.kawaiianimes.data.ads.ChristmasGiftWindow;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.TimeoutKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001:\u0001\u001bB5\u0012\u001c\u0010\u0002\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0003\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u00a2\u0006\u0004\b\t\u0010\nJ\u0006\u0010\u0013\u001a\u00020\u0014J\u000e\u0010\u0015\u001a\u00020\u0016H\u0086@\u00a2\u0006\u0002\u0010\u0017J\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0019R&\u0010\u0002\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0003X\u0082\u0004\u00a2\u0006\u0004\n\u0002\u0010\u000bR\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\rX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0012\u0010\u0011\u001a\u0004\u0018\u00010\bX\u0082\u000e\u00a2\u0006\u0004\n\u0002\u0010\u0012\u00ca\u0001\f\b\u001d\u0012\b\b\u001e\u0012\u0004\b\u0003\u0010\u0000\u00a8\u0006\u001c"}, d2={"Lcom/darkdeveloper/kawaiianimes/data/ads/ChristmasGiftGate;", "", "load", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "Lcom/darkdeveloper/kawaiianimes/data/ads/ChristmasGiftResponse;", "elapsed", "Lkotlin/Function0;", "", "<init>", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)V", "Lkotlin/jvm/functions/Function1;", "verified", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/darkdeveloper/kawaiianimes/data/ads/ChristmasGiftGate$VerifiedWindow;", "refreshMutex", "Lkotlinx/coroutines/sync/Mutex;", "lastAttempt", "Ljava/lang/Long;", "isActive", "", "refresh", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "observe", "Lkotlinx/coroutines/flow/Flow;", "Lcom/darkdeveloper/kawaiianimes/data/ads/ChristmasGiftStatus;", "VerifiedWindow", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=0)
@SourceDebugExtension(value={"SMAP\nChristmasGiftGate.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ChristmasGiftGate.kt\ncom/darkdeveloper/kawaiianimes/data/ads/ChristmasGiftGate\n+ 2 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,105:1\n117#2,7:106\n125#2,2:114\n1#3:113\n*S KotlinDebug\n*F\n+ 1 ChristmasGiftGate.kt\ncom/darkdeveloper/kawaiianimes/data/ads/ChristmasGiftGate\n*L\n62#1:106,7\n62#1:114,2\n*E\n"})
public final class ChristmasGiftGate {
    private final Function1<Continuation<? super ChristmasGiftResponse>, Object> load;
    private final Function0<Long> elapsed;
    private final MutableStateFlow<VerifiedWindow> verified;
    private final Mutex refreshMutex;
    private Long lastAttempt;
    @JvmField
    public static final int $stable = 8;

    /*
     * WARNING - void declaration
     */
    private ChristmasGiftGate(Function1<? super Continuation<? super ChristmasGiftResponse>, ? extends Object> load2, Function0<Long> elapsed) {
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter(load2, (String)"load");
        Intrinsics.checkNotNullParameter(elapsed, (String)"elapsed");
        this.load = var1_1;
        this.elapsed = var2_2;
        this.verified = StateFlowKt.MutableStateFlow(null);
        this.refreshMutex = MutexKt.Mutex$default((boolean)false, (int)1, null);
    }

    public /* synthetic */ ChristmasGiftGate(Function1 function1, Function0 function0, int n) {
        function0 = 1.INSTANCE;
        this((Function1<? super Continuation<? super ChristmasGiftResponse>, ? extends Object>)function1, (Function0<Long>)function0);
    }

    public final boolean isActive() {
        VerifiedWindow verifiedWindow = (VerifiedWindow)this.verified.getValue();
        return (verifiedWindow != null ? verifiedWindow.status(((Number)this.elapsed.invoke()).longValue()).getActive() : null) != null;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final Object refresh(Continuation<? super Unit> $completion) {
        if (!($completion instanceof refresh.1)) ** GOTO lbl-1000
        var3_2 = $completion;
        if ((var3_2.label & -2147483648) != 0) {
            var3_2.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Mutex L$0$5f790d9c;
                long J$0;
                /* synthetic */ Object result;
                private /* synthetic */ ChristmasGiftGate this$0;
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
                    return this.this$0.refresh((Continuation<? super Unit>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var6_6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0$5f790d9c = $this$withLock_u24default$iv = this.refreshMutex;
                $continuation.label = 1;
                if ($this$withLock_u24default$iv.lock(null, (Continuation)$continuation) == var6_6) {
                    return var6_6;
                }
                ** GOTO lbl20
            }
            case 1: {
                $this$withLock_u24default$iv = $continuation.L$0$5f790d9c;
                ResultKt.throwOnFailure((Object)$result);
lbl20:
                // 2 sources

                try {
                    sent = ((Number)this.elapsed.invoke()).longValue();
                    v0 = this.lastAttempt;
                    if (v0 != null ? (0L <= (var9_9 = sent - (it = ((Number)v0).longValue())) ? var9_9 < 30000L : false) : false) ** GOTO lbl64
                    this.lastAttempt = Boxing.boxLong((long)sent);
                    try {
                        $continuation.L$0$5f790d9c = $this$withLock_u24default$iv;
                        $continuation.J$0 = sent;
                        $continuation.label = 2;
                        v1 = TimeoutKt.withTimeoutOrNull((long)3000L, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super ChristmasGiftResponse>, Object>(this, null){
                            private int label;
                            private /* synthetic */ ChristmasGiftGate this$0;
                            {
                                void var2_2;
                                void var1_1;
                                this.this$0 = var1_1;
                                super(2, (Continuation)var2_2);
                            }

                            /*
                             * WARNING - void declaration
                             * Enabled force condition propagation
                             * Lifted jumps to return sites
                             */
                            public final Object invokeSuspend(Object $result) {
                                Object object = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                switch (this.label) {
                                    case 0: {
                                        ResultKt.throwOnFailure((Object)$result);
                                        this.label = 1;
                                        Object object2 = ChristmasGiftGate.access$getLoad$p(this.this$0).invoke((Object)((Object)this));
                                        if (object2 != object) return object2;
                                        return object;
                                    }
                                    case 1: {
                                        void var1_1;
                                        ResultKt.throwOnFailure((Object)$result);
                                        Object object2 = var1_1;
                                        return object2;
                                    }
                                }
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }

                            /*
                             * WARNING - void declaration
                             */
                            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                                void var2_2;
                                return (Continuation)new /* invalid duplicate definition of identical inner class */;
                            }

                            /*
                             * WARNING - void declaration
                             */
                            private Object invoke(CoroutineScope p1, Continuation<? super ChristmasGiftResponse> p2) {
                                void var2_2;
                                void var1_1;
                                return (this.create(var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
                            }
                        }), (Continuation)$continuation);
                    }
                    catch (CancellationException error) {
                        this.lastAttempt = null;
                        throw error;
                    }
                    catch (Exception v2) {
                        $result = null;
                        ** GOTO lbl50
                    }
                }
                catch (Throwable var2_5) {
                    var1_1.unlock(null);
                    throw var2_5;
                }
                v3 = v1;
                if (v1 == var6_6) {
                    return var6_6;
                }
                ** GOTO lbl49
            }
            case 2: {
                sent = $continuation.J$0;
                $this$withLock_u24default$iv = $continuation.L$0$5f790d9c;
                {
                    ResultKt.throwOnFailure((Object)$result);
                    v3 = $result;
lbl49:
                    // 2 sources

                    $result = (ChristmasGiftResponse)v3;
                }
lbl50:
                // 2 sources

                v4 = $result;
                if (v4 == null) ** GOTO lbl64
                response = v4;
                received = ((Number)this.elapsed.invoke()).longValue();
                event = response.getEvent();
                server = var2_4.getServerTimeMs();
                if (event == null || !(StringsKt.isBlank((CharSequence)event.getId()) == false) || server <= 0L || event.getEndsAtMs() <= server) ** GOTO lbl-1000
                var17_12 = event.getEndsAtMs() - event.getStartsAtMs();
                v5 = 1L <= var17_12 ? var17_12 < 86400001L : false;
                if (v5 && event.getStartsAtMs() - event.getReminderAtMs() == 3600000L) {
                    v6 = new VerifiedWindow(event, received + (event.getReminderAtMs() - server), received + (event.getStartsAtMs() - server), sent + (var3_2.getEndsAtMs() - server));
                } else lbl-1000:
                // 2 sources

                {
                    v6 = null;
                }
                this.verified.setValue(v6);
lbl64:
                // 3 sources

                var2_4 = Unit.INSTANCE;
                $this$withLock_u24default$iv.unlock(null);
                return var2_4;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Flow<ChristmasGiftStatus> observe() {
        return FlowKt.distinctUntilChanged((Flow)FlowKt.transformLatest((Flow)((Flow)this.verified), (Function3)((Function3)new Function3<FlowCollector<? super ChristmasGiftStatus>, VerifiedWindow, Continuation<? super Unit>, Object>(this, null){
            private long J$0;
            private long J$1;
            private int label;
            private /* synthetic */ FlowCollector L$0$5f790d9c;
            private /* synthetic */ VerifiedWindow L$1$5f790d9c;
            private /* synthetic */ ChristmasGiftGate this$0;
            {
                void var2_2;
                void var1_1;
                this.this$0 = var1_1;
                super(3, (Continuation)var2_2);
            }

            /*
             * Unable to fully structure code
             * Could not resolve type clashes
             */
            public final Object invokeSuspend(Object $result) {
                var2_2 = this.L$0$5f790d9c;
                var3_3 = this.L$1$5f790d9c;
                var8_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)$result);
lbl7:
                        // 3 sources

                        while (true) {
                            now = ((Number)ChristmasGiftGate.access$getElapsed$p(this.this$0).invoke()).longValue();
                            v0 = confirmation;
                            this.L$0$5f790d9c = $this$transformLatest;
                            this.L$1$5f790d9c = confirmation;
                            this.J$0 = now;
                            this.label = 1;
                            if ($this$transformLatest.emit((Object)(v0 != null ? v0.status(now) : new ChristmasGiftStatus(null, null, 3)), (Continuation)this) == var8_4) {
                                return var8_4;
                            }
                            ** GOTO lbl20
                            break;
                        }
                    }
                    case 1: {
                        now = this.J$0;
                        ResultKt.throwOnFailure((Object)$result);
lbl20:
                        // 2 sources

                        if ((v1 = confirmation) == null) break;
                        it = v1;
                        v2 = new Long[3];
                        var6_7 /* !! */  = v2;
                        v2[0] = Boxing.boxLong((long)it.getReminder());
                        var6_7 /* !! */ [1] = Boxing.boxLong((long)it.getStart());
                        var6_7 /* !! */ [2] = Boxing.boxLong((long)it.getEnd());
                        var6_7 /* !! */  = CollectionsKt.listOf((Object[])var6_7 /* !! */ );
                        it = var6_7 /* !! */ ;
                        destination$iv$iv = new ArrayList<E>();
                        var1_1 = var1_1.iterator();
                        while (var1_1.hasNext()) {
                            element$iv$iv = var1_1.next();
                            var14_9 = ((Number)element$iv$iv).longValue();
                            if (!(var14_9 > now)) continue;
                            destination$iv$iv.add(element$iv$iv);
                        }
                        v1 = (Long)CollectionsKt.minOrNull((Iterable)((List)destination$iv$iv));
                        if (v1 == null) {
                            break;
                        }
                        next = v1;
                        this.L$0$5f790d9c = $this$transformLatest;
                        this.L$1$5f790d9c = confirmation;
                        this.J$0 = now;
                        this.J$1 = next;
                        this.label = 2;
                        if (DelayKt.delay((long)(next - now), (Continuation)((Continuation)this)) != var8_4) ** GOTO lbl7
                        return var8_4;
                    }
                    case 2: {
                        ResultKt.throwOnFailure((Object)var1_1);
                        ** continue;
                    }
                }
                return Unit.INSTANCE;
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            /*
             * WARNING - void declaration
             */
            private Object invoke(FlowCollector<? super ChristmasGiftStatus> p1, VerifiedWindow p2, Continuation<? super Unit> p3) {
                void var2_2;
                void var1_1;
                var var3_3;
                var3_3 = new /* invalid duplicate definition of identical inner class */;
                v0.L$0$5f790d9c = var1_1;
                var3_3.L$1$5f790d9c = var2_2;
                return var3_3.invokeSuspend(Unit.INSTANCE);
            }
        })));
    }

    public static final /* synthetic */ Function1 access$getLoad$p(ChristmasGiftGate $this) {
        return $this.load;
    }

    public static final /* synthetic */ Function0 access$getElapsed$p(ChristmasGiftGate $this) {
        return $this.elapsed;
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u00a2\u0006\u0004\b\b\u0010\tJ\u000e\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0005J\t\u0010\u0013\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0014\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u0015\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u0016\u001a\u00020\u0005H\u00c6\u0003J1\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u0005H\u00c6\u0001J\u0014\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001H\u00d6\u0083\u0004J\n\u0010\u001b\u001a\u00020\u001cH\u00d6\u0081\u0004J\n\u0010\u001d\u001a\u00020\u001eH\u00d6\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0007\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\r\u00a8\u0006\u001f"}, d2={"Lcom/darkdeveloper/kawaiianimes/data/ads/ChristmasGiftGate$VerifiedWindow;", "", "window", "Lcom/darkdeveloper/kawaiianimes/data/ads/ChristmasGiftWindow;", "reminder", "", "start", "end", "<init>", "(Lcom/darkdeveloper/kawaiianimes/data/ads/ChristmasGiftWindow;JJJ)V", "getWindow", "()Lcom/darkdeveloper/kawaiianimes/data/ads/ChristmasGiftWindow;", "getReminder", "()J", "getStart", "getEnd", "status", "Lcom/darkdeveloper/kawaiianimes/data/ads/ChristmasGiftStatus;", "now", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "", "KawaiiAnimesKMP:composeApp"})
    private static final class VerifiedWindow {
        private final ChristmasGiftWindow window;
        private final long reminder;
        private final long start;
        private final long end;

        /*
         * WARNING - void declaration
         */
        public VerifiedWindow(ChristmasGiftWindow window, long reminder, long start2, long end) {
            void var2_2;
            void var1_1;
            Intrinsics.checkNotNullParameter((Object)window, (String)"window");
            this.window = var1_1;
            this.reminder = var2_2;
            this.start = start2;
            this.end = end;
        }

        private ChristmasGiftWindow getWindow() {
            return this.window;
        }

        public final long getReminder() {
            return this.reminder;
        }

        public final long getStart() {
            return this.start;
        }

        public final long getEnd() {
            return this.end;
        }

        public final ChristmasGiftStatus status(long now) {
            long l = now;
            long l2 = this.start;
            boolean bl = l < this.end ? l2 <= l : false;
            if (bl) {
                return new ChristmasGiftStatus(this.window, null, 2);
            }
            l2 = this.reminder;
            boolean bl2 = l < this.start ? l2 <= l : false;
            if (bl2) {
                return new ChristmasGiftStatus(null, this.window, 1);
            }
            return new ChristmasGiftStatus(null, null, 3);
        }

        private ChristmasGiftWindow component1() {
            return this.window;
        }

        private long component2() {
            return this.reminder;
        }

        private long component3() {
            return this.start;
        }

        private long component4() {
            return this.end;
        }

        /*
         * WARNING - void declaration
         */
        private static VerifiedWindow copy(ChristmasGiftWindow window, long reminder, long start2, long end) {
            void var3_2;
            void var1_1;
            ChristmasGiftWindow christmasGiftWindow;
            Intrinsics.checkNotNullParameter((Object)window, (String)"window");
            return new VerifiedWindow(christmasGiftWindow, (long)var1_1, (long)var3_2, end);
        }

        private static /* synthetic */ VerifiedWindow copy$default$194ac9a(VerifiedWindow object, ChristmasGiftWindow christmasGiftWindow, long l, long l2, long l3, int n) {
            if ((n & 1) != 0) {
                christmasGiftWindow = ((VerifiedWindow)object).window;
            }
            if ((n & 2) != 0) {
                l = ((VerifiedWindow)object).reminder;
            }
            if ((n & 4) != 0) {
                l2 = ((VerifiedWindow)object).start;
            }
            if ((n & 8) != 0) {
                l3 = ((VerifiedWindow)object).end;
            }
            long l4 = l3;
            long l5 = l2;
            long l6 = l;
            object = christmasGiftWindow;
            Intrinsics.checkNotNullParameter((Object)object, (String)"window");
            return new VerifiedWindow((ChristmasGiftWindow)object, l6, l5, l4);
        }

        public final String toString() {
            return "VerifiedWindow(window=" + this.window + ", reminder=" + this.reminder + ", start=" + this.start + ", end=" + this.end + ")";
        }

        public final int hashCode() {
            int n = this.window.hashCode();
            n = n * 31 + Long.hashCode(this.reminder);
            n = n * 31 + Long.hashCode(this.start);
            n = n * 31 + Long.hashCode(this.end);
            return n;
        }

        public final boolean equals(Object other) {
            VerifiedWindow verifiedWindow;
            if (this == other) {
                return true;
            }
            if (!(other instanceof VerifiedWindow)) {
                return false;
            }
            verifiedWindow = verifiedWindow;
            if (!Intrinsics.areEqual((Object)this.window, (Object)verifiedWindow.window)) {
                return false;
            }
            if (this.reminder != verifiedWindow.reminder) {
                return false;
            }
            if (this.start != verifiedWindow.start) {
                return false;
            }
            return this.end == verifiedWindow.end;
        }
    }
}

