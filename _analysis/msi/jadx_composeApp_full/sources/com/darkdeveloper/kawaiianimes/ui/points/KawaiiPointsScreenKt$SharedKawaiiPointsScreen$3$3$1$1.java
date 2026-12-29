package com.darkdeveloper.kawaiianimes.ui.points;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: KawaiiPointsScreen.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/points/KawaiiPointsScreenKt$SharedKawaiiPointsScreen$3$3$1$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
final /* synthetic */ class KawaiiPointsScreenKt$SharedKawaiiPointsScreen$3$3$1$1 extends FunctionReferenceImpl implements Function0<Unit> {
    KawaiiPointsScreenKt$SharedKawaiiPointsScreen$3$3$1$1(PointsViewModel pointsViewModel) {
        super(0, pointsViewModel, PointsViewModel.class, "dismissAdProblem", "dismissAdProblem()V", 0);
    }

    private void invoke() {
        ((PointsViewModel) ((CallableReference) this).receiver).dismissAdProblem();
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final /* bridge */ /* synthetic */ Object m1579invoke() {
        ((PointsViewModel) ((CallableReference) this).receiver).dismissAdProblem();
        return Unit.INSTANCE;
    }
}
