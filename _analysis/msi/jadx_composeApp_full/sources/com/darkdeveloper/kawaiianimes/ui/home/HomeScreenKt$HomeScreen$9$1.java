package com.darkdeveloper.kawaiianimes.ui.home;

import androidx.compose.runtime.MutableState;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: HomeScreen.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/home/HomeScreenKt$HomeScreen$9$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
@DebugMetadata(f = "HomeScreen.kt", l = {}, nl = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.home.HomeScreenKt$HomeScreen$9$1", v = 2)
final class HomeScreenKt$HomeScreen$9$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    private int label;
    private /* synthetic */ MutableState<Boolean> $scrollRestored;
    private /* synthetic */ List<String> $sectionOrder;
    private /* synthetic */ MutableState<String> $activeSectionId$delegate;
    private /* synthetic */ MutableState<Boolean> $keyboardMode$delegate;
    private /* synthetic */ MutableState<Pair<Integer, Integer>> $scrollRequest$delegate;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    HomeScreenKt$HomeScreen$9$1(MutableState<Boolean> mutableState, List<String> list, MutableState<String> mutableState2, MutableState<Boolean> mutableState3, MutableState<Pair<Integer, Integer>> mutableState4, Continuation<? super HomeScreenKt$HomeScreen$9$1> continuation) {
        super(2, continuation);
        this.$scrollRestored = mutableState;
        this.$sectionOrder = list;
        this.$activeSectionId$delegate = mutableState2;
        this.$keyboardMode$delegate = mutableState3;
        this.$scrollRequest$delegate = mutableState4;
    }

    public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
        return new HomeScreenKt$HomeScreen$9$1(this.$scrollRestored, this.$sectionOrder, this.$activeSectionId$delegate, this.$keyboardMode$delegate, this.$scrollRequest$delegate, continuation);
    }

    private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
        return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object $result) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        ResultKt.throwOnFailure($result);
        if (((Boolean) this.$scrollRestored.getValue()).booleanValue() || this.$sectionOrder.size() < 2) {
            return Unit.INSTANCE;
        }
        this.$scrollRestored.setValue(Boxing.boxBoolean(true));
        int slot = this.$sectionOrder.indexOf(HomeScreenKt.HomeScreen$lambda$18(this.$activeSectionId$delegate));
        if (HomeScreenKt.HomeScreen$lambda$15(this.$keyboardMode$delegate) && slot > 0) {
            this.$scrollRequest$delegate.setValue(TuplesKt.to(Boxing.boxInt(slot), Boxing.boxInt(1)));
        }
        return Unit.INSTANCE;
    }

    public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
        return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
    }
}
