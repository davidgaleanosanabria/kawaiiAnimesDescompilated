package com.darkdeveloper.kawaiianimes.data.repository;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: RemoteProfileFrames.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/repository/RemoteProfileFrames$loadOrNull$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
@DebugMetadata(f = "RemoteProfileFrames.kt", l = {74}, nl = {75}, i = {0}, s = {"L$0"}, n = {"id"}, m = "loadOrNull$KawaiiAnimesKMP_composeApp", c = "com.darkdeveloper.kawaiianimes.data.repository.RemoteProfileFrames", v = 2)
final class RemoteProfileFrames$loadOrNull$1 extends ContinuationImpl {
    Object L$0;
    /* synthetic */ Object result;
    private /* synthetic */ RemoteProfileFrames this$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    RemoteProfileFrames$loadOrNull$1(RemoteProfileFrames this$0, Continuation<? super RemoteProfileFrames$loadOrNull$1> continuation) {
        super(continuation);
        this.this$0 = this$0;
    }

    public final Object invokeSuspend(Object $result) {
        this.result = $result;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.loadOrNull$KawaiiAnimesKMP_composeApp(null, (Continuation) this);
    }
}
