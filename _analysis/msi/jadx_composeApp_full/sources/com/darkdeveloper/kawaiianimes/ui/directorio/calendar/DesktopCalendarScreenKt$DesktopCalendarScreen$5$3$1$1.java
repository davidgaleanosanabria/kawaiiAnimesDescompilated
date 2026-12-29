package com.darkdeveloper.kawaiianimes.ui.directorio.calendar;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: DesktopCalendarScreen.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/directorio/calendar/DesktopCalendarScreenKt$DesktopCalendarScreen$5$3$1$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
final /* synthetic */ class DesktopCalendarScreenKt$DesktopCalendarScreen$5$3$1$1 extends FunctionReferenceImpl implements Function0<Unit> {
    DesktopCalendarScreenKt$DesktopCalendarScreen$5$3$1$1(CalendarViewModel calendarViewModel) {
        super(0, calendarViewModel, CalendarViewModel.class, "toggleOnlyFollowed", "toggleOnlyFollowed()V", 0);
    }

    private void invoke() {
        ((CalendarViewModel) ((CallableReference) this).receiver).toggleOnlyFollowed();
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final /* bridge */ /* synthetic */ Object m1057invoke() {
        ((CalendarViewModel) ((CallableReference) this).receiver).toggleOnlyFollowed();
        return Unit.INSTANCE;
    }
}
