package com.darkdeveloper.kawaiianimes.ui.home;

import androidx.compose.foundation.lazy.LazyListState;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: HomeCarouselSection.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/home/HomeCarouselSectionKt$DesktopCarouselSection$3$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
@DebugMetadata(f = "HomeCarouselSection.kt", l = {111}, nl = {112}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.home.HomeCarouselSectionKt$DesktopCarouselSection$3$1", v = 2)
final class HomeCarouselSectionKt$DesktopCarouselSection$3$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    private int label;
    private /* synthetic */ SectionFocus $focus;
    private /* synthetic */ LazyListState $listState;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    HomeCarouselSectionKt$DesktopCarouselSection$3$1(SectionFocus $focus, LazyListState $listState, Continuation<? super HomeCarouselSectionKt$DesktopCarouselSection$3$1> continuation) {
        super(2, continuation);
        this.$focus = $focus;
        this.$listState = $listState;
    }

    public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
        return new HomeCarouselSectionKt$DesktopCarouselSection$3$1(this.$focus, this.$listState, continuation);
    }

    private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
        return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object $result) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                Pair<Integer, Integer> scrollRequest = this.$focus.getScrollRequest();
                boolean z = scrollRequest != null && ((Number) scrollRequest.getFirst()).intValue() == this.$focus.getSlot();
                if (z) {
                    this.label = 1;
                    if (LazyListState.animateScrollToItem$default(this.$listState, 0, 0, (Continuation) this, 2, (Object) null) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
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

    public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
        return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
    }
}
