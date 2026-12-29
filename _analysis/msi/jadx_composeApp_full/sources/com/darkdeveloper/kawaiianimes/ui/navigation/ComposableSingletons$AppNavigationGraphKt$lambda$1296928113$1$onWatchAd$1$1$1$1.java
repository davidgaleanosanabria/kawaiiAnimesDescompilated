package com.darkdeveloper.kawaiianimes.ui.navigation;

import com.darkdeveloper.kawaiianimes.data.ads.AdLoadStage;
import com.darkdeveloper.kawaiianimes.ui.points.PointsViewModel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AppNavigationGraph.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/navigation/ComposableSingletons$AppNavigationGraphKt$lambda$1296928113$1$onWatchAd$1$1$1$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
final /* synthetic */ class ComposableSingletons$AppNavigationGraphKt$lambda$1296928113$1$onWatchAd$1$1$1$1 extends FunctionReferenceImpl implements Function1<AdLoadStage, Unit> {
    ComposableSingletons$AppNavigationGraphKt$lambda$1296928113$1$onWatchAd$1$1$1$1(PointsViewModel pointsViewModel) {
        super(1, pointsViewModel, PointsViewModel.class, "onAdLoadStageChanged", "onAdLoadStageChanged(Lcom/darkdeveloper/kawaiianimes/data/ads/AdLoadStage;)V", 0);
    }

    private void invoke(AdLoadStage p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        ((PointsViewModel) ((CallableReference) this).receiver).onAdLoadStageChanged(p0);
    }

    public final /* bridge */ /* synthetic */ Object invoke(Object p1) {
        AdLoadStage adLoadStage = (AdLoadStage) p1;
        Intrinsics.checkNotNullParameter(adLoadStage, "p0");
        ((PointsViewModel) ((CallableReference) this).receiver).onAdLoadStageChanged(adLoadStage);
        return Unit.INSTANCE;
    }
}
