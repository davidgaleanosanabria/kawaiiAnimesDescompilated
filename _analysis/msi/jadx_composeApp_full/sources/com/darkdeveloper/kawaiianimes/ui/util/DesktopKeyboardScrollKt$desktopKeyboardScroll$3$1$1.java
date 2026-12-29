package com.darkdeveloper.kawaiianimes.ui.util;

import androidx.compose.ui.focus.FocusRequester;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: DesktopKeyboardScroll.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/util/DesktopKeyboardScrollKt$desktopKeyboardScroll$3$1$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
@DebugMetadata(f = "DesktopKeyboardScroll.kt", l = {}, nl = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.util.DesktopKeyboardScrollKt$desktopKeyboardScroll$3$1$1", v = 2)
final class DesktopKeyboardScrollKt$desktopKeyboardScroll$3$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    private int label;
    private /* synthetic */ boolean $requestFocusOnMount;
    private /* synthetic */ FocusRequester $focusRequester;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DesktopKeyboardScrollKt$desktopKeyboardScroll$3$1$1(boolean $requestFocusOnMount, FocusRequester $focusRequester, Continuation<? super DesktopKeyboardScrollKt$desktopKeyboardScroll$3$1$1> continuation) {
        super(2, continuation);
        this.$requestFocusOnMount = $requestFocusOnMount;
        this.$focusRequester = $focusRequester;
    }

    public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
        return new DesktopKeyboardScrollKt$desktopKeyboardScroll$3$1$1(this.$requestFocusOnMount, this.$focusRequester, continuation);
    }

    private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
        return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object $result) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        ResultKt.throwOnFailure($result);
        if (this.$requestFocusOnMount) {
            FocusRequester.requestFocus-3ESFkO8$default(this.$focusRequester, 0, 1, (Object) null);
        }
        return Unit.INSTANCE;
    }

    public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
        return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
    }
}
