package com.darkdeveloper.kawaiianimes.data.repository;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.serialization.json.Json;

/* JADX INFO: compiled from: RemoteProfileFrames.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/repository/RemoteProfileFrames$catalogue$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
@DebugMetadata(f = "RemoteProfileFrames.kt", l = {153, 62}, nl = {154, 61}, i = {0, 1}, s = {"L$0", "L$0"}, n = {"$this$withLock_u24default$iv", "$this$withLock_u24default$iv"}, m = "catalogue$KawaiiAnimesKMP_composeApp", c = "com.darkdeveloper.kawaiianimes.data.repository.RemoteProfileFrames", v = 2)
final class RemoteProfileFrames$catalogue$1 extends ContinuationImpl {
    Mutex L$0$5f790d9c;
    Json L$1$5f790d9c;
    /* synthetic */ Object result;
    private /* synthetic */ RemoteProfileFrames this$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    RemoteProfileFrames$catalogue$1(RemoteProfileFrames this$0, Continuation<? super RemoteProfileFrames$catalogue$1> continuation) {
        super(continuation);
        this.this$0 = this$0;
    }

    public final Object invokeSuspend(Object $result) {
        this.result = $result;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.catalogue$KawaiiAnimesKMP_composeApp((Continuation) this);
    }
}
