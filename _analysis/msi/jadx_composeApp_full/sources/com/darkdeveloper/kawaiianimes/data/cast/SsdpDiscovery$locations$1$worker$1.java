package com.darkdeveloper.kawaiianimes.data.cast;

import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Charsets;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.channels.ChannelResult;
import kotlinx.coroutines.channels.ProducerScope;

/* JADX INFO: compiled from: SsdpDiscovery.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/cast/SsdpDiscovery$locations$1$worker$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
@DebugMetadata(f = "SsdpDiscovery.kt", l = {}, nl = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.data.cast.SsdpDiscovery$locations$1$worker$1", v = 2)
@SourceDebugExtension({"SMAP\nSsdpDiscovery.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SsdpDiscovery.kt\ncom/darkdeveloper/kawaiianimes/data/cast/SsdpDiscovery$locations$1$worker$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,72:1\n1#2:73\n*E\n"})
final class SsdpDiscovery$locations$1$worker$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    private int label;
    private /* synthetic */ Object L$0;
    private /* synthetic */ SsdpDiscovery this$0;
    private /* synthetic */ AtomicReference<DatagramSocket> $ownedSocket;
    private /* synthetic */ ProducerScope<String> $$this$callbackFlow;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    SsdpDiscovery$locations$1$worker$1(SsdpDiscovery $receiver, AtomicReference<DatagramSocket> atomicReference, ProducerScope<? super String> producerScope, Continuation<? super SsdpDiscovery$locations$1$worker$1> continuation) {
        super(2, continuation);
        this.this$0 = $receiver;
        this.$ownedSocket = atomicReference;
        this.$$this$callbackFlow = producerScope;
    }

    public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
        Continuation<Unit> ssdpDiscovery$locations$1$worker$1 = new SsdpDiscovery$locations$1$worker$1(this.this$0, this.$ownedSocket, this.$$this$callbackFlow, continuation);
        ssdpDiscovery$locations$1$worker$1.L$0 = value;
        return ssdpDiscovery$locations$1$worker$1;
    }

    private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
        return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object $result) {
        CoroutineScope $this$launch = (CoroutineScope) this.L$0;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        ResultKt.throwOnFailure($result);
        Function0 release = null;
        try {
            try {
                Function0 release2 = (Function0) this.this$0.acquireMulticast.invoke();
                DatagramSocket socket = (DatagramSocket) this.this$0.socketFactory.invoke();
                this.$ownedSocket.set(socket);
                if (!CoroutineScopeKt.isActive($this$launch)) {
                    socket.close();
                    Unit unit = Unit.INSTANCE;
                    DatagramSocket andSet = this.$ownedSocket.getAndSet(null);
                    if (andSet != null) {
                        andSet.close();
                    }
                    if (release2 != null) {
                        release2.invoke();
                    }
                    return unit;
                }
                Job sender = BuildersKt.launch$default($this$launch, (CoroutineContext) null, (CoroutineStart) null, new SsdpDiscovery$locations$1$worker$1$sender$1(socket, this.this$0, null), 3, (Object) null);
                while (CoroutineScopeKt.isActive($this$launch)) {
                    try {
                        DatagramPacket packet = new DatagramPacket(new byte[8192], 8192);
                        socket.receive(packet);
                        SsdpDiscovery.Companion companion = SsdpDiscovery.INSTANCE;
                        byte[] data = packet.getData();
                        Intrinsics.checkNotNullExpressionValue(data, "getData(...)");
                        String it = companion.parseLocation$KawaiiAnimesKMP_composeApp(new String(data, packet.getOffset(), packet.getLength(), Charsets.UTF_8));
                        if (it != null) {
                            ChannelResult.box-impl(this.$$this$callbackFlow.trySend-JP2dKIU(it));
                        }
                    } catch (Throwable th) {
                        Job.cancel$default(sender, (CancellationException) null, 1, (Object) null);
                        throw th;
                    }
                }
                Job.cancel$default(sender, (CancellationException) null, 1, (Object) null);
                DatagramSocket andSet2 = this.$ownedSocket.getAndSet(null);
                if (andSet2 != null) {
                    andSet2.close();
                }
                if (release2 != null) {
                    release2.invoke();
                }
                return Unit.INSTANCE;
            } catch (Exception e) {
                if (CoroutineScopeKt.isActive($this$launch)) {
                    this.$$this$callbackFlow.close(e);
                }
                DatagramSocket andSet3 = this.$ownedSocket.getAndSet(null);
                if (andSet3 != null) {
                    andSet3.close();
                }
                if (0 != 0) {
                    release.invoke();
                }
            }
        } catch (Throwable th2) {
            DatagramSocket andSet4 = this.$ownedSocket.getAndSet(null);
            if (andSet4 != null) {
                andSet4.close();
            }
            if (0 != 0) {
                release.invoke();
            }
            throw th2;
        }
    }

    public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
        return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
    }
}
