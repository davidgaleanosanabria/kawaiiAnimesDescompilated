/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.foundation.ScrollKt
 *  androidx.compose.foundation.ScrollState
 *  androidx.compose.foundation.layout.Arrangement
 *  androidx.compose.foundation.layout.Arrangement$Vertical
 *  androidx.compose.foundation.layout.BoxKt
 *  androidx.compose.foundation.layout.BoxScope
 *  androidx.compose.foundation.layout.BoxScopeInstance
 *  androidx.compose.foundation.layout.ColumnKt
 *  androidx.compose.foundation.layout.ColumnScope
 *  androidx.compose.foundation.layout.ColumnScopeInstance
 *  androidx.compose.foundation.layout.PaddingKt
 *  androidx.compose.foundation.layout.SizeKt
 *  androidx.compose.material.icons.Icons$Rounded
 *  androidx.compose.material.icons.rounded.DeleteForeverKt
 *  androidx.compose.material3.TextKt
 *  androidx.compose.runtime.Applier
 *  androidx.compose.runtime.Composable
 *  androidx.compose.runtime.ComposableInferredTarget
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
 *  androidx.compose.ui.text.font.FontWeight
 *  androidx.compose.ui.unit.Dp
 *  androidx.compose.ui.unit.TextUnitKt
 *  kotlin.Metadata
 *  kotlin.Unit
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 */
package com.darkdeveloper.kawaiianimes.ui.downloads;

import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.ScrollState;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.rounded.DeleteForeverKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableInferredTarget;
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
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import com.darkdeveloper.kawaiianimes.ui.branding.StateMascotKt;
import com.darkdeveloper.kawaiianimes.ui.branding.StateMascotPose;
import com.darkdeveloper.kawaiianimes.ui.components.ConfirmContent;
import com.darkdeveloper.kawaiianimes.ui.components.DesktopConfirmModalKt;
import com.darkdeveloper.kawaiianimes.ui.components.VipDiscordNoticeKt;
import com.darkdeveloper.kawaiianimes.ui.downloads.DeleteRequest;
import com.darkdeveloper.kawaiianimes.ui.downloads.DownloadsPalette;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

@Metadata(mv={2, 4, 0}, k=2, xi=48, d1={"\u00000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aM\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00010\u0007H\u0001b\u0002\b\nb\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u00a2\u0006\u0002\u0010\t\u001a:\u0010\u000e\u001a\u00020\u00012\u0006\u0010\u000f\u001a\u00020\u00052\u0011\u0010\u0010\u001a\r\u0012\u0004\u0012\u00020\u00010\u0007\u00a2\u0006\u0002\b\nH\u0001b\u0002\b\nb\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0014\u00a2\u0006\u0002\u0010\u0011\u00a8\u0006\u0015"}, d2={"DeleteConfirmModal", "", "request", "Lcom/darkdeveloper/kawaiianimes/ui/downloads/DeleteRequest;", "confirmFocused", "", "onConfirm", "Lkotlin/Function0;", "onDismiss", "(Lcom/darkdeveloper/kawaiianimes/ui/downloads/DeleteRequest;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "DownloadsEmpty", "showVipNotice", "header", "(ZLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "Landroidx/compose/runtime/ComposableInferredTarget;", "scheme", "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]", "KawaiiAnimesKMP:composeApp"})
@SourceDebugExtension(value={"SMAP\nDownloadsOverlays.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DownloadsOverlays.kt\ncom/darkdeveloper/kawaiianimes/ui/downloads/DownloadsOverlaysKt\n+ 2 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 6 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,75:1\n87#2:76\n84#2,9:77\n87#2:141\n84#2,9:142\n94#2:177\n94#2:185\n81#3,6:86\n88#3,6:101\n81#3,6:117\n88#3,6:132\n81#3,6:151\n88#3,6:166\n96#3:176\n96#3:180\n96#3:184\n402#4,9:92\n411#4:107\n402#4,9:123\n411#4:138\n402#4,9:157\n411#4:172\n412#4,2:174\n412#4,2:178\n412#4,2:182\n70#5:108\n68#5,8:109\n77#5:181\n142#6:139\n142#6:140\n142#6:173\n*S KotlinDebug\n*F\n+ 1 DownloadsOverlays.kt\ncom/darkdeveloper/kawaiianimes/ui/downloads/DownloadsOverlaysKt\n*L\n54#1:76\n54#1:77,9\n63#1:141\n63#1:142,9\n63#1:177\n54#1:185\n54#1:86,6\n54#1:101,6\n56#1:117,6\n56#1:132,6\n63#1:151,6\n63#1:166,6\n63#1:176\n56#1:180\n54#1:184\n54#1:92,9\n54#1:107\n56#1:123,9\n56#1:138\n63#1:157,9\n63#1:172\n63#1:174,2\n56#1:178,2\n54#1:182,2\n56#1:108\n56#1:109,8\n56#1:181\n61#1:139\n64#1:140\n67#1:173\n*E\n"})
public final class DownloadsOverlaysKt {
    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-49218197, startOffset=1690, endOffset=2206)
    public static final void DeleteConfirmModal(DeleteRequest request2, boolean confirmFocused, Function0<Unit> onConfirm, Function0<Unit> onDismiss, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter(onConfirm, (String)"onConfirm");
        Intrinsics.checkNotNullParameter(onDismiss, (String)"onDismiss");
        $composer = $composer.startRestartGroup(-49218197);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= (($changed & 8) == 0 ? $composer.changed((Object)request2) : $composer.changedInstance((Object)request2)) ? 4 : 2;
        }
        if (($changed & 0x30) == 0) {
            $dirty |= $composer.changed(confirmFocused) ? 32 : 16;
        }
        if (($changed & 0x180) == 0) {
            $dirty |= $composer.changedInstance(onConfirm) ? 256 : 128;
        }
        if (($changed & 0xC00) == 0) {
            $dirty |= $composer.changedInstance(onDismiss) ? 2048 : 1024;
        }
        if ($composer.shouldExecute(($dirty & 0x493) != 1170, $dirty & 1)) {
            ConfirmContent confirmContent;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-49218197, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.downloads.DeleteConfirmModal (DownloadsOverlays.kt:37)");
            }
            DeleteRequest deleteRequest = request2;
            if (deleteRequest != null) {
                DeleteRequest it = deleteRequest;
                confirmContent = new ConfirmContent(DeleteForeverKt.getDeleteForever((Icons.Rounded)Icons.Rounded.INSTANCE), DownloadsPalette.INSTANCE.getFailed-0d7_KjU(), it.getHeading(), it.getTitle(), it.getDetail(), "Eliminar", null, 64);
            } else {
                confirmContent = null;
            }
            ConfirmContent confirmContent2 = confirmContent;
            DesktopConfirmModalKt.DesktopConfirmModal(confirmContent, confirmFocused, onConfirm, onDismiss, $composer, ConfirmContent.$stable | 0x70 & $dirty | 0x380 & $dirty | 0x1C00 & $dirty);
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            $composer.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScope = $composer.endRestartGroup();
        if (scopeUpdateScope != null) {
            void var3_3;
            void var2_2;
            void var1_1;
            DeleteRequest deleteRequest;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> DownloadsOverlaysKt.DeleteConfirmModal$lambda$1(deleteRequest, (boolean)var1_1, (Function0)var2_2, (Function0)var3_3, $changed, arg_0, arg_1));
            return;
        }
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableInferredTarget(scheme="[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    @FunctionKeyMeta(key=895928178, startOffset=2229, endOffset=3302)
    public static final void DownloadsEmpty(boolean showVipNotice, Function2<? super Composer, ? super Integer, Unit> header, Composer $composer, int $changed) {
        void var2_2;
        Intrinsics.checkNotNullParameter(header, (String)"header");
        $composer = $composer.startRestartGroup(895928178);
        int $dirty2 = $changed;
        if (($changed & 6) == 0) {
            $dirty2 |= $composer.changed(showVipNotice) ? 4 : 2;
        }
        if (($changed & 0x30) == 0) {
            $dirty2 |= $composer.changedInstance(header) ? 32 : 16;
        }
        if ($composer.shouldExecute(($dirty2 & 0x13) != 18, $dirty2 & 1)) {
            void modifier$iv$iv;
            void contentAlignment$iv;
            void $composer2;
            Modifier measurePolicy$iv$iv;
            void factory$iv$iv$iv;
            void modifier$iv$iv2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)895928178, (int)$dirty2, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.downloads.DownloadsEmpty (DownloadsOverlays.kt:52)");
            }
            Modifier modifier = SizeKt.fillMaxSize$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null);
            Composer $composer$iv = $composer;
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy((Arrangement.Vertical)verticalArrangement$iv, (Alignment.Horizontal)horizontalAlignment$iv, (Composer)$composer$iv, (int)0);
            Composer $composer$iv$iv = $composer$iv;
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv, (int)0));
            CompositionLocalMap localMap$iv$iv = $composer$iv$iv.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv, (Modifier)modifier$iv$iv2);
            Function0 function0 = ComposeUiNode.Companion.getConstructor();
            Composer $composer$iv$iv$iv = $composer$iv$iv;
            if (!($composer$iv$iv$iv.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer$iv$iv$iv.startReusableNode();
            if ($composer$iv$iv$iv.getInserting()) {
                $composer$iv$iv$iv.createNode((Function0)factory$iv$iv$iv);
            } else {
                $composer$iv$iv$iv.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl((Composer)$composer$iv$iv$iv);
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)measurePolicy$iv$iv, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)localMap$iv$iv, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)compositeKeyHash$iv$iv, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)materialized$iv$iv, (Function2)ComposeUiNode.Companion.getSetModifier());
            Composer $composer$iv2 = $composer$iv$iv$iv;
            ColumnScope $this$DownloadsEmpty_u24lambda_u240 = (ColumnScope)ColumnScopeInstance.INSTANCE;
            header.invoke((Object)$composer2, (Object)(0xE & $dirty2 >> 3));
            Modifier $dirty2 = ScrollKt.verticalScroll$default((Modifier)SizeKt.fillMaxWidth$default((Modifier)ColumnScope.weight$default((ColumnScope)$this$DownloadsEmpty_u24lambda_u240, (Modifier)((Modifier)Modifier.Companion), (float)1.0f, (boolean)false, (int)2, null), (float)0.0f, (int)1, null), (ScrollState)ScrollKt.rememberScrollState((int)0, (Composer)$composer2, (int)0, (int)1), (boolean)false, null, (boolean)false, (int)14, null);
            $this$DownloadsEmpty_u24lambda_u240 = Alignment.Companion.getCenter();
            $composer$iv2 = $composer2;
            measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy((Alignment)contentAlignment$iv, (boolean)false);
            Composer $composer$iv$iv2 = $composer$iv2;
            compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv2, (int)0));
            localMap$iv$iv = $composer$iv$iv2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv2, (Modifier)modifier$iv$iv);
            $this$Layout_u24lambda_u240$iv$iv = ComposeUiNode.Companion.getConstructor();
            Composer $composer$iv$iv$iv2 = $composer$iv$iv2;
            if (!($composer$iv$iv$iv2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer$iv$iv$iv2.startReusableNode();
            if ($composer$iv$iv$iv2.getInserting()) {
                $composer$iv$iv$iv2.createNode((Function0)factory$iv$iv$iv);
            } else {
                $composer$iv$iv$iv2.useNode();
            }
            $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl((Composer)$composer$iv$iv$iv2);
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)measurePolicy$iv$iv, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)localMap$iv$iv, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)compositeKeyHash$iv$iv, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)materialized$iv$iv2, (Function2)ComposeUiNode.Companion.getSetModifier());
            Composer $composer$iv3 = $composer$iv$iv$iv2;
            BoxScope cfr_ignored_0 = (BoxScope)BoxScopeInstance.INSTANCE;
            if (showVipNotice) {
                $composer.startReplaceGroup(-344566797);
                VipDiscordNoticeKt.VipDownloadsNotice(PaddingKt.padding-3ABfNKs((Modifier)SizeKt.widthIn-VpY3zN4$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (float)Dp.constructor-impl((float)480.0f), (int)1, null), (float)Dp.constructor-impl((float)24.0f)), (Composer)$composer, 6, 0);
                $composer.endReplaceGroup();
            } else {
                void $composer3;
                void measurePolicy$iv$iv2;
                void modifier$iv$iv3;
                void horizontalAlignment$iv2;
                $composer.startReplaceGroup(-344448780);
                measurePolicy$iv$iv = PaddingKt.padding-VpY3zN4((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)48.0f), (float)Dp.constructor-impl((float)16.0f));
                localMap$iv$iv = Alignment.Companion.getCenterHorizontally();
                void $composer$iv4 = $composer;
                Arrangement.Vertical compositeKeyHash$iv$iv2 = Arrangement.INSTANCE.getTop();
                MeasurePolicy measurePolicy$iv2 = ColumnKt.columnMeasurePolicy((Arrangement.Vertical)compositeKeyHash$iv$iv2, (Alignment.Horizontal)horizontalAlignment$iv2, (Composer)$composer$iv4, (int)48);
                void $composer$iv$iv3 = $composer$iv4;
                int compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv3, (int)0));
                CompositionLocalMap localMap$iv$iv2 = $composer$iv$iv3.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv3, (Modifier)modifier$iv$iv3);
                Function0 function02 = ComposeUiNode.Companion.getConstructor();
                void $composer$iv$iv$iv3 = $composer$iv$iv3;
                if (!($composer$iv$iv$iv3.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer$iv$iv$iv3.startReusableNode();
                if ($composer$iv$iv$iv3.getInserting()) {
                    void factory$iv$iv$iv2;
                    $composer$iv$iv$iv3.createNode((Function0)factory$iv$iv$iv2);
                } else {
                    $composer$iv$iv$iv3.useNode();
                }
                Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl((Composer)$composer$iv$iv$iv3);
                Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)measurePolicy$iv$iv2, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)localMap$iv$iv2, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)compositeKeyHash$iv$iv3, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)materialized$iv$iv3, (Function2)ComposeUiNode.Companion.getSetModifier());
                void $composer$iv5 = $composer$iv$iv$iv3;
                ColumnScope cfr_ignored_1 = (ColumnScope)ColumnScopeInstance.INSTANCE;
                StateMascotKt.StateMascot-6a0pyJM(StateMascotPose.EmptyBox, PaddingKt.padding-qDBjuR0$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (float)0.0f, (float)0.0f, (float)Dp.constructor-impl((float)12.0f), (int)7, null), 0.0f, (Composer)$composer3, 54, 4);
                TextKt.Text-Nvy7gAk((String)"Sin descargas todav\u00eda", null, (long)Color.Companion.getWhite-0d7_KjU(), null, (long)TextUnitKt.getSp((int)20), null, (FontWeight)FontWeight.Companion.getBold(), null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer3, (int)0x186186, (int)0, (int)262058);
                TextKt.Text-Nvy7gAk((String)"Entra a un anime y descarga cap\u00edtulos para verlos sin conexi\u00f3n", null, (long)Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.55f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), null, (long)TextUnitKt.getSp((int)14), null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer3, (int)24966, (int)0, (int)262122);
                $composer$iv$iv$iv3.endNode();
                $composer.endReplaceGroup();
            }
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
            boolean bl;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> DownloadsOverlaysKt.DownloadsEmpty$lambda$1(bl, (Function2)var1_1, (int)var3_3, arg_0, arg_1));
            return;
        }
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit DeleteConfirmModal$lambda$1(DeleteRequest $request, boolean $confirmFocused, Function0 $onConfirm, Function0 $onDismiss, int $$changed, Composer $composer, int $force) {
        void var3_3;
        void var2_2;
        void var1_1;
        DownloadsOverlaysKt.DeleteConfirmModal($request, (boolean)var1_1, (Function0<Unit>)var2_2, (Function0<Unit>)var3_3, $composer, RecomposeScopeImplKt.updateChangedFlags((int)($$changed | 1)));
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit DownloadsEmpty$lambda$1(boolean $showVipNotice, Function2 $header, int $$changed, Composer $composer, int $force) {
        void var2_2;
        void var3_3;
        void var1_1;
        DownloadsOverlaysKt.DownloadsEmpty($showVipNotice, (Function2<? super Composer, ? super Integer, Unit>)var1_1, (Composer)var3_3, RecomposeScopeImplKt.updateChangedFlags((int)(var2_2 | 1)));
        return Unit.INSTANCE;
    }
}

