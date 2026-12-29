package com.darkdeveloper.kawaiianimes.data.repository;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: UserListsRepositoryImpl.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/repository/UserListsRepositoryImpl$removeWatchLater$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
@DebugMetadata(f = "UserListsRepositoryImpl.kt", l = {383}, nl = {388}, i = {0}, s = {"I$0"}, n = {"animeId"}, m = "removeWatchLater-gIAlu-s", c = "com.darkdeveloper.kawaiianimes.data.repository.UserListsRepositoryImpl", v = 2)
final class UserListsRepositoryImpl$removeWatchLater$1 extends ContinuationImpl {
    int I$0;
    /* synthetic */ Object result;
    private /* synthetic */ UserListsRepositoryImpl this$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    UserListsRepositoryImpl$removeWatchLater$1(UserListsRepositoryImpl this$0, Continuation<? super UserListsRepositoryImpl$removeWatchLater$1> continuation) {
        super(continuation);
        this.this$0 = this$0;
    }

    public final Object invokeSuspend(Object $result) {
        this.result = $result;
        this.label |= Integer.MIN_VALUE;
        Object objMo291removeWatchLatergIAlus = this.this$0.mo291removeWatchLatergIAlus(0, (Continuation) this);
        return objMo291removeWatchLatergIAlus == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objMo291removeWatchLatergIAlus : Result.box-impl(objMo291removeWatchLatergIAlus);
    }
}
