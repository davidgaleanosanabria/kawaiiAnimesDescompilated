/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.foundation.BackgroundKt
 *  androidx.compose.foundation.layout.Arrangement
 *  androidx.compose.foundation.layout.Arrangement$HorizontalOrVertical
 *  androidx.compose.foundation.layout.Arrangement$Vertical
 *  androidx.compose.foundation.layout.BoxKt
 *  androidx.compose.foundation.layout.BoxScope
 *  androidx.compose.foundation.layout.BoxScopeInstance
 *  androidx.compose.foundation.layout.ColumnKt
 *  androidx.compose.foundation.layout.ColumnScope
 *  androidx.compose.foundation.layout.ColumnScopeInstance
 *  androidx.compose.foundation.layout.PaddingKt
 *  androidx.compose.foundation.layout.SizeKt
 *  androidx.compose.material3.ButtonColors
 *  androidx.compose.material3.ButtonDefaults
 *  androidx.compose.material3.ButtonKt
 *  androidx.compose.material3.MaterialTheme
 *  androidx.compose.material3.TextKt
 *  androidx.compose.runtime.Applier
 *  androidx.compose.runtime.Composable
 *  androidx.compose.runtime.ComposableTarget
 *  androidx.compose.runtime.ComposablesKt
 *  androidx.compose.runtime.Composer
 *  androidx.compose.runtime.ComposerKt
 *  androidx.compose.runtime.CompositionLocalMap
 *  androidx.compose.runtime.RecomposeScopeImplKt
 *  androidx.compose.runtime.ScopeUpdateScope
 *  androidx.compose.runtime.Updater
 *  androidx.compose.runtime.internal.FunctionKeyMeta
 *  androidx.compose.ui.Alignment
 *  androidx.compose.ui.Alignment$Horizontal
 *  androidx.compose.ui.ComposedModifierKt
 *  androidx.compose.ui.Modifier
 *  androidx.compose.ui.graphics.Color
 *  androidx.compose.ui.layout.MeasurePolicy
 *  androidx.compose.ui.node.ComposeUiNode
 *  androidx.compose.ui.text.TextStyle
 *  androidx.compose.ui.text.style.TextAlign
 *  androidx.compose.ui.unit.Dp
 *  kotlin.Metadata
 *  kotlin.Unit
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 */
package com.darkdeveloper.kawaiianimes.ui.player.screen;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material3.ButtonColors;
import androidx.compose.material3.ButtonDefaults;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.FunctionKeyMeta;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.unit.Dp;
import com.darkdeveloper.kawaiianimes.ui.branding.StateMascotKt;
import com.darkdeveloper.kawaiianimes.ui.branding.StateMascotPose;
import com.darkdeveloper.kawaiianimes.ui.player.screen.ComposableSingletons$AdBlockDetectOverlayKt;
import com.darkdeveloper.kawaiianimes.ui.util.KeyboardScrollKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

@Metadata(mv={2, 4, 0}, k=2, xi=48, d1={"\u0000 \n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a7\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005H\u0007b\u0002\b\u0007b\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u00a2\u0006\u0002\u0010\u0006\u00a8\u0006\u000b"}, d2={"AdBlockDetectOverlay", "", "onBackClick", "Lkotlin/Function0;", "modifier", "Landroidx/compose/ui/Modifier;", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "KawaiiAnimesKMP:composeApp"})
@SourceDebugExtension(value={"SMAP\nAdBlockDetectOverlay.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AdBlockDetectOverlay.kt\ncom/darkdeveloper/kawaiianimes/ui/player/screen/AdBlockDetectOverlayKt\n+ 2 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 6 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n*L\n1#1,74:1\n70#2:75\n68#2,8:76\n77#2:145\n81#3,6:84\n88#3,6:99\n81#3,6:114\n88#3,6:129\n96#3:140\n96#3:144\n402#4,9:90\n411#4:105\n402#4,9:120\n411#4:135\n412#4,2:138\n412#4,2:142\n142#5:106\n142#5:107\n142#5:136\n142#5:137\n87#6,6:108\n94#6:141\n*S KotlinDebug\n*F\n+ 1 AdBlockDetectOverlay.kt\ncom/darkdeveloper/kawaiianimes/ui/player/screen/AdBlockDetectOverlayKt\n*L\n36#1:75\n36#1:76,8\n36#1:145\n36#1:84,6\n36#1:99,6\n42#1:114,6\n42#1:129,6\n42#1:140\n36#1:144\n36#1:90,9\n36#1:105\n42#1:120,9\n42#1:135\n42#1:138,2\n36#1:142,2\n43#1:106\n45#1:107\n47#1:136\n67#1:137\n42#1:108,6\n42#1:141\n*E\n"})
public final class AdBlockDetectOverlayKt {
    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-2111691792, startOffset=1321, endOffset=2767)
    private static void AdBlockDetectOverlay(Function0<Unit> onBackClick, Modifier modifier, Composer $composer, int $changed, int n) {
        void var2_2;
        int $dirty;
        block19: {
            int n2;
            int n3;
            block18: {
                block17: {
                    Intrinsics.checkNotNullParameter(onBackClick, (String)"onBackClick");
                    $composer = $composer.startRestartGroup(-2111691792);
                    $dirty = $changed;
                    if (($changed & 6) == 0) {
                        $dirty |= $composer.changedInstance(onBackClick) ? 4 : 2;
                    }
                    if ((n & 2) == 0) break block17;
                    n3 = $dirty;
                    n2 = 48;
                    break block18;
                }
                if (($changed & 0x30) != 0) break block19;
                n3 = $dirty;
                n2 = $composer.changed((Object)modifier) ? 32 : 16;
            }
            $dirty = n3 | n2;
        }
        if ($composer.shouldExecute(($dirty & 0x13) != 18, $dirty & 1)) {
            void $composer2;
            void modifier$iv$iv;
            void modifier$iv;
            void horizontalAlignment$iv;
            void verticalArrangement$iv;
            void $composer3;
            Alignment.Horizontal measurePolicy$iv$iv;
            void modifier$iv$iv2;
            void contentAlignment$iv;
            if ((n & 2) != 0) {
                modifier = (Modifier)Modifier.Companion;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-2111691792, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.player.screen.AdBlockDetectOverlay (AdBlockDetectOverlay.kt:34)");
            }
            Modifier modifier2 = BackgroundKt.background-bw27NRU$default((Modifier)SizeKt.fillMaxSize$default((Modifier)modifier, (float)0.0f, (int)1, null), (long)Color.copy-wmQWz5c$default((long)Color.Companion.getBlack-0d7_KjU(), (float)0.9f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), null, (int)2, null);
            Alignment alignment = Alignment.Companion.getCenter();
            Composer $composer$iv = $composer;
            MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy((Alignment)contentAlignment$iv, (boolean)false);
            Composer $composer$iv$iv = $composer$iv;
            int compositeKeyHash$iv$iv22 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv, (int)0));
            CompositionLocalMap localMap$iv$iv = $composer$iv$iv.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv, (Modifier)modifier$iv$iv2);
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
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)compositeKeyHash$iv$iv22, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)materialized$iv$iv, (Function2)ComposeUiNode.Companion.getSetModifier());
            Composer $composer$iv2 = $composer$iv$iv$iv;
            BoxScope cfr_ignored_0 = (BoxScope)BoxScopeInstance.INSTANCE;
            Arrangement.HorizontalOrVertical compositeKeyHash$iv$iv22 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)16.0f));
            measurePolicy$iv$iv = Alignment.Companion.getCenterHorizontally();
            localMap$iv$iv = KeyboardScrollKt.verticalScrollWithKeyboard(PaddingKt.padding-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)32.0f)), false, null, false, (Composer)$composer3, 6, 7);
            compositeKeyHash$iv$iv22 = (Arrangement.Vertical)compositeKeyHash$iv$iv22;
            $composer$iv2 = $composer3;
            measurePolicy$iv = ColumnKt.columnMeasurePolicy((Arrangement.Vertical)verticalArrangement$iv, (Alignment.Horizontal)horizontalAlignment$iv, (Composer)$composer$iv2, (int)54);
            verticalArrangement$iv = modifier$iv;
            Composer $composer$iv$iv2 = $composer$iv2;
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv2, (int)0));
            CompositionLocalMap localMap$iv$iv2 = $composer$iv$iv2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv2, (Modifier)modifier$iv$iv);
            Function0 function02 = ComposeUiNode.Companion.getConstructor();
            Composer $composer$iv$iv$iv2 = $composer$iv$iv2;
            if (!($composer$iv$iv$iv2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer$iv$iv$iv2.startReusableNode();
            if ($composer$iv$iv$iv2.getInserting()) {
                void factory$iv$iv$iv;
                $composer$iv$iv$iv2.createNode((Function0)factory$iv$iv$iv);
            } else {
                $composer$iv$iv$iv2.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl((Composer)$composer$iv$iv$iv2);
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)measurePolicy$iv$iv, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)localMap$iv$iv2, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)compositeKeyHash$iv$iv, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)materialized$iv$iv2, (Function2)ComposeUiNode.Companion.getSetModifier());
            Composer $composer$iv3 = $composer$iv$iv$iv2;
            ColumnScope cfr_ignored_1 = (ColumnScope)ColumnScopeInstance.INSTANCE;
            StateMascotKt.StateMascot-6a0pyJM(StateMascotPose.Error, null, Dp.constructor-impl((float)68.0f), (Composer)$composer2, 390, 2);
            long l = Color.Companion.getWhite-0d7_KjU();
            TextStyle textStyle = MaterialTheme.INSTANCE.getTypography((Composer)$composer2, 6).getTitleMedium();
            int n4 = TextAlign.Companion.getCenter-e0LSkKk();
            TextKt.Text-Nvy7gAk((String)"La conexi\u00f3n de anuncios est\u00e1 bloqueada", null, (long)l, null, (long)0L, null, null, null, (long)0L, null, (TextAlign)TextAlign.box-impl((int)n4), (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, (TextStyle)textStyle, (Composer)$composer2, (int)390, (int)0, (int)130042);
            l = Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.7f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null);
            textStyle = MaterialTheme.INSTANCE.getTypography((Composer)$composer2, 6).getBodyMedium();
            n4 = TextAlign.Companion.getCenter-e0LSkKk();
            TextKt.Text-Nvy7gAk((String)"1. Si usas AdAway u otro bloqueador, excluye Kawaii Animes del filtro o pausa el bloqueo.\n\n2. Si tu DNS privado filtra anuncios, cambia a uno sin filtrado. Despu\u00e9s vuelve a Kawaii.", null, (long)l, null, (long)0L, null, null, null, (long)0L, null, (TextAlign)TextAlign.box-impl((int)n4), (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, (TextStyle)textStyle, (Composer)$composer2, (int)390, (int)0, (int)130042);
            textStyle = ButtonDefaults.INSTANCE.buttonColors-ro_MJ88(MaterialTheme.INSTANCE.getColorScheme((Composer)$composer2, 6).getPrimary-0d7_KjU(), Color.Companion.getWhite-0d7_KjU(), 0L, 0L, (Composer)$composer2, 24624, 12);
            Modifier modifier3 = PaddingKt.padding-qDBjuR0$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (float)Dp.constructor-impl((float)8.0f), (float)0.0f, (float)0.0f, (int)13, null);
            ButtonKt.Button(onBackClick, (Modifier)modifier3, (boolean)false, null, (ButtonColors)textStyle, null, null, null, null, ComposableSingletons$AdBlockDetectOverlayKt.INSTANCE.getLambda$-1640776740$KawaiiAnimesKMP_composeApp(), (Composer)$composer2, (int)(0x30000030 | 0xE & $dirty), (int)492);
            $composer$iv$iv$iv2.endNode();
            $composer$iv$iv$iv.endNode();
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            $composer.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScope = var2_2.endRestartGroup();
        if (scopeUpdateScope != null) {
            void var3_3;
            void var1_1;
            Function0<Unit> function0;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> AdBlockDetectOverlayKt.AdBlockDetectOverlay$lambda$1(function0, (Modifier)var1_1, (int)var3_3, n, arg_0, arg_1));
            return;
        }
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit AdBlockDetectOverlay$lambda$1(Function0 $onBackClick, Modifier $modifier, int $$changed, int $$default, Composer $composer, int $force) {
        block19: {
            Modifier modifier;
            int n;
            Function0 function0;
            Composer composer;
            void var4_6;
            int n2;
            block18: {
                int n3;
                int n4;
                block17: {
                    block16: {
                        void var2_2;
                        var4_6 = n2;
                        n2 = RecomposeScopeImplKt.updateChangedFlags((int)(var2_2 | 1));
                        composer = $composer;
                        function0 = $onBackClick;
                        Intrinsics.checkNotNullParameter((Object)function0, (String)"onBackClick");
                        composer = composer.startRestartGroup(-2111691792);
                        n = n2;
                        if ((n2 & 6) == 0) {
                            n |= composer.changedInstance((Object)function0) ? 4 : 2;
                        }
                        if ((var4_6 & 2) == 0) break block16;
                        n4 = n;
                        n3 = 48;
                        break block17;
                    }
                    if ((n2 & 0x30) != 0) break block18;
                    n4 = n;
                    n3 = composer.changed((Object)modifier) ? 32 : 16;
                }
                n = n4 | n3;
            }
            if (composer.shouldExecute((n & 0x13) != 18, n & 1)) {
                if ((var4_6 & 2) != 0) {
                    modifier = (Modifier)Modifier.Companion;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart((int)-2111691792, (int)n, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.player.screen.AdBlockDetectOverlay (AdBlockDetectOverlay.kt:34)");
                }
                Modifier modifier2 = BackgroundKt.background-bw27NRU$default((Modifier)SizeKt.fillMaxSize$default((Modifier)modifier, (float)0.0f, (int)1, null), (long)Color.copy-wmQWz5c$default((long)Color.Companion.getBlack-0d7_KjU(), (float)0.9f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), null, (int)2, null);
                Alignment alignment = Alignment.Companion.getCenter();
                Composer composer2 = composer;
                alignment = BoxKt.maybeCachedBoxMeasurePolicy((Alignment)alignment, (boolean)false);
                int n5 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)composer2, (int)0));
                CompositionLocalMap compositionLocalMap = composer2.getCurrentCompositionLocalMap();
                modifier2 = ComposedModifierKt.materializeModifier((Composer)composer2, (Modifier)modifier2);
                Function0 function02 = ComposeUiNode.Companion.getConstructor();
                if (!(composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer2.startReusableNode();
                if (composer2.getInserting()) {
                    composer2.createNode(function02);
                } else {
                    composer2.useNode();
                }
                function02 = Updater.constructor-impl((Composer)composer2);
                Updater.set-impl((Composer)function02, (Object)alignment, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl((Composer)function02, (Object)compositionLocalMap, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl((Composer)function02, (Object)n5, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl((Composer)function02, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl((Composer)function02, (Object)modifier2, (Function2)ComposeUiNode.Companion.getSetModifier());
                modifier2 = composer2;
                BoxScope cfr_ignored_0 = (BoxScope)BoxScopeInstance.INSTANCE;
                Arrangement.HorizontalOrVertical horizontalOrVertical = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)16.0f));
                alignment = Alignment.Companion.getCenterHorizontally();
                compositionLocalMap = KeyboardScrollKt.verticalScrollWithKeyboard(PaddingKt.padding-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)32.0f)), false, null, false, (Composer)modifier2, 6, 7);
                horizontalOrVertical = (Arrangement.Vertical)horizontalOrVertical;
                alignment = ColumnKt.columnMeasurePolicy((Arrangement.Vertical)horizontalOrVertical, (Alignment.Horizontal)alignment, (Composer)modifier2, (int)54);
                horizontalOrVertical = compositionLocalMap;
                int n6 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)modifier2, (int)0));
                function02 = modifier2.getCurrentCompositionLocalMap();
                horizontalOrVertical = ComposedModifierKt.materializeModifier((Composer)modifier2, (Modifier)horizontalOrVertical);
                Function0 function03 = ComposeUiNode.Companion.getConstructor();
                if (!(modifier2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                modifier2.startReusableNode();
                if (modifier2.getInserting()) {
                    modifier2.createNode(function03);
                } else {
                    modifier2.useNode();
                }
                function03 = Updater.constructor-impl((Composer)modifier2);
                Updater.set-impl((Composer)function03, (Object)alignment, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl((Composer)function03, (Object)function02, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl((Composer)function03, (Object)n6, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl((Composer)function03, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl((Composer)function03, (Object)horizontalOrVertical, (Function2)ComposeUiNode.Companion.getSetModifier());
                alignment = modifier2;
                ColumnScope cfr_ignored_1 = (ColumnScope)ColumnScopeInstance.INSTANCE;
                StateMascotKt.StateMascot-6a0pyJM(StateMascotPose.Error, null, Dp.constructor-impl((float)68.0f), (Composer)alignment, 390, 2);
                long l = Color.Companion.getWhite-0d7_KjU();
                horizontalOrVertical = MaterialTheme.INSTANCE.getTypography((Composer)alignment, 6).getTitleMedium();
                n6 = TextAlign.Companion.getCenter-e0LSkKk();
                TextKt.Text-Nvy7gAk((String)"La conexi\u00f3n de anuncios est\u00e1 bloqueada", null, (long)l, null, (long)0L, null, null, null, (long)0L, null, (TextAlign)TextAlign.box-impl((int)n6), (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, (TextStyle)horizontalOrVertical, (Composer)alignment, (int)390, (int)0, (int)130042);
                l = Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.7f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null);
                horizontalOrVertical = MaterialTheme.INSTANCE.getTypography((Composer)alignment, 6).getBodyMedium();
                n6 = TextAlign.Companion.getCenter-e0LSkKk();
                TextKt.Text-Nvy7gAk((String)"1. Si usas AdAway u otro bloqueador, excluye Kawaii Animes del filtro o pausa el bloqueo.\n\n2. Si tu DNS privado filtra anuncios, cambia a uno sin filtrado. Despu\u00e9s vuelve a Kawaii.", null, (long)l, null, (long)0L, null, null, null, (long)0L, null, (TextAlign)TextAlign.box-impl((int)n6), (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, (TextStyle)horizontalOrVertical, (Composer)alignment, (int)390, (int)0, (int)130042);
                horizontalOrVertical = ButtonDefaults.INSTANCE.buttonColors-ro_MJ88(MaterialTheme.INSTANCE.getColorScheme((Composer)alignment, 6).getPrimary-0d7_KjU(), Color.Companion.getWhite-0d7_KjU(), 0L, 0L, (Composer)alignment, 24624, 12);
                Modifier modifier3 = PaddingKt.padding-qDBjuR0$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (float)Dp.constructor-impl((float)8.0f), (float)0.0f, (float)0.0f, (int)13, null);
                ButtonKt.Button((Function0)function0, (Modifier)modifier3, (boolean)false, null, (ButtonColors)horizontalOrVertical, null, null, null, null, ComposableSingletons$AdBlockDetectOverlayKt.INSTANCE.getLambda$-1640776740$KawaiiAnimesKMP_composeApp(), (Composer)alignment, (int)(0x30000030 | 0xE & n), (int)492);
                modifier2.endNode();
                composer2.endNode();
                if (ComposerKt.isTraceInProgress()) {
                    // empty if block
                }
            } else {
                composer.skipToGroupEnd();
            }
            ScopeUpdateScope scopeUpdateScope = composer.endRestartGroup();
            if (scopeUpdateScope == null) break block19;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> AdBlockDetectOverlayKt.AdBlockDetectOverlay$lambda$1(function0, modifier, n2, (int)var4_6, arg_0, arg_1));
        }
        return Unit.INSTANCE;
    }
}

