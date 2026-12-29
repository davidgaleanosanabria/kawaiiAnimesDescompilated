package com.darkdeveloper.kawaiianimes.ui.navigation;

import androidx.compose.foundation.relocation.BringIntoViewRequester;
import androidx.compose.runtime.MutableState;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.unit.IntSize;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: DesktopRail.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/navigation/DesktopRailKt$RailEntry$1$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
@DebugMetadata(f = "DesktopRail.kt", l = {107}, nl = {108}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.navigation.DesktopRailKt$RailEntry$1$1", v = 2)
final class DesktopRailKt$RailEntry$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    private int label;
    private /* synthetic */ boolean $selected;
    private /* synthetic */ boolean $keyboardFocused;
    private /* synthetic */ BringIntoViewRequester $reveal;
    private /* synthetic */ MutableState<IntSize> $measuredSize$delegate;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DesktopRailKt$RailEntry$1$1(boolean $selected, boolean $keyboardFocused, BringIntoViewRequester $reveal, MutableState<IntSize> mutableState, Continuation<? super DesktopRailKt$RailEntry$1$1> continuation) {
        super(2, continuation);
        this.$selected = $selected;
        this.$keyboardFocused = $keyboardFocused;
        this.$reveal = $reveal;
        this.$measuredSize$delegate = mutableState;
    }

    public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
        return new DesktopRailKt$RailEntry$1$1(this.$selected, this.$keyboardFocused, this.$reveal, this.$measuredSize$delegate, continuation);
    }

    private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
        return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object $result) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                if (!IntSize.equals-impl0(DesktopRailKt.RailEntry$lambda$2(this.$measuredSize$delegate), IntSize.Companion.getZero-YbymL2g()) && (this.$selected || this.$keyboardFocused)) {
                    this.label = 1;
                    if (BringIntoViewRequester.bringIntoView$default(this.$reveal, (Rect) null, (Continuation) this, 1, (Object) null) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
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
