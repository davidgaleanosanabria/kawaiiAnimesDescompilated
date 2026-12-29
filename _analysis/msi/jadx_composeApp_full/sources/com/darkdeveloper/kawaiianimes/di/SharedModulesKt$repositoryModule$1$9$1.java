package com.darkdeveloper.kawaiianimes.di;

import com.darkdeveloper.kawaiianimes.data.repository.RemoteProfileFrames;
import com.darkdeveloper.kawaiianimes.data.session.SessionManager;
import com.darkdeveloper.kawaiianimes.data.session.SessionState;
import com.darkdeveloper.kawaiianimes.domain.model.ProfileAppearance;
import com.darkdeveloper.kawaiianimes.domain.model.RemoteProfileFrameIdsKt;
import com.darkdeveloper.kawaiianimes.domain.model.User;
import com.darkdeveloper.kawaiianimes.domain.service.NetworkMonitor;
import com.darkdeveloper.kawaiianimes.domain.service.NetworkState;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: compiled from: SharedModules.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/di/SharedModulesKt$repositoryModule$1$9$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
@DebugMetadata(f = "SharedModules.kt", l = {391}, nl = {394}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.di.SharedModulesKt$repositoryModule$1$9$1", v = 2)
final class SharedModulesKt$repositoryModule$1$9$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    private int label;
    private /* synthetic */ SessionManager $session;
    private /* synthetic */ NetworkMonitor $network;
    private /* synthetic */ RemoteProfileFrames $frames;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SharedModulesKt$repositoryModule$1$9$1(SessionManager $session, NetworkMonitor $network, RemoteProfileFrames $frames, Continuation<? super SharedModulesKt$repositoryModule$1$9$1> continuation) {
        super(2, continuation);
        this.$session = $session;
        this.$network = $network;
        this.$frames = $frames;
    }

    public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
        return new SharedModulesKt$repositoryModule$1$9$1(this.$session, this.$network, this.$frames, continuation);
    }

    private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
        return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.di.SharedModulesKt$repositoryModule$1$9$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: SharedModules.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/di/SharedModulesKt$repositoryModule$1$9$1$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\n"}, d2 = {"<anonymous>", "", "state", "Lcom/darkdeveloper/kawaiianimes/data/session/SessionState;", "connectivity", "Lcom/darkdeveloper/kawaiianimes/domain/service/NetworkState;"})
    @DebugMetadata(f = "SharedModules.kt", l = {}, nl = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.di.SharedModulesKt$repositoryModule$1$9$1$1", v = 2)
    static final class AnonymousClass1 extends SuspendLambda implements Function3<SessionState, NetworkState, Continuation<? super String>, Object> {
        private int label;
        private /* synthetic */ SessionState L$0$5f790d9c;
        private /* synthetic */ NetworkState L$1$5f790d9c;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(3, continuation);
        }

        private static Object invoke(SessionState p1, NetworkState p2, Continuation<? super String> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(continuation);
            anonymousClass1.L$0$5f790d9c = p1;
            anonymousClass1.L$1$5f790d9c = p2;
            return anonymousClass1.invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object $result) {
            String it;
            SessionState state = this.L$0$5f790d9c;
            NetworkState connectivity = this.L$1$5f790d9c;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            ResultKt.throwOnFailure($result);
            SessionState.LoggedIn loggedIn = state instanceof SessionState.LoggedIn ? (SessionState.LoggedIn) state : null;
            User user = loggedIn != null ? loggedIn.getUser() : null;
            User user2 = user;
            if (user == null) {
                return null;
            }
            ProfileAppearance appearance = user.getAppearance();
            if (appearance == null || (it = appearance.getAvatarFrameId()) == null) {
                return null;
            }
            if (user2.isPremium() > 0 && RemoteProfileFrameIdsKt.getRemoteProfileFrameIds().contains(it) && connectivity.isAvailable()) {
                return it;
            }
            return null;
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1((Continuation) p3);
            anonymousClass1.L$0$5f790d9c = (SessionState) p1;
            anonymousClass1.L$1$5f790d9c = (NetworkState) p2;
            return anonymousClass1.invokeSuspend(Unit.INSTANCE);
        }
    }

    public final Object invokeSuspend(Object $result) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                this.label = 1;
                if (FlowKt.collectLatest(FlowKt.distinctUntilChanged(FlowKt.combine(this.$session.getSessionState(), this.$network.getState(), new AnonymousClass1(null))), new AnonymousClass2(this.$frames, null), (Continuation) this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.di.SharedModulesKt$repositoryModule$1$9$1$2, reason: invalid class name */
    /* JADX INFO: compiled from: SharedModules.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/di/SharedModulesKt$repositoryModule$1$9$1$2.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n"}, d2 = {"<anonymous>", "", "id", ""})
    @DebugMetadata(f = "SharedModules.kt", l = {392}, nl = {393}, i = {0}, s = {"L$0"}, n = {"id"}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.di.SharedModulesKt$repositoryModule$1$9$1$2", v = 2)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<String, Continuation<? super Unit>, Object> {
        private int label;
        private /* synthetic */ Object L$0;
        private /* synthetic */ RemoteProfileFrames $frames;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(RemoteProfileFrames $frames, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$frames = $frames;
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            Continuation<Unit> anonymousClass2 = new AnonymousClass2(this.$frames, continuation);
            anonymousClass2.L$0 = value;
            return anonymousClass2;
        }

        private Object invoke(String p1, Continuation<? super Unit> continuation) {
            return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object $result) {
            String id = (String) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    if (id != null) {
                        this.L$0 = SpillingKt.nullOutSpilledVariable(id);
                        this.label = 1;
                        if (this.$frames.loadOrNull$KawaiiAnimesKMP_composeApp(id, (Continuation) this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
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
            return create((String) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
        }
    }

    public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
        return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
    }
}
