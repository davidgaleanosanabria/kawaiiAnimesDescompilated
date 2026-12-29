package com.darkdeveloper.kawaiianimes.domain.usecase.user;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: UserUseCases.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/domain/usecase/user/ToggleWatchLaterUseCase$invoke$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
@DebugMetadata(f = "UserUseCases.kt", l = {35, 36}, nl = {36, -1}, i = {0, 0, 1, 1}, s = {"I$0", "Z$0", "I$0", "Z$0"}, n = {"animeId", "isWatchLater", "animeId", "isWatchLater"}, m = "invoke-0E7RQCE", c = "com.darkdeveloper.kawaiianimes.domain.usecase.user.ToggleWatchLaterUseCase", v = 2)
final class ToggleWatchLaterUseCase$invoke$1 extends ContinuationImpl {
    int I$0;
    boolean Z$0;
    /* synthetic */ Object result;
    private /* synthetic */ ToggleWatchLaterUseCase this$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ToggleWatchLaterUseCase$invoke$1(ToggleWatchLaterUseCase this$0, Continuation<? super ToggleWatchLaterUseCase$invoke$1> continuation) {
        super(continuation);
        this.this$0 = this$0;
    }

    public final Object invokeSuspend(Object $result) {
        this.result = $result;
        this.label |= Integer.MIN_VALUE;
        Object objM727invoke0E7RQCE = this.this$0.m727invoke0E7RQCE(0, false, (Continuation) this);
        return objM727invoke0E7RQCE == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objM727invoke0E7RQCE : Result.box-impl(objM727invoke0E7RQCE);
    }
}
