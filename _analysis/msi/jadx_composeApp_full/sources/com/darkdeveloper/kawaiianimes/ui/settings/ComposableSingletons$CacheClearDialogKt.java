package com.darkdeveloper.kawaiianimes.ui.settings;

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

/* JADX INFO: compiled from: CacheClearDialog.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/settings/ComposableSingletons$CacheClearDialogKt.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 48)
public final class ComposableSingletons$CacheClearDialogKt {
    public static final ComposableSingletons$CacheClearDialogKt INSTANCE = new ComposableSingletons$CacheClearDialogKt();

    /* JADX INFO: renamed from: lambda$-646406644, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f110lambda$646406644 = ComposableLambdaKt.composableLambdaInstance(-646406644, false, (v0, v1, v2) -> {
        return lambda__646406644$lambda$0(v0, v1, v2);
    });

    /* JADX INFO: renamed from: lambda$-308119094, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f111lambda$308119094 = ComposableLambdaKt.composableLambdaInstance(-308119094, false, (v0, v1, v2) -> {
        return lambda__308119094$lambda$0(v0, v1, v2);
    });

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -646406644, startOffset = 968, endOffset = 987)
    @Composable
    private static final Unit lambda__646406644$lambda$0(RowScope $this$TextButton, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$TextButton, "$this$TextButton");
        if ($composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-646406644, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.settings.ComposableSingletons$CacheClearDialogKt.lambda$-646406644.<anonymous> (CacheClearDialog.kt:17)");
            }
            TextKt.Text-Nvy7gAk("Limpiar", (Modifier) null, 0L, (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 6, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -308119094, startOffset = 1049, endOffset = 1069)
    @Composable
    private static final Unit lambda__308119094$lambda$0(RowScope $this$TextButton, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$TextButton, "$this$TextButton");
        if ($composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-308119094, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.settings.ComposableSingletons$CacheClearDialogKt.lambda$-308119094.<anonymous> (CacheClearDialog.kt:18)");
            }
            TextKt.Text-Nvy7gAk("Cancelar", (Modifier) null, 0L, (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 6, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
