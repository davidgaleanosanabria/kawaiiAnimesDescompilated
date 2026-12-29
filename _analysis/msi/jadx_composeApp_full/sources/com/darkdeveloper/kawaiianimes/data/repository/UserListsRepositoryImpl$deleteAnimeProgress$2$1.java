package com.darkdeveloper.kawaiianimes.data.repository;

import com.darkdeveloper.kawaiianimes.data.remote.api.InvalidTokenException;
import com.darkdeveloper.kawaiianimes.data.session.LogoutReason;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: UserListsRepositoryImpl.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/repository/UserListsRepositoryImpl$deleteAnimeProgress$2$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""})
@DebugMetadata(f = "UserListsRepositoryImpl.kt", l = {1099}, nl = {1100}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.data.repository.UserListsRepositoryImpl$deleteAnimeProgress$2$1", v = 2)
final class UserListsRepositoryImpl$deleteAnimeProgress$2$1 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
    private int label;
    private /* synthetic */ String $token;
    private /* synthetic */ UserListsRepositoryImpl $this_runCatching;
    private /* synthetic */ int $animeId;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    UserListsRepositoryImpl$deleteAnimeProgress$2$1(String $token, UserListsRepositoryImpl $this_runCatching, int $animeId, Continuation<? super UserListsRepositoryImpl$deleteAnimeProgress$2$1> continuation) {
        super(1, continuation);
        this.$token = $token;
        this.$this_runCatching = $this_runCatching;
        this.$animeId = $animeId;
    }

    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new UserListsRepositoryImpl$deleteAnimeProgress$2$1(this.$token, this.$this_runCatching, this.$animeId, continuation);
    }

    private Object invoke(Continuation<? super Unit> continuation) {
        return create(continuation).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object $result) throws InvalidTokenException {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    if (this.$token != null) {
                        this.label = 1;
                        if (this.$this_runCatching.apiService.deleteAnimeProgress(this.$token, this.$animeId, (Continuation) this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        break;
                    }
                    return Unit.INSTANCE;
                case 1:
                    ResultKt.throwOnFailure($result);
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } catch (InvalidTokenException e) {
            this.$this_runCatching.sessionManager.forceLogout(LogoutReason.SESSION_EXPIRED);
            throw e;
        }
    }

    public final /* bridge */ /* synthetic */ Object invoke(Object p1) {
        return create((Continuation) p1).invokeSuspend(Unit.INSTANCE);
    }
}
