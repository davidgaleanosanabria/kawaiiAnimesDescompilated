package com.darkdeveloper.kawaiianimes.data.repository;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: DesktopDownloadRepository.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/repository/DesktopDownloadRepository$queueDownload$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
@DebugMetadata(f = "DesktopDownloadRepository.kt", l = {293}, nl = {340}, i = {0, 0, 0, 0, 0, 0}, s = {"L$0", "L$1", "I$0", "I$1", "I$2", "I$3"}, n = {"animeName", "animePoster", "animeId", "episodeNumber", "episodeId", "language"}, m = "queueDownload-bMdYcbs", c = "com.darkdeveloper.kawaiianimes.data.repository.DesktopDownloadRepository", v = 2)
final class DesktopDownloadRepository$queueDownload$1 extends ContinuationImpl {
    int I$0;
    int I$1;
    int I$2;
    int I$3;
    Object L$0;
    Object L$1;
    /* synthetic */ Object result;
    private /* synthetic */ DesktopDownloadRepository this$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DesktopDownloadRepository$queueDownload$1(DesktopDownloadRepository this$0, Continuation<? super DesktopDownloadRepository$queueDownload$1> continuation) {
        super(continuation);
        this.this$0 = this$0;
    }

    public final Object invokeSuspend(Object $result) {
        this.result = $result;
        this.label |= Integer.MIN_VALUE;
        Object objMo257queueDownloadbMdYcbs = this.this$0.mo257queueDownloadbMdYcbs(0, null, null, 0, 0, 0, (Continuation) this);
        return objMo257queueDownloadbMdYcbs == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objMo257queueDownloadbMdYcbs : Result.box-impl(objMo257queueDownloadbMdYcbs);
    }
}
