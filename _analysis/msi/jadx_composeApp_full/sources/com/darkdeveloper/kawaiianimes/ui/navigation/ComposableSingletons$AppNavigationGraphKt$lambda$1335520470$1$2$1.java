package com.darkdeveloper.kawaiianimes.ui.navigation;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.navigation.ComposableSingletons$AppNavigationGraphKt$lambda$-1335520470$1$2$1, reason: invalid class name */
/* JADX INFO: compiled from: AppNavigationGraph.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/navigation/ComposableSingletons$AppNavigationGraphKt$lambda$-1335520470$1$2$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
final /* synthetic */ class ComposableSingletons$AppNavigationGraphKt$lambda$1335520470$1$2$1 extends FunctionReferenceImpl implements Function3<Integer, Integer, String, Unit> {
    ComposableSingletons$AppNavigationGraphKt$lambda$1335520470$1$2$1(AppNavigator appNavigator) {
        super(3, appNavigator, AppNavigator.class, "replacePlayerWithEpisode", "replacePlayerWithEpisode(IILjava/lang/String;)V", 0);
    }

    private void invoke(int p0, int p1, String p2) {
        Intrinsics.checkNotNullParameter(p2, "p2");
        ((AppNavigator) ((CallableReference) this).receiver).replacePlayerWithEpisode(p0, p1, p2);
    }

    public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
        int iIntValue = ((Number) p1).intValue();
        int iIntValue2 = ((Number) p2).intValue();
        String str = (String) p3;
        Intrinsics.checkNotNullParameter(str, "p2");
        ((AppNavigator) ((CallableReference) this).receiver).replacePlayerWithEpisode(iIntValue, iIntValue2, str);
        return Unit.INSTANCE;
    }
}
