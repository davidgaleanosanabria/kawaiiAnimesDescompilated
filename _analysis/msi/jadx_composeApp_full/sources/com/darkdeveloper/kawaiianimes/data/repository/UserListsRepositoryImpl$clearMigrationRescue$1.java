package com.darkdeveloper.kawaiianimes.data.repository;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: UserListsRepositoryImpl.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/repository/UserListsRepositoryImpl$clearMigrationRescue$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
@DebugMetadata(f = "UserListsRepositoryImpl.kt", l = {1187}, nl = {1190}, i = {0}, s = {"L$0"}, n = {"$this$clearMigrationRescue_IoAF18A_u24lambda_u240"}, m = "clearMigrationRescue-IoAF18A", c = "com.darkdeveloper.kawaiianimes.data.repository.UserListsRepositoryImpl", v = 2)
final class UserListsRepositoryImpl$clearMigrationRescue$1 extends ContinuationImpl {
    Object L$0;
    /* synthetic */ Object result;
    private /* synthetic */ UserListsRepositoryImpl this$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    UserListsRepositoryImpl$clearMigrationRescue$1(UserListsRepositoryImpl this$0, Continuation<? super UserListsRepositoryImpl$clearMigrationRescue$1> continuation) {
        super(continuation);
        this.this$0 = this$0;
    }

    public final Object invokeSuspend(Object $result) {
        this.result = $result;
        this.label |= Integer.MIN_VALUE;
        Object objMo305clearMigrationRescueIoAF18A = this.this$0.mo305clearMigrationRescueIoAF18A((Continuation) this);
        return objMo305clearMigrationRescueIoAF18A == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objMo305clearMigrationRescueIoAF18A : Result.box-impl(objMo305clearMigrationRescueIoAF18A);
    }
}
