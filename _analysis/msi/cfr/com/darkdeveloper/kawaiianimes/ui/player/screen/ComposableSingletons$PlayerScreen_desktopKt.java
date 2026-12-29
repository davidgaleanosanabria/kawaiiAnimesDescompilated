/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.foundation.layout.Arrangement
 *  androidx.compose.foundation.layout.Arrangement$Horizontal
 *  androidx.compose.foundation.layout.PaddingKt
 *  androidx.compose.foundation.layout.RowKt
 *  androidx.compose.foundation.layout.RowScope
 *  androidx.compose.foundation.layout.RowScopeInstance
 *  androidx.compose.foundation.layout.SizeKt
 *  androidx.compose.foundation.layout.SpacerKt
 *  androidx.compose.foundation.shape.RoundedCornerShape
 *  androidx.compose.foundation.shape.RoundedCornerShapeKt
 *  androidx.compose.material.icons.Icons$Outlined
 *  androidx.compose.material.icons.outlined.LightbulbKt
 *  androidx.compose.material3.IconKt
 *  androidx.compose.material3.MaterialTheme
 *  androidx.compose.material3.SnackbarData
 *  androidx.compose.material3.SnackbarKt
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
 *  androidx.compose.ui.Alignment$Vertical
 *  androidx.compose.ui.ComposedModifierKt
 *  androidx.compose.ui.Modifier
 *  androidx.compose.ui.graphics.Color
 *  androidx.compose.ui.graphics.ColorKt
 *  androidx.compose.ui.graphics.Shape
 *  androidx.compose.ui.graphics.vector.ImageVector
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
 *  org.jetbrains.compose.resources.StringResource
 *  org.jetbrains.compose.resources.StringResourcesKt
 */
package com.darkdeveloper.kawaiianimes.ui.player.screen;

import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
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
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontWeight;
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
import org.jetbrains.compose.resources.StringResource;
import org.jetbrains.compose.resources.StringResourcesKt;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
@Metadata(mv={2, 4, 0}, k=3, xi=48)
@SourceDebugExtension(value={"SMAP\nPlayerScreen.desktop.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PlayerScreen.desktop.kt\ncom/darkdeveloper/kawaiianimes/ui/player/screen/ComposableSingletons$PlayerScreen_desktopKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n*L\n1#1,1747:1\n142#2:1748\n142#2:1749\n142#2:1782\n142#2:1783\n99#3:1750\n96#3,9:1751\n106#3:1787\n81#4,6:1760\n88#4,6:1775\n96#4:1786\n402#5,9:1766\n411#5:1781\n412#5,2:1784\n*S KotlinDebug\n*F\n+ 1 PlayerScreen.desktop.kt\ncom/darkdeveloper/kawaiianimes/ui/player/screen/ComposableSingletons$PlayerScreen_desktopKt\n*L\n1659#1:1748\n1728#1:1749\n1735#1:1782\n1737#1:1783\n1727#1:1750\n1727#1:1751,9\n1727#1:1787\n1727#1:1760,6\n1727#1:1775,6\n1727#1:1786\n1727#1:1766,9\n1727#1:1781\n1727#1:1784,2\n*E\n"})
public final class ComposableSingletons$PlayerScreen_desktopKt {
    public static final ComposableSingletons$PlayerScreen_desktopKt INSTANCE = new ComposableSingletons$PlayerScreen_desktopKt();
    private static Function3<SnackbarData, Composer, Integer, Unit> lambda$-760639544 = (Function3)ComposableLambdaKt.composableLambdaInstance((int)-760639544, (boolean)false, ComposableSingletons$PlayerScreen_desktopKt::lambda__760639544$lambda$0);
    private static Function3<RowScope, Composer, Integer, Unit> lambda$-1216877723 = (Function3)ComposableLambdaKt.composableLambdaInstance((int)-1216877723, (boolean)false, ComposableSingletons$PlayerScreen_desktopKt::lambda__1216877723$lambda$0);
    private static Function2<Composer, Integer, Unit> lambda$1529246400 = (Function2)ComposableLambdaKt.composableLambdaInstance((int)1529246400, (boolean)false, ComposableSingletons$PlayerScreen_desktopKt::lambda_1529246400$lambda$0);
    private static Function2<Composer, Integer, Unit> lambda$1378932112 = (Function2)ComposableLambdaKt.composableLambdaInstance((int)1378932112, (boolean)false, ComposableSingletons$PlayerScreen_desktopKt::lambda_1378932112$lambda$0);

    public static Function3<SnackbarData, Composer, Integer, Unit> getLambda$-760639544$KawaiiAnimesKMP_composeApp() {
        return lambda$-760639544;
    }

    public static Function3<RowScope, Composer, Integer, Unit> getLambda$-1216877723$KawaiiAnimesKMP_composeApp() {
        return lambda$-1216877723;
    }

    public static Function2<Composer, Integer, Unit> getLambda$1529246400$KawaiiAnimesKMP_composeApp() {
        return lambda$1529246400;
    }

    public static Function2<Composer, Integer, Unit> getLambda$1378932112$KawaiiAnimesKMP_composeApp() {
        return lambda$1378932112;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-760639544, startOffset=75141, endOffset=75392)
    private static final Unit lambda__760639544$lambda$0(SnackbarData data, Composer $composer, int $changed) {
        void var2_2;
        Intrinsics.checkNotNullParameter((Object)data, (String)"data");
        int $dirty = $changed;
        if ((var2_2 & 6) == 0) {
            $dirty |= $composer.changed((Object)data) ? 4 : 2;
        }
        if ($composer.shouldExecute(($dirty & 0x13) != 18, $dirty & 1)) {
            void var3_4;
            SnackbarData snackbarData;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-760639544, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.player.screen.ComposableSingletons$PlayerScreen_desktopKt.lambda$-760639544.<anonymous> (PlayerScreen.desktop.kt:1654)");
            }
            long l = Color.copy-wmQWz5c$default((long)Color.Companion.getBlack-0d7_KjU(), (float)0.8f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null);
            long l2 = Color.Companion.getWhite-0d7_KjU();
            RoundedCornerShape roundedCornerShape = RoundedCornerShapeKt.RoundedCornerShape-0680j_4((float)Dp.constructor-impl((float)8.0f));
            SnackbarKt.Snackbar-sDKtq54((SnackbarData)snackbarData, null, (boolean)false, (Shape)((Shape)roundedCornerShape), (long)l, (long)l2, (long)0L, (long)0L, (long)0L, (Composer)$composer, (int)(0x36000 | 0xE & var3_4), (int)454);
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
    @FunctionKeyMeta(key=-1216877723, startOffset=77590, endOffset=77646)
    private static final Unit lambda__1216877723$lambda$0(RowScope $this$TextButton, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter((Object)$this$TextButton, (String)"$this$TextButton");
        if ($composer.shouldExecute(($changed & 0x11) != 16, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                void var2_2;
                ComposerKt.traceEventStart((int)-1216877723, (int)var2_2, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.player.screen.ComposableSingletons$PlayerScreen_desktopKt.lambda$-1216877723.<anonymous> (PlayerScreen.desktop.kt:1711)");
            }
            TextKt.Text-Nvy7gAk((String)"Cancelar", null, (long)0L, null, (long)0L, null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer, (int)6, (int)0, (int)262142);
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
    @FunctionKeyMeta(key=1529246400, startOffset=75636, endOffset=75666)
    private static final Unit lambda_1529246400$lambda$0(Composer $composer, int $changed) {
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                void var1_1;
                ComposerKt.traceEventStart((int)1529246400, (int)var1_1, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.player.screen.ComposableSingletons$PlayerScreen_desktopKt.lambda$1529246400.<anonymous> (PlayerScreen.desktop.kt:1667)");
            }
            TextKt.Text-Nvy7gAk((String)"Cap\u00edtulo bloqueado", null, (long)0L, null, (long)0L, null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer, (int)6, (int)0, (int)262142);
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
    @FunctionKeyMeta(key=1378932112, startOffset=77951, endOffset=78660)
    private static final Unit lambda_1378932112$lambda$0(Composer $composer, int $changed2) {
        if ($composer.shouldExecute(($changed2 & 3) != 2, $changed2 & 1)) {
            ImageVector imageVector;
            void var3_5;
            Composer measurePolicy$iv$iv;
            void modifier$iv$iv;
            void verticalAlignment$iv;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)1378932112, (int)$changed2, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.player.screen.ComposableSingletons$PlayerScreen_desktopKt.lambda$1378932112.<anonymous> (PlayerScreen.desktop.kt:1726)");
            }
            Modifier $changed2 = PaddingKt.padding-VpY3zN4((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)14.0f), (float)Dp.constructor-impl((float)10.0f));
            Alignment.Vertical vertical = Alignment.Companion.getCenterVertically();
            Composer $composer$iv = $composer;
            $composer = Arrangement.INSTANCE.getStart();
            Composer measurePolicy$iv = RowKt.rowMeasurePolicy((Arrangement.Horizontal)$composer, (Alignment.Vertical)verticalAlignment$iv, (Composer)$composer$iv, (int)48);
            Composer $composer$iv$iv = $composer$iv;
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv, (int)0));
            CompositionLocalMap localMap$iv$iv = $composer$iv$iv.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv, (Modifier)modifier$iv$iv);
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
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)measurePolicy$iv$iv, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)localMap$iv$iv, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)((int)var3_5), (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)imageVector, (Function2)ComposeUiNode.Companion.getSetModifier());
            Composer $composer$iv2 = $composer$iv$iv$iv;
            RowScope cfr_ignored_0 = (RowScope)RowScopeInstance.INSTANCE;
            imageVector = LightbulbKt.getLightbulb((Icons.Outlined)Icons.Outlined.INSTANCE);
            String string2 = StringResourcesKt.stringResource((StringResource)String0_commonMainKt.getAction_open_keyboard_tutorial(Res.string.INSTANCE), (Composer)$composer, (int)0);
            long l = ColorKt.Color((long)4294951175L);
            Modifier modifier = SizeKt.size-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)20.0f));
            IconKt.Icon-ww6aTOc((ImageVector)imageVector, (String)string2, (Modifier)modifier, (long)l, (Composer)$composer, (int)3456, (int)0);
            SpacerKt.Spacer((Modifier)SizeKt.width-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)8.0f)), (Composer)$composer, (int)6);
            long l2 = Color.Companion.getWhite-0d7_KjU();
            imageVector = MaterialTheme.INSTANCE.getTypography($composer, 6).getLabelLarge();
            string2 = FontWeight.Companion.getSemiBold();
            TextKt.Text-Nvy7gAk((String)"Atajos", null, (long)l2, null, (long)0L, null, (FontWeight)string2, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, (TextStyle)imageVector, (Composer)var0, (int)1573254, (int)0, (int)131002);
            vertical.endNode();
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            var0.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}

