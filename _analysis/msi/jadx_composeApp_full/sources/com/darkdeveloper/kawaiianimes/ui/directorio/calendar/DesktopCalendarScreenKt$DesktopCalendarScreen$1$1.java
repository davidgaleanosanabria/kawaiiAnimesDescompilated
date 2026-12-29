package com.darkdeveloper.kawaiianimes.ui.directorio.calendar;

import androidx.compose.runtime.MutableState;
import java.time.LocalDate;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: DesktopCalendarScreen.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/directorio/calendar/DesktopCalendarScreenKt$DesktopCalendarScreen$1$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
@DebugMetadata(f = "DesktopCalendarScreen.kt", l = {}, nl = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.directorio.calendar.DesktopCalendarScreenKt$DesktopCalendarScreen$1$1", v = 2)
final class DesktopCalendarScreenKt$DesktopCalendarScreen$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    private int label;
    private /* synthetic */ LocalDate $today;
    private /* synthetic */ MutableState<LocalDate> $previousToday$delegate;
    private /* synthetic */ MutableState<Integer> $day$delegate;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DesktopCalendarScreenKt$DesktopCalendarScreen$1$1(LocalDate $today, MutableState<LocalDate> mutableState, MutableState<Integer> mutableState2, Continuation<? super DesktopCalendarScreenKt$DesktopCalendarScreen$1$1> continuation) {
        super(2, continuation);
        this.$today = $today;
        this.$previousToday$delegate = mutableState;
        this.$day$delegate = mutableState2;
    }

    public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
        return new DesktopCalendarScreenKt$DesktopCalendarScreen$1$1(this.$today, this.$previousToday$delegate, this.$day$delegate, continuation);
    }

    private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
        return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object $result) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        ResultKt.throwOnFailure($result);
        if (!Intrinsics.areEqual(this.$today, DesktopCalendarScreenKt.access$DesktopCalendarScreen$lambda$4(this.$previousToday$delegate)) && DesktopCalendarScreenKt.DesktopCalendarScreen$lambda$8(this.$day$delegate) == DesktopCalendarScreenKt.access$DesktopCalendarScreen$lambda$4(this.$previousToday$delegate).getDayOfWeek().getValue()) {
            DesktopCalendarScreenKt.DesktopCalendarScreen$lambda$9(this.$day$delegate, this.$today.getDayOfWeek().getValue());
        }
        this.$previousToday$delegate.setValue(this.$today);
        return Unit.INSTANCE;
    }

    public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
        return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
    }
}
