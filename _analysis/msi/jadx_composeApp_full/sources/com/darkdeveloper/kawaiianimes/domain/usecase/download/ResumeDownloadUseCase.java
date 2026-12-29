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
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/domain/usecase/download/ResumeDownloadUseCase.class */
@StabilityInferred(parameters = 1)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u001e\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u000b\u001a\u00020\nH\u0086B¢\u0006\u0004\b\f\u0010\rR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000Ê\u0001\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u000e"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/domain/usecase/download/ResumeDownloadUseCase;", "", "repository", "Lcom/darkdeveloper/kawaiianimes/domain/repository/DownloadRepository;", "premiumEntitlement", "Lcom/darkdeveloper/kawaiianimes/data/security/PremiumEntitlementAuthorizer;", "<init>", "(Lcom/darkdeveloper/kawaiianimes/domain/repository/DownloadRepository;Lcom/darkdeveloper/kawaiianimes/data/security/PremiumEntitlementAuthorizer;)V", "invoke", "Lkotlin/Result;", "", "downloadId", "invoke-gIAlu-s", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final class ResumeDownloadUseCase {
    private final DownloadRepository repository;
    private final PremiumEntitlementAuthorizer premiumEntitlement;

    @JvmField
    private static int $stable;

    public ResumeDownloadUseCase(DownloadRepository repository, PremiumEntitlementAuthorizer premiumEntitlement) {
        Intrinsics.checkNotNullParameter(repository, "repository");
        Intrinsics.checkNotNullParameter(premiumEntitlement, "premiumEntitlement");
        this.repository = repository;
        this.premiumEntitlement = premiumEntitlement;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0024  */
    /* JADX INFO: renamed from: invoke-gIAlu-s, reason: not valid java name */
    public final Object m676invokegIAlus(String downloadId, Continuation<? super Result<String>> continuation) {
        ResumeDownloadUseCase$invoke$1 resumeDownloadUseCase$invoke$1;
        if (continuation instanceof ResumeDownloadUseCase$invoke$1) {
            ResumeDownloadUseCase$invoke$1 resumeDownloadUseCase$invoke$2 = (ResumeDownloadUseCase$invoke$1) continuation;
            resumeDownloadUseCase$invoke$1 = resumeDownloadUseCase$invoke$2;
            if ((resumeDownloadUseCase$invoke$2.label & Integer.MIN_VALUE) != 0) {
                resumeDownloadUseCase$invoke$1.label -= Integer.MIN_VALUE;
            } else {
                resumeDownloadUseCase$invoke$1 = new ResumeDownloadUseCase$invoke$1(this, continuation);
            }
        } else {
            resumeDownloadUseCase$invoke$1 = new ResumeDownloadUseCase$invoke$1(this, continuation);
        }
        Object $result = resumeDownloadUseCase$invoke$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (resumeDownloadUseCase$invoke$1.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                if (!this.premiumEntitlement.hasValidEntitlement()) {
                    Result.Companion companion = Result.Companion;
                    return Result.constructor-impl(ResultKt.createFailure(new PremiumEntitlementRequiredException()));
                }
                DownloadRepository downloadRepository = this.repository;
                ResumeDownloadUseCase$invoke$1 resumeDownloadUseCase$invoke$3 = resumeDownloadUseCase$invoke$1;
                resumeDownloadUseCase$invoke$3.L$0 = SpillingKt.nullOutSpilledVariable(downloadId);
                resumeDownloadUseCase$invoke$1.label = 1;
                Object objMo259resumeDownloadgIAlus = downloadRepository.mo259resumeDownloadgIAlus(downloadId, resumeDownloadUseCase$invoke$3);
                if (objMo259resumeDownloadgIAlus == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return objMo259resumeDownloadgIAlus;
            case 1:
                ResultKt.throwOnFailure($result);
                return ((Result) $result).unbox-impl();
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
