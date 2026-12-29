/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.foundation.BackgroundKt
 *  androidx.compose.foundation.layout.BoxKt
 *  androidx.compose.foundation.layout.BoxScope
 *  androidx.compose.foundation.layout.BoxScopeInstance
 *  androidx.compose.foundation.layout.PaddingKt
 *  androidx.compose.foundation.layout.SizeKt
 *  androidx.compose.foundation.shape.RoundedCornerShapeKt
 *  androidx.compose.material3.TextKt
 *  androidx.compose.runtime.Applier
 *  androidx.compose.runtime.Composable
 *  androidx.compose.runtime.ComposableTarget
 *  androidx.compose.runtime.ComposablesKt
 *  androidx.compose.runtime.Composer
 *  androidx.compose.runtime.ComposerKt
 *  androidx.compose.runtime.CompositionLocalMap
 *  androidx.compose.runtime.EffectsKt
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
 *  androidx.compose.ui.unit.Dp
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.ranges.RangesKt
 *  kotlinx.coroutines.CoroutineScope
 *  kotlinx.coroutines.DelayKt
 */
package com.darkdeveloper.kawaiianimes.ui.player.screen;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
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
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.unit.Dp;
import com.darkdeveloper.kawaiianimes.ui.player.screen.TouchSeekFeedback;
import com.darkdeveloper.kawaiianimes.ui.player.screen.TouchSeekState;
import com.darkdeveloper.kawaiianimes.ui.player.viewmodel.PlayerUiState;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;

@Metadata(mv={2, 4, 0}, k=2, xi=48, d1={"\u0000<\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001f\u0010\u0003\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0000\u00a2\u0006\u0002\u0010\b\u001a\f\u0010\t\u001a\u00020\n*\u00020\u000bH\u0000\u001a/\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\nH\u0001b\u0002\b\u0012b\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0015\u00a2\u0006\u0002\u0010\u0011\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T\u00a2\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0082T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0016"}, d2={"SeekStepMs", "", "SeekChainMillis", "lateralTouchSeekDelta", "x", "", "width", "", "(FI)Ljava/lang/Long;", "allowsTouchSeeking", "", "Lcom/darkdeveloper/kawaiianimes/ui/player/viewmodel/PlayerUiState;", "TouchSeekFeedbackOverlay", "", "state", "Lcom/darkdeveloper/kawaiianimes/ui/player/screen/TouchSeekState;", "visible", "(Lcom/darkdeveloper/kawaiianimes/ui/player/screen/TouchSeekState;ZLandroidx/compose/runtime/Composer;I)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "KawaiiAnimesKMP:composeApp"})
@SourceDebugExtension(value={"SMAP\nTouchSeekFeedback.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TouchSeekFeedback.kt\ncom/darkdeveloper/kawaiianimes/ui/player/screen/TouchSeekFeedbackKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,93:1\n1047#2,6:94\n70#3:100\n67#3,9:101\n77#3:138\n81#4,6:110\n88#4,6:125\n96#4:137\n402#5,9:116\n411#5:131\n412#5,2:135\n142#6:132\n142#6:133\n142#6:134\n*S KotlinDebug\n*F\n+ 1 TouchSeekFeedback.kt\ncom/darkdeveloper/kawaiianimes/ui/player/screen/TouchSeekFeedbackKt\n*L\n75#1:94,6\n82#1:100\n82#1:101,9\n82#1:138\n82#1:110,6\n82#1:125,6\n82#1:137\n82#1:116,9\n82#1:131\n82#1:135,2\n87#1:132\n88#1:133\n89#1:134\n*E\n"})
public final class TouchSeekFeedbackKt {
    private static final long SeekStepMs = 10000L;
    private static final long SeekChainMillis = 750L;

    /*
     * WARNING - void declaration
     */
    public static final Long lateralTouchSeekDelta(float x, int width) {
        if (width > 0) {
            void var1_1;
            float f;
            if (x <= (float)width * 0.35f) {
                return -10000L;
            }
            if (f >= (float)var1_1 * 0.65f) {
                return 10000L;
            }
        }
        return null;
    }

    private static boolean allowsTouchSeeking(PlayerUiState $this$allowsTouchSeeking) {
        PlayerUiState playerUiState;
        Intrinsics.checkNotNullParameter((Object)$this$allowsTouchSeeking, (String)"<this>");
        return $this$allowsTouchSeeking.getStreamUrl() != null && !$this$allowsTouchSeeking.isLoading() && !$this$allowsTouchSeeking.isControlsLocked() && !$this$allowsTouchSeeking.isAdPending() && !$this$allowsTouchSeeking.getAdInProgress() && !$this$allowsTouchSeeking.isAdBlockerDetected() && $this$allowsTouchSeeking.getError() == null && playerUiState.getCountdownSeconds() == null;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-1285134555, startOffset=2739, endOffset=3542)
    private static void TouchSeekFeedbackOverlay(TouchSeekState state2, boolean visible, Composer $composer, int $changed) {
        void var2_2;
        Intrinsics.checkNotNullParameter((Object)state2, (String)"state");
        $composer = $composer.startRestartGroup(-1285134555);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer.changed((Object)state2) ? 4 : 2;
        }
        if (($changed & 0x30) == 0) {
            $dirty |= $composer.changed(visible) ? 32 : 16;
        }
        if ($composer.shouldExecute(($dirty & 0x13) != 18, $dirty & 1)) {
            void $composer2;
            void measurePolicy$iv$iv;
            void modifier$iv$iv;
            Object object;
            void $this$cache$iv;
            TouchSeekFeedback current;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-1285134555, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.player.screen.TouchSeekFeedbackOverlay (TouchSeekFeedback.kt:72)");
            }
            TouchSeekFeedback touchSeekFeedback = state2.getFeedback();
            if (touchSeekFeedback == null) {
                ScopeUpdateScope scopeUpdateScope = $composer.endRestartGroup();
                if (scopeUpdateScope != null) {
                    scopeUpdateScope.updateScope((arg_0, arg_1) -> TouchSeekFeedbackKt.TouchSeekFeedbackOverlay$lambda$0(state2, visible, $changed, arg_0, arg_1));
                    return;
                }
                return;
            }
            TouchSeekFeedback touchSeekFeedback2 = current = touchSeekFeedback;
            Composer composer = $composer;
            boolean invalid$iv = ($dirty & 0xE) == 4;
            Object it$iv = $this$cache$iv.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                touchSeekFeedback2 = invalid$iv = touchSeekFeedback2;
                Function2 value$iv = (Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(state2, null){
                    private int label;
                    private /* synthetic */ TouchSeekState $state;
                    {
                        void var2_2;
                        void var1_1;
                        this.$state = var1_1;
                        super(2, (Continuation)var2_2);
                    }

                    /*
                     * Unable to fully structure code
                     */
                    public final Object invokeSuspend(Object $result) {
                        var2_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        switch (this.label) {
                            case 0: {
                                ResultKt.throwOnFailure((Object)$result);
                                this.label = 1;
                                if (DelayKt.delay((long)750L, (Continuation)((Continuation)this)) == var2_2) {
                                    return var2_2;
                                }
                                ** GOTO lbl11
                            }
                            case 1: {
                                ResultKt.throwOnFailure((Object)var1_1);
lbl11:
                                // 2 sources

                                this.$state.clear();
                                return Unit.INSTANCE;
                            }
                        }
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }

                    /*
                     * WARNING - void declaration
                     */
                    public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                        void var2_2;
                        return (Continuation)new /* invalid duplicate definition of identical inner class */;
                    }

                    /*
                     * WARNING - void declaration
                     */
                    private Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                        void var2_2;
                        void var1_1;
                        return (this.create(var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
                    }
                };
                $this$cache$iv.updateRememberedValue((Object)value$iv);
                object = value$iv;
            } else {
                object = it$iv;
            }
            Function2 function2 = (Function2)object;
            EffectsKt.LaunchedEffect((Object)touchSeekFeedback2, (Function2)function2, (Composer)$composer, (int)0);
            if (!visible) {
                ScopeUpdateScope scopeUpdateScope = $composer.endRestartGroup();
                if (scopeUpdateScope != null) {
                    scopeUpdateScope.updateScope((arg_0, arg_1) -> TouchSeekFeedbackKt.TouchSeekFeedbackOverlay$lambda$2(state2, visible, $changed, arg_0, arg_1));
                    return;
                }
                return;
            }
            long seconds = RangesKt.coerceAtLeast((long)((Math.abs(current.getDeltaMs()) + 500L) / 1000L), (long)1L);
            boolean forward = current.getDeltaMs() > 0L;
            current = SizeKt.fillMaxSize$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null);
            Composer $composer$iv = $composer;
            it$iv = Alignment.Companion.getTopStart();
            MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy((Alignment)it$iv, (boolean)false);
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
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)compositeKeyHash$iv$iv, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)materialized$iv$iv, (Function2)ComposeUiNode.Companion.getSetModifier());
            Composer $composer$iv2 = $composer$iv$iv$iv;
            BoxScope $this$TouchSeekFeedbackOverlay_u24lambda_u243 = (BoxScope)BoxScopeInstance.INSTANCE;
            String string2 = forward ? "+" + seconds + " s" : "\u2212" + seconds + " s";
            long l = Color.Companion.getWhite-0d7_KjU();
            Modifier modifier = PaddingKt.padding-VpY3zN4((Modifier)BackgroundKt.background-bw27NRU((Modifier)PaddingKt.padding-VpY3zN4$default((Modifier)$this$TouchSeekFeedbackOverlay_u24lambda_u243.align((Modifier)Modifier.Companion, forward ? Alignment.Companion.getCenterEnd() : Alignment.Companion.getCenterStart()), (float)Dp.constructor-impl((float)56.0f), (float)0.0f, (int)2, null), (long)Color.copy-wmQWz5c$default((long)Color.Companion.getBlack-0d7_KjU(), (float)0.78f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), (Shape)((Shape)RoundedCornerShapeKt.RoundedCornerShape-0680j_4((float)Dp.constructor-impl((float)10.0f)))), (float)Dp.constructor-impl((float)14.0f), (float)Dp.constructor-impl((float)7.0f));
            TextKt.Text-Nvy7gAk((String)string2, (Modifier)modifier, (long)l, null, (long)0L, null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer2, (int)384, (int)0, (int)262136);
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
            TouchSeekState touchSeekState;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> TouchSeekFeedbackKt.TouchSeekFeedbackOverlay$lambda$4(touchSeekState, (boolean)var1_1, (int)var3_3, arg_0, arg_1));
            return;
        }
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit TouchSeekFeedbackOverlay$lambda$0(TouchSeekState $state, boolean $visible, int $$changed, Composer $composer, int $force) {
        void var2_2;
        void var3_3;
        void var1_1;
        TouchSeekFeedbackKt.TouchSeekFeedbackOverlay($state, (boolean)var1_1, (Composer)var3_3, RecomposeScopeImplKt.updateChangedFlags((int)(var2_2 | 1)));
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit TouchSeekFeedbackOverlay$lambda$2(TouchSeekState $state, boolean $visible, int $$changed, Composer $composer, int $force) {
        void var2_2;
        void var3_3;
        void var1_1;
        TouchSeekFeedbackKt.TouchSeekFeedbackOverlay($state, (boolean)var1_1, (Composer)var3_3, RecomposeScopeImplKt.updateChangedFlags((int)(var2_2 | 1)));
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit TouchSeekFeedbackOverlay$lambda$4(TouchSeekState $state, boolean $visible, int $$changed, Composer $composer, int $force) {
        void var2_2;
        void var3_3;
        void var1_1;
        TouchSeekFeedbackKt.TouchSeekFeedbackOverlay($state, (boolean)var1_1, (Composer)var3_3, RecomposeScopeImplKt.updateChangedFlags((int)(var2_2 | 1)));
        return Unit.INSTANCE;
    }
}

