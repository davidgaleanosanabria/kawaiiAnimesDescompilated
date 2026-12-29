package com.darkdeveloper.kawaiianimes.data.repository;

import com.darkdeveloper.kawaiianimes.data.session.SessionState;
import com.darkdeveloper.kawaiianimes.domain.model.WatchProgress;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: UserListsRepositoryImpl.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/repository/UserListsRepositoryImpl$progressDelivery$3$confirmed$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/darkdeveloper/kawaiianimes/domain/model/WatchProgress;", "Lkotlinx/coroutines/CoroutineScope;"})
@DebugMetadata(f = "UserListsRepositoryImpl.kt", l = {98}, nl = {99}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.data.repository.UserListsRepositoryImpl$progressDelivery$3$confirmed$1", v = 2)
final class UserListsRepositoryImpl$progressDelivery$3$confirmed$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super WatchProgress>, Object> {
    private int label;
    private /* synthetic */ UserListsRepositoryImpl this$0;
    private /* synthetic */ SessionState.LoggedIn $session;
    private /* synthetic */ WatchProgress $progress;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    UserListsRepositoryImpl$progressDelivery$3$confirmed$1(UserListsRepositoryImpl $receiver, SessionState.LoggedIn $session, WatchProgress $progress, Continuation<? super UserListsRepositoryImpl$progressDelivery$3$confirmed$1> continuation) {
        super(2, continuation);
        this.this$0 = $receiver;
        this.$session = $session;
        this.$progress = $progress;
    }

    public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
        return new UserListsRepositoryImpl$progressDelivery$3$confirmed$1(this.this$0, this.$session, this.$progress, continuation);
    }

    private Object invoke(CoroutineScope p1, Continuation<? super WatchProgress> continuation) {
        return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object $result) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                this.label = 1;
                Object objUpdateProgress = this.this$0.apiService.updateProgress(this.$session.getToken(), this.$progress.getEpisodeId(), this.$progress.getAnimeId(), this.$progress.getEpisodeNumber(), RangesKt.coerceAtLeast(this.$progress.getPositionMs(), 0L), this.$progress.getDurationMs(), this.$progress.getCompleted(), this.$progress.getUpdatedAt(), (Continuation) this);
                if (objUpdateProgress == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return objUpdateProgress;
            case 1:
                ResultKt.throwOnFailure($result);
                return $result;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
        return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
    }
}
