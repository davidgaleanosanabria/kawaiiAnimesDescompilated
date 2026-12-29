package com.darkdeveloper.kawaiianimes.ui.points;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: DesktopPointsScreen.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/points/DesktopPointsScreenKt$DesktopPointsScreen$4$2$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
final /* synthetic */ class DesktopPointsScreenKt$DesktopPointsScreen$4$2$1 extends FunctionReferenceImpl implements Function0<Unit> {
    DesktopPointsScreenKt$DesktopPointsScreen$4$2$1(PointsViewModel pointsViewModel) {
        super(0, pointsViewModel, PointsViewModel.class, "clearMessage", "clearMessage()V", 0);
    }

    private void invoke() {
        ((PointsViewModel) ((CallableReference) this).receiver).clearMessage();
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final /* bridge */ /* synthetic */ Object m1574invoke() {
        ((PointsViewModel) ((CallableReference) this).receiver).clearMessage();
        return Unit.INSTANCE;
    }
}
