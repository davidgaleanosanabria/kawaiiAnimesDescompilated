/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.SpillingKt
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.Intrinsics
 *  kotlinx.coroutines.BuildersKt
 *  kotlinx.coroutines.CoroutineScope
 *  kotlinx.coroutines.CoroutineScopeKt
 *  kotlinx.coroutines.Job
 *  kotlinx.coroutines.TimeoutKt
 *  kotlinx.coroutines.flow.Flow
 *  kotlinx.coroutines.flow.FlowCollector
 *  kotlinx.coroutines.sync.Semaphore
 *  kotlinx.coroutines.sync.SemaphoreKt
 */
package com.darkdeveloper.kawaiianimes.data.cast;

import androidx.compose.runtime.internal.StabilityInferred;
import com.darkdeveloper.kawaiianimes.data.cast.DlnaDiscoveryScanner;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.TimeoutKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.sync.Semaphore;
import kotlinx.coroutines.sync.SemaphoreKt;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000\\\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002BS\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0012\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u0006\u0012$\u0010\t\u001a \b\u0001\u0012\u0004\u0012\u00020\b\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u00020\n\u0012\b\b\u0002\u0010\f\u001a\u00020\r\u00a2\u0006\u0004\b\u000e\u0010\u000fJ8\u0010\u0015\u001a\u00020\u00162\u0018\u0010\u0017\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00160\n2\u0016\u0010\u0018\u001a\u0012\u0012\b\u0012\u00060\u001aj\u0002`\u001b\u0012\u0004\u0012\u00020\u00160\u0019J\u0006\u0010\u001c\u001a\u00020\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001a\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R.\u0010\t\u001a \b\u0001\u0012\u0004\u0012\u00020\b\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u00020\nX\u0082\u0004\u00a2\u0006\u0004\n\u0002\u0010\u0010R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00ca\u0001\f\b\u001e\u0012\b\b\u001f\u0012\u0004\b\u0003\u0010\u0000\u00a8\u0006\u001d"}, d2={"Lcom/darkdeveloper/kawaiianimes/data/cast/DlnaDiscoveryScanner;", "T", "", "scope", "Lkotlinx/coroutines/CoroutineScope;", "locations", "Lkotlin/Function0;", "Lkotlinx/coroutines/flow/Flow;", "", "probe", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "windowMs", "", "<init>", "(Lkotlinx/coroutines/CoroutineScope;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;J)V", "Lkotlin/jvm/functions/Function2;", "generation", "Ljava/util/concurrent/atomic/AtomicLong;", "job", "Lkotlinx/coroutines/Job;", "start", "", "onDevice", "onFailure", "Lkotlin/Function1;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "stop", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=0)
public final class DlnaDiscoveryScanner<T> {
    private final CoroutineScope scope;
    private final Function0<Flow<String>> locations;
    private final Function2<String, Continuation<? super T>, Object> probe;
    private final long windowMs;
    private final AtomicLong generation;
    private Job job;
    @JvmField
    private static int $stable;

    /*
     * WARNING - void declaration
     */
    private DlnaDiscoveryScanner(CoroutineScope scope, Function0<? extends Flow<String>> locations2, Function2<? super String, ? super Continuation<? super T>, ? extends Object> probe, long windowMs) {
        void var3_3;
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)scope, (String)"scope");
        Intrinsics.checkNotNullParameter(locations2, (String)"locations");
        Intrinsics.checkNotNullParameter(probe, (String)"probe");
        this.scope = var1_1;
        this.locations = var2_2;
        this.probe = var3_3;
        this.windowMs = windowMs;
        this.generation = new AtomicLong();
    }

    public /* synthetic */ DlnaDiscoveryScanner(CoroutineScope coroutineScope, Function0 function0, Function2 function2, long l, int n) {
        this(coroutineScope, (Function0<? extends Flow<String>>)function0, function2, 10000L);
    }

    /*
     * WARNING - void declaration
     */
    public final void start(Function2<? super String, ? super T, Unit> onDevice, Function1<? super Exception, Unit> onFailure) {
        void var1_1;
        void var2_2;
        void var3_3;
        Intrinsics.checkNotNullParameter(onDevice, (String)"onDevice");
        Intrinsics.checkNotNullParameter(onFailure, (String)"onFailure");
        this.stop();
        long attempt = this.generation.get();
        this.job = BuildersKt.launch$default((CoroutineScope)this.scope, null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, (long)var3_3, (Function1<? super Exception, Unit>)var2_2, var1_1, null){
            private int label;
            private /* synthetic */ DlnaDiscoveryScanner<T> this$0;
            private /* synthetic */ long $attempt;
            private /* synthetic */ Function1<Exception, Unit> $onFailure;
            private /* synthetic */ Function2<String, T, Unit> $onDevice;
            {
                void var2_2;
                void var1_1;
                this.this$0 = var1_1;
                this.$attempt = var2_2;
                this.$onFailure = $onFailure;
                this.$onDevice = $onDevice;
                super(2, $completion);
            }

            /*
             * Unable to fully structure code
             */
            public final Object invokeSuspend(Object $result) {
                var2_3 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)$result);
                        this.label = 1;
                        v0 = TimeoutKt.withTimeoutOrNull((long)DlnaDiscoveryScanner.access$getWindowMs$p(this.this$0), (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this.this$0, this.$attempt, this.$onDevice, null){
                            private int label;
                            private /* synthetic */ DlnaDiscoveryScanner<T> this$0;
                            private /* synthetic */ long $attempt;
                            private /* synthetic */ Function2<String, T, Unit> $onDevice;
                            {
                                void var2_2;
                                void var1_1;
                                this.this$0 = var1_1;
                                this.$attempt = var2_2;
                                this.$onDevice = $onDevice;
                                super(2, $completion);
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
                                        if (CoroutineScopeKt.coroutineScope((Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this.this$0, this.$attempt, this.$onDevice, null){
                                            private Object L$1;
                                            private Object L$2;
                                            private int label;
                                            private /* synthetic */ Object L$0;
                                            private /* synthetic */ DlnaDiscoveryScanner<T> this$0;
                                            private /* synthetic */ long $attempt;
                                            private /* synthetic */ Function2<String, T, Unit> $onDevice;
                                            {
                                                void var2_2;
                                                void var1_1;
                                                this.this$0 = var1_1;
                                                this.$attempt = var2_2;
                                                this.$onDevice = $onDevice;
                                                super(2, $completion);
                                            }

                                            /*
                                             * WARNING - void declaration
                                             * Enabled force condition propagation
                                             * Lifted jumps to return sites
                                             */
                                            public final Object invokeSuspend(Object $result) {
                                                CoroutineScope coroutineScope = (CoroutineScope)this.L$0;
                                                Object object = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                                switch (this.label) {
                                                    case 0: {
                                                        void $this$coroutineScope;
                                                        void var3_4;
                                                        void var1_1;
                                                        ResultKt.throwOnFailure((Object)$result);
                                                        Set seen = new LinkedHashSet<E>();
                                                        Semaphore permits = SemaphoreKt.Semaphore$default((int)4, (int)0, (int)2, null);
                                                        this.L$0 = SpillingKt.nullOutSpilledVariable((Object)coroutineScope);
                                                        this.L$1 = SpillingKt.nullOutSpilledVariable((Object)var1_1);
                                                        this.L$2 = SpillingKt.nullOutSpilledVariable((Object)var3_4);
                                                        this.label = 1;
                                                        if (((Flow)DlnaDiscoveryScanner.access$getLocations$p(this.this$0).invoke()).collect(new FlowCollector(seen, (CoroutineScope)$this$coroutineScope, permits, this.this$0, this.$attempt, this.$onDevice){
                                                            private /* synthetic */ Set<String> $seen;
                                                            private /* synthetic */ CoroutineScope $$this$coroutineScope;
                                                            private /* synthetic */ Semaphore $permits;
                                                            private /* synthetic */ DlnaDiscoveryScanner<T> this$0;
                                                            private /* synthetic */ long $attempt;
                                                            private /* synthetic */ Function2<String, T, Unit> $onDevice;
                                                            {
                                                                void var3_3;
                                                                void var2_2;
                                                                void var1_1;
                                                                this.$seen = var1_1;
                                                                this.$$this$coroutineScope = var2_2;
                                                                this.$permits = var3_3;
                                                                this.this$0 = $receiver;
                                                                this.$attempt = $attempt;
                                                                this.$onDevice = $onDevice;
                                                            }

                                                            /*
                                                             * WARNING - void declaration
                                                             */
                                                            private Object emit$176a1fff$4563ceb0(String location) {
                                                                if (this.$seen.add(location)) {
                                                                    void var1_1;
                                                                    BuildersKt.launch$default((CoroutineScope)this.$$this$coroutineScope, null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this.$permits, this.this$0, (String)var1_1, this.$attempt, this.$onDevice, null){
                                                                        private Semaphore L$1$5f790d9c;
                                                                        private DlnaDiscoveryScanner L$2$5f790d9c;
                                                                        private Object L$3;
                                                                        private Function2 L$4$5f790d9c;
                                                                        private long J$0;
                                                                        private int label;
                                                                        private /* synthetic */ Object L$0;
                                                                        private /* synthetic */ Semaphore $permits;
                                                                        private /* synthetic */ DlnaDiscoveryScanner<T> this$0;
                                                                        private /* synthetic */ String $location;
                                                                        private /* synthetic */ long $attempt;
                                                                        private /* synthetic */ Function2<String, T, Unit> $onDevice;
                                                                        {
                                                                            void var3_3;
                                                                            void var2_2;
                                                                            void var1_1;
                                                                            this.$permits = var1_1;
                                                                            this.this$0 = var2_2;
                                                                            this.$location = var3_3;
                                                                            this.$attempt = $attempt;
                                                                            this.$onDevice = $onDevice;
                                                                            super(2, $completion);
                                                                        }

                                                                        /*
                                                                         * Unable to fully structure code
                                                                         */
                                                                        public final Object invokeSuspend(Object $result) {
                                                                            var2_3 = (CoroutineScope)this.L$0;
                                                                            var9_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                                                            switch (this.label) {
                                                                                case 0: {
                                                                                    ResultKt.throwOnFailure((Object)$result);
                                                                                    var3_5 = this.$permits;
                                                                                    var4_6 = this.this$0;
                                                                                    var5_7 = this.$location;
                                                                                    var6_8 = this.$attempt;
                                                                                    var8_9 = this.$onDevice;
                                                                                    this.L$0 = $this$launch;
                                                                                    this.L$1$5f790d9c = $this$withPermit$iv;
                                                                                    this.L$2$5f790d9c = var4_6;
                                                                                    this.L$3 = var5_7;
                                                                                    this.L$4$5f790d9c = var8_9;
                                                                                    this.J$0 = var6_8;
                                                                                    this.label = 1;
                                                                                    if ($this$withPermit$iv.acquire((Continuation)this) == var9_4) {
                                                                                        return var9_4;
                                                                                    }
                                                                                    ** GOTO lbl29
                                                                                }
                                                                                case 1: {
                                                                                    var6_8 = this.J$0;
                                                                                    var8_9 = this.L$4$5f790d9c;
                                                                                    var5_7 = (String)this.L$3;
                                                                                    var4_6 = this.L$2$5f790d9c;
                                                                                    $this$withPermit$iv = this.L$1$5f790d9c;
                                                                                    ResultKt.throwOnFailure((Object)$result);
lbl29:
                                                                                    // 3 sources

                                                                                    this.L$0 = $this$launch;
                                                                                    this.L$1$5f790d9c = $this$withPermit$iv;
                                                                                    this.L$2$5f790d9c = var4_6;
                                                                                    this.L$3 = var5_7;
                                                                                    this.L$4$5f790d9c = var8_9;
                                                                                    this.J$0 = var6_8;
                                                                                    this.label = 2;
                                                                                    v0 = DlnaDiscoveryScanner.access$getProbe$p(var4_6).invoke((Object)var5_7, (Object)this);
                                                                                    ** if (v0 != var9_4) goto lbl39
lbl38:
                                                                                    // 1 sources

                                                                                    return var9_4;
lbl39:
                                                                                    // 1 sources

                                                                                    ** GOTO lbl49
                                                                                }
                                                                                case 2: {
                                                                                    var6_8 = this.J$0;
                                                                                    var8_9 = this.L$4$5f790d9c;
                                                                                    var5_7 = (String)this.L$3;
                                                                                    var4_6 = this.L$2$5f790d9c;
                                                                                    $this$withPermit$iv = this.L$1$5f790d9c;
                                                                                    try {
                                                                                        ResultKt.throwOnFailure((Object)$result);
                                                                                        v0 = result;
lbl49:
                                                                                        // 2 sources

                                                                                        result = v0;
                                                                                        CoroutineScopeKt.ensureActive((CoroutineScope)var2_3);
                                                                                        if (result != null && DlnaDiscoveryScanner.access$getGeneration$p(var4_6).get() == var6_8) {
                                                                                            var8_9.invoke((Object)var5_7, (Object)var1_1);
                                                                                        }
                                                                                    }
                                                                                    catch (Throwable var1_2) {
                                                                                        var3_5.release();
                                                                                        throw var1_2;
                                                                                    }
                                                                                    $this$withPermit$iv.release();
                                                                                    return Unit.INSTANCE;
                                                                                }
                                                                            }
                                                                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                                                        }

                                                                        /*
                                                                         * WARNING - void declaration
                                                                         */
                                                                        public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                                                                            void var1_1;
                                                                            start.1 var2_2;
                                                                            var2_2 = new /* invalid duplicate definition of identical inner class */;
                                                                            v0.L$0 = var1_1;
                                                                            return (Continuation)var2_2;
                                                                        }

                                                                        /*
                                                                         * WARNING - void declaration
                                                                         */
                                                                        private Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                                                                            void var2_2;
                                                                            void var1_1;
                                                                            return (this.create(var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
                                                                        }
                                                                    }), (int)3, null);
                                                                }
                                                                return Unit.INSTANCE;
                                                            }
                                                        }, (Continuation)this) != object) return Unit.INSTANCE;
                                                        return object;
                                                    }
                                                    case 1: {
                                                        void var1_1;
                                                        Semaphore cfr_ignored_0 = (Semaphore)this.L$2;
                                                        Set cfr_ignored_1 = (Set)this.L$1;
                                                        ResultKt.throwOnFailure((Object)var1_1);
                                                        return Unit.INSTANCE;
                                                    }
                                                }
                                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                            }

                                            /*
                                             * WARNING - void declaration
                                             */
                                            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                                                void var1_1;
                                                start.1 var2_2;
                                                var2_2 = new /* invalid duplicate definition of identical inner class */;
                                                v0.L$0 = var1_1;
                                                return (Continuation)var2_2;
                                            }

                                            /*
                                             * WARNING - void declaration
                                             */
                                            private Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                                                void var2_2;
                                                void var1_1;
                                                return (this.create(var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
                                            }
                                        }), (Continuation)((Continuation)this)) != object) return Unit.INSTANCE;
                                        return object;
                                    }
                                    case 1: {
                                        void var1_1;
                                        ResultKt.throwOnFailure((Object)var1_1);
                                        return Unit.INSTANCE;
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
                            private Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                                void var2_2;
                                void var1_1;
                                return (this.create(var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
                            }
                        }), (Continuation)((Continuation)this));
                        ** if (v0 != var2_3) goto lbl10
lbl9:
                        // 1 sources

                        return var2_3;
lbl10:
                        // 1 sources

                        ** GOTO lbl15
                    }
                    case 1: {
                        try {
                            ResultKt.throwOnFailure((Object)$result);
                            v0 = $result;
lbl15:
                            // 2 sources

                            (Unit)v0;
                        }
                        catch (CancellationException v1) {
                            $result = v1;
                            throw v1;
                        }
                        catch (Exception e) {
                            if (DlnaDiscoveryScanner.access$getGeneration$p(this.this$0).get() != this.$attempt) ** GOTO lbl25
                            this.$onFailure.invoke((Object)var1_2);
                        }
lbl25:
                        // 3 sources

                        return Unit.INSTANCE;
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
            private Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                void var2_2;
                void var1_1;
                return (this.create(var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
            }
        }), (int)3, null);
    }

    public final void stop() {
        this.generation.incrementAndGet();
        Job job2 = this.job;
        if (job2 != null) {
            Job.cancel$default((Job)job2, null, (int)1, null);
        }
        this.job = null;
    }

    public static final /* synthetic */ long access$getWindowMs$p(DlnaDiscoveryScanner $this) {
        return $this.windowMs;
    }

    public static final /* synthetic */ Function0 access$getLocations$p(DlnaDiscoveryScanner $this) {
        return $this.locations;
    }

    public static final /* synthetic */ Function2 access$getProbe$p(DlnaDiscoveryScanner $this) {
        return $this.probe;
    }

    public static final /* synthetic */ AtomicLong access$getGeneration$p(DlnaDiscoveryScanner $this) {
        return $this.generation;
    }
}

