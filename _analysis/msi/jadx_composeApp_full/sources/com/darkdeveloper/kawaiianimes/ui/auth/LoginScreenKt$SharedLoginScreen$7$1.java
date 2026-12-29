package com.darkdeveloper.kawaiianimes.ui.auth;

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

/* JADX INFO: compiled from: LoginScreen.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/auth/LoginScreenKt$SharedLoginScreen$7$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
@DebugMetadata(f = "LoginScreen.kt", l = {}, nl = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.auth.LoginScreenKt$SharedLoginScreen$7$1", v = 2)
final class LoginScreenKt$SharedLoginScreen$7$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    private int label;
    private /* synthetic */ AuthNavEvent $navTarget;
    private /* synthetic */ Function0<Unit> $onLoginSuccess;
    private /* synthetic */ AuthViewModel $viewModel;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    LoginScreenKt$SharedLoginScreen$7$1(AuthNavEvent $navTarget, Function0<Unit> function0, AuthViewModel $viewModel, Continuation<? super LoginScreenKt$SharedLoginScreen$7$1> continuation) {
        super(2, continuation);
        this.$navTarget = $navTarget;
        this.$onLoginSuccess = function0;
        this.$viewModel = $viewModel;
    }

    public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
        return new LoginScreenKt$SharedLoginScreen$7$1(this.$navTarget, this.$onLoginSuccess, this.$viewModel, continuation);
    }

    private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
        return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object $result) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        ResultKt.throwOnFailure($result);
        if (Intrinsics.areEqual(this.$navTarget, AuthNavEvent.LoginSuccess.INSTANCE)) {
            this.$onLoginSuccess.invoke();
            this.$viewModel.consumeNavigation();
        }
        return Unit.INSTANCE;
    }

    public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
        return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
    }
}
