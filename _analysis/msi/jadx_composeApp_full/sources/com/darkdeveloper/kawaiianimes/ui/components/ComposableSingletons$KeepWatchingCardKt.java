package com.darkdeveloper.kawaiianimes.ui.components;

import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.text.TextAutoSize;
import androidx.compose.material3.MaterialTheme;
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

/* JADX INFO: compiled from: KeepWatchingCard.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/components/ComposableSingletons$KeepWatchingCardKt.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 48)
public final class ComposableSingletons$KeepWatchingCardKt {
    public static final ComposableSingletons$KeepWatchingCardKt INSTANCE = new ComposableSingletons$KeepWatchingCardKt();

    /* JADX INFO: renamed from: lambda$-1722289189, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f23lambda$1722289189 = ComposableLambdaKt.composableLambdaInstance(-1722289189, false, (v0, v1, v2) -> {
        return lambda__1722289189$lambda$0(v0, v1, v2);
    });
    private static Function3<RowScope, Composer, Integer, Unit> lambda$379458564 = ComposableLambdaKt.composableLambdaInstance(379458564, false, (v0, v1, v2) -> {
        return lambda_379458564$lambda$0(v0, v1, v2);
    });

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -1722289189, startOffset = 7414, endOffset = 7478)
    @Composable
    private static final Unit lambda__1722289189$lambda$0(RowScope $this$TextButton, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$TextButton, "$this$TextButton");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1722289189, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.components.ComposableSingletons$KeepWatchingCardKt.lambda$-1722289189.<anonymous> (KeepWatchingCard.kt:203)");
            }
            TextKt.Text-Nvy7gAk("Cancelar", (Modifier) null, 0L, (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 6, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 379458564, startOffset = 7531, endOffset = 7726)
    @Composable
    private static final Unit lambda_379458564$lambda$0(RowScope $this$TextButton, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$TextButton, "$this$TextButton");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(379458564, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.components.ComposableSingletons$KeepWatchingCardKt.lambda$379458564.<anonymous> (KeepWatchingCard.kt:206)");
            }
            TextKt.Text-Nvy7gAk("Eliminar", (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer, 6).getError-0d7_KjU(), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 6, 0, 262138);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }
}
