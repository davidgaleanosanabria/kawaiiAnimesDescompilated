package com.darkdeveloper.kawaiianimes.data.cast;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: HlsProxyServer.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/cast/HlsProxyServer$fetch$candidate$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0012\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
@DebugMetadata(f = "HlsProxyServer.kt", l = {190}, nl = {421}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.data.cast.HlsProxyServer$fetch$candidate$1", v = 2)
@SourceDebugExtension({"SMAP\nHlsProxyServer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HlsProxyServer.kt\ncom/darkdeveloper/kawaiianimes/data/cast/HlsProxyServer$fetch$candidate$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,420:1\n1#2:421\n*E\n"})
final class HlsProxyServer$fetch$candidate$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super byte[]>, Object> {
    private int label;
    private /* synthetic */ HlsProxyServer this$0;
    private /* synthetic */ HlsProxyServer.Stream $active;
    private /* synthetic */ String $url;
    private /* synthetic */ HlsProxyServer.Kind $kind;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    HlsProxyServer$fetch$candidate$1(HlsProxyServer $receiver, HlsProxyServer.Stream $active, String $url, HlsProxyServer.Kind $kind, Continuation<? super HlsProxyServer$fetch$candidate$1> continuation) {
        super(2, continuation);
        this.this$0 = $receiver;
        this.$active = $active;
        this.$url = $url;
        this.$kind = $kind;
    }

    public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
        return new HlsProxyServer$fetch$candidate$1(this.this$0, this.$active, this.$url, this.$kind, continuation);
    }

    private Object invoke(CoroutineScope p1, Continuation<? super byte[]> continuation) {
        return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object $result) throws Exception {
        Object objFetchUpstream;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                this.label = 1;
                objFetchUpstream = this.this$0.fetchUpstream(this.$active, this.$url, this.$kind, (Continuation) this);
                if (objFetchUpstream == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                ResultKt.throwOnFailure($result);
                objFetchUpstream = $result;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        Object obj = objFetchUpstream;
        byte[] it = (byte[]) obj;
        this.$active.retain(this.$url, it);
        return obj;
    }

    public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
        return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
    }
}
