package com.darkdeveloper.kawaiianimes.domain.usecase.sync;

import androidx.compose.runtime.internal.StabilityInferred;
import com.darkdeveloper.kawaiianimes.domain.repository.SyncRepository;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SyncUseCases.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/domain/usecase/sync/BulkSyncUseCase.class */
@StabilityInferred(parameters = 0)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J,\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0014\b\u0002\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\b0\nH\u0086B¢\u0006\u0004\b\f\u0010\rR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000Ê\u0001\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\u0003\u0010\u0000¨\u0006\u000e"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/domain/usecase/sync/BulkSyncUseCase;", "", "repository", "Lcom/darkdeveloper/kawaiianimes/domain/repository/SyncRepository;", "<init>", "(Lcom/darkdeveloper/kawaiianimes/domain/repository/SyncRepository;)V", "invoke", "Lkotlin/Result;", "", "onProgress", "Lkotlin/Function1;", "", "invoke-gIAlu-s", "(Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final class BulkSyncUseCase {
    private final SyncRepository repository;

    @JvmField
    private static int $stable;

    public BulkSyncUseCase(SyncRepository repository) {
        Intrinsics.checkNotNullParameter(repository, "repository");
        this.repository = repository;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0024  */
    /* JADX INFO: renamed from: invoke-gIAlu-s, reason: not valid java name */
    public final Object m691invokegIAlus(Function1<? super String, Unit> function1, Continuation<? super Result<Unit>> continuation) {
        BulkSyncUseCase$invoke$1 bulkSyncUseCase$invoke$1;
        if (continuation instanceof BulkSyncUseCase$invoke$1) {
            BulkSyncUseCase$invoke$1 bulkSyncUseCase$invoke$2 = (BulkSyncUseCase$invoke$1) continuation;
            bulkSyncUseCase$invoke$1 = bulkSyncUseCase$invoke$2;
            if ((bulkSyncUseCase$invoke$2.label & Integer.MIN_VALUE) != 0) {
                bulkSyncUseCase$invoke$1.label -= Integer.MIN_VALUE;
            } else {
                bulkSyncUseCase$invoke$1 = new BulkSyncUseCase$invoke$1(this, continuation);
            }
        } else {
            bulkSyncUseCase$invoke$1 = new BulkSyncUseCase$invoke$1(this, continuation);
        }
        Object $result = bulkSyncUseCase$invoke$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (bulkSyncUseCase$invoke$1.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                SyncRepository syncRepository = this.repository;
                BulkSyncUseCase$invoke$1 bulkSyncUseCase$invoke$3 = bulkSyncUseCase$invoke$1;
                bulkSyncUseCase$invoke$3.L$0 = SpillingKt.nullOutSpilledVariable(function1);
                bulkSyncUseCase$invoke$1.label = 1;
                Object objMo282performBulkSyncgIAlus$112073bb = syncRepository.mo282performBulkSyncgIAlus$112073bb(bulkSyncUseCase$invoke$3);
                return objMo282performBulkSyncgIAlus$112073bb == coroutine_suspended ? coroutine_suspended : objMo282performBulkSyncgIAlus$112073bb;
            case 1:
                ResultKt.throwOnFailure($result);
                return ((Result) $result).unbox-impl();
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: invoke-gIAlu-s$default$2cda065d, reason: not valid java name */
    private static /* synthetic */ Object m692invokegIAlus$default$2cda065d(BulkSyncUseCase bulkSyncUseCase, Function1 function1, Continuation continuation, int i) {
        if ((i & 1) != 0) {
            function1 = BulkSyncUseCase::invoke_gIAlu_s$lambda$0;
        }
        return bulkSyncUseCase.m691invokegIAlus(function1, continuation);
    }

    private static final Unit invoke_gIAlu_s$lambda$0(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }
}
