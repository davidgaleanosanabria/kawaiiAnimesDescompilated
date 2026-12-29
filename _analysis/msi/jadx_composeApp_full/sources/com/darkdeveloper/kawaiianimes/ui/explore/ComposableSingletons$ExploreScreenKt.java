package com.darkdeveloper.kawaiianimes.ui.explore;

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

/* JADX INFO: compiled from: ExploreScreen.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/explore/ComposableSingletons$ExploreScreenKt.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 48)
public final class ComposableSingletons$ExploreScreenKt {
    public static final ComposableSingletons$ExploreScreenKt INSTANCE = new ComposableSingletons$ExploreScreenKt();
    private static Function2<Composer, Integer, Unit> lambda$1831480045 = ComposableLambdaKt.composableLambdaInstance(1831480045, false, (v0, v1) -> {
        return lambda_1831480045$lambda$0(v0, v1);
    });

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 1831480045, startOffset = 4736, endOffset = 4996)
    @Composable
    private static final Unit lambda_1831480045$lambda$0(Composer $composer, int $changed) {
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1831480045, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.explore.ComposableSingletons$ExploreScreenKt.lambda$1831480045.<anonymous> (ExploreScreen.kt:104)");
            }
            IconKt.Icon-ww6aTOc(ArrowBackKt.getArrowBack(Icons.AutoMirrored.Filled.INSTANCE), StringResourcesKt.stringResource(String0_commonMainKt.getAction_back(Res.string.INSTANCE), $composer, 0), (Modifier) null, Color.Companion.getWhite-0d7_KjU(), $composer, 3072, 4);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }
}
