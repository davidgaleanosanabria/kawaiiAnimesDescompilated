package com.darkdeveloper.kawaiianimes.ui.auth;

import androidx.compose.material3.SnackbarDuration;
import androidx.compose.material3.SnackbarHostState;
import androidx.compose.runtime.State;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: PasswordRecoveryScreen.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/auth/PasswordRecoveryScreenKt$SharedPasswordRecoveryScreen$1$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
@DebugMetadata(f = "PasswordRecoveryScreen.kt", l = {85}, nl = {86}, i = {0}, s = {"L$1"}, n = {"it"}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.auth.PasswordRecoveryScreenKt$SharedPasswordRecoveryScreen$1$1", v = 2)
final class PasswordRecoveryScreenKt$SharedPasswordRecoveryScreen$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    private AuthViewModel L$0$5f790d9c;
    private Object L$1;
    private int label;
    private /* synthetic */ State<AuthUiState> $uiState$delegate;
    private /* synthetic */ SnackbarHostState $snackbarHostState;
    private /* synthetic */ AuthViewModel $viewModel;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    PasswordRecoveryScreenKt$SharedPasswordRecoveryScreen$1$1(State<AuthUiState> state, SnackbarHostState $snackbarHostState, AuthViewModel $viewModel, Continuation<? super PasswordRecoveryScreenKt$SharedPasswordRecoveryScreen$1$1> continuation) {
        super(2, continuation);
        this.$uiState$delegate = state;
        this.$snackbarHostState = $snackbarHostState;
        this.$viewModel = $viewModel;
    }

    public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
        return new PasswordRecoveryScreenKt$SharedPasswordRecoveryScreen$1$1(this.$uiState$delegate, this.$snackbarHostState, this.$viewModel, continuation);
    }

    private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
        return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object $result) {
        AuthViewModel authViewModel;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                String error = PasswordRecoveryScreenKt.SharedPasswordRecoveryScreen$lambda$0(this.$uiState$delegate).getError();
                if (error != null) {
                    SnackbarHostState snackbarHostState = this.$snackbarHostState;
                    authViewModel = this.$viewModel;
                    this.L$0$5f790d9c = authViewModel;
                    this.L$1 = SpillingKt.nullOutSpilledVariable(error);
                    this.label = 1;
                    if (SnackbarHostState.showSnackbar$default(snackbarHostState, error, (String) null, false, (SnackbarDuration) null, this, 14, (Object) null) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    authViewModel.clearError();
                }
                return Unit.INSTANCE;
            case 1:
                authViewModel = this.L$0$5f790d9c;
                ResultKt.throwOnFailure($result);
                authViewModel.clearError();
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
        return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
    }
}
