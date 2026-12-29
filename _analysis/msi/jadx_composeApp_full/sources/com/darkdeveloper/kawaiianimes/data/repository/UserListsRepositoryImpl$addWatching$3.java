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
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: UserListsRepositoryImpl.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/repository/UserListsRepositoryImpl$addWatching$3.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\n"}, d2 = {"<anonymous>", "", "uid", "", "ua", ""})
@DebugMetadata(f = "UserListsRepositoryImpl.kt", l = {}, nl = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.data.repository.UserListsRepositoryImpl$addWatching$3", v = 2)
final class UserListsRepositoryImpl$addWatching$3 extends SuspendLambda implements Function3<Integer, String, Continuation<? super Unit>, Object> {
    private int label;
    private /* synthetic */ int I$0;
    private /* synthetic */ Object L$0;
    private /* synthetic */ UserListsRepositoryImpl this$0;
    private /* synthetic */ int $animeId;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    UserListsRepositoryImpl$addWatching$3(UserListsRepositoryImpl $receiver, int $animeId, Continuation<? super UserListsRepositoryImpl$addWatching$3> continuation) {
        super(3, continuation);
        this.this$0 = $receiver;
        this.$animeId = $animeId;
    }

    private Object invoke(int p1, String p2, Continuation<? super Unit> continuation) {
        UserListsRepositoryImpl$addWatching$3 userListsRepositoryImpl$addWatching$3 = new UserListsRepositoryImpl$addWatching$3(this.this$0, this.$animeId, continuation);
        userListsRepositoryImpl$addWatching$3.I$0 = p1;
        userListsRepositoryImpl$addWatching$3.L$0 = p2;
        return userListsRepositoryImpl$addWatching$3.invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object $result) {
        int uid = this.I$0;
        String ua = (String) this.L$0;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        ResultKt.throwOnFailure($result);
        this.this$0.getQueries().insertWatching(this.$animeId, uid, ua);
        this.this$0.scheduleTopicChanges(uid, CollectionsKt.listOf(Boxing.boxInt(this.$animeId)), CollectionsKt.emptyList());
        return Unit.INSTANCE;
    }

    public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
        int iIntValue = ((Number) p1).intValue();
        UserListsRepositoryImpl$addWatching$3 userListsRepositoryImpl$addWatching$3 = new UserListsRepositoryImpl$addWatching$3(this.this$0, this.$animeId, (Continuation) p3);
        userListsRepositoryImpl$addWatching$3.I$0 = iIntValue;
        userListsRepositoryImpl$addWatching$3.L$0 = (String) p2;
        return userListsRepositoryImpl$addWatching$3.invokeSuspend(Unit.INSTANCE);
    }
}
