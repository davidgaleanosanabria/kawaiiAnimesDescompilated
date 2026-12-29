package com.darkdeveloper.kawaiianimes.data.repository;

import com.darkdeveloper.kawaiianimes.domain.model.User;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: AuthRepositoryImpl.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/repository/AuthRepositoryImpl$register$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
@DebugMetadata(f = "AuthRepositoryImpl.kt", l = {174, 175, 176}, nl = {175, 176, 177}, i = {0, 0, 0, 0, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2}, s = {"L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3", "L$4", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5"}, n = {"name", "email", "password", "$this$register_BWLJW6A_u24lambda_u240", "name", "email", "password", "$this$register_BWLJW6A_u24lambda_u240", "response", "name", "email", "password", "$this$register_BWLJW6A_u24lambda_u240", "response", "user"}, m = "register-BWLJW6A", c = "com.darkdeveloper.kawaiianimes.data.repository.AuthRepositoryImpl", v = 2)
final class AuthRepositoryImpl$register$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    User L$5$5f790d9c;
    /* synthetic */ Object result;
    private /* synthetic */ AuthRepositoryImpl this$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AuthRepositoryImpl$register$1(AuthRepositoryImpl this$0, Continuation<? super AuthRepositoryImpl$register$1> continuation) {
        super(continuation);
        this.this$0 = this$0;
    }

    public final Object invokeSuspend(Object $result) {
        this.result = $result;
        this.label |= Integer.MIN_VALUE;
        Object objMo235registerBWLJW6A = this.this$0.mo235registerBWLJW6A(null, null, null, (Continuation) this);
        return objMo235registerBWLJW6A == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objMo235registerBWLJW6A : Result.box-impl(objMo235registerBWLJW6A);
    }
}
