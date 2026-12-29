package com.darkdeveloper.kawaiianimes.ui.auth;

import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.internal.FunctionKeyMeta;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DesktopRecoveryScreen.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/auth/ComposableSingletons$DesktopRecoveryScreenKt.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 48)
public final class ComposableSingletons$DesktopRecoveryScreenKt {
    public static final ComposableSingletons$DesktopRecoveryScreenKt INSTANCE = new ComposableSingletons$DesktopRecoveryScreenKt();
    private static Function3<ColumnScope, Composer, Integer, Unit> lambda$1450749457 = ComposableLambdaKt.composableLambdaInstance(1450749457, false, (v0, v1, v2) -> {
        return lambda_1450749457$lambda$0(v0, v1, v2);
    });

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 1450749457, startOffset = 4540, endOffset = 4542)
    @Composable
    private static final Unit lambda_1450749457$lambda$0(ColumnScope $this$AuthShell, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$AuthShell, "$this$AuthShell");
        if ($composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1450749457, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.auth.ComposableSingletons$DesktopRecoveryScreenKt.lambda$1450749457.<anonymous> (DesktopRecoveryScreen.kt:105)");
            }
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
