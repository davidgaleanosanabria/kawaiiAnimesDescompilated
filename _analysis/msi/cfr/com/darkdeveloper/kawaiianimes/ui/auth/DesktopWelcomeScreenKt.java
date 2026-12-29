/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.animation.SingleValueAnimationKt
 *  androidx.compose.animation.core.Animatable
 *  androidx.compose.animation.core.AnimatableKt
 *  androidx.compose.animation.core.AnimationSpec
 *  androidx.compose.animation.core.AnimationSpecKt
 *  androidx.compose.animation.core.AnimationVector1D
 *  androidx.compose.animation.core.Easing
 *  androidx.compose.animation.core.EasingKt
 *  androidx.compose.foundation.BackgroundKt
 *  androidx.compose.foundation.BorderKt
 *  androidx.compose.foundation.ClickableKt
 *  androidx.compose.foundation.HoverableKt
 *  androidx.compose.foundation.interaction.HoverInteractionKt
 *  androidx.compose.foundation.interaction.InteractionSource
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
 *  androidx.compose.foundation.layout.SpacerKt
 *  androidx.compose.foundation.shape.RoundedCornerShape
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
 *  androidx.compose.runtime.IntState
 *  androidx.compose.runtime.MutableIntState
 *  androidx.compose.runtime.RecomposeScopeImplKt
 *  androidx.compose.runtime.ScopeUpdateScope
 *  androidx.compose.runtime.SnapshotIntStateKt
 *  androidx.compose.runtime.State
 *  androidx.compose.runtime.Updater
 *  androidx.compose.runtime.internal.FunctionKeyMeta
 *  androidx.compose.ui.Alignment
 *  androidx.compose.ui.Alignment$Horizontal
 *  androidx.compose.ui.Alignment$Vertical
 *  androidx.compose.ui.ComposedModifierKt
 *  androidx.compose.ui.Modifier
 *  androidx.compose.ui.draw.ClipKt
 *  androidx.compose.ui.draw.DrawModifierKt
 *  androidx.compose.ui.draw.ShadowKt
 *  androidx.compose.ui.geometry.Offset
 *  androidx.compose.ui.graphics.Brush
 *  androidx.compose.ui.graphics.Brush$Companion
 *  androidx.compose.ui.graphics.Color
 *  androidx.compose.ui.graphics.ColorKt
 *  androidx.compose.ui.graphics.GraphicsLayerModifierKt
 *  androidx.compose.ui.graphics.GraphicsLayerScope
 *  androidx.compose.ui.graphics.Shape
 *  androidx.compose.ui.graphics.drawscope.DrawScope
 *  androidx.compose.ui.input.key.Key
 *  androidx.compose.ui.input.key.KeyEvent
 *  androidx.compose.ui.input.key.KeyEventType
 *  androidx.compose.ui.input.key.KeyEvent_desktopKt
 *  androidx.compose.ui.input.key.KeyInputModifierKt
 *  androidx.compose.ui.layout.MeasurePolicy
 *  androidx.compose.ui.node.ComposeUiNode
 *  androidx.compose.ui.text.font.FontWeight
 *  androidx.compose.ui.unit.Dp
 *  androidx.compose.ui.unit.TextUnitKt
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.Boxing
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlinx.coroutines.CoroutineScope
 */
package com.darkdeveloper.kawaiianimes.ui.auth;

import androidx.compose.animation.SingleValueAnimationKt;
import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.AnimatableKt;
import androidx.compose.animation.core.AnimationSpec;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.AnimationVector1D;
import androidx.compose.animation.core.Easing;
import androidx.compose.animation.core.EasingKt;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.HoverableKt;
import androidx.compose.foundation.interaction.HoverInteractionKt;
import androidx.compose.foundation.interaction.InteractionSource;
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
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.shape.RoundedCornerShape;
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
import androidx.compose.runtime.IntState;
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotIntStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.FunctionKeyMeta;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.draw.DrawModifierKt;
import androidx.compose.ui.draw.ShadowKt;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.GraphicsLayerModifierKt;
import androidx.compose.ui.graphics.GraphicsLayerScope;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.input.key.Key;
import androidx.compose.ui.input.key.KeyEvent;
import androidx.compose.ui.input.key.KeyEventType;
import androidx.compose.ui.input.key.KeyEvent_desktopKt;
import androidx.compose.ui.input.key.KeyInputModifierKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import com.darkdeveloper.kawaiianimes.ui.auth.AuthBrandPanelKt;
import com.darkdeveloper.kawaiianimes.ui.components.DesktopColors;
import com.darkdeveloper.kawaiianimes.ui.components.KeyboardFocusGuardKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

@Metadata(mv={2, 4, 0}, k=2, xi=48, d1={"\u0000H\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\u001a;\u0010\f\u001a\u00020\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\u000f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\r0\u000fH\u0001b\u0002\b\u0012b\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0015\u00a2\u0006\u0002\u0010\u0011\u001a[\u0010\u0016\u001a\u00020\r2\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001b2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\r0\u000f2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\r0\u000fH\u0003b\u0002\b\u0012b\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0015\u00a2\u0006\u0002\u0010\u001f\"\u0010\u0010\u0000\u001a\u00020\u0001X\u0082\u0004\u00a2\u0006\u0004\n\u0002\u0010\u0002\"\u0010\u0010\u0003\u001a\u00020\u0001X\u0082\u0004\u00a2\u0006\u0004\n\u0002\u0010\u0002\"\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000\"\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T\u00a2\u0006\u0002\n\u0000\"\u000e\u0010\b\u001a\u00020\tX\u0082T\u00a2\u0006\u0002\n\u0000\"\u000e\u0010\n\u001a\u00020\u0007X\u0082T\u00a2\u0006\u0002\n\u0000\"\u000e\u0010\u000b\u001a\u00020\u0007X\u0082T\u00a2\u0006\u0002\n\u0000\u00a8\u0006 \u00b2\u0006\n\u0010\u001c\u001a\u00020\u0007X\u008a\u008e\u0002\u00b2\u0006\n\u0010!\u001a\u00020\u001bX\u008a\u0084\u0002\u00b2\u0006\n\u0010\"\u001a\u00020\u0001X\u008a\u0084\u0002"}, d2={"PanelBase", "Landroidx/compose/ui/graphics/Color;", "J", "ButtonGlow", "ButtonShape", "Landroidx/compose/foundation/shape/RoundedCornerShape;", "ENTRANCE_MS", "", "ENTRANCE_RISE_PX", "", "LOGIN_INDEX", "REGISTER_INDEX", "DesktopWelcomeScreen", "", "onLogin", "Lkotlin/Function0;", "onRegister", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "WelcomeButton", "label", "", "caption", "primary", "", "focused", "onFocus", "onClick", "(Ljava/lang/String;Ljava/lang/String;ZZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "KawaiiAnimesKMP:composeApp", "hovered", "ring"})
@SourceDebugExtension(value={"SMAP\nDesktopWelcomeScreen.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DesktopWelcomeScreen.kt\ncom/darkdeveloper/kawaiianimes/ui/auth/DesktopWelcomeScreenKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 7 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 8 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 9 SnapshotIntState.kt\nandroidx/compose/runtime/SnapshotIntStateKt__SnapshotIntStateKt\n+ 10 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 11 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 12 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 13 Size.kt\nandroidx/compose/ui/geometry/Size\n+ 14 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,179:1\n1047#2,6:180\n1047#2,6:186\n1047#2,6:192\n1047#2,6:198\n1047#2,6:236\n1047#2,6:274\n1047#2,6:313\n1047#2,6:320\n1047#2,6:338\n1047#2,6:344\n1047#2,6:352\n99#3:204\n96#3,9:205\n106#3:337\n81#4,6:214\n88#4,6:229\n81#4,6:251\n88#4,6:266\n81#4,6:290\n88#4,6:305\n96#4:328\n96#4:332\n96#4:336\n81#4,6:369\n88#4,6:384\n96#4:393\n402#5,9:220\n411#5:235\n402#5,9:257\n411#5:272\n402#5,9:296\n411#5:311\n412#5,2:326\n412#5,2:330\n412#5,2:334\n402#5,9:375\n411#5,3:390\n70#6:242\n68#6,8:243\n77#6:333\n142#7:273\n142#7:280\n142#7:312\n142#7:319\n142#7:350\n142#7:351\n142#7:358\n142#7:359\n142#7:407\n142#7:408\n87#8:281\n85#8,8:282\n94#8:329\n87#8:360\n85#8,8:361\n94#8:394\n78#9:395\n111#9,2:396\n85#10:398\n85#10:399\n30#11:400\n53#12,3:401\n70#12:405\n61#13:404\n23#14:406\n*S KotlinDebug\n*F\n+ 1 DesktopWelcomeScreen.kt\ncom/darkdeveloper/kawaiianimes/ui/auth/DesktopWelcomeScreenKt\n*L\n63#1:180,6\n64#1:186,6\n65#1:192,6\n71#1:198,6\n108#1:236,6\n114#1:274,6\n132#1:313,6\n141#1:320,6\n151#1:338,6\n153#1:344,6\n171#1:352,6\n67#1:204\n67#1:205,9\n67#1:337\n67#1:214,6\n67#1:229,6\n104#1:251,6\n104#1:266,6\n111#1:290,6\n111#1:305,6\n111#1:328\n104#1:332\n67#1:336\n165#1:369,6\n165#1:384,6\n165#1:393\n67#1:220,9\n67#1:235\n104#1:257,9\n104#1:272\n111#1:296,9\n111#1:311\n111#1:326,2\n104#1:330,2\n67#1:334,2\n165#1:375,9\n165#1:390,3\n104#1:242\n104#1:243,8\n104#1:333\n113#1:273\n118#1:280\n126#1:312\n135#1:319\n157#1:350\n169#1:351\n172#1:358\n173#1:359\n108#1:407\n55#1:408\n111#1:281\n111#1:282,8\n111#1:329\n165#1:360\n165#1:361,8\n165#1:394\n63#1:395\n63#1:396,2\n152#1:398\n154#1:399\n108#1:400\n108#1:401,3\n108#1:405\n108#1:404\n108#1:406\n*E\n"})
public final class DesktopWelcomeScreenKt {
    private static final long PanelBase = ColorKt.Color((long)4279111187L);
    private static final long ButtonGlow = ColorKt.Color((long)0xFFFF6F60L);
    private static final RoundedCornerShape ButtonShape = RoundedCornerShapeKt.RoundedCornerShape-0680j_4((float)Dp.constructor-impl((float)18.0f));
    private static final int ENTRANCE_MS = 480;
    private static final float ENTRANCE_RISE_PX = 24.0f;
    private static final int LOGIN_INDEX = 0;
    private static final int REGISTER_INDEX = 1;

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-1679095638, startOffset=2715, endOffset=6151)
    public static final void DesktopWelcomeScreen(Function0<Unit> onLogin, Function0<Unit> onRegister, Composer $composer, int $changed) {
        void var2_2;
        Intrinsics.checkNotNullParameter(onLogin, (String)"onLogin");
        Intrinsics.checkNotNullParameter(onRegister, (String)"onRegister");
        $composer = $composer.startRestartGroup(-1679095638);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer.changedInstance(onLogin) ? 4 : 2;
        }
        if (($changed & 0x30) == 0) {
            $dirty |= $composer.changedInstance(onRegister) ? 32 : 16;
        }
        if ($composer.shouldExecute(($dirty & 0x13) != 18, $dirty & 1)) {
            Object object;
            Object object2;
            Function0 value$iv;
            Function0 function0;
            String string2;
            String string3;
            boolean bl;
            void $composer2;
            void modifier$iv$iv;
            void verticalArrangement$iv;
            Object object3;
            Function1 value$iv2;
            Arrangement.Vertical $this$cache$iv;
            void $composer3;
            void measurePolicy$iv$iv;
            void factory$iv$iv$iv;
            void modifier$iv$iv2;
            void modifier$iv;
            void contentAlignment$iv;
            Function1 function1;
            void $composer4;
            void measurePolicy$iv$iv2;
            void modifier$iv$iv3;
            Function2 function2;
            Function2 function22;
            Function2 value$iv3;
            Unit unit;
            Object object4;
            MutableIntState mutableIntState;
            Object object5;
            Composer $this$cache$iv2;
            Object it$iv;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-1679095638, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.auth.DesktopWelcomeScreen (DesktopWelcomeScreen.kt:61)");
            }
            if ((it$iv = ($this$cache$iv2 = $composer).rememberedValue()) == Composer.Companion.getEmpty()) {
                MutableIntState value$iv4 = SnapshotIntStateKt.mutableIntStateOf((int)0);
                $this$cache$iv2.updateRememberedValue((Object)value$iv4);
                object5 = value$iv4;
            } else {
                object5 = it$iv;
            }
            MutableIntState focused$delegate = mutableIntState = (MutableIntState)object5;
            Composer $this$cache$iv3 = $composer;
            Object it$iv2 = $this$cache$iv3.rememberedValue();
            if (it$iv2 == Composer.Companion.getEmpty()) {
                Animatable value$iv5 = AnimatableKt.Animatable$default((float)0.0f, (float)0.0f, (int)2, null);
                $this$cache$iv3.updateRememberedValue((Object)value$iv5);
                object4 = value$iv5;
            } else {
                object4 = it$iv2;
            }
            it$iv2 = (Animatable)object4;
            Animatable entrance = it$iv2;
            Unit unit2 = Unit.INSTANCE;
            $this$cache$iv3 = $composer;
            boolean invalid$iv = $composer.changedInstance((Object)entrance);
            it$iv2 = $this$cache$iv3.rememberedValue();
            if (invalid$iv || it$iv2 == Composer.Companion.getEmpty()) {
                unit2 = unit = unit2;
                value$iv3 = (Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>((Animatable<Float, AnimationVector1D>)entrance, null){
                    private int label;
                    private /* synthetic */ Animatable<Float, AnimationVector1D> $entrance;
                    {
                        void var2_2;
                        void var1_1;
                        this.$entrance = var1_1;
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
                                if (Animatable.animateTo$default(this.$entrance, (Object)Boxing.boxFloat((float)1.0f), (AnimationSpec)((AnimationSpec)AnimationSpecKt.tween$default((int)480, (int)0, (Easing)EasingKt.getFastOutSlowInEasing(), (int)2, null)), null, null, (Continuation)((Continuation)this), (int)12, null) != object) return Unit.INSTANCE;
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
                $this$cache$iv3.updateRememberedValue((Object)value$iv3);
                function22 = value$iv3;
            } else {
                function22 = value$iv3;
            }
            value$iv3 = function22;
            EffectsKt.LaunchedEffect((Object)unit2, (Function2)value$iv3, (Composer)$composer, (int)6);
            Modifier modifier = BackgroundKt.background-bw27NRU$default((Modifier)SizeKt.fillMaxSize$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null), (long)PanelBase, null, (int)2, null);
            $this$cache$iv3 = $composer;
            invalid$iv = ($dirty & 0xE) == 4 | ($dirty & 0x70) == 32;
            it$iv2 = $this$cache$iv3.rememberedValue();
            if (invalid$iv || it$iv2 == Composer.Companion.getEmpty()) {
                unit = modifier;
                modifier = unit;
                value$iv3 = (Function1)new Function1<KeyEvent, Boolean>(onLogin, onRegister, focused$delegate){
                    private /* synthetic */ Function0<Unit> $onLogin;
                    private /* synthetic */ Function0<Unit> $onRegister;
                    private /* synthetic */ MutableIntState $focused$delegate;
                    {
                        void var3_3;
                        void var2_2;
                        void var1_1;
                        this.$onLogin = var1_1;
                        this.$onRegister = var2_2;
                        this.$focused$delegate = var3_3;
                    }

                    /*
                     * WARNING - void declaration
                     */
                    private Boolean invoke-ZmokQxo(Object event) {
                        boolean bl;
                        void var1_1;
                        Intrinsics.checkNotNullParameter((Object)event, (String)"event");
                        if (!KeyEventType.equals-impl0((int)KeyEvent_desktopKt.getType-ZmokQxo((Object)event), (int)KeyEventType.Companion.getKeyDown-CS__XNY())) {
                            return Boolean.FALSE;
                        }
                        long l = KeyEvent_desktopKt.getKey-ZmokQxo((Object)var1_1);
                        if (Key.equals-impl0((long)l, (long)Key.Companion.getDirectionUp-EK5gGoQ())) {
                            DesktopWelcomeScreenKt.access$DesktopWelcomeScreen$lambda$2(this.$focused$delegate, 0);
                            bl = true;
                        } else if (Key.equals-impl0((long)l, (long)Key.Companion.getDirectionDown-EK5gGoQ())) {
                            DesktopWelcomeScreenKt.access$DesktopWelcomeScreen$lambda$2(this.$focused$delegate, 1);
                            bl = true;
                        } else if (Key.equals-impl0((long)l, (long)Key.Companion.getTab-EK5gGoQ())) {
                            DesktopWelcomeScreenKt.access$DesktopWelcomeScreen$lambda$2(this.$focused$delegate, DesktopWelcomeScreenKt.access$DesktopWelcomeScreen$lambda$1(this.$focused$delegate) == 0 ? 1 : 0);
                            bl = true;
                        } else if (Key.equals-impl0((long)l, (long)Key.Companion.getEnter-EK5gGoQ()) || Key.equals-impl0((long)l, (long)Key.Companion.getNumPadEnter-EK5gGoQ()) || Key.equals-impl0((long)l, (long)Key.Companion.getSpacebar-EK5gGoQ())) {
                            if (DesktopWelcomeScreenKt.access$DesktopWelcomeScreen$lambda$1(this.$focused$delegate) == 0) {
                                this.$onLogin.invoke();
                            } else {
                                this.$onRegister.invoke();
                            }
                            bl = true;
                        } else if (Key.equals-impl0((long)l, (long)Key.Companion.getL-EK5gGoQ())) {
                            this.$onLogin.invoke();
                            bl = true;
                        } else if (Key.equals-impl0((long)l, (long)Key.Companion.getC-EK5gGoQ())) {
                            this.$onRegister.invoke();
                            bl = true;
                        } else {
                            bl = false;
                        }
                        return bl;
                    }
                };
                $this$cache$iv3.updateRememberedValue((Object)value$iv3);
                function2 = value$iv3;
            } else {
                function2 = value$iv3;
            }
            value$iv3 = (Function1)function2;
            value$iv3 = KeyboardFocusGuardKt.keyboardFocusGuard(KeyInputModifierKt.onKeyEvent((Modifier)modifier, (Function1)value$iv3), null, false, $composer, 0, 3);
            Composer $composer$iv = $composer;
            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
            Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getTop();
            MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy((Arrangement.Horizontal)horizontalArrangement$iv, (Alignment.Vertical)verticalAlignment$iv, (Composer)$composer$iv, (int)0);
            horizontalArrangement$iv = measurePolicy$iv;
            Composer $composer$iv$iv = $composer$iv;
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv, (int)0));
            CompositionLocalMap localMap$iv$iv = $composer$iv$iv.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv, (Modifier)modifier$iv$iv3);
            Function0 function02 = ComposeUiNode.Companion.getConstructor();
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
            Composer $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl((Composer)$composer$iv$iv$iv);
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)measurePolicy$iv$iv2, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)localMap$iv$iv, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)compositeKeyHash$iv$iv, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)materialized$iv$iv, (Function2)ComposeUiNode.Companion.getSetModifier());
            Composer $composer$iv2 = $composer$iv$iv$iv;
            RowScope $this$DesktopWelcomeScreen_u24lambda_u246 = (RowScope)RowScopeInstance.INSTANCE;
            AuthBrandPanelKt.AuthBrandPanel(SizeKt.fillMaxHeight$default((Modifier)RowScope.weight$default((RowScope)$this$DesktopWelcomeScreen_u24lambda_u246, (Modifier)((Modifier)Modifier.Companion), (float)1.1f, (boolean)false, (int)2, null), (float)0.0f, (int)1, null), (Composer)$composer4, 0, 0);
            Object object6 = SizeKt.fillMaxHeight$default((Modifier)RowScope.weight$default((RowScope)$this$DesktopWelcomeScreen_u24lambda_u246, (Modifier)((Modifier)Modifier.Companion), (float)0.9f, (boolean)false, (int)2, null), (float)0.0f, (int)1, null);
            $this$cache$iv3 = $composer4;
            Object it$iv3 = $this$cache$iv3.rememberedValue();
            if (it$iv3 == Composer.Companion.getEmpty()) {
                it$iv3 = object6;
                object6 = it$iv3;
                value$iv = DesktopWelcomeScreenKt::DesktopWelcomeScreen$lambda$6$0$0;
                $this$cache$iv3.updateRememberedValue((Object)value$iv);
                function1 = value$iv;
            } else {
                function1 = value$iv;
            }
            localMap$iv$iv = function1;
            localMap$iv$iv = DrawModifierKt.drawBehind((Modifier)object6, (Function1)localMap$iv$iv);
            $this$cache$iv3 = Alignment.Companion.getCenter();
            $composer$iv2 = $composer4;
            MeasurePolicy measurePolicy$iv2 = BoxKt.maybeCachedBoxMeasurePolicy((Alignment)contentAlignment$iv, (boolean)false);
            contentAlignment$iv = modifier$iv;
            Composer $composer$iv$iv2 = $composer$iv2;
            int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv2, (int)0));
            CompositionLocalMap localMap$iv$iv2 = $composer$iv$iv2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv2, (Modifier)modifier$iv$iv2);
            Function0 function03 = ComposeUiNode.Companion.getConstructor();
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
            Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl((Composer)$composer$iv$iv$iv2);
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)measurePolicy$iv$iv, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)localMap$iv$iv2, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)compositeKeyHash$iv$iv2, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)materialized$iv$iv2, (Function2)ComposeUiNode.Companion.getSetModifier());
            Composer $composer$iv3 = $composer$iv$iv$iv2;
            BoxScope cfr_ignored_0 = (BoxScope)BoxScopeInstance.INSTANCE;
            Modifier modifier2 = SizeKt.width-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)400.0f));
            measurePolicy$iv$iv = $composer3;
            boolean invalid$iv2 = $composer3.changedInstance((Object)entrance);
            Object it$iv4 = $this$cache$iv.rememberedValue();
            if (invalid$iv2 || it$iv4 == Composer.Companion.getEmpty()) {
                modifier2 = invalid$iv2 = modifier2;
                value$iv2 = arg_0 -> DesktopWelcomeScreenKt.DesktopWelcomeScreen$lambda$6$1$0$0(entrance, arg_0);
                $this$cache$iv.updateRememberedValue((Object)value$iv2);
                object3 = value$iv2;
            } else {
                object3 = it$iv4;
            }
            value$iv2 = (Function1)object3;
            value$iv2 = GraphicsLayerModifierKt.graphicsLayer((Modifier)modifier2, (Function1)value$iv2);
            $this$cache$iv = (Arrangement.Vertical)Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)8.0f));
            $composer$iv3 = $composer3;
            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
            measurePolicy$iv2 = ColumnKt.columnMeasurePolicy((Arrangement.Vertical)verticalArrangement$iv, (Alignment.Horizontal)horizontalAlignment$iv, (Composer)$composer$iv3, (int)6);
            Composer $composer$iv$iv3 = $composer$iv3;
            compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv3, (int)0));
            localMap$iv$iv2 = $composer$iv$iv3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv3, (Modifier)modifier$iv$iv);
            $this$Layout_u24lambda_u240$iv$iv2 = ComposeUiNode.Companion.getConstructor();
            Composer $composer$iv$iv$iv3 = $composer$iv$iv3;
            if (!($composer$iv$iv$iv3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer$iv$iv$iv3.startReusableNode();
            if ($composer$iv$iv$iv3.getInserting()) {
                $composer$iv$iv$iv3.createNode((Function0)factory$iv$iv$iv);
            } else {
                $composer$iv$iv$iv3.useNode();
            }
            $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl((Composer)$composer$iv$iv$iv3);
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)measurePolicy$iv$iv, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)localMap$iv$iv2, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)compositeKeyHash$iv$iv, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)materialized$iv$iv3, (Function2)ComposeUiNode.Companion.getSetModifier());
            Composer $composer$iv4 = $composer$iv$iv$iv3;
            ColumnScope cfr_ignored_1 = (ColumnScope)ColumnScopeInstance.INSTANCE;
            TextKt.Text-Nvy7gAk((String)"Empecemos", null, (long)Color.Companion.getWhite-0d7_KjU(), null, (long)TextUnitKt.getSp((int)34), null, (FontWeight)FontWeight.Companion.getBlack(), null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer2, (int)0x186186, (int)0, (int)262058);
            TextKt.Text-Nvy7gAk((String)"Entra o crea tu cuenta para guardar favoritos, retomar donde lo dejaste y sincronizar tus listas.", null, (long)Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.58f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), null, (long)TextUnitKt.getSp((int)14), null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer2, (int)24966, (int)0, (int)262122);
            SpacerKt.Spacer((Modifier)SizeKt.height-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)20.0f)), (Composer)$composer2, (int)6);
            String string4 = "Iniciar sesi\u00f3n";
            String string5 = "Ya tengo una cuenta";
            boolean bl2 = true;
            boolean bl3 = DesktopWelcomeScreenKt.DesktopWelcomeScreen$lambda$1(focused$delegate) == 0;
            $this$cache$iv = $composer2;
            Object it$iv5 = $this$cache$iv.rememberedValue();
            if (it$iv5 == Composer.Companion.getEmpty()) {
                bl = bl3;
                string3 = string5;
                string2 = string4;
                function0 = () -> DesktopWelcomeScreenKt.DesktopWelcomeScreen$lambda$6$1$1$0$0(focused$delegate);
                string4 = string2;
                string5 = string3;
                bl2 = true;
                bl3 = bl;
                value$iv = function0;
                $this$cache$iv.updateRememberedValue((Object)value$iv);
                object2 = value$iv;
            } else {
                object2 = it$iv5;
            }
            $this$cache$iv = (Function0)object2;
            DesktopWelcomeScreenKt.WelcomeButton(string4, string5, bl2, bl3, (Function0<Unit>)$this$cache$iv, onLogin, (Composer)$composer2, 0x61B6 | 0x70000 & $dirty << 15);
            SpacerKt.Spacer((Modifier)SizeKt.height-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)4.0f)), (Composer)$composer2, (int)6);
            String string6 = "Crear cuenta";
            String string7 = "Es gratis y toma un minuto";
            boolean bl4 = false;
            boolean bl5 = DesktopWelcomeScreenKt.DesktopWelcomeScreen$lambda$1(focused$delegate) == 1;
            $this$cache$iv = $composer2;
            it$iv5 = $this$cache$iv.rememberedValue();
            if (it$iv5 == Composer.Companion.getEmpty()) {
                bl = bl5;
                string3 = string7;
                string2 = string6;
                function0 = () -> DesktopWelcomeScreenKt.DesktopWelcomeScreen$lambda$6$1$1$1$0(focused$delegate);
                string6 = string2;
                string7 = string3;
                bl4 = false;
                bl5 = bl;
                value$iv = function0;
                $this$cache$iv.updateRememberedValue((Object)value$iv);
                object = value$iv;
            } else {
                object = it$iv5;
            }
            Function0 function04 = (Function0)object;
            DesktopWelcomeScreenKt.WelcomeButton(string6, string7, bl4, bl5, (Function0<Unit>)function04, onRegister, (Composer)$composer2, 0x61B6 | 0x70000 & $dirty << 12);
            $composer$iv$iv$iv3.endNode();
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
            scopeUpdateScope.updateScope((arg_0, arg_1) -> DesktopWelcomeScreenKt.DesktopWelcomeScreen$lambda$7(function0, (Function0)var1_1, (int)var3_3, arg_0, arg_1));
            return;
        }
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-2081645076, startOffset=6173, endOffset=7685)
    private static final void WelcomeButton(String label, String caption, boolean primary, boolean focused, Function0<Unit> onFocus, Function0<Unit> onClick, Composer $composer, int $changed) {
        $composer = $composer.startRestartGroup(-2081645076);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer.changed((Object)label) ? 4 : 2;
        }
        if (($changed & 0x30) == 0) {
            $dirty |= $composer.changed((Object)caption) ? 32 : 16;
        }
        if (($changed & 0x180) == 0) {
            $dirty |= $composer.changed(primary) ? 256 : 128;
        }
        if (($changed & 0xC00) == 0) {
            $dirty |= $composer.changed(focused) ? 2048 : 1024;
        }
        if (($changed & 0x6000) == 0) {
            $dirty |= $composer.changedInstance(onFocus) ? 16384 : 8192;
        }
        if (($changed & 0x30000) == 0) {
            $dirty |= $composer.changedInstance(onClick) ? 131072 : 65536;
        }
        if ($composer.shouldExecute(($dirty & 0x12493) != 74898, $dirty & 1)) {
            void $composer2;
            void measurePolicy$iv$iv;
            void modifier$iv$iv;
            void modifier$iv;
            void verticalArrangement$iv;
            Function2 function2;
            Modifier modifier;
            Object object;
            Function2 value$iv;
            void $this$cache$iv;
            Object object2;
            MutableInteractionSource value$iv2;
            Composer $this$cache$iv2;
            Object it$iv;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-2081645076, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.auth.WelcomeButton (DesktopWelcomeScreen.kt:149)");
            }
            if ((it$iv = ($this$cache$iv2 = $composer).rememberedValue()) == Composer.Companion.getEmpty()) {
                value$iv2 = InteractionSourceKt.MutableInteractionSource();
                $this$cache$iv2.updateRememberedValue((Object)value$iv2);
                object2 = value$iv2;
            } else {
                object2 = it$iv;
            }
            $this$cache$iv2 = (MutableInteractionSource)object2;
            MutableInteractionSource source = $this$cache$iv2;
            State hovered$delegate = HoverInteractionKt.collectIsHoveredAsState((InteractionSource)((InteractionSource)$this$cache$iv2), (Composer)$composer, (int)6);
            Boolean bl = DesktopWelcomeScreenKt.WelcomeButton$lambda$1((State<Boolean>)hovered$delegate);
            value$iv2 = $composer;
            boolean invalid$iv2 = $composer.changed((Object)hovered$delegate) | ($dirty & 0xE000) == 16384;
            Object it$iv2 = $this$cache$iv.rememberedValue();
            if (invalid$iv2 || it$iv2 == Composer.Companion.getEmpty()) {
                bl = invalid$iv2 = bl;
                value$iv = (Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(onFocus, (State<Boolean>)hovered$delegate, null){
                    private int label;
                    private /* synthetic */ Function0<Unit> $onFocus;
                    private /* synthetic */ State<Boolean> $hovered$delegate;
                    {
                        void var3_3;
                        void var2_2;
                        void var1_1;
                        this.$onFocus = var1_1;
                        this.$hovered$delegate = var2_2;
                        super(2, (Continuation)var3_3);
                    }

                    /*
                     * WARNING - void declaration
                     */
                    public final Object invokeSuspend(Object $result) {
                        void var1_1;
                        IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        ResultKt.throwOnFailure((Object)var1_1);
                        if (DesktopWelcomeScreenKt.access$WelcomeButton$lambda$1(this.$hovered$delegate)) {
                            this.$onFocus.invoke();
                        }
                        return Unit.INSTANCE;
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
                object = it$iv2;
            }
            value$iv = (Function2)object;
            EffectsKt.LaunchedEffect((Object)bl, (Function2)value$iv, (Composer)$composer, (int)0);
            State ring$delegate = SingleValueAnimationKt.animateColorAsState-euL9pac((long)(focused ? Color.Companion.getWhite-0d7_KjU() : Color.Companion.getTransparent-0d7_KjU()), (AnimationSpec)((AnimationSpec)AnimationSpecKt.tween$default((int)150, (int)0, null, (int)6, null)), (String)"welcomeRing", null, (Composer)$composer, (int)432, (int)8);
            if (primary) {
                Object[] objectArray = new Color[2];
                Object[] invalid$iv2 = objectArray;
                objectArray[0] = Color.box-impl((long)DesktopColors.INSTANCE.getBrand-0d7_KjU());
                invalid$iv2[1] = Color.box-impl((long)ButtonGlow);
                modifier = BackgroundKt.background$default((Modifier)ClipKt.clip((Modifier)ShadowKt.shadow-s4CzXII$default((Modifier)((Modifier)Modifier.Companion), (float)(focused ? Dp.constructor-impl((float)26.0f) : Dp.constructor-impl((float)14.0f)), (Shape)((Shape)ButtonShape), (boolean)false, (long)DesktopColors.INSTANCE.getBrand-0d7_KjU(), (long)DesktopColors.INSTANCE.getBrand-0d7_KjU(), (int)4, null), (Shape)((Shape)ButtonShape)), (Brush)Brush.Companion.horizontalGradient-8A-3gB4$default((Brush.Companion)Brush.Companion, (List)CollectionsKt.listOf((Object[])invalid$iv2), (float)0.0f, (float)0.0f, (int)0, (int)14, null), null, (float)0.0f, (int)6, null);
            } else {
                modifier = BackgroundKt.background-bw27NRU$default((Modifier)ClipKt.clip((Modifier)((Modifier)Modifier.Companion), (Shape)((Shape)ButtonShape)), (long)Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)(focused ? 0.12f : 0.07f), (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), null, (int)2, null);
            }
            Modifier background = modifier;
            Modifier modifier2 = HoverableKt.hoverable$default((Modifier)BorderKt.border-xT4_qwU((Modifier)SizeKt.fillMaxWidth$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null).then(background), (float)Dp.constructor-impl((float)2.0f), (long)DesktopWelcomeScreenKt.WelcomeButton$lambda$3((State<Color>)ring$delegate), (Shape)((Shape)ButtonShape)), (MutableInteractionSource)source, (boolean)false, (int)2, null);
            Composer $this$cache$iv3 = $composer;
            Object it$iv3 = $this$cache$iv3.rememberedValue();
            if (it$iv3 == Composer.Companion.getEmpty()) {
                Modifier invalid$iv2;
                modifier2 = invalid$iv2 = modifier2;
                value$iv = InteractionSourceKt.MutableInteractionSource();
                $this$cache$iv3.updateRememberedValue((Object)value$iv);
                function2 = value$iv;
            } else {
                function2 = value$iv;
            }
            MutableInteractionSource invalid$iv2 = (MutableInteractionSource)function2;
            invalid$iv2 = PaddingKt.padding-VpY3zN4((Modifier)ClickableKt.clickable-O2vRcR0$default((Modifier)modifier2, (MutableInteractionSource)invalid$iv2, null, (boolean)false, null, null, onClick, (int)28, null), (float)Dp.constructor-impl((float)24.0f), (float)Dp.constructor-impl((float)16.0f));
            $this$cache$iv3 = (Arrangement.Vertical)Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)2.0f));
            Composer $composer$iv = $composer;
            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy((Arrangement.Vertical)verticalArrangement$iv, (Alignment.Horizontal)horizontalAlignment$iv, (Composer)$composer$iv, (int)6);
            verticalArrangement$iv = modifier$iv;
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
            ColumnScope cfr_ignored_0 = (ColumnScope)ColumnScopeInstance.INSTANCE;
            TextKt.Text-Nvy7gAk((String)label, null, (long)Color.Companion.getWhite-0d7_KjU(), null, (long)TextUnitKt.getSp((int)17), null, (FontWeight)FontWeight.Companion.getBold(), null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer2, (int)(0x186180 | 0xE & $dirty), (int)0, (int)262058);
            TextKt.Text-Nvy7gAk((String)caption, null, (long)Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)(primary ? 0.82f : 0.55f), (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), null, (long)TextUnitKt.getSp((int)12), null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer2, (int)(0x6000 | 0xE & $dirty >> 3), (int)0, (int)262122);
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
            String string2;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> DesktopWelcomeScreenKt.WelcomeButton$lambda$6(string2, (String)var1_1, (boolean)var2_2, (boolean)var3_3, onFocus, onClick, $changed, arg_0, arg_1));
            return;
        }
    }

    private static final int DesktopWelcomeScreen$lambda$1(MutableIntState $focused$delegate) {
        MutableIntState mutableIntState = (IntState)$focused$delegate;
        return mutableIntState.getIntValue();
    }

    /*
     * WARNING - void declaration
     */
    private static final void DesktopWelcomeScreen$lambda$2(MutableIntState $focused$delegate, int n) {
        void var1_1;
        MutableIntState mutableIntState;
        mutableIntState.setIntValue((int)var1_1);
    }

    private static final boolean WelcomeButton$lambda$1(State<Boolean> $hovered$delegate) {
        State<Boolean> state2 = $hovered$delegate;
        return (Boolean)state2.getValue();
    }

    private static final long WelcomeButton$lambda$3(State<Color> $ring$delegate) {
        State<Color> state2 = $ring$delegate;
        return ((Color)state2.getValue()).unbox-impl();
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit DesktopWelcomeScreen$lambda$6$0$0(DrawScope $this$drawBehind) {
        DrawScope drawScope;
        void var3_6;
        float f;
        long l;
        Intrinsics.checkNotNullParameter((Object)$this$drawBehind, (String)"$this$drawBehind");
        long v1$iv$iv = Float.floatToRawIntBits(0.0f);
        long v2$iv$iv = Float.floatToRawIntBits(0.0f);
        long l2 = Offset.constructor-impl((long)(v1$iv$iv << 32 | v2$iv$iv & 0xFFFFFFFFL));
        long l3 = l = $this$drawBehind.getSize-NH-jbRc();
        int n = (int)l;
        float val2$iv$iv = f = Float.intBitsToFloat(n);
        v1$iv$iv = Float.floatToRawIntBits(0.0f);
        v2$iv$iv = Float.floatToRawIntBits((float)var3_6);
        DrawScope.drawLine-NGM6Ib0$default((DrawScope)$this$drawBehind, (long)Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.06f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), (long)l2, (long)Offset.constructor-impl((long)(v1$iv$iv << 32 | v2$iv$iv & 0xFFFFFFFFL)), (float)drawScope.toPx-0680j_4(Dp.constructor-impl((float)1.0f)), (int)0, null, (float)0.0f, null, (int)0, (int)496, null);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit DesktopWelcomeScreen$lambda$6$1$0$0(Animatable $entrance, GraphicsLayerScope $this$graphicsLayer) {
        Animatable animatable;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)$this$graphicsLayer, (String)"$this$graphicsLayer");
        $this$graphicsLayer.setAlpha(((Number)$entrance.getValue()).floatValue());
        var1_1.setTranslationY((1.0f - ((Number)animatable.getValue()).floatValue()) * 24.0f);
        return Unit.INSTANCE;
    }

    private static final Unit DesktopWelcomeScreen$lambda$6$1$1$0$0(MutableIntState $focused$delegate) {
        DesktopWelcomeScreenKt.DesktopWelcomeScreen$lambda$2($focused$delegate, 0);
        return Unit.INSTANCE;
    }

    private static final Unit DesktopWelcomeScreen$lambda$6$1$1$1$0(MutableIntState $focused$delegate) {
        DesktopWelcomeScreenKt.DesktopWelcomeScreen$lambda$2($focused$delegate, 1);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit DesktopWelcomeScreen$lambda$7(Function0 $onLogin, Function0 $onRegister, int $$changed, Composer $composer, int $force) {
        void var2_2;
        void var3_3;
        void var1_1;
        DesktopWelcomeScreenKt.DesktopWelcomeScreen((Function0<Unit>)$onLogin, (Function0<Unit>)var1_1, (Composer)var3_3, RecomposeScopeImplKt.updateChangedFlags((int)(var2_2 | 1)));
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit WelcomeButton$lambda$6(String $label, String $caption, boolean $primary, boolean $focused, Function0 $onFocus, Function0 $onClick, int $$changed, Composer $composer, int $force) {
        void var3_3;
        void var2_2;
        void var1_1;
        DesktopWelcomeScreenKt.WelcomeButton($label, (String)var1_1, (boolean)var2_2, (boolean)var3_3, (Function0<Unit>)$onFocus, (Function0<Unit>)$onClick, $composer, RecomposeScopeImplKt.updateChangedFlags((int)($$changed | 1)));
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    public static final /* synthetic */ void access$DesktopWelcomeScreen$lambda$2(MutableIntState $focused$delegate, int n) {
        void var1_1;
        DesktopWelcomeScreenKt.DesktopWelcomeScreen$lambda$2($focused$delegate, (int)var1_1);
    }

    public static final /* synthetic */ int access$DesktopWelcomeScreen$lambda$1(MutableIntState $focused$delegate) {
        return DesktopWelcomeScreenKt.DesktopWelcomeScreen$lambda$1($focused$delegate);
    }

    public static final /* synthetic */ boolean access$WelcomeButton$lambda$1(State $hovered$delegate) {
        return DesktopWelcomeScreenKt.WelcomeButton$lambda$1((State<Boolean>)$hovered$delegate);
    }
}

