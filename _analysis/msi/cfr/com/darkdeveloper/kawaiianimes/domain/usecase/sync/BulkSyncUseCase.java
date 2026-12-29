/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  kotlin.Metadata
 *  kotlin.Result
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.coroutines.jvm.internal.SpillingKt
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.internal.Intrinsics
 */
package com.darkdeveloper.kawaiianimes.domain.usecase.sync;

import androidx.compose.runtime.internal.StabilityInferred;
import com.darkdeveloper.kawaiianimes.domain.repository.SyncRepository;
import com.darkdeveloper.kawaiianimes.domain.usecase.sync.BulkSyncUseCase;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0004\u0010\u0005J,\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0014\b\u0002\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\b0\nH\u0086B\u00a2\u0006\u0004\b\f\u0010\rR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00ca\u0001\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\u0003\u0010\u0000\u00a8\u0006\u000e"}, d2={"Lcom/darkdeveloper/kawaiianimes/domain/usecase/sync/BulkSyncUseCase;", "", "repository", "Lcom/darkdeveloper/kawaiianimes/domain/repository/SyncRepository;", "<init>", "(Lcom/darkdeveloper/kawaiianimes/domain/repository/SyncRepository;)V", "invoke", "Lkotlin/Result;", "", "onProgress", "Lkotlin/Function1;", "", "invoke-gIAlu-s", "(Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=0)
public final class BulkSyncUseCase {
    private final SyncRepository repository;
    @JvmField
    private static int $stable;

    /*
     * WARNING - void declaration
     */
    public BulkSyncUseCase(SyncRepository repository) {
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)repository, (String)"repository");
        this.repository = var1_1;
    }

    /*
     * Unable to fully structure code
     */
    public final Object invoke-gIAlu-s(Function1<? super String, Unit> onProgress, Continuation<? super Result<Unit>> $completion) {
        if (!($completion instanceof invoke.1)) ** GOTO lbl-1000
        var3_3 = $completion;
        if ((var3_3.label & -2147483648) != 0) {
            var3_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                /* synthetic */ Object result;
                private /* synthetic */ BulkSyncUseCase this$0;
                int label;
                {
                    void var2_2;
                    void var1_1;
                    this.this$0 = var1_1;
                    super((Continuation)var2_2);
                }

                /*
                 * WARNING - void declaration
                 */
                public final Object invokeSuspend(Object $result) {
                    void var1_1;
                    this.result = var1_1;
                    this.label |= Integer.MIN_VALUE;
                    Object object = this.this$0.invoke-gIAlu-s(null, (Continuation<? super Result<Unit>>)((Continuation)this));
                    if (object == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                        return object;
                    }
                    return Result.box-impl((Object)object);
                }
            };
        }
        $result = $continuation.result;
        var4_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = SpillingKt.nullOutSpilledVariable((Object)var1_1);
                $continuation.label = 1;
                v0 = this.repository.performBulkSync-gIAlu-s$112073bb((Continuation<? super Result<Unit>>)$continuation);
                if (v0 == var4_4) {
                    return var4_4;
                }
                ** GOTO lbl23
            }
            case 1: {
                (Function1)var3_3.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = ((Result)var2_2).unbox-impl();
lbl23:
                // 2 sources

                return v0;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    private static /* synthetic */ Object invoke-gIAlu-s$default$2cda065d(BulkSyncUseCase bulkSyncUseCase, Function1 function1, Continuation continuation, int n) {
        if ((n & 1) != 0) {
            function1 = BulkSyncUseCase::invoke_gIAlu_s$lambda$0;
        }
        return bulkSyncUseCase.invoke-gIAlu-s((Function1<? super String, Unit>)function1, (Continuation<? super Result<Unit>>)continuation);
    }

    private static final Unit invoke_gIAlu_s$lambda$0(String it) {
        Intrinsics.checkNotNullParameter((Object)it, (String)"it");
        return Unit.INSTANCE;
    }
}

