package com.darkdeveloper.kawaiianimes.ui.home;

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

/* JADX INFO: compiled from: DesktopHeroBanner.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/home/DesktopHeroBannerKt$DesktopHeroBanner$6$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
@DebugMetadata(f = "DesktopHeroBanner.kt", l = {}, nl = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.home.DesktopHeroBannerKt$DesktopHeroBanner$6$1", v = 2)
final class DesktopHeroBannerKt$DesktopHeroBanner$6$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    private int label;
    private /* synthetic */ boolean $active;
    private /* synthetic */ Function2<Function1<? super Integer, Unit>, Function0<Unit>, Unit> $onActivate;
    private /* synthetic */ Function1<Integer, Unit> $move;
    private /* synthetic */ Function0<Unit> $enter;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    DesktopHeroBannerKt$DesktopHeroBanner$6$1(boolean $active, Function2<? super Function1<? super Integer, Unit>, ? super Function0<Unit>, Unit> function2, Function1<? super Integer, Unit> function1, Function0<Unit> function0, Continuation<? super DesktopHeroBannerKt$DesktopHeroBanner$6$1> continuation) {
        super(2, continuation);
        this.$active = $active;
        this.$onActivate = function2;
        this.$move = function1;
        this.$enter = function0;
    }

    public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
        return new DesktopHeroBannerKt$DesktopHeroBanner$6$1(this.$active, this.$onActivate, this.$move, this.$enter, continuation);
    }

    private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
        return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object $result) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        ResultKt.throwOnFailure($result);
        if (this.$active) {
            this.$onActivate.invoke(this.$move, this.$enter);
        }
        return Unit.INSTANCE;
    }

    public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
        return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
    }
}
