package com.darkdeveloper.kawaiianimes.domain.usecase.download;

import androidx.compose.runtime.internal.StabilityInferred;
import com.darkdeveloper.kawaiianimes.data.security.PremiumEntitlementAuthorizer;
import com.darkdeveloper.kawaiianimes.data.security.PremiumEntitlementRequiredException;
import com.darkdeveloper.kawaiianimes.domain.repository.DownloadRepository;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DownloadUseCases.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/domain/usecase/download/QueueDownloadUseCase.class */
@StabilityInferred(parameters = 1)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007JH\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\n2\b\u0010\u000e\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\fH\u0086B¢\u0006\u0004\b\u0012\u0010\u0013R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000Ê\u0001\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u0014"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/domain/usecase/download/QueueDownloadUseCase;", "", "repository", "Lcom/darkdeveloper/kawaiianimes/domain/repository/DownloadRepository;", "premiumEntitlement", "Lcom/darkdeveloper/kawaiianimes/data/security/PremiumEntitlementAuthorizer;", "<init>", "(Lcom/darkdeveloper/kawaiianimes/domain/repository/DownloadRepository;Lcom/darkdeveloper/kawaiianimes/data/security/PremiumEntitlementAuthorizer;)V", "invoke", "Lkotlin/Result;", "", "animeId", "", "animeName", "animePoster", "episodeNumber", "episodeId", "language", "invoke-bMdYcbs", "(ILjava/lang/String;Ljava/lang/String;IIILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final class QueueDownloadUseCase {
    private final DownloadRepository repository;
    private final PremiumEntitlementAuthorizer premiumEntitlement;

    @JvmField
    private static int $stable;

    public QueueDownloadUseCase(DownloadRepository repository, PremiumEntitlementAuthorizer premiumEntitlement) {
        Intrinsics.checkNotNullParameter(repository, "repository");
        Intrinsics.checkNotNullParameter(premiumEntitlement, "premiumEntitlement");
        this.repository = repository;
        this.premiumEntitlement = premiumEntitlement;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0028  */
    /* JADX INFO: renamed from: invoke-bMdYcbs, reason: not valid java name */
    public final Object m674invokebMdYcbs(int animeId, String animeName, String animePoster, int episodeNumber, int episodeId, int language, Continuation<? super Result<String>> continuation) {
        QueueDownloadUseCase$invoke$1 queueDownloadUseCase$invoke$1;
        if (continuation instanceof QueueDownloadUseCase$invoke$1) {
            QueueDownloadUseCase$invoke$1 queueDownloadUseCase$invoke$2 = (QueueDownloadUseCase$invoke$1) continuation;
            queueDownloadUseCase$invoke$1 = queueDownloadUseCase$invoke$2;
            if ((queueDownloadUseCase$invoke$2.label & Integer.MIN_VALUE) != 0) {
                queueDownloadUseCase$invoke$1.label -= Integer.MIN_VALUE;
            } else {
                queueDownloadUseCase$invoke$1 = new QueueDownloadUseCase$invoke$1(this, continuation);
            }
        } else {
            queueDownloadUseCase$invoke$1 = new QueueDownloadUseCase$invoke$1(this, continuation);
        }
        Object $result = queueDownloadUseCase$invoke$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (queueDownloadUseCase$invoke$1.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                if (this.premiumEntitlement.hasValidEntitlement()) {
                    DownloadRepository downloadRepository = this.repository;
                    QueueDownloadUseCase$invoke$1 queueDownloadUseCase$invoke$3 = queueDownloadUseCase$invoke$1;
                    queueDownloadUseCase$invoke$3.L$0 = SpillingKt.nullOutSpilledVariable(animeName);
                    queueDownloadUseCase$invoke$1.L$1 = SpillingKt.nullOutSpilledVariable(animePoster);
                    queueDownloadUseCase$invoke$1.I$0 = animeId;
                    queueDownloadUseCase$invoke$1.I$1 = episodeNumber;
                    queueDownloadUseCase$invoke$1.I$2 = episodeId;
                    queueDownloadUseCase$invoke$1.I$3 = language;
                    queueDownloadUseCase$invoke$1.label = 1;
                    Object objMo257queueDownloadbMdYcbs = downloadRepository.mo257queueDownloadbMdYcbs(animeId, animeName, animePoster, episodeNumber, episodeId, language, queueDownloadUseCase$invoke$3);
                    if (objMo257queueDownloadbMdYcbs == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return objMo257queueDownloadbMdYcbs;
                }
                Result.Companion companion = Result.Companion;
                return Result.constructor-impl(ResultKt.createFailure(new PremiumEntitlementRequiredException()));
            case 1:
                int i = queueDownloadUseCase$invoke$1.I$3;
                int i2 = queueDownloadUseCase$invoke$1.I$2;
                int i3 = queueDownloadUseCase$invoke$1.I$1;
                int i4 = queueDownloadUseCase$invoke$1.I$0;
                ResultKt.throwOnFailure($result);
                return ((Result) $result).unbox-impl();
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
