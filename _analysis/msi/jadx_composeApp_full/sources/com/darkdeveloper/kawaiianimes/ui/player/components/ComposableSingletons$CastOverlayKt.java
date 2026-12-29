package com.darkdeveloper.kawaiianimes.ui.player.components;

import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.text.TextAutoSize;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.automirrored.rounded.ArrowBackKt;
import androidx.compose.material.icons.rounded.CancelKt;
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
import androidx.compose.ui.graphics.ColorKt;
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

/* JADX INFO: compiled from: CastOverlay.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/components/ComposableSingletons$CastOverlayKt.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 48)
@SourceDebugExtension({"SMAP\nCastOverlay.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CastOverlay.kt\ncom/darkdeveloper/kawaiianimes/ui/player/components/ComposableSingletons$CastOverlayKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,259:1\n142#2:260\n142#2:261\n*S KotlinDebug\n*F\n+ 1 CastOverlay.kt\ncom/darkdeveloper/kawaiianimes/ui/player/components/ComposableSingletons$CastOverlayKt\n*L\n211#1:260\n212#1:261\n*E\n"})
public final class ComposableSingletons$CastOverlayKt {
    public static final ComposableSingletons$CastOverlayKt INSTANCE = new ComposableSingletons$CastOverlayKt();
    private static Function2<Composer, Integer, Unit> lambda$1996729617 = ComposableLambdaKt.composableLambdaInstance(1996729617, false, (v0, v1) -> {
        return lambda_1996729617$lambda$0(v0, v1);
    });
    private static Function2<Composer, Integer, Unit> lambda$366204331 = ComposableLambdaKt.composableLambdaInstance(366204331, false, (v0, v1) -> {
        return lambda_366204331$lambda$0(v0, v1);
    });

    /* JADX INFO: renamed from: lambda$-638550189, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f70lambda$638550189 = ComposableLambdaKt.composableLambdaInstance(-638550189, false, (v0, v1, v2) -> {
        return lambda__638550189$lambda$0(v0, v1, v2);
    });

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 1996729617, startOffset = 3509, endOffset = 3621)
    @Composable
    private static final Unit lambda_1996729617$lambda$0(Composer $composer, int $changed) {
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1996729617, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.player.components.ComposableSingletons$CastOverlayKt.lambda$1996729617.<anonymous> (CastOverlay.kt:81)");
            }
            IconKt.Icon-ww6aTOc(ArrowBackKt.getArrowBack(Icons.AutoMirrored.Rounded.INSTANCE), "Volver", (Modifier) null, Color.Companion.getWhite-0d7_KjU(), $composer, 3120, 4);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 366204331, startOffset = 5462, endOffset = 5558)
    @Composable
    private static final Unit lambda_366204331$lambda$0(Composer $composer, int $changed) {
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(366204331, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.player.components.ComposableSingletons$CastOverlayKt.lambda$366204331.<anonymous> (CastOverlay.kt:107)");
            }
            IconKt.Icon-ww6aTOc(ArrowBackKt.getArrowBack(Icons.AutoMirrored.Rounded.INSTANCE), "Volver", (Modifier) null, Color.Companion.getWhite-0d7_KjU(), $composer, 3120, 4);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -638550189, startOffset = 13168, endOffset = 13396)
    @Composable
    private static final Unit lambda__638550189$lambda$0(RowScope $this$TextButton, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$TextButton, "$this$TextButton");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-638550189, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.player.components.ComposableSingletons$CastOverlayKt.lambda$-638550189.<anonymous> (CastOverlay.kt:210)");
            }
            IconKt.Icon-ww6aTOc(CancelKt.getCancel(Icons.Rounded.INSTANCE), (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(18.0f)), ColorKt.Color(4294943663L), $composer, 3504, 0);
            SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(6.0f)), $composer, 6);
            TextKt.Text-Nvy7gAk("Dejar de transmitir", (Modifier) null, ColorKt.Color(4294943663L), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 390, 0, 262138);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }
}
