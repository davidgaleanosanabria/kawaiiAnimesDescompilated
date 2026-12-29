package com.darkdeveloper.kawaiianimes.data.repository;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: DesktopDownloadRepository.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/repository/DesktopDownloadRepository$startDownload$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
@DebugMetadata(f = "DesktopDownloadRepository.kt", l = {237}, nl = {284}, i = {0}, s = {"L$0"}, n = {"request"}, m = "startDownload-gIAlu-s", c = "com.darkdeveloper.kawaiianimes.data.repository.DesktopDownloadRepository", v = 2)
final class DesktopDownloadRepository$startDownload$1 extends ContinuationImpl {
    Object L$0;
    /* synthetic */ Object result;
    private /* synthetic */ DesktopDownloadRepository this$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DesktopDownloadRepository$startDownload$1(DesktopDownloadRepository this$0, Continuation<? super DesktopDownloadRepository$startDownload$1> continuation) {
        super(continuation);
        this.this$0 = this$0;
    }

    public final Object invokeSuspend(Object $result) {
        this.result = $result;
        this.label |= Integer.MIN_VALUE;
        Object objMo256startDownloadgIAlus = this.this$0.mo256startDownloadgIAlus(null, (Continuation) this);
        return objMo256startDownloadgIAlus == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objMo256startDownloadgIAlus : Result.box-impl(objMo256startDownloadgIAlus);
    }
}
