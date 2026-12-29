package com.darkdeveloper.kawaiianimes.data.cast;

import io.ktor.http.Headers;
import io.ktor.http.HttpStatusCode;
import io.ktor.http.content.OutgoingContent;
import io.ktor.server.application.ApplicationCall;
import io.ktor.server.routing.RoutingContext;
import io.ktor.util.reflect.TypeInfo;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import kotlin.reflect.KType;

/* JADX INFO: compiled from: HlsProxyServer.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/cast/HlsProxyServer$start$1$1$5.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lio/ktor/server/routing/RoutingContext;"})
@DebugMetadata(f = "HlsProxyServer.kt", l = {421}, nl = {435}, i = {0, 0, 0}, s = {"L$0", "L$1", "L$2"}, n = {"$this$options", "$this$respond$iv", "message$iv"}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.data.cast.HlsProxyServer$start$1$1$5", v = 2)
@SourceDebugExtension({"SMAP\nHlsProxyServer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HlsProxyServer.kt\ncom/darkdeveloper/kawaiianimes/data/cast/HlsProxyServer$start$1$1$5\n+ 2 ApplicationResponseFunctions.kt\nio/ktor/server/response/ApplicationResponseFunctionsKt\n+ 3 Type.kt\nio/ktor/util/reflect/TypeKt\n*L\n1#1,420:1\n25#2:421\n26#2:435\n97#3,4:422\n119#3,8:426\n101#3:434\n*S KotlinDebug\n*F\n+ 1 HlsProxyServer.kt\ncom/darkdeveloper/kawaiianimes/data/cast/HlsProxyServer$start$1$1$5\n*L\n109#1:421\n109#1:435\n109#1:422,4\n109#1:426,8\n109#1:434\n*E\n"})
final class HlsProxyServer$start$1$1$5 extends SuspendLambda implements Function2<RoutingContext, Continuation<? super Unit>, Object> {
    private Object L$1;
    private Object L$2;
    private int label;
    private /* synthetic */ Object L$0;
    private /* synthetic */ HlsProxyServer this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    HlsProxyServer$start$1$1$5(HlsProxyServer $receiver, Continuation<? super HlsProxyServer$start$1$1$5> continuation) {
        super(2, continuation);
        this.this$0 = $receiver;
    }

    public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
        Continuation<Unit> hlsProxyServer$start$1$1$5 = new HlsProxyServer$start$1$1$5(this.this$0, continuation);
        hlsProxyServer$start$1$1$5.L$0 = value;
        return hlsProxyServer$start$1$1$5;
    }

    private Object invoke(RoutingContext p1, Continuation<? super Unit> continuation) {
        return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object $result) {
        KType kTypeTypeOf;
        RoutingContext $this$options = (RoutingContext) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                ApplicationCall $this$respond$iv = $this$options.getCall();
                Object message$iv = new OutgoingContent.NoContent(this.this$0, $this$options) { // from class: com.darkdeveloper.kawaiianimes.data.cast.HlsProxyServer$start$1$1$5.1
                    private final HttpStatusCode status = HttpStatusCode.Companion.getNoContent();
                    private final Headers headers;

                    {
                        this.headers = HlsProxyServer.relayHeaders$default$57082319($receiver, null, $this$options.getCall().getRequest().getHeaders().get("Origin"), 1);
                    }

                    public final HttpStatusCode getStatus() {
                        return this.status;
                    }

                    public final Headers getHeaders() {
                        return this.headers;
                    }
                };
                KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(AnonymousClass1.class);
                try {
                    kTypeTypeOf = Reflection.typeOf(AnonymousClass1.class);
                } catch (Throwable unused) {
                    kTypeTypeOf = null;
                }
                this.L$0 = SpillingKt.nullOutSpilledVariable($this$options);
                this.L$1 = SpillingKt.nullOutSpilledVariable($this$respond$iv);
                this.L$2 = SpillingKt.nullOutSpilledVariable(message$iv);
                this.label = 1;
                if ($this$respond$iv.respond(message$iv, new TypeInfo(orCreateKotlinClass, false, kTypeTypeOf), (Continuation) this) == coroutine_suspended) {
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
