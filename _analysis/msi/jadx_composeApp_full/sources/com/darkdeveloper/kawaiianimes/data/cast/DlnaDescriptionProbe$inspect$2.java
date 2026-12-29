package com.darkdeveloper.kawaiianimes.data.cast;

import java.io.Closeable;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineScope;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.Request;
import okhttp3.Response;

/* JADX INFO: compiled from: DlnaDescriptionProbe.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/cast/DlnaDescriptionProbe$inspect$2.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/darkdeveloper/kawaiianimes/data/cast/DlnaController;", "Lkotlinx/coroutines/CoroutineScope;"})
@DebugMetadata(f = "DlnaDescriptionProbe.kt", l = {46}, nl = {46}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.data.cast.DlnaDescriptionProbe$inspect$2", v = 2)
@SourceDebugExtension({"SMAP\nDlnaDescriptionProbe.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DlnaDescriptionProbe.kt\ncom/darkdeveloper/kawaiianimes/data/cast/DlnaDescriptionProbe$inspect$2\n+ 2 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,45:1\n433#2,10:46\n1#3:56\n*S KotlinDebug\n*F\n+ 1 DlnaDescriptionProbe.kt\ncom/darkdeveloper/kawaiianimes/data/cast/DlnaDescriptionProbe$inspect$2\n*L\n22#1:46,10\n*E\n"})
final class DlnaDescriptionProbe$inspect$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super DlnaController>, Object> {
    private DlnaDescriptionProbe L$0$5f790d9c;
    private Object L$1;
    private int label;
    private /* synthetic */ DlnaDescriptionProbe this$0;
    private /* synthetic */ String $location;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DlnaDescriptionProbe$inspect$2(DlnaDescriptionProbe $receiver, String $location, Continuation<? super DlnaDescriptionProbe$inspect$2> continuation) {
        super(2, continuation);
        this.this$0 = $receiver;
        this.$location = $location;
    }

    public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
        return new DlnaDescriptionProbe$inspect$2(this.this$0, this.$location, continuation);
    }

    private Object invoke(CoroutineScope p1, Continuation<? super DlnaController> continuation) {
        return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object $result) {
        Object result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                DlnaDescriptionProbe dlnaDescriptionProbe = this.this$0;
                String str = this.$location;
                this.L$0$5f790d9c = dlnaDescriptionProbe;
                this.L$1 = str;
                this.label = 1;
                Continuation uCont$iv = (Continuation) this;
                CancellableContinuation cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(uCont$iv), 1);
                cancellableContinuationImpl.initCancellability();
                final CancellableContinuation continuation = cancellableContinuationImpl;
                final Call call = dlnaDescriptionProbe.client.newCall(new Request.Builder().url(str).build());
                continuation.invokeOnCancellation(new Function1<Throwable, Unit>() { // from class: com.darkdeveloper.kawaiianimes.data.cast.DlnaDescriptionProbe$inspect$2$xml$1$1
                    private void invoke$786b7c60() {
                        call.cancel();
                    }

                    public final /* bridge */ /* synthetic */ Object invoke(Object p1) {
                        call.cancel();
                        return Unit.INSTANCE;
                    }
                });
                call.enqueue(new Callback() { // from class: com.darkdeveloper.kawaiianimes.data.cast.DlnaDescriptionProbe$inspect$2$xml$1$2
                    public final void onFailure(Call call2, IOException e) {
                        Intrinsics.checkNotNullParameter(call2, "call");
                        Intrinsics.checkNotNullParameter(e, "e");
                        if (!continuation.isCancelled()) {
                            Continuation continuation2 = continuation;
                            Result.Companion companion = Result.Companion;
                            continuation2.resumeWith(Result.constructor-impl(ResultKt.createFailure(e)));
                        }
                    }

                    public final void onResponse(Call call2, Response response) {
                        Intrinsics.checkNotNullParameter(call2, "call");
                        Intrinsics.checkNotNullParameter(response, "response");
                        try {
                            Response response2 = (Closeable) response;
                            try {
                                Response it = response2;
                                if (!it.isSuccessful()) {
                                    throw new IOException("HTTP " + it.code());
                                }
                                String body = it.body().string();
                                CloseableKt.closeFinally(response2, (Throwable) null);
                                Continuation continuation2 = continuation;
                                Result.Companion companion = Result.Companion;
                                continuation2.resumeWith(Result.constructor-impl(body));
                            } catch (Throwable th) {
                                CloseableKt.closeFinally(response2, (Throwable) null);
                                throw th;
                            }
                        } catch (Exception e) {
                            if (!continuation.isCancelled()) {
                                Continuation continuation3 = continuation;
                                Result.Companion companion2 = Result.Companion;
                                continuation3.resumeWith(Result.constructor-impl(ResultKt.createFailure(e)));
                            }
                        }
                    }
                });
                result = cancellableContinuationImpl.getResult();
                if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    DebugProbesKt.probeCoroutineSuspended((Continuation) this);
                }
                if (result == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                DlnaDescriptionProbe dlnaDescriptionProbe2 = this.L$0$5f790d9c;
                ResultKt.throwOnFailure($result);
                result = $result;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        String xml = (String) result;
        DlnaController dlnaController = new DlnaController();
        dlnaController.connectDescription$KawaiiAnimesKMP_composeApp(this.$location, xml);
        return dlnaController;
    }

    public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
        return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
    }
}
