package com.darkdeveloper.kawaiianimes.ui.downloads;

import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.gestures.FlingBehavior;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.text.TextAutoSize;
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
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import com.darkdeveloper.kawaiianimes.ui.branding.StateMascotKt;
import com.darkdeveloper.kawaiianimes.ui.branding.StateMascotPose;
import com.darkdeveloper.kawaiianimes.ui.components.ConfirmContent;
import com.darkdeveloper.kawaiianimes.ui.components.DesktopConfirmModalKt;
import com.darkdeveloper.kawaiianimes.ui.components.VipDiscordNoticeKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: DownloadsOverlays.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/downloads/DownloadsOverlaysKt.class */
@Metadata(mv = {2, 4, 0}, k = 2, xi = 48, d1 = {"\u00000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aM\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00010\u0007H\u0001b\u0002\b\nb\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r¢\u0006\u0002\u0010\t\u001a:\u0010\u000e\u001a\u00020\u00012\u0006\u0010\u000f\u001a\u00020\u00052\u0011\u0010\u0010\u001a\r\u0012\u0004\u0012\u00020\u00010\u0007¢\u0006\u0002\b\nH\u0001b\u0002\b\nb\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0014¢\u0006\u0002\u0010\u0011¨\u0006\u0015"}, d2 = {"DeleteConfirmModal", "", "request", "Lcom/darkdeveloper/kawaiianimes/ui/downloads/DeleteRequest;", "confirmFocused", "", "onConfirm", "Lkotlin/Function0;", "onDismiss", "(Lcom/darkdeveloper/kawaiianimes/ui/downloads/DeleteRequest;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "DownloadsEmpty", "showVipNotice", "header", "(ZLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "Landroidx/compose/runtime/ComposableInferredTarget;", "scheme", "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]", "KawaiiAnimesKMP:composeApp"})
@SourceDebugExtension({"SMAP\nDownloadsOverlays.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DownloadsOverlays.kt\ncom/darkdeveloper/kawaiianimes/ui/downloads/DownloadsOverlaysKt\n+ 2 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 6 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,75:1\n87#2:76\n84#2,9:77\n87#2:141\n84#2,9:142\n94#2:177\n94#2:185\n81#3,6:86\n88#3,6:101\n81#3,6:117\n88#3,6:132\n81#3,6:151\n88#3,6:166\n96#3:176\n96#3:180\n96#3:184\n402#4,9:92\n411#4:107\n402#4,9:123\n411#4:138\n402#4,9:157\n411#4:172\n412#4,2:174\n412#4,2:178\n412#4,2:182\n70#5:108\n68#5,8:109\n77#5:181\n142#6:139\n142#6:140\n142#6:173\n*S KotlinDebug\n*F\n+ 1 DownloadsOverlays.kt\ncom/darkdeveloper/kawaiianimes/ui/downloads/DownloadsOverlaysKt\n*L\n54#1:76\n54#1:77,9\n63#1:141\n63#1:142,9\n63#1:177\n54#1:185\n54#1:86,6\n54#1:101,6\n56#1:117,6\n56#1:132,6\n63#1:151,6\n63#1:166,6\n63#1:176\n56#1:180\n54#1:184\n54#1:92,9\n54#1:107\n56#1:123,9\n56#1:138\n63#1:157,9\n63#1:172\n63#1:174,2\n56#1:178,2\n54#1:182,2\n56#1:108\n56#1:109,8\n56#1:181\n61#1:139\n64#1:140\n67#1:173\n*E\n"})
public final class DownloadsOverlaysKt {
    private static final Unit DeleteConfirmModal$lambda$1(DeleteRequest $request, boolean $confirmFocused, Function0 $onConfirm, Function0 $onDismiss, int $$changed, Composer $composer, int $force) {
        DeleteConfirmModal($request, $confirmFocused, $onConfirm, $onDismiss, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
        return Unit.INSTANCE;
    }

    private static final Unit DownloadsEmpty$lambda$1(boolean $showVipNotice, Function2 $header, int $$changed, Composer $composer, int $force) {
        DownloadsEmpty($showVipNotice, $header, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -49218197, startOffset = 1690, endOffset = 2206)
    @Composable
    public static final void DeleteConfirmModal(DeleteRequest request, boolean confirmFocused, Function0<Unit> function0, Function0<Unit> function1, Composer $composer, int $changed) {
        ConfirmContent confirmContent;
        Intrinsics.checkNotNullParameter(function0, "onConfirm");
        Intrinsics.checkNotNullParameter(function1, "onDismiss");
        Composer $composer2 = $composer.startRestartGroup(-49218197);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= ($changed & 8) == 0 ? $composer2.changed(request) : $composer2.changedInstance(request) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(confirmFocused) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty |= $composer2.changedInstance(function1) ? 2048 : 1024;
        }
        if (!$composer2.shouldExecute(($dirty & 1171) != 1170, $dirty & 1)) {
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-49218197, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.downloads.DeleteConfirmModal (DownloadsOverlays.kt:37)");
            }
            if (request != null) {
                ImageVector deleteForever = DeleteForeverKt.getDeleteForever(Icons.Rounded.INSTANCE);
                DownloadsPalette downloadsPalette = DownloadsPalette.INSTANCE;
                confirmContent = new ConfirmContent(deleteForever, DownloadsPalette.m1112getFailed0d7_KjU(), request.getHeading(), request.getTitle(), request.getDetail(), "Eliminar", (String) null, 64);
            } else {
                confirmContent = null;
            }
            DesktopConfirmModalKt.DesktopConfirmModal(confirmContent, confirmFocused, function0, function1, $composer2, ConfirmContent.$stable | (112 & $dirty) | (896 & $dirty) | (7168 & $dirty));
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope((v5, v6) -> {
                return DeleteConfirmModal$lambda$1(r1, r2, r3, r4, r5, v5, v6);
            });
        }
    }

    @FunctionKeyMeta(key = 895928178, startOffset = 2229, endOffset = 3302)
    @Composable
    @ComposableInferredTarget(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    public static final void DownloadsEmpty(boolean showVipNotice, Function2<? super Composer, ? super Integer, Unit> function2, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter(function2, "header");
        Composer $composer2 = $composer.startRestartGroup(895928178);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(showVipNotice) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changedInstance(function2) ? 32 : 16;
        }
        if (!$composer2.shouldExecute(($dirty & 19) != 18, $dirty & 1)) {
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(895928178, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.downloads.DownloadsEmpty (DownloadsOverlays.kt:52)");
            }
            Modifier modifier$iv = SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null);
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer2, 0);
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer2, modifier$iv);
            Function0 factory$iv$iv$iv = ComposeUiNode.Companion.getConstructor();
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                $composer2.createNode(factory$iv$iv$iv);
            } else {
                $composer2.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl($composer2);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, Integer.valueOf(compositeKeyHash$iv$iv), ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
            ColumnScope $this$DownloadsEmpty_u24lambda_u240 = ColumnScopeInstance.INSTANCE;
            function2.invoke($composer2, Integer.valueOf(14 & ($dirty >> 3)));
            Modifier modifier$iv2 = ScrollKt.verticalScroll$default(SizeKt.fillMaxWidth$default(ColumnScope.weight$default($this$DownloadsEmpty_u24lambda_u240, Modifier.Companion, 1.0f, false, 2, (Object) null), 0.0f, 1, (Object) null), ScrollKt.rememberScrollState(0, $composer2, 0, 1), false, (FlingBehavior) null, false, 14, (Object) null);
            Alignment contentAlignment$iv = Alignment.Companion.getCenter();
            MeasurePolicy measurePolicy$iv2 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
            int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv2 = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer2, modifier$iv2);
            Function0 factory$iv$iv$iv2 = ComposeUiNode.Companion.getConstructor();
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                $composer2.createNode(factory$iv$iv$iv2);
            } else {
                $composer2.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl($composer2);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv2, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv2, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, Integer.valueOf(compositeKeyHash$iv$iv2), ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv2, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv2, ComposeUiNode.Companion.getSetModifier());
            BoxScope boxScope = BoxScopeInstance.INSTANCE;
            if (!showVipNotice) {
                $composer2.startReplaceGroup(-344448780);
                Modifier modifier$iv3 = PaddingKt.padding-VpY3zN4(Modifier.Companion, Dp.constructor-impl(48.0f), Dp.constructor-impl(16.0f));
                Alignment.Horizontal horizontalAlignment$iv2 = Alignment.Companion.getCenterHorizontally();
                MeasurePolicy measurePolicy$iv3 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), horizontalAlignment$iv2, $composer2, 48);
                int compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv3 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer2, modifier$iv3);
                Function0 factory$iv$iv$iv3 = ComposeUiNode.Companion.getConstructor();
                if (!($composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer2.startReusableNode();
                if ($composer2.getInserting()) {
                    $composer2.createNode(factory$iv$iv$iv3);
                } else {
                    $composer2.useNode();
                }
                Composer $this$Layout_u24lambda_u240$iv$iv3 = Updater.constructor-impl($composer2);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv3, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv3, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, Integer.valueOf(compositeKeyHash$iv$iv3), ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv3, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv3, ComposeUiNode.Companion.getSetModifier());
                ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
                StateMascotKt.m928StateMascot6a0pyJM(StateMascotPose.EmptyBox, PaddingKt.padding-qDBjuR0$default(Modifier.Companion, 0.0f, 0.0f, 0.0f, Dp.constructor-impl(12.0f), 7, (Object) null), 0.0f, $composer2, 54, 4);
                TextKt.Text-Nvy7gAk("Sin descargas todavía", (Modifier) null, Color.Companion.getWhite-0d7_KjU(), (TextAutoSize) null, TextUnitKt.getSp(20), (FontStyle) null, FontWeight.Companion.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 1597830, 0, 262058);
                TextKt.Text-Nvy7gAk("Entra a un anime y descarga capítulos para verlos sin conexión", (Modifier) null, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.55f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, TextUnitKt.getSp(14), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 24966, 0, 262122);
                $composer2.endNode();
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(-344566797);
                VipDiscordNoticeKt.VipDownloadsNotice(PaddingKt.padding-3ABfNKs(SizeKt.widthIn-VpY3zN4$default(Modifier.Companion, 0.0f, Dp.constructor-impl(480.0f), 1, (Object) null), Dp.constructor-impl(24.0f)), $composer2, 6, 0);
                $composer2.endReplaceGroup();
            }
            $composer2.endNode();
            $composer2.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope((v3, v4) -> {
                return DownloadsEmpty$lambda$1(r1, r2, r3, v3, v4);
            });
        }
    }
}
