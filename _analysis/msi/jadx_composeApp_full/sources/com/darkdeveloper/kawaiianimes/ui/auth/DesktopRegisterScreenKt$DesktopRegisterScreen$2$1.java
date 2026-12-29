package com.darkdeveloper.kawaiianimes.ui.auth;

import androidx.compose.runtime.MutableState;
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
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: DesktopRegisterScreen.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/auth/DesktopRegisterScreenKt$DesktopRegisterScreen$2$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
@DebugMetadata(f = "DesktopRegisterScreen.kt", l = {}, nl = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.auth.DesktopRegisterScreenKt$DesktopRegisterScreen$2$1", v = 2)
final class DesktopRegisterScreenKt$DesktopRegisterScreen$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    private int label;
    private /* synthetic */ Function0<Unit> $onRegisterSuccess;
    private /* synthetic */ AuthViewModel $viewModel;
    private /* synthetic */ State<AuthUiState> $state$delegate;
    private /* synthetic */ MutableState<Boolean> $arrived$delegate;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DesktopRegisterScreenKt$DesktopRegisterScreen$2$1(Function0<Unit> function0, AuthViewModel $viewModel, State<AuthUiState> state, MutableState<Boolean> mutableState, Continuation<? super DesktopRegisterScreenKt$DesktopRegisterScreen$2$1> continuation) {
        super(2, continuation);
        this.$onRegisterSuccess = function0;
        this.$viewModel = $viewModel;
        this.$state$delegate = state;
        this.$arrived$delegate = mutableState;
    }

    public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
        return new DesktopRegisterScreenKt$DesktopRegisterScreen$2$1(this.$onRegisterSuccess, this.$viewModel, this.$state$delegate, this.$arrived$delegate, continuation);
    }

    private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
        return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object $result) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        ResultKt.throwOnFailure($result);
        if (Intrinsics.areEqual(DesktopRegisterScreenKt.DesktopRegisterScreen$lambda$0(this.$state$delegate).getNavigationTarget(), AuthNavEvent.RegisterSuccess.INSTANCE)) {
            this.$arrived$delegate.setValue(true);
            this.$onRegisterSuccess.invoke();
            this.$viewModel.consumeNavigation();
        }
        return Unit.INSTANCE;
    }

    public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
        return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
    }
}
