package com.darkdeveloper.kawaiianimes.domain.usecase.auth;

import androidx.compose.runtime.internal.StabilityInferred;
import com.darkdeveloper.kawaiianimes.domain.model.User;
import com.darkdeveloper.kawaiianimes.domain.repository.AuthRepository;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AuthUseCases.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/domain/usecase/auth/LoginUseCase.class */
@StabilityInferred(parameters = 0)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J&\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nH\u0086B¢\u0006\u0004\b\f\u0010\rR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000Ê\u0001\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\u0003\u0010\u0000¨\u0006\u000e"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/domain/usecase/auth/LoginUseCase;", "", "repository", "Lcom/darkdeveloper/kawaiianimes/domain/repository/AuthRepository;", "<init>", "(Lcom/darkdeveloper/kawaiianimes/domain/repository/AuthRepository;)V", "invoke", "Lkotlin/Result;", "Lcom/darkdeveloper/kawaiianimes/domain/model/User;", "email", "", "password", "invoke-0E7RQCE", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final class LoginUseCase {
    private final AuthRepository repository;

    @JvmField
    private static int $stable;

    public LoginUseCase(AuthRepository repository) {
        Intrinsics.checkNotNullParameter(repository, "repository");
        this.repository = repository;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0026  */
    /* JADX INFO: renamed from: invoke-0E7RQCE, reason: not valid java name */
    public final Object m649invoke0E7RQCE(String email, String password, Continuation<? super Result<User>> continuation) {
        LoginUseCase$invoke$1 loginUseCase$invoke$1;
        if (continuation instanceof LoginUseCase$invoke$1) {
            LoginUseCase$invoke$1 loginUseCase$invoke$2 = (LoginUseCase$invoke$1) continuation;
            loginUseCase$invoke$1 = loginUseCase$invoke$2;
            if ((loginUseCase$invoke$2.label & Integer.MIN_VALUE) != 0) {
                loginUseCase$invoke$1.label -= Integer.MIN_VALUE;
            } else {
                loginUseCase$invoke$1 = new LoginUseCase$invoke$1(this, continuation);
            }
        } else {
            loginUseCase$invoke$1 = new LoginUseCase$invoke$1(this, continuation);
        }
        Object $result = loginUseCase$invoke$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (loginUseCase$invoke$1.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                AuthRepository authRepository = this.repository;
                LoginUseCase$invoke$1 loginUseCase$invoke$3 = loginUseCase$invoke$1;
                loginUseCase$invoke$3.L$0 = SpillingKt.nullOutSpilledVariable(email);
                loginUseCase$invoke$1.L$1 = SpillingKt.nullOutSpilledVariable(password);
                loginUseCase$invoke$1.label = 1;
                Object objMo231login0E7RQCE = authRepository.mo231login0E7RQCE(email, password, loginUseCase$invoke$3);
                if (objMo231login0E7RQCE == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return objMo231login0E7RQCE;
            case 1:
                ResultKt.throwOnFailure($result);
                return ((Result) $result).unbox-impl();
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
