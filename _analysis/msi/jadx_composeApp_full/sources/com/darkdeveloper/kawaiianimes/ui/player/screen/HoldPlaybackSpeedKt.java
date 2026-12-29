package com.darkdeveloper.kawaiianimes.ui.player.screen;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.gestures.PressGestureScope;
import androidx.compose.foundation.gestures.TapGestureDetectorKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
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
import androidx.compose.runtime.DisposableEffectResult;
import androidx.compose.runtime.DisposableEffectScope;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.FunctionKeyMeta;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.input.pointer.PointerInputScope;
import androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.semantics.SemanticsModifierKt;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: HoldPlaybackSpeed.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/screen/HoldPlaybackSpeedKt.class */
@Metadata(mv = {2, 4, 0}, k = 2, xi = 48, d1 = {"\u00002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u001al\u0010\u0000\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0016\b\u0002\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u0006\u0018\u00010\n2\u0014\b\u0002\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00030\nH\u0000\u001a)\u0010\r\u001a\u00020\u00062\b\b\u0002\u0010\u000e\u001a\u00020\u0001H\u0007b\u0002\b\u0010b\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0013¢\u0006\u0002\u0010\u000f¨\u0006\u0014²\u0006\u0010\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u008a\u0084\u0002²\u0006\u0010\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u008a\u0084\u0002²\u0006\u0010\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u008a\u0084\u0002²\u0006\u0018\u0010\u0018\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u0006\u0018\u00010\nX\u008a\u0084\u0002²\u0006\u0016\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00030\nX\u008a\u0084\u0002"}, d2 = {"playerTapAndHold", "Landroidx/compose/ui/Modifier;", "enabled", "", "onTap", "Lkotlin/Function0;", "", "onHold", "onRelease", "onSideSeek", "Lkotlin/Function1;", "", "canChainSideSeek", "PlaybackSpeedBoostIndicator", "modifier", "(Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "KawaiiAnimesKMP:composeApp", "tap", "hold", "release", "sideSeek", "canChain"})
@SourceDebugExtension({"SMAP\nHoldPlaybackSpeed.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HoldPlaybackSpeed.kt\ncom/darkdeveloper/kawaiianimes/ui/player/screen/HoldPlaybackSpeedKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 7 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope\n+ 8 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,64:1\n142#2:65\n99#3:66\n97#3,8:67\n106#3:100\n81#4,6:75\n88#4,6:90\n96#4:99\n402#5,9:81\n411#5,3:96\n85#6:101\n85#6:102\n85#6:103\n85#6:104\n85#6:105\n237#7,5:106\n1047#8,6:111\n1047#8,6:117\n*S KotlinDebug\n*F\n+ 1 HoldPlaybackSpeed.kt\ncom/darkdeveloper/kawaiianimes/ui/player/screen/HoldPlaybackSpeedKt\n*L\n59#1:65\n58#1:66\n58#1:67,8\n58#1:100\n58#1:75,6\n58#1:90,6\n58#1:99\n58#1:81,9\n58#1:96,3\n29#1:101\n30#1:102\n31#1:103\n32#1:104\n33#1:105\n35#1:106,5\n35#1:111,6\n36#1:117,6\n*E\n"})
public final class HoldPlaybackSpeedKt {
    private static /* synthetic */ Modifier playerTapAndHold$default$44163f69(Modifier modifier, boolean z, Function0 function0, Function0 function1, Function0 function2, Function1 function3, Function1 function4, int i) {
        if ((i & 16) != 0) {
            function3 = null;
        }
        if ((i & 32) != 0) {
            function4 = (v0) -> {
                return playerTapAndHold$lambda$0(v0);
            };
        }
        return playerTapAndHold(modifier, z, function0, function1, function2, function3, function4);
    }

    private static final boolean playerTapAndHold$lambda$0(long it) {
        return false;
    }

    public static final Modifier playerTapAndHold(Modifier $this$playerTapAndHold, boolean enabled, Function0<Unit> function0, Function0<Unit> function1, Function0<Unit> function2, Function1<? super Long, Unit> function3, Function1<? super Long, Boolean> function4) {
        Intrinsics.checkNotNullParameter($this$playerTapAndHold, "<this>");
        Intrinsics.checkNotNullParameter(function0, "onTap");
        Intrinsics.checkNotNullParameter(function1, "onHold");
        Intrinsics.checkNotNullParameter(function2, "onRelease");
        Intrinsics.checkNotNullParameter(function4, "canChainSideSeek");
        return ComposedModifierKt.composed$default($this$playerTapAndHold, (Function1) null, (v6, v7, v8) -> {
            return playerTapAndHold$lambda$1(r2, r3, r4, r5, r6, r7, v6, v7, v8);
        }, 1, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Function0<Unit> playerTapAndHold$lambda$1$0(State<? extends Function0<Unit>> state) {
        return (Function0) state.getValue();
    }

    @FunctionKeyMeta(key = -151170608, startOffset = 1135, endOffset = 2328)
    @Composable
    private static final Modifier playerTapAndHold$lambda$1(Function0 $onTap, Function0 $onHold, Function0 $onRelease, Function1 $onSideSeek, Function1 $canChainSideSeek, final boolean $enabled, Modifier $this$composed, Composer $composer, int $changed) {
        Object obj;
        Object obj2;
        Object obj3;
        Intrinsics.checkNotNullParameter($this$composed, "$this$composed");
        $composer.startReplaceGroup(-151170608);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-151170608, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.player.screen.playerTapAndHold.<anonymous> (HoldPlaybackSpeed.kt:28)");
        }
        final State tap$delegate = SnapshotStateKt.rememberUpdatedState($onTap, $composer, 0);
        final State hold$delegate = SnapshotStateKt.rememberUpdatedState($onHold, $composer, 0);
        final State release$delegate = SnapshotStateKt.rememberUpdatedState($onRelease, $composer, 0);
        final State sideSeek$delegate = SnapshotStateKt.rememberUpdatedState($onSideSeek, $composer, 0);
        final State canChain$delegate = SnapshotStateKt.rememberUpdatedState($canChainSideSeek, $composer, 0);
        final boolean doubleTapEnabled = $onSideSeek != null;
        Object it$iv = Unit.INSTANCE;
        boolean invalid$iv = $composer.changed(release$delegate);
        Object it$iv2 = $composer.rememberedValue();
        if (invalid$iv || it$iv2 == Composer.Companion.getEmpty()) {
            Object value$iv = (v1) -> {
                return playerTapAndHold$lambda$1$5$0(r0, v1);
            };
            it$iv = it$iv;
            $composer.updateRememberedValue(value$iv);
            obj = value$iv;
        } else {
            obj = it$iv2;
        }
        EffectsKt.DisposableEffect(it$iv, (Function1) obj, $composer, 6);
        Modifier modifier = $this$composed;
        boolean z = false;
        boolean invalid$iv2 = $composer.changed(tap$delegate);
        Object it$iv3 = $composer.rememberedValue();
        if (invalid$iv2 || it$iv3 == Composer.Companion.getEmpty()) {
            Object it$iv4 = (v1) -> {
                return playerTapAndHold$lambda$1$6$0(r0, v1);
            };
            modifier = modifier;
            z = false;
            $composer.updateRememberedValue(it$iv4);
            obj2 = it$iv4;
        } else {
            obj2 = it$iv3;
        }
        Modifier modifierSemantics$default = SemanticsModifierKt.semantics$default(modifier, z, (Function1) obj2, 1, (Object) null);
        Boolean boolValueOf = Boolean.valueOf($enabled);
        Object it$iv5 = Boolean.valueOf(doubleTapEnabled);
        boolean invalid$iv3 = $composer.changed(doubleTapEnabled) | $composer.changed(sideSeek$delegate) | $composer.changed(tap$delegate) | $composer.changed($enabled) | $composer.changed(hold$delegate) | $composer.changed(release$delegate) | $composer.changed(canChain$delegate);
        Object it$iv6 = $composer.rememberedValue();
        if (invalid$iv3 || it$iv6 == Composer.Companion.getEmpty()) {
            Object value$iv2 = (PointerInputEventHandler) new PointerInputEventHandler() { // from class: com.darkdeveloper.kawaiianimes.ui.player.screen.HoldPlaybackSpeedKt$playerTapAndHold$2$3$1
                /* JADX WARN: Type inference failed for: r0v6, types: [float, long] */
                private static final Unit invoke$lambda$2(PointerInputScope $this_pointerInput, State $sideSeek$delegate, State $canChain$delegate, State $tap$delegate, Offset position) {
                    ?? IntBitsToFloat = Float.intBitsToFloat((int) (position.unbox-impl() >> 32));
                    $this_pointerInput.getSize-YbymL2g();
                    Long delta = TouchSeekFeedbackKt.lateralTouchSeekDelta(IntBitsToFloat, (int) (IntBitsToFloat >> 32));
                    Function1 seek = HoldPlaybackSpeedKt.access$playerTapAndHold$lambda$1$3($sideSeek$delegate);
                    if (seek == null || delta == null || !((Boolean) HoldPlaybackSpeedKt.access$playerTapAndHold$lambda$1$4($canChain$delegate).invoke(delta)).booleanValue()) {
                        HoldPlaybackSpeedKt.playerTapAndHold$lambda$1$0($tap$delegate).invoke();
                    } else {
                        seek.invoke(delta);
                    }
                    return Unit.INSTANCE;
                }

                public final Object invoke(PointerInputScope $this$invoke, Continuation<? super Unit> continuation) {
                    Function1 function1;
                    Function1 function2;
                    if (doubleTapEnabled) {
                        State<Function1<Long, Unit>> state = sideSeek$delegate;
                        State<Function0<Unit>> state2 = tap$delegate;
                        function1 = (v3) -> {
                            return invoke$lambda$0(r0, r1, r2, v3);
                        };
                    } else {
                        function1 = null;
                    }
                    Function1 function3 = function1;
                    if ($enabled) {
                        State<Function0<Unit>> state3 = hold$delegate;
                        function2 = (v1) -> {
                            return invoke$lambda$1(r0, v1);
                        };
                    } else {
                        function2 = null;
                    }
                    AnonymousClass3 anonymousClass3 = new AnonymousClass3(release$delegate, null);
                    State<Function1<Long, Unit>> state4 = sideSeek$delegate;
                    State<Function1<Long, Boolean>> state5 = canChain$delegate;
                    State<Function0<Unit>> state6 = tap$delegate;
                    Object objDetectTapGestures = TapGestureDetectorKt.detectTapGestures($this$invoke, function3, function2, anonymousClass3, (v4) -> {
                        return invoke$lambda$2(r4, r5, r6, r7, v4);
                    }, continuation);
                    return objDetectTapGestures == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDetectTapGestures : Unit.INSTANCE;
                }

                /* JADX WARN: Type inference failed for: r0v6, types: [float, long] */
                private static final Unit invoke$lambda$0(PointerInputScope $this_pointerInput, State $sideSeek$delegate, State $tap$delegate, Offset position) {
                    ?? IntBitsToFloat = Float.intBitsToFloat((int) (position.unbox-impl() >> 32));
                    $this_pointerInput.getSize-YbymL2g();
                    Long delta = TouchSeekFeedbackKt.lateralTouchSeekDelta(IntBitsToFloat, (int) (IntBitsToFloat >> 32));
                    Function1 seek = HoldPlaybackSpeedKt.access$playerTapAndHold$lambda$1$3($sideSeek$delegate);
                    if (seek == null || delta == null) {
                        HoldPlaybackSpeedKt.playerTapAndHold$lambda$1$0($tap$delegate).invoke();
                    } else {
                        seek.invoke(delta);
                    }
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.player.screen.HoldPlaybackSpeedKt$playerTapAndHold$2$3$1$3, reason: invalid class name */
                /* JADX INFO: compiled from: HoldPlaybackSpeed.kt */
                /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/screen/HoldPlaybackSpeedKt$playerTapAndHold$2$3$1$3.class */
                @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\n"}, d2 = {"<anonymous>", "", "Landroidx/compose/foundation/gestures/PressGestureScope;", "it", "Landroidx/compose/ui/geometry/Offset;"})
                @DebugMetadata(f = "HoldPlaybackSpeed.kt", l = {51}, nl = {-1}, i = {0}, s = {"L$0"}, n = {"$this$detectTapGestures"}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.player.screen.HoldPlaybackSpeedKt$playerTapAndHold$2$3$1$3", v = 2)
                static final class AnonymousClass3 extends SuspendLambda implements Function3<PressGestureScope, Offset, Continuation<? super Unit>, Object> {
                    private int label;
                    private /* synthetic */ Object L$0;
                    private /* synthetic */ State<Function0<Unit>> $release$delegate;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    AnonymousClass3(State<? extends Function0<Unit>> state, Continuation<? super AnonymousClass3> continuation) {
                        super(3, continuation);
                        this.$release$delegate = state;
                    }

                    /* JADX INFO: renamed from: invoke-d-4ec7I$41215bfe, reason: not valid java name */
                    private Object m1505invoked4ec7I$41215bfe(PressGestureScope p1, Continuation<? super Unit> continuation) {
                        AnonymousClass3 anonymousClass3 = new AnonymousClass3(this.$release$delegate, continuation);
                        anonymousClass3.L$0 = p1;
                        return anonymousClass3.invokeSuspend(Unit.INSTANCE);
                    }

                    public final Object invokeSuspend(Object $result) {
                        Object objTryAwaitRelease;
                        PressGestureScope $this$detectTapGestures = (PressGestureScope) this.L$0;
                        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        try {
                            switch (this.label) {
                                case 0:
                                    ResultKt.throwOnFailure($result);
                                    this.L$0 = SpillingKt.nullOutSpilledVariable($this$detectTapGestures);
                                    this.label = 1;
                                    objTryAwaitRelease = $this$detectTapGestures.tryAwaitRelease((Continuation) this);
                                    if (objTryAwaitRelease == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    break;
                                case 1:
                                    ResultKt.throwOnFailure($result);
                                    objTryAwaitRelease = $result;
                                    break;
                                default:
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            ((Boolean) objTryAwaitRelease).booleanValue();
                            HoldPlaybackSpeedKt.access$playerTapAndHold$lambda$1$2(this.$release$delegate).invoke();
                            return Unit.INSTANCE;
                        } catch (Throwable th) {
                            HoldPlaybackSpeedKt.access$playerTapAndHold$lambda$1$2(this.$release$delegate).invoke();
                            throw th;
                        }
                    }

                    public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                        ((Offset) p2).unbox-impl();
                        AnonymousClass3 anonymousClass3 = new AnonymousClass3(this.$release$delegate, (Continuation) p3);
                        anonymousClass3.L$0 = (PressGestureScope) p1;
                        return anonymousClass3.invokeSuspend(Unit.INSTANCE);
                    }
                }

                private static final Unit invoke$lambda$1(State $hold$delegate, Offset it) {
                    HoldPlaybackSpeedKt.access$playerTapAndHold$lambda$1$1($hold$delegate).invoke();
                    return Unit.INSTANCE;
                }
            };
            modifierSemantics$default = modifierSemantics$default;
            boolValueOf = boolValueOf;
            it$iv5 = it$iv5;
            $composer.updateRememberedValue(value$iv2);
            obj3 = value$iv2;
        } else {
            obj3 = it$iv6;
        }
        Modifier modifierPointerInput = SuspendingPointerInputFilterKt.pointerInput(modifierSemantics$default, boolValueOf, it$iv5, (PointerInputEventHandler) obj3);
        $composer.endReplaceGroup();
        return modifierPointerInput;
    }

    private static final Function0<Unit> playerTapAndHold$lambda$1$1(State<? extends Function0<Unit>> state) {
        return (Function0) state.getValue();
    }

    private static final Function0<Unit> playerTapAndHold$lambda$1$2(State<? extends Function0<Unit>> state) {
        return (Function0) state.getValue();
    }

    private static final Function1<Long, Unit> playerTapAndHold$lambda$1$3(State<? extends Function1<? super Long, Unit>> state) {
        return (Function1) state.getValue();
    }

    private static final Function1<Long, Boolean> playerTapAndHold$lambda$1$4(State<? extends Function1<? super Long, Boolean>> state) {
        return (Function1) state.getValue();
    }

    private static final boolean playerTapAndHold$lambda$1$6$0$0(State $tap$delegate) {
        playerTapAndHold$lambda$1$0($tap$delegate).invoke();
        return true;
    }

    private static final Unit playerTapAndHold$lambda$1$6$0(State $tap$delegate, SemanticsPropertyReceiver $this$semantics) {
        Intrinsics.checkNotNullParameter($this$semantics, "$this$semantics");
        SemanticsPropertiesKt.onClick$default($this$semantics, (String) null, () -> {
            return playerTapAndHold$lambda$1$6$0$0(r2);
        }, 1, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x003d  */
    /* JADX WARN: Code duplicated, block: B:15:0x0041  */
    /* JADX WARN: Code duplicated, block: B:18:0x004e  */
    /* JADX WARN: Code duplicated, block: B:20:0x0054  */
    /* JADX WARN: Code duplicated, block: B:23:0x0061  */
    /* JADX WARN: Code duplicated, block: B:26:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:29:0x0111  */
    /* JADX WARN: Code duplicated, block: B:30:0x011d  */
    /* JADX WARN: Code duplicated, block: B:34:0x01d5  */
    /* JADX WARN: Code duplicated, block: B:37:0x01e5  */
    /* JADX WARN: Code duplicated, block: B:40:0x01f4 A[RETURN] */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 1084434395, startOffset = 2342, endOffset = 2722)
    @Composable
    private static void PlaybackSpeedBoostIndicator(Modifier modifier, Composer $composer, int $changed, int i) {
        int i2;
        int i3;
        boolean z;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Function0 factory$iv$iv$iv;
        Composer $composer2 = $composer.startRestartGroup(1084434395);
        int $dirty = $changed;
        if ((i & 1) == 0) {
            if (($changed & 6) == 0) {
                i2 = $dirty;
                i3 = $composer2.changed(modifier) ? 4 : 2;
            }
            if (($dirty & 3) != 2) {
                z = true;
            } else {
                z = false;
            }
            if ($composer2.shouldExecute(z, $dirty & 1)) {
                $composer2.skipToGroupEnd();
            } else {
                if ((i & 1) != 0) {
                    modifier = (Modifier) Modifier.Companion;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1084434395, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.player.screen.PlaybackSpeedBoostIndicator (HoldPlaybackSpeed.kt:56)");
                }
                Modifier modifier$iv = PaddingKt.padding-VpY3zN4(BackgroundKt.background-bw27NRU(modifier, Color.copy-wmQWz5c$default(Color.Companion.getBlack-0d7_KjU(), 0.8f, 0.0f, 0.0f, 0.0f, 14, (Object) null), RoundedCornerShapeKt.getCircleShape()), Dp.constructor-impl(18.0f), Dp.constructor-impl(9.0f));
                Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(8.0f));
                Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getTop();
                MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer2, 6);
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
                RowScope rowScope = RowScopeInstance.INSTANCE;
                TextKt.Text-Nvy7gAk("2×", (Modifier) null, Color.Companion.getWhite-0d7_KjU(), (TextAutoSize) null, 0L, (FontStyle) null, FontWeight.Companion.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 1573254, 0, 262074);
                TextKt.Text-Nvy7gAk("Suelta para volver", (Modifier) null, Color.Companion.getWhite-0d7_KjU(), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 390, 0, 262138);
                $composer2.endNode();
                if (ComposerKt.isTraceInProgress()) {
                }
            }
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                Modifier modifier2 = modifier;
                scopeUpdateScopeEndRestartGroup.updateScope((v3, v4) -> {
                    return PlaybackSpeedBoostIndicator$lambda$1(r1, r2, r3, v3, v4);
                });
            }
        }
        i2 = $dirty;
        i3 = 6;
        $dirty = i2 | i3;
        if (($dirty & 3) != 2) {
            z = true;
        } else {
            z = false;
        }
        if ($composer2.shouldExecute(z, $dirty & 1)) {
            $composer2.skipToGroupEnd();
        } else {
            if ((i & 1) != 0) {
                modifier = (Modifier) Modifier.Companion;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1084434395, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.player.screen.PlaybackSpeedBoostIndicator (HoldPlaybackSpeed.kt:56)");
            }
            Modifier modifier$iv2 = PaddingKt.padding-VpY3zN4(BackgroundKt.background-bw27NRU(modifier, Color.copy-wmQWz5c$default(Color.Companion.getBlack-0d7_KjU(), 0.8f, 0.0f, 0.0f, 0.0f, 14, (Object) null), RoundedCornerShapeKt.getCircleShape()), Dp.constructor-impl(18.0f), Dp.constructor-impl(9.0f));
            Arrangement.Horizontal horizontalArrangement$iv2 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(8.0f));
            Alignment.Vertical verticalAlignment$iv2 = Alignment.Companion.getTop();
            MeasurePolicy measurePolicy$iv2 = RowKt.rowMeasurePolicy(horizontalArrangement$iv2, verticalAlignment$iv2, $composer2, 6);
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
            RowScope rowScope2 = RowScopeInstance.INSTANCE;
            TextKt.Text-Nvy7gAk("2×", (Modifier) null, Color.Companion.getWhite-0d7_KjU(), (TextAutoSize) null, 0L, (FontStyle) null, FontWeight.Companion.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 1573254, 0, 262074);
            TextKt.Text-Nvy7gAk("Suelta para volver", (Modifier) null, Color.Companion.getWhite-0d7_KjU(), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 390, 0, 262138);
            $composer2.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            Modifier modifier3 = modifier;
            scopeUpdateScopeEndRestartGroup.updateScope((v3, v4) -> {
                return PlaybackSpeedBoostIndicator$lambda$1(r1, r2, r3, v3, v4);
            });
        }
    }

    private static final DisposableEffectResult playerTapAndHold$lambda$1$5$0(final State $release$delegate, DisposableEffectScope $this$DisposableEffect) {
        Intrinsics.checkNotNullParameter($this$DisposableEffect, "$this$DisposableEffect");
        return new DisposableEffectResult() { // from class: com.darkdeveloper.kawaiianimes.ui.player.screen.HoldPlaybackSpeedKt$playerTapAndHold$lambda$1$5$0$$inlined$onDispose$1
            public final void dispose() {
                HoldPlaybackSpeedKt.access$playerTapAndHold$lambda$1$2($release$delegate).invoke();
            }
        };
    }

    /* JADX WARN: Code duplicated, block: B:14:0x004a  */
    /* JADX WARN: Code duplicated, block: B:15:0x004e  */
    /* JADX WARN: Code duplicated, block: B:18:0x005b  */
    /* JADX WARN: Code duplicated, block: B:20:0x0061  */
    /* JADX WARN: Code duplicated, block: B:23:0x006e  */
    /* JADX WARN: Code duplicated, block: B:26:0x010a  */
    /* JADX WARN: Code duplicated, block: B:29:0x011e  */
    /* JADX WARN: Code duplicated, block: B:30:0x012a  */
    /* JADX WARN: Code duplicated, block: B:34:0x01e2  */
    /* JADX WARN: Code duplicated, block: B:37:0x01f2  */
    private static final Unit PlaybackSpeedBoostIndicator$lambda$1(Modifier $modifier, int $$changed, int $$default, Composer $composer, int $force) {
        int i;
        int i2;
        boolean z;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Function0 constructor;
        int iUpdateChangedFlags = RecomposeScopeImplKt.updateChangedFlags($$changed | 1);
        Modifier modifier = $modifier;
        Composer composerStartRestartGroup = $composer.startRestartGroup(1084434395);
        int i3 = iUpdateChangedFlags;
        if (($$default & 1) == 0) {
            if ((iUpdateChangedFlags & 6) == 0) {
                i = i3;
                i2 = composerStartRestartGroup.changed(modifier) ? 4 : 2;
            }
            if ((i3 & 3) != 2) {
                z = true;
            } else {
                z = false;
            }
            if (composerStartRestartGroup.shouldExecute(z, i3 & 1)) {
                if (($$default & 1) != 0) {
                    modifier = (Modifier) Modifier.Companion;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1084434395, i3, -1, "com.darkdeveloper.kawaiianimes.ui.player.screen.PlaybackSpeedBoostIndicator (HoldPlaybackSpeed.kt:56)");
                }
                Modifier modifier2 = PaddingKt.padding-VpY3zN4(BackgroundKt.background-bw27NRU(modifier, Color.copy-wmQWz5c$default(Color.Companion.getBlack-0d7_KjU(), 0.8f, 0.0f, 0.0f, 0.0f, 14, (Object) null), RoundedCornerShapeKt.getCircleShape()), Dp.constructor-impl(18.0f), Dp.constructor-impl(9.0f));
                MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(8.0f)), Alignment.Companion.getTop(), composerStartRestartGroup, 6);
                int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifier2);
                constructor = ComposeUiNode.Companion.getConstructor();
                if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                    composerStartRestartGroup.createNode(constructor);
                } else {
                    composerStartRestartGroup.useNode();
                }
                Composer composer = Updater.constructor-impl(composerStartRestartGroup);
                Updater.set-impl(composer, measurePolicyRowMeasurePolicy, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl(composer, currentCompositionLocalMap, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl(composer, Integer.valueOf(iHashCode), ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl(composer, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl(composer, modifierMaterializeModifier, ComposeUiNode.Companion.getSetModifier());
                RowScope rowScope = RowScopeInstance.INSTANCE;
                TextKt.Text-Nvy7gAk("2×", (Modifier) null, Color.Companion.getWhite-0d7_KjU(), (TextAutoSize) null, 0L, (FontStyle) null, FontWeight.Companion.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, composerStartRestartGroup, 1573254, 0, 262074);
                TextKt.Text-Nvy7gAk("Suelta para volver", (Modifier) null, Color.Companion.getWhite-0d7_KjU(), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, composerStartRestartGroup, 390, 0, 262138);
                composerStartRestartGroup.endNode();
                if (ComposerKt.isTraceInProgress()) {
                }
            } else {
                composerStartRestartGroup.skipToGroupEnd();
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                Modifier modifier3 = modifier;
                scopeUpdateScopeEndRestartGroup.updateScope((v3, v4) -> {
                    return PlaybackSpeedBoostIndicator$lambda$1(r1, r2, r3, v3, v4);
                });
            }
            return Unit.INSTANCE;
        }
        i = i3;
        i2 = 6;
        i3 = i | i2;
        if ((i3 & 3) != 2) {
            z = true;
        } else {
            z = false;
        }
        if (composerStartRestartGroup.shouldExecute(z, i3 & 1)) {
            if (($$default & 1) != 0) {
                modifier = (Modifier) Modifier.Companion;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1084434395, i3, -1, "com.darkdeveloper.kawaiianimes.ui.player.screen.PlaybackSpeedBoostIndicator (HoldPlaybackSpeed.kt:56)");
            }
            Modifier modifier4 = PaddingKt.padding-VpY3zN4(BackgroundKt.background-bw27NRU(modifier, Color.copy-wmQWz5c$default(Color.Companion.getBlack-0d7_KjU(), 0.8f, 0.0f, 0.0f, 0.0f, 14, (Object) null), RoundedCornerShapeKt.getCircleShape()), Dp.constructor-impl(18.0f), Dp.constructor-impl(9.0f));
            MeasurePolicy measurePolicyRowMeasurePolicy2 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(8.0f)), Alignment.Companion.getTop(), composerStartRestartGroup, 6);
            int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifier4);
            constructor = ComposeUiNode.Companion.getConstructor();
            if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composer2 = Updater.constructor-impl(composerStartRestartGroup);
            Updater.set-impl(composer2, measurePolicyRowMeasurePolicy2, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl(composer2, currentCompositionLocalMap2, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl(composer2, Integer.valueOf(iHashCode2), ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl(composer2, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl(composer2, modifierMaterializeModifier2, ComposeUiNode.Companion.getSetModifier());
            RowScope rowScope2 = RowScopeInstance.INSTANCE;
            TextKt.Text-Nvy7gAk("2×", (Modifier) null, Color.Companion.getWhite-0d7_KjU(), (TextAutoSize) null, 0L, (FontStyle) null, FontWeight.Companion.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, composerStartRestartGroup, 1573254, 0, 262074);
            TextKt.Text-Nvy7gAk("Suelta para volver", (Modifier) null, Color.Companion.getWhite-0d7_KjU(), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, composerStartRestartGroup, 390, 0, 262138);
            composerStartRestartGroup.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            Modifier modifier5 = modifier;
            scopeUpdateScopeEndRestartGroup.updateScope((v3, v4) -> {
                return PlaybackSpeedBoostIndicator$lambda$1(r1, r2, r3, v3, v4);
            });
        }
        return Unit.INSTANCE;
    }

    public static final /* synthetic */ Function0 access$playerTapAndHold$lambda$1$2(State $release$delegate) {
        return (Function0) $release$delegate.getValue();
    }

    public static final /* synthetic */ Function1 access$playerTapAndHold$lambda$1$3(State $sideSeek$delegate) {
        return (Function1) $sideSeek$delegate.getValue();
    }

    public static final /* synthetic */ Function0 access$playerTapAndHold$lambda$1$1(State $hold$delegate) {
        return (Function0) $hold$delegate.getValue();
    }

    public static final /* synthetic */ Function1 access$playerTapAndHold$lambda$1$4(State $canChain$delegate) {
        return (Function1) $canChain$delegate.getValue();
    }
}
