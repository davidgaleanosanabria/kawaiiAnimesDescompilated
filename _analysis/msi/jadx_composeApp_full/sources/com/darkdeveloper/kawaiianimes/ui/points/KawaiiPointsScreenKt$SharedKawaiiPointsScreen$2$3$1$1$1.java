package com.darkdeveloper.kawaiianimes.ui.points;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: KawaiiPointsScreen.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/points/KawaiiPointsScreenKt$SharedKawaiiPointsScreen$2$3$1$1$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
final /* synthetic */ class KawaiiPointsScreenKt$SharedKawaiiPointsScreen$2$3$1$1$1 extends FunctionReferenceImpl implements Function0<Unit> {
    KawaiiPointsScreenKt$SharedKawaiiPointsScreen$2$3$1$1$1(PointsViewModel pointsViewModel) {
        super(0, pointsViewModel, PointsViewModel.class, "refreshPoints", "refreshPoints()V", 0);
    }

    private void invoke() {
        ((PointsViewModel) ((CallableReference) this).receiver).refreshPoints();
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final /* bridge */ /* synthetic */ Object m1577invoke() {
        ((PointsViewModel) ((CallableReference) this).receiver).refreshPoints();
        return Unit.INSTANCE;
    }
}
