package com.darkdeveloper.kawaiianimes.data.repository;

import com.darkdeveloper.kawaiianimes.data.remote.dto.AuthResponseDto;
import com.darkdeveloper.kawaiianimes.domain.model.User;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: AuthRepositoryImpl.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/repository/AuthRepositoryImpl$loginInternal$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
@DebugMetadata(f = "AuthRepositoryImpl.kt", l = {150, 152, 162}, nl = {151, 156, 163}, i = {0, 0, 0, 0, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2}, s = {"L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3", "L$4", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5"}, n = {"email", "password", "deviceIds", "$this$loginInternal_BWLJW6A_u24lambda_u240", "email", "password", "deviceIds", "$this$loginInternal_BWLJW6A_u24lambda_u240", "response", "email", "password", "deviceIds", "$this$loginInternal_BWLJW6A_u24lambda_u240", "response", "user"}, m = "loginInternal-BWLJW6A", c = "com.darkdeveloper.kawaiianimes.data.repository.AuthRepositoryImpl", v = 2)
final class AuthRepositoryImpl$loginInternal$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    AuthRepositoryImpl L$3$5f790d9c;
    AuthResponseDto L$4$5f790d9c;
    User L$5$5f790d9c;
    /* synthetic */ Object result;
    private /* synthetic */ AuthRepositoryImpl this$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AuthRepositoryImpl$loginInternal$1(AuthRepositoryImpl this$0, Continuation<? super AuthRepositoryImpl$loginInternal$1> continuation) {
        super(continuation);
        this.this$0 = this$0;
    }

    public final Object invokeSuspend(Object $result) {
        this.result = $result;
        this.label |= Integer.MIN_VALUE;
        Object objM233loginInternalBWLJW6A = this.this$0.m233loginInternalBWLJW6A(null, null, null, (Continuation) this);
        return objM233loginInternalBWLJW6A == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objM233loginInternalBWLJW6A : Result.box-impl(objM233loginInternalBWLJW6A);
    }
}
