package com.darkdeveloper.kawaiianimes.ui.player.screen;

import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.text.TextAutoSize;
import androidx.compose.material.icons.Icons;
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
import com.darkdeveloper.kawaiianimes.ui.theme.Dimens;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: PlayerErrorOverlay.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/screen/ComposableSingletons$PlayerErrorOverlayKt.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 48)
@SourceDebugExtension({"SMAP\nPlayerErrorOverlay.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PlayerErrorOverlay.kt\ncom/darkdeveloper/kawaiianimes/ui/player/screen/ComposableSingletons$PlayerErrorOverlayKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,146:1\n142#2:147\n*S KotlinDebug\n*F\n+ 1 PlayerErrorOverlay.kt\ncom/darkdeveloper/kawaiianimes/ui/player/screen/ComposableSingletons$PlayerErrorOverlayKt\n*L\n132#1:147\n*E\n"})
public final class ComposableSingletons$PlayerErrorOverlayKt {
    public static final ComposableSingletons$PlayerErrorOverlayKt INSTANCE = new ComposableSingletons$PlayerErrorOverlayKt();
    private static Function3<RowScope, Composer, Integer, Unit> lambda$693288160 = ComposableLambdaKt.composableLambdaInstance(693288160, false, (v0, v1, v2) -> {
        return lambda_693288160$lambda$0(v0, v1, v2);
    });

    /* JADX INFO: renamed from: lambda$-1678059922, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f74lambda$1678059922 = ComposableLambdaKt.composableLambdaInstance(-1678059922, false, (v0, v1, v2) -> {
        return lambda__1678059922$lambda$0(v0, v1, v2);
    });

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 693288160, startOffset = 5140, endOffset = 5398)
    @Composable
    private static final Unit lambda_693288160$lambda$0(RowScope $this$TextButton, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$TextButton, "$this$TextButton");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(693288160, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.player.screen.ComposableSingletons$PlayerErrorOverlayKt.lambda$693288160.<anonymous> (PlayerErrorOverlay.kt:116)");
            }
            TextKt.Text-Nvy7gAk("Volver", (Modifier) null, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.7f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, Dimens.INSTANCE.m1885dialogButtonSize5XXgJZs($composer, 6), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 390, 0, 262122);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -1678059922, startOffset = 5490, endOffset = 6010)
    @Composable
    private static final Unit lambda__1678059922$lambda$0(RowScope $this$Button, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$Button, "$this$Button");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1678059922, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.player.screen.ComposableSingletons$PlayerErrorOverlayKt.lambda$-1678059922.<anonymous> (PlayerErrorOverlay.kt:123)");
            }
            IconKt.Icon-ww6aTOc(RefreshKt.getRefresh(Icons.Rounded.INSTANCE), (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dimens.INSTANCE.m1886dialogIconSizechRvn1I($composer, 6)), 0L, $composer, 48, 8);
            TextKt.Text-Nvy7gAk("Reintentar", PaddingKt.padding-qDBjuR0$default(Modifier.Companion, Dp.constructor-impl(8.0f), 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, (TextAutoSize) null, Dimens.INSTANCE.m1885dialogButtonSize5XXgJZs($composer, 6), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 54, 0, 262124);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }
}
