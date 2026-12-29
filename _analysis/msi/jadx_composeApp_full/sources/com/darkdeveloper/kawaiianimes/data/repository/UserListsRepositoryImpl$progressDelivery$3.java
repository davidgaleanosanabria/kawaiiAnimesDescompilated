package com.darkdeveloper.kawaiianimes.data.repository;

import co.touchlab.kermit.BaseLogger;
import co.touchlab.kermit.Severity;
import com.darkdeveloper.kawaiianimes.data.session.SessionState;
import com.darkdeveloper.kawaiianimes.domain.model.WatchProgress;
import com.darkdeveloper.kawaiianimes.domain.service.NetworkState;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.TimeoutCancellationException;
import kotlinx.coroutines.TimeoutKt;

/* JADX INFO: compiled from: UserListsRepositoryImpl.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/repository/UserListsRepositoryImpl$progressDelivery$3.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/darkdeveloper/kawaiianimes/domain/model/WatchProgress;", "uid", "", "pending"})
@DebugMetadata(f = "UserListsRepositoryImpl.kt", l = {92, 97, 102, 109}, nl = {93, 101, 105, 110}, i = {0, 0, 1, 1, 1, 1, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3}, s = {"L$0", "I$0", "L$0", "L$1", "L$2", "I$0", "L$0", "L$1", "L$2", "L$3", "I$0", "L$0", "L$1", "L$2", "L$3", "I$0", "I$1"}, n = {"pending", "uid", "pending", "progress", "session", "uid", "pending", "progress", "session", "confirmed", "uid", "pending", "progress", "session", "confirmed", "uid", "needsConfirmation"}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.data.repository.UserListsRepositoryImpl$progressDelivery$3", v = 2)
@SourceDebugExtension({"SMAP\nUserListsRepositoryImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 UserListsRepositoryImpl.kt\ncom/darkdeveloper/kawaiianimes/data/repository/UserListsRepositoryImpl$progressDelivery$3\n+ 2 Logger.kt\nco/touchlab/kermit/Logger\n+ 3 BaseLogger.kt\nco/touchlab/kermit/BaseLogger\n*L\n1#1,1196:1\n133#2,2:1197\n135#2:1208\n31#3,9:1199\n*S KotlinDebug\n*F\n+ 1 UserListsRepositoryImpl.kt\ncom/darkdeveloper/kawaiianimes/data/repository/UserListsRepositoryImpl$progressDelivery$3\n*L\n112#1:1197,2\n112#1:1208\n112#1:1199,9\n*E\n"})
final class UserListsRepositoryImpl$progressDelivery$3 extends SuspendLambda implements Function3<Integer, WatchProgress, Continuation<? super WatchProgress>, Object> {
    private int I$1;
    private Object L$1;
    private Object L$2;
    private WatchProgress L$3$5f790d9c;
    private int label;
    private /* synthetic */ int I$0;
    private /* synthetic */ Object L$0;
    private /* synthetic */ UserListsRepositoryImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    UserListsRepositoryImpl$progressDelivery$3(UserListsRepositoryImpl $receiver, Continuation<? super UserListsRepositoryImpl$progressDelivery$3> continuation) {
        super(3, continuation);
        this.this$0 = $receiver;
    }

    private Object invoke(int p1, WatchProgress p2, Continuation<? super WatchProgress> continuation) {
        UserListsRepositoryImpl$progressDelivery$3 userListsRepositoryImpl$progressDelivery$3 = new UserListsRepositoryImpl$progressDelivery$3(this.this$0, continuation);
        userListsRepositoryImpl$progressDelivery$3.I$0 = p1;
        userListsRepositoryImpl$progressDelivery$3.L$0 = p2;
        return userListsRepositoryImpl$progressDelivery$3.invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0078  */
    /* JADX WARN: Code duplicated, block: B:13:0x0082  */
    /* JADX WARN: Code duplicated, block: B:15:0x0099  */
    /* JADX WARN: Code duplicated, block: B:16:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:19:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:21:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:23:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:25:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:27:0x010b  */
    /* JADX WARN: Code duplicated, block: B:32:0x0135  */
    /* JADX WARN: Code duplicated, block: B:34:0x013f  */
    /* JADX WARN: Code duplicated, block: B:36:0x0147  */
    /* JADX WARN: Code duplicated, block: B:38:0x0196  */
    /* JADX WARN: Code duplicated, block: B:43:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:44:0x01c6 A[PHI: r13 r14 r15
  0x01c6: PHI (r13v2 com.darkdeveloper.kawaiianimes.domain.model.WatchProgress) = 
  (r13v4 com.darkdeveloper.kawaiianimes.domain.model.WatchProgress)
  (r13v5 com.darkdeveloper.kawaiianimes.domain.model.WatchProgress)
 binds: [B:42:0x01bf, B:35:0x0144] A[DONT_GENERATE, DONT_INLINE]
  0x01c6: PHI (r14v2 com.darkdeveloper.kawaiianimes.data.session.SessionState$LoggedIn) = 
  (r14v4 com.darkdeveloper.kawaiianimes.data.session.SessionState$LoggedIn)
  (r14v5 com.darkdeveloper.kawaiianimes.data.session.SessionState$LoggedIn)
 binds: [B:42:0x01bf, B:35:0x0144] A[DONT_GENERATE, DONT_INLINE]
  0x01c6: PHI (r15v4 com.darkdeveloper.kawaiianimes.domain.model.WatchProgress) = 
  (r15v7 com.darkdeveloper.kawaiianimes.domain.model.WatchProgress)
  (r15v8 com.darkdeveloper.kawaiianimes.domain.model.WatchProgress)
 binds: [B:42:0x01bf, B:35:0x0144] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:47:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:53:0x023e  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v119 */
    /* JADX WARN: Type inference failed for: r0v120 */
    /* JADX WARN: Type inference failed for: r0v63 */
    /* JADX WARN: Type inference failed for: r0v7, types: [int] */
    /* JADX WARN: Type inference failed for: r0v8 */
    public final Object invokeSuspend(Object obj) throws Exception {
        WatchProgress watchProgress;
        SessionState.LoggedIn loggedIn;
        WatchProgress watchProgress2;
        Object objWithContext;
        Object objWithTimeout;
        Object objValidateProgressIdentity;
        int i;
        int i2;
        Object objWithTimeout2;
        Object value;
        SessionState.LoggedIn loggedIn2;
        int i3 = this.I$0;
        WatchProgress watchProgress3 = (WatchProgress) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ?? r0 = this.label;
        try {
            switch (r0) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    this.L$0 = SpillingKt.nullOutSpilledVariable(watchProgress3);
                    this.I$0 = i3;
                    this.label = 1;
                    objValidateProgressIdentity = this.this$0.validateProgressIdentity(watchProgress3, (Continuation) this);
                    if (objValidateProgressIdentity == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    watchProgress2 = (WatchProgress) objValidateProgressIdentity;
                    if (this.this$0.getUserId() != i3) {
                        throw new CancellationException("La cuenta cambió durante la sincronización");
                    }
                    value = this.this$0.sessionManager.getSessionState().getValue();
                    if (value instanceof SessionState.LoggedIn) {
                        loggedIn2 = (SessionState.LoggedIn) value;
                    } else {
                        loggedIn2 = null;
                    }
                    if (loggedIn2 == null) {
                        throw new CancellationException("No hay sesión");
                    }
                    loggedIn = loggedIn2;
                    if (loggedIn2.getUser().getId() != i3) {
                        throw new CancellationException("La cuenta cambió");
                    }
                    this.L$0 = SpillingKt.nullOutSpilledVariable(watchProgress3);
                    this.L$1 = watchProgress2;
                    this.L$2 = SpillingKt.nullOutSpilledVariable(loggedIn);
                    this.I$0 = i3;
                    this.label = 2;
                    objWithTimeout = TimeoutKt.withTimeout(15000L, new UserListsRepositoryImpl$progressDelivery$3$confirmed$1(this.this$0, loggedIn, watchProgress2, null), (Continuation) this);
                    if (objWithTimeout == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    watchProgress = (WatchProgress) objWithTimeout;
                    if (this.this$0.getUserId() != i3) {
                        throw new CancellationException("La cuenta cambió durante la confirmación");
                    }
                    if (watchProgress.getCompleted()) {
                        this.L$0 = SpillingKt.nullOutSpilledVariable(watchProgress3);
                        this.L$1 = SpillingKt.nullOutSpilledVariable(watchProgress2);
                        this.L$2 = SpillingKt.nullOutSpilledVariable(loggedIn);
                        this.L$3$5f790d9c = watchProgress;
                        this.I$0 = i3;
                        this.label = 3;
                        objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new UserListsRepositoryImpl$progressDelivery$3$needsConfirmation$1(this.this$0, watchProgress2, i3, null), (Continuation) this);
                        if (objWithContext == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        if (((Boolean) objWithContext).booleanValue()) {
                            i = 1;
                        } else {
                            i = 0;
                        }
                    } else {
                        i = 0;
                    }
                    i2 = i;
                    if (i != 0 && this.this$0.getUserId() == i3 && ((NetworkState) this.this$0.networkMonitor.getState().getValue()).isAvailable()) {
                        this.L$0 = SpillingKt.nullOutSpilledVariable(watchProgress3);
                        this.L$1 = SpillingKt.nullOutSpilledVariable(watchProgress2);
                        this.L$2 = SpillingKt.nullOutSpilledVariable(loggedIn);
                        this.L$3$5f790d9c = watchProgress;
                        this.I$0 = i3;
                        this.I$1 = i2;
                        this.label = 4;
                        objWithTimeout2 = TimeoutKt.withTimeout(15000L, new AnonymousClass1(this.this$0, null), (Continuation) this);
                        r0 = objWithTimeout2;
                        if (objWithTimeout2 == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        break;
                    }
                    return watchProgress;
                case 1:
                    ResultKt.throwOnFailure(obj);
                    objValidateProgressIdentity = obj;
                    watchProgress2 = (WatchProgress) objValidateProgressIdentity;
                    if (this.this$0.getUserId() != i3) {
                        throw new CancellationException("La cuenta cambió durante la sincronización");
                    }
                    value = this.this$0.sessionManager.getSessionState().getValue();
                    if (value instanceof SessionState.LoggedIn) {
                        loggedIn2 = (SessionState.LoggedIn) value;
                    } else {
                        loggedIn2 = null;
                    }
                    if (loggedIn2 == null) {
                        throw new CancellationException("No hay sesión");
                    }
                    loggedIn = loggedIn2;
                    if (loggedIn2.getUser().getId() != i3) {
                        throw new CancellationException("La cuenta cambió");
                    }
                    this.L$0 = SpillingKt.nullOutSpilledVariable(watchProgress3);
                    this.L$1 = watchProgress2;
                    this.L$2 = SpillingKt.nullOutSpilledVariable(loggedIn);
                    this.I$0 = i3;
                    this.label = 2;
                    objWithTimeout = TimeoutKt.withTimeout(15000L, new UserListsRepositoryImpl$progressDelivery$3$confirmed$1(this.this$0, loggedIn, watchProgress2, null), (Continuation) this);
                    if (objWithTimeout == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    watchProgress = (WatchProgress) objWithTimeout;
                    if (this.this$0.getUserId() != i3) {
                        throw new CancellationException("La cuenta cambió durante la confirmación");
                    }
                    if (watchProgress.getCompleted()) {
                        this.L$0 = SpillingKt.nullOutSpilledVariable(watchProgress3);
                        this.L$1 = SpillingKt.nullOutSpilledVariable(watchProgress2);
                        this.L$2 = SpillingKt.nullOutSpilledVariable(loggedIn);
                        this.L$3$5f790d9c = watchProgress;
                        this.I$0 = i3;
                        this.label = 3;
                        objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new UserListsRepositoryImpl$progressDelivery$3$needsConfirmation$1(this.this$0, watchProgress2, i3, null), (Continuation) this);
                        if (objWithContext == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        if (((Boolean) objWithContext).booleanValue()) {
                            i = 1;
                        } else {
                            i = 0;
                        }
                    } else {
                        i = 0;
                    }
                    i2 = i;
                    if (i != 0) {
                        this.L$0 = SpillingKt.nullOutSpilledVariable(watchProgress3);
                        this.L$1 = SpillingKt.nullOutSpilledVariable(watchProgress2);
                        this.L$2 = SpillingKt.nullOutSpilledVariable(loggedIn);
                        this.L$3$5f790d9c = watchProgress;
                        this.I$0 = i3;
                        this.I$1 = i2;
                        this.label = 4;
                        objWithTimeout2 = TimeoutKt.withTimeout(15000L, new AnonymousClass1(this.this$0, null), (Continuation) this);
                        r0 = objWithTimeout2;
                        if (objWithTimeout2 == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        break;
                    }
                    return watchProgress;
                case 2:
                    loggedIn = (SessionState.LoggedIn) this.L$2;
                    watchProgress2 = (WatchProgress) this.L$1;
                    ResultKt.throwOnFailure(obj);
                    objWithTimeout = obj;
                    watchProgress = (WatchProgress) objWithTimeout;
                    if (this.this$0.getUserId() != i3) {
                        throw new CancellationException("La cuenta cambió durante la confirmación");
                    }
                    if (watchProgress.getCompleted()) {
                        this.L$0 = SpillingKt.nullOutSpilledVariable(watchProgress3);
                        this.L$1 = SpillingKt.nullOutSpilledVariable(watchProgress2);
                        this.L$2 = SpillingKt.nullOutSpilledVariable(loggedIn);
                        this.L$3$5f790d9c = watchProgress;
                        this.I$0 = i3;
                        this.label = 3;
                        objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new UserListsRepositoryImpl$progressDelivery$3$needsConfirmation$1(this.this$0, watchProgress2, i3, null), (Continuation) this);
                        if (objWithContext == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        if (((Boolean) objWithContext).booleanValue()) {
                            i = 1;
                        } else {
                            i = 0;
                        }
                    } else {
                        i = 0;
                    }
                    i2 = i;
                    if (i != 0) {
                        this.L$0 = SpillingKt.nullOutSpilledVariable(watchProgress3);
                        this.L$1 = SpillingKt.nullOutSpilledVariable(watchProgress2);
                        this.L$2 = SpillingKt.nullOutSpilledVariable(loggedIn);
                        this.L$3$5f790d9c = watchProgress;
                        this.I$0 = i3;
                        this.I$1 = i2;
                        this.label = 4;
                        objWithTimeout2 = TimeoutKt.withTimeout(15000L, new AnonymousClass1(this.this$0, null), (Continuation) this);
                        r0 = objWithTimeout2;
                        if (objWithTimeout2 == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        break;
                    }
                    return watchProgress;
                case 3:
                    watchProgress = this.L$3$5f790d9c;
                    loggedIn = (SessionState.LoggedIn) this.L$2;
                    watchProgress2 = (WatchProgress) this.L$1;
                    ResultKt.throwOnFailure(obj);
                    objWithContext = obj;
                    if (((Boolean) objWithContext).booleanValue()) {
                        i = 1;
                    } else {
                        i = 0;
                    }
                    i2 = i;
                    if (i != 0) {
                        this.L$0 = SpillingKt.nullOutSpilledVariable(watchProgress3);
                        this.L$1 = SpillingKt.nullOutSpilledVariable(watchProgress2);
                        this.L$2 = SpillingKt.nullOutSpilledVariable(loggedIn);
                        this.L$3$5f790d9c = watchProgress;
                        this.I$0 = i3;
                        this.I$1 = i2;
                        this.label = 4;
                        objWithTimeout2 = TimeoutKt.withTimeout(15000L, new AnonymousClass1(this.this$0, null), (Continuation) this);
                        r0 = objWithTimeout2;
                        if (objWithTimeout2 == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        break;
                    }
                    return watchProgress;
                case 4:
                    int i4 = this.I$1;
                    watchProgress = this.L$3$5f790d9c;
                    Object obj2 = obj;
                    ResultKt.throwOnFailure(obj2);
                    r0 = obj2;
                    return watchProgress;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } catch (Exception e) {
            if ((r0 instanceof CancellationException) && !(e instanceof TimeoutCancellationException)) {
                throw e;
            }
            BaseLogger baseLogger = this.this$0.log;
            baseLogger.getTag();
            BaseLogger baseLogger2 = baseLogger;
            baseLogger2.getConfig().getMinSeverity().compareTo(Severity.Warn);
        }
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.repository.UserListsRepositoryImpl$progressDelivery$3$1, reason: invalid class name */
    /* JADX INFO: compiled from: UserListsRepositoryImpl.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/repository/UserListsRepositoryImpl$progressDelivery$3$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
    @DebugMetadata(f = "UserListsRepositoryImpl.kt", l = {109}, nl = {109}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.data.repository.UserListsRepositoryImpl$progressDelivery$3$1", v = 2)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private int label;
        private /* synthetic */ UserListsRepositoryImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(UserListsRepositoryImpl $receiver, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = $receiver;
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, continuation);
        }

        private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
            return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object $result) {
            Object objMo296refreshAllListsIoAF18A;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    objMo296refreshAllListsIoAF18A = this.this$0.mo296refreshAllListsIoAF18A((Continuation) this);
                    if (objMo296refreshAllListsIoAF18A == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    ResultKt.throwOnFailure($result);
                    objMo296refreshAllListsIoAF18A = ((Result) $result).unbox-impl();
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objMo296refreshAllListsIoAF18A);
            return Unit.INSTANCE;
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
        }
    }

    public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
        int iIntValue = ((Number) p1).intValue();
        UserListsRepositoryImpl$progressDelivery$3 userListsRepositoryImpl$progressDelivery$3 = new UserListsRepositoryImpl$progressDelivery$3(this.this$0, (Continuation) p3);
        userListsRepositoryImpl$progressDelivery$3.I$0 = iIntValue;
        userListsRepositoryImpl$progressDelivery$3.L$0 = (WatchProgress) p2;
        return userListsRepositoryImpl$progressDelivery$3.invokeSuspend(Unit.INSTANCE);
    }
}
