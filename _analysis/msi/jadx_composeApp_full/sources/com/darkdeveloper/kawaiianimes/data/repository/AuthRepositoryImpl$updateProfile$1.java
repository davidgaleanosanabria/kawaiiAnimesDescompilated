package com.darkdeveloper.kawaiianimes.data.repository;

import com.darkdeveloper.kawaiianimes.domain.model.User;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: AuthRepositoryImpl.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/repository/AuthRepositoryImpl$updateProfile$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
@DebugMetadata(f = "AuthRepositoryImpl.kt", l = {241, 242, 243, 247, 254}, nl = {242, 243, 246, 248, 255}, i = {0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4, 4, 4, 4, 4}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8"}, n = {"name", "email", "currentPassword", "password", "avatar", "$this$updateProfile_hUnOzRk_u24lambda_u240", "name", "email", "currentPassword", "password", "avatar", "$this$updateProfile_hUnOzRk_u24lambda_u240", "session", "name", "email", "currentPassword", "password", "avatar", "$this$updateProfile_hUnOzRk_u24lambda_u240", "session", "userDto", "name", "email", "currentPassword", "password", "avatar", "$this$updateProfile_hUnOzRk_u24lambda_u240", "session", "userDto", "user", "name", "email", "currentPassword", "password", "avatar", "$this$updateProfile_hUnOzRk_u24lambda_u240", "session", "userDto", "user"}, m = "updateProfile-hUnOzRk", c = "com.darkdeveloper.kawaiianimes.data.repository.AuthRepositoryImpl", v = 2)
final class AuthRepositoryImpl$updateProfile$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    Object L$7;
    User L$8$5f790d9c;
    /* synthetic */ Object result;
    private /* synthetic */ AuthRepositoryImpl this$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AuthRepositoryImpl$updateProfile$1(AuthRepositoryImpl this$0, Continuation<? super AuthRepositoryImpl$updateProfile$1> continuation) {
        super(continuation);
        this.this$0 = this$0;
    }

    public final Object invokeSuspend(Object $result) {
        this.result = $result;
        this.label |= Integer.MIN_VALUE;
        Object objMo239updateProfilehUnOzRk = this.this$0.mo239updateProfilehUnOzRk(null, null, null, null, null, (Continuation) this);
        return objMo239updateProfilehUnOzRk == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objMo239updateProfilehUnOzRk : Result.box-impl(objMo239updateProfilehUnOzRk);
    }
}
