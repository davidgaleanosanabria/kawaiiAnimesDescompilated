/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.foundation.FocusableKt
 *  androidx.compose.foundation.ScrollState
 *  androidx.compose.foundation.gestures.ScrollExtensionsKt
 *  androidx.compose.foundation.gestures.ScrollableState
 *  androidx.compose.foundation.lazy.LazyListState
 *  androidx.compose.foundation.lazy.grid.LazyGridState
 *  androidx.compose.runtime.Composable
 *  androidx.compose.runtime.Composer
 *  androidx.compose.runtime.ComposerKt
 *  androidx.compose.runtime.CompositionLocal
 *  androidx.compose.runtime.EffectsKt
 *  androidx.compose.runtime.SnapshotStateKt
 *  androidx.compose.runtime.State
 *  androidx.compose.runtime.internal.FunctionKeyMeta
 *  androidx.compose.ui.ComposedModifierKt
 *  androidx.compose.ui.Modifier
 *  androidx.compose.ui.focus.FocusRequester
 *  androidx.compose.ui.focus.FocusRequesterModifierKt
 *  androidx.compose.ui.input.key.Key
 *  androidx.compose.ui.input.key.KeyEvent
 *  androidx.compose.ui.input.key.KeyEventType
 *  androidx.compose.ui.input.key.KeyEvent_desktopKt
 *  androidx.compose.ui.input.key.KeyInputModifierKt
 *  androidx.compose.ui.platform.CompositionLocalsKt
 *  androidx.compose.ui.unit.Density
 *  androidx.compose.ui.unit.Dp
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.CoroutineContext
 *  kotlin.coroutines.EmptyCoroutineContext
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlinx.coroutines.BuildersKt
 *  kotlinx.coroutines.CoroutineScope
 */
package com.darkdeveloper.kawaiianimes.ui.util;

import androidx.compose.foundation.FocusableKt;
import androidx.compose.foundation.ScrollState;
import androidx.compose.foundation.gestures.ScrollExtensionsKt;
import androidx.compose.foundation.gestures.ScrollableState;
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
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;

@Metadata(mv={2, 4, 0}, k=2, xi=48, d1={"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\u001aj\u0010\u0000\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032%\b\u0002\u0010\u0004\u001a\u001f\u0012\u0013\u0012\u00110\u0006\u00a2\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\n\u0018\u00010\u00052\b\b\u0002\u0010\u000b\u001a\u00020\f2%\b\u0002\u0010\r\u001a\u001f\u0012\u0013\u0012\u00110\u0006\u00a2\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\f\u0018\u00010\u0005\u001a.\u0010\u0000\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00062\b\b\u0002\u0010\u0011\u001a\u00020\f2\b\b\u0002\u0010\u000b\u001a\u00020\f\u001a$\u0010\u0000\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\u00062\b\b\u0002\u0010\u000b\u001a\u00020\f\u00a8\u0006\u0014"}, d2={"desktopKeyboardScroll", "Landroidx/compose/ui/Modifier;", "scrollState", "Landroidx/compose/foundation/ScrollState;", "onHorizontalScroll", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "direction", "", "requestFocusOnMount", "", "onVerticalStep", "listState", "Landroidx/compose/foundation/lazy/LazyListState;", "itemCount", "horizontal", "gridState", "Landroidx/compose/foundation/lazy/grid/LazyGridState;", "KawaiiAnimesKMP:composeApp"})
@SourceDebugExtension(value={"SMAP\nDesktopKeyboardScroll.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DesktopKeyboardScroll.kt\ncom/darkdeveloper/kawaiianimes/ui/util/DesktopKeyboardScrollKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Effects.kt\nandroidx/compose/runtime/EffectsKt\n+ 4 Effects.kt\nandroidx/compose/runtime/EffectsKt$rememberCoroutineScope$1\n+ 5 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 6 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 7 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,188:1\n1047#2,6:189\n1047#2,3:202\n1050#2,3:206\n1047#2,6:212\n1047#2,6:218\n1047#2,6:224\n1047#2,3:237\n1050#2,3:241\n1047#2,6:246\n1047#2,6:252\n1047#2,6:258\n1047#2,3:271\n1050#2,3:275\n1047#2,6:280\n1047#2,6:286\n869#3:195\n866#3,6:196\n869#3:230\n866#3,6:231\n869#3:264\n866#3,6:265\n867#4:205\n867#4:240\n867#4:274\n75#5:209\n75#5:244\n75#5:278\n1#6:210\n142#7:211\n142#7:245\n142#7:279\n*S KotlinDebug\n*F\n+ 1 DesktopKeyboardScroll.kt\ncom/darkdeveloper/kawaiianimes/ui/util/DesktopKeyboardScrollKt\n*L\n31#1:189,6\n32#1:202,3\n32#1:206,3\n37#1:212,6\n44#1:218,6\n86#1:224,6\n87#1:237,3\n87#1:241,3\n91#1:246,6\n98#1:252,6\n143#1:258,6\n144#1:271,3\n144#1:275,3\n148#1:280,6\n155#1:286,6\n32#1:195\n32#1:196,6\n87#1:230\n87#1:231,6\n144#1:264\n144#1:265,6\n32#1:205\n87#1:240\n144#1:274\n35#1:209\n89#1:244\n146#1:278\n35#1:211\n89#1:245\n146#1:279\n*E\n"})
public final class DesktopKeyboardScrollKt {
    /*
     * WARNING - void declaration
     */
    private static Modifier desktopKeyboardScroll(Modifier $this$desktopKeyboardScroll, ScrollState scrollState, Function1<? super Integer, Unit> onHorizontalScroll, boolean requestFocusOnMount, Function1<? super Integer, Boolean> onVerticalStep) {
        void var1_1;
        void var3_3;
        void var2_2;
        Modifier modifier;
        Intrinsics.checkNotNullParameter((Object)$this$desktopKeyboardScroll, (String)"<this>");
        Intrinsics.checkNotNullParameter((Object)scrollState, (String)"scrollState");
        return ComposedModifierKt.composed$default((Modifier)modifier, null, (arg_0, arg_1, arg_2) -> DesktopKeyboardScrollKt.desktopKeyboardScroll$lambda$0((Function1)var2_2, onVerticalStep, (boolean)var3_3, (ScrollState)var1_1, arg_0, arg_1, arg_2), (int)1, null);
    }

    public static /* synthetic */ Modifier desktopKeyboardScroll$default$412f3576(Modifier modifier, ScrollState scrollState, Function1 function1, boolean bl, Function1 function12, int n) {
        function12 = null;
        Intrinsics.checkNotNullParameter((Object)modifier, (String)"<this>");
        Intrinsics.checkNotNullParameter((Object)scrollState, (String)"scrollState");
        return ComposedModifierKt.composed$default((Modifier)modifier, null, (arg_0, arg_1, arg_2) -> DesktopKeyboardScrollKt.desktopKeyboardScroll$lambda$0(function1, function12, bl, scrollState, arg_0, arg_1, arg_2), (int)1, null);
    }

    /*
     * WARNING - void declaration
     */
    public static final Modifier desktopKeyboardScroll(Modifier $this$desktopKeyboardScroll, LazyListState listState, int itemCount, boolean horizontal, boolean requestFocusOnMount) {
        void var3_3;
        void var1_1;
        void var2_2;
        Modifier modifier;
        Intrinsics.checkNotNullParameter((Object)$this$desktopKeyboardScroll, (String)"<this>");
        Intrinsics.checkNotNullParameter((Object)listState, (String)"listState");
        return ComposedModifierKt.composed$default((Modifier)modifier, null, (arg_0, arg_1, arg_2) -> DesktopKeyboardScrollKt.desktopKeyboardScroll$lambda$1((int)var2_2, requestFocusOnMount, (LazyListState)var1_1, (boolean)var3_3, arg_0, arg_1, arg_2), (int)1, null);
    }

    public static /* synthetic */ Modifier desktopKeyboardScroll$default$73df9cb3(Modifier modifier, LazyListState lazyListState, int n, boolean bl, boolean bl2, int n2) {
        if ((n2 & 4) != 0) {
            bl = false;
        }
        if ((n2 & 8) != 0) {
            bl2 = true;
        }
        return DesktopKeyboardScrollKt.desktopKeyboardScroll(modifier, lazyListState, n, bl, bl2);
    }

    /*
     * WARNING - void declaration
     */
    public static final Modifier desktopKeyboardScroll(Modifier $this$desktopKeyboardScroll, LazyGridState gridState, int itemCount, boolean requestFocusOnMount) {
        void var1_1;
        void var3_3;
        void var2_2;
        Modifier modifier;
        Intrinsics.checkNotNullParameter((Object)$this$desktopKeyboardScroll, (String)"<this>");
        Intrinsics.checkNotNullParameter((Object)gridState, (String)"gridState");
        return ComposedModifierKt.composed$default((Modifier)modifier, null, (arg_0, arg_1, arg_2) -> DesktopKeyboardScrollKt.desktopKeyboardScroll$lambda$2((int)var2_2, (boolean)var3_3, (LazyGridState)var1_1, arg_0, arg_1, arg_2), (int)1, null);
    }

    public static /* synthetic */ Modifier desktopKeyboardScroll$default$199a305c(Modifier modifier, LazyGridState lazyGridState, int n, boolean bl, int n2) {
        return DesktopKeyboardScrollKt.desktopKeyboardScroll(modifier, lazyGridState, n, true);
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @FunctionKeyMeta(key=2122609198, startOffset=1252, endOffset=3325)
    private static final Modifier desktopKeyboardScroll$lambda$0(Function1 $onHorizontalScroll, Function1 $onVerticalStep, boolean $requestFocusOnMount, ScrollState $scrollState, Modifier $this$composed, Composer $composer, int $changed) {
        Object object;
        void var1_3;
        void $this$cache$iv;
        Function2 function2;
        void $this$cache$iv2;
        void this_$iv;
        Object object2;
        CoroutineScope value$iv$iv;
        Composer $composer$iv;
        FocusRequester focusRequester;
        FocusRequester focusRequester2;
        Composer $this$cache$iv3;
        Object it$iv;
        Intrinsics.checkNotNullParameter((Object)$this$composed, (String)"$this$composed");
        $composer.startReplaceGroup(2122609198);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart((int)2122609198, (int)$changed, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.util.desktopKeyboardScroll.<anonymous> (DesktopKeyboardScroll.kt:30)");
        }
        if ((it$iv = ($this$cache$iv3 = $composer).rememberedValue()) == Composer.Companion.getEmpty()) {
            value$iv = new FocusRequester();
            $this$cache$iv3.updateRememberedValue((Object)value$iv);
            focusRequester2 = value$iv;
        } else {
            focusRequester2 = value$iv;
        }
        FocusRequester focusRequester3 = focusRequester = (FocusRequester)focusRequester2;
        Composer composer$iv = $composer$iv = $composer;
        Composer $this$cache$iv$iv = $composer$iv;
        Object it$iv$iv = $this$cache$iv$iv.rememberedValue();
        if (it$iv$iv == Composer.Companion.getEmpty()) {
            value$iv$iv = EffectsKt.createCompositionCoroutineScope((CoroutineContext)((CoroutineContext)EmptyCoroutineContext.INSTANCE), (Composer)composer$iv);
            $this$cache$iv$iv.updateRememberedValue((Object)value$iv$iv);
            object2 = value$iv$iv;
        } else {
            object2 = it$iv$iv;
        }
        CoroutineScope coroutineScope = (CoroutineScope)object2;
        value$iv$iv = coroutineScope;
        value$iv$iv = coroutineScope;
        CoroutineScope scope = coroutineScope;
        State currentHorizontalScroll = SnapshotStateKt.rememberUpdatedState((Object)$onHorizontalScroll, (Composer)$composer, (int)0);
        State currentVerticalStep = SnapshotStateKt.rememberUpdatedState((Object)$onVerticalStep, (Composer)$composer, (int)0);
        $this$cache$iv$iv = (CompositionLocal)CompositionLocalsKt.getLocalDensity();
        composer$iv = $composer;
        $onVerticalStep = composer$iv.consume((CompositionLocal)this_$iv);
        composer$iv = (Density)$onVerticalStep;
        float linePx = composer$iv.toPx-0680j_4(Dp.constructor-impl((float)72.0f));
        Object object3 = Unit.INSTANCE;
        composer$iv = $composer;
        boolean invalid$iv22 = $composer.changed($requestFocusOnMount);
        Object it$iv2 = $this$cache$iv2.rememberedValue();
        if (invalid$iv22 || it$iv2 == Composer.Companion.getEmpty()) {
            void var2_5;
            it$iv2 = object3;
            object3 = it$iv2;
            value$iv = (Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>((boolean)var2_5, focusRequester3, null){
                private int label;
                private /* synthetic */ boolean $requestFocusOnMount;
                private /* synthetic */ FocusRequester $focusRequester;
                {
                    void var3_3;
                    void var2_2;
                    void var1_1;
                    this.$requestFocusOnMount = var1_1;
                    this.$focusRequester = var2_2;
                    super(2, (Continuation)var3_3);
                }

                /*
                 * WARNING - void declaration
                 */
                public final Object invokeSuspend(Object $result) {
                    void var1_1;
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    ResultKt.throwOnFailure((Object)var1_1);
                    if (this.$requestFocusOnMount) {
                        FocusRequester.requestFocus-3ESFkO8$default((FocusRequester)this.$focusRequester, (int)0, (int)1, null);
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
            $this$cache$iv2.updateRememberedValue((Object)value$iv);
            function2 = value$iv;
        } else {
            function2 = value$iv;
        }
        Function2 invalid$iv22 = function2;
        EffectsKt.LaunchedEffect((Object)object3, (Function2)invalid$iv22, (Composer)$composer, (int)6);
        Modifier modifier = $this$composed;
        invalid$iv22 = $composer;
        boolean invalid$iv = $composer.changed((Object)currentHorizontalScroll) | $composer.changed((Object)currentVerticalStep) | $composer.changed(linePx) | $composer.changed((Object)$scrollState) | $composer.changedInstance((Object)scope);
        Object it$iv3 = $this$cache$iv.rememberedValue();
        if (var1_3 != false || it$iv3 == Composer.Companion.getEmpty()) {
            void var3_6;
            void var0_1;
            Modifier modifier2;
            modifier = modifier2 = modifier;
            Function1 value$iv = (Function1)new Function1<KeyEvent, Boolean>((State<? extends Function1<? super Integer, Unit>>)currentHorizontalScroll, (State<? extends Function1<? super Integer, Boolean>>)currentVerticalStep, (float)var0_1, (ScrollState)var3_6, scope){
                private /* synthetic */ State<Function1<Integer, Unit>> $currentHorizontalScroll;
                private /* synthetic */ State<Function1<Integer, Boolean>> $currentVerticalStep;
                private /* synthetic */ float $linePx;
                private /* synthetic */ ScrollState $scrollState;
                private /* synthetic */ CoroutineScope $scope;
                {
                    void var3_3;
                    void var2_2;
                    void var1_1;
                    this.$currentHorizontalScroll = var1_1;
                    this.$currentVerticalStep = var2_2;
                    this.$linePx = var3_3;
                    this.$scrollState = $scrollState;
                    this.$scope = $scope;
                }

                /*
                 * WARNING - void declaration
                 */
                private Boolean invoke-ZmokQxo(Object event) {
                    void var2_3;
                    float f;
                    void var1_1;
                    long l;
                    Intrinsics.checkNotNullParameter((Object)event, (String)"event");
                    if (!KeyEventType.equals-impl0((int)KeyEvent_desktopKt.getType-ZmokQxo((Object)event), (int)KeyEventType.Companion.getKeyDown-CS__XNY())) {
                        return Boolean.FALSE;
                    }
                    long l2 = KeyEvent_desktopKt.getKey-ZmokQxo((Object)event);
                    if (Key.equals-impl0((long)l2, (long)Key.Companion.getDirectionLeft-EK5gGoQ())) {
                        Function1 function1 = (Function1)this.$currentHorizontalScroll.getValue();
                        if (function1 == null) {
                            return Boolean.FALSE;
                        }
                        Function1 function12 = function1;
                        function1.invoke((Object)-1);
                        return Boolean.TRUE;
                    }
                    if (Key.equals-impl0((long)l2, (long)Key.Companion.getDirectionRight-EK5gGoQ())) {
                        Function1 function1 = (Function1)this.$currentHorizontalScroll.getValue();
                        if (function1 == null) {
                            return Boolean.FALSE;
                        }
                        Function1 function13 = function1;
                        function1.invoke((Object)1);
                        return Boolean.TRUE;
                    }
                    if (Key.equals-impl0((long)l2, (long)Key.Companion.getDirectionUp-EK5gGoQ())) {
                        Function1 function1 = (Function1)this.$currentVerticalStep.getValue();
                        boolean bl = function1 != null ? ((Boolean)function1.invoke((Object)-1)).booleanValue() : false;
                        if (bl) {
                            return Boolean.TRUE;
                        }
                    } else if (Key.equals-impl0((long)l2, (long)Key.Companion.getDirectionDown-EK5gGoQ())) {
                        Function1 function1 = (Function1)this.$currentVerticalStep.getValue();
                        boolean bl = function1 != null ? ((Boolean)function1.invoke((Object)1)).booleanValue() : false;
                        if (bl) {
                            return Boolean.TRUE;
                        }
                    }
                    if (Key.equals-impl0((long)(l = KeyEvent_desktopKt.getKey-ZmokQxo((Object)var1_1)), (long)Key.Companion.getDirectionUp-EK5gGoQ())) {
                        f = -this.$linePx;
                    } else if (Key.equals-impl0((long)l, (long)Key.Companion.getDirectionDown-EK5gGoQ())) {
                        f = this.$linePx;
                    } else if (Key.equals-impl0((long)l, (long)Key.Companion.getPageUp-EK5gGoQ())) {
                        f = (float)(-this.$scrollState.getViewportSize()) * 0.85f;
                    } else if (Key.equals-impl0((long)l, (long)Key.Companion.getPageDown-EK5gGoQ())) {
                        f = (float)this.$scrollState.getViewportSize() * 0.85f;
                    } else if (Key.equals-impl0((long)l, (long)Key.Companion.getMoveHome-EK5gGoQ())) {
                        f = -((float)this.$scrollState.getValue());
                    } else if (Key.equals-impl0((long)l, (long)Key.Companion.getMoveEnd-EK5gGoQ())) {
                        f = this.$scrollState.getMaxValue() - this.$scrollState.getValue();
                    } else {
                        return Boolean.FALSE;
                    }
                    float amount = f;
                    if (f < 0.0f && !this.$scrollState.getCanScrollBackward()) {
                        return Boolean.FALSE;
                    }
                    if (amount > 0.0f && !this.$scrollState.getCanScrollForward()) {
                        return Boolean.FALSE;
                    }
                    BuildersKt.launch$default((CoroutineScope)this.$scope, null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this.$scrollState, (float)var2_3, null){
                        private int label;
                        private /* synthetic */ ScrollState $scrollState;
                        private /* synthetic */ float $amount;
                        {
                            void var3_3;
                            void var2_2;
                            void var1_1;
                            this.$scrollState = var1_1;
                            this.$amount = var2_2;
                            super(2, (Continuation)var3_3);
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
                                    if (ScrollState.animateScrollTo$default((ScrollState)this.$scrollState, (int)((int)((float)this.$scrollState.getValue() + this.$amount)), null, (Continuation)((Continuation)this), (int)2, null) != object) return Unit.INSTANCE;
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
                    }), (int)3, null);
                    return Boolean.TRUE;
                }
            };
            $this$cache$iv.updateRememberedValue((Object)value$iv);
            object = value$iv;
        } else {
            object = it$iv3;
        }
        Function1 function1 = (Function1)object;
        Modifier modifier3 = FocusableKt.focusable$default((Modifier)FocusRequesterModifierKt.focusRequester((Modifier)KeyInputModifierKt.onKeyEvent((Modifier)modifier, (Function1)function1), (FocusRequester)focusRequester3), (boolean)false, null, (int)3, null);
        $composer.endReplaceGroup();
        return modifier3;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @FunctionKeyMeta(key=1500725070, startOffset=3502, endOffset=5628)
    private static final Modifier desktopKeyboardScroll$lambda$1(int $itemCount2, boolean $requestFocusOnMount, LazyListState $listState, boolean $horizontal, Modifier $this$composed, Composer $composer, int $changed) {
        Modifier modifier;
        Modifier modifier2;
        void $this$cache$iv;
        Function2 function2;
        Function2 value$iv;
        void $this$cache$iv2;
        Object this_$iv;
        CoroutineScope coroutineScope;
        CoroutineScope value$iv$iv;
        Composer $composer$iv;
        FocusRequester focusRequester;
        FocusRequester focusRequester2;
        Composer $this$cache$iv3;
        Object it$iv;
        Intrinsics.checkNotNullParameter((Object)$this$composed, (String)"$this$composed");
        $composer.startReplaceGroup(1500725070);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart((int)1500725070, (int)$changed, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.util.desktopKeyboardScroll.<anonymous> (DesktopKeyboardScroll.kt:85)");
        }
        if ((it$iv = ($this$cache$iv3 = $composer).rememberedValue()) == Composer.Companion.getEmpty()) {
            value$iv = new FocusRequester();
            $this$cache$iv3.updateRememberedValue((Object)value$iv);
            focusRequester2 = value$iv;
        } else {
            focusRequester2 = value$iv;
        }
        FocusRequester focusRequester3 = focusRequester = (FocusRequester)focusRequester2;
        Composer composer$iv = $composer$iv = $composer;
        Composer $this$cache$iv$iv = $composer$iv;
        Object it$iv$iv = $this$cache$iv$iv.rememberedValue();
        if (it$iv$iv == Composer.Companion.getEmpty()) {
            value$iv$iv = EffectsKt.createCompositionCoroutineScope((CoroutineContext)((CoroutineContext)EmptyCoroutineContext.INSTANCE), (Composer)composer$iv);
            $this$cache$iv$iv.updateRememberedValue((Object)value$iv$iv);
            coroutineScope = value$iv$iv;
        } else {
            coroutineScope = value$iv$iv;
        }
        CoroutineScope coroutineScope2 = coroutineScope;
        value$iv$iv = coroutineScope2;
        value$iv$iv = coroutineScope2;
        CoroutineScope scope = coroutineScope2;
        State currentItemCount = SnapshotStateKt.rememberUpdatedState((Object)$itemCount2, (Composer)$composer, (int)0);
        CompositionLocal $itemCount2 = (CompositionLocal)CompositionLocalsKt.getLocalDensity();
        $this$cache$iv$iv = $composer;
        this_$iv = $this$cache$iv$iv.consume((CompositionLocal)this_$iv);
        Density $this$desktopKeyboardScroll_u24lambda_u241_u241 = (Density)this_$iv;
        float linePx = $horizontal ? $this$desktopKeyboardScroll_u24lambda_u241_u241.toPx-0680j_4(Dp.constructor-impl((float)280.0f)) : $this$desktopKeyboardScroll_u24lambda_u241_u241.toPx-0680j_4(Dp.constructor-impl((float)72.0f));
        Object object = Unit.INSTANCE;
        $this$desktopKeyboardScroll_u24lambda_u241_u241 = $composer;
        boolean invalid$iv22 = $composer.changed($requestFocusOnMount);
        Object it$iv2 = $this$cache$iv2.rememberedValue();
        if (invalid$iv22 || it$iv2 == Composer.Companion.getEmpty()) {
            void var1_2;
            it$iv2 = object;
            object = it$iv2;
            value$iv = (Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>((boolean)var1_2, focusRequester3, null){
                private int label;
                private /* synthetic */ boolean $requestFocusOnMount;
                private /* synthetic */ FocusRequester $focusRequester;
                {
                    void var3_3;
                    void var2_2;
                    void var1_1;
                    this.$requestFocusOnMount = var1_1;
                    this.$focusRequester = var2_2;
                    super(2, (Continuation)var3_3);
                }

                /*
                 * WARNING - void declaration
                 */
                public final Object invokeSuspend(Object $result) {
                    void var1_1;
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    ResultKt.throwOnFailure((Object)var1_1);
                    if (this.$requestFocusOnMount) {
                        FocusRequester.requestFocus-3ESFkO8$default((FocusRequester)this.$focusRequester, (int)0, (int)1, null);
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
            $this$cache$iv2.updateRememberedValue((Object)value$iv);
            function2 = value$iv;
        } else {
            function2 = value$iv;
        }
        value$iv = function2;
        EffectsKt.LaunchedEffect((Object)object, (Function2)value$iv, (Composer)$composer, (int)6);
        Object object2 = $this$composed;
        Composer invalid$iv22 = $composer;
        boolean invalid$iv = $composer.changed((Object)currentItemCount) | $composer.changedInstance((Object)scope) | $composer.changed((Object)$listState) | $composer.changed($horizontal) | $composer.changed(linePx);
        it$iv2 = $this$cache$iv.rememberedValue();
        if (invalid$iv || it$iv2 == Composer.Companion.getEmpty()) {
            void var2_3;
            void var3_4;
            it$iv2 = object2;
            object2 = it$iv2;
            value$iv = (Function1)new Function1<KeyEvent, Boolean>((State<Integer>)currentItemCount, scope, (boolean)var3_4, (LazyListState)var2_3, linePx){
                private /* synthetic */ State<Integer> $currentItemCount;
                private /* synthetic */ CoroutineScope $scope;
                private /* synthetic */ boolean $horizontal;
                private /* synthetic */ LazyListState $listState;
                private /* synthetic */ float $linePx;
                {
                    void var3_3;
                    void var2_2;
                    void var1_1;
                    this.$currentItemCount = var1_1;
                    this.$scope = var2_2;
                    this.$horizontal = var3_3;
                    this.$listState = $listState;
                    this.$linePx = $linePx;
                }

                /*
                 * WARNING - void declaration
                 * Enabled force condition propagation
                 * Lifted jumps to return sites
                 */
                private Boolean invoke-ZmokQxo(Object event) {
                    float f;
                    void var1_1;
                    int n;
                    Intrinsics.checkNotNullParameter((Object)event, (String)"event");
                    if (!KeyEventType.equals-impl0((int)KeyEvent_desktopKt.getType-ZmokQxo((Object)event), (int)KeyEventType.Companion.getKeyDown-CS__XNY())) {
                        return Boolean.FALSE;
                    }
                    int count = ((Number)this.$currentItemCount.getValue()).intValue();
                    long l = KeyEvent_desktopKt.getKey-ZmokQxo((Object)event);
                    if (Key.equals-impl0((long)l, (long)Key.Companion.getMoveHome-EK5gGoQ())) {
                        if (count == 0) {
                            return Boolean.FALSE;
                        }
                        BuildersKt.launch$default((CoroutineScope)this.$scope, null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this.$listState, null){
                            private int label;
                            private /* synthetic */ LazyListState $listState;
                            {
                                void var2_2;
                                void var1_1;
                                this.$listState = var1_1;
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
                                        if (LazyListState.animateScrollToItem$default((LazyListState)this.$listState, (int)0, (int)0, (Continuation)((Continuation)this), (int)2, null) != object) return Unit.INSTANCE;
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
                        }), (int)3, null);
                        return Boolean.TRUE;
                    }
                    if (Key.equals-impl0((long)l, (long)Key.Companion.getMoveEnd-EK5gGoQ())) {
                        void var2_2;
                        if (count == 0) {
                            return Boolean.FALSE;
                        }
                        BuildersKt.launch$default((CoroutineScope)this.$scope, null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this.$listState, (int)var2_2, null){
                            private int label;
                            private /* synthetic */ LazyListState $listState;
                            private /* synthetic */ int $count;
                            {
                                void var3_3;
                                void var2_2;
                                void var1_1;
                                this.$listState = var1_1;
                                this.$count = var2_2;
                                super(2, (Continuation)var3_3);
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
                                        if (LazyListState.animateScrollToItem$default((LazyListState)this.$listState, (int)(this.$count - 1), (int)0, (Continuation)((Continuation)this), (int)2, null) != object) return Unit.INSTANCE;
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
                        }), (int)3, null);
                        return Boolean.TRUE;
                    }
                    if (this.$horizontal) {
                        long l2 = var4_5 = this.$listState.getLayoutInfo().getViewportSize-YbymL2g();
                        n = (int)(var4_5 >> 32);
                    } else {
                        long l3 = var4_5 = this.$listState.getLayoutInfo().getViewportSize-YbymL2g();
                        n = (int)var4_5;
                    }
                    float viewport = n;
                    long l4 = KeyEvent_desktopKt.getKey-ZmokQxo((Object)var1_1);
                    if (Key.equals-impl0((long)l4, (long)Key.Companion.getDirectionLeft-EK5gGoQ())) {
                        if (!this.$horizontal) return Boolean.FALSE;
                        f = -this.$linePx;
                    } else if (Key.equals-impl0((long)l4, (long)Key.Companion.getDirectionRight-EK5gGoQ())) {
                        if (!this.$horizontal) return Boolean.FALSE;
                        f = this.$linePx;
                    } else if (Key.equals-impl0((long)l4, (long)Key.Companion.getDirectionUp-EK5gGoQ())) {
                        if (this.$horizontal) return Boolean.FALSE;
                        f = -this.$linePx;
                    } else if (Key.equals-impl0((long)l4, (long)Key.Companion.getDirectionDown-EK5gGoQ())) {
                        if (this.$horizontal) return Boolean.FALSE;
                        f = this.$linePx;
                    } else if (Key.equals-impl0((long)l4, (long)Key.Companion.getPageUp-EK5gGoQ())) {
                        f = -viewport * 0.85f;
                    } else {
                        void var3_4;
                        if (!Key.equals-impl0((long)l4, (long)Key.Companion.getPageDown-EK5gGoQ())) return Boolean.FALSE;
                        f = var3_4 * 0.85f;
                    }
                    float amount = f;
                    if (f < 0.0f && !this.$listState.getCanScrollBackward()) {
                        return Boolean.FALSE;
                    }
                    if (amount > 0.0f && !this.$listState.getCanScrollForward()) {
                        return Boolean.FALSE;
                    }
                    BuildersKt.launch$default((CoroutineScope)this.$scope, null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this.$listState, amount, null){
                        private int label;
                        private /* synthetic */ LazyListState $listState;
                        private /* synthetic */ float $amount;
                        {
                            void var3_3;
                            void var2_2;
                            void var1_1;
                            this.$listState = var1_1;
                            this.$amount = var2_2;
                            super(2, (Continuation)var3_3);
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
                                    if (ScrollExtensionsKt.animateScrollBy$default((ScrollableState)((ScrollableState)this.$listState), (float)this.$amount, null, (Continuation)((Continuation)this), (int)2, null) != object) return Unit.INSTANCE;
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
                    }), (int)3, null);
                    return Boolean.TRUE;
                }
            };
            $this$cache$iv.updateRememberedValue((Object)value$iv);
            modifier = modifier2;
        } else {
            modifier = modifier2;
        }
        Function1 function1 = (Function1)modifier;
        modifier2 = FocusableKt.focusable$default((Modifier)FocusRequesterModifierKt.focusRequester((Modifier)KeyInputModifierKt.onKeyEvent((Modifier)object2, (Function1)function1), (FocusRequester)focusRequester3), (boolean)false, null, (int)3, null);
        $composer.endReplaceGroup();
        return modifier2;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @FunctionKeyMeta(key=951573834, startOffset=5780, endOffset=7474)
    private static final Modifier desktopKeyboardScroll$lambda$2(int $itemCount2, boolean $requestFocusOnMount, LazyGridState $gridState, Modifier $this$composed, Composer $composer, int $changed) {
        void v6;
        Modifier modifier;
        void $this$cache$iv;
        void var3_4;
        Function2 function2;
        Function2 value$iv;
        void $this$cache$iv2;
        Object this_$iv;
        CoroutineScope coroutineScope;
        CoroutineScope value$iv$iv;
        Composer $composer$iv;
        FocusRequester focusRequester;
        FocusRequester focusRequester2;
        Composer $this$cache$iv3;
        Object it$iv;
        Intrinsics.checkNotNullParameter((Object)$this$composed, (String)"$this$composed");
        $composer.startReplaceGroup(951573834);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart((int)951573834, (int)$changed, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.util.desktopKeyboardScroll.<anonymous> (DesktopKeyboardScroll.kt:142)");
        }
        if ((it$iv = ($this$cache$iv3 = $composer).rememberedValue()) == Composer.Companion.getEmpty()) {
            value$iv = new FocusRequester();
            $this$cache$iv3.updateRememberedValue((Object)value$iv);
            focusRequester2 = value$iv;
        } else {
            focusRequester2 = value$iv;
        }
        FocusRequester focusRequester3 = focusRequester = (FocusRequester)focusRequester2;
        Composer composer$iv = $composer$iv = $composer;
        Composer $this$cache$iv$iv = $composer$iv;
        Object it$iv$iv = $this$cache$iv$iv.rememberedValue();
        if (it$iv$iv == Composer.Companion.getEmpty()) {
            value$iv$iv = EffectsKt.createCompositionCoroutineScope((CoroutineContext)((CoroutineContext)EmptyCoroutineContext.INSTANCE), (Composer)composer$iv);
            $this$cache$iv$iv.updateRememberedValue((Object)value$iv$iv);
            coroutineScope = value$iv$iv;
        } else {
            coroutineScope = value$iv$iv;
        }
        CoroutineScope coroutineScope2 = coroutineScope;
        value$iv$iv = coroutineScope2;
        value$iv$iv = coroutineScope2;
        CoroutineScope scope = coroutineScope2;
        State currentItemCount = SnapshotStateKt.rememberUpdatedState((Object)$itemCount2, (Composer)$composer, (int)0);
        CompositionLocal $itemCount2 = (CompositionLocal)CompositionLocalsKt.getLocalDensity();
        $this$cache$iv$iv = $composer;
        this_$iv = $this$cache$iv$iv.consume((CompositionLocal)this_$iv);
        $this$cache$iv$iv = (Density)this_$iv;
        float linePx = $this$cache$iv$iv.toPx-0680j_4(Dp.constructor-impl((float)72.0f));
        Object object = Unit.INSTANCE;
        $this$cache$iv$iv = $composer;
        boolean invalid$iv22 = $composer.changed($requestFocusOnMount);
        Object it$iv2 = $this$cache$iv2.rememberedValue();
        if (invalid$iv22 || it$iv2 == Composer.Companion.getEmpty()) {
            void var1_2;
            it$iv2 = object;
            object = it$iv2;
            value$iv = (Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>((boolean)var1_2, focusRequester3, null){
                private int label;
                private /* synthetic */ boolean $requestFocusOnMount;
                private /* synthetic */ FocusRequester $focusRequester;
                {
                    void var3_3;
                    void var2_2;
                    void var1_1;
                    this.$requestFocusOnMount = var1_1;
                    this.$focusRequester = var2_2;
                    super(2, (Continuation)var3_3);
                }

                /*
                 * WARNING - void declaration
                 */
                public final Object invokeSuspend(Object $result) {
                    void var1_1;
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    ResultKt.throwOnFailure((Object)var1_1);
                    if (this.$requestFocusOnMount) {
                        FocusRequester.requestFocus-3ESFkO8$default((FocusRequester)this.$focusRequester, (int)0, (int)1, null);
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
            $this$cache$iv2.updateRememberedValue((Object)value$iv);
            function2 = value$iv;
        } else {
            function2 = value$iv;
        }
        value$iv = function2;
        EffectsKt.LaunchedEffect((Object)object, (Function2)value$iv, (Composer)$composer, (int)6);
        Object object2 = var3_4;
        Composer invalid$iv22 = $composer;
        boolean invalid$iv = $composer.changed((Object)currentItemCount) | $composer.changedInstance((Object)scope) | $composer.changed((Object)$gridState) | $composer.changed(linePx);
        it$iv2 = $this$cache$iv.rememberedValue();
        if (invalid$iv || it$iv2 == Composer.Companion.getEmpty()) {
            void var2_3;
            object2 = it$iv2 = object2;
            value$iv = (Function1)new Function1<KeyEvent, Boolean>((State<Integer>)currentItemCount, scope, (LazyGridState)var2_3, linePx){
                private /* synthetic */ State<Integer> $currentItemCount;
                private /* synthetic */ CoroutineScope $scope;
                private /* synthetic */ LazyGridState $gridState;
                private /* synthetic */ float $linePx;
                {
                    void var3_3;
                    void var2_2;
                    void var1_1;
                    this.$currentItemCount = var1_1;
                    this.$scope = var2_2;
                    this.$gridState = var3_3;
                    this.$linePx = $linePx;
                }

                /*
                 * WARNING - void declaration
                 */
                private Boolean invoke-ZmokQxo(Object event) {
                    float f;
                    void var1_1;
                    long l;
                    Intrinsics.checkNotNullParameter((Object)event, (String)"event");
                    if (!KeyEventType.equals-impl0((int)KeyEvent_desktopKt.getType-ZmokQxo((Object)event), (int)KeyEventType.Companion.getKeyDown-CS__XNY())) {
                        return Boolean.FALSE;
                    }
                    int count = ((Number)this.$currentItemCount.getValue()).intValue();
                    long l2 = KeyEvent_desktopKt.getKey-ZmokQxo((Object)event);
                    if (Key.equals-impl0((long)l2, (long)Key.Companion.getMoveHome-EK5gGoQ())) {
                        if (count == 0) {
                            return Boolean.FALSE;
                        }
                        BuildersKt.launch$default((CoroutineScope)this.$scope, null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this.$gridState, null){
                            private int label;
                            private /* synthetic */ LazyGridState $gridState;
                            {
                                void var2_2;
                                void var1_1;
                                this.$gridState = var1_1;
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
                                        if (LazyGridState.animateScrollToItem$default((LazyGridState)this.$gridState, (int)0, (int)0, (Continuation)((Continuation)this), (int)2, null) != object) return Unit.INSTANCE;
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
                        }), (int)3, null);
                        return Boolean.TRUE;
                    }
                    if (Key.equals-impl0((long)l2, (long)Key.Companion.getMoveEnd-EK5gGoQ())) {
                        void var2_2;
                        if (count == 0) {
                            return Boolean.FALSE;
                        }
                        BuildersKt.launch$default((CoroutineScope)this.$scope, null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this.$gridState, (int)var2_2, null){
                            private int label;
                            private /* synthetic */ LazyGridState $gridState;
                            private /* synthetic */ int $count;
                            {
                                void var3_3;
                                void var2_2;
                                void var1_1;
                                this.$gridState = var1_1;
                                this.$count = var2_2;
                                super(2, (Continuation)var3_3);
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
                                        if (LazyGridState.animateScrollToItem$default((LazyGridState)this.$gridState, (int)(this.$count - 1), (int)0, (Continuation)((Continuation)this), (int)2, null) != object) return Unit.INSTANCE;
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
                        }), (int)3, null);
                        return Boolean.TRUE;
                    }
                    long l3 = l = this.$gridState.getLayoutInfo().getViewportSize-YbymL2g();
                    float viewport = (int)l;
                    long l4 = KeyEvent_desktopKt.getKey-ZmokQxo((Object)var1_1);
                    if (Key.equals-impl0((long)l4, (long)Key.Companion.getDirectionUp-EK5gGoQ())) {
                        f = -this.$linePx;
                    } else if (Key.equals-impl0((long)l4, (long)Key.Companion.getDirectionDown-EK5gGoQ())) {
                        f = this.$linePx;
                    } else if (Key.equals-impl0((long)l4, (long)Key.Companion.getPageUp-EK5gGoQ())) {
                        f = -viewport * 0.85f;
                    } else if (Key.equals-impl0((long)l4, (long)Key.Companion.getPageDown-EK5gGoQ())) {
                        void var3_4;
                        f = var3_4 * 0.85f;
                    } else {
                        return Boolean.FALSE;
                    }
                    float amount = f;
                    if (f < 0.0f && !this.$gridState.getCanScrollBackward()) {
                        return Boolean.FALSE;
                    }
                    if (amount > 0.0f && !this.$gridState.getCanScrollForward()) {
                        return Boolean.FALSE;
                    }
                    BuildersKt.launch$default((CoroutineScope)this.$scope, null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this.$gridState, amount, null){
                        private int label;
                        private /* synthetic */ LazyGridState $gridState;
                        private /* synthetic */ float $amount;
                        {
                            void var3_3;
                            void var2_2;
                            void var1_1;
                            this.$gridState = var1_1;
                            this.$amount = var2_2;
                            super(2, (Continuation)var3_3);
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
                                    if (ScrollExtensionsKt.animateScrollBy$default((ScrollableState)((ScrollableState)this.$gridState), (float)this.$amount, null, (Continuation)((Continuation)this), (int)2, null) != object) return Unit.INSTANCE;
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
                    }), (int)3, null);
                    return Boolean.TRUE;
                }
            };
            $this$cache$iv.updateRememberedValue((Object)value$iv);
            v6 = modifier;
        } else {
            v6 = modifier;
        }
        Function1 function1 = (Function1)v6;
        modifier = FocusableKt.focusable$default((Modifier)FocusRequesterModifierKt.focusRequester((Modifier)KeyInputModifierKt.onKeyEvent((Modifier)object2, (Function1)function1), (FocusRequester)focusRequester3), (boolean)false, null, (int)3, null);
        $composer.endReplaceGroup();
        return modifier;
    }
}

