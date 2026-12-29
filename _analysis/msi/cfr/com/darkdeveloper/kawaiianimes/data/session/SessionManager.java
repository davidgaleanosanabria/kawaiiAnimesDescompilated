/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  co.touchlab.kermit.BaseLogger
 *  co.touchlab.kermit.Logger
 *  co.touchlab.kermit.Severity
 *  kotlin.Metadata
 *  kotlin.NoWhenBranchMatchedException
 *  kotlin.Result
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.Boxing
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.coroutines.jvm.internal.SpillingKt
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.functions.Function3
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.Reflection
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.time.Duration
 *  kotlin.time.TimeSource$Monotonic
 *  kotlin.time.TimeSource$Monotonic$ValueTimeMark
 *  kotlinx.coroutines.BuildersKt
 *  kotlinx.coroutines.CoroutineScope
 *  kotlinx.coroutines.DelayKt
 *  kotlinx.coroutines.Job
 *  kotlinx.coroutines.TimeoutKt
 *  kotlinx.coroutines.channels.Channel
 *  kotlinx.coroutines.channels.ChannelKt
 *  kotlinx.coroutines.flow.Flow
 *  kotlinx.coroutines.flow.FlowCollector
 *  kotlinx.coroutines.flow.FlowKt
 *  kotlinx.coroutines.flow.MutableSharedFlow
 *  kotlinx.coroutines.flow.MutableStateFlow
 *  kotlinx.coroutines.flow.SharedFlow
 *  kotlinx.coroutines.flow.SharedFlowKt
 *  kotlinx.coroutines.flow.SharingStarted
 *  kotlinx.coroutines.flow.StateFlow
 *  kotlinx.coroutines.flow.StateFlowKt
 *  kotlinx.coroutines.sync.Mutex
 *  kotlinx.coroutines.sync.MutexKt
 */
package com.darkdeveloper.kawaiianimes.data.session;

import androidx.compose.runtime.internal.StabilityInferred;
import co.touchlab.kermit.BaseLogger;
import co.touchlab.kermit.Logger;
import co.touchlab.kermit.Severity;
import com.darkdeveloper.kawaiianimes.data.remote.api.InvalidTokenException;
import com.darkdeveloper.kawaiianimes.data.session.LogoutReason;
import com.darkdeveloper.kawaiianimes.data.session.SessionManager;
import com.darkdeveloper.kawaiianimes.data.session.SessionManager$special$;
import com.darkdeveloper.kawaiianimes.data.session.SessionState;
import com.darkdeveloper.kawaiianimes.domain.model.AuthState;
import com.darkdeveloper.kawaiianimes.domain.model.PremiumSessionStatus;
import com.darkdeveloper.kawaiianimes.domain.model.User;
import com.darkdeveloper.kawaiianimes.domain.repository.AuthRepository;
import java.lang.runtime.SwitchBootstraps;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.time.Duration;
import kotlin.time.TimeSource;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.TimeoutKt;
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

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000\u00a0\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u0000 N2\u00020\u0001:\u0001NB\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0004\b\u0006\u0010\u0007J\u0006\u0010#\u001a\u00020 J,\u0010$\u001a\b\u0012\u0004\u0012\u00020 0%2\u0006\u0010&\u001a\u00020\u001c2\f\u0010'\u001a\b\u0012\u0004\u0012\u00020)0(H\u0086@\u00a2\u0006\u0004\b*\u0010+J\u0018\u00108\u001a\u00020 2\b\b\u0002\u00109\u001a\u00020\u0012H\u0086@\u00a2\u0006\u0002\u0010:J\u0016\u0010;\u001a\u00020 2\u0006\u00109\u001a\u00020\u0012H\u0082@\u00a2\u0006\u0002\u0010:J\b\u0010<\u001a\u00020 H\u0002J\u0006\u0010=\u001a\u00020 J\b\u0010>\u001a\u00020 H\u0002J\b\u0010?\u001a\u00020 H\u0002J\b\u0010@\u001a\u00020 H\u0002J\b\u0010A\u001a\u0004\u0018\u00010)J\b\u0010B\u001a\u0004\u0018\u00010CJ\u0006\u0010D\u001a\u00020\u0012J\u0006\u0010E\u001a\u00020\u0012J\u0006\u0010F\u001a\u00020\u0012J\u0016\u0010G\u001a\u00020 2\u0006\u0010H\u001a\u00020C2\u0006\u0010I\u001a\u00020)J\u000e\u0010J\u001a\u00020 2\u0006\u0010H\u001a\u00020CJ\u000e\u0010K\u001a\u00020 2\u0006\u0010H\u001a\u00020CJ\u000e\u0010L\u001a\u00020 2\u0006\u0010M\u001a\u00020\u0015R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000e\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00120\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u0017\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0019\u0010\u001a\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001c0\u001b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0014\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020 0\u0014X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010!\u001a\b\u0012\u0004\u0012\u00020 0\u0017\u00a2\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0019R\u0017\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00120\u000e\u00a2\u0006\b\n\u0000\u001a\u0004\b,\u0010\u0010R\u000e\u0010-\u001a\u00020.X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0010\u0010/\u001a\u0004\u0018\u000100X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u00101\u001a\u0004\u0018\u000102X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u00103\u001a\u0004\u0018\u000102X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0014\u00104\u001a\b\u0012\u0004\u0012\u00020 05X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u00106\u001a\u000207X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00ca\u0001\f\bP\u0012\b\bQ\u0012\u0004\b\u0003\u0010\u0000\u00a8\u0006O"}, d2={"Lcom/darkdeveloper/kawaiianimes/data/session/SessionManager;", "", "authRepository", "Lcom/darkdeveloper/kawaiianimes/domain/repository/AuthRepository;", "scope", "Lkotlinx/coroutines/CoroutineScope;", "<init>", "(Lcom/darkdeveloper/kawaiianimes/domain/repository/AuthRepository;Lkotlinx/coroutines/CoroutineScope;)V", "log", "Lco/touchlab/kermit/Logger;", "_sessionState", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/darkdeveloper/kawaiianimes/data/session/SessionState;", "sessionState", "Lkotlinx/coroutines/flow/StateFlow;", "getSessionState", "()Lkotlinx/coroutines/flow/StateFlow;", "initialRestorationComplete", "", "_logoutEvents", "Lkotlinx/coroutines/flow/MutableSharedFlow;", "Lcom/darkdeveloper/kawaiianimes/data/session/LogoutReason;", "logoutEvents", "Lkotlinx/coroutines/flow/SharedFlow;", "getLogoutEvents", "()Lkotlinx/coroutines/flow/SharedFlow;", "premiumDeviceConflict", "Lkotlinx/coroutines/flow/Flow;", "Lcom/darkdeveloper/kawaiianimes/domain/model/PremiumSessionStatus;", "getPremiumDeviceConflict", "()Lkotlinx/coroutines/flow/Flow;", "_premiumDeviceDialogRequests", "", "premiumDeviceDialogRequests", "getPremiumDeviceDialogRequests", "showPremiumDeviceDialog", "resolvePremiumDeviceConflict", "Lkotlin/Result;", "conflict", "deviceIds", "", "", "resolvePremiumDeviceConflict-0E7RQCE", "(Lcom/darkdeveloper/kawaiianimes/domain/model/PremiumSessionStatus;Ljava/util/Set;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "isLoggedInFlow", "timeSource", "Lkotlin/time/TimeSource$Monotonic;", "lastValidationMark", "Lkotlin/time/TimeSource$Monotonic$ValueTimeMark;", "retryJob", "Lkotlinx/coroutines/Job;", "premiumHeartbeatJob", "premiumForeground", "Lkotlinx/coroutines/channels/Channel;", "validationMutex", "Lkotlinx/coroutines/sync/Mutex;", "validateSession", "forceRefresh", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "validateSessionInternal", "scheduleRetry", "onHostForeground", "startPremiumHeartbeat", "stopPremiumHeartbeat", "cancelRetry", "getToken", "getCurrentUser", "Lcom/darkdeveloper/kawaiianimes/domain/model/User;", "isLoggedIn", "isPremium", "isExemptFromEpisodeAds", "onLoginSuccess", "user", "token", "updateCurrentUser", "updateCurrentUserLocally", "forceLogout", "reason", "Companion", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=0)
@SourceDebugExtension(value={"SMAP\nSessionManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SessionManager.kt\ncom/darkdeveloper/kawaiianimes/data/session/SessionManager\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n+ 4 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt\n+ 5 Logger.kt\nco/touchlab/kermit/Logger\n+ 6 BaseLogger.kt\nco/touchlab/kermit/BaseLogger\n*L\n1#1,398:1\n49#2:399\n51#2:403\n45#3:400\n49#3:402\n105#4:401\n71#5,2:404\n73#5:415\n102#5,2:416\n104#5:427\n102#5,2:428\n104#5:439\n133#5,2:440\n135#5:451\n133#5,2:452\n135#5:463\n102#5,2:464\n104#5:475\n71#5,2:476\n73#5:487\n31#6,9:406\n31#6,9:418\n31#6,9:430\n31#6,9:442\n31#6,9:454\n31#6,9:466\n31#6,9:478\n*S KotlinDebug\n*F\n+ 1 SessionManager.kt\ncom/darkdeveloper/kawaiianimes/data/session/SessionManager\n*L\n114#1:399\n114#1:403\n114#1:400\n114#1:402\n114#1:401\n231#1:404,2\n231#1:415\n238#1:416,2\n238#1:427\n248#1:428,2\n248#1:439\n256#1:440,2\n256#1:451\n261#1:452,2\n261#1:463\n355#1:464,2\n355#1:475\n368#1:476,2\n368#1:487\n231#1:406,9\n238#1:418,9\n248#1:430,9\n256#1:442,9\n261#1:454,9\n355#1:466,9\n368#1:478,9\n*E\n"})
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
    private static final long NORMAL_COOLDOWN_MS = 600000L;
    private static final long RETRY_DELAY_MS = 30000L;
    private static final long PREMIUM_HEARTBEAT_MS = 30000L;

    /*
     * WARNING - void declaration
     */
    public SessionManager(AuthRepository authRepository, CoroutineScope scope) {
        void var1_1;
        void var2_2;
        Intrinsics.checkNotNullParameter((Object)authRepository, (String)"authRepository");
        Intrinsics.checkNotNullParameter((Object)scope, (String)"scope");
        this.authRepository = authRepository;
        this.scope = var2_2;
        this.log = Logger.Companion.withTag("SessionManager");
        this._sessionState = StateFlowKt.MutableStateFlow((Object)SessionState.Loading.INSTANCE);
        this.sessionState = FlowKt.asStateFlow(this._sessionState);
        this.initialRestorationComplete = StateFlowKt.MutableStateFlow((Object)Boolean.FALSE);
        this._logoutEvents = SharedFlowKt.MutableSharedFlow$default((int)0, (int)1, null, (int)5, null);
        this.logoutEvents = FlowKt.asSharedFlow(this._logoutEvents);
        this.premiumDeviceConflict = this.authRepository.observePremiumDeviceConflict();
        this._premiumDeviceDialogRequests = SharedFlowKt.MutableSharedFlow$default((int)0, (int)1, null, (int)5, null);
        this.premiumDeviceDialogRequests = FlowKt.asSharedFlow(this._premiumDeviceDialogRequests);
        Flow $this$unsafeTransform$iv$iv = (Flow)this.sessionState;
        this.isLoggedInFlow = FlowKt.stateIn((Flow)FlowKt.distinctUntilChanged((Flow)((Flow)new Flow<Boolean>((Flow)var1_1){
            private /* synthetic */ Flow $this_unsafeTransform$inlined;
            {
                this.$this_unsafeTransform$inlined = flow;
            }

            /*
             * Unable to fully structure code
             * Could not resolve type clashes
             */
            public final Object collect(FlowCollector collector, Continuation $completion) {
                if (!($completion instanceof special$$inlined$map$1$1)) ** GOTO lbl-1000
                var3_3 = $completion;
                if ((var3_3.label & -2147483648) != 0) {
                    var3_3.label -= -2147483648;
                } else lbl-1000:
                // 2 sources

                {
                    $continuation = new ContinuationImpl(this, $completion){
                        /* synthetic */ Object result;
                        int label;
                        private /* synthetic */ special$$inlined$map$1 this$0;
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
                                if (!($completion instanceof special$$inlined$map$1$2$1)) ** GOTO lbl-1000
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
                                        private /* synthetic */ special$$inlined$map$1$2 this$0;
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
                                        var8_8 = (SessionState)value;
                                        $continuation.L$0 = SpillingKt.nullOutSpilledVariable((Object)var1_1);
                                        $continuation.L$1 = SpillingKt.nullOutSpilledVariable((Object)var2_2);
                                        $continuation.L$2 = SpillingKt.nullOutSpilledVariable((Object)value);
                                        $continuation.L$3 = SpillingKt.nullOutSpilledVariable((Object)$this$map_u24lambda_u240);
                                        $continuation.label = 1;
                                        if (var7_7.emit((Object)Boxing.boxBoolean((boolean)(var8_8 instanceof SessionState.LoggedIn)), (Continuation)$continuation) == var4_4) {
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
        })), (CoroutineScope)this.scope, (SharingStarted)SharingStarted.Companion.getEagerly(), (Object)Boolean.FALSE);
        this.timeSource = TimeSource.Monotonic.INSTANCE;
        this.premiumForeground = ChannelKt.Channel$default((int)0, null, null, (int)6, null);
        this.validationMutex = MutexKt.Mutex$default((boolean)false, (int)1, null);
        BuildersKt.launch$default((CoroutineScope)this.scope, null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, null){
            private int label;
            private /* synthetic */ SessionManager this$0;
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
                        if (this.this$0.authRepository.observeSessionExpirations().collect(new FlowCollector(this.this$0){
                            private /* synthetic */ SessionManager this$0;
                            {
                                void var1_1;
                                this.this$0 = var1_1;
                            }

                            /*
                             * Unable to fully structure code
                             */
                            public final Object emit(Throwable it, Continuation<? super Unit> $completion) {
                                if (!($completion instanceof emit.1)) ** GOTO lbl-1000
                                var3_3 = $completion;
                                if ((var3_3.label & -2147483648) != 0) {
                                    var3_3.label -= -2147483648;
                                } else lbl-1000:
                                // 2 sources

                                {
                                    $continuation = new ContinuationImpl(this, $completion){
                                        Object L$0;
                                        /* synthetic */ Object result;
                                        private /* synthetic */ 1<T> this$0;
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
                                            return this.this$0.emit(null, (Continuation<Unit>)((Continuation)this));
                                        }
                                    };
                                }
                                $result = $continuation.result;
                                var4_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                switch ($continuation.label) {
                                    case 0: {
                                        ResultKt.throwOnFailure((Object)$result);
                                        $continuation.L$0 = SpillingKt.nullOutSpilledVariable((Object)it);
                                        $continuation.label = 1;
                                        v0 = SessionManager.access$getAuthRepository$p(this.this$0).getToken$72b156b5($continuation);
                                        if (v0 == var4_4) {
                                            return var4_4;
                                        }
                                        ** GOTO lbl22
                                    }
                                    case 1: {
                                        it = (Throwable)$continuation.L$0;
                                        ResultKt.throwOnFailure((Object)$result);
                                        v0 = $result;
lbl22:
                                        // 2 sources

                                        if (v0 != null) break;
                                        SessionManager.access$stopPremiumHeartbeat(this.this$0);
                                        SessionManager.access$cancelRetry(this.this$0);
                                        SessionManager.access$get_sessionState$p(this.this$0).setValue((Object)SessionState.LoggedOut.INSTANCE);
                                        $continuation.L$0 = SpillingKt.nullOutSpilledVariable((Object)var1_1);
                                        $continuation.label = 2;
                                        if (SessionManager.access$get_logoutEvents$p(this.this$0).emit((Object)LogoutReason.SESSION_EXPIRED, (Continuation)$continuation) == var4_4) {
                                            return var4_4;
                                        }
                                        ** GOTO lbl35
                                    }
                                    case 2: {
                                        (Throwable)var3_3.L$0;
                                        ResultKt.throwOnFailure((Object)var2_2);
lbl35:
                                        // 2 sources

                                        return Unit.INSTANCE;
                                    }
                                }
                                return Unit.INSTANCE;
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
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
        FlowKt.launchIn((Flow)FlowKt.onEach((Flow)FlowKt.distinctUntilChanged((Flow)FlowKt.flowCombine(this.authRepository.observeAuthState(), (Flow)((Flow)this.initialRestorationComplete), (Function3)((Function3)new Function3<AuthState, Boolean, Continuation<? super AuthState>, Object>(null){
            private int label;
            private /* synthetic */ AuthState L$0$5f790d9c;
            private /* synthetic */ boolean Z$0;
            {
                void var1_1;
            }

            /*
             * WARNING - void declaration
             */
            public final Object invokeSuspend(Object $result) {
                void authState;
                void var1_1;
                AuthState authState2 = this.L$0$5f790d9c;
                boolean bl = this.Z$0;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                ResultKt.throwOnFailure((Object)var1_1);
                if (authState instanceof AuthState.LoggedOut && !bl) {
                    return AuthState.Loading.INSTANCE;
                }
                return authState2;
            }

            /*
             * WARNING - void declaration
             */
            private static Object invoke(AuthState p1, boolean p2, Continuation<? super AuthState> p3) {
                void var1_1;
                AuthState authState;
                var var2_2;
                var2_2 = new /* invalid duplicate definition of identical inner class */;
                v0.L$0$5f790d9c = authState;
                var2_2.Z$0 = var1_1;
                return var2_2.invokeSuspend(Unit.INSTANCE);
            }
        }))), (Function2)((Function2)new Function2<AuthState, Continuation<? super Unit>, Object>(this, null){
            private int label;
            private /* synthetic */ Object L$0;
            private /* synthetic */ SessionManager this$0;
            {
                void var2_2;
                void var1_1;
                this.this$0 = var1_1;
                super(2, (Continuation)var2_2);
            }

            /*
             * WARNING - void declaration
             */
            public final Object invokeSuspend(Object $result) {
                void var1_1;
                void var3_3;
                void authState;
                AuthState authState2 = (AuthState)this.L$0;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                ResultKt.throwOnFailure((Object)$result);
                SessionState newState = switch (SwitchBootstraps.typeSwitch("typeSwitch", new Object[]{AuthState.Loading.class, AuthState.LoggedIn.class, AuthState.LoggedOut.class}, (Object)authState, 0)) {
                    case 0 -> SessionState.Loading.INSTANCE;
                    case 1 -> new SessionState.LoggedIn(((AuthState.LoggedIn)authState).getUser(), ((AuthState.LoggedIn)authState).getToken());
                    case 2 -> SessionState.LoggedOut.INSTANCE;
                    default -> throw new NoWhenBranchMatchedException();
                };
                this.this$0._sessionState.setValue((Object)newState);
                Logger $this$iv = this.this$0.log;
                $this$iv.getTag();
                $this$iv = (BaseLogger)$this$iv;
                Severity severity$iv$iv = Severity.Debug;
                if (authState2.getConfig().getMinSeverity().compareTo((Enum)var3_3) <= 0) {
                    String cfr_ignored_0 = "Session state: " + Reflection.getOrCreateKotlinClass(newState.getClass()).getSimpleName();
                }
                if (newState instanceof SessionState.LoggedIn && ((SessionState.LoggedIn)var1_1).getUser().isPremium() > 0) {
                    SessionManager.access$startPremiumHeartbeat(this.this$0);
                } else {
                    SessionManager.access$stopPremiumHeartbeat(this.this$0);
                }
                return Unit.INSTANCE;
            }

            /*
             * WARNING - void declaration
             */
            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                void var1_1;
                3 var2_2;
                var2_2 = new /* invalid duplicate definition of identical inner class */;
                v0.L$0 = var1_1;
                return (Continuation)var2_2;
            }

            /*
             * WARNING - void declaration
             */
            private Object invoke(AuthState p1, Continuation<? super Unit> p2) {
                void var2_2;
                void var1_1;
                return (this.create(var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
            }
        })), (CoroutineScope)this.scope);
        BuildersKt.launch$default((CoroutineScope)this.scope, null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, null){
            private Object L$0;
            private int label;
            private /* synthetic */ SessionManager this$0;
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
                var3_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)$result);
                        this.label = 1;
                        v0 = FlowKt.first(SessionManager.access$getAuthRepository$p(this.this$0).observeAuthState(), (Function2)((Function2)new Function2<AuthState, Continuation<? super Boolean>, Object>(null){
                            private int label;
                            private /* synthetic */ Object L$0;
                            {
                                void var1_1;
                            }

                            /*
                             * WARNING - void declaration
                             */
                            public final Object invokeSuspend(Object $result) {
                                void var1_1;
                                AuthState authState = (AuthState)this.L$0;
                                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                ResultKt.throwOnFailure((Object)var1_1);
                                return Boxing.boxBoolean((!(authState instanceof AuthState.Loading) ? 1 : 0) != 0);
                            }

                            /*
                             * WARNING - void declaration
                             */
                            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                                void var1_1;
                                initialAuthState.1 var2_2;
                                var2_2 = new /* invalid duplicate definition of identical inner class */;
                                v0.L$0 = var1_1;
                                return (Continuation)var2_2;
                            }

                            /*
                             * WARNING - void declaration
                             */
                            private Object invoke(AuthState p1, Continuation<? super Boolean> p2) {
                                void var2_2;
                                void var1_1;
                                return (this.create(var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
                            }
                        }), (Continuation)((Continuation)this));
                        if (v0 == var3_2) {
                            return var3_2;
                        }
                        ** GOTO lbl13
                    }
                    case 1: {
                        ResultKt.throwOnFailure((Object)$result);
                        v0 = $result;
lbl13:
                        // 2 sources

                        if ((initialAuthState = (AuthState)v0) instanceof AuthState.LoggedOut) {
                            this.L$0 = SpillingKt.nullOutSpilledVariable((Object)initialAuthState);
                            this.label = 2;
                            if (SessionManager.access$getAuthRepository$p(this.this$0).attemptLegacyMigration((Continuation<? super Unit>)((Continuation)this)) == var3_2) {
                                return var3_2;
                            }
                        }
                        ** GOTO lbl22
                    }
                    case 2: {
                        initialAuthState = (AuthState)this.L$0;
                        ResultKt.throwOnFailure((Object)$result);
lbl22:
                        // 2 sources

                        SessionManager.access$getInitialRestorationComplete$p(this.this$0).setValue((Object)Boxing.boxBoolean((boolean)true));
                        this.L$0 = SpillingKt.nullOutSpilledVariable((Object)var2_3);
                        this.label = 3;
                        if (SessionManager.validateSession$default$7300ee83(this.this$0, false, (Continuation)this, 1) == var3_2) {
                            return var3_2;
                        }
                        ** GOTO lbl32
                    }
                    case 3: {
                        (AuthState)this.L$0;
                        ResultKt.throwOnFailure((Object)var1_1);
lbl32:
                        // 2 sources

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
        this._premiumDeviceDialogRequests.tryEmit((Object)Unit.INSTANCE);
    }

    /*
     * Unable to fully structure code
     */
    public final Object resolvePremiumDeviceConflict-0E7RQCE(PremiumSessionStatus conflict, Set<String> deviceIds, Continuation<? super Result<Unit>> $completion) {
        if (!($completion instanceof resolvePremiumDeviceConflict.1)) ** GOTO lbl-1000
        var4_4 = $completion;
        if ((var4_4.label & -2147483648) != 0) {
            var4_4.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                /* synthetic */ Object result;
                private /* synthetic */ SessionManager this$0;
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
                    Object object = this.this$0.resolvePremiumDeviceConflict-0E7RQCE(null, null, (Continuation<? super Result<Unit>>)((Continuation)this));
                    if (object == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                        return object;
                    }
                    return Result.box-impl((Object)object);
                }
            };
        }
        $result = $continuation.result;
        var5_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = SpillingKt.nullOutSpilledVariable((Object)var1_1);
                $continuation.L$1 = SpillingKt.nullOutSpilledVariable((Object)var2_2);
                $continuation.label = 1;
                v0 = this.authRepository.resolvePremiumDeviceConflict-0E7RQCE(conflict, deviceIds, (Continuation<? super Result<Unit>>)$continuation);
                if (v0 == var5_5) {
                    return var5_5;
                }
                ** GOTO lbl26
            }
            case 1: {
                (Set)$continuation.L$1;
                (PremiumSessionStatus)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = ((Result)var3_3).unbox-impl();
lbl26:
                // 2 sources

                return v0;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    private StateFlow<Boolean> isLoggedInFlow() {
        return this.isLoggedInFlow;
    }

    /*
     * WARNING - void declaration
     */
    public final Object validateSession(boolean forceRefresh, Continuation<? super Unit> $completion) {
        void var2_2;
        void var1_1;
        Object object = BuildersKt.async$default((CoroutineScope)this.scope, null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, (boolean)var1_1, null){
            private Mutex L$0$5f790d9c;
            private SessionManager L$1$5f790d9c;
            private boolean Z$0;
            private int label;
            private /* synthetic */ SessionManager this$0;
            private /* synthetic */ boolean $forceRefresh;
            {
                void var3_3;
                void var2_2;
                void var1_1;
                this.this$0 = var1_1;
                this.$forceRefresh = var2_2;
                super(2, (Continuation)var3_3);
            }

            /*
             * Unable to fully structure code
             */
            public final Object invokeSuspend(Object $result) {
                var5_3 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)$result);
                        var2_4 = SessionManager.access$getValidationMutex$p(this.this$0);
                        var3_5 = this.this$0;
                        var4_6 = this.$forceRefresh;
                        this.L$0$5f790d9c = $this$withLock_u24default$iv;
                        this.L$1$5f790d9c = var3_5;
                        this.Z$0 = var4_6;
                        this.label = 1;
                        if ($this$withLock_u24default$iv.lock(null, (Continuation)this) == var5_3) {
                            return var5_3;
                        }
                        ** GOTO lbl21
                    }
                    case 1: {
                        var4_6 = this.Z$0;
                        var3_5 = this.L$1$5f790d9c;
                        $this$withLock_u24default$iv = this.L$0$5f790d9c;
                        ResultKt.throwOnFailure((Object)$result);
lbl21:
                        // 3 sources

                        this.L$0$5f790d9c = $this$withLock_u24default$iv;
                        this.L$1$5f790d9c = null;
                        this.label = 2;
                        if (SessionManager.access$validateSessionInternal(var3_5, var4_6 != false, (Continuation)this) == var5_3) {
                            return var5_3;
                        }
                    }
                    case 2: {
                        $this$withLock_u24default$iv = this.L$0$5f790d9c;
                        try {
                            ResultKt.throwOnFailure((Object)var1_1);
                        }
                        catch (Throwable var1_2) {
                            var2_4.unlock(null);
                            throw var1_2;
                        }
                        $this$withLock_u24default$iv.unlock(null);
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
        }), (int)3, null).await((Continuation)var2_2);
        if (object == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return object;
        }
        return Unit.INSTANCE;
    }

    public static /* synthetic */ Object validateSession$default$7300ee83(SessionManager sessionManager, boolean bl, Continuation continuation, int n) {
        return sessionManager.validateSession(false, (Continuation<? super Unit>)continuation);
    }

    /*
     * Unable to fully structure code
     */
    private final Object validateSessionInternal(boolean forceRefresh, Continuation<? super Unit> $completion) {
        if (!($completion instanceof validateSessionInternal.1)) ** GOTO lbl-1000
        var6_6 = $completion;
        if ((var6_6.label & -2147483648) != 0) {
            var6_6.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                boolean Z$0;
                Object L$0;
                Object L$1;
                User L$2$5f790d9c;
                /* synthetic */ Object result;
                private /* synthetic */ SessionManager this$0;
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
                    return SessionManager.access$validateSessionInternal(this.this$0, false, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var9_8 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.Z$0 = forceRefresh;
                $continuation.label = 1;
                v0 = FlowKt.first((Flow)((Flow)this._sessionState), (Function2)((Function2)new Function2<SessionState, Continuation<? super Boolean>, Object>(null){
                    private int label;
                    private /* synthetic */ Object L$0;
                    {
                        void var1_1;
                    }

                    /*
                     * WARNING - void declaration
                     */
                    public final Object invokeSuspend(Object $result) {
                        void var1_1;
                        SessionState sessionState = (SessionState)this.L$0;
                        IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        ResultKt.throwOnFailure((Object)var1_1);
                        return Boxing.boxBoolean((!(sessionState instanceof SessionState.Loading) ? 1 : 0) != 0);
                    }

                    /*
                     * WARNING - void declaration
                     */
                    public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                        void var1_1;
                        validateSessionInternal.initialState.1 var2_2;
                        var2_2 = new /* invalid duplicate definition of identical inner class */;
                        v0.L$0 = var1_1;
                        return (Continuation)var2_2;
                    }

                    /*
                     * WARNING - void declaration
                     */
                    private Object invoke(SessionState p1, Continuation<? super Boolean> p2) {
                        void var2_2;
                        void var1_1;
                        return (this.create(var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
                    }
                }), (Continuation)$continuation);
                if (v0 == var9_8) {
                    return var9_8;
                }
                ** GOTO lbl22
            }
            case 1: {
                forceRefresh = $continuation.Z$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl22:
                // 2 sources

                if (!((initialState = (SessionState)v0) instanceof SessionState.LoggedIn)) {
                    return Unit.INSTANCE;
                }
                if (!forceRefresh && (lastMark = this.lastValidationMark) != null && (elapsedMs = Duration.getInWholeMilliseconds-impl((long)TimeSource.Monotonic.ValueTimeMark.minus-6eNON_k((long)this.timeSource.markNow-z9LOYto(), (long)lastMark.unbox-impl()))) < 600000L) {
                    $this$iv = this.log;
                    $this$iv.getTag();
                    $this$iv = (BaseLogger)$this$iv;
                    severity$iv$iv = Severity.Debug;
                    if (this_$iv$iv.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv) <= 0) {
                        "Rate-limited: faltan " + (600000L - elapsedMs) / 1000L + "s para siguiente validaci\u00f3n";
                    }
                    return Unit.INSTANCE;
                }
                this.lastValidationMark = TimeSource.Monotonic.ValueTimeMark.box-impl((long)this.timeSource.markNow-z9LOYto());
                $this$iv = this.log;
                $this$iv.getTag();
                var8_13 = (BaseLogger)$this$iv;
                severity$iv$iv = Severity.Info;
                if (this_$iv$iv.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv) <= 0) {
                    "Validando token" + (severity$iv$iv != false ? " (forzado)" : "") + "...";
                }
                $continuation.L$0 = SpillingKt.nullOutSpilledVariable((Object)initialState);
                $continuation.Z$0 = severity$iv$iv;
                $continuation.label = 2;
                v1 = this.authRepository.getUserData-IoAF18A((Continuation<? super Result<User>>)$continuation);
                if (v1 == var9_8) {
                    return var9_8;
                }
                ** GOTO lbl55
            }
            case 2: {
                severity$iv$iv = $continuation.Z$0;
                initialState = (SessionState)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = severity$iv$iv = ((Result)$result).unbox-impl();
lbl55:
                // 2 sources

                if (!Result.isSuccess-impl((Object)v1)) ** GOTO lbl92
                user = (User)severity$iv$iv;
                if (user.isPremium() <= 0) ** GOTO lbl-1000
                $continuation.L$0 = SpillingKt.nullOutSpilledVariable((Object)initialState);
                $continuation.L$1 = severity$iv$iv;
                $continuation.L$2$5f790d9c = user;
                $continuation.Z$0 = severity$iv$iv;
                $continuation.label = 3;
                v2 = this.authRepository.renewPremiumEntitlement-IoAF18A((Continuation<? super Result<String>>)$continuation);
                if (v2 == var9_8) {
                    return var9_8;
                }
                ** GOTO lbl76
            }
            case 3: {
                $continuation.Z$0;
                user = $continuation.L$2$5f790d9c;
                severity$iv$iv = $continuation.L$1;
                (SessionState)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v2 = ((Result)$result).unbox-impl();
lbl76:
                // 2 sources

                elapsedMs = v2;
                this_$iv$iv = Result.exceptionOrNull-impl((Object)v2);
                switch (SwitchBootstraps.typeSwitch("typeSwitch", new Object[]{InvalidTokenException.class, CancellationException.class}, (Object)this_$iv$iv, 0)) {
                    case 0: 
                    case 1: {
                        break;
                    }
                    default: lbl-1000:
                    // 2 sources

                    {
                        $this$iv = this.log;
                        $this$iv.getTag();
                        severity$iv$iv = (BaseLogger)$this$iv;
                        severity$iv$iv = Severity.Info;
                        if (this_$iv$iv.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv) <= 0) {
                            "Token v\u00e1lido \u2014 user: " + user.getName();
                        }
                        this.updateCurrentUser(user);
                        this.cancelRetry();
                    }
                }
lbl92:
                // 3 sources

                v3 = Result.exceptionOrNull-impl((Object)severity$iv$iv);
                if (v3 != null) {
                    var4_14 = v3;
                    error = v3;
                    if (v3 instanceof InvalidTokenException) {
                        $this$iv = this.log;
                        $this$iv.getTag();
                        severity$iv$iv = (BaseLogger)$this$iv;
                        severity$iv$iv = Severity.Warn;
                        if (this_$iv$iv.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv) <= 0) {
                            "Token inv\u00e1lido (401) \u2014 cerrando sesi\u00f3n: " + error.getMessage();
                        }
                        this.cancelRetry();
                        this.forceLogout(LogoutReason.SESSION_EXPIRED);
                    } else {
                        $this$iv = this.log;
                        $this$iv.getTag();
                        this_$iv$iv = (BaseLogger)$this$iv;
                        severity$iv$iv = Severity.Warn;
                        if (var2_5.getConfig().getMinSeverity().compareTo((Enum)var3_9) <= 0) {
                            "Error de red validando token \u2014 manteniendo sesi\u00f3n local: " + var1_4.getMessage();
                        }
                        v4 = this.premiumHeartbeatJob;
                        if (!(v4 != null ? v4.isActive() : false)) {
                            var1_4 = this;
                            v5 = var1_4.retryJob;
                            if (!(v5 != null ? v5.isActive() : false)) {
                                var1_4.retryJob = BuildersKt.launch$default((CoroutineScope)var1_4.scope, null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(var1_4, null){
                                    private int label;
                                    private /* synthetic */ SessionManager this$0;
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
                                        var3_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                        switch (this.label) {
                                            case 0: {
                                                ResultKt.throwOnFailure((Object)$result);
                                                $this$iv = SessionManager.access$getLog$p(this.this$0);
                                                $this$iv.getTag();
                                                $this$iv = (BaseLogger)$this$iv;
                                                severity$iv$iv = Severity.Debug;
                                                this_$iv$iv.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv);
                                                this.label = 1;
                                                if (DelayKt.delay((long)30000L, (Continuation)((Continuation)this)) == var3_2) {
                                                    return var3_2;
                                                }
                                                ** GOTO lbl18
                                            }
                                            case 1: {
                                                ResultKt.throwOnFailure((Object)this_$iv$iv);
lbl18:
                                                // 2 sources

                                                if (SessionManager.access$get_sessionState$p(this.this$0).getValue() instanceof SessionState.LoggedIn) {
                                                    $this$iv = SessionManager.access$getLog$p(this.this$0);
                                                    $this$iv.getTag();
                                                    $this$iv = (BaseLogger)$this$iv;
                                                    severity$iv$iv = Severity.Info;
                                                    var1_1.getConfig().getMinSeverity().compareTo((Enum)var2_3);
                                                    this.label = 2;
                                                    if (this.this$0.validateSession(true, (Continuation<? super Unit>)((Continuation)this)) == var3_2) {
                                                        return var3_2;
                                                    }
                                                }
                                                ** GOTO lbl32
                                            }
                                            case 2: {
                                                ResultKt.throwOnFailure((Object)var1_1);
lbl32:
                                                // 2 sources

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
                        }
                    }
                }
                return Unit.INSTANCE;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    private final void scheduleRetry() {
        Job job2 = this.retryJob;
        boolean bl = job2 != null ? job2.isActive() : false;
        if (bl) {
            return;
        }
        this.retryJob = BuildersKt.launch$default((CoroutineScope)this.scope, null, null, (Function2)((Function2)new /* invalid duplicate definition of identical inner class */), (int)3, null);
    }

    private void onHostForeground() {
        this.premiumForeground.trySend-JP2dKIU((Object)Unit.INSTANCE);
    }

    private final void startPremiumHeartbeat() {
        Job job2 = this.premiumHeartbeatJob;
        boolean bl = job2 != null ? job2.isActive() : false;
        if (bl) {
            return;
        }
        this.premiumHeartbeatJob = BuildersKt.launch$default((CoroutineScope)this.scope, null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, null){
            private Object L$0;
            private int label;
            private /* synthetic */ SessionManager this$0;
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
                var3_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)$result);
                        $this$iv = SessionManager.access$getLog$p(this.this$0);
                        $this$iv.getTag();
                        $this$iv = (BaseLogger)$this$iv;
                        severity$iv$iv = Severity.Info;
                        this_$iv$iv.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv);
lbl12:
                        // 3 sources

                        while (true) {
                            this.L$0 = null;
                            this.label = 1;
                            if (TimeoutKt.withTimeoutOrNull((long)30000L, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this.this$0, null){
                                private int label;
                                private /* synthetic */ SessionManager this$0;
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
                                            if (SessionManager.access$getPremiumForeground$p(this.this$0).receive((Continuation)this) != object) return Unit.INSTANCE;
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
                            }), (Continuation)((Continuation)this)) == var3_2) {
                                return var3_2;
                            }
                            ** GOTO lbl20
                            break;
                        }
                    }
                    case 1: {
                        ResultKt.throwOnFailure((Object)this_$iv$iv);
lbl20:
                        // 2 sources

                        if (((this_$iv$iv = SessionManager.access$get_sessionState$p(this.this$0).getValue()) instanceof SessionState.LoggedIn != false ? (SessionState.LoggedIn)this_$iv$iv : null) == null) break;
                        if ((state = state).getUser().isPremium() <= 0) break;
                        this.L$0 = SpillingKt.nullOutSpilledVariable((Object)state);
                        this.label = 2;
                        if (this.this$0.validateSession(true, (Continuation<? super Unit>)((Continuation)this)) != var3_2) ** GOTO lbl12
                        return var3_2;
                    }
                    case 2: {
                        (SessionState.LoggedIn)this.L$0;
                        ResultKt.throwOnFailure((Object)state);
                        ** continue;
                    }
                }
                $this$iv = SessionManager.access$getLog$p(this.this$0);
                $this$iv.getTag();
                $this$iv = (BaseLogger)$this$iv;
                severity$iv$iv = Severity.Debug;
                var1_1.getConfig().getMinSeverity().compareTo((Enum)var2_3);
                return Unit.INSTANCE;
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

    private final void stopPremiumHeartbeat() {
        Job job2 = this.premiumHeartbeatJob;
        if (job2 != null) {
            Job.cancel$default((Job)job2, null, (int)1, null);
        }
        this.premiumHeartbeatJob = null;
    }

    private final void cancelRetry() {
        Job job2 = this.retryJob;
        if (job2 != null) {
            Job.cancel$default((Job)job2, null, (int)1, null);
        }
        this.retryJob = null;
    }

    public final String getToken() {
        Object object = this._sessionState.getValue();
        SessionState.LoggedIn loggedIn = object instanceof SessionState.LoggedIn ? (SessionState.LoggedIn)object : null;
        if (loggedIn != null) {
            return loggedIn.getToken();
        }
        return null;
    }

    public final User getCurrentUser() {
        Object object = this._sessionState.getValue();
        SessionState.LoggedIn loggedIn = object instanceof SessionState.LoggedIn ? (SessionState.LoggedIn)object : null;
        if (loggedIn != null) {
            return loggedIn.getUser();
        }
        return null;
    }

    public final boolean isLoggedIn() {
        return this._sessionState.getValue() instanceof SessionState.LoggedIn;
    }

    public final boolean isPremium() {
        User user = this.getCurrentUser();
        return (user != null ? user.isPremium() : 0) > 0;
    }

    public final boolean isExemptFromEpisodeAds() {
        return this.isPremium();
    }

    /*
     * WARNING - void declaration
     */
    public final void onLoginSuccess(User user, String token) {
        void var2_2;
        void var1_1;
        void var3_3;
        Intrinsics.checkNotNullParameter((Object)user, (String)"user");
        Intrinsics.checkNotNullParameter((Object)token, (String)"token");
        Logger $this$iv = this.log;
        $this$iv.getTag();
        $this$iv = (BaseLogger)$this$iv;
        Severity severity$iv$iv = Severity.Info;
        if (var3_3.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv) <= 0) {
            String cfr_ignored_0 = "Login exitoso: user=" + user.getName();
        }
        this._sessionState.setValue((Object)new SessionState.LoggedIn((User)var1_1, (String)var2_2));
        this.cancelRetry();
    }

    /*
     * WARNING - void declaration
     */
    public final void updateCurrentUser(User user) {
        Intrinsics.checkNotNullParameter((Object)user, (String)"user");
        SessionState current = (SessionState)this._sessionState.getValue();
        if (current instanceof SessionState.LoggedIn && ((SessionState.LoggedIn)current).getUser().getId() == user.getId()) {
            void var3_3;
            void var2_2;
            this._sessionState.setValue((Object)SessionState.LoggedIn.copy$default$50c1ca40((SessionState.LoggedIn)current, user, null, 2));
            Logger $this$iv = this.log;
            $this$iv.getTag();
            $this$iv = (BaseLogger)$this$iv;
            Severity severity$iv$iv = Severity.Debug;
            if (var2_2.getConfig().getMinSeverity().compareTo((Enum)var3_3) <= 0) {
                void var1_1;
                String cfr_ignored_0 = "User actualizado: " + var1_1.getName();
            }
        }
    }

    /*
     * WARNING - void declaration
     */
    public final void updateCurrentUserLocally(User user) {
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)user, (String)"user");
        this.updateCurrentUser(user);
        BuildersKt.launch$default((CoroutineScope)this.scope, null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, (User)var1_1, null){
            private int label;
            private /* synthetic */ SessionManager this$0;
            private /* synthetic */ User $user;
            {
                void var3_3;
                void var2_2;
                void var1_1;
                this.this$0 = var1_1;
                this.$user = var2_2;
                super(2, (Continuation)var3_3);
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
                        if (SessionManager.access$getAuthRepository$p(this.this$0).updateLocalUser(this.$user, (Continuation<? super Unit>)((Continuation)this)) != object) return Unit.INSTANCE;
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
    }

    /*
     * WARNING - void declaration
     */
    public final void forceLogout(LogoutReason reason) {
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)((Object)reason), (String)"reason");
        BuildersKt.launch$default((CoroutineScope)this.scope, null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, (LogoutReason)var1_1, null){
            private int label;
            private /* synthetic */ SessionManager this$0;
            private /* synthetic */ LogoutReason $reason;
            {
                void var3_3;
                void var2_2;
                void var1_1;
                this.this$0 = var1_1;
                this.$reason = var2_2;
                super(2, (Continuation)var3_3);
            }

            /*
             * Unable to fully structure code
             */
            public final Object invokeSuspend(Object $result) {
                var4_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)$result);
                        $result = SessionManager.access$getLog$p(this.this$0);
                        var2_3 = this.$reason;
                        $this$iv.getTag();
                        $this$iv = $this$iv;
                        severity$iv$iv = Severity.Warn;
                        if (var1_1.getConfig().getMinSeverity().compareTo((Enum)var3_4) <= 0) {
                            "Logout forzado: " + var2_3;
                        }
                        SessionManager.access$stopPremiumHeartbeat(this.this$0);
                        SessionManager.access$cancelRetry(this.this$0);
                        this.label = 1;
                        if (SessionManager.access$getAuthRepository$p(this.this$0).logout-IoAF18A((Continuation<? super Result<Unit>>)((Continuation)this)) == var4_2) {
                            return var4_2;
                        }
                        ** GOTO lbl24
                    }
                    case 1: {
                        ResultKt.throwOnFailure((Object)var1_1);
                        ((Result)var1_1).unbox-impl();
lbl24:
                        // 2 sources

                        this.label = 2;
                        if (SessionManager.access$get_logoutEvents$p(this.this$0).emit((Object)this.$reason, (Continuation)this) == var4_2) {
                            return var4_2;
                        }
                        ** GOTO lbl30
                    }
                    case 2: {
                        ResultKt.throwOnFailure((Object)var1_1);
lbl30:
                        // 2 sources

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

    public static final /* synthetic */ Mutex access$getValidationMutex$p(SessionManager $this) {
        return $this.validationMutex;
    }

    /*
     * WARNING - void declaration
     */
    public static final /* synthetic */ Object access$validateSessionInternal(SessionManager $this, boolean forceRefresh, Continuation $completion) {
        void var2_2;
        void var1_1;
        return $this.validateSessionInternal((boolean)var1_1, (Continuation<? super Unit>)var2_2);
    }

    public static final /* synthetic */ Channel access$getPremiumForeground$p(SessionManager $this) {
        return $this.premiumForeground;
    }

    public static final /* synthetic */ void access$stopPremiumHeartbeat(SessionManager $this) {
        SessionManager sessionManager = $this;
        Job job2 = sessionManager.premiumHeartbeatJob;
        if (job2 != null) {
            Job.cancel$default((Job)job2, null, (int)1, null);
        }
        sessionManager.premiumHeartbeatJob = null;
    }

    public static final /* synthetic */ void access$cancelRetry(SessionManager $this) {
        $this.cancelRetry();
    }

    public static final /* synthetic */ MutableSharedFlow access$get_logoutEvents$p(SessionManager $this) {
        return $this._logoutEvents;
    }

    public static final /* synthetic */ void access$startPremiumHeartbeat(SessionManager $this) {
        SessionManager sessionManager = $this;
        Job job2 = sessionManager.premiumHeartbeatJob;
        if (!(job2 != null ? job2.isActive() : false)) {
            sessionManager.premiumHeartbeatJob = BuildersKt.launch$default((CoroutineScope)sessionManager.scope, null, null, (Function2)((Function2)new /* invalid duplicate definition of identical inner class */), (int)3, null);
        }
    }

    public static final /* synthetic */ MutableStateFlow access$getInitialRestorationComplete$p(SessionManager $this) {
        return $this.initialRestorationComplete;
    }

    static {
        new Companion(0);
        $stable = 8;
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\b"}, d2={"Lcom/darkdeveloper/kawaiianimes/data/session/SessionManager$Companion;", "", "<init>", "()V", "NORMAL_COOLDOWN_MS", "", "RETRY_DELAY_MS", "PREMIUM_HEARTBEAT_MS", "KawaiiAnimesKMP:composeApp"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(byte by) {
            this();
        }
    }
}

