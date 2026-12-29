package com.darkdeveloper.kawaiianimes.ui.player.screen;

import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.text.TextAutoSize;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.rounded.CloseKt;
import androidx.compose.material.icons.rounded.RefreshKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.internal.FunctionKeyMeta;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: DesktopPlayerPanels.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/screen/ComposableSingletons$DesktopPlayerPanelsKt.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 48)
@SourceDebugExtension({"SMAP\nDesktopPlayerPanels.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DesktopPlayerPanels.kt\ncom/darkdeveloper/kawaiianimes/ui/player/screen/ComposableSingletons$DesktopPlayerPanelsKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,246:1\n142#2:247\n*S KotlinDebug\n*F\n+ 1 DesktopPlayerPanels.kt\ncom/darkdeveloper/kawaiianimes/ui/player/screen/ComposableSingletons$DesktopPlayerPanelsKt\n*L\n209#1:247\n*E\n"})
public final class ComposableSingletons$DesktopPlayerPanelsKt {
    public static final ComposableSingletons$DesktopPlayerPanelsKt INSTANCE = new ComposableSingletons$DesktopPlayerPanelsKt();

    /* JADX INFO: renamed from: lambda$-1234542228, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f72lambda$1234542228 = ComposableLambdaKt.composableLambdaInstance(-1234542228, false, (v0, v1, v2) -> {
        return lambda__1234542228$lambda$0(v0, v1, v2);
    });
    private static Function2<Composer, Integer, Unit> lambda$395579876 = ComposableLambdaKt.composableLambdaInstance(395579876, false, (v0, v1) -> {
        return lambda_395579876$lambda$0(v0, v1);
    });

    /* JADX INFO: renamed from: lambda$-1335455282, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f73lambda$1335455282 = ComposableLambdaKt.composableLambdaInstance(-1335455282, false, (v0, v1, v2) -> {
        return lambda__1335455282$lambda$0(v0, v1, v2);
    });

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -1234542228, startOffset = 5364, endOffset = 5385)
    @Composable
    private static final Unit lambda__1234542228$lambda$0(RowScope $this$TextButton, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$TextButton, "$this$TextButton");
        if ($composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1234542228, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.player.screen.ComposableSingletons$DesktopPlayerPanelsKt.lambda$-1234542228.<anonymous> (DesktopPlayerPanels.kt:121)");
            }
            TextKt.Text-Nvy7gAk("Entendido", (Modifier) null, 0L, (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 6, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 395579876, startOffset = 6947, endOffset = 7042)
    @Composable
    private static final Unit lambda_395579876$lambda$0(Composer $composer, int $changed) {
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(395579876, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.player.screen.ComposableSingletons$DesktopPlayerPanelsKt.lambda$395579876.<anonymous> (DesktopPlayerPanels.kt:159)");
            }
            IconKt.Icon-ww6aTOc(CloseKt.getClose(Icons.Rounded.INSTANCE), "Cerrar", (Modifier) null, Color.Companion.getWhite-0d7_KjU(), $composer, 3120, 4);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -1335455282, startOffset = 9473, endOffset = 9608)
    @Composable
    private static final Unit lambda__1335455282$lambda$0(RowScope $this$TextButton, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$TextButton, "$this$TextButton");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1335455282, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.player.screen.ComposableSingletons$DesktopPlayerPanelsKt.lambda$-1335455282.<anonymous> (DesktopPlayerPanels.kt:208)");
            }
            IconKt.Icon-ww6aTOc(RefreshKt.getRefresh(Icons.Rounded.INSTANCE), (String) null, SizeKt.size-3ABfNKs(PaddingKt.padding-qDBjuR0$default(Modifier.Companion, 0.0f, 0.0f, Dp.constructor-impl(6.0f), 0.0f, 11, (Object) null), Dp.constructor-impl(20.0f)), 0L, $composer, 432, 8);
            TextKt.Text-Nvy7gAk("Buscar de nuevo", (Modifier) null, 0L, (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 6, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }
}
