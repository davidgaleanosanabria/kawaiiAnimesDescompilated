package com.darkdeveloper.kawaiianimes.data.repository;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: AuthRepositoryImpl.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/repository/AuthRepositoryImpl$renewPremiumForSession$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
@DebugMetadata(f = "AuthRepositoryImpl.kt", l = {726, 329}, nl = {727, -1}, i = {0, 0, 1, 1}, s = {"L$0", "L$1", "L$0", "L$1"}, n = {"session", "$this$withLock_u24default$iv", "session", "request"}, m = "renewPremiumForSession-gIAlu-s", c = "com.darkdeveloper.kawaiianimes.data.repository.AuthRepositoryImpl", v = 2)
final class AuthRepositoryImpl$renewPremiumForSession$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    /* synthetic */ Object result;
    private /* synthetic */ AuthRepositoryImpl this$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AuthRepositoryImpl$renewPremiumForSession$1(AuthRepositoryImpl this$0, Continuation<? super AuthRepositoryImpl$renewPremiumForSession$1> continuation) {
        super(continuation);
        this.this$0 = this$0;
    }

    public final Object invokeSuspend(Object $result) {
        this.result = $result;
        this.label |= Integer.MIN_VALUE;
        Object objM246renewPremiumForSessiongIAlus = this.this$0.m246renewPremiumForSessiongIAlus(null, (Continuation) this);
        return objM246renewPremiumForSessiongIAlus == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objM246renewPremiumForSessiongIAlus : Result.box-impl(objM246renewPremiumForSessiongIAlus);
    }
}
