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
import com.darkdeveloper.kawaiianimes.data.security.AdBlockDetector_desktopKt;
import com.darkdeveloper.kawaiianimes.data.session.SessionManager;
import com.darkdeveloper.kawaiianimes.data.session.SessionState;
import com.darkdeveloper.kawaiianimes.data.time.ElapsedCountdown;
import com.darkdeveloper.kawaiianimes.data.time.ElapsedTime_desktopKt;
import com.darkdeveloper.kawaiianimes.di.ApplicationScope;
import com.darkdeveloper.kawaiianimes.domain.model.PointsStatus;
import com.darkdeveloper.kawaiianimes.domain.model.User;
import com.darkdeveloper.kawaiianimes.domain.repository.AuthRepository;
import com.darkdeveloper.kawaiianimes.domain.service.NetworkMonitor;
import java.util.List;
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
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendFunction;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.TimeoutKt;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: PointsViewModel.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/points/PointsViewModel.class */
@StabilityInferred(parameters = 0)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000\u009a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001BW\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u001e\b\u0002\u0010\n\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\u000b\u0012\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0006\u0010%\u001a\u00020&J\u0010\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020\rH\u0002J\b\u0010(\u001a\u00020&H\u0014J\u0014\u0010)\u001a\u00020&2\f\u0010*\u001a\b\u0012\u0004\u0012\u00020&0\u0010J\u000e\u0010+\u001a\u00020&2\u0006\u0010,\u001a\u00020-J\u0006\u0010.\u001a\u00020&J\u0006\u0010/\u001a\u00020&J\u0006\u00100\u001a\u00020\rJ\u0006\u00101\u001a\u00020&J\u0006\u00102\u001a\u00020&J\b\u00103\u001a\u00020&H\u0002J\b\u00104\u001a\u000205H\u0002J\u0006\u00106\u001a\u00020&J\u0010\u00107\u001a\u0002052\u0006\u00108\u001a\u000209H\u0002J \u0010:\u001a\u00020&2\u0006\u0010;\u001a\u00020<2\b\u0010=\u001a\u0004\u0018\u00010>H\u0082@¢\u0006\u0002\u0010?R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R&\u0010\n\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\u000bX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0014R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u001b¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u001fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010 \u001a\u0004\u0018\u00010\u001fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020$X\u0082\u0004¢\u0006\u0002\n\u0000Ê\u0001\f\bA\u0012\b\bB\u0012\u0004\b\u0003\u0010\u0000¨\u0006@"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/points/PointsViewModel;", "Landroidx/lifecycle/ViewModel;", "authRepository", "Lcom/darkdeveloper/kawaiianimes/domain/repository/AuthRepository;", "sessionManager", "Lcom/darkdeveloper/kawaiianimes/data/session/SessionManager;", "applicationScope", "Lcom/darkdeveloper/kawaiianimes/di/ApplicationScope;", "networkMonitor", "Lcom/darkdeveloper/kawaiianimes/domain/service/NetworkMonitor;", "checkAdConnection", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "", "", "elapsedNow", "Lkotlin/Function0;", "", "<init>", "(Lcom/darkdeveloper/kawaiianimes/domain/repository/AuthRepository;Lcom/darkdeveloper/kawaiianimes/data/session/SessionManager;Lcom/darkdeveloper/kawaiianimes/di/ApplicationScope;Lcom/darkdeveloper/kawaiianimes/domain/service/NetworkMonitor;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)V", "Lkotlin/jvm/functions/Function1;", "log", "Lco/touchlab/kermit/Logger;", "_uiState", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/darkdeveloper/kawaiianimes/ui/points/PointsUiState;", "uiState", "Lkotlinx/coroutines/flow/StateFlow;", "getUiState", "()Lkotlinx/coroutines/flow/StateFlow;", "countdownJob", "Lkotlinx/coroutines/Job;", "adPreparationJob", "initialServerStatusRequested", "rewardSubmittedForCurrentAd", "serverCooldown", "Lcom/darkdeveloper/kawaiianimes/data/time/ElapsedCountdown;", "refreshPoints", "", "showSuccessMessage", "onCleared", "requestAd", "loadAd", "onAdLoadStageChanged", "stage", "Lcom/darkdeveloper/kawaiianimes/data/ads/AdLoadStage;", "onAdFailed", "dismissAdProblem", "onAdLoadingStarted", "onAdDismissed", "onAdRewarded", "startLocalCooldownLoop", "calculateRemainingCooldownSeconds", "", "clearMessage", "extractCooldownFromError", "error", "", "applyServerStatus", "status", "Lcom/darkdeveloper/kawaiianimes/domain/model/PointsStatus;", "message", "", "(Lcom/darkdeveloper/kawaiianimes/domain/model/PointsStatus;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@SourceDebugExtension({"SMAP\nPointsViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PointsViewModel.kt\ncom/darkdeveloper/kawaiianimes/ui/points/PointsViewModel\n+ 2 Logger.kt\nco/touchlab/kermit/Logger\n+ 3 BaseLogger.kt\nco/touchlab/kermit/BaseLogger\n+ 4 StateFlow.kt\nkotlinx/coroutines/flow/StateFlowKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,432:1\n102#2,2:433\n104#2:444\n102#2,2:460\n104#2:471\n133#2,2:487\n135#2:498\n31#3,9:435\n31#3,9:462\n31#3,9:489\n230#4,5:445\n230#4,5:450\n230#4,5:455\n230#4,5:472\n230#4,5:477\n230#4,5:482\n230#4,5:499\n230#4,5:504\n230#4,5:509\n230#4,5:514\n230#4,5:520\n1#5:519\n*S KotlinDebug\n*F\n+ 1 PointsViewModel.kt\ncom/darkdeveloper/kawaiianimes/ui/points/PointsViewModel\n*L\n88#1:433,2\n88#1:444\n174#1:460,2\n174#1:471\n241#1:487,2\n241#1:498\n88#1:435,9\n174#1:462,9\n241#1:489,9\n134#1:445,5\n139#1:450,5\n147#1:455,5\n210#1:472,5\n221#1:477,5\n225#1:482,5\n245#1:499,5\n259#1:504,5\n288#1:509,5\n396#1:514,5\n415#1:520,5\n*E\n"})
public final class PointsViewModel extends ViewModel {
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

    private PointsViewModel(AuthRepository authRepository, SessionManager sessionManager, ApplicationScope applicationScope, NetworkMonitor networkMonitor, Function1<? super Continuation<? super Boolean>, ? extends Object> function1, Function0<Long> function0) {
        Intrinsics.checkNotNullParameter(authRepository, "authRepository");
        Intrinsics.checkNotNullParameter(sessionManager, "sessionManager");
        Intrinsics.checkNotNullParameter(applicationScope, "applicationScope");
        Intrinsics.checkNotNullParameter(networkMonitor, "networkMonitor");
        Intrinsics.checkNotNullParameter(function1, "checkAdConnection");
        Intrinsics.checkNotNullParameter(function0, "elapsedNow");
        this.authRepository = authRepository;
        this.sessionManager = sessionManager;
        this.applicationScope = applicationScope;
        this.networkMonitor = networkMonitor;
        this.checkAdConnection = function1;
        this.log = Logger.Companion.withTag("PointsVM");
        this._uiState = StateFlowKt.MutableStateFlow(new PointsUiState(0, null, null, false, 0, false, false, false, null, null, null, false, false, false, 16383));
        this.uiState = FlowKt.asStateFlow(this._uiState);
        this.serverCooldown = new ElapsedCountdown(function0);
        BaseLogger baseLogger = this.log;
        baseLogger.getTag();
        BaseLogger this_$iv$iv = baseLogger;
        this_$iv$iv.getConfig().getMinSeverity().compareTo(Severity.Info);
        BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass4(null), 3, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.points.PointsViewModel$1, reason: invalid class name */
    /* JADX INFO: compiled from: PointsViewModel.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/points/PointsViewModel$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
    public static final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements SuspendFunction, Function1<Continuation<? super Boolean>, Object> {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        AnonymousClass1() {
            super(1, AdBlockDetector_desktopKt.class, "isDomainBlocked", "isDomainBlocked(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 1);
        }

        private static Object invoke(Continuation<? super Boolean> continuation) {
            return Boxing.boxBoolean(false);
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object $completion) {
            return Boxing.boxBoolean(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.points.PointsViewModel$2, reason: invalid class name */
    /* JADX INFO: compiled from: PointsViewModel.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/points/PointsViewModel$2.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
    public static final /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements Function0<Long> {
        public static final AnonymousClass2 INSTANCE = new AnonymousClass2();

        AnonymousClass2() {
            super(0, ElapsedTime_desktopKt.class, "elapsedRealtimeMillis", "elapsedRealtimeMillis()J", 1);
        }

        private static Long invoke() {
            return Long.valueOf(ElapsedTime_desktopKt.elapsedRealtimeMillis());
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final /* bridge */ /* synthetic */ Object m1591invoke() {
            return Long.valueOf(ElapsedTime_desktopKt.elapsedRealtimeMillis());
        }
    }

    public /* synthetic */ PointsViewModel(AuthRepository authRepository, SessionManager sessionManager, ApplicationScope applicationScope, NetworkMonitor networkMonitor, Function1 function1, Function0 function0, int i) {
        this(authRepository, sessionManager, applicationScope, networkMonitor, AnonymousClass1.INSTANCE, AnonymousClass2.INSTANCE);
    }

    public final StateFlow<PointsUiState> getUiState() {
        return this.uiState;
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.points.PointsViewModel$4, reason: invalid class name */
    /* JADX INFO: compiled from: PointsViewModel.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/points/PointsViewModel$4.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
    @DebugMetadata(f = "PointsViewModel.kt", l = {91}, nl = {-1}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.points.PointsViewModel$4", v = 2)
    static final class AnonymousClass4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private int label;

        AnonymousClass4(Continuation<? super AnonymousClass4> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            return PointsViewModel.this.new AnonymousClass4(continuation);
        }

        private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
            return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        public final Object invokeSuspend(Object $result) throws KotlinNothingValueException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    StateFlow<SessionState> sessionState = PointsViewModel.this.sessionManager.getSessionState();
                    final PointsViewModel pointsViewModel = PointsViewModel.this;
                    this.label = 1;
                    if (sessionState.collect(new FlowCollector() { // from class: com.darkdeveloper.kawaiianimes.ui.points.PointsViewModel.4.1
                        private Object emit$1a7ade52$768bd783(SessionState session) {
                            Object prevValue$iv;
                            Object nextValue$iv;
                            Object prevValue$iv2;
                            Object nextValue$iv2;
                            if (session instanceof SessionState.LoggedIn) {
                                User user = ((SessionState.LoggedIn) session).getUser();
                                MutableStateFlow $this$update$iv = pointsViewModel._uiState;
                                do {
                                    prevValue$iv2 = $this$update$iv.getValue();
                                    nextValue$iv2 = PointsUiState.copy$default$6f433efb((PointsUiState) prevValue$iv2, user.getPointKawaii(), null, null, false, 0, false, false, false, null, null, null, user.isPremium() > 0, false, false, 14334);
                                } while (!$this$update$iv.compareAndSet(prevValue$iv2, nextValue$iv2));
                                if (!pointsViewModel.initialServerStatusRequested) {
                                    pointsViewModel.initialServerStatusRequested = true;
                                    pointsViewModel.refreshPoints(false);
                                }
                            } else {
                                MutableStateFlow $this$update$iv2 = pointsViewModel._uiState;
                                do {
                                    prevValue$iv = $this$update$iv2.getValue();
                                    nextValue$iv = PointsUiState.copy$default$6f433efb((PointsUiState) prevValue$iv, 0, null, null, false, 0, false, false, false, null, null, null, false, false, false, 6104);
                                } while (!$this$update$iv2.compareAndSet(prevValue$iv, nextValue$iv));
                            }
                            return Unit.INSTANCE;
                        }

                        public final /* bridge */ /* synthetic */ Object emit(Object value, Continuation $completion) {
                            Object value2;
                            Object value3;
                            SessionState sessionState2 = (SessionState) value;
                            if (sessionState2 instanceof SessionState.LoggedIn) {
                                User user = ((SessionState.LoggedIn) sessionState2).getUser();
                                MutableStateFlow mutableStateFlow = pointsViewModel._uiState;
                                do {
                                    value3 = mutableStateFlow.getValue();
                                } while (!mutableStateFlow.compareAndSet(value3, PointsUiState.copy$default$6f433efb((PointsUiState) value3, user.getPointKawaii(), null, null, false, 0, false, false, false, null, null, null, user.isPremium() > 0, false, false, 14334)));
                                if (!pointsViewModel.initialServerStatusRequested) {
                                    pointsViewModel.initialServerStatusRequested = true;
                                    pointsViewModel.refreshPoints(false);
                                }
                            } else {
                                MutableStateFlow mutableStateFlow2 = pointsViewModel._uiState;
                                do {
                                    value2 = mutableStateFlow2.getValue();
                                } while (!mutableStateFlow2.compareAndSet(value2, PointsUiState.copy$default$6f433efb((PointsUiState) value2, 0, null, null, false, 0, false, false, false, null, null, null, false, false, false, 6104)));
                            }
                            return Unit.INSTANCE;
                        }
                    }, (Continuation) this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    ResultKt.throwOnFailure($result);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            throw new KotlinNothingValueException();
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
        }
    }

    public final void refreshPoints() {
        refreshPoints(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void refreshPoints(boolean showSuccessMessage) {
        Object prevValue$iv;
        Object nextValue$iv;
        Object prevValue$iv2;
        Object nextValue$iv2;
        Object prevValue$iv3;
        Object nextValue$iv3;
        if (((PointsUiState) this._uiState.getValue()).isRefreshingPoints() || ((PointsUiState) this._uiState.getValue()).isEarning() || ((PointsUiState) this._uiState.getValue()).isAdLoading()) {
            return;
        }
        if (!this.sessionManager.isLoggedIn()) {
            MutableStateFlow<PointsUiState> mutableStateFlow = this._uiState;
            do {
                prevValue$iv3 = mutableStateFlow.getValue();
                nextValue$iv3 = PointsUiState.copy$default$6f433efb((PointsUiState) prevValue$iv3, 0, null, null, false, 0, false, false, false, null, null, "Inicia sesión para sincronizar tus puntos", false, false, false, 15359);
            } while (!mutableStateFlow.compareAndSet(prevValue$iv3, nextValue$iv3));
            return;
        }
        if (this.networkMonitor.isOfflineBeforePlayback()) {
            MutableStateFlow<PointsUiState> mutableStateFlow2 = this._uiState;
            do {
                prevValue$iv2 = mutableStateFlow2.getValue();
                nextValue$iv2 = PointsUiState.copy$default$6f433efb((PointsUiState) prevValue$iv2, 0, null, null, false, 0, false, false, false, null, null, "Sin conexión a internet. Activa el Wi-Fi o los datos móviles y vuelve a sincronizar.", false, false, false, 7127);
            } while (!mutableStateFlow2.compareAndSet(prevValue$iv2, nextValue$iv2));
            return;
        }
        MutableStateFlow<PointsUiState> mutableStateFlow3 = this._uiState;
        do {
            prevValue$iv = mutableStateFlow3.getValue();
            nextValue$iv = PointsUiState.copy$default$6f433efb((PointsUiState) prevValue$iv, 0, null, null, true, 0, false, false, false, null, null, null, false, false, false, 15351);
        } while (!mutableStateFlow3.compareAndSet(prevValue$iv, nextValue$iv));
        BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new C04444(showSuccessMessage, null), 3, (Object) null);
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.points.PointsViewModel$refreshPoints$4, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: PointsViewModel.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/points/PointsViewModel$refreshPoints$4.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
    @DebugMetadata(f = "PointsViewModel.kt", l = {149, 151}, nl = {150, 155}, i = {1}, s = {"L$1"}, n = {"status"}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.points.PointsViewModel$refreshPoints$4", v = 2)
    @SourceDebugExtension({"SMAP\nPointsViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PointsViewModel.kt\ncom/darkdeveloper/kawaiianimes/ui/points/PointsViewModel$refreshPoints$4\n+ 2 Logger.kt\nco/touchlab/kermit/Logger\n+ 3 BaseLogger.kt\nco/touchlab/kermit/BaseLogger\n+ 4 StateFlow.kt\nkotlinx/coroutines/flow/StateFlowKt\n*L\n1#1,432:1\n164#2,2:433\n166#2:444\n31#3,9:435\n230#4,5:445\n*S KotlinDebug\n*F\n+ 1 PointsViewModel.kt\ncom/darkdeveloper/kawaiianimes/ui/points/PointsViewModel$refreshPoints$4\n*L\n157#1:433,2\n157#1:444\n157#1:435,9\n158#1:445,5\n*E\n"})
    static final class C04444 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private Object L$0;
        private Object L$1;
        private int label;
        private /* synthetic */ boolean $showSuccessMessage;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C04444(boolean $showSuccessMessage, Continuation<? super C04444> continuation) {
            super(2, continuation);
            this.$showSuccessMessage = $showSuccessMessage;
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            return PointsViewModel.this.new C04444(this.$showSuccessMessage, continuation);
        }

        private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
            return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:11:0x0063  */
        /* JADX WARN: Code duplicated, block: B:13:0x0070  */
        /* JADX WARN: Code duplicated, block: B:14:0x0075  */
        /* JADX WARN: Code duplicated, block: B:17:0x0092  */
        /* JADX WARN: Code duplicated, block: B:22:0x00b3  */
        public final Object invokeSuspend(Object $result) {
            Object obj;
            Object objMo242getPointsStatusIoAF18A;
            PointsViewModel pointsViewModel;
            Throwable error;
            MutableStateFlow $this$update$iv;
            Object prevValue$iv;
            Object nextValue$iv;
            PointsViewModel pointsViewModel2;
            boolean z;
            PointsStatus status;
            String str;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    objMo242getPointsStatusIoAF18A = PointsViewModel.this.authRepository.mo242getPointsStatusIoAF18A((Continuation) this);
                    if (objMo242getPointsStatusIoAF18A == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    obj = objMo242getPointsStatusIoAF18A;
                    pointsViewModel2 = PointsViewModel.this;
                    z = this.$showSuccessMessage;
                    if (Result.isSuccess-impl(obj)) {
                        status = (PointsStatus) obj;
                        if (z) {
                            str = "Puntos actualizados";
                        } else {
                            str = null;
                        }
                        this.L$0 = obj;
                        this.L$1 = SpillingKt.nullOutSpilledVariable(status);
                        this.label = 2;
                        if (PointsViewModel.access$applyServerStatus$2843fa55(pointsViewModel2, status, str, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                    pointsViewModel = PointsViewModel.this;
                    error = Result.exceptionOrNull-impl(obj);
                    if (error != null) {
                        BaseLogger baseLogger = pointsViewModel.log;
                        baseLogger.getTag();
                        BaseLogger this_$iv$iv = baseLogger;
                        this_$iv$iv.getConfig().getMinSeverity().compareTo(Severity.Error);
                        $this$update$iv = pointsViewModel._uiState;
                        do {
                            prevValue$iv = $this$update$iv.getValue();
                            PointsUiState it = (PointsUiState) prevValue$iv;
                            nextValue$iv = PointsUiState.copy$default$6f433efb(it, 0, null, null, false, 0, false, false, false, null, null, ApiErrorPolicyKt.toUserFacingMessage(error, "No se pudieron actualizar los puntos"), false, false, false, 7127);
                        } while (!$this$update$iv.compareAndSet(prevValue$iv, nextValue$iv));
                    }
                    return Unit.INSTANCE;
                case 1:
                    ResultKt.throwOnFailure($result);
                    objMo242getPointsStatusIoAF18A = ((Result) $result).unbox-impl();
                    obj = objMo242getPointsStatusIoAF18A;
                    pointsViewModel2 = PointsViewModel.this;
                    z = this.$showSuccessMessage;
                    if (Result.isSuccess-impl(obj)) {
                        status = (PointsStatus) obj;
                        if (z) {
                            str = "Puntos actualizados";
                        } else {
                            str = null;
                        }
                        this.L$0 = obj;
                        this.L$1 = SpillingKt.nullOutSpilledVariable(status);
                        this.label = 2;
                        if (PointsViewModel.access$applyServerStatus$2843fa55(pointsViewModel2, status, str, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                    pointsViewModel = PointsViewModel.this;
                    error = Result.exceptionOrNull-impl(obj);
                    if (error != null) {
                        BaseLogger baseLogger2 = pointsViewModel.log;
                        baseLogger2.getTag();
                        BaseLogger this_$iv$iv2 = baseLogger2;
                        this_$iv$iv2.getConfig().getMinSeverity().compareTo(Severity.Error);
                        $this$update$iv = pointsViewModel._uiState;
                        do {
                            prevValue$iv = $this$update$iv.getValue();
                            PointsUiState it2 = (PointsUiState) prevValue$iv;
                            nextValue$iv = PointsUiState.copy$default$6f433efb(it2, 0, null, null, false, 0, false, false, false, null, null, ApiErrorPolicyKt.toUserFacingMessage(error, "No se pudieron actualizar los puntos"), false, false, false, 7127);
                        } while (!$this$update$iv.compareAndSet(prevValue$iv, nextValue$iv));
                    }
                    return Unit.INSTANCE;
                case 2:
                    obj = this.L$0;
                    ResultKt.throwOnFailure($result);
                    pointsViewModel = PointsViewModel.this;
                    error = Result.exceptionOrNull-impl(obj);
                    if (error != null) {
                        BaseLogger baseLogger3 = pointsViewModel.log;
                        baseLogger3.getTag();
                        BaseLogger this_$iv$iv3 = baseLogger3;
                        this_$iv$iv3.getConfig().getMinSeverity().compareTo(Severity.Error);
                        $this$update$iv = pointsViewModel._uiState;
                        do {
                            prevValue$iv = $this$update$iv.getValue();
                            PointsUiState it3 = (PointsUiState) prevValue$iv;
                            nextValue$iv = PointsUiState.copy$default$6f433efb(it3, 0, null, null, false, 0, false, false, false, null, null, ApiErrorPolicyKt.toUserFacingMessage(error, "No se pudieron actualizar los puntos"), false, false, false, 7127);
                        } while (!$this$update$iv.compareAndSet(prevValue$iv, nextValue$iv));
                    }
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
        }
    }

    protected final void onCleared() {
        super.onCleared();
        Job job = this.countdownJob;
        if (job != null) {
            Job.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        Job job2 = this.adPreparationJob;
        if (job2 != null) {
            Job.cancel$default(job2, (CancellationException) null, 1, (Object) null);
        }
        BaseLogger baseLogger = this.log;
        baseLogger.getTag();
        BaseLogger this_$iv$iv = baseLogger;
        this_$iv$iv.getConfig().getMinSeverity().compareTo(Severity.Info);
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.points.PointsViewModel$requestAd$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: PointsViewModel.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/points/PointsViewModel$requestAd$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
    @DebugMetadata(f = "PointsViewModel.kt", l = {187}, nl = {188}, i = {0}, s = {"L$0"}, n = {"$this$launch"}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.points.PointsViewModel$requestAd$1", v = 2)
    @SourceDebugExtension({"SMAP\nPointsViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PointsViewModel.kt\ncom/darkdeveloper/kawaiianimes/ui/points/PointsViewModel$requestAd$1\n+ 2 Logger.kt\nco/touchlab/kermit/Logger\n+ 3 BaseLogger.kt\nco/touchlab/kermit/BaseLogger\n+ 4 StateFlow.kt\nkotlinx/coroutines/flow/StateFlowKt\n*L\n1#1,432:1\n133#2,2:433\n135#2:444\n31#3,9:435\n230#4,5:445\n*S KotlinDebug\n*F\n+ 1 PointsViewModel.kt\ncom/darkdeveloper/kawaiianimes/ui/points/PointsViewModel$requestAd$1\n*L\n192#1:433,2\n192#1:444\n192#1:435,9\n201#1:445,5\n*E\n"})
    static final class C04451 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private int label;
        private /* synthetic */ Object L$0;
        private /* synthetic */ Function0<Unit> $loadAd;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C04451(Function0<Unit> function0, Continuation<? super C04451> continuation) {
            super(2, continuation);
            this.$loadAd = function0;
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            Continuation<Unit> c04451 = PointsViewModel.this.new C04451(this.$loadAd, continuation);
            c04451.L$0 = value;
            return c04451;
        }

        private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
            return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v21, types: [java.lang.Throwable] */
        /* JADX WARN: Type inference failed for: r0v22 */
        /* JADX WARN: Type inference failed for: r0v5, types: [int] */
        /* JADX WARN: Type inference failed for: r0v55, types: [boolean] */
        /* JADX WARN: Type inference failed for: r18v3 */
        /* JADX WARN: Type inference failed for: r18v5 */
        /* JADX WARN: Type inference failed for: r18v8 */
        public final Object invokeSuspend(Object $result) {
            ?? r18;
            Object prevValue$iv;
            Object nextValue$iv;
            Object objWithTimeoutOrNull;
            CoroutineScope $this$launch = (CoroutineScope) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            ?? AreEqual = this.label;
            try {
                switch (AreEqual) {
                    case 0:
                        ResultKt.throwOnFailure($result);
                        this.L$0 = $this$launch;
                        this.label = 1;
                        objWithTimeoutOrNull = TimeoutKt.withTimeoutOrNull(10000L, new PointsViewModel$requestAd$1$blocked$1(PointsViewModel.this, null), (Continuation) this);
                        if (objWithTimeoutOrNull == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        break;
                    case 1:
                        ResultKt.throwOnFailure($result);
                        objWithTimeoutOrNull = $result;
                        break;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AreEqual = Intrinsics.areEqual(objWithTimeoutOrNull, Boxing.boxBoolean(true));
                r18 = AreEqual;
            } catch (CancellationException e) {
                throw AreEqual;
            } catch (Exception error) {
                BaseLogger baseLogger = PointsViewModel.this.log;
                baseLogger.getTag();
                BaseLogger this_$iv$iv = baseLogger;
                this_$iv$iv.getConfig().getMinSeverity().compareTo(Severity.Warn);
                r18 = 0;
            }
            ?? r0 = r18;
            JobKt.ensureActive($this$launch.getCoroutineContext());
            PointsViewModel.this.adPreparationJob = null;
            if (PointsViewModel.this.networkMonitor.isOfflineBeforePlayback()) {
                PointsViewModel.this.onAdFailed();
            } else if (r0 != 0) {
                PointsViewModel.this.onAdDismissed();
                MutableStateFlow $this$update$iv = PointsViewModel.this._uiState;
                do {
                    prevValue$iv = $this$update$iv.getValue();
                    nextValue$iv = PointsUiState.copy$default$6f433efb((PointsUiState) prevValue$iv, 0, null, null, false, 0, false, false, false, null, PointsAdProblem.CONNECTION_BLOCKED, null, false, false, false, 15871);
                } while (!$this$update$iv.compareAndSet(prevValue$iv, nextValue$iv));
            } else {
                PointsViewModel.this.onAdLoadStageChanged(AdLoadStage.PREPARING);
                this.$loadAd.invoke();
            }
            return Unit.INSTANCE;
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
        }
    }

    public final void onAdLoadStageChanged(AdLoadStage stage) {
        Object prevValue$iv;
        Object nextValue$iv;
        Intrinsics.checkNotNullParameter(stage, "stage");
        MutableStateFlow<PointsUiState> mutableStateFlow = this._uiState;
        do {
            prevValue$iv = mutableStateFlow.getValue();
            PointsUiState it = (PointsUiState) prevValue$iv;
            nextValue$iv = it.isAdLoading() ? PointsUiState.copy$default$6f433efb(it, 0, null, null, false, 0, false, false, false, stage, null, null, false, false, false, 16127) : it;
        } while (!mutableStateFlow.compareAndSet(prevValue$iv, nextValue$iv));
    }

    public final void onAdFailed() {
        PointsAdProblem pointsAdProblem;
        Object prevValue$iv;
        Object nextValue$iv;
        if (((PointsUiState) this._uiState.getValue()).isAdLoading()) {
            onAdDismissed();
            if (this.networkMonitor.isOfflineBeforePlayback()) {
                pointsAdProblem = PointsAdProblem.NO_INTERNET;
            } else {
                pointsAdProblem = PointsAdProblem.LOAD_FAILED;
            }
            PointsAdProblem problem = pointsAdProblem;
            MutableStateFlow<PointsUiState> mutableStateFlow = this._uiState;
            do {
                prevValue$iv = mutableStateFlow.getValue();
                nextValue$iv = PointsUiState.copy$default$6f433efb((PointsUiState) prevValue$iv, 0, null, null, false, 0, false, false, false, null, problem, null, false, false, false, 15871);
            } while (!mutableStateFlow.compareAndSet(prevValue$iv, nextValue$iv));
        }
    }

    public final void dismissAdProblem() {
        Object prevValue$iv;
        Object nextValue$iv;
        MutableStateFlow<PointsUiState> mutableStateFlow = this._uiState;
        do {
            prevValue$iv = mutableStateFlow.getValue();
            nextValue$iv = PointsUiState.copy$default$6f433efb((PointsUiState) prevValue$iv, 0, null, null, false, 0, false, false, false, null, null, null, false, false, false, 15871);
        } while (!mutableStateFlow.compareAndSet(prevValue$iv, nextValue$iv));
    }

    private boolean onAdLoadingStarted() {
        Object prevValue$iv;
        Object nextValue$iv;
        PointsUiState state = (PointsUiState) this._uiState.getValue();
        if (!state.isServerStatusLoaded() || !state.getCanEarnPoint() || state.isDailyLimitReached() || state.getCooldownSeconds() > 0 || state.isEarning() || state.isAdLoading()) {
            BaseLogger baseLogger = this.log;
            baseLogger.getTag();
            BaseLogger this_$iv$iv = baseLogger;
            this_$iv$iv.getConfig().getMinSeverity().compareTo(Severity.Warn);
            return false;
        }
        this.rewardSubmittedForCurrentAd = false;
        MutableStateFlow<PointsUiState> mutableStateFlow = this._uiState;
        do {
            prevValue$iv = mutableStateFlow.getValue();
            PointsUiState it = (PointsUiState) prevValue$iv;
            nextValue$iv = PointsUiState.copy$default$6f433efb(it, 0, null, null, false, 0, false, false, true, AdLoadStage.PREPARING, null, null, false, false, false, 14431);
        } while (!mutableStateFlow.compareAndSet(prevValue$iv, nextValue$iv));
        return true;
    }

    public final void onAdDismissed() {
        Object prevValue$iv;
        Object nextValue$iv;
        Job job = this.adPreparationJob;
        if (job != null) {
            Job.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.adPreparationJob = null;
        MutableStateFlow<PointsUiState> mutableStateFlow = this._uiState;
        do {
            prevValue$iv = mutableStateFlow.getValue();
            PointsUiState it = (PointsUiState) prevValue$iv;
            nextValue$iv = PointsUiState.copy$default$6f433efb(it, 0, null, null, false, 0, it.isServerStatusLoaded() && it.getCooldownSeconds() <= 0 && !it.isEarning() && !it.isDailyLimitReached(), false, false, null, null, null, false, false, false, 15967);
        } while (!mutableStateFlow.compareAndSet(prevValue$iv, nextValue$iv));
        if (!((PointsUiState) this._uiState.getValue()).isServerStatusLoaded() && !((PointsUiState) this._uiState.getValue()).isEarning()) {
            refreshPoints(false);
        }
    }

    public final void onAdRewarded() {
        Object prevValue$iv;
        Object nextValue$iv;
        PointsUiState state = (PointsUiState) this._uiState.getValue();
        if (this.rewardSubmittedForCurrentAd || !state.isServerStatusLoaded() || state.isDailyLimitReached() || state.isEarning() || state.getCooldownSeconds() > 0) {
            return;
        }
        this.rewardSubmittedForCurrentAd = true;
        MutableStateFlow<PointsUiState> mutableStateFlow = this._uiState;
        do {
            prevValue$iv = mutableStateFlow.getValue();
            nextValue$iv = PointsUiState.copy$default$6f433efb((PointsUiState) prevValue$iv, 0, null, null, false, 0, false, true, false, null, null, null, false, false, false, 15263);
        } while (!mutableStateFlow.compareAndSet(prevValue$iv, nextValue$iv));
        BuildersKt.launch$default(this.applicationScope, (CoroutineContext) null, (CoroutineStart) null, new C04432(null), 3, (Object) null);
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.points.PointsViewModel$onAdRewarded$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: PointsViewModel.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/points/PointsViewModel$onAdRewarded$2.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
    @DebugMetadata(f = "PointsViewModel.kt", l = {290}, nl = {291}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.points.PointsViewModel$onAdRewarded$2", v = 2)
    @SourceDebugExtension({"SMAP\nPointsViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PointsViewModel.kt\ncom/darkdeveloper/kawaiianimes/ui/points/PointsViewModel$onAdRewarded$2\n+ 2 Logger.kt\nco/touchlab/kermit/Logger\n+ 3 BaseLogger.kt\nco/touchlab/kermit/BaseLogger\n+ 4 StateFlow.kt\nkotlinx/coroutines/flow/StateFlowKt\n*L\n1#1,432:1\n102#2,2:433\n104#2:444\n164#2,2:450\n166#2:461\n31#3,9:435\n31#3,9:452\n230#4,5:445\n230#4,5:462\n*S KotlinDebug\n*F\n+ 1 PointsViewModel.kt\ncom/darkdeveloper/kawaiianimes/ui/points/PointsViewModel$onAdRewarded$2\n*L\n293#1:433,2\n293#1:444\n314#1:450,2\n314#1:461\n293#1:435,9\n314#1:452,9\n298#1:445,5\n331#1:462,5\n*E\n"})
    static final class C04432 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private int label;

        C04432(Continuation<? super C04432> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            return PointsViewModel.this.new C04432(continuation);
        }

        private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
            return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:63:0x022a  */
        /* JADX WARN: Code duplicated, block: B:69:0x023f  */
        public final Object invokeSuspend(Object $result) {
            Object objMo243earnPointIoAF18A;
            boolean zContains;
            Object prevValue$iv;
            Integer earnedToday;
            Integer dailyLimit;
            Object nextValue$iv;
            Object prevValue$iv2;
            Object nextValue$iv2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    objMo243earnPointIoAF18A = PointsViewModel.this.authRepository.mo243earnPointIoAF18A((Continuation) this);
                    if (objMo243earnPointIoAF18A == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    ResultKt.throwOnFailure($result);
                    objMo243earnPointIoAF18A = ((Result) $result).unbox-impl();
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Object obj = objMo243earnPointIoAF18A;
            PointsViewModel pointsViewModel = PointsViewModel.this;
            if (Result.isSuccess-impl(obj)) {
                PointsStatus status = (PointsStatus) obj;
                User user = status.getUser();
                BaseLogger baseLogger = pointsViewModel.log;
                baseLogger.getTag();
                BaseLogger this_$iv$iv = baseLogger;
                if (this_$iv$iv.getConfig().getMinSeverity().compareTo(Severity.Info) <= 0) {
                    String str = "✅ Punto ganado — total: " + user.getPointKawaii();
                }
                pointsViewModel.sessionManager.updateCurrentUser(user);
                pointsViewModel.serverCooldown.start(status.getCooldownSeconds());
                MutableStateFlow $this$update$iv = pointsViewModel._uiState;
                do {
                    prevValue$iv2 = $this$update$iv.getValue();
                    PointsUiState it = (PointsUiState) prevValue$iv2;
                    int pointKawaii = user.getPointKawaii();
                    int earnedToday2 = status.getEarnedToday();
                    int dailyLimit2 = status.getDailyLimit();
                    nextValue$iv2 = PointsUiState.copy$default$6f433efb(it, pointKawaii, Boxing.boxInt(earnedToday2), Boxing.boxInt(dailyLimit2), false, RangesKt.coerceAtLeast(status.getCooldownSeconds(), 0), false, false, false, null, null, "¡+1 Punto Kawaii!", user.isPremium() > 0, status.isDailyLimitReached(), true, 936);
                } while (!$this$update$iv.compareAndSet(prevValue$iv2, nextValue$iv2));
                pointsViewModel.startLocalCooldownLoop();
            }
            PointsViewModel pointsViewModel2 = PointsViewModel.this;
            Throwable error = Result.exceptionOrNull-impl(obj);
            if (error != null) {
                BaseLogger baseLogger2 = pointsViewModel2.log;
                baseLogger2.getTag();
                BaseLogger this_$iv$iv2 = baseLogger2;
                this_$iv$iv2.getConfig().getMinSeverity().compareTo(Severity.Error);
                String message = error.getMessage();
                if (message == null) {
                    message = "";
                }
                String diagnosticMessage = message;
                String userMessage = ApiErrorPolicyKt.toUserFacingMessage(error, "No se pudo acreditar el punto");
                ApiException apiException = error instanceof ApiException ? (ApiException) error : null;
                ApiException apiError = apiException;
                if ((apiException != null ? apiException.getDailyLimit() : null) == null || apiError.getEarnedToday() == null || apiError.getLeftToday() == null) {
                    zContains = StringsKt.contains(diagnosticMessage, "Límite diario", true);
                } else {
                    zContains = apiError.getDailyLimit().intValue() > 0 && apiError.getEarnedToday().intValue() >= apiError.getDailyLimit().intValue() && apiError.getLeftToday().intValue() <= 0;
                }
                boolean isDailyLimitError = zContains;
                int serverCooldown = RangesKt.coerceAtLeast(PointsViewModel.access$extractCooldownFromError(pointsViewModel2, error), 0);
                MutableStateFlow $this$update$iv2 = pointsViewModel2._uiState;
                do {
                    prevValue$iv = $this$update$iv2.getValue();
                    PointsUiState it2 = (PointsUiState) prevValue$iv;
                    if (apiError != null) {
                        earnedToday = apiError.getEarnedToday();
                        if (earnedToday == null) {
                            earnedToday = it2.getEarnedToday();
                        }
                    } else {
                        earnedToday = it2.getEarnedToday();
                    }
                    Integer num = earnedToday;
                    if (apiError != null) {
                        dailyLimit = apiError.getDailyLimit();
                        if (dailyLimit == null) {
                            dailyLimit = it2.getDailyLimit();
                        }
                    } else {
                        dailyLimit = it2.getDailyLimit();
                    }
                    nextValue$iv = PointsUiState.copy$default$6f433efb(it2, 0, num, dailyLimit, false, Math.max(it2.getCooldownSeconds(), serverCooldown), it2.isServerStatusLoaded() && !it2.isAdLoading() && !isDailyLimitError && !it2.isDailyLimitReached() && Math.max(it2.getCooldownSeconds(), serverCooldown) <= 0, false, false, null, null, userMessage, false, isDailyLimitError || it2.isDailyLimitReached(), false, 11145);
                } while (!$this$update$iv2.compareAndSet(prevValue$iv, nextValue$iv));
                if (serverCooldown > 0) {
                    pointsViewModel2.serverCooldown.start(serverCooldown);
                    pointsViewModel2.startLocalCooldownLoop();
                }
            }
            return Unit.INSTANCE;
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.points.PointsViewModel$startLocalCooldownLoop$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: PointsViewModel.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/points/PointsViewModel$startLocalCooldownLoop$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
    @DebugMetadata(f = "PointsViewModel.kt", l = {384}, nl = {386}, i = {0, 0}, s = {"I$0", "I$1"}, n = {"hadServerCooldown", "remaining"}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.points.PointsViewModel$startLocalCooldownLoop$1", v = 2)
    @SourceDebugExtension({"SMAP\nPointsViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PointsViewModel.kt\ncom/darkdeveloper/kawaiianimes/ui/points/PointsViewModel$startLocalCooldownLoop$1\n+ 2 StateFlow.kt\nkotlinx/coroutines/flow/StateFlowKt\n*L\n1#1,432:1\n230#2,5:433\n230#2,5:438\n*S KotlinDebug\n*F\n+ 1 PointsViewModel.kt\ncom/darkdeveloper/kawaiianimes/ui/points/PointsViewModel$startLocalCooldownLoop$1\n*L\n365#1:433,5\n377#1:438,5\n*E\n"})
    static final class C04461 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private int I$0;
        private int I$1;
        private int label;

        C04461(Continuation<? super C04461> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            return PointsViewModel.this.new C04461(continuation);
        }

        private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
            return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object $result) {
            int i;
            Object prevValue$iv;
            Object nextValue$iv;
            Object prevValue$iv2;
            Object nextValue$iv2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    i = 0;
                    break;
                case 1:
                    int i2 = this.I$1;
                    i = this.I$0;
                    ResultKt.throwOnFailure($result);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            do {
                int remaining = PointsViewModel.access$calculateRemainingCooldownSeconds(PointsViewModel.this);
                if (remaining > 0) {
                    i = 1;
                }
                MutableStateFlow $this$update$iv = PointsViewModel.this._uiState;
                do {
                    prevValue$iv = $this$update$iv.getValue();
                    PointsUiState it = (PointsUiState) prevValue$iv;
                    nextValue$iv = PointsUiState.copy$default$6f433efb(it, 0, null, null, false, remaining, (!it.isServerStatusLoaded() || remaining > 0 || it.isEarning() || it.isAdLoading() || it.isDailyLimitReached()) ? false : true, false, false, null, null, null, false, false, false, 16335);
                } while (!$this$update$iv.compareAndSet(prevValue$iv, nextValue$iv));
                if (remaining > 0) {
                    this.I$0 = i;
                    this.I$1 = remaining;
                    this.label = 1;
                } else {
                    if (i != 0) {
                        MutableStateFlow $this$update$iv2 = PointsViewModel.this._uiState;
                        do {
                            prevValue$iv2 = $this$update$iv2.getValue();
                            nextValue$iv2 = PointsUiState.copy$default$6f433efb((PointsUiState) prevValue$iv2, 0, null, null, false, 0, false, false, false, null, null, null, false, false, false, 8159);
                        } while (!$this$update$iv2.compareAndSet(prevValue$iv2, nextValue$iv2));
                        PointsViewModel.this.refreshPoints(false);
                    }
                    return Unit.INSTANCE;
                }
            } while (DelayKt.delay(1000L, (Continuation) this) != coroutine_suspended);
            return coroutine_suspended;
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void startLocalCooldownLoop() {
        Job job = this.countdownJob;
        if (job != null) {
            Job.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.countdownJob = BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new C04461(null), 3, (Object) null);
    }

    private final int calculateRemainingCooldownSeconds() {
        return this.serverCooldown.remainingSeconds();
    }

    public final void clearMessage() {
        Object prevValue$iv;
        Object nextValue$iv;
        MutableStateFlow<PointsUiState> mutableStateFlow = this._uiState;
        do {
            prevValue$iv = mutableStateFlow.getValue();
            nextValue$iv = PointsUiState.copy$default$6f433efb((PointsUiState) prevValue$iv, 0, null, null, false, 0, false, false, false, null, null, null, false, false, false, 15359);
        } while (!mutableStateFlow.compareAndSet(prevValue$iv, nextValue$iv));
    }

    private static int extractCooldownFromError(Throwable error) {
        Integer cooldownSeconds;
        ApiException apiException = error instanceof ApiException ? (ApiException) error : null;
        ApiException apiException2 = apiException;
        if (apiException != null && (cooldownSeconds = apiException2.getCooldownSeconds()) != null) {
            return cooldownSeconds.intValue();
        }
        String message = error.getMessage();
        if (message == null) {
            return 0;
        }
        MatchResult matchResultFind$default = Regex.find$default(new Regex("Espera (\\d+)s"), message, 0, 2, (Object) null);
        if (matchResultFind$default == null) {
            return 0;
        }
        List groupValues = matchResultFind$default.getGroupValues();
        if (groupValues == null) {
            return 0;
        }
        String str = (String) groupValues.get(1);
        if (str == null) {
            return 0;
        }
        Integer intOrNull = StringsKt.toIntOrNull(str);
        if (intOrNull != null) {
            return intOrNull.intValue();
        }
        return 0;
    }

    private final Object applyServerStatus$33ac70cf$20863be0(PointsStatus status, String message) {
        Object prevValue$iv;
        Object nextValue$iv;
        User user = status.getUser();
        this.sessionManager.updateCurrentUser(user);
        this.serverCooldown.start(status.getCooldownSeconds());
        MutableStateFlow<PointsUiState> mutableStateFlow = this._uiState;
        do {
            prevValue$iv = mutableStateFlow.getValue();
            PointsUiState it = (PointsUiState) prevValue$iv;
            int pointKawaii = user.getPointKawaii();
            int earnedToday = status.getEarnedToday();
            int dailyLimit = status.getDailyLimit();
            nextValue$iv = PointsUiState.copy$default$6f433efb(it, pointKawaii, Boxing.boxInt(earnedToday), Boxing.boxInt(dailyLimit), false, RangesKt.coerceAtLeast(status.getCooldownSeconds(), 0), false, false, false, null, null, message, user.isPremium() > 0, status.isDailyLimitReached(), true, 992);
        } while (!mutableStateFlow.compareAndSet(prevValue$iv, nextValue$iv));
        startLocalCooldownLoop();
        return Unit.INSTANCE;
    }

    public final void requestAd(Function0<Unit> loadAd) {
        boolean z;
        Object value;
        Intrinsics.checkNotNullParameter(loadAd, "loadAd");
        PointsUiState pointsUiState = (PointsUiState) this._uiState.getValue();
        if (!pointsUiState.isServerStatusLoaded() || !pointsUiState.getCanEarnPoint() || pointsUiState.isDailyLimitReached() || pointsUiState.getCooldownSeconds() > 0 || pointsUiState.isEarning() || pointsUiState.isAdLoading()) {
            BaseLogger baseLogger = this.log;
            baseLogger.getTag();
            BaseLogger baseLogger2 = baseLogger;
            baseLogger2.getConfig().getMinSeverity().compareTo(Severity.Warn);
            z = false;
        } else {
            this.rewardSubmittedForCurrentAd = false;
            MutableStateFlow<PointsUiState> mutableStateFlow = this._uiState;
            do {
                value = mutableStateFlow.getValue();
            } while (!mutableStateFlow.compareAndSet(value, PointsUiState.copy$default$6f433efb((PointsUiState) value, 0, null, null, false, 0, false, false, true, AdLoadStage.PREPARING, null, null, false, false, false, 14431)));
            z = true;
        }
        if (z) {
            if (this.networkMonitor.isOfflineBeforePlayback()) {
                onAdFailed();
            } else {
                onAdLoadStageChanged(AdLoadStage.CHECKING_CONNECTION);
                this.adPreparationJob = BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new C04451(loadAd, null), 3, (Object) null);
            }
        }
    }

    public static final /* synthetic */ Object access$applyServerStatus$2843fa55(PointsViewModel $this, PointsStatus status, String message, C04444 c04444) {
        Object value;
        User user = status.getUser();
        $this.sessionManager.updateCurrentUser(user);
        $this.serverCooldown.start(status.getCooldownSeconds());
        MutableStateFlow<PointsUiState> mutableStateFlow = $this._uiState;
        do {
            value = mutableStateFlow.getValue();
        } while (!mutableStateFlow.compareAndSet(value, PointsUiState.copy$default$6f433efb((PointsUiState) value, user.getPointKawaii(), Boxing.boxInt(status.getEarnedToday()), Boxing.boxInt(status.getDailyLimit()), false, RangesKt.coerceAtLeast(status.getCooldownSeconds(), 0), false, false, false, null, null, message, user.isPremium() > 0, status.isDailyLimitReached(), true, 992)));
        $this.startLocalCooldownLoop();
        return Unit.INSTANCE;
    }

    public static final /* synthetic */ int access$extractCooldownFromError(PointsViewModel $this, Throwable error) {
        Integer cooldownSeconds;
        ApiException apiException = error instanceof ApiException ? (ApiException) error : null;
        ApiException apiException2 = apiException;
        if (apiException != null && (cooldownSeconds = apiException2.getCooldownSeconds()) != null) {
            return cooldownSeconds.intValue();
        }
        String message = error.getMessage();
        if (message == null) {
            return 0;
        }
        MatchResult matchResultFind$default = Regex.find$default(new Regex("Espera (\\d+)s"), message, 0, 2, (Object) null);
        if (matchResultFind$default == null) {
            return 0;
        }
        List groupValues = matchResultFind$default.getGroupValues();
        if (groupValues == null) {
            return 0;
        }
        String str = (String) groupValues.get(1);
        if (str == null) {
            return 0;
        }
        Integer intOrNull = StringsKt.toIntOrNull(str);
        if (intOrNull != null) {
            return intOrNull.intValue();
        }
        return 0;
    }

    public static final /* synthetic */ int access$calculateRemainingCooldownSeconds(PointsViewModel $this) {
        return $this.serverCooldown.remainingSeconds();
    }
}
