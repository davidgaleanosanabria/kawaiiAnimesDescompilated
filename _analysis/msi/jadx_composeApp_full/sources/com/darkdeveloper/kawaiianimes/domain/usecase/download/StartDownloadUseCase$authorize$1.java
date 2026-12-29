package com.darkdeveloper.kawaiianimes.domain.usecase.download;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: DownloadUseCases.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/domain/usecase/download/StartDownloadUseCase$authorize$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
@DebugMetadata(f = "DownloadUseCases.kt", l = {63}, nl = {64}, i = {0}, s = {"L$0"}, n = {"block"}, m = "authorize-gIAlu-s", c = "com.darkdeveloper.kawaiianimes.domain.usecase.download.StartDownloadUseCase", v = 2)
final class StartDownloadUseCase$authorize$1 extends ContinuationImpl {
    Object L$0;
    /* synthetic */ Object result;
    private /* synthetic */ StartDownloadUseCase this$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    StartDownloadUseCase$authorize$1(StartDownloadUseCase this$0, Continuation<? super StartDownloadUseCase$authorize$1> continuation) {
        super(continuation);
        this.this$0 = this$0;
    }

    public final Object invokeSuspend(Object $result) {
        this.result = $result;
        this.label |= Integer.MIN_VALUE;
        Object objM679authorizegIAlus = this.this$0.m679authorizegIAlus(null, (Continuation) this);
        return objM679authorizegIAlus == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objM679authorizegIAlus : Result.box-impl(objM679authorizegIAlus);
    }
}
