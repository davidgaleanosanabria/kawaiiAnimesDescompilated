package com.darkdeveloper.kawaiianimes.ui.search;

import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.text.TextAutoSize;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.filled.CloseKt;
import androidx.compose.material.icons.filled.SearchKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.MaterialTheme;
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
import kawaiianimeskmp.composeapp.generated.resources.Res;
import kawaiianimeskmp.composeapp.generated.resources.String0_commonMainKt;
import kawaiianimeskmp.composeapp.generated.resources.String1_commonMainKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.compose.resources.StringResourcesKt;

/* JADX INFO: compiled from: SearchScreen.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/search/ComposableSingletons$SearchScreenKt.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 48)
@SourceDebugExtension({"SMAP\nSearchScreen.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SearchScreen.kt\ncom/darkdeveloper/kawaiianimes/ui/search/ComposableSingletons$SearchScreenKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,473:1\n142#2:474\n*S KotlinDebug\n*F\n+ 1 SearchScreen.kt\ncom/darkdeveloper/kawaiianimes/ui/search/ComposableSingletons$SearchScreenKt\n*L\n281#1:474\n*E\n"})
public final class ComposableSingletons$SearchScreenKt {
    public static final ComposableSingletons$SearchScreenKt INSTANCE = new ComposableSingletons$SearchScreenKt();

    /* JADX INFO: renamed from: lambda$-753292012, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f102lambda$753292012 = ComposableLambdaKt.composableLambdaInstance(-753292012, false, (v0, v1) -> {
        return lambda__753292012$lambda$0(v0, v1);
    });
    private static Function2<Composer, Integer, Unit> lambda$1270207539 = ComposableLambdaKt.composableLambdaInstance(1270207539, false, (v0, v1) -> {
        return lambda_1270207539$lambda$0(v0, v1);
    });

    /* JADX INFO: renamed from: lambda$-2117570248, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f103lambda$2117570248 = ComposableLambdaKt.composableLambdaInstance(-2117570248, false, (v0, v1) -> {
        return lambda__2117570248$lambda$0(v0, v1);
    });

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -753292012, startOffset = 9713, endOffset = 9900)
    @Composable
    private static final Unit lambda__753292012$lambda$0(Composer $composer, int $changed) {
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-753292012, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.search.ComposableSingletons$SearchScreenKt.lambda$-753292012.<anonymous> (SearchScreen.kt:256)");
            }
            TextKt.Text-Nvy7gAk(StringResourcesKt.stringResource(String1_commonMainKt.getSearch_anime_placeholder(Res.string.INSTANCE), $composer, 0), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer, 6).getOnSurfaceVariant-0d7_KjU(), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 0, 0, 262138);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 1270207539, startOffset = 9924, endOffset = 10129)
    @Composable
    private static final Unit lambda_1270207539$lambda$0(Composer $composer, int $changed) {
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1270207539, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.search.ComposableSingletons$SearchScreenKt.lambda$1270207539.<anonymous> (SearchScreen.kt:262)");
            }
            IconKt.Icon-ww6aTOc(SearchKt.getSearch(Icons.INSTANCE.getDefault()), (String) null, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer, 6).getOnSurfaceVariant-0d7_KjU(), $composer, 48, 4);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -2117570248, startOffset = 10501, endOffset = 10801)
    @Composable
    private static final Unit lambda__2117570248$lambda$0(Composer $composer, int $changed) {
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2117570248, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.search.ComposableSingletons$SearchScreenKt.lambda$-2117570248.<anonymous> (SearchScreen.kt:277)");
            }
            IconKt.Icon-ww6aTOc(CloseKt.getClose(Icons.INSTANCE.getDefault()), StringResourcesKt.stringResource(String0_commonMainKt.getAction_clear_search(Res.string.INSTANCE), $composer, 0), SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(20.0f)), 0L, $composer, 384, 8);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }
}
