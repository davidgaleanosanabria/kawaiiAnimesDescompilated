package com.darkdeveloper.kawaiianimes.data.repository;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: AuthRepositoryImpl.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/repository/AuthRepositoryImpl$restorePassword$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
@DebugMetadata(f = "AuthRepositoryImpl.kt", l = {267}, nl = {268}, i = {0, 0, 0, 0}, s = {"L$0", "L$1", "L$2", "L$3"}, n = {"email", "code", "newPassword", "$this$restorePassword_BWLJW6A_u24lambda_u240"}, m = "restorePassword-BWLJW6A", c = "com.darkdeveloper.kawaiianimes.data.repository.AuthRepositoryImpl", v = 2)
final class AuthRepositoryImpl$restorePassword$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    /* synthetic */ Object result;
    private /* synthetic */ AuthRepositoryImpl this$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AuthRepositoryImpl$restorePassword$1(AuthRepositoryImpl this$0, Continuation<? super AuthRepositoryImpl$restorePassword$1> continuation) {
        super(continuation);
        this.this$0 = this$0;
    }

    public final Object invokeSuspend(Object $result) {
        this.result = $result;
        this.label |= Integer.MIN_VALUE;
        Object objMo241restorePasswordBWLJW6A = this.this$0.mo241restorePasswordBWLJW6A(null, null, null, (Continuation) this);
        return objMo241restorePasswordBWLJW6A == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objMo241restorePasswordBWLJW6A : Result.box-impl(objMo241restorePasswordBWLJW6A);
    }
}
