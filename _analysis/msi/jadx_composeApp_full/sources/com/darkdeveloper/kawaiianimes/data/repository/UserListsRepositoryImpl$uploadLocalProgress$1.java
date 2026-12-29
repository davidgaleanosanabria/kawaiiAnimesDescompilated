package com.darkdeveloper.kawaiianimes.data.repository;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlinx.coroutines.sync.Mutex;

/* JADX INFO: compiled from: UserListsRepositoryImpl.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/repository/UserListsRepositoryImpl$uploadLocalProgress$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
@DebugMetadata(f = "UserListsRepositoryImpl.kt", l = {1201, 851, 854}, nl = {1202, 852, 855}, i = {0, 0, 0, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$3", "L$4", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "I$0"}, n = {"$this$uploadLocalProgress_IoAF18A_u24lambda_u240", "$this$withLock_u24default$iv", "$completion$iv", "$this$uploadLocalProgress_IoAF18A_u24lambda_u240", "$this$withLock_u24default$iv", "$completion$iv", "network", "token", "uid", "$this$uploadLocalProgress_IoAF18A_u24lambda_u240", "$this$withLock_u24default$iv", "$completion$iv", "network", "token", "uid"}, m = "uploadLocalProgress-IoAF18A", c = "com.darkdeveloper.kawaiianimes.data.repository.UserListsRepositoryImpl", v = 2)
final class UserListsRepositoryImpl$uploadLocalProgress$1 extends ContinuationImpl {
    UserListsRepositoryImpl L$0$5f790d9c;
    Mutex L$1$5f790d9c;
    Object L$2;
    Object L$3;
    Object L$4;
    int I$0;
    /* synthetic */ Object result;
    private /* synthetic */ UserListsRepositoryImpl this$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    UserListsRepositoryImpl$uploadLocalProgress$1(UserListsRepositoryImpl this$0, Continuation<? super UserListsRepositoryImpl$uploadLocalProgress$1> continuation) {
        super(continuation);
        this.this$0 = this$0;
    }

    public final Object invokeSuspend(Object $result) {
        this.result = $result;
        this.label |= Integer.MIN_VALUE;
        Object objMo298uploadLocalProgressIoAF18A = this.this$0.mo298uploadLocalProgressIoAF18A((Continuation) this);
        return objMo298uploadLocalProgressIoAF18A == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objMo298uploadLocalProgressIoAF18A : Result.box-impl(objMo298uploadLocalProgressIoAF18A);
    }
}
