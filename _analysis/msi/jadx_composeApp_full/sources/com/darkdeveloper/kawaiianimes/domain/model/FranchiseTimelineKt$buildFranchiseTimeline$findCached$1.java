package com.darkdeveloper.kawaiianimes.domain.model;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: FranchiseTimeline.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/domain/model/FranchiseTimelineKt$buildFranchiseTimeline$findCached$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
@DebugMetadata(f = "FranchiseTimeline.kt", l = {19}, nl = {47}, i = {0, 0, 0}, s = {"L$0", "L$1", "I$0"}, n = {"cache", "$findAnime", "id"}, m = "buildFranchiseTimeline$findCached", c = "com.darkdeveloper.kawaiianimes.domain.model.FranchiseTimelineKt", v = 2)
final class FranchiseTimelineKt$buildFranchiseTimeline$findCached$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int I$0;
    /* synthetic */ Object result;
    int label;

    FranchiseTimelineKt$buildFranchiseTimeline$findCached$1(Continuation<? super FranchiseTimelineKt$buildFranchiseTimeline$findCached$1> continuation) {
        super(continuation);
    }

    public final Object invokeSuspend(Object $result) {
        this.result = $result;
        this.label |= Integer.MIN_VALUE;
        return FranchiseTimelineKt.buildFranchiseTimeline$findCached(null, null, 0, (Continuation) this);
    }
}
