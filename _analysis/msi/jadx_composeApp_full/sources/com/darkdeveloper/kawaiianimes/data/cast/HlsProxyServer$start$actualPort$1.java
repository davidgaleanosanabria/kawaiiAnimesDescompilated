package com.darkdeveloper.kawaiianimes.data.cast;

import io.ktor.server.engine.EmbeddedServer;
import io.ktor.server.engine.EngineConnectorConfig;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: HlsProxyServer.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/cast/HlsProxyServer$start$actualPort$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
@DebugMetadata(f = "HlsProxyServer.kt", l = {117}, nl = {-1}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.data.cast.HlsProxyServer$start$actualPort$1", v = 2)
final class HlsProxyServer$start$actualPort$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Integer>, Object> {
    private int label;
    private /* synthetic */ Ref.ObjectRef<EmbeddedServer<?, ?>> $candidate;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    HlsProxyServer$start$actualPort$1(Ref.ObjectRef<EmbeddedServer<?, ?>> objectRef, Continuation<? super HlsProxyServer$start$actualPort$1> continuation) {
        super(2, continuation);
        this.$candidate = objectRef;
    }

    public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
        return new HlsProxyServer$start$actualPort$1(this.$candidate, continuation);
    }

    private Object invoke(CoroutineScope p1, Continuation<? super Integer> continuation) {
        return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object $result) {
        Object objResolvedConnectors;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                this.label = 1;
                objResolvedConnectors = ((EmbeddedServer) this.$candidate.element).getEngine().resolvedConnectors((Continuation) this);
                if (objResolvedConnectors == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                ResultKt.throwOnFailure($result);
                objResolvedConnectors = $result;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Boxing.boxInt(((EngineConnectorConfig) CollectionsKt.single((List) objResolvedConnectors)).getPort());
    }

    public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
        return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
    }
}
