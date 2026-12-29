package com.darkdeveloper.kawaiianimes.data.cast;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: ChromecastClient.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/cast/ChromecastClient$load$failure$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
@DebugMetadata(f = "ChromecastClient.kt", l = {189}, nl = {-1}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.data.cast.ChromecastClient$load$failure$1", v = 2)
final class ChromecastClient$load$failure$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super String>, Object> {
    private int label;
    private /* synthetic */ ChromecastClient this$0;
    private /* synthetic */ CompletableDeferred<String> $result;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ChromecastClient$load$failure$1(ChromecastClient $receiver, CompletableDeferred<String> completableDeferred, Continuation<? super ChromecastClient$load$failure$1> continuation) {
        super(2, continuation);
        this.this$0 = $receiver;
        this.$result = completableDeferred;
    }

    public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
        return new ChromecastClient$load$failure$1(this.this$0, this.$result, continuation);
    }

    private Object invoke(CoroutineScope p1, Continuation<? super String> continuation) {
        return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object $result) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                this.label = 1;
                Object objAwaitLoad = this.this$0.awaitLoad(this.$result, (Continuation) this);
                return objAwaitLoad == coroutine_suspended ? coroutine_suspended : objAwaitLoad;
            case 1:
                ResultKt.throwOnFailure($result);
                return $result;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
        return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
    }
}
