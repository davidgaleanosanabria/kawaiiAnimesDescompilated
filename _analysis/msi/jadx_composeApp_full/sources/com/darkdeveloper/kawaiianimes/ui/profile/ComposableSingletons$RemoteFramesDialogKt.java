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

/* JADX INFO: compiled from: RemoteFramesDialog.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/profile/ComposableSingletons$RemoteFramesDialogKt.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 48)
public final class ComposableSingletons$RemoteFramesDialogKt {
    public static final ComposableSingletons$RemoteFramesDialogKt INSTANCE = new ComposableSingletons$RemoteFramesDialogKt();

    /* JADX INFO: renamed from: lambda$-1018633637, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f99lambda$1018633637 = ComposableLambdaKt.composableLambdaInstance(-1018633637, false, (v0, v1, v2) -> {
        return lambda__1018633637$lambda$0(v0, v1, v2);
    });
    private static Function3<RowScope, Composer, Integer, Unit> lambda$1743169874 = ComposableLambdaKt.composableLambdaInstance(1743169874, false, (v0, v1, v2) -> {
        return lambda_1743169874$lambda$0(v0, v1, v2);
    });

    /* JADX INFO: renamed from: lambda$-1849883976, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f100lambda$1849883976 = ComposableLambdaKt.composableLambdaInstance(-1849883976, false, (v0, v1) -> {
        return lambda__1849883976$lambda$0(v0, v1);
    });

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -1018633637, startOffset = 3400, endOffset = 3418)
    @Composable
    private static final Unit lambda__1018633637$lambda$0(RowScope $this$TextButton, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$TextButton, "$this$TextButton");
        if ($composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1018633637, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.profile.ComposableSingletons$RemoteFramesDialogKt.lambda$-1018633637.<anonymous> (RemoteFramesDialog.kt:69)");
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
    @FunctionKeyMeta(key = 1743169874, startOffset = 3639, endOffset = 3661)
    @Composable
    private static final Unit lambda_1743169874$lambda$0(RowScope $this$TextButton, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$TextButton, "$this$TextButton");
        if ($composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1743169874, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.profile.ComposableSingletons$RemoteFramesDialogKt.lambda$1743169874.<anonymous> (RemoteFramesDialog.kt:74)");
            }
            TextKt.Text-Nvy7gAk("Reintentar", (Modifier) null, 0L, (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 6, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -1849883976, startOffset = 3983, endOffset = 4007)
    @Composable
    private static final Unit lambda__1849883976$lambda$0(Composer $composer, int $changed) {
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1849883976, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.profile.ComposableSingletons$RemoteFramesDialogKt.lambda$-1849883976.<anonymous> (RemoteFramesDialog.kt:80)");
            }
            TextKt.Text-Nvy7gAk("Buscar anime", (Modifier) null, 0L, (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 6, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
