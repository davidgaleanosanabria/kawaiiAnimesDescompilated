package com.darkdeveloper.kawaiianimes.ui.components;

import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.automirrored.filled.SortKt;
import androidx.compose.material.icons.filled.CloseKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.internal.FunctionKeyMeta;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.unit.Dp;
import kawaiianimeskmp.composeapp.generated.resources.Res;
import kawaiianimeskmp.composeapp.generated.resources.String0_commonMainKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.compose.resources.StringResourcesKt;

/* JADX INFO: compiled from: FilterableGridHeader.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/components/ComposableSingletons$FilterableGridHeaderKt.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 48)
@SourceDebugExtension({"SMAP\nFilterableGridHeader.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FilterableGridHeader.kt\ncom/darkdeveloper/kawaiianimes/ui/components/ComposableSingletons$FilterableGridHeaderKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,222:1\n142#2:223\n*S KotlinDebug\n*F\n+ 1 FilterableGridHeader.kt\ncom/darkdeveloper/kawaiianimes/ui/components/ComposableSingletons$FilterableGridHeaderKt\n*L\n174#1:223\n*E\n"})
public final class ComposableSingletons$FilterableGridHeaderKt {
    public static final ComposableSingletons$FilterableGridHeaderKt INSTANCE = new ComposableSingletons$FilterableGridHeaderKt();
    private static Function2<Composer, Integer, Unit> lambda$16094275 = ComposableLambdaKt.composableLambdaInstance(16094275, false, (v0, v1) -> {
        return lambda_16094275$lambda$0(v0, v1);
    });
    private static Function2<Composer, Integer, Unit> lambda$813167783 = ComposableLambdaKt.composableLambdaInstance(813167783, false, (v0, v1) -> {
        return lambda_813167783$lambda$0(v0, v1);
    });

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 16094275, startOffset = 7282, endOffset = 7622)
    @Composable
    private static final Unit lambda_16094275$lambda$0(Composer $composer, int $changed) {
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(16094275, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.components.ComposableSingletons$FilterableGridHeaderKt.lambda$16094275.<anonymous> (FilterableGridHeader.kt:169)");
            }
            IconKt.Icon-ww6aTOc(CloseKt.getClose(Icons.INSTANCE.getDefault()), StringResourcesKt.stringResource(String0_commonMainKt.getAction_clear(Res.string.INSTANCE), $composer, 0), SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(18.0f)), Color.Companion.getGray-0d7_KjU(), $composer, 3456, 0);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 813167783, startOffset = 8048, endOffset = 8340)
    @Composable
    private static final Unit lambda_813167783$lambda$0(Composer $composer, int $changed) {
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(813167783, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.components.ComposableSingletons$FilterableGridHeaderKt.lambda$813167783.<anonymous> (FilterableGridHeader.kt:190)");
            }
            IconKt.Icon-ww6aTOc(SortKt.getSort(Icons.AutoMirrored.Filled.INSTANCE), StringResourcesKt.stringResource(String0_commonMainKt.getCd_open_sort_menu(Res.string.INSTANCE), $composer, 0), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer, 6).getError-0d7_KjU(), $composer, 0, 4);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }
}
