package com.darkdeveloper.kawaiianimes.ui.home;

import androidx.compose.foundation.lazy.LazyListState;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: HomeCarouselSection.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/home/HomeCarouselSectionKt$DesktopCarouselSection$scrollByPage$1$1$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
@DebugMetadata(f = "HomeCarouselSection.kt", l = {93}, nl = {94}, i = {0}, s = {"I$0"}, n = {"target"}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.home.HomeCarouselSectionKt$DesktopCarouselSection$scrollByPage$1$1$1", v = 2)
final class HomeCarouselSectionKt$DesktopCarouselSection$scrollByPage$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    private int I$0;
    private int label;
    private /* synthetic */ int $direction;
    private /* synthetic */ LazyListState $listState;
    private /* synthetic */ List<T> $items;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    HomeCarouselSectionKt$DesktopCarouselSection$scrollByPage$1$1$1(int $direction, LazyListState $listState, List<? extends T> list, Continuation<? super HomeCarouselSectionKt$DesktopCarouselSection$scrollByPage$1$1$1> continuation) {
        super(2, continuation);
        this.$direction = $direction;
        this.$listState = $listState;
        this.$items = list;
    }

    public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
        return new HomeCarouselSectionKt$DesktopCarouselSection$scrollByPage$1$1$1(this.$direction, this.$listState, this.$items, continuation);
    }

    private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
        return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object $result) {
        int iCoerceAtMost;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                if (this.$direction < 0) {
                    iCoerceAtMost = RangesKt.coerceAtLeast(this.$listState.getFirstVisibleItemIndex() - 4, 0);
                } else {
                    iCoerceAtMost = RangesKt.coerceAtMost(this.$listState.getFirstVisibleItemIndex() + 4, this.$items.size() - 1);
                }
                int target = iCoerceAtMost;
                this.I$0 = target;
                this.label = 1;
                if (LazyListState.animateScrollToItem$default(this.$listState, target, 0, (Continuation) this, 2, (Object) null) == coroutine_suspended) {
                    return coroutine_suspended;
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
