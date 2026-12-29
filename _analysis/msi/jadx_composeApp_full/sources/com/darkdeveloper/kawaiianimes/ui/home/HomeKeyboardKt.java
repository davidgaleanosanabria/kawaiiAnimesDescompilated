package com.darkdeveloper.kawaiianimes.ui.home;

import androidx.compose.animation.core.AnimationSpec;
import androidx.compose.foundation.gestures.ScrollExtensionsKt;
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
import androidx.compose.ui.input.key.KeyInputModifierKt;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import com.darkdeveloper.kawaiianimes.ui.components.KeyboardFocusGuardKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;

/* JADX INFO: compiled from: HomeKeyboard.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/home/HomeKeyboardKt.class */
@Metadata(mv = {2, 4, 0}, k = 2, xi = 48, d1 = {"\u0000H\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\u001aa\u0010\u0000\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\rH\u0001b\u0002\b\u0011¢\u0006\u0002\u0010\u0010\u001a \u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0015\u001a\u00020\u0016H\u0000¨\u0006\u0017"}, d2 = {"homeKeyboardNavigation", "Landroidx/compose/ui/Modifier;", "listState", "Landroidx/compose/foundation/lazy/LazyListState;", "refocusOn", "", "keys", "Lcom/darkdeveloper/kawaiianimes/ui/home/SectionKeys;", "onLeaveToRail", "Lkotlin/Function0;", "", "onKeyUse", "onVerticalStep", "Lkotlin/Function1;", "", "", "(Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/lazy/LazyListState;Ljava/lang/Object;Lcom/darkdeveloper/kawaiianimes/ui/home/SectionKeys;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/Modifier;", "Landroidx/compose/runtime/Composable;", "scrollBy", "scope", "Lkotlinx/coroutines/CoroutineScope;", "amount", "", "KawaiiAnimesKMP:composeApp"})
@SourceDebugExtension({"SMAP\nHomeKeyboard.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HomeKeyboard.kt\ncom/darkdeveloper/kawaiianimes/ui/home/HomeKeyboardKt\n+ 2 Effects.kt\nandroidx/compose/runtime/EffectsKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Effects.kt\nandroidx/compose/runtime/EffectsKt$rememberCoroutineScope$1\n+ 5 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 6 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 7 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,74:1\n869#2:75\n866#2,6:76\n1047#3,3:82\n1050#3,3:86\n1047#3,6:92\n867#4:85\n75#5:89\n1#6:90\n142#7:91\n*S KotlinDebug\n*F\n+ 1 HomeKeyboard.kt\ncom/darkdeveloper/kawaiianimes/ui/home/HomeKeyboardKt\n*L\n32#1:75\n32#1:76,6\n32#1:82,3\n32#1:86,3\n40#1:92,6\n32#1:85\n37#1:89\n37#1:91\n*E\n"})
public final class HomeKeyboardKt {
    @FunctionKeyMeta(key = 650156962, startOffset = 953, endOffset = 2962)
    @Composable
    public static final Modifier homeKeyboardNavigation(Modifier $this$homeKeyboardNavigation, LazyListState listState, Object refocusOn, SectionKeys keys, Function0<Unit> function0, Function0<Unit> function1, Function1<? super Integer, Boolean> function2, Composer $composer, int $changed) {
        Object obj;
        Object obj2;
        Intrinsics.checkNotNullParameter($this$homeKeyboardNavigation, "<this>");
        Intrinsics.checkNotNullParameter(listState, "listState");
        Intrinsics.checkNotNullParameter(function0, "onLeaveToRail");
        Intrinsics.checkNotNullParameter(function1, "onKeyUse");
        Intrinsics.checkNotNullParameter(function2, "onVerticalStep");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(650156962, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.home.homeKeyboardNavigation (HomeKeyboard.kt:30)");
        }
        Object it$iv$iv = $composer.rememberedValue();
        if (it$iv$iv == Composer.Companion.getEmpty()) {
            Object value$iv$iv = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, $composer);
            $composer.updateRememberedValue(value$iv$iv);
            obj = value$iv$iv;
        } else {
            obj = it$iv$iv;
        }
        CoroutineScope scope = (CoroutineScope) obj;
        State sectionKeysState = SnapshotStateKt.rememberUpdatedState(keys, $composer, SectionKeys.$stable | (14 & ($changed >> 9)));
        State leaveToRail = SnapshotStateKt.rememberUpdatedState(function0, $composer, 14 & ($changed >> 12));
        State keyUse = SnapshotStateKt.rememberUpdatedState(function1, $composer, 14 & ($changed >> 15));
        State vertical = SnapshotStateKt.rememberUpdatedState(function2, $composer, 14 & ($changed >> 18));
        CompositionLocal this_$iv = CompositionLocalsKt.getLocalDensity();
        float linePx = ((Density) $composer.consume(this_$iv)).toPx-0680j_4(Dp.constructor-impl(72.0f));
        Modifier modifier = $this$homeKeyboardNavigation;
        boolean invalid$iv = $composer.changed(keyUse) | $composer.changed(sectionKeysState) | $composer.changed(leaveToRail) | $composer.changed(vertical) | $composer.changedInstance(scope) | (((($changed & 112) ^ 48) > 32 && $composer.changed(listState)) || ($changed & 48) == 32) | $composer.changed(linePx);
        Object it$iv = $composer.rememberedValue();
        if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
            Object value$iv = (Function1) new HomeKeyboardKt$homeKeyboardNavigation$1$1(keyUse, sectionKeysState, vertical, scope, listState, linePx, leaveToRail);
            modifier = modifier;
            $composer.updateRememberedValue(value$iv);
            obj2 = value$iv;
        } else {
            obj2 = it$iv;
        }
        return KeyboardFocusGuardKt.keyboardFocusGuard(KeyInputModifierKt.onKeyEvent(modifier, (Function1) obj2), refocusOn, false, $composer, 112 & ($changed >> 3), 2);
    }

    public static final boolean scrollBy(CoroutineScope scope, LazyListState listState, float amount) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(listState, "listState");
        if (amount < 0.0f && !listState.getCanScrollBackward()) {
            return false;
        }
        if (amount > 0.0f && !listState.getCanScrollForward()) {
            return false;
        }
        BuildersKt.launch$default(scope, (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass1(listState, amount, null), 3, (Object) null);
        return true;
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.home.HomeKeyboardKt$scrollBy$1, reason: invalid class name */
    /* JADX INFO: compiled from: HomeKeyboard.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/home/HomeKeyboardKt$scrollBy$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
    @DebugMetadata(f = "HomeKeyboard.kt", l = {71}, nl = {-1}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.home.HomeKeyboardKt$scrollBy$1", v = 2)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private int label;
        private /* synthetic */ LazyListState $listState;
        private /* synthetic */ float $amount;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(LazyListState $listState, float $amount, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$listState = $listState;
            this.$amount = $amount;
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            return new AnonymousClass1(this.$listState, this.$amount, continuation);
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
}
