/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.animation.AnimatedVisibilityKt
 *  androidx.compose.animation.AnimatedVisibilityScope
 *  androidx.compose.animation.EnterExitTransitionKt
 *  androidx.compose.animation.EnterTransition
 *  androidx.compose.animation.ExitTransition
 *  androidx.compose.animation.core.Animatable
 *  androidx.compose.animation.core.AnimatableKt
 *  androidx.compose.animation.core.AnimationSpec
 *  androidx.compose.animation.core.AnimationSpecKt
 *  androidx.compose.animation.core.AnimationVector1D
 *  androidx.compose.animation.core.Easing
 *  androidx.compose.animation.core.EasingKt
 *  androidx.compose.animation.core.FiniteAnimationSpec
 *  androidx.compose.foundation.BackgroundKt
 *  androidx.compose.foundation.BorderKt
 *  androidx.compose.foundation.ClickableKt
 *  androidx.compose.foundation.interaction.InteractionSourceKt
 *  androidx.compose.foundation.interaction.MutableInteractionSource
 *  androidx.compose.foundation.layout.Arrangement
 *  androidx.compose.foundation.layout.Arrangement$Horizontal
 *  androidx.compose.foundation.layout.Arrangement$Vertical
 *  androidx.compose.foundation.layout.BoxKt
 *  androidx.compose.foundation.layout.BoxScope
 *  androidx.compose.foundation.layout.BoxScopeInstance
 *  androidx.compose.foundation.layout.ColumnKt
 *  androidx.compose.foundation.layout.ColumnScope
 *  androidx.compose.foundation.layout.ColumnScopeInstance
 *  androidx.compose.foundation.layout.PaddingKt
 *  androidx.compose.foundation.layout.RowKt
 *  androidx.compose.foundation.layout.RowScope
 *  androidx.compose.foundation.layout.RowScopeInstance
 *  androidx.compose.foundation.layout.SizeKt
 *  androidx.compose.foundation.shape.RoundedCornerShape
 *  androidx.compose.foundation.shape.RoundedCornerShapeKt
 *  androidx.compose.material3.IconKt
 *  androidx.compose.material3.TextKt
 *  androidx.compose.runtime.Applier
 *  androidx.compose.runtime.Composable
 *  androidx.compose.runtime.ComposableTarget
 *  androidx.compose.runtime.ComposablesKt
 *  androidx.compose.runtime.Composer
 *  androidx.compose.runtime.ComposerKt
 *  androidx.compose.runtime.CompositionLocalMap
 *  androidx.compose.runtime.EffectsKt
 *  androidx.compose.runtime.MutableState
 *  androidx.compose.runtime.RecomposeScopeImplKt
 *  androidx.compose.runtime.ScopeUpdateScope
 *  androidx.compose.runtime.SnapshotStateKt
 *  androidx.compose.runtime.State
 *  androidx.compose.runtime.Updater
 *  androidx.compose.runtime.internal.ComposableLambdaKt
 *  androidx.compose.runtime.internal.FunctionKeyMeta
 *  androidx.compose.ui.Alignment
 *  androidx.compose.ui.Alignment$Horizontal
 *  androidx.compose.ui.Alignment$Vertical
 *  androidx.compose.ui.ComposedModifierKt
 *  androidx.compose.ui.Modifier
 *  androidx.compose.ui.Modifier$Companion
 *  androidx.compose.ui.draw.ClipKt
 *  androidx.compose.ui.draw.ShadowKt
 *  androidx.compose.ui.graphics.Color
 *  androidx.compose.ui.graphics.ColorKt
 *  androidx.compose.ui.graphics.GraphicsLayerModifierKt
 *  androidx.compose.ui.graphics.GraphicsLayerScope
 *  androidx.compose.ui.graphics.Shape
 *  androidx.compose.ui.graphics.vector.ImageVector
 *  androidx.compose.ui.layout.MeasurePolicy
 *  androidx.compose.ui.node.ComposeUiNode
 *  androidx.compose.ui.text.font.FontWeight
 *  androidx.compose.ui.unit.Dp
 *  androidx.compose.ui.unit.TextUnitKt
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.Unit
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
 *  kotlinx.coroutines.DelayKt
 */
package com.darkdeveloper.kawaiianimes.ui.components;

import androidx.compose.animation.AnimatedVisibilityKt;
import androidx.compose.animation.AnimatedVisibilityScope;
import androidx.compose.animation.EnterExitTransitionKt;
import androidx.compose.animation.EnterTransition;
import androidx.compose.animation.ExitTransition;
import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.AnimatableKt;
import androidx.compose.animation.core.AnimationSpec;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.AnimationVector1D;
import androidx.compose.animation.core.Easing;
import androidx.compose.animation.core.EasingKt;
import androidx.compose.animation.core.FiniteAnimationSpec;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.interaction.InteractionSourceKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.internal.FunctionKeyMeta;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.draw.ShadowKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.GraphicsLayerModifierKt;
import androidx.compose.ui.graphics.GraphicsLayerScope;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import com.darkdeveloper.kawaiianimes.ui.components.DesktopToastContent;
import com.darkdeveloper.kawaiianimes.ui.components.DesktopToastParser;
import com.darkdeveloper.kawaiianimes.ui.components.ToastKind;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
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
import kotlinx.coroutines.DelayKt;

@Metadata(mv={2, 4, 0}, k=2, xi=48, d1={"\u0000H\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\u001ag\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00052\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007H\u0007b\u0002\b\u000fb\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0012\u00a2\u0006\u0002\u0010\u000e\u001aG\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u00052\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007H\u0003b\u0002\b\u000fb\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0012\u00a2\u0006\u0002\u0010\u0016\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082\u0004\u00a2\u0006\u0002\n\u0000\"\u000e\u0010\u0017\u001a\u00020\u000bX\u0082T\u00a2\u0006\u0002\n\u0000\"\u000e\u0010\u0018\u001a\u00020\u0019X\u0082T\u00a2\u0006\u0002\n\u0000\"\u000e\u0010\u001a\u001a\u00020\u0019X\u0082T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001b\u00b2\u0006\n\u0010\u001c\u001a\u00020\u001dX\u008a\u008e\u0002\u00b2\u0006\f\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u008a\u008e\u0002"}, d2={"CardShape", "Landroidx/compose/foundation/shape/RoundedCornerShape;", "DesktopToast", "", "message", "", "onDismiss", "Lkotlin/Function0;", "modifier", "Landroidx/compose/ui/Modifier;", "durationMs", "", "actionLabel", "onAction", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;JLjava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "ToastCard", "content", "Lcom/darkdeveloper/kawaiianimes/ui/components/DesktopToastContent;", "(Lcom/darkdeveloper/kawaiianimes/ui/components/DesktopToastContent;JLjava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "DEFAULT_DURATION_MS", "ENTER_MS", "", "EXIT_MS", "KawaiiAnimesKMP:composeApp", "visible", ""})
@SourceDebugExtension(value={"SMAP\nDesktopToast.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DesktopToast.kt\ncom/darkdeveloper/kawaiianimes/ui/components/DesktopToastKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 7 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 8 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 9 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 10 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,173:1\n1047#2,6:174\n1047#2,6:180\n1047#2,6:186\n1047#2,6:192\n1047#2,6:229\n1047#2,6:235\n1047#2,6:245\n1047#2,6:251\n1047#2,6:257\n1047#2,6:263\n1047#2,6:336\n1047#2,6:414\n1047#2,6:473\n70#3:198\n68#3,8:199\n77#3:244\n70#3:273\n67#3,9:274\n70#3:342\n68#3,8:343\n77#3:377\n70#3:426\n67#3,9:427\n77#3:461\n77#3:465\n81#4,6:207\n88#4,6:222\n96#4:243\n81#4,6:283\n88#4,6:298\n81#4,6:313\n88#4,6:328\n81#4,6:351\n88#4,6:366\n96#4:376\n81#4,6:388\n88#4,6:403\n96#4:412\n96#4:423\n81#4,6:436\n88#4,6:451\n96#4:460\n96#4:464\n402#5,9:213\n411#5:228\n412#5,2:241\n402#5,9:289\n411#5:304\n402#5,9:319\n411#5:334\n402#5,9:357\n411#5:372\n412#5,2:374\n402#5,9:394\n411#5,3:409\n412#5,2:421\n402#5,9:442\n411#5,3:457\n412#5,2:462\n142#6:269\n142#6:270\n142#6:271\n142#6:272\n142#6:305\n142#6:306\n142#6:335\n142#6:373\n142#6:378\n142#6:420\n142#6:425\n142#6:479\n99#7,6:307\n106#7:424\n87#8:379\n85#8,8:380\n94#8:413\n85#9:466\n117#9,2:467\n85#9:469\n117#9,2:470\n1#10:472\n*S KotlinDebug\n*F\n+ 1 DesktopToast.kt\ncom/darkdeveloper/kawaiianimes/ui/components/DesktopToastKt\n*L\n61#1:174,6\n63#1:180,6\n64#1:186,6\n66#1:192,6\n83#1:229,6\n86#1:235,6\n102#1:245,6\n103#1:251,6\n104#1:257,6\n107#1:263,6\n128#1:336,6\n153#1:414,6\n90#1:473,6\n79#1:198\n79#1:199,8\n79#1:244\n111#1:273\n111#1:274,9\n125#1:342\n125#1:343,8\n125#1:377\n158#1:426\n158#1:427,9\n158#1:461\n111#1:465\n79#1:207,6\n79#1:222,6\n79#1:243\n111#1:283,6\n111#1:298,6\n120#1:313,6\n120#1:328,6\n125#1:351,6\n125#1:366,6\n125#1:376\n138#1:388,6\n138#1:403,6\n138#1:412\n120#1:423\n158#1:436,6\n158#1:451,6\n158#1:460\n111#1:464\n79#1:213,9\n79#1:228\n79#1:241,2\n111#1:289,9\n111#1:304\n120#1:319,9\n120#1:334\n125#1:357,9\n125#1:372\n125#1:374,2\n138#1:394,9\n138#1:409,3\n120#1:421,2\n158#1:442,9\n158#1:457,3\n111#1:462,2\n113#1:269\n114#1:270\n115#1:271\n118#1:272\n121#1:305\n122#1:306\n127#1:335\n136#1:373\n138#1:378\n154#1:420\n162#1:425\n52#1:479\n120#1:307,6\n120#1:424\n138#1:379\n138#1:380,8\n138#1:413\n63#1:466\n63#1:467,2\n64#1:469\n64#1:470,2\n*E\n"})
public final class DesktopToastKt {
    private static final RoundedCornerShape CardShape = RoundedCornerShapeKt.RoundedCornerShape-0680j_4((float)Dp.constructor-impl((float)18.0f));
    private static final long DEFAULT_DURATION_MS = 2800L;
    private static final int ENTER_MS = 260;
    private static final int EXIT_MS = 220;

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=1636371527, startOffset=2345, endOffset=3857)
    public static final void DesktopToast(String message, Function0<Unit> onDismiss, Modifier modifier, long durationMs, String actionLabel, Function0<Unit> onAction, Composer $composer, int $changed, int n) {
        int $dirty2;
        block53: {
            int n2;
            int n3;
            block52: {
                block51: {
                    block50: {
                        int n4;
                        int n5;
                        block49: {
                            block48: {
                                block47: {
                                    int n6;
                                    int n7;
                                    block46: {
                                        block45: {
                                            block44: {
                                                int n8;
                                                int n9;
                                                block43: {
                                                    block42: {
                                                        Intrinsics.checkNotNullParameter(onDismiss, (String)"onDismiss");
                                                        $composer = $composer.startRestartGroup(1636371527);
                                                        $dirty2 = $changed;
                                                        if (($changed & 6) == 0) {
                                                            $dirty2 |= $composer.changed((Object)message) ? 4 : 2;
                                                        }
                                                        if (($changed & 0x30) == 0) {
                                                            $dirty2 |= $composer.changedInstance(onDismiss) ? 32 : 16;
                                                        }
                                                        if ((n & 4) == 0) break block42;
                                                        n9 = $dirty2;
                                                        n8 = 384;
                                                        break block43;
                                                    }
                                                    if (($changed & 0x180) != 0) break block44;
                                                    n9 = $dirty2;
                                                    n8 = $composer.changed((Object)modifier) ? 256 : 128;
                                                }
                                                $dirty2 = n9 | n8;
                                            }
                                            if ((n & 8) == 0) break block45;
                                            n7 = $dirty2;
                                            n6 = 3072;
                                            break block46;
                                        }
                                        if (($changed & 0xC00) != 0) break block47;
                                        n7 = $dirty2;
                                        n6 = $composer.changed(durationMs) ? 2048 : 1024;
                                    }
                                    $dirty2 = n7 | n6;
                                }
                                if ((n & 0x10) == 0) break block48;
                                n5 = $dirty2;
                                n4 = 24576;
                                break block49;
                            }
                            if (($changed & 0x6000) != 0) break block50;
                            n5 = $dirty2;
                            n4 = $composer.changed((Object)actionLabel) ? 16384 : 8192;
                        }
                        $dirty2 = n5 | n4;
                    }
                    if ((n & 0x20) == 0) break block51;
                    n3 = $dirty2;
                    n2 = 196608;
                    break block52;
                }
                if (($changed & 0x30000) != 0) break block53;
                n3 = $dirty2;
                n2 = $composer.changedInstance(onAction) ? 131072 : 65536;
            }
            $dirty2 = n3 | n2;
        }
        if ($composer.shouldExecute(($dirty2 & 0x12493) != 74898, $dirty2 & 1)) {
            Function1 function1;
            Function1 function12;
            Function1 value$iv;
            Function1 function13;
            EnterTransition enterTransition;
            void $composer2;
            void measurePolicy$iv$iv;
            void modifier$iv$iv;
            void contentAlignment$iv;
            MeasurePolicy measurePolicy$iv;
            Object object;
            Object object2;
            Object object3;
            Composer $this$cache$iv;
            Object it$iv;
            Composer $this$cache$iv2;
            if ((n & 4) != 0) {
                modifier = (Modifier)Modifier.Companion;
            }
            if ((n & 8) != 0) {
                durationMs = 2800L;
            }
            if ((n & 0x10) != 0) {
                actionLabel = null;
            }
            if ((n & 0x20) != 0) {
                Function0 function0;
                Object object4;
                $this$cache$iv2 = $composer;
                Object it$iv2 = $this$cache$iv2.rememberedValue();
                if (it$iv2 == Composer.Companion.getEmpty()) {
                    Function0 value$iv2 = DesktopToastKt::DesktopToast$lambda$0$0;
                    $this$cache$iv2.updateRememberedValue((Object)value$iv2);
                    object4 = value$iv2;
                } else {
                    object4 = it$iv2;
                }
                onAction = function0 = (Function0)object4;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)1636371527, (int)$dirty2, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.components.DesktopToast (DesktopToast.kt:61)");
            }
            if ((it$iv = ($this$cache$iv = $composer).rememberedValue()) == Composer.Companion.getEmpty()) {
                MutableState value$iv3 = SnapshotStateKt.mutableStateOf$default((Object)Boolean.FALSE, null, (int)2, null);
                $this$cache$iv.updateRememberedValue((Object)value$iv3);
                object3 = value$iv3;
            } else {
                object3 = it$iv;
            }
            $this$cache$iv2 = (MutableState)object3;
            MutableState visible$delegate = $this$cache$iv2;
            Composer $this$cache$iv3 = $composer;
            it$iv = $this$cache$iv3.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                MutableState value$iv4 = SnapshotStateKt.mutableStateOf$default(null, null, (int)2, null);
                $this$cache$iv3.updateRememberedValue((Object)value$iv4);
                object2 = value$iv4;
            } else {
                object2 = it$iv;
            }
            $this$cache$iv = (MutableState)object2;
            MutableState content$delegate = $this$cache$iv;
            String string2 = message;
            $this$cache$iv3 = $composer;
            boolean invalid$iv = ($dirty2 & 0xE) == 4 | ($dirty2 & 0x1C00) == 2048 | ($dirty2 & 0x70) == 32;
            it$iv = $this$cache$iv3.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                string2 = invalid$iv = string2;
                Function2 value$iv5 = (Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(message, durationMs, onDismiss, (MutableState<Boolean>)visible$delegate, (MutableState<DesktopToastContent>)content$delegate, null){
                    private int label;
                    private /* synthetic */ String $message;
                    private /* synthetic */ long $durationMs;
                    private /* synthetic */ Function0<Unit> $onDismiss;
                    private /* synthetic */ MutableState<Boolean> $visible$delegate;
                    private /* synthetic */ MutableState<DesktopToastContent> $content$delegate;
                    {
                        void var2_2;
                        void var1_1;
                        this.$message = var1_1;
                        this.$durationMs = var2_2;
                        this.$onDismiss = $onDismiss;
                        this.$visible$delegate = $visible$delegate;
                        this.$content$delegate = $content$delegate;
                        super(2, $completion);
                    }

                    /*
                     * Unable to fully structure code
                     */
                    public final Object invokeSuspend(Object $result) {
                        var2_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        switch (this.label) {
                            case 0: {
                                ResultKt.throwOnFailure((Object)$result);
                                if (this.$message == null) {
                                    DesktopToastKt.access$DesktopToast$lambda$3(this.$visible$delegate, false);
                                    return Unit.INSTANCE;
                                }
                                DesktopToastKt.access$DesktopToast$lambda$6(this.$content$delegate, DesktopToastParser.INSTANCE.parse(this.$message));
                                DesktopToastKt.access$DesktopToast$lambda$3(this.$visible$delegate, true);
                                this.label = 1;
                                if (DelayKt.delay((long)this.$durationMs, (Continuation)((Continuation)this)) == var2_2) {
                                    return var2_2;
                                }
                                ** GOTO lbl16
                            }
                            case 1: {
                                ResultKt.throwOnFailure((Object)$result);
lbl16:
                                // 2 sources

                                DesktopToastKt.access$DesktopToast$lambda$3(this.$visible$delegate, false);
                                this.label = 2;
                                if (DelayKt.delay((long)220L, (Continuation)((Continuation)this)) == var2_2) {
                                    return var2_2;
                                }
                                ** GOTO lbl23
                            }
                            case 2: {
                                ResultKt.throwOnFailure((Object)var1_1);
lbl23:
                                // 2 sources

                                this.$onDismiss.invoke();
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
                $this$cache$iv3.updateRememberedValue((Object)value$iv5);
                object = value$iv5;
            } else {
                object = it$iv;
            }
            Function2 value$iv5 = (Function2)object;
            EffectsKt.LaunchedEffect((Object)string2, (Function2)value$iv5, (Composer)$composer, (int)(0xE & $dirty2));
            value$iv5 = SizeKt.fillMaxSize$default((Modifier)modifier, (float)0.0f, (int)1, null);
            $this$cache$iv3 = Alignment.Companion.getBottomCenter();
            Composer $composer$iv = $composer;
            MeasurePolicy $dirty2 = measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy((Alignment)contentAlignment$iv, (boolean)false);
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
            materialized$iv$iv = visible$delegate;
            materialized$iv$iv = (State)materialized$iv$iv;
            boolean bl = (Boolean)materialized$iv$iv.getValue() != false && DesktopToastKt.DesktopToast$lambda$5((MutableState<DesktopToastContent>)content$delegate) != null;
            Modifier modifier2 = null;
            EnterTransition enterTransition2 = EnterExitTransitionKt.fadeIn$default((FiniteAnimationSpec)((FiniteAnimationSpec)AnimationSpecKt.tween$default((int)260, (int)0, null, (int)6, null)), (float)0.0f, (int)2, null);
            Object object5 = (FiniteAnimationSpec)AnimationSpecKt.tween$default((int)260, (int)0, (Easing)EasingKt.getFastOutSlowInEasing(), (int)2, null);
            Function1 $this$cache$iv22 = $composer2;
            it$iv = $this$cache$iv22.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                it$iv = object5;
                enterTransition = enterTransition2;
                boolean bl2 = bl;
                function13 = DesktopToastKt::DesktopToast$lambda$8$0$0;
                bl = bl2;
                modifier2 = null;
                enterTransition2 = enterTransition;
                object5 = it$iv;
                value$iv = function13;
                $this$cache$iv22.updateRememberedValue((Object)value$iv);
                function12 = value$iv;
            } else {
                function12 = value$iv;
            }
            $this$cache$iv22 = function12;
            EnterTransition enterTransition3 = enterTransition2.plus(EnterExitTransitionKt.slideInVertically((FiniteAnimationSpec)object5, (Function1)$this$cache$iv22)).plus(EnterExitTransitionKt.scaleIn-L8ZKh-E$default((FiniteAnimationSpec)((FiniteAnimationSpec)AnimationSpecKt.spring$default((float)0.7f, (float)400.0f, null, (int)4, null)), (float)0.92f, (long)0L, (int)4, null));
            Object object6 = EnterExitTransitionKt.fadeOut$default((FiniteAnimationSpec)((FiniteAnimationSpec)AnimationSpecKt.tween$default((int)220, (int)0, null, (int)6, null)), (float)0.0f, (int)2, null);
            FiniteAnimationSpec finiteAnimationSpec = (FiniteAnimationSpec)AnimationSpecKt.tween$default((int)220, (int)0, null, (int)6, null);
            $this$cache$iv22 = $composer2;
            it$iv = $this$cache$iv22.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                function13 = finiteAnimationSpec;
                it$iv = object6;
                enterTransition = enterTransition3;
                boolean bl3 = bl;
                Function1 function14 = DesktopToastKt::DesktopToast$lambda$8$1$0;
                bl = bl3;
                modifier2 = null;
                enterTransition3 = enterTransition;
                object6 = it$iv;
                finiteAnimationSpec = function13;
                value$iv = function14;
                $this$cache$iv22.updateRememberedValue((Object)value$iv);
                function1 = value$iv;
            } else {
                void var15_18;
                function1 = var15_18;
            }
            Function1 function15 = function1;
            AnimatedVisibilityKt.AnimatedVisibility((boolean)bl, modifier2, (EnterTransition)enterTransition3, (ExitTransition)object6.plus(EnterExitTransitionKt.slideOutVertically((FiniteAnimationSpec)finiteAnimationSpec, (Function1)function15)).plus(EnterExitTransitionKt.scaleOut-L8ZKh-E$default((FiniteAnimationSpec)((FiniteAnimationSpec)AnimationSpecKt.tween$default((int)220, (int)0, null, (int)6, null)), (float)0.96f, (long)0L, (int)4, null)), null, (Function3)((Function3)ComposableLambdaKt.rememberComposableLambda((int)-623265627, (boolean)true, (arg_0, arg_1, arg_2) -> DesktopToastKt.DesktopToast$lambda$8$2(content$delegate, durationMs, actionLabel, onAction, visible$delegate, arg_0, arg_1, arg_2), (Composer)$composer2, (int)54)), (Composer)$composer2, (int)199680, (int)18);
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
            String string3;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> DesktopToastKt.DesktopToast$lambda$9(string3, (Function0)var1_1, (Modifier)var2_2, (long)var3_3, actionLabel, onAction, $changed, n, arg_0, arg_1));
            return;
        }
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=1057899151, startOffset=3879, endOffset=6876)
    private static final void ToastCard(DesktopToastContent content, long durationMs, String actionLabel, Function0<Unit> onAction, Composer $composer, int $changed) {
        $composer = $composer.startRestartGroup(1057899151);
        int $dirty2 = $changed;
        if (($changed & 6) == 0) {
            $dirty2 |= (($changed & 8) == 0 ? $composer.changed((Object)content) : $composer.changedInstance((Object)content)) ? 4 : 2;
        }
        if (($changed & 0x30) == 0) {
            $dirty2 |= $composer.changed(durationMs) ? 32 : 16;
        }
        if (($changed & 0x180) == 0) {
            $dirty2 |= $composer.changed((Object)actionLabel) ? 256 : 128;
        }
        if (($changed & 0xC00) == 0) {
            $dirty2 |= $composer.changedInstance(onAction) ? 2048 : 1024;
        }
        if ($composer.shouldExecute(($dirty2 & 0x493) != 1170, $dirty2 & 1)) {
            void verticalArrangement$iv;
            Modifier $composer2;
            Arrangement.Vertical measurePolicy$iv$iv;
            Function0 factory$iv$iv$iv;
            void modifier$iv$iv;
            void modifier$iv;
            void contentAlignment$iv;
            Object object;
            Alignment $this$cache$iv;
            Modifier $composer3;
            void measurePolicy$iv$iv2;
            void modifier$iv$iv2;
            void verticalAlignment$iv;
            void horizontalArrangement$iv;
            void $composer4;
            void measurePolicy$iv$iv3;
            void modifier$iv$iv3;
            MeasurePolicy measurePolicy$iv;
            Object object2;
            Object object3;
            DesktopToastContent desktopToastContent;
            Object object4;
            Composer $this$cache$iv2;
            Object object5;
            Object object6;
            void $this$cache$iv3;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)1057899151, (int)$dirty2, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.components.ToastCard (DesktopToast.kt:99)");
            }
            ToastKind kind = content.getKind();
            Composer composer = $composer;
            boolean invalid$iv22 = ($dirty2 & 0xE) == 4 || ($dirty2 & 8) != 0 && $composer.changed((Object)content);
            Object it$iv = $this$cache$iv3.rememberedValue();
            if (invalid$iv22 || it$iv == Composer.Companion.getEmpty()) {
                Animatable value$iv = AnimatableKt.Animatable$default((float)1.0f, (float)0.0f, (int)2, null);
                $this$cache$iv3.updateRememberedValue((Object)value$iv);
                object6 = value$iv;
            } else {
                object6 = it$iv;
            }
            Animatable remaining = object5 = (Animatable)object6;
            Composer invalid$iv22 = $composer;
            boolean invalid$iv = ($dirty2 & 0xE) == 4 || ($dirty2 & 8) != 0 && $composer.changed((Object)content);
            it$iv = $this$cache$iv2.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                Animatable value$iv = AnimatableKt.Animatable$default((float)0.4f, (float)0.0f, (int)2, null);
                $this$cache$iv2.updateRememberedValue((Object)value$iv);
                object4 = value$iv;
            } else {
                object4 = it$iv;
            }
            Animatable pop = invalid$iv = (Animatable)object4;
            DesktopToastContent desktopToastContent2 = content;
            $this$cache$iv2 = $composer;
            invalid$iv = $composer.changedInstance((Object)pop);
            it$iv = $this$cache$iv2.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                desktopToastContent2 = desktopToastContent = desktopToastContent2;
                Function2 value$iv = (Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>((Animatable<Float, AnimationVector1D>)pop, null){
                    private int label;
                    private /* synthetic */ Animatable<Float, AnimationVector1D> $pop;
                    {
                        void var2_2;
                        void var1_1;
                        this.$pop = var1_1;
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
                                if (Animatable.animateTo$default(this.$pop, (Object)Boxing.boxFloat((float)1.0f), (AnimationSpec)((AnimationSpec)AnimationSpecKt.spring$default((float)0.45f, (float)1500.0f, null, (int)4, null)), null, null, (Continuation)((Continuation)this), (int)12, null) != object) return Unit.INSTANCE;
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
                $this$cache$iv2.updateRememberedValue((Object)value$iv);
                object3 = value$iv;
            } else {
                object3 = it$iv;
            }
            Function2 value$iv = (Function2)object3;
            EffectsKt.LaunchedEffect((Object)desktopToastContent2, (Function2)value$iv, (Composer)$composer, (int)(DesktopToastContent.$stable | 0xE & $dirty2));
            DesktopToastContent desktopToastContent3 = content;
            $this$cache$iv2 = $composer;
            invalid$iv = $composer.changedInstance((Object)remaining) | ($dirty2 & 0x70) == 32;
            it$iv = $this$cache$iv2.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                desktopToastContent3 = desktopToastContent = desktopToastContent3;
                value$iv = (Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>((Animatable<Float, AnimationVector1D>)remaining, durationMs, null){
                    private int label;
                    private /* synthetic */ Animatable<Float, AnimationVector1D> $remaining;
                    private /* synthetic */ long $durationMs;
                    {
                        void var2_2;
                        void var1_1;
                        this.$remaining = var1_1;
                        this.$durationMs = var2_2;
                        super(2, $completion);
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
                                if (Animatable.animateTo$default(this.$remaining, (Object)Boxing.boxFloat((float)0.0f), (AnimationSpec)((AnimationSpec)AnimationSpecKt.tween$default((int)((int)this.$durationMs), (int)0, (Easing)EasingKt.getLinearEasing(), (int)2, null)), null, null, (Continuation)((Continuation)this), (int)12, null) != object) return Unit.INSTANCE;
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
                $this$cache$iv2.updateRememberedValue((Object)value$iv);
                object2 = value$iv;
            } else {
                object2 = it$iv;
            }
            value$iv = (Function2)object2;
            EffectsKt.LaunchedEffect((Object)desktopToastContent3, (Function2)value$iv, (Composer)$composer, (int)(DesktopToastContent.$stable | 0xE & $dirty2));
            value$iv = BorderKt.border-xT4_qwU((Modifier)BackgroundKt.background-bw27NRU$default((Modifier)ClipKt.clip((Modifier)ShadowKt.shadow-s4CzXII$default((Modifier)SizeKt.widthIn-VpY3zN4((Modifier)PaddingKt.padding-qDBjuR0$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (float)0.0f, (float)0.0f, (float)Dp.constructor-impl((float)36.0f), (int)7, null), (float)Dp.constructor-impl((float)320.0f), (float)Dp.constructor-impl((float)460.0f)), (float)Dp.constructor-impl((float)28.0f), (Shape)((Shape)CardShape), (boolean)false, (long)kind.getColor-0d7_KjU(), (long)kind.getColor-0d7_KjU(), (int)4, null), (Shape)((Shape)CardShape)), (long)ColorKt.Color((long)4061599520L), null, (int)2, null), (float)Dp.constructor-impl((float)1.0f), (long)Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.12f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), (Shape)((Shape)CardShape));
            Composer $composer$iv = $composer;
            $this$cache$iv2 = Alignment.Companion.getTopStart();
            MeasurePolicy $dirty2 = measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy((Alignment)$this$cache$iv2, (boolean)false);
            Composer $composer$iv$iv = $composer$iv;
            int compositeKeyHash$iv$iv22 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv, (int)0));
            CompositionLocalMap localMap$iv$iv322 = $composer$iv$iv.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv, (Modifier)modifier$iv$iv3);
            Function0 function0 = ComposeUiNode.Companion.getConstructor();
            Composer $composer$iv$iv$iv = $composer$iv$iv;
            if (!($composer$iv$iv$iv.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer$iv$iv$iv.startReusableNode();
            if ($composer$iv$iv$iv.getInserting()) {
                void factory$iv$iv$iv2;
                $composer$iv$iv$iv.createNode((Function0)factory$iv$iv$iv2);
            } else {
                $composer$iv$iv$iv.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv22 = Updater.constructor-impl((Composer)$composer$iv$iv$iv);
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv22, (Object)measurePolicy$iv$iv3, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv22, (Object)localMap$iv$iv322, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv22, (Object)compositeKeyHash$iv$iv22, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv22, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv22, (Object)materialized$iv$iv, (Function2)ComposeUiNode.Companion.getSetModifier());
            Composer $composer$iv2 = $composer$iv$iv$iv;
            BoxScope $this$ToastCard_u24lambda_u244 = (BoxScope)BoxScopeInstance.INSTANCE;
            Modifier.Companion compositeKeyHash$iv$iv22 = Modifier.Companion;
            float f = Dp.constructor-impl((float)16.0f);
            float localMap$iv$iv322 = Dp.constructor-impl((float)22.0f);
            float $this$Layout_u24lambda_u240$iv$iv22 = Dp.constructor-impl((float)14.0f);
            float f2 = Dp.constructor-impl((float)18.0f);
            compositeKeyHash$iv$iv22 = PaddingKt.padding-qDBjuR0((Modifier)((Modifier)compositeKeyHash$iv$iv22), (float)f, (float)$this$Layout_u24lambda_u240$iv$iv22, (float)localMap$iv$iv322, (float)f2);
            Arrangement.Horizontal horizontal = (Arrangement.Horizontal)Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)14.0f));
            Alignment.Vertical localMap$iv$iv322 = Alignment.Companion.getCenterVertically();
            void $composer$iv3 = $composer4;
            measurePolicy$iv = RowKt.rowMeasurePolicy((Arrangement.Horizontal)horizontalArrangement$iv, (Alignment.Vertical)verticalAlignment$iv, (Composer)$composer$iv3, (int)54);
            void $composer$iv$iv2 = $composer$iv3;
            int compositeKeyHash$iv$iv32 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv2, (int)0));
            CompositionLocalMap localMap$iv$iv = $composer$iv$iv2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv2, (Modifier)modifier$iv$iv2);
            Function0 function02 = ComposeUiNode.Companion.getConstructor();
            void $composer$iv$iv$iv2 = $composer$iv$iv2;
            if (!($composer$iv$iv$iv2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer$iv$iv$iv2.startReusableNode();
            if ($composer$iv$iv$iv2.getInserting()) {
                void factory$iv$iv$iv3;
                $composer$iv$iv$iv2.createNode((Function0)factory$iv$iv$iv3);
            } else {
                $composer$iv$iv$iv2.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl((Composer)$composer$iv$iv$iv2);
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)measurePolicy$iv$iv2, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)localMap$iv$iv, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)compositeKeyHash$iv$iv32, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)materialized$iv$iv2, (Function2)ComposeUiNode.Companion.getSetModifier());
            void $composer$iv22 = $composer$iv$iv$iv2;
            RowScope $this$ToastCard_u24lambda_u244_u240 = (RowScope)RowScopeInstance.INSTANCE;
            Modifier modifier = SizeKt.size-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)42.0f));
            void compositeKeyHash$iv$iv32 = $composer3;
            boolean invalid$iv3 = $composer3.changedInstance((Object)pop);
            Object it$iv2 = $this$cache$iv.rememberedValue();
            if (invalid$iv3 || it$iv2 == Composer.Companion.getEmpty()) {
                modifier = invalid$iv3 = modifier;
                Function1 value$iv2 = arg_0 -> DesktopToastKt.ToastCard$lambda$4$0$0$0(pop, arg_0);
                $this$cache$iv.updateRememberedValue((Object)value$iv2);
                object = value$iv2;
            } else {
                object = it$iv2;
            }
            pop = (Function1)object;
            pop = BackgroundKt.background-bw27NRU$default((Modifier)ClipKt.clip((Modifier)GraphicsLayerModifierKt.graphicsLayer((Modifier)modifier, (Function1)pop), (Shape)((Shape)RoundedCornerShapeKt.getCircleShape())), (long)Color.copy-wmQWz5c$default((long)kind.getColor-0d7_KjU(), (float)0.2f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), null, (int)2, null);
            $this$cache$iv = Alignment.Companion.getCenter();
            void $composer$iv4 = $composer3;
            MeasurePolicy measurePolicy$iv2 = BoxKt.maybeCachedBoxMeasurePolicy((Alignment)contentAlignment$iv, (boolean)false);
            void value$iv2 = modifier$iv;
            Modifier $composer$iv$iv3 = $composer$iv4;
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv3, (int)0));
            CompositionLocalMap localMap$iv$iv2 = $composer$iv$iv3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv3, (Modifier)modifier$iv$iv);
            Function0 function03 = ComposeUiNode.Companion.getConstructor();
            Modifier $composer$iv$iv$iv3 = $composer$iv$iv3;
            if (!($composer$iv$iv$iv3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer$iv$iv$iv3.startReusableNode();
            if ($composer$iv$iv$iv3.getInserting()) {
                $composer$iv$iv$iv3.createNode(factory$iv$iv$iv);
            } else {
                $composer$iv$iv$iv3.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv3 = Updater.constructor-impl((Composer)$composer$iv$iv$iv3);
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv3, (Object)measurePolicy$iv$iv, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv3, (Object)localMap$iv$iv2, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv3, (Object)compositeKeyHash$iv$iv, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv3, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv3, (Object)materialized$iv$iv3, (Function2)ComposeUiNode.Companion.getSetModifier());
            Modifier $composer$iv5 = $composer$iv$iv$iv3;
            void var67_52 = $composer$iv5;
            BoxScope cfr_ignored_0 = (BoxScope)BoxScopeInstance.INSTANCE;
            Object object7 = kind.getIcon();
            long l = kind.getColor-0d7_KjU();
            Modifier modifier2 = SizeKt.size-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)22.0f));
            IconKt.Icon-ww6aTOc((ImageVector)object7, null, (Modifier)modifier2, (long)l, (Composer)$composer2, (int)432, (int)0);
            $composer$iv$iv$iv3.endNode();
            $composer$iv$iv3 = $this$ToastCard_u24lambda_u244_u240.weight((Modifier)Modifier.Companion, 1.0f, false);
            measurePolicy$iv$iv = (Arrangement.Vertical)Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)2.0f));
            $composer$iv = $composer3;
            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
            measurePolicy$iv2 = ColumnKt.columnMeasurePolicy((Arrangement.Vertical)verticalArrangement$iv, (Alignment.Horizontal)horizontalAlignment$iv, (Composer)$composer$iv, (int)6);
            horizontalAlignment$iv = modifier$iv;
            $composer$iv$iv3 = $composer$iv;
            compositeKeyHash$iv$iv42 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv3, (int)0));
            localMap$iv$iv2 = $composer$iv$iv3.getCurrentCompositionLocalMap();
            materialized$iv$iv3 = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv3, (Modifier)modifier$iv$iv);
            factory$iv$iv$iv = ComposeUiNode.Companion.getConstructor();
            $composer$iv$iv$iv3 = $composer$iv$iv3;
            if (!($composer$iv$iv$iv3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer$iv$iv$iv3.startReusableNode();
            if ($composer$iv$iv$iv3.getInserting()) {
                $composer$iv$iv$iv3.createNode(factory$iv$iv$iv);
            } else {
                $composer$iv$iv$iv3.useNode();
            }
            $this$Layout_u24lambda_u240$iv$iv3 = Updater.constructor-impl((Composer)$composer$iv$iv$iv3);
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv3, (Object)measurePolicy$iv$iv, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv3, (Object)localMap$iv$iv2, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv3, (Object)compositeKeyHash$iv$iv42, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv3, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv3, (Object)materialized$iv$iv3, (Function2)ComposeUiNode.Companion.getSetModifier());
            $composer2 = $composer$iv5 = $composer$iv$iv$iv3;
            ColumnScope cfr_ignored_1 = (ColumnScope)ColumnScopeInstance.INSTANCE;
            TextKt.Text-Nvy7gAk((String)content.getTitle(), null, (long)Color.Companion.getWhite-0d7_KjU(), null, (long)TextUnitKt.getSp((int)15), null, (FontWeight)FontWeight.Companion.getBold(), null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer2, (int)1597824, (int)0, (int)262058);
            object7 = content.getSubtitle();
            if (object7 == null) {
                $composer2.startReplaceGroup(1426129316);
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(1426129317);
                Object it = object7;
                TextKt.Text-Nvy7gAk((String)it, null, (long)Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.6f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), null, (long)TextUnitKt.getSp((int)12), null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer2, (int)24960, (int)0, (int)262122);
                $composer2.endReplaceGroup();
            }
            $composer$iv$iv$iv3.endNode();
            if (actionLabel != null) {
                Object object8;
                $composer3.startReplaceGroup(-933535192);
                object5 = actionLabel + "  \u21b5";
                long l2 = Color.Companion.getWhite-0d7_KjU();
                long l3 = TextUnitKt.getSp((int)13);
                $this$ToastCard_u24lambda_u244_u240 = FontWeight.Companion.getBold();
                Object object9 = BackgroundKt.background-bw27NRU$default((Modifier)ClipKt.clip((Modifier)((Modifier)Modifier.Companion), (Shape)((Shape)RoundedCornerShapeKt.RoundedCornerShape((int)50))), (long)Color.copy-wmQWz5c$default((long)kind.getColor-0d7_KjU(), (float)0.9f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), null, (int)2, null);
                $this$cache$iv = $composer3;
                Object it$iv3 = $this$cache$iv.rememberedValue();
                if (it$iv3 == Composer.Companion.getEmpty()) {
                    it$iv3 = object9;
                    object9 = it$iv3;
                    MutableInteractionSource value$iv3 = InteractionSourceKt.MutableInteractionSource();
                    $this$cache$iv.updateRememberedValue((Object)value$iv3);
                    object8 = value$iv3;
                } else {
                    object8 = it$iv3;
                }
                it$iv3 = (MutableInteractionSource)object8;
                $this$cache$iv = PaddingKt.padding-VpY3zN4((Modifier)ClickableKt.clickable-O2vRcR0$default((Modifier)object9, (MutableInteractionSource)it$iv3, null, (boolean)false, null, null, onAction, (int)28, null), (float)Dp.constructor-impl((float)16.0f), (float)Dp.constructor-impl((float)9.0f));
                TextKt.Text-Nvy7gAk((String)object5, (Modifier)$this$cache$iv, (long)l2, null, (long)l3, null, (FontWeight)$this$ToastCard_u24lambda_u244_u240, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer3, (int)1597824, (int)0, (int)262056);
                $composer3.endReplaceGroup();
            } else {
                $composer3.startReplaceGroup(-932978339);
                $composer3.endReplaceGroup();
            }
            $composer$iv$iv$iv2.endNode();
            $composer3 = BackgroundKt.background-bw27NRU$default((Modifier)SizeKt.height-3ABfNKs((Modifier)SizeKt.fillMaxWidth$default((Modifier)$this$ToastCard_u24lambda_u244.align((Modifier)Modifier.Companion, Alignment.Companion.getBottomStart()), (float)0.0f, (int)1, null), (float)Dp.constructor-impl((float)3.0f)), (long)Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.08f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), null, (int)2, null);
            $composer$iv3 = $composer4;
            $this$cache$iv = Alignment.Companion.getTopStart();
            measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy((Alignment)$this$cache$iv, (boolean)false);
            $composer$iv$iv2 = $composer$iv3;
            int compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv2, (int)0));
            localMap$iv$iv = $composer$iv$iv2.getCurrentCompositionLocalMap();
            materialized$iv$iv2 = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv2, (Modifier)modifier$iv$iv2);
            Function0 compositeKeyHash$iv$iv42 = ComposeUiNode.Companion.getConstructor();
            $composer$iv$iv$iv2 = $composer$iv$iv2;
            if (!($composer$iv$iv$iv2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer$iv$iv$iv2.startReusableNode();
            if ($composer$iv$iv$iv2.getInserting()) {
                void factory$iv$iv$iv4;
                $composer$iv$iv$iv2.createNode((Function0)factory$iv$iv$iv4);
            } else {
                $composer$iv$iv$iv2.useNode();
            }
            $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl((Composer)$composer$iv$iv$iv2);
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)measurePolicy$iv$iv2, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)localMap$iv$iv, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)compositeKeyHash$iv$iv4, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)materialized$iv$iv2, (Function2)ComposeUiNode.Companion.getSetModifier());
            $composer$iv22 = $composer$iv$iv$iv2;
            BoxScope cfr_ignored_2 = (BoxScope)BoxScopeInstance.INSTANCE;
            BoxKt.Box((Modifier)BackgroundKt.background-bw27NRU$default((Modifier)SizeKt.fillMaxWidth((Modifier)SizeKt.fillMaxHeight$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null), (float)((Number)remaining.getValue()).floatValue()), (long)kind.getColor-0d7_KjU(), null, (int)2, null), (Composer)$composer3, (int)0);
            $composer$iv$iv$iv2.endNode();
            $composer$iv$iv$iv.endNode();
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            $composer.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScope = $composer.endRestartGroup();
        if (scopeUpdateScope != null) {
            void var3_2;
            void var1_1;
            DesktopToastContent desktopToastContent;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> DesktopToastKt.ToastCard$lambda$5(desktopToastContent, (long)var1_1, (String)var3_2, onAction, $changed, arg_0, arg_1));
            return;
        }
    }

    private static final boolean DesktopToast$lambda$2(MutableState<Boolean> $visible$delegate) {
        State state2 = (State)$visible$delegate;
        return (Boolean)state2.getValue();
    }

    /*
     * WARNING - void declaration
     */
    private static final void DesktopToast$lambda$3(MutableState<Boolean> $visible$delegate, boolean bl) {
        void var1_2;
        MutableState<Boolean> mutableState;
        Boolean value$iv = bl;
        mutableState.setValue((Object)var1_2);
    }

    private static final DesktopToastContent DesktopToast$lambda$5(MutableState<DesktopToastContent> $content$delegate) {
        State state2 = (State)$content$delegate;
        return (DesktopToastContent)state2.getValue();
    }

    /*
     * WARNING - void declaration
     */
    private static final void DesktopToast$lambda$6(MutableState<DesktopToastContent> $content$delegate, DesktopToastContent desktopToastContent) {
        void var1_1;
        MutableState<DesktopToastContent> mutableState;
        mutableState.setValue((Object)var1_1);
    }

    private static final Unit DesktopToast$lambda$0$0() {
        return Unit.INSTANCE;
    }

    private static final int DesktopToast$lambda$8$0$0(int it) {
        return it / 2;
    }

    private static final int DesktopToast$lambda$8$1$0(int it) {
        return it / 3;
    }

    private static final Unit DesktopToast$lambda$8$2$0$1$0(Function0 $onAction, MutableState $visible$delegate) {
        Function0 function0;
        DesktopToastKt.DesktopToast$lambda$3((MutableState<Boolean>)$visible$delegate, false);
        function0.invoke();
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-623265627, startOffset=3609, endOffset=3849)
    private static final Unit DesktopToast$lambda$8$2(MutableState $content$delegate, long $durationMs2, String $actionLabel, Function0 $onAction, MutableState $visible$delegate, AnimatedVisibilityScope $this$AnimatedVisibility, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter((Object)$this$AnimatedVisibility, (String)"$this$AnimatedVisibility");
        if ($composer.shouldExecute(($changed & 0x11) != 16, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-623265627, (int)$changed, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.components.DesktopToast.<anonymous>.<anonymous> (DesktopToast.kt:88)");
            }
            if (($content$delegate = DesktopToastKt.DesktopToast$lambda$5((MutableState<DesktopToastContent>)$content$delegate)) == null) {
                $composer.startReplaceGroup(-562644115);
                $composer.endReplaceGroup();
            } else {
                Object object;
                MutableState mutableState;
                MutableState $this$cache$iv;
                void var3_5;
                $composer.startReplaceGroup(-562644114);
                MutableState it = $content$delegate;
                Function0 $durationMs2 = var3_5;
                long l = $durationMs2;
                Object object2 = it;
                boolean bl = it.getKind() == ToastKind.Download;
                Object object3 = object2;
                long l2 = l;
                String string2 = bl ? $durationMs2 : null;
                $durationMs2 = $onAction;
                it = $composer;
                boolean invalid$iv2 = $composer.changed((Object)$durationMs2);
                Object it$iv = $this$cache$iv.rememberedValue();
                if (invalid$iv2 || it$iv == Composer.Companion.getEmpty()) {
                    void var1_4;
                    void value$iv;
                    String string3 = string2;
                    l = l2;
                    it$iv = object3;
                    Function0 invalid$iv2 = () -> DesktopToastKt.DesktopToast$lambda$8$2$0$1$0($onAction, $visible$delegate);
                    object3 = it$iv;
                    l2 = l;
                    string2 = string3;
                    mutableState.updateRememberedValue((Object)value$iv);
                    object = var1_4;
                } else {
                    object = object2;
                }
                mutableState = (Function0)object;
                DesktopToastKt.ToastCard((DesktopToastContent)object3, l2, string2, (Function0<Unit>)mutableState, $composer, DesktopToastContent.$stable);
                $composer.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit DesktopToast$lambda$9(String $message, Function0 $onDismiss, Modifier $modifier, long $durationMs, String $actionLabel, Function0 $onAction, int $$changed, int $$default, Composer $composer, int $force) {
        void var3_3;
        void var2_2;
        void var1_1;
        DesktopToastKt.DesktopToast($message, (Function0<Unit>)var1_1, (Modifier)var2_2, (long)var3_3, $actionLabel, (Function0<Unit>)$onAction, $composer, RecomposeScopeImplKt.updateChangedFlags((int)($$changed | 1)), $$default);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit ToastCard$lambda$4$0$0$0(Animatable $pop, GraphicsLayerScope $this$graphicsLayer) {
        Animatable animatable;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)$this$graphicsLayer, (String)"$this$graphicsLayer");
        $this$graphicsLayer.setScaleX(((Number)$pop.getValue()).floatValue());
        var1_1.setScaleY(((Number)animatable.getValue()).floatValue());
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit ToastCard$lambda$5(DesktopToastContent $content, long $durationMs, String $actionLabel, Function0 $onAction, int $$changed, Composer $composer, int $force) {
        void var3_2;
        void var1_1;
        DesktopToastKt.ToastCard($content, (long)var1_1, (String)var3_2, (Function0<Unit>)$onAction, $composer, RecomposeScopeImplKt.updateChangedFlags((int)($$changed | 1)));
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    public static final /* synthetic */ void access$DesktopToast$lambda$3(MutableState $visible$delegate, boolean bl) {
        void var1_1;
        DesktopToastKt.DesktopToast$lambda$3((MutableState<Boolean>)$visible$delegate, (boolean)var1_1);
    }

    /*
     * WARNING - void declaration
     */
    public static final /* synthetic */ void access$DesktopToast$lambda$6(MutableState $content$delegate, DesktopToastContent desktopToastContent) {
        void var1_1;
        MutableState mutableState = $content$delegate;
        mutableState.setValue((Object)var1_1);
    }
}

