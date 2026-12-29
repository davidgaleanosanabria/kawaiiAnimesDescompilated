package com.darkdeveloper.kawaiianimes.domain.usecase.auth;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: AuthUseCases.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/domain/usecase/auth/UpdateProfileUseCase$invoke$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
@DebugMetadata(f = "AuthUseCases.kt", l = {50}, nl = {-1}, i = {0, 0, 0, 0, 0}, s = {"L$0", "L$1", "L$2", "L$3", "L$4"}, n = {"name", "email", "currentPassword", "password", "avatar"}, m = "invoke-hUnOzRk", c = "com.darkdeveloper.kawaiianimes.domain.usecase.auth.UpdateProfileUseCase", v = 2)
final class UpdateProfileUseCase$invoke$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    /* synthetic */ Object result;
    private /* synthetic */ UpdateProfileUseCase this$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    UpdateProfileUseCase$invoke$1(UpdateProfileUseCase this$0, Continuation<? super UpdateProfileUseCase$invoke$1> continuation) {
        super(continuation);
        this.this$0 = this$0;
    }

    public final Object invokeSuspend(Object $result) {
        this.result = $result;
        this.label |= Integer.MIN_VALUE;
        Object objM660invokehUnOzRk = this.this$0.m660invokehUnOzRk(null, null, null, null, null, (Continuation) this);
        return objM660invokehUnOzRk == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objM660invokehUnOzRk : Result.box-impl(objM660invokehUnOzRk);
    }
}
