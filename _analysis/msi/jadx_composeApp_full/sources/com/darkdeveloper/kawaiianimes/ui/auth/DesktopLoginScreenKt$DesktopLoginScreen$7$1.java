package com.darkdeveloper.kawaiianimes.ui.auth;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.State;
import androidx.compose.ui.focus.FocusRequester;
import com.darkdeveloper.kawaiianimes.data.session.SavedAccount;
import com.darkdeveloper.kawaiianimes.ui.components.AutoFocusKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: DesktopLoginScreen.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/auth/DesktopLoginScreenKt$DesktopLoginScreen$7$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
@DebugMetadata(f = "DesktopLoginScreen.kt", l = {74, 74}, nl = {74, 75}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.auth.DesktopLoginScreenKt$DesktopLoginScreen$7$1", v = 2)
final class DesktopLoginScreenKt$DesktopLoginScreen$7$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    private int label;
    private /* synthetic */ FocusRequester $accountFocus;
    private /* synthetic */ FocusRequester $emailFocus;
    private /* synthetic */ State<List<SavedAccount>> $saved$delegate;
    private /* synthetic */ MutableState<String> $email$delegate;
    private /* synthetic */ MutableState<Boolean> $accountFocused$delegate;
    private /* synthetic */ MutableState<Boolean> $emailFocused$delegate;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    DesktopLoginScreenKt$DesktopLoginScreen$7$1(FocusRequester $accountFocus, FocusRequester $emailFocus, State<? extends List<SavedAccount>> state, MutableState<String> mutableState, MutableState<Boolean> mutableState2, MutableState<Boolean> mutableState3, Continuation<? super DesktopLoginScreenKt$DesktopLoginScreen$7$1> continuation) {
        super(2, continuation);
        this.$accountFocus = $accountFocus;
        this.$emailFocus = $emailFocus;
        this.$saved$delegate = state;
        this.$email$delegate = mutableState;
        this.$accountFocused$delegate = mutableState2;
        this.$emailFocused$delegate = mutableState3;
    }

    public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
        return new DesktopLoginScreenKt$DesktopLoginScreen$7$1(this.$accountFocus, this.$emailFocus, this.$saved$delegate, this.$email$delegate, this.$accountFocused$delegate, this.$emailFocused$delegate, continuation);
    }

    private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
        return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0082  */
    /* JADX WARN: Code duplicated, block: B:22:0x009f  */
    public final Object invokeSuspend(Object $result) {
        FocusRequester focusRequester;
        MutableState<Boolean> mutableState;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                if (!DesktopLoginScreenKt.DesktopLoginScreen$lambda$1(this.$saved$delegate).isEmpty()) {
                    if (DesktopLoginScreenKt.DesktopLoginScreen$lambda$3(this.$email$delegate).length() == 0) {
                        FocusRequester focusRequester2 = this.$accountFocus;
                        MutableState<Boolean> mutableState2 = this.$accountFocused$delegate;
                        this.label = 1;
                        if (AutoFocusKt.requestWhenReady(focusRequester2, () -> {
                            return invokeSuspend$lambda$0(r1);
                        }, (Continuation) this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        focusRequester = this.$emailFocus;
                        mutableState = this.$emailFocused$delegate;
                        this.label = 2;
                        if (AutoFocusKt.requestWhenReady(focusRequester, () -> {
                            return invokeSuspend$lambda$1(r1);
                        }, (Continuation) this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                } else {
                    focusRequester = this.$emailFocus;
                    mutableState = this.$emailFocused$delegate;
                    this.label = 2;
                    if (AutoFocusKt.requestWhenReady(focusRequester, () -> {
                        return invokeSuspend$lambda$1(r1);
                    }, (Continuation) this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                break;
            case 1:
                ResultKt.throwOnFailure($result);
                break;
            case 2:
                ResultKt.throwOnFailure($result);
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Unit.INSTANCE;
    }

    private static final boolean invokeSuspend$lambda$0(MutableState $accountFocused$delegate) {
        return ((Boolean) ((State) $accountFocused$delegate).getValue()).booleanValue();
    }

    private static final boolean invokeSuspend$lambda$1(MutableState $emailFocused$delegate) {
        return ((Boolean) ((State) $emailFocused$delegate).getValue()).booleanValue();
    }

    public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
        return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
    }
}
