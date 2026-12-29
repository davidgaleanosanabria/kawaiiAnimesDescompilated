package com.darkdeveloper.kawaiianimes.domain.usecase.user;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: UserUseCases.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/domain/usecase/user/DeleteEpisodeProgressUseCase$invoke$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
@DebugMetadata(f = "UserUseCases.kt", l = {82}, nl = {-1}, i = {0}, s = {"I$0"}, n = {"episodeId"}, m = "invoke-gIAlu-s", c = "com.darkdeveloper.kawaiianimes.domain.usecase.user.DeleteEpisodeProgressUseCase", v = 2)
final class DeleteEpisodeProgressUseCase$invoke$1 extends ContinuationImpl {
    int I$0;
    /* synthetic */ Object result;
    private /* synthetic */ DeleteEpisodeProgressUseCase this$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DeleteEpisodeProgressUseCase$invoke$1(DeleteEpisodeProgressUseCase this$0, Continuation<? super DeleteEpisodeProgressUseCase$invoke$1> continuation) {
        super(continuation);
        this.this$0 = this$0;
    }

    public final Object invokeSuspend(Object $result) {
        this.result = $result;
        this.label |= Integer.MIN_VALUE;
        Object objM701invokegIAlus = this.this$0.m701invokegIAlus(0, (Continuation) this);
        return objM701invokegIAlus == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objM701invokegIAlus : Result.box-impl(objM701invokegIAlus);
    }
}
