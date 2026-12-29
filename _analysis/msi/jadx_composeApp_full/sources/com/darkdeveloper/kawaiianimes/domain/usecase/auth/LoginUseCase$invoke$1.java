package com.darkdeveloper.kawaiianimes.domain.usecase.auth;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: AuthUseCases.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/domain/usecase/auth/LoginUseCase$invoke$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
@DebugMetadata(f = "AuthUseCases.kt", l = {16}, nl = {-1}, i = {0, 0}, s = {"L$0", "L$1"}, n = {"email", "password"}, m = "invoke-0E7RQCE", c = "com.darkdeveloper.kawaiianimes.domain.usecase.auth.LoginUseCase", v = 2)
final class LoginUseCase$invoke$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    /* synthetic */ Object result;
    private /* synthetic */ LoginUseCase this$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    LoginUseCase$invoke$1(LoginUseCase this$0, Continuation<? super LoginUseCase$invoke$1> continuation) {
        super(continuation);
        this.this$0 = this$0;
    }

    public final Object invokeSuspend(Object $result) {
        this.result = $result;
        this.label |= Integer.MIN_VALUE;
        Object objM649invoke0E7RQCE = this.this$0.m649invoke0E7RQCE(null, null, (Continuation) this);
        return objM649invoke0E7RQCE == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objM649invoke0E7RQCE : Result.box-impl(objM649invoke0E7RQCE);
    }
}
