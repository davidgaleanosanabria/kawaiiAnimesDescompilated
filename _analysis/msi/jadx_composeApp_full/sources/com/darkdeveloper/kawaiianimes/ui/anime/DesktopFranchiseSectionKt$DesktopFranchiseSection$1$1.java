package com.darkdeveloper.kawaiianimes.ui.anime;

import androidx.compose.foundation.lazy.LazyListState;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: DesktopFranchiseSection.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/anime/DesktopFranchiseSectionKt$DesktopFranchiseSection$1$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
@DebugMetadata(f = "DesktopFranchiseSection.kt", l = {49}, nl = {49}, i = {0}, s = {"I$0"}, n = {"it"}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.anime.DesktopFranchiseSectionKt$DesktopFranchiseSection$1$1", v = 2)
@SourceDebugExtension({"SMAP\nDesktopFranchiseSection.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DesktopFranchiseSection.kt\ncom/darkdeveloper/kawaiianimes/ui/anime/DesktopFranchiseSectionKt$DesktopFranchiseSection$1$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,113:1\n1#2:114\n*E\n"})
final class DesktopFranchiseSectionKt$DesktopFranchiseSection$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    private int I$0;
    private int label;
    private /* synthetic */ Integer $focusedIndex;
    private /* synthetic */ LazyListState $listState;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DesktopFranchiseSectionKt$DesktopFranchiseSection$1$1(Integer $focusedIndex, LazyListState $listState, Continuation<? super DesktopFranchiseSectionKt$DesktopFranchiseSection$1$1> continuation) {
        super(2, continuation);
        this.$focusedIndex = $focusedIndex;
        this.$listState = $listState;
    }

    public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
        return new DesktopFranchiseSectionKt$DesktopFranchiseSection$1$1(this.$focusedIndex, this.$listState, continuation);
    }

    private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
        return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object $result) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                Object $result2 = this.$focusedIndex;
                if ($result2 != null) {
                    LazyListState lazyListState = this.$listState;
                    int it = ((Number) $result2).intValue();
                    int iCoerceAtLeast = RangesKt.coerceAtLeast(it - 1, 0);
                    this.I$0 = it;
                    this.label = 1;
                    if (LazyListState.animateScrollToItem$default(lazyListState, iCoerceAtLeast, 0, this, 2, (Object) null) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                break;
            case 1:
                int i = this.I$0;
                ResultKt.throwOnFailure($result);
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Unit.INSTANCE;
    }

    public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
        return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
    }
}
