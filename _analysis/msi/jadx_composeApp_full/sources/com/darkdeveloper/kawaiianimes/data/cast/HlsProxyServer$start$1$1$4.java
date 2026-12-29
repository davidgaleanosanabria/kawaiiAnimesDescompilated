package com.darkdeveloper.kawaiianimes.data.cast;

import io.ktor.server.routing.RoutingContext;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: HlsProxyServer.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/cast/HlsProxyServer$start$1$1$4.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lio/ktor/server/routing/RoutingContext;"})
@DebugMetadata(f = "HlsProxyServer.kt", l = {107}, nl = {-1}, i = {0}, s = {"L$0"}, n = {"$this$head"}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.data.cast.HlsProxyServer$start$1$1$4", v = 2)
final class HlsProxyServer$start$1$1$4 extends SuspendLambda implements Function2<RoutingContext, Continuation<? super Unit>, Object> {
    private int label;
    private /* synthetic */ Object L$0;
    private /* synthetic */ HlsProxyServer this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    HlsProxyServer$start$1$1$4(HlsProxyServer $receiver, Continuation<? super HlsProxyServer$start$1$1$4> continuation) {
        super(2, continuation);
        this.this$0 = $receiver;
    }

    public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
        Continuation<Unit> hlsProxyServer$start$1$1$4 = new HlsProxyServer$start$1$1$4(this.this$0, continuation);
        hlsProxyServer$start$1$1$4.L$0 = value;
        return hlsProxyServer$start$1$1$4;
    }

    private Object invoke(RoutingContext p1, Continuation<? super Unit> continuation) {
        return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object $result) {
        RoutingContext $this$head = (RoutingContext) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                this.L$0 = SpillingKt.nullOutSpilledVariable($this$head);
                this.label = 1;
                if (this.this$0.serve($this$head.getCall(), true, (Continuation) this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                ResultKt.throwOnFailure($result);
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Unit.INSTANCE;
    }

    public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
        return create((RoutingContext) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
    }
}
