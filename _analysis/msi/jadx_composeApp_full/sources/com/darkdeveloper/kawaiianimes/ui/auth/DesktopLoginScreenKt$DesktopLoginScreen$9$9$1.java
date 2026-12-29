package com.darkdeveloper.kawaiianimes.ui.auth;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.State;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DesktopLoginScreen.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/auth/DesktopLoginScreenKt$DesktopLoginScreen$9$9$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
final /* synthetic */ class DesktopLoginScreenKt$DesktopLoginScreen$9$9$1 extends FunctionReferenceImpl implements Function0<Unit> {
    private /* synthetic */ boolean $valid;
    private /* synthetic */ AuthViewModel $viewModel;
    private /* synthetic */ MutableState<Boolean> $validated$delegate;
    private /* synthetic */ State<AuthUiState> $state$delegate;
    private /* synthetic */ MutableState<String> $email$delegate;
    private /* synthetic */ MutableState<String> $password$delegate;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DesktopLoginScreenKt$DesktopLoginScreen$9$9$1(boolean $valid, AuthViewModel $viewModel, MutableState<Boolean> mutableState, State<AuthUiState> state, MutableState<String> mutableState2, MutableState<String> mutableState3) {
        super(0, Intrinsics.Kotlin.class, "submit", "DesktopLoginScreen$submit(ZLcom/darkdeveloper/kawaiianimes/ui/auth/AuthViewModel;Landroidx/compose/runtime/MutableState;Landroidx/compose/runtime/State;Landroidx/compose/runtime/MutableState;Landroidx/compose/runtime/MutableState;)V", 0);
        this.$valid = $valid;
        this.$viewModel = $viewModel;
        this.$validated$delegate = mutableState;
        this.$state$delegate = state;
        this.$email$delegate = mutableState2;
        this.$password$delegate = mutableState3;
    }

    private void invoke() {
        DesktopLoginScreenKt.access$DesktopLoginScreen$submit(this.$valid, this.$viewModel, this.$validated$delegate, this.$state$delegate, this.$email$delegate, this.$password$delegate);
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final /* bridge */ /* synthetic */ Object m868invoke() {
        DesktopLoginScreenKt.access$DesktopLoginScreen$submit(this.$valid, this.$viewModel, this.$validated$delegate, this.$state$delegate, this.$email$delegate, this.$password$delegate);
        return Unit.INSTANCE;
    }
}
