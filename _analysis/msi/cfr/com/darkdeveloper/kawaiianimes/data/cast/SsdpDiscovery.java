/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  kotlin.Metadata
 *  kotlin.Result
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.collections.SetsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.CoroutineContext
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.SpillingKt
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.sequences.Sequence
 *  kotlin.sequences.SequencesKt
 *  kotlin.text.Charsets
 *  kotlin.text.StringsKt
 *  kotlinx.coroutines.BuildersKt
 *  kotlinx.coroutines.CoroutineScope
 *  kotlinx.coroutines.CoroutineScopeKt
 *  kotlinx.coroutines.DelayKt
 *  kotlinx.coroutines.Dispatchers
 *  kotlinx.coroutines.Job
 *  kotlinx.coroutines.channels.ChannelResult
 *  kotlinx.coroutines.channels.ProduceKt
 *  kotlinx.coroutines.channels.ProducerScope
 *  kotlinx.coroutines.flow.Flow
 *  kotlinx.coroutines.flow.FlowKt
 */
package com.darkdeveloper.kawaiianimes.data.cast;

import androidx.compose.runtime.internal.StabilityInferred;
import com.darkdeveloper.kawaiianimes.data.cast.SsdpDiscovery;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetSocketAddress;
import java.net.URI;
import java.nio.charset.Charset;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.channels.ChannelResult;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ProducerScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000eB5\u0012\u0012\u0010\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0003\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u00a2\u0006\u0004\b\t\u0010\nJ\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fR\u001a\u0010\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00ca\u0001\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\u0003\u0010\u0000\u00a8\u0006\u000f"}, d2={"Lcom/darkdeveloper/kawaiianimes/data/cast/SsdpDiscovery;", "", "acquireMulticast", "Lkotlin/Function0;", "", "socketFactory", "Ljava/net/DatagramSocket;", "destination", "Ljava/net/InetSocketAddress;", "<init>", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Ljava/net/InetSocketAddress;)V", "locations", "Lkotlinx/coroutines/flow/Flow;", "", "Companion", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=0)
public final class SsdpDiscovery {
    public static final Companion Companion = new Companion(0);
    private final Function0<Function0<Unit>> acquireMulticast;
    private final Function0<DatagramSocket> socketFactory;
    private final InetSocketAddress destination;
    @JvmField
    private static int $stable;

    /*
     * WARNING - void declaration
     */
    private SsdpDiscovery(Function0<? extends Function0<Unit>> acquireMulticast, Function0<? extends DatagramSocket> socketFactory, InetSocketAddress destination) {
        void var3_3;
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter(acquireMulticast, (String)"acquireMulticast");
        Intrinsics.checkNotNullParameter(socketFactory, (String)"socketFactory");
        Intrinsics.checkNotNullParameter((Object)destination, (String)"destination");
        this.acquireMulticast = var1_1;
        this.socketFactory = var2_2;
        this.destination = var3_3;
    }

    public /* synthetic */ SsdpDiscovery(Function0 function0, Function0 function02, InetSocketAddress inetSocketAddress, int n) {
        if ((n & 2) != 0) {
            function02 = SsdpDiscovery::_init_$lambda$0;
        }
        if ((n & 4) != 0) {
            inetSocketAddress = new InetSocketAddress("239.255.255.250", 1900);
        }
        this((Function0<? extends Function0<Unit>>)function0, (Function0<? extends DatagramSocket>)function02, inetSocketAddress);
    }

    public final Flow<String> locations() {
        return FlowKt.callbackFlow((Function2)((Function2)new Function2<ProducerScope<? super String>, Continuation<? super Unit>, Object>(this, null){
            private Object L$1;
            private Object L$2;
            private int label;
            private /* synthetic */ Object L$0;
            private /* synthetic */ SsdpDiscovery this$0;
            {
                void var2_2;
                void var1_1;
                this.this$0 = var1_1;
                super(2, (Continuation)var2_2);
            }

            /*
             * WARNING - void declaration
             * Enabled force condition propagation
             * Lifted jumps to return sites
             */
            public final Object invokeSuspend(Object $result) {
                ProducerScope producerScope = (ProducerScope)this.L$0;
                Object object = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        void var3_4;
                        void var1_1;
                        void $this$callbackFlow;
                        ResultKt.throwOnFailure((Object)$result);
                        AtomicReference<DatagramSocket> ownedSocket = new AtomicReference<DatagramSocket>();
                        Job worker2 = BuildersKt.launch$default((CoroutineScope)((CoroutineScope)$this$callbackFlow), (CoroutineContext)((CoroutineContext)Dispatchers.getIO()), null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this.this$0, ownedSocket, (ProducerScope<? super String>)$this$callbackFlow, null){
                            private int label;
                            private /* synthetic */ Object L$0;
                            private /* synthetic */ SsdpDiscovery this$0;
                            private /* synthetic */ AtomicReference<DatagramSocket> $ownedSocket;
                            private /* synthetic */ ProducerScope<String> $$this$callbackFlow;
                            {
                                void var3_3;
                                void var2_2;
                                void var1_1;
                                this.this$0 = var1_1;
                                this.$ownedSocket = var2_2;
                                this.$$this$callbackFlow = var3_3;
                                super(2, $completion);
                            }

                            /*
                             * WARNING - void declaration
                             * Enabled force condition propagation
                             * Lifted jumps to return sites
                             */
                            public final Object invokeSuspend(Object $result) {
                                void $this$launch;
                                DatagramSocket socket;
                                Function0 release;
                                CoroutineScope coroutineScope;
                                block13: {
                                    coroutineScope = (CoroutineScope)this.L$0;
                                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                    ResultKt.throwOnFailure((Object)$result);
                                    release = null;
                                    release = (Function0)SsdpDiscovery.access$getAcquireMulticast$p(this.this$0).invoke();
                                    socket = (DatagramSocket)SsdpDiscovery.access$getSocketFactory$p(this.this$0).invoke();
                                    this.$ownedSocket.set(socket);
                                    if (CoroutineScopeKt.isActive((CoroutineScope)$this$launch)) break block13;
                                    socket.close();
                                    Unit unit = Unit.INSTANCE;
                                    DatagramSocket datagramSocket = this.$ownedSocket.getAndSet(null);
                                    if (datagramSocket != null) {
                                        datagramSocket.close();
                                    }
                                    Function0 function0 = release;
                                    if (function0 == null) return unit;
                                    function0.invoke();
                                    return unit;
                                }
                                try {
                                    Job sender2 = BuildersKt.launch$default((CoroutineScope)$this$launch, null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(socket, this.this$0, null){
                                        private Object L$0;
                                        private Object L$1;
                                        private SsdpDiscovery L$2$5f790d9c;
                                        private int I$0;
                                        private int I$1;
                                        private int I$2;
                                        private int label;
                                        private /* synthetic */ DatagramSocket $socket;
                                        private /* synthetic */ SsdpDiscovery this$0;
                                        {
                                            void var3_3;
                                            void var2_2;
                                            void var1_1;
                                            this.$socket = var1_1;
                                            this.this$0 = var2_2;
                                            super(2, (Continuation)var3_3);
                                        }

                                        /*
                                         * Unable to fully structure code
                                         */
                                        public final Object invokeSuspend(Object $result) {
                                            var7_3 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                            switch (this.label) {
                                                case 0: {
                                                    ResultKt.throwOnFailure((Object)$result);
                                                    v0 = "M-SEARCH * HTTP/1.1\r\nHOST: 239.255.255.250:1900\r\nMAN: \"ssdp:discover\"\r\nMX: 1\r\nST: ssdp:all\r\n\r\n".getBytes(Charsets.US_ASCII);
                                                    Intrinsics.checkNotNullExpressionValue((Object)v0, (String)"getBytes(...)");
                                                    request = v0;
                                                    var3_5 = 3;
                                                    var4_6 = this.$socket;
                                                    var5_7 = this.this$0;
                                                    var6_8 = 0;
lbl12:
                                                    // 2 sources

                                                    while (var6_8 < var3_5) {
                                                        it = var6_8;
                                                        var4_6.send(new DatagramPacket(request, request.length, SsdpDiscovery.access$getDestination$p(var5_7)));
                                                        this.L$0 = request;
                                                        this.L$1 = var4_6;
                                                        this.L$2$5f790d9c = var5_7;
                                                        this.I$0 = var3_5;
                                                        this.I$1 = var6_8;
                                                        this.I$2 = var1_2;
                                                        this.label = 1;
                                                        if (DelayKt.delay((long)2500L, (Continuation)this) == var7_3) {
                                                            return var7_3;
                                                        }
                                                        ** GOTO lbl34
                                                    }
                                                    break;
                                                }
                                                case 1: {
                                                    var6_8 = this.I$1;
                                                    var3_5 = this.I$0;
                                                    var5_7 = this.L$2$5f790d9c;
                                                    var4_6 = (DatagramSocket)this.L$1;
                                                    request = (byte[])this.L$0;
                                                    ResultKt.throwOnFailure((Object)var1_1);
lbl34:
                                                    // 2 sources

                                                    ++var6_8;
                                                    ** GOTO lbl12
                                                }
                                            }
                                            return Unit.INSTANCE;
                                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                        }

                                        /*
                                         * WARNING - void declaration
                                         */
                                        public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                                            void var2_2;
                                            return (Continuation)new /* invalid duplicate definition of identical inner class */;
                                        }

                                        /*
                                         * WARNING - void declaration
                                         */
                                        private Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                                            void var2_2;
                                            void var1_1;
                                            return (this.create(var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
                                        }
                                    }), (int)3, null);
                                    try {
                                        while (CoroutineScopeKt.isActive((CoroutineScope)$this$launch)) {
                                            Charset charset;
                                            int n;
                                            byte[] byArray;
                                            DatagramPacket datagramPacket = new DatagramPacket(new byte[8192], 8192);
                                            socket.receive(datagramPacket);
                                            Intrinsics.checkNotNullExpressionValue((Object)datagramPacket.getData(), (String)"getData(...)");
                                            int n2 = datagramPacket.getOffset();
                                            String string2 = SsdpDiscovery.Companion.parseLocation$KawaiiAnimesKMP_composeApp(new String(byArray, n2, n = datagramPacket.getLength(), charset = Charsets.UTF_8));
                                            if (string2 == null) continue;
                                            String string3 = string2;
                                            ProducerScope<String> producerScope = this.$$this$callbackFlow;
                                            String string4 = string3;
                                            ChannelResult.box-impl((Object)producerScope.trySend-JP2dKIU((Object)string4));
                                        }
                                    }
                                    finally {
                                        Job.cancel$default((Job)sender2, null, (int)1, null);
                                    }
                                }
                                catch (Exception e) {
                                    block15: {
                                        try {
                                            void var3_4;
                                            if (!CoroutineScopeKt.isActive((CoroutineScope)coroutineScope)) break block15;
                                            this.$$this$callbackFlow.close((Throwable)var3_4);
                                        }
                                        catch (Throwable throwable) {
                                            void var1_1;
                                            DatagramSocket datagramSocket = this.$ownedSocket.getAndSet(null);
                                            if (datagramSocket != null) {
                                                datagramSocket.close();
                                            }
                                            void v5 = var1_1;
                                            if (v5 == null) throw throwable;
                                            v5.invoke();
                                            throw throwable;
                                        }
                                    }
                                    DatagramSocket datagramSocket = this.$ownedSocket.getAndSet(null);
                                    if (datagramSocket != null) {
                                        datagramSocket.close();
                                    }
                                    Function0 function0 = release;
                                    if (function0 == null) return Unit.INSTANCE;
                                    function0.invoke();
                                    return Unit.INSTANCE;
                                }
                                DatagramSocket datagramSocket = this.$ownedSocket.getAndSet(null);
                                if (datagramSocket != null) {
                                    datagramSocket.close();
                                }
                                Function0 function0 = release;
                                if (function0 == null) return Unit.INSTANCE;
                                function0.invoke();
                                return Unit.INSTANCE;
                            }

                            /*
                             * WARNING - void declaration
                             */
                            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                                void var1_1;
                                locations.worker.1 var2_2;
                                var2_2 = new /* invalid duplicate definition of identical inner class */;
                                v0.L$0 = var1_1;
                                return (Continuation)var2_2;
                            }

                            /*
                             * WARNING - void declaration
                             */
                            private Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                                void var2_2;
                                void var1_1;
                                return (this.create(var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
                            }
                        }), (int)2, null);
                        this.L$0 = SpillingKt.nullOutSpilledVariable((Object)producerScope);
                        this.L$1 = SpillingKt.nullOutSpilledVariable((Object)var1_1);
                        this.L$2 = SpillingKt.nullOutSpilledVariable((Object)var3_4);
                        this.label = 1;
                        if (ProduceKt.awaitClose((ProducerScope)$this$callbackFlow, () -> locations.1.invokeSuspend$lambda$0(ownedSocket, worker2), (Continuation)((Continuation)this)) != object) return Unit.INSTANCE;
                        return object;
                    }
                    case 1: {
                        void var1_1;
                        Job cfr_ignored_0 = (Job)this.L$2;
                        AtomicReference cfr_ignored_1 = (AtomicReference)this.L$1;
                        ResultKt.throwOnFailure((Object)var1_1);
                        return Unit.INSTANCE;
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            /*
             * WARNING - void declaration
             */
            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                void var1_1;
                locations.1 var2_2;
                var2_2 = new /* invalid duplicate definition of identical inner class */;
                v0.L$0 = var1_1;
                return (Continuation)var2_2;
            }

            /*
             * WARNING - void declaration
             */
            private Object invoke(ProducerScope<? super String> p1, Continuation<? super Unit> p2) {
                void var2_2;
                void var1_1;
                return (this.create(var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
            }

            /*
             * WARNING - void declaration
             */
            private static final Unit invokeSuspend$lambda$0(AtomicReference $ownedSocket, Job $worker) {
                void var1_1;
                DatagramSocket datagramSocket = $ownedSocket.getAndSet(null);
                if (datagramSocket != null) {
                    datagramSocket.close();
                }
                Job.cancel$default((Job)var1_1, null, (int)1, null);
                return Unit.INSTANCE;
            }
        }));
    }

    private static final DatagramSocket _init_$lambda$0() {
        return new DatagramSocket(0);
    }

    public static final /* synthetic */ Function0 access$getAcquireMulticast$p(SsdpDiscovery $this) {
        return $this.acquireMulticast;
    }

    public static final /* synthetic */ Function0 access$getSocketFactory$p(SsdpDiscovery $this) {
        return $this.socketFactory;
    }

    public static final /* synthetic */ InetSocketAddress access$getDestination$p(SsdpDiscovery $this) {
        return $this.destination;
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0005H\u0000\u00a2\u0006\u0002\b\u0007\u00a8\u0006\b"}, d2={"Lcom/darkdeveloper/kawaiianimes/data/cast/SsdpDiscovery$Companion;", "", "<init>", "()V", "parseLocation", "", "message", "parseLocation$KawaiiAnimesKMP_composeApp", "KawaiiAnimesKMP:composeApp"})
    @SourceDebugExtension(value={"SMAP\nSsdpDiscovery.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SsdpDiscovery.kt\ncom/darkdeveloper/kawaiianimes/data/cast/SsdpDiscovery$Companion\n+ 2 _Sequences.kt\nkotlin/sequences/SequencesKt___SequencesKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,72:1\n184#2,2:73\n1#3:75\n*S KotlinDebug\n*F\n+ 1 SsdpDiscovery.kt\ncom/darkdeveloper/kawaiianimes/data/cast/SsdpDiscovery$Companion\n*L\n65#1:73,2\n*E\n"})
    public static final class Companion {
        private Companion() {
        }

        /*
         * WARNING - void declaration
         */
        public final String parseLocation$KawaiiAnimesKMP_composeApp(String message) {
            String string2;
            Object v1;
            Object object;
            Object lines2;
            block10: {
                Intrinsics.checkNotNullParameter((Object)message, (String)"message");
                lines2 = StringsKt.lineSequence((CharSequence)message);
                String string3 = (String)SequencesKt.firstOrNull((Sequence)lines2);
                if (string3 == null) {
                    string3 = "";
                }
                if (!StringsKt.startsWith((String)string3, (String)"HTTP/1.1 200", (boolean)true)) {
                    return null;
                }
                lines2 = SequencesKt.drop((Sequence)lines2, (int)1);
                for (Object element$iv : lines2) {
                    lines2 = (String)element$iv;
                    if (!StringsKt.equals((String)((Object)StringsKt.trim((CharSequence)StringsKt.substringBefore$default((String)lines2, (char)':', null, (int)2, null))).toString(), (String)"location", (boolean)true)) continue;
                    v1 = object;
                    break block10;
                }
                v1 = null;
            }
            Object object2 = v1;
            if (object2 == null || (lines2 = StringsKt.substringAfter$default((String)object2, (char)':', null, (int)2, null)) == null || (object2 = ((Object)StringsKt.trim((CharSequence)((CharSequence)lines2))).toString()) == null) {
                return null;
            }
            Object location = object2;
            object2 = this;
            try {
                Companion cfr_ignored_0 = (Companion)object2;
                object2 = Result.constructor-impl((Object)new URI((String)location));
            }
            catch (Throwable throwable) {
                object2 = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)throwable));
            }
            URI uRI = (URI)(Result.isFailure-impl((Object)object2) ? null : object2);
            if (uRI == null) {
                return null;
            }
            URI uri = uRI;
            Object[] objectArray = new String[2];
            object = objectArray;
            objectArray[0] = "http";
            object[1] = "https";
            Iterable iterable = SetsKt.setOf((Object[])object);
            String string4 = uri.getScheme();
            if (string4 != null) {
                String string5 = string4.toLowerCase(Locale.ROOT);
                string2 = string5;
                Intrinsics.checkNotNullExpressionValue((Object)string5, (String)"toLowerCase(...)");
            } else {
                string2 = null;
            }
            if (CollectionsKt.contains((Iterable)iterable, (Object)string2) && !((object = (CharSequence)uri.getHost()) == null || StringsKt.isBlank((CharSequence)object)) && ((URI)object2).getUserInfo() == null) {
                void var1_1;
                return var1_1;
            }
            return null;
        }

        public /* synthetic */ Companion(byte by) {
            this();
        }
    }
}

