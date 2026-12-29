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
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/domain/usecase/user/DeleteEpisodeProgressUseCase.class */
@StabilityInferred(parameters = 0)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001e\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\t\u001a\u00020\nH\u0086B¢\u0006\u0004\b\u000b\u0010\fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000Ê\u0001\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\u0003\u0010\u0000¨\u0006\r"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/domain/usecase/user/DeleteEpisodeProgressUseCase;", "", "repository", "Lcom/darkdeveloper/kawaiianimes/domain/repository/UserListsRepository;", "<init>", "(Lcom/darkdeveloper/kawaiianimes/domain/repository/UserListsRepository;)V", "invoke", "Lkotlin/Result;", "", "episodeId", "", "invoke-gIAlu-s", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final class DeleteEpisodeProgressUseCase {
    private final UserListsRepository repository;

    @JvmField
    private static int $stable;

    public DeleteEpisodeProgressUseCase(UserListsRepository repository) {
        Intrinsics.checkNotNullParameter(repository, "repository");
        this.repository = repository;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0024  */
    /* JADX INFO: renamed from: invoke-gIAlu-s, reason: not valid java name */
    public final Object m701invokegIAlus(int episodeId, Continuation<? super Result<Unit>> continuation) {
        DeleteEpisodeProgressUseCase$invoke$1 deleteEpisodeProgressUseCase$invoke$1;
        if (continuation instanceof DeleteEpisodeProgressUseCase$invoke$1) {
            DeleteEpisodeProgressUseCase$invoke$1 deleteEpisodeProgressUseCase$invoke$2 = (DeleteEpisodeProgressUseCase$invoke$1) continuation;
            deleteEpisodeProgressUseCase$invoke$1 = deleteEpisodeProgressUseCase$invoke$2;
            if ((deleteEpisodeProgressUseCase$invoke$2.label & Integer.MIN_VALUE) != 0) {
                deleteEpisodeProgressUseCase$invoke$1.label -= Integer.MIN_VALUE;
            } else {
                deleteEpisodeProgressUseCase$invoke$1 = new DeleteEpisodeProgressUseCase$invoke$1(this, continuation);
            }
        } else {
            deleteEpisodeProgressUseCase$invoke$1 = new DeleteEpisodeProgressUseCase$invoke$1(this, continuation);
        }
        Object $result = deleteEpisodeProgressUseCase$invoke$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (deleteEpisodeProgressUseCase$invoke$1.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                UserListsRepository userListsRepository = this.repository;
                DeleteEpisodeProgressUseCase$invoke$1 deleteEpisodeProgressUseCase$invoke$3 = deleteEpisodeProgressUseCase$invoke$1;
                deleteEpisodeProgressUseCase$invoke$3.I$0 = 0;
                deleteEpisodeProgressUseCase$invoke$1.label = 1;
                Object objMo301deleteEpisodeProgressgIAlus = userListsRepository.mo301deleteEpisodeProgressgIAlus(0, deleteEpisodeProgressUseCase$invoke$3);
                return objMo301deleteEpisodeProgressgIAlus == coroutine_suspended ? coroutine_suspended : objMo301deleteEpisodeProgressgIAlus;
            case 1:
                int i = deleteEpisodeProgressUseCase$invoke$1.I$0;
                ResultKt.throwOnFailure($result);
                return ((Result) $result).unbox-impl();
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
