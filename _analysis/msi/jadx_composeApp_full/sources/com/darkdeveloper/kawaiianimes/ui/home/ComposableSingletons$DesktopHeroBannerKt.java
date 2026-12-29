package com.darkdeveloper.kawaiianimes.ui.home;

import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.text.TextAutoSize;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.rounded.PlayArrowKt;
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
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import com.darkdeveloper.kawaiianimes.domain.model.Anime;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: DesktopHeroBanner.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/home/ComposableSingletons$DesktopHeroBannerKt.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 48)
@SourceDebugExtension({"SMAP\nDesktopHeroBanner.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DesktopHeroBanner.kt\ncom/darkdeveloper/kawaiianimes/ui/home/ComposableSingletons$DesktopHeroBannerKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,326:1\n142#2:327\n142#2:328\n*S KotlinDebug\n*F\n+ 1 DesktopHeroBanner.kt\ncom/darkdeveloper/kawaiianimes/ui/home/ComposableSingletons$DesktopHeroBannerKt\n*L\n236#1:327\n237#1:328\n*E\n"})
public final class ComposableSingletons$DesktopHeroBannerKt {
    public static final ComposableSingletons$DesktopHeroBannerKt INSTANCE = new ComposableSingletons$DesktopHeroBannerKt();
    private static Function3<Anime, Composer, Integer, Unit> lambda$2113791494 = ComposableLambdaKt.composableLambdaInstance(2113791494, false, (v0, v1, v2) -> {
        return lambda_2113791494$lambda$0(v0, v1, v2);
    });
    private static Function3<RowScope, Composer, Integer, Unit> lambda$1101259956 = ComposableLambdaKt.composableLambdaInstance(1101259956, false, (v0, v1, v2) -> {
        return lambda_1101259956$lambda$0(v0, v1, v2);
    });

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 2113791494, startOffset = 5493, endOffset = 5542)
    @Composable
    private static final Unit lambda_2113791494$lambda$0(Anime anime, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter(anime, "anime");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= ($changed & 8) == 0 ? $composer.changed(anime) : $composer.changedInstance(anime) ? 4 : 2;
        }
        if ($composer.shouldExecute(($dirty & 19) != 18, $dirty & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2113791494, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.home.ComposableSingletons$DesktopHeroBannerKt.lambda$2113791494.<anonymous> (DesktopHeroBanner.kt:126)");
            }
            DesktopHeroBannerKt.HeroImage(anime, $composer, Anime.$stable | (14 & $dirty));
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 1101259956, startOffset = 9515, endOffset = 9746)
    @Composable
    private static final Unit lambda_1101259956$lambda$0(RowScope $this$Button, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$Button, "$this$Button");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1101259956, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.home.ComposableSingletons$DesktopHeroBannerKt.lambda$1101259956.<anonymous> (DesktopHeroBanner.kt:235)");
            }
            IconKt.Icon-ww6aTOc(PlayArrowKt.getPlayArrow(Icons.Rounded.INSTANCE), (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(24.0f)), 0L, $composer, 432, 8);
            SpacerKt.Spacer(SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8.0f)), $composer, 6);
            TextKt.Text-Nvy7gAk("Ver ahora", (Modifier) null, 0L, (TextAutoSize) null, TextUnitKt.getSp(16), (FontStyle) null, FontWeight.Companion.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 1597446, 0, 262062);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }
}
