package com.darkdeveloper.kawaiianimes.domain.usecase.download;

import com.darkdeveloper.kawaiianimes.domain.model.DownloadRequest;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: DownloadUseCases.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/domain/usecase/download/StartDownloadUseCase$invoke$2.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lkotlin/Result;", ""})
@DebugMetadata(f = "DownloadUseCases.kt", l = {59}, nl = {-1}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.domain.usecase.download.StartDownloadUseCase$invoke$2", v = 2)
final class StartDownloadUseCase$invoke$2 extends SuspendLambda implements Function1<Continuation<? super Result<? extends String>>, Object> {
    private int label;
    private /* synthetic */ StartDownloadUseCase this$0;
    private /* synthetic */ DownloadRequest $request;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    StartDownloadUseCase$invoke$2(StartDownloadUseCase $receiver, DownloadRequest $request, Continuation<? super StartDownloadUseCase$invoke$2> continuation) {
        super(1, continuation);
        this.this$0 = $receiver;
        this.$request = $request;
    }

    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new StartDownloadUseCase$invoke$2(this.this$0, this.$request, continuation);
    }

    private Object invoke(Continuation<? super Result<String>> continuation) {
        return create(continuation).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object $result) {
        Object objMo256startDownloadgIAlus;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                this.label = 1;
                objMo256startDownloadgIAlus = this.this$0.repository.mo256startDownloadgIAlus(this.$request, (Continuation) this);
                if (objMo256startDownloadgIAlus == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                ResultKt.throwOnFailure($result);
                objMo256startDownloadgIAlus = ((Result) $result).unbox-impl();
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Result.box-impl(objMo256startDownloadgIAlus);
    }

    public final /* bridge */ /* synthetic */ Object invoke(Object p1) {
        return create((Continuation) p1).invokeSuspend(Unit.INSTANCE);
    }
}
