package com.darkdeveloper.kawaiianimes.domain.usecase.download;

import androidx.compose.runtime.internal.StabilityInferred;
import com.darkdeveloper.kawaiianimes.data.security.PremiumEntitlementAuthorizer;
import com.darkdeveloper.kawaiianimes.data.security.PremiumEntitlementRequiredException;
import com.darkdeveloper.kawaiianimes.domain.model.DownloadRequest;
import com.darkdeveloper.kawaiianimes.domain.repository.DownloadRepository;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DownloadUseCases.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/domain/usecase/download/StartDownloadUseCase.class */
@StabilityInferred(parameters = 1)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u001e\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u000b\u001a\u00020\fH\u0086B¢\u0006\u0004\b\r\u0010\u000eJ:\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\n0\t2\"\u0010\u0010\u001a\u001e\b\u0001\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0011H\u0082@¢\u0006\u0004\b\u0013\u0010\u0014R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000Ê\u0001\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u0015"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/domain/usecase/download/StartDownloadUseCase;", "", "repository", "Lcom/darkdeveloper/kawaiianimes/domain/repository/DownloadRepository;", "premiumEntitlement", "Lcom/darkdeveloper/kawaiianimes/data/security/PremiumEntitlementAuthorizer;", "<init>", "(Lcom/darkdeveloper/kawaiianimes/domain/repository/DownloadRepository;Lcom/darkdeveloper/kawaiianimes/data/security/PremiumEntitlementAuthorizer;)V", "invoke", "Lkotlin/Result;", "", "request", "Lcom/darkdeveloper/kawaiianimes/domain/model/DownloadRequest;", "invoke-gIAlu-s", "(Lcom/darkdeveloper/kawaiianimes/domain/model/DownloadRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "authorize", "block", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "authorize-gIAlu-s", "(Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final class StartDownloadUseCase {
    private final DownloadRepository repository;
    private final PremiumEntitlementAuthorizer premiumEntitlement;

    @JvmField
    private static int $stable;

    public StartDownloadUseCase(DownloadRepository repository, PremiumEntitlementAuthorizer premiumEntitlement) {
        Intrinsics.checkNotNullParameter(repository, "repository");
        Intrinsics.checkNotNullParameter(premiumEntitlement, "premiumEntitlement");
        this.repository = repository;
        this.premiumEntitlement = premiumEntitlement;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0024  */
    /* JADX INFO: renamed from: invoke-gIAlu-s, reason: not valid java name */
    public final Object m678invokegIAlus(DownloadRequest request, Continuation<? super Result<String>> continuation) {
        StartDownloadUseCase$invoke$1 startDownloadUseCase$invoke$1;
        if (continuation instanceof StartDownloadUseCase$invoke$1) {
            StartDownloadUseCase$invoke$1 startDownloadUseCase$invoke$2 = (StartDownloadUseCase$invoke$1) continuation;
            startDownloadUseCase$invoke$1 = startDownloadUseCase$invoke$2;
            if ((startDownloadUseCase$invoke$2.label & Integer.MIN_VALUE) != 0) {
                startDownloadUseCase$invoke$1.label -= Integer.MIN_VALUE;
            } else {
                startDownloadUseCase$invoke$1 = new StartDownloadUseCase$invoke$1(this, continuation);
            }
        } else {
            startDownloadUseCase$invoke$1 = new StartDownloadUseCase$invoke$1(this, continuation);
        }
        Object $result = startDownloadUseCase$invoke$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (startDownloadUseCase$invoke$1.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                StartDownloadUseCase$invoke$2 startDownloadUseCase$invoke$3 = new StartDownloadUseCase$invoke$2(this, null, null);
                StartDownloadUseCase$invoke$1 startDownloadUseCase$invoke$4 = startDownloadUseCase$invoke$1;
                startDownloadUseCase$invoke$4.L$0 = SpillingKt.nullOutSpilledVariable((Object) null);
                startDownloadUseCase$invoke$1.label = 1;
                Object objM679authorizegIAlus = m679authorizegIAlus(startDownloadUseCase$invoke$3, startDownloadUseCase$invoke$4);
                if (objM679authorizegIAlus == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return objM679authorizegIAlus;
            case 1:
                ResultKt.throwOnFailure($result);
                return ((Result) $result).unbox-impl();
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0024  */
    /* JADX INFO: renamed from: authorize-gIAlu-s, reason: not valid java name */
    public final Object m679authorizegIAlus(Function1<? super Continuation<? super Result<String>>, ? extends Object> function1, Continuation<? super Result<String>> continuation) {
        StartDownloadUseCase$authorize$1 startDownloadUseCase$authorize$1;
        Object objInvoke;
        if (continuation instanceof StartDownloadUseCase$authorize$1) {
            StartDownloadUseCase$authorize$1 startDownloadUseCase$authorize$2 = (StartDownloadUseCase$authorize$1) continuation;
            startDownloadUseCase$authorize$1 = startDownloadUseCase$authorize$2;
            if ((startDownloadUseCase$authorize$2.label & Integer.MIN_VALUE) != 0) {
                startDownloadUseCase$authorize$1.label -= Integer.MIN_VALUE;
            } else {
                startDownloadUseCase$authorize$1 = new StartDownloadUseCase$authorize$1(this, continuation);
            }
        } else {
            startDownloadUseCase$authorize$1 = new StartDownloadUseCase$authorize$1(this, continuation);
        }
        Object $result = startDownloadUseCase$authorize$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (startDownloadUseCase$authorize$1.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                if (!this.premiumEntitlement.hasValidEntitlement()) {
                    Result.Companion companion = Result.Companion;
                    return Result.constructor-impl(ResultKt.createFailure(new PremiumEntitlementRequiredException()));
                }
                StartDownloadUseCase$authorize$1 startDownloadUseCase$authorize$3 = startDownloadUseCase$authorize$1;
                startDownloadUseCase$authorize$3.L$0 = SpillingKt.nullOutSpilledVariable(function1);
                startDownloadUseCase$authorize$1.label = 1;
                objInvoke = function1.invoke(startDownloadUseCase$authorize$3);
                if (objInvoke == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                ResultKt.throwOnFailure($result);
                objInvoke = $result;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return ((Result) objInvoke).unbox-impl();
    }
}
