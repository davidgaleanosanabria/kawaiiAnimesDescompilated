package com.darkdeveloper.kawaiianimes.data.repository;

import com.darkdeveloper.kawaiianimes.data.remote.api.KawaiiApiService;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: AuthRepositoryImpl.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/repository/AuthRepositoryImpl$getPremiumSession$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
@DebugMetadata(f = "AuthRepositoryImpl.kt", l = {445, 445}, nl = {445, 444}, i = {0, 1}, s = {"L$0", "L$0"}, n = {"$this$getPremiumSession_IoAF18A_u24lambda_u240", "$this$getPremiumSession_IoAF18A_u24lambda_u240"}, m = "getPremiumSession-IoAF18A", c = "com.darkdeveloper.kawaiianimes.data.repository.AuthRepositoryImpl", v = 2)
final class AuthRepositoryImpl$getPremiumSession$1 extends ContinuationImpl {
    Object L$0;
    AuthRepositoryImpl L$1$5f790d9c;
    KawaiiApiService L$2$5f790d9c;
    /* synthetic */ Object result;
    private /* synthetic */ AuthRepositoryImpl this$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AuthRepositoryImpl$getPremiumSession$1(AuthRepositoryImpl this$0, Continuation<? super AuthRepositoryImpl$getPremiumSession$1> continuation) {
        super(continuation);
        this.this$0 = this$0;
    }

    public final Object invokeSuspend(Object $result) {
        this.result = $result;
        this.label |= Integer.MIN_VALUE;
        Object objMo250getPremiumSessionIoAF18A = this.this$0.mo250getPremiumSessionIoAF18A((Continuation) this);
        return objMo250getPremiumSessionIoAF18A == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objMo250getPremiumSessionIoAF18A : Result.box-impl(objMo250getPremiumSessionIoAF18A);
    }
}
