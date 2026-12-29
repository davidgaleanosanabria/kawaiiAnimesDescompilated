package com.darkdeveloper.kawaiianimes.data.repository;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: AuthRepositoryImpl.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/repository/AuthRepositoryImpl$updateAppearance$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
@DebugMetadata(f = "AuthRepositoryImpl.kt", l = {210, 211, 727, 217, 218, 222, 226, 737, 227, 229, 230}, nl = {211, 212, 728, 218, 222, 729, 227, 738, 739, 230, 231}, i = {0, 0, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4, 4, 4, 4, 5, 5, 5, 5, 5, 5, 5, 5, 6, 6, 6, 6, 6, 7, 7, 7, 7, 7, 7, 7, 8, 8, 8, 8, 8, 8, 8, 9, 9, 9, 9, 9, 10, 10, 10, 10, 10, 10}, s = {"L$0", "L$1", "L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "I$0", "L$0", "L$1", "L$2", "L$3", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "I$0", "L$0", "L$1", "L$2", "L$3", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "I$0"}, n = {"appearance", "$this$updateAppearance_gIAlu_s_u24lambda_u240", "appearance", "$this$updateAppearance_gIAlu_s_u24lambda_u240", "session", "appearance", "$this$updateAppearance_gIAlu_s_u24lambda_u240", "session", "current", "freeChoice", "$this$withLock_u24default$iv", "$completion$iv", "localId", "appearance", "$this$updateAppearance_gIAlu_s_u24lambda_u240", "session", "current", "freeChoice", "$this$withLock_u24default$iv", "$completion$iv", "localId", "appearance", "$this$updateAppearance_gIAlu_s_u24lambda_u240", "session", "current", "freeChoice", "$this$withLock_u24default$iv", "$completion$iv", "localId", "appearance", "$this$updateAppearance_gIAlu_s_u24lambda_u240", "session", "current", "freeChoice", "$this$withLock_u24default$iv", "$completion$iv", "localId", "appearance", "$this$updateAppearance_gIAlu_s_u24lambda_u240", "session", "current", "localId", "appearance", "$this$updateAppearance_gIAlu_s_u24lambda_u240", "session", "current", "$this$withLock_u24default$iv", "$completion$iv", "localId", "appearance", "$this$updateAppearance_gIAlu_s_u24lambda_u240", "session", "current", "$this$withLock_u24default$iv", "$completion$iv", "localId", "appearance", "$this$updateAppearance_gIAlu_s_u24lambda_u240", "session", "current", "localId", "appearance", "$this$updateAppearance_gIAlu_s_u24lambda_u240", "session", "current", "user", "localId"}, m = "updateAppearance-gIAlu-s", c = "com.darkdeveloper.kawaiianimes.data.repository.AuthRepositoryImpl", v = 2)
final class AuthRepositoryImpl$updateAppearance$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    int I$0;
    /* synthetic */ Object result;
    private /* synthetic */ AuthRepositoryImpl this$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AuthRepositoryImpl$updateAppearance$1(AuthRepositoryImpl this$0, Continuation<? super AuthRepositoryImpl$updateAppearance$1> continuation) {
        super(continuation);
        this.this$0 = this$0;
    }

    public final Object invokeSuspend(Object $result) {
        this.result = $result;
        this.label |= Integer.MIN_VALUE;
        Object objMo238updateAppearancegIAlus = this.this$0.mo238updateAppearancegIAlus(null, (Continuation) this);
        return objMo238updateAppearancegIAlus == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objMo238updateAppearancegIAlus : Result.box-impl(objMo238updateAppearancegIAlus);
    }
}
