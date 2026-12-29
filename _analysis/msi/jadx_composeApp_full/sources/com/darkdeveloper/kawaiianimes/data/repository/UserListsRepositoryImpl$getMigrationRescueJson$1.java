package com.darkdeveloper.kawaiianimes.data.repository;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: UserListsRepositoryImpl.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/repository/UserListsRepositoryImpl$getMigrationRescueJson$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
@DebugMetadata(f = "UserListsRepositoryImpl.kt", l = {1173}, nl = {1176}, i = {0}, s = {"L$0"}, n = {"$this$getMigrationRescueJson_IoAF18A_u24lambda_u240"}, m = "getMigrationRescueJson-IoAF18A", c = "com.darkdeveloper.kawaiianimes.data.repository.UserListsRepositoryImpl", v = 2)
final class UserListsRepositoryImpl$getMigrationRescueJson$1 extends ContinuationImpl {
    Object L$0;
    /* synthetic */ Object result;
    private /* synthetic */ UserListsRepositoryImpl this$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    UserListsRepositoryImpl$getMigrationRescueJson$1(UserListsRepositoryImpl this$0, Continuation<? super UserListsRepositoryImpl$getMigrationRescueJson$1> continuation) {
        super(continuation);
        this.this$0 = this$0;
    }

    public final Object invokeSuspend(Object $result) {
        this.result = $result;
        this.label |= Integer.MIN_VALUE;
        Object objMo303getMigrationRescueJsonIoAF18A = this.this$0.mo303getMigrationRescueJsonIoAF18A((Continuation) this);
        return objMo303getMigrationRescueJsonIoAF18A == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objMo303getMigrationRescueJsonIoAF18A : Result.box-impl(objMo303getMigrationRescueJsonIoAF18A);
    }
}
