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
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/domain/usecase/auth/UpdateProfileUseCase.class */
@StabilityInferred(parameters = 0)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005JR\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\nH\u0086B¢\u0006\u0004\b\u000f\u0010\u0010R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000Ê\u0001\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\u0003\u0010\u0000¨\u0006\u0011"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/domain/usecase/auth/UpdateProfileUseCase;", "", "repository", "Lcom/darkdeveloper/kawaiianimes/domain/repository/AuthRepository;", "<init>", "(Lcom/darkdeveloper/kawaiianimes/domain/repository/AuthRepository;)V", "invoke", "Lkotlin/Result;", "Lcom/darkdeveloper/kawaiianimes/domain/model/User;", "name", "", "email", "currentPassword", "password", "avatar", "invoke-hUnOzRk", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final class UpdateProfileUseCase {
    private final AuthRepository repository;

    @JvmField
    private static int $stable;

    public UpdateProfileUseCase(AuthRepository repository) {
        Intrinsics.checkNotNullParameter(repository, "repository");
        this.repository = repository;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0028  */
    /* JADX INFO: renamed from: invoke-hUnOzRk, reason: not valid java name */
    public final Object m660invokehUnOzRk(String name, String email, String currentPassword, String password, String avatar, Continuation<? super Result<User>> continuation) {
        UpdateProfileUseCase$invoke$1 updateProfileUseCase$invoke$1;
        if (continuation instanceof UpdateProfileUseCase$invoke$1) {
            UpdateProfileUseCase$invoke$1 updateProfileUseCase$invoke$2 = (UpdateProfileUseCase$invoke$1) continuation;
            updateProfileUseCase$invoke$1 = updateProfileUseCase$invoke$2;
            if ((updateProfileUseCase$invoke$2.label & Integer.MIN_VALUE) != 0) {
                updateProfileUseCase$invoke$1.label -= Integer.MIN_VALUE;
            } else {
                updateProfileUseCase$invoke$1 = new UpdateProfileUseCase$invoke$1(this, continuation);
            }
        } else {
            updateProfileUseCase$invoke$1 = new UpdateProfileUseCase$invoke$1(this, continuation);
        }
        Object $result = updateProfileUseCase$invoke$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (updateProfileUseCase$invoke$1.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                AuthRepository authRepository = this.repository;
                UpdateProfileUseCase$invoke$1 updateProfileUseCase$invoke$3 = updateProfileUseCase$invoke$1;
                updateProfileUseCase$invoke$3.L$0 = SpillingKt.nullOutSpilledVariable(name);
                updateProfileUseCase$invoke$1.L$1 = SpillingKt.nullOutSpilledVariable(email);
                updateProfileUseCase$invoke$1.L$2 = SpillingKt.nullOutSpilledVariable(currentPassword);
                updateProfileUseCase$invoke$1.L$3 = SpillingKt.nullOutSpilledVariable(password);
                updateProfileUseCase$invoke$1.L$4 = SpillingKt.nullOutSpilledVariable(avatar);
                updateProfileUseCase$invoke$1.label = 1;
                Object objMo239updateProfilehUnOzRk = authRepository.mo239updateProfilehUnOzRk(name, email, currentPassword, password, avatar, updateProfileUseCase$invoke$3);
                if (objMo239updateProfilehUnOzRk == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return objMo239updateProfilehUnOzRk;
            case 1:
                ResultKt.throwOnFailure($result);
                return ((Result) $result).unbox-impl();
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: renamed from: invoke-hUnOzRk$default$c88947f, reason: not valid java name */
    public static /* synthetic */ Object m661invokehUnOzRk$default$c88947f(UpdateProfileUseCase updateProfileUseCase, String str, String str2, String str3, String str4, String str5, Continuation continuation, int i) {
        if ((i & 1) != 0) {
            str = null;
        }
        if ((i & 2) != 0) {
            str2 = null;
        }
        if ((i & 4) != 0) {
            str3 = null;
        }
        if ((i & 8) != 0) {
            str4 = null;
        }
        if ((i & 16) != 0) {
            str5 = null;
        }
        return updateProfileUseCase.m660invokehUnOzRk(str, str2, str3, str4, str5, continuation);
    }
}
