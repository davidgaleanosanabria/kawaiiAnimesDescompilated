package com.darkdeveloper.kawaiianimes.ui.navigation;

import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.SnackbarData;
import androidx.compose.material3.SnackbarKt;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.internal.FunctionKeyMeta;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Shape;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AppNavigation.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/navigation/ComposableSingletons$AppNavigationKt.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 48)
public final class ComposableSingletons$AppNavigationKt {
    public static final ComposableSingletons$AppNavigationKt INSTANCE = new ComposableSingletons$AppNavigationKt();

    /* JADX INFO: renamed from: lambda$-1457465733, reason: not valid java name */
    private static Function3<SnackbarData, Composer, Integer, Unit> f62lambda$1457465733 = ComposableLambdaKt.composableLambdaInstance(-1457465733, false, (v0, v1, v2) -> {
        return lambda__1457465733$lambda$0(v0, v1, v2);
    });

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -1457465733, startOffset = 14427, endOffset = 14716)
    @Composable
    private static final Unit lambda__1457465733$lambda$0(SnackbarData data, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter(data, "data");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer.changed(data) ? 4 : 2;
        }
        if (!$composer.shouldExecute(($dirty & 19) != 18, $dirty & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1457465733, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.navigation.ComposableSingletons$AppNavigationKt.lambda$-1457465733.<anonymous> (AppNavigation.kt:277)");
            }
            SnackbarKt.Snackbar-sDKtq54(data, (Modifier) null, false, (Shape) null, MaterialTheme.INSTANCE.getColorScheme($composer, 6).getSurfaceContainerHigh-0d7_KjU(), MaterialTheme.INSTANCE.getColorScheme($composer, 6).getOnSurface-0d7_KjU(), 0L, 0L, 0L, $composer, 14 & $dirty, 462);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }
}
