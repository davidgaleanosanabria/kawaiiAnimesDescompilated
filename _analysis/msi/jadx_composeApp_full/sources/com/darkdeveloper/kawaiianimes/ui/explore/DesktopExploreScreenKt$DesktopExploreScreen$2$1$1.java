package com.darkdeveloper.kawaiianimes.ui.explore;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DesktopExploreScreen.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/explore/DesktopExploreScreenKt$DesktopExploreScreen$2$1$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
final /* synthetic */ class DesktopExploreScreenKt$DesktopExploreScreen$2$1$1 extends FunctionReferenceImpl implements Function1<ExploreCategory, Unit> {
    DesktopExploreScreenKt$DesktopExploreScreen$2$1$1(ExploreViewModel exploreViewModel) {
        super(1, exploreViewModel, ExploreViewModel.class, "selectCategory", "selectCategory(Lcom/darkdeveloper/kawaiianimes/ui/explore/ExploreCategory;)V", 0);
    }

    private void invoke(ExploreCategory p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        ((ExploreViewModel) ((CallableReference) this).receiver).selectCategory(p0);
    }

    public final /* bridge */ /* synthetic */ Object invoke(Object p1) {
        ExploreCategory exploreCategory = (ExploreCategory) p1;
        Intrinsics.checkNotNullParameter(exploreCategory, "p0");
        ((ExploreViewModel) ((CallableReference) this).receiver).selectCategory(exploreCategory);
        return Unit.INSTANCE;
    }
}
