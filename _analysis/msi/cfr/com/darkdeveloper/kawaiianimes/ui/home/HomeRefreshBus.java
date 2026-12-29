/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  kotlin.Metadata
 *  kotlin.Unit
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.internal.Intrinsics
 *  kotlinx.coroutines.channels.BufferOverflow
 *  kotlinx.coroutines.flow.FlowKt
 *  kotlinx.coroutines.flow.MutableSharedFlow
 *  kotlinx.coroutines.flow.MutableStateFlow
 *  kotlinx.coroutines.flow.SharedFlow
 *  kotlinx.coroutines.flow.SharedFlowKt
 *  kotlinx.coroutines.flow.StateFlow
 *  kotlinx.coroutines.flow.StateFlowKt
 */
package com.darkdeveloper.kawaiianimes.ui.home;

import androidx.compose.runtime.internal.StabilityInferred;
import com.darkdeveloper.kawaiianimes.ui.home.RefreshOutcome;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SharedFlow;
import kotlinx.coroutines.flow.SharedFlowKt;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u001d\u001a\u00020\u000fJ\u0006\u0010\u001e\u001a\u00020\u000fJ\u0006\u0010\u001f\u001a\u00020\u000fJ\u0015\u0010 \u001a\u00020\u000f2\u0006\u0010!\u001a\u00020\u0006H\u0000\u00a2\u0006\u0002\b\"J\u0015\u0010#\u001a\u00020\u000f2\u0006\u0010\u001b\u001a\u00020\tH\u0000\u00a2\u0006\u0002\b$R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0006X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0016\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00060\u0011\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0012R\u0019\u0010\u0013\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u0011\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012R\u0017\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0016\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00060\u0011\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0012R\u0019\u0010\u001b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0011\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0012\u00ca\u0001\f\b&\u0012\b\b'\u0012\u0004\b\u0003\u0010\u0000\u00a8\u0006%"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/home/HomeRefreshBus;", "", "<init>", "()V", "_isRefreshing", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "_manual", "_outcome", "Lcom/darkdeveloper/kawaiianimes/ui/home/RefreshOutcome;", "nextIsManual", "_lastUpdatedAt", "", "_requests", "Lkotlinx/coroutines/flow/MutableSharedFlow;", "", "isRefreshing", "Lkotlinx/coroutines/flow/StateFlow;", "()Lkotlinx/coroutines/flow/StateFlow;", "lastUpdatedAt", "getLastUpdatedAt", "requests", "Lkotlinx/coroutines/flow/SharedFlow;", "getRequests", "()Lkotlinx/coroutines/flow/SharedFlow;", "manual", "getManual", "outcome", "getOutcome", "request", "dismissOutcome", "hideOverlay", "setRefreshing", "value", "setRefreshing$KawaiiAnimesKMP_composeApp", "finish", "finish$KawaiiAnimesKMP_composeApp", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=0)
public final class HomeRefreshBus {
    private final MutableStateFlow<Boolean> _isRefreshing = StateFlowKt.MutableStateFlow((Object)Boolean.FALSE);
    private final MutableStateFlow<Boolean> _manual = StateFlowKt.MutableStateFlow((Object)Boolean.FALSE);
    private final MutableStateFlow<RefreshOutcome> _outcome = StateFlowKt.MutableStateFlow(null);
    private volatile boolean nextIsManual;
    private final MutableStateFlow<Long> _lastUpdatedAt = StateFlowKt.MutableStateFlow(null);
    private final MutableSharedFlow<Unit> _requests = SharedFlowKt.MutableSharedFlow$default((int)0, (int)1, (BufferOverflow)BufferOverflow.DROP_OLDEST, (int)1, null);
    private final StateFlow<Boolean> isRefreshing = FlowKt.asStateFlow(this._isRefreshing);
    private final StateFlow<Long> lastUpdatedAt = FlowKt.asStateFlow(this._lastUpdatedAt);
    private final SharedFlow<Unit> requests = FlowKt.asSharedFlow(this._requests);
    private final StateFlow<Boolean> manual = FlowKt.asStateFlow(this._manual);
    private final StateFlow<RefreshOutcome> outcome = FlowKt.asStateFlow(this._outcome);
    @JvmField
    public static final int $stable = 8;

    public final StateFlow<Boolean> isRefreshing() {
        return this.isRefreshing;
    }

    public final StateFlow<Long> getLastUpdatedAt() {
        return this.lastUpdatedAt;
    }

    public final SharedFlow<Unit> getRequests() {
        return this.requests;
    }

    public final StateFlow<Boolean> getManual() {
        return this.manual;
    }

    public final StateFlow<RefreshOutcome> getOutcome() {
        return this.outcome;
    }

    public final void request() {
        if (((Boolean)this._isRefreshing.getValue()).booleanValue()) {
            this._manual.setValue((Object)Boolean.TRUE);
            return;
        }
        this.nextIsManual = true;
        this._outcome.setValue(null);
        this._manual.setValue((Object)Boolean.TRUE);
        this._isRefreshing.setValue((Object)Boolean.TRUE);
        this._requests.tryEmit((Object)Unit.INSTANCE);
    }

    public final void dismissOutcome() {
        this._outcome.setValue(null);
        this._manual.setValue((Object)Boolean.FALSE);
    }

    public final void hideOverlay() {
        this._manual.setValue((Object)Boolean.FALSE);
    }

    /*
     * WARNING - void declaration
     */
    public final void setRefreshing$KawaiiAnimesKMP_composeApp(boolean value) {
        void var1_1;
        if (value) {
            if (this.nextIsManual) {
                this._manual.setValue((Object)Boolean.TRUE);
            }
            this.nextIsManual = false;
            this._outcome.setValue(null);
        }
        this._isRefreshing.setValue((Object)((boolean)var1_1));
    }

    /*
     * WARNING - void declaration
     */
    public final void finish$KawaiiAnimesKMP_composeApp(RefreshOutcome outcome) {
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)outcome, (String)"outcome");
        if (outcome.getCatalogOk()) {
            this._lastUpdatedAt.setValue((Object)outcome.getCompletedAtMs());
        }
        this._outcome.setValue((Object)var1_1);
    }
}

