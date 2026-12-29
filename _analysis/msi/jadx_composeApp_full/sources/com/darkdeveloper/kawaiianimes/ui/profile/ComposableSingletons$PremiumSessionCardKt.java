package com.darkdeveloper.kawaiianimes.ui.profile;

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

/* JADX INFO: compiled from: PremiumSessionCard.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/profile/ComposableSingletons$PremiumSessionCardKt.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 48)
public final class ComposableSingletons$PremiumSessionCardKt {
    public static final ComposableSingletons$PremiumSessionCardKt INSTANCE = new ComposableSingletons$PremiumSessionCardKt();

    /* JADX INFO: renamed from: lambda$-119202263, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f86lambda$119202263 = ComposableLambdaKt.composableLambdaInstance(-119202263, false, (v0, v1, v2) -> {
        return lambda__119202263$lambda$0(v0, v1, v2);
    });
    private static Function3<RowScope, Composer, Integer, Unit> lambda$1944310514 = ComposableLambdaKt.composableLambdaInstance(1944310514, false, (v0, v1, v2) -> {
        return lambda_1944310514$lambda$0(v0, v1, v2);
    });

    /* JADX INFO: renamed from: lambda$-1198590263, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f87lambda$1198590263 = ComposableLambdaKt.composableLambdaInstance(-1198590263, false, (v0, v1, v2) -> {
        return lambda__1198590263$lambda$0(v0, v1, v2);
    });
    private static Function3<RowScope, Composer, Integer, Unit> lambda$728862428 = ComposableLambdaKt.composableLambdaInstance(728862428, false, (v0, v1, v2) -> {
        return lambda_728862428$lambda$0(v0, v1, v2);
    });

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -119202263, startOffset = 1176, endOffset = 1267)
    @Composable
    private static final Unit lambda__119202263$lambda$0(RowScope $this$OutlinedButton, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$OutlinedButton, "$this$OutlinedButton");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-119202263, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.profile.ComposableSingletons$PremiumSessionCardKt.lambda$-119202263.<anonymous> (PremiumSessionCard.kt:27)");
            }
            TextKt.Text-Nvy7gAk("Gestionar dispositivos", (Modifier) null, 0L, (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer, 6).getLabelLarge(), $composer, 6, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 728862428, startOffset = 2413, endOffset = 2490)
    @Composable
    private static final Unit lambda_728862428$lambda$0(RowScope $this$TextButton, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$TextButton, "$this$TextButton");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(728862428, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.profile.ComposableSingletons$PremiumSessionCardKt.lambda$728862428.<anonymous> (PremiumSessionCard.kt:43)");
            }
            TextKt.Text-Nvy7gAk("Cerrar sesión", (Modifier) null, 0L, (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 6, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 1944310514, startOffset = 2830, endOffset = 2859)
    @Composable
    private static final Unit lambda_1944310514$lambda$0(RowScope $this$TextButton, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$TextButton, "$this$TextButton");
        if ($composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1944310514, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.profile.ComposableSingletons$PremiumSessionCardKt.lambda$1944310514.<anonymous> (PremiumSessionCard.kt:53)");
            }
            TextKt.Text-Nvy7gAk("Cerrar esa sesión", (Modifier) null, 0L, (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 6, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -1198590263, startOffset = 2935, endOffset = 2957)
    @Composable
    private static final Unit lambda__1198590263$lambda$0(RowScope $this$TextButton, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$TextButton, "$this$TextButton");
        if ($composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1198590263, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.profile.ComposableSingletons$PremiumSessionCardKt.lambda$-1198590263.<anonymous> (PremiumSessionCard.kt:54)");
            }
            TextKt.Text-Nvy7gAk("Actualizar", (Modifier) null, 0L, (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 6, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
