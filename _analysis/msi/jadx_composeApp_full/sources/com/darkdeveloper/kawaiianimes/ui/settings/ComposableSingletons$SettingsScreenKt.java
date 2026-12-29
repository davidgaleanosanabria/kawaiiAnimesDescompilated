package com.darkdeveloper.kawaiianimes.ui.settings;

import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.text.TextAutoSize;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.automirrored.filled.ArrowBackKt;
import androidx.compose.material.icons.filled.CheckKt;
import androidx.compose.material3.IconKt;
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
import com.darkdeveloper.kawaiianimes.ui.theme.ColorKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SettingsScreen.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/settings/ComposableSingletons$SettingsScreenKt.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 48)
public final class ComposableSingletons$SettingsScreenKt {
    public static final ComposableSingletons$SettingsScreenKt INSTANCE = new ComposableSingletons$SettingsScreenKt();

    /* JADX INFO: renamed from: lambda$-130822051, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f112lambda$130822051 = ComposableLambdaKt.composableLambdaInstance(-130822051, false, (v0, v1) -> {
        return lambda__130822051$lambda$0(v0, v1);
    });

    /* JADX INFO: renamed from: lambda$-1700324419, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f113lambda$1700324419 = ComposableLambdaKt.composableLambdaInstance(-1700324419, false, (v0, v1) -> {
        return lambda__1700324419$lambda$0(v0, v1);
    });

    /* JADX INFO: renamed from: lambda$-984758284, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f114lambda$984758284 = ComposableLambdaKt.composableLambdaInstance(-984758284, false, (v0, v1, v2) -> {
        return lambda__984758284$lambda$0(v0, v1, v2);
    });

    /* JADX INFO: renamed from: lambda$-925874356, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f115lambda$925874356 = ComposableLambdaKt.composableLambdaInstance(-925874356, false, (v0, v1) -> {
        return lambda__925874356$lambda$0(v0, v1);
    });

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -130822051, startOffset = 5413, endOffset = 5438)
    @Composable
    private static final Unit lambda__130822051$lambda$0(Composer $composer, int $changed) {
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-130822051, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.settings.ComposableSingletons$SettingsScreenKt.lambda$-130822051.<anonymous> (SettingsScreen.kt:125)");
            }
            TextKt.Text-Nvy7gAk("Configuración", (Modifier) null, 0L, (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 6, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -1700324419, startOffset = 5516, endOffset = 5607)
    @Composable
    private static final Unit lambda__1700324419$lambda$0(Composer $composer, int $changed) {
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1700324419, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.settings.ComposableSingletons$SettingsScreenKt.lambda$-1700324419.<anonymous> (SettingsScreen.kt:128)");
            }
            IconKt.Icon-ww6aTOc(ArrowBackKt.getArrowBack(Icons.AutoMirrored.Filled.INSTANCE), "Volver", (Modifier) null, 0L, $composer, 48, 12);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -984758284, startOffset = 16923, endOffset = 16941)
    @Composable
    private static final Unit lambda__984758284$lambda$0(RowScope $this$TextButton, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$TextButton, "$this$TextButton");
        if ($composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-984758284, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.settings.ComposableSingletons$SettingsScreenKt.lambda$-984758284.<anonymous> (SettingsScreen.kt:353)");
            }
            TextKt.Text-Nvy7gAk("Cerrar", (Modifier) null, 0L, (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 6, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -925874356, startOffset = 21226, endOffset = 21274)
    @Composable
    private static final Unit lambda__925874356$lambda$0(Composer $composer, int $changed) {
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-925874356, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.settings.ComposableSingletons$SettingsScreenKt.lambda$-925874356.<anonymous> (SettingsScreen.kt:491)");
            }
            IconKt.Icon-ww6aTOc(CheckKt.getCheck(Icons.INSTANCE.getDefault()), (String) null, (Modifier) null, ColorKt.getRed8(), $composer, 48, 4);
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
