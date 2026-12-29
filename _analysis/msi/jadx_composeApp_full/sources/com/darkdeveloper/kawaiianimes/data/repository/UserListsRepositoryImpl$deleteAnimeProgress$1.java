package com.darkdeveloper.kawaiianimes.data.repository;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: UserListsRepositoryImpl.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/repository/UserListsRepositoryImpl$deleteAnimeProgress$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
@DebugMetadata(f = "UserListsRepositoryImpl.kt", l = {1096}, nl = {1106}, i = {0, 0, 0, 0}, s = {"L$0", "L$1", "I$0", "I$1"}, n = {"$this$deleteAnimeProgress_gIAlu_s_u24lambda_u240", "token", "animeId", "uid"}, m = "deleteAnimeProgress-gIAlu-s", c = "com.darkdeveloper.kawaiianimes.data.repository.UserListsRepositoryImpl", v = 2)
final class UserListsRepositoryImpl$deleteAnimeProgress$1 extends ContinuationImpl {
    int I$0;
    int I$1;
    Object L$0;
    Object L$1;
    /* synthetic */ Object result;
    private /* synthetic */ UserListsRepositoryImpl this$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    UserListsRepositoryImpl$deleteAnimeProgress$1(UserListsRepositoryImpl this$0, Continuation<? super UserListsRepositoryImpl$deleteAnimeProgress$1> continuation) {
        super(continuation);
        this.this$0 = this$0;
    }

    public final Object invokeSuspend(Object $result) {
        this.result = $result;
        this.label |= Integer.MIN_VALUE;
        Object objMo302deleteAnimeProgressgIAlus = this.this$0.mo302deleteAnimeProgressgIAlus(0, (Continuation) this);
        return objMo302deleteAnimeProgressgIAlus == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objMo302deleteAnimeProgressgIAlus : Result.box-impl(objMo302deleteAnimeProgressgIAlus);
    }
}
