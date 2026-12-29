package com.darkdeveloper.kawaiianimes.ui.home;

import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.runtime.MutableState;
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

/* JADX INFO: compiled from: HomeScreen.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/home/HomeScreenKt$HomeScreen$11$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
@DebugMetadata(f = "HomeScreen.kt", l = {165}, nl = {166}, i = {0}, s = {"I$0"}, n = {"slot"}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.home.HomeScreenKt$HomeScreen$11$1", v = 2)
final class HomeScreenKt$HomeScreen$11$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    private int I$0;
    private int label;
    private /* synthetic */ LazyListState $listState;
    private /* synthetic */ int $heroSlot;
    private /* synthetic */ MutableState<Pair<Integer, Integer>> $scrollRequest$delegate;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    HomeScreenKt$HomeScreen$11$1(LazyListState $listState, int $heroSlot, MutableState<Pair<Integer, Integer>> mutableState, Continuation<? super HomeScreenKt$HomeScreen$11$1> continuation) {
        super(2, continuation);
        this.$listState = $listState;
        this.$heroSlot = $heroSlot;
        this.$scrollRequest$delegate = mutableState;
    }

    public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
        return new HomeScreenKt$HomeScreen$11$1(this.$listState, this.$heroSlot, this.$scrollRequest$delegate, continuation);
    }

    private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
        return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object $result) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                Pair pairHomeScreen$lambda$21 = HomeScreenKt.HomeScreen$lambda$21(this.$scrollRequest$delegate);
                if (pairHomeScreen$lambda$21 == null) {
                    return Unit.INSTANCE;
                }
                int slot = ((Number) pairHomeScreen$lambda$21.component1()).intValue();
                LazyListState lazyListState = this.$listState;
                int i = slot == this.$heroSlot ? 0 : slot + 1;
                this.I$0 = slot;
                this.label = 1;
                if (LazyListState.animateScrollToItem$default(lazyListState, i, 0, (Continuation) this, 2, (Object) null) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                int i2 = this.I$0;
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
