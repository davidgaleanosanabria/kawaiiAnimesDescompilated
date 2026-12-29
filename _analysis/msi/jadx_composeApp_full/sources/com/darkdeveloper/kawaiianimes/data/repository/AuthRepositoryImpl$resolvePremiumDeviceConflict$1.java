package com.darkdeveloper.kawaiianimes.data.repository;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: AuthRepositoryImpl.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/repository/AuthRepositoryImpl$resolvePremiumDeviceConflict$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
@DebugMetadata(f = "AuthRepositoryImpl.kt", l = {391, 726, 393, 398, 403, 421, 407, 408, 411, 415, 421, 421, 424, 425}, nl = {392, 727, 394, 399, 421, 422, 408, 409, 414, 416, 422, 424, 425, 426}, i = {0, 0, 0, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 4, 4, 4, 4, 4, 4, 5, 5, 5, 5, 5, 5, 6, 6, 6, 6, 6, 6, 6, 7, 7, 7, 7, 7, 7, 7, 8, 8, 8, 8, 8, 8, 8, 9, 9, 9, 9, 9, 9, 9, 10, 10, 10, 10, 10, 10, 11, 11, 11, 11, 11, 11, 12, 12, 12, 12, 12, 13, 13, 13, 13, 13}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$7", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$7", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$7", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$7", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$0", "L$1", "L$2", "L$3", "L$4", "L$0", "L$1", "L$2", "L$3", "L$4"}, n = {"conflict", "deviceIds", "$this$resolvePremiumDeviceConflict_0E7RQCE_u24lambda_u240", "conflict", "deviceIds", "$this$resolvePremiumDeviceConflict_0E7RQCE_u24lambda_u240", "session", "$this$withLock_u24default$iv", "$completion$iv", "conflict", "deviceIds", "$this$resolvePremiumDeviceConflict_0E7RQCE_u24lambda_u240", "session", "$this$withLock_u24default$iv", "$completion$iv", "conflict", "deviceIds", "$this$resolvePremiumDeviceConflict_0E7RQCE_u24lambda_u240", "session", "conflict", "deviceIds", "$this$resolvePremiumDeviceConflict_0E7RQCE_u24lambda_u240", "session", "status", "id", "conflict", "deviceIds", "$this$resolvePremiumDeviceConflict_0E7RQCE_u24lambda_u240", "session", "status", "id", "conflict", "deviceIds", "$this$resolvePremiumDeviceConflict_0E7RQCE_u24lambda_u240", "session", "status", "id", "error", "conflict", "deviceIds", "$this$resolvePremiumDeviceConflict_0E7RQCE_u24lambda_u240", "session", "status", "id", "error", "conflict", "deviceIds", "$this$resolvePremiumDeviceConflict_0E7RQCE_u24lambda_u240", "session", "status", "id", "error", "conflict", "deviceIds", "$this$resolvePremiumDeviceConflict_0E7RQCE_u24lambda_u240", "session", "status", "id", "error", "conflict", "deviceIds", "$this$resolvePremiumDeviceConflict_0E7RQCE_u24lambda_u240", "session", "status", "id", "conflict", "deviceIds", "$this$resolvePremiumDeviceConflict_0E7RQCE_u24lambda_u240", "session", "status", "id", "conflict", "deviceIds", "$this$resolvePremiumDeviceConflict_0E7RQCE_u24lambda_u240", "session", "status", "conflict", "deviceIds", "$this$resolvePremiumDeviceConflict_0E7RQCE_u24lambda_u240", "session", "status"}, m = "resolvePremiumDeviceConflict-0E7RQCE", c = "com.darkdeveloper.kawaiianimes.data.repository.AuthRepositoryImpl", v = 2)
final class AuthRepositoryImpl$resolvePremiumDeviceConflict$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    Object L$7;
    AuthRepositoryImpl L$8$5f790d9c;
    /* synthetic */ Object result;
    private /* synthetic */ AuthRepositoryImpl this$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AuthRepositoryImpl$resolvePremiumDeviceConflict$1(AuthRepositoryImpl this$0, Continuation<? super AuthRepositoryImpl$resolvePremiumDeviceConflict$1> continuation) {
        super(continuation);
        this.this$0 = this$0;
    }

    public final Object invokeSuspend(Object $result) {
        this.result = $result;
        this.label |= Integer.MIN_VALUE;
        Object objMo248resolvePremiumDeviceConflict0E7RQCE = this.this$0.mo248resolvePremiumDeviceConflict0E7RQCE(null, null, (Continuation) this);
        return objMo248resolvePremiumDeviceConflict0E7RQCE == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objMo248resolvePremiumDeviceConflict0E7RQCE : Result.box-impl(objMo248resolvePremiumDeviceConflict0E7RQCE);
    }
}
