package com.darkdeveloper.kawaiianimes.ui.util;

import androidx.compose.animation.core.AnimationSpec;
import androidx.compose.foundation.FocusableKt;
import androidx.compose.foundation.ScrollState;
import androidx.compose.foundation.gestures.ScrollExtensionsKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.foundation.lazy.grid.LazyGridState;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.internal.FunctionKeyMeta;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.focus.FocusRequester;
import androidx.compose.ui.focus.FocusRequesterModifierKt;
import androidx.compose.ui.input.key.Key;
import androidx.compose.ui.input.key.KeyEvent;
import androidx.compose.ui.input.key.KeyEventType;
import androidx.compose.ui.input.key.KeyEvent_desktopKt;
import androidx.compose.ui.input.key.KeyInputModifierKt;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;

/* JADX INFO: compiled from: DesktopKeyboardScroll.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/util/DesktopKeyboardScrollKt.class */
@Metadata(mv = {2, 4, 0}, k = 2, xi = 48, d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\u001aj\u0010\u0000\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032%\b\u0002\u0010\u0004\u001a\u001f\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\n\u0018\u00010\u00052\b\b\u0002\u0010\u000b\u001a\u00020\f2%\b\u0002\u0010\r\u001a\u001f\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\f\u0018\u00010\u0005\u001a.\u0010\u0000\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00062\b\b\u0002\u0010\u0011\u001a\u00020\f2\b\b\u0002\u0010\u000b\u001a\u00020\f\u001a$\u0010\u0000\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\u00062\b\b\u0002\u0010\u000b\u001a\u00020\f¨\u0006\u0014"}, d2 = {"desktopKeyboardScroll", "Landroidx/compose/ui/Modifier;", "scrollState", "Landroidx/compose/foundation/ScrollState;", "onHorizontalScroll", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "direction", "", "requestFocusOnMount", "", "onVerticalStep", "listState", "Landroidx/compose/foundation/lazy/LazyListState;", "itemCount", "horizontal", "gridState", "Landroidx/compose/foundation/lazy/grid/LazyGridState;", "KawaiiAnimesKMP:composeApp"})
@SourceDebugExtension({"SMAP\nDesktopKeyboardScroll.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DesktopKeyboardScroll.kt\ncom/darkdeveloper/kawaiianimes/ui/util/DesktopKeyboardScrollKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Effects.kt\nandroidx/compose/runtime/EffectsKt\n+ 4 Effects.kt\nandroidx/compose/runtime/EffectsKt$rememberCoroutineScope$1\n+ 5 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 6 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 7 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,188:1\n1047#2,6:189\n1047#2,3:202\n1050#2,3:206\n1047#2,6:212\n1047#2,6:218\n1047#2,6:224\n1047#2,3:237\n1050#2,3:241\n1047#2,6:246\n1047#2,6:252\n1047#2,6:258\n1047#2,3:271\n1050#2,3:275\n1047#2,6:280\n1047#2,6:286\n869#3:195\n866#3,6:196\n869#3:230\n866#3,6:231\n869#3:264\n866#3,6:265\n867#4:205\n867#4:240\n867#4:274\n75#5:209\n75#5:244\n75#5:278\n1#6:210\n142#7:211\n142#7:245\n142#7:279\n*S KotlinDebug\n*F\n+ 1 DesktopKeyboardScroll.kt\ncom/darkdeveloper/kawaiianimes/ui/util/DesktopKeyboardScrollKt\n*L\n31#1:189,6\n32#1:202,3\n32#1:206,3\n37#1:212,6\n44#1:218,6\n86#1:224,6\n87#1:237,3\n87#1:241,3\n91#1:246,6\n98#1:252,6\n143#1:258,6\n144#1:271,3\n144#1:275,3\n148#1:280,6\n155#1:286,6\n32#1:195\n32#1:196,6\n87#1:230\n87#1:231,6\n144#1:264\n144#1:265,6\n32#1:205\n87#1:240\n144#1:274\n35#1:209\n89#1:244\n146#1:278\n35#1:211\n89#1:245\n146#1:279\n*E\n"})
public final class DesktopKeyboardScrollKt {
    public static /* synthetic */ Modifier desktopKeyboardScroll$default$412f3576(Modifier modifier, ScrollState scrollState, Function1 function1, boolean z, Function1 function2, int i) {
        Function1 function3 = null;
        Intrinsics.checkNotNullParameter(modifier, "<this>");
        Intrinsics.checkNotNullParameter(scrollState, "scrollState");
        return ComposedModifierKt.composed$default(modifier, (Function1) null, (v4, v5, v6) -> {
            return desktopKeyboardScroll$lambda$0(r2, r3, r4, r5, v4, v5, v6);
        }, 1, (Object) null);
    }

    private static Modifier desktopKeyboardScroll(Modifier $this$desktopKeyboardScroll, ScrollState scrollState, Function1<? super Integer, Unit> function1, boolean requestFocusOnMount, Function1<? super Integer, Boolean> function2) {
        Intrinsics.checkNotNullParameter($this$desktopKeyboardScroll, "<this>");
        Intrinsics.checkNotNullParameter(scrollState, "scrollState");
        return ComposedModifierKt.composed$default($this$desktopKeyboardScroll, (Function1) null, (v4, v5, v6) -> {
            return desktopKeyboardScroll$lambda$0(r2, r3, r4, r5, v4, v5, v6);
        }, 1, (Object) null);
    }

    @FunctionKeyMeta(key = 2122609198, startOffset = 1252, endOffset = 3325)
    @Composable
    private static final Modifier desktopKeyboardScroll$lambda$0(Function1 $onHorizontalScroll, Function1 $onVerticalStep, boolean $requestFocusOnMount, final ScrollState $scrollState, Modifier $this$composed, Composer $composer, int $changed) {
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        Intrinsics.checkNotNullParameter($this$composed, "$this$composed");
        $composer.startReplaceGroup(2122609198);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(2122609198, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.util.desktopKeyboardScroll.<anonymous> (DesktopKeyboardScroll.kt:30)");
        }
        Object objRememberedValue = $composer.rememberedValue();
        if (objRememberedValue == Composer.Companion.getEmpty()) {
            Object value$iv = new FocusRequester();
            $composer.updateRememberedValue(value$iv);
            obj = value$iv;
        } else {
            obj = objRememberedValue;
        }
        FocusRequester focusRequester = (FocusRequester) obj;
        Object it$iv$iv = $composer.rememberedValue();
        if (it$iv$iv == Composer.Companion.getEmpty()) {
            Object value$iv$iv = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, $composer);
            $composer.updateRememberedValue(value$iv$iv);
            obj2 = value$iv$iv;
        } else {
            obj2 = it$iv$iv;
        }
        final CoroutineScope scope = (CoroutineScope) obj2;
        final State currentHorizontalScroll = SnapshotStateKt.rememberUpdatedState($onHorizontalScroll, $composer, 0);
        final State currentVerticalStep = SnapshotStateKt.rememberUpdatedState($onVerticalStep, $composer, 0);
        CompositionLocal this_$iv = CompositionLocalsKt.getLocalDensity();
        final float linePx = ((Density) $composer.consume(this_$iv)).toPx-0680j_4(Dp.constructor-impl(72.0f));
        Object it$iv = Unit.INSTANCE;
        boolean invalid$iv = $composer.changed($requestFocusOnMount);
        Object it$iv2 = $composer.rememberedValue();
        if (invalid$iv || it$iv2 == Composer.Companion.getEmpty()) {
            Object value$iv2 = (Function2) new DesktopKeyboardScrollKt$desktopKeyboardScroll$1$1$1($requestFocusOnMount, focusRequester, null);
            it$iv = it$iv;
            $composer.updateRememberedValue(value$iv2);
            obj3 = value$iv2;
        } else {
            obj3 = it$iv2;
        }
        EffectsKt.LaunchedEffect(it$iv, (Function2) obj3, $composer, 6);
        Modifier modifier = $this$composed;
        boolean invalid$iv2 = $composer.changed(currentHorizontalScroll) | $composer.changed(currentVerticalStep) | $composer.changed(linePx) | $composer.changed($scrollState) | $composer.changedInstance(scope);
        Object it$iv3 = $composer.rememberedValue();
        if (invalid$iv2 || it$iv3 == Composer.Companion.getEmpty()) {
            Object value$iv3 = (Function1) new Function1<KeyEvent, Boolean>() { // from class: com.darkdeveloper.kawaiianimes.ui.util.DesktopKeyboardScrollKt$desktopKeyboardScroll$1$2$1
                /* JADX INFO: renamed from: invoke-ZmokQxo, reason: not valid java name */
                private Boolean m1906invokeZmokQxo(Object event) {
                    float maxValue;
                    Intrinsics.checkNotNullParameter(event, "event");
                    if (!KeyEventType.equals-impl0(KeyEvent_desktopKt.getType-ZmokQxo(event), KeyEventType.Companion.getKeyDown-CS__XNY())) {
                        return Boolean.FALSE;
                    }
                    long j = KeyEvent_desktopKt.getKey-ZmokQxo(event);
                    if (Key.equals-impl0(j, Key.Companion.getDirectionLeft-EK5gGoQ())) {
                        Function1 function1 = (Function1) currentHorizontalScroll.getValue();
                        if (function1 == null) {
                            return Boolean.FALSE;
                        }
                        function1.invoke(-1);
                        return Boolean.TRUE;
                    }
                    if (Key.equals-impl0(j, Key.Companion.getDirectionRight-EK5gGoQ())) {
                        Function1 function2 = (Function1) currentHorizontalScroll.getValue();
                        if (function2 == null) {
                            return Boolean.FALSE;
                        }
                        function2.invoke(1);
                        return Boolean.TRUE;
                    }
                    if (Key.equals-impl0(j, Key.Companion.getDirectionUp-EK5gGoQ())) {
                        Function1 function3 = (Function1) currentVerticalStep.getValue();
                        boolean z = function3 != null && ((Boolean) function3.invoke(-1)).booleanValue();
                        if (z) {
                            return Boolean.TRUE;
                        }
                    } else if (Key.equals-impl0(j, Key.Companion.getDirectionDown-EK5gGoQ())) {
                        Function1 function4 = (Function1) currentVerticalStep.getValue();
                        boolean z2 = function4 != null && ((Boolean) function4.invoke(1)).booleanValue();
                        if (z2) {
                            return Boolean.TRUE;
                        }
                    }
                    long j2 = KeyEvent_desktopKt.getKey-ZmokQxo(event);
                    if (Key.equals-impl0(j2, Key.Companion.getDirectionUp-EK5gGoQ())) {
                        maxValue = -linePx;
                    } else if (Key.equals-impl0(j2, Key.Companion.getDirectionDown-EK5gGoQ())) {
                        maxValue = linePx;
                    } else if (Key.equals-impl0(j2, Key.Companion.getPageUp-EK5gGoQ())) {
                        maxValue = (-$scrollState.getViewportSize()) * 0.85f;
                    } else if (Key.equals-impl0(j2, Key.Companion.getPageDown-EK5gGoQ())) {
                        maxValue = $scrollState.getViewportSize() * 0.85f;
                    } else if (Key.equals-impl0(j2, Key.Companion.getMoveHome-EK5gGoQ())) {
                        maxValue = -$scrollState.getValue();
                    } else {
                        if (!Key.equals-impl0(j2, Key.Companion.getMoveEnd-EK5gGoQ())) {
                            return Boolean.FALSE;
                        }
                        maxValue = $scrollState.getMaxValue() - $scrollState.getValue();
                    }
                    float amount = maxValue;
                    if (maxValue < 0.0f && !$scrollState.getCanScrollBackward()) {
                        return Boolean.FALSE;
                    }
                    if (amount > 0.0f && !$scrollState.getCanScrollForward()) {
                        return Boolean.FALSE;
                    }
                    BuildersKt.launch$default(scope, (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass1($scrollState, amount, null), 3, (Object) null);
                    return Boolean.TRUE;
                }

                /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.util.DesktopKeyboardScrollKt$desktopKeyboardScroll$1$2$1$1, reason: invalid class name */
                /* JADX INFO: compiled from: DesktopKeyboardScroll.kt */
                /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/util/DesktopKeyboardScrollKt$desktopKeyboardScroll$1$2$1$1.class */
                @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
                @DebugMetadata(f = "DesktopKeyboardScroll.kt", l = {73}, nl = {-1}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.util.DesktopKeyboardScrollKt$desktopKeyboardScroll$1$2$1$1", v = 2)
                static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                    private int label;
                    private /* synthetic */ ScrollState $scrollState;
                    private /* synthetic */ float $amount;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    AnonymousClass1(ScrollState $scrollState, float $amount, Continuation<? super AnonymousClass1> continuation) {
                        super(2, continuation);
                        this.$scrollState = $scrollState;
                        this.$amount = $amount;
                    }

                    public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
                        return new AnonymousClass1(this.$scrollState, this.$amount, continuation);
                    }

                    private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
                        return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
                    }

                    public final Object invokeSuspend(Object $result) {
                        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        switch (this.label) {
                            case 0:
                                ResultKt.throwOnFailure($result);
                                this.label = 1;
                                if (ScrollState.animateScrollTo$default(this.$scrollState, (int) (this.$scrollState.getValue() + this.$amount), (AnimationSpec) null, (Continuation) this, 2, (Object) null) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                break;
                            case 1:
                                ResultKt.throwOnFailure($result);
                                break;
                            default:
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        return Unit.INSTANCE;
                    }

                    public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                        return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
                    }
                }

                public final /* bridge */ /* synthetic */ Object invoke(Object p1) {
                    float maxValue;
                    Object obj5 = ((KeyEvent) p1).unbox-impl();
                    Intrinsics.checkNotNullParameter(obj5, "event");
                    if (!KeyEventType.equals-impl0(KeyEvent_desktopKt.getType-ZmokQxo(obj5), KeyEventType.Companion.getKeyDown-CS__XNY())) {
                        return Boolean.FALSE;
                    }
                    long j = KeyEvent_desktopKt.getKey-ZmokQxo(obj5);
                    if (Key.equals-impl0(j, Key.Companion.getDirectionLeft-EK5gGoQ())) {
                        Function1 function1 = (Function1) currentHorizontalScroll.getValue();
                        if (function1 == null) {
                            return Boolean.FALSE;
                        }
                        function1.invoke(-1);
                        return Boolean.TRUE;
                    }
                    if (Key.equals-impl0(j, Key.Companion.getDirectionRight-EK5gGoQ())) {
                        Function1 function2 = (Function1) currentHorizontalScroll.getValue();
                        if (function2 == null) {
                            return Boolean.FALSE;
                        }
                        function2.invoke(1);
                        return Boolean.TRUE;
                    }
                    if (Key.equals-impl0(j, Key.Companion.getDirectionUp-EK5gGoQ())) {
                        Function1 function3 = (Function1) currentVerticalStep.getValue();
                        boolean z = function3 != null && ((Boolean) function3.invoke(-1)).booleanValue();
                        if (z) {
                            return Boolean.TRUE;
                        }
                    } else if (Key.equals-impl0(j, Key.Companion.getDirectionDown-EK5gGoQ())) {
                        Function1 function4 = (Function1) currentVerticalStep.getValue();
                        boolean z2 = function4 != null && ((Boolean) function4.invoke(1)).booleanValue();
                        if (z2) {
                            return Boolean.TRUE;
                        }
                    }
                    long j2 = KeyEvent_desktopKt.getKey-ZmokQxo(obj5);
                    if (Key.equals-impl0(j2, Key.Companion.getDirectionUp-EK5gGoQ())) {
                        maxValue = -linePx;
                    } else if (Key.equals-impl0(j2, Key.Companion.getDirectionDown-EK5gGoQ())) {
                        maxValue = linePx;
                    } else if (Key.equals-impl0(j2, Key.Companion.getPageUp-EK5gGoQ())) {
                        maxValue = (-$scrollState.getViewportSize()) * 0.85f;
                    } else if (Key.equals-impl0(j2, Key.Companion.getPageDown-EK5gGoQ())) {
                        maxValue = $scrollState.getViewportSize() * 0.85f;
                    } else if (Key.equals-impl0(j2, Key.Companion.getMoveHome-EK5gGoQ())) {
                        maxValue = -$scrollState.getValue();
                    } else {
                        if (!Key.equals-impl0(j2, Key.Companion.getMoveEnd-EK5gGoQ())) {
                            return Boolean.FALSE;
                        }
                        maxValue = $scrollState.getMaxValue() - $scrollState.getValue();
                    }
                    float f = maxValue;
                    if (maxValue < 0.0f && !$scrollState.getCanScrollBackward()) {
                        return Boolean.FALSE;
                    }
                    if (f > 0.0f && !$scrollState.getCanScrollForward()) {
                        return Boolean.FALSE;
                    }
                    BuildersKt.launch$default(scope, (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass1($scrollState, f, null), 3, (Object) null);
                    return Boolean.TRUE;
                }
            };
            modifier = modifier;
            $composer.updateRememberedValue(value$iv3);
            obj4 = value$iv3;
        } else {
            obj4 = it$iv3;
        }
        Modifier modifierFocusable$default = FocusableKt.focusable$default(FocusRequesterModifierKt.focusRequester(KeyInputModifierKt.onKeyEvent(modifier, (Function1) obj4), focusRequester), false, (MutableInteractionSource) null, 3, (Object) null);
        $composer.endReplaceGroup();
        return modifierFocusable$default;
    }

    public static /* synthetic */ Modifier desktopKeyboardScroll$default$73df9cb3(Modifier modifier, LazyListState lazyListState, int i, boolean z, boolean z2, int i2) {
        if ((i2 & 4) != 0) {
            z = false;
        }
        if ((i2 & 8) != 0) {
            z2 = true;
        }
        return desktopKeyboardScroll(modifier, lazyListState, i, z, z2);
    }

    public static final Modifier desktopKeyboardScroll(Modifier $this$desktopKeyboardScroll, LazyListState listState, int itemCount, boolean horizontal, boolean requestFocusOnMount) {
        Intrinsics.checkNotNullParameter($this$desktopKeyboardScroll, "<this>");
        Intrinsics.checkNotNullParameter(listState, "listState");
        return ComposedModifierKt.composed$default($this$desktopKeyboardScroll, (Function1) null, (v4, v5, v6) -> {
            return desktopKeyboardScroll$lambda$1(r2, r3, r4, r5, v4, v5, v6);
        }, 1, (Object) null);
    }

    @FunctionKeyMeta(key = 1500725070, startOffset = 3502, endOffset = 5628)
    @Composable
    private static final Modifier desktopKeyboardScroll$lambda$1(int $itemCount, boolean $requestFocusOnMount, final LazyListState $listState, final boolean $horizontal, Modifier $this$composed, Composer $composer, int $changed) {
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        Intrinsics.checkNotNullParameter($this$composed, "$this$composed");
        $composer.startReplaceGroup(1500725070);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1500725070, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.util.desktopKeyboardScroll.<anonymous> (DesktopKeyboardScroll.kt:85)");
        }
        Object objRememberedValue = $composer.rememberedValue();
        if (objRememberedValue == Composer.Companion.getEmpty()) {
            Object value$iv = new FocusRequester();
            $composer.updateRememberedValue(value$iv);
            obj = value$iv;
        } else {
            obj = objRememberedValue;
        }
        FocusRequester focusRequester = (FocusRequester) obj;
        Object objRememberedValue2 = $composer.rememberedValue();
        if (objRememberedValue2 == Composer.Companion.getEmpty()) {
            Object value$iv$iv = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, $composer);
            $composer.updateRememberedValue(value$iv$iv);
            obj2 = value$iv$iv;
        } else {
            obj2 = objRememberedValue2;
        }
        final CoroutineScope scope = (CoroutineScope) obj2;
        final State currentItemCount = SnapshotStateKt.rememberUpdatedState(Integer.valueOf($itemCount), $composer, 0);
        CompositionLocal this_$iv = CompositionLocalsKt.getLocalDensity();
        Density $this$desktopKeyboardScroll_u24lambda_u241_u241 = (Density) $composer.consume(this_$iv);
        final float linePx = $horizontal ? $this$desktopKeyboardScroll_u24lambda_u241_u241.toPx-0680j_4(Dp.constructor-impl(280.0f)) : $this$desktopKeyboardScroll_u24lambda_u241_u241.toPx-0680j_4(Dp.constructor-impl(72.0f));
        Object it$iv = Unit.INSTANCE;
        boolean invalid$iv = $composer.changed($requestFocusOnMount);
        Object it$iv2 = $composer.rememberedValue();
        if (invalid$iv || it$iv2 == Composer.Companion.getEmpty()) {
            Object value$iv2 = (Function2) new DesktopKeyboardScrollKt$desktopKeyboardScroll$2$1$1($requestFocusOnMount, focusRequester, null);
            it$iv = it$iv;
            $composer.updateRememberedValue(value$iv2);
            obj3 = value$iv2;
        } else {
            obj3 = it$iv2;
        }
        EffectsKt.LaunchedEffect(it$iv, (Function2) obj3, $composer, 6);
        Modifier modifier = $this$composed;
        boolean invalid$iv2 = $composer.changed(currentItemCount) | $composer.changedInstance(scope) | $composer.changed($listState) | $composer.changed($horizontal) | $composer.changed(linePx);
        Object it$iv3 = $composer.rememberedValue();
        if (invalid$iv2 || it$iv3 == Composer.Companion.getEmpty()) {
            Object value$iv3 = (Function1) new Function1<KeyEvent, Boolean>() { // from class: com.darkdeveloper.kawaiianimes.ui.util.DesktopKeyboardScrollKt$desktopKeyboardScroll$2$2$1
                /* JADX WARN: Not initialized variable reg: 3, insn: MOVE (r1 I:??) = (r3 I:??), block:B:25:0x00b8 */
                /* JADX WARN: Not initialized variable reg: 3, insn: MOVE (r1 I:??) = (r3 I:??), block:B:26:0x00cb */
                /* JADX WARN: Not initialized variable reg: 3, insn: MOVE (r2 I:??) = (r3 I:??), block:B:24:0x009f */
                /* JADX INFO: renamed from: invoke-ZmokQxo, reason: not valid java name */
                private Boolean m1907invokeZmokQxo(Object event) {
                    int i;
                    long j;
                    float f;
                    Intrinsics.checkNotNullParameter(event, "event");
                    if (!KeyEventType.equals-impl0(KeyEvent_desktopKt.getType-ZmokQxo(event), KeyEventType.Companion.getKeyDown-CS__XNY())) {
                        return Boolean.FALSE;
                    }
                    int count = ((Number) currentItemCount.getValue()).intValue();
                    long j2 = KeyEvent_desktopKt.getKey-ZmokQxo(event);
                    if (Key.equals-impl0(j2, Key.Companion.getMoveHome-EK5gGoQ())) {
                        if (count == 0) {
                            return Boolean.FALSE;
                        }
                        BuildersKt.launch$default(scope, (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass1($listState, null), 3, (Object) null);
                        return Boolean.TRUE;
                    }
                    if (Key.equals-impl0(j2, Key.Companion.getMoveEnd-EK5gGoQ())) {
                        if (count == 0) {
                            return Boolean.FALSE;
                        }
                        BuildersKt.launch$default(scope, (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass2($listState, count, null), 3, (Object) null);
                        return Boolean.TRUE;
                    }
                    if ($horizontal) {
                        i = (int) ($listState.getLayoutInfo().getViewportSize-YbymL2g() >> 32);
                    } else {
                        i = (int) $listState.getLayoutInfo().getViewportSize-YbymL2g();
                    }
                    float viewport = i;
                    if (Key.equals-impl0(KeyEvent_desktopKt.getKey-ZmokQxo(event), Key.Companion.getDirectionLeft-EK5gGoQ())) {
                        if (!$horizontal) {
                            return Boolean.FALSE;
                        }
                        f = -linePx;
                    } else if (Key.equals-impl0(j, Key.Companion.getDirectionRight-EK5gGoQ())) {
                        if (!$horizontal) {
                            return Boolean.FALSE;
                        }
                        f = linePx;
                    } else if (Key.equals-impl0(j, Key.Companion.getDirectionUp-EK5gGoQ())) {
                        if ($horizontal) {
                            return Boolean.FALSE;
                        }
                        f = -linePx;
                    } else if (Key.equals-impl0(j, Key.Companion.getDirectionDown-EK5gGoQ())) {
                        if ($horizontal) {
                            return Boolean.FALSE;
                        }
                        f = linePx;
                    } else if (Key.equals-impl0(j, Key.Companion.getPageUp-EK5gGoQ())) {
                        f = (-viewport) * 0.85f;
                    } else if (Key.equals-impl0(j, Key.Companion.getPageDown-EK5gGoQ())) {
                        f = viewport * 0.85f;
                    } else {
                        return Boolean.FALSE;
                    }
                    float amount = f;
                    if (f < 0.0f && !$listState.getCanScrollBackward()) {
                        return Boolean.FALSE;
                    }
                    if (amount > 0.0f && !$listState.getCanScrollForward()) {
                        return Boolean.FALSE;
                    }
                    BuildersKt.launch$default(scope, (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass3($listState, amount, null), 3, (Object) null);
                    return Boolean.TRUE;
                }

                /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.util.DesktopKeyboardScrollKt$desktopKeyboardScroll$2$2$1$1, reason: invalid class name */
                /* JADX INFO: compiled from: DesktopKeyboardScroll.kt */
                /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/util/DesktopKeyboardScrollKt$desktopKeyboardScroll$2$2$1$1.class */
                @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
                @DebugMetadata(f = "DesktopKeyboardScroll.kt", l = {105}, nl = {-1}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.util.DesktopKeyboardScrollKt$desktopKeyboardScroll$2$2$1$1", v = 2)
                static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                    private int label;
                    private /* synthetic */ LazyListState $listState;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    AnonymousClass1(LazyListState $listState, Continuation<? super AnonymousClass1> continuation) {
                        super(2, continuation);
                        this.$listState = $listState;
                    }

                    public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
                        return new AnonymousClass1(this.$listState, continuation);
                    }

                    private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
                        return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
                    }

                    public final Object invokeSuspend(Object $result) {
                        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        switch (this.label) {
                            case 0:
                                ResultKt.throwOnFailure($result);
                                this.label = 1;
                                if (LazyListState.animateScrollToItem$default(this.$listState, 0, 0, (Continuation) this, 2, (Object) null) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                break;
                            case 1:
                                ResultKt.throwOnFailure($result);
                                break;
                            default:
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        return Unit.INSTANCE;
                    }

                    public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                        return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
                    }
                }

                /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.util.DesktopKeyboardScrollKt$desktopKeyboardScroll$2$2$1$2, reason: invalid class name */
                /* JADX INFO: compiled from: DesktopKeyboardScroll.kt */
                /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/util/DesktopKeyboardScrollKt$desktopKeyboardScroll$2$2$1$2.class */
                @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
                @DebugMetadata(f = "DesktopKeyboardScroll.kt", l = {110}, nl = {-1}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.util.DesktopKeyboardScrollKt$desktopKeyboardScroll$2$2$1$2", v = 2)
                static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                    private int label;
                    private /* synthetic */ LazyListState $listState;
                    private /* synthetic */ int $count;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    AnonymousClass2(LazyListState $listState, int $count, Continuation<? super AnonymousClass2> continuation) {
                        super(2, continuation);
                        this.$listState = $listState;
                        this.$count = $count;
                    }

                    public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
                        return new AnonymousClass2(this.$listState, this.$count, continuation);
                    }

                    private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
                        return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
                    }

                    public final Object invokeSuspend(Object $result) {
                        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        switch (this.label) {
                            case 0:
                                ResultKt.throwOnFailure($result);
                                this.label = 1;
                                if (LazyListState.animateScrollToItem$default(this.$listState, this.$count - 1, 0, (Continuation) this, 2, (Object) null) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                break;
                            case 1:
                                ResultKt.throwOnFailure($result);
                                break;
                            default:
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        return Unit.INSTANCE;
                    }

                    public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                        return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
                    }
                }

                /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.util.DesktopKeyboardScrollKt$desktopKeyboardScroll$2$2$1$3, reason: invalid class name */
                /* JADX INFO: compiled from: DesktopKeyboardScroll.kt */
                /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/util/DesktopKeyboardScrollKt$desktopKeyboardScroll$2$2$1$3.class */
                @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
                @DebugMetadata(f = "DesktopKeyboardScroll.kt", l = {131}, nl = {-1}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.util.DesktopKeyboardScrollKt$desktopKeyboardScroll$2$2$1$3", v = 2)
                static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                    private int label;
                    private /* synthetic */ LazyListState $listState;
                    private /* synthetic */ float $amount;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    AnonymousClass3(LazyListState $listState, float $amount, Continuation<? super AnonymousClass3> continuation) {
                        super(2, continuation);
                        this.$listState = $listState;
                        this.$amount = $amount;
                    }

                    public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
                        return new AnonymousClass3(this.$listState, this.$amount, continuation);
                    }

                    private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
                        return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
                    }

                    public final Object invokeSuspend(Object $result) {
                        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        switch (this.label) {
                            case 0:
                                ResultKt.throwOnFailure($result);
                                this.label = 1;
                                if (ScrollExtensionsKt.animateScrollBy$default(this.$listState, this.$amount, (AnimationSpec) null, (Continuation) this, 2, (Object) null) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                break;
                            case 1:
                                ResultKt.throwOnFailure($result);
                                break;
                            default:
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        return Unit.INSTANCE;
                    }

                    public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                        return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
                    }
                }

                /* JADX WARN: Not initialized variable reg: 3, insn: MOVE (r1 I:??) = (r3 I:??), block:B:25:0x00c4 */
                /* JADX WARN: Not initialized variable reg: 3, insn: MOVE (r1 I:??) = (r3 I:??), block:B:26:0x00d7 */
                /* JADX WARN: Not initialized variable reg: 3, insn: MOVE (r2 I:??) = (r3 I:??), block:B:24:0x00ab */
                public final /* bridge */ /* synthetic */ Object invoke(Object p1) {
                    int i;
                    long j;
                    float f;
                    Object obj5 = ((KeyEvent) p1).unbox-impl();
                    Intrinsics.checkNotNullParameter(obj5, "event");
                    if (!KeyEventType.equals-impl0(KeyEvent_desktopKt.getType-ZmokQxo(obj5), KeyEventType.Companion.getKeyDown-CS__XNY())) {
                        return Boolean.FALSE;
                    }
                    int iIntValue = ((Number) currentItemCount.getValue()).intValue();
                    long j2 = KeyEvent_desktopKt.getKey-ZmokQxo(obj5);
                    if (Key.equals-impl0(j2, Key.Companion.getMoveHome-EK5gGoQ())) {
                        if (iIntValue == 0) {
                            return Boolean.FALSE;
                        }
                        BuildersKt.launch$default(scope, (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass1($listState, null), 3, (Object) null);
                        return Boolean.TRUE;
                    }
                    if (Key.equals-impl0(j2, Key.Companion.getMoveEnd-EK5gGoQ())) {
                        if (iIntValue == 0) {
                            return Boolean.FALSE;
                        }
                        BuildersKt.launch$default(scope, (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass2($listState, iIntValue, null), 3, (Object) null);
                        return Boolean.TRUE;
                    }
                    if ($horizontal) {
                        i = (int) ($listState.getLayoutInfo().getViewportSize-YbymL2g() >> 32);
                    } else {
                        i = (int) $listState.getLayoutInfo().getViewportSize-YbymL2g();
                    }
                    float f2 = i;
                    if (Key.equals-impl0(KeyEvent_desktopKt.getKey-ZmokQxo(obj5), Key.Companion.getDirectionLeft-EK5gGoQ())) {
                        if (!$horizontal) {
                            return Boolean.FALSE;
                        }
                        f = -linePx;
                    } else if (Key.equals-impl0(j, Key.Companion.getDirectionRight-EK5gGoQ())) {
                        if (!$horizontal) {
                            return Boolean.FALSE;
                        }
                        f = linePx;
                    } else if (Key.equals-impl0(j, Key.Companion.getDirectionUp-EK5gGoQ())) {
                        if ($horizontal) {
                            return Boolean.FALSE;
                        }
                        f = -linePx;
                    } else if (Key.equals-impl0(j, Key.Companion.getDirectionDown-EK5gGoQ())) {
                        if ($horizontal) {
                            return Boolean.FALSE;
                        }
                        f = linePx;
                    } else if (Key.equals-impl0(j, Key.Companion.getPageUp-EK5gGoQ())) {
                        f = (-f2) * 0.85f;
                    } else if (Key.equals-impl0(j, Key.Companion.getPageDown-EK5gGoQ())) {
                        f = f2 * 0.85f;
                    } else {
                        return Boolean.FALSE;
                    }
                    float f3 = f;
                    if (f < 0.0f && !$listState.getCanScrollBackward()) {
                        return Boolean.FALSE;
                    }
                    if (f3 > 0.0f && !$listState.getCanScrollForward()) {
                        return Boolean.FALSE;
                    }
                    BuildersKt.launch$default(scope, (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass3($listState, f3, null), 3, (Object) null);
                    return Boolean.TRUE;
                }
            };
            modifier = modifier;
            $composer.updateRememberedValue(value$iv3);
            obj4 = value$iv3;
        } else {
            obj4 = it$iv3;
        }
        Modifier modifierFocusable$default = FocusableKt.focusable$default(FocusRequesterModifierKt.focusRequester(KeyInputModifierKt.onKeyEvent(modifier, (Function1) obj4), focusRequester), false, (MutableInteractionSource) null, 3, (Object) null);
        $composer.endReplaceGroup();
        return modifierFocusable$default;
    }

    public static final Modifier desktopKeyboardScroll(Modifier $this$desktopKeyboardScroll, LazyGridState gridState, int itemCount, boolean requestFocusOnMount) {
        Intrinsics.checkNotNullParameter($this$desktopKeyboardScroll, "<this>");
        Intrinsics.checkNotNullParameter(gridState, "gridState");
        return ComposedModifierKt.composed$default($this$desktopKeyboardScroll, (Function1) null, (v3, v4, v5) -> {
            return desktopKeyboardScroll$lambda$2(r2, r3, r4, v3, v4, v5);
        }, 1, (Object) null);
    }

    @FunctionKeyMeta(key = 951573834, startOffset = 5780, endOffset = 7474)
    @Composable
    private static final Modifier desktopKeyboardScroll$lambda$2(int $itemCount, boolean $requestFocusOnMount, final LazyGridState $gridState, Modifier $this$composed, Composer $composer, int $changed) {
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        Intrinsics.checkNotNullParameter($this$composed, "$this$composed");
        $composer.startReplaceGroup(951573834);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(951573834, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.util.desktopKeyboardScroll.<anonymous> (DesktopKeyboardScroll.kt:142)");
        }
        Object objRememberedValue = $composer.rememberedValue();
        if (objRememberedValue == Composer.Companion.getEmpty()) {
            Object value$iv = new FocusRequester();
            $composer.updateRememberedValue(value$iv);
            obj = value$iv;
        } else {
            obj = objRememberedValue;
        }
        FocusRequester focusRequester = (FocusRequester) obj;
        Object objRememberedValue2 = $composer.rememberedValue();
        if (objRememberedValue2 == Composer.Companion.getEmpty()) {
            Object value$iv$iv = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, $composer);
            $composer.updateRememberedValue(value$iv$iv);
            obj2 = value$iv$iv;
        } else {
            obj2 = objRememberedValue2;
        }
        final CoroutineScope scope = (CoroutineScope) obj2;
        final State currentItemCount = SnapshotStateKt.rememberUpdatedState(Integer.valueOf($itemCount), $composer, 0);
        CompositionLocal this_$iv = CompositionLocalsKt.getLocalDensity();
        final float linePx = ((Density) $composer.consume(this_$iv)).toPx-0680j_4(Dp.constructor-impl(72.0f));
        Object it$iv = Unit.INSTANCE;
        boolean invalid$iv = $composer.changed($requestFocusOnMount);
        Object it$iv2 = $composer.rememberedValue();
        if (invalid$iv || it$iv2 == Composer.Companion.getEmpty()) {
            Object value$iv2 = (Function2) new DesktopKeyboardScrollKt$desktopKeyboardScroll$3$1$1($requestFocusOnMount, focusRequester, null);
            it$iv = it$iv;
            $composer.updateRememberedValue(value$iv2);
            obj3 = value$iv2;
        } else {
            obj3 = it$iv2;
        }
        EffectsKt.LaunchedEffect(it$iv, (Function2) obj3, $composer, 6);
        Modifier modifier = $this$composed;
        boolean invalid$iv2 = $composer.changed(currentItemCount) | $composer.changedInstance(scope) | $composer.changed($gridState) | $composer.changed(linePx);
        Object it$iv3 = $composer.rememberedValue();
        if (invalid$iv2 || it$iv3 == Composer.Companion.getEmpty()) {
            Object value$iv3 = (Function1) new Function1<KeyEvent, Boolean>() { // from class: com.darkdeveloper.kawaiianimes.ui.util.DesktopKeyboardScrollKt$desktopKeyboardScroll$3$2$1
                /* JADX WARN: Not initialized variable reg: 3, insn: MOVE (r2 I:??) = (r3 I:??), block:B:22:0x0098 */
                /* JADX INFO: renamed from: invoke-ZmokQxo, reason: not valid java name */
                private Boolean m1908invokeZmokQxo(Object event) {
                    float f;
                    Intrinsics.checkNotNullParameter(event, "event");
                    if (!KeyEventType.equals-impl0(KeyEvent_desktopKt.getType-ZmokQxo(event), KeyEventType.Companion.getKeyDown-CS__XNY())) {
                        return Boolean.FALSE;
                    }
                    int count = ((Number) currentItemCount.getValue()).intValue();
                    long j = KeyEvent_desktopKt.getKey-ZmokQxo(event);
                    if (Key.equals-impl0(j, Key.Companion.getMoveHome-EK5gGoQ())) {
                        if (count == 0) {
                            return Boolean.FALSE;
                        }
                        BuildersKt.launch$default(scope, (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass1($gridState, null), 3, (Object) null);
                        return Boolean.TRUE;
                    }
                    if (Key.equals-impl0(j, Key.Companion.getMoveEnd-EK5gGoQ())) {
                        if (count == 0) {
                            return Boolean.FALSE;
                        }
                        BuildersKt.launch$default(scope, (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass2($gridState, count, null), 3, (Object) null);
                        return Boolean.TRUE;
                    }
                    float viewport = (int) $gridState.getLayoutInfo().getViewportSize-YbymL2g();
                    long j2 = KeyEvent_desktopKt.getKey-ZmokQxo(event);
                    if (Key.equals-impl0(j2, Key.Companion.getDirectionUp-EK5gGoQ())) {
                        f = -linePx;
                    } else if (Key.equals-impl0(j2, Key.Companion.getDirectionDown-EK5gGoQ())) {
                        f = linePx;
                    } else if (Key.equals-impl0(j2, Key.Companion.getPageUp-EK5gGoQ())) {
                        f = (-viewport) * 0.85f;
                    } else {
                        if (!Key.equals-impl0(j2, Key.Companion.getPageDown-EK5gGoQ())) {
                            return Boolean.FALSE;
                        }
                        f = viewport * 0.85f;
                    }
                    float amount = f;
                    if (f < 0.0f && !$gridState.getCanScrollBackward()) {
                        return Boolean.FALSE;
                    }
                    if (amount > 0.0f && !$gridState.getCanScrollForward()) {
                        return Boolean.FALSE;
                    }
                    BuildersKt.launch$default(scope, (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass3($gridState, amount, null), 3, (Object) null);
                    return Boolean.TRUE;
                }

                /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.util.DesktopKeyboardScrollKt$desktopKeyboardScroll$3$2$1$1, reason: invalid class name */
                /* JADX INFO: compiled from: DesktopKeyboardScroll.kt */
                /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/util/DesktopKeyboardScrollKt$desktopKeyboardScroll$3$2$1$1.class */
                @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
                @DebugMetadata(f = "DesktopKeyboardScroll.kt", l = {162}, nl = {-1}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.util.DesktopKeyboardScrollKt$desktopKeyboardScroll$3$2$1$1", v = 2)
                static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                    private int label;
                    private /* synthetic */ LazyGridState $gridState;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    AnonymousClass1(LazyGridState $gridState, Continuation<? super AnonymousClass1> continuation) {
                        super(2, continuation);
                        this.$gridState = $gridState;
                    }

                    public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
                        return new AnonymousClass1(this.$gridState, continuation);
                    }

                    private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
                        return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
                    }

                    public final Object invokeSuspend(Object $result) {
                        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        switch (this.label) {
                            case 0:
                                ResultKt.throwOnFailure($result);
                                this.label = 1;
                                if (LazyGridState.animateScrollToItem$default(this.$gridState, 0, 0, (Continuation) this, 2, (Object) null) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                break;
                            case 1:
                                ResultKt.throwOnFailure($result);
                                break;
                            default:
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        return Unit.INSTANCE;
                    }

                    public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                        return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
                    }
                }

                /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.util.DesktopKeyboardScrollKt$desktopKeyboardScroll$3$2$1$2, reason: invalid class name */
                /* JADX INFO: compiled from: DesktopKeyboardScroll.kt */
                /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/util/DesktopKeyboardScrollKt$desktopKeyboardScroll$3$2$1$2.class */
                @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
                @DebugMetadata(f = "DesktopKeyboardScroll.kt", l = {167}, nl = {-1}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.util.DesktopKeyboardScrollKt$desktopKeyboardScroll$3$2$1$2", v = 2)
                static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                    private int label;
                    private /* synthetic */ LazyGridState $gridState;
                    private /* synthetic */ int $count;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    AnonymousClass2(LazyGridState $gridState, int $count, Continuation<? super AnonymousClass2> continuation) {
                        super(2, continuation);
                        this.$gridState = $gridState;
                        this.$count = $count;
                    }

                    public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
                        return new AnonymousClass2(this.$gridState, this.$count, continuation);
                    }

                    private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
                        return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
                    }

                    public final Object invokeSuspend(Object $result) {
                        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        switch (this.label) {
                            case 0:
                                ResultKt.throwOnFailure($result);
                                this.label = 1;
                                if (LazyGridState.animateScrollToItem$default(this.$gridState, this.$count - 1, 0, (Continuation) this, 2, (Object) null) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                break;
                            case 1:
                                ResultKt.throwOnFailure($result);
                                break;
                            default:
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        return Unit.INSTANCE;
                    }

                    public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                        return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
                    }
                }

                /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.util.DesktopKeyboardScrollKt$desktopKeyboardScroll$3$2$1$3, reason: invalid class name */
                /* JADX INFO: compiled from: DesktopKeyboardScroll.kt */
                /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/util/DesktopKeyboardScrollKt$desktopKeyboardScroll$3$2$1$3.class */
                @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
                @DebugMetadata(f = "DesktopKeyboardScroll.kt", l = {182}, nl = {-1}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.util.DesktopKeyboardScrollKt$desktopKeyboardScroll$3$2$1$3", v = 2)
                static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                    private int label;
                    private /* synthetic */ LazyGridState $gridState;
                    private /* synthetic */ float $amount;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    AnonymousClass3(LazyGridState $gridState, float $amount, Continuation<? super AnonymousClass3> continuation) {
                        super(2, continuation);
                        this.$gridState = $gridState;
                        this.$amount = $amount;
                    }

                    public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
                        return new AnonymousClass3(this.$gridState, this.$amount, continuation);
                    }

                    private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
                        return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
                    }

                    public final Object invokeSuspend(Object $result) {
                        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        switch (this.label) {
                            case 0:
                                ResultKt.throwOnFailure($result);
                                this.label = 1;
                                if (ScrollExtensionsKt.animateScrollBy$default(this.$gridState, this.$amount, (AnimationSpec) null, (Continuation) this, 2, (Object) null) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                break;
                            case 1:
                                ResultKt.throwOnFailure($result);
                                break;
                            default:
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        return Unit.INSTANCE;
                    }

                    public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                        return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
                    }
                }

                /* JADX WARN: Not initialized variable reg: 3, insn: MOVE (r2 I:??) = (r3 I:??), block:B:22:0x00a4 */
                public final /* bridge */ /* synthetic */ Object invoke(Object p1) {
                    float f;
                    Object obj5 = ((KeyEvent) p1).unbox-impl();
                    Intrinsics.checkNotNullParameter(obj5, "event");
                    if (!KeyEventType.equals-impl0(KeyEvent_desktopKt.getType-ZmokQxo(obj5), KeyEventType.Companion.getKeyDown-CS__XNY())) {
                        return Boolean.FALSE;
                    }
                    int iIntValue = ((Number) currentItemCount.getValue()).intValue();
                    long j = KeyEvent_desktopKt.getKey-ZmokQxo(obj5);
                    if (Key.equals-impl0(j, Key.Companion.getMoveHome-EK5gGoQ())) {
                        if (iIntValue == 0) {
                            return Boolean.FALSE;
                        }
                        BuildersKt.launch$default(scope, (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass1($gridState, null), 3, (Object) null);
                        return Boolean.TRUE;
                    }
                    if (Key.equals-impl0(j, Key.Companion.getMoveEnd-EK5gGoQ())) {
                        if (iIntValue == 0) {
                            return Boolean.FALSE;
                        }
                        BuildersKt.launch$default(scope, (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass2($gridState, iIntValue, null), 3, (Object) null);
                        return Boolean.TRUE;
                    }
                    float f2 = (int) $gridState.getLayoutInfo().getViewportSize-YbymL2g();
                    long j2 = KeyEvent_desktopKt.getKey-ZmokQxo(obj5);
                    if (Key.equals-impl0(j2, Key.Companion.getDirectionUp-EK5gGoQ())) {
                        f = -linePx;
                    } else if (Key.equals-impl0(j2, Key.Companion.getDirectionDown-EK5gGoQ())) {
                        f = linePx;
                    } else if (Key.equals-impl0(j2, Key.Companion.getPageUp-EK5gGoQ())) {
                        f = (-f2) * 0.85f;
                    } else {
                        if (!Key.equals-impl0(j2, Key.Companion.getPageDown-EK5gGoQ())) {
                            return Boolean.FALSE;
                        }
                        f = f2 * 0.85f;
                    }
                    float f3 = f;
                    if (f < 0.0f && !$gridState.getCanScrollBackward()) {
                        return Boolean.FALSE;
                    }
                    if (f3 > 0.0f && !$gridState.getCanScrollForward()) {
                        return Boolean.FALSE;
                    }
                    BuildersKt.launch$default(scope, (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass3($gridState, f3, null), 3, (Object) null);
                    return Boolean.TRUE;
                }
            };
            modifier = modifier;
            $composer.updateRememberedValue(value$iv3);
            obj4 = value$iv3;
        } else {
            obj4 = it$iv3;
        }
        Modifier modifierFocusable$default = FocusableKt.focusable$default(FocusRequesterModifierKt.focusRequester(KeyInputModifierKt.onKeyEvent(modifier, (Function1) obj4), focusRequester), false, (MutableInteractionSource) null, 3, (Object) null);
        $composer.endReplaceGroup();
        return modifierFocusable$default;
    }
}
