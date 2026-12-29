package com.darkdeveloper.kawaiianimes.ui.home;

import androidx.compose.runtime.State;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: HomeCarouselSection.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/home/HomeCarouselSectionKt$DesktopCarouselSection$2$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
@DebugMetadata(f = "HomeCarouselSection.kt", l = {}, nl = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.home.HomeCarouselSectionKt$DesktopCarouselSection$2$1", v = 2)
final class HomeCarouselSectionKt$DesktopCarouselSection$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    private int label;
    private /* synthetic */ SectionFocus $focus;
    private /* synthetic */ Function1<Integer, Unit> $move;
    private /* synthetic */ Function0<Unit> $enter;
    private /* synthetic */ State<Integer> $indexState;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    HomeCarouselSectionKt$DesktopCarouselSection$2$1(SectionFocus $focus, Function1<? super Integer, Unit> function1, Function0<Unit> function0, State<Integer> state, Continuation<? super HomeCarouselSectionKt$DesktopCarouselSection$2$1> continuation) {
        super(2, continuation);
        this.$focus = $focus;
        this.$move = function1;
        this.$enter = function0;
        this.$indexState = state;
    }

    public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
        return new HomeCarouselSectionKt$DesktopCarouselSection$2$1(this.$focus, this.$move, this.$enter, this.$indexState, continuation);
    }

    private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
        return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object $result) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        ResultKt.throwOnFailure($result);
        if (this.$focus.getActive()) {
            Function1<SectionKeys, Unit> register = this.$focus.getRegister();
            Function1<Integer, Unit> function1 = this.$move;
            Function0<Unit> function0 = this.$enter;
            State<Integer> state = this.$indexState;
            register.invoke(new SectionKeys(function1, function0, () -> {
                return invokeSuspend$lambda$0(r5);
            }));
        }
        return Unit.INSTANCE;
    }

    private static final boolean invokeSuspend$lambda$0(State $indexState) {
        return ((Number) $indexState.getValue()).intValue() == 0;
    }

    public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
        return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
    }
}
