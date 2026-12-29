package com.darkdeveloper.kawaiianimes.ui.player.screen;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderStroke;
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
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.foundation.text.TextAutoSize;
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
import androidx.compose.ui.input.pointer.PointerEventPass;
import androidx.compose.ui.input.pointer.PointerInputChange;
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
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: PlayerVerticalGestureControls.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/screen/PlayerVerticalGestureControlsKt.class */
@Metadata(mv = {2, 4, 0}, k = 2, xi = 48, d1 = {"\u0000>\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a.\u0010\u0000\u001a\u00020\u0001*\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0005H\u0000\u001a3\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u00132\b\b\u0002\u0010\u0014\u001a\u00020\u0001H\u0001b\u0002\b\u0016b\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\b(\u0019¢\u0006\u0002\u0010\u0015\u001a1\u0010\u001a\u001a\u00020\u00112\u0006\u0010\u001b\u001a\u00020\t2\b\b\u0002\u0010\u0014\u001a\u00020\u0001H\u0003b\u0002\b\u0016b\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\b(\u0019¢\u0006\u0002\u0010\u001c\"\u000e\u0010\b\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\n\u001a\u00020\u000bX\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\f\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\r\u001a\u00020\u000bX\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u000e\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u000f\u001a\u00020\u000bX\u0082T¢\u0006\u0002\n\u0000¨\u0006\u001d"}, d2 = {"playerVerticalGestures", "Landroidx/compose/ui/Modifier;", "controller", "Lcom/darkdeveloper/kawaiianimes/ui/player/screen/PlayerVerticalGestureController;", "enabled", "", "brightnessEnabled", "volumeEnabled", "SIDE_ZONE_WIDTH_FRACTION", "", "SIDE_ZONE_MAX_WIDTH_DP", "", "TOP_GUARD_FRACTION", "TOP_GUARD_MIN_DP", "BOTTOM_GUARD_FRACTION", "BOTTOM_GUARD_MIN_DP", "PlayerGestureIndicatorOverlay", "", "indicator", "Lcom/darkdeveloper/kawaiianimes/ui/player/screen/PlayerGestureIndicator;", "modifier", "(Lcom/darkdeveloper/kawaiianimes/ui/player/screen/PlayerGestureIndicator;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "VerticalGestureProgressIndicator", "progress", "(FLandroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "KawaiiAnimesKMP:composeApp"})
@SourceDebugExtension({"SMAP\nPlayerVerticalGestureControls.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PlayerVerticalGestureControls.kt\ncom/darkdeveloper/kawaiianimes/ui/player/screen/PlayerVerticalGestureControlsKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n*L\n1#1,234:1\n142#2:235\n142#2:267\n142#2:272\n142#2:273\n142#2:309\n142#2:310\n142#2:311\n142#2:340\n70#3:236\n68#3,8:237\n77#3:271\n70#3:274\n68#3,8:275\n77#3:308\n81#4,6:245\n88#4,6:260\n96#4:270\n81#4,6:283\n88#4,6:298\n96#4:307\n81#4,6:318\n88#4,6:333\n96#4:343\n402#5,9:251\n411#5:266\n412#5,2:268\n402#5,9:289\n411#5,3:304\n402#5,9:324\n411#5:339\n412#5,2:341\n87#6,6:312\n94#6:344\n*S KotlinDebug\n*F\n+ 1 PlayerVerticalGestureControls.kt\ncom/darkdeveloper/kawaiianimes/ui/player/screen/PlayerVerticalGestureControlsKt\n*L\n167#1:235\n172#1:267\n220#1:272\n221#1:273\n176#1:309\n177#1:310\n179#1:311\n188#1:340\n164#1:236\n164#1:237,8\n164#1:271\n218#1:274\n218#1:275,8\n218#1:308\n164#1:245,6\n164#1:260,6\n164#1:270\n218#1:283,6\n218#1:298,6\n218#1:307\n174#1:318,6\n174#1:333,6\n174#1:343\n164#1:251,9\n164#1:266\n164#1:268,2\n218#1:289,9\n218#1:304,3\n174#1:324,9\n174#1:339\n174#1:341,2\n174#1:312,6\n174#1:344\n*E\n"})
public final class PlayerVerticalGestureControlsKt {
    private static final float SIDE_ZONE_WIDTH_FRACTION = 0.22f;
    private static final int SIDE_ZONE_MAX_WIDTH_DP = 180;
    private static final float TOP_GUARD_FRACTION = 0.16f;
    private static final int TOP_GUARD_MIN_DP = 64;
    private static final float BOTTOM_GUARD_FRACTION = 0.2f;
    private static final int BOTTOM_GUARD_MIN_DP = 88;

    /* JADX INFO: compiled from: PlayerVerticalGestureControls.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/screen/PlayerVerticalGestureControlsKt$WhenMappings.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[PlayerVerticalGesture.values().length];
            try {
                iArr[PlayerVerticalGesture.BRIGHTNESS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PlayerVerticalGesture.VOLUME.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private static final Unit PlayerGestureIndicatorOverlay$lambda$0(PlayerGestureIndicator $indicator, Modifier $modifier, int $$changed, int $$default, Composer $composer, int $force) throws NoWhenBranchMatchedException {
        PlayerGestureIndicatorOverlay($indicator, $modifier, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private static final Unit PlayerGestureIndicatorOverlay$lambda$2(PlayerGestureIndicator $indicator, Modifier $modifier, int $$changed, int $$default, Composer $composer, int $force) throws NoWhenBranchMatchedException {
        PlayerGestureIndicatorOverlay($indicator, $modifier, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default);
        return Unit.INSTANCE;
    }

    private static final Unit VerticalGestureProgressIndicator$lambda$1(float $progress, Modifier $modifier, int $$changed, int $$default, Composer $composer, int $force) {
        VerticalGestureProgressIndicator($progress, $modifier, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default);
        return Unit.INSTANCE;
    }

    private static Modifier playerVerticalGestures(Modifier $this$playerVerticalGestures, final PlayerVerticalGestureController controller, boolean enabled, final boolean brightnessEnabled, final boolean volumeEnabled) {
        Intrinsics.checkNotNullParameter($this$playerVerticalGestures, "<this>");
        return (controller != null && enabled && (brightnessEnabled || volumeEnabled)) ? SuspendingPointerInputFilterKt.pointerInput($this$playerVerticalGestures, new Object[]{controller, Boolean.valueOf(enabled), Boolean.valueOf(brightnessEnabled), Boolean.valueOf(volumeEnabled)}, new PointerInputEventHandler() { // from class: com.darkdeveloper.kawaiianimes.ui.player.screen.PlayerVerticalGestureControlsKt.playerVerticalGestures.1

            /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.player.screen.PlayerVerticalGestureControlsKt$playerVerticalGestures$1$1, reason: invalid class name and collision with other inner class name */
            /* JADX INFO: compiled from: PlayerVerticalGestureControls.kt */
            /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/screen/PlayerVerticalGestureControlsKt$playerVerticalGestures$1$1.class */
            @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;"})
            @DebugMetadata(f = "PlayerVerticalGestureControls.kt", l = {91, 117, 125}, nl = {92, 120, 133}, i = {0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2}, s = {"L$0", "L$0", "L$1", "L$2", "L$3", "F$0", "F$1", "F$2", "F$3", "F$4", "L$0", "L$1", "L$2", "L$3", "L$4", "F$0", "F$1", "F$2", "F$3", "F$4"}, n = {"$this$awaitEachGesture", "$this$awaitEachGesture", "down", "gesture", "initialDragAmount", "width", "height", "sideZoneWidth", "topGuard", "bottomGuard", "$this$awaitEachGesture", "down", "gesture", "initialDragAmount", "drag", "width", "height", "sideZoneWidth", "topGuard", "bottomGuard"}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.player.screen.PlayerVerticalGestureControlsKt$playerVerticalGestures$1$1", v = 2)
            @SourceDebugExtension({"SMAP\nPlayerVerticalGestureControls.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PlayerVerticalGestureControls.kt\ncom/darkdeveloper/kawaiianimes/ui/player/screen/PlayerVerticalGestureControlsKt$playerVerticalGestures$1$1\n+ 2 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 5 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 6 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,234:1\n55#2:235\n60#2:237\n85#3:236\n90#3:238\n70#3:243\n60#3:246\n60#3:249\n70#3:252\n142#4:239\n142#4:240\n142#4:241\n69#5:242\n65#5:245\n65#5:248\n69#5:251\n23#6:244\n23#6:247\n23#6:250\n23#6:253\n*S KotlinDebug\n*F\n+ 1 PlayerVerticalGestureControls.kt\ncom/darkdeveloper/kawaiianimes/ui/player/screen/PlayerVerticalGestureControlsKt$playerVerticalGestures$1$1\n*L\n92#1:235\n93#1:237\n92#1:236\n93#1:238\n108#1:243\n109#1:246\n111#1:249\n126#1:252\n96#1:239\n100#1:240\n104#1:241\n108#1:242\n109#1:245\n111#1:248\n126#1:251\n108#1:244\n109#1:247\n111#1:250\n126#1:253\n*E\n"})
            static final class C00481 extends RestrictedSuspendLambda implements Function2<AwaitPointerEventScope, Continuation<? super Unit>, Object> {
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

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C00481(boolean $brightnessEnabled, boolean $volumeEnabled, PlayerVerticalGestureController $controller, Continuation<? super C00481> continuation) {
                    super(2, continuation);
                    this.$brightnessEnabled = $brightnessEnabled;
                    this.$volumeEnabled = $volumeEnabled;
                    this.$controller = $controller;
                }

                public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
                    Continuation<Unit> c00481 = new C00481(this.$brightnessEnabled, this.$volumeEnabled, this.$controller, continuation);
                    c00481.L$0 = value;
                    return c00481;
                }

                private Object invoke(AwaitPointerEventScope p1, Continuation<? super Unit> continuation) {
                    return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
                }

                /* JADX WARN: Code duplicated, block: B:13:0x0105  */
                /* JADX WARN: Code duplicated, block: B:27:0x015e  */
                /* JADX WARN: Code duplicated, block: B:29:0x0162  */
                /* JADX WARN: Code duplicated, block: B:31:0x01c2  */
                /* JADX WARN: Code duplicated, block: B:36:0x020a  */
                /* JADX WARN: Code duplicated, block: B:38:0x020e  */
                /* JADX WARN: Code duplicated, block: B:42:0x028c  */
                public final Object invokeSuspend(Object $result) {
                    Object obj;
                    float bottomGuard;
                    float topGuard;
                    float sideZoneWidth;
                    float height;
                    float width;
                    Ref.FloatRef initialDragAmount;
                    PlayerVerticalGesture gesture;
                    PointerInputChange down;
                    Object obj2;
                    Object objAwaitFirstDown$default;
                    PointerInputChange drag;
                    PlayerVerticalGesture playerVerticalGesture;
                    AwaitPointerEventScope $this$awaitEachGesture = (AwaitPointerEventScope) this.L$0;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    try {
                        switch (this.label) {
                            case 0:
                                ResultKt.throwOnFailure($result);
                                this.L$0 = $this$awaitEachGesture;
                                this.label = 1;
                                objAwaitFirstDown$default = TapGestureDetectorKt.awaitFirstDown$default($this$awaitEachGesture, false, (PointerEventPass) null, (Continuation) this, 2, (Object) null);
                                if (objAwaitFirstDown$default == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                down = (PointerInputChange) objAwaitFirstDown$default;
                                width = (int) ($this$awaitEachGesture.getSize-YbymL2g() >> 32);
                                height = (int) $this$awaitEachGesture.getSize-YbymL2g();
                                sideZoneWidth = Math.min(width * PlayerVerticalGestureControlsKt.SIDE_ZONE_WIDTH_FRACTION, $this$awaitEachGesture.toPx-0680j_4(Dp.constructor-impl(180.0f)));
                                topGuard = Math.max(height * PlayerVerticalGestureControlsKt.TOP_GUARD_FRACTION, $this$awaitEachGesture.toPx-0680j_4(Dp.constructor-impl(64.0f)));
                                bottomGuard = Math.max(height * PlayerVerticalGestureControlsKt.BOTTOM_GUARD_FRACTION, $this$awaitEachGesture.toPx-0680j_4(Dp.constructor-impl(88.0f)));
                                if (Float.intBitsToFloat((int) down.getPosition-F1C5BW0()) > topGuard || Float.intBitsToFloat((int) down.getPosition-F1C5BW0()) >= height - bottomGuard) {
                                    playerVerticalGesture = null;
                                } else if (!this.$brightnessEnabled || Float.intBitsToFloat((int) (down.getPosition-F1C5BW0() >> 32)) > sideZoneWidth) {
                                    playerVerticalGesture = (!this.$volumeEnabled || Float.intBitsToFloat((int) (down.getPosition-F1C5BW0() >> 32)) < width - sideZoneWidth) ? null : PlayerVerticalGesture.VOLUME;
                                } else {
                                    playerVerticalGesture = PlayerVerticalGesture.BRIGHTNESS;
                                }
                                if (playerVerticalGesture == null) {
                                    return Unit.INSTANCE;
                                }
                                gesture = playerVerticalGesture;
                                initialDragAmount = new Ref.FloatRef();
                                this.L$0 = $this$awaitEachGesture;
                                this.L$1 = SpillingKt.nullOutSpilledVariable(down);
                                this.L$2 = gesture;
                                this.L$3 = initialDragAmount;
                                this.F$0 = width;
                                this.F$1 = height;
                                this.F$2 = sideZoneWidth;
                                this.F$3 = topGuard;
                                this.F$4 = bottomGuard;
                                this.label = 2;
                                obj2 = DragGestureDetectorKt.awaitVerticalTouchSlopOrCancellation-jO51t88($this$awaitEachGesture, down.getId-J3iCeTQ(), (v1, v2) -> {
                                    return invokeSuspend$lambda$0(r2, v1, v2);
                                }, (Continuation) this);
                                if (obj2 == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                drag = (PointerInputChange) obj2;
                                if (drag == null) {
                                    return Unit.INSTANCE;
                                }
                                PlayerVerticalGestureController playerVerticalGestureController = this.$controller;
                                PlayerVerticalGestureController playerVerticalGestureController2 = this.$controller;
                                float f = initialDragAmount.element;
                                long j = drag.getId-J3iCeTQ();
                                PlayerVerticalGestureController playerVerticalGestureController3 = this.$controller;
                                float f2 = height;
                                this.L$0 = SpillingKt.nullOutSpilledVariable($this$awaitEachGesture);
                                this.L$1 = SpillingKt.nullOutSpilledVariable(down);
                                this.L$2 = SpillingKt.nullOutSpilledVariable(gesture);
                                this.L$3 = SpillingKt.nullOutSpilledVariable(initialDragAmount);
                                this.L$4 = SpillingKt.nullOutSpilledVariable(drag);
                                this.F$0 = width;
                                this.F$1 = height;
                                this.F$2 = sideZoneWidth;
                                this.F$3 = topGuard;
                                this.F$4 = bottomGuard;
                                this.label = 3;
                                obj = DragGestureDetectorKt.verticalDrag-jO51t88($this$awaitEachGesture, j, (v2) -> {
                                    return invokeSuspend$lambda$1(r2, r3, v2);
                                }, (Continuation) this);
                                if (obj == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                ((Boolean) obj).booleanValue();
                                PlayerVerticalGestureController playerVerticalGestureController4 = this.$controller;
                                return Unit.INSTANCE;
                            case 1:
                                ResultKt.throwOnFailure($result);
                                objAwaitFirstDown$default = $result;
                                down = (PointerInputChange) objAwaitFirstDown$default;
                                width = (int) ($this$awaitEachGesture.getSize-YbymL2g() >> 32);
                                height = (int) $this$awaitEachGesture.getSize-YbymL2g();
                                sideZoneWidth = Math.min(width * PlayerVerticalGestureControlsKt.SIDE_ZONE_WIDTH_FRACTION, $this$awaitEachGesture.toPx-0680j_4(Dp.constructor-impl(180.0f)));
                                topGuard = Math.max(height * PlayerVerticalGestureControlsKt.TOP_GUARD_FRACTION, $this$awaitEachGesture.toPx-0680j_4(Dp.constructor-impl(64.0f)));
                                bottomGuard = Math.max(height * PlayerVerticalGestureControlsKt.BOTTOM_GUARD_FRACTION, $this$awaitEachGesture.toPx-0680j_4(Dp.constructor-impl(88.0f)));
                                if (Float.intBitsToFloat((int) down.getPosition-F1C5BW0()) > topGuard) {
                                    playerVerticalGesture = null;
                                } else {
                                    playerVerticalGesture = null;
                                }
                                if (playerVerticalGesture == null) {
                                    return Unit.INSTANCE;
                                }
                                gesture = playerVerticalGesture;
                                initialDragAmount = new Ref.FloatRef();
                                this.L$0 = $this$awaitEachGesture;
                                this.L$1 = SpillingKt.nullOutSpilledVariable(down);
                                this.L$2 = gesture;
                                this.L$3 = initialDragAmount;
                                this.F$0 = width;
                                this.F$1 = height;
                                this.F$2 = sideZoneWidth;
                                this.F$3 = topGuard;
                                this.F$4 = bottomGuard;
                                this.label = 2;
                                obj2 = DragGestureDetectorKt.awaitVerticalTouchSlopOrCancellation-jO51t88($this$awaitEachGesture, down.getId-J3iCeTQ(), (v1, v2) -> {
                                    return invokeSuspend$lambda$0(r2, v1, v2);
                                }, (Continuation) this);
                                if (obj2 == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                drag = (PointerInputChange) obj2;
                                if (drag == null) {
                                    return Unit.INSTANCE;
                                }
                                PlayerVerticalGestureController playerVerticalGestureController5 = this.$controller;
                                PlayerVerticalGestureController playerVerticalGestureController6 = this.$controller;
                                float f3 = initialDragAmount.element;
                                long j2 = drag.getId-J3iCeTQ();
                                PlayerVerticalGestureController playerVerticalGestureController7 = this.$controller;
                                float f4 = height;
                                this.L$0 = SpillingKt.nullOutSpilledVariable($this$awaitEachGesture);
                                this.L$1 = SpillingKt.nullOutSpilledVariable(down);
                                this.L$2 = SpillingKt.nullOutSpilledVariable(gesture);
                                this.L$3 = SpillingKt.nullOutSpilledVariable(initialDragAmount);
                                this.L$4 = SpillingKt.nullOutSpilledVariable(drag);
                                this.F$0 = width;
                                this.F$1 = height;
                                this.F$2 = sideZoneWidth;
                                this.F$3 = topGuard;
                                this.F$4 = bottomGuard;
                                this.label = 3;
                                obj = DragGestureDetectorKt.verticalDrag-jO51t88($this$awaitEachGesture, j2, (v2) -> {
                                    return invokeSuspend$lambda$1(r2, r3, v2);
                                }, (Continuation) this);
                                if (obj == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                ((Boolean) obj).booleanValue();
                                PlayerVerticalGestureController playerVerticalGestureController8 = this.$controller;
                                return Unit.INSTANCE;
                            case 2:
                                bottomGuard = this.F$4;
                                topGuard = this.F$3;
                                sideZoneWidth = this.F$2;
                                height = this.F$1;
                                width = this.F$0;
                                initialDragAmount = (Ref.FloatRef) this.L$3;
                                gesture = (PlayerVerticalGesture) this.L$2;
                                down = (PointerInputChange) this.L$1;
                                ResultKt.throwOnFailure($result);
                                obj2 = $result;
                                drag = (PointerInputChange) obj2;
                                if (drag == null) {
                                    return Unit.INSTANCE;
                                }
                                PlayerVerticalGestureController playerVerticalGestureController9 = this.$controller;
                                PlayerVerticalGestureController playerVerticalGestureController10 = this.$controller;
                                float f5 = initialDragAmount.element;
                                long j3 = drag.getId-J3iCeTQ();
                                PlayerVerticalGestureController playerVerticalGestureController11 = this.$controller;
                                float f6 = height;
                                this.L$0 = SpillingKt.nullOutSpilledVariable($this$awaitEachGesture);
                                this.L$1 = SpillingKt.nullOutSpilledVariable(down);
                                this.L$2 = SpillingKt.nullOutSpilledVariable(gesture);
                                this.L$3 = SpillingKt.nullOutSpilledVariable(initialDragAmount);
                                this.L$4 = SpillingKt.nullOutSpilledVariable(drag);
                                this.F$0 = width;
                                this.F$1 = height;
                                this.F$2 = sideZoneWidth;
                                this.F$3 = topGuard;
                                this.F$4 = bottomGuard;
                                this.label = 3;
                                obj = DragGestureDetectorKt.verticalDrag-jO51t88($this$awaitEachGesture, j3, (v2) -> {
                                    return invokeSuspend$lambda$1(r2, r3, v2);
                                }, (Continuation) this);
                                if (obj == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                ((Boolean) obj).booleanValue();
                                PlayerVerticalGestureController playerVerticalGestureController12 = this.$controller;
                                return Unit.INSTANCE;
                            case 3:
                                float f7 = this.F$4;
                                float f8 = this.F$3;
                                float f9 = this.F$2;
                                float f10 = this.F$1;
                                float f11 = this.F$0;
                                ResultKt.throwOnFailure($result);
                                obj = $result;
                                ((Boolean) obj).booleanValue();
                                PlayerVerticalGestureController playerVerticalGestureController13 = this.$controller;
                                return Unit.INSTANCE;
                            default:
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                    } catch (Throwable th) {
                        PlayerVerticalGestureController playerVerticalGestureController14 = this.$controller;
                        throw th;
                    }
                }

                private static final Unit invokeSuspend$lambda$0(Ref.FloatRef $initialDragAmount, PointerInputChange change, float overSlop) {
                    $initialDragAmount.element = overSlop;
                    change.consume();
                    return Unit.INSTANCE;
                }

                private static final Unit invokeSuspend$lambda$1(PlayerVerticalGestureController $controller, float $height, PointerInputChange change) {
                    if (!(Float.intBitsToFloat((int) PointerEventKt.positionChange(change)) == 0.0f)) {
                        change.consume();
                    }
                    return Unit.INSTANCE;
                }

                public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                    return create((AwaitPointerEventScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
                }
            }

            public final Object invoke(PointerInputScope $this$invoke, Continuation<? super Unit> continuation) {
                Object objAwaitEachGesture = ForEachGestureKt.awaitEachGesture($this$invoke, new C00481(brightnessEnabled, volumeEnabled, controller, null), continuation);
                return objAwaitEachGesture == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objAwaitEachGesture : Unit.INSTANCE;
            }
        }) : $this$playerVerticalGestures;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:21:0x005d  */
    /* JADX WARN: Code duplicated, block: B:22:0x0061  */
    /* JADX WARN: Code duplicated, block: B:25:0x006e  */
    /* JADX WARN: Code duplicated, block: B:27:0x0075  */
    /* JADX WARN: Code duplicated, block: B:30:0x0082  */
    /* JADX WARN: Code duplicated, block: B:33:0x0092  */
    /* JADX WARN: Code duplicated, block: B:35:0x009c  */
    /* JADX WARN: Code duplicated, block: B:38:0x00ad A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:39:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:41:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:42:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:43:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:47:0x0114  */
    /* JADX WARN: Code duplicated, block: B:48:0x0119  */
    /* JADX WARN: Code duplicated, block: B:49:0x011e  */
    /* JADX WARN: Code duplicated, block: B:53:0x018b  */
    /* JADX WARN: Code duplicated, block: B:56:0x019f  */
    /* JADX WARN: Code duplicated, block: B:57:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:61:0x0261  */
    /* JADX WARN: Code duplicated, block: B:64:0x0271  */
    /* JADX WARN: Code duplicated, block: B:67:0x0282 A[RETURN] */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -2096119162, startOffset = 5732, endOffset = 7956)
    @Composable
    private static void PlayerGestureIndicatorOverlay(PlayerGestureIndicator indicator, Modifier modifier, Composer $composer, int $changed, int i) throws NoWhenBranchMatchedException {
        int i2;
        int i3;
        boolean z;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Alignment centerEnd;
        String str;
        Function0 factory$iv$iv$iv;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup2;
        Composer $composer2 = $composer.startRestartGroup(-2096119162);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(indicator) ? 4 : 2;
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
                    ComposerKt.traceEventStart(-2096119162, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.player.screen.PlayerGestureIndicatorOverlay (PlayerVerticalGestureControls.kt:152)");
                }
                if (indicator == null) {
                    switch (WhenMappings.$EnumSwitchMapping$0[indicator.getGesture().ordinal()]) {
                        case 1:
                            centerEnd = Alignment.Companion.getCenterStart();
                            break;
                        case 2:
                            centerEnd = Alignment.Companion.getCenterEnd();
                            break;
                        default:
                            throw new NoWhenBranchMatchedException();
                    }
                    Alignment alignment = centerEnd;
                    switch (WhenMappings.$EnumSwitchMapping$0[indicator.getGesture().ordinal()]) {
                        case 1:
                            str = "Brillo";
                            break;
                        case 2:
                            str = "Volumen";
                            break;
                        default:
                            throw new NoWhenBranchMatchedException();
                    }
                    String label = str;
                    Modifier modifier$iv = PaddingKt.padding-VpY3zN4$default(SizeKt.fillMaxSize$default(modifier, 0.0f, 1, (Object) null), Dp.constructor-impl(48.0f), 0.0f, 2, (Object) null);
                    MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(alignment, false);
                    int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                    CompositionLocalMap localMap$iv$iv = $composer2.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer2, modifier$iv);
                    factory$iv$iv$iv = ComposeUiNode.Companion.getConstructor();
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
                    SurfaceKt.Surface-T9BRK9s((Modifier) null, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(16.0f)), Color.copy-wmQWz5c$default(Color.Companion.getBlack-0d7_KjU(), 0.82f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0.0f, 0.0f, (BorderStroke) null, ComposableLambdaKt.rememberComposableLambda(-370381691, true, (v2, v3) -> {
                        return PlayerGestureIndicatorOverlay$lambda$1$0(r9, r10, v2, v3);
                    }, $composer2, 54), $composer2, 12583296, 121);
                    $composer2.endNode();
                    if (ComposerKt.isTraceInProgress()) {
                    }
                } else {
                    scopeUpdateScopeEndRestartGroup2 = $composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup2 != null) {
                        Modifier modifier2 = modifier;
                        scopeUpdateScopeEndRestartGroup2.updateScope((v4, v5) -> {
                            return PlayerGestureIndicatorOverlay$lambda$0(r1, r2, r3, r4, v4, v5);
                        });
                        return;
                    }
                    return;
                }
            }
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                Modifier modifier3 = modifier;
                scopeUpdateScopeEndRestartGroup.updateScope((v4, v5) -> {
                    return PlayerGestureIndicatorOverlay$lambda$2(r1, r2, r3, r4, v4, v5);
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
                ComposerKt.traceEventStart(-2096119162, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.player.screen.PlayerGestureIndicatorOverlay (PlayerVerticalGestureControls.kt:152)");
            }
            if (indicator == null) {
                switch (WhenMappings.$EnumSwitchMapping$0[indicator.getGesture().ordinal()]) {
                    case 1:
                        centerEnd = Alignment.Companion.getCenterStart();
                        break;
                    case 2:
                        centerEnd = Alignment.Companion.getCenterEnd();
                        break;
                    default:
                        throw new NoWhenBranchMatchedException();
                }
                Alignment alignment2 = centerEnd;
                switch (WhenMappings.$EnumSwitchMapping$0[indicator.getGesture().ordinal()]) {
                    case 1:
                        str = "Brillo";
                        break;
                    case 2:
                        str = "Volumen";
                        break;
                    default:
                        throw new NoWhenBranchMatchedException();
                }
                String label2 = str;
                Modifier modifier$iv2 = PaddingKt.padding-VpY3zN4$default(SizeKt.fillMaxSize$default(modifier, 0.0f, 1, (Object) null), Dp.constructor-impl(48.0f), 0.0f, 2, (Object) null);
                MeasurePolicy measurePolicy$iv2 = BoxKt.maybeCachedBoxMeasurePolicy(alignment2, false);
                int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv2 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer2, modifier$iv2);
                factory$iv$iv$iv = ComposeUiNode.Companion.getConstructor();
                if (!($composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer2.startReusableNode();
                if ($composer2.getInserting()) {
                    $composer2.createNode(factory$iv$iv$iv);
                } else {
                    $composer2.useNode();
                }
                Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl($composer2);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv2, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv2, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, Integer.valueOf(compositeKeyHash$iv$iv2), ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv2, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv2, ComposeUiNode.Companion.getSetModifier());
                BoxScope boxScope2 = BoxScopeInstance.INSTANCE;
                SurfaceKt.Surface-T9BRK9s((Modifier) null, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(16.0f)), Color.copy-wmQWz5c$default(Color.Companion.getBlack-0d7_KjU(), 0.82f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0.0f, 0.0f, (BorderStroke) null, ComposableLambdaKt.rememberComposableLambda(-370381691, true, (v2, v3) -> {
                    return PlayerGestureIndicatorOverlay$lambda$1$0(r9, r10, v2, v3);
                }, $composer2, 54), $composer2, 12583296, 121);
                $composer2.endNode();
                if (ComposerKt.isTraceInProgress()) {
                }
            } else {
                scopeUpdateScopeEndRestartGroup2 = $composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup2 != null) {
                    Modifier modifier4 = modifier;
                    scopeUpdateScopeEndRestartGroup2.updateScope((v4, v5) -> {
                        return PlayerGestureIndicatorOverlay$lambda$0(r1, r2, r3, r4, v4, v5);
                    });
                    return;
                }
                return;
            }
        }
        scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            Modifier modifier5 = modifier;
            scopeUpdateScopeEndRestartGroup.updateScope((v4, v5) -> {
                return PlayerGestureIndicatorOverlay$lambda$2(r1, r2, r3, r4, v4, v5);
            });
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -370381691, startOffset = 6518, endOffset = 7948)
    @Composable
    private static final Unit PlayerGestureIndicatorOverlay$lambda$1$0(PlayerGestureIndicator $currentIndicator, String $label, Composer $composer, int $changed) throws NoWhenBranchMatchedException {
        ImageVector volumeUp;
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-370381691, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.player.screen.PlayerGestureIndicatorOverlay.<anonymous>.<anonymous> (PlayerVerticalGestureControls.kt:173)");
            }
            Modifier modifier$iv = PaddingKt.padding-VpY3zN4(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(72.0f)), Dp.constructor-impl(6.0f), Dp.constructor-impl(12.0f));
            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getCenterHorizontally();
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(8.0f));
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer, 54);
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
            CompositionLocalMap localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, modifier$iv);
            Function0 factory$iv$iv$iv = ComposeUiNode.Companion.getConstructor();
            if (!($composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer.startReusableNode();
            if ($composer.getInserting()) {
                $composer.createNode(factory$iv$iv$iv);
            } else {
                $composer.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl($composer);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, Integer.valueOf(compositeKeyHash$iv$iv), ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
            ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
            switch (WhenMappings.$EnumSwitchMapping$0[$currentIndicator.getGesture().ordinal()]) {
                case 1:
                    volumeUp = Brightness6Kt.getBrightness6(Icons.Rounded.INSTANCE);
                    break;
                case 2:
                    volumeUp = VolumeUpKt.getVolumeUp(Icons.AutoMirrored.Rounded.INSTANCE);
                    break;
                default:
                    throw new NoWhenBranchMatchedException();
            }
            IconKt.Icon-ww6aTOc(volumeUp, (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(20.0f)), Color.Companion.getWhite-0d7_KjU(), $composer, 3504, 0);
            TextKt.Text-Nvy7gAk($label, (Modifier) null, Color.Companion.getWhite-0d7_KjU(), (TextAutoSize) null, TextUnitKt.getSp(12), (FontStyle) null, FontWeight.Companion.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getClip-gIe3tQ8(), false, 1, 0, (Function1) null, (TextStyle) null, $composer, 1597824, 28032, 233386);
            VerticalGestureProgressIndicator($currentIndicator.getValue(), null, $composer, 0, 2);
            TextKt.Text-Nvy7gAk(MathKt.roundToInt($currentIndicator.getValue() * 100.0f) + "%", (Modifier) null, Color.Companion.getWhite-0d7_KjU(), (TextAutoSize) null, TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 24960, 0, 262122);
            $composer.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x005d  */
    /* JADX WARN: Code duplicated, block: B:22:0x0061  */
    /* JADX WARN: Code duplicated, block: B:25:0x006e  */
    /* JADX WARN: Code duplicated, block: B:27:0x0075  */
    /* JADX WARN: Code duplicated, block: B:30:0x0082  */
    /* JADX WARN: Code duplicated, block: B:33:0x0118  */
    /* JADX WARN: Code duplicated, block: B:36:0x012c  */
    /* JADX WARN: Code duplicated, block: B:37:0x0138  */
    /* JADX WARN: Code duplicated, block: B:41:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:44:0x01dd  */
    /* JADX WARN: Code duplicated, block: B:47:0x01ee A[RETURN] */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -862618077, startOffset = 7978, endOffset = 8542)
    @Composable
    private static final void VerticalGestureProgressIndicator(float progress, Modifier modifier, Composer $composer, int $changed, int i) {
        int i2;
        int i3;
        boolean z;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Function0 factory$iv$iv$iv;
        Composer $composer2 = $composer.startRestartGroup(-862618077);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(progress) ? 4 : 2;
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
                    ComposerKt.traceEventStart(-862618077, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.player.screen.VerticalGestureProgressIndicator (PlayerVerticalGestureControls.kt:215)");
                }
                Modifier modifier$iv = BackgroundKt.background-bw27NRU$default(ClipKt.clip(SizeKt.height-3ABfNKs(SizeKt.width-3ABfNKs(modifier, Dp.constructor-impl(12.0f)), Dp.constructor-impl(112.0f)), RoundedCornerShapeKt.RoundedCornerShape(50)), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.24f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (Shape) null, 2, (Object) null);
                Alignment contentAlignment$iv = Alignment.Companion.getBottomCenter();
                MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
                int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer2, modifier$iv);
                factory$iv$iv$iv = ComposeUiNode.Companion.getConstructor();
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
                BoxKt.Box(BackgroundKt.background-bw27NRU$default(SizeKt.fillMaxHeight(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), RangesKt.coerceIn(progress, 0.0f, 1.0f)), Color.Companion.getWhite-0d7_KjU(), (Shape) null, 2, (Object) null), $composer2, 0);
                $composer2.endNode();
                if (ComposerKt.isTraceInProgress()) {
                }
            }
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                Modifier modifier2 = modifier;
                scopeUpdateScopeEndRestartGroup.updateScope((v4, v5) -> {
                    return VerticalGestureProgressIndicator$lambda$1(r1, r2, r3, r4, v4, v5);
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
                ComposerKt.traceEventStart(-862618077, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.player.screen.VerticalGestureProgressIndicator (PlayerVerticalGestureControls.kt:215)");
            }
            Modifier modifier$iv2 = BackgroundKt.background-bw27NRU$default(ClipKt.clip(SizeKt.height-3ABfNKs(SizeKt.width-3ABfNKs(modifier, Dp.constructor-impl(12.0f)), Dp.constructor-impl(112.0f)), RoundedCornerShapeKt.RoundedCornerShape(50)), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.24f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (Shape) null, 2, (Object) null);
            Alignment contentAlignment$iv2 = Alignment.Companion.getBottomCenter();
            MeasurePolicy measurePolicy$iv2 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv2, false);
            int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv2 = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer2, modifier$iv2);
            factory$iv$iv$iv = ComposeUiNode.Companion.getConstructor();
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                $composer2.createNode(factory$iv$iv$iv);
            } else {
                $composer2.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl($composer2);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv2, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv2, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, Integer.valueOf(compositeKeyHash$iv$iv2), ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv2, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv2, ComposeUiNode.Companion.getSetModifier());
            BoxScope boxScope2 = BoxScopeInstance.INSTANCE;
            BoxKt.Box(BackgroundKt.background-bw27NRU$default(SizeKt.fillMaxHeight(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), RangesKt.coerceIn(progress, 0.0f, 1.0f)), Color.Companion.getWhite-0d7_KjU(), (Shape) null, 2, (Object) null), $composer2, 0);
            $composer2.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            Modifier modifier3 = modifier;
            scopeUpdateScopeEndRestartGroup.updateScope((v4, v5) -> {
                return VerticalGestureProgressIndicator$lambda$1(r1, r2, r3, r4, v4, v5);
            });
        }
    }
}
