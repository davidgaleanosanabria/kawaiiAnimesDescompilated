package com.darkdeveloper.kawaiianimes.data.repository;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: UserListsRepositoryImpl.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/repository/UserListsRepositoryImpl$getSyncDiagnosticLog$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
@DebugMetadata(f = "UserListsRepositoryImpl.kt", l = {1180}, nl = {1183}, i = {0}, s = {"L$0"}, n = {"$this$getSyncDiagnosticLog_IoAF18A_u24lambda_u240"}, m = "getSyncDiagnosticLog-IoAF18A", c = "com.darkdeveloper.kawaiianimes.data.repository.UserListsRepositoryImpl", v = 2)
final class UserListsRepositoryImpl$getSyncDiagnosticLog$1 extends ContinuationImpl {
    Object L$0;
    /* synthetic */ Object result;
    private /* synthetic */ UserListsRepositoryImpl this$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    UserListsRepositoryImpl$getSyncDiagnosticLog$1(UserListsRepositoryImpl this$0, Continuation<? super UserListsRepositoryImpl$getSyncDiagnosticLog$1> continuation) {
        super(continuation);
        this.this$0 = this$0;
    }

    public final Object invokeSuspend(Object $result) {
        this.result = $result;
        this.label |= Integer.MIN_VALUE;
        Object objMo304getSyncDiagnosticLogIoAF18A = this.this$0.mo304getSyncDiagnosticLogIoAF18A((Continuation) this);
        return objMo304getSyncDiagnosticLogIoAF18A == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objMo304getSyncDiagnosticLogIoAF18A : Result.box-impl(objMo304getSyncDiagnosticLogIoAF18A);
    }
}
