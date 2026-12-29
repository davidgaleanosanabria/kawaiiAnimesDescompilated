package com.darkdeveloper.kawaiianimes.data.repository;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: compiled from: UserListsRepositoryImpl.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/repository/UserListsRepositoryImpl$deleteAnimeProgress$2$2.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""})
@DebugMetadata(f = "UserListsRepositoryImpl.kt", l = {1105}, nl = {-1}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.data.repository.UserListsRepositoryImpl$deleteAnimeProgress$2$2", v = 2)
final class UserListsRepositoryImpl$deleteAnimeProgress$2$2 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
    private int label;
    private /* synthetic */ UserListsRepositoryImpl $this_runCatching;
    private /* synthetic */ int $animeId;
    private /* synthetic */ int $uid;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    UserListsRepositoryImpl$deleteAnimeProgress$2$2(UserListsRepositoryImpl $this_runCatching, int $animeId, int $uid, Continuation<? super UserListsRepositoryImpl$deleteAnimeProgress$2$2> continuation) {
        super(1, continuation);
        this.$this_runCatching = $this_runCatching;
        this.$animeId = $animeId;
        this.$uid = $uid;
    }

    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new UserListsRepositoryImpl$deleteAnimeProgress$2$2(this.$this_runCatching, this.$animeId, this.$uid, continuation);
    }

    private Object invoke(Continuation<? super Unit> continuation) {
        return create(continuation).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.repository.UserListsRepositoryImpl$deleteAnimeProgress$2$2$1, reason: invalid class name */
    /* JADX INFO: compiled from: UserListsRepositoryImpl.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/repository/UserListsRepositoryImpl$deleteAnimeProgress$2$2$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
    @DebugMetadata(f = "UserListsRepositoryImpl.kt", l = {}, nl = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.data.repository.UserListsRepositoryImpl$deleteAnimeProgress$2$2$1", v = 2)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private int label;
        private /* synthetic */ UserListsRepositoryImpl $this_runCatching;
        private /* synthetic */ int $animeId;
        private /* synthetic */ int $uid;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(UserListsRepositoryImpl $this_runCatching, int $animeId, int $uid, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$this_runCatching = $this_runCatching;
            this.$animeId = $animeId;
            this.$uid = $uid;
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            return new AnonymousClass1(this.$this_runCatching, this.$animeId, this.$uid, continuation);
        }

        private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
            return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object $result) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            ResultKt.throwOnFailure($result);
            this.$this_runCatching.getQueries().deleteProgressByAnime(this.$animeId, this.$uid);
            return Unit.INSTANCE;
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
        }
    }

    public final Object invokeSuspend(Object $result) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                this.label = 1;
                if (BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass1(this.$this_runCatching, this.$animeId, this.$uid, null), (Continuation) this) == coroutine_suspended) {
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

    public final /* bridge */ /* synthetic */ Object invoke(Object p1) {
        return create((Continuation) p1).invokeSuspend(Unit.INSTANCE);
    }
}
