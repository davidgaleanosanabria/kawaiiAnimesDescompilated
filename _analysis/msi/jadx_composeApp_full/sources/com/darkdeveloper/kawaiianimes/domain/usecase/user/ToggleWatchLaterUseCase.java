package com.darkdeveloper.kawaiianimes.domain.usecase.user;

import androidx.compose.runtime.internal.StabilityInferred;
import com.darkdeveloper.kawaiianimes.domain.repository.UserListsRepository;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: UserUseCases.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/domain/usecase/user/ToggleWatchLaterUseCase.class */
@StabilityInferred(parameters = 0)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J&\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0086B¢\u0006\u0004\b\r\u0010\u000eR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000Ê\u0001\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\u0003\u0010\u0000¨\u0006\u000f"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/domain/usecase/user/ToggleWatchLaterUseCase;", "", "repository", "Lcom/darkdeveloper/kawaiianimes/domain/repository/UserListsRepository;", "<init>", "(Lcom/darkdeveloper/kawaiianimes/domain/repository/UserListsRepository;)V", "invoke", "Lkotlin/Result;", "", "animeId", "", "isWatchLater", "", "invoke-0E7RQCE", "(IZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final class ToggleWatchLaterUseCase {
    private final UserListsRepository repository;

    @JvmField
    private static int $stable;

    public ToggleWatchLaterUseCase(UserListsRepository repository) {
        Intrinsics.checkNotNullParameter(repository, "repository");
        this.repository = repository;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0026  */
    /* JADX INFO: renamed from: invoke-0E7RQCE, reason: not valid java name */
    public final Object m727invoke0E7RQCE(int animeId, boolean isWatchLater, Continuation<? super Result<Unit>> continuation) {
        ToggleWatchLaterUseCase$invoke$1 toggleWatchLaterUseCase$invoke$1;
        if (continuation instanceof ToggleWatchLaterUseCase$invoke$1) {
            ToggleWatchLaterUseCase$invoke$1 toggleWatchLaterUseCase$invoke$2 = (ToggleWatchLaterUseCase$invoke$1) continuation;
            toggleWatchLaterUseCase$invoke$1 = toggleWatchLaterUseCase$invoke$2;
            if ((toggleWatchLaterUseCase$invoke$2.label & Integer.MIN_VALUE) != 0) {
                toggleWatchLaterUseCase$invoke$1.label -= Integer.MIN_VALUE;
            } else {
                toggleWatchLaterUseCase$invoke$1 = new ToggleWatchLaterUseCase$invoke$1(this, continuation);
            }
        } else {
            toggleWatchLaterUseCase$invoke$1 = new ToggleWatchLaterUseCase$invoke$1(this, continuation);
        }
        Object $result = toggleWatchLaterUseCase$invoke$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (toggleWatchLaterUseCase$invoke$1.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                if (isWatchLater) {
                    UserListsRepository userListsRepository = this.repository;
                    ToggleWatchLaterUseCase$invoke$1 toggleWatchLaterUseCase$invoke$3 = toggleWatchLaterUseCase$invoke$1;
                    toggleWatchLaterUseCase$invoke$3.I$0 = animeId;
                    toggleWatchLaterUseCase$invoke$1.Z$0 = isWatchLater;
                    toggleWatchLaterUseCase$invoke$1.label = 1;
                    Object objMo291removeWatchLatergIAlus = userListsRepository.mo291removeWatchLatergIAlus(animeId, toggleWatchLaterUseCase$invoke$3);
                    return objMo291removeWatchLatergIAlus == coroutine_suspended ? coroutine_suspended : objMo291removeWatchLatergIAlus;
                }
                UserListsRepository userListsRepository2 = this.repository;
                ToggleWatchLaterUseCase$invoke$1 toggleWatchLaterUseCase$invoke$4 = toggleWatchLaterUseCase$invoke$1;
                toggleWatchLaterUseCase$invoke$4.I$0 = animeId;
                toggleWatchLaterUseCase$invoke$1.Z$0 = isWatchLater;
                toggleWatchLaterUseCase$invoke$1.label = 2;
                Object objMo290addWatchLatergIAlus = userListsRepository2.mo290addWatchLatergIAlus(animeId, toggleWatchLaterUseCase$invoke$4);
                return objMo290addWatchLatergIAlus == coroutine_suspended ? coroutine_suspended : objMo290addWatchLatergIAlus;
            case 1:
                boolean z = toggleWatchLaterUseCase$invoke$1.Z$0;
                int i = toggleWatchLaterUseCase$invoke$1.I$0;
                ResultKt.throwOnFailure($result);
                return ((Result) $result).unbox-impl();
            case 2:
                boolean z2 = toggleWatchLaterUseCase$invoke$1.Z$0;
                int i2 = toggleWatchLaterUseCase$invoke$1.I$0;
                ResultKt.throwOnFailure($result);
                return ((Result) $result).unbox-impl();
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
