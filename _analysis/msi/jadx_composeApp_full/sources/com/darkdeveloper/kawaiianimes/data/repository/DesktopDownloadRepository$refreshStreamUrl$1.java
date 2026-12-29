package com.darkdeveloper.kawaiianimes.data.repository;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: DesktopDownloadRepository.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/repository/DesktopDownloadRepository$refreshStreamUrl$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
@DebugMetadata(f = "DesktopDownloadRepository.kt", l = {418}, nl = {441}, i = {0}, s = {"L$0"}, n = {"downloadId"}, m = "refreshStreamUrl-gIAlu-s", c = "com.darkdeveloper.kawaiianimes.data.repository.DesktopDownloadRepository", v = 2)
final class DesktopDownloadRepository$refreshStreamUrl$1 extends ContinuationImpl {
    Object L$0;
    /* synthetic */ Object result;
    private /* synthetic */ DesktopDownloadRepository this$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DesktopDownloadRepository$refreshStreamUrl$1(DesktopDownloadRepository this$0, Continuation<? super DesktopDownloadRepository$refreshStreamUrl$1> continuation) {
        super(continuation);
        this.this$0 = this$0;
    }

    public final Object invokeSuspend(Object $result) {
        this.result = $result;
        this.label |= Integer.MIN_VALUE;
        Object objMo261refreshStreamUrlgIAlus = this.this$0.mo261refreshStreamUrlgIAlus(null, (Continuation) this);
        return objMo261refreshStreamUrlgIAlus == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objMo261refreshStreamUrlgIAlus : Result.box-impl(objMo261refreshStreamUrlgIAlus);
    }
}
