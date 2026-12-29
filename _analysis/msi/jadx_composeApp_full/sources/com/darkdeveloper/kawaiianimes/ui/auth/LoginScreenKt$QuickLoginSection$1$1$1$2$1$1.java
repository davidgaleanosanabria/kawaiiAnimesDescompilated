package com.darkdeveloper.kawaiianimes.ui.auth;

import com.darkdeveloper.kawaiianimes.data.session.SavedAccount;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: LoginScreen.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/auth/LoginScreenKt$QuickLoginSection$1$1$1$2$1$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
final class LoginScreenKt$QuickLoginSection$1$1$1$2$1$1 implements Function0<Unit> {
    private /* synthetic */ Function1<String, Unit> $onQuickLogin;
    private /* synthetic */ SavedAccount $account;

    /* JADX WARN: Multi-variable type inference failed */
    LoginScreenKt$QuickLoginSection$1$1$1$2$1$1(Function1<? super String, Unit> function1, SavedAccount $account) {
        this.$onQuickLogin = function1;
        this.$account = $account;
    }

    private void invoke() {
        this.$onQuickLogin.invoke(this.$account.getEmail());
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final /* bridge */ /* synthetic */ Object m878invoke() {
        this.$onQuickLogin.invoke(this.$account.getEmail());
        return Unit.INSTANCE;
    }
}
