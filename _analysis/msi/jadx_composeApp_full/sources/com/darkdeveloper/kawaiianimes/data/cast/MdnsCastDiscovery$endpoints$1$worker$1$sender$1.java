package com.darkdeveloper.kawaiianimes.data.cast;

import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;

/* JADX INFO: compiled from: MdnsCastDiscovery.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/cast/MdnsCastDiscovery$endpoints$1$worker$1$sender$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
@DebugMetadata(f = "MdnsCastDiscovery.kt", l = {42}, nl = {43}, i = {0, 0}, s = {"L$0", "I$2"}, n = {"query", "it"}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.data.cast.MdnsCastDiscovery$endpoints$1$worker$1$sender$1", v = 2)
final class MdnsCastDiscovery$endpoints$1$worker$1$sender$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    private Object L$0;
    private Object L$1;
    private MdnsCastDiscovery L$2$5f790d9c;
    private int I$0;
    private int I$1;
    private int I$2;
    private int label;
    private /* synthetic */ MdnsCastDiscovery this$0;
    private /* synthetic */ DatagramSocket $socket;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MdnsCastDiscovery$endpoints$1$worker$1$sender$1(MdnsCastDiscovery $receiver, DatagramSocket $socket, Continuation<? super MdnsCastDiscovery$endpoints$1$worker$1$sender$1> continuation) {
        super(2, continuation);
        this.this$0 = $receiver;
        this.$socket = $socket;
    }

    public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
        return new MdnsCastDiscovery$endpoints$1$worker$1$sender$1(this.this$0, this.$socket, continuation);
    }

    private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
        return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object $result) throws IOException {
        int i;
        MdnsCastDiscovery mdnsCastDiscovery;
        DatagramSocket datagramSocket;
        byte[] query;
        int i2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                MdnsCastDiscovery.Companion companion = MdnsCastDiscovery.INSTANCE;
                query = MdnsCastDiscovery.Companion.buildQuery("_googlecast._tcp.local");
                i = this.this$0.queries;
                datagramSocket = this.$socket;
                mdnsCastDiscovery = this.this$0;
                i2 = 0;
                break;
            case 1:
                int i3 = this.I$2;
                int i4 = this.I$1;
                i = this.I$0;
                mdnsCastDiscovery = this.L$2$5f790d9c;
                datagramSocket = (DatagramSocket) this.L$1;
                query = (byte[]) this.L$0;
                ResultKt.throwOnFailure($result);
                i2 = i4 + 1;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        while (i2 < i) {
            int it = i2;
            byte[] bArr = query;
            datagramSocket.send(new DatagramPacket(bArr, bArr.length, mdnsCastDiscovery.destination));
            long j = mdnsCastDiscovery.queryIntervalMs;
            this.L$0 = query;
            this.L$1 = datagramSocket;
            this.L$2$5f790d9c = mdnsCastDiscovery;
            this.I$0 = i;
            this.I$1 = i2;
            this.I$2 = it;
            this.label = 1;
            if (DelayKt.delay(j, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            i2++;
        }
        return Unit.INSTANCE;
    }

    public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
        return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
    }
}
