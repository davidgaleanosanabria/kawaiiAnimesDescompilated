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
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/domain/usecase/user/SyncUserListsUseCase.class */
@StabilityInferred(parameters = 0)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0016\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0086B¢\u0006\u0004\b\t\u0010\nR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000Ê\u0001\f\b\f\u0012\b\b\r\u0012\u0004\b\u0003\u0010\u0000¨\u0006\u000b"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/domain/usecase/user/SyncUserListsUseCase;", "", "repository", "Lcom/darkdeveloper/kawaiianimes/domain/repository/UserListsRepository;", "<init>", "(Lcom/darkdeveloper/kawaiianimes/domain/repository/UserListsRepository;)V", "invoke", "Lkotlin/Result;", "", "invoke-IoAF18A", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final class SyncUserListsUseCase {
    private final UserListsRepository repository;

    @JvmField
    private static int $stable;

    public SyncUserListsUseCase(UserListsRepository repository) {
        Intrinsics.checkNotNullParameter(repository, "repository");
        this.repository = repository;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0024  */
    /* JADX INFO: renamed from: invoke-IoAF18A, reason: not valid java name */
    public final Object m721invokeIoAF18A(Continuation<? super Result<Unit>> continuation) {
        SyncUserListsUseCase$invoke$1 syncUserListsUseCase$invoke$1;
        if (continuation instanceof SyncUserListsUseCase$invoke$1) {
            SyncUserListsUseCase$invoke$1 syncUserListsUseCase$invoke$2 = (SyncUserListsUseCase$invoke$1) continuation;
            syncUserListsUseCase$invoke$1 = syncUserListsUseCase$invoke$2;
            if ((syncUserListsUseCase$invoke$2.label & Integer.MIN_VALUE) != 0) {
                syncUserListsUseCase$invoke$1.label -= Integer.MIN_VALUE;
            } else {
                syncUserListsUseCase$invoke$1 = new SyncUserListsUseCase$invoke$1(this, continuation);
            }
        } else {
            syncUserListsUseCase$invoke$1 = new SyncUserListsUseCase$invoke$1(this, continuation);
        }
        Object $result = syncUserListsUseCase$invoke$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (syncUserListsUseCase$invoke$1.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                UserListsRepository userListsRepository = this.repository;
                SyncUserListsUseCase$invoke$1 syncUserListsUseCase$invoke$3 = syncUserListsUseCase$invoke$1;
                syncUserListsUseCase$invoke$3.label = 1;
                Object objMo294syncAllListsIoAF18A = userListsRepository.mo294syncAllListsIoAF18A(syncUserListsUseCase$invoke$3);
                return objMo294syncAllListsIoAF18A == coroutine_suspended ? coroutine_suspended : objMo294syncAllListsIoAF18A;
            case 1:
                ResultKt.throwOnFailure($result);
                return ((Result) $result).unbox-impl();
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
