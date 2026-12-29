package com.darkdeveloper.kawaiianimes.data.repository;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: UserListsRepositoryImpl.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/repository/UserListsRepositoryImpl$updateProgress$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
@DebugMetadata(f = "UserListsRepositoryImpl.kt", l = {1031, 1034, 1042}, nl = {1032, 1035, 1043}, i = {0, 0, 0, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2}, s = {"L$0", "L$1", "I$0", "L$0", "L$1", "L$2", "L$3", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "I$0"}, n = {"progress", "$this$updateProgress_gIAlu_s_u24lambda_u240", "uid", "progress", "$this$updateProgress_gIAlu_s_u24lambda_u240", "observed", "network", "uid", "progress", "$this$updateProgress_gIAlu_s_u24lambda_u240", "observed", "network", "e", "currentNetwork", "uid"}, m = "updateProgress-gIAlu-s", c = "com.darkdeveloper.kawaiianimes.data.repository.UserListsRepositoryImpl", v = 2)
final class UserListsRepositoryImpl$updateProgress$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    int I$0;
    /* synthetic */ Object result;
    private /* synthetic */ UserListsRepositoryImpl this$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    UserListsRepositoryImpl$updateProgress$1(UserListsRepositoryImpl this$0, Continuation<? super UserListsRepositoryImpl$updateProgress$1> continuation) {
        super(continuation);
        this.this$0 = this$0;
    }

    public final Object invokeSuspend(Object $result) {
        this.result = $result;
        this.label |= Integer.MIN_VALUE;
        Object objMo299updateProgressgIAlus = this.this$0.mo299updateProgressgIAlus(null, (Continuation) this);
        return objMo299updateProgressgIAlus == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objMo299updateProgressgIAlus : Result.box-impl(objMo299updateProgressgIAlus);
    }
}
