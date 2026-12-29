package com.darkdeveloper.kawaiianimes.ui.player.screen;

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

/* JADX INFO: compiled from: AdBlockDetectOverlay.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/screen/ComposableSingletons$AdBlockDetectOverlayKt.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 48)
public final class ComposableSingletons$AdBlockDetectOverlayKt {
    public static final ComposableSingletons$AdBlockDetectOverlayKt INSTANCE = new ComposableSingletons$AdBlockDetectOverlayKt();

    /* JADX INFO: renamed from: lambda$-1640776740, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f71lambda$1640776740 = ComposableLambdaKt.composableLambdaInstance(-1640776740, false, (v0, v1, v2) -> {
        return lambda__1640776740$lambda$0(v0, v1, v2);
    });

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -1640776740, startOffset = 2690, endOffset = 2749)
    @Composable
    private static final Unit lambda__1640776740$lambda$0(RowScope $this$Button, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$Button, "$this$Button");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1640776740, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.player.screen.ComposableSingletons$AdBlockDetectOverlayKt.lambda$-1640776740.<anonymous> (AdBlockDetectOverlay.kt:68)");
            }
            TextKt.Text-Nvy7gAk("Volver Atrás", (Modifier) null, 0L, (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 6, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }
}
