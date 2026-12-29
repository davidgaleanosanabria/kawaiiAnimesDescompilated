package com.darkdeveloper.kawaiianimes.ui.player.screen;

import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.foundation.text.TextAutoSize;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.outlined.LightbulbKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.SnackbarData;
import androidx.compose.material3.SnackbarKt;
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
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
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
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.compose.resources.StringResourcesKt;

/* JADX INFO: compiled from: PlayerScreen.desktop.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/screen/ComposableSingletons$PlayerScreen_desktopKt.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 48)
@SourceDebugExtension({"SMAP\nPlayerScreen.desktop.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PlayerScreen.desktop.kt\ncom/darkdeveloper/kawaiianimes/ui/player/screen/ComposableSingletons$PlayerScreen_desktopKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n*L\n1#1,1747:1\n142#2:1748\n142#2:1749\n142#2:1782\n142#2:1783\n99#3:1750\n96#3,9:1751\n106#3:1787\n81#4,6:1760\n88#4,6:1775\n96#4:1786\n402#5,9:1766\n411#5:1781\n412#5,2:1784\n*S KotlinDebug\n*F\n+ 1 PlayerScreen.desktop.kt\ncom/darkdeveloper/kawaiianimes/ui/player/screen/ComposableSingletons$PlayerScreen_desktopKt\n*L\n1659#1:1748\n1728#1:1749\n1735#1:1782\n1737#1:1783\n1727#1:1750\n1727#1:1751,9\n1727#1:1787\n1727#1:1760,6\n1727#1:1775,6\n1727#1:1786\n1727#1:1766,9\n1727#1:1781\n1727#1:1784,2\n*E\n"})
public final class ComposableSingletons$PlayerScreen_desktopKt {
    public static final ComposableSingletons$PlayerScreen_desktopKt INSTANCE = new ComposableSingletons$PlayerScreen_desktopKt();

    /* JADX INFO: renamed from: lambda$-760639544, reason: not valid java name */
    private static Function3<SnackbarData, Composer, Integer, Unit> f75lambda$760639544 = ComposableLambdaKt.composableLambdaInstance(-760639544, false, (v0, v1, v2) -> {
        return lambda__760639544$lambda$0(v0, v1, v2);
    });

    /* JADX INFO: renamed from: lambda$-1216877723, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f76lambda$1216877723 = ComposableLambdaKt.composableLambdaInstance(-1216877723, false, (v0, v1, v2) -> {
        return lambda__1216877723$lambda$0(v0, v1, v2);
    });
    private static Function2<Composer, Integer, Unit> lambda$1529246400 = ComposableLambdaKt.composableLambdaInstance(1529246400, false, (v0, v1) -> {
        return lambda_1529246400$lambda$0(v0, v1);
    });
    private static Function2<Composer, Integer, Unit> lambda$1378932112 = ComposableLambdaKt.composableLambdaInstance(1378932112, false, (v0, v1) -> {
        return lambda_1378932112$lambda$0(v0, v1);
    });

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -760639544, startOffset = 75141, endOffset = 75392)
    @Composable
    private static final Unit lambda__760639544$lambda$0(SnackbarData data, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter(data, "data");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer.changed(data) ? 4 : 2;
        }
        if (!$composer.shouldExecute(($dirty & 19) != 18, $dirty & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-760639544, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.player.screen.ComposableSingletons$PlayerScreen_desktopKt.lambda$-760639544.<anonymous> (PlayerScreen.desktop.kt:1654)");
            }
            SnackbarKt.Snackbar-sDKtq54(data, (Modifier) null, false, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(8.0f)), Color.copy-wmQWz5c$default(Color.Companion.getBlack-0d7_KjU(), 0.8f, 0.0f, 0.0f, 0.0f, 14, (Object) null), Color.Companion.getWhite-0d7_KjU(), 0L, 0L, 0L, $composer, 221184 | (14 & $dirty), 454);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 1529246400, startOffset = 75636, endOffset = 75666)
    @Composable
    private static final Unit lambda_1529246400$lambda$0(Composer $composer, int $changed) {
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1529246400, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.player.screen.ComposableSingletons$PlayerScreen_desktopKt.lambda$1529246400.<anonymous> (PlayerScreen.desktop.kt:1667)");
            }
            TextKt.Text-Nvy7gAk("Capítulo bloqueado", (Modifier) null, 0L, (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 6, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -1216877723, startOffset = 77590, endOffset = 77646)
    @Composable
    private static final Unit lambda__1216877723$lambda$0(RowScope $this$TextButton, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$TextButton, "$this$TextButton");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1216877723, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.player.screen.ComposableSingletons$PlayerScreen_desktopKt.lambda$-1216877723.<anonymous> (PlayerScreen.desktop.kt:1711)");
            }
            TextKt.Text-Nvy7gAk("Cancelar", (Modifier) null, 0L, (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 6, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 1378932112, startOffset = 77951, endOffset = 78660)
    @Composable
    private static final Unit lambda_1378932112$lambda$0(Composer $composer, int $changed) {
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1378932112, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.player.screen.ComposableSingletons$PlayerScreen_desktopKt.lambda$1378932112.<anonymous> (PlayerScreen.desktop.kt:1726)");
            }
            Modifier modifier$iv = PaddingKt.padding-VpY3zN4(Modifier.Companion, Dp.constructor-impl(14.0f), Dp.constructor-impl(10.0f));
            Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
            MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), verticalAlignment$iv, $composer, 48);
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
            RowScope rowScope = RowScopeInstance.INSTANCE;
            IconKt.Icon-ww6aTOc(LightbulbKt.getLightbulb(Icons.Outlined.INSTANCE), StringResourcesKt.stringResource(String0_commonMainKt.getAction_open_keyboard_tutorial(Res.string.INSTANCE), $composer, 0), SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(20.0f)), ColorKt.Color(4294951175L), $composer, 3456, 0);
            SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8.0f)), $composer, 6);
            TextKt.Text-Nvy7gAk("Atajos", (Modifier) null, Color.Companion.getWhite-0d7_KjU(), (TextAutoSize) null, 0L, (FontStyle) null, FontWeight.Companion.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer, 6).getLabelLarge(), $composer, 1573254, 0, 131002);
            $composer.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }
}
