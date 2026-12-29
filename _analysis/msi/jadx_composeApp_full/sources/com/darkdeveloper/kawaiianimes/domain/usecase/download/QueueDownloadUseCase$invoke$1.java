package com.darkdeveloper.kawaiianimes.domain.usecase.download;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: DownloadUseCases.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/domain/usecase/download/QueueDownloadUseCase$invoke$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
@DebugMetadata(f = "DownloadUseCases.kt", l = {80}, nl = {85}, i = {0, 0, 0, 0, 0, 0}, s = {"L$0", "L$1", "I$0", "I$1", "I$2", "I$3"}, n = {"animeName", "animePoster", "animeId", "episodeNumber", "episodeId", "language"}, m = "invoke-bMdYcbs", c = "com.darkdeveloper.kawaiianimes.domain.usecase.download.QueueDownloadUseCase", v = 2)
final class QueueDownloadUseCase$invoke$1 extends ContinuationImpl {
    int I$0;
    int I$1;
    int I$2;
    int I$3;
    Object L$0;
    Object L$1;
    /* synthetic */ Object result;
    private /* synthetic */ QueueDownloadUseCase this$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    QueueDownloadUseCase$invoke$1(QueueDownloadUseCase this$0, Continuation<? super QueueDownloadUseCase$invoke$1> continuation) {
        super(continuation);
        this.this$0 = this$0;
    }

    public final Object invokeSuspend(Object $result) {
        this.result = $result;
        this.label |= Integer.MIN_VALUE;
        Object objM674invokebMdYcbs = this.this$0.m674invokebMdYcbs(0, null, null, 0, 0, 0, (Continuation) this);
        return objM674invokebMdYcbs == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objM674invokebMdYcbs : Result.box-impl(objM674invokebMdYcbs);
    }
}
