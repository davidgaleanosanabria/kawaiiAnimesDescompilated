package com.darkdeveloper.kawaiianimes.ui.directorio.calendar;

import androidx.compose.runtime.MutableState;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: DesktopCalendarScreen.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/directorio/calendar/DesktopCalendarScreenKt$DesktopCalendarScreen$3$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
@DebugMetadata(f = "DesktopCalendarScreen.kt", l = {}, nl = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.directorio.calendar.DesktopCalendarScreenKt$DesktopCalendarScreen$3$1", v = 2)
final class DesktopCalendarScreenKt$DesktopCalendarScreen$3$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    private int label;
    private /* synthetic */ MutableState<Integer> $day$delegate;
    private /* synthetic */ MutableState<CalendarZone> $zone$delegate;
    private /* synthetic */ MutableState<Integer> $focusedId$delegate;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DesktopCalendarScreenKt$DesktopCalendarScreen$3$1(MutableState<Integer> mutableState, MutableState<CalendarZone> mutableState2, MutableState<Integer> mutableState3, Continuation<? super DesktopCalendarScreenKt$DesktopCalendarScreen$3$1> continuation) {
        super(2, continuation);
        this.$day$delegate = mutableState;
        this.$zone$delegate = mutableState2;
        this.$focusedId$delegate = mutableState3;
    }

    public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
        return new DesktopCalendarScreenKt$DesktopCalendarScreen$3$1(this.$day$delegate, this.$zone$delegate, this.$focusedId$delegate, continuation);
    }

    private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
        return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object $result) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        ResultKt.throwOnFailure($result);
        CalendarLogicKt.getDefaultCalendarMemory().put(DesktopCalendarScreenKt.DesktopCalendarScreen$lambda$8(this.$day$delegate), DesktopCalendarScreenKt.DesktopCalendarScreen$lambda$11(this.$zone$delegate), DesktopCalendarScreenKt.DesktopCalendarScreen$lambda$14(this.$focusedId$delegate));
        return Unit.INSTANCE;
    }

    public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
        return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
    }
}
