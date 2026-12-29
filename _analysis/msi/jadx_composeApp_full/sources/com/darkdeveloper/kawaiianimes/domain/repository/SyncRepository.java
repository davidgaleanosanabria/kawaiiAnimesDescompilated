package com.darkdeveloper.kawaiianimes.domain.repository;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;

/* JADX INFO: compiled from: SyncRepository.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/domain/repository/SyncRepository.class */
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u000e\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H&J\u0016\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H¦@¢\u0006\u0004\b\b\u0010\tJ,\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0014\b\u0002\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00070\fH¦@¢\u0006\u0004\b\u000e\u0010\u000fJ\u000e\u0010\u0010\u001a\u00020\u0011H¦@¢\u0006\u0002\u0010\tJ\u0016\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u0011H¦@¢\u0006\u0002\u0010\u0014¨\u0006\u0015À\u0006\u0003"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/domain/repository/SyncRepository;", "", "observeSyncState", "Lkotlinx/coroutines/flow/Flow;", "Lcom/darkdeveloper/kawaiianimes/domain/repository/SyncState;", "performIncrementalSync", "Lkotlin/Result;", "", "performIncrementalSync-IoAF18A", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "performBulkSync", "onProgress", "Lkotlin/Function1;", "", "performBulkSync-gIAlu-s", "(Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getCursors", "Lcom/darkdeveloper/kawaiianimes/domain/repository/SyncCursors;", "saveCursors", "cursors", "(Lcom/darkdeveloper/kawaiianimes/domain/repository/SyncCursors;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "KawaiiAnimesKMP:composeApp"})
public interface SyncRepository {
    Flow<SyncState> observeSyncState();

    /* JADX INFO: renamed from: performIncrementalSync-IoAF18A */
    Object mo281performIncrementalSyncIoAF18A(Continuation<? super Result<Unit>> continuation);

    /* JADX INFO: renamed from: performBulkSync-gIAlu-s$112073bb */
    Object mo282performBulkSyncgIAlus$112073bb(Continuation<? super Result<Unit>> continuation);

    Object getCursors$72b156b5$6dd89667();

    Object saveCursors$5c753323$447a550c();

    /* JADX INFO: compiled from: SyncRepository.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/domain/repository/SyncRepository$DefaultImpls.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 816)
    public static final class DefaultImpls {
    }

    /* JADX INFO: renamed from: performBulkSync-gIAlu-s$default, reason: not valid java name */
    static /* synthetic */ Object m617performBulkSyncgIAlus$default(SyncRepository syncRepository, Function1 function1, Continuation continuation, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: performBulkSync-gIAlu-s");
        }
        if ((i & 1) != 0) {
            SyncRepository::performBulkSync_gIAlu_s$lambda$0;
        }
        return syncRepository.mo282performBulkSyncgIAlus$112073bb(continuation);
    }

    private static Unit performBulkSync_gIAlu_s$lambda$0(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }
}
