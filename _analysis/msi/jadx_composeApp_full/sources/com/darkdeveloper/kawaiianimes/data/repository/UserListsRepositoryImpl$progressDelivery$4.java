package com.darkdeveloper.kawaiianimes.data.repository;

import com.darkdeveloper.kawaiianimes.domain.model.WatchProgress;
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
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: compiled from: UserListsRepositoryImpl.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/repository/UserListsRepositoryImpl$progressDelivery$4.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\n"}, d2 = {"<anonymous>", "", "uid", "", "progress", "Lcom/darkdeveloper/kawaiianimes/domain/model/WatchProgress;"})
@DebugMetadata(f = "UserListsRepositoryImpl.kt", l = {118}, nl = {119}, i = {0, 0}, s = {"L$0", "I$0"}, n = {"progress", "uid"}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.data.repository.UserListsRepositoryImpl$progressDelivery$4", v = 2)
final class UserListsRepositoryImpl$progressDelivery$4 extends SuspendLambda implements Function3<Integer, WatchProgress, Continuation<? super Unit>, Object> {
    private int label;
    private /* synthetic */ int I$0;
    private /* synthetic */ Object L$0;
    private /* synthetic */ UserListsRepositoryImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    UserListsRepositoryImpl$progressDelivery$4(UserListsRepositoryImpl $receiver, Continuation<? super UserListsRepositoryImpl$progressDelivery$4> continuation) {
        super(3, continuation);
        this.this$0 = $receiver;
    }

    private Object invoke(int p1, WatchProgress p2, Continuation<? super Unit> continuation) {
        UserListsRepositoryImpl$progressDelivery$4 userListsRepositoryImpl$progressDelivery$4 = new UserListsRepositoryImpl$progressDelivery$4(this.this$0, continuation);
        userListsRepositoryImpl$progressDelivery$4.I$0 = p1;
        userListsRepositoryImpl$progressDelivery$4.L$0 = p2;
        return userListsRepositoryImpl$progressDelivery$4.invokeSuspend(Unit.INSTANCE);
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.repository.UserListsRepositoryImpl$progressDelivery$4$1, reason: invalid class name */
    /* JADX INFO: compiled from: UserListsRepositoryImpl.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/repository/UserListsRepositoryImpl$progressDelivery$4$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
    @DebugMetadata(f = "UserListsRepositoryImpl.kt", l = {}, nl = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.data.repository.UserListsRepositoryImpl$progressDelivery$4$1", v = 2)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private int label;
        private /* synthetic */ UserListsRepositoryImpl this$0;
        private /* synthetic */ WatchProgress $progress;
        private /* synthetic */ int $uid;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(UserListsRepositoryImpl $receiver, WatchProgress $progress, int $uid, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = $receiver;
            this.$progress = $progress;
            this.$uid = $uid;
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, this.$progress, this.$uid, continuation);
        }

        private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
            return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object $result) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            ResultKt.throwOnFailure($result);
            this.this$0.upsertProgressLocally(this.$progress, this.$progress.getUpdatedAt(), this.$uid);
            return Unit.INSTANCE;
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
        }
    }

    public final Object invokeSuspend(Object $result) {
        int uid = this.I$0;
        WatchProgress progress = (WatchProgress) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                this.L$0 = SpillingKt.nullOutSpilledVariable(progress);
                this.I$0 = uid;
                this.label = 1;
                if (BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass1(this.this$0, progress, uid, null), (Continuation) this) == coroutine_suspended) {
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

    public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
        int iIntValue = ((Number) p1).intValue();
        UserListsRepositoryImpl$progressDelivery$4 userListsRepositoryImpl$progressDelivery$4 = new UserListsRepositoryImpl$progressDelivery$4(this.this$0, (Continuation) p3);
        userListsRepositoryImpl$progressDelivery$4.I$0 = iIntValue;
        userListsRepositoryImpl$progressDelivery$4.L$0 = (WatchProgress) p2;
        return userListsRepositoryImpl$progressDelivery$4.invokeSuspend(Unit.INSTANCE);
    }
}
