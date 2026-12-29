package com.darkdeveloper.kawaiianimes.ui.auth;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: DesktopLoginScreen.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/auth/DesktopLoginScreenKt$DesktopLoginScreen$2$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
final /* synthetic */ class DesktopLoginScreenKt$DesktopLoginScreen$2$1 extends FunctionReferenceImpl implements Function0<Unit> {
    DesktopLoginScreenKt$DesktopLoginScreen$2$1(AuthViewModel authViewModel) {
        super(0, authViewModel, AuthViewModel.class, "continueWithoutPremiumTransfer", "continueWithoutPremiumTransfer()V", 0);
    }

    private void invoke() {
        ((AuthViewModel) ((CallableReference) this).receiver).continueWithoutPremiumTransfer();
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final /* bridge */ /* synthetic */ Object m862invoke() {
        ((AuthViewModel) ((CallableReference) this).receiver).continueWithoutPremiumTransfer();
        return Unit.INSTANCE;
    }
}
