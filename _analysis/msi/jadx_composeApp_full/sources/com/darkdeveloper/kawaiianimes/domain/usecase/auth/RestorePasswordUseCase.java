package com.darkdeveloper.kawaiianimes.domain.usecase.auth;

import androidx.compose.runtime.internal.StabilityInferred;
import com.darkdeveloper.kawaiianimes.domain.repository.AuthRepository;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AuthUseCases.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/domain/usecase/auth/RestorePasswordUseCase.class */
@StabilityInferred(parameters = 0)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J.\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\nH\u0086B¢\u0006\u0004\b\r\u0010\u000eR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000Ê\u0001\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\u0003\u0010\u0000¨\u0006\u000f"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/domain/usecase/auth/RestorePasswordUseCase;", "", "repository", "Lcom/darkdeveloper/kawaiianimes/domain/repository/AuthRepository;", "<init>", "(Lcom/darkdeveloper/kawaiianimes/domain/repository/AuthRepository;)V", "invoke", "Lkotlin/Result;", "", "email", "", "code", "newPassword", "invoke-BWLJW6A", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final class RestorePasswordUseCase {
    private final AuthRepository repository;

    @JvmField
    private static int $stable;

    public RestorePasswordUseCase(AuthRepository repository) {
        Intrinsics.checkNotNullParameter(repository, "repository");
        this.repository = repository;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0028  */
    /* JADX INFO: renamed from: invoke-BWLJW6A, reason: not valid java name */
    public final Object m658invokeBWLJW6A(String email, String code, String newPassword, Continuation<? super Result<Unit>> continuation) {
        RestorePasswordUseCase$invoke$1 restorePasswordUseCase$invoke$1;
        if (continuation instanceof RestorePasswordUseCase$invoke$1) {
            RestorePasswordUseCase$invoke$1 restorePasswordUseCase$invoke$2 = (RestorePasswordUseCase$invoke$1) continuation;
            restorePasswordUseCase$invoke$1 = restorePasswordUseCase$invoke$2;
            if ((restorePasswordUseCase$invoke$2.label & Integer.MIN_VALUE) != 0) {
                restorePasswordUseCase$invoke$1.label -= Integer.MIN_VALUE;
            } else {
                restorePasswordUseCase$invoke$1 = new RestorePasswordUseCase$invoke$1(this, continuation);
            }
        } else {
            restorePasswordUseCase$invoke$1 = new RestorePasswordUseCase$invoke$1(this, continuation);
        }
        Object $result = restorePasswordUseCase$invoke$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (restorePasswordUseCase$invoke$1.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                AuthRepository authRepository = this.repository;
                RestorePasswordUseCase$invoke$1 restorePasswordUseCase$invoke$3 = restorePasswordUseCase$invoke$1;
                restorePasswordUseCase$invoke$3.L$0 = SpillingKt.nullOutSpilledVariable(email);
                restorePasswordUseCase$invoke$1.L$1 = SpillingKt.nullOutSpilledVariable(code);
                restorePasswordUseCase$invoke$1.L$2 = SpillingKt.nullOutSpilledVariable(newPassword);
                restorePasswordUseCase$invoke$1.label = 1;
                Object objMo241restorePasswordBWLJW6A = authRepository.mo241restorePasswordBWLJW6A(email, code, newPassword, restorePasswordUseCase$invoke$3);
                if (objMo241restorePasswordBWLJW6A == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return objMo241restorePasswordBWLJW6A;
            case 1:
                ResultKt.throwOnFailure($result);
                return ((Result) $result).unbox-impl();
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
