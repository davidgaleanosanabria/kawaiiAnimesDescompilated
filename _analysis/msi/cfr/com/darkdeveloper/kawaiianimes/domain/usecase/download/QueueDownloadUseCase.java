/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  kotlin.Metadata
 *  kotlin.Result
 *  kotlin.ResultKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.coroutines.jvm.internal.SpillingKt
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.internal.Intrinsics
 */
package com.darkdeveloper.kawaiianimes.domain.usecase.download;

import androidx.compose.runtime.internal.StabilityInferred;
import com.darkdeveloper.kawaiianimes.data.security.PremiumEntitlementAuthorizer;
import com.darkdeveloper.kawaiianimes.data.security.PremiumEntitlementRequiredException;
import com.darkdeveloper.kawaiianimes.domain.repository.DownloadRepository;
import com.darkdeveloper.kawaiianimes.domain.usecase.download.QueueDownloadUseCase;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0004\b\u0006\u0010\u0007JH\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\n2\b\u0010\u000e\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\fH\u0086B\u00a2\u0006\u0004\b\u0012\u0010\u0013R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00ca\u0001\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006\u0014"}, d2={"Lcom/darkdeveloper/kawaiianimes/domain/usecase/download/QueueDownloadUseCase;", "", "repository", "Lcom/darkdeveloper/kawaiianimes/domain/repository/DownloadRepository;", "premiumEntitlement", "Lcom/darkdeveloper/kawaiianimes/data/security/PremiumEntitlementAuthorizer;", "<init>", "(Lcom/darkdeveloper/kawaiianimes/domain/repository/DownloadRepository;Lcom/darkdeveloper/kawaiianimes/data/security/PremiumEntitlementAuthorizer;)V", "invoke", "Lkotlin/Result;", "", "animeId", "", "animeName", "animePoster", "episodeNumber", "episodeId", "language", "invoke-bMdYcbs", "(ILjava/lang/String;Ljava/lang/String;IIILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=1)
public final class QueueDownloadUseCase {
    private final DownloadRepository repository;
    private final PremiumEntitlementAuthorizer premiumEntitlement;
    @JvmField
    private static int $stable;

    /*
     * WARNING - void declaration
     */
    public QueueDownloadUseCase(DownloadRepository repository, PremiumEntitlementAuthorizer premiumEntitlement) {
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)repository, (String)"repository");
        Intrinsics.checkNotNullParameter((Object)premiumEntitlement, (String)"premiumEntitlement");
        this.repository = var1_1;
        this.premiumEntitlement = var2_2;
    }

    /*
     * Unable to fully structure code
     */
    public final Object invoke-bMdYcbs(int animeId, String animeName, String animePoster, int episodeNumber, int episodeId, int language, Continuation<? super Result<String>> $completion) {
        if (!($completion instanceof invoke.1)) ** GOTO lbl-1000
        var8_8 = $completion;
        if ((var8_8.label & -2147483648) != 0) {
            var8_8.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                int I$0;
                int I$1;
                int I$2;
                int I$3;
                Object L$0;
                Object L$1;
                /* synthetic */ Object result;
                private /* synthetic */ QueueDownloadUseCase this$0;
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
                    Object object = this.this$0.invoke-bMdYcbs(0, null, null, 0, 0, 0, (Continuation<? super Result<String>>)((Continuation)this));
                    if (object == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                        return object;
                    }
                    return Result.box-impl((Object)object);
                }
            };
        }
        $result = $continuation.result;
        var9_9 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                if (!this.premiumEntitlement.hasValidEntitlement()) break;
                $continuation.L$0 = SpillingKt.nullOutSpilledVariable((Object)var2_2);
                $continuation.L$1 = SpillingKt.nullOutSpilledVariable((Object)var3_3);
                $continuation.I$0 = var1_1;
                $continuation.I$1 = episodeNumber;
                $continuation.I$2 = episodeId;
                $continuation.I$3 = language;
                $continuation.label = 1;
                v0 = this.repository.queueDownload-bMdYcbs(animeId, animeName, animePoster, episodeNumber, episodeId, language, (Continuation<? super Result<String>>)$continuation);
                if (v0 == var9_9) {
                    return var9_9;
                }
                ** GOTO lbl39
            }
            case 1: {
                $continuation.I$3;
                $continuation.I$2;
                $continuation.I$1;
                $continuation.I$0;
                (String)$continuation.L$1;
                (String)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = ((Result)$result).unbox-impl();
lbl39:
                // 2 sources

                return v0;
            }
        }
        return Result.constructor-impl((Object)ResultKt.createFailure((Throwable)new PremiumEntitlementRequiredException()));
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}

