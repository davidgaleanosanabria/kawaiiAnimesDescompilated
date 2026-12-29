package com.darkdeveloper.kawaiianimes.data.repository;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: AuthRepositoryImpl.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/repository/AuthRepositoryImpl$renewPremiumEntitlement$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
@DebugMetadata(f = "AuthRepositoryImpl.kt", l = {316, 317}, nl = {316, -1}, i = {0, 1}, s = {"L$0", "L$0"}, n = {"$this$renewPremiumEntitlement_IoAF18A_u24lambda_u240", "session"}, m = "renewPremiumEntitlement-IoAF18A", c = "com.darkdeveloper.kawaiianimes.data.repository.AuthRepositoryImpl", v = 2)
final class AuthRepositoryImpl$renewPremiumEntitlement$1 extends ContinuationImpl {
    Object L$0;
    /* synthetic */ Object result;
    private /* synthetic */ AuthRepositoryImpl this$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AuthRepositoryImpl$renewPremiumEntitlement$1(AuthRepositoryImpl this$0, Continuation<? super AuthRepositoryImpl$renewPremiumEntitlement$1> continuation) {
        super(continuation);
        this.this$0 = this$0;
    }

    public final Object invokeSuspend(Object $result) {
        this.result = $result;
        this.label |= Integer.MIN_VALUE;
        Object objMo245renewPremiumEntitlementIoAF18A = this.this$0.mo245renewPremiumEntitlementIoAF18A((Continuation) this);
        return objMo245renewPremiumEntitlementIoAF18A == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objMo245renewPremiumEntitlementIoAF18A : Result.box-impl(objMo245renewPremiumEntitlementIoAF18A);
    }
}
