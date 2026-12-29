package com.darkdeveloper.kawaiianimes.ui.auth;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DesktopLoginScreen.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/auth/DesktopLoginScreenKt$DesktopLoginScreen$9$2$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
final /* synthetic */ class DesktopLoginScreenKt$DesktopLoginScreen$9$2$1 extends FunctionReferenceImpl implements Function1<String, Unit> {
    DesktopLoginScreenKt$DesktopLoginScreen$9$2$1(AuthViewModel authViewModel) {
        super(1, authViewModel, AuthViewModel.class, "quickLogin", "quickLogin(Ljava/lang/String;)V", 0);
    }

    private void invoke(String p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        ((AuthViewModel) ((CallableReference) this).receiver).quickLogin(p0);
    }

    public final /* bridge */ /* synthetic */ Object invoke(Object p1) {
        String str = (String) p1;
        Intrinsics.checkNotNullParameter(str, "p0");
        ((AuthViewModel) ((CallableReference) this).receiver).quickLogin(str);
        return Unit.INSTANCE;
    }
}
