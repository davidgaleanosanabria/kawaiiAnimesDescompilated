package com.darkdeveloper.kawaiianimes.data.repository;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: AuthRepositoryImpl.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/repository/AuthRepositoryImpl$requestPasswordCode$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
@DebugMetadata(f = "AuthRepositoryImpl.kt", l = {259}, nl = {260}, i = {0, 0}, s = {"L$0", "L$1"}, n = {"email", "$this$requestPasswordCode_gIAlu_s_u24lambda_u240"}, m = "requestPasswordCode-gIAlu-s", c = "com.darkdeveloper.kawaiianimes.data.repository.AuthRepositoryImpl", v = 2)
final class AuthRepositoryImpl$requestPasswordCode$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    /* synthetic */ Object result;
    private /* synthetic */ AuthRepositoryImpl this$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AuthRepositoryImpl$requestPasswordCode$1(AuthRepositoryImpl this$0, Continuation<? super AuthRepositoryImpl$requestPasswordCode$1> continuation) {
        super(continuation);
        this.this$0 = this$0;
    }

    public final Object invokeSuspend(Object $result) {
        this.result = $result;
        this.label |= Integer.MIN_VALUE;
        Object objMo240requestPasswordCodegIAlus = this.this$0.mo240requestPasswordCodegIAlus(null, (Continuation) this);
        return objMo240requestPasswordCodegIAlus == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objMo240requestPasswordCodegIAlus : Result.box-impl(objMo240requestPasswordCodegIAlus);
    }
}
