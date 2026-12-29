package com.darkdeveloper.kawaiianimes.data.repository;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: AuthRepositoryImpl.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/repository/AuthRepositoryImpl$replacePremiumDevices$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
@DebugMetadata(f = "AuthRepositoryImpl.kt", l = {145}, nl = {-1}, i = {0, 0, 0}, s = {"L$0", "L$1", "L$2"}, n = {"email", "password", "deviceIds"}, m = "replacePremiumDevices-BWLJW6A", c = "com.darkdeveloper.kawaiianimes.data.repository.AuthRepositoryImpl", v = 2)
final class AuthRepositoryImpl$replacePremiumDevices$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    /* synthetic */ Object result;
    private /* synthetic */ AuthRepositoryImpl this$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AuthRepositoryImpl$replacePremiumDevices$1(AuthRepositoryImpl this$0, Continuation<? super AuthRepositoryImpl$replacePremiumDevices$1> continuation) {
        super(continuation);
        this.this$0 = this$0;
    }

    public final Object invokeSuspend(Object $result) {
        this.result = $result;
        this.label |= Integer.MIN_VALUE;
        Object objMo232replacePremiumDevicesBWLJW6A = this.this$0.mo232replacePremiumDevicesBWLJW6A(null, null, null, (Continuation) this);
        return objMo232replacePremiumDevicesBWLJW6A == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objMo232replacePremiumDevicesBWLJW6A : Result.box-impl(objMo232replacePremiumDevicesBWLJW6A);
    }
}
