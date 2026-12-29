package com.darkdeveloper.kawaiianimes.data.repository;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: UserListsRepositoryImpl.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/repository/UserListsRepositoryImpl$removeWatchLater$2.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "token", ""})
@DebugMetadata(f = "UserListsRepositoryImpl.kt", l = {385}, nl = {-1}, i = {0}, s = {"L$0"}, n = {"token"}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.data.repository.UserListsRepositoryImpl$removeWatchLater$2", v = 2)
final class UserListsRepositoryImpl$removeWatchLater$2 extends SuspendLambda implements Function2<String, Continuation<? super Unit>, Object> {
    private int label;
    private /* synthetic */ Object L$0;
    private /* synthetic */ UserListsRepositoryImpl this$0;
    private /* synthetic */ int $animeId;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    UserListsRepositoryImpl$removeWatchLater$2(UserListsRepositoryImpl $receiver, int $animeId, Continuation<? super UserListsRepositoryImpl$removeWatchLater$2> continuation) {
        super(2, continuation);
        this.this$0 = $receiver;
        this.$animeId = $animeId;
    }

    public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
        Continuation<Unit> userListsRepositoryImpl$removeWatchLater$2 = new UserListsRepositoryImpl$removeWatchLater$2(this.this$0, this.$animeId, continuation);
        userListsRepositoryImpl$removeWatchLater$2.L$0 = value;
        return userListsRepositoryImpl$removeWatchLater$2;
    }

    private Object invoke(String p1, Continuation<? super Unit> continuation) {
        return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object $result) {
        String token = (String) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                this.L$0 = SpillingKt.nullOutSpilledVariable(token);
                this.label = 1;
                if (this.this$0.apiService.removeWatchlater$3a0a37ce(token, this.$animeId, (Continuation) this) == coroutine_suspended) {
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
        return create((String) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
    }
}
