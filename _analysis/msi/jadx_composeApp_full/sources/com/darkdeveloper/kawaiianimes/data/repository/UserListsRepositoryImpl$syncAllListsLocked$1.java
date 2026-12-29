package com.darkdeveloper.kawaiianimes.data.repository;

import com.darkdeveloper.kawaiianimes.data.remote.dto.SyncListsDeltaDto;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: UserListsRepositoryImpl.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/repository/UserListsRepositoryImpl$syncAllListsLocked$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
@DebugMetadata(f = "UserListsRepositoryImpl.kt", l = {475, 476, 482, 483, 485, 487, 490, 499, 500}, nl = {476, 482, 483, 482, 486, 488, 491, 500, 502}, i = {0, 0, 0, 1, 1, 1, 2, 2, 2, 3, 3, 3, 4, 4, 4, 4, 5, 5, 5, 5, 5, 6, 6, 6, 6, 6, 7, 7, 7, 8, 8, 8}, s = {"L$0", "L$1", "I$0", "L$0", "L$1", "I$0", "L$0", "L$1", "I$0", "L$0", "L$1", "I$0", "L$0", "L$1", "L$2", "I$0", "L$0", "L$1", "L$2", "L$3", "I$0", "L$0", "L$1", "L$2", "L$3", "I$0", "L$0", "L$1", "I$0", "L$0", "L$1", "I$0"}, n = {"session", "token", "uid", "session", "token", "uid", "session", "token", "uid", "session", "token", "uid", "session", "token", "cursor", "uid", "session", "token", "cursor", "response", "uid", "session", "token", "cursor", "response", "uid", "session", "e", "uid", "session", "e", "uid"}, m = "syncAllListsLocked-IoAF18A", c = "com.darkdeveloper.kawaiianimes.data.repository.UserListsRepositoryImpl", v = 2)
final class UserListsRepositoryImpl$syncAllListsLocked$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    SyncListsDeltaDto L$3$5f790d9c;
    int I$0;
    /* synthetic */ Object result;
    private /* synthetic */ UserListsRepositoryImpl this$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    UserListsRepositoryImpl$syncAllListsLocked$1(UserListsRepositoryImpl this$0, Continuation<? super UserListsRepositoryImpl$syncAllListsLocked$1> continuation) {
        super(continuation);
        this.this$0 = this$0;
    }

    public final Object invokeSuspend(Object $result) {
        this.result = $result;
        this.label |= Integer.MIN_VALUE;
        Object objM295syncAllListsLockedIoAF18A = this.this$0.m295syncAllListsLockedIoAF18A((Continuation) this);
        return objM295syncAllListsLockedIoAF18A == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objM295syncAllListsLockedIoAF18A : Result.box-impl(objM295syncAllListsLockedIoAF18A);
    }
}
