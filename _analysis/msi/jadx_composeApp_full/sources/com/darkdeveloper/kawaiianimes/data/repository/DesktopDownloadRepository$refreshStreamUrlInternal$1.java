package com.darkdeveloper.kawaiianimes.data.repository;

import com.darkdeveloper.kawaiianimes.domain.model.ServerPlayer;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: DesktopDownloadRepository.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/repository/DesktopDownloadRepository$refreshStreamUrlInternal$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
@DebugMetadata(f = "DesktopDownloadRepository.kt", l = {682, 696}, nl = {684, 697}, i = {0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1}, s = {"L$0", "L$1", "I$0", "I$1", "I$2", "L$0", "L$1", "L$2", "L$3", "L$4", "L$6", "I$0", "I$1", "I$2", "I$3"}, n = {"downloadId", "langCode", "animeId", "episodeNumber", "language", "downloadId", "langCode", "servers", "rememberedFailures", "failedServers", "server", "animeId", "episodeNumber", "language", "allServersFailed"}, m = "refreshStreamUrlInternal-yxL6bBk", c = "com.darkdeveloper.kawaiianimes.data.repository.DesktopDownloadRepository", v = 2)
final class DesktopDownloadRepository$refreshStreamUrlInternal$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    ServerPlayer L$6$5f790d9c;
    int I$0;
    int I$1;
    int I$2;
    int I$3;
    /* synthetic */ Object result;
    private /* synthetic */ DesktopDownloadRepository this$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DesktopDownloadRepository$refreshStreamUrlInternal$1(DesktopDownloadRepository this$0, Continuation<? super DesktopDownloadRepository$refreshStreamUrlInternal$1> continuation) {
        super(continuation);
        this.this$0 = this$0;
    }

    public final Object invokeSuspend(Object $result) {
        this.result = $result;
        this.label |= Integer.MIN_VALUE;
        Object objM262refreshStreamUrlInternalyxL6bBk = this.this$0.m262refreshStreamUrlInternalyxL6bBk(null, 0, 0, 0, (Continuation) this);
        return objM262refreshStreamUrlInternalyxL6bBk == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objM262refreshStreamUrlInternalyxL6bBk : Result.box-impl(objM262refreshStreamUrlInternalyxL6bBk);
    }
}
