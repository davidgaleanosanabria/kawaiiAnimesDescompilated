/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.foundation.BackgroundKt
 *  androidx.compose.foundation.gestures.DragGestureDetectorKt
 *  androidx.compose.foundation.gestures.ForEachGestureKt
 *  androidx.compose.foundation.gestures.TapGestureDetectorKt
 *  androidx.compose.foundation.layout.Arrangement
 *  androidx.compose.foundation.layout.Arrangement$HorizontalOrVertical
 *  androidx.compose.foundation.layout.Arrangement$Vertical
 *  androidx.compose.foundation.layout.BoxKt
 *  androidx.compose.foundation.layout.BoxScope
 *  androidx.compose.foundation.layout.BoxScopeInstance
 *  androidx.compose.foundation.layout.ColumnKt
 *  androidx.compose.foundation.layout.ColumnScope
 *  androidx.compose.foundation.layout.ColumnScopeInstance
 *  androidx.compose.foundation.layout.PaddingKt
 *  androidx.compose.foundation.layout.SizeKt
 *  androidx.compose.foundation.shape.RoundedCornerShape
 *  androidx.compose.foundation.shape.RoundedCornerShapeKt
 *  androidx.compose.material.icons.Icons$AutoMirrored$Rounded
 *  androidx.compose.material.icons.Icons$Rounded
 *  androidx.compose.material.icons.automirrored.rounded.VolumeUpKt
 *  androidx.compose.material.icons.rounded.Brightness6Kt
 *  androidx.compose.material3.IconKt
 *  androidx.compose.material3.SurfaceKt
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
 *  androidx.compose.runtime.internal.ComposableLambdaKt
 *  androidx.compose.runtime.internal.FunctionKeyMeta
 *  androidx.compose.ui.Alignment
 *  androidx.compose.ui.Alignment$Horizontal
 *  androidx.compose.ui.ComposedModifierKt
 *  androidx.compose.ui.Modifier
 *  androidx.compose.ui.draw.ClipKt
 *  androidx.compose.ui.graphics.Color
 *  androidx.compose.ui.graphics.Shape
 *  androidx.compose.ui.graphics.vector.ImageVector
 *  androidx.compose.ui.input.pointer.AwaitPointerEventScope
 *  androidx.compose.ui.input.pointer.PointerEventKt
 *  androidx.compose.ui.input.pointer.PointerInputChange
 *  androidx.compose.ui.input.pointer.PointerInputEventHandler
 *  androidx.compose.ui.input.pointer.PointerInputScope
 *  androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt
 *  androidx.compose.ui.layout.MeasurePolicy
 *  androidx.compose.ui.node.ComposeUiNode
 *  androidx.compose.ui.text.font.FontWeight
 *  androidx.compose.ui.text.style.TextOverflow
 *  androidx.compose.ui.unit.Dp
 *  androidx.compose.ui.unit.TextUnitKt
 *  kotlin.Metadata
 *  kotlin.NoWhenBranchMatchedException
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.SpillingKt
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.Ref$FloatRef
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.math.MathKt
 *  kotlin.ranges.RangesKt
 */
package com.darkdeveloper.kawaiianimes.ui.player.screen;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.gestures.DragGestureDetectorKt;
import androidx.compose.foundation.gestures.ForEachGestureKt;
import androidx.compose.foundation.gestures.TapGestureDetectorKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.automirrored.rounded.VolumeUpKt;
import androidx.compose.material.icons.rounded.Brightness6Kt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.SurfaceKt;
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
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.internal.FunctionKeyMeta;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.input.pointer.AwaitPointerEventScope;
import androidx.compose.ui.input.pointer.PointerEventKt;
import androidx.compose.ui.input.pointer.PointerInputChange;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.input.pointer.PointerInputScope;
import androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import com.darkdeveloper.kawaiianimes.ui.player.screen.PlayerGestureIndicator;
import com.darkdeveloper.kawaiianimes.ui.player.screen.PlayerVerticalGesture;
import com.darkdeveloper.kawaiianimes.ui.player.screen.PlayerVerticalGestureController;
import com.darkdeveloper.kawaiianimes.ui.player.screen.PlayerVerticalGestureControlsKt;
import java.lang.invoke.LambdaMetafactory;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;

@Metadata(mv={2, 4, 0}, k=2, xi=48, d1={"\u0000>\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a.\u0010\u0000\u001a\u00020\u0001*\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0005H\u0000\u001a3\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u00132\b\b\u0002\u0010\u0014\u001a\u00020\u0001H\u0001b\u0002\b\u0016b\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\b(\u0019\u00a2\u0006\u0002\u0010\u0015\u001a1\u0010\u001a\u001a\u00020\u00112\u0006\u0010\u001b\u001a\u00020\t2\b\b\u0002\u0010\u0014\u001a\u00020\u0001H\u0003b\u0002\b\u0016b\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\b(\u0019\u00a2\u0006\u0002\u0010\u001c\"\u000e\u0010\b\u001a\u00020\tX\u0082T\u00a2\u0006\u0002\n\u0000\"\u000e\u0010\n\u001a\u00020\u000bX\u0082T\u00a2\u0006\u0002\n\u0000\"\u000e\u0010\f\u001a\u00020\tX\u0082T\u00a2\u0006\u0002\n\u0000\"\u000e\u0010\r\u001a\u00020\u000bX\u0082T\u00a2\u0006\u0002\n\u0000\"\u000e\u0010\u000e\u001a\u00020\tX\u0082T\u00a2\u0006\u0002\n\u0000\"\u000e\u0010\u000f\u001a\u00020\u000bX\u0082T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001d"}, d2={"playerVerticalGestures", "Landroidx/compose/ui/Modifier;", "controller", "Lcom/darkdeveloper/kawaiianimes/ui/player/screen/PlayerVerticalGestureController;", "enabled", "", "brightnessEnabled", "volumeEnabled", "SIDE_ZONE_WIDTH_FRACTION", "", "SIDE_ZONE_MAX_WIDTH_DP", "", "TOP_GUARD_FRACTION", "TOP_GUARD_MIN_DP", "BOTTOM_GUARD_FRACTION", "BOTTOM_GUARD_MIN_DP", "PlayerGestureIndicatorOverlay", "", "indicator", "Lcom/darkdeveloper/kawaiianimes/ui/player/screen/PlayerGestureIndicator;", "modifier", "(Lcom/darkdeveloper/kawaiianimes/ui/player/screen/PlayerGestureIndicator;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "VerticalGestureProgressIndicator", "progress", "(FLandroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "KawaiiAnimesKMP:composeApp"})
@SourceDebugExtension(value={"SMAP\nPlayerVerticalGestureControls.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PlayerVerticalGestureControls.kt\ncom/darkdeveloper/kawaiianimes/ui/player/screen/PlayerVerticalGestureControlsKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n*L\n1#1,234:1\n142#2:235\n142#2:267\n142#2:272\n142#2:273\n142#2:309\n142#2:310\n142#2:311\n142#2:340\n70#3:236\n68#3,8:237\n77#3:271\n70#3:274\n68#3,8:275\n77#3:308\n81#4,6:245\n88#4,6:260\n96#4:270\n81#4,6:283\n88#4,6:298\n96#4:307\n81#4,6:318\n88#4,6:333\n96#4:343\n402#5,9:251\n411#5:266\n412#5,2:268\n402#5,9:289\n411#5,3:304\n402#5,9:324\n411#5:339\n412#5,2:341\n87#6,6:312\n94#6:344\n*S KotlinDebug\n*F\n+ 1 PlayerVerticalGestureControls.kt\ncom/darkdeveloper/kawaiianimes/ui/player/screen/PlayerVerticalGestureControlsKt\n*L\n167#1:235\n172#1:267\n220#1:272\n221#1:273\n176#1:309\n177#1:310\n179#1:311\n188#1:340\n164#1:236\n164#1:237,8\n164#1:271\n218#1:274\n218#1:275,8\n218#1:308\n164#1:245,6\n164#1:260,6\n164#1:270\n218#1:283,6\n218#1:298,6\n218#1:307\n174#1:318,6\n174#1:333,6\n174#1:343\n164#1:251,9\n164#1:266\n164#1:268,2\n218#1:289,9\n218#1:304,3\n174#1:324,9\n174#1:339\n174#1:341,2\n174#1:312,6\n174#1:344\n*E\n"})
public final class PlayerVerticalGestureControlsKt {
    private static final float SIDE_ZONE_WIDTH_FRACTION = 0.22f;
    private static final int SIDE_ZONE_MAX_WIDTH_DP = 180;
    private static final float TOP_GUARD_FRACTION = 0.16f;
    private static final int TOP_GUARD_MIN_DP = 64;
    private static final float BOTTOM_GUARD_FRACTION = 0.2f;
    private static final int BOTTOM_GUARD_MIN_DP = 88;

    /*
     * WARNING - void declaration
     */
    private static Modifier playerVerticalGestures(Modifier $this$playerVerticalGestures, PlayerVerticalGestureController controller, boolean enabled, boolean brightnessEnabled, boolean volumeEnabled) {
        void var1_1;
        void var3_3;
        void var2_2;
        Object[] objectArray;
        Intrinsics.checkNotNullParameter((Object)$this$playerVerticalGestures, (String)"<this>");
        if (controller == null || !enabled || !brightnessEnabled && !volumeEnabled) {
            return $this$playerVerticalGestures;
        }
        Object[] objectArray2 = objectArray;
        Object[] objectArray3 = new Object[4];
        objectArray = objectArray3;
        objectArray3[0] = controller;
        objectArray[1] = (boolean)var2_2;
        objectArray[2] = brightnessEnabled;
        objectArray[3] = volumeEnabled;
        return SuspendingPointerInputFilterKt.pointerInput((Modifier)objectArray2, (Object[])objectArray, (PointerInputEventHandler)new PointerInputEventHandler((boolean)var3_3, volumeEnabled, (PlayerVerticalGestureController)var1_1){
            private /* synthetic */ boolean $brightnessEnabled;
            private /* synthetic */ boolean $volumeEnabled;
            private /* synthetic */ PlayerVerticalGestureController $controller;
            {
                void var3_3;
                void var2_2;
                void var1_1;
                this.$brightnessEnabled = var1_1;
                this.$volumeEnabled = var2_2;
                this.$controller = var3_3;
            }

            /*
             * WARNING - void declaration
             */
            public final Object invoke(PointerInputScope $this$invoke, Continuation<? super Unit> $completion) {
                void var2_2;
                Object object = ForEachGestureKt.awaitEachGesture((PointerInputScope)$this$invoke, (Function2)((Function2)new Function2<AwaitPointerEventScope, Continuation<? super Unit>, Object>(this.$brightnessEnabled, this.$volumeEnabled, this.$controller, null){
                    private Object L$1;
                    private Object L$2;
                    private Object L$3;
                    private Object L$4;
                    private float F$0;
                    private float F$1;
                    private float F$2;
                    private float F$3;
                    private float F$4;
                    private int label;
                    private /* synthetic */ Object L$0;
                    private /* synthetic */ boolean $brightnessEnabled;
                    private /* synthetic */ boolean $volumeEnabled;
                    private /* synthetic */ PlayerVerticalGestureController $controller;
                    {
                        void var3_3;
                        void var2_2;
                        void var1_1;
                        this.$brightnessEnabled = var1_1;
                        this.$volumeEnabled = var2_2;
                        this.$controller = var3_3;
                        super(2, $completion);
                    }

                    /*
                     * Unable to fully structure code
                     */
                    public final Object invokeSuspend(Object $result) {
                        var2_4 = (AwaitPointerEventScope)this.L$0;
                        var13_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        switch (this.label) {
                            case 0: {
                                ResultKt.throwOnFailure((Object)$result);
                                this.L$0 = $this$awaitEachGesture;
                                this.label = 1;
                                v0 = TapGestureDetectorKt.awaitFirstDown$default((AwaitPointerEventScope)$this$awaitEachGesture, (boolean)false, null, (Continuation)((Continuation)this), (int)2, null);
                                if (v0 == var13_5) {
                                    return var13_5;
                                }
                                ** GOTO lbl15
                            }
                            case 1: {
                                ResultKt.throwOnFailure((Object)$result);
                                v0 = $result;
lbl15:
                                // 2 sources

                                down = (PointerInputChange)v0;
                                var8_9 = var5_7 = $this$awaitEachGesture.getSize-YbymL2g();
                                width = (int)(var5_7 >> 32);
                                var9_14 = var6_12 = $this$awaitEachGesture.getSize-YbymL2g();
                                height = (int)var6_12;
                                var7_17 = width * 0.22f;
                                var8_10 = $this$awaitEachGesture.toPx-0680j_4(Dp.constructor-impl((float)180.0f));
                                sideZoneWidth = Math.min(var7_17, var8_10);
                                var8_10 = height * 0.16f;
                                var9_15 = $this$awaitEachGesture.toPx-0680j_4(Dp.constructor-impl((float)64.0f));
                                topGuard = Math.max(var8_10, var9_15);
                                var9_15 = height * 0.2f;
                                var10_18 = $this$awaitEachGesture.toPx-0680j_4(Dp.constructor-impl((float)88.0f));
                                bottomGuard = Math.max(var9_15, var10_18);
                                var14_22 = var11_20 = down.getPosition-F1C5BW0();
                                $result = (int)var11_20;
                                if (Float.intBitsToFloat($result) <= topGuard) ** GOTO lbl35
                                var14_22 = var11_20 = down.getPosition-F1C5BW0();
                                $result = (int)var11_20;
                                if (!(Float.intBitsToFloat(v1) >= height - bottomGuard)) ** GOTO lbl37
lbl35:
                                // 2 sources

                                v2 = null;
                                ** GOTO lbl50
lbl37:
                                // 1 sources

                                if (!this.$brightnessEnabled) ** GOTO lbl43
                                var14_22 = var11_20 = down.getPosition-F1C5BW0();
                                $result = (int)(var11_20 >> 32);
                                if (!(Float.intBitsToFloat(v3) <= sideZoneWidth)) ** GOTO lbl43
                                v2 = PlayerVerticalGesture.BRIGHTNESS;
                                ** GOTO lbl50
lbl43:
                                // 2 sources

                                if (!this.$volumeEnabled) ** GOTO lbl-1000
                                var14_22 = var11_20 = down.getPosition-F1C5BW0();
                                $result = (int)(var11_20 >> 32);
                                if (Float.intBitsToFloat(v4) >= width - sideZoneWidth) {
                                    v2 = PlayerVerticalGesture.VOLUME;
                                } else lbl-1000:
                                // 2 sources

                                {
                                    v2 = null;
                                }
lbl50:
                                // 4 sources

                                if (v2 == null) {
                                    return Unit.INSTANCE;
                                }
                                gesture = v2;
                                initialDragAmount = new Ref.FloatRef();
                                this.L$0 = $this$awaitEachGesture;
                                this.L$1 = SpillingKt.nullOutSpilledVariable((Object)down);
                                this.L$2 = gesture;
                                this.L$3 = initialDragAmount;
                                this.F$0 = width;
                                this.F$1 = height;
                                this.F$2 = sideZoneWidth;
                                this.F$3 = topGuard;
                                this.F$4 = bottomGuard;
                                this.label = 2;
                                v5 = DragGestureDetectorKt.awaitVerticalTouchSlopOrCancellation-jO51t88((AwaitPointerEventScope)$this$awaitEachGesture, (long)down.getId-J3iCeTQ(), (Function2)(Function2)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;, invokeSuspend$lambda$0(kotlin.jvm.internal.Ref$FloatRef androidx.compose.ui.input.pointer.PointerInputChange float ), (Landroidx/compose/ui/input/pointer/PointerInputChange;Ljava/lang/Float;)Lkotlin/Unit;)((Ref.FloatRef)initialDragAmount), (Continuation)((Continuation)this));
                                if (v5 == var13_5) {
                                    return var13_5;
                                }
                                ** GOTO lbl79
                            }
                            case 2: {
                                bottomGuard = this.F$4;
                                topGuard = this.F$3;
                                sideZoneWidth = this.F$2;
                                height = this.F$1;
                                width = this.F$0;
                                initialDragAmount = (Ref.FloatRef)this.L$3;
                                gesture = (PlayerVerticalGesture)this.L$2;
                                down = (PointerInputChange)this.L$1;
                                ResultKt.throwOnFailure((Object)$result);
                                v5 = $result;
lbl79:
                                // 2 sources

                                v6 = (PointerInputChange)v5;
                                if (v6 == null) {
                                    return Unit.INSTANCE;
                                }
                                drag = v6;
                                initialDragAmount.element;
                                this.L$0 = SpillingKt.nullOutSpilledVariable((Object)var2_4);
                                this.L$1 = SpillingKt.nullOutSpilledVariable((Object)var3_6);
                                this.L$2 = SpillingKt.nullOutSpilledVariable((Object)gesture);
                                this.L$3 = SpillingKt.nullOutSpilledVariable((Object)initialDragAmount);
                                this.L$4 = SpillingKt.nullOutSpilledVariable((Object)drag);
                                this.F$0 = width;
                                this.F$1 = height;
                                this.F$2 = sideZoneWidth;
                                this.F$3 = topGuard;
                                this.F$4 = bottomGuard;
                                this.label = 3;
                                v7 = DragGestureDetectorKt.verticalDrag-jO51t88((AwaitPointerEventScope)$this$awaitEachGesture, (long)drag.getId-J3iCeTQ(), (Function1)(Function1)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, invokeSuspend$lambda$1(com.darkdeveloper.kawaiianimes.ui.player.screen.PlayerVerticalGestureController float androidx.compose.ui.input.pointer.PointerInputChange ), (Landroidx/compose/ui/input/pointer/PointerInputChange;)Lkotlin/Unit;)((PlayerVerticalGestureController)this.$controller, (float)height), (Continuation)((Continuation)this));
                                ** if (v7 != var13_5) goto lbl102
lbl101:
                                // 1 sources

                                return var13_5;
lbl102:
                                // 1 sources

                                ** GOTO lbl120
                            }
                            case 3: {
                                (PointerInputChange)this.L$4;
                                (Ref.FloatRef)this.L$3;
                                (PlayerVerticalGesture)this.L$2;
                                (PointerInputChange)this.L$1;
                                try {
                                    ResultKt.throwOnFailure((Object)$result);
                                    v7 = var1_1;
lbl120:
                                    // 2 sources

                                    ((Boolean)v7).booleanValue();
                                }
                                catch (Throwable var1_3) {
                                    throw var1_3;
                                }
                                finally {
                                }
                                return Unit.INSTANCE;
                            }
                        }
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }

                    /*
                     * WARNING - void declaration
                     */
                    public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                        void var1_1;
                        playerVerticalGestures.1 var2_2;
                        var2_2 = new /* invalid duplicate definition of identical inner class */;
                        v0.L$0 = var1_1;
                        return (Continuation)var2_2;
                    }

                    /*
                     * WARNING - void declaration
                     */
                    private Object invoke(AwaitPointerEventScope p1, Continuation<? super Unit> p2) {
                        void var2_2;
                        void var1_1;
                        return (this.create(var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
                    }

                    /*
                     * WARNING - void declaration
                     */
                    private static final Unit invokeSuspend$lambda$0(Ref.FloatRef $initialDragAmount, PointerInputChange change, float overSlop) {
                        void var1_1;
                        void var2_2;
                        $initialDragAmount.element = var2_2;
                        var1_1.consume();
                        return Unit.INSTANCE;
                    }

                    /*
                     * WARNING - void declaration
                     */
                    private static final Unit invokeSuspend$lambda$1(PlayerVerticalGestureController $controller, float $height, PointerInputChange change) {
                        long l;
                        long l2 = l = PointerEventKt.positionChange((PointerInputChange)change);
                        int n = (int)l;
                        float f = Float.intBitsToFloat(n);
                        if (!(f == 0.0f)) {
                            void var2_4;
                            var2_4.consume();
                        }
                        return Unit.INSTANCE;
                    }
                }), (Continuation)var2_2);
                if (object == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    return object;
                }
                return Unit.INSTANCE;
            }
        });
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-2096119162, startOffset=5732, endOffset=7956)
    private static void PlayerGestureIndicatorOverlay(PlayerGestureIndicator indicator, Modifier modifier, Composer $composer, int $changed, int n) {
        void var2_2;
        int $dirty;
        block26: {
            int n2;
            int n3;
            block25: {
                block24: {
                    $composer = $composer.startRestartGroup(-2096119162);
                    $dirty = $changed;
                    if (($changed & 6) == 0) {
                        $dirty |= $composer.changed((Object)indicator) ? 4 : 2;
                    }
                    if ((n & 2) == 0) break block24;
                    n3 = $dirty;
                    n2 = 48;
                    break block25;
                }
                if (($changed & 0x30) != 0) break block26;
                n3 = $dirty;
                n2 = $composer.changed((Object)modifier) ? 32 : 16;
            }
            $dirty = n3 | n2;
        }
        if ($composer.shouldExecute(($dirty & 0x13) != 18, $dirty & 1)) {
            void $composer2;
            void measurePolicy$iv$iv;
            void modifier$iv$iv;
            void contentAlignment$iv;
            if ((n & 2) != 0) {
                modifier = (Modifier)Modifier.Companion;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-2096119162, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.player.screen.PlayerGestureIndicatorOverlay (PlayerVerticalGestureControls.kt:152)");
            }
            PlayerGestureIndicator playerGestureIndicator = indicator;
            if (playerGestureIndicator == null) {
                ScopeUpdateScope scopeUpdateScope = $composer.endRestartGroup();
                if (scopeUpdateScope != null) {
                    scopeUpdateScope.updateScope((arg_0, arg_1) -> PlayerVerticalGestureControlsKt.PlayerGestureIndicatorOverlay$lambda$0(indicator, modifier, $changed, n, arg_0, arg_1));
                    return;
                }
                return;
            }
            PlayerGestureIndicator currentIndicator = playerGestureIndicator;
            Alignment alignment = switch (WhenMappings.$EnumSwitchMapping$0[playerGestureIndicator.getGesture().ordinal()]) {
                case 1 -> Alignment.Companion.getCenterStart();
                case 2 -> Alignment.Companion.getCenterEnd();
                default -> throw new NoWhenBranchMatchedException();
            };
            String label = switch (WhenMappings.$EnumSwitchMapping$0[currentIndicator.getGesture().ordinal()]) {
                case 1 -> "Brillo";
                case 2 -> "Volumen";
                default -> throw new NoWhenBranchMatchedException();
            };
            Modifier modifier2 = PaddingKt.padding-VpY3zN4$default((Modifier)SizeKt.fillMaxSize$default((Modifier)modifier, (float)0.0f, (int)1, null), (float)Dp.constructor-impl((float)48.0f), (float)0.0f, (int)2, null);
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
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)measurePolicy$iv$iv, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)localMap$iv$iv, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)compositeKeyHash$iv$iv, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)materialized$iv$iv, (Function2)ComposeUiNode.Companion.getSetModifier());
            Composer $composer$iv2 = $composer$iv$iv$iv;
            BoxScope cfr_ignored_0 = (BoxScope)BoxScopeInstance.INSTANCE;
            long l = Color.copy-wmQWz5c$default((long)Color.Companion.getBlack-0d7_KjU(), (float)0.82f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null);
            modifier2 = RoundedCornerShapeKt.RoundedCornerShape-0680j_4((float)Dp.constructor-impl((float)16.0f));
            SurfaceKt.Surface-T9BRK9s(null, (Shape)((Shape)modifier2), (long)l, (long)0L, (float)0.0f, (float)0.0f, null, (Function2)((Function2)ComposableLambdaKt.rememberComposableLambda((int)-370381691, (boolean)true, (arg_0, arg_1) -> PlayerVerticalGestureControlsKt.PlayerGestureIndicatorOverlay$lambda$1$0(currentIndicator, label, arg_0, arg_1), (Composer)$composer2, (int)54)), (Composer)$composer2, (int)12583296, (int)121);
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
            PlayerGestureIndicator playerGestureIndicator;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> PlayerVerticalGestureControlsKt.PlayerGestureIndicatorOverlay$lambda$2(playerGestureIndicator, (Modifier)var1_1, (int)var3_3, n, arg_0, arg_1));
            return;
        }
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-862618077, startOffset=7978, endOffset=8542)
    private static final void VerticalGestureProgressIndicator(float progress, Modifier modifier, Composer $composer, int $changed, int n) {
        void var2_2;
        int $dirty;
        block16: {
            int n2;
            int n3;
            block15: {
                block14: {
                    $composer = $composer.startRestartGroup(-862618077);
                    $dirty = $changed;
                    if (($changed & 6) == 0) {
                        $dirty |= $composer.changed(progress) ? 4 : 2;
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
            void $composer2;
            void measurePolicy$iv$iv;
            void modifier$iv$iv;
            void contentAlignment$iv;
            if ((n & 2) != 0) {
                modifier = (Modifier)Modifier.Companion;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-862618077, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.player.screen.VerticalGestureProgressIndicator (PlayerVerticalGestureControls.kt:215)");
            }
            RoundedCornerShape shape = RoundedCornerShapeKt.RoundedCornerShape((int)50);
            shape = BackgroundKt.background-bw27NRU$default((Modifier)ClipKt.clip((Modifier)SizeKt.height-3ABfNKs((Modifier)SizeKt.width-3ABfNKs((Modifier)modifier, (float)Dp.constructor-impl((float)12.0f)), (float)Dp.constructor-impl((float)112.0f)), (Shape)((Shape)shape)), (long)Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.24f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), null, (int)2, null);
            Alignment alignment = Alignment.Companion.getBottomCenter();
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
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)measurePolicy$iv$iv, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)localMap$iv$iv, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)compositeKeyHash$iv$iv, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)materialized$iv$iv, (Function2)ComposeUiNode.Companion.getSetModifier());
            Composer $composer$iv2 = $composer$iv$iv$iv;
            BoxScope cfr_ignored_0 = (BoxScope)BoxScopeInstance.INSTANCE;
            BoxKt.Box((Modifier)BackgroundKt.background-bw27NRU$default((Modifier)SizeKt.fillMaxHeight((Modifier)SizeKt.fillMaxWidth$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null), (float)RangesKt.coerceIn((float)progress, (float)0.0f, (float)1.0f)), (long)Color.Companion.getWhite-0d7_KjU(), null, (int)2, null), (Composer)$composer2, (int)0);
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
            float f;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> PlayerVerticalGestureControlsKt.VerticalGestureProgressIndicator$lambda$1(f, (Modifier)var1_1, (int)var3_3, n, arg_0, arg_1));
            return;
        }
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit PlayerGestureIndicatorOverlay$lambda$0(PlayerGestureIndicator $indicator, Modifier $modifier, int $$changed, int $$default, Composer $composer, int $force) {
        void var3_3;
        void var2_2;
        void var1_1;
        PlayerVerticalGestureControlsKt.PlayerGestureIndicatorOverlay($indicator, (Modifier)var1_1, $composer, RecomposeScopeImplKt.updateChangedFlags((int)(var2_2 | 1)), (int)var3_3);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-370381691, startOffset=6518, endOffset=7948)
    private static final Unit PlayerGestureIndicatorOverlay$lambda$1$0(PlayerGestureIndicator $currentIndicator, String $label, Composer $composer, int $changed2) {
        if ($composer.shouldExecute(($changed2 & 3) != 2, $changed2 & 1)) {
            void var3_4;
            PlayerGestureIndicator playerGestureIndicator;
            void var1_1;
            void $composer2;
            void measurePolicy$iv$iv;
            void modifier$iv$iv;
            void $composer$iv;
            void horizontalAlignment$iv;
            void verticalArrangement$iv;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-370381691, (int)$changed2, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.player.screen.PlayerGestureIndicatorOverlay.<anonymous>.<anonymous> (PlayerVerticalGestureControls.kt:173)");
            }
            Modifier $changed2 = PaddingKt.padding-VpY3zN4((Modifier)SizeKt.width-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)72.0f)), (float)Dp.constructor-impl((float)6.0f), (float)Dp.constructor-impl((float)12.0f));
            Alignment.Horizontal horizontal = Alignment.Companion.getCenterHorizontally();
            Arrangement.HorizontalOrVertical horizontalOrVertical = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)8.0f));
            horizontalOrVertical = (Arrangement.Vertical)horizontalOrVertical;
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy((Arrangement.Vertical)verticalArrangement$iv, (Alignment.Horizontal)horizontalAlignment$iv, (Composer)$composer$iv, (int)54);
            void $composer$iv$iv = $composer$iv;
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv, (int)0));
            CompositionLocalMap localMap$iv$iv = $composer$iv$iv.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv, (Modifier)modifier$iv$iv);
            Function0 function0 = ComposeUiNode.Companion.getConstructor();
            void $composer$iv$iv$iv = $composer$iv$iv;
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
            void $composer$iv2 = $composer$iv$iv$iv;
            ColumnScope cfr_ignored_0 = (ColumnScope)ColumnScopeInstance.INSTANCE;
            horizontal = switch (WhenMappings.$EnumSwitchMapping$0[$currentIndicator.getGesture().ordinal()]) {
                case 1 -> Brightness6Kt.getBrightness6((Icons.Rounded)Icons.Rounded.INSTANCE);
                case 2 -> VolumeUpKt.getVolumeUp((Icons.AutoMirrored.Rounded)Icons.AutoMirrored.Rounded.INSTANCE);
                default -> throw new NoWhenBranchMatchedException();
            };
            long l = Color.Companion.getWhite-0d7_KjU();
            Modifier modifier = SizeKt.size-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)20.0f));
            IconKt.Icon-ww6aTOc((ImageVector)horizontal, null, (Modifier)modifier, (long)l, (Composer)$composer2, (int)3504, (int)0);
            long l2 = Color.Companion.getWhite-0d7_KjU();
            long l3 = TextUnitKt.getSp((int)12);
            horizontal = FontWeight.Companion.getSemiBold();
            int n = TextOverflow.Companion.getClip-gIe3tQ8();
            TextKt.Text-Nvy7gAk((String)var1_1, null, (long)l2, null, (long)l3, null, (FontWeight)horizontal, null, (long)0L, null, null, (long)0L, (int)n, (boolean)false, (int)1, (int)0, null, null, (Composer)$composer2, (int)1597824, (int)28032, (int)233386);
            PlayerVerticalGestureControlsKt.VerticalGestureProgressIndicator($currentIndicator.getValue(), null, (Composer)$composer2, 0, 2);
            TextKt.Text-Nvy7gAk((String)(MathKt.roundToInt((float)(playerGestureIndicator.getValue() * 100.0f)) + "%"), null, (long)Color.Companion.getWhite-0d7_KjU(), null, (long)TextUnitKt.getSp((int)12), null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)var3_4, (int)24960, (int)0, (int)262122);
            var2_2.endNode();
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            var2_2.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit PlayerGestureIndicatorOverlay$lambda$2(PlayerGestureIndicator $indicator, Modifier $modifier, int $$changed, int $$default, Composer $composer, int $force) {
        void var3_3;
        void var2_2;
        void var1_1;
        PlayerVerticalGestureControlsKt.PlayerGestureIndicatorOverlay($indicator, (Modifier)var1_1, $composer, RecomposeScopeImplKt.updateChangedFlags((int)(var2_2 | 1)), (int)var3_3);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit VerticalGestureProgressIndicator$lambda$1(float $progress, Modifier $modifier, int $$changed, int $$default, Composer $composer, int $force) {
        void var3_3;
        void var2_2;
        void var1_1;
        PlayerVerticalGestureControlsKt.VerticalGestureProgressIndicator($progress, (Modifier)var1_1, $composer, RecomposeScopeImplKt.updateChangedFlags((int)(var2_2 | 1)), (int)var3_3);
        return Unit.INSTANCE;
    }

    @Metadata(mv={2, 4, 0}, k=3, xi=1328)
    public static final class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] nArray = new int[PlayerVerticalGesture.values().length];
            try {
                nArray[PlayerVerticalGesture.BRIGHTNESS.ordinal()] = 1;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            try {
                nArray[PlayerVerticalGesture.VOLUME.ordinal()] = 2;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            $EnumSwitchMapping$0 = nArray;
        }
    }
}

