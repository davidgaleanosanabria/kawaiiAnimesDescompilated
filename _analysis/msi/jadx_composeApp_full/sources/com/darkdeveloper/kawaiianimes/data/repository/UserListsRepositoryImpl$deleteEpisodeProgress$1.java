package com.darkdeveloper.kawaiianimes.data.repository;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: UserListsRepositoryImpl.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/repository/UserListsRepositoryImpl$deleteEpisodeProgress$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
@DebugMetadata(f = "UserListsRepositoryImpl.kt", l = {1089, 1090}, nl = {1090, 1091}, i = {0, 0, 0, 1, 1, 1}, s = {"L$0", "I$0", "I$1", "L$0", "I$0", "I$1"}, n = {"$this$deleteEpisodeProgress_gIAlu_s_u24lambda_u240", "episodeId", "uid", "$this$deleteEpisodeProgress_gIAlu_s_u24lambda_u240", "episodeId", "uid"}, m = "deleteEpisodeProgress-gIAlu-s", c = "com.darkdeveloper.kawaiianimes.data.repository.UserListsRepositoryImpl", v = 2)
final class UserListsRepositoryImpl$deleteEpisodeProgress$1 extends ContinuationImpl {
    int I$0;
    int I$1;
    Object L$0;
    /* synthetic */ Object result;
    private /* synthetic */ UserListsRepositoryImpl this$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    UserListsRepositoryImpl$deleteEpisodeProgress$1(UserListsRepositoryImpl this$0, Continuation<? super UserListsRepositoryImpl$deleteEpisodeProgress$1> continuation) {
        super(continuation);
        this.this$0 = this$0;
    }

    public final Object invokeSuspend(Object $result) {
        this.result = $result;
        this.label |= Integer.MIN_VALUE;
        Object objMo301deleteEpisodeProgressgIAlus = this.this$0.mo301deleteEpisodeProgressgIAlus(0, (Continuation) this);
        return objMo301deleteEpisodeProgressgIAlus == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objMo301deleteEpisodeProgressgIAlus : Result.box-impl(objMo301deleteEpisodeProgressgIAlus);
    }
}
