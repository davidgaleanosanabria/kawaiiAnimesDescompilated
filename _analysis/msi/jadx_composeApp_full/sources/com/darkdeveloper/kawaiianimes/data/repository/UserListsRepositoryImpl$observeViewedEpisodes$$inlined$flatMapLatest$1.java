package com.darkdeveloper.kawaiianimes.data.repository;

import app.cash.sqldelight.coroutines.FlowQuery;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: compiled from: Merge.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/repository/UserListsRepositoryImpl$observeViewedEpisodes$$inlined$flatMapLatest$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 48, d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0003*\b\u0012\u0004\u0012\u0002H\u00020\u00042\u0006\u0010\u0005\u001a\u0002H\u0003H\n¨\u0006\u0006"}, d2 = {"<anonymous>", "", "R", "T", "Lkotlinx/coroutines/flow/FlowCollector;", "it", "kotlinx/coroutines/flow/FlowKt__MergeKt$flatMapLatest$1"})
@DebugMetadata(f = "UserListsRepositoryImpl.kt", l = {189}, nl = {-1}, i = {0, 0}, s = {"L$0", "L$1"}, n = {"$this$transformLatest", "it"}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.data.repository.UserListsRepositoryImpl$observeViewedEpisodes$$inlined$flatMapLatest$1", v = 2)
@SourceDebugExtension({"SMAP\nMerge.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Merge.kt\nkotlinx/coroutines/flow/FlowKt__MergeKt$flatMapLatest$1\n+ 2 UserListsRepositoryImpl.kt\ncom/darkdeveloper/kawaiianimes/data/repository/UserListsRepositoryImpl\n*L\n1#1,214:1\n1148#2,3:215\n*E\n"})
public final class UserListsRepositoryImpl$observeViewedEpisodes$$inlined$flatMapLatest$1 extends SuspendLambda implements Function3<FlowCollector<? super List<? extends Integer>>, Integer, Continuation<? super Unit>, Object> {
    private Object L$2;
    private int label;
    private /* synthetic */ Object L$0;
    private /* synthetic */ Object L$1;
    private /* synthetic */ UserListsRepositoryImpl this$0;
    private /* synthetic */ int $animeId$inlined;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UserListsRepositoryImpl$observeViewedEpisodes$$inlined$flatMapLatest$1(Continuation $completion, UserListsRepositoryImpl userListsRepositoryImpl, int i) {
        super(3, $completion);
        this.this$0 = userListsRepositoryImpl;
        this.$animeId$inlined = i;
    }

    private Object invoke(FlowCollector<? super List<? extends Integer>> flowCollector, Integer num, Continuation<? super Unit> continuation) {
        UserListsRepositoryImpl$observeViewedEpisodes$$inlined$flatMapLatest$1 userListsRepositoryImpl$observeViewedEpisodes$$inlined$flatMapLatest$1 = new UserListsRepositoryImpl$observeViewedEpisodes$$inlined$flatMapLatest$1(continuation, this.this$0, this.$animeId$inlined);
        userListsRepositoryImpl$observeViewedEpisodes$$inlined$flatMapLatest$1.L$0 = flowCollector;
        userListsRepositoryImpl$observeViewedEpisodes$$inlined$flatMapLatest$1.L$1 = num;
        return userListsRepositoryImpl$observeViewedEpisodes$$inlined$flatMapLatest$1.invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object $result) {
        FlowCollector $this$transformLatest = (FlowCollector) this.L$0;
        Object it = this.L$1;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                int uid = ((Number) it).intValue();
                this.L$0 = SpillingKt.nullOutSpilledVariable($this$transformLatest);
                this.L$1 = SpillingKt.nullOutSpilledVariable(it);
                this.label = 1;
                if (FlowKt.emitAll($this$transformLatest, FlowQuery.mapToList(FlowQuery.toFlow(this.this$0.getQueries().selectViewedEpisodeIds(this.$animeId$inlined, uid)), Dispatchers.getIO()), (Continuation) this) == coroutine_suspended) {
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
        UserListsRepositoryImpl$observeViewedEpisodes$$inlined$flatMapLatest$1 userListsRepositoryImpl$observeViewedEpisodes$$inlined$flatMapLatest$1 = new UserListsRepositoryImpl$observeViewedEpisodes$$inlined$flatMapLatest$1((Continuation) p3, this.this$0, this.$animeId$inlined);
        userListsRepositoryImpl$observeViewedEpisodes$$inlined$flatMapLatest$1.L$0 = (FlowCollector) p1;
        userListsRepositoryImpl$observeViewedEpisodes$$inlined$flatMapLatest$1.L$1 = p2;
        return userListsRepositoryImpl$observeViewedEpisodes$$inlined$flatMapLatest$1.invokeSuspend(Unit.INSTANCE);
    }
}
