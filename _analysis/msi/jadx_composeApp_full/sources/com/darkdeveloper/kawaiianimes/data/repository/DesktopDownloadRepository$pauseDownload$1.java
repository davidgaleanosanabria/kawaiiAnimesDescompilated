package com.darkdeveloper.kawaiianimes.data.repository;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: DesktopDownloadRepository.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/repository/DesktopDownloadRepository$pauseDownload$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
@DebugMetadata(f = "DesktopDownloadRepository.kt", l = {343}, nl = {355}, i = {0}, s = {"L$0"}, n = {"downloadId"}, m = "pauseDownload-gIAlu-s", c = "com.darkdeveloper.kawaiianimes.data.repository.DesktopDownloadRepository", v = 2)
final class DesktopDownloadRepository$pauseDownload$1 extends ContinuationImpl {
    Object L$0;
    /* synthetic */ Object result;
    private /* synthetic */ DesktopDownloadRepository this$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DesktopDownloadRepository$pauseDownload$1(DesktopDownloadRepository this$0, Continuation<? super DesktopDownloadRepository$pauseDownload$1> continuation) {
        super(continuation);
        this.this$0 = this$0;
    }

    public final Object invokeSuspend(Object $result) {
        this.result = $result;
        this.label |= Integer.MIN_VALUE;
        Object objMo258pauseDownloadgIAlus = this.this$0.mo258pauseDownloadgIAlus(null, (Continuation) this);
        return objMo258pauseDownloadgIAlus == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objMo258pauseDownloadgIAlus : Result.box-impl(objMo258pauseDownloadgIAlus);
    }
}
