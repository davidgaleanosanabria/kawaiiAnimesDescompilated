package com.darkdeveloper.kawaiianimes.domain.usecase.download;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: DownloadUseCases.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/domain/usecase/download/PauseDownloadUseCase$invoke$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
@DebugMetadata(f = "DownloadUseCases.kt", l = {91}, nl = {-1}, i = {0}, s = {"L$0"}, n = {"downloadId"}, m = "invoke-gIAlu-s", c = "com.darkdeveloper.kawaiianimes.domain.usecase.download.PauseDownloadUseCase", v = 2)
final class PauseDownloadUseCase$invoke$1 extends ContinuationImpl {
    Object L$0;
    /* synthetic */ Object result;
    private /* synthetic */ PauseDownloadUseCase this$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    PauseDownloadUseCase$invoke$1(PauseDownloadUseCase this$0, Continuation<? super PauseDownloadUseCase$invoke$1> continuation) {
        super(continuation);
        this.this$0 = this$0;
    }

    public final Object invokeSuspend(Object $result) {
        this.result = $result;
        this.label |= Integer.MIN_VALUE;
        Object objM672invokegIAlus = this.this$0.m672invokegIAlus(null, (Continuation) this);
        return objM672invokegIAlus == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objM672invokegIAlus : Result.box-impl(objM672invokegIAlus);
    }
}
