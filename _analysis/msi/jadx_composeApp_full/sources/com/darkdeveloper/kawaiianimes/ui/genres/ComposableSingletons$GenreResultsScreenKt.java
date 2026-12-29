package com.darkdeveloper.kawaiianimes.ui.genres;

import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.automirrored.filled.ArrowBackKt;
import androidx.compose.material3.IconKt;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.internal.FunctionKeyMeta;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import kawaiianimeskmp.composeapp.generated.resources.Res;
import kawaiianimeskmp.composeapp.generated.resources.String0_commonMainKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import org.jetbrains.compose.resources.StringResourcesKt;

/* JADX INFO: compiled from: GenreResultsScreen.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/genres/ComposableSingletons$GenreResultsScreenKt.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 48)
public final class ComposableSingletons$GenreResultsScreenKt {
    public static final ComposableSingletons$GenreResultsScreenKt INSTANCE = new ComposableSingletons$GenreResultsScreenKt();

    /* JADX INFO: renamed from: lambda$-1873404019, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f47lambda$1873404019 = ComposableLambdaKt.composableLambdaInstance(-1873404019, false, (v0, v1) -> {
        return lambda__1873404019$lambda$0(v0, v1);
    });

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -1873404019, startOffset = 2758, endOffset = 3018)
    @Composable
    private static final Unit lambda__1873404019$lambda$0(Composer $composer, int $changed) {
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1873404019, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.genres.ComposableSingletons$GenreResultsScreenKt.lambda$-1873404019.<anonymous> (GenreResultsScreen.kt:73)");
            }
            IconKt.Icon-ww6aTOc(ArrowBackKt.getArrowBack(Icons.AutoMirrored.Filled.INSTANCE), StringResourcesKt.stringResource(String0_commonMainKt.getAction_back(Res.string.INSTANCE), $composer, 0), (Modifier) null, Color.Companion.getWhite-0d7_KjU(), $composer, 3072, 4);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }
}
