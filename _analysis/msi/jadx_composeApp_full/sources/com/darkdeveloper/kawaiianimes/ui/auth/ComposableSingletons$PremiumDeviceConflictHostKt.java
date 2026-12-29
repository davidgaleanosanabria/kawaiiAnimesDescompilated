package com.darkdeveloper.kawaiianimes.ui.auth;

import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.text.TextAutoSize;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.internal.FunctionKeyMeta;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PremiumDeviceConflictHost.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/auth/ComposableSingletons$PremiumDeviceConflictHostKt.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 48)
public final class ComposableSingletons$PremiumDeviceConflictHostKt {
    public static final ComposableSingletons$PremiumDeviceConflictHostKt INSTANCE = new ComposableSingletons$PremiumDeviceConflictHostKt();

    /* JADX INFO: renamed from: lambda$-2132875646, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f16lambda$2132875646 = ComposableLambdaKt.composableLambdaInstance(-2132875646, false, (v0, v1, v2) -> {
        return lambda__2132875646$lambda$0(v0, v1, v2);
    });

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -2132875646, startOffset = 4913, endOffset = 4950)
    @Composable
    private static final Unit lambda__2132875646$lambda$0(RowScope $this$OutlinedButton, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$OutlinedButton, "$this$OutlinedButton");
        if ($composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2132875646, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.auth.ComposableSingletons$PremiumDeviceConflictHostKt.lambda$-2132875646.<anonymous> (PremiumDeviceConflictHost.kt:108)");
            }
            TextKt.Text-Nvy7gAk("Cerrar las demás sesiones", (Modifier) null, 0L, (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 6, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
