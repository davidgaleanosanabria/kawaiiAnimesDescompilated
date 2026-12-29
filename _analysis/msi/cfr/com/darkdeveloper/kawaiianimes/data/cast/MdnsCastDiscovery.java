/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  kotlin.Metadata
 *  kotlin.Pair
 *  kotlin.Result
 *  kotlin.ResultKt
 *  kotlin.TuplesKt
 *  kotlin.Unit
 *  kotlin.collections.ArraysKt
 *  kotlin.collections.CollectionsKt
 *  kotlin.collections.IntIterator
 *  kotlin.collections.MapsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.CoroutineContext
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.SpillingKt
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.ranges.IntProgression
 *  kotlin.ranges.IntRange
 *  kotlin.ranges.RangesKt
 *  kotlin.text.Charsets
 *  kotlin.text.StringsKt
 *  kotlinx.coroutines.BuildersKt
 *  kotlinx.coroutines.CoroutineScope
 *  kotlinx.coroutines.CoroutineScopeKt
 *  kotlinx.coroutines.DelayKt
 *  kotlinx.coroutines.Dispatchers
 *  kotlinx.coroutines.Job
 *  kotlinx.coroutines.channels.ProduceKt
 *  kotlinx.coroutines.channels.ProducerScope
 *  kotlinx.coroutines.flow.Flow
 *  kotlinx.coroutines.flow.FlowKt
 */
package com.darkdeveloper.kawaiianimes.data.cast;

import androidx.compose.runtime.internal.StabilityInferred;
import com.darkdeveloper.kawaiianimes.data.cast.ChromecastEndpoint;
import com.darkdeveloper.kawaiianimes.data.cast.MdnsCastDiscovery;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntProgression;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ProducerScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B5\u0012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u00a2\u0006\u0004\b\u000b\u0010\fJ\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eR\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00ca\u0001\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\u0003\u0010\u0000\u00a8\u0006\u0011"}, d2={"Lcom/darkdeveloper/kawaiianimes/data/cast/MdnsCastDiscovery;", "", "socketFactory", "Lkotlin/Function0;", "Ljava/net/DatagramSocket;", "destination", "Ljava/net/InetSocketAddress;", "queryIntervalMs", "", "queries", "", "<init>", "(Lkotlin/jvm/functions/Function0;Ljava/net/InetSocketAddress;JI)V", "endpoints", "Lkotlinx/coroutines/flow/Flow;", "Lcom/darkdeveloper/kawaiianimes/data/cast/ChromecastEndpoint;", "Companion", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=0)
public final class MdnsCastDiscovery {
    public static final Companion Companion = new Companion(0);
    private final Function0<DatagramSocket> socketFactory;
    private final InetSocketAddress destination;
    private final long queryIntervalMs;
    private final int queries;
    @JvmField
    private static int $stable;
    private static String SERVICE = "_googlecast._tcp.local";
    private static final int TYPE_A = 1;
    private static final int TYPE_PTR = 12;
    private static final int TYPE_TXT = 16;
    private static final int TYPE_SRV = 33;

    /*
     * WARNING - void declaration
     */
    private MdnsCastDiscovery(Function0<? extends DatagramSocket> socketFactory, InetSocketAddress destination, long queryIntervalMs, int queries) {
        void var3_3;
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter(socketFactory, (String)"socketFactory");
        Intrinsics.checkNotNullParameter((Object)destination, (String)"destination");
        this.socketFactory = var1_1;
        this.destination = var2_2;
        this.queryIntervalMs = var3_3;
        this.queries = queries;
    }

    public /* synthetic */ MdnsCastDiscovery(Function0 function0, InetSocketAddress inetSocketAddress, long l, int n, int n2) {
        if ((n2 & 1) != 0) {
            function0 = MdnsCastDiscovery::_init_$lambda$0;
        }
        if ((n2 & 2) != 0) {
            inetSocketAddress = new InetSocketAddress("224.0.0.251", 5353);
        }
        if ((n2 & 4) != 0) {
            l = 2000L;
        }
        if ((n2 & 8) != 0) {
            n = 4;
        }
        this((Function0<? extends DatagramSocket>)function0, inetSocketAddress, l, n);
    }

    public final Flow<ChromecastEndpoint> endpoints() {
        return FlowKt.callbackFlow((Function2)((Function2)new Function2<ProducerScope<? super ChromecastEndpoint>, Continuation<? super Unit>, Object>(this, null){
            private Object L$1;
            private Object L$2;
            private int label;
            private /* synthetic */ Object L$0;
            private /* synthetic */ MdnsCastDiscovery this$0;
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
                        Job worker2 = BuildersKt.launch$default((CoroutineScope)((CoroutineScope)$this$callbackFlow), (CoroutineContext)((CoroutineContext)Dispatchers.getIO()), null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this.this$0, ownedSocket, (ProducerScope<? super ChromecastEndpoint>)$this$callbackFlow, null){
                            private int label;
                            private /* synthetic */ Object L$0;
                            private /* synthetic */ MdnsCastDiscovery this$0;
                            private /* synthetic */ AtomicReference<DatagramSocket> $ownedSocket;
                            private /* synthetic */ ProducerScope<ChromecastEndpoint> $$this$callbackFlow;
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
                             */
                            public final Object invokeSuspend(Object $result) {
                                CoroutineScope coroutineScope = (CoroutineScope)this.L$0;
                                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                ResultKt.throwOnFailure((Object)$result);
                                try {
                                    void $this$launch;
                                    DatagramSocket socket = (DatagramSocket)MdnsCastDiscovery.access$getSocketFactory$p(this.this$0).invoke();
                                    this.$ownedSocket.set(socket);
                                    if (!CoroutineScopeKt.isActive((CoroutineScope)$this$launch)) {
                                        socket.close();
                                        Unit unit = Unit.INSTANCE;
                                        return unit;
                                    }
                                    Job sender2 = BuildersKt.launch$default((CoroutineScope)$this$launch, null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this.this$0, socket, null){
                                        private Object L$0;
                                        private Object L$1;
                                        private MdnsCastDiscovery L$2$5f790d9c;
                                        private int I$0;
                                        private int I$1;
                                        private int I$2;
                                        private int label;
                                        private /* synthetic */ MdnsCastDiscovery this$0;
                                        private /* synthetic */ DatagramSocket $socket;
                                        {
                                            void var3_3;
                                            void var2_2;
                                            void var1_1;
                                            this.this$0 = var1_1;
                                            this.$socket = var2_2;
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
                                                    query = com.darkdeveloper.kawaiianimes.data.cast.MdnsCastDiscovery$Companion.buildQuery("_googlecast._tcp.local");
                                                    var3_5 = MdnsCastDiscovery.access$getQueries$p(this.this$0);
                                                    var4_6 = this.$socket;
                                                    var5_7 = this.this$0;
                                                    var6_8 = 0;
lbl11:
                                                    // 2 sources

                                                    while (var6_8 < var3_5) {
                                                        it = var6_8;
                                                        var4_6.send(new DatagramPacket(query, query.length, MdnsCastDiscovery.access$getDestination$p(var5_7)));
                                                        this.L$0 = query;
                                                        this.L$1 = var4_6;
                                                        this.L$2$5f790d9c = var5_7;
                                                        this.I$0 = var3_5;
                                                        this.I$1 = var6_8;
                                                        this.I$2 = var1_2;
                                                        this.label = 1;
                                                        if (DelayKt.delay((long)MdnsCastDiscovery.access$getQueryIntervalMs$p(var5_7), (Continuation)this) == var7_3) {
                                                            return var7_3;
                                                        }
                                                        ** GOTO lbl33
                                                    }
                                                    break;
                                                }
                                                case 1: {
                                                    var6_8 = this.I$1;
                                                    var3_5 = this.I$0;
                                                    var5_7 = this.L$2$5f790d9c;
                                                    var4_6 = (DatagramSocket)this.L$1;
                                                    query = (byte[])this.L$0;
                                                    ResultKt.throwOnFailure((Object)var1_1);
lbl33:
                                                    // 2 sources

                                                    ++var6_8;
                                                    ** GOTO lbl11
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
                                        HashMap<String, ChromecastEndpoint> known = new HashMap<String, ChromecastEndpoint>();
                                        while (CoroutineScopeKt.isActive((CoroutineScope)$this$launch)) {
                                            void $this$forEach$iv;
                                            ProducerScope<ChromecastEndpoint> producerScope;
                                            Object packet22 = new DatagramPacket(new byte[9000], 9000);
                                            socket.receive((DatagramPacket)packet22);
                                            if (((DatagramPacket)packet22).getAddress().getHostAddress() == null) continue;
                                            try {
                                                String host;
                                                byte[] byArray = ((DatagramPacket)packet22).getData();
                                                Intrinsics.checkNotNullExpressionValue((Object)byArray, (String)"getData(...)");
                                                producerScope = Result.constructor-impl(com.darkdeveloper.kawaiianimes.data.cast.MdnsCastDiscovery$Companion.parseAll(byArray, ((DatagramPacket)packet22).getLength(), host));
                                            }
                                            catch (Throwable packet22) {
                                                producerScope = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)packet22));
                                            }
                                            packet22 = producerScope;
                                            producerScope = CollectionsKt.emptyList();
                                            packet22 = (List)(Result.isFailure-impl((Object)packet22) ? producerScope : packet22);
                                            packet22 = (Iterable)packet22;
                                            producerScope = this.$$this$callbackFlow;
                                            for (T t : $this$forEach$iv) {
                                                ChromecastEndpoint endpoint = (ChromecastEndpoint)t;
                                                if (Intrinsics.areEqual((Object)known.put(endpoint.getId(), endpoint), (Object)endpoint)) continue;
                                                producerScope.trySend-JP2dKIU((Object)endpoint);
                                            }
                                        }
                                    }
                                    catch (Throwable throwable) {
                                        void var3_6;
                                        Job.cancel$default((Job)var3_6, null, (int)1, null);
                                        throw throwable;
                                    }
                                    Job.cancel$default((Job)sender2, null, (int)1, null);
                                }
                                catch (Exception e) {
                                    if (CoroutineScopeKt.isActive((CoroutineScope)coroutineScope)) {
                                        void var1_2;
                                        this.$$this$callbackFlow.close((Throwable)var1_2);
                                    }
                                }
                                finally {
                                    DatagramSocket datagramSocket = this.$ownedSocket.getAndSet(null);
                                    if (datagramSocket != null) {
                                        datagramSocket.close();
                                    }
                                }
                                return Unit.INSTANCE;
                            }

                            /*
                             * WARNING - void declaration
                             */
                            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                                void var1_1;
                                endpoints.worker.1 var2_2;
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
                        if (ProduceKt.awaitClose((ProducerScope)$this$callbackFlow, () -> endpoints.1.invokeSuspend$lambda$0(ownedSocket, worker2), (Continuation)((Continuation)this)) != object) return Unit.INSTANCE;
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
                endpoints.1 var2_2;
                var2_2 = new /* invalid duplicate definition of identical inner class */;
                v0.L$0 = var1_1;
                return (Continuation)var2_2;
            }

            /*
             * WARNING - void declaration
             */
            private Object invoke(ProducerScope<? super ChromecastEndpoint> p1, Continuation<? super Unit> p2) {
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

    public MdnsCastDiscovery() {
        this(null, null, 0L, 0, 15);
    }

    private static final DatagramSocket _init_$lambda$0() {
        return new DatagramSocket(0);
    }

    public static final /* synthetic */ Function0 access$getSocketFactory$p(MdnsCastDiscovery $this) {
        return $this.socketFactory;
    }

    public static final /* synthetic */ int access$getQueries$p(MdnsCastDiscovery $this) {
        return $this.queries;
    }

    public static final /* synthetic */ InetSocketAddress access$getDestination$p(MdnsCastDiscovery $this) {
        return $this.destination;
    }

    public static final /* synthetic */ long access$getQueryIntervalMs$p(MdnsCastDiscovery $this) {
        return $this.queryIntervalMs;
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0005\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u0005J \u0010\u000e\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0010\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u0005J$\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00142\u0006\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u0005J\u0018\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\f2\u0006\u0010\u0017\u001a\u00020\u0007H\u0002J\u0018\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\f2\u0006\u0010\u0017\u001a\u00020\u0007H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0007X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0007X\u0082T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0019"}, d2={"Lcom/darkdeveloper/kawaiianimes/data/cast/MdnsCastDiscovery$Companion;", "", "<init>", "()V", "SERVICE", "", "TYPE_A", "", "TYPE_PTR", "TYPE_TXT", "TYPE_SRV", "buildQuery", "", "name", "parse", "Lcom/darkdeveloper/kawaiianimes/data/cast/ChromecastEndpoint;", "data", "length", "sourceHost", "parseAll", "", "packet", "skipName", "start", "readName", "KawaiiAnimesKMP:composeApp"})
    @SourceDebugExtension(value={"SMAP\nMdnsCastDiscovery.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MdnsCastDiscovery.kt\ncom/darkdeveloper/kawaiianimes/data/cast/MdnsCastDiscovery$Companion\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n1#1,194:1\n1550#2:195\n1639#2,5:196\n2199#2,2:201\n1745#2:218\n1820#2,2:219\n296#2,2:221\n1822#2:223\n1#3:203\n460#4,7:204\n460#4,7:211\n*S KotlinDebug\n*F\n+ 1 MdnsCastDiscovery.kt\ncom/darkdeveloper/kawaiianimes/data/cast/MdnsCastDiscovery$Companion\n*L\n77#1:195\n77#1:196,5\n80#1:201,2\n146#1:218\n146#1:219,2\n150#1:221,2\n146#1:223\n129#1:204,7\n138#1:211,7\n*E\n"})
    public static final class Companion {
        private Companion() {
        }

        /*
         * WARNING - void declaration
         */
        public static byte[] buildQuery(String name) {
            Object $this$forEach$iv;
            Object object2;
            void $this$flatMapTo$iv$iv;
            Intrinsics.checkNotNullParameter((Object)name, (String)"name");
            CharSequence charSequence = (CharSequence)name;
            char[] cArray = new char[1];
            name = cArray;
            cArray[0] = 46;
            name = StringsKt.split$default((CharSequence)charSequence, (char[])name, (boolean)false, (int)0, (int)6, null);
            Iterable iterable = name;
            Object destination$iv$iv = new ArrayList();
            for (Object object2 : $this$flatMapTo$iv$iv) {
                String it = (String)object2;
                Collection collection = CollectionsKt.listOf((Object)((byte)it.length()));
                byte[] byArray = it.getBytes(Charsets.UTF_8);
                Intrinsics.checkNotNullExpressionValue((Object)byArray, (String)"getBytes(...)");
                Iterable list$iv$iv = CollectionsKt.plus((Collection)collection, (Iterable)ArraysKt.toList((byte[])byArray));
                CollectionsKt.addAll((Collection)destination$iv$iv, (Iterable)list$iv$iv);
            }
            Object labels = CollectionsKt.plus((Collection)((List)destination$iv$iv), (Object)0);
            object2 = ByteBuffer.allocate(12 + labels.size() + 4);
            ByteBuffer $this$buildQuery_u24lambda_u241 = object2;
            ((ByteBuffer)object2).putShort((short)0);
            $this$buildQuery_u24lambda_u241.putShort((short)0);
            $this$buildQuery_u24lambda_u241.putShort((short)1);
            $this$buildQuery_u24lambda_u241.putShort((short)0);
            $this$buildQuery_u24lambda_u241.putShort((short)0);
            $this$buildQuery_u24lambda_u241.putShort((short)0);
            labels = (Iterable)labels;
            Intrinsics.checkNotNull((Object)$this$buildQuery_u24lambda_u241);
            ByteBuffer byteBuffer = $this$buildQuery_u24lambda_u241;
            Iterator iterator = $this$forEach$iv.iterator();
            while (iterator.hasNext()) {
                void var0_1;
                $this$forEach$iv = iterator.next();
                byte p0 = ((Number)$this$forEach$iv).byteValue();
                byteBuffer.put((byte)var0_1);
            }
            $this$buildQuery_u24lambda_u241.putShort((short)12);
            ((ByteBuffer)((Object)iterable)).putShort((short)-32767);
            byte[] byArray = ((ByteBuffer)object2).array();
            Intrinsics.checkNotNullExpressionValue((Object)byArray, (String)"array(...)");
            return byArray;
        }

        /*
         * WARNING - void declaration
         */
        private ChromecastEndpoint parse(byte[] data, int length, String sourceHost) {
            void var3_3;
            void var2_2;
            void var1_1;
            Intrinsics.checkNotNullParameter((Object)data, (String)"data");
            Intrinsics.checkNotNullParameter((Object)sourceHost, (String)"sourceHost");
            return (ChromecastEndpoint)CollectionsKt.firstOrNull(com.darkdeveloper.kawaiianimes.data.cast.MdnsCastDiscovery$Companion.parseAll((byte[])var1_1, (int)var2_2, (String)var3_3));
        }

        /*
         * WARNING - void declaration
         */
        public static List<ChromecastEndpoint> parseAll(byte[] packet, int length, String sourceHost) {
            Object $this$mapTo$iv$iv;
            Object object;
            Object object2;
            Intrinsics.checkNotNullParameter((Object)packet, (String)"packet");
            Intrinsics.checkNotNullParameter((Object)sourceHost, (String)"sourceHost");
            if (length < 12 || length > packet.length) {
                return CollectionsKt.emptyList();
            }
            byte[] byArray = Arrays.copyOf(packet, length);
            Intrinsics.checkNotNullExpressionValue((Object)byArray, (String)"copyOf(...)");
            Object data = byArray;
            ByteBuffer buffer = ByteBuffer.wrap(byArray);
            int questions = buffer.getShort(4) & 0xFFFF;
            Iterable iterable = (Iterable)RangesKt.step((IntProgression)((IntProgression)new IntRange(6, 10)), (int)2);
            int n = 0;
            Iterator iterator = iterable.iterator();
            while (iterator.hasNext()) {
                void it;
                int n2;
                int n3 = n2 = ((IntIterator)iterator).nextInt();
                int n4 = n;
                int n5 = buffer.getShort((int)it) & 0xFFFF;
                n = n4 + n5;
            }
            int records = n;
            if (!(questions <= 128 && records <= 512)) {
                String string2 = "Failed requirement.";
                throw new IllegalArgumentException(string2.toString());
            }
            int offset = 12;
            for (n = 0; n < questions; ++n) {
                offset = com.darkdeveloper.kawaiianimes.data.cast.MdnsCastDiscovery$Companion.skipName((byte[])data, offset) + 4;
            }
            LinkedHashSet instances = new LinkedHashSet();
            Map displayNames = new LinkedHashMap();
            Map text = new LinkedHashMap();
            Map targets = new LinkedHashMap();
            Map addresses = new LinkedHashMap();
            for (int i = 0; i < records; ++i) {
                String name;
                int nameEnd = com.darkdeveloper.kawaiianimes.data.cast.MdnsCastDiscovery$Companion.skipName((byte[])data, offset);
                String rawName = com.darkdeveloper.kawaiianimes.data.cast.MdnsCastDiscovery$Companion.readName((byte[])data, offset);
                Intrinsics.checkNotNullExpressionValue((Object)rawName.toLowerCase(Locale.ROOT), (String)"toLowerCase(...)");
                int type = buffer.getShort(nameEnd) & 0xFFFF;
                int size = buffer.getShort(nameEnd + 8) & 0xFFFF;
                int start2 = nameEnd + 10;
                if (!(start2 + size <= length)) {
                    rawName = "Failed requirement.";
                    throw new IllegalArgumentException(rawName.toString());
                }
                if (StringsKt.endsWith$default((String)name, (String)"._googlecast._tcp.local", (boolean)false, (int)2, null)) {
                    ((Collection)instances).add(name);
                    displayNames.put(name, StringsKt.dropLast((String)rawName, (int)23));
                }
                switch (type) {
                    case 12: {
                        String key2;
                        if (!Intrinsics.areEqual((Object)name, (Object)"_googlecast._tcp.local")) break;
                        String value = com.darkdeveloper.kawaiianimes.data.cast.MdnsCastDiscovery$Companion.readName((byte[])data, start2);
                        Intrinsics.checkNotNullExpressionValue((Object)value.toLowerCase(Locale.ROOT), (String)"toLowerCase(...)");
                        if (!StringsKt.endsWith$default((String)key2, (String)"._googlecast._tcp.local", (boolean)false, (int)2, null)) break;
                        ((Collection)instances).add(key2);
                        displayNames.put(key2, StringsKt.dropLast((String)value, (int)23));
                        break;
                    }
                    case 33: {
                        int port;
                        if (!StringsKt.endsWith$default((String)name, (String)"._googlecast._tcp.local", (boolean)false, (int)2, null) || size < 7 || (port = buffer.getShort(start2 + 4) & 0xFFFF) <= 0) break;
                        Integer n6 = port;
                        String string3 = com.darkdeveloper.kawaiianimes.data.cast.MdnsCastDiscovery$Companion.readName((byte[])data, start2 + 6).toLowerCase(Locale.ROOT);
                        Intrinsics.checkNotNullExpressionValue((Object)string3, (String)"toLowerCase(...)");
                        targets.put(name, TuplesKt.to((Object)n6, (Object)string3));
                        break;
                    }
                    case 1: 
                    case 28: {
                        Object object3;
                        void $this$getOrPut$iv;
                        void key2;
                        if ((key2 != true || size != 4) && (key2 != 28 || size != 16)) break;
                        int n7 = start2;
                        InetAddress address = InetAddress.getByAddress(ArraysKt.copyOfRange((byte[])data, (int)n7, (int)(n7 + size)));
                        if (address.isLinkLocalAddress() && size != 4) break;
                        Map key2 = addresses;
                        String key$iv = name;
                        Object value$iv = $this$getOrPut$iv.get(key$iv);
                        if (value$iv == null) {
                            List answer$iv = new ArrayList();
                            $this$getOrPut$iv.put(key$iv, answer$iv);
                            object3 = answer$iv;
                        } else {
                            object3 = value$iv;
                        }
                        List list = (List)object3;
                        String string4 = address.getHostAddress();
                        Intrinsics.checkNotNullExpressionValue((Object)string4, (String)"getHostAddress(...)");
                        list.add(string4);
                        break;
                    }
                    case 16: {
                        int entry;
                        if (!StringsKt.endsWith$default((String)name, (String)"._googlecast._tcp.local", (boolean)false, (int)2, null)) break;
                        for (int cursor = start2; cursor < start2 + size; cursor += entry + 1) {
                            Object object4;
                            void $this$getOrPut$iv;
                            entry = data[cursor] & 0xFF;
                            if (!(cursor + 1 + entry <= start2 + size)) {
                                object2 = "Failed requirement.";
                                throw new IllegalArgumentException(object2.toString());
                            }
                            String value = new String((byte[])data, cursor + 1, entry, Charsets.UTF_8);
                            if (!StringsKt.contains$default((CharSequence)value, (char)'=', (boolean)false, (int)2, null)) continue;
                            object2 = text;
                            String key$iv = name;
                            Object value$iv = $this$getOrPut$iv.get(key$iv);
                            if (value$iv == null) {
                                Map answer$iv = new LinkedHashMap();
                                $this$getOrPut$iv.put(key$iv, answer$iv);
                                object4 = answer$iv;
                            } else {
                                object4 = value$iv;
                            }
                            object2 = (Map)object4;
                            String string5 = StringsKt.substringBefore$default((String)value, (char)'=', null, (int)2, null);
                            object = StringsKt.substringAfter$default((String)value, (char)'=', null, (int)2, null);
                            object2.put(string5, object);
                        }
                        break;
                    }
                }
                int cursor = start2 + size;
            }
            Iterable $this$map$iv = instances;
            data = $this$map$iv;
            Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
            Iterator iterator2 = $this$mapTo$iv$iv.iterator();
            while (iterator2.hasNext()) {
                Object object5;
                String string6;
                String string7;
                Object object6;
                Object v11;
                List choices;
                Pair target;
                Map values;
                void instance;
                Collection collection;
                block26: {
                    Object item$iv$iv = iterator2.next();
                    String size = (String)item$iv$iv;
                    collection = destination$iv$iv;
                    Map map2 = (Map)text.get(instance);
                    if (map2 == null) {
                        map2 = MapsKt.emptyMap();
                    }
                    values = map2;
                    Pair pair = target = (Pair)targets.get(instance);
                    List list = (List)addresses.get(pair != null ? (String)pair.getSecond() : null);
                    if (list == null) {
                        list = CollectionsKt.emptyList();
                    }
                    choices = list;
                    object2 = list;
                    object = object2.iterator();
                    while (object.hasNext()) {
                        Object element$iv = object.next();
                        String string8 = (String)element$iv;
                        if (!(StringsKt.contains$default((CharSequence)string8, (char)':', (boolean)false, (int)2, null) == StringsKt.contains$default((CharSequence)sourceHost, (char)':', (boolean)false, (int)2, null))) continue;
                        v11 = element$iv;
                        break block26;
                    }
                    v11 = null;
                }
                if ((object6 = (String)v11) == null && (object6 = (String)CollectionsKt.firstOrNull((List)choices)) == null) {
                    Object host;
                    object6 = host = sourceHost;
                }
                if ((string7 = (String)values.get("id")) == null) {
                    string7 = StringsKt.removeSuffix((String)instance, (CharSequence)"._googlecast._tcp.local");
                }
                if ((string6 = (String)values.get("fn")) == null && (string6 = (String)displayNames.get(instance)) == null) {
                    string6 = StringsKt.removeSuffix((String)instance, (CharSequence)"._googlecast._tcp.local");
                }
                Pair pair = target;
                collection.add(new ChromecastEndpoint(string7, string6, (String)values.get("md"), (String)object5, pair != null ? ((Number)pair.getFirst()).intValue() : 8009));
            }
            return (List)destination$iv$iv;
        }

        /*
         * WARNING - void declaration
         */
        private static int skipName(byte[] data, int start2) {
            int offset = start2;
            int length;
            while ((length = data[offset] & 0xFF) != 0) {
                void var2_2;
                if ((length & 0xC0) == 192) {
                    return offset + 2;
                }
                offset += var2_2 + true;
            }
            return offset + 1;
        }

        /*
         * WARNING - void declaration
         */
        private static String readName(byte[] data, int start2) {
            void var2_2;
            int offset;
            int length;
            ArrayList labels = new ArrayList();
            int hops = 0;
            while (hops < 32 && (length = data[offset] & 0xFF) != 0) {
                if ((length & 0xC0) == 192) {
                    offset = (length & 0x3F) << 8 | data[offset + true] & 0xFF;
                    ++hops;
                    continue;
                }
                ((Collection)labels).add(new String(data, (int)(offset + true), length, Charsets.UTF_8));
                offset += length + 1;
            }
            return CollectionsKt.joinToString$default((Iterable)((Iterable)var2_2), (CharSequence)".", null, null, (int)0, null, null, (int)62, null);
        }

        public /* synthetic */ Companion(byte by) {
            this();
        }
    }
}

