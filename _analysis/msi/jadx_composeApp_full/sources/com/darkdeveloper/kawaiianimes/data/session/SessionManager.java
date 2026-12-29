package com.darkdeveloper.kawaiianimes.data.session;

import androidx.compose.runtime.internal.StabilityInferred;
import co.touchlab.kermit.BaseLogger;
import co.touchlab.kermit.Logger;
import co.touchlab.kermit.Severity;
import com.darkdeveloper.kawaiianimes.data.remote.api.InvalidTokenException;
import com.darkdeveloper.kawaiianimes.domain.model.AuthState;
import com.darkdeveloper.kawaiianimes.domain.model.PremiumSessionStatus;
import com.darkdeveloper.kawaiianimes.domain.model.User;
import com.darkdeveloper.kawaiianimes.domain.repository.AuthRepository;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.runtime.SwitchBootstraps;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.time.Duration;
import kotlin.time.TimeSource;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SharedFlow;
import kotlinx.coroutines.flow.SharedFlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;

/* JADX INFO: compiled from: SessionManager.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/session/SessionManager.class */
@StabilityInferred(parameters = 0)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000 \u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u0000 N2\u00020\u0001:\u0001NB\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0006\u0010#\u001a\u00020 J,\u0010$\u001a\b\u0012\u0004\u0012\u00020 0%2\u0006\u0010&\u001a\u00020\u001c2\f\u0010'\u001a\b\u0012\u0004\u0012\u00020)0(H\u0086@¢\u0006\u0004\b*\u0010+J\u0018\u00108\u001a\u00020 2\b\b\u0002\u00109\u001a\u00020\u0012H\u0086@¢\u0006\u0002\u0010:J\u0016\u0010;\u001a\u00020 2\u0006\u00109\u001a\u00020\u0012H\u0082@¢\u0006\u0002\u0010:J\b\u0010<\u001a\u00020 H\u0002J\u0006\u0010=\u001a\u00020 J\b\u0010>\u001a\u00020 H\u0002J\b\u0010?\u001a\u00020 H\u0002J\b\u0010@\u001a\u00020 H\u0002J\b\u0010A\u001a\u0004\u0018\u00010)J\b\u0010B\u001a\u0004\u0018\u00010CJ\u0006\u0010D\u001a\u00020\u0012J\u0006\u0010E\u001a\u00020\u0012J\u0006\u0010F\u001a\u00020\u0012J\u0016\u0010G\u001a\u00020 2\u0006\u0010H\u001a\u00020C2\u0006\u0010I\u001a\u00020)J\u000e\u0010J\u001a\u00020 2\u0006\u0010H\u001a\u00020CJ\u000e\u0010K\u001a\u00020 2\u0006\u0010H\u001a\u00020CJ\u000e\u0010L\u001a\u00020 2\u0006\u0010M\u001a\u00020\u0015R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00120\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u0017¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0019\u0010\u001a\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001c0\u001b¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0014\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020 0\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010!\u001a\b\u0012\u0004\u0012\u00020 0\u0017¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0019R\u0017\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00120\u000e¢\u0006\b\n\u0000\u001a\u0004\b,\u0010\u0010R\u000e\u0010-\u001a\u00020.X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010/\u001a\u0004\u0018\u000100X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00101\u001a\u0004\u0018\u000102X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00103\u001a\u0004\u0018\u000102X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u00104\u001a\b\u0012\u0004\u0012\u00020 05X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00106\u001a\u000207X\u0082\u0004¢\u0006\u0002\n\u0000Ê\u0001\f\bP\u0012\b\bQ\u0012\u0004\b\u0003\u0010\u0000¨\u0006O"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/data/session/SessionManager;", "", "authRepository", "Lcom/darkdeveloper/kawaiianimes/domain/repository/AuthRepository;", "scope", "Lkotlinx/coroutines/CoroutineScope;", "<init>", "(Lcom/darkdeveloper/kawaiianimes/domain/repository/AuthRepository;Lkotlinx/coroutines/CoroutineScope;)V", "log", "Lco/touchlab/kermit/Logger;", "_sessionState", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/darkdeveloper/kawaiianimes/data/session/SessionState;", "sessionState", "Lkotlinx/coroutines/flow/StateFlow;", "getSessionState", "()Lkotlinx/coroutines/flow/StateFlow;", "initialRestorationComplete", "", "_logoutEvents", "Lkotlinx/coroutines/flow/MutableSharedFlow;", "Lcom/darkdeveloper/kawaiianimes/data/session/LogoutReason;", "logoutEvents", "Lkotlinx/coroutines/flow/SharedFlow;", "getLogoutEvents", "()Lkotlinx/coroutines/flow/SharedFlow;", "premiumDeviceConflict", "Lkotlinx/coroutines/flow/Flow;", "Lcom/darkdeveloper/kawaiianimes/domain/model/PremiumSessionStatus;", "getPremiumDeviceConflict", "()Lkotlinx/coroutines/flow/Flow;", "_premiumDeviceDialogRequests", "", "premiumDeviceDialogRequests", "getPremiumDeviceDialogRequests", "showPremiumDeviceDialog", "resolvePremiumDeviceConflict", "Lkotlin/Result;", "conflict", "deviceIds", "", "", "resolvePremiumDeviceConflict-0E7RQCE", "(Lcom/darkdeveloper/kawaiianimes/domain/model/PremiumSessionStatus;Ljava/util/Set;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "isLoggedInFlow", "timeSource", "Lkotlin/time/TimeSource$Monotonic;", "lastValidationMark", "Lkotlin/time/TimeSource$Monotonic$ValueTimeMark;", "retryJob", "Lkotlinx/coroutines/Job;", "premiumHeartbeatJob", "premiumForeground", "Lkotlinx/coroutines/channels/Channel;", "validationMutex", "Lkotlinx/coroutines/sync/Mutex;", "validateSession", "forceRefresh", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "validateSessionInternal", "scheduleRetry", "onHostForeground", "startPremiumHeartbeat", "stopPremiumHeartbeat", "cancelRetry", "getToken", "getCurrentUser", "Lcom/darkdeveloper/kawaiianimes/domain/model/User;", "isLoggedIn", "isPremium", "isExemptFromEpisodeAds", "onLoginSuccess", "user", "token", "updateCurrentUser", "updateCurrentUserLocally", "forceLogout", "reason", "Companion", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@SourceDebugExtension({"SMAP\nSessionManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SessionManager.kt\ncom/darkdeveloper/kawaiianimes/data/session/SessionManager\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n+ 4 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt\n+ 5 Logger.kt\nco/touchlab/kermit/Logger\n+ 6 BaseLogger.kt\nco/touchlab/kermit/BaseLogger\n*L\n1#1,398:1\n49#2:399\n51#2:403\n45#3:400\n49#3:402\n105#4:401\n71#5,2:404\n73#5:415\n102#5,2:416\n104#5:427\n102#5,2:428\n104#5:439\n133#5,2:440\n135#5:451\n133#5,2:452\n135#5:463\n102#5,2:464\n104#5:475\n71#5,2:476\n73#5:487\n31#6,9:406\n31#6,9:418\n31#6,9:430\n31#6,9:442\n31#6,9:454\n31#6,9:466\n31#6,9:478\n*S KotlinDebug\n*F\n+ 1 SessionManager.kt\ncom/darkdeveloper/kawaiianimes/data/session/SessionManager\n*L\n114#1:399\n114#1:403\n114#1:400\n114#1:402\n114#1:401\n231#1:404,2\n231#1:415\n238#1:416,2\n238#1:427\n248#1:428,2\n248#1:439\n256#1:440,2\n256#1:451\n261#1:452,2\n261#1:463\n355#1:464,2\n355#1:475\n368#1:476,2\n368#1:487\n231#1:406,9\n238#1:418,9\n248#1:430,9\n256#1:442,9\n261#1:454,9\n355#1:466,9\n368#1:478,9\n*E\n"})
public final class SessionManager {
    private static Companion Companion;
    private final AuthRepository authRepository;
    private final CoroutineScope scope;
    private final Logger log;
    private final MutableStateFlow<SessionState> _sessionState;
    private final StateFlow<SessionState> sessionState;
    private final MutableStateFlow<Boolean> initialRestorationComplete;
    private final MutableSharedFlow<LogoutReason> _logoutEvents;
    private final SharedFlow<LogoutReason> logoutEvents;
    private final Flow<PremiumSessionStatus> premiumDeviceConflict;
    private final MutableSharedFlow<Unit> _premiumDeviceDialogRequests;
    private final SharedFlow<Unit> premiumDeviceDialogRequests;
    private final StateFlow<Boolean> isLoggedInFlow;
    private final TimeSource.Monotonic timeSource;
    private TimeSource.Monotonic.ValueTimeMark lastValidationMark;
    private Job retryJob;
    private Job premiumHeartbeatJob;
    private final Channel<Unit> premiumForeground;
    private final Mutex validationMutex;

    @JvmField
    public static final int $stable;
    private static final long NORMAL_COOLDOWN_MS = 600000;
    private static final long RETRY_DELAY_MS = 30000;
    private static final long PREMIUM_HEARTBEAT_MS = 30000;

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.session.SessionManager$validateSessionInternal$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SessionManager.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/session/SessionManager$validateSessionInternal$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
    @DebugMetadata(f = "SessionManager.kt", l = {221, 240, 244}, nl = {222, 241, 245}, i = {0, 1, 1, 2, 2, 2}, s = {"Z$0", "L$0", "Z$0", "L$0", "L$2", "Z$0"}, n = {"forceRefresh", "initialState", "forceRefresh", "initialState", "user", "forceRefresh"}, m = "validateSessionInternal", c = "com.darkdeveloper.kawaiianimes.data.session.SessionManager", v = 2)
    static final class C02891 extends ContinuationImpl {
        boolean Z$0;
        Object L$0;
        Object L$1;
        User L$2$5f790d9c;
        /* synthetic */ Object result;
        int label;

        C02891(Continuation<? super C02891> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object $result) {
            this.result = $result;
            this.label |= Integer.MIN_VALUE;
            return SessionManager.this.validateSessionInternal(false, (Continuation) this);
        }
    }

    static {
        new Companion((byte) 0);
        $stable = 8;
    }

    public SessionManager(AuthRepository authRepository, CoroutineScope scope) {
        Intrinsics.checkNotNullParameter(authRepository, "authRepository");
        Intrinsics.checkNotNullParameter(scope, "scope");
        this.authRepository = authRepository;
        this.scope = scope;
        this.log = Logger.Companion.withTag("SessionManager");
        this._sessionState = StateFlowKt.MutableStateFlow(SessionState.Loading.INSTANCE);
        this.sessionState = FlowKt.asStateFlow(this._sessionState);
        this.initialRestorationComplete = StateFlowKt.MutableStateFlow(Boolean.FALSE);
        this._logoutEvents = SharedFlowKt.MutableSharedFlow$default(0, 1, (BufferOverflow) null, 5, (Object) null);
        this.logoutEvents = FlowKt.asSharedFlow(this._logoutEvents);
        this.premiumDeviceConflict = this.authRepository.observePremiumDeviceConflict();
        this._premiumDeviceDialogRequests = SharedFlowKt.MutableSharedFlow$default(0, 1, (BufferOverflow) null, 5, (Object) null);
        this.premiumDeviceDialogRequests = FlowKt.asSharedFlow(this._premiumDeviceDialogRequests);
        Flow $this$unsafeTransform$iv$iv = this.sessionState;
        this.isLoggedInFlow = FlowKt.stateIn(FlowKt.distinctUntilChanged(new SessionManager$special$$inlined$map$1($this$unsafeTransform$iv$iv)), this.scope, SharingStarted.Companion.getEagerly(), Boolean.FALSE);
        this.timeSource = TimeSource.Monotonic.INSTANCE;
        this.premiumForeground = ChannelKt.Channel$default(0, (BufferOverflow) null, (Function1) null, 6, (Object) null);
        this.validationMutex = MutexKt.Mutex$default(false, 1, (Object) null);
        BuildersKt.launch$default(this.scope, (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass1(null), 3, (Object) null);
        FlowKt.launchIn(FlowKt.onEach(FlowKt.distinctUntilChanged(FlowKt.flowCombine(this.authRepository.observeAuthState(), this.initialRestorationComplete, new AnonymousClass2(null))), new AnonymousClass3(null)), this.scope);
        BuildersKt.launch$default(this.scope, (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass4(null), 3, (Object) null);
    }

    public final StateFlow<SessionState> getSessionState() {
        return this.sessionState;
    }

    public final SharedFlow<LogoutReason> getLogoutEvents() {
        return this.logoutEvents;
    }

    public final Flow<PremiumSessionStatus> getPremiumDeviceConflict() {
        return this.premiumDeviceConflict;
    }

    public final SharedFlow<Unit> getPremiumDeviceDialogRequests() {
        return this.premiumDeviceDialogRequests;
    }

    public final void showPremiumDeviceDialog() {
        this._premiumDeviceDialogRequests.tryEmit(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0026  */
    /* JADX INFO: renamed from: resolvePremiumDeviceConflict-0E7RQCE, reason: not valid java name */
    public final Object m346resolvePremiumDeviceConflict0E7RQCE(PremiumSessionStatus conflict, Set<String> set, Continuation<? super Result<Unit>> continuation) {
        SessionManager$resolvePremiumDeviceConflict$1 sessionManager$resolvePremiumDeviceConflict$1;
        if (continuation instanceof SessionManager$resolvePremiumDeviceConflict$1) {
            SessionManager$resolvePremiumDeviceConflict$1 sessionManager$resolvePremiumDeviceConflict$2 = (SessionManager$resolvePremiumDeviceConflict$1) continuation;
            sessionManager$resolvePremiumDeviceConflict$1 = sessionManager$resolvePremiumDeviceConflict$2;
            if ((sessionManager$resolvePremiumDeviceConflict$2.label & Integer.MIN_VALUE) != 0) {
                sessionManager$resolvePremiumDeviceConflict$1.label -= Integer.MIN_VALUE;
            } else {
                sessionManager$resolvePremiumDeviceConflict$1 = new SessionManager$resolvePremiumDeviceConflict$1(this, continuation);
            }
        } else {
            sessionManager$resolvePremiumDeviceConflict$1 = new SessionManager$resolvePremiumDeviceConflict$1(this, continuation);
        }
        Object $result = sessionManager$resolvePremiumDeviceConflict$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (sessionManager$resolvePremiumDeviceConflict$1.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                AuthRepository authRepository = this.authRepository;
                SessionManager$resolvePremiumDeviceConflict$1 sessionManager$resolvePremiumDeviceConflict$3 = sessionManager$resolvePremiumDeviceConflict$1;
                sessionManager$resolvePremiumDeviceConflict$3.L$0 = SpillingKt.nullOutSpilledVariable(conflict);
                sessionManager$resolvePremiumDeviceConflict$1.L$1 = SpillingKt.nullOutSpilledVariable(set);
                sessionManager$resolvePremiumDeviceConflict$1.label = 1;
                Object objMo248resolvePremiumDeviceConflict0E7RQCE = authRepository.mo248resolvePremiumDeviceConflict0E7RQCE(conflict, set, sessionManager$resolvePremiumDeviceConflict$3);
                if (objMo248resolvePremiumDeviceConflict0E7RQCE == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return objMo248resolvePremiumDeviceConflict0E7RQCE;
            case 1:
                ResultKt.throwOnFailure($result);
                return ((Result) $result).unbox-impl();
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    private StateFlow<Boolean> isLoggedInFlow() {
        return this.isLoggedInFlow;
    }

    /* JADX INFO: compiled from: SessionManager.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/session/SessionManager$Companion.class */
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/data/session/SessionManager$Companion;", "", "<init>", "()V", "NORMAL_COOLDOWN_MS", "", "RETRY_DELAY_MS", "PREMIUM_HEARTBEAT_MS", "KawaiiAnimesKMP:composeApp"})
    public static final class Companion {
        public /* synthetic */ Companion(byte b) {
            this();
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.session.SessionManager$1, reason: invalid class name */
    /* JADX INFO: compiled from: SessionManager.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/session/SessionManager$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
    @DebugMetadata(f = "SessionManager.kt", l = {138}, nl = {148}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.data.session.SessionManager$1", v = 2)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            return SessionManager.this.new AnonymousClass1(continuation);
        }

        private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
            return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.session.SessionManager$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: SessionManager.kt */
        /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/session/SessionManager$1$1.class */
        @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
        static final class C00151<T> implements FlowCollector {
            private /* synthetic */ SessionManager this$0;

            C00151(SessionManager $receiver) {
                this.this$0 = $receiver;
            }

            /* JADX WARN: Code duplicated, block: B:16:0x008f  */
            /* JADX WARN: Code duplicated, block: B:18:0x00ce  */
            /* JADX WARN: Code duplicated, block: B:23:0x00e1  */
            /* JADX WARN: Code duplicated, block: B:7:0x0024  */
            public final Object emit(Throwable it, Continuation<? super Unit> continuation) {
                SessionManager$1$1$emit$1 sessionManager$1$1$emit$1;
                Object token$72b156b5;
                MutableSharedFlow mutableSharedFlow;
                LogoutReason logoutReason;
                SessionManager$1$1$emit$1 sessionManager$1$1$emit$2;
                if (continuation instanceof SessionManager$1$1$emit$1) {
                    SessionManager$1$1$emit$1 sessionManager$1$1$emit$3 = (SessionManager$1$1$emit$1) continuation;
                    sessionManager$1$1$emit$1 = sessionManager$1$1$emit$3;
                    if ((sessionManager$1$1$emit$3.label & Integer.MIN_VALUE) != 0) {
                        sessionManager$1$1$emit$1.label -= Integer.MIN_VALUE;
                    } else {
                        sessionManager$1$1$emit$1 = new SessionManager$1$1$emit$1(this, continuation);
                    }
                } else {
                    sessionManager$1$1$emit$1 = new SessionManager$1$1$emit$1(this, continuation);
                }
                Object $result = sessionManager$1$1$emit$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (sessionManager$1$1$emit$1.label) {
                    case 0:
                        ResultKt.throwOnFailure($result);
                        AuthRepository authRepository = this.this$0.authRepository;
                        SessionManager$1$1$emit$1 sessionManager$1$1$emit$4 = sessionManager$1$1$emit$1;
                        sessionManager$1$1$emit$4.L$0 = SpillingKt.nullOutSpilledVariable(it);
                        sessionManager$1$1$emit$1.label = 1;
                        token$72b156b5 = authRepository.getToken$72b156b5(sessionManager$1$1$emit$4);
                        if (token$72b156b5 == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        if (token$72b156b5 == null) {
                            return Unit.INSTANCE;
                        }
                        SessionManager.access$stopPremiumHeartbeat(this.this$0);
                        this.this$0.cancelRetry();
                        this.this$0._sessionState.setValue(SessionState.LoggedOut.INSTANCE);
                        mutableSharedFlow = this.this$0._logoutEvents;
                        logoutReason = LogoutReason.SESSION_EXPIRED;
                        sessionManager$1$1$emit$2 = sessionManager$1$1$emit$1;
                        sessionManager$1$1$emit$2.L$0 = SpillingKt.nullOutSpilledVariable(it);
                        sessionManager$1$1$emit$1.label = 2;
                        if (mutableSharedFlow.emit(logoutReason, sessionManager$1$1$emit$2) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        return Unit.INSTANCE;
                    case 1:
                        it = (Throwable) sessionManager$1$1$emit$1.L$0;
                        ResultKt.throwOnFailure($result);
                        token$72b156b5 = $result;
                        if (token$72b156b5 == null) {
                            return Unit.INSTANCE;
                        }
                        SessionManager.access$stopPremiumHeartbeat(this.this$0);
                        this.this$0.cancelRetry();
                        this.this$0._sessionState.setValue(SessionState.LoggedOut.INSTANCE);
                        mutableSharedFlow = this.this$0._logoutEvents;
                        logoutReason = LogoutReason.SESSION_EXPIRED;
                        sessionManager$1$1$emit$2 = sessionManager$1$1$emit$1;
                        sessionManager$1$1$emit$2.L$0 = SpillingKt.nullOutSpilledVariable(it);
                        sessionManager$1$1$emit$1.label = 2;
                        if (mutableSharedFlow.emit(logoutReason, sessionManager$1$1$emit$2) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        return Unit.INSTANCE;
                    case 2:
                        ResultKt.throwOnFailure($result);
                        return Unit.INSTANCE;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }

            public final /* bridge */ /* synthetic */ Object emit(Object value, Continuation $completion) {
                return emit((Throwable) value, (Continuation<? super Unit>) $completion);
            }
        }

        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    if (SessionManager.this.authRepository.observeSessionExpirations().collect(new C00151(SessionManager.this), (Continuation) this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    ResultKt.throwOnFailure($result);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return Unit.INSTANCE;
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.session.SessionManager$2, reason: invalid class name */
    /* JADX INFO: compiled from: SessionManager.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/session/SessionManager$2.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0004H\n"}, d2 = {"<anonymous>", "Lcom/darkdeveloper/kawaiianimes/domain/model/AuthState;", "authState", "restorationComplete", ""})
    @DebugMetadata(f = "SessionManager.kt", l = {}, nl = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.data.session.SessionManager$2", v = 2)
    static final class AnonymousClass2 extends SuspendLambda implements Function3<AuthState, Boolean, Continuation<? super AuthState>, Object> {
        private int label;
        private /* synthetic */ AuthState L$0$5f790d9c;
        private /* synthetic */ boolean Z$0;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(3, continuation);
        }

        private static Object invoke(AuthState p1, boolean p2, Continuation<? super AuthState> continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(continuation);
            anonymousClass2.L$0$5f790d9c = p1;
            anonymousClass2.Z$0 = p2;
            return anonymousClass2.invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object $result) {
            AuthState authState = this.L$0$5f790d9c;
            boolean restorationComplete = this.Z$0;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            ResultKt.throwOnFailure($result);
            if ((authState instanceof AuthState.LoggedOut) && !restorationComplete) {
                return AuthState.Loading.INSTANCE;
            }
            return authState;
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
            boolean zBooleanValue = ((Boolean) p2).booleanValue();
            AnonymousClass2 anonymousClass2 = new AnonymousClass2((Continuation) p3);
            anonymousClass2.L$0$5f790d9c = (AuthState) p1;
            anonymousClass2.Z$0 = zBooleanValue;
            return anonymousClass2.invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.session.SessionManager$3, reason: invalid class name */
    /* JADX INFO: compiled from: SessionManager.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/session/SessionManager$3.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "authState", "Lcom/darkdeveloper/kawaiianimes/domain/model/AuthState;"})
    @DebugMetadata(f = "SessionManager.kt", l = {}, nl = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.data.session.SessionManager$3", v = 2)
    @SourceDebugExtension({"SMAP\nSessionManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SessionManager.kt\ncom/darkdeveloper/kawaiianimes/data/session/SessionManager$3\n+ 2 Logger.kt\nco/touchlab/kermit/Logger\n+ 3 BaseLogger.kt\nco/touchlab/kermit/BaseLogger\n*L\n1#1,398:1\n71#2,2:399\n73#2:410\n31#3,9:401\n*S KotlinDebug\n*F\n+ 1 SessionManager.kt\ncom/darkdeveloper/kawaiianimes/data/session/SessionManager$3\n*L\n168#1:399,2\n168#1:410\n168#1:401,9\n*E\n"})
    static final class AnonymousClass3 extends SuspendLambda implements Function2<AuthState, Continuation<? super Unit>, Object> {
        private int label;
        private /* synthetic */ Object L$0;

        AnonymousClass3(Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            Continuation<Unit> anonymousClass3 = SessionManager.this.new AnonymousClass3(continuation);
            anonymousClass3.L$0 = value;
            return anonymousClass3;
        }

        private Object invoke(AuthState p1, Continuation<? super Unit> continuation) {
            return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final Object invokeSuspend(Object $result) throws NoWhenBranchMatchedException {
            SessionState loggedIn;
            AuthState authState = (AuthState) this.L$0;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            ResultKt.throwOnFailure($result);
            switch ((int) SwitchBootstraps.typeSwitch(MethodHandles.lookup(), "typeSwitch", MethodType.methodType(Integer.TYPE, Object.class, Integer.TYPE), AuthState.Loading.class, AuthState.LoggedIn.class, AuthState.LoggedOut.class).dynamicInvoker().invoke(authState, 0) /* invoke-custom */) {
                case 0:
                    loggedIn = SessionState.Loading.INSTANCE;
                    break;
                case 1:
                    loggedIn = new SessionState.LoggedIn(((AuthState.LoggedIn) authState).getUser(), ((AuthState.LoggedIn) authState).getToken());
                    break;
                case 2:
                    loggedIn = SessionState.LoggedOut.INSTANCE;
                    break;
                default:
                    throw new NoWhenBranchMatchedException();
            }
            SessionState newState = loggedIn;
            SessionManager.this._sessionState.setValue(newState);
            BaseLogger baseLogger = SessionManager.this.log;
            baseLogger.getTag();
            BaseLogger this_$iv$iv = baseLogger;
            if (this_$iv$iv.getConfig().getMinSeverity().compareTo(Severity.Debug) <= 0) {
                String str = "Session state: " + Reflection.getOrCreateKotlinClass(newState.getClass()).getSimpleName();
            }
            if ((newState instanceof SessionState.LoggedIn) && ((SessionState.LoggedIn) newState).getUser().isPremium() > 0) {
                SessionManager.access$startPremiumHeartbeat(SessionManager.this);
            } else {
                SessionManager.access$stopPremiumHeartbeat(SessionManager.this);
            }
            return Unit.INSTANCE;
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            return create((AuthState) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.session.SessionManager$4, reason: invalid class name */
    /* JADX INFO: compiled from: SessionManager.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/session/SessionManager$4.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
    @DebugMetadata(f = "SessionManager.kt", l = {183, 190, 197}, nl = {182, 194, 198}, i = {1, 2}, s = {"L$0", "L$0"}, n = {"initialAuthState", "initialAuthState"}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.data.session.SessionManager$4", v = 2)
    static final class AnonymousClass4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private Object L$0;
        private int label;

        AnonymousClass4(Continuation<? super AnonymousClass4> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            return SessionManager.this.new AnonymousClass4(continuation);
        }

        private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
            return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:11:0x0066  */
        /* JADX WARN: Code duplicated, block: B:13:0x0087  */
        /* JADX WARN: Code duplicated, block: B:18:0x00c3  */
        public final Object invokeSuspend(Object $result) {
            AuthState initialAuthState;
            Object objFirst;
            AuthState authState;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    objFirst = FlowKt.first(SessionManager.this.authRepository.observeAuthState(), new SessionManager$4$initialAuthState$1(null), (Continuation) this);
                    if (objFirst == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    authState = (AuthState) objFirst;
                    initialAuthState = authState;
                    if (authState instanceof AuthState.LoggedOut) {
                        this.L$0 = SpillingKt.nullOutSpilledVariable(initialAuthState);
                        this.label = 2;
                        if (SessionManager.this.authRepository.attemptLegacyMigration((Continuation) this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                    SessionManager.this.initialRestorationComplete.setValue(Boxing.boxBoolean(true));
                    this.L$0 = SpillingKt.nullOutSpilledVariable(initialAuthState);
                    this.label = 3;
                    if (SessionManager.validateSession$default$7300ee83(SessionManager.this, false, (Continuation) this, 1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return Unit.INSTANCE;
                case 1:
                    ResultKt.throwOnFailure($result);
                    objFirst = $result;
                    authState = (AuthState) objFirst;
                    initialAuthState = authState;
                    if (authState instanceof AuthState.LoggedOut) {
                        this.L$0 = SpillingKt.nullOutSpilledVariable(initialAuthState);
                        this.label = 2;
                        if (SessionManager.this.authRepository.attemptLegacyMigration((Continuation) this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                    SessionManager.this.initialRestorationComplete.setValue(Boxing.boxBoolean(true));
                    this.L$0 = SpillingKt.nullOutSpilledVariable(initialAuthState);
                    this.label = 3;
                    if (SessionManager.validateSession$default$7300ee83(SessionManager.this, false, (Continuation) this, 1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return Unit.INSTANCE;
                case 2:
                    initialAuthState = (AuthState) this.L$0;
                    ResultKt.throwOnFailure($result);
                    SessionManager.this.initialRestorationComplete.setValue(Boxing.boxBoolean(true));
                    this.L$0 = SpillingKt.nullOutSpilledVariable(initialAuthState);
                    this.label = 3;
                    if (SessionManager.validateSession$default$7300ee83(SessionManager.this, false, (Continuation) this, 1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return Unit.INSTANCE;
                case 3:
                    ResultKt.throwOnFailure($result);
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
        }
    }

    public static /* synthetic */ Object validateSession$default$7300ee83(SessionManager sessionManager, boolean z, Continuation continuation, int i) {
        return sessionManager.validateSession(false, continuation);
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.session.SessionManager$validateSession$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SessionManager.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/session/SessionManager$validateSession$2.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
    @DebugMetadata(f = "SessionManager.kt", l = {403, 216}, nl = {404, 405}, i = {0, 1}, s = {"L$0", "L$0"}, n = {"$this$withLock_u24default$iv", "$this$withLock_u24default$iv"}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.data.session.SessionManager$validateSession$2", v = 2)
    @SourceDebugExtension({"SMAP\nSessionManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SessionManager.kt\ncom/darkdeveloper/kawaiianimes/data/session/SessionManager$validateSession$2\n+ 2 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n*L\n1#1,398:1\n117#2,10:399\n*S KotlinDebug\n*F\n+ 1 SessionManager.kt\ncom/darkdeveloper/kawaiianimes/data/session/SessionManager$validateSession$2\n*L\n216#1:399,10\n*E\n"})
    static final class C02882 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private Mutex L$0$5f790d9c;
        private SessionManager L$1$5f790d9c;
        private boolean Z$0;
        private int label;
        private /* synthetic */ boolean $forceRefresh;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C02882(boolean $forceRefresh, Continuation<? super C02882> continuation) {
            super(2, continuation);
            this.$forceRefresh = $forceRefresh;
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            return SessionManager.this.new C02882(this.$forceRefresh, continuation);
        }

        private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
            return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:11:0x0083  */
        /* JADX WARN: Code duplicated, block: B:12:0x0087  */
        /* JADX WARN: Code duplicated, block: B:15:0x00a0  */
        public final Object invokeSuspend(Object $result) {
            Mutex $this$withLock_u24default$iv;
            boolean z;
            SessionManager sessionManager;
            SessionManager sessionManager2;
            boolean z2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            try {
                switch (this.label) {
                    case 0:
                        ResultKt.throwOnFailure($result);
                        $this$withLock_u24default$iv = SessionManager.this.validationMutex;
                        sessionManager = SessionManager.this;
                        z = this.$forceRefresh;
                        this.L$0$5f790d9c = $this$withLock_u24default$iv;
                        this.L$1$5f790d9c = sessionManager;
                        this.Z$0 = z;
                        this.label = 1;
                        if ($this$withLock_u24default$iv.lock((Object) null, (Continuation) this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        sessionManager2 = sessionManager;
                        if (z) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        this.L$0$5f790d9c = $this$withLock_u24default$iv;
                        this.L$1$5f790d9c = null;
                        this.label = 2;
                        if (sessionManager2.validateSessionInternal(z2, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        Unit unit = Unit.INSTANCE;
                        $this$withLock_u24default$iv.unlock((Object) null);
                        return Unit.INSTANCE;
                    case 1:
                        z = this.Z$0;
                        sessionManager = this.L$1$5f790d9c;
                        $this$withLock_u24default$iv = this.L$0$5f790d9c;
                        ResultKt.throwOnFailure($result);
                        sessionManager2 = sessionManager;
                        if (z) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        this.L$0$5f790d9c = $this$withLock_u24default$iv;
                        this.L$1$5f790d9c = null;
                        this.label = 2;
                        if (sessionManager2.validateSessionInternal(z2, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        Unit unit2 = Unit.INSTANCE;
                        $this$withLock_u24default$iv.unlock((Object) null);
                        return Unit.INSTANCE;
                    case 2:
                        $this$withLock_u24default$iv = this.L$0$5f790d9c;
                        ResultKt.throwOnFailure($result);
                        Unit unit3 = Unit.INSTANCE;
                        $this$withLock_u24default$iv.unlock((Object) null);
                        return Unit.INSTANCE;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } catch (Throwable th) {
                $this$withLock_u24default$iv.unlock((Object) null);
                throw th;
            }
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
        }
    }

    public final Object validateSession(boolean forceRefresh, Continuation<? super Unit> continuation) {
        Object objAwait = BuildersKt.async$default(this.scope, (CoroutineContext) null, (CoroutineStart) null, new C02882(forceRefresh, null), 3, (Object) null).await(continuation);
        return objAwait == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objAwait : Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:17:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:19:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:25:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:27:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:32:0x0144  */
    /* JADX WARN: Code duplicated, block: B:34:0x0148  */
    /* JADX WARN: Code duplicated, block: B:35:0x014d  */
    /* JADX WARN: Code duplicated, block: B:39:0x017a  */
    /* JADX WARN: Code duplicated, block: B:44:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:46:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:48:0x01e0  */
    /* JADX WARN: Code duplicated, block: B:54:0x0237 A[PHI: r12 r13
  0x0237: PHI (r12v4 java.lang.Object) = (r12v5 java.lang.Object), (r12v6 java.lang.Object) binds: [B:52:0x021e, B:45:0x01ab] A[DONT_GENERATE, DONT_INLINE]
  0x0237: PHI (r13v2 'user' com.darkdeveloper.kawaiianimes.domain.model.User) = 
  (r13v3 'user' com.darkdeveloper.kawaiianimes.domain.model.User)
  (r13v4 'user' com.darkdeveloper.kawaiianimes.domain.model.User)
 binds: [B:52:0x021e, B:45:0x01ab] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:56:0x025f  */
    /* JADX WARN: Code duplicated, block: B:60:0x027c  */
    /* JADX WARN: Code duplicated, block: B:62:0x0287  */
    /* JADX WARN: Code duplicated, block: B:64:0x02af  */
    /* JADX WARN: Code duplicated, block: B:66:0x02c7  */
    /* JADX WARN: Code duplicated, block: B:68:0x02ef  */
    /* JADX WARN: Code duplicated, block: B:71:0x0301  */
    /* JADX WARN: Code duplicated, block: B:75:0x0312 A[ADDED_TO_REGION, REMOVE] */
    /* JADX WARN: Code duplicated, block: B:77:0x0317  */
    /* JADX WARN: Code duplicated, block: B:79:0x0321  */
    /* JADX WARN: Code duplicated, block: B:7:0x0026  */
    /* JADX WARN: Code duplicated, block: B:83:0x0332 A[ADDED_TO_REGION, REMOVE] */
    /* JADX WARN: Code duplicated, block: B:85:0x0337  */
    public final Object validateSessionInternal(boolean forceRefresh, Continuation<? super Unit> continuation) {
        C02891 c02891;
        User user;
        Object obj;
        Object objMo245renewPremiumEntitlementIoAF18A;
        SessionState initialState;
        Object objMo237getUserDataIoAF18A;
        Object objFirst;
        Throwable error;
        BaseLogger this_$iv$iv;
        boolean z;
        boolean z2;
        BaseLogger this_$iv$iv2;
        BaseLogger this_$iv$iv3;
        User user2;
        SessionState sessionState;
        BaseLogger this_$iv$iv4;
        String str;
        TimeSource.Monotonic.ValueTimeMark lastMark;
        long elapsedMs;
        BaseLogger this_$iv$iv5;
        if (continuation instanceof C02891) {
            C02891 c02892 = (C02891) continuation;
            c02891 = c02892;
            if ((c02892.label & Integer.MIN_VALUE) != 0) {
                c02891.label -= Integer.MIN_VALUE;
            } else {
                c02891 = new C02891(continuation);
            }
        } else {
            c02891 = new C02891(continuation);
        }
        Object $result = c02891.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c02891.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                Flow flow = this._sessionState;
                SessionManager$validateSessionInternal$initialState$1 sessionManager$validateSessionInternal$initialState$1 = new SessionManager$validateSessionInternal$initialState$1(null);
                C02891 c02893 = c02891;
                c02893.Z$0 = forceRefresh;
                c02891.label = 1;
                objFirst = FlowKt.first(flow, sessionManager$validateSessionInternal$initialState$1, c02893);
                if (objFirst == coroutine_suspended) {
                    return coroutine_suspended;
                }
                sessionState = (SessionState) objFirst;
                initialState = sessionState;
                if (!(sessionState instanceof SessionState.LoggedIn)) {
                    return Unit.INSTANCE;
                }
                if (!forceRefresh && (lastMark = this.lastValidationMark) != null) {
                    elapsedMs = Duration.getInWholeMilliseconds-impl(TimeSource.Monotonic.ValueTimeMark.minus-6eNON_k(this.timeSource.markNow-z9LOYto(), lastMark.unbox-impl()));
                    if (elapsedMs < NORMAL_COOLDOWN_MS) {
                        BaseLogger baseLogger = this.log;
                        baseLogger.getTag();
                        this_$iv$iv5 = baseLogger;
                        if (this_$iv$iv5.getConfig().getMinSeverity().compareTo(Severity.Debug) <= 0) {
                            String str2 = "Rate-limited: faltan " + ((NORMAL_COOLDOWN_MS - elapsedMs) / 1000) + "s para siguiente validación";
                        }
                        return Unit.INSTANCE;
                    }
                }
                this.lastValidationMark = TimeSource.Monotonic.ValueTimeMark.box-impl(this.timeSource.markNow-z9LOYto());
                BaseLogger baseLogger2 = this.log;
                baseLogger2.getTag();
                this_$iv$iv4 = baseLogger2;
                if (this_$iv$iv4.getConfig().getMinSeverity().compareTo(Severity.Info) <= 0) {
                    if (forceRefresh) {
                        str = " (forzado)";
                    } else {
                        str = "";
                    }
                    String str3 = "Validando token" + str + "...";
                }
                AuthRepository authRepository = this.authRepository;
                C02891 c02894 = c02891;
                c02894.L$0 = SpillingKt.nullOutSpilledVariable(initialState);
                c02891.Z$0 = forceRefresh;
                c02891.label = 2;
                objMo237getUserDataIoAF18A = authRepository.mo237getUserDataIoAF18A(c02894);
                if (objMo237getUserDataIoAF18A == coroutine_suspended) {
                    return coroutine_suspended;
                }
                obj = objMo237getUserDataIoAF18A;
                if (Result.isSuccess-impl(objMo237getUserDataIoAF18A)) {
                    user2 = (User) obj;
                    user = user2;
                    if (user2.isPremium() > 0) {
                        AuthRepository authRepository2 = this.authRepository;
                        C02891 c02895 = c02891;
                        c02895.L$0 = SpillingKt.nullOutSpilledVariable(initialState);
                        c02891.L$1 = obj;
                        c02891.L$2$5f790d9c = user;
                        c02891.Z$0 = forceRefresh;
                        c02891.label = 3;
                        objMo245renewPremiumEntitlementIoAF18A = authRepository2.mo245renewPremiumEntitlementIoAF18A(c02895);
                        if (objMo245renewPremiumEntitlementIoAF18A == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        switch ((int) SwitchBootstraps.typeSwitch(MethodHandles.lookup(), "typeSwitch", MethodType.methodType(Integer.TYPE, Object.class, Integer.TYPE), InvalidTokenException.class, CancellationException.class).dynamicInvoker().invoke(Result.exceptionOrNull-impl(objMo245renewPremiumEntitlementIoAF18A), 0) /* invoke-custom */) {
                            case 0:
                            case 1:
                                break;
                            default:
                                BaseLogger baseLogger3 = this.log;
                                baseLogger3.getTag();
                                this_$iv$iv3 = baseLogger3;
                                if (this_$iv$iv3.getConfig().getMinSeverity().compareTo(Severity.Info) <= 0) {
                                    String str4 = "Token válido — user: " + user.getName();
                                }
                                updateCurrentUser(user);
                                cancelRetry();
                                break;
                        }
                    } else {
                        BaseLogger baseLogger4 = this.log;
                        baseLogger4.getTag();
                        this_$iv$iv3 = baseLogger4;
                        if (this_$iv$iv3.getConfig().getMinSeverity().compareTo(Severity.Info) <= 0) {
                            String str5 = "Token válido — user: " + user.getName();
                        }
                        updateCurrentUser(user);
                        cancelRetry();
                    }
                }
                error = Result.exceptionOrNull-impl(obj);
                if (error != null) {
                    if (error instanceof InvalidTokenException) {
                        BaseLogger baseLogger5 = this.log;
                        baseLogger5.getTag();
                        this_$iv$iv2 = baseLogger5;
                        if (this_$iv$iv2.getConfig().getMinSeverity().compareTo(Severity.Warn) <= 0) {
                            String str6 = "Token inválido (401) — cerrando sesión: " + error.getMessage();
                        }
                        cancelRetry();
                        forceLogout(LogoutReason.SESSION_EXPIRED);
                    } else {
                        BaseLogger baseLogger6 = this.log;
                        baseLogger6.getTag();
                        this_$iv$iv = baseLogger6;
                        if (this_$iv$iv.getConfig().getMinSeverity().compareTo(Severity.Warn) <= 0) {
                            String str7 = "Error de red validando token — manteniendo sesión local: " + error.getMessage();
                        }
                        Job job = this.premiumHeartbeatJob;
                        z = job != null && job.isActive();
                        if (!z) {
                            Job job2 = this.retryJob;
                            z2 = job2 != null && job2.isActive();
                            if (!z2) {
                                this.retryJob = BuildersKt.launch$default(this.scope, (CoroutineContext) null, (CoroutineStart) null, new C02851(null), 3, (Object) null);
                            }
                        }
                    }
                }
                return Unit.INSTANCE;
            case 1:
                forceRefresh = c02891.Z$0;
                ResultKt.throwOnFailure($result);
                objFirst = $result;
                sessionState = (SessionState) objFirst;
                initialState = sessionState;
                if (!(sessionState instanceof SessionState.LoggedIn)) {
                    return Unit.INSTANCE;
                }
                if (!forceRefresh) {
                    elapsedMs = Duration.getInWholeMilliseconds-impl(TimeSource.Monotonic.ValueTimeMark.minus-6eNON_k(this.timeSource.markNow-z9LOYto(), lastMark.unbox-impl()));
                    if (elapsedMs < NORMAL_COOLDOWN_MS) {
                        BaseLogger baseLogger7 = this.log;
                        baseLogger7.getTag();
                        this_$iv$iv5 = baseLogger7;
                        if (this_$iv$iv5.getConfig().getMinSeverity().compareTo(Severity.Debug) <= 0) {
                            String str8 = "Rate-limited: faltan " + ((NORMAL_COOLDOWN_MS - elapsedMs) / 1000) + "s para siguiente validación";
                        }
                        return Unit.INSTANCE;
                    }
                }
                this.lastValidationMark = TimeSource.Monotonic.ValueTimeMark.box-impl(this.timeSource.markNow-z9LOYto());
                BaseLogger baseLogger8 = this.log;
                baseLogger8.getTag();
                this_$iv$iv4 = baseLogger8;
                if (this_$iv$iv4.getConfig().getMinSeverity().compareTo(Severity.Info) <= 0) {
                    if (forceRefresh) {
                        str = " (forzado)";
                    } else {
                        str = "";
                    }
                    String str9 = "Validando token" + str + "...";
                }
                AuthRepository authRepository3 = this.authRepository;
                C02891 c02896 = c02891;
                c02896.L$0 = SpillingKt.nullOutSpilledVariable(initialState);
                c02891.Z$0 = forceRefresh;
                c02891.label = 2;
                objMo237getUserDataIoAF18A = authRepository3.mo237getUserDataIoAF18A(c02896);
                if (objMo237getUserDataIoAF18A == coroutine_suspended) {
                    return coroutine_suspended;
                }
                obj = objMo237getUserDataIoAF18A;
                if (Result.isSuccess-impl(objMo237getUserDataIoAF18A)) {
                    user2 = (User) obj;
                    user = user2;
                    if (user2.isPremium() > 0) {
                        AuthRepository authRepository4 = this.authRepository;
                        C02891 c02897 = c02891;
                        c02897.L$0 = SpillingKt.nullOutSpilledVariable(initialState);
                        c02891.L$1 = obj;
                        c02891.L$2$5f790d9c = user;
                        c02891.Z$0 = forceRefresh;
                        c02891.label = 3;
                        objMo245renewPremiumEntitlementIoAF18A = authRepository4.mo245renewPremiumEntitlementIoAF18A(c02897);
                        if (objMo245renewPremiumEntitlementIoAF18A == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        switch ((int) SwitchBootstraps.typeSwitch(MethodHandles.lookup(), "typeSwitch", MethodType.methodType(Integer.TYPE, Object.class, Integer.TYPE), InvalidTokenException.class, CancellationException.class).dynamicInvoker().invoke(Result.exceptionOrNull-impl(objMo245renewPremiumEntitlementIoAF18A), 0) /* invoke-custom */) {
                            case 0:
                            case 1:
                                break;
                            default:
                                BaseLogger baseLogger9 = this.log;
                                baseLogger9.getTag();
                                this_$iv$iv3 = baseLogger9;
                                if (this_$iv$iv3.getConfig().getMinSeverity().compareTo(Severity.Info) <= 0) {
                                    String str10 = "Token válido — user: " + user.getName();
                                }
                                updateCurrentUser(user);
                                cancelRetry();
                                break;
                        }
                    } else {
                        BaseLogger baseLogger10 = this.log;
                        baseLogger10.getTag();
                        this_$iv$iv3 = baseLogger10;
                        if (this_$iv$iv3.getConfig().getMinSeverity().compareTo(Severity.Info) <= 0) {
                            String str11 = "Token válido — user: " + user.getName();
                        }
                        updateCurrentUser(user);
                        cancelRetry();
                    }
                }
                error = Result.exceptionOrNull-impl(obj);
                if (error != null) {
                    if (error instanceof InvalidTokenException) {
                        BaseLogger baseLogger11 = this.log;
                        baseLogger11.getTag();
                        this_$iv$iv2 = baseLogger11;
                        if (this_$iv$iv2.getConfig().getMinSeverity().compareTo(Severity.Warn) <= 0) {
                            String str12 = "Token inválido (401) — cerrando sesión: " + error.getMessage();
                        }
                        cancelRetry();
                        forceLogout(LogoutReason.SESSION_EXPIRED);
                    } else {
                        BaseLogger baseLogger12 = this.log;
                        baseLogger12.getTag();
                        this_$iv$iv = baseLogger12;
                        if (this_$iv$iv.getConfig().getMinSeverity().compareTo(Severity.Warn) <= 0) {
                            String str13 = "Error de red validando token — manteniendo sesión local: " + error.getMessage();
                        }
                        Job job3 = this.premiumHeartbeatJob;
                        if (job3 != null) {
                            z = false;
                        }
                        if (!z) {
                            Job job4 = this.retryJob;
                            if (job4 != null) {
                                z2 = false;
                            }
                            if (!z2) {
                                this.retryJob = BuildersKt.launch$default(this.scope, (CoroutineContext) null, (CoroutineStart) null, new C02851(null), 3, (Object) null);
                            }
                        }
                    }
                }
                return Unit.INSTANCE;
            case 2:
                forceRefresh = c02891.Z$0;
                initialState = (SessionState) c02891.L$0;
                ResultKt.throwOnFailure($result);
                objMo237getUserDataIoAF18A = ((Result) $result).unbox-impl();
                obj = objMo237getUserDataIoAF18A;
                if (Result.isSuccess-impl(objMo237getUserDataIoAF18A)) {
                    user2 = (User) obj;
                    user = user2;
                    if (user2.isPremium() > 0) {
                        AuthRepository authRepository5 = this.authRepository;
                        C02891 c02898 = c02891;
                        c02898.L$0 = SpillingKt.nullOutSpilledVariable(initialState);
                        c02891.L$1 = obj;
                        c02891.L$2$5f790d9c = user;
                        c02891.Z$0 = forceRefresh;
                        c02891.label = 3;
                        objMo245renewPremiumEntitlementIoAF18A = authRepository5.mo245renewPremiumEntitlementIoAF18A(c02898);
                        if (objMo245renewPremiumEntitlementIoAF18A == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        switch ((int) SwitchBootstraps.typeSwitch(MethodHandles.lookup(), "typeSwitch", MethodType.methodType(Integer.TYPE, Object.class, Integer.TYPE), InvalidTokenException.class, CancellationException.class).dynamicInvoker().invoke(Result.exceptionOrNull-impl(objMo245renewPremiumEntitlementIoAF18A), 0) /* invoke-custom */) {
                            case 0:
                            case 1:
                                break;
                            default:
                                BaseLogger baseLogger13 = this.log;
                                baseLogger13.getTag();
                                this_$iv$iv3 = baseLogger13;
                                if (this_$iv$iv3.getConfig().getMinSeverity().compareTo(Severity.Info) <= 0) {
                                    String str14 = "Token válido — user: " + user.getName();
                                }
                                updateCurrentUser(user);
                                cancelRetry();
                                break;
                        }
                    } else {
                        BaseLogger baseLogger14 = this.log;
                        baseLogger14.getTag();
                        this_$iv$iv3 = baseLogger14;
                        if (this_$iv$iv3.getConfig().getMinSeverity().compareTo(Severity.Info) <= 0) {
                            String str15 = "Token válido — user: " + user.getName();
                        }
                        updateCurrentUser(user);
                        cancelRetry();
                    }
                }
                error = Result.exceptionOrNull-impl(obj);
                if (error != null) {
                    if (error instanceof InvalidTokenException) {
                        BaseLogger baseLogger15 = this.log;
                        baseLogger15.getTag();
                        this_$iv$iv2 = baseLogger15;
                        if (this_$iv$iv2.getConfig().getMinSeverity().compareTo(Severity.Warn) <= 0) {
                            String str16 = "Token inválido (401) — cerrando sesión: " + error.getMessage();
                        }
                        cancelRetry();
                        forceLogout(LogoutReason.SESSION_EXPIRED);
                    } else {
                        BaseLogger baseLogger16 = this.log;
                        baseLogger16.getTag();
                        this_$iv$iv = baseLogger16;
                        if (this_$iv$iv.getConfig().getMinSeverity().compareTo(Severity.Warn) <= 0) {
                            String str17 = "Error de red validando token — manteniendo sesión local: " + error.getMessage();
                        }
                        Job job5 = this.premiumHeartbeatJob;
                        if (job5 != null) {
                            z = false;
                        }
                        if (!z) {
                            Job job6 = this.retryJob;
                            if (job6 != null) {
                                z2 = false;
                            }
                            if (!z2) {
                                this.retryJob = BuildersKt.launch$default(this.scope, (CoroutineContext) null, (CoroutineStart) null, new C02851(null), 3, (Object) null);
                            }
                        }
                    }
                }
                return Unit.INSTANCE;
            case 3:
                boolean z3 = c02891.Z$0;
                user = c02891.L$2$5f790d9c;
                obj = c02891.L$1;
                ResultKt.throwOnFailure($result);
                objMo245renewPremiumEntitlementIoAF18A = ((Result) $result).unbox-impl();
                switch ((int) SwitchBootstraps.typeSwitch(MethodHandles.lookup(), "typeSwitch", MethodType.methodType(Integer.TYPE, Object.class, Integer.TYPE), InvalidTokenException.class, CancellationException.class).dynamicInvoker().invoke(Result.exceptionOrNull-impl(objMo245renewPremiumEntitlementIoAF18A), 0) /* invoke-custom */) {
                    case 0:
                    case 1:
                        break;
                    default:
                        BaseLogger baseLogger17 = this.log;
                        baseLogger17.getTag();
                        this_$iv$iv3 = baseLogger17;
                        if (this_$iv$iv3.getConfig().getMinSeverity().compareTo(Severity.Info) <= 0) {
                            String str18 = "Token válido — user: " + user.getName();
                        }
                        updateCurrentUser(user);
                        cancelRetry();
                        break;
                }
                error = Result.exceptionOrNull-impl(obj);
                if (error != null) {
                    if (error instanceof InvalidTokenException) {
                        BaseLogger baseLogger18 = this.log;
                        baseLogger18.getTag();
                        this_$iv$iv2 = baseLogger18;
                        if (this_$iv$iv2.getConfig().getMinSeverity().compareTo(Severity.Warn) <= 0) {
                            String str19 = "Token inválido (401) — cerrando sesión: " + error.getMessage();
                        }
                        cancelRetry();
                        forceLogout(LogoutReason.SESSION_EXPIRED);
                    } else {
                        BaseLogger baseLogger19 = this.log;
                        baseLogger19.getTag();
                        this_$iv$iv = baseLogger19;
                        if (this_$iv$iv.getConfig().getMinSeverity().compareTo(Severity.Warn) <= 0) {
                            String str110 = "Error de red validando token — manteniendo sesión local: " + error.getMessage();
                        }
                        Job job7 = this.premiumHeartbeatJob;
                        if (job7 != null) {
                            z = false;
                        }
                        if (!z) {
                            Job job8 = this.retryJob;
                            if (job8 != null) {
                                z2 = false;
                            }
                            if (!z2) {
                                this.retryJob = BuildersKt.launch$default(this.scope, (CoroutineContext) null, (CoroutineStart) null, new C02851(null), 3, (Object) null);
                            }
                        }
                    }
                }
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.session.SessionManager$scheduleRetry$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SessionManager.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/session/SessionManager$scheduleRetry$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
    @DebugMetadata(f = "SessionManager.kt", l = {281, 284}, nl = {282, 286}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.data.session.SessionManager$scheduleRetry$1", v = 2)
    @SourceDebugExtension({"SMAP\nSessionManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SessionManager.kt\ncom/darkdeveloper/kawaiianimes/data/session/SessionManager$scheduleRetry$1\n+ 2 Logger.kt\nco/touchlab/kermit/Logger\n+ 3 BaseLogger.kt\nco/touchlab/kermit/BaseLogger\n*L\n1#1,398:1\n71#2,2:399\n73#2:410\n102#2,2:411\n104#2:422\n31#3,9:401\n31#3,9:413\n*S KotlinDebug\n*F\n+ 1 SessionManager.kt\ncom/darkdeveloper/kawaiianimes/data/session/SessionManager$scheduleRetry$1\n*L\n280#1:399,2\n280#1:410\n283#1:411,2\n283#1:422\n280#1:401,9\n283#1:413,9\n*E\n"})
    static final class C02851 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private int label;

        C02851(Continuation<? super C02851> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            return SessionManager.this.new C02851(continuation);
        }

        private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
            return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:11:0x007a  */
        /* JADX WARN: Code duplicated, block: B:13:0x00b6  */
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    BaseLogger baseLogger = SessionManager.this.log;
                    baseLogger.getTag();
                    BaseLogger this_$iv$iv = baseLogger;
                    this_$iv$iv.getConfig().getMinSeverity().compareTo(Severity.Debug);
                    this.label = 1;
                    if (DelayKt.delay(30000L, (Continuation) this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    if (SessionManager.this._sessionState.getValue() instanceof SessionState.LoggedIn) {
                        BaseLogger baseLogger2 = SessionManager.this.log;
                        baseLogger2.getTag();
                        BaseLogger this_$iv$iv2 = baseLogger2;
                        this_$iv$iv2.getConfig().getMinSeverity().compareTo(Severity.Info);
                        this.label = 2;
                        if (SessionManager.this.validateSession(true, (Continuation) this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                    return Unit.INSTANCE;
                case 1:
                    ResultKt.throwOnFailure($result);
                    if (SessionManager.this._sessionState.getValue() instanceof SessionState.LoggedIn) {
                        BaseLogger baseLogger3 = SessionManager.this.log;
                        baseLogger3.getTag();
                        BaseLogger this_$iv$iv3 = baseLogger3;
                        this_$iv$iv3.getConfig().getMinSeverity().compareTo(Severity.Info);
                        this.label = 2;
                        if (SessionManager.this.validateSession(true, (Continuation) this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                    return Unit.INSTANCE;
                case 2:
                    ResultKt.throwOnFailure($result);
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
        }
    }

    private final void scheduleRetry() {
        Job job = this.retryJob;
        boolean z = job != null && job.isActive();
        if (z) {
            return;
        }
        this.retryJob = BuildersKt.launch$default(this.scope, (CoroutineContext) null, (CoroutineStart) null, new C02851(null), 3, (Object) null);
    }

    private void onHostForeground() {
        this.premiumForeground.trySend-JP2dKIU(Unit.INSTANCE);
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.session.SessionManager$startPremiumHeartbeat$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SessionManager.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/session/SessionManager$startPremiumHeartbeat$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
    @DebugMetadata(f = "SessionManager.kt", l = {306, 309}, nl = {307, 311}, i = {1}, s = {"L$0"}, n = {"state"}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.data.session.SessionManager$startPremiumHeartbeat$1", v = 2)
    @SourceDebugExtension({"SMAP\nSessionManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SessionManager.kt\ncom/darkdeveloper/kawaiianimes/data/session/SessionManager$startPremiumHeartbeat$1\n+ 2 Logger.kt\nco/touchlab/kermit/Logger\n+ 3 BaseLogger.kt\nco/touchlab/kermit/BaseLogger\n*L\n1#1,398:1\n102#2,2:399\n104#2:410\n71#2,2:411\n73#2:422\n31#3,9:401\n31#3,9:413\n*S KotlinDebug\n*F\n+ 1 SessionManager.kt\ncom/darkdeveloper/kawaiianimes/data/session/SessionManager$startPremiumHeartbeat$1\n*L\n304#1:399,2\n304#1:410\n311#1:411,2\n311#1:422\n304#1:401,9\n311#1:413,9\n*E\n"})
    static final class C02861 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private Object L$0;
        private int label;

        C02861(Continuation<? super C02861> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            return SessionManager.this.new C02861(continuation);
        }

        private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
            return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:12:0x0090  */
        /* JADX WARN: Code duplicated, block: B:13:0x0097  */
        /* JADX WARN: Code duplicated, block: B:17:0x00a0  */
        /* JADX WARN: Code duplicated, block: B:19:0x00ab  */
        /* JADX WARN: Code duplicated, block: B:21:0x00c8  */
        /* JADX WARN: Code duplicated, block: B:7:0x0076  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x00c5 -> B:5:0x004f). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            /*
                Method dump skipped, instruction units count: 270
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.darkdeveloper.kawaiianimes.data.session.SessionManager.C02861.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.session.SessionManager$startPremiumHeartbeat$1$2, reason: invalid class name */
        /* JADX INFO: compiled from: SessionManager.kt */
        /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/session/SessionManager$startPremiumHeartbeat$1$2.class */
        @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
        @DebugMetadata(f = "SessionManager.kt", l = {306}, nl = {-1}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.data.session.SessionManager$startPremiumHeartbeat$1$2", v = 2)
        static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            private int label;
            private /* synthetic */ SessionManager this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass2(SessionManager $receiver, Continuation<? super AnonymousClass2> continuation) {
                super(2, continuation);
                this.this$0 = $receiver;
            }

            public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
                return new AnonymousClass2(this.this$0, continuation);
            }

            private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
                return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
            }

            public final Object invokeSuspend(Object $result) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0:
                        ResultKt.throwOnFailure($result);
                        this.label = 1;
                        if (this.this$0.premiumForeground.receive((Continuation) this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        break;
                    case 1:
                        ResultKt.throwOnFailure($result);
                        break;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                return Unit.INSTANCE;
            }

            public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
            }
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
        }
    }

    private final void startPremiumHeartbeat() {
        Job job = this.premiumHeartbeatJob;
        boolean z = job != null && job.isActive();
        if (z) {
            return;
        }
        this.premiumHeartbeatJob = BuildersKt.launch$default(this.scope, (CoroutineContext) null, (CoroutineStart) null, new C02861(null), 3, (Object) null);
    }

    private final void stopPremiumHeartbeat() {
        Job job = this.premiumHeartbeatJob;
        if (job != null) {
            Job.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.premiumHeartbeatJob = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void cancelRetry() {
        Job job = this.retryJob;
        if (job != null) {
            Job.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.retryJob = null;
    }

    public final String getToken() {
        Object value = this._sessionState.getValue();
        SessionState.LoggedIn loggedIn = value instanceof SessionState.LoggedIn ? (SessionState.LoggedIn) value : null;
        if (loggedIn != null) {
            return loggedIn.getToken();
        }
        return null;
    }

    public final User getCurrentUser() {
        Object value = this._sessionState.getValue();
        SessionState.LoggedIn loggedIn = value instanceof SessionState.LoggedIn ? (SessionState.LoggedIn) value : null;
        if (loggedIn != null) {
            return loggedIn.getUser();
        }
        return null;
    }

    public final boolean isLoggedIn() {
        return this._sessionState.getValue() instanceof SessionState.LoggedIn;
    }

    public final boolean isPremium() {
        User currentUser = getCurrentUser();
        return (currentUser != null ? currentUser.isPremium() : 0) > 0;
    }

    public final boolean isExemptFromEpisodeAds() {
        return isPremium();
    }

    public final void onLoginSuccess(User user, String token) {
        Intrinsics.checkNotNullParameter(user, "user");
        Intrinsics.checkNotNullParameter(token, "token");
        BaseLogger baseLogger = this.log;
        baseLogger.getTag();
        BaseLogger this_$iv$iv = baseLogger;
        if (this_$iv$iv.getConfig().getMinSeverity().compareTo(Severity.Info) <= 0) {
            String str = "Login exitoso: user=" + user.getName();
        }
        this._sessionState.setValue(new SessionState.LoggedIn(user, token));
        cancelRetry();
    }

    public final void updateCurrentUser(User user) {
        Intrinsics.checkNotNullParameter(user, "user");
        SessionState current = (SessionState) this._sessionState.getValue();
        if ((current instanceof SessionState.LoggedIn) && ((SessionState.LoggedIn) current).getUser().getId() == user.getId()) {
            this._sessionState.setValue(SessionState.LoggedIn.copy$default$50c1ca40((SessionState.LoggedIn) current, user, null, 2));
            BaseLogger baseLogger = this.log;
            baseLogger.getTag();
            BaseLogger this_$iv$iv = baseLogger;
            if (this_$iv$iv.getConfig().getMinSeverity().compareTo(Severity.Debug) <= 0) {
                String str = "User actualizado: " + user.getName();
            }
        }
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.session.SessionManager$updateCurrentUserLocally$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SessionManager.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/session/SessionManager$updateCurrentUserLocally$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
    @DebugMetadata(f = "SessionManager.kt", l = {379}, nl = {380}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.data.session.SessionManager$updateCurrentUserLocally$1", v = 2)
    static final class C02871 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private int label;
        private /* synthetic */ User $user;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C02871(User $user, Continuation<? super C02871> continuation) {
            super(2, continuation);
            this.$user = $user;
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            return SessionManager.this.new C02871(this.$user, continuation);
        }

        private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
            return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    if (SessionManager.this.authRepository.updateLocalUser(this.$user, (Continuation) this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    ResultKt.throwOnFailure($result);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return Unit.INSTANCE;
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
        }
    }

    public final void updateCurrentUserLocally(User user) {
        Intrinsics.checkNotNullParameter(user, "user");
        updateCurrentUser(user);
        BuildersKt.launch$default(this.scope, (CoroutineContext) null, (CoroutineStart) null, new C02871(user, null), 3, (Object) null);
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.session.SessionManager$forceLogout$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SessionManager.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/session/SessionManager$forceLogout$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
    @DebugMetadata(f = "SessionManager.kt", l = {392, 393}, nl = {393, 395}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.data.session.SessionManager$forceLogout$1", v = 2)
    @SourceDebugExtension({"SMAP\nSessionManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SessionManager.kt\ncom/darkdeveloper/kawaiianimes/data/session/SessionManager$forceLogout$1\n+ 2 Logger.kt\nco/touchlab/kermit/Logger\n+ 3 BaseLogger.kt\nco/touchlab/kermit/BaseLogger\n*L\n1#1,398:1\n133#2,2:399\n135#2:410\n31#3,9:401\n*S KotlinDebug\n*F\n+ 1 SessionManager.kt\ncom/darkdeveloper/kawaiianimes/data/session/SessionManager$forceLogout$1\n*L\n389#1:399,2\n389#1:410\n389#1:401,9\n*E\n"})
    static final class C02841 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private int label;
        private /* synthetic */ LogoutReason $reason;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C02841(LogoutReason $reason, Continuation<? super C02841> continuation) {
            super(2, continuation);
            this.$reason = $reason;
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            return SessionManager.this.new C02841(this.$reason, continuation);
        }

        private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
            return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:14:0x00b2  */
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    BaseLogger baseLogger = SessionManager.this.log;
                    LogoutReason logoutReason = this.$reason;
                    baseLogger.getTag();
                    BaseLogger this_$iv$iv = baseLogger;
                    if (this_$iv$iv.getConfig().getMinSeverity().compareTo(Severity.Warn) <= 0) {
                        String str = "Logout forzado: " + logoutReason;
                    }
                    SessionManager.access$stopPremiumHeartbeat(SessionManager.this);
                    SessionManager.this.cancelRetry();
                    this.label = 1;
                    if (SessionManager.this.authRepository.mo236logoutIoAF18A((Continuation) this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    this.label = 2;
                    if (SessionManager.this._logoutEvents.emit(this.$reason, (Continuation) this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return Unit.INSTANCE;
                case 1:
                    ResultKt.throwOnFailure($result);
                    ((Result) $result).unbox-impl();
                    this.label = 2;
                    if (SessionManager.this._logoutEvents.emit(this.$reason, (Continuation) this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return Unit.INSTANCE;
                case 2:
                    ResultKt.throwOnFailure($result);
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
        }
    }

    public final void forceLogout(LogoutReason reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        BuildersKt.launch$default(this.scope, (CoroutineContext) null, (CoroutineStart) null, new C02841(reason, null), 3, (Object) null);
    }

    public static final /* synthetic */ void access$stopPremiumHeartbeat(SessionManager $this) {
        Job job = $this.premiumHeartbeatJob;
        if (job != null) {
            Job.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        $this.premiumHeartbeatJob = null;
    }

    public static final /* synthetic */ void access$startPremiumHeartbeat(SessionManager $this) {
        Job job = $this.premiumHeartbeatJob;
        boolean z = job != null && job.isActive();
        if (z) {
            return;
        }
        $this.premiumHeartbeatJob = BuildersKt.launch$default($this.scope, (CoroutineContext) null, (CoroutineStart) null, $this.new C02861(null), 3, (Object) null);
    }
}
