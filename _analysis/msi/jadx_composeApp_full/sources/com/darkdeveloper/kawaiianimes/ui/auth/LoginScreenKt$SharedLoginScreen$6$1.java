package com.darkdeveloper.kawaiianimes.ui.auth;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: LoginScreen.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/auth/LoginScreenKt$SharedLoginScreen$6$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
final /* synthetic */ class LoginScreenKt$SharedLoginScreen$6$1 extends FunctionReferenceImpl implements Function0<Unit> {
    LoginScreenKt$SharedLoginScreen$6$1(AuthViewModel authViewModel) {
        super(0, authViewModel, AuthViewModel.class, "cancelDeviceReplacement", "cancelDeviceReplacement()V", 0);
    }

    private void invoke() {
        ((AuthViewModel) ((CallableReference) this).receiver).cancelDeviceReplacement();
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final /* bridge */ /* synthetic */ Object m885invoke() {
        ((AuthViewModel) ((CallableReference) this).receiver).cancelDeviceReplacement();
        return Unit.INSTANCE;
    }
}
