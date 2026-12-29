/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  androidx.lifecycle.ViewModel
 *  androidx.lifecycle.ViewModelKt
 *  co.touchlab.kermit.BaseLogger
 *  co.touchlab.kermit.Logger
 *  co.touchlab.kermit.Severity
 *  kotlin.Metadata
 *  kotlin.Result
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.SpillingKt
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.CallableReference
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlinx.coroutines.BuildersKt
 *  kotlinx.coroutines.CoroutineScope
 *  kotlinx.coroutines.flow.FlowKt
 *  kotlinx.coroutines.flow.MutableStateFlow
 *  kotlinx.coroutines.flow.StateFlow
 *  kotlinx.coroutines.flow.StateFlowKt
 */
package com.darkdeveloper.kawaiianimes.ui.debug;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import co.touchlab.kermit.BaseLogger;
import co.touchlab.kermit.Logger;
import co.touchlab.kermit.Severity;
import com.darkdeveloper.kawaiianimes.data.local.DriverFactory_desktopKt;
import com.darkdeveloper.kawaiianimes.domain.usecase.sync.BulkSyncUseCase;
import com.darkdeveloper.kawaiianimes.ui.debug.DebugSyncState;
import com.darkdeveloper.kawaiianimes.ui.debug.DebugSyncViewModel;
import java.lang.invoke.LambdaMetafactory;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u000f\u001a\u00020\u0010H\u0014J\u0006\u0010\u0011\u001a\u00020\u0010J\u0010\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0014H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\f\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e\u00ca\u0001\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\u0003\u0010\u0000\u00a8\u0006\u0015"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/debug/DebugSyncViewModel;", "Landroidx/lifecycle/ViewModel;", "bulkSync", "Lcom/darkdeveloper/kawaiianimes/domain/usecase/sync/BulkSyncUseCase;", "<init>", "(Lcom/darkdeveloper/kawaiianimes/domain/usecase/sync/BulkSyncUseCase;)V", "log", "Lco/touchlab/kermit/Logger;", "_state", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/darkdeveloper/kawaiianimes/ui/debug/DebugSyncState;", "state", "Lkotlinx/coroutines/flow/StateFlow;", "getState", "()Lkotlinx/coroutines/flow/StateFlow;", "onCleared", "", "startSync", "appendLog", "line", "", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=0)
@SourceDebugExtension(value={"SMAP\nDebugSyncViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DebugSyncViewModel.kt\ncom/darkdeveloper/kawaiianimes/ui/debug/DebugSyncViewModel\n+ 2 Logger.kt\nco/touchlab/kermit/Logger\n+ 3 BaseLogger.kt\nco/touchlab/kermit/BaseLogger\n+ 4 StateFlow.kt\nkotlinx/coroutines/flow/StateFlowKt\n*L\n1#1,81:1\n102#2,2:82\n104#2:93\n102#2,2:94\n104#2:105\n31#3,9:84\n31#3,9:96\n230#4,5:106\n230#4,5:111\n*S KotlinDebug\n*F\n+ 1 DebugSyncViewModel.kt\ncom/darkdeveloper/kawaiianimes/ui/debug/DebugSyncViewModel\n*L\n31#1:82,2\n31#1:93\n36#1:94,2\n36#1:105\n31#1:84,9\n36#1:96,9\n42#1:106,5\n72#1:111,5\n*E\n"})
public final class DebugSyncViewModel
extends ViewModel {
    private final BulkSyncUseCase bulkSync;
    private final Logger log;
    private final MutableStateFlow<DebugSyncState> _state;
    private final StateFlow<DebugSyncState> state;
    @JvmField
    public static final int $stable = 8;

    /*
     * WARNING - void declaration
     */
    public DebugSyncViewModel(BulkSyncUseCase bulkSync) {
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)bulkSync, (String)"bulkSync");
        this.bulkSync = bulkSync;
        this.log = Logger.Companion.withTag("DebugSyncVM");
        this._state = StateFlowKt.MutableStateFlow((Object)new DebugSyncState(false, null, null, 7));
        this.state = FlowKt.asStateFlow(this._state);
        Logger $this$iv = this.log;
        $this$iv.getTag();
        $this$iv = (BaseLogger)$this$iv;
        Severity severity$iv$iv = Severity.Info;
        var1_1.getConfig().getMinSeverity().compareTo((Enum)var2_2);
    }

    public final StateFlow<DebugSyncState> getState() {
        return this.state;
    }

    /*
     * WARNING - void declaration
     */
    protected final void onCleared() {
        void var2_2;
        void var1_1;
        super.onCleared();
        Logger $this$iv = this.log;
        $this$iv.getTag();
        $this$iv = (BaseLogger)$this$iv;
        Severity severity$iv$iv = Severity.Info;
        var1_1.getConfig().getMinSeverity().compareTo((Enum)var2_2);
    }

    /*
     * WARNING - void declaration
     */
    public final void startSync() {
        void var3_3;
        void var2_2;
        if (((DebugSyncState)this._state.getValue()).isSyncing()) {
            return;
        }
        MutableStateFlow<DebugSyncState> $this$update$iv = this._state;
        do {
            Object prevValue$iv = $this$update$iv.getValue();
            DebugSyncState cfr_ignored_0 = (DebugSyncState)prevValue$iv;
            DebugSyncState nextValue$iv = DebugSyncState.copy(true, null, "Iniciando BulkSync...\n");
        } while (!$this$update$iv.compareAndSet((Object)var2_2, (Object)var3_3));
        BuildersKt.launch$default((CoroutineScope)ViewModelKt.getViewModelScope((ViewModel)this), null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, null){
            private Object L$1;
            private DebugSyncViewModel L$2$5f790d9c;
            private Object L$3;
            private Object L$4;
            private int label;
            private /* synthetic */ Object L$0;
            private /* synthetic */ DebugSyncViewModel this$0;
            {
                void var2_2;
                void var1_1;
                this.this$0 = var1_1;
                super(2, (Continuation)var2_2);
            }

            /*
             * Unable to fully structure code
             * Could not resolve type clashes
             */
            public final Object invokeSuspend(Object $result) {
                var2_3 = (CoroutineScope)this.L$0;
                var7_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)$result);
                        DebugSyncViewModel.access$appendLog(this.this$0, "Llamando a la API (Nuevo m\u00e9todo de Cursores por Tabla)...");
                        this.L$0 = $this$launch;
                        this.label = 1;
                        v0 = DebugSyncViewModel.access$getBulkSync$p(this.this$0).invoke-gIAlu-s((Function1<? super String, Unit>)(Function1)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, invokeSuspend$lambda$0(com.darkdeveloper.kawaiianimes.ui.debug.DebugSyncViewModel java.lang.String ), (Ljava/lang/String;)Lkotlin/Unit;)((DebugSyncViewModel)this.this$0), (Continuation<? super Result<Unit>>)((Continuation)this));
                        if (v0 == var7_4) {
                            return var7_4;
                        }
                        ** GOTO lbl16
                    }
                    case 1: {
                        ResultKt.throwOnFailure((Object)$result);
                        v0 = ((Result)$result).unbox-impl();
lbl16:
                        // 2 sources

                        var3_5 = v0;
                        var4_6 = this.this$0;
                        if (!Result.isSuccess-impl((Object)var3_5)) ** GOTO lbl73
                        it = (Unit)var3_5;
                        DebugSyncViewModel.access$appendLog(var4_6, "\u2705 BulkSync completado exitosamente");
                        var5_7 = $this$launch;
                        $this$invokeSuspend_u24lambda_u241_u240 = var5_7;
                        this.L$0 = SpillingKt.nullOutSpilledVariable((Object)$this$launch);
                        this.L$1 = var3_5;
                        this.L$2$5f790d9c = var4_6;
                        this.L$3 = SpillingKt.nullOutSpilledVariable((Object)it);
                        this.L$4 = SpillingKt.nullOutSpilledVariable((Object)$this$invokeSuspend_u24lambda_u241_u240);
                        this.label = 2;
                        v1 /* !! */  = DriverFactory_desktopKt.publishPrepopulatedDatabase((Function1<? super String, Unit>)((Function1)new Function1<String, Unit>(var4_6){
                            {
                                super(1, (Object)var1_1, DebugSyncViewModel.class, "appendLog", "appendLog(Ljava/lang/String;)V", 0);
                                void var1_1;
                            }

                            /*
                             * WARNING - void declaration
                             */
                            private void invoke(String p0) {
                                void var1_1;
                                Intrinsics.checkNotNullParameter((Object)p0, (String)"p0");
                                DebugSyncViewModel.access$appendLog((DebugSyncViewModel)((Object)((CallableReference)this).receiver), (String)var1_1);
                            }
                        }), (Continuation<? super List<String>>)this);
                        ** if (v1 /* !! */  != var7_4) goto lbl34
lbl33:
                        // 1 sources

                        return var7_4;
lbl34:
                        // 1 sources

                        ** GOTO lbl45
                    }
                    case 2: {
                        (CoroutineScope)this.L$4;
                        (Unit)this.L$3;
                        var4_6 = this.L$2$5f790d9c;
                        var3_5 = this.L$1;
                        try {
                            ResultKt.throwOnFailure((Object)it);
                            v1 /* !! */  = it;
lbl45:
                            // 2 sources

                            $this$invokeSuspend_u24lambda_u241_u240 = Result.constructor-impl((Object)((List)v1 /* !! */ ));
                        }
                        catch (Throwable it) {
                            $this$invokeSuspend_u24lambda_u241_u240 = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)it));
                        }
                        var5_7 = $this$invokeSuspend_u24lambda_u241_u240;
                        if (Result.isSuccess-impl((Object)var5_7)) {
                            destinations = (List)var5_7;
                            if (destinations.isEmpty()) {
                                DebugSyncViewModel.access$appendLog(var4_6, "La DB local ahora tiene los datos del servidor.");
                            } else {
                                DebugSyncViewModel.access$appendLog(var4_6, "\u2705 DB V5 validada y publicada en " + destinations.size() + " ubicaciones:");
                                $this$launch = (Iterable)destinations;
                                for (Object destinations : $this$launch) {
                                    it = (String)destinations;
                                    DebugSyncViewModel.access$appendLog(var4_6, "   " + it);
                                }
                            }
                            $this$update$iv /* !! */  = DebugSyncViewModel.access$get_state$p(var4_6);
                            while (!$this$update$iv /* !! */ .compareAndSet(prevValue$iv = $this$update$iv /* !! */ .getValue(), nextValue$iv = DebugSyncState.copy$default$528316a((DebugSyncState)(destinations = (DebugSyncState)prevValue$iv), false, null, null, 6))) {
                            }
                        }
                        v2 = Result.exceptionOrNull-impl((Object)var5_7);
                        if (v2 != null) {
                            nextValue$iv = v2;
                            error = v2;
                            DebugSyncViewModel.access$appendLog(var4_6, "\u274c BulkSync termin\u00f3, pero fall\u00f3 la publicaci\u00f3n: " + error.getMessage());
                            $this$update$iv /* !! */  = DebugSyncViewModel.access$get_state$p(var4_6);
                            while (!$this$update$iv /* !! */ .compareAndSet(prevValue$iv = $this$update$iv /* !! */ .getValue(), nextValue$iv = DebugSyncState.copy$default$528316a((DebugSyncState)($this$update$iv /* !! */  = (DebugSyncState)prevValue$iv), false, error.getMessage(), null, 4))) {
                            }
                        }
lbl73:
                        // 4 sources

                        $this$update$iv /* !! */  = this.this$0;
                        v3 = Result.exceptionOrNull-impl((Object)var3_5);
                        if (v3 != null) {
                            error = v3;
                            error = v3;
                            DebugSyncViewModel.access$appendLog($this$update$iv /* !! */ , "\u274c Error: " + error.getMessage());
                            $this$update$iv = DebugSyncViewModel.access$get_state$p($this$update$iv /* !! */ );
                            while (!$this$update$iv.compareAndSet((Object)var2_3, (Object)(nextValue$iv = DebugSyncState.copy$default$528316a((DebugSyncState)($this$update$iv /* !! */  = (DebugSyncState)(prevValue$iv = $this$update$iv.getValue())), false, error.getMessage(), null, 4)))) {
                            }
                        }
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
                startSync.2 var2_2;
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

            /*
             * WARNING - void declaration
             */
            private static final Unit invokeSuspend$lambda$0(DebugSyncViewModel this$0, String progressMsg) {
                void var1_1;
                DebugSyncViewModel.access$appendLog(this$0, (String)var1_1);
                return Unit.INSTANCE;
            }
        }), (int)3, null);
    }

    /*
     * WARNING - void declaration
     */
    private final void appendLog(String line) {
        Object prevValue$iv;
        DebugSyncState it;
        DebugSyncState nextValue$iv;
        void var3_3;
        MutableStateFlow<DebugSyncState> $this$update$iv = this._state;
        while (!$this$update$iv.compareAndSet((Object)var3_3, (Object)(nextValue$iv = DebugSyncState.copy$default$528316a(it = (DebugSyncState)(prevValue$iv = $this$update$iv.getValue()), false, null, it.getLog() + line + "\n", 3)))) {
        }
    }

    /*
     * WARNING - void declaration
     */
    public static final /* synthetic */ void access$appendLog(DebugSyncViewModel $this, String line) {
        void var1_1;
        DebugSyncState debugSyncState;
        Object object;
        MutableStateFlow<DebugSyncState> mutableStateFlow = $this;
        mutableStateFlow = mutableStateFlow._state;
        do {
            object = mutableStateFlow.getValue();
            debugSyncState = (DebugSyncState)object;
        } while (!mutableStateFlow.compareAndSet(object, (Object)(debugSyncState = DebugSyncState.copy$default$528316a(debugSyncState, false, null, debugSyncState.getLog() + (String)var1_1 + "\n", 3))));
    }

    public static final /* synthetic */ BulkSyncUseCase access$getBulkSync$p(DebugSyncViewModel $this) {
        return $this.bulkSync;
    }

    public static final /* synthetic */ MutableStateFlow access$get_state$p(DebugSyncViewModel $this) {
        return $this._state;
    }
}

