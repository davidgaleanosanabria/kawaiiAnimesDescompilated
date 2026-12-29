package com.darkdeveloper.kawaiianimes.domain.usecase.sync;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: SyncUseCases.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/domain/usecase/sync/BulkSyncUseCase$invoke$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
@DebugMetadata(f = "SyncUseCases.kt", l = {14}, nl = {-1}, i = {0}, s = {"L$0"}, n = {"onProgress"}, m = "invoke-gIAlu-s", c = "com.darkdeveloper.kawaiianimes.domain.usecase.sync.BulkSyncUseCase", v = 2)
final class BulkSyncUseCase$invoke$1 extends ContinuationImpl {
    Object L$0;
    /* synthetic */ Object result;
    private /* synthetic */ BulkSyncUseCase this$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    BulkSyncUseCase$invoke$1(BulkSyncUseCase this$0, Continuation<? super BulkSyncUseCase$invoke$1> continuation) {
        super(continuation);
        this.this$0 = this$0;
    }

    public final Object invokeSuspend(Object $result) {
        this.result = $result;
        this.label |= Integer.MIN_VALUE;
        Object objM691invokegIAlus = this.this$0.m691invokegIAlus(null, (Continuation) this);
        return objM691invokegIAlus == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objM691invokegIAlus : Result.box-impl(objM691invokegIAlus);
    }
}
