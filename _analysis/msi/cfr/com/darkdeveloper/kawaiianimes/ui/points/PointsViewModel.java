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
 *  kotlin.KotlinNothingValueException
 *  kotlin.Metadata
 *  kotlin.Result
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.CoroutineContext
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.Boxing
 *  kotlin.coroutines.jvm.internal.SpillingKt
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.ranges.RangesKt
 *  kotlin.text.Regex
 *  kotlin.text.StringsKt
 *  kotlinx.coroutines.BuildersKt
 *  kotlinx.coroutines.CoroutineScope
 *  kotlinx.coroutines.DelayKt
 *  kotlinx.coroutines.Job
 *  kotlinx.coroutines.JobKt
 *  kotlinx.coroutines.TimeoutKt
 *  kotlinx.coroutines.flow.FlowCollector
 *  kotlinx.coroutines.flow.FlowKt
 *  kotlinx.coroutines.flow.MutableStateFlow
 *  kotlinx.coroutines.flow.StateFlow
 *  kotlinx.coroutines.flow.StateFlowKt
 */
package com.darkdeveloper.kawaiianimes.ui.points;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import co.touchlab.kermit.BaseLogger;
import co.touchlab.kermit.Logger;
import co.touchlab.kermit.Severity;
import com.darkdeveloper.kawaiianimes.data.ads.AdLoadStage;
import com.darkdeveloper.kawaiianimes.data.remote.api.ApiErrorPolicyKt;
import com.darkdeveloper.kawaiianimes.data.remote.api.ApiException;
import com.darkdeveloper.kawaiianimes.data.session.SessionManager;
import com.darkdeveloper.kawaiianimes.data.session.SessionState;
import com.darkdeveloper.kawaiianimes.data.time.ElapsedCountdown;
import com.darkdeveloper.kawaiianimes.di.ApplicationScope;
import com.darkdeveloper.kawaiianimes.domain.model.PointsStatus;
import com.darkdeveloper.kawaiianimes.domain.model.User;
import com.darkdeveloper.kawaiianimes.domain.repository.AuthRepository;
import com.darkdeveloper.kawaiianimes.domain.service.NetworkMonitor;
import com.darkdeveloper.kawaiianimes.ui.points.PointsAdProblem;
import com.darkdeveloper.kawaiianimes.ui.points.PointsUiState;
import com.darkdeveloper.kawaiianimes.ui.points.PointsViewModel;
import java.util.concurrent.CancellationException;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.TimeoutKt;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000\u009a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001BW\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u001e\b\u0002\u0010\n\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\u000b\u0012\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010\u00a2\u0006\u0004\b\u0012\u0010\u0013J\u0006\u0010%\u001a\u00020&J\u0010\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020\rH\u0002J\b\u0010(\u001a\u00020&H\u0014J\u0014\u0010)\u001a\u00020&2\f\u0010*\u001a\b\u0012\u0004\u0012\u00020&0\u0010J\u000e\u0010+\u001a\u00020&2\u0006\u0010,\u001a\u00020-J\u0006\u0010.\u001a\u00020&J\u0006\u0010/\u001a\u00020&J\u0006\u00100\u001a\u00020\rJ\u0006\u00101\u001a\u00020&J\u0006\u00102\u001a\u00020&J\b\u00103\u001a\u00020&H\u0002J\b\u00104\u001a\u000205H\u0002J\u0006\u00106\u001a\u00020&J\u0010\u00107\u001a\u0002052\u0006\u00108\u001a\u000209H\u0002J \u0010:\u001a\u00020&2\u0006\u0010;\u001a\u00020<2\b\u0010=\u001a\u0004\u0018\u00010>H\u0082@\u00a2\u0006\u0002\u0010?R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R&\u0010\n\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\u000bX\u0082\u0004\u00a2\u0006\u0004\n\u0002\u0010\u0014R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u001b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u001fX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010 \u001a\u0004\u0018\u00010\u001fX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\rX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\rX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020$X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00ca\u0001\f\bA\u0012\b\bB\u0012\u0004\b\u0003\u0010\u0000\u00a8\u0006@"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/points/PointsViewModel;", "Landroidx/lifecycle/ViewModel;", "authRepository", "Lcom/darkdeveloper/kawaiianimes/domain/repository/AuthRepository;", "sessionManager", "Lcom/darkdeveloper/kawaiianimes/data/session/SessionManager;", "applicationScope", "Lcom/darkdeveloper/kawaiianimes/di/ApplicationScope;", "networkMonitor", "Lcom/darkdeveloper/kawaiianimes/domain/service/NetworkMonitor;", "checkAdConnection", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "", "", "elapsedNow", "Lkotlin/Function0;", "", "<init>", "(Lcom/darkdeveloper/kawaiianimes/domain/repository/AuthRepository;Lcom/darkdeveloper/kawaiianimes/data/session/SessionManager;Lcom/darkdeveloper/kawaiianimes/di/ApplicationScope;Lcom/darkdeveloper/kawaiianimes/domain/service/NetworkMonitor;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)V", "Lkotlin/jvm/functions/Function1;", "log", "Lco/touchlab/kermit/Logger;", "_uiState", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/darkdeveloper/kawaiianimes/ui/points/PointsUiState;", "uiState", "Lkotlinx/coroutines/flow/StateFlow;", "getUiState", "()Lkotlinx/coroutines/flow/StateFlow;", "countdownJob", "Lkotlinx/coroutines/Job;", "adPreparationJob", "initialServerStatusRequested", "rewardSubmittedForCurrentAd", "serverCooldown", "Lcom/darkdeveloper/kawaiianimes/data/time/ElapsedCountdown;", "refreshPoints", "", "showSuccessMessage", "onCleared", "requestAd", "loadAd", "onAdLoadStageChanged", "stage", "Lcom/darkdeveloper/kawaiianimes/data/ads/AdLoadStage;", "onAdFailed", "dismissAdProblem", "onAdLoadingStarted", "onAdDismissed", "onAdRewarded", "startLocalCooldownLoop", "calculateRemainingCooldownSeconds", "", "clearMessage", "extractCooldownFromError", "error", "", "applyServerStatus", "status", "Lcom/darkdeveloper/kawaiianimes/domain/model/PointsStatus;", "message", "", "(Lcom/darkdeveloper/kawaiianimes/domain/model/PointsStatus;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=0)
@SourceDebugExtension(value={"SMAP\nPointsViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PointsViewModel.kt\ncom/darkdeveloper/kawaiianimes/ui/points/PointsViewModel\n+ 2 Logger.kt\nco/touchlab/kermit/Logger\n+ 3 BaseLogger.kt\nco/touchlab/kermit/BaseLogger\n+ 4 StateFlow.kt\nkotlinx/coroutines/flow/StateFlowKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,432:1\n102#2,2:433\n104#2:444\n102#2,2:460\n104#2:471\n133#2,2:487\n135#2:498\n31#3,9:435\n31#3,9:462\n31#3,9:489\n230#4,5:445\n230#4,5:450\n230#4,5:455\n230#4,5:472\n230#4,5:477\n230#4,5:482\n230#4,5:499\n230#4,5:504\n230#4,5:509\n230#4,5:514\n230#4,5:520\n1#5:519\n*S KotlinDebug\n*F\n+ 1 PointsViewModel.kt\ncom/darkdeveloper/kawaiianimes/ui/points/PointsViewModel\n*L\n88#1:433,2\n88#1:444\n174#1:460,2\n174#1:471\n241#1:487,2\n241#1:498\n88#1:435,9\n174#1:462,9\n241#1:489,9\n134#1:445,5\n139#1:450,5\n147#1:455,5\n210#1:472,5\n221#1:477,5\n225#1:482,5\n245#1:499,5\n259#1:504,5\n288#1:509,5\n396#1:514,5\n415#1:520,5\n*E\n"})
public final class PointsViewModel
extends ViewModel {
    private final AuthRepository authRepository;
    private final SessionManager sessionManager;
    private final ApplicationScope applicationScope;
    private final NetworkMonitor networkMonitor;
    private final Function1<Continuation<? super Boolean>, Object> checkAdConnection;
    private final Logger log;
    private final MutableStateFlow<PointsUiState> _uiState;
    private final StateFlow<PointsUiState> uiState;
    private Job countdownJob;
    private Job adPreparationJob;
    private boolean initialServerStatusRequested;
    private boolean rewardSubmittedForCurrentAd;
    private final ElapsedCountdown serverCooldown;
    @JvmField
    public static final int $stable = 8;

    /*
     * WARNING - void declaration
     */
    private PointsViewModel(AuthRepository authRepository, SessionManager sessionManager, ApplicationScope applicationScope, NetworkMonitor networkMonitor, Function1<? super Continuation<? super Boolean>, ? extends Object> checkAdConnection, Function0<Long> elapsedNow) {
        void var2_2;
        void var1_1;
        void var3_3;
        Intrinsics.checkNotNullParameter((Object)authRepository, (String)"authRepository");
        Intrinsics.checkNotNullParameter((Object)sessionManager, (String)"sessionManager");
        Intrinsics.checkNotNullParameter((Object)applicationScope, (String)"applicationScope");
        Intrinsics.checkNotNullParameter((Object)networkMonitor, (String)"networkMonitor");
        Intrinsics.checkNotNullParameter(checkAdConnection, (String)"checkAdConnection");
        Intrinsics.checkNotNullParameter(elapsedNow, (String)"elapsedNow");
        this.authRepository = authRepository;
        this.sessionManager = sessionManager;
        this.applicationScope = var3_3;
        this.networkMonitor = networkMonitor;
        this.checkAdConnection = checkAdConnection;
        this.log = Logger.Companion.withTag("PointsVM");
        this._uiState = StateFlowKt.MutableStateFlow((Object)new PointsUiState(0, null, null, false, 0, false, false, false, null, null, null, false, false, false, 16383));
        this.uiState = FlowKt.asStateFlow(this._uiState);
        this.serverCooldown = new ElapsedCountdown(elapsedNow);
        Logger $this$iv = this.log;
        $this$iv.getTag();
        $this$iv = (BaseLogger)$this$iv;
        Severity severity$iv$iv = Severity.Info;
        var1_1.getConfig().getMinSeverity().compareTo((Enum)var2_2);
        BuildersKt.launch$default((CoroutineScope)ViewModelKt.getViewModelScope((ViewModel)this), null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, null){
            private int label;
            private /* synthetic */ PointsViewModel this$0;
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
                        if (this.this$0.sessionManager.getSessionState().collect(new FlowCollector(this.this$0){
                            private /* synthetic */ PointsViewModel this$0;
                            {
                                void var1_1;
                                this.this$0 = var1_1;
                            }

                            /*
                             * WARNING - void declaration
                             */
                            private Object emit$1a7ade52$768bd783(SessionState session) {
                                if (session instanceof SessionState.LoggedIn) {
                                    PointsUiState pointsUiState;
                                    PointsUiState nextValue$iv;
                                    Object prevValue$iv2;
                                    User user = ((SessionState.LoggedIn)session).getUser();
                                    MutableStateFlow $this$update$iv = this.this$0._uiState;
                                    while (!$this$update$iv.compareAndSet(prevValue$iv2 = $this$update$iv.getValue(), (Object)(nextValue$iv = PointsUiState.copy$default$6f433efb(pointsUiState = (PointsUiState)prevValue$iv2, user.getPointKawaii(), null, null, false, 0, false, false, false, null, null, null, user.isPremium() > 0, false, false, 14334)))) {
                                    }
                                    if (!this.this$0.initialServerStatusRequested) {
                                        this.this$0.initialServerStatusRequested = true;
                                        this.this$0.refreshPoints(false);
                                    }
                                } else {
                                    void var3_5;
                                    void var2_3;
                                    MutableStateFlow $this$update$iv = this.this$0._uiState;
                                    do {
                                        Object prevValue$iv = $this$update$iv.getValue();
                                        PointsUiState prevValue$iv2 = (PointsUiState)prevValue$iv;
                                        PointsUiState nextValue$iv = PointsUiState.copy$default$6f433efb(prevValue$iv2, 0, null, null, false, 0, false, false, false, null, null, null, false, false, false, 6104);
                                    } while (!$this$update$iv.compareAndSet((Object)var2_3, (Object)var3_5));
                                }
                                return Unit.INSTANCE;
                            }
                        }, (Continuation)this) != object) throw new KotlinNothingValueException();
                        return object;
                    }
                    case 1: {
                        void var1_1;
                        ResultKt.throwOnFailure((Object)var1_1);
                        throw new KotlinNothingValueException();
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

    public /* synthetic */ PointsViewModel(AuthRepository authRepository, SessionManager sessionManager, ApplicationScope applicationScope, NetworkMonitor networkMonitor, Function1 function1, Function0 function0, int n) {
        function1 = 1.INSTANCE;
        function0 = 2.INSTANCE;
        this(authRepository, sessionManager, applicationScope, networkMonitor, (Function1<? super Continuation<? super Boolean>, ? extends Object>)function1, (Function0<Long>)function0);
    }

    public final StateFlow<PointsUiState> getUiState() {
        return this.uiState;
    }

    public final void refreshPoints() {
        this.refreshPoints(true);
    }

    /*
     * WARNING - void declaration
     */
    private final void refreshPoints(boolean showSuccessMessage) {
        void var1_1;
        PointsUiState nextValue$iv;
        void var3_7;
        if (((PointsUiState)this._uiState.getValue()).isRefreshingPoints() || ((PointsUiState)this._uiState.getValue()).isEarning() || ((PointsUiState)this._uiState.getValue()).isAdLoading()) {
            return;
        }
        if (!this.sessionManager.isLoggedIn()) {
            PointsUiState pointsUiState;
            PointsUiState nextValue$iv2;
            Object prevValue$iv;
            MutableStateFlow<PointsUiState> $this$update$iv = this._uiState;
            while (!$this$update$iv.compareAndSet(prevValue$iv = $this$update$iv.getValue(), (Object)(nextValue$iv2 = PointsUiState.copy$default$6f433efb(pointsUiState = (PointsUiState)prevValue$iv, 0, null, null, false, 0, false, false, false, null, null, "Inicia sesi\u00f3n para sincronizar tus puntos", false, false, false, 15359)))) {
            }
            return;
        }
        if (this.networkMonitor.isOfflineBeforePlayback()) {
            PointsUiState nextValue$iv2;
            Object prevValue$iv;
            MutableStateFlow<PointsUiState> $this$update$iv = this._uiState;
            do {
                prevValue$iv = $this$update$iv.getValue();
                nextValue$iv2 = (PointsUiState)prevValue$iv;
            } while (!$this$update$iv.compareAndSet(prevValue$iv, (Object)(nextValue$iv2 = PointsUiState.copy$default$6f433efb(nextValue$iv2, 0, null, null, false, 0, false, false, false, null, null, "Sin conexi\u00f3n a internet. Activa el Wi-Fi o los datos m\u00f3viles y vuelve a sincronizar.", false, false, false, 7127))));
            return;
        }
        MutableStateFlow<PointsUiState> $this$update$iv = this._uiState;
        do {
            Object prevValue$iv = $this$update$iv.getValue();
            nextValue$iv = (PointsUiState)prevValue$iv;
        } while (!$this$update$iv.compareAndSet((Object)var3_7, (Object)(nextValue$iv = PointsUiState.copy$default$6f433efb(nextValue$iv, 0, null, null, true, 0, false, false, false, null, null, null, false, false, false, 15351))));
        BuildersKt.launch$default((CoroutineScope)ViewModelKt.getViewModelScope((ViewModel)this), null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, (boolean)var1_1, null){
            private Object L$0;
            private Object L$1;
            private int label;
            private /* synthetic */ PointsViewModel this$0;
            private /* synthetic */ boolean $showSuccessMessage;
            {
                void var3_3;
                void var2_2;
                void var1_1;
                this.this$0 = var1_1;
                this.$showSuccessMessage = var2_2;
                super(2, (Continuation)var3_3);
            }

            /*
             * Unable to fully structure code
             * Could not resolve type clashes
             */
            public final Object invokeSuspend(Object $result) {
                var5_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)$result /* !! */ );
                        this.label = 1;
                        v0 = PointsViewModel.access$getAuthRepository$p(this.this$0).getPointsStatus-IoAF18A((Continuation<? super Result<PointsStatus>>)((Continuation)this));
                        if (v0 == var5_2) {
                            return var5_2;
                        }
                        ** GOTO lbl13
                    }
                    case 1: {
                        ResultKt.throwOnFailure((Object)$result /* !! */ );
                        v0 = ((Result)$result /* !! */ ).unbox-impl();
lbl13:
                        // 2 sources

                        var2_3 = v0;
                        $result /* !! */  = this.this$0;
                        var3_4 = this.$showSuccessMessage;
                        if (Result.isSuccess-impl((Object)var2_3)) {
                            status = (PointsStatus)var2_3;
                            this.L$0 = var2_3;
                            this.L$1 = SpillingKt.nullOutSpilledVariable((Object)status);
                            this.label = 2;
                            if (PointsViewModel.access$applyServerStatus$2843fa55((PointsViewModel)$result /* !! */ , status, var3_4 != false ? "Puntos actualizados" : null, this) == var5_2) {
                                return var5_2;
                            }
                        }
                        ** GOTO lbl29
                    }
                    case 2: {
                        (PointsStatus)this.L$1;
                        var2_3 = this.L$0;
                        ResultKt.throwOnFailure((Object)$result /* !! */ );
lbl29:
                        // 2 sources

                        $result /* !! */  = this.this$0;
                        v1 = Result.exceptionOrNull-impl((Object)var2_3);
                        if (v1 != null) {
                            var3_5 = v1;
                            error = v1;
                            $this$iv = PointsViewModel.access$getLog$p((PointsViewModel)$result /* !! */ );
                            $this$iv.getTag();
                            $this$iv = (BaseLogger)$this$iv;
                            severity$iv$iv = Severity.Error;
                            this_$iv$iv.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv);
                            $this$update$iv = PointsViewModel.access$get_uiState$p((PointsViewModel)$result /* !! */ );
                            do {
                                prevValue$iv = $this$update$iv.getValue();
                                it = (PointsUiState)prevValue$iv;
                                var5_2 = ApiErrorPolicyKt.toUserFacingMessage(error, "No se pudieron actualizar los puntos");
                                nextValue$iv = PointsUiState.copy$default$6f433efb(it, 0, null, null, false, 0, false, false, false, null, null, (String)var5_2, false, false, false, 7127);
                            } while (!$this$update$iv.compareAndSet((Object)var1_1, (Object)var3_5));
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

    /*
     * WARNING - void declaration
     */
    protected final void onCleared() {
        void var2_2;
        void var1_1;
        super.onCleared();
        Job job2 = this.countdownJob;
        if (job2 != null) {
            Job.cancel$default((Job)job2, null, (int)1, null);
        }
        Job job3 = this.adPreparationJob;
        if (job3 != null) {
            Job.cancel$default((Job)job3, null, (int)1, null);
        }
        Logger $this$iv = this.log;
        $this$iv.getTag();
        $this$iv = (BaseLogger)$this$iv;
        Severity severity$iv$iv = Severity.Info;
        var1_1.getConfig().getMinSeverity().compareTo((Enum)var2_2);
    }

    /*
     * WARNING - void declaration
     */
    public final void requestAd(Function0<Unit> loadAd) {
        void var1_1;
        boolean bl;
        Intrinsics.checkNotNullParameter(loadAd, (String)"loadAd");
        MutableStateFlow<PointsUiState> mutableStateFlow = this;
        Object object = (PointsUiState)mutableStateFlow._uiState.getValue();
        if (!((PointsUiState)object).isServerStatusLoaded() || !((PointsUiState)object).getCanEarnPoint() || ((PointsUiState)object).isDailyLimitReached() || ((PointsUiState)object).getCooldownSeconds() > 0 || ((PointsUiState)object).isEarning() || ((PointsUiState)object).isAdLoading()) {
            mutableStateFlow = mutableStateFlow.log;
            mutableStateFlow.getTag();
            mutableStateFlow = (BaseLogger)mutableStateFlow;
            Severity severity = Severity.Warn;
            mutableStateFlow.getConfig().getMinSeverity().compareTo((Enum)severity);
            bl = false;
        } else {
            AdLoadStage adLoadStage;
            PointsUiState pointsUiState;
            mutableStateFlow.rewardSubmittedForCurrentAd = false;
            mutableStateFlow = mutableStateFlow._uiState;
            do {
                object = mutableStateFlow.getValue();
                pointsUiState = (PointsUiState)object;
            } while (!mutableStateFlow.compareAndSet(object, (Object)(pointsUiState = PointsUiState.copy$default$6f433efb(pointsUiState, 0, null, null, false, 0, false, false, true, adLoadStage = AdLoadStage.PREPARING, null, null, false, false, false, 14431))));
            bl = true;
        }
        if (!bl) {
            return;
        }
        if (this.networkMonitor.isOfflineBeforePlayback()) {
            this.onAdFailed();
            return;
        }
        this.onAdLoadStageChanged(AdLoadStage.CHECKING_CONNECTION);
        this.adPreparationJob = BuildersKt.launch$default((CoroutineScope)ViewModelKt.getViewModelScope((ViewModel)((ViewModel)this)), null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, (Function0<Unit>)var1_1, null){
            private int label;
            private /* synthetic */ Object L$0;
            private /* synthetic */ PointsViewModel this$0;
            private /* synthetic */ Function0<Unit> $loadAd;
            {
                void var3_3;
                void var2_2;
                void var1_1;
                this.this$0 = var1_1;
                this.$loadAd = var2_2;
                super(2, (Continuation)var3_3);
            }

            /*
             * Unable to fully structure code
             */
            public final Object invokeSuspend(Object $result) {
                var2_6 = (CoroutineScope)this.L$0;
                var3_7 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)$result);
                        this.L$0 = $this$launch;
                        this.label = 1;
                        v0 = TimeoutKt.withTimeoutOrNull((long)10000L, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Boolean>, Object>(this.this$0, null){
                            private int label;
                            private /* synthetic */ PointsViewModel this$0;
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
                                        Object object2 = PointsViewModel.access$getCheckAdConnection$p(this.this$0).invoke((Object)((Object)this));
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
                            private Object invoke(CoroutineScope p1, Continuation<? super Boolean> p2) {
                                void var2_2;
                                void var1_1;
                                return (this.create(var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
                            }
                        }), (Continuation)((Continuation)this));
                        ** if (v0 != var3_7) goto lbl12
lbl11:
                        // 1 sources

                        return var3_7;
lbl12:
                        // 1 sources

                        ** GOTO lbl17
                    }
                    case 1: {
                        try {
                            ResultKt.throwOnFailure((Object)$result);
                            v0 = $result;
lbl17:
                            // 2 sources

                            $result = Intrinsics.areEqual((Object)v0, (Object)Boxing.boxBoolean((boolean)true));
                        }
                        catch (CancellationException v1) {
                            $result = v1;
                            throw v1;
                        }
                        catch (Exception error) {
                            var3_7 = PointsViewModel.access$getLog$p(this.this$0);
                            (Throwable)error;
                            $this$iv.getTag();
                            error = (BaseLogger)$this$iv;
                            severity$iv$iv = Severity.Warn;
                            this_$iv$iv.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv);
                            this_$iv$iv = false;
                        }
                        JobKt.ensureActive((CoroutineContext)$this$launch.getCoroutineContext());
                        PointsViewModel.access$setAdPreparationJob$p(this.this$0, null);
                        if (PointsViewModel.access$getNetworkMonitor$p(this.this$0).isOfflineBeforePlayback()) {
                            this.this$0.onAdFailed();
                        } else if (blocked != false) {
                            this.this$0.onAdDismissed();
                            $this$update$iv = PointsViewModel.access$get_uiState$p(this.this$0);
                            do {
                                prevValue$iv = $this$update$iv.getValue();
                                $this$launch = (PointsUiState)prevValue$iv;
                                nextValue$iv = PointsUiState.copy$default$6f433efb($this$launch, 0, null, null, false, 0, false, false, false, null, PointsAdProblem.CONNECTION_BLOCKED, null, false, false, false, 15871);
                            } while (!$this$update$iv.compareAndSet(var3_7, (Object)var2_6));
                        } else {
                            this.this$0.onAdLoadStageChanged(AdLoadStage.PREPARING);
                            this.$loadAd.invoke();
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
                requestAd.1 var2_2;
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

    /*
     * WARNING - void declaration
     */
    public final void onAdLoadStageChanged(AdLoadStage stage) {
        Object prevValue$iv;
        PointsUiState it;
        PointsUiState nextValue$iv;
        void var3_3;
        Intrinsics.checkNotNullParameter((Object)((Object)stage), (String)"stage");
        MutableStateFlow<PointsUiState> $this$update$iv = this._uiState;
        while (!$this$update$iv.compareAndSet((Object)var3_3, (Object)(nextValue$iv = (it = (PointsUiState)(prevValue$iv = $this$update$iv.getValue())).isAdLoading() ? PointsUiState.copy$default$6f433efb(it, 0, null, null, false, 0, false, false, false, stage, null, null, false, false, false, 16127) : it))) {
        }
    }

    /*
     * WARNING - void declaration
     */
    public final void onAdFailed() {
        Object prevValue$iv;
        PointsUiState pointsUiState;
        PointsUiState nextValue$iv;
        void var3_3;
        if (!((PointsUiState)this._uiState.getValue()).isAdLoading()) {
            return;
        }
        this.onAdDismissed();
        PointsAdProblem problem = this.networkMonitor.isOfflineBeforePlayback() ? PointsAdProblem.NO_INTERNET : PointsAdProblem.LOAD_FAILED;
        MutableStateFlow<PointsUiState> $this$update$iv = this._uiState;
        while (!$this$update$iv.compareAndSet((Object)var3_3, (Object)(nextValue$iv = PointsUiState.copy$default$6f433efb(pointsUiState = (PointsUiState)(prevValue$iv = $this$update$iv.getValue()), 0, null, null, false, 0, false, false, false, null, problem, null, false, false, false, 15871)))) {
        }
    }

    /*
     * WARNING - void declaration
     */
    public final void dismissAdProblem() {
        PointsUiState pointsUiState;
        void var2_2;
        MutableStateFlow<PointsUiState> $this$update$iv = this._uiState;
        do {
            Object prevValue$iv = $this$update$iv.getValue();
            pointsUiState = (PointsUiState)prevValue$iv;
            PointsUiState nextValue$iv = PointsUiState.copy$default$6f433efb(pointsUiState, 0, null, null, false, 0, false, false, false, null, null, null, false, false, false, 15871);
        } while (!$this$update$iv.compareAndSet((Object)var2_2, (Object)pointsUiState));
    }

    /*
     * WARNING - void declaration
     */
    private boolean onAdLoadingStarted() {
        void var3_5;
        void var2_4;
        PointsUiState state2 = (PointsUiState)this._uiState.getValue();
        if (!state2.isServerStatusLoaded() || !state2.getCanEarnPoint() || state2.isDailyLimitReached() || state2.getCooldownSeconds() > 0 || state2.isEarning() || state2.isAdLoading()) {
            void this_$iv$iv;
            Logger $this$iv = this.log;
            $this$iv.getTag();
            $this$iv = (BaseLogger)$this$iv;
            Severity severity$iv$iv = Severity.Warn;
            this_$iv$iv.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv);
            return false;
        }
        this.rewardSubmittedForCurrentAd = false;
        MutableStateFlow<PointsUiState> $this$update$iv = this._uiState;
        do {
            Object prevValue$iv = $this$update$iv.getValue();
            PointsUiState it = (PointsUiState)prevValue$iv;
            AdLoadStage adLoadStage = AdLoadStage.PREPARING;
            PointsUiState nextValue$iv = PointsUiState.copy$default$6f433efb(it, 0, null, null, false, 0, false, false, true, adLoadStage, null, null, false, false, false, 14431);
        } while (!$this$update$iv.compareAndSet((Object)var2_4, (Object)var3_5));
        return true;
    }

    /*
     * WARNING - void declaration
     */
    public final void onAdDismissed() {
        void var3_3;
        void var2_2;
        Job job2 = this.adPreparationJob;
        if (job2 != null) {
            Job.cancel$default((Job)job2, null, (int)1, null);
        }
        this.adPreparationJob = null;
        MutableStateFlow<PointsUiState> $this$update$iv = this._uiState;
        do {
            Object prevValue$iv;
            PointsUiState it;
            boolean bl = (it = (PointsUiState)(prevValue$iv = $this$update$iv.getValue())).isServerStatusLoaded() && it.getCooldownSeconds() <= 0 && !it.isEarning() && !it.isDailyLimitReached();
            PointsUiState nextValue$iv = PointsUiState.copy$default$6f433efb(it, 0, null, null, false, 0, bl, false, false, null, null, null, false, false, false, 15967);
        } while (!$this$update$iv.compareAndSet((Object)var2_2, (Object)var3_3));
        if (!((PointsUiState)this._uiState.getValue()).isServerStatusLoaded() && !((PointsUiState)this._uiState.getValue()).isEarning()) {
            this.refreshPoints(false);
        }
    }

    /*
     * WARNING - void declaration
     */
    public final void onAdRewarded() {
        PointsUiState pointsUiState;
        void var2_2;
        PointsUiState state2 = (PointsUiState)this._uiState.getValue();
        if (this.rewardSubmittedForCurrentAd || !state2.isServerStatusLoaded() || state2.isDailyLimitReached() || state2.isEarning() || state2.getCooldownSeconds() > 0) {
            return;
        }
        this.rewardSubmittedForCurrentAd = true;
        MutableStateFlow<PointsUiState> $this$update$iv = this._uiState;
        do {
            Object prevValue$iv = $this$update$iv.getValue();
            pointsUiState = (PointsUiState)prevValue$iv;
            PointsUiState nextValue$iv = PointsUiState.copy$default$6f433efb(pointsUiState, 0, null, null, false, 0, false, true, false, null, null, null, false, false, false, 15263);
        } while (!$this$update$iv.compareAndSet((Object)var2_2, (Object)pointsUiState));
        BuildersKt.launch$default((CoroutineScope)this.applicationScope, null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, null){
            private int label;
            private /* synthetic */ PointsViewModel this$0;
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
                var2_3 /* !! */  = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)$result);
                        this.label = 1;
                        v0 = PointsViewModel.access$getAuthRepository$p(this.this$0).earnPoint-IoAF18A((Continuation<? super Result<PointsStatus>>)((Continuation)this));
                        if (v0 == var2_3 /* !! */ ) {
                            return var2_3 /* !! */ ;
                        }
                        ** GOTO lbl13
                    }
                    case 1: {
                        ResultKt.throwOnFailure((Object)$result);
                        v0 = ((Result)$result).unbox-impl();
lbl13:
                        // 2 sources

                        $result = v0;
                        var2_3 /* !! */  = this.this$0;
                        if (Result.isSuccess-impl((Object)$result)) {
                            status = (PointsStatus)$result;
                            user = status.getUser();
                            $this$iv = PointsViewModel.access$getLog$p((PointsViewModel)var2_3 /* !! */ );
                            $this$iv.getTag();
                            $this$iv = (BaseLogger)$this$iv;
                            severity$iv$iv = Severity.Info;
                            if (this_$iv$iv.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv) <= 0) {
                                "\u2705 Punto ganado \u2014 total: " + user.getPointKawaii();
                            }
                            PointsViewModel.access$getSessionManager$p((PointsViewModel)var2_3 /* !! */ ).updateCurrentUser(user);
                            PointsViewModel.access$getServerCooldown$p((PointsViewModel)var2_3 /* !! */ ).start(status.getCooldownSeconds());
                            $this$update$iv = PointsViewModel.access$get_uiState$p((PointsViewModel)var2_3 /* !! */ );
                            do {
                                prevValue$iv = $this$update$iv.getValue();
                                it = (PointsUiState)prevValue$iv;
                                severity$iv$iv = user.getPointKawaii();
                                var9_16 = status.getEarnedToday();
                                var10_17 = status.getDailyLimit();
                                var11_19 = RangesKt.coerceAtLeast((int)status.getCooldownSeconds(), (int)0);
                                var12_21 = user.isPremium() > 0;
                                var13_22 = status.isDailyLimitReached();
                            } while (!$this$update$iv.compareAndSet(prevValue$iv, (Object)(nextValue$iv = PointsUiState.copy$default$6f433efb(it, severity$iv$iv, Boxing.boxInt((int)var9_16), Boxing.boxInt((int)var10_17), false, var11_19, false, false, false, null, null, "\u00a1+1 Punto Kawaii!", var12_21 != false, var13_22 != false, true, 936))));
                            PointsViewModel.access$startLocalCooldownLoop((PointsViewModel)var2_3 /* !! */ );
                        }
                        var2_3 /* !! */  = this.this$0;
                        v1 = Result.exceptionOrNull-impl((Object)$result);
                        if (v1 != null) {
                            status = v1;
                            error = v1;
                            $this$iv = PointsViewModel.access$getLog$p((PointsViewModel)var2_3 /* !! */ );
                            $this$iv.getTag();
                            $this$iv = (BaseLogger)$this$iv;
                            severity$iv$iv = Severity.Error;
                            this_$iv$iv.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv);
                            v2 = error.getMessage();
                            if (v2 == null) {
                                v2 = "";
                            }
                            diagnosticMessage = v2;
                            userMessage = ApiErrorPolicyKt.toUserFacingMessage(error, "No se pudo acreditar el punto");
                            apiError = error instanceof ApiException != false ? (ApiException)error : null;
                            isDailyLimitError = (apiError != null ? apiError.getDailyLimit() : null) != null && apiError.getEarnedToday() != null && apiError.getLeftToday() != null ? apiError.getDailyLimit() > 0 && apiError.getEarnedToday() >= apiError.getDailyLimit() && apiError.getLeftToday() <= 0 : StringsKt.contains((CharSequence)diagnosticMessage, (CharSequence)"L\u00edmite diario", (boolean)true);
                            serverCooldown = RangesKt.coerceAtLeast((int)PointsViewModel.access$extractCooldownFromError((PointsViewModel)var2_3 /* !! */ , error), (int)0);
                            $this$update$iv = PointsViewModel.access$get_uiState$p((PointsViewModel)var2_3 /* !! */ );
                            do {
                                prevValue$iv = $this$update$iv.getValue();
                                it = (PointsUiState)prevValue$iv;
                                v3 /* !! */  = apiError;
                                if (v3 /* !! */  == null || (v3 /* !! */  = v3 /* !! */ .getEarnedToday()) == null) {
                                    v3 /* !! */  = var13_23 /* !! */  = it.getEarnedToday();
                                }
                                if ((v4 /* !! */  = apiError) == null || (v4 /* !! */  = v4 /* !! */ .getDailyLimit()) == null) {
                                    v4 /* !! */  = it.getDailyLimit();
                                }
                                var9_15 /* !! */  = v4 /* !! */ ;
                                error = Math.max(it.getCooldownSeconds(), serverCooldown);
                                var4_6 = isDailyLimitError != false || it.isDailyLimitReached() != false;
                                var12_21 = it.isServerStatusLoaded() != false && it.isAdLoading() == false && isDailyLimitError == false && it.isDailyLimitReached() == false && Math.max(it.getCooldownSeconds(), serverCooldown) <= 0;
                                nextValue$iv = PointsUiState.copy$default$6f433efb(it, 0, (Integer)var13_23 /* !! */ , (Integer)var9_15 /* !! */ , false, error, var12_21 != false, false, false, null, null, userMessage, false, var4_6 != false, false, 11145);
                            } while (!$this$update$iv.compareAndSet(prevValue$iv, (Object)var1_1));
                            if (serverCooldown > 0) {
                                PointsViewModel.access$getServerCooldown$p((PointsViewModel)var2_3 /* !! */ ).start(serverCooldown);
                                PointsViewModel.access$startLocalCooldownLoop((PointsViewModel)var2_3 /* !! */ );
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

    private final void startLocalCooldownLoop() {
        Job job2 = this.countdownJob;
        if (job2 != null) {
            Job.cancel$default((Job)job2, null, (int)1, null);
        }
        this.countdownJob = BuildersKt.launch$default((CoroutineScope)ViewModelKt.getViewModelScope((ViewModel)this), null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, null){
            private int I$0;
            private int I$1;
            private int label;
            private /* synthetic */ PointsViewModel this$0;
            {
                void var2_2;
                void var1_1;
                this.this$0 = var1_1;
                super(2, (Continuation)var2_2);
            }

            /*
             * WARNING - void declaration
             * Enabled aggressive block sorting
             */
            public final Object invokeSuspend(Object $result) {
                int hadServerCooldown;
                Object object = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)$result);
                        hadServerCooldown = 0;
                        break;
                    }
                    case 1: {
                        void var1_1;
                        hadServerCooldown = this.I$0;
                        ResultKt.throwOnFailure((Object)var1_1);
                        break;
                    }
                    default: {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                }
                do {
                    void var1_2;
                    PointsUiState it;
                    PointsUiState nextValue$iv;
                    Object prevValue$iv;
                    int remaining;
                    if ((remaining = PointsViewModel.access$calculateRemainingCooldownSeconds(this.this$0)) > 0) {
                        hadServerCooldown = 1;
                    }
                    MutableStateFlow $this$update$iv = PointsViewModel.access$get_uiState$p(this.this$0);
                    while (!$this$update$iv.compareAndSet(prevValue$iv, (Object)(nextValue$iv = PointsUiState.copy$default$6f433efb(it, 0, null, null, false, remaining, (it = (PointsUiState)(prevValue$iv = $this$update$iv.getValue())).isServerStatusLoaded() && remaining <= 0 && !it.isEarning() && !it.isAdLoading() && !it.isDailyLimitReached(), false, false, null, null, null, false, false, false, 16335)))) {
                    }
                    if (remaining <= 0) {
                        if (hadServerCooldown == 0) return Unit.INSTANCE;
                        $this$update$iv = PointsViewModel.access$get_uiState$p(this.this$0);
                        do {
                            prevValue$iv = $this$update$iv.getValue();
                            nextValue$iv = (PointsUiState)prevValue$iv;
                        } while (!$this$update$iv.compareAndSet(prevValue$iv, (Object)(nextValue$iv = PointsUiState.copy$default$6f433efb(nextValue$iv, 0, null, null, false, 0, false, false, false, null, null, null, false, false, false, 8159))));
                        PointsViewModel.access$refreshPoints(this.this$0, false);
                        return Unit.INSTANCE;
                    }
                    this.I$0 = hadServerCooldown;
                    this.I$1 = var1_2;
                    this.label = 1;
                } while (DelayKt.delay((long)1000L, (Continuation)((Continuation)this)) != object);
                return object;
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

    private final int calculateRemainingCooldownSeconds() {
        return this.serverCooldown.remainingSeconds();
    }

    /*
     * WARNING - void declaration
     */
    public final void clearMessage() {
        PointsUiState pointsUiState;
        void var2_2;
        MutableStateFlow<PointsUiState> $this$update$iv = this._uiState;
        do {
            Object prevValue$iv = $this$update$iv.getValue();
            pointsUiState = (PointsUiState)prevValue$iv;
            PointsUiState nextValue$iv = PointsUiState.copy$default$6f433efb(pointsUiState, 0, null, null, false, 0, false, false, false, null, null, null, false, false, false, 15359);
        } while (!$this$update$iv.compareAndSet((Object)var2_2, (Object)pointsUiState));
    }

    private static int extractCooldownFromError(Throwable error2) {
        Throwable throwable;
        Integer n;
        ApiException apiException = error2 instanceof ApiException ? (ApiException)error2 : null;
        if (apiException != null && (n = apiException.getCooldownSeconds()) != null) {
            int error2 = ((Number)n).intValue();
            return error2;
        }
        String string2 = throwable.getMessage();
        if (string2 == null) {
            return 0;
        }
        String message = string2;
        n = new Regex("Espera (\\d+)s");
        Object object = Regex.find$default((Regex)n, (CharSequence)((CharSequence)((Object)apiException)), (int)0, (int)2, null);
        if (object != null && (object = object.getGroupValues()) != null && (object = (String)object.get(1)) != null && (object = StringsKt.toIntOrNull((String)object)) != null) {
            return (Integer)object;
        }
        return 0;
    }

    private final Object applyServerStatus$33ac70cf$20863be0(PointsStatus status, String message) {
        boolean bl;
        boolean bl2;
        int n;
        int n2;
        int n3;
        int n4;
        PointsUiState it;
        PointsUiState nextValue$iv;
        Object prevValue$iv;
        User user = status.getUser();
        this.sessionManager.updateCurrentUser(user);
        this.serverCooldown.start(status.getCooldownSeconds());
        MutableStateFlow<PointsUiState> $this$update$iv = this._uiState;
        do {
            prevValue$iv = $this$update$iv.getValue();
            it = (PointsUiState)prevValue$iv;
            n4 = user.getPointKawaii();
            n3 = status.getEarnedToday();
            n2 = status.getDailyLimit();
            n = RangesKt.coerceAtLeast((int)status.getCooldownSeconds(), (int)0);
            bl2 = user.isPremium() > 0;
            bl = status.isDailyLimitReached();
        } while (!$this$update$iv.compareAndSet(prevValue$iv, (Object)(nextValue$iv = PointsUiState.copy$default$6f433efb(it, n4, Boxing.boxInt((int)n3), Boxing.boxInt((int)n2), false, n, false, false, false, null, null, message, bl2, bl, true, 992))));
        this.startLocalCooldownLoop();
        return Unit.INSTANCE;
    }

    public static final /* synthetic */ AuthRepository access$getAuthRepository$p(PointsViewModel $this) {
        return $this.authRepository;
    }

    /*
     * WARNING - void declaration
     */
    public static final /* synthetic */ Object access$applyServerStatus$2843fa55(PointsViewModel $this, PointsStatus status, String message, refreshPoints.4 $completion) {
        boolean bl;
        boolean bl2;
        void var2_2;
        int n;
        int n2;
        int n3;
        int n4;
        PointsUiState pointsUiState;
        Object object;
        void var1_1;
        PointsViewModel pointsViewModel = $this;
        User user = var1_1.getUser();
        pointsViewModel.sessionManager.updateCurrentUser(user);
        pointsViewModel.serverCooldown.start(var1_1.getCooldownSeconds());
        MutableStateFlow<PointsUiState> mutableStateFlow = pointsViewModel._uiState;
        do {
            object = mutableStateFlow.getValue();
            pointsUiState = (PointsUiState)object;
            n4 = user.getPointKawaii();
            n3 = var1_1.getEarnedToday();
            n2 = var1_1.getDailyLimit();
            n = RangesKt.coerceAtLeast((int)var1_1.getCooldownSeconds(), (int)0);
            bl2 = user.isPremium() > 0;
            bl = var1_1.isDailyLimitReached();
        } while (!mutableStateFlow.compareAndSet(object, (Object)(pointsUiState = PointsUiState.copy$default$6f433efb(pointsUiState, n4, Boxing.boxInt((int)n3), Boxing.boxInt((int)n2), false, n, false, false, false, null, null, (String)var2_2, bl2, bl, true, 992))));
        pointsViewModel.startLocalCooldownLoop();
        return Unit.INSTANCE;
    }

    public static final /* synthetic */ Logger access$getLog$p(PointsViewModel $this) {
        return $this.log;
    }

    public static final /* synthetic */ Function1 access$getCheckAdConnection$p(PointsViewModel $this) {
        return $this.checkAdConnection;
    }

    public static final /* synthetic */ void access$setAdPreparationJob$p(PointsViewModel $this, Job job2) {
        $this.adPreparationJob = null;
    }

    public static final /* synthetic */ NetworkMonitor access$getNetworkMonitor$p(PointsViewModel $this) {
        return $this.networkMonitor;
    }

    public static final /* synthetic */ ElapsedCountdown access$getServerCooldown$p(PointsViewModel $this) {
        return $this.serverCooldown;
    }

    public static final /* synthetic */ void access$startLocalCooldownLoop(PointsViewModel $this) {
        $this.startLocalCooldownLoop();
    }

    public static final /* synthetic */ int access$extractCooldownFromError(PointsViewModel $this, Throwable error) {
        Integer n;
        Throwable throwable = error;
        Object object = throwable instanceof ApiException ? (ApiException)throwable : null;
        if (object != null && (n = ((ApiException)object).getCooldownSeconds()) != null) {
            int n2 = ((Number)n).intValue();
            return n2;
        }
        String string2 = throwable.getMessage();
        if (string2 == null) {
            return 0;
        }
        n = new Regex("Espera (\\d+)s");
        object = string2;
        Object object2 = Regex.find$default((Regex)n, (CharSequence)((CharSequence)object), (int)0, (int)2, null);
        if (object2 != null && (object2 = object2.getGroupValues()) != null && (object2 = (String)object2.get(1)) != null && (object2 = StringsKt.toIntOrNull((String)object2)) != null) {
            return (Integer)object2;
        }
        return 0;
    }

    public static final /* synthetic */ int access$calculateRemainingCooldownSeconds(PointsViewModel $this) {
        PointsViewModel pointsViewModel = $this;
        return pointsViewModel.serverCooldown.remainingSeconds();
    }
}

