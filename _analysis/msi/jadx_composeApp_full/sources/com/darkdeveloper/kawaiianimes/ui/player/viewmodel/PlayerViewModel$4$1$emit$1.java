package com.darkdeveloper.kawaiianimes.ui.player.viewmodel;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: PlayerViewModel.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/viewmodel/PlayerViewModel$4$1$emit$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
@DebugMetadata(f = "PlayerViewModel.kt", l = {340, 342, 347, 351}, nl = {342, 344, 346, 373}, i = {0, 1, 2, 2, 3, 3, 3}, s = {"Z$0", "Z$0", "L$0", "Z$0", "L$0", "L$1", "Z$0"}, n = {"isEntitled", "isEntitled", "state", "isEntitled", "state", "fallback", "isEntitled"}, m = "emit", c = "com.darkdeveloper.kawaiianimes.ui.player.viewmodel.PlayerViewModel$4$1", v = 2)
final class PlayerViewModel$4$1$emit$1 extends ContinuationImpl {
    boolean Z$0;
    Object L$0;
    Object L$1;
    /* synthetic */ Object result;
    private /* synthetic */ PlayerViewModel.AnonymousClass4.AnonymousClass1<T> this$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    PlayerViewModel$4$1$emit$1(PlayerViewModel.AnonymousClass4.AnonymousClass1<? super T> anonymousClass1, Continuation<? super PlayerViewModel$4$1$emit$1> continuation) {
        super(continuation);
        this.this$0 = anonymousClass1;
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.emit(false, (Continuation<? super Unit>) this);
    }
}
