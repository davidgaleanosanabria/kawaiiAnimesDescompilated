package com.darkdeveloper.kawaiianimes.ui.auth;

import androidx.compose.runtime.State;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: DesktopWelcomeScreen.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/auth/DesktopWelcomeScreenKt$WelcomeButton$1$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
@DebugMetadata(f = "DesktopWelcomeScreen.kt", l = {}, nl = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.auth.DesktopWelcomeScreenKt$WelcomeButton$1$1", v = 2)
final class DesktopWelcomeScreenKt$WelcomeButton$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    private int label;
    private /* synthetic */ Function0<Unit> $onFocus;
    private /* synthetic */ State<Boolean> $hovered$delegate;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DesktopWelcomeScreenKt$WelcomeButton$1$1(Function0<Unit> function0, State<Boolean> state, Continuation<? super DesktopWelcomeScreenKt$WelcomeButton$1$1> continuation) {
        super(2, continuation);
        this.$onFocus = function0;
        this.$hovered$delegate = state;
    }

    public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
        return new DesktopWelcomeScreenKt$WelcomeButton$1$1(this.$onFocus, this.$hovered$delegate, continuation);
    }

    private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
        return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object $result) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        ResultKt.throwOnFailure($result);
        if (DesktopWelcomeScreenKt.WelcomeButton$lambda$1(this.$hovered$delegate)) {
            this.$onFocus.invoke();
        }
        return Unit.INSTANCE;
    }

    public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
        return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
    }
}
