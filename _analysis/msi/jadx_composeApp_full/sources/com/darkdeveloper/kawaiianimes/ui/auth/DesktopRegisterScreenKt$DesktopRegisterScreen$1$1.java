package com.darkdeveloper.kawaiianimes.ui.auth;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.State;
import androidx.compose.ui.focus.FocusRequester;
import com.darkdeveloper.kawaiianimes.ui.components.AutoFocusKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: DesktopRegisterScreen.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/auth/DesktopRegisterScreenKt$DesktopRegisterScreen$1$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
@DebugMetadata(f = "DesktopRegisterScreen.kt", l = {36}, nl = {-1}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.auth.DesktopRegisterScreenKt$DesktopRegisterScreen$1$1", v = 2)
final class DesktopRegisterScreenKt$DesktopRegisterScreen$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    private int label;
    private /* synthetic */ FocusRequester $nameFocus;
    private /* synthetic */ MutableState<Boolean> $nameFocused$delegate;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DesktopRegisterScreenKt$DesktopRegisterScreen$1$1(FocusRequester $nameFocus, MutableState<Boolean> mutableState, Continuation<? super DesktopRegisterScreenKt$DesktopRegisterScreen$1$1> continuation) {
        super(2, continuation);
        this.$nameFocus = $nameFocus;
        this.$nameFocused$delegate = mutableState;
    }

    public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
        return new DesktopRegisterScreenKt$DesktopRegisterScreen$1$1(this.$nameFocus, this.$nameFocused$delegate, continuation);
    }

    private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
        return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object $result) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                FocusRequester focusRequester = this.$nameFocus;
                MutableState<Boolean> mutableState = this.$nameFocused$delegate;
                this.label = 1;
                if (AutoFocusKt.requestWhenReady(focusRequester, () -> {
                    return invokeSuspend$lambda$0(r1);
                }, (Continuation) this) == coroutine_suspended) {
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

    private static final boolean invokeSuspend$lambda$0(MutableState $nameFocused$delegate) {
        return ((Boolean) ((State) $nameFocused$delegate).getValue()).booleanValue();
    }

    public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
        return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
    }
}
