package com.darkdeveloper.kawaiianimes.data.repository;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: AuthRepositoryImpl.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/repository/AuthRepositoryImpl$getPointsStatus$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
@DebugMetadata(f = "AuthRepositoryImpl.kt", l = {271, 272, 272}, nl = {272, 272, 270}, i = {0, 1, 1, 2, 2}, s = {"L$0", "L$0", "L$1", "L$0", "L$1"}, n = {"$this$getPointsStatus_IoAF18A_u24lambda_u240", "$this$getPointsStatus_IoAF18A_u24lambda_u240", "session", "$this$getPointsStatus_IoAF18A_u24lambda_u240", "session"}, m = "getPointsStatus-IoAF18A", c = "com.darkdeveloper.kawaiianimes.data.repository.AuthRepositoryImpl", v = 2)
final class AuthRepositoryImpl$getPointsStatus$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    AuthRepositoryImpl L$2$5f790d9c;
    /* synthetic */ Object result;
    private /* synthetic */ AuthRepositoryImpl this$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AuthRepositoryImpl$getPointsStatus$1(AuthRepositoryImpl this$0, Continuation<? super AuthRepositoryImpl$getPointsStatus$1> continuation) {
        super(continuation);
        this.this$0 = this$0;
    }

    public final Object invokeSuspend(Object $result) {
        this.result = $result;
        this.label |= Integer.MIN_VALUE;
        Object objMo242getPointsStatusIoAF18A = this.this$0.mo242getPointsStatusIoAF18A((Continuation) this);
        return objMo242getPointsStatusIoAF18A == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objMo242getPointsStatusIoAF18A : Result.box-impl(objMo242getPointsStatusIoAF18A);
    }
}
