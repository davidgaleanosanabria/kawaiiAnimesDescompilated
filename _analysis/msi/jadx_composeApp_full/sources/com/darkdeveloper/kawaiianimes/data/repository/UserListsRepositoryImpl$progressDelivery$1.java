package com.darkdeveloper.kawaiianimes.data.repository;

import com.darkdeveloper.kawaiianimes.domain.model.WatchProgress;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendFunction;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: UserListsRepositoryImpl.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/repository/UserListsRepositoryImpl$progressDelivery$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
final /* synthetic */ class UserListsRepositoryImpl$progressDelivery$1 extends FunctionReferenceImpl implements SuspendFunction, Function2<Integer, Continuation<? super List<? extends WatchProgress>>, Object> {
    UserListsRepositoryImpl$progressDelivery$1(UserListsRepositoryImpl userListsRepositoryImpl) {
        super(2, userListsRepositoryImpl, UserListsRepositoryImpl.class, "pendingProgress", "pendingProgress(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
    }

    private Object invoke(int p0, Continuation<? super List<WatchProgress>> continuation) {
        return ((UserListsRepositoryImpl) ((CallableReference) this).receiver).pendingProgress(p0, continuation);
    }

    public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object $completion) {
        return ((UserListsRepositoryImpl) ((CallableReference) this).receiver).pendingProgress(((Number) p1).intValue(), (Continuation) $completion);
    }
}
