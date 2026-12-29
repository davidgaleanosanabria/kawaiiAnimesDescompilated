package com.darkdeveloper.kawaiianimes.data.repository;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: AuthRepositoryImpl.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/repository/AuthRepositoryImpl$activatePremiumSession$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
@DebugMetadata(f = "AuthRepositoryImpl.kt", l = {449, 449, 450}, nl = {449, 450, 451}, i = {0, 1, 2, 2}, s = {"L$0", "L$0", "L$0", "L$2"}, n = {"$this$activatePremiumSession_IoAF18A_u24lambda_u240", "$this$activatePremiumSession_IoAF18A_u24lambda_u240", "$this$activatePremiumSession_IoAF18A_u24lambda_u240", "it"}, m = "activatePremiumSession-IoAF18A", c = "com.darkdeveloper.kawaiianimes.data.repository.AuthRepositoryImpl", v = 2)
final class AuthRepositoryImpl$activatePremiumSession$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    /* synthetic */ Object result;
    private /* synthetic */ AuthRepositoryImpl this$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AuthRepositoryImpl$activatePremiumSession$1(AuthRepositoryImpl this$0, Continuation<? super AuthRepositoryImpl$activatePremiumSession$1> continuation) {
        super(continuation);
        this.this$0 = this$0;
    }

    public final Object invokeSuspend(Object $result) {
        this.result = $result;
        this.label |= Integer.MIN_VALUE;
        Object objMo251activatePremiumSessionIoAF18A = this.this$0.mo251activatePremiumSessionIoAF18A((Continuation) this);
        return objMo251activatePremiumSessionIoAF18A == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objMo251activatePremiumSessionIoAF18A : Result.box-impl(objMo251activatePremiumSessionIoAF18A);
    }
}
