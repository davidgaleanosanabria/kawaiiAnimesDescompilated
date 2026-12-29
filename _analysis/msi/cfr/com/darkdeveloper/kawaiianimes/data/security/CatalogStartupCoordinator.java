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
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.Boxing
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.coroutines.jvm.internal.SpillingKt
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.Reflection
 *  kotlin.ranges.RangesKt
 *  kotlinx.coroutines.BuildersKt
 *  kotlinx.coroutines.CoroutineScope
 *  kotlinx.coroutines.Job
 *  kotlinx.coroutines.TimeoutCancellationException
 *  kotlinx.coroutines.TimeoutKt
 *  kotlinx.coroutines.channels.Channel
 *  kotlinx.coroutines.channels.ChannelKt
 *  kotlinx.coroutines.flow.Flow
 *  kotlinx.coroutines.flow.FlowCollector
 *  kotlinx.coroutines.flow.FlowKt
 *  kotlinx.coroutines.flow.MutableStateFlow
 *  kotlinx.coroutines.flow.StateFlow
 *  kotlinx.coroutines.flow.StateFlowKt
 */
package com.darkdeveloper.kawaiianimes.data.security;

import androidx.compose.runtime.internal.StabilityInferred;
import co.touchlab.kermit.BaseLogger;
import co.touchlab.kermit.Logger;
import co.touchlab.kermit.Severity;
import com.darkdeveloper.kawaiianimes.data.security.CatalogPreparationException;
import com.darkdeveloper.kawaiianimes.data.security.CatalogRequestSecurity;
import com.darkdeveloper.kawaiianimes.data.security.CatalogStartupCoordinator;
import com.darkdeveloper.kawaiianimes.data.security.CatalogStartupCoordinator$start$1$connectionObserver$1$invokeSuspend$;
import com.darkdeveloper.kawaiianimes.data.security.CatalogStartupDecision;
import com.darkdeveloper.kawaiianimes.data.security.CatalogStartupState;
import com.darkdeveloper.kawaiianimes.di.ApplicationScope;
import com.darkdeveloper.kawaiianimes.domain.service.NetworkMonitor;
import com.darkdeveloper.kawaiianimes.domain.service.NetworkState;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.TimeoutCancellationException;
import kotlinx.coroutines.TimeoutKt;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u00a2\u0006\u0004\b\n\u0010\u000bJ\u0006\u0010\u001a\u001a\u00020\u0017J\u0006\u0010\u001b\u001a\u00020\u0017R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u0012\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0019X\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00ca\u0001\f\b\u001d\u0012\b\b\u001e\u0012\u0004\b\u0003\u0010\u0000\u00a8\u0006\u001c"}, d2={"Lcom/darkdeveloper/kawaiianimes/data/security/CatalogStartupCoordinator;", "", "security", "Lcom/darkdeveloper/kawaiianimes/data/security/CatalogRequestSecurity;", "applicationScope", "Lcom/darkdeveloper/kawaiianimes/di/ApplicationScope;", "network", "Lcom/darkdeveloper/kawaiianimes/domain/service/NetworkMonitor;", "baseUrl", "", "<init>", "(Lcom/darkdeveloper/kawaiianimes/data/security/CatalogRequestSecurity;Lcom/darkdeveloper/kawaiianimes/di/ApplicationScope;Lcom/darkdeveloper/kawaiianimes/domain/service/NetworkMonitor;Ljava/lang/String;)V", "log", "Lco/touchlab/kermit/Logger;", "mutableState", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/darkdeveloper/kawaiianimes/data/security/CatalogStartupState;", "state", "Lkotlinx/coroutines/flow/StateFlow;", "getState", "()Lkotlinx/coroutines/flow/StateFlow;", "retrySignal", "Lkotlinx/coroutines/channels/Channel;", "", "worker", "Lkotlinx/coroutines/Job;", "start", "retry", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=0)
public final class CatalogStartupCoordinator {
    private final CatalogRequestSecurity security;
    private final ApplicationScope applicationScope;
    private final NetworkMonitor network;
    private final String baseUrl;
    private final Logger log;
    private final MutableStateFlow<CatalogStartupState> mutableState;
    private final StateFlow<CatalogStartupState> state;
    private final Channel<Unit> retrySignal;
    private Job worker;
    @JvmField
    public static final int $stable = 8;

    /*
     * WARNING - void declaration
     */
    public CatalogStartupCoordinator(CatalogRequestSecurity security, ApplicationScope applicationScope, NetworkMonitor network, String baseUrl) {
        void var3_3;
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)security, (String)"security");
        Intrinsics.checkNotNullParameter((Object)applicationScope, (String)"applicationScope");
        Intrinsics.checkNotNullParameter((Object)network, (String)"network");
        Intrinsics.checkNotNullParameter((Object)baseUrl, (String)"baseUrl");
        this.security = var1_1;
        this.applicationScope = var2_2;
        this.network = var3_3;
        this.baseUrl = baseUrl;
        this.log = Logger.Companion.withTag("CatalogStartup");
        this.mutableState = StateFlowKt.MutableStateFlow((Object)(this.security.requiresStartupPreparation() ? (CatalogStartupState)CatalogStartupState.Preparing.INSTANCE : (CatalogStartupState)new CatalogStartupState.Ready(CatalogStartupDecision.Verified)));
        this.state = FlowKt.asStateFlow(this.mutableState);
        this.retrySignal = ChannelKt.Channel$default((int)-1, null, null, (int)6, null);
    }

    public final StateFlow<CatalogStartupState> getState() {
        return this.state;
    }

    public final void start() {
        block4: {
            block3: {
                if (this.mutableState.getValue() instanceof CatalogStartupState.Ready) break block3;
                Job job2 = this.worker;
                boolean bl = job2 != null ? job2.isActive() : false;
                if (!bl) break block4;
            }
            return;
        }
        this.network.startMonitoring();
        this.worker = BuildersKt.launch$default((CoroutineScope)this.applicationScope, null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, null){
            private Job L$1$5f790d9c;
            private int I$0;
            private boolean Z$0;
            private long J$0;
            private int label;
            private /* synthetic */ Object L$0;
            private /* synthetic */ CatalogStartupCoordinator this$0;
            {
                void var2_2;
                void var1_1;
                this.this$0 = var1_1;
                super(2, (Continuation)var2_2);
            }

            /*
             * Unable to fully structure code
             */
            public final Object invokeSuspend(Object $result) {
                block19: {
                    var2_2 = (CoroutineScope)this.L$0;
                    var9_3 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    block5 : switch (this.label) {
                        case 0: {
                            ResultKt.throwOnFailure((Object)$result);
                            connectionObserver = BuildersKt.launch$default((CoroutineScope)$this$launch, null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this.this$0, null){
                                private int label;
                                private /* synthetic */ CatalogStartupCoordinator this$0;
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
                                            void var1_1;
                                            ResultKt.throwOnFailure((Object)$result);
                                            Flow $this$unsafeTransform$iv$iv = (Flow)CatalogStartupCoordinator.access$getNetwork$p(this.this$0).getState();
                                            this.label = 1;
                                            if (FlowKt.drop((Flow)FlowKt.distinctUntilChanged((Flow)((Flow)new Flow<Boolean>((Flow)var1_1){
                                                private /* synthetic */ Flow $this_unsafeTransform$inlined;
                                                {
                                                    this.$this_unsafeTransform$inlined = flow;
                                                }

                                                /*
                                                 * Unable to fully structure code
                                                 * Could not resolve type clashes
                                                 */
                                                public final Object collect(FlowCollector collector, Continuation $completion) {
                                                    if (!($completion instanceof start$1$connectionObserver$1$invokeSuspend$$inlined$map$1$1)) ** GOTO lbl-1000
                                                    var3_3 = $completion;
                                                    if ((var3_3.label & -2147483648) != 0) {
                                                        var3_3.label -= -2147483648;
                                                    } else lbl-1000:
                                                    // 2 sources

                                                    {
                                                        $continuation = new ContinuationImpl(this, $completion){
                                                            /* synthetic */ Object result;
                                                            int label;
                                                            private /* synthetic */ start$1$connectionObserver$1$invokeSuspend$$inlined$map$1 this$0;
                                                            Object L$0;
                                                            Object L$1;
                                                            Object L$2;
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
                                                                return this.this$0.collect(null, (Continuation)this);
                                                            }
                                                        };
                                                    }
                                                    $result /* !! */  = $continuation.result;
                                                    var4_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                                    switch ($continuation.label) {
                                                        case 0: {
                                                            ResultKt.throwOnFailure((Object)$result /* !! */ );
                                                            $result /* !! */  = $continuation;
                                                            $this$unsafeTransform_u24lambda_u240 = collector;
                                                            $continuation.L$0 = SpillingKt.nullOutSpilledVariable((Object)var1_1);
                                                            $continuation.L$1 = SpillingKt.nullOutSpilledVariable((Object)var2_2);
                                                            $continuation.L$2 = SpillingKt.nullOutSpilledVariable((Object)$this$unsafeTransform_u24lambda_u240);
                                                            $continuation.label = 1;
                                                            if (this.$this_unsafeTransform$inlined.collect(new FlowCollector($this$unsafeTransform_u24lambda_u240){
                                                                private /* synthetic */ FlowCollector $this_unsafeFlow;
                                                                {
                                                                    void var1_1;
                                                                    this.$this_unsafeFlow = var1_1;
                                                                }

                                                                /*
                                                                 * Unable to fully structure code
                                                                 * Could not resolve type clashes
                                                                 */
                                                                public final Object emit(Object value, Continuation $completion) {
                                                                    if (!($completion instanceof start$1$connectionObserver$1$invokeSuspend$$inlined$map$1$2$1)) ** GOTO lbl-1000
                                                                    var3_3 = $completion;
                                                                    if ((var3_3.label & -2147483648) != 0) {
                                                                        var3_3.label -= -2147483648;
                                                                    } else lbl-1000:
                                                                    // 2 sources

                                                                    {
                                                                        $continuation = new ContinuationImpl(this, $completion){
                                                                            Object L$0;
                                                                            /* synthetic */ Object result;
                                                                            int label;
                                                                            Object L$1;
                                                                            Object L$2;
                                                                            Object L$3;
                                                                            private Object L$4;
                                                                            private int I$0;
                                                                            private /* synthetic */ start$1$connectionObserver$1$invokeSuspend$$inlined$map$1$2 this$0;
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
                                                                                return this.this$0.emit(null, (Continuation)this);
                                                                            }
                                                                        };
                                                                    }
                                                                    $result /* !! */  = $continuation.result;
                                                                    var4_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                                                    switch ($continuation.label) {
                                                                        case 0: {
                                                                            ResultKt.throwOnFailure((Object)$result /* !! */ );
                                                                            $result /* !! */  = $continuation;
                                                                            var5_5 = value;
                                                                            var7_7 = $this$map_u24lambda_u240 = this.$this_unsafeFlow;
                                                                            (Continuation)$continuation;
                                                                            var8_8 = (NetworkState)value;
                                                                            $continuation.L$0 = SpillingKt.nullOutSpilledVariable((Object)var1_1);
                                                                            $continuation.L$1 = SpillingKt.nullOutSpilledVariable((Object)var2_2);
                                                                            $continuation.L$2 = SpillingKt.nullOutSpilledVariable((Object)value);
                                                                            $continuation.L$3 = SpillingKt.nullOutSpilledVariable((Object)$this$map_u24lambda_u240);
                                                                            $continuation.label = 1;
                                                                            if (var7_7.emit((Object)Boxing.boxBoolean((boolean)var8_8.isAvailable()), (Continuation)$continuation) == var4_4) {
                                                                                return var4_4;
                                                                            }
                                                                            ** GOTO lbl36
                                                                        }
                                                                        case 1: {
                                                                            (FlowCollector)$continuation.L$3;
                                                                            $continuation.L$2;
                                                                            $continuation.L$1;
                                                                            var3_3.L$0;
                                                                            ResultKt.throwOnFailure((Object)var2_2);
lbl36:
                                                                            // 2 sources

                                                                            return Unit.INSTANCE;
                                                                        }
                                                                    }
                                                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                                                }
                                                            }, (Continuation)$continuation) == var4_4) {
                                                                return var4_4;
                                                            }
                                                            ** GOTO lbl29
                                                        }
                                                        case 1: {
                                                            (FlowCollector)$continuation.L$2;
                                                            $continuation.L$1;
                                                            (FlowCollector)var3_3.L$0;
                                                            ResultKt.throwOnFailure((Object)var2_2);
lbl29:
                                                            // 2 sources

                                                            return Unit.INSTANCE;
                                                        }
                                                    }
                                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                                }
                                            })), (int)1).collect(new FlowCollector(this.this$0){
                                                private /* synthetic */ CatalogStartupCoordinator this$0;
                                                {
                                                    void var1_1;
                                                    this.this$0 = var1_1;
                                                }

                                                private Object emit$6d3773ff$7191fab0(boolean online) {
                                                    if (online && CatalogStartupCoordinator.access$getMutableState$p(this.this$0).getValue() instanceof CatalogStartupState.Retry) {
                                                        CatalogStartupCoordinator.access$getRetrySignal$p(this.this$0).trySend-JP2dKIU((Object)Unit.INSTANCE);
                                                    }
                                                    return Unit.INSTANCE;
                                                }
                                            }, (Continuation)this) != object) return Unit.INSTANCE;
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
                            }), (int)3, null);
                            failures = 0;
lbl8:
                            // 3 sources

                            while (true) {
                                if (CatalogStartupCoordinator.access$getMutableState$p(this.this$0).getValue() instanceof CatalogStartupState.Ready) break block5;
                                it = (NetworkState)CatalogStartupCoordinator.access$getNetwork$p(this.this$0).getState().getValue();
                                offline = it.isDetermined() != false && it.isAvailable() == false;
                                CatalogStartupCoordinator.access$getMutableState$p(this.this$0).setValue((Object)CatalogStartupState.Preparing.INSTANCE);
                                this.L$0 = SpillingKt.nullOutSpilledVariable((Object)$this$launch);
                                this.L$1$5f790d9c = connectionObserver;
                                this.I$0 = failures;
                                this.Z$0 = offline;
                                this.label = 1;
                                v0 = TimeoutKt.withTimeout((long)45000L, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super CatalogStartupDecision>, Object>(this.this$0, offline != false, null){
                                    private int label;
                                    private /* synthetic */ CatalogStartupCoordinator this$0;
                                    private /* synthetic */ boolean $offline;
                                    {
                                        void var3_3;
                                        void var2_2;
                                        void var1_1;
                                        this.this$0 = var1_1;
                                        this.$offline = var2_2;
                                        super(2, (Continuation)var3_3);
                                    }

                                    /*
                                     * Unable to fully structure code
                                     */
                                    public final Object invokeSuspend(Object $result) {
                                        var2_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                        switch (this.label) {
                                            case 0: {
                                                ResultKt.throwOnFailure((Object)$result);
                                                this.label = 1;
                                                v0 = CatalogStartupCoordinator.access$getSecurity$p(this.this$0).restoreStartup(CatalogStartupCoordinator.access$getBaseUrl$p(this.this$0), (Continuation<? super CatalogStartupDecision>)((Continuation)this));
                                                if (v0 == var2_2) {
                                                    return var2_2;
                                                }
                                                ** GOTO lbl13
                                            }
                                            case 1: {
                                                ResultKt.throwOnFailure((Object)$result);
                                                v0 = $result;
lbl13:
                                                // 2 sources

                                                if ((v1 = (CatalogStartupDecision)v0) != null) ** GOTO lbl25
                                                if (this.$offline) {
                                                    return null;
                                                }
                                                this.label = 2;
                                                v2 = CatalogStartupCoordinator.access$getSecurity$p(this.this$0).prepareStartup(CatalogStartupCoordinator.access$getBaseUrl$p(this.this$0), (Continuation<? super CatalogStartupDecision>)((Continuation)this));
                                                if (v2 == var2_2) {
                                                    return var2_2;
                                                }
                                                ** GOTO lbl24
                                            }
                                            case 2: {
                                                ResultKt.throwOnFailure((Object)$result);
                                                v2 = var1_1;
lbl24:
                                                // 2 sources

                                                v1 = (CatalogStartupDecision)v2;
lbl25:
                                                // 2 sources

                                                return v1;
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
                                    private Object invoke(CoroutineScope p1, Continuation<? super CatalogStartupDecision> p2) {
                                        void var2_2;
                                        void var1_1;
                                        return (this.create(var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
                                    }
                                }), (Continuation)((Continuation)this));
                                ** if (v0 != var9_3) goto lbl23
lbl22:
                                // 1 sources

                                return var9_3;
lbl23:
                                // 1 sources

                                ** GOTO lbl32
                                break;
                            }
                        }
                        case 1: {
                            offline = this.Z$0;
                            failures = this.I$0;
                            connectionObserver = this.L$1$5f790d9c;
                            ResultKt.throwOnFailure((Object)$result);
                            v0 = $result;
lbl32:
                            // 2 sources

                            if ((decision = (CatalogStartupDecision)v0) != null) {
                                CatalogStartupCoordinator.access$getMutableState$p(this.this$0).setValue((Object)new CatalogStartupState.Ready(decision));
                                $this$iv = CatalogStartupCoordinator.access$getLog$p(this.this$0);
                                $this$iv.getTag();
                                $result = (BaseLogger)$this$iv;
                                severity$iv$iv = Severity.Info;
                                this_$iv$iv.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv);
                                break;
                            }
                            CatalogStartupCoordinator.access$getMutableState$p(this.this$0).setValue((Object)new CatalogStartupState.Retry(true, null, 2));
                            {
                                catch (CancellationException v1) {
                                    e = v1;
                                    if (!(v1 instanceof TimeoutCancellationException)) {
                                        throw e;
                                    }
                                    CatalogStartupCoordinator.access$getMutableState$p(this.this$0).setValue((Object)new CatalogStartupState.Retry(offline != false, CatalogStartupCoordinator.access$getSecurity$p(this.this$0).startupDiagnosticCode()));
                                    ** GOTO lbl67
                                }
                                catch (Exception v2) {
                                    e = v2;
                                    v3 = v2 instanceof CatalogPreparationException != false ? (CatalogPreparationException)e : null;
                                    code = v3 != null ? v3.getDiagnosticCode() : null;
                                    $this$iv = CatalogStartupCoordinator.access$getLog$p(this.this$0);
                                    $this$iv.getTag();
                                    severity$iv$iv = (BaseLogger)$this$iv;
                                    severity$iv$iv = Severity.Warn;
                                    if (this_$iv$iv.getConfig().getMinSeverity().compareTo((Enum)var1_1) <= 0) {
                                        v4 = Reflection.getOrCreateKotlinClass(e.getClass()).getSimpleName();
                                        v5 = code;
                                        if (v5 == null) {
                                            v5 = "P00";
                                        }
                                        "Preparaci\u00f3n pendiente: " + v4 + "; c\u00f3digo=" + v5;
                                    }
                                    CatalogStartupCoordinator.access$getMutableState$p(this.this$0).setValue((Object)new CatalogStartupState.Retry(false, code));
                                }
                            }
lbl67:
                            // 3 sources

                            retryDelay = RangesKt.coerceAtMost((long)(30000L * (1L << RangesKt.coerceAtMost((int)failures, (int)4))), (long)300000L);
                            failures = RangesKt.coerceAtMost((int)(failures + 1), (int)5);
                            this.L$0 = SpillingKt.nullOutSpilledVariable((Object)$this$launch);
                            this.L$1$5f790d9c = connectionObserver;
                            this.I$0 = failures;
                            this.Z$0 = offline;
                            this.J$0 = retryDelay;
                            this.label = 2;
                            if (TimeoutKt.withTimeoutOrNull((long)retryDelay, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this.this$0, null){
                                private int label;
                                private /* synthetic */ CatalogStartupCoordinator this$0;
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
                                            if (CatalogStartupCoordinator.access$getRetrySignal$p(this.this$0).receive((Continuation)this) != object) return Unit.INSTANCE;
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
                            }), (Continuation)((Continuation)this)) != var9_3) ** GOTO lbl8
                            return var9_3;
                        }
                        case 2: {
                            failures = this.I$0;
                            connectionObserver = this.L$1$5f790d9c;
                            ResultKt.throwOnFailure((Object)var1_1);
                            ** continue;
                        }
                    }
                    break block19;
                    catch (Throwable var5_7) {
                        Job.cancel$default((Job)var3_4, null, (int)1, null);
                        throw var5_7;
                    }
                }
                Job.cancel$default((Job)connectionObserver, null, (int)1, null);
                return Unit.INSTANCE;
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

    public final void retry() {
        this.retrySignal.trySend-JP2dKIU((Object)Unit.INSTANCE);
    }

    public static final /* synthetic */ NetworkMonitor access$getNetwork$p(CatalogStartupCoordinator $this) {
        return $this.network;
    }

    public static final /* synthetic */ MutableStateFlow access$getMutableState$p(CatalogStartupCoordinator $this) {
        return $this.mutableState;
    }

    public static final /* synthetic */ Channel access$getRetrySignal$p(CatalogStartupCoordinator $this) {
        return $this.retrySignal;
    }

    public static final /* synthetic */ CatalogRequestSecurity access$getSecurity$p(CatalogStartupCoordinator $this) {
        return $this.security;
    }

    public static final /* synthetic */ String access$getBaseUrl$p(CatalogStartupCoordinator $this) {
        return $this.baseUrl;
    }

    public static final /* synthetic */ Logger access$getLog$p(CatalogStartupCoordinator $this) {
        return $this.log;
    }
}

