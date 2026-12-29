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
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;

/* JADX INFO: compiled from: SsdpDiscovery.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/cast/SsdpDiscovery$locations$1$worker$1$sender$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
@DebugMetadata(f = "SsdpDiscovery.kt", l = {37}, nl = {38}, i = {0, 0}, s = {"L$0", "I$2"}, n = {"request", "it"}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.data.cast.SsdpDiscovery$locations$1$worker$1$sender$1", v = 2)
final class SsdpDiscovery$locations$1$worker$1$sender$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    private Object L$0;
    private Object L$1;
    private SsdpDiscovery L$2$5f790d9c;
    private int I$0;
    private int I$1;
    private int I$2;
    private int label;
    private /* synthetic */ DatagramSocket $socket;
    private /* synthetic */ SsdpDiscovery this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SsdpDiscovery$locations$1$worker$1$sender$1(DatagramSocket $socket, SsdpDiscovery $receiver, Continuation<? super SsdpDiscovery$locations$1$worker$1$sender$1> continuation) {
        super(2, continuation);
        this.$socket = $socket;
        this.this$0 = $receiver;
    }

    public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
        return new SsdpDiscovery$locations$1$worker$1$sender$1(this.$socket, this.this$0, continuation);
    }

    private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
        return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object $result) throws IOException {
        int i;
        SsdpDiscovery ssdpDiscovery;
        DatagramSocket datagramSocket;
        byte[] request;
        int i2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                byte[] bytes = "M-SEARCH * HTTP/1.1\r\nHOST: 239.255.255.250:1900\r\nMAN: \"ssdp:discover\"\r\nMX: 1\r\nST: ssdp:all\r\n\r\n".getBytes(Charsets.US_ASCII);
                Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                request = bytes;
                i = 3;
                datagramSocket = this.$socket;
                ssdpDiscovery = this.this$0;
                i2 = 0;
                break;
            case 1:
                int i3 = this.I$2;
                int i4 = this.I$1;
                i = this.I$0;
                ssdpDiscovery = this.L$2$5f790d9c;
                datagramSocket = (DatagramSocket) this.L$1;
                request = (byte[]) this.L$0;
                ResultKt.throwOnFailure($result);
                i2 = i4 + 1;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        while (i2 < i) {
            int it = i2;
            byte[] bArr = request;
            datagramSocket.send(new DatagramPacket(bArr, bArr.length, ssdpDiscovery.destination));
            this.L$0 = request;
            this.L$1 = datagramSocket;
            this.L$2$5f790d9c = ssdpDiscovery;
            this.I$0 = i;
            this.I$1 = i2;
            this.I$2 = it;
            this.label = 1;
            if (DelayKt.delay(2500L, this) == coroutine_suspended) {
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
