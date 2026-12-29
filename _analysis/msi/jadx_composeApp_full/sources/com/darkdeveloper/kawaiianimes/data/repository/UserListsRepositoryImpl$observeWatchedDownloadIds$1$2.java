package com.darkdeveloper.kawaiianimes.data.repository;

import java.util.Set;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: compiled from: UserListsRepositoryImpl.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/repository/UserListsRepositoryImpl$observeWatchedDownloadIds$1$2.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010\"\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u0001*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "", ""})
@DebugMetadata(f = "UserListsRepositoryImpl.kt", l = {213}, nl = {-1}, i = {0}, s = {"L$0"}, n = {"$this$onStart"}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.data.repository.UserListsRepositoryImpl$observeWatchedDownloadIds$1$2", v = 2)
final class UserListsRepositoryImpl$observeWatchedDownloadIds$1$2 extends SuspendLambda implements Function2<FlowCollector<? super Set<? extends String>>, Continuation<? super Unit>, Object> {
    private int label;
    private /* synthetic */ Object L$0;

    UserListsRepositoryImpl$observeWatchedDownloadIds$1$2(Continuation<? super UserListsRepositoryImpl$observeWatchedDownloadIds$1$2> continuation) {
        super(2, continuation);
    }

    public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
        Continuation<Unit> userListsRepositoryImpl$observeWatchedDownloadIds$1$2 = new UserListsRepositoryImpl$observeWatchedDownloadIds$1$2(continuation);
        userListsRepositoryImpl$observeWatchedDownloadIds$1$2.L$0 = value;
        return userListsRepositoryImpl$observeWatchedDownloadIds$1$2;
    }

    private Object invoke(FlowCollector<? super Set<String>> flowCollector, Continuation<? super Unit> continuation) {
        return create(flowCollector, continuation).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object $result) {
        FlowCollector $this$onStart = (FlowCollector) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                this.L$0 = SpillingKt.nullOutSpilledVariable($this$onStart);
                this.label = 1;
                if ($this$onStart.emit(SetsKt.emptySet(), (Continuation) this) == coroutine_suspended) {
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
        return create((FlowCollector) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
    }
}
