package com.darkdeveloper.kawaiianimes.domain.usecase.auth;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: AuthUseCases.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/domain/usecase/auth/RequestPasswordCodeUseCase$invoke$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
@DebugMetadata(f = "AuthUseCases.kt", l = {33}, nl = {-1}, i = {0}, s = {"L$0"}, n = {"email"}, m = "invoke-gIAlu-s", c = "com.darkdeveloper.kawaiianimes.domain.usecase.auth.RequestPasswordCodeUseCase", v = 2)
final class RequestPasswordCodeUseCase$invoke$1 extends ContinuationImpl {
    Object L$0;
    /* synthetic */ Object result;
    private /* synthetic */ RequestPasswordCodeUseCase this$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    RequestPasswordCodeUseCase$invoke$1(RequestPasswordCodeUseCase this$0, Continuation<? super RequestPasswordCodeUseCase$invoke$1> continuation) {
        super(continuation);
        this.this$0 = this$0;
    }

    public final Object invokeSuspend(Object $result) {
        this.result = $result;
        this.label |= Integer.MIN_VALUE;
        Object objM656invokegIAlus = this.this$0.m656invokegIAlus(null, (Continuation) this);
        return objM656invokegIAlus == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objM656invokegIAlus : Result.box-impl(objM656invokegIAlus);
    }
}
