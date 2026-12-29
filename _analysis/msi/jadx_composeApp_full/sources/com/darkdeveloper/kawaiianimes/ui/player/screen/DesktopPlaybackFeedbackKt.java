package com.darkdeveloper.kawaiianimes.ui.player.screen;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.foundation.text.TextAutoSize;
import androidx.compose.material3.ProgressIndicatorKt;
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
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: DesktopPlaybackFeedback.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/screen/DesktopPlaybackFeedbackKt.class */
@Metadata(mv = {2, 4, 0}, k = 2, xi = 48, d1 = {"\u00000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aC\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\nH\u0001b\u0002\b\rb\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0010¢\u0006\u0004\b\u000b\u0010\f\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"DESKTOP_SEEK_FEEDBACK_MS", "", "DesktopPlaybackFeedback", "", "buffering", "", "controlsVisible", "seek", "Lcom/darkdeveloper/kawaiianimes/ui/player/screen/DesktopSeekFeedback;", "accent", "Landroidx/compose/ui/graphics/Color;", "DesktopPlaybackFeedback-Bx497Mc", "(ZZLcom/darkdeveloper/kawaiianimes/ui/player/screen/DesktopSeekFeedback;JLandroidx/compose/runtime/Composer;I)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "KawaiiAnimesKMP:composeApp"})
@SourceDebugExtension({"SMAP\nDesktopPlaybackFeedback.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DesktopPlaybackFeedback.kt\ncom/darkdeveloper/kawaiianimes/ui/player/screen/DesktopPlaybackFeedbackKt\n+ 2 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,74:1\n70#2:75\n67#2,9:76\n70#2:109\n68#2,8:110\n77#2:145\n77#2:153\n81#3,6:85\n88#3,6:100\n81#3,6:118\n88#3,6:133\n96#3:144\n96#3:152\n402#4,9:91\n411#4:106\n402#4,9:124\n411#4:139\n412#4,2:142\n412#4,2:150\n142#5:107\n142#5:108\n142#5:140\n142#5:141\n142#5:146\n142#5:147\n142#5:148\n142#5:149\n*S KotlinDebug\n*F\n+ 1 DesktopPlaybackFeedback.kt\ncom/darkdeveloper/kawaiianimes/ui/player/screen/DesktopPlaybackFeedbackKt\n*L\n40#1:75\n40#1:76,9\n42#1:109\n42#1:110,8\n42#1:145\n40#1:153\n40#1:85,6\n40#1:100,6\n42#1:118,6\n42#1:133,6\n42#1:144\n40#1:152\n40#1:91,9\n40#1:106\n42#1:124,9\n42#1:139\n42#1:142,2\n40#1:150,2\n44#1:107\n45#1:108\n50#1:140\n52#1:141\n66#1:146\n67#1:147\n68#1:148\n69#1:149\n*E\n"})
public final class DesktopPlaybackFeedbackKt {
    private static long DESKTOP_SEEK_FEEDBACK_MS = 750;

    private static final Unit DesktopPlaybackFeedback_Bx497Mc$lambda$0(boolean $buffering, boolean $controlsVisible, DesktopSeekFeedback $seek, long $accent, int $$changed, Composer $composer, int $force) {
        m1494DesktopPlaybackFeedbackBx497Mc($buffering, $controlsVisible, $seek, $accent, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
        return Unit.INSTANCE;
    }

    private static final Unit DesktopPlaybackFeedback_Bx497Mc$lambda$2(boolean $buffering, boolean $controlsVisible, DesktopSeekFeedback $seek, long $accent, int $$changed, Composer $composer, int $force) {
        m1494DesktopPlaybackFeedbackBx497Mc($buffering, $controlsVisible, $seek, $accent, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -1821188173, startOffset = 1313, endOffset = 2907)
    @Composable
    /* JADX INFO: renamed from: DesktopPlaybackFeedback-Bx497Mc, reason: not valid java name */
    public static final void m1494DesktopPlaybackFeedbackBx497Mc(boolean buffering, boolean controlsVisible, DesktopSeekFeedback seek, long accent, Composer $composer, int $changed) {
        Composer $composer2 = $composer.startRestartGroup(-1821188173);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(buffering) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(controlsVisible) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changed(seek) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty |= $composer2.changed(accent) ? 2048 : 1024;
        }
        if (!$composer2.shouldExecute(($dirty & 1171) != 1170, $dirty & 1)) {
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1821188173, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.player.screen.DesktopPlaybackFeedback (DesktopPlaybackFeedback.kt:37)");
            }
            if (buffering || seek != null) {
                Modifier modifier$iv = SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null);
                MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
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
                BoxScope $this$DesktopPlaybackFeedback_Bx497Mc_u24lambda_u241 = BoxScopeInstance.INSTANCE;
                if (!buffering) {
                    $composer2.startReplaceGroup(-478642123);
                    $composer2.endReplaceGroup();
                } else {
                    $composer2.startReplaceGroup(-479219684);
                    Modifier modifier$iv2 = BackgroundKt.background-bw27NRU(SizeKt.size-3ABfNKs(OffsetKt.offset-VpY3zN4$default($this$DesktopPlaybackFeedback_Bx497Mc_u24lambda_u241.align(Modifier.Companion, Alignment.Companion.getCenter()), 0.0f, controlsVisible ? Dp.constructor-impl(-68.0f) : Dp.constructor-impl(0.0f), 1, (Object) null), Dp.constructor-impl(48.0f)), Color.copy-wmQWz5c$default(Color.Companion.getBlack-0d7_KjU(), 0.68f, 0.0f, 0.0f, 0.0f, 14, (Object) null), RoundedCornerShapeKt.getCircleShape());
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
                    ProgressIndicatorKt.CircularProgressIndicator-4lLiAd8(SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(28.0f)), accent, Dp.constructor-impl(3.0f), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.18f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0, 0.0f, $composer2, 3462 | (112 & ($dirty >> 6)), 48);
                    $composer2.endNode();
                    $composer2.endReplaceGroup();
                }
                if (seek != null) {
                    $composer2.startReplaceGroup(-478579875);
                    TextKt.Text-Nvy7gAk((seek.getDeltaMs() > 0 ? "+" : "−") + RangesKt.coerceAtLeast((Math.abs(seek.getDeltaMs()) + 500) / 1000, 1L) + " s", PaddingKt.padding-VpY3zN4(BackgroundKt.background-bw27NRU(PaddingKt.padding-VpY3zN4$default(OffsetKt.offset-VpY3zN4$default($this$DesktopPlaybackFeedback_Bx497Mc_u24lambda_u241.align(Modifier.Companion, seek.getDeltaMs() > 0 ? Alignment.Companion.getCenterEnd() : Alignment.Companion.getCenterStart()), 0.0f, controlsVisible ? Dp.constructor-impl(-48.0f) : Dp.constructor-impl(0.0f), 1, (Object) null), Dp.constructor-impl(68.0f), 0.0f, 2, (Object) null), Color.copy-wmQWz5c$default(Color.Companion.getBlack-0d7_KjU(), 0.78f, 0.0f, 0.0f, 0.0f, 14, (Object) null), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(9.0f))), Dp.constructor-impl(12.0f), Dp.constructor-impl(6.0f)), Color.Companion.getWhite-0d7_KjU(), (TextAutoSize) null, TextUnitKt.getSp(17), (FontStyle) null, FontWeight.Companion.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 1597824, 0, 262056);
                    $composer2.endReplaceGroup();
                } else {
                    $composer2.startReplaceGroup(-477901099);
                    $composer2.endReplaceGroup();
                }
                $composer2.endNode();
                if (ComposerKt.isTraceInProgress()) {
                }
            } else {
                ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope((v5, v6) -> {
                        return DesktopPlaybackFeedback_Bx497Mc$lambda$0(r1, r2, r3, r4, r5, v5, v6);
                    });
                    return;
                }
                return;
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup2 = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup2 != null) {
            scopeUpdateScopeEndRestartGroup2.updateScope((v5, v6) -> {
                return DesktopPlaybackFeedback_Bx497Mc$lambda$2(r1, r2, r3, r4, r5, v5, v6);
            });
        }
    }
}
