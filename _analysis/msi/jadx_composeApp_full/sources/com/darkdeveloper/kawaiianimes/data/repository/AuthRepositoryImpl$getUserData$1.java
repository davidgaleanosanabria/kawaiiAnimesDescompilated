package com.darkdeveloper.kawaiianimes.data.repository;

import com.darkdeveloper.kawaiianimes.domain.model.User;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: AuthRepositoryImpl.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/repository/AuthRepositoryImpl$getUserData$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
@DebugMetadata(f = "AuthRepositoryImpl.kt", l = {187, 188, 189, 193, 200}, nl = {188, 189, 192, 194, 201}, i = {0, 1, 1, 2, 2, 2, 3, 3, 3, 3, 4, 4, 4, 4}, s = {"L$0", "L$0", "L$1", "L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3"}, n = {"$this$getUserData_IoAF18A_u24lambda_u240", "$this$getUserData_IoAF18A_u24lambda_u240", "session", "$this$getUserData_IoAF18A_u24lambda_u240", "session", "userDto", "$this$getUserData_IoAF18A_u24lambda_u240", "session", "userDto", "user", "$this$getUserData_IoAF18A_u24lambda_u240", "session", "userDto", "user"}, m = "getUserData-IoAF18A", c = "com.darkdeveloper.kawaiianimes.data.repository.AuthRepositoryImpl", v = 2)
final class AuthRepositoryImpl$getUserData$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    User L$3$5f790d9c;
    /* synthetic */ Object result;
    private /* synthetic */ AuthRepositoryImpl this$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AuthRepositoryImpl$getUserData$1(AuthRepositoryImpl this$0, Continuation<? super AuthRepositoryImpl$getUserData$1> continuation) {
        super(continuation);
        this.this$0 = this$0;
    }

    public final Object invokeSuspend(Object $result) {
        this.result = $result;
        this.label |= Integer.MIN_VALUE;
        Object objMo237getUserDataIoAF18A = this.this$0.mo237getUserDataIoAF18A((Continuation) this);
        return objMo237getUserDataIoAF18A == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objMo237getUserDataIoAF18A : Result.box-impl(objMo237getUserDataIoAF18A);
    }
}
