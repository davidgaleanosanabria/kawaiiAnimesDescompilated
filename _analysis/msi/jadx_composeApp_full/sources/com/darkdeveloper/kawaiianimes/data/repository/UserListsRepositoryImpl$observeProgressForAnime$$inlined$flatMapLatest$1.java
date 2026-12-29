package com.darkdeveloper.kawaiianimes.data.repository;

import app.cash.sqldelight.coroutines.FlowQuery;
import com.darkdeveloper.kawaiianimes.domain.model.WatchProgress;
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
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: compiled from: Merge.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/repository/UserListsRepositoryImpl$observeProgressForAnime$$inlined$flatMapLatest$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 48, d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0003*\b\u0012\u0004\u0012\u0002H\u00020\u00042\u0006\u0010\u0005\u001a\u0002H\u0003H\n¨\u0006\u0006"}, d2 = {"<anonymous>", "", "R", "T", "Lkotlinx/coroutines/flow/FlowCollector;", "it", "kotlinx/coroutines/flow/FlowKt__MergeKt$flatMapLatest$1"})
@DebugMetadata(f = "UserListsRepositoryImpl.kt", l = {189}, nl = {-1}, i = {0, 0}, s = {"L$0", "L$1"}, n = {"$this$transformLatest", "it"}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.data.repository.UserListsRepositoryImpl$observeProgressForAnime$$inlined$flatMapLatest$1", v = 2)
@SourceDebugExtension({"SMAP\nMerge.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Merge.kt\nkotlinx/coroutines/flow/FlowKt__MergeKt$flatMapLatest$1\n+ 2 UserListsRepositoryImpl.kt\ncom/darkdeveloper/kawaiianimes/data/repository/UserListsRepositoryImpl\n+ 3 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 4 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n+ 5 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt\n*L\n1#1,214:1\n1010#2,3:215\n1026#2:223\n49#3:218\n51#3:222\n45#4:219\n49#4:221\n105#5:220\n*S KotlinDebug\n*F\n+ 1 UserListsRepositoryImpl.kt\ncom/darkdeveloper/kawaiianimes/data/repository/UserListsRepositoryImpl\n*L\n1012#1:218\n1012#1:222\n1012#1:219\n1012#1:221\n1012#1:220\n*E\n"})
public final class UserListsRepositoryImpl$observeProgressForAnime$$inlined$flatMapLatest$1 extends SuspendLambda implements Function3<FlowCollector<? super WatchProgress>, Integer, Continuation<? super Unit>, Object> {
    private Object L$2;
    private int label;
    private /* synthetic */ Object L$0;
    private /* synthetic */ Object L$1;
    private /* synthetic */ UserListsRepositoryImpl this$0;
    private /* synthetic */ int $animeId$inlined;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UserListsRepositoryImpl$observeProgressForAnime$$inlined$flatMapLatest$1(Continuation $completion, UserListsRepositoryImpl userListsRepositoryImpl, int i) {
        super(3, $completion);
        this.this$0 = userListsRepositoryImpl;
        this.$animeId$inlined = i;
    }

    private Object invoke(FlowCollector<? super WatchProgress> flowCollector, Integer num, Continuation<? super Unit> continuation) {
        UserListsRepositoryImpl$observeProgressForAnime$$inlined$flatMapLatest$1 userListsRepositoryImpl$observeProgressForAnime$$inlined$flatMapLatest$1 = new UserListsRepositoryImpl$observeProgressForAnime$$inlined$flatMapLatest$1(continuation, this.this$0, this.$animeId$inlined);
        userListsRepositoryImpl$observeProgressForAnime$$inlined$flatMapLatest$1.L$0 = flowCollector;
        userListsRepositoryImpl$observeProgressForAnime$$inlined$flatMapLatest$1.L$1 = num;
        return userListsRepositoryImpl$observeProgressForAnime$$inlined$flatMapLatest$1.invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object $result) {
        FlowCollector $this$transformLatest = (FlowCollector) this.L$0;
        Object it = this.L$1;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                int uid = ((Number) it).intValue();
                Flow $this$unsafeTransform$iv$iv = FlowQuery.toFlow(this.this$0.getQueries().selectProgressByAnime(this.$animeId$inlined, uid));
                this.L$0 = SpillingKt.nullOutSpilledVariable($this$transformLatest);
                this.L$1 = SpillingKt.nullOutSpilledVariable(it);
                this.label = 1;
                if (FlowKt.emitAll($this$transformLatest, new UserListsRepositoryImpl$observeProgressForAnime$lambda$0$$inlined$map$1($this$unsafeTransform$iv$iv), (Continuation) this) == coroutine_suspended) {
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
        UserListsRepositoryImpl$observeProgressForAnime$$inlined$flatMapLatest$1 userListsRepositoryImpl$observeProgressForAnime$$inlined$flatMapLatest$1 = new UserListsRepositoryImpl$observeProgressForAnime$$inlined$flatMapLatest$1((Continuation) p3, this.this$0, this.$animeId$inlined);
        userListsRepositoryImpl$observeProgressForAnime$$inlined$flatMapLatest$1.L$0 = (FlowCollector) p1;
        userListsRepositoryImpl$observeProgressForAnime$$inlined$flatMapLatest$1.L$1 = p2;
        return userListsRepositoryImpl$observeProgressForAnime$$inlined$flatMapLatest$1.invokeSuspend(Unit.INSTANCE);
    }
}
