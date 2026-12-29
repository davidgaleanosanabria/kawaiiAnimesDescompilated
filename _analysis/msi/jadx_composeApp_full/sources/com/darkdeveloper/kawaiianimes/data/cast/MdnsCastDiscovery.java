package com.darkdeveloper.kawaiianimes.data.cast;

import androidx.compose.runtime.internal.StabilityInferred;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.UnknownHostException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ProducerScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: compiled from: MdnsCastDiscovery.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/cast/MdnsCastDiscovery.class */
@StabilityInferred(parameters = 0)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B5\u0012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eR\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000Ê\u0001\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\u0003\u0010\u0000¨\u0006\u0011"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/data/cast/MdnsCastDiscovery;", "", "socketFactory", "Lkotlin/Function0;", "Ljava/net/DatagramSocket;", "destination", "Ljava/net/InetSocketAddress;", "queryIntervalMs", "", "queries", "", "<init>", "(Lkotlin/jvm/functions/Function0;Ljava/net/InetSocketAddress;JI)V", "endpoints", "Lkotlinx/coroutines/flow/Flow;", "Lcom/darkdeveloper/kawaiianimes/data/cast/ChromecastEndpoint;", "Companion", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final class MdnsCastDiscovery {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(0);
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

    public MdnsCastDiscovery() {
        this(null, null, 0L, 0, 15);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private MdnsCastDiscovery(Function0<? extends DatagramSocket> function0, InetSocketAddress destination, long queryIntervalMs, int queries) {
        Intrinsics.checkNotNullParameter(function0, "socketFactory");
        Intrinsics.checkNotNullParameter(destination, "destination");
        this.socketFactory = function0;
        this.destination = destination;
        this.queryIntervalMs = queryIntervalMs;
        this.queries = queries;
    }

    public /* synthetic */ MdnsCastDiscovery(Function0 function0, InetSocketAddress inetSocketAddress, long j, int i, int i2) {
        this((i2 & 1) != 0 ? MdnsCastDiscovery::_init_$lambda$0 : function0, (i2 & 2) != 0 ? new InetSocketAddress("224.0.0.251", 5353) : inetSocketAddress, (i2 & 4) != 0 ? 2000L : j, (i2 & 8) != 0 ? 4 : i);
    }

    private static final DatagramSocket _init_$lambda$0() {
        return new DatagramSocket(0);
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.cast.MdnsCastDiscovery$endpoints$1, reason: invalid class name */
    /* JADX INFO: compiled from: MdnsCastDiscovery.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/cast/MdnsCastDiscovery$endpoints$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/channels/ProducerScope;", "Lcom/darkdeveloper/kawaiianimes/data/cast/ChromecastEndpoint;"})
    @DebugMetadata(f = "MdnsCastDiscovery.kt", l = {63}, nl = {67}, i = {0, 0, 0}, s = {"L$0", "L$1", "L$2"}, n = {"$this$callbackFlow", "ownedSocket", "worker"}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.data.cast.MdnsCastDiscovery$endpoints$1", v = 2)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<ProducerScope<? super ChromecastEndpoint>, Continuation<? super Unit>, Object> {
        private Object L$1;
        private Object L$2;
        private int label;
        private /* synthetic */ Object L$0;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            Continuation<Unit> anonymousClass1 = MdnsCastDiscovery.this.new AnonymousClass1(continuation);
            anonymousClass1.L$0 = value;
            return anonymousClass1;
        }

        private Object invoke(ProducerScope<? super ChromecastEndpoint> producerScope, Continuation<? super Unit> continuation) {
            return create(producerScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object $result) {
            CoroutineScope coroutineScope = (ProducerScope) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    AtomicReference ownedSocket = new AtomicReference();
                    Job worker = BuildersKt.launch$default(coroutineScope, Dispatchers.getIO(), (CoroutineStart) null, new MdnsCastDiscovery$endpoints$1$worker$1(MdnsCastDiscovery.this, ownedSocket, coroutineScope, null), 2, (Object) null);
                    this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                    this.L$1 = SpillingKt.nullOutSpilledVariable(ownedSocket);
                    this.L$2 = SpillingKt.nullOutSpilledVariable(worker);
                    this.label = 1;
                    if (ProduceKt.awaitClose(coroutineScope, () -> {
                        return invokeSuspend$lambda$0(r1, r2);
                    }, (Continuation) this) == coroutine_suspended) {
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

        private static final Unit invokeSuspend$lambda$0(AtomicReference $ownedSocket, Job $worker) {
            DatagramSocket datagramSocket = (DatagramSocket) $ownedSocket.getAndSet(null);
            if (datagramSocket != null) {
                datagramSocket.close();
            }
            Job.cancel$default($worker, (CancellationException) null, 1, (Object) null);
            return Unit.INSTANCE;
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            return create((ProducerScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
        }
    }

    public final Flow<ChromecastEndpoint> endpoints() {
        return FlowKt.callbackFlow(new AnonymousClass1(null));
    }

    /* JADX INFO: compiled from: MdnsCastDiscovery.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/cast/MdnsCastDiscovery$Companion.class */
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0005\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u0005J \u0010\u000e\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0010\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u0005J$\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00142\u0006\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u0005J\u0018\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\f2\u0006\u0010\u0017\u001a\u00020\u0007H\u0002J\u0018\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\f2\u0006\u0010\u0017\u001a\u00020\u0007H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/data/cast/MdnsCastDiscovery$Companion;", "", "<init>", "()V", "SERVICE", "", "TYPE_A", "", "TYPE_PTR", "TYPE_TXT", "TYPE_SRV", "buildQuery", "", "name", "parse", "Lcom/darkdeveloper/kawaiianimes/data/cast/ChromecastEndpoint;", "data", "length", "sourceHost", "parseAll", "", "packet", "skipName", "start", "readName", "KawaiiAnimesKMP:composeApp"})
    @SourceDebugExtension({"SMAP\nMdnsCastDiscovery.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MdnsCastDiscovery.kt\ncom/darkdeveloper/kawaiianimes/data/cast/MdnsCastDiscovery$Companion\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n1#1,194:1\n1550#2:195\n1639#2,5:196\n2199#2,2:201\n1745#2:218\n1820#2,2:219\n296#2,2:221\n1822#2:223\n1#3:203\n460#4,7:204\n460#4,7:211\n*S KotlinDebug\n*F\n+ 1 MdnsCastDiscovery.kt\ncom/darkdeveloper/kawaiianimes/data/cast/MdnsCastDiscovery$Companion\n*L\n77#1:195\n77#1:196,5\n80#1:201,2\n146#1:218\n146#1:219,2\n150#1:221,2\n146#1:223\n129#1:204,7\n138#1:211,7\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(byte b) {
            this();
        }

        private Companion() {
        }

        public static byte[] buildQuery(String name) {
            Intrinsics.checkNotNullParameter(name, "name");
            Iterable<String> $this$flatMapTo$iv$iv = StringsKt.split$default(name, new char[]{'.'}, false, 0, 6, (Object) null);
            Collection destination$iv$iv = new ArrayList();
            for (String it : $this$flatMapTo$iv$iv) {
                List listListOf = CollectionsKt.listOf(Byte.valueOf((byte) it.length()));
                byte[] bytes = it.getBytes(Charsets.UTF_8);
                Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                Iterable list$iv$iv = CollectionsKt.plus(listListOf, ArraysKt.toList(bytes));
                CollectionsKt.addAll(destination$iv$iv, list$iv$iv);
            }
            List labels = CollectionsKt.plus((List) destination$iv$iv, (byte) 0);
            ByteBuffer $this$buildQuery_u24lambda_u241 = ByteBuffer.allocate(12 + labels.size() + 4);
            $this$buildQuery_u24lambda_u241.putShort((short) 0);
            $this$buildQuery_u24lambda_u241.putShort((short) 0);
            $this$buildQuery_u24lambda_u241.putShort((short) 1);
            $this$buildQuery_u24lambda_u241.putShort((short) 0);
            $this$buildQuery_u24lambda_u241.putShort((short) 0);
            $this$buildQuery_u24lambda_u241.putShort((short) 0);
            List $this$forEach$iv = labels;
            Intrinsics.checkNotNull($this$buildQuery_u24lambda_u241);
            Iterator it2 = $this$forEach$iv.iterator();
            while (it2.hasNext()) {
                byte p0 = ((Number) it2.next()).byteValue();
                $this$buildQuery_u24lambda_u241.put(p0);
            }
            $this$buildQuery_u24lambda_u241.putShort((short) 12);
            $this$buildQuery_u24lambda_u241.putShort((short) -32767);
            byte[] bArrArray = $this$buildQuery_u24lambda_u241.array();
            Intrinsics.checkNotNullExpressionValue(bArrArray, "array(...)");
            return bArrArray;
        }

        private ChromecastEndpoint parse(byte[] data, int length, String sourceHost) {
            Intrinsics.checkNotNullParameter(data, "data");
            Intrinsics.checkNotNullParameter(sourceHost, "sourceHost");
            return (ChromecastEndpoint) CollectionsKt.firstOrNull(parseAll(data, length, sourceHost));
        }

        public static List<ChromecastEndpoint> parseAll(byte[] packet, int length, String sourceHost) throws UnknownHostException {
            Object obj;
            Object obj2;
            Object obj3;
            int port;
            Intrinsics.checkNotNullParameter(packet, "packet");
            Intrinsics.checkNotNullParameter(sourceHost, "sourceHost");
            if (length < 12 || length > packet.length) {
                return CollectionsKt.emptyList();
            }
            byte[] data = Arrays.copyOf(packet, length);
            Intrinsics.checkNotNullExpressionValue(data, "copyOf(...)");
            ByteBuffer buffer = ByteBuffer.wrap(data);
            int questions = buffer.getShort(4) & 65535;
            int i = 0;
            IntIterator it = RangesKt.step(new IntRange(6, 10), 2).iterator();
            while (it.hasNext()) {
                int it2 = it.nextInt();
                i += buffer.getShort(it2) & 65535;
            }
            int records = i;
            if (!(questions <= 128 && records <= 512)) {
                throw new IllegalArgumentException("Failed requirement.".toString());
            }
            int offset = 12;
            for (int i2 = 0; i2 < questions; i2++) {
                Companion companion = MdnsCastDiscovery.INSTANCE;
                offset = skipName(data, offset) + 4;
            }
            Iterable instances = new LinkedHashSet();
            Map displayNames = new LinkedHashMap();
            Map text = new LinkedHashMap();
            Map targets = new LinkedHashMap();
            Map addresses = new LinkedHashMap();
            for (int i3 = 0; i3 < records; i3++) {
                Companion companion2 = MdnsCastDiscovery.INSTANCE;
                int nameEnd = skipName(data, offset);
                Companion companion3 = MdnsCastDiscovery.INSTANCE;
                String rawName = readName(data, offset);
                String name = rawName.toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(name, "toLowerCase(...)");
                int type = buffer.getShort(nameEnd) & 65535;
                int size = buffer.getShort(nameEnd + 8) & 65535;
                int start = nameEnd + 10;
                if (!(start + size <= length)) {
                    throw new IllegalArgumentException("Failed requirement.".toString());
                }
                if (StringsKt.endsWith$default(name, "._googlecast._tcp.local", false, 2, (Object) null)) {
                    ((Collection) instances).add(name);
                    displayNames.put(name, StringsKt.dropLast(rawName, 23));
                }
                switch (type) {
                    case 1:
                    case 28:
                        if ((type == 1 && size == 4) || (type == 28 && size == MdnsCastDiscovery.TYPE_TXT)) {
                            InetAddress address = InetAddress.getByAddress(ArraysKt.copyOfRange(data, start, start + size));
                            if (!address.isLinkLocalAddress() || size == 4) {
                                Object value$iv = addresses.get(name);
                                if (value$iv == null) {
                                    ArrayList arrayList = new ArrayList();
                                    addresses.put(name, arrayList);
                                    obj3 = arrayList;
                                } else {
                                    obj3 = value$iv;
                                }
                                String hostAddress = address.getHostAddress();
                                Intrinsics.checkNotNullExpressionValue(hostAddress, "getHostAddress(...)");
                                ((List) obj3).add(hostAddress);
                            }
                        }
                        break;
                    case 12:
                        if (Intrinsics.areEqual(name, "_googlecast._tcp.local")) {
                            Companion companion4 = MdnsCastDiscovery.INSTANCE;
                            String value = readName(data, start);
                            String key = value.toLowerCase(Locale.ROOT);
                            Intrinsics.checkNotNullExpressionValue(key, "toLowerCase(...)");
                            if (StringsKt.endsWith$default(key, "._googlecast._tcp.local", false, 2, (Object) null)) {
                                ((Collection) instances).add(key);
                                displayNames.put(key, StringsKt.dropLast(value, 23));
                            }
                        }
                        break;
                    case MdnsCastDiscovery.TYPE_TXT /* 16 */:
                        if (!StringsKt.endsWith$default(name, "._googlecast._tcp.local", false, 2, (Object) null)) {
                            continue;
                        } else {
                            int i4 = start;
                            while (true) {
                                int cursor = i4;
                                if (cursor >= start + size) {
                                }
                                int entry = data[cursor] & 255;
                                if (!((cursor + 1) + entry <= start + size)) {
                                    throw new IllegalArgumentException("Failed requirement.".toString());
                                }
                                String value2 = new String(data, cursor + 1, entry, Charsets.UTF_8);
                                if (StringsKt.contains$default(value2, '=', false, 2, (Object) null)) {
                                    Object value$iv2 = text.get(name);
                                    if (value$iv2 == null) {
                                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                                        text.put(name, linkedHashMap);
                                        obj2 = linkedHashMap;
                                    } else {
                                        obj2 = value$iv2;
                                    }
                                    ((Map) obj2).put(StringsKt.substringBefore$default(value2, '=', (String) null, 2, (Object) null), StringsKt.substringAfter$default(value2, '=', (String) null, 2, (Object) null));
                                }
                                i4 = cursor + entry + 1;
                            }
                        }
                        break;
                    case MdnsCastDiscovery.TYPE_SRV /* 33 */:
                        if (StringsKt.endsWith$default(name, "._googlecast._tcp.local", false, 2, (Object) null) && size >= 7 && (port = buffer.getShort(start + 4) & 65535) > 0) {
                            Integer numValueOf = Integer.valueOf(port);
                            Companion companion5 = MdnsCastDiscovery.INSTANCE;
                            String lowerCase = readName(data, start + 6).toLowerCase(Locale.ROOT);
                            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                            targets.put(name, TuplesKt.to(numValueOf, lowerCase));
                        }
                        break;
                }
                offset = start + size;
            }
            Iterable $this$map$iv = instances;
            Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
            for (Object item$iv$iv : $this$map$iv) {
                String instance = (String) item$iv$iv;
                Map mapEmptyMap = (Map) text.get(instance);
                if (mapEmptyMap == null) {
                    mapEmptyMap = MapsKt.emptyMap();
                }
                Map values = mapEmptyMap;
                Pair target = (Pair) targets.get(instance);
                List listEmptyList = (List) addresses.get(target != null ? (String) target.getSecond() : null);
                if (listEmptyList == null) {
                    listEmptyList = CollectionsKt.emptyList();
                }
                List choices = listEmptyList;
                Iterator it3 = listEmptyList.iterator();
                while (true) {
                    if (it3.hasNext()) {
                        Object element$iv = it3.next();
                        if (StringsKt.contains$default((String) element$iv, ':', false, 2, (Object) null) == StringsKt.contains$default(sourceHost, ':', false, 2, (Object) null)) {
                            obj = element$iv;
                        }
                    } else {
                        obj = null;
                    }
                }
                String str = (String) obj;
                if (str == null) {
                    str = (String) CollectionsKt.firstOrNull(choices);
                    if (str == null) {
                        str = sourceHost;
                    }
                }
                String host = str;
                String strRemoveSuffix = (String) values.get("id");
                if (strRemoveSuffix == null) {
                    strRemoveSuffix = StringsKt.removeSuffix(instance, "._googlecast._tcp.local");
                }
                String strRemoveSuffix2 = (String) values.get("fn");
                if (strRemoveSuffix2 == null) {
                    strRemoveSuffix2 = (String) displayNames.get(instance);
                    if (strRemoveSuffix2 == null) {
                        strRemoveSuffix2 = StringsKt.removeSuffix(instance, "._googlecast._tcp.local");
                    }
                }
                destination$iv$iv.add(new ChromecastEndpoint(strRemoveSuffix, strRemoveSuffix2, (String) values.get("md"), host, target != null ? ((Number) target.getFirst()).intValue() : 8009));
            }
            return (List) destination$iv$iv;
        }

        private static int skipName(byte[] data, int start) {
            int i = start;
            while (true) {
                int offset = i;
                int length = data[offset] & 255;
                if (length == 0) {
                    return offset + 1;
                }
                if ((length & 192) == 192) {
                    return offset + 2;
                }
                i = offset + length + 1;
            }
        }

        private static String readName(byte[] data, int start) {
            int length;
            ArrayList labels = new ArrayList();
            int offset = start;
            int hops = 0;
            while (hops < 32 && (length = data[offset] & 255) != 0) {
                if ((length & 192) != 192) {
                    labels.add(new String(data, offset + 1, length, Charsets.UTF_8));
                    offset += length + 1;
                } else {
                    offset = ((length & 63) << 8) | (data[offset + 1] & 255);
                    hops++;
                }
            }
            return CollectionsKt.joinToString$default(labels, ".", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
        }
    }
}
