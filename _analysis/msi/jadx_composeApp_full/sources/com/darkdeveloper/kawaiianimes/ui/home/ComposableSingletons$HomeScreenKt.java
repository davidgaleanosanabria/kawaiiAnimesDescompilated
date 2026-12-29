package com.darkdeveloper.kawaiianimes.ui.home;

import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.foundation.text.TextAutoSize;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.internal.FunctionKeyMeta;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: HomeScreen.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/home/ComposableSingletons$HomeScreenKt.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 48)
@SourceDebugExtension({"SMAP\nHomeScreen.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HomeScreen.kt\ncom/darkdeveloper/kawaiianimes/ui/home/ComposableSingletons$HomeScreenKt\n+ 2 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,476:1\n87#2:477\n83#2,10:478\n94#2:514\n81#3,6:488\n88#3,6:503\n96#3:513\n402#4,9:494\n411#4:509\n412#4,2:511\n142#5:510\n142#5:515\n*S KotlinDebug\n*F\n+ 1 HomeScreen.kt\ncom/darkdeveloper/kawaiianimes/ui/home/ComposableSingletons$HomeScreenKt\n*L\n219#1:477\n219#1:478,10\n219#1:514\n219#1:488,6\n219#1:503,6\n219#1:513\n219#1:494,9\n219#1:509\n219#1:511,2\n221#1:510\n430#1:515\n*E\n"})
public final class ComposableSingletons$HomeScreenKt {
    public static final ComposableSingletons$HomeScreenKt INSTANCE = new ComposableSingletons$HomeScreenKt();
    private static Function3<BoxScope, Composer, Integer, Unit> lambda$1830637032 = ComposableLambdaKt.composableLambdaInstance(1830637032, false, (v0, v1, v2) -> {
        return lambda_1830637032$lambda$0(v0, v1, v2);
    });

    /* JADX INFO: renamed from: lambda$-1172466864, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f48lambda$1172466864 = ComposableLambdaKt.composableLambdaInstance(-1172466864, false, (v0, v1, v2) -> {
        return lambda__1172466864$lambda$0(v0, v1, v2);
    });
    private static Function3<LazyItemScope, Composer, Integer, Unit> lambda$524399971 = ComposableLambdaKt.composableLambdaInstance(524399971, false, (v0, v1, v2) -> {
        return lambda_524399971$lambda$0(v0, v1, v2);
    });

    /* JADX INFO: renamed from: lambda$-1286364921, reason: not valid java name */
    private static Function3<LazyItemScope, Composer, Integer, Unit> f49lambda$1286364921 = ComposableLambdaKt.composableLambdaInstance(-1286364921, false, (v0, v1, v2) -> {
        return lambda__1286364921$lambda$0(v0, v1, v2);
    });

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 1830637032, startOffset = 8841, endOffset = 8843)
    @Composable
    private static final Unit lambda_1830637032$lambda$0(BoxScope $this$PullToRefreshBox, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$PullToRefreshBox, "$this$PullToRefreshBox");
        if ($composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1830637032, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.home.ComposableSingletons$HomeScreenKt.lambda$1830637032.<anonymous> (HomeScreen.kt:176)");
            }
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -1172466864, startOffset = 10339, endOffset = 10466)
    @Composable
    private static final Unit lambda__1172466864$lambda$0(RowScope $this$TextButton, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$TextButton, "$this$TextButton");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1172466864, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.home.ComposableSingletons$HomeScreenKt.lambda$-1172466864.<anonymous> (HomeScreen.kt:209)");
            }
            TextKt.Text-Nvy7gAk("🛠️ Debug — Generar DB", (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer, 6).getError-0d7_KjU(), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 6, 0, 262138);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -1286364921, startOffset = 19926, endOffset = 19971)
    @Composable
    private static final Unit lambda__1286364921$lambda$0(LazyItemScope $this$item, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$item, "$this$item");
        if ($composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1286364921, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.home.ComposableSingletons$HomeScreenKt.lambda$-1286364921.<anonymous> (HomeScreen.kt:429)");
            }
            SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(32.0f)), $composer, 6);
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 524399971, startOffset = 10660, endOffset = 10838)
    @Composable
    private static final Unit lambda_524399971$lambda$0(LazyItemScope $this$item, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$item, "$this$item");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(524399971, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.home.ComposableSingletons$HomeScreenKt.lambda$524399971.<anonymous> (HomeScreen.kt:218)");
            }
            Modifier modifier$iv = Modifier.Companion;
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer, 0);
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
            CompositionLocalMap localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, modifier$iv);
            Function0 factory$iv$iv$iv = ComposeUiNode.Companion.getConstructor();
            if (!($composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer.startReusableNode();
            if ($composer.getInserting()) {
                $composer.createNode(factory$iv$iv$iv);
            } else {
                $composer.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl($composer);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, Integer.valueOf(compositeKeyHash$iv$iv), ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
            ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
            HomeLayoutSupportKt.HeroPlaceholder($composer, 0);
            SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(28.0f)), $composer, 6);
            $composer.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }
}
