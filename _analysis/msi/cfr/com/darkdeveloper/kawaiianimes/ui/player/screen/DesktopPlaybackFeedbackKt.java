/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.foundation.BackgroundKt
 *  androidx.compose.foundation.layout.BoxKt
 *  androidx.compose.foundation.layout.BoxScope
 *  androidx.compose.foundation.layout.BoxScopeInstance
 *  androidx.compose.foundation.layout.OffsetKt
 *  androidx.compose.foundation.layout.PaddingKt
 *  androidx.compose.foundation.layout.SizeKt
 *  androidx.compose.foundation.shape.RoundedCornerShapeKt
 *  androidx.compose.material3.ProgressIndicatorKt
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
 *  androidx.compose.ui.ComposedModifierKt
 *  androidx.compose.ui.Modifier
 *  androidx.compose.ui.graphics.Color
 *  androidx.compose.ui.graphics.Shape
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
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.ranges.RangesKt
 */
package com.darkdeveloper.kawaiianimes.ui.player.screen;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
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
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import com.darkdeveloper.kawaiianimes.ui.player.screen.DesktopSeekFeedback;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
@Metadata(mv={2, 4, 0}, k=2, xi=48, d1={"\u00000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aC\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\nH\u0001b\u0002\b\rb\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0010\u00a2\u0006\u0004\b\u000b\u0010\f\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0080T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0011"}, d2={"DESKTOP_SEEK_FEEDBACK_MS", "", "DesktopPlaybackFeedback", "", "buffering", "", "controlsVisible", "seek", "Lcom/darkdeveloper/kawaiianimes/ui/player/screen/DesktopSeekFeedback;", "accent", "Landroidx/compose/ui/graphics/Color;", "DesktopPlaybackFeedback-Bx497Mc", "(ZZLcom/darkdeveloper/kawaiianimes/ui/player/screen/DesktopSeekFeedback;JLandroidx/compose/runtime/Composer;I)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "KawaiiAnimesKMP:composeApp"})
@SourceDebugExtension(value={"SMAP\nDesktopPlaybackFeedback.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DesktopPlaybackFeedback.kt\ncom/darkdeveloper/kawaiianimes/ui/player/screen/DesktopPlaybackFeedbackKt\n+ 2 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,74:1\n70#2:75\n67#2,9:76\n70#2:109\n68#2,8:110\n77#2:145\n77#2:153\n81#3,6:85\n88#3,6:100\n81#3,6:118\n88#3,6:133\n96#3:144\n96#3:152\n402#4,9:91\n411#4:106\n402#4,9:124\n411#4:139\n412#4,2:142\n412#4,2:150\n142#5:107\n142#5:108\n142#5:140\n142#5:141\n142#5:146\n142#5:147\n142#5:148\n142#5:149\n*S KotlinDebug\n*F\n+ 1 DesktopPlaybackFeedback.kt\ncom/darkdeveloper/kawaiianimes/ui/player/screen/DesktopPlaybackFeedbackKt\n*L\n40#1:75\n40#1:76,9\n42#1:109\n42#1:110,8\n42#1:145\n40#1:153\n40#1:85,6\n40#1:100,6\n42#1:118,6\n42#1:133,6\n42#1:144\n40#1:152\n40#1:91,9\n40#1:106\n42#1:124,9\n42#1:139\n42#1:142,2\n40#1:150,2\n44#1:107\n45#1:108\n50#1:140\n52#1:141\n66#1:146\n67#1:147\n68#1:148\n69#1:149\n*E\n"})
public final class DesktopPlaybackFeedbackKt {
    private static long DESKTOP_SEEK_FEEDBACK_MS = 750L;

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-1821188173, startOffset=1313, endOffset=2907)
    public static final void DesktopPlaybackFeedback-Bx497Mc(boolean buffering, boolean controlsVisible, DesktopSeekFeedback seek, long accent, Composer $composer, int $changed) {
        $composer = $composer.startRestartGroup(-1821188173);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer.changed(buffering) ? 4 : 2;
        }
        if (($changed & 0x30) == 0) {
            $dirty |= $composer.changed(controlsVisible) ? 32 : 16;
        }
        if (($changed & 0x180) == 0) {
            $dirty |= $composer.changed((Object)seek) ? 256 : 128;
        }
        if (($changed & 0xC00) == 0) {
            $dirty |= $composer.changed(accent) ? 2048 : 1024;
        }
        if ($composer.shouldExecute(($dirty & 0x493) != 1170, $dirty & 1)) {
            void $composer2;
            void measurePolicy$iv$iv;
            void modifier$iv$iv;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-1821188173, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.player.screen.DesktopPlaybackFeedback (DesktopPlaybackFeedback.kt:37)");
            }
            if (!buffering && seek == null) {
                ScopeUpdateScope scopeUpdateScope = $composer.endRestartGroup();
                if (scopeUpdateScope != null) {
                    scopeUpdateScope.updateScope((arg_0, arg_1) -> DesktopPlaybackFeedbackKt.DesktopPlaybackFeedback_Bx497Mc$lambda$0(buffering, controlsVisible, seek, accent, $changed, arg_0, arg_1));
                    return;
                }
                return;
            }
            Modifier modifier = SizeKt.fillMaxSize$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null);
            Composer $composer$iv = $composer;
            Alignment alignment = Alignment.Companion.getTopStart();
            MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy((Alignment)alignment, (boolean)false);
            Composer $composer$iv$iv = $composer$iv;
            int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv, (int)0));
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
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)compositeKeyHash$iv$iv2, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)materialized$iv$iv, (Function2)ComposeUiNode.Companion.getSetModifier());
            Composer $composer$iv2 = $composer$iv$iv$iv;
            BoxScope $this$DesktopPlaybackFeedback_Bx497Mc_u24lambda_u241 = (BoxScope)BoxScopeInstance.INSTANCE;
            if (buffering) {
                void $composer3;
                void measurePolicy$iv$iv2;
                void modifier$iv$iv2;
                void contentAlignment$iv;
                $composer2.startReplaceGroup(-479219684);
                Modifier compositeKeyHash$iv$iv2 = BackgroundKt.background-bw27NRU((Modifier)SizeKt.size-3ABfNKs((Modifier)OffsetKt.offset-VpY3zN4$default((Modifier)$this$DesktopPlaybackFeedback_Bx497Mc_u24lambda_u241.align((Modifier)Modifier.Companion, Alignment.Companion.getCenter()), (float)0.0f, (float)(controlsVisible ? Dp.constructor-impl((float)-68.0f) : Dp.constructor-impl((float)0.0f)), (int)1, null), (float)Dp.constructor-impl((float)48.0f)), (long)Color.copy-wmQWz5c$default((long)Color.Companion.getBlack-0d7_KjU(), (float)0.68f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), (Shape)((Shape)RoundedCornerShapeKt.getCircleShape()));
                localMap$iv$iv = Alignment.Companion.getCenter();
                void $composer$iv3 = $composer2;
                MeasurePolicy measurePolicy$iv2 = BoxKt.maybeCachedBoxMeasurePolicy((Alignment)contentAlignment$iv, (boolean)false);
                void $composer$iv$iv2 = $composer$iv3;
                int compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv2, (int)0));
                CompositionLocalMap localMap$iv$iv2 = $composer$iv$iv2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv2, (Modifier)modifier$iv$iv2);
                Function0 function02 = ComposeUiNode.Companion.getConstructor();
                void $composer$iv$iv$iv2 = $composer$iv$iv2;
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
                Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)measurePolicy$iv$iv2, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)localMap$iv$iv2, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)compositeKeyHash$iv$iv3, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)materialized$iv$iv2, (Function2)ComposeUiNode.Companion.getSetModifier());
                void $composer$iv4 = $composer$iv$iv$iv2;
                BoxScope cfr_ignored_0 = (BoxScope)BoxScopeInstance.INSTANCE;
                ProgressIndicatorKt.CircularProgressIndicator-4lLiAd8((Modifier)SizeKt.size-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)28.0f)), (long)accent, (float)Dp.constructor-impl((float)3.0f), (long)Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.18f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), (int)0, (float)0.0f, (Composer)$composer3, (int)(0xD86 | 0x70 & $dirty >> 6), (int)48);
                $composer$iv$iv$iv2.endNode();
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(-478642123);
                $composer2.endReplaceGroup();
            }
            if (seek != null) {
                $composer2.startReplaceGroup(-478579875);
                String string2 = (seek.getDeltaMs() > 0L ? "+" : "\u2212") + RangesKt.coerceAtLeast((long)((Math.abs(seek.getDeltaMs()) + 500L) / 1000L), (long)1L) + " s";
                long l = Color.Companion.getWhite-0d7_KjU();
                long l2 = TextUnitKt.getSp((int)17);
                FontWeight fontWeight = FontWeight.Companion.getSemiBold();
                Modifier modifier2 = PaddingKt.padding-VpY3zN4((Modifier)BackgroundKt.background-bw27NRU((Modifier)PaddingKt.padding-VpY3zN4$default((Modifier)OffsetKt.offset-VpY3zN4$default((Modifier)$this$DesktopPlaybackFeedback_Bx497Mc_u24lambda_u241.align((Modifier)Modifier.Companion, seek.getDeltaMs() > 0L ? Alignment.Companion.getCenterEnd() : Alignment.Companion.getCenterStart()), (float)0.0f, (float)(controlsVisible ? Dp.constructor-impl((float)-48.0f) : Dp.constructor-impl((float)0.0f)), (int)1, null), (float)Dp.constructor-impl((float)68.0f), (float)0.0f, (int)2, null), (long)Color.copy-wmQWz5c$default((long)Color.Companion.getBlack-0d7_KjU(), (float)0.78f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), (Shape)((Shape)RoundedCornerShapeKt.RoundedCornerShape-0680j_4((float)Dp.constructor-impl((float)9.0f)))), (float)Dp.constructor-impl((float)12.0f), (float)Dp.constructor-impl((float)6.0f));
                TextKt.Text-Nvy7gAk((String)string2, (Modifier)modifier2, (long)l, null, (long)l2, null, (FontWeight)fontWeight, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer2, (int)1597824, (int)0, (int)262056);
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(-477901099);
                $composer2.endReplaceGroup();
            }
            $composer$iv$iv$iv.endNode();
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
            boolean bl;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> DesktopPlaybackFeedbackKt.DesktopPlaybackFeedback_Bx497Mc$lambda$2(bl, (boolean)var1_1, (DesktopSeekFeedback)var2_2, (long)var3_3, $changed, arg_0, arg_1));
            return;
        }
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit DesktopPlaybackFeedback_Bx497Mc$lambda$0(boolean $buffering, boolean $controlsVisible, DesktopSeekFeedback $seek, long $accent, int $$changed, Composer $composer, int $force) {
        void var3_3;
        void var2_2;
        void var1_1;
        DesktopPlaybackFeedbackKt.DesktopPlaybackFeedback-Bx497Mc($buffering, (boolean)var1_1, (DesktopSeekFeedback)var2_2, (long)var3_3, $composer, RecomposeScopeImplKt.updateChangedFlags((int)($$changed | 1)));
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit DesktopPlaybackFeedback_Bx497Mc$lambda$2(boolean $buffering, boolean $controlsVisible, DesktopSeekFeedback $seek, long $accent, int $$changed, Composer $composer, int $force) {
        void var3_3;
        void var2_2;
        void var1_1;
        DesktopPlaybackFeedbackKt.DesktopPlaybackFeedback-Bx497Mc($buffering, (boolean)var1_1, (DesktopSeekFeedback)var2_2, (long)var3_3, $composer, RecomposeScopeImplKt.updateChangedFlags((int)($$changed | 1)));
        return Unit.INSTANCE;
    }
}

