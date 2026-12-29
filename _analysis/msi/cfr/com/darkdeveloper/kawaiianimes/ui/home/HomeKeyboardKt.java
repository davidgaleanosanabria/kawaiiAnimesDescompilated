/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.foundation.gestures.ScrollExtensionsKt
 *  androidx.compose.foundation.gestures.ScrollableState
 *  androidx.compose.foundation.lazy.LazyListState
 *  androidx.compose.runtime.Composable
 *  androidx.compose.runtime.Composer
 *  androidx.compose.runtime.ComposerKt
 *  androidx.compose.runtime.CompositionLocal
 *  androidx.compose.runtime.EffectsKt
 *  androidx.compose.runtime.SnapshotStateKt
 *  androidx.compose.runtime.State
 *  androidx.compose.runtime.internal.FunctionKeyMeta
 *  androidx.compose.ui.Modifier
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
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.ranges.RangesKt
 *  kotlinx.coroutines.BuildersKt
 *  kotlinx.coroutines.CoroutineScope
 */
package com.darkdeveloper.kawaiianimes.ui.home;

import androidx.compose.foundation.gestures.ScrollExtensionsKt;
import androidx.compose.foundation.gestures.ScrollableState;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.internal.FunctionKeyMeta;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.input.key.Key;
import androidx.compose.ui.input.key.KeyEvent;
import androidx.compose.ui.input.key.KeyEventType;
import androidx.compose.ui.input.key.KeyEvent_desktopKt;
import androidx.compose.ui.input.key.KeyInputModifierKt;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import com.darkdeveloper.kawaiianimes.ui.components.KeyboardFocusGuardKt;
import com.darkdeveloper.kawaiianimes.ui.home.HomeScreenKt;
import com.darkdeveloper.kawaiianimes.ui.home.SectionKeys;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;

@Metadata(mv={2, 4, 0}, k=2, xi=48, d1={"\u0000H\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\u001aa\u0010\u0000\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\rH\u0001b\u0002\b\u0011\u00a2\u0006\u0002\u0010\u0010\u001a \u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0015\u001a\u00020\u0016H\u0000\u00a8\u0006\u0017"}, d2={"homeKeyboardNavigation", "Landroidx/compose/ui/Modifier;", "listState", "Landroidx/compose/foundation/lazy/LazyListState;", "refocusOn", "", "keys", "Lcom/darkdeveloper/kawaiianimes/ui/home/SectionKeys;", "onLeaveToRail", "Lkotlin/Function0;", "", "onKeyUse", "onVerticalStep", "Lkotlin/Function1;", "", "", "(Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/lazy/LazyListState;Ljava/lang/Object;Lcom/darkdeveloper/kawaiianimes/ui/home/SectionKeys;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/Modifier;", "Landroidx/compose/runtime/Composable;", "scrollBy", "scope", "Lkotlinx/coroutines/CoroutineScope;", "amount", "", "KawaiiAnimesKMP:composeApp"})
@SourceDebugExtension(value={"SMAP\nHomeKeyboard.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HomeKeyboard.kt\ncom/darkdeveloper/kawaiianimes/ui/home/HomeKeyboardKt\n+ 2 Effects.kt\nandroidx/compose/runtime/EffectsKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Effects.kt\nandroidx/compose/runtime/EffectsKt$rememberCoroutineScope$1\n+ 5 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 6 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 7 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,74:1\n869#2:75\n866#2,6:76\n1047#3,3:82\n1050#3,3:86\n1047#3,6:92\n867#4:85\n75#5:89\n1#6:90\n142#7:91\n*S KotlinDebug\n*F\n+ 1 HomeKeyboard.kt\ncom/darkdeveloper/kawaiianimes/ui/home/HomeKeyboardKt\n*L\n32#1:75\n32#1:76,6\n32#1:82,3\n32#1:86,3\n40#1:92,6\n32#1:85\n37#1:89\n37#1:91\n*E\n"})
public final class HomeKeyboardKt {
    /*
     * WARNING - void declaration
     */
    @Composable
    @FunctionKeyMeta(key=650156962, startOffset=953, endOffset=2962)
    public static final Modifier homeKeyboardNavigation(Modifier $this$homeKeyboardNavigation, LazyListState listState, Object refocusOn, SectionKeys keys, Function0<Unit> onLeaveToRail, Function0<Unit> onKeyUse, Function1<? super Integer, Boolean> onVerticalStep, Composer $composer, int $changed) {
        void var2_2;
        Object object;
        Modifier $this$cache$iv;
        void this_$iv;
        Object object2;
        CoroutineScope value$iv$iv;
        Composer $composer$iv;
        Intrinsics.checkNotNullParameter((Object)$this$homeKeyboardNavigation, (String)"<this>");
        Intrinsics.checkNotNullParameter((Object)listState, (String)"listState");
        Intrinsics.checkNotNullParameter(onLeaveToRail, (String)"onLeaveToRail");
        Intrinsics.checkNotNullParameter(onKeyUse, (String)"onKeyUse");
        Intrinsics.checkNotNullParameter(onVerticalStep, (String)"onVerticalStep");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart((int)650156962, (int)$changed, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.home.homeKeyboardNavigation (HomeKeyboard.kt:30)");
        }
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
        State sectionKeysState = SnapshotStateKt.rememberUpdatedState((Object)keys, (Composer)$composer, (int)(SectionKeys.$stable | 0xE & $changed >> 9));
        State leaveToRail = SnapshotStateKt.rememberUpdatedState(onLeaveToRail, (Composer)$composer, (int)(0xE & $changed >> 12));
        State keyUse = SnapshotStateKt.rememberUpdatedState(onKeyUse, (Composer)$composer, (int)(0xE & $changed >> 15));
        State vertical = SnapshotStateKt.rememberUpdatedState(onVerticalStep, (Composer)$composer, (int)(0xE & $changed >> 18));
        $this$cache$iv$iv = (CompositionLocal)CompositionLocalsKt.getLocalDensity();
        onVerticalStep = $composer;
        onVerticalStep = onVerticalStep.consume((CompositionLocal)this_$iv);
        onVerticalStep = (Density)onVerticalStep;
        float linePx = onVerticalStep.toPx-0680j_4(Dp.constructor-impl((float)72.0f));
        Object object3 = $this$homeKeyboardNavigation;
        $this$homeKeyboardNavigation = $composer;
        boolean invalid$iv = $composer.changed((Object)keyUse) | $composer.changed((Object)sectionKeysState) | $composer.changed((Object)leaveToRail) | $composer.changed((Object)vertical) | $composer.changedInstance((Object)scope) | (($changed & 0x70 ^ 0x30) > 32 && $composer.changed((Object)listState) || ($changed & 0x30) == 32) | $composer.changed(linePx);
        Object it$iv = $this$cache$iv.rememberedValue();
        if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
            Modifier modifier;
            void var1_1;
            void var3_3;
            it$iv = object3;
            object3 = it$iv;
            Function1 value$iv = (Function1)new Function1<KeyEvent, Boolean>((State<? extends Function0<Unit>>)keyUse, (State<SectionKeys>)var3_3, (State<? extends Function1<? super Integer, Boolean>>)vertical, scope, (LazyListState)var1_1, linePx, (State<? extends Function0<Unit>>)leaveToRail){
                private /* synthetic */ State<Function0<Unit>> $keyUse;
                private /* synthetic */ State<SectionKeys> $sectionKeysState;
                private /* synthetic */ State<Function1<Integer, Boolean>> $vertical;
                private /* synthetic */ CoroutineScope $scope;
                private /* synthetic */ LazyListState $listState;
                private /* synthetic */ float $linePx;
                private /* synthetic */ State<Function0<Unit>> $leaveToRail;
                {
                    void var3_3;
                    void var2_2;
                    void var1_1;
                    this.$keyUse = var1_1;
                    this.$sectionKeysState = var2_2;
                    this.$vertical = var3_3;
                    this.$scope = $scope;
                    this.$listState = $listState;
                    this.$linePx = $linePx;
                    this.$leaveToRail = $leaveToRail;
                }

                /*
                 * Enabled aggressive block sorting
                 */
                private Boolean invoke-ZmokQxo(Object event) {
                    boolean bl;
                    SectionKeys sectionKeys;
                    long l;
                    Intrinsics.checkNotNullParameter((Object)event, (String)"event");
                    if (!KeyEventType.equals-impl0((int)KeyEvent_desktopKt.getType-ZmokQxo((Object)event), (int)KeyEventType.Companion.getKeyDown-CS__XNY())) {
                        return Boolean.FALSE;
                    }
                    if (HomeScreenKt.getNAVIGATION_KEYS().contains(Key.box-impl((long)KeyEvent_desktopKt.getKey-ZmokQxo((Object)event)))) {
                        ((Function0)this.$keyUse.getValue()).invoke();
                    }
                    if (Key.equals-impl0((long)(l = KeyEvent_desktopKt.getKey-ZmokQxo((Object)sectionKeys)), (long)Key.Companion.getDirectionLeft-EK5gGoQ())) {
                        SectionKeys sectionKeys2 = (SectionKeys)this.$sectionKeysState.getValue();
                        if (sectionKeys2 != null) {
                            sectionKeys = sectionKeys2;
                            State<Function0<Unit>> state2 = this.$leaveToRail;
                            SectionKeys keys = sectionKeys;
                            if (((Boolean)keys.getAtStart().invoke()).booleanValue()) {
                                ((Function0)state2.getValue()).invoke();
                            } else {
                                keys.getMove().invoke((Object)-1);
                            }
                            bl = true;
                            return bl;
                        }
                    } else if (Key.equals-impl0((long)l, (long)Key.Companion.getDirectionRight-EK5gGoQ())) {
                        SectionKeys sectionKeys3 = (SectionKeys)this.$sectionKeysState.getValue();
                        if (sectionKeys3 != null) {
                            SectionKeys sectionKeys4 = sectionKeys3;
                            sectionKeys3.getMove().invoke((Object)1);
                            bl = true;
                            return bl;
                        }
                    } else if (Key.equals-impl0((long)l, (long)Key.Companion.getEnter-EK5gGoQ()) || Key.equals-impl0((long)l, (long)Key.Companion.getNumPadEnter-EK5gGoQ())) {
                        SectionKeys sectionKeys5 = (SectionKeys)this.$sectionKeysState.getValue();
                        if (sectionKeys5 != null) {
                            SectionKeys sectionKeys6 = sectionKeys5;
                            sectionKeys5.getEnter().invoke();
                            bl = true;
                            return bl;
                        }
                    } else {
                        if (Key.equals-impl0((long)l, (long)Key.Companion.getDirectionUp-EK5gGoQ())) {
                            if (!((Boolean)((Function1)this.$vertical.getValue()).invoke((Object)-1)).booleanValue() && !HomeKeyboardKt.scrollBy(this.$scope, this.$listState, -this.$linePx)) {
                                bl = false;
                                return bl;
                            }
                            bl = true;
                            return bl;
                        }
                        if (Key.equals-impl0((long)l, (long)Key.Companion.getDirectionDown-EK5gGoQ())) {
                            if (!((Boolean)((Function1)this.$vertical.getValue()).invoke((Object)1)).booleanValue() && !HomeKeyboardKt.scrollBy(this.$scope, this.$listState, this.$linePx)) {
                                bl = false;
                                return bl;
                            }
                            bl = true;
                            return bl;
                        }
                        if (Key.equals-impl0((long)l, (long)Key.Companion.getPageUp-EK5gGoQ())) {
                            long l2;
                            long l3 = l2 = this.$listState.getLayoutInfo().getViewportSize-YbymL2g();
                            bl = HomeKeyboardKt.scrollBy(this.$scope, this.$listState, (float)(-((int)l2)) * 0.85f);
                            return bl;
                        }
                        if (Key.equals-impl0((long)l, (long)Key.Companion.getPageDown-EK5gGoQ())) {
                            long l4;
                            long l5 = l4 = this.$listState.getLayoutInfo().getViewportSize-YbymL2g();
                            bl = HomeKeyboardKt.scrollBy(this.$scope, this.$listState, (float)((int)l4) * 0.85f);
                            return bl;
                        }
                        if (Key.equals-impl0((long)l, (long)Key.Companion.getMoveHome-EK5gGoQ())) {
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
                            bl = true;
                            return bl;
                        }
                        if (Key.equals-impl0((long)l, (long)Key.Companion.getMoveEnd-EK5gGoQ())) {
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
                                            if (LazyListState.animateScrollToItem$default((LazyListState)this.$listState, (int)RangesKt.coerceAtLeast((int)(this.$listState.getLayoutInfo().getTotalItemsCount() - 1), (int)0), (int)0, (Continuation)((Continuation)this), (int)2, null) != object) return Unit.INSTANCE;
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
                            bl = true;
                            return bl;
                        }
                    }
                    bl = false;
                    return bl;
                }
            };
            modifier.updateRememberedValue((Object)value$iv);
            object = value$iv;
        } else {
            object = it$iv;
        }
        Function1 function1 = (Function1)object;
        Modifier modifier = KeyboardFocusGuardKt.keyboardFocusGuard(KeyInputModifierKt.onKeyEvent((Modifier)object3, (Function1)function1), var2_2, false, $composer, 0x70 & $changed >> 3, 2);
        return modifier;
    }

    /*
     * WARNING - void declaration
     */
    public static final boolean scrollBy(CoroutineScope scope, LazyListState listState, float amount) {
        void var2_2;
        void var1_1;
        CoroutineScope coroutineScope;
        Intrinsics.checkNotNullParameter((Object)scope, (String)"scope");
        Intrinsics.checkNotNullParameter((Object)listState, (String)"listState");
        if (amount < 0.0f && !listState.getCanScrollBackward()) {
            return false;
        }
        if (amount > 0.0f && !listState.getCanScrollForward()) {
            return false;
        }
        BuildersKt.launch$default((CoroutineScope)coroutineScope, null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>((LazyListState)var1_1, (float)var2_2, null){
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
        return true;
    }
}

