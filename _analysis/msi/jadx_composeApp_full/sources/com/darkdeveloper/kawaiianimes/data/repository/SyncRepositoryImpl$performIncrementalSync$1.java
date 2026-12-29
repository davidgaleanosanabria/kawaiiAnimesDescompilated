package com.darkdeveloper.kawaiianimes.data.repository;

import com.darkdeveloper.kawaiianimes.data.remote.dto.SyncResponseDto;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.sync.Mutex;

/* JADX INFO: compiled from: SyncRepositoryImpl.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/repository/SyncRepositoryImpl$performIncrementalSync$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
@DebugMetadata(f = "SyncRepositoryImpl.kt", l = {194, 42, 47, 58, 65}, nl = {195, 43, 55, 59, 68}, i = {0, 1, 2, 2, 2, 2, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4, 4}, s = {"L$0", "L$0", "L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3", "L$4", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5"}, n = {"$this$withLock_u24default$iv", "$this$withLock_u24default$iv", "$this$withLock_u24default$iv", "cursors", "pagesSaved", "requestedCursors", "$this$withLock_u24default$iv", "cursors", "pagesSaved", "requestedCursors", "response", "$this$withLock_u24default$iv", "cursors", "pagesSaved", "requestedCursors", "cursor", "response"}, m = "performIncrementalSync-IoAF18A", c = "com.darkdeveloper.kawaiianimes.data.repository.SyncRepositoryImpl", v = 2)
final class SyncRepositoryImpl$performIncrementalSync$1 extends ContinuationImpl {
    Mutex L$0$5f790d9c;
    Object L$1;
    Ref.IntRef L$2$5f790d9c;
    Object L$3;
    Object L$4;
    SyncResponseDto L$5$5f790d9c;
    /* synthetic */ Object result;
    private /* synthetic */ SyncRepositoryImpl this$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SyncRepositoryImpl$performIncrementalSync$1(SyncRepositoryImpl this$0, Continuation<? super SyncRepositoryImpl$performIncrementalSync$1> continuation) {
        super(continuation);
        this.this$0 = this$0;
    }

    public final Object invokeSuspend(Object $result) {
        this.result = $result;
        this.label |= Integer.MIN_VALUE;
        Object objMo281performIncrementalSyncIoAF18A = this.this$0.mo281performIncrementalSyncIoAF18A((Continuation) this);
        return objMo281performIncrementalSyncIoAF18A == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objMo281performIncrementalSyncIoAF18A : Result.box-impl(objMo281performIncrementalSyncIoAF18A);
    }
}
