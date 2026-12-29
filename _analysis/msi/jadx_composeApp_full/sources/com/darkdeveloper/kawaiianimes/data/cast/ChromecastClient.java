package com.darkdeveloper.kawaiianimes.data.cast;

import androidx.compose.runtime.internal.StabilityInferred;
import co.touchlab.kermit.BaseLogger;
import co.touchlab.kermit.Logger;
import co.touchlab.kermit.Severity;
import java.io.BufferedInputStream;
import java.io.InputStream;
import java.net.Socket;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CompletableDeferredKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.TimeoutCancellationException;
import kotlinx.coroutines.TimeoutKt;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelIterator;
import kotlinx.coroutines.channels.ChannelKt;
import kotlinx.coroutines.channels.ChannelResult;
import kotlinx.coroutines.channels.SendChannel;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;
import kotlinx.serialization.json.JsonPrimitive;

/* JADX INFO: compiled from: ChromecastClient.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/cast/ChromecastClient.class */
@StabilityInferred(parameters = 0)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000Â\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u0000 \u0081\u00012\u00060\u0001j\u0002`\u0002:\u0006~\u007f\u0080\u0001\u0081\u0001Bs\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012:\b\u0002\u0010\u0005\u001a4\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\r\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u000f¢\u0006\u0004\b\u0013\u0010\u0014J \u00109\u001a\u00020:2\u0006\u0010\n\u001a\u00020\u00072\b\b\u0002\u0010\f\u001a\u00020\u000bH\u0086@¢\u0006\u0002\u0010;J\u0010\u0010<\u001a\u00020:2\u0006\u0010=\u001a\u00020\rH\u0002J\u0010\u0010>\u001a\u00020:2\u0006\u0010=\u001a\u00020\rH\u0002J\u0016\u0010?\u001a\u00020:2\u0006\u0010@\u001a\u00020\u0007H\u0086@¢\u0006\u0002\u0010AJ6\u0010B\u001a\u00020:2\u0006\u0010C\u001a\u00020\u00072\u0006\u0010D\u001a\u00020\u00072\u0006\u0010E\u001a\u00020\u00072\u0006\u0010F\u001a\u00020\u000f2\u0006\u0010G\u001a\u00020\u000fH\u0086@¢\u0006\u0002\u0010HJ \u0010I\u001a\u0004\u0018\u00010\u00072\u000e\u0010J\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070KH\u0082@¢\u0006\u0002\u0010LJ\u0006\u0010M\u001a\u00020:J\u0006\u0010N\u001a\u00020$J\u0006\u0010O\u001a\u00020$J\u0006\u0010P\u001a\u00020$J\u000e\u0010Q\u001a\u00020$2\u0006\u0010R\u001a\u00020\u000fJ\u000e\u0010S\u001a\u00020$2\u0006\u0010T\u001a\u00020UJ\u000e\u0010V\u001a\u00020$2\u0006\u0010W\u001a\u00020$J\u0006\u0010X\u001a\u00020:J+\u0010Y\u001a\u00020$2\u0006\u0010Z\u001a\u00020\u00072\u0019\b\u0002\u0010[\u001a\u0013\u0012\u0004\u0012\u00020]\u0012\u0004\u0012\u00020:0\\¢\u0006\u0002\b^H\u0002J\u000e\u0010_\u001a\u00020:H\u0086@¢\u0006\u0002\u0010`J!\u0010a\u001a\u00020$2\u0017\u0010b\u001a\u0013\u0012\u0004\u0012\u00020]\u0012\u0004\u0012\u00020:0\\¢\u0006\u0002\b^H\u0002J4\u0010c\u001a\u0004\u0018\u0001Hd\"\u0004\b\u0000\u0010d2\u001c\u0010e\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002Hd0f\u0012\u0006\u0012\u0004\u0018\u00010\u001a0\\H\u0082@¢\u0006\u0002\u0010gJ\b\u0010h\u001a\u00020\u000bH\u0002J9\u0010i\u001a\u00020:2\u0006\u0010j\u001a\u00020\u00072\u0006\u0010k\u001a\u00020\u00072\u0006\u0010l\u001a\u00020\u00072\u0017\u0010b\u001a\u0013\u0012\u0004\u0012\u00020]\u0012\u0004\u0012\u00020:0\\¢\u0006\u0002\b^H\u0002J\u0010\u0010m\u001a\u00020:2\u0006\u0010=\u001a\u00020\rH\u0002J\u0010\u0010n\u001a\u00020:2\u0006\u0010o\u001a\u00020\u001dH\u0002J\u0010\u0010p\u001a\u00020:2\u0006\u0010q\u001a\u00020rH\u0002J\u0010\u0010s\u001a\u00020:2\u0006\u0010q\u001a\u00020rH\u0002J+\u0010t\u001a\u00020:2\b\u0010u\u001a\u0004\u0018\u00010\u000b2\b\u0010v\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010w\u001a\u00020$H\u0002¢\u0006\u0002\u0010xJ\b\u0010y\u001a\u00020:H\u0002J\b\u0010z\u001a\u00020:H\u0016J\b\u0010{\u001a\u00020\u000fH\u0002J\u0016\u0010|\u001a\u0004\u0018\u00010\u0007*\u00020r2\u0006\u0010}\u001a\u00020\u0007H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R@\u0010\u0005\u001a4\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\r\u0018\u00010\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001cX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u001e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010 0\u001fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010!\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\"0\u001fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010#\u001a\b\u0012\u0004\u0012\u00020$0\u001fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010%\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020$X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010)\u001a\u0004\u0018\u00010*X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010+\u001a\u0004\u0018\u00010*X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010,\u001a\u0004\u0018\u00010*X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010-\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010.\u001a\u0004\u0018\u00010/X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00100\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0019\u00101\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010 02¢\u0006\b\n\u0000\u001a\u0004\b3\u00104R\u0019\u00105\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\"02¢\u0006\b\n\u0000\u001a\u0004\b6\u00104R\u0017\u00107\u001a\b\u0012\u0004\u0012\u00020$02¢\u0006\b\n\u0000\u001a\u0004\b8\u00104Ê\u0001\u000e\b\u0083\u0001\u0012\t\b\u0084\u0001\u0012\u0004\b\u0003\u0010\u0000¨\u0006\u0082\u0001"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/data/cast/ChromecastClient;", "Ljava/lang/AutoCloseable;", "Lkotlin/AutoCloseable;", "scope", "Lkotlinx/coroutines/CoroutineScope;", "openSocket", "Lkotlin/Function2;", "", "Lkotlin/ParameterName;", "name", "host", "", "port", "Ljava/net/Socket;", "heartbeatMs", "", "requestTimeoutMs", "transportTimeoutMs", "heartbeatTimeoutMs", "<init>", "(Lkotlinx/coroutines/CoroutineScope;Lkotlin/jvm/functions/Function2;JJJJ)V", "log", "Lco/touchlab/kermit/Logger;", "requestIds", "Ljava/util/concurrent/atomic/AtomicInteger;", "connectionLock", "", "outgoing", "Lkotlinx/coroutines/channels/Channel;", "Lcom/darkdeveloper/kawaiianimes/data/cast/CastV2Message;", "_media", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/darkdeveloper/kawaiianimes/data/cast/ChromecastClient$Media;", "_receiver", "Lcom/darkdeveloper/kawaiianimes/data/cast/ChromecastClient$Receiver;", "_lost", "", "socket", "closed", "lastPongMs", "lastMediaStatusMs", "writerJob", "Lkotlinx/coroutines/Job;", "readerJob", "heartbeatJob", "transportId", "pendingLoad", "Lcom/darkdeveloper/kawaiianimes/data/cast/ChromecastClient$Load;", "loadedUrl", "media", "Lkotlinx/coroutines/flow/StateFlow;", "getMedia", "()Lkotlinx/coroutines/flow/StateFlow;", "receiver", "getReceiver", "lost", "getLost", "connect", "", "(Ljava/lang/String;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "ownSocket", "opened", "startWriter", "launch", "appId", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "load", "url", "title", "contentType", "startMs", "durationMs", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "awaitLoad", "result", "Lkotlinx/coroutines/CompletableDeferred;", "(Lkotlinx/coroutines/CompletableDeferred;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "requestStatus", "play", "pause", "stopMedia", "seek", "positionMs", "setVolume", "level", "", "setMuted", "muted", "stopApplication", "mediaCommand", "type", "extra", "Lkotlin/Function1;", "Lkotlinx/serialization/json/JsonObjectBuilder;", "Lkotlin/ExtensionFunctionType;", "stopAndClose", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "receiverCommand", "build", "awaitOrLost", "T", "block", "Lkotlin/coroutines/Continuation;", "(Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "nextId", "send", "source", "destination", "namespace", "readLoop", "handle", "message", "readReceiver", "body", "Lkotlinx/serialization/json/JsonObject;", "readMedia", "settleLoad", "requestId", "failure", "verifiedContent", "(Ljava/lang/Integer;Ljava/lang/String;Z)V", "markLost", "close", "nowMs", "string", "key", "Media", "Receiver", "Load", "Companion", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@SourceDebugExtension({"SMAP\nChromecastClient.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ChromecastClient.kt\ncom/darkdeveloper/kawaiianimes/data/cast/ChromecastClient\n+ 2 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 JsonElementBuilders.kt\nkotlinx/serialization/json/JsonElementBuildersKt\n+ 5 Logger.kt\nco/touchlab/kermit/Logger\n+ 6 BaseLogger.kt\nco/touchlab/kermit/BaseLogger\n*L\n1#1,433:1\n433#2,10:434\n1#3:444\n29#4,3:445\n85#4:460\n29#4,2:461\n85#4:463\n29#4,3:464\n31#4:467\n85#4:468\n29#4,3:469\n85#4:472\n29#4,3:473\n71#5,2:448\n73#5:459\n31#6,9:450\n*S KotlinDebug\n*F\n+ 1 ChromecastClient.kt\ncom/darkdeveloper/kawaiianimes/data/cast/ChromecastClient\n*L\n95#1:434,10\n284#1:445,3\n178#1:460\n178#1:461,2\n183#1:463\n183#1:464,3\n178#1:467\n230#1:468\n230#1:469,3\n235#1:472\n235#1:473,3\n295#1:448,2\n295#1:459\n295#1:450,9\n*E\n"})
public final class ChromecastClient implements AutoCloseable {
    private static Companion Companion;
    private final CoroutineScope scope;
    private final Function2<String, Integer, Socket> openSocket;
    private final long heartbeatMs;
    private final long requestTimeoutMs;
    private final long transportTimeoutMs;
    private final long heartbeatTimeoutMs;
    private final Logger log;
    private final AtomicInteger requestIds;
    private final Object connectionLock;
    private final Channel<CastV2Message> outgoing;
    private final MutableStateFlow<Media> _media;
    private final MutableStateFlow<Receiver> _receiver;
    private final MutableStateFlow<Boolean> _lost;
    private volatile Socket socket;
    private volatile boolean closed;
    private volatile long lastPongMs;
    private volatile long lastMediaStatusMs;
    private Job writerJob;
    private Job readerJob;
    private Job heartbeatJob;
    private volatile String transportId;
    private volatile Load pendingLoad;
    private volatile String loadedUrl;
    private final StateFlow<Media> media;
    private final StateFlow<Receiver> receiver;
    private final StateFlow<Boolean> lost;

    @JvmField
    private static int $stable;
    private static int DEFAULT_PORT = 8009;
    private static String DEFAULT_MEDIA_RECEIVER = "CC1AD845";
    private static final String SENDER = "sender-kawaii";
    private static final String RECEIVER = "receiver-0";
    private static final String NS_CONNECTION = "urn:x-cast:com.google.cast.tp.connection";
    private static final String NS_HEARTBEAT = "urn:x-cast:com.google.cast.tp.heartbeat";
    private static final String NS_RECEIVER = "urn:x-cast:com.google.cast.receiver";
    private static final String NS_MEDIA = "urn:x-cast:com.google.cast.media";
    private static final long HEARTBEAT_MS = 5000;
    private static final long REQUEST_TIMEOUT_MS = 15000;

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.cast.ChromecastClient$awaitLoad$1, reason: invalid class name */
    /* JADX INFO: compiled from: ChromecastClient.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/cast/ChromecastClient$awaitLoad$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
    @DebugMetadata(f = "ChromecastClient.kt", l = {202}, nl = {207}, i = {0, 0}, s = {"L$0", "L$1"}, n = {"result", "lostWatcher"}, m = "awaitLoad", c = "com.darkdeveloper.kawaiianimes.data.cast.ChromecastClient", v = 2)
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Job L$1$5f790d9c;
        /* synthetic */ Object result;
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object $result) {
            this.result = $result;
            this.label |= Integer.MIN_VALUE;
            return ChromecastClient.this.awaitLoad(null, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.cast.ChromecastClient$awaitOrLost$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ChromecastClient.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/cast/ChromecastClient$awaitOrLost$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
    @DebugMetadata(f = "ChromecastClient.kt", l = {276}, nl = {277}, i = {0}, s = {"L$0"}, n = {"block"}, m = "awaitOrLost", c = "com.darkdeveloper.kawaiianimes.data.cast.ChromecastClient", v = 2)
    static final class C00611<T> extends ContinuationImpl {
        Object L$0;
        /* synthetic */ Object result;
        int label;

        C00611(Continuation<? super C00611> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object $result) {
            this.result = $result;
            this.label |= Integer.MIN_VALUE;
            return ChromecastClient.access$awaitOrLost(ChromecastClient.this, null, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.cast.ChromecastClient$connect$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ChromecastClient.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/cast/ChromecastClient$connect$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
    @DebugMetadata(f = "ChromecastClient.kt", l = {434}, nl = {434}, i = {0, 0}, s = {"L$0", "I$0"}, n = {"host", "port"}, m = "connect", c = "com.darkdeveloper.kawaiianimes.data.cast.ChromecastClient", v = 2)
    static final class C00621 extends ContinuationImpl {
        Object L$0;
        int I$0;
        /* synthetic */ Object result;
        int label;

        C00621(Continuation<? super C00621> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object $result) {
            this.result = $result;
            this.label |= Integer.MIN_VALUE;
            return ChromecastClient.this.connect(null, 0, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.cast.ChromecastClient$launch$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ChromecastClient.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/cast/ChromecastClient$launch$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
    @DebugMetadata(f = "ChromecastClient.kt", l = {155}, nl = {156}, i = {0, 0}, s = {"L$0", "L$1"}, n = {"appId", "current"}, m = "launch", c = "com.darkdeveloper.kawaiianimes.data.cast.ChromecastClient", v = 2)
    static final class C00631 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        /* synthetic */ Object result;
        int label;

        C00631(Continuation<? super C00631> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object $result) {
            this.result = $result;
            this.label |= Integer.MIN_VALUE;
            return ChromecastClient.this.launch(null, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.cast.ChromecastClient$load$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ChromecastClient.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/cast/ChromecastClient$load$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
    @DebugMetadata(f = "ChromecastClient.kt", l = {189}, nl = {190}, i = {0, 0, 0, 0, 0, 0, 0, 0}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "J$0", "J$1", "I$0"}, n = {"url", "title", "contentType", "destination", "result", "startMs", "durationMs", "requestId"}, m = "load", c = "com.darkdeveloper.kawaiianimes.data.cast.ChromecastClient", v = 2)
    static final class C00641 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        long J$0;
        long J$1;
        int I$0;
        /* synthetic */ Object result;
        int label;

        C00641(Continuation<? super C00641> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object $result) {
            this.result = $result;
            this.label |= Integer.MIN_VALUE;
            return ChromecastClient.this.load(null, null, null, 0L, 0L, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.cast.ChromecastClient$stopAndClose$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ChromecastClient.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/cast/ChromecastClient$stopAndClose$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
    @DebugMetadata(f = "ChromecastClient.kt", l = {263}, nl = {269}, i = {0}, s = {"L$0"}, n = {"previousSession"}, m = "stopAndClose", c = "com.darkdeveloper.kawaiianimes.data.cast.ChromecastClient", v = 2)
    static final class C00661 extends ContinuationImpl {
        Object L$0;
        /* synthetic */ Object result;
        int label;

        C00661(Continuation<? super C00661> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object $result) {
            this.result = $result;
            this.label |= Integer.MIN_VALUE;
            return ChromecastClient.this.stopAndClose((Continuation) this);
        }
    }

    static {
        new Companion((byte) 0);
    }

    public /* synthetic */ ChromecastClient(CoroutineScope coroutineScope, Function2 function2, long j, long j2, long j3, long j4, int i) {
        this(coroutineScope, null, HEARTBEAT_MS, REQUEST_TIMEOUT_MS, HEARTBEAT_MS, REQUEST_TIMEOUT_MS);
    }

    public static final /* synthetic */ Object access$awaitOrLost(ChromecastClient $this, Function1 block, Continuation $completion) {
        return $this.awaitOrLost(null, $completion);
    }

    /* JADX INFO: compiled from: ChromecastClient.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/cast/ChromecastClient$Media.class */
    @StabilityInferred(parameters = 1)
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0017\u001a\u00020\bHÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J=\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001d\u001a\u00020\bHÖ\u0081\u0004J\n\u0010\u001e\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\rÊ\u0001\f\b \u0012\b\b!\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u001f"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/data/cast/ChromecastClient$Media;", "", "playerState", "", "positionMs", "", "durationMs", "mediaSessionId", "", "idleReason", "<init>", "(Ljava/lang/String;JJILjava/lang/String;)V", "getPlayerState", "()Ljava/lang/String;", "getPositionMs", "()J", "getDurationMs", "getMediaSessionId", "()I", "getIdleReason", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "toString", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
    public static final /* data */ class Media {
        private final String playerState;
        private final long positionMs;
        private final long durationMs;
        private final int mediaSessionId;
        private final String idleReason;

        @JvmField
        private static int $stable;

        private String component1() {
            return this.playerState;
        }

        private long component2() {
            return this.positionMs;
        }

        private long component3() {
            return this.durationMs;
        }

        private int component4() {
            return this.mediaSessionId;
        }

        private String component5() {
            return this.idleReason;
        }

        private static Media copy(String playerState, long positionMs, long durationMs, int mediaSessionId, String idleReason) {
            Intrinsics.checkNotNullParameter(playerState, "playerState");
            return new Media(playerState, positionMs, durationMs, mediaSessionId, idleReason);
        }

        public final String toString() {
            String str = this.playerState;
            long j = this.positionMs;
            long j2 = this.durationMs;
            int i = this.mediaSessionId;
            String str2 = this.idleReason;
            return "Media(playerState=" + str + ", positionMs=" + j + ", durationMs=" + str + ", mediaSessionId=" + j2 + ", idleReason=" + str + ")";
        }

        public final int hashCode() {
            return (((((((this.playerState.hashCode() * 31) + Long.hashCode(this.positionMs)) * 31) + Long.hashCode(this.durationMs)) * 31) + Integer.hashCode(this.mediaSessionId)) * 31) + (this.idleReason == null ? 0 : this.idleReason.hashCode());
        }

        public final boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Media)) {
                return false;
            }
            Media media = (Media) other;
            return Intrinsics.areEqual(this.playerState, media.playerState) && this.positionMs == media.positionMs && this.durationMs == media.durationMs && this.mediaSessionId == media.mediaSessionId && Intrinsics.areEqual(this.idleReason, media.idleReason);
        }

        public Media(String playerState, long positionMs, long durationMs, int mediaSessionId, String idleReason) {
            Intrinsics.checkNotNullParameter(playerState, "playerState");
            this.playerState = playerState;
            this.positionMs = positionMs;
            this.durationMs = durationMs;
            this.mediaSessionId = mediaSessionId;
            this.idleReason = idleReason;
        }

        public final String getPlayerState() {
            return this.playerState;
        }

        public final long getPositionMs() {
            return this.positionMs;
        }

        public final long getDurationMs() {
            return this.durationMs;
        }

        public final int getMediaSessionId() {
            return this.mediaSessionId;
        }

        public final String getIdleReason() {
            return this.idleReason;
        }

        private static /* synthetic */ Media copy$default$9a030ad(Media media, String str, long j, long j2, int i, String str2, int i2) {
            if ((i2 & 1) != 0) {
                str = media.playerState;
            }
            if ((i2 & 2) != 0) {
                j = media.positionMs;
            }
            if ((i2 & 4) != 0) {
                j2 = media.durationMs;
            }
            if ((i2 & 8) != 0) {
                i = media.mediaSessionId;
            }
            if ((i2 & 16) != 0) {
                str2 = media.idleReason;
            }
            String str3 = str;
            Intrinsics.checkNotNullParameter(str3, "playerState");
            return new Media(str3, j, j2, i, str2);
        }
    }

    /* JADX INFO: compiled from: ChromecastClient.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/cast/ChromecastClient$Receiver.class */
    @StabilityInferred(parameters = 1)
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0016\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B9\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bJ\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0011J\u0010\u0010\u001a\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010\u0014JJ\u0010\u001b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0001¢\u0006\u0002\u0010\u001cJ\u0014\u0010\u001d\u001a\u00020\t2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001f\u001a\u00020 HÖ\u0081\u0004J\n\u0010!\u001a\u00020\u0003HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0010\u0010\u0011R\u0015\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010\u0015\u001a\u0004\b\u0013\u0010\u0014Ê\u0001\f\b#\u0012\b\b$\u0012\u0004\b\u0003\u0010\u0002¨\u0006\""}, d2 = {"Lcom/darkdeveloper/kawaiianimes/data/cast/ChromecastClient$Receiver;", "", "appId", "", "sessionId", "transportId", "volume", "", "muted", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/Boolean;)V", "getAppId", "()Ljava/lang/String;", "getSessionId", "getTransportId", "getVolume", "()Ljava/lang/Float;", "Ljava/lang/Float;", "getMuted", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "component1", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/Boolean;)Lcom/darkdeveloper/kawaiianimes/data/cast/ChromecastClient$Receiver;", "equals", "other", "hashCode", "", "toString", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
    public static final /* data */ class Receiver {
        private final String appId;
        private final String sessionId;
        private final String transportId;
        private final Float volume;
        private final Boolean muted;

        @JvmField
        private static int $stable;

        private String component1() {
            return this.appId;
        }

        private String component2() {
            return this.sessionId;
        }

        private String component3() {
            return this.transportId;
        }

        private Float component4() {
            return this.volume;
        }

        private Boolean component5() {
            return this.muted;
        }

        private static Receiver copy(String appId, String sessionId, String transportId, Float volume, Boolean muted) {
            return new Receiver(appId, sessionId, transportId, volume, muted);
        }

        public final String toString() {
            return "Receiver(appId=" + this.appId + ", sessionId=" + this.sessionId + ", transportId=" + this.transportId + ", volume=" + this.volume + ", muted=" + this.muted + ")";
        }

        public final int hashCode() {
            return ((((((((this.appId == null ? 0 : this.appId.hashCode()) * 31) + (this.sessionId == null ? 0 : this.sessionId.hashCode())) * 31) + (this.transportId == null ? 0 : this.transportId.hashCode())) * 31) + (this.volume == null ? 0 : this.volume.hashCode())) * 31) + (this.muted == null ? 0 : this.muted.hashCode());
        }

        public final boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Receiver)) {
                return false;
            }
            Receiver receiver = (Receiver) other;
            return Intrinsics.areEqual(this.appId, receiver.appId) && Intrinsics.areEqual(this.sessionId, receiver.sessionId) && Intrinsics.areEqual(this.transportId, receiver.transportId) && Intrinsics.areEqual(this.volume, receiver.volume) && Intrinsics.areEqual(this.muted, receiver.muted);
        }

        public Receiver(String appId, String sessionId, String transportId, Float volume, Boolean muted) {
            this.appId = appId;
            this.sessionId = sessionId;
            this.transportId = transportId;
            this.volume = volume;
            this.muted = muted;
        }

        public final String getAppId() {
            return this.appId;
        }

        public final String getSessionId() {
            return this.sessionId;
        }

        public final String getTransportId() {
            return this.transportId;
        }

        public final Float getVolume() {
            return this.volume;
        }

        public final Boolean getMuted() {
            return this.muted;
        }

        private static /* synthetic */ Receiver copy$default$6c34c11e(Receiver receiver, String str, String str2, String str3, Float f, Boolean bool, int i) {
            if ((i & 1) != 0) {
                str = receiver.appId;
            }
            if ((i & 2) != 0) {
                str2 = receiver.sessionId;
            }
            if ((i & 4) != 0) {
                str3 = receiver.transportId;
            }
            if ((i & 8) != 0) {
                f = receiver.volume;
            }
            if ((i & 16) != 0) {
                bool = receiver.muted;
            }
            return new Receiver(str, str2, str3, f, bool);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: ChromecastClient.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/cast/ChromecastClient$Load.class */
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0082\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u000e\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\u0011\u0010\u0012\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0007HÆ\u0003J/\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0007HÆ\u0001J\u0014\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0017\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u0018\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0019\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0019"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/data/cast/ChromecastClient$Load;", "", "id", "", "url", "", "result", "Lkotlinx/coroutines/CompletableDeferred;", "<init>", "(ILjava/lang/String;Lkotlinx/coroutines/CompletableDeferred;)V", "getId", "()I", "getUrl", "()Ljava/lang/String;", "getResult", "()Lkotlinx/coroutines/CompletableDeferred;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "KawaiiAnimesKMP:composeApp"})
    static final /* data */ class Load {
        private final int id;
        private final String url;
        private final CompletableDeferred<String> result;

        private int component1() {
            return this.id;
        }

        private String component2() {
            return this.url;
        }

        private CompletableDeferred<String> component3() {
            return this.result;
        }

        private static Load copy(int id, String url, CompletableDeferred<String> result) {
            Intrinsics.checkNotNullParameter(url, "url");
            Intrinsics.checkNotNullParameter(result, "result");
            return new Load(id, url, result);
        }

        public final String toString() {
            return "Load(id=" + this.id + ", url=" + this.url + ", result=" + this.result + ")";
        }

        public final int hashCode() {
            return (((Integer.hashCode(this.id) * 31) + this.url.hashCode()) * 31) + this.result.hashCode();
        }

        public final boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Load)) {
                return false;
            }
            Load load = (Load) other;
            return this.id == load.id && Intrinsics.areEqual(this.url, load.url) && Intrinsics.areEqual(this.result, load.result);
        }

        public Load(int id, String url, CompletableDeferred<String> completableDeferred) {
            Intrinsics.checkNotNullParameter(url, "url");
            Intrinsics.checkNotNullParameter(completableDeferred, "result");
            this.id = id;
            this.url = url;
            this.result = completableDeferred;
        }

        public final int getId() {
            return this.id;
        }

        public final String getUrl() {
            return this.url;
        }

        public final CompletableDeferred<String> getResult() {
            return this.result;
        }

        private static /* synthetic */ Load copy$default$1cb855d5(Load load, int i, String str, CompletableDeferred completableDeferred, int i2) {
            if ((i2 & 1) != 0) {
                i = load.id;
            }
            if ((i2 & 2) != 0) {
                str = load.url;
            }
            if ((i2 & 4) != 0) {
                completableDeferred = load.result;
            }
            String str2 = str;
            CompletableDeferred completableDeferred2 = completableDeferred;
            Intrinsics.checkNotNullParameter(str2, "url");
            Intrinsics.checkNotNullParameter(completableDeferred2, "result");
            return new Load(i, str2, completableDeferred2);
        }
    }

    public final StateFlow<Media> getMedia() {
        return this.media;
    }

    public final StateFlow<Receiver> getReceiver() {
        return this.receiver;
    }

    public final StateFlow<Boolean> getLost() {
        return this.lost;
    }

    private static /* synthetic */ Object connect$default$7ea803b8(ChromecastClient chromecastClient, String str, int i, Continuation continuation, int i2) {
        if ((i2 & 2) != 0) {
            i = 8009;
        }
        return chromecastClient.connect(str, i, continuation);
    }

    private final void ownSocket(Socket opened) {
        synchronized (this.connectionLock) {
            if (this.closed) {
                opened.close();
                throw new ChromecastException("Conexión cancelada");
            }
            this.socket = opened;
            Unit unit = Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.cast.ChromecastClient$startWriter$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ChromecastClient.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/cast/ChromecastClient$startWriter$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
    @DebugMetadata(f = "ChromecastClient.kt", l = {139}, nl = {140}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.data.cast.ChromecastClient$startWriter$1", v = 2)
    static final class C00651 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private ChannelIterator L$0$5f790d9c;
        private int label;
        private /* synthetic */ Socket $opened;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00651(Socket $opened, Continuation<? super C00651> continuation) {
            super(2, continuation);
            this.$opened = $opened;
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            return ChromecastClient.this.new C00651(this.$opened, continuation);
        }

        private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
            return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:12:0x0064  */
        /* JADX WARN: Code duplicated, block: B:7:0x004b  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:14:0x00a2 -> B:5:0x0031). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        public final java.lang.Object invokeSuspend(java.lang.Object r9) {
            /*
                Method dump skipped, instruction units count: 213
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.darkdeveloper.kawaiianimes.data.cast.ChromecastClient.C00651.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
        }
    }

    private final void startWriter(Socket opened) {
        this.writerJob = BuildersKt.launch$default(this.scope, Dispatchers.getIO(), (CoroutineStart) null, new C00651(opened, null), 2, (Object) null);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0024  */
    public final Object launch(String appId, Continuation<? super Unit> continuation) throws ChromecastException {
        C00631 c00631;
        Object objAwaitOrLost;
        if (continuation instanceof C00631) {
            C00631 c00632 = (C00631) continuation;
            c00631 = c00632;
            if ((c00632.label & Integer.MIN_VALUE) != 0) {
                c00631.label -= Integer.MIN_VALUE;
            } else {
                c00631 = new C00631(continuation);
            }
        } else {
            c00631 = new C00631(continuation);
        }
        Object $result = c00631.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c00631.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                Receiver current = (Receiver) this._receiver.getValue();
                if (!Intrinsics.areEqual(current != null ? current.getAppId() : null, appId) || current.getTransportId() == null) {
                    send(SENDER, RECEIVER, NS_RECEIVER, (v2) -> {
                        return launch$lambda$0(r4, r5, v2);
                    });
                }
                ChromecastClient$launch$running$1 chromecastClient$launch$running$1 = new ChromecastClient$launch$running$1(this, appId, null);
                C00631 c00633 = c00631;
                c00633.L$0 = SpillingKt.nullOutSpilledVariable(appId);
                c00631.L$1 = SpillingKt.nullOutSpilledVariable(current);
                c00631.label = 1;
                objAwaitOrLost = awaitOrLost(chromecastClient$launch$running$1, c00633);
                if (objAwaitOrLost == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                ResultKt.throwOnFailure($result);
                objAwaitOrLost = $result;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        Receiver receiver = (Receiver) objAwaitOrLost;
        if (receiver == null) {
            throw new ChromecastException("El dispositivo no inició la aplicación de reproducción.");
        }
        String destination = receiver.getTransportId();
        Intrinsics.checkNotNull(destination);
        if (!Intrinsics.areEqual(this.transportId, destination)) {
            this.transportId = destination;
            send(SENDER, destination, NS_CONNECTION, ChromecastClient::launch$lambda$1);
        }
        return Unit.INSTANCE;
    }

    private static final Unit launch$lambda$1(JsonObjectBuilder $this$send) {
        Intrinsics.checkNotNullParameter($this$send, "$this$send");
        JsonElementBuildersKt.put($this$send, "type", "CONNECT");
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0028  */
    public final Object load(String url, String title, String contentType, long startMs, long durationMs, Continuation<? super Unit> continuation) {
        C00641 c00641;
        int requestId;
        Object objWithTimeout;
        Job result;
        if (continuation instanceof C00641) {
            C00641 c00642 = (C00641) continuation;
            c00641 = c00642;
            if ((c00642.label & Integer.MIN_VALUE) != 0) {
                c00641.label -= Integer.MIN_VALUE;
            } else {
                c00641 = new C00641(continuation);
            }
        } else {
            c00641 = new C00641(continuation);
        }
        Object $result = c00641.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            try {
                switch (c00641.label) {
                    case 0:
                        ResultKt.throwOnFailure($result);
                        String destination = this.transportId;
                        if (destination == null) {
                            throw new IllegalStateException("La aplicación de reproducción no está lista".toString());
                        }
                        requestId = this.requestIds.getAndIncrement();
                        CompletableDeferred result2 = CompletableDeferredKt.CompletableDeferred$default((Job) null, 1, (Object) null);
                        Load load = this.pendingLoad;
                        if (load != null && (result = load.getResult()) != null) {
                            Job.cancel$default(result, (CancellationException) null, 1, (Object) null);
                        }
                        this.pendingLoad = new Load(requestId, url, result2);
                        this._media.setValue((Object) null);
                        send(SENDER, destination, NS_MEDIA, (v7) -> {
                            return load$lambda$1(r4, r5, r6, r7, r8, r9, r10, v7);
                        });
                        long j = this.requestTimeoutMs;
                        ChromecastClient$load$failure$1 chromecastClient$load$failure$1 = new ChromecastClient$load$failure$1(this, result2, null);
                        C00641 c00643 = c00641;
                        c00643.L$0 = SpillingKt.nullOutSpilledVariable(url);
                        c00641.L$1 = SpillingKt.nullOutSpilledVariable(title);
                        c00641.L$2 = SpillingKt.nullOutSpilledVariable(contentType);
                        c00641.L$3 = SpillingKt.nullOutSpilledVariable(destination);
                        c00641.L$4 = SpillingKt.nullOutSpilledVariable(result2);
                        c00641.J$0 = startMs;
                        c00641.J$1 = durationMs;
                        c00641.I$0 = requestId;
                        c00641.label = 1;
                        objWithTimeout = TimeoutKt.withTimeout(j, chromecastClient$load$failure$1, c00643);
                        if (objWithTimeout == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        break;
                    case 1:
                        requestId = c00641.I$0;
                        long j2 = c00641.J$1;
                        long j3 = c00641.J$0;
                        ResultKt.throwOnFailure($result);
                        objWithTimeout = $result;
                        break;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                String failure = (String) objWithTimeout;
                if (failure != null) {
                    throw new ChromecastException(failure);
                }
                Load load2 = this.pendingLoad;
                boolean z = load2 != null && load2.getId() == requestId;
                if (z) {
                    this.pendingLoad = null;
                }
                return Unit.INSTANCE;
            } catch (CancellationException cancelled) {
                close();
                throw cancelled;
            }
        } catch (Throwable th) {
            Load load3 = this.pendingLoad;
            boolean z2 = load3 != null && load3.getId() == requestId;
            if (z2) {
                this.pendingLoad = null;
            }
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x003c  */
    private static final Unit load$lambda$1(int $requestId, ChromecastClient this$0, long $startMs, String $url, String $contentType, long $durationMs, String $title, JsonObjectBuilder $this$send) {
        String sessionId;
        Intrinsics.checkNotNullParameter($this$send, "$this$send");
        JsonElementBuildersKt.put($this$send, "type", "LOAD");
        JsonElementBuildersKt.put($this$send, "requestId", Integer.valueOf($requestId));
        Receiver receiver = (Receiver) this$0._receiver.getValue();
        if (receiver != null) {
            sessionId = receiver.getSessionId();
            if (sessionId == null) {
                sessionId = "";
            }
        } else {
            sessionId = "";
        }
        JsonElementBuildersKt.put($this$send, "sessionId", sessionId);
        JsonElementBuildersKt.put($this$send, "autoplay", Boolean.TRUE);
        JsonElementBuildersKt.put($this$send, "currentTime", Double.valueOf(RangesKt.coerceAtLeast($startMs, 0L) / 1000.0d));
        JsonObjectBuilder $this$load_u24lambda_u241_u240 = new JsonObjectBuilder();
        JsonElementBuildersKt.put($this$load_u24lambda_u241_u240, "contentId", $url);
        JsonElementBuildersKt.put($this$load_u24lambda_u241_u240, "contentType", $contentType);
        JsonElementBuildersKt.put($this$load_u24lambda_u241_u240, "streamType", "BUFFERED");
        if ($durationMs > 0) {
            JsonElementBuildersKt.put($this$load_u24lambda_u241_u240, "duration", Double.valueOf($durationMs / 1000.0d));
        }
        JsonObjectBuilder $this$load_u24lambda_u241_u240_u240 = new JsonObjectBuilder();
        JsonElementBuildersKt.put($this$load_u24lambda_u241_u240_u240, "metadataType", (Number) 0);
        JsonElementBuildersKt.put($this$load_u24lambda_u241_u240_u240, "title", $title);
        Unit unit = Unit.INSTANCE;
        $this$load_u24lambda_u241_u240.put("metadata", $this$load_u24lambda_u241_u240_u240.build());
        Unit unit2 = Unit.INSTANCE;
        $this$send.put("media", $this$load_u24lambda_u241_u240.build());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0026  */
    public final Object awaitLoad(CompletableDeferred<String> completableDeferred, Continuation<? super String> continuation) {
        AnonymousClass1 anonymousClass1;
        Object objAwait;
        if (continuation instanceof AnonymousClass1) {
            AnonymousClass1 anonymousClass2 = (AnonymousClass1) continuation;
            anonymousClass1 = anonymousClass2;
            if ((anonymousClass2.label & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label -= Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object $result = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            try {
                switch (anonymousClass1.label) {
                    case 0:
                        ResultKt.throwOnFailure($result);
                        continuation = BuildersKt.launch$default(this.scope, (CoroutineContext) null, (CoroutineStart) null, new ChromecastClient$awaitLoad$lostWatcher$1(this, completableDeferred, null), 3, (Object) null);
                        AnonymousClass1 anonymousClass3 = anonymousClass1;
                        anonymousClass3.L$0 = SpillingKt.nullOutSpilledVariable(completableDeferred);
                        anonymousClass1.L$1$5f790d9c = continuation;
                        anonymousClass1.label = 1;
                        objAwait = completableDeferred.await(anonymousClass3);
                        if (objAwait == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        break;
                    case 1:
                        continuation = anonymousClass1.L$1$5f790d9c;
                        ResultKt.throwOnFailure($result);
                        objAwait = $result;
                        break;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Object obj = objAwait;
                Job.cancel$default(continuation, (CancellationException) null, 1, (Object) null);
                return obj;
            } catch (CancellationException cancelled) {
                if (((Boolean) this._lost.getValue()).booleanValue()) {
                    throw new ChromecastException("Se perdió la conexión con el dispositivo.");
                }
                throw cancelled;
            }
        } catch (Throwable th) {
            Job.cancel$default(continuation, (CancellationException) null, 1, (Object) null);
            throw th;
        }
    }

    public final void requestStatus() {
        String destination = this.transportId;
        if (destination == null) {
            return;
        }
        try {
            Result.Companion companion = Result.Companion;
            ChromecastClient $this$requestStatus_u24lambda_u240 = this;
            $this$requestStatus_u24lambda_u240.send(SENDER, destination, NS_MEDIA, (v1) -> {
                return requestStatus$lambda$0$0(r4, v1);
            });
            Result.constructor-impl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th));
        }
        try {
            Result.Companion companion3 = Result.Companion;
            ChromecastClient $this$requestStatus_u24lambda_u241 = this;
            $this$requestStatus_u24lambda_u241.send(SENDER, RECEIVER, NS_RECEIVER, (v1) -> {
                return requestStatus$lambda$1$0(r4, v1);
            });
            Result.constructor-impl(Unit.INSTANCE);
        } catch (Throwable th2) {
            Result.Companion companion4 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th2));
        }
    }

    public final boolean play() {
        return mediaCommand$default$55e6b9e3(this, "PLAY", null, 2);
    }

    public final boolean pause() {
        return mediaCommand$default$55e6b9e3(this, "PAUSE", null, 2);
    }

    public final boolean stopMedia() {
        return mediaCommand$default$55e6b9e3(this, "STOP", null, 2);
    }

    public final boolean seek(long positionMs) {
        return mediaCommand("SEEK", (v1) -> {
            return seek$lambda$0(r2, v1);
        });
    }

    private static final Unit seek$lambda$0(long $positionMs, JsonObjectBuilder $this$mediaCommand) {
        Intrinsics.checkNotNullParameter($this$mediaCommand, "$this$mediaCommand");
        JsonElementBuildersKt.put($this$mediaCommand, "currentTime", Double.valueOf(RangesKt.coerceAtLeast($positionMs, 0L) / 1000.0d));
        JsonElementBuildersKt.put($this$mediaCommand, "resumeState", "PLAYBACK_START");
        return Unit.INSTANCE;
    }

    public final boolean setVolume(float level) {
        return receiverCommand((v1) -> {
            return setVolume$lambda$0(r1, v1);
        });
    }

    private static final Unit setVolume$lambda$0(float $level, JsonObjectBuilder $this$receiverCommand) {
        Intrinsics.checkNotNullParameter($this$receiverCommand, "$this$receiverCommand");
        JsonElementBuildersKt.put($this$receiverCommand, "type", "SET_VOLUME");
        JsonObjectBuilder $this$setVolume_u24lambda_u240_u240 = new JsonObjectBuilder();
        JsonElementBuildersKt.put($this$setVolume_u24lambda_u240_u240, "level", Double.valueOf(RangesKt.coerceIn($level, 0.0f, 1.0f)));
        Unit unit = Unit.INSTANCE;
        $this$receiverCommand.put("volume", $this$setVolume_u24lambda_u240_u240.build());
        return Unit.INSTANCE;
    }

    public final boolean setMuted(boolean muted) {
        return receiverCommand((v1) -> {
            return setMuted$lambda$0(r1, v1);
        });
    }

    private static final Unit setMuted$lambda$0(boolean $muted, JsonObjectBuilder $this$receiverCommand) {
        Intrinsics.checkNotNullParameter($this$receiverCommand, "$this$receiverCommand");
        JsonElementBuildersKt.put($this$receiverCommand, "type", "SET_VOLUME");
        JsonObjectBuilder $this$setMuted_u24lambda_u240_u240 = new JsonObjectBuilder();
        JsonElementBuildersKt.put($this$setMuted_u24lambda_u240_u240, "muted", Boolean.valueOf($muted));
        Unit unit = Unit.INSTANCE;
        $this$receiverCommand.put("volume", $this$setMuted_u24lambda_u240_u240.build());
        return Unit.INSTANCE;
    }

    private void stopApplication() {
        String sessionId;
        Receiver receiver = (Receiver) this._receiver.getValue();
        if (receiver == null || (sessionId = receiver.getSessionId()) == null) {
            return;
        }
        try {
            Result.Companion companion = Result.Companion;
            ChromecastClient $this$stopApplication_u24lambda_u240 = this;
            $this$stopApplication_u24lambda_u240.send(SENDER, RECEIVER, NS_RECEIVER, (v2) -> {
                return stopApplication$lambda$0$0(r4, r5, v2);
            });
            Result.constructor-impl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th));
        }
        this.transportId = null;
        this._media.setValue((Object) null);
    }

    private static /* synthetic */ boolean mediaCommand$default$55e6b9e3(ChromecastClient chromecastClient, String str, Function1 function1, int i) {
        return chromecastClient.mediaCommand(str, ChromecastClient::mediaCommand$lambda$0);
    }

    private static final Unit mediaCommand$lambda$0(JsonObjectBuilder jsonObjectBuilder) {
        Intrinsics.checkNotNullParameter(jsonObjectBuilder, "<this>");
        return Unit.INSTANCE;
    }

    private final boolean mediaCommand(String type, Function1<? super JsonObjectBuilder, Unit> extra) {
        Object obj;
        String destination = this.transportId;
        if (destination == null) {
            return false;
        }
        Media media = (Media) this._media.getValue();
        if (media == null) {
            return false;
        }
        int mediaSessionId = media.getMediaSessionId();
        try {
            Result.Companion companion = Result.Companion;
            ChromecastClient $this$mediaCommand_u24lambda_u241 = this;
            $this$mediaCommand_u24lambda_u241.send(SENDER, destination, NS_MEDIA, (v4) -> {
                return mediaCommand$lambda$1$0(r4, r5, r6, r7, v4);
            });
            obj = Result.constructor-impl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        return Result.isSuccess-impl(obj);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0024  */
    public final Object stopAndClose(Continuation<? super Unit> continuation) {
        C00661 c00661;
        String sessionId;
        if (continuation instanceof C00661) {
            C00661 c00662 = (C00661) continuation;
            c00661 = c00662;
            if ((c00662.label & Integer.MIN_VALUE) != 0) {
                c00661.label -= Integer.MIN_VALUE;
            } else {
                c00661 = new C00661(continuation);
            }
        } else {
            c00661 = new C00661(continuation);
        }
        Object $result = c00661.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            switch (c00661.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    Receiver receiver = (Receiver) this._receiver.getValue();
                    String previousSession = receiver != null ? receiver.getSessionId() : null;
                    Job job = this.heartbeatJob;
                    if (job != null) {
                        Job.cancel$default(job, (CancellationException) null, 1, (Object) null);
                    }
                    Receiver receiver2 = (Receiver) this._receiver.getValue();
                    if (receiver2 != null && (sessionId = receiver2.getSessionId()) != null) {
                        try {
                            Result.Companion companion = Result.Companion;
                            ChromecastClient chromecastClient = this;
                            chromecastClient.send(SENDER, RECEIVER, NS_RECEIVER, (v2) -> {
                                return stopApplication$lambda$0$0(r4, r5, v2);
                            });
                            Result.constructor-impl(Unit.INSTANCE);
                        } catch (Throwable th) {
                            Result.Companion companion2 = Result.Companion;
                            Result.constructor-impl(ResultKt.createFailure(th));
                        }
                        this.transportId = null;
                        this._media.setValue((Object) null);
                        break;
                    }
                    SendChannel.close$default(this.outgoing, (Throwable) null, 1, (Object) null);
                    long j = this.transportTimeoutMs;
                    C00672 c00672 = new C00672(previousSession, null);
                    C00661 c00663 = c00661;
                    c00663.L$0 = SpillingKt.nullOutSpilledVariable(previousSession);
                    c00661.label = 1;
                    if (TimeoutKt.withTimeout(j, c00672, c00663) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    close();
                    return Unit.INSTANCE;
                case 1:
                    ResultKt.throwOnFailure($result);
                    close();
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } catch (Throwable th2) {
            close();
            throw th2;
        }
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.cast.ChromecastClient$stopAndClose$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ChromecastClient.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/cast/ChromecastClient$stopAndClose$2.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
    @DebugMetadata(f = "ChromecastClient.kt", l = {264, 267}, nl = {265, 268}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.data.cast.ChromecastClient$stopAndClose$2", v = 2)
    static final class C00672 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private int label;
        private /* synthetic */ String $previousSession;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00672(String $previousSession, Continuation<? super C00672> continuation) {
            super(2, continuation);
            this.$previousSession = $previousSession;
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            return ChromecastClient.this.new C00672(this.$previousSession, continuation);
        }

        private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
            return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:15:0x0056  */
        /* JADX WARN: Code duplicated, block: B:17:0x0097  */
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    Job job = ChromecastClient.this.writerJob;
                    if (job != null) {
                        this.label = 1;
                        if (job.join((Continuation) this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                    if (this.$previousSession != null) {
                        this.label = 2;
                        if (FlowKt.first(FlowKt.combine(ChromecastClient.this._receiver, ChromecastClient.this._lost, new AnonymousClass1(this.$previousSession, null)), new C00012(null), (Continuation) this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                    return Unit.INSTANCE;
                case 1:
                    ResultKt.throwOnFailure($result);
                    if (this.$previousSession != null) {
                        this.label = 2;
                        if (FlowKt.first(FlowKt.combine(ChromecastClient.this._receiver, ChromecastClient.this._lost, new AnonymousClass1(this.$previousSession, null)), new C00012(null), (Continuation) this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                    return Unit.INSTANCE;
                case 2:
                    ResultKt.throwOnFailure($result);
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.cast.ChromecastClient$stopAndClose$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: ChromecastClient.kt */
        /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/cast/ChromecastClient$stopAndClose$2$1.class */
        @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "", "receiver", "Lcom/darkdeveloper/kawaiianimes/data/cast/ChromecastClient$Receiver;", "lost"})
        @DebugMetadata(f = "ChromecastClient.kt", l = {}, nl = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.data.cast.ChromecastClient$stopAndClose$2$1", v = 2)
        static final class AnonymousClass1 extends SuspendLambda implements Function3<Receiver, Boolean, Continuation<? super Boolean>, Object> {
            private int label;
            private /* synthetic */ Receiver L$0$5f790d9c;
            private /* synthetic */ boolean Z$0;
            private /* synthetic */ String $previousSession;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(String $previousSession, Continuation<? super AnonymousClass1> continuation) {
                super(3, continuation);
                this.$previousSession = $previousSession;
            }

            private Object invoke(Receiver p1, boolean p2, Continuation<? super Boolean> continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$previousSession, continuation);
                anonymousClass1.L$0$5f790d9c = p1;
                anonymousClass1.Z$0 = p2;
                return anonymousClass1.invokeSuspend(Unit.INSTANCE);
            }

            /* JADX WARN: Code duplicated, block: B:10:0x0035  */
            public final Object invokeSuspend(Object $result) {
                boolean z;
                Receiver receiver = this.L$0$5f790d9c;
                boolean lost = this.Z$0;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                ResultKt.throwOnFailure($result);
                if (lost) {
                    z = true;
                } else {
                    if (Intrinsics.areEqual(receiver != null ? receiver.getSessionId() : null, this.$previousSession)) {
                        z = false;
                    } else {
                        z = true;
                    }
                }
                return Boxing.boxBoolean(z);
            }

            public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                boolean zBooleanValue = ((Boolean) p2).booleanValue();
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$previousSession, (Continuation) p3);
                anonymousClass1.L$0$5f790d9c = (Receiver) p1;
                anonymousClass1.Z$0 = zBooleanValue;
                return anonymousClass1.invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.cast.ChromecastClient$stopAndClose$2$2, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: ChromecastClient.kt */
        /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/cast/ChromecastClient$stopAndClose$2$2.class */
        @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000b\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "", "it"})
        @DebugMetadata(f = "ChromecastClient.kt", l = {}, nl = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.data.cast.ChromecastClient$stopAndClose$2$2", v = 2)
        static final class C00012 extends SuspendLambda implements Function2<Boolean, Continuation<? super Boolean>, Object> {
            private int label;
            private /* synthetic */ boolean Z$0;

            C00012(Continuation<? super C00012> continuation) {
                super(2, continuation);
            }

            public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
                Continuation<Unit> c00012 = new C00012(continuation);
                c00012.Z$0 = ((Boolean) value).booleanValue();
                return c00012;
            }

            private Object invoke(boolean p1, Continuation<? super Boolean> continuation) {
                return create(Boolean.valueOf(p1), continuation).invokeSuspend(Unit.INSTANCE);
            }

            public final Object invokeSuspend(Object $result) {
                boolean it = this.Z$0;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                ResultKt.throwOnFailure($result);
                return Boxing.boxBoolean(it);
            }

            public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                return create(Boolean.valueOf(((Boolean) p1).booleanValue()), (Continuation) p2).invokeSuspend(Unit.INSTANCE);
            }
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
        }
    }

    private final boolean receiverCommand(Function1<? super JsonObjectBuilder, Unit> build) {
        Object obj;
        try {
            Result.Companion companion = Result.Companion;
            ChromecastClient $this$receiverCommand_u24lambda_u240 = this;
            $this$receiverCommand_u24lambda_u240.send(SENDER, RECEIVER, NS_RECEIVER, (v2) -> {
                return receiverCommand$lambda$0$0(r4, r5, v2);
            });
            obj = Result.constructor-impl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        return Result.isSuccess-impl(obj);
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.cast.ChromecastClient$awaitOrLost$2, reason: invalid class name */
    /* JADX INFO: compiled from: ChromecastClient.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/cast/ChromecastClient$awaitOrLost$2.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\b\n\u0002\b\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "T", "Lkotlinx/coroutines/CoroutineScope;"})
    @DebugMetadata(f = "ChromecastClient.kt", l = {276}, nl = {-1}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.data.cast.ChromecastClient$awaitOrLost$2", v = 2)
    static final class AnonymousClass2<T> extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super T>, Object> {
        private int label;
        private /* synthetic */ Function1<Continuation<? super T>, Object> $block;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(Function1<? super Continuation<? super T>, ? extends Object> function1, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$block = function1;
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            return new AnonymousClass2<>(this.$block, continuation);
        }

        private Object invoke(CoroutineScope p1, Continuation<? super T> continuation) {
            return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    Function1<Continuation<? super T>, Object> function1 = this.$block;
                    this.label = 1;
                    Object objInvoke = function1.invoke(this);
                    return objInvoke == coroutine_suspended ? coroutine_suspended : objInvoke;
                case 1:
                    ResultKt.throwOnFailure($result);
                    return $result;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0024  */
    private final <T> Object awaitOrLost(Function1<? super Continuation<? super T>, ? extends Object> function1, Continuation<? super T> continuation) {
        C00611 c00611;
        Object obj;
        Object objWithTimeout;
        if (continuation instanceof C00611) {
            C00611 c00612 = (C00611) continuation;
            c00611 = c00612;
            if ((c00612.label & Integer.MIN_VALUE) != 0) {
                c00611.label -= Integer.MIN_VALUE;
            } else {
                c00611 = new C00611(continuation);
            }
        } else {
            c00611 = new C00611(continuation);
        }
        Object $result = c00611.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            switch (c00611.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    long j = this.requestTimeoutMs;
                    AnonymousClass2 anonymousClass2 = new AnonymousClass2(function1, null);
                    C00611 c00613 = c00611;
                    c00613.L$0 = SpillingKt.nullOutSpilledVariable(function1);
                    c00611.label = 1;
                    objWithTimeout = TimeoutKt.withTimeout(j, anonymousClass2, c00613);
                    if (objWithTimeout == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    ResultKt.throwOnFailure($result);
                    objWithTimeout = $result;
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            obj = objWithTimeout;
        } catch (TimeoutCancellationException unused) {
            obj = null;
        }
        return obj;
    }

    private final int nextId() {
        return this.requestIds.getAndIncrement();
    }

    /* JADX WARN: Code duplicated, block: B:105:0x029d  */
    /* JADX WARN: Code duplicated, block: B:115:0x02d5  */
    /* JADX WARN: Code duplicated, block: B:144:0x038d  */
    /* JADX WARN: Code duplicated, block: B:152:0x03c0  */
    /* JADX WARN: Code duplicated, block: B:171:0x0417  */
    /* JADX WARN: Code duplicated, block: B:181:0x043f  */
    /* JADX WARN: Code duplicated, block: B:209:0x04bd  */
    /* JADX WARN: Code duplicated, block: B:217:0x04e5  */
    /* JADX WARN: Code duplicated, block: B:232:0x0541  */
    /* JADX WARN: Code duplicated, block: B:234:0x0548 A[Catch: Exception -> 0x0604, all -> 0x0641, TryCatch #3 {Exception -> 0x0604, blocks: (B:2:0x0000, B:4:0x0012, B:7:0x0025, B:9:0x002f, B:11:0x0036, B:12:0x0047, B:15:0x0077, B:19:0x0088, B:22:0x0093, B:23:0x00a0, B:24:0x00cc, B:52:0x0198, B:54:0x01a7, B:56:0x01bb, B:60:0x01c6, B:62:0x01d7, B:66:0x01e4, B:68:0x01f1, B:70:0x01f9, B:72:0x0209, B:74:0x0211, B:76:0x0221, B:80:0x0231, B:84:0x0241, B:88:0x0251, B:90:0x025d, B:92:0x0264, B:94:0x026b, B:98:0x027d, B:100:0x0289, B:102:0x0290, B:104:0x0297, B:106:0x029f, B:108:0x02ac, B:27:0x00d9, B:44:0x016c, B:46:0x017b, B:49:0x018b, B:51:0x0191, B:30:0x00e6, B:110:0x02b4, B:112:0x02c8, B:114:0x02cf, B:116:0x02d7, B:118:0x02e6, B:119:0x02eb, B:120:0x031c, B:251:0x05db, B:123:0x0329, B:126:0x0336, B:135:0x035d, B:137:0x036d, B:141:0x037a, B:143:0x0387, B:147:0x0395, B:149:0x03b1, B:151:0x03b8, B:153:0x03c2, B:157:0x03d3, B:159:0x03e0, B:166:0x03fe, B:168:0x0406, B:176:0x0424, B:178:0x0432, B:180:0x0439, B:186:0x044d, B:188:0x0454, B:194:0x046a, B:197:0x047e, B:200:0x048d, B:202:0x049d, B:204:0x04a4, B:206:0x04b0, B:208:0x04b7, B:210:0x04bf, B:212:0x04d1, B:214:0x04d8, B:216:0x04df, B:218:0x04e7, B:220:0x04f2, B:225:0x051f, B:227:0x052d, B:229:0x0534, B:231:0x053b, B:236:0x0550, B:240:0x0596, B:242:0x059e, B:243:0x05a1, B:245:0x05ab, B:247:0x05b8, B:248:0x05c5, B:250:0x05cf, B:234:0x0548, B:223:0x0517, B:162:0x03f1, B:129:0x0343, B:132:0x0350, B:33:0x00f3, B:35:0x00fd, B:37:0x010f, B:38:0x011d, B:40:0x0127, B:41:0x0135, B:43:0x015d, B:14:0x0069, B:5:0x0019), top: B:268:0x0000, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:235:0x054e  */
    /* JADX WARN: Code duplicated, block: B:69:0x01f7  */
    /* JADX WARN: Code duplicated, block: B:95:0x0275  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private final void readLoop(Socket opened) {
        Object obj;
        JsonObject jsonObject;
        Float fValueOf;
        Boolean booleanStrictOrNull;
        Integer intOrNull;
        JsonObject jsonObject2;
        String strString;
        boolean z;
        Integer intOrNull2;
        Double doubleOrNull;
        double dDoubleValue;
        long durationMs;
        int mediaSessionId;
        try {
            try {
                InputStream inputStream = opened.getInputStream();
                Intrinsics.checkNotNullExpressionValue(inputStream, "getInputStream(...)");
                BufferedInputStream input = inputStream instanceof BufferedInputStream ? (BufferedInputStream) inputStream : new BufferedInputStream(inputStream, 8192);
                while (CoroutineScopeKt.isActive(this.scope) && !opened.isClosed()) {
                    CastV2Message castV2Message = CastV2Message.INSTANCE.read(input);
                    try {
                        Result.Companion companion = Result.Companion;
                        ChromecastClient chromecastClient = this;
                        obj = Result.constructor-impl(JsonElementKt.getJsonObject(Json.Default.parseToJsonElement(castV2Message.getPayload())));
                    } catch (Throwable th) {
                        Result.Companion companion2 = Result.Companion;
                        obj = Result.constructor-impl(ResultKt.createFailure(th));
                    }
                    Object obj2 = obj;
                    JsonObject jsonObject3 = (JsonObject) (Result.isFailure-impl(obj2) ? null : obj2);
                    if (jsonObject3 != null) {
                        String namespace = castV2Message.getNamespace();
                        switch (namespace.hashCode()) {
                            case -1777555968:
                                if (namespace.equals(NS_MEDIA)) {
                                    JsonElement jsonElement = (JsonElement) jsonObject3.get("requestId");
                                    if (jsonElement != null) {
                                        JsonPrimitive jsonPrimitive = JsonElementKt.getJsonPrimitive(jsonElement);
                                        if (jsonPrimitive != null) {
                                            intOrNull = JsonElementKt.getIntOrNull(jsonPrimitive);
                                        } else {
                                            intOrNull = null;
                                        }
                                    } else {
                                        intOrNull = null;
                                    }
                                    Integer num = intOrNull;
                                    String strString2 = string(jsonObject3, "type");
                                    if (strString2 != null) {
                                        switch (strString2.hashCode()) {
                                            case -1830647528:
                                                if (strString2.equals("LOAD_CANCELLED")) {
                                                    settleLoad(num, "El dispositivo rechazó el vídeo (" + string(jsonObject3, "type") + ").", false);
                                                }
                                                break;
                                            case -1125000185:
                                                if (strString2.equals("INVALID_REQUEST")) {
                                                    settleLoad(num, "El dispositivo rechazó el vídeo (" + string(jsonObject3, "type") + ").", false);
                                                }
                                                break;
                                            case -262628938:
                                                if (strString2.equals("LOAD_FAILED")) {
                                                    settleLoad(num, "El dispositivo rechazó el vídeo (" + string(jsonObject3, "type") + ").", false);
                                                }
                                                break;
                                            case 431600379:
                                                if (strString2.equals("INVALID_PLAYER_STATE")) {
                                                    settleLoad(num, "El dispositivo rechazó el vídeo (" + string(jsonObject3, "type") + ").", false);
                                                }
                                                break;
                                            case 823510221:
                                                if (strString2.equals("MEDIA_STATUS")) {
                                                    Object obj3 = jsonObject3.get("status");
                                                    JsonArray jsonArray = obj3 instanceof JsonArray ? (JsonArray) obj3 : null;
                                                    if (jsonArray != null) {
                                                        JsonElement jsonElement2 = (JsonElement) CollectionsKt.firstOrNull((List) jsonArray);
                                                        if (jsonElement2 != null) {
                                                            jsonObject2 = JsonElementKt.getJsonObject(jsonElement2);
                                                        } else {
                                                            jsonObject2 = null;
                                                        }
                                                    } else {
                                                        jsonObject2 = null;
                                                    }
                                                    JsonObject jsonObject4 = jsonObject2;
                                                    if (jsonObject2 != null) {
                                                        Media media = (Media) this._media.getValue();
                                                        JsonElement jsonElement3 = (JsonElement) jsonObject4.get("media");
                                                        if (jsonElement3 != null) {
                                                            JsonObject jsonObject5 = JsonElementKt.getJsonObject(jsonElement3);
                                                            if (jsonObject5 != null) {
                                                                strString = string(jsonObject5, "contentId");
                                                            } else {
                                                                strString = null;
                                                            }
                                                        } else {
                                                            strString = null;
                                                        }
                                                        String str = strString;
                                                        Load load = this.pendingLoad;
                                                        if (load == null || !(str == null || Intrinsics.areEqual(str, load.getUrl()))) {
                                                            z = false;
                                                        } else {
                                                            int id = load.getId();
                                                            if (num == null || num.intValue() != id) {
                                                                if ((num != null && num.intValue() != 0) || !Intrinsics.areEqual(str, load.getUrl())) {
                                                                    z = false;
                                                                }
                                                            }
                                                            z = true;
                                                        }
                                                        boolean z2 = z;
                                                        if (load == null || z2) {
                                                            JsonElement jsonElement4 = (JsonElement) jsonObject4.get("mediaSessionId");
                                                            if (jsonElement4 != null) {
                                                                JsonPrimitive jsonPrimitive2 = JsonElementKt.getJsonPrimitive(jsonElement4);
                                                                if (jsonPrimitive2 != null) {
                                                                    intOrNull2 = JsonElementKt.getIntOrNull(jsonPrimitive2);
                                                                } else {
                                                                    intOrNull2 = null;
                                                                }
                                                            } else {
                                                                intOrNull2 = null;
                                                            }
                                                            Integer num2 = intOrNull2;
                                                            if (load == null) {
                                                                if (str == null || this.loadedUrl == null || Intrinsics.areEqual(str, this.loadedUrl)) {
                                                                    if (media != null && num2 != null) {
                                                                        if (num2.intValue() != media.getMediaSessionId()) {
                                                                        }
                                                                    }
                                                                }
                                                                break;
                                                            }
                                                            String strString3 = string(jsonObject4, "playerState");
                                                            if (strString3 != null) {
                                                                JsonElement jsonElement5 = (JsonElement) jsonObject4.get("media");
                                                                if (jsonElement5 != null) {
                                                                    JsonObject jsonObject6 = JsonElementKt.getJsonObject(jsonElement5);
                                                                    if (jsonObject6 != null) {
                                                                        JsonElement jsonElement6 = (JsonElement) jsonObject6.get("duration");
                                                                        if (jsonElement6 != null) {
                                                                            JsonPrimitive jsonPrimitive3 = JsonElementKt.getJsonPrimitive(jsonElement6);
                                                                            if (jsonPrimitive3 != null) {
                                                                                doubleOrNull = JsonElementKt.getDoubleOrNull(jsonPrimitive3);
                                                                            } else {
                                                                                doubleOrNull = null;
                                                                            }
                                                                        } else {
                                                                            doubleOrNull = null;
                                                                        }
                                                                    } else {
                                                                        doubleOrNull = null;
                                                                    }
                                                                } else {
                                                                    doubleOrNull = null;
                                                                }
                                                                Double d = doubleOrNull;
                                                                String str2 = strString3;
                                                                JsonElement jsonElement7 = (JsonElement) jsonObject4.get("currentTime");
                                                                if (jsonElement7 != null) {
                                                                    JsonPrimitive jsonPrimitive4 = JsonElementKt.getJsonPrimitive(jsonElement7);
                                                                    if (jsonPrimitive4 != null) {
                                                                        Double doubleOrNull2 = JsonElementKt.getDoubleOrNull(jsonPrimitive4);
                                                                        if (doubleOrNull2 != null) {
                                                                            dDoubleValue = doubleOrNull2.doubleValue();
                                                                        } else {
                                                                            dDoubleValue = 0.0d;
                                                                        }
                                                                    } else {
                                                                        dDoubleValue = 0.0d;
                                                                    }
                                                                } else {
                                                                    dDoubleValue = 0.0d;
                                                                }
                                                                long j = (long) (dDoubleValue * 1000.0d);
                                                                if (d != null) {
                                                                    str2 = str2;
                                                                    j = j;
                                                                    durationMs = (long) (d.doubleValue() * 1000.0d);
                                                                } else {
                                                                    durationMs = media != null ? media.getDurationMs() : 0L;
                                                                }
                                                                JsonElement jsonElement8 = (JsonElement) jsonObject4.get("mediaSessionId");
                                                                if (jsonElement8 != null) {
                                                                    JsonPrimitive jsonPrimitive5 = JsonElementKt.getJsonPrimitive(jsonElement8);
                                                                    if (jsonPrimitive5 != null) {
                                                                        Integer intOrNull3 = JsonElementKt.getIntOrNull(jsonPrimitive5);
                                                                        if (intOrNull3 != null) {
                                                                            mediaSessionId = intOrNull3.intValue();
                                                                        } else if (media != null) {
                                                                            mediaSessionId = media.getMediaSessionId();
                                                                        } else {
                                                                            mediaSessionId = 0;
                                                                        }
                                                                    } else if (media != null) {
                                                                        mediaSessionId = media.getMediaSessionId();
                                                                    } else {
                                                                        mediaSessionId = 0;
                                                                    }
                                                                } else if (media != null) {
                                                                    mediaSessionId = media.getMediaSessionId();
                                                                } else {
                                                                    mediaSessionId = 0;
                                                                }
                                                                long j2 = j;
                                                                String str3 = str2;
                                                                Media media2 = new Media(str3, j2, durationMs, mediaSessionId, string(jsonObject4, "idleReason"));
                                                                this._media.setValue(media2);
                                                                this.lastMediaStatusMs = System.nanoTime() / 1000000;
                                                                if (z2) {
                                                                    this.loadedUrl = load != null ? load.getUrl() : null;
                                                                }
                                                                if (Intrinsics.areEqual(strString3, "IDLE") && Intrinsics.areEqual(media2.getIdleReason(), "ERROR")) {
                                                                    settleLoad(num, "El dispositivo no pudo reproducir el vídeo.", z2);
                                                                } else if (!Intrinsics.areEqual(strString3, "IDLE")) {
                                                                    settleLoad(num, null, z2);
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                                break;
                                            default:
                                                break;
                                        }
                                    }
                                }
                                break;
                            case -1152132498:
                                if (namespace.equals(NS_HEARTBEAT)) {
                                    String strString4 = string(jsonObject3, "type");
                                    if (Intrinsics.areEqual(strString4, "PONG")) {
                                        this.lastPongMs = System.nanoTime() / 1000000;
                                        break;
                                    } else if (Intrinsics.areEqual(strString4, "PING")) {
                                        this.lastPongMs = System.nanoTime() / 1000000;
                                        try {
                                            Result.Companion companion3 = Result.Companion;
                                            send(SENDER, castV2Message.getSource(), NS_HEARTBEAT, ChromecastClient::handle$lambda$1$0);
                                            Result.constructor-impl(Unit.INSTANCE);
                                        } catch (Throwable th2) {
                                            Result.Companion companion4 = Result.Companion;
                                            Result.constructor-impl(ResultKt.createFailure(th2));
                                        }
                                        break;
                                    }
                                }
                                break;
                            case 230114220:
                                if (namespace.equals(NS_CONNECTION)) {
                                    if (Intrinsics.areEqual(string(jsonObject3, "type"), "CLOSE")) {
                                        String source = castV2Message.getSource();
                                        String str4 = this.transportId;
                                        if (str4 == null) {
                                            str4 = RECEIVER;
                                        }
                                        if (Intrinsics.areEqual(source, str4)) {
                                            markLost();
                                            break;
                                        }
                                    }
                                }
                                break;
                            case 1869065811:
                                if (namespace.equals(NS_RECEIVER)) {
                                    if (Intrinsics.areEqual(string(jsonObject3, "type"), "RECEIVER_STATUS")) {
                                        JsonElement jsonElement9 = (JsonElement) jsonObject3.get("status");
                                        if (jsonElement9 != null) {
                                            JsonObject jsonObject7 = JsonElementKt.getJsonObject(jsonElement9);
                                            if (jsonObject7 != null) {
                                                Object obj4 = jsonObject7.get("applications");
                                                JsonArray jsonArray2 = obj4 instanceof JsonArray ? (JsonArray) obj4 : null;
                                                if (jsonArray2 != null) {
                                                    JsonElement jsonElement10 = (JsonElement) CollectionsKt.firstOrNull((List) jsonArray2);
                                                    if (jsonElement10 != null) {
                                                        jsonObject = JsonElementKt.getJsonObject(jsonElement10);
                                                    } else {
                                                        jsonObject = null;
                                                    }
                                                } else {
                                                    jsonObject = null;
                                                }
                                                JsonObject jsonObject8 = jsonObject;
                                                JsonElement jsonElement11 = (JsonElement) jsonObject7.get("volume");
                                                JsonObject jsonObject9 = jsonElement11 != null ? JsonElementKt.getJsonObject(jsonElement11) : null;
                                                MutableStateFlow<Receiver> mutableStateFlow = this._receiver;
                                                String strString5 = jsonObject8 != null ? string(jsonObject8, "appId") : null;
                                                String strString6 = jsonObject8 != null ? string(jsonObject8, "sessionId") : null;
                                                String strString7 = jsonObject8 != null ? string(jsonObject8, "transportId") : null;
                                                if (jsonObject9 != null) {
                                                    JsonElement jsonElement12 = (JsonElement) jsonObject9.get("level");
                                                    if (jsonElement12 != null) {
                                                        JsonPrimitive jsonPrimitive6 = JsonElementKt.getJsonPrimitive(jsonElement12);
                                                        if (jsonPrimitive6 != null) {
                                                            Double doubleOrNull3 = JsonElementKt.getDoubleOrNull(jsonPrimitive6);
                                                            if (doubleOrNull3 != null) {
                                                                fValueOf = Float.valueOf((float) doubleOrNull3.doubleValue());
                                                            } else {
                                                                fValueOf = null;
                                                            }
                                                        } else {
                                                            fValueOf = null;
                                                        }
                                                    } else {
                                                        fValueOf = null;
                                                    }
                                                } else {
                                                    fValueOf = null;
                                                }
                                                if (jsonObject9 != null) {
                                                    JsonElement jsonElement13 = (JsonElement) jsonObject9.get("muted");
                                                    if (jsonElement13 != null) {
                                                        JsonPrimitive jsonPrimitive7 = JsonElementKt.getJsonPrimitive(jsonElement13);
                                                        if (jsonPrimitive7 != null) {
                                                            String contentOrNull = JsonElementKt.getContentOrNull(jsonPrimitive7);
                                                            if (contentOrNull != null) {
                                                                booleanStrictOrNull = StringsKt.toBooleanStrictOrNull(contentOrNull);
                                                            } else {
                                                                booleanStrictOrNull = null;
                                                            }
                                                        } else {
                                                            booleanStrictOrNull = null;
                                                        }
                                                    } else {
                                                        booleanStrictOrNull = null;
                                                    }
                                                } else {
                                                    booleanStrictOrNull = null;
                                                }
                                                mutableStateFlow.setValue(new Receiver(strString5, strString6, strString7, fValueOf, booleanStrictOrNull));
                                                if (jsonObject8 == null) {
                                                    this.transportId = null;
                                                }
                                                break;
                                            }
                                        }
                                    }
                                }
                                break;
                            default:
                                break;
                        }
                    }
                }
                markLost();
            } catch (Throwable th3) {
                markLost();
                throw th3;
            }
        } catch (Exception error) {
            if (!opened.isClosed()) {
                BaseLogger baseLogger = this.log;
                baseLogger.getTag();
                BaseLogger this_$iv$iv = baseLogger;
                if (this_$iv$iv.getConfig().getMinSeverity().compareTo(Severity.Debug) <= 0) {
                    String str5 = "Conexión Cast cerrada: " + error.getMessage();
                }
            }
            markLost();
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private final void handle(CastV2Message message) {
        Object obj;
        try {
            Result.Companion companion = Result.Companion;
            ChromecastClient chromecastClient = this;
            obj = Result.constructor-impl(JsonElementKt.getJsonObject(Json.Default.parseToJsonElement(message.getPayload())));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        Object obj2 = obj;
        JsonObject body = (JsonObject) (Result.isFailure-impl(obj2) ? null : obj2);
        if (body == null) {
        }
        String namespace = message.getNamespace();
        switch (namespace.hashCode()) {
            case -1777555968:
                if (namespace.equals(NS_MEDIA)) {
                    readMedia(body);
                    break;
                }
                break;
            case -1152132498:
                if (namespace.equals(NS_HEARTBEAT)) {
                    String strString = string(body, "type");
                    if (Intrinsics.areEqual(strString, "PONG")) {
                        this.lastPongMs = System.nanoTime() / 1000000;
                    } else if (Intrinsics.areEqual(strString, "PING")) {
                        this.lastPongMs = System.nanoTime() / 1000000;
                        try {
                            Result.Companion companion3 = Result.Companion;
                            send(SENDER, message.getSource(), NS_HEARTBEAT, ChromecastClient::handle$lambda$1$0);
                            Result.constructor-impl(Unit.INSTANCE);
                        } catch (Throwable th2) {
                            Result.Companion companion4 = Result.Companion;
                            Result.constructor-impl(ResultKt.createFailure(th2));
                            return;
                        }
                    }
                }
                break;
            case 230114220:
                if (namespace.equals(NS_CONNECTION) && Intrinsics.areEqual(string(body, "type"), "CLOSE")) {
                    String source = message.getSource();
                    String str = this.transportId;
                    if (str == null) {
                        str = RECEIVER;
                    }
                    if (Intrinsics.areEqual(source, str)) {
                        markLost();
                    }
                }
                break;
            case 1869065811:
                if (namespace.equals(NS_RECEIVER) && Intrinsics.areEqual(string(body, "type"), "RECEIVER_STATUS")) {
                    readReceiver(body);
                }
                break;
        }
    }

    private static final Unit handle$lambda$1$0(JsonObjectBuilder $this$send) {
        Intrinsics.checkNotNullParameter($this$send, "$this$send");
        JsonElementBuildersKt.put($this$send, "type", "PONG");
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0044  */
    /* JADX WARN: Code duplicated, block: B:43:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:53:0x00e2  */
    private final void readReceiver(JsonObject body) {
        JsonObject jsonObject;
        Float fValueOf;
        Boolean booleanStrictOrNull;
        JsonElement jsonElement = (JsonElement) body.get("status");
        if (jsonElement != null) {
            JsonObject status = JsonElementKt.getJsonObject(jsonElement);
            if (status == null) {
                return;
            }
            Object obj = status.get("applications");
            JsonArray jsonArray = obj instanceof JsonArray ? (JsonArray) obj : null;
            if (jsonArray != null) {
                JsonElement jsonElement2 = (JsonElement) CollectionsKt.firstOrNull((List) jsonArray);
                if (jsonElement2 != null) {
                    jsonObject = JsonElementKt.getJsonObject(jsonElement2);
                } else {
                    jsonObject = null;
                }
            } else {
                jsonObject = null;
            }
            JsonObject application = jsonObject;
            JsonElement jsonElement3 = (JsonElement) status.get("volume");
            JsonObject volume = jsonElement3 != null ? JsonElementKt.getJsonObject(jsonElement3) : null;
            MutableStateFlow<Receiver> mutableStateFlow = this._receiver;
            String strString = application != null ? string(application, "appId") : null;
            String strString2 = application != null ? string(application, "sessionId") : null;
            String strString3 = application != null ? string(application, "transportId") : null;
            if (volume != null) {
                JsonElement jsonElement4 = (JsonElement) volume.get("level");
                if (jsonElement4 != null) {
                    JsonPrimitive jsonPrimitive = JsonElementKt.getJsonPrimitive(jsonElement4);
                    if (jsonPrimitive != null) {
                        Double doubleOrNull = JsonElementKt.getDoubleOrNull(jsonPrimitive);
                        if (doubleOrNull != null) {
                            fValueOf = Float.valueOf((float) doubleOrNull.doubleValue());
                        } else {
                            fValueOf = null;
                        }
                    } else {
                        fValueOf = null;
                    }
                } else {
                    fValueOf = null;
                }
            } else {
                fValueOf = null;
            }
            if (volume != null) {
                JsonElement jsonElement5 = (JsonElement) volume.get("muted");
                if (jsonElement5 != null) {
                    JsonPrimitive jsonPrimitive2 = JsonElementKt.getJsonPrimitive(jsonElement5);
                    if (jsonPrimitive2 != null) {
                        String contentOrNull = JsonElementKt.getContentOrNull(jsonPrimitive2);
                        if (contentOrNull != null) {
                            booleanStrictOrNull = StringsKt.toBooleanStrictOrNull(contentOrNull);
                        } else {
                            booleanStrictOrNull = null;
                        }
                    } else {
                        booleanStrictOrNull = null;
                    }
                } else {
                    booleanStrictOrNull = null;
                }
            } else {
                booleanStrictOrNull = null;
            }
            mutableStateFlow.setValue(new Receiver(strString, strString2, strString3, fValueOf, booleanStrictOrNull));
            if (application == null) {
                this.transportId = null;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:103:0x01e4  */
    /* JADX WARN: Code duplicated, block: B:111:0x020b  */
    /* JADX WARN: Code duplicated, block: B:126:0x0265  */
    /* JADX WARN: Code duplicated, block: B:128:0x026b  */
    /* JADX WARN: Code duplicated, block: B:129:0x0271  */
    /* JADX WARN: Code duplicated, block: B:36:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:45:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:64:0x0146  */
    /* JADX WARN: Code duplicated, block: B:75:0x016e  */
    /* JADX WARN: Code duplicated, block: B:7:0x001a  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private final void readMedia(JsonObject body) {
        Integer intOrNull;
        JsonObject jsonObject;
        String strString;
        boolean z;
        Integer intOrNull2;
        Double doubleOrNull;
        double dDoubleValue;
        long durationMs;
        int mediaSessionId;
        JsonElement jsonElement = (JsonElement) body.get("requestId");
        if (jsonElement != null) {
            JsonPrimitive jsonPrimitive = JsonElementKt.getJsonPrimitive(jsonElement);
            if (jsonPrimitive != null) {
                intOrNull = JsonElementKt.getIntOrNull(jsonPrimitive);
            } else {
                intOrNull = null;
            }
        } else {
            intOrNull = null;
        }
        Integer requestId = intOrNull;
        String strString2 = string(body, "type");
        if (strString2 != null) {
            switch (strString2.hashCode()) {
                case -1830647528:
                    if (!strString2.equals("LOAD_CANCELLED")) {
                        return;
                    }
                    break;
                case -1125000185:
                    if (!strString2.equals("INVALID_REQUEST")) {
                        return;
                    }
                    break;
                case -262628938:
                    if (!strString2.equals("LOAD_FAILED")) {
                        return;
                    }
                    break;
                case 431600379:
                    if (!strString2.equals("INVALID_PLAYER_STATE")) {
                        return;
                    }
                    break;
                case 823510221:
                    if (strString2.equals("MEDIA_STATUS")) {
                        Object obj = body.get("status");
                        JsonArray jsonArray = obj instanceof JsonArray ? (JsonArray) obj : null;
                        if (jsonArray != null) {
                            JsonElement jsonElement2 = (JsonElement) CollectionsKt.firstOrNull((List) jsonArray);
                            if (jsonElement2 != null) {
                                jsonObject = JsonElementKt.getJsonObject(jsonElement2);
                            } else {
                                jsonObject = null;
                            }
                        } else {
                            jsonObject = null;
                        }
                        JsonObject entry = jsonObject;
                        if (jsonObject == null) {
                            return;
                        }
                        Media previous = (Media) this._media.getValue();
                        JsonElement jsonElement3 = (JsonElement) entry.get("media");
                        if (jsonElement3 != null) {
                            JsonObject jsonObject2 = JsonElementKt.getJsonObject(jsonElement3);
                            if (jsonObject2 != null) {
                                strString = string(jsonObject2, "contentId");
                            } else {
                                strString = null;
                            }
                        } else {
                            strString = null;
                        }
                        String contentId = strString;
                        Load loading = this.pendingLoad;
                        if (loading == null || !(contentId == null || Intrinsics.areEqual(contentId, loading.getUrl()))) {
                            z = false;
                        } else {
                            int id = loading.getId();
                            if ((requestId != null && requestId.intValue() == id) || ((requestId == null || requestId.intValue() == 0) && Intrinsics.areEqual(contentId, loading.getUrl()))) {
                                z = true;
                            } else {
                                z = false;
                            }
                        }
                        boolean matchingLoad = z;
                        if (loading == null || matchingLoad) {
                            JsonElement jsonElement4 = (JsonElement) entry.get("mediaSessionId");
                            if (jsonElement4 != null) {
                                JsonPrimitive jsonPrimitive2 = JsonElementKt.getJsonPrimitive(jsonElement4);
                                if (jsonPrimitive2 != null) {
                                    intOrNull2 = JsonElementKt.getIntOrNull(jsonPrimitive2);
                                } else {
                                    intOrNull2 = null;
                                }
                            } else {
                                intOrNull2 = null;
                            }
                            Integer sessionId = intOrNull2;
                            if (loading == null) {
                                if (contentId != null && this.loadedUrl != null && !Intrinsics.areEqual(contentId, this.loadedUrl)) {
                                    return;
                                }
                                if (previous != null && sessionId != null) {
                                    if (sessionId.intValue() != previous.getMediaSessionId()) {
                                        return;
                                    }
                                }
                            }
                            String state = string(entry, "playerState");
                            if (state == null) {
                                return;
                            }
                            JsonElement jsonElement5 = (JsonElement) entry.get("media");
                            if (jsonElement5 != null) {
                                JsonObject jsonObject3 = JsonElementKt.getJsonObject(jsonElement5);
                                if (jsonObject3 != null) {
                                    JsonElement jsonElement6 = (JsonElement) jsonObject3.get("duration");
                                    if (jsonElement6 != null) {
                                        JsonPrimitive jsonPrimitive3 = JsonElementKt.getJsonPrimitive(jsonElement6);
                                        if (jsonPrimitive3 != null) {
                                            doubleOrNull = JsonElementKt.getDoubleOrNull(jsonPrimitive3);
                                        } else {
                                            doubleOrNull = null;
                                        }
                                    } else {
                                        doubleOrNull = null;
                                    }
                                } else {
                                    doubleOrNull = null;
                                }
                            } else {
                                doubleOrNull = null;
                            }
                            Double duration = doubleOrNull;
                            String str = state;
                            JsonElement jsonElement7 = (JsonElement) entry.get("currentTime");
                            if (jsonElement7 != null) {
                                JsonPrimitive jsonPrimitive4 = JsonElementKt.getJsonPrimitive(jsonElement7);
                                if (jsonPrimitive4 != null) {
                                    Double doubleOrNull2 = JsonElementKt.getDoubleOrNull(jsonPrimitive4);
                                    if (doubleOrNull2 != null) {
                                        dDoubleValue = doubleOrNull2.doubleValue();
                                    } else {
                                        dDoubleValue = 0.0d;
                                    }
                                } else {
                                    dDoubleValue = 0.0d;
                                }
                            } else {
                                dDoubleValue = 0.0d;
                            }
                            long j = (long) (dDoubleValue * 1000.0d);
                            if (duration != null) {
                                double it = duration.doubleValue();
                                str = str;
                                j = j;
                                durationMs = (long) (it * 1000.0d);
                            } else {
                                durationMs = previous != null ? previous.getDurationMs() : 0L;
                            }
                            JsonElement jsonElement8 = (JsonElement) entry.get("mediaSessionId");
                            if (jsonElement8 != null) {
                                JsonPrimitive jsonPrimitive5 = JsonElementKt.getJsonPrimitive(jsonElement8);
                                if (jsonPrimitive5 != null) {
                                    Integer intOrNull3 = JsonElementKt.getIntOrNull(jsonPrimitive5);
                                    if (intOrNull3 != null) {
                                        mediaSessionId = intOrNull3.intValue();
                                    } else if (previous != null) {
                                        mediaSessionId = previous.getMediaSessionId();
                                    } else {
                                        mediaSessionId = 0;
                                    }
                                } else if (previous != null) {
                                    mediaSessionId = previous.getMediaSessionId();
                                } else {
                                    mediaSessionId = 0;
                                }
                            } else if (previous != null) {
                                mediaSessionId = previous.getMediaSessionId();
                            } else {
                                mediaSessionId = 0;
                            }
                            long j2 = j;
                            String str2 = str;
                            Media status = new Media(str2, j2, durationMs, mediaSessionId, string(entry, "idleReason"));
                            this._media.setValue(status);
                            this.lastMediaStatusMs = System.nanoTime() / 1000000;
                            if (matchingLoad) {
                                this.loadedUrl = loading != null ? loading.getUrl() : null;
                            }
                            if (Intrinsics.areEqual(state, "IDLE") && Intrinsics.areEqual(status.getIdleReason(), "ERROR")) {
                                settleLoad(requestId, "El dispositivo no pudo reproducir el vídeo.", matchingLoad);
                                return;
                            } else {
                                if (Intrinsics.areEqual(state, "IDLE")) {
                                    return;
                                }
                                settleLoad(requestId, null, matchingLoad);
                                return;
                            }
                        }
                        return;
                    }
                    return;
                default:
                    return;
            }
            settleLoad(requestId, "El dispositivo rechazó el vídeo (" + string(body, "type") + ").", false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void settleLoad(Integer requestId, String failure, boolean verifiedContent) {
        Load loading = this.pendingLoad;
        if (loading == null) {
            return;
        }
        if (!verifiedContent) {
            int id = loading.getId();
            if (requestId == null || requestId.intValue() != id) {
                return;
            }
        }
        loading.getResult().complete(failure);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void markLost() {
        this._lost.setValue(Boolean.TRUE);
        close();
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        Socket opened;
        Unit unit;
        Job result;
        synchronized (this.connectionLock) {
            this.closed = true;
            opened = this.socket;
            this.socket = null;
        }
        SendChannel.close$default(this.outgoing, (Throwable) null, 1, (Object) null);
        Job job = this.writerJob;
        if (job != null) {
            Job.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        Job job2 = this.heartbeatJob;
        if (job2 != null) {
            Job.cancel$default(job2, (CancellationException) null, 1, (Object) null);
        }
        Job job3 = this.readerJob;
        if (job3 != null) {
            Job.cancel$default(job3, (CancellationException) null, 1, (Object) null);
        }
        Load load = this.pendingLoad;
        if (load != null && (result = load.getResult()) != null) {
            Job.cancel$default(result, (CancellationException) null, 1, (Object) null);
        }
        try {
            Result.Companion companion = Result.Companion;
            ChromecastClient chromecastClient = this;
            if (opened != null) {
                opened.close();
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            Result.constructor-impl(unit);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th));
        }
    }

    private static long nowMs() {
        return System.nanoTime() / 1000000;
    }

    private static String string(JsonObject $this$string, String key) {
        Object obj = $this$string.get(key);
        JsonPrimitive jsonPrimitive = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
        if (jsonPrimitive != null) {
            return JsonElementKt.getContentOrNull(jsonPrimitive);
        }
        return null;
    }

    /* JADX INFO: compiled from: ChromecastClient.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/cast/ChromecastClient$Companion.class */
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000fX\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/data/cast/ChromecastClient$Companion;", "", "<init>", "()V", "DEFAULT_PORT", "", "DEFAULT_MEDIA_RECEIVER", "", "SENDER", "RECEIVER", "NS_CONNECTION", "NS_HEARTBEAT", "NS_RECEIVER", "NS_MEDIA", "HEARTBEAT_MS", "", "REQUEST_TIMEOUT_MS", "KawaiiAnimesKMP:composeApp"})
    public static final class Companion {
        public /* synthetic */ Companion(byte b) {
            this();
        }

        private Companion() {
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0026  */
    public final Object connect(String host, int port, Continuation<? super Unit> continuation) {
        C00621 c00621;
        if (continuation instanceof C00621) {
            C00621 c00622 = (C00621) continuation;
            c00621 = c00622;
            if ((c00622.label & Integer.MIN_VALUE) != 0) {
                c00621.label -= Integer.MIN_VALUE;
            } else {
                c00621 = new C00621(continuation);
            }
        } else {
            c00621 = new C00621(continuation);
        }
        Object $result = c00621.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c00621.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                c00621.L$0 = host;
                c00621.I$0 = port;
                c00621.label = 1;
                Continuation uCont$iv = (Continuation) c00621;
                CancellableContinuation cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(uCont$iv), 1);
                cancellableContinuationImpl.initCancellability();
                CancellableContinuation continuation2 = cancellableContinuationImpl;
                final Job connecting = BuildersKt.launch$default(this.scope, Dispatchers.getIO(), (CoroutineStart) null, new ChromecastClient$connect$2$connecting$1(this, host, port, continuation2, null), 2, (Object) null);
                continuation2.invokeOnCancellation(new Function1<Throwable, Unit>() { // from class: com.darkdeveloper.kawaiianimes.data.cast.ChromecastClient$connect$2$1
                    private void invoke$786b7c60() {
                        this.this$0.close();
                        Job.cancel$default(connecting, (CancellationException) null, 1, (Object) null);
                    }

                    public final /* bridge */ /* synthetic */ Object invoke(Object p1) {
                        this.this$0.close();
                        Job.cancel$default(connecting, (CancellationException) null, 1, (Object) null);
                        return Unit.INSTANCE;
                    }
                });
                Object result = cancellableContinuationImpl.getResult();
                if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    DebugProbesKt.probeCoroutineSuspended((Continuation) c00621);
                }
                if (result == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                int i = c00621.I$0;
                ResultKt.throwOnFailure($result);
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void send(String source, String destination, String namespace, Function1<? super JsonObjectBuilder, Unit> build) {
        JsonObjectBuilder builder$iv = new JsonObjectBuilder();
        build.invoke(builder$iv);
        String payload = builder$iv.build().toString();
        if (!((this.closed || this.socket == null || !ChannelResult.isSuccess-impl(this.outgoing.trySend-JP2dKIU(new CastV2Message(source, destination, namespace, payload)))) ? false : true)) {
            throw new IllegalStateException("Sin conexión con el dispositivo".toString());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private ChromecastClient(CoroutineScope scope, Function2<? super String, ? super Integer, ? extends Socket> function2, long heartbeatMs, long requestTimeoutMs, long transportTimeoutMs, long heartbeatTimeoutMs) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        this.scope = scope;
        this.openSocket = function2;
        this.heartbeatMs = heartbeatMs;
        this.requestTimeoutMs = requestTimeoutMs;
        this.transportTimeoutMs = transportTimeoutMs;
        this.heartbeatTimeoutMs = heartbeatTimeoutMs;
        this.log = Logger.Companion.withTag("ChromecastClient");
        this.requestIds = new AtomicInteger(1);
        this.connectionLock = new Object();
        this.outgoing = ChannelKt.Channel$default(64, (BufferOverflow) null, (Function1) null, 6, (Object) null);
        this._media = StateFlowKt.MutableStateFlow((Object) null);
        this._receiver = StateFlowKt.MutableStateFlow((Object) null);
        this._lost = StateFlowKt.MutableStateFlow(Boolean.FALSE);
        this.lastPongMs = System.nanoTime() / 1000000;
        this.lastMediaStatusMs = System.nanoTime() / 1000000;
        this.media = FlowKt.asStateFlow(this._media);
        this.receiver = FlowKt.asStateFlow(this._receiver);
        this.lost = FlowKt.asStateFlow(this._lost);
    }

    private static final Unit launch$lambda$0(String $appId, ChromecastClient this$0, JsonObjectBuilder $this$send) {
        Intrinsics.checkNotNullParameter($this$send, "$this$send");
        JsonElementBuildersKt.put($this$send, "type", "LAUNCH");
        JsonElementBuildersKt.put($this$send, "appId", $appId);
        JsonElementBuildersKt.put($this$send, "requestId", Integer.valueOf(this$0.requestIds.getAndIncrement()));
        return Unit.INSTANCE;
    }

    private static final Unit requestStatus$lambda$0$0(ChromecastClient $this_runCatching, JsonObjectBuilder $this$send) {
        Intrinsics.checkNotNullParameter($this$send, "$this$send");
        JsonElementBuildersKt.put($this$send, "type", "GET_STATUS");
        JsonElementBuildersKt.put($this$send, "requestId", Integer.valueOf($this_runCatching.requestIds.getAndIncrement()));
        return Unit.INSTANCE;
    }

    private static final Unit requestStatus$lambda$1$0(ChromecastClient $this_runCatching, JsonObjectBuilder $this$send) {
        Intrinsics.checkNotNullParameter($this$send, "$this$send");
        JsonElementBuildersKt.put($this$send, "type", "GET_STATUS");
        JsonElementBuildersKt.put($this$send, "requestId", Integer.valueOf($this_runCatching.requestIds.getAndIncrement()));
        return Unit.INSTANCE;
    }

    private static final Unit stopApplication$lambda$0$0(String $sessionId, ChromecastClient $this_runCatching, JsonObjectBuilder $this$send) {
        Intrinsics.checkNotNullParameter($this$send, "$this$send");
        JsonElementBuildersKt.put($this$send, "type", "STOP");
        JsonElementBuildersKt.put($this$send, "sessionId", $sessionId);
        JsonElementBuildersKt.put($this$send, "requestId", Integer.valueOf($this_runCatching.requestIds.getAndIncrement()));
        return Unit.INSTANCE;
    }

    private static final Unit mediaCommand$lambda$1$0(String $type, int $mediaSessionId, ChromecastClient $this_runCatching, Function1 $extra, JsonObjectBuilder $this$send) {
        Intrinsics.checkNotNullParameter($this$send, "$this$send");
        JsonElementBuildersKt.put($this$send, "type", $type);
        JsonElementBuildersKt.put($this$send, "mediaSessionId", Integer.valueOf($mediaSessionId));
        JsonElementBuildersKt.put($this$send, "requestId", Integer.valueOf($this_runCatching.requestIds.getAndIncrement()));
        $extra.invoke($this$send);
        return Unit.INSTANCE;
    }

    private static final Unit receiverCommand$lambda$0$0(ChromecastClient $this_runCatching, Function1 $build, JsonObjectBuilder $this$send) {
        Intrinsics.checkNotNullParameter($this$send, "$this$send");
        JsonElementBuildersKt.put($this$send, "requestId", Integer.valueOf($this_runCatching.requestIds.getAndIncrement()));
        $build.invoke($this$send);
        return Unit.INSTANCE;
    }

    public static final /* synthetic */ void access$ownSocket(ChromecastClient $this, Socket opened) {
        synchronized ($this.connectionLock) {
            if ($this.closed) {
                opened.close();
                throw new ChromecastException("Conexión cancelada");
            }
            $this.socket = opened;
            Unit unit = Unit.INSTANCE;
        }
    }

    public static final /* synthetic */ long access$nowMs(ChromecastClient $this) {
        return System.nanoTime() / 1000000;
    }

    /* JADX WARN: Code duplicated, block: B:106:0x02a1  */
    /* JADX WARN: Code duplicated, block: B:116:0x02d9  */
    /* JADX WARN: Code duplicated, block: B:145:0x0391  */
    /* JADX WARN: Code duplicated, block: B:153:0x03c4  */
    /* JADX WARN: Code duplicated, block: B:172:0x041b  */
    /* JADX WARN: Code duplicated, block: B:182:0x0443  */
    /* JADX WARN: Code duplicated, block: B:210:0x04c1  */
    /* JADX WARN: Code duplicated, block: B:218:0x04e9  */
    /* JADX WARN: Code duplicated, block: B:233:0x0545  */
    /* JADX WARN: Code duplicated, block: B:235:0x054c A[Catch: Exception -> 0x0608, all -> 0x0645, TryCatch #3 {Exception -> 0x0608, blocks: (B:3:0x0004, B:5:0x0016, B:8:0x0029, B:10:0x0033, B:12:0x003a, B:13:0x004b, B:16:0x007b, B:20:0x008c, B:23:0x0097, B:24:0x00a4, B:25:0x00d0, B:53:0x019c, B:55:0x01ab, B:57:0x01bf, B:61:0x01ca, B:63:0x01db, B:67:0x01e8, B:69:0x01f5, B:71:0x01fd, B:73:0x020d, B:75:0x0215, B:77:0x0225, B:81:0x0235, B:85:0x0245, B:89:0x0255, B:91:0x0261, B:93:0x0268, B:95:0x026f, B:99:0x0281, B:101:0x028d, B:103:0x0294, B:105:0x029b, B:107:0x02a3, B:109:0x02b0, B:28:0x00dd, B:45:0x0170, B:47:0x017f, B:50:0x018f, B:52:0x0195, B:31:0x00ea, B:111:0x02b8, B:113:0x02cc, B:115:0x02d3, B:117:0x02db, B:119:0x02ea, B:120:0x02ef, B:121:0x0320, B:252:0x05df, B:124:0x032d, B:127:0x033a, B:136:0x0361, B:138:0x0371, B:142:0x037e, B:144:0x038b, B:148:0x0399, B:150:0x03b5, B:152:0x03bc, B:154:0x03c6, B:158:0x03d7, B:160:0x03e4, B:167:0x0402, B:169:0x040a, B:177:0x0428, B:179:0x0436, B:181:0x043d, B:187:0x0451, B:189:0x0458, B:195:0x046e, B:198:0x0482, B:201:0x0491, B:203:0x04a1, B:205:0x04a8, B:207:0x04b4, B:209:0x04bb, B:211:0x04c3, B:213:0x04d5, B:215:0x04dc, B:217:0x04e3, B:219:0x04eb, B:221:0x04f6, B:226:0x0523, B:228:0x0531, B:230:0x0538, B:232:0x053f, B:237:0x0554, B:241:0x059a, B:243:0x05a2, B:244:0x05a5, B:246:0x05af, B:248:0x05bc, B:249:0x05c9, B:251:0x05d3, B:235:0x054c, B:224:0x051b, B:163:0x03f5, B:130:0x0347, B:133:0x0354, B:34:0x00f7, B:36:0x0101, B:38:0x0113, B:39:0x0121, B:41:0x012b, B:42:0x0139, B:44:0x0161, B:15:0x006d, B:6:0x001d), top: B:271:0x0004, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:236:0x0552  */
    /* JADX WARN: Code duplicated, block: B:70:0x01fb  */
    /* JADX WARN: Code duplicated, block: B:96:0x0279  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static final /* synthetic */ void access$readLoop(ChromecastClient $this, Socket opened) {
        Object obj;
        JsonObject jsonObject;
        Float fValueOf;
        Boolean booleanStrictOrNull;
        Integer intOrNull;
        JsonObject jsonObject2;
        String strString;
        boolean z;
        Integer intOrNull2;
        Double doubleOrNull;
        double dDoubleValue;
        long durationMs;
        int mediaSessionId;
        try {
            try {
                InputStream inputStream = opened.getInputStream();
                Intrinsics.checkNotNullExpressionValue(inputStream, "getInputStream(...)");
                BufferedInputStream bufferedInputStream = inputStream instanceof BufferedInputStream ? (BufferedInputStream) inputStream : new BufferedInputStream(inputStream, 8192);
                while (CoroutineScopeKt.isActive($this.scope) && !opened.isClosed()) {
                    CastV2Message castV2Message = CastV2Message.INSTANCE.read(bufferedInputStream);
                    try {
                        Result.Companion companion = Result.Companion;
                        ChromecastClient chromecastClient = $this;
                        obj = Result.constructor-impl(JsonElementKt.getJsonObject(Json.Default.parseToJsonElement(castV2Message.getPayload())));
                    } catch (Throwable th) {
                        Result.Companion companion2 = Result.Companion;
                        obj = Result.constructor-impl(ResultKt.createFailure(th));
                    }
                    Object obj2 = obj;
                    JsonObject jsonObject3 = (JsonObject) (Result.isFailure-impl(obj2) ? null : obj2);
                    if (jsonObject3 != null) {
                        String namespace = castV2Message.getNamespace();
                        switch (namespace.hashCode()) {
                            case -1777555968:
                                if (namespace.equals(NS_MEDIA)) {
                                    JsonElement jsonElement = (JsonElement) jsonObject3.get("requestId");
                                    if (jsonElement != null) {
                                        JsonPrimitive jsonPrimitive = JsonElementKt.getJsonPrimitive(jsonElement);
                                        if (jsonPrimitive != null) {
                                            intOrNull = JsonElementKt.getIntOrNull(jsonPrimitive);
                                        } else {
                                            intOrNull = null;
                                        }
                                    } else {
                                        intOrNull = null;
                                    }
                                    Integer num = intOrNull;
                                    String strString2 = string(jsonObject3, "type");
                                    if (strString2 != null) {
                                        switch (strString2.hashCode()) {
                                            case -1830647528:
                                                if (strString2.equals("LOAD_CANCELLED")) {
                                                    $this.settleLoad(num, "El dispositivo rechazó el vídeo (" + string(jsonObject3, "type") + ").", false);
                                                }
                                                break;
                                            case -1125000185:
                                                if (strString2.equals("INVALID_REQUEST")) {
                                                    $this.settleLoad(num, "El dispositivo rechazó el vídeo (" + string(jsonObject3, "type") + ").", false);
                                                }
                                                break;
                                            case -262628938:
                                                if (strString2.equals("LOAD_FAILED")) {
                                                    $this.settleLoad(num, "El dispositivo rechazó el vídeo (" + string(jsonObject3, "type") + ").", false);
                                                }
                                                break;
                                            case 431600379:
                                                if (strString2.equals("INVALID_PLAYER_STATE")) {
                                                    $this.settleLoad(num, "El dispositivo rechazó el vídeo (" + string(jsonObject3, "type") + ").", false);
                                                }
                                                break;
                                            case 823510221:
                                                if (strString2.equals("MEDIA_STATUS")) {
                                                    Object obj3 = jsonObject3.get("status");
                                                    JsonArray jsonArray = obj3 instanceof JsonArray ? (JsonArray) obj3 : null;
                                                    if (jsonArray != null) {
                                                        JsonElement jsonElement2 = (JsonElement) CollectionsKt.firstOrNull((List) jsonArray);
                                                        if (jsonElement2 != null) {
                                                            jsonObject2 = JsonElementKt.getJsonObject(jsonElement2);
                                                        } else {
                                                            jsonObject2 = null;
                                                        }
                                                    } else {
                                                        jsonObject2 = null;
                                                    }
                                                    JsonObject jsonObject4 = jsonObject2;
                                                    if (jsonObject2 != null) {
                                                        Media media = (Media) $this._media.getValue();
                                                        JsonElement jsonElement3 = (JsonElement) jsonObject4.get("media");
                                                        if (jsonElement3 != null) {
                                                            JsonObject jsonObject5 = JsonElementKt.getJsonObject(jsonElement3);
                                                            if (jsonObject5 != null) {
                                                                strString = string(jsonObject5, "contentId");
                                                            } else {
                                                                strString = null;
                                                            }
                                                        } else {
                                                            strString = null;
                                                        }
                                                        String str = strString;
                                                        Load load = $this.pendingLoad;
                                                        if (load == null || !(str == null || Intrinsics.areEqual(str, load.getUrl()))) {
                                                            z = false;
                                                        } else {
                                                            int id = load.getId();
                                                            if (num == null || num.intValue() != id) {
                                                                if ((num != null && num.intValue() != 0) || !Intrinsics.areEqual(str, load.getUrl())) {
                                                                    z = false;
                                                                }
                                                            }
                                                            z = true;
                                                        }
                                                        boolean z2 = z;
                                                        if (load == null || z2) {
                                                            JsonElement jsonElement4 = (JsonElement) jsonObject4.get("mediaSessionId");
                                                            if (jsonElement4 != null) {
                                                                JsonPrimitive jsonPrimitive2 = JsonElementKt.getJsonPrimitive(jsonElement4);
                                                                if (jsonPrimitive2 != null) {
                                                                    intOrNull2 = JsonElementKt.getIntOrNull(jsonPrimitive2);
                                                                } else {
                                                                    intOrNull2 = null;
                                                                }
                                                            } else {
                                                                intOrNull2 = null;
                                                            }
                                                            Integer num2 = intOrNull2;
                                                            if (load == null) {
                                                                if (str == null || $this.loadedUrl == null || Intrinsics.areEqual(str, $this.loadedUrl)) {
                                                                    if (media != null && num2 != null) {
                                                                        if (num2.intValue() != media.getMediaSessionId()) {
                                                                        }
                                                                    }
                                                                }
                                                                break;
                                                            }
                                                            String strString3 = string(jsonObject4, "playerState");
                                                            if (strString3 != null) {
                                                                JsonElement jsonElement5 = (JsonElement) jsonObject4.get("media");
                                                                if (jsonElement5 != null) {
                                                                    JsonObject jsonObject6 = JsonElementKt.getJsonObject(jsonElement5);
                                                                    if (jsonObject6 != null) {
                                                                        JsonElement jsonElement6 = (JsonElement) jsonObject6.get("duration");
                                                                        if (jsonElement6 != null) {
                                                                            JsonPrimitive jsonPrimitive3 = JsonElementKt.getJsonPrimitive(jsonElement6);
                                                                            if (jsonPrimitive3 != null) {
                                                                                doubleOrNull = JsonElementKt.getDoubleOrNull(jsonPrimitive3);
                                                                            } else {
                                                                                doubleOrNull = null;
                                                                            }
                                                                        } else {
                                                                            doubleOrNull = null;
                                                                        }
                                                                    } else {
                                                                        doubleOrNull = null;
                                                                    }
                                                                } else {
                                                                    doubleOrNull = null;
                                                                }
                                                                Double d = doubleOrNull;
                                                                String str2 = strString3;
                                                                JsonElement jsonElement7 = (JsonElement) jsonObject4.get("currentTime");
                                                                if (jsonElement7 != null) {
                                                                    JsonPrimitive jsonPrimitive4 = JsonElementKt.getJsonPrimitive(jsonElement7);
                                                                    if (jsonPrimitive4 != null) {
                                                                        Double doubleOrNull2 = JsonElementKt.getDoubleOrNull(jsonPrimitive4);
                                                                        if (doubleOrNull2 != null) {
                                                                            dDoubleValue = doubleOrNull2.doubleValue();
                                                                        } else {
                                                                            dDoubleValue = 0.0d;
                                                                        }
                                                                    } else {
                                                                        dDoubleValue = 0.0d;
                                                                    }
                                                                } else {
                                                                    dDoubleValue = 0.0d;
                                                                }
                                                                long j = (long) (dDoubleValue * 1000.0d);
                                                                if (d != null) {
                                                                    str2 = str2;
                                                                    j = j;
                                                                    durationMs = (long) (d.doubleValue() * 1000.0d);
                                                                } else {
                                                                    durationMs = media != null ? media.getDurationMs() : 0L;
                                                                }
                                                                JsonElement jsonElement8 = (JsonElement) jsonObject4.get("mediaSessionId");
                                                                if (jsonElement8 != null) {
                                                                    JsonPrimitive jsonPrimitive5 = JsonElementKt.getJsonPrimitive(jsonElement8);
                                                                    if (jsonPrimitive5 != null) {
                                                                        Integer intOrNull3 = JsonElementKt.getIntOrNull(jsonPrimitive5);
                                                                        if (intOrNull3 != null) {
                                                                            mediaSessionId = intOrNull3.intValue();
                                                                        } else if (media != null) {
                                                                            mediaSessionId = media.getMediaSessionId();
                                                                        } else {
                                                                            mediaSessionId = 0;
                                                                        }
                                                                    } else if (media != null) {
                                                                        mediaSessionId = media.getMediaSessionId();
                                                                    } else {
                                                                        mediaSessionId = 0;
                                                                    }
                                                                } else if (media != null) {
                                                                    mediaSessionId = media.getMediaSessionId();
                                                                } else {
                                                                    mediaSessionId = 0;
                                                                }
                                                                long j2 = j;
                                                                String str3 = str2;
                                                                Media media2 = new Media(str3, j2, durationMs, mediaSessionId, string(jsonObject4, "idleReason"));
                                                                $this._media.setValue(media2);
                                                                $this.lastMediaStatusMs = System.nanoTime() / 1000000;
                                                                if (z2) {
                                                                    $this.loadedUrl = load != null ? load.getUrl() : null;
                                                                }
                                                                if (Intrinsics.areEqual(strString3, "IDLE") && Intrinsics.areEqual(media2.getIdleReason(), "ERROR")) {
                                                                    $this.settleLoad(num, "El dispositivo no pudo reproducir el vídeo.", z2);
                                                                } else if (!Intrinsics.areEqual(strString3, "IDLE")) {
                                                                    $this.settleLoad(num, null, z2);
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                                break;
                                            default:
                                                break;
                                        }
                                    }
                                }
                                break;
                            case -1152132498:
                                if (namespace.equals(NS_HEARTBEAT)) {
                                    String strString4 = string(jsonObject3, "type");
                                    if (Intrinsics.areEqual(strString4, "PONG")) {
                                        $this.lastPongMs = System.nanoTime() / 1000000;
                                        break;
                                    } else if (Intrinsics.areEqual(strString4, "PING")) {
                                        $this.lastPongMs = System.nanoTime() / 1000000;
                                        try {
                                            Result.Companion companion3 = Result.Companion;
                                            $this.send(SENDER, castV2Message.getSource(), NS_HEARTBEAT, ChromecastClient::handle$lambda$1$0);
                                            Result.constructor-impl(Unit.INSTANCE);
                                        } catch (Throwable th2) {
                                            Result.Companion companion4 = Result.Companion;
                                            Result.constructor-impl(ResultKt.createFailure(th2));
                                        }
                                        break;
                                    }
                                }
                                break;
                            case 230114220:
                                if (namespace.equals(NS_CONNECTION)) {
                                    if (Intrinsics.areEqual(string(jsonObject3, "type"), "CLOSE")) {
                                        String source = castV2Message.getSource();
                                        String str4 = $this.transportId;
                                        if (str4 == null) {
                                            str4 = RECEIVER;
                                        }
                                        if (Intrinsics.areEqual(source, str4)) {
                                            $this.markLost();
                                            break;
                                        }
                                    }
                                }
                                break;
                            case 1869065811:
                                if (namespace.equals(NS_RECEIVER)) {
                                    if (Intrinsics.areEqual(string(jsonObject3, "type"), "RECEIVER_STATUS")) {
                                        JsonElement jsonElement9 = (JsonElement) jsonObject3.get("status");
                                        if (jsonElement9 != null) {
                                            JsonObject jsonObject7 = JsonElementKt.getJsonObject(jsonElement9);
                                            if (jsonObject7 != null) {
                                                Object obj4 = jsonObject7.get("applications");
                                                JsonArray jsonArray2 = obj4 instanceof JsonArray ? (JsonArray) obj4 : null;
                                                if (jsonArray2 != null) {
                                                    JsonElement jsonElement10 = (JsonElement) CollectionsKt.firstOrNull((List) jsonArray2);
                                                    if (jsonElement10 != null) {
                                                        jsonObject = JsonElementKt.getJsonObject(jsonElement10);
                                                    } else {
                                                        jsonObject = null;
                                                    }
                                                } else {
                                                    jsonObject = null;
                                                }
                                                JsonObject jsonObject8 = jsonObject;
                                                JsonElement jsonElement11 = (JsonElement) jsonObject7.get("volume");
                                                JsonObject jsonObject9 = jsonElement11 != null ? JsonElementKt.getJsonObject(jsonElement11) : null;
                                                MutableStateFlow<Receiver> mutableStateFlow = $this._receiver;
                                                String strString5 = jsonObject8 != null ? string(jsonObject8, "appId") : null;
                                                String strString6 = jsonObject8 != null ? string(jsonObject8, "sessionId") : null;
                                                String strString7 = jsonObject8 != null ? string(jsonObject8, "transportId") : null;
                                                if (jsonObject9 != null) {
                                                    JsonElement jsonElement12 = (JsonElement) jsonObject9.get("level");
                                                    if (jsonElement12 != null) {
                                                        JsonPrimitive jsonPrimitive6 = JsonElementKt.getJsonPrimitive(jsonElement12);
                                                        if (jsonPrimitive6 != null) {
                                                            Double doubleOrNull3 = JsonElementKt.getDoubleOrNull(jsonPrimitive6);
                                                            if (doubleOrNull3 != null) {
                                                                fValueOf = Float.valueOf((float) doubleOrNull3.doubleValue());
                                                            } else {
                                                                fValueOf = null;
                                                            }
                                                        } else {
                                                            fValueOf = null;
                                                        }
                                                    } else {
                                                        fValueOf = null;
                                                    }
                                                } else {
                                                    fValueOf = null;
                                                }
                                                if (jsonObject9 != null) {
                                                    JsonElement jsonElement13 = (JsonElement) jsonObject9.get("muted");
                                                    if (jsonElement13 != null) {
                                                        JsonPrimitive jsonPrimitive7 = JsonElementKt.getJsonPrimitive(jsonElement13);
                                                        if (jsonPrimitive7 != null) {
                                                            String contentOrNull = JsonElementKt.getContentOrNull(jsonPrimitive7);
                                                            if (contentOrNull != null) {
                                                                booleanStrictOrNull = StringsKt.toBooleanStrictOrNull(contentOrNull);
                                                            } else {
                                                                booleanStrictOrNull = null;
                                                            }
                                                        } else {
                                                            booleanStrictOrNull = null;
                                                        }
                                                    } else {
                                                        booleanStrictOrNull = null;
                                                    }
                                                } else {
                                                    booleanStrictOrNull = null;
                                                }
                                                mutableStateFlow.setValue(new Receiver(strString5, strString6, strString7, fValueOf, booleanStrictOrNull));
                                                if (jsonObject8 == null) {
                                                    $this.transportId = null;
                                                }
                                                break;
                                            }
                                        }
                                    }
                                }
                                break;
                            default:
                                break;
                        }
                    }
                }
                $this.markLost();
            } catch (Throwable th3) {
                $this.markLost();
                throw th3;
            }
        } catch (Exception e) {
            if (!opened.isClosed()) {
                BaseLogger baseLogger = $this.log;
                baseLogger.getTag();
                if (baseLogger.getConfig().getMinSeverity().compareTo(Severity.Debug) <= 0) {
                    String str5 = "Conexión Cast cerrada: " + e.getMessage();
                }
            }
            $this.markLost();
        }
    }
}
