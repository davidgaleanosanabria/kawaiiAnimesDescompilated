package com.darkdeveloper.kawaiianimes.data.repository;

import app.cash.sqldelight.coroutines.FlowQuery;
import com.darkdeveloper.kawaiianimes.domain.model.DownloadedEpisode;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: compiled from: Merge.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/repository/DesktopDownloadRepository$getDownloadsByAnime$$inlined$flatMapLatest$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 48, d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0003*\b\u0012\u0004\u0012\u0002H\u00020\u00042\u0006\u0010\u0005\u001a\u0002H\u0003H\n¨\u0006\u0006"}, d2 = {"<anonymous>", "", "R", "T", "Lkotlinx/coroutines/flow/FlowCollector;", "it", "kotlinx/coroutines/flow/FlowKt__MergeKt$flatMapLatest$1"})
@DebugMetadata(f = "DesktopDownloadRepository.kt", l = {189}, nl = {-1}, i = {0, 0}, s = {"L$0", "L$1"}, n = {"$this$transformLatest", "it"}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.data.repository.DesktopDownloadRepository$getDownloadsByAnime$$inlined$flatMapLatest$1", v = 2)
@SourceDebugExtension({"SMAP\nMerge.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Merge.kt\nkotlinx/coroutines/flow/FlowKt__MergeKt$flatMapLatest$1\n+ 2 DesktopDownloadRepository.kt\ncom/darkdeveloper/kawaiianimes/data/repository/DesktopDownloadRepository\n+ 3 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 4 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n+ 5 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt\n*L\n1#1,214:1\n156#2,2:215\n159#2:222\n49#3:217\n51#3:221\n45#4:218\n49#4:220\n105#5:219\n*S KotlinDebug\n*F\n+ 1 DesktopDownloadRepository.kt\ncom/darkdeveloper/kawaiianimes/data/repository/DesktopDownloadRepository\n*L\n157#1:217\n157#1:221\n157#1:218\n157#1:220\n157#1:219\n*E\n"})
public final class DesktopDownloadRepository$getDownloadsByAnime$$inlined$flatMapLatest$1 extends SuspendLambda implements Function3<FlowCollector<? super List<? extends DownloadedEpisode>>, Integer, Continuation<? super Unit>, Object> {
    private Object L$2;
    private int label;
    private /* synthetic */ Object L$0;
    private /* synthetic */ Object L$1;
    private /* synthetic */ DesktopDownloadRepository this$0;
    private /* synthetic */ int $animeId$inlined;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DesktopDownloadRepository$getDownloadsByAnime$$inlined$flatMapLatest$1(Continuation $completion, DesktopDownloadRepository desktopDownloadRepository, int i) {
        super(3, $completion);
        this.this$0 = desktopDownloadRepository;
        this.$animeId$inlined = i;
    }

    private Object invoke(FlowCollector<? super List<? extends DownloadedEpisode>> flowCollector, Integer num, Continuation<? super Unit> continuation) {
        DesktopDownloadRepository$getDownloadsByAnime$$inlined$flatMapLatest$1 desktopDownloadRepository$getDownloadsByAnime$$inlined$flatMapLatest$1 = new DesktopDownloadRepository$getDownloadsByAnime$$inlined$flatMapLatest$1(continuation, this.this$0, this.$animeId$inlined);
        desktopDownloadRepository$getDownloadsByAnime$$inlined$flatMapLatest$1.L$0 = flowCollector;
        desktopDownloadRepository$getDownloadsByAnime$$inlined$flatMapLatest$1.L$1 = num;
        return desktopDownloadRepository$getDownloadsByAnime$$inlined$flatMapLatest$1.invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object $result) {
        DesktopDownloadRepository$getDownloadsByAnime$lambda$0$$inlined$map$1 desktopDownloadRepository$getDownloadsByAnime$lambda$0$$inlined$map$1;
        FlowCollector $this$transformLatest = (FlowCollector) this.L$0;
        Object it = this.L$1;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                int ownerUserId = ((Number) it).intValue();
                if (ownerUserId <= 0) {
                    desktopDownloadRepository$getDownloadsByAnime$lambda$0$$inlined$map$1 = FlowKt.flowOf(CollectionsKt.emptyList());
                } else {
                    Flow $this$unsafeTransform$iv$iv = FlowQuery.mapToList(FlowQuery.toFlow(this.this$0.queries.selectByAnime(this.$animeId$inlined, ownerUserId)), Dispatchers.getIO());
                    desktopDownloadRepository$getDownloadsByAnime$lambda$0$$inlined$map$1 = new DesktopDownloadRepository$getDownloadsByAnime$lambda$0$$inlined$map$1($this$unsafeTransform$iv$iv);
                }
                this.L$0 = SpillingKt.nullOutSpilledVariable($this$transformLatest);
                this.L$1 = SpillingKt.nullOutSpilledVariable(it);
                this.label = 1;
                if (FlowKt.emitAll($this$transformLatest, desktopDownloadRepository$getDownloadsByAnime$lambda$0$$inlined$map$1, (Continuation) this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                ResultKt.throwOnFailure($result);
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Unit.INSTANCE;
    }

    public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
        DesktopDownloadRepository$getDownloadsByAnime$$inlined$flatMapLatest$1 desktopDownloadRepository$getDownloadsByAnime$$inlined$flatMapLatest$1 = new DesktopDownloadRepository$getDownloadsByAnime$$inlined$flatMapLatest$1((Continuation) p3, this.this$0, this.$animeId$inlined);
        desktopDownloadRepository$getDownloadsByAnime$$inlined$flatMapLatest$1.L$0 = (FlowCollector) p1;
        desktopDownloadRepository$getDownloadsByAnime$$inlined$flatMapLatest$1.L$1 = p2;
        return desktopDownloadRepository$getDownloadsByAnime$$inlined$flatMapLatest$1.invokeSuspend(Unit.INSTANCE);
    }
}
