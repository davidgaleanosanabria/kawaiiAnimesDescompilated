/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.foundation.layout.Arrangement
 *  androidx.compose.foundation.layout.Arrangement$Vertical
 *  androidx.compose.foundation.layout.ColumnKt
 *  androidx.compose.foundation.layout.ColumnScope
 *  androidx.compose.foundation.layout.ColumnScopeInstance
 *  androidx.compose.foundation.layout.PaddingKt
 *  androidx.compose.foundation.layout.RowScope
 *  androidx.compose.foundation.layout.SizeKt
 *  androidx.compose.foundation.layout.SpacerKt
 *  androidx.compose.foundation.lazy.LazyItemScope
 *  androidx.compose.material.icons.Icons$Rounded
 *  androidx.compose.material.icons.rounded.CloseKt
 *  androidx.compose.material.icons.rounded.OpenInNewKt
 *  androidx.compose.material.icons.rounded.RefreshKt
 *  androidx.compose.material3.IconKt
 *  androidx.compose.material3.MaterialTheme
 *  androidx.compose.material3.TextKt
 *  androidx.compose.runtime.Applier
 *  androidx.compose.runtime.Composable
 *  androidx.compose.runtime.ComposableTarget
 *  androidx.compose.runtime.ComposablesKt
 *  androidx.compose.runtime.Composer
 *  androidx.compose.runtime.ComposerKt
 *  androidx.compose.runtime.CompositionLocalMap
 *  androidx.compose.runtime.Updater
 *  androidx.compose.runtime.internal.ComposableLambdaKt
 *  androidx.compose.runtime.internal.FunctionKeyMeta
 *  androidx.compose.ui.Alignment
 *  androidx.compose.ui.Alignment$Horizontal
 *  androidx.compose.ui.ComposedModifierKt
 *  androidx.compose.ui.Modifier
 *  androidx.compose.ui.graphics.Color
 *  androidx.compose.ui.graphics.vector.ImageVector
 *  androidx.compose.ui.layout.MeasurePolicy
 *  androidx.compose.ui.node.ComposeUiNode
 *  androidx.compose.ui.text.TextStyle
 *  androidx.compose.ui.text.font.FontWeight
 *  androidx.compose.ui.unit.Dp
 *  kotlin.Metadata
 *  kotlin.Unit
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.functions.Function3
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 */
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
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.unit.Dp;
import com.darkdeveloper.kawaiianimes.ui.player.components.CastDevicePickerKt;
import com.darkdeveloper.kawaiianimes.ui.player.components.CastOverlayKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
@Metadata(mv={2, 4, 0}, k=3, xi=48)
@SourceDebugExtension(value={"SMAP\nCastDevicePicker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CastDevicePicker.kt\ncom/darkdeveloper/kawaiianimes/ui/player/components/ComposableSingletons$CastDevicePickerKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n*L\n1#1,170:1\n142#2:171\n142#2:172\n142#2:208\n142#2:209\n142#2:210\n142#2:211\n87#3:173\n85#3,8:174\n94#3:207\n81#4,6:182\n88#4,6:197\n96#4:206\n402#5,9:188\n411#5,3:203\n*S KotlinDebug\n*F\n+ 1 CastDevicePicker.kt\ncom/darkdeveloper/kawaiianimes/ui/player/components/ComposableSingletons$CastDevicePickerKt\n*L\n80#1:171\n109#1:172\n120#1:208\n121#1:209\n125#1:210\n126#1:211\n109#1:173\n109#1:174,8\n109#1:207\n109#1:182,6\n109#1:197,6\n109#1:206\n109#1:188,9\n109#1:203,3\n*E\n"})
public final class ComposableSingletons$CastDevicePickerKt {
    public static final ComposableSingletons$CastDevicePickerKt INSTANCE = new ComposableSingletons$CastDevicePickerKt();
    private static Function2<Composer, Integer, Unit> lambda$483656685 = (Function2)ComposableLambdaKt.composableLambdaInstance((int)483656685, (boolean)false, ComposableSingletons$CastDevicePickerKt::lambda_483656685$lambda$0);
    private static Function3<LazyItemScope, Composer, Integer, Unit> lambda$-1952356911 = (Function3)ComposableLambdaKt.composableLambdaInstance((int)-1952356911, (boolean)false, ComposableSingletons$CastDevicePickerKt::lambda__1952356911$lambda$0);
    private static Function3<LazyItemScope, Composer, Integer, Unit> lambda$1006188908 = (Function3)ComposableLambdaKt.composableLambdaInstance((int)1006188908, (boolean)false, ComposableSingletons$CastDevicePickerKt::lambda_1006188908$lambda$0);
    private static Function3<LazyItemScope, Composer, Integer, Unit> lambda$1225999793 = (Function3)ComposableLambdaKt.composableLambdaInstance((int)1225999793, (boolean)false, ComposableSingletons$CastDevicePickerKt::lambda_1225999793$lambda$0);
    private static Function3<RowScope, Composer, Integer, Unit> lambda$-618918569 = (Function3)ComposableLambdaKt.composableLambdaInstance((int)-618918569, (boolean)false, ComposableSingletons$CastDevicePickerKt::lambda__618918569$lambda$0);
    private static Function3<RowScope, Composer, Integer, Unit> lambda$1015624156 = (Function3)ComposableLambdaKt.composableLambdaInstance((int)1015624156, (boolean)false, ComposableSingletons$CastDevicePickerKt::lambda_1015624156$lambda$0);

    public static Function2<Composer, Integer, Unit> getLambda$483656685$KawaiiAnimesKMP_composeApp() {
        return lambda$483656685;
    }

    public static Function3<LazyItemScope, Composer, Integer, Unit> getLambda$-1952356911$KawaiiAnimesKMP_composeApp() {
        return lambda$-1952356911;
    }

    public static Function3<LazyItemScope, Composer, Integer, Unit> getLambda$1006188908$KawaiiAnimesKMP_composeApp() {
        return lambda$1006188908;
    }

    public static Function3<LazyItemScope, Composer, Integer, Unit> getLambda$1225999793$KawaiiAnimesKMP_composeApp() {
        return lambda$1225999793;
    }

    public static Function3<RowScope, Composer, Integer, Unit> getLambda$-618918569$KawaiiAnimesKMP_composeApp() {
        return lambda$-618918569;
    }

    public static Function3<RowScope, Composer, Integer, Unit> getLambda$1015624156$KawaiiAnimesKMP_composeApp() {
        return lambda$1015624156;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=483656685, startOffset=4236, endOffset=4372)
    private static final Unit lambda_483656685$lambda$0(Composer $composer, int $changed) {
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                void var1_1;
                ComposerKt.traceEventStart((int)483656685, (int)var1_1, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.player.components.ComposableSingletons$CastDevicePickerKt.lambda$483656685.<anonymous> (CastDevicePicker.kt:79)");
            }
            ImageVector imageVector = CloseKt.getClose((Icons.Rounded)Icons.Rounded.INSTANCE);
            long l = Color.Companion.getWhite-0d7_KjU();
            Modifier modifier = SizeKt.size-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)21.0f));
            IconKt.Icon-ww6aTOc((ImageVector)imageVector, (String)"Cerrar", (Modifier)modifier, (long)l, (Composer)$composer, (int)3504, (int)0);
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            Composer composer;
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-1952356911, startOffset=5234, endOffset=5270)
    private static final Unit lambda__1952356911$lambda$0(LazyItemScope $this$item, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter((Object)$this$item, (String)"$this$item");
        if ($composer.shouldExecute(($changed & 0x11) != 16, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                void var2_2;
                ComposerKt.traceEventStart((int)-1952356911, (int)var2_2, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.player.components.ComposableSingletons$CastDevicePickerKt.lambda$-1952356911.<anonymous> (CastDevicePicker.kt:90)");
            }
            CastDevicePickerKt.access$CastSectionLabel("\u00daLTIMO USADO", $composer, 6);
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            void var1_1;
            var1_1.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=1006188908, startOffset=5581, endOffset=5623)
    private static final Unit lambda_1006188908$lambda$0(LazyItemScope $this$item, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter((Object)$this$item, (String)"$this$item");
        if ($composer.shouldExecute(($changed & 0x11) != 16, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                void var2_2;
                ComposerKt.traceEventStart((int)1006188908, (int)var2_2, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.player.components.ComposableSingletons$CastDevicePickerKt.lambda$1006188908.<anonymous> (CastDevicePicker.kt:92)");
            }
            CastDevicePickerKt.access$CastSectionLabel("OTROS DISPOSITIVOS", $composer, 6);
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            void var1_1;
            var1_1.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=1225999793, startOffset=6679, endOffset=7222)
    private static final Unit lambda_1225999793$lambda$0(LazyItemScope $this$item, Composer $composer, int $changed2) {
        Intrinsics.checkNotNullParameter((Object)$this$item, (String)"$this$item");
        if ($composer.shouldExecute(($changed2 & 0x11) != 16, $changed2 & 1)) {
            void var2_3;
            LazyItemScope lazyItemScope;
            LazyItemScope $composer2;
            void var3_5;
            LazyItemScope modifier$iv$iv;
            void verticalArrangement$iv;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)1225999793, (int)$changed2, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.player.components.ComposableSingletons$CastDevicePickerKt.lambda$1225999793.<anonymous> (CastDevicePicker.kt:108)");
            }
            $this$item = PaddingKt.padding-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)10.0f));
            Arrangement.Vertical $changed2 = (Arrangement.Vertical)Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)8.0f));
            Composer $composer$iv = $composer;
            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy((Arrangement.Vertical)verticalArrangement$iv, (Alignment.Horizontal)horizontalAlignment$iv, (Composer)$composer$iv, (int)6);
            Composer $composer$iv$iv = $composer$iv;
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv, (int)0));
            CompositionLocalMap localMap$iv$iv = $composer$iv$iv.getCurrentCompositionLocalMap();
            LazyItemScope materialized$iv$iv = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv, (Modifier)modifier$iv$iv);
            Function0 function0 = ComposeUiNode.Companion.getConstructor();
            Composer $composer$iv$iv$iv = $composer$iv$iv;
            if (!($composer$iv$iv$iv.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer$iv$iv$iv.startReusableNode();
            if ($composer$iv$iv$iv.getInserting()) {
                void factory$iv$iv$iv;
                $composer$iv$iv$iv.createNode((Function0)factory$iv$iv$iv);
            } else {
                $composer$iv$iv$iv.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl((Composer)$composer$iv$iv$iv);
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)var1_1, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)localMap$iv$iv, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)((int)var3_5), (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)materialized$iv$iv, (Function2)ComposeUiNode.Companion.getSetModifier());
            LazyItemScope $composer$iv2 = $composer$iv$iv$iv;
            ColumnScope cfr_ignored_0 = (ColumnScope)ColumnScopeInstance.INSTANCE;
            TextKt.Text-Nvy7gAk((String)"No encontramos dispositivos", null, (long)Color.Companion.getWhite-0d7_KjU(), null, (long)0L, null, (FontWeight)FontWeight.Companion.getBold(), null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer2, (int)1573254, (int)0, (int)262074);
            TextKt.Text-Nvy7gAk((String)"Conecta ambos dispositivos a la misma red local. Comprueba que la TV est\u00e9 encendida y permita transmitir contenido.", null, (long)CastOverlayKt.getCastMuted(), null, (long)0L, null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, (TextStyle)MaterialTheme.INSTANCE.getTypography((Composer)$composer2, 6).getBodySmall(), (Composer)lazyItemScope, (int)6, (int)0, (int)131066);
            var2_3.endNode();
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            var1_1.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-618918569, startOffset=7624, endOffset=7911)
    private static final Unit lambda__618918569$lambda$0(RowScope $this$TextButton, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter((Object)$this$TextButton, (String)"$this$TextButton");
        if ($composer.shouldExecute(($changed & 0x11) != 16, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                void var2_2;
                ComposerKt.traceEventStart((int)-618918569, (int)var2_2, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.player.components.ComposableSingletons$CastDevicePickerKt.lambda$-618918569.<anonymous> (CastDevicePicker.kt:119)");
            }
            IconKt.Icon-ww6aTOc((ImageVector)RefreshKt.getRefresh((Icons.Rounded)Icons.Rounded.INSTANCE), null, (Modifier)SizeKt.size-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)17.0f)), (long)CastOverlayKt.getCastMuted(), (Composer)$composer, (int)432, (int)0);
            SpacerKt.Spacer((Modifier)SizeKt.width-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)4.0f)), (Composer)$composer, (int)6);
            TextKt.Text-Nvy7gAk((String)"Buscar de nuevo", null, (long)CastOverlayKt.getCastMuted(), null, (long)0L, null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, (TextStyle)MaterialTheme.INSTANCE.getTypography($composer, 6).getLabelMedium(), (Composer)$composer, (int)6, (int)0, (int)131066);
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            void var1_1;
            var1_1.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=1015624156, startOffset=8029, endOffset=8338)
    private static final Unit lambda_1015624156$lambda$0(RowScope $this$TextButton, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter((Object)$this$TextButton, (String)"$this$TextButton");
        if ($composer.shouldExecute(($changed & 0x11) != 16, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                void var2_2;
                ComposerKt.traceEventStart((int)1015624156, (int)var2_2, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.player.components.ComposableSingletons$CastDevicePickerKt.lambda$1015624156.<anonymous> (CastDevicePicker.kt:124)");
            }
            IconKt.Icon-ww6aTOc((ImageVector)OpenInNewKt.getOpenInNew((Icons.Rounded)Icons.Rounded.INSTANCE), (String)"Usar Web Video Caster", (Modifier)SizeKt.size-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)16.0f)), (long)CastOverlayKt.getCastMuted(), (Composer)$composer, (int)432, (int)0);
            SpacerKt.Spacer((Modifier)SizeKt.width-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)4.0f)), (Composer)$composer, (int)6);
            TextKt.Text-Nvy7gAk((String)"Web Video Caster", null, (long)CastOverlayKt.getCastMuted(), null, (long)0L, null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, (TextStyle)MaterialTheme.INSTANCE.getTypography($composer, 6).getLabelMedium(), (Composer)$composer, (int)6, (int)0, (int)131066);
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            void var1_1;
            var1_1.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}

