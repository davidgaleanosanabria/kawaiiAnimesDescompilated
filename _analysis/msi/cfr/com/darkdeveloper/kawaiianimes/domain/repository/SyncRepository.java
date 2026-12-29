/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.Result
 *  kotlin.Unit
 *  kotlin.coroutines.Continuation
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.internal.Intrinsics
 *  kotlinx.coroutines.flow.Flow
 */
package com.darkdeveloper.kawaiianimes.domain.repository;

import com.darkdeveloper.kawaiianimes.domain.repository.SyncState;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u000e\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H&J\u0016\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u00a6@\u00a2\u0006\u0004\b\b\u0010\tJ,\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0014\b\u0002\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00070\fH\u00a6@\u00a2\u0006\u0004\b\u000e\u0010\u000fJ\u000e\u0010\u0010\u001a\u00020\u0011H\u00a6@\u00a2\u0006\u0002\u0010\tJ\u0016\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u0011H\u00a6@\u00a2\u0006\u0002\u0010\u0014\u00a8\u0006\u0015\u00c0\u0006\u0003"}, d2={"Lcom/darkdeveloper/kawaiianimes/domain/repository/SyncRepository;", "", "observeSyncState", "Lkotlinx/coroutines/flow/Flow;", "Lcom/darkdeveloper/kawaiianimes/domain/repository/SyncState;", "performIncrementalSync", "Lkotlin/Result;", "", "performIncrementalSync-IoAF18A", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "performBulkSync", "onProgress", "Lkotlin/Function1;", "", "performBulkSync-gIAlu-s", "(Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getCursors", "Lcom/darkdeveloper/kawaiianimes/domain/repository/SyncCursors;", "saveCursors", "cursors", "(Lcom/darkdeveloper/kawaiianimes/domain/repository/SyncCursors;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "KawaiiAnimesKMP:composeApp"})
public interface SyncRepository {
    public Flow<SyncState> observeSyncState();

    public Object performIncrementalSync-IoAF18A(Continuation<? super Result<Unit>> var1);

    public Object performBulkSync-gIAlu-s$112073bb(Continuation<? super Result<Unit>> var1);

    public static /* synthetic */ Object performBulkSync-gIAlu-s$default(SyncRepository syncRepository, Function1 function1, Continuation continuation, int n, Object object) {
        if (object != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: performBulkSync-gIAlu-s");
        }
        if ((n & 1) != 0) {
            Function1 cfr_ignored_0 = SyncRepository::performBulkSync_gIAlu_s$lambda$0;
        }
        return syncRepository.performBulkSync-gIAlu-s$112073bb((Continuation<? super Result<Unit>>)continuation);
    }

    public Object getCursors$72b156b5$6dd89667();

    public Object saveCursors$5c753323$447a550c();

    private static Unit performBulkSync_gIAlu_s$lambda$0(String it) {
        Intrinsics.checkNotNullParameter((Object)it, (String)"it");
        return Unit.INSTANCE;
    }

    /*
     * Illegal identifiers - consider using --renameillegalidents true
     */
    @Metadata(mv={2, 4, 0}, k=3, xi=816)
    public static final class DefaultImpls {
        private static /* synthetic */ Object performBulkSync-gIAlu-s$default(SyncRepository syncRepository, Function1 function1, Continuation continuation, int n, Object object) {
            return SyncRepository.performBulkSync-gIAlu-s$default(syncRepository, function1, continuation, n, object);
        }
    }
}

