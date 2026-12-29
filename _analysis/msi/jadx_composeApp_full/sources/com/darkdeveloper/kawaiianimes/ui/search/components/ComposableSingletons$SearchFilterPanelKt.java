package com.darkdeveloper.kawaiianimes.ui.search.components;

import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.text.TextAutoSize;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.filled.CheckKt;
import androidx.compose.material.icons.filled.CloseKt;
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
import kawaiianimeskmp.composeapp.generated.resources.Res;
import kawaiianimeskmp.composeapp.generated.resources.String0_commonMainKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.compose.resources.StringResourcesKt;

/* JADX INFO: compiled from: SearchFilterPanel.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/search/components/ComposableSingletons$SearchFilterPanelKt.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 48)
@SourceDebugExtension({"SMAP\nSearchFilterPanel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SearchFilterPanel.kt\ncom/darkdeveloper/kawaiianimes/ui/search/components/ComposableSingletons$SearchFilterPanelKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,657:1\n142#2:658\n142#2:659\n142#2:660\n142#2:661\n142#2:662\n142#2:663\n*S KotlinDebug\n*F\n+ 1 SearchFilterPanel.kt\ncom/darkdeveloper/kawaiianimes/ui/search/components/ComposableSingletons$SearchFilterPanelKt\n*L\n128#1:658\n155#1:659\n241#1:660\n342#1:661\n625#1:662\n646#1:663\n*E\n"})
public final class ComposableSingletons$SearchFilterPanelKt {
    public static final ComposableSingletons$SearchFilterPanelKt INSTANCE = new ComposableSingletons$SearchFilterPanelKt();

    /* JADX INFO: renamed from: lambda$-702280803, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f104lambda$702280803 = ComposableLambdaKt.composableLambdaInstance(-702280803, false, (v0, v1, v2) -> {
        return lambda__702280803$lambda$0(v0, v1, v2);
    });

    /* JADX INFO: renamed from: lambda$-2142098200, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f105lambda$2142098200 = ComposableLambdaKt.composableLambdaInstance(-2142098200, false, (v0, v1) -> {
        return lambda__2142098200$lambda$0(v0, v1);
    });
    private static Function2<Composer, Integer, Unit> lambda$858562271 = ComposableLambdaKt.composableLambdaInstance(858562271, false, (v0, v1) -> {
        return lambda_858562271$lambda$0(v0, v1);
    });

    /* JADX INFO: renamed from: lambda$-645518075, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f106lambda$645518075 = ComposableLambdaKt.composableLambdaInstance(-645518075, false, (v0, v1) -> {
        return lambda__645518075$lambda$0(v0, v1);
    });

    /* JADX INFO: renamed from: lambda$-1996858378, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f107lambda$1996858378 = ComposableLambdaKt.composableLambdaInstance(-1996858378, false, (v0, v1) -> {
        return lambda__1996858378$lambda$0(v0, v1);
    });

    /* JADX INFO: renamed from: lambda$-1564588091, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f108lambda$1564588091 = ComposableLambdaKt.composableLambdaInstance(-1564588091, false, (v0, v1, v2) -> {
        return lambda__1564588091$lambda$0(v0, v1, v2);
    });
    private static Function2<Composer, Integer, Unit> lambda$1957845629 = ComposableLambdaKt.composableLambdaInstance(1957845629, false, (v0, v1) -> {
        return lambda_1957845629$lambda$0(v0, v1);
    });
    private static Function2<Composer, Integer, Unit> lambda$1144584841 = ComposableLambdaKt.composableLambdaInstance(1144584841, false, (v0, v1) -> {
        return lambda_1144584841$lambda$0(v0, v1);
    });

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -702280803, startOffset = 4606, endOffset = 4658)
    @Composable
    private static final Unit lambda__702280803$lambda$0(RowScope $this$TextButton, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$TextButton, "$this$TextButton");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-702280803, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.search.components.ComposableSingletons$SearchFilterPanelKt.lambda$-702280803.<anonymous> (SearchFilterPanel.kt:103)");
            }
            TextKt.Text-Nvy7gAk("Limpiar todo", (Modifier) null, 0L, (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 6, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -2142098200, startOffset = 5835, endOffset = 5924)
    @Composable
    private static final Unit lambda__2142098200$lambda$0(Composer $composer, int $changed) {
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2142098200, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.search.components.ComposableSingletons$SearchFilterPanelKt.lambda$-2142098200.<anonymous> (SearchFilterPanel.kt:127)");
            }
            IconKt.Icon-ww6aTOc(CheckKt.getCheck(Icons.INSTANCE.getDefault()), (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(16.0f)), 0L, $composer, 432, 8);
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 858562271, startOffset = 7177, endOffset = 7266)
    @Composable
    private static final Unit lambda_858562271$lambda$0(Composer $composer, int $changed) {
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(858562271, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.search.components.ComposableSingletons$SearchFilterPanelKt.lambda$858562271.<anonymous> (SearchFilterPanel.kt:154)");
            }
            IconKt.Icon-ww6aTOc(CheckKt.getCheck(Icons.INSTANCE.getDefault()), (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(16.0f)), 0L, $composer, 432, 8);
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -645518075, startOffset = 10950, endOffset = 11039)
    @Composable
    private static final Unit lambda__645518075$lambda$0(Composer $composer, int $changed) {
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-645518075, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.search.components.ComposableSingletons$SearchFilterPanelKt.lambda$-645518075.<anonymous> (SearchFilterPanel.kt:240)");
            }
            IconKt.Icon-ww6aTOc(CheckKt.getCheck(Icons.INSTANCE.getDefault()), (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(16.0f)), 0L, $composer, 432, 8);
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -1996858378, startOffset = 14467, endOffset = 14556)
    @Composable
    private static final Unit lambda__1996858378$lambda$0(Composer $composer, int $changed) {
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1996858378, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.search.components.ComposableSingletons$SearchFilterPanelKt.lambda$-1996858378.<anonymous> (SearchFilterPanel.kt:341)");
            }
            IconKt.Icon-ww6aTOc(CheckKt.getCheck(Icons.INSTANCE.getDefault()), (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(16.0f)), 0L, $composer, 432, 8);
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -1564588091, startOffset = 21144, endOffset = 21196)
    @Composable
    private static final Unit lambda__1564588091$lambda$0(RowScope $this$TextButton, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$TextButton, "$this$TextButton");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1564588091, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.search.components.ComposableSingletons$SearchFilterPanelKt.lambda$-1564588091.<anonymous> (SearchFilterPanel.kt:530)");
            }
            TextKt.Text-Nvy7gAk("Limpiar todo", (Modifier) null, 0L, (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 6, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 1957845629, startOffset = 24494, endOffset = 24723)
    @Composable
    private static final Unit lambda_1957845629$lambda$0(Composer $composer, int $changed) {
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1957845629, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.search.components.ComposableSingletons$SearchFilterPanelKt.lambda$1957845629.<anonymous> (SearchFilterPanel.kt:621)");
            }
            IconKt.Icon-ww6aTOc(CloseKt.getClose(Icons.INSTANCE.getDefault()), StringResourcesKt.stringResource(String0_commonMainKt.getAction_remove_filter(Res.string.INSTANCE), $composer, 0), SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(16.0f)), 0L, $composer, 384, 8);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 1144584841, startOffset = 25020, endOffset = 25285)
    @Composable
    private static final Unit lambda_1144584841$lambda$0(Composer $composer, int $changed) {
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1144584841, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.search.components.ComposableSingletons$SearchFilterPanelKt.lambda$1144584841.<anonymous> (SearchFilterPanel.kt:642)");
            }
            IconKt.Icon-ww6aTOc(CloseKt.getClose(Icons.INSTANCE.getDefault()), StringResourcesKt.stringResource(String0_commonMainKt.getAction_remove_filter(Res.string.INSTANCE), $composer, 0), SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(16.0f)), Color.Companion.getWhite-0d7_KjU(), $composer, 3456, 0);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }
}
