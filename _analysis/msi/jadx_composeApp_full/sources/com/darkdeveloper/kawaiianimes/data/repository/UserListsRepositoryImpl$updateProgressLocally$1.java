package com.darkdeveloper.kawaiianimes.data.repository;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: UserListsRepositoryImpl.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/repository/UserListsRepositoryImpl$updateProgressLocally$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
@DebugMetadata(f = "UserListsRepositoryImpl.kt", l = {1052, 1053}, nl = {1053, 1054}, i = {0, 0, 0, 1, 1, 1, 1}, s = {"L$0", "L$1", "I$0", "L$0", "L$1", "L$2", "I$0"}, n = {"progress", "$this$updateProgressLocally_gIAlu_s_u24lambda_u240", "uid", "progress", "$this$updateProgressLocally_gIAlu_s_u24lambda_u240", "observed", "uid"}, m = "updateProgressLocally-gIAlu-s", c = "com.darkdeveloper.kawaiianimes.data.repository.UserListsRepositoryImpl", v = 2)
final class UserListsRepositoryImpl$updateProgressLocally$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    int I$0;
    /* synthetic */ Object result;
    private /* synthetic */ UserListsRepositoryImpl this$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    UserListsRepositoryImpl$updateProgressLocally$1(UserListsRepositoryImpl this$0, Continuation<? super UserListsRepositoryImpl$updateProgressLocally$1> continuation) {
        super(continuation);
        this.this$0 = this$0;
    }

    public final Object invokeSuspend(Object $result) {
        this.result = $result;
        this.label |= Integer.MIN_VALUE;
        Object objMo300updateProgressLocallygIAlus = this.this$0.mo300updateProgressLocallygIAlus(null, (Continuation) this);
        return objMo300updateProgressLocallygIAlus == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objMo300updateProgressLocallygIAlus : Result.box-impl(objMo300updateProgressLocallygIAlus);
    }
}
