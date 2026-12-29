package com.darkdeveloper.kawaiianimes.data.repository;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: EpisodeRepositoryImpl.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/repository/EpisodeRepositoryImpl$isPointUnlocked$2.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
@DebugMetadata(f = "EpisodeRepositoryImpl.kt", l = {}, nl = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.data.repository.EpisodeRepositoryImpl$isPointUnlocked$2", v = 2)
final class EpisodeRepositoryImpl$isPointUnlocked$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
    private int label;
    private /* synthetic */ EpisodeRepositoryImpl this$0;
    private /* synthetic */ int $episodeId;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    EpisodeRepositoryImpl$isPointUnlocked$2(EpisodeRepositoryImpl $receiver, int $episodeId, Continuation<? super EpisodeRepositoryImpl$isPointUnlocked$2> continuation) {
        super(2, continuation);
        this.this$0 = $receiver;
        this.$episodeId = $episodeId;
    }

    public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
        return new EpisodeRepositoryImpl$isPointUnlocked$2(this.this$0, this.$episodeId, continuation);
    }

    private Object invoke(CoroutineScope p1, Continuation<? super Boolean> continuation) {
        return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object $result) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        ResultKt.throwOnFailure($result);
        return EpisodeRepositoryImpl.access$getPointUnlockedEpisodeQueries(this.this$0).isPointUnlocked(this.$episodeId).executeAsOne();
    }

    public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
        return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
    }
}
