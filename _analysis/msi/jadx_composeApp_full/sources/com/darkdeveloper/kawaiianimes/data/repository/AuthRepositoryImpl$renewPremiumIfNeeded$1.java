package com.darkdeveloper.kawaiianimes.data.repository;

import com.darkdeveloper.kawaiianimes.domain.model.PremiumSessionStatus;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.sync.Mutex;

/* JADX INFO: compiled from: AuthRepositoryImpl.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/repository/AuthRepositoryImpl$renewPremiumIfNeeded$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
@DebugMetadata(f = "AuthRepositoryImpl.kt", l = {726, 334, 335, 337, 347, 351, 736, 358, 359, 361, 746, 368, 369, 370}, nl = {727, 335, 730, 338, 348, 352, 737, 359, 360, 360, 747, 369, 750, 371}, i = {0, 0, 0, 0, 1, 1, 1, 1, 2, 2, 2, 2, 3, 3, 4, 4, 4, 4, 5, 5, 5, 5, 5, 6, 6, 6, 6, 6, 6, 6, 6, 6, 7, 7, 7, 7, 7, 7, 7, 7, 7, 8, 8, 8, 8, 8, 8, 8, 8, 8, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 10, 10, 10, 10, 10, 10, 10, 11, 11, 11, 11, 11, 11, 11, 12, 12, 12, 12, 12, 12, 12, 13, 13, 13, 13, 13, 13, 13}, s = {"L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3", "L$4", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "Z$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "Z$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "Z$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$9", "Z$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6"}, n = {"session", "$this$renewPremiumIfNeeded_gIAlu_s_u24lambda_u240", "$this$withLock_u24default$iv", "$completion$iv", "session", "$this$renewPremiumIfNeeded_gIAlu_s_u24lambda_u240", "$this$withLock_u24default$iv", "$completion$iv", "session", "$this$renewPremiumIfNeeded_gIAlu_s_u24lambda_u240", "$this$withLock_u24default$iv", "$completion$iv", "session", "$this$renewPremiumIfNeeded_gIAlu_s_u24lambda_u240", "session", "$this$renewPremiumIfNeeded_gIAlu_s_u24lambda_u240", "stored", "now", "session", "$this$renewPremiumIfNeeded_gIAlu_s_u24lambda_u240", "stored", "now", "error", "session", "$this$renewPremiumIfNeeded_gIAlu_s_u24lambda_u240", "stored", "now", "error", "conflict", "$completion$iv", "$this$withLock_u24default$iv", "deviceLimit", "session", "$this$renewPremiumIfNeeded_gIAlu_s_u24lambda_u240", "stored", "now", "error", "conflict", "$completion$iv", "$this$withLock_u24default$iv", "deviceLimit", "session", "$this$renewPremiumIfNeeded_gIAlu_s_u24lambda_u240", "stored", "now", "error", "conflict", "$completion$iv", "$this$withLock_u24default$iv", "deviceLimit", "session", "$this$renewPremiumIfNeeded_gIAlu_s_u24lambda_u240", "stored", "now", "error", "conflict", "$completion$iv", "$this$withLock_u24default$iv", "it", "deviceLimit", "session", "$this$renewPremiumIfNeeded_gIAlu_s_u24lambda_u240", "stored", "entitlement", "now", "$this$withLock_u24default$iv", "$completion$iv", "session", "$this$renewPremiumIfNeeded_gIAlu_s_u24lambda_u240", "stored", "entitlement", "now", "$this$withLock_u24default$iv", "$completion$iv", "session", "$this$renewPremiumIfNeeded_gIAlu_s_u24lambda_u240", "stored", "entitlement", "now", "$this$withLock_u24default$iv", "$completion$iv", "session", "$this$renewPremiumIfNeeded_gIAlu_s_u24lambda_u240", "stored", "entitlement", "now", "$this$withLock_u24default$iv", "$completion$iv"}, m = "renewPremiumIfNeeded-gIAlu-s", c = "com.darkdeveloper.kawaiianimes.data.repository.AuthRepositoryImpl", v = 2)
final class AuthRepositoryImpl$renewPremiumIfNeeded$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    Mutex L$7$5f790d9c;
    PremiumSessionStatus L$8$5f790d9c;
    Object L$9;
    MutableStateFlow L$10$5f790d9c;
    boolean Z$0;
    /* synthetic */ Object result;
    private /* synthetic */ AuthRepositoryImpl this$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AuthRepositoryImpl$renewPremiumIfNeeded$1(AuthRepositoryImpl this$0, Continuation<? super AuthRepositoryImpl$renewPremiumIfNeeded$1> continuation) {
        super(continuation);
        this.this$0 = this$0;
    }

    public final Object invokeSuspend(Object $result) {
        this.result = $result;
        this.label |= Integer.MIN_VALUE;
        Object objM247renewPremiumIfNeededgIAlus = this.this$0.m247renewPremiumIfNeededgIAlus(null, (Continuation) this);
        return objM247renewPremiumIfNeededgIAlus == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objM247renewPremiumIfNeededgIAlus : Result.box-impl(objM247renewPremiumIfNeededgIAlus);
    }
}
