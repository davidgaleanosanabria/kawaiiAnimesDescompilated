package com.darkdeveloper.kawaiianimes.ui.player.screen;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.foundation.text.TextAutoSize;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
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
import com.darkdeveloper.kawaiianimes.ui.player.viewmodel.PlayerUiState;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: TouchSeekFeedback.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/screen/TouchSeekFeedbackKt.class */
@Metadata(mv = {2, 4, 0}, k = 2, xi = 48, d1 = {"\u0000<\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001f\u0010\u0003\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0000¢\u0006\u0002\u0010\b\u001a\f\u0010\t\u001a\u00020\n*\u00020\u000bH\u0000\u001a/\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\nH\u0001b\u0002\b\u0012b\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0015¢\u0006\u0002\u0010\u0011\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"SeekStepMs", "", "SeekChainMillis", "lateralTouchSeekDelta", "x", "", "width", "", "(FI)Ljava/lang/Long;", "allowsTouchSeeking", "", "Lcom/darkdeveloper/kawaiianimes/ui/player/viewmodel/PlayerUiState;", "TouchSeekFeedbackOverlay", "", "state", "Lcom/darkdeveloper/kawaiianimes/ui/player/screen/TouchSeekState;", "visible", "(Lcom/darkdeveloper/kawaiianimes/ui/player/screen/TouchSeekState;ZLandroidx/compose/runtime/Composer;I)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "KawaiiAnimesKMP:composeApp"})
@SourceDebugExtension({"SMAP\nTouchSeekFeedback.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TouchSeekFeedback.kt\ncom/darkdeveloper/kawaiianimes/ui/player/screen/TouchSeekFeedbackKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,93:1\n1047#2,6:94\n70#3:100\n67#3,9:101\n77#3:138\n81#4,6:110\n88#4,6:125\n96#4:137\n402#5,9:116\n411#5:131\n412#5,2:135\n142#6:132\n142#6:133\n142#6:134\n*S KotlinDebug\n*F\n+ 1 TouchSeekFeedback.kt\ncom/darkdeveloper/kawaiianimes/ui/player/screen/TouchSeekFeedbackKt\n*L\n75#1:94,6\n82#1:100\n82#1:101,9\n82#1:138\n82#1:110,6\n82#1:125,6\n82#1:137\n82#1:116,9\n82#1:131\n82#1:135,2\n87#1:132\n88#1:133\n89#1:134\n*E\n"})
public final class TouchSeekFeedbackKt {
    private static final long SeekStepMs = 10000;
    private static final long SeekChainMillis = 750;

    private static final Unit TouchSeekFeedbackOverlay$lambda$0(TouchSeekState $state, boolean $visible, int $$changed, Composer $composer, int $force) {
        TouchSeekFeedbackOverlay($state, $visible, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
        return Unit.INSTANCE;
    }

    private static final Unit TouchSeekFeedbackOverlay$lambda$2(TouchSeekState $state, boolean $visible, int $$changed, Composer $composer, int $force) {
        TouchSeekFeedbackOverlay($state, $visible, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
        return Unit.INSTANCE;
    }

    private static final Unit TouchSeekFeedbackOverlay$lambda$4(TouchSeekState $state, boolean $visible, int $$changed, Composer $composer, int $force) {
        TouchSeekFeedbackOverlay($state, $visible, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
        return Unit.INSTANCE;
    }

    public static final Long lateralTouchSeekDelta(float x, int width) {
        if (width <= 0) {
            return null;
        }
        if (x <= width * 0.35f) {
            return -10000L;
        }
        if (x >= width * 0.65f) {
            return Long.valueOf(SeekStepMs);
        }
        return null;
    }

    private static boolean allowsTouchSeeking(PlayerUiState $this$allowsTouchSeeking) {
        Intrinsics.checkNotNullParameter($this$allowsTouchSeeking, "<this>");
        return ($this$allowsTouchSeeking.getStreamUrl() == null || $this$allowsTouchSeeking.isLoading() || $this$allowsTouchSeeking.isControlsLocked() || $this$allowsTouchSeeking.isAdPending() || $this$allowsTouchSeeking.getAdInProgress() || $this$allowsTouchSeeking.isAdBlockerDetected() || $this$allowsTouchSeeking.getError() != null || $this$allowsTouchSeeking.getCountdownSeconds() != null) ? false : true;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -1285134555, startOffset = 2739, endOffset = 3542)
    @Composable
    private static void TouchSeekFeedbackOverlay(TouchSeekState state, boolean visible, Composer $composer, int $changed) {
        Object obj;
        Intrinsics.checkNotNullParameter(state, "state");
        Composer $composer2 = $composer.startRestartGroup(-1285134555);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(state) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(visible) ? 32 : 16;
        }
        if (!$composer2.shouldExecute(($dirty & 19) != 18, $dirty & 1)) {
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1285134555, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.player.screen.TouchSeekFeedbackOverlay (TouchSeekFeedback.kt:72)");
            }
            TouchSeekFeedback current = state.getFeedback();
            if (current == null) {
                ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope((v3, v4) -> {
                        return TouchSeekFeedbackOverlay$lambda$0(r1, r2, r3, v3, v4);
                    });
                    return;
                }
                return;
            }
            boolean invalid$iv = ($dirty & 14) == 4;
            Object it$iv = $composer2.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = (Function2) new TouchSeekFeedbackKt$TouchSeekFeedbackOverlay$1$1(state, null);
                current = current;
                $composer2.updateRememberedValue(value$iv);
                obj = value$iv;
            } else {
                obj = it$iv;
            }
            EffectsKt.LaunchedEffect(current, (Function2) obj, $composer2, 0);
            if (visible) {
                long seconds = RangesKt.coerceAtLeast((Math.abs(current.getDeltaMs()) + 500) / 1000, 1L);
                boolean forward = current.getDeltaMs() > 0;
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
                BoxScope $this$TouchSeekFeedbackOverlay_u24lambda_u243 = BoxScopeInstance.INSTANCE;
                TextKt.Text-Nvy7gAk(forward ? "+" + seconds + " s" : "−" + seconds + " s", PaddingKt.padding-VpY3zN4(BackgroundKt.background-bw27NRU(PaddingKt.padding-VpY3zN4$default($this$TouchSeekFeedbackOverlay_u24lambda_u243.align(Modifier.Companion, forward ? Alignment.Companion.getCenterEnd() : Alignment.Companion.getCenterStart()), Dp.constructor-impl(56.0f), 0.0f, 2, (Object) null), Color.copy-wmQWz5c$default(Color.Companion.getBlack-0d7_KjU(), 0.78f, 0.0f, 0.0f, 0.0f, 14, (Object) null), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(10.0f))), Dp.constructor-impl(14.0f), Dp.constructor-impl(7.0f)), Color.Companion.getWhite-0d7_KjU(), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 384, 0, 262136);
                $composer2.endNode();
                if (ComposerKt.isTraceInProgress()) {
                }
            } else {
                ScopeUpdateScope scopeUpdateScopeEndRestartGroup2 = $composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup2 != null) {
                    scopeUpdateScopeEndRestartGroup2.updateScope((v3, v4) -> {
                        return TouchSeekFeedbackOverlay$lambda$2(r1, r2, r3, v3, v4);
                    });
                    return;
                }
                return;
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup3 = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup3 != null) {
            scopeUpdateScopeEndRestartGroup3.updateScope((v3, v4) -> {
                return TouchSeekFeedbackOverlay$lambda$4(r1, r2, r3, v3, v4);
            });
        }
    }
}
