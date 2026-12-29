package com.darkdeveloper.kawaiianimes.ui.auth;

import androidx.compose.animation.AnimatedVisibilityKt;
import androidx.compose.animation.AnimatedVisibilityScope;
import androidx.compose.animation.CrossfadeKt;
import androidx.compose.animation.EnterExitTransitionKt;
import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.AnimatableKt;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.Easing;
import androidx.compose.animation.core.FiniteAnimationSpec;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.FocusableKt;
import androidx.compose.foundation.gestures.TapGestureDetectorKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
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
import androidx.compose.foundation.text.TextAutoSize;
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
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.GraphicsLayerModifierKt;
import androidx.compose.ui.graphics.GraphicsLayerScope;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.input.key.Key;
import androidx.compose.ui.input.key.KeyEvent;
import androidx.compose.ui.input.key.KeyEventType;
import androidx.compose.ui.input.key.KeyEvent_desktopKt;
import androidx.compose.ui.input.key.KeyInputModifierKt;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.input.pointer.PointerInputScope;
import androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt;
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
import com.darkdeveloper.kawaiianimes.ui.components.DesktopColors;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: AuthFeedback.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/auth/AuthFeedbackKt.class */
@Metadata(mv = {2, 4, 0}, k = 2, xi = 48, d1 = {"\u00000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u001a3\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\u000b\u001a\u00020\fH\u0001b\u0002\b\u000eb\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0011¢\u0006\u0002\u0010\r\u001a'\u0010\u0012\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0003b\u0002\b\u000eb\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0011¢\u0006\u0002\u0010\u0013\u001a\u001f\u0010\u0014\u001a\u00020\bH\u0003b\u0002\b\u000eb\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0011¢\u0006\u0002\u0010\u0015\u001a\u001f\u0010\u0016\u001a\u00020\bH\u0003b\u0002\b\u000eb\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0011¢\u0006\u0002\u0010\u0015\"\u0010\u0010\u0000\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002\"\u0010\u0010\u0003\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002\"\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Success", "Landroidx/compose/ui/graphics/Color;", "J", "OverlayScrim", "FADE_MS", "", "BADGE_SIZE", "AuthFeedbackOverlay", "", "feedback", "Lcom/darkdeveloper/kawaiianimes/ui/auth/AuthFeedback;", "modifier", "Landroidx/compose/ui/Modifier;", "(Lcom/darkdeveloper/kawaiianimes/ui/auth/AuthFeedback;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "FeedbackContent", "(Lcom/darkdeveloper/kawaiianimes/ui/auth/AuthFeedback;Landroidx/compose/runtime/Composer;I)V", "WorkingBadge", "(Landroidx/compose/runtime/Composer;I)V", "SuccessBadge", "KawaiiAnimesKMP:composeApp"})
@SourceDebugExtension({"SMAP\nAuthFeedback.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AuthFeedback.kt\ncom/darkdeveloper/kawaiianimes/ui/auth/AuthFeedbackKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 7 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n*L\n1#1,147:1\n1047#2,6:148\n1047#2,6:154\n1047#2,6:160\n1047#2,6:166\n1047#2,6:172\n1047#2,6:286\n1047#2,6:292\n1047#2,6:299\n70#3:178\n68#3,8:179\n77#3:248\n70#3:250\n68#3,8:251\n77#3:285\n70#3:305\n68#3,8:306\n77#3:340\n81#4,6:187\n88#4,6:202\n81#4,6:217\n88#4,6:232\n96#4:243\n96#4:247\n81#4,6:259\n88#4,6:274\n96#4:284\n81#4,6:314\n88#4,6:329\n96#4:339\n402#5,9:193\n411#5:208\n402#5,9:223\n411#5:238\n412#5,2:241\n412#5,2:245\n402#5,9:265\n411#5:280\n412#5,2:282\n402#5,9:320\n411#5:335\n412#5,2:337\n142#6:209\n142#6:210\n142#6:239\n142#6:240\n142#6:249\n142#6:281\n142#6:298\n142#6:336\n87#7,6:211\n94#7:244\n*S KotlinDebug\n*F\n+ 1 AuthFeedback.kt\ncom/darkdeveloper/kawaiianimes/ui/auth/AuthFeedbackKt\n*L\n68#1:148,6\n78#1:154,6\n80#1:160,6\n85#1:166,6\n88#1:172,6\n131#1:286,6\n132#1:292,6\n136#1:299,6\n81#1:178\n81#1:179,8\n81#1:248\n119#1:250\n119#1:251,8\n119#1:285\n133#1:305\n133#1:306,8\n133#1:340\n81#1:187,6\n81#1:202,6\n98#1:217,6\n98#1:232,6\n98#1:243\n81#1:247\n119#1:259,6\n119#1:274,6\n119#1:284\n133#1:314,6\n133#1:329,6\n133#1:339\n81#1:193,9\n81#1:208\n98#1:223,9\n98#1:238\n98#1:241,2\n81#1:245,2\n119#1:265,9\n119#1:280\n119#1:282,2\n133#1:320,9\n133#1:335\n133#1:337,2\n99#1:209\n101#1:210\n106#1:239\n110#1:240\n121#1:249\n125#1:281\n135#1:298\n144#1:336\n98#1:211,6\n98#1:244\n*E\n"})
public final class AuthFeedbackKt {
    private static final long Success = ColorKt.Color(4282622023L);
    private static final long OverlayScrim = Color.copy-wmQWz5c$default(ColorKt.Color(4279111187L), 0.96f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
    private static final int FADE_MS = 220;
    private static final int BADGE_SIZE = 92;

    private static final Unit AuthFeedbackOverlay$lambda$2(AuthFeedback $feedback, Modifier $modifier, int $$changed, int $$default, Composer $composer, int $force) {
        AuthFeedbackOverlay($feedback, $modifier, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default);
        return Unit.INSTANCE;
    }

    private static final Unit FeedbackContent$lambda$5(AuthFeedback $feedback, int $$changed, Composer $composer, int $force) {
        FeedbackContent($feedback, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
        return Unit.INSTANCE;
    }

    private static final Unit WorkingBadge$lambda$1(int $$changed, Composer $composer, int $force) {
        WorkingBadge($composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
        return Unit.INSTANCE;
    }

    private static final Unit SuccessBadge$lambda$4(int $$changed, Composer $composer, int $force) {
        SuccessBadge($composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x006e  */
    /* JADX WARN: Code duplicated, block: B:25:0x0072  */
    /* JADX WARN: Code duplicated, block: B:28:0x007f  */
    /* JADX WARN: Code duplicated, block: B:30:0x0086  */
    /* JADX WARN: Code duplicated, block: B:33:0x0093  */
    /* JADX WARN: Code duplicated, block: B:36:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:37:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:40:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:43:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:44:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:48:0x0142  */
    /* JADX WARN: Code duplicated, block: B:51:0x0152  */
    /* JADX WARN: Code duplicated, block: B:54:0x0163 A[RETURN] */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 2080559688, startOffset = 2811, endOffset = 3219)
    @Composable
    public static final void AuthFeedbackOverlay(AuthFeedback feedback, Modifier modifier, Composer $composer, int $changed, int i) {
        int i2;
        int i3;
        boolean z;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Object objRememberedValue;
        Object obj;
        AuthFeedback[] last;
        boolean z2;
        Composer $composer2 = $composer.startRestartGroup(2080559688);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= ($changed & 8) == 0 ? $composer2.changed(feedback) : $composer2.changedInstance(feedback) ? 4 : 2;
        }
        if ((i & 2) == 0) {
            if (($changed & 48) == 0) {
                i2 = $dirty;
                i3 = $composer2.changed(modifier) ? 32 : 16;
            }
            if (($dirty & 19) != 18) {
                z = true;
            } else {
                z = false;
            }
            if ($composer2.shouldExecute(z, $dirty & 1)) {
                $composer2.skipToGroupEnd();
            } else {
                if ((i & 2) != 0) {
                    modifier = (Modifier) Modifier.Companion;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(2080559688, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.auth.AuthFeedbackOverlay (AuthFeedback.kt:66)");
                }
                objRememberedValue = $composer2.rememberedValue();
                if (objRememberedValue == Composer.Companion.getEmpty()) {
                    Object value$iv = new AuthFeedback[1];
                    $composer2.updateRememberedValue(value$iv);
                    obj = value$iv;
                } else {
                    obj = objRememberedValue;
                }
                last = (AuthFeedback[]) obj;
                if (feedback != null) {
                    last[0] = feedback;
                }
                if (feedback != null) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                AnimatedVisibilityKt.AnimatedVisibility(z2, modifier, EnterExitTransitionKt.fadeIn$default(AnimationSpecKt.tween$default(FADE_MS, 0, (Easing) null, 6, (Object) null), 0.0f, 2, (Object) null), EnterExitTransitionKt.fadeOut$default(AnimationSpecKt.tween$default(FADE_MS, 0, (Easing) null, 6, (Object) null), 0.0f, 2, (Object) null), (String) null, ComposableLambdaKt.rememberComposableLambda(317429872, true, (v1, v2, v3) -> {
                    return AuthFeedbackOverlay$lambda$1(r7, v1, v2, v3);
                }, $composer2, 54), $composer2, 200064 | (112 & $dirty), 16);
                if (ComposerKt.isTraceInProgress()) {
                }
            }
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                Modifier modifier2 = modifier;
                scopeUpdateScopeEndRestartGroup.updateScope((v4, v5) -> {
                    return AuthFeedbackOverlay$lambda$2(r1, r2, r3, r4, v4, v5);
                });
            }
        }
        i2 = $dirty;
        i3 = 48;
        $dirty = i2 | i3;
        if (($dirty & 19) != 18) {
            z = true;
        } else {
            z = false;
        }
        if ($composer2.shouldExecute(z, $dirty & 1)) {
            $composer2.skipToGroupEnd();
        } else {
            if ((i & 2) != 0) {
                modifier = (Modifier) Modifier.Companion;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2080559688, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.auth.AuthFeedbackOverlay (AuthFeedback.kt:66)");
            }
            objRememberedValue = $composer2.rememberedValue();
            if (objRememberedValue == Composer.Companion.getEmpty()) {
                Object value$iv2 = new AuthFeedback[1];
                $composer2.updateRememberedValue(value$iv2);
                obj = value$iv2;
            } else {
                obj = objRememberedValue;
            }
            last = (AuthFeedback[]) obj;
            if (feedback != null) {
                last[0] = feedback;
            }
            if (feedback != null) {
                z2 = true;
            } else {
                z2 = false;
            }
            AnimatedVisibilityKt.AnimatedVisibility(z2, modifier, EnterExitTransitionKt.fadeIn$default(AnimationSpecKt.tween$default(FADE_MS, 0, (Easing) null, 6, (Object) null), 0.0f, 2, (Object) null), EnterExitTransitionKt.fadeOut$default(AnimationSpecKt.tween$default(FADE_MS, 0, (Easing) null, 6, (Object) null), 0.0f, 2, (Object) null), (String) null, ComposableLambdaKt.rememberComposableLambda(317429872, true, (v1, v2, v3) -> {
                return AuthFeedbackOverlay$lambda$1(r7, v1, v2, v3);
            }, $composer2, 54), $composer2, 200064 | (112 & $dirty), 16);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            Modifier modifier3 = modifier;
            scopeUpdateScopeEndRestartGroup.updateScope((v4, v5) -> {
                return AuthFeedbackOverlay$lambda$2(r1, r2, r3, r4, v4, v5);
            });
        }
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 317429872, startOffset = 3132, endOffset = 3217)
    @Composable
    private static final Unit AuthFeedbackOverlay$lambda$1(AuthFeedback[] $last, AnimatedVisibilityScope $this$AnimatedVisibility, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$AnimatedVisibility, "$this$AnimatedVisibility");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(317429872, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.auth.AuthFeedbackOverlay.<anonymous> (AuthFeedback.kt:70)");
            }
            AuthFeedback shown = $last[0];
            if (shown != null) {
                $composer.startReplaceGroup(107430822);
                FeedbackContent(shown, $composer, 0);
                $composer.endReplaceGroup();
            } else {
                $composer.startReplaceGroup(-964590670);
                $composer.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 1002620796, startOffset = 3241, endOffset = 4985)
    @Composable
    private static final void FeedbackContent(AuthFeedback feedback, Composer $composer, int $changed) {
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        Composer $composer2 = $composer.startRestartGroup(1002620796);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= ($changed & 8) == 0 ? $composer2.changed(feedback) : $composer2.changedInstance(feedback) ? 4 : 2;
        }
        if (!$composer2.shouldExecute(($dirty & 3) != 2, $dirty & 1)) {
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1002620796, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.auth.FeedbackContent (AuthFeedback.kt:76)");
            }
            Object objRememberedValue = $composer2.rememberedValue();
            if (objRememberedValue == Composer.Companion.getEmpty()) {
                Object value$iv = new FocusRequester();
                $composer2.updateRememberedValue(value$iv);
                obj = value$iv;
            } else {
                obj = objRememberedValue;
            }
            FocusRequester focus = (FocusRequester) obj;
            AuthFeedback.Done done = feedback instanceof AuthFeedback.Done ? (AuthFeedback.Done) feedback : null;
            AuthAction action = done != null ? done.getAction() : null;
            final AuthAction action2 = action;
            boolean invalid$iv = $composer2.changed(action2);
            Object it$iv = $composer2.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                AuthAction authAction = action;
                Object value$iv2 = (Function2) new AuthFeedbackKt$FeedbackContent$1$1(action2, focus, null);
                action = authAction;
                $composer2.updateRememberedValue(value$iv2);
                obj2 = value$iv2;
            } else {
                obj2 = it$iv;
            }
            EffectsKt.LaunchedEffect(action, (Function2) obj2, $composer2, 0);
            Modifier modifier = BackgroundKt.background-bw27NRU$default(SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null), OverlayScrim, (Shape) null, 2, (Object) null);
            Object it$iv2 = Unit.INSTANCE;
            Object objRememberedValue2 = $composer2.rememberedValue();
            if (objRememberedValue2 == Composer.Companion.getEmpty()) {
                Object value$iv3 = (PointerInputEventHandler) new PointerInputEventHandler() { // from class: com.darkdeveloper.kawaiianimes.ui.auth.AuthFeedbackKt$FeedbackContent$2$1
                    public final Object invoke(PointerInputScope $this$invoke, Continuation<? super Unit> continuation) {
                        Object objDetectTapGestures$default = TapGestureDetectorKt.detectTapGestures$default($this$invoke, (Function1) null, (Function1) null, (Function3) null, AuthFeedbackKt$FeedbackContent$2$1::invoke$lambda$0, continuation, 7, (Object) null);
                        return objDetectTapGestures$default == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDetectTapGestures$default : Unit.INSTANCE;
                    }

                    private static final Unit invoke$lambda$0(Offset it) {
                        return Unit.INSTANCE;
                    }
                };
                modifier = modifier;
                it$iv2 = it$iv2;
                $composer2.updateRememberedValue(value$iv3);
                obj3 = value$iv3;
            } else {
                obj3 = objRememberedValue2;
            }
            Modifier modifierFocusable$default = FocusableKt.focusable$default(FocusRequesterModifierKt.focusRequester(SuspendingPointerInputFilterKt.pointerInput(modifier, it$iv2, (PointerInputEventHandler) obj3), focus), false, (MutableInteractionSource) null, 3, (Object) null);
            boolean invalid$iv2 = $composer2.changed(action2);
            Object it$iv3 = $composer2.rememberedValue();
            if (invalid$iv2 || it$iv3 == Composer.Companion.getEmpty()) {
                Object value$iv4 = (Function1) new Function1<KeyEvent, Boolean>() { // from class: com.darkdeveloper.kawaiianimes.ui.auth.AuthFeedbackKt$FeedbackContent$3$1
                    /* JADX INFO: renamed from: invoke-ZmokQxo, reason: not valid java name */
                    private Boolean m827invokeZmokQxo(Object event) {
                        boolean z;
                        Intrinsics.checkNotNullParameter(event, "event");
                        if (action2 != null && KeyEventType.equals-impl0(KeyEvent_desktopKt.getType-ZmokQxo(event), KeyEventType.Companion.getKeyDown-CS__XNY()) && (Key.equals-impl0(KeyEvent_desktopKt.getKey-ZmokQxo(event), Key.Companion.getEnter-EK5gGoQ()) || Key.equals-impl0(KeyEvent_desktopKt.getKey-ZmokQxo(event), Key.Companion.getNumPadEnter-EK5gGoQ()))) {
                            action2.getOnClick().invoke();
                            z = true;
                        } else {
                            z = false;
                        }
                        return Boolean.valueOf(z);
                    }

                    public final /* bridge */ /* synthetic */ Object invoke(Object p1) {
                        boolean z;
                        Object obj5 = ((KeyEvent) p1).unbox-impl();
                        Intrinsics.checkNotNullParameter(obj5, "event");
                        if (action2 != null && KeyEventType.equals-impl0(KeyEvent_desktopKt.getType-ZmokQxo(obj5), KeyEventType.Companion.getKeyDown-CS__XNY()) && (Key.equals-impl0(KeyEvent_desktopKt.getKey-ZmokQxo(obj5), Key.Companion.getEnter-EK5gGoQ()) || Key.equals-impl0(KeyEvent_desktopKt.getKey-ZmokQxo(obj5), Key.Companion.getNumPadEnter-EK5gGoQ()))) {
                            action2.getOnClick().invoke();
                            z = true;
                        } else {
                            z = false;
                        }
                        return Boolean.valueOf(z);
                    }
                };
                modifierFocusable$default = modifierFocusable$default;
                $composer2.updateRememberedValue(value$iv4);
                obj4 = value$iv4;
            } else {
                obj4 = it$iv3;
            }
            Modifier modifier$iv = KeyInputModifierKt.onKeyEvent(modifierFocusable$default, (Function1) obj4);
            Alignment contentAlignment$iv = Alignment.Companion.getCenter();
            MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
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
            BoxScope boxScope = BoxScopeInstance.INSTANCE;
            Modifier modifier$iv2 = SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(340.0f));
            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getCenterHorizontally();
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(12.0f));
            MeasurePolicy measurePolicy$iv2 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer2, 54);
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
            ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
            Boolean boolValueOf = Boolean.valueOf(feedback instanceof AuthFeedback.Done);
            FiniteAnimationSpec finiteAnimationSpecTween$default = AnimationSpecKt.tween$default(FADE_MS, 0, (Easing) null, 6, (Object) null);
            ComposableSingletons$AuthFeedbackKt composableSingletons$AuthFeedbackKt = ComposableSingletons$AuthFeedbackKt.INSTANCE;
            CrossfadeKt.Crossfade(boolValueOf, (Modifier) null, finiteAnimationSpecTween$default, "authFeedbackBadge", ComposableSingletons$AuthFeedbackKt.f6lambda$1580155785, $composer2, 28032, 2);
            SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8.0f)), $composer2, 6);
            TextKt.Text-Nvy7gAk(feedback.getTitle(), (Modifier) null, Color.Companion.getWhite-0d7_KjU(), (TextAutoSize) null, TextUnitKt.getSp(24), (FontStyle) null, FontWeight.Companion.getBlack(), (FontFamily) null, 0L, (TextDecoration) null, TextAlign.box-impl(TextAlign.Companion.getCenter-e0LSkKk()), 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 1597824, 0, 261034);
            TextKt.Text-Nvy7gAk(feedback.getDetail(), (Modifier) null, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.62f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, TextUnitKt.getSp(14), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.box-impl(TextAlign.Companion.getCenter-e0LSkKk()), 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 24960, 0, 261098);
            if (action2 == null) {
                $composer2.startReplaceGroup(-418513692);
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(-418513691);
                SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(12.0f)), $composer2, 6);
                AuthControlsKt.AuthPrimaryButton(action2.getLabel(), false, true, action2.getOnClick(), $composer2, 432);
                Unit unit = Unit.INSTANCE;
                $composer2.endReplaceGroup();
                Unit unit2 = Unit.INSTANCE;
            }
            $composer2.endNode();
            $composer2.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope((v2, v3) -> {
                return FeedbackContent$lambda$5(r1, r2, v2, v3);
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -250204637, startOffset = 5007, endOffset = 5402)
    @Composable
    public static final void WorkingBadge(Composer $composer, int $changed) {
        Composer $composer2 = $composer.startRestartGroup(-250204637);
        if (!$composer2.shouldExecute($changed != 0, $changed & 1)) {
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-250204637, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.auth.WorkingBadge (AuthFeedback.kt:117)");
            }
            Modifier modifier = SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(92.0f));
            Brush.Companion companion = Brush.Companion;
            DesktopColors desktopColors = DesktopColors.INSTANCE;
            Modifier modifier$iv = BackgroundKt.background$default(modifier, Brush.Companion.radialGradient-P_Vx-Ks$default(companion, CollectionsKt.listOf(new Color[]{Color.box-impl(Color.copy-wmQWz5c$default(DesktopColors.m960getBrand0d7_KjU(), 0.28f, 0.0f, 0.0f, 0.0f, 14, (Object) null)), Color.box-impl(Color.Companion.getTransparent-0d7_KjU())}), 0L, 0.0f, 0, 14, (Object) null), RoundedCornerShapeKt.getCircleShape(), 0.0f, 4, (Object) null);
            Alignment contentAlignment$iv = Alignment.Companion.getCenter();
            MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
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
            BoxScope boxScope = BoxScopeInstance.INSTANCE;
            Modifier modifier2 = SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(46.0f));
            DesktopColors desktopColors2 = DesktopColors.INSTANCE;
            ProgressIndicatorKt.CircularProgressIndicator-4lLiAd8(modifier2, DesktopColors.m960getBrand0d7_KjU(), Dp.constructor-impl(3.0f), 0L, 0, 0.0f, $composer2, 390, 56);
            $composer2.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope((v1, v2) -> {
                return WorkingBadge$lambda$1(r1, v1, v2);
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -138948079, startOffset = 5424, endOffset = 6075)
    @Composable
    public static final void SuccessBadge(Composer $composer, int $changed) {
        Object obj;
        Object obj2;
        Object obj3;
        Composer $composer2 = $composer.startRestartGroup(-138948079);
        if (!$composer2.shouldExecute($changed != 0, $changed & 1)) {
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-138948079, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.auth.SuccessBadge (AuthFeedback.kt:129)");
            }
            Object objRememberedValue = $composer2.rememberedValue();
            if (objRememberedValue == Composer.Companion.getEmpty()) {
                Object value$iv = AnimatableKt.Animatable$default(0.55f, 0.0f, 2, (Object) null);
                $composer2.updateRememberedValue(value$iv);
                obj = value$iv;
            } else {
                obj = objRememberedValue;
            }
            Animatable scale = (Animatable) obj;
            Unit unit = Unit.INSTANCE;
            boolean invalid$iv = $composer2.changedInstance(scale);
            Object it$iv = $composer2.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                Object value$iv2 = (Function2) new AuthFeedbackKt$SuccessBadge$1$1(scale, null);
                unit = unit;
                $composer2.updateRememberedValue(value$iv2);
                obj2 = value$iv2;
            } else {
                obj2 = it$iv;
            }
            EffectsKt.LaunchedEffect(unit, (Function2) obj2, $composer2, 6);
            Modifier modifier = SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(92.0f));
            boolean invalid$iv2 = $composer2.changedInstance(scale);
            Object it$iv2 = $composer2.rememberedValue();
            if (invalid$iv2 || it$iv2 == Composer.Companion.getEmpty()) {
                Object value$iv3 = (v1) -> {
                    return SuccessBadge$lambda$2$0(r0, v1);
                };
                modifier = modifier;
                $composer2.updateRememberedValue(value$iv3);
                obj3 = value$iv3;
            } else {
                obj3 = it$iv2;
            }
            Modifier modifier$iv = BackgroundKt.background-bw27NRU$default(ClipKt.clip(GraphicsLayerModifierKt.graphicsLayer(modifier, (Function1) obj3), RoundedCornerShapeKt.getCircleShape()), Color.copy-wmQWz5c$default(Success, 0.18f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (Shape) null, 2, (Object) null);
            Alignment contentAlignment$iv = Alignment.Companion.getCenter();
            MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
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
            BoxScope boxScope = BoxScopeInstance.INSTANCE;
            IconKt.Icon-ww6aTOc(CheckKt.getCheck(Icons.Rounded.INSTANCE), (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(48.0f)), Success, $composer2, 3504, 0);
            $composer2.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope((v1, v2) -> {
                return SuccessBadge$lambda$4(r1, v1, v2);
            });
        }
    }

    private static final Unit SuccessBadge$lambda$2$0(Animatable $scale, GraphicsLayerScope $this$graphicsLayer) {
        Intrinsics.checkNotNullParameter($this$graphicsLayer, "$this$graphicsLayer");
        $this$graphicsLayer.setScaleX(((Number) $scale.getValue()).floatValue());
        $this$graphicsLayer.setScaleY(((Number) $scale.getValue()).floatValue());
        return Unit.INSTANCE;
    }
}
