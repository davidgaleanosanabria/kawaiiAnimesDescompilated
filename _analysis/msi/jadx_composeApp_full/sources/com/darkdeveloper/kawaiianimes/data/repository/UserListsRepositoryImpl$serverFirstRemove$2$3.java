package com.darkdeveloper.kawaiianimes.data.repository;

import com.darkdeveloper.kawaiianimes.data.session.SessionState;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: UserListsRepositoryImpl.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/repository/UserListsRepositoryImpl$serverFirstRemove$2$3.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
@DebugMetadata(f = "UserListsRepositoryImpl.kt", l = {442}, nl = {-1}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.data.repository.UserListsRepositoryImpl$serverFirstRemove$2$3", v = 2)
final class UserListsRepositoryImpl$serverFirstRemove$2$3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    private int label;
    private /* synthetic */ Function2<Integer, Continuation<? super Unit>, Object> $localDelete;
    private /* synthetic */ SessionState.LoggedIn $session;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    UserListsRepositoryImpl$serverFirstRemove$2$3(Function2<? super Integer, ? super Continuation<? super Unit>, ? extends Object> function2, SessionState.LoggedIn $session, Continuation<? super UserListsRepositoryImpl$serverFirstRemove$2$3> continuation) {
        super(2, continuation);
        this.$localDelete = function2;
        this.$session = $session;
    }

    public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
        return new UserListsRepositoryImpl$serverFirstRemove$2$3(this.$localDelete, this.$session, continuation);
    }

    private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
        return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object $result) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                Function2<Integer, Continuation<? super Unit>, Object> function2 = this.$localDelete;
                Integer numBoxInt = Boxing.boxInt(this.$session.getUser().getId());
                this.label = 1;
                if (function2.invoke(numBoxInt, this) == coroutine_suspended) {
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
        return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
    }
}
