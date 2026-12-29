package com.darkdeveloper.kawaiianimes.data.repository;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: UserListsRepositoryImpl.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/repository/UserListsRepositoryImpl$removeWatching$3.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "uid", ""})
@DebugMetadata(f = "UserListsRepositoryImpl.kt", l = {}, nl = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.data.repository.UserListsRepositoryImpl$removeWatching$3", v = 2)
final class UserListsRepositoryImpl$removeWatching$3 extends SuspendLambda implements Function2<Integer, Continuation<? super Unit>, Object> {
    private int label;
    private /* synthetic */ int I$0;
    private /* synthetic */ UserListsRepositoryImpl this$0;
    private /* synthetic */ int $animeId;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    UserListsRepositoryImpl$removeWatching$3(UserListsRepositoryImpl $receiver, int $animeId, Continuation<? super UserListsRepositoryImpl$removeWatching$3> continuation) {
        super(2, continuation);
        this.this$0 = $receiver;
        this.$animeId = $animeId;
    }

    public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
        Continuation<Unit> userListsRepositoryImpl$removeWatching$3 = new UserListsRepositoryImpl$removeWatching$3(this.this$0, this.$animeId, continuation);
        userListsRepositoryImpl$removeWatching$3.I$0 = ((Number) value).intValue();
        return userListsRepositoryImpl$removeWatching$3;
    }

    private Object invoke(int p1, Continuation<? super Unit> continuation) {
        return create(Integer.valueOf(p1), continuation).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object $result) {
        int uid = this.I$0;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        ResultKt.throwOnFailure($result);
        this.this$0.getQueries().deleteWatching(this.$animeId, uid);
        this.this$0.scheduleTopicChanges(uid, CollectionsKt.emptyList(), CollectionsKt.listOf(Boxing.boxInt(this.$animeId)));
        return Unit.INSTANCE;
    }

    public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
        return create(Integer.valueOf(((Number) p1).intValue()), (Continuation) p2).invokeSuspend(Unit.INSTANCE);
    }
}
