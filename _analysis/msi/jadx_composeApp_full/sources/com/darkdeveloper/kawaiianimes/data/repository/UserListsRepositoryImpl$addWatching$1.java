package com.darkdeveloper.kawaiianimes.data.repository;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: UserListsRepositoryImpl.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/repository/UserListsRepositoryImpl$addWatching$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
@DebugMetadata(f = "UserListsRepositoryImpl.kt", l = {342}, nl = {350}, i = {0}, s = {"I$0"}, n = {"animeId"}, m = "addWatching-gIAlu-s", c = "com.darkdeveloper.kawaiianimes.data.repository.UserListsRepositoryImpl", v = 2)
final class UserListsRepositoryImpl$addWatching$1 extends ContinuationImpl {
    int I$0;
    /* synthetic */ Object result;
    private /* synthetic */ UserListsRepositoryImpl this$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    UserListsRepositoryImpl$addWatching$1(UserListsRepositoryImpl this$0, Continuation<? super UserListsRepositoryImpl$addWatching$1> continuation) {
        super(continuation);
        this.this$0 = this$0;
    }

    public final Object invokeSuspend(Object $result) {
        this.result = $result;
        this.label |= Integer.MIN_VALUE;
        Object objMo286addWatchinggIAlus = this.this$0.mo286addWatchinggIAlus(0, (Continuation) this);
        return objMo286addWatchinggIAlus == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objMo286addWatchinggIAlus : Result.box-impl(objMo286addWatchinggIAlus);
    }
}
