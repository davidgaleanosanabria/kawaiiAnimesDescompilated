package com.darkdeveloper.kawaiianimes.domain.usecase.sync;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: SyncUseCases.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/domain/usecase/sync/SyncCatalogUseCase$invoke$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
@DebugMetadata(f = "SyncUseCases.kt", l = {9}, nl = {-1}, i = {}, s = {}, n = {}, m = "invoke-IoAF18A", c = "com.darkdeveloper.kawaiianimes.domain.usecase.sync.SyncCatalogUseCase", v = 2)
final class SyncCatalogUseCase$invoke$1 extends ContinuationImpl {
    /* synthetic */ Object result;
    private /* synthetic */ SyncCatalogUseCase this$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SyncCatalogUseCase$invoke$1(SyncCatalogUseCase this$0, Continuation<? super SyncCatalogUseCase$invoke$1> continuation) {
        super(continuation);
        this.this$0 = this$0;
    }

    public final Object invokeSuspend(Object $result) {
        this.result = $result;
        this.label |= Integer.MIN_VALUE;
        Object objM695invokeIoAF18A = this.this$0.m695invokeIoAF18A((Continuation) this);
        return objM695invokeIoAF18A == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objM695invokeIoAF18A : Result.box-impl(objM695invokeIoAF18A);
    }
}
