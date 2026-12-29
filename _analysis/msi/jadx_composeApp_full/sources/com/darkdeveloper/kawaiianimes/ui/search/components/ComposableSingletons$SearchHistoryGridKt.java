package com.darkdeveloper.kawaiianimes.ui.search.components;

import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.text.TextAutoSize;
import androidx.compose.material.icons.Icons;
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

/* JADX INFO: compiled from: SearchHistoryGrid.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/search/components/ComposableSingletons$SearchHistoryGridKt.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 48)
@SourceDebugExtension({"SMAP\nSearchHistoryGrid.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SearchHistoryGrid.kt\ncom/darkdeveloper/kawaiianimes/ui/search/components/ComposableSingletons$SearchHistoryGridKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,154:1\n142#2:155\n*S KotlinDebug\n*F\n+ 1 SearchHistoryGrid.kt\ncom/darkdeveloper/kawaiianimes/ui/search/components/ComposableSingletons$SearchHistoryGridKt\n*L\n146#1:155\n*E\n"})
public final class ComposableSingletons$SearchHistoryGridKt {
    public static final ComposableSingletons$SearchHistoryGridKt INSTANCE = new ComposableSingletons$SearchHistoryGridKt();

    /* JADX INFO: renamed from: lambda$-1604718760, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f109lambda$1604718760 = ComposableLambdaKt.composableLambdaInstance(-1604718760, false, (v0, v1, v2) -> {
        return lambda__1604718760$lambda$0(v0, v1, v2);
    });
    private static Function2<Composer, Integer, Unit> lambda$1096340596 = ComposableLambdaKt.composableLambdaInstance(1096340596, false, (v0, v1) -> {
        return lambda_1096340596$lambda$0(v0, v1);
    });

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -1604718760, startOffset = 4135, endOffset = 4182)
    @Composable
    private static final Unit lambda__1604718760$lambda$0(RowScope $this$TextButton, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$TextButton, "$this$TextButton");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1604718760, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.search.components.ComposableSingletons$SearchHistoryGridKt.lambda$-1604718760.<anonymous> (SearchHistoryGrid.kt:104)");
            }
            TextKt.Text-Nvy7gAk("Limpiar", (Modifier) null, 0L, (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 6, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 1096340596, startOffset = 5617, endOffset = 5967)
    @Composable
    private static final Unit lambda_1096340596$lambda$0(Composer $composer, int $changed) {
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1096340596, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.search.components.ComposableSingletons$SearchHistoryGridKt.lambda$1096340596.<anonymous> (SearchHistoryGrid.kt:141)");
            }
            IconKt.Icon-ww6aTOc(CloseKt.getClose(Icons.INSTANCE.getDefault()), StringResourcesKt.stringResource(String0_commonMainKt.getAction_remove_history(Res.string.INSTANCE), $composer, 0), SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(14.0f)), Color.Companion.getWhite-0d7_KjU(), $composer, 3456, 0);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }
}
