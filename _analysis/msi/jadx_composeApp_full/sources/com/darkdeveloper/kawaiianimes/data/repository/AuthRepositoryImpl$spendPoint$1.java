package com.darkdeveloper.kawaiianimes.data.repository;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: AuthRepositoryImpl.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/repository/AuthRepositoryImpl$spendPoint$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
@DebugMetadata(f = "AuthRepositoryImpl.kt", l = {281, 282, 283, 283, 287, 294}, nl = {282, 283, 283, 286, 288, 295}, i = {0, 1, 1, 2, 2, 2, 3, 3, 3, 4, 4, 4, 4, 5, 5, 5, 5}, s = {"L$0", "L$0", "L$1", "L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3"}, n = {"$this$spendPoint_IoAF18A_u24lambda_u240", "$this$spendPoint_IoAF18A_u24lambda_u240", "session", "$this$spendPoint_IoAF18A_u24lambda_u240", "session", "response", "$this$spendPoint_IoAF18A_u24lambda_u240", "session", "response", "$this$spendPoint_IoAF18A_u24lambda_u240", "session", "response", "user", "$this$spendPoint_IoAF18A_u24lambda_u240", "session", "response", "user"}, m = "spendPoint-IoAF18A", c = "com.darkdeveloper.kawaiianimes.data.repository.AuthRepositoryImpl", v = 2)
final class AuthRepositoryImpl$spendPoint$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    /* synthetic */ Object result;
    private /* synthetic */ AuthRepositoryImpl this$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AuthRepositoryImpl$spendPoint$1(AuthRepositoryImpl this$0, Continuation<? super AuthRepositoryImpl$spendPoint$1> continuation) {
        super(continuation);
        this.this$0 = this$0;
    }

    public final Object invokeSuspend(Object $result) {
        this.result = $result;
        this.label |= Integer.MIN_VALUE;
        Object objMo244spendPointIoAF18A = this.this$0.mo244spendPointIoAF18A((Continuation) this);
        return objMo244spendPointIoAF18A == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objMo244spendPointIoAF18A : Result.box-impl(objMo244spendPointIoAF18A);
    }
}
