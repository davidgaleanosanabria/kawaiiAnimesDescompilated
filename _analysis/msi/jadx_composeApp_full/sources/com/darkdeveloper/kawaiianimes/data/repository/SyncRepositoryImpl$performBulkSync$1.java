package com.darkdeveloper.kawaiianimes.data.repository;

import com.darkdeveloper.kawaiianimes.data.remote.dto.SyncResponseDto;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: SyncRepositoryImpl.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/repository/SyncRepositoryImpl$performBulkSync$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
@DebugMetadata(f = "SyncRepositoryImpl.kt", l = {135, 137, 138, 139, 142}, nl = {137, 138, 139, 142, 144}, i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4}, s = {"L$0", "L$1", "L$2", "L$4", "L$5", "I$0", "I$1", "I$2", "I$3", "L$0", "L$1", "L$2", "L$4", "L$5", "L$6", "I$0", "I$1", "I$2", "I$3", "L$0", "L$1", "L$2", "L$4", "L$5", "L$6", "I$0", "I$1", "I$2", "I$3", "L$0", "L$1", "L$2", "L$4", "L$5", "L$6", "I$0", "I$1", "I$2", "I$3", "L$0", "L$1", "L$2", "L$4", "L$5", "L$6", "I$0", "I$1", "I$2", "I$3"}, n = {"onProgress", "$this$performBulkSync_gIAlu_s_u24lambda_u240", "targets", "target", "msg", "lastId", "hasMore", "limit", "pageCount", "onProgress", "$this$performBulkSync_gIAlu_s_u24lambda_u240", "targets", "target", "msg", "response", "lastId", "hasMore", "limit", "pageCount", "onProgress", "$this$performBulkSync_gIAlu_s_u24lambda_u240", "targets", "target", "msg", "response", "lastId", "hasMore", "limit", "pageCount", "onProgress", "$this$performBulkSync_gIAlu_s_u24lambda_u240", "targets", "target", "msg", "response", "lastId", "hasMore", "limit", "pageCount", "onProgress", "$this$performBulkSync_gIAlu_s_u24lambda_u240", "targets", "target", "msg", "response", "lastId", "hasMore", "limit", "pageCount"}, m = "performBulkSync-gIAlu-s", c = "com.darkdeveloper.kawaiianimes.data.repository.SyncRepositoryImpl", v = 2)
final class SyncRepositoryImpl$performBulkSync$1 extends ContinuationImpl {
    Function1 L$0$5f790d9c;
    SyncRepositoryImpl L$1$5f790d9c;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    SyncResponseDto L$6$5f790d9c;
    int I$0;
    int I$1;
    int I$2;
    int I$3;
    /* synthetic */ Object result;
    private /* synthetic */ SyncRepositoryImpl this$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SyncRepositoryImpl$performBulkSync$1(SyncRepositoryImpl this$0, Continuation<? super SyncRepositoryImpl$performBulkSync$1> continuation) {
        super(continuation);
        this.this$0 = this$0;
    }

    public final Object invokeSuspend(Object $result) {
        this.result = $result;
        this.label |= Integer.MIN_VALUE;
        Object objMo282performBulkSyncgIAlus$112073bb = this.this$0.mo282performBulkSyncgIAlus$112073bb((Continuation) this);
        return objMo282performBulkSyncgIAlus$112073bb == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objMo282performBulkSyncgIAlus$112073bb : Result.box-impl(objMo282performBulkSyncgIAlus$112073bb);
    }
}
