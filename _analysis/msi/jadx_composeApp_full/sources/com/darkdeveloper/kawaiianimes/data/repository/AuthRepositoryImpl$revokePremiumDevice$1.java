package com.darkdeveloper.kawaiianimes.data.repository;

import com.darkdeveloper.kawaiianimes.data.remote.api.KawaiiApiService;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: AuthRepositoryImpl.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/repository/AuthRepositoryImpl$revokePremiumDevice$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
@DebugMetadata(f = "AuthRepositoryImpl.kt", l = {441, 441}, nl = {441, 440}, i = {0, 0, 1, 1}, s = {"L$0", "L$1", "L$0", "L$1"}, n = {"deviceId", "$this$revokePremiumDevice_gIAlu_s_u24lambda_u240", "deviceId", "$this$revokePremiumDevice_gIAlu_s_u24lambda_u240"}, m = "revokePremiumDevice-gIAlu-s", c = "com.darkdeveloper.kawaiianimes.data.repository.AuthRepositoryImpl", v = 2)
final class AuthRepositoryImpl$revokePremiumDevice$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    AuthRepositoryImpl L$2$5f790d9c;
    KawaiiApiService L$3$5f790d9c;
    /* synthetic */ Object result;
    private /* synthetic */ AuthRepositoryImpl this$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AuthRepositoryImpl$revokePremiumDevice$1(AuthRepositoryImpl this$0, Continuation<? super AuthRepositoryImpl$revokePremiumDevice$1> continuation) {
        super(continuation);
        this.this$0 = this$0;
    }

    public final Object invokeSuspend(Object $result) {
        this.result = $result;
        this.label |= Integer.MIN_VALUE;
        Object objMo249revokePremiumDevicegIAlus = this.this$0.mo249revokePremiumDevicegIAlus(null, (Continuation) this);
        return objMo249revokePremiumDevicegIAlus == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objMo249revokePremiumDevicegIAlus : Result.box-impl(objMo249revokePremiumDevicegIAlus);
    }
}
