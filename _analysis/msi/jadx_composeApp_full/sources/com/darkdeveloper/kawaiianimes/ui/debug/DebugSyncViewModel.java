package com.darkdeveloper.kawaiianimes.ui.debug;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import co.touchlab.kermit.BaseLogger;
import co.touchlab.kermit.Logger;
import co.touchlab.kermit.Severity;
import com.darkdeveloper.kawaiianimes.data.local.DriverFactory_desktopKt;
import com.darkdeveloper.kawaiianimes.domain.usecase.sync.BulkSyncUseCase;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: DebugSyncViewModel.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/debug/DebugSyncViewModel.class */
@StabilityInferred(parameters = 0)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u000f\u001a\u00020\u0010H\u0014J\u0006\u0010\u0011\u001a\u00020\u0010J\u0010\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0014H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\f¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eÊ\u0001\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\u0003\u0010\u0000¨\u0006\u0015"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/debug/DebugSyncViewModel;", "Landroidx/lifecycle/ViewModel;", "bulkSync", "Lcom/darkdeveloper/kawaiianimes/domain/usecase/sync/BulkSyncUseCase;", "<init>", "(Lcom/darkdeveloper/kawaiianimes/domain/usecase/sync/BulkSyncUseCase;)V", "log", "Lco/touchlab/kermit/Logger;", "_state", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/darkdeveloper/kawaiianimes/ui/debug/DebugSyncState;", "state", "Lkotlinx/coroutines/flow/StateFlow;", "getState", "()Lkotlinx/coroutines/flow/StateFlow;", "onCleared", "", "startSync", "appendLog", "line", "", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@SourceDebugExtension({"SMAP\nDebugSyncViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DebugSyncViewModel.kt\ncom/darkdeveloper/kawaiianimes/ui/debug/DebugSyncViewModel\n+ 2 Logger.kt\nco/touchlab/kermit/Logger\n+ 3 BaseLogger.kt\nco/touchlab/kermit/BaseLogger\n+ 4 StateFlow.kt\nkotlinx/coroutines/flow/StateFlowKt\n*L\n1#1,81:1\n102#2,2:82\n104#2:93\n102#2,2:94\n104#2:105\n31#3,9:84\n31#3,9:96\n230#4,5:106\n230#4,5:111\n*S KotlinDebug\n*F\n+ 1 DebugSyncViewModel.kt\ncom/darkdeveloper/kawaiianimes/ui/debug/DebugSyncViewModel\n*L\n31#1:82,2\n31#1:93\n36#1:94,2\n36#1:105\n31#1:84,9\n36#1:96,9\n42#1:106,5\n72#1:111,5\n*E\n"})
public final class DebugSyncViewModel extends ViewModel {
    private final BulkSyncUseCase bulkSync;
    private final Logger log;
    private final MutableStateFlow<DebugSyncState> _state;
    private final StateFlow<DebugSyncState> state;

    @JvmField
    public static final int $stable = 8;

    public DebugSyncViewModel(BulkSyncUseCase bulkSync) {
        Intrinsics.checkNotNullParameter(bulkSync, "bulkSync");
        this.bulkSync = bulkSync;
        this.log = Logger.Companion.withTag("DebugSyncVM");
        this._state = StateFlowKt.MutableStateFlow(new DebugSyncState(false, null, null, 7));
        this.state = FlowKt.asStateFlow(this._state);
        BaseLogger baseLogger = this.log;
        baseLogger.getTag();
        BaseLogger this_$iv$iv = baseLogger;
        this_$iv$iv.getConfig().getMinSeverity().compareTo(Severity.Info);
    }

    public final StateFlow<DebugSyncState> getState() {
        return this.state;
    }

    protected final void onCleared() {
        super.onCleared();
        BaseLogger baseLogger = this.log;
        baseLogger.getTag();
        BaseLogger this_$iv$iv = baseLogger;
        this_$iv$iv.getConfig().getMinSeverity().compareTo(Severity.Info);
    }

    public final void startSync() {
        Object prevValue$iv;
        Object nextValue$iv;
        if (((DebugSyncState) this._state.getValue()).isSyncing()) {
            return;
        }
        MutableStateFlow<DebugSyncState> mutableStateFlow = this._state;
        do {
            prevValue$iv = mutableStateFlow.getValue();
            nextValue$iv = DebugSyncState.copy(true, null, "Iniciando BulkSync...\n");
        } while (!mutableStateFlow.compareAndSet(prevValue$iv, nextValue$iv));
        BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass2(null), 3, (Object) null);
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.debug.DebugSyncViewModel$startSync$2, reason: invalid class name */
    /* JADX INFO: compiled from: DebugSyncViewModel.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/debug/DebugSyncViewModel$startSync$2.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
    @DebugMetadata(f = "DebugSyncViewModel.kt", l = {46, 51}, nl = {48, 50}, i = {0, 1, 1, 1}, s = {"L$0", "L$0", "L$3", "L$4"}, n = {"$this$launch", "$this$launch", "it", "$this$invokeSuspend_u24lambda_u241_u240"}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.debug.DebugSyncViewModel$startSync$2", v = 2)
    @SourceDebugExtension({"SMAP\nDebugSyncViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DebugSyncViewModel.kt\ncom/darkdeveloper/kawaiianimes/ui/debug/DebugSyncViewModel$startSync$2\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 StateFlow.kt\nkotlinx/coroutines/flow/StateFlowKt\n*L\n1#1,81:1\n2199#2,2:82\n230#3,5:84\n230#3,5:89\n230#3,5:94\n*S KotlinDebug\n*F\n+ 1 DebugSyncViewModel.kt\ncom/darkdeveloper/kawaiianimes/ui/debug/DebugSyncViewModel$startSync$2\n*L\n57#1:82,2\n59#1:84,5\n62#1:89,5\n66#1:94,5\n*E\n"})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private Object L$1;
        private DebugSyncViewModel L$2$5f790d9c;
        private Object L$3;
        private Object L$4;
        private int label;
        private /* synthetic */ Object L$0;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            Continuation<Unit> anonymousClass2 = DebugSyncViewModel.this.new AnonymousClass2(continuation);
            anonymousClass2.L$0 = value;
            return anonymousClass2;
        }

        private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
            return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:11:0x007c  */
        /* JADX WARN: Code duplicated, block: B:15:0x00d2  */
        /* JADX WARN: Code duplicated, block: B:24:0x011c  */
        /* JADX WARN: Code duplicated, block: B:26:0x012c  */
        /* JADX WARN: Code duplicated, block: B:27:0x0136  */
        /* JADX WARN: Code duplicated, block: B:30:0x015d A[LOOP:1: B:28:0x0154->B:30:0x015d, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:36:0x01ab  */
        /* JADX WARN: Code duplicated, block: B:43:0x01fd  */
        public final Object invokeSuspend(Object $result) {
            Object obj;
            Object obj2;
            DebugSyncViewModel debugSyncViewModel;
            Throwable error;
            MutableStateFlow $this$update$iv;
            Object prevValue$iv;
            Object nextValue$iv;
            Object obj3;
            Throwable error2;
            MutableStateFlow $this$update$iv2;
            Object prevValue$iv2;
            Object nextValue$iv2;
            List<String> destinations;
            MutableStateFlow $this$update$iv3;
            Object prevValue$iv3;
            Object nextValue$iv3;
            DebugSyncViewModel debugSyncViewModel2;
            Object objPublishPrepopulatedDatabase;
            Object objM691invokegIAlus;
            CoroutineScope $this$launch = (CoroutineScope) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            try {
                switch (this.label) {
                    case 0:
                        ResultKt.throwOnFailure($result);
                        DebugSyncViewModel.access$appendLog(DebugSyncViewModel.this, "Llamando a la API (Nuevo método de Cursores por Tabla)...");
                        BulkSyncUseCase bulkSyncUseCase = DebugSyncViewModel.this.bulkSync;
                        DebugSyncViewModel debugSyncViewModel3 = DebugSyncViewModel.this;
                        this.L$0 = $this$launch;
                        this.label = 1;
                        objM691invokegIAlus = bulkSyncUseCase.m691invokegIAlus((v1) -> {
                            return invokeSuspend$lambda$0(r1, v1);
                        }, (Continuation) this);
                        if (objM691invokegIAlus == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        obj2 = objM691invokegIAlus;
                        debugSyncViewModel2 = DebugSyncViewModel.this;
                        if (Result.isSuccess-impl(obj2)) {
                            Unit it = (Unit) obj2;
                            DebugSyncViewModel.access$appendLog(debugSyncViewModel2, "✅ BulkSync completado exitosamente");
                            Result.Companion companion = Result.Companion;
                            DebugSyncViewModel$startSync$2$2$1$1 debugSyncViewModel$startSync$2$2$1$1 = new DebugSyncViewModel$startSync$2$2$1$1(debugSyncViewModel2);
                            this.L$0 = SpillingKt.nullOutSpilledVariable($this$launch);
                            this.L$1 = obj2;
                            this.L$2$5f790d9c = debugSyncViewModel2;
                            this.L$3 = SpillingKt.nullOutSpilledVariable(it);
                            this.L$4 = SpillingKt.nullOutSpilledVariable($this$launch);
                            this.label = 2;
                            objPublishPrepopulatedDatabase = DriverFactory_desktopKt.publishPrepopulatedDatabase(debugSyncViewModel$startSync$2$2$1$1, this);
                            if (objPublishPrepopulatedDatabase == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            obj = Result.constructor-impl((List) objPublishPrepopulatedDatabase);
                            obj3 = obj;
                            if (Result.isSuccess-impl(obj3)) {
                                destinations = (List) obj3;
                                if (destinations.isEmpty()) {
                                    DebugSyncViewModel.access$appendLog(debugSyncViewModel2, "La DB local ahora tiene los datos del servidor.");
                                } else {
                                    DebugSyncViewModel.access$appendLog(debugSyncViewModel2, "✅ DB V5 validada y publicada en " + destinations.size() + " ubicaciones:");
                                    for (String it2 : destinations) {
                                        DebugSyncViewModel.access$appendLog(debugSyncViewModel2, "   " + it2);
                                    }
                                }
                                $this$update$iv3 = debugSyncViewModel2._state;
                                do {
                                    prevValue$iv3 = $this$update$iv3.getValue();
                                    nextValue$iv3 = DebugSyncState.copy$default$528316a((DebugSyncState) prevValue$iv3, false, null, null, 6);
                                } while (!$this$update$iv3.compareAndSet(prevValue$iv3, nextValue$iv3));
                            }
                            error2 = Result.exceptionOrNull-impl(obj3);
                            if (error2 != null) {
                                DebugSyncViewModel.access$appendLog(debugSyncViewModel2, "❌ BulkSync terminó, pero falló la publicación: " + error2.getMessage());
                                $this$update$iv2 = debugSyncViewModel2._state;
                                do {
                                    prevValue$iv2 = $this$update$iv2.getValue();
                                    nextValue$iv2 = DebugSyncState.copy$default$528316a((DebugSyncState) prevValue$iv2, false, error2.getMessage(), null, 4);
                                } while (!$this$update$iv2.compareAndSet(prevValue$iv2, nextValue$iv2));
                            }
                        }
                        debugSyncViewModel = DebugSyncViewModel.this;
                        error = Result.exceptionOrNull-impl(obj2);
                        if (error != null) {
                            DebugSyncViewModel.access$appendLog(debugSyncViewModel, "❌ Error: " + error.getMessage());
                            $this$update$iv = debugSyncViewModel._state;
                            do {
                                prevValue$iv = $this$update$iv.getValue();
                                nextValue$iv = DebugSyncState.copy$default$528316a((DebugSyncState) prevValue$iv, false, error.getMessage(), null, 4);
                            } while (!$this$update$iv.compareAndSet(prevValue$iv, nextValue$iv));
                        }
                        return Unit.INSTANCE;
                    case 1:
                        ResultKt.throwOnFailure($result);
                        objM691invokegIAlus = ((Result) $result).unbox-impl();
                        obj2 = objM691invokegIAlus;
                        debugSyncViewModel2 = DebugSyncViewModel.this;
                        if (Result.isSuccess-impl(obj2)) {
                            Unit it3 = (Unit) obj2;
                            DebugSyncViewModel.access$appendLog(debugSyncViewModel2, "✅ BulkSync completado exitosamente");
                            Result.Companion companion2 = Result.Companion;
                            DebugSyncViewModel$startSync$2$2$1$1 debugSyncViewModel$startSync$2$2$1$2 = new DebugSyncViewModel$startSync$2$2$1$1(debugSyncViewModel2);
                            this.L$0 = SpillingKt.nullOutSpilledVariable($this$launch);
                            this.L$1 = obj2;
                            this.L$2$5f790d9c = debugSyncViewModel2;
                            this.L$3 = SpillingKt.nullOutSpilledVariable(it3);
                            this.L$4 = SpillingKt.nullOutSpilledVariable($this$launch);
                            this.label = 2;
                            objPublishPrepopulatedDatabase = DriverFactory_desktopKt.publishPrepopulatedDatabase(debugSyncViewModel$startSync$2$2$1$2, this);
                            if (objPublishPrepopulatedDatabase == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            obj = Result.constructor-impl((List) objPublishPrepopulatedDatabase);
                            obj3 = obj;
                            if (Result.isSuccess-impl(obj3)) {
                                destinations = (List) obj3;
                                if (destinations.isEmpty()) {
                                    DebugSyncViewModel.access$appendLog(debugSyncViewModel2, "La DB local ahora tiene los datos del servidor.");
                                } else {
                                    DebugSyncViewModel.access$appendLog(debugSyncViewModel2, "✅ DB V5 validada y publicada en " + destinations.size() + " ubicaciones:");
                                    while (r0.hasNext()) {
                                        DebugSyncViewModel.access$appendLog(debugSyncViewModel2, "   " + it2);
                                    }
                                }
                                $this$update$iv3 = debugSyncViewModel2._state;
                                do {
                                    prevValue$iv3 = $this$update$iv3.getValue();
                                    nextValue$iv3 = DebugSyncState.copy$default$528316a((DebugSyncState) prevValue$iv3, false, null, null, 6);
                                } while (!$this$update$iv3.compareAndSet(prevValue$iv3, nextValue$iv3));
                            }
                            error2 = Result.exceptionOrNull-impl(obj3);
                            if (error2 != null) {
                                DebugSyncViewModel.access$appendLog(debugSyncViewModel2, "❌ BulkSync terminó, pero falló la publicación: " + error2.getMessage());
                                $this$update$iv2 = debugSyncViewModel2._state;
                                do {
                                    prevValue$iv2 = $this$update$iv2.getValue();
                                    nextValue$iv2 = DebugSyncState.copy$default$528316a((DebugSyncState) prevValue$iv2, false, error2.getMessage(), null, 4);
                                } while (!$this$update$iv2.compareAndSet(prevValue$iv2, nextValue$iv2));
                            }
                        }
                        debugSyncViewModel = DebugSyncViewModel.this;
                        error = Result.exceptionOrNull-impl(obj2);
                        if (error != null) {
                            DebugSyncViewModel.access$appendLog(debugSyncViewModel, "❌ Error: " + error.getMessage());
                            $this$update$iv = debugSyncViewModel._state;
                            do {
                                prevValue$iv = $this$update$iv.getValue();
                                nextValue$iv = DebugSyncState.copy$default$528316a((DebugSyncState) prevValue$iv, false, error.getMessage(), null, 4);
                            } while (!$this$update$iv.compareAndSet(prevValue$iv, nextValue$iv));
                        }
                        return Unit.INSTANCE;
                    case 2:
                        debugSyncViewModel2 = this.L$2$5f790d9c;
                        obj2 = this.L$1;
                        ResultKt.throwOnFailure($result);
                        objPublishPrepopulatedDatabase = $result;
                        obj = Result.constructor-impl((List) objPublishPrepopulatedDatabase);
                        obj3 = obj;
                        if (Result.isSuccess-impl(obj3)) {
                            destinations = (List) obj3;
                            if (destinations.isEmpty()) {
                                DebugSyncViewModel.access$appendLog(debugSyncViewModel2, "La DB local ahora tiene los datos del servidor.");
                            } else {
                                DebugSyncViewModel.access$appendLog(debugSyncViewModel2, "✅ DB V5 validada y publicada en " + destinations.size() + " ubicaciones:");
                                while (r0.hasNext()) {
                                    DebugSyncViewModel.access$appendLog(debugSyncViewModel2, "   " + it2);
                                }
                            }
                            $this$update$iv3 = debugSyncViewModel2._state;
                            do {
                                prevValue$iv3 = $this$update$iv3.getValue();
                                nextValue$iv3 = DebugSyncState.copy$default$528316a((DebugSyncState) prevValue$iv3, false, null, null, 6);
                            } while (!$this$update$iv3.compareAndSet(prevValue$iv3, nextValue$iv3));
                        }
                        error2 = Result.exceptionOrNull-impl(obj3);
                        if (error2 != null) {
                            DebugSyncViewModel.access$appendLog(debugSyncViewModel2, "❌ BulkSync terminó, pero falló la publicación: " + error2.getMessage());
                            $this$update$iv2 = debugSyncViewModel2._state;
                            do {
                                prevValue$iv2 = $this$update$iv2.getValue();
                                nextValue$iv2 = DebugSyncState.copy$default$528316a((DebugSyncState) prevValue$iv2, false, error2.getMessage(), null, 4);
                            } while (!$this$update$iv2.compareAndSet(prevValue$iv2, nextValue$iv2));
                        }
                        debugSyncViewModel = DebugSyncViewModel.this;
                        error = Result.exceptionOrNull-impl(obj2);
                        if (error != null) {
                            DebugSyncViewModel.access$appendLog(debugSyncViewModel, "❌ Error: " + error.getMessage());
                            $this$update$iv = debugSyncViewModel._state;
                            do {
                                prevValue$iv = $this$update$iv.getValue();
                                nextValue$iv = DebugSyncState.copy$default$528316a((DebugSyncState) prevValue$iv, false, error.getMessage(), null, 4);
                            } while (!$this$update$iv.compareAndSet(prevValue$iv, nextValue$iv));
                        }
                        return Unit.INSTANCE;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } catch (Throwable th) {
                Result.Companion companion3 = Result.Companion;
                obj = Result.constructor-impl(ResultKt.createFailure(th));
            }
        }

        private static final Unit invokeSuspend$lambda$0(DebugSyncViewModel this$0, String progressMsg) {
            DebugSyncViewModel.access$appendLog(this$0, progressMsg);
            return Unit.INSTANCE;
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
        }
    }

    private final void appendLog(String line) {
        Object prevValue$iv;
        Object nextValue$iv;
        MutableStateFlow<DebugSyncState> mutableStateFlow = this._state;
        do {
            prevValue$iv = mutableStateFlow.getValue();
            DebugSyncState it = (DebugSyncState) prevValue$iv;
            nextValue$iv = DebugSyncState.copy$default$528316a(it, false, null, it.getLog() + line + "\n", 3);
        } while (!mutableStateFlow.compareAndSet(prevValue$iv, nextValue$iv));
    }

    public static final /* synthetic */ void access$appendLog(DebugSyncViewModel $this, String line) {
        Object value;
        DebugSyncState debugSyncState;
        MutableStateFlow<DebugSyncState> mutableStateFlow = $this._state;
        do {
            value = mutableStateFlow.getValue();
            debugSyncState = (DebugSyncState) value;
        } while (!mutableStateFlow.compareAndSet(value, DebugSyncState.copy$default$528316a(debugSyncState, false, null, debugSyncState.getLog() + line + "\n", 3)));
    }
}
