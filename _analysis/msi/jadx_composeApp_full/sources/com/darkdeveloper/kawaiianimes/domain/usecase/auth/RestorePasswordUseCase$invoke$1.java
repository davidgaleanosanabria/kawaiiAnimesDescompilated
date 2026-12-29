package com.darkdeveloper.kawaiianimes.domain.usecase.auth;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: AuthUseCases.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/domain/usecase/auth/RestorePasswordUseCase$invoke$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
@DebugMetadata(f = "AuthUseCases.kt", l = {39}, nl = {-1}, i = {0, 0, 0}, s = {"L$0", "L$1", "L$2"}, n = {"email", "code", "newPassword"}, m = "invoke-BWLJW6A", c = "com.darkdeveloper.kawaiianimes.domain.usecase.auth.RestorePasswordUseCase", v = 2)
final class RestorePasswordUseCase$invoke$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    /* synthetic */ Object result;
    private /* synthetic */ RestorePasswordUseCase this$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    RestorePasswordUseCase$invoke$1(RestorePasswordUseCase this$0, Continuation<? super RestorePasswordUseCase$invoke$1> continuation) {
        super(continuation);
        this.this$0 = this$0;
    }

    public final Object invokeSuspend(Object $result) {
        this.result = $result;
        this.label |= Integer.MIN_VALUE;
        Object objM658invokeBWLJW6A = this.this$0.m658invokeBWLJW6A(null, null, null, (Continuation) this);
        return objM658invokeBWLJW6A == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objM658invokeBWLJW6A : Result.box-impl(objM658invokeBWLJW6A);
    }
}
