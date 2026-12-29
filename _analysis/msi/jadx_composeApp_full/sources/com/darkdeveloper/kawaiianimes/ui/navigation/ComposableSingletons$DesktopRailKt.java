package com.darkdeveloper.kawaiianimes.ui.navigation;

import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.internal.FunctionKeyMeta;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DesktopRail.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/navigation/ComposableSingletons$DesktopRailKt.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 48)
public final class ComposableSingletons$DesktopRailKt {
    public static final ComposableSingletons$DesktopRailKt INSTANCE = new ComposableSingletons$DesktopRailKt();
    private static Function3<ColumnScope, Composer, Integer, Unit> lambda$1900807275 = ComposableLambdaKt.composableLambdaInstance(1900807275, false, (v0, v1, v2) -> {
        return lambda_1900807275$lambda$0(v0, v1, v2);
    });

    @FunctionKeyMeta(key = 1900807275, startOffset = 3015, endOffset = 3017)
    @Composable
    private static final Unit lambda_1900807275$lambda$0(ColumnScope columnScope, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter(columnScope, "<this>");
        if ($composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1900807275, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.navigation.ComposableSingletons$DesktopRailKt.lambda$1900807275.<anonymous> (DesktopRail.kt:66)");
            }
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
