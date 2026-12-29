package com.darkdeveloper.kawaiianimes.ui.profile;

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
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ProfileColorPicker.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/profile/ComposableSingletons$ProfileColorPickerKt.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 48)
public final class ComposableSingletons$ProfileColorPickerKt {
    public static final ComposableSingletons$ProfileColorPickerKt INSTANCE = new ComposableSingletons$ProfileColorPickerKt();
    private static Function2<Composer, Integer, Unit> lambda$1050652703 = ComposableLambdaKt.composableLambdaInstance(1050652703, false, (v0, v1) -> {
        return lambda_1050652703$lambda$0(v0, v1);
    });

    /* JADX INFO: renamed from: lambda$-800879022, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f88lambda$800879022 = ComposableLambdaKt.composableLambdaInstance(-800879022, false, (v0, v1, v2) -> {
        return lambda__800879022$lambda$0(v0, v1, v2);
    });

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 1050652703, startOffset = 7385, endOffset = 7408)
    @Composable
    private static final Unit lambda_1050652703$lambda$0(Composer $composer, int $changed) {
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1050652703, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.profile.ComposableSingletons$ProfileColorPickerKt.lambda$1050652703.<anonymous> (ProfileColorPicker.kt:126)");
            }
            TextKt.Text-Nvy7gAk("Hexadecimal", (Modifier) null, 0L, (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 6, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -800879022, startOffset = 10254, endOffset = 10274)
    @Composable
    private static final Unit lambda__800879022$lambda$0(RowScope $this$TextButton, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$TextButton, "$this$TextButton");
        if ($composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-800879022, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.profile.ComposableSingletons$ProfileColorPickerKt.lambda$-800879022.<anonymous> (ProfileColorPicker.kt:163)");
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
