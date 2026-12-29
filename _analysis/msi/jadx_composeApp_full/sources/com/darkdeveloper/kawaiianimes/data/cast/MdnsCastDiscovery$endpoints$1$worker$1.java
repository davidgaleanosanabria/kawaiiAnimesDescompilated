package com.darkdeveloper.kawaiianimes.data.cast;

import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.channels.ProducerScope;

/* JADX INFO: compiled from: MdnsCastDiscovery.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/cast/MdnsCastDiscovery$endpoints$1$worker$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
@DebugMetadata(f = "MdnsCastDiscovery.kt", l = {}, nl = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.data.cast.MdnsCastDiscovery$endpoints$1$worker$1", v = 2)
@SourceDebugExtension({"SMAP\nMdnsCastDiscovery.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MdnsCastDiscovery.kt\ncom/darkdeveloper/kawaiianimes/data/cast/MdnsCastDiscovery$endpoints$1$worker$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,194:1\n1#2:195\n2199#3,2:196\n*S KotlinDebug\n*F\n+ 1 MdnsCastDiscovery.kt\ncom/darkdeveloper/kawaiianimes/data/cast/MdnsCastDiscovery$endpoints$1$worker$1\n*L\n52#1:196,2\n*E\n"})
final class MdnsCastDiscovery$endpoints$1$worker$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    private int label;
    private /* synthetic */ Object L$0;
    private /* synthetic */ MdnsCastDiscovery this$0;
    private /* synthetic */ AtomicReference<DatagramSocket> $ownedSocket;
    private /* synthetic */ ProducerScope<ChromecastEndpoint> $$this$callbackFlow;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    MdnsCastDiscovery$endpoints$1$worker$1(MdnsCastDiscovery $receiver, AtomicReference<DatagramSocket> atomicReference, ProducerScope<? super ChromecastEndpoint> producerScope, Continuation<? super MdnsCastDiscovery$endpoints$1$worker$1> continuation) {
        super(2, continuation);
        this.this$0 = $receiver;
        this.$ownedSocket = atomicReference;
        this.$$this$callbackFlow = producerScope;
    }

    public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
        Continuation<Unit> mdnsCastDiscovery$endpoints$1$worker$1 = new MdnsCastDiscovery$endpoints$1$worker$1(this.this$0, this.$ownedSocket, this.$$this$callbackFlow, continuation);
        mdnsCastDiscovery$endpoints$1$worker$1.L$0 = value;
        return mdnsCastDiscovery$endpoints$1$worker$1;
    }

    private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
        return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object $result) {
        Object obj;
        CoroutineScope $this$launch = (CoroutineScope) this.L$0;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        ResultKt.throwOnFailure($result);
        try {
            try {
                DatagramSocket socket = (DatagramSocket) this.this$0.socketFactory.invoke();
                this.$ownedSocket.set(socket);
                if (CoroutineScopeKt.isActive($this$launch)) {
                    Job sender = BuildersKt.launch$default($this$launch, (CoroutineContext) null, (CoroutineStart) null, new MdnsCastDiscovery$endpoints$1$worker$1$sender$1(this.this$0, socket, null), 3, (Object) null);
                    try {
                        HashMap known = new HashMap();
                        while (CoroutineScopeKt.isActive($this$launch)) {
                            DatagramPacket packet = new DatagramPacket(new byte[9000], 9000);
                            socket.receive(packet);
                            String host = packet.getAddress().getHostAddress();
                            if (host != null) {
                                try {
                                    Result.Companion companion = Result.Companion;
                                    MdnsCastDiscovery.Companion companion2 = MdnsCastDiscovery.INSTANCE;
                                    byte[] data = packet.getData();
                                    Intrinsics.checkNotNullExpressionValue(data, "getData(...)");
                                    obj = Result.constructor-impl(MdnsCastDiscovery.Companion.parseAll(data, packet.getLength(), host));
                                } catch (Throwable th) {
                                    Result.Companion companion3 = Result.Companion;
                                    obj = Result.constructor-impl(ResultKt.createFailure(th));
                                }
                                Object obj2 = obj;
                                Iterable<ChromecastEndpoint> $this$forEach$iv = (List) (Result.isFailure-impl(obj2) ? CollectionsKt.emptyList() : obj2);
                                ProducerScope<ChromecastEndpoint> producerScope = this.$$this$callbackFlow;
                                for (ChromecastEndpoint endpoint : $this$forEach$iv) {
                                    if (!Intrinsics.areEqual(known.put(endpoint.getId(), endpoint), endpoint)) {
                                        producerScope.trySend-JP2dKIU(endpoint);
                                    }
                                }
                            }
                        }
                        Job.cancel$default(sender, (CancellationException) null, 1, (Object) null);
                        DatagramSocket andSet = this.$ownedSocket.getAndSet(null);
                        if (andSet != null) {
                            andSet.close();
                        }
                        return Unit.INSTANCE;
                    } catch (Throwable th2) {
                        Job.cancel$default(sender, (CancellationException) null, 1, (Object) null);
                        throw th2;
                    }
                }
                socket.close();
                Unit unit = Unit.INSTANCE;
                DatagramSocket andSet2 = this.$ownedSocket.getAndSet(null);
                if (andSet2 != null) {
                    andSet2.close();
                }
                return unit;
            } catch (Exception e) {
                if (CoroutineScopeKt.isActive($this$launch)) {
                    this.$$this$callbackFlow.close(e);
                }
                DatagramSocket andSet3 = this.$ownedSocket.getAndSet(null);
                if (andSet3 != null) {
                    andSet3.close();
                }
            }
        } catch (Throwable th3) {
            DatagramSocket andSet4 = this.$ownedSocket.getAndSet(null);
            if (andSet4 != null) {
                andSet4.close();
            }
            throw th3;
        }
    }

    public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
        return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
    }
}
