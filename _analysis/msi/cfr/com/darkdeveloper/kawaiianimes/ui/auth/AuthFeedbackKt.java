/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.animation.AnimatedVisibilityKt
 *  androidx.compose.animation.AnimatedVisibilityScope
 *  androidx.compose.animation.CrossfadeKt
 *  androidx.compose.animation.EnterExitTransitionKt
 *  androidx.compose.animation.EnterTransition
 *  androidx.compose.animation.ExitTransition
 *  androidx.compose.animation.core.Animatable
 *  androidx.compose.animation.core.AnimatableKt
 *  androidx.compose.animation.core.AnimationSpec
 *  androidx.compose.animation.core.AnimationSpecKt
 *  androidx.compose.animation.core.AnimationVector1D
 *  androidx.compose.animation.core.FiniteAnimationSpec
 *  androidx.compose.foundation.BackgroundKt
 *  androidx.compose.foundation.FocusableKt
 *  androidx.compose.foundation.layout.Arrangement
 *  androidx.compose.foundation.layout.Arrangement$HorizontalOrVertical
 *  androidx.compose.foundation.layout.Arrangement$Vertical
 *  androidx.compose.foundation.layout.BoxKt
 *  androidx.compose.foundation.layout.BoxScope
 *  androidx.compose.foundation.layout.BoxScopeInstance
 *  androidx.compose.foundation.layout.ColumnKt
 *  androidx.compose.foundation.layout.ColumnScope
 *  androidx.compose.foundation.layout.ColumnScopeInstance
 *  androidx.compose.foundation.layout.SizeKt
 *  androidx.compose.foundation.layout.SpacerKt
 *  androidx.compose.foundation.shape.RoundedCornerShapeKt
 *  androidx.compose.material.icons.Icons$Rounded
 *  androidx.compose.material.icons.rounded.CheckKt
 *  androidx.compose.material3.IconKt
 *  androidx.compose.material3.ProgressIndicatorKt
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
 *  androidx.compose.runtime.internal.ComposableLambdaKt
 *  androidx.compose.runtime.internal.FunctionKeyMeta
 *  androidx.compose.ui.Alignment
 *  androidx.compose.ui.Alignment$Horizontal
 *  androidx.compose.ui.ComposedModifierKt
 *  androidx.compose.ui.Modifier
 *  androidx.compose.ui.draw.ClipKt
 *  androidx.compose.ui.focus.FocusRequester
 *  androidx.compose.ui.focus.FocusRequesterModifierKt
 *  androidx.compose.ui.graphics.Brush
 *  androidx.compose.ui.graphics.Brush$Companion
 *  androidx.compose.ui.graphics.Color
 *  androidx.compose.ui.graphics.ColorKt
 *  androidx.compose.ui.graphics.GraphicsLayerModifierKt
 *  androidx.compose.ui.graphics.GraphicsLayerScope
 *  androidx.compose.ui.graphics.Shape
 *  androidx.compose.ui.graphics.vector.ImageVector
 *  androidx.compose.ui.input.key.Key
 *  androidx.compose.ui.input.key.KeyEvent
 *  androidx.compose.ui.input.key.KeyEventType
 *  androidx.compose.ui.input.key.KeyEvent_desktopKt
 *  androidx.compose.ui.input.key.KeyInputModifierKt
 *  androidx.compose.ui.input.pointer.PointerInputEventHandler
 *  androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt
 *  androidx.compose.ui.layout.MeasurePolicy
 *  androidx.compose.ui.node.ComposeUiNode
 *  androidx.compose.ui.text.font.FontWeight
 *  androidx.compose.ui.text.style.TextAlign
 *  androidx.compose.ui.unit.Dp
 *  androidx.compose.ui.unit.TextUnitKt
 *  kotlin.Metadata
 *  kotlin.Result
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.Boxing
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.functions.Function3
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlinx.coroutines.CoroutineScope
 */
package com.darkdeveloper.kawaiianimes.ui.auth;

import androidx.compose.animation.AnimatedVisibilityKt;
import androidx.compose.animation.AnimatedVisibilityScope;
import androidx.compose.animation.CrossfadeKt;
import androidx.compose.animation.EnterExitTransitionKt;
import androidx.compose.animation.EnterTransition;
import androidx.compose.animation.ExitTransition;
import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.AnimatableKt;
import androidx.compose.animation.core.AnimationSpec;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.AnimationVector1D;
import androidx.compose.animation.core.FiniteAnimationSpec;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.FocusableKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.rounded.CheckKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.ProgressIndicatorKt;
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
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.internal.FunctionKeyMeta;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.focus.FocusRequester;
import androidx.compose.ui.focus.FocusRequesterModifierKt;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.GraphicsLayerModifierKt;
import androidx.compose.ui.graphics.GraphicsLayerScope;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.input.key.Key;
import androidx.compose.ui.input.key.KeyEvent;
import androidx.compose.ui.input.key.KeyEventType;
import androidx.compose.ui.input.key.KeyEvent_desktopKt;
import androidx.compose.ui.input.key.KeyInputModifierKt;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import com.darkdeveloper.kawaiianimes.ui.auth.AuthAction;
import com.darkdeveloper.kawaiianimes.ui.auth.AuthControlsKt;
import com.darkdeveloper.kawaiianimes.ui.auth.AuthFeedback;
import com.darkdeveloper.kawaiianimes.ui.auth.AuthFeedbackKt;
import com.darkdeveloper.kawaiianimes.ui.auth.ComposableSingletons$AuthFeedbackKt;
import com.darkdeveloper.kawaiianimes.ui.components.DesktopColors;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

@Metadata(mv={2, 4, 0}, k=2, xi=48, d1={"\u00000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u001a3\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\u000b\u001a\u00020\fH\u0001b\u0002\b\u000eb\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0011\u00a2\u0006\u0002\u0010\r\u001a'\u0010\u0012\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0003b\u0002\b\u000eb\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0011\u00a2\u0006\u0002\u0010\u0013\u001a\u001f\u0010\u0014\u001a\u00020\bH\u0003b\u0002\b\u000eb\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0011\u00a2\u0006\u0002\u0010\u0015\u001a\u001f\u0010\u0016\u001a\u00020\bH\u0003b\u0002\b\u000eb\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0011\u00a2\u0006\u0002\u0010\u0015\"\u0010\u0010\u0000\u001a\u00020\u0001X\u0082\u0004\u00a2\u0006\u0004\n\u0002\u0010\u0002\"\u0010\u0010\u0003\u001a\u00020\u0001X\u0082\u0004\u00a2\u0006\u0004\n\u0002\u0010\u0002\"\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T\u00a2\u0006\u0002\n\u0000\"\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0017"}, d2={"Success", "Landroidx/compose/ui/graphics/Color;", "J", "OverlayScrim", "FADE_MS", "", "BADGE_SIZE", "AuthFeedbackOverlay", "", "feedback", "Lcom/darkdeveloper/kawaiianimes/ui/auth/AuthFeedback;", "modifier", "Landroidx/compose/ui/Modifier;", "(Lcom/darkdeveloper/kawaiianimes/ui/auth/AuthFeedback;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "FeedbackContent", "(Lcom/darkdeveloper/kawaiianimes/ui/auth/AuthFeedback;Landroidx/compose/runtime/Composer;I)V", "WorkingBadge", "(Landroidx/compose/runtime/Composer;I)V", "SuccessBadge", "KawaiiAnimesKMP:composeApp"})
@SourceDebugExtension(value={"SMAP\nAuthFeedback.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AuthFeedback.kt\ncom/darkdeveloper/kawaiianimes/ui/auth/AuthFeedbackKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 7 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n*L\n1#1,147:1\n1047#2,6:148\n1047#2,6:154\n1047#2,6:160\n1047#2,6:166\n1047#2,6:172\n1047#2,6:286\n1047#2,6:292\n1047#2,6:299\n70#3:178\n68#3,8:179\n77#3:248\n70#3:250\n68#3,8:251\n77#3:285\n70#3:305\n68#3,8:306\n77#3:340\n81#4,6:187\n88#4,6:202\n81#4,6:217\n88#4,6:232\n96#4:243\n96#4:247\n81#4,6:259\n88#4,6:274\n96#4:284\n81#4,6:314\n88#4,6:329\n96#4:339\n402#5,9:193\n411#5:208\n402#5,9:223\n411#5:238\n412#5,2:241\n412#5,2:245\n402#5,9:265\n411#5:280\n412#5,2:282\n402#5,9:320\n411#5:335\n412#5,2:337\n142#6:209\n142#6:210\n142#6:239\n142#6:240\n142#6:249\n142#6:281\n142#6:298\n142#6:336\n87#7,6:211\n94#7:244\n*S KotlinDebug\n*F\n+ 1 AuthFeedback.kt\ncom/darkdeveloper/kawaiianimes/ui/auth/AuthFeedbackKt\n*L\n68#1:148,6\n78#1:154,6\n80#1:160,6\n85#1:166,6\n88#1:172,6\n131#1:286,6\n132#1:292,6\n136#1:299,6\n81#1:178\n81#1:179,8\n81#1:248\n119#1:250\n119#1:251,8\n119#1:285\n133#1:305\n133#1:306,8\n133#1:340\n81#1:187,6\n81#1:202,6\n98#1:217,6\n98#1:232,6\n98#1:243\n81#1:247\n119#1:259,6\n119#1:274,6\n119#1:284\n133#1:314,6\n133#1:329,6\n133#1:339\n81#1:193,9\n81#1:208\n98#1:223,9\n98#1:238\n98#1:241,2\n81#1:245,2\n119#1:265,9\n119#1:280\n119#1:282,2\n133#1:320,9\n133#1:335\n133#1:337,2\n99#1:209\n101#1:210\n106#1:239\n110#1:240\n121#1:249\n125#1:281\n135#1:298\n144#1:336\n98#1:211,6\n98#1:244\n*E\n"})
public final class AuthFeedbackKt {
    private static final long Success = ColorKt.Color((long)4282622023L);
    private static final long OverlayScrim = Color.copy-wmQWz5c$default((long)ColorKt.Color((long)4279111187L), (float)0.96f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null);
    private static final int FADE_MS = 220;
    private static final int BADGE_SIZE = 92;

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=2080559688, startOffset=2811, endOffset=3219)
    public static final void AuthFeedbackOverlay(AuthFeedback feedback, Modifier modifier, Composer $composer, int $changed, int n) {
        void var2_2;
        int $dirty;
        block16: {
            int n2;
            int n3;
            block15: {
                block14: {
                    $composer = $composer.startRestartGroup(2080559688);
                    $dirty = $changed;
                    if (($changed & 6) == 0) {
                        $dirty |= (($changed & 8) == 0 ? $composer.changed((Object)feedback) : $composer.changedInstance((Object)feedback)) ? 4 : 2;
                    }
                    if ((n & 2) == 0) break block14;
                    n3 = $dirty;
                    n2 = 48;
                    break block15;
                }
                if (($changed & 0x30) != 0) break block16;
                n3 = $dirty;
                n2 = $composer.changed((Object)modifier) ? 32 : 16;
            }
            $dirty = n3 | n2;
        }
        if ($composer.shouldExecute(($dirty & 0x13) != 18, $dirty & 1)) {
            AuthFeedback[] authFeedbackArray;
            AuthFeedback[] authFeedbackArray2;
            Composer $this$cache$iv;
            Object it$iv;
            if ((n & 2) != 0) {
                modifier = (Modifier)Modifier.Companion;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)2080559688, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.auth.AuthFeedbackOverlay (AuthFeedback.kt:66)");
            }
            if ((it$iv = ($this$cache$iv = $composer).rememberedValue()) == Composer.Companion.getEmpty()) {
                value$iv = new AuthFeedback[1];
                $this$cache$iv.updateRememberedValue((Object)value$iv);
                authFeedbackArray2 = value$iv;
            } else {
                authFeedbackArray2 = value$iv;
            }
            AuthFeedback[] last = authFeedbackArray = (AuthFeedback[])authFeedbackArray2;
            if (feedback != null) {
                last[0] = feedback;
            }
            boolean bl = feedback != null;
            EnterTransition enterTransition = EnterExitTransitionKt.fadeIn$default((FiniteAnimationSpec)((FiniteAnimationSpec)AnimationSpecKt.tween$default((int)220, (int)0, null, (int)6, null)), (float)0.0f, (int)2, null);
            ExitTransition exitTransition = EnterExitTransitionKt.fadeOut$default((FiniteAnimationSpec)((FiniteAnimationSpec)AnimationSpecKt.tween$default((int)220, (int)0, null, (int)6, null)), (float)0.0f, (int)2, null);
            AnimatedVisibilityKt.AnimatedVisibility((boolean)bl, (Modifier)modifier, (EnterTransition)enterTransition, (ExitTransition)exitTransition, null, (Function3)((Function3)ComposableLambdaKt.rememberComposableLambda((int)317429872, (boolean)true, (arg_0, arg_1, arg_2) -> AuthFeedbackKt.AuthFeedbackOverlay$lambda$1(last, arg_0, arg_1, arg_2), (Composer)$composer, (int)54)), (Composer)$composer, (int)(0x30D80 | 0x70 & $dirty), (int)16);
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
            AuthFeedback authFeedback;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> AuthFeedbackKt.AuthFeedbackOverlay$lambda$2(authFeedback, (Modifier)var1_1, (int)var3_3, n, arg_0, arg_1));
            return;
        }
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=1002620796, startOffset=3241, endOffset=4985)
    private static final void FeedbackContent(AuthFeedback feedback, Composer $composer, int $changed) {
        void var1_1;
        $composer = $composer.startRestartGroup(1002620796);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= (($changed & 8) == 0 ? $composer.changed((Object)feedback) : $composer.changedInstance((Object)feedback)) ? 4 : 2;
        }
        if ($composer.shouldExecute(($dirty & 3) != 2, $dirty & 1)) {
            void var3_4;
            void $composer2;
            void modifier$iv$iv;
            void modifier$iv;
            void horizontalAlignment$iv;
            void verticalArrangement$iv;
            void $composer3;
            Alignment.Horizontal measurePolicy$iv$iv;
            void modifier$iv$iv2;
            MeasurePolicy contentAlignment$iv;
            MeasurePolicy measurePolicy$iv;
            Object object;
            PointerInputEventHandler pointerInputEventHandler;
            Object object2;
            Composer $this$cache$iv;
            AuthAction action;
            FocusRequester focusRequester;
            FocusRequester focusRequester2;
            Composer $this$cache$iv2;
            Object it$iv;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)1002620796, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.auth.FeedbackContent (AuthFeedback.kt:76)");
            }
            if ((it$iv = ($this$cache$iv2 = $composer).rememberedValue()) == Composer.Companion.getEmpty()) {
                value$iv = new FocusRequester();
                $this$cache$iv2.updateRememberedValue((Object)value$iv);
                focusRequester2 = value$iv;
            } else {
                focusRequester2 = value$iv;
            }
            FocusRequester focus = focusRequester = (FocusRequester)focusRequester2;
            AuthFeedback.Done done = feedback instanceof AuthFeedback.Done ? (AuthFeedback.Done)feedback : null;
            AuthAction authAction = action = done != null ? done.getAction() : null;
            Composer composer = $composer;
            boolean invalid$iv = $composer.changed((Object)action);
            Object it$iv2 = $this$cache$iv.rememberedValue();
            if (invalid$iv || it$iv2 == Composer.Companion.getEmpty()) {
                authAction = invalid$iv = authAction;
                Function2 value$iv = (Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(action, focus, null){
                    private int label;
                    private /* synthetic */ Object L$0;
                    private /* synthetic */ AuthAction $action;
                    private /* synthetic */ FocusRequester $focus;
                    {
                        void var3_3;
                        void var2_2;
                        void var1_1;
                        this.$action = var1_1;
                        this.$focus = var2_2;
                        super(2, (Continuation)var3_3);
                    }

                    public final Object invokeSuspend(Object $result) {
                        FocusRequester focusRequester;
                        CoroutineScope cfr_ignored_0 = (CoroutineScope)this.L$0;
                        IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        ResultKt.throwOnFailure((Object)focusRequester);
                        if (this.$action != null) {
                            focusRequester = this.$focus;
                            try {
                                Result.constructor-impl((Object)Boxing.boxBoolean((boolean)FocusRequester.requestFocus-3ESFkO8$default((FocusRequester)focusRequester, (int)0, (int)1, null)));
                            }
                            catch (Throwable throwable) {
                                Result.constructor-impl((Object)ResultKt.createFailure((Throwable)throwable));
                            }
                        }
                        return Unit.INSTANCE;
                    }

                    /*
                     * WARNING - void declaration
                     */
                    public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                        void var1_1;
                        FeedbackContent.1.1 var2_2;
                        var2_2 = new /* invalid duplicate definition of identical inner class */;
                        v0.L$0 = var1_1;
                        return (Continuation)var2_2;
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
                object2 = value$iv;
            } else {
                object2 = it$iv2;
            }
            Function2 value$iv = (Function2)object2;
            EffectsKt.LaunchedEffect((Object)authAction, (Function2)value$iv, (Composer)$composer, (int)0);
            Modifier modifier = BackgroundKt.background-bw27NRU$default((Modifier)SizeKt.fillMaxSize$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null), (long)OverlayScrim, null, (int)2, null);
            Object object3 = Unit.INSTANCE;
            $this$cache$iv = $composer;
            it$iv2 = $this$cache$iv.rememberedValue();
            if (it$iv2 == Composer.Companion.getEmpty()) {
                it$iv2 = object3;
                value$iv = modifier;
                PointerInputEventHandler pointerInputEventHandler2 = FeedbackContent.2.1.INSTANCE;
                modifier = value$iv;
                object3 = it$iv2;
                value$iv = pointerInputEventHandler2;
                $this$cache$iv.updateRememberedValue((Object)value$iv);
                pointerInputEventHandler = value$iv;
            } else {
                pointerInputEventHandler = value$iv;
            }
            value$iv = pointerInputEventHandler;
            Modifier modifier2 = FocusableKt.focusable$default((Modifier)FocusRequesterModifierKt.focusRequester((Modifier)SuspendingPointerInputFilterKt.pointerInput((Modifier)modifier, (Object)object3, (PointerInputEventHandler)value$iv), (FocusRequester)focus), (boolean)false, null, (int)3, null);
            $this$cache$iv = $composer;
            invalid$iv = $composer.changed((Object)action);
            it$iv2 = $this$cache$iv.rememberedValue();
            if (invalid$iv || it$iv2 == Composer.Companion.getEmpty()) {
                modifier2 = invalid$iv = modifier2;
                Function1 value$iv2 = (Function1)new Function1<KeyEvent, Boolean>(action){
                    private /* synthetic */ AuthAction $action;
                    {
                        void var1_1;
                        this.$action = var1_1;
                    }

                    /*
                     * WARNING - void declaration
                     */
                    private Boolean invoke-ZmokQxo(Object event) {
                        boolean bl;
                        void var1_1;
                        Intrinsics.checkNotNullParameter((Object)event, (String)"event");
                        if (this.$action != null && KeyEventType.equals-impl0((int)KeyEvent_desktopKt.getType-ZmokQxo((Object)event), (int)KeyEventType.Companion.getKeyDown-CS__XNY()) && (Key.equals-impl0((long)KeyEvent_desktopKt.getKey-ZmokQxo((Object)event), (long)Key.Companion.getEnter-EK5gGoQ()) || Key.equals-impl0((long)KeyEvent_desktopKt.getKey-ZmokQxo((Object)var1_1), (long)Key.Companion.getNumPadEnter-EK5gGoQ()))) {
                            this.$action.getOnClick().invoke();
                            bl = true;
                        } else {
                            bl = false;
                        }
                        return bl;
                    }
                };
                $this$cache$iv.updateRememberedValue((Object)value$iv2);
                object = value$iv2;
            } else {
                object = it$iv2;
            }
            Function1 value$iv2 = (Function1)object;
            value$iv2 = KeyInputModifierKt.onKeyEvent((Modifier)modifier2, (Function1)value$iv2);
            $this$cache$iv = Alignment.Companion.getCenter();
            Composer $composer$iv = $composer;
            contentAlignment$iv = measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy((Alignment)contentAlignment$iv, (boolean)false);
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
            localMap$iv$iv = SizeKt.width-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)340.0f));
            measurePolicy$iv$iv = Alignment.Companion.getCenterHorizontally();
            Arrangement.HorizontalOrVertical compositeKeyHash$iv$iv22 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)12.0f));
            compositeKeyHash$iv$iv22 = (Arrangement.Vertical)compositeKeyHash$iv$iv22;
            $composer$iv2 = $composer3;
            MeasurePolicy measurePolicy$iv2 = ColumnKt.columnMeasurePolicy((Arrangement.Vertical)verticalArrangement$iv, (Alignment.Horizontal)horizontalAlignment$iv, (Composer)$composer$iv2, (int)54);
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
            CrossfadeKt.Crossfade((Object)(feedback instanceof AuthFeedback.Done), null, (FiniteAnimationSpec)((FiniteAnimationSpec)AnimationSpecKt.tween$default((int)220, (int)0, null, (int)6, null)), (String)"authFeedbackBadge", ComposableSingletons$AuthFeedbackKt.INSTANCE.getLambda$-1580155785$KawaiiAnimesKMP_composeApp(), (Composer)$composer2, (int)28032, (int)2);
            SpacerKt.Spacer((Modifier)SizeKt.height-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)8.0f)), (Composer)$composer2, (int)6);
            TextKt.Text-Nvy7gAk((String)feedback.getTitle(), null, (long)Color.Companion.getWhite-0d7_KjU(), null, (long)TextUnitKt.getSp((int)24), null, (FontWeight)FontWeight.Companion.getBlack(), null, (long)0L, null, (TextAlign)TextAlign.box-impl((int)TextAlign.Companion.getCenter-e0LSkKk()), (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer2, (int)1597824, (int)0, (int)261034);
            TextKt.Text-Nvy7gAk((String)feedback.getDetail(), null, (long)Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.62f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), null, (long)TextUnitKt.getSp((int)14), null, null, null, (long)0L, null, (TextAlign)TextAlign.box-impl((int)TextAlign.Companion.getCenter-e0LSkKk()), (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer2, (int)24960, (int)0, (int)261098);
            if (action == null) {
                $composer2.startReplaceGroup(-418513692);
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(-418513691);
                AuthAction it = action;
                SpacerKt.Spacer((Modifier)SizeKt.height-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)12.0f)), (Composer)$composer2, (int)6);
                AuthControlsKt.AuthPrimaryButton(it.getLabel(), false, true, it.getOnClick(), (Composer)$composer2, 432);
                $composer2.endReplaceGroup();
            }
            $composer$iv$iv$iv2.endNode();
            var3_4.endNode();
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            $composer.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScope = var1_1.endRestartGroup();
        if (scopeUpdateScope != null) {
            void var2_2;
            AuthFeedback authFeedback;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> AuthFeedbackKt.FeedbackContent$lambda$5(authFeedback, (int)var2_2, arg_0, arg_1));
            return;
        }
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-250204637, startOffset=5007, endOffset=5402)
    private static final void WorkingBadge(Composer $composer, int $changed) {
        Composer composer;
        if (($composer = $composer.startRestartGroup(-250204637)).shouldExecute($changed != 0, $changed & 1)) {
            void modifier$iv$iv;
            void contentAlignment$iv;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-250204637, (int)$changed, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.auth.WorkingBadge (AuthFeedback.kt:117)");
            }
            Modifier modifier = new Color[2];
            Modifier modifier2 = modifier;
            modifier[0] = Color.box-impl((long)Color.copy-wmQWz5c$default((long)DesktopColors.INSTANCE.getBrand-0d7_KjU(), (float)0.28f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null));
            modifier2[1] = Color.box-impl((long)Color.Companion.getTransparent-0d7_KjU());
            modifier2 = BackgroundKt.background$default((Modifier)SizeKt.size-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)92.0f)), (Brush)Brush.Companion.radialGradient-P_Vx-Ks$default((Brush.Companion)Brush.Companion, (List)CollectionsKt.listOf((Object[])modifier2), (long)0L, (float)0.0f, (int)0, (int)14, null), (Shape)((Shape)RoundedCornerShapeKt.getCircleShape()), (float)0.0f, (int)4, null);
            Alignment alignment = Alignment.Companion.getCenter();
            Composer $composer$iv = $composer;
            MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy((Alignment)contentAlignment$iv, (boolean)false);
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
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)alignment, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)localMap$iv$iv, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)compositeKeyHash$iv$iv, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)materialized$iv$iv, (Function2)ComposeUiNode.Companion.getSetModifier());
            Composer $composer$iv2 = $composer$iv$iv$iv;
            BoxScope cfr_ignored_0 = (BoxScope)BoxScopeInstance.INSTANCE;
            ProgressIndicatorKt.CircularProgressIndicator-4lLiAd8((Modifier)SizeKt.size-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)46.0f)), (long)DesktopColors.INSTANCE.getBrand-0d7_KjU(), (float)Dp.constructor-impl((float)3.0f), (long)0L, (int)0, (float)0.0f, (Composer)modifier2, (int)390, (int)56);
            $composer$iv$iv$iv.endNode();
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            $composer.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScope = composer.endRestartGroup();
        if (scopeUpdateScope != null) {
            void var1_1;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> AuthFeedbackKt.WorkingBadge$lambda$1((int)var1_1, arg_0, arg_1));
            return;
        }
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-138948079, startOffset=5424, endOffset=6075)
    private static final void SuccessBadge(Composer $composer, int $changed) {
        Composer composer;
        if (($composer = $composer.startRestartGroup(-138948079)).shouldExecute($changed != 0, $changed & 1)) {
            void var2_13;
            void var3_12;
            void measurePolicy$iv$iv;
            void modifier$iv$iv;
            MeasurePolicy contentAlignment$iv;
            MeasurePolicy measurePolicy$iv;
            Object object;
            Object object2;
            Animatable animatable;
            Animatable animatable2;
            Composer $this$cache$iv;
            Object it$iv;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-138948079, (int)$changed, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.auth.SuccessBadge (AuthFeedback.kt:129)");
            }
            if ((it$iv = ($this$cache$iv = $composer).rememberedValue()) == Composer.Companion.getEmpty()) {
                value$iv = AnimatableKt.Animatable$default((float)0.55f, (float)0.0f, (int)2, null);
                $this$cache$iv.updateRememberedValue((Object)value$iv);
                animatable2 = value$iv;
            } else {
                animatable2 = value$iv;
            }
            Animatable scale = animatable = (Animatable)animatable2;
            Unit unit = Unit.INSTANCE;
            $this$cache$iv = $composer;
            boolean invalid$iv = $composer.changedInstance((Object)scale);
            it$iv = $this$cache$iv.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                unit = invalid$iv = unit;
                Function2 value$iv = (Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>((Animatable<Float, AnimationVector1D>)scale, null){
                    private int label;
                    private /* synthetic */ Animatable<Float, AnimationVector1D> $scale;
                    {
                        void var2_2;
                        void var1_1;
                        this.$scale = var1_1;
                        super(2, (Continuation)var2_2);
                    }

                    /*
                     * WARNING - void declaration
                     * Enabled force condition propagation
                     * Lifted jumps to return sites
                     */
                    public final Object invokeSuspend(Object $result) {
                        Object object = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        switch (this.label) {
                            case 0: {
                                ResultKt.throwOnFailure((Object)$result);
                                this.label = 1;
                                if (Animatable.animateTo$default(this.$scale, (Object)Boxing.boxFloat((float)1.0f), (AnimationSpec)((AnimationSpec)AnimationSpecKt.spring$default((float)0.5f, (float)1500.0f, null, (int)4, null)), null, null, (Continuation)((Continuation)this), (int)12, null) != object) return Unit.INSTANCE;
                                return object;
                            }
                            case 1: {
                                void var1_1;
                                ResultKt.throwOnFailure((Object)var1_1);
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
                object2 = value$iv;
            } else {
                object2 = it$iv;
            }
            Function2 value$iv = (Function2)object2;
            EffectsKt.LaunchedEffect((Object)unit, (Function2)value$iv, (Composer)$composer, (int)6);
            Modifier modifier = SizeKt.size-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)92.0f));
            $this$cache$iv = $composer;
            invalid$iv = $composer.changedInstance((Object)scale);
            it$iv = $this$cache$iv.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                modifier = invalid$iv = modifier;
                Function1 value$iv2 = arg_0 -> AuthFeedbackKt.SuccessBadge$lambda$2$0(scale, arg_0);
                $this$cache$iv.updateRememberedValue((Object)value$iv2);
                object = value$iv2;
            } else {
                object = it$iv;
            }
            Function1 value$iv2 = (Function1)object;
            value$iv2 = BackgroundKt.background-bw27NRU$default((Modifier)ClipKt.clip((Modifier)GraphicsLayerModifierKt.graphicsLayer((Modifier)modifier, (Function1)value$iv2), (Shape)((Shape)RoundedCornerShapeKt.getCircleShape())), (long)Color.copy-wmQWz5c$default((long)Success, (float)0.18f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), null, (int)2, null);
            $this$cache$iv = Alignment.Companion.getCenter();
            Composer $composer$iv = $composer;
            contentAlignment$iv = measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy((Alignment)contentAlignment$iv, (boolean)false);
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
            BoxScope cfr_ignored_0 = (BoxScope)BoxScopeInstance.INSTANCE;
            ImageVector imageVector = CheckKt.getCheck((Icons.Rounded)Icons.Rounded.INSTANCE);
            long l = Success;
            Modifier modifier2 = SizeKt.size-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)48.0f));
            IconKt.Icon-ww6aTOc((ImageVector)imageVector, null, (Modifier)modifier2, (long)l, (Composer)var3_12, (int)3504, (int)0);
            var2_13.endNode();
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            $composer.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScope = composer.endRestartGroup();
        if (scopeUpdateScope != null) {
            void var1_1;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> AuthFeedbackKt.SuccessBadge$lambda$4((int)var1_1, arg_0, arg_1));
            return;
        }
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=317429872, startOffset=3132, endOffset=3217)
    private static final Unit AuthFeedbackOverlay$lambda$1(AuthFeedback[] $last, AnimatedVisibilityScope $this$AnimatedVisibility, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter((Object)$this$AnimatedVisibility, (String)"$this$AnimatedVisibility");
        if ($composer.shouldExecute(($changed & 0x11) != 16, $changed & 1)) {
            Object shown;
            if (ComposerKt.isTraceInProgress()) {
                void var3_3;
                ComposerKt.traceEventStart((int)317429872, (int)var3_3, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.auth.AuthFeedbackOverlay.<anonymous> (AuthFeedback.kt:70)");
            }
            if ((shown = $last[0]) != null) {
                Object object;
                $composer.startReplaceGroup(107430822);
                AuthFeedbackKt.FeedbackContent((AuthFeedback)object, $composer, 0);
                $composer.endReplaceGroup();
            } else {
                $composer.startReplaceGroup(-964590670);
                $composer.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            void var2_2;
            var2_2.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit AuthFeedbackOverlay$lambda$2(AuthFeedback $feedback, Modifier $modifier, int $$changed, int $$default, Composer $composer, int $force) {
        void var3_3;
        void var2_2;
        void var1_1;
        AuthFeedbackKt.AuthFeedbackOverlay($feedback, (Modifier)var1_1, $composer, RecomposeScopeImplKt.updateChangedFlags((int)(var2_2 | 1)), (int)var3_3);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit FeedbackContent$lambda$5(AuthFeedback $feedback, int $$changed, Composer $composer, int $force) {
        void var1_1;
        void var2_2;
        AuthFeedbackKt.FeedbackContent($feedback, (Composer)var2_2, RecomposeScopeImplKt.updateChangedFlags((int)(var1_1 | 1)));
        return Unit.INSTANCE;
    }

    private static final Unit WorkingBadge$lambda$1(int $$changed, Composer $composer, int $force) {
        int n;
        AuthFeedbackKt.WorkingBadge($composer, RecomposeScopeImplKt.updateChangedFlags((int)(n | 1)));
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit SuccessBadge$lambda$2$0(Animatable $scale, GraphicsLayerScope $this$graphicsLayer) {
        Animatable animatable;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)$this$graphicsLayer, (String)"$this$graphicsLayer");
        $this$graphicsLayer.setScaleX(((Number)$scale.getValue()).floatValue());
        var1_1.setScaleY(((Number)animatable.getValue()).floatValue());
        return Unit.INSTANCE;
    }

    private static final Unit SuccessBadge$lambda$4(int $$changed, Composer $composer, int $force) {
        int n;
        AuthFeedbackKt.SuccessBadge($composer, RecomposeScopeImplKt.updateChangedFlags((int)(n | 1)));
        return Unit.INSTANCE;
    }

    public static final /* synthetic */ void access$SuccessBadge(Composer $composer, int $changed) {
        AuthFeedbackKt.SuccessBadge($composer, 0);
    }

    public static final /* synthetic */ void access$WorkingBadge(Composer $composer, int $changed) {
        AuthFeedbackKt.WorkingBadge($composer, 0);
    }
}

