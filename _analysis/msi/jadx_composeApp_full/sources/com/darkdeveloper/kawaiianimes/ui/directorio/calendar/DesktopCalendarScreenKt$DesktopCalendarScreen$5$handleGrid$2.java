package com.darkdeveloper.kawaiianimes.ui.directorio.calendar;

import androidx.compose.runtime.MutableState;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DesktopCalendarScreen.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/directorio/calendar/DesktopCalendarScreenKt$DesktopCalendarScreen$5$handleGrid$2.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
final /* synthetic */ class DesktopCalendarScreenKt$DesktopCalendarScreen$5$handleGrid$2 extends FunctionReferenceImpl implements Function1<Integer, Unit> {
    private /* synthetic */ MutableState<Integer> $day$delegate;
    private /* synthetic */ MutableState<Integer> $focusedId$delegate;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DesktopCalendarScreenKt$DesktopCalendarScreen$5$handleGrid$2(MutableState<Integer> mutableState, MutableState<Integer> mutableState2) {
        super(1, Intrinsics.Kotlin.class, "selectDay", "DesktopCalendarScreen$lambda$22$selectDay(Landroidx/compose/runtime/MutableState;Landroidx/compose/runtime/MutableState;I)V", 0);
        this.$day$delegate = mutableState;
        this.$focusedId$delegate = mutableState2;
    }

    private void invoke(int p0) {
        DesktopCalendarScreenKt.DesktopCalendarScreen$lambda$22$selectDay(this.$day$delegate, this.$focusedId$delegate, p0);
    }

    public final /* bridge */ /* synthetic */ Object invoke(Object p1) {
        DesktopCalendarScreenKt.DesktopCalendarScreen$lambda$22$selectDay(this.$day$delegate, this.$focusedId$delegate, ((Number) p1).intValue());
        return Unit.INSTANCE;
    }
}
