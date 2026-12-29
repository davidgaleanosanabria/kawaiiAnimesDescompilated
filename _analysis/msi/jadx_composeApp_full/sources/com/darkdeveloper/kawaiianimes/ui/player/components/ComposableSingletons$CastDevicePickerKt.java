package com.darkdeveloper.kawaiianimes.ui.player.components;

import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.foundation.text.TextAutoSize;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.rounded.CloseKt;
import androidx.compose.material.icons.rounded.OpenInNewKt;
import androidx.compose.material.icons.rounded.RefreshKt;
import androidx.compose.material3.IconKt;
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
import androidx.compose.ui.graphics.Color;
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
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: CastDevicePicker.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/components/ComposableSingletons$CastDevicePickerKt.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 48)
@SourceDebugExtension({"SMAP\nCastDevicePicker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CastDevicePicker.kt\ncom/darkdeveloper/kawaiianimes/ui/player/components/ComposableSingletons$CastDevicePickerKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n*L\n1#1,170:1\n142#2:171\n142#2:172\n142#2:208\n142#2:209\n142#2:210\n142#2:211\n87#3:173\n85#3,8:174\n94#3:207\n81#4,6:182\n88#4,6:197\n96#4:206\n402#5,9:188\n411#5,3:203\n*S KotlinDebug\n*F\n+ 1 CastDevicePicker.kt\ncom/darkdeveloper/kawaiianimes/ui/player/components/ComposableSingletons$CastDevicePickerKt\n*L\n80#1:171\n109#1:172\n120#1:208\n121#1:209\n125#1:210\n126#1:211\n109#1:173\n109#1:174,8\n109#1:207\n109#1:182,6\n109#1:197,6\n109#1:206\n109#1:188,9\n109#1:203,3\n*E\n"})
public final class ComposableSingletons$CastDevicePickerKt {
    public static final ComposableSingletons$CastDevicePickerKt INSTANCE = new ComposableSingletons$CastDevicePickerKt();
    private static Function2<Composer, Integer, Unit> lambda$483656685 = ComposableLambdaKt.composableLambdaInstance(483656685, false, (v0, v1) -> {
        return lambda_483656685$lambda$0(v0, v1);
    });

    /* JADX INFO: renamed from: lambda$-1952356911, reason: not valid java name */
    private static Function3<LazyItemScope, Composer, Integer, Unit> f68lambda$1952356911 = ComposableLambdaKt.composableLambdaInstance(-1952356911, false, (v0, v1, v2) -> {
        return lambda__1952356911$lambda$0(v0, v1, v2);
    });
    private static Function3<LazyItemScope, Composer, Integer, Unit> lambda$1006188908 = ComposableLambdaKt.composableLambdaInstance(1006188908, false, (v0, v1, v2) -> {
        return lambda_1006188908$lambda$0(v0, v1, v2);
    });
    private static Function3<LazyItemScope, Composer, Integer, Unit> lambda$1225999793 = ComposableLambdaKt.composableLambdaInstance(1225999793, false, (v0, v1, v2) -> {
        return lambda_1225999793$lambda$0(v0, v1, v2);
    });

    /* JADX INFO: renamed from: lambda$-618918569, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f69lambda$618918569 = ComposableLambdaKt.composableLambdaInstance(-618918569, false, (v0, v1, v2) -> {
        return lambda__618918569$lambda$0(v0, v1, v2);
    });
    private static Function3<RowScope, Composer, Integer, Unit> lambda$1015624156 = ComposableLambdaKt.composableLambdaInstance(1015624156, false, (v0, v1, v2) -> {
        return lambda_1015624156$lambda$0(v0, v1, v2);
    });

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 483656685, startOffset = 4236, endOffset = 4372)
    @Composable
    private static final Unit lambda_483656685$lambda$0(Composer $composer, int $changed) {
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(483656685, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.player.components.ComposableSingletons$CastDevicePickerKt.lambda$483656685.<anonymous> (CastDevicePicker.kt:79)");
            }
            IconKt.Icon-ww6aTOc(CloseKt.getClose(Icons.Rounded.INSTANCE), "Cerrar", SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(21.0f)), Color.Companion.getWhite-0d7_KjU(), $composer, 3504, 0);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -1952356911, startOffset = 5234, endOffset = 5270)
    @Composable
    private static final Unit lambda__1952356911$lambda$0(LazyItemScope $this$item, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$item, "$this$item");
        if ($composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1952356911, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.player.components.ComposableSingletons$CastDevicePickerKt.lambda$-1952356911.<anonymous> (CastDevicePicker.kt:90)");
            }
            CastDevicePickerKt.CastSectionLabel("ÚLTIMO USADO", $composer, 6);
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 1006188908, startOffset = 5581, endOffset = 5623)
    @Composable
    private static final Unit lambda_1006188908$lambda$0(LazyItemScope $this$item, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$item, "$this$item");
        if ($composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1006188908, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.player.components.ComposableSingletons$CastDevicePickerKt.lambda$1006188908.<anonymous> (CastDevicePicker.kt:92)");
            }
            CastDevicePickerKt.CastSectionLabel("OTROS DISPOSITIVOS", $composer, 6);
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 1225999793, startOffset = 6679, endOffset = 7222)
    @Composable
    private static final Unit lambda_1225999793$lambda$0(LazyItemScope $this$item, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$item, "$this$item");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1225999793, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.player.components.ComposableSingletons$CastDevicePickerKt.lambda$1225999793.<anonymous> (CastDevicePicker.kt:108)");
            }
            Modifier modifier$iv = PaddingKt.padding-3ABfNKs(Modifier.Companion, Dp.constructor-impl(10.0f));
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(8.0f));
            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer, 6);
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
            TextKt.Text-Nvy7gAk("No encontramos dispositivos", (Modifier) null, Color.Companion.getWhite-0d7_KjU(), (TextAutoSize) null, 0L, (FontStyle) null, FontWeight.Companion.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 1573254, 0, 262074);
            TextKt.Text-Nvy7gAk("Conecta ambos dispositivos a la misma red local. Comprueba que la TV esté encendida y permita transmitir contenido.", (Modifier) null, CastOverlayKt.getCastMuted(), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer, 6).getBodySmall(), $composer, 6, 0, 131066);
            $composer.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -618918569, startOffset = 7624, endOffset = 7911)
    @Composable
    private static final Unit lambda__618918569$lambda$0(RowScope $this$TextButton, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$TextButton, "$this$TextButton");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-618918569, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.player.components.ComposableSingletons$CastDevicePickerKt.lambda$-618918569.<anonymous> (CastDevicePicker.kt:119)");
            }
            IconKt.Icon-ww6aTOc(RefreshKt.getRefresh(Icons.Rounded.INSTANCE), (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(17.0f)), CastOverlayKt.getCastMuted(), $composer, 432, 0);
            SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(4.0f)), $composer, 6);
            TextKt.Text-Nvy7gAk("Buscar de nuevo", (Modifier) null, CastOverlayKt.getCastMuted(), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer, 6).getLabelMedium(), $composer, 6, 0, 131066);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 1015624156, startOffset = 8029, endOffset = 8338)
    @Composable
    private static final Unit lambda_1015624156$lambda$0(RowScope $this$TextButton, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$TextButton, "$this$TextButton");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1015624156, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.player.components.ComposableSingletons$CastDevicePickerKt.lambda$1015624156.<anonymous> (CastDevicePicker.kt:124)");
            }
            IconKt.Icon-ww6aTOc(OpenInNewKt.getOpenInNew(Icons.Rounded.INSTANCE), "Usar Web Video Caster", SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(16.0f)), CastOverlayKt.getCastMuted(), $composer, 432, 0);
            SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(4.0f)), $composer, 6);
            TextKt.Text-Nvy7gAk("Web Video Caster", (Modifier) null, CastOverlayKt.getCastMuted(), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer, 6).getLabelMedium(), $composer, 6, 0, 131066);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }
}
