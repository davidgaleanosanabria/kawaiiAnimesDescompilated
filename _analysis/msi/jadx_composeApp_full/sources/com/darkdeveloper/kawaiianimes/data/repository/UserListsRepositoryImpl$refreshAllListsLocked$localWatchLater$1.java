package com.darkdeveloper.kawaiianimes.data.repository;

import com.darkdeveloper.kawaiianimes.db.SelectWatchLaterForSync;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: UserListsRepositoryImpl.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/repository/UserListsRepositoryImpl$refreshAllListsLocked$localWatchLater$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "Lcom/darkdeveloper/kawaiianimes/db/SelectWatchLaterForSync;", "Lkotlinx/coroutines/CoroutineScope;"})
@DebugMetadata(f = "UserListsRepositoryImpl.kt", l = {}, nl = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.data.repository.UserListsRepositoryImpl$refreshAllListsLocked$localWatchLater$1", v = 2)
final class UserListsRepositoryImpl$refreshAllListsLocked$localWatchLater$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends SelectWatchLaterForSync>>, Object> {
    private int label;
    private /* synthetic */ UserListsRepositoryImpl this$0;
    private /* synthetic */ int $uid;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    UserListsRepositoryImpl$refreshAllListsLocked$localWatchLater$1(UserListsRepositoryImpl $receiver, int $uid, Continuation<? super UserListsRepositoryImpl$refreshAllListsLocked$localWatchLater$1> continuation) {
        super(2, continuation);
        this.this$0 = $receiver;
        this.$uid = $uid;
    }

    public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
        return new UserListsRepositoryImpl$refreshAllListsLocked$localWatchLater$1(this.this$0, this.$uid, continuation);
    }

    private Object invoke(CoroutineScope p1, Continuation<? super List<SelectWatchLaterForSync>> continuation) {
        return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object $result) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        ResultKt.throwOnFailure($result);
        return this.this$0.getQueries().selectWatchLaterForSync(this.$uid).executeAsList();
    }

    public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
        return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
    }
}
