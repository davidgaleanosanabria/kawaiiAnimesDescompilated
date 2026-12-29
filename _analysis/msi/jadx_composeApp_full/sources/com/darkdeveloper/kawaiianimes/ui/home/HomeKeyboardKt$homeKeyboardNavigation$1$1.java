package com.darkdeveloper.kawaiianimes.ui.home;

import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.runtime.State;
import androidx.compose.ui.input.key.Key;
import androidx.compose.ui.input.key.KeyEvent;
import androidx.compose.ui.input.key.KeyEventType;
import androidx.compose.ui.input.key.KeyEvent_desktopKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;

/* JADX INFO: compiled from: HomeKeyboard.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/home/HomeKeyboardKt$homeKeyboardNavigation$1$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
@SourceDebugExtension({"SMAP\nHomeKeyboard.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HomeKeyboard.kt\ncom/darkdeveloper/kawaiianimes/ui/home/HomeKeyboardKt$homeKeyboardNavigation$1$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,74:1\n1#2:75\n60#3:76\n60#3:78\n90#4:77\n90#4:79\n*S KotlinDebug\n*F\n+ 1 HomeKeyboard.kt\ncom/darkdeveloper/kawaiianimes/ui/home/HomeKeyboardKt$homeKeyboardNavigation$1$1\n*L\n52#1:76\n53#1:78\n52#1:77\n53#1:79\n*E\n"})
final class HomeKeyboardKt$homeKeyboardNavigation$1$1 implements Function1<KeyEvent, Boolean> {
    private /* synthetic */ State<Function0<Unit>> $keyUse;
    private /* synthetic */ State<SectionKeys> $sectionKeysState;
    private /* synthetic */ State<Function1<Integer, Boolean>> $vertical;
    private /* synthetic */ CoroutineScope $scope;
    private /* synthetic */ LazyListState $listState;
    private /* synthetic */ float $linePx;
    private /* synthetic */ State<Function0<Unit>> $leaveToRail;

    HomeKeyboardKt$homeKeyboardNavigation$1$1(State<? extends Function0<Unit>> state, State<SectionKeys> state2, State<? extends Function1<? super Integer, Boolean>> state3, CoroutineScope $scope, LazyListState $listState, float $linePx, State<? extends Function0<Unit>> state4) {
        this.$keyUse = state;
        this.$sectionKeysState = state2;
        this.$vertical = state3;
        this.$scope = $scope;
        this.$listState = $listState;
        this.$linePx = $linePx;
        this.$leaveToRail = state4;
    }

    /* JADX WARN: Code duplicated, block: B:61:0x0261  */
    /* JADX INFO: renamed from: invoke-ZmokQxo, reason: not valid java name */
    private Boolean m1257invokeZmokQxo(Object event) {
        boolean zScrollBy;
        Intrinsics.checkNotNullParameter(event, "event");
        if (!KeyEventType.equals-impl0(KeyEvent_desktopKt.getType-ZmokQxo(event), KeyEventType.Companion.getKeyDown-CS__XNY())) {
            return Boolean.FALSE;
        }
        if (HomeScreenKt.getNAVIGATION_KEYS().contains(Key.box-impl(KeyEvent_desktopKt.getKey-ZmokQxo(event)))) {
            ((Function0) this.$keyUse.getValue()).invoke();
        }
        long j = KeyEvent_desktopKt.getKey-ZmokQxo(event);
        if (Key.equals-impl0(j, Key.Companion.getDirectionLeft-EK5gGoQ())) {
            SectionKeys keys = (SectionKeys) this.$sectionKeysState.getValue();
            if (keys != null) {
                State<Function0<Unit>> state = this.$leaveToRail;
                if (((Boolean) keys.getAtStart().invoke()).booleanValue()) {
                    ((Function0) state.getValue()).invoke();
                } else {
                    keys.getMove().invoke(-1);
                }
                zScrollBy = true;
            } else {
                zScrollBy = false;
            }
        } else if (Key.equals-impl0(j, Key.Companion.getDirectionRight-EK5gGoQ())) {
            SectionKeys sectionKeys = (SectionKeys) this.$sectionKeysState.getValue();
            if (sectionKeys != null) {
                sectionKeys.getMove().invoke(1);
                zScrollBy = true;
            } else {
                zScrollBy = false;
            }
        } else if (Key.equals-impl0(j, Key.Companion.getEnter-EK5gGoQ()) || Key.equals-impl0(j, Key.Companion.getNumPadEnter-EK5gGoQ())) {
            SectionKeys sectionKeys2 = (SectionKeys) this.$sectionKeysState.getValue();
            if (sectionKeys2 != null) {
                sectionKeys2.getEnter().invoke();
                zScrollBy = true;
            } else {
                zScrollBy = false;
            }
        } else if (Key.equals-impl0(j, Key.Companion.getDirectionUp-EK5gGoQ())) {
            zScrollBy = ((Boolean) ((Function1) this.$vertical.getValue()).invoke(-1)).booleanValue() || HomeKeyboardKt.scrollBy(this.$scope, this.$listState, -this.$linePx);
        } else if (Key.equals-impl0(j, Key.Companion.getDirectionDown-EK5gGoQ())) {
            zScrollBy = ((Boolean) ((Function1) this.$vertical.getValue()).invoke(1)).booleanValue() || HomeKeyboardKt.scrollBy(this.$scope, this.$listState, this.$linePx);
        } else if (Key.equals-impl0(j, Key.Companion.getPageUp-EK5gGoQ())) {
            CoroutineScope coroutineScope = this.$scope;
            LazyListState lazyListState = this.$listState;
            zScrollBy = HomeKeyboardKt.scrollBy(coroutineScope, coroutineScope, (-((int) this.$listState.getLayoutInfo().getViewportSize-YbymL2g())) * 0.85f);
        } else if (Key.equals-impl0(j, Key.Companion.getPageDown-EK5gGoQ())) {
            CoroutineScope coroutineScope2 = this.$scope;
            LazyListState lazyListState2 = this.$listState;
            zScrollBy = HomeKeyboardKt.scrollBy(coroutineScope2, coroutineScope2, ((int) this.$listState.getLayoutInfo().getViewportSize-YbymL2g()) * 0.85f);
        } else if (Key.equals-impl0(j, Key.Companion.getMoveHome-EK5gGoQ())) {
            BuildersKt.launch$default(this.$scope, (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass4(this.$listState, null), 3, (Object) null);
            zScrollBy = true;
        } else if (Key.equals-impl0(j, Key.Companion.getMoveEnd-EK5gGoQ())) {
            BuildersKt.launch$default(this.$scope, (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass5(this.$listState, null), 3, (Object) null);
            zScrollBy = true;
        } else {
            zScrollBy = false;
        }
        return Boolean.valueOf(zScrollBy);
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.home.HomeKeyboardKt$homeKeyboardNavigation$1$1$4, reason: invalid class name */
    /* JADX INFO: compiled from: HomeKeyboard.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/home/HomeKeyboardKt$homeKeyboardNavigation$1$1$4.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
    @DebugMetadata(f = "HomeKeyboard.kt", l = {55}, nl = {-1}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.home.HomeKeyboardKt$homeKeyboardNavigation$1$1$4", v = 2)
    static final class AnonymousClass4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private int label;
        private /* synthetic */ LazyListState $listState;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass4(LazyListState $listState, Continuation<? super AnonymousClass4> continuation) {
            super(2, continuation);
            this.$listState = $listState;
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            return new AnonymousClass4(this.$listState, continuation);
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

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.home.HomeKeyboardKt$homeKeyboardNavigation$1$1$5, reason: invalid class name */
    /* JADX INFO: compiled from: HomeKeyboard.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/home/HomeKeyboardKt$homeKeyboardNavigation$1$1$5.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
    @DebugMetadata(f = "HomeKeyboard.kt", l = {59}, nl = {-1}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.home.HomeKeyboardKt$homeKeyboardNavigation$1$1$5", v = 2)
    static final class AnonymousClass5 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private int label;
        private /* synthetic */ LazyListState $listState;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass5(LazyListState $listState, Continuation<? super AnonymousClass5> continuation) {
            super(2, continuation);
            this.$listState = $listState;
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            return new AnonymousClass5(this.$listState, continuation);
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
                    if (LazyListState.animateScrollToItem$default(this.$listState, RangesKt.coerceAtLeast(this.$listState.getLayoutInfo().getTotalItemsCount() - 1, 0), 0, (Continuation) this, 2, (Object) null) == coroutine_suspended) {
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

    /* JADX WARN: Code duplicated, block: B:59:0x0271  */
    public final /* bridge */ /* synthetic */ Object invoke(Object p1) {
        boolean zScrollBy;
        Object obj = ((KeyEvent) p1).unbox-impl();
        Intrinsics.checkNotNullParameter(obj, "event");
        if (KeyEventType.equals-impl0(KeyEvent_desktopKt.getType-ZmokQxo(obj), KeyEventType.Companion.getKeyDown-CS__XNY())) {
            if (HomeScreenKt.getNAVIGATION_KEYS().contains(Key.box-impl(KeyEvent_desktopKt.getKey-ZmokQxo(obj)))) {
                ((Function0) this.$keyUse.getValue()).invoke();
            }
            long j = KeyEvent_desktopKt.getKey-ZmokQxo(obj);
            if (Key.equals-impl0(j, Key.Companion.getDirectionLeft-EK5gGoQ())) {
                SectionKeys sectionKeys = (SectionKeys) this.$sectionKeysState.getValue();
                if (sectionKeys != null) {
                    State<Function0<Unit>> state = this.$leaveToRail;
                    if (((Boolean) sectionKeys.getAtStart().invoke()).booleanValue()) {
                        ((Function0) state.getValue()).invoke();
                    } else {
                        sectionKeys.getMove().invoke(-1);
                    }
                    zScrollBy = true;
                } else {
                    zScrollBy = false;
                }
            } else if (Key.equals-impl0(j, Key.Companion.getDirectionRight-EK5gGoQ())) {
                SectionKeys sectionKeys2 = (SectionKeys) this.$sectionKeysState.getValue();
                if (sectionKeys2 != null) {
                    sectionKeys2.getMove().invoke(1);
                    zScrollBy = true;
                } else {
                    zScrollBy = false;
                }
            } else if (Key.equals-impl0(j, Key.Companion.getEnter-EK5gGoQ()) || Key.equals-impl0(j, Key.Companion.getNumPadEnter-EK5gGoQ())) {
                SectionKeys sectionKeys3 = (SectionKeys) this.$sectionKeysState.getValue();
                if (sectionKeys3 != null) {
                    sectionKeys3.getEnter().invoke();
                    zScrollBy = true;
                } else {
                    zScrollBy = false;
                }
            } else if (Key.equals-impl0(j, Key.Companion.getDirectionUp-EK5gGoQ())) {
                zScrollBy = ((Boolean) ((Function1) this.$vertical.getValue()).invoke(-1)).booleanValue() || HomeKeyboardKt.scrollBy(this.$scope, this.$listState, -this.$linePx);
            } else if (Key.equals-impl0(j, Key.Companion.getDirectionDown-EK5gGoQ())) {
                zScrollBy = ((Boolean) ((Function1) this.$vertical.getValue()).invoke(1)).booleanValue() || HomeKeyboardKt.scrollBy(this.$scope, this.$listState, this.$linePx);
            } else if (Key.equals-impl0(j, Key.Companion.getPageUp-EK5gGoQ())) {
                CoroutineScope coroutineScope = this.$scope;
                LazyListState lazyListState = this.$listState;
                zScrollBy = HomeKeyboardKt.scrollBy(coroutineScope, coroutineScope, (-((int) this.$listState.getLayoutInfo().getViewportSize-YbymL2g())) * 0.85f);
            } else if (Key.equals-impl0(j, Key.Companion.getPageDown-EK5gGoQ())) {
                CoroutineScope coroutineScope2 = this.$scope;
                LazyListState lazyListState2 = this.$listState;
                zScrollBy = HomeKeyboardKt.scrollBy(coroutineScope2, coroutineScope2, ((int) this.$listState.getLayoutInfo().getViewportSize-YbymL2g()) * 0.85f);
            } else if (Key.equals-impl0(j, Key.Companion.getMoveHome-EK5gGoQ())) {
                BuildersKt.launch$default(this.$scope, (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass4(this.$listState, null), 3, (Object) null);
                zScrollBy = true;
            } else if (Key.equals-impl0(j, Key.Companion.getMoveEnd-EK5gGoQ())) {
                BuildersKt.launch$default(this.$scope, (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass5(this.$listState, null), 3, (Object) null);
                zScrollBy = true;
            } else {
                zScrollBy = false;
            }
        } else {
            zScrollBy = false;
        }
        return Boolean.valueOf(zScrollBy);
    }
}
