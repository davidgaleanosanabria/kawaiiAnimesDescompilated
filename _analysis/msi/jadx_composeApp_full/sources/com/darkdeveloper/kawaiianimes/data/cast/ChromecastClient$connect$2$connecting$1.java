package com.darkdeveloper.kawaiianimes.data.cast;

import com.darkdeveloper.kawaiianimes.data.cast.ChromecastClient.C00651;
import java.net.Socket;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonObjectBuilder;

/* JADX INFO: compiled from: ChromecastClient.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/cast/ChromecastClient$connect$2$connecting$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
@DebugMetadata(f = "ChromecastClient.kt", l = {}, nl = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.data.cast.ChromecastClient$connect$2$connecting$1", v = 2)
@SourceDebugExtension({"SMAP\nChromecastClient.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ChromecastClient.kt\ncom/darkdeveloper/kawaiianimes/data/cast/ChromecastClient$connect$2$connecting$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,433:1\n1#2:434\n*E\n"})
final class ChromecastClient$connect$2$connecting$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    private int label;
    private /* synthetic */ ChromecastClient this$0;
    private /* synthetic */ String $host;
    private /* synthetic */ int $port;
    private /* synthetic */ CancellableContinuation<Unit> $continuation;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ChromecastClient$connect$2$connecting$1(ChromecastClient $receiver, String $host, int $port, CancellableContinuation<? super Unit> cancellableContinuation, Continuation<? super ChromecastClient$connect$2$connecting$1> continuation) {
        super(2, continuation);
        this.this$0 = $receiver;
        this.$host = $host;
        this.$port = $port;
        this.$continuation = cancellableContinuation;
    }

    public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
        return new ChromecastClient$connect$2$connecting$1(this.this$0, this.$host, this.$port, this.$continuation, continuation);
    }

    private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
        return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object $result) {
        Socket socketOpenTrustingTlsSocket;
        Socket p0;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        ResultKt.throwOnFailure($result);
        Job deadline = BuildersKt.launch$default(this.this$0.scope, (CoroutineContext) null, (CoroutineStart) null, new ChromecastClient$connect$2$connecting$1$deadline$1(this.this$0, null), 3, (Object) null);
        try {
            Function2 function2 = this.this$0.openSocket;
            if (function2 == null || (p0 = (Socket) function2.invoke(this.$host, Boxing.boxInt(this.$port))) == null) {
                socketOpenTrustingTlsSocket = ChromecastClientKt.openTrustingTlsSocket(this.$host, this.$port, (int) this.this$0.transportTimeoutMs, new ChromecastClient$connect$2$connecting$1$opened$2(this.this$0));
            } else {
                ChromecastClient.access$ownSocket(this.this$0, p0);
                socketOpenTrustingTlsSocket = p0;
            }
            Socket opened = socketOpenTrustingTlsSocket;
            Job.cancel$default(deadline, (CancellationException) null, 1, (Object) null);
            this.this$0.lastPongMs = ChromecastClient.access$nowMs(this.this$0);
            ChromecastClient chromecastClient = this.this$0;
            chromecastClient.writerJob = BuildersKt.launch$default(chromecastClient.scope, Dispatchers.getIO(), (CoroutineStart) null, chromecastClient.new C00651(opened, null), 2, (Object) null);
            this.this$0.readerJob = BuildersKt.launch$default(this.this$0.scope, Dispatchers.getIO(), (CoroutineStart) null, new AnonymousClass1(this.this$0, opened, null), 2, (Object) null);
            this.this$0.send("sender-kawaii", "receiver-0", "urn:x-cast:com.google.cast.tp.connection", new Function1<JsonObjectBuilder, Unit>() { // from class: com.darkdeveloper.kawaiianimes.data.cast.ChromecastClient$connect$2$connecting$1.2
                private static void invoke(JsonObjectBuilder $this$send) {
                    Intrinsics.checkNotNullParameter($this$send, "$this$send");
                    JsonElementBuildersKt.put($this$send, "type", "CONNECT");
                }

                public final /* bridge */ /* synthetic */ Object invoke(Object p1) {
                    JsonObjectBuilder jsonObjectBuilder = (JsonObjectBuilder) p1;
                    Intrinsics.checkNotNullParameter(jsonObjectBuilder, "$this$send");
                    JsonElementBuildersKt.put(jsonObjectBuilder, "type", "CONNECT");
                    return Unit.INSTANCE;
                }
            });
            this.this$0.heartbeatJob = BuildersKt.launch$default(this.this$0.scope, Dispatchers.getIO(), (CoroutineStart) null, new AnonymousClass3(this.this$0, null), 2, (Object) null);
            ChromecastClient chromecastClient2 = this.this$0;
            final ChromecastClient chromecastClient3 = this.this$0;
            chromecastClient2.send("sender-kawaii", "receiver-0", "urn:x-cast:com.google.cast.receiver", new Function1<JsonObjectBuilder, Unit>() { // from class: com.darkdeveloper.kawaiianimes.data.cast.ChromecastClient$connect$2$connecting$1.4
                private void invoke(JsonObjectBuilder $this$send) {
                    Intrinsics.checkNotNullParameter($this$send, "$this$send");
                    JsonElementBuildersKt.put($this$send, "type", "GET_STATUS");
                    JsonElementBuildersKt.put($this$send, "requestId", Integer.valueOf(chromecastClient3.requestIds.getAndIncrement()));
                }

                public final /* bridge */ /* synthetic */ Object invoke(Object p1) {
                    JsonObjectBuilder jsonObjectBuilder = (JsonObjectBuilder) p1;
                    Intrinsics.checkNotNullParameter(jsonObjectBuilder, "$this$send");
                    JsonElementBuildersKt.put(jsonObjectBuilder, "type", "GET_STATUS");
                    JsonElementBuildersKt.put(jsonObjectBuilder, "requestId", Integer.valueOf(chromecastClient3.requestIds.getAndIncrement()));
                    return Unit.INSTANCE;
                }
            });
            if (this.$continuation.isActive()) {
                Continuation continuation = this.$continuation;
                Result.Companion companion = Result.Companion;
                continuation.resumeWith(Result.constructor-impl(Unit.INSTANCE));
            }
        } catch (Exception error) {
            this.this$0.markLost();
            if (this.$continuation.isActive()) {
                Continuation continuation2 = this.$continuation;
                Result.Companion companion2 = Result.Companion;
                continuation2.resumeWith(Result.constructor-impl(ResultKt.createFailure(error)));
            }
        } finally {
            Job.cancel$default(deadline, (CancellationException) null, 1, (Object) null);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.cast.ChromecastClient$connect$2$connecting$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: ChromecastClient.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/cast/ChromecastClient$connect$2$connecting$1$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
    @DebugMetadata(f = "ChromecastClient.kt", l = {}, nl = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.data.cast.ChromecastClient$connect$2$connecting$1$1", v = 2)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private int label;
        private /* synthetic */ ChromecastClient this$0;
        private /* synthetic */ Socket $opened;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(ChromecastClient $receiver, Socket $opened, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = $receiver;
            this.$opened = $opened;
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, this.$opened, continuation);
        }

        private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
            return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object $result) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            ResultKt.throwOnFailure($result);
            ChromecastClient.access$readLoop(this.this$0, this.$opened);
            return Unit.INSTANCE;
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.cast.ChromecastClient$connect$2$connecting$1$3, reason: invalid class name */
    /* JADX INFO: compiled from: ChromecastClient.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/cast/ChromecastClient$connect$2$connecting$1$3.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
    @DebugMetadata(f = "ChromecastClient.kt", l = {108}, nl = {109}, i = {0}, s = {"L$0"}, n = {"$this$launch"}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.data.cast.ChromecastClient$connect$2$connecting$1$3", v = 2)
    @SourceDebugExtension({"SMAP\nChromecastClient.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ChromecastClient.kt\ncom/darkdeveloper/kawaiianimes/data/cast/ChromecastClient$connect$2$connecting$1$3\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,433:1\n1#2:434\n*E\n"})
    static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private int label;
        private /* synthetic */ Object L$0;
        private /* synthetic */ ChromecastClient this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass3(ChromecastClient $receiver, Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
            this.this$0 = $receiver;
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            Continuation<Unit> anonymousClass3 = new AnonymousClass3(this.this$0, continuation);
            anonymousClass3.L$0 = value;
            return anonymousClass3;
        }

        private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
            return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Can't wrap try/catch for region: R(7:19|31|20|23|(1:25)|5|(5:7|(2:9|10)|12|(2:14|16)|18)) */
        /* JADX WARN: Code duplicated, block: B:14:0x0071  */
        /* JADX WARN: Code duplicated, block: B:7:0x0033  */
        /* JADX WARN: Code duplicated, block: B:9:0x0050  */
        /* JADX WARN: Code restructure failed: missing block: B:21:0x00c7, code lost:
        
            r7 = move-exception;
         */
        /* JADX WARN: Code restructure failed: missing block: B:22:0x00c8, code lost:
        
            r0 = kotlin.Result.Companion;
            r7 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(r7));
         */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x00df -> B:5:0x002c). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x00e2 -> B:5:0x002c). Please report as a decompilation issue!!! */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            /*
                Method dump skipped, instruction units count: 250
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.darkdeveloper.kawaiianimes.data.cast.ChromecastClient$connect$2$connecting$1.AnonymousClass3.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
        }
    }

    public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
        return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
    }
}
