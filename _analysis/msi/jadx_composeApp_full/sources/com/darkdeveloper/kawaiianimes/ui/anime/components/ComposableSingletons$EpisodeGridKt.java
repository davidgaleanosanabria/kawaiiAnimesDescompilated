package com.darkdeveloper.kawaiianimes.ui.anime.components;

import androidx.compose.foundation.text.TextAutoSize;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.filled.SearchKt;
import androidx.compose.material.icons.filled.SwapVertKt;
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
import androidx.compose.ui.unit.TextUnitKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: EpisodeGrid.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/anime/components/ComposableSingletons$EpisodeGridKt.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 48)
public final class ComposableSingletons$EpisodeGridKt {
    public static final ComposableSingletons$EpisodeGridKt INSTANCE = new ComposableSingletons$EpisodeGridKt();
    private static Function2<Composer, Integer, Unit> lambda$1715763590 = ComposableLambdaKt.composableLambdaInstance(1715763590, false, (v0, v1) -> {
        return lambda_1715763590$lambda$0(v0, v1);
    });

    /* JADX INFO: renamed from: lambda$-749997369, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f3lambda$749997369 = ComposableLambdaKt.composableLambdaInstance(-749997369, false, (v0, v1) -> {
        return lambda__749997369$lambda$0(v0, v1);
    });

    /* JADX INFO: renamed from: lambda$-1282318341, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f4lambda$1282318341 = ComposableLambdaKt.composableLambdaInstance(-1282318341, false, (v0, v1) -> {
        return lambda__1282318341$lambda$0(v0, v1);
    });

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 1715763590, startOffset = 6239, endOffset = 6298)
    @Composable
    private static final Unit lambda_1715763590$lambda$0(Composer $composer, int $changed) {
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1715763590, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.anime.components.ComposableSingletons$EpisodeGridKt.lambda$1715763590.<anonymous> (EpisodeGrid.kt:155)");
            }
            TextKt.Text-Nvy7gAk("Buscar capítulo por número...", (Modifier) null, 0L, (TextAutoSize) null, TextUnitKt.getSp(14), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 24582, 0, 262126);
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -749997369, startOffset = 6330, endOffset = 6442)
    @Composable
    private static final Unit lambda__749997369$lambda$0(Composer $composer, int $changed) {
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-749997369, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.anime.components.ComposableSingletons$EpisodeGridKt.lambda$-749997369.<anonymous> (EpisodeGrid.kt:157)");
            }
            IconKt.Icon-ww6aTOc(SearchKt.getSearch(Icons.INSTANCE.getDefault()), (String) null, (Modifier) null, Color.Companion.getGray-0d7_KjU(), $composer, 3120, 4);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -1282318341, startOffset = 7291, endOffset = 7390)
    @Composable
    private static final Unit lambda__1282318341$lambda$0(Composer $composer, int $changed) {
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1282318341, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.anime.components.ComposableSingletons$EpisodeGridKt.lambda$-1282318341.<anonymous> (EpisodeGrid.kt:176)");
            }
            IconKt.Icon-ww6aTOc(SwapVertKt.getSwapVert(Icons.INSTANCE.getDefault()), "Ordenar", (Modifier) null, Color.Companion.getWhite-0d7_KjU(), $composer, 3120, 4);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }
}
