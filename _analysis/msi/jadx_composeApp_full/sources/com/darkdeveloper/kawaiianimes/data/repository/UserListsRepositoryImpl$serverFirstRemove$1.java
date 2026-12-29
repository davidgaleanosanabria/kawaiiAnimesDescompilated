package com.darkdeveloper.kawaiianimes.data.repository;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: UserListsRepositoryImpl.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/repository/UserListsRepositoryImpl$serverFirstRemove$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
@DebugMetadata(f = "UserListsRepositoryImpl.kt", l = {434, 442}, nl = {435, 443}, i = {0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "I$0"}, n = {"apiCall", "localDelete", "listName", "$this$serverFirstRemove_yxL6bBk_u24lambda_u240", "session", "animeId", "apiCall", "localDelete", "listName", "$this$serverFirstRemove_yxL6bBk_u24lambda_u240", "session", "animeId"}, m = "serverFirstRemove-yxL6bBk", c = "com.darkdeveloper.kawaiianimes.data.repository.UserListsRepositoryImpl", v = 2)
final class UserListsRepositoryImpl$serverFirstRemove$1 extends ContinuationImpl {
    int I$0;
    Object L$0;
    Object L$1;
    Object L$2;
    UserListsRepositoryImpl L$3$5f790d9c;
    Object L$4;
    /* synthetic */ Object result;
    private /* synthetic */ UserListsRepositoryImpl this$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    UserListsRepositoryImpl$serverFirstRemove$1(UserListsRepositoryImpl this$0, Continuation<? super UserListsRepositoryImpl$serverFirstRemove$1> continuation) {
        super(continuation);
        this.this$0 = this$0;
    }

    public final Object invokeSuspend(Object $result) {
        this.result = $result;
        this.label |= Integer.MIN_VALUE;
        Object objM293serverFirstRemoveyxL6bBk = this.this$0.m293serverFirstRemoveyxL6bBk(0, null, null, null, (Continuation) this);
        return objM293serverFirstRemoveyxL6bBk == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objM293serverFirstRemoveyxL6bBk : Result.box-impl(objM293serverFirstRemoveyxL6bBk);
    }
}
