package com.darkdeveloper.kawaiianimes.data.cast;

import androidx.compose.runtime.internal.StabilityInferred;
import java.net.DatagramSocket;
import java.net.InetSocketAddress;
import java.net.URI;
import java.util.Iterator;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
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

/* JADX INFO: compiled from: SsdpDiscovery.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/cast/SsdpDiscovery.class */
@StabilityInferred(parameters = 0)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000eB5\u0012\u0012\u0010\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0003\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fR\u001a\u0010\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000Ê\u0001\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\u0003\u0010\u0000¨\u0006\u000f"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/data/cast/SsdpDiscovery;", "", "acquireMulticast", "Lkotlin/Function0;", "", "socketFactory", "Ljava/net/DatagramSocket;", "destination", "Ljava/net/InetSocketAddress;", "<init>", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Ljava/net/InetSocketAddress;)V", "locations", "Lkotlinx/coroutines/flow/Flow;", "", "Companion", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final class SsdpDiscovery {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(0);
    private final Function0<Function0<Unit>> acquireMulticast;
    private final Function0<DatagramSocket> socketFactory;
    private final InetSocketAddress destination;

    @JvmField
    private static int $stable;

    /* JADX WARN: Multi-variable type inference failed */
    private SsdpDiscovery(Function0<? extends Function0<Unit>> function0, Function0<? extends DatagramSocket> function1, InetSocketAddress destination) {
        Intrinsics.checkNotNullParameter(function0, "acquireMulticast");
        Intrinsics.checkNotNullParameter(function1, "socketFactory");
        Intrinsics.checkNotNullParameter(destination, "destination");
        this.acquireMulticast = function0;
        this.socketFactory = function1;
        this.destination = destination;
    }

    public /* synthetic */ SsdpDiscovery(Function0 function0, Function0 function1, InetSocketAddress inetSocketAddress, int i) {
        this(function0, (i & 2) != 0 ? SsdpDiscovery::_init_$lambda$0 : function1, (i & 4) != 0 ? new InetSocketAddress("239.255.255.250", 1900) : inetSocketAddress);
    }

    private static final DatagramSocket _init_$lambda$0() {
        return new DatagramSocket(0);
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.cast.SsdpDiscovery$locations$1, reason: invalid class name */
    /* JADX INFO: compiled from: SsdpDiscovery.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/cast/SsdpDiscovery$locations$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/channels/ProducerScope;", ""})
    @DebugMetadata(f = "SsdpDiscovery.kt", l = {55}, nl = {59}, i = {0, 0, 0}, s = {"L$0", "L$1", "L$2"}, n = {"$this$callbackFlow", "ownedSocket", "worker"}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.data.cast.SsdpDiscovery$locations$1", v = 2)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<ProducerScope<? super String>, Continuation<? super Unit>, Object> {
        private Object L$1;
        private Object L$2;
        private int label;
        private /* synthetic */ Object L$0;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            Continuation<Unit> anonymousClass1 = SsdpDiscovery.this.new AnonymousClass1(continuation);
            anonymousClass1.L$0 = value;
            return anonymousClass1;
        }

        private Object invoke(ProducerScope<? super String> producerScope, Continuation<? super Unit> continuation) {
            return create(producerScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object $result) {
            CoroutineScope coroutineScope = (ProducerScope) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    AtomicReference ownedSocket = new AtomicReference();
                    Job worker = BuildersKt.launch$default(coroutineScope, Dispatchers.getIO(), (CoroutineStart) null, new SsdpDiscovery$locations$1$worker$1(SsdpDiscovery.this, ownedSocket, coroutineScope, null), 2, (Object) null);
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

    public final Flow<String> locations() {
        return FlowKt.callbackFlow(new AnonymousClass1(null));
    }

    /* JADX INFO: compiled from: SsdpDiscovery.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/cast/SsdpDiscovery$Companion.class */
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0005H\u0000¢\u0006\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/data/cast/SsdpDiscovery$Companion;", "", "<init>", "()V", "parseLocation", "", "message", "parseLocation$KawaiiAnimesKMP_composeApp", "KawaiiAnimesKMP:composeApp"})
    @SourceDebugExtension({"SMAP\nSsdpDiscovery.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SsdpDiscovery.kt\ncom/darkdeveloper/kawaiianimes/data/cast/SsdpDiscovery$Companion\n+ 2 _Sequences.kt\nkotlin/sequences/SequencesKt___SequencesKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,72:1\n184#2,2:73\n1#3:75\n*S KotlinDebug\n*F\n+ 1 SsdpDiscovery.kt\ncom/darkdeveloper/kawaiianimes/data/cast/SsdpDiscovery$Companion\n*L\n65#1:73,2\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(byte b) {
            this();
        }

        private Companion() {
        }

        /* JADX WARN: Code duplicated, block: B:53:0x0132  */
        public final String parseLocation$KawaiiAnimesKMP_composeApp(String message) {
            Object obj;
            String strSubstringAfter$default;
            String location;
            Object obj2;
            String lowerCase;
            boolean z;
            Intrinsics.checkNotNullParameter(message, "message");
            Sequence lines = StringsKt.lineSequence(message);
            String str = (String) SequencesKt.firstOrNull(lines);
            if (str == null) {
                str = "";
            }
            if (!StringsKt.startsWith(str, "HTTP/1.1 200", true)) {
                return null;
            }
            Iterator it = SequencesKt.drop(lines, 1).iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                }
                Object element$iv = it.next();
                if (StringsKt.equals(StringsKt.trim(StringsKt.substringBefore$default((String) element$iv, ':', (String) null, 2, (Object) null)).toString(), "location", true)) {
                    obj = element$iv;
                    break;
                }
            }
            String str2 = (String) obj;
            if (str2 == null || (strSubstringAfter$default = StringsKt.substringAfter$default(str2, ':', (String) null, 2, (Object) null)) == null || (location = StringsKt.trim(strSubstringAfter$default).toString()) == null) {
                return null;
            }
            try {
                Result.Companion companion = Result.Companion;
                Companion companion2 = this;
                obj2 = Result.constructor-impl(new URI(location));
            } catch (Throwable th) {
                Result.Companion companion3 = Result.Companion;
                obj2 = Result.constructor-impl(ResultKt.createFailure(th));
            }
            Object obj3 = obj2;
            URI uri = (URI) (Result.isFailure-impl(obj3) ? null : obj3);
            if (uri == null) {
                return null;
            }
            Set of = SetsKt.setOf(new String[]{"http", "https"});
            String scheme = uri.getScheme();
            if (scheme != null) {
                lowerCase = scheme.toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            } else {
                lowerCase = null;
            }
            if (CollectionsKt.contains(of, lowerCase)) {
                String host = uri.getHost();
                if ((host == null || StringsKt.isBlank(host)) || uri.getUserInfo() != null) {
                    z = false;
                } else {
                    z = true;
                }
            } else {
                z = false;
            }
            if (z) {
                return location;
            }
            return null;
        }
    }
}
