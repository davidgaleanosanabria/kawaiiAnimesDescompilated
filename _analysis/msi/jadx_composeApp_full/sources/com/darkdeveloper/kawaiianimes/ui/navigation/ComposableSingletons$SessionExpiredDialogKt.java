package com.darkdeveloper.kawaiianimes.ui.navigation;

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
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SessionExpiredDialog.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/navigation/ComposableSingletons$SessionExpiredDialogKt.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 48)
public final class ComposableSingletons$SessionExpiredDialogKt {
    public static final ComposableSingletons$SessionExpiredDialogKt INSTANCE = new ComposableSingletons$SessionExpiredDialogKt();
    private static Function3<RowScope, Composer, Integer, Unit> lambda$1764845275 = ComposableLambdaKt.composableLambdaInstance(1764845275, false, (v0, v1, v2) -> {
        return lambda_1764845275$lambda$0(v0, v1, v2);
    });

    /* JADX INFO: renamed from: lambda$-420178828, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f63lambda$420178828 = ComposableLambdaKt.composableLambdaInstance(-420178828, false, (v0, v1) -> {
        return lambda__420178828$lambda$0(v0, v1);
    });
    private static Function2<Composer, Integer, Unit> lambda$1936249171 = ComposableLambdaKt.composableLambdaInstance(1936249171, false, (v0, v1) -> {
        return lambda_1936249171$lambda$0(v0, v1);
    });

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -420178828, startOffset = 394, endOffset = 447)
    @Composable
    private static final Unit lambda__420178828$lambda$0(Composer $composer, int $changed) {
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-420178828, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.navigation.ComposableSingletons$SessionExpiredDialogKt.lambda$-420178828.<anonymous> (SessionExpiredDialog.kt:12)");
            }
            TextKt.Text-Nvy7gAk("Sesión cerrada", (Modifier) null, ColorKt.Color(4293212469L), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 390, 0, 262138);
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 1936249171, startOffset = 464, endOffset = 604)
    @Composable
    private static final Unit lambda_1936249171$lambda$0(Composer $composer, int $changed) {
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1936249171, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.navigation.ComposableSingletons$SessionExpiredDialogKt.lambda$1936249171.<anonymous> (SessionExpiredDialog.kt:14)");
            }
            TextKt.Text-Nvy7gAk("Tu sesión ya no es válida. Inicia sesión nuevamente.", (Modifier) null, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.8f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 390, 0, 262138);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 1764845275, startOffset = 674, endOffset = 755)
    @Composable
    private static final Unit lambda_1764845275$lambda$0(RowScope $this$TextButton, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$TextButton, "$this$TextButton");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1764845275, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.navigation.ComposableSingletons$SessionExpiredDialogKt.lambda$1764845275.<anonymous> (SessionExpiredDialog.kt:19)");
            }
            TextKt.Text-Nvy7gAk("Iniciar sesión", (Modifier) null, ColorKt.Color(4293212469L), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 390, 0, 262138);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }
}
