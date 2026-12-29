package com.darkdeveloper.kawaiianimes.data.repository;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: AuthRepositoryImpl.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/repository/AuthRepositoryImpl$logout$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
@DebugMetadata(f = "AuthRepositoryImpl.kt", l = {181, 182, 183}, nl = {182, 182, 184}, i = {0, 1, 1, 1, 2, 2}, s = {"L$0", "L$0", "L$1", "L$2", "L$0", "L$1"}, n = {"$this$logout_IoAF18A_u24lambda_u240", "$this$logout_IoAF18A_u24lambda_u240", "session", "$this$logout_IoAF18A_u24lambda_u240_u240", "$this$logout_IoAF18A_u24lambda_u240", "session"}, m = "logout-IoAF18A", c = "com.darkdeveloper.kawaiianimes.data.repository.AuthRepositoryImpl", v = 2)
final class AuthRepositoryImpl$logout$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    /* synthetic */ Object result;
    private /* synthetic */ AuthRepositoryImpl this$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AuthRepositoryImpl$logout$1(AuthRepositoryImpl this$0, Continuation<? super AuthRepositoryImpl$logout$1> continuation) {
        super(continuation);
        this.this$0 = this$0;
    }

    public final Object invokeSuspend(Object $result) {
        this.result = $result;
        this.label |= Integer.MIN_VALUE;
        Object objMo236logoutIoAF18A = this.this$0.mo236logoutIoAF18A((Continuation) this);
        return objMo236logoutIoAF18A == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objMo236logoutIoAF18A : Result.box-impl(objMo236logoutIoAF18A);
    }
}
