package com.darkdeveloper.kawaiianimes.ui.navigation;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.navigation.ComposableSingletons$AppNavigationGraphKt$lambda$-335410929$1$2$1, reason: invalid class name */
/* JADX INFO: compiled from: AppNavigationGraph.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/navigation/ComposableSingletons$AppNavigationGraphKt$lambda$-335410929$1$2$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
final /* synthetic */ class ComposableSingletons$AppNavigationGraphKt$lambda$335410929$1$2$1 extends FunctionReferenceImpl implements Function1<Integer, Unit> {
    ComposableSingletons$AppNavigationGraphKt$lambda$335410929$1$2$1(AppNavigator appNavigator) {
        super(1, appNavigator, AppNavigator.class, "navigateToAnime", "navigateToAnime(I)V", 0);
    }

    private void invoke(int p0) {
        ((AppNavigator) ((CallableReference) this).receiver).navigateToAnime(p0);
    }

    public final /* bridge */ /* synthetic */ Object invoke(Object p1) {
        ((AppNavigator) ((CallableReference) this).receiver).navigateToAnime(((Number) p1).intValue());
        return Unit.INSTANCE;
    }
}
